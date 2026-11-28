package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_28786548.C_08529626;

public final class Recovered_3y extends Mod {
   public static final String SELECT_NONE = S.d("F6hkDn+NHcY=", 913330711);
   public static final String SELECT_DEPLETION = S.d("21HgqS8QIHo6cjHvUA31643QWCud6TU/", 999587658);
   public static final String SELECT_ALWAYS = S.d("YtMmkivN96Bz9ujX", -514011712);
   private static final float TICK_MS = 50.0F;
   private static final float LOOKING_DOWN = 70.0F;
   private static final double DIAGONAL_FROM = 20.0;
   private final Property edgeOffset;
   private final Property unsneakDelay;
   private final Property speedCheck;
   private final Property selectBlocks;
   private static final double SPEED_EDGE = 0.1;
   private static final int SPEED_UNSNEAK_MS = 150;
   private final Property randomize;
   private final Property sneakOnJump;
   private final Property avoidDoubleSneak;
   private final Property requireSneak;
   private final Property holdingBlocks;
   private final Property lookingDown;
   private final Property notForward;
   private final Property counter;
   private final Property glow;
   private final Recovered_23 blocks = new Recovered_23();
   private final Random random = new Random();
   private boolean sneakOwned;
   private float unsneakCountdown;
   private int placementCooldown;
   private int heldBlockGrace;
   private boolean wasHoldingBlocks;
   private int lastClickTick = Integer.MIN_VALUE;
   private int depletedTick = Integer.MIN_VALUE;
   private boolean swapArmed;
   private int remaining = -1;
   private int remainingSlot = -1;
   private int preSlot = -1;
   private int preSize = -1;
   private static Recovered_3y instance;
   private boolean inputGate;
   private boolean actionGate;
   private float edgeRandom;
   private float delayRandom;

   public Recovered_3y(Configuration var1) {
      super(
         var1,
         S.d("IKUidRoOgCQO13wwU3b6VWGZst8+yUTEv9g=", 1243497557),
         S.d("nHEPI8dc6/KHiZl7", 1536293160),
         S.d("zKHmKtoVuLrAWYNzhmdBwD50Y4GYeceOT5TkMlkaBI+YQzOUjoA291B1sw8bEyNm4NIV9MVS/y6YBjiBAbe001PZn6fQ8sJx", 1742722736)
      );
      instance = this;
      var1.getCategory(this.cat).remove(S.d("ayl0ZgR+MGqAEHvETBvnqjwfC6CjXy/n+gesBSdWtdCoV5ZQh18=", 2068080412));
      var1.getCategory(this.cat).remove(S.d("O2+fTvMq97MtCOviZJsXq2ISOUXDs9LOUcT8iw==", 1402964856));
      this.edgeOffset = this.dec(
         S.d("JAFh2zEPsJQ=", -2121867231),
         S.d("+NDCdMOLZEqM5S9p4mCW2N9ir+X0KA==", -880093175),
         0.0,
         0.0,
         0.3,
         S.d("JCJ6yaGZhb2fwN/+fds=", -1456303552),
         S.d("5T2LPImM3y+Hm4SFGBNocLzdm2wm+j2Fnmjjjzizlu5YkcVgPuPhb6zZj+qNyuHhQ/BwOTmFthVcL92fQ4836Z0ZNM8FmJIu6edJFRqtH2OVyuM1WL8mzvfyMTwRjbbB", 1684433781)
      );
      this.unsneakDelay = this.num(
         S.d("oRSdozgbj3E=", 1115873882),
         S.d("NzJQtj4vK6ykdyy9VQXaUHxUpF1rQ+dIdnw=", -2102908317),
         50,
         50,
         500,
         S.d("Jubf8w==", -703877675),
         S.d("6INoBf3PTF3Kz8O4IZ9tuitfwQRuwXC2lRgEXTij+uoIVaK9tJkjZvZPNYaHyFvfoBI56T99TE5ZeHpTvKL1CQ==", 198337457)
      );
      if (this.unsneakDelay.getInt(50) < 50) {
         this.unsneakDelay.set(50);
      }

      this.speedCheck = this.bool(
         S.d("uasKT5iR/gA=", 217508106),
         S.d("Zgg3c1XJ+J/QE3Yg3HTRu0hBkCAnyQ==", -1876524305),
         false,
         S.d(
            "irfSmQUq9Cai6QT4EfjO/FS4dc13tnmPdh1qon/ig2yp1yXD7JbXdLuILIcKo8w8rBroAczElfSsecukcBYczLp2y3gyyq8geWyYP5j+WV9Ki+M4iEM3HTUjlJrnZ/4CLicwhhd3QUgUT3XCMqwb44zK2bpNHIslx4lljVI+T0o5ZktETzII8BTtt5mIiqtRkHO5xVzkXHVHRwxq2lcz8l86kxhxgDe6huPaWgr9g9J88SYfaEjUxaMh/pj025/A2gp/q/Hl",
            -1694040955
         )
      );
      this.selectBlocks = this.mode(
         S.d("OPM+6jgWQ/U=", -1551552989),
         S.d("Hjn2WBCzGrxmbmoWvtRXL7c1qgDf/zrGX+Y=", 1117742675),
         S.d("FsRX98B4yOU=", -444580217),
         new String[]{S.d("L4zfns8Zhuk=", 266869238), S.d("qQ2I+Vu6CLv/D64lGUuMywqFii0M1F2O", 1707929620), S.d("6bYuq4qx8eTq6Tg3", 406532277)},
         S.d(
            "7I1crTi1xJEicy5JVac0ZAzYyiBPQllRvEWfx9ydHn/cJ/93uX5ahAYuGiB+Cg2+ZMqvOsD6BtZyjTblIqUfVJK23DHrR6QPMW2sRs9mvBb2TMujXPboruauyT8E5jHduiRecC0bMRnkSmJPbBuOZkX12TSUmBipoHVjEOFGKyqqjIlHSKusI8dSi+UqJFkiu4ueau6koCh0n3Td/q/vQ/3lZutZIsJlEr/9sGkm/oWCXMx7awe6MTFsCVcrj+UkBurlQVSM84YQgYjclYtU+4XtPrkwhFFolRxcfokLyTtavgVGI2IT+TkUjXONLgXYZO/3O9QcRSehTN+CODWKOXUOet4o1KF9Hv++YL4a4RMhfmWxzMj7NSbj",
            -743372267
         )
      );
      this.randomize = this.bool(
         S.d("S8ZTzjaf858=", -1928231585),
         S.d("GcAgPY9XVj8ArrP21HN/PnTt", -797297883),
         false,
         S.d("29gHjdKbsqy03judC9YNd9flwcuhK6K7ihn/CpSl5woVSKfAI1hTLSN3HIepayGkk/PNK1R07wNZkpkXfPlgVmmZmy4NHQ==", -267378238)
      );
      this.sneakOnJump = this.bool(
         S.d("V0mLRYwxTWk=", 573779254),
         S.d("UOSvplIhL8wxFZpKrhR7c96kvSmjqiXHH54=", 228376925),
         false,
         S.d("BgJhdyhjNzruygFDdCl7B3K3tASxi6x+0EfFfnXJ8T5JxsOSenRLm/iS/26Vcd+sN4IYLXJoSHQ3LUXFQdgmu01nd9KWog==", 1160637078)
      );
      this.avoidDoubleSneak = this.bool(
         S.d("yn3Hm0F5fZQ=", -2037486569),
         S.d("LO7O+q2BTVNCYNYV3MidwelXYKYWuIR5u0yOYkRufDSLyD+l", -1531684071),
         false,
         S.d(
            "QqDuILM8umkIWuLxzQfqXPNMsXG5JvP5bwj0hv2aiy1UoKBdX3tuy69+5Khwv501KDxIQielgyLKCCn6vIQVITMgq35Iu1Fbn8Vq256eeHW6zBel1DOxYrb0T+2LACbEwKO3bNe9lOzFEA==",
            -1422648057
         )
      );
      this.requireSneak = this.bool(
         S.d("rSGmXLiWsbt15zmuHcvpFgfnpAA=", 640420036),
         S.d("dhvyYs1cT3+fp9kGyn4Nok2x/gwol8QoBpc=", -1208034166),
         false,
         S.d("QORs6PnRh1xo/pliC/M4m3k3pKin0JFicKxbrf9iEndBdXd1wFjNGYQ41n1qcbmuF/Q0eoFARZ/QbxPlpduaPfssfLLryy2z", 684469677)
      );
      this.holdingBlocks = this.bool(
         S.d("1PG+PNMVHha6H+PXn5zok/2Nz7I=", -2070447553),
         S.d("1/cWZVrK3RNQO98f2zyVSCNspkp1BWZq2ih3lA==", -192714509),
         true,
         S.d("roFkCjrud1l95Z/Zeb/lfyFJcgVnIan1UXmwDbYE/+0k9mVVkYbbR+hxqSVi349Xl/kXGw==", -1405650272)
      );
      this.lookingDown = this.bool(
         S.d("MXMkUBXt7ShmkAeVmvgaQzI5pYc=", -587419909),
         S.d("v33+DERvT+OSnobU5IP+HxmMy8/buoUt", 1953932619),
         true,
         S.d("sHsR6hho76BwOv5ygGaMvqhIyJIXaAnstJn6ZHZWZhKEeIGjyVb+4zdMeJhJTLfA", 1780748622)
      );
      this.notForward = this.bool(
         S.d("rYmm+mC3qioTHcoCk6CpT8RQfQ4=", 1159019585),
         S.d("PLGk3/tDK8sAI1iKwGa06PWpq+RAC3vdJFGx7LNxko80zCXE", 1944556751),
         false,
         S.d("4X+nlaT3hPhUyfnTTli5zZNgMxFrLZGMEnc40k/cc4BjDAd7oG6DDrjD87TTnyMIXltU4A==", 367071651)
      );
      this.counter = this.bool(
         S.d("m7k86Jw5neQcWnBPfVQ=", -1400303317),
         S.d("IBoztGYlWRwvBgN06T2rIecifUNZqQ==", 758169774),
         true,
         S.d("PmA0rt99CtL9RQmWqaiupycK+OiYwvhHLDbehLLSjBFrqT0CuGZ5wbfS5eg83JWIQA1x7OxZ7TCBaQePNDH9RQt9bxVU5T7zTJccm0aQr7YAM+HwZpY=", -1205267810)
      );
      this.glow = this.bool(
         S.d("KpuawcMQhWHFv2+EUIk=", -2026631156),
         S.d("Ym1009dkygk=", -2094301294),
         true,
         S.d("DozHK95y2++OxpI/JyfytxPTHoU2mwNpvA9Vj0o7xWJu11KavwHiwP2Qq+s=", 1898923698)
      );
      this.shownWhen(this.glow, this.whenOn(this.counter));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && var2.f_26407825 != null) {
         this.inputGate = false;
         this.actionGate = false;
         if (this.on() && var2.f_70816363 == null) {
            if (this.placementCooldown > 0) {
               this.placementCooldown--;
            }

            C_23708450 var4 = var2.f_58088711.f_89071996;
            boolean var5 = physicallyDown(var4.m_31350030());
            if (this.requireSneak.getBoolean() != var5) {
               this.reject(var4, var5);
            } else if (this.lookingDown.getBoolean() && var3.f_03549461 < 70.0F) {
               this.reject(var4, var5);
            } else if (this.notForward.getBoolean() && var3.f_92990329 != null && var3.f_92990329.f_81168741 > 0.0F) {
               this.reject(var4, var5);
            } else {
               this.actionGate = !S.d("Kiv6BwQsboc=", -1594661469).equals(this.selectBlocks.getString());
               boolean var6 = this.selectSlot(var3) >= 0;
               if (this.holdingBlocks.getBoolean()) {
                  C_88708284 var7 = var3.m_68650840();
                  if ((var7 == null || !(var7.m_23235460() instanceof C_71827890)) && !var6) {
                     if (this.heldBlockGrace-- <= 0) {
                        this.reject(var4, var5);
                        return;
                     }
                  } else {
                     this.heldBlockGrace = 2;
                  }
               }

               this.sneakOwned = true;
               boolean var10 = var4.m_70603120();
               if (!var10) {
                  if (var3.f_47825615 || this.sneakOnJump.getBoolean() && !(var3.f_35148123 < 0.0)) {
                     if (this.footprintIsAir(var2, var3)) {
                        C_23708450.m_57566831(var4.m_31350030(), true);
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                     }
                  }
               } else {
                  boolean var8 = false;
                  if (this.requireSneak.getBoolean()) {
                     float var9 = var3.f_92990329 != null ? var3.f_92990329.f_81168741 : 0.0F;
                     if (var9 >= 0.0F || this.placementCooldown <= 0) {
                        this.inputGate = this.avoidDoubleSneak.getBoolean();
                        return;
                     }
                  } else if (!var3.f_47825615) {
                     var8 = !this.sneakOnJump.getBoolean() || var3.f_35148123 < 0.0;
                  }

                  if (!var8 && this.footprintIsAir(var2, var3)) {
                     this.inputGate = this.avoidDoubleSneak.getBoolean();
                  } else {
                     this.unsneak(var4);
                  }
               }
            }
         }
      }
   }

   private void unsneak(C_23708450 var1) {
      this.unsneakCountdown -= 50.0F;
      if (this.unsneakCountdown > 0.0F) {
         this.inputGate = this.avoidDoubleSneak.getBoolean();
      } else {
         C_23708450.m_57566831(var1.m_31350030(), false);
         float var2;
         if (this.speedForced(Minecraft.m_20213497().f_28396371)) {
            var2 = 150.0F;
         } else {
            var2 = Math.max(50, this.unsneakDelay.getInt(50));
            if (this.randomize.getBoolean()) {
               this.delayRandom = this.delayRandom + (this.random.nextFloat() * 40.0F - this.delayRandom) * 0.35F;
               var2 += this.delayRandom;
               if (this.random.nextFloat() < 0.15F) {
                  var2 += this.random.nextFloat() * 60.0F;
               }
            }
         }

         this.unsneakCountdown += var2;
      }
   }

   private boolean speedForced(C_57778754 var1) {
      return this.speedCheck.getBoolean() && var1 != null && var1.m_27258118(C_26934808.f_83121517);
   }

   private void reject(C_23708450 var1, boolean var2) {
      if (this.sneakOwned) {
         C_23708450.m_57566831(var1.m_31350030(), var2);
      }

      this.sneakOwned = false;
   }

   private boolean footprintIsAir(Minecraft var1, C_57778754 var2) {
      C_82690114 var3 = var2.m_41837471();
      double var4 = (var3.f_87518512 + var3.f_89130367) * 0.5;
      double var6 = var3.f_80314167 - 0.5;
      double var8 = (var3.f_85940458 + var3.f_24562106) * 0.5;
      double var10;
      if (this.speedForced(var2)) {
         var10 = 0.1;
      } else {
         var10 = this.edgeOffset.getDouble(0.0);
         if (this.randomize.getBoolean()) {
            this.edgeRandom = this.edgeRandom + (this.random.nextFloat() * 0.06F - this.edgeRandom) * 0.25F;
            var10 = Math.max(0.0, var10 - this.edgeRandom);
         }
      }

      float var12 = (var1.f_58088711.f_15607202.m_70603120() ? 1.0F : 0.0F) - (var1.f_58088711.f_46759128.m_70603120() ? 1.0F : 0.0F);
      float var13 = (var1.f_58088711.f_20678369.m_70603120() ? 1.0F : 0.0F) - (var1.f_58088711.f_25268871.m_70603120() ? 1.0F : 0.0F);
      float var14 = var2.f_47825615 ? var2.m_77759738() : var2.f_12506421;
      double var15 = var2.f_24826402;
      double var17 = var2.f_21201587;
      float var19 = var13 * var13 + var12 * var12;
      if (var19 >= 1.0E-4F) {
         var19 = Math.max(1.0F, C_45510667.m_51290972(var19));
         float var20 = var13 * var14 / var19;
         float var21 = var12 * var14 / var19;
         float var22 = var2.f_80130373 * (float) Math.PI / 180.0F;
         var15 += var20 * C_45510667.m_64246150(var22) - var21 * C_45510667.m_61414107(var22);
         var17 += var21 * C_45510667.m_64246150(var22) + var20 * C_45510667.m_61414107(var22);
      }

      var4 += var15;
      var8 += var17;
      int var30 = C_45510667.m_80489169(var6);
      int var31 = C_45510667.m_80489169(var4 - var10);
      int var32 = C_45510667.m_80489169(var4 + var10);
      int var23 = C_45510667.m_80489169(var8 - var10);
      int var24 = C_45510667.m_80489169(var8 + var10);

      for (int var25 = var31; var25 <= var32; var25++) {
         for (int var26 = var23; var26 <= var24; var26++) {
            if (!var1.f_26407825.m_64558657(new C_32594356(var25, var30, var26))) {
               return false;
            }
         }
      }

      return true;
   }

   private void selectForPlacement(Minecraft var1, C_57778754 var2) {
      boolean var3 = this.lastClickTick != var2.f_41909716;
      this.lastClickTick = var2.f_41909716;
      if (this.swapArmed && var3) {
         this.depletionSwap(var1, var2);
      } else {
         int var4 = this.selectSlot(var2);
         if (var4 >= 0 && var3) {
            var2.f_29439708.f_13682807 = var4;
            GameAccess.syncHeldItem(var1.f_17639899);
            this.remaining = -1;
            this.remainingSlot = -1;
         } else if (var3) {
            this.recordBeforePlace(var2);
         }
      }
   }

   private void recordBeforePlace(C_57778754 var1) {
      this.preSlot = -1;
      this.preSize = -1;
      C_88708284 var2 = var1.m_68650840();
      if (S.d("e9cOlPeyYq5sk5u71HTByW2E5VSpGy7C", 1500369381).equals(this.selectBlocks.getString()) && var2 != null && Recovered_1g.building(var2)) {
         int var3 = var1.f_29439708.f_13682807;
         if (var3 != this.remainingSlot) {
            this.remaining = var2.f_60602012;
            this.remainingSlot = var3;
         }

         this.preSlot = var3;
         this.preSize = var2.f_60602012;
      } else {
         this.remaining = -1;
         this.remainingSlot = -1;
      }
   }

   public static void afterPlacement() {
      Recovered_3y var0 = instance;
      if (var0 != null) {
         int var1 = var0.preSlot;
         int var2 = var0.preSize;
         var0.preSlot = -1;
         var0.preSize = -1;
         Minecraft var3 = Minecraft.m_20213497();
         if (var2 >= 0 && var0.remaining >= 0 && var0.on() && var3.f_28396371 != null && var3.f_70816363 == null) {
            C_57778754 var4 = var3.f_28396371;
            C_88708284 var5 = var1 >= 0 && var1 < 9 ? var4.f_29439708.f_35249023[var1] : null;
            int var6 = var5 != null && Recovered_1g.building(var5) ? var5.f_60602012 : 0;
            int var7 = var2 - var6;
            if (var7 > 0) {
               var0.remaining -= var7;
               if (var0.remaining <= 0) {
                  var0.remaining = -1;
                  var0.remainingSlot = -1;
                  var0.swapArmed = true;
                  var0.depletedTick = var4.f_41909716;
               }
            }
         }
      }
   }

   private void depletionSwap(Minecraft var1, C_57778754 var2) {
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
      int var3 = Recovered_1g.cheapestSlot(var2);
      if (var3 >= 0 && var3 != var2.f_29439708.f_13682807) {
         var2.f_29439708.f_13682807 = var3;
         GameAccess.syncHeldItem(var1.f_17639899);
      }

      this.recordBeforePlace(var2);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.END && this.on() && var3 != null && var2.f_26407825 != null && var2.f_70816363 == null) {
         if (this.swapArmed) {
            if (var3.f_41909716 > this.depletedTick) {
               this.depletionSwap(var2, var3);
            }
         } else {
            int var4 = this.selectSlot(var3);
            if (var4 < 0) {
               this.depletedTick = Integer.MIN_VALUE;
            } else if (this.depletedTick == Integer.MIN_VALUE) {
               this.depletedTick = var3.f_41909716;
            } else if (var3.f_41909716 > this.depletedTick) {
               var3.f_29439708.f_13682807 = var4;
               GameAccess.syncHeldItem(var2.f_17639899);
               this.depletedTick = Integer.MIN_VALUE;
               this.remaining = -1;
               this.remainingSlot = -1;
            }
         }
      }
   }

   private int selectSlot(C_57778754 var1) {
      if (!this.actionGate) {
         return -1;
      }

      C_88708284 var2 = var1.m_68650840();
      boolean var3 = var2 != null && var2.m_23235460() instanceof C_71827890;
      if (Recovered_1g.building(var2)) {
         this.wasHoldingBlocks = true;
         return -1;
      }

      if (S.d("QPOWoiVgSe5B2fMIjFbjPD674CBo7C87", -1136108033).equals(this.selectBlocks.getString())) {
         if (var3) {
            this.wasHoldingBlocks = true;
            return -1;
         }

         if (var2 != null) {
            this.wasHoldingBlocks = false;
            return -1;
         }

         if (!this.wasHoldingBlocks) {
            return -1;
         }
      }

      int var4 = Recovered_1g.cheapestSlot(var1);
      return var4 >= 0 && var4 != var1.f_29439708.f_13682807 ? var4 : -1;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.selectForPlacement(var1, var1.f_28396371);
      if (this.placementCooldown == 20) {
         return false;
      }

      if (this.inputGate && doubleSneak(var1)) {
         return true;
      }

      C_88708284 var2 = var1.f_28396371.m_68650840();
      if (var2 != null && var2.m_23235460() instanceof C_71827890) {
         this.placementCooldown = 20;
      }

      return false;
   }

   private static boolean doubleSneak(Minecraft var0) {
      C_57778754 var1 = var0.f_28396371;
      C_24654288 var2 = var0.f_81460813;
      boolean var3 = var0.f_58088711.f_15607202.m_70603120();
      boolean var4 = var0.f_58088711.f_46759128.m_70603120();
      if (var1 != null
         && var2 != null
         && var2.f_92820457 == C_25850426.f_13890456
         && var2.f_72698539 != C_28786548.f_59813843
         && var2.f_72698539 != C_28786548.f_49145803
         && var2.f_94083482 != null
         && var1.f_47825615
         && var3 != var4
         && !var0.f_58088711.f_20678369.m_70603120()
         && !var0.f_58088711.f_25268871.m_70603120()) {
         double var5 = Math.abs(Math.IEEEremainder(var1.f_80130373, 90.0));
         if (var5 < 20.0) {
            return false;
         } else {
            C_32594356 var7 = var2.m_76126067();
            double var8 = var2.f_94083482.f_96140729 - var1.f_78826675;
            double var10 = var2.f_94083482.f_95060918 - var1.f_31030949;
            double var12 = var2.f_94083482.f_88390642 - var1.f_97691941;
            if (!(Math.abs(var8) > 1.0) && !(Math.abs(var12) > 1.0) && !(var10 > 0.0) && !(var10 < -1.5)) {
               boolean var14 = var7.m_32364273() < var1.f_78826675
                  && var1.f_78826675 < var7.m_32364273() + 1
                  && var7.m_23514936() < var1.f_97691941
                  && var1.f_97691941 < var7.m_23514936() + 1;
               double var15 = var14 ? 0.1 : 0.3;
               double var17 = var2.f_72698539.m_25426570() == C_08529626.f_01109032
                  ? var2.f_94083482.f_88390642 - var7.m_23514936()
                  : var2.f_94083482.f_96140729 - var7.m_32364273();
               return var17 >= var15 && var17 <= 1.0 - var15;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean physicallyDown(int var0) {
      return Recovered_3o.physicallyDown(var0);
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && !var2.f_58088711.f_06955029) {
         C_88708284 var3 = var2.f_28396371.m_68650840();
         boolean var4 = this.on() && this.sneakOwned && var3 != null && var3.m_23235460() instanceof C_71827890;
         this.blocks.draw(var2, var1.resolution, this.counter.getBoolean() && var4, this.glow.getBoolean());
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.m_20213497();
      if (this.sneakOwned) {
         int var2 = var1.f_58088711.f_89071996.m_31350030();
         C_23708450.m_57566831(var2, physicallyDown(var2));
      }

      this.sneakOwned = false;
      this.unsneakCountdown = 0.0F;
      this.swapArmed = false;
      this.depletedTick = Integer.MIN_VALUE;
      this.remaining = -1;
      this.remainingSlot = -1;
   }
}
