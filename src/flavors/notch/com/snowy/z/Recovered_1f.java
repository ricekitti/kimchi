package com.snowy.z;

import com.snowy.auth.S;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class Recovered_1f {
   private static final int NONE = -536870912;
   private static final int MIN_INTERVAL = 10;
   private static final int MAX_INTERVAL = 30;
   private static final int HISTORY = 4;
   private final StringBuilder transitions = new StringBuilder();
   private final Map<Integer, Recovered_1f.Target> targets = new HashMap<>();
   private final Map<String, Integer> stats = new LinkedHashMap<>();
   private int tradeTicks = 40;
   private static final double INITIATIVE_PER_TICK = 0.1;
   private static final double COUNTER_GAIN = 4.0;
   private static final double MIN_GAIN = 0.5;
   private final int[] feedback = new int[8];
   private int feedbackCount;

   private void count(String var1) {
      Integer var2 = this.stats.get(var1);
      this.stats.put(var1, var2 == null ? 1 : var2 + 1);
   }

   public String takeStats() {
      if (this.stats.isEmpty()) {
         return S.d("iKN/Z8lFlWP3sAlSaSc=", 948267385);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.stats.entrySet()) {
         if (var1.length() > 0) {
            var1.append(S.d("hcWUPw==", 1835946416));
         }

         var1.append((String)var3.getKey()).append('=').append(var3.getValue());
      }

      this.stats.clear();
      return var1.toString();
   }

   private Recovered_1f.Target get(int var1, int var2) {
      Recovered_1f.Target var3 = this.targets.get(var1);
      if (var3 == null) {
         var3 = new Recovered_1f.Target();
         this.targets.put(var1, var3);
      }

      var3.lastEvent = var2;
      return var3;
   }

   private void set(int var1, Recovered_1f.Target var2, Recovered_1f.State var3, String var4) {
      if (var2.state != var3) {
         if (this.transitions.length() > 0) {
            this.transitions.append('\n');
         }

         this.transitions
            .append(S.d("Ry0lCCY9wy2kB5RRObc=", 1666426087))
            .append(var1)
            .append(' ')
            .append(var2.state)
            .append(S.d("8lv/QBnlLmE=", 1865551151))
            .append(var3)
            .append(S.d("ByzMMA==", 2115540019))
            .append(var4)
            .append(')');
         var2.state = var3;
         this.count(S.d("VEzNnEbTczL+hSnVbX3V4w==", -42730336) + var3);
         if (var3 == Recovered_1f.State.COUNTER) {
            var2.counterPending = true;
         }
      }
   }

   public String takeTransitions() {
      if (this.transitions.length() == 0) {
         return null;
      }

      String var1 = this.transitions.toString();
      this.transitions.setLength(0);
      return var1;
   }

   public Recovered_1f.State state(int var1) {
      Recovered_1f.Target var2 = this.targets.get(var1);
      return var2 == null ? Recovered_1f.State.NORMAL : var2.state;
   }

   public void attackSent(int var1, int var2, boolean var3) {
      Recovered_1f.Target var4 = this.get(var1, var2);
      var4.lastOut = var2;
      if (var3) {
         var4.lastCounted = var2;
         var4.confirmedSinceCounted = false;
      }
   }

   public void flinch(int var1, int var2, boolean var3) {
      Recovered_1f.Target var4 = this.targets.get(var1);
      if (var4 != null && var4.lastCounted != -536870912 && var2 > var4.lastCounted && !var4.confirmedSinceCounted && var2 - var4.lastCounted < 10 && !var3) {
         var4.lastEvent = var2;
         var4.confirmedSinceCounted = true;
         var4.lastConfirmed = var2;
         this.feedback[this.feedbackCount % this.feedback.length] = var2 - var4.lastCounted;
         this.feedbackCount++;
         var4.inARow++;
         if (var4.counterPending) {
            var4.counterPending = false;
            var4.fromCounter = true;
            this.count(S.d("PPeawuKKWfBuXR3PqHTEI6R8zefsvo6YgawjaA==", 197975570));
         }

         if (var4.inARow >= 2 && var4.fromCounter) {
            var4.fromCounter = false;
            this.count(S.d("ghYUFTQ6gzJwLGY5NcnWbf4pE8vOBPgYhZ0ZNnQh8PdXFUjsfIoV9zkVtETiqA==", -2075824389));
         }

         if (var4.inARow < 2 || var4.lastIncoming != -536870912 && var4.lastIncoming >= var4.lastConfirmed) {
            if (this.recent(var4.lastIncoming, var2)) {
               this.set(
                  var1,
                  var4,
                  Recovered_1f.State.TRADING,
                  S.d("CXqw74gI//DnkPcrizceDNEhC6TqbHrNl2WT8fJ0LOIvvtg1LBK1JOLEa+mKiuNlckBOd9kY2aMSXrOmSiiGDnVn/WLKwwMoUzVG1QDR", 1395565672)
               );
            }
         } else {
            this.set(
               var1,
               var4,
               Recovered_1f.State.COMBO_ADVANTAGE,
               var4.inARow
                  + S.d(
                     "Rp72MhVINMa5ShHrrOMEbWsI343mgKve6heIZT8jG7a3VZVYd5Re2p00XnI+/dKeFnzhEHZo6fso5WG3vVMorwOtXjxM/EmJkHjUvFaNw0eokbvg2NEtxKMSzio=", 2008021339
                  )
            );
         }
      }
   }

   private boolean recent(int var1, int var2) {
      return var1 != -536870912 && var2 - var1 <= this.tradeTicks;
   }

   public void incoming(int var1, int var2, int[] var3) {
      if (var1 < 0) {
         for (int var7 : var3) {
            Recovered_1f.Target var8 = this.targets.get(var7);
            if (var8 != null
               && this.recent(var8.lastConfirmed, var2)
               && var8.state != Recovered_1f.State.TRADING
               && var8.state != Recovered_1f.State.SELECT_WINDOW) {
               var8.lastEvent = var2;
               this.set(
                  var7,
                  var8,
                  Recovered_1f.State.POSSIBLE_TRADE,
                  S.d(
                     "AP82KmvbJ8Ivek7UKhBv78fg4K6Po5saB1CCHL3RadtnZRzopCjUedhqh1rHoQy53lEBhu6kgR3SPtvnX6r7HNcA6U4Um6B1Ve+spLVCwKQWUSII6qALve6yF7A7hf0SuL9xMA==",
                     1669819689
                  )
               );
            }
         }
      } else {
         Recovered_1f.Target var4 = this.get(var1, var2);
         if (var4.lastIncoming != -536870912) {
            int var5 = var2 - var4.lastIncoming;
            if (var5 >= 10 && var5 <= 30) {
               var4.intervals[var4.intervalCount % 4] = var5;
               var4.intervalCount++;
            }
         }

         var4.lastIncoming = var2;
         var4.inARow = 0;
         var4.fromCounter = false;
         if (var4.state == Recovered_1f.State.SELECT_WINDOW) {
            this.set(
               var1,
               var4,
               Recovered_1f.State.COUNTER,
               S.d(
                  "8LeI67bsaJtxrFt7MUPcTK5NRNI4we4GYcJuUDbeVNyeGCR7vaLx2dNg18LREXXs/Bzv6NXyBY2TLs3KZlWC3lKrvOLWvEBxLCxNnJkmAQH4Uc2a+ondvKJpalRq3/bxEgE=",
                  1661483235
               )
            );
         } else if (this.recent(var4.lastConfirmed, var2)) {
            this.set(
               var1,
               var4,
               Recovered_1f.State.TRADING,
               var4.state == Recovered_1f.State.COMBO_ADVANTAGE
                  ? S.d("/Np5zJYRI41dh1DPnZ0XAkTr9pDQyYKEGqI6FOUHEkWWbeMacSe7Rg==", 594390368)
                  : S.d("KW2uyLDxbj5Em+TyXteqQRpHcCyppB8n8xc=", -662825288)
            );
         }
      }
   }

   public Recovered_1f.Decision decide(int var1, int var2, double var3, double var5, boolean var7, int var8, boolean var9) {
      Recovered_1f.Decision var10 = new Recovered_1f.Decision();
      Recovered_1f.Target var11 = this.targets.get(var1);
      var10.state = var11 == null ? Recovered_1f.State.NORMAL : var11.state;
      if (var11 == null) {
         var10.reason = S.d("uyx3AkqZJ5JzP+zE2jDdk2E3RWTfCf/ACG7RGQtYSTWY4TXPdT5cVw==", -1157394004);
         this.count(S.d("GaQNdg7beQz8FQHzXqr51kDS1eELiIiCp9YHDaA3NWkMKKBgnMTGZcym1hY0fFmJIbY=", -2125850627));
         return var10;
      }

      if (var11.state != Recovered_1f.State.SELECT_WINDOW) {
         this.count(S.d("K6DnY/Tlz12f9v9VYsB7xc8HRytDsuIUEexIyprbpJwb4A==", 1786525035) + var11.state);
      }

      if (var11.state == Recovered_1f.State.SELECT_WINDOW) {
         if (var7) {
            this.set(
               var1,
               var11,
               Recovered_1f.State.COUNTER,
               S.d(
                  "6sUsXQs3/AJiN5JiTHsoRYPthEsRK5LO5B1NGbbDZ3KTNPPhNl7N3LFVc+Fiz34NqPsu2YPNy33ukDcyHrcJDWY0dXPqjfPz087a6yn0hxWWGGdh1NQO3v6fhmP+gGgO98c=",
                  -1871009486
               )
            );
            var10.state = var11.state;
            var10.reason = S.d("E6Kty23zloisGyh30T8SJ9KgRtkBR5zDml30E/IZQNJDp3g4OhgrO08Lt7UdFIKCWX+bYSrL1/Y=", -273221332);
            return var10;
         } else if (var2 >= var11.selectUntil) {
            this.count(S.d("2gJLpPr6YfoawXf9egIXbQzT+er6HWDaKfbKz9VA0Pmx9JCBm7D7aw9+zMMZGeStjoEVOPXovOGf6j7hvyyRnO30", 1720843429));
            this.set(
               var1, var11, Recovered_1f.State.TRADING, S.d("Z1XgjJyTaeUiwKGIvNQpsdxtUGoxP541G5UYj4AnR8b70f7LOS2XUbu+Hp508VKrQC3MR0Z0eGegng==", -1194003809)
            );
            var10.state = var11.state;
            var10.reason = S.d("f/uzwcWXrm8VGzfgELoGe7lH095zJ/JxJQR3+qCWIU7/PX7g8Ip6bNIDaW+w4w==", -704643747);
            return var10;
         } else {
            var10.hold = true;
            var10.waitLeft = var11.selectUntil - var2;
            var10.reason = S.d("NZlOrC6UlbFZ5MYxPw0TZtVlDyDmFccf/QC0jNNa0F0iI8LZZsuBUocpWH4qWQ==", 1981769264)
               + var10.waitLeft
               + S.d("ERof0ChfU+anKg==", 1244660110)
               + (var10.waitLeft == 1 ? "" : S.d("BIA=", -1091863135))
               + S.d("XrSWi7wYrafc+O9+", -1685352481);
            return var10;
         }
      } else if (var7) {
         var10.reason = S.d("dsW+O7KNFXCdD2oAvcl/eq+HcwAfhM2UkaOIuRYl5iX1S+b9CoN3dO1L9sFobP777ujz5CONgoHVF5y+zBNh3+je", -1675730596);
         if (var11.state == Recovered_1f.State.TRADING) {
            this.count(S.d("v1eBhLhRcZQnxmh8ZwsRUP9OWfzgPo6HX3SOd6k9owyapyPSohHn5u6MyPHf6XAuoKTir3b0wwg=", 983445529));
         }

         return var10;
      } else if (var11.state == Recovered_1f.State.COUNTER) {
         this.set(var1, var11, Recovered_1f.State.TRADING, S.d("6Hk4uSsTDyYAXYni0xeLxH0UhCV63Xqj", -72042918));
         var10.state = var11.state;
         var10.reason = S.d("EnKVQk2zPRa2SxiFYew=", 152602347);
         return var10;
      } else if (var11.state == Recovered_1f.State.COMBO_ADVANTAGE) {
         var10.reason = S.d("zxi0ATHqdU2TIBHEju0ArYNu/HqtMq0fuhWqT1UnhOlymwWR8iSZCL4pgtfa5np9", 637294799);
         return var10;
      } else if (var11.state != Recovered_1f.State.TRADING) {
         var10.reason = var11.state == Recovered_1f.State.POSSIBLE_TRADE
            ? S.d("26na85anwnAGxO9v1kJ6tuJCvkj9RBZZ0lg9CJlviaNdbh9Eb31jU+3S0mAiTXn0AVIfwarBvLJZOb+bWJwMpY//iPA=", 1849210345)
            : S.d("/OdthsvNBfBxflhWb3+qq2qWRsVEbA==", 1470663675);
         return var10;
      } else if (var8 <= 0) {
         var10.reason = S.d("f7JEIgSCxkqJjx4t4NThPcHzLlGlSPWL74GdzNsBiys65CnsWKdOaeypWlcTVw==", -247106568);
         this.count(S.d("C2lDIhQoqy12nmGtBn9RcfSQoAa200GA7Zqg5TfibJSf4JyOfYCYtMMfZcqwxNf6XQcrdtSa", -982265395));
         return var10;
      } else if (var11.selectUsedFor == var11.lastCounted) {
         var10.reason = S.d("7fcxpvPjaW/rnCgR8ROcfWGkcxmKvfDzvhWSp/Hfh2vJS5Vo7djAMNMD2MXcjEK0c9jK0OAj1R3wBuaUqN/lWm9o4XNTKu2M", -53780553);
         this.count(S.d("DIlcaP2KFhnN/x0TkzkRLcZB6ApetqR4riH4ctr/zwRfnl9Zp+GYdNR4Ocm8V3t+KIjvwPmEfv5V8x68hmRwdtd30/Qmr+0a37Y=", 1439285569));
         return var10;
      } else if (!var9) {
         var10.reason = S.d("LYrBxpWVKLD4iakJbLK3HRZC/ic33jSobhxSYQaYn0O2iG5KitpUNywKG9AI5J4UKK3RheG1hhHNDQ==", -1834484557);
         this.count(S.d("Il2/AOUwLWCmzvOdHWVRoGVj8ojkaLCTsZEe79zU5fFlcsYvNwI=", -318009186));
         return var10;
      } else {
         Recovered_1f.Evaluation var12 = this.evaluate(var11, var2, var3, var5, var8);
         var10.candidates = var12.text;
         if (var12.best == 0) {
            var10.reason = var12.why;
            this.count(S.d("u6WuVPHh3Ta0zbMxDbarzg30", 1526426978) + var12.whyKey);
            return var10;
         } else {
            var11.selectUntil = var2 + var12.best;
            var11.selectUsedFor = var11.lastCounted;
            this.set(
               var1,
               var11,
               Recovered_1f.State.SELECT_WINDOW,
               S.d("R52ZTmm0ceXXdgqfilWJWw==", -1901121286)
                  + var12.best
                  + S.d("hRjlRtdCape3JQ==", -268591307)
                  + (var12.best == 1 ? "" : S.d("8xY=", 621861557))
                  + S.d("hfQRKcKX875/u8LrVMs=", -1854794935)
                  + var12.why
            );
            this.count(
               S.d("oMDc5NOrZIzM2w==", 1866356423) + var12.best + S.d("PdMp9XPXLBU5MA==", -1456994952) + (var12.best == 1 ? "" : S.d("P9Q=", -1460586733))
            );
            var10.state = var11.state;
            var10.hold = true;
            var10.waitLeft = var12.best;
            var10.reason = S.d("347ULRTk9ps1hGk43hr/vl8mVwYS/SXj4tpkCzOlLBBH0BZ1NQdh+QIEcx2jug==", -216187683)
               + var12.best
               + S.d("zMonxbFtZKDI2w==", -1182851038)
               + (var12.best == 1 ? "" : S.d("144=", 1255578631))
               + S.d("vEGcR3oz", -1245359891)
               + var12.why;
            return var10;
         }
      }
   }

   private Recovered_1f.Evaluation evaluate(Recovered_1f.Target var1, int var2, double var3, double var5, int var7) {
      Recovered_1f.Evaluation var8 = new Recovered_1f.Evaluation();
      int var9 = Math.min(var1.intervalCount, 4);
      int var10 = this.feedbackDelay();
      StringBuilder var11 = new StringBuilder(S.d("kdtgAA==", 2099340401))
         .append(var10)
         .append(this.feedbackCount == 0 ? S.d("GnU=", 1978485154) : "")
         .append(S.d("SkzEb7yU", 447111156))
         .append(round2(var3))
         .append(S.d("W+3OURUv", 2077548684))
         .append(round2(var5 - var3));
      if (var9 < 2) {
         var8.why = S.d("mGP1/NCLNRHpIydifp9hGrGntXUaqJTYWsLySfkTRQLCUayCyHr8Om/qL68Hw2zZVN4bePkHXOdG5iUF", -1720675245)
            + var9
            + S.d("xmTeSUfrLn/mKeH3DaTSCG5O", -819213187)
            + (var9 == 1 ? "" : S.d("0+U=", 1151080463))
            + S.d("N6A=", 519421556);
         var8.whyKey = S.d("9sroAFz0cFSIDOhA+a3p1gJSL2KA6RmcHZPVwRNLer0FZHC63B7Zjw==", -1884822240);
         var8.text = var11.append(S.d("fOrkh71g", 1833115727)).append(var8.why).toString();
         return var8;
      }

      int[] var12 = new int[var9];
      var11.append(S.d("2hMgRT/cLJ4B7g==", 1013738836));

      for (int var13 = 0; var13 < var9; var13++) {
         var12[var13] = Math.max(1, var1.lastIncoming + Math.max(10, var1.intervals[var13]) - var2);
         var11.append(var13 == 0 ? "" : S.d("QNk=", 187073736)).append(var12[var13]);
      }

      double var21 = 0.0;
      boolean var15 = false;
      var11.append(S.d("5gCL0wsSP0QK7zv4uObIBwNIaYw=", -132772524));

      for (int var16 = 1; var16 <= Math.min(2, var7); var16++) {
         double var17 = 0.0;

         for (int var19 = 0; var19 < var9; var19++) {
            if (var12[var19] <= var16) {
               boolean var20 = var12[var19] > var10;
               var15 |= var20;
               var17 += (var20 ? 4.0 : 0.0) - var12[var19];
            } else {
               var17 -= var16;
            }
         }

         var17 /= var9;
         var11.append(S.d("nfHR8XfU6o8=", 148591897)).append(var16).append(' ').append(round2(var17));
         if (var17 > var21 + 0.5) {
            var21 = var17;
            var8.best = var16;
         }
      }

      if (var8.best > 0) {
         var8.why = S.d(
            "VBkNNqzQilFFkQOfnTLzS6iNieJVnCAIkVOQAI4l+caO99xjEgGNub5MEC4pcT99mChA1eGRhRYB7EKMmAwSeo/zjV2nYzwQUDkYiZvKKbN5TH3ycROrwK2tIiNUDI478xFWOYjCI3dggLrs5ZYjGndQWgXrfKJaw7HAXa/Qal8nbqDV7k0/kSjpsv/i1F1g4WI=",
            340301477
         );
      } else if (!var15) {
         var8.why = S.d(
               "kGQfjtEMTIUN5yT/GrRsvTf6FK8BOgEGiTMgGqg/eLKRvmCEYbU2KlfpeS+JEXjQUFU/apOX774RzsQGibWvhREq9t3Z5I3/X3g97wGU/OKKXsRh4YjXflCWQ8R/OvvpgVKb2YeVL8KN4Rm3hjeR/AM/U7s0/WddrwKh8y40+TaSQtgQ+fg=",
               770138860
            )
            + var10
            + S.d("DmYikMMRxjojLbd4DA2AJ/avZHh1EbKvIKtP6Sf3gpKTCDv5R+l4qIMAzMqzPZ8Xr225dRtVQCVRlTg4HZ8m7LryzlU7k9jOdGtouQ==", 1206048288);
         var8.whyKey = S.d("uG4QMCivQvMYe0OosKSGfGK/D2ew/FQ2BtR38ddci2zr/DZ/mcp7cUa6Apiry4TTKP+2m8aWwJyfuszBKiQHFA==", 376392075);
      } else {
         var8.why = S.d("px0VezaTNVM3jBxih7VzY+/JOT6EGISrutDxCrLBBFsMPujQOtR37MXdZLb2ai6XknGMnH9SPSWl2Hl2Z6b6nAQgR9OEOg==", 1662880696);
         var8.whyKey = S.d("cx2d0i/Xn2+0kJZ0SHSRxNR/ubfI0fXE9A3AbbqWZVmuKAcyElw=", 1473906539);
      }

      var8.text = var11.append(S.d("EpdhXM8D8VSfQg==", 1685621120)).append(var8.best).toString();
      return var8;
   }

   public String sprintShadow(int var1, int var2, double var3, double var5, int var7, int var8) {
      Recovered_1f.Target var9 = this.targets.get(var1);
      Recovered_1f.State var10 = var9 == null ? Recovered_1f.State.NORMAL : var9.state;
      String var11 = var7 == 0
         ? S.d("zqgsqeIYf0Ro8zl3DagglshUS4awOZ/DrP9Qs7fEj1MzztsxhT+2ESR0DiExxrnl", 361136517)
         : S.d("QWqE0m3gL0kGgIZ9hE8F3cVF3FcGGhKCYCfUOeezJbvO+KxSDKnixAJ4d6O8uXRBswAhNEscl/lbohIS", 815723346)
            + (
               var7 > 0
                  ? S.d("BMg5Oh8MJRzcMjhlm1aUEcsoHQRXjnDK6N8ljoH1KldpBgpG", 1062978587) + var7
                  : S.d("78t/734720gtTLQxVlGayxf4xRPRDkLcJUlKoL9n9YI=", -993153652)
            );
      if (var7 == 0) {
         this.count(S.d("CGiA+w5qy0sXtXYsvHbu/KXpOEFGRW+91KDKxznD1qHC85qWa975FfR4", -2066259749));
         return var11 + S.d("KcDHTDt8RVTo0GFAk0Ltz8Z+p68Yow==", -849985355);
      }

      if (var10 != Recovered_1f.State.TRADING) {
         this.count(S.d("r4TkGIr16pUA993j4yJHZylW97+py+IEyvPC2A==", -765767553) + var10);
         return var11 + S.d("8PGfcu5bo/ZWVk5miLg2oG/HADxM8ihJeoQ=", 1111400717) + var10 + S.d("wa8=", 34328152);
      }

      if (var7 < 0) {
         this.count(S.d("u+SqWjD+8dlCv8Rg/NJLGh8DZIj5hmPOo0bMRm/5KD+TZrFwnkUh632IzeLTdFYKwBQ=", -1014909866));
         return var11 + S.d("sef67Wb1AYtXiL43/R/kSbzKc+7Av2kC93BnLP6TmefI+JGr478bZMaRgawnmL3TJf+a9mjDeG5jE+4mYw48W1Ri5PkXkTdR", -572666260);
      }

      if (var7 > Math.min(2, var8)) {
         this.count(S.d("e9d7mKrWSJqI2g9ZbarpdvkqcmF65lFv8mUrHzcc3Fog4oPuA4ROL3lfACy8GRn2u4UlecQHu946QM7DFdbCX6NjfTIJ9LfljT0EiPxWRM+VFoi5", 1837886803));
         return var11 + S.d("fF02BGWtA3HFGFjQDG4YtewnwdFq1pkPfQ0Ugpyj2J3jNZtr+toPMvgI7fE7jh+g+92Ryb3Tl66eW/67VI/akxzxBrKFBcKb4MQ=", 1056867077);
      }

      String var12 = "";
      int var13 = Math.min(var9.intervalCount, 4);
      if (var13 > 0 && var9.lastIncoming != -536870912) {
         int var14 = 0;

         for (int var15 = 0; var15 < var13; var15++) {
            if (Math.max(1, var9.lastIncoming + Math.max(10, var9.intervals[var15]) - var2) <= var7) {
               var14++;
            }
         }

         var12 = S.d("soLdY25ZjyAHnv8MXRLMaFGEXBQm4ij3/V2JOQgKUtxsQKT+vI+HxhogWwlvKuRiIRw=", 1645622226)
            + var14
            + S.d("l5E=", -1833110290)
            + var13
            + S.d("pYgyE3CTrYfUIR4k7Z/EbA==", 814440772);
      }

      this.count(S.d("yy54DS/lFbqvgCCYa+2NX/tI3ZEnTrDu55s/JLuPPDHUL+pM5ZA=", 1189579178) + var7);
      var9.sprintShadowAt = var2;
      var9.sprintShadowWait = var7;
      return var11
         + S.d("Jan7et+yjytKUUOl5da6aH4K6xTJTmxXc7HiCFAP", 821177635)
         + var7
         + S.d("/qTLfEeLIC8TCgT5DUkex5HVjueMV+VRtv2CLGkKvEOxYIkb3I/i2up0jpuB/VSwG7oGnMFDZOfbAYQuJMLUwNoJZVtpURcXOAN5ZA==", 1130530155)
         + var12
         + S.d("2fw=", 929515960);
   }

   public Recovered_1f.Score shadowScore(int var1, int var2, double var3, double var5, int var7, double var8, double var10, int var12) {
      Recovered_1f.Score var13 = new Recovered_1f.Score();
      Recovered_1f.Target var14 = this.targets.get(var1);
      int var15 = this.feedbackDelay();
      int var16 = var14 == null ? 0 : Math.min(var14.intervalCount, 4);
      int[] var17 = new int[var16];

      for (int var18 = 0; var18 < var16; var18++) {
         var17[var18] = Math.max(1, var14.lastIncoming + Math.max(10, var14.intervals[var18]) - var2);
      }

      StringBuilder var34 = new StringBuilder(S.d("NMiOZs6yEEmAB2KZHNGlLhKocXOFzw==", -531451243))
         .append(round2(var8))
         .append('/')
         .append(round2(var10))
         .append(S.d("YWzSPES2", -1015088882))
         .append(var15)
         .append(S.d("PNqP/ApsZSRsJlzBsENf+rNO6b0bkbnTJyc=", 1810067209))
         .append(var7 < 0 ? S.d("hNQ=", 505961220) : String.valueOf(var7));
      double var19 = Double.NEGATIVE_INFINITY;
      double var21 = 0.0;

      for (int var23 = 0; var23 <= Math.min(2, var12); var23++) {
         double var24 = var23 == 0 ? 0.0 : (var23 == 1 ? var8 : var10);
         double var26 = Math.max(0.0, 1.0 - 0.1 * var24);
         double var28 = var7 >= 0 && var7 <= var23 ? 1.0 : 0.44;
         double var30 = 0.0;
         if (var23 > 0 && var16 > 0) {
            int var32 = 0;

            for (int var33 = 0; var33 < var16; var33++) {
               if (var17[var33] >= var15 && var17[var33] < var15 + var24) {
                  var32++;
               }
            }

            var30 = (double)var32 / var16;
         }

         double var36 = var26 * var28 - var30;
         if (var23 == 0) {
            var21 = var36;
         }

         var34.append(S.d("35XR2ukhZ7M=", -2061303911))
            .append(var23)
            .append(var23 == 0 ? "" : S.d("VcM=", 1893822687) + round2(var24))
            .append(S.d("HvPuZQ==", -551599027))
            .append(round2(var26))
            .append(S.d("q/DLHw==", -1778638892))
            .append(round2(var28))
            .append(S.d("pYSBtw==", -1936569255))
            .append(round2(var30))
            .append(S.d("dfiXYQ==", -38687912))
            .append(round2(var36));
         if (var23 == 0 || var36 > var21 + 0.1 && var36 > var19) {
            if (var23 > 0) {
               var13.best = var23;
            }

            var19 = Math.max(var19, var36);
         }
      }

      String var35 = var13.best == 0
         ? S.d("rKqQP3pZ+e1FsPX3TIo=", -424745212)
         : S.d("JJPityVOLTYNGg==", -1703739074) + var13.best + S.d("3HiRzG2tQS6YvRt6+yp9leB2HyjxSbGkgFsQncNDogRyacOq1YLNrhu0AkovPMWEZ6+H6cM7", 1548531398);
      this.count(
         S.d("P2x0MbbcaGfWgS262pA=", -163769114)
            + (var13.best == 0 ? S.d("Izejjbfe+TpgXTb7PVU=", 2058849893) : S.d("xP61YmfBEqqI06lL7n3vOjNgrJXv5w==", -1358021613) + var13.best)
      );
      if (var13.best > 0 && var14 != null) {
         var14.sprintShadowAt = var2;
         var14.sprintShadowWait = var13.best;
      }

      var13.text = var34.append(S.d("txG+Pdfm1+Q=", 700156901)).append(var35).toString();
      return var13;
   }

   public String takeSprintShadow(int var1, int var2) {
      Recovered_1f.Target var3 = this.targets.get(var1);
      if (var3 != null && var3.sprintShadowAt != -536870912) {
         String var4 = S.d("aCk4KH3zxvgLjksJNTsJ/O8pTTXOYUj6OoiU3FAYwNw3ajYDJ6iyGX2/mr/oXiEJJwxskvC376o=", -1999284458)
            + var3.sprintShadowWait
            + S.d("zd0mLdd8tcuQXS0I", 275090295)
            + var3.sprintShadowAt
            + S.d("Df37ow==", -634955913)
            + (var2 - var3.sprintShadowAt)
            + S.d("MRjA+blfsBW6zQsvMVlhZSwA3MKSDw==", 1804319957);
         var3.sprintShadowAt = -536870912;
         return var4;
      } else {
         return null;
      }
   }

   public int feedback() {
      return this.feedbackDelay();
   }

   private int feedbackDelay() {
      int var1 = Math.min(this.feedbackCount, this.feedback.length);
      if (var1 == 0) {
         return 4;
      }

      int[] var2 = new int[var1];
      System.arraycopy(this.feedback, 0, var2, 0, var1);
      Arrays.sort(var2);
      return var2[var1 / 2];
   }

   private static String round2(double var0) {
      return String.format(Locale.ROOT, S.d("s2sRZixpJAg=", 14795590), var0);
   }

   public void tick(int var1, int var2) {
      this.tradeTicks = Math.max(10, var2);
      Iterator var3 = this.targets.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         Recovered_1f.Target var5 = (Recovered_1f.Target)var4.getValue();
         if (var1 - var5.lastEvent > 400) {
            var3.remove();
         } else if (var5.state != Recovered_1f.State.NORMAL && var1 - var5.lastEvent > this.tradeTicks) {
            this.set(
               (Integer)var4.getKey(),
               var5,
               Recovered_1f.State.NORMAL,
               S.d("rQogEM9qPDz/15aRhNcqxqtm+GWAkcFSGYUn8BnPo6gWyPCVBFVlOd8B4ptAOzC3OBNJeLmC9m0ldGuqdpb65nGfBbVdnIuabxyVDRYLkvg=", 472149936)
            );
            var5.inARow = 0;
         }
      }
   }

   public void forget(int var1) {
      this.targets.remove(var1);
   }

   public void reset() {
      this.targets.clear();
      this.transitions.setLength(0);
   }

   public static final class Decision {
      public boolean hold;
      public Recovered_1f.State state = Recovered_1f.State.NORMAL;
      public int waitLeft;
      public String reason = "";
      public String candidates = "";
   }

   private static final class Evaluation {
      int best;
      String why = "";
      String whyKey = "";
      String text = "";

      private Evaluation() {
      }
   }

   public static final class Score {
      public int best;
      public String text = "";
   }

   public enum State {
      NORMAL,
      POSSIBLE_TRADE,
      TRADING,
      SELECT_WINDOW,
      COUNTER,
      COMBO_ADVANTAGE;
   }

   private static final class Target {
      Recovered_1f.State state = Recovered_1f.State.NORMAL;
      int lastOut = -536870912;
      int lastCounted = -536870912;
      int lastConfirmed = -536870912;
      boolean confirmedSinceCounted;
      int lastIncoming = -536870912;
      final int[] intervals = new int[4];
      int intervalCount;
      int inARow;
      int selectUntil = -536870912;
      int selectUsedFor = -536870912;
      int lastEvent;
      int sprintShadowAt = -536870912;
      int sprintShadowWait;
      boolean counterPending;
      boolean fromCounter;

      private Target() {
      }
   }
}
