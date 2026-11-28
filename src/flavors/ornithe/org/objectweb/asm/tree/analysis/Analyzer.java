package org.objectweb.asm.tree.analysis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Analyzer<V extends Value> implements Opcodes {
   private final Interpreter<V> interpreter;
   private int n;
   private InsnList insns;
   private List<TryCatchBlockNode>[] handlers;
   private Frame<V>[] frames;
   private Subroutine[] subroutines;
   private boolean[] queued;
   private int[] queue;
   private int top;

   public Analyzer(Interpreter<V> var1) {
      this.interpreter = var1;
   }

   public Frame<V>[] analyze(String var1, MethodNode var2) throws AnalyzerException {
      if ((var2.access & 1280) != 0) {
         this.frames = new Frame[0];
         return this.frames;
      }

      this.n = var2.instructions.size();
      this.insns = var2.instructions;
      this.handlers = new List[this.n];
      this.frames = new Frame[this.n];
      this.subroutines = new Subroutine[this.n];
      this.queued = new boolean[this.n];
      this.queue = new int[this.n];
      this.top = 0;

      for (int var3 = 0; var3 < var2.tryCatchBlocks.size(); var3++) {
         TryCatchBlockNode var4 = var2.tryCatchBlocks.get(var3);
         int var5 = this.insns.indexOf(var4.start);
         int var6 = this.insns.indexOf(var4.end);

         for (int var7 = var5; var7 < var6; var7++) {
            List var8 = this.handlers[var7];
            if (var8 == null) {
               var8 = new ArrayList();
               this.handlers[var7] = var8;
            }

            var8.add(var4);
         }
      }

      Subroutine var23 = new Subroutine(null, var2.maxLocals, null);
      ArrayList var24 = new ArrayList();
      HashMap var25 = new HashMap();
      this.findSubroutine(0, var23, var24);

      while (!var24.isEmpty()) {
         JumpInsnNode var26 = (JumpInsnNode)var24.remove(0);
         Subroutine var29 = (Subroutine)var25.get(var26.label);
         if (var29 == null) {
            var29 = new Subroutine(var26.label, var2.maxLocals, var26);
            var25.put(var26.label, var29);
            this.findSubroutine(this.insns.indexOf(var26.label), var29, var24);
         } else {
            var29.callers.add(var26);
         }
      }

      for (int var27 = 0; var27 < this.n; var27++) {
         if (this.subroutines[var27] != null && this.subroutines[var27].start == null) {
            this.subroutines[var27] = null;
         }
      }

      Frame var28 = this.newFrame(var2.maxLocals, var2.maxStack);
      Frame var31 = this.newFrame(var2.maxLocals, var2.maxStack);
      var28.setReturn(this.interpreter.newValue(Type.getReturnType(var2.desc)));
      Type[] var32 = Type.getArgumentTypes(var2.desc);
      int var9 = 0;
      if ((var2.access & 8) == 0) {
         Type var10 = Type.getObjectType(var1);
         var28.setLocal(var9++, this.interpreter.newValue(var10));
      }

      for (int var33 = 0; var33 < var32.length; var33++) {
         var28.setLocal(var9++, this.interpreter.newValue(var32[var33]));
         if (var32[var33].getSize() == 2) {
            var28.setLocal(var9++, this.interpreter.newValue(null));
         }
      }

      while (var9 < var2.maxLocals) {
         var28.setLocal(var9++, this.interpreter.newValue(null));
      }

      this.merge(0, var28, null);
      this.init(var1, var2);

      while (this.top > 0) {
         int var34 = this.queue[--this.top];
         Frame var11 = this.frames[var34];
         Subroutine var12 = this.subroutines[var34];
         this.queued[var34] = false;
         AbstractInsnNode var13 = null;

         try {
            var13 = var2.instructions.get(var34);
            int var14 = var13.getOpcode();
            int var15 = var13.getType();
            if (var15 != 8 && var15 != 15 && var15 != 14) {
               var28.init(var11).execute(var13, this.interpreter);
               var12 = var12 == null ? null : var12.copy();
               if (var13 instanceof JumpInsnNode) {
                  JumpInsnNode var16 = (JumpInsnNode)var13;
                  if (var14 != 167 && var14 != 168) {
                     this.merge(var34 + 1, var28, var12);
                     this.newControlFlowEdge(var34, var34 + 1);
                  }

                  int var17 = this.insns.indexOf(var16.label);
                  if (var14 == 168) {
                     this.merge(var17, var28, new Subroutine(var16.label, var2.maxLocals, var16));
                  } else {
                     this.merge(var17, var28, var12);
                  }

                  this.newControlFlowEdge(var34, var17);
               } else if (var13 instanceof LookupSwitchInsnNode) {
                  LookupSwitchInsnNode var35 = (LookupSwitchInsnNode)var13;
                  int var41 = this.insns.indexOf(var35.dflt);
                  this.merge(var41, var28, var12);
                  this.newControlFlowEdge(var34, var41);

                  for (int var18 = 0; var18 < var35.labels.size(); var18++) {
                     LabelNode var19 = var35.labels.get(var18);
                     var41 = this.insns.indexOf(var19);
                     this.merge(var41, var28, var12);
                     this.newControlFlowEdge(var34, var41);
                  }
               } else if (var13 instanceof TableSwitchInsnNode) {
                  TableSwitchInsnNode var36 = (TableSwitchInsnNode)var13;
                  int var43 = this.insns.indexOf(var36.dflt);
                  this.merge(var43, var28, var12);
                  this.newControlFlowEdge(var34, var43);

                  for (int var47 = 0; var47 < var36.labels.size(); var47++) {
                     LabelNode var50 = var36.labels.get(var47);
                     var43 = this.insns.indexOf(var50);
                     this.merge(var43, var28, var12);
                     this.newControlFlowEdge(var34, var43);
                  }
               } else if (var14 == 169) {
                  if (var12 == null) {
                     throw new AnalyzerException(var13, "RET instruction outside of a sub routine");
                  }

                  for (int var37 = 0; var37 < var12.callers.size(); var37++) {
                     JumpInsnNode var45 = var12.callers.get(var37);
                     int var48 = this.insns.indexOf(var45);
                     if (this.frames[var48] != null) {
                        this.merge(var48 + 1, this.frames[var48], var28, this.subroutines[var48], var12.access);
                        this.newControlFlowEdge(var34, var48 + 1);
                     }
                  }
               } else if (var14 != 191 && (var14 < 172 || var14 > 177)) {
                  if (var12 != null) {
                     if (var13 instanceof VarInsnNode) {
                        int var39 = ((VarInsnNode)var13).var;
                        var12.access[var39] = true;
                        if (var14 == 22 || var14 == 24 || var14 == 55 || var14 == 57) {
                           var12.access[var39 + 1] = true;
                        }
                     } else if (var13 instanceof IincInsnNode) {
                        int var38 = ((IincInsnNode)var13).var;
                        var12.access[var38] = true;
                     }
                  }

                  this.merge(var34 + 1, var28, var12);
                  this.newControlFlowEdge(var34, var34 + 1);
               }
            } else {
               this.merge(var34 + 1, var11, var12);
               this.newControlFlowEdge(var34, var34 + 1);
            }

            List var40 = this.handlers[var34];
            if (var40 != null) {
               for (int var46 = 0; var46 < var40.size(); var46++) {
                  TryCatchBlockNode var49 = (TryCatchBlockNode)var40.get(var46);
                  Type var51;
                  if (var49.type == null) {
                     var51 = Type.getObjectType("java/lang/Throwable");
                  } else {
                     var51 = Type.getObjectType(var49.type);
                  }

                  int var20 = this.insns.indexOf(var49.handler);
                  if (this.newControlFlowExceptionEdge(var34, var49)) {
                     var31.init(var11);
                     var31.clearStack();
                     var31.push(this.interpreter.newValue(var51));
                     this.merge(var20, var31, var12);
                  }
               }
            }
         } catch (AnalyzerException var21) {
            throw new AnalyzerException(var21.node, "Error at instruction " + var34 + ": " + var21.getMessage(), var21);
         } catch (Exception var22) {
            throw new AnalyzerException(var13, "Error at instruction " + var34 + ": " + var22.getMessage(), var22);
         }
      }

      return this.frames;
   }

   private void findSubroutine(int var1, Subroutine var2, List<AbstractInsnNode> var3) throws AnalyzerException {
      while (var1 >= 0 && var1 < this.n) {
         if (this.subroutines[var1] != null) {
            return;
         }

         this.subroutines[var1] = var2.copy();
         AbstractInsnNode var4 = this.insns.get(var1);
         if (var4 instanceof JumpInsnNode) {
            if (var4.getOpcode() == 168) {
               var3.add(var4);
            } else {
               JumpInsnNode var5 = (JumpInsnNode)var4;
               this.findSubroutine(this.insns.indexOf(var5.label), var2, var3);
            }
         } else if (var4 instanceof TableSwitchInsnNode) {
            TableSwitchInsnNode var8 = (TableSwitchInsnNode)var4;
            this.findSubroutine(this.insns.indexOf(var8.dflt), var2, var3);

            for (int var6 = var8.labels.size() - 1; var6 >= 0; var6--) {
               LabelNode var7 = var8.labels.get(var6);
               this.findSubroutine(this.insns.indexOf(var7), var2, var3);
            }
         } else if (var4 instanceof LookupSwitchInsnNode) {
            LookupSwitchInsnNode var9 = (LookupSwitchInsnNode)var4;
            this.findSubroutine(this.insns.indexOf(var9.dflt), var2, var3);

            for (int var11 = var9.labels.size() - 1; var11 >= 0; var11--) {
               LabelNode var13 = var9.labels.get(var11);
               this.findSubroutine(this.insns.indexOf(var13), var2, var3);
            }
         }

         List var10 = this.handlers[var1];
         if (var10 != null) {
            for (int var12 = 0; var12 < var10.size(); var12++) {
               TryCatchBlockNode var14 = (TryCatchBlockNode)var10.get(var12);
               this.findSubroutine(this.insns.indexOf(var14.handler), var2, var3);
            }
         }

         switch (var4.getOpcode()) {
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
               var1++;
         }
      }

      throw new AnalyzerException(null, "Execution can fall off end of the code");
   }

   public Frame<V>[] getFrames() {
      return this.frames;
   }

   public List<TryCatchBlockNode> getHandlers(int var1) {
      return this.handlers[var1];
   }

   protected void init(String var1, MethodNode var2) throws AnalyzerException {
   }

   protected Frame<V> newFrame(int var1, int var2) {
      return new Frame<>(var1, var2);
   }

   protected Frame<V> newFrame(Frame<? extends V> var1) {
      return new Frame<>(var1);
   }

   protected void newControlFlowEdge(int var1, int var2) {
   }

   protected boolean newControlFlowExceptionEdge(int var1, int var2) {
      return true;
   }

   protected boolean newControlFlowExceptionEdge(int var1, TryCatchBlockNode var2) {
      return this.newControlFlowExceptionEdge(var1, this.insns.indexOf(var2.handler));
   }

   private void merge(int var1, Frame<V> var2, Subroutine var3) throws AnalyzerException {
      Frame var4 = this.frames[var1];
      Subroutine var5 = this.subroutines[var1];
      boolean var6;
      if (var4 == null) {
         this.frames[var1] = this.newFrame(var2);
         var6 = true;
      } else {
         var6 = var4.merge(var2, this.interpreter);
      }

      if (var5 == null) {
         if (var3 != null) {
            this.subroutines[var1] = var3.copy();
            var6 = true;
         }
      } else if (var3 != null) {
         var6 |= var5.merge(var3);
      }

      if (var6 && !this.queued[var1]) {
         this.queued[var1] = true;
         this.queue[this.top++] = var1;
      }
   }

   private void merge(int var1, Frame<V> var2, Frame<V> var3, Subroutine var4, boolean[] var5) throws AnalyzerException {
      Frame var6 = this.frames[var1];
      Subroutine var7 = this.subroutines[var1];
      var3.merge(var2, var5);
      boolean var8;
      if (var6 == null) {
         this.frames[var1] = this.newFrame(var3);
         var8 = true;
      } else {
         var8 = var6.merge(var3, this.interpreter);
      }

      if (var7 != null && var4 != null) {
         var8 |= var7.merge(var4);
      }

      if (var8 && !this.queued[var1]) {
         this.queued[var1] = true;
         this.queue[this.top++] = var1;
      }
   }
}
