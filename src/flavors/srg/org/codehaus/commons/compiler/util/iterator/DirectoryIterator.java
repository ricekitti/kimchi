package org.codehaus.commons.compiler.util.iterator;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.codehaus.commons.compiler.util.Producer;
import org.codehaus.commons.nullanalysis.Nullable;

public class DirectoryIterator extends ProducerIterator<File> {
   public DirectoryIterator(final File var1, final FilenameFilter var2, final FilenameFilter var3) {
      super(new Producer<File>() {
         private final List<State> stateStack = DirectoryIterator.newArrayList(new State(var1));

         @Nullable
         public File produce() {
            while (!this.stateStack.isEmpty()) {
               State var1x = this.stateStack.get(this.stateStack.size() - 1);
               if (var1x.directories.hasNext()) {
                  this.stateStack.add(new State(var1x.directories.next()));
               } else {
                  if (var1x.files.hasNext()) {
                     return var1x.files.next();
                  }

                  this.stateStack.remove(this.stateStack.size() - 1);
               }
            }

            return null;
         }

         class State {
            final Iterator<File> directories;
            final Iterator<File> files;

            State(File var2x) {
               File[] var3x = var2x.listFiles();
               if (var3x == null) {
                  throw new DirectoryIterator.DirectoryNotListableException(var2x.getPath());
               }

               ArrayList var4 = new ArrayList();
               ArrayList var5 = new ArrayList();

               for (File var9 : var3x) {
                  if (var9.isDirectory()) {
                     if (var2.accept(var2x, var9.getName())) {
                        var4.add(var9);
                     }
                  } else if (var9.isFile() && var3.accept(var2x, var9.getName())) {
                     var5.add(var9);
                  }
               }

               this.directories = var4.iterator();
               this.files = var5.iterator();
            }
         }
      });
   }

   public static Iterator<File> traverseDirectories(File[] var0, FilenameFilter var1, FilenameFilter var2) {
      ArrayList var3 = new ArrayList();

      for (File var7 : var0) {
         var3.add(new DirectoryIterator(var7, var1, var2));
      }

      return new MultiDimensionalIterator<>(var3.iterator(), 2);
   }

   private static <T> ArrayList<T> newArrayList(T var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0);
      return var1;
   }

   public static class DirectoryNotListableException extends RuntimeException {
      public DirectoryNotListableException(String var1) {
         super(var1);
      }
   }
}
