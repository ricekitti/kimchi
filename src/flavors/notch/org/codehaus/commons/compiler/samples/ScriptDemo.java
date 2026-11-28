package org.codehaus.commons.compiler.samples;

import java.util.Arrays;
import org.codehaus.commons.compiler.CompilerFactoryFactory;
import org.codehaus.commons.compiler.IScriptEvaluator;

public final class ScriptDemo extends DemoBase {
   public static void main(String[] var0) throws Exception {
      Class var1 = void.class;
      String[] var2 = new String[0];
      Class[] var3 = new Class[0];
      Class[] var4 = new Class[0];
      String[] var5 = new String[0];

      int var6;
      for (var6 = 0; var6 < var0.length; var6++) {
         String var7 = var0[var6];
         if (!var7.startsWith("-")) {
            break;
         }

         if ("-rt".equals(var7)) {
            var1 = DemoBase.stringToType(var0[++var6]);
         } else if ("-pn".equals(var7)) {
            var2 = DemoBase.explode(var0[++var6]);
         } else if ("-pt".equals(var7)) {
            var3 = DemoBase.stringToTypes(var0[++var6]);
         } else if ("-te".equals(var7)) {
            var4 = DemoBase.stringToTypes(var0[++var6]);
         } else if ("-di".equals(var7)) {
            var5 = DemoBase.explode(var0[++var6]);
         } else if ("-help".equals(var7)) {
            System.err.println("Usage:");
            System.err.println("  ScriptDemo { <option> } <script> { <parameter-value> }");
            System.err.println("Valid options are");
            System.err.println(" -rt <return-type>                            (default: void)");
            System.err.println(" -pn <comma-separated-parameter-names>        (default: none)");
            System.err.println(" -pt <comma-separated-parameter-types>        (default: none)");
            System.err.println(" -te <comma-separated-thrown-exception-types> (default: none)");
            System.err.println(" -di <comma-separated-default-imports>        (default: none)");
            System.err.println(" -help");
            System.err.println("The number of parameter names, types and values must be identical.");
            System.exit(0);
         } else {
            System.err.println("Invalid command line option \"" + var7 + "\"; try \"-help\".");
            System.exit(1);
         }
      }

      if (var6 == var0.length) {
         System.err.println("Script missing on command line; try \"-help\".");
         System.exit(1);
      }

      String var12 = var0[var6++];
      if (var3.length != var2.length) {
         System.err.println("Parameter type count and parameter name count do not match; try \"-help\".");
         System.exit(1);
      }

      if (var0.length - var6 != var2.length) {
         System.err.println("Argument and parameter count do not match; try \"-help\".");
         System.exit(1);
      }

      Object[] var8 = new Object[var2.length];

      for (int var9 = 0; var9 < var2.length; var9++) {
         var8[var9] = DemoBase.createObject(var3[var9], var0[var6 + var9]);
      }

      IScriptEvaluator var13 = CompilerFactoryFactory.getDefaultCompilerFactory(ScriptDemo.class.getClassLoader()).newScriptEvaluator();
      var13.setReturnType(var1);
      var13.setDefaultImports(var5);
      var13.setParameters(var2, var3);
      var13.setThrownExceptions(var4);
      var13.cook(var12);
      Object var10 = var13.evaluate(var8);
      System.out.println("Result = " + (var10 instanceof Object[] ? Arrays.toString((Object[])var10) : String.valueOf(var10)));
   }

   private ScriptDemo() {
   }
}
