package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;

public final class Recovered_3e {
   public static final String CAT = S.d("5UrdSI2/qPZMtU9D0CdRky6L", 842579358);
   public static final String[] CATS = new String[]{
      S.d("s897RbB7V7fUsmKVWXv9gYp/", 1489487501),
      S.d("67uxOpr/qYc=", 2107806361),
      S.d("lHGaSmdx58BxfZ6pQ1M=", -1391073481),
      S.d("6irTazO4Q03JNJXexIuXjR1+mJHscgoG", 2072637331)
   };
   private static final String[] CAT_IDS = new String[]{
      S.d("i/2SI6vngpSG8eKW6SzukaPGM4wsAXs9RtdZrhdwh1+//TfRq04=", 791960549),
      S.d("o0S1vswhBV2XfOEXRW9cycbLaeE0gydf2fmgow==", 1030296157),
      S.d("YHo7NmBEKvQM/vhsTNY9PN+ybMBvWnXCCNSgJdwEm/3vag==", 1981457317),
      S.d("h3ImILLmFxw0QvuZGdNyXQpZHUEYzMfYS0iFSjZV3/L+Z18Ks+1jwjh2", -1409687753)
   };
   private static final int TEAMMATES = 0;
   private static final int BOTS = 1;
   private static final int ENEMIES = 2;
   private static final int ARMORSTANDS = 3;
   public static final String[] ITEMS = new String[]{
      S.d("JA9ohlwC7zg9Z+mw", 974104364),
      S.d("8GGaGwe66pA=", 2078467487),
      S.d("WwP6KBmv4AE=", -1236758487),
      S.d("ZrE35VT9vIN3pKXA", 635623208),
      S.d("ELL9/Qg/5oOdOHdslY5DIFOt1q5EqMkt1j8=", -358317244),
      S.d("NxxQzaR4WrSKnmmO", 1157938326),
      S.d("93vQACd/aySFQA==", -335822396)
   };
   private static final int WEAPON = 0;
   private static final int TOOL = 1;
   private static final int FIST = 2;
   private static final int BUCKET = 3;
   private static final int FLINT = 4;
   private static final int COBWEB = 5;
   private static final int OTHER = 6;
   private static Recovered_3e instance;
   private final Property enabled;
   private final Property requireUse;
   private final Property[][] gate = new Property[CATS.length][ITEMS.length];

   public Recovered_3e(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("lIl/0p81+rH6qoyZTd4jQeGy", -1422468479),
         S.d("ex6+sib3By0QNZlUFWY=", 1388944218),
         false,
         S.d(
            "RY4My+4KE3c3KDPPrQGSfOxWdUjYtbLMnOjkcYz5ipzOPE4JwKMCMcgZy7ysj+RYkfK21S+6gNPOebdXaLzaWHFv+wzD1MDOUurVXidbK7lC1g+cs4IjnOMwKHxqs2BQBaPTC0KqtWk=",
            -1780318932
         )
      );
      this.requireUse = var1.get(
         S.d("RojG9YySHdsZ7+UiL8Z5qYZU", 1568946811),
         S.d("2cxNr2BJ8W9TNSnawOQTAX6nfw2X6fMI2hClm6Nvz4o=", 2042476328),
         false,
         S.d("NeMQ4ElPpR0aoaZ0+5/8JQ/R2e+KShTN60ll5GalGhXrjQljKvjRJ5JBAAzy5s5aqSYRyqsnpl2YlAft12o=", 962068575)
      );
      var1.getCategory(S.d("ASyr6SOQ5usN+4viLy92FCca", 1165043476)).remove(S.d("pkNa/VQECbNjA9cOdOVieiLg", -2027814871));

      for (int var2 = 0; var2 < CATS.length; var2++) {
         Property var3 = var1.getCategory(CAT_IDS[var2]).remove(S.d("y/DgBWfibVjTiQ==", 1493172052));

         for (int var4 = 0; var4 < ITEMS.length; var4++) {
            this.gate[var2][var4] = var1.get(
               CAT_IDS[var2],
               ITEMS[var4],
               var4 != 0 || var3 == null || var3.getBoolean(),
               S.d("2AblibLAki27IWLxciHpAWzsftio1E+tpz7XPbzeiVc=", 997175261)
                  + CATS[var2].toLowerCase()
                  + S.d("WIDRCszH1u/x+A2dTuv/L6OCBaFw0hcdG/dUcD4/", 1609776552)
                  + article(ITEMS[var4])
                  + (var4 == 0 ? S.d("15gtghZg4nNjfiwKFYa58LNA/e8Lhfqty/c0eMLcXvdeynJR9OKJnrn4PwM=", 861883822) : S.d("NZQ=", -224697188))
            );
         }
      }
   }

   private static String article(String var0) {
      if (S.d("ewJbSMb90po=", -1463122766).equals(var0)) {
         return S.d("xTVJ2dQS3MDxXPa3ZPs=", 100659452);
      }

      char var1 = Character.toLowerCase(var0.charAt(0));
      boolean var2 = var1 == 'a' || var1 == 'e' || var1 == 'i' || var1 == 'o' || var1 == 'u';
      return (var2 ? S.d("tByOqeL3", -331414528) : S.d("7jrCQQ==", 516486574)) + var0.toLowerCase();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireUseProp() {
      return this.requireUse;
   }

   public Property[][] gates() {
      return this.gate;
   }

   private static int itemIndex(zx var0) {
      if (var0 == null) {
         return 2;
      } else {
         zw var1 = var0.b();
         if (Weapons.isWeapon(var0)) {
            return 0;
         } else if (var1 instanceof aag || var1 instanceof yl || var1 instanceof aaq || var1 instanceof zv || var1 instanceof aap) {
            return 1;
         } else if (var1 instanceof yv) {
            return 3;
         } else if (var1 instanceof zr) {
            return 4;
         } else {
            return var1 instanceof yo && ((yo)var1).d() == afi.G ? 5 : 6;
         }
      }
   }

   private static int catIndex(ave var0, wn var1) {
      if (Bots.isBot(var0, var1)) {
         return 1;
      } else {
         return Teams.isTeammate(var0, var1) ? 0 : 2;
      }
   }

   public static void afterMouseOver(ave var0) {
      Recovered_3e var1 = instance;
      if (var1 != null && var1.enabled.getBoolean()) {
         if (var0 != null && var0.h != null && var0.f != null) {
            auh var2 = var0.s;
            if (var2 != null && var2.a == auh.a.c && var2.d != null) {
               boolean var3 = var2.d instanceof um;
               if (var2.d instanceof wn || var3) {
                  if (!var1.requireUse.getBoolean() || var0.t.ag.d()) {
                     int var4 = var3 ? 3 : catIndex(var0, (wn)var2.d);
                     int var5 = itemIndex(var0.h.bA());
                     if (var1.gate[var4][var5].getBoolean()) {
                        bew var6 = var0.h;
                        float var7 = var0.c.d();
                        aui var8 = var6.e(1.0F);
                        aui var9 = var6.d(1.0F);
                        aui var10 = var8.b(var9.a * var7, var9.b * var7, var9.c * var7);
                        auh var11 = var0.f.a(var8, var10, false, true, false);
                        if (var11 == null) {
                           var11 = var0.f.a(var8, var10, false, false, true);
                        }

                        var0.s = var11;
                        var0.i = null;
                     }
                  }
               }
            }
         }
      }
   }
}
