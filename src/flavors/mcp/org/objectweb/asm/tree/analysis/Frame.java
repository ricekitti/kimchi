package org.objectweb.asm.tree.analysis;

import java.util.ArrayList;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Frame<V extends Value> {
   private V returnValue;
   private V[] values;
   private int locals;
   private int top;

   public Frame(int var1, int var2) {
      this.values = (V[])(new Value[var1 + var2]);
      this.locals = var1;
   }

   public Frame(Frame<? extends V> var1) {
      this(var1.locals, var1.values.length - var1.locals);
      this.init(var1);
   }

   public Frame<V> init(Frame<? extends V> var1) {
      this.returnValue = var1.returnValue;
      System.arraycopy(var1.values, 0, this.values, 0, this.values.length);
      this.top = var1.top;
      return this;
   }

   public void setReturn(V var1) {
      this.returnValue = (V)var1;
   }

   public int getLocals() {
      return this.locals;
   }

   public int getMaxStackSize() {
      return this.values.length - this.locals;
   }

   public V getLocal(int var1) throws IndexOutOfBoundsException {
      if (var1 >= this.locals) {
         throw new IndexOutOfBoundsException("Trying to access an inexistant local variable");
      } else {
         return this.values[var1];
      }
   }

   public void setLocal(int var1, V var2) throws IndexOutOfBoundsException {
      if (var1 >= this.locals) {
         throw new IndexOutOfBoundsException("Trying to access an inexistant local variable " + var1);
      }

      this.values[var1] = (V)var2;
   }

   public int getStackSize() {
      return this.top;
   }

   public V getStack(int var1) throws IndexOutOfBoundsException {
      return this.values[var1 + this.locals];
   }

   public void clearStack() {
      this.top = 0;
   }

   public V pop() throws IndexOutOfBoundsException {
      if (this.top == 0) {
         throw new IndexOutOfBoundsException("Cannot pop operand off an empty stack.");
      } else {
         return this.values[--this.top + this.locals];
      }
   }

   public void push(V var1) throws IndexOutOfBoundsException {
      if (this.top + this.locals >= this.values.length) {
         throw new IndexOutOfBoundsException("Insufficient maximum stack size.");
      }

      this.values[this.top++ + this.locals] = (V)var1;
   }

   public void execute(AbstractInsnNode var1, Interpreter<V> var2) throws AnalyzerException {
      switch (var1.getOpcode()) {
         case 0:
         case 167:
         case 169:
            break;
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
            this.push((V)var2.newOperation(var1));
            break;
         case 19:
         case 20:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 196:
         default:
            throw new RuntimeException("Illegal opcode " + var1.getOpcode());
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
            this.push((V)var2.copyOperation(var1, this.getLocal(((VarInsnNode)var1).var)));
            break;
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
            Value var39 = this.pop();
            Value var25 = this.pop();
            this.push((V)var2.binaryOperation(var1, var25, var39));
            break;
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
            Value var24 = var2.copyOperation(var1, this.pop());
            int var46 = ((VarInsnNode)var1).var;
            this.setLocal(var46, (V)var24);
            if (var24.getSize() == 2) {
               this.setLocal(var46 + 1, (V)var2.newValue(null));
            }

            if (var46 > 0) {
               Value var49 = this.getLocal(var46 - 1);
               if (var49 != null && var49.getSize() == 2) {
                  this.setLocal(var46 - 1, (V)var2.newValue(null));
               }
            }
            break;
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
            Value var43 = this.pop();
            Value var38 = this.pop();
            Value var23 = this.pop();
            var2.ternaryOperation(var1, var23, var38, var43);
            break;
         case 87:
            if (this.pop().getSize() == 2) {
               throw new AnalyzerException(var1, "Illegal use of POP");
            }
            break;
         case 88:
            if (this.pop().getSize() == 1 && this.pop().getSize() != 1) {
               throw new AnalyzerException(var1, "Illegal use of POP2");
            }
            break;
         case 89:
            Value var22 = this.pop();
            if (var22.getSize() != 1) {
               throw new AnalyzerException(var1, "Illegal use of DUP");
            }

            this.push((V)var22);
            this.push((V)var2.copyOperation(var1, var22));
            break;
         case 90:
            Value var21 = this.pop();
            Value var37 = this.pop();
            if (var21.getSize() != 1 || var37.getSize() != 1) {
               throw new AnalyzerException(var1, "Illegal use of DUP_X1");
            }

            this.push((V)var2.copyOperation(var1, var21));
            this.push((V)var37);
            this.push((V)var21);
            break;
         case 91:
            Value var20 = this.pop();
            if (var20.getSize() != 1) {
               throw new AnalyzerException(var1, "Illegal use of DUP_X2");
            }

            Value var36 = this.pop();
            if (var36.getSize() == 1) {
               Value var42 = this.pop();
               if (var42.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP_X2");
               }

               this.push((V)var2.copyOperation(var1, var20));
               this.push((V)var42);
               this.push((V)var36);
               this.push((V)var20);
            } else {
               this.push((V)var2.copyOperation(var1, var20));
               this.push((V)var36);
               this.push((V)var20);
            }
            break;
         case 92:
            Value var19 = this.pop();
            if (var19.getSize() == 1) {
               Value var35 = this.pop();
               if (var35.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP2");
               }

               this.push((V)var35);
               this.push((V)var19);
               this.push((V)var2.copyOperation(var1, var35));
               this.push((V)var2.copyOperation(var1, var19));
            } else {
               this.push((V)var19);
               this.push((V)var2.copyOperation(var1, var19));
            }
            break;
         case 93:
            Value var18 = this.pop();
            if (var18.getSize() == 1) {
               Value var33 = this.pop();
               if (var33.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP2_X1");
               }

               Value var41 = this.pop();
               if (var41.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP2_X1");
               }

               this.push((V)var2.copyOperation(var1, var33));
               this.push((V)var2.copyOperation(var1, var18));
               this.push((V)var41);
               this.push((V)var33);
               this.push((V)var18);
            } else {
               Value var34 = this.pop();
               if (var34.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP2_X1");
               }

               this.push((V)var2.copyOperation(var1, var18));
               this.push((V)var34);
               this.push((V)var18);
            }
            break;
         case 94:
            Value var17 = this.pop();
            if (var17.getSize() == 1) {
               Value var31 = this.pop();
               if (var31.getSize() != 1) {
                  throw new AnalyzerException(var1, "Illegal use of DUP2_X2");
               }

               Value var5 = this.pop();
               if (var5.getSize() == 1) {
                  Value var6 = this.pop();
                  if (var6.getSize() != 1) {
                     throw new AnalyzerException(var1, "Illegal use of DUP2_X2");
                  }

                  this.push((V)var2.copyOperation(var1, var31));
                  this.push((V)var2.copyOperation(var1, var17));
                  this.push((V)var6);
                  this.push((V)var5);
                  this.push((V)var31);
                  this.push((V)var17);
               } else {
                  this.push((V)var2.copyOperation(var1, var31));
                  this.push((V)var2.copyOperation(var1, var17));
                  this.push((V)var5);
                  this.push((V)var31);
                  this.push((V)var17);
               }
            } else {
               Value var32 = this.pop();
               if (var32.getSize() == 1) {
                  Value var40 = this.pop();
                  if (var40.getSize() != 1) {
                     throw new AnalyzerException(var1, "Illegal use of DUP2_X2");
                  }

                  this.push((V)var2.copyOperation(var1, var17));
                  this.push((V)var40);
                  this.push((V)var32);
                  this.push((V)var17);
               } else {
                  this.push((V)var2.copyOperation(var1, var17));
                  this.push((V)var32);
                  this.push((V)var17);
               }
            }
            break;
         case 95:
            Value var30 = this.pop();
            Value var16 = this.pop();
            if (var16.getSize() != 1 || var30.getSize() != 1) {
               throw new AnalyzerException(var1, "Illegal use of SWAP");
            }

            this.push((V)var2.copyOperation(var1, var30));
            this.push((V)var2.copyOperation(var1, var16));
            break;
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         case 115:
            Value var29 = this.pop();
            Value var15 = this.pop();
            this.push((V)var2.binaryOperation(var1, var15, var29));
            break;
         case 116:
         case 117:
         case 118:
         case 119:
            this.push((V)var2.unaryOperation(var1, this.pop()));
            break;
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
            Value var28 = this.pop();
            Value var14 = this.pop();
            this.push((V)var2.binaryOperation(var1, var14, var28));
            break;
         case 132:
            int var8 = ((IincInsnNode)var1).var;
            this.setLocal(var8, (V)var2.unaryOperation(var1, this.getLocal(var8)));
            break;
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
            this.push((V)var2.unaryOperation(var1, this.pop()));
            break;
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
            Value var27 = this.pop();
            Value var13 = this.pop();
            this.push((V)var2.binaryOperation(var1, var13, var27));
            break;
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
            var2.unaryOperation(var1, this.pop());
            break;
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
            Value var26 = this.pop();
            Value var12 = this.pop();
            var2.binaryOperation(var1, var12, var26);
            break;
         case 168:
            this.push((V)var2.newOperation(var1));
            break;
         case 170:
         case 171:
            var2.unaryOperation(var1, this.pop());
            break;
         case 172:
         case 173:
         case 174:
         case 175:
         case 176:
            Value var11 = this.pop();
            var2.unaryOperation(var1, var11);
            var2.returnOperation(var1, var11, this.returnValue);
            break;
         case 177:
            if (this.returnValue != null) {
               throw new AnalyzerException(var1, "Incompatible return type");
            }
            break;
         case 178:
            this.push((V)var2.newOperation(var1));
            break;
         case 179:
            var2.unaryOperation(var1, this.pop());
            break;
         case 180:
            this.push((V)var2.unaryOperation(var1, this.pop()));
            break;
         case 181:
            Value var4 = this.pop();
            Value var3 = this.pop();
            var2.binaryOperation(var1, var3, var4);
            break;
         case 182:
         case 183:
         case 184:
         case 185:
            ArrayList var45 = new ArrayList();
            String var48 = ((MethodInsnNode)var1).desc;

            for (int var50 = Type.getArgumentTypes(var48).length; var50 > 0; var50--) {
               var45.add(0, this.pop());
            }

            if (var1.getOpcode() != 184) {
               var45.add(0, this.pop());
            }

            if (Type.getReturnType(var48) == Type.VOID_TYPE) {
               var2.naryOperation(var1, var45);
            } else {
               this.push((V)var2.naryOperation(var1, var45));
            }
            break;
         case 186:
            ArrayList var44 = new ArrayList();
            String var47 = ((InvokeDynamicInsnNode)var1).desc;

            for (int var10 = Type.getArgumentTypes(var47).length; var10 > 0; var10--) {
               var44.add(0, this.pop());
            }

            if (Type.getReturnType(var47) == Type.VOID_TYPE) {
               var2.naryOperation(var1, var44);
            } else {
               this.push((V)var2.naryOperation(var1, var44));
            }
            break;
         case 187:
            this.push((V)var2.newOperation(var1));
            break;
         case 188:
         case 189:
         case 190:
            this.push((V)var2.unaryOperation(var1, this.pop()));
            break;
         case 191:
            var2.unaryOperation(var1, this.pop());
            break;
         case 192:
         case 193:
            this.push((V)var2.unaryOperation(var1, this.pop()));
            break;
         case 194:
         case 195:
            var2.unaryOperation(var1, this.pop());
            break;
         case 197:
            ArrayList var7 = new ArrayList();

            for (int var9 = ((MultiANewArrayInsnNode)var1).dims; var9 > 0; var9--) {
               var7.add(0, this.pop());
            }

            this.push((V)var2.naryOperation(var1, var7));
            break;
         case 198:
         case 199:
            var2.unaryOperation(var1, this.pop());
      }
   }

   public boolean merge(Frame<? extends V> var1, Interpreter<V> var2) throws AnalyzerException {
      if (this.top != var1.top) {
         throw new AnalyzerException(null, "Incompatible stack heights");
      }

      boolean var3 = false;

      for (int var4 = 0; var4 < this.locals + this.top; var4++) {
         Value var5 = var2.merge(this.values[var4], var1.values[var4]);
         if (!var5.equals(this.values[var4])) {
            this.values[var4] = (V)var5;
            var3 = true;
         }
      }

      return var3;
   }

   public boolean merge(Frame<? extends V> var1, boolean[] var2) {
      boolean var3 = false;

      for (int var4 = 0; var4 < this.locals; var4++) {
         if (!var2[var4] && !this.values[var4].equals(var1.values[var4])) {
            this.values[var4] = var1.values[var4];
            var3 = true;
         }
      }

      return var3;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.getLocals(); var2++) {
         var1.append(this.getLocal(var2));
      }

      var1.append(' ');

      for (int var3 = 0; var3 < this.getStackSize(); var3++) {
         var1.append(this.getStack(var3).toString());
      }

      return var1.toString();
   }
}
