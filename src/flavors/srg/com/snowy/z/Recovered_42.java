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

public final class Recovered_42 {
   private static boolean cleared;

   public static boolean cancelPlaceWhileMining() {
      if (!Recovered_37.itemUseFixOn()) {
         return false;
      }

      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71439_g != null && var0.field_71474_y != null && var0.field_71462_r == null && var0.field_71474_y.field_74312_F.func_151470_d()) {
         ItemStack var1 = var0.field_71439_g.func_70694_bm();
         if (var1 != null && var1.func_77973_b() instanceof ItemBlock) {
            MovingObjectPosition var2 = var0.field_71476_x;
            return var2 != null && var2.field_72313_a == MovingObjectType.BLOCK;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void before() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71442_b != null) {
         if (cleared) {
            GameAccess.setHittingBlock(var0.field_71442_b, true);
            cleared = false;
         }

         if (Recovered_37.itemUseFixOn() && GameAccess.hittingBlock(var0.field_71442_b)) {
            GameAccess.setHittingBlock(var0.field_71442_b, false);
            cleared = true;
         }
      }
   }

   public static void after() {
      if (cleared) {
         Minecraft var0 = Minecraft.func_71410_x();
         if (var0.field_71442_b != null) {
            GameAccess.setHittingBlock(var0.field_71442_b, true);
         }

         cleared = false;
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      if (Recovered_37.itemUseFixOn() && var0 instanceof C08PacketPlayerBlockPlacement) {
         Minecraft var1 = Minecraft.func_71410_x();
         return var1.field_71439_g != null && var1.field_71474_y != null && var1.field_71462_r == null && var1.field_71474_y.field_74312_F.func_151470_d()
            ? ((C08PacketPlayerBlockPlacement)var0).func_149568_f() != 255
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
