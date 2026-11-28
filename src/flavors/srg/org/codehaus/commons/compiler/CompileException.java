package org.codehaus.commons.compiler;

import org.codehaus.commons.nullanalysis.Nullable;

public class CompileException extends LocatedException {
   public CompileException(String var1, @Nullable Location var2) {
      super(var1, var2);
   }

   public CompileException(String var1, @Nullable Location var2, Throwable var3) {
      super(var1, var2, var3);
   }
}
