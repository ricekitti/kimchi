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

public final class Recovered_3z {
   public static final String CAT = S.d("7fXbb2kuFHHRw+rUgdf5hY9Jmd8=", -117574550);
   private static final String NAME = S.d("16ie4Yn4piiRBRvLxKTVESjfE4XWkQ==", 1431162580);
   private static final long BEG_COOLDOWN_MS = 900000L;
   private static final long MENTION_COOLDOWN_MS = 10000L;
   private static final long MINUTE_MS = 60000L;
   private static final long RECONNECT_FIRST_MS = 5000L;
   private static final long RECONNECT_RETRY_MS = 15000L;
   static final String[] BREAK_MODES = new String[]{S.d("4UJpTm2i7aQYzGCarHrtBnn2xHw=", -1005457061), S.d("caGCbhDe/s2vSyDhxZ0=", 1783962632)};
   private static final Pattern GIFT_FROM_RANKED = Pattern.compile(
      S.d("5D4pbWtUBO4g4wyalFlxoz41Z8vZlKwoHvBQ1qF7D8UWGLS8mZNADtpB6cK+QMikQ2mZaev9T0b18moHuG6RyvqcjYYcasg9dE+QVH14bOs6sS9HXwtEoNRfwBDsbg==", 2133245045)
   );
   private static final Pattern GIFT_FROM_ANYONE = Pattern.compile(
      S.d("xF98JDYoMlJ6B2opmxOhbPZi126nRjZU/OvqwAlzzkEj5Og37B1R6tSP8VKaBXXOytiX1udjYuTUpi+EGQ1hMCKCo36i54cZc2U=", 961726121)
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
   private final Recovered_40 walker = new Recovered_40();
   private final List<Recovered_3z.Scheduled> scheduled = new ArrayList<>();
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

   public Recovered_3z(Configuration var1) {
      this.enabled = var1.get(
         S.d("SEo28cyv2GBE21rLajdR/EJZygA=", -355409469),
         S.d("3/MVdYDcS9uOucrIp7g=", 876583091),
         false,
         S.d("pMqMj0hIN/M2hJj1g0m/ec/0kV0zoLnpa19EYY78dqwuBP8mvJUdirRwi9GSl6k67ACN7+gn9c+75qOFFzc5ulJSjnNnU52K8ZGHKECvkhsKH2N3jxk=", 100416714)
      );
      this.lobby = var1.get(
         S.d("I1pxhVnIEY4fbBU+vEvLSut1lH0=", 977115566),
         S.d("Wvt/wkghbLDT4A==", 1077913766),
         1,
         S.d("Soqv/3D4cUAmqiUoylo1YjRgim9ZVrmoZd5iJSa9aB/U3lnLlk6RmHly+EIwaMxLyom8b8TZYFBEAWcq", 1636447995),
         1,
         60
      );
      this.takeBreaks = var1.get(
         S.d("ac/0gNE/YAjEtM6pBpb3vtQqKFY=", -1407338617),
         S.d("GEKkAJvvUllF9xvllVx28kdnmuB3YQ==", 276650840),
         true,
         S.d("RNMNn5NNmWmGIfMXgWyfzCqhuzecDRaAy/DU7yV4JutiutCahUL1UMNwYQOIlfCc20fKOmsrVDk=", 90064799)
      );
      this.breakEvery = var1.get(
         S.d("YPoxapUhgdh/3z1ef0zemMxlB9o=", -199296343),
         S.d("THNegX9JNrgzLYNlK5RC+cfcVYsYmHDUi9/RDyz8aAykzw==", -1759065125),
         120,
         S.d("YJHmAZYGyFbuvIe1lYC8TDjdeQ6WN+4pBXnYwDS80LSleoZjkIGgOJvJW5cQKQ==", 658617679),
         10,
         480
      );
      this.breakLength = var1.get(
         S.d("pUcY0NK8GmqVCZhKkaUxMcIsn7o=", -1826382146),
         S.d("wQ/IvQZv2SAgL/uBdV9/PflCZp7NOEho1Aai/5aelRmM2r/p", -906150367),
         10,
         S.d("JcsVZvyduTlTK3P8XomeI+h0eTy+mHQv8iiHgYG5JWvH+epy", -797740165),
         1,
         120
      );
      this.breakMode = var1.get(
         S.d("DcJ8+uBdESx0SATdmgwJzptwV18=", 1877608470),
         S.d("eOD/h6JQ0uWyEkWeo5eeHXxMbDQ=", -1161840199),
         S.d("hlfr65l22j0gai4xRPdmyB94qws=", -1253041178),
         S.d(
            "o+yUswvq5l3nLVGZiYD93+SeCzfn4n4hdLTEVMmbxI8m9zFgr9Dg+mfoB66TRfPWpytamfGv1BE2w2TfDRNLWS4RFS4JgsPCbn9usUflqS6FHoFFvGaznDcxU/8DgIuWzXnmCZ/+8eTAJyCY4EX4WVvovtUHBj6/ByiXRQ6zXlu8qpgg6/854o8s+qvYGXDoaDzgCHHSXgk6yR27UIN8atkCHHE=",
            -1734401374
         ),
         BREAK_MODES
      );
      var1.getCategory(S.d("6+vyvjhRzDVExhalGfvwAQw1UrE=", -1920933086)).remove(S.d("oGgX0saio6Iv+8iDaa1ypMMmDgLRlNs7AM9GGA==", -150144461));
      var1.getCategory(S.d("kQbVlep0ZG7zVf6ERi6XZMGbsT4=", 608601492)).remove(S.d("9w4QeSZ91Zz4scYU1JSw4RGLoTLsC7j3aXXmeDEU1ZU=", -1005206036));
      this.autoAccept = var1.get(
         S.d("Hh96ujIVRO2euQiY2ZBTYv/2qVM=", 1220736753),
         S.d("jVrSr+/euahE43eEXgl3QhIHcIocK2vx", -1821171135),
         true,
         S.d("0duKW0CojA+brt9HV8yXfgrbrTnMBSSTq1TKYDYbWxNG2ttOCdJ5TtvR9hgcGldiEE/vffuftgyKt/uhpm5H3oMuDCLD5q2QdOM=", -723429869)
      );
      this.thankMessages = var1.get(
         S.d("9qazobl7fpzehml3W3uAMzDYs4Q=", 1310472836),
         S.d("7ufuyG6vIPDpqxz15Ni45TllhQQA04UGIYDpVw==", -1076194208),
         new String[]{S.d("mmbvHN++", -1399717079)},
         S.d("PCWFXUMHjdpk4lH5PSGtFlWcrcFaFZdSR8pqiCnv+u3LOGKsMXOiQUVh6/vtG7XlrC2ZTmRyp6T9ofoyNeXps0VVLZ5oOQ==", -1957440759)
      );
      this.begOnGifts = var1.get(
         S.d("ET+arAQnPLAvejJYG2Upv6tuAns=", -1557814143),
         S.d("ASxBV2AO6uABjGEx2gssGH5ZnBzj7ShB", 344149310),
         true,
         S.d(
            "Zu2kVks2pfnlkow9wUGVLxPpWLuoBd0Rg4qEewK14DrEgdq+lJdEE6z5rLXDgydOJNeqDLgucUAfA3MH4SfwA2/B320ilDBX5t5UzGANv6zUPeQHylAnsCYSAKsgpesJOK7RuYukIYWUeMju8Mbz3IssC6Y=",
            -1205742484
         )
      );
      this.begMessages = var1.get(
         S.d("Y3C0snqyzjY2XxuQIF7YbmvAmKE=", 711348624),
         S.d("eFzQQxbwam6kw+cm9K9xXaaHQ9NMh9DH", -1866643571),
         new String[]{S.d("a1nUyr/xdXSJFCow+XNIBw==", -1704031717)},
         S.d("gDpIBWtxkpz0MlgprTti9HPh48v4/tyv6lhugTD6wAtpO2HxSkAFYeIVKsmTE2x0J6yzVAJ0Gz3jUci4gRMa0unR", -1680640250)
      );
      this.replyMentions = var1.get(
         S.d("+QYlw24gAU3nLmR3ecHpn46GlZA=", -401477079),
         S.d("l6E98LYGTGGsHDDfdaW0JoCnEhd5+fIW6dyNLqylJTuS4A==", 1940047303),
         true,
         S.d(
            "qDEqGI5nCvxTgDIQgYXFue9vCo5Sl3aHojLj/WXu9d0j5kE/kHmUuwukThudz+DxmCHjRnB2QkfF9jn/AwrsWuVS9OmMxYM+MG4uFdeMzXxphupfX7VpHPjcinXJSdQ8qR1/GvVBcIQP7A==",
            -1946474138
         )
      );
      this.mentionReplies = var1.get(
         S.d("mKjtp8cjpDe67c/YL/XSOXyNpe8=", -1764022029),
         S.d("KP4mVYAJ2nLzvTlkNKI0dNCu8y9X6IdXJwyymU6F", 1351067631),
         new String[]{S.d("yq33OXMNfIc=", -1909397270)},
         S.d("IeRnu4ff18rm0SE0NUX36iJVWdZoEMnSO92r1E3yqfPt1ei90VmFItbmwL9cjgcF", -773882954)
      );

      for (String var5 : new String[]{
         S.d("qmkJCLIijAGDx+4muf4wBdagQN2aJ+KM0Xc=", 1937009909),
         S.d("1QlylPbBhoSODEeU4aDGsGLteztwdA==", 2118385423),
         S.d("CJy2rjLjCOz/M24PBgQ=", 939874734),
         S.d("O5yQIaEVhj4wh0cAFqBLacmXyFM=", -997838489),
         S.d("D0yc1pR2f4T3mVg8RlijG3o/csQK6ru6", -1252644204),
         S.d("8nrlgrPkLocE1a3yD12BSVBKz+Dq2g==", 838096503)
      }) {
         var1.getCategory(S.d("0oUeMnw+h6B/RliV0cCG1wFy2n4=", 1180821870)).remove(var5);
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
      if (var0.inventory.getCurrentItem() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (var0.inventory.mainInventory[var1] == null) {
               var0.inventory.currentItem = var1;
               return;
            }
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.getMinecraft();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            this.reset();
            if (var3) {
               Conditions.toggled(S.d("75jyrO9u8YHQ2ij9zXQa4+wReFACmA==", 550767977), true);
            }
         }

         if (var3) {
            long var4 = System.currentTimeMillis();
            if (this.onBreak) {
               if (var4 >= this.breakStartedAt + this.breakLength.getInt(10) * 60000L) {
                  this.endBreak(var2, var4);
               }
            } else if (var2.currentScreen instanceof GuiDisconnected) {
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
               EntityPlayerSP var6 = var2.thePlayer;
               if (var6 != null) {
                  emptyHand(var6);
                  if (var2.getCurrentServerData() != null) {
                     this.connectedServer = var2.getCurrentServerData();
                  }

                  if (this.reconnectAt != 0L) {
                     Conditions.message(
                        S.d("ZydRSXbEe9ftWUiTRxLF4d8XiJ4ZdQ==", 603605606),
                        S.d("L50ISP7DO+wyKVbU8TjiXbCGl3q9m37jBdM=", 269058253)
                           + (
                              this.reconnectTries > 1
                                 ? S.d("02OLl3FvgLbVRJ9QqPQ=", -114929142) + this.reconnectTries + S.d("OVRHJEeG3cSELi1R", -283807404)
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
                        var6.sendChatMessage(S.d("PVSnLv1Doparmw==", 67916432));
                     } else if (this.initTick == 80) {
                        var6.sendChatMessage(S.d("LlaWDnH53uUvMWKNdrtGjs0LEA10KQ==", 924778658) + this.lobby.getInt(1));
                     } else if (this.initTick == 120) {
                        var6.sendChatMessage(S.d("6Rbt0taEW6M=", 1556844558));
                        this.initialized = true;
                        this.walker.reset();
                        Conditions.message(
                           S.d("23uoDc/SfJ6cXmol9FYcbOCpC2DPIA==", 1596987070),
                           S.d("o3TtFdhICgbICpmAC8SlTKsl6y8FdeLbWurhtrXwnohxpw==", 914802572) + this.lobby.getInt(1)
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
      this.breakDisconnected = !S.d("MxOof3h4bC5udvf6ff0=", 287134695).equals(this.breakMode.getString());
      this.walker.reset();
      this.scheduled.clear();
      if (this.breakDisconnected) {
         this.lastServerData = var1.getCurrentServerData();
         Conditions.message(
            S.d("8J/zcDGCcFKm37aXtiZRxCxDRhOAFQ==", 1287142163),
            S.d("fHoMIv5k+EkukPKnhBZxryEl36Tcy3EvOMTBwwMYu3M+igmzg8vy3oF5mMw9R4dr7mwTeoUOxMVH4KPv0qb4lBgPKW5T/m/Y+RJGgC8siG2heg==", -1037661744)
               + var5
               + S.d("4yocobTzt0w=", -297839317)
         );
         if (var1.theWorld != null) {
            var1.theWorld.sendQuittingDisconnectingPacket();
         }
      } else {
         Conditions.message(
            S.d("e4zD8fTUN/rHhjilNw7KDuXHwz1rTw==", -730791265),
            S.d("2FgxoT44/cnW9O4PX2nbdU6/9IK1NeAQAaNaamSM3to7Re+QHz+UKn/kvZLNln7szJVZkgcOWMNoYB0FGgytlwJ7VLFsvYg2ZdxEyctZR/ZMeJws", -1797816219)
               + var5
               + S.d("Ct8v6fHJidc=", -1010812649)
         );
         var2.sendChatMessage(S.d("44M+xGgOYH9m+Q==", -1440873507));
      }
   }

   private void endBreak(Minecraft var1, long var2) {
      this.onBreak = false;
      this.sessionStartedAt = var2;
      this.initialized = false;
      this.initTick = 0;
      if (this.breakDisconnected) {
         final ServerData var4 = this.lastServerData != null ? this.lastServerData : var1.getCurrentServerData();
         if (var4 != null) {
            final Minecraft var5 = var1;
            var1.addScheduledTask(new Runnable() {
               @Override
               public void run() {
                  var5.displayGuiScreen(new GuiConnecting(var5.currentScreen, var5, var4));
               }
            });
         }
      }
   }

   private void reconnect(Minecraft var1) {
      final ServerData var2 = this.connectedServer;
      if (var2 != null) {
         final Minecraft var3 = var1;
         var1.addScheduledTask(new Runnable() {
            @Override
            public void run() {
               var3.displayGuiScreen(new GuiConnecting(var3.currentScreen, var3, var2));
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
      this.scheduled.add(new Recovered_3z.Scheduled(System.currentTimeMillis() + var2, var1));
   }

   private void sendDue(EntityPlayerSP var1, long var2) {
      Iterator var4 = this.scheduled.iterator();

      while (var4.hasNext()) {
         Recovered_3z.Scheduled var5 = (Recovered_3z.Scheduled)var4.next();
         if (var2 >= var5.at) {
            var4.remove();
            var1.sendChatMessage(var5.message);
         }
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && !this.onBreak && var1.type != 2 && var1.message != null) {
         EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
         if (var2 != null) {
            String var3 = var1.message.getUnformattedText().replaceAll(S.d("oLCLqw==", -1172871979), "");
            long var4 = System.currentTimeMillis();
            boolean var6 = var3.contains(S.d("naU=", -2083347483)) && var3.contains(S.d("ojU=", -519950697));
            if (var3.contains(S.d("bxnDsQ5MlySlUfBk", 322698800))
               && (var3.contains(S.d("FTmp3CcGAZvHU+ey6MY=", -1008905263)) || var3.contains(S.d("MlDxREwRGz0Pm8RCxSA=", 451357489)))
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
               if (!var8.contains(var2.getName()) && var9.contains(var2.getName())) {
                  this.onMention(var4);
               }
            } else if (var3.contains(
                  S.d("W5by5fGCOyGBeGS2+wCpdNPoFYnzRTcEjX+ApWMKQTAshFidcjIZeFzu/YZ5Ugnkc1MfNRsl5DXRr81EeEZ6M/GuyrpmyuZJAAJLx++hgC+9bBu62AJ4og==", 777111077)
               )
               || var3.contains(S.d("n+NBWgzH88RBlQ==", 1995090582))) {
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
         for (ItemStack var7 : var1.inventory.mainInventory) {
            if (var7 != null && var7.getItem() instanceof ItemEditableBook) {
               int var8 = System.identityHashCode(var7.getTagCompound());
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
      NBTTagCompound var2 = var1.getTagCompound();
      if (var2 != null) {
         NBTTagList var3 = var2.getTagList(S.d("zN/UxM7zZURNJg==", -885310842), 8);
         StringBuilder var4 = new StringBuilder();

         for (int var5 = 0; var5 < var3.tagCount(); var5++) {
            var4.append(plainText(var3.getStringTagAt(var5))).append('\n');
         }

         String var11 = var4.toString().trim().replaceAll(S.d("WM0Hqw==", -615377151), "");
         Matcher var6 = GIFT_FROM_RANKED.matcher(var11);
         Matcher var7 = GIFT_FROM_ANYONE.matcher(var11);
         String var8;
         String var9;
         if (var6.find()) {
            var8 = S.d("Gfw=", -1008995082) + var6.group(1) + S.d("3hsgpw==", 225189227) + var6.group(2);
            var9 = var6.group(3);
         } else {
            if (!var7.find()) {
               return;
            }

            var8 = var7.group(1);
            var9 = var7.group(2);
         }

         Conditions.message(
            S.d("oR6Vjkfqkj635sQEa72WQjXzkHwwcA==", -402835123),
            S.d("Xk387mybH6Qyjg81YsMcGxnXRyIaEm7q", -1913991468) + var9 + S.d("nJcEfRmHRcoQQpqj", 1567684210) + var8
         );
         this.schedule(S.d("D96gd6HigUayrs7t50XmZki3+zKWajAeYr7KYghDXPC6ua8+wf3VtTBQI0o=", -1825429707), 3000L);
         String var10 = this.pick(this.thankMessages);
         if (var10 != null) {
            this.schedule(S.d("XyrR6OT2kyM=", 1973244120) + var10, 6000L);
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
         if (var0.getAsJsonObject().has(S.d("ZRqd4HHFVuE=", -1106337077))) {
            var1.append(var0.getAsJsonObject().get(S.d("RhS9GclK1mM=", -1112706482)).getAsString());
         }

         if (var0.getAsJsonObject().has(S.d("2QJ6d+qDd5JGcQ==", -334920916))) {
            var1.append(textOf(var0.getAsJsonObject().get(S.d("hyDr1eP785RqHA==", -1306474400))));
         }
      }

      return var1.toString();
   }

   private static int readBedwarsStatus(Minecraft var0) {
      if (var0.theWorld == null) {
         return -1;
      }

      try {
         Scoreboard var1 = var0.theWorld.getScoreboard();
         ScoreObjective var2 = var1 == null ? null : var1.getObjectiveInDisplaySlot(1);
         if (var2 == null) {
            return -1;
         }

         ArrayList var3 = new ArrayList();

         for (Score var5 : var1.getSortedScores(var2)) {
            if (var5.getPlayerName() != null && !var5.getPlayerName().trim().isEmpty()) {
               var3.add(var5);
            }
         }

         Collections.sort(var3, new Comparator<Score>() {
            public int compare(Score var1, Score var2x) {
               return var2x.getScorePoints() - var1.getScorePoints();
            }
         });
         ArrayList var10 = new ArrayList();

         for (Score var6 : var3) {
            ScorePlayerTeam var7 = var1.getPlayersTeam(var6.getPlayerName());
            String var8 = var7 != null ? var7.getColorPrefix() + var6.getPlayerName() + var7.getColorSuffix() : var6.getPlayerName();
            var10.add(stripAll(StringUtils.stripControlCodes(var8)));
         }

         Collections.reverse(var10);
         String var12 = stripAll(StringUtils.stripControlCodes(var2.getDisplayName()));
         return bedwarsStatus(var12, var10);
      } catch (Exception var9) {
         return -1;
      }
   }

   private static int bedwarsStatus(String var0, List<String> var1) {
      if (!var0.startsWith(S.d("4Sq/L2ibTJlwt3n0Ql8htg==", -1750595629))) {
         return -1;
      }

      for (String var3 : var1) {
         if (var3.equals(S.d("4gT6m8yOWNbCIWTvxqMH6/Fxnmw=", 1615294425)) || var3.startsWith(S.d("AlU0u/zZuU6QLsm0ye2rTCRVe4v/kw==", 1508567549))) {
            return 2;
         }

         if (var3.startsWith(S.d("jxm37NcquZHLgxsD", 816399137))) {
            return 3;
         }
      }

      for (String var7 : var1) {
         String[] var4 = var7.split(S.d("0WS5NA==", 1730867722), -1);
         if (var4.length >= 2) {
            String var5 = var4[1].split(S.d("6j4=", -1108956523), -1)[0];

            while (var5.endsWith(S.d("3aI=", 209980618))) {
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
      return var0 == null ? "" : var0.replaceAll(S.d("v9nijQFtQdXV+rzfsU8v9oRkt/pva96l", -402835193), "").trim();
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
