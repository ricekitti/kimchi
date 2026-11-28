package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_17309128;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_32974152;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_50960081;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_75759956;
import net.minecraft.unmapped.C_76558927;
import net.minecraft.unmapped.C_85721786;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_90901456;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_24654288.C_25850426;

public final class Recovered_3e {
   public static final String CAT = S.d("WMkxv/VDgcbybrPYOptm8bPb", -589344291);
   public static final String[] CATS = new String[]{
      S.d("1rB5g/3aXHlOwxRECS3Smj5j", -635274298),
      S.d("tRJX03jN+x8=", 798335864),
      S.d("0V5Qyri6R4p+UOvq2tQ=", -1885164895),
      S.d("vQrd+uXWInSMg+llzZPdypIchrRU9Q56", 1155753022)
   };
   private static final String[] CAT_IDS = new String[]{
      S.d("/OYwKTiYMzbWnOvrSqNGfp+dgbFBuZqxpJK1EPR3bL9Xu6e2Res=", -177323797),
      S.d("oBjo3tzC2m6pVF7XwvKlBxX596ikyYnS7npVqA==", 396906911),
      S.d("xpCpd2rukJIME3K9aF+nn5NA63kDUenBWfg/Za9fS02aLA==", 583444789),
      S.d("NfmB9J8WKakCHIxTWea5sTb7coZYD8bDFwHCwTJvEGBxGz14FFbGxpY7", -817173293)
   };
   private static final int TEAMMATES = 0;
   private static final int BOTS = 1;
   private static final int ENEMIES = 2;
   private static final int ARMORSTANDS = 3;
   public static final String[] ITEMS = new String[]{
      S.d("TpemXM/XY4xzsjN8", -283688437),
      S.d("ANppX81e3KE=", 920954897),
      S.d("cMcnVhMpWio=", -1406556766),
      S.d("0JF67u45cxt7sruN", -1172235108),
      S.d("uvYeeIt9KVz6Qgk/fiUbeWPoAHRJ32W5rms=", 687877022),
      S.d("PuIbU1hRcVfeh9wY", -145486667),
      S.d("x8q+sl7/KTgOEQ==", 377655933)
   };
   private static final int WEAPON = 0;
   private static final int TOOL = 1;
   private static final int FIST = 2;
   private static final int BUCKET = 3;
   private static final int FLINT = 4;
   private static final int COBWEB = 5;
   private static final int OTHER = 6;
   private static Recovered_3e instance;
   private final Property enabled;
   private final Property requireUse;
   private final Property[][] gate = new Property[CATS.length][ITEMS.length];

   public Recovered_3e(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("GnAZLjLDT9BwGXOG7faEg9xT", 62266206),
         S.d("NLfteUZwSD/GZZ28tok=", -986977335),
         false,
         S.d(
            "o2UdKJJ9sZDGVma+5nX6OUrlnbt5z+dXyzjmksKcMcAe6XrYQZGIJ4aRLOlZ5nAJ+EIP8BPE0un2mQR8IM/cxi0pUnyewkzXUGVNytiASrbIq2Egx330ny8BQSUFuPCvzYPQk/nU+L8=",
            -1509969770
         )
      );
      this.requireUse = var1.get(
         S.d("JHlvwJ6miPN4DDOlreoPl4KI", -222764500),
         S.d("avJVWN6AgYG+1oz8EVwLRx2sS+OekmN7lBZbPZhvL6A=", 926864078),
         false,
         S.d("AM9edT1d9oKGx5Lv3g+QaSG4ipALDy80DwdgX18EODZNE8fdovvoXAiqzaebA2TJcoxCOugNo4QooVz7o6o=", 1553639919)
      );
      var1.getCategory(S.d("KlDEZ95Fk+njmukn0liKFL3b", 180549136)).remove(S.d("dxICwm3ziv6qIXhAwJ+OZUkp", -1141396533));

      for (int var2 = 0; var2 < CATS.length; var2++) {
         Property var3 = var1.getCategory(CAT_IDS[var2]).remove(S.d("A1m7PSnQCZJHHw==", 1701432365));

         for (int var4 = 0; var4 < ITEMS.length; var4++) {
            this.gate[var2][var4] = var1.get(
               CAT_IDS[var2],
               ITEMS[var4],
               var4 != 0 || var3 == null || var3.getBoolean(),
               S.d("CUh1aHlC/xpMVAlhmlvOZErnkuMMCskVE2tzNjXYilU=", -1963392056)
                  + CATS[var2].toLowerCase()
                  + S.d("z48biXRBQEZPxExYSVyCk5cSjBRu8KX2maIkz98Z", 506042876)
                  + article(ITEMS[var4])
                  + (var4 == 0 ? S.d("CGGfuC+hg8RgoDzxHkngFx5AlVlsHTl4nsQY0wy0oB3gr3hlEi3f4nh84jE=", 2066082377) : S.d("y8g=", -324096024))
            );
         }
      }
   }

   private static String article(String var0) {
      if (S.d("KjV2B76jKFg=", -1936174364).equals(var0)) {
         return S.d("pLyADF3CWgv0H3ezE6Y=", 1041456910);
      }

      char var1 = Character.toLowerCase(var0.charAt(0));
      boolean var2 = var1 == 'a' || var1 == 'e' || var1 == 'i' || var1 == 'o' || var1 == 'u';
      return (var2 ? S.d("RP8A2cXH", 432174250) : S.d("HiWxug==", -1892492923)) + var0.toLowerCase();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireUseProp() {
      return this.requireUse;
   }

   public Property[][] gates() {
      return this.gate;
   }

   private static int itemIndex(C_88708284 var0) {
      if (var0 == null) {
         return 2;
      } else {
         C_98888256 var1 = var0.m_23235460();
         if (Weapons.isWeapon(var0)) {
            return 0;
         } else if (var1 instanceof C_50456764
            || var1 instanceof C_85721786
            || var1 instanceof C_75759956
            || var1 instanceof C_50960081
            || var1 instanceof C_17309128) {
            return 1;
         } else if (var1 instanceof C_90901456) {
            return 3;
         } else if (var1 instanceof C_76558927) {
            return 4;
         } else {
            return var1 instanceof C_71827890 && ((C_71827890)var1).m_96251309() == C_53524147.f_45012908 ? 5 : 6;
         }
      }
   }

   private static int catIndex(Minecraft var0, C_40996800 var1) {
      if (Bots.isBot(var0, var1)) {
         return 1;
      } else {
         return Teams.isTeammate(var0, var1) ? 0 : 2;
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_3e var1 = instance;
      if (var1 != null && var1.enabled.getBoolean()) {
         if (var0 != null && var0.f_28396371 != null && var0.f_26407825 != null) {
            C_24654288 var2 = var0.f_81460813;
            if (var2 != null && var2.f_92820457 == C_25850426.f_19478796 && var2.f_38514196 != null) {
               boolean var3 = var2.f_38514196 instanceof C_32974152;
               if (var2.f_38514196 instanceof C_40996800 || var3) {
                  if (!var1.requireUse.getBoolean() || var0.f_58088711.f_49149367.m_70603120()) {
                     int var4 = var3 ? 3 : catIndex(var0, (C_40996800)var2.f_38514196);
                     int var5 = itemIndex(var0.f_28396371.m_68650840());
                     if (var1.gate[var4][var5].getBoolean()) {
                        C_57778754 var6 = var0.f_28396371;
                        float var7 = var0.f_17639899.m_36718273();
                        C_94584382 var8 = var6.m_53162711(1.0F);
                        C_94584382 var9 = var6.m_95361306(1.0F);
                        C_94584382 var10 = var8.m_88858529(var9.f_96140729 * var7, var9.f_95060918 * var7, var9.f_88390642 * var7);
                        C_24654288 var11 = var0.f_26407825.m_39818017(var8, var10, false, true, false);
                        if (var11 == null) {
                           var11 = var0.f_26407825.m_39818017(var8, var10, false, false, true);
                        }

                        var0.f_81460813 = var11;
                        var0.f_30642501 = null;
                     }
                  }
               }
            }
         }
      }
   }
}
