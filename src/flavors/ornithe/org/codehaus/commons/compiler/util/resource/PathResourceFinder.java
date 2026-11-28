package org.codehaus.commons.compiler.util.resource;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.zip.ZipFile;
import org.codehaus.commons.compiler.util.StringUtil;
import org.codehaus.commons.compiler.util.iterator.TransformingIterator;

public class PathResourceFinder extends LazyMultiResourceFinder {
   public PathResourceFinder(File[] var1) {
      super(createIterator(Arrays.asList(var1).iterator()));
   }

   public PathResourceFinder(Iterator<ResourceFinder> var1) {
      super(var1);
   }

   public PathResourceFinder(String var1) {
      this(StringUtil.parsePath(var1));
   }

   private static Iterator<ResourceFinder> createIterator(Iterator<File> var0) {
      return new TransformingIterator<Object, ResourceFinder>(var0) {
         protected ResourceFinder transform(Object var1) {
            return PathResourceFinder.createResourceFinder((File)var1);
         }
      };
   }

   private static ResourceFinder createResourceFinder(File var0) {
      if (var0.isFile()) {
         try {
            return new ZipFileResourceFinder(new ZipFile(var0));
         } catch (IOException var2) {
            return ResourceFinder.EMPTY_RESOURCE_FINDER;
         }
      } else {
         return var0.isDirectory() ? new DirectoryResourceFinder(var0) : ResourceFinder.EMPTY_RESOURCE_FINDER;
      }
   }
}
