package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.List;
import java.util.Locale;

public final class Recovered_3x {
   public static final String CAT = S.d("axgEybhcyXOgQNUJCpLN2VUF", 9579788);
   private static final String NAME = S.d("/RRVGSTV4nmZylgjqUv5Kres4Q8=", -965440529);
   private static Recovered_3x instance;
   private final Property enabled;
   private final Property health;
   private final Property inVoid;
   private final Property voidFall;
   private final Property leaveKey;
   private adm leftWorld;

   public Recovered_3x(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("D0lhBrAVqYjWYlsQzUtZd+Y5", -1475256942),
         S.d("4uANn6XVwdpDU/bXVpk=", 599851416),
         false,
         S.d("20r6ThYU2oegSJJOM7WwzKtAjyz1LGGRfQW/8wfz8kyRIplwjSWbijX7Vrwqyaw3HjKTnAvNWNKmzEGk", -1971311144)
      );
      this.health = var1.get(
         S.d("ql1obx/fexgqW+hxchxKisTg", 1307599254),
         S.d("LGnYTxLDTGZYnQ8k", -2002673363),
         6.0,
         S.d("zxtxyGWIfJ2oSfKQpqjw3SFvRJg4HuzJEGG5UnQz4KTURp6Otu9dI8MCBVv+r8I2EeS0b7r0agY0b4YZdU2gLocAaaaJ+Kp9/I/flgp//HdhCQ==", 1404015360),
         0.0,
         20.0
      );
      this.inVoid = var1.get(
         S.d("di55ZPyjT9PmSrvKtBiOTEnX", 1054734648),
         S.d("h/3qLqql5CJ83uv8Y9E=", -1585766335),
         true,
         S.d("0nl2jZYQzTqaZUlyyZ4WFYyHTPqjB5thF0cs3Pk3MguU+kll0Cifu6laaOaBv9lquA7U6bQPGPw0j7oJaxAhU9ziHn8=", 1772925435)
      );
      this.voidFall = var1.get(
         S.d("OB5M1q+cif5MGD0GfXxpN4Tj", -205707169),
         S.d("oOZUMIsrzGhKJ3IqpL8Yb9ED", 839192137),
         4,
         S.d("vEDX93XpNwXS3rePMwxtTRIJh8YMi81WDPh3oxGtsj2YnJH9oSwgzaF1afbXBmXxdIq3yB9hIDOxiz7T7SRqcG/0VkOUTGyxM1QSTv8ZeJ/SToF7HHw=", 1398496021),
         1,
         30
      );
      this.leaveKey = var1.get(
         S.d("duRHuptPwP6nV8PGKPFwujeX", 1499509860), S.d("vT3Nhq7pY63WjvaDB2QsYDF/", 49825166), 0, S.d("yQgQZOT9BzynphwT265gz+juXWiIcm5QoMGJ7p0j", 1789386455)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property healthProp() {
      return this.health;
   }

   public Property inVoidProp() {
      return this.inVoid;
   }

   public Property voidFallProp() {
      return this.voidFall;
   }

   public Property leaveKeyProp() {
      return this.leaveKey;
   }

   public static void onKey(int var0) {
      Recovered_3x var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0 && var0 == var1.leaveKey.getInt()) {
         var1.leave(ave.A(), S.d("YdZ+mvdp", 1757881548));
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.enabled.getBoolean()) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         if (var3 != null && var2.f != null && var2.f != this.leftWorld && !var3.I && !var3.bA.b && inSkyWarsGame()) {
            double var4 = this.health.getDouble(6.0);
            if (var4 > 0.0 && var3.bn() > 0.0F && var3.bn() <= var4) {
               this.leave(var2, S.d("O0JfwUnUKMrNiQ2B0QJdI6KTqyU=", 1528161783));
            } else if (this.inVoid.getBoolean() && var3.w < 0.0 && var3.O >= this.voidFall.getInt(4) && overVoid(var2, var3)) {
               this.leave(var2, S.d("jMBMRpAm+fETCVHJDYAJ2+NKt93lu1XdURCkiV0mCnWtjUMjk+z76zho", 244403722));
            }
         }
      }
   }

   private void leave(ave var1, String var2) {
      if (var1.h != null && var1.f != this.leftWorld) {
         this.leftWorld = var1.f;
         var1.h.e(S.d("PVyEwQ==", -556744523));
         Conditions.message(S.d("cv2QMKOLNL8TrOROiKzQzd0tN0o=", 734898835), S.d("l6tDGko3pOQMTn9GkSY3Xg==", 569450414) + var2 + S.d("9TMTRg==", -1195043865));
      }
   }

   private static boolean overVoid(ave var0, bew var1) {
      int var2 = ns.c(var1.s);
      int var3 = ns.c(var1.u);

      for (int var4 = ns.c(var1.t); var4 >= 0; var4--) {
         if (var0.f.p(new cj(var2, var4, var3)).c().t() != arm.a) {
            return false;
         }
      }

      return true;
   }

   private static boolean inSkyWarsGame() {
      List var0 = Recovered_36.getScoreboardLines();
      if (var0 != null && !var0.isEmpty() && strip((String)var0.get(0)).toUpperCase(Locale.ROOT).contains(S.d("guPnKGWALJxBS9BSBP0=", 52429720))) {
         boolean var1 = false;
         boolean var2 = false;

         for (int var3 = 1; var3 < var0.size(); var3++) {
            String var4 = strip((String)var0.get(var3)).toLowerCase(Locale.ROOT);
            if (var4.contains(S.d("KgC0RXes7U7py9LUasph/+foe1EWL6nn", -694067678))) {
               return true;
            }

            var1 |= var4.contains(S.d("H/LP16F7ApVuchbJ/smmGtlKAW8=", -1011500938));
            var2 |= var4.contains(S.d("KcwoYCl/abyK+qLE", -1217601020));
         }

         return var1 && var2;
      } else {
         return false;
      }
   }

   private static String strip(String var0) {
      return a.a(var0).replaceAll(S.d("Sx4YPSCXVeEY5vZYVU+zX3NwWkR/30PM", 389742915), "");
   }
}
