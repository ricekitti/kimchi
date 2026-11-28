package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class Recovered_3i {
   private static final double PEARL_DRAG = 0.99;
   private static final double PEARL_GRAVITY = 0.03;
   private static final int PREDICT_MAX_TICKS = 200;
   private static final double THROWER_RADIUS = 3.0;
   private static final int TRACE_BACK_TICKS = 80;
   private final Recovered_2o config;
   private final Recovered_3q model;
   private final Map<String, LinkedList<double[]>> throwPoints = new HashMap<>();
   private final Set<Integer> answered = new HashSet<>();
   private final Set<Integer> seen = new HashSet<>();
   private final Set<Integer> teammatePearls = new HashSet<>();
   private final Set<Integer> ownPearls = new HashSet<>();
   private final Map<Integer, String> throwerName = new HashMap<>();
   private int targetId = -1;
   private Vec3 interceptPoint;
   private double ticksToIntercept = -1.0;
   private int agreement;
   private boolean hadTarget;
   private boolean targetFresh;
   private int launchDelay = 1;
   private int pearlsSeen;
   private String lastReject = S.d("xCI=", 1033744511);
   private final Map<Integer, String> cantReach = new HashMap<>();
   private static final int VELOCITY_WINDOW = 4;
   private final Map<Integer, LinkedList<double[]>> tracks = new HashMap<>();

   public void setLaunchDelay(int var1) {
      this.launchDelay = var1;
   }

   public Recovered_3i(Recovered_2o var1, Recovered_3q var2) {
      this.config = var1;
      this.model = var2;
   }

   public void reset() {
      this.answered.clear();
      this.seen.clear();
      this.teammatePearls.clear();
      this.ownPearls.clear();
      this.throwerName.clear();
      this.clearTarget();
      this.hadTarget = false;
      this.tracks.clear();
      this.throwPoints.clear();
   }

   public void clearTarget() {
      this.targetId = -1;
      this.interceptPoint = null;
      this.ticksToIntercept = -1.0;
      this.agreement = 0;
      this.targetFresh = false;
   }

   public int getTargetId() {
      return this.targetId;
   }

   public Vec3 getInterceptPoint() {
      return this.interceptPoint;
   }

   public double getTicksToIntercept() {
      return this.ticksToIntercept;
   }

   public boolean isStable() {
      return this.agreement >= 2 || this.agreement >= 1 && this.targetFresh;
   }

   public int getAgreement() {
      return this.agreement;
   }

   public int getPearlsSeen() {
      return this.pearlsSeen;
   }

   public String getLastReject() {
      return this.lastReject;
   }

   public Map<Integer, String> cantReach() {
      return this.cantReach;
   }

   public void markAnswered(int var1) {
      this.answered.add(var1);
   }

   public void tick(Vec3 var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.targetId != -1) {
         Entity var3 = var2.field_71441_e.func_73045_a(this.targetId);
         if (var3 == null || var3.field_70128_L) {
            this.clearTarget();
         }
      }

      this.recordThrowPoints(var2);
      Vec3 var27 = new Vec3(var2.field_71439_g.field_70165_t, var2.field_71439_g.field_70163_u, var2.field_71439_g.field_70161_v);
      this.pearlsSeen = 0;
      this.lastReject = S.d("sYQ=", -1651001596);
      this.cantReach.clear();
      HashSet var4 = new HashSet();
      int var5 = -1;
      Vec3 var6 = null;
      double var7 = Double.MAX_VALUE;
      double var9 = Double.MAX_VALUE;
      boolean var11 = false;

      for (Object var13 : var2.field_71441_e.field_72996_f) {
         Entity var14 = (Entity)var13;
         if (var14 instanceof EntityEnderPearl) {
            this.pearlsSeen++;
            Integer var15 = var14.func_145782_y();
            var4.add(var15);
            if (this.seen.add(var15)) {
               this.identifyThrower(var2, var15, var14);
            }

            boolean var16 = this.ownPearls.contains(var15) || var14.field_70173_aa <= 4 && var2.field_71439_g.func_70068_e(var14) < 9.0;
            if (var16 && !this.config.self()) {
               this.lastReject = S.d("MQ6Wqga3Eboq9WmKZD3JtlQyL3oRPjNd", 41359973);
            } else if (this.config.ignoreTeammates() && this.teammatePearls.contains(var15)) {
               this.lastReject = S.d("ARJPyRoOZZEVTmUAhCFuV+xaEtQ=", -1445942481) + this.throwerName.get(var15);
            } else if (this.answered.contains(var15)) {
               this.lastReject = S.d("rQZc1O/nqR/J6fDbB2zYPvgMt2f6kG9MPikYNQGbaXM=", 2122924273);
            } else {
               double[] var17 = this.velocityOf(var14, var15);
               double var18 = var17[0] * var17[0] + var17[1] * var17[1] + var17[2] * var17[2];
               if (var18 < 4.0E-4) {
                  this.lastReject = S.d("bNkQ1tZQYcvyDtu4+tZEFTGvh734vovzMWk=", 696391389);
               } else {
                  Object[] var20 = this.predictIntercept(var14, var17, var1);
                  if (var20 == null) {
                     this.lastReject = S.d("8vWIeOJcTX6uTf52syipSzqVpica8A==", -358862849);
                     LinkedList var28 = this.tracks.get(var15);
                     if (!var16 && var28 != null && var28.size() >= 2 && this.predictLanding(var14, var17) != null) {
                        this.cantReach.put(var15, this.throwerName.get(var15));
                     }
                  } else {
                     Object[] var21 = this.predictLanding(var14, var17);
                     double var22;
                     if (var16) {
                        if (var21 != null) {
                           this.lastReject = S.d("IeQMgOLfoCKy7ig1QzPqClKxHUxThtUskU8Igozpxg72rdcECOuWfqBRpNoILA==", 1491100833);
                           continue;
                        }

                        var22 = new Vec3(var14.field_70165_t, var14.field_70163_u, var14.field_70161_v).func_72438_d(var27);
                     } else {
                        if (var21 == null) {
                           this.lastReject = S.d("yGxofg8uksGHffWeGp3ZqF0PCXUwnVmWa6ltA3OKtFzlNQvd4PE=", -1198300827);
                           continue;
                        }

                        Vec3 var24 = (Vec3)var21[0];
                        var22 = var24.func_72438_d(var27);
                        if (this.config.ignoreTeammates() && !this.throwerName.containsKey(var15) && this.nearTeammate(var2, var24, 4.0)) {
                           this.lastReject = S.d("cHiPG1c0FZ5/NQ+16tMV0GkpsFXy3OxCHqe3AblULzmAH0Cx/D4=", -1693567689);
                           continue;
                        }
                     }

                     double var29 = (Double)var20[1];
                     if (var29 < var7 || var29 == var7 && var22 < var9) {
                        var5 = var14.func_145782_y();
                        var6 = (Vec3)var20[0];
                        var7 = var29;
                        var9 = var22;
                        LinkedList var26 = this.tracks.get(var15);
                        var11 = var14.field_70173_aa <= 2 && var26 != null && var26.size() < 2;
                     }
                  }
               }
            }
         }
      }

      this.tracks.keySet().retainAll(var4);
      if (var5 == -1) {
         this.clearTarget();
         this.hadTarget = false;
      } else {
         if (var5 != this.targetId) {
            this.targetId = var5;
            this.agreement = 0;
         }

         this.agreement = this.hadTarget && Math.abs(var7 - this.ticksToIntercept) <= 2.0 ? this.agreement + 1 : 1;
         this.interceptPoint = var6;
         this.ticksToIntercept = var7;
         this.targetFresh = var11;
         this.hadTarget = true;
      }
   }

   private double[] velocityOf(Entity var1, Integer var2) {
      LinkedList var3 = this.tracks.get(var2);
      if (var3 == null) {
         var3 = new LinkedList();
         this.tracks.put(var2, var3);
      }

      var3.addLast(new double[]{var1.field_70165_t, var1.field_70163_u, var1.field_70161_v});

      while (var3.size() > 4) {
         var3.removeFirst();
      }

      if (var3.size() < 2) {
         return new double[]{var1.field_70159_w, var1.field_70181_x, var1.field_70179_y};
      }

      double[] var4 = (double[])var3.getFirst();
      double[] var5 = (double[])var3.getLast();
      int var6 = var3.size() - 1;
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 1.0;

      for (int var13 = 0; var13 < var6; var13++) {
         var9 += var7;
         var7 += var11;
         var11 *= 0.99;
      }

      double[] var19 = new double[3];

      for (int var14 = 0; var14 < 3; var14++) {
         double var15 = var14 == 1 ? 0.03 : 0.0;
         double var17 = (var5[var14] - var4[var14] + var15 * var9) / var7;
         var19[var14] = var11 * var17 - var15 * var7;
      }

      return var19;
   }

   private Object[] predictLanding(Entity var1, double[] var2) {
      double var3 = var1.field_70165_t;
      double var5 = var1.field_70163_u;
      double var7 = var1.field_70161_v;
      double var9 = var2[0];
      double var11 = var2[1];
      double var13 = var2[2];

      for (int var15 = 1; var15 <= 200; var15++) {
         Vec3 var16 = this.traceStep(var3, var5, var7, var9, var11, var13);
         if (var16 != null) {
            return new Object[]{var16, var15};
         }

         var3 += var9;
         var5 += var11;
         var7 += var13;
         var9 *= 0.99;
         var13 *= 0.99;
         var11 = var11 * 0.99 - 0.03;
         if (var5 < 0.0) {
            return null;
         }
      }

      return null;
   }

   private Object[] predictIntercept(Entity var1, double[] var2, Vec3 var3) {
      double var4 = var1.field_70165_t;
      double var6 = var1.field_70163_u;
      double var8 = var1.field_70161_v;
      double var10 = var2[0];
      double var12 = var2[1];
      double var14 = var2[2];
      Vec3 var16 = new Vec3(var4, var6, var8);
      double var17 = -(this.model.leadFlightTicksToExact(var3, var16) + this.launchDelay);

      for (int var19 = 1; var19 <= 200; var19++) {
         Vec3 var20 = this.traceStep(var4, var6, var8, var10, var12, var14);
         boolean var21 = var20 != null;
         if (var21) {
            var4 = var20.field_72450_a;
            var6 = var20.field_72448_b;
            var8 = var20.field_72449_c;
         } else {
            var4 += var10;
            var6 += var12;
            var8 += var14;
         }

         if (var6 < 0.0) {
            return null;
         }

         Vec3 var22 = new Vec3(var4, var6, var8);
         double var23 = var19 - (this.model.leadFlightTicksToExact(var3, var22) + this.launchDelay);
         if (var23 >= 0.0) {
            double var25 = var23 - var17;
            double var27 = var25 <= 1.0E-9 ? 1.0 : -var17 / var25;
            var27 = var27 < 0.0 ? 0.0 : (var27 > 1.0 ? 1.0 : var27);
            return new Object[]{between(var16, var22, var27), var19 - 1 + var27};
         }

         if (var21) {
            return null;
         }

         var16 = var22;
         var17 = var23;
         var10 *= 0.99;
         var14 *= 0.99;
         var12 = var12 * 0.99 - 0.03;
      }

      return null;
   }

   private static Vec3 between(Vec3 var0, Vec3 var1, double var2) {
      return new Vec3(
         var0.field_72450_a + (var1.field_72450_a - var0.field_72450_a) * var2,
         var0.field_72448_b + (var1.field_72448_b - var0.field_72448_b) * var2,
         var0.field_72449_c + (var1.field_72449_c - var0.field_72449_c) * var2
      );
   }

   private Vec3 traceStep(double var1, double var3, double var5, double var7, double var9, double var11) {
      MovingObjectPosition var13 = Minecraft.func_71410_x()
         .field_71441_e
         .func_147447_a(new Vec3(var1, var3, var5), new Vec3(var1 + var7, var3 + var9, var5 + var11), false, true, false);
      return var13 == null ? null : var13.field_72307_f;
   }

   private void identifyThrower(Minecraft var1, Integer var2, Entity var3) {
      EntityPlayer var4 = null;
      double var5 = 9.0;

      for (Object var8 : var1.field_71441_e.field_73010_i) {
         EntityPlayer var9 = (EntityPlayer)var8;
         double var10 = var9.field_70165_t - var3.field_70165_t;
         double var12 = var9.field_70163_u + var9.func_70047_e() - 0.1 - var3.field_70163_u;
         double var14 = var9.field_70161_v - var3.field_70161_v;
         double var16 = var10 * var10 + var12 * var12 + var14 * var14;
         if (var16 < var5) {
            var5 = var16;
            var4 = var9;
         }
      }

      if (var4 == null) {
         var4 = this.traceBack(var1, var3);
      }

      if (var4 != null) {
         this.throwerName.put(var2, var4.func_70005_c_());
         if (var4 == var1.field_71439_g) {
            this.ownPearls.add(var2);
         } else if (this.isTeammate(var1, var4)) {
            this.teammatePearls.add(var2);
         }
      }
   }

   private EntityPlayer traceBack(Minecraft var1, Entity var2) {
      double var3 = var2.field_70165_t;
      double var5 = var2.field_70163_u;
      double var7 = var2.field_70161_v;
      double var9 = var2.field_70159_w;
      double var11 = var2.field_70181_x;
      double var13 = var2.field_70179_y;
      EntityPlayer var15 = null;
      double var16 = 9.0;

      for (int var18 = 1; var18 <= 80; var18++) {
         var9 /= 0.99;
         var13 /= 0.99;
         var11 = (var11 + 0.03) / 0.99;
         var3 -= var9;
         var5 -= var11;
         var7 -= var13;

         for (Object var20 : var1.field_71441_e.field_73010_i) {
            EntityPlayer var21 = (EntityPlayer)var20;
            LinkedList var22 = this.throwPoints.get(var21.func_70005_c_());
            if (var22 != null && var22.size() > var18) {
               double[] var23 = (double[])var22.get(var22.size() - 1 - var18);
               double var24 = var23[0] - var3;
               double var26 = var23[1] - var5;
               double var28 = var23[2] - var7;
               double var30 = var24 * var24 + var26 * var26 + var28 * var28;
               if (var30 < var16) {
                  var16 = var30;
                  var15 = var21;
               }
            }
         }
      }

      return var15;
   }

   private void recordThrowPoints(Minecraft var1) {
      HashSet var2 = new HashSet();

      for (Object var4 : var1.field_71441_e.field_73010_i) {
         EntityPlayer var5 = (EntityPlayer)var4;
         String var6 = var5.func_70005_c_();
         var2.add(var6);
         LinkedList var7 = this.throwPoints.get(var6);
         if (var7 == null) {
            var7 = new LinkedList();
            this.throwPoints.put(var6, var7);
         }

         var7.addLast(new double[]{var5.field_70165_t, var5.field_70163_u + var5.func_70047_e() - 0.1, var5.field_70161_v});

         while (var7.size() > 81) {
            var7.removeFirst();
         }
      }

      this.throwPoints.keySet().retainAll(var2);
   }

   public String getTargetThrower() {
      Integer var1 = this.targetId;
      String var2 = this.throwerName.get(var1);
      if (var2 == null) {
         return this.targetId == -1
            ? S.d("tl0=", 389516502)
            : S.d("xizh3w47tf37WPN+f/xooLeaLybm3Jjlwbn9+K5ULxOGBQpU8kGt9ju782w+FR7BsRXvYwp2KTwtOaeCtdqEOoyes8I=", -1910800669);
      }

      Minecraft var3 = Minecraft.func_71410_x();
      EntityPlayer var4 = null;

      for (Object var6 : var3.field_71441_e.field_73010_i) {
         EntityPlayer var7 = (EntityPlayer)var6;
         if (var2.equals(var7.func_70005_c_())) {
            var4 = var7;
            break;
         }
      }

      return var2
         + S.d("jO4EDgJwphVLJbcvPBw=", -1250428380)
         + this.teamLabel(var4)
         + S.d("b0hab0pu8Hc=", -602987848)
         + this.teamLabel(var3.field_71439_g)
         + S.d("FRb4Z/z+M1Y=", -1373125630)
         + (this.teammatePearls.contains(var1) ? S.d("homc1jp06ZO/1uKaxYXeMg==", 934661828) : S.d("frGlC5RPLIP+Bro/nCFgSvl2hAJzovTqAp/YOg==", -900347474));
   }

   private boolean nearTeammate(Minecraft var1, Vec3 var2, double var3) {
      for (Object var6 : var1.field_71441_e.field_73010_i) {
         EntityPlayer var7 = (EntityPlayer)var6;
         if (var7 != var1.field_71439_g
            && this.isTeammate(var1, var7)
            && var2.func_72438_d(new Vec3(var7.field_70165_t, var7.field_70163_u, var7.field_70161_v)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private boolean isTeammate(Minecraft var1, EntityPlayer var2) {
      try {
         Team var3 = Teams.ownTeam(var1);
         Team var4 = var2.func_96124_cp();
         if (var3 == null || var4 == null) {
            return false;
         }

         if (var3.func_142054_a(var4)) {
            return true;
         }

         String var5 = colourOf(var3);
         return var5 != null && var5.equals(colourOf(var4));
      } catch (Throwable var6) {
         return false;
      }
   }

   private static String colourOf(Team var0) {
      String var1;
      try {
         var1 = var0.func_142053_d("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("YdKaX6UOMoX24mQD0V+jXVRNPtz1UDmivt9UkH+2PVE=", 2134814586).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }

   private String teamLabel(EntityPlayer var1) {
      if (var1 == null) {
         return S.d("ny0=", -1085573075);
      }

      Team var2;
      try {
         var2 = var1.func_96124_cp();
      } catch (Throwable var4) {
         return S.d("Teo=", 1647980501);
      }

      if (var2 == null) {
         return S.d("AfHG+YLaXSc=", -221927425);
      }

      String var3 = colourOf(var2);
      return var2.func_96661_b() + (var3 == null ? "" : S.d("5YfWDQ==", 709109501) + var3);
   }
}
