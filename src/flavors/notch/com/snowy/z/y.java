package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class y extends Mod {
   private static y instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("8scPSfStIX+lwZFHXpw1yyTY", 135162581),
      S.d("GPWSsmqlRcdI4iq95aJw6gWGQth+VXkrNn2YHHYQHDc=", 642345555),
      S.d("+eXFDUYFkNXNLWzY", 813072589),
      S.d("I3pO9RMRKnxrLw==", 1029569112),
      S.d("VLicZIpa64/J5w==", 326131434),
      S.d("fkjPc48Djmpx9w==", -1164072390),
      S.d("QfmHm5HjD2/HBapW", 502033638),
      S.d("7XP3GHWSQ0xrV/TEEhs=", 1320663041),
      S.d("3Cw63cVex6tMn3i4DY8=", 274326894),
      S.d("UdEp0bq/rCwb7E+4WUJGyUMROy09Pru+lcdO/w==", -1232888839)
   };
   private static final String[] SLOTS = new String[]{
      S.d("HQ5TCl3PoH9pyz2TolUWuA==", 1104119220),
      S.d("Pa0=", -1059663175),
      S.d("Njk=", 450060202),
      S.d("atQ=", -2036003912),
      S.d("rN8=", -937285059),
      S.d("AWw=", 74520504),
      S.d("sxw=", 2005769542),
      S.d("tC0=", 2033899405),
      S.d("OhI=", -182222064),
      S.d("sQ4=", 781579015)
   };
   private final List<y.Entry> entries = new ArrayList<>();
   private final Property purchaseDelay;
   private long[] lastBuy;
   private boolean[] keyWas;
   private final Deque<int[]> queue = new ArrayDeque<>();
   private long nextClickAt;

   public y(Configuration var1) {
      super(
         var1,
         S.d("n/jESLCxA6Af8mYnuMDB4COw", 1044546421),
         S.d("XZGd2mDZVv2JWm7IiX0=", 1417848122),
         S.d("F8cLvEANcUhSGf3hUki20L0VnP7Inkw+jkijXsFDqiDp+w+R0J6zRX+fJxrGOg5hxNM6ObK5c0UdRitgBWfUPvLulyAuNVdw7lQJMQ/G", -1974813977)
      );
      this.partOf(Recovered_1k.master(var1));
      instance = this;
      this.purchaseDelay = this.num(
         S.d("WQCdoCeyyQQ/SUi6", 730027230),
         S.d("bP0SWyg350IrmFqGeVfAK9DoDEMjS398zsFjFQ==", 1308353633),
         100,
         50,
         400,
         S.d("KW+9pw==", -2139755396),
         S.d("MovJIRAhdmUv4dH9oeqIcY0jKBAj7KnQfjRRe0lleYd205OMRPgyYnawmwwvsKT+pKHbaS6EPZnHukEX8Y6IvTYljDK9cw==", 1463942636)
      );
      this.add(S.d("Un2uymfrhNs=", -1983248969), false, block(afi.L));
      this.add(S.d("1aFtECm9y4QFZMBVkKrgmH+GImmDDA==", -1747226009), false, zy.q);
      this.add(S.d("D6wF6fO2Cfh+BodH9N+204q39QU=", 1775909938), false, zy.l);
      this.add(S.d("hI9dANyhHYI0GYoxaEV6zIcUDZLhbWmgpAs=", -750302243), false, zy.u);
      this.add(S.d("lBMLKnaHwYl9ohKhntC0r379JAzRM+NW91JpQZxQ", -1970507761), false, zy.y);
      this.add(S.d("GbJUhm586TtBo3+fOvGLtJLDFbM0K4gU", -2037708994), false, zy.ao);
      this.add(S.d("0cK/ymz/1mHsD8WHkpKUbw==", 798103592), false, zy.bL);
      this.add(S.d("4UEWsbBE", 1360508461), false, block(afi.W));
      this.add(S.d("fWEADrLcOq9/6/joXGDnmU0KFGKjgQ==", -657713283), false, zy.bu);
      this.add(S.d("3OFSL5wYM/88bZub", -957165633), false, zy.g);
      this.add(S.d("9hMzij/e2jJmOZEPMcU=", -2126526287), false, zy.o, zy.s, zy.b, zy.D, zy.w);
      this.add(S.d("boHQSCVh", -975732890), false, zy.p, zy.t, zy.c, zy.E, zy.x);
      this.add(S.d("anuW94XR0rboafIh", -946379891), false, zy.be);
      this.add(S.d("BW7JFbqUeR9IZbMzrGzunqQLfdRc3jzGN9Z7EkCV", -1215235746), false, zy.X);
      this.add(S.d("FAijSJzus0eukuW+2WOfDAeaFq8=", 992924635), false, zy.ab);
      this.add(S.d("hWesqzCycqk52tykJT0tQX76nesZB1LxJTo=", -1034981812), false, zy.af);
      this.add(S.d("RHu81DjncK1Q8KtBCre/srqC", 1728601627), true, zy.l);
      this.add(S.d("mTunmyCAYiPDUILiaWB6IDk1juU=", -2057292808), true, zy.Z);
      this.add(S.d("xgZjsqD2QLDimiIgYGeteTCnI3q/06TutyK+PQ==", 1707038179), true, zy.b);
      this.add(S.d("bhKhCa9vQPomxg==", -938889406), true, zy.D);
      this.add(S.d("IJRJzK4Ar/vHHsiy/5KAc/ZYah/NIaVSGkO3P95x", 876643044), true, zy.af);
      this.lastBuy = new long[this.entries.size()];
      this.keyWas = new boolean[this.entries.size()];
   }

   private static zw block(afh var0) {
      return zw.a(var0);
   }

   private void add(String var1, boolean var2, zw... var3) {
      y.Entry var4 = new y.Entry(var1, var2, var3);
      var4.key = this.key(
         var1,
         var1 + S.d("tw4g7u05FIs=", 184421326),
         0,
         S.d("1gGzpXXM5Ws=", 558492907) + var1 + S.d("yps++jDsbMWOgPz70mZR6Z8l241L/Xaq0MHwWQS8wU0O4NEe9arXpdEpjVCY9OW7", -518985747)
      );
      var4.slot = this.mode(
         var1,
         var1 + S.d("1TuNPaZh++aQcg==", -1265011623),
         S.d("uS84gOpZfqV5vZ5/zfKN4A==", 843997137),
         SLOTS,
         S.d(
            "yrsoVOTswjJS94tsw2F0O/g8V9rn6A2Jc+OAigPzrRu+D/ce4Mg3R0oARNFzRTFo1N1V0Q9iXv2WeWegk1n+qwcvwrNJIa+5gwdQmPTc5dmUNuQ9Py6dPm9hIQKww9zfQ8+uEc29JIUPrcfW2PJT9AIQiV2LBZXRq4AzQj0rSXlgqTiMebIdMr4Rv+/HDYnI",
            329919465
         )
      );
      if (!var2) {
         var4.turbo = this.bool(
            var1,
            var1 + S.d("8bSTsF3ysc33i3Af", 941252887),
            false,
            S.d(
               "pR+wKO8QHIv/k3VALDi+WHBdsoWBLIut1s8CwibhYgeBvjVKnY95BvWblcpW1QB2rQEMnVOndjyTw72S5G7HO5cl2QuzQjk1QQ5nvWVrWMLuHlPOUhqgx5oaZu2uHF93ao0HJ4UM",
               2003544502
            )
         );
      }

      this.entries.add(var4);
   }

   public static void onFrame(ayl var0) {
      y var1 = instance;
      if (var1 != null) {
         ave var2 = ave.A();
         boolean var3 = var1.on() && var2.h != null && var0.h instanceof xo && BedWarsGame.running();
         og var4 = var3 ? ((xo)var0.h).e() : null;
         if (var3 && isShop(var4)) {
            xo var16 = (xo)var0.h;
            boolean var6 = title(var4).contains(S.d("PlTrHqfe/n+EQ95827um+w==", 149518367));
            int var7 = var4.o_();
            long var8 = System.currentTimeMillis();

            for (int var10 = 0; var10 < var1.entries.size(); var10++) {
               y.Entry var11 = var1.entries.get(var10);
               boolean var12 = Mod.keyDown(var11.key.getInt(0));
               boolean var13 = var12 && !var1.keyWas[var10];
               var1.keyWas[var10] = var12;
               if (var11.upgrade == var6 && var12) {
                  boolean var14 = var11.turbo != null && var11.turbo.getBoolean();
                  if ((var14 || var13) && var8 - var1.lastBuy[var10] >= (var11.upgrade ? 300L : 90L)) {
                     int var15 = findSlot(var4, var7, var11);
                     if (var15 >= 0) {
                        var1.lastBuy[var10] = var8;
                        var1.queue.offer(new int[]{var15, quickslot(var11.slot.getString())});
                     }
                  }
               }
            }

            if (var8 >= var1.nextClickAt && !var1.queue.isEmpty()) {
               int[] var17 = var1.queue.poll();
               if (var17[1] < 0) {
                  var2.c.a(var16.d, var17[0], 2, 3, var2.h);
               } else {
                  var2.c.a(var16.d, var17[0], var17[1], 2, var2.h);
               }

               var1.nextClickAt = var8 + var1.purchaseDelay.getInt(100);
            }
         } else {
            for (int var5 = 0; var5 < var1.entries.size(); var5++) {
               var1.keyWas[var5] = Mod.keyDown(var1.entries.get(var5).key.getInt(0));
            }

            var1.queue.clear();
         }
      }
   }

   private static int findSlot(og var0, int var1, y.Entry var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         zx var4 = var0.a(var3);
         if (var4 != null && var2.icons.contains(var4.b())) {
            return var3;
         }
      }

      return -1;
   }

   private static int quickslot(String var0) {
      if (var0 != null && !S.d("dwLaNKYmRce6nVcmFL3BeA==", 1023985890).equals(var0)) {
         try {
            return Integer.parseInt(var0) - 1;
         } catch (NumberFormatException var2) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private static boolean isShop(og var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = title(var0);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static String title(og var0) {
      return a.a(var0.f_().c()).toLowerCase(Locale.ROOT);
   }

   private static final class Entry {
      final String name;
      final boolean upgrade;
      final Set<zw> icons;
      Property key;
      Property slot;
      Property turbo;

      Entry(String var1, boolean var2, zw... var3) {
         this.name = var1;
         this.upgrade = var2;
         this.icons = new HashSet<>(Arrays.asList(var3));
      }
   }
}
