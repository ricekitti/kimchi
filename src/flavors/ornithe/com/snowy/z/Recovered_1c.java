package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.InboundPackets;
import com.snowy.util.Knockback;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_29057998;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_88708284;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_1c {
   public static final String CAT = S.d("jz2EIxsaqvtdSkaGY6x/Ew==", -1387074166);
   private static final String OLD_CAT = S.d("dbzwRnMcaXG3Bi3PJHDkm6/yMWa4Mc4JMzrg8g==", -2001969816);
   public static final String LEGIT = S.d("zqly6x2cvLOciw==", -344388007);
   public static final String INTAVE = S.d("MztE4WGDmM1D5uGk", -913864455);
   public static final String DELAY_SELECT = S.d("M58lbouxFGqwGcDmdcP04MSPAZN8ysvz", -1945597399);
   private static final String OLD_JUMP_RESET = S.d("fPhr2Z3GNeFMqraG0WMXuQ1GDhM=", 1854328401);
   public static final String REDUCE = S.d("w39PKp8epGf9OiDdgZA=", -2126612546);
   private static final String[] MODES = new String[]{
      S.d("bofBTe3ZgAAJpA==", 1316392922),
      S.d("Y0oVRowDfuov/Pkw", -588307346),
      S.d("vWlEMPX866XEpRWC/9pv4HvH432zBwU1", -911763046),
      S.d("ll9PeDtlFszfBe1ZOVg=", -354676265)
   };
   private static final String INTAVE_LATEST = S.d("nSy64qg+CoqVlpp5lgVx8X6/eccErQKxBmU=", -1134703636);
   private static final String INTAVE_13 = S.d("9eoU2xQqZrXh9UxWVla5g2m5", 566344991);
   private static final String[] INTAVE_MODES = new String[]{
      S.d("ALQbqtsd+Clf76yKotVrF9mIrRF0p0P49w0=", 316040953), S.d("XasxKZkwUekMD1zZdGrExzOF", 1903052891)
   };
   private static final int M_LEGIT = 0;
   private static final int M_INTAVE = 1;
   private static final int M_DELAY = 2;
   private static final int M_REDUCE = 3;
   private static final int HOLD_CAP_TICKS = 100;
   private static Recovered_1c instance;
   private final Property enabled;
   private final Property mode;
   private final Property intaveMode;
   private final Recovered_2f jadeReduce;
   private final Recovered_32 reduceMode;
   private final Property requireRange;
   private final Property range;
   private final Property requireWeapon;
   private final Property requireForward;
   private final Property requireLeftClick;
   private final Property jumpReset;
   private boolean wasEnabled;
   private volatile InboundPackets.Hold delayHold;
   private volatile int delayTicks;
   private volatile boolean resetPending;
   private boolean delayJumped;
   private volatile boolean allowed = true;
   private final Property chance;
   private final Random chanceRandom = new Random();
   private volatile boolean skipThisHit;
   private final Set<C_03562565<?>> heldHits = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private double fallDistance;
   private long fallIgnoreUntil;
   private long projectileAt;
   private long projectileScannedAt;
   private Object projectileScannedWorld;

   public Recovered_1c(Configuration var1) {
      instance = this;
      if (var1.hasCategory(S.d("GgJ+GBXwYmSmgptrdkmQs2g9o5IwdZcVX4UxyA==", -1083163279))) {
         ConfigCategory var2 = var1.getCategory(S.d("lxWJ4UJ1a4hVYH/egWdUSdh+fh4pBCuaKWWkLQ==", 1942411907));
         ConfigCategory var3 = var1.getCategory(S.d("LRsM++VUheY/mA7wJKKV0A==", 1288746482));

         for (Entry var5 : var2.entrySet()) {
            if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      ConfigCategory var8 = var1.getCategory(S.d("caLPZGbUd1y5LYAiPuqkbg==", 1349588697));

      for (String var6 : new String[]{
         S.d("v6Rczca+O9Uvl0yq", -1529344340),
         S.d("a8+5W9AKGLly2s1SZop973t/", -1869491891),
         S.d("vkZ7zcQk0gL6w5ujJq4F7O5XBibZdQ==", 255904589),
         S.d("6fgZuHGaYIA1oAuaG0NgPIDwyyA=", -100831224),
         S.d("wgi8trsJNhLwIjgDUk0zHM4H", 1865003965),
         S.d("9Jjp8GJ2v7PbkedyMtLCE189fA0=", -1805999553),
         S.d("VerhoofkDFe+FtzFtovlu1BLoT8=", -211468897),
         S.d("gDQqLFdS5QZfA9ltGoM3mMMlvXA=", -1646915839),
         S.d("8moWVAOh5FZ+M4VXZZ1xr3vu2sBbl5nruXfetQ==", -1626933362),
         S.d("o5HcDcDrNTsXsmJydlO6GEKp5su4GuT7", 1280636356),
         S.d("8O8ADaXk0RblAJPwT1BcXw7bwPsSdDtevL5ttw==", -1462705347),
         S.d("HvOptnMmpuctraF2/FsWDwIOfKXmQMYLHlc4WhZRSQkZ4+MV8kvTQ4H/+P8=", -1844794685)
      }) {
         var8.remove(var6);
      }

      this.enabled = var1.get(
         S.d("GmNYKfPbItnASZi3fJgJ3w==", -2077322279),
         S.d("m6R+JYSUsgps/3WZ3pw=", -1290781584),
         false,
         S.d("uI6dRDeRb+UZaAYYrJUmFO7Wwy6jEwep3fYujnWCSEvF15Fkzw7D0MrSGsXdpPjelJzhA6CPJlK+uazZNjs=", -295655323)
      );
      Property var10 = var8.get(S.d("Z+KHpQSeePA=", -698760058));
      if (var10 != null && S.d("kqx350NqQpc10+kh", -2055903765).equals(var10.getString())) {
         var10.set(S.d("BW993uWYPv0kc9M734o=", 397098616));
      }

      this.mode = var1.get(
         S.d("MkMpMR6HyJ6KN64Sz+6f/A==", 1828838311),
         S.d("v/VkJM7WlhU=", -2022635945),
         S.d("htSZDkYoMsOMFGKw", -1869108311),
         S.d(
            "DjCGIdzkK5RuFVBIXOZmXyRtdvhPsNpRQtMgWAETNomGIuVaH699235Osw0TL+W49ASboPZsSV2IBE3UkKIzL7PwQ4J+6Rk9mqp3Mw9CD6YHDKhvCrddf1MI2Gp9z/jYg34zVyMEw9QvRbg+526k83n9nDaxKDhNvDPNGWAHKkz0Gtj/8rfccRS2cSI6UAj7c2TB/nH9r1Sm5P5j27XIOn5r1oqaoP5LJAraNHLyFV2cEh8CZ0gjeHWC4XFgszcmuyn9gLY3FXylcAXZoggrp3OX++jNbPBApC/j5/uAoPuNfJzQDlcqmNm95sjuVqzy+htb6ybTFP4HPi0hnPUDiznD6bJIzmoWxjj8X1llv3N7TVqyrKkI5qSd4eFKEbdGZ4mjGB704JQ1N0/y1cqL/HiAYtkFaRpL/AhedAlTE6+ewLR3iljcNGBMDSsahbGvw9lci54Gqdx/OugnqxVgCsUtymjd4if7DfJXmJGDOqPaKqb5QmsCOLpWTwHqImeb9McJhacwMI8nLvwWXEmUfleD7PDJEr0ksam+jaIRB9zDnU+MzS8rUCpE1D+sutbGhagkw1Hq+gAlnMlVq7PI5CHlytcmbT2tUI6McpNCUHwtv8naxIW99BKOb9NAkU+6zBU=",
            1852616292
         ),
         MODES
      );
      if (S.d("D4RRSvAWt6D4HT/dY5VRW7exR3c=", 1919310976).equals(this.mode.getString())) {
         this.mode.set(S.d("6Yir4OA5ZkvL/aFzXgjWolRTA35tV8x5", 1992062694));
      }

      if (!Arrays.asList(MODES).contains(this.mode.getString())) {
         this.mode.set(S.d("Ixs59lhl5vgPWQ8P", -2056090408));
      }

      var8.remove(S.d("ZnvG6eWl7C5sr3woHTCRT1yX", 742765314));
      var8.remove(S.d("4iPZzTRvI4EHHrQ64MXLlJeiH/8/Lw==", 1954189383));
      var8.remove(S.d("EY93lc+uPWo=", -1747675490));
      this.intaveMode = var1.get(
         S.d("ZXjilxVYDV1xMMbSTUKctQ==", -495553384),
         S.d("ZwaQhzDxBWbreU3KiqIllJRWsGmfJw==", 1839111325),
         S.d("ufpIcvI497YRGYhbZp7WbqiSTzrEeZUOZpg=", -1521794740),
         S.d(
            "p8FOteZJ1xz81EgkqPr5FNrqE0hhACbAHauXoOMtjeIXtn517qP4SoNyXveYeQm0dDVSgK9JTcT1l9YutYy1FaSgssVguFMBJyjNMW/XSul2eJfJVh6+j0rrjs5svJ32E1ddpgdMDLaonNsQBufmGI3utlTWlV1VoGPAmU5VlTlpf2mjF53gVWLeiZO02BJiAsk1xWeMTwBvcHbW4Ng55S9n3NcpN48FXnPkkui6mFjvQ3lPYRU9AO9kRbogyUJL",
            1829288438
         ),
         INTAVE_MODES
      );
      this.requireRange = var1.get(
         S.d("eP0AJHn0H3SUh2jOty9rEQ==", 1713831729),
         S.d("EVFZJVY8XCOCUYfJXeYVuL5usBdQDBPpEJ/sf8lOrBu8JZjPuEpNqRB1pDLd3g==", -769836689),
         false,
         S.d("wjfBVPrvYiovQ7fQgogSI3wHZPz/4TfCvtpBxVttLTpmhc25/3gC4Nu/7GwPFng45BZV/3fNeRzY7Yr1AZzFxUc4vkz/jx53Ck6+iA==", 692571197)
      );
      this.range = var1.get(
         S.d("RaNlIx2TALbyye4bPHC4fA==", 646198534),
         S.d("Y8V9h/UvjxmcaYwYe7hnzkObgh7X4A==", 998604817),
         5.3,
         S.d("FQgCWh1gMpxSa4Hfw44U+OYvns/8WrvCl3S3Pccj2F4Xvaa5L2mxRfWdvZUDxHtubjmx9KkaMWcTPh//XfjbfErOlFREAcNo", 504855891),
         3.0,
         12.0
      );
      this.requireWeapon = var1.get(
         S.d("7ZDfZ2Qd6nL0H3fD3oGJmA==", -1985003573),
         S.d("PxsgHSY99aT7H9SgkgsZ5i+udHZtPAu2kG8/h8w8R2L3z70jNM9Hw57J", -933090211),
         false,
         S.d("dZEfoctdBUGX0123D7ItsVQlDxzJQclaV7DJfQb6N52WdNN0rotY4wihk1pQhKGtSIgr7WYXh4kuBZ3Q9ErqIIi5KHgPFQnCrVNMx738IZLrmaESupLLUEaXiwF/eQ==", 1502569493)
      );
      this.requireForward = var1.get(
         S.d("PLhSoEMZY7wBd2pLo1Cn0A==", -27496258),
         S.d("UZTbbr5Q+XQkwmRF542iK93BpiHPyrtAwzoNPhHRZMN8BwywSH0=", 2025673358),
         false,
         S.d("rn6bGQE1q8xJugwkskhY/uIDlRSnDNAuWBwlZzAeeNh9pXtgTiLWQ893VW8T+ek1f1uWY8Y4", 2095914769)
      );
      this.requireLeftClick = var1.get(
         S.d("3/wycgBVaIEqkuXLRBtFaA==", 1086977031),
         S.d("We/HaEDoSXsdyz9XN1+TUNC7EUn0C64MYjAZNR77mb9ovjDMjRhubHdU9ob7NA==", 388537072),
         false,
         S.d("XSbZ5s9P1UAo3xMpYeaKKOpJEsxv4bxrJHF7d2R0z8V9/cLNF/MxY0AzMnJCdOa5fPAy+lQYPsE5nQXIIdk=", -954838234)
      );
      this.jadeReduce = new Recovered_2f(var1, S.d("nW6DvQNulpxAgt2qmEnm9g==", -1501266410));
      this.jumpReset = var1.get(
         S.d("x+nHJ2TEdKjXyOAG9moRjQ==", 963197799),
         S.d("ydkcvw7ATc5dtqwym9bX+ytfrY8=", 582638437),
         true,
         S.d(
            "BRXdQbs7CTNo83lLsuOyIVzipSk1H/8NRv2RVGh4BXji5ylXteD9uYb0Dekr4o4nUuUIhpWNscCURm6fmDcVwpXqP4t39Qyi+5Npgso4yGhT0zLRgOtPz7k/a920KVfRJSQXmxqDg0XBNZEzn7+cnLTdqxrZ/xErCI48YTLNHh/+GYpkmQuR8g==",
            -1069582686
         )
      );
      this.reduceMode = new Recovered_32(var1, S.d("RHoBhG+NjhGnDthafOeQCQ==", 1366549715));

      for (String var7 : new String[]{
         S.d("KHobRaqAK71MT6MLEKAz4kZ6raM=", -1455941778),
         S.d("cwNgTwGnGBg/heD2IvvDDolxdI8ztQayK6QFa1cR7KDeS5J5eUqClA==", 1380837010),
         S.d("ZgoAl5dmufjM/c2E3YUPUj5xAJFsXDsdHZS8TUnL+8YMkilI", -387765980),
         S.d("sm1gv0fC", 648857330),
         S.d("XG0BmHqx13azWHixGJ2svMPG", 1447277135),
         S.d("/iNTuTNurh7tANhQuSdgG98rOqB0yXES", 1552931277)
      }) {
         var8.remove(var7);
      }

      Property var13 = var8.get(S.d("GYQ2bQKD+omHmJtJ", 326583492));
      if (var13 != null && !var13.isIntValue()) {
         var8.remove(S.d("IXbGzm+2v8A7FiJl", -569596041));
      }

      this.chance = var1.get(
         S.d("dzanZvsQ76LBWvcTd9kq3g==", 1118629567),
         S.d("mdOdkLIzmCqqeA2r", -770663796),
         100,
         S.d("G9gIwqHfPSSS95DVuHvrytlsbskXa/mzuvNZEwpLoHwFmQCBwkS/nWZUnS1oq29QdijhLvUEk1EWfg==", -657108300),
         0,
         100
      );
      Knockback.init();
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_1c.this.onReceivePacket(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireRangeProp() {
      return this.requireRange;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property requireWeaponProp() {
      return this.requireWeapon;
   }

   public Property requireForwardProp() {
      return this.requireForward;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property chanceProp() {
      return this.chance;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property intaveModeProp() {
      return this.intaveMode;
   }

   public Property reduceProp() {
      return this.jadeReduce.reduceProp();
   }

   public Property jumpResetProp() {
      return this.jumpReset;
   }

   public Property forceReduceProp() {
      return this.reduceMode.forceReduceProp();
   }

   public Property autoSprintProp() {
      return this.reduceMode.autoSprintProp();
   }

   public Property reduceTicksProp() {
      return this.reduceMode.reduceTicksProp();
   }

   public static boolean reduceAttacking() {
      return Recovered_32.isAttacking() || instance != null && instance.jadeReduce.isAttacking();
   }

   public Property hardResetProp() {
      return this.reduceMode.hardResetProp();
   }

   public Property hitWhileBlockingProp() {
      return this.reduceMode.whileBlockingProp();
   }

   private void onDisable() {
      this.jadeReduce.reset();
      this.reduceMode.reset();
      this.releaseDelay();
      if (this.delayJumped) {
         this.delayJumped = false;
         restoreJumpKey();
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.startTick();
      } else {
         boolean var2 = this.enabled.getBoolean();
         if (this.wasEnabled && !var2) {
            this.onDisable();
         }

         this.wasEnabled = var2;
         this.reduceMode.releaseKeys(!var2 || this.effectiveMode() != 3);
         OwnFireballs.tick();
         this.updateAllowed();
         this.delayTickEnd(var2);
      }
   }

   private void onReceivePacket(C_03562565<?> var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.enabled.getBoolean() && nullCheck(var2) && var1 instanceof C_27971442) {
         C_27971442 var3 = (C_27971442)var1;
         if (var3.m_74342766() == var2.f_28396371.m_27036738()) {
            if ((this.delayHold == null || !this.delayHold.isActive()) && InboundPackets.wouldHold(var1)) {
               this.heldHits.add(var3);
            } else {
               this.skipThisHit = this.chanceRandom.nextInt(100) >= this.chance.getInt(100);
               if (this.allowed && !this.skipThisHit && !Knockback.onFire(var2.f_28396371)) {
                  int var4 = this.effectiveMode();
                  if (var4 == 2) {
                     this.delayOnVelocity(var3);
                  }
               }
            }
         }
      }
   }

   public static void onPreUpdate() {
      Recovered_1c var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.m_20213497();
         if (nullCheck(var1) && Knockback.onFire(var1.f_28396371)) {
            var0.jadeReduce.closeWindow();
            var0.reduceMode.closeWindow();
         } else {
            if (var0.allowedNow() && !var0.skipThisHit && !Recovered_35.isHoldingKnockback()) {
               var0.preUpdate();
            }
         }
      }
   }

   private void startTick() {
      Minecraft var1 = Minecraft.m_20213497();
      if (this.enabled.getBoolean() && nullCheck(var1) && this.effectiveMode() == 0) {
         if (Knockback.onFire(var1.f_28396371)) {
            this.jadeReduce.closeWindow();
         }
      }
   }

   private boolean allowedNow() {
      this.updateAllowed();
      return this.allowed;
   }

   private void preUpdate() {
      int var1 = this.effectiveMode();
      if (var1 == 3) {
         this.reduceMode.onPreUpdate();
      } else if (var1 == 0) {
         this.jadeReduce.onPreUpdate();
         this.reduceMode.jumpResetNow(Minecraft.m_20213497(), false);
      }
   }

   public static void onVelocityHandled(C_27971442 var0) {
      Recovered_1c var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 == null || !var1.heldHits.remove(var0)) {
         if (var1 != null
            && var1.enabled.getBoolean()
            && !var1.skipThisHit
            && nullCheck(var2)
            && var0.m_74342766() == var2.f_28396371.m_27036738()
            && var1.allowedNow()) {
            int var3 = var1.effectiveMode();
            if (var3 == 0) {
               var1.jadeReduce.onVelocity(var0);
               if (var1.jumpReset.getBoolean() && !OwnFireballs.pushingUs()) {
                  var1.reduceMode.armJumpReset(var0);
               }
            } else if (var3 == 3 && !OwnFireballs.pushingUs()) {
               var1.reduceMode.onVelocity(var0);
            }
         }
      }
   }

   private boolean sentThrough(C_03562565<?> var1) {
      int var2 = this.effectiveMode();
      if (var2 == 3) {
         this.reduceMode.onPacketSend(var1);
         return false;
      } else {
         return false;
      }
   }

   public static boolean onPacketSend(C_03562565<?> var0) {
      OwnFireballs.onSend(var0);
      Recovered_1c var1 = instance;
      return var1 != null
         && var1.enabled.getBoolean()
         && var1.allowed
         && !Recovered_35.isHoldingKnockback()
         && nullCheck(Minecraft.m_20213497())
         && var1.sentThrough(var0);
   }

   public static boolean onAttack(C_42232651 var0) {
      Recovered_1c var1 = instance;
      if (var1 == null || !var1.enabled.getBoolean() || !var1.allowedNow()) {
         return false;
      }

      if (Recovered_35.isHoldingKnockback()) {
         return false;
      }

      var1.attack(var0);
      return false;
   }

   private void attack(C_42232651 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (nullCheck(var2)) {
         if (this.effectiveMode() == 1) {
            if (var1 instanceof C_74425583) {
               C_57778754 var3 = var2.f_28396371;
               if (S.d("utmP1fHwOFiP2Z9YKIT1frjS", -1494799084).equals(this.intaveMode.getString())) {
                  if (var3.f_51635995 > 0 && !this.isInLiquidOrWeb()) {
                     if (var3.f_47825615) {
                        var3.f_24826402 *= 0.52;
                        var3.f_21201587 *= 0.52;
                     } else {
                        var3.f_24826402 *= 0.8;
                        var3.f_21201587 *= 0.8;
                     }
                  }
               } else {
                  if (var3.f_51635995 > 0 && var3.m_27780286()) {
                     var3.f_24826402 *= 0.6;
                     var3.f_21201587 *= 0.6;
                     var3.m_48388745(false);
                  }
               }
            }
         }
      }
   }

   private void delayOnVelocity(C_27971442 var1) {
      InboundPackets.Hold var2 = this.delayHold;
      if (var2 == null || !var2.isActive()) {
         if (var1.m_07745354() != 0 || var1.m_21923455() != 0) {
            if (Minecraft.m_20213497().f_28396371.f_47825615) {
               this.resetPending = true;
            } else {
               this.delayTicks = 0;
               this.delayHold = InboundPackets.hold(S.d("CMYHz/vBVlIbrSphccQrnow9UkmnfINl", -752449609), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(C_03562565<?> var1) {
                     return true;
                  }
               });
            }
         }
      }
   }

   private void delayTickEnd(boolean var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.delayJumped) {
         this.delayJumped = false;
         restoreJumpKey();
      }

      boolean var3 = var1 && this.effectiveMode() == 2 && nullCheck(var2);
      InboundPackets.Hold var4 = this.delayHold;
      if (var4 != null && !var4.isActive()) {
         this.delayHold = null;
         var4 = null;
      }

      if (var4 != null) {
         if (var3 && !var2.f_28396371.f_42219270 && this.allowed && !this.isInLiquidOrWeb()) {
            this.delayTicks++;
            if (this.delayTicks >= 1 && var2.f_28396371.f_47825615) {
               this.releaseDelay();
               this.pressJump(var2);
            } else if (this.delayTicks >= 100) {
               this.releaseDelay();
            }
         } else {
            this.releaseDelay();
         }
      }

      if (this.resetPending) {
         this.resetPending = false;
         if (var3 && this.allowed && var2.f_28396371.f_47825615) {
            this.pressJump(var2);
         }
      }
   }

   private void pressJump(Minecraft var1) {
      if (!this.isInLiquidOrWeb()) {
         int var2 = var1.f_58088711.f_94470987.m_31350030();
         C_23708450.m_57566831(var2, true);
         C_23708450.m_48437315(var2);
         this.delayJumped = true;
      }
   }

   private void updateAllowed() {
      Minecraft var1 = Minecraft.m_20213497();
      if (!nullCheck(var1)) {
         this.allowed = false;
      } else {
         C_57778754 var2 = var1.f_28396371;
         if (!var2.f_77844715.f_77637162) {
            this.fallDistance = Math.max(this.fallDistance, var2.f_80036488);
            if (var2.f_47825615) {
               if (this.fallDistance > 3.0) {
                  this.fallIgnoreUntil = System.currentTimeMillis() + 750L;
               }

               this.fallDistance = 0.0;
            }
         }

         this.allowed = this.whyNot(var1, var2) == null;
      }
   }

   private String whyNot(Minecraft var1, C_57778754 var2) {
      if (Recovered_2g.isFrozen()) {
         return S.d("pLWsmW4Zt2XacLelVRP4ghYIw+0HMsYTGn/vv8rHsEhzKZNGDQ00Crkx", 305263825);
      }

      if (Recovered_1r.isOn()) {
         return S.d("9rNgvFMYzGUi0QsQC8ak7Pa1lQG5xYZdhFkdprIj0m3QEg==", 145963685);
      }

      if (Knockback.onFire(var2)) {
         return S.d("rPzuEaJM6Kbkokm+KEebhrKyf02nsRWjAiH369KlT4WbhwEB", -517167174);
      }

      if (!var2.m_27258118(C_26934808.f_92758341) && !var2.m_27258118(C_26934808.f_28356883) && !var2.m_27258118(C_26934808.f_30018412)) {
         if (System.currentTimeMillis() < this.fallIgnoreUntil) {
            return S.d("9egKwLVzmBCDSTx/pZkrnl+IRbzZuiHaUZ5JQLPanuKWj3ty9JUwCNRXaJJ/2w==", -458511131);
         }

         if (this.projectileNear(var1, var2)) {
            return null;
         }

         if (this.requireForward.getBoolean() && !var1.f_58088711.f_15607202.m_70603120()) {
            return S.d("V0MDauByUNIXPDG31yhdGSbu1WDQ76XBALSfrPCLejFpOqg9", -1947401111);
         }

         if (this.requireLeftClick.getBoolean() && this.effectiveMode() == 3 && !Mouse.isButtonDown(0)) {
            return S.d("OSAcZvGzLS2l9WCbFrPmNWdKnEGDPfw0geO1MouBiLcbkP6Uz/m5Jcne2io=", 1979374451);
         }

         if (this.requireWeapon.getBoolean()) {
            C_88708284 var3 = var2.m_68650840();
            if (!Weapons.isWeapon(var3)) {
               return S.d("fHQDr5EMYCTL9XN0iOvJnuIkCh6G8ffSBY7cRiaf74lQorb9hZmQyA==", -1535049521);
            }
         }

         return this.requireRange.getBoolean() && !enemyWithin(var1, this.range.getDouble(5.3))
            ? S.d("sM3BfP9dHOkWATUyecqvbtYRDVqhC2cT72vwPZZaJvm3vg==", -1805977533)
            : null;
      } else {
         return S.d("hwV5IZvlK+HJ0dHXI809z0rSmZJduJtaKjT1ya4Ppnbt6Gtg20vNWjnHj/KtMlsnGKaQzE407H8=", -1127290760);
      }
   }

   private boolean projectileNear(Minecraft var1, C_57778754 var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.projectileScannedAt < 40L && var1.f_26407825 == this.projectileScannedWorld) {
         return var3 - this.projectileAt <= 500L;
      }

      this.projectileScannedAt = var3;
      this.projectileScannedWorld = var1.f_26407825;

      for (C_42232651 var6 : var1.f_26407825.f_97717459) {
         if (var6 instanceof C_29057998
               && var6.f_24826402 * var6.f_24826402 + var6.f_35148123 * var6.f_35148123 + var6.f_21201587 * var6.f_21201587 > 0.01
               && var2.m_22973163(var6) <= 4.0F
            || var6 instanceof C_34253829 && !OwnFireballs.isOurs(var6) && var2.m_22973163(var6) <= 6.0F) {
            this.projectileAt = var3;
            break;
         }
      }

      return var3 - this.projectileAt <= 500L;
   }

   private static boolean enemyWithin(Minecraft var0, double var1) {
      for (C_40996800 var4 : var0.f_26407825.f_51003174) {
         if (var4 != var0.f_28396371
            && !var4.f_42219270
            && var4.m_09697920() > 0.0F
            && !Teams.isTeammate(var0, var4)
            && !Bots.isBot(var0, var4)
            && var0.f_28396371.m_22973163(var4) <= var1) {
            return true;
         }
      }

      return false;
   }

   private void releaseDelay() {
      InboundPackets.Hold var1 = this.delayHold;
      this.delayHold = null;
      if (var1 != null) {
         var1.release();
      }
   }

   private boolean isInLiquidOrWeb() {
      C_57778754 var1 = Minecraft.m_20213497().f_28396371;
      return var1.m_26067036() || var1.m_16897760() || GameAccess.isInWeb(var1);
   }

   private int effectiveMode() {
      int var1 = this.modeIndex();
      return var1 == 1 && this.isHoldingKnockback() ? 0 : var1;
   }

   private int modeIndex() {
      String var1 = this.mode.getString();

      for (int var2 = 0; var2 < MODES.length; var2++) {
         if (MODES[var2].equals(var1)) {
            return var2;
         }
      }

      return 1;
   }

   private boolean isHoldingKnockback() {
      Minecraft var1 = Minecraft.m_20213497();
      if (!nullCheck(var1)) {
         return false;
      }

      C_88708284 var2 = var1.f_28396371.m_68650840();
      return var2 != null && C_47465897.m_17657909(C_24720596.f_91803515.f_24269289, var2) > 0;
   }

   private static void restoreJumpKey() {
      int var0 = Minecraft.m_20213497().f_58088711.f_94470987.m_31350030();
      boolean var1 = var0 < 0 ? Mouse.isButtonDown(var0 + 100) : var0 > 0 && Keyboard.isKeyDown(var0);
      C_23708450.m_57566831(var0, var1);
   }

   private static boolean nullCheck(Minecraft var0) {
      return var0.f_28396371 != null && var0.f_26407825 != null;
   }
}
