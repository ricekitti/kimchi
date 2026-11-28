package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Weapons;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_53672520;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.input.Mouse;

public final class Recovered_44 extends Mod {
   private final Property holdDelay;
   private final Property hoverDelay;
   private final Property sneaking;
   private final Property notWithBlocks;
   private final Property notWhenTargeting;
   private final Property useWeapon;
   private final Property useTools;
   private final Property useBlocks;
   private final Property useOthers;
   private final Property[] kinds;
   private static final Object[][] KINDS = new Object[][]{
      {S.d("nQdZBFSpdPA=", -1499391604), C_53524147.f_43394770},
      {S.d("VUunV78SK7I=", 855926744), C_53524147.f_06064716},
      {S.d("cbT+7a69BWM=", 596666350), C_53524147.f_61414588, C_53524147.f_23521663},
      {S.d("NTACB+67PZ4=", 798844352), C_53524147.f_63873065, C_53524147.f_20454299, C_53524147.f_50366577},
      {S.d("uqQLV1CNdXRqrpvubpwNb48i", 950889408), C_53524147.f_97447241},
      {S.d("Od6Ac5OfMHyjfODYABce2Q==", 375637368), C_53524147.f_17954586},
      {S.d("bdM1TTAo9PPDOQ==", -1951126898), C_53524147.f_75048302, C_53524147.f_21511884, C_53524147.f_11500421, C_53524147.f_18762983},
      {S.d("oRC8S0Be4FO8o++vlSU=", 45507032), C_53524147.f_29789050}
   };
   private final Property switchBack;
   private int previousSlot;
   private int toolSlot;
   private long heldSince;
   private C_32594356 hovered;
   private long hoveredSince;

   public Recovered_44(Configuration var1) {
      super(
         var1,
         S.d("FDTlSTnNenSqMr7Lck06vdoi", 891730900),
         S.d("j24MjMERM1HWNnKG", -1657234023),
         S.d(
            "3tbV6LI/SXyLf7PPPfw+9BuidzMKzogzgz3SKlotciu5INRICnlaWuoj+yVLkToLsOUbeyXWEtb4zt4wdRjTMBtWL+YnzJhzRb18dOIDOEHaC1djBIZtSocNVBPSbXTP87OBNA==",
            466518998
         )
      );
      this.kinds = new Property[KINDS.length];
      this.previousSlot = -1;
      this.toolSlot = -1;
      this.holdDelay = this.num(
         S.d("XB2UQidyIRqptinN", -1443611291),
         S.d("ks2XB24mclD/MZJQlAHrWaR6h7w=", 1034329894),
         0,
         0,
         1000,
         S.d("I+/r/w==", 1000658582),
         S.d("v7feQ3UsP4wzlzSIo46ETUKikSSRTjKpVOD9HrK6/JBKxTk9TjE/KQWcdatrPRAhZmQ2VqkZzPiKDO4phX4AKIaRoXZWdoaVYU1uf1p+ST4hyE26gTQilmYZ", -1245175283)
      );
      this.hoverDelay = this.num(
         S.d("iUQIwPyaCfarowDm", -806138602),
         S.d("MNjZoaXIToVDEZpSmFaH82zczGyl0g==", -267002220),
         0,
         0,
         1000,
         S.d("wLxIfA==", 724377191),
         S.d("SmBp3KHq2N82llHxKDt2+QpZySqlVJWs5A0q0WRz1pLPobqY31OisAX+/NFNYcIUprTE1UUgWTMtfvOBIg88BcF9ywIDgBX1xo/R0MgwPPCicdNplYCVx1eEk3w=", 2071105576)
      );
      this.sneaking = this.bool(
         S.d("aW98eMzdPHau5ovoyNQnVefVTYs=", 937709972),
         S.d("IutAxq13W6/RvrLq56lyCjGpBlPahJXwEnUWkniAnb3YImWmnLo=", 1379467652),
         false,
         S.d("nZLuqAXh2/4zyt9Wa7CgmHDLXC5gIdQtycmC+9ch++ZPiOAiMmDETA==", 209987559)
      );
      this.notWithBlocks = this.bool(
         S.d("SDH6dvTwySKQCf05o9tS6kAXc2E=", 946527798),
         S.d("oqah/kvTUTWx4s7mQyE54QByBaTRISoZHEC9UMxCsDPkSLfA", -1322206704),
         false,
         S.d("b5OykfmfsE3pKemrG4VHkDl0qB7uh6d6Kgty3yQRiKwWv4J7MARF9EohCHI3HulHBck=", 1080014395)
      );
      this.notWhenTargeting = this.bool(
         S.d("k/nB5oWFOM+J1NnLP0Ulan/hwac=", -805439066),
         S.d("oRq1sebjRHPH5tKC9xQq2JzqPm59Dbb0whNLK3ypQwtUxge2", 1256042886),
         false,
         S.d("8Egt22l5XgAE+l/wzsNyXjnC0QUNJ3UTp2xFsLWht+D41AQARuqo3/dCGsWZ5Naiw8kI7TtMdgKXucc1wNyp9oLyx/8=", 575296810)
      );
      this.useWeapon = this.bool(
         S.d("a9XwaViuWXX17LyP0Ew7ASRj28pcbTa2RlDA0NIlQqXb3A==", -1068869010),
         S.d("pQPq540oEaJxbpU1", 2054163693),
         true,
         S.d("+ns+37l7cZEIrpGatP+tdyiUCn+tzuFvhQxs4WYrmK7i//wSm82tHKaxsUeLuxzCVXcMy8nd/TqNSw0UfwuSFU0VNqMmH9ZsQ29JBPDO1R1+b18U08V1/nA/2vNCsgv+U+s=", -494792359)
      );
      this.useTools = this.bool(
         S.d("5dcxqsCTThjOQUoa7eUmrZ7b9rrjqLOs2mAhbX8lAIfhzg==", 2068722066),
         S.d("KREonjs8pcDWhA==", -175703784),
         true,
         S.d("PrvVgTGR0PIs+Osr+tdatuLIM+Ww++R3IE5N9oj+GKgLxz3FxIGnus3CUs86TpIHYqqq0TgS6wFfQY9jc/fat9Iil3GBz/iSVzJQ6co0iPBp5OjbdLLJH0CFH3A=", -1807361793)
      );
      this.useBlocks = this.bool(
         S.d("sF86uwhaen0OjU6x5tMq2XLyR+r57WFEvqTwF2DlYefFsg==", 472369880),
         S.d("w8MN0VFGk1TEMXVL", 476210418),
         true,
         S.d("HHieQew0mHdNLygcBCF1QDAe8X4uvEYpqHDk+sZMM8zXN1SCXyAie7BU//Pd1SErAfIlQ3LUTEk=", 171954574)
      );
      this.useOthers = this.bool(
         S.d("+FByXtvDSTVhUVwCfbh2A+kYig5RSK/QRgVCB2xINRVG9Q==", -1254338911),
         S.d("RD48ki4PqHTsnFZa", 1194565703),
         true,
         S.d(
            "JOsLbZQjzbQl04uZHzRsqPcPRgnwxWGzfVisqclQRvERlA1slLvMuYNPl5FNPXEJgOg3KlczuVIuz/MzIZpwv8vSXjBD36Fa9NlddzX+3SX5FqB1ELP0CUbhKekuk9CqAW/ajENxW5fm8TTR75J5w1aqD83Amifs",
            -1712399093
         )
      );
      var1.getCategory(this.cat).remove(S.d("A0WwNRJVcSQ7p4cz", -863847472));

      for (int var2 = 0; var2 < KINDS.length; var2++) {
         String var3 = (String)KINDS[var2][0];
         this.kinds[var2] = this.bool(
            S.d("h+Sg3Ksun5lGbf3x", -178583587),
            var3,
            false,
            S.d("g0zdnfNimk3jgdj/bvgdM3IW", -514672773)
               + var3.toLowerCase(Locale.ROOT)
               + S.d("UIpIOB81PYvYG+goIY6eXmKOA5yVIn2xaNwXZEuKR/qPRvakDQuE0nHOC5H+yQ==", -2010144994)
         );
      }

      this.switchBack = this.bool(
         S.d("dd7JgxclsUA=", -391512543),
         S.d("8NrbavQmTUF8kadR+HTT1Kjo5hb8tQ==", 938094594),
         true,
         S.d("YKN4U5YvT59t5vVLshssIWd/sX5gvKUluQ06zAUuZODog4v40vvdpf3Et8Fs61q0nvo2l7Jg9XkCaw1WERyXS6wF2eQ7xA==", -883819639)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && this.on()) {
         C_57778754 var3 = var2.f_28396371;
         if (var3 != null
            && var2.f_26407825 != null
            && var2.f_70816363 == null
            && var2.f_92501186
            && var3.f_77844715.f_90521408
            && !Claims.blocked(this, Claims.Resource.SLOT)) {
            long var4 = System.currentTimeMillis();
            boolean var6 = Mouse.isButtonDown(0) || var2.f_58088711.f_16700522.m_70603120();
            this.heldSince = var6 ? (this.heldSince == 0L ? var4 : this.heldSince) : 0L;
            C_24654288 var7 = var2.f_81460813;
            C_32594356 var8 = var7 != null && var7.f_92820457 == C_25850426.f_13890456 ? var7.m_76126067() : null;
            if (var8 == null || !var8.equals(this.hovered)) {
               this.hovered = var8;
               this.hoveredSince = var4;
            }

            if (this.toolSlot >= 0 && var3.f_29439708.f_13682807 != this.toolSlot) {
               this.previousSlot = var3.f_29439708.f_13682807;
               this.toolSlot = -1;
            }

            if (var8 != null
               && var6
               && !var3.m_14571956()
               && (!this.sneaking.getBoolean() || var3.m_40164672())
               && var4 - this.heldSince >= this.holdDelay.getInt(0)
               && var4 - this.hoveredSince >= this.hoverDelay.getInt(0)
               && (!this.notWhenTargeting.getBoolean() || !Recovered_22.hasTarget())) {
               int var9 = this.previousSlot >= 0 ? this.previousSlot : var3.f_29439708.f_13682807;
               C_88708284 var10 = var3.f_29439708.f_35249023[var9];
               if (this.notWithBlocks.getBoolean() && var10 != null && var10.m_23235460() instanceof C_71827890) {
                  this.restore(var2);
               } else if (!this.allowsHeld(var10)) {
                  this.restore(var2);
               } else {
                  C_81592558 var11 = var2.f_26407825.m_77852500(var8).m_41958956();
                  if (var11.m_80029306() != C_89604096.f_74758574 && !(var11.m_01230849(var2.f_26407825, var8) < 0.0F)) {
                     if (!this.listed(var11)) {
                        this.restore(var2);
                     } else {
                        int var12 = bestSlot(var3, var11, var9);
                        if (var12 >= 0) {
                           if (var12 != var3.f_29439708.f_13682807) {
                              if (this.previousSlot < 0) {
                                 this.previousSlot = var3.f_29439708.f_13682807;
                              }

                              setSlot(var2, var12);
                           }

                           this.toolSlot = var12;
                        }
                     }
                  }
               }
            } else {
               this.restore(var2);
            }
         } else {
            this.restore(var2);
         }
      }
   }

   private boolean allowsHeld(C_88708284 var1) {
      if (var1 == null) {
         return this.useOthers.getBoolean();
      }

      C_98888256 var2 = var1.m_23235460();
      if (!(var2 instanceof C_64104387) && (!Weapons.isWeapon(var1) || var2 instanceof C_53672520)) {
         if (var2 instanceof C_53672520) {
            return this.useTools.getBoolean();
         } else {
            return var2 instanceof C_71827890 ? this.useBlocks.getBoolean() : this.useOthers.getBoolean();
         }
      } else {
         return this.useWeapon.getBoolean();
      }
   }

   private boolean listed(C_81592558 var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < KINDS.length; var3++) {
         if (this.kinds[var3].getBoolean()) {
            var2 = true;

            for (int var4 = 1; var4 < KINDS[var3].length; var4++) {
               if (KINDS[var3][var4] == var1) {
                  return true;
               }
            }
         }
      }

      return !var2;
   }

   private static int bestSlot(C_57778754 var0, C_81592558 var1, int var2) {
      float var3 = speed(var0.f_29439708.f_35249023[var2], var1);
      boolean var4 = harvests(var0.f_29439708.f_35249023[var2], var1);
      int var5 = var2;

      for (int var6 = 0; var6 < 9; var6++) {
         C_88708284 var7 = var0.f_29439708.f_35249023[var6];
         float var8 = speed(var7, var1);
         boolean var9 = harvests(var7, var1);
         if (var9 && !var4 || var9 == var4 && var8 > var3 + 0.01F) {
            var5 = var6;
            var3 = var8;
            var4 = var9;
         }
      }

      return var5;
   }

   private static float speed(C_88708284 var0, C_81592558 var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = var0.m_37796960(var1);
      if (var2 > 1.0F) {
         int var3 = C_47465897.m_17657909(C_24720596.f_44471445.f_24269289, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private static boolean harvests(C_88708284 var0, C_81592558 var1) {
      return var1.m_80029306().m_84337147() || var0 != null && var0.m_23136780(var1);
   }

   private void restore(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.f_28396371 != null && this.switchBack.getBoolean()) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.toolSlot = -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.f_28396371.f_29439708.f_13682807 != var1) {
         var0.f_28396371.f_29439708.f_13682807 = var1;
         GameAccess.syncHeldItem(var0.f_17639899);
      }
   }

   @Override
   protected void onDisable() {
      this.restore(Minecraft.m_20213497());
      this.heldSince = 0L;
      this.hovered = null;
   }
}
