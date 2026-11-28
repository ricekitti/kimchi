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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_70106630;
import net.minecraft.unmapped.C_76536438;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_92086655;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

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
         S.d("wIZMhHL8VUPm5H8LyAs+l1XPg77dyz8TK5Avqw==", 261184682),
         S.d("Z0Pdq3usnSaNYy7b/Eo=", 1606102746),
         S.d(
            "RhTA4Dd216rZTVtJCzVb/3sRctVlK15BfYSNceL98QksLL1v32b0A00eItUB9UrjMGwOKdd+Hhhmx+ujsIx9fX6IRnoI55kgaZ+/YUKIWEjtOKzMJyqpy79dVmAZ684QHaZ6hVCbRaUcKSzlSVHoGQ==",
            -1193450745
         )
      );
      this.partOf(Recovered_1i.master(var1));
      this.gapple = this.bool(
         S.d("Whu3WWsuZt3HBw==", -1461889091),
         S.d("+A5dpKnXhjXbPFIRyQ2/KQUw23TcfVuC", 1542557025),
         true,
         S.d("KOhdlOsYQo081yoWDci9m6fNBto9BwMkz1JJNhxcuySp1PmHFkpb7LqX5aJ0VPzGwi0cVv3aA5KALdBpVfOCtwFw8KmTZj5IJRATOfPo5KQfEA==", 52430690)
      );
      this.potions = this.bool(
         S.d("BjhCeq3CKjIMiA==", 973916271),
         S.d("6iMW4tvyNLCIS3XSoXE=", 52151399),
         true,
         S.d("jMkHBpp/EsIKDXFzQwaM1cAvm4FdIG2Mek+cP9ne1a3e97g5Qok19p5X68PWyLVqRkL7sKYO2nYvhsxnoY1ET9zFXN1HHIfkqbQ=", 1195988776)
      );
      this.milk = this.bool(
         S.d("6BZKBLhXF7c2Bw==", -1688785162),
         S.d("/EKFkUUDm+w=", 1095741610),
         true,
         S.d("V5WOeKlRpwaiD0T8jKmPCLqoVAbI7DYD1b3s5I29UKnrxcU4Lzk89eaM8s+lYZD/N58b51wJIeDcXF56MCc+84cL", -8631926)
      );
      this.sound = this.bool(
         S.d("gMXC1pcW9WHORQ==", -1313152053),
         S.d("3wP9Dy7okom5AQ==", 926357981),
         true,
         S.d("oIamnCpi9+uuIqjzfkauWbJCmLlggzbgqh2qqKkHurOz/a+w2dpfutuoxzgQQm/0mtQ5L6rX", 954515549)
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            this.tick++;

            for (C_40996800 var4 : var2.f_26407825.f_51003174) {
               if (var4 != var2.f_28396371 && !var4.f_42219270 && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  this.check(var2, var4);
               }
            }
         }
      }
   }

   private void check(Minecraft var1, C_40996800 var2) {
      String var3 = var2.m_98997855();
      Recovered_3b.State var4 = this.seen.get(var3);
      if (var4 == null) {
         var4 = new Recovered_3b.State();
         this.seen.put(var3, var4);
      }

      C_88708284 var5 = var2.m_68650840();
      int var6 = category(var5);
      boolean var7 = var2.m_96360515() && var6 != 0;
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
         var4.useTicks = Math.max(1, var5.m_23235460().m_35957506(var5));
         var4.stack = C_88708284.m_10017848(var5);
      }
   }

   private void consumed(Minecraft var1, C_40996800 var2, Recovered_3b.State var3) {
      String var4 = var3.cat == 2 ? potionName(var3.stack) : "";
      if (this.toggle(var3.cat) && this.cooldown(var2.m_98997855(), var3.cat + var4)) {
         this.tell(var1, var2, var3.cat, var4);
      }
   }

   private static int category(C_88708284 var0) {
      if (var0 == null) {
         return 0;
      } else {
         C_98888256 var1 = var0.m_23235460();
         if (var1 == C_97448347.f_75193511) {
            return 1;
         } else if (var1 == C_97448347.f_10015274) {
            return 3;
         } else {
            return var1 instanceof C_92086655 && !C_92086655.m_30601251(var0.m_21098843()) ? 2 : 0;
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

   static String potionName(C_88708284 var0) {
      if (var0 != null && var0.m_23235460() instanceof C_92086655) {
         List var1 = ((C_92086655)var0.m_23235460()).m_91904504(var0);
         StringBuilder var2 = new StringBuilder();
         if (var1 != null) {
            for (C_30281404 var4 : var1) {
               C_26934808 var5 = var4.m_18765928() >= 0 && var4.m_18765928() < C_26934808.f_21633586.length ? C_26934808.f_21633586[var4.m_18765928()] : null;
               if (var5 != null) {
                  if (var2.length() > 0) {
                     var2.append(S.d("7UoUEn2MJwj8ig==", 1968940705));
                  }

                  var2.append(colour(var5)).append(C_76536438.m_79832914(var5.m_14916878()));
                  if (var4.m_93377630() > 0) {
                     var2.append(' ').append(C_76536438.m_79832914(S.d("sz67mitfqrpyk1+ZLqmvnTEYFf88hnz1m0K78ISJ", 391640290) + var4.m_93377630()));
                  }

                  if (!var5.m_71237465() && var4.m_58936292() > 20) {
                     var2.append(S.d("DRsH1n9tvG0=", -255125618)).append(C_26934808.m_87033912(var4)).append(')');
                  }
               }
            }
         }

         if (var2.length() > 0) {
            return var2.toString();
         }

         String var6 = C_49122968.m_43649046(var0.m_33380262());
         return S.d("rI5bsQ==", -1913300243) + (var6 != null && !var6.isEmpty() ? var6 : S.d("fi4vbU7Fsq35K8Xh", 115180747));
      } else {
         return S.d("z4Y62h9BmDgj70nJ/hPRQA==", 1826284286);
      }
   }

   private static String colour(C_26934808 var0) {
      if (var0 == C_26934808.f_83121517) {
         return S.d("RoYjfg==", 653713990);
      } else if (var0 == C_26934808.f_92758341) {
         return S.d("t9ooWA==", 154566027);
      } else if (var0 == C_26934808.f_78859641) {
         return S.d("i6nyaw==", -92220946);
      } else if (var0 == C_26934808.f_98619931) {
         return S.d("qjOiEQ==", 1852554681);
      } else if (var0 == C_26934808.f_74852733) {
         return S.d("crnWVw==", 1016828408);
      } else {
         return var0 == C_26934808.f_20427533 ? S.d("xXfVKA==", -1480595702) : S.d("ZOYpSg==", 1049048147);
      }
   }

   private void tell(Minecraft var1, C_40996800 var2, int var3, String var4) {
      String var5 = var3 == 1
         ? S.d("WnXrkPx82ZePau5PdWFS7NJIhK0nXjNIPxdTjTjS7m0NTxBvFAVZb0PaRS0=", 458184690)
         : (var3 == 2 ? S.d("dMoK5bN6YjgNuG89wEGHrA==", 763537667) + var4 : S.d("bkVfvHJ0JzjutNa4BwoztkV9xG5NBtv2a9ar9Q==", 1268103825));
      int var6 = Math.round(var2.m_22973163(var1.f_28396371));
      String var7 = HudStyle.displayName(var2);
      var1.f_28396371
         .m_28323918(
            new C_69136080(
               S.d("T5FbrrxE0xS3/d/h5IuytA==", 1419129022)
                  + var7
                  + S.d("am4=", -1008265709)
                  + var5
                  + S.d("MHPmUyZZ4RVSikpo", 1208134727)
                  + var6
                  + S.d("oVqmSyOAQe0=", 188839704)
            )
         );
      if (this.sound.getBoolean()) {
         var1.m_08508000().m_76360080(C_70106630.m_45291123(new C_22168528(S.d("QLBElY2t1+Dze3KmRiHPBcBdHrA=", 1573815290)), 1.0F));
      }
   }

   private static final class State {
      boolean using;
      int since;
      int cat;
      int useTicks;
      C_88708284 stack;

      private State() {
      }
   }
}
