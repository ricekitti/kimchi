package org.codehaus.commons.compiler.util.resource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.codehaus.commons.nullanalysis.Nullable;

public class ZipFileResourceFinder extends ResourceFinder {
   private final ZipFile zipFile;

   public ZipFileResourceFinder(ZipFile var1) {
      this.zipFile = var1;
   }

   @Override
   public final String toString() {
      return "zip:" + this.zipFile.getName();
   }

   @Nullable
   @Override
   public final Resource findResource(final String var1) {
      final ZipEntry var2 = this.zipFile.getEntry(var1);
      return var2 == null ? null : new LocatableResource() {
         @Override
         public URL getLocation() throws IOException {
            return new URL("jar", null, "file:" + ZipFileResourceFinder.this.zipFile.getName() + "!" + var1);
         }

         @Override
         public InputStream open() throws IOException {
            return ZipFileResourceFinder.this.zipFile.getInputStream(var2);
         }

         @Override
         public String getFileName() {
            return ZipFileResourceFinder.this.zipFile.getName() + ':' + var1;
         }

         @Override
         public long lastModified() {
            long var1x = var2.getTime();
            return var1x == -1L ? 0L : var1x;
         }

         @Override
         public String toString() {
            return this.getFileName();
         }
      };
   }
}
