package org.codehaus.commons.compiler.util.resource;

import java.io.File;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class FileResourceFinder extends ListableResourceFinder {
   @Nullable
   @Override
   public final Resource findResource(String var1) {
      File var2 = this.findResourceAsFile(var1);
      return var2 == null ? null : new FileResource(var2);
   }

   @Nullable
   protected abstract File findResourceAsFile(String var1);
}
