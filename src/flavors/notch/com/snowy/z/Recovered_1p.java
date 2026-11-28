package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.util.InboundPackets;
import org.lwjgl.opengl.GL11;

public final class Recovered_1p implements HudMovable {
   public static final String CAT = S.d("7H91uWzI2yT6+ssMe7EyYOcj/+K67sTbliOYcHwTHsM=", 580727687);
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
         S.d("9ZnlfPRMx2eE7dGMN8ahqulEo/9+qHJnDZsp98j1qZY=", -1137169572),
         S.d("XhexTGXsdW+HlxG1gKE=", 2106477305),
         false,
         S.d("8GzbDAyT+qgviRHCi9s8hGRKYdT2JLsiFX+ikv2hltssAwPUwiDUx9KB9pACuXtpPmTlhO1Ti+WljhIT1zWtavyh1Bmt/brxLte4PNbiTyNn1X30RM7Nnw==", -80960763)
      );
      this.highLatency = var1.get(
         S.d("/uMzDg2KNKl7T5I0ccMgATPzjKlvikOIrmduJh5k30A=", 1382292347),
         S.d("yQL7Oe/MU1PJ2+p/IlXNrun+veW+NtX9", -2057237535),
         0.5,
         S.d("z5343mpuWD0588BQnbibztGcAI5ZPEMGkU+PeLx7FWxGidJUwUti7EGAWnkh9ZebO4fPSVkwz9EvU8dk74BjNKW2KJcyf6QWf65vCMsBWqUgmZGQ", -1083345781),
         0.1,
         5.0
      );
      this.ignoreLimbo = var1.get(
         S.d("HgohpeOEKXT7ZrNyTHfenwG3Tlg1KZEYKngeWciTuQU=", -499474982),
         S.d("i9rK86jRzD1FDqp7uACQudQFzW8HoDqA", 582455628),
         true,
         S.d("D6L03P9Vwx2GHJ0Jyz4R8gYxwH6prpUIwqQ=", -1221577851)
      );
      this.scale = var1.get(
         S.d("JRzo9qyc61Hed3q2pC/5goGet4iR5Cw+DLVJ+9x9CAg=", -9368257),
         S.d("4dm7XV+zWEmu2zZVtUQKVEw+", -475105536),
         100,
         S.d("meIe9oWCQEkkUr0UlVmqbpUENvTUonrHEoQ=", 2061897614),
         50,
         200
      );
      this.hudX = var1.get(S.d("4jNUE1e5ue4FNXYP3BAlsWSI9K0z7h4IS7HPU1owyJs=", -583338425), S.d("3F/1J17UacI8Rg==", -2055514975), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("0Jz0g9+ZZWnU+umB8mdVlcB1MtHwIHoF+rnAxLloGmA=", -1924199460), S.d("Kp3acnNYZgkPmg==", -314534137), 0.08, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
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

   private static boolean inLimbo(ave var0) {
      auk var1 = var0.f.Z().a(1);
      return var1 == null && S.d("2O+Ishq7A+YuFK9yYIQ=", -1346139730).equals(var0.f.t.k());
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         if (this.enabled.getBoolean() && var2.h != null && var2.f != null && !var2.F() && (!this.ignoreLimbo.getBoolean() || !inLimbo(var2))) {
            if (!var2.t.aC && !(var2.m instanceof HudEditor)) {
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

                  avn var7 = var2.k;
                  String var8 = text(this.shownMillis);
                  int var9 = 20 + var7.a(var8);
                  float var10 = this.hudScale();
                  int[] var11 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var9 * var10), Math.round(15.0F * var10));
                  bfl.E();
                  bfl.b(var11[0], var11[1], 0.0F);
                  bfl.a(var10, var10, 1.0F);
                  draw(var7, 0, 0, var8);
                  bfl.F();
               }
            }
         } else {
            this.lastPacket = System.currentTimeMillis();
            this.reset();
         }
      }
   }

   private static String text(long var0) {
      return S.d("XYdOz3XGQ1zRlf5blql7vAjt0Ztp6LtSW+aFAPhX", 565371181) + var0 + S.d("MxdGG0wNQ5E=", -1793910883);
   }

   private static long roundUp(long var0) {
      return var0 <= 0L ? 0L : (var0 + 99L) / 100L * 100L;
   }

   private static void draw(avn var0, int var1, int var2, String var3) {
      icon(var1 + 1, var2 + 1, -1610612736);
      icon(var1, var2, -45229);
      var0.a(var3, var1 + 15 + 5, var2 + (15 - var0.a) / 2.0F + 1.0F, -41630);
   }

   private static void icon(float var0, float var1, int var2) {
      float var3 = (var2 >>> 24) / 255.0F;
      float var4 = (var2 >> 16 & 0xFF) / 255.0F;
      float var5 = (var2 >> 8 & 0xFF) / 255.0F;
      float var6 = (var2 & 0xFF) / 255.0F;
      bfl.x();
      GL11.glDisable(3553);
      bfl.l();
      bfl.p();
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfx var7 = bfx.a();
      bfd var8 = var7.c();
      float var9 = 2.6F;
      float var10 = 1.2F;

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = 4.0F + var11 * 3.3F;
         float var13 = var0 + 1.0F + var11 * (var9 + var10);
         float var14 = var11 == 0 ? var3 : var3 * 0.3F;
         quad(var8, var7, var13, var1 + 15.0F - 1.0F - var12, var13 + var9, var1 + 15.0F - 1.0F, var4, var5, var6, var14);
      }

      bfl.o();
      bfl.w();
      bfl.k();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void quad(bfd var0, bfx var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var0.a(7, bms.f);
      var0.b(var2, var5, 0.0).a(var6, var7, var8, var9).d();
      var0.b(var4, var5, 0.0).a(var6, var7, var8, var9).d();
      var0.b(var4, var3, 0.0).a(var6, var7, var8, var9).d();
      var0.b(var2, var3, 0.0).a(var6, var7, var8, var9).d();
      var1.b();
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
   public int[] previewSize(avn var1) {
      return new int[]{20 + var1.a(text(500L)), 15};
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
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
