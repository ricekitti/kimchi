package org.codehaus.commons.compiler.util.resource;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class StringResource implements Resource {
   private final String fileName;
   private final byte[] data;

   public StringResource(String var1, String var2) {
      this.fileName = var1;
      this.data = var2.getBytes();
   }

   @Override
   public final String getFileName() {
      return this.fileName;
   }

   @Override
   public final InputStream open() {
      return new ByteArrayInputStream(this.data);
   }

   @Override
   public final long lastModified() {
      return 0L;
   }

   @Override
   public final String toString() {
      return this.getFileName();
   }
}
