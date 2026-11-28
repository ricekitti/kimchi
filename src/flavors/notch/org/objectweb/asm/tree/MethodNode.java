package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.TypePath;

public class MethodNode extends MethodVisitor {
   public int access;
   public String name;
   public String desc;
   public String signature;
   public List<String> exceptions;
   public List<ParameterNode> parameters;
   public List<AnnotationNode> visibleAnnotations;
   public List<AnnotationNode> invisibleAnnotations;
   public List<TypeAnnotationNode> visibleTypeAnnotations;
   public List<TypeAnnotationNode> invisibleTypeAnnotations;
   public List<Attribute> attrs;
   public Object annotationDefault;
   public List<AnnotationNode>[] visibleParameterAnnotations;
   public List<AnnotationNode>[] invisibleParameterAnnotations;
   public InsnList instructions;
   public List<TryCatchBlockNode> tryCatchBlocks;
   public int maxStack;
   public int maxLocals;
   public List<LocalVariableNode> localVariables;
   public List<LocalVariableAnnotationNode> visibleLocalVariableAnnotations;
   public List<LocalVariableAnnotationNode> invisibleLocalVariableAnnotations;
   private boolean visited;

   public MethodNode() {
      this(327680);
      if (this.getClass() != MethodNode.class) {
         throw new IllegalStateException();
      }
   }

   public MethodNode(int var1) {
      super(var1);
      this.instructions = new InsnList();
   }

   public MethodNode(int var1, String var2, String var3, String var4, String[] var5) {
      this(327680, var1, var2, var3, var4, var5);
      if (this.getClass() != MethodNode.class) {
         throw new IllegalStateException();
      }
   }

   public MethodNode(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      super(var1);
      this.access = var2;
      this.name = var3;
      this.desc = var4;
      this.signature = var5;
      this.exceptions = new ArrayList<>(var6 == null ? 0 : var6.length);
      boolean var7 = (var2 & 1024) != 0;
      if (!var7) {
         this.localVariables = new ArrayList<>(5);
      }

      this.tryCatchBlocks = new ArrayList<>();
      if (var6 != null) {
         this.exceptions.addAll(Arrays.asList(var6));
      }

      this.instructions = new InsnList();
   }

   @Override
   public void visitParameter(String var1, int var2) {
      if (this.parameters == null) {
         this.parameters = new ArrayList<>(5);
      }

      this.parameters.add(new ParameterNode(var1, var2));
   }

   @Override
   public AnnotationVisitor visitAnnotationDefault() {
      return new AnnotationNode(new ArrayList<Object>(0) {
         @Override
         public boolean add(Object var1) {
            MethodNode.this.annotationDefault = var1;
            return super.add(var1);
         }
      });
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
   public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
      AnnotationNode var4 = new AnnotationNode(var2);
      if (var3) {
         if (this.visibleParameterAnnotations == null) {
            int var5 = Type.getArgumentTypes(this.desc).length;
            this.visibleParameterAnnotations = new List[var5];
         }

         if (this.visibleParameterAnnotations[var1] == null) {
            this.visibleParameterAnnotations[var1] = new ArrayList<>(1);
         }

         this.visibleParameterAnnotations[var1].add(var4);
      } else {
         if (this.invisibleParameterAnnotations == null) {
            int var6 = Type.getArgumentTypes(this.desc).length;
            this.invisibleParameterAnnotations = new List[var6];
         }

         if (this.invisibleParameterAnnotations[var1] == null) {
            this.invisibleParameterAnnotations[var1] = new ArrayList<>(1);
         }

         this.invisibleParameterAnnotations[var1].add(var4);
      }

      return var4;
   }

   @Override
   public void visitAttribute(Attribute var1) {
      if (this.attrs == null) {
         this.attrs = new ArrayList<>(1);
      }

      this.attrs.add(var1);
   }

   @Override
   public void visitCode() {
   }

   @Override
   public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      this.instructions.add(new FrameNode(var1, var2, var3 == null ? null : this.getLabelNodes(var3), var4, var5 == null ? null : this.getLabelNodes(var5)));
   }

   @Override
   public void visitInsn(int var1) {
      this.instructions.add(new InsnNode(var1));
   }

   @Override
   public void visitIntInsn(int var1, int var2) {
      this.instructions.add(new IntInsnNode(var1, var2));
   }

   @Override
   public void visitVarInsn(int var1, int var2) {
      this.instructions.add(new VarInsnNode(var1, var2));
   }

   @Override
   public void visitTypeInsn(int var1, String var2) {
      this.instructions.add(new TypeInsnNode(var1, var2));
   }

   @Override
   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      this.instructions.add(new FieldInsnNode(var1, var2, var3, var4));
   }

   @Deprecated
   @Override
   public void visitMethodInsn(int var1, String var2, String var3, String var4) {
      if (this.api >= 327680) {
         super.visitMethodInsn(var1, var2, var3, var4);
      } else {
         this.instructions.add(new MethodInsnNode(var1, var2, var3, var4));
      }
   }

   @Override
   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      if (this.api < 327680) {
         super.visitMethodInsn(var1, var2, var3, var4, var5);
      } else {
         this.instructions.add(new MethodInsnNode(var1, var2, var3, var4, var5));
      }
   }

   @Override
   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      this.instructions.add(new InvokeDynamicInsnNode(var1, var2, var3, var4));
   }

   @Override
   public void visitJumpInsn(int var1, Label var2) {
      this.instructions.add(new JumpInsnNode(var1, this.getLabelNode(var2)));
   }

   @Override
   public void visitLabel(Label var1) {
      this.instructions.add(this.getLabelNode(var1));
   }

   @Override
   public void visitLdcInsn(Object var1) {
      this.instructions.add(new LdcInsnNode(var1));
   }

   @Override
   public void visitIincInsn(int var1, int var2) {
      this.instructions.add(new IincInsnNode(var1, var2));
   }

   @Override
   public void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      this.instructions.add(new TableSwitchInsnNode(var1, var2, this.getLabelNode(var3), this.getLabelNodes(var4)));
   }

   @Override
   public void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      this.instructions.add(new LookupSwitchInsnNode(this.getLabelNode(var1), var2, this.getLabelNodes(var3)));
   }

   @Override
   public void visitMultiANewArrayInsn(String var1, int var2) {
      this.instructions.add(new MultiANewArrayInsnNode(var1, var2));
   }

   @Override
   public AnnotationVisitor visitInsnAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AbstractInsnNode var5 = this.instructions.getLast();

      while (var5.getOpcode() == -1) {
         var5 = var5.getPrevious();
      }

      TypeAnnotationNode var6 = new TypeAnnotationNode(var1, var2, var3);
      if (var4) {
         if (var5.visibleTypeAnnotations == null) {
            var5.visibleTypeAnnotations = new ArrayList<>(1);
         }

         var5.visibleTypeAnnotations.add(var6);
      } else {
         if (var5.invisibleTypeAnnotations == null) {
            var5.invisibleTypeAnnotations = new ArrayList<>(1);
         }

         var5.invisibleTypeAnnotations.add(var6);
      }

      return var6;
   }

   @Override
   public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
      this.tryCatchBlocks.add(new TryCatchBlockNode(this.getLabelNode(var1), this.getLabelNode(var2), this.getLabelNode(var3), var4));
   }

   @Override
   public AnnotationVisitor visitTryCatchAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      TryCatchBlockNode var5 = this.tryCatchBlocks.get((var1 & 16776960) >> 8);
      TypeAnnotationNode var6 = new TypeAnnotationNode(var1, var2, var3);
      if (var4) {
         if (var5.visibleTypeAnnotations == null) {
            var5.visibleTypeAnnotations = new ArrayList<>(1);
         }

         var5.visibleTypeAnnotations.add(var6);
      } else {
         if (var5.invisibleTypeAnnotations == null) {
            var5.invisibleTypeAnnotations = new ArrayList<>(1);
         }

         var5.invisibleTypeAnnotations.add(var6);
      }

      return var6;
   }

   @Override
   public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
      this.localVariables.add(new LocalVariableNode(var1, var2, var3, this.getLabelNode(var4), this.getLabelNode(var5), var6));
   }

   @Override
   public AnnotationVisitor visitLocalVariableAnnotation(int var1, TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
      LocalVariableAnnotationNode var8 = new LocalVariableAnnotationNode(var1, var2, this.getLabelNodes(var3), this.getLabelNodes(var4), var5, var6);
      if (var7) {
         if (this.visibleLocalVariableAnnotations == null) {
            this.visibleLocalVariableAnnotations = new ArrayList<>(1);
         }

         this.visibleLocalVariableAnnotations.add(var8);
      } else {
         if (this.invisibleLocalVariableAnnotations == null) {
            this.invisibleLocalVariableAnnotations = new ArrayList<>(1);
         }

         this.invisibleLocalVariableAnnotations.add(var8);
      }

      return var8;
   }

   @Override
   public void visitLineNumber(int var1, Label var2) {
      this.instructions.add(new LineNumberNode(var1, this.getLabelNode(var2)));
   }

   @Override
   public void visitMaxs(int var1, int var2) {
      this.maxStack = var1;
      this.maxLocals = var2;
   }

   @Override
   public void visitEnd() {
   }

   protected LabelNode getLabelNode(Label var1) {
      if (!(var1.info instanceof LabelNode)) {
         var1.info = new LabelNode();
      }

      return (LabelNode)var1.info;
   }

   private LabelNode[] getLabelNodes(Label[] var1) {
      LabelNode[] var2 = new LabelNode[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.getLabelNode(var1[var3]);
      }

      return var2;
   }

   private Object[] getLabelNodes(Object[] var1) {
      Object[] var2 = new Object[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         Object var4 = var1[var3];
         if (var4 instanceof Label) {
            var4 = this.getLabelNode((Label)var4);
         }

         var2[var3] = var4;
      }

      return var2;
   }

   public void check(int var1) {
      if (var1 == 262144) {
         if (this.visibleTypeAnnotations != null && this.visibleTypeAnnotations.size() > 0) {
            throw new RuntimeException();
         }

         if (this.invisibleTypeAnnotations != null && this.invisibleTypeAnnotations.size() > 0) {
            throw new RuntimeException();
         }

         int var2 = this.tryCatchBlocks == null ? 0 : this.tryCatchBlocks.size();

         for (int var3 = 0; var3 < var2; var3++) {
            TryCatchBlockNode var4 = this.tryCatchBlocks.get(var3);
            if (var4.visibleTypeAnnotations != null && var4.visibleTypeAnnotations.size() > 0) {
               throw new RuntimeException();
            }

            if (var4.invisibleTypeAnnotations != null && var4.invisibleTypeAnnotations.size() > 0) {
               throw new RuntimeException();
            }
         }

         for (int var6 = 0; var6 < this.instructions.size(); var6++) {
            AbstractInsnNode var7 = this.instructions.get(var6);
            if (var7.visibleTypeAnnotations != null && var7.visibleTypeAnnotations.size() > 0) {
               throw new RuntimeException();
            }

            if (var7.invisibleTypeAnnotations != null && var7.invisibleTypeAnnotations.size() > 0) {
               throw new RuntimeException();
            }

            if (var7 instanceof MethodInsnNode) {
               boolean var5 = ((MethodInsnNode)var7).itf;
               if (var5 != (var7.opcode == 185)) {
                  throw new RuntimeException();
               }
            }
         }

         if (this.visibleLocalVariableAnnotations != null && this.visibleLocalVariableAnnotations.size() > 0) {
            throw new RuntimeException();
         }

         if (this.invisibleLocalVariableAnnotations != null && this.invisibleLocalVariableAnnotations.size() > 0) {
            throw new RuntimeException();
         }
      }
   }

   public void accept(ClassVisitor var1) {
      String[] var2 = new String[this.exceptions.size()];
      this.exceptions.toArray(var2);
      MethodVisitor var3 = var1.visitMethod(this.access, this.name, this.desc, this.signature, var2);
      if (var3 != null) {
         this.accept(var3);
      }
   }

   public void accept(MethodVisitor var1) {
      int var4 = this.parameters == null ? 0 : this.parameters.size();

      for (int var2 = 0; var2 < var4; var2++) {
         ParameterNode var5 = this.parameters.get(var2);
         var1.visitParameter(var5.name, var5.access);
      }

      if (this.annotationDefault != null) {
         AnnotationVisitor var30 = var1.visitAnnotationDefault();
         AnnotationNode.accept(var30, null, this.annotationDefault);
         if (var30 != null) {
            var30.visitEnd();
         }
      }

      var4 = this.visibleAnnotations == null ? 0 : this.visibleAnnotations.size();

      for (int var7 = 0; var7 < var4; var7++) {
         AnnotationNode var31 = this.visibleAnnotations.get(var7);
         var31.accept(var1.visitAnnotation(var31.desc, true));
      }

      var4 = this.invisibleAnnotations == null ? 0 : this.invisibleAnnotations.size();

      for (int var8 = 0; var8 < var4; var8++) {
         AnnotationNode var32 = this.invisibleAnnotations.get(var8);
         var32.accept(var1.visitAnnotation(var32.desc, false));
      }

      var4 = this.visibleTypeAnnotations == null ? 0 : this.visibleTypeAnnotations.size();

      for (int var9 = 0; var9 < var4; var9++) {
         TypeAnnotationNode var33 = this.visibleTypeAnnotations.get(var9);
         var33.accept(var1.visitTypeAnnotation(var33.typeRef, var33.typePath, var33.desc, true));
      }

      var4 = this.invisibleTypeAnnotations == null ? 0 : this.invisibleTypeAnnotations.size();

      for (int var10 = 0; var10 < var4; var10++) {
         TypeAnnotationNode var34 = this.invisibleTypeAnnotations.get(var10);
         var34.accept(var1.visitTypeAnnotation(var34.typeRef, var34.typePath, var34.desc, false));
      }

      var4 = this.visibleParameterAnnotations == null ? 0 : this.visibleParameterAnnotations.length;

      for (int var11 = 0; var11 < var4; var11++) {
         List var35 = this.visibleParameterAnnotations[var11];
         if (var35 != null) {
            for (int var3 = 0; var3 < var35.size(); var3++) {
               AnnotationNode var6 = (AnnotationNode)var35.get(var3);
               var6.accept(var1.visitParameterAnnotation(var11, var6.desc, true));
            }
         }
      }

      var4 = this.invisibleParameterAnnotations == null ? 0 : this.invisibleParameterAnnotations.length;

      for (int var12 = 0; var12 < var4; var12++) {
         List var36 = this.invisibleParameterAnnotations[var12];
         if (var36 != null) {
            for (int var18 = 0; var18 < var36.size(); var18++) {
               AnnotationNode var37 = (AnnotationNode)var36.get(var18);
               var37.accept(var1.visitParameterAnnotation(var12, var37.desc, false));
            }
         }
      }

      if (this.visited) {
         this.instructions.resetLabels();
      }

      var4 = this.attrs == null ? 0 : this.attrs.size();

      for (int var13 = 0; var13 < var4; var13++) {
         var1.visitAttribute(this.attrs.get(var13));
      }

      if (this.instructions.size() > 0) {
         var1.visitCode();
         var4 = this.tryCatchBlocks == null ? 0 : this.tryCatchBlocks.size();

         for (int var14 = 0; var14 < var4; var14++) {
            this.tryCatchBlocks.get(var14).updateIndex(var14);
            this.tryCatchBlocks.get(var14).accept(var1);
         }

         this.instructions.accept(var1);
         var4 = this.localVariables == null ? 0 : this.localVariables.size();

         for (int var15 = 0; var15 < var4; var15++) {
            this.localVariables.get(var15).accept(var1);
         }

         var4 = this.visibleLocalVariableAnnotations == null ? 0 : this.visibleLocalVariableAnnotations.size();

         for (int var16 = 0; var16 < var4; var16++) {
            this.visibleLocalVariableAnnotations.get(var16).accept(var1, true);
         }

         var4 = this.invisibleLocalVariableAnnotations == null ? 0 : this.invisibleLocalVariableAnnotations.size();

         for (int var17 = 0; var17 < var4; var17++) {
            this.invisibleLocalVariableAnnotations.get(var17).accept(var1, false);
         }

         var1.visitMaxs(this.maxStack, this.maxLocals);
         this.visited = true;
      }

      var1.visitEnd();
   }
}
