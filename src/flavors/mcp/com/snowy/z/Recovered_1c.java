package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_1c {
   private static boolean cleared;

   public static boolean cancelPlaceWhileMining() {
      if (!Recovered_17.itemUseFixOn()) {
         return false;
      }

      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.thePlayer != null && var0.gameSettings != null && var0.currentScreen == null && var0.gameSettings.keyBindAttack.isKeyDown()) {
         ItemStack var1 = var0.thePlayer.getHeldItem();
         if (var1 != null && var1.getItem() instanceof ItemBlock) {
            MovingObjectPosition var2 = var0.objectMouseOver;
            return var2 != null && var2.typeOfHit == MovingObjectType.BLOCK;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void before() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.playerController != null) {
         if (cleared) {
            GameAccess.setHittingBlock(var0.playerController, true);
            cleared = false;
         }

         if (Recovered_17.itemUseFixOn() && GameAccess.hittingBlock(var0.playerController)) {
            GameAccess.setHittingBlock(var0.playerController, false);
            cleared = true;
         }
      }
   }

   public static void after() {
      if (cleared) {
         Minecraft var0 = Minecraft.getMinecraft();
         if (var0.playerController != null) {
            GameAccess.setHittingBlock(var0.playerController, true);
         }

         cleared = false;
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      if (Recovered_17.itemUseFixOn() && var0 instanceof C08PacketPlayerBlockPlacement) {
         Minecraft var1 = Minecraft.getMinecraft();
         return var1.thePlayer != null && var1.gameSettings != null && var1.currentScreen == null && var1.gameSettings.keyBindAttack.isKeyDown()
            ? ((C08PacketPlayerBlockPlacement)var0).getPlacedBlockDirection() != 255
            : false;
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         after();
      }
   }
}
