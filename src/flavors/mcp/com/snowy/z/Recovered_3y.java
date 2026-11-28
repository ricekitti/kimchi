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

public final class Recovered_3y extends Mod {
   private static Recovered_3y instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("xdLpp9u2vJ7GIF21uctw/bIZ", -971065432),
      S.d("R1R3BqICNO8lJ7Z5q0axBWL2wjWeVSFZhnQfNyWaf3Q=", 469438621),
      S.d("8L+237wN3owhjbSG", 1425562326),
      S.d("Vw4kZOSO4DNdkA==", 131789973),
      S.d("oWQvTLR5DMz8+g==", -1038074282),
      S.d("WOP+oATguLMJAw==", 1880272143),
      S.d("N+jbDjmCs6dOUD3a", 458583241),
      S.d("aZHq7X6IlG80AOAUyeo=", -2074556465),
      S.d("MCA+zbw9e8Q6FS/+Fjc=", 1901603123),
      S.d("Xpd/W0Y+WCBB01nCECUo8CE8L8woZrRgYrbUnA==", -1695292817)
   };

   public Recovered_3y(Configuration var1) {
      super(
         var1,
         S.d("juJDKg5Iu4Hq9TzInK+rK3avGlU=", -1158634058),
         S.d("EFtNmLMdBLpin82HuBE=", -2118615364),
         S.d("yOA4VgDV1UmQM5pbLFSoXfMqpEQoJQmQ09sIutTjewcXgoevJT2Bw7C87GrHy7FVoOx8EWk0QiWrsZVFeBkUjraLSEWOg3CCK6A=", 1244591986)
      );
      this.partOf(Recovered_2b.master(var1));
      instance = this;
   }

   public static boolean onClick(GuiContainer var0, int var1, int var2, int var3) {
      Recovered_3y var4 = instance;
      Minecraft var5 = Minecraft.getMinecraft();
      if (var4 != null
         && var4.on()
         && var2 == 0
         && var3 == 0
         && var1 >= 0
         && var5.thePlayer != null
         && var0.inventorySlots instanceof ContainerChest
         && BedWarsGame.running()) {
         ContainerChest var6 = (ContainerChest)var0.inventorySlots;
         IInventory var7 = var6.getLowerChestInventory();
         if (var1 < var7.getSizeInventory() && isShop(var7)) {
            var5.playerController.windowClick(var6.windowId, var1, 2, 3, var5.thePlayer);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean itemShopSlot(GuiContainer var0, Slot var1) {
      if (var1 != null && var0.inventorySlots instanceof ContainerChest && BedWarsGame.running()) {
         IInventory var2 = ((ContainerChest)var0.inventorySlots).getLowerChestInventory();
         if (var1.inventory == var2 && isShop(var2)) {
            String var3 = EnumChatFormatting.getTextWithoutFormattingCodes(var2.getDisplayName().getUnformattedText()).toLowerCase(Locale.ROOT);
            return !var3.contains(S.d("YyHxEppNEY/kGjUmL8OBNA==", -1589627249));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean isShop(IInventory var0) {
      String var1 = EnumChatFormatting.getTextWithoutFormattingCodes(var0.getDisplayName().getUnformattedText()).toLowerCase(Locale.ROOT);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }
}
