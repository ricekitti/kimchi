package org.codehaus.commons.compiler.util;

import java.util.ArrayList;
import org.codehaus.commons.nullanalysis.Nullable;

public class StringPattern {
   public static final int INCLUDE = 0;
   public static final int EXCLUDE = 1;
   private final int mode;
   @Nullable
   private final String pattern;
   public static final StringPattern[] PATTERNS_ALL = new StringPattern[]{new StringPattern("*")};
   public static final StringPattern[] PATTERNS_NONE = new StringPattern[0];

   public StringPattern(int var1, String var2) {
      this.mode = var1;
      this.pattern = var2;
   }

   public StringPattern(@Nullable String var1) {
      this.mode = 0;
      this.pattern = var1;
   }

   public int getMode() {
      return this.mode;
   }

   public boolean matches(String var1) {
      return wildmatch(this.pattern, var1);
   }

   public static StringPattern[] parseCombinedPattern(String var0) {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      while (var2 < var0.length()) {
         char var5 = var0.charAt(var2);
         byte var4;
         if (var5 == '+') {
            var4 = 0;
            var2++;
         } else if (var5 == '-') {
            var4 = 1;
            var2++;
         } else {
            var4 = 0;
         }

         int var3;
         for (var3 = var2; var3 < var0.length(); var3++) {
            var5 = var0.charAt(var3);
            if (var5 == '+' || var5 == '-') {
               break;
            }
         }

         var1.add(new StringPattern(var4, var0.substring(var2, var3)));
         var2 = var3;
      }

      return var1.toArray(new StringPattern[var1.size()]);
   }

   public static boolean matches(StringPattern[] var0, String var1) {
      if (var0 == null) {
         return false;
      }

      for (int var2 = var0.length - 1; var2 >= 0; var2--) {
         if (var0[var2].matches(var1)) {
            return var0[var2].getMode() == 0;
         }
      }

      return false;
   }

   @Override
   public String toString() {
      return (this.mode == 0 ? 43 : (this.mode == 1 ? 45 : 63)) + this.pattern;
   }

   private static boolean wildmatch(@Nullable String var0, String var1) {
      if (var0 == null) {
         return true;
      }

      int var2;
      for (var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         switch (var3) {
            case '*':
               if (var0.length() == var2 + 1) {
                  return true;
               }

               var0 = var0.substring(var2 + 1);

               while (var2 <= var1.length()) {
                  if (wildmatch(var0, var1.substring(var2))) {
                     return true;
                  }

                  var2++;
               }

               return false;
            case '?':
               if (var2 == var1.length()) {
                  return false;
               }
               break;
            default:
               if (var2 == var1.length()) {
                  return false;
               }

               if (var1.charAt(var2) != var3) {
                  return false;
               }
         }
      }

      return var1.length() == var2;
   }
}
