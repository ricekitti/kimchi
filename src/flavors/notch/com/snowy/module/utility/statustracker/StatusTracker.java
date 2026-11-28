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

public final class StatusTracker implements HudMovable {
   public static final String CAT = S.d("J7pcbXv1QSssH/zW8DhcFOS2I/9ISsNc93Y=", -2119646476);
   private static final String NAME = S.d("0nH7jBljq+5VQoyb4F6FebyCQzLQkPWvOiNs5g==", -1243884689);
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
         Thread var2 = new Thread(var1, S.d("iMTW/bmYgEUG8PWvvSAnbQk3FTQdBAuWkutG8bkPTGnvkNcI0tV7iRvr", -49221351));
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
         S.d("exHx2gG9JGsLDxpRxmNfddWyRPNRnPqF2O4=", -1012169891),
         S.d("wSXXZ7Lp6Re6teYipRs=", -1080170929),
         false,
         S.d(
            "HZ7QYMAvjLkZykAfTQujDOb3HvVxmjapBMQ17mJv6VaEB0MFBMIdl4vDc90QjkCghd4yh32ypYt14S3fKIUGwldxMMjM57qGzX6dWSRH+Oz4Z4LDK51DUzZcb7ZnnmZWbfoqafYM",
            1341318845
         )
      );
      this.targets = var1.get(
         S.d("DT9LXFtsmVaiHPF09FkDVFILLKnNvuRknMw=", -778371234),
         S.d("tvpjIRCRXdfzuEWFCYE=", 2083320243),
         new String[0],
         S.d("mKKEBZZWbhkDnMW/tpKoN414JzKT/VO2QR2fzSdsRAG4zQ==", -634257473)
      );
      this.interval = var1.get(
         S.d("E6nIgMnFCCMN8a0fggQqpB/cmUF6m0LRqXI=", 965937640),
         S.d("jKaLWr6GeTMLEFYaDdQ5VQ==", -1983032667),
         30,
         S.d("505AfnUdLDu/+959g9S2LXC4WHzSf6LmvtbGNp6BypY0q9b/nwElD/SB0kOK+hgV", 1604086309),
         10,
         300
      );
      this.offlineAlerts = var1.get(
         S.d("q/ITkj7SjS58izyRthwkyQCF6b4Gml9HKw0=", -1111480130),
         S.d("7v1kp9+U2E+B2GT05r2wkSXaKEZyfcEwl5AMMA==", -907441735),
         false,
         S.d("ZNquHVvYorguZ5c+P4N4LPKalCMElWy01GbPE05+PBkhIvjMNM/QYNZKmnNvehEUjUS8+FOaiohFZp1z+XJPO7uuZRY0hw==", 357098918)
      );
      this.sound = var1.get(
         S.d("WsLYpaMSs+Y2IHLAoMRPZqoMxLNmEKa9ly4=", -801685785),
         S.d("qqi/ToSfpa1MeQ==", -150819580),
         true,
         S.d("J1qda8AYzUkWwSD3zoynPY/Nbcq+XIMYPi/r96QQPugupDP0LFGcogOBh1vfxfxw5VFsKeBCMDBJiJQ6aFI=", -1238591317)
      );
      this.showHud = var1.get(
         S.d("niC/hBJlbzhgqA4QRGquZU1B38gk4gAC2sA=", -318284715),
         S.d("QmNMW0k5Khtl6WIA3w6eOw==", -1150915564),
         true,
         S.d("yMdoE6ZAFZi6A3StnYD7EpmIBXotHgcGzrYVJyBceGly+lLSYHM899+AiXFouKiJXgn9p5TiN8cz/Q==", -661857879)
      );
      this.onlyOnline = var1.get(
         S.d("UHBkRpxcrldXT73EUi9BGizC8zcimb+T158=", -2127156229),
         S.d("vN2K3PFZA3uJ2uYJIHEeN52ucHI/EA==", 2018102492),
         false,
         S.d("7aoWbBvg2GUxJOFd/po5jfa4iqpUQHcE6u1vFeMmZYyBjMp1DQoSVo9eS1A=", 1781622258)
      );
      this.hudX = var1.get(S.d("OGwrGoLeLN4dCM6GfVLMEA7KRkj4jLD7CJo=", 2142103580), S.d("dvK5zSfdiq/ffg==", -1607910004), 0.0, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("mtaKRYmjgDd1g4NCK5vWhYhGvefdIV6Cepc=", -1772575313), S.d("hkZI/4tboG51eA==", 51971961), 0.3, "", 0.0, 1.0);
      this.hudScale = var1.get(
         S.d("rLtyATzc7FRLhzrWqASiLQZrmoP4tuXEz5M=", 715334745),
         S.d("EuyXoj5GOeMgEB6JjoifBSxq", -1945188342),
         100,
         S.d("wgMr+sdeFtnOaun1HAWMv1u/ik5inGdh5rA=", -770481956),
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
         ave var2 = ave.A();
         long var3 = System.currentTimeMillis();
         if (var2.h != null && var3 >= this.nextPoll) {
            this.nextPoll = var3 + this.interval.getInt(30) * 1000L;
            String var5 = Snowy.instance.getOverlayConfig().getHypixelKey();
            if (var5 != null && !var5.trim().isEmpty()) {
               this.warnedKey = false;
               this.poll(var5.trim(), var2.L().b(), this.names(), false);
            } else {
               if (!this.warnedKey) {
                  this.warnedKey = true;
                  Conditions.message(
                     S.d("0XU/GAkTenkXkHyfEnvXyW/Yj9n1ol1/ot5TTQ==", -1026267883),
                     S.d(
                        "bNVhCpWHvtOj1nknYBL/foZEPwPpCg0HfEhUWPZVIY7ONssvLq2oHov1AvrdUMkYKEPq3q4zYblhZWT8kzZpmvf0Nxoyt4ZOLd8Q9cdj5QIqcTN7btkk24Ag7F0O7RZ9Y/h9w98uet49tA==",
                        1258930778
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
            S.d("SuNSLc8vSHCPh3c8fSz//cSNDhWwJzdhqOTY4Q==", 1090773330),
            S.d(
               "56qTMDGIghL08xnxU3pdN77P2ZrN6RF4lfjyjVnWWiPtzl3G0xpiw0U2iht56sXxbnqZVc7GtBRSQyjQe9mFxXs0nYGRgrpQPpcI9QzXVGNnCFYO3YtKbFDJBKGbYwrrCupyDrZB/5mwpw==",
               7837863
            )
         );
      } else if (this.names().isEmpty()) {
         Conditions.message(
            S.d("k0AVT5roqJcXcDvtL+3rs/opTQCFsjxae0pd1A==", 683771818),
            S.d("D2GbfUhZNDeEwdR7MDUTvwv923961pZT3LuBG95/MRSQ7jNvLtYMlkM/u1YgRdV38ZA=", -1718348082)
         );
      } else if (this.busy) {
         Conditions.message(
            S.d("oZD+0nvhEiJ2R+U56iHgx/zMbFUv5H6NVl6gQw==", -784034031),
            S.d("skjvL5QK5zcl3/nRZ9W1r/CI/PcWFS2bHwYtNXPkZNGWKZ/ad9bWlPvzoZ5GZHignF6aTQ==", 1034703190)
         );
      } else {
         Conditions.message(
            S.d("EVqVLf2q07XoFdW7TBdx5fsBfIvBg2z4WTALbg==", -1065856039), S.d("6tz+tdOWyCd/kaoI2VCY+2A2MqqqQOdYPFrKd5Gd4NDMglFsyK7VvA==", 269297416)
         );
         this.poll(var1.trim(), ave.A().L().b(), this.names(), true);
      }
   }

   private List<String> names() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.targets.getStringList()) {
         String var6 = var5.trim();
         if (var6.matches(S.d("2JVV5RzMQMhnO1KCYHdIgCF0GJkEwUYiKy9qbb8hZC42i3br", 1492480426)) && !var1.contains(var6)) {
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
                     StatusTracker.Status var1x = var2 != null && !var2.isEmpty() ? StatusTracker.status(var1, var2.replace(S.d("ctI=", -95543165), "")) : null;
                     if (var1x != null) {
                        StatusTracker.this.own = var1x;
                     }

                     final ArrayList var2x = new ArrayList();
                     boolean var3x = false;

                     for (String var5 : var3) {
                        String var6 = StatusTracker.this.uuid(var5);
                        if (var6.isEmpty()) {
                           if (var4) {
                              var2x.add(S.d("p29M1A==", -592123911) + var5 + S.d("3T0y83XxYQsLVFZ/qiN1ett5yC8Yddn6", -1585330425));
                           }
                        } else {
                           StatusTracker.Status var7 = StatusTracker.status(var1, var6);
                           if (var7 == null) {
                              if (var4) {
                                 var2x.add(
                                    S.d("KeTwQg==", 839068523) + var5 + S.d("Snm62N3NpGPbVA/IH06791UaEIVLVmdTD/L+ruiprybr02qXeBKbsmGufWy8qyM3/74=", 199713209)
                                 );
                              }
                           } else {
                              StatusTracker.Status var8;
                              synchronized (StatusTracker.this.statuses) {
                                 var8 = StatusTracker.this.statuses.put(var5, var7);
                              }

                              boolean var9 = var7.sameGame(StatusTracker.this.own);
                              String var10 = S.d("AlluDA==", 1534995287)
                                 + var5
                                 + S.d("okEq3SMW/40Jvg==", 109313736)
                                 + var7.describe()
                                 + (var9 ? S.d("wdjIESUmXMONUUX4Vxk9QPoS/Z45kGapAxzkG3A7FtSUdw==", 2092508209) : "");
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
                        var2x.add(S.d("Ob1DUr2TTNc03oXOwzcUiXSAELWoiAhYz5jx1EkrW4vaBrOJ", 1460270673));
                     }

                     ave.A().a(new Runnable() {
                        @Override
                        public void run() {
                           for (String var2xx : var2x) {
                              Conditions.message(S.d("/8PEedlp+0JXsAvGUvmqscXJpXilEtxP3/kkaQ==", -1147851059), var2xx);
                           }

                           if (var16 && ave.A().h != null) {
                              ave.A().W().a(bpf.a(new jy(S.d("9iU5k1gFmQNWeN1sbLNStCEunq0=", -1852438219)), 1.0F));
                           }
                        }
                     });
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
      String var5 = var4 != null && var4[0] != null ? var4[0].replace(S.d("vMw=", 664243272), "") : "";
      if (!var5.isEmpty()) {
         this.uuids.put(var2, var5);
      }

      return var5;
   }

   private static StatusTracker.Status status(String var0, String var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = (HttpURLConnection)new URL(
               S.d("hvsfwu8GmTb3VRPc9xCpjwYoBucfnHfpHqpOvNE99BkM+bB/RgEqCXZRj6VzY3pU0Gr5qmIUWaq55TSr/DDW+kgEyUJ+ODvebU+3YWSp", 1678647681) + var1
            )
            .openConnection();
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(4000);
         var2.setRequestProperty(S.d("bsjGcL36b8XarfrtNVQ=", -998342), var0);
         var2.setRequestProperty(S.d("TpSoV3MYhzJ1JhxeOL7TCfoUCys=", 1900527965), S.d("11tRevsgeeEi+2Eb", -690915252));
         if (var2.getResponseCode() != 200) {
            return null;
         }

         JsonObject var3;
         try (InputStream var4 = var2.getInputStream()) {
            var3 = new JsonParser().parse(new InputStreamReader(var4, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var27 = var3.has(S.d("M+rQPBlCsBuAUWOsJLo=", 511494024)) && var3.get(S.d("bQIQzhF7sx0ECTSLKOs=", -577919518)).isJsonObject()
            ? var3.getAsJsonObject(S.d("HhBnvkJCE0B5IjrllOs=", 1286805925))
            : null;
         if (var27 == null) {
            return null;
         }

         boolean var28 = var27.has(S.d("8AM3sCDGAEl8IAh1", 2741039)) && var27.get(S.d("Iy6ozmQDHMFvbsd+", -1819795493)).getAsBoolean();
         return new StatusTracker.Status(
            var28,
            string(var27, S.d("HRE2OGn44SylddVacZaFxQ==", -586532989)),
            string(var27, S.d("p3BqK53AAME=", -1665098016)),
            string(var27, S.d("iE/K1unD", 1059672214))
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
         return S.d("0Ek/LwGGgwDSzMFx", -1633073230);
      }

      String var1 = var0.replace('_', ' ').toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1.split(S.d("S+U=", 788270488))) {
         if (!var6.isEmpty()) {
            var2.append(var2.length() == 0 ? "" : S.d("YUM=", -628422091)).append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1));
         }
      }

      return var2.toString();
   }

   private static String prettyMode(String var0, String var1) {
      String var2 = BEDWARS_MODES.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = var0 != null && var1.startsWith(var0 + S.d("gR4=", 1178737166)) ? var1.substring(var0.length() + 1) : var1;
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
            var2.add(new StatusTracker.Row(var5, S.d("BG34kwz550l1SA==", -717807592), false));
         } else if (var6.online || !this.onlyOnline.getBoolean()) {
            var2.add(new StatusTracker.Row(var5, var6.describe(), var6.sameGame(var3)));
         }
      }

      if (var2.isEmpty() && var1) {
         var2.add(
            new StatusTracker.Row(
               S.d("S4Dwxw25luBy7R6U", -1060293179),
               new StatusTracker.Status(
                     true,
                     S.d("AVL5su5ub27BBepRVhw=", 1071679409),
                     S.d("KxgldcHvRc2Pof+KJIV/4c76fYTe/JyZ2SlzSIPITzqYpA==", 1627372641),
                     S.d("Up1TxpuxnIO4n5IyY7bxz/rR+Jc=", -1518873942)
                  )
                  .describe(),
               true
            )
         );
         var2.add(
            new StatusTracker.Row(
               S.d("y288q1gV1SjM4YRX", -1859529137),
               new StatusTracker.Status(true, S.d("kPyJUNym0aA/RMXRSHk=", -836644173), S.d("e+nn0yU+ymCZiw==", -1195895253), null).describe(),
               false
            )
         );
         var2.add(new StatusTracker.Row(S.d("6nP/MnjslhC6oNBpKCI=", -725655906), new StatusTracker.Status(false, null, null, null).describe(), false));
      }

      return var2;
   }

   private String header() {
      long var1 = this.checkedAt;
      return var1 == 0L ? "" : S.d("Pe97xw==", 1298387150) + Math.max(0L, (System.currentTimeMillis() - var1) / 1000L) + S.d("cObhPRqCI79KJQ==", -338938742);
   }

   private static int[] size(avn var0, List<StatusTracker.Row> var1, String var2) {
      int var3 = 0;
      int var4 = 0;

      for (StatusTracker.Row var6 : var1) {
         var3 = Math.max(var3, var0.a(var6.name));
         var4 = Math.max(var4, var0.a(var6.status));
      }

      int var7 = Math.max(var3 + 10 + var4, var0.a(S.d("ir8l1anfegxHZ+OI54QRaaWOmWME+vi+12HTcQ==", 1514412972)) + 10 + var0.a(var2)) + 10;
      return new int[]{var7, 14 + var1.size() * 11 + 5, var3};
   }

   private static void draw(avn var0, int var1, int var2, List<StatusTracker.Row> var3, String var4) {
      int[] var5 = size(var0, var3, var4);
      int var6 = var5[0];
      int var7 = var5[1];
      Theme.refresh();
      int[] var8 = Theme.stops();
      Draw.glow(var1, var2, var6, var7, 3.0F, 6.0F, 1610612736, null);
      Draw.round(var1, var2, var6, var7, 3.0F, -1879048192);
      Draw.roundGradient(var1, var2, var6, 2.0F, 1.0F, var8, 255);
      var0.a(S.d("iU/gpBL8D7zMCIM6FzPCxAb1ArG+Gs3Frbe/9Q==", 1316712967), var1 + 5, var2 + 4, Theme.accent());
      var0.a(var4, var1 + var6 - 5 - var0.a(var4), var2 + 4, -1);

      for (int var9 = 0; var9 < var3.size(); var9++) {
         StatusTracker.Row var10 = (StatusTracker.Row)var3.get(var9);
         int var11 = var2 + 14 + var9 * 11;
         if (var10.withYou) {
            Draw.round(var1 + 2, var11 - 1, var6 - 4, 11.0F, 2.0F, 1358901296);
         }

         var0.a(var10.name, var1 + 5, var11 + 1, var10.withYou ? -43691 : -1);
         var0.a(var10.status, var1 + 5 + var5[2] + 10, var11 + 1, -1);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.showHud.getBoolean()
         && var2.h != null
         && !var2.t.aC
         && !(var2.m instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            avn var4 = Snowy.instance.getGuiConfig().noticeFont();
            String var5 = this.header();
            int[] var6 = size(var4, var3, var5);
            float var7 = this.hudScale();
            int[] var8 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var6[0] * var7), Math.round(var6[1] * var7));
            bfl.E();
            bfl.b(var8[0], var8[1], 0.0F);
            bfl.a(var7, var7, 1.0F);
            draw(var4, 0, 0, var3, var5);
            bfl.F();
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
   public int[] previewSize(avn var1) {
      int[] var2 = size(var1, this.rows(true), S.d("N2ByRxufur5Vd1snZWU=", 1633770529));
      return new int[]{var2[0], var2[1]};
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      draw(var1, var2, var3, this.rows(true), S.d("tpaODLDEJoQ9i3jexWndQdWN", 273828188));
   }

   static {
      BEDWARS_MODES.put(S.d("6LrsuyzBIPZSewPcuXSEcET3FpRUu1EQ0QxpQjUR+85vOQ==", 1549829086), S.d("YaGjSZ9SKv0=", 1028461398));
      BEDWARS_MODES.put(S.d("1s8cpccq0H/lBFcFB4RhH1Rzb3Vst1n5IhB7hZReLy3SUg==", 1938213281), S.d("fp6uOnqzTqGGwNoTvDI=", 1908518729));
      BEDWARS_MODES.put(S.d("AyrCMX+fqHhQRzyAlVKr98ilgUp+E9GtjUgcLWzjjxci8ac/", 1472443081), S.d("sBLrqaGBqc0iU7QGwOE=", -1168842973));
      BEDWARS_MODES.put(S.d("VbChRpXbhEADN5R64nEoSn4uDoSMRONMGg/hvGVdVCdJ3Q==", 1885006232), S.d("C2N7u5PX/8tbXhFkQUg=", -554564657));
      BEDWARS_MODES.put(S.d("jat+Ybe89L+OfGS1gKuYqMjAb2b/shpqK9U6zjPf0u0=", -721980138), S.d("3LDv2maQ", 1977540141));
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
            && !S.d("NW7cIVVkdab02g==", 128551379).equals(this.mode)
            && eq(this.mode, var1.mode)
            && this.map != null
            && eq(this.map, var1.map);
      }

      String describe() {
         if (!this.online) {
            return S.d("M6M9q00lrbFzxZmOxsOWEuuy", 1734402772);
         }

         StringBuilder var1 = new StringBuilder(S.d("sPhPwg==", -1052450980)).append(StatusTracker.pretty(this.gameType));
         if (this.mode != null) {
            var1.append(S.d("5P58BHZhfbtPGm5rsmw=", -117017206))
               .append(
                  S.d("GoIA9NUV1dXXCg==", 180844175).equals(this.mode)
                     ? S.d("+YnLZVjjAzUilA==", 834880927)
                     : StatusTracker.prettyMode(this.gameType, this.mode)
               );
         }

         if (this.map != null) {
            var1.append(S.d("3Vicpfkzb7LOdhU/JR4Xvg==", 1175343922)).append(this.map);
         }

         return var1.toString();
      }

      private static boolean eq(String var0, String var1) {
         return var0 == null ? var1 == null : var0.equals(var1);
      }
   }
}
