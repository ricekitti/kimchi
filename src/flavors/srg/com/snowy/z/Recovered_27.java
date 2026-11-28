package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public final class Recovered_27 {
   public static final String CAT = S.d("iL6rUXxE+lJXUon7d64yHHqd", -839849765);
   private static Recovered_27 instance;
   private final Property enabled;
   private final Set<Entity> revealed = new HashSet<>();

   public Recovered_27(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("eYo1gK1qRGC+V/3x2R++zKeY", 1656581591),
         S.d("OjSadwB2aroMn/aDR3A=", -1538884176),
         false,
         S.d("v2yb6cKMyJzY48p7b2Lfy3ntMpKnz0dnokOaFrUgxS8R4OtvLjcWZOd/3XUpynBJ", -809025565)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void beforeRender(Entity var0) {
      Recovered_27 var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.enabled.getBoolean() && var0 instanceof EntityPlayer && var0 != var2.field_71439_g && var0.func_82150_aj()) {
         var0.func_82142_c(false);
         var1.revealed.add(var0);
      }
   }

   public static void afterRender(Entity var0) {
      Recovered_27 var1 = instance;
      if (!Recovered_2b.ghostPass()) {
         if (var1 != null && var1.revealed.remove(var0)) {
            var0.func_82142_c(true);
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START && !this.revealed.isEmpty()) {
         for (Entity var3 : this.revealed) {
            var3.func_82142_c(true);
         }

         this.revealed.clear();
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean() && var2.field_71441_e != null && var2.field_71439_g != null) {
         RenderManager var3 = var2.func_175598_ae();
         Frustum var4 = null;
         float var5 = var1.partialTicks;

         for (EntityPlayer var7 : var2.field_71441_e.field_73010_i) {
            if (var7 != var2.field_71439_g && var7.func_82150_aj() && !var7.field_70128_L && var7.field_70725_aQ <= 0 && !Bots.isBot(var2, var7)) {
               if (var4 == null) {
                  var4 = new Frustum();
                  var4.func_78547_a(var3.field_78730_l, var3.field_78731_m, var3.field_78728_n);
               }

               if (var4.func_78546_a(var7.func_174813_aQ().func_72314_b(0.5, 1.5, 0.5))) {
                  double var8 = var7.field_70142_S + (var7.field_70165_t - var7.field_70142_S) * var5 - var3.field_78730_l;
                  double var10 = var7.field_70137_T + (var7.field_70163_u - var7.field_70137_T) * var5 - var3.field_78731_m;
                  double var12 = var7.field_70136_U + (var7.field_70161_v - var7.field_70136_U) * var5 - var3.field_78728_n;
                  float var14 = var7.field_70131_O + (var7.func_70093_af() ? 0.85F : 1.05F);
                  GlStateManager.func_179094_E();

                  try {
                     GlStateManager.func_179109_b((float)var8, (float)var10 + var14, (float)var12);
                     GlStateManager.func_179114_b(-var3.field_78735_i, 0.0F, 1.0F, 0.0F);
                     GlStateManager.func_179114_b(var3.field_78732_j, 1.0F, 0.0F, 0.0F);
                     GlStateManager.func_179152_a(-0.025F, -0.025F, 0.025F);
                     GlStateManager.func_179140_f();
                     GlStateManager.func_179097_i();
                     GlStateManager.func_179132_a(false);
                     GlStateManager.func_179098_w();
                     GlStateManager.func_179147_l();
                     GlStateManager.func_179120_a(770, 771, 1, 0);
                     GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                     String var15 = S.d("6+K2h7MuWyFn+GfOvMRjXL7Y", 442797666);
                     int var16 = var2.field_71466_p.func_78256_a(var15) / 2;
                     Gui.func_73734_a(-var16 - 4, -6, var16 + 4, 6, -1877999592);
                     Gui.func_73734_a(-var16 - 4, 5, var16 + 4, 6, -4883457);
                     GlStateManager.func_179147_l();
                     GlStateManager.func_179098_w();
                     var2.field_71466_p.func_78276_b(var15, -var16, -4, -3100417);
                  } finally {
                     GlStateManager.func_179126_j();
                     GlStateManager.func_179132_a(true);
                     GlStateManager.func_179084_k();
                     GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                     GlStateManager.func_179121_F();
                  }
               }
            }
         }
      }
   }
}
