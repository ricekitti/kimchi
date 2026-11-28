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

public final class Recovered_3r extends Mod implements HudMovable {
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

   public Recovered_3r(Configuration var1) {
      super(
         var1,
         S.d("gDAzJIV4J+f5T0EX5mp1AHCAjiWwnBR6", 2060703956),
         S.d("B0ddayWZ3lvrLKV8p0A=", -1168135878),
         S.d("k4nsV0EStgwHq7UnG3iQHNVIElqLT5YNGQs8MaGYj5ifWJr3UiFsCUfZptARk3R2MPQpqRVW//MaF4USmMFVqeIYZKaATaLyTMg=", 1053305696)
      );
      this.partOf(Recovered_1i.master(var1));
      this.traps = this.bool(
         S.d("7YC6Zk30MQA=", 494448827),
         S.d("Lhc18Y4rFhox/w==", 16366367),
         true,
         S.d("lOL8VDM3UDl8SSX3YV5pyRPrpFTVJMqlYqYii1ngDqQibxiarhKQOBFnqK/b7wdTTNYLE45j", 1053840187)
      );
      this.sharpness = this.bool(
         S.d("zDj6dRilYf0=", 1412014425),
         S.d("BSQkKe3BWM6R2bod9wyWlfNX", -263556556),
         true,
         S.d("uN/a99erWjzMRiSviRA4AzNElOz+rqUiigSVbeaGNY+nuM/IL3LpXsXbMREbR0tjX0tqmcvPzFM=", 1226437608)
      );
      this.protection = this.bool(
         S.d("irHFBK3hTjU=", -1896836477),
         S.d("h7QHm8ZzHfCEnUC7c1LFRfb2uUo=", -1216637110),
         true,
         S.d("bwtzCu4cGIO5427MitYv3ykXhZCe5PcTpvne976YmAGdsG85cXOybGC+", -1983287171)
      );
      this.background = this.bool(
         S.d("FUnrvX9BYIU=", 92941555),
         S.d("CrXIvktZryN/zpkKRZ+VqghnvVg=", -1195782577),
         true,
         S.d("ghySMMM3p7iSF7V++lgRZ5K8L6FQzCVJbeg+c76iKyKUBNvNQWhmLzgP5YdR4g==", 1535889138)
      );
      this.showTitle = this.bool(
         S.d("0ZJJF+m1dY0=", -1051403598),
         S.d("T0OOhpA114pm6w==", 908448370),
         true,
         S.d("LUcG7SAbtEkz0SCeiSJanJCT51nQqiv8JMAN9oAhXdv7IE5AM8lwc0kiB5kwKIU1ykJBiE+gegub5KPZgiK2hsqYBtJpcEOyUkLFrKQpv7s=", -809168602)
      );
      this.scale = var1.get(this.cat, S.d("JZczLufa4ABGRsxd1vY36Khb", 263531673), 100, S.d("8FkOMZEmBh5CLco2W7WAOqifa+lefB7LW8s=", 509528659), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("bYEtm5sBMQQKzQEyu7D0fDvgFFwr+1LZrMsgPg==", -52633138),
         0.0,
         S.d("1Mxted9VIh0KEj1KqT8g6MtXf6E5BJDmbFFSwSzvW8grqb9PtQ2sY0Yc1bfOIlcrA+8BVTpFaCWGz5bHguI4pnGPogeM364eT9vQFw==", 1351428686),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("CBYb5QtOOg95s+2Dp/WzeCWA5F3/ZYcqbb5CYA==", -1677316744),
         0.5,
         S.d("XyBcmdgQulj43HiTFSiRVTMy7Yqg1U5W+SEForfWmdJLOgEbmYsK4HpWsjWeFAJIKo77Zo67aqbdb0BUGCwpePq6mPEMPxwX", 1062896586),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("awd8vwREGd/MfxUz6vOtLQ==", 1603952807) : null;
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
         String var2 = EnumChatFormatting.func_110646_a(var1.message.func_150260_c());
         if (!var2.contains(S.d("Jok=", -299044224))) {
            if (!var2.contains(S.d("5GCHywVZ8n9ZXj35MjC3PS/b3udQvyGeRbX1AKmL1t+FuQ==", -1158815658))
               && !var2.contains(S.d("BqciU85X+3Mjd1NK26av3Ny+Umat9PMX0ItVt9icWCWIrTjl8aCHEw==", -17454003))) {
               int var3 = var2.indexOf(S.d("ZHVjBpran3ss2V537+98d66a", -9650151));
               if (var3 >= 0) {
                  String var4 = var2.substring(var3 + S.d("FWrrWysSY06nXk6ID5Ublo6P", 1383114718).length()).trim();
                  if (var2.contains(S.d("C4HNWySXo9E=", -701676426))) {
                     this.trapQueue.add(var4.replace(S.d("YwRHf7BhL0A=", -196179738), "").trim());
                  } else if (var2.contains(S.d("iITyXHHf9UItNNdXIfVDomXGJAac9Yo1asTEaJLOLhw=", -356863935))) {
                     String var5 = var4.replace(S.d("KWHHLHCI9+uWAV8BuyEZ2OmMJba63OaAWaHRGjxItPE=", -1978886876), "").trim();
                     this.prot = var5.isEmpty() ? S.d("Ygs=", 1883583152) : var5;
                  } else if (var2.contains(S.d("xk416Csf+jNJnRrSOidjespjx3h5lBqrJvIcRMjz7MM=", 996580047))) {
                     this.sharp = S.d("Cn4=", -470603777);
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
               ? S.d("6JAOxcYdshXwK3dc6HjQ4ZCFaSiCKadd", 1698330654)
               : S.d("STiBbmS8DuLvT1LyP1RhCw==", -1133038371)
                  + (String)var1.get(0)
                  + (var1.size() > 1 ? S.d("FoVQhlyhKPEr/w==", 926035203) + (var1.size() - 1) + S.d("K7Y=", -674257668) : "")
         );
      }

      if (this.sharpness.getBoolean()) {
         var4.add(S.d("jK7b7oF/b59IGAPcWYY=", -752723111) + (var2 == null ? S.d("oT/SjA8rfD43ZfY7", -2014187656) : S.d("TpkHcQ==", 1536861969) + var2));
      }

      if (this.protection.getBoolean()) {
         var4.add(S.d("eHqdS3AtMetuRFt0", 707520494) + (var3 == null ? S.d("QSVWo7aP7pJFGsns", -209004771) : S.d("Pec74Q==", -1792540287) + var3));
      }

      return var4;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on()
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !var2.field_71474_y.field_74319_N
         && !(var2.field_71462_r instanceof HudEditor)
         && BedWarsGame.running()) {
         List var3 = this.lines(this.trapQueue, this.sharp, this.prot);
         if (!var3.isEmpty()) {
            FontRenderer var4 = var2.field_71466_p;
            int[] var5 = ListCard.size(var4, this.title(), var3);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var7[0], var7[1], 0.0F);
            GlStateManager.func_179152_a(var6, var6, 1.0F);
            ListCard.draw(var4, 0, 0, this.title(), var3, this.background.getBoolean());
            GlStateManager.func_179121_F();
         }
      }
   }

   private List<String> sample() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("EmXrOZLsbtMKXQh6pgsP9lj5t9qVXoI365E=", 1020442930));
      return this.lines(var1, S.d("5Xc=", -689524454), S.d("K0SnCg==", 1100475802));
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
      return ListCard.size(Minecraft.func_71410_x().field_71466_p, this.title(), this.sample());
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      ListCard.draw(Minecraft.func_71410_x().field_71466_p, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
