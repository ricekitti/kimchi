package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_05003382;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_72624737;
import net.minecraft.unmapped.C_94584382;

public final class Recovered_3i {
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
   private C_94584382 interceptPoint;
   private double ticksToIntercept = -1.0;
   private int agreement;
   private boolean hadTarget;
   private boolean targetFresh;
   private int launchDelay = 1;
   private int pearlsSeen;
   private String lastReject = S.d("UIo=", -1184547685);
   private final Map<Integer, String> cantReach = new HashMap<>();
   private static final int VELOCITY_WINDOW = 4;
   private final Map<Integer, LinkedList<double[]>> tracks = new HashMap<>();

   public void setLaunchDelay(int var1) {
      this.launchDelay = var1;
   }

   public Recovered_3i(Recovered_2o var1, Recovered_3s var2) {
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

   public C_94584382 getInterceptPoint() {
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

   public void tick(C_94584382 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.targetId != -1) {
         C_42232651 var3 = var2.f_26407825.m_99124674(this.targetId);
         if (var3 == null || var3.f_42219270) {
            this.clearTarget();
         }
      }

      this.recordThrowPoints(var2);
      C_94584382 var27 = new C_94584382(var2.f_28396371.f_78826675, var2.f_28396371.f_31030949, var2.f_28396371.f_97691941);
      this.pearlsSeen = 0;
      this.lastReject = S.d("PvQ=", -1669224427);
      this.cantReach.clear();
      HashSet var4 = new HashSet();
      int var5 = -1;
      C_94584382 var6 = null;
      double var7 = Double.MAX_VALUE;
      double var9 = Double.MAX_VALUE;
      boolean var11 = false;

      for (Object var13 : var2.f_26407825.f_97717459) {
         C_42232651 var14 = (C_42232651)var13;
         if (var14 instanceof C_05003382) {
            this.pearlsSeen++;
            Integer var15 = var14.m_27036738();
            var4.add(var15);
            if (this.seen.add(var15)) {
               this.identifyThrower(var2, var15, var14);
            }

            boolean var16 = this.ownPearls.contains(var15) || var14.f_41909716 <= 4 && var2.f_28396371.m_10588239(var14) < 9.0;
            if (var16 && !this.config.self()) {
               this.lastReject = S.d("jF3X6FfmguvZsF9Vq3emHi3QwU/N6XT8", 709155415);
            } else if (this.config.ignoreTeammates() && this.teammatePearls.contains(var15)) {
               this.lastReject = S.d("lqojPrdAUKmtJn2260vw5iUM/Yg=", 1961030219) + this.throwerName.get(var15);
            } else if (this.answered.contains(var15)) {
               this.lastReject = S.d("7o846Pr3vdX/gPWPzHOczK5OAURqf3Q/HNmF3DpDvUg=", -145008902);
            } else {
               double[] var17 = this.velocityOf(var14, var15);
               double var18 = var17[0] * var17[0] + var17[1] * var17[1] + var17[2] * var17[2];
               if (var18 < 4.0E-4) {
                  this.lastReject = S.d("rQlWu8Zlcrt6L7ckCRsM/t3f110/Df9Mz+E=", 1520723944);
               } else {
                  Object[] var20 = this.predictIntercept(var14, var17, var1);
                  if (var20 == null) {
                     this.lastReject = S.d("TE57NDp3zBucYyTgzcmNcrsUaYB63Q==", -1747977722);
                     LinkedList var28 = this.tracks.get(var15);
                     if (!var16 && var28 != null && var28.size() >= 2 && this.predictLanding(var14, var17) != null) {
                        this.cantReach.put(var15, this.throwerName.get(var15));
                     }
                  } else {
                     Object[] var21 = this.predictLanding(var14, var17);
                     double var22;
                     if (var16) {
                        if (var21 != null) {
                           this.lastReject = S.d("y+nEYeiSM7Y3uwpDpOniQVKFWcrn09kJKRSEzvPDn5WBX8wYSQnnwlcwDTtekQ==", -1326041002);
                           continue;
                        }

                        var22 = new C_94584382(var14.f_78826675, var14.f_31030949, var14.f_97691941).m_74339345(var27);
                     } else {
                        if (var21 == null) {
                           this.lastReject = S.d("wcqe+wLAUGiqFk0XNOx73k9Xa3wKd3YbMjXi5a0dTXMkzGAlKkQ=", -1329062188);
                           continue;
                        }

                        C_94584382 var24 = (C_94584382)var21[0];
                        var22 = var24.m_74339345(var27);
                        if (this.config.ignoreTeammates() && !this.throwerName.containsKey(var15) && this.nearTeammate(var2, var24, 4.0)) {
                           this.lastReject = S.d("hl3pCtJ99XT6nkLghGNxuFqrN1AqRKsd7Whom+jZgfJexVfejM0=", 24452285);
                           continue;
                        }
                     }

                     double var29 = (Double)var20[1];
                     if (var29 < var7 || var29 == var7 && var22 < var9) {
                        var5 = var14.m_27036738();
                        var6 = (C_94584382)var20[0];
                        var7 = var29;
                        var9 = var22;
                        LinkedList var26 = this.tracks.get(var15);
                        var11 = var14.f_41909716 <= 2 && var26 != null && var26.size() < 2;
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

   private double[] velocityOf(C_42232651 var1, Integer var2) {
      LinkedList var3 = this.tracks.get(var2);
      if (var3 == null) {
         var3 = new LinkedList();
         this.tracks.put(var2, var3);
      }

      var3.addLast(new double[]{var1.f_78826675, var1.f_31030949, var1.f_97691941});

      while (var3.size() > 4) {
         var3.removeFirst();
      }

      if (var3.size() < 2) {
         return new double[]{var1.f_24826402, var1.f_35148123, var1.f_21201587};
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

   private Object[] predictLanding(C_42232651 var1, double[] var2) {
      double var3 = var1.f_78826675;
      double var5 = var1.f_31030949;
      double var7 = var1.f_97691941;
      double var9 = var2[0];
      double var11 = var2[1];
      double var13 = var2[2];

      for (int var15 = 1; var15 <= 200; var15++) {
         C_94584382 var16 = this.traceStep(var3, var5, var7, var9, var11, var13);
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

   private Object[] predictIntercept(C_42232651 var1, double[] var2, C_94584382 var3) {
      double var4 = var1.f_78826675;
      double var6 = var1.f_31030949;
      double var8 = var1.f_97691941;
      double var10 = var2[0];
      double var12 = var2[1];
      double var14 = var2[2];
      C_94584382 var16 = new C_94584382(var4, var6, var8);
      double var17 = -(this.model.leadFlightTicksToExact(var3, var16) + this.launchDelay);

      for (int var19 = 1; var19 <= 200; var19++) {
         C_94584382 var20 = this.traceStep(var4, var6, var8, var10, var12, var14);
         boolean var21 = var20 != null;
         if (var21) {
            var4 = var20.f_96140729;
            var6 = var20.f_95060918;
            var8 = var20.f_88390642;
         } else {
            var4 += var10;
            var6 += var12;
            var8 += var14;
         }

         if (var6 < 0.0) {
            return null;
         }

         C_94584382 var22 = new C_94584382(var4, var6, var8);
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

   private static C_94584382 between(C_94584382 var0, C_94584382 var1, double var2) {
      return new C_94584382(
         var0.f_96140729 + (var1.f_96140729 - var0.f_96140729) * var2,
         var0.f_95060918 + (var1.f_95060918 - var0.f_95060918) * var2,
         var0.f_88390642 + (var1.f_88390642 - var0.f_88390642) * var2
      );
   }

   private C_94584382 traceStep(double var1, double var3, double var5, double var7, double var9, double var11) {
      C_24654288 var13 = Minecraft.m_20213497()
         .f_26407825
         .m_39818017(new C_94584382(var1, var3, var5), new C_94584382(var1 + var7, var3 + var9, var5 + var11), false, true, false);
      return var13 == null ? null : var13.f_94083482;
   }

   private void identifyThrower(Minecraft var1, Integer var2, C_42232651 var3) {
      C_40996800 var4 = null;
      double var5 = 9.0;

      for (Object var8 : var1.f_26407825.f_51003174) {
         C_40996800 var9 = (C_40996800)var8;
         double var10 = var9.f_78826675 - var3.f_78826675;
         double var12 = var9.f_31030949 + var9.m_75246573() - 0.1 - var3.f_31030949;
         double var14 = var9.f_97691941 - var3.f_97691941;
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
         this.throwerName.put(var2, var4.m_98997855());
         if (var4 == var1.f_28396371) {
            this.ownPearls.add(var2);
         } else if (this.isTeammate(var1, var4)) {
            this.teammatePearls.add(var2);
         }
      }
   }

   private C_40996800 traceBack(Minecraft var1, C_42232651 var2) {
      double var3 = var2.f_78826675;
      double var5 = var2.f_31030949;
      double var7 = var2.f_97691941;
      double var9 = var2.f_24826402;
      double var11 = var2.f_35148123;
      double var13 = var2.f_21201587;
      C_40996800 var15 = null;
      double var16 = 9.0;

      for (int var18 = 1; var18 <= 80; var18++) {
         var9 /= 0.99;
         var13 /= 0.99;
         var11 = (var11 + 0.03) / 0.99;
         var3 -= var9;
         var5 -= var11;
         var7 -= var13;

         for (Object var20 : var1.f_26407825.f_51003174) {
            C_40996800 var21 = (C_40996800)var20;
            LinkedList var22 = this.throwPoints.get(var21.m_98997855());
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

      for (Object var4 : var1.f_26407825.f_51003174) {
         C_40996800 var5 = (C_40996800)var4;
         String var6 = var5.m_98997855();
         var2.add(var6);
         LinkedList var7 = this.throwPoints.get(var6);
         if (var7 == null) {
            var7 = new LinkedList();
            this.throwPoints.put(var6, var7);
         }

         var7.addLast(new double[]{var5.f_78826675, var5.f_31030949 + var5.m_75246573() - 0.1, var5.f_97691941});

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
            ? S.d("BEk=", -34657102)
            : S.d("mUghipcalC68EpMFrgtQgSeW6Y3GCeAtI5CBXF2485nob86clwph1c6ITXOkiO50HGvZisU0WkeoNzmchss/SXXUACE=", -181449334);
      }

      Minecraft var3 = Minecraft.m_20213497();
      C_40996800 var4 = null;

      for (Object var6 : var3.f_26407825.f_51003174) {
         C_40996800 var7 = (C_40996800)var6;
         if (var2.equals(var7.m_98997855())) {
            var4 = var7;
            break;
         }
      }

      return var2
         + S.d("L4sMkfNmlGhAok3UHCM=", 2009624179)
         + this.teamLabel(var4)
         + S.d("TGF0ldjuM6M=", -319794062)
         + this.teamLabel(var3.f_28396371)
         + S.d("vHEUAUw2bqY=", -1779938136)
         + (this.teammatePearls.contains(var1) ? S.d("doFQP2SpTcQLB4OapYk2SA==", -400915698) : S.d("TvyrTyPLotf3OKF+5fgNEhZuRlkKpm+A/Fqjvw==", 1028605405));
   }

   private boolean nearTeammate(Minecraft var1, C_94584382 var2, double var3) {
      for (Object var6 : var1.f_26407825.f_51003174) {
         C_40996800 var7 = (C_40996800)var6;
         if (var7 != var1.f_28396371
            && this.isTeammate(var1, var7)
            && var2.m_74339345(new C_94584382(var7.f_78826675, var7.f_31030949, var7.f_97691941)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private boolean isTeammate(Minecraft var1, C_40996800 var2) {
      try {
         C_72624737 var3 = Teams.ownTeam(var1);
         C_72624737 var4 = var2.m_00786958();
         if (var3 == null || var4 == null) {
            return false;
         }

         if (var3.m_06445273(var4)) {
            return true;
         }

         String var5 = colourOf(var3);
         return var5 != null && var5.equals(colourOf(var4));
      } catch (Throwable var6) {
         return false;
      }
   }

   private static String colourOf(C_72624737 var0) {
      String var1;
      try {
         var1 = var0.m_37562640("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("qM6oMPb6YaoL6i9Ifr+DQD1a80Q4AIG9wDRKd7//DLQ=", 82209087).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }

   private String teamLabel(C_40996800 var1) {
      if (var1 == null) {
         return S.d("6I0=", 828912268);
      }

      C_72624737 var2;
      try {
         var2 = var1.m_00786958();
      } catch (Throwable var4) {
         return S.d("zJo=", -1688826888);
      }

      if (var2 == null) {
         return S.d("lpOJGwOrPVU=", 1364557473);
      }

      String var3 = colourOf(var2);
      return var2.m_76154159() + (var3 == null ? "" : S.d("xNY6nA==", 1568482347) + var3);
   }
}
