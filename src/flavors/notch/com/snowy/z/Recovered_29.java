package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;

public final class Recovered_29 extends Mod {
   private static Recovered_29 instance;
   private static final aui FAR = new aui(1.0E9, 1.0E9, 1.0E9);

   public Recovered_29(Configuration var1) {
      super(
         var1,
         S.d("xTg2V45hJOrrTv4t3fHgQ+LE", -383588461),
         S.d("fyZFExGw5eueawLN", -818403294),
         S.d("be6GtPtoqgC47aqcvtJVa1wi2rw3uTC8e+ZR5XTZlhbAZySoVkKwV5lIGlyhIAlu1kTzBc9Wfs7gR7TqcM4nuaSo3cDquHEEHcdNYdCN", 1712471671)
      );
      instance = this;
   }

   @Override
   protected void onEnable() {
      reloadChunks();
   }

   @Override
   protected void onDisable() {
      reloadChunks();
   }

   private static void reloadChunks() {
      ave var0 = ave.A();
      if (var0.g != null && var0.f != null) {
         var0.g.a();
      }
   }

   private static boolean active() {
      Recovered_29 var0 = instance;
      return var0 != null && var0.on();
   }

   public static aui cameraHit(auh var0) {
      return active() ? FAR : var0.c;
   }

   public static boolean skipOpaque() {
      return active();
   }
}
