package org.codehaus.commons.compiler;

import org.codehaus.commons.nullanalysis.Nullable;

public class InternalCompilerException extends RuntimeException {
   public InternalCompilerException() {
   }

   public InternalCompilerException(@Nullable String var1) {
      super(var1);
   }

   public InternalCompilerException(@Nullable String var1, Throwable var2) {
      super(var1, var2);
   }

   public InternalCompilerException(@Nullable Location var1, @Nullable String var2) {
      super(var1 == null ? var2 : (var2 == null ? var1.toString() : var1 + ": " + var2));
   }

   public InternalCompilerException(@Nullable Location var1, @Nullable String var2, Throwable var3) {
      super(var1 == null ? var2 : (var2 == null ? var1.toString() : var1 + ": " + var2), var3);
   }
}
