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

public final class Recovered_1x implements HudMovable {
   public static final String CAT = S.d("C8LE9tsEh3SeXLtPAm4wUXTqEShuDB5b0c2KXaEhyaU=", 726536046);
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

   public Recovered_1x(Configuration var1) {
      this.enabled = var1.get(
         S.d("C7TgTgFxvcfdyZO8yeXONw86qBtm9nnCawHIJV8xHWs=", 2009795165),
         S.d("uYeE3yLdpf+PlD3fVLk=", 1141676043),
         false,
         S.d("X8oQhHlw4C77KorbeC4RQlZfiZcsIEfa2v362uEmyiNZSjPpFW1Mc7T/53iOJZl0e6ccaNB5aXIfGZ8gl0VAF19K2BwUaPPaBP8j0OZJDT6VKhmiiNA3PQ==", -950666868)
      );
      this.highLatency = var1.get(
         S.d("JY35Me2bE5bLM4jgJ1H61MULDU/fOkb6RHGD1SF+YC0=", -1847097779),
         S.d("iH7XyhmBWnR5g+PlrXmJU8q/o36JCiLm", -1681183121),
         0.5,
         S.d("g3mngRK541lLArzX/o400AuHQaEuzvx/U5cZUaGPQUH3FEzad9BHe3ksnpilODQQUr/UA/f79U704dQLPR09UqZPZoha6TKgdse96Gizt5MQ4bX8", -1999174972),
         0.1,
         5.0
      );
      this.ignoreLimbo = var1.get(
         S.d("V6I0HW23+qbKpgljVkZobZ6P7qgrGMdd/STA5uaErWI=", 1968036894),
         S.d("Rz4xKUKe2yqgDPjXiIbnlARAmGCcGl0p", -379911659),
         true,
         S.d("2Zmcg4UuUWvzlMUT5pygOjOuDQSQJ50fpdU=", -1782067268)
      );
      this.scale = var1.get(
         S.d("9GemccBmiVLJo5rvA74gmhAmkk5Yy5CDUOjnm6Rf5JY=", -428504162),
         S.d("W6CwSttLvzV23vQpwaY0VJqq", 854457730),
         100,
         S.d("MLq0K734OfbaosUjSliNiFlQboihQxZMC4s=", 99675210),
         50,
         200
      );
      this.hudX = var1.get(S.d("gNIpGZvFEzrDuLTlfLA7N307UEAh6beAPRTv1LGA56U=", -809715215), S.d("OT+BGEqcpQuGFg==", -1760359201), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("p/XmGCkVVh8PTub1Y6/OaIi+uyuuhFrxUjs/v5v3WS8=", -702338603), S.d("WUan7KFj/HtD4Q==", -1353259698), 0.08, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_1x.this.onPacket();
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
      ScoreObjective var1 = var0.theWorld.getScoreboard().getObjectiveInDisplaySlot(1);
      return var1 == null && S.d("P9EGIkP5MTkCK7l2MkM=", -560965626).equals(var0.theWorld.provider.getDimensionName());
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         if (this.enabled.getBoolean()
            && var2.thePlayer != null
            && var2.theWorld != null
            && !var2.isSingleplayer()
            && (!this.ignoreLimbo.getBoolean() || !inLimbo(var2))) {
            if (!var2.gameSettings.showDebugInfo && !(var2.currentScreen instanceof HudEditor)) {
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

                  FontRenderer var7 = var2.fontRendererObj;
                  String var8 = text(this.shownMillis);
                  int var9 = 20 + var7.getStringWidth(var8);
                  float var10 = this.hudScale();
                  int[] var11 = this.placeBox(
                     var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var9 * var10), Math.round(15.0F * var10)
                  );
                  GlStateManager.pushMatrix();
                  GlStateManager.translate(var11[0], var11[1], 0.0F);
                  GlStateManager.scale(var10, var10, 1.0F);
                  draw(var7, 0, 0, var8);
                  GlStateManager.popMatrix();
               }
            }
         } else {
            this.lastPacket = System.currentTimeMillis();
            this.reset();
         }
      }
   }

   private static String text(long var0) {
      return S.d("Z0zG2/O9H1wEl1DtS80ntnAz0TZe3axvbUHusOln", 531215806) + var0 + S.d("pLRi3h7k3ks=", 1390837246);
   }

   private static long roundUp(long var0) {
      return var0 <= 0L ? 0L : (var0 + 99L) / 100L * 100L;
   }

   private static void draw(FontRenderer var0, int var1, int var2, String var3) {
      icon(var1 + 1, var2 + 1, -1610612736);
      icon(var1, var2, -45229);
      var0.drawStringWithShadow(var3, var1 + 15 + 5, var2 + (15 - var0.FONT_HEIGHT) / 2.0F + 1.0F, -41630);
   }

   private static void icon(float var0, float var1, int var2) {
      float var3 = (var2 >>> 24) / 255.0F;
      float var4 = (var2 >> 16 & 0xFF) / 255.0F;
      float var5 = (var2 >> 8 & 0xFF) / 255.0F;
      float var6 = (var2 & 0xFF) / 255.0F;
      GlStateManager.disableTexture2D();
      GL11.glDisable(3553);
      GlStateManager.enableBlend();
      GlStateManager.disableCull();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Tessellator var7 = Tessellator.getInstance();
      WorldRenderer var8 = var7.getWorldRenderer();
      float var9 = 2.6F;
      float var10 = 1.2F;

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = 4.0F + var11 * 3.3F;
         float var13 = var0 + 1.0F + var11 * (var9 + var10);
         float var14 = var11 == 0 ? var3 : var3 * 0.3F;
         quad(var8, var7, var13, var1 + 15.0F - 1.0F - var12, var13 + var9, var1 + 15.0F - 1.0F, var4, var5, var6, var14);
      }

      GlStateManager.enableCull();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void quad(
      WorldRenderer var0, Tessellator var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      var0.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var0.pos(var2, var5, 0.0).color(var6, var7, var8, var9).endVertex();
      var0.pos(var4, var5, 0.0).color(var6, var7, var8, var9).endVertex();
      var0.pos(var4, var3, 0.0).color(var6, var7, var8, var9).endVertex();
      var0.pos(var2, var3, 0.0).color(var6, var7, var8, var9).endVertex();
      var1.draw();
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
      return new int[]{20 + var1.getStringWidth(text(500L)), 15};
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
