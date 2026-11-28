package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.TypePath;

public class FieldNode extends FieldVisitor {
   public int access;
   public String name;
   public String desc;
   public String signature;
   public Object value;
   public List<AnnotationNode> visibleAnnotations;
   public List<AnnotationNode> invisibleAnnotations;
   public List<TypeAnnotationNode> visibleTypeAnnotations;
   public List<TypeAnnotationNode> invisibleTypeAnnotations;
   public List<Attribute> attrs;

   public FieldNode(int var1, String var2, String var3, String var4, Object var5) {
      this(327680, var1, var2, var3, var4, var5);
      if (this.getClass() != FieldNode.class) {
         throw new IllegalStateException();
      }
   }

   public FieldNode(int var1, int var2, String var3, String var4, String var5, Object var6) {
      super(var1);
      this.access = var2;
      this.name = var3;
      this.desc = var4;
      this.signature = var5;
      this.value = var6;
   }

   @Override
   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      AnnotationNode var3 = new AnnotationNode(var1);
      if (var2) {
         if (this.visibleAnnotations == null) {
            this.visibleAnnotations = new ArrayList<>(1);
         }

         this.visibleAnnotations.add(var3);
      } else {
         if (this.invisibleAnnotations == null) {
            this.invisibleAnnotations = new ArrayList<>(1);
         }

         this.invisibleAnnotations.add(var3);
      }

      return var3;
   }

   @Override
   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      TypeAnnotationNode var5 = new TypeAnnotationNode(var1, var2, var3);
      if (var4) {
         if (this.visibleTypeAnnotations == null) {
            this.visibleTypeAnnotations = new ArrayList<>(1);
         }

         this.visibleTypeAnnotations.add(var5);
      } else {
         if (this.invisibleTypeAnnotations == null) {
            this.invisibleTypeAnnotations = new ArrayList<>(1);
         }

         this.invisibleTypeAnnotations.add(var5);
      }

      return var5;
   }

   @Override
   public void visitAttribute(Attribute var1) {
      if (this.attrs == null) {
         this.attrs = new ArrayList<>(1);
      }

      this.attrs.add(var1);
   }

   @Override
   public void visitEnd() {
   }

   public void check(int var1) {
      if (var1 == 262144) {
         if (this.visibleTypeAnnotations != null && this.visibleTypeAnnotations.size() > 0) {
            throw new RuntimeException();
         }

         if (this.invisibleTypeAnnotations != null && this.invisibleTypeAnnotations.size() > 0) {
            throw new RuntimeException();
         }
      }
   }

   public void accept(ClassVisitor var1) {
      FieldVisitor var2 = var1.visitField(this.access, this.name, this.desc, this.signature, this.value);
      if (var2 != null) {
         int var4 = this.visibleAnnotations == null ? 0 : this.visibleAnnotations.size();

         for (int var3 = 0; var3 < var4; var3++) {
            AnnotationNode var5 = this.visibleAnnotations.get(var3);
            var5.accept(var2.visitAnnotation(var5.desc, true));
         }

         var4 = this.invisibleAnnotations == null ? 0 : this.invisibleAnnotations.size();

         for (int var6 = 0; var6 < var4; var6++) {
            AnnotationNode var14 = this.invisibleAnnotations.get(var6);
            var14.accept(var2.visitAnnotation(var14.desc, false));
         }

         var4 = this.visibleTypeAnnotations == null ? 0 : this.visibleTypeAnnotations.size();

         for (int var7 = 0; var7 < var4; var7++) {
            TypeAnnotationNode var15 = this.visibleTypeAnnotations.get(var7);
            var15.accept(var2.visitTypeAnnotation(var15.typeRef, var15.typePath, var15.desc, true));
         }

         var4 = this.invisibleTypeAnnotations == null ? 0 : this.invisibleTypeAnnotations.size();

         for (int var8 = 0; var8 < var4; var8++) {
            TypeAnnotationNode var16 = this.invisibleTypeAnnotations.get(var8);
            var16.accept(var2.visitTypeAnnotation(var16.typeRef, var16.typePath, var16.desc, false));
         }

         var4 = this.attrs == null ? 0 : this.attrs.size();

         for (int var9 = 0; var9 < var4; var9++) {
            var2.visitAttribute(this.attrs.get(var9));
         }

         var2.visitEnd();
      }
   }
}
