package org.codehaus.commons.compiler.util.resource;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.codehaus.commons.nullanalysis.Nullable;

public class DirectoryResourceFinder extends FileResourceFinder {
   private final File directory;
   private final Map<String, Set<File>> subdirectoryNameToFiles = new HashMap<>();

   public DirectoryResourceFinder(File var1) {
      this.directory = var1;
   }

   @Override
   public final String toString() {
      return "dir:" + this.directory;
   }

   @Nullable
   @Override
   protected final File findResourceAsFile(String var1) {
      int var2 = var1.lastIndexOf(47);
      String var3 = var2 == -1 ? null : var1.substring(0, var2).replace('/', File.separatorChar);
      Set var4 = this.listFiles(var3);
      if (var4 == null) {
         return null;
      }

      File var5 = new File(this.directory, var1.replace('/', File.separatorChar));
      return !var4.contains(var5) ? null : var5;
   }

   @Nullable
   private Set<File> listFiles(@Nullable String var1) {
      if (var1 != null) {
         var1 = var1.replace('/', File.separatorChar);
      }

      Set var2 = this.subdirectoryNameToFiles.get(var1);
      if (var2 == null && !this.subdirectoryNameToFiles.containsKey(var1)) {
         File var9 = var1 == null ? this.directory : new File(this.directory, var1);
         File[] var3 = var9.listFiles();
         if (var3 == null) {
            this.subdirectoryNameToFiles.put(var1, null);
            return null;
         }

         HashSet var4 = new HashSet();

         for (File var8 : var3) {
            if (var8.isFile()) {
               var4.add(var8);
            }
         }

         this.subdirectoryNameToFiles.put(var1, var4);
         return var4;
      } else {
         return var2;
      }
   }

   @Nullable
   @Override
   public Iterable<Resource> list(String var1, boolean var2) {
      assert !var2 : "This implementation does not support recursive directory listings";
      int var3 = var1.lastIndexOf(47);
      String var4 = var3 == -1 ? null : var1.substring(0, var3);
      String var5 = var1.substring(var3 + 1);
      Set var6 = this.listFiles(var4);
      if (var6 == null) {
         return null;
      }

      ArrayList var7 = new ArrayList();

      for (File var9 : var6) {
         if (var9.getName().startsWith(var5)) {
            var7.add(new FileResource(var9));
         }
      }

      return var7;
   }
}
