package com.snowy.z;

import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_24654288.C_25850426;

public final class Recovered_42 {
   private static boolean cleared;

   public static boolean cancelPlaceWhileMining() {
      if (!Recovered_37.itemUseFixOn()) {
         return false;
      }

      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_28396371 != null && var0.f_58088711 != null && var0.f_70816363 == null && var0.f_58088711.f_16700522.m_70603120()) {
         C_88708284 var1 = var0.f_28396371.m_68650840();
         if (var1 != null && var1.m_23235460() instanceof C_71827890) {
            C_24654288 var2 = var0.f_81460813;
            return var2 != null && var2.f_92820457 == C_25850426.f_13890456;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void before() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_17639899 != null) {
         if (cleared) {
            GameAccess.setHittingBlock(var0.f_17639899, true);
            cleared = false;
         }

         if (Recovered_37.itemUseFixOn() && GameAccess.hittingBlock(var0.f_17639899)) {
            GameAccess.setHittingBlock(var0.f_17639899, false);
            cleared = true;
         }
      }
   }

   public static void after() {
      if (cleared) {
         Minecraft var0 = Minecraft.m_20213497();
         if (var0.f_17639899 != null) {
            GameAccess.setHittingBlock(var0.f_17639899, true);
         }

         cleared = false;
      }
   }

   public static boolean onPacketSend(C_03562565<?> var0) {
      if (Recovered_37.itemUseFixOn() && var0 instanceof C_18902094) {
         Minecraft var1 = Minecraft.m_20213497();
         return var1.f_28396371 != null && var1.f_58088711 != null && var1.f_70816363 == null && var1.f_58088711.f_16700522.m_70603120()
            ? ((C_18902094)var0).m_16292275() != 255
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
