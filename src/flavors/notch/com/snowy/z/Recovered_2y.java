package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudMovable;
import com.snowy.module.Mod;
import com.snowy.util.FallDamage;

public final class Recovered_2y extends Mod implements HudMovable {
   private static final float MIN_FALL = 2.5F;
   private static final float RED_FALL = 20.0F;
   private static final String HEARTS = S.d("HvUo39JkxHswPFoIPMpr+wRMZMJXfw==", 1804424322);
   private static final String HP = S.d("cjYQNhPvBb7EW2Hn/Bc=", -1887559370);
   private final Property damage;
   private final Property distance;
   private final Property units;
   private final Property threshold;
   private final Property onlySneaking;
   private final Property hideFlying;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private String damageText;
   private int damageColour = -1;
   private String distanceText;
   private int distanceColour = -1;
   private boolean visible;
   private float fade;
   private long lastFrame;

   public Recovered_2y(Configuration var1) {
      super(
         var1,
         S.d("iRqSgRFJdvSOioyW2Oo8CEgm", -318617579),
         S.d("VlJbCRoBywfh9KP5", 1785109360),
         S.d("Ge67CGPP3sjsTQmZx5Q7j4jGDdYcdT/KZ6NStzFC4F6CJHmFdD7dIjAS1jQRWXAG9T2xgl70F8lmZ0RL9nEIcEOaJ0U=", -1452829713)
      );

      for (String var5 : new String[]{
         S.d("aodVVvjmRINQHyio", -688765173),
         S.d("SisBMru0b7cbCXGLHc4wrg==", -1878792600),
         S.d("wKXjTkHoj8u56A==", 81780444),
         S.d("0Is9Ka0+5047+a+G/x+86lhJ/r7hmwed", 555663653)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      this.damage = this.bool(
         S.d("piFCIiEbhfM=", 2053369787),
         S.d("x3Q6qrwxu9oRvFx7FS2ba9wSjdQzQA==", -1410181037),
         true,
         S.d("j16caHPpa+JER/cJV5oR3mxpKjT5wLCm8YYWd8UsfmltE7WBObIlx8wpnmTrqlsthTHkYL3BBeTfAgF231/VRU+9sG+VRRCi1ilZc2tOxhtPaWUopRI+JQ==", -710373452)
      );
      this.units = this.mode(
         S.d("T3GtyScwyas=", -68348169),
         S.d("PwKn5aAdukYv8WEbVLz7IXPc", 1252182623),
         S.d("mrDyeBTerDN8am/sZDlh2Ncp949XMQ==", -1308113259),
         new String[]{S.d("neexhxX+cGDpCBSsETdWyLnm5RGMzA==", 808659393), S.d("EDYYWoxlRsfiX8SRWDw=", -1479255559)},
         S.d(
            "GmdgUp+UXL+DQKEOCQPpV+nXOmC/hl52MBFJHBbItcM/1glfthqE2xJ4AtQEsd3/MLYjIB6j8yd79KJjGJrU6pY+CqwsBoYjDMXvlQVI94eXq0cNr7nrCsNGtzTIrbwaPNmA9vfvmQDwUpQg7WsGoycIR3B9D1gpm+WzqKPX42mQHZp+zy2G6LcnU+1B5tLcxPpPYHdlZ9XZTcagRDsO4A==",
            261288954
         )
      );
      this.distance = this.bool(
         S.d("4DTljv0O1uU=", -1215884237),
         S.d("x1PFo7YHeG/AHZjhKPCvvbeUyghrdKSTKwg=", -1599662572),
         false,
         S.d("L84fuflFhRs2FtVipqiAn7jhZ02KFislZaPhK0FSzSKH2wcGd9tZKCBb0S50ta83aqZH3U+q", -349618174)
      );
      this.threshold = this.num(
         S.d("xYnuWRzNhQlguyyrBEvxKWp7y6U=", -1398100308),
         S.d("PaqQBz9olxjpcjWFogi4a7tVLhrHJaTf/qlI42o4Ewo=", 190626115),
         0,
         0,
         100,
         S.d("yV0=", -1184346294),
         S.d("n48eTXHynsHyXvb7RDJ6EelnhkZ6BakXyBJBVZvkgqqjCOulosLfRDyN3Ql7OxyzjUBP7shK1llIMY7PwlyMCtIH+Eqj4VoQjlAX4a1PGog3jsa8cg14ng==", -1416005345)
      );
      this.onlySneaking = this.bool(
         S.d("qhx+qpUeTgT4iCIgcF/LCJTryoE=", 595552672),
         S.d("68LXBK5stUT2JS16OVvIShas8vE3yhiGFA3BOrhLB7Ps253iZaM=", -9308408),
         false,
         S.d("hdtYgkaC5xISk3+gYFfjiNTASiKMJYyOcY/zo5uyZ+MRc4mzRybSdOW6", -423721456)
      );
      this.hideFlying = this.bool(
         S.d("VW+d2u76fN3PsXereDzjM7OVGog=", 1490342859),
         S.d("81SQ6pcLK+ZBU34YV78T8bHvb51m+ilfq1kwpekJytGRZYRboPSuql9cqiA+Kbjn", 1816191783),
         true,
         S.d("1pUXuTPFsQWgISwEMPp7iPhiWOSjNqMXd7syDyahDBldHS1HEv0S2CDtz/hn15e1", 1727445311)
      );
      this.scale = var1.get(this.cat, S.d("iYMYp717q+Ss1iFHxqDwb6v+", 640387561), 100, S.d("vCYanTvZklCHL9A3Yhh0TMLfbnaI8P+RzXM=", 724037724), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("66Eui/QaizfUxIv8zmkURcHzxl3f9XOAkAmQ8Q==", 566348069),
         0.5,
         S.d("AAyH2LfUY/I/TP4hB95ehnTYjuK9R2K2dpURqUhB5qN6Hv4+MQRZAAxQOFxzw+96D5f/Mo1GUZvqQnsc9+q4qavkCx0KdBgQwJWj0g==", 710391992),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("/gY5lFkEM8akNmrGmEFCmpLrriiGnZ90ZPSYlg==", 1639512622),
         0.56,
         S.d("wXaikfKSgRsZSySp3BYXpxFpKX3KtInRh/W/aHYgSWQJbygdrZTKVNx72vP7ZY8KAV4GmwdrZsEfOjTh3ZqPuO5bw1PLMVjM", 2018129855),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         if (this.on()
            && var3 != null
            && var2.f != null
            && var2.m == null
            && !var3.bA.d
            && (!this.hideFlying.getBoolean() || !var3.bA.c)
            && (!this.onlySneaking.getBoolean() || var3.av())
            && (this.damage.getBoolean() || this.distance.getBoolean())) {
            float var4 = var3.C ? lookDownFall(var2, var3) : fallAhead(var2, var3);
            if (var4 <= 2.5F) {
               this.visible = false;
            } else {
               String var5 = null;
               if (this.damage.getBoolean()) {
                  float[] var6 = FallDamage.of(var3, var4);
                  float var7 = var3.bn();
                  if (var6[0] > 0.0F && var7 > 0.0F && var6[0] * 100.0F / var7 > this.threshold.getInt(0)) {
                     var5 = oneDecimal(S.d("M1pb0n2UauHQAqNXN2yY3wS5p4TIHQ==", 784300971).equals(this.units.getString()) ? var6[0] / 2.0F : var6[0]);
                     this.damageColour = damageColour(var6[0], var6[1], var7 + var3.bN());
                  }
               }

               String var8 = this.distance.getBoolean() ? oneDecimal(var4) + S.d("Fs8=", 786150183) : null;
               if (var5 == null && var8 == null) {
                  this.visible = false;
               } else {
                  this.damageText = var5;
                  this.distanceText = var8;
                  this.distanceColour = distanceColour(var4);
                  this.visible = true;
               }
            }
         } else {
            this.visible = false;
         }
      }
   }

   private static float fallAhead(ave var0, bew var1) {
      double var2 = groundBelow(var0, var1.s, var1.u, var1.t);
      return var2 < 0.0 ? 0.0F : (float)(var1.O + Math.max(0.0, var1.t - var2) + riseLeft(var1.w));
   }

   private static double riseLeft(double var0) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < 200 && var0 > 0.0; var4++) {
         var2 += var0;
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var2;
   }

   private static float lookDownFall(ave var0, bew var1) {
      if (var1.z <= 0.0F) {
         return 0.0F;
      }

      aui var2 = var1.d(1.0F);
      aui var3 = var1.e(1.0F);
      auh var4 = null;

      for (double var5 = 256.0; var5 > 0.0 && var4 == null; var5 -= 96.0) {
         double var7 = Math.min(var5, 96.0);
         aui var9 = var3.b(var2.a * var7, var2.b * var7, var2.c * var7);
         var4 = var0.f.a(var3, var9, false, true, false);
         var3 = var9;
      }

      if (var4 != null && var4.a == auh.a.b && var4.a() != null) {
         cj var10 = var4.a();
         double var6 = groundBelow(var0, var10.n() + 0.5, var10.p() + 0.5, var1.t);
         return var6 < 0.0 ? 0.0F : (float)Math.max(0.0, var1.t - var6);
      } else {
         return 0.0F;
      }
   }

   private static double groundBelow(ave var0, double var1, double var3, double var5) {
      int var7 = ns.c(var1);
      int var8 = ns.c(var3);
      cj.a var9 = new cj.a();

      for (int var10 = ns.c(var5); var10 >= 0; var10--) {
         var9.c(var7, var10, var8);
         afh var11 = var0.f.p(var9).c();
         arm var12 = var11.t();
         if (var12 == arm.h) {
            return -1.0;
         }

         if (!var11.a(var0.f, var9) && var12 != arm.i) {
            return var10 + 1.0;
         }
      }

      return -1.0;
   }

   private static int damageColour(float var0, float var1, float var2) {
      float var3 = var0 / var2;
      return var1 >= var2 ? -5636096 : (var3 >= 0.7F ? -43691 : (var3 >= 0.5F ? -22016 : (var3 >= 0.3F ? -171 : -11141291)));
   }

   private static String oneDecimal(float var0) {
      float var1 = Math.round(var0 * 10.0F) / 10.0F;
      return var1 == (int)var1 ? String.valueOf((int)var1) : String.valueOf(var1);
   }

   private static int distanceColour(float var0) {
      float var1 = ns.a((var0 - 2.5F) / 17.5F, 0.0F, 1.0F);
      return -65536 | Math.round(255.0F * (1.0F - var1)) << 8;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      this.fade = Math.max(0.0F, Math.min(1.0F, this.fade + (this.visible && this.on() ? var5 : -var5) * 6.0F));
      if (!(this.fade <= 0.0F) && var2.h != null && var2.m == null && !var2.t.aA) {
         avn var6 = font();
         int[] var7 = this.previewSize(var6);
         float var8 = this.hudScale();
         int[] var9 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
         bfl.E();
         bfl.b(var9[0], var9[1], 0.0F);
         bfl.a(var8, var8, 1.0F);
         draw(var6, 0, 0, var7[0], this.damageText, this.damageColour, this.distanceText, this.distanceColour, this.fade);
         bfl.F();
      }
   }

   private static void draw(avn var0, int var1, int var2, int var3, String var4, int var5, String var6, int var7, float var8) {
      int var9 = Math.max(4, Math.round(var8 * 255.0F)) << 24;
      float var10 = var2;
      if (var4 != null) {
         float var11 = 9.0F;
         float var12 = var1 + (var3 - var11 - var0.a(var4)) / 2.0F;
         Draw.icon(S.d("V5L1UFiby+guX5sBZtKo7ktR", -1652456618), var12, var10 + (var0.a - 7) / 2.0F - 0.5F, 7.0F, var9 | var5 & 16777215);
         var0.a(var4, var12 + var11, var10, var9 | var5 & 16777215);
         var10 += var0.a + 2;
      }

      if (var6 != null) {
         var0.a(var6, var1 + (var3 - var0.a(var6)) / 2.0F, var10, var9 | var7 & 16777215);
      }
   }

   private static avn font() {
      return ave.A().k;
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.56);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(avn var1) {
      return new int[]{44, var1.a * 2 + 2};
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      draw(
         font(),
         var2,
         var3,
         44,
         S.d("13x9ipiwvvXQRAlKd+g0gD9mU+KXBw==", -695727769).equals(this.units.getString()) ? S.d("o5unabvp", -1592732187) : S.d("Gz0=", 876334139),
         -171,
         this.distance.getBoolean() ? S.d("sfENFxxS", 255470711) : null,
         distanceColour(10.0F),
         1.0F
      );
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
