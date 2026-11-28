package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.CombatTrace;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;

public final class k extends Mod {
   public static final String PAUSE = S.d("y/5yF3LWpEFfzg==", 888448923);
   public static final String ADAPTIVE = S.d("TQPtCSPJCuV7VPxmRXtu7A==", -165087872);
   public static final String MID_TRADE = S.d("kUI/fR8zbcYwjC3mkBarN4sG", 1571422082);
   public static final String CRITICALS = S.d("VbTq8pdVAlqcILE0wF17MGit", 1272814623);
   private static final double TARGET_RANGE = 6.0;
   private static final int LONG_AGO = 1001;
   private static final int SWING_HALF = 3;
   private final Property mode;
   private final Property pauseDuration;
   private final Property waitForDamage;
   private final Property tradesDelay;
   private final Property useServerTime;
   private final Property fakeSwing;
   private final Property critsAllowReduce;
   private final Property requireDamage;
   private final Property cancelRate;
   private final Property cancelRateAir;
   private final Property requireSprint;
   private final Property requireWeapon;
   private final Property critsThrough;
   private final Property damaged;
   private final Property shadowTrace;
   private final Property maxSelectDelay;
   private final Property maxHoldDuration;
   private final Property tradeWindow;
   private final m rhythm = new m();
   private final l midTrade = new l();
   private m.Decision lastRhythm;
   private l.Decision lastMid;
   private boolean sprintBefore;
   private int lastDecisionTick = -1;
   private int clientTick;
   private World rhythmWorld;
   private boolean knockedBack;
   private int knockbackTicksLeft;
   private static final int KNOCKBACK_TICKS = 5;
   private int seenPushes = Knockback.hitPushes();
   private final Random random = new Random();
   private boolean decided;
   private boolean cancelThisTick;
   private int unhurtTicks;
   private int sinceHit = 1001;
   private int targetId = Integer.MIN_VALUE;
   private int openingClicks;
   private boolean newHurt;
   private boolean attacked;
   private boolean traceFailed;
   private final int[] clickTicks = new int[21];
   private int clickCount;
   private boolean clickedThisTick;

   public k(Configuration var1) {
      super(
         var1,
         S.d("+/YZ+fe/t3YCBo8peLRQu92KFyE=", -574927753),
         S.d("puxd58kraoGldkBI", 2076831534),
         S.d(
            "ah0dhlk/IXoI8XGoii/+8mMiLbOI+mnaJn4PsnY1wQVM0nwIzMXphFzqNLE6Wb0/Ggf2Py1T6hfZNBo3cpixm9YcREimEcqv6efZeASQYnPLIbEEpEnSmtSsD8jtEsDY4gmeGmBdOOsRQvcjBiM=",
            -1916905715
         )
      );

      for (String var5 : new String[]{
         S.d("6K90zND5g60Oyg==", 748759240),
         S.d("9x+5NkHRNDV9StCWED1t1RNGtuOXEyPS0iF+8OvdC2+uV3gr", 876161874),
         S.d("rZ6Op8RRiTXFCKFvhX+/FozIZBj43Id1", -1135222253),
         S.d("imHMCe0Wf4GKJzkt/7rxLQL+4yX7N+xS", 1029401745)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      double var8 = tickValue(var1, this.cat, S.d("DaHF0RserngL6qDNvFERQ4oRjCIDlC1XZpWGBA==", -615253351), 10.0);
      double var9 = tickValue(var1, this.cat, S.d("8WMiRM3PxFp5sHA7jDHg545L3YR6xlE1", -1604132088), 5.0);
      Property var6 = var1.getCategory(this.cat).get(S.d("18bc91BUXpk=", -1568291266));
      if (var6 != null && S.d("oNDfM/78kwRnepwW", 1105042440).equals(var6.getString())) {
         var6.set(S.d("nNoHFExlSHecow==", -1028506138));
      }

      this.mode = this.mode(
         S.d("/cAjuXwuXjs=", -467266384),
         S.d("L3lVMoAxxmg=", -906915819),
         S.d("UaxixKbEm9/niA==", -2055709174),
         new String[]{
            S.d("j3kMXuDs0KXReg==", -1745969401),
            S.d("ZjP+EB+pXu2KWzOZ6wthaA==", 501394766),
            S.d("VDQTTXwxuZxdlc0fwTkooa01", -128136941),
            S.d("c1oXJgHzOPPcQoVsyH5R60hK", -372274793)
         },
         S.d(
            "bgaCc1SC8tNOhyME2wwLWUBTgxsKYfJEiFOlcudDK5pAscIDiNwpS5ARMnyyGjzxLmTr+btRep8hIPj8U0L48CDGjG//AOM7TILq+Jord/Yr5qClzy1WZOZs7CpdBQIqVR+WzfIp4eaNy4w7HHsMd+aJgzjTGyPfGp2akGM9PwPB8rJEfiiUDINMav6mMxc9G0R819Tj6ws72GY26V/Sb4mbkF51dF/x/zmoIhe5W0wPHWxk08zem57XeLF+McvS+aRrtyaLTEFAg1q6zLh/mRcg5lXyxX+BWjETWfAczFq9ZfkJ58cN1/u0+rg634etIBGmL2wqeUskcjmMWN8UJVv/UPN2aHQeZ9Bf4O4O9ZmXYz+A7rwLgTFJK2yFrz1sfnDpwWfipsjW8m1ekfrAwlyUXbA17BJdL18Rb3CzxTr1gbs4v2T6Yzzof/+UgkVf0Pna7utrHSzXidqpl53qCTWl7mwACBwKjUsc926jWJbNW7P6DJefJD4jYACgmOZ45ppiMMyN4Oa+iz0AZ/aw3Ld0BivzBrAqITByyF64lxKer7qEqolaDHymbgPwYzyimd0JmYuEPgta4PLVSc3hqcPgY1vZA+PHdvQfz09MkRl+373GU2Me+iVp4DBxxr5q3Dva+1x2iplDwL6ntIwA1uOTjQ9Z1GFP7sqRDSMA84rUySyYSqfcZ2OVzmKIoXT4PvEFE8TF2PQPOuesiPn5v7d1qqwCrj2gfMNH05kRW6bH/edaIfUq+NCp6h5RAlZIADJBnJwp9VsCXVmW87+j/7BeLTP22YzQ64sW0BG/b1N9AHcTugsViOpGdlfaZV1vOaOaI5oC0+GDQVyeYcATLcGFBFwFytGaeLK1d0Ol8tF8SLBek811ZcSLCfkjYGqWe9iVbOaCnXXuzQfmvU8OP7rZyVMREGfQZ+NT6VVPIiEHSnlVBm7gHgBxUx31GFbQflHSkhc35pSUXmQL0Av9Z3AadpKA1n9Ab6QhPVmg316fD1PILuNMpg==",
            1369889113
         )
      );
      this.pauseDuration = this.num(
         S.d("YPVAtY56uSQ=", -1743302571),
         S.d("W6hRH7w7A6ne1M4pk+sdkGEzSdaXVbFWLy621w==", 461537792),
         400,
         0,
         500,
         S.d("GCXzjWML", -212325321),
         S.d(
            "rZnzeEBRZp2CpPRtGxktWBjbJm21hhWpPEJmO+46gJngIb1Ktcf3T4r6yuuDRZT69rSpyqw6wf5M3Z4DJaO7FViO/EGCZLYOxsiHAEM4L+P1napDgcl1oglNZF67gKujUs0=", -1686104423
         )
      );
      this.waitForDamage = this.dec(
         S.d("uvQ3N7uceyI=", 973825644),
         S.d("Y1uyP6Lm4d+X9UXwug4h1CATFXdQfekIrrZi/0oO", -1619938206),
         0.0,
         0.0,
         5.0,
         S.d("fYdFzubNvz4GPEc23x4=", -47431581),
         S.d(
            "7G6AgTRFMV6/RsBAQNiQ4o/dpV8h7ExRDmaUOHOndJHn+peTeZwkjwUaInYQQSmgtGfqhvioeh/9Vda1Z0m6f6wXRIMUDelIRnoygHhGYsJnzuX07FO051e1pv2vW5GWRH1sOA==",
            -111579275
         )
      );
      this.tradesDelay = this.num(
         S.d("KDwkZXBlnfU=", -1002122123),
         S.d("Hxr6kuBjZbqqRwcmZKeCMCwXqNfJre6+", 516540210),
         50,
         0,
         250,
         S.d("U+ZD9FUO", 267970083),
         S.d(
            "EJTuXlcfOQZL+cFgDwYeSj6HdT+br1iA3i/4cDaLEhDWCLxHvBmqNBYkNIcj1sP5C55Kqj53g+rDeAYQR29fE2WooMzQCaV0xuHklBeDBNcm4tmS45YwwPeB3g3/IMLB52j5AuAfQOM=",
            -1060282016
         )
      );
      if (var8 >= 0.0) {
         this.pauseDuration.set((int)Math.round(var8 * 50.0));
      }

      if (var9 >= 0.0) {
         this.tradesDelay.set((int)Math.round(var9 * 50.0));
      }

      this.useServerTime = this.bool(
         S.d("3lsBTNGwuuI=", -739008822),
         S.d("nC+TokQhGo9GO6Den3RqI0U1XKKudSDqv66B+RNW", 116271827),
         false,
         S.d("NaVdAIoFL2n0PBB+V4ceUxe6xBXXkQTDLgCnwkgyY3jZW/hY1OyVRgFWzve1dqXhtKJ0nujN11hdBgyu91pbWxUJ2mhAG+45gkL9cLixr1DjAbP8tVAwnU+d", -2029714952)
      );
      this.fakeSwing = this.bool(
         S.d("7d8buHd2Cc0=", -2114695771),
         S.d("+/poopd9VCHYWms1NtP9wdnHgI0=", -1168245559),
         true,
         S.d("pXRGBx6h2TSqP/c9EgFRvJStJW/K0CnOtcxeWF4nYv0SXrymCwL6G/Oxe4n+e4Gpj+0lW2NEr4YPWRqSN4WE4smg", -532463553)
      );
      this.critsAllowReduce = this.bool(
         S.d("NuZiMbuseP8=", -976722437),
         S.d("/GKNlAR+rE7wCKMSKO31mZSiFgiyHJrHdc8who/RPNorjuywxSeHlXK4104=", 1290229183),
         false,
         S.d("HjystBySzuyMElk4R662m9QUHP2lwBXNVGNktRqxaN+zcsC/+8vKPJQOcbyPqA==", -1661230958)
      );
      this.requireDamage = this.bool(
         S.d("J4M6ZGIWBNk=", -1661599869),
         S.d("OdiOzFzR/qCoi4RAEtd27VbkoAsN5oczbwQIsw==", 761915717),
         false,
         S.d("hnmTtxf5jVjPY8it/dqQ/FsNos5GfxOVk6ZgrjBaIMnv/dq/vjv1Z41hFyvuwcsgqh9yk5qKgdgMvJRHRjhXGaXJQJM28B4vKR05yoEE2rUUDA==", -911988506)
      );
      this.cancelRate = this.num(
         S.d("l0dt8PMKsMyaChRBb8BkAvn0ZWT6sQ==", 680998671),
         S.d("3amJhms0y0RFuCQagJtldaiWvPL+GA==", 1928532333),
         100,
         0,
         100,
         S.d("gHs=", -1241706095),
         S.d("m25u2nogQiQrtCFoPZLkxMgSO52H/zXHicURVsmsGpY3Te10gCmE1PNQaraaqfPiZPdkYA7R+4+N9Zpbwik=", 2028443373)
      );
      this.cancelRateAir = this.num(
         S.d("Egozueg++tPB+jeGVm9KiR4e1dC5rg==", -1044814796),
         S.d("v4rJzlThtw31oJ8ucrtrlJRWyxuczFTGgx2GE3wA", 516509826),
         0,
         0,
         100,
         S.d("paY=", 1639854880),
         S.d("FeLZPKd7N+omeh5mSoqfuiKG/Hb7bEaf1qA5Alj1ztrxFwbybBYJh6siMUz3OwP+cjpyoTVON4WVbkdhXeCkPe7xSIOSyRM+", -409076661)
      );
      this.requireSprint = this.bool(
         S.d("QsfZaVnqVcOSI7FdO5o23fEgLHI=", 1729150855),
         S.d("PAMpGpawjokKI+ra8eSrUzrPmFV+h8mCndIMMQ==", -125901515),
         false,
         S.d("Trwbsr+w4EVEuHRolG/Uud1xGLStBhlyXDHAr5j6asQiaaje8v0u+vclH3A=", -1424610596)
      );
      this.requireWeapon = this.bool(
         S.d("FozwZb1djIEBb6yPrj8mt+RQKb8=", -1327113354),
         S.d("vmRjvaOGv/12Sn860gc8CAOCg0rL5UDGbURNBw==", 331257058),
         false,
         S.d("gu3+rwWQ5hH+nbBXenMJbw8vUZHammg7eW+J56SKSfkLP/g3yCfdPM/6RujH7UABt3PrbtmREShWybkimDvE00dbZGvghJtbTGUC/g==", 1881108822)
      );
      this.damaged = this.bool(
         S.d("7+A12WKwO2p2/8gnu8qc3uSiqg4=", -283306304),
         S.d("F4DeAiKJajQIWVtcSY8=", -40749193),
         false,
         S.d("hiPEYRljqYxfKTu7sZI0oLsGMA9VCAaGG8t7K/KcQTzVWCr+/Sx+h6otBMaIjrYEtKR5+w==", -5739144)
      );
      var1.getCategory(this.cat).remove(S.d("Qr8oN9+vVTuCVfeF4x8i+9yw", 2034040520));
      var1.getCategory(this.cat).remove(S.d("LwYac3NrK8bO8qmRnfRlN3yO+i4=", 803582070));
      var1.getCategory(this.cat).remove(S.d("6RqQz4jKuhgQqQ==", -1193311302));
      this.critsThrough = this.bool(
         S.d("AHLsLGEYrOc=", -1888836331),
         S.d("EWCeXq8yOx2LmdD77smrzYWqefC0mfBLq4A=", 973383031),
         true,
         S.d(
            "hFFhtJnrsuCskuAuSFS583u07eH19jHvw22nSg+GUW8Fsp1pjgKNjuh8ZwQEwbCCxj+Z7hwfs/08IGbC6yL86Qs6NpOYCbavss1I2P+uVJSgt+uBPjSJEPaLEgCRvn8vBYMea3SHox+7LPZ3KBPkGFSPe9IiAT6Y+QdGMyDofjm88REcxfxawo70kxlk77JcIxmB+MBQdjd2+TEM3T6oVAJNlhi62YmoY00/QTPxoRkEmQ9BRkwashCYVFM=",
            -1034867135
         )
      );
      this.maxSelectDelay = this.num(
         S.d("6WawoDymt2k=", -102286042),
         S.d("lpfoTyYGt8DnN7sPXeDYj4D0RzJY4HEF6+uMACIAmFk=", -1937207383),
         100,
         0,
         100,
         S.d("66i411Yz", 1193483400),
         S.d(
            "y4My5X6FXi2uBARymHv/PQ/mW3w6ivWCUqAE0m4nLL+R7rbRvBY3Y1Fs1KDFadC4lqIxNXb8zGL5vHVJlP+Qvwb8rotim1VUz+xM07wvM8dxEnXBJDgUA3hZfbQij1vDc3men3ZXgL1SaD2IdrVlw0riT4tWCqFgop+VZv9P9r1buH9GsDxkiDdQmME74PoU7EifTKF/b+UZoZb8vfHOOeqdltf0UUcW6hE0k4L6KuhxWfpGrmoXts9LyFSSxpBNsN2oxrW8tjmYkP/751mFHAok9J31ax5982xW1eYwjThUFZIUkvoM4p8V",
            482725405
         )
      );
      this.tradeWindow = this.num(
         S.d("7uDmab7krjI=", -2054455187),
         S.d("23GrhErpSb2EAYUWVVEArOVgzk7oA5Jq", -1925516538),
         2000,
         500,
         5000,
         S.d("7D/KBIum", -1866159407),
         S.d(
            "gKkpXWMHJCOmuUOpi0+wHXLsYCg7Fiq32KTqgmZONrrrYA4i26sJHf8g3mLwuv96m83YnHkcpe6bY1VOeoZXTqx8+jaf/tjkg21xZWJ5xh0PiR9NbBKSTsT+Prnp3bV5qgCENcsyy5+WpG2+zirgz89A1Tni3QpikIFG2V9NM20=",
            -182423773
         )
      );
      this.shownWhen(this.maxSelectDelay, this.whenMode(this.mode, S.d("tct+IIVkT1V0GftYC61a+dAC", -1101712988)));
      this.shownWhen(this.tradeWindow, this.whenMode(this.mode, S.d("PqgHfJNq1fVsE7rqQhPGW3Ff", -2113546008)));
      this.shadowTrace = this.bool(
         S.d("551qdE2M3A+pYg==", 1505700490),
         S.d("0RbL98ZRqPXJaxZVNxAn6q5OaPPL4PNH", -1092887246),
         false,
         S.d(
            "Gp0FwnXaQPx9i0r1tMnoi0Vg6S6qNsns5jOr7yvEnfTsxZxZiEAc/JbOTMqPZg7BAYFSreGTvVra20bOVe18br6oP5JBiepcTRCNumkGIrXGvCA6/8yBvbP3bDVfy/HuNzN1CHOYmfGiWkXYk9ga1+qt0JUbpA0tXIVldKBW+qfl7QdVVTslsadDaALQ4KAZpLyoV3ZpXH9vBylCNrNiAqQQYJootSNlamO4/2+C7x9orMue0dIOQY/z7lb+b1tPRpcduwJmafguoI2hEHZdr5UtKJjQ9MIoDD9pLTd3J1AzN5D+KFT25k1sgNYOosziDfV2+8n6GWeDTGyb+ifqpzNxvem/bxKL3UfdaZDN00oFWDly1q1bKKXLRHMJa5nydQLqYaXe",
            -1672181483
         )
      );
      this.shownWhen(this.pauseDuration, this.whenMode(this.mode, S.d("X2TsaAIfsUSsdw==", -1437926090), S.d("L+gBqWnmUSBOwowOHFnSFjDF", -2018765755)));
      this.shownWhen(this.waitForDamage, this.whenMode(this.mode, S.d("vZnoGcs2wwOz2w==", -588336437)));
      this.shownWhen(this.tradesDelay, this.whenMode(this.mode, S.d("CAa/IFXR15C9Nw==", 935139668)));
      this.shownWhen(this.useServerTime, this.whenMode(this.mode, S.d("RXVqoFR0cOF+Pw==", -1197581177), S.d("yZIT4xfLcCrwD8Ion9QYYegF", -324811493)));
      this.shownWhen(this.cancelRate, this.whenMode(this.mode, S.d("2JorW6n7ozr/kg==", 394982717), S.d("1TPDnfQnaWTQClvAepIlizWK", 989045391)));
      var1.getCategory(this.cat).remove(S.d("uU/O96maQWqpNYdYtg54R7Nv4UM=", 2012653287));
      var1.getCategory(this.cat).remove(S.d("clTtTb4P8yraH8V2/A618EDM+0R9q3Szme4BKYhKYofNOazS", -391482329));
      boolean var7 = var1.getCategory(this.cat).get(S.d("aWWjSr6+ZfQdkV3BCR6EsOVzb1BCMW3q0MHCTdS62qB2Jw==", 452513537)) == null;
      this.maxHoldDuration = this.num(
         S.d("DnN0UclZhTA=", -178960598),
         S.d("5jHfkRsoeLMWDhALxyCETsK5X2I/7t7zLICEljl/dp7hlg==", -1809081639),
         500,
         0,
         500,
         S.d("gGVrHGR1", -1393390792),
         S.d(
            "mK2lovu4mMfMPE1BE4JGCyciPX9cR4UQsVZ9Z7vJ41sJfsDSC4CapjjUjJcmwC5GUyg9pyFZN1Ii4L5Ek5Kqzxf9pFx2tyQVOT/hKbUASAxbr8Npq/1BCchrT9hzqz20jM5S9UIes+cKRLeqfLYFpcoCMgKTS+pAqU2ZRcWkRq3dnqNC62sHaGWLD0OiG7icoe6cLi29svWdLhyQhQDMfdBbeqoDad1EJ0vzMOG3B9l22Zj2GKmUcydP1h2vY5pXBGsoz/qf",
            -1804071833
         )
      );
      if (var7) {
         this.maxHoldDuration.set(this.pauseDuration.getInt(500));
      }

      this.shownWhen(this.maxHoldDuration, this.whenMode(this.mode, S.d("62nVtqqePB975cLjBB153w==", 1550120331)));
      this.shownWhen(this.critsThrough, this.whenMode(this.mode, S.d("NF/DRus8onA4RuP+zLUSug==", 1322290336), S.d("0WlKE1Rh562Ph6xgMO4F4W+l", 1025464001)));
      this.shownWhen(this.critsAllowReduce, this.whenMode(this.mode, S.d("QpWZ5mKoYn9tUh/EaJGkovYw", 1923759729)));
      this.shownWhen(this.requireDamage, this.whenMode(this.mode, S.d("2fUDSJSY67TTOVGqV4p9M1WW", -1232790735)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START) {
         this.decided = false;
         this.unhurtTicks = var2.thePlayer != null && var2.thePlayer.hurtTime == 0 ? this.unhurtTicks + 1 : 0;
         if (var2.thePlayer != null && var2.theWorld != null) {
            this.clientTick++;
            CombatTrace.setTick(this.clientTick);
            this.sprintBefore = ServerSprint.sprinting(var2.thePlayer);
            if (this.rhythmWorld != var2.theWorld) {
               this.rhythmWorld = var2.theWorld;
               this.rhythm.reset();
               this.midTrade.reset();
            }

            if (this.clientTick % 100 == 0) {
               this.rhythm.prune(this.clientTick);
            }

            boolean var3 = this.traceTick(var2);
            this.clickedThisTick = false;
            boolean var4 = this.rhythmMode() || var3;
            if (var4) {
               this.midTrade.tick(this.clientTick, (int)Math.round(this.tradeWindow.getInt(2000) / 50.0));

               for (EntityPlayer var6 : var2.theWorld.playerEntities) {
                  if (var6 != var2.thePlayer) {
                     if (var6.isDead || var6.getHealth() <= 0.0F) {
                        this.midTrade.forget(var6.getEntityId());
                     } else if (var6.maxHurtTime > 0 && var6.hurtTime == var6.maxHurtTime) {
                        this.rhythm.flinched(var6.getEntityId(), this.clientTick);
                        boolean var7 = someoneElseNear(var2, var6);
                        this.midTrade.flinch(var6.getEntityId(), this.clientTick, var7);
                        int var8 = this.rhythm.sinceCounted(var6.getEntityId(), this.clientTick);
                        if (var3 && var8 >= 0) {
                           this.trace(
                              S.d("IIeI31+FebYMFw/H8SQ=", 1973001658)
                                 + var6.getName()
                                 + S.d("lBb1uQ==", -303152876)
                                 + var6.getEntityId()
                                 + S.d("I5snFQ==", -1967020034)
                                 + var8
                                 + S.d("TInTjy/b+vGlMUJQkpcMmt7wvwA1e96QRAvKED3U3BC+k/sJ5FRRzauQpToqklRRLdny4odeE1ixiw==", -298781429)
                                 + (
                                    var7
                                       ? S.d(
                                          "aWWm0PgMJtwIu0O3NGap63qEGLcmPkkDZqIOaAWHCDPhoRicFZy86fY5FeaTKY22ESH4N7d5nPaVQt8I943TqBMDIucLwYqziStJDefcXsLd6G0id6uq76y5Q+snc/mvtDI=",
                                          895379628
                                       )
                                       : ""
                                 )
                           );
                        }
                     }
                  }
               }
            }

            int var13 = Knockback.hitPushes();
            boolean var14 = var13 != this.seenPushes;
            if (var14) {
               this.seenPushes = var13;
               this.knockedBack = true;
               this.knockbackTicksLeft = 4;
               if (var3) {
                  this.trace(
                     S.d("+mJH27V4OfS0HqEI20NAZZ1u7XuKjDSzHgucGg==", -195294001)
                        + CombatTrace.f2(Knockback.lastPushSideways())
                        + S.d("swxL+JgQhV4=", 2026854698)
                        + CombatTrace.f2(Knockback.lastPushUp())
                        + S.d("qFGEM1tFOLhEb1MEkmCooA==", 940183815)
                        + bit(var2.thePlayer.isSprinting())
                  );
               }
            } else if (!var2.thePlayer.onGround && this.knockbackTicksLeft > 0) {
               this.knockbackTicksLeft--;
            } else {
               this.knockedBack = false;
               this.knockbackTicksLeft = 0;
            }

            boolean var15 = var2.thePlayer.maxHurtTime > 0 && var2.thePlayer.hurtTime == var2.thePlayer.maxHurtTime;
            if (var3 && var15) {
               this.trace(
                  S.d("zllaMoUFiVieLr9pPV2BHLZ3TXD0n/5Z", -1128979195)
                     + CombatTrace.f2(var2.thePlayer.getHealth())
                     + S.d("Gj0IBpEC8rwoCQ==", -1346452842)
                     + bit(Knockback.hurtByEnvironment(var2.thePlayer))
               );
            }

            if (var4 && (var14 || var15 && hitByPlayer(var2.thePlayer))) {
               this.noteIncoming(var2, var14, var3);
            }

            if (var3) {
               String var16 = this.midTrade.takeTransitions();
               if (var16 != null) {
                  for (String var12 : var16.split(S.d("ncQ=", -1303569164))) {
                     this.trace(var12);
                  }
               }
            }

            EntityPlayer var17 = target(var2);
            if (this.useServerTime.getBoolean()) {
               if (var17 != null && var17.hurtTime == 10) {
                  this.sinceHit = 0;
                  this.newHurt = true;
               } else {
                  this.sinceHit++;
               }
            } else {
               int var18 = var17 == null ? Integer.MIN_VALUE : var17.getEntityId();
               if (var18 == this.targetId) {
                  this.sinceHit++;
               } else {
                  this.targetId = var18;
                  this.sinceHit = 1001;
               }

               if (this.sinceHit >= 10 && this.attacked) {
                  this.sinceHit = 0;
               }
            }

            this.attacked = false;
         } else {
            this.attacked = false;
         }
      }
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).getAction() == Action.ATTACK) {
         this.attacked = true;
         if (this.rhythmMode() || CombatTrace.on()) {
            this.noteAttack((C02PacketUseEntity)var1);
         }
      } else if (var1 instanceof C0BPacketEntityAction && CombatTrace.on()) {
         net.minecraft.network.play.client.C0BPacketEntityAction.Action var2 = ((C0BPacketEntityAction)var1).getAction();
         if (var2 == net.minecraft.network.play.client.C0BPacketEntityAction.Action.START_SPRINTING
            || var2 == net.minecraft.network.play.client.C0BPacketEntityAction.Action.STOP_SPRINTING) {
            this.trace(S.d("6IDqjoUgRLE=", 776197352) + var2.name());
            EntityPlayerSP var3 = Minecraft.getMinecraft().thePlayer;
            this.sprintBefore = var3 != null && ServerSprint.sprinting(var3);
         }
      }

      return false;
   }

   private void noteAttack(C02PacketUseEntity var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.theWorld != null && var2.thePlayer != null) {
         Entity var3 = var1.getEntityFromWorld(var2.theWorld);
         if (var3 != null) {
            double var4 = hitboxDistance(var2.thePlayer, var3);
            boolean var6 = this.rhythm.attacked(var3.getEntityId(), this.clientTick, critical(var2.thePlayer));
            this.midTrade.attackSent(var3.getEntityId(), this.clientTick, var6);
            if (CombatTrace.on()) {
               String var7 = var6 ? this.midTrade.takeSprintShadow(var3.getEntityId(), this.clientTick) : null;
               this.trace(
                  S.d("L9m8OiU7DXU=", -1488091236)
                     + var3.getName()
                     + S.d("aSiDrzlw", -1146862078)
                     + CombatTrace.f2(var4)
                     + S.d("wiVaEDZmWt+/kOg8gDeNRA==", 77995298)
                     + bit(var2.thePlayer.isSprinting())
                     + S.d("h4c24oVpb353uA==", 1111498332)
                     + bit(this.sprintBefore)
                     + S.d("Xawg5iJ7W4c3Ls0r", -1907941)
                     + bit(critical(var2.thePlayer))
                     + (var6 ? S.d("3fL3nnCnIDYi6gkcgCj7zAJQybiEFjzAytpISHT6vfyzdmSP9NzIsVEvR6hbhJ1mh18Hi0UwqzZskg==", -1093614120) : "")
                     + (
                        var7 == null
                           ? ""
                           : S.d("KgVJQgMp", -666148767)
                              + var7
                              + S.d("9MQxUISesZIArgxzWx5FGpxYUmrHYw==", 919425101)
                              + (this.sprintBefore ? S.d("LbzcZZow", 772885697) : S.d("PUVHpDIlF4iyDBwU", 179796861))
                              + S.d("Jtd8GWw0evZDjg5OEFlb3IgkB9rwt7X6MPAapUqqYQ+IcA==", -1441823057)
                     )
               );
            }

            this.sprintBefore = ServerSprint.sprinting(var2.thePlayer);
         }
      }
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
      if (!this.decided) {
         boolean var2 = this.decideClick(var1);
         if (CombatTrace.on()) {
            this.traceClick(var1, var2);
         }

         return var2;
      } else {
         return this.cancelThisTick && this.hold(var1);
      }
   }

   private boolean decideClick(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.requireSprint.getBoolean() && !var2.isSprinting()) {
         return this.allow();
      }

      if (this.requireWeapon.getBoolean() && !holdingWeapon(var2)) {
         return this.allow();
      }

      if (this.damaged.getBoolean() && !hitByPlayer(var2)) {
         return this.allow();
      }

      MovingObjectPosition var3 = var1.objectMouseOver;
      boolean var4 = true;
      if (var3 != null) {
         if (var3.typeOfHit == MovingObjectType.BLOCK) {
            return this.allow();
         }

         if (var3.typeOfHit == MovingObjectType.MISS && this.chance(this.cancelRateAir.getInt(0))) {
            return this.alwaysHold(var1);
         }

         if (var3.typeOfHit == MovingObjectType.ENTITY) {
            var4 = var3.entityHit == null;
         }
      }

      if (this.rhythmMode()) {
         return this.adaptive(var1, var3, S.d("IlBhDlcJOJoSCkb9HMppZvKy", -1683529353).equals(this.mode.getString()));
      }

      int var5 = this.roundedCount(this.pauseDuration.getInt(400) / 50.0);
      boolean var6 = var2.onGround;
      boolean var7 = (!var6 || var2.motionY > 0.0) && target(var1) != null;
      if (S.d("RCeqRA3hsSJ5vg==", 1204930914).equals(this.mode.getString())) {
         if (var7) {
            return this.allow();
         }

         if (this.sinceHit < 15) {
            this.openingClicks = 0;
         } else if (!var4) {
            this.openingClicks++;
            if (this.openingClicks <= this.roundedCount(this.waitForDamage.getDouble(0.0))) {
               return this.alwaysHold(var1);
            }
         }

         if (this.unhurtTicks <= 9) {
            var5 += this.roundedCount(this.tradesDelay.getInt(50) / 50.0);
         }

         if (this.newHurt) {
            this.newHurt = false;
            return this.allow();
         }
      } else {
         boolean var8 = this.sinceHit < 2 || this.sinceHit > 8 || this.useServerTime.getBoolean();
         boolean var9 = false;
         if (!var6) {
            var9 = var2.fallDistance > 0.0F;
            if (var9 && var8) {
               return this.allow();
            }
         }

         if (var7 && (!var8 || this.critsAllowReduce.getBoolean())) {
            return this.allow();
         }

         BlockPos var10 = new BlockPos(MathHelper.floor_double(var2.posX), MathHelper.floor_double(var2.posY), MathHelper.floor_double(var2.posZ));
         if (Block.getIdFromBlock(var1.theWorld.getBlockState(var10).getBlock()) != 0) {
            return this.allow();
         }

         if (!var6 && !var9 && (!this.requireDamage.getBoolean() || var2.hurtTime != 0 && !Knockback.hurtByEnvironment(var2))) {
            return this.alwaysHold(var1);
         }
      }

      if (var5 <= this.sinceHit + 1) {
         return this.allow();
      }

      this.cancelThisTick = this.chance(this.cancelRate.getInt(100));
      this.decided = true;
      return this.cancelThisTick && this.hold(var1);
   }

   private boolean rhythmMode() {
      String var1 = this.mode.getString();
      return S.d("HwPa2redioXI1yOyeM0irg==", -713331287).equals(var1) || S.d("f/eaZYmlMBEZMnoP5eKKdLoX", 39282685).equals(var1);
   }

   private boolean adaptive(Minecraft var1, MovingObjectPosition var2, boolean var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      if (var2 != null && var2.typeOfHit == MovingObjectType.ENTITY && var2.entityHit instanceof EntityPlayer) {
         EntityPlayer var5 = (EntityPlayer)var2.entityHit;
         double var6 = hitboxDistance(var4, var5);
         double var8 = var6 + radialSpeed(var4, var5) * 50.0;
         m.Decision var10 = this.rhythm
            .decide(
               var5.getEntityId(),
               this.clientTick,
               var6,
               var8,
               critical(var4),
               this.critsThrough.getBoolean(),
               this.knockedBack,
               var3 ? 10 : this.holdTicks(),
               var3 ? this.selectTicks() : 10,
               true,
               0
            );
         l.Decision var11 = null;
         if (var3 && !var10.hold && var10.ticksLeft <= 0) {
            var11 = this.midTrade.decide(var5.getEntityId(), this.clientTick, var6, var8, this.knockedBack, this.selectTicks(), var1.thePlayer.onGround);
         }

         this.lastRhythm = var10;
         this.lastMid = var11;
         this.lastDecisionTick = this.clientTick;
         if (var10.hold || var11 != null && var11.hold) {
            this.cancelThisTick = true;
            this.decided = true;
            return this.hold(var1);
         } else {
            return this.allow();
         }
      } else {
         return this.allow();
      }
   }

   private void noteIncoming(Minecraft var1, boolean var2, boolean var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      double var5 = Knockback.lastPushX();
      double var7 = Knockback.lastPushZ();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      ArrayList var11 = new ArrayList();
      EntityPlayer var12 = null;
      double var13 = -2.0;
      double var15 = -2.0;

      for (EntityPlayer var18 : var1.theWorld.playerEntities) {
         if (var18 != var4 && !var18.isDead && !Bots.isBot(var1, var18) && !Teams.isTeammate(var1, var18) && !(var4.getDistanceSqToEntity(var18) > 36.0)) {
            var11.add(var18.getEntityId());
            double var19 = var4.posX - var18.posX;
            double var21 = var4.posZ - var18.posZ;
            double var23 = Math.sqrt(var19 * var19 + var21 * var21);
            double var25 = var2 && var9 > 0.001 && var23 > 0.001 ? (var5 * var19 + var7 * var21) / (var9 * var23) : -2.0;
            if (var25 > var13) {
               var15 = var13;
               var13 = var25;
               var12 = var18;
            } else if (var25 > var15) {
               var15 = var25;
            }
         }
      }

      int[] var27 = new int[var11.size()];

      for (int var28 = 0; var28 < var27.length; var28++) {
         var27[var28] = (Integer)var11.get(var28);
      }

      boolean var29 = var12 != null && var13 >= 0.7 && var15 < 0.7;
      this.midTrade.incoming(var29 ? var12.getEntityId() : -1, this.clientTick, var27);
      if (var3) {
         this.trace(
            S.d("i7Ht8o1f4QziE2QhNveelLZn", 853721146)
               + (
                  var29
                     ? S.d("1kkP4LH6IDlmKQ==", 673040051)
                        + var12.getName()
                        + S.d("4jnDKQ==", 2133666395)
                        + var12.getEntityId()
                        + S.d("UE2mGzwk3GfaeEpg", 1784903951)
                        + CombatTrace.f2(var13)
                        + S.d("S+c=", 201400241)
                     : S.d("9FKqE+ttQQDk7SNx3oVkbQ==", 226124996)
                        + (
                           var2
                              ? S.d("8Y/GKf1YIi0RxiVTX3hEJDez", 1960160268)
                                 + CombatTrace.f2(var13)
                                 + S.d("v5QfwcwJnuIOz706iDQ=", 1171266215)
                                 + CombatTrace.f2(var15)
                              : S.d("ecyN5BwHs/O+zWOcXTA=", -1814199806)
                        )
                        + S.d("/DgRTw==", -802139188)
                        + var27.length
                        + S.d("gvzuKn3qd3SIg92ywee/BRHAH0XT3+jZKxkaa89UJG8QGVqr", -533864921)
               )
         );
      }
   }

   private static boolean someoneElseNear(Minecraft var0, EntityPlayer var1) {
      for (EntityPlayer var3 : var0.theWorld.playerEntities) {
         if (var3 != var0.thePlayer && var3 != var1 && !var3.isDead && !Bots.isBot(var0, var3) && var1.getDistanceSqToEntity(var3) < 20.25) {
            return true;
         }
      }

      return false;
   }

   private static boolean critical(EntityPlayerSP var0) {
      return var0.fallDistance > 0.0F
         && !var0.onGround
         && !var0.isOnLadder()
         && !var0.isInWater()
         && !var0.isPotionActive(Potion.blindness)
         && var0.ridingEntity == null;
   }

   private static double hitboxDistance(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.getPositionEyes(1.0F);
      double var3 = var1.getCollisionBorderSize();
      AxisAlignedBB var5 = var1.getEntityBoundingBox().expand(var3, var3, var3);
      double var6 = Math.max(var5.minX, Math.min(var2.xCoord, var5.maxX));
      double var8 = Math.max(var5.minY, Math.min(var2.yCoord, var5.maxY));
      double var10 = Math.max(var5.minZ, Math.min(var2.zCoord, var5.maxZ));
      return var2.distanceTo(new Vec3(var6, var8, var10));
   }

   private boolean traceTick(Minecraft var1) {
      boolean var2 = this.shadowTrace.getBoolean();
      if (var2 && !CombatTrace.on() && !this.traceFailed) {
         String var3 = S.d(
               "1W03AfwdOR1pWuuxhHnNAPqmoRXoN4imKyYbgDZ76Y70eoCrcNAp7agCS3eJ1MKN1FPBskKzP1+N8IDec4wn6eeMEddB4fLSsWSl5Lb5mek9zBEB3fBmCMNlOEs=", 933836513
            )
            + this.mode.getString()
            + S.d("bF29zoAr9Dz1RgKPTGY=", 228463607)
            + this.pauseDuration.getInt(400)
            + S.d("7KF9diG16+ceR17SehEVpZ+9wns=", 1895647788)
            + this.tradesDelay.getInt(50)
            + S.d("1YZEiVtfQySgwP5XjQY/nXs7t0Y=", 484799671)
            + this.maxSelectDelay.getInt(100)
            + S.d("9zwVZEXIQrk9tjgWwahQGITY4M/iAhiD4nfgvGcI", -1454386976)
            + this.tradeWindow.getInt(2000)
            + S.d("g480MBtyowd6tCR7m8auLQ==", -458248755)
            + this.maxHoldDuration.getInt(500)
            + S.d("IV8jHvmy0dtiBoTi7HBVnqbN14o7hNc99PRCnS+M/R4=", -1839704402)
            + bit(this.critsThrough.getBoolean())
            + S.d("uLDFgdsHrz9qP8UMHE3d6TLB", -1957491870)
            + bit(this.damaged.getBoolean())
            + S.d("xgegMdsjxH+2qTO/", -600413526)
            + ping(var1)
            + S.d(
               "8mybaL2RlXwiasWwLvu9tUWEi9zxS4JQ1I+VNr2jfEnoqFeSrNRt960wadQRoIpmxsJG2/irY8AI7bbXEPVHBw8yqLpJHbgQ/WMMuMIWYKMtr/PO04VlCpy5ad1VSqsBUSVWDvJOYmNAihrDxYlKn4jCxUtW3x3/iphX43Rj3woDju+HbP2L2Ezj8TIlwlPZigG5uIzqGjUwnQKCJjRg6D8uHf8HVkKqBwi+ZLt4bPYleRNSpjdZZWOWi0/W9SzC68HWUhPs2S94cTEirPTAL69LshQlaUX/3UsCbSz8uu9NEJiHkkFRTJ9kcK3A9OjMfM9W2qGxrdTSXMn/3XfutSFUyws4NbEjjmCwsc2safEDBCQLTb/xRV9fNFiwaQgbC2mWLfiOXhE62s78mdGcpUZdeGeDBBdpM1Qz2HtVCM9tbnIHPXdKGjbO/4xHjQPwEGMAIfgLEWZ2OwXPaMuHZbn4bwpGB05TzIz13uPBc2innkzNTHsN+Aqdjw0Xn8A5NFN83Q3CxTXzDpwz8Cyol4oYtTo4K28/fXWkvbW8EYg3b8OERgeaLjlASpDDPzKEMuLfiJbQTD2sXdEI/boqY0n79qfGMCC/OzYxEz/8Wotx+hUG9FJvZwfL9z6/szvx8YRYZIIy8OoF2ttR/dDZpEF3aAiJcNpJqXk4Xc+qigRSDOijjkHnn6BaniyjqEo7rVP3H6RwxVincZmR0afHiK1640eUQLXiu7qWESYnIqqLdoDokW/UdjT6",
               599264588
            );
         if (CombatTrace.start(var1.mcDataDir, var3)) {
            Conditions.message(
               S.d("X6uUHC//7N0FrLLA1Eur/QLzhXg=", -1607298291),
               S.d("/RZPA4N/+mYP+TBgCGezZi2f0YDxAeZZBLLNba/xSiUJbw==", -1483554923) + CombatTrace.file().getAbsolutePath()
            );
         } else {
            this.traceFailed = true;
            Conditions.message(
               S.d("rKVphlvDTGlIg8U0xobJk7ShFm8=", -2140969648),
               S.d("v7eEdVSxaJDiqbxmcSFUGgPLh/of286uVqdXydJQnNQ7cGLpyRQfT9jZUuRyPrYxYb3C6QR+tv+1ItJXYSMJculHElYfYG/df59X6RYghpf9o9PWTCNgpMJv", -2052514537)
            );
         }
      } else if (!var2 && CombatTrace.on()) {
         this.traceSummary();
         CombatTrace.stop();
         Conditions.message(S.d("BfApD0/mYar2s88nVD5GZEW+RiA=", 11664057), S.d("5mBb0EWTTuAd7urd0P8hQ4v/T/6xAQ29hXFb3CV4odAiFA==", -1699235328));
      }

      if (!var2) {
         this.traceFailed = false;
      }

      if (!CombatTrace.on()) {
         return false;
      }

      if (this.clientTick % 20 == 0) {
         CombatTrace.flush();
      }

      if (this.clientTick % 200 == 0) {
         this.trace(S.d("tX6o0b7xHR807Q==", 1459011410) + ping(var1) + S.d("CUECVQ==", 233889093));
      }

      if (this.clientTick % 1200 == 0) {
         this.traceSummary();
      }

      return true;
   }

   private double expectedNextClick(int var1) {
      int var2 = Math.min(this.clickCount, this.clickTicks.length);
      if (var2 < 3) {
         return var1 + 1.0;
      }

      int[] var3 = new int[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.clickTicks[(this.clickCount - var2 + var4) % this.clickTicks.length];
      }

      double var12 = 0.0;
      int var6 = 0;

      for (int var7 = 1; var7 < var2; var7++) {
         int var8 = 0;
         boolean var9 = true;

         for (int var10 = var7; var10 < var2 && var8 < var1; var10++) {
            int var11 = var3[var10] - var3[var10 - 1];
            var9 &= var11 <= 20;
            var8 += var11;
         }

         if (var9 && var8 >= var1) {
            var12 += var8;
            var6++;
         }
      }

      return var6 == 0 ? var1 + 1.0 : var12 / var6;
   }

   private void traceSummary() {
      this.trace(S.d("u+K0q8y8EFpXS8oX3TH9lmrPyhRDfC3/MO/TO3K6yhseG+ezJZz17GXxidACblkq005Yew==", -1409521190) + this.midTrade.takeStats());
   }

   private void trace(String var1) {
      CombatTrace.event(var1);
   }

   private void traceClick(Minecraft var1, boolean var2) {
      MovingObjectPosition var3 = var1.objectMouseOver;
      if (var3 != null && var3.typeOfHit == MovingObjectType.ENTITY && var3.entityHit instanceof EntityPlayer) {
         if (!this.clickedThisTick) {
            this.clickedThisTick = true;
            this.clickTicks[this.clickCount % this.clickTicks.length] = this.clientTick;
            this.clickCount++;
         }

         EntityPlayerSP var4 = var1.thePlayer;
         EntityPlayer var5 = (EntityPlayer)var3.entityHit;
         int var6 = var5.getEntityId();
         double var7 = hitboxDistance(var4, var5);
         double var9 = var7 + radialSpeed(var4, var5) * 50.0;
         boolean var11 = this.lastDecisionTick == this.clientTick && this.lastRhythm != null;
         String var12 = this.mode.getString();
         m.Decision var13 = var11 && S.d("jgG8o3tVIwmvEFY1wfCNeA==", -855090363).equals(var12)
            ? this.lastRhythm
            : this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, this.holdTicks(), 10, true, 0);
         m.Decision var14;
         l.Decision var15;
         if (var11 && S.d("W0NtLpMvamPrWBI0hlOCq9TI", -740108992).equals(var12)) {
            var14 = this.lastRhythm;
            var15 = this.lastMid;
         } else {
            var14 = this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, 10, this.selectTicks(), true, 0);
            var15 = !var14.hold && var14.ticksLeft <= 0
               ? this.midTrade.decide(var6, this.clientTick, var7, var9, this.knockedBack, this.selectTicks(), var1.thePlayer.onGround)
               : null;
         }

         String var16 = (var13.hold ? S.d("YkVE8gV48hM=", -1335443153) : S.d("2m/ndJBvY8Wytw==", 1174734997))
            + S.d("Xyv2DQ==", 1266941931)
            + var13.reason
            + S.d("TVQ=", -1025636188);
         String var17 = var15 == null
            ? ""
            : S.d("/MMik6VoNKY2qBx2THRO18XO", 978359947)
               + this.midTrade
                  .shadowScore(
                     var6, this.clientTick, var7, var9, sprintRecovery(var1, var4), this.expectedNextClick(1), this.expectedNextClick(2), this.selectTicks()
                  )
                  .text;
         String var18 = (!var14.hold && (var15 == null || !var15.hold) ? S.d("RN20VkTOkgEXwg==", 1131188120) : S.d("KxiQkKGK/NY=", 464430735))
            + S.d("54cwFg==", -1819447009)
            + (
               var15 != null
                  ? S.d("QC5hsfdUOi74t+FtB3ATI/jf2sQPSTlpIHM=", -1595520583)
                     + var15.state
                     + S.d("zUOy7Q==", -927348049)
                     + var15.reason
                     + (var15.candidates.isEmpty() ? "" : S.d("BxY8kQ==", 192760703) + var15.candidates + S.d("jBM=", 1850145745))
                  : var14.reason
            )
            + S.d("fLI=", -396551332);
         String var19 = this.shadowPause(var4);
         this.trace(
            S.d("LhzfRbbi0DVtDzwF", 1713208103)
               + var5.getName()
               + S.d("D+jb9Q==", 2132512790)
               + var6
               + S.d("CFI5FNVT", 2144050430)
               + CombatTrace.f2(var7)
               + S.d("0Wikzd3CIn0=", -1510466771)
               + CombatTrace.f2(var9)
               + S.d("/NNkKUpi5szVvdTEl6Y=", -858390093)
               + this.rhythm.sinceCounted(var6, this.clientTick)
               + S.d("hO3hqpoJakoimSQG", 459636236)
               + bit(this.rhythm.confirmed(var6))
               + S.d("odcmEu0L/6Cuh04qXuLsTqkA", -582977554)
               + var4.hurtTime
               + S.d("65OIikmovw0=", 1764031499)
               + bit(this.knockedBack)
               + S.d("n/PW29OZq1DmpgPkO//SgQ==", 405090339)
               + bit(var4.onGround)
               + S.d("lXuwz3z+332U0YexdIPIQg==", -741491078)
               + bit(var4.isSprinting())
               + S.d("ohO08uBsEuP9iYZS", -189259501)
               + bit(critical(var4))
               + S.d("ubn/S8blkrGJ+yjtMAxHH6jsouW+1Q==", 680105301)
               + var5.hurtTime
               + S.d("RIg+0PYRnYCJo8eRqKY=", 1207167255)
               + this.midTrade.state(var6)
               + S.d("AgCvZsX9s68pos2T3dkPs3UqcD+rZb6V", -483207592)
               + var16
               + S.d("jvRAkwRbn/FG1wWVfASjvV7AwCqrn4r3uUg=", 269180529)
               + var18
               + var17
               + S.d("iJaaRolAKWLdzm7IdMzufgiw", -917002884)
               + var19
               + S.d("1GUdVax0Cth42coQ8vM9jw==", -658706167)
               + this.mode.getString()
               + S.d("4IU=", -1705788110)
               + (var2 ? S.d("I1mR04RPjyk=", 30607930) : S.d("z6oNt7e+G8OJQA==", 1853991379))
         );
      }
   }

   private String shadowPause(EntityPlayerSP var1) {
      if (var1.onGround && !(var1.motionY > 0.0)) {
         int var2 = (int)Math.round(this.pauseDuration.getInt(400) / 50.0);
         if (this.unhurtTicks <= 9) {
            var2 += (int)Math.round(this.tradesDelay.getInt(50) / 50.0);
         }

         return var2 <= this.sinceHit + 1
            ? S.d("zqwxQwY3nP2dmxOhyy9Th/1zVSj0EGcAyPfmrbnD0e0=", -328553702) + this.sinceHit + S.d("AqM=", -1924465736)
            : S.d("iCQa3hiNWSCKwVtjk5aBnwBTG1Tc7LvgoXCwFqKO", -70983767) + this.sinceHit + S.d("awoWqYcg", -1427724061) + (var2 - 1) + S.d("Pww=", 164778464);
      } else {
         return S.d("JCerUT+zDS4NrZH3N7VozdZRKTVHLOhQDdhmLzVrRUQqxphp", -966440047);
      }
   }

   private static String bit(boolean var0) {
      return var0 ? S.d("Dqw=", -2080368017) : S.d("/Gw=", -81149287);
   }

   private static int ping(Minecraft var0) {
      try {
         NetworkPlayerInfo var1 = var0.getNetHandler() == null ? null : var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
         return var1 == null ? -1 : var1.getResponseTime();
      } catch (RuntimeException var2) {
         return -1;
      }
   }

   private static int sprintRecovery(Minecraft var0, EntityPlayerSP var1) {
      if (ServerSprint.sprinting(var1)) {
         return 0;
      }

      int var2 = q.ticksUntilSprintBack();
      if (var2 >= 0) {
         return var2 + 1;
      }

      if (GameAccess.serverSprinting(var1)) {
         return -1;
      }

      boolean var3 = var1.isSprinting()
         || var0.gameSettings.keyBindForward.isKeyDown() && var0.gameSettings.keyBindSprint.isKeyDown() && ServerSprint.canStart(var1);
      return var3 ? 1 : -1;
   }

   private int holdTicks() {
      return (int)Math.round(this.maxHoldDuration.getInt(500) / 50.0);
   }

   private int selectTicks() {
      return (int)Math.round(this.maxSelectDelay.getInt(100) / 50.0);
   }

   private static boolean hitByPlayer(EntityPlayerSP var0) {
      return var0.hurtTime > 0 && !Knockback.hurtByEnvironment(var0);
   }

   private static double radialSpeed(EntityPlayerSP var0, Entity var1) {
      double var2 = var1.posX - var0.posX;
      double var4 = var1.posZ - var0.posZ;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 1.0E-4) {
         return 0.0;
      }

      double var8 = var1.posX - var1.lastTickPosX - (var0.posX - var0.lastTickPosX);
      double var10 = var1.posZ - var1.lastTickPosZ - (var0.posZ - var0.lastTickPosZ);
      return (var8 * var2 + var10 * var4) / var6 / 50.0;
   }

   private boolean allow() {
      this.cancelThisTick = false;
      this.decided = true;
      return false;
   }

   private boolean alwaysHold(Minecraft var1) {
      this.cancelThisTick = true;
      this.decided = true;
      return this.hold(var1);
   }

   private boolean hold(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.fakeSwing.getBoolean()
         && var2 != null
         && !var2.isUsingItem()
         && (!var2.isSwingInProgress || var2.swingProgressInt >= 3 || var2.swingProgressInt < 0)) {
         var2.swingProgressInt = -1;
         var2.isSwingInProgress = true;
      }

      return true;
   }

   private static double tickValue(Configuration var0, String var1, String var2, double var3) {
      ConfigCategory var5 = var0.getCategory(var1);
      Property var6 = var5.get(var2);
      if (var6 == null) {
         return -1.0;
      } else {
         double var7 = var6.getDouble(-1.0);
         if (!(var7 < 0.0) && !(var7 > var3)) {
            var5.remove(var2);
            return var7;
         } else {
            return -1.0;
         }
      }
   }

   private int roundedCount(double var1) {
      int var3 = (int)var1;
      return var3 + (this.random.nextDouble() < var1 - var3 ? 1 : 0);
   }

   private boolean chance(int var1) {
      return var1 > 0 && this.random.nextInt(100) < var1;
   }

   private static EntityPlayer target(Minecraft var0) {
      EntityPlayer var1 = null;
      double var2 = 36.0;

      for (EntityPlayer var5 : var0.theWorld.playerEntities) {
         if (var5 != var0.thePlayer && !var5.isDead && !(var5.getHealth() <= 0.0F) && !Bots.isBot(var0, var5) && !Teams.isTeammate(var0, var5)) {
            double var6 = var0.thePlayer.getDistanceSqToEntity(var5);
            if (var6 <= var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private static boolean holdingWeapon(EntityPlayerSP var0) {
      ItemStack var1 = var0.getHeldItem();
      return Weapons.isWeapon(var1);
   }

   @Override
   protected void onDisable() {
      if (CombatTrace.on()) {
         this.traceSummary();
      }

      CombatTrace.stop();
      this.rhythm.reset();
      this.midTrade.reset();
      this.knockedBack = false;
      this.knockbackTicksLeft = 0;
      this.seenPushes = Knockback.hitPushes();
      this.decided = false;
      this.sinceHit = 1001;
      this.targetId = Integer.MIN_VALUE;
      this.openingClicks = 0;
      this.newHurt = false;
   }
}
