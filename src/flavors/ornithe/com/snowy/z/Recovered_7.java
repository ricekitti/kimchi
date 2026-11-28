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
import net.minecraft.unmapped.C_02777445;
import net.minecraft.unmapped.C_05466191;
import net.minecraft.unmapped.C_19869088;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_43496149;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_74087615;
import net.minecraft.unmapped.C_79370641;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_91543234;
import net.minecraft.unmapped.C_97595263;

public final class Recovered_7 {
   public static final String CAT = S.d("AbjOgCMyhicJaQQ/znEF9rqctdk=", -578301631);
   private static final String NAME = S.d("COqIJV3LLBNoypdwS0vW776M5i0J1Q==", -1359919104);
   private static final long BEG_COOLDOWN_MS = 900000L;
   private static final long MENTION_COOLDOWN_MS = 10000L;
   private static final long MINUTE_MS = 60000L;
   private static final long RECONNECT_FIRST_MS = 5000L;
   private static final long RECONNECT_RETRY_MS = 15000L;
   static final String[] BREAK_MODES = new String[]{S.d("kfs+P2Dy1q4TWoH+svtM9I0cYJI=", -639593825), S.d("tzaLzgoxON8pmRsL7U4=", 1223089778)};
   private static final Pattern GIFT_FROM_RANKED = Pattern.compile(
      S.d("nxzhkjuR+gNy3tmtYnzYlHtC0rHy/5BQvXI0BDUbMCabfduEfdE5lWz9Rtgs6a6ZhxNcudSjs76rUqHBWipKUYERTuBaEbuDGnDVY4Krcg0bGDNngn5IReezo8GagQ==", 595803503)
   );
   private static final Pattern GIFT_FROM_ANYONE = Pattern.compile(
      S.d("MeGRt2gxd/APJxuijDiTG0vX8+U5XaWWxaSKU3U/MUNS2y9AxZHiuGKXC+/KGUxjA4UqvNVGKwcrNp0+FpoiR6OS3BX3mefsqDY=", 1321309686)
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
   private final List<Recovered_7.Scheduled> scheduled = new ArrayList<>();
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
   private C_91543234 lastServerData;
   private C_91543234 connectedServer;
   private long reconnectAt;
   private int reconnectTries;

   public Recovered_7(Configuration var1) {
      this.enabled = var1.get(
         S.d("xzHsWGClu4oRY/GgO0ojuELcgfE=", 193173148),
         S.d("D7DgmZjSBSevSeiJXnM=", 970864421),
         false,
         S.d("o/S1nNipA8Ps2ntrruzE2RvAzpgCrFsk53YQ/SoRhbPp+OpX9a5PK8hbBFe7YQWB/QSR7vkhRAIaXC5g1VYL7kCSn58/L6NYSFjPL3ZjGScmsLH+F3U=", 1422725930)
      );
      this.lobby = var1.get(
         S.d("VcpfnTpXfrQ14v99jVke1VNGtaQ=", 823489586),
         S.d("A2S+FH3JiYqLug==", 1875837517),
         1,
         S.d("M2Cyupd+eBTlZK5AFzLrTgkzAAlRWY3j4DNnAVy+GETtJFKckv0eZH4mGdVaRHWt+HLuYl5F+MTFC+h9", -1484656756),
         1,
         60
      );
      this.takeBreaks = var1.get(
         S.d("tCexPFQLC8h90/NSVosm9d5Phj0=", -1225705491),
         S.d("vrpXKe5H8gjRe74QjPvOCXTjIS3dmw==", 570240002),
         true,
         S.d("popTWZgqkw6XAsoJrj2g9jvaLEr2z0fGn2g01mt/vLh7Top465AWf05RiMiWMOmyyALQGroK2z8=", 1064605558)
      );
      this.breakEvery = var1.get(
         S.d("ohODeVOCP1wVjgaH70oYcTdnxuI=", -620288399),
         S.d("WZm1skfCFffUDaDPENL8+Y3Uon+PjSvdvca3iHyJdbZKTg==", -1674175525),
         120,
         S.d("lP8ekcXYKGZtXHOOk8FtHjgoGiYqn1AaMJCeIpXBcKL649W7dFxA12desj+Ajg==", 359130970),
         10,
         480
      );
      this.breakLength = var1.get(
         S.d("7sR2xEobzAYkXnczM3XNjWKg5FI=", 442047404),
         S.d("MUjBzJ6Amh8YnrhcK3PY5gwaOn/0AiP3T62PVM2ZFk2ukb0P", 726671646),
         10,
         S.d("cxTQsVugDU2egwNO5GNTjmUfGqR273hfqAEb4PdBNI3JlDMG", 595733874),
         1,
         120
      );
      this.breakMode = var1.get(
         S.d("8dc27GOGvBul1gjJd+JP38I/huY=", -1510707228),
         S.d("Z4SIJSM800yQlLvk0xn/BZV7GAI=", 2064011439),
         S.d("RZK8VxIY4psHMI+PdefAqORLBxc=", -559568002),
         S.d(
            "CySY+NlCfrPlhtX1iogMvbzOF0IcD0wm292ccC0BpM5R3nQeexjEnXrzKJtFK5ng03cWkBOPA7eviE3O4zMUSST8ledqZRGwYXQTXIEvl6vYwzP1mtq/5BcyvDd3Ihwp+HrW18uDhpmPx7KXSlBJfYuyqytWkoX2MWzbmUHdokeIrHsCaO7Zg4zebpm7Q0MuAJj3CFeGhkaYRLos4lWiKX36NIQ=",
            1733876275
         ),
         BREAK_MODES
      );
      var1.getCategory(S.d("UN1zJj+QRu5xO1tGJuv6bAy7UtY=", -423024451)).remove(S.d("DPkZ/J1GG3TgPWZBuR35mlTM1DgzMpV4T5QeCQ==", 1731765930));
      var1.getCategory(S.d("3M7s0t5L54KqkxVVRQu2Ar6qZYE=", -203090154)).remove(S.d("j27xdKlwgJlKsDa6vy36GNhybRV+9lQfGP+HFI4vCAY=", 443503750));
      this.autoAccept = var1.get(
         S.d("6CddMtC3luckdwXeO21nILSrY8w=", -555276147),
         S.d("YxQ1B9gceSsXZlWumKdZ6uEpwKghMrQn", -31502664),
         true,
         S.d("mfcGJ8JIG56poica4t2gewCKntNAn5AIjUHXMRqTbWpqO6MVaLopWFHOlY25XeForR8nnIpwjN2mXjuFqcJkVNTchQ31m7W3mXg=", -837110474)
      );
      this.thankMessages = var1.get(
         S.d("yFpJO70kymFcXLHEcG1JetGaNm0=", 573395930),
         S.d("aAlvbq/nQdrDmoLDE4RfSVRJBQhJl0iP+SVcjg==", 1473011927),
         new String[]{S.d("WImsRKaU", 1009545642)},
         S.d("h8m8dwS7nSU0QQZ1W2ZaX5Ed9Ef+BHTUC221wfCxUhIIApLYos4oC0OwVM7OiOreKTJuGvTCawM776lX+BDpfIXPQhsGQA==", 437076075)
      );
      this.begOnGifts = var1.get(
         S.d("EM9bhk6mVYv5R+YoOd5K+5O6IPI=", 1656173328),
         S.d("Azgoqmy3jxY0Gxu64iGnB/ayz0fE4HVz", -1858050415),
         true,
         S.d(
            "MXeyrsmOSZWlGlN+QwzBNCpElqV02fLJthVWiwYnzP1LU1XQsuAm8+7yTgtZvunFPiHa6KNZFU576QioDPYNxxoNAmBVlwEmlZe2hyILlFfTMiZmHLfcvmFNlsRVFG5eOn3wyi7NO+PnqckBbWu2Ndq975g=",
            -974418169
         )
      );
      this.begMessages = var1.get(
         S.d("7KlKJ2t4/1TBsDUrFSDEvmlzAgA=", -728635081),
         S.d("dE8Y4J+ueQNcqlDPQZ6mLLW5V/P7r9lb", -1039068903),
         new String[]{S.d("1kP/J0F2F3JXpcUt/hn88w==", 1976348663)},
         S.d("tAYpwyvlseZastg8VXalwva8nq7bkbcLGi58IHLibEaDK9J8iY6yEXgmHiw2DnYRJthL7ufGpOW1AHCWJGOMTOBm", 506480723)
      );
      this.replyMentions = var1.get(
         S.d("rvrFgHCJ8RUPljU2+S57jMgrtMo=", -1043858941),
         S.d("JC5GBQ9FvzG2jq6WR6Jkwrigk2stGa3Ai8XS1PJZSvUUYA==", 1052825565),
         true,
         S.d(
            "VPkyoX8NS0fbVdoamarMu7L+Edw1ObRFSvAtiaEPaEAseO/3TjPqMU+475pm1rQCClzUIgGVWdNDSK20OKTVgtsiJpAnI5iXTRtu2mFstsk7P+J24Emn+R7ql7kO6w4gp9hK47ONwLHFGA==",
            -501589093
         )
      );
      this.mentionReplies = var1.get(
         S.d("DhN449oLcpY1T1buDXRJoJELNVQ=", 676338836),
         S.d("5fvkc9GSARUoqWzq2tl4bCEpze/7AglJgIaiNj8m", 332809812),
         new String[]{S.d("i5jYr9VqK2U=", -1135653538)},
         S.d("0rT4vvFu9iF823DJL/AytPfeLW8TZDBMysnM351pX/gX0w2T7CcVbc6kRk44BMHz", -1300441920)
      );

      for (String var5 : new String[]{
         S.d("04GnA5CDxDiclD99oM5BrLV9az7/yoVDe28=", -784476143),
         S.d("UDykX7gURkYhh4rUdJuUUFGkrzq2fg==", 313776445),
         S.d("iaYuFFpwTjLuMKqeRHw=", 728142621),
         S.d("SP6Ek+rwstsXpbRmlO7IrFLrXQo=", 1720838377),
         S.d("31MwW/zOa5Qn6p6UF8InQxRvlt+YfjDk", -897205156),
         S.d("wreOIGvI4wH5dHZJK2oNZPo6eE0qEw==", -1591175404)
      }) {
         var1.getCategory(S.d("4A6bdwvUSyB4XMXrzzkkGLYuVWs=", -431048772)).remove(var5);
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

   private static void emptyHand(C_57778754 var0) {
      if (var0.f_29439708.m_27760697() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (var0.f_29439708.f_35249023[var1] == null) {
               var0.f_29439708.f_13682807 = var1;
               return;
            }
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            this.reset();
            if (var3) {
               Conditions.toggled(S.d("aO8CDYweTmXx9QZmo/1wBrb+ZvVtFw==", -397073748), true);
            }
         }

         if (var3) {
            long var4 = System.currentTimeMillis();
            if (this.onBreak) {
               if (var4 >= this.breakStartedAt + this.breakLength.getInt(10) * 60000L) {
                  this.endBreak(var2, var4);
               }
            } else if (var2.f_70816363 instanceof C_19869088) {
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
               C_57778754 var6 = var2.f_28396371;
               if (var6 != null) {
                  emptyHand(var6);
                  if (var2.m_73689431() != null) {
                     this.connectedServer = var2.m_73689431();
                  }

                  if (this.reconnectAt != 0L) {
                     Conditions.message(
                        S.d("chag8RF5coA/hChKfYlHCSwe/nBdhg==", 1150657683),
                        S.d("nXc2vPraJse0WgizQFLrY4B9sGDW8FHOq9w=", -993409432)
                           + (this.reconnectTries > 1 ? S.d("yumyR2d/lH2WAVqG+50=", 1399799524) + this.reconnectTries + S.d("kzsup6jTltpUb1lj", 462257611) : "")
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
                        var6.m_83442988(S.d("6SdALOuuBPx1Tg==", -357783070));
                     } else if (this.initTick == 80) {
                        var6.m_83442988(S.d("0bx/RyfHtGttAglkteKTG9GaEX3IEw==", 1518449713) + this.lobby.getInt(1));
                     } else if (this.initTick == 120) {
                        var6.m_83442988(S.d("FnHjL213cuA=", 411485032));
                        this.initialized = true;
                        this.walker.reset();
                        Conditions.message(
                           S.d("MW7B3QOJm2cfcWN/IbEAh1iOUV96SA==", 1499056260),
                           S.d("3QXzWFZCJe/Zkrg61IxNYYU5Z3dxpldUh10RMzolLnE2XQ==", 780274763) + this.lobby.getInt(1)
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

   private void startBreak(Minecraft var1, C_57778754 var2, long var3) {
      int var5 = this.breakLength.getInt(10);
      this.onBreak = true;
      this.breakStartedAt = var3;
      this.breakDisconnected = !S.d("VugP+M0hlv/6z3SSHyM=", -831461559).equals(this.breakMode.getString());
      this.walker.reset();
      this.scheduled.clear();
      if (this.breakDisconnected) {
         this.lastServerData = var1.m_73689431();
         Conditions.message(
            S.d("KHINXVnLYhkJVp2uiF9iYqauRyH5wA==", -1061677142),
            S.d("pR0WAU6e98abes0YxcdzlEoBdmJkQrNMWKm4vDSPu3CVC1UMwkrVNIQxoSEUi1we2Fp7lNrJP8a9h7NsUCBocst8pi+zOuNq+dvNQwxmCd2sfg==", -2096019929)
               + var5
               + S.d("5yobB/Nvqaw=", 1550541737)
         );
         if (var1.f_26407825 != null) {
            var1.f_26407825.m_99760164();
         }
      } else {
         Conditions.message(
            S.d("yEiNwtEtbn8GZqZN5VgVWZv2gcqylw==", -1477798117),
            S.d("2DNQM57cE8sVBpj0HheurXEfaWcagY6ihUOJqha+R227pDtLTXSKBss+jinu08AdsByxq/2StJBcQ+iGao6hxhlRYEkwJubrXO6jB5gHbSqVPAPg", -1348564931)
               + var5
               + S.d("yND9ews0+IM=", 1559455465)
         );
         var2.m_83442988(S.d("OLfexffpAA1RPg==", 1724275953));
      }
   }

   private void endBreak(Minecraft var1, long var2) {
      this.onBreak = false;
      this.sessionStartedAt = var2;
      this.initialized = false;
      this.initTick = 0;
      if (this.breakDisconnected) {
         final C_91543234 var4 = this.lastServerData != null ? this.lastServerData : var1.m_73689431();
         if (var4 != null) {
            final Minecraft var5 = var1;
            var1.m_78135006(new Runnable() {
               @Override
               public void run() {
                  var5.m_52715402(new C_43496149(var5.f_70816363, var5, var4));
               }
            });
         }
      }
   }

   private void reconnect(Minecraft var1) {
      final C_91543234 var2 = this.connectedServer;
      if (var2 != null) {
         final Minecraft var3 = var1;
         var1.m_78135006(new Runnable() {
            @Override
            public void run() {
               var3.m_52715402(new C_43496149(var3.f_70816363, var3, var2));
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
      this.scheduled.add(new Recovered_7.Scheduled(System.currentTimeMillis() + var2, var1));
   }

   private void sendDue(C_57778754 var1, long var2) {
      Iterator var4 = this.scheduled.iterator();

      while (var4.hasNext()) {
         Recovered_7.Scheduled var5 = (Recovered_7.Scheduled)var4.next();
         if (var2 >= var5.at) {
            var4.remove();
            var1.m_83442988(var5.message);
         }
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && !this.onBreak && var1.type != 2 && var1.message != null) {
         C_57778754 var2 = Minecraft.m_20213497().f_28396371;
         if (var2 != null) {
            String var3 = var1.message.m_30058393().replaceAll(S.d("Lugk2A==", -1741334119), "");
            long var4 = System.currentTimeMillis();
            boolean var6 = var3.contains(S.d("mtA=", 2056332491)) && var3.contains(S.d("5p4=", -310728456));
            if (var3.contains(S.d("AxMUks8IhoYGjQXk", -924153925))
               && (var3.contains(S.d("tsql2B/+SM0sn4t+47I=", 1205091443)) || var3.contains(S.d("26QLCZfbJUWuB/IknyI=", 1364669241)))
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
               if (!var8.contains(var2.m_98997855()) && var9.contains(var2.m_98997855())) {
                  this.onMention(var4);
               }
            } else if (var3.contains(
                  S.d("DIW+aKIxU2MCjRBC3do0HbnGLbW8GSfMyR3LVGcqOLt7zrlfHdhIJud+SMKyxbNbYqxFjJBzHr2o2jFxhEDGyFBZZQ6MayJBydOvZfBwrjER2WReOK7TvQ==", -1898711345)
               )
               || var3.contains(S.d("UZk8Al4/Aib5GA==", 53213185))) {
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

   private void checkForBook(C_57778754 var1, long var2) {
      if (this.autoAccept.getBoolean()) {
         for (C_88708284 var7 : var1.f_29439708.f_35249023) {
            if (var7 != null && var7.m_23235460() instanceof C_05466191) {
               int var8 = System.identityHashCode(var7.m_26390291());
               if (var8 != this.lastBookHash) {
                  this.lastBookHash = var8;
                  this.processBook(var7);
                  break;
               }
            }
         }
      }
   }

   private void processBook(C_88708284 var1) {
      C_74087615 var2 = var1.m_26390291();
      if (var2 != null) {
         C_79370641 var3 = var2.m_95654166(S.d("fuq3gZMI9EtOlA==", -1716798075), 8);
         StringBuilder var4 = new StringBuilder();

         for (int var5 = 0; var5 < var3.m_89439680(); var5++) {
            var4.append(plainText(var3.m_13831592(var5))).append('\n');
         }

         String var11 = var4.toString().trim().replaceAll(S.d("/yA59w==", 1863201032), "");
         Matcher var6 = GIFT_FROM_RANKED.matcher(var11);
         Matcher var7 = GIFT_FROM_ANYONE.matcher(var11);
         String var8;
         String var9;
         if (var6.find()) {
            var8 = S.d("MLU=", -1505945910) + var6.group(1) + S.d("Pp0vUQ==", -1161838555) + var6.group(2);
            var9 = var6.group(3);
         } else {
            if (!var7.find()) {
               return;
            }

            var8 = var7.group(1);
            var9 = var7.group(2);
         }

         Conditions.message(
            S.d("Qcq0Gk2iiD2GqB9V9bym7Cvfn7vnTw==", 2023315088),
            S.d("b3BZ488sp43SQzIOPwpAt7/KX2lXUuZ9", -1390147842) + var9 + S.d("KDhddoIHMpYvY35o", -702414852) + var8
         );
         this.schedule(S.d("RzpdN/ck6zHrOSrEva8Pe1goq73vR8V1nUUG2h6w0zT0CYxK/eVZt81oVb0=", 1977583416), 3000L);
         String var10 = this.pick(this.thankMessages);
         if (var10 != null) {
            this.schedule(S.d("WLggeOeVaaM=", 1783337004) + var10, 6000L);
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
         if (var0.getAsJsonObject().has(S.d("f5c3CvsJJIM=", 994988805))) {
            var1.append(var0.getAsJsonObject().get(S.d("cYuYU/IP4bk=", 1425680448)).getAsString());
         }

         if (var0.getAsJsonObject().has(S.d("/mCkVv4ao02XDQ==", -1097220232))) {
            var1.append(textOf(var0.getAsJsonObject().get(S.d("yzXjYUN0+nUHtQ==", 747884541))));
         }
      }

      return var1.toString();
   }

   private static int readBedwarsStatus(Minecraft var0) {
      if (var0.f_26407825 == null) {
         return -1;
      }

      try {
         C_73166169 var1 = var0.f_26407825.m_63054104();
         C_30593188 var2 = var1 == null ? null : var1.m_63794212(1);
         if (var2 == null) {
            return -1;
         }

         ArrayList var3 = new ArrayList();

         for (C_25287165 var5 : var1.m_58722273(var2)) {
            if (var5.m_94164059() != null && !var5.m_94164059().trim().isEmpty()) {
               var3.add(var5);
            }
         }

         Collections.sort(var3, new Comparator<C_25287165>() {
            public int compare(C_25287165 var1, C_25287165 var2x) {
               return var2x.m_68168285() - var1.m_68168285();
            }
         });
         ArrayList var10 = new ArrayList();

         for (C_25287165 var6 : var3) {
            C_97595263 var7 = var1.m_42132668(var6.m_94164059());
            String var8 = var7 != null ? var7.m_92719207() + var6.m_94164059() + var7.m_59892403() : var6.m_94164059();
            var10.add(stripAll(C_02777445.m_45487430(var8)));
         }

         Collections.reverse(var10);
         String var12 = stripAll(C_02777445.m_45487430(var2.m_42112106()));
         return bedwarsStatus(var12, var10);
      } catch (Exception var9) {
         return -1;
      }
   }

   private static int bedwarsStatus(String var0, List<String> var1) {
      if (!var0.startsWith(S.d("q86FaFke9Rhd47wrHLqynQ==", 1251077202))) {
         return -1;
      }

      for (String var3 : var1) {
         if (var3.equals(S.d("4rGGtVlY+ZTfIACzqTJGRnJpgEI=", -1989927026)) || var3.startsWith(S.d("DyTj76g6gIkk7XpWE3Yhdu+NGH1muw==", 1905279258))) {
            return 2;
         }

         if (var3.startsWith(S.d("SU70DqOSVL5nOqTY", 541742629))) {
            return 3;
         }
      }

      for (String var7 : var1) {
         String[] var4 = var7.split(S.d("egJjwg==", -1526987319), -1);
         if (var4.length >= 2) {
            String var5 = var4[1].split(S.d("O/k=", 1695485071), -1)[0];

            while (var5.endsWith(S.d("9U0=", 1774144842))) {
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
      return var0 == null ? "" : var0.replaceAll(S.d("L+sMRx802h0M+OSWcjSq0zX1CsvmNbLz", 2037390841), "").trim();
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
