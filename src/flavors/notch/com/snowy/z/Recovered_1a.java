package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.Locale;

public final class Recovered_1a extends Mod {
   private static Recovered_1a instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("9ZxqqdHraQHscx+OwCtQVxCH", 917622490),
      S.d("IJW+hLJqIH3srwUsmTTKBy+bzFaqTirkFWSlLejiepw=", 1108968563),
      S.d("v5kZlDZ61a/8WA24", 1643557072),
      S.d("A1xclaZecAbM2g==", 330190572),
      S.d("+sXlNvOI/jqdgQ==", 2095698551),
      S.d("WM0TlUQcF7VuZQ==", 253971098),
      S.d("3+ajwDqUDVZmY+BM", 2078011140),
      S.d("fTHDsPWeqPU34rB0bSM=", 1941587802),
      S.d("xcwFshW9qAroqiKcQb8=", 987882293),
      S.d("cajXR6RoJf9FASq2cOC76B61mh0PxyJ+DZNbmw==", 1102140071)
   };

   public Recovered_1a(Configuration var1) {
      super(
         var1,
         S.d("zL+I9TRVi/RoU7p9hPvV0NU7TMk=", 750050591),
         S.d("qt+KJRxF1B9c/l4VHY8=", 73038005),
         S.d("uuWRKNKfzeFDwzw7dpmkYka7ChR5IBN372O+RxeI/6Mng3qUDnSVI+k6Arn7oWtYfEaFvaIuC4JFYoPhhyetDl6bf/F/ttdSotY=", 134095677)
      );
      this.partOf(Recovered_1k.master(var1));
      instance = this;
   }

   public static boolean onClick(ayl var0, int var1, int var2, int var3) {
      Recovered_1a var4 = instance;
      ave var5 = ave.A();
      if (var4 != null && var4.on() && var2 == 0 && var3 == 0 && var1 >= 0 && var5.h != null && var0.h instanceof xo && BedWarsGame.running()) {
         xo var6 = (xo)var0.h;
         og var7 = var6.e();
         if (var1 < var7.o_() && isShop(var7)) {
            var5.c.a(var6.d, var1, 2, 3, var5.h);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean itemShopSlot(ayl var0, yg var1) {
      if (var1 != null && var0.h instanceof xo && BedWarsGame.running()) {
         og var2 = ((xo)var0.h).e();
         if (var1.d == var2 && isShop(var2)) {
            String var3 = a.a(var2.f_().c()).toLowerCase(Locale.ROOT);
            return !var3.contains(S.d("d437tzzqaDbakSMiCGQTSA==", -1611359424));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean isShop(og var0) {
      String var1 = a.a(var0.f_().c()).toLowerCase(Locale.ROOT);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }
}
