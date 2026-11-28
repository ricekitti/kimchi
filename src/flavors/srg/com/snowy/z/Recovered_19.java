package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.util.EnumChatFormatting;

public final class Recovered_19 extends Mod {
   private static Recovered_19 instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("x/s0NwtoF64ZCLUDyM6gRBeq", -1427026203),
      S.d("zktR3KOPlNncGapz5Wqxe5jdBYzldxlgsMur+W3wgXA=", -2022511964),
      S.d("e9LKiWD5D0qzSD40", -1015503049),
      S.d("azTuF648fRSxuQ==", -1563068672),
      S.d("fQUbjSPwvJH2eA==", 62917284),
      S.d("4G7HwlPzrQhAjw==", -1748216788),
      S.d("WeKYLfZZC+0OLe/9", 1550127483),
      S.d("GafnZNJdGgQ+rxQrJwM=", 1097850395),
      S.d("7bDuuoeTtRaZO2nLoi4=", -1410117372),
      S.d("a+/2ukvbg+s/KkC9rMMRDAufA2RdGCf9f1AG/A==", 1228892638)
   };

   public Recovered_19(Configuration var1) {
      super(
         var1,
         S.d("+gBZMcxWucAPuVDtBRdmXqom+Ik=", -864816784),
         S.d("AwwuGa0DgsBaBgoKstU=", 582294389),
         S.d("CD+RW073McD9/afbJIfXuFGnka2zx+p9RaUqDY5hWrt8Gr7AldPIAlwZNfJY5/SfL6oe5Wwek0sOQhe28z5gFUYeVwQRqWGYkjY=", -120657525)
      );
      this.partOf(Recovered_1i.master(var1));
      instance = this;
   }

   public static boolean onClick(GuiContainer var0, int var1, int var2, int var3) {
      Recovered_19 var4 = instance;
      Minecraft var5 = Minecraft.func_71410_x();
      if (var4 != null
         && var4.on()
         && var2 == 0
         && var3 == 0
         && var1 >= 0
         && var5.field_71439_g != null
         && var0.field_147002_h instanceof ContainerChest
         && BedWarsGame.running()) {
         ContainerChest var6 = (ContainerChest)var0.field_147002_h;
         IInventory var7 = var6.func_85151_d();
         if (var1 < var7.func_70302_i_() && isShop(var7)) {
            var5.field_71442_b.func_78753_a(var6.field_75152_c, var1, 2, 3, var5.field_71439_g);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean itemShopSlot(GuiContainer var0, Slot var1) {
      if (var1 != null && var0.field_147002_h instanceof ContainerChest && BedWarsGame.running()) {
         IInventory var2 = ((ContainerChest)var0.field_147002_h).func_85151_d();
         if (var1.field_75224_c == var2 && isShop(var2)) {
            String var3 = EnumChatFormatting.func_110646_a(var2.func_145748_c_().func_150260_c()).toLowerCase(Locale.ROOT);
            return !var3.contains(S.d("NjL/d/KG/dsZr1s7kc5jAw==", 1339229394));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean isShop(IInventory var0) {
      String var1 = EnumChatFormatting.func_110646_a(var0.func_145748_c_().func_150260_c()).toLowerCase(Locale.ROOT);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }
}
