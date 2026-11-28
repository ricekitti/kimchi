package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public class ClassNode extends ClassVisitor {
   public int version;
   public int access;
   public String name;
   public String signature;
   public String superName;
   public List<String> interfaces = new ArrayList<>();
   public String sourceFile;
   public String sourceDebug;
   public String outerClass;
   public String outerMethod;
   public String outerMethodDesc;
   public List<AnnotationNode> visibleAnnotations;
   public List<AnnotationNode> invisibleAnnotations;
   public List<TypeAnnotationNode> visibleTypeAnnotations;
   public List<TypeAnnotationNode> invisibleTypeAnnotations;
   public List<Attribute> attrs;
   public List<InnerClassNode> innerClasses = new ArrayList<>();
   public List<FieldNode> fields = new ArrayList<>();
   public List<MethodNode> methods = new ArrayList<>();

   public ClassNode() {
      this(327680);
      if (this.getClass() != ClassNode.class) {
         throw new IllegalStateException();
      }
   }

   public ClassNode(int var1) {
      super(var1);
   }

   @Override
   public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      this.version = var1;
      this.access = var2;
      this.name = var3;
      this.signature = var4;
      this.superName = var5;
      if (var6 != null) {
         this.interfaces.addAll(Arrays.asList(var6));
      }
   }

   @Override
   public void visitSource(String var1, String var2) {
      this.sourceFile = var1;
      this.sourceDebug = var2;
   }

   @Override
   public void visitOuterClass(String var1, String var2, String var3) {
      this.outerClass = var1;
      this.outerMethod = var2;
      this.outerMethodDesc = var3;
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
   public void visitInnerClass(String var1, String var2, String var3, int var4) {
      InnerClassNode var5 = new InnerClassNode(var1, var2, var3, var4);
      this.innerClasses.add(var5);
   }

   @Override
   public FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      FieldNode var6 = new FieldNode(var1, var2, var3, var4, var5);
      this.fields.add(var6);
      return var6;
   }

   @Override
   public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      MethodNode var6 = new MethodNode(var1, var2, var3, var4, var5);
      this.methods.add(var6);
      return var6;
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

         for (FieldNode var3 : this.fields) {
            var3.check(var1);
         }

         for (MethodNode var5 : this.methods) {
            var5.check(var1);
         }
      }
   }

   public void accept(ClassVisitor var1) {
      String[] var2 = new String[this.interfaces.size()];
      this.interfaces.toArray(var2);
      var1.visit(this.version, this.access, this.name, this.signature, this.superName, var2);
      if (this.sourceFile != null || this.sourceDebug != null) {
         var1.visitSource(this.sourceFile, this.sourceDebug);
      }

      if (this.outerClass != null) {
         var1.visitOuterClass(this.outerClass, this.outerMethod, this.outerMethodDesc);
      }

      int var4 = this.visibleAnnotations == null ? 0 : this.visibleAnnotations.size();

      for (int var3 = 0; var3 < var4; var3++) {
         AnnotationNode var5 = this.visibleAnnotations.get(var3);
         var5.accept(var1.visitAnnotation(var5.desc, true));
      }

      var4 = this.invisibleAnnotations == null ? 0 : this.invisibleAnnotations.size();

      for (int var6 = 0; var6 < var4; var6++) {
         AnnotationNode var17 = this.invisibleAnnotations.get(var6);
         var17.accept(var1.visitAnnotation(var17.desc, false));
      }

      var4 = this.visibleTypeAnnotations == null ? 0 : this.visibleTypeAnnotations.size();

      for (int var7 = 0; var7 < var4; var7++) {
         TypeAnnotationNode var18 = this.visibleTypeAnnotations.get(var7);
         var18.accept(var1.visitTypeAnnotation(var18.typeRef, var18.typePath, var18.desc, true));
      }

      var4 = this.invisibleTypeAnnotations == null ? 0 : this.invisibleTypeAnnotations.size();

      for (int var8 = 0; var8 < var4; var8++) {
         TypeAnnotationNode var19 = this.invisibleTypeAnnotations.get(var8);
         var19.accept(var1.visitTypeAnnotation(var19.typeRef, var19.typePath, var19.desc, false));
      }

      var4 = this.attrs == null ? 0 : this.attrs.size();

      for (int var9 = 0; var9 < var4; var9++) {
         var1.visitAttribute(this.attrs.get(var9));
      }

      for (int var10 = 0; var10 < this.innerClasses.size(); var10++) {
         this.innerClasses.get(var10).accept(var1);
      }

      for (int var11 = 0; var11 < this.fields.size(); var11++) {
         this.fields.get(var11).accept(var1);
      }

      for (int var12 = 0; var12 < this.methods.size(); var12++) {
         this.methods.get(var12).accept(var1);
      }

      var1.visitEnd();
   }
}
