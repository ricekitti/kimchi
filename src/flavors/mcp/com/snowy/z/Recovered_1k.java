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

public final class Recovered_1k {
   public static final String CAT = S.d("Mz88gl14N1GH4sS7q87npoh/eKPNSqra5a203kajd2M=", 888663027);
   private static final ResourceLocation BEAM = new ResourceLocation(
      S.d("NZyKA7lbYIfEgusU+V0J1tQzFXyH3DXr1mKas3+WjfeP0wjcJYc0udKo+gvXSjmZq9jxh21Q82jRnLsh0gk=", 602061613)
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

   public Recovered_1k(Configuration var1) {
      this.enabled = var1.get(
         S.d("bWrCGOsL6MjYQG+mHR6NkQwnF3aFEaEACXEk1IWc+28=", 788437186),
         S.d("dLtok4Mi77pX13lKRns=", 211992240),
         true,
         S.d(
            "N9OtI34fBTqIr+3CNZlg4wG/tYN0OLMehpuZoUzEoMyZoPgzciUVYOERtgNT9cD30Ctx86r5xl2aAL7//haZth1y/O4AgwSMS0XqWifLVj45VGPdYa+cpvz7G+UJDsVIXeGPaZbR",
            1808592953
         )
      );
      this.maxY = var1.get(
         S.d("rL5MiQbLEHFndRFAWRTbs/V+wm8QcvslkbX2ALRsZlc=", -1400203627),
         S.d("PlVge86nC5PkCA==", 32726535),
         50,
         S.d("MhIFYlkEZLEwYuYuFUxSiAv8jFmN47e+hNjMcCE45AO5QXf22p3hwI29pCLl8xPR4oMINMOKyU+olOosZUWXoEMJz/GVuVmhkW0iVh/KAWhtVA==", 401125827),
         0,
         256
      );
      this.inVoidCheck = var1.get(
         S.d("SEt8IRaDLXaiupC7RMnaBMVGgtJWqIqpH1ILh815E3M=", 1399819121),
         S.d("F5uRYxm2xmZAGuM2Ois8H0Ov+ilujs1XnD0=", 1362443072),
         true,
         S.d("9mPA1lHcYNVdrLTr3rtKjy5lbg6uSatHuEItdcwta96iW7jKW8iPy7HXZQocbubA9/5NwXTERqClLw==", 950175459)
      );
      this.useBuildLimit = var1.get(
         S.d("OZPsOglrjrYzTiVshNwfYtysIJZATqG+/WCKp8clE9A=", -1875686064),
         S.d("5sgqay+Oe88ajXqS9+gBGk3FcZRYfEHWcMltqy2f", -1181815050),
         true,
         S.d("kKY4zUD4h09JO8zOggzu84YsY7ym1A27DLaoOom45Wn8dw69Y5O5p254aXoE+x/WPNS8/RJvLrDv1oRvhEZOgCaBZ9jUoBeU7EJr2W1eXi3f4TX9AA1sdg==", -400161856)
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
      return var0.isSpectator() || var0.capabilities.allowFlying && !var0.capabilities.isCreativeMode;
   }

   private int lowY() {
      if (this.useBuildLimit.getBoolean()) {
         int[] var1 = Recovered_1m.currentLimits();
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
      AxisAlignedBB var2 = var1.getEntityBoundingBox();
      int var3 = MathHelper.floor_double(var2.minX);
      int var4 = MathHelper.floor_double(var2.maxX);
      int var5 = MathHelper.floor_double(var2.minZ);
      int var6 = MathHelper.floor_double(var2.maxZ);
      int var7 = Math.min(MathHelper.floor_double(var2.minY) - 1, var0.theWorld.getHeight() - 1);

      for (int var8 = var3; var8 <= var4; var8++) {
         for (int var9 = var5; var9 <= var6; var9++) {
            int var10 = 0;

            for (int var11 = var7; var11 >= 0; var11--) {
               if (var0.theWorld.getBlockState(new BlockPos(var8, var11, var9)).getBlock().getMaterial() != Material.air) {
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
         Minecraft var2 = Minecraft.getMinecraft();
         if (this.enabled.getBoolean() && var2.theWorld != null && var2.thePlayer != null && Recovered_9.ownBedAlive() != null) {
            if (!spectating(var2.thePlayer)) {
               String var3 = Teams.ownColour(var2);
               if (var3 != null) {
                  this.teamColour = var3;
               }
            }

            int var17 = this.lowY();
            ArrayList var4 = new ArrayList();

            for (EntityPlayer var6 : var2.theWorld.playerEntities) {
               if (var6 != var2.thePlayer && !var6.isDead && this.onOurTeam(var2, var6) && !var6.isSpectator()) {
                  int var7 = var6.getEntityId();
                  var4.add(var7);
                  double[] var8 = this.history.get(var7);
                  if (var8 == null) {
                     var8 = new double[5];
                     this.history.put(var7, var8);
                  }

                  int var9 = this.seen.containsKey(var7) ? this.seen.get(var7) : 0;
                  var8[var9 % 5] = var6.posY - var6.prevPosY;
                  this.seen.put(var7, var9 + 1);
                  if (var9 + 1 >= 5 && !(var6.posY >= var17) && (!this.inVoidCheck.getBoolean() || overVoid(var2, var6))) {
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
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.theWorld != null) {
            RenderManager var3 = var2.getRenderManager();
            float var4 = var1.partialTicks;

            for (Integer var6 : this.lit) {
               Entity var7 = var2.theWorld.getEntityByID(var6);
               if (var7 instanceof EntityPlayer) {
                  double var8 = var7.lastTickPosX + (var7.posX - var7.lastTickPosX) * var4;
                  double var10 = var7.lastTickPosY + (var7.posY - var7.lastTickPosY) * var4;
                  double var12 = var7.lastTickPosZ + (var7.posZ - var7.lastTickPosZ) * var4;
                  int var14 = MathHelper.floor_double(var8);
                  int var15 = MathHelper.floor_double(var10);
                  int var16 = MathHelper.floor_double(var12);
                  int var17 = teamColour(var2, (EntityPlayer)var7);
                  renderBeam(
                     var14 - var3.viewerPosX, var15 - var3.viewerPosY, var16 - var3.viewerPosZ, Math.max(1, var2.theWorld.getHeight() - var15), var4, var17
                  );
               }
            }
         }
      }
   }

   private boolean onOurTeam(Minecraft var1, EntityPlayer var2) {
      if (this.teamColour == null) {
         return !spectating(var1.thePlayer) && Teams.isTeammate(var1, var2);
      }

      Team var3 = var2.getTeam();
      return var3 != null && this.teamColour.equals(Teams.colourOf(var3));
   }

   private static int teamColour(Minecraft var0, EntityPlayer var1) {
      try {
         Team var2 = var1.getTeam();
         String var3 = var2 == null ? null : Teams.colourOf(var2);
         if (var3 != null) {
            return var0.fontRendererObj.getColorCode(var3.charAt(0));
         }
      } catch (Throwable var4) {
      }

      return 16777215;
   }

   private static void renderBeam(double var0, double var2, double var4, int var6, float var7, int var8) {
      Minecraft var9 = Minecraft.getMinecraft();
      float var10 = (var8 >> 16 & 0xFF) / 255.0F;
      float var11 = (var8 >> 8 & 0xFF) / 255.0F;
      float var12 = (var8 & 0xFF) / 255.0F;
      boolean var13 = GlCache.lighting();
      boolean var14 = GlCache.cull();
      boolean var15 = GlCache.blend();
      boolean var16 = GL11.glIsEnabled(2912);
      Tessellator var17 = Tessellator.getInstance();
      WorldRenderer var18 = var17.getWorldRenderer();
      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.disableFog();
      GlStateManager.enableTexture2D();
      var9.getTextureManager().bindTexture(BEAM);
      GL11.glTexParameterf(3553, 10242, 10497.0F);
      GL11.glTexParameterf(3553, 10243, 10497.0F);
      GlStateManager.disableLighting();
      GlStateManager.disableCull();
      GlStateManager.disableBlend();
      GlStateManager.depthMask(true);
      GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
      double var19 = (float)var9.theWorld.getTotalWorldTime() + var7;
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
      var18.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      quad(var18, var0 + var27, var4 + var29, var0 + var31, var4 + var33, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var39, var4 + var41, var0 + var35, var4 + var37, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var31, var4 + var33, var0 + var39, var4 + var41, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var35, var4 + var37, var0 + var27, var4 + var29, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      var17.draw();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.depthMask(false);
      var45 = var6 + var43;
      var18.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      quad(var18, var0 + 0.2, var4 + 0.2, var0 + 0.8, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.8, var0 + 0.2, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.2, var0 + 0.8, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.2, var4 + 0.8, var0 + 0.2, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      var17.draw();
      GlStateManager.depthMask(true);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      if (var13) {
         GlStateManager.enableLighting();
      } else {
         GlStateManager.disableLighting();
      }

      if (var14) {
         GlStateManager.enableCull();
      } else {
         GlStateManager.disableCull();
      }

      if (var15) {
         GlStateManager.enableBlend();
      } else {
         GlStateManager.disableBlend();
      }

      if (var16) {
         GlStateManager.enableFog();
      } else {
         GlStateManager.disableFog();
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
      var0.pos(var1, var11, var3).tex(1.0, var15).color(var17, var18, var19, var20).endVertex();
      var0.pos(var1, var9, var3).tex(1.0, var13).color(var17, var18, var19, var20).endVertex();
      var0.pos(var5, var9, var7).tex(0.0, var13).color(var17, var18, var19, var20).endVertex();
      var0.pos(var5, var11, var7).tex(0.0, var15).color(var17, var18, var19, var20).endVertex();
   }
}
