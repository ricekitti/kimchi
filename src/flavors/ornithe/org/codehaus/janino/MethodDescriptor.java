package org.codehaus.janino;

import java.util.ArrayList;
import java.util.Arrays;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;

public class MethodDescriptor {
   public final String[] parameterFds;
   public final String returnFd;

   public MethodDescriptor(String var1, String... var2) {
      this.parameterFds = var2;
      this.returnFd = var1;
   }

   public MethodDescriptor(String var1) {
      if (var1.charAt(0) != '(') {
         throw new InternalCompilerException();
      }

      int var2 = 1;
      ArrayList var3 = new ArrayList();

      while (var1.charAt(var2) != ')') {
         int var4 = var2;

         while (var1.charAt(var4) == '[') {
            var4++;
         }

         if ("BCDFIJSZ".indexOf(var1.charAt(var4)) != -1) {
            var4++;
         } else {
            if (var1.charAt(var4) != 'L') {
               throw new InternalCompilerException();
            }

            var4++;

            while (var1.charAt(var4) != ';') {
               var4++;
            }

            var4++;
         }

         var3.add(var1.substring(var2, var4));
         var2 = var4;
      }

      this.parameterFds = var3.toArray(new String[var3.size()]);
      this.returnFd = var1.substring(++var2);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof MethodDescriptor)) {
         return false;
      }

      MethodDescriptor var2 = (MethodDescriptor)var1;
      return Arrays.equals(this.parameterFds, var2.parameterFds) && this.returnFd.equals(var2.returnFd);
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.parameterFds) ^ this.returnFd.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("(");

      for (String var5 : this.parameterFds) {
         var1.append(var5);
      }

      return var1.append(')').append(this.returnFd).toString();
   }

   public MethodDescriptor prependParameter(String var1) {
      String[] var2 = new String[1 + this.parameterFds.length];
      var2[0] = var1;
      System.arraycopy(this.parameterFds, 0, var2, 1, this.parameterFds.length);
      return new MethodDescriptor(this.returnFd, var2);
   }
}
