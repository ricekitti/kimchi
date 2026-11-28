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

public final class Recovered_2r {
   public static final String CAT = S.d("j728OECIhZ26bg==", -852487746);
   private static final String NAME = S.d("+A5vGUVwJDMOKQ==", 1873580903);
   private static final int SLOTS = 21;
   private static final long CLICK_GAP_MS = 175L;
   private static final long SETTLE_MS = 200L;
   private static Recovered_2r instance;
   private final Property enabled;
   private final Property antiQuickBuy;
   private final Property antiPing;
   private final Property pingBoost;
   private final File file;
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private Map<String, Recovered_2r.Record> records = new HashMap<>();
   private static final int TRIES = 3;
   private static final long VERIFY_MS = 700L;
   private final int[] tries = new int[21];
   private Recovered_2r.Step step = Recovered_2r.Step.IDLE;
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

   public Recovered_2r(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("naRcGzatNceA6A==", -1330192566),
         S.d("65G3Bh3rxk1LfPUfvRw=", 1375924787),
         false,
         S.d(
            "FhiDLwBoOiiu4jdzdbjQWoZNqFd7LQMqHyUJYFMCeO4uM1rN5MDvaYHZy0ZFjrTE3R/gKWITUnNuxrVS9LXocPbcgkKhhV3A7nJhzAoDnFEgJjO/4mDK1rLLGQECPTTsZSLEZelv",
            -706386776
         )
      );
      this.antiQuickBuy = var1.get(
         S.d("6ZcQw8GWnxktYA==", -1215203470),
         S.d("5vEQetIlNGV5dE9UwBdDVWuOorQJJI1QeUt9ulUIYkNesyrqJSwTL6sNOzlvqw==", 39530683),
         true,
         S.d(
            "bi/tEstgMDMVoNbKXdSyYWIBP/VYg5y5hRXJmti96b3VaPfUm3rCkfq0NcPPpxoVuaDKNvzc889I6+L7p5i7APb8YLVrShF6A1FuUfFCv5XfPKypwrek0kxC9YJ6OLsRB9QvqZkH82Xmha1s7EgRknPCSoPpC3qU1eHuPtpHruuyKzoGtW14V1OR20wzwMp/48OINFi5w3vUMJexUbvSUFm8d9/uNjf6",
            861062889
         )
      );
      this.antiPing = var1.get(
         S.d("qgx8Vmpj/JNJtQ==", -675404621),
         S.d("evB+/QO2ki9LqyJPX2Mkdkt+4DDxnQagqrUsDagE7T+vBsIj", 32677245),
         false,
         S.d(
            "cK6APq4FPveQLAcL/OTjjYOSQggohJnhededUflyICWD8OKbGM0r+8RKqQymkJwe0BBh9DoP2T0FVELE9zqKy15OHKnDU3BixB7/DQmshSP+2Vri8/KAwvSLmWfKoAWxiuVSnn/9LO72/5h5HlxFyVSjD7LWzQrOpNXc6I0lVv/DsC9l",
            1131966285
         )
      );
      this.pingBoost = var1.get(
         S.d("j6r5Z4N1Zvl8zQ==", -884174356),
         S.d("iKwjdniyMnRPWPghnYPRChMPk2E=", 123803004),
         100,
         S.d("hz8d3hxcuADFuoqgb8Z2CvZodqfNP99V5l3xMi4t7y6ZbYAV6y5AgtfofjTrSFzRaEE0wpSjP/M=", -161312493),
         50,
         1000
      );
      this.copyName = var1.get(
         S.d("CiukKDFonjPfJg==", 248411793),
         S.d("skFgNFelSR8JhCNBeugdqoo42fC1kQ==", -289633916),
         "",
         S.d(
            "ReCW51IVp8Zw3E6YNmk25sScMJCVwN+BH/6pOkIGDMq30VrcIaeTeksEwQzmNWHQi8aGn25tIqaVpsoDoo+1YCykkaC1eZR9YyC+TFVJcae20BmCZ7VGDQJXXG85xxJYaxKZRnb1lyiRQReH",
            1716802976
         )
      );
      InboundPackets.filter(new InboundPackets.Filter() {
         @Override
         public boolean drop(Packet<?> var1) {
            return Recovered_2s.inbound(var1);
         }
      });
      this.file = new File(new File(Minecraft.getMinecraft().mcDataDir, S.d("YYBp0kv6FYtc/A==", 228971270)), S.d("f6+OSFB4p+YCtR2Ne3ntlahB/ho=", 91188728));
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
         Minecraft var2 = Minecraft.getMinecraft();
         boolean var3 = this.enabled.getBoolean() && this.antiPing.getBoolean() && var2.getNetHandler() != null && Recovered_2s.inLobby(var2);
         Recovered_2s.set(var3, this.pingBoost.getInt(100));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      Recovered_2s.clear();
   }

   private void load() {
      if (this.file.exists()) {
         try (FileReader var1 = new FileReader(this.file)) {
            Type var3 = (new TypeToken<Map<String, Recovered_2r.Record>>() {}).getType();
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
      Minecraft var0 = Minecraft.getMinecraft();
      return var0.thePlayer != null
         ? var0.thePlayer.getUniqueID().toString()
         : (var0.getSession().getProfile().getId() != null ? var0.getSession().getProfile().getId().toString() : "");
   }

   public void setUp() {
      this.copying = null;
      this.begin(false);
   }

   public void setUpAsCopy() {
      if (this.copied == null) {
         Conditions.message(
            S.d("K27L6dRF0ElZ0g==", 965952934),
            S.d("plN5bI7U80xtuVWLt+SAvGF+qYXREI/yEmpXskAlFMfmTxai0Zss5A0Xh+W8mMktU+2AGI0wFdQFZ4rrrHuB+5ikT91avQ==", -1217524006)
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
      if (!var1.matches(S.d("ujhqKPx3gK40dj7K9voiUGYuj5EQ3Qi0dHTI+HXAvSAHKEvj", -1258959477))) {
         Conditions.message(
            S.d("+ZSlnzgTyf5d5g==", -1559676194),
            S.d("YMYQT4xI9uZ8iQYfOAglb2HrCndNWCoUef3FkJUddWQPjA3lR15Akgx4kTD4jiIKAfUcnTdUzR1E4EqgJwG0fukkay4zvfTPVPMr9mYwOU95x73xvL2pv3QZqO8=", 38462379)
         );
      } else if (var2 != null && !var2.trim().isEmpty()) {
         Conditions.message(
            S.d("gwOUd1e4iWwLrA==", 214273737),
            S.d("/nI0ckS99zBTxcy9+18ZD4weFQAKMQ==", -624021181) + var1 + S.d("lySskisuR5nfCh3d9gC7+7x2roqt8C1xe91JWCP6", 1347807013)
         );
         new Thread(
               new Runnable() {
                  @Override
                  public void run() {
                     final List var1x = Recovered_2t.fetch(var1, var2.trim());
                     Minecraft.getMinecraft()
                        .addScheduledTask(
                           new Runnable() {
                              @Override
                              public void run() {
                                 if (var1x == null) {
                                    Conditions.message(
                                       S.d("uK2FHn0rRAj15g==", 1669718350),
                                       S.d("ShqAl+z5L6wwUmMC4PU/SYMpzonXALTYhzcBi4bXqUI=", 19360789)
                                          + var1
                                          + S.d(
                                             "oW6FzPD17qI95h82f0AcVmZT3kigvhtNv+j2xoFVQ6cW3VJuOKDobWSKldgmSMCvM03Sjgs7ndFQUCvXXzc+KSYp8cJe/D7daVpXCCDhVCNFwchSfUm7sVQt3ttWndQfzx6VOd6hovEYQhrk5RBrK/9z4QGuSDF5XV9b3Fu5TrQ7QJlaTAjV0JxZ",
                                             -550123963
                                          )
                                    );
                                 } else {
                                    Recovered_2r.this.copied = var1x;
                                    StringBuilder var1xx = new StringBuilder();

                                    for (int var2x = 0; var2x < var1x.size(); var2x++) {
                                       var1xx.append(var2x == 0 ? "" : S.d("9dKhkJ5qyKE=", -1304166346))
                                          .append(
                                             ((String)var1x.get(var2x)).isEmpty()
                                                ? S.d("jB65pTT7", 580095365)
                                                : S.d("+3rIqQ==", -157954200) + (String)var1x.get(var2x)
                                          );
                                    }

                                    Conditions.message(
                                       S.d("w5HV+GWJILfE6g==", -864771617),
                                       S.d("3CpJkw==", -1839109002)
                                          + var1
                                          + S.d("2memyEN4ZLknRNKk730/CgE1dysb3wkNDtfz9w==", -818489094)
                                          + var1xx
                                          + S.d(
                                             "moNPCg3GO5I03/tvB2+XYqXYrBT2h/EcwcQ51dNEYKyTGrrZNAP5qJsuQndPZtAmzJ8lVigLDbCJUQBtRAOvFU4+0ghMMHSMzhfZzug5U8C2R7zRt7kW9Yxsg5LNwR34t2qMCA==",
                                             1091641075
                                          )
                                    );
                                 }
                              }
                           }
                        );
                  }
               },
               S.d("7YxDk0SUkUoHBzVj7AE/LofPrTnMMGnokjf84fAYv3Bf6kKFiqq03oLvwpYs3A==", 1774955069)
            )
            .start();
      } else {
         Conditions.message(
            S.d("coW/FqM7YiPajA==", 15229349),
            S.d(
               "6UAfYgZsMgXYFPkR3dK1Dh+UlC5noisyQUMg1mKZv9PKnB4kUON/Ja2PRxLfIVWeo0aTGXCxJbFq10kwt/9NCZuQ4tpgcmFdLNJI8OPQVG1eDCZBRJ0ioymdPS1LdcnzTkTM2UBPuENV3w==",
               157384973
            )
         );
      }
   }

   private void begin(boolean var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.step != Recovered_2r.Step.IDLE) {
         Conditions.message(S.d("FRtGv3kd4f2hiw==", 52827633), S.d("p2Sp5pZzk8o87+7cz9bJT9x+e0LJqn5XqLvyFoG17opeBGqFN+tdZ1D7teh6S7Qx", -1229778264));
      } else if (var2.thePlayer != null && inBedWarsLobby(var2)) {
         Recovered_2r.Record var3 = this.records.get(account());
         if (!var1 || var3 != null && var3.real != null) {
            this.restoring = var1;
            this.target = null;
            this.pages.clear();
            var2.displayGuiScreen(null);
            var2.thePlayer.sendChatMessage(S.d("yyf6VkOj36yEA3hvSLBQ/vnJ", 643158310));
            this.enter(Recovered_2r.Step.SETTINGS);
            Conditions.message(
               S.d("OShvKvQ7vH6GsQ==", -355462370),
               S.d("sGgWUw==", -507073247)
                  + (
                     var1
                        ? S.d("AQmcAxXvndKxK96tYMrf1txz2WmWIEFINdYM8LQphCY0IM1dsQu2xVx6Aygy4xmP1wPz+YNS", 831288953)
                        : S.d("/xrz/gE7eaQ8mYwFLYdtkNl7axuRE6oekt1C1Ql6Is8gKapdv67Ar2ulin1YJlZAKCw6WO3u1x4UT7H9Xw8WzyOvRnTPTi71", 781130672)
                  )
            );
         } else {
            Conditions.message(
               S.d("mBC8cOBjm28fJQ==", 26642947),
               S.d(
                  "SycLjG6Fvy4Le0A6r4dGAeSaaR5ChDeFbK1KwTEpYBQIDSDM0jqw8MtEA00tqgi6UCcqkWO2aQ0FjQsDc1X2ceRDIuS61HYH5moeZXQuavd8ZW2nuVj/CRKRhxy1ZRIVudjEEMoRiuyCdaF9Yksm64PrD3AoynWoeWs=",
                  -570910698
               )
            );
         }
      } else {
         Conditions.message(
            S.d("lpmtOhGTv9PJSQ==", -918426297), S.d("tpQH/2h9DJTvf9vjykZ2xnaKIxRIn15XC101o5MOCF55EGwwEyOp5OhvxLN595nr00i/47SvkaJz7dAbQvg=", 1348253037)
         );
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != Recovered_2r.Step.IDLE) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer == null) {
            this.fail(S.d("tUpcc3SeG3VM2tqclpFKzkLYdZN6SPydxrk=", 1063895511));
         } else {
            long var3 = System.currentTimeMillis();
            if (var3 > this.deadline) {
               this.fail(S.d("GfQ2EZ2+PyIett5tjn4gC3jnOqBVdR0zylnUQh/4Eug8i+f0eesEjpE77RLeJppoDa0hPq280zJU9wPMOgG/zT50", 427454765));
            } else {
               ContainerChest var5 = var2.currentScreen instanceof GuiChest && var2.thePlayer.openContainer instanceof ContainerChest
                  ? (ContainerChest)var2.thePlayer.openContainer
                  : null;
               if (var5 != null) {
                  String var6 = look(var5);
                  if (!var6.equals(this.lastLook)) {
                     this.lastLook = var6;
                     this.lastChangeAt = var3;
                  }

                  if (this.awaiting) {
                     boolean var7 = var5.windowId != this.clickedWindow || !var6.equals(this.clickedLook);
                     if (!var7 && var3 < this.awaitUntil) {
                        return;
                     }

                     this.awaiting = false;
                  }

                  if (var3 - this.lastChangeAt >= 200L && var3 >= this.nextClickAt) {
                     IInventory var9 = var5.getLowerChestInventory();
                     switch (this.step) {
                        case SETTINGS:
                           this.clickNamed(var5, S.d("4hpRM1Tr9/UqtQL7NEbzVzKSDYQBBJBMPxH6LaWCdtYgcQ==", -1427974296), Recovered_2r.Step.BED_WARS_SETTINGS);
                           break;
                        case BED_WARS_SETTINGS:
                           this.clickNamed(var5, S.d("acBJnYIliKxj77MUo/HhIuq6EYpquYpX1lpqxg==", -1163377527), Recovered_2r.Step.GRID);
                           break;
                        case GRID:
                           this.firstGrid(var5, var9);
                           break;
                        case CRAWL_START:
                           if (isCatalogue(var9)) {
                              this.crawlPage = 0;
                              int var10 = slotWithLore(var9, S.d("PCVRGYbMgI2ASzGhH4ghpouJurk6HSAD9Ib6/oEGa8xFkY1G4K15Z1U1RndcS7knbTzPMw==", -69590729));
                              if (var10 >= 0) {
                                 this.click(var5, var10, 1);
                              }

                              this.enter(Recovered_2r.Step.CRAWL);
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
                              int var8 = slotWithLore(var9, S.d("o7y9eSsTOqhyAZpV0Y/uvM4ZLJDFubuuKpRBHV9ecB7DcYlXeJafQuIslwzYwoLcabp5qg==", 1872678727));
                              if (var8 >= 0) {
                                 this.click(var5, var8, 1);
                              }

                              this.enter(Recovered_2r.Step.PLACE_CATALOGUE);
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
         this.enter(Recovered_2r.Step.CRAWL_START);
      }
   }

   private void crawl(ContainerChest var1, IInventory var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("mwzIhrkv+MgybG40Ggk=", 1428599890)) >= 0) {
         for (int var3 = 0; var3 < var2.getSizeInventory(); var3++) {
            ItemStack var4 = var2.getStackInSlot(var3);
            String var5 = itemId(var4);
            if (!var5.isEmpty()
               && loreContains(var4, S.d("QZP0mIfm+/uXos3XGP4CWF7SauhCUJaxyVXlbBV8GD9YgJu0/3VSnqQZ3Djl4fTbdgXosOSAUNh4YmHpwz9LBIpcfGE1MAL3", 1821392687))
               && !this.pages.containsKey(var5)) {
               this.pages.put(var5, this.crawlPage);
            }
         }

         int var6 = slotWithLore(var2, S.d("y+FASih3e8pWI8s1YcFAXstH6lVJpPfaL6F/ZrdUwIlv01LjLo78KZnJAV6AmpWm", 1361273421));
         if (var6 >= 0 && this.crawlPage < 20) {
            this.click(var1, var6, 0);
            this.crawlPage++;
            this.enter(Recovered_2r.Step.CRAWL);
         } else {
            this.click(var1, slotNamed(var2, S.d("wQrKqmYan385YcNuQp8=", 626398099)), 0);
            this.enter(Recovered_2r.Step.PLAN_GRID);
         }
      }
   }

   private void place(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() != 21) {
         int var7 = slotNamed(var2, S.d("r4T1l8c9UsmIliPquas=", -1539821322));
         if (var7 >= 0 && isCatalogue(var2)) {
            this.click(var1, var7, 0);
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.getStackInSlot(var6)));
         }

         if (this.target != null || this.plan(var4)) {
            this.position = 0;

            while (this.position < 21 && sameItem((String)var4.get(this.position), this.target.get(this.position))) {
               this.position++;
            }

            if (this.position >= 21) {
               this.nextClickAt = System.currentTimeMillis() + 700L;
               this.enter(Recovered_2r.Step.VERIFY);
            } else if (++this.tries[this.position] > 3) {
               this.fail(
                  S.d("bD+HgBhaUW38ApjuzPG1pi06cRAKkSQSZlPgnDYZhHkrCWiCQZWIppCygVb0s63MnErSvNb5Py8X7uusRS4uV1RP", 971716190)
                     + (this.position + 1)
                     + S.d("OME=", 217393447)
               );
            } else {
               this.pagesTried = 0;
               this.click(var1, (Integer)var3.get(this.position), 0);
               this.enter(Recovered_2r.Step.PLACE_CATALOGUE_START);
            }
         }
      }
   }

   private void verify(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.getStackInSlot(var6)));
         }

         for (int var7 = 0; var7 < 21; var7++) {
            if (!sameItem((String)var4.get(var7), this.target.get(var7))) {
               this.enter(Recovered_2r.Step.PLACE);
               this.place(var1, var2);
               return;
            }
         }

         this.finish(var4);
      }
   }

   private void pick(ContainerChest var1, IInventory var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("JqItW3Y5CKrBouc9G30=", 1637261631)) >= 0) {
         String var3 = this.catalogueKey(this.target.get(this.position));

         for (int var4 = 0; var4 < var2.getSizeInventory(); var4++) {
            ItemStack var5 = var2.getStackInSlot(var4);
            if (var3.equals(itemId(var5))
               && loreContains(var5, S.d("w3dm0NfxSubC6M0EXoncNYpPmW6WnJt51NlarZsXYe4ni2RWcKDcPHdh1C5rKvtyzcX5Zo+JUTeo3cdEd32ADFGVCwvxbWZL", 387033368))) {
               this.click(var1, var4, 0);
               this.enter(Recovered_2r.Step.PLACED);
               return;
            }
         }

         int var6 = slotWithLore(var2, S.d("+P2cIqIfBebWD8Gq7G/2ybs/uu7YopJFMGtxOqIEeYpPL0wXiHrWzQcvTI82u1LG", 358160821));
         if (var6 >= 0 && ++this.pagesTried <= 20) {
            this.click(var1, var6, 0);
            this.enter(Recovered_2r.Step.PLACE_CATALOGUE);
         } else {
            this.fail(
               S.d("Qy26AFv0athhZTagiPLvNWGel0auEUzu9fwcuAxYST3A3WVInMHQHeB3QdIWSmnf", -618122328) + this.target.get(this.position) + S.d("ppQ=", -836537660)
            );
         }
      }
   }

   private void placed(ContainerChest var1, IInventory var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.pagesTried = 0;
         this.enter(Recovered_2r.Step.PLACE);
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
      Recovered_2r.Record var3 = this.records.get(var2);
      List var5 = null;
      List var4;
      if (this.restoring) {
         var4 = new ArrayList<>(var3.real);
      } else {
         if (var1.contains("") || new HashSet(var1).size() != 21) {
            this.fail(
               S.d(
                  "qKxZ+R9Tfy76Gy0Pre8J9tBsIszhogeRevhWx/BXr+V4xD0D58Xl0IyuG5BM168UAJzjkljgVfOy3Fzwo64qc7ZPeUITLkrPg8ity8hjL0M6m7NwLyiaZt88+UO8bOteelsdEoDYzEpaKigwFiGmV0q1k/pFLq3Hz9AYS/eM/0osZmD5tI4=",
                  -2021431951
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
               S.d("eGxjPrmYszuUluLk0T0F0oBXSG4T8RKTSDvwcv7ERT17JBfC", -286989928)
                  + var7
                  + S.d("Bo4r/j8vLxKXqALGCU7DdB1eTyJe6tG6sVh4lJ4uYlUwPHqD/FqIPY55hkEFQg==", -1169352290)
            );
            return false;
         }
      }

      if (var3 == null) {
         var3 = new Recovered_2r.Record();
         this.records.put(var2, var3);
      }

      if (!this.restoring) {
         var3.real = new ArrayList<>(var5);
         var3.server = new ArrayList<>(var4);
      }

      var3.pending = true;
      if (!this.save()) {
         this.fail(
            S.d("c+ro5Kmntg46U21CZ+yqsN9B4y1Or4z9/0urje8d4l8QmclW2FqjlSAQPsr0uqr6sQRUQc7Sk+gY8K7eHJl5nw/A+S9q8ES6ycOF/cdN2yFQ7OjnaK2YqaFX829//Ieu", -480912789)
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
      Recovered_2r.Record var2 = this.records.get(account());

      for (int var3 = 0; var3 < 21; var3++) {
         if (!sameItem((String)var1.get(var3), this.target.get(var3))) {
            this.fail(S.d("EcyOn6kUxSVg9QFQ1x+C93IkQesZ3F5PX2J6+17K9r0INrk+orwIcIQMOB5WiGdJoRQx3aUFZXUJZGmp", -1547621402));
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
      Minecraft.getMinecraft().thePlayer.closeScreen();
      Conditions.message(
         S.d("zOboqb15UK24RA==", -1396069032),
         this.restoring
            ? S.d("C4aha36DMO9pWHNGbApr2bkyjaC2hBKFEHCwP7UqJ5zydrzkM5Vupchcn5LOX6dGlaBBctdhNmopxdashHLhdgbdJgRyYA==", 31357460)
            : (
               var4
                  ? S.d("R6BoR2rCkI31OEE7ltM1pnEDGoh136zRiUU+ukV+ha3TEduHE9wRz/b5X4QyrfAKTLs=", 1101285138)
                     + this.copyName.getString().trim()
                     + S.d("ttJkx4F3/zG4wUgXI7nCum28HjPVCTu6VWA3+dFo3cwtmdrQq0fwT1iLAw2tjsfVhs784kljsYTsDQXbMbvJeoY6UwJ3LGfn", 2117869309)
                  : S.d(
                     "/4BTz6oI94B32WBcJ/EEJh7Rrfk5WTOxX3zT7iScL68N75v0GbxebKslu3lCsH5iFc/A6Ci1R2aleqyer41jk50QxPQPzutTo35KQ4aQS0XqG/FDX2GinI3HcfIGY9y0/O2p2SMhEdIj/D7rct3YvbvfrgqeaBs3CIQVbi4rGnikb7AUGUKFXK4TytisP1cvSKHuf0zWeeEJApIcLdQ=",
                     -1058463855
                  )
            )
      );
   }

   private void clickNamed(ContainerChest var1, String var2, Recovered_2r.Step var3) {
      int var4 = slotNamed(var1.getLowerChestInventory(), var2);
      if (var4 >= 0) {
         this.click(var1, var4, 0);
         this.enter(var3);
      }
   }

   private static int slotNamed(IInventory var0, String var1) {
      for (int var2 = 0; var2 < var0.getSizeInventory(); var2++) {
         ItemStack var3 = var0.getStackInSlot(var2);
         if (var3 != null && var3.hasDisplayName() && var1.equalsIgnoreCase(clean(var3.getDisplayName()))) {
            return var2;
         }
      }

      return -1;
   }

   private void click(ContainerChest var1, int var2, int var3) {
      Minecraft var4 = Minecraft.getMinecraft();
      long var5 = System.currentTimeMillis();
      this.clickedWindow = var1.windowId;
      this.clickedLook = look(var1);
      this.awaiting = true;
      this.awaitUntil = var5 + Math.max(1000L, ping() + 750L);
      this.nextClickAt = var5 + 175L;
      var4.playerController.windowClick(var1.windowId, var2, var3, 0, var4.thePlayer);
   }

   private void enter(Recovered_2r.Step var1) {
      this.step = var1;
      this.deadline = System.currentTimeMillis() + 8000L + ping() * 4L;
   }

   private void fail(String var1) {
      Recovered_2r.Record var2 = this.records.get(account());
      boolean var3 = var2 != null && var2.pending && this.target != null;
      this.idle();
      Minecraft var4 = Minecraft.getMinecraft();
      if (var4.thePlayer != null) {
         var4.thePlayer.closeScreen();
      }

      Conditions.message(
         S.d("XLgBRVw8NBUoeA==", 1087908323),
         S.d("ansB1Q==", -1807085265)
            + var1
            + (
               var3
                  ? S.d(
                     "72tXs4UDyN/xw8qqGhUzOAE72KVFhf6/3O84LhtiGeWzDyqiAOdMr9g6JWvN/BvtKyDX0yKk9RSXy8dXKV1QuMLlZcfWA5MIym7YQdDaC3stqfxAsvN6XzIqTiw5sDih5ra9JEPnJizRWoPCS/0mJfv/",
                     1224122508
                  )
                  : ""
            )
      );
   }

   private void idle() {
      this.step = Recovered_2r.Step.IDLE;
      this.awaiting = false;
      this.target = null;
      this.copying = null;
      this.mappedWindow = Integer.MIN_VALUE;
      this.mapping = null;
      this.carried = false;
   }

   public static ItemStack shown(Slot var0, ItemStack var1) {
      Recovered_2r var2 = instance;
      if (var2 != null && var0 != null) {
         int[] var3 = var2.mapping();
         if (var3 == null) {
            if (!var2.judged && var2.shopActive() && (var3 = var2.expected()) != null) {
               int var8 = gridIndex(var0.slotNumber);
               if (var8 < 0) {
                  return var1;
               }

               ContainerChest var9 = (ContainerChest)Minecraft.getMinecraft().thePlayer.openContainer;
               return var9.getLowerChestInventory().getStackInSlot(gridSlot(var3[var8]));
            } else {
               return var1;
            }
         } else {
            int var4 = gridIndex(var0.slotNumber);
            if (var4 < 0) {
               return var1;
            } else {
               ContainerChest var5 = (ContainerChest)Minecraft.getMinecraft().thePlayer.openContainer;
               ItemStack var6 = var5.getLowerChestInventory().getStackInSlot(gridSlot(var3[var4]));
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
      Recovered_2r var4 = instance;
      Minecraft var5 = Minecraft.getMinecraft();
      if (var4 != null && !var4.forwarding && var5.thePlayer != null && var5.thePlayer.openContainer != null && var5.thePlayer.openContainer.windowId == var0) {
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
               var5.playerController.windowClick(var0, gridSlot(var7[var6]), var2, var3, var5.thePlayer);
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
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean()
         && this.antiQuickBuy.getBoolean()
         && this.step == Recovered_2r.Step.IDLE
         && var1.thePlayer != null
         && var1.currentScreen instanceof GuiChest
         && var1.thePlayer.openContainer instanceof ContainerChest) {
         IInventory var2 = ((ContainerChest)var1.thePlayer.openContainer).getLowerChestInventory();
         if (var2.getSizeInventory() >= 44 && S.d("wQzCJBKZQlh9QC/Dc0upVEPj", 1595972819).equals(clean(var2.getDisplayName().getUnformattedText()))) {
            Recovered_2r.Record var3 = this.records.get(account());
            return var3 != null && !var3.pending && var3.real != null && var3.server != null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int[] mapping() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (!this.shopActive()) {
         return null;
      }

      ContainerChest var2 = (ContainerChest)var1.thePlayer.openContainer;
      IInventory var3 = var2.getLowerChestInventory();
      Recovered_2r.Record var4 = this.records.get(account());
      long var5 = System.currentTimeMillis();
      if (this.mappedWindow != var2.windowId) {
         boolean var7 = this.mapping != null && var5 - this.shownAt <= 2000L;
         this.mappedWindow = var2.windowId;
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
         var15[var9] = shopId(var3.getStackInSlot(gridSlot(var9)));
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
         if (this.mapping == null && this.warnedWindow != var2.windowId) {
            this.warnedWindow = var2.windowId;
            Conditions.message(
               S.d("Oj+JsXJzqoFvJw==", -310757489),
               S.d(
                  "6FHrd9a1EXV3Zo5zdbyw/2KNRmfA63nfipxb2S2q3IvcK8xWqrKgPEMvSdEpGBGDsvWcIiR6fvnSvHhPjv7kohU+2rnEeZ9N236QgYW1qDnwVuZdY/FlLNn3azwOQUjr90GU4tHK4RcHETMBPxgniZlQes/DdGfj49K3bA9Qy1+ImnsF60HQ8Es6Z9ZyOVR+ufznlZ0f1io=",
                  -63925227
               )
            );
         }

         return this.mapping;
      } else {
         this.mapping = var11;
         this.carried = false;
         this.shownAt = var5;

         for (int var13 = 0; var13 < 21; var13++) {
            ItemStack var14 = var3.getStackInSlot(gridSlot(var11[var13]));
            this.shownStacks[var13] = var14 == null ? null : var14.copy();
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
      Recovered_2r.Record var1 = this.records.get(account());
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
      return var1.isEmpty() && var0 != null && var0.hasDisplayName() ? clean(var0.getDisplayName()).toLowerCase(Locale.ROOT).replace(' ', '_') : var1;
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

      for (int var2 = 0; var2 < var0.getSizeInventory(); var2++) {
         if (loreContains(var0.getStackInSlot(var2), S.d("iNrogNHZJG3l3i4sc0yl2+3iXUxrggUj76llrHWAv1dlVhM628ffKRwiDKE78Rrz", -1977144398))) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private static boolean isCatalogue(IInventory var0) {
      for (int var1 = 0; var1 < var0.getSizeInventory(); var1++) {
         if (loreContains(
            var0.getStackInSlot(var1), S.d("ofjuAmUTty/ggAVcmmpWU2IonakbLIgCuKmgPd9UhxqtDSkIOOLam1xrEYa5+HAWZyqWDtqhiUjuWM0dY62vZNLTBQNxI4NX", -1151250300)
         )) {
            return true;
         }
      }

      return false;
   }

   private static int slotWithLore(IInventory var0, String var1) {
      for (int var2 = 0; var2 < var0.getSizeInventory(); var2++) {
         if (loreContains(var0.getStackInSlot(var2), var1)) {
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
         for (String var3 : var0.getTooltip(Minecraft.getMinecraft().thePlayer, false)) {
            if (clean(var3).toLowerCase(Locale.ROOT).contains(var1)) {
               return true;
            }
         }
      } catch (Exception var4) {
      }

      return false;
   }

   private static String itemId(ItemStack var0) {
      if (var0 != null && var0.hasTagCompound()) {
         NBTTagCompound var1 = var0.getSubCompound(S.d("9CplevTzFULO8WcupQNHyjjecZSH4OFYS9juf4Mx", -1541941169), false);
         return var1 != null && var1.hasKey(S.d("Xqhr29E15bObWugyU74RyvwQ2moSS7NC", -1652942986), 8)
            ? var1.getString(S.d("WP9L2PBhrPkIF93BNjK0abUp8+pNy+Ap", -338011637)).trim().toLowerCase(Locale.ROOT)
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
      int var1 = var0.indexOf(S.d("2i7R2g==", -431416316));
      return var1 >= 0 ? var0.substring(0, var1) : var0;
   }

   private static String family(String var0) {
      for (String var4 : new String[]{
         S.d("/eNomgXtY/OZMWEV3Mk=", 675254893),
         S.d("HrngKGT9PQHdhbOu", 286477608),
         S.d("CIv7QdVVQl20kg==", 915638302),
         S.d("s9DrY/1Y990+5ywza/I=", 171496466),
         S.d("oxtmlDLmzlVeYA==", -1299498800),
         S.d("rjE846ovQdYdksu8gc0mIw==", -1497864405),
         S.d("D7UR3oRJuFc7E0a/aq8dOb2SYco=", -1024537318)
      }) {
         if (var0.startsWith(var4)) {
            String var5 = var0.substring(var4.length());
            return !var5.equals(S.d("EW04OjH5P6DWFQ==", -1010405267)) && !var5.equals(S.d("G15ZvRRZhNbIEA==", 1396411351))
               ? var5
               : S.d("k0krOcI4ApnS6A==", 1327958507);
         }
      }

      return var0;
   }

   private static String look(ContainerChest var0) {
      StringBuilder var1 = new StringBuilder();
      IInventory var2 = var0.getLowerChestInventory();

      for (int var3 = 0; var3 < var2.getSizeInventory(); var3++) {
         ItemStack var4 = var2.getStackInSlot(var3);
         var1.append(itemId(var4)).append(var4 != null ? clean(var4.getDisplayName()) : "").append(';');
      }

      return var1.toString();
   }

   private static String clean(String var0) {
      String var1 = EnumChatFormatting.getTextWithoutFormattingCodes(var0);
      return var1 == null ? "" : var1.trim();
   }

   private static long ping() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.thePlayer != null && var0.getNetHandler() != null) {
         NetworkPlayerInfo var1 = var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
         return var1 == null ? 0L : Math.max(0L, Math.min(5000L, var1.getResponseTime()));
      } else {
         return 0L;
      }
   }

   private static boolean inBedWarsLobby(Minecraft var0) {
      if (var0.theWorld != null && Recovered_9.ownBedAlive() == null) {
         ScoreObjective var1 = var0.theWorld.getScoreboard().getObjectiveInDisplaySlot(1);
         return var1 != null && clean(var1.getDisplayName()).toUpperCase(Locale.ROOT).contains(S.d("IHZ9nYgKqQ1CPStHljZeWw==", 1597913538));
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
