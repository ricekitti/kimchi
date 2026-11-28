package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class Recovered_28 extends Mod {
   private static Recovered_28 instance;
   private static final Vec3 FAR = new Vec3(1.0E9, 1.0E9, 1.0E9);

   public Recovered_28(Configuration var1) {
      super(
         var1,
         S.d("13QFHFwaCQ8naga52/rJecWo", -1953140327),
         S.d("MkVCU0N81biE0Zv9", -160399702),
         S.d("exk6zTCGW+3SYYHdfD5GFLi8rWUxJ0D96U7MOP/Ri8HusYnOF+lF97FPkrKVDp6LILPfQnSjb5bNmDNU36DCboV7LtbDf8+WIk++ni//", 1178501134)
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
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71438_f != null && var0.field_71441_e != null) {
         var0.field_71438_f.func_72712_a();
      }
   }

   private static boolean active() {
      Recovered_28 var0 = instance;
      return var0 != null && var0.on();
   }

   public static Vec3 cameraHit(MovingObjectPosition var0) {
      return active() ? FAR : var0.field_72307_f;
   }

   public static boolean skipOpaque() {
      return active();
   }
}
