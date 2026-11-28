import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/** Removes the compile-only Ornithe interface stub from the emitted dropdown. */
public final class StripOrnitheCompileStub {
    public static void main(String[] args) throws Exception {
        try (ZipFile zip = new ZipFile(args[0]);
             ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(Paths.get(args[1])))) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                byte[] bytes;
                try (InputStream in = zip.getInputStream(entry)) { bytes = in.readAllBytes(); }
                if (entry.getName().equals("com/snowy/gui/DropdownGui.class")) {
                    ClassReader reader = new ClassReader(bytes);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                        @Override public MethodVisitor visitMethod(int access, String name, String desc,
                                                                    String signature, String[] exceptions) {
                            if (name.equals("m_05721067") && desc.equals("(ZI)V")) return null;
                            return super.visitMethod(access, name, desc, signature, exceptions);
                        }
                    }, 0);
                    bytes = writer.toByteArray();
                }
                out.putNextEntry(new ZipEntry(entry.getName()));
                out.write(bytes);
                out.closeEntry();
            }
        }
    }
}
