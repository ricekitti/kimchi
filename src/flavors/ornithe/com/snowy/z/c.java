package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mods;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03839261;
import net.minecraft.unmapped.C_13709197;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_19120995;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_23969718;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36401657;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_41649100;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_66522575;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_69835601;
import net.minecraft.unmapped.C_70629407;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_73452336;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_77418302;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_36877109.C_29575995;
import org.lwjgl.input.Mouse;

public final class c {
   public static final String CAT = S.d("NORJddweVWEWCO4dSTnX3UeI7Y3Izbtq", -823690112);
   private static final double REACH = 4.5;
   private static final double[] POINTS = new double[]{0.5, 0.35, 0.65};
   private static final C_28786548[] SIDES = new C_28786548[]{C_28786548.f_85894169, C_28786548.f_69435489, C_28786548.f_22873477, C_28786548.f_13837784};
   private static c instance;
   private final Property enabled;
   private final Property fov;
   private final Property maxRotationSpeed;
   private final Property minimumFall;
   private final Property ladder;
   private final Property swapSlot;
   private final Property holdingBlocks;
   private final Property damaged;
   private final Property inAir;
   private final Property holdingRightClick;
   private final Property instantOnJump;
   private final Property simulateFuture;
   private final Property debug;
   private c.Placement target;
   private boolean clutching;
   private boolean returning;
   private boolean turnedAway;
   private static final int SNAPBACK_DELAY = 2;
   private static final int SNAPBACK_DURATION = 2;
   private int delayLeft;
   private int returnLeft;
   private int clutchPhaseLeft;
   private static final int CLUTCH_PHASE_TICKS = 10;
   private boolean placedThisTick;
   private int placed;
   private int placedTick = -1000;
   private C_32594356 lastPlaced;
   private C_32594356 lastAgainst;
   private boolean damagedInAir;
   private int knockbackTicks;
   private boolean knockbackAirborne;
   private int previousHurtTime;
   private boolean wasInAir;
   private int previousSlot = -1;
   private int useCooldown;
   private int useCooldownTick = -1;
   private boolean clutchingLastTick;
   private int tickId;
   private int lastUserRmbTick = -1000;
   private boolean returningLastTick;
   private boolean holdClicks;
   private int steerTick = -1000;
   private C_32594356 steerSpot;
   private static final int KNOCKBACK_TICKS = 30;
   private static final int AIM_OUT = 5;
   private static final int AIM_DOWN = 4;
   private static final double GRID_STEP = 0.2;
   private static final double INSET = 0.05;
   private static final double HALF_WIDTH = 0.3;
   private static final int RESCUE_TICKS = 14;
   private static final int RESCUE_BUILD_TICKS = 6;
   private static final int RESCUE_BLOCKS = 4;
   private static final int RESCUE_RANGE = 6;
   private static final double LADDER_DEPTH = 0.125;

   public c(Configuration var1) {
      Claims.register(this, 95, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.CLICKS ? c.this.clutching || c.this.returning : c.this.clutching;
         }
      });
      instance = this;

      for (String var5 : new String[]{
         S.d("JdWSL9AgdfSnJQ==", 328825449),
         S.d("FeFGhW6EONfBz+swQ8MB2EEnfxo0djNmQPbFm4J5Fyk=", -982111752),
         S.d("sCrmGOk523XXedoax+Ur57Wbg3A=", -1425819984),
         S.d("hkWUFyGcviBshbDfxuPiOz5xwvdS9kQ8FRE=", -1589410049),
         S.d("GRWt24iwQaHfvygcixo35PauvmY=", 2043661110),
         S.d("/Ulj5ysoJnugTJxmYoVkHxwmEguxMQ==", -1116653719),
         S.d("Mo+g7HzTbOyr5gBGkidm83tD7s1RjyXhVYju/A==", 1316380859),
         S.d("0cwGcy9mR5FXUAotWfziQ5ef0pE1Zp8aqfJW7gIxCECLXg==", 1738120088),
         S.d("YE4i25kksBRx5z/LKV9+JbiskIGzRGfPUoZlh/x70Iu52idjQUs=", 184227068),
         S.d("gA6vyZfK6ToaUv3gCyezkqL5nxLExQ==", 741224984),
         S.d("fnlfxvODZjHWatmzURP4HBA4IEi98l2pgC0=", -1318881159),
         S.d("vgl1p1n4wfWZRhZPExB73gyF", 73210068),
         S.d("CS8AQzzlU/hXdxU9alIV9Ld0Lue7JYBJcsHr5A==", 1938469659),
         S.d("87l6GWz9gnUM9b3HX+19E/npP7n2Bf/sy5xXgyxaJ7j7zfkkApI=", 489354621),
         S.d("EhBY2PSvTYESj7x44YW9U3Li33HDrwErTgQ=", 769308788),
         S.d("KDyW5vRCA5u8W2tnmk1cMCYqNCo=", 2029208743),
         S.d("sXyZrQMOxY7AIFnNdIb+iYQJNaP1KJO0", 2083063919),
         S.d("UlKZfgMJedBjDhnk0LVLMiTAaU/RGiS/GgzK6dtY1xoDPAjByQP+41lh", -1882444166),
         S.d("5AFtW5+SPOoynQ==", 738510763),
         S.d("e2hq97RomcdTONiFbHnZeQ==", -195866403),
         S.d("FL5TJBeon5gnowOvRLyowbt4225+93qH23tlQYqaXxseEvaiNco=", -2142367020),
         S.d("XmJmsRJGs3l7y5yufdGYNfZX4ZdDMlOYHMye8wkAMWnAvaUA", 436126346),
         S.d("z5Q1sN6z4bDMvm33/UBRI8N6xd8=", -1618681159),
         S.d("RX6ktq6VCx4MZrvDT6TEqlKDfXWn3HbtIiofFhvmbpuNoCl+fUs=", 415348591),
         S.d("C1zOrA207mPuqyjuVkUIe6ekNCS0t12U3LI=", 1768501996),
         S.d("BZNmmcpCUrcVIyfVEATuUYLJRQue6d2l9nMyeQFz1mW37g==", -2094270917),
         S.d("6QNQrDqCn0KmChzeBkS/6mJUbM4=", 1726575413),
         S.d("PcDwV40n8Yl/rQ0OBP7a8MGe8RdSPD8eHchwbr0gd+U6Xg==", 250906647),
         S.d("B0bu4GfMvvcLUWKRU9vMduFp0OjU4mEmQ/LbKXtgI7eGnmlL", 1333341215),
         S.d("1GCLAlyNjJMN7wniLs2ANwAUGkNB1sNUURgWtQht", 816121561),
         S.d("3GZizoDdp5nkJvHILETvY0NeDdLmCH/hCRTL1wT1bbhoc1hB", -343656100),
         S.d("GJJ9UY+gCYDM2CaM/mwwd20L9ZxMQ1srgQ7Labu9wTsK1gIP6B/rXcu1", 1706457894)
      }) {
         var1.getCategory(S.d("haGYvfxtrpyo721ytqnRU4z1RV4hSrN+", 1742053603)).remove(var5);
      }

      this.enabled = var1.get(
         S.d("oYXPcsJ5/ovs1i1Au27QNmbbICupdpDp", 1573006187),
         S.d("HH3yIn58qW1IcGJ0Yjo=", 1516825581),
         false,
         S.d("AJJbMC3tb9h2863rX/V6qFUlH1bDEb3zlOMOjnlHqRZazWBDfiFHqn5/gR0p9Od7f7oX6WTxYNVpxQdP5exrnMcz6Jhl8IUoj+vPXOOv", 942136725)
      );
      this.fov = var1.get(
         S.d("81imWP9P0G0Hnl356XzS7L0M1mWIsDfd", -1654812867),
         S.d("cihcEJmq", -314822429),
         360,
         S.d(
            "rf8RmKrM2IssqmSMYgOB8Elz8IjUa3cXjDidcRWmeZ6upcePraP0fKwXt1v6ehzaFGNb+Mi9aHjJmWWWYyZEylB9FdryQdDPc0ocXxw+cQCD7zWFa7d4e4KnBxhYyU4c2uReFk64nrZJDfQxdKPhhUx5HuD35iKkDyaGwYF47wbXZ/qMX8SnI+KLn2BfikXIt1UWRDG6lGNWkDZJWt56YzVHx8+xjzb1N/fpkjmxvbxi72n92IMO5xgB5uHCnCdYPeqmd+1feLA/UGuDa1IzG7W60VI56gRmBDLmrhpo",
            1641771604
         ),
         1,
         360
      );
      this.maxRotationSpeed = var1.get(
         S.d("2fb452lIoZ2wQV1Vg4A5R3hMVrFwphzq", -1357272487),
         S.d("YH/KPSRMlR3mNVWM6c1XG4Mt4o6a9Us0ImjNzB/NnEI4+RSK", -1368223354),
         180,
         S.d("k+JonkrjG1ZgSr/KJI97ll4SLchqnaJIEPeyjWF594L45feauSwhtuVmERjBNtegz/ZzY5+/gnX8uMH3fCsh5qTxWb8=", -1777916528),
         1,
         180
      );
      this.minimumFall = var1.get(
         S.d("4UILgLtxoNlip0XzeVVEiDKtgoNUCk7f", 1734679818),
         S.d("/JmhSmkUHZw8HRnrPwdTt6FTVY/Tvvlp", -856660742),
         4,
         S.d(
            "wBV6HJikBpyw6NX2g4sgZp5iHSxXdoQQrZmCtYnv3UWVcMlwCUDa0zU7jbi/cu+jYRbR2F2sDBy1tmR0jZzO53uToiJnWCUd1jU+7MXG7UgSuajm5A4q9Xt0/Il32TxXWDLdcCpls4h2dhoK",
            -1520375950
         ),
         1,
         20
      );
      this.ladder = var1.get(
         S.d("axiBFu8hTsEaIqro4CVT1r4/L8DqtZ+7", 1734854615),
         S.d("H3GGh1yZ8vCpvFwh", 744128571),
         false,
         S.d(
            "EqlIcAp81xDmxe2l5lvtFWseAlJZMI7dynWngE2eAIQVG1coFdkauuWc+aZiJkn5X3STyqF6RH/LbRarfpt1T5a5/oJ6TjAV4KvUNBsy1nORpfvY6aq8t8WhzeQyP+UTsxXo179AvrF8H8WH9m8OVmPhPbCRDAzy6F17/ZTRA2CmfZWVSo3dD2qJLRqoiWgwKv1FZNzFWCZx0OFBvh5mdqAB9GFHwGVK4B090zs74AbJ0JecppmKCmsxL3E737xTccNF9MAP+b9bg5frnrQ2Quyi+SJhNNzHGBkWpHPQ2vKihTmw8ufZKSql",
            -2076079770
         )
      );
      this.swapSlot = var1.get(
         S.d("ICMg/oDRipTtQ/TnhWYG0EzvE8xUY8cu", -615478450),
         S.d("t2Pm0J9lVpaJqk3ykqjb4Uoz", 895790113),
         true,
         S.d("VgwVm8GtXZpc6diTBZJP+PoIi4jbIJQozCgiJvsbmliqO8gCaiVzdl2VmACMapjreIVGyWoFnRl+VE0b7YqNfw82tAEniviMwyxMIZkOUoewN7MojX/P548yXvgYiQ==", 923915432)
      );
      this.holdingBlocks = var1.get(
         S.d("bdnhKMz6sjxZ4ufbHiaxCW0/kDVVqu2p", 1765254402),
         S.d("AE5j9vh3Oe1roboVKQcsyWhS4ATRKo6S+sr3TQ==", -455354488),
         true,
         S.d("7hMJ4yGS9W18pBYA6hy4qpkZgBR72SM7iapd2EojD0pkZcMEK5kgzyi0zbeP4SvEQP4QwRRzuYZB47R5RvA9JPXcmUFWdCRW387Qu1WHHFOraV4wQ7WpVUe5yig=", -1152430569)
      );
      this.damaged = var1.get(
         S.d("YvTgPr1F9qPYinR9En20C27S2j2/+nkg", -1599864114),
         S.d("VuCeaYtyE4u3p2KcegI=", 972451073),
         false,
         S.d("0t3GgqqpsQXQDq20UggL3rVKytfKrQRY7kGrkTazwkBks1yIJGL4zoo03ilLYWj4MKhxMM3V4K0=", -30637964)
      );
      this.inAir = var1.get(
         S.d("CEe/4y3ZV969CEDXkoDnLEpM0zJNUqKF", -449806068),
         S.d("kFTRoli2BnqB6mT9", 135314504),
         true,
         S.d("IXfgzE34MXK6Q9maYKJt1UZUwAS5PoamcTkVXShBMYmH7Kz2/HI7H5OoLI0=", -201759239)
      );
      this.holdingRightClick = var1.get(
         S.d("fwgbjD8+6mPdYxRbGJRc01p7K8Hpcdi0", 55043661),
         S.d("VPqmokUTF+drYnIjiaxFbTJU1KAlPWSN4arTohpKcRfyG0l2TwM=", 765916091),
         false,
         S.d("1L99Gi9NOHREKgojt7p92EXyW4iur8nyiQmqN4GAtS6OGQTO+kpylh0I9/JDtUeXctq+fP+jzvrCw1dKoVWUSw==", -163559567)
      );
      this.instantOnJump = var1.get(
         S.d("skY1j2vru46HqPNnyYZekKuGEe4ft5Pt", -117641037),
         S.d("arZcML8L6PuJh3jhsbHFE2u9QWmcruywCjtkIgd4", 876610425),
         true,
         S.d(
            "8i/1kCFEqm8T2tUr2aBZHgQV8gh8IATX1UZgEAQYdYnw72hqqzisUmRwiExBIvFcmdvibnUh/3TC1mI9qXokEqAUTrABQSKI5y4UDu9TB5n3mI3KmKyyTKRTfBGQ20hleaUSTtp8OX//z2jlvpJmNq8aPV4XP7Nvje7hs657lq6FJW22J6SfOGL/dMersVpmmp98YiDj7dIoEZG/Cpi1QngaSPugjocpufE+QxbLt8oZzcfi8W2Bnnj6jdZJNFd02Mz4scZ5O7wsCQzS8oAaINpMkAsnCGtxuHeyz0SIncjCfgF5AHHDbqbyPx0JW+BXCOMExNc2V1d/wM9+nDpTSeN/RHswVQiOSUQHFszKjI274Acaso2aaG72lCUI7rvXrNLtBSE2S6GNh8QcIEfMUuSiXZ/4PbckeSlPDNMwplpm8syIcRv5cDyJROmrGk2yBAPJNN4WfkN8qA4zn3ce2NKGFTcnXPXXzwIfng3Qq6TdvGTeFoeYTI0vQ1wjDJF6GHHsVTQMsX0vsv7V4HEiKOFbcZGKWlO6IELNdw==",
            -1149387983
         )
      );
      this.simulateFuture = var1.get(
         S.d("9/HQSHpUrwAY7AMMWnHy2Sn+0eHjZjZL", 1759764813),
         S.d("HiAyGhatclc+6L3hb9k22mlDBTq27ebURs1dRgk+vq/NDQ0+QQ9x6Wa2MN6hXyyI", -1096101822),
         true,
         S.d(
            "C7PXB95GOaUHv3wavAkpyw1Qsp3u96ZIo/hdubjfNgYU7FTd0mifhjcYvMaqHKSSRZbPIlrD8BGoR7NTkkSHZuNBfKbpy1Xiqc7JhwN9uzXp8JZYN/tnoSqKc1Vjr+Ikv5LQgFIlN9N0yYmcGIfc5VH+X10FPfg2bdtvbGKAeRIQHOfyCJfab/bsc7Mq/5+Hj/4=",
            -191988976
         )
      );
      var1.getCategory(S.d("yEcxsgvFu6KwIZrhtoKbwepTQblpXuMP", -2077484788)).remove(S.d("iDsBXjjAzOslpA==", 517986728));
      this.debug = Property.alwaysOff(S.d("Bm7kjUT43SkXtw==", -700416682));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property maxRotationSpeedProp() {
      return this.maxRotationSpeed;
   }

   public Property minimumFallProp() {
      return this.minimumFall;
   }

   public Property ladderProp() {
      return this.ladder;
   }

   public Property swapSlotProp() {
      return this.swapSlot;
   }

   public Property holdingBlocksProp() {
      return this.holdingBlocks;
   }

   public Property damagedProp() {
      return this.damaged;
   }

   public Property inAirProp() {
      return this.inAir;
   }

   public Property holdingRightClickProp() {
      return this.holdingRightClick;
   }

   public Property instantOnJumpProp() {
      return this.instantOnJump;
   }

   public Property simulateFutureProp() {
      return this.simulateFuture;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static boolean isRotating() {
      c var0 = instance;
      return var0 != null && (var0.clutching || var0.returning);
   }

   public static boolean holdsClicks() {
      c var0 = instance;
      return var0 != null && var0.holdClicks;
   }

   public static boolean blocksLeftClick() {
      c var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      return var0 != null && var0.clutching && var1.f_28396371 != null && !var1.f_28396371.f_47825615;
   }

   public static void steerPlacement(Minecraft var0) {
      c var1 = instance;
      if (var1 != null && var1.clutching && var0.f_28396371 != null) {
         c.Placement var2 = var1.target;
         if (var2 != null && var2.point != null) {
            var0.f_81460813 = new C_24654288(var2.point, var2.face, var2.against);
            var1.steerTick = var1.tickId;
            var1.steerSpot = var2.spot();
         }
      }
   }

   public static boolean forcesLook() {
      c var0 = instance;
      return var0 != null && (var0.clutching || var0.returning) && RotationManager.get().isOwner(var0);
   }

   @SubscribeEvent
   public void onClutchTickStart(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tickId++;
         this.clutchingLastTick = this.clutching;
         this.returningLastTick = this.returning;
         this.placedThisTick = false;
         this.holdClicks = this.clutching || this.returning || this.tickId - this.placedTick <= 1;
      } else if (var1.phase == TickEvent.Phase.END && this.lastUserRmbTick == this.tickId && RotationManager.get().spoofedLastPacket()) {
         Minecraft var2 = Minecraft.m_20213497();
         float var3 = var2.f_28396371 != null ? var2.f_28396371.f_80130373 : 0.0F;
         float var4 = var2.f_28396371 != null ? var2.f_28396371.f_03549461 : 0.0F;
         chat(
            String.format(
               S.d(
                  "PV6XkcXLUner97l/WAC77EeCuDILxJQQUKmCQtPUiy/T40aykR1EGc7sD4/iSundjHNT5baCqfThAz7bfOyvIV1CuBkNNIHjVepeCGWAfjn3dZJmZUmgeFrS13QCoLaRzLl1ztVyyA/zuIjJXCJQYdorMaU/YO6MKafpiFo06gOQl6yVipC0/kNpCzf2KOINHSb6cQ==",
                  624135070
               ),
               this.tickId,
               RotationManager.get().getSentYaw(),
               RotationManager.get().getSentPitch(),
               var3,
               var4
            )
         );
      }
   }

   public static void noteLagback(Object var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean() && var0 instanceof C_24866764) {
         Minecraft var2 = Minecraft.m_20213497();
         C_57778754 var3 = var2.f_28396371;
         if (var3 != null) {
            C_24866764 var4 = (C_24866764)var0;
            double var5 = var4.m_08637855() - var3.f_78826675;
            double var7 = var4.m_74552989() - var3.f_31030949;
            double var9 = var4.m_29318203() - var3.f_97691941;
            double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            double var13 = Math.sqrt(var4.m_08637855() * var4.m_08637855() + var4.m_74552989() * var4.m_74552989() + var4.m_29318203() * var4.m_29318203());
            double var15 = Math.min(var11, var13);
            if (!(var15 < 0.3)) {
               chat(
                  String.format(
                     S.d(
                        "+BhwzDGKOzZIALQpWehdfPClA1pS5C57LqMbG0s2N9qBfFS6Bom1H3SeaflNk3/X2V5f/DNdrR4R7Op574Use9jE4kRkcghJVjharWiHpaID/NLJUB8RpoNIkX11qa/evmPeLo/x8MMldGz2oQ9vcnmpbOlV8KRcE6PZrF7j6hCl3Fxa6B5mcna1Dxsi7ZkfTv02gq21jgp1zaQwTJ8R1q0YUdDpnUnZnvq0EG6H0lksf7bNlmsH/UoW",
                        1036972261
                     ),
                     var1.tickId,
                     var15,
                     var1.placedTick,
                     var1.tickId - var1.placedTick,
                     var1.clutching,
                     var1.returning,
                     var3.f_35148123,
                     var3.f_47825615
                  )
               );
            }
         }
      }
   }

   public static void noteBlockChange(Object var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null && var1.tickId - var1.placedTick <= 20) {
            if (var0 instanceof C_92666871) {
               C_92666871 var3 = (C_92666871)var0;
               var1.logBlockChange(var2, var3.m_55588133(), var3.m_57300253());
            } else if (var0 instanceof C_36877109) {
               C_36877109 var9 = (C_36877109)var0;
               C_29575995[] var4 = var9.m_20124707();
               if (var4 != null) {
                  for (C_29575995 var8 : var4) {
                     var1.logBlockChange(var2, var8.m_83138081(), var8.m_22058575());
                  }
               }
            }
         }
      }
   }

   private void logBlockChange(Minecraft var1, C_32594356 var2, C_15815210 var3) {
      C_57778754 var4 = var1.f_28396371;
      double var5 = var4.f_78826675 - (var2.m_32364273() + 0.5);
      double var7 = var4.f_31030949 - (var2.m_62825721() + 0.5);
      double var9 = var4.f_97691941 - (var2.m_23514936() + 0.5);
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      boolean var13 = var3 == null || var3.m_41958956() == C_53524147.f_11276734;
      boolean var14 = var2.equals(this.lastPlaced);
      if (var14 || var13 && var11 <= 4.0) {
         chat(
            String.format(
               S.d(
                  "U751aF1pnKX100888aKBdq8oNr636aNjvk2SogbWKTq+vOsEes99gjbQRy5SR+uNoNi1l073nk+pz8/RI2FrHPpAUCON+eUu8mMH4ZvDoWBOhl12AfETe02EGvH25mEOlfIH9f0N0OLjOEOmy9MoleR8h13lgHmLXjr3woIOPV8x40s9182q7qLwBY0=",
                  -1644638849
               ),
               this.tickId,
               var2,
               var13,
               var14,
               var11,
               this.tickId - this.placedTick
            )
         );
      }
   }

   public static void noteUserRightClick() {
      c var0 = instance;
      if (var0 != null) {
         var0.lastUserRmbTick = var0.tickId;
         if (var0.debug.getBoolean()) {
            Minecraft var1 = Minecraft.m_20213497();
            C_57778754 var2 = var1.f_28396371;
            RotationManager var3 = RotationManager.get();
            chat(
               String.format(
                  S.d(
                     "Ic8o4I+2pkcpEZXsN+w9zYzEtlKV557PNrS9JtI1sqgFYqljXCtjqEQn/dzgSpaTATtFKaEgLtkJj1YCShu+aUmniK7YRvMxEkHGlUNLoNBXQDuHaYI6//wbDH+KfovZcOh8Q6f4lmUPGc0lx9+hrfexeZp0mx1m+gqCQqlXpQK1l4Lq03gYnSGdpbA8tSDz7a6lUCJ0ZsYHxczKd+nORQk2bA7XBU7Wfr319TbaLTjxZHn33fH1hDa2BPyDiv9LuIA+9E2Hns5xV1e7HW9LfxHZWUrWAqUPOuveSFiIPziCDQ212D4vKAJlij7j1FesjSw/rEbDZxWAmZvlgC4g8gPG1IhN790uO7CRhsXLK1owfkXu",
                     -2047419695
                  ),
                  var0.tickId,
                  var0.clutching,
                  var0.returning,
                  var0.steerTick == var0.tickId,
                  describeMouseOver(),
                  var2 != null && var2.f_47825615,
                  var2 != null ? var2.f_35148123 : 0.0,
                  var1.f_58088711.f_94470987.m_70603120(),
                  var3.spoofedLastPacket(),
                  var3.getSentYaw(),
                  var3.getSentPitch(),
                  var2 != null ? var2.f_80130373 : 0.0F,
                  var2 != null ? var2.f_03549461 : 0.0F
               )
            );
         }
      }
   }

   public static void noteRightClickBlocked(String var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         chat(
            String.format(
               S.d(
                  "duXGK+8lCjRrovRHtwaVhaTWoOm3N6e1zQ6XSgUjwpMMQXBaUQeroy/DuPu1CQQ6EjlKL3XaRJM4dhpel9i3rft8QIX8mrppgcD6WlemWqhHo35ms2bnjrft1SBnlLyEdHv4YRBb0kquyaxMW6kI7FH2Zr4=",
                  1921706536
               ),
               var1.tickId,
               var0,
               var1.clutching,
               var1.returning,
               var1.target != null ? var1.target.spot() : S.d("dtUqxX++m+M=", 524263690)
            )
         );
      }
   }

   private static void log(String var0) {
      System.out.println(S.d("xDcpVZEBvDw5iUu4fIR0a3xBclmtAFeNM9+z6SN4", 1630512031) + var0);
   }

   private static void chat(String var0) {
      c var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         System.out.println(S.d("dUH0Q3yIBG1rlH7Sen1kS5bAJfxVRddV8fp+Uwfn", 1247289242) + var0);
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null) {
            var2.f_28396371.m_28323918(new C_69136080(S.d("n5j7/1349cEk0YXVp8ROtRr3GFCy+2IHqPI=", -43726483) + var0));
         }
      }
   }

   private static String describeMouseOver() {
      C_24654288 var0 = Minecraft.m_20213497().f_81460813;
      if (var0 == null) {
         return S.d("kOnU6D6wmZI=", 116601456);
      } else {
         return var0.f_92820457 != C_25850426.f_13890456 ? String.valueOf(var0.f_92820457) : var0.m_76126067() + S.d("uW8=", -1211224180) + var0.f_72698539;
      }
   }

   public static boolean placedThisTick() {
      c var0 = instance;
      return var0 != null && var0.placedThisTick;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && var2.f_26407825 != null) {
         C_57778754 var3 = var2.f_28396371;
         this.noteKnockback(var3);
         this.clutching = false;
         this.returning = false;
         if (this.enabled.getBoolean()
            && var2.f_70816363 == null
            && !Recovered_2g.isFrozen()
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !Claims.blocked(this, Claims.Resource.SLOT)
            && !Mods.on(Recovered_6.class)) {
            float var4 = RotationManager.get().getSentYaw();
            float var5 = RotationManager.get().getSentPitch();
            if (!this.canStart(var2)) {
               this.target = null;
               this.afterClutch(var2, var3);
            } else {
               c.Placement var6 = blockCount(var3) > 0 ? this.clutchAim(var2, var4, var5) : null;
               if (this.ladder.getBoolean() && ladderSlot(var3) >= 0 && !this.catchesFall(var3, var6)) {
                  c.Placement var7 = this.rescue(var2, var4, var5);
                  if (var7 != null) {
                     var6 = var7;
                  }
               }

               if (var6 == null) {
                  this.target = null;
                  this.afterClutch(var2, var3);
               } else if (!this.clutchingLastTick && this.lastUserRmbTick == this.tickId) {
                  this.target = null;
                  if (this.debug.getBoolean()) {
                     chat(
                        String.format(
                           S.d(
                              "jEchz326y9y6D/wSlrVeT/97NuW10dM6N7LCLOncI9Ml7wv4E54z6cA2lxYEKtEUvOS9RlT/UqOcNgoAbrxPujn6FzPHYizHIiGUP3fjgg8u+Yf3b1XgEv1LdjAA+ZOtS9maaL9vW4M=",
                              187304369
                           ),
                           this.tickId
                        )
                     );
                  }
               } else {
                  this.target = this.step(var2, var6, var4, var5);
                  this.clutching = true;
                  this.turnedAway = true;
                  this.delayLeft = 0;
                  this.returnLeft = 0;
                  if (!RotationManager.get().aim(this, 95, this.target.yaw, this.target.pitch, true)) {
                     this.target = null;
                     this.clutching = false;
                  } else {
                     u.ensurePlaced();
                     this.clutchPhaseLeft = 10;
                     if (!this.target.hold) {
                        if (!this.target.onIt) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "iXTOwwuzDjpxlGPkc+8oz7vBcf4FyTqAzI1/NU6wD/tEdWesQAsvB5tC72UotM2G1WM6lwZ/cqXc1fe+OqUtPawveOEpel5nF5Y/kurNGDn0qhO8q+lJtfVbax+w2PTFZZIkeI8WwEwmyw==",
                                       -1156476563
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    this.clutchingLastTick,
                                    this.returningLastTick
                                 )
                              );
                           }
                        } else if (var3.f_47825615 && var2.f_58088711.f_94470987.m_70603120()) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "CKVq4qNWnek1FJrOJa/yMU9A3mZVBRKkiwlsPBiwPsuqHvYcVnSox8Ac8c2QIdcj+Ju4SN1fsCDmrnzgKSFhsqNdWvYdSNtZoFFpt1mX2iWEx0XRSogltjjJWBSETArZDpovhDIsLsZ0Cz6XhAsAii7IWLdCUXO1qpbyabmq",
                                       -1937239065
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    var3.f_35148123
                                 )
                              );
                           }
                        } else {
                           this.place(var2, this.target);
                        }
                     }
                  }
               }
            }
         } else {
            this.target = null;
         }
      }
   }

   private void afterClutch(Minecraft var1, C_57778754 var2) {
      if (this.clutchPhaseLeft > 0) {
         this.clutchPhaseLeft--;
      }

      if (this.turnedAway) {
         this.turnedAway = false;
         this.delayLeft = 2;
         this.returnLeft = 2;
      }

      if (this.delayLeft > 0 || this.returnLeft > 0) {
         RotationManager var3 = RotationManager.get();
         if (var3.takenOver(this)) {
            this.delayLeft = 0;
            this.returnLeft = 0;
         } else if (this.instantOnJump.getBoolean()
            && var2.f_47825615
            && this.clutchPhaseLeft > 0
            && Recovered_3o.physicallyDown(var1.f_58088711.f_94470987.m_31350030())) {
            if (var3.aim(this, 10, var3.getSentYaw(), var3.getSentPitch(), true)) {
               this.returning = true;
               u.ensurePlaced();
            }

            if (this.debug.getBoolean()) {
               chat(
                  String.format(
                     S.d(
                        "JALZIHRhRR4Hua+k1Ts2TZ8QLgaizZIe/ygYkWgpeqEXIYFhSj4yHKB+xsmdx8GVPBAeEbayxOHHh1XduTzG+JpnXNno8tK7CR2GeBzpbOQ76bTiZASS4WMM2j/qnX/bIK90Ez5vU/uJUp2HGLw=",
                        1088462499
                     ),
                     this.tickId,
                     var3.getSentYaw(),
                     var3.getSentPitch(),
                     var2.f_47825615,
                     this.placedTick
                  )
               );
            }
         } else {
            float var4 = var3.getSentYaw();
            float var5 = var3.getSentPitch();
            if (this.delayLeft > 0) {
               this.delayLeft--;
               if (var3.aim(this, 10, var4, var5, true)) {
                  this.returning = true;
                  u.ensurePlaced();
               }
            } else {
               float var6 = 1.0F / this.returnLeft--;
               float var7 = var4 + (var2.f_80130373 - var4) * var6;
               float var8 = var5 + (var2.f_03549461 - var5) * var6;
               if (this.returnLeft > 0 && var3.aim(this, 10, var7, var8, true)) {
                  this.returning = true;
                  u.ensurePlaced();
               }
            }
         }
      }
   }

   private void noteKnockback(C_57778754 var1) {
      if (var1.f_51635995 > this.previousHurtTime && !Knockback.hurtByEnvironment(var1)) {
         this.knockbackTicks = 30;
         this.knockbackAirborne = false;
      } else if (this.knockbackTicks > 0) {
         this.knockbackTicks--;
         if (!var1.f_47825615) {
            this.knockbackAirborne = true;
         } else if (this.knockbackAirborne && !slidingBack(var1)) {
            this.knockbackTicks = 0;
         }
      }

      this.previousHurtTime = var1.f_51635995;
   }

   private static boolean slidingBack(C_57778754 var0) {
      double var1 = var0.f_24826402 * var0.f_24826402 + var0.f_21201587 * var0.f_21201587;
      if (var1 < 0.0025) {
         return false;
      }

      float var3 = var0.f_80130373 * (float) Math.PI / 180.0F;
      double var4 = -C_45510667.m_61414107(var3);
      double var6 = C_45510667.m_64246150(var3);
      return var0.f_24826402 * var4 + var0.f_21201587 * var6 < 0.0;
   }

   private boolean canStart(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (this.itemUseBlocked(var2)) {
         return false;
      }

      if (var2.m_26067036() || var2.m_16897760()) {
         return false;
      }

      if (this.inAir.getBoolean() && var2.f_47825615) {
         return false;
      }

      if (this.holdingRightClick.getBoolean() && !Mouse.isButtonDown(1)) {
         return false;
      }

      boolean var3 = this.knockbackTicks > 0;
      if (this.damaged.getBoolean() && !this.damagedInAir && !var3) {
         return false;
      }

      if (!this.swapSlot.getBoolean() && this.holdingBlocks.getBoolean() && !placeable(var2.m_68650840())) {
         return false;
      }

      if (blockCount(var2) > 0 || this.ladder.getBoolean() && ladderSlot(var2) >= 0) {
         if (var3) {
            return c.Prediction.of(var2).fallsFar(this.minimumFall.getInt(4));
         } else if (!(var2.f_35148123 >= 0.0) && !this.landsSoon(var1)) {
            int var4 = fallToGround(var1);
            return var4 == -1 || var4 >= this.minimumFall.getInt(4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean itemUseBlocked(C_57778754 var1) {
      if (this.useCooldownTick != var1.f_41909716) {
         this.useCooldownTick = var1.f_41909716;
         if (var1.m_14571956() || var1.m_12809585()) {
            this.useCooldown = 3;
         } else if (this.useCooldown > 0) {
            this.useCooldown--;
         }
      }

      return var1.m_14571956() || var1.m_12809585() || this.useCooldown > 0;
   }

   private static int fallToGround(Minecraft var0) {
      C_57778754 var1 = var0.f_28396371;
      int var2 = C_45510667.m_80489169(var1.f_78826675);
      int var3 = C_45510667.m_80489169(var1.f_97691941);
      int var4 = C_45510667.m_80489169(var1.f_31030949) - 1;

      for (int var5 = var4; var5 >= 0; var5--) {
         C_81592558 var6 = var0.f_26407825.m_77852500(new C_32594356(var2, var5, var3)).m_41958956();
         if (var6.m_80029306() != C_89604096.f_74758574 && !(var6 instanceof C_13709197)) {
            return var4 - var5;
         }
      }

      return -1;
   }

   private boolean landsSoon(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      double var3 = var2.f_31030949;
      double var5 = var2.f_35148123;

      for (int var7 = 1; var7 <= 8; var7++) {
         double var8 = var2.f_78826675 + var2.f_24826402 * var7;
         double var10 = var2.f_97691941 + var2.f_21201587 * var7;
         var3 += var5;
         var5 = (var5 - 0.08) * 0.98;
         C_32594356 var12 = new C_32594356(C_45510667.m_80489169(var8), C_45510667.m_80489169(var3) - 1, C_45510667.m_80489169(var10));
         if (var12.equals(this.lastPlaced) || landing(var1, var12)) {
            return true;
         }
      }

      return false;
   }

   private static boolean landing(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return var2.m_80029306() != C_89604096.f_74758574 && !(var2 instanceof C_13709197) && !var2.m_46234029(var0.f_26407825, var1);
   }

   private c.Placement clutchAim(Minecraft var1, float var2, float var3) {
      C_57778754 var4 = var1.f_28396371;
      C_94584382 var5 = new C_94584382(var4.f_78826675, var4.f_31030949, var4.f_97691941);
      C_94584382 var6 = this.simulateFuture.getBoolean() ? c.Prediction.of(var4).fallTo(var5.f_95060918) : var5;
      int var7 = C_45510667.m_80489169(var5.f_96140729);
      int var8 = C_45510667.m_80489169(var5.f_95060918);
      int var9 = C_45510667.m_80489169(var5.f_88390642);
      ArrayList var10 = new ArrayList();

      for (int var11 = var8 - 1; var11 >= Math.max(0, var8 - 4); var11--) {
         for (int var12 = var7 - 5; var12 < var7 + 5; var12++) {
            for (int var13 = var9 - 5; var13 < var9 + 5; var13++) {
               C_32594356 var14 = new C_32594356(var12, var11, var13);
               if (support(var1, var14)) {
                  double var15 = this.simulateFuture.getBoolean() ? distToBlock(var5, var14) * 0.3 + distToBlock(var6, var14) * 0.7 : distToBlock(var5, var14);
                  if (var14.equals(this.lastAgainst)) {
                     var15 *= 0.95;
                  }

                  var10.add(new Object[]{var15, var14});
               }
            }
         }
      }

      Collections.sort(var10, new Comparator<Object[]>() {
         public int compare(Object[] var1, Object[] var2x) {
            return Double.compare((Double)var1[0], (Double)var2x[0]);
         }
      });
      int var17 = biggestBlockSlot(var4);
      C_88708284 var18 = this.swapSlot.getBoolean() && var17 >= 0 ? var4.f_29439708.f_35249023[var17] : var4.m_68650840();

      for (Object[] var20 : var10) {
         C_32594356 var21 = (C_32594356)var20[1];
         c.Placement var16 = this.bestRotation(var1, var18, var21, underYou(var21, var5), var2, var3);
         if (var16 != null) {
            return var16;
         }
      }

      return null;
   }

   private c.Placement bestRotation(Minecraft var1, C_88708284 var2, C_32594356 var3, boolean var4, float var5, float var6) {
      C_57778754 var7 = var1.f_28396371;
      C_94584382 var8 = eyesSent(var7);
      boolean var9 = Math.abs(var8.f_88390642 - (var3.m_23514936() + 1)) < Math.abs(var8.f_88390642 - var3.m_23514936());
      boolean var10 = Math.abs(var8.f_96140729 - (var3.m_32364273() + 1)) < Math.abs(var8.f_96140729 - var3.m_32364273());
      double var11 = 0.020000000000000004;
      int var13 = (int)Math.round(5.0);
      ArrayList var14 = new ArrayList();
      var14.add(new float[]{0.0F, var5, var6});

      for (int var15 = 0; var15 <= var13; var15++) {
         double var16 = clamp01(var15 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);

         for (int var18 = 0; var18 <= var13; var18++) {
            double var19 = clamp01(var18 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);
            if (var4) {
               addLook(var14, var8, var3.m_32364273() + var19, var3.m_62825721() + 1 - 0.05, var3.m_23514936() + var16, var5, var6);
            }

            addLook(
               var14, var8, var3.m_32364273() + var19, var3.m_62825721() + var16, var9 ? var3.m_23514936() + 1 - 0.05 : var3.m_23514936() + 0.05, var5, var6
            );
            addLook(
               var14, var8, var10 ? var3.m_32364273() + 1 - 0.05 : var3.m_32364273() + 0.05, var3.m_62825721() + var16, var3.m_23514936() + var19, var5, var6
            );
         }
      }

      Collections.sort(var14, new Comparator<float[]>() {
         public int compare(float[] var1, float[] var2x) {
            return Float.compare(var1[0], var2x[0]);
         }
      });
      float var21 = this.fov.getInt(360);

      for (float[] var17 : var14) {
         if (AngleUtils.inFov(var21, var17[1], var17[2], var5, var6)) {
            C_24654288 var23 = trace(var1, var8, var17[1], var17[2], false);
            if (var23 != null && var23.f_92820457 == C_25850426.f_13890456 && var3.equals(var23.m_76126067())) {
               C_28786548 var24 = var23.f_72698539;
               if (var24 != C_28786548.f_49145803
                  && (var24 != C_28786548.f_59813843 || var4)
                  && var2 != null
                  && var2.m_23235460() instanceof C_71827890
                  && ((C_71827890)var2.m_23235460()).m_65420170(var1.f_26407825, var3, var24, var7, var2)) {
                  return new c.Placement(var3, var24, var23.f_94083482, var17[1], var17[2], true, false);
               }
            }
         }
      }

      return null;
   }

   private static void addLook(List<float[]> var0, C_94584382 var1, double var2, double var4, double var6, float var8, float var9) {
      double var10 = var2 - var1.f_96140729;
      double var12 = var4 - var1.f_95060918;
      double var14 = var6 - var1.f_88390642;
      float var16 = var8 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var14, var10)) - 90.0F - var8);
      float var17 = C_45510667.m_08389758((float)(-Math.toDegrees(Math.atan2(var12, Math.sqrt(var10 * var10 + var14 * var14)))), -90.0F, 90.0F);
      float var18 = Math.abs(var16 - var8) + Math.abs(var17 - var9);
      var0.add(new float[]{var18, var16, var17});
   }

   private static boolean underYou(C_32594356 var0, C_94584382 var1) {
      if (var0.m_62825721() >= C_45510667.m_80489169(var1.f_95060918)) {
         return false;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = C_45510667.m_80489169(var1.f_96140729 + (var2 % 2 == 0 ? -0.3 : 0.3));
         int var4 = C_45510667.m_80489169(var1.f_88390642 + (var2 < 2 ? -0.3 : 0.3));
         if (var0.m_32364273() == var3 && var0.m_23514936() == var4) {
            return true;
         }
      }

      return false;
   }

   private boolean catchesFall(C_57778754 var1, c.Placement var2) {
      return var2 != null && underYou(var2.spot(), new C_94584382(var1.f_78826675, var1.f_31030949, var1.f_97691941));
   }

   private static double distToBlock(C_94584382 var0, C_32594356 var1) {
      double var2 = Math.max(Math.max(var1.m_32364273() - var0.f_96140729, 0.0), var0.f_96140729 - (var1.m_32364273() + 1));
      double var4 = Math.max(Math.max(var1.m_62825721() - var0.f_95060918, 0.0), var0.f_95060918 - (var1.m_62825721() + 1));
      double var6 = Math.max(Math.max(var1.m_23514936() - var0.f_88390642, 0.0), var0.f_88390642 - (var1.m_23514936() + 1));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static double clamp01(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   private c.Placement rescue(Minecraft var1, float var2, float var3) {
      C_57778754 var4 = var1.f_28396371;
      int var5 = biggestBlockSlot(var4);
      int var6 = blockCount(var4);
      boolean var7 = var5 >= 0 && ((C_71827890)var4.f_29439708.f_35249023[var5].m_23235460()).m_96251309().m_64429939();
      List var8 = fallPath(var1, var4, 14);
      float var9 = var4.m_75246573();
      HashMap var10 = new HashMap();
      HashMap var11 = new HashMap();
      HashMap var12 = new HashMap();
      ArrayList var13 = new ArrayList();
      C_32594356 var14 = new C_32594356(var4.f_78826675, var4.f_31030949 + var9, var4.f_97691941);

      for (int var15 = -6; var15 <= 6; var15++) {
         for (int var16 = -8; var16 <= 3; var16++) {
            for (int var17 = -6; var17 <= 6; var17++) {
               C_32594356 var18 = var14.m_78204897(var15, var16, var17);
               if (support(var1, var18)) {
                  var10.put(var18, 0);
                  var11.put(var18, 0);
                  var13.add(var18);
               }
            }
         }
      }

      int var32 = Math.min(4, var6);

      for (int var33 = 1; var33 <= 6 && var33 - 1 < var8.size() && var32 > 0; var33++) {
         C_94584382 var35 = eyesAt((C_82690114)var8.get(var33 - 1), var9);
         ArrayList var37 = new ArrayList();

         for (C_32594356 var20 : var13) {
            int var21 = (Integer)var11.get(var20);
            if (var21 < var32) {
               for (C_28786548 var25 : C_28786548.values()) {
                  C_32594356 var26 = var20.m_39481470(var25);
                  if (!var10.containsKey(var26)
                     && var26.m_62825721() >= 0
                     && var26.m_62825721() <= 255
                     && open(var1, var26)
                     && !inPath(var8, var33, var26)
                     && inReach(var35, var20, var25)) {
                     var10.put(var26, var33);
                     var11.put(var26, var21 + 1);
                     var12.put(var26, var20);
                     var37.add(var26);
                  }
               }
            }
         }

         var13.addAll(var37);
      }

      ArrayList var34 = new ArrayList();
      HashSet var36 = new HashSet();

      for (int var38 = 0; var38 < var8.size(); var38++) {
         C_82690114 var40 = (C_82690114)var8.get(var38);
         if (var38 <= 0 || !(var40.f_80314167 >= ((C_82690114)var8.get(var38 - 1)).f_80314167)) {
            C_32594356 var42 = feetCell(var40);
            if (var36.add(var42) && var42.m_62825721() >= 0) {
               C_32594356 var44 = var42.m_23145905();
               if (var38 >= 1 && var10.containsKey(var44) && (Integer)var11.get(var44) > 0 && (Integer)var10.get(var44) <= var38 + 1) {
                  c.Rescue var45 = new c.Rescue();
                  var45.wall = var44;
                  var45.blocks = (Integer)var11.get(var44);
                  var45.cost = var38 + var45.blocks * 3.0 - 1.0;
                  var34.add(var45);
               }

               if (open(var1, var42)) {
                  for (C_28786548 var49 : SIDES) {
                     C_32594356 var50 = var42.m_39481470(var49);
                     C_28786548 var27 = var49.m_12506097();
                     int var28;
                     int var29;
                     if (support(var1, var50) && var1.f_26407825.m_77852500(var50).m_41958956().m_64429939()) {
                        var28 = 0;
                        var29 = 0;
                     } else {
                        if (!var7 || !var10.containsKey(var50) || (Integer)var11.get(var50) <= 0) {
                           continue;
                        }

                        var28 = (Integer)var10.get(var50);
                        var29 = (Integer)var11.get(var50);
                     }

                     int var30 = ladderTick(var8, var38, var42, var50, var27, var28, var9);
                     if (var30 >= 0) {
                        c.Rescue var31 = new c.Rescue();
                        var31.wall = var50;
                        var31.face = var27;
                        var31.ladder = true;
                        var31.blocks = var29;
                        var31.ladderTick = var30;
                        var31.cost = var38 + var29 * 3.0 + (var30 == var38 && var38 > 0 ? 2.0 : 0.0);
                        var34.add(var31);
                     }
                  }
               }
            }
         }
      }

      Collections.sort(var34, new Comparator<c.Rescue>() {
         public int compare(c.Rescue var1, c.Rescue var2x) {
            return Double.compare(var1.cost, var2x.cost);
         }
      });

      for (c.Rescue var41 : var34) {
         c.Placement var43 = this.firstClick(var1, var41, var10, var12, var2, var3);
         if (var43 != null) {
            return var43;
         }
      }

      return null;
   }

   private static int ladderTick(List<C_82690114> var0, int var1, C_32594356 var2, C_32594356 var3, C_28786548 var4, int var5, float var6) {
      for (int var7 = var5; var7 < var1; var7++) {
         if (inReach(eyesAt((C_82690114)var0.get(var7), var6), var3, var4)) {
            return var7;
         }
      }

      return var1 >= var5 && clearOfPlates((C_82690114)var0.get(var1), var2) && inReach(eyesAt((C_82690114)var0.get(var1), var6), var3, var4) ? var1 : -1;
   }

   private c.Placement firstClick(Minecraft var1, c.Rescue var2, Map<C_32594356, Integer> var3, Map<C_32594356, C_32594356> var4, float var5, float var6) {
      C_32594356 var7;
      C_28786548 var8;
      boolean var9;
      int var10;
      if (var2.blocks <= 0) {
         if (!var2.ladder) {
            return null;
         }

         var7 = var2.wall;
         var8 = var2.face;
         var9 = true;
         var10 = var2.ladderTick;
      } else {
         C_32594356 var11 = var2.wall;

         while (var4.containsKey(var11) && var3.get(var4.get(var11)) > 0) {
            var11 = (C_32594356)var4.get(var11);
         }

         var7 = (C_32594356)var4.get(var11);
         var8 = facing(var7, var11);
         if (var7 == null || var8 == null) {
            return null;
         }

         var9 = false;
         var10 = (Integer)var3.get(var11) - 1;
      }

      C_57778754 var28 = var1.f_28396371;
      c.Placement var12 = null;
      float var13 = Float.MAX_VALUE;

      for (double var17 : POINTS) {
         for (double var22 : POINTS) {
            C_94584382 var24 = facePoint(var7, var8, var17, var22);
            float[] var25 = angles(var28, var24, var5);
            if (var25 != null) {
               boolean var26 = hits(trace(var1, eyesSent(var28), var25[0], var25[1], false), var7, var8);
               if (var10 != 0 || var26) {
                  float var27 = Math.abs(C_45510667.m_83449261(var25[0] - var5)) + Math.abs(var25[1] - var6);
                  if (var27 < var13) {
                     var13 = var27;
                     var12 = new c.Placement(var7, var8, var24, var25[0], var25[1], true, var9, !var9, var10 > 0);
                  }
               }
            }
         }
      }

      if (var12 == null && var10 > 0) {
         C_94584382 var29 = facePoint(var7, var8, 0.5, 0.5);
         C_94584382 var30 = eyesSent(var28);
         double var31 = var29.f_96140729 - var30.f_96140729;
         double var18 = var29.f_95060918 - var30.f_95060918;
         double var32 = var29.f_88390642 - var30.f_88390642;
         double var33 = Math.sqrt(var31 * var31 + var32 * var32);
         float var34 = var33 < 1.0E-4 ? var5 : var5 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var32, var31)) - 90.0F - var5);
         float var35 = C_45510667.m_08389758((float)(-Math.toDegrees(Math.atan2(var18, var33))), -90.0F, 90.0F);
         var12 = new c.Placement(var7, var8, var29, var34, var35, false, var9, !var9, true);
      }

      return var12;
   }

   private static C_28786548 facing(C_32594356 var0, C_32594356 var1) {
      if (var0 != null && var1 != null) {
         for (C_28786548 var5 : C_28786548.values()) {
            if (var0.m_39481470(var5).equals(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static List<C_82690114> fallPath(Minecraft var0, C_57778754 var1, int var2) {
      ArrayList var3 = new ArrayList();
      C_82690114 var4 = var1.m_41837471();
      double var5 = var1.f_24826402;
      double var7 = var1.f_35148123;
      double var9 = var1.f_21201587;
      float var11 = var1.f_33223369;
      float var12 = var1.f_21699669;
      float var13 = var1.m_27780286() ? 0.026F : 0.02F;
      float var14 = RotationManager.get().lastMoveYaw(var1.f_80130373) * (float) Math.PI / 180.0F;
      float var15 = C_45510667.m_61414107(var14);
      float var16 = C_45510667.m_64246150(var14);

      for (int var17 = 0; var17 <= var2; var17++) {
         var3.add(var4);
         if (var17 == var2 || var4.f_80314167 < -4.0) {
            break;
         }

         float var18 = var11 * var11 + var12 * var12;
         if (var18 >= 1.0E-4F) {
            var18 = Math.max(1.0F, C_45510667.m_51290972(var18));
            float var19 = var11 * var13 / var18;
            float var20 = var12 * var13 / var18;
            var5 += var19 * var16 - var20 * var15;
            var9 += var20 * var16 + var19 * var15;
         }

         C_81592558 var32 = var0.f_26407825.m_77852500(feetCell(var4)).m_41958956();
         if (var32 == C_53524147.f_29789050 || var32 == C_53524147.f_30632547) {
            var5 = C_45510667.m_07556073(var5, -0.15, 0.15);
            var9 = C_45510667.m_07556073(var9, -0.15, 0.15);
            if (var7 < -0.15) {
               var7 = -0.15;
            }

            if (var1.m_40164672() && var7 < 0.0) {
               var7 = 0.0;
            }
         }

         List var33 = var0.f_26407825.m_96987242(var1, var4.m_92810883(var5, var7, var9));
         double var21 = var7;

         for (C_82690114 var24 : var33) {
            var21 = var24.m_08070438(var4, var21);
         }

         var4 = var4.m_64578311(0.0, var21, 0.0);
         double var34 = var5;

         for (C_82690114 var26 : var33) {
            var34 = var26.m_02398608(var4, var34);
         }

         var4 = var4.m_64578311(var34, 0.0, 0.0);
         double var35 = var9;

         for (C_82690114 var28 : var33) {
            var35 = var28.m_03668526(var4, var35);
         }

         var4 = var4.m_64578311(0.0, 0.0, var35);
         if (var7 < 0.0 && var21 != var7) {
            var3.add(var4);
            break;
         }

         if (var34 != var5) {
            var5 = 0.0;
         }

         if (var35 != var9) {
            var9 = 0.0;
         }

         var7 = (var7 - 0.08) * 0.98F;
         var5 *= 0.91;
         var9 *= 0.91;
      }

      return var3;
   }

   private static C_32594356 feetCell(C_82690114 var0) {
      return new C_32594356(
         C_45510667.m_80489169((var0.f_87518512 + var0.f_89130367) / 2.0),
         C_45510667.m_80489169(var0.f_80314167),
         C_45510667.m_80489169((var0.f_85940458 + var0.f_24562106) / 2.0)
      );
   }

   private static C_94584382 eyesAt(C_82690114 var0, float var1) {
      return new C_94584382((var0.f_87518512 + var0.f_89130367) / 2.0, var0.f_80314167 + var1, (var0.f_85940458 + var0.f_24562106) / 2.0);
   }

   private static boolean inReach(C_94584382 var0, C_32594356 var1, C_28786548 var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).m_07468360(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean inPath(List<C_82690114> var0, int var1, C_32594356 var2) {
      C_82690114 var3 = cellBox(var2);

      for (int var4 = 0; var4 < var1 && var4 < var0.size(); var4++) {
         if (((C_82690114)var0.get(var4)).m_39770760(var3)) {
            return true;
         }
      }

      return false;
   }

   private static C_82690114 cellBox(C_32594356 var0) {
      return new C_82690114(var0, var0.m_78204897(1, 1, 1));
   }

   private static boolean clearOfPlates(C_82690114 var0, C_32594356 var1) {
      for (C_28786548 var5 : SIDES) {
         double var6 = var1.m_32364273();
         double var8 = var1.m_23514936();
         double var10 = var6 + 1.0;
         double var12 = var8 + 1.0;
         switch (var5) {
            case f_85894169:
               var12 = var8 + 0.125;
               break;
            case f_69435489:
               var8 = var12 - 0.125;
               break;
            case f_22873477:
               var10 = var6 + 0.125;
               break;
            default:
               var6 = var10 - 0.125;
         }

         if (var0.m_39770760(new C_82690114(var6, var1.m_62825721(), var8, var10, var1.m_62825721() + 1.0, var12))) {
            return false;
         }
      }

      return true;
   }

   private static C_94584382 eyesSent(C_57778754 var0) {
      return var0.m_53162711(1.0F);
   }

   private c.Placement step(Minecraft var1, c.Placement var2, float var3, float var4) {
      float var5 = C_45510667.m_83449261(var2.yaw - var3);
      float var6 = var2.pitch - var4;
      float var7 = Math.abs(var5) < 0.1F ? var3 : var3 + var5;
      float var8 = Math.abs(var6) < 0.1F ? var4 : var2.pitch;
      float var9 = Math.abs(var5) + Math.abs(var6);
      float var10 = this.maxRotationSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.2F);
      if (var9 > var10 && var10 > 0.0F) {
         float var11 = var10 / var9;
         var7 = var3 + var5 * var11;
         var8 = var4 + var6 * var11;
      }

      float var16 = var1.f_58088711.f_92231362;
      var7 = AngleUtils.quantize(var7, var3, var16, true);
      var8 = AngleUtils.clampPitch(AngleUtils.quantize(var8, var4, var16, false));
      C_24654288 var12 = trace(var1, eyesSent(var1.f_28396371), var7, var8, false);
      boolean var13 = hits(var12, var2.against, var2.face);
      return new c.Placement(var2.against, var2.face, var13 ? var12.f_94083482 : var2.point, var7, var8, var13, var2.isLadder, var2.chain, var2.hold);
   }

   public static void beforeMovementPacket() {
      c var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var1.f_28396371 != null && var1.f_26407825 != null) {
         var0.afterMove(var1);
      }
   }

   public static void afterMovementPacket() {
   }

   private void afterMove(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (var2.f_51635995 > 0 && !var2.f_47825615 && !Knockback.hurtByEnvironment(var2)) {
         this.damagedInAir = true;
      }

      if (var2.f_47825615) {
         if (this.wasInAir) {
            this.placed = 0;
            this.damagedInAir = false;
            this.clutching = false;
         }

         this.wasInAir = false;
      } else {
         this.wasInAir = true;
      }

      if (!this.clutching && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
         this.previousSlot = -1;
      }
   }

   private void place(Minecraft var1, c.Placement var2) {
      C_57778754 var3 = var1.f_28396371;
      if (var2 != null && this.enabled.getBoolean() && RotationManager.get().isOwner(this)) {
         if (this.itemUseBlocked(var3)) {
            this.clutching = false;
         } else {
            C_32594356 var4 = var2.spot();
            if (open(var1, var4)
               && (var2.isLadder || var2.chain || !inOrAboveYou(var3, var4))
               && (!var2.chain || !var3.m_41837471().m_39770760(cellBox(var4)))
               && support(var1, var2.against)
               && var2.onIt) {
               if (var2.isLadder ? this.equip(var1, true, true) : blockCount(var3) > 0 && this.equip(var1, false, var2.chain)) {
                  C_94584382 var5 = var2.point;
                  boolean var6 = var1.f_58088711.f_16700522.m_70603120()
                     || GameAccess.hittingBlock(var1.f_17639899)
                     || GameAccess.blockDamage(var1.f_17639899) > 0.0F;
                  stopMining(var1);
                  if (!var6) {
                     u.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
                     boolean var7 = var1.f_17639899.m_10759796(var3, var1.f_26407825, var3.m_68650840(), var2.against, var2.face, var5);
                     if (var7) {
                        var3.m_68509015();
                        this.placed++;
                        this.placedThisTick = true;
                        this.placedTick = this.tickId;
                        this.lastPlaced = var4;
                        this.lastAgainst = var2.against;
                        PlaceWatch.placed(S.d("jDHVIqljjYapo0D03iw7bWCA4cyCCDVBM0Y=", -1688228220), var4);
                        Recovered_35.notePlacedBlock();
                     }

                     if (this.debug.getBoolean()) {
                        float var8 = RotationManager.get().getSentYaw();
                        float var9 = RotationManager.get().getSentPitch();
                        C_24654288 var10 = trace(var1, var3.m_53162711(1.0F), var8, var9, true);
                        String var11 = var10 != null && var10.f_92820457 == C_25850426.f_13890456
                           ? var10.m_76126067() + S.d("n1k=", 368249646) + var10.f_72698539
                           : S.d("b2AZahpJFow=", 479712399);
                        chat(
                           String.format(
                              S.d(
                                 "tdnvnm1ZHripllNEzlq161FbZjnanU+heJUXjBEQw9x3nuFlDh7jP0MA+tEKAnSaHiCc7QSbsToqxXPdOBG1dAhoks4usZ6kYXSgZ1xo/DLHIrBqal8jx6okTJumrS9waimsStKW4/ks7wUWTBgwM/mXXcpBQQpxJzq+cwJIqWWlxD8ULB/hr5SR5byvexx7eJMq/6E1B4tmOlSA9iE6EaE8kXwy+koDaO6gUOF/BqONxKhGyX7KD2gOw37Cq3wRf7hZ5E6iJVEJR/698WLkaQSaM/wDUWcVD2WwiOxRWMAyU3W7rP2CIhoq",
                                 -1409936510
                              ),
                              this.tickId,
                              var4,
                              var2.face,
                              var7,
                              var2.yaw,
                              var2.pitch,
                              var8,
                              var9,
                              var11,
                              this.clutchingLastTick,
                              var3.f_47825615,
                              var3.f_35148123,
                              var1.f_58088711.f_94470987.m_70603120()
                           )
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static void stopMining(Minecraft var0) {
      C_23708450.m_57566831(var0.f_58088711.f_16700522.m_31350030(), false);
      if (GameAccess.hittingBlock(var0.f_17639899)) {
         var0.f_17639899.m_43278352();
      }

      GameAccess.setBlockDamage(var0.f_17639899, 0.0F);
      GameAccess.setHitDelay(var0.f_17639899, 0);
   }

   private boolean equip(Minecraft var1, boolean var2, boolean var3) {
      C_57778754 var4 = var1.f_28396371;
      int var5 = var2 ? ladderSlot(var4) : biggestBlockSlot(var4);
      if (var5 < 0) {
         return false;
      }

      if (this.previousSlot == -1) {
         this.previousSlot = var4.f_29439708.f_13682807;
      }

      if (var3 || this.swapSlot.getBoolean()) {
         setSlot(var1, var5);
      }

      C_88708284 var6 = var4.m_68650840();
      return var2 ? isLadder(var6) : buildingBlock(var6);
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.f_28396371.f_29439708.f_13682807 != var1) {
         var0.f_28396371.f_29439708.f_13682807 = var1;
         GameAccess.syncHeldItem(var0.f_17639899);
      }
   }

   private static boolean inOrAboveYou(C_57778754 var0, C_32594356 var1) {
      C_82690114 var2 = var0.m_41837471();
      return var1.m_62825721() >= C_45510667.m_80489169(var2.f_80314167) ? true : var2.m_39770760(new C_82690114(var1, var1.m_78204897(1, 1, 1)));
   }

   private static boolean open(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return !(var2 instanceof C_13709197) && (var2.m_80029306() == C_89604096.f_74758574 || var2.m_46234029(var0.f_26407825, var1));
   }

   private static boolean support(Minecraft var0, C_32594356 var1) {
      C_81592558 var2 = var0.f_26407825.m_77852500(var1).m_41958956();
      return var2.m_80029306() != C_89604096.f_74758574 && !var2.m_46234029(var0.f_26407825, var1) && !(var2 instanceof C_13709197) && !interactive(var2);
   }

   private static boolean interactive(C_81592558 var0) {
      return var0 instanceof C_73452336
         || var0 instanceof C_70629407
         || var0 instanceof C_75957563
         || var0 instanceof C_23969718
         || var0 instanceof C_69835601
         || var0 instanceof C_19120995
         || var0 instanceof C_66522575
         || var0 instanceof C_03839261
         || var0 instanceof C_41649100;
   }

   private static C_94584382 facePoint(C_32594356 var0, C_28786548 var1, double var2, double var4) {
      double var6 = var0.m_32364273() + 0.5 + var1.m_48689500() * 0.5;
      double var8 = var0.m_62825721() + 0.5 + var1.m_29389506() * 0.5;
      double var10 = var0.m_23514936() + 0.5 + var1.m_22521050() * 0.5;
      switch (var1) {
         case f_22873477:
         case f_13837784:
            var8 = var0.m_62825721() + var2;
            var10 = var0.m_23514936() + var4;
            break;
         case f_59813843:
         case f_49145803:
            var6 = var0.m_32364273() + var2;
            var10 = var0.m_23514936() + var4;
            break;
         default:
            var6 = var0.m_32364273() + var2;
            var8 = var0.m_62825721() + var4;
      }

      return new C_94584382(var6, var8, var10);
   }

   private static float[] angles(C_57778754 var0, C_94584382 var1, float var2) {
      C_94584382 var3 = eyesSent(var0);
      double var4 = var1.f_96140729 - var3.f_96140729;
      double var6 = var1.f_95060918 - var3.f_95060918;
      double var8 = var1.f_88390642 - var3.f_88390642;
      if (var4 * var4 + var6 * var6 + var8 * var8 > 20.25) {
         return null;
      }

      double var10 = var4 * var4 + var8 * var8;
      float var12 = var10 < 1.0E-8 ? var2 : var2 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F - var2);
      float var13 = C_45510667.m_08389758((float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var10)))), -90.0F, 90.0F);
      return new float[]{var12, var13};
   }

   private static C_24654288 trace(Minecraft var0, C_94584382 var1, float var2, float var3, boolean var4) {
      float var5 = C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -C_45510667.m_64246150(-var3 * (float) (Math.PI / 180.0));
      float var8 = C_45510667.m_61414107(-var3 * (float) (Math.PI / 180.0));
      C_94584382 var9 = var1.m_88858529(var6 * var7 * 4.5, var8 * 4.5, var5 * var7 * 4.5);
      return var0.f_26407825.m_39818017(var1, var9, false, var4, false);
   }

   private static boolean hits(C_24654288 var0, C_32594356 var1, C_28786548 var2) {
      return var0 != null && var0.f_92820457 == C_25850426.f_13890456 && var1.equals(var0.m_76126067()) && var0.f_72698539 == var2;
   }

   private static boolean placeable(C_88708284 var0) {
      return isLadder(var0) || buildingBlock(var0);
   }

   private static int blockCount(C_57778754 var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (buildingBlock(var3)) {
            var1 += var3.f_60602012;
         }
      }

      return var1;
   }

   private static int biggestBlockSlot(C_57778754 var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (buildingBlock(var3) && (var1 < 0 || var3.f_60602012 > var0.f_29439708.f_35249023[var1].f_60602012)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static int ladderSlot(C_57778754 var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.f_35249023[var2];
         if (isLadder(var3) && (var1 < 0 || var3.f_60602012 > var0.f_29439708.f_35249023[var1].f_60602012)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(C_88708284 var0) {
      return var0 != null
         && var0.f_60602012 > 0
         && var0.m_23235460() instanceof C_71827890
         && ((C_71827890)var0.m_23235460()).m_96251309() == C_53524147.f_29789050;
   }

   private static boolean buildingBlock(C_88708284 var0) {
      if (var0 != null && var0.f_60602012 > 0 && var0.m_23235460() instanceof C_71827890) {
         C_81592558 var1 = ((C_71827890)var0.m_23235460()).m_96251309();
         return var1.m_76696200()
            && var1.m_80029306().m_16301600()
            && !(var1 instanceof C_36401657)
            && !(var1 instanceof C_77418302)
            && !(var1 instanceof C_73452336)
            && !(var1 instanceof C_70629407);
      } else {
         return false;
      }
   }

   private static final class Placement {
      final C_32594356 against;
      final C_28786548 face;
      final C_94584382 point;
      final float yaw;
      final float pitch;
      final boolean onIt;
      final boolean isLadder;
      final boolean chain;
      final boolean hold;

      Placement(C_32594356 var1, C_28786548 var2, C_94584382 var3, float var4, float var5, boolean var6, boolean var7) {
         this(var1, var2, var3, var4, var5, var6, var7, false, false);
      }

      Placement(C_32594356 var1, C_28786548 var2, C_94584382 var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9) {
         this.against = var1;
         this.face = var2;
         this.point = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.onIt = var6;
         this.isLadder = var7;
         this.chain = var8;
         this.hold = var9;
      }

      C_32594356 spot() {
         return this.against.m_39481470(this.face);
      }
   }

   private static final class Prediction {
      private C_82690114 box;
      private double motionX;
      private double motionY;
      private double motionZ;
      private boolean onGround;

      static c.Prediction of(C_57778754 var0) {
         c.Prediction var1 = new c.Prediction();
         var1.box = var0.m_41837471();
         var1.motionX = var0.f_24826402;
         var1.motionY = var0.f_35148123;
         var1.motionZ = var0.f_21201587;
         var1.onGround = var0.f_47825615;
         return var1;
      }

      boolean fallsFar(double var1) {
         double var3 = this.box.f_80314167;
         boolean var5 = !this.onGround;

         for (int var6 = 0; var6 < 60; var6++) {
            this.tick();
            if (this.onGround) {
               if (var5 || Math.abs(this.motionX) + Math.abs(this.motionZ) < 0.003) {
                  return false;
               }
            } else {
               var5 = true;
               if (var3 - this.box.f_80314167 > var1 || this.box.f_80314167 < 0.0) {
                  return true;
               }
            }
         }

         return false;
      }

      C_94584382 fallTo(double var1) {
         for (int var3 = 0; var3 < 20; var3++) {
            this.tick();
            if (this.box.f_80314167 < var1 - 2.0 || this.onGround) {
               break;
            }
         }

         return new C_94584382((this.box.f_87518512 + this.box.f_89130367) / 2.0, this.box.f_80314167, (this.box.f_85940458 + this.box.f_24562106) / 2.0);
      }

      private void tick() {
         double var1 = this.onGround ? 0.546 : 0.91;
         this.motionY -= 0.08;
         double var3 = this.motionX;
         double var5 = this.motionY;
         double var7 = this.motionZ;
         List var9 = Minecraft.m_20213497().f_26407825.m_96987242(Minecraft.m_20213497().f_28396371, this.box.m_92810883(var3, var5, var7));

         for (C_82690114 var11 : var9) {
            var5 = var11.m_08070438(this.box, var5);
         }

         this.box = this.box.m_64578311(0.0, var5, 0.0);

         for (C_82690114 var14 : var9) {
            var3 = var14.m_02398608(this.box, var3);
         }

         this.box = this.box.m_64578311(var3, 0.0, 0.0);

         for (C_82690114 var15 : var9) {
            var7 = var15.m_03668526(this.box, var7);
         }

         this.box = this.box.m_64578311(0.0, 0.0, var7);
         this.onGround = this.motionY != var5 && this.motionY < 0.0;
         if (this.motionX != var3) {
            this.motionX = 0.0;
         }

         if (this.motionY != var5) {
            this.motionY = 0.0;
         }

         if (this.motionZ != var7) {
            this.motionZ = 0.0;
         }

         this.motionY *= 0.98F;
         this.motionX *= var1;
         this.motionZ *= var1;
      }
   }

   private static final class Rescue {
      C_32594356 wall;
      C_28786548 face;
      boolean ladder;
      int blocks;
      int ladderTick;
      double cost;

      private Rescue() {
      }
   }
}
