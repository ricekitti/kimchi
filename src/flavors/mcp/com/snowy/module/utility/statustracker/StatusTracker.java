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
import com.snowy.z.Recovered_2y;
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
   public static final String CAT = S.d("KVLK2VrhjhP3gaYAhBVxKZw1e/R6vCXouM4=", -1286396221);
   private static final String NAME = S.d("cZkli12ncKwZHpnuxOZSFGkwO+8au2PFg5KD/w==", 1679901208);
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
         Thread var2 = new Thread(var1, S.d("JNkKAnG4q0tRDO12Iknhvz/swJmt//mX+YhhgaPS9BpxOisbo33qziIC", -918411623));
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
         S.d("fTRq8pgMNbPL0vDP90IYQ46//yuXKCCX/qY=", 20714205),
         S.d("LJKA1FA5AINrthrlv2U=", -1313427844),
         false,
         S.d(
            "rBIHwBhyNQAAH+K5eZcvvKeaYu4gEd7QHgXuML1Wn2oCz5+ndAOsBMYj1u2D5GRMX9xAhfKLQHEUbEtwFdh0+ZPCSOoqkrtUd9o5/kg2uB0CBzuMzwLvpbIeqeq8R2hT9D3epFRf",
            -1092888422
         )
      );
      this.targets = var1.get(
         S.d("/nHCCogzY1nbuJi9QbmqLzHYPKQAaR09dT8=", -1163166526),
         S.d("ld8QRKrh+8HGTe1usAc=", 1689445680),
         new String[0],
         S.d("9vgWr+QiRbBI/mqd3HHn2luux9+EEodWJYjOSsfsJuNfcA==", -1701774778)
      );
      this.interval = var1.get(
         S.d("kY4/mijklrvvmXjRGXYUaRKeC0t/GpP3zOA=", -1776554778),
         S.d("gaGXr6Hj2lHL73ZDDB1zqw==", 1145700226),
         30,
         S.d("r1/DJTVlJjycEx+oBFlaR1xKytOMMiBF9ZWRkg5BRibxe1Cl+mlygzhRdj3v6TV3", 445224276),
         10,
         300
      );
      this.offlineAlerts = var1.get(
         S.d("Ak5ya0rmcg8duObvsky2bxoK5yNHdH2j4JU=", -1089254697),
         S.d("HAaarAHdzGl1yiPW025ESvzScYYzf1My7vldkQ==", -215535548),
         false,
         S.d("1F0+Mm8Ud+U7XaFQcRyZ1SFe5WRA1EC8EkrHuXqgCu18GJ6+ipoKnyKtJj6hylpCl7wMTEC3IpWZkYrTufHZoFhJ0GEGOw==", 381647753)
      );
      this.sound = var1.get(
         S.d("mnwNdJg8f7f0r55IuYq63TFFxkZ/GEpYlww=", -781312598),
         S.d("uTa1SOho2S12+Q==", 457877590),
         true,
         S.d("O70ifLj02qvSxgWpvnrBbERgF14RZftlAOEPuExxsxeNv8Nvmazq7lQUqB89QxtbX3rdCvWu3egh4boTvAg=", 502968542)
      );
      this.showHud = var1.get(
         S.d("BhR4gARKP04DPNFolXfLAhVAPHqK/7+ooPA=", -112116034),
         S.d("8WA49zju2Zom3uqWxItvCA==", -1863420547),
         true,
         S.d("ywhIP3Dt2oDN5y0xgmAD5BojOZlLZMlSwGCtKc/GGo62+ICIcDdUIymwYfD1zm9Y5ADkuE+kDIkqbg==", -1921617078)
      );
      this.onlyOnline = var1.get(
         S.d("HQ1h4GEEhu3I0PTjd9IvaQny5ZNY2JxuLy0=", -1234482528),
         S.d("MvBhKh28UAXTNiqbnHeU47JTtnK2Bg==", 1603713083),
         false,
         S.d("NEiIUakjNOX9Rzf6ztGAsHQFhucB+3vnsz/6kc6JwthWWZhsNpCBtjammsc=", -1812099258)
      );
      this.hudX = var1.get(S.d("8pqKSaNi0JuNz1U06AXMFfGhz+db2TxXoJM=", -1144406125), S.d("e9cSdaA/H3YtWQ==", -1340040929), 0.0, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("QN/e5DAXvud+3MBgfQn+d2EO74JNAG9F9dk=", -556446111), S.d("w6fju3Npi1cmTw==", 1976792874), 0.3, "", 0.0, 1.0);
      this.hudScale = var1.get(
         S.d("s+cI9INrVjUzHfUa86Clqfo8FvBxRJBnp4U=", 619899550),
         S.d("qY6Z1TUtVyy2FGAOcDYa4kOQ", -1120754762),
         100,
         S.d("Ug6pSAYexpVM7/0WYrM9R92N3topeQqeFp4=", 620429873),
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
         Minecraft var2 = Minecraft.getMinecraft();
         long var3 = System.currentTimeMillis();
         if (var2.thePlayer != null && var3 >= this.nextPoll) {
            this.nextPoll = var3 + this.interval.getInt(30) * 1000L;
            String var5 = Snowy.instance.getOverlayConfig().getHypixelKey();
            if (var5 != null && !var5.trim().isEmpty()) {
               this.warnedKey = false;
               this.poll(var5.trim(), var2.getSession().getPlayerID(), this.names(), false);
            } else {
               if (!this.warnedKey) {
                  this.warnedKey = true;
                  Conditions.message(
                     S.d("j5HwO3V20ieCWoaBnj2svBVgpvsk5IAAxO/obQ==", -221096506),
                     S.d(
                        "Bqkz1JbqYbUMYuzVJJ/AgPfS5EIbSdLHd+h1qDOQXc8fqEH6GRhFrukuA8UEsRlxPdIdYxGGzMMUH72prWMkqkXxX7m9lgCt7zJAANbYh923YDkUf2+sq1uZkMDAIWJGG9pG7V5ZAhOoVQ==",
                        -2033590060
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
            S.d("oRBnR3BiJm8RcE+YHICv7n0/2ONvlCFnakjmnQ==", 934520818),
            S.d(
               "c7dtthBDLdXU41oZtRGgYNFP9KHzAizluLvu6D394yzxaMHo2tiMsGRvCcWc8Q3c+tjtlGb+HYezqH2/dRxFsCEAbKk0YnrD+x0v0kXXMuHFLibCKEap8T3GcIKJ2ffdB1qWkzo588W4Nw==",
               -2142276642
            )
         );
      } else if (this.names().isEmpty()) {
         Conditions.message(
            S.d("s59sjo7Ln32MZnFbQITjruUG+7gGfAUW/t30OA==", 1232231215), S.d("+qKOy3KyfLxwyP1hOhRtogoSzoDtyszimm8rNHXZJKBKCBN55DjxxzOt1/I1sSfWPAI=", 932759122)
         );
      } else if (this.busy) {
         Conditions.message(
            S.d("HQRu5nwdfgPgqndTIaarK43Euw5kWMQ9jL1gNg==", 186754607),
            S.d("2gGW7zLYuE2iTJGV8ePu9UZuaBNwD4KyevsqVBmlfdglsuM+faw/TEG4+tGQDw0f4kPgGw==", 676863133)
         );
      } else {
         Conditions.message(
            S.d("1sxTx71R+pjLAopl2I0D0y/KxQ59d4SRD+DJ9g==", 1993528884), S.d("Qt0I6fxUxCb1SLvH1Kjak0Ps5m7Qiy4gXoRo3PsxenLWn9FQXuowiA==", -1250298145)
         );
         this.poll(var1.trim(), Minecraft.getMinecraft().getSession().getPlayerID(), this.names(), true);
      }
   }

   private List<String> names() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.targets.getStringList()) {
         String var6 = var5.trim();
         if (var6.matches(S.d("3AxbuxEWJkPMee0tJQ3eRCh2+cFv8KxNDYhs4ZYmnmF3UV+Z", -1068395390)) && !var1.contains(var6)) {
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
                        ? StatusTracker.status(var1, var2.replace(S.d("qBU=", 1011339774), ""))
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
                              var2x.add(S.d("e4DV+Q==", -1400108470) + var5 + S.d("Rmh/iGDMfDftJj3ArAK2Ele5IwYdoCYJ", -1020473013));
                           }
                        } else {
                           StatusTracker.Status var7 = StatusTracker.status(var1, var6);
                           if (var7 == null) {
                              if (var4) {
                                 var2x.add(
                                    S.d("zohITg==", 492904744) + var5 + S.d("33R1wWEX2Oi10Kv09kGpMfzhDPdFRQBzZXDwAw3Q0c8ET5kDB90y8K/Xe8We4ZVeO5g=", -659836392)
                                 );
                              }
                           } else {
                              StatusTracker.Status var8;
                              synchronized (StatusTracker.this.statuses) {
                                 var8 = StatusTracker.this.statuses.put(var5, var7);
                              }

                              boolean var9 = var7.sameGame(StatusTracker.this.own);
                              String var10 = S.d("HqJ+gA==", -1268419793)
                                 + var5
                                 + S.d("prc8ebuEHOnkRw==", 1743882418)
                                 + var7.describe()
                                 + (var9 ? S.d("Ptk2TmZgNcn7kC7Qaw/ELez0ufulGCQiTxl8wrAbYTVx7A==", 1025566157) : "");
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
                        var2x.add(S.d("ihawShPBV2WTWT2TzQHRfbXjV8ZTFwksPkqCG7IjizYaNXr+", -224225651));
                     }

                     Minecraft.getMinecraft()
                        .addScheduledTask(
                           new Runnable() {
                              @Override
                              public void run() {
                                 for (String var2xx : var2x) {
                                    Conditions.message(S.d("3oVBVmNO+UsdChfxct3q3MbqSZ43Su7N0Yxobw==", 2080597804), var2xx);
                                 }

                                 if (var16 && Minecraft.getMinecraft().thePlayer != null) {
                                    Minecraft.getMinecraft()
                                       .getSoundHandler()
                                       .playSound(PositionedSoundRecord.create(new ResourceLocation(S.d("T/6ZSqhggIIqfVRZtzfdvMnzhAY=", 1882945420)), 1.0F));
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

      String[] var4 = Recovered_2y.convertPlayer(var1);
      String var5 = var4 != null && var4[0] != null ? var4[0].replace(S.d("uIA=", 1122357696), "") : "";
      if (!var5.isEmpty()) {
         this.uuids.put(var2, var5);
      }

      return var5;
   }

   private static StatusTracker.Status status(String var0, String var1) {
      HttpURLConnection var2 = null;

      try {
         var2 = (HttpURLConnection)new URL(
               S.d("/FKeO4OvUDvoCUNKftFo0att/AbyLNvx6un8wlbOTwumHOjUitiDIW8/IzSCvkLOp2VkCgyRDPkIBgj05g/yOjfR70LsY4RsTlHJTrBY", -1347486747) + var1
            )
            .openConnection();
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(4000);
         var2.setRequestProperty(S.d("LnjQXV9z+SLdwCb5SvI=", 2004979994), var0);
         var2.setRequestProperty(S.d("AeqRxuDbcDEV9C1Yaaxjoontizk=", 1260411866), S.d("faADpUKQD+sKfcGn", 286188802));
         if (var2.getResponseCode() != 200) {
            return null;
         }

         JsonObject var3;
         try (InputStream var4 = var2.getInputStream()) {
            var3 = new JsonParser().parse(new InputStreamReader(var4, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         JsonObject var27 = var3.has(S.d("ejKnmhl6ibcgTRwBLt4=", -447143080)) && var3.get(S.d("Oc+L/j1jWdaxssnm2Zw=", 1427636467)).isJsonObject()
            ? var3.getAsJsonObject(S.d("ZS2EevXKO3v4oXnVebs=", -1621884063))
            : null;
         if (var27 == null) {
            return null;
         }

         boolean var28 = var27.has(S.d("P/aG53j0gvuc4DxX", 1480226340)) && var27.get(S.d("0dHvCQYFSa7iaNf9", 927431082)).getAsBoolean();
         return new StatusTracker.Status(
            var28,
            string(var27, S.d("y6OeKgXyUATgVgZFhigpLA==", -1269940900)),
            string(var27, S.d("V7uj1wX+e5o=", 333032999)),
            string(var27, S.d("/8CnHv3f", 1620494776))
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
         return S.d("6aN+WuMuVRQYfJ6j", -2132184508);
      }

      String var1 = var0.replace('_', ' ').toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1.split(S.d("dbI=", 659270975))) {
         if (!var6.isEmpty()) {
            var2.append(var2.length() == 0 ? "" : S.d("raA=", -818721022)).append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1));
         }
      }

      return var2.toString();
   }

   private static String prettyMode(String var0, String var1) {
      String var2 = BEDWARS_MODES.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = var0 != null && var1.startsWith(var0 + S.d("Q7Y=", 1033746748)) ? var1.substring(var0.length() + 1) : var1;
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
            var2.add(new StatusTracker.Row(var5, S.d("UG/1EA64kTYVsg==", -517114017), false));
         } else if (var6.online || !this.onlyOnline.getBoolean()) {
            var2.add(new StatusTracker.Row(var5, var6.describe(), var6.sameGame(var3)));
         }
      }

      if (var2.isEmpty() && var1) {
         var2.add(
            new StatusTracker.Row(
               S.d("a/JwBVxqyqQszuyN", 1853941681),
               new StatusTracker.Status(
                     true,
                     S.d("4pnEgR7eGDv4UEyNPYU=", -1749928273),
                     S.d("eiGuVVcJc2Qq6e7+NW7yYhIJ8H8R7NiIjhR6F62B6rZCcg==", 1407684714),
                     S.d("GV22TvYIoWNgBgGZACc3T4EPQ+A=", 160603849)
                  )
                  .describe(),
               true
            )
         );
         var2.add(
            new StatusTracker.Row(
               S.d("nfkjAtAtN1PYWQSm", -1471560856),
               new StatusTracker.Status(true, S.d("+L45JZwi+zZaaRanNyI=", -1941315524), S.d("K3dXsjr6RMcEUw==", -1833047091), null).describe(),
               false
            )
         );
         var2.add(new StatusTracker.Row(S.d("Wxjo6vOhheDGRVrKgls=", 1041917672), new StatusTracker.Status(false, null, null, null).describe(), false));
      }

      return var2;
   }

   private String header() {
      long var1 = this.checkedAt;
      return var1 == 0L ? "" : S.d("lmXq2w==", 844917098) + Math.max(0L, (System.currentTimeMillis() - var1) / 1000L) + S.d("ZwD6cq7ryvza2w==", 1100521386);
   }

   private static int[] size(FontRenderer var0, List<StatusTracker.Row> var1, String var2) {
      int var3 = 0;
      int var4 = 0;

      for (StatusTracker.Row var6 : var1) {
         var3 = Math.max(var3, var0.getStringWidth(var6.name));
         var4 = Math.max(var4, var0.getStringWidth(var6.status));
      }

      int var7 = Math.max(var3 + 10 + var4, var0.getStringWidth(S.d("VwyYf4EkBKeu+jQLvV+0oogVzzQFL8xXy8QP3Q==", -723161961)) + 10 + var0.getStringWidth(var2))
         + 10;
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
      var0.drawStringWithShadow(S.d("XzLzRABrJ9rNqFP/FJ6B07FxKS1hIYtY/9sKmw==", 1646968831), var1 + 5, var2 + 4, Theme.accent());
      var0.drawStringWithShadow(var4, var1 + var6 - 5 - var0.getStringWidth(var4), var2 + 4, -1);

      for (int var9 = 0; var9 < var3.size(); var9++) {
         StatusTracker.Row var10 = (StatusTracker.Row)var3.get(var9);
         int var11 = var2 + 14 + var9 * 11;
         if (var10.withYou) {
            Draw.round(var1 + 2, var11 - 1, var6 - 4, 11.0F, 2.0F, 1358901296);
         }

         var0.drawStringWithShadow(var10.name, var1 + 5, var11 + 1, var10.withYou ? -43691 : -1);
         var0.drawStringWithShadow(var10.status, var1 + 5 + var5[2] + 10, var11 + 1, -1);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.showHud.getBoolean()
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            FontRenderer var4 = Snowy.instance.getGuiConfig().noticeFont();
            String var5 = this.header();
            int[] var6 = size(var4, var3, var5);
            float var7 = this.hudScale();
            int[] var8 = this.placeBox(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var6[0] * var7), Math.round(var6[1] * var7)
            );
            GlStateManager.pushMatrix();
            GlStateManager.translate(var8[0], var8[1], 0.0F);
            GlStateManager.scale(var7, var7, 1.0F);
            draw(var4, 0, 0, var3, var5);
            GlStateManager.popMatrix();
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
      int[] var2 = size(var1, this.rows(true), S.d("BqcIkGpzEEaUKp0T1GM=", -1123393785));
      return new int[]{var2[0], var2[1]};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      draw(var1, var2, var3, this.rows(true), S.d("hqB/ncxPnm3QlpmqydsyJEE1", 679089869));
   }

   static {
      BEDWARS_MODES.put(S.d("1gnF5KISJvPkJW1vlwbE54iZEcDXWN+Zwu+q8LGhM9WO/Q==", -1674685007), S.d("tlWlXsjusWk=", -391060048));
      BEDWARS_MODES.put(S.d("2AMmcFhlkV5v17A+45OrIc98W90e3w7/s7uKmt5fhpluOg==", -684475639), S.d("XvBluoUnH2DVWmxlFvI=", -900623241));
      BEDWARS_MODES.put(S.d("/s70+N0Okrjp1lo9ISoZcZIa9kRAJ9RXb9V4FqYMPQ8NAUAS", 2076796436), S.d("Athi1YxjyobgN5+Wc80=", 1943653569));
      BEDWARS_MODES.put(S.d("xoy9LT+fsJEylALp3FfSDan4OV4kQbwIZ4Rv5zEBHUoSZw==", -887358935), S.d("8dEO9aG4GFjMUI/BirM=", 2037957077));
      BEDWARS_MODES.put(S.d("zmGAeA2G2NrGlCZsa7h8IIv8dQkRiIYkbOW6VTAWkRw=", 929006679), S.d("kJUqVVkD", -625137374));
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
            && !S.d("/XPFNf+OMGxEMg==", -1828012864).equals(this.mode)
            && eq(this.mode, var1.mode)
            && this.map != null
            && eq(this.map, var1.map);
      }

      String describe() {
         if (!this.online) {
            return S.d("LJCtp95CCxGgnXmwIgfY6i28", -440140539);
         }

         StringBuilder var1 = new StringBuilder(S.d("ZKfYRg==", 2139558258)).append(StatusTracker.pretty(this.gameType));
         if (this.mode != null) {
            var1.append(S.d("if+fYrQLBWOPSu4bM4c=", 1813043953))
               .append(
                  S.d("XY4avHSify9gwQ==", -436351866).equals(this.mode)
                     ? S.d("OVUJWlx6hgI+yQ==", 608915973)
                     : StatusTracker.prettyMode(this.gameType, this.mode)
               );
         }

         if (this.map != null) {
            var1.append(S.d("dGA5PRhAr8k+R24PZcHPaA==", 1323468491)).append(this.map);
         }

         return var1.toString();
      }

      private static boolean eq(String var0, String var1) {
         return var0 == null ? var1 == null : var0.equals(var1);
      }
   }
}
