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

public final class l {
   public static final String CAT = S.d("irmSDZfaIKUhrQ==", -1929236563);
   private static final String NAME = S.d("FwGEg5NGR2fI2w==", 1654059455);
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
   private final zx[] shownStacks = new zx[21];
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
         S.d("f92YndouHswvxg==", -1573779427),
         S.d("aSBzli/4P39Rl4wmVFA=", -746896838),
         false,
         S.d(
            "xh1FEnz0m1DnnEpxL4MqrtuXBn2UknYI/k5TMJ1iEdIWbdPWFk1VFqSnzT2KdTj9SDJFfufwbftAlNeF8IoEFKUFxd6O0UTT8tAA1HgA9dKqx927lHo5F55RDtmguPNsMZQ/pFmP",
            514067840
         )
      );
      this.antiQuickBuy = var1.get(
         S.d("HCwElc/rDNEysQ==", 909906786),
         S.d("bQmfsPssPt1d1mEpefMLAX/D8NjvOJGGsDeBOe/e9GUm7Ksu93i1TLixVONmNg==", -1653749757),
         true,
         S.d(
            "Dhkvz9nva8A/GWX+8reF0wrKBACsUOQNzNd4b8UnLTIeeQvCGjMweHStyvrxXApY9H7rNC1SdsYylB+aD4j0zA2QggcPAWrYmL+Nneto4rRgRz0AeSzDofjH+HQfKgP8Np95+64zW2ZXvMYjDOKzF9ltepsiuBaQeyqqwJyqroD8C4UpJbivib8eXurlstabhuD/KXJdSI2o4+ARrfn4Q8CsmXQX6rsQ",
            1845816409
         )
      );
      this.antiPing = var1.get(
         S.d("wCRcgMlsTcaqVw==", -1335088111),
         S.d("iMoP3QcN466Tr1ug+T/vPgr1zLRvHP8Zpogm3bkdQCOxYb4d", -1875090819),
         false,
         S.d(
            "pWbB0U8P+szw4bhBuao53zoxZ0G3itGmZmqINpqB2cAU0jJYHx7v/W1JXY7EC1fuACZiB6zF5LzTC9wpYxRDAtXnA3gYOXOO0YyiPUIfy6C7mEpDWR5UnYvP8TVkojn5bcJNMT7ewd19PPppe5dNkAlIAY0N63EzW31tjuZh6dv8mtVD",
            -1779398148
         )
      );
      this.pingBoost = var1.get(
         S.d("2Q+6k/2Qj0aeqA==", 2049288757),
         S.d("xUeQVq/jAAJO2KyqntGq9pKEsnM=", -67206136),
         100,
         S.d("DwL/nNAYhcbWEyLgHvK1yGvEieaRg+FmkocaUOlKiXVKx+Do5Ye2LIe4Z8U8HlYVEyT8XHZzUTg=", 1799021839),
         50,
         1000
      );
      this.copyName = var1.get(
         S.d("nsA+Dx9kU7McNw==", -1225904396),
         S.d("AjoZd3b0XsmYqNH9/hxU8GDoYk034w==", 1135649344),
         "",
         S.d(
            "kAI5RfWGZcqctgc78twauu4FKK2ojSXr3uGShAYqQQGt81lqmgC2xaZs3u8LMcGUcTaikmuswAhhqtWK+zIoV6LIATSQh6e8BC2Fn2tY/15H7nnwSzYl1HCOSTtErJjFBFNeOWmZ/kvXWpxe",
            2100100798
         )
      );
      InboundPackets.filter(new InboundPackets.Filter() {
         @Override
         public boolean drop(ff<?> var1) {
            return Recovered_4.inbound(var1);
         }
      });
      this.file = new File(new File(ave.A().v, S.d("aHzfDWgcYC1e3w==", 1471567351)), S.d("MzfxI/YVL3JhrVVThZvgAIz+2HY=", -151364231));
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
         ave var2 = ave.A();
         boolean var3 = this.enabled.getBoolean() && this.antiPing.getBoolean() && var2.u() != null && Recovered_4.inLobby(var2);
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
      ave var0 = ave.A();
      return var0.h != null ? var0.h.aK().toString() : (var0.L().e().getId() != null ? var0.L().e().getId().toString() : "");
   }

   public void setUp() {
      this.copying = null;
      this.begin(false);
   }

   public void setUpAsCopy() {
      if (this.copied == null) {
         Conditions.message(
            S.d("ylXDaP5bOEDE7Q==", -1665354916),
            S.d("NplvL3n73VOAe5kmczROp6y8LOX3CcwWXsgzZYUoisPDYpDumQSQAyNGXOWEYMH9u/ST4aWqnxPGvObr8wy6u53wpNHWUA==", 1919025257)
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
      if (!var1.matches(S.d("WACf9QNbExE3Mxky3OCX+XCRvb8IzmZvqBnPk5CrzsdCzKN2", -2068937))) {
         Conditions.message(
            S.d("04zZZkq8ToU8gQ==", 1784139715),
            S.d("6QgBJHDp4R8/UuoQ4Puk078UeObCcyjH6zv2Y4p63qvco93PIO05FfS2KJ3gYXZp5L7mDD92ZnrVAxhdDOlk9m7mly3CkqkQ3+pA7VJZxB64Ea0rHn58OnRNfX0=", -1926216562)
         );
      } else if (var2 != null && !var2.trim().isEmpty()) {
         Conditions.message(
            S.d("/Mg9tiMpj1bP3w==", 1826618868),
            S.d("jTjJLeS9Ia4OBEt1Ke3OIULTZqeuQA==", 1007541233) + var1 + S.d("7p3pTTe99fRloqnpHLxbidt09IbU6N3Ewt7cWX2X", 118412263)
         );
         new Thread(
               new Runnable() {
                  @Override
                  public void run() {
                     final List var1x = Recovered_39.fetch(var1, var2.trim());
                     ave.A()
                        .a(
                           new Runnable() {
                              @Override
                              public void run() {
                                 if (var1x == null) {
                                    Conditions.message(
                                       S.d("C4JV56e7wx7DLg==", -1858754931),
                                       S.d("ZZWgodIOgplBILfamdN+Ksj6c7g2bu93HHGtYznAVpo=", -1394987792)
                                          + var1
                                          + S.d(
                                             "lQq28KFBOoOv5m+VP7jYfR2of845trrFFQWMdEB6ic9FoQSLUWNLDu864vQL8VA68J1WXie5HMXnBpnx/II8H/Yo4u7NbKNaQaOxqHsNPB+XaW95RMl4k1OK6RDydkiyZaMcTDY0afSKtbTbV25n3cJNKOpv7JWVDIHsENvqNIwG/OzycmFG3UV1",
                                             -1283918653
                                          )
                                    );
                                 } else {
                                    l.this.copied = var1x;
                                    StringBuilder var1xx = new StringBuilder();

                                    for (int var2x = 0; var2x < var1x.size(); var2x++) {
                                       var1xx.append(var2x == 0 ? "" : S.d("BGeg086Heyo=", 663194358))
                                          .append(
                                             ((String)var1x.get(var2x)).isEmpty()
                                                ? S.d("PQmEHN/L", 403119554)
                                                : S.d("usV6eQ==", 640692899) + (String)var1x.get(var2x)
                                          );
                                    }

                                    Conditions.message(
                                       S.d("sXDIadsfnzxmfA==", 412866711),
                                       S.d("hSXx7Q==", -1685761558)
                                          + var1
                                          + S.d("hUzVJf9JLhgFsH16lNNkdViK7Y+NWVH+fTjGwA==", 1590401982)
                                          + var1xx
                                          + S.d(
                                             "NoVDmBfevJKp9iWkKzn1ukj78tGzqNKShoYRnebVvhm5k7lS2EAmdRu5NTZtC9WN68EsK0CwhAKhClSaiu/SALVDhrBJr6IgLtreYEyYHx7Qmbvm7Cz0IMC8kl/3HXvLdnAdUg==",
                                             222783152
                                          )
                                    );
                                 }
                              }
                           }
                        );
                  }
               },
               S.d("CisxkeMDdHYSW6hfUcZ6laHlZnLwAwLZfNq/hLHBfRy+6Qgx7mYVmmA46PTTlQ==", 404749722)
            )
            .start();
      } else {
         Conditions.message(
            S.d("2ZCyQJVqW8X+Sw==", -910979134),
            S.d(
               "l5XsJ5tXN4FfMfLi+bDvzJHHxDEbstRSA/uy/pHXBr+xKIUjU4AcPrqLS3I8f0eKGISp3tALFLKlaYY1aUAZLmx1K0mBd+o3xkC0+jlzkll4s+sDtbfTXx2C6+vgEXG9KVZjLICXUi3JhQ==",
               294854083
            )
         );
      }
   }

   private void begin(boolean var1) {
      ave var2 = ave.A();
      if (this.step != l.Step.IDLE) {
         Conditions.message(S.d("RKF3bO7VGACS4g==", 1111795872), S.d("L0aw9H0fH0DjSKVsgOEp/kmpv3hZqvqFHo/lDc+9hZEOy5WSJEKlMSSNlnAU5818", 931049708));
      } else if (var2.h != null && inBedWarsLobby(var2)) {
         l.Record var3 = this.records.get(account());
         if (!var1 || var3 != null && var3.real != null) {
            this.restoring = var1;
            this.target = null;
            this.pages.clear();
            var2.a(null);
            var2.h.e(S.d("Ro9uDR4XYy7PcZFRnwGTW4IZ", -394172375));
            this.enter(l.Step.SETTINGS);
            Conditions.message(
               S.d("nV84NQNb6ZIwvA==", 412949648),
               S.d("5wWfuw==", 23634112)
                  + (
                     var1
                        ? S.d("cC2YzMDSij4IpZs2FpOKWm/wkJ25/ZifcHQO0sMo8aiD/6JfFA9naAyRvwnrr/65RvF875A8", -1582787654)
                        : S.d("4NuFyn6DF4kx0qcHBBhc0SnL2IWiRHQcX+1ktOWTX/Lx9FdM693rw1mGiYtWuLx0qU5/Pwm5vTV3syLpC4lr2PIN0iGaEe2N", 22633735)
                  )
            );
         } else {
            Conditions.message(
               S.d("OSGr47ZEI2xdqg==", 931202958),
               S.d(
                  "1+T0uwqW7/teuQyUAOkQoOILyNkg70Uv0X2VLg90ZQLe9U67bIBJQ3avtt77gXAtHOQVbC8uDa1EQswbIEYR2ILATE+CKdTMQsCCVSMcjePxzYy1zrGskSrHOOgBF9hU2ewZNeA/66XhNzh3xHULT1GR/ANIf2cf3uU=",
                  1991749031
               )
            );
         }
      } else {
         Conditions.message(
            S.d("uNxh9CbyCq78vA==", 1342377089), S.d("YW+7VgdhGi4GolZgpTOMYnlyHogn0188hYsYCtjkSVWAndDCEIAE6o/ufsJaa+OhpalGT/Nbk7yvUKfE0lc=", -706982118)
         );
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != l.Step.IDLE) {
         ave var2 = ave.A();
         if (var2.h == null) {
            this.fail(S.d("FHkKM9JFpiQwznJXsUDHOrhprVDrc7qtPW0=", 1266437902));
         } else {
            long var3 = System.currentTimeMillis();
            if (var3 > this.deadline) {
               this.fail(S.d("1/1gZDagE7LhYH1SQZp7naVDKlmU1L8tmLJq94dNYA99W4Ry0hhqWuMELKht6mUT5ya4UXe+TRYQK+5NCQ7ul75l", -694285392));
            } else {
               xo var5 = var2.m instanceof ayr && var2.h.bk instanceof xo ? (xo)var2.h.bk : null;
               if (var5 != null) {
                  String var6 = look(var5);
                  if (!var6.equals(this.lastLook)) {
                     this.lastLook = var6;
                     this.lastChangeAt = var3;
                  }

                  if (this.awaiting) {
                     boolean var7 = var5.d != this.clickedWindow || !var6.equals(this.clickedLook);
                     if (!var7 && var3 < this.awaitUntil) {
                        return;
                     }

                     this.awaiting = false;
                  }

                  if (var3 - this.lastChangeAt >= 200L && var3 >= this.nextClickAt) {
                     og var9 = var5.e();
                     switch (this.step) {
                        case SETTINGS:
                           this.clickNamed(var5, S.d("2xbbFhBODcTCY78kIpFu3tcs9c+79Uf3rUCivg98NQjEcA==", -852740057), l.Step.BED_WARS_SETTINGS);
                           break;
                        case BED_WARS_SETTINGS:
                           this.clickNamed(var5, S.d("8MiS9ok9RnLSNkH/vqbWE+CKC1RqcSOlcvAZdw==", 193947580), l.Step.GRID);
                           break;
                        case GRID:
                           this.firstGrid(var5, var9);
                           break;
                        case CRAWL_START:
                           if (isCatalogue(var9)) {
                              this.crawlPage = 0;
                              int var10 = slotWithLore(var9, S.d("EyUcdmdAZiYk5sCwbMkFTPwvPLlBNl0YpqOP+EBkl5MzXCHAf8ckwe3HbWrKgso6251Vbw==", -1804022399));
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
                              int var8 = slotWithLore(var9, S.d("ddUQde/eqsVh5w4iqWaWtBcWg32KBxk17t25uZ9jFe2dLgDMfFSTfyrR2OoaclaToWiD6A==", -417585956));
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

   private void firstGrid(xo var1, og var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         this.click(var1, (Integer)var3.get(0), 0);
         this.enter(l.Step.CRAWL_START);
      }
   }

   private void crawl(xo var1, og var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("7ovXmWQfE88HIkk7jro=", -1704195446)) >= 0) {
         for (int var3 = 0; var3 < var2.o_(); var3++) {
            zx var4 = var2.a(var3);
            String var5 = itemId(var4);
            if (!var5.isEmpty()
               && loreContains(var4, S.d("x+0rRQwS9ZRvFNCMmd1cWLqLIHQ0pjCv81x1XumVLX5GU/VZSvqs8ttzqq1/yFtWmAQaYXVKQz851YNiOzUq4KXtt64tIGfw", 1025922177))
               && !this.pages.containsKey(var5)) {
               this.pages.put(var5, this.crawlPage);
            }
         }

         int var6 = slotWithLore(var2, S.d("aVT1p7RyxHGSsuPm5rtGgzZk6mlVxgX0NMP3+3xKTLvig6lB0IYFtekkEwBpGnyP", -619644670));
         if (var6 >= 0 && this.crawlPage < 20) {
            this.click(var1, var6, 0);
            this.crawlPage++;
            this.enter(l.Step.CRAWL);
         } else {
            this.click(var1, slotNamed(var2, S.d("CHWRjilnMgs11D6ur2Y=", 1830843780)), 0);
            this.enter(l.Step.PLAN_GRID);
         }
      }
   }

   private void place(xo var1, og var2) {
      List var3 = gridSlots(var2);
      if (var3.size() != 21) {
         int var7 = slotNamed(var2, S.d("Pn2Ll1xMhszgJDZV4co=", -1533518962));
         if (var7 >= 0 && isCatalogue(var2)) {
            this.click(var1, var7, 0);
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.a(var6)));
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
                  S.d("uGYIDnGUhVsd3ekUwaJ3hXKE2/bKi4dkBr9XUJkPXpNTJw5s/pjg+XeRhrXov9tewSk2FkT3RJyKmFdendHvzFmo", 1657894544)
                     + (this.position + 1)
                     + S.d("kzY=", -149415316)
               );
            } else {
               this.pagesTried = 0;
               this.click(var1, (Integer)var3.get(this.position), 0);
               this.enter(l.Step.PLACE_CATALOGUE_START);
            }
         }
      }
   }

   private void verify(xo var1, og var2) {
      List var3 = gridSlots(var2);
      if (var3.size() == 21) {
         ArrayList var4 = new ArrayList();

         for (int var6 : var3) {
            var4.add(itemId(var2.a(var6)));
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

   private void pick(xo var1, og var2) {
      if (isCatalogue(var2) && slotNamed(var2, S.d("QEHWwLwtxQjQrs+qBG8=", -1158818894)) >= 0) {
         String var3 = this.catalogueKey(this.target.get(this.position));

         for (int var4 = 0; var4 < var2.o_(); var4++) {
            zx var5 = var2.a(var4);
            if (var3.equals(itemId(var5))
               && loreContains(var5, S.d("X5Nrfq6EAh5HpRFP0wvIfLBNXvGuZlz7YaRiRXGvq8PMFmmZhecHkn78kG10vrQ5jlM8kMA+gQVmX3PfKPsJT1wOtPesnFSB", 876222115))) {
               this.click(var1, var4, 0);
               this.enter(l.Step.PLACED);
               return;
            }
         }

         int var6 = slotWithLore(var2, S.d("1En0zNSEJ10VMY7CWHGCPikLr9WFr+XkpvTF+FUsN13jS4KK78DvzP/k8mj/JacK", -259493438));
         if (var6 >= 0 && ++this.pagesTried <= 20) {
            this.click(var1, var6, 0);
            this.enter(l.Step.PLACE_CATALOGUE);
         } else {
            this.fail(
               S.d("fQEQcppHt4JmeTdNmeWFuHjh5NS0RIWAZ/859o+/JGUjxIfodRf9rEpy7x/yqgXh", -1577282258) + this.target.get(this.position) + S.d("lrY=", -1161134470)
            );
         }
      }
   }

   private void placed(xo var1, og var2) {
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
                  "yRPVnCeh0PDlw/Qg8k1HgfJLKlx9+hyXEfUx7wPw69FK91PtN+mSnC1+sunJCYi4w+Am14pcUZ+gs5xj0ctol8+avxMF8kvXzeUyKPP3OI5nN9zBwn/t3jUtoJqJT8b8PqYhctw3HKlGN13d3Pk8Q9URV6EiNVYErD6jgqcOuWmnSJ3kurY=",
                  309977837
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
               S.d("K2bvzlOVz7pr/DAV4LgZCLg8bwSo15NIp8K1mRr854Hm3/SW", -681870727)
                  + var7
                  + S.d("5qN29seKHz2VyaS8nAAphBfhxe4A4QGYNmWddCm4etdnQYb92n2naLTk9TM6fw==", -776080543)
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
            S.d("PVxx3nSwKjK/sQQ4Ct5etn0GhTbvr/rPwV9QmYsbo8Wrxd5sNtiO8BKIW+mTaR089byl2GmBQPN2ODLO7dGe8yxgzmC3DrA0nBw1GlUF881cJRnih/WSv5/BBQWfNiAd", 856504963)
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
            this.fail(S.d("XmzaIZMX2zm1SYZc9gaxMCSK28EKZ+sfO1fGsEAgxfgccbCEVF+Vhzh2sP1yK/I5vVM5LT+8cODHdEXJ", 201580415));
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
      ave.A().h.n();
      Conditions.message(
         S.d("00p0vgND2YeJAg==", 1936797631),
         this.restoring
            ? S.d("u79svOZjwnLG6135ZHI5dBmYHVrKPh7H2PnkjsVde0LSPFf9/3otpGOBz/coSszFp37ZVj7Kkv29yHEQOCdkyJOQNmc7Fg==", 1898913564)
            : (
               var4
                  ? S.d("9sK3v2V2dIfoeMrve+mVIUO56/Up4SEod0uhfiJeyr6wL4NjD+WJr4IC/AgjB8QxrGg=", 1799434949)
                     + this.copyName.getString().trim()
                     + S.d("w+5q/+JC7yNHDiFBJMghPZBAlDn4VxSQm4rDyn+/oHfcZKhnxYYAo9XuPWN9Dj5LOC60rM1VY21LUpDoPVwEypzsE+FiEdqN", -1443991864)
                  : S.d(
                     "91JRdJscE8J8RSL9GIpmkerVvI1tUs137If213AewOCCn9tKglWOF0S5SlSvtTAJn9fg6KuJmr2x5b3ups9oipct8iAPks1IR2yHwYz6u8573hOer6OKEgAuxd7OFtHB47uFooiznEyOiqMkyulTdK4kfjrxQdG6BS6ceuvlaem5jtslsJ5rU8moFNyKBEm1fA3YTD8W7Ik3JeDu/Yo=",
                     -939166801
                  )
            )
      );
   }

   private void clickNamed(xo var1, String var2, l.Step var3) {
      int var4 = slotNamed(var1.e(), var2);
      if (var4 >= 0) {
         this.click(var1, var4, 0);
         this.enter(var3);
      }
   }

   private static int slotNamed(og var0, String var1) {
      for (int var2 = 0; var2 < var0.o_(); var2++) {
         zx var3 = var0.a(var2);
         if (var3 != null && var3.s() && var1.equalsIgnoreCase(clean(var3.q()))) {
            return var2;
         }
      }

      return -1;
   }

   private void click(xo var1, int var2, int var3) {
      ave var4 = ave.A();
      long var5 = System.currentTimeMillis();
      this.clickedWindow = var1.d;
      this.clickedLook = look(var1);
      this.awaiting = true;
      this.awaitUntil = var5 + Math.max(1000L, ping() + 750L);
      this.nextClickAt = var5 + 175L;
      var4.c.a(var1.d, var2, var3, 0, var4.h);
   }

   private void enter(l.Step var1) {
      this.step = var1;
      this.deadline = System.currentTimeMillis() + 8000L + ping() * 4L;
   }

   private void fail(String var1) {
      l.Record var2 = this.records.get(account());
      boolean var3 = var2 != null && var2.pending && this.target != null;
      this.idle();
      ave var4 = ave.A();
      if (var4.h != null) {
         var4.h.n();
      }

      Conditions.message(
         S.d("B9JPjK+W14JxCA==", 370302215),
         S.d("sdwlyg==", 832610707)
            + var1
            + (
               var3
                  ? S.d(
                     "23/douL2s5HqmCdKsBXZJlfQFKaQ8ZRw78LrfuU4hRPqneBC+K5e7p/DkX5yC3s7Iez5tDLFR+qTulaYYXy8BmbzIjBZOXDeQ2bJJmz2mcadPo3f1kCSyqrZfrY8ZB/JsRMIcfPRgbbGu44yxvt9zbdJ",
                     41796941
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

   public static zx shown(yg var0, zx var1) {
      l var2 = instance;
      if (var2 != null && var0 != null) {
         int[] var3 = var2.mapping();
         if (var3 == null) {
            if (!var2.judged && var2.shopActive() && (var3 = var2.expected()) != null) {
               int var8 = gridIndex(var0.e);
               if (var8 < 0) {
                  return var1;
               }

               xo var9 = (xo)ave.A().h.bk;
               return var9.e().a(gridSlot(var3[var8]));
            } else {
               return var1;
            }
         } else {
            int var4 = gridIndex(var0.e);
            if (var4 < 0) {
               return var1;
            } else {
               xo var5 = (xo)ave.A().h.bk;
               zx var6 = var5.e().a(gridSlot(var3[var4]));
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
      ave var5 = ave.A();
      if (var4 != null && !var4.forwarding && var5.h != null && var5.h.bk != null && var5.h.bk.d == var0) {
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
               var5.c.a(var0, gridSlot(var7[var6]), var2, var3, var5.h);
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
      ave var1 = ave.A();
      if (this.enabled.getBoolean()
         && this.antiQuickBuy.getBoolean()
         && this.step == l.Step.IDLE
         && var1.h != null
         && var1.m instanceof ayr
         && var1.h.bk instanceof xo) {
         og var2 = ((xo)var1.h.bk).e();
         if (var2.o_() >= 44 && S.d("exud4pMR4WJspDIJI+t+qKdN", -1160583661).equals(clean(var2.f_().c()))) {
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
      ave var1 = ave.A();
      if (!this.shopActive()) {
         return null;
      }

      xo var2 = (xo)var1.h.bk;
      og var3 = var2.e();
      l.Record var4 = this.records.get(account());
      long var5 = System.currentTimeMillis();
      if (this.mappedWindow != var2.d) {
         boolean var7 = this.mapping != null && var5 - this.shownAt <= 2000L;
         this.mappedWindow = var2.d;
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
         var15[var9] = shopId(var3.a(gridSlot(var9)));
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
         if (this.mapping == null && this.warnedWindow != var2.d) {
            this.warnedWindow = var2.d;
            Conditions.message(
               S.d("bKm4vcEPTFHAKg==", 1482808366),
               S.d(
                  "2exuVUnntZi2+1aZFCROlddYWSLmuHodAa3BUDGIBLwrMJpPgOJ8jurmYtBaY4VulDRffycIFH1BifQuCkmFCaH7PEuJj0sfYSL0LdpdaKkXHDMtk4lel2tRWbDt4QB0ukFHsuhMy95ncTQO2FdAMnRizW6OkvC6kHOHkVioM6Htf1egQpp4KiDaqmPN7e2ONcFRuGQgbBM=",
                  -1516075556
               )
            );
         }

         return this.mapping;
      } else {
         this.mapping = var11;
         this.carried = false;
         this.shownAt = var5;

         for (int var13 = 0; var13 < 21; var13++) {
            zx var14 = var3.a(gridSlot(var11[var13]));
            this.shownStacks[var13] = var14 == null ? null : var14.k();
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

   private static String shopId(zx var0) {
      String var1 = itemId(var0);
      return var1.isEmpty() && var0 != null && var0.s() ? clean(var0.q()).toLowerCase(Locale.ROOT).replace(' ', '_') : var1;
   }

   private static int gridIndex(int var0) {
      int var1 = (var0 - 19) / 9;
      int var2 = (var0 - 19) % 9;
      return var0 >= 19 && var1 < 3 && var2 < 7 ? var1 * 7 + var2 : -1;
   }

   private static int gridSlot(int var0) {
      return 19 + var0 / 7 * 9 + var0 % 7;
   }

   private static List<Integer> gridSlots(og var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.o_(); var2++) {
         if (loreContains(var0.a(var2), S.d("RWrdyTY8vK86SEfy10aJLAX5sUq1DIiYVMK4s8k3yAMWTl3AXBCFKDxs0SU9HjVg", 1527066520))) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private static boolean isCatalogue(og var0) {
      for (int var1 = 0; var1 < var0.o_(); var1++) {
         if (loreContains(var0.a(var1), S.d("AfriO/jwC1Q83nV/Y/2DaV0T5KVKEB4XbWXZ2J333tP6LBacfAtE/FQLRn1K1E13Q4eh+Uhbb8UO84zOSblGsQJOh+KmlTAc", 2059855182))) {
            return true;
         }
      }

      return false;
   }

   private static int slotWithLore(og var0, String var1) {
      for (int var2 = 0; var2 < var0.o_(); var2++) {
         if (loreContains(var0.a(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean loreContains(zx var0, String var1) {
      if (var0 == null) {
         return false;
      }

      try {
         for (String var3 : var0.a(ave.A().h, false)) {
            if (clean(var3).toLowerCase(Locale.ROOT).contains(var1)) {
               return true;
            }
         }
      } catch (Exception var4) {
      }

      return false;
   }

   private static String itemId(zx var0) {
      if (var0 != null && var0.n()) {
         dn var1 = var0.a(S.d("UT0D7kkrgVSz5yMTp3vSMhI3yBDh79j74Sf163Ew", -806293737), false);
         return var1 != null && var1.b(S.d("3nMryYtJxCz4jcEJ/V5J1pPigf0Gf6E9", 89647277), 8)
            ? var1.j(S.d("n9pw5oF6OUIrnHSlaTdSLKADd41G7rBA", -222149777)).trim().toLowerCase(Locale.ROOT)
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
      int var1 = var0.indexOf(S.d("3NrH7Q==", 1098529148));
      return var1 >= 0 ? var0.substring(0, var1) : var0;
   }

   private static String family(String var0) {
      for (String var4 : new String[]{
         S.d("UhzZJ2rWhW3cNbCFMZQ=", -608222699),
         S.d("rEPkGAOQFEkeW4no", 1008301817),
         S.d("WlUOioSmfdFbnA==", 1939697737),
         S.d("NEcvi3bgWYQpSyBHAp4=", 434556375),
         S.d("GN7uTx76N73gBQ==", 572039902),
         S.d("fhAXQk9b3kK6lyuQy15GSw==", 1372484508),
         S.d("OBa33k6ZbQjaUQG0baHdpG5m5IU=", -1535204611)
      }) {
         if (var0.startsWith(var4)) {
            String var5 = var0.substring(var4.length());
            return !var5.equals(S.d("2BZYdGjJjUxx/Q==", -613082020)) && !var5.equals(S.d("/x/fBxxw9W1Vkg==", -147772069))
               ? var5
               : S.d("XvI6tsZjU3kK6w==", -1759361635);
         }
      }

      return var0;
   }

   private static String look(xo var0) {
      StringBuilder var1 = new StringBuilder();
      og var2 = var0.e();

      for (int var3 = 0; var3 < var2.o_(); var3++) {
         zx var4 = var2.a(var3);
         var1.append(itemId(var4)).append(var4 != null ? clean(var4.q()) : "").append(';');
      }

      return var1.toString();
   }

   private static String clean(String var0) {
      String var1 = a.a(var0);
      return var1 == null ? "" : var1.trim();
   }

   private static long ping() {
      ave var0 = ave.A();
      if (var0.h != null && var0.u() != null) {
         bdc var1 = var0.u().a(var0.h.aK());
         return var1 == null ? 0L : Math.max(0L, Math.min(5000L, var1.c()));
      } else {
         return 0L;
      }
   }

   private static boolean inBedWarsLobby(ave var0) {
      if (var0.f != null && b.ownBedAlive() == null) {
         auk var1 = var0.f.Z().a(1);
         return var1 != null && clean(var1.d()).toUpperCase(Locale.ROOT).contains(S.d("3ESo8hiIUg4reQZf43d9Xw==", 2023485628));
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
