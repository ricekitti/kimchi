package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class Recovered_11 {
   public static final int WINDOW_TICKS = 10;
   public static final int FOLLOW_UPS = 2;
   private static final int NONE = -536870912;
   private final Map<Integer, Recovered_11.Target> targets = new HashMap<>();

   public Recovered_11.Decision decide(
      int var1, int var2, double var3, double var5, boolean var7, boolean var8, boolean var9, int var10, int var11, boolean var12, int var13
   ) {
      Recovered_11.Decision var14 = new Recovered_11.Decision();
      Recovered_11.Target var15 = this.targets.get(var1);
      if (var15 != null && var15.landedTick != -536870912) {
         var15.seenTick = var2;
         var14.ticksLeft = 10 - (var2 - var15.landedTick);
         if (var14.ticksLeft <= 0) {
            var14.reason = S.d("MTieERnDY9tPqcILTDQuW8kf7ChoB5Oqbfr7S/XZwY7l5qUdkb3k29j7cvl7Nw==", -135555161);
            return var14;
         } else if (var9) {
            var14.reason = S.d("sMeHWHNaK/FE3ltNfeU7C3ulTAc2M2LjjGu9/apyj19R2v1jpu4CImJkIEeoCufcOPox7HVHg7CSIRC9jAEZlZQJT5a4XDVNQoOLCJ3TVwT6VA==", -441384580);
            return var14;
         } else if (var12 && var2 - var15.landedTick <= 2) {
            var14.reason = S.d(
               "frUXBP0HjJiGi8mRCMQUmkiEgzVky2KTGI0Nik+Mxxzhb28EKNDVo6v1UG0ibEkA9+U86pCycjx/veUoSWlW8ZljIdLZxGFPdOrQAFNq7Piyj/OLILmMMKzqtdywJDA1FlKMsAzn",
               1396994274
            );
            return var14;
         } else {
            boolean var16 = var15.flinchTick > var15.landedTick;
            if (!var16 && var2 - var15.landedTick >= var13) {
               var14.reason = var13 > 0
                  ? S.d(
                     "RT6VI+EK+jtFUfTWol2P3pgMdOmARaomi9qFpXlov4YeqdlpQzf9swItuPqY8NvzIMxNXIehFkJRQvthS1WdM6waiMFmtOvdTZtW3kzz0XFNGY5XHh1pUikBroq2UywriHAWpb6s8bqfbaqXetR2lrkkWlc=",
                     -458455369
                  )
                  : S.d(
                     "faUL7Mj/10j0YC1xKtSLJgITmgMcpsEBhUeAGn5dfww/oNfH+kgWcpjnUxvtBPITH1T/h1yKssPqwwYybfAcz0rHympPbAHAi+7Af/TI4zbcQrYqY2M0WcVZY9VMw4N9Xs5XCKdo",
                     1631629284
                  );
               return var14;
            } else if (var2 - var15.landedTick >= Math.min(var10, 10)) {
               var14.reason = S.d("q3vIpjZJDBK5fYBDAAaF4HtIMwoAoYjLx/Wc2A==", 867348353);
               return var14;
            } else if (var8 && var7 && !var15.landedCrit) {
               var14.reason = S.d(
                  "aJVFiJ/WSxfnKJQ1PCZghMidJEJare9A87OGvq9S1cK8KcsZIeLxbGi8Ci5Da5a5xMs5ukFRhvt2/llaVm04vwNquxeWtuWuiF2w5nm/C0wRJSHXntor8MkBWmwUywQ2Hs43JpSa0JV6el0R",
                  -394489442
               );
               return var14;
            } else if (var14.ticksLeft > var11) {
               var14.reason = S.d("cDqkMdarGV7pLW2yOZV6ElQOuzKemUI2iH3MlljHY/Jilr9fa6E3dHYSchA=", 1881625317)
                  + var14.ticksLeft
                  + S.d("AZWpHHzmdxIN9hfgDKNzPpjYn/zF3VyzjRfYFZYNh9L7RPIon/PNtKO0DbjgBTMqfEqGxO8h2du6w7+UvouwgQ==", -1357994710);
               return var14;
            } else {
               var14.hold = true;
               var14.reason = !var16
                  ? S.d(
                     "MpMEzlk0UsdWtrqT/h57YVdqskgi/stdUZMRH57N7mP1xIbVAr8LOYVAOsGKL6sJeCJbyuwtfbhupDJqi307FUP6W5ACYtZorCayhJV/PrHEu65EaBI4JTEjQiXtKSLefF1TnQ==",
                     246970433
                  )
                  : S.d("l3U8uBemWzEGw87BhtVYsWL2Hq+BZVEPb4aJcUTb", 375546522)
                     + var14.ticksLeft
                     + S.d("AU6njN12l4xllA==", 638762408)
                     + (var14.ticksLeft == 1 ? "" : S.d("f8w=", -2018517327))
                     + S.d("vueM72KhOGvTK7/MxgfJ486YLDoX2FBnSBrQYY5r6p82keCWerBeI+KxOqBjGA==", 1549480089);
               return var14;
            }
         }
      } else {
         var14.reason = S.d("5zp3aRVlbcokV3LyoDZHCqt/", -1436832158);
         return var14;
      }
   }

   public boolean attacked(int var1, int var2, boolean var3) {
      Recovered_11.Target var4 = this.targets.get(var1);
      if (var4 == null) {
         var4 = new Recovered_11.Target();
         this.targets.put(var1, var4);
      }

      var4.seenTick = var2;
      if (var4.landedTick != -536870912 && var2 - var4.landedTick < 10) {
         if (var3) {
            var4.landedCrit = true;
         }

         return false;
      } else {
         var4.landedTick = var2;
         var4.landedCrit = var3;
         return true;
      }
   }

   public int sinceCounted(int var1, int var2) {
      Recovered_11.Target var3 = this.targets.get(var1);
      return var3 != null && var3.landedTick != -536870912 ? var2 - var3.landedTick : -1;
   }

   public boolean confirmed(int var1) {
      Recovered_11.Target var2 = this.targets.get(var1);
      return var2 != null && var2.landedTick != -536870912 && var2.flinchTick > var2.landedTick;
   }

   public void flinched(int var1, int var2) {
      Recovered_11.Target var3 = this.targets.get(var1);
      if (var3 != null) {
         var3.flinchTick = var2;
      }
   }

   public void prune(int var1) {
      Iterator var2 = this.targets.values().iterator();

      while (var2.hasNext()) {
         if (var1 - ((Recovered_11.Target)var2.next()).seenTick > 200) {
            var2.remove();
         }
      }
   }

   public void reset() {
      this.targets.clear();
   }

   public static final class Decision {
      public boolean hold;
      public int ticksLeft;
      public String reason = "";
   }

   private static final class Target {
      int landedTick = -536870912;
      boolean landedCrit;
      int flinchTick = -536870912;
      int seenTick;

      private Target() {
      }
   }
}
