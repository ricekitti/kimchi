package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.util.GlCache;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class Recovered_3j {
   public static final String CAT = S.d("bnl/u6sodNpQ/WLI6Eth3nXIe6WDG29vRBY2O8KFIx0=", 303507835);
   private static final ResourceLocation BEAM = new ResourceLocation(
      S.d("5L9AsnJ1SqvG5e5cIDORCfNZWdsVvb7r3Cp1mulo4Mph/e7rg8bHxr1CmHDG8RDMM/YG4+NgsA4bzif+L5s=", -1469346631)
   );
   private static final int HISTORY = 5;
   private static final double NOT_FALLING = -0.15;
   private final Property enabled;
   private final Property maxY;
   private final Property inVoidCheck;
   private final Property useBuildLimit;
   private final Map<Integer, double[]> history = new HashMap<>();
   private final Map<Integer, Integer> seen = new HashMap<>();
   private final List<Integer> lit = new ArrayList<>();
   private String teamColour;

   public Recovered_3j(Configuration var1) {
      this.enabled = var1.get(
         S.d("V/NNEwhgtxudp3DKABEApMLN9OxvJnqkuA4wx3DBv2E=", 549783570),
         S.d("aTrLfCQuGDwqMjsPnU0=", 1223160902),
         true,
         S.d(
            "JQYEm/V//27AiDwmsLUVDkwvBwqcU5+6Az9vqdG+8wUxeXQVvQJLVh/ylPgQIlRRyB11y6EfvSiLFii6K0aHltAujJpgWNM83/+iOREpyDPC7PKA5mYL5ps8JBu0vZDc+cf93t6e",
            -1637175732
         )
      );
      this.maxY = var1.get(
         S.d("XkkFJox9k8ErM1/S0RAFbI04u09mofpvJ1g1l0ioUGs=", 1923022284),
         S.d("yqfrg193++HEMQ==", 856213879),
         50,
         S.d("vX9/OkMnVfZHjMyiKoVjvlufD46uUvttwK0bQ14ZtFN1buypPGHP1oQyMyZIfJtSj9djuFF0gJ0Az4W7JOPZJXBMognXTKaOZOo6Yr/YR+GHiA==", -499219719),
         0,
         256
      );
      this.inVoidCheck = var1.get(
         S.d("Dp2OlZwyQPivtk43FGuoKXCjQMY4JvkDzpDhleKofZ4=", 761492340),
         S.d("vQNE+6uUWi5lBRgAlZ0Iq4aico7y3Wv1Kt4=", -1154532235),
         true,
         S.d("Z2YLELviLoTLUF5EIwg70YrE8VFnD8kvnVHETH3s0fLpL3BSehpTQ/ASb31fEDz+oEO/oTgxdFHfrw==", -2007627808)
      );
      this.useBuildLimit = var1.get(
         S.d("ahmJMXYvCmrzNnyUQU6JHy2Pbm6zeMBCJmygpsSKDJs=", 2086057259),
         S.d("NaL572dS2caYVKaYH5Cc+xJ2WhvcC72fIiVWUSBm", 1128313657),
         true,
         S.d("BHHoKR+Hqpb3zxbH5lOl0dEWkTbI3X2ZATwnZo4p1K4cMMJviL7Svewis5JttH1elyG7mK0q/LdmrSqZVM6JhT/JwXSawr1mVp54M25ziNQ0mNM0itLIHw==", 250527281)
      );
   }

   public Property useBuildLimitProp() {
      return this.useBuildLimit;
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.history.clear();
      this.seen.clear();
      this.lit.clear();
      this.teamColour = null;
   }

   private static boolean spectating(EntityPlayer var0) {
      return var0.func_175149_v() || var0.field_71075_bZ.field_75101_c && !var0.field_71075_bZ.field_75098_d;
   }

   private int lowY() {
      if (this.useBuildLimit.getBoolean()) {
         int[] var1 = Recovered_33.currentLimits();
         if (var1 != null) {
            return var1[0];
         }
      }

      return this.maxY.getInt();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property maxYProp() {
      return this.maxY;
   }

   public Property inVoidCheckProp() {
      return this.inVoidCheck;
   }

   private static boolean overVoid(Minecraft var0, EntityPlayer var1) {
      AxisAlignedBB var2 = var1.func_174813_aQ();
      int var3 = MathHelper.func_76128_c(var2.field_72340_a);
      int var4 = MathHelper.func_76128_c(var2.field_72336_d);
      int var5 = MathHelper.func_76128_c(var2.field_72339_c);
      int var6 = MathHelper.func_76128_c(var2.field_72334_f);
      int var7 = Math.min(MathHelper.func_76128_c(var2.field_72338_b) - 1, var0.field_71441_e.func_72800_K() - 1);

      for (int var8 = var3; var8 <= var4; var8++) {
         for (int var9 = var5; var9 <= var6; var9++) {
            int var10 = 0;

            for (int var11 = var7; var11 >= 0; var11--) {
               if (var0.field_71441_e.func_180495_p(new BlockPos(var8, var11, var9)).func_177230_c().func_149688_o() != Material.field_151579_a) {
                  if (++var10 > 1) {
                     return false;
                  }
               }
            }
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.lit.clear();
         Minecraft var2 = Minecraft.func_71410_x();
         if (this.enabled.getBoolean() && var2.field_71441_e != null && var2.field_71439_g != null && Recovered_8.ownBedAlive() != null) {
            if (!spectating(var2.field_71439_g)) {
               String var3 = Teams.ownColour(var2);
               if (var3 != null) {
                  this.teamColour = var3;
               }
            }

            int var17 = this.lowY();
            ArrayList var4 = new ArrayList();

            for (EntityPlayer var6 : var2.field_71441_e.field_73010_i) {
               if (var6 != var2.field_71439_g && !var6.field_70128_L && this.onOurTeam(var2, var6) && !var6.func_175149_v()) {
                  int var7 = var6.func_145782_y();
                  var4.add(var7);
                  double[] var8 = this.history.get(var7);
                  if (var8 == null) {
                     var8 = new double[5];
                     this.history.put(var7, var8);
                  }

                  int var9 = this.seen.containsKey(var7) ? this.seen.get(var7) : 0;
                  var8[var9 % 5] = var6.field_70163_u - var6.field_70167_r;
                  this.seen.put(var7, var9 + 1);
                  if (var9 + 1 >= 5 && !(var6.field_70163_u >= var17) && (!this.inVoidCheck.getBoolean() || overVoid(var2, var6))) {
                     double var10 = 0.0;

                     for (double var15 : var8) {
                        var10 += var15;
                     }

                     if (var10 / 5.0 > -0.15) {
                        this.lit.add(var7);
                     }
                  }
               }
            }

            Iterator var18 = this.history.keySet().iterator();

            while (var18.hasNext()) {
               Integer var19 = (Integer)var18.next();
               if (!var4.contains(var19)) {
                  var18.remove();
                  this.seen.remove(var19);
               }
            }
         } else {
            this.history.clear();
            this.seen.clear();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (!this.lit.isEmpty()) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71441_e != null) {
            RenderManager var3 = var2.func_175598_ae();
            float var4 = var1.partialTicks;

            for (Integer var6 : this.lit) {
               Entity var7 = var2.field_71441_e.func_73045_a(var6);
               if (var7 instanceof EntityPlayer) {
                  double var8 = var7.field_70142_S + (var7.field_70165_t - var7.field_70142_S) * var4;
                  double var10 = var7.field_70137_T + (var7.field_70163_u - var7.field_70137_T) * var4;
                  double var12 = var7.field_70136_U + (var7.field_70161_v - var7.field_70136_U) * var4;
                  int var14 = MathHelper.func_76128_c(var8);
                  int var15 = MathHelper.func_76128_c(var10);
                  int var16 = MathHelper.func_76128_c(var12);
                  int var17 = teamColour(var2, (EntityPlayer)var7);
                  renderBeam(
                     var14 - var3.field_78730_l,
                     var15 - var3.field_78731_m,
                     var16 - var3.field_78728_n,
                     Math.max(1, var2.field_71441_e.func_72800_K() - var15),
                     var4,
                     var17
                  );
               }
            }
         }
      }
   }

   private boolean onOurTeam(Minecraft var1, EntityPlayer var2) {
      if (this.teamColour == null) {
         return !spectating(var1.field_71439_g) && Teams.isTeammate(var1, var2);
      }

      Team var3 = var2.func_96124_cp();
      return var3 != null && this.teamColour.equals(Teams.colourOf(var3));
   }

   private static int teamColour(Minecraft var0, EntityPlayer var1) {
      try {
         Team var2 = var1.func_96124_cp();
         String var3 = var2 == null ? null : Teams.colourOf(var2);
         if (var3 != null) {
            return var0.field_71466_p.func_175064_b(var3.charAt(0));
         }
      } catch (Throwable var4) {
      }

      return 16777215;
   }

   private static void renderBeam(double var0, double var2, double var4, int var6, float var7, int var8) {
      Minecraft var9 = Minecraft.func_71410_x();
      float var10 = (var8 >> 16 & 0xFF) / 255.0F;
      float var11 = (var8 >> 8 & 0xFF) / 255.0F;
      float var12 = (var8 & 0xFF) / 255.0F;
      boolean var13 = GlCache.lighting();
      boolean var14 = GlCache.cull();
      boolean var15 = GlCache.blend();
      boolean var16 = GL11.glIsEnabled(2912);
      Tessellator var17 = Tessellator.func_178181_a();
      WorldRenderer var18 = var17.func_178180_c();
      GlStateManager.func_179092_a(516, 0.1F);
      GlStateManager.func_179106_n();
      GlStateManager.func_179098_w();
      var9.func_110434_K().func_110577_a(BEAM);
      GL11.glTexParameterf(3553, 10242, 10497.0F);
      GL11.glTexParameterf(3553, 10243, 10497.0F);
      GlStateManager.func_179140_f();
      GlStateManager.func_179129_p();
      GlStateManager.func_179084_k();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179120_a(770, 1, 1, 0);
      double var19 = (float)var9.field_71441_e.func_82737_E() + var7;
      double var21 = -var19 * 0.2 - Math.floor(-var19 * 0.1);
      var21 -= Math.floor(var21);
      double var23 = var19 * 0.025 * -1.5;
      double var25 = 0.2;
      double var27 = 0.5 + Math.cos(var23 + (Math.PI * 3.0 / 4.0)) * var25;
      double var29 = 0.5 + Math.sin(var23 + (Math.PI * 3.0 / 4.0)) * var25;
      double var31 = 0.5 + Math.cos(var23 + (Math.PI / 4)) * var25;
      double var33 = 0.5 + Math.sin(var23 + (Math.PI / 4)) * var25;
      double var35 = 0.5 + Math.cos(var23 + (Math.PI * 5.0 / 4.0)) * var25;
      double var37 = 0.5 + Math.sin(var23 + (Math.PI * 5.0 / 4.0)) * var25;
      double var39 = 0.5 + Math.cos(var23 + (Math.PI * 7.0 / 4.0)) * var25;
      double var41 = 0.5 + Math.sin(var23 + (Math.PI * 7.0 / 4.0)) * var25;
      double var43 = -1.0 + var21;
      double var45 = var6 * (0.5 / var25) + var43;
      double var47 = var2 + var6;
      var18.func_181668_a(7, DefaultVertexFormats.field_181709_i);
      quad(var18, var0 + var27, var4 + var29, var0 + var31, var4 + var33, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var39, var4 + var41, var0 + var35, var4 + var37, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var31, var4 + var33, var0 + var39, var4 + var41, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var35, var4 + var37, var0 + var27, var4 + var29, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      var17.func_78381_a();
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179132_a(false);
      var45 = var6 + var43;
      var18.func_181668_a(7, DefaultVertexFormats.field_181709_i);
      quad(var18, var0 + 0.2, var4 + 0.2, var0 + 0.8, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.8, var0 + 0.2, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.2, var0 + 0.8, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.2, var4 + 0.8, var0 + 0.2, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      var17.func_78381_a();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179120_a(770, 771, 1, 0);
      if (var13) {
         GlStateManager.func_179145_e();
      } else {
         GlStateManager.func_179140_f();
      }

      if (var14) {
         GlStateManager.func_179089_o();
      } else {
         GlStateManager.func_179129_p();
      }

      if (var15) {
         GlStateManager.func_179147_l();
      } else {
         GlStateManager.func_179084_k();
      }

      if (var16) {
         GlStateManager.func_179127_m();
      } else {
         GlStateManager.func_179106_n();
      }
   }

   private static void quad(
      WorldRenderer var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      float var17,
      float var18,
      float var19,
      float var20
   ) {
      var0.func_181662_b(var1, var11, var3).func_181673_a(1.0, var15).func_181666_a(var17, var18, var19, var20).func_181675_d();
      var0.func_181662_b(var1, var9, var3).func_181673_a(1.0, var13).func_181666_a(var17, var18, var19, var20).func_181675_d();
      var0.func_181662_b(var5, var9, var7).func_181673_a(0.0, var13).func_181666_a(var17, var18, var19, var20).func_181675_d();
      var0.func_181662_b(var5, var11, var7).func_181673_a(0.0, var15).func_181666_a(var17, var18, var19, var20).func_181675_d();
   }
}
