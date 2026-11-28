package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public class LocalVariableAnnotationNode extends TypeAnnotationNode {
   public List<LabelNode> start;
   public List<LabelNode> end;
   public List<Integer> index;

   public LocalVariableAnnotationNode(int var1, TypePath var2, LabelNode[] var3, LabelNode[] var4, int[] var5, String var6) {
      this(327680, var1, var2, var3, var4, var5, var6);
   }

   public LocalVariableAnnotationNode(int var1, int var2, TypePath var3, LabelNode[] var4, LabelNode[] var5, int[] var6, String var7) {
      super(var1, var2, var3, var7);
      this.start = new ArrayList<>(var4.length);
      this.start.addAll(Arrays.asList(var4));
      this.end = new ArrayList<>(var5.length);
      this.end.addAll(Arrays.asList(var5));
      this.index = new ArrayList<>(var6.length);

      for (int var11 : var6) {
         this.index.add(var11);
      }
   }

   public void accept(MethodVisitor var1, boolean var2) {
      Label[] var3 = new Label[this.start.size()];
      Label[] var4 = new Label[this.end.size()];
      int[] var5 = new int[this.index.size()];

      for (int var6 = 0; var6 < var3.length; var6++) {
         var3[var6] = this.start.get(var6).getLabel();
         var4[var6] = this.end.get(var6).getLabel();
         var5[var6] = this.index.get(var6);
      }

      this.accept(var1.visitLocalVariableAnnotation(this.typeRef, this.typePath, var3, var4, var5, this.desc, true));
   }
}
