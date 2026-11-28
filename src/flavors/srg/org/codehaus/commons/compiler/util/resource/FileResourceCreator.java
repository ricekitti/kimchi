package org.codehaus.commons.compiler.util.resource;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public abstract class FileResourceCreator implements ResourceCreator {
   @Override
   public final OutputStream createResource(String var1) throws IOException {
      File var2 = this.getFile(var1);
      File var3 = var2.getParentFile();
      if (var3 != null && !var3.isDirectory() && !var3.mkdirs()) {
         throw new IOException("Cannot create directory for class file \"" + var2 + "\"");
      } else {
         return new FileOutputStream(var2);
      }
   }

   @Override
   public final boolean deleteResource(String var1) {
      return this.getFile(var1).delete();
   }

   protected abstract File getFile(String var1);
}
