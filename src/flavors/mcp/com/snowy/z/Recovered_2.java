package com.snowy.z;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public final class Recovered_2 {
   private static final int MAX_SAMPLES = 24;
   private static final int VELOCITY = 0;
   private static final int ACCELERATION = 1;
   private static final int AVERAGE = 2;
   private static final int AIRBORNE = 3;
   private static final int STANDING = 4;
   private static final int SWAYING = 5;
   private static final int MODELS = 6;
   private static final double[] HORIZONS = new double[]{1.0, 5.0, 10.0, 20.0};
   private static final double AIR_DRAG = 0.91;
   private static final double AIR_STEER = 0.026;
   private static final double GRAVITY = 0.08;
   private static final double FALL_DRAG = 0.98;
   private final Map<Integer, Recovered_2.Track> tracks = new HashMap<>();

   private static boolean hopping(Recovered_2.Track var0, double var1) {
      int var3 = 0;

      for (double var5 : var0.jumps) {
         if (var1 - var5 <= 40.0) {
            var3++;
         }
      }

      return var3 >= 2;
   }

   static double now() {
      return System.nanoTime() / 5.0E7;
   }

   void clear() {
      this.tracks.clear();
   }

   public void forget(int var1) {
      this.tracks.remove(var1);
   }

   public void knocked(int var1, double var2, double var4, double var6) {
      Recovered_2.Track var8 = this.tracks.get(var1);
      if (var8 != null) {
         var8.kvx = var2;
         var8.kvy = var4;
         var8.kvz = var6;
         var8.knockedAt = now();
      }
   }

   public void update(EntityPlayer var1) {
      int var2 = var1.getEntityId();
      Recovered_2.Track var3 = this.tracks.get(var2);
      if (var3 == null) {
         var3 = new Recovered_2.Track();
         this.tracks.put(var2, var3);
      }

      double var4 = var1.serverPosX / 32.0;
      double var6 = var1.serverPosY / 32.0;
      double var8 = var1.serverPosZ / 32.0;
      Recovered_2.Sample var10 = var3.samples.peekLast();
      if (var10 == null || var10.x != var4 || var10.y != var6 || var10.z != var8 || var10.onGround != var1.onGround) {
         double var11 = now();
         if (var10 != null) {
            double var13 = (var4 - var10.x) * (var4 - var10.x) + (var6 - var10.y) * (var6 - var10.y) + (var8 - var10.z) * (var8 - var10.z);
            if (var13 > 9.0 * Math.max(1.0, var11 - var10.time) * Math.max(1.0, var11 - var10.time)) {
               var3.samples.clear();
               var3.guesses.clear();
            }
         }

         Recovered_2.Sample var16 = new Recovered_2.Sample(var4, var6, var8, var11, var1.onGround);
         score(var3, var16);
         if (var10 != null && var10.onGround && !var16.onGround && var16.y > var10.y) {
            var3.jumps.addLast(var11);

            while (var3.jumps.size() > 6) {
               var3.jumps.removeFirst();
            }
         }

         var3.samples.addLast(var16);

         while (var3.samples.size() > 24) {
            var3.samples.removeFirst();
         }

         if (var3.samples.size() >= 2) {
            for (int var14 = 0; var14 < 6; var14++) {
               for (int var15 = 0; var15 < HORIZONS.length; var15++) {
                  var3.guesses.add(new Recovered_2.Guess(var11 + HORIZONS[var15], var14, var15, simulate(var3, var14, HORIZONS[var15], null, null)));
               }
            }
         }
      }
   }

   private static void score(Recovered_2.Track var0, Recovered_2.Sample var1) {
      Iterator var2 = var0.guesses.iterator();

      while (var2.hasNext()) {
         Recovered_2.Guess var3 = (Recovered_2.Guess)var2.next();
         if (!(var3.due > var1.time + 0.5)) {
            var2.remove();
            if (!(var3.due < var1.time - 1.5)) {
               double var4 = (var3.x - var1.x) * (var3.x - var1.x) + (var3.z - var1.z) * (var3.z - var1.z);
               double var6 = (var3.y - var1.y) * (var3.y - var1.y);
               var4 = Math.min(var4, 16.0);
               var6 = Math.min(var6, 16.0);
               int var8 = var3.model;
               int var9 = var3.horizon;
               if (var0.scored[var8][var9] == 0) {
                  var0.sideways[var8][var9] = var4;
                  var0.upDown[var8][var9] = var6;
               } else {
                  var0.sideways[var8][var9] = var0.sideways[var8][var9] * 0.85 + var4 * 0.15;
                  var0.upDown[var8][var9] = var0.upDown[var8][var9] * 0.85 + var6 * 0.15;
               }

               var0.scored[var8][var9]++;
            }
         }
      }
   }

   public Recovered_2.Prediction predict(EntityPlayer var1, World var2, double var3) {
      Recovered_2.Track var5 = this.tracks.get(var1.getEntityId());
      if (var5 != null && !var5.samples.isEmpty()) {
         Recovered_2.Sample var6 = var5.samples.peekLast();
         double var7 = Math.max(0.0, Math.min(20.0, now() - var6.time));
         double var9 = Math.max(0.0, Math.min(80.0, var3 + var7));
         boolean var11 = var5.samples.size() < 2 || var7 >= 4.0 && var6.onGround || stillLately(var5);
         int var12 = var11 ? 4 : best(var5, var9);
         double[] var13;
         if (!var11 && var9 >= 4.0 && var5.samples.size() >= 12 && strafing(var5)) {
            var12 = 5;
            double[] var14 = simulate(var5, var6.onGround ? 4 : 3, var9, var1, var2);
            double[] var15 = sway(var5.samples.toArray(new Recovered_2.Sample[0]), var9, var14[1]);
            var13 = new double[]{var15[0], var14[1], var15[2]};
         } else {
            var13 = simulate(var5, var12, var9, var1, var2);
         }

         double[] var31 = spread(var5, var12, var9);
         double var32 = Math.max(0.03, var31[0]);
         double var17 = Math.max(0.03, var31[1]);
         double var19 = var1.width * 0.5 + 0.3;
         double var21 = var1.height * 0.5 + 0.3;
         double var23 = 1.0 - Math.exp(-(var19 * var19) / (2.0 * var32 * var32));
         double var25 = erf(var21 / (var17 * Math.sqrt(2.0)));
         double var27 = Math.min(1.0, 0.4 + 0.12 * (var5.samples.size() - 1));
         double var29 = Math.max(0.01, Math.min(0.99, var23 * var25 * var27));
         return new Recovered_2.Prediction(var13[0], var13[1], var13[2], var29, !var6.onGround || recentlyLaunched(var5, var6));
      } else {
         return null;
      }
   }

   private static int best(Recovered_2.Track var0, double var1) {
      int var3 = 0;
      double var4 = Double.MAX_VALUE;

      for (int var6 = 0; var6 < 6; var6++) {
         if (var6 != 4) {
            double[] var7 = spread(var0, var6, var1);
            if (!(var7[2] < 3.0)) {
               double var8 = var7[0] * var7[0] + 0.5 * var7[1] * var7[1];
               if (var8 < var4) {
                  var4 = var8;
                  var3 = var6;
               }
            }
         }
      }

      return var4 == Double.MAX_VALUE && !var0.samples.peekLast().onGround ? 3 : var3;
   }

   private static double[] spread(Recovered_2.Track var0, int var1, double var2) {
      int var4 = -1;
      int var5 = -1;

      for (int var6 = 0; var6 < HORIZONS.length; var6++) {
         if (var0.scored[var1][var6] >= 3) {
            if (HORIZONS[var6] <= var2) {
               var4 = var6;
            }

            if (HORIZONS[var6] >= var2 && var5 < 0) {
               var5 = var6;
            }
         }
      }

      if (var4 < 0 && var5 < 0) {
         return new double[]{0.15 + 0.035 * var2, 0.1 + 0.03 * var2, 0.0};
      } else if (var4 < 0) {
         double var19 = Math.sqrt(var0.sideways[var1][var5]) * var2 / HORIZONS[var5];
         double var20 = Math.sqrt(var0.upDown[var1][var5]) * var2 / HORIZONS[var5];
         return new double[]{var19, var20, var0.scored[var1][var5]};
      } else if (var5 < 0) {
         double var16 = Math.max(1.0, var2 / HORIZONS[var4]);
         return new double[]{Math.sqrt(var0.sideways[var1][var4]) * var16, Math.sqrt(var0.upDown[var1][var4]) * var16, var0.scored[var1][var4]};
      } else {
         double var18 = Math.sqrt(var0.sideways[var1][var4]);
         double var8 = Math.sqrt(var0.upDown[var1][var4]);
         double var10 = Math.sqrt(var0.sideways[var1][var5]);
         double var12 = Math.sqrt(var0.upDown[var1][var5]);
         double var14 = HORIZONS[var5] == HORIZONS[var4] ? 0.0 : (var2 - HORIZONS[var4]) / (HORIZONS[var5] - HORIZONS[var4]);
         return new double[]{var18 + (var10 - var18) * var14, var8 + (var12 - var8) * var14, Math.min(var0.scored[var1][var4], var0.scored[var1][var5])};
      }
   }

   private static boolean stillLately(Recovered_2.Track var0) {
      Recovered_2.Sample[] var1 = var0.samples.toArray(new Recovered_2.Sample[0]);
      int var2 = var1.length;
      if (var2 < 3) {
         return false;
      }

      double var3 = Math.abs(var1[var2 - 1].x - var1[var2 - 3].x)
         + Math.abs(var1[var2 - 1].z - var1[var2 - 3].z)
         + Math.abs(var1[var2 - 1].y - var1[var2 - 3].y);
      return var3 < 0.03 && var1[var2 - 1].onGround;
   }

   private static boolean recentlyLaunched(Recovered_2.Track var0, Recovered_2.Sample var1) {
      return !Double.isNaN(var0.knockedAt) && now() - var0.knockedAt <= 20.0;
   }

   private static double[] simulate(Recovered_2.Track var0, int var1, double var2, EntityPlayer var4, World var5) {
      Recovered_2.Sample[] var6 = var0.samples.toArray(new Recovered_2.Sample[0]);
      int var7 = var6.length;
      Recovered_2.Sample var8 = var6[var7 - 1];
      double var9 = var8.x;
      double var11 = var8.y;
      double var13 = var8.z;
      if (var1 != 4 && var7 >= 2) {
         Recovered_2.Sample var15 = var6[var7 - 2];
         double var16 = Math.max(0.5, var8.time - var15.time);
         double var18 = (var8.x - var15.x) / var16;
         double var20 = (var8.y - var15.y) / var16;
         double var22 = (var8.z - var15.z) / var16;
         boolean var24 = !var8.onGround;
         if (var24) {
            var20 = (var20 - 0.08) * 0.98;
         }

         if (!Double.isNaN(var0.knockedAt) && var0.knockedAt > var15.time && now() - var0.knockedAt <= 20.0) {
            var18 = var0.kvx;
            var20 = var0.kvy;
            var22 = var0.kvz;

            for (double var25 = var0.knockedAt; var25 + 1.0 <= var8.time; var25++) {
               var18 *= 0.91;
               var22 *= 0.91;
               var20 = (var20 - 0.08) * 0.98;
            }

            var24 = true;
         }

         double var44 = 0.0;
         double var27 = 0.0;
         if (var1 == 2 && !var24) {
            Recovered_2.Sample var45 = var6[Math.max(0, var7 - 6)];
            double var48 = Math.max(0.5, var8.time - var45.time);
            var18 = (var8.x - var45.x) / var48;
            var22 = (var8.z - var45.z) / var48;
         } else if (var1 == 1 && var7 >= 3 && !var24) {
            Recovered_2.Sample var29 = var6[var7 - 3];
            double var30 = Math.max(0.5, var15.time - var29.time);
            double var32 = Math.max(0.05, (var16 + var30) * 0.5);
            var44 = clamp((var18 - (var15.x - var29.x) / var30) / var32, -0.12, 0.12);
            var27 = clamp((var22 - (var15.z - var29.z) / var30) / var32, -0.12, 0.12);
         } else if (var1 == 3) {
            var24 = true;
         } else if (var1 == 5 && var7 >= 12) {
            return sway(var6, var2, var11);
         }

         if (!var24) {
            double var46 = Math.sqrt(var18 * var18 + var22 * var22);
            if (var46 > 0.5) {
               var18 *= 0.5 / var46;
               var22 *= 0.5 / var46;
            }

            var20 = 0.0;
         }

         boolean var47 = hopping(var0, var8.time);
         if (!var24 && var47 && (var1 == 0 || var1 == 2)) {
            var24 = true;
            var20 = 0.42;
         }

         double var49 = var2;

         while (var49 > 1.0E-6) {
            double var50 = Math.min(1.0, var49);
            var49 -= var50;
            double var34 = var9 + var18 * var50;
            double var36 = var13 + var22 * var50;
            if (var5 != null && var4 != null && !clear(var5, var4, var34, var11, var36)) {
               var34 = var9;
               var36 = var13;
               var18 = 0.0;
               var22 = 0.0;
            }

            var9 = var34;
            var13 = var36;
            if (var24) {
               double var38 = var11 + var20 * var50;
               if (var5 != null && var4 != null && !clear(var5, var4, var9, var38, var13)) {
                  if (var20 < 0.0) {
                     double var51 = Math.sqrt(var18 * var18 + var22 * var22);
                     if (var47) {
                        var20 = 0.42;
                        if (var51 > 0.05 && var51 < 0.32) {
                           var18 *= 0.32 / var51;
                           var22 *= 0.32 / var51;
                        }
                        continue;
                     }

                     var24 = false;
                     if (var51 > 0.2806) {
                        var18 *= 0.2806 / var51;
                        var22 *= 0.2806 / var51;
                     }
                  }

                  var20 = 0.0;
               } else {
                  var11 = var38;
                  var20 = (var20 - 0.08 * var50) * Math.pow(0.98, var50);
                  double var40 = Math.sqrt(var18 * var18 + var22 * var22);
                  double var42 = Math.pow(0.91, var50);
                  var18 *= var42;
                  var22 *= var42;
                  if (var40 > 0.05) {
                     var18 += var18 / var40 * 0.026 * var50;
                     var22 += var22 / var40 * 0.026 * var50;
                  }
               }
            } else {
               if (var1 == 1) {
                  var18 = clamp(var18 + var44 * var50, -0.5, 0.5);
                  var22 = clamp(var22 + var27 * var50, -0.5, 0.5);
               }

               if (var5 != null && var4 != null && clear(var5, var4, var9, var11 - 0.5, var13)) {
                  var24 = true;
                  var20 = 0.0;
               }
            }
         }

         return new double[]{var9, var11, var13};
      } else {
         return new double[]{var9, var11, var13};
      }
   }

   private static double[] sway(Recovered_2.Sample[] var0, double var1, double var3) {
      int var5 = var0.length;
      double var6 = 0.0;
      double var8 = 0.0;
      double var10 = 0.0;

      for (Recovered_2.Sample var15 : var0) {
         var6 += var15.time;
         var8 += var15.x;
         var10 += var15.z;
      }

      var6 /= var5;
      var8 /= var5;
      var10 /= var5;
      double var29 = 0.0;
      double var30 = 0.0;
      double var16 = 0.0;

      for (Recovered_2.Sample var21 : var0) {
         double var22 = var21.time - var6;
         var29 += var22 * var22;
         var30 += var22 * (var21.x - var8);
         var16 += var22 * (var21.z - var10);
      }

      double var31 = var29 > 1.0E-6 ? var30 / var29 : 0.0;
      double var32 = var29 > 1.0E-6 ? var16 / var29 : 0.0;
      double var33 = Math.sqrt(var31 * var31 + var32 * var32);
      if (var33 > 0.3) {
         var31 *= 0.3 / var33;
         var32 *= 0.3 / var33;
      }

      double var24 = var0[var5 - 1].time + var1 - var6;
      return new double[]{var8 + var31 * var24, var3, var10 + var32 * var24};
   }

   private static boolean strafing(Recovered_2.Track var0) {
      Recovered_2.Sample[] var1 = var0.samples.toArray(new Recovered_2.Sample[0]);
      int var2 = 0;
      double var3 = 0.0;
      double var5 = 0.0;

      for (int var7 = 2; var7 < var1.length; var7++) {
         double var8 = var1[var7].x - var1[var7 - 2].x;
         double var10 = var1[var7].z - var1[var7 - 2].z;
         double var12 = Math.sqrt(var8 * var8 + var10 * var10);
         if (!(var12 < 0.1)) {
            var8 /= var12;
            var10 /= var12;
            if (var3 == 0.0 && var5 == 0.0) {
               var3 = var8;
               var5 = var10;
            } else if (var8 * var3 + var10 * var5 < -0.5) {
               var2++;
               var3 = var8;
               var5 = var10;
            }
         }
      }

      return var2 >= 2;
   }

   private static boolean clear(World var0, EntityPlayer var1, double var2, double var4, double var6) {
      double var8 = var1.width * 0.5;
      AxisAlignedBB var10 = new AxisAlignedBB(var2 - var8, var4, var6 - var8, var2 + var8, var4 + var1.height, var6 + var8);
      return var0.getCollidingBoundingBoxes(var1, var10).isEmpty();
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static double erf(double var0) {
      double var2 = var0 < 0.0 ? -1.0 : 1.0;
      var0 = Math.abs(var0);
      double var4 = 1.0 / (1.0 + 0.3275911 * var0);
      double var6 = 1.0
         - ((((1.061405429 * var4 - 1.453152027) * var4 + 1.421413741) * var4 - 0.284496736) * var4 + 0.254829592) * var4 * Math.exp(-var0 * var0);
      return var2 * var6;
   }

   private static final class Guess {
      final double due;
      final int model;
      final int horizon;
      final double x;
      final double y;
      final double z;

      Guess(double var1, int var3, int var4, double[] var5) {
         this.due = var1;
         this.model = var3;
         this.horizon = var4;
         this.x = var5[0];
         this.y = var5[1];
         this.z = var5[2];
      }
   }

   public static final class Prediction {
      public final double x;
      public final double y;
      public final double z;
      public final double confidence;
      public final boolean airborne;

      Prediction(double var1, double var3, double var5, double var7, boolean var9) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.confidence = var7;
         this.airborne = var9;
      }
   }

   private static final class Sample {
      final double x;
      final double y;
      final double z;
      final double time;
      final boolean onGround;

      Sample(double var1, double var3, double var5, double var7, boolean var9) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.time = var7;
         this.onGround = var9;
      }
   }

   private static final class Track {
      final ArrayDeque<Recovered_2.Sample> samples = new ArrayDeque<>();
      final List<Recovered_2.Guess> guesses = new ArrayList<>();
      final double[][] sideways = new double[6][Recovered_2.HORIZONS.length];
      final double[][] upDown = new double[6][Recovered_2.HORIZONS.length];
      final int[][] scored = new int[6][Recovered_2.HORIZONS.length];
      double kvx;
      double kvy;
      double kvz;
      double knockedAt = Double.NaN;
      final ArrayDeque<Double> jumps = new ArrayDeque<>();

      private Track() {
      }
   }
}
