package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import org.lwjgl.input.Mouse;

public final class Recovered_2r {
   public static final String CAT = S.d("YENlydFxJDxwVE9ivfDnVZ46", -571463498);
   public static final String MANUAL = S.d("5uzmTdsWJKh99mGV", -1155488599);
   public static final String AUTOMATIC = S.d("pbqLN0DRzCgiCPiyiIhO2JQi", -966484862);
   private static final String[] MODES = new String[]{S.d("0LHKbO7B6/X1pIFf", 1890635519), S.d("0SE5kmd7J7FdBlO/D4XOQO8s", 1466915088)};
   private static final double SWITCH_MARGIN = 1.25;
   private static final double HOOK_SPEED = 0.6000000000000001;
   private static final double HOOK_DRAG = 0.92;
   private static final double HOOK_GRAVITY = 0.03;
   private static final int CAST_TIMEOUT = 12;
   private final Property enabled;
   private final Property mode;
   private final Property fov;
   private final Property minRange;
   private final Property maxRange;
   private final Property turnSpeed;
   private final Property cooldown;
   private final Property autoSwitch;
   private final Property notWhileLeft;
   private final Property opponentLooking;
   private final Property ignoreTeammates;
   private wn target;
   private float aimYaw;
   private float aimPitch;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private int aimedStreak;
   private double latencyMillis;
   private int tick;
   private int castedTick = -1000;
   private int cooldownUntil;
   private int previousSlot = -1;
   private boolean castOut;

   public Recovered_2r(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_2r.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("Vai5V7h3ytVf1u7yxK2n0gOW", -1856171691),
         S.d("wp4L50wXFcA2KnstIgo=", 947450424),
         false,
         S.d(
            "vz/SgN/fQEMdVCsKVyUqMZUGNG0sqapM3aKioElahhP25AFs9nWaNT/ThkkiCRNRZwyqg360LNpC+8DNGWEbfV2bGPJetOQXQganQS9n+gy7hyhSisnEgJfLKxKU4a8PutrlFYQv79YWqe+KNMge5GD9pYxRIpqofD6GZpZfX8xfyedyiOg5Gw==",
            -1289586015
         )
      );
      this.mode = var1.get(
         S.d("o4/TQd26RBBL5qJssP+r5BtA", -2089699488),
         S.d("2EsYLIxmoVPKbubJBcmO2g==", -269846580),
         S.d("7lGefSfOepAXLTRJ", -1134713692),
         S.d(
            "SpLS9PHB01QNsWUNPy6uTai4e+nzcAe6TcR4wXjwT2zgSmfjbUYh4wELE/2FJumsq/g4o8hGUhbPMWfgcT1sPfUc9amn+XFf6hQU7ju0apHI4tjYgbll+VxcJbYr2veDIS739wv2m9MOCb6/4Ei6fDliegYBDKqZPsrm8y+l0Hv+2ZmCzkocuxWY5xqdWg9X0gVI7BnYAho5PiCFgvn0/kWr5M7Hr+PJ35LoymEj+VRetw==",
            -1484248593
         ),
         MODES
      );
      this.fov = var1.get(
         S.d("HvveE+UYcRqB9OPrb5aDFbsq", 1811857793),
         S.d("iv0jJSa8", -228717954),
         60,
         S.d(
            "khdKeR6obk2txVy9oxrs6Ax35JbeymVgj+W4yhCyWLSlj2I05GNEnYKInUxcEgsPvW7WSpRRiG/V2aHEYnj559J0Bc43EQOfRQlKlmRJnedfirOifLRKFGN4UMDSavFGiw9A7ljD+fwzXL1E3tsUEausEy6AkeBYEDg2s0fDwN5qMpvWU5p+SUfeSbPzk/tGjnJZUNF0MWnHnr5l1pmzRqpUuEtjxeElkguPZIZ1",
            -287233588
         ),
         1,
         360
      );
      this.minRange = var1.get(
         S.d("/FQZdofNHKT4Kv4FDJGs/enc", -704717208),
         S.d("0R4BJ/5ESP+5e9ei5htFZh82Kx/ZvYccbNU=", -468563773),
         2.0,
         S.d(
            "umQJws/L5eqfMFeDEwkZJr3F9oRhEDV5BVOt5Y1HIVo36esLaJY0mo6JQD3umXWTHqdUonQJwWtnBlsw+lEERKrl1HSQ4s7fqtvGamkOT63Tmzq5K8fKogZBB4do7myxh+OcILp/aCzd1LPPXO8hmvQmZNs=",
            -171131098
         ),
         1.0,
         10.0
      );
      this.maxRange = var1.get(
         S.d("iCJYj4f73DceJnnyzRWngqJ3", -276644266),
         S.d("l6L1+rPwN84KT3PVb02x8xh152iTj2MbtfE=", 386546257),
         5.0,
         S.d(
            "FuXXD+cavu8C8selA2U3ccOvkuga0W3q/8RVCXygKp8UbJgxFlb/8+kwwqtIuuPrhGpwj6U4ZZ3bRFKVOFLZIp/x3DcDfSknDKaicqCzeppekml2vdK2bvm5rFErnD6OoKjW2Rtl1lgEgI2NYBHqjRbxQa/dQgU6AerCv39xrGC54P2mkiCwxHf8",
            -1880218075
         ),
         1.0,
         12.0
      );
      this.turnSpeed = var1.get(
         S.d("oFXcViuuHRZZpR3J/sfua/pb", 1039686845),
         S.d("npEp2H3vXBWNL4vii1PMRfhE9rs=", -1134700787),
         55,
         S.d("6CFV6L7UaoUhO8NYNgrd9H0PYIeFzmlqH9gR+ncfV2XZekjzZQF7jhJWoZ6tJMXL", 1943276583),
         20,
         100
      );
      this.cooldown = var1.get(
         S.d("XJbMXECGKFwAk6u9PfeF+wZ2", 600884029),
         S.d("fyzKo/63bBk1iG0Uq0JBUQ==", 970779387),
         0.5,
         S.d("dW8PWluHIm2p6RLmvWx7v+DHBfoM6aF+7O0qe5iBQii2b1umVcOt+DSfShc8dmuMyqlAHGZ+Sl7kWQSD3vxT2iT+A+vaqIEOXTkydHM6nzo=", -1170000868),
         0.05,
         1.5
      );
      this.autoSwitch = var1.get(
         S.d("HOY70FUOUolKaR5uYP7jQ+nd", 1812607935),
         S.d("zeyI3dyZi6whUI9RvLIlPHjWcVz+Cw==", -193068397),
         true,
         S.d(
            "DZlikGf7aE5iDA8Q+iVZew7h3QhWi+h3ovwQMiGWmosSkF4ikA6AboVBX3aA0diH9+TB7blhHa1U2Ayz67kD05SZ0zZWI7yhl3FFw6AlZIuH0vlAKr8CAbCE78O/eHMzoDVauyrXub+jTOzNeZlMDlaN3/1q4b3MCD64s9gr",
            338105885
         )
      );
      this.notWhileLeft = var1.get(
         S.d("fOFSCSTD1jDcBP+y1zoh2BCp", -2056031367),
         S.d("ifA2vyAA3JNbFrYmu4luEUunpic9A4WeKbafXhOpWzUfeoNOJrlvKA==", 265500078),
         true,
         S.d(
            "0+LU/y3399D7KY871HloB9aEFPStZiGdBxGmhCB36dQQfOksFpbjIPU/wHeEwwwJPrY32kt3cfPTjsXEHhVlBcegervrv4xfwvSKWuMcks4/X3LJEWmUcoxZx9I55pDb8hXGl68SiPn4h3OA0nA=",
            1493031211
         )
      );
      this.opponentLooking = var1.get(
         S.d("wHCyZeP9y9F+iJPy0vCXETxZ", 2076609257),
         S.d("U0gZZWpNQHhjD2fBmdJC/F0GOz/DGWzv5pq7KqzbuGE=", 575395486),
         false,
         S.d(
            "rkP5JVfsEUE7JJLjedWepz4TzbA5std/3qluZEjlOqodJdtbPL4vvlXT6rf5GwXxJDxLdSx142gm8m3Gl7y4TivmwL2om4ect0rFetKWy72jrHpF/4OVmYBiS8Q7qazSsX09gzdhL+hv2D7/9JcPtaFoA10A8hWWrHg=",
            1290674410
         )
      );
      this.ignoreTeammates = var1.get(
         S.d("XiVtpUlu9ua4DXX5k6nkMNCa", 347237731),
         S.d("VeyLSnhKPgibOjMMyL2BP7iiE4gVXz/gfBUCopIsbzY=", -226783506),
         true,
         S.d("2/XzcZ8+mzSCvvdiLBmeTY/svICeYEEYQPJVYhCZXeKlRTJh0PDB49AP", -49467522)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property minRangeProp() {
      return this.minRange;
   }

   public Property maxRangeProp() {
      return this.maxRange;
   }

   public Property turnSpeedProp() {
      return this.turnSpeed;
   }

   public Property cooldownProp() {
      return this.cooldown;
   }

   public Property autoSwitchProp() {
      return this.autoSwitch;
   }

   public Property notWhileLeftProp() {
      return this.notWhileLeft;
   }

   public Property opponentLookingProp() {
      return this.opponentLooking;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   private boolean automatic() {
      return S.d("+97QXqm/WCzMuNJd5IwhBP8g", -1741116751).equals(this.mode.getString());
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         bew var3 = var2.h;
         if (this.enabled.getBoolean() && var3 != null && var2.f != null && !var3.I) {
            this.tick++;
            this.updateLatency(var2);
            boolean var4 = var2.m == null && var2.w && !Claims.blocked(this, Claims.Resource.LOOK) && !Recovered_2g.isFrozen();
            boolean var5 = holdingRod(var3) || this.automatic() && this.autoSwitch.getBoolean() && rodSlot(var3) >= 0;
            if (var4 && var5) {
               this.target = this.pickTarget(var2, this.target);
               if (this.target == null) {
                  this.aimedStreak = 0;
                  this.easeBack(var3);
                  if (this.castOut || this.previousSlot != -1) {
                     this.reelAndRestore(var2, var3);
                  }
               } else {
                  float[] var6 = this.aimAt(var2, var3, this.target);
                  this.aimYaw = var6[0];
                  this.aimPitch = var6[1];
                  this.easeToward(var3, this.aimYaw, this.aimPitch);
                  boolean var7 = Math.abs(ns.g(this.easedYaw - this.aimYaw)) < 2.0F
                     && Math.abs(this.easedPitch - this.aimPitch) < 2.0F
                     && RotationManager.get().sentBy(this);
                  this.aimedStreak = var7 ? this.aimedStreak + 1 : 0;
                  if (this.automatic()) {
                     this.runAutomatic(var2, var3);
                  }
               }
            } else {
               this.target = null;
               this.easeBack(var3);
               if (this.castOut || this.previousSlot != -1) {
                  this.reelAndRestore(var2, var3);
               }
            }
         } else {
            this.reset(var2);
         }
      }
   }

   private void runAutomatic(ave var1, bew var2) {
      ur var3 = var2.bG;
      if (var3 != null && !var3.I) {
         this.castOut = true;
         if (this.hookDone(var1, var2, var3)) {
            this.reelAndRestore(var1, var2);
         }
      } else if (this.castOut) {
         this.reelAndRestore(var1, var2);
      } else {
         double var4 = var2.g(this.target);
         boolean var6 = var4 >= this.minRange.getDouble(2.0) && var4 <= this.maxRange.getDouble(5.0);
         boolean var7 = this.notWhileLeft.getBoolean() && Mouse.isButtonDown(0);
         if (this.tick >= this.cooldownUntil
            && var6
            && !var7
            && this.aimedStreak >= 2
            && (!this.opponentLooking.getBoolean() || facingUs(var2, this.target))
            && this.reaches(var1, var2)) {
            if (this.autoSwitch.getBoolean() && !holdingRod(var2)) {
               int var8 = rodSlot(var2);
               if (var8 < 0) {
                  return;
               }

               if (this.previousSlot == -1) {
                  this.previousSlot = var2.bi.c;
               }

               setSlot(var1, var8);
            }

            if (holdingRod(var2)) {
               this.use(var1, var2);
               this.castedTick = this.tick;
               this.castOut = true;
            }
         }
      }
   }

   private boolean hookDone(ave var1, bew var2, ur var3) {
      if (var3.c == this.target) {
         return true;
      }

      aug var4 = this.target.aR().b(0.35, 0.35, 0.35);
      if (var4.a(new aui(var3.s, var3.t, var3.u))) {
         return true;
      }

      int var5 = this.tick - this.castedTick;
      return var5 > 12 + (int)Math.ceil(this.latencyMillis / 50.0);
   }

   private void reelAndRestore(ave var1, bew var2) {
      if (var2.bG != null && holdingRod(var2)) {
         this.use(var1, var2);
      }

      if (this.autoSwitch.getBoolean() && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.castOut = false;
      this.cooldownUntil = this.tick + Math.max(1, (int)Math.round(this.cooldown.getDouble(0.5) * 20.0));
   }

   private void use(ave var1, bew var2) {
      var1.c.a(var2, var1.f, var2.bA());
   }

   private void reset(ave var1) {
      this.target = null;
      this.aimedStreak = 0;
      this.easing = false;
      if (this.castOut || this.previousSlot != -1) {
         if (var1.h != null && this.autoSwitch.getBoolean() && this.previousSlot != -1 && this.previousSlot <= 8) {
            var1.h.bi.c = this.previousSlot;
         }

         this.previousSlot = -1;
         this.castOut = false;
      }
   }

   private wn pickTarget(ave var1, wn var2) {
      double var3 = this.fov.getInt(60) >= 360 ? 180.0 : this.fov.getInt(60) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      wn var8 = null;
      double var9 = var3;

      for (wn var12 : var1.f.j) {
         if (this.valid(var1, var12, var3)) {
            double var13 = crosshairAngle(var1, var12);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }
      }

      return var5 && var8 != var2 && !(var9 + 1.25 < var6) ? var2 : var8;
   }

   private boolean valid(ave var1, wn var2, double var3) {
      if (var2 == null || var2 == var1.h || var2.I || var2.ax != 0 || var2.bn() <= 0.0F || var1.f.a(var2.F()) != var2 || Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.maxRange.getDouble(5.0) + 1.0;
      return var1.h.h(var2) <= var5 * var5 && var1.h.t(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(ave var0, wn var1) {
      double var2 = var1.s - var0.h.s;
      double var4 = var1.u - var0.h.u;
      double var6 = var1.t + var1.aS() * 0.7 - (var0.h.t + var0.h.aS());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.h.y, var0.h.z, var8, var9);
   }

   private static boolean facingUs(bew var0, wn var1) {
      double var2 = var0.s - var1.s;
      double var4 = var0.u - var1.u;
      float var6 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      return Math.abs(ns.g(var1.y - var6)) <= 80.0F;
   }

   private float[] aimAt(ave var1, bew var2, wn var3) {
      double var4 = this.latencyMillis / 50.0 + 1.0;
      double var6 = var3.s + (var3.s - var3.p) * var4;
      double var8 = var3.t + (var3.t - var3.q) * var4 + var3.K * 0.55;
      double var10 = var3.u + (var3.u - var3.r) * var4;
      aui var12 = var2.e(1.0F);
      double var13 = var6 - var12.a;
      double var15 = var8 - var12.b;
      double var17 = var10 - var12.c;
      float var19 = (float)Math.toDegrees(Math.atan2(var17, var13)) - 90.0F;
      float var20 = (float)(-Math.toDegrees(Math.atan2(var15, Math.sqrt(var13 * var13 + var17 * var17))));
      return new float[]{var19, ns.a(var20, -90.0F, 90.0F)};
   }

   private boolean reaches(ave var1, bew var2) {
      float var3 = RotationManager.get().getSentYaw();
      float var4 = RotationManager.get().getSentPitch();
      double var5 = Math.toRadians(var3);
      double var7 = Math.toRadians(var4);
      double var9 = -Math.sin(var5) * Math.cos(var7) * 0.6000000000000001;
      double var11 = -Math.sin(var7) * 0.6000000000000001;
      double var13 = Math.cos(var5) * Math.cos(var7) * 0.6000000000000001;
      aui var15 = var2.e(1.0F);
      double var16 = var15.a;
      double var18 = var15.b;
      double var20 = var15.c;
      aug var22 = this.target.aR().b(0.35, 0.35, 0.35);
      double var23 = (this.maxRange.getDouble(5.0) + 0.5) * (this.maxRange.getDouble(5.0) + 0.5);

      for (int var25 = 0; var25 < 20; var25++) {
         aui var26 = new aui(var16, var18, var20);
         aui var27 = new aui(var16 + var9, var18 + var11, var20 + var13);
         if (var22.a(var26, var27) != null || var22.a(var26)) {
            return true;
         }

         auh var28 = var1.f.a(var26, var27, false, true, false);
         if (var28 != null) {
            return false;
         }

         var16 += var9;
         var18 += var11;
         var20 += var13;
         if (var2.e(var16, var18, var20) > var23) {
            return false;
         }

         var9 *= 0.92;
         var11 = var11 * 0.92 - 0.03;
         var13 *= 0.92;
      }

      return false;
   }

   private void easeToward(bew var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnSpeed.getInt(55) / 100.0F;
      this.easedYaw = this.easedYaw + step(ns.g(var2 - this.easedYaw), 55.0F, var4);
      this.easedPitch = ns.a(this.easedPitch + step(var3 - this.easedPitch, 25.0F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void easeBack(bew var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.y - this.easedYaw;
            float var3 = var1.z - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 55.0F, 0.5F);
               this.easedPitch = ns.a(this.easedPitch + step(var3, 25.0F, 0.5F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : ns.a(var0 * var2, -var1, var1);
   }

   private static boolean holdingRod(bew var0) {
      zx var1 = var0.bA();
      return var1 != null && var1.b() instanceof zq;
   }

   private static int rodSlot(bew var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         zx var2 = var0.bi.a[var1];
         if (var2 != null && var2.b() instanceof zq) {
            return var1;
         }
      }

      return -1;
   }

   private static void setSlot(ave var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.h.bi.c != var1) {
         var0.h.bi.c = var1;
         GameAccess.syncHeldItem(var0.c);
      }
   }

   private void updateLatency(ave var1) {
      bdc var2 = var1.u() == null ? null : var1.u().a(var1.h.aK());
      if (var2 != null && var2.c() >= 0) {
         double var3 = Math.min(1000.0, var2.c());
         this.latencyMillis = this.latencyMillis == 0.0 ? var3 : this.latencyMillis * 0.85 + var3 * 0.15;
      }
   }
}
