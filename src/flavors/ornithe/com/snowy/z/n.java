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
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_74087615;
import net.minecraft.unmapped.C_80147496;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97147141;

public final class n {
   public static final String CAT = S.d("WpXyv3Si8lHsrA==", -1961862743);
   private static final String NAME = S.d("fz5vrOtVYktIpw==", -1668830511);
   private static final int SLOTS = 21;
   private static final long CLICK_GAP_MS = 175L;
   private static final long SETTLE_MS = 200L;
   private static n instance;
   private final Property enabled;
   private final Property antiQuickBuy;
   private final Property antiPing;
   private final Property pingBoost;
   private final File file;
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private Map<String, n.Record> records = new HashMap<>();
   private static final int TRIES = 3;
   private static final long VERIFY_MS = 700L;
   private final int[] tries = new int[21];
   private n.Step step = n.Step.IDLE;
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
   private final C_88708284[] shownStacks = new C_88708284[21];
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

   public n(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("p0CSUxKPSCaJmQ==", -1510704126),
         S.d("ymy3gdT8Mh0KJKOaHzs=", 401801226),
         false,
         S.d(
            "b3GZ6C3vCTfAf7umFJlTLRx7kTBl3IO/8TMDSbWLBTEMKGOvRHGVDJeWP4B8a54qj98vBKd4LLrLTMHM/O1/+7cs1RGI6yvMbnyqIFvnX3cffaYLxOLwQmxGZGlV54V3bqM/NB80",
            1074119977
         )
      );
      this.antiQuickBuy = var1.get(
         S.d("L3OL0HuoV2UGRg==", -1038498012),
         S.d("HMeJ6b6i1F/af/yBbrTVBXvTkJFtKVpTyPxFeQ7+/LHG32l3d9/hSSOYxeDQYA==", -391650400),
         true,
         S.d(
            "VVWSWq8t/gyBO54eXUlThzT2+aBoN02ok/rt2Z22r3XbCNiWMM6vttusg/1WP+q2jvZp4p6QSxSFb9AjeHBABwfF3oAeoHrqn8YTx+qWTSY9arJfd9do32QwhqEAv0Kd50PD+XLQ48fsw507kuRS6TYKE0ACmNNigIPjPGFFeQtlXjlrNSI98t33AXyiFY95rQG6YHmAR7+UHbP58wW99iidoYHZ7sHA",
            1892221593
         )
      );
      this.antiPing = var1.get(
         S.d("+LKmDIAePoi57A==", -1370214179),
         S.d("dzeDRm8TmmSeM3SD7RCjLuIQgAYVG9UX+HdQfalX25TlVn7B", 1704259504),
         false,
         S.d(
            "fAmOkQKJMRYgdAuvoFhvEvpJAX7gCytt/7fMDqLgjpUTcEJnSM+8jRpMcaNapYA+OctBwFTeutBGVCu+mbRN79uQTvH1aVGpt8SWq+SqTVYkNPppX/8dHA/Rt9OBb7i/W/1lHQCTWGqIsMwA6e+SWPHzNME6Yfdrg0CPE/o0twlWgKay",
            -1654872268
         )
      );
      this.pingBoost = var1.get(
         S.d("rELMzVMwygW4XA==", 1436776916),
         S.d("BOtEK5KNtOkbDdo+TVcZg58DTCo=", 2091215730),
         100,
         S.d("3c+c78Nrv6WbR5WWs4TEQ79ySIXx+D+4QxBgKv9NEVgOOtjG1UigQhbSy4DfUcL/zCWvW/81TCk=", -1742616078),
         50,
         1000
      );
      this.copyName = var1.get(
         S.d("20OJTrSHaY1RkA==", 1835680338),
         S.d("UvStsHgz3f8Ji6KxgMlW9gd6oy8fRw==", -864956177),
         "",
         S.d(
            "B4K+taUP71Yvd92dGtYElqzq6AC175awtqhqUtWAsnPdvFA1UG/E30VLbYJ7Di/sj64LtAwfJamQaKooreVNlr0b+ePvbn2Msu5U2I0YMyKw3LO6H8Eb4li4yzYPfwUQ3n0+dgkhrCydAKfj",
            -117545571
         )
      );
      InboundPackets.filter(new InboundPackets.Filter() {
         @Override
         public boolean drop(C_03562565<?> var1) {
            return Recovered_4.inbound(var1);
         }
      });
      this.file = new File(new File(Minecraft.m_20213497().f_25803373, S.d("AG40sS8unl57cw==", -2013476507)), S.d("NNvEJzBb+94FrOeCeLP9gK7vBe4=", -472250898));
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
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = this.enabled.getBoolean() && this.antiPing.getBoolean() && var2.m_55181026() != null && Recovered_4.inLobby(var2);
         Recovered_4.set(var3, this.pingBoost.getInt(100));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      Recovered_4.clear();
   }

   private void load() {
      if (this.file.exists()) {
         try (FileReader var1 = new FileReader(this.file)) {
            Type var3 = (new TypeToken<Map<String, n.Record>>() {}).getType();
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
      Minecraft var0 = Minecraft.m_20213497();
      return var0.f_28396371 != null
         ? var0.f_28396371.m_90846921().toString()
         : (var0.m_69521290().m_57854410().getId() != null ? var0.m_69521290().m_57854410().getId().toString() : "");
   }

   public void setUp() {
      this.copying = null;
      this.begin(false);
   }

   public void setUpAsCopy() {
      if (this.copied == null) {
         Conditions.message(
            S.d("Vdh0swy3qJYihg==", 79146244),
            S.d("TLd6/VP0XLko2h4MWqfULwe6JsCw0H5Pj+vfSyvdfasVTrclsWfh3SclZiMJO4910aBX2P3SjXkxrgn5nlmvTMYBgWf81A==", 1528979830)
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
      if (!var1.matches(S.d("JVmF1wRJxFbP/mFuTm+E1dCxgDjJNEfiWGm+6FAQDYs9DdVq", 1065956422))) {
         Conditions.message(
            S.d("0GQbNyujg0zSTQ==", 673875250),
            S.d("HfBm/5tHORNm97tB79Jhs/Lf1RgYixNcuKhpMwWixlocxIu0dUBdmy7urk1ZWTh0relw0Eg5MSvsioBJ9T6aXQxja+MmdtaqB/rsHLO/tKtqNxcSFzew/qDQ5dE=", -1678197925)
         );
      } else if (var2 != null && !var2.trim().isEmpty()) {
         Conditions.message(
            S.d("mIoYH2X6OthJLw==", 723286929),
            S.d("RRBo9bukJ/c7PNMKK/NqUbD6+SgQcg==", 974954475) + var1 + S.d("ayg9IDXld1tmki6KcoriVP0jYIOUjOa8OrJTmTRL", -2069972352)
         );
         new Thread(
               new Runnable() {
                  @Override
                  public void run() {
                     final List var1x = Recovered_38.fetch(var1, var2.trim());
                     Minecraft.m_20213497()
                        .m_78135006(
                           new Runnable() {
                              @Override
                              public void run() {
                                 if (var1x == null) {
                                    Conditions.message(
                                       S.d("hx029bc9f9KmCQ==", -509891512),
                                       S.d("FL4chDbW74n4ICiriMjfwWfjsst63SOMsXXKyO6F5ZM=", -1407813813)
                                          + var1
                                          + S.d(
                                             "xgMzEBCyT3CFSAVKnrX5yDyUdQcmqHSSFVkFLaTQrQXn7n9nKLmo0OsrfohtfhuiTBaqMeeCSqcCtLAxRH3UvkG+L9929fBDf3eqx9dX3y2RR3m/02KNvHL4zAfA4Z20M7DgkF1l4xCWjYcnz3eQWyQJMrUOGDDdLOb3YVy3p2una/grRWCsgXK3",
                                             857049318
                                          )
                                    );
                                 } else {
                                    n.this.copied = var1x;
                                    StringBuilder var1xx = new StringBuilder();

                                    for (int var2x = 0; var2x < var1x.size(); var2x++) {
                                       var1xx.append(var2x == 0 ? "" : S.d("gdIy4TtVSs4=", -770178468))
                                          .append(
                                             ((String)var1x.get(var2x)).isEmpty()
                                                ? S.d("mVEZ8CoO", -199096653)
                                                : S.d("qLmL5g==", -115851109) + (String)var1x.get(var2x)
                                          );
                                    }

                                    Conditions.message(
                                       S.d("PIxIFukhcFcvgg==", -1113665720),
                                       S.d("HvAu5A==", 1073240066)
                                          + var1
                                          + S.d("sTG+YTdM/sk/ArlB9qJmTDUkglpDRgAyvZa7tw==", -1500161895)
                                          + var1xx
                                          + S.d(
                                             "fbORrPsr+WPZg5sAS2SqhmycyGon6uIuutPq1OKjQ2Z378W+0Ppr/5MkfBTjYUULUyroXoKsWJoKuol1NJ8ZYsAQMfunmI4+IFhoeH4aGQeuxSioX6dklpzdBLUwiYkRsV4ZzA==",
                                             1027139302
                                          )
                                    );
                                 }
                              }
                           }
                        );
                  }
               },
               S.d("pan8iFUlbIquueOF5Onj+DOHQCUtTCMFOYvgniRVnIxML5XgHiBziCi/ulRJRQ==", -122500953)
            )
            .start();
      } else {
         Conditions.message(
            S.d("exdqrsvNbetxAg==", -528818834),
            S.d(
               "U44yjb6JZFPuDgb9of7YpggKeqGqfXH4MAY47280aWUa5dQLB4LnFYXcOIB5hhwosE6bNHYedi9Av5H7FCI8veW83TfHqwm+eoh6l7nyfq+PNmUd0ULAX84h7d+ijza/6Tmcedb/TZazpw==",
               353854840
            )
         );
      }
   }

   private void begin(boolean var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.step != n.Step.IDLE) {
         Conditions.message(S.d("bdzMsAQvxiKIsQ==", -2128642020), S.d("MbLqgj+1en75akRgt5Ef1z6pPV3k9bZCccxEHnt7XZMs5bf0HragRA/+C5vPvlzR", 1682229281));
      } else if (var2.f_28396371 != null && inBedWarsLobby(var2)) {
         n.Record var3 = this.records.get(account());
         if (!var1 || var3 != null && var3.real != null) {
            this.restoring = var1;
            this.target = null;
            this.pages.clear();
            var2.m_52715402(null);
            var2.f_28396371.m_83442988(S.d("A1EEuJz/p5dhgLsdjmozsAPN", 329477263));
            this.enter(n.Step.SETTINGS);
            Conditions.message(
               S.d("B1LRGnxPi0pVgQ==", -764573632),
               S.d("1Qz5ig==", -66188609)
                  + (
                     var1
                        ? S.d("wffuSUeioPYv8VLT7FpxC5t9Z4sdCBoAYxXXOuY4Ywj1UTDL14Pdk1Aa9ziB+1p8uFZ08OLz", 1553274566)
                        : S.d("ql5rwfsGAOZy2PPlU2h9IYqLM6kgteIkKknGyMyU4wpkp+1j4gklnsnd3O0rFJ4p0tIfW8BxQ4rz0XymXAaerbsj6EepzsD/", -447851122)
                  )
            );
         } else {
            Conditions.message(
               S.d("j3jh5mWtt0h3BQ==", 411441684),
               S.d(
                  "+FDe5RkntR6ts/y3ZneyhbFsyN8USMTKPzSc1+hz7stLf2+v5XNtECjIrxr0IY+52B78iFEgSkIAIHdBP1Pfo+rf7uMhlGDSqqdqtq53fjTWrENx5hkGIFxiJO/gddlK0rOeqEuixXC/Zffke5E5b88WddMOsSEZH3Y=",
                  736503263
               )
            );
         }
      } else {
         Conditions.message(
            S.d("FkdwOKmjgGbMOA==", 644420007), S.d("y2PT1gwy1JjNsqpdEVxVEEdFn4qpfCrNXOqHuk1Mhk9q8stnRtp+PFvlEb+GOYN02Fs1v2vtqOPdhr9ZkbM=", 563147952)
         );
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != n.Step.IDLE) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 == null) {
            this.fail(S.d("nRBtyKX/n8cmECu06FHCwohGdQQ6toayqmU=", -1565217605));
         } else {
            long var3 = System.currentTimeMillis();
            if (var3 > this.deadline) {
               this.fail(S.d("MqkCkfByhOE232AZHoVkKCq2y/iJFxYM2xVSJPBdjYIaKei2jNltRooQvHculNjXOtOYHl+Y+wmWVIOd+L2HourQ", 230875263));
            } else {
               C_04419417 var5 = var2.f_70816363 instanceof C_80147496 && var2.f_28396371.f_25936683 instanceof C_04419417
                  ? (C_04419417)var2.f_28396371.f_25936683
                  : null;
               if (var5 != null) {
                  String var6 = look(var5);
                  if (!var6.equals(this.lastLook)) {
                     this.lastLook = var6;
                     this.lastChangeAt = var3;
                  }

                  if (this.awaiting) {
                     boolean var7 = var5.f_66294390 != this.clickedWindow || !var6.equals(this.clickedLook);
                     if (!var7 && var3 < this.awaitUntil) {
                        return;
                     }

                     this.awaiting = false;
                  }

                  if (var3 - this.lastChangeAt >= 200L && var3 >= this.nextClickAt) {
                     C_43616774 var9 = var5.m_95200425();
                     switch (this.step) {
                        case SETTINGS:
                           this.clickNamed(var5, S.d("wfaAMfwMxoH6yH0x+SQIA0ArDgh6zOGb/RjgTuLRL4+2IQ==", -1928201288), n.Step.BED_WARS_SETTINGS);
                           break;
                        case BED_WARS_SETTINGS:
                           this.clickNamed(var5, S.d("NsTjaORGIMoFat3P/U01C1O9wISzm4ZeuIKQHg==", 936276693), n.Step.GRID);
                           break;
                        case GRID:
                           this.firstGrid(var5, var9);
                           break;
                        case CRAWL_START:
                           if (isCatalogue(var9)) {
                              this.crawlPage = 0;
                              int var10 = slotWithLore(var9, S.d("EzkJeaB3YoCFm8Ct70bBAJOsd+LSHeWb7CclAlR5tofp4SNduvY2xueRsiW2xItBSgFCdQ==", -1676123298));
                              if (var10 >= 0) {
                                 this.click(var5, var10, 1);
                              }

                              this.enter(n.Step.CRAWL);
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
                              int var8 = slotWithLore(var9, S.d("ZZksRS8Q3D1WJnVv61zOsg+Y7Gxow77Ohq86ZJmTK+In+B7G6UbhYqvEGvDikAOTdOv8Qg==", 403580703));
                              if (var8 >= 0) {
                                 this.click(var5, var8, 1);
                              }

                              this.enter(n.Step.PLACE_CATALOGUE);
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

   private void firstGrid(C_04419417 var1, C_43616774 var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.click(var1, (Integer)var3.get(0), 0);
         this.enter(n.Step.CRAWL_START);
      }
   }

   private void crawl(C_04419417 var1, C_43616774 var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("P0UynMQTSKzKpdwti7Q=", 1409893528)) >= 0) {
         for (int var3 = 0; var3 < var2.m_54518913(); var3++) {
            C_88708284 var4 = var2.m_87969967(var3);
            String var5 = itemId(var4);
            if (!var5.isEmpty()
               && loreContains(var4, S.d("/QOO6tb+0/gXRxTjtvxNCLFJAHohCO6njvn5/RHt7vJaLwXLKRlVfSO3vvyPKlAmhcQnjl5Ul0JF7ZB9zZ3sopMCzMiuEgqM", 2079564002))
               && !this.pages.containsKey(var5)) {
               this.pages.put(var5, this.crawlPage);
            }
         }

         int var6 = slotWithLore(var2, S.d("4hCH97X2y+LObpSmY56lM/93r6z6IJkqzKNh8gvpsGIiOr8+kz3u7zf0rYk5MJyF", -1756692313));
         if (var6 >= 0 && this.crawlPage < 20) {
            this.click(var1, var6, 0);
            this.crawlPage++;
            this.enter(n.Step.CRAWL);
         } else {
            this.click(var1, slotNamed(var2, S.d("xcUHRk2ceqcLty6JNak=", 1277806960)), 0);
            this.enter(n.Step.PLAN_GRID);
         }
      }
   }

   private void place(C_04419417 var1, C_43616774 var2) {
      List var3 = gridSlots(var2);
      if (var3.size() != 21) {
         int var7 = slotNamed(var2, S.d("EgA9TWWXnLDROZBd7pY=", 786560083));
         if (var7 >= 0 && isCatalogue(var2)) {
            this.click(var1, var7, 0);
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.m_87969967(var6)));
         }

         if (this.target != null || this.plan(var4)) {
            this.position = 0;

            while (this.position < 21 && sameItem((String)var4.get(this.position), this.target.get(this.position))) {
               this.position++;
            }

            if (this.position >= 21) {
               this.nextClickAt = System.currentTimeMillis() + 700L;
               this.enter(n.Step.VERIFY);
            } else if (++this.tries[this.position] > 3) {
               this.fail(
                  S.d("zr84jYEsBK7dnmquCDGFwL+gtdebMVNO3HW50ilyBrhQKETeZ+PHBjR17ziup5xb27zE3qylu1Qrag5+oVJQjbhN", -214777799)
                     + (this.position + 1)
                     + S.d("xD0=", 1230731763)
               );
            } else {
               this.pagesTried = 0;
               this.click(var1, (Integer)var3.get(this.position), 0);
               this.enter(n.Step.PLACE_CATALOGUE_START);
            }
         }
      }
   }

   private void verify(C_04419417 var1, C_43616774 var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.m_87969967(var6)));
         }

         for (int var7 = 0; var7 < 21; var7++) {
            if (!sameItem((String)var4.get(var7), this.target.get(var7))) {
               this.enter(n.Step.PLACE);
               this.place(var1, var2);
               return;
            }
         }

         this.finish(var4);
      }
   }

   private void pick(C_04419417 var1, C_43616774 var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("rL5z2VOvbUuGPZPGd/k=", -1419872236)) >= 0) {
         String var3 = this.catalogueKey(this.target.get(this.position));

         for (int var4 = 0; var4 < var2.m_54518913(); var4++) {
            C_88708284 var5 = var2.m_87969967(var4);
            if (var3.equals(itemId(var5))
               && loreContains(var5, S.d("DWooN6YLnhkjYL9lCXO0tV3bgx46hPxCs+yQwsIQIhd8B+J8nixLrK6QyfN3I+L0+pQt+6OwAqR6DnhfXLL+eQwfReP3HX3y", 86106404))) {
               this.click(var1, var4, 0);
               this.enter(n.Step.PLACED);
               return;
            }
         }

         int var6 = slotWithLore(var2, S.d("TP7aRx7tlt4b08tp5w+jNfCEl9ZyRYT4e5ELUs2dfl0RVSsj6dHgYN5R6zf7cMUy", -373151150));
         if (var6 >= 0 && ++this.pagesTried <= 20) {
            this.click(var1, var6, 0);
            this.enter(n.Step.PLACE_CATALOGUE);
         } else {
            this.fail(
               S.d("M+s4cvkWoKT5UJoxtWIpH9yloWK89+n8ZOD4YCt1V7pDLLPjlBlBvMpv6/rR0tod", -69834391) + this.target.get(this.position) + S.d("UAw=", 1690380697)
            );
         }
      }
   }

   private void placed(C_04419417 var1, C_43616774 var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.pagesTried = 0;
         this.enter(n.Step.PLACE);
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
      n.Record var3 = this.records.get(var2);
      List var5 = null;
      List var4;
      if (this.restoring) {
         var4 = new ArrayList<>(var3.real);
      } else {
         if (var1.contains("") || new HashSet(var1).size() != 21) {
            this.fail(
               S.d(
                  "XqmAkM33BiKRJNaCfVJmeHNGzo1HNDWoB4weWOgVeXZ8+LKrXX2cuvSud2pBRylY6eyPU9Um7BF/oZFMQFfxznzzm21MfZRmE90hJ8wPFG0QiMZ1PASQ7io8z+otjqVyhd7oYwcXAce/y+KDzx61NCHOuNNsNi0dskwACVxDpZUUIrH08MQ=",
                  -1113639661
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
               S.d("DFj6kLd5UnXiJMezbJiwwQ0aBPt52WprG6CSJMUu40te52UU", -1479278123)
                  + var7
                  + S.d("kS9hvToOq9P9smP+dH1oyG7F/1tSOSZokV7mhdksvGh8iX3bmaVxhx/e7aQTSg==", -1365709802)
            );
            return false;
         }
      }

      if (var3 == null) {
         var3 = new n.Record();
         this.records.put(var2, var3);
      }

      if (!this.restoring) {
         var3.real = new ArrayList<>(var5);
         var3.server = new ArrayList<>(var4);
      }

      var3.pending = true;
      if (!this.save()) {
         this.fail(
            S.d("yXOM+5Uifjtb7XIIhDjJDuA05LRGyouuGntheH+wosw5zr+cVrwODFMegdBoTFztysFQOrsPevo+QKK2aTXt6cQDOVOaiZ5ANgXlRURRSqJK7k/oGzZgZKc5YOj9rtKF", -1329592375)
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
      n.Record var2 = this.records.get(account());

      for (int var3 = 0; var3 < 21; var3++) {
         if (!sameItem((String)var1.get(var3), this.target.get(var3))) {
            this.fail(S.d("3BmSM3meGaasUy+dHQXEK6wNPBNLhXS+eyCgbqDTa5Kt/Te+kJQeqITfnlXU2Tj+7CRiKLSNBPIlMVEz", -131403074));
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
      Minecraft.m_20213497().f_28396371.m_13107648();
      Conditions.message(
         S.d("hbGKrPt5OsKCHg==", 254333444),
         this.restoring
            ? S.d("EnxO369mi5B3b0Rg1b546RlGZ1UfTtvzTMvvjGGHkqgSy87dduvJPvHuw8rcssvJzwF45qOTW4JNu+pA8db23z/6vTMBdQ==", -2123317671)
            : (
               var4
                  ? S.d("SCT7p57r2+VANg1Ao/TZ/Ozon4znXn6aVa5mvP3B8TjZkaTv5lR2t+xI4en1LECemRY=", -2013241793)
                     + this.copyName.getString().trim()
                     + S.d("kkDZb3JC/1xMQ5iDN3+TgFI2m0A4hIx7jB6ylPZ7Lb+4xaxkceczY4MPwula41G2deoQBRG3rp/gh7HRK7fHBuDA9UzZobk3", -1764195749)
                  : S.d(
                     "fkAgdF4SKmCTZb8zlrHJdIc9z/+UdijH9B06BS3qoqDFn21Hew3vW5WX38EivCk8KcyKwYyaNJsSW9U3ML4GvFD4dswRWx1+jRdEGcL821dCI/uTWDyLVlsjhPTSqm2cI5UON+netLJGrwZsfx7ttvrIi2ryaw5sbOjF9zcbyrEXpY5YHK8K7pPaIMwjPLNTOE7LI3Oub8EeFbhv8b8=",
                     -823643784
                  )
            )
      );
   }

   private void clickNamed(C_04419417 var1, String var2, n.Step var3) {
      int var4 = slotNamed(var1.m_95200425(), var2);
      if (var4 >= 0) {
         this.click(var1, var4, 0);
         this.enter(var3);
      }
   }

   private static int slotNamed(C_43616774 var0, String var1) {
      for (int var2 = 0; var2 < var0.m_54518913(); var2++) {
         C_88708284 var3 = var0.m_87969967(var2);
         if (var3 != null && var3.m_26072430() && var1.equalsIgnoreCase(clean(var3.m_33380262()))) {
            return var2;
         }
      }

      return -1;
   }

   private void click(C_04419417 var1, int var2, int var3) {
      Minecraft var4 = Minecraft.m_20213497();
      long var5 = System.currentTimeMillis();
      this.clickedWindow = var1.f_66294390;
      this.clickedLook = look(var1);
      this.awaiting = true;
      this.awaitUntil = var5 + Math.max(1000L, ping() + 750L);
      this.nextClickAt = var5 + 175L;
      var4.f_17639899.m_01117962(var1.f_66294390, var2, var3, 0, var4.f_28396371);
   }

   private void enter(n.Step var1) {
      this.step = var1;
      this.deadline = System.currentTimeMillis() + 8000L + ping() * 4L;
   }

   private void fail(String var1) {
      n.Record var2 = this.records.get(account());
      boolean var3 = var2 != null && var2.pending && this.target != null;
      this.idle();
      Minecraft var4 = Minecraft.m_20213497();
      if (var4.f_28396371 != null) {
         var4.f_28396371.m_13107648();
      }

      Conditions.message(
         S.d("uuE0yqrJJANJtg==", 2138520193),
         S.d("hD7gBQ==", -250323395)
            + var1
            + (
               var3
                  ? S.d(
                     "5UIMQb5WHJSNlkIAV6SS/ZYV7Gn7myR2ByFgATZElfQ78HNru8NDTTn1d8ml0x7Gb1RcC9Z+l9rQy/TdWsrYRXrM6DMWFjYENiAZEIsPZrFnYXbpV2J05KIriKO/NcXPsB5wdcVtV+pMfb99cMRycRs9",
                     -2117956868
                  )
                  : ""
            )
      );
   }

   private void idle() {
      this.step = n.Step.IDLE;
      this.awaiting = false;
      this.target = null;
      this.copying = null;
      this.mappedWindow = Integer.MIN_VALUE;
      this.mapping = null;
      this.carried = false;
   }

   public static C_88708284 shown(C_12356698 var0, C_88708284 var1) {
      n var2 = instance;
      if (var2 != null && var0 != null) {
         int[] var3 = var2.mapping();
         if (var3 == null) {
            if (!var2.judged && var2.shopActive() && (var3 = var2.expected()) != null) {
               int var8 = gridIndex(var0.f_00184299);
               if (var8 < 0) {
                  return var1;
               }

               C_04419417 var9 = (C_04419417)Minecraft.m_20213497().f_28396371.f_25936683;
               return var9.m_95200425().m_87969967(gridSlot(var3[var8]));
            } else {
               return var1;
            }
         } else {
            int var4 = gridIndex(var0.f_00184299);
            if (var4 < 0) {
               return var1;
            } else {
               C_04419417 var5 = (C_04419417)Minecraft.m_20213497().f_28396371.f_25936683;
               C_88708284 var6 = var5.m_95200425().m_87969967(gridSlot(var3[var4]));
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
      n var4 = instance;
      Minecraft var5 = Minecraft.m_20213497();
      if (var4 != null && !var4.forwarding && var5.f_28396371 != null && var5.f_28396371.f_25936683 != null && var5.f_28396371.f_25936683.f_66294390 == var0) {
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
               var5.f_17639899.m_01117962(var0, gridSlot(var7[var6]), var2, var3, var5.f_28396371);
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
      Minecraft var1 = Minecraft.m_20213497();
      if (this.enabled.getBoolean()
         && this.antiQuickBuy.getBoolean()
         && this.step == n.Step.IDLE
         && var1.f_28396371 != null
         && var1.f_70816363 instanceof C_80147496
         && var1.f_28396371.f_25936683 instanceof C_04419417) {
         C_43616774 var2 = ((C_04419417)var1.f_28396371.f_25936683).m_95200425();
         if (var2.m_54518913() >= 44 && S.d("YXnhNJCIfJXky4x5jACJ9he4", -598451185).equals(clean(var2.m_33641726().m_30058393()))) {
            n.Record var3 = this.records.get(account());
            return var3 != null && !var3.pending && var3.real != null && var3.server != null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int[] mapping() {
      Minecraft var1 = Minecraft.m_20213497();
      if (!this.shopActive()) {
         return null;
      }

      C_04419417 var2 = (C_04419417)var1.f_28396371.f_25936683;
      C_43616774 var3 = var2.m_95200425();
      n.Record var4 = this.records.get(account());
      long var5 = System.currentTimeMillis();
      if (this.mappedWindow != var2.f_66294390) {
         boolean var7 = this.mapping != null && var5 - this.shownAt <= 2000L;
         this.mappedWindow = var2.f_66294390;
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
         var15[var9] = shopId(var3.m_87969967(gridSlot(var9)));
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
         if (this.mapping == null && this.warnedWindow != var2.f_66294390) {
            this.warnedWindow = var2.f_66294390;
            Conditions.message(
               S.d("F2ftsimMeLnlIQ==", -456450636),
               S.d(
                  "KDyHqb13OTNoIBGj1fGBwjBys8GRudwCEaYXQJlogoBO7kDer6MWoQNuX9t7Bccau0XgF6qhPvhR8VuGQouHsxyhcEnFy2Yj2R0X6CmXM32XsYwzjQud13TO0Yr5lsYK8ljADD1rcJhrppU3UQQfCGPN1erVpFLuf/MHq2tWc9oWoRVP7AhaFR8cUpZlT2A5JTaO7D5T9fs=",
                  -777466947
               )
            );
         }

         return this.mapping;
      } else {
         this.mapping = var11;
         this.carried = false;
         this.shownAt = var5;

         for (int var13 = 0; var13 < 21; var13++) {
            C_88708284 var14 = var3.m_87969967(gridSlot(var11[var13]));
            this.shownStacks[var13] = var14 == null ? null : var14.m_73216943();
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
      n.Record var1 = this.records.get(account());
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

   private static String shopId(C_88708284 var0) {
      String var1 = itemId(var0);
      return var1.isEmpty() && var0 != null && var0.m_26072430() ? clean(var0.m_33380262()).toLowerCase(Locale.ROOT).replace(' ', '_') : var1;
   }

   private static int gridIndex(int var0) {
      int var1 = (var0 - 19) / 9;
      int var2 = (var0 - 19) % 9;
      return var0 >= 19 && var1 < 3 && var2 < 7 ? var1 * 7 + var2 : -1;
   }

   private static int gridSlot(int var0) {
      return 19 + var0 / 7 * 9 + var0 % 7;
   }

   private static List<Integer> gridSlots(C_43616774 var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.m_54518913(); var2++) {
         if (loreContains(var0.m_87969967(var2), S.d("egJq5w+N9aPLmosS9pNVy0JJGWdlp4B+01jFCC0Ex70qbEUBXYB/6kshcMS/ruNq", -1485988843))) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private static boolean isCatalogue(C_43616774 var0) {
      for (int var1 = 0; var1 < var0.m_54518913(); var1++) {
         if (loreContains(
            var0.m_87969967(var1), S.d("olQEVTjQfMh7x5+iiEO3r4pKhG1qiVU9f00b1cVkkpkrLmWte6KSLdtN5iNmy9kOmlhvs+yN9nKamZFhKUSNO7pJlbEoVijA", -20383708)
         )) {
            return true;
         }
      }

      return false;
   }

   private static int slotWithLore(C_43616774 var0, String var1) {
      for (int var2 = 0; var2 < var0.m_54518913(); var2++) {
         if (loreContains(var0.m_87969967(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean loreContains(C_88708284 var0, String var1) {
      if (var0 == null) {
         return false;
      }

      try {
         for (String var3 : var0.m_01428935(Minecraft.m_20213497().f_28396371, false)) {
            if (clean(var3).toLowerCase(Locale.ROOT).contains(var1)) {
               return true;
            }
         }
      } catch (Exception var4) {
      }

      return false;
   }

   private static String itemId(C_88708284 var0) {
      if (var0 != null && var0.m_85981349()) {
         C_74087615 var1 = var0.m_04090727(S.d("6C1h0Xkqc8fQqpvoRMjnCpAKB62NFmN8Jw2lTX87", -2094581998), false);
         return var1 != null && var1.m_14958915(S.d("a+rdscRS6syBGLUD8eKZUMhH8CziJQas", -784865339), 8)
            ? var1.m_47517355(S.d("sIRDJ6XQrxmPgzM6FZW2BefZAEJbKnzr", 518875963)).trim().toLowerCase(Locale.ROOT)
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
      int var1 = var0.indexOf(S.d("62zkBQ==", -1211860223));
      return var1 >= 0 ? var0.substring(0, var1) : var0;
   }

   private static String family(String var0) {
      for (String var4 : new String[]{
         S.d("jv2Kri5awC4y1IYsH0w=", 823289113),
         S.d("88k+AXRTt8/Kw5s3", 508570623),
         S.d("cFRu1TR9+QYclA==", -134632914),
         S.d("8iHvHe203rjWK3egwbE=", 1472127121),
         S.d("s0JyrVbUUFdeqA==", 71796042),
         S.d("Jk4cJINtY/8mAvWjqSm/FA==", -783111288),
         S.d("hiKAuM99FMjU2c8TmarhJMIMhCs=", 1818999065)
      }) {
         if (var0.startsWith(var4)) {
            String var5 = var0.substring(var4.length());
            return !var5.equals(S.d("WG0ZZCOSdBVtDg==", 1300736601)) && !var5.equals(S.d("uoZWaT4aukPzyw==", 817510925))
               ? var5
               : S.d("BnD/jjRIUBq10g==", 1366699272);
         }
      }

      return var0;
   }

   private static String look(C_04419417 var0) {
      StringBuilder var1 = new StringBuilder();
      C_43616774 var2 = var0.m_95200425();

      for (int var3 = 0; var3 < var2.m_54518913(); var3++) {
         C_88708284 var4 = var2.m_87969967(var3);
         var1.append(itemId(var4)).append(var4 != null ? clean(var4.m_33380262()) : "").append(';');
      }

      return var1.toString();
   }

   private static String clean(String var0) {
      String var1 = C_49122968.m_43649046(var0);
      return var1 == null ? "" : var1.trim();
   }

   private static long ping() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_28396371 != null && var0.m_55181026() != null) {
         C_97147141 var1 = var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
         return var1 == null ? 0L : Math.max(0L, Math.min(5000L, var1.m_77971615()));
      } else {
         return 0L;
      }
   }

   private static boolean inBedWarsLobby(Minecraft var0) {
      if (var0.f_26407825 != null && Recovered_8.ownBedAlive() == null) {
         C_30593188 var1 = var0.f_26407825.m_63054104().m_63794212(1);
         return var1 != null && clean(var1.m_42112106()).toUpperCase(Locale.ROOT).contains(S.d("rW8ugtz2AQtlk3436jU7sw==", 242137367));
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
