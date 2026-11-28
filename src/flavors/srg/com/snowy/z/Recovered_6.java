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
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.StringUtils;

public final class Recovered_6 {
   public static final String CAT = S.d("v9wD0eVEC5A4bhwH2Y1XFXakT0Q=", -1643043026);
   private static final String NAME = S.d("/3OEwWBgEMTRZ2pqAeX6l3xtiJgbGg==", -54663053);
   private static final long BEG_COOLDOWN_MS = 900000L;
   private static final long MENTION_COOLDOWN_MS = 10000L;
   private static final long MINUTE_MS = 60000L;
   private static final long RECONNECT_FIRST_MS = 5000L;
   private static final long RECONNECT_RETRY_MS = 15000L;
   static final String[] BREAK_MODES = new String[]{S.d("ogqCM4Z6eFO1XKM1tT0dxns6xY8=", -625075672), S.d("ArdhyUemfupQamrPcls=", -1628695052)};
   private static final Pattern GIFT_FROM_RANKED = Pattern.compile(
      S.d("/SkUMQENVzdE6vZq9hLSZo1mndJK2hgEIEpS25fsw7xR6UrF97EYkkeo0IjZre/AE4wIH5ZIhodRrVBjhEoVIeizfek4R6IEtdksetpQcAwffsaebEKXx+d6wfNX+w==", 1350301115)
   );
   private static final Pattern GIFT_FROM_ANYONE = Pattern.compile(
      S.d("MUARh1Q7gaGn6Kcw444t3t/gBuWa6jwndIzHJ9pNdSbLkTPl7dA5hzpZYUVv3oGsHl5vBtMTarjT4l9+DC1YBC4UV/7/R/cUH6o=", 854741697)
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
   private ServerData lastServerData;
   private ServerData connectedServer;
   private long reconnectAt;
   private int reconnectTries;

   public Recovered_6(Configuration var1) {
      this.enabled = var1.get(
         S.d("Chm4ZAqYQMdznutH62BbICnEGI4=", 1703342838),
         S.d("8u/ihGwp7+RFV3lNTTo=", -405393214),
         false,
         S.d("KsgHHDaxaCFsu03Oi9/uO4YbSiUucRihd8ZLKOLbBImLtCZuNQ5PMFzheoL6u+EPdkds39yISsKba7rcCPKKyQLa99pWrphetkv+hsioZv9G1GjJzXM=", -1200491629)
      );
      this.lobby = var1.get(
         S.d("Mtt1XjOjqvS5ubuBFJcDLfdrLHk=", -1114230512),
         S.d("JfzCp6t5smV75A==", -1087346905),
         1,
         S.d("3IePX1X1k9uoAfTxI1pCmUSJsfCEs1zpJujpzpdvqbyolobOhcXfzQOr063ZCdIGVVZ/ZrpecrODP5My", 1988391015),
         1,
         60
      );
      this.takeBreaks = var1.get(
         S.d("6sXVN1xJtjyWDFyKFExtVgvnqX4=", -681090589),
         S.d("5eRAY4U2YvQpCjMnE4sZme0D6z5mUw==", -1141743958),
         true,
         S.d("Pf9xVL3lOIise1a/SiyOq/OS+jL8xz7Q6uXw0+ZijgL0+xpek6mpD8WcXwd4da3JD3b3LjKL9ZY=", 100400099)
      );
      this.breakEvery = var1.get(
         S.d("6yKaqlP8XwtTguWHi84pY1C8jxE=", -1532169509),
         S.d("kKtREqOrc6Z7ixHuK1R7wn1f9zy+B8OIqdtGRbgdGGsrQA==", 906341950),
         120,
         S.d("I2uEOXBPnCdNc2SJodSJi7RErAtRcoxAqeDq4llkk8xac3RZYrCXnWiucjC3HQ==", 1027488460),
         10,
         480
      );
      this.breakLength = var1.get(
         S.d("ElZgKGGNUKavBlJLdJvTD3zw+ew=", -1833635576),
         S.d("uIz+8G8u/69rp2XlgNtkyQ9MMTZO/HcYsQUemjVTaK9tbGIk", -803583272),
         10,
         S.d("aaSkQlf7CXOdX/gKYQ9oIvYV9A48Qwp2TYDVTixD+gl4tePx", -346932872),
         1,
         120
      );
      this.breakMode = var1.get(
         S.d("RISNeZmLvQAGmYhuSWpn2RMZPt4=", -1661550165),
         S.d("sZvj6SqiFeG+NUv7d99leqprdiY=", 1868410773),
         S.d("eLdQ1PzaYbjNufJ27vT8nwj5zrc=", 2067892053),
         S.d(
            "vwg4Uvrb+kO5B7xhn00uRFcZPcWws4WmJmnwm8eFy7nUq9fv9d8Enpf4y2s1Nn743edIe8KZR90gDiY83deItKh6xEu6jYrCIzPhyjbufhT0zUe+kZnMy0n+EWlwqnp3p+tyQCihdtJw+qVtkI3G11hFGAygJKOMJK+EUQZChuALpROFmhkVWZrEnQph2EvtUEsUx5CD8GaJZilMFuZIX49LJi4=",
            -22706917
         ),
         BREAK_MODES
      );
      var1.getCategory(S.d("qM6FgKJ7i1TtfQZibuW8FWcwGWA=", 681063498)).remove(S.d("7RuCuwzZfMndwJWyvdBzW2cc9i6WCZ02+fM7wg==", -1305455763));
      var1.getCategory(S.d("7drlrPkr9mSduneEdCN8zqlah2o=", -2131561481)).remove(S.d("1z53f4EtSiCsSujadSqgGQOv6zB4WoMWl9cBq1LHxrk=", 969235667));
      this.autoAccept = var1.get(
         S.d("8BQPFQs0qgTtywx5RcD8FsNkJ4c=", -165572594),
         S.d("Drkq0QpSiIdbkmoJzL/qO3D9XwuUSFYx", -2055762598),
         true,
         S.d("e8X/sScy3iZGj2dnBmw4RhCs2YlF+ZiUDIk53rPmsw5LWpKpUEa1pKICKxyb/qRpADWcHBPspLSShPyXcOC4NYK3Fp6XWRRHNBk=", 443673798)
      );
      this.thankMessages = var1.get(
         S.d("pFG9A5wfVz/1zqhyNd2R+cpsXQ0=", 1798156811),
         S.d("B5/ryMICbpPVkgNMSGczWTwSAXIOUHGGSHCThw==", 1168075666),
         new String[]{S.d("bjyaNwkk", -578477740)},
         S.d("8GB0/UxYmWYiDsG5mxDYaNCldueuqnfEHyHQfts3ry412Grr4HYV8d+H/5cloOHwkUoUn3HL0kx+I4yTDkWK2lteEXSl9Q==", 764000547)
      );
      this.begOnGifts = var1.get(
         S.d("YBdgc3UCCq06zPFqpBytyyGjmHE=", -761721385),
         S.d("7NG6HJu7yAJQ7clRoW/9ie2WyJPV6igS", 63392952),
         true,
         S.d(
            "MkykG34maw7BzCaCiHH7c099r1IVAR5BCxobq3yGFgtIWVNUXGWI80GhQUD7UhnOibvjSG6VV2+wfrgmCUpNomXUy7QfSqAv4EhPDl6Q3jpZipiQuN16HwQ3uk5jrDzDRD67Y1yL7VGy8tBRl2wJaoDmTGk=",
            1453032706
         )
      );
      this.begMessages = var1.get(
         S.d("k3HOOAkWUgLK/5toWOTvWCji3GI=", 1193320953),
         S.d("RU8U0J6WvCNsGIoOwq5BrXrqv2+b3rSj", -2021409516),
         new String[]{S.d("IUkOBkwZDqGp8COghjVa9g==", 849988608)},
         S.d("F9PjN+Y984oDtDJAQIbHWL9AR5j8r7dgJjD02+ZEmtLEQ0BqRB/w8loQ3LmwAzxBuY/SpGS9avPJ660pmwlHgVM5", 1039426176)
      );
      this.replyMentions = var1.get(
         S.d("OA4LDr2Y8nIzfUp96RiYeJpLZNU=", -785795277),
         S.d("EdTdwGh3OyRlLbUq/374cQa+LYMVXYBIz3eJs1GIarhV7Q==", 1198725837),
         true,
         S.d(
            "4hDBGJKZuvKnNxw+8o00DYXn3cv6aR5WqjKyPJpigtcOCjTgpFkcc4URewbJO5DHp87ppPxP5EjhrGxxI+sX2VQ8FthhdXQKzTvckDPyi3y0aovGEHOkatwmJsQGLvP8p0ebUWy9sLIjMg==",
            387127580
         )
      );
      this.mentionReplies = var1.get(
         S.d("A25ojT5x9s2us2xjZM5+pAJWc/I=", 728105826),
         S.d("pwucEIx5uGBjBiK7lSa4jp0em828jE099oIoht2H", 1005123693),
         new String[]{S.d("a+gk4I2YrGs=", -495149856)},
         S.d("0frMzlPmdSHWb3AwMG28E89fi/m0FGvG+C8S7rfBShYl35RzsnkbdnuPX6GrCaGB", -1567181629)
      );

      for (String var5 : new String[]{
         S.d("TUV6fajkHIbiYwy7ORwQ8GERUfmrc9zLgrE=", -658118664),
         S.d("rPOUGI3z8HNhysvepo+mSOp30LW8Qw==", -1316694803),
         S.d("AYIKJAGR5hYQLB3lZYY=", -165771552),
         S.d("QtV87eXLgUOZvWSaYbbxhgRV3dI=", 1421636549),
         S.d("OszPkj2KXX3GCgHC8NxRTU3sezlgaLA4", -1589178669),
         S.d("IzboJRZjIsFGhd+4mKnnB2X1iXGokQ==", 1796945620)
      }) {
         var1.getCategory(S.d("JaG3aFtzeIW1EbGSsmAXH0LcYEk=", 2067162941)).remove(var5);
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

   private static void emptyHand(EntityPlayerSP var0) {
      if (var0.field_71071_by.func_70448_g() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (var0.field_71071_by.field_70462_a[var1] == null) {
               var0.field_71071_by.field_70461_c = var1;
               return;
            }
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.func_71410_x();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            this.reset();
            if (var3) {
               Conditions.toggled(S.d("hqEi14nszO7XIDTwoNZS5matVTVzyA==", -1231937697), true);
            }
         }

         if (var3) {
            long var4 = System.currentTimeMillis();
            if (this.onBreak) {
               if (var4 >= this.breakStartedAt + this.breakLength.getInt(10) * 60000L) {
                  this.endBreak(var2, var4);
               }
            } else if (var2.field_71462_r instanceof GuiDisconnected) {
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
               EntityPlayerSP var6 = var2.field_71439_g;
               if (var6 != null) {
                  emptyHand(var6);
                  if (var2.func_147104_D() != null) {
                     this.connectedServer = var2.func_147104_D();
                  }

                  if (this.reconnectAt != 0L) {
                     Conditions.message(
                        S.d("2P8FaeEUIh/gKzXhyDwmeX985a2ZIg==", -1711886200),
                        S.d("LLtAjUJcAj2UBelBPtOVDmzlThXaoqhPeaQ=", 1061129616)
                           + (this.reconnectTries > 1 ? S.d("wMiG0RokMIBBPxY7TdM=", -369114462) + this.reconnectTries + S.d("DpbIxWBnVXPjEC2r", 877020880) : "")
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
                        var6.func_71165_d(S.d("eYmNBMA2soD1pQ==", -580750413));
                     } else if (this.initTick == 80) {
                        var6.func_71165_d(S.d("4xd3G5X7XJr/jCJl60B6tCz+YMPr7A==", -1775596652) + this.lobby.getInt(1));
                     } else if (this.initTick == 120) {
                        var6.func_71165_d(S.d("c7Xy/1iIBWk=", 281514398));
                        this.initialized = true;
                        this.walker.reset();
                        Conditions.message(
                           S.d("fe/KF9rH6FQJBrYesrHw37C6S8L/EA==", -710535637),
                           S.d("M/M7JXXslRB6I7tCQYaDb7SdHaO7nGMw8JOqDxpb3uF9yQ==", 194993470) + this.lobby.getInt(1)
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

   private void startBreak(Minecraft var1, EntityPlayerSP var2, long var3) {
      int var5 = this.breakLength.getInt(10);
      this.onBreak = true;
      this.breakStartedAt = var3;
      this.breakDisconnected = !S.d("5K3stowUtVnoR96OJCc=", -1623487669).equals(this.breakMode.getString());
      this.walker.reset();
      this.scheduled.clear();
      if (this.breakDisconnected) {
         this.lastServerData = var1.func_147104_D();
         Conditions.message(
            S.d("LoaBvaAXfFmtC+vWa3eR4+R857TTMw==", -978881403),
            S.d("PnoXNMuXevz43oqMD6bn9Tu/tnbhxdZhFDoa3NAvkH5w/55hZB5oZ4aXFcfbaAtBCi/pwk05ATBhVrwzMUrBjdymc809M9r8kl4sCUaYVd3mFg==", -1449048465)
               + var5
               + S.d("txppcX3DJcw=", 1167655138)
         );
         if (var1.field_71441_e != null) {
            var1.field_71441_e.func_72882_A();
         }
      } else {
         Conditions.message(
            S.d("1MFPENzQDXFID+GPMxGoQ5isTrSazw==", -1460220087),
            S.d("gC9lJY85tPtsfcKsS6m6QCqQrdnTYXyNXWdYSa1R0rwD8dTdhD8AcIP1ns5DRl9k5W8t1m4AyBIi5QTSDfPITnCT2gndI0yIGdz65vMpipPikwta", 325435800)
               + var5
               + S.d("6kE6mMppJYA=", 1872001748)
         );
         var2.func_71165_d(S.d("7yqtuoUcNHGfrA==", -217795090));
      }
   }

   private void endBreak(Minecraft var1, long var2) {
      this.onBreak = false;
      this.sessionStartedAt = var2;
      this.initialized = false;
      this.initTick = 0;
      if (this.breakDisconnected) {
         final ServerData var4 = this.lastServerData != null ? this.lastServerData : var1.func_147104_D();
         if (var4 != null) {
            final Minecraft var5 = var1;
            var1.func_152344_a(new Runnable() {
               @Override
               public void run() {
                  var5.func_147108_a(new GuiConnecting(var5.field_71462_r, var5, var4));
               }
            });
         }
      }
   }

   private void reconnect(Minecraft var1) {
      final ServerData var2 = this.connectedServer;
      if (var2 != null) {
         final Minecraft var3 = var1;
         var1.func_152344_a(new Runnable() {
            @Override
            public void run() {
               var3.func_147108_a(new GuiConnecting(var3.field_71462_r, var3, var2));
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

   private void sendDue(EntityPlayerSP var1, long var2) {
      Iterator var4 = this.scheduled.iterator();

      while (var4.hasNext()) {
         Recovered_6.Scheduled var5 = (Recovered_6.Scheduled)var4.next();
         if (var2 >= var5.at) {
            var4.remove();
            var1.func_71165_d(var5.message);
         }
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && !this.onBreak && var1.type != 2 && var1.message != null) {
         EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
         if (var2 != null) {
            String var3 = var1.message.func_150260_c().replaceAll(S.d("M1FbOA==", -2018831933), "");
            long var4 = System.currentTimeMillis();
            boolean var6 = var3.contains(S.d("3d0=", -2084187805)) && var3.contains(S.d("XBw=", -2075418777));
            if (var3.contains(S.d("qkJwTb9aR49ytAJX", 1439487047))
               && (var3.contains(S.d("oUZJj+DITNErnF72RXA=", 1788614465)) || var3.contains(S.d("/Fc7N0kMQHZwFrCssEk=", 2019962214)))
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
               if (!var8.contains(var2.func_70005_c_()) && var9.contains(var2.func_70005_c_())) {
                  this.onMention(var4);
               }
            } else if (var3.contains(
                  S.d("7oFq+k3nojav9SAysyaU3JugbQT06ElN0D4CY1Ly6UJTcfJvlhVzFfGZzk0Zbqir49C5XLUHoeEja04qDHvSmj2YfEit9w5RWHX2DK3q94L16qxuQ9AjJQ==", -1917641512)
               )
               || var3.contains(S.d("l605fTcNi++eQg==", 2021932463))) {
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

   private void checkForBook(EntityPlayerSP var1, long var2) {
      if (this.autoAccept.getBoolean()) {
         for (ItemStack var7 : var1.field_71071_by.field_70462_a) {
            if (var7 != null && var7.func_77973_b() instanceof ItemEditableBook) {
               int var8 = System.identityHashCode(var7.func_77978_p());
               if (var8 != this.lastBookHash) {
                  this.lastBookHash = var8;
                  this.processBook(var7);
                  break;
               }
            }
         }
      }
   }

   private void processBook(ItemStack var1) {
      NBTTagCompound var2 = var1.func_77978_p();
      if (var2 != null) {
         NBTTagList var3 = var2.func_150295_c(S.d("HJopQTo0noJBdQ==", -1288226671), 8);
         StringBuilder var4 = new StringBuilder();

         for (int var5 = 0; var5 < var3.func_74745_c(); var5++) {
            var4.append(plainText(var3.func_150307_f(var5))).append('\n');
         }

         String var11 = var4.toString().trim().replaceAll(S.d("4SFgPg==", -989821705), "");
         Matcher var6 = GIFT_FROM_RANKED.matcher(var11);
         Matcher var7 = GIFT_FROM_ANYONE.matcher(var11);
         String var8;
         String var9;
         if (var6.find()) {
            var8 = S.d("z4c=", 407369106) + var6.group(1) + S.d("YCkNsA==", 397588297) + var6.group(2);
            var9 = var6.group(3);
         } else {
            if (!var7.find()) {
               return;
            }

            var8 = var7.group(1);
            var9 = var7.group(2);
         }

         Conditions.message(
            S.d("HyN8QR1ZDLHvTY7C5qKrJg5yvR9b2A==", -525199362),
            S.d("DhRY5ysgW6Y+MZZtOzdrwixb3dp3vQ+T", -1128690586) + var9 + S.d("4I34CgIYBS/0u6Ml", -238804980) + var8
         );
         this.schedule(S.d("+Em0DXJb82TfAo6T33ufgV+ecnbXlJZ1cr/me8b90WzxSnVPAmsKg74uNcc=", 869193564), 3000L);
         String var10 = this.pick(this.thankMessages);
         if (var10 != null) {
            this.schedule(S.d("pWXT7gyKKEI=", 1807939010) + var10, 6000L);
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
         if (var0.getAsJsonObject().has(S.d("yAtr+83joxY=", -831706526))) {
            var1.append(var0.getAsJsonObject().get(S.d("JFUovk/Yk9M=", -1232752034)).getAsString());
         }

         if (var0.getAsJsonObject().has(S.d("FL28+q3BbKee9g==", 2076347223))) {
            var1.append(textOf(var0.getAsJsonObject().get(S.d("x1+n5x++E6sxAw==", 891639736))));
         }
      }

      return var1.toString();
   }

   private static int readBedwarsStatus(Minecraft var0) {
      if (var0.field_71441_e == null) {
         return -1;
      }

      try {
         Scoreboard var1 = var0.field_71441_e.func_96441_U();
         ScoreObjective var2 = var1 == null ? null : var1.func_96539_a(1);
         if (var2 == null) {
            return -1;
         }

         ArrayList var3 = new ArrayList();

         for (Score var5 : var1.func_96534_i(var2)) {
            if (var5.func_96653_e() != null && !var5.func_96653_e().trim().isEmpty()) {
               var3.add(var5);
            }
         }

         Collections.sort(var3, new Comparator<Score>() {
            public int compare(Score var1, Score var2x) {
               return var2x.func_96652_c() - var1.func_96652_c();
            }
         });
         ArrayList var10 = new ArrayList();

         for (Score var6 : var3) {
            ScorePlayerTeam var7 = var1.func_96509_i(var6.func_96653_e());
            String var8 = var7 != null ? var7.func_96668_e() + var6.func_96653_e() + var7.func_96663_f() : var6.func_96653_e();
            var10.add(stripAll(StringUtils.func_76338_a(var8)));
         }

         Collections.reverse(var10);
         String var12 = stripAll(StringUtils.func_76338_a(var2.func_96678_d()));
         return bedwarsStatus(var12, var10);
      } catch (Exception var9) {
         return -1;
      }
   }

   private static int bedwarsStatus(String var0, List<String> var1) {
      if (!var0.startsWith(S.d("y4IJuSh6Z+1IXRg/UsEEtA==", 1942329242))) {
         return -1;
      }

      for (String var3 : var1) {
         if (var3.equals(S.d("Lzb1sXFX4z156eB4uSOHh1ttWKc=", -939216105)) || var3.startsWith(S.d("R+RFTcWmg7d0cl6SCKHNPfUv7LugEw==", 1914927636))) {
            return 2;
         }

         if (var3.startsWith(S.d("eB7WzAP1nKbTD/Yw", -1785399211))) {
            return 3;
         }
      }

      for (String var7 : var1) {
         String[] var4 = var7.split(S.d("93oMTQ==", 1387418791), -1);
         if (var4.length >= 2) {
            String var5 = var4[1].split(S.d("HoY=", -745233587), -1)[0];

            while (var5.endsWith(S.d("d54=", 1377355360))) {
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
      return var0 == null ? "" : var0.replaceAll(S.d("k/8IGud0PggCoPtl3GKOUWRtdIJG2min", 169095385), "").trim();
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
