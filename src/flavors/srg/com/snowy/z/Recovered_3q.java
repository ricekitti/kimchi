package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class Recovered_3q {
   private static final int MODEL_SIZE = 160;
   private static final int MAX_SAMPLES = 80;
   private final Recovered_2o config;
   private double[] modelDistances;
   private double[] measuredDistances;
   private boolean measured;
   private int measuredDelay;
   private int startedAt = -1;
   private int trackedId = -1;
   private boolean committed;
   private Vec3 eye;
   private float expectedYaw;
   private float expectedPitch;
   private final double[] samples = new double[80];
   private int sampleCount;
   private int firstSample = -1;
   private double spawnForward;
   private double spawnVertical;
   private boolean spawnKnown;
   private static final double[] HYPIXEL_TABLE = new double[]{
      0.4745589F,
      1.4919293F,
      2.499501F,
      3.5846527F,
      4.7115674F,
      5.9141083F,
      7.151688F,
      8.389602F,
      9.692027F,
      11.024412F,
      12.385109F,
      13.570044F,
      14.98345F,
      16.42119F,
      17.881922F,
      19.36468F,
      20.868172F,
      22.3916F,
      23.933908F,
      25.494116F,
      27.071175F,
      28.466436F,
      30.074974F,
      31.697947F,
      33.321163F,
      34.971348F,
      36.633987F,
      38.30849F,
      39.994305F,
      41.69068F,
      43.387127F,
      44.999027F,
      46.715313F,
      48.440857F,
      50.175037F,
      51.917496F,
      53.675304F,
      55.440224F,
      57.211884F,
      58.989967F,
      60.773994F,
      62.53703F,
      64.332436F,
      66.13292F,
      67.938515F,
      69.74886F,
      71.56354F,
      73.37837F,
      75.201454F,
      77.02822F,
      78.8586540222168,
      80.69275283813477,
      82.52997970581055,
      84.3673210144043,
      86.21078109741211,
      88.05691909790039,
      89.90317153930664,
      91.75460433959961,
      93.6085319519043,
      95.46472549438477,
      97.30514144897461,
      99.16565322875977,
      101.02810287475586,
      102.89238357543945,
      104.75847244262695,
      106.62624740600586,
      108.49547958374023,
      110.36481094360352,
      112.23567581176758,
      114.10806655883789,
      115.98311996459961,
      117.85941696166992,
      119.73686599731445,
      121.61527633666992,
      123.49379348754883
   };
   private static final int HYPIXEL_SPAWN_DELAY = 5;
   private static final double[] HYPIXEL_SPAWN_OFFSET = new double[]{0.0, 0.0};
   private final LinkedList<Integer> recentDelays = new LinkedList<>();

   public Recovered_3q(Recovered_2o var1) {
      this.config = var1;
   }

   public void reset() {
      this.modelDistances = null;
      this.measuredDistances = null;
      this.measured = false;
      this.measuredDelay = 0;
      this.spawnForward = 0.0;
      this.spawnVertical = 0.0;
      this.spawnKnown = false;
      this.resetSampling();
   }

   public void resetSampling() {
      this.startedAt = -1;
      this.trackedId = -1;
      this.committed = false;
      this.eye = null;
      this.sampleCount = 0;
      this.firstSample = -1;
   }

   public void restore() {
      this.resetSampling();
      String var1 = currentServer();
      double[] var2 = this.config.measuredTable();
      double[] var3 = this.config.measuredSpawnOffset();
      int var4 = this.config.measuredDelay();
      if (var1.isEmpty() || !var1.equals(this.config.measuredServer()) || var2.length < 5) {
         if (!isHypixel(var1)) {
            this.measured = false;
            this.measuredDistances = null;
            return;
         }

         var2 = (double[])HYPIXEL_TABLE.clone();
         var3 = (double[])HYPIXEL_SPAWN_OFFSET.clone();
         var4 = 5;
      }

      smoothCorrections(var2);
      this.measuredDistances = var2;
      this.measuredDelay = var4;
      this.measured = true;
      if (var3.length == 2) {
         this.spawnForward = var3[0];
         this.spawnVertical = var3[1];
         this.spawnKnown = true;
      }
   }

   private static boolean isHypixel(String var0) {
      return var0.toLowerCase().contains(S.d("QWh3e3VJycRzM2+Hr4c=", -81225427));
   }

   private static String currentServer() {
      Minecraft var0 = Minecraft.func_71410_x();
      ServerData var1 = var0.func_147104_D();
      if (var1 != null && var1.field_78845_b != null) {
         return var1.field_78845_b;
      } else {
         return var0.func_71356_B() ? S.d("0s7cgKxoA3N7PvlVRyeORbDgHfN6sFHA", 1039092331) : "";
      }
   }

   public boolean isMeasured() {
      return this.measured;
   }

   public int getSpawnDelay() {
      return this.measuredDelay;
   }

   public Vec3 launchOrigin(Vec3 var1) {
      return var1.func_72441_c(0.0, this.spawnVertical, 0.0);
   }

   public double launchDistance(Vec3 var1, Vec3 var2) {
      return Math.max(0.0, this.launchOrigin(var1).func_72438_d(var2) - this.spawnForward);
   }

   public int flightTicksTo(Vec3 var1, Vec3 var2) {
      return this.flightTicks(this.launchDistance(var1, var2));
   }

   public double flightTicksToExact(Vec3 var1, Vec3 var2) {
      return this.flightTicksExact(this.launchDistance(var1, var2));
   }

   public double leadFlightTicksExact(double var1) {
      double var3 = this.flightTicksExact(var1);
      double var5 = this.config.leadScale();
      if (var5 <= 0.0) {
         return var3;
      }

      double var7 = this.delayPart();
      return var7 + (var3 - var7) * (1.0 + var5);
   }

   public double leadFlightTicksToExact(Vec3 var1, Vec3 var2) {
      return this.leadFlightTicksExact(this.launchDistance(var1, var2));
   }

   private double delayPart() {
      return this.measured && this.measuredDistances != null && this.measuredDistances.length >= 5 ? this.measuredDelay : 0.0;
   }

   public void beginMeasuring(int var1, Vec3 var2, float var3, float var4) {
      this.startedAt = var1;
      this.trackedId = -1;
      this.committed = false;
      this.eye = var2;
      this.expectedYaw = var3;
      this.expectedPitch = var4;
      this.sampleCount = 0;
      this.firstSample = -1;

      for (int var5 = 0; var5 < this.samples.length; var5++) {
         this.samples[var5] = -1.0;
      }
   }

   public int flightTicks(double var1) {
      return Math.max(1, (int)Math.round(this.flightTicksExact(var1)));
   }

   public double flightTicksExact(double var1) {
      if (this.measured && this.measuredDistances != null && this.measuredDistances.length >= 5) {
         if (var1 <= this.measuredDistances[0]) {
            return this.measuredDelay;
         }

         for (int var4 = 1; var4 < this.measuredDistances.length; var4++) {
            if (this.measuredDistances[var4] >= var1) {
               return var4 - 1 + fractionInto(this.measuredDistances[var4 - 1], this.measuredDistances[var4], var1) + this.measuredDelay;
            }
         }

         return this.extrapolate(var1) + this.measuredDelay;
      } else {
         if (this.modelDistances == null) {
            this.modelDistances = this.buildModel();
         }

         if (var1 <= this.modelDistances[0]) {
            return 0.0;
         }

         for (int var3 = 1; var3 < this.modelDistances.length; var3++) {
            if (this.modelDistances[var3] >= var1) {
               return var3 - 1 + fractionInto(this.modelDistances[var3 - 1], this.modelDistances[var3], var1);
            }
         }

         return this.modelDistances.length - 1;
      }
   }

   private static double fractionInto(double var0, double var2, double var4) {
      double var6 = var2 - var0;
      return var6 <= 1.0E-6 ? 0.0 : (var4 - var0) / var6;
   }

   private static void smoothCorrections(double[] var0) {
      for (int var1 = 2; var1 < var0.length - 1; var1++) {
         double var2 = var0[var1 - 1] - var0[var1 - 2];
         double var4 = var0[var1] - var0[var1 - 1];
         double var6 = var0[var1 + 1] - var0[var1];
         if (!(var2 <= 0.001) && !(var4 <= var2 * 1.6)) {
            double var8 = var4 - (var2 + var6) / 2.0;
            if (!(var8 <= 0.0)) {
               for (int var10 = var1; var10 < var0.length; var10++) {
                  var0[var10] -= var8;
               }
            }
         }
      }
   }

   private double extrapolate(double var1) {
      int var3 = this.measuredDistances.length - 1;
      double var4 = this.measuredDistances[var3 - 2] - this.measuredDistances[var3 - 3];
      double var6 = this.measuredDistances[var3 - 1] - this.measuredDistances[var3 - 2];
      double var8 = this.measuredDistances[var3] - this.measuredDistances[var3 - 1];
      double var10 = -1.0;
      double var12 = 0.0;
      if (var6 > var4 + 1.0E-4 && var8 > var6 + 1.0E-4) {
         double var14 = (var8 - var6) / (var6 - var4);
         if (var14 > 0.5 && var14 < 1.0) {
            var10 = var14;
            var12 = var6 / var10 - var4;
         }
      }

      if (var10 < 0.0) {
         double var20 = (var4 + var6 + var8) / 3.0;
         return var20 <= 1.0E-6 ? var3 : var3 + (var1 - this.measuredDistances[var3]) / var20;
      }

      double var19 = this.measuredDistances[var3];
      double var16 = var8;

      int var18;
      for (var18 = var3; var18 < 400; var18++) {
         var16 = (var16 + var12) * var10;
         if (var19 + var16 >= var1) {
            return var18 + (var16 <= 1.0E-6 ? 0.0 : (var1 - var19) / var16);
         }

         var19 += var16;
      }

      return var18;
   }

   private double[] buildModel() {
      double[] var1 = new double[160];
      double var2 = 0.0;
      double var4 = this.config.fireballAccel();
      double var6 = this.config.fireballDrag();

      for (int var8 = 1; var8 < var1.length; var8++) {
         var1[var8] = var1[var8 - 1] + var2;
         var2 = (var2 + var4) * var6;
      }

      return var1;
   }

   public void sample(int var1) {
      if (this.startedAt >= 0 && this.eye != null) {
         int var2 = var1 - this.startedAt;
         if (var2 >= 0) {
            if (var2 >= this.samples.length) {
               this.finish();
            } else {
               Minecraft var3 = Minecraft.func_71410_x();
               EntityFireball var4 = this.locate(var3);
               if (var4 == null) {
                  if (this.firstSample >= 0) {
                     this.finish();
                  }
               } else {
                  Vec3 var5 = new Vec3(var4.field_70165_t, var4.field_70163_u + 0.5, var4.field_70161_v);
                  double var6 = var5.func_72438_d(this.eye);
                  if (!this.spawnKnown && var2 <= 2) {
                     double var8 = var4.field_70165_t - this.eye.field_72450_a;
                     double var10 = var4.field_70161_v - this.eye.field_72449_c;
                     this.spawnForward = Math.sqrt(var8 * var8 + var10 * var10);
                     this.spawnVertical = var4.field_70163_u - this.eye.field_72448_b;
                     this.spawnKnown = true;
                  }

                  if (var6 > 1.2) {
                     double var16 = var5.field_72450_a - this.eye.field_72450_a;
                     double var17 = var5.field_72448_b - this.eye.field_72448_b;
                     double var12 = var5.field_72449_c - this.eye.field_72449_c;
                     float var14 = (float)Math.toDegrees(Math.atan2(var12, var16)) - 90.0F;
                     float var15 = (float)Math.toDegrees(-Math.atan2(var17, Math.sqrt(var16 * var16 + var12 * var12)));
                     if (Math.abs(MathHelper.func_76142_g(var14 - this.expectedYaw)) > 8.0F || Math.abs(this.expectedPitch - var15) > 12.0F) {
                        this.resetSampling();
                        return;
                     }
                  }

                  this.samples[var2] = var6;
                  if (this.firstSample < 0) {
                     this.firstSample = var2;
                  }

                  if (var2 + 1 > this.sampleCount) {
                     this.sampleCount = var2 + 1;
                  }

                  if (var2 == this.firstSample + 4) {
                     this.noteDelay(this.firstSample);
                  }

                  if (this.firstSample >= 0 && var2 >= this.firstSample + 4) {
                     this.commit(false);
                  }
               }
            }
         }
      }
   }

   private void noteDelay(int var1) {
      this.recentDelays.addLast(var1);

      while (this.recentDelays.size() > 5) {
         this.recentDelays.removeFirst();
      }

      ArrayList var2 = new ArrayList<>(this.recentDelays);
      Collections.sort(var2);
      int var3 = (Integer)var2.get(var2.size() / 2);
      if (var3 != this.measuredDelay && this.measured && this.measuredDistances != null) {
         this.measuredDelay = var3;
         this.config.storeMeasurement(this.measuredDistances, this.measuredDelay, new double[]{this.spawnForward, this.spawnVertical}, currentServer());
      }
   }

   private EntityFireball locate(Minecraft var1) {
      if (this.trackedId == -1) {
         for (Object var3 : var1.field_71441_e.field_72996_f) {
            Entity var4 = (Entity)var3;
            if (var4 instanceof EntityFireball && var4.field_70173_aa <= 6) {
               this.trackedId = var4.func_145782_y();
               return (EntityFireball)var4;
            }
         }

         return null;
      } else {
         Entity var2 = var1.field_71441_e.func_73045_a(this.trackedId);
         return var2 instanceof EntityFireball && !var2.field_70128_L ? (EntityFireball)var2 : null;
      }
   }

   private void finish() {
      this.commit(true);
      this.resetSampling();
   }

   private void commit(boolean var1) {
      int var2 = this.sampleCount - this.firstSample;
      double[] var3 = new double[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.samples[this.firstSample + var4];
         if (var3[var4] < 0.0 || var4 > 0 && var3[var4] < var3[var4 - 1] - 0.01) {
            return;
         }
      }

      if (!(var3[var2 - 1] <= 0.4)) {
         if (!this.measured || this.measuredDistances == null || var2 >= this.measuredDistances.length) {
            smoothCorrections(var3);
            this.measuredDistances = var3;
            this.measuredDelay = this.firstSample;
            this.measured = true;
            if (var1 || !this.committed) {
               this.committed = true;
               this.config.storeMeasurement(var3, this.firstSample, new double[]{this.spawnForward, this.spawnVertical}, currentServer());
            }
         }
      }
   }
}
