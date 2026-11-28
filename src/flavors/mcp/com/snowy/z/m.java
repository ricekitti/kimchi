package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class m {
   public static final int WINDOW_TICKS = 10;
   public static final int FOLLOW_UPS = 2;
   private static final int NONE = -536870912;
   private final Map<Integer, m.Target> targets = new HashMap<>();

   public m.Decision decide(
      int var1, int var2, double var3, double var5, boolean var7, boolean var8, boolean var9, int var10, int var11, boolean var12, int var13
   ) {
      m.Decision var14 = new m.Decision();
      m.Target var15 = this.targets.get(var1);
      if (var15 != null && var15.landedTick != -536870912) {
         var15.seenTick = var2;
         var14.ticksLeft = 10 - (var2 - var15.landedTick);
         if (var14.ticksLeft <= 0) {
            var14.reason = S.d("Jk3bZw5+cqZ2EdC9fY0HN8c4TNX/fa7O4aIfsA/7vR1mn3hl4llNZW/l0K9A8Q==", -2033572396);
            return var14;
         } else if (var9) {
            var14.reason = S.d("zu/MZXdB6jM20c83qveC5MiCtl9FXAhgCMaLRCPXIHG8zPXm+CJW7EfYeU26Olq9ImUoTSRmcLNbMQPe9KTWj00zfHF4VPzcvyaqOivxBKr9Yg==", -626155442);
            return var14;
         } else if (var12 && var2 - var15.landedTick <= 2) {
            var14.reason = S.d(
               "Q/NYAPHr8Z/yOnpRNoaBwK2hanskaWbzELmB01i+xvyEbetcUrMA3wDYZ3lqMhyivXWY03qiAVQbEhLibkwcbO+NXSM6u/IE5amY7FaVzDgK/qmyoa/IwKLzbJwo58GlBYgg09gs",
               603974396
            );
            return var14;
         } else {
            boolean var16 = var15.flinchTick > var15.landedTick;
            if (!var16 && var2 - var15.landedTick >= var13) {
               var14.reason = var13 > 0
                  ? S.d(
                     "i9c/biTPRg3HetaQ8q7arg51JU57Pr4X8g95+0pfxy1LKsz6PTcaI1izIUago58ecHFTQJK1vMTbixvsbOIlGTqftYJUh4JEuHh1whT6/z2hgfISufU2wHZy5L3tkAhT2/K0cAJyI5mLMOXQxo/Y3brcABI=",
                     -970462448
                  )
                  : S.d(
                     "y7JOCW1ENGpgxcx55tc1jTFZh/u6xWjU/HbrWwaT6GFhe9LFGMLL7iQ94fbtbesDBQP1ndNuzqWSTAh+qAfuQjcQ5yU1yTY9MtZfsOZRt4sGCjrCg4ACAek+LGG3c4zcP5lBFWlt",
                     34422438
                  );
               return var14;
            } else if (var2 - var15.landedTick >= Math.min(var10, 10)) {
               var14.reason = S.d("uIf8eAxaZ/hN1uvvx06bufBRfAeJ2XjBYJFSgg==", 1521122782);
               return var14;
            } else if (var8 && var7 && !var15.landedCrit) {
               var14.reason = S.d(
                  "1F/2q2oiZyYgIvtqLyXQew4+aBTISaPfInqR5mOiMMQHC0ZHWPEt14rLz7shiiYEocj7NUjAZ5RgPYAuLY6+X7rG8rPt3qN2/7PmK6dzUZtDZ+xl0nzRRM71YIt9eNtsWMlG4rqcYNLcub2j",
                  698026480
               );
               return var14;
            } else if (var14.ticksLeft > var11) {
               var14.reason = S.d("XTtRL+sboIKQlXL3VHfGgRnOepSJoC01aKjKsQt9LakyFMB9YJdQXZT/Aws=", -1163640575)
                  + var14.ticksLeft
                  + S.d("4xc0UqS0jXCxPPojZEkoa+vniKYAVOgrVfYy+VH2ItpIVStofsSdFFuml53dFap3vJhCUVaPO5pJdcQSCd1x6g==", 2070371989);
               return var14;
            } else {
               var14.hold = true;
               var14.reason = !var16
                  ? S.d(
                     "JWcrAS+djrKYMeRV7FSry9Y4QGPrMUOG4fbMJSR40gjTyTm1bBIs5cetFdArGqSJ+CYHQtcjAtyUD3ct9+SDOn8ttI2dyu1J/dHYwDVrVcBps34XmebcePF+AoanoyWxPj1LLw==",
                     -526860005
                  )
                  : S.d("q9gql7JDYvwIEGe+3lBIhUmiMl801WGBJQsYjJbA", -1856016751)
                     + var14.ticksLeft
                     + S.d("djBhiRm5rqcuSA==", 590602687)
                     + (var14.ticksLeft == 1 ? "" : S.d("8I8=", 1218367639))
                     + S.d("IzW7yynNjD+XanX14QC/QsYystrbrYyLX7DD2j7kwYcqDaDYHQaMShjR7DCuyQ==", 1100234229);
               return var14;
            }
         }
      } else {
         var14.reason = S.d("7ZwF3jyI/CC04hkYQ0cRk1//", 1479446468);
         return var14;
      }
   }

   public boolean attacked(int var1, int var2, boolean var3) {
      m.Target var4 = this.targets.get(var1);
      if (var4 == null) {
         var4 = new m.Target();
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
      m.Target var3 = this.targets.get(var1);
      return var3 != null && var3.landedTick != -536870912 ? var2 - var3.landedTick : -1;
   }

   public boolean confirmed(int var1) {
      m.Target var2 = this.targets.get(var1);
      return var2 != null && var2.landedTick != -536870912 && var2.flinchTick > var2.landedTick;
   }

   public void flinched(int var1, int var2) {
      m.Target var3 = this.targets.get(var1);
      if (var3 != null) {
         var3.flinchTick = var2;
      }
   }

   public void prune(int var1) {
      Iterator var2 = this.targets.values().iterator();

      while (var2.hasNext()) {
         if (var1 - ((m.Target)var2.next()).seenTick > 200) {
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
