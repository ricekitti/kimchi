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

public final class Recovered_3q extends Mod implements HudMovable {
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

   public Recovered_3q(Configuration var1) {
      super(
         var1,
         S.d("eSjuuQ7XVcijzc069ZpJDZVbp2S4g2WP", 1620685191),
         S.d("KeJw5USinZA2ww4LEZI=", 567785096),
         S.d("G/hS4RLFKO+VDsCkrqVWduKffFywlEvSjUg2oJtqcNr1pSU6xyUBRdzb/gLdfX2ZcvK6bSPpLSgiM6fXKV/JunJeowI1rQbjCCA=", -1622593856)
      );
      this.partOf(Recovered_1k.master(var1));
      this.traps = this.bool(
         S.d("lHe3Wd2adpY=", 1063051632),
         S.d("XjtJu3dU+5B35w==", 368117539),
         true,
         S.d("b8eIvh7/W9E1IrL8JdX8R/V77uOfcFPzOXDQJ6qLUivvtxeD+Rt2pjh4fFiZpVYwVE1N5wZj", 117817803)
      );
      this.sharpness = this.bool(
         S.d("NLCPi715CFU=", -1820081736),
         S.d("F4UCnZnGweiLuMzJU1cFnQvW", -1908233872),
         true,
         S.d("9cHl2N70/ld3gZ6tSMWeCyZuOSwwo2tF8/Qi2qpU3Uvwrdh4glxcT39bH3uyHy6r7ZYxeQ8D4Vk=", 3930385)
      );
      this.protection = this.bool(
         S.d("1UWYah9KnDU=", -196102038),
         S.d("e07Ej0J2Ac4OCvN3c0hW2VgVJDo=", -1158069159),
         true,
         S.d("MCHw+X5M8o2Ej6Y18TFdEFFy6s8mltpc2fdF5ACMNIN1F5M46vSipf2Z", -373146668)
      );
      this.background = this.bool(
         S.d("tx1TFwwjURs=", -1382929281),
         S.d("rtcvRgo9cmS1iGukNd/gIDEHz0c=", 186978341),
         true,
         S.d("8BE4LfV53V/nzEiJ453eYKgaK4DZut8Jgrr1lJg7Ys8oz0hVNYIZyR9RI56+7g==", 1635891266)
      );
      this.showTitle = this.bool(
         S.d("kw0tlQeMphs=", -222297985),
         S.d("4aWSbPjPqtXY+A==", 1349123558),
         true,
         S.d("/+OWpoVqDjhxLGtoKDzyxzi/mndmSzU4ulzNO7x7Qx411wpRU4mk8G8wKQkGgFrHgVjOJVonN+hPK8mQTVd6h8SoIY4ZNSLrYgmQ5IOpseE=", -607990856)
      );
      this.scale = var1.get(this.cat, S.d("BWs0sdPIhP+6lcgNJPr9rKRE", 1250904023), 100, S.d("GbCWPgSJw+u8OdxenOwTlNXDNnK92wRcK9o=", 2041108799), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("YUBc9keEm3QjSYweWrshyYbQ1VAH9cW2Z1EPgA==", -563854961),
         0.0,
         S.d("Y+p3kBaV+1exLScxIQTP8FivzSv/1ZKcxC96d4nm3HiYRWjKqnthAvvaS8V0af3Rq5wZdHJ2YziA/GoX1Sfsj/UssamAd+J/GRE8DQ==", -2103768312),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("fUoGLU/Ey8B49TIv0r6Y2P/YQvAdHqx8BvTAAQ==", 1237673065),
         0.5,
         S.d("HPQ2k+0HUSW9y/TEMTP8BQZ+bXO0RA6JX8a3hM2SXVvdcQ06mA84yiXcIxuplBeFxP9riYZ27ZLCus3CMjRrfyWFPjSn9fP4", 1024347934),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("rTuyHnKzMJEjaTidycxyGA==", 720701528) : null;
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
         String var2 = a.a(var1.message.c());
         if (!var2.contains(S.d("wMw=", -5707112))) {
            if (!var2.contains(S.d("mulcOVFS0QCZKH0/zzRrPB5o2sv5T3LBfbmGCZBAXZ/0jw==", 1667310228))
               && !var2.contains(S.d("vX/odWWjU5U0gTUwQziXe2EYwpwt0ZdPtO8DH1id84b8kpWAQAr5lg==", 1564983544))) {
               int var3 = var2.indexOf(S.d("NPSsdrJXeLO21XmjK8czo6K5", 994929847));
               if (var3 >= 0) {
                  String var4 = var2.substring(var3 + S.d("zzZthdy7NHZzUWcAQlBH8u56", 1994286657).length()).trim();
                  if (var2.contains(S.d("lQzUIXkvVF4=", 178288872))) {
                     this.trapQueue.add(var4.replace(S.d("ZaiKYSIVV64=", -1478531251), "").trim());
                  } else if (var2.contains(S.d("czSImmv4oHr0klr9BwHOj9n4JbIod/6DlCSxHY4rk+s=", -1264145409))) {
                     String var5 = var4.replace(S.d("wZ93LDDwy7cs+rfsPvU4PWNQ2nCMGqfsV69FwPpsHGA=", -511626462), "").trim();
                     this.prot = var5.isEmpty() ? S.d("H5k=", -1760803637) : var5;
                  } else if (var2.contains(S.d("FdtMK0BoX05HLOG50ICNElva5qsLb2pMy7LpWScUFpg=", 1118519640))) {
                     this.sharp = S.d("Qqs=", 21958626);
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
               ? S.d("w01c4Fmbsvpk6yEhnomAyvoEgLCaVypA", 740738260)
               : S.d("fM5DoSk5KURMsmepJz22Qw==", 1499675037)
                  + (String)var1.get(0)
                  + (var1.size() > 1 ? S.d("NTZNtZJ5sqYQgg==", 1407139680) + (var1.size() - 1) + S.d("Q60=", 266169398) : "")
         );
      }

      if (this.sharpness.getBoolean()) {
         var4.add(S.d("ju6QRBfHO6ljh2DZJy0=", -884018718) + (var2 == null ? S.d("ZlhmR/T2/Vv9Xf2c", 69344797) : S.d("3SyI6g==", 996621901) + var2));
      }

      if (this.protection.getBoolean()) {
         var4.add(S.d("17rbKygVFyNo+Zic", -621267716) + (var3 == null ? S.d("9rgipan2trmY/LqF", 748678008) : S.d("AogJEA==", 881327115) + var3));
      }

      return var4;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (this.on() && var2.h != null && !var2.t.aC && !var2.t.aA && !(var2.m instanceof HudEditor) && BedWarsGame.running()) {
         List var3 = this.lines(this.trapQueue, this.sharp, this.prot);
         if (!var3.isEmpty()) {
            avn var4 = var2.k;
            int[] var5 = ListCard.size(var4, this.title(), var3);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            bfl.E();
            bfl.b(var7[0], var7[1], 0.0F);
            bfl.a(var6, var6, 1.0F);
            ListCard.draw(var4, 0, 0, this.title(), var3, this.background.getBoolean());
            bfl.F();
         }
      }
   }

   private List<String> sample() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("2d4vsNG4f2RmZ/+r6pP2+bY9bqiJKqx7d28=", -810768259));
      return this.lines(var1, S.d("K1Y=", -211193699), S.d("Y0EImg==", -1145209767));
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
   public int[] previewSize(avn var1) {
      return ListCard.size(ave.A().k, this.title(), this.sample());
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      ListCard.draw(ave.A().k, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
