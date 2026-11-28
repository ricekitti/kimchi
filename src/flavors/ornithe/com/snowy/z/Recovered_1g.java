package com.snowy.z;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03839261;
import net.minecraft.unmapped.C_13709197;
import net.minecraft.unmapped.C_19120995;
import net.minecraft.unmapped.C_23969718;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36401657;
import net.minecraft.unmapped.C_41649100;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_66522575;
import net.minecraft.unmapped.C_69835601;
import net.minecraft.unmapped.C_70629407;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_73452336;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_77418302;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;

public final class Recovered_1g {
   static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};

   private Recovered_1g() {
   }

   public static boolean building(C_88708284 var0) {
      if (var0 != null && var0.f_60602012 > 0 && var0.m_23235460() instanceof C_71827890) {
         C_81592558 var1 = ((C_71827890)var0.m_23235460()).m_96251309();
         return var1.m_76696200()
            && var1.m_80029306().m_16301600()
            && !(var1 instanceof C_36401657)
            && !(var1 instanceof C_77418302)
            && !(var1 instanceof C_73452336)
            && !(var1 instanceof C_70629407);
      } else {
         return false;
      }
   }

   public static int count(C_57778754 var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (building(var3)) {
            var1 += var3.f_60602012;
         }
      }

      return var1;
   }

   public static int cheapestSlot(C_57778754 var0) {
      int var1 = -1;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < 9; var3++) {
         C_88708284 var4 = var0.f_29439708.f_35249023[var3];
         if (building(var4)) {
            int var5 = cost(((C_71827890)var4.m_23235460()).m_96251309());
            if (var5 < var2 || var5 == var2 && var4.f_60602012 > var0.f_29439708.f_35249023[var1].f_60602012) {
               var1 = var3;
               var2 = var5;
            }
         }
      }

      return var1;
   }

   private static int cost(C_81592558 var0) {
      if (var0 == C_53524147.f_06064716) {
         return 0;
      } else if (var0 == C_53524147.f_23521663 || var0 == C_53524147.f_61414588) {
         return 1;
      } else if (var0 != C_53524147.f_63873065 && var0 != C_53524147.f_20454299 && var0 != C_53524147.f_50366577) {
         return var0 == C_53524147.f_17954586 ? 4 : 3;
      } else {
         return 2;
      }
   }

   public static int biggestSlot(C_57778754 var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (building(var3) && (var1 < 0 || var3.f_60602012 > var0.f_29439708.f_35249023[var1].f_60602012)) {
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean open(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return !(var2 instanceof C_13709197) && (var2.m_80029306() == C_89604096.f_74758574 || var2.m_46234029(var0.f_26407825, var1));
   }

   public static boolean support(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return var2.m_80029306() != C_89604096.f_74758574 && !var2.m_46234029(var0.f_26407825, var1) && !(var2 instanceof C_13709197) && !interactive(var2);
   }

   static boolean interactive(C_81592558 var0) {
      return var0 instanceof C_73452336
         || var0 instanceof C_70629407
         || var0 instanceof C_75957563
         || var0 instanceof C_23969718
         || var0 instanceof C_69835601
         || var0 instanceof C_19120995
         || var0 instanceof C_66522575
         || var0 instanceof C_03839261
         || var0 instanceof C_41649100;
   }

   static C_94584382 facePoint(C_32594356 var0, C_28786548 var1, double var2, double var4) {
      double var6 = var0.m_32364273() + 0.5 + var1.m_48689500() * 0.5;
      double var8 = var0.m_62825721() + 0.5 + var1.m_29389506() * 0.5;
      double var10 = var0.m_23514936() + 0.5 + var1.m_22521050() * 0.5;
      switch (var1) {
         case f_59813843:
         case f_49145803:
            var6 = var0.m_32364273() + var2;
            var10 = var0.m_23514936() + var4;
            break;
         case f_13837784:
         case f_22873477:
            var8 = var0.m_62825721() + var2;
            var10 = var0.m_23514936() + var4;
            break;
         default:
            var6 = var0.m_32364273() + var2;
            var8 = var0.m_62825721() + var4;
      }

      return new C_94584382(var6, var8, var10);
   }

   static C_24654288 trace(Minecraft var0, C_94584382 var1, float var2, float var3, double var4) {
      float var6 = C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -C_45510667.m_64246150(-var3 * (float) (Math.PI / 180.0));
      float var9 = C_45510667.m_61414107(-var3 * (float) (Math.PI / 180.0));
      C_94584382 var10 = var1.m_88858529(var7 * var8 * var4, var9 * var4, var6 * var8 * var4);
      return var0.f_26407825.m_39818017(var1, var10, false, false, false);
   }

   static boolean hits(C_24654288 var0, C_32594356 var1, C_28786548 var2) {
      return var0 != null && var0.f_92820457 == C_25850426.f_13890456 && var1.equals(var0.m_76126067()) && var0.f_72698539 == var2;
   }

   public static C_82690114 nextBox(C_57778754 var0) {
      float var1 = var0.f_92990329.f_54482307 * 0.98F;
      float var2 = var0.f_92990329.f_81168741 * 0.98F;
      if (var0.m_14571956() && var0.f_03824457 == null) {
         var1 *= 0.2F;
         var2 *= 0.2F;
      }

      float var3;
      if (var0.f_47825615) {
         C_32594356 var4 = new C_32594356(
            C_45510667.m_80489169(var0.f_78826675), C_45510667.m_80489169(var0.m_41837471().f_80314167) - 1, C_45510667.m_80489169(var0.f_97691941)
         );
         float var5 = var0.f_94306729.m_77852500(var4).m_41958956().f_87235200 * 0.91F;
         var3 = var0.m_77759738() * (0.16277136F / (var5 * var5 * var5));
      } else {
         var3 = var0.f_12506421;
      }

      double var15 = var0.f_24826402;
      double var6 = var0.f_21201587;
      float var8 = var1 * var1 + var2 * var2;
      if (var8 >= 1.0E-4F) {
         var8 = Math.max(1.0F, C_45510667.m_51290972(var8));
         var1 *= var3 / var8;
         var2 *= var3 / var8;
         float var9 = var0.f_80130373 * (float) Math.PI / 180.0F;
         var15 += var1 * C_45510667.m_64246150(var9) - var2 * C_45510667.m_61414107(var9);
         var6 += var2 * C_45510667.m_64246150(var9) + var1 * C_45510667.m_61414107(var9);
      }

      C_82690114 var17 = var0.m_41837471();
      List var10 = var0.f_94306729.m_96987242(var0, var17.m_92810883(var15, 0.0, var6));

      for (C_82690114 var12 : var10) {
         var15 = var12.m_02398608(var17, var15);
      }

      var17 = var17.m_64578311(var15, 0.0, 0.0);

      for (C_82690114 var20 : var10) {
         var6 = var20.m_03668526(var17, var6);
      }

      return var17.m_64578311(0.0, 0.0, var6);
   }

   public static double pastEdge(C_57778754 var0, C_82690114 var1) {
      C_82690114 var2 = new C_82690114(var1.f_87518512, var1.f_80314167 - 0.01, var1.f_85940458, var1.f_89130367, var1.f_80314167, var1.f_24562106);
      List var3 = var0.f_94306729.m_96987242(var0, var2);
      if (var3.isEmpty()) {
         return Double.NaN;
      }

      double var4 = (var1.f_87518512 + var1.f_89130367) / 2.0;
      double var6 = (var1.f_85940458 + var1.f_24562106) / 2.0;
      double var8 = Double.POSITIVE_INFINITY;

      for (C_82690114 var11 : var3) {
         double var12 = var4 < var11.f_87518512 ? var11.f_87518512 - var4 : (var4 > var11.f_89130367 ? var4 - var11.f_89130367 : 0.0);
         double var14 = var6 < var11.f_85940458 ? var11.f_85940458 - var6 : (var6 > var11.f_24562106 ? var6 - var11.f_24562106 : 0.0);
         var8 = Math.min(var8, Math.max(var12, var14));
      }

      return var8;
   }
}
