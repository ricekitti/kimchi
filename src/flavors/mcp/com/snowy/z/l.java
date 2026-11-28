package com.snowy.z;

import com.snowy.auth.S;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class l {
   private static final int NONE = -536870912;
   private static final int MIN_INTERVAL = 10;
   private static final int MAX_INTERVAL = 30;
   private static final int HISTORY = 4;
   private final StringBuilder transitions = new StringBuilder();
   private final Map<Integer, l.Target> targets = new HashMap<>();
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
         return S.d("UMfUk6nE1MEwxuom36g=", -446251651);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.stats.entrySet()) {
         if (var1.length() > 0) {
            var1.append(S.d("/oSJxg==", 1519079929));
         }

         var1.append((String)var3.getKey()).append('=').append(var3.getValue());
      }

      this.stats.clear();
      return var1.toString();
   }

   private l.Target get(int var1, int var2) {
      l.Target var3 = this.targets.get(var1);
      if (var3 == null) {
         var3 = new l.Target();
         this.targets.put(var1, var3);
      }

      var3.lastEvent = var2;
      return var3;
   }

   private void set(int var1, l.Target var2, l.State var3, String var4) {
      if (var2.state != var3) {
         if (this.transitions.length() > 0) {
            this.transitions.append('\n');
         }

         this.transitions
            .append(S.d("YV60fN/odYqePSBkS7k=", 1260134894))
            .append(var1)
            .append(' ')
            .append(var2.state)
            .append(S.d("z7Af0gDAkFw=", -1746902719))
            .append(var3)
            .append(S.d("AXyRiw==", 1664523303))
            .append(var4)
            .append(')');
         var2.state = var3;
         this.count(S.d("mORvCOnzRzSfLFvjeZ/2tA==", 778283359) + var3);
         if (var3 == l.State.COUNTER) {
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

   public l.State state(int var1) {
      l.Target var2 = this.targets.get(var1);
      return var2 == null ? l.State.NORMAL : var2.state;
   }

   public void attackSent(int var1, int var2, boolean var3) {
      l.Target var4 = this.get(var1, var2);
      var4.lastOut = var2;
      if (var3) {
         var4.lastCounted = var2;
         var4.confirmedSinceCounted = false;
      }
   }

   public void flinch(int var1, int var2, boolean var3) {
      l.Target var4 = this.targets.get(var1);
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
            this.count(S.d("Nx8j34KiOcOKBPVKwpWicZPA2j0jI/Hr/DamxA==", 295412154));
         }

         if (var4.inARow >= 2 && var4.fromCounter) {
            var4.fromCounter = false;
            this.count(S.d("NRiMlT3TXqfqFWXBW24vb78mri1FQQUPjskLCZKGxsu3uIyGb7wxhBtO3/MTCg==", 2045922398));
         }

         if (var4.inARow < 2 || var4.lastIncoming != -536870912 && var4.lastIncoming >= var4.lastConfirmed) {
            if (this.recent(var4.lastIncoming, var2)) {
               this.set(
                  var1,
                  var4,
                  l.State.TRADING,
                  S.d("VGILWcwoA8OMO0W0FjltD2PvlLv7ubvEsa9+UTv3F21b5rAtE1di8EtKzQjJ0uA1gJPC7yLJ0dvj1YvV1Gh8fieOT6zxTZClRkVfc9Qr", 1589752168)
               );
            }
         } else {
            this.set(
               var1,
               var4,
               l.State.COMBO_ADVANTAGE,
               var4.inARow
                  + S.d(
                     "zPWmv2599lmVJe5qA3piOOix1KapKSwshfPfAvLJ8xlwf1yGwWeyq7+nN1BMFtFX5FnktkGgo5b9KkmPamR04YLZG72+xn3+4mSZPu07K1VlFu9JgVWDsP1UxcE=",
                     -1880105461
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
            l.Target var8 = this.targets.get(var7);
            if (var8 != null && this.recent(var8.lastConfirmed, var2) && var8.state != l.State.TRADING && var8.state != l.State.SELECT_WINDOW) {
               var8.lastEvent = var2;
               this.set(
                  var7,
                  var8,
                  l.State.POSSIBLE_TRADE,
                  S.d(
                     "1GfDTBKDWk6Fd1f6pxbJrEXtHl2fssb85DjjNvXrTRjTB/UTki7a+o6GyrVUqGj0XhjJX5o4vj1MiAwOAKyEskD6MTZUGdVzfmRjfN6YZFsvyXSDd4YcdeTpMCr383/L0dBb+A==",
                     564041772
                  )
               );
            }
         }
      } else {
         l.Target var4 = this.get(var1, var2);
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
         if (var4.state == l.State.SELECT_WINDOW) {
            this.set(
               var1,
               var4,
               l.State.COUNTER,
               S.d(
                  "AqFd6+c8rP/Hn/MpHhox/k5qR30qnoWxSjukloMQaBW7is2IKk26o6JiWE+jIBiNPRMEs9u9f8r8tcLHOwQzpLrwSVNiHSYy7+3/Zzyihx5UBuS41FsIXoRLHBPPmmBH8ek=",
                  -1242027909
               )
            );
         } else if (this.recent(var4.lastConfirmed, var2)) {
            this.set(
               var1,
               var4,
               l.State.TRADING,
               var4.state == l.State.COMBO_ADVANTAGE
                  ? S.d("3US67y9c6MBAY34eE5VJLycmtFv3bWMJtZHlIZJYHiisCxZtjJoy8Q==", 967408524)
                  : S.d("Zdbwi0nd13XmvDU91/BMH5rsXDplA3Xlgko=", 562652834)
            );
         }
      }
   }

   public l.Decision decide(int var1, int var2, double var3, double var5, boolean var7, int var8, boolean var9) {
      l.Decision var10 = new l.Decision();
      l.Target var11 = this.targets.get(var1);
      var10.state = var11 == null ? l.State.NORMAL : var11.state;
      if (var11 == null) {
         var10.reason = S.d("e2kCMdRs/dE6KJWr3LsmgWnaj2vbEBa20nRoLyCLT+QU6HbvfeVxGw==", 174342677);
         this.count(S.d("p84y+/acn3aPgrUIE5OGVnwEz65xGnVf4zA/HDrcHGMt15xTfMGVFSNjaiaOvnUTwdU=", 582714823));
         return var10;
      }

      if (var11.state != l.State.SELECT_WINDOW) {
         this.count(S.d("6BcXweSOQpMzhmXlXPViLe4QedplEAciutxHSTHR1/Zhgg==", -744550425) + var11.state);
      }

      if (var11.state == l.State.SELECT_WINDOW) {
         if (var7) {
            this.set(
               var1,
               var11,
               l.State.COUNTER,
               S.d(
                  "XllcQw6Cy11HV6zphVp57o3HlsZE9pdbnp7DrTGflUgLMdfkXy+K4yCRQwIn+k0doQhea4J7ZIMT+85jxluDS2SKbNxSF/INXE9y2ufALmiidfOh5sU3qlkf4jst3iolwLo=",
                  -1387377768
               )
            );
            var10.state = var11.state;
            var10.reason = S.d("gHjboV75+XYZXXmemvKn6xfMH/tB7CyllhCpeZIrraBPEOA45nZHWzCswpKswIsJ90cDe9+AhSY=", 1476862945);
            return var10;
         } else if (var2 >= var11.selectUntil) {
            this.count(S.d("hYh/lmBu2BFhdVv3nDhlalDvPjOJTWLQU7Jb7xpXjQEC6os+SJb6bpnsLSLOWrGdzfZCAaHYdCVPTuEVlv9S7ox6", 660073741));
            this.set(var1, var11, l.State.TRADING, S.d("XHd9+puzUU4/krTFM2m8LWb1VWENWeZyCfsWIFOi4rJOVC7uo4NApLhVoj10QRhPS4QYI4H2u9qlpQ==", 453027206));
            var10.state = var11.state;
            var10.reason = S.d("p5zwcFT6hXFqlEGlIV49R+m4aqcomxdxF/1fxUbxMj0GsCZnnJuX1/eKzx7nmg==", 1288757403);
            return var10;
         } else {
            var10.hold = true;
            var10.waitLeft = var11.selectUntil - var2;
            var10.reason = S.d("WXnqU7xsTDjEfiGAfnkBJZAXccXKZo/o2CuIxwBEJssCCMXEh5OZNXiQC93/Pg==", -97312757)
               + var10.waitLeft
               + S.d("21lfOevlGOySqg==", 1507763989)
               + (var10.waitLeft == 1 ? "" : S.d("okQ=", 1342337938))
               + S.d("x2azWzA41buUcmIR", -344632379);
            return var10;
         }
      } else if (var7) {
         var10.reason = S.d("IbVF/zswofsbSmAxBplcfv+JYVisdyuzviyFq/9FXBaiJiqSLRf5alFNHQtFy5Itb79QcE2ieCxbEubI4PUd9S0y", 1887568082);
         if (var11.state == l.State.TRADING) {
            this.count(S.d("g2dWCj7c+696BqCc31BbLtlwAhVfD1wKt2N9Vzw0F+kwSxFtUCTZZIt40/+fXOd9Z6AGnkQdEnc=", -1872423350));
         }

         return var10;
      } else if (var11.state == l.State.COUNTER) {
         this.set(var1, var11, l.State.TRADING, S.d("ALwNZXshErtnD8/K73k2KBec86m2mzdM", 951214283));
         var10.state = var11.state;
         var10.reason = S.d("se8jyfZh/5avWCuxPB8=", -1859736262);
         return var10;
      } else if (var11.state == l.State.COMBO_ADVANTAGE) {
         var10.reason = S.d("RurCb5E/aEBXpi2GTg31O4I9sC15swj/MJGqY5cywiMIp40X18p49++9S0uLF50x", 1789552941);
         return var10;
      } else if (var11.state != l.State.TRADING) {
         var10.reason = var11.state == l.State.POSSIBLE_TRADE
            ? S.d("su2Rv39tB+KX6gonsk80eJ/Z1jxr9IZLcC1OYx4VTGk9LMtCcKDYBcZZDDVgqqDyb+0OTLOvs2lu86oTJp5tK+0i+/o=", -93550947)
            : S.d("4m5lWpfFdwYabWB7caQmvWNI0dq0Vg==", -1792909413);
         return var10;
      } else if (var8 <= 0) {
         var10.reason = S.d("a0tq8VMIJvkAAzExkkWMSB4mjLZjpl3xTFrGX2+PqzzpMStkeP9beoA5drKeLA==", 562690993);
         this.count(S.d("YOcb/nxzHQyZ7PqWurlOtqYc7SiNv8mOa7NBn659inRCOsGsxdZ6H0mJ+JLIj7NaULimkXDL", -1393008389));
         return var10;
      } else if (var11.selectUsedFor == var11.lastCounted) {
         var10.reason = S.d("0Z8IjSrVxgrkO60U99m9dvLoJ9SXpUkeyMDjVu71U04PVDLvyaVMDkOQTE+U9W3xbJMeLypXs8T/Ctp0ij5ZcdIjRigC/W8/", 236754856);
         this.count(S.d("ViqQ9jqUo8ri4Q97yNJPamrOqvwVeHdEpVjRzRGBf+Fa3LnTXwIR9ak0Od+GQhXAZphYPqSw3+6+wCcFP5048O/SHa40a1eCI/M=", -1378617497));
         return var10;
      } else if (!var9) {
         var10.reason = S.d("Bzrx+leAq2luyKoRR2qGqJvlGiMxURArfM9oW2wDRy36ZH1g3Gykcudw7SAIvXhu0Y58axxq902BNg==", 244925746);
         this.count(S.d("rhvjbmCK9TsWyo2m937Y6BRcbA+XNag4Wds9pQkKN8NEx69FnTw=", 1027993726));
         return var10;
      } else {
         l.Evaluation var12 = this.evaluate(var11, var2, var3, var5, var8);
         var10.candidates = var12.text;
         if (var12.best == 0) {
            var10.reason = var12.why;
            this.count(S.d("i7G4R9uQJG5VeyRUqMsokCUM", -256400107) + var12.whyKey);
            return var10;
         } else {
            var11.selectUntil = var2 + var12.best;
            var11.selectUsedFor = var11.lastCounted;
            this.set(
               var1,
               var11,
               l.State.SELECT_WINDOW,
               S.d("YIE5CbRs4w27BcaR1M1+wQ==", 1463979816)
                  + var12.best
                  + S.d("jOu9ebuaq2ifyA==", 838221857)
                  + (var12.best == 1 ? "" : S.d("30Y=", 1159560970))
                  + S.d("KQ1qNm4UIIVqV+QYLc0=", 105042240)
                  + var12.why
            );
            this.count(
               S.d("4Akl87uiITSgDQ==", 489639226) + var12.best + S.d("d5DaO8BIy84zIQ==", -1765730182) + (var12.best == 1 ? "" : S.d("6tk=", -904468231))
            );
            var10.state = var11.state;
            var10.hold = true;
            var10.waitLeft = var12.best;
            var10.reason = S.d("1bbIYpdhmUTkYJ3vfDh1unlGWJmbpdPc5yTLqQnO9iiS6Kubum6IQ9mZWpczww==", -405694950)
               + var12.best
               + S.d("0nTrgHpSK5YdDw==", 1328193651)
               + (var12.best == 1 ? "" : S.d("oWw=", 398443869))
               + S.d("ngh9E/uL", -1457815327)
               + var12.why;
            return var10;
         }
      }
   }

   private l.Evaluation evaluate(l.Target var1, int var2, double var3, double var5, int var7) {
      l.Evaluation var8 = new l.Evaluation();
      int var9 = Math.min(var1.intervalCount, 4);
      int var10 = this.feedbackDelay();
      StringBuilder var11 = new StringBuilder(S.d("LotoXQ==", -1400962991))
         .append(var10)
         .append(this.feedbackCount == 0 ? S.d("TQQ=", -1157314953) : "")
         .append(S.d("VfioqGJe", -2023312691))
         .append(round2(var3))
         .append(S.d("e/OrCo3J", -481529848))
         .append(round2(var5 - var3));
      if (var9 < 2) {
         var8.why = S.d("3AXWQg8KTfEMe69xviXUNahfgqM7xWqyw7xH9P+jLoIl6ZZjYWm5cxdvlqxIkoJjS/eB11xPbmHofyj8", 622655661)
            + var9
            + S.d("N2d8oZwMw4/sVdZygmP5r+W9", -225451189)
            + (var9 == 1 ? "" : S.d("9cQ=", -652491852))
            + S.d("QSM=", -1224070632);
         var8.whyKey = S.d("4uANMtS89/ERJ+EqM14QBD+GCwo1ndAOJkHdW1FDy3iiAYbbpA4RVw==", -129744963);
         var8.text = var11.append(S.d("PoO8dP2Y", -843874777)).append(var8.why).toString();
         return var8;
      }

      int[] var12 = new int[var9];
      var11.append(S.d("r3/WQGaKWRM+KA==", -250023894));

      for (int var13 = 0; var13 < var9; var13++) {
         var12[var13] = Math.max(1, var1.lastIncoming + Math.max(10, var1.intervals[var13]) - var2);
         var11.append(var13 == 0 ? "" : S.d("OeQ=", -1672288242)).append(var12[var13]);
      }

      double var21 = 0.0;
      boolean var15 = false;
      var11.append(S.d("ODB4ezzLLPblbvmA3vvtqEOzyvA=", -369754190));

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
         var11.append(S.d("8dO1HwrqHd8=", 1232762767)).append(var16).append(' ').append(round2(var17));
         if (var17 > var21 + 0.5) {
            var21 = var17;
            var8.best = var16;
         }
      }

      if (var8.best > 0) {
         var8.why = S.d(
            "VQPYnZra2LyxsdHOnC8IpynBxb7VOwiNIwDxd2rqQDbzrLJuclUyjqzPbiIY1HE0YR9okGDJf+PksMFXGKf3/S2fGZVhi3TtCnTQSXcobyI3ovSpSerGL663js8ItN0++zzSwQ29xQy7MrRg4CD3XR/QsPfbPiaUmruPam2jMUDhPJ9mSuO8FnhGiswJe/Qx12s=",
            1524892662
         );
      } else if (!var15) {
         var8.why = S.d(
               "etyglIATmy76EMWBIC+WZi6fZ/1tWnRUcx9+ZHJUUJpJrVg/sNudnSj37OkDtBiqYELHAY1KQsYhJwaO+nYAMDgOXFndUvV3xgpGpLSRqKaBf4d8K+jW2yf+8quuHVqv2Bh4SiB8r/TfEI+FznG2Wbe2MU7X8wkXWeBFfe6mU6D9ygeZzbU=",
               -1533452680
            )
            + var10
            + S.d("mueFFLh7lGj88WuduMRRFwRjoYyWdP613TqmGD2YAJkwQn/hZObcOdAgF/LFxlhKJeSG50pmBl/dYgoHQwDucwIqVQOTow7NtOf9hw==", -1582688118);
         var8.whyKey = S.d("au4F24kRNdB3yTWH6YhykEOqBUdaepvJQ4FOvteZ1nwaTphZ4pPK/cj7VoUq2Tvhq6iRcNtEVRzdM+tO8EvNYw==", 499240100);
      } else {
         var8.why = S.d("3KFHb3Ysl8JjtS4aB9F4XHSd4ct6JRn3l4pVdkGkdBU92l1jBXJmZ4g6N+MyAd4QLkV1rXXA7sOBYVpYNFKCeR6WJ3cVGQ==", -240828076);
         var8.whyKey = S.d("A6OVJ2HEIDnA9NRtCEXy/2kXqoV0gJq+oyPppBaDyRpiHm37TsU=", 43262687);
      }

      var8.text = var11.append(S.d("OsLGq/z5E022UA==", -239891856)).append(var8.best).toString();
      return var8;
   }

   public String sprintShadow(int var1, int var2, double var3, double var5, int var7, int var8) {
      l.Target var9 = this.targets.get(var1);
      l.State var10 = var9 == null ? l.State.NORMAL : var9.state;
      String var11 = var7 == 0
         ? S.d("1gy4SUOmlAXJQQ9i6o5TpDKHOH0qIibKzutSv+Lu0clAxFajeoTSBBKhabYePGUu", 650099639)
         : S.d("Flj+RXLbEV+BY5srBsXI6W/r1aZ7vs8ju5hWTAQMk6WZeSYIXVLF7LWJiQicdWXTFc40L7swgPl1PkGe", 1241443320)
            + (
               var7 > 0
                  ? S.d("4ESJcNB2kavxg2lQP0ysb4HC6LjKKLSZQOa0iSjeKisbxabX", 1637446785) + var7
                  : S.d("zLN2tz4gi8kQB/cPcPAzBXFVN1X05kEx3pSX1WgP+Fg=", -1651072414)
            );
      if (var7 == 0) {
         this.count(S.d("16ngsi/DtYi+2cmirF8GIoCYfV8jdGPUI8z6/XUszPmPzRyeQJCeT7IR", -1560273378));
         return var11 + S.d("IHo82wVn21TYI70TDYM/FyCCfL9bFQ==", 1990459474);
      }

      if (var10 != l.State.TRADING) {
         this.count(S.d("pr3T5vt1jyXwzaxkJmPKSnT+1a6JI8OZ/ugANA==", -316515261) + var10);
         return var11 + S.d("ETrlTI4WJSfBYfSSYBf+xSX36Tc8DBnEgXY=", 1753402644) + var10 + S.d("DW4=", -219411637);
      }

      if (var7 < 0) {
         this.count(S.d("qYCLNfNyFUHcW5fC1m3Ttfi8zgZc7LSkpELWVtjxPFw22TisT26E5WfYnvBMgfGIFas=", 537697044));
         return var11 + S.d("IvC8lQsUw9U6ovNnox1hC3yTBh+5k/sGBqFoQYXBGkKDRu6J+o7cDst/o2K7Hzs2WDLja0vbLAsRXdGDhYu2vfT9JWxJWX11", 1665882085);
      }

      if (var7 > Math.min(2, var8)) {
         this.count(S.d("bJ8M2z/h+sb9+np8eOovoIsLVacue9odwXHNhspnh4sNV5zDtvc5yp+TkwoheC++iMkf7+eHe0dnORVCTmlQFml/vRkpDdKLxpmvSbvFMiv8YqX1", 2078028819));
         return var11 + S.d("GngQatwmdjoeQCANBC6dN6Xdj9AqAWrXbhFJmOVu3uUgxNGYWKjpDq1PlRDOiITwUCnSn9IFv1SPOX2NPm+apSe8UqWOWT+SdHY=", -104851175);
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

         var12 = S.d("2G3y+hViF29Cp0OU91PQcL0iW02P1MaMYjq1+DyaHx8dCAQzK05ma8bn/7jwHTX5QII=", 814404848)
            + var14
            + S.d("XbM=", -1479015305)
            + var13
            + S.d("0Vxnqh24ehLb5rc6CQ8J2A==", 98535725);
      }

      this.count(S.d("SlfCitsRsMMA6pTT8275rwUR/18N5ZoVaR/Lnm4gnP2ms6pR2mg=", 171298153) + var7);
      var9.sprintShadowAt = var2;
      var9.sprintShadowWait = var7;
      return var11
         + S.d("wM+4mK6aHhL+rKiSmrjzM9b8ABjg4y410ju6SyuT", -521464154)
         + var7
         + S.d("DC8+ksjatFegwyPfJ5fSlOEHesuAOEiZaQOc3mBdsEGbBMng8iNouo5/EtHEfqNnCqhPVzIttgLnrSgeQuM4LhFnmaJxgC4yYsn3AQ==", 463633419)
         + var12
         + S.d("Ih8=", -64183280);
   }

   public l.Score shadowScore(int var1, int var2, double var3, double var5, int var7, double var8, double var10, int var12) {
      l.Score var13 = new l.Score();
      l.Target var14 = this.targets.get(var1);
      int var15 = this.feedbackDelay();
      int var16 = var14 == null ? 0 : Math.min(var14.intervalCount, 4);
      int[] var17 = new int[var16];

      for (int var18 = 0; var18 < var16; var18++) {
         var17[var18] = Math.max(1, var14.lastIncoming + Math.max(10, var14.intervals[var18]) - var2);
      }

      StringBuilder var34 = new StringBuilder(S.d("kBbIEdMMa9BOkg3s2tG9QZIQfwd/1w==", -799402771))
         .append(round2(var8))
         .append('/')
         .append(round2(var10))
         .append(S.d("qnbcOnGf", 1526147389))
         .append(var15)
         .append(S.d("pDCzTSlngyDL2S/KYz5+BbCeAQD+oKDRQXs=", -2051646805))
         .append(var7 < 0 ? S.d("wes=", -877996495) : String.valueOf(var7));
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

         var34.append(S.d("qb0AbSX61i0=", 1733546819))
            .append(var23)
            .append(var23 == 0 ? "" : S.d("wPk=", -1897691504) + round2(var24))
            .append(S.d("RjoBtg==", -622682483))
            .append(round2(var26))
            .append(S.d("nYMehA==", 688134383))
            .append(round2(var28))
            .append(S.d("+1Oxvg==", -1971658683))
            .append(round2(var30))
            .append(S.d("VV+8Pg==", 589475339))
            .append(round2(var36));
         if (var23 == 0 || var36 > var21 + 0.1 && var36 > var19) {
            if (var23 > 0) {
               var13.best = var23;
            }

            var19 = Math.max(var19, var36);
         }
      }

      String var35 = var13.best == 0
         ? S.d("Dhcvud16uXM7n9rLvvY=", 1435293572)
         : S.d("2Iq/ewNXp9hZSQ==", 1226996215) + var13.best + S.d("OZF31EXQiDtEBMznNpzyvK6Vt0W+3RuTRMwnL2a2Lm8b/ViVVJVy3iT4PQBy1/q+4qjBCAWX", -162462049);
      this.count(
         S.d("Rdvn4u+9QtLR5evcJq0=", 2073199030)
            + (var13.best == 0 ? S.d("K/DQbkjPbj3UywUahUk=", 2101565882) : S.d("OQNBOc8itaHcYt6NVZ+5eKV4XQIcQg==", 1240295913) + var13.best)
      );
      if (var13.best > 0 && var14 != null) {
         var14.sprintShadowAt = var2;
         var14.sprintShadowWait = var13.best;
      }

      var13.text = var34.append(S.d("DMNLq7WXj2k=", -856434783)).append(var35).toString();
      return var13;
   }

   public String takeSprintShadow(int var1, int var2) {
      l.Target var3 = this.targets.get(var1);
      if (var3 != null && var3.sprintShadowAt != -536870912) {
         String var4 = S.d("/pt4ZZV3gHMLg6PDEY4uR/vAcRoFsjnU87FHDibqri64wQqxvzIXILKCH1AisGWygIWMkhcNbi8=", -508301453)
            + var3.sprintShadowWait
            + S.d("5sZkVhsnFmQsyklT", 1261660060)
            + var3.sprintShadowAt
            + S.d("KCYhHA==", 658166075)
            + (var2 - var3.sprintShadowAt)
            + S.d("n6mQFBzJwqRp9uRWN9XaUCuMtGNw8A==", 1941399637);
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
      return String.format(Locale.ROOT, S.d("dI12iF1zKrQ=", -1948423549), var0);
   }

   public void tick(int var1, int var2) {
      this.tradeTicks = Math.max(10, var2);
      Iterator var3 = this.targets.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         l.Target var5 = (l.Target)var4.getValue();
         if (var1 - var5.lastEvent > 400) {
            var3.remove();
         } else if (var5.state != l.State.NORMAL && var1 - var5.lastEvent > this.tradeTicks) {
            this.set(
               (Integer)var4.getKey(),
               var5,
               l.State.NORMAL,
               S.d("XGt67DpZjtVxAi6zSxzC+GXJRKptA9EWpt+vNQoL20jJPe0sH9YV4qPE82pa4u6ZfniJmoh/Zs2Mj/V7LvQ/Qa6SAM4cEkzsToaoFKQqOD8=", 293832468)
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
      public l.State state = l.State.NORMAL;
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
      l.State state = l.State.NORMAL;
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
