package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;

final class Recovered_2f {
   private final Property reduce;
   private int window;
   private boolean attacking;
   private static final int WINDOW_TICKS = 3;

   boolean isAttacking() {
      return this.attacking;
   }

   Recovered_2f(Configuration var1, String var2) {
      this.reduce = var1.get(
         var2,
         S.d("RoQCZ1nqPYQ/PkUg", -382688775),
         true,
         S.d(
            "xOkMzZGNQwoAKt30n0J+m/UVbxZGrozoAxT/clbavLhni4H+wTVV6pze/PhGae7vp/jVprfyHpDnxziMogT7oVCiccZeeVxrN5/6XhVwqZ0efQBib6kWqB6nvOEgG9p3P5S75056QmAnTts5uJj/IgAq2rd5oabn5HTJecQPs0/fIXEECoZPYqv/SKn8cVgklDxthVxhlCo5uQ==",
            -1424752984
         )
      );

      for (String var6 : new String[]{
         S.d("E/84Iu9djd1EdNbHlokJVopg7uNePpXNUMGWcMZBFRF4O0Ikd8g=", -377414026),
         S.d("8Ea1wE6CKcp5MGsGQvg5sL2qjDr4T/pQoIlLrK9Ro4B/eca6HgysTlxWAqAVks5h1Y6UfA==", 209692760),
         S.d("bzlUQBcAOUd+VKsVBabJmZsSOU7KoSRTfxu5X/rKImkZTCcdR5A+uHPRfoxgPbVp1Jkpxk0UAUA=", 1435321364),
         S.d("3mbZi177/OlpU06AxbqIesqFYPOGxGIC8SvsVwBLh90qvtAln3E=", 1333792888),
         S.d("JC0m5//GaskWV+eh1kvKagYNcY2JJtO0E0UfLQ==", 1244791695),
         S.d("GdnuJydFmUGyHFb3fDHxEZfEIgBwysMHhlLbDrbW/5jx/w==", 1944080874),
         S.d("8scmFgVUWQs845rZAuzdvnkrWLQ=", 1388452700),
         S.d("UztXXCjqC1poMhw0+5edjojvZ4HHFuEgx+IRLA==", -1329450760)
      }) {
         var1.getCategory(var2).remove(var6);
      }
   }

   Property reduceProp() {
      return this.reduce;
   }

   void reset() {
      this.window = 0;
   }

   void closeWindow() {
      this.window = 0;
   }

   void onVelocity(hm var1) {
      if (this.reduce.getBoolean()) {
         this.window = 3;
      }
   }

   void onPreUpdate() {
      ave var1 = ave.A();
      if (var1.h == null || var1.f == null || var1.h.I) {
         this.reset();
      } else if (this.window > 0 && var1.m == null) {
         this.window--;
         if (!TickActions.busy()) {
            wn var2 = crosshairTarget(3.0);
            if (this.isValidReductionTarget(var2)) {
               this.attacking = true;

               try {
                  var1.h.bw();
                  var1.c.a(var1.h, var2);
               } finally {
                  this.attacking = false;
               }
            }
         }
      }
   }

   private boolean isValidReductionTarget(pr var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1 == null || var1 == var3 || var1.I || var1.ax != 0) {
         return false;
      } else if (var3.bS()) {
         return false;
      } else if (GameAccess.isInWeb(var3)) {
         return false;
      } else {
         return var3.ba == 0.0F && var3.aZ == 0.0F ? false : var3.aw();
      }
   }

   private static wn crosshairTarget(double var0) {
      ave var2 = ave.A();
      auh var3 = var2.s;
      pk var4 = var3 != null ? var3.d : null;
      if (!(var4 instanceof wn)) {
         return null;
      }

      wn var5 = (wn)var4;
      return isValidTarget(var5) && withinRange(var5, var0) ? var5 : null;
   }

   private static boolean isValidTarget(wn var0) {
      ave var1 = ave.A();
      return var0 != null && var0 != var1.h && !var0.I && var0.ax == 0 && !Teams.isTeammate(var1, var0) && !Bots.isBot(var1, var0);
   }

   private static boolean withinRange(wn var0, double var1) {
      return ave.A().h.h(var0) <= var1 * var1;
   }

   static boolean isAttack(ff<?> var0) {
      return var0 instanceof in && ((in)var0).a() == in.a.b;
   }
}
