package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.z.b;

public final class Conditions {
   public static final String PREFIX_FULL = S.d("7Q7kRznq+yI=", 318904296);
   public static final String PREFIX_SHORT = S.d("Nvn+QnPq0053jQ==", 873177203);
   public static final String PREFIX_NONE = S.d("BKt51a5skco=", 599182147);
   public static Property toggleChat;
   public static Property chatPrefix;

   private Conditions() {
   }

   public static boolean check(String var0, boolean var1, boolean var2) {
      ave var3 = ave.A();
      if (var3.h != null && var3.f != null) {
         if (var1) {
            Boolean var4 = b.ownBedAlive();
            if (var4 == null) {
               message(
                  var0,
                  S.d(
                     "/uS+4+UP2ys9Sf7dBa65yukxmatCY15GTB3ILaKcGm4TMZoIvKxkEmKWLTVomWCCtQzlpeKmQo0eclZN1QMTGd62KqXINaW+BR8GcypR55h1DbbvvduE53LDJFEjoM1OqvtAHXT0O1w=",
                     1067499966
                  )
               );
               return false;
            }

            if (!var4) {
               message(var0, S.d("aMT+kdHGVdcMeoSmAU8JA7RAokhD6dHcZ4bGFecJlT5mHJNmIRicjXm7sGwzPOv/DZJuiktENeE=", 1408197748));
               return false;
            }
         }

         if (var2 && !isAboveVoid(var3)) {
            message(var0, S.d("tLnkOzHo7J9H3/4M63BTDQwDnfkR88u7G71DfpkCtiC2Or1yOu8xZSTxKbwpzVaevmcSU2wtXDs2swMV", 1950450424));
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean isAboveVoid(ave var0) {
      aug var1 = var0.h.aR();
      int var2 = ns.c(var1.a);
      int var3 = ns.c(var1.d);
      int var4 = ns.c(var1.c);
      int var5 = ns.c(var1.f);
      int var6 = ns.c(var1.b);

      for (int var7 = var2; var7 <= var3; var7++) {
         for (int var8 = var4; var8 <= var5; var8++) {
            for (int var9 = var6; var9 >= 0; var9--) {
               if (var0.f.p(new cj(var7, var9, var8)).c().t() != arm.a) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static void message(String var0, String var1) {
      bew var2 = ave.A().h;
      if (var2 != null) {
         var2.a(new fa(prefix(var0) + var1));
      }
   }

   public static void message(String var0, String var1, int var2) {
      ave var3 = ave.A();
      if (var3.h != null && var3.q != null) {
         var3.q.d().a(new fa(prefix(var0) + var1), var2);
      }
   }

   public static void toggled(String var0, boolean var1) {
      if (toggleChat == null || toggleChat.getBoolean()) {
         String var2 = var1 ? S.d("kWm2mhgDKf3eUru+In26eFmXz7I=", -757151238) : S.d("yXjoZVU4vfCK5QBH4goeAjDJ54YtnQ==", 1251473330);
         boolean var3 = chatPrefix == null || S.d("tYJcvn5NuJE=", -1864866680).equals(chatPrefix.getString());
         message(var0, var3 ? var2 : S.d("x19PXg==", 1538398327) + var0 + S.d("UFk=", -694980195) + var2);
      }
   }

   public static String prefix(String var0) {
      String var1 = chatPrefix == null ? S.d("0duUrpdRZ0w=", 1182092076) : chatPrefix.getString();
      if (S.d("xu3N1zm40xY=", 2097758390).equals(var1)) {
         return S.d("rtEBiQ==", 441033965);
      } else {
         return S.d("TlrpJNIcD6yImQ==", 906235864).equals(var1)
            ? S.d("i4y4xnY1PYCceaegb+tJD5m2zEFOuotC", -226039421)
            : S.d("0cal9Q4hwzWqkKYzgJq+XUIiEtjAJr9i", 801157482) + var0 + S.d("BYOQSHWRqY4XbXNDsdI=", -1977638401);
      }
   }
}
