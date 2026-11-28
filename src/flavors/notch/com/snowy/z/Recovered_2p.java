package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.AboveNametag;
import com.snowy.util.Conditions;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class Recovered_2p {
   public static final String CAT = S.d("k7sKim5Uh5cNTRATChcniBCHcBUkEMG6jLOQruXh", 1905862690);
   private static final String NAME = S.d("UW9DhW5qn3JS0cRsQwxCcgCB", -1001836913);
   private static final int CHAT_ID_BASE = 1390739456;
   private static final double SHOP_RANGE = 3.5;
   private static Recovered_2p instance;
   private final Property enabled;
   private final Property diamonds;
   private final Property emeralds;
   private final Property ignoreTeammates;
   private final Property timeout;
   private final Property popupCard;
   private final Map<String, Recovered_2p.Tally> tallies = new HashMap<>();
   private volatile boolean inGame;
   private int nextChatId;
   private final Property showCarried;
   private final Property nametagPos;
   private static final String POS_INLINE = S.d("jQpnRlieOUmlDRv7", 1077378438);
   private static final String POS_ABOVE = S.d("hH0LYZhvt6uCkw==", 1440917649);
   private final Map<String, int[]> carrying = new HashMap<>();
   private static final double STASH_RANGE = 3.5;
   private final Map<Integer, double[]> freshItems = new HashMap<>();
   private final Set<Integer> judgedItems = new HashSet<>();
   private int ticks;

   public Recovered_2p(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("0/bPXTnVy5t2I/lpwGi+wa+5LMc7vsPWLIcRBrcU", -1201930685),
         S.d("Ad5zJySgsldZmH0PZnQ=", -816041642),
         true,
         S.d("gE02KbuSxOxznqti1PwfyI9KBIATPTzkwurqkfH+w2cwxrme82LoEVfJdxPl6iSH+3YbIRJ78FNDe5bKgWJRJ3Svvh6ztUbg3tWDzPZv006f4CCIHe0kMcYrLoonodXC", 1933614661)
      );
      this.diamonds = var1.get(
         S.d("5JDmXIEr3Ad8DjNRvHk6WY2Q9qV6o58zaAVtbeZq", -383890592),
         S.d("0tmli7rfLi+go4YV0BzHIg==", -1105894125),
         true,
         S.d("JQsi6dWyOfXITCJM9P95aGQrWHAfHokysfsRJOOjAh8=", -1518984586)
      );
      this.emeralds = var1.get(
         S.d("yo+plAvCxWHIvLDTHD3d2LUbxyPRpHVipd9V6Kr2", 652767186),
         S.d("XgCw08bKqp0eTtkv0EYNFg==", 1349883680),
         true,
         S.d("aRqZcDlge4KQteNw4nHqQWqiOXbUB9YMNs552QrgfDo=", 1001780952)
      );
      this.ignoreTeammates = var1.get(
         S.d("bMjbK6zy/pcDPNe1ijNWqJiDMHeNDaA0Vs/fo/8J", -80527895),
         S.d("5x9gRst1qP2EtqpEWySH6uaS4zkl5ADgvlQKEk7Zymg=", 866452025),
         false,
         S.d("nkgmhnNKzK15DwIP39S3Ny7ThjiUOWJJhq40o/g/Oj5iBkHjeeNluxz5IwK+y5ouMhDPDA==", 84881492)
      );
      this.timeout = var1.get(
         S.d("ZG6npxe7D+Wjxl2vf9Y7f5sQ0/kaR62qVa9oR2Hv", -1927904471),
         S.d("J3tLK7ydrH3ORcVjsoYzDNlBFoucSrMo9cToJ5J2tcDOng==", -33412352),
         30,
         S.d("uPiwW5pNYNuZpW1UvtHwyBzw8A6SgoM6WHtDoS+DEXZNv5eknLB45SS9ORGafFZdn1YNx4bLUIhiIoiW3TUViQxbqKAwuPWAVtNo40KK", -112137475),
         5,
         120
      );
      this.popupCard = var1.get(
         S.d("WSkG/ze9KwZWpp3jX/OMAjfbKZz7oBphFDyKjaNp", -1391826807),
         S.d("HK2SZXWOTBRCNACTeR6XiRXIJr0=", 1151528091),
         false,
         S.d("jIT/AJiZ60kO/y6SQ9/5Ns4qMaSzXnZqiFlvsMFTKmKJEMSVD8QhyfLg+WdnIw==", -1156954124)
      );
      this.showCarried = var1.get(
         S.d("oX1B2Q6eBaJzam2KyBPXftWOZUHs+RsiCgH4Uvl0", 1953457044),
         S.d("evuZDHUz3SpN1U2ODiWoyHDBw7sxXxlmXuMJg8fIPdQ=", 405184162),
         true,
         S.d("abEJcx4HTM8wWZUT7aDINDUyjXR3kgVDEq7iR7GHEXIXbxODEcp1FCOmo7qHTl+z9bS3eC9NXoZfQIJ9iYKaVdJQmAkuO5pO96ILVQ==", 1840378945)
      );
      this.nametagPos = var1.get(
         S.d("qG9dM5Bt79+e5UN50agAqpB6d8ltrK1rMuRVcM9M", 1427499290),
         S.d("OGLMN/bSvPkhvwlbuwoT2y4FxWG4o5VPf/91ZDHIu0I=", 60942994),
         S.d("baNlkqf1YiG58Esb", -959499471),
         S.d(
            "xoCYbIQriZG9wqgMzC5ltrUQpYCnkGMSQsieBeFXjM+TjPADX5OQA8cJqUnwOiiXan4l1eI7YUpzxkKF+NCMJ/NAV5iHf5YcWztYyHlDpKTVur7VermKoj0eSLDqFEYsrxMYG8zFmqGgTLd1JEzr48zyakgKRYo1R2KuxKN6YgvQ5m1uh9f8u6TrbUWEPA==",
            -544229002
         ),
         new String[]{S.d("vgjRaXdiqFvQYQ+H", -1887119532), S.d("ylSWEyKHPr2aJQ==", -1720429818)}
      );
   }

   public static boolean inNametags() {
      Recovered_2p var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.showCarried.getBoolean() && !var0.carrying.isEmpty();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("dsFZfFk5KmxzGQ==", 1543630343).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("GxDM6FLzvjQ7ZQ==", -1203113511).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(wn var0, List<AboveNametag.Part> var1) {
      Recovered_2p var2 = instance;
      if (var2 != null && var2.active() && var2.showCarried.getBoolean() && var2.inGame) {
         int[] var3 = var2.carrying.get(var0.e_());
         if (var3 != null) {
            if (var3[0] > 0) {
               var1.add(new AboveNametag.Part(zy.i, S.d("edSLRA==", -1388068405) + var3[0]));
            }

            if (var3[1] > 0) {
               var1.add(new AboveNametag.Part(zy.bO, S.d("XeoM+A==", -439359964) + var3[1]));
            }
         }
      }
   }

   public Property showCarriedProp() {
      return this.showCarried;
   }

   public Property nametagPosProp() {
      return this.nametagPos;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1k.on();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property timeoutProp() {
      return this.timeout;
   }

   public Property popupCardProp() {
      return this.popupCard;
   }

   public static void onCollect(hy var0) {
      Recovered_2p var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.active() && var1.inGame && var2.f != null && var2.h != null) {
         pk var3 = var2.f.a(var0.a());
         pk var4 = var2.f.a(var0.b());
         if (var3 instanceof uz && var4 instanceof wn) {
            zx var5 = var3.H().f(10);
            if (var5 != null && var5.b > 0) {
               zw var6 = var5.b();
               if (var6 == zy.i && var1.diamonds.getBoolean() || var6 == zy.bO && var1.emeralds.getBoolean()) {
                  wn var7 = (wn)var4;
                  if (!var1.ignoreTeammates.getBoolean() || var7 != var2.h && !Teams.isTeammate(var2, var7)) {
                     var1.add(var2, var7, var6, var5.b);
                  }
               }
            }
         }
      }
   }

   private void add(ave var1, wn var2, zw var3, int var4) {
      long var5 = System.currentTimeMillis();
      String var7 = var2.e_() + S.d("MZs=", -289560307) + zw.b(var3);
      Recovered_2p.Tally var8 = this.tallies.get(var7);
      if (var8 == null || var8.closed || var5 - var8.lastAt > this.timeout.getInt(30) * 1000L) {
         var8 = new Recovered_2p.Tally(var2.e_(), var3, 1390739456 + (this.nextChatId++ & 65535));
         this.tallies.put(var7, var8);
      }

      var8.count += var4;
      var8.lastAt = var5;
      print(var1, var2, var8);
      if (this.popupCard.getBoolean()) {
         boolean var9 = var3 == zy.i;
         String var10 = var8.count
            + S.d("MMg=", -910615143)
            + (var9 ? S.d("L1OpPoBSDWIgeHTQFds=", 1230804698) : S.d("IQXu5YybJrY9N8wyIE8=", -733185245))
            + (var8.count == 1 ? "" : S.d("pho=", 1815106645));
         boolean var11 = var2 == var1.h || Teams.isTeammate(var1, var2);
         Snowy.instance.getModuleHud().pushCard(var2.e_(), var10, var11);
      }

      int[] var12 = this.carrying.get(var2.e_());
      if (var12 == null) {
         var12 = new int[5];
         this.carrying.put(var2.e_(), var12);
      }

      var12[var3 == zy.i ? 0 : 1] = var12[var3 == zy.i ? 0 : 1] + var4;
      var12[2] = 0;
      var12[3] = var2.F();
      var12[4] = (int)(var5 / 1000L);
   }

   private static void print(ave var0, wn var1, Recovered_2p.Tally var2) {
      String var3 = Teams.colourOf(var0, var1);
      String var4 = var3 == null ? S.d("bK0=", -651019278) : var3;
      String var5 = teamName(var3);
      boolean var6 = var2.item == zy.i;
      String var7 = (var6 ? S.d("Ae+JKA==", -8456115) : S.d("eo8TWA==", 513845608))
         + var2.count
         + S.d("zh8=", 800630635)
         + (var6 ? S.d("DN7W16OJQqsfGqeB8a0=", 788579318) : S.d("9aJ7JR1ws0z9na8TLRE=", 1696546506))
         + (var2.count == 1 ? "" : S.d("dYo=", 48265444));
      String var8 = Conditions.prefix(S.d("+84w2FUVJFkx17vKeV7GP/zS", 1111561201))
         + (var5 == null ? "" : S.d("73U=", 1048634768) + var4 + var5 + S.d("jms=", -1698840433))
         + S.d("t6Y=", 1850487993)
         + var4
         + var2.player
         + S.d("jSIvVDf2iIXWXXGU4jnxnQtVv3AuFa+raLw=", -859910806)
         + var7;
      var0.q.d().a(new fa(var8), var2.chatId);
   }

   private static String teamName(String var0) {
      if (var0 == null) {
         return null;
      }

      switch (var0.charAt(0)) {
         case '8':
            return S.d("2WM=", 828990078);
         case '9':
            return S.d("nDg=", 936333149);
         case 'a':
            return S.d("tXc=", 90653731);
         case 'b':
            return S.d("QbM=", -1115934403);
         case 'c':
            return S.d("iuQ=", -1766959419);
         case 'd':
            return S.d("GRU=", 1797860757);
         case 'e':
            return S.d("GUk=", -1158088107);
         case 'f':
            return S.d("ZQU=", 1306206643);
         default:
            return null;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END) {
         this.inGame = var2.f != null && b.ownBedAlive() != null;
         if (this.inGame && this.active()) {
            int var3 = (int)(System.currentTimeMillis() / 1000L);
            Iterator var4 = this.carrying.entrySet().iterator();

            while (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               int[] var6 = (int[])var5.getValue();
               if (var3 - var6[4] > this.timeout.getInt(30)) {
                  var4.remove();
               } else {
                  wn var7 = var2.f.a((String)var5.getKey());
                  if (var7 != null) {
                     boolean var8 = var7.I || var7.bn() <= 0.0F || var7.F() != var6[3];
                     if (var8 || nearStash(var2, var7)) {
                        var4.remove();
                     }
                  }
               }
            }

            this.watchDrops(var2);
            long var11 = System.currentTimeMillis();
            long var12 = this.timeout.getInt(30) * 1000L;
            Iterator var13 = this.tallies.values().iterator();

            while (var13.hasNext()) {
               Recovered_2p.Tally var9 = (Recovered_2p.Tally)var13.next();
               if (!var9.closed && var11 - var9.lastAt <= var12) {
                  wn var10 = var2.f.a(var9.player);
                  if (var10 != null) {
                     if (var10.I || var10.bn() <= 0.0F) {
                        var9.closed = true;
                     } else if (nearStash(var2, var10)) {
                        var9.closed = true;
                     }
                  }
               } else {
                  var13.remove();
               }
            }
         } else {
            this.tallies.clear();
            this.carrying.clear();
            this.freshItems.clear();
            this.judgedItems.clear();
         }
      }
   }

   private static boolean nearStash(ave var0, wn var1) {
      if (atShopkeeper(var0, var1)) {
         return true;
      }

      int var2 = (int)Math.ceil(3.5);
      double var3 = 12.25;
      cj var5 = new cj(var1.s, var1.t, var1.u);

      for (int var6 = -var2; var6 <= var2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            for (int var8 = -var2; var8 <= var2; var8++) {
               cj var9 = var5.a(var6, var7, var8);
               afh var10 = var0.f.p(var9).c();
               if (var10 == afi.ae || var10 == afi.bQ) {
                  double var11 = var9.n() + 0.5 - var1.s;
                  double var13 = var9.p() + 0.5 - var1.u;
                  if (var11 * var11 + var13 * var13 <= var3) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private void watchDrops(ave var1) {
      this.ticks++;

      for (pk var3 : var1.f.f) {
         if (var3 instanceof uz && var3.W <= 2 && !this.judgedItems.contains(var3.F()) && !this.freshItems.containsKey(var3.F())) {
            this.freshItems.put(var3.F(), new double[]{var3.s, var3.t, var3.u, this.ticks});
         }
      }

      Iterator var11 = this.freshItems.entrySet().iterator();

      while (var11.hasNext()) {
         Entry var12 = (Entry)var11.next();
         double[] var4 = (double[])var12.getValue();
         pk var5 = var1.f.a((Integer)var12.getKey());
         if (var5 != null && !(this.ticks - var4[3] > 10.0)) {
            zx var6 = var5.H().f(10);
            if (var6 != null) {
               var11.remove();
               this.judgedItems.add((Integer)var12.getKey());
               zw var7 = var6.b();
               if (var7 == zy.i || var7 == zy.bO) {
                  String var8 = this.throwerAt(var1, var4);
                  int[] var9 = var8 == null ? null : this.carrying.get(var8);
                  if (var9 != null) {
                     int var10 = var7 == zy.i ? 0 : 1;
                     var9[var10] = Math.max(0, var9[var10] - var6.b);
                     if (var9[0] == 0 && var9[1] == 0) {
                        this.carrying.remove(var8);
                     }
                  }
               }
            }
         } else {
            var11.remove();
         }
      }

      if (this.judgedItems.size() > 4096) {
         this.judgedItems.clear();
      }
   }

   private String throwerAt(ave var1, double[] var2) {
      String var3 = null;
      double var4 = 1.44;

      for (String var7 : this.carrying.keySet()) {
         wn var8 = var1.f.a(var7);
         if (var8 != null) {
            double var9 = var2[0] - var8.s;
            double var11 = var2[2] - var8.u;
            double var13 = var2[1] - var8.t;
            double var15 = var9 * var9 + var11 * var11;
            if (var13 > 0.9 && var13 < 1.9 && var15 < var4) {
               var4 = var15;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private static boolean atShopkeeper(ave var0, wn var1) {
      double var2 = 12.25;

      for (pk var5 : var0.f.f) {
         if (var5 != var1) {
            double var6 = var5.s - var1.s;
            double var8 = var5.u - var1.u;
            if (!(var6 * var6 + var8 * var8 > var2) && !(Math.abs(var5.t - var1.t) > 4.0)) {
               if (var5 instanceof wi) {
                  return true;
               }

               if (var5 instanceof um && var5.l_()) {
                  String var10 = a.a(var5.aM()).toUpperCase();
                  if (var10.contains(S.d("qHtFSQjsCBLO1MoT4j4Rxj0u", -896621566)) || var10.contains(S.d("LjOKndVVY29DQbMHZ9i4YQ==", -135161025))) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static final class Tally {
      final String player;
      final zw item;
      final int chatId;
      int count;
      long lastAt;
      boolean closed;

      Tally(String var1, zw var2, int var3) {
         this.player = var1;
         this.item = var2;
         this.chatId = var3;
      }
   }
}
