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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class Recovered_1q implements HudMovable {
   public static final String CAT = S.d("q5sWPcSNKqWoORPxjEQLDqBvelWIg0nK3wMs11H2W78=", 279600683);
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

   public Recovered_1q(Configuration var1) {
      this.enabled = var1.get(
         S.d("tWbrGo2Y5ZZBMg1gkirR69sjOiITsP3VutRCxx+19K4=", -793269363),
         S.d("uCckdi8BK/6+zLJafrI=", 1700585741),
         false,
         S.d("GPUTfSO0GKl/IQywCjni5ZYKx50B74UiPTzZLjd1sK5kDV2MUGUE0y0O/ydZU8B/PyFF48uOD3dKa0as0g5dgwk00WnI8Nrh3wuhlV6C/4IffZtee9cFPA==", -527593461)
      );
      this.highLatency = var1.get(
         S.d("yaN9DoSJGPcHDOq+qq6wb32Z9v1WKmi5BtN0wCzZidU=", -1543719355),
         S.d("f+SdUdvL2zJvNu5/ZOhvPSBMky3Mo8S7", 531825747),
         0.5,
         S.d("OFi1g2hmYkjzqHGRIWb7ZPxm55WGK+o5XrP089X9y+XyTChee/+sNAAclV09rhHMXuRsTVJtxIKPMtiIKDRDExxZRXBUIzwyATnXKpgTIJ0QhvUZ", 1539986365),
         0.1,
         5.0
      );
      this.ignoreLimbo = var1.get(
         S.d("X1CbNYlOnWFoD6kSYs/JqJlVvRfXSjqTgY6sfuaoavo=", 1326011573),
         S.d("31FdAINGNdmQs9hw8nHti3noKCObAv+9", 1852344741),
         true,
         S.d("1sOqg5SYZW9htnsCJvBRgNOl3hkOjav/a4Q=", 1148042105)
      );
      this.scale = var1.get(
         S.d("eg1hRyCcoRr5z/nNhI7IiFVFrk0vsJ3i6VBFtLn7YSM=", 129009214),
         S.d("QHB44P7vRV5AjSUfoxI0Poay", 447548666),
         100,
         S.d("7i+rySemHGLlkzZ2+qpO1pXZhzITgMy2izY=", -598849243),
         50,
         200
      );
      this.hudX = var1.get(S.d("uSZbffw3Pgv08sET2g2f2LNwxldi0vHNzpLwuJwCruE=", -327506199), S.d("B8CDdUzde5x5Tw==", -1949779981), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("FMQD0pRNBu5Txn/bQ9XS2bI7/riDom8xdQviRgAXLw4=", 1128073325), S.d("UTjjGcc4PIBvvg==", -748922277), 0.08, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_1q.this.onPacket();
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
      C_30593188 var1 = var0.f_26407825.m_63054104().m_63794212(1);
      return var1 == null && S.d("L7VwGtpCIF4nF5FWKmI=", -84565445).equals(var0.f_26407825.f_00524883.m_72284464());
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL) {
         if (this.enabled.getBoolean()
            && var2.f_28396371 != null
            && var2.f_26407825 != null
            && !var2.m_10057689()
            && (!this.ignoreLimbo.getBoolean() || !inLimbo(var2))) {
            if (!var2.f_58088711.f_63869242 && !(var2.f_70816363 instanceof HudEditor)) {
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

                  C_23014920 var7 = var2.f_21497584;
                  String var8 = text(this.shownMillis);
                  int var9 = 20 + var7.m_09235706(var8);
                  float var10 = this.hudScale();
                  int[] var11 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var9 * var10), Math.round(15.0F * var10));
                  C_37925375.m_55305366();
                  C_37925375.m_36201038(var11[0], var11[1], 0.0F);
                  C_37925375.m_77345436(var10, var10, 1.0F);
                  draw(var7, 0, 0, var8);
                  C_37925375.m_23590488();
               }
            }
         } else {
            this.lastPacket = System.currentTimeMillis();
            this.reset();
         }
      }
   }

   private static String text(long var0) {
      return S.d("iiJd4w+ugG15RaI+oeRgtCLf/oKkzvsGczlnvIlE", 640144441) + var0 + S.d("0aH5g5jp4ZQ=", -614344492);
   }

   private static long roundUp(long var0) {
      return var0 <= 0L ? 0L : (var0 + 99L) / 100L * 100L;
   }

   private static void draw(C_23014920 var0, int var1, int var2, String var3) {
      icon(var1 + 1, var2 + 1, -1610612736);
      icon(var1, var2, -45229);
      var0.m_27673420(var3, var1 + 15 + 5, var2 + (15 - var0.f_30706543) / 2.0F + 1.0F, -41630);
   }

   private static void icon(float var0, float var1, int var2) {
      float var3 = (var2 >>> 24) / 255.0F;
      float var4 = (var2 >> 16 & 0xFF) / 255.0F;
      float var5 = (var2 >> 8 & 0xFF) / 255.0F;
      float var6 = (var2 & 0xFF) / 255.0F;
      C_37925375.m_52015173();
      GL11.glDisable(3553);
      C_37925375.m_94088189();
      C_37925375.m_96682108();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      C_96603444 var7 = C_96603444.m_23865043();
      C_93396801 var8 = var7.m_74061400();
      float var9 = 2.6F;
      float var10 = 1.2F;

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = 4.0F + var11 * 3.3F;
         float var13 = var0 + 1.0F + var11 * (var9 + var10);
         float var14 = var11 == 0 ? var3 : var3 * 0.3F;
         quad(var8, var7, var13, var1 + 15.0F - 1.0F - var12, var13 + var9, var1 + 15.0F - 1.0F, var4, var5, var6, var14);
      }

      C_37925375.m_15324905();
      C_37925375.m_33736929();
      C_37925375.m_72824863();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static void quad(C_93396801 var0, C_96603444 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var0.m_90389466(7, C_90362304.f_58409821);
      var0.m_07150154(var2, var5, 0.0).m_01677209(var6, var7, var8, var9).m_27858740();
      var0.m_07150154(var4, var5, 0.0).m_01677209(var6, var7, var8, var9).m_27858740();
      var0.m_07150154(var4, var3, 0.0).m_01677209(var6, var7, var8, var9).m_27858740();
      var0.m_07150154(var2, var3, 0.0).m_01677209(var6, var7, var8, var9).m_27858740();
      var1.m_70070273();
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
   public int[] previewSize(C_23014920 var1) {
      return new int[]{20 + var1.m_09235706(text(500L)), 15};
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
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
