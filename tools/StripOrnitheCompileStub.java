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
                final String entryName = entry.getName();
                if (entryName.equals("com/snowy/gui/DropdownGui.class")
                    || entryName.equals("com/snowy/gui/ClickGui.class")
                    || entryName.equals("com/snowy/z/s.class")) {
                    ClassReader reader = new ClassReader(bytes);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                        @Override public MethodVisitor visitMethod(int access, String name, String desc,
                                                                    String signature, String[] exceptions) {
                            if (name.equals("m_05721067") && desc.equals("(ZI)V")) return null;
                            MethodVisitor target = super.visitMethod(access, name, desc, signature, exceptions);
                            if (!entryName.equals("com/snowy/z/s.class")) return target;
                            return new MethodVisitor(Opcodes.ASM9, target) {
                                @Override public void visitMethodInsn(int opcode, String owner, String method,
                                                                      String descriptor, boolean isInterface) {
                                    if (method.equals("p") && descriptor.equals("(Lnet/minecraft/unmapped/C_32594356;)Lnet/minecraft/unmapped/C_15815210;"))
                                        method = "m_77852500";
                                    super.visitMethodInsn(opcode, owner, method, descriptor, isInterface);
                                }
                            };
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
