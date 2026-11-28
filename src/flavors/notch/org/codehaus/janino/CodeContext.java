package org.codehaus.janino;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class CodeContext {
   private static final boolean SUPPRESS_STACK_MAP_TABLE = Boolean.getBoolean(CodeContext.class.getName() + ".suppressStackMapTable");
   private static final int INITIAL_SIZE = 128;
   private final ClassFile classFile;
   private int maxStack;
   private short maxLocals;
   private byte[] code;
   private final CodeContext.Offset beginning;
   private final CodeContext.Inserter end;
   private CodeContext.Inserter currentInserter;
   private final List<CodeContext.ExceptionTableEntry> exceptionTableEntries;
   private final List<Java.LocalVariableSlot> allLocalVars = new ArrayList<>();
   @Nullable
   private CodeContext.LocalScope currentLocalScope;
   private short nextLocalVariableSlot;
   private final List<CodeContext.Relocatable> relocatables = new ArrayList<>();
   private static final Map<Integer, Integer> BRANCH_OPCODE_INVERSION = createBranchOpcodeInversion();

   public CodeContext(ClassFile var1) {
      this.classFile = var1;
      this.maxStack = 0;
      this.maxLocals = 0;
      this.code = new byte[128];
      this.exceptionTableEntries = new ArrayList<>();
      this.beginning = new CodeContext.Offset();
      this.beginning.offset = 0;
      this.currentInserter = new CodeContext.Inserter();
      this.currentInserter.offset = 0;
      this.currentInserter
         .setStackMap(new StackMap(new ClassFile.StackMapTableAttribute.VerificationTypeInfo[0], new ClassFile.StackMapTableAttribute.VerificationTypeInfo[0]));
      this.beginning.next = this.currentInserter;
      this.currentInserter.prev = this.beginning;
      this.end = this.currentInserter;
   }

   public ClassFile getClassFile() {
      return this.classFile;
   }

   public short allocateLocalVariable(short var1) {
      return this.allocateLocalVariable(var1, null, null).getSlotIndex();
   }

   public Java.LocalVariableSlot allocateLocalVariable(short var1, @Nullable String var2, @Nullable IType var3) {
      CodeContext.LocalScope var4 = this.currentLocalScope;
      assert var4 != null : "saveLocalVariables must be called first";
      List var5 = var4.localVars;
      Java.LocalVariableSlot var6 = new Java.LocalVariableSlot(var2, this.nextLocalVariableSlot, var3);
      if (var2 != null) {
         var6.setStart(this.newOffset());
      }

      this.nextLocalVariableSlot += var1;
      var5.add(var6);
      this.allLocalVars.add(var6);
      if (this.nextLocalVariableSlot > this.maxLocals) {
         this.maxLocals = this.nextLocalVariableSlot;
      }

      return var6;
   }

   public List<Java.LocalVariableSlot> saveLocalVariables() {
      return (this.currentLocalScope = new CodeContext.LocalScope(this.currentLocalScope, this.nextLocalVariableSlot, this.currentInserter.getStackMap())).localVars;
   }

   public void restoreLocalVariables() {
      CodeContext.LocalScope var1 = this.currentLocalScope;
      assert var1 != null;

      for (Java.LocalVariableSlot var3 : var1.localVars) {
         if (var3.getName() != null) {
            var3.setEnd(this.newOffset());
         }

         this.allLocalVars.remove(var3);
      }

      this.currentLocalScope = var1.parent;
      this.nextLocalVariableSlot = var1.startingLocalVariableSlot;
      if (this.currentLocalScope != null) {
         StackMap var9 = this.currentInserter.getStackMap();
         if (var9 != null && var9.locals().length > 0) {
            int var10 = 0;
            int var4 = 0;

            for (ClassFile.StackMapTableAttribute.VerificationTypeInfo var8 : var9.locals()) {
               if (var4 >= this.nextLocalVariableSlot) {
                  break;
               }

               var4 += var8.category();
               var10++;
            }

            int var11 = var9.locals().length - var10;

            while (var11-- > 0) {
               var9 = var9.popLocal();
            }

            this.currentInserter.setStackMap(var9);
         }
      }
   }

   public ClassFile.CodeAttribute newCodeAttribute(int var1, boolean var2, boolean var3) {
      ClassFile.CodeAttribute.ExceptionTableEntry[] var4 = new ClassFile.CodeAttribute.ExceptionTableEntry[this.exceptionTableEntries.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         CodeContext.ExceptionTableEntry var6 = this.exceptionTableEntries.get(var5);
         var4[var5] = new ClassFile.CodeAttribute.ExceptionTableEntry(
            (short)var6.startPc.offset, (short)var6.endPc.offset, (short)var6.handlerPc.offset, var6.catchType
         );
      }

      ArrayList var7 = new ArrayList();
      if (var2) {
         var7.add(this.newLineNumberTableAttribute());
      }

      if (var3) {
         ClassFile.LocalVariableTableAttribute var8 = this.newLocalVariableTableAttribute();
         if (var8 != null) {
            var7.add(var8);
         }
      }

      if (!SUPPRESS_STACK_MAP_TABLE) {
         ClassFile.StackMapTableAttribute var9 = this.newStackMapTableAttribute(var1);
         if (var9 != null) {
            var7.add(var9);
         }
      }

      ClassFile.AttributeInfo[] var10 = var7.toArray(new ClassFile.AttributeInfo[var7.size()]);
      return new ClassFile.CodeAttribute(
         this.classFile.addConstantUtf8Info("Code"), (short)this.maxStack, this.maxLocals, Arrays.copyOf(this.code, this.end.offset), var4, var10
      );
   }

   private ClassFile.LineNumberTableAttribute newLineNumberTableAttribute() {
      ArrayList var1 = new ArrayList();

      for (CodeContext.Offset var2 = this.beginning; var2 != null; var2 = var2.next) {
         if (var2 instanceof CodeContext.LineNumberOffset) {
            int var3 = var2.offset;
            if (var3 > 65535) {
               throw new InternalCompilerException("LineNumberTable entry offset out of range");
            }

            short var4 = ((CodeContext.LineNumberOffset)var2).lineNumber;
            var1.add(new ClassFile.LineNumberTableAttribute.Entry((short)var3, var4));
         }
      }

      ClassFile.LineNumberTableAttribute.Entry[] var5 = var1.toArray(new ClassFile.LineNumberTableAttribute.Entry[var1.size()]);
      return new ClassFile.LineNumberTableAttribute(this.classFile.addConstantUtf8Info("LineNumberTable"), var5);
   }

   @Nullable
   private ClassFile.StackMapTableAttribute newStackMapTableAttribute(int var1) {
      CodeContext.Offset var2 = this.beginning.next;
      CodeContext.Offset var3 = null;

      while (var2 != this.end && var2.stackMap.locals().length < var1) {
         var2 = var2.next;
      }

      var3 = var2;
      var2 = var2.next;
      ArrayList var4 = new ArrayList();

      while (var2 != null && var2.offset != this.end.offset) {
         if (var2 instanceof CodeContext.BasicBlock) {
            for (CodeContext.Offset var5 = var2.next; var5 != null && var5.offset == var2.offset; var5 = var5.next) {
               if (var5 instanceof CodeContext.BasicBlock) {
                  var2 = var5;
               }
            }

            if (var2.getStackMap() != null) {
               int var15 = var4.isEmpty() ? var2.offset : var2.offset - var3.offset - 1;
               ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var6 = var2.getStackMap().operands();
               int var7 = var6.length;
               ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var8 = var2.getStackMap().locals();
               int var9 = var8.length;
               ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var10 = var3.getStackMap().locals();
               int var11 = var10.length;
               int var12 = 99;
               if (var7 == 0 && Arrays.equals(var8, var10)) {
                  if (var15 <= 63) {
                     var4.add(new ClassFile.StackMapTableAttribute.SameFrame(var15));
                  } else {
                     var4.add(new ClassFile.StackMapTableAttribute.SameFrameExtended(var15));
                  }
               } else if (var7 == 1 && Arrays.equals(var8, var10)) {
                  if (var15 <= 63) {
                     var4.add(new ClassFile.StackMapTableAttribute.SameLocals1StackItemFrame(var15, var6[0]));
                  } else {
                     var4.add(new ClassFile.StackMapTableAttribute.SameLocals1StackItemFrameExtended(var15, var6[0]));
                  }
               } else if (var7 == 0 && (var12 = var11 - var9) >= 1 && var12 <= 3 && Arrays.equals(var8, Arrays.copyOf(var10, var9))) {
                  var4.add(new ClassFile.StackMapTableAttribute.ChopFrame(var15, var12));
               } else if (var7 == 0 && (var12 = var9 - var11) >= 1 && var12 <= 3 && Arrays.equals(var10, Arrays.copyOf(var8, var11))) {
                  var4.add(new ClassFile.StackMapTableAttribute.AppendFrame(var15, Arrays.copyOfRange(var8, var11, var9)));
               } else {
                  var4.add(new ClassFile.StackMapTableAttribute.FullFrame(var15, var8, var6));
               }

               var3 = var2;
            }
         }

         var2 = var2.next;
      }

      return var4.isEmpty()
         ? null
         : new ClassFile.StackMapTableAttribute(
            this.classFile.addConstantUtf8Info("StackMapTable"), var4.toArray(new ClassFile.StackMapTableAttribute.StackMapFrame[var4.size()])
         );
   }

   private static IClass rawTypeOf(IType var0) {
      while (var0 instanceof IParameterizedType) {
         var0 = ((IParameterizedType)var0).getRawType();
      }

      assert var0 instanceof IClass;
      return (IClass)var0;
   }

   @Nullable
   protected ClassFile.LocalVariableTableAttribute newLocalVariableTableAttribute() {
      ArrayList var1 = new ArrayList();

      for (Java.LocalVariableSlot var3 : this.getAllLocalVars()) {
         String var4 = var3.getName();
         if (var4 != null) {
            String var5 = rawTypeOf(var3.getType()).getDescriptor();
            short var6 = this.classFile.addConstantUtf8Info(var5);
            short var7 = this.classFile.addConstantUtf8Info(var4);
            CodeContext.Offset var8 = var3.getStart();
            CodeContext.Offset var9 = var3.getEnd();
            assert var8 != null;
            assert var9 != null;
            var1.add(new ClassFile.LocalVariableTableAttribute.Entry((short)var8.offset, (short)(var9.offset - var8.offset), var7, var6, var3.getSlotIndex()));
         }
      }

      return var1.isEmpty()
         ? null
         : new ClassFile.LocalVariableTableAttribute(
            this.classFile.addConstantUtf8Info("LocalVariableTable"), var1.toArray(new ClassFile.LocalVariableTableAttribute.Entry[var1.size()])
         );
   }

   public void fixUpAndRelocate() {
      this.maybeGrow();
      this.fixUp();
      this.relocate();
   }

   private void maybeGrow() {
      for (int var1 = 0; var1 < this.relocatables.size(); var1++) {
         this.relocatables.get(var1).grow();
      }
   }

   private void fixUp() {
      for (CodeContext.Offset var1 = this.beginning; var1 != this.end; var1 = var1.next) {
         assert var1 != null;
         if (var1 instanceof CodeContext.FixUp) {
            ((CodeContext.FixUp)var1).fixUp();
         }
      }
   }

   private void relocate() {
      for (CodeContext.Relocatable var2 : this.relocatables) {
         var2.relocate();
      }
   }

   public void write(byte[] var1) {
      if (var1.length != 0) {
         int var2 = this.makeSpace(var1.length);
         System.arraycopy(var1, 0, this.code, var2, var1.length);
      }
   }

   public void write(byte var1) {
      int var2 = this.makeSpace(1);
      this.code[var2] = var1;
   }

   public void write(byte var1, byte var2) {
      int var3 = this.makeSpace(2);
      this.code[var3++] = var1;
      this.code[var3] = var2;
   }

   public void write(byte var1, byte var2, byte var3) {
      int var4 = this.makeSpace(3);
      this.code[var4++] = var1;
      this.code[var4++] = var2;
      this.code[var4] = var3;
   }

   public void write(byte var1, byte var2, byte var3, byte var4) {
      int var5 = this.makeSpace(4);
      this.code[var5++] = var1;
      this.code[var5++] = var2;
      this.code[var5++] = var3;
      this.code[var5] = var4;
   }

   public void write(byte var1, byte var2, byte var3, byte var4, byte var5) {
      int var6 = this.makeSpace(5);
      this.code[var6++] = var1;
      this.code[var6++] = var2;
      this.code[var6++] = var3;
      this.code[var6++] = var4;
      this.code[var6] = var5;
   }

   public void addLineNumberOffset(int var1) {
      if (var1 != -1) {
         if (var1 > 65535) {
            var1 = 65535;
         }

         for (CodeContext.Offset var2 = this.currentInserter.prev; var2 != this.beginning; var2 = var2.prev) {
            assert var2 != null;
            if (var2 instanceof CodeContext.LineNumberOffset) {
               if ((((CodeContext.LineNumberOffset)var2).lineNumber & '\uffff') == var1) {
                  return;
               }
               break;
            }
         }

         CodeContext.LineNumberOffset var4 = new CodeContext.LineNumberOffset(this.currentInserter.offset, this.currentInserter.getStackMap(), (short)var1);
         CodeContext.Offset var3 = this.currentInserter.prev;
         assert var3 != null;
         var4.prev = var3;
         var4.next = this.currentInserter;
         var3.next = var4;
         this.currentInserter.prev = var4;
      }
   }

   public int makeSpace(int var1) {
      int var2 = this.currentInserter.offset;
      if (var1 != 0) {
         if (var1 < 0) {
            assert var2 <= this.end.offset + var1;
            System.arraycopy(this.code, var2 - var1, this.code, var2, this.end.offset - var2 + var1);

            for (CodeContext.Offset var3 = this.currentInserter.next; var3 != null; var3 = var3.next) {
               var3.offset += var1;
            }
         } else if (this.end.offset + var1 <= this.code.length) {
            if (var2 != this.end.offset) {
               System.arraycopy(this.code, var2, this.code, var2 + var1, this.end.offset - var2);
               Arrays.fill(this.code, var2, var2 + var1, (byte)0);
            }

            for (CodeContext.Offset var6 = this.currentInserter; var6 != null; var6 = var6.next) {
               var6.offset += var1;
            }
         } else {
            byte[] var7 = this.code;
            int var4 = Math.max(Math.min(var7.length * 2, 65535), var7.length + var1);
            if (var4 > 65535) {
               throw new InternalCompilerException("Code grows beyond 64 KB");
            }

            this.code = new byte[var4];
            System.arraycopy(var7, 0, this.code, 0, var2);
            System.arraycopy(var7, var2, this.code, var2 + var1, this.end.offset - var2);
            Arrays.fill(this.code, var2, var2 + var1, (byte)0);

            for (CodeContext.Offset var5 = this.currentInserter; var5 != null; var5 = var5.next) {
               var5.offset += var1;
            }
         }
      }

      return var2;
   }

   public void writeShort(int var1) {
      this.write((byte)(var1 >> 8), (byte)var1);
   }

   public void writeBranch(int var1, CodeContext.Offset var2) {
      assert var2 instanceof CodeContext.BasicBlock;
      if (var2.offset == -1 && var2.stackMap == null) {
         var2.stackMap = this.currentInserter.getStackMap();
      }

      short var3 = 168;
      if ((var1 < 153 || var1 > var3) && (var1 < 198 || var1 > 199)) {
         if (var1 < 200 || var1 > 201) {
            throw new AssertionError(var1);
         }

         this.relocatables.add(new CodeContext.Branch(var1, var2));
         this.write((byte)var1, (byte)-1, (byte)-1, (byte)-1, (byte)-1);
      } else {
         this.relocatables.add(new CodeContext.Branch(var1, var2));
         this.write((byte)var1, (byte)-1, (byte)-1);
      }
   }

   private static int invertBranchOpcode(int var0) {
      Integer var1 = BRANCH_OPCODE_INVERSION.get(var0);
      assert var1 != null : var0;
      return var1;
   }

   private static Map<Integer, Integer> createBranchOpcodeInversion() {
      HashMap var0 = new HashMap();
      var0.put(165, 166);
      var0.put(166, 165);
      var0.put(159, 160);
      var0.put(160, 159);
      var0.put(162, 161);
      var0.put(161, 162);
      var0.put(163, 164);
      var0.put(164, 163);
      var0.put(153, 154);
      var0.put(154, 153);
      var0.put(156, 155);
      var0.put(155, 156);
      var0.put(157, 158);
      var0.put(158, 157);
      var0.put(198, 199);
      var0.put(199, 198);
      return Collections.unmodifiableMap(var0);
   }

   public void writeOffset(CodeContext.Offset var1, CodeContext.Offset var2) {
      CodeContext.FourByteOffset var3 = new CodeContext.FourByteOffset();
      var3.set();
      this.relocatables.add(new CodeContext.OffsetBranch(var3, var1, var2));
      this.makeSpace(4);
   }

   public CodeContext.Offset newOffset() {
      CodeContext.Offset var1 = new CodeContext.Offset();
      var1.set();
      return var1;
   }

   public CodeContext.Offset newBasicBlock() {
      CodeContext.BasicBlock var1 = new CodeContext.BasicBlock();
      var1.set();
      return var1;
   }

   public CodeContext.Inserter newInserter() {
      CodeContext.Inserter var1 = new CodeContext.Inserter();
      var1.set();
      return var1;
   }

   public CodeContext.Inserter currentInserter() {
      return this.currentInserter;
   }

   public void pushInserter(CodeContext.Inserter var1) {
      var1.getStackMap();
      if (var1.nextInserter != null) {
         throw new InternalCompilerException("An Inserter can only be pushed once at a time");
      }

      var1.nextInserter = this.currentInserter;
      this.currentInserter = var1;
   }

   public void popInserter() {
      CodeContext.Inserter var1 = this.currentInserter.nextInserter;
      if (var1 == null) {
         throw new InternalCompilerException("Code inserter stack underflow");
      }

      var1.getStackMap();
      this.currentInserter.nextInserter = null;
      this.currentInserter = var1;
   }

   @Nullable
   private static final StackMap mergeStackMaps(@Nullable StackMap var0, @Nullable StackMap var1) {
      if (var0 == null) {
         return var1;
      }

      if (var1 == null) {
         return var0;
      }

      if (var0 == var1) {
         return var0;
      }

      if (var0.equals(var1)) {
         return var0;
      }

      if (!Arrays.equals(var0.operands(), var1.operands())) {
         throw new InternalCompilerException("Inconsistent operand stack: " + var0 + " vs. " + var1);
      }

      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var2 = var0.locals();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var3 = var1.locals();
      ArrayList var4 = new ArrayList();
      int var5 = 0;
      int var6 = 0;

      while (var5 < var2.length && var6 < var3.length) {
         ClassFile.StackMapTableAttribute.VerificationTypeInfo var7 = var2[var5++];
         ClassFile.StackMapTableAttribute.VerificationTypeInfo var8 = var3[var6++];
         if (var7.equals(var8)) {
            var4.add(var7);
         } else {
            if (var7 == ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO && var8.category() == 2) {
               assert var5 < var2.length;
               assert var2[var5] == ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO;
               var5++;
               var4.add(ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO);
            } else if (var8 == ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO && var7.category() == 2) {
               assert var6 < var3.length;
               assert var3[var6] == ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO;
               var6++;
               var4.add(ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO);
            }

            var4.add(ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO);
         }
      }

      return new StackMap(var4.toArray(new ClassFile.StackMapTableAttribute.VerificationTypeInfo[var4.size()]), var0.operands());
   }

   public void addExceptionTableEntry(CodeContext.Offset var1, CodeContext.Offset var2, CodeContext.Offset var3, @Nullable String var4) {
      this.exceptionTableEntries.add(new CodeContext.ExceptionTableEntry(var1, var2, var3, var4 == null ? 0 : this.classFile.addConstantClassInfo(var4)));
   }

   public List<Java.LocalVariableSlot> getAllLocalVars() {
      return this.allLocalVars;
   }

   public void removeCode(CodeContext.Offset var1, CodeContext.Offset var2) {
      if (var1 != var2) {
         int var3 = var2.offset - var1.offset;
         assert var3 >= 0;
         if (var3 != 0) {
            System.arraycopy(this.code, var2.offset, this.code, var1.offset, this.end.offset - var2.offset);
            HashSet var4 = new HashSet();
            CodeContext.Offset var5 = var1.next;
            assert var5 != null;

            while (var5 != var2) {
               assert var5 != null;
               var4.add(var5);
               CodeContext.Offset var6 = var5.next;
               var5.offset = -77;
               var5.prev = null;
               var5.next = null;
               var5 = var6;
               assert var5 != null;
            }

            while (true) {
               var5.offset -= var3;
               if (var5 == this.end) {
                  Iterator var8 = this.relocatables.iterator();

                  while (var8.hasNext()) {
                     CodeContext.Relocatable var11 = (CodeContext.Relocatable)var8.next();
                     if (var11 instanceof CodeContext.Branch) {
                        CodeContext.Branch var7 = (CodeContext.Branch)var11;
                        if (var4.contains(var7.source)) {
                           var8.remove();
                        } else {
                           assert !var4.contains(var7.destination);
                        }
                     }

                     if (var11 instanceof CodeContext.OffsetBranch) {
                        CodeContext.OffsetBranch var14 = (CodeContext.OffsetBranch)var11;
                        if (var4.contains(var14.source)) {
                           var8.remove();
                        } else {
                           assert !var4.contains(var14.destination);
                        }
                     }
                  }

                  Iterator var9 = this.exceptionTableEntries.iterator();

                  while (var9.hasNext()) {
                     CodeContext.ExceptionTableEntry var12 = (CodeContext.ExceptionTableEntry)var9.next();
                     if (var4.contains(var12.startPc)) {
                        assert var4.contains(var12.endPc);
                        assert var4.contains(var12.handlerPc);
                        var9.remove();
                     } else {
                        assert !var4.contains(var12.endPc);
                        assert !var4.contains(var12.handlerPc);
                     }
                  }

                  Iterator var10 = this.allLocalVars.iterator();

                  while (var10.hasNext()) {
                     Java.LocalVariableSlot var13 = (Java.LocalVariableSlot)var10.next();
                     if (var4.contains(var13.getStart())) {
                        assert var4.contains(var13.getEnd());
                        var10.remove();
                     } else {
                        assert !var4.contains(var13.getEnd());
                     }
                  }

                  var1.next = var2;
                  var2.prev = var1;
                  return;
               }

               var5 = var5.next;
               assert var5 != null;
            }
         }
      }
   }

   @Override
   public String toString() {
      return this.classFile.getThisClassName() + "/cio=" + this.currentInserter.offset;
   }

   public void pushOperand(String var1) {
      if (Descriptor.isReference(var1)) {
         this.pushObjectOperand(var1);
      } else if (var1.equals("B") || var1.equals("C") || var1.equals("I") || var1.equals("S") || var1.equals("Z")) {
         this.pushIntOperand();
      } else if (var1.equals("D")) {
         this.pushDoubleOperand();
      } else if (var1.equals("F")) {
         this.pushFloatOperand();
      } else {
         if (!var1.equals("J")) {
            throw new AssertionError(var1);
         }

         this.pushLongOperand();
      }
   }

   public void pushTopOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO);
   }

   public void pushIntOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO);
   }

   public void pushLongOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO);
   }

   public void pushFloatOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO);
   }

   public void pushDoubleOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO);
   }

   public void pushNullOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO);
   }

   public void pushUninitializedThisOperand() {
      this.pushOperand(ClassFile.StackMapTableAttribute.UNINITIALIZED_THIS_VARIABLE_INFO);
   }

   public void pushUninitializedOperand() {
      final CodeContext.Offset var1 = this.newOffset();
      final ClassFile.StackMapTableAttribute.UninitializedVariableInfo var2 = this.classFile.newUninitializedVariableInfo((short)var1.offset);
      this.relocatables.add(new CodeContext.Relocatable() {
         @Override
         public void grow() {
         }

         @Override
         public void relocate() {
            var2.offset = (short)var1.offset;
         }
      });
      this.pushOperand(var2);
   }

   public void pushObjectOperand(String var1) {
      this.pushOperand(this.classFile.newObjectVariableInfo(var1));
   }

   public void pushOperand(ClassFile.StackMapTableAttribute.VerificationTypeInfo var1) {
      CodeContext.Inserter var2 = this.currentInserter();
      StackMap var3 = var2.getStackMap();
      assert var3 != null;
      var3 = var3.pushOperand(var1);
      var2.setStackMap(var3);
      int var4 = 0;

      for (ClassFile.StackMapTableAttribute.VerificationTypeInfo var8 : var3.operands()) {
         var4 += var8.category();
      }

      if (var4 > this.maxStack) {
         this.maxStack = var4;
      }
   }

   public boolean peekNullOperand() {
      return this.peekOperand() == ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO;
   }

   public boolean peekObjectOperand() {
      return this.peekOperand() instanceof ClassFile.StackMapTableAttribute.ObjectVariableInfo;
   }

   public ClassFile.StackMapTableAttribute.VerificationTypeInfo peekOperand() {
      return this.currentInserter().getStackMap().peekOperand();
   }

   public ClassFile.StackMapTableAttribute.VerificationTypeInfo popOperand() {
      CodeContext.Inserter var1 = this.currentInserter();
      StackMap var2 = var1.getStackMap();

      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3;
      do {
         var3 = var2.peekOperand();
         var2 = var2.popOperand();
      } while (var3 == ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO);

      var1.setStackMap(var2);
      return var3;
   }

   public void popOperand(ClassFile.StackMapTableAttribute.VerificationTypeInfo var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.popOperand();
      assert var2.equals(var1) : var2;
   }

   public void popOperand(String var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.popOperand();
      if (var2 == ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO) {
         assert var1.equals("Z") || var1.equals("B") || var1.equals("C") || var1.equals("S") || var1.equals("I") : var1;
      } else if (var2 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO) {
         assert var1.equals("J") : var1;
      } else if (var2 == ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO) {
         assert var1.equals("F") : var1;
      } else if (var2 == ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO) {
         assert var1.equals("D") : var1;
      } else if (var2 == ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO) {
         assert var1.equals("V") || Descriptor.isReference(var1) : var1;
      } else if (var2 instanceof ClassFile.StackMapTableAttribute.ObjectVariableInfo) {
         assert Descriptor.isReference(var1) : var1 + " vs. " + var2;
         ClassFile.StackMapTableAttribute.ObjectVariableInfo var3 = (ClassFile.StackMapTableAttribute.ObjectVariableInfo)var2;
         ClassFile.ConstantClassInfo var4 = this.classFile.getConstantClassInfo(var3.getConstantClassInfoIndex());
         String var5 = Descriptor.fromInternalForm(var4.getName(this.classFile));
         assert var1.equals(var5) : var1 + " vs. " + var5;
      } else {
         if (!(var2 instanceof ClassFile.StackMapTableAttribute.UninitializedVariableInfo)) {
            throw new AssertionError(var2);
         }

         assert Descriptor.isReference(var1) : var1;
      }
   }

   public void popOperandAssignableTo(String var1) {
      if (Descriptor.isPrimitive(var1)) {
         this.popOperand(var1);
      } else {
         this.popObjectOrUninitializedOrUninitializedThisOperand();
      }
   }

   public void popIntOperand() {
      this.popOperand(ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO);
   }

   public void popLongOperand() {
      this.popOperand(ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO);
   }

   public void popUninitializedThisOperand() {
      this.popOperand(ClassFile.StackMapTableAttribute.UNINITIALIZED_THIS_VARIABLE_INFO);
   }

   public void popUninitializedVariableOperand() {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var1 = this.popOperand();
      assert var1 instanceof ClassFile.StackMapTableAttribute.UninitializedVariableInfo : String.valueOf(var1);
   }

   public void popReferenceOperand() {
      assert this.peekObjectOperand() || this.peekNullOperand() : this.peekOperand();
      this.popOperand();
   }

   public void popNullOperand() {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var1 = this.popOperand();
      assert var1 == ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO;
   }

   public String popObjectOperand() {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var1 = this.popOperand();
      assert var1 instanceof ClassFile.StackMapTableAttribute.ObjectVariableInfo : var1;
      ClassFile.StackMapTableAttribute.ObjectVariableInfo var2 = (ClassFile.StackMapTableAttribute.ObjectVariableInfo)var1;
      short var3 = var2.getConstantClassInfoIndex();
      ClassFile.ConstantClassInfo var4 = this.classFile.getConstantClassInfo(var3);
      return Descriptor.fromInternalForm(var4.getName(this.classFile));
   }

   public ClassFile.StackMapTableAttribute.VerificationTypeInfo popObjectOrUninitializedOrUninitializedThisOperand() {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var1 = this.popOperand();
      assert var1 instanceof ClassFile.StackMapTableAttribute.UninitializedVariableInfo
         || var1 instanceof ClassFile.StackMapTableAttribute.ObjectVariableInfo
         || var1 == ClassFile.StackMapTableAttribute.UNINITIALIZED_THIS_VARIABLE_INFO
         || var1 == ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO : var1;
      return var1;
   }

   public ClassFile.StackMapTableAttribute.VerificationTypeInfo popIntOrLongOperand() {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var1 = this.popOperand();
      assert var1 == ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO || var1 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO : var1;
      return var1;
   }

   public final class BasicBlock extends CodeContext.Offset {
   }

   private class Branch extends CodeContext.Relocatable {
      private int opcode;
      private CodeContext.Inserter source;
      private final CodeContext.Offset destination;

      Branch(int var2, CodeContext.Offset var3) {
         this.opcode = var2;
         this.source = CodeContext.this.newInserter();
         this.destination = var3;
      }

      @Override
      public void grow() {
         if (this.destination.offset == -1) {
            throw new InternalCompilerException("Cannot relocate branch to unset destination offset");
         }

         int var1 = this.destination.offset - this.source.offset;
         short var2 = 168;
         if (this.opcode >= 167 && this.opcode <= 168) {
            if (var1 > 32767 || var1 < -32768) {
               CodeContext.this.pushInserter(this.source);
               this.source = CodeContext.this.newInserter();
               CodeContext.this.makeSpace(-3);
               CodeContext.this.writeBranch(this.opcode += 33, this.destination);
               CodeContext.this.popInserter();
            }
         } else if ((this.opcode < 153 || this.opcode > 166) && (this.opcode < 198 || this.opcode > 199)) {
            if (this.opcode < 200 || this.opcode > 201) {
               throw new AssertionError(this.opcode);
            }
         } else if (var1 > 32767 || var1 < -32768) {
            CodeContext.this.pushInserter(this.source);
            this.source = CodeContext.this.newInserter();
            CodeContext.this.makeSpace(-3);
            CodeContext.BasicBlock var3 = CodeContext.this.new BasicBlock();
            CodeContext.this.writeBranch(this.opcode = CodeContext.invertBranchOpcode(this.opcode), var3);
            if (this.opcode >= 153 && this.opcode <= 158) {
               CodeContext.this.popIntOperand();
            } else if (this.opcode >= 159 && this.opcode <= 164) {
               CodeContext.this.popIntOperand();
               CodeContext.this.popIntOperand();
            } else if (this.opcode != 165 && this.opcode != 166) {
               if (this.opcode != 198 && this.opcode != 199) {
                  throw new AssertionError(this.opcode);
               }

               CodeContext.this.popReferenceOperand();
            } else {
               CodeContext.this.popReferenceOperand();
               CodeContext.this.popReferenceOperand();
            }

            CodeContext.this.writeBranch(200, this.destination);
            var3.setStackMap(CodeContext.this.currentInserter.getStackMap());
            var3.set();
            CodeContext.this.popInserter();
         }
      }

      @Override
      public void relocate() {
         if (this.destination.offset == -1) {
            throw new InternalCompilerException("Cannot relocate branch to unset destination offset");
         }

         short var1 = 168;
         if ((this.opcode < 153 || this.opcode > 168) && (this.opcode < 198 || this.opcode > 199)) {
            if (this.opcode < 200 || this.opcode > 201) {
               throw new AssertionError(this.opcode);
            }

            int var3 = this.destination.offset - this.source.offset;
            CodeContext.this.code[this.source.offset + 1] = (byte)(var3 >> 24);
            CodeContext.this.code[this.source.offset + 2] = (byte)(var3 >> 16);
            CodeContext.this.code[this.source.offset + 3] = (byte)(var3 >> 8);
            CodeContext.this.code[this.source.offset + 4] = (byte)var3;
         } else {
            int var2 = this.destination.offset - this.source.offset;
            CodeContext.this.code[this.source.offset + 1] = (byte)(var2 >> 8);
            CodeContext.this.code[this.source.offset + 2] = (byte)var2;
         }
      }
   }

   private static class ExceptionTableEntry {
      final CodeContext.Offset startPc;
      final CodeContext.Offset endPc;
      final CodeContext.Offset handlerPc;
      final short catchType;

      ExceptionTableEntry(CodeContext.Offset var1, CodeContext.Offset var2, CodeContext.Offset var3, short var4) {
         this.startPc = var1;
         this.endPc = var2;
         this.handlerPc = var3;
         this.catchType = var4;
      }
   }

   public interface FixUp {
      void fixUp();
   }

   private final class FourByteOffset extends CodeContext.Offset {
      private FourByteOffset() {
      }
   }

   public class Inserter extends CodeContext.Offset {
      @Nullable
      private CodeContext.Inserter nextInserter;
   }

   public class LineNumberOffset extends CodeContext.Offset {
      private final short lineNumber;

      public LineNumberOffset(int var2, StackMap var3, short var4) {
         this.lineNumber = var4;
         this.offset = var2;
         this.setStackMap(var3);
      }
   }

   static class LocalScope {
      @Nullable
      final CodeContext.LocalScope parent;
      final short startingLocalVariableSlot;
      final List<Java.LocalVariableSlot> localVars = new ArrayList<>();
      final StackMap startingStackMap;

      LocalScope(@Nullable CodeContext.LocalScope var1, short var2, StackMap var3) {
         this.parent = var1;
         this.startingLocalVariableSlot = var2;
         this.startingStackMap = var3;
      }
   }

   public class Offset {
      int offset = -1;
      @Nullable
      CodeContext.Offset prev;
      @Nullable
      CodeContext.Offset next;
      static final int UNSET = -1;
      @Nullable
      private StackMap stackMap;

      public void set() {
         this.setOffset();
         this.setStackMap();
         CodeContext.Inserter var1 = CodeContext.this.currentInserter;
         CodeContext.Offset var2 = var1.prev;
         assert var2 != null;
         this.prev = var2;
         this.next = var1;
         var2.next = this;
         var1.prev = this;
      }

      public void setBasicBlock() {
         this.set();
         assert CodeContext.this.currentInserter.getStackMap() != null;
         CodeContext.this.new BasicBlock().set();
      }

      void setStackMap() {
         CodeContext.Inserter var1 = CodeContext.this.currentInserter;
         var1.stackMap = this.stackMap = CodeContext.mergeStackMaps(var1.stackMap, this.stackMap);
      }

      public void setOffset() {
         CodeContext.Inserter var1 = CodeContext.this.currentInserter;
         if (this.offset != -1) {
            throw new InternalCompilerException("Offset already set");
         }

         this.offset = var1.offset;
      }

      public StackMap getStackMap() {
         return this.stackMap;
      }

      public void setStackMap(StackMap var1) {
         this.stackMap = var1;
      }

      public final CodeContext getCodeContext() {
         return CodeContext.this;
      }

      @Override
      public String toString() {
         return CodeContext.this.classFile.getThisClassName() + ": " + this.offset;
      }
   }

   private class OffsetBranch extends CodeContext.Relocatable {
      private final CodeContext.Offset where;
      private final CodeContext.Offset source;
      private final CodeContext.Offset destination;

      OffsetBranch(CodeContext.Offset var2, CodeContext.Offset var3, CodeContext.Offset var4) {
         this.where = var2;
         this.source = var3;
         this.destination = var4;
      }

      @Override
      public void grow() {
      }

      @Override
      public void relocate() {
         if (this.source.offset != -1 && this.destination.offset != -1) {
            int var1 = this.destination.offset - this.source.offset;
            byte[] var2 = new byte[]{(byte)(var1 >> 24), (byte)(var1 >> 16), (byte)(var1 >> 8), (byte)var1};
            System.arraycopy(var2, 0, CodeContext.this.code, this.where.offset, 4);
         } else {
            throw new InternalCompilerException("Cannot relocate offset branch to unset destination offset");
         }
      }
   }

   private abstract class Relocatable {
      private Relocatable() {
      }

      public abstract void grow();

      public abstract void relocate();
   }
}
