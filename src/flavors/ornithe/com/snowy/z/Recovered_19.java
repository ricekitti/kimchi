package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_87711245;

public final class Recovered_19 extends Mod {
   private static Recovered_19 instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("Xpwx1hpGIIf96RgByHbAyVNF", 96016715),
      S.d("xHSmUAVR4LD2K6d+WM1lQkcsiknbg8RYAulBB9u0B8A=", 1714188499),
      S.d("vuu4N1/me3MZsOOV", 2093441511),
      S.d("TU1ThkHhCWHQdw==", -1869554064),
      S.d("DnfR8F/vNo4pag==", 308521141),
      S.d("NDJElj/lEgbQPA==", 1690412544),
      S.d("lcsTz4uIoituRAX4", 1932127191),
      S.d("0nbV1SrSMB3c2hhSXJw=", -1730639757),
      S.d("PiInIwnkwxilepdCPM4=", 244477780),
      S.d("+he4shtbY6CdUa4cOIy70yRj1o1wk5RiqJZ8Hg==", -1556285940)
   };

   public Recovered_19(Configuration var1) {
      super(
         var1,
         S.d("Ez93UJw5h09PzEj/yL41B7ahg34=", 496883679),
         S.d("IOnaf8ffwEApOKdAaaE=", -604801090),
         S.d("Eb9dkTDYdiE/hBbi2Z1Oju07Q0O1v413vRVF00dxDfaS1G7qYmyYZQr7bFSYePAGVjIL22p6xT7yr93YM0bAcPY8qEvv/BsxY98=", -678838222)
      );
      this.partOf(Recovered_1i.master(var1));
      instance = this;
   }

   public static boolean onClick(C_87711245 var0, int var1, int var2, int var3) {
      Recovered_19 var4 = instance;
      Minecraft var5 = Minecraft.m_20213497();
      if (var4 != null
         && var4.on()
         && var2 == 0
         && var3 == 0
         && var1 >= 0
         && var5.f_28396371 != null
         && var0.f_76651046 instanceof C_04419417
         && BedWarsGame.running()) {
         C_04419417 var6 = (C_04419417)var0.f_76651046;
         C_43616774 var7 = var6.m_95200425();
         if (var1 < var7.m_54518913() && isShop(var7)) {
            var5.f_17639899.m_01117962(var6.f_66294390, var1, 2, 3, var5.f_28396371);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean itemShopSlot(C_87711245 var0, C_12356698 var1) {
      if (var1 != null && var0.f_76651046 instanceof C_04419417 && BedWarsGame.running()) {
         C_43616774 var2 = ((C_04419417)var0.f_76651046).m_95200425();
         if (var1.f_76989145 == var2 && isShop(var2)) {
            String var3 = C_49122968.m_43649046(var2.m_33641726().m_30058393()).toLowerCase(Locale.ROOT);
            return !var3.contains(S.d("jbzXQq8J2Ni422dAOFr9Cw==", 153967266));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean isShop(C_43616774 var0) {
      String var1 = C_49122968.m_43649046(var0.m_33641726().m_30058393()).toLowerCase(Locale.ROOT);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }
}
