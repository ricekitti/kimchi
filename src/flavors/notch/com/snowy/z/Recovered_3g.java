package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

public final class Recovered_3g {
   private static final double PEARL_DRAG = 0.99;
   private static final double PEARL_GRAVITY = 0.03;
   private static final int PREDICT_MAX_TICKS = 200;
   private static final double THROWER_RADIUS = 3.0;
   private static final int TRACE_BACK_TICKS = 80;
   private final Recovered_2o config;
   private final Recovered_3s model;
   private final Map<String, LinkedList<double[]>> throwPoints = new HashMap<>();
   private final Set<Integer> answered = new HashSet<>();
   private final Set<Integer> seen = new HashSet<>();
   private final Set<Integer> teammatePearls = new HashSet<>();
   private final Set<Integer> ownPearls = new HashSet<>();
   private final Map<Integer, String> throwerName = new HashMap<>();
   private int targetId = -1;
   private aui interceptPoint;
   private double ticksToIntercept = -1.0;
   private int agreement;
   private boolean hadTarget;
   private boolean targetFresh;
   private int launchDelay = 1;
   private int pearlsSeen;
   private String lastReject = S.d("uRU=", -296055311);
   private final Map<Integer, String> cantReach = new HashMap<>();
   private static final int VELOCITY_WINDOW = 4;
   private final Map<Integer, LinkedList<double[]>> tracks = new HashMap<>();

   public void setLaunchDelay(int var1) {
      this.launchDelay = var1;
   }

   public Recovered_3g(Recovered_2o var1, Recovered_3s var2) {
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

   public aui getInterceptPoint() {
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

   public void tick(aui var1) {
      ave var2 = ave.A();
      if (this.targetId != -1) {
         pk var3 = var2.f.a(this.targetId);
         if (var3 == null || var3.I) {
            this.clearTarget();
         }
      }

      this.recordThrowPoints(var2);
      aui var27 = new aui(var2.h.s, var2.h.t, var2.h.u);
      this.pearlsSeen = 0;
      this.lastReject = S.d("1Iw=", 385324252);
      this.cantReach.clear();
      HashSet var4 = new HashSet();
      int var5 = -1;
      aui var6 = null;
      double var7 = Double.MAX_VALUE;
      double var9 = Double.MAX_VALUE;
      boolean var11 = false;

      for (Object var13 : var2.f.f) {
         pk var14 = (pk)var13;
         if (var14 instanceof xa) {
            this.pearlsSeen++;
            Integer var15 = var14.F();
            var4.add(var15);
            if (this.seen.add(var15)) {
               this.identifyThrower(var2, var15, var14);
            }

            boolean var16 = this.ownPearls.contains(var15) || var14.W <= 4 && var2.h.h(var14) < 9.0;
            if (var16 && !this.config.self()) {
               this.lastReject = S.d("9+e05wYHNeLNvCAI3qvPXx4dAgbpAM5H", 1573919246);
            } else if (this.config.ignoreTeammates() && this.teammatePearls.contains(var15)) {
               this.lastReject = S.d("FH7sHy6XIGHwGS/PWWZShkP4U3Y=", 449478857) + this.throwerName.get(var15);
            } else if (this.answered.contains(var15)) {
               this.lastReject = S.d("rL359Yz9vAVpQFF80dLJoL5Mwnz3vAKYUnlarGqMl7U=", 315569305);
            } else {
               double[] var17 = this.velocityOf(var14, var15);
               double var18 = var17[0] * var17[0] + var17[1] * var17[1] + var17[2] * var17[2];
               if (var18 < 4.0E-4) {
                  this.lastReject = S.d("G9W87Ffg1hSa0FGzIV+9cXdNxd9H+GyEruw=", 1364694601);
               } else {
                  Object[] var20 = this.predictIntercept(var14, var17, var1);
                  if (var20 == null) {
                     this.lastReject = S.d("fj9d3PcqL+R1D2VbqH3m5uiud7zM2w==", 2147390449);
                     LinkedList var28 = this.tracks.get(var15);
                     if (!var16 && var28 != null && var28.size() >= 2 && this.predictLanding(var14, var17) != null) {
                        this.cantReach.put(var15, this.throwerName.get(var15));
                     }
                  } else {
                     Object[] var21 = this.predictLanding(var14, var17);
                     double var22;
                     if (var16) {
                        if (var21 != null) {
                           this.lastReject = S.d("rXs96YLNDlPL+j5x5ZuECu9RxHtc4fYKTPCbhMyPPkUGFoq4oQplC59vjU5fzw==", 268914200);
                           continue;
                        }

                        var22 = new aui(var14.s, var14.t, var14.u).f(var27);
                     } else {
                        if (var21 == null) {
                           this.lastReject = S.d("C/+Vu9+CGz3BAaZXrLctFuuV8+3ER2F7lhFJp/TOBQ8+qqkiJRI=", 1243069292);
                           continue;
                        }

                        aui var24 = (aui)var21[0];
                        var22 = var24.f(var27);
                        if (this.config.ignoreTeammates() && !this.throwerName.containsKey(var15) && this.nearTeammate(var2, var24, 4.0)) {
                           this.lastReject = S.d("dDoRk2uCnJxX25YKUKiQd2vpW/b8R4VgQ8uxOK2BoXdOkH64Xjw=", 1917371305);
                           continue;
                        }
                     }

                     double var29 = (Double)var20[1];
                     if (var29 < var7 || var29 == var7 && var22 < var9) {
                        var5 = var14.F();
                        var6 = (aui)var20[0];
                        var7 = var29;
                        var9 = var22;
                        LinkedList var26 = this.tracks.get(var15);
                        var11 = var14.W <= 2 && var26 != null && var26.size() < 2;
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

   private double[] velocityOf(pk var1, Integer var2) {
      LinkedList var3 = this.tracks.get(var2);
      if (var3 == null) {
         var3 = new LinkedList();
         this.tracks.put(var2, var3);
      }

      var3.addLast(new double[]{var1.s, var1.t, var1.u});

      while (var3.size() > 4) {
         var3.removeFirst();
      }

      if (var3.size() < 2) {
         return new double[]{var1.v, var1.w, var1.x};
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

   private Object[] predictLanding(pk var1, double[] var2) {
      double var3 = var1.s;
      double var5 = var1.t;
      double var7 = var1.u;
      double var9 = var2[0];
      double var11 = var2[1];
      double var13 = var2[2];

      for (int var15 = 1; var15 <= 200; var15++) {
         aui var16 = this.traceStep(var3, var5, var7, var9, var11, var13);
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

   private Object[] predictIntercept(pk var1, double[] var2, aui var3) {
      double var4 = var1.s;
      double var6 = var1.t;
      double var8 = var1.u;
      double var10 = var2[0];
      double var12 = var2[1];
      double var14 = var2[2];
      aui var16 = new aui(var4, var6, var8);
      double var17 = -(this.model.leadFlightTicksToExact(var3, var16) + this.launchDelay);

      for (int var19 = 1; var19 <= 200; var19++) {
         aui var20 = this.traceStep(var4, var6, var8, var10, var12, var14);
         boolean var21 = var20 != null;
         if (var21) {
            var4 = var20.a;
            var6 = var20.b;
            var8 = var20.c;
         } else {
            var4 += var10;
            var6 += var12;
            var8 += var14;
         }

         if (var6 < 0.0) {
            return null;
         }

         aui var22 = new aui(var4, var6, var8);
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

   private static aui between(aui var0, aui var1, double var2) {
      return new aui(var0.a + (var1.a - var0.a) * var2, var0.b + (var1.b - var0.b) * var2, var0.c + (var1.c - var0.c) * var2);
   }

   private aui traceStep(double var1, double var3, double var5, double var7, double var9, double var11) {
      auh var13 = ave.A().f.a(new aui(var1, var3, var5), new aui(var1 + var7, var3 + var9, var5 + var11), false, true, false);
      return var13 == null ? null : var13.c;
   }

   private void identifyThrower(ave var1, Integer var2, pk var3) {
      wn var4 = null;
      double var5 = 9.0;

      for (Object var8 : var1.f.j) {
         wn var9 = (wn)var8;
         double var10 = var9.s - var3.s;
         double var12 = var9.t + var9.aS() - 0.1 - var3.t;
         double var14 = var9.u - var3.u;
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
         this.throwerName.put(var2, var4.e_());
         if (var4 == var1.h) {
            this.ownPearls.add(var2);
         } else if (this.isTeammate(var1, var4)) {
            this.teammatePearls.add(var2);
         }
      }
   }

   private wn traceBack(ave var1, pk var2) {
      double var3 = var2.s;
      double var5 = var2.t;
      double var7 = var2.u;
      double var9 = var2.v;
      double var11 = var2.w;
      double var13 = var2.x;
      wn var15 = null;
      double var16 = 9.0;

      for (int var18 = 1; var18 <= 80; var18++) {
         var9 /= 0.99;
         var13 /= 0.99;
         var11 = (var11 + 0.03) / 0.99;
         var3 -= var9;
         var5 -= var11;
         var7 -= var13;

         for (Object var20 : var1.f.j) {
            wn var21 = (wn)var20;
            LinkedList var22 = this.throwPoints.get(var21.e_());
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

   private void recordThrowPoints(ave var1) {
      HashSet var2 = new HashSet();

      for (Object var4 : var1.f.j) {
         wn var5 = (wn)var4;
         String var6 = var5.e_();
         var2.add(var6);
         LinkedList var7 = this.throwPoints.get(var6);
         if (var7 == null) {
            var7 = new LinkedList();
            this.throwPoints.put(var6, var7);
         }

         var7.addLast(new double[]{var5.s, var5.t + var5.aS() - 0.1, var5.u});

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
            ? S.d("khM=", -1542632495)
            : S.d("rTZ5sHDHvARuQAMzL90oyEvSunkg3W+AE01Dz94INkkSjC/2h764B2MJuYQXOCE2m8HV0ck4SPnYTUWUudk3La8/IV0=", 1187141726);
      }

      ave var3 = ave.A();
      wn var4 = null;

      for (Object var6 : var3.f.j) {
         wn var7 = (wn)var6;
         if (var2.equals(var7.e_())) {
            var4 = var7;
            break;
         }
      }

      return var2
         + S.d("krIOrGHrVjy8XIRGQeA=", 495120161)
         + this.teamLabel(var4)
         + S.d("7n30rJTkEfw=", 1880165085)
         + this.teamLabel(var3.h)
         + S.d("hJ1pDkjljxg=", 338612042)
         + (this.teammatePearls.contains(var1) ? S.d("OGe6xAsgDzOaFkNFYWtq7w==", -1980203776) : S.d("DaD2oYzaZrVFaeJ04MtnQwuaX+8pQJKdbdsXtg==", -1529711680));
   }

   private boolean nearTeammate(ave var1, aui var2, double var3) {
      for (Object var6 : var1.f.j) {
         wn var7 = (wn)var6;
         if (var7 != var1.h && this.isTeammate(var1, var7) && var2.f(new aui(var7.s, var7.t, var7.u)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private boolean isTeammate(ave var1, wn var2) {
      try {
         auq var3 = Teams.ownTeam(var1);
         auq var4 = var2.bO();
         if (var3 == null || var4 == null) {
            return false;
         }

         if (var3.a(var4)) {
            return true;
         }

         String var5 = colourOf(var3);
         return var5 != null && var5.equals(colourOf(var4));
      } catch (Throwable var6) {
         return false;
      }
   }

   private static String colourOf(auq var0) {
      String var1;
      try {
         var1 = var0.d("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("QTvyF7n1ZdDFAjBo8/zOGk4Dhd4J0p7cgcAvxEOfyr4=", -428033497).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }

   private String teamLabel(wn var1) {
      if (var1 == null) {
         return S.d("nnY=", 11618310);
      }

      auq var2;
      try {
         var2 = var1.bO();
      } catch (Throwable var4) {
         return S.d("Izk=", -448800521);
      }

      if (var2 == null) {
         return S.d("gUw1Q5WI3Tw=", -141853268);
      }

      String var3 = colourOf(var2);
      return var2.b() + (var3 == null ? "" : S.d("1GpMkQ==", -467214632) + var3);
   }
}
