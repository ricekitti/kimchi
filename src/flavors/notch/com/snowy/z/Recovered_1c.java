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
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Recovered_1c {
   public static final String CAT = S.d("zvXxDu55V9PXQ5+HIsSoig==", -1226546588);
   private static final String OLD_CAT = S.d("MiCPsvNaHT3OD+/0mX8ot8yQuj99DVUKEIOovA==", -482291141);
   public static final String LEGIT = S.d("osSMYzkdD73wUw==", -1702370545);
   public static final String INTAVE = S.d("kIBuMgxPQVoGWMtR", -1670636217);
   public static final String DELAY_SELECT = S.d("AaakJd3ZTOO9pWG7BIjV/6QFVHtgkkIg", -370592783);
   private static final String OLD_JUMP_RESET = S.d("klnAlQFXD5DDzYKApSmZay5fCfQ=", 424729323);
   public static final String REDUCE = S.d("J6lLEADd8tPM8QzWwRo=", 1464876312);
   private static final String[] MODES = new String[]{
      S.d("x2baORyJLRbl5A==", 374638329),
      S.d("CjWH9n0q+g1CxAXG", -1551096538),
      S.d("Df9El9xOv/TROEYOPC0Vm9Zs4p97GcMn", -303245708),
      S.d("8MXRvXPX+8gJKtaaorw=", -1980924236)
   };
   private static final String INTAVE_LATEST = S.d("g0kQqRAXz9yCz2sVwS42deAeeu024rOiM3c=", -1912856987);
   private static final String INTAVE_13 = S.d("us2qXEATQ83DntFhYCIBzHyD", -1462602294);
   private static final String[] INTAVE_MODES = new String[]{
      S.d("yW0lMjRUXU4EJQno5KfJ70eaJFKifzCFC9A=", -88036375), S.d("D8o1oOOWT7qEbM556exoV8dX", 1558454160)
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
   private final Recovered_34 reduceMode;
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
   private final Set<ff<?>> heldHits = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private double fallDistance;
   private long fallIgnoreUntil;
   private long projectileAt;
   private long projectileScannedAt;
   private Object projectileScannedWorld;

   public Recovered_1c(Configuration var1) {
      instance = this;
      if (var1.hasCategory(S.d("HpXE3OtlWFGdwebEQfcWCw9+5KX5t0BlkYI6xQ==", 594856220))) {
         ConfigCategory var2 = var1.getCategory(S.d("1tMX/hL6FahzKk0nZe4gqOYmyG42r8bR0hIMMw==", -537509725));
         ConfigCategory var3 = var1.getCategory(S.d("dZypoAOJYFgzv8tvRR+SUw==", -369917851));

         for (Entry var5 : var2.entrySet()) {
            if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      ConfigCategory var8 = var1.getCategory(S.d("haycVM71tcNKyzYdC94UhQ==", 97203018));

      for (String var6 : new String[]{
         S.d("hQelaUt1EItVDT3K", 1192732020),
         S.d("D3xmTsJf98+H+Loi5HsjPicL", 1995550396),
         S.d("S6VMi4Bn++Xkqt/BqKdswl+MTwsWow==", 1115970970),
         S.d("HyY+e3HQ+Ae5OEb1of3jZIbHZCs=", 178317749),
         S.d("e0ijEmSLcVZZtC4K2gnPHTZJ", 1285083122),
         S.d("9ldL/2/kwZXOnkP9zIN7/2LZMZM=", -375414183),
         S.d("bR9Ee6MCgDQrxNvBek+UbkXRzTc=", 933380519),
         S.d("g6HHYcIGhXyjyzMlS19OyhOLzaY=", 778479822),
         S.d("Yqfs0UnKr/Hut48UnFaf+fFtYZaPvWjeC8rnYg==", 1263561718),
         S.d("jJXyWpI1MNKxkC5W2kXuFyC6MOo9NIZ2", 1402064211),
         S.d("PllWgn6DYoNJ8TSmrY1SYOBhfvjXTyn8HvjazQ==", 1047847608),
         S.d("irwg7l80bpSmtfX9XqRrPnOpPbDFAc9LuwFkL6Q7g0o7C0HhJiqn0W+BnA4=", -1313188622)
      }) {
         var8.remove(var6);
      }

      this.enabled = var1.get(
         S.d("hTQVN7GdzNQPONE29q4O6Q==", 1242657655),
         S.d("W8Xf6EaCLAjQTzLElwI=", 524021826),
         false,
         S.d("T4WZwz495bw9Joi15+AqM3f7S8BYvpFE5NcKSa/UxBHp6soaSQE6IYjXTdjZoHQ6fWVJKceZyR93zsRh7Q4=", 207616086)
      );
      Property var10 = var8.get(S.d("a0a+qNNuV/c=", -1180868139));
      if (var10 != null && S.d("W9mHPq0bXUD6sYZd", -1416560806).equals(var10.getString())) {
         var10.set(S.d("29S/WndJlmq7sr44VQA=", 2119769667));
      }

      this.mode = var1.get(
         S.d("snSLDr+aw+E/ZSdUc9K9Iw==", 1169370584),
         S.d("egHk6E8wI+U=", -551336466),
         S.d("/5UDyDDesB9FFMY+", 797524231),
         S.d(
            "mZpxU7K6tg6UJ5NNNhU2fLibXgmYCJ0HOZ2Ww8FGAfdeogRz4i2NnhWui3WnrAaoeGplid7TBhAzlY75c4dQhEwvFHa12b1x5c1swZXKQihOHj33iumXmVQoWU48gTcXBmxQDxPoj0rry2DcpIeYmA3mxcBplAN7BTDTvA2TLD0kZViZ4uVNv7JtN5viR508vkVm9K9XPonN74GzHX42psF2HPbf0oNEqvpXhL6KM1s+Qg32Vq7y/mYqonTosY8jsoLXR+k/U02Hq4R2ZoAasT7u6QcXPks1wmYPovIRpfTJY10u1GdQ/YSVqW1zHYl7mVbUzLk26LyzxRtQwlI+zq3X/26TXtSREFr6rSqkdPlnrYTTx/CDHqq+jVFLsdCYUbduAecWMZa4dl+BFizAHtTXXE90ag4yIbBPr1bAB7VewMXV5qaR/bSFoS/VF8QBDYh38kDj+E3IpcaROk4cUYZn0YRMVRXumdxwrHlNxKAQsoMHyyYLDEicAu7NjDg0MjchXjpNC0GOGs0lp9JXG3iBJKDECYwj50kewKSB0VXOJbcCTXnuC0CHs1LD53JKynlZ92GoVWNWqbGBU9kH/ZZ+B7DBMSgColiBwF4Ur6QJAkzUF6M51MIlng9B0m69QA8=",
            -1099237125
         ),
         MODES
      );
      if (S.d("xdj3ykJmSJH2gJ5PV9hrSYdIpbY=", -96319464).equals(this.mode.getString())) {
         this.mode.set(S.d("9ECVDdLsA/TXe9qLWZryp03YVWcyhOXC", -938917870));
      }

      if (!Arrays.asList(MODES).contains(this.mode.getString())) {
         this.mode.set(S.d("wCVUbNn9heXYseEW", -1306918598));
      }

      var8.remove(S.d("fvEC7AAlxMz1yXwiItJngT6v", 981608668));
      var8.remove(S.d("agvSi7VoH8iJ/WE0DU/vFc3Du/At8A==", -2006093206));
      var8.remove(S.d("xOErVVU64UM=", -816688289));
      this.intaveMode = var1.get(
         S.d("BzutKeiaIR4p7aP4GTL2mg==", 145864726),
         S.d("Ha9IkJl3rCNwPv4K9hCFpp8YwwdQBQ==", 1609536934),
         S.d("J3/eOJaTOgoi+yAyoaLqaYY02X+/7cIJsLY=", 1798104778),
         S.d(
            "Fqypd1yeaPTCGTsUPxdRtMsBxkajU8tI6N9bDBMB3fhtTtDcyA1ZbyVUt29vs1tBoTT53UyhJbdJSFD6+bG0C4VMbmROLZA6AUFpxL8JVKhbxDMN7UJtLLmuXE0RFcRI9bsTNDwjxMIiYz47OpsC+AUvSMxciWIJUTeQnmuRhIgru4RC+SDsp5nl1c63i3bqPnSu3i6fyzWC3wnnsmLkoLxooDhgKL4XTcm5JAi9+cOTePuyFGHl4wRAuUuWm8Pq",
            1632410971
         ),
         INTAVE_MODES
      );
      this.requireRange = var1.get(
         S.d("iaTB+SzBuhaReQHA/6v/uA==", -1662545281),
         S.d("Aa24ifVAuQeKCVZPa9Vm+C8sKV0MYtCEv1p20ZXHTki2gTdnjovEN9AhqZNRNg==", 1072833329),
         false,
         S.d("1c+C/vCFOvW0LXJs+sm98Qpu6beGrD/XEOI+ELRv/yAovFf4Rw5OG5gCEsAQkleYbJjx/3+3xfymcuA0b6rWUnMYYKGNdGEUVEUepw==", 1362257236)
      );
      this.range = var1.get(
         S.d("37IEVof+yBiTsF1sF/wrvg==", -1659671972),
         S.d("LXmHYjk4sA3pmrc9zO5UxQBhaUZOeQ==", -1822426968),
         5.3,
         S.d("2vZBkGHoWFogKc38X6Z0QSIQ9cIA2E2Qj8ntSd3K5s/chgcKilLsBpo+FozODVM4QXMgi/uTnGE4qy+nzHBY/9SKnj0xV7rm", -670239128),
         3.0,
         12.0
      );
      this.requireWeapon = var1.get(
         S.d("TUYaLbsiOyuaJ5hbAJVajQ==", -2056900872),
         S.d("c2B58C00JxdSrgSpYIzTEm4DIV5PvdQWn34cQDUGJRAdl4nWgEl2nksC", 1358146601),
         false,
         S.d("fsyGXgJ6rfIo+ADH7ROpgwC2pEuTQELwPW8fJI9P87wTVpywUjDkMtb5NjvIlGtSutab+uHHlqhR+ErCWHnBLkGwVDVgShCxX2U7nOzI8MzwCmmypw2RDoRKdXtNzw==", 475687402)
      );
      this.requireForward = var1.get(
         S.d("wHP9og3KvP1w8bWdnea6Gg==", 1366197912),
         S.d("F4K98b22/oZRfi2eZXZW5Wiyw4tAQRxslb1P0Tz/3dHlXQeRVMI=", 53245805),
         false,
         S.d("Cv+TGs7VK0MN5lSAt5pdjiweQ8jvUWjyT4TGaz8y7zv9ZkrYRe7xEebiItVs88Ntfnsbphy0", -1521568031)
      );
      this.requireLeftClick = var1.get(
         S.d("OdG9HRBTmLygVHSaJhvjaw==", -970931753),
         S.d("xZZW1RgG9I5/r3TCu2tl+RGF7GRVTZ6sSuB2IBUy8XG7wp+3bRX+UIDWMiJFTw==", 416349930),
         false,
         S.d("CJcT27UQIlKt8mXpC7lgO4Ug+gRKp6v9y1mXoNiC4lNQuDkA0ogP67qzQgAAnx1oylWTTuwp4gsesXMqzLo=", -1774484891)
      );
      this.jadeReduce = new Recovered_2f(var1, S.d("tUS5ruWzK7w0pFlJaHcmpg==", 217147419));
      this.jumpReset = var1.get(
         S.d("X7kuUrzDpy8LfnFIE+xUsA==", 1820146319),
         S.d("C7ocpyYrOq4Sul4CO4C4/hLEKlo=", -683625426),
         true,
         S.d(
            "zxiK7nuwwYNTGMdX3dUFK75Dz8P85wNS+DtV4DE3o0Xdi2nd+ymzQ0zLcYhJdPlgGRBKFlmTNHPzfyeF0SetWdkjOn79zPu+MQdhasWcdZp7NurN3LREn36anTf/WqD9+herbxxacmFJLqaS7oCKaFNZgtXjJ3FCNX88FWkSzQJOMl8LEd28HQ==",
            -1650860029
         )
      );
      this.reduceMode = new Recovered_34(var1, S.d("w2T8HJDAECivwooNPurKPw==", 143924302));

      for (String var7 : new String[]{
         S.d("9IsRW01E0+xAC2QE5q4udahaAtI=", 1558036561),
         S.d("4fTS54oQ0iiYQRWIMpCAwCKvb8dn7NHxywCrc2j1Hook/KqGFfpwAg==", -156388647),
         S.d("/6rkpHdWoS3kq44vKSLyoJrUxJUjM3KC1rrizp39MWqqxYIg", -1495303031),
         S.d("Xpolp70g", 1201280627),
         S.d("42pUH7DApvj6p2IQNxIgkEnO", 35678804),
         S.d("/izqXlPLjz4ojihC1PyN7sppFs7oE4gI", -1208374959)
      }) {
         var8.remove(var7);
      }

      Property var13 = var8.get(S.d("kwawLpYNTmteODQi", 1095464790));
      if (var13 != null && !var13.isIntValue()) {
         var8.remove(S.d("Z/ziF8AIQcH6UHGx", -395493912));
      }

      this.chance = var1.get(
         S.d("8x6YZvV6KuqKnvuvcCkQIQ==", 2121149656),
         S.d("lxlrx2bFW4iEEVwl", -1283214745),
         100,
         S.d("UR/EOdjsKKBUM23tVI16rIoJkw2xv8q6KHo39qeIX279yO3WCXIBnIawqosutq0Qb0cAh76ONrjuoA==", 2062284046),
         0,
         100
      );
      Knockback.init();
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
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
      return Recovered_34.isAttacking() || instance != null && instance.jadeReduce.isAttacking();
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

   private void onReceivePacket(ff<?> var1) {
      ave var2 = ave.A();
      if (this.enabled.getBoolean() && nullCheck(var2) && var1 instanceof hm) {
         hm var3 = (hm)var1;
         if (var3.a() == var2.h.F()) {
            if ((this.delayHold == null || !this.delayHold.isActive()) && InboundPackets.wouldHold(var1)) {
               this.heldHits.add(var3);
            } else {
               this.skipThisHit = this.chanceRandom.nextInt(100) >= this.chance.getInt(100);
               if (this.allowed && !this.skipThisHit && !Knockback.onFire(var2.h)) {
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
         ave var1 = ave.A();
         if (nullCheck(var1) && Knockback.onFire(var1.h)) {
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
      ave var1 = ave.A();
      if (this.enabled.getBoolean() && nullCheck(var1) && this.effectiveMode() == 0) {
         if (Knockback.onFire(var1.h)) {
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
         this.reduceMode.jumpResetNow(ave.A(), false);
      }
   }

   public static void onVelocityHandled(hm var0) {
      Recovered_1c var1 = instance;
      ave var2 = ave.A();
      if (var1 == null || !var1.heldHits.remove(var0)) {
         if (var1 != null && var1.enabled.getBoolean() && !var1.skipThisHit && nullCheck(var2) && var0.a() == var2.h.F() && var1.allowedNow()) {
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

   private boolean sentThrough(ff<?> var1) {
      int var2 = this.effectiveMode();
      if (var2 == 3) {
         this.reduceMode.onPacketSend(var1);
         return false;
      } else {
         return false;
      }
   }

   public static boolean onPacketSend(ff<?> var0) {
      OwnFireballs.onSend(var0);
      Recovered_1c var1 = instance;
      return var1 != null && var1.enabled.getBoolean() && var1.allowed && !Recovered_35.isHoldingKnockback() && nullCheck(ave.A()) && var1.sentThrough(var0);
   }

   public static boolean onAttack(pk var0) {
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

   private void attack(pk var1) {
      ave var2 = ave.A();
      if (nullCheck(var2)) {
         if (this.effectiveMode() == 1) {
            if (var1 instanceof pr) {
               bew var3 = var2.h;
               if (S.d("/mHjYr8Vg6HJ9nNpRa8RHA+u", 1765627543).equals(this.intaveMode.getString())) {
                  if (var3.au > 0 && !this.isInLiquidOrWeb()) {
                     if (var3.C) {
                        var3.v *= 0.52;
                        var3.x *= 0.52;
                     } else {
                        var3.v *= 0.8;
                        var3.x *= 0.8;
                     }
                  }
               } else {
                  if (var3.au > 0 && var3.aw()) {
                     var3.v *= 0.6;
                     var3.x *= 0.6;
                     var3.d(false);
                  }
               }
            }
         }
      }
   }

   private void delayOnVelocity(hm var1) {
      InboundPackets.Hold var2 = this.delayHold;
      if (var2 == null || !var2.isActive()) {
         if (var1.b() != 0 || var1.d() != 0) {
            if (ave.A().h.C) {
               this.resetPending = true;
            } else {
               this.delayTicks = 0;
               this.delayHold = InboundPackets.hold(S.d("Wc9HT7PHMOkc7RI8NIp5W8YNaa398yEk", -230287241), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(ff<?> var1) {
                     return true;
                  }
               });
            }
         }
      }
   }

   private void delayTickEnd(boolean var1) {
      ave var2 = ave.A();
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
         if (var3 && !var2.h.I && this.allowed && !this.isInLiquidOrWeb()) {
            this.delayTicks++;
            if (this.delayTicks >= 1 && var2.h.C) {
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
         if (var3 && this.allowed && var2.h.C) {
            this.pressJump(var2);
         }
      }
   }

   private void pressJump(ave var1) {
      if (!this.isInLiquidOrWeb()) {
         int var2 = var1.t.ac.i();
         avb.a(var2, true);
         avb.a(var2);
         this.delayJumped = true;
      }
   }

   private void updateAllowed() {
      ave var1 = ave.A();
      if (!nullCheck(var1)) {
         this.allowed = false;
      } else {
         bew var2 = var1.h;
         if (!var2.bA.c) {
            this.fallDistance = Math.max(this.fallDistance, var2.O);
            if (var2.C) {
               if (this.fallDistance > 3.0) {
                  this.fallIgnoreUntil = System.currentTimeMillis() + 750L;
               }

               this.fallDistance = 0.0;
            }
         }

         this.allowed = this.whyNot(var1, var2) == null;
      }
   }

   private String whyNot(ave var1, bew var2) {
      if (Recovered_2g.isFrozen()) {
         return S.d("tpWOB2k8DnDFy5EKwjmFG1GVKp9iXYFo6otTLN1YjlISVgc4sU+ZOyLj", 1833419812);
      }

      if (Recovered_1r.isOn()) {
         return S.d("X/yyzHNQaO9ggZIXJk9cxOzCH8FJdLGQA5wpfQ6ewIghGA==", 1144283418);
      }

      if (Knockback.onFire(var2)) {
         return S.d("gjBQwPcMkDNndIBcu0hu2oXxtvlHasQMmZK6PCLpmAt4odOL", -55044265);
      }

      if (!var2.a(pe.j) && !var2.a(pe.u) && !var2.a(pe.v)) {
         if (System.currentTimeMillis() < this.fallIgnoreUntil) {
            return S.d("eSsDU6T5c5TaYyewyvWKwfpJyoFsY2poKuwdc0OIZGlRwv4NT2suiVRu9JM1Xg==", -88095033);
         }

         if (this.projectileNear(var1, var2)) {
            return null;
         }

         if (this.requireForward.getBoolean() && !var1.t.Y.d()) {
            return S.d("wEvJyZAckmNoct1pFv88aPVoU0whFyYSaEW7nnYa8vI8hasw", -80620973);
         }

         if (this.requireLeftClick.getBoolean() && this.effectiveMode() == 3 && !Mouse.isButtonDown(0)) {
            return S.d("RCp5wZi3PQppuAujewFQK8yssAUW/+3gn7MBufFKzIzoVPLZpKiY2T6fHr0=", -809385327);
         }

         if (this.requireWeapon.getBoolean()) {
            zx var3 = var2.bA();
            if (!Weapons.isWeapon(var3)) {
               return S.d("g/tTRFRUCADT6N5pBsrsncneubwP4SRYr4MlV0Q2+YrES0oTjQTgaQ==", -812092411);
            }
         }

         return this.requireRange.getBoolean() && !enemyWithin(var1, this.range.getDouble(5.3))
            ? S.d("qC8WEL0Y11g3HvF260ZpIdZIqvVh0UO3RgWqo96bxU492w==", 1594923022)
            : null;
      } else {
         return S.d("xXyVMG1rY/UU2ORZuWm0mLxoBFtjhqIrSm6SAOS6by8aDMAvo9xSXUE5TuZTR4qYfUu4P0DXZ5E=", 1328331456);
      }
   }

   private boolean projectileNear(ave var1, bew var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.projectileScannedAt < 40L && var1.f == this.projectileScannedWorld) {
         return var3 - this.projectileAt <= 500L;
      }

      this.projectileScannedAt = var3;
      this.projectileScannedWorld = var1.f;

      for (pk var6 : var1.f.f) {
         if (var6 instanceof wq && var6.v * var6.v + var6.w * var6.w + var6.x * var6.x > 0.01 && var2.g(var6) <= 4.0F
            || var6 instanceof ws && !OwnFireballs.isOurs(var6) && var2.g(var6) <= 6.0F) {
            this.projectileAt = var3;
            break;
         }
      }

      return var3 - this.projectileAt <= 500L;
   }

   private static boolean enemyWithin(ave var0, double var1) {
      for (wn var4 : var0.f.j) {
         if (var4 != var0.h && !var4.I && var4.bn() > 0.0F && !Teams.isTeammate(var0, var4) && !Bots.isBot(var0, var4) && var0.h.g(var4) <= var1) {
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
      bew var1 = ave.A().h;
      return var1.V() || var1.ab() || GameAccess.isInWeb(var1);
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
      ave var1 = ave.A();
      if (!nullCheck(var1)) {
         return false;
      }

      zx var2 = var1.h.bA();
      return var2 != null && ack.a(aci.o.B, var2) > 0;
   }

   private static void restoreJumpKey() {
      int var0 = ave.A().t.ac.i();
      boolean var1 = var0 < 0 ? Mouse.isButtonDown(var0 + 100) : var0 > 0 && Keyboard.isKeyDown(var0);
      avb.a(var0, var1);
   }

   private static boolean nullCheck(ave var0) {
      return var0.h != null && var0.f != null;
   }
}
