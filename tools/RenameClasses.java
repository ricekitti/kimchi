import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Makes bytecode-only numeric class names legal Java identifiers before decompilation. */
public final class RenameClasses {
    public static void main(String[] args) throws Exception {
        Path input = Paths.get(args[0]), output = Paths.get(args[1]);
        Map<String, String> names = new HashMap<>();
        try (ZipFile zip = new ZipFile(input.toFile())) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (!name.endsWith(".class") || !name.startsWith("com/snowy/z/")) continue;
                String internal = name.substring(0, name.length() - 6);
                String base = internal.substring("com/snowy/z/".length());
                String outer = base.split("\\$", 2)[0];
                if (!outer.isEmpty() && Character.isDigit(outer.charAt(0))) {
                    names.put(internal, "com/snowy/z/Recovered_" + base);
                }
            }
            try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(output))) {
                entries = zip.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String name = e.getName();
                    byte[] bytes;
                    try (InputStream in = zip.getInputStream(e)) { bytes = in.readAllBytes(); }
                    if (name.endsWith(".class")) {
                        ClassReader reader = new ClassReader(bytes);
                        ClassWriter writer = new ClassWriter(0);
                        reader.accept(new ClassRemapper(writer, new SimpleRemapper(names)), 0);
                        bytes = writer.toByteArray();
                        name = names.getOrDefault(name.substring(0, name.length() - 6), name.substring(0, name.length() - 6)) + ".class";
                    }
                    out.putNextEntry(new ZipEntry(name));
                    out.write(bytes);
                    out.closeEntry();
                }
            }
        }
        System.out.println("Renamed " + names.size() + " classes in " + output);
    }
}
