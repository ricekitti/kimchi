package org.codehaus.janino;

import java.util.Arrays;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

class StackMap {
   private final ClassFile.StackMapTableAttribute.VerificationTypeInfo[] locals;
   private final ClassFile.StackMapTableAttribute.VerificationTypeInfo[] operands;

   StackMap(ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var2) {
      this.locals = (ClassFile.StackMapTableAttribute.VerificationTypeInfo[])var1.clone();
      this.operands = (ClassFile.StackMapTableAttribute.VerificationTypeInfo[])var2.clone();
   }

   StackMap pushLocal(ClassFile.StackMapTableAttribute.VerificationTypeInfo var1) {
      return new StackMap(addToArray(this.locals, var1), this.operands);
   }

   StackMap popLocal() {
      return new StackMap(removeLastFromArray(this.locals), this.operands);
   }

   ClassFile.StackMapTableAttribute.VerificationTypeInfo peekLocal() {
      return this.locals[this.locals.length - 1];
   }

   ClassFile.StackMapTableAttribute.VerificationTypeInfo[] locals() {
      return (ClassFile.StackMapTableAttribute.VerificationTypeInfo[])this.locals.clone();
   }

   StackMap pushOperand(ClassFile.StackMapTableAttribute.VerificationTypeInfo var1) {
      return new StackMap(this.locals, addToArray(this.operands, var1));
   }

   StackMap popOperand() {
      return new StackMap(this.locals, removeLastFromArray(this.operands));
   }

   ClassFile.StackMapTableAttribute.VerificationTypeInfo peekOperand() {
      if (this.operands.length == 0) {
         throw new InternalCompilerException("Operand stack underflow");
      } else {
         return this.operands[this.operands.length - 1];
      }
   }

   ClassFile.StackMapTableAttribute.VerificationTypeInfo[] operands() {
      return (ClassFile.StackMapTableAttribute.VerificationTypeInfo[])this.operands.clone();
   }

   private static ClassFile.StackMapTableAttribute.VerificationTypeInfo[] addToArray(
      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var0, ClassFile.StackMapTableAttribute.VerificationTypeInfo var1
   ) {
      int var2 = var0.length;
      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var3 = new ClassFile.StackMapTableAttribute.VerificationTypeInfo[var2 + 1];

      int var4;
      for (var4 = 0; var4 < var2; var4++) {
         var3[var4] = var0[var4];
      }

      var3[var4] = var1;
      return var3;
   }

   private static ClassFile.StackMapTableAttribute.VerificationTypeInfo[] removeLastFromArray(ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var0) {
      int var1 = var0.length - 1;
      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var2 = new ClassFile.StackMapTableAttribute.VerificationTypeInfo[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0[var3];
      }

      return var2;
   }

   @Override
   public String toString() {
      return "locals=" + Arrays.toString(this.locals) + ", stack=" + Arrays.toString(this.operands);
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.locals) ^ Arrays.hashCode(this.operands);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof StackMap)) {
         return false;
      }

      StackMap var2 = (StackMap)var1;
      return Arrays.equals(this.locals, var2.locals) && Arrays.equals(this.operands, var2.operands);
   }
}
