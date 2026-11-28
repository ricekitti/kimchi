package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.CombatTrace;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Weapons;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_94816707.C_11587539;

public final class x extends Mod {
   public static final String W_TAP = S.d("zF/FijlgywC3ow==", 828364318);
   public static final String S_TAP = S.d("Sl2aX1qhgf6keA==", 216975877);
   public static final String SHIFT_TAP = S.d("0brkNkuh7xxovE+vIWEaVs4c", -2116504653);
   public static final String SPRINT = S.d("Z4KHoDMnjCT7vdeM", -1915082553);
   private final Property mode;
   private final Property delay;
   private final Property duration;
   private final Property between;
   private final Property chance;
   private final Property randomize;
   private final Property playersOnly;
   private final Property landingOnly;
   private final Property weaponOnly;
   private final Property damagedOnly;
   private final Property zestTap;
   private final Property disableBlockhit;
   private boolean useHeldUp;
   private static final int COMBO_GAP = 20;
   private int comboTarget = -1;
   private int comboHits;
   private int comboLastTick;
   private final Random random = new Random();
   private static x instance;
   private final Recovered_18 plan = new Recovered_18();
   private static final int LAND_WINDOW = 10;
   private int tick;
   private final Map<Integer, Integer> lastLanding = new HashMap<>();
   private C_64041439 landingWorld;
   private int seenPushes = Knockback.hitPushes();

   public x(Configuration var1) {
      super(
         var1,
         S.d("pn1AYUHJQixgJUGH26gPItuHocfPAH4D", 862264173),
         S.d("FQuYay38gfbM+MJ7", -1693157722),
         S.d(
            "YwoBj8JOahCiAfgBW++kidUFC9GQMIk0GqqYNr0JH5iTE8sXrxn8wuLjwjiQS0RptpJOjXfbsoP86EdmTOQ3tmz+S28lOQzmExYlr8Ex4Dq55JMs4nLdn7Xe8509hEHjOeMLBO4lD3zUDw==",
            1871620998
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("aqZpGnM9Fi4KpA==", 726082786),
         S.d("NzOT8pbuJy0=", 607701876),
         S.d("DAXrcyf/M6fg5A==", 1700698741),
         new String[]{
            S.d("wdAqzhXKpGFiBQ==", 342470442),
            S.d("N7dkz4Kt9MTWmg==", -2039186813),
            S.d("QlMwahOnRKyeOT4KCpqMrDjZ", 1019747383),
            S.d("+r7bmGrXA4oHeemd", -41337665)
         },
         S.d(
            "lSVweTPVWNV6rh/PoRG1GSGnS8UyweEJm20w7bJigJ1zuRSnHzt+fml/K4U9dfnTBLAAHvI9J1Feeadzwfq2uFrt3sqlosDoDFZDWvrhLJXOe9slcRlDREuZ5GJII05jD43bLtagw98O+9S2pz0AmCXXN8mzQkpjh0k7HYX4/xTgBQ6sRH/4lJ8pRd8ravqCxc2FuC8EtGOC90otgM2c8f5m2lyS++OPXk8K7mxGd/CRx+BGok+Yik1FwPm85mhOImoSSnuhAXPAC9kUzJqfSbVrJQEgsQXIegDUCsoMLgX0aEnfcdoNVvdfQrSXfS4b54mii9hIf68ZIuxXTkF6PzHMuUMXh1LdNEY=",
            -1174400543
         )
      );
      this.delay = this.num(
         S.d("t2JcaqUVak4JPw==", 2102635683),
         S.d("FJP3N410asG8jA==", 2130246241),
         50,
         0,
         500,
         S.d("fxfjkw==", -595575216),
         S.d("tofm8UIR3Bwtvz+5m4rr85f4QfiCiOAKCAVh+eM60YkhCbBd394JF9UxkGMxSFQXnRPYH9tN", 1958220124)
      );
      this.duration = this.num(
         S.d("cSMWS+PxCq8uWA==", 570914319),
         S.d("TNMC94MViONyIUHl2WLBow==", 1482238981),
         2,
         1,
         5,
         S.d("FLLbFrU5gvtqah9Q", 848673497),
         S.d("54Al0vAXxvVD5JguhgZ/Ak7b2zC9tLq6x/bMnb695FY=", -479843951)
      );
      this.shownWhen(this.duration, new Mod.Shown() {
         @Override
         public boolean shown() {
            return !S.d("m2116L13ikFDnQMU", 842109038).equals(x.this.mode.getString());
         }
      });
      this.between = this.num(
         S.d("IdA63y2isGeNbA==", -1675257527),
         S.d("RQ5tKgpJLDQ2Dj+1BWw=", 972330723),
         300,
         0,
         1000,
         S.d("9oJJhA==", -812708894),
         S.d("4bwJmwp382KDyCk3Y5NuhemwYd0h/iXcv6m7TfWz8CyQXTGP/lG0ToYmH/2upxQPMZh0rCDC", -26308966)
      );
      this.chance = this.num(
         S.d("glKkAFSXP2X4zA==", -2085970277),
         S.d("iPXhtj9/8zTS0AwH", -514644247),
         100,
         0,
         100,
         S.d("h3s=", 1300924159),
         S.d("oQuDYTUsYiuE5TEgGIk2XbfWSi5xh9l7jPxY/Sh3je7GDYIKQ0Tsvy8SOIZI7vm+GENHVJVFHqDoS7DFVafoTA==", 879354076)
      );
      this.randomize = this.bool(
         S.d("VI02ogiVQzRHGw==", 1445125998),
         S.d("Qpn3hGMYrN6KEnp435fPiejq402scNLRry7vlKJT6Z4=", 1687165180),
         false,
         S.d("0kKzUNmKcpkQiCQRq/fiJ5fWJvTziJNmVyCmFiN6X+xmyywPmNXbqy59rlhqxWQn4J4=", 147221313)
      );
      this.playersOnly = this.bool(
         S.d("8ONaYaPhnZp/nnerr5L0WltEznk=", 572424044),
         S.d("Cb0BSugd06isudJ1YG9AWZjt4+pCUl3v", 2013819611),
         true,
         S.d("jzqbpc8oUAQmogHG40ITdsrsRh3pqDKmobMHQDjmnZQiNCmGH7Ue1DLWs9LYMw==", -1705726473)
      );
      this.landingOnly = this.bool(
         S.d("S50EAXtTge5l4AbPPkz7uvQjRQk=", 568635887),
         S.d("DZluk4r50nd+w5kGwyd/LQ2Bk/yuXJa3EfmAFjSXV3YiBFUI9cw=", -187556691),
         true,
         S.d(
            "Df6G0Gnkn+p/NZPorEdz05Xq5eubtRtFXbbmp66qdeGMYT5g52GZLRFd1Hv0tg5QU98EAbSixnn6to0xgeKxLNImg9mwHLpnZqzVoAhFhi/g9Wc1iy1bofWq6isR3Q/GmjyDhjtvWRzP/HBXXrWHW7vuIvVCogRF9R7+RLV28H406dCkkoWf72mhv/ssmKPbQ9ucjQ5A",
            -1673867390
         )
      );
      this.weaponOnly = this.bool(
         S.d("aGNC485ry3mL3BybT4iDSsnfsiQ=", -1432581645),
         S.d("1mOiuF9Z4XZEuizaUQUm7UOnyNOT6Ks/bi27kurEIQA=", 1506719350),
         false,
         S.d("8CFsYHtXHtVWi19J2znpvT9QOYDxylDSqCTZaJzw/YSWuv7sV1IOKr8FcYtYTUyGfomLMjv4TE5VJpGrixnmWYo4loojb+UtW5bQpEztqjlxkrbmedp58wgq45Y=", 883005)
      );
      this.damagedOnly = this.bool(
         S.d("qmg/at5Ec1Yx5ABdSXut4OzSPOY=", 1684944538),
         S.d("fD9uH6NloCvRqoIb1hyR/Lu3mF4KSi64e8etgROgIaqAS2ivnN2dDQ==", -2033564727),
         false,
         S.d("XD7Wy+XXxwrj3pVu6s0efN5SacfnEn7S3DgUovThN0nPoppt7ET7JakYu8QwaQt3uvb+b0C8ehHXIa6+UePDg/VV", 1897327005)
      );
      this.zestTap = this.bool(
         S.d("uFoRzJLM7GtpIuei1zcS+A==", 1831233809),
         S.d("m2nyqbXXM7iyPm6wPW25NQ==", 348011594),
         false,
         S.d(
            "cpW1pf1QRU4ZXHfkoTwHv4YM786qjAoMkzhcv6JoUV5opjCdvucp1AcTmbYCdlHHhcjEb2cTQc5aSVYuPxBHRyni93HJqVytCccu8ktpFXS/bOoHEJB/rwqUSlXApalEBv2wnFrc2aRoxoaWiY4Yk8w/IW21CJQEUfMa69f31JHhVD9eTxoep0QWIqTp6r79e9FqKkLgOsjFd5vDHZ6vofrMaCsklNN4OkOecB+8iHGg8pY4AIejJW2FhZu6cu+UtWFQhHRf8kVjfRgMu++8dPkYFXjkUsqSV9W5zdyK9daZXccIpQQdLRv0+l80GVyHMIpHFfCCsmPZQPcYVoxTPmtHDdeNGr8j",
            -1963530028
         )
      );
      this.disableBlockhit = this.bool(
         S.d("z4gSo2a5RiKAoIgOR6e6pQ==", -1209662468),
         S.d("5Tty9rp3ZOJMCrs1yM5a5NVaVb2Pjdm+QqYzmZUkbJA=", -1182628130),
         false,
         S.d(
            "Q3l0z/SCVuZbHYr5vsOpaE9sMiITVKMDG/kvZ4jzlL2n5PnMFV7wdIslICx/ihe7tj9gD44Ibk4m2QW/gsK03A2T2s8R2mPN8Gv2fiFYNkJjiiQOy/sjVJSl8Zakavpx8yXIuqGHvIeZqoIwjE1p/eM+b+xtfM/tbxQX+VgD5E6N5Bes5no2fkm2tAgqPOpF9zP9zg6CHiw98mLNvfEGzaJI8QdaczrW2xsF6KRlSe1GN4lbVGtC4YetVlJfYzmwxWPzxp2yUrmNPyjRErjuMpNSV//kEcja/v4/xcqjv8GlssohadI=",
            1534066998
         )
      );
      this.shownWhen(this.disableBlockhit, new Mod.Shown() {
         @Override
         public boolean shown() {
            return x.this.zestTap.getBoolean();
         }
      });
   }

   @Override
   protected boolean onSend(C_03562565<?> var1) {
      if (var1 instanceof C_94816707 && ((C_94816707)var1).m_62746061() == C_11587539.f_13181237) {
         Minecraft var2 = Minecraft.m_20213497();
         C_57778754 var3 = var2.f_28396371;
         if (var3 != null && var2.f_26407825 != null) {
            C_42232651 var4 = ((C_94816707)var1).m_22189017(var2.f_26407825);
            if (var4 instanceof C_74425583 && ((C_74425583)var4).f_74213954 == 0) {
               Integer var5 = this.lastLanding.get(var4.m_27036738());
               boolean var6 = var5 == null || this.tick - var5 >= 10;
               if (var6) {
                  this.lastLanding.put(var4.m_27036738(), this.tick);
                  if (var4.m_27036738() == this.comboTarget && this.comboHits > 0 && this.tick - this.comboLastTick <= 20) {
                     this.comboHits++;
                  } else {
                     this.comboTarget = var4.m_27036738();
                     this.comboHits = 1;
                  }

                  this.comboLastTick = this.tick;
               }

               if (this.playersOnly.getBoolean() && !(var4 instanceof C_40996800)) {
                  return false;
               }

               if (!var3.m_27780286()) {
                  trace(S.d("1mQFnVvwhMobFQEGFGeiqD+WZrqbydE1F2qx3hv0rgr4UvaTj5kppExAV83zI6A33neuwVbd/9MOvhpuEBk=", 2010085627));
                  return false;
               }

               if (this.landingOnly.getBoolean() && !var6) {
                  trace(
                     S.d("G8DpFPu9oFWEEuRNBzni20HkwiY=", 979659694)
                        + (this.tick - var5)
                        + S.d(
                           "LA6TpfknatMgoPUDPHvBvf32kVgCtK73bZ0xaTLqLo81laDSVreE9/nBGfoskmN983cB+v5xF9NEkxyrWW67p+PDMBY+TB7dLPYjo5Ho/afyOFYrcWW/h6ACj2IIxQeFk1Q=",
                           717699514
                        )
                  );
                  return false;
               }

               if (this.weaponOnly.getBoolean() && !weapon(var3.m_68650840())) {
                  trace(S.d("FMO07ep74IYuNVYyYk2ExRIggGe2R8DhqRdI6bloK6NKtpP4HHI=", 1504047451));
                  return false;
               }

               if (!this.damagedOnly.getBoolean() || var3.f_51635995 > 0 && !Knockback.hurtByEnvironment(var3)) {
                  if (this.plan.waiting() || this.plan.running()) {
                     trace(
                        S.d("vDJzNcc9zEW4Sxoy7bEXRRLQuKcKS/is8GdwbGROG3L5xsyk7Vzeyms2tCs=", -144195259)
                           + (this.plan.running() ? S.d("MfXQ1P6JKq/5NcXGnbE=", -1940786941) : S.d("OWpBiwNpswUJsuMlEho=", 1133517855))
                     );
                     return false;
                  }

                  if (this.random.nextInt(100) >= this.chance.getInt(100)) {
                     trace(S.d("vF4SoxLxKYxCkHSX+DIyShunEDIsenzwgLtk2BKQoo0=", -27711314));
                     return false;
                  }

                  long var7 = this.delay.getInt(50);
                  if (this.randomize.getBoolean()) {
                     var7 = Math.max(0L, var7 + this.random.nextInt(51) - 25L);
                  }

                  trace(
                     S.d("A/XRhnZw5AE=", -1892169730)
                        + this.plan.hit(this.tick, (int)Math.round(var7 / 50.0), (int)Math.round(this.between.getInt(300) / 50.0), this.tapLength())
                        + S.d("BO5n6g==", -1449280897)
                        + this.mode.getString()
                        + S.d("bGE=", 1673623971)
                  );
                  return false;
               } else {
                  trace(S.d("PG2p+yiybWq7/tZw+GGZqvGAdckbJ66GIL+epAustRg1jACMDfb3g5U1", 1744805614));
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.f_28396371 != null && var2.f_26407825 != null) {
         this.tick++;
         this.holdUseUp(var2);
         if (this.landingWorld != var2.f_26407825) {
            this.landingWorld = var2.f_26407825;
            this.lastLanding.clear();
         } else if (this.tick % 200 == 0) {
            Iterator var3 = this.lastLanding.values().iterator();

            while (var3.hasNext()) {
               if (this.tick - (Integer)var3.next() > 200) {
                  var3.remove();
               }
            }
         }

         int var6 = Knockback.hitPushes();
         if (var6 != this.seenPushes) {
            this.seenPushes = var6;
            this.comboHits = 0;
            String var4 = this.plan.knockback(this.tick);
            if (var4 != null) {
               trace(S.d("mCnKNGE3NmY=", 786170963) + var4);
            }
         }

         boolean var7 = (!this.landingOnly.getBoolean() || ServerSprint.spent()) && !this.inZestNonSprintWindow();
         String var5 = this.plan.startOfTick(this.tick, var7);
         if (var5 != null) {
            trace(S.d("i2fAn2Ki2pQ=", 96279861) + var5 + S.d("HK+dsw==", -1410754876) + this.mode.getString() + S.d("eEs=", -284970660));
         }

         if (this.plan.running() && S.d("bmtG8YvvUxrz2WrG", 482002185).equals(this.mode.getString())) {
            ServerSprint.requestStop();
            this.plan.applied();
            this.plan.ran();
         }
      }
   }

   @Override
   protected void onInput(C_54206210 var1) {
      if (this.plan.running() && !S.d("myGb33QPiypG3SMi", 1906275098).equals(this.mode.getString())) {
         String var2 = this.mode.getString();
         if (var1.f_81168741 > 0.0F) {
            if (S.d("AHVPh9rjF6l4Yw==", 147140570).equals(var2)) {
               var1.f_81168741 = 0.0F;
            } else if (S.d("U9XdosJqelwLcg==", -1719126559).equals(var2)) {
               var1.f_81168741 = -1.0F;
            } else if (S.d("AaT12EErjfUxoaBrSFGrSydH", 1051980891).equals(var2) && !var1.f_28813338) {
               var1.f_28813338 = true;
               var1.f_81168741 *= 0.3F;
               var1.f_54482307 *= 0.3F;
            }

            this.plan.applied();
         }

         this.plan.ran();
      }
   }

   public static int ticksUntilSprintBack() {
      x var0 = instance;
      return var0 != null && var0.on() ? var0.plan.ticksUntilStart(var0.tick) : -1;
   }

   public static boolean blocksSwordBlock() {
      x var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      return var0 != null && var0.on() && var0.disableBlockhit.getBoolean() && var0.inZestNonSprintWindow();
   }

   private static boolean knockbackItem(C_57778754 var0) {
      return C_47465897.m_81396724(var0) > 0;
   }

   private void holdUseUp(Minecraft var1) {
      int var2 = var1.f_58088711.f_49149367.m_31350030();
      if (blocksSwordBlock() && var1.f_28396371.m_68650840() != null && var1.f_28396371.m_68650840().m_23235460() instanceof C_64104387) {
         if (var1.f_28396371.m_12809585() || this.useHeldUp) {
            C_23708450.m_57566831(var2, false);
            this.useHeldUp = true;
         }
      } else if (this.useHeldUp) {
         this.useHeldUp = false;
         C_23708450.m_57566831(var2, C_76792751.m_40094820(var1.f_58088711.f_49149367));
      }
   }

   public static boolean blocksRightClick() {
      Minecraft var0 = Minecraft.m_20213497();
      if (blocksSwordBlock() && var0.f_28396371 != null) {
         C_88708284 var1 = var0.f_28396371.m_68650840();
         boolean var2 = var0.f_81460813 != null && var0.f_81460813.f_92820457 == C_25850426.f_13890456;
         return var1 != null && var1.m_23235460() instanceof C_64104387 && !var2;
      } else {
         return false;
      }
   }

   private boolean inZestNonSprintWindow() {
      C_57778754 var1 = Minecraft.m_20213497().f_28396371;
      return this.zestTap.getBoolean() && var1 != null && !knockbackItem(var1) && this.comboHits > 0 && this.skipsReset(this.comboHits + 1);
   }

   private boolean skipsReset(int var1) {
      return var1 >= 2 && var1 % 3 != 1;
   }

   private static void trace(String var0) {
      CombatTrace.event(var0);
   }

   private int tapLength() {
      return S.d("awl9fOv6tnx6mGr9", -1744813403).equals(this.mode.getString()) ? 1 : this.duration.getInt(2);
   }

   private static boolean weapon(C_88708284 var0) {
      return Weapons.isWeapon(var0);
   }

   @Override
   protected void onDisable() {
      this.plan.reset();
      this.lastLanding.clear();
      this.comboHits = 0;
      this.comboTarget = -1;
      this.seenPushes = Knockback.hitPushes();
   }
}
