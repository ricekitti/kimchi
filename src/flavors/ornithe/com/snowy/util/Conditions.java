package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.z.Recovered_8;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_89604096;

public final class Conditions {
   public static final String PREFIX_FULL = S.d("KArBekAvLi8=", 2091625442);
   public static final String PREFIX_SHORT = S.d("NnQO4/80bL65tw==", 468042867);
   public static final String PREFIX_NONE = S.d("Q7la6qOWPG0=", -959940443);
   public static Property toggleChat;
   public static Property chatPrefix;

   private Conditions() {
   }

   public static boolean check(String var0, boolean var1, boolean var2) {
      Minecraft var3 = Minecraft.m_20213497();
      if (var3.f_28396371 != null && var3.f_26407825 != null) {
         if (var1) {
            Boolean var4 = Recovered_8.ownBedAlive();
            if (var4 == null) {
               message(
                  var0,
                  S.d(
                     "okNMiHYUDxaNMwwYImEyS6mF/sfmm5S+dvn0QMNRxeZzCN+SUCv5/NnvnTQM8JH61PdiMjXYWaGWk0seFA+4W8UYktDIoFLrD9GOAv+PRkb2Yn5xGad7iUfZ7wUtDug1KWaajB3FreY=",
                     -699580539
                  )
               );
               return false;
            }

            if (!var4) {
               message(var0, S.d("Iz/LDV1QKuV8UV8NdosTZOPkrSXS0W2dPClZzUJVDj+sIAfOjLU/vypRM7135ZLVMRUnqlE5W/M=", -1587763777));
               return false;
            }
         }

         if (var2 && !isAboveVoid(var3)) {
            message(var0, S.d("Pi2PXQEVO0TBm5CzHHbBKYvRSJ+1ICFKSuD7mr/2Ply53dji2aGdl72CN9mEiGRkemiZdJD9XJxmbDEi", 1803149423));
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean isAboveVoid(Minecraft var0) {
      C_82690114 var1 = var0.f_28396371.m_41837471();
      int var2 = C_45510667.m_80489169(var1.f_87518512);
      int var3 = C_45510667.m_80489169(var1.f_89130367);
      int var4 = C_45510667.m_80489169(var1.f_85940458);
      int var5 = C_45510667.m_80489169(var1.f_24562106);
      int var6 = C_45510667.m_80489169(var1.f_80314167);

      for (int var7 = var2; var7 <= var3; var7++) {
         for (int var8 = var4; var8 <= var5; var8++) {
            for (int var9 = var6; var9 >= 0; var9--) {
               if (var0.f_26407825.m_77852500(new C_32594356(var7, var9, var8)).m_41958956().m_80029306() != C_89604096.f_74758574) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static void message(String var0, String var1) {
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      if (var2 != null) {
         var2.m_28323918(new C_69136080(prefix(var0) + var1));
      }
   }

   public static void message(String var0, String var1, int var2) {
      Minecraft var3 = Minecraft.m_20213497();
      if (var3.f_28396371 != null && var3.f_28235293 != null) {
         var3.f_28235293.m_20387035().m_21304075(new C_69136080(prefix(var0) + var1), var2);
      }
   }

   public static void toggled(String var0, boolean var1) {
      if (toggleChat == null || toggleChat.getBoolean()) {
         String var2 = var1 ? S.d("nQ1VG1zJcP4LTDmwrzG261vw0Jg=", -1717658042) : S.d("Az+DLRMJZ3Dr6NlV9etK87Hcf6k8qA==", 1245182093);
         boolean var3 = chatPrefix == null || S.d("L5U+vS6eEaQ=", -1144785891).equals(chatPrefix.getString());
         message(var0, var3 ? var2 : S.d("hCLdKA==", -1447732638) + var0 + S.d("WpE=", -526297893) + var2);
      }
   }

   public static String prefix(String var0) {
      String var1 = chatPrefix == null ? S.d("O+A5uROuz2Q=", -1346544937) : chatPrefix.getString();
      if (S.d("17aOexHbbZE=", 1536032357).equals(var1)) {
         return S.d("NE8Bew==", -973117934);
      } else {
         return S.d("nH8C/fn4b22Pkw==", -853216786).equals(var1)
            ? S.d("j+TmTSDBFvulzMirqdby/zC5aCYYsgXy", -1997653588)
            : S.d("5NGXnjy87x2UWX79YCFsewkBxMRy2ski", 191687345) + var0 + S.d("kR/5pHY/jke2Uj3r/h8=", -2012147454);
      }
   }
}
