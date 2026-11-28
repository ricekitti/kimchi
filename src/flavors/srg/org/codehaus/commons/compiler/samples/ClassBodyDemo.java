package org.codehaus.commons.compiler.samples;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.codehaus.commons.compiler.CompilerFactoryFactory;
import org.codehaus.commons.compiler.IClassBodyEvaluator;

public final class ClassBodyDemo {
   public static void main(String[] var0) throws Exception {
      if (var0.length > 0 && "-help".equals(var0[0])) {
         System.out.println("Usage:");
         System.out.println("  ClassBodyDemo <class-body> { <argument> }");
         System.out.println("  ClassBodyDemo -help");
         System.out.println("If <class-body> starts with a '@', then the class body is read");
         System.out.println("from the named file.");
         System.out.println("The <class-body> must declare a method \"public static void main(String[])\"");
         System.out.println("to which the <argument>s are passed. If the return type of that method is");
         System.out.println("not VOID, then the returned value is printed to STDOUT.");
         System.exit(0);
      }

      int var1 = 0;
      if (var1 >= var0.length) {
         System.err.println("Class body missing; try \"-help\".");
      }

      String var2 = var0[var1++];
      if (var2.startsWith("@")) {
         var2 = readFileToString(var2.substring(1));
      }

      String[] var3 = new String[var0.length - var1];
      System.arraycopy(var0, var1, var3, 0, var3.length);
      IClassBodyEvaluator var4 = CompilerFactoryFactory.getDefaultCompilerFactory(ClassBodyDemo.class.getClassLoader()).newClassBodyEvaluator();
      var4.cook(var2);
      Class var5 = var4.getClazz();
      Method var6 = var5.getMethod("main", String[].class);
      Object var7 = var6.invoke(null, var3);
      if (var6.getReturnType() != void.class) {
         System.out.println(var7 instanceof Object[] ? Arrays.toString((Object[])var7) : String.valueOf(var7));
      }
   }

   private ClassBodyDemo() {
   }

   private static String readFileToString(String var0) throws IOException {
      FileReader var1 = new FileReader(var0);

      try {
         StringBuilder var2 = new StringBuilder();
         char[] var3 = new char[1024];

         while (true) {
            int var4 = var1.read(var3, 0, var3.length);
            if (var4 == -1) {
               return var2.toString();
            }

            var2.append(var3, 0, var4);
         }
      } finally {
         var1.close();
      }
   }
}
