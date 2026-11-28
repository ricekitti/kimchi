package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.util.InboundPackets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.network.Packet;
import net.minecraft.scoreboard.ScoreObjective;
import org.lwjgl.opengl.GL11;

public final class Recovered_1p implements HudMovable {
   public static final String CAT = S.d("3G+Pu6Asf77dMkPTUhbEMFEpqAKG2MDG/yRq04c1tDI=", 1398320379);
   private static final int ICON_COLOUR = -45229;
   private static final int TEXT_COLOUR = -41630;
   private static final int SHADOW = -1610612736;
   private static final int ICON = 15;
   private static final int GAP = 5;
   private final Property enabled;
   private final Property highLatency;
   private final Property ignoreLimbo;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private volatile long lastPacket = System.currentTimeMillis();
   private volatile long lagStart;
   private volatile long recoveringSince;
   private long shownMillis;
   private long shownAt;

   public Recovered_1p(Configuration var1) {
      this.enabled = var1.get(
         S.d("baI+DFDJQaxofNDsJ7A7XYidJjTWTaKnA9kHl752Ry4=", 846924413),
         S.d("8Qi9BCJF4BO9sFR4jfA=", -535448530),
         false,
         S.d("OGcd3Uri1grMuVSb2FejaggrBvn8fvL1bcD+QOGILVLhv769jMF0kYxhQptgKEbtIydfoK/Fg786C7OR/tjgaUMJ9j2P47b0Y1Ll5QoccNB/mDfairdxQQ==", -811164976)
      );
      this.highLatency = var1.get(
         S.d("nk8fzLKfV+9LFnhxdWXik54m846miL8uDiD70yK+4Fo=", -405197799),
         S.d("sSVAmGr9Yyi4A8TrtnwTnx27/goB6Fl7", 395594312),
         0.5,
         S.d("pHosyeJw3TqTxbDZtTtMZl4QIiXAM74+6FACROx8bzsLCMWl+kvHAuuK5SxiN3r8ivaLI1cNDwgot6UeQzsIlng8FpvGBCmIKOz9tBeq/A8hKosW", -314224455),
         0.1,
         5.0
      );
      this.ignoreLimbo = var1.get(
         S.d("fM9lBeTPcoUfQu/f6pk7kvftwHnq/NiSKyJtFn6+L+s=", 1421527058),
         S.d("4vHxVctyiSpdRh944hAHPJcgVv8ZgwPw", 912082144),
         true,
         S.d("Ko+HX3/FO0ShjTYBbtTBgjJsscgNO2DR410=", -427253660)
      );
      this.scale = var1.get(
         S.d("vZBCFSI03c06Y8pO6pF2NHFUTGMnQtLl9dgaxxJa3wg=", 1637129876),
         S.d("K9SPFjEMcd6u6G1kpl9X73c6", -726016742),
         100,
         S.d("OOE1pgD8Icigx37ZoGjULCWnDxnJ055mJI4=", -241047565),
         50,
         200
      );
      this.hudX = var1.get(S.d("Nggq2KUDzjDeAVP0J6oFLXaNuMLw4GLycREZgDiKqJA=", -1520890213), S.d("/ehIvvqLu1wbMg==", -1387651805), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("6p2NmM+dsl+skOXzKrzviwUXEo9Bl4q4UEqrxDXY1g4=", -1400834891), S.d("FC/dk+FfEygzOg==", 1443809758), 0.08, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_1p.this.onPacket();
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property highLatencyProp() {
      return this.highLatency;
   }

   public Property ignoreLimboProp() {
      return this.ignoreLimbo;
   }

   private long threshold() {
      return (long)(this.highLatency.getDouble(0.5) * 1000.0);
   }

   private void onPacket() {
      long var1 = System.currentTimeMillis();
      if (this.lagStart <= 0L || var1 - this.lastPacket >= this.threshold()) {
         this.recoveringSince = 0L;
      } else if (this.recoveringSince == 0L) {
         this.recoveringSince = var1;
      }

      this.lastPacket = var1;
   }

   private void reset() {
      this.lagStart = 0L;
      this.recoveringSince = 0L;
      this.shownMillis = 0L;
      this.shownAt = 0L;
   }

   private static boolean inLimbo(Minecraft var0) {
      ScoreObjective var1 = var0.field_71441_e.func_96441_U().func_96539_a(1);
      return var1 == null && S.d("d1XTvo3qIFpEk8iazTc=", 1086270281).equals(var0.field_71441_e.field_73011_w.func_80007_l());
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         if (this.enabled.getBoolean()
            && var2.field_71439_g != null
            && var2.field_71441_e != null
            && !var2.func_71356_B()
            && (!this.ignoreLimbo.getBoolean() || !inLimbo(var2))) {
            if (!var2.field_71474_y.field_74330_P && !(var2.field_71462_r instanceof HudEditor)) {
               long var3 = System.currentTimeMillis();
               long var5 = this.threshold();
               if (var3 - this.lastPacket >= var5 && this.lagStart == 0L) {
                  this.lagStart = this.lastPacket;
                  this.recoveringSince = 0L;
               }

               if (this.recoveringSince > 0L && var3 - this.recoveringSince >= var5) {
                  this.reset();
               }

               if (this.lagStart != 0L) {
                  if (this.shownAt == 0L || var3 - this.shownAt >= 100L) {
                     this.shownMillis = roundUp(var3 - this.lagStart);
                     this.shownAt = var3;
                  }

                  FontRenderer var7 = var2.field_71466_p;
                  String var8 = text(this.shownMillis);
                  int var9 = 20 + var7.func_78256_a(var8);
                  float var10 = this.hudScale();
                  int[] var11 = this.placeBox(
                     var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var9 * var10), Math.round(15.0F * var10)
                  );
                  GlStateManager.func_179094_E();
                  GlStateManager.func_179109_b(var11[0], var11[1], 0.0F);
                  GlStateManager.func_179152_a(var10, var10, 1.0F);
                  draw(var7, 0, 0, var8);
                  GlStateManager.func_179121_F();
               }
            }
         } else {
            this.lastPacket = System.currentTimeMillis();
            this.reset();
         }
      }
   }

   private static String text(long var0) {
      return S.d("RkF+9bT8q7vj+gsDKakrwignUEviCu5h/sUnlDSy", 451657835) + var0 + S.d("58akSgdpems=", 84403457);
   }

   private static long roundUp(long var0) {
      return var0 <= 0L ? 0L : (var0 + 99L) / 100L * 100L;
   }

   private static void draw(FontRenderer var0, int var1, int var2, String var3) {
      icon(var1 + 1, var2 + 1, -1610612736);
      icon(var1, var2, -45229);
      var0.func_175063_a(var3, var1 + 15 + 5, var2 + (15 - var0.field_78288_b) / 2.0F + 1.0F, -41630);
   }

   private static void icon(float var0, float var1, int var2) {
      float var3 = (var2 >>> 24) / 255.0F;
      float var4 = (var2 >> 16 & 0xFF) / 255.0F;
      float var5 = (var2 >> 8 & 0xFF) / 255.0F;
      float var6 = (var2 & 0xFF) / 255.0F;
      GlStateManager.func_179090_x();
      GL11.glDisable(3553);
      GlStateManager.func_179147_l();
      GlStateManager.func_179129_p();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Tessellator var7 = Tessellator.func_178181_a();
      WorldRenderer var8 = var7.func_178180_c();
      float var9 = 2.6F;
      float var10 = 1.2F;

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = 4.0F + var11 * 3.3F;
         float var13 = var0 + 1.0F + var11 * (var9 + var10);
         float var14 = var11 == 0 ? var3 : var3 * 0.3F;
         quad(var8, var7, var13, var1 + 15.0F - 1.0F - var12, var13 + var9, var1 + 15.0F - 1.0F, var4, var5, var6, var14);
      }

      GlStateManager.func_179089_o();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void quad(
      WorldRenderer var0, Tessellator var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      var0.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      var0.func_181662_b(var2, var5, 0.0).func_181666_a(var6, var7, var8, var9).func_181675_d();
      var0.func_181662_b(var4, var5, 0.0).func_181666_a(var6, var7, var8, var9).func_181675_d();
      var0.func_181662_b(var4, var3, 0.0).func_181666_a(var6, var7, var8, var9).func_181675_d();
      var0.func_181662_b(var2, var3, 0.0).func_181666_a(var6, var7, var8, var9).func_181675_d();
      var1.func_78381_a();
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.08);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      return new int[]{20 + var1.func_78256_a(text(500L)), 15};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      draw(var1, var2, var3, text(500L));
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }
}
