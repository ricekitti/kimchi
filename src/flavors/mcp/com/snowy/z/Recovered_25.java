package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.ListCard;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumChatFormatting;

public final class Recovered_25 extends Mod implements HudMovable {
   private final Property traps;
   private final Property sharpness;
   private final Property protection;
   private final Property background;
   private final Property showTitle;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final List<String> trapQueue = new ArrayList<>();
   private String sharp;
   private String prot;

   public Recovered_25(Configuration var1) {
      super(
         var1,
         S.d("Ibex6ELPEZ2PNaH6yeam1xTNfIEZd6R9", 1791159778),
         S.d("Fhn2XHzJNMC5crKcor4=", -1606050871),
         S.d("mRRRqvfTX8d2bimqGpnBezPmhaodhKt+/swVVhSGluhB2/s3WxK9NW85cx663uYCVkJT9jQeeqSHr5TOufLQwnOtMTrNlJvmOA4=", -1230471556)
      );
      this.partOf(Recovered_2b.master(var1));
      this.traps = this.bool(
         S.d("8j+oy6rl4mQ=", -531613429),
         S.d("6+5r/L9SzYjYxQ==", -1273774880),
         true,
         S.d("s3RZVzh+6U5FA9XNDRct3yHzADcYiDN5K8u4obmZ0ktYvR9M6r7tzC/KcjQq04kaLYOv2lX3", -593406112)
      );
      this.sharpness = this.bool(
         S.d("qrYfbkXq8qA=", 1660788754),
         S.d("gyvooGGW6Tz0XO9yon5luCUh", 746478312),
         true,
         S.d("58OxqP+tAi12GKEG8HOdnU9VR+GS2GTlf8waLw7xjBuS7n3VcBhlMWUqxBkUH+i/RYbLvr3OcgY=", 435521376)
      );
      this.protection = this.bool(
         S.d("XGjb/xZ7E/M=", 347853343),
         S.d("x+nnxNxrCTPW/SOyKOtk0Ekr0JE=", 1971850965),
         true,
         S.d("D+ldMmH5uzGZNN32seB5bDxJ/6hIgNBMYg6RcceUhA2N6ws+rXhKH+KA", -1660308701)
      );
      this.background = this.bool(
         S.d("jQ+eY7si9nc=", -1273721538),
         S.d("2LSIfZjJpBcS1M9fExWyGSa8yq0=", 1137263903),
         true,
         S.d("DAypMdzy7CyviHFxp6K0I0XfyDQ+poFdFHasqUJODgLZ3zsuLqXf414iJxXepw==", 184949752)
      );
      this.showTitle = this.bool(
         S.d("Hx1yT0NZzIo=", -1426843932),
         S.d("0Kk/FBFJK5WRgA==", -2053003041),
         true,
         S.d("U4ryyt6JbSR8E7448Ar8WGNMUWAH0BEAjp1EoLQMCsxpEPpo4ZtVnTPp4Xuy64TOnqas1Uz4NeDYJLUBt14HjIpV2vxUv9UUEqi9o6Qenb0=", -1402659078)
      );
      this.scale = var1.get(this.cat, S.d("lU9expAvigV6jWPDEkrSFEf/", -944059117), 100, S.d("1DUxGRUriflh9jLo6dilUSkr48UB9Pl90fA=", 2061725350), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("uSZmq8hsteZQ+211hFBtYdfw08yRCJ+0TC69vg==", 270501749),
         0.0,
         S.d("rJ98SSWFBULNP+VLQ0hU/M38IGAO2RQxeZClTrb+qAj5BM29UJ9dAgwUH2cprn9ohidhAjI2zUvxfxuRjnZHxixUcC0TmQe8J/zAYA==", -1859120959),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("ylxP928NZeeQdetg14mQNJd45R1s30JUzV7rZg==", -78866430),
         0.5,
         S.d("6NBXrIA7joGjok/n0kvnFBXiPzmP08nfgyBtaXjyg1uanUQ1ZXDvYRgdbvTVGvB7Aj65F6lZYhHSD+fle52EDiYLqnei1H8D", 771133006),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("Bq3rJ08Fzp0z/HlR8dB7eA==", -2104188544) : null;
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.trapQueue.clear();
      this.sharp = null;
      this.prot = null;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.on() && !BedWarsGame.running()) {
         this.forget();
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.on() && var1.message != null && var1.type != 2 && BedWarsGame.running()) {
         String var2 = EnumChatFormatting.getTextWithoutFormattingCodes(var1.message.getUnformattedText());
         if (!var2.contains(S.d("Db4=", -1005750734))) {
            if (!var2.contains(S.d("yb5s+9rvJpkM/4CGBkvY4wgXYNGf042twfTl+mwKbjtJSQ==", -243697395))
               && !var2.contains(S.d("UlKixcAHUXGJMt2Stp4XEX65UqkUgPM0OtF8ZNDexIhfZUKmpjRdjg==", -1417217409))) {
               int var3 = var2.indexOf(S.d("ENgJCNWRsSwTwCzstjGx+wnF", 2043000727));
               if (var3 >= 0) {
                  String var4 = var2.substring(var3 + S.d("OBNsMF+kB2eqyAFizzydTjL7", 131239210).length()).trim();
                  if (var2.contains(S.d("ieQ5/u5FqsY=", -1401698487))) {
                     this.trapQueue.add(var4.replace(S.d("jQkZCN5peQs=", -441372884), "").trim());
                  } else if (var2.contains(S.d("tGn5JWG33LmbnLKSMtfumbKTg9rOGtgqiqJUrDHyVwY=", 102029159))) {
                     String var5 = var4.replace(S.d("uDHdjjE/ZPONJuykXy1uS3Q9pkR2Y8sHg/dmDjaNang=", 107819096), "").trim();
                     this.prot = var5.isEmpty() ? S.d("aic=", -1257411779) : var5;
                  } else if (var2.contains(S.d("XqhPjrB/BReS2y8ePV2wSG7vqqH1n8ReO37zaf+gRIc=", -436061330))) {
                     this.sharp = S.d("thE=", -1965216516);
                  }
               }
            } else {
               if (!this.trapQueue.isEmpty()) {
                  this.trapQueue.remove(0);
               }
            }
         }
      }
   }

   private List<String> lines(List<String> var1, String var2, String var3) {
      ArrayList var4 = new ArrayList();
      if (this.traps.getBoolean()) {
         var4.add(
            var1.isEmpty()
               ? S.d("v+0jBWHB8saXin/g7o5herewSRcjvWEj", -877721293)
               : S.d("yqqVVNVKm7pQe8BkI6VHVg==", -1760732217)
                  + (String)var1.get(0)
                  + (var1.size() > 1 ? S.d("4o4OadMpF5zCPw==", 1715652247) + (var1.size() - 1) + S.d("dyA=", 971252799) : "")
         );
      }

      if (this.sharpness.getBoolean()) {
         var4.add(S.d("NdSJwetH3NuoNx8/Fbg=", 1447390509) + (var2 == null ? S.d("L9rys5sf+tQuGDFq", 1332053312) : S.d("wFzN3A==", 2017776262) + var2));
      }

      if (this.protection.getBoolean()) {
         var4.add(S.d("ltq6DJZUlMGLhsEq", 1610391231) + (var3 == null ? S.d("TtgvPZZJSDuDipnc", 1681218088) : S.d("29Wo+w==", 347963102) + var3));
      }

      return var4;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on()
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !var2.gameSettings.hideGUI
         && !(var2.currentScreen instanceof HudEditor)
         && BedWarsGame.running()) {
         List var3 = this.lines(this.trapQueue, this.sharp, this.prot);
         if (!var3.isEmpty()) {
            FontRenderer var4 = var2.fontRendererObj;
            int[] var5 = ListCard.size(var4, this.title(), var3);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var5[0] * var6), Math.round(var5[1] * var6)
            );
            GlStateManager.pushMatrix();
            GlStateManager.translate(var7[0], var7[1], 0.0F);
            GlStateManager.scale(var6, var6, 1.0F);
            ListCard.draw(var4, 0, 0, this.title(), var3, this.background.getBoolean());
            GlStateManager.popMatrix();
         }
      }
   }

   private List<String> sample() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("Lbc7AZAUr92R3dcBogQIGg2ROuitvURJugo=", 2015022908));
      return this.lines(var1, S.d("RX8=", 1719746995), S.d("72QneA==", 1505117737));
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.0);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.5);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      return ListCard.size(Minecraft.getMinecraft().fontRendererObj, this.title(), this.sample());
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      ListCard.draw(Minecraft.getMinecraft().fontRendererObj, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
