package com.snowy.util;

import com.snowy.z.Recovered_2s;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;

public final class TickActions {
   private static boolean attacked;
   private static boolean dug;
   private static boolean placed;
   private static boolean swapped;
   private static boolean swung;
   private static int attacksSent;

   private TickActions() {
   }

   public static void sent(Packet<?> var0) {
      if (var0 instanceof C03PacketPlayer) {
         attacked = false;
         dug = false;
         placed = false;
         swapped = false;
         swung = false;
      } else if (var0 instanceof C02PacketUseEntity) {
         attacked = true;
         attacksSent++;
         Recovered_2s.onAttackSent((C02PacketUseEntity)var0);
      } else if (var0 instanceof C07PacketPlayerDigging) {
         dug = true;
      } else if (var0 instanceof C08PacketPlayerBlockPlacement) {
         placed = true;
      } else if (var0 instanceof C09PacketHeldItemChange) {
         swapped = true;
      } else if (var0 instanceof C0APacketAnimation) {
         swung = true;
      }

      ServerSprint.sent(var0);
   }

   public static int attacksSent() {
      return attacksSent;
   }

   public static boolean attacked() {
      return attacked;
   }

   public static boolean swapped() {
      return swapped;
   }

   public static boolean busy() {
      return attacked || dug || placed;
   }

   public static boolean acted() {
      return attacked || dug || placed || swung;
   }
}
