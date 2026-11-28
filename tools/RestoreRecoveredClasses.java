import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;

/** Restores numeric runtime class names after compiling recovered Java source. */
public final class RestoreRecoveredClasses {
   public static void main(String[] args) throws Exception {
      Path original = Paths.get(args[0]);
      Path compiled = Paths.get(args[1]);
      Path output = Paths.get(args[2]);
      Map<String, String> names = new HashMap<>();
      try (ZipFile zip = new ZipFile(original.toFile())) {
         Enumeration<? extends ZipEntry> entries = zip.entries();
         while (entries.hasMoreElements()) {
            String name = entries.nextElement().getName();
            if (!name.startsWith("com/snowy/z/") || !name.endsWith(".class")) continue;
            String base = name.substring("com/snowy/z/".length(), name.length() - 6);
            String outer = base.split("\\$", 2)[0];
            if (!outer.isEmpty() && Character.isDigit(outer.charAt(0)))
               names.put("com/snowy/z/Recovered_" + base, "com/snowy/z/" + base);
         }
      }
      try (ZipFile zip = new ZipFile(compiled.toFile()); ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(output))) {
         Enumeration<? extends ZipEntry> entries = zip.entries();
         while (entries.hasMoreElements()) {
            ZipEntry entry = entries.nextElement();
            byte[] bytes;
            try (InputStream in = zip.getInputStream(entry)) { bytes = in.readAllBytes(); }
            String name = entry.getName();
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
   }
}
