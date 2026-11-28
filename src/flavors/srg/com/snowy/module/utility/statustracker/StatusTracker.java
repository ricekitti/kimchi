package com.snowy.module.utility.statustracker;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.Theme;
import com.snowy.util.Conditions;
import com.snowy.z.Recovered_3u;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class StatusTracker implements HudMovable {
   public static final String CAT = S.d("FVbLnxbgyWgw88HtEyocM0CK1A6VToDIP5g=", 1778481259);
   private static final String NAME = S.d("9mPgOijkRd/MI11CGNYyTgZYASFddQueCURoEA==", -1028820814);
   private final Property enabled;
   private final Property targets;
   private final Property interval;
   private final Property offlineAlerts;
   private final Property sound;
   private final Property showHud;
   private final Property onlyOnline;
   private final Property hudX;
   private final Property hudY;
   private final Property hudScale;
   private volatile long checkedAt;
   private final Map<String, String> uuids = new HashMap<>();
   private final Map<String, StatusTracker.Status> statuses = new LinkedHashMap<>();
   private volatile StatusTracker.Status own;
   private volatile boolean busy;
   private long nextPoll;
   private boolean warnedKey;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("DDKIQe3BylLNkhcBznRkzSLCY1OKpRVeYWTK8Ib6Y+WdCn3x+o75ow==", 1909668449));
         var2.setDaemon(true);
         return var2;
      }
   });
   private static final Map<String, String> BEDWARS_MODES = new HashMap<>();
   private static final int ROW = 11;
   private static final int PAD = 5;
   private static final int HEADER = 14;
   private static final int GAP = 10;

   public StatusTracker(Configuration var1) {
      this.enabled = var1.get(
         S.d("cq6nlTKp2cqmTRLFvE96hNLCZBwsfRmnDwM=", -1411699767),
         S.d("y1ZmED+7MU9SRjxugek=", -403662913),
         false,
         S.d(
            "UtRgbJ/GQ89QCdmx93zKfvBVwx8yY+piBxRKWTkahCSdDa5JwBVtXJC24zvrkMOhx9PJnzdGHyuvkZ3e/MXFIHsZhNPRILa0iWmBWogmj/1GqmKZ+ySW/0R4XOj3yzccDcCPEk8S",
            1902719332
         )
      );
      this.targets = var1.get(
         S.d("MGROXbuORKD2sgY1GHL8GtBYd+h9NS3nHto=", 994412781),
         S.d("7Q0UaexVhEUUeqk30KU=", 87381445),
         new String[0],
         S.d("sLKXikRZ4Lv5otrd6DIlf0Y+qWdMdQyf+RCZSOuzkqarXw==", -1569215470)
      );
      this.interval = var1.get(
         S.d("cdYnpHNv+W85Lnuf+MOe8YEV6Notu6vTeuo=", -1382331384),
         S.d("LK2sFpBbpA8A7S3EXLqeAA==", -291755121),
         30,
         S.d("Uuy/VeNDYopUOZbAiuqRfkTXRg4BQ5bEMxxUfPNgc6XuRa8amHrjDEDI51MiWxO+", -981821864),
         10,
         300
      );
      this.offlineAlerts = var1.get(
         S.d("q07Dg/t7j+Ko7TgkBbsQWPc9dY3aRdWEgf0=", -1114216262),
         S.d("pUcTWdrMl9kT3kobi1gQXCJFdSvgEQ1p6S06Ww==", 181579052),
         false,
         S.d("r8rSyCYdRxjesdyRkT0zQL2HtY+IpqHi5mYprn7WpuikIFMa7/f2d2qUjEIreAVay5t8Nh2P5iqiGdd3WK2MJVhf+q5TXw==", -1187030092)
      );
      this.sound = var1.get(
         S.d("wLPAfnYXrvTwt/kj5hx2r9A3AFZ6qozAwsM=", 1790153890),
         S.d("+b/UTwFSJYgttQ==", 997607911),
         true,
         S.d("vMBMGOgUW8iN6ANxd+HhVGg6YOkunX77U7fIknzu69qrCCxssq3MSqpmBpthuZSp6jaNB5oBUC4DnUWv3tA=", 1585222678)
      );
      this.showHud = var1.get(
         S.d("Kvdtff8lJrbjUPfSuRMXAP1aPtevizvDs2c=", -181897171),
         S.d("FJXwK79u5+4WfSOVNDpDjA==", 2078114921),
         true,
         S.d("cTK8SJR3RsDo71Rt1QIP1ozr234KYnBCkCSoz015XCfkdk6Z7Ct1NZBkL5HfLmsJb3OkbzOT7PVHvw==", 2002442479)
      );
      this.onlyOnline = var1.get(
         S.d("nr4QvfthwmW9h78e3kGAE2RG/u6XuTKHOQU=", -1008041073),
         S.d("395szDm3p2UpaRF8Pwc3GgtabrQvEQ==", 1119593408),
         false,
         S.d("CpejhuLiXD7S+x4mevpzt3/rTk+R6FxXAjdJm93ewkC7VdIAKcr+y9StBHU=", -82812832)
      );
      this.hudX = var1.get(S.d("C+wGgHjk7p7LP577dUEBcyTjB1ZvBEnF+p0=", -957246659), S.d("i0jrvWuE47YGNQ==", -1782132795), 0.0, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("gpZSiklENr8Gc+W2FpkzbpWK2tH9kTGnAjU=", -49084613), S.d("g59rCXO600bSYg==", -916978516), 0.3, "", 0.0, 1.0);
      this.hudScale = var1.get(
         S.d("BLoSGFPmniDLCC2x0e+CVdhsyzU7xyBvepk=", -180040567),
         S.d("HEPAp4rH/5Aq6VMzObJSr/XW", -1633048974),
         100,
         S.d("rlDDy3EesxZveAHQbEXCki9ehY/z8rwYnTQ=", -2014076724),
         50,
         200
      );
      this.hudX.global = true;
      this.hudY.global = true;
      this.hudScale.global = true;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property targetsProp() {
      return this.targets;
   }

   public Property intervalProp() {
      return this.interval;
   }

   public Property offlineAlertsProp() {
      return this.offlineAlerts;
   }

   public Property soundProp() {
      return this.sound;
   }

   public Property showHudProp() {
      return this.showHud;
   }

   public Property hudScaleProp() {
      return this.hudScale;
   }

   public Property onlyOnlineProp() {
      return this.onlyOnline;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.enabled.getBoolean() && !this.busy) {
         Minecraft var2 = Minecraft.func_71410_x();
         long var3 = System.currentTimeMillis();
         if (var2.field_71439_g != null && var3 >= this.nextPoll) {
            this.nextPoll = var3 + this.interval.getInt(30) * 1000L;
            String var5 = Snowy.instance.getOverlayConfig().getHypixelKey();
            if (var5 != null && !var5.trim().isEmpty()) {
               this.warnedKey = false;
               this.poll(var5.trim(), var2.func_110432_I().func_148255_b(), this.names(), false);
            } else {
               if (!this.warnedKey) {
                  this.warnedKey = true;
                  Conditions.message(
                     S.d("AKRPog7iSv+2I0Tx39Co1uRfbK0Pd/a1hQZzbw==", -1012535901),
                     S.d(
                        "krmvV59S/VkiJG8xiKbj0U0/l+s2xcnq9hZmSuJhYJn+KtiTcLeW6eQVXfsYnXXkFl9OgfPBj4J6GJU0794/ftJxVNRZKE6VvXlk7on73LO4V46K7suGYFTxrdrKqc/PkVfOq80S9GLvAw==",
                        -1682046903
                     )
                  );
               }
            }
         }
      }
   }

   public void showNow() {
      String var1 = Snowy.instance.getOverlayConfig().getHypixelKey();
      if (var1 == null || var1.trim().isEmpty()) {
         Conditions.message(
            S.d("gQdpmJ3EVz67FuVozodQhwVVs2E48eWJ87Oz+g==", -1020005060),
            S.d(
               "OFaw1yCuCQZDwcM3snMlF7/6L+nrYJX1A2E9vUwlDZY00Dgho6UbR2RdEdBjr7NL5p+IOaVtvH7Y7HtkME9E/jX+Y5bb5N4gRv28DKhEmrL8Dv6W680aUDS5S8QiCL5biR8f5CEzP2Vnaw==",
               74396816
            )
         );
      } else if (this.names().isEmpty()) {
         Conditions.message(
            S.d("wVLbloKT9xHfINad+VUdvCZWOaMYgCfgBgMzGA==", 1247387350),
            S.d("3eRB3rb9qFLdt4DPvJmpom0jnRJ8CpRgHEMRghBRCnxpNXh2Kfbh4zbjo745aAfzoD0=", -747157914)
         );
      } else if (this.busy) {
         Conditions.message(
            S.d("W003l8fsLKW1iUeRVjH7+O2/sGB0efikvrmePA==", 1585959518),
            S.d("Xmif5ovfw68Al2kfcZesChg6NlxXS+5roiX4MMRwu8cdvTOg70oGuzhzp/FW9SywuSMAgg==", -1923337623)
         );
      } else {
         Conditions.message(
            S.d("3Ip88W4IlfBLA4DsUpIRP5fASrHt18h4+0R77Q==", 1882846801), S.d("7wl1NywbdMujCJu6OrI+JxjhBEz/NTcyqJHPzCBovp4SvOK+xp7AyQ==", -253567182)
         );
         this.poll(var1.trim(), Minecraft.func_71410_x().func_110432_I().func_148255_b(), this.names(), true);
      }
   }

   private List<String> names() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.targets.getStringList()) {
         String var6 = var5.trim();
         if (var6.matches(S.d("eK3v7hEA5C+VUTc9anRN3GJaKg3OPS+jG2UjQUAH3qF5ETeZ", 1296845704)) && !var1.contains(var6)) {
            var1.add(var6);
         }
      }

      return var1;
   }

   private void poll(final String var1, final String var2, final List<String> var3, final boolean var4) {
      this.busy = true;
      this.worker
         .execute(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     StatusTracker.Status var1x = var2 != null && !var2.isEmpty()
                        ? StatusTracker.status(var1, var2.replace(S.d("emE=", -1672356874), ""))
                        : null;
                     if (var1x != null) {
                        StatusTracker.this.own = var1x;
                     }

                     final ArrayList var2x = new ArrayList();
                     boolean var3x = false;

                     for (String var5 : var3) {
                        String var6 = StatusTracker.this.uuid(var5);
                        if (var6.isEmpty()) {
                           if (var4) {
                              var2x.add(S.d("hFGDfQ==", 1053490499) + var5 + S.d("xH+bXXiZgmzMxHfDH7O0V9ceRccAA69O", 104195004));
                           }
                        } else {
                           StatusTracker.Status var7 = StatusTracker.status(var1, var6);
                           if (var7 == null) {
                              if (var4) {
                                 var2x.add(
                                    S.d("QsYqoA==", 1806529786)
                                       + var5
                                       + S.d("a20w4cnQrYxT4iUNVicEDB3hEHCMuW3cLI8fXVhBAIVBA272qcpnJdd8K8BQVcJI7gM=", 1552445578)
                                 );
                              }
                           } else {
                              StatusTracker.Status var8;
                              synchronized (StatusTracker.this.statuses) {
                                 var8 = StatusTracker.this.statuses.put(var5, var7);
                              }

                              boolean var9 = var7.sameGame(StatusTracker.this.own);
                              String var10 = S.d("bHwZQw==", -233960407)
                                 + var5
                                 + S.d("pPjEHXQpu+9WYQ==", 1488787613)
                                 + var7.describe()
                                 + (var9 ? S.d("LI5C4yAe76EQsrIbQxHVWrdBQSYdgPEI81dZxaRBuhT4Rw==", -1161934386) : "");
                              if (var4) {
                                 var2x.add(var10);
                              } else if (!var7.sameAs(var8) && (var7.online || StatusTracker.this.offlineAlerts.getBoolean()) && var8 != null
                                 || var8 == null && var7.online) {
                                 var2x.add(var10);
                              }

                              if (var9 && (var8 == null || !var8.sameGame(StatusTracker.this.own) || var4)) {
                                 var3x = true;
                              }
                           }
                        }
                     }

                     StatusTracker.this.checkedAt = System.currentTimeMillis();
                     final boolean var16 = var3x && StatusTracker.this.sound.getBoolean();
                     if (var4 && var2x.isEmpty()) {
                        var2x.add(S.d("Ja2XIx50ytKvV2+RuuAG4ujsGliR1nNdj1p1/p4mMcjJ85mg", 2084879483));
                     }

                     Minecraft.func_71410_x()
                        .func_152344_a(
                           new Runnable() {
                              @Override
                              public void run() {
                                 for (String var2xx : var2x) {
                                    Conditions.message(S.d("/6wUpRVQKY1dJu+bYh73RY0UxzsbFWQUtAIzuQ==", 13759376), var2xx);
                                 }

                                 if (var16 && Minecraft.func_71410_x().field_71439_g != null) {
                                    Minecraft.func_71410_x()
                                       .func_147118_V()
                                       .func_147682_a(
                                          PositionedSoundRecord.func_147674_a(new ResourceLocation(S.d("hjwOA8F+HXm91g1EiUq9RB23mUU=", -766201342)), 1.0F)
                                       );
                                 }
                              }
                           }
                        );
                  } finally {
                     StatusTracker.this.busy = false;
                  }
               }
            }
         );
   }

   private String uuid(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      String var3 = this.uuids.get(var2);
      if (var3 != null) {
         return var3;
      }

      String[] var4 = Recovered_3u.convertPlayer(var1);
      String var5 = var4 != null && var4[0] != null ? var4[0].replace(S.d("6G0=", -972708589), "") : "";
      if (!var5.isEmpty()) {
         this.uuids.put(var2, var5);
      }

      return var5;
   }

   private static StatusTracker.Status status(String var0, String var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = (HttpURLConnection)new URL(
               S.d("0yj6fH9JBvbNf65YgNHqKMU/vthwkjlNlYOeXR1YkczOosq2q7F3W6C6gULVqjD7sr7rm10TJzFTkUzQ24vAVnctYXxLV8/AiK32P3x5", -1969623008) + var1
            )
            .openConnection();
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(4000);
         var2.setRequestProperty(S.d("C7sO251lxAf43RF+TpA=", -1597306214), var0);
         var2.setRequestProperty(S.d("jNitv3YfbnvgIeBSKUBG0U6ZR50=", -1645953276), S.d("TjDWNiPsFc7ffw==", 16940665));
         if (var2.getResponseCode() != 200) {
            return null;
         }

         JsonObject var3;
         try (InputStream var4 = var2.getInputStream()) {
            var3 = new JsonParser().parse(new InputStreamReader(var4, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var27 = var3.has(S.d("IQdbFsq4wIJ4Q87rjEE=", 1594334741)) && var3.get(S.d("NcsOrC18h2zsJYnqAaE=", -283402601)).isJsonObject()
            ? var3.getAsJsonObject(S.d("82smRlR0mOOAfy7iav4=", -597548263))
            : null;
         if (var27 == null) {
            return null;
         }

         boolean var28 = var27.has(S.d("uNj2fyCPeJf4ghyZ", -465251003)) && var27.get(S.d("ICpwD2r/eCV6U6Aj", -879994935)).getAsBoolean();
         return new StatusTracker.Status(
            var28,
            string(var27, S.d("3BzaG+UF6jSlJ/itUUOgHQ==", 1359614186)),
            string(var27, S.d("j/yN5dI/Bi8=", 1748426676)),
            string(var27, S.d("Ex4jcyrO", 1466361781))
         );
      } catch (Exception var25) {
         return null;
      } finally {
         if (var2 != null) {
            var2.disconnect();
         }
      }
   }

   private static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsString() : null;
   }

   private static String pretty(String var0) {
      if (var0 == null) {
         return S.d("to/lJqtFuJ8imMuF", -512661793);
      }

      String var1 = var0.replace('_', ' ').toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1.split(S.d("tQo=", -2075662328))) {
         if (!var6.isEmpty()) {
            var2.append(var2.length() == 0 ? "" : S.d("GdE=", -2028200381)).append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1));
         }
      }

      return var2.toString();
   }

   private static String prettyMode(String var0, String var1) {
      String var2 = BEDWARS_MODES.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = var0 != null && var1.startsWith(var0 + S.d("SOA=", -213583947)) ? var1.substring(var0.length() + 1) : var1;
      return pretty(var3);
   }

   private List<StatusTracker.Row> rows(boolean var1) {
      ArrayList var2 = new ArrayList();
      StatusTracker.Status var3 = this.own;

      for (String var5 : this.names()) {
         StatusTracker.Status var6;
         synchronized (this.statuses) {
            var6 = this.statuses.get(var5);
         }

         if (var6 == null) {
            var2.add(new StatusTracker.Row(var5, S.d("txrwf81NndpVxA==", -538135665), false));
         } else if (var6.online || !this.onlyOnline.getBoolean()) {
            var2.add(new StatusTracker.Row(var5, var6.describe(), var6.sameGame(var3)));
         }
      }

      if (var2.isEmpty() && var1) {
         var2.add(
            new StatusTracker.Row(
               S.d("k6zSDnLPkdMLOfSC", -281622702),
               new StatusTracker.Status(
                     true,
                     S.d("l7cB3/FqRay4O8pbFSM=", 1981920228),
                     S.d("UpdGdbOg9HgKd2vlWY0h3jktwCJxxouR4vNSN4lz5JPjnA==", -1555016663),
                     S.d("Gv0tu5Z+gilBt2wHcHS6C4gEkZM=", -263375518)
                  )
                  .describe(),
               true
            )
         );
         var2.add(
            new StatusTracker.Row(
               S.d("wamqIhyv5RpUsM76", -1714124152),
               new StatusTracker.Status(true, S.d("OBwcPnt/QYN6/aWwwlU=", 1842350527), S.d("JGu0sgP5wbw6mQ==", -755424375), null).describe(),
               false
            )
         );
         var2.add(new StatusTracker.Row(S.d("9Edm0XiPtwBQx/qapec=", -1602802630), new StatusTracker.Status(false, null, null, null).describe(), false));
      }

      return var2;
   }

   private String header() {
      long var1 = this.checkedAt;
      return var1 == 0L ? "" : S.d("Ape/Vw==", -142007169) + Math.max(0L, (System.currentTimeMillis() - var1) / 1000L) + S.d("lwxFnkA7JQ8Htg==", -355096657);
   }

   private static int[] size(FontRenderer var0, List<StatusTracker.Row> var1, String var2) {
      int var3 = 0;
      int var4 = 0;

      for (StatusTracker.Row var6 : var1) {
         var3 = Math.max(var3, var0.func_78256_a(var6.name));
         var4 = Math.max(var4, var0.func_78256_a(var6.status));
      }

      int var7 = Math.max(var3 + 10 + var4, var0.func_78256_a(S.d("azMa7dhyYIfAoR0kSQLH9dr5qWSPIha91M1GzQ==", 1364313011)) + 10 + var0.func_78256_a(var2)) + 10;
      return new int[]{var7, 14 + var1.size() * 11 + 5, var3};
   }

   private static void draw(FontRenderer var0, int var1, int var2, List<StatusTracker.Row> var3, String var4) {
      int[] var5 = size(var0, var3, var4);
      int var6 = var5[0];
      int var7 = var5[1];
      Theme.refresh();
      int[] var8 = Theme.stops();
      Draw.glow(var1, var2, var6, var7, 3.0F, 6.0F, 1610612736, null);
      Draw.round(var1, var2, var6, var7, 3.0F, -1879048192);
      Draw.roundGradient(var1, var2, var6, 2.0F, 1.0F, var8, 255);
      var0.func_175063_a(S.d("Yp4mRfYiz+wvZF4ZFc9W2fBOON/2/KVGXz05Jw==", -956537451), var1 + 5, var2 + 4, Theme.accent());
      var0.func_175063_a(var4, var1 + var6 - 5 - var0.func_78256_a(var4), var2 + 4, -1);

      for (int var9 = 0; var9 < var3.size(); var9++) {
         StatusTracker.Row var10 = (StatusTracker.Row)var3.get(var9);
         int var11 = var2 + 14 + var9 * 11;
         if (var10.withYou) {
            Draw.round(var1 + 2, var11 - 1, var6 - 4, 11.0F, 2.0F, 1358901296);
         }

         var0.func_175063_a(var10.name, var1 + 5, var11 + 1, var10.withYou ? -43691 : -1);
         var0.func_175063_a(var10.status, var1 + 5 + var5[2] + 10, var11 + 1, -1);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.showHud.getBoolean()
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            FontRenderer var4 = Snowy.instance.getGuiConfig().noticeFont();
            String var5 = this.header();
            int[] var6 = size(var4, var3, var5);
            float var7 = this.hudScale();
            int[] var8 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var6[0] * var7), Math.round(var6[1] * var7));
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var8[0], var8[1], 0.0F);
            GlStateManager.func_179152_a(var7, var7, 1.0F);
            draw(var4, 0, 0, var3, var5);
            GlStateManager.func_179121_F();
         }
      }
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.hudScale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.hudScale.set(Math.round(var1 * 100.0F));
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.0);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.3);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      int[] var2 = size(var1, this.rows(true), S.d("MbaWuf+Rh1ZP3cmxIP0=", -1503185646));
      return new int[]{var2[0], var2[1]};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      draw(var1, var2, var3, this.rows(true), S.d("4oLVFpSFo25D+SvhBYtaf2qN", -131054297));
   }

   static {
      BEDWARS_MODES.put(S.d("itqtq+dxwQkCuj4kgaNMo7kGNVHvs1bSDt04zX8PGjHV1A==", 333959931), S.d("X0aYBBhrLuc=", 773657106));
      BEDWARS_MODES.put(S.d("jydoP2kU8BHKi9AN9Y/8yTZqZ1mhHZFMTkNyqGVfg+faEQ==", 1275824726), S.d("7rDhJs4BJriNUM3AJw8=", 1012630611));
      BEDWARS_MODES.put(S.d("V85r53VqVIbFWtAlKq0emIUarBynXkvyEn3dEbDEH4byEkWi", -1929628025), S.d("nsUenOmsaxmh4wW1gPY=", 1287778099));
      BEDWARS_MODES.put(S.d("o0+Wi6iY4MSj1hlobOFFFJQcgRVyMTFC4cuWXFeuRK1VqA==", -1839791855), S.d("yC44fJle2/DCkfkFwQ4=", 386775933));
      BEDWARS_MODES.put(S.d("Lki4VTq6pEvfahTxAkREqykSSlrSHkRrRAQ8SvtO2OU=", 1376039386), S.d("d8La4eSC", -1370961565));
   }

   private static final class Row {
      final String name;
      final String status;
      final boolean withYou;

      Row(String var1, String var2, boolean var3) {
         this.name = var1;
         this.status = var2;
         this.withYou = var3;
      }
   }

   static final class Status {
      final boolean online;
      final String gameType;
      final String mode;
      final String map;

      Status(boolean var1, String var2, String var3, String var4) {
         this.online = var1;
         this.gameType = var2;
         this.mode = var3;
         this.map = var4;
      }

      boolean sameAs(StatusTracker.Status var1) {
         return var1 != null && this.online == var1.online && eq(this.gameType, var1.gameType) && eq(this.mode, var1.mode) && eq(this.map, var1.map);
      }

      boolean sameGame(StatusTracker.Status var1) {
         return var1 != null
            && this.online
            && var1.online
            && this.gameType != null
            && eq(this.gameType, var1.gameType)
            && this.mode != null
            && !S.d("ra8NTxhCzpz1Jg==", 505744900).equals(this.mode)
            && eq(this.mode, var1.mode)
            && this.map != null
            && eq(this.map, var1.map);
      }

      String describe() {
         if (!this.online) {
            return S.d("QgGqYuy7QAsfjObvNb9eEyNg", 73942480);
         }

         StringBuilder var1 = new StringBuilder(S.d("Z2NEFg==", 319146771)).append(StatusTracker.pretty(this.gameType));
         if (this.mode != null) {
            var1.append(S.d("Psi1kv/fsGMW0OWkRaU=", 709081182))
               .append(
                  S.d("VACXezhyveA5Vg==", 1619684942).equals(this.mode)
                     ? S.d("M1LlUuJeEb7+XA==", -845127031)
                     : StatusTracker.prettyMode(this.gameType, this.mode)
               );
         }

         if (this.map != null) {
            var1.append(S.d("c81/igsEuoGsiGidDKzHpw==", -1862291273)).append(this.map);
         }

         return var1.toString();
      }

      private static boolean eq(String var0, String var1) {
         return var0 == null ? var1 == null : var0.equals(var1);
      }
   }
}
