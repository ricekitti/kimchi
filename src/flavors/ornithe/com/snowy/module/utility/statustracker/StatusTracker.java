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
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_70106630;

public final class StatusTracker implements HudMovable {
   public static final String CAT = S.d("7ydFmgc8HOz33i/I/IJjPmopBKbBjwSMUr4=", -108100122);
   private static final String NAME = S.d("qNa8c8Q9AI35tcTaB2XD3y8R7X0dE6zBjWu5tg==", -469061443);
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
         Thread var2 = new Thread(var1, S.d("MP95ISyF5DExEiO8GyGtRy2dS4DGjmzeRWOakFAfwFZNu5SIcVbcbQ==", 496144302));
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
         S.d("n6wOxxbMzR9z4Fzgzk6hLbBuAna8TcMFcqg=", -1586952083),
         S.d("hdXS/otR4M4K3wyqF0g=", -431949544),
         false,
         S.d(
            "FzkJ3uVJFbw8OF8R9JTv2sEuyojvJbhHIk0leMf0igK/6NWh0Za9xipff725x4wfBCYwU7S8Lv+6w1PLqrG7SEoqL6OZ4q8oJBdCaYGdrCn6fKKMUSaBGn/65Xst8zO1G1wUk2Mf",
            -535925333
         )
      );
      this.targets = var1.get(
         S.d("NiJrVvmI8jRC6r1x4+u/X2JBHFAY/STZhYA=", -846523347),
         S.d("IYpqSuoOm7hLWtzHnyw=", -124333702),
         new String[0],
         S.d("Z1IcVok2dgPHPYwGvqqxnx5hoxe3JJRV4e4AiADw4yewcg==", 1433709865)
      );
      this.interval = var1.get(
         S.d("NGeascXDKNW5q2r5fQagCjG66k4BHYA9Rsc=", -1464033374),
         S.d("e5NsoOF9X2Ny4wzAX9x+rw==", -774275365),
         30,
         S.d("Nls95lcf3ZVYkESHKPq753GDLhKHLOCeWUg/LdnNQ8BG/Ztz23ago5k9/AurNLDv", 714264877),
         10,
         300
      );
      this.offlineAlerts = var1.get(
         S.d("YDJsSr12ArfQkxI7sAXmB5Yz5lAXHkE47LM=", -996572581),
         S.d("usofCMTEbxOgrKwEh/aOLPBqQ5iUCCIUDJbYyw==", 1563711735),
         false,
         S.d("ADRAuA6GQ05Ru/BjQo0Ofef/jyGZdgVb/Yw2o1fogTh11gRrfLmLX48EbSKOHX7PXXPkfqHKaGjKNY5tAShzO9jdUHdj/g==", 1255440072)
      );
      this.sound = var1.get(
         S.d("xGHsEss3kdWaYpInsgi7asrLBp5XXhJBwMY=", 1779522473),
         S.d("SUnY5596YiKlvg==", -253654335),
         true,
         S.d("3i0gig6MSTwEE6tgYRYNudTnNgEKcMSoi8YAWZ3vXsXhjla+GEX0tt0cigtf3iqssgTpklkufAhGQZPsGhA=", -867766331)
      );
      this.showHud = var1.get(
         S.d("Mf61uC9QhXXZXfC+jSx3wqoAPv6NfI6vu5s=", -391265517),
         S.d("k9/uXUbGjSeddVpMLac/qQ==", -235317588),
         true,
         S.d("3uRQZ76iJEqYQtFzJs6uXjLkC91PnWJc0ek0psYS51nXZV59ksI3sd4M7bCu2y6908W4s4BF0E0VsA==", 2137274743)
      );
      this.onlyOnline = var1.get(
         S.d("tiBuYEq1bzjcMiMNlj5Boq47o8S+x8U9g4A=", -1832153664),
         S.d("cHTijj6Ky6fDUf+oOzv+0WI9y+GUzw==", -366080175),
         false,
         S.d("eUVTA7gTiID+0d6hLlYEJolUu9MAWRFu875138v9MzZCW3pGZhnL8uuGG2k=", -1255059691)
      );
      this.hudX = var1.get(S.d("A9RBCgv6eZTadkM338Q8HEBhyreDE5451e8=", 1718952914), S.d("tgO76+ZPVqYAmw==", 454306642), 0.0, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("196VRonkBBKbbA0DZ3zGbzCLVOShAioA3FY=", -1202290202), S.d("Zy+vzkJ5tBIKOg==", 887743142), 0.3, "", 0.0, 1.0);
      this.hudScale = var1.get(
         S.d("btzkBhs7OOonVdurguYrMavhSp0JgbCqF7I=", 2131304920),
         S.d("Cacpfm0GuRwAZtpCAdl5L43b", -485189370),
         100,
         S.d("1+jpqUG51nwhTymWaENOFQSSMfCp8nmGPDE=", 933194646),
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
         Minecraft var2 = Minecraft.m_20213497();
         long var3 = System.currentTimeMillis();
         if (var2.f_28396371 != null && var3 >= this.nextPoll) {
            this.nextPoll = var3 + this.interval.getInt(30) * 1000L;
            String var5 = Snowy.instance.getOverlayConfig().getHypixelKey();
            if (var5 != null && !var5.trim().isEmpty()) {
               this.warnedKey = false;
               this.poll(var5.trim(), var2.m_69521290().m_27174212(), this.names(), false);
            } else {
               if (!this.warnedKey) {
                  this.warnedKey = true;
                  Conditions.message(
                     S.d("aTeTLajWRTgTkiFDNIWxRyfzMixtPSRxhqK42w==", -1568767477),
                     S.d(
                        "aXxBNCEEheR3Z/R4C1MuIZJpaINqyaeTO559YHCJgoe56ohcZbvDEjGHjZCVYL1k8TOJcv9QS0Mf6hfiqqFI/5okizUyEC+4vRiK5mE0uZMr5QQU3NzctJOJZAilve8BCMh5Yd3rhO9IRA==",
                        862487026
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
            S.d("j0rfaPponwAXeF7a3GUIV2eHhotqBm4A39ytYQ==", -1163510999),
            S.d(
               "pXofz285jrhi2kIHUdzMwaVTaGIgZ0PE8M7bE3RudGYdQX3N0+lXLfuufE4S2nTp5pBnnsfvvR1pb2vOX8+duss+79GBJbHwepogL/qww5SLXjRq9Vk1GgfmTAMgx+IJEbIjZLxwPejX2g==",
               1486130267
            )
         );
      } else if (this.names().isEmpty()) {
         Conditions.message(
            S.d("pTKxrHQj173xFEBOfoxbjUqiMWmTfQjnlTC37g==", -1139683557),
            S.d("KNlYFBGoVo72W5ZLu0DcU2FFF/FUXl655VpSmZqBbtzXcrjVKqXMh1T/PVpPUhMAHYo=", -920370209)
         );
      } else if (this.busy) {
         Conditions.message(
            S.d("Z9MbEoIfAZt/+8KRo9C83sCvEUJvDS44xzlRZg==", -2066130002),
            S.d("FXTdTAbdu9v6aaTyTUxS+8oBF39dCYjMvI8tS2hFSXE6oJVwdCt2oVdK1dgxUBuaXIPDCg==", -1388852872)
         );
      } else {
         Conditions.message(
            S.d("ugULR0j6qYlgYGItlPlHwuh0sSUFpaOLITXB6A==", 1234901853), S.d("AsY7gX75SbGBsOwwFV5+maLYQEF0DTtSj2GUhq8LvdBAg+bM63Dt5Q==", -651194644)
         );
         this.poll(var1.trim(), Minecraft.m_20213497().m_69521290().m_27174212(), this.names(), true);
      }
   }

   private List<String> names() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.targets.getStringList()) {
         String var6 = var5.trim();
         if (var6.matches(S.d("Y8wO9j1qdhS/TB/6c3URNkJAt4bXJXLhJxIPUgDrqgs0hN0g", 1257190994)) && !var1.contains(var6)) {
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
                     StatusTracker.Status var1x = var2 != null && !var2.isEmpty() ? StatusTracker.status(var1, var2.replace(S.d("cFc=", 449318846), "")) : null;
                     if (var1x != null) {
                        StatusTracker.this.own = var1x;
                     }

                     final ArrayList var2x = new ArrayList();
                     boolean var3x = false;

                     for (String var5 : var3) {
                        String var6 = StatusTracker.this.uuid(var5);
                        if (var6.isEmpty()) {
                           if (var4) {
                              var2x.add(S.d("w61m7Q==", 1431769241) + var5 + S.d("MFcptnx5ovQXHNBayuDfu+3jhvyc34Gi", 563187268));
                           }
                        } else {
                           StatusTracker.Status var7 = StatusTracker.status(var1, var6);
                           if (var7 == null) {
                              if (var4) {
                                 var2x.add(
                                    S.d("bk9Csg==", 1011196897)
                                       + var5
                                       + S.d("40RIZv5iHqq1f7krdwDhMgzEhzZUKjbkQX3t7j/3yRF/2i9rpJmq/u1HPsiz3gZLbOk=", -1414455552)
                                 );
                              }
                           } else {
                              StatusTracker.Status var8;
                              synchronized (StatusTracker.this.statuses) {
                                 var8 = StatusTracker.this.statuses.put(var5, var7);
                              }

                              boolean var9 = var7.sameGame(StatusTracker.this.own);
                              String var10 = S.d("yqK8Lw==", -536929767)
                                 + var5
                                 + S.d("ZQD7GLAmXmIODg==", -17673131)
                                 + var7.describe()
                                 + (var9 ? S.d("Ydf7uH/fwKCzdyaowSDz4a2ApL2lfB8Sl+amgvTXBqaQCw==", -1302308024) : "");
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
                        var2x.add(S.d("4c7ebImNzzB0dPCthWzPklOlIBEQv0BWaqnM8XGyo+7NwnZP", -660532394));
                     }

                     Minecraft.m_20213497()
                        .m_78135006(
                           new Runnable() {
                              @Override
                              public void run() {
                                 for (String var2xx : var2x) {
                                    Conditions.message(S.d("37ICzMZ4/euTaJ7455EPjUJvY9+5d2tdG1DWtw==", 1662050633), var2xx);
                                 }

                                 if (var16 && Minecraft.m_20213497().f_28396371 != null) {
                                    Minecraft.m_20213497()
                                       .m_08508000()
                                       .m_76360080(C_70106630.m_45291123(new C_22168528(S.d("v+1ZTjWSnrEATHA3TKfd7RjS2Zg=", 1093529752)), 1.0F));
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
      String var5 = var4 != null && var4[0] != null ? var4[0].replace(S.d("av0=", -1919897395), "") : "";
      if (!var5.isEmpty()) {
         this.uuids.put(var2, var5);
      }

      return var5;
   }

   private static StatusTracker.Status status(String var0, String var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = (HttpURLConnection)new URL(
               S.d("xf6YN9PgRxSmBoJVWKMT9wMxqZLq9ugJGPwJGYhYxHkAKS8Uu1PS7qKRXeqIGILYKlOdbzrQ8OEhkvXvUAbD/6/e6WFCbJF0hTyQSvjb", -2022782260) + var1
            )
            .openConnection();
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(4000);
         var2.setRequestProperty(S.d("GHZSu1DnrfDUxbQaVoE=", 962451297), var0);
         var2.setRequestProperty(S.d("R+r5yIj++FaeA5+SDZvEef9gGAo=", 463872768), S.d("Z5tlfkYhA/t2YQ==", 1700814189));
         if (var2.getResponseCode() != 200) {
            return null;
         }

         JsonObject var3;
         try (InputStream var4 = var2.getInputStream()) {
            var3 = new JsonParser().parse(new InputStreamReader(var4, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var27 = var3.has(S.d("UbdeA6ib6GYBax17ET0=", -341598498)) && var3.get(S.d("g0gQtwBGmHtdbtUyVyY=", -1449564354)).isJsonObject()
            ? var3.getAsJsonObject(S.d("baDZ8UbMhnBCSOpCE68=", -399277451))
            : null;
         if (var27 == null) {
            return null;
         }

         boolean var28 = var27.has(S.d("r127Qo1+2NgX/OeB", -1269395091)) && var27.get(S.d("+w3b4IYG6BVrR9X9", -1722602046)).getAsBoolean();
         return new StatusTracker.Status(
            var28,
            string(var27, S.d("GyyBO0q+2uv4XlKdLBtk1A==", -1137885657)),
            string(var27, S.d("bhWJDtegF+Y=", -673361625)),
            string(var27, S.d("sNqAmltC", -1029826306))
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
         return S.d("Dz91ShORi2MzDgxq", 265554409);
      }

      String var1 = var0.replace('_', ' ').toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1.split(S.d("6jA=", -1766294373))) {
         if (!var6.isEmpty()) {
            var2.append(var2.length() == 0 ? "" : S.d("T5k=", 232752227)).append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1));
         }
      }

      return var2.toString();
   }

   private static String prettyMode(String var0, String var1) {
      String var2 = BEDWARS_MODES.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = var0 != null && var1.startsWith(var0 + S.d("rrI=", 174312126)) ? var1.substring(var0.length() + 1) : var1;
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
            var2.add(new StatusTracker.Row(var5, S.d("69lhmLkJa8dzwg==", -1997513272), false));
         } else if (var6.online || !this.onlyOnline.getBoolean()) {
            var2.add(new StatusTracker.Row(var5, var6.describe(), var6.sameGame(var3)));
         }
      }

      if (var2.isEmpty() && var1) {
         var2.add(
            new StatusTracker.Row(
               S.d("lphy4P8fSs9NVkmF", -1341075860),
               new StatusTracker.Status(
                     true,
                     S.d("6Pt64i4scqKD8+JNyUo=", -1452829260),
                     S.d("sRGiud8m8WVEpZBKe7f26SyOTMvkz5qcCIvTARJ3AYpABg==", 1834793290),
                     S.d("RI6QXMjnlK7/aoWtdX5npq5R79o=", 1610874843)
                  )
                  .describe(),
               true
            )
         );
         var2.add(
            new StatusTracker.Row(
               S.d("vlnosayjHbQOtV7Q", -1447262101),
               new StatusTracker.Status(true, S.d("zP4Wipe8XwoCqALFBh8=", -1892491125), S.d("YiABZ5eMwUcYRA==", -528127465), null).describe(),
               false
            )
         );
         var2.add(new StatusTracker.Row(S.d("bRowK//MHc8BiBTxmcA=", 1629045484), new StatusTracker.Status(false, null, null, null).describe(), false));
      }

      return var2;
   }

   private String header() {
      long var1 = this.checkedAt;
      return var1 == 0L ? "" : S.d("eNIXKQ==", -654021278) + Math.max(0L, (System.currentTimeMillis() - var1) / 1000L) + S.d("vQi4CYY9/pFF8w==", -436029924);
   }

   private static int[] size(C_23014920 var0, List<StatusTracker.Row> var1, String var2) {
      int var3 = 0;
      int var4 = 0;

      for (StatusTracker.Row var6 : var1) {
         var3 = Math.max(var3, var0.m_09235706(var6.name));
         var4 = Math.max(var4, var0.m_09235706(var6.status));
      }

      int var7 = Math.max(var3 + 10 + var4, var0.m_09235706(S.d("/Xt0jtuz3gRlBY/oJ410OiGIncGHrgGF/JP0eA==", -1046665854)) + 10 + var0.m_09235706(var2)) + 10;
      return new int[]{var7, 14 + var1.size() * 11 + 5, var3};
   }

   private static void draw(C_23014920 var0, int var1, int var2, List<StatusTracker.Row> var3, String var4) {
      int[] var5 = size(var0, var3, var4);
      int var6 = var5[0];
      int var7 = var5[1];
      Theme.refresh();
      int[] var8 = Theme.stops();
      Draw.glow(var1, var2, var6, var7, 3.0F, 6.0F, 1610612736, null);
      Draw.round(var1, var2, var6, var7, 3.0F, -1879048192);
      Draw.roundGradient(var1, var2, var6, 2.0F, 1.0F, var8, 255);
      var0.m_27673420(S.d("y9WwZGdOOBX8RSX6J4E5qpgfu5qk0WLv5rjZxA==", 583796372), var1 + 5, var2 + 4, Theme.accent());
      var0.m_27673420(var4, var1 + var6 - 5 - var0.m_09235706(var4), var2 + 4, -1);

      for (int var9 = 0; var9 < var3.size(); var9++) {
         StatusTracker.Row var10 = (StatusTracker.Row)var3.get(var9);
         int var11 = var2 + 14 + var9 * 11;
         if (var10.withYou) {
            Draw.round(var1 + 2, var11 - 1, var6 - 4, 11.0F, 2.0F, 1358901296);
         }

         var0.m_27673420(var10.name, var1 + 5, var11 + 1, var10.withYou ? -43691 : -1);
         var0.m_27673420(var10.status, var1 + 5 + var5[2] + 10, var11 + 1, -1);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.showHud.getBoolean()
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            C_23014920 var4 = Snowy.instance.getGuiConfig().noticeFont();
            String var5 = this.header();
            int[] var6 = size(var4, var3, var5);
            float var7 = this.hudScale();
            int[] var8 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var6[0] * var7), Math.round(var6[1] * var7));
            C_37925375.m_55305366();
            C_37925375.m_36201038(var8[0], var8[1], 0.0F);
            C_37925375.m_77345436(var7, var7, 1.0F);
            draw(var4, 0, 0, var3, var5);
            C_37925375.m_23590488();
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
   public int[] previewSize(C_23014920 var1) {
      int[] var2 = size(var1, this.rows(true), S.d("7PK2wCQCswBLNe4yoE0=", 1059606086));
      return new int[]{var2[0], var2[1]};
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      draw(var1, var2, var3, this.rows(true), S.d("n7i7m3my+nsV9wD2CmbG9GsR", -723301499));
   }

   static {
      BEDWARS_MODES.put(S.d("+sgAjjxUzP7UELnheY+w46i/UEOgtgvtRxF7aHqCcT00mQ==", 1451078693), S.d("UaYcJ8IePwk=", 1949223938));
      BEDWARS_MODES.put(S.d("Vkj+dlUfwIy+CbkzC4SUywapgEaCEFscgC2050+rcM6Ozw==", 1094777261), S.d("Z9iqG0aU8iawML6Ud3w=", 577824309));
      BEDWARS_MODES.put(S.d("DO+aEHiUnXyO7VGtyydfnaFnWuh3X9rrZNfuCE2JvF8Yzcsp", 1738612075), S.d("imqLB7em4z30MzqmcP4=", 1499845371));
      BEDWARS_MODES.put(S.d("fl0h3wBjjX7djsxY70hT7D6Tzcj8/EZXg+nQick6BQX02w==", -905105795), S.d("uiZLdp+pC9szhD3dwmo=", -1860638069));
      BEDWARS_MODES.put(S.d("jFTkCv3vAkYxW/WzlHClHIdTpWvZcsTd5q60YZ53bOE=", -1305724058), S.d("KeqQiYg+", 979927841));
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
            && !S.d("E0at6OJvCWS7zQ==", -644286093).equals(this.mode)
            && eq(this.mode, var1.mode)
            && this.map != null
            && eq(this.map, var1.map);
      }

      String describe() {
         if (!this.online) {
            return S.d("0aHGwCYpBTHvVm16ds7nRaaJ", 1828441046);
         }

         StringBuilder var1 = new StringBuilder(S.d("+B+UkQ==", 1506963852)).append(StatusTracker.pretty(this.gameType));
         if (this.mode != null) {
            var1.append(S.d("8P2r0f0lmpXggF3+2Ew=", -766916726))
               .append(
                  S.d("hidIqvxqV29Pxg==", -2017706202).equals(this.mode)
                     ? S.d("tbT/gwEEQSycjA==", 1090100384)
                     : StatusTracker.prettyMode(this.gameType, this.mode)
               );
         }

         if (this.map != null) {
            var1.append(S.d("hx4J5zT9OxuzJEiTQwoD4g==", -1683169638)).append(this.map);
         }

         return var1.toString();
      }

      private static boolean eq(String var0, String var1) {
         return var0 == null ? var1 == null : var0.equals(var1);
      }
   }
}
