package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public final class Recovered_1v extends Mod {
   private static Recovered_1v instance;
   private final Property intensity;

   public Recovered_1v(Configuration var1) {
      super(
         var1,
         S.d("oYljCT5r3cIuTU5GNXFXLw==", 113220954),
         S.d("8b0xoP8svjn8N49q", -1073737682),
         S.d("Q7jbQKlFmgbMAO73Od6lKCjTOFX+piHr0yhiyCmp+vdzwXI5zBVXbT8ND6olNP+dWnWY4gGmld9mwqLczuTSMfEIyGU8Lw3Rpr6oFwzmnsv91NmY", -445663242)
      );
      instance = this;
      this.intensity = this.num(
         S.d("5NJ8DzKxXGVSIQ==", -789259150),
         S.d("FRnOerJyb2oqyzGJXqvW/uLx", 209436239),
         0,
         0,
         100,
         S.d("i/s=", 155140189),
         S.d("pGRozEb2ofpvXQ4NXKXAbPLe+PuQa4McGOrRPWymRPCkhK6yy4BGvqbIz9kx6lhDtReZZTza4r4J50MJKu+sGm0F6eAeZcQ+", -813385983)
      );
   }

   @Override
   public String suffix() {
      return this.intensity.getInt(0) + S.d("NMA=", -381190617);
   }

   public static boolean replace(float var0) {
      Recovered_1v var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.on() && var2.getRenderViewEntity() instanceof EntityLivingBase) {
         EntityLivingBase var3 = (EntityLivingBase)var2.getRenderViewEntity();
         if (var3.getHealth() <= 0.0F) {
            float var4 = var3.deathTime + var0;
            GlStateManager.rotate(40.0F - 8000.0F / (var4 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         float var7 = var1.intensity.getInt(0) / 100.0F;
         float var5 = var3.hurtTime - var0;
         if (!(var5 < 0.0F) && !(var7 <= 0.0F) && var3.maxHurtTime > 0) {
            var5 /= var3.maxHurtTime;
            var5 = MathHelper.sin(var5 * var5 * var5 * var5 * (float) Math.PI);
            float var6 = var3.attackedAtYaw;
            GlStateManager.rotate(-var6, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-var5 * 14.0F * var7, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(var6, 0.0F, 1.0F, 0.0F);
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
