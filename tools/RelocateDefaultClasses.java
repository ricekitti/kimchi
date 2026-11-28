import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Temporarily moves Minecraft's default-package obfuscated types for javac. */
public final class RelocateDefaultClasses {
    public static void main(String[] args) throws Exception {
        Path game = Paths.get(args[0]);
        Path input = Paths.get(args[1]);
        Path output = Paths.get(args[2]);
        boolean reverse = args.length > 3 && args[3].equals("reverse");
        Map<String, String> names = new HashMap<>();
        try (ZipFile zip = new ZipFile(game.toFile())) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.endsWith(".class") && name.indexOf('/') < 0) {
                    String internal = name.substring(0, name.length() - 6);
                    names.put(reverse ? "net/minecraft/obf/" + internal : internal,
                              reverse ? internal : "net/minecraft/obf/" + internal);
                }
            }
        }
        try (ZipFile zip = new ZipFile(input.toFile());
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
                    reader.accept(new ClassRemapper(writer, new SimpleRemapper(names)), 0);
                    bytes = writer.toByteArray();
                    String internal = name.substring(0, name.length() - 6);
                    name = names.getOrDefault(internal, internal) + ".class";
                }
                out.putNextEntry(new ZipEntry(name));
                out.write(bytes);
                out.closeEntry();
            }
        }
        System.out.println((reverse ? "Restored" : "Relocated") + " " + names.size() + " names in " + output);
    }
}
