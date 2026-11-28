package org.codehaus.commons.compiler.util.resource;

import java.io.File;

public class DirectoryResourceCreator extends FileResourceCreator {
   private final File destinationDirectory;

   public DirectoryResourceCreator(File var1) {
      this.destinationDirectory = var1;
   }

   @Override
   protected final File getFile(String var1) {
      return new File(this.destinationDirectory, var1.replace('/', File.separatorChar));
   }
}
