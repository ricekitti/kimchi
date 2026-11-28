package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public final class Recovered_1l extends Mod {
   private static Recovered_1l instance;
   private final Property intensity;

   public Recovered_1l(Configuration var1) {
      super(
         var1,
         S.d("vWBkUtFhjFZUNwQRqKl/sA==", 2105420955),
         S.d("m96bwYgTQwPlbtWE", 2133112840),
         S.d("loyCNpnQXSI6Nfym/9RXzlAqcg5TAU+ZkIzBaR6k2xVeQS7GVCsbH9YOecX7djBqUsXnVhnzA31kyfmxkjj926IKllidZyreJfvexxY86LxLmpUO", -1388173217)
      );
      instance = this;
      this.intensity = this.num(
         S.d("dTqNttWqaT07Gw==", 1667478089),
         S.d("1Wa/d2kkqCyN6ONYLK1rlcha", 512420867),
         0,
         0,
         100,
         S.d("vcQ=", 1966369758),
         S.d("Mdu1wkc2obQzqXioUuXwiTvTjYCjTgNBBBHfrSWZ0CLNfFYgK6Imd8xW5T5jurlK6Sdopo+4QjCWXWmmrsWTQ57ZwSxw0tfQ", -968311340)
      );
   }

   @Override
   public String suffix() {
      return this.intensity.getInt(0) + S.d("Z4s=", 1310620518);
   }

   public static boolean replace(float var0) {
      Recovered_1l var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.on() && var2.func_175606_aa() instanceof EntityLivingBase) {
         EntityLivingBase var3 = (EntityLivingBase)var2.func_175606_aa();
         if (var3.func_110143_aJ() <= 0.0F) {
            float var4 = var3.field_70725_aQ + var0;
            GlStateManager.func_179114_b(40.0F - 8000.0F / (var4 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         float var7 = var1.intensity.getInt(0) / 100.0F;
         float var5 = var3.field_70737_aN - var0;
         if (!(var5 < 0.0F) && !(var7 <= 0.0F) && var3.field_70738_aO > 0) {
            var5 /= var3.field_70738_aO;
            var5 = MathHelper.func_76126_a(var5 * var5 * var5 * var5 * (float) Math.PI);
            float var6 = var3.field_70739_aP;
            GlStateManager.func_179114_b(-var6, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179114_b(-var5 * 14.0F * var7, 0.0F, 0.0F, 1.0F);
            GlStateManager.func_179114_b(var6, 0.0F, 1.0F, 0.0F);
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
