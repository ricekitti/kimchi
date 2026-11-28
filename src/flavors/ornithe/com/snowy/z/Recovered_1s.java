package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.InboundPackets;
import com.snowy.util.Weapons;
import com.snowy.util.WorldDraw;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_05062620;
import net.minecraft.unmapped.C_11134548;
import net.minecraft.unmapped.C_14614014;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_34303511;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_37218927;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_47185453;
import net.minecraft.unmapped.C_48216712;
import net.minecraft.unmapped.C_53729405;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_61522066;
import net.minecraft.unmapped.C_65195890;
import net.minecraft.unmapped.C_67358769;
import net.minecraft.unmapped.C_81132206;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_97598839;
import net.minecraft.unmapped.C_48216712.C_26678328;
import net.minecraft.unmapped.C_94816707.C_11587539;
import org.lwjgl.input.Mouse;

public final class Recovered_1s extends Mod {
   public static final String TARGET = S.d("58Pbx+3cz55a2FZp", -1263263486);
   public static final String ALL = S.d("R/e4PoJo", -800030690);
   private final Property mode = this.mode(
      S.d("Uhl84Hhv/M0=", -1659314726),
      S.d("LdM53KsqhJ4=", 2061450797),
      S.d("Wl5Y/cIdHQHVfra1", -583169813),
      new String[]{S.d("NZPFky9n7agfhNSq", -642809285), S.d("jjnqHtYh", 243041295)},
      S.d(
         "KYyHcyoxNfZ80uwmXhZg1BWmZ/Qk8yf/2mzOTadWpLzrhEkGsR/WUXvk8rC0H+EMDuSmz9CO4/RJjGHuM156UxsFD3bC5Mvyco4cAhuUKJkiMlLNW2EflA5+/CZqbd5mHnF0HIOVTzi/JxPmHkUcBtonLsLY1lsUCSUPwr28HesSDx6aTYR2iltTU2CMyw==",
         -1130798880
      )
   );
   private final Property delay = this.num(
      S.d("aEHoSu85gcY=", 1052031253),
      S.d("9e40HoO5ag3Vfw==", -1560199293),
      200,
      50,
      600,
      S.d("27MW6w==", -1048733264),
      S.d("jC7AAY/rGtJXrZf/ZwxKI+RnUH9y75MKgU7LX2QpZGNc0kcInSLcqausC/kD18m21E3oEfk/XHfhxs7Ih2JbW+Htr6ittUfCBCO+NPnP+GA=", 13985790)
   );
   private final Property minDistance = this.dec(
      S.d("cwly85FWWwI=", -1244483446),
      S.d("obsZHkW7hh795aODeQ4Fida9", 246863398),
      2.6,
      0.0,
      4.0,
      S.d("8WGy9p1bZT5PIzNC9lE=", 1968763130),
      S.d("BF2UoFzyTshr+5MzTv1j2egqVfC6biuOhl8P/Xy+aFJWTBc6sb+aXZ6n4zXEYy+EoRybjZUdvaqmdLydDGvxVmPpUN3UZQ==", -1941383713)
   );
   private final Property maxDistance = this.dec(
      S.d("A/AnQpjwzZY=", -2054848318),
      S.d("vFJAFknZSqTW80aD10J+stH3", -1317950197),
      5.0,
      3.0,
      8.0,
      S.d("BhUzbybo1D92TfkcvZM=", -1268520575),
      S.d("ZVxBucoxlGEBT2AyzwrijX9wflDyrYJTh+VfxvNlpIU8UcZYkTBW7Hrxh373JkDHPD50ZRQ2IJ53vnCRB9lv4azJwvqQZAdQ", -19959351)
   );
   private final Property cooldown = this.num(
      S.d("NbqLp5JvmGE=", -1440040006),
      S.d("pTN7xSc9CCOgo3aWb3okmw==", -1423002390),
      0,
      0,
      2000,
      S.d("ZWw4gg==", -1588804708),
      S.d("vXML2Xfm3vzb4sAVabU1nY6j49BhEOhT2CRS3O41WHlQSYcvJp4LgO26uJHB94LhsCsUfskdEj0uLGBTHJ3SlBWk", 451584387)
   );
   private final Property leftClick = this.bool(
      S.d("XG0rs53r8kP5ngJNj625//DJpzs=", 565415927),
      S.d("W5UrvqfintJ0wY3n7IM7kCm8dvZEkL+PIjgigOu4mqpnde4K", 461499902),
      true,
      S.d("QMhtnUuPcjPc6PGwoTNJwDEqLsBSGtTWOoCpuxrUEjzYXm/ZWfRI2cC/1Uk3jw2V3v+aK5oB5dX/e3QaS2M=", 1216497152)
   );
   private final Property weapon = this.bool(
      S.d("2L7zG6W3NAvArj3PTS9tdnvESzA=", 2028226600),
      S.d("l7MJr9rgecMCKMRCbNPrQ7/WeZSxlw9Tqnhk+sZULD0=", -920641333),
      false,
      S.d("1ht6qrK3pIbl2ENH4wXSp7767L2Vxrm3xuT4dxNcg5DZvwvHLh8fxqI4xyqiYA7LtJicHATtiUyoxhIkqmeUl/02MU1nPBheNeab8GehrlUJQV5KMCowY0fmijw=", -1760029447)
   );
   private final Property hittable = this.bool(
      S.d("YTuz401aLhN1rRy+oMHB5rA3LUk=", 851286442),
      S.d("JOK4V/S0KB3tJesBOTqyatuhZ50xaJKio5Q=", 893402684),
      true,
      S.d("2s1LtnTlerMDQ+nbJsS7XF1bN1ZhgDoiWv+W2fKuDR+ahQVWadjx1pN2kTV52qKosIaS+249RKMQ2IuGydbwaiAYwVpy0a8/7nn2oE9N1U3WUhtTB7MxjO2mpiB2VA==", -1625186602)
   );
   private final Property realPosition = this.bool(
      S.d("PB6SWX/FL+jyRZIn5lM=", 980527928),
      S.d("Kg0yqB7N9a2wwV6qDZPJ0Rg0YMo4NkuBhCc=", 267616258),
      true,
      S.d("5S3nkWkQAit7EFo4oic5+fI0ilRFo/4sIRe/nLLbfqvBQ5lhKV27JDlFRDelvtRD7YA+Q8+7eo7n2Q==", -1857767676)
   );
   private final Property glow = this.bool(
      S.d("wBqoSqeupY8NxgtxrcE=", -358161201), S.d("BtDIt1Hww34=", -448147912), true, S.d("Jka74+WLVifLMqfPox9rG5SnSRYB/IxsU9X5Dw==", -1633663171)
   );
   private volatile C_40996800 target;
   private volatile long targetAt;
   private volatile double realX;
   private volatile double realY;
   private volatile double realZ;
   private volatile InboundPackets.Hold hold;
   private volatile long releasedAt;
   private volatile boolean flushNow;
   private final InboundPackets.Watcher watcher;

   public Recovered_1s(Configuration var1) {
      super(
         var1,
         S.d("DpzFT8hkN/bz1H7ArC2AtK4A", -497411545),
         S.d("cyy4yTX4uvHYGLsT", 159542100),
         S.d(
            "4h1WdqdTK2F1U9flqsTrwwMR+mFDV4oj010HTvCQAGu2jg16kNY0/3vGZsPEhnJX8+Px0BxvrbaeFeTl+rt40HdrqbKslEo4t9WxzXAmmmhyWiQZZYfMxx4LsY3bazL57f0dJfSFqgU/22DZ8PsYHa5RMlgUlAAP7aTYDkJRctG04tJ/vRXC3Pbe+WLT3JWtqJl63BIrfZrTcQ==",
            1017016000
         )
      );
      this.shownWhen(this.glow, this.whenOn(this.realPosition));
      this.watcher = new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_1s.this.onPacket(var1);
         }
      };
      InboundPackets.watch(this.watcher);
   }

   @Override
   public String suffix() {
      return this.delay.getInt(200) + S.d("jDeWNw==", -1340922095);
   }

   @Override
   protected boolean onSend(C_03562565<?> var1) {
      if (var1 instanceof C_94816707 && ((C_94816707)var1).m_62746061() == C_11587539.f_13181237) {
         Minecraft var2 = Minecraft.m_20213497();
         C_42232651 var3 = ((C_94816707)var1).m_22189017(var2.f_26407825);
         if (var3 instanceof C_40996800 && var3 != var2.f_28396371 && !Bots.isBot(var2, (C_40996800)var3)) {
            if (this.target != var3) {
               this.letGo();
               this.target = (C_40996800)var3;
            }

            this.targetAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private void onPacket(C_03562565<?> var1) {
      if (this.on()) {
         Minecraft var2 = Minecraft.m_20213497();
         C_57778754 var3 = var2.f_28396371;
         C_40996800 var4 = this.target;
         if (var3 != null && var4 != null) {
            if (!(var1 instanceof C_24866764)
               && !(var1 instanceof C_67358769)
               && !(var1 instanceof C_04411667)
               && (!(var1 instanceof C_27971442) || ((C_27971442)var1).m_74342766() != var3.m_27036738())) {
               if (var1 instanceof C_97598839) {
                  for (int var8 : ((C_97598839)var1).m_86074015()) {
                     if (var8 == var4.m_27036738()) {
                        this.release();
                        return;
                     }
                  }
               } else {
                  double var5;
                  double var7;
                  double var9;
                  if (var1 instanceof C_48216712) {
                     C_48216712 var11 = (C_48216712)var1;
                     C_42232651 var12 = var11.m_48502660(var2.f_26407825);
                     if (var12 != var4 || var11.m_97524296() == 0 && var11.m_15313427() == 0 && var11.m_63606362() == 0) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = this.realX + var11.m_97524296() / 32.0;
                     var7 = this.realY + var11.m_15313427() / 32.0;
                     var9 = this.realZ + var11.m_63606362() / 32.0;
                  } else {
                     if (!(var1 instanceof C_14614014)) {
                        return;
                     }

                     C_14614014 var18 = (C_14614014)var1;
                     if (var18.m_55292927() != var4.m_27036738()) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = var18.m_71604511() / 32.0;
                     var7 = var18.m_93455211() / 32.0;
                     var9 = var18.m_03604812() / 32.0;
                  }

                  double var19 = reach(var3, var4, this.realX, this.realY, this.realZ);
                  double var13 = reach(var3, var4, var5, var7, var9);
                  this.realX = var5;
                  this.realY = var7;
                  this.realZ = var9;
                  boolean var15 = var13 > var19
                     && var13 <= this.maxDistance.getDouble(5.0)
                     && var13 > this.minDistance.getDouble(2.6)
                     && this.conditions(var3, var4);
                  if (var15) {
                     if (this.hold == null && System.currentTimeMillis() - this.releasedAt >= this.cooldown.getInt(0)) {
                        this.start(var4);
                     }
                  } else if (this.hold != null) {
                     this.release();
                  }
               }
            } else {
               this.release();
            }
         }
      }
   }

   private void syncReal(C_40996800 var1) {
      this.realX = var1.f_16319839 / 32.0;
      this.realY = var1.f_59722398 / 32.0;
      this.realZ = var1.f_79826809 / 32.0;
   }

   private void start(final C_40996800 var1) {
      final boolean var2 = S.d("E1HOEQSR", 101686404).equals(this.mode.getString());
      this.hold = InboundPackets.hold(
         S.d("7AAhIiS0+SwLLsMwwAFKz3FI", 1246663239),
         new InboundPackets.Rule() {
            @Override
            public boolean matches(C_03562565<?> var1x) {
               if (var2) {
                  return !Recovered_1s.passesThrough(var1x);
               } else {
                  return var1x instanceof C_48216712
                     ? ((C_48216712)var1x).m_48502660(Minecraft.m_20213497().f_26407825) == var1
                     : var1x instanceof C_14614014 && ((C_14614014)var1x).m_55292927() == var1.m_27036738();
               }
            }
         }
      );
   }

   private static boolean passesThrough(C_03562565<?> var0) {
      return var0 instanceof C_47185453
         || var0 instanceof C_65195890
         || var0 instanceof C_26678328
         || var0 instanceof C_11134548
         || var0 instanceof C_36877109
         || var0 instanceof C_92666871
         || var0 instanceof C_81132206
         || var0 instanceof C_53729405
         || var0 instanceof C_34303511
         || var0 instanceof C_61522066
         || var0 instanceof C_37218927
         || var0 instanceof C_05062620;
   }

   private boolean conditions(C_57778754 var1, C_40996800 var2) {
      if (!var2.f_42219270 && var2.f_74213954 <= 0 && !var1.f_77844715.f_77637162) {
         if (System.currentTimeMillis() - this.targetAt > 1500L) {
            return false;
         }

         if (this.leftClick.getBoolean() && !Mouse.isButtonDown(0)) {
            return false;
         }

         if (this.weapon.getBoolean()) {
            C_88708284 var3 = var1.m_68650840();
            if (!Weapons.isWeapon(var3)) {
               return false;
            }
         }

         return !this.hittable.getBoolean() || var2.f_51635995 <= 1;
      } else {
         return false;
      }
   }

   private static double reach(C_57778754 var0, C_40996800 var1, double var2, double var4, double var6) {
      double var8 = var1.f_89295741 / 2.0;
      C_94584382 var10 = new C_94584382(var0.f_78826675, var0.f_31030949 + var0.m_75246573(), var0.f_97691941);
      double var11 = Math.max(var2 - var8, Math.min(var10.f_96140729, var2 + var8));
      double var13 = Math.max(var4, Math.min(var10.f_95060918, var4 + var1.f_80245663));
      double var15 = Math.max(var6 - var8, Math.min(var10.f_88390642, var6 + var8));
      return var10.m_74339345(new C_94584382(var11, var13, var15));
   }

   private void release() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      if (var1 != null) {
         var1.release();
         this.releasedAt = System.currentTimeMillis();
      }
   }

   private void letGo() {
      this.release();
      this.target = null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START) {
         InboundPackets.Hold var3 = this.hold;
         if (this.on() && var2.f_28396371 != null && var2.f_26407825 != null) {
            C_40996800 var4 = this.target;
            if (var4 == null
               || !var4.f_42219270 && var2.f_26407825.m_99124674(var4.m_27036738()) == var4 && System.currentTimeMillis() - this.targetAt <= 3000L) {
               if (var3 != null) {
                  if (var3.isActive()) {
                     var3.flushOlderThan(this.delay.getInt(200));
                  } else {
                     this.hold = null;
                  }
               }
            } else {
               this.letGo();
            }
         } else {
            this.letGo();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      C_40996800 var2 = this.target;
      if (this.on() && this.realPosition.getBoolean() && this.hold != null && var2 != null) {
         double var3 = var2.f_89295741 / 2.0 + 0.05;
         C_82690114 var5 = WorldDraw.relative(
            new C_82690114(this.realX - var3, this.realY, this.realZ - var3, this.realX + var3, this.realY + var2.f_80245663 + 0.1, this.realZ + var3)
         );
         int var6 = WorldDraw.themeTop();
         int var7 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var5, WorldDraw.withAlpha(var6, 34), WorldDraw.withAlpha(var7, 16));
         WorldDraw.box(var5, var6, var7, 0.85F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.letGo();
   }
}
