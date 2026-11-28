package com.snowy.util;

import com.snowy.z.Recovered_2t;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_21412062;
import net.minecraft.unmapped.C_48895263;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_98608386;

public final class TickActions {
   private static boolean attacked;
   private static boolean dug;
   private static boolean placed;
   private static boolean swapped;
   private static boolean swung;
   private static int attacksSent;

   private TickActions() {
   }

   public static void sent(C_03562565<?> var0) {
      if (var0 instanceof C_20099658) {
         attacked = false;
         dug = false;
         placed = false;
         swapped = false;
         swung = false;
      } else if (var0 instanceof C_94816707) {
         attacked = true;
         attacksSent++;
         Recovered_2t.onAttackSent((C_94816707)var0);
      } else if (var0 instanceof C_98608386) {
         dug = true;
      } else if (var0 instanceof C_18902094) {
         placed = true;
      } else if (var0 instanceof C_21412062) {
         swapped = true;
      } else if (var0 instanceof C_48895263) {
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
