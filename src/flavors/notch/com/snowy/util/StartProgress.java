package com.snowy.util;

public final class StartProgress {
   private static volatile StartProgress.Sink sink;

   private StartProgress() {
   }

   public static void watch(StartProgress.Sink var0) {
      sink = var0;
   }

   public static void step(int var0, String var1) {
      StartProgress.Sink var2 = sink;
      if (var2 != null) {
         try {
            var2.step(var0, var1);
         } catch (Throwable var4) {
         }
      }
   }

   public interface Sink {
      void step(int var1, String var2);
   }
}
