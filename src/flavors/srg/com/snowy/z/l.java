package com.snowy.z;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientDisconnectEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.util.EnumChatFormatting;

public final class l {
   public static final String CAT = S.d("iR3mZOqQYioHmg==", 810346961);
   private static final String NAME = S.d("rdv/iqo4bbogvg==", -352766232);
   private static final int SLOTS = 21;
   private static final long CLICK_GAP_MS = 175L;
   private static final long SETTLE_MS = 200L;
   private static l instance;
   private final Property enabled;
   private final Property antiQuickBuy;
   private final Property antiPing;
   private final Property pingBoost;
   private final File file;
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private Map<String, l.Record> records = new HashMap<>();
   private static final int TRIES = 3;
   private static final long VERIFY_MS = 700L;
   private final int[] tries = new int[21];
   private l.Step step = l.Step.IDLE;
   private boolean restoring;
   private List<String> target;
   private int position;
   private int pagesTried;
   private final Map<String, Integer> pages = new HashMap<>();
   private int crawlPage;
   private String lastLook = "";
   private long lastChangeAt;
   private List<String> copying;
   private List<String> copied;
   private final Property copyName;
   private long deadline;
   private long nextClickAt;
   private boolean awaiting;
   private long awaitUntil;
   private int clickedWindow;
   private String clickedLook = "";
   private int mappedWindow = Integer.MIN_VALUE;
   private int[] mapping;
   private final ItemStack[] shownStacks = new ItemStack[21];
   private static final long REOPEN_MS = 2000L;
   private long shownAt;
   private boolean carried;
   private boolean judged;
   private int[] expected;
   private List<String> expectedReal;
   private List<String> expectedServer;
   private boolean forwarding;
   private int warnedWindow = Integer.MIN_VALUE;
   private String pageLook = "";
   private long pageSince;

   public l(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("DuKS1Ul3fgr+xw==", -174570651),
         S.d("VExu7HKNSc81ung2jFE=", 1647511955),
         false,
         S.d(
            "hUd01vZygpBDLT+M9kkzGVTVnK+C7zGTAL3j481iMDvgOtnuPX9gVgguvoVbstcChno/wqliON5dPDrLyNTLl8+bDXv/wiKL+o6eLn0vKadw7IJpdWftm4PzQaUJugiPUiBTZI6J",
            -643539608
         )
      );
      this.antiQuickBuy = var1.get(
         S.d("Np24JHewJOsczQ==", -1244353285),
         S.d("kXik/aca6ye0vqVS0OxbqzHYW2/ix3s/DYVOSnLNBpCUv1ZoeOAlUtivX5UNqQ==", 1039740693),
         true,
         S.d(
            "mGW5Zqns31if/HwM4m78nvry14iq8M5OtaR6YiXZwXAcPCLWXahTHK/F/vawf2iE8AGvFowSncm5ypGBQWKROj6/RejdxqyQcHkvaf5hhmwTGevutpQKy9wJWAT2l7wdF+hfGSKEeqBVXZVga9hKixXqKNQDuNVHbuzULFMJViShlNAF7OheUGYWPSxY5GgQM3oVkFoM2mGqT13zrLlfqVvUAMdKT1eN",
            778566552
         )
      );
      this.antiPing = var1.get(
         S.d("ZW08dZL1v2fqEQ==", 938484704),
         S.d("tw7CjSWE7mC3DQCWsUaDU9/NuwSCb50yFhUJMMTqYTKPQr/G", -1470129228),
         false,
         S.d(
            "ZGYtRzt0EG9Hg3BFcaytTcmojuCFNt5L/+N0d0Q4zOdpTU0WBpTWfmqnWASB8v8XhpRzaI/3v7wPjp1c0gWXg73XXGN9IQggei0XWspB6+zu4Fdy3QGorf0YB9oeZ94lLQKRJG+DYF/VvjyHMIYZmbPbbzaxKmNVH3wUh7yxjHYH42ds",
            -546646090
         )
      );
      this.pingBoost = var1.get(
         S.d("MxfxrBr8cngBIw==", -4995319),
         S.d("hsteinea7rZfaIoQI1OdKIR8uGY=", 2083841451),
         100,
         S.d("oERXt3+kRzi0NIMz0mU0nY4m73ZhAajpSsjPst8MdbzAJ13N7Jp63RCZgwyo4cxoNHDfj3e0WRg=", -1265357053),
         50,
         1000
      );
      this.copyName = var1.get(
         S.d("1PX1ywe+DRA3Ug==", -988761106),
         S.d("D5n+qY4UU/iH2X44lfgEKfEW/wvXyA==", -1812666313),
         "",
         S.d(
            "Z9K/X/cu2ueTMPxFy/HNXAUX+Vu2+RPROrpEnhGCrUhXY908jcbJE1PNgF5Vsu7jzu5aMa1/b+Ev86UhQ2AL4K/6xIgIGd/2bR6CMwGw2gRImItr4TzP1w6O7L4kWteHTpBS+RLCbGAMy7r8",
            355096078
         )
      );
      InboundPackets.filter(new InboundPackets.Filter() {
         @Override
         public boolean drop(Packet<?> var1) {
            return Recovered_3.inbound(var1);
         }
      });
      this.file = new File(
         new File(Minecraft.func_71410_x().field_71412_D, S.d("q0PVn0JUX6Vdzw==", -1055259845)), S.d("3f5tOM1XeamfAGMzAR+n8EWekfI=", 1185507094)
      );
      this.load();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property antiQuickBuyProp() {
      return this.antiQuickBuy;
   }

   public Property antiPingProp() {
      return this.antiPing;
   }

   public Property pingBoostProp() {
      return this.pingBoost;
   }

   public Property copyNameProp() {
      return this.copyName;
   }

   @SubscribeEvent
   public void onPingTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.func_71410_x();
         boolean var3 = this.enabled.getBoolean() && this.antiPing.getBoolean() && var2.func_147114_u() != null && Recovered_3.inLobby(var2);
         Recovered_3.set(var3, this.pingBoost.getInt(100));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      Recovered_3.clear();
   }

   private void load() {
      if (this.file.exists()) {
         try (FileReader var1 = new FileReader(this.file)) {
            Type var3 = (new TypeToken<Map<String, l.Record>>() {}).getType();
            Map var4 = (Map)this.gson.fromJson(var1, var3);
            if (var4 != null) {
               this.records = var4;
            }
         } catch (Exception var15) {
         }
      }
   }

   private boolean save() {
      this.file.getParentFile().mkdirs();

      try (FileWriter var1 = new FileWriter(this.file)) {
         this.gson.toJson(this.records, var1);
         return true;
      } catch (Exception var15) {
         return false;
      }
   }

   private static String account() {
      Minecraft var0 = Minecraft.func_71410_x();
      return var0.field_71439_g != null
         ? var0.field_71439_g.func_110124_au().toString()
         : (var0.func_110432_I().func_148256_e().getId() != null ? var0.func_110432_I().func_148256_e().getId().toString() : "");
   }

   public void setUp() {
      this.copying = null;
      this.begin(false);
   }

   public void setUpAsCopy() {
      if (this.copied == null) {
         Conditions.message(
            S.d("Aeekwr7TRuL0MA==", -1690485763),
            S.d("rMqgZpVLo8niDyujn+s/8rImFWcNre81owGJebSp80s7ILAu0lgRze5tGPTSt5iiez1WBCiAK73OKmuIkiGWvt3fD+y+7Q==", -1140564204)
         );
      } else {
         this.copying = new ArrayList<>(this.copied);
         this.begin(false);
      }
   }

   public void restore() {
      this.copying = null;
      this.begin(true);
   }

   public void fetchCopy() {
      final String var1 = this.copyName.getString().trim();
      final String var2 = Snowy.instance.getOverlayConfig().getHypixelKey();
      if (!var1.matches(S.d("r60Jk3UCfdcNHCok8ImJ0cqqjqTdDSAaZ1r2wTYKqRTvS1sJ", 715701836))) {
         Conditions.message(
            S.d("1jivMgW89z1YQQ==", -471731208),
            S.d("xXeqVNUHeMb6VBPCjhds8qJZbjNZW/0Fo2NBL9URsKIYJuFdoa3h8RX+DR7B8Wm1gc21epxwP8fbLg4zQJmNv72q8KugPaitZ5X1hterSszcsEmh5GJbmkwS0mI=", -24464074)
         );
      } else if (var2 != null && !var2.trim().isEmpty()) {
         Conditions.message(
            S.d("/aAY5ttDebIbLw==", 1784862682),
            S.d("H7oPvoi1yp7NzYjqt60if9qwGbws8w==", 961639790) + var1 + S.d("z2ROTrARt/bxBX4WdKC+jsTo+vctg0jrPST5Smnm", 1167758795)
         );
         new Thread(
               new Runnable() {
                  @Override
                  public void run() {
                     final List var1x = Recovered_39.fetch(var1, var2.trim());
                     Minecraft.func_71410_x()
                        .func_152344_a(
                           new Runnable() {
                              @Override
                              public void run() {
                                 if (var1x == null) {
                                    Conditions.message(
                                       S.d("YW62DdT2jXblLQ==", 1441991653),
                                       S.d("biTw0e3QtY5Xk/z5qMg2KsEBxJGdf6LS8h2cH9jSXQQ=", 6464934)
                                          + var1
                                          + S.d(
                                             "o+Z78fBYwlSaWu961tSAOdsgxSuhJwTUSLiqxeKTK1rzZrCWYHz5FQm00LB72CtcD31nHNehbQI/InTSqwJs6zR5Paf6ShUPmc7jli5NHVr2VPf3+eJCj4LzZjJ4D5E/vofUvwcokXS8yimCo38mqWpIWouFh0qqmta2yiFuGEqMMMkcEwFwVRcv",
                                             840301004
                                          )
                                    );
                                 } else {
                                    l.this.copied = var1x;
                                    StringBuilder var1xx = new StringBuilder();

                                    for (int var2x = 0; var2x < var1x.size(); var2x++) {
                                       var1xx.append(var2x == 0 ? "" : S.d("/DAfcnbbnis=", 975410485))
                                          .append(
                                             ((String)var1x.get(var2x)).isEmpty()
                                                ? S.d("GUupmrbE", 2127295128)
                                                : S.d("41OGGg==", 1567132807) + (String)var1x.get(var2x)
                                          );
                                    }

                                    Conditions.message(
                                       S.d("GRzwTlJ4DCi7YA==", 1502579646),
                                       S.d("rIx9BA==", -1204138625)
                                          + var1
                                          + S.d("znEH5aqCLBgduupkOs0PT7CB+bnVWtdfEFQ4IA==", 1754832326)
                                          + var1xx
                                          + S.d(
                                             "XSmjmBFLQpmN/IOzxhU2r/E2Nbw0v+zaN2qj4UuNMimfo2wvZfqzAk/MGxg8AWy4h73sfs1LZhUJSvqRt3kOxlW22153lHUz4in2uFe2HD+K4VBKGMWB4QmuocL0SzblVMOUlg==",
                                             493778184
                                          )
                                    );
                                 }
                              }
                           }
                        );
                  }
               },
               S.d("W/S71zVVqhun8qJvA/RWXF+dB3rFyC+SlrITRy39fqY6kQBek1xBwJKkW/nfnQ==", -303586937)
            )
            .start();
      } else {
         Conditions.message(
            S.d("ewDztYUJ6XycEw==", 1661901817),
            S.d(
               "VEXjiT8kd8P1VdWkB6IfApVGndHuD8jFAMWmUrpMa72qUJov5qSHHbYg1/CjH9EwEUQgMr6D1LnSmKeITmG5Py1d3H21CMv4QqtN9TimRxcXGv30uytDJyVunbjcAiFvmflY5nH96qhR2Q==",
               -1738472359
            )
         );
      }
   }

   private void begin(boolean var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.step != l.Step.IDLE) {
         Conditions.message(S.d("IGsM17tnIXkHHw==", -630894149), S.d("PHNFGOZcvccL81rBILRM9mgtixWJlFfp/vP3wlPZdbfa4QloLjjqlgBh0jFxLV8B", 1975663835));
      } else if (var2.field_71439_g != null && inBedWarsLobby(var2)) {
         l.Record var3 = this.records.get(account());
         if (!var1 || var3 != null && var3.real != null) {
            this.restoring = var1;
            this.target = null;
            this.pages.clear();
            var2.func_147108_a(null);
            var2.field_71439_g.func_71165_d(S.d("EsX4NozdotEwhM/zdxRZF8LU", 1513989408));
            this.enter(l.Step.SETTINGS);
            Conditions.message(
               S.d("WtMepANIYGyvYQ==", 1366829495),
               S.d("ZhaTKA==", 1463356801)
                  + (
                     var1
                        ? S.d("upPZCUBtC39cqBZCEJW2i6qkiwqiidDsO0C5ll5RqzGnZxivveUxCfGokYd8NdqINISXrQWY", -1950229020)
                        : S.d("BANXnhtn4Y36o3ecGHAHygbIiHEpqli2A2wFkIYW7GYnCkqhQ1bY9wKhFah3nMIFXqAnwGcSBCuUceJX5qTvDBo6oNz9J9Qj", -1096957155)
                  )
            );
         } else {
            Conditions.message(
               S.d("1L+RK66e5CPP8Q==", -708879908),
               S.d(
                  "lCi1A/TiIeb164HyL4wW+g9VbanSOoqRLFpuOaxYQ/0XdEhgjghODHpwNCPiczbenDp8FptXC+mzeQdWhW/tTen5zKz97vn0nsX43jPxg+vRz/TRHhXPit+3ayk8UBTvy6xb5yFjk2bKb745Flvs8HN1rnzbwWmaZBI=",
                  989029773
               )
            );
         }
      } else {
         Conditions.message(
            S.d("IWULYhvMK/9/bw==", 126002766), S.d("UmrX4zM1mHeMjMRTrtthsQwsCUbhFjYMMwXqaD/7x8rdvZvlwG7nr/C1s4yRH7VcZoEwAxrU/qed1BTcZmY=", 807992600)
         );
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != l.Step.IDLE) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g == null) {
            this.fail(S.d("VL9ZI0oNCP3MtJA1fqI6lcRp3XU5SZEs0LQ=", 555624212));
         } else {
            long var3 = System.currentTimeMillis();
            if (var3 > this.deadline) {
               this.fail(S.d("SOv+tyov4uuRWmUjAWBhMQ4c7GiRxIyrDu1QMypL0XbCIh6Sh4TNexUVcqgWE4Z7VtJ3b6YS42V+G2EPeQ/tLipp", 870748920));
            } else {
               ContainerChest var5 = var2.field_71462_r instanceof GuiChest && var2.field_71439_g.field_71070_bA instanceof ContainerChest
                  ? (ContainerChest)var2.field_71439_g.field_71070_bA
                  : null;
               if (var5 != null) {
                  String var6 = look(var5);
                  if (!var6.equals(this.lastLook)) {
                     this.lastLook = var6;
                     this.lastChangeAt = var3;
                  }

                  if (this.awaiting) {
                     boolean var7 = var5.field_75152_c != this.clickedWindow || !var6.equals(this.clickedLook);
                     if (!var7 && var3 < this.awaitUntil) {
                        return;
                     }

                     this.awaiting = false;
                  }

                  if (var3 - this.lastChangeAt >= 200L && var3 >= this.nextClickAt) {
                     IInventory var9 = var5.func_85151_d();
                     switch (this.step) {
                        case SETTINGS:
                           this.clickNamed(var5, S.d("B++YtVMzT04D1QrtVJkBg0wQu+oCUNSkOSPiwRR3D0QWDQ==", 1755502147), l.Step.BED_WARS_SETTINGS);
                           break;
                        case BED_WARS_SETTINGS:
                           this.clickNamed(var5, S.d("LTq6zfAFarglIigBaG1tWdWUlHkKEqxOhn/Otw==", 1729574916), l.Step.GRID);
                           break;
                        case GRID:
                           this.firstGrid(var5, var9);
                           break;
                        case CRAWL_START:
                           if (isCatalogue(var9)) {
                              this.crawlPage = 0;
                              int var10 = slotWithLore(var9, S.d("l0IfUgtHsMi+WluZg2E/FeSK2l4uRtEICvHP5EIAngR4HUD/bVDiqBI17FfzGjZL4ikXTQ==", 1856186547));
                              if (var10 >= 0) {
                                 this.click(var5, var10, 1);
                              }

                              this.enter(l.Step.CRAWL);
                           }
                           break;
                        case CRAWL:
                           this.crawl(var5, var9);
                           break;
                        case PLAN_GRID:
                        case PLACE:
                           this.place(var5, var9);
                           break;
                        case PLACE_CATALOGUE_START:
                           if (isCatalogue(var9)) {
                              int var8 = slotWithLore(var9, S.d("g33h/tnQWK64/DPRVHVgnFjw3/wvfmjWQIvxmLz0JsQrGH0pzzHD9IdFx+z5ghQdr/pHmg==", 443398618));
                              if (var8 >= 0) {
                                 this.click(var5, var8, 1);
                              }

                              this.enter(l.Step.PLACE_CATALOGUE);
                           }
                           break;
                        case PLACE_CATALOGUE:
                           this.pick(var5, var9);
                           break;
                        case PLACED:
                           this.placed(var5, var9);
                           break;
                        case VERIFY:
                           this.verify(var5, var9);
                     }
                  }
               }
            }
         }
      }
   }

   private void firstGrid(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.click(var1, (Integer)var3.get(0), 0);
         this.enter(l.Step.CRAWL_START);
      }
   }

   private void crawl(ContainerChest var1, IInventory var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("iDblyNlCZghmOmee6gQ=", -990505470)) >= 0) {
         for (int var3 = 0; var3 < var2.func_70302_i_(); var3++) {
            ItemStack var4 = var2.func_70301_a(var3);
            String var5 = itemId(var4);
            if (!var5.isEmpty()
               && loreContains(var4, S.d("05o9xPXluoarByLKZzMUwELu2lMZpzIlVTwAFE80+vCaNtA/mykGQ3nmIsvJScaztLI2XChvMoVWCi0BEe+Z2eS0ot7+nccu", -1928223142))
               && !this.pages.containsKey(var5)) {
               this.pages.put(var5, this.crawlPage);
            }
         }

         int var6 = slotWithLore(var2, S.d("uWTrUqItlFOYRqI4ipqB4MCdvA7dV1ajml/w/whFFJ+tz7J8/FpEKYKwT/d+b5/9", 1264907777));
         if (var6 >= 0 && this.crawlPage < 20) {
            this.click(var1, var6, 0);
            this.crawlPage++;
            this.enter(l.Step.CRAWL);
         } else {
            this.click(var1, slotNamed(var2, S.d("U32zBVxnV8Ebf99XY9o=", -2066818160)), 0);
            this.enter(l.Step.PLAN_GRID);
         }
      }
   }

   private void place(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() != 21) {
         int var7 = slotNamed(var2, S.d("wN7aofq/VswyqTZZEgA=", 1693723561));
         if (var7 >= 0 && isCatalogue(var2)) {
            this.click(var1, var7, 0);
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.func_70301_a(var6)));
         }

         if (this.target != null || this.plan(var4)) {
            this.position = 0;

            while (this.position < 21 && sameItem((String)var4.get(this.position), this.target.get(this.position))) {
               this.position++;
            }

            if (this.position >= 21) {
               this.nextClickAt = System.currentTimeMillis() + 700L;
               this.enter(l.Step.VERIFY);
            } else if (++this.tries[this.position] > 3) {
               this.fail(
                  S.d("OVlyAXv/wW6EIZ+mSuAIoV/r/Xlfn+qobadT2OHsKF2dzS6xzhC4z67BqrZGamDmjqjadEXEiyyhzO6tlNTHx+kR", 1989237134)
                     + (this.position + 1)
                     + S.d("ixM=", 44742568)
               );
            } else {
               this.pagesTried = 0;
               this.click(var1, (Integer)var3.get(this.position), 0);
               this.enter(l.Step.PLACE_CATALOGUE_START);
            }
         }
      }
   }

   private void verify(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.func_70301_a(var6)));
         }

         for (int var7 = 0; var7 < 21; var7++) {
            if (!sameItem((String)var4.get(var7), this.target.get(var7))) {
               this.enter(l.Step.PLACE);
               this.place(var1, var2);
               return;
            }
         }

         this.finish(var4);
      }
   }

   private void pick(ContainerChest var1, IInventory var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("js2+zH5dfagWqDi0wgg=", 1153220632)) >= 0) {
         String var3 = this.catalogueKey(this.target.get(this.position));

         for (int var4 = 0; var4 < var2.func_70302_i_(); var4++) {
            ItemStack var5 = var2.func_70301_a(var4);
            if (var3.equals(itemId(var5))
               && loreContains(var5, S.d("+cvZx187Kw2vkFG+F+cMvi4/dvoOAKsaev6gwxgMvBb3Fh4gcXzY3/UUGToqobXbsMuRNRiByyFwo39zb4oEg6oUM4rmrqhe", 1934814298))) {
               this.click(var1, var4, 0);
               this.enter(l.Step.PLACED);
               return;
            }
         }

         int var6 = slotWithLore(var2, S.d("0/MFl9L/ZD/QyQpZZwrmpezbQwobwO1WDXLuY0peOWs7dZa7c7EjP7EmxOgFA69b", 246661725));
         if (var6 >= 0 && ++this.pagesTried <= 20) {
            this.click(var1, var6, 0);
            this.enter(l.Step.PLACE_CATALOGUE);
         } else {
            this.fail(
               S.d("31qfD8A9zNdCniNAupgrdPJtsXQ0nFyD7qJUmF8pVwh9gwStyuqtC3fx7Y+JLShv", 1117242915) + this.target.get(this.position) + S.d("XMM=", -519599351)
            );
         }
      }
   }

   private void placed(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.pagesTried = 0;
         this.enter(l.Step.PLACE);
         this.place(var1, var2);
      }
   }

   private String catalogueKey(String var1) {
      if (this.pages.containsKey(var1)) {
         return var1;
      }

      for (String var3 : this.pages.keySet()) {
         if (sameItem(var3, var1)) {
            return var3;
         }
      }

      return "";
   }

   private boolean plan(List<String> var1) {
      String var2 = account();
      l.Record var3 = this.records.get(var2);
      List var5 = null;
      List var4;
      if (this.restoring) {
         var4 = new ArrayList<>(var3.real);
      } else {
         if (var1.contains("") || new HashSet(var1).size() != 21) {
            this.fail(
               S.d(
                  "5AdZ9kQvXPhIMSBtwHdWElMz6KzQU/tXBBkpFunOerR0u13tjEPTE/khMc8zqdGjryfawvE0ZJwvW8IckZNZKYLu5jrl1foaBm5dblwux2dCGh8zc+4HcCLuZqAu1o+Er6nPZWG0w76L4hxeifBDoBr1uczFZyat4Ooa2ubvHpyewrAxtNY=",
                  1349383821
               )
            );
            return false;
         }

         var5 = var3 != null && !var3.pending && var1.equals(var3.server) ? var3.real : var1;
         var4 = this.copying != null ? composed(var5, this.copying) : shuffled(var5);
      }

      for (String var7 : var4) {
         if (this.catalogueKey(var7).isEmpty()) {
            this.fail(
               S.d("3vQniQddj3MxENB7LTqN+B3trIUbtiYseNiB3urcoOiK/oRu", 357356919)
                  + var7
                  + S.d("Vw7edTc9pjXlF1qPCNwnlfRkw556GqLpUqWXXhYIHUUz0a8mElsTUOl0cC9N5w==", 1013206420)
            );
            return false;
         }
      }

      if (var3 == null) {
         var3 = new l.Record();
         this.records.put(var2, var3);
      }

      if (!this.restoring) {
         var3.real = new ArrayList<>(var5);
         var3.server = new ArrayList<>(var4);
      }

      var3.pending = true;
      if (!this.save()) {
         this.fail(
            S.d("vH8GRkyXUjBuOZN4WKHiMMJR/+SdzvZjovRKoedV/dxK8xZdLSZsFvV482LoBfrlzEt8pghNz6qCD9GkPA49yDXbHrLYD7stH4BFkJtx4jlD5pJ7q2gcFDFv7PB3Fgg1", 274396372)
         );
         return false;
      } else {
         this.target = var4;
         this.position = 0;
         this.pagesTried = 0;
         Arrays.fill(this.tries, 0);
         return true;
      }
   }

   private static List<String> composed(List<String> var0, List<String> var1) {
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (int var4 = 0; var4 < 21; var4++) {
         String var5 = var4 < var1.size() ? (String)var1.get(var4) : "";
         String var6 = "";

         for (String var8 : var0) {
            if (!var3.contains(var8) && !var5.isEmpty() && sameItem(var8, var5)) {
               var6 = var8;
               break;
            }
         }

         var2.add(var6);
         if (!var6.isEmpty()) {
            var3.add(var6);
         }
      }

      Iterator var9 = new ArrayList(var0).iterator();

      for (int var10 = 0; var10 < 21; var10++) {
         if (((String)var2.get(var10)).isEmpty()) {
            while (var9.hasNext()) {
               String var11 = (String)var9.next();
               if (var3.add(var11)) {
                  var2.set(var10, var11);
                  break;
               }
            }
         }
      }

      return var2;
   }

   private void finish(List<String> var1) {
      l.Record var2 = this.records.get(account());

      for (int var3 = 0; var3 < 21; var3++) {
         if (!sameItem((String)var1.get(var3), this.target.get(var3))) {
            this.fail(S.d("veI+3pbtqobcQisi4VOK43usqDPwiqRf2cx17OZbwdp8CViW+EDD97O5GiCS/rr3tKH5BkvebIRgqzbn", 2137533443));
            return;
         }
      }

      if (this.restoring) {
         this.records.remove(account());
      } else {
         var2.pending = false;
         var2.server = new ArrayList<>(var1);
      }

      this.save();
      boolean var4 = this.copying != null;
      this.idle();
      Minecraft.func_71410_x().field_71439_g.func_71053_j();
      Conditions.message(
         S.d("A2qL47AWeL51KA==", 782839906),
         this.restoring
            ? S.d("XMX7KDnOzrLptrj36CR58tieihDCevZISoEn+thPv1s/ffU0Cisf5jJFc/Xdyq3brO7aZpKMPsgZaWNcIqneiVQUOU279Q==", -2124686635)
            : (
               var4
                  ? S.d("bYYMQz2Fnvfp5IOYtvevQcNGKwB5kzhCZKV93vbogamoDk8ZWodScnXIA0btkgRFLvw=", -355445684)
                     + this.copyName.getString().trim()
                     + S.d("u5HYcKIqYBG7GPkb9ApO8xN3XQuJA72ols3U+As2z/t43/ktgOv4Kt6/MZvEbNI+kooznruSDh+xSkBT1MxjQowZ3YUkECnu", 865490676)
                  : S.d(
                     "FTnynCtuF3zJsDUpLjrKEyEZDtNgKVxxp8sYL0uvlekEa8Y2az19iE6t2+9HNG19BtUTS7prh38f8QLYvw44fy7CqpLnaiPKsN6YmzGNFNUe6gTBhZXjxtvOr7K4fuaobhovNSkxVH+Z3oygSuc4b5H4j3Jb3w9hKM/ZEtZLfNOZOaPk2t1RVWzfHoOL0xI9CQL3nCFDZL4IphqjT7E=",
                     1314072734
                  )
            )
      );
   }

   private void clickNamed(ContainerChest var1, String var2, l.Step var3) {
      int var4 = slotNamed(var1.func_85151_d(), var2);
      if (var4 >= 0) {
         this.click(var1, var4, 0);
         this.enter(var3);
      }
   }

   private static int slotNamed(IInventory var0, String var1) {
      for (int var2 = 0; var2 < var0.func_70302_i_(); var2++) {
         ItemStack var3 = var0.func_70301_a(var2);
         if (var3 != null && var3.func_82837_s() && var1.equalsIgnoreCase(clean(var3.func_82833_r()))) {
            return var2;
         }
      }

      return -1;
   }

   private void click(ContainerChest var1, int var2, int var3) {
      Minecraft var4 = Minecraft.func_71410_x();
      long var5 = System.currentTimeMillis();
      this.clickedWindow = var1.field_75152_c;
      this.clickedLook = look(var1);
      this.awaiting = true;
      this.awaitUntil = var5 + Math.max(1000L, ping() + 750L);
      this.nextClickAt = var5 + 175L;
      var4.field_71442_b.func_78753_a(var1.field_75152_c, var2, var3, 0, var4.field_71439_g);
   }

   private void enter(l.Step var1) {
      this.step = var1;
      this.deadline = System.currentTimeMillis() + 8000L + ping() * 4L;
   }

   private void fail(String var1) {
      l.Record var2 = this.records.get(account());
      boolean var3 = var2 != null && var2.pending && this.target != null;
      this.idle();
      Minecraft var4 = Minecraft.func_71410_x();
      if (var4.field_71439_g != null) {
         var4.field_71439_g.func_71053_j();
      }

      Conditions.message(
         S.d("Tb/iJzTiHnWe6g==", -1316018740),
         S.d("6AK3vw==", 1691958375)
            + var1
            + (
               var3
                  ? S.d(
                     "rEDGpGrUT0jgZ1mm+zPb+i7BR5mO372WzD2g2YLKA2uxztib1/dPam95ur2ls4QOnHzyNS63QHr78zugXQK5U4ShPajJ0YSekQ3PHBXUbNrlkysCOrtWAxLtYQpv538em8EelInuXX74nmWE8V0hzvqr",
                     -657297782
                  )
                  : ""
            )
      );
   }

   private void idle() {
      this.step = l.Step.IDLE;
      this.awaiting = false;
      this.target = null;
      this.copying = null;
      this.mappedWindow = Integer.MIN_VALUE;
      this.mapping = null;
      this.carried = false;
   }

   public static ItemStack shown(Slot var0, ItemStack var1) {
      l var2 = instance;
      if (var2 != null && var0 != null) {
         int[] var3 = var2.mapping();
         if (var3 == null) {
            if (!var2.judged && var2.shopActive() && (var3 = var2.expected()) != null) {
               int var8 = gridIndex(var0.field_75222_d);
               if (var8 < 0) {
                  return var1;
               }

               ContainerChest var9 = (ContainerChest)Minecraft.func_71410_x().field_71439_g.field_71070_bA;
               return var9.func_85151_d().func_70301_a(gridSlot(var3[var8]));
            } else {
               return var1;
            }
         } else {
            int var4 = gridIndex(var0.field_75222_d);
            if (var4 < 0) {
               return var1;
            } else {
               ContainerChest var5 = (ContainerChest)Minecraft.func_71410_x().field_71439_g.field_71070_bA;
               ItemStack var6 = var5.func_85151_d().func_70301_a(gridSlot(var3[var4]));
               if (var2.carried && var6 != null) {
                  return var6;
               } else {
                  return var2.shownStacks[var4] != null ? var2.shownStacks[var4] : var6;
               }
            }
         }
      } else {
         return var1;
      }
   }

   public static boolean windowClick(int var0, int var1, int var2, int var3) {
      l var4 = instance;
      Minecraft var5 = Minecraft.func_71410_x();
      if (var4 != null
         && !var4.forwarding
         && var5.field_71439_g != null
         && var5.field_71439_g.field_71070_bA != null
         && var5.field_71439_g.field_71070_bA.field_75152_c == var0) {
         int var6 = gridIndex(var1);
         if (var6 >= 0 && var4.shopActive()) {
            int[] var7 = var4.mapping();
            if (var7 == null) {
               return true;
            }

            if (var3 == 6) {
               var3 = 0;
            }

            if (var3 != 0 && var3 != 2 && var3 != 3) {
               return true;
            }

            var4.forwarding = true;

            try {
               var5.field_71442_b.func_78753_a(var0, gridSlot(var7[var6]), var2, var3, var5.field_71439_g);
            } finally {
               var4.forwarding = false;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean shopActive() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean()
         && this.antiQuickBuy.getBoolean()
         && this.step == l.Step.IDLE
         && var1.field_71439_g != null
         && var1.field_71462_r instanceof GuiChest
         && var1.field_71439_g.field_71070_bA instanceof ContainerChest) {
         IInventory var2 = ((ContainerChest)var1.field_71439_g.field_71070_bA).func_85151_d();
         if (var2.func_70302_i_() >= 44 && S.d("iMIEVVXTc0f/lCrbN20m1wZT", 1157048586).equals(clean(var2.func_145748_c_().func_150260_c()))) {
            l.Record var3 = this.records.get(account());
            return var3 != null && !var3.pending && var3.real != null && var3.server != null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int[] mapping() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (!this.shopActive()) {
         return null;
      }

      ContainerChest var2 = (ContainerChest)var1.field_71439_g.field_71070_bA;
      IInventory var3 = var2.func_85151_d();
      l.Record var4 = this.records.get(account());
      long var5 = System.currentTimeMillis();
      if (this.mappedWindow != var2.field_75152_c) {
         boolean var7 = this.mapping != null && var5 - this.shownAt <= 2000L;
         this.mappedWindow = var2.field_75152_c;
         this.carried = var7;
         this.judged = false;
         if (!var7) {
            this.mapping = null;
            Arrays.fill(this.shownStacks, null);
         }
      }

      if (this.mapping != null) {
         this.shownAt = var5;
      }

      String[] var15 = new String[21];
      int var8 = 0;

      for (int var9 = 0; var9 < 21; var9++) {
         var15[var9] = shopId(var3.func_70301_a(gridSlot(var9)));
         if (!var15[var9].isEmpty()) {
            var8++;
         }
      }

      if (var8 * 2 < 21) {
         return this.mapping;
      }

      String var16 = Arrays.toString(var15);
      if (!var16.equals(this.pageLook)) {
         this.pageLook = var16;
         this.pageSince = var5;
      }

      if (var5 - this.pageSince < 100L) {
         return this.mapping;
      }

      int[] var10 = new int[1];
      int[] var11 = match(var15, var4.real, var10);
      int var12 = var10[0];
      this.judged = true;
      if (var12 * 2 < var8) {
         if (this.mapping == null && this.warnedWindow != var2.field_75152_c) {
            this.warnedWindow = var2.field_75152_c;
            Conditions.message(
               S.d("FXY/D8RH8SZa3A==", -500716285),
               S.d(
                  "lI6N9u2/fKPrxDa6Mn95eK3hWlyxqmqNj9T28amqkRzjiShQ1MtfVDJJjEWzOzV6nvGWPAnejmadvkAyvaSMwCTXXu7kVNhtBI+ToGIBhjDwXNBX+S5fqFWZ74VrYPHRn40s9hnPXX4SM4QnwvFQ/0ypfJJUb4k6hfjLGsoJx0aMh6c5ygGyrwAy4kj6WcOA+JrA7LI9V1Q=",
                  -1022381499
               )
            );
         }

         return this.mapping;
      } else {
         this.mapping = var11;
         this.carried = false;
         this.shownAt = var5;

         for (int var13 = 0; var13 < 21; var13++) {
            ItemStack var14 = var3.func_70301_a(gridSlot(var11[var13]));
            this.shownStacks[var13] = var14 == null ? null : var14.func_77946_l();
         }

         return this.mapping;
      }
   }

   private static int[] match(String[] var0, List<String> var1, int[] var2) {
      int[] var3 = new int[21];
      Arrays.fill(var3, -1);
      boolean[] var4 = new boolean[21];
      int var5 = 0;

      for (int var6 = 0; var6 < 2; var6++) {
         for (int var7 = 0; var7 < 21; var7++) {
            if (var3[var7] < 0) {
               String var8 = (String)var1.get(var7);

               for (int var9 = 0; var9 < 21; var9++) {
                  if (!var4[var9] && !var0[var9].isEmpty() && (var6 == 0 ? base(var0[var9]).equals(base(var8)) : sameItem(var0[var9], var8))) {
                     var3[var7] = var9;
                     var4[var9] = true;
                     var5++;
                     break;
                  }
               }
            }
         }
      }

      for (int var10 = 0; var10 < 21; var10++) {
         if (var3[var10] < 0 && !var4[var10]) {
            var3[var10] = var10;
            var4[var10] = true;
         }
      }

      for (int var11 = 0; var11 < 21; var11++) {
         for (int var12 = 0; var3[var11] < 0 && var12 < 21; var12++) {
            if (!var4[var12]) {
               var3[var11] = var12;
               var4[var12] = true;
            }
         }
      }

      var2[0] = var5;
      return var3;
   }

   private int[] expected() {
      l.Record var1 = this.records.get(account());
      if (var1 != null && var1.real != null && var1.server != null && var1.real.size() == 21 && var1.server.size() == 21) {
         if (this.expected == null || this.expectedReal != var1.real || this.expectedServer != var1.server) {
            String[] var2 = new String[21];

            for (int var3 = 0; var3 < 21; var3++) {
               var2[var3] = var1.server.get(var3) == null ? "" : var1.server.get(var3);
            }

            this.expected = match(var2, var1.real, new int[1]);
            this.expectedReal = var1.real;
            this.expectedServer = var1.server;
         }

         return this.expected;
      } else {
         return null;
      }
   }

   private static String shopId(ItemStack var0) {
      String var1 = itemId(var0);
      return var1.isEmpty() && var0 != null && var0.func_82837_s() ? clean(var0.func_82833_r()).toLowerCase(Locale.ROOT).replace(' ', '_') : var1;
   }

   private static int gridIndex(int var0) {
      int var1 = (var0 - 19) / 9;
      int var2 = (var0 - 19) % 9;
      return var0 >= 19 && var1 < 3 && var2 < 7 ? var1 * 7 + var2 : -1;
   }

   private static int gridSlot(int var0) {
      return 19 + var0 / 7 * 9 + var0 % 7;
   }

   private static List<Integer> gridSlots(IInventory var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.func_70302_i_(); var2++) {
         if (loreContains(var0.func_70301_a(var2), S.d("P3PvNoRdV2ojZ+OMwxSH64aiyVqLPv8Y0obbawY3/oYuX6iiOKAPtFyA2AdVedTg", -1218826606))) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private static boolean isCatalogue(IInventory var0) {
      for (int var1 = 0; var1 < var0.func_70302_i_(); var1++) {
         if (loreContains(
            var0.func_70301_a(var1), S.d("poSYxKTA5n4ac410FiWSs2GLHYMy/dQirhkrFYsHFTS1qmC6y2bXOsOqgRwsdYKBcSaKzmrB4KCCUUm1MOdBqmxhTxjiW9U2", 1952842118)
         )) {
            return true;
         }
      }

      return false;
   }

   private static int slotWithLore(IInventory var0, String var1) {
      for (int var2 = 0; var2 < var0.func_70302_i_(); var2++) {
         if (loreContains(var0.func_70301_a(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean loreContains(ItemStack var0, String var1) {
      if (var0 == null) {
         return false;
      }

      try {
         for (String var3 : var0.func_82840_a(Minecraft.func_71410_x().field_71439_g, false)) {
            if (clean(var3).toLowerCase(Locale.ROOT).contains(var1)) {
               return true;
            }
         }
      } catch (Exception var4) {
      }

      return false;
   }

   private static String itemId(ItemStack var0) {
      if (var0 != null && var0.func_77942_o()) {
         NBTTagCompound var1 = var0.func_179543_a(S.d("P1DpYS85xzCPQ9ie19zLv1SSGqk4swJ8rlgTIyHH", -115280265), false);
         return var1 != null && var1.func_150297_b(S.d("jRz1Pj3Tw4AJFGwIlo44v3pOr3PC/sRC", -1278918798), 8)
            ? var1.func_74779_i(S.d("TlVM2D7U7zPPRi++GRkghArdeE65OCo+", 785577584)).trim().toLowerCase(Locale.ROOT)
            : "";
      } else {
         return "";
      }
   }

   private static boolean sameItem(String var0, String var1) {
      String var2 = base(var0);
      String var3 = base(var1);
      return var2.equals(var3) || family(var2).equals(family(var3));
   }

   private static String base(String var0) {
      int var1 = var0.indexOf(S.d("9WBrNA==", -1954935592));
      return var1 >= 0 ? var0.substring(0, var1) : var0;
   }

   private static String family(String var0) {
      for (String var4 : new String[]{
         S.d("eXJkucUJf6UtojVtVu8=", 873761199),
         S.d("/a9SYYrOPBM1woSp", -654678937),
         S.d("zZIO/pj7zRokGQ==", -818404524),
         S.d("Y0DafWY1Ose2SFvGB7A=", -2003939117),
         S.d("V5ahSc5NUWppqA==", 352515856),
         S.d("dEq2C2UhzY95Tte4Fq2d8w==", -805556394),
         S.d("Lz9S/R5kYv2dPKMN6fAqUIHMRYo=", 555243946)
      }) {
         if (var0.startsWith(var4)) {
            String var5 = var0.substring(var4.length());
            return !var5.equals(S.d("ZhVxXM+kHwMpjw==", 1518664885)) && !var5.equals(S.d("xVDqbMwBik8hzQ==", 64323695))
               ? var5
               : S.d("W7MdIF7yvLHTsg==", 863894311);
         }
      }

      return var0;
   }

   private static String look(ContainerChest var0) {
      StringBuilder var1 = new StringBuilder();
      IInventory var2 = var0.func_85151_d();

      for (int var3 = 0; var3 < var2.func_70302_i_(); var3++) {
         ItemStack var4 = var2.func_70301_a(var3);
         var1.append(itemId(var4)).append(var4 != null ? clean(var4.func_82833_r()) : "").append(';');
      }

      return var1.toString();
   }

   private static String clean(String var0) {
      String var1 = EnumChatFormatting.func_110646_a(var0);
      return var1 == null ? "" : var1.trim();
   }

   private static long ping() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71439_g != null && var0.func_147114_u() != null) {
         NetworkPlayerInfo var1 = var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
         return var1 == null ? 0L : Math.max(0L, Math.min(5000L, var1.func_178853_c()));
      } else {
         return 0L;
      }
   }

   private static boolean inBedWarsLobby(Minecraft var0) {
      if (var0.field_71441_e != null && Recovered_8.ownBedAlive() == null) {
         ScoreObjective var1 = var0.field_71441_e.func_96441_U().func_96539_a(1);
         return var1 != null && clean(var1.func_96678_d()).toUpperCase(Locale.ROOT).contains(S.d("g0/cN1LPwKVT9GoqSa+pvg==", 1004106198));
      } else {
         return false;
      }
   }

   private static List<String> shuffled(List<String> var0) {
      ArrayList var1 = new ArrayList(var0);
      SecureRandom var2 = new SecureRandom();

      boolean var3;
      do {
         Collections.shuffle(var1, var2);
         var3 = true;

         for (int var4 = 0; var4 < var1.size(); var4++) {
            if (((String)var1.get(var4)).equals(var0.get(var4))) {
               var3 = false;
               break;
            }
         }
      } while (!var3);

      return var1;
   }

   private static final class Record {
      List<String> real;
      List<String> server;
      boolean pending;

      private Record() {
      }
   }

   private enum Step {
      IDLE,
      SETTINGS,
      BED_WARS_SETTINGS,
      GRID,
      CRAWL_START,
      CRAWL,
      PLAN_GRID,
      PLACE,
      PLACE_CATALOGUE_START,
      PLACE_CATALOGUE,
      PLACED,
      VERIFY;
   }
}
