package org.codehaus.janino;

import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.util.StringPattern;
import org.codehaus.commons.nullanalysis.Nullable;

public class FilterWarningHandler implements WarningHandler {
   private final StringPattern[] handlePatterns;
   private final WarningHandler delegate;

   public FilterWarningHandler(StringPattern[] var1, WarningHandler var2) {
      this.handlePatterns = var1;
      this.delegate = var2;
   }

   @Override
   public void handleWarning(@Nullable String var1, String var2, @Nullable Location var3) throws CompileException {
      if (var1 == null || StringPattern.matches(this.handlePatterns, var1)) {
         this.delegate.handleWarning(var1, var2, var3);
      }
   }
}
