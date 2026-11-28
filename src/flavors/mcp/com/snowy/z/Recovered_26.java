package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class Recovered_26 extends Mod {
   private static Recovered_26 instance;
   private static final Vec3 FAR = new Vec3(1.0E9, 1.0E9, 1.0E9);

   public Recovered_26(Configuration var1) {
      super(
         var1,
         S.d("QM6XNpxVQWGXX9TcA+rrZWSs", -209731298),
         S.d("Djyy/PiE9csj/ygt", 1218753011),
         S.d("1xxjFKKSNO2YxEQ/S3K9+7G2P5UFKCfDC4lnpugMaa+HHuI9AiD8bcKt6JR0WXemcH59bgNKsghZVMwdao0OrNID7ZYCs9QfFVs1WkCy", -584131932)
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
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.renderGlobal != null && var0.theWorld != null) {
         var0.renderGlobal.loadRenderers();
      }
   }

   private static boolean active() {
      Recovered_26 var0 = instance;
      return var0 != null && var0.on();
   }

   public static Vec3 cameraHit(MovingObjectPosition var0) {
      return active() ? FAR : var0.hitVec;
   }

   public static boolean skipOpaque() {
      return active();
   }
}
