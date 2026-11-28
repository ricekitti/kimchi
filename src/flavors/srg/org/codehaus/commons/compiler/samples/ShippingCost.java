package org.codehaus.commons.compiler.samples;

import org.codehaus.commons.compiler.CompilerFactoryFactory;
import org.codehaus.commons.compiler.IExpressionEvaluator;

public final class ShippingCost {
   private ShippingCost() {
   }

   public static void main(String[] var0) throws Exception {
      if (var0.length != 1) {
         System.err.println("Usage: <total>");
         System.err.println("Computes the shipping costs from the double value \"total\".");
         System.err.println("If \"total\" is less than 100.0, then the result is 7.95, else the result is 0.");
         System.exit(1);
      }

      Object[] var1 = new Object[]{new Double(var0[0])};
      IExpressionEvaluator var2 = CompilerFactoryFactory.getDefaultCompilerFactory(ShippingCost.class.getClassLoader()).newExpressionEvaluator();
      var2.setExpressionType(double.class);
      var2.setParameters(new String[]{"total"}, new Class[]{double.class});
      var2.cook("total >= 100.0 ? 0.0 : 7.95");
      Object var3 = var2.evaluate(var1);
      System.out.println("Result = " + String.valueOf(var3));
   }
}
