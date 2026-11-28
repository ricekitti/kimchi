package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_75759956;
import net.minecraft.unmapped.C_85721786;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_90405103;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Weapons {
   public static final String CAT = S.d("xdkaon0CGPuPrtMSph8=", 1151060832);
   private static final long LIST_REFRESH_MS = 1000L;
   private static Property fist;
   private static Property swords;
   private static Property axes;
   private static Property sticks;
   private static Property knockback;
   private static Property pickaxes;
   private static Property shovels;
   private static Property rods;
   private static Property others;
   private static volatile Set<String> otherNames = new HashSet<>();
   private static volatile long otherReadAt;

   private Weapons() {
   }

   public static void init(Configuration var0) {
      fist = var0.get(
         S.d("RQBsVb3pYVlNUr2sxGQ=", -1432104654),
         S.d("HvWIEVG2iQg=", -1520527787),
         true,
         S.d("wTdoDBzI511QnvODX+VRGKMEsvePiXWQnTd8IO5jgAziQoN0HAqYvX/DYxXpTtgB7z5kPDThFNHHzTAMZxB7As65", 1080734109)
      );
      swords = var0.get(
         S.d("mNuD6G/IFt2L7WfAhAY=", -1553253847),
         S.d("3Hntlrc6otr35WCx", 2031061252),
         true,
         S.d("zRzI0Yyu3Ias99UFDpgfqoIHWv9JabzVpJXpXeNBerRkvdWdaSc7+1pnc5Ko8jcI", 640968101)
      );
      axes = var0.get(
         S.d("l8i+xpJTj/kefIXoipE=", -1937892622),
         S.d("fVjLFYEIMTM=", -2126080712),
         true,
         S.d("2Q7Qy6kVln+Ma+7mI4rydJwmUk0wQMsbXAuTbZLP0kmq/Ign/2SwyUEmzbo=", -1169294138)
      );
      sticks = var0.get(
         S.d("pQ7LOk+QMtAuK3fknyc=", 996372110),
         S.d("yYe0xVnAHzsr6fVy", 1367575644),
         true,
         S.d(
            "dQHGBsTWziSH+c7g7Gh5lY983xu3J8gslywn1+10i0/MJGGiuUIpwLHP0cTLvHpqr5r3rZZc1j86iqttOTSvLBxuPCG5c0u2tHF1BH6XfeMR97+wZHS9NvmlFKDDdxqqshc01MHRUoY=",
            -770030022
         )
      );
      knockback = var0.get(
         S.d("BaKE+iM5a/VMlQFMk4Q=", -34347638),
         S.d("y/OCkGufzq93AszMdGyvd8XYdKBPZr96OE+kWZBu", -1006913800),
         true,
         S.d("lnCO3LAmq9PBn9mCkp/IYjrYpua92yfD51eqGVY6VSTBJiovAOwER9+Bx2/NFveIc8JCiO5mzPoBVAfc6X4bgQCmgTkq86051wdNB5pRpZZNJAv1SRH2/TTaw2AZoFH1tWA=", -489213437)
      );
      pickaxes = var0.get(
         S.d("NmLim7FJEWuakupPmKU=", -84459252),
         S.d("A4MfE7887T9nvfhcmUVUtQ==", 189168537),
         false,
         S.d("hdCMv5bRUHtKNY1za70NZ3ULoQUK7tMjNAg2K0qMRINfOXI8dLxE+iR9/ujkYGnuCDuuWA==", -1155047543)
      );
      shovels = var0.get(
         S.d("LE2Pet4L/zJIHgqWYYg=", -1060540673),
         S.d("qXwo8BK/PTE07e/w31Q=", 1835461245),
         false,
         S.d("1Efn4C642xeFGJbBa+sVSxA5JFUs+ylFzg1poznXydDLk+JTJ23vNK/lw8h6GkBSNMs=", -1036857997)
      );
      rods = var0.get(
         S.d("u4BB7fq6gZ2UbcTHR2c=", -380090277),
         S.d("8IDlygNO3u3IVRwloPJ7jV0XPE1aEbhU", -117983750),
         false,
         S.d("Jl2BqFlHxFmOwSUTkOUoDok/Hjd+zxaahznc8cT3v0JBXwsimqOPhr0jIovRLuyrAma4ZS6/ty5B6icK", 1863495198)
      );
      others = var0.get(
         S.d("hYK8Ik4yHI2DzRmh8RQ=", -1514863852),
         S.d("lQGrR65SefFDbIxANuXt5RjDcuzsbw==", -1822503698),
         new String[0],
         S.d(
            "VJzn7K9ICH01eiq22teXeDvF5TyFEl2Oh7v16y/kBjL6btrUP+gDPEv8XjLY/xT6nBgRmB3H98BMd1C9qBrffjHY1/fWpaMS9GSxrPdErgKQHVbVeFdJO1fHh8BMtYc2QcdjSFuyG1TKzh1hO9J4/2BrNCT07r9W2sUmg96IJU8=",
            -54015981
         )
      );
   }

   public static Property fistProp() {
      return fist;
   }

   public static Property swordsProp() {
      return swords;
   }

   public static Property axesProp() {
      return axes;
   }

   public static Property sticksProp() {
      return sticks;
   }

   public static Property knockbackProp() {
      return knockback;
   }

   public static Property pickaxesProp() {
      return pickaxes;
   }

   public static Property shovelsProp() {
      return shovels;
   }

   public static Property rodsProp() {
      return rods;
   }

   public static Property othersProp() {
      return others;
   }

   public static void listChanged() {
      otherReadAt = 0L;
   }

   public static boolean isWeapon(C_88708284 var0) {
      if (var0 == null) {
         return fist != null && fist.getBoolean();
      }

      C_98888256 var1 = var0.m_23235460();
      if (var1 == null) {
         return false;
      }

      if (swords == null) {
         return var1 instanceof C_64104387 || var1 instanceof C_85721786 || var1 == C_97448347.f_62555155;
      }

      if (var1 instanceof C_64104387 && swords.getBoolean()) {
         return true;
      }

      if (var1 instanceof C_85721786 && axes.getBoolean()) {
         return true;
      }

      if (var1 == C_97448347.f_62555155 && sticks.getBoolean()) {
         return true;
      }

      if (var1 instanceof C_50456764 && pickaxes.getBoolean()) {
         return true;
      }

      if (var1 instanceof C_75759956 && shovels.getBoolean()) {
         return true;
      }

      if (var1 instanceof C_90405103 && rods.getBoolean()) {
         return true;
      }

      if (knockback.getBoolean() && C_47465897.m_17657909(C_24720596.f_91803515.f_24269289, var0) > 0) {
         return true;
      }

      Set var2 = otherNames();
      if (var2.isEmpty()) {
         return false;
      }

      Object var3 = C_98888256.f_01608225.m_55287479(var1);
      return var3 != null && var2.contains(bare(var3.toString()));
   }

   private static Set<String> otherNames() {
      long var0 = System.nanoTime() / 1000000L;
      if (otherReadAt != 0L && var0 - otherReadAt < 1000L) {
         return otherNames;
      }

      HashSet var2 = new HashSet();

      for (String var6 : others.getStringList()) {
         if (var6 != null && !var6.trim().isEmpty()) {
            var2.add(bare(var6));
         }
      }

      otherNames = var2;
      otherReadAt = var0;
      return var2;
   }

   private static String bare(String var0) {
      String var1 = var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      return var1.startsWith(S.d("blmYlxQgCgHUA+d9FyagoBe+FtY=", -655450789))
         ? var1.substring(S.d("McDdUp4EHsvergbXgLazTPMzlzc=", -1973808775).length())
         : var1;
   }
}
