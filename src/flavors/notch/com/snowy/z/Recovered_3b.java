package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Recovered_3b extends Mod {
   private static final int NONE = 0;
   private static final int GAPPLE = 1;
   private static final int POTION = 2;
   private static final int MILK = 3;
   private static final int SLACK = 1;
   private static final long COOLDOWN_MS = 1500L;
   private final Property gapple;
   private final Property potions;
   private final Property milk;
   private final Property sound;
   private final Map<String, Recovered_3b.State> seen = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private int tick;

   public Recovered_3b(Configuration var1) {
      super(
         var1,
         S.d("Ey+JowaPjsyYt/IO7NadOX3xfrhtM2TtKz43LA==", -1137406417),
         S.d("KKB796YpfRdJf3ygYrk=", 1383146608),
         S.d(
            "GjOBhZr7d98Jw3DBVubPv4Siflra5UO0EdZXh8YAGTJFc75q84kkFfHWb8hNiqJVAAhhoyLk7i0YM1WpfK3krafBsOCjwMVUIJTUD7mP+FxCMoSyUxxxE3KYfoZi5pJaJY144c6ufuGyEs63XNvxBg==",
            -1474125890
         )
      );
      this.partOf(Recovered_1k.master(var1));
      this.gapple = this.bool(
         S.d("E+92OPTXqfJ4iQ==", -1603256616),
         S.d("VuogDMTtCUfzpQ+jgwuoXbLfvehLalTP", -1051660275),
         true,
         S.d("47rjPIFR5qsr0djy52WKdkGewgaRxGuUrWCNgR4z1nAZa7YHR9CjIhIk9804RojNLk9DZ8FhTuVHBTmlMJcE8H8sFf08ACl8jB/WaAsCl7kx4Q==", 1950935459)
      );
      this.potions = this.bool(
         S.d("f/o5McMmFO7ibA==", 1136306381),
         S.d("ZlKDiRj/aQYJd3icX20=", -1267558128),
         true,
         S.d("fRSDcyDA+19ZTH39GvfaYL83eeKhmPY4BokAGYkcKO5kVpFLevH2rz4+TRURcfKdXaUmt4q2rNwYxpcpeLwz47rgCcUcfbg4u28=", -1410937104)
      );
      this.milk = this.bool(
         S.d("vq2yZw9gIr5eGw==", -632701955),
         S.d("HbZaId7Jt54=", -445431144),
         true,
         S.d("VbRRkoQN4Q97CkqG04Pl8OyeUlpmRuHCFrCXuhRIv+9DZrpLZWBcPvwlhE0hgcB2Wpdwg87swaF77gdcVK5lsZBx", -24438692)
      );
      this.sound = this.bool(
         S.d("qRXvfxdB3YOKiQ==", 401817159),
         S.d("KjG58nIkn4HaOQ==", 171280630),
         true,
         S.d("+RrtbdWg/25NKM6U2hVv2i6ktEWM3DTe1uX6DXSs+03Ksd2azoU5lS99EukcgGsEeK3j12rU", 1885683306)
      );
   }

   public Property gappleProp() {
      return this.gapple;
   }

   public Property potionsProp() {
      return this.potions;
   }

   public Property milkProp() {
      return this.milk;
   }

   public Property soundProp() {
      return this.sound;
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.seen.clear();
      this.toldAt.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f != null && var2.h != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            this.tick++;

            for (wn var4 : var2.f.j) {
               if (var4 != var2.h && !var4.I && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  this.check(var2, var4);
               }
            }
         }
      }
   }

   private void check(ave var1, wn var2) {
      String var3 = var2.e_();
      Recovered_3b.State var4 = this.seen.get(var3);
      if (var4 == null) {
         var4 = new Recovered_3b.State();
         this.seen.put(var3, var4);
      }

      zx var5 = var2.bA();
      int var6 = category(var5);
      boolean var7 = var2.ay() && var6 != 0;
      if (var4.using && (!var7 || var6 != var4.cat)) {
         if (this.tick - var4.since >= var4.useTicks - 1) {
            this.consumed(var1, var2, var4);
         }

         var4.using = false;
      }

      if (var4.using && this.tick - var4.since >= var4.useTicks + 2) {
         this.consumed(var1, var2, var4);
         var4.since = var4.since + var4.useTicks;
      }

      if (!var4.using && var7) {
         var4.using = true;
         var4.since = this.tick;
         var4.cat = var6;
         var4.useTicks = Math.max(1, var5.b().d(var5));
         var4.stack = zx.b(var5);
      }
   }

   private void consumed(ave var1, wn var2, Recovered_3b.State var3) {
      String var4 = var3.cat == 2 ? potionName(var3.stack) : "";
      if (this.toggle(var3.cat) && this.cooldown(var2.e_(), var3.cat + var4)) {
         this.tell(var1, var2, var3.cat, var4);
      }
   }

   private static int category(zx var0) {
      if (var0 == null) {
         return 0;
      } else {
         zw var1 = var0.b();
         if (var1 == zy.ao) {
            return 1;
         } else if (var1 == zy.aG) {
            return 3;
         } else {
            return var1 instanceof aai && !aai.f(var0.i()) ? 2 : 0;
         }
      }
   }

   private boolean toggle(int var1) {
      return var1 == 1 ? this.gapple.getBoolean() : (var1 == 2 ? this.potions.getBoolean() : this.milk.getBoolean());
   }

   private boolean cooldown(String var1, String var2) {
      String var3 = var1 + '\u0000' + var2;
      long var4 = System.currentTimeMillis();
      Long var6 = this.toldAt.get(var3);
      if (var6 != null && var4 - var6 < 1500L) {
         return false;
      }

      this.toldAt.put(var3, var4);
      return true;
   }

   static String potionName(zx var0) {
      if (var0 != null && var0.b() instanceof aai) {
         List var1 = ((aai)var0.b()).h(var0);
         StringBuilder var2 = new StringBuilder();
         if (var1 != null) {
            for (pf var4 : var1) {
               pe var5 = var4.a() >= 0 && var4.a() < pe.a.length ? pe.a[var4.a()] : null;
               if (var5 != null) {
                  if (var2.length() > 0) {
                     var2.append(S.d("+R7vW4bpJBH4Fg==", -952728910));
                  }

                  var2.append(colour(var5)).append(di.a(var5.a()));
                  if (var4.c() > 0) {
                     var2.append(' ').append(di.a(S.d("aiEaIyp3sR4nL4mEXJgIERDczU3SkefbASCE0jgo", 1813416210) + var4.c()));
                  }

                  if (!var5.b() && var4.b() > 20) {
                     var2.append(S.d("HPORjxNSyig=", 1136426201)).append(pe.a(var4)).append(')');
                  }
               }
            }
         }

         if (var2.length() > 0) {
            return var2.toString();
         }

         String var6 = a.a(var0.q());
         return S.d("m4ZCFA==", 910038331) + (var6 != null && !var6.isEmpty() ? var6 : S.d("Chlma77oTz5UZybT", 246615236));
      } else {
         return S.d("HpLUBF7Y0eZeScl7rLm38w==", -753511817);
      }
   }

   private static String colour(pe var0) {
      if (var0 == pe.c) {
         return S.d("9wYrtA==", 592190802);
      } else if (var0 == pe.j) {
         return S.d("AJZsaQ==", -216502233);
      } else if (var0 == pe.p) {
         return S.d("jzoThw==", -26819792);
      } else if (var0 == pe.g) {
         return S.d("WqQ6sw==", 1893391370);
      } else if (var0 == pe.n) {
         return S.d("kHA2rQ==", 981700589);
      } else {
         return var0 == pe.l ? S.d("zfGHyg==", 981983467) : S.d("VWenhg==", 1748854117);
      }
   }

   private void tell(ave var1, wn var2, int var3, String var4) {
      String var5 = var3 == 1
         ? S.d("tX3/BVNe20KPkoE3KMYTR7Hwcsx2lJH2neGh154t5mDD+2JnUY11/sM32fM=", -1828614580)
         : (var3 == 2 ? S.d("qK4JGPeDscsxs/LigSNu/Q==", -1448104897) + var4 : S.d("BwvmPGxVTN/trjetvHXNyIEmYaFwLntSUOVGKQ==", -1469458193));
      int var6 = Math.round(var2.g(var1.h));
      String var7 = HudStyle.displayName(var2);
      var1.h
         .a(
            new fa(
               S.d("cuy4/jQY8OEswOmYm7ImOQ==", -1061910909)
                  + var7
                  + S.d("Fu0=", 424255250)
                  + var5
                  + S.d("tiufxeTJ5N53j1NE", 650994177)
                  + var6
                  + S.d("5D1+x8yers8=", -1212688292)
            )
         );
      if (this.sound.getBoolean()) {
         var1.W().a(bpf.a(new jy(S.d("/XilKp9qvnWuvhRwWxG9yTMs6dw=", 2005609246)), 1.0F));
      }
   }

   private static final class State {
      boolean using;
      int since;
      int cat;
      int useTicks;
      zx stack;

      private State() {
      }
   }
}
