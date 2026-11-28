package org.codehaus.commons.compiler.util.resource;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.ZipFile;
import org.codehaus.commons.compiler.util.iterator.MultiDimensionalIterator;
import org.codehaus.commons.compiler.util.iterator.TransformingIterator;
import org.codehaus.commons.nullanalysis.Nullable;

public class JarDirectoriesResourceFinder extends LazyMultiResourceFinder {
   public JarDirectoriesResourceFinder(File[] var1) {
      super(new MultiDimensionalIterator<>(new TransformingIterator<Object, Iterator<?>>(Arrays.asList(var1).iterator()) {
         protected Iterator<ResourceFinder> transform(Object var1) {
            File var2 = (File)var1;
            if (!var2.exists()) {
               return Collections.<ResourceFinder>emptyList().iterator();
            }

            File[] var3 = var2.listFiles(new FilenameFilter() {
               @Override
               public boolean accept(@Nullable File var1, @Nullable String var2x) {
                  assert var1 != null;
                  assert var2x != null;
                  return var2x.endsWith(".jar");
               }
            });
            return new TransformingIterator<Object, ResourceFinder>(Arrays.asList(var3).iterator()) {
               protected ResourceFinder transform(Object var1) {
                  File var2x = (File)var1;

                  try {
                     return new ZipFileResourceFinder(new ZipFile(var2x));
                  } catch (IOException var4) {
                     return ResourceFinder.EMPTY_RESOURCE_FINDER;
                  }
               }
            };
         }
      }, 2));
   }
}
