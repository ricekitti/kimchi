package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

final class Recovered_34 {
   private static final double AIR_PUSH_FROM = 11.0;
   private static final double REACH = 3.0;
   private static final int LAST_HIT_TICKS = 40;
   private static Recovered_34 instance;
   private final Property reduceTicks;
   private final Property whileBlocking;
   private final Property hardReset;
   private final Property forceReduce;
   private final Property autoSprint;
   private boolean resetPending;
   private double resetSpeed;
   private boolean jumpHeld;
   private boolean forwardHeld;
   private long forwardUntil;
   private int ticks = -1;
   private int attackedTick = Integer.MIN_VALUE;
   private int lastHitId = -1;
   private int lastHitTick = Integer.MIN_VALUE;
   private boolean attacking;

   Recovered_34(Configuration var1, String var2) {
      Claims.register(this, 55, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return false;
         }
      });
      instance = this;
      this.reduceTicks = var1.get(
         var2,
         S.d("PXWm+PZk4wGgs6qjPgdGAqmiPjQY/z7G", -366102010),
         3,
         S.d("Uz3cAeUqXPDDvCfJCPDEdCKvQhjlGaUNj/vYsokaSw5YeIqxyRuYYEw+guUwXJbseSDvGxrl3X15gLLkZ+TWPVgIu0Di2DxR7bvenQ7b0H4=", -1897327394),
         0,
         5
      );
      var1.getCategory(var2).remove(S.d("Yv4kmbxdrqiurfcy11lOXQ==", -613207145));
      this.forceReduce = var1.get(
         var2,
         S.d("ei0Q3nv3eXFP5FNDSTRtCNPYDv6gA2Rl", -1761867346),
         false,
         S.d(
            "bN6Zrrj9sV8tA9h1wcM6ptg214CQz302NLzi/RoiN1hlVPKK9hOukextiHc062n0bIvrE2iFCMFUM7aLlM8334S+wbsmk8NOQRQzlG3ZCnf+59bmW8SOSpTR+nupsi2z1QHGBjHLpl4O4Yq1T113o3e17c08kFngjfD1YIRsy5Q0PwpPhj0ZVHsU",
            -2124341601
         )
      );
      this.whileBlocking = var1.get(
         var2,
         S.d("E6110N/AT4a23Tt8wPxkBpiwtVyVzVUp9ofjpUiurbYHhEXl", -1979378527),
         false,
         S.d("tQhrOMMlhqk9Gl4Lrb4N7X/OhR58KMACo1mSIiztkCoo9RfF4q55AQFlv0zGNgpmUdI=", -969361839)
      );
      this.hardReset = var1.get(
         var2,
         S.d("Oq1ex8t/ab7TARZ7sZQqQsk1FqQ=", 1252318173),
         false,
         S.d("8EaSW7z6eD8w6Eh8fyidgnKL7ZxmY/E52AR+KD1tNU8UECaMKke9gs//DmvR/+gznyBORk0EBDsDXEO556ShRyAgUI2CRKl+lEesCBDWNsJetWOoau8=", -2005457086)
      );
      this.autoSprint = var1.get(
         var2,
         S.d("7EHPtGFM6HoFDIjQ93uHKZOvwG61Ug==", 1943150361),
         true,
         S.d(
            "97Q1xIAMsXC0+D+rqi8fREqkPVjpWFYKFJajPyPkfNH8c5QBIcfvmR7sG+onZ5ff0KLP/HDdFhciu2a+wHjCyrxo9f1fs+inaGbRAg2dioixkMg6YaZh6kHmhYZ7O8pGwwKprL4CbdXBhMLB1Hw5rVhLuIJqz5qNZGIODr0PkYRZX5hsk6Lrq6DXE57sMYRbNLVYt+53Pk3VdQ==",
            1440155037
         )
      );
   }

   Property hardResetProp() {
      return this.hardReset;
   }

   Property forceReduceProp() {
      return this.forceReduce;
   }

   Property autoSprintProp() {
      return this.autoSprint;
   }

   Property reduceTicksProp() {
      return this.reduceTicks;
   }

   Property whileBlockingProp() {
      return this.whileBlocking;
   }

   static boolean isAttacking() {
      Recovered_34 var0 = instance;
      return var0 != null && var0.attacking;
   }

   void closeWindow() {
      this.ticks = -1;
   }

   void reset() {
      this.ticks = -1;
      this.resetPending = false;
      this.releaseKeys(true);
   }

   void onVelocity(hm var1) {
      if (var1.c() > 0 && this.reduceTicks.getInt(3) != 0) {
         this.ticks = 0;
      }

      if (this.hardReset.getBoolean()) {
         this.armJumpReset(var1);
      }
   }

   void armJumpReset(hm var1) {
      double var2 = var1.b() / 8000.0;
      double var4 = var1.d() / 8000.0;
      this.resetPending = true;
      this.resetSpeed = Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void hardResetNow(ave var1) {
      this.jumpResetNow(var1, true);
   }

   void jumpResetNow(ave var1, boolean var2) {
      if (this.resetPending) {
         this.resetPending = false;
         bew var3 = var1.h;
         if (!var3.at() && !var3.a(pe.j) && !var3.a(pe.u) && !var3.a(pe.v)) {
            avb.a(var1.t.ac.i(), true);
            this.jumpHeld = true;
            if (var2) {
               double var4 = Math.max(0.0, Math.min(1.0, (this.resetSpeed - 0.45) / 0.3));
               long var6 = 180L + Math.round(180.0 * var4);
               this.forwardUntil = Math.max(this.forwardUntil, System.currentTimeMillis() + var6);
               if (!physicallyDown(var1.t.Y)) {
                  avb.a(var1.t.Y.i(), true);
                  this.forwardHeld = true;
               }
            }
         }
      }
   }

   void releaseKeys(boolean var1) {
      ave var2 = ave.A();
      this.resetPending = false;
      if (var2.t != null) {
         if (this.jumpHeld) {
            this.jumpHeld = false;
            if (!physicallyDown(var2.t.ac)) {
               avb.a(var2.t.ac.i(), false);
            }
         }

         if (this.forwardHeld && (var1 || System.currentTimeMillis() >= this.forwardUntil)) {
            this.forwardHeld = false;
            if (!physicallyDown(var2.t.Y)) {
               avb.a(var2.t.Y.i(), false);
            }
         }
      }
   }

   private static boolean physicallyDown(avb var0) {
      int var1 = var0.i();
      return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : var1 > 0 && Keyboard.isKeyDown(var1);
   }

   void onPacketSend(ff<?> var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var3 != null && var2.f != null && Recovered_2f.isAttack(var1)) {
         this.attackedTick = var3.W;
         pk var4 = ((in)var1).a(var2.f);
         if (var4 instanceof wn && var3.g(var4) < 11.0) {
            this.lastHitId = var4.F();
            this.lastHitTick = var3.W;
         }
      }
   }

   void onPreUpdate() {
      ave var1 = ave.A();
      bew var2 = var1.h;
      if (var2 != null && var1.f != null && !var2.I) {
         if (this.hardReset.getBoolean()) {
            this.hardResetNow(var1);
         }

         if (this.ticks >= 0 && this.ticks < this.reduceTicks.getInt(3) && var1.m == null) {
            this.ticks++;
            if (!Claims.blocked(this, Claims.Resource.ATTACK)) {
               if (!TickActions.busy()) {
                  if (!var2.bS() || this.whileBlocking.getBoolean() && var2.bW()) {
                     boolean var3 = var2.aw() && GameAccess.serverSprinting(var2);
                     if (!var3 && ack.a(var2) <= 0) {
                        if (this.autoSprint.getBoolean() && this.ticks < this.reduceTicks.getInt(3) && this.anyTarget(var1)) {
                           ServerSprint.prepareStart(var2);
                        }
                     } else {
                        wn var4 = this.forceReduce.getBoolean() ? farthestBeyond(var1, 11.0) : null;
                        if (var4 != null) {
                           this.hit(var1, var4);
                        } else {
                           auh var5 = var1.s;
                           if (var5 != null && var5.d instanceof wn && enemy(var1, (wn)var5.d)) {
                              this.hit(var1, (wn)var5.d);
                           } else {
                              wn var6 = null;
                              float[] var7 = null;
                              pk var8 = var2.W - this.lastHitTick <= 40 ? var1.f.a(this.lastHitId) : null;
                              if (var8 instanceof wn && enemy(var1, (wn)var8)) {
                                 var7 = lookInReach(var1, (wn)var8);
                                 var6 = var7 != null ? (wn)var8 : null;
                              }

                              if (var6 == null) {
                                 double var9 = Double.MAX_VALUE;

                                 for (wn var12 : var1.f.j) {
                                    if (enemy(var1, var12)) {
                                       double var13 = var2.h(var12);
                                       if (!(var13 >= var9)) {
                                          float[] var15 = lookInReach(var1, var12);
                                          if (var15 != null) {
                                             var9 = var13;
                                             var6 = var12;
                                             var7 = var15;
                                          }
                                       }
                                    }
                                 }
                              }

                              if (var6 != null && RotationManager.get().aim(this, 55, var7[0], var7[1], true)) {
                                 this.hit(var1, var6);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private boolean anyTarget(ave var1) {
      if (this.forceReduce.getBoolean() && farthestBeyond(var1, 11.0) != null) {
         return true;
      }

      auh var2 = var1.s;
      if (var2 != null && var2.d instanceof wn && enemy(var1, (wn)var2.d)) {
         return true;
      }

      for (wn var4 : var1.f.j) {
         if (enemy(var1, var4) && lookInReach(var1, var4) != null) {
            return true;
         }
      }

      return false;
   }

   private void hit(ave var1, wn var2) {
      bew var3 = var1.h;
      if (var1.c != null) {
         this.attacking = true;

         try {
            var3.bw();
            var1.c.a(var3, var2);
         } finally {
            this.attacking = false;
         }

         this.attackedTick = var3.W;
      }
   }

   private static float[] lookInReach(ave var0, wn var1) {
      bew var2 = var0.h;
      aui var3 = var2.e(1.0F);
      double var4 = var1.ao();
      aug var6 = var1.aR().b(var4, var4, var4).d(0.05, 0.05, 0.05);
      aui var7 = new aui(Math.max(var6.a, Math.min(var3.a, var6.d)), Math.max(var6.b, Math.min(var3.b, var6.e)), Math.max(var6.c, Math.min(var3.c, var6.f)));
      if (var3.f(var7) > 3.0) {
         return null;
      }

      if (var0.f.a(var3, var7, false, true, false) != null) {
         return null;
      }

      double var8 = var7.a - var3.a;
      double var10 = var7.b - var3.b;
      double var12 = var7.c - var3.c;
      float var14 = (float)Math.toDegrees(Math.atan2(var12, var8)) - 90.0F;
      float var15 = (float)(-Math.toDegrees(Math.atan2(var10, Math.hypot(var8, var12))));
      return new float[]{var14, var15};
   }

   private static boolean enemy(ave var0, wn var1) {
      return alive(var0, var1) && !Teams.isTeammate(var0, var1);
   }

   private static wn farthestBeyond(ave var0, double var1) {
      wn var3 = null;
      double var4 = -1.0;

      for (wn var7 : var0.f.j) {
         if (alive(var0, var7)) {
            double var8 = var0.h.g(var7);
            if (var8 >= var1 && var8 > var4) {
               var3 = var7;
               var4 = var8;
            }
         }
      }

      return var3;
   }

   private static boolean alive(ave var0, wn var1) {
      return var1 != var0.h && !var1.I && var1.ax <= 0 && var1.bn() > 0.0F && !Bots.isBot(var0, var1);
   }
}
