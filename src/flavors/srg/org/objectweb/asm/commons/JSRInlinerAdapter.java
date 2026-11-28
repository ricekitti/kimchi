package org.objectweb.asm.commons;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;

public class JSRInlinerAdapter extends MethodNode implements Opcodes {
   private static final boolean LOGGING = false;
   private final Map<LabelNode, BitSet> subroutineHeads = new HashMap<>();
   private final BitSet mainSubroutine = new BitSet();
   final BitSet dualCitizens = new BitSet();

   public JSRInlinerAdapter(MethodVisitor var1, int var2, String var3, String var4, String var5, String[] var6) {
      this(327680, var1, var2, var3, var4, var5, var6);
      if (this.getClass() != JSRInlinerAdapter.class) {
         throw new IllegalStateException();
      }
   }

   protected JSRInlinerAdapter(int var1, MethodVisitor var2, int var3, String var4, String var5, String var6, String[] var7) {
      super(var1, var3, var4, var5, var6, var7);
      this.mv = var2;
   }

   @Override
   public void visitJumpInsn(int var1, Label var2) {
      super.visitJumpInsn(var1, var2);
      LabelNode var3 = ((JumpInsnNode)this.instructions.getLast()).label;
      if (var1 == 168 && !this.subroutineHeads.containsKey(var3)) {
         this.subroutineHeads.put(var3, new BitSet());
      }
   }

   @Override
   public void visitEnd() {
      if (!this.subroutineHeads.isEmpty()) {
         this.markSubroutines();
         this.emitCode();
      }

      if (this.mv != null) {
         this.accept(this.mv);
      }
   }

   private void markSubroutines() {
      BitSet var1 = new BitSet();
      this.markSubroutineWalk(this.mainSubroutine, 0, var1);

      for (Entry var3 : this.subroutineHeads.entrySet()) {
         LabelNode var4 = (LabelNode)var3.getKey();
         BitSet var5 = (BitSet)var3.getValue();
         int var6 = this.instructions.indexOf(var4);
         this.markSubroutineWalk(var5, var6, var1);
      }
   }

   private void markSubroutineWalk(BitSet var1, int var2, BitSet var3) {
      this.markSubroutineWalkDFS(var1, var2, var3);
      boolean var4 = true;

      while (var4) {
         var4 = false;

         for (TryCatchBlockNode var6 : this.tryCatchBlocks) {
            int var7 = this.instructions.indexOf(var6.handler);
            if (!var1.get(var7)) {
               int var8 = this.instructions.indexOf(var6.start);
               int var9 = this.instructions.indexOf(var6.end);
               int var10 = var1.nextSetBit(var8);
               if (var10 != -1 && var10 < var9) {
                  this.markSubroutineWalkDFS(var1, var7, var3);
                  var4 = true;
               }
            }
         }
      }
   }

   private void markSubroutineWalkDFS(BitSet var1, int var2, BitSet var3) {
      while (true) {
         AbstractInsnNode var4 = this.instructions.get(var2);
         if (var1.get(var2)) {
            return;
         }

         var1.set(var2);
         if (var3.get(var2)) {
            this.dualCitizens.set(var2);
         }

         var3.set(var2);
         if (var4.getType() == 7 && var4.getOpcode() != 168) {
            JumpInsnNode var5 = (JumpInsnNode)var4;
            int var6 = this.instructions.indexOf(var5.label);
            this.markSubroutineWalkDFS(var1, var6, var3);
         }

         if (var4.getType() == 11) {
            TableSwitchInsnNode var9 = (TableSwitchInsnNode)var4;
            int var11 = this.instructions.indexOf(var9.dflt);
            this.markSubroutineWalkDFS(var1, var11, var3);

            for (int var7 = var9.labels.size() - 1; var7 >= 0; var7--) {
               LabelNode var8 = var9.labels.get(var7);
               var11 = this.instructions.indexOf(var8);
               this.markSubroutineWalkDFS(var1, var11, var3);
            }
         }

         if (var4.getType() == 12) {
            LookupSwitchInsnNode var10 = (LookupSwitchInsnNode)var4;
            int var13 = this.instructions.indexOf(var10.dflt);
            this.markSubroutineWalkDFS(var1, var13, var3);

            for (int var15 = var10.labels.size() - 1; var15 >= 0; var15--) {
               LabelNode var16 = var10.labels.get(var15);
               var13 = this.instructions.indexOf(var16);
               this.markSubroutineWalkDFS(var1, var13, var3);
            }
         }

         switch (this.instructions.get(var2).getOpcode()) {
            case 167:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 191:
               return;
            case 168:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            default:
               if (++var2 >= this.instructions.size()) {
                  return;
               }
         }
      }
   }

   private void emitCode() {
      LinkedList var1 = new LinkedList();
      var1.add(new JSRInlinerAdapter.Instantiation(null, this.mainSubroutine));
      InsnList var2 = new InsnList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      while (!var1.isEmpty()) {
         JSRInlinerAdapter.Instantiation var5 = (JSRInlinerAdapter.Instantiation)var1.removeFirst();
         this.emitSubroutine(var5, var1, var2, var3, var4);
      }

      this.instructions = var2;
      this.tryCatchBlocks = var3;
      this.localVariables = var4;
   }

   private void emitSubroutine(
      JSRInlinerAdapter.Instantiation var1,
      List<JSRInlinerAdapter.Instantiation> var2,
      InsnList var3,
      List<TryCatchBlockNode> var4,
      List<LocalVariableNode> var5
   ) {
      LabelNode var6 = null;
      int var7 = 0;

      for (int var8 = this.instructions.size(); var7 < var8; var7++) {
         AbstractInsnNode var9 = this.instructions.get(var7);
         JSRInlinerAdapter.Instantiation var10 = var1.findOwner(var7);
         if (var9.getType() == 8) {
            LabelNode var24 = (LabelNode)var9;
            LabelNode var27 = var1.rangeLabel(var24);
            if (var27 != var6) {
               var3.add(var27);
               var6 = var27;
            }
         } else if (var10 == var1) {
            if (var9.getOpcode() != 169) {
               if (var9.getOpcode() == 168) {
                  LabelNode var23 = ((JumpInsnNode)var9).label;
                  BitSet var26 = this.subroutineHeads.get(var23);
                  JSRInlinerAdapter.Instantiation var13 = new JSRInlinerAdapter.Instantiation(var1, var26);
                  LabelNode var14 = var13.gotoLabel(var23);
                  var3.add(new InsnNode(1));
                  var3.add(new JumpInsnNode(167, var14));
                  var3.add(var13.returnLabel);
                  var2.add(var13);
               } else {
                  var3.add(var9.clone(var1));
               }
            } else {
               LabelNode var11 = null;

               for (JSRInlinerAdapter.Instantiation var12 = var1; var12 != null; var12 = var12.previous) {
                  if (var12.subroutine.get(var7)) {
                     var11 = var12.returnLabel;
                  }
               }

               if (var11 == null) {
                  throw new RuntimeException("Instruction #" + var7 + " is a RET not owned by any subroutine");
               }

               var3.add(new JumpInsnNode(167, var11));
            }
         }
      }

      for (TryCatchBlockNode var17 : this.tryCatchBlocks) {
         LabelNode var19 = var1.rangeLabel(var17.start);
         LabelNode var21 = var1.rangeLabel(var17.end);
         if (var19 != var21) {
            LabelNode var25 = var1.gotoLabel(var17.handler);
            if (var19 == null || var21 == null || var25 == null) {
               throw new RuntimeException("Internal error!");
            }

            var4.add(new TryCatchBlockNode(var19, var21, var25, var17.type));
         }
      }

      for (LocalVariableNode var18 : this.localVariables) {
         LabelNode var20 = var1.rangeLabel(var18.start);
         LabelNode var22 = var1.rangeLabel(var18.end);
         if (var20 != var22) {
            var5.add(new LocalVariableNode(var18.name, var18.desc, var18.signature, var20, var22, var18.index));
         }
      }
   }

   private static void log(String var0) {
      System.err.println(var0);
   }

   private class Instantiation extends AbstractMap<LabelNode, LabelNode> {
      final JSRInlinerAdapter.Instantiation previous;
      public final BitSet subroutine;
      public final Map<LabelNode, LabelNode> rangeTable = new HashMap<>();
      public final LabelNode returnLabel;

      Instantiation(JSRInlinerAdapter.Instantiation var2, BitSet var3) {
         this.previous = var2;
         this.subroutine = var3;

         for (JSRInlinerAdapter.Instantiation var4 = var2; var4 != null; var4 = var4.previous) {
            if (var4.subroutine == var3) {
               throw new RuntimeException("Recursive invocation of " + var3);
            }
         }

         if (var2 != null) {
            this.returnLabel = new LabelNode();
         } else {
            this.returnLabel = null;
         }

         LabelNode var9 = null;
         int var5 = 0;

         for (int var6 = JSRInlinerAdapter.this.instructions.size(); var5 < var6; var5++) {
            AbstractInsnNode var7 = JSRInlinerAdapter.this.instructions.get(var5);
            if (var7.getType() == 8) {
               LabelNode var8 = (LabelNode)var7;
               if (var9 == null) {
                  var9 = new LabelNode();
               }

               this.rangeTable.put(var8, var9);
            } else if (this.findOwner(var5) == this) {
               var9 = null;
            }
         }
      }

      public JSRInlinerAdapter.Instantiation findOwner(int var1) {
         if (!this.subroutine.get(var1)) {
            return null;
         }

         if (!JSRInlinerAdapter.this.dualCitizens.get(var1)) {
            return this;
         }

         JSRInlinerAdapter.Instantiation var2 = this;

         for (JSRInlinerAdapter.Instantiation var3 = this.previous; var3 != null; var3 = var3.previous) {
            if (var3.subroutine.get(var1)) {
               var2 = var3;
            }
         }

         return var2;
      }

      public LabelNode gotoLabel(LabelNode var1) {
         JSRInlinerAdapter.Instantiation var2 = this.findOwner(JSRInlinerAdapter.this.instructions.indexOf(var1));
         return var2.rangeTable.get(var1);
      }

      public LabelNode rangeLabel(LabelNode var1) {
         return this.rangeTable.get(var1);
      }

      @Override
      public Set<Entry<LabelNode, LabelNode>> entrySet() {
         return null;
      }

      public LabelNode get(Object var1) {
         return this.gotoLabel((LabelNode)var1);
      }
   }
}
