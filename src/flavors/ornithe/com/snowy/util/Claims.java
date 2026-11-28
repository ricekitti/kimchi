package com.snowy.util;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Claims {
   private static final List<Claims.Entry> ENTRIES = new CopyOnWriteArrayList<>();

   private Claims() {
   }

   public static void register(Object var0, int var1, Claims.Holder var2) {
      ENTRIES.add(new Claims.Entry(var0, var1, var2));
   }

   public static boolean blocked(Object var0, int var1, Claims.Resource var2) {
      for (Claims.Entry var4 : ENTRIES) {
         if (var4.owner != var0 && var4.priority > var1 && var4.holder.holds(var2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean blocked(Object var0, Claims.Resource var1) {
      return blocked(var0, priorityOf(var0), var1);
   }

   public static boolean held(Claims.Resource var0) {
      for (Claims.Entry var2 : ENTRIES) {
         if (var2.holder.holds(var0)) {
            return true;
         }
      }

      return false;
   }

   private static int priorityOf(Object var0) {
      for (Claims.Entry var2 : ENTRIES) {
         if (var2.owner == var0) {
            return var2.priority;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static final class Entry {
      final Object owner;
      final int priority;
      final Claims.Holder holder;

      Entry(Object var1, int var2, Claims.Holder var3) {
         this.owner = var1;
         this.priority = var2;
         this.holder = var3;
      }
   }

   public interface Holder {
      boolean holds(Claims.Resource var1);
   }

   public enum Resource {
      LOOK,
      SLOT,
      ATTACK,
      CLICKS;
   }
}
