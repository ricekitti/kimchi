package org.codehaus.commons.compiler.samples;

import java.util.Arrays;
import org.codehaus.commons.compiler.CompilerFactoryFactory;
import org.codehaus.commons.compiler.IExpressionEvaluator;
import org.codehaus.commons.compiler.util.Benchmark;

public final class ExpressionDemo extends DemoBase {
   public static void main(String[] var0) throws Exception {
      Class var1 = null;
      String[] var2 = new String[0];
      Class[] var3 = new Class[0];
      Class[] var4 = new Class[0];
      String[] var5 = new String[0];
      boolean var6 = false;

      int var7;
      for (var7 = 0; var7 < var0.length; var7++) {
         String var8 = var0[var7];
         if (!var8.startsWith("-")) {
            break;
         }

         if ("-et".equals(var8)) {
            var1 = DemoBase.stringToType(var0[++var7]);
         } else if ("-pn".equals(var8)) {
            var2 = DemoBase.explode(var0[++var7]);
         } else if ("-pt".equals(var8)) {
            var3 = DemoBase.stringToTypes(var0[++var7]);
         } else if ("-te".equals(var8)) {
            var4 = DemoBase.stringToTypes(var0[++var7]);
         } else if ("-di".equals(var8)) {
            var5 = DemoBase.explode(var0[++var7]);
         } else if ("-benchmark".equals(var8)) {
            var6 = true;
         } else if ("-help".equals(var8)) {
            System.err.println("Usage:");
            System.err.println("  ExpressionDemo { <option> } <expression> { <parameter-value> }");
            System.err.println("Compiles and evaluates the given expression and prints its value.");
            System.err.println("Valid options are");
            System.err.println(" -et <expression-type>                        (default: any)");
            System.err.println(" -pn <comma-separated-parameter-names>        (default: none)");
            System.err.println(" -pt <comma-separated-parameter-types>        (default: none)");
            System.err.println(" -te <comma-separated-thrown-exception-types> (default: none)");
            System.err.println(" -di <comma-separated-default-imports>        (default: none)");
            System.err.println(" -benchmark                                   Report time usages");
            System.err.println(" -help");
            System.err.println("The number of parameter names, types and values must be identical.");
            System.exit(0);
         } else {
            System.err.println("Invalid command line option \"" + var8 + "\"; try \"-help\".");
            System.exit(1);
         }
      }

      if (var7 >= var0.length) {
         System.err.println("Expression missing; try \"-help\".");
         System.exit(1);
      }

      String var14 = var0[var7++];
      if (var3.length != var2.length) {
         System.err.println("Parameter type count (" + var3.length + ") and parameter name count (" + var2.length + ") do not match; try \"-help\".");
         System.exit(1);
      }

      if (var0.length - var7 != var2.length) {
         System.err.println("Parameter value count (" + (var0.length - var7) + ") and parameter name count (" + var2.length + ") do not match; try \"-help\".");
         System.exit(1);
      }

      Object[] var9 = new Object[var2.length];

      for (int var10 = 0; var10 < var2.length; var10++) {
         var9[var10] = DemoBase.createObject(var3[var10], var0[var7 + var10]);
      }

      IExpressionEvaluator var15 = CompilerFactoryFactory.getDefaultCompilerFactory(ExpressionDemo.class.getClassLoader()).newExpressionEvaluator();
      if (var1 != null) {
         var15.setExpressionType(var1);
      }

      var15.setDefaultImports(var5);
      var15.setParameters(var2, var3);
      var15.setThrownExceptions(var4);
      var15.cook(var14);
      Benchmark var11 = new Benchmark(var6);
      var11.beginReporting();
      Object var12 = var15.evaluate(var9);
      var11.endReporting();
      System.out.println("Result = " + (var12 instanceof Object[] ? Arrays.toString((Object[])var12) : String.valueOf(var12)));
   }

   private ExpressionDemo() {
   }
}
