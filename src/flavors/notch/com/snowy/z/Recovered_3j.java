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
import org.lwjgl.opengl.GL11;

public final class Recovered_3j {
   public static final String CAT = S.d("t+F3Ube7xipuGAedyEhMFUgcVwjIS2F6Nj5DMoNbRCs=", 1779195782);
   private static final jy BEAM = new jy(S.d("u7mXvPbwD+nOUnVvcQR4fxkTLRTN0s3YbmwMuW9dhdUpxPr0JroVFrVYFx905Wnx4xKiJfh40KTIccOg87Q=", 400355813));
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
         S.d("f1WCLJcOYRDOVnEDIpuLfWK9qguMMBhITAync696SEM=", 1249660734),
         S.d("1UCIhqN280mG8xNkaug=", 1509538727),
         true,
         S.d(
            "8kcJqATIakp4Q00y586JsPcVUL7XBYjDlyRixcaNEnmsk1lTwNLJeLZkfnaZWOQcwXDfs0SDCjbss3ZxqAN95rdZdneZk4WC9ceY6tzeNOKYbl4weHONPDt9eVn1t/IEhHMwrFOL",
            1996022815
         )
      );
      this.maxY = var1.get(
         S.d("jeVUuj7+HtxWVZ942+4SoE+hE+4odN3nbovkGO1QLvU=", -1701553064),
         S.d("4Gjt2bEZkGW6Xw==", 79866358),
         50,
         S.d("G2U/LxoGDl6P5ZNSa2lnnnoq/knYByprJdWPCEBJF2cytiuPE3A33Wd1DENphof6YBE30zpwINhMlO+GAa6D3MgjPvx06XC2AwlH0wUE844/mg==", 1554002693),
         0,
         256
      );
      this.inVoidCheck = var1.get(
         S.d("rUC4HHX1Tt4cVfY+VBWsUS0yopjvES7KE3Tw2X8w55Y=", -1053322793),
         S.d("MZ/mVH9SaL8FfAtv7P3qW4YdAttAjU3EO4k=", -2002433670),
         true,
         S.d("620nU0kDMaURp8JgNbxtRFnFPQK8NM0Ts14eZqWPKXhziDFITh63nv2UzrtpZyjb/wPvz50H2OItiQ==", -1579794316)
      );
      this.useBuildLimit = var1.get(
         S.d("LjZwKKjHXcOwHeqqi7rK1iZIyHSOd6c8jg2R6T3RMOw=", -100219667),
         S.d("ogjpD2vvCXQH/6JlszQN1FJU9IzGRLzA3/hQ1+Jd", -1195074808),
         true,
         S.d("oR4Lit91qZlHFKzpXtAwO16gcm2jNXg7kV+yafM7jZkc1nmha1OhVzGELg19M/agdLYUMTnr/RFAJCEsArNv3Jbh9izRM8S56SaLHdZEuwxcD23c4rEaeg==", 1486074308)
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

   private static boolean spectating(wn var0) {
      return var0.v() || var0.bA.c && !var0.bA.d;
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

   private static boolean overVoid(ave var0, wn var1) {
      aug var2 = var1.aR();
      int var3 = ns.c(var2.a);
      int var4 = ns.c(var2.d);
      int var5 = ns.c(var2.c);
      int var6 = ns.c(var2.f);
      int var7 = Math.min(ns.c(var2.b) - 1, var0.f.U() - 1);

      for (int var8 = var3; var8 <= var4; var8++) {
         for (int var9 = var5; var9 <= var6; var9++) {
            int var10 = 0;

            for (int var11 = var7; var11 >= 0; var11--) {
               if (var0.f.p(new cj(var8, var11, var9)).c().t() != arm.a) {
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
         ave var2 = ave.A();
         if (this.enabled.getBoolean() && var2.f != null && var2.h != null && b.ownBedAlive() != null) {
            if (!spectating(var2.h)) {
               String var3 = Teams.ownColour(var2);
               if (var3 != null) {
                  this.teamColour = var3;
               }
            }

            int var17 = this.lowY();
            ArrayList var4 = new ArrayList();

            for (wn var6 : var2.f.j) {
               if (var6 != var2.h && !var6.I && this.onOurTeam(var2, var6) && !var6.v()) {
                  int var7 = var6.F();
                  var4.add(var7);
                  double[] var8 = this.history.get(var7);
                  if (var8 == null) {
                     var8 = new double[5];
                     this.history.put(var7, var8);
                  }

                  int var9 = this.seen.containsKey(var7) ? this.seen.get(var7) : 0;
                  var8[var9 % 5] = var6.t - var6.q;
                  this.seen.put(var7, var9 + 1);
                  if (var9 + 1 >= 5 && !(var6.t >= var17) && (!this.inVoidCheck.getBoolean() || overVoid(var2, var6))) {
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
         ave var2 = ave.A();
         if (var2.f != null) {
            biu var3 = var2.af();
            float var4 = var1.partialTicks;

            for (Integer var6 : this.lit) {
               pk var7 = var2.f.a(var6);
               if (var7 instanceof wn) {
                  double var8 = var7.P + (var7.s - var7.P) * var4;
                  double var10 = var7.Q + (var7.t - var7.Q) * var4;
                  double var12 = var7.R + (var7.u - var7.R) * var4;
                  int var14 = ns.c(var8);
                  int var15 = ns.c(var10);
                  int var16 = ns.c(var12);
                  int var17 = teamColour(var2, (wn)var7);
                  renderBeam(var14 - var3.h, var15 - var3.i, var16 - var3.j, Math.max(1, var2.f.U() - var15), var4, var17);
               }
            }
         }
      }
   }

   private boolean onOurTeam(ave var1, wn var2) {
      if (this.teamColour == null) {
         return !spectating(var1.h) && Teams.isTeammate(var1, var2);
      }

      auq var3 = var2.bO();
      return var3 != null && this.teamColour.equals(Teams.colourOf(var3));
   }

   private static int teamColour(ave var0, wn var1) {
      try {
         auq var2 = var1.bO();
         String var3 = var2 == null ? null : Teams.colourOf(var2);
         if (var3 != null) {
            return var0.k.b(var3.charAt(0));
         }
      } catch (Throwable var4) {
      }

      return 16777215;
   }

   private static void renderBeam(double var0, double var2, double var4, int var6, float var7, int var8) {
      ave var9 = ave.A();
      float var10 = (var8 >> 16 & 0xFF) / 255.0F;
      float var11 = (var8 >> 8 & 0xFF) / 255.0F;
      float var12 = (var8 & 0xFF) / 255.0F;
      boolean var13 = GlCache.lighting();
      boolean var14 = GlCache.cull();
      boolean var15 = GlCache.blend();
      boolean var16 = GL11.glIsEnabled(2912);
      bfx var17 = bfx.a();
      bfd var18 = var17.c();
      bfl.a(516, 0.1F);
      bfl.n();
      bfl.w();
      var9.P().a(BEAM);
      GL11.glTexParameterf(3553, 10242, 10497.0F);
      GL11.glTexParameterf(3553, 10243, 10497.0F);
      bfl.f();
      bfl.p();
      bfl.k();
      bfl.a(true);
      bfl.a(770, 1, 1, 0);
      double var19 = (float)var9.f.K() + var7;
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
      var18.a(7, bms.i);
      quad(var18, var0 + var27, var4 + var29, var0 + var31, var4 + var33, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var39, var4 + var41, var0 + var35, var4 + var37, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var31, var4 + var33, var0 + var39, var4 + var41, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var35, var4 + var37, var0 + var27, var4 + var29, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      var17.b();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.a(false);
      var45 = var6 + var43;
      var18.a(7, bms.i);
      quad(var18, var0 + 0.2, var4 + 0.2, var0 + 0.8, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.8, var0 + 0.2, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.2, var0 + 0.8, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.2, var4 + 0.8, var0 + 0.2, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      var17.b();
      bfl.a(true);
      bfl.a(770, 771, 1, 0);
      if (var13) {
         bfl.e();
      } else {
         bfl.f();
      }

      if (var14) {
         bfl.o();
      } else {
         bfl.p();
      }

      if (var15) {
         bfl.l();
      } else {
         bfl.k();
      }

      if (var16) {
         bfl.m();
      } else {
         bfl.n();
      }
   }

   private static void quad(
      bfd var0,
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
      var0.b(var1, var11, var3).a(1.0, var15).a(var17, var18, var19, var20).d();
      var0.b(var1, var9, var3).a(1.0, var13).a(var17, var18, var19, var20).d();
      var0.b(var5, var9, var7).a(0.0, var13).a(var17, var18, var19, var20).d();
      var0.b(var5, var11, var7).a(0.0, var15).a(var17, var18, var19, var20).d();
   }
}
