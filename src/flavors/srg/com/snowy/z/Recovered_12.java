package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class Recovered_12 {
   public static final int WINDOW_TICKS = 10;
   public static final int FOLLOW_UPS = 2;
   private static final int NONE = -536870912;
   private final Map<Integer, Recovered_12.Target> targets = new HashMap<>();

   public Recovered_12.Decision decide(
      int var1, int var2, double var3, double var5, boolean var7, boolean var8, boolean var9, int var10, int var11, boolean var12, int var13
   ) {
      Recovered_12.Decision var14 = new Recovered_12.Decision();
      Recovered_12.Target var15 = this.targets.get(var1);
      if (var15 != null && var15.landedTick != -536870912) {
         var15.seenTick = var2;
         var14.ticksLeft = 10 - (var2 - var15.landedTick);
         if (var14.ticksLeft <= 0) {
            var14.reason = S.d("2GmW+zL14zaJGKY3X0mVHTKft0MOqVZjILBvAey1cGBCoWseiLqSkaotgyFSaA==", -326752087);
            return var14;
         } else if (var9) {
            var14.reason = S.d("yiwf9DYJIgOrgqSAXc6XQ1aR2cp26xiy8PO9ViGlrDP8EAFFNq6gbOyGV2+UgLX1pmYQ7QIXpaGvTIWXHOAnakns/yATaBCfTCZf8kHGTQbhww==", -1813901168);
            return var14;
         } else if (var12 && var2 - var15.landedTick <= 2) {
            var14.reason = S.d(
               "nRoHYiWgyTL6A1mhW2Y1wDgCQm07Lv8I7qQWiN9r76Uwf2lsrRPnMxXvHGvtBMXtriLXtg9b8yelc8F4nDSpksCIA2+lxg2tU7sEdu2pVs7q88+OgGuhan8g9Yoze3pVrRPPtZSu",
               993849778
            );
            return var14;
         } else {
            boolean var16 = var15.flinchTick > var15.landedTick;
            if (!var16 && var2 - var15.landedTick >= var13) {
               var14.reason = var13 > 0
                  ? S.d(
                     "68yMx+igHg2EyWQiN/GtgSXy0gBpSrWQ6YLTCGHxyEyY68BQzAw1MfiB1Cy68NPyHxHoigxb+v1rySFCCNKY0eykdu+ZiKQ3ZhPiwABu+3L0gdMXkQcA8FC3XY6nBqQ7+27B7jKs4jrzk2uX6Xoxy26ygZE=",
                     21642781
                  )
                  : S.d(
                     "SWyq/bVgLb/WJSNivJ62/9je8MlgKewAC3QmQ8rFlntHLAUhMYSYvc4IzPBWDHpV5xmihKJDCnqqCVfjzlWPppr21XTdbiLF546x/Jj90x5DRjvrFacJz1Raicb4+9BxCUVdQHqS",
                     -300570022
                  );
               return var14;
            } else if (var2 - var15.landedTick >= Math.min(var10, 10)) {
               var14.reason = S.d("dw1JecDEdqQfu4+L//OLeLq1a+hiOgN8Lbf7aw==", -46538855);
               return var14;
            } else if (var8 && var7 && !var15.landedCrit) {
               var14.reason = S.d(
                  "vqq97xxL1aiHqsrWMXGngkg/h8reksK80eWKVWcd0s7b4+PPkaL+d35Of3PolrNiwDzkGVhSpAxGdwqLtDwoeJPie2lvkx1YIgrvxZzjhnm+Rdq3vGaPmR+Q0Ly8iqjl9nN201RclDJDBiN+",
                  -1144471456
               );
               return var14;
            } else if (var14.ticksLeft > var11) {
               var14.reason = S.d("G5iHD54/KzmUlKcCY4wi9Hk2hePcN5CcoTKzjw9J8vy2a4nddM/B/CWhv5A=", -1539577504)
                  + var14.ticksLeft
                  + S.d("oZbWF9n6uus+21g3MOxKUlsbHOTGLiyEvG/qXUEoZgnPWBW07nlrmD75psFViAWo+9v6yLXKn/prGQ5lPAlJjA==", -1969563336);
               return var14;
            } else {
               var14.hold = true;
               var14.reason = !var16
                  ? S.d(
                     "rvdXa1lLE+rR3xSFlGbunHaTh3oZxH7EjYvk+oaLcK6F5XlnQ9BPPPePet/vC4U7dOB1Ivc2Vds2gykZFXq5D1GPKFO8nVd7k2HEmhqFxwTDFNgDsW0t0bqxJ7OGsr4yDTc9Tg==",
                     -1397970146
                  )
                  : S.d("zHgc/TaLw7gcVXuvOM04l6QPrXnjb1lMd7eQddvt", -1134292453)
                     + var14.ticksLeft
                     + S.d("swQLAuN7qP1iGQ==", 1463115806)
                     + (var14.ticksLeft == 1 ? "" : S.d("7so=", -445265754))
                     + S.d("KJ5tTn9EhCn5AoESNEYyg7wWIQCJXccY20vVTsZJ+LSUUjKQXjXClKKkn2AL3w==", -300301034);
               return var14;
            }
         }
      } else {
         var14.reason = S.d("8AdodDzQL9F6jAjD+QhDUYL1", 887234388);
         return var14;
      }
   }

   public boolean attacked(int var1, int var2, boolean var3) {
      Recovered_12.Target var4 = this.targets.get(var1);
      if (var4 == null) {
         var4 = new Recovered_12.Target();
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
      Recovered_12.Target var3 = this.targets.get(var1);
      return var3 != null && var3.landedTick != -536870912 ? var2 - var3.landedTick : -1;
   }

   public boolean confirmed(int var1) {
      Recovered_12.Target var2 = this.targets.get(var1);
      return var2 != null && var2.landedTick != -536870912 && var2.flinchTick > var2.landedTick;
   }

   public void flinched(int var1, int var2) {
      Recovered_12.Target var3 = this.targets.get(var1);
      if (var3 != null) {
         var3.flinchTick = var2;
      }
   }

   public void prune(int var1) {
      Iterator var2 = this.targets.values().iterator();

      while (var2.hasNext()) {
         if (var1 - ((Recovered_12.Target)var2.next()).seenTick > 200) {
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
