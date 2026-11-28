package com.snowy.util;

import com.snowy.z.Recovered_2t;

public final class TickActions {
   private static boolean attacked;
   private static boolean dug;
   private static boolean placed;
   private static boolean swapped;
   private static boolean swung;
   private static int attacksSent;

   private TickActions() {
   }

   public static void sent(ff<?> var0) {
      if (var0 instanceof ip) {
         attacked = false;
         dug = false;
         placed = false;
         swapped = false;
         swung = false;
      } else if (var0 instanceof in) {
         attacked = true;
         attacksSent++;
         Recovered_2t.onAttackSent((in)var0);
      } else if (var0 instanceof ir) {
         dug = true;
      } else if (var0 instanceof ja) {
         placed = true;
      } else if (var0 instanceof iv) {
         swapped = true;
      } else if (var0 instanceof iy) {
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
