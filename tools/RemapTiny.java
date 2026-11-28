import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Applies a Tiny v2 official-to-intermediary mapping to an offline game JAR. */
public final class RemapTiny {
    public static void main(String[] args) throws Exception {
        Path game = Paths.get(args[0]), mappingsJar = Paths.get(args[1]), output = Paths.get(args[2]);
        Map<String, String> classes = new HashMap<>();
        Map<String, String> fields = new HashMap<>();
        Map<String, String> methods = new HashMap<>();
        try (ZipFile zip = new ZipFile(mappingsJar.toFile())) {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(
                    zip.getInputStream(zip.getEntry("mappings/mappings.tiny")), StandardCharsets.UTF_8))) {
                String line, owner = null;
                while ((line = in.readLine()) != null) {
                    String[] p = line.split("\t", -1);
                    if (p.length >= 3 && p[0].equals("c")) {
                        owner = p[1]; classes.put(owner, p[2]);
                    } else if (owner != null && p.length >= 5 && p[0].isEmpty()) {
                        String key = owner + "\0" + p[3] + "\0" + p[2];
                        if (p[1].equals("f")) fields.put(key, p[4]);
                        if (p[1].equals("m")) methods.put(key, p[4]);
                    }
                }
            }
        }
        Remapper remapper = new Remapper() {
            @Override public String map(String name) { return classes.getOrDefault(name, name); }
            @Override public String mapFieldName(String owner, String name, String desc) {
                return fields.getOrDefault(owner + "\0" + name + "\0" + desc, name);
            }
            @Override public String mapMethodName(String owner, String name, String desc) {
                return methods.getOrDefault(owner + "\0" + name + "\0" + desc, name);
            }
        };
        try (ZipFile zip = new ZipFile(game.toFile());
             ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(output))) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String name = entry.getName();
                byte[] bytes;
                try (InputStream in = zip.getInputStream(entry)) { bytes = in.readAllBytes(); }
                if (name.endsWith(".class")) {
                    ClassReader reader = new ClassReader(bytes);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new ClassRemapper(writer, remapper), 0);
                    bytes = writer.toByteArray();
                    String internal = name.substring(0, name.length() - 6);
                    name = remapper.map(internal) + ".class";
                }
                out.putNextEntry(new ZipEntry(name));
                out.write(bytes);
                out.closeEntry();
            }
        }
        System.out.println("Mapped " + classes.size() + " classes to " + output);
    }
}
