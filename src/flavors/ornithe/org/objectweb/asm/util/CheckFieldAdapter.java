package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.TypePath;

public class CheckFieldAdapter extends FieldVisitor {
   private boolean end;

   public CheckFieldAdapter(FieldVisitor var1) {
      this(327680, var1);
      if (this.getClass() != CheckFieldAdapter.class) {
         throw new IllegalStateException();
      }
   }

   protected CheckFieldAdapter(int var1, FieldVisitor var2) {
      super(var1, var2);
   }

   @Override
   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      this.checkEnd();
      CheckMethodAdapter.checkDesc(var1, false);
      return new CheckAnnotationAdapter(super.visitAnnotation(var1, var2));
   }

   @Override
   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      this.checkEnd();
      int var5 = var1 >>> 24;
      if (var5 != 19) {
         throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(var5));
      }

      CheckClassAdapter.checkTypeRefAndPath(var1, var2);
      CheckMethodAdapter.checkDesc(var3, false);
      return new CheckAnnotationAdapter(super.visitTypeAnnotation(var1, var2, var3, var4));
   }

   @Override
   public void visitAttribute(Attribute var1) {
      this.checkEnd();
      if (var1 == null) {
         throw new IllegalArgumentException("Invalid attribute (must not be null)");
      }

      super.visitAttribute(var1);
   }

   @Override
   public void visitEnd() {
      this.checkEnd();
      this.end = true;
      super.visitEnd();
   }

   private void checkEnd() {
      if (this.end) {
         throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
      }
   }
}
