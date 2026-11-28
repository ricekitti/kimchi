package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;

public final class Recovered_1y {
   public static final String CAT = S.d("PBuO7sJUHc6wRy9vABlE3qA6", 1048042068);
   private static final String NAME = S.d("TVRAJZNwl103XbO9YEl9pT48cxg=", 797045498);
   private static final String REPORT = S.d("soTnITWz/juy9qXQo3f2bgFAtyFZJlQD5a8=", -1294165131);
   private static Recovered_1y instance;
   private final Property enabled;
   private final Property repeats;
   private final Property delay;
   private Recovered_1y.Step step = Recovered_1y.Step.IDLE;
   private pk target;
   private String targetName = "";
   private String reason = "";
   private int left;
   private int sent;
   private long nextAt;
   private long giveUpAt;
   private Object world;

   public Recovered_1y(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("K8BH07uyrY5XUb1PZ4TIZ0E0", 1280132824),
         S.d("Sk7DGnkPVEfb2JbwT9g=", -1219947195),
         false,
         S.d(
            "h4y2MWe25uSSeLgx105JqooeSGh38qSF0YQzfhvwzT7hVTYY9cYIj+vfwEus8IR57aRCkf9+1+1dmPTaB2xUAVOCrtRrxsGB7jyKQa0lGqDVloTBkl1UfJX2rxbl3wT3rIwFPHYQm+c7y4j9suPSsMQ1V0e8Y7YVnGOW3g==",
            -1638975372
         )
      );
      this.repeats = var1.get(
         S.d("giTCEjSAo+fW7e+J1I3ccV/W", 198567550),
         S.d("EfF8q69YcXHPcOT3LQI=", 136660742),
         50,
         S.d("4wWgNlxG+dxwAyf1VQVpMf9ESBP1T0zUNvNevFa6crspEn4hNG9SKCzNqtzkF9FaLffolA==", -1877242593),
         1,
         300
      );
      this.delay = var1.get(
         S.d("iAwS0qg5DQFd08Rjab3UxO4e", 577899731),
         S.d("CifvVzW93e68BQ==", -414002896),
         600,
         S.d("BPWdd5Y82w+awgLG2vQ2CeSotA4B5TdegElGiK/KsiKG2avSVgGG5WEgQWtUss6cBfQ=", 10973513),
         150,
         3000
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property repeatsProp() {
      return this.repeats;
   }

   public Property delayProp() {
      return this.delay;
   }

   public static void onClick(yg var0) {
      Recovered_1y var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.enabled.getBoolean() && var0 != null && var0.e() && var2.h.bk instanceof xo) {
         String var3 = clean(var0.d().q());
         if (var1.step == Recovered_1y.Step.IDLE && S.d("0mW4SVn5bMAb2s/bu8Jq9Rtg7xaEQ+Ceq8E=", -1637797387).equalsIgnoreCase(var3)) {
            String var4 = clean(((xo)var2.h.bk).e().f_().c());
            pk var5 = find(var2, var4);
            if (var5 == null) {
               Conditions.message(
                  S.d("6UCYiUnXFipFYb0QP/bYEC4NMlk=", -315943935),
                  S.d(
                     "5b1EWbiOmnIm4M2D9G+dO6cG2I77WSQ0lPMbfcOXYv37it/9SXIdVIiouoU+qkujgpT6ku1kpyP6/KnQUmzoerVKFd1mzRs3KRJ8zpbJb0zmvqpx3A6hl9du3Wfivw==",
                     -342411207
                  )
               );
            } else {
               var1.target = var5;
               var1.targetName = var5.e_();
               var1.world = var2.f;
               var1.step = Recovered_1y.Step.PICK;
               var1.giveUpAt = System.currentTimeMillis() + 30000L;
            }
         } else {
            if (var1.step == Recovered_1y.Step.PICK && isReason(var0.d())) {
               var1.reason = var3;
               var1.left = var1.repeats.getInt(50);
               var1.sent = 1;
               var1.step = Recovered_1y.Step.REOPEN;
               var1.nextAt = System.currentTimeMillis() + var1.delay.getInt(600);
               var1.giveUpAt = var1.nextAt + 5000L;
               Conditions.message(
                  S.d("oSHbDp8jFR/hp5gsTM0MWJ1Ti+g=", -1370466949),
                  S.d("ZgeNlC2PcIdqzUSBofRwztBz7AYzk6FP", 1906517600)
                     + var1.targetName
                     + S.d("dDnBlu/BjsasWSxbYRI=", 2088323777)
                     + var3
                     + S.d("d3LsfpqkNoqXeI28sIXQv1kjByKAjHYt+rPWKCfv8OddV9w4mgkk5+4jWlbj1SsxXRwzG3j+al/W5w==", 210227268)
               );
            }
         }
      }
   }

   private static boolean isReason(zx var0) {
      dn var1 = var0.o();
      if (var1 != null && var1.b(S.d("TnICE4mJk8xKy+SS8HQ=", 1857737030), 10)) {
         du var2 = var1.m(S.d("64ERwVqjlJzBE5dIviQ=", -189413339)).c(S.d("r65XFh0exCE=", 300661443), 8);

         for (int var3 = 0; var3 < var2.c(); var3++) {
            if (clean(var2.f(var3)).toLowerCase().contains(S.d("oALZlvznOPvZOgpI1OC3sTs05504jEO/eLdinc9X", 963396412))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static pk find(ave var0, String var1) {
      for (wn var3 : var0.f.j) {
         if (var3 != var0.h && !var1.isEmpty() && (var1.equalsIgnoreCase(var3.e_()) || var1.toLowerCase().contains(var3.e_().toLowerCase()))) {
            return var3;
         }
      }

      return var0.i;
   }

   private boolean lookingAt(ave var1) {
      auh var2 = var1.s;
      return var2 != null && var2.a == auh.a.c && var2.d == this.target || var1.i == this.target;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != Recovered_1y.Step.IDLE) {
         ave var2 = ave.A();
         long var3 = System.currentTimeMillis();
         if (!this.enabled.getBoolean() || var2.h == null || var2.f != this.world || this.target == null || this.target.I) {
            this.stop(null);
         } else if (this.step == Recovered_1y.Step.PICK) {
            if (var3 > this.giveUpAt) {
               this.stop(null);
            }
         } else if (!this.lookingAt(var2)) {
            this.stop(
               S.d("vAssu9YCKmaUd9pVB3rZZv2yX1ARNiJw6l96Zi7xfUJLYuVjR7wjlbRnsl4GTvm/xF7JzEiJd1gcSIdQ7/Q=", 49296614)
                  + this.targetName
                  + S.d("QXpafA==", 328232873)
                  + this.sent
                  + S.d("KI+UopMWI5Psg5hMa0BA381jt4uTZw==", 1013987076)
            );
         } else if (var3 > this.giveUpAt) {
            this.stop(
               S.d("zYH7LNZmebksiOvtmz5xygPeKiIZigpbPCYYXOcv/xJaSh3RZJlUDvCu8bboMlWoNYU2y0fkuJRzQrW2PG9xitlfzZTGPCnsSu7VpVi/ZsKD2bcXNixTn3mGLtg=", 728186588)
                  + this.sent
                  + S.d("w+A=", 504328243)
            );
         } else if (var3 >= this.nextAt) {
            if (this.step == Recovered_1y.Step.REOPEN) {
               if (var2.m != null) {
                  var2.h.n();
               }

               auh var10 = new auh(this.target, this.target.d().b(0.0, this.target.K / 2.0, 0.0));
               var2.c.a(var2.h, this.target, var10);
               var2.c.b(var2.h, this.target);
               this.next(Recovered_1y.Step.REPORT, var3);
            } else if (var2.m instanceof ayr && var2.h.bk instanceof xo) {
               xo var5 = (xo)var2.h.bk;
               og var6 = var5.e();
               String var7 = this.step == Recovered_1y.Step.REPORT ? S.d("hJsuR8q+f/AmIrB2GrSpDjrR4AvaPAKdtxM=", -1566756188) : this.reason;

               for (int var8 = 0; var8 < var6.o_(); var8++) {
                  zx var9 = var6.a(var8);
                  if (var9 != null && var7.equalsIgnoreCase(clean(var9.q())) && (this.step != Recovered_1y.Step.REASON || isReason(var9))) {
                     var2.c.a(var5.d, var8, 0, 0, var2.h);
                     if (this.step == Recovered_1y.Step.REPORT) {
                        this.next(Recovered_1y.Step.REASON, var3);
                        return;
                     } else {
                        this.sent++;
                        this.left--;
                        if (this.left <= 0) {
                           this.stop(
                              S.d("EHLs4VfK6Ah6zlzBOZdnfeh5WVKhkQ==", -1809384843)
                                 + this.targetName
                                 + S.d("mji7CDhu11Z/qA==", -163030906)
                                 + this.reason
                                 + S.d("f/I=", -2134144034)
                                 + this.sent
                                 + S.d("BsVmjcQ9NEVt9AWDL/c=", 2000002581)
                           );
                           return;
                        } else {
                           this.next(Recovered_1y.Step.REOPEN, var3);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void next(Recovered_1y.Step var1, long var2) {
      this.step = var1;
      this.nextAt = var2 + this.delay.getInt(600);
      this.giveUpAt = this.nextAt + 5000L;
   }

   private void stop(String var1) {
      this.step = Recovered_1y.Step.IDLE;
      this.target = null;
      if (var1 != null) {
         Conditions.message(S.d("TJ1u32iuoGXq92auwLyHuSmLr5o=", 998182106), var1);
      }
   }

   private static String clean(String var0) {
      String var1 = a.a(var0);
      return var1 == null ? "" : var1.trim();
   }

   private enum Step {
      IDLE,
      PICK,
      REOPEN,
      REPORT,
      REASON;
   }
}
