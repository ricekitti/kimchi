package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class Recovered_38 {
   public static final String CAT = S.d("4M0bEpa0PsxzWZYAHt+myCYEJm8=", 2020776447);
   private static Recovered_38 instance;
   public static final String[] KINDS = new String[]{
      S.d("EalvuVn10zs=", 704792318),
      S.d("/YBdqgOgkpkbAA==", -1599511166),
      S.d("5nlJt/7oYUkaF0l7", 2063115404),
      S.d("au7qFRHlLnlulXq6hRg=", -1491635366),
      S.d("4elnQksa", -812860185),
      S.d("I3UZSEf7quvNH1CH", -1076648259),
      S.d("+lc13UQiahskR8oy", -2043764871),
      S.d("hPrUBg9v", 182812010),
      S.d("v9QgIERQvcXRhC5C", 1797710128),
      S.d("pWWEwGpDTgQ=", -2099945790),
      S.d("Zl4CosvnyaeHPC7fSFizPjjlLHg/hw==", 1652003800),
      S.d("yzRVOs8UEVUeQ5QTOxvE1w==", 1603895170),
      S.d("CWnOD3JAE9Fgf57ubiGtP4QxdQbT4Ena", 1253520619),
      S.d("dJOdoo8GOTsWXiqkt7tyFVELPgPE2MSx", -434094016),
      S.d("WtOTjgyBO9Pk4dsdiCFrd/i3Fu8X4w==", 301772123),
      S.d("5jNPpc2Lt2g696rkJdInKqVVtC3EqA==", -308406868),
      S.d("OtNxln9jVf4KIh7yFb9IDwXhjSbivoUq", 1096100642),
      S.d("SqcCi9yxD85W+J8CbOhv1g==", 1322264492),
      S.d("AtU8bpst", -1222246752),
      S.d("jM4wOOW9zlqXj6whp28=", -1608336190),
      S.d("cONj7HR7VXq6y5FpyR77yJcd+h53WbHADg6O0A==", 1768032523),
      S.d("R2ckM1CtWmOZVk1CImk1yJHexeCWqkvH", 1352747365),
      S.d("Tb9lpp59YxYBdY0H9dnSmyElGtHnsA==", -854557055),
      S.d("3YxoYDR0TZVPBvwLpgJMxY+IUnbliwzGY9bAl/sc", 1919035185),
      S.d("1ARZ9oVDsHk=", -128772742),
      S.d("nP4isTnganmxYDi3w5O/Q0mYHNNTaHtAkpWAu9Jx", -661086696),
      S.d("hUnHziqnNWkJEA==", 1188431530)
   };
   public static final int BACKUPS = 2;
   private final Property enabled;
   private final Property openDelay;
   private final Property minDelay;
   private final Property maxDelay;
   private final Property closeWhenDone;
   private final Property allowManual;
   private final Property equipArmor;
   private final Property dropWorseArmor;
   private final Property sortHotbar;
   private final Property fallback;
   private final Property[] slots = new Property[9];
   private final Property[][] slotBackups = new Property[9][2];
   private final Property dropWorse;
   private final Property mergeStacks;
   private final Random random = new Random();
   private ayl seen;
   private String lastClick = "";
   private int repeats;
   private long nextAt;
   private boolean done;
   private final zw[] manual = new zw[36];
   private Object manualWorld;
   private zx[] beforeClick;

   public Recovered_38(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("GlbIeaxyEhIF5cwcZbDYyWwqLiw=", -840661062),
         S.d("ZeDLF3VzF7f2qQKmY1s=", -1588068905),
         false,
         S.d("1D7H2UrfX7kvgxQ0zWD6zQLPpMkRWFADqsizL29d8CnSwkpTU7xdzkEfKVLiIj+Yoqu2eKHrr6OZ37sTx0W5NAGTrskHTvuMumjAdphjjnH/IxYZvi5/lNt+OPM=", -986874332)
      );
      this.openDelay = var1.get(
         S.d("CkDH6aN26ZihYsO2h99r6iBYQ9A=", -2080526828),
         S.d("//tZcYHivJdc4bVHPrAdPJGzKEg=", -1396837499),
         150,
         S.d("v2+em6Iu0o3GFpLO+oonxoXkPjFuXPwWJAPM0xdp1QHvlHi41oGreLfad9VIvxn1k/SHncwJGoVtER69Z7se2uty0Trh3xBiT/C72p9k", -1958029272),
         0,
         1000
      );
      this.minDelay = var1.get(
         S.d("nG/Al1bZMx09sVNesQEZsaABSRo=", 511401515),
         S.d("uecWO5uoOZne34pAyyxIkfeY", 884628765),
         80,
         S.d("Jyj1kVWIkCaME8Ej2mkxMQCFlpByGKnbVXoUQgdDdX7eQ+qRZddzFjOJq7SQs2pnXeS5oSMHkRj0oQ==", -1628162203),
         0,
         500
      );
      this.maxDelay = var1.get(
         S.d("DwNRVafDMeg0lDpiZ+JsWdb/5s4=", -780132597),
         S.d("mTF5IhLZe7cICi7WW5LC1lMf", -992949479),
         120,
         S.d("/h7TK8n/l/JtzGFs0UKUP7IwFqngoQoYOyC9aZmJjf7Ro2IgLG4Onnfm5MxvL4W5UVDQ2QcmTSwxMA==", 753370295),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("DfBLIWXcWy4h6OqIXO6glD9DYnU=", 1913659278),
         S.d("HiKI723s1zPZ+VlzQXLKaVQ+IHl1YSDh/QL3kwN3", -421035155),
         false,
         S.d("V2atXCxbR/bhAbVw6xD667QaW/zh1oPuZFnQQ7OJKN5jWPLi7vvmmFeRLc0jsbYdXYIyIRAfSly2jGVAhe8=", 2085422749)
      );
      this.allowManual = var1.get(
         S.d("rS9E27RPo/Iw6mXiOKg7viADsl4=", -1379308238),
         S.d("BuTbWIRxKwzrEh4POFgo8Wu5cMGNooxR", -379981405),
         false,
         S.d("qaXHt8lrpAWWNFU7H9a0bCrWnGm9VatIDJM2+ap37OASleMc+EAfQt7ZMbZzHRqV2LrDvxcgeN53tWhILP1fGICBxGQ=", 1930249348)
      );
      this.equipArmor = var1.get(
         S.d("iNrtpDk49Ci39/bDyakWy0g/ZgU=", -965835793),
         S.d("Z+Q5+c00RlaUIMFVcSrW6p9bEUkoLA==", -274617286),
         true,
         S.d("TFymXqgCk4NjTvloZ8IZCQh5HTwlzIzPfh0oUTCLwo+3FzKBYPpm5GWZevFPdxFI", -185816196)
      );
      this.dropWorseArmor = var1.get(
         S.d("/zSqsIlHsFjfweALVGRcrVdMVGM=", -463470264),
         S.d("9BT/DHiIVVwZA+gDXl5byC89T3H7Bvb1GmczDyr4QY4=", -1830072777),
         false,
         S.d("qWibE7vUTTHocQ9vbNWMICqiz0wgwRpn7xpruaK1Mp1fSMzrC9FJeVPA3OQL0CprNB39hJd6JNBOidslXhXfXbWJ+9tQVXy7MoPSyH/vDNjncw/wq7iReQ==", -167733907)
      );
      this.sortHotbar = var1.get(
         S.d("FmONGmsmUtbX30uIaSolQ+8y3SE=", 1677191720),
         S.d("OED5DLNMVtsYdJlPUHcmH21QhlZpEQ==", -75649759),
         true,
         S.d("+PI99ga5tiDHtRyhDEmuvNfFKegeDrVBrJzMg05b90uyEp1cCiNF8r+4jn634kMbws5FCgjk3QcmPnL/PpL3k/sKrB1gCpgeLXwIM8bQiefQYWKInRiWcw==", 1631514927)
      );
      this.fallback = var1.get(
         S.d("tf4r8Xj8kheUghzG2GMgwA+WRQ4=", 124035118),
         S.d("v+bZwn6/VqUL2FiB5hWAbQ==", -1064649419),
         true,
         S.d("WqtHQIznGKDunuOSMBwMC3sPxdWkMmzxefGjltZnR/3oXmBtBMsij1VyIpiUIuPOO/k8WXDvpH0ELRySxvuOfU8D6wMxZdYr9o8S5Z0AaIajy/UStylwrSMYrdfAsU8y", 1427020769)
      );

      for (int var2 = 0; var2 < 9; var2++) {
         this.slots[var2] = var1.get(
            S.d("arlOt8vvns9nUJdOFLFesOnNMVY=", 1553713158),
            S.d("wpOziYhuNswqcw==", -771107144) + (var2 + 1),
            S.d("VPN7NUXVXCk=", 404875822),
            S.d("clnbZbgHofJdInIryMzokjFAa/8BABP2AefXXrMvLjYCkw==", 1420876019) + (var2 + 1) + S.d("51SS7mzoLJjwkHuNkGk=", 1315427975),
            KINDS
         );

         for (int var3 = 0; var3 < 2; var3++) {
            this.slotBackups[var2][var3] = var1.get(
               S.d("4aOYLapPYXCDDI16+0yPcg0TJgc=", 995664502),
               S.d("T7t+E+s4CLeVFw==", 249062500)
                  + (var2 + 1)
                  + S.d("I8FO5Vlhf+VuJEAXDRw=", 1021656533)
                  + (var3 == 0 ? "" : S.d("FG0=", 457937018) + (var3 + 1)),
               S.d("VWszI6MvqWQ=", 1854179729),
               S.d("0mC9x0ISOzpirEQDU2R+6ZozmOOvuyH7BdJLiNozgBpCr9bDZRouyQ==", -742327055)
                  + (var2 + 1)
                  + S.d("or1xUBRc0GvHUikygT5s1UyO/JAZmSgrFh0P7eAoExHvRY2ZnbM228xSK9poOPgPOZrgUnD0qCHot4ZsZW7ulV8oNAzJkQ==", -1995244605),
               KINDS
            );
         }
      }

      this.mergeStacks = var1.get(
         S.d("MMLMWsWvzJznyMVKKzbPhPvpGn8=", 1314599754),
         S.d("JQ7FM5Aol6p2xSgC8zxU5u0jvjxmy8x3", 518042057),
         true,
         S.d("DSnya9i8P8ZlyUvMC0NDYAx8uplS7Mn2NrmthRWSCLSAZrQ+Mx/q06kPYbs=", -1076064518)
      );
      this.dropWorse = var1.get(
         S.d("zcSF3pgrHiFcJGnO/aQqqFUGlvs=", -1899131724),
         S.d("w5B7DXQVet55qv7VLMD3TxJDU2QYqEqoi+qSUiPQ7F0=", 1397331431),
         false,
         S.d("dqCKxkXnR3rtYNGKT9gRO1ighDxHVIltlUcRgeDgzZqnpvGyHjpeBsMBTrYSVta62wsqdh9WcFdLUwpo5U8Va24ZX3iQCTG174VtlkNwNhGEXjm9uriwcXUb", 1417231495)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property openDelayProp() {
      return this.openDelay;
   }

   public Property minDelayProp() {
      return this.minDelay;
   }

   public Property maxDelayProp() {
      return this.maxDelay;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property allowManualProp() {
      return this.allowManual;
   }

   public Property equipArmorProp() {
      return this.equipArmor;
   }

   public Property dropWorseArmorProp() {
      return this.dropWorseArmor;
   }

   public Property sortHotbarProp() {
      return this.sortHotbar;
   }

   public Property fallbackProp() {
      return this.fallback;
   }

   public Property slotProp(int var1) {
      return this.slots[var1];
   }

   public Property slotBackupProp(int var1, int var2) {
      return this.slotBackups[var1][var2];
   }

   public Property dropWorseProp() {
      return this.dropWorse;
   }

   public Property mergeStacksProp() {
      return this.mergeStacks;
   }

   public static void onFrame(ayl var0) {
      Recovered_38 var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var2.h != null && var2.m == var0) {
         if (var1.enabled.getBoolean() && var0 instanceof azc && !var2.c.h()) {
            long var3 = System.currentTimeMillis();
            if (var0 != var1.seen) {
               var1.seen = var0;
               var1.done = false;
               var1.lastClick = "";
               var1.repeats = 0;
               var1.nextAt = var3 + Math.max(0, var1.openDelay.getInt(150));
            } else if (!var1.done && var3 >= var1.nextAt && var2.h.bi.p() == null) {
               int[] var5 = var1.next(var2.h);
               String var6 = var5 == null ? "" : var5[0] + S.d("5iU=", 1989159987) + var5[1] + S.d("dZs=", -36421751) + var5[2];
               var1.repeats = var6.equals(var1.lastClick) ? var1.repeats + 1 : 0;
               var1.lastClick = var6;
               if (var1.repeats >= 3) {
                  var5 = null;
               }

               if (var5 == null) {
                  var1.done = true;
                  if (var1.closeWhenDone.getBoolean()) {
                     var2.h.n();
                  }
               } else {
                  var2.c.a(var2.h.bj.d, var5[0], var5[1], var5[2], var2.h);
                  var1.nextAt = var3 + var1.delay();
               }
            }
         } else {
            var1.seen = null;
         }
      }
   }

   public static void beforeManualClick() {
      Recovered_38 var0 = instance;
      ave var1 = ave.A();
      if (var0 != null && var1.h != null && var0.enabled.getBoolean() && var0.allowManual.getBoolean() && var1.m instanceof azc) {
         zx[] var2 = var1.h.bi.a;
         var0.beforeClick = new zx[36];

         for (int var3 = 0; var3 < 36; var3++) {
            var0.beforeClick[var3] = var2[var3] == null ? null : var2[var3].k();
         }
      }
   }

   public static void afterManualClick() {
      Recovered_38 var0 = instance;
      ave var1 = ave.A();
      if (var0 != null && var0.beforeClick != null && var1.h != null) {
         zx[] var2 = var1.h.bi.a;
         var0.forgetOtherWorld(var1);

         for (int var3 = 0; var3 < 36; var3++) {
            zx var4 = var0.beforeClick[var3];
            zx var5 = var2[var3];
            if (var5 != null && (var4 == null || !sameItem(var4, var5) || var4.b != var5.b)) {
               var0.manual[var3] = var5.b();
            }
         }

         var0.beforeClick = null;
         var0.nextAt = Math.max(var0.nextAt, System.currentTimeMillis() + var0.delay());
      }
   }

   private void forgetOtherWorld(ave var1) {
      if (this.manualWorld != var1.f) {
         this.manualWorld = var1.f;
         Arrays.fill(this.manual, null);
      }
   }

   private void manualLocks(zx[] var1, boolean[] var2, boolean[] var3) {
      this.forgetOtherWorld(ave.A());
      boolean var4 = this.allowManual.getBoolean();

      for (int var5 = 0; var5 < 36; var5++) {
         if (this.manual[var5] != null) {
            if (var4 && var1[var5] != null && var1[var5].b() == this.manual[var5]) {
               var2[var5] = true;
               if (var5 < 9) {
                  var3[var5] = true;
               }
            } else {
               this.manual[var5] = null;
            }
         }
      }
   }

   private long delay() {
      int var1 = Math.min(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      int var2 = Math.max(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      return var1 + (var2 > var1 ? this.random.nextInt(var2 - var1 + 1) : 0);
   }

   private static int window(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private int[] next(wn var1) {
      zx[] var2 = var1.bi.a;
      boolean[] var3 = new boolean[36];
      boolean[] var4 = new boolean[9];
      this.manualLocks(var2, var3, var4);
      if (this.equipArmor.getBoolean()) {
         int[] var5 = this.armorStep(var1, var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      if (this.sortHotbar.getBoolean()) {
         int[] var6 = this.hotbarStep(var2, var3, var4);
         if (var6 != null) {
            return var6;
         }
      }

      if (this.mergeStacks.getBoolean()) {
         int[] var7 = this.mergeStep(var2, var3, var4);
         if (var7 != null) {
            return var7;
         }
      }

      return this.dropWorse.getBoolean() ? this.dropStep(var2, var3, var4) : null;
   }

   private int[] armorStep(wn var1, zx[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = 5 + var4;
         zx var6 = var1.bi.b[3 - var4];
         float var7 = armorScore(var6, var4);
         int var8 = -1;
         float var9 = var7;

         for (int var10 = 0; var10 < 36; var10++) {
            float var11 = var3[var10] ? 0.0F : armorScore(var2[var10], var4);
            if (var11 > var9 + 1.0E-4F) {
               var9 = var11;
               var8 = var10;
            }
         }

         if (var8 >= 0) {
            if (var6 == null) {
               return new int[]{window(var8), 0, 1};
            }

            if (this.dropWorseArmor.getBoolean()) {
               return new int[]{var5, 1, 4};
            }

            if (hasEmptySlot(var2, var3)) {
               return new int[]{var5, 0, 1};
            }
         }
      }

      return null;
   }

   private static boolean hasEmptySlot(zx[] var0, boolean[] var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (var0[var2] == null && !var1[var2]) {
            return true;
         }
      }

      return false;
   }

   private int[] hotbarStep(zx[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[9];

      for (int var5 = 0; var5 < 9; var5++) {
         var4[var5] = var3[var5] ? S.d("zlSmlywMrxo=", -434269459) : this.slots[var5].getString();
      }

      for (int var17 = 0; var17 < 9; var17++) {
         String var6 = var4[var17];
         if (!S.d("eiF0gGW1HDs=", 182308915).equals(var6)) {
            float var7 = this.slotValue(var1[var17], var17);
            int var8 = -1;
            float var9 = var7;

            for (int var10 = 0; var10 < 36; var10++) {
               if (var10 != var17
                  && !var2[var10]
                  && var1[var10] != null
                  && (var10 >= 9 || !var3[var10])
                  && (var10 >= 9 || S.d("jBeyuu7TEiM=", -357364313).equals(var4[var10]) || !(this.value(var1[var10], var4[var10]) > 0.0F))) {
                  float var11 = this.slotValue(var1[var10], var17);
                  if (var11 > var9 + 1.0E-4F) {
                     var9 = var11;
                     var8 = var10;
                  }
               }
            }

            if (var8 >= 0) {
               return new int[]{window(var8), var17, 2};
            }

            zx var18 = var1[var17];
            if (var18 != null && var7 > 0.0F && var18.d() && var18.b < var18.c()) {
               int var19 = var18.c() - var18.b;
               int var12 = -1;
               boolean var13 = false;

               for (int var14 = 0; var14 < 36; var14++) {
                  if (var14 != var17
                     && !var2[var14]
                     && var1[var14] != null
                     && (var14 >= 9 || !var3[var14] && (S.d("z8Z3onrbQLU=", 2046940036).equals(var4[var14]) || !(this.value(var1[var14], var4[var14]) > 0.0F)))
                     && sameItem(var18, var1[var14])) {
                     boolean var15 = var1[var14].b <= var19;
                     boolean var16 = var12 < 0
                        || var15 && !var13
                        || var15 == var13 && var14 >= 9 && var12 < 9
                        || var15 == var13 && var14 >= 9 == var12 >= 9 && var1[var14].b > var1[var12].b;
                     if (var16) {
                        var12 = var14;
                        var13 = var15;
                     }
                  }
               }

               if (var12 >= 0) {
                  return new int[]{window(var12), 0, 1};
               }
            }
         }
      }

      return null;
   }

   private int[] mergeStep(zx[] var1, boolean[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         zx var5 = var1[var4];
         if (var5 != null && !var3[var4] && var5.d() && var5.b < var5.c()) {
            for (int var6 = var4 + 1; var6 < 9; var6++) {
               zx var7 = var1[var6];
               if (var7 != null && !var3[var6] && var7.b < var7.c() && sameItem(var5, var7)) {
                  return new int[]{window(var6), 0, 1};
               }
            }
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         zx var9 = var1[var8];
         if (var9 != null && !var3[var8] && var9.d() && var9.b < var9.c()) {
            for (int var10 = 9; var10 < 36; var10++) {
               if (var1[var10] != null && !var2[var10] && sameItem(var9, var1[var10]) && var1[var10].b <= var9.c() - var9.b) {
                  return new int[]{var10, 0, 1};
               }
            }
         }
      }

      return null;
   }

   private static boolean sameItem(zx var0, zx var1) {
      return var0.b() == var1.b() && (!var0.f() || var0.i() == var1.i()) && zx.a(var0, var1);
   }

   private int[] dropStep(zx[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[]{
         S.d("bmOHBTMnibQxEQ==", -892243707),
         S.d("bD5PiS293xDMOPXp4sI=", -1946492221),
         S.d("40cdkZ+V", 1585728697),
         S.d("alqaVFDlUjfEEmhA", 1658181366),
         S.d("nS6OmoeO", -1814696565)
      };

      for (String var8 : var4) {
         int var9 = -1;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < 36; var11++) {
            float var12 = this.value(var1[var11], var8);
            if (var12 > var10) {
               var10 = var12;
               var9 = var11;
            }
         }

         if (var9 >= 0) {
            for (int var13 = 0; var13 < 36; var13++) {
               if (var13 != var9 && !var2[var13] && (var13 >= 9 || !var3[var13])) {
                  float var14 = this.value(var1[var13], var8);
                  if (var14 > 0.0F && var14 < var10) {
                     return new int[]{window(var13), 1, 4};
                  }
               }
            }
         }
      }

      return null;
   }

   private float slotValue(zx var1, int var2) {
      String var3 = this.slots[var2].getString();
      if (S.d("lmB+kw6GfnI=", -1197172332).equals(var3)) {
         return 0.0F;
      }

      float var4 = this.value(var1, var3);
      if (var4 > 0.0F) {
         return var4;
      }

      float var5 = 1.0E-4F;

      for (Property var9 : this.slotBackups[var2]) {
         String var10 = var9.getString();
         if (!S.d("Gmcw0Mkko9A=", 995403877).equals(var10)) {
            float var11 = score(var1, var10);
            if (var11 > 0.0F) {
               return var11 * var5;
            }
         }

         var5 *= 0.01F;
      }

      return 0.0F;
   }

   private float value(zx var1, String var2) {
      float var3 = score(var1, var2);
      if (!(var3 > 0.0F) && this.fallback.getBoolean() && var1 != null) {
         if (S.d("ujxJr4URDkbpSA==", 11058492).equals(var2)) {
            return score(var1, S.d("RKR8N6SiYzHI+md+", -2115449487)) * 0.01F;
         } else if (S.d("iHptboL7oLdAtkkrdvRurbJMdXifuA==", 1733251708).equals(var2)) {
            return score(var1, S.d("UnHiIH7htAF4mKK9zPaKHJLxP9DFqhtn", -407840053)) * 0.01F;
         } else {
            return S.d("A9QHdldLM4Zfy7K6iW+htFM5pqbMEHF9", 188145643).equals(var2)
               ? score(var1, S.d("XD+s0E22RkWU0dYrXl5Y2l47UUyXHQ==", -464971678)) * 0.01F
               : 0.0F;
         }
      } else {
         return var3;
      }
   }

   private static float score(zx var0, String var1) {
      if (var0 != null && var0.b() != null) {
         zw var2 = var0.b();
         int var3 = var0.b;
         if (S.d("kptZmniJ6g/cFw==", 77539871).equals(var1)) {
            return var2 instanceof aay ? damage(var0) : 0.0F;
         }

         if (S.d("VjC4Fc5KGliYbbs1", -996326674).equals(var1)) {
            return !(var2 instanceof aay) && !(var2 instanceof za) ? 0.0F : damage(var0);
         }

         if (S.d("jwis3uyZSqjRnPEfo7U=", -1891770550).equals(var1)) {
            return var2 instanceof aag ? tool(var0, afi.b) : 0.0F;
         }

         if (S.d("9bRQrfv7", -1001299414).equals(var1)) {
            return var2 instanceof yl ? tool(var0, afi.r) : 0.0F;
         }

         if (S.d("1i76LdDhh7oMdoZA", -1573317758).equals(var1)) {
            return var2 instanceof aaq ? tool(var0, afi.d) : 0.0F;
         }

         if (S.d("HEoba6h/XM/KG/cv", 1815865016).equals(var1)) {
            return var2 == zy.be ? 1.0F + level(aci.r, var0) + durability(var0) : 0.0F;
         }

         if (S.d("MXzuPFOz", 346756608).equals(var1)) {
            return var2 instanceof yt ? 1.0F + level(aci.v, var0) + 0.5F * level(aci.w, var0) + 0.5F * level(aci.x, var0) + durability(var0) : 0.0F;
         }

         if (S.d("KXNVTjQpoxwbf6nt", -1524447660).equals(var1)) {
            return placeable(var0) ? var3 : 0.0F;
         }

         if (S.d("PZlCigNXtDc=", 1674925277).equals(var1)) {
            return block(var0) == afi.L ? var3 : 0.0F;
         }

         if (S.d("Not1UgV2CQlH4BmPOVBwuDEExWGwoQ==", -1438510783).equals(var1)) {
            return var2 == zy.bu ? var3 : 0.0F;
         }

         if (S.d("wzR0nIaCeh7chaoMbkj5oA==", -208595954).equals(var1)) {
            return var2 == zy.bL ? var3 : 0.0F;
         }

         if (S.d("UZekiVEBlKxOVsKEB7RrDHzmRRTUIN4g", 764508692).equals(var1)) {
            return var2 == zy.ao ? var3 + (var0.i() == 1 ? 100.0F : 0.0F) : 0.0F;
         }

         if (S.d("NMoJu4oUL+y826JTW6HiGdr2lles+IjX", -1707311692).equals(var1)) {
            return var2 == zy.ax ? 1.0F : 0.0F;
         }

         if (S.d("QzsTZ7TQMME+DDxNEyC/9nL+Sb+0EQ==", 1899172176).equals(var1)) {
            return var2 == zy.ay ? 1.0F : 0.0F;
         }

         if (S.d("FNd0RZFD9PKinQari9ZYrQYsSxQjNw==", -1627040514).equals(var1)) {
            return var2 == zy.aR ? 1.0F + durability(var0) : 0.0F;
         }

         if (!S.d("7gi7Jd0hLObYlw3BVCzvlImSflblfjHW", 1244534887).equals(var1)) {
            if (S.d("WFV1EgGlwhaqm4AojMJvkg==", 81078824).equals(var1)) {
               return var2 == zy.y ? 1.0F + 10.0F * level(aci.o, var0) : 0.0F;
            } else if (S.d("GeXojC/x", 178904097).equals(var1)) {
               return block(var0) == afi.W ? var3 : 0.0F;
            } else if (S.d("nanybDWEuqzGKkDDBMg=", 1634116956).equals(var1)) {
               return block(var0) == afi.au ? var3 : 0.0F;
            } else if (S.d("llUzVuh9Wt5qa6gdK9miFXLyRbt4w/rRilVDow==", -1252717448).equals(var1)) {
               return potion(var0, pe.h.H, pe.l.H);
            } else if (S.d("nYSblHsU2NXX/pP+FtV744zPH5DI/qHv", 1710892938).equals(var1)) {
               return potion(var0, pe.c.H, -1);
            } else if (S.d("Th4CDiFrRhCqkL5WY8H9YVmgr/UPvw==", -1252812696).equals(var1)) {
               return potion(var0, pe.j.H, -1);
            } else if (S.d("NCUtD2G0QtEK+XWOVbMffPS2Mc960jpVLjngGptQ", 1486875493).equals(var1)) {
               return potion(var0, pe.g.H, -1);
            } else if (S.d("TYo4TIZBEno=", 2111815237).equals(var1)) {
               return var2 == zy.A ? 1.0F : 0.0F;
            } else if (S.d("X0dDfrkqX1+Z9qPcUChdeFTHhUNqjxXAMOek2eYg", 1773522480).equals(var1)) {
               return var2 == zy.d ? 1.0F + durability(var0) : 0.0F;
            } else if (S.d("bk3IsO0mZTjosg==", -589736555).equals(var1)) {
               return block(var0) == afi.ae ? var3 : 0.0F;
            } else {
               return 0.0F;
            }
         } else {
            return var2 != zy.aD && var2 != zy.aP ? 0.0F : var3;
         }
      } else {
         return 0.0F;
      }
   }

   private static float damage(zx var0) {
      float var1 = 0.0F;

      for (qd var3 : var0.B().get(vy.e.a())) {
         var1 += (float)var3.d();
      }

      return var1 + 1.25F * level(aci.l, var0) + 0.5F * level(aci.p, var0) + 0.2F * level(aci.o, var0) + durability(var0);
   }

   private static float tool(zx var0, afh var1) {
      float var2 = var0.a(var1);
      int var3 = level(aci.r, var0);
      if (var2 > 1.0F && var3 > 0) {
         var2 += var3 * var3 + 1;
      }

      return var2 + durability(var0);
   }

   private static float armorScore(zx var0, int var1) {
      if (var0 != null && var0.b() instanceof yj && ((yj)var0.b()).b == var1) {
         yj var2 = (yj)var0.b();
         return var2.c
            + 1.25F * level(aci.c, var0)
            + 0.4F * (level(aci.g, var0) + level(aci.f, var0) + level(aci.d, var0))
            + 0.25F * level(aci.j, var0)
            + 0.1F * level(aci.t, var0)
            + durability(var0);
      } else {
         return 0.0F;
      }
   }

   private static float durability(zx var0) {
      return !var0.e() ? 0.0F : 0.01F * (1.0F - (float)var0.h() / Math.max(1, var0.j()));
   }

   private static int level(aci var0, zx var1) {
      return var0 == null ? 0 : ack.a(var0.B, var1);
   }

   private static afh block(zx var0) {
      return var0.b() instanceof yo ? ((yo)var0.b()).d() : null;
   }

   private static boolean placeable(zx var0) {
      afh var1 = block(var0);
      return var1 != null
         && var1.d()
         && var1.t().a()
         && !(var1 instanceof agr)
         && var1 != afi.W
         && var1 != afi.ae
         && var1 != afi.cg
         && var1 != afi.bQ
         && var1 != afi.ai
         && var1 != afi.al
         && var1 != afi.am
         && var1 != afi.bX
         && var1 != afi.ac
         && var1 != afi.cE;
   }

   private static float potion(zx var0, int var1, int var2) {
      if (!(var0.b() instanceof aai)) {
         return 0.0F;
      }

      List var3 = ((aai)var0.b()).h(var0);
      if (var3 == null) {
         return 0.0F;
      }

      float var4 = 0.0F;

      for (pf var6 : var3) {
         if (var6.a() == var1 || var2 >= 0 && var6.a() == var2) {
            float var7 = 10.0F * (var6.c() + 1) + var6.b() / 1200.0F - (aai.f(var0.i()) ? 0.5F : 0.0F);
            var4 = Math.max(var4, var7);
         }
      }

      return var4;
   }
}
