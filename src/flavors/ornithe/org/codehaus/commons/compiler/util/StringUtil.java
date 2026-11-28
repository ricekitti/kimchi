package org.codehaus.commons.compiler.util;

import java.io.File;
import java.util.ArrayList;
import org.codehaus.commons.nullanalysis.Nullable;

public final class StringUtil {
   private StringUtil() {
   }

   public static File[] parsePath(String var0) {
      int var1 = 0;
      ArrayList var2 = new ArrayList();

      while (true) {
         int var3 = var0.indexOf(File.pathSeparatorChar, var1);
         if (var3 == -1) {
            if (var1 != var0.length()) {
               var2.add(new File(var0.substring(var1)));
            }

            return var2.toArray(new File[var2.size()]);
         }

         if (var3 != var1) {
            var2.add(new File(var0.substring(var1, var3)));
         }

         var1 = var3 + 1;
      }
   }

   @Nullable
   public static File[] parseOptionalPath(@Nullable String var0) {
      return var0 == null ? null : parsePath(var0);
   }
}
