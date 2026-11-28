package com.snowy.util;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_01281220;
import net.minecraft.unmapped.C_01827895;
import net.minecraft.unmapped.C_03408293;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_04694721;
import net.minecraft.unmapped.C_05062620;
import net.minecraft.unmapped.C_10010951;
import net.minecraft.unmapped.C_10931475;
import net.minecraft.unmapped.C_11134548;
import net.minecraft.unmapped.C_14614014;
import net.minecraft.unmapped.C_17555991;
import net.minecraft.unmapped.C_18608044;
import net.minecraft.unmapped.C_20396934;
import net.minecraft.unmapped.C_21829382;
import net.minecraft.unmapped.C_23223837;
import net.minecraft.unmapped.C_23459903;
import net.minecraft.unmapped.C_26036426;
import net.minecraft.unmapped.C_26792765;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_28545193;
import net.minecraft.unmapped.C_29515286;
import net.minecraft.unmapped.C_34303511;
import net.minecraft.unmapped.C_35509806;
import net.minecraft.unmapped.C_35876374;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_37218927;
import net.minecraft.unmapped.C_37334942;
import net.minecraft.unmapped.C_42699272;
import net.minecraft.unmapped.C_44609773;
import net.minecraft.unmapped.C_44929569;
import net.minecraft.unmapped.C_47185453;
import net.minecraft.unmapped.C_48105049;
import net.minecraft.unmapped.C_48216712;
import net.minecraft.unmapped.C_48841935;
import net.minecraft.unmapped.C_49472060;
import net.minecraft.unmapped.C_49919963;
import net.minecraft.unmapped.C_53729405;
import net.minecraft.unmapped.C_55598986;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_61522066;
import net.minecraft.unmapped.C_62858513;
import net.minecraft.unmapped.C_64282894;
import net.minecraft.unmapped.C_65195890;
import net.minecraft.unmapped.C_67358769;
import net.minecraft.unmapped.C_68445866;
import net.minecraft.unmapped.C_70193960;
import net.minecraft.unmapped.C_70759607;
import net.minecraft.unmapped.C_75007057;
import net.minecraft.unmapped.C_77048244;
import net.minecraft.unmapped.C_78776045;
import net.minecraft.unmapped.C_81132206;
import net.minecraft.unmapped.C_89634238;
import net.minecraft.unmapped.C_89996999;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_96114107;
import net.minecraft.unmapped.C_97598839;

public final class BufferPackets {
   private BufferPackets() {
   }

   public static boolean isConnection(C_03562565<?> var0) {
      return var0 instanceof C_26036426 || var0 instanceof C_89996999;
   }

   public static boolean isChat(C_03562565<?> var0) {
      return var0 instanceof C_47185453 || var0 instanceof C_10931475;
   }

   public static boolean isBlockChange(C_03562565<?> var0) {
      return var0 instanceof C_62858513
         || var0 instanceof C_36877109
         || var0 instanceof C_92666871
         || var0 instanceof C_49472060
         || var0 instanceof C_01281220
         || var0 instanceof C_96114107
         || var0 instanceof C_20396934
         || var0 instanceof C_01827895
         || var0 instanceof C_64282894;
   }

   public static boolean isHealth(C_03562565<?> var0) {
      return var0 instanceof C_65195890
         || var0 instanceof C_42699272
         || var0 instanceof C_26792765
         || var0 instanceof C_89634238
         || var0 instanceof C_28545193
         || var0 instanceof C_11134548;
   }

   public static boolean isEntity(C_03562565<?> var0) {
      if (var0 instanceof C_27971442) {
         C_57778754 var1 = Minecraft.m_20213497().f_28396371;
         return var1 == null || ((C_27971442)var0).m_74342766() != var1.m_27036738();
      } else {
         return var0 instanceof C_18608044
            || var0 instanceof C_78776045
            || var0 instanceof C_03408293
            || var0 instanceof C_35509806
            || var0 instanceof C_75007057
            || var0 instanceof C_55598986
            || var0 instanceof C_97598839
            || var0 instanceof C_48216712
            || var0 instanceof C_14614014
            || var0 instanceof C_10010951
            || var0 instanceof C_44929569
            || var0 instanceof C_29515286
            || var0 instanceof C_37334942
            || var0 instanceof C_42699272
            || var0 instanceof C_21829382
            || var0 instanceof C_26792765
            || var0 instanceof C_89634238
            || var0 instanceof C_28545193
            || var0 instanceof C_11134548
            || var0 instanceof C_70193960;
      }
   }

   public static boolean isScoreboard(C_03562565<?> var0) {
      return var0 instanceof C_34303511
         || var0 instanceof C_61522066
         || var0 instanceof C_37218927
         || var0 instanceof C_05062620
         || var0 instanceof C_70759607
         || var0 instanceof C_48105049;
   }

   public static boolean isSound(C_03562565<?> var0) {
      return var0 instanceof C_81132206 || var0 instanceof C_20396934;
   }

   public static boolean isAnyTracked(C_03562565<?> var0) {
      return isChat(var0) || isBlockChange(var0) || isHealth(var0) || isEntity(var0) || isScoreboard(var0) || isSound(var0);
   }

   public static boolean isLive(C_03562565<?> var0) {
      return var0 instanceof C_26036426
         || var0 instanceof C_67358769
         || var0 instanceof C_89996999
         || var0 instanceof C_77048244
         || var0 instanceof C_65195890
         || var0 instanceof C_23223837
         || var0 instanceof C_04694721
         || var0 instanceof C_35876374
         || var0 instanceof C_23459903
         || var0 instanceof C_47185453
         || var0 instanceof C_10931475
         || var0 instanceof C_81132206
         || var0 instanceof C_20396934
         || var0 instanceof C_53729405
         || var0 instanceof C_11134548
         || var0 instanceof C_21829382
         || var0 instanceof C_44929569
         || var0 instanceof C_70193960
         || var0 instanceof C_26792765
         || var0 instanceof C_89634238
         || var0 instanceof C_70759607
         || var0 instanceof C_34303511
         || var0 instanceof C_61522066
         || var0 instanceof C_37218927
         || var0 instanceof C_05062620
         || var0 instanceof C_48105049
         || var0 instanceof C_68445866
         || var0 instanceof C_17555991
         || var0 instanceof C_64282894
         || var0 instanceof C_49919963
         || var0 instanceof C_48841935
         || var0 instanceof C_44609773
         || var0 instanceof C_55598986;
   }

   public static boolean isSelfKnockback(C_03562565<?> var0) {
      if (!(var0 instanceof C_27971442)) {
         return false;
      }

      C_27971442 var1 = (C_27971442)var0;
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      return var2 != null
         && var1.m_74342766() == var2.m_27036738()
         && (var1.m_07745354() != 0 || var1.m_20197962() != 0 || var1.m_21923455() != 0)
         && !Knockback.isEnvironmental(var1);
   }

   public static boolean isSignificantExplosion(C_03562565<?> var0) {
      if (!(var0 instanceof C_04411667)) {
         return false;
      }

      C_04411667 var1 = (C_04411667)var0;
      double var2 = var1.m_40370179();
      double var4 = var1.m_03717471();
      double var6 = var1.m_62577504();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }
}
