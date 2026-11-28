package com.snowy.z;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Recovered_6 {
   public static final String CAT = S.d("5u4v5HTiU6xCLu630kNUwwwuv1U=", -111812398);
   private static final String NAME = S.d("AKIyPsOoGEx8rGiEtSs8MD6aratzfg==", -370468892);
   private static final long BEG_COOLDOWN_MS = 900000L;
   private static final long MENTION_COOLDOWN_MS = 10000L;
   private static final long MINUTE_MS = 60000L;
   private static final long RECONNECT_FIRST_MS = 5000L;
   private static final long RECONNECT_RETRY_MS = 15000L;
   static final String[] BREAK_MODES = new String[]{S.d("6uAtljGetbRE4SUewk6DynENvW8=", -196883323), S.d("WQw5b0kjTi5A8vQbn5o=", -1334836723)};
   private static final Pattern GIFT_FROM_RANKED = Pattern.compile(
      S.d("zj/yvzhyExBrMvZeB0PlhliXWIxyTRH7CRul2LfzdNbREH6znB8dT/BQYwfeqsQ+v/syqD6Fg+kthKjYoS8+unpxKddgy9dt3+IdvCnMthscgH6SfNbTeZhyXCP3sg==", -588750249)
   );
   private static final Pattern GIFT_FROM_ANYONE = Pattern.compile(
      S.d("7UNMXm8CK64pzE+rt/rmyyMUV8lJ3mEIYFu40tOwmcsvHuPM4Pi0kCfhDkX60LdfmGbVMMHeSB7ob1+qKKf8SXoa6jkjG5bUsAo=", -1661482412)
   );
   private final Property enabled;
   private final Property lobby;
   private final Property takeBreaks;
   private final Property breakEvery;
   private final Property breakLength;
   private final Property breakMode;
   private final Property autoAccept;
   private final Property thankMessages;
   private final Property begOnGifts;
   private final Property begMessages;
   private final Property replyMentions;
   private final Property mentionReplies;
   private final Recovered_1j walker = new Recovered_1j();
   private final List<Recovered_6.Scheduled> scheduled = new ArrayList<>();
   private final Random random = new Random();
   private boolean wasEnabled;
   private boolean initialized;
   private int initTick;
   private int lastBookHash;
   private long lastBegTime;
   private long lastMentionReply;
   private long lastStatusCheckTime;
   private int bedwarsStatus = -1;
   private long sessionStartedAt;
   private long breakStartedAt;
   private boolean onBreak;
   private boolean breakDisconnected;
   private bde lastServerData;
   private bde connectedServer;
   private long reconnectAt;
   private int reconnectTries;

   public Recovered_6(Configuration var1) {
      this.enabled = var1.get(
         S.d("fPxM4IlzCJNISpSGKLl4cSUU1+c=", -2026715999),
         S.d("5LxUhb7PeF4nLN52zBQ=", 1451821881),
         false,
         S.d("ZQAtSSWh2+4Y29fQJXcZE7RFsvLsn38Qu+5TzRmILlCNFObEFCtPu5NajXuFPUMv+LsR50TRSKjOAtM663Q9TfoooxYLQpzoPRdsxbev0pZhQsbnRds=", 551245562)
      );
      this.lobby = var1.get(
         S.d("J6W30AwA2iX26ilrBGJ5B8O4mMw=", -1298206302),
         S.d("dyaFREvxyztLHw==", 1846139826),
         1,
         S.d("8bgFaR5fEEIwPlHk8rMIcJh9XdK0Dmu6gyUio7KMjDdLn7Bq9n0yoZ5P/qlVmP/s85LdsVRIvitX/P+W", -2088448732),
         1,
         60
      );
      this.takeBreaks = var1.get(
         S.d("DxAdoBmcidoHC7+teXpmbFgy4wk=", -2006273644),
         S.d("2l3JPRtmvqeq2YuCNSJQD7Pr/haInQ==", -354016347),
         true,
         S.d("Nx6J+1ti53MiU5E576DLz/9GN7M6I7LXHuyJLzs5vWddV/Av0LhZal6nD/65w3EeIIiJmte0gW4=", 1134993106)
      );
      this.breakEvery = var1.get(
         S.d("Q6yO4F1IjYqJWWaJmbs6R6pfcWY=", 1426789038),
         S.d("CHIGrcWXZ/jWXZ2bJaX4o6MaSiI486pofFtbao6Vfz7nmw==", -970960583),
         120,
         S.d("FHdc+9N/923pL9/kVwnm8uG2yypKBVxZ6cACO27wjp1yJsEYSTwlaverFmcUjg==", -686962904),
         10,
         480
      );
      this.breakLength = var1.get(
         S.d("foowr14m/D2zZjAOSHbf75NgKt8=", -175376486),
         S.d("ts5+MW6meb7QXMFoab0B9VUIsu/4S1vxPo7ihhlscsHlcjiV", 1646389337),
         10,
         S.d("CaH9PYYgk+T9Ut8kpDtsIfrhJhax2BEEZAEAwxOqrwrdZ4Ax", -698913381),
         1,
         120
      );
      this.breakMode = var1.get(
         S.d("dnfQ/UJtNxOVCV2WWrCXyQRwu8Y=", -862356432),
         S.d("aP5sXNoKmHwUGr6OTSlMouhNK5w=", -1061799089),
         S.d("oEXMbKtF6sYDI+V1fhmGTrLTpOE=", -1925345746),
         S.d(
            "4odVSVEnAtBEv7YaZBpwhe18GsXZ35l3Vaz4vX1+A8CgM7PwR0Ern8k+XHEmRTyGArp/oWnJQ4asC062dhzea5UnsuIHNTS8q+FQn0xMYRKLhv9yT4RMaWBYsaKW0oKYlJLi0zQn/kf5lt9NntdOKkgBqSWCZd0ubMMBWnRJzYo7fE/0j13gJua16V8RWXnWLVVAVj2rTqLHuJtq3O+gx8A1ClQ=",
            1535462457
         ),
         BREAK_MODES
      );
      var1.getCategory(S.d("jn7FNN5f1wNjROGKdzXPiDodto0=", -1669630116)).remove(S.d("c5bqTE88cKZw0XoCyWardQixJ6Pme/IxBzNmVw==", 1748192687));
      var1.getCategory(S.d("525AXa3fB2dZyioH8n263IqmCqQ=", -151823048)).remove(S.d("cAHUw0yIqfEaugFGB4GuI5U+uP7X4mpkMzUDbvw+RtE=", -847566147));
      this.autoAccept = var1.get(
         S.d("QAFKTm45NUxQYdAuCSk1kk3L/6Y=", -1226103169),
         S.d("W//ZeS2qa1W+tpAxjTDl9DlklJIGU6ZU", 1607707628),
         true,
         S.d("Lod1vPFWYH4yrHuaY1JbmsSuHkixw+vgvTlOnQY7MZTfnVePx76J2kPH/LN3PtT87K0ilLnDAgOF5OkcaRan5XYf5p9VHzwRySA=", -621735882)
      );
      this.thankMessages = var1.get(
         S.d("8Bx8HBKCtJmRelyYzoq4BSLwnvw=", -672011356),
         S.d("xGfKYG3mjyWwuUbUIByabgm2EJN2WEq7kL2amQ==", 1227426414),
         new String[]{S.d("OjJNlu+3", 364028920)},
         S.d("ZWR9p5hRMGMJtdkgJb4xzkLaezkC2k30mn+p88vokUCNvgGXxyp8IEHkuZAGhlzq+Cx3lcRSkg1h0HP0XCNRLvi3XsC4HA==", 726885259)
      );
      this.begOnGifts = var1.get(
         S.d("16FLK7paqGYv4Y48N27LhCjvMCY=", 1594976547),
         S.d("eMHUZ4n71iaWMSW+0cw1SpAkG5/xqmRC", -507127270),
         true,
         S.d(
            "yXGoU332xs4twLfnSuwaekKvGdPC9JicveKdFQ2M8tbCOW4qnzUOFVuVoTZrGccNq9PnYiVOXvquEzGCaahYYww3PU5QEALKpak3S4GqeTNO7TdUQipJGvdW1Pi0IubaUeUvlYe9WNmUlJuNj1+qwwoeUdg=",
            2087992323
         )
      );
      this.begMessages = var1.get(
         S.d("50A/tX4fo+rs+KvhLmL2Ua2UZ2E=", -256753543),
         S.d("ZmAgK98FvUDBDDli0AS/nFYKUWczSlC/", 1063227977),
         new String[]{S.d("A0UC8FuVUsZ0EhEvdab0Gw==", 315638496)},
         S.d("+OoQGVQmzpjOfD8EDNzR/045tV42fbpMfKR9++rKE1Y/MI0LK05MhH3cw2LlxFVqLDz1eM6kb64jv09rSj76Bbjd", 1492880961)
      );
      this.replyMentions = var1.get(
         S.d("3PvHpaJalIsZRAd97+XBIFVy+5Y=", -941103218),
         S.d("FlLwhR99OQrNrIWx5Q8B4aJH3lu6HutUEJ/cznrNxVO2gg==", -2036222368),
         true,
         S.d(
            "vShOamvu7BZv5kDNybnFSIxpcstbNdDIdcatDnCSxJduxq4LCyv1utsb5jCVkpu+n15ld0mS8QZVV+xGpyEuxr96cym2E08Am7C7Kp8H69ok+jNUHDveX2SPlbAlt4TNnfrCpbN2L54WfA==",
            1269684767
         )
      );
      this.mentionReplies = var1.get(
         S.d("vExGawK/bhodZ6Y+UhgulIE+i0o=", -112943888),
         S.d("O3Etv0cIBqebPD416Jn9BPzHN4NW7pfzQaqZ9Sfq", 1560006237),
         new String[]{S.d("N0L/JBH0Gk4=", 1190961817)},
         S.d("nXH9KsLSMSLn007B56XYjC+TfOD83DwgNYzyC0r1o/cAkyB+9Avq6FtCWkkj2/SL", 597234699)
      );

      for (String var5 : new String[]{
         S.d("x2ZFFC0zCmoHxIMF6h7ODL+9tzAwDzitiB0=", 2067325593),
         S.d("SWG2rGDUgdDXbUBFXFiCIKdL7VWH5A==", -2081348495),
         S.d("NeyeCNeJTtKZcU+06aA=", -616139289),
         S.d("Z1dM3kFvPn5DeizF+niZnI/HdBs=", 50811840),
         S.d("itbymyvd3icUk2zO5mwu34g2fYlvkk/7", -905567595),
         S.d("95fNUymSjDHDnJjSFi/T0E375idk6g==", -943443074)
      }) {
         var1.getCategory(S.d("Ve1rcFtn+PKyPzy6hbDYNx09ED4=", 893865770)).remove(var5);
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property lobbyProp() {
      return this.lobby;
   }

   public Property takeBreaksProp() {
      return this.takeBreaks;
   }

   public Property breakEveryProp() {
      return this.breakEvery;
   }

   public Property breakLengthProp() {
      return this.breakLength;
   }

   public Property breakModeProp() {
      return this.breakMode;
   }

   public Property autoAcceptProp() {
      return this.autoAccept;
   }

   public Property thankMessagesProp() {
      return this.thankMessages;
   }

   public Property begOnGiftsProp() {
      return this.begOnGifts;
   }

   public Property begMessagesProp() {
      return this.begMessages;
   }

   public Property replyMentionsProp() {
      return this.replyMentions;
   }

   public Property mentionRepliesProp() {
      return this.mentionReplies;
   }

   private static void emptyHand(bew var0) {
      if (var0.bi.h() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (var0.bi.a[var1] == null) {
               var0.bi.c = var1;
               return;
            }
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         ave var2 = ave.A();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            this.reset();
            if (var3) {
               Conditions.toggled(S.d("/MLULJOE+Zl2oUid+i9F6yDRJFE7kQ==", 1389848730), true);
            }
         }

         if (var3) {
            long var4 = System.currentTimeMillis();
            if (this.onBreak) {
               if (var4 >= this.breakStartedAt + this.breakLength.getInt(10) * 60000L) {
                  this.endBreak(var2, var4);
               }
            } else if (var2.m instanceof axh) {
               if (this.reconnectAt == 0L) {
                  this.reconnectAt = var4 + 5000L;
                  this.initialized = false;
                  this.initTick = 0;
                  this.walker.reset();
                  this.scheduled.clear();
               } else if (var4 >= this.reconnectAt) {
                  this.reconnectAt = var4 + 15000L;
                  this.reconnectTries++;
                  this.reconnect(var2);
               }
            } else {
               bew var6 = var2.h;
               if (var6 != null) {
                  emptyHand(var6);
                  if (var2.D() != null) {
                     this.connectedServer = var2.D();
                  }

                  if (this.reconnectAt != 0L) {
                     Conditions.message(
                        S.d("2xfpqVylDVsP73+hCc66zbYgZ9kVBg==", -621593134),
                        S.d("+OCMintdc1gXQb8G8Rd6khtT0f3YXNR+L1I=", -1528754470)
                           + (
                              this.reconnectTries > 1
                                 ? S.d("N0zKO84zcPpTtaNFgi0=", -1160496752) + this.reconnectTries + S.d("RqOHwJA9rmtqpKTA", 1968835779)
                                 : ""
                           )
                     );
                     this.reconnectAt = 0L;
                     this.reconnectTries = 0;
                  }

                  this.sendDue(var6, var4);
                  this.bedwarsStatus = readBedwarsStatus(var2);
                  if (this.sessionStartedAt == 0L) {
                     this.sessionStartedAt = var4;
                  }

                  if (this.takeBreaks.getBoolean() && var4 >= this.sessionStartedAt + this.breakEvery.getInt(120) * 60000L) {
                     this.startBreak(var2, var6, var4);
                  } else if (!this.initialized) {
                     this.initTick++;
                     if (this.initTick == 40) {
                        var6.e(S.d("9fhelpz1shgnUg==", 1613172695));
                     } else if (this.initTick == 80) {
                        var6.e(S.d("1WFqbDYIVcb6SfZ74yJpCtl/3VuWng==", -1978579414) + this.lobby.getInt(1));
                     } else if (this.initTick == 120) {
                        var6.e(S.d("ERikXj1S394=", 260176696));
                        this.initialized = true;
                        this.walker.reset();
                        Conditions.message(
                           S.d("AdFwqkXsGcPYL4by9ra79vFtzkw3+w==", 72038668),
                           S.d("jarmE5fzqP3lNIt2jQ/ke+nrQdQvjHLg+9T8U7ZNRw4CEg==", 1284610053) + this.lobby.getInt(1)
                        );
                     }
                  } else {
                     if (this.bedwarsStatus == 3 || this.bedwarsStatus == -1 && var4 - this.lastStatusCheckTime > 10000L) {
                        this.lastStatusCheckTime = var4;
                        if (this.bedwarsStatus == 3) {
                           this.initialized = false;
                           this.initTick = 0;
                           this.walker.reset();
                        }
                     }

                     this.walker.tick(var2, var4);
                     this.checkForBook(var6, var4);
                  }
               }
            }
         }
      }
   }

   private void startBreak(ave var1, bew var2, long var3) {
      int var5 = this.breakLength.getInt(10);
      this.onBreak = true;
      this.breakStartedAt = var3;
      this.breakDisconnected = !S.d("LxJIdDrcDqxehOn5j6U=", -2138730656).equals(this.breakMode.getString());
      this.walker.reset();
      this.scheduled.clear();
      if (this.breakDisconnected) {
         this.lastServerData = var1.D();
         Conditions.message(
            S.d("9pGAZ0uldzr1GGuBvVzeFJ9ZwJYItw==", -1805407721),
            S.d("x+b0jPXriLj3nwHgD/HDRhLzVSfFJnth8xMN22FZWCY7zT68SKkwF9CpKmpjrW9WSGSTCE6lpyULBfuuCtj3ero0pIyqOSUtiXAx1PQSOr6N1Q==", 1760322048)
               + var5
               + S.d("HoMxFglgALI=", -798493921)
         );
         if (var1.f != null) {
            var1.f.H();
         }
      } else {
         Conditions.message(
            S.d("rF/+jak0pe+Q2NRRmZQ/DHosteiYsw==", -1938056220),
            S.d("6NX+Ih9G9p79teKMuIXhOQyUS4XIzFcQUJ3jDRsS6ZNuM0PFVWrIbE+a+OTId0Qp2idxtzQr3wAXsP3kR1uc12NcyckceToMX9Pd1XvyyAQnclCP", 807611167)
               + var5
               + S.d("bddd7BDGAvg=", 2111631926)
         );
         var2.e(S.d("U1QZ+xL6/C1XzQ==", 1571285259));
      }
   }

   private void endBreak(ave var1, long var2) {
      this.onBreak = false;
      this.sessionStartedAt = var2;
      this.initialized = false;
      this.initTick = 0;
      if (this.breakDisconnected) {
         final bde var4 = this.lastServerData != null ? this.lastServerData : var1.D();
         if (var4 != null) {
            final ave var5 = var1;
            var1.a(new Runnable() {
               @Override
               public void run() {
                  var5.a(new awz(var5.m, var5, var4));
               }
            });
         }
      }
   }

   private void reconnect(ave var1) {
      final bde var2 = this.connectedServer;
      if (var2 != null) {
         final ave var3 = var1;
         var1.a(new Runnable() {
            @Override
            public void run() {
               var3.a(new awz(var3.m, var3, var2));
            }
         });
      }
   }

   private void reset() {
      this.reconnectAt = 0L;
      this.reconnectTries = 0;
      this.initialized = false;
      this.initTick = 0;
      this.lastBegTime = 0L;
      this.lastBookHash = 0;
      this.sessionStartedAt = 0L;
      this.breakStartedAt = 0L;
      this.onBreak = false;
      this.scheduled.clear();
      this.walker.reset();
   }

   private void schedule(String var1, long var2) {
      this.scheduled.add(new Recovered_6.Scheduled(System.currentTimeMillis() + var2, var1));
   }

   private void sendDue(bew var1, long var2) {
      Iterator var4 = this.scheduled.iterator();

      while (var4.hasNext()) {
         Recovered_6.Scheduled var5 = (Recovered_6.Scheduled)var4.next();
         if (var2 >= var5.at) {
            var4.remove();
            var1.e(var5.message);
         }
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && !this.onBreak && var1.type != 2 && var1.message != null) {
         bew var2 = ave.A().h;
         if (var2 != null) {
            String var3 = var1.message.c().replaceAll(S.d("o9F80g==", 1934593297), "");
            long var4 = System.currentTimeMillis();
            boolean var6 = var3.contains(S.d("3ow=", 1174405021)) && var3.contains(S.d("1kE=", -1236298265));
            if (var3.contains(S.d("1ahW7juiM/K7aKkl", 1075843801))
               && (var3.contains(S.d("cONsrSqRN0AoLCfDhKA=", 1288420322)) || var3.contains(S.d("EeHO4ZNjhYr81SkYJ8k=", 1948452066)))
               && this.begOnGifts.getBoolean()
               && var4 - this.lastBegTime >= 900000L) {
               this.lastBegTime = var4;
               String var7 = this.pick(this.begMessages);
               if (var7 != null) {
                  this.schedule(var7, 3000L);
               }
            }

            if (var6) {
               int var10 = var3.indexOf(58);
               String var8 = var3.substring(0, var10).trim();
               String var9 = var3.substring(var10 + 1).trim();
               if (!var8.contains(var2.e_()) && var9.contains(var2.e_())) {
                  this.onMention(var4);
               }
            } else if (var3.contains(
                  S.d("N8BW8uhQE7Wcj4inJoBEtnviHF1tqK21uC32+Q1AOVkdjvXujLLY0SPLcGYfvgZy95e4409OzADBQQ17tacFEX/Hea29hu+oXX/f5mPS9f30lEOhIkdXRQ==", 1225796543)
               )
               || var3.contains(S.d("8/6RUpj1Gcv3Hw==", 549838084))) {
               this.initialized = false;
               this.initTick = 0;
            }
         }
      }
   }

   private void onMention(long var1) {
      if (this.replyMentions.getBoolean() && var1 - this.lastMentionReply >= 10000L) {
         String var3 = this.pick(this.mentionReplies);
         if (var3 != null) {
            this.lastMentionReply = var1;
            this.schedule(var3, 5000L);
         }
      }
   }

   private String pick(Property var1) {
      ArrayList var2 = new ArrayList();

      for (String var6 : var1.getStringList()) {
         if (var6 != null && !var6.trim().isEmpty()) {
            var2.add(var6.trim());
         }
      }

      return var2.isEmpty() ? null : (String)var2.get(this.random.nextInt(var2.size()));
   }

   private void checkForBook(bew var1, long var2) {
      if (this.autoAccept.getBoolean()) {
         for (zx var7 : var1.bi.a) {
            if (var7 != null && var7.b() instanceof abd) {
               int var8 = System.identityHashCode(var7.o());
               if (var8 != this.lastBookHash) {
                  this.lastBookHash = var8;
                  this.processBook(var7);
                  break;
               }
            }
         }
      }
   }

   private void processBook(zx var1) {
      dn var2 = var1.o();
      if (var2 != null) {
         du var3 = var2.c(S.d("wWC1VdZpkK6ZFA==", -1014970388), 8);
         StringBuilder var4 = new StringBuilder();

         for (int var5 = 0; var5 < var3.c(); var5++) {
            var4.append(plainText(var3.f(var5))).append('\n');
         }

         String var11 = var4.toString().trim().replaceAll(S.d("F7+2gg==", 2004617765), "");
         Matcher var6 = GIFT_FROM_RANKED.matcher(var11);
         Matcher var7 = GIFT_FROM_ANYONE.matcher(var11);
         String var8;
         String var9;
         if (var6.find()) {
            var8 = S.d("NZo=", 817327863) + var6.group(1) + S.d("n9133g==", -1460475400) + var6.group(2);
            var9 = var6.group(3);
         } else {
            if (!var7.find()) {
               return;
            }

            var8 = var7.group(1);
            var9 = var7.group(2);
         }

         Conditions.message(
            S.d("ZfFdVqNFTJ53W6z3i+hh7+s1seCBog==", 102441359),
            S.d("fLbtaOA5W5j+JcAt4a04l4CxE6IInOY8", 1195925671) + var9 + S.d("+QPvrHT0gSIctDS0", -492392797) + var8
         );
         this.schedule(S.d("xR4yngljxhrIQCUiZANGXSFlupT0CP4VjV8/Rxxcbshovk5bvLP8ArS79eI=", 1807194324), 3000L);
         String var10 = this.pick(this.thankMessages);
         if (var10 != null) {
            this.schedule(S.d("HFD4+Dhr5WU=", 2034926440) + var10, 6000L);
         }
      }
   }

   private static String plainText(String var0) {
      try {
         return textOf(new JsonParser().parse(var0));
      } catch (Exception var2) {
         return var0;
      }
   }

   private static String textOf(JsonElement var0) {
      StringBuilder var1 = new StringBuilder();
      if (var0.isJsonPrimitive()) {
         var1.append(var0.getAsString());
      } else if (var0.isJsonArray()) {
         for (JsonElement var3 : var0.getAsJsonArray()) {
            var1.append(textOf(var3));
         }
      } else if (var0.isJsonObject()) {
         if (var0.getAsJsonObject().has(S.d("LRlSpvJ9fU8=", 1521469976))) {
            var1.append(var0.getAsJsonObject().get(S.d("u9A6Up8yhr0=", 1832330824)).getAsString());
         }

         if (var0.getAsJsonObject().has(S.d("nxQVbVca57WO8w==", 1242084464))) {
            var1.append(textOf(var0.getAsJsonObject().get(S.d("Pn6qLNJ+ja5Kxw==", 975376137))));
         }
      }

      return var1.toString();
   }

   private static int readBedwarsStatus(ave var0) {
      if (var0.f == null) {
         return -1;
      }

      try {
         auo var1 = var0.f.Z();
         auk var2 = var1 == null ? null : var1.a(1);
         if (var2 == null) {
            return -1;
         }

         ArrayList var3 = new ArrayList();

         for (aum var5 : var1.i(var2)) {
            if (var5.e() != null && !var5.e().trim().isEmpty()) {
               var3.add(var5);
            }
         }

         Collections.sort(var3, new Comparator<aum>() {
            public int compare(aum var1, aum var2x) {
               return var2x.c() - var1.c();
            }
         });
         ArrayList var10 = new ArrayList();

         for (aum var6 : var3) {
            aul var7 = var1.h(var6.e());
            String var8 = var7 != null ? var7.e() + var6.e() + var7.f() : var6.e();
            var10.add(stripAll(nx.a(var8)));
         }

         Collections.reverse(var10);
         String var12 = stripAll(nx.a(var2.d()));
         return bedwarsStatus(var12, var10);
      } catch (Exception var9) {
         return -1;
      }
   }

   private static int bedwarsStatus(String var0, List<String> var1) {
      if (!var0.startsWith(S.d("QkjoiB6ahjIMZRSYv8MDZg==", -103323335))) {
         return -1;
      }

      for (String var3 : var1) {
         if (var3.equals(S.d("Tsc9QvA5ldop5YA5l2uUP3dpt5A=", 271436721)) || var3.startsWith(S.d("zUDI9fr+COPYSmefijeFPeC3JkRiwQ==", -26571103))) {
            return 2;
         }

         if (var3.startsWith(S.d("0HoPXIBSq9oReMA4", 1797718252))) {
            return 3;
         }
      }

      for (String var7 : var1) {
         String[] var4 = var7.split(S.d("olXwQQ==", 1067489474), -1);
         if (var4.length >= 2) {
            String var5 = var4[1].split(S.d("v10=", 1111336450), -1)[0];

            while (var5.endsWith(S.d("3b0=", 773589947))) {
               var5 = var5.substring(0, var5.length() - 1);
            }

            if (!var5.isEmpty() && var5.charAt(0) == 'L') {
               return 1;
            }
         }
      }

      return -1;
   }

   private static String stripAll(String var0) {
      return var0 == null ? "" : var0.replaceAll(S.d("xSC/sqT9hTcKcyhGmdw+NuwimoyUV812", 1168322468), "").trim();
   }

   private static final class Scheduled {
      final long at;
      final String message;

      Scheduled(long var1, String var3) {
         this.at = var1;
         this.message = var3;
      }
   }
}
