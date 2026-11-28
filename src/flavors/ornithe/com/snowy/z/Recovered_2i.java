package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_17309128;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_80147496;
import net.minecraft.unmapped.C_85721786;
import net.minecraft.unmapped.C_85740840;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_2i {
   public static final String CAT = S.d("zWm93im8xCOXVa0nAPuoQ8yj", 502064708);
   private static Recovered_2i instance;
   private final Property enabled;
   private final Property speed;
   private final Property closeWhenDone;
   private final Property scrollWheel;
   private final Property depositKey;
   private final Property stealKey;
   private final Property blocks;
   private final Property fireballs;
   private final Property swords;
   private final Property emeralds;
   private final Property diamonds;
   private final Property iron;
   private final Property gold;
   private final Property other;
   private final Property depositAllKey;
   private final Property allWithShift;
   private Recovered_2i.Transfer transfer;
   private C_04419417 chest;
   private long nextClickAt;

   public Recovered_2i(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("bv189syQOriBqr3gKuOB3swL", -957477003),
         S.d("P9zccq7j9QyfhSaqloQ=", -1640161409),
         false,
         S.d(
            "fKpiR+7CXXafZbuUkqkDhV1QesvRioBaRMeuuQOdBpzBlmsKSMd8tdzekJxy/hwGiaifIXl6f6jV+5XOIcsMPMTEdZswjCztq/X1jEikoYmD227spiOPlzqSgvf0l/R3ZWDFrx5ezPvzthie2JFwUA==",
            -2121074428
         )
      );
      this.speed = var1.get(
         S.d("67lrrw4Jv78D27JnQ/lvVVWk", -1217857518),
         S.d("U8smITmSLGLlKA==", 800064685),
         100,
         S.d("aodzWQRMG5W7WTWp+QBsZZcnZp15Rk5h5J6jJbq+hLEiZmaYUot8uE4QIkbgxpXD8aU=", -175485806),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("Eh+a8XmdYyC+lviDoevMCYSM", -797538304),
         S.d("EZVeqgKGEp7WTu0QQHopW8o2hA3j4V4C5PEsGQUv", -1067516428),
         false,
         S.d("ga/aBENbAZaUOElODaasAnyywWMVRdBB1Bx3eClRTQpV8aogis2BhsE9RxIFiT7ynKHO1FlU", -621402388)
      );
      this.scrollWheel = var1.get(
         S.d("2aJigXMovfA5LxZgPWHonE01", 1677133322),
         S.d("QLHraKYI6KWUIjK81H0ekiXP8DRmbaZ3", -650778545),
         true,
         S.d("UQxEK+m4AN/rR062iTfFA5UtyI850a0tbtPeNr/fD32QOAwwwow0qyzwSXOTjvtzut1BvN+b9iBunoLiNcyIUq4tgI3FX8So+firQBw7", 1141031532)
      );
      this.depositKey = var1.get(
         S.d("lMvX51z805jXcASewzdKLNe5", -1297661662),
         S.d("cBsbzgl+Zvuwz9D/DD4mR4oyf5enhQ==", -1895254910),
         0,
         S.d("ykqrAqey8zyoJ2PD0Yg8MCavhn8F3GvAI9mdEy8EnHlKjaMBFjAutpf3AoYR2Lex5gIWlQ==", 1937849947)
      );
      this.stealKey = var1.get(
         S.d("B7MIWsQJNxyPBNvDS415778R", 1677574083),
         S.d("Qjx7i/FeZPEDLNnrrFsGqWPY", -1662790136),
         0,
         S.d("XSXKqnDVQv5pTJmjNk9l3+GSLYZ19ic0U4/xAcHDVxR6zs2vRgHLdSSZihvDRBxSkbPPIFis", -1341068710)
      );
      this.blocks = var1.get(
         S.d("2DQF7rab2PZvKBM897MxC5SI", -470097363), S.d("kVVyRl2oioi71sWG", -862965287), true, S.d("nkR44olRb2sibXdUzRfSmByCk+7QeDjXsbg=", 385870948)
      );
      this.fireballs = var1.get(
         S.d("G8qKVxhb03NxHJqoJbRtXFaZ", 1153332390),
         S.d("8ilaJ83PPyWGjkSs+e9otUhG", -1742287017),
         true,
         S.d("+KZKZNMGWeG9GKqvLADm6z37y3uQ0SgI4zce5XYX4Dw=", -1237675464)
      );
      this.swords = var1.get(
         S.d("zt5W2tzWYOUJ13LylPYTWOn4", -359212149),
         S.d("1RlivlOiB+fv0E05", -201717911),
         true,
         S.d("A0PvXmwT72qCB8FnAXiZ5WklcjwdyfFFkr1dIbTiFhTvFfL1K5k/SK3vlhy17ufKntfuiB0aQfyLHq9iihxLiZQmGmY=", -1291407596)
      );
      this.emeralds = var1.get(
         S.d("FRSVCPvpgkAbSeB2yBdc0rIe", -2038808219),
         S.d("ylFneaZQOU79jgJOuZsKtg==", 259054631),
         true,
         S.d("27t6QWKeCmAeIli2DfBVAzGB0Ws5UzyH/y32WD9w", 1768225026)
      );
      this.diamonds = var1.get(
         S.d("kmEjo4S273932NVYEGp0RVPh", -982916947),
         S.d("RJBpEyeyJjjyF5CF8PggQw==", -1516834439),
         true,
         S.d("DdbkjkwuTAMTENrsbcn1zcJIyw38DHx4fWE56/KS", -634756806)
      );
      this.iron = var1.get(
         S.d("xGybqda70D7M+QevkFNiAT4Z", 339984613), S.d("l3LAwS+4B64=", -1416944611), true, S.d("V0XCkqmQak7y16HLJnEBg8ryzo8L7A==", 155428337)
      );
      this.gold = var1.get(
         S.d("IcQzkdfXmN4VpKEKRr3vcbtB", 1477016930), S.d("eYP25L3vzQw=", 1292184974), true, S.d("i957x9TesREi8J7LyzRDuv6tBD57rA==", 1460390647)
      );
      this.other = var1.get(
         S.d("cacZK2fAzwckw5poFyx0Sclx", -1397793599),
         S.d("jOAMORpYX+Y53g==", -1670522786),
         true,
         S.d("ROlroH3050SkX+mbUC0dmFaB1JknBhSSUjp83Q0t6C4LBlZyTekyNcG52f4=", -1305311821)
      );
      this.depositAllKey = var1.get(
         S.d("ysuZS5yiGnG3+9A6AZfj7bJc", -755592313),
         S.d("vl49TA6Ynp67lotX2Hjiyh5DOdEvsX/ymrn6aDcH", 332313774),
         0,
         S.d("s9sg2MdS1gw9h3p0RDwgqdUKCGBcRJ83gGke7xSd3tLphwy4qZ7/nZzGEwgyOFgQKuUxPippgShFYtEFRJhP585pr1EPxIwOmCOacA==", 784592)
      );
      this.allWithShift = var1.get(
         S.d("/1l1TC4f0INd/AcCvk+QWpV/", 1369704633),
         S.d("YmsiHqaVxdUgpVlW9zefuMAg2gYhXbies7CU6Q==", -42823112),
         true,
         S.d("veNPPtxHEK3qVvN6kzgUPVAbsqWAOPeH0zFr2fZEsY2RRen1TE9GKntct1u+4trNg31km9u1uXxANCYHv+Mc8dvYwoRCbC1ak4YOBHlcnjDV5OvnECo=", -93772579)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property scrollWheelProp() {
      return this.scrollWheel;
   }

   public Property depositKeyProp() {
      return this.depositKey;
   }

   public Property stealKeyProp() {
      return this.stealKey;
   }

   public Property depositAllKeyProp() {
      return this.depositAllKey;
   }

   public Property allWithShiftProp() {
      return this.allWithShift;
   }

   public Property blocksProp() {
      return this.blocks;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property swordsProp() {
      return this.swords;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property ironProp() {
      return this.iron;
   }

   public Property goldProp() {
      return this.gold;
   }

   public Property otherProp() {
      return this.other;
   }

   public static void onScroll(int var0) {
      Recovered_2i var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.scrollWheel.getBoolean() && var0 != 0) {
         var1.begin(var0 > 0 ? Recovered_2i.Transfer.DEPOSIT : Recovered_2i.Transfer.STEAL);
      }
   }

   public static void onKey(int var0) {
      Recovered_2i var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0) {
         if (var0 == var1.depositAllKey.getInt()) {
            var1.begin(Recovered_2i.Transfer.DEPOSIT_ALL);
         } else if (var0 == var1.depositKey.getInt()) {
            var1.begin(Recovered_2i.Transfer.DEPOSIT);
         } else if (var0 == var1.stealKey.getInt()) {
            var1.begin(Recovered_2i.Transfer.STEAL);
         }
      }
   }

   private void begin(Recovered_2i.Transfer var1) {
      if (lootChestOpen()) {
         if (this.allWithShift.getBoolean() && C_85740840.m_31868779()) {
            var1 = var1 == Recovered_2i.Transfer.DEPOSIT
               ? Recovered_2i.Transfer.DEPOSIT_ALL
               : (var1 == Recovered_2i.Transfer.STEAL ? Recovered_2i.Transfer.STEAL_ALL : var1);
         }

         Minecraft var2 = Minecraft.m_20213497();
         this.transfer = var1;
         this.chest = (C_04419417)var2.f_28396371.f_25936683;
         this.nextClickAt = 0L;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && this.transfer != null) {
         if (this.enabled.getBoolean() && lootChestOpen() && var2.f_28396371.f_25936683 == this.chest) {
            long var3 = System.currentTimeMillis();
            if (var3 >= this.nextClickAt) {
               int var5 = this.slotToMove(this.chest, this.transfer);
               if (var5 >= 0) {
                  var2.f_17639899.m_01117962(this.chest.f_66294390, var5, 0, 1, var2.f_28396371);
                  this.nextClickAt = var3 + Math.max(0, this.speed.getInt(100));
               } else {
                  boolean var6 = this.closeWhenDone.getBoolean() && this.done(this.chest, this.transfer);
                  this.reset();
                  if (var6) {
                     var2.f_28396371.m_13107648();
                  }
               }
            }
         } else {
            this.reset();
         }
      }
   }

   private void reset() {
      this.transfer = null;
      this.chest = null;
      this.nextClickAt = 0L;
   }

   private boolean done(C_04419417 var1, Recovered_2i.Transfer var2) {
      int var3 = var1.m_95200425().m_54518913();
      int var4 = steals(var2) ? 0 : var3;
      int var5 = steals(var2) ? var3 : var1.f_84566804.size();

      for (int var6 = var4; var6 < var5; var6++) {
         C_12356698 var7 = var1.m_89372629(var6);
         if (var7 != null && var7.m_66326040() && this.chosen(var7.m_96527510(), var2)) {
            return false;
         }
      }

      return true;
   }

   private int slotToMove(final C_04419417 var1, Recovered_2i.Transfer var2) {
      C_43616774 var3 = var1.m_95200425();
      int var4 = var3.m_54518913();
      int var5 = steals(var2) ? 0 : var4;
      int var6 = steals(var2) ? var4 : var1.f_84566804.size();
      ArrayList var7 = new ArrayList();

      for (int var8 = var5; var8 < var6; var8++) {
         C_12356698 var9 = var1.m_89372629(var8);
         if (var9 != null && var9.m_66326040()) {
            C_88708284 var10 = var9.m_96527510();
            if (this.chosen(var10, var2) && (!steals(var2) || fitsInInventory(var10)) && (steals(var2) || fitsIn(var3, var10))) {
               var7.add(var8);
            }
         }
      }

      Collections.sort(var7, new Comparator<Integer>() {
         public int compare(Integer var1x, Integer var2x) {
            int var3x = Recovered_2i.priority(var1.m_89372629(var1x).m_96527510());
            int var4x = Recovered_2i.priority(var1.m_89372629(var2x).m_96527510());
            return var3x != var4x ? Integer.compare(var3x, var4x) : Integer.compare(var1x, var2x);
         }
      });
      return var7.isEmpty() ? -1 : (Integer)var7.get(0);
   }

   private static boolean steals(Recovered_2i.Transfer var0) {
      return var0 == Recovered_2i.Transfer.STEAL || var0 == Recovered_2i.Transfer.STEAL_ALL;
   }

   private boolean chosen(C_88708284 var1, Recovered_2i.Transfer var2) {
      if (var1 == null || kept(var1)) {
         return false;
      }

      if (var2 != Recovered_2i.Transfer.DEPOSIT_ALL && var2 != Recovered_2i.Transfer.STEAL_ALL) {
         C_98888256 var3 = var1.m_23235460();
         if (var3 == C_97448347.f_23360342) {
            return this.emeralds.getBoolean();
         } else if (var3 == C_97448347.f_74174800) {
            return this.diamonds.getBoolean();
         } else if (var3 == C_97448347.f_38743102) {
            return this.gold.getBoolean();
         } else if (var3 == C_97448347.f_80605201) {
            return this.iron.getBoolean();
         } else if (var3 == C_97448347.f_46810376) {
            return this.fireballs.getBoolean();
         } else if (var3 instanceof C_64104387) {
            return this.swords.getBoolean();
         } else {
            return var3 instanceof C_71827890 ? this.blocks.getBoolean() : this.other.getBoolean();
         }
      } else {
         return true;
      }
   }

   private static boolean kept(C_88708284 var0) {
      C_98888256 var1 = var0.m_23235460();
      return var1 == C_97448347.f_47519497
         || var1 == C_97448347.f_32542592
         || var1 instanceof C_17309128
         || var1 instanceof C_50456764
         || var1 instanceof C_85721786;
   }

   private static int priority(C_88708284 var0) {
      if (var0 == null) {
         return 6;
      } else {
         C_98888256 var1 = var0.m_23235460();
         if (var1 == C_97448347.f_23360342) {
            return 0;
         } else if (var1 == C_97448347.f_74174800) {
            return 1;
         } else if (var1 == C_97448347.f_38743102) {
            return 3;
         } else if (var1 == C_97448347.f_80605201) {
            return 4;
         } else {
            return var1 instanceof C_71827890 ? 5 : 2;
         }
      }
   }

   private static boolean fitsInInventory(C_88708284 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371.f_29439708.m_22795495() != -1) {
         return true;
      }

      for (C_88708284 var5 : var1.f_28396371.f_29439708.f_35249023) {
         if (sameKind(var5, var0) && var5.f_60602012 < var5.m_02549920()) {
            return true;
         }
      }

      return false;
   }

   private static boolean fitsIn(C_43616774 var0, C_88708284 var1) {
      for (int var2 = 0; var2 < var0.m_54518913(); var2++) {
         C_88708284 var3 = var0.m_87969967(var2);
         if (var3 == null || sameKind(var3, var1) && var3.f_60602012 < var3.m_02549920()) {
            return true;
         }
      }

      return false;
   }

   private static boolean sameKind(C_88708284 var0, C_88708284 var1) {
      return var0 != null && var1 != null && var0.m_23235460() == var1.m_23235460()
         ? (!var0.m_80047640() || var0.m_21098843() == var1.m_21098843()) && C_88708284.m_25487894(var0, var1)
         : false;
   }

   private static boolean lootChestOpen() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_28396371 != null
         && var0.f_26407825 != null
         && Recovered_8.ownBedAlive() != null
         && var0.f_70816363 instanceof C_80147496
         && var0.f_28396371.f_25936683 instanceof C_04419417) {
         C_43616774 var1 = ((C_04419417)var0.f_28396371.f_25936683).m_95200425();
         if (var1 != null && var1.m_48744697()) {
            String var2 = var1.m_33641726() == null ? "" : var1.m_33641726().m_30058393();
            return var2 == null || var2.trim().isEmpty();
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private enum Transfer {
      DEPOSIT,
      STEAL,
      DEPOSIT_ALL,
      STEAL_ALL;
   }
}
