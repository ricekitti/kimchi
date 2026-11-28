package com.snowy.z;

import com.snowy.auth.S;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class Recovered_1d {
   private static final int NONE = -536870912;
   private static final int MIN_INTERVAL = 10;
   private static final int MAX_INTERVAL = 30;
   private static final int HISTORY = 4;
   private final StringBuilder transitions = new StringBuilder();
   private final Map<Integer, Recovered_1d.Target> targets = new HashMap<>();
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
         return S.d("cvc4iiBNva0q2cSSWF4=", -66306290);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.stats.entrySet()) {
         if (var1.length() > 0) {
            var1.append(S.d("BbJkiA==", -645057613));
         }

         var1.append((String)var3.getKey()).append('=').append(var3.getValue());
      }

      this.stats.clear();
      return var1.toString();
   }

   private Recovered_1d.Target get(int var1, int var2) {
      Recovered_1d.Target var3 = this.targets.get(var1);
      if (var3 == null) {
         var3 = new Recovered_1d.Target();
         this.targets.put(var1, var3);
      }

      var3.lastEvent = var2;
      return var3;
   }

   private void set(int var1, Recovered_1d.Target var2, Recovered_1d.State var3, String var4) {
      if (var2.state != var3) {
         if (this.transitions.length() > 0) {
            this.transitions.append('\n');
         }

         this.transitions
            .append(S.d("R9KI6Ksqjz8RWaEFaAU=", -318717598))
            .append(var1)
            .append(' ')
            .append(var2.state)
            .append(S.d("vdaHjGzZZsw=", -1249248335))
            .append(var3)
            .append(S.d("5gl8mw==", 71462508))
            .append(var4)
            .append(')');
         var2.state = var3;
         this.count(S.d("pEjvJzvxmptyyM0JYIMotA==", 57127405) + var3);
         if (var3 == Recovered_1d.State.COUNTER) {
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

   public Recovered_1d.State state(int var1) {
      Recovered_1d.Target var2 = this.targets.get(var1);
      return var2 == null ? Recovered_1d.State.NORMAL : var2.state;
   }

   public void attackSent(int var1, int var2, boolean var3) {
      Recovered_1d.Target var4 = this.get(var1, var2);
      var4.lastOut = var2;
      if (var3) {
         var4.lastCounted = var2;
         var4.confirmedSinceCounted = false;
      }
   }

   public void flinch(int var1, int var2, boolean var3) {
      Recovered_1d.Target var4 = this.targets.get(var1);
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
            this.count(S.d("0rPwE4L1ZnoCgssKta+sQfloR6GjApgaQK72kA==", -1451242020));
         }

         if (var4.inARow >= 2 && var4.fromCounter) {
            var4.fromCounter = false;
            this.count(S.d("uFjhzyqtApkF+NkiUQ8HRmtWyvtjkw+1Au2NL4oUNWA4RsZGF5Xux2up8tmGUA==", 1946476087));
         }

         if (var4.inARow < 2 || var4.lastIncoming != -536870912 && var4.lastIncoming >= var4.lastConfirmed) {
            if (this.recent(var4.lastIncoming, var2)) {
               this.set(
                  var1,
                  var4,
                  Recovered_1d.State.TRADING,
                  S.d("z8uvftgRbgcnW7VsQBK6PQvs27pU1qmfANpuypNiFM8kv2roaNPOi6yd8QFnlmjPc/tErjdAGTpDOYJqNdzxJVl4e/ytQQrkahtHEG4z", 283088002)
               );
            }
         } else {
            this.set(
               var1,
               var4,
               Recovered_1d.State.COMBO_ADVANTAGE,
               var4.inARow
                  + S.d(
                     "rWLfJFH5MpskYuTaxQpr06fF08Jsp6LukSurK98W2QC35PcyTYZCHi2/71x8wAuGHp+fdLvGF8F9CNEc0T4BEvzUY3cdSG+NJPXFkFiv1w1cz91Sl6Arddhka5Q=", 2123391834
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
            Recovered_1d.Target var8 = this.targets.get(var7);
            if (var8 != null
               && this.recent(var8.lastConfirmed, var2)
               && var8.state != Recovered_1d.State.TRADING
               && var8.state != Recovered_1d.State.SELECT_WINDOW) {
               var8.lastEvent = var2;
               this.set(
                  var7,
                  var8,
                  Recovered_1d.State.POSSIBLE_TRADE,
                  S.d(
                     "OKUXG8ImDGQ0YVdwZG+yYTv84ipwL9Wgf9daxZ1YDHn19og8OKbCg+yQiCC+O0VtrbtWphyiEbXmLmjMVPIQ45AQDVtB43FnXayy3ND8WPhHo+xs1Tdn4jP3L3Hn8ERCu64e9A==",
                     919871848
                  )
               );
            }
         }
      } else {
         Recovered_1d.Target var4 = this.get(var1, var2);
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
         if (var4.state == Recovered_1d.State.SELECT_WINDOW) {
            this.set(
               var1,
               var4,
               Recovered_1d.State.COUNTER,
               S.d(
                  "twIbFddIDht21+SXWzqRKT5Ldl+IrDWUpIPCxsVowS4n163HXiniftq/3QnZpd+175wRHSvAB6W3am60msDkncb8jrVVM+LPd/vNJjeJNttFLdWV2jNr8D7nVRuN82ysDP8=",
                  -580702616
               )
            );
         } else if (this.recent(var4.lastConfirmed, var2)) {
            this.set(
               var1,
               var4,
               Recovered_1d.State.TRADING,
               var4.state == Recovered_1d.State.COMBO_ADVANTAGE
                  ? S.d("ij0JBEZwIBfcpOp5W6AcP6amU+7rTWAr1vEINSG1rAgO8HIhqEAfqA==", 846365136)
                  : S.d("2swCjUBVFlvJ+u8lJQTLJrSF5uqXgxuYxZY=", 896833025)
            );
         }
      }
   }

   public Recovered_1d.Decision decide(int var1, int var2, double var3, double var5, boolean var7, int var8, boolean var9) {
      Recovered_1d.Decision var10 = new Recovered_1d.Decision();
      Recovered_1d.Target var11 = this.targets.get(var1);
      var10.state = var11 == null ? Recovered_1d.State.NORMAL : var11.state;
      if (var11 == null) {
         var10.reason = S.d("KpMqTLdjEoOGrhDO658vhQRw9qlNIQJ4WwKN+IN4WrsdaTh3gZnL6w==", -1809064631);
         this.count(S.d("Za5ZS0oG4oEryYb/Acag/qdNEM2fbIO7UZOq0qXbyLj0k+aNyCrS1POWOcP7xH6TEqk=", -2143977825));
         return var10;
      }

      if (var11.state != Recovered_1d.State.SELECT_WINDOW) {
         this.count(S.d("pVtzKqGmrtjCBdsFjqyhEdBQDvSzAOxejCTTsEgndzfUxQ==", 2046728232) + var11.state);
      }

      if (var11.state == Recovered_1d.State.SELECT_WINDOW) {
         if (var7) {
            this.set(
               var1,
               var11,
               Recovered_1d.State.COUNTER,
               S.d(
                  "Ri1HM3UQmv1mZPv7Tk7UFshragGoao9C+4GnIgGppvxXIrSEywikRWCe9LD2gxJ/JKUR5Gc+xiloYTZHAfbYMn/mr28z53qvnf2asvYZK966t/E2Z5qINw72hCCHBL24nvc=",
                  695848742
               )
            );
            var10.state = var11.state;
            var10.reason = S.d("AU8wf5ox0zJdo9Dva0ujN40Bu8glf/R1wgGQr2Vo3r0aiSN0wCfbG+31EXrx8Tyy33/uZXvtSr4=", 1113698402);
            return var10;
         } else if (var2 >= var11.selectUntil) {
            this.count(S.d("V7klQ6fJpP4NmId5HW26JITXP6nvgXBWGbutEMRupiHCO1z40WYCuCxpRzOgP0Mr8eXWtmKWqc3OUaIeCntPb1Fw", 841210648));
            this.set(
               var1, var11, Recovered_1d.State.TRADING, S.d("l5e8Ble2zjKHJ2SZ/eWljtGBq2IkvL4grjAlQSYSzhCoY6+LLWJhLaqXQJYeVnhC2J2TZ8cc6OhDYA==", -51332827)
            );
            var10.state = var11.state;
            var10.reason = S.d("PBbTl2zVEi7kbsK896+QIbZNWQYQNVB88aZVSGrkNkzZqxkTO5i8gM7o/TvGIw==", -836885870);
            return var10;
         } else {
            var10.hold = true;
            var10.waitLeft = var11.selectUntil - var2;
            var10.reason = S.d("An3JnGwrzOdOIJvuA8ngLXnik1wxXZQUg4LfbDawzFBR8mVr1YvlWU/4HbH4pQ==", 239495895)
               + var10.waitLeft
               + S.d("YMbIeFWNhlCPeg==", -1625882938)
               + (var10.waitLeft == 1 ? "" : S.d("iKI=", 907883063))
               + S.d("4S0irBR76afg3gH9", 1625501629);
            return var10;
         }
      } else if (var7) {
         var10.reason = S.d("+ZT9y0h24fA6k/8tK3Z/5OWIEmIZYLCE5W1mQ1sGVUFdWN8prn/DqoSVBeJ/3DlycOjtj9SWgCnW6aeHj579p20N", 1769842675);
         if (var11.state == Recovered_1d.State.TRADING) {
            this.count(S.d("I9F/qo5eR7uc6lAaqk8kRLMOpLph25JAVRZ/FgzmBCp3SeQMUVY+8VHCDWXOZF+8jGGNd/QmZpY=", -1241546397));
         }

         return var10;
      } else if (var11.state == Recovered_1d.State.COUNTER) {
         this.set(var1, var11, Recovered_1d.State.TRADING, S.d("54mexqVwGgSx9rCtdH74fGTzuFHhLNr9", -1978326533));
         var10.state = var11.state;
         var10.reason = S.d("+31uDbnrKoV26ZU9Z90=", 949748011);
         return var10;
      } else if (var11.state == Recovered_1d.State.COMBO_ADVANTAGE) {
         var10.reason = S.d("md5TiR17apEVNngopaGJAsHjGETwxEHh2WBBxyHxFJo0jkbB2Bh6/Wwts610Imzr", 1667281483);
         return var10;
      } else if (var11.state != Recovered_1d.State.TRADING) {
         var10.reason = var11.state == Recovered_1d.State.POSSIBLE_TRADE
            ? S.d("AOEmMJGHcXJPOoSV7dA3x4qwK+iYrIDkKAlUZBe1eiVnGxF1uX5BNfiHAlcHakz6cEJtthQfSSLNWA+U/rVGax9qF3U=", 60379849)
            : S.d("WZ41+/oU6HqTARU+T5RuW+DeldQfbg==", 379548424);
         return var10;
      } else if (var8 <= 0) {
         var10.reason = S.d("jnv0re3ld7SYehzLsJwRP2PWwFU/n2vLr21XJQAxGHDEA5ZzqPqMMHuXsmQKXg==", -236197411);
         this.count(S.d("jqyVR/GY7RRvHRHG2PaYHXTuTqz8Wdt4EBD0Jjd/yW63iJ4B/gJRnwS4OXyEM5FvyySrBaOo", 1424557604));
         return var10;
      } else if (var11.selectUsedFor == var11.lastCounted) {
         var10.reason = S.d("Vmv627HZu+sxBPK2VqVu4a6SiIbPHghil8m/cN3IHB4Hw2jIn/g0e5Jau1hKI18GPSPNxmL3q13qSTG2/Hk+LeVRu3/BOPAL", -2103765120);
         this.count(S.d("nepfJEeJysSEq8eeNdP7xH8J74bq+L7k3BEkkbcSsN/ImpoeumHtnG2YoIQFJ3thiMMpPi8s61N06k+9C7Zz97G8uyJmbOyjSlY=", -1803534616));
         return var10;
      } else if (!var9) {
         var10.reason = S.d("wghaqDOfqAVWhotWYs5Uz+cgs0FyBMl4aKChiYhB/HWID9VXuSEyB6VnVZZcjq5doU6hbQUiHOWg7Q==", 1943094794);
         this.count(S.d("wRjVMjcKkobzFRpQ0b604u6csm1lUomH+yYBWsoDJvdLGevQtOM=", 920000017));
         return var10;
      } else {
         Recovered_1d.Evaluation var12 = this.evaluate(var11, var2, var3, var5, var8);
         var10.candidates = var12.text;
         if (var12.best == 0) {
            var10.reason = var12.why;
            this.count(S.d("Ae6INTcL4tLYzQMEgfQHpTDI", -1213842793) + var12.whyKey);
            return var10;
         } else {
            var11.selectUntil = var2 + var12.best;
            var11.selectUsedFor = var11.lastCounted;
            this.set(
               var1,
               var11,
               Recovered_1d.State.SELECT_WINDOW,
               S.d("nutFM0mpdNb8uxvexXplRA==", 874831204)
                  + var12.best
                  + S.d("sQVuxoAdKDJh5w==", -2058415346)
                  + (var12.best == 1 ? "" : S.d("KWQ=", 1717056992))
                  + S.d("2mkSk+MZ5loc+IB3IVc=", 1061537975)
                  + var12.why
            );
            this.count(S.d("fgLPxUBoen0+Mg==", 1516971012) + var12.best + S.d("1OAQDxxC+qoePg==", 922981026) + (var12.best == 1 ? "" : S.d("m5Y=", 2093273014)));
            var10.state = var11.state;
            var10.hold = true;
            var10.waitLeft = var12.best;
            var10.reason = S.d("9DQsArpYVdyJCRgpwLxZkmQWBpbEMGRa+kgnd6v7O/Y2pj86Sc6qX0A5kevE0A==", -1030264716)
               + var12.best
               + S.d("xpSbwe+cPVtWpQ==", 1629395413)
               + (var12.best == 1 ? "" : S.d("mYc=", 94989646))
               + S.d("sfWQBeNN", 1618364281)
               + var12.why;
            return var10;
         }
      }
   }

   private Recovered_1d.Evaluation evaluate(Recovered_1d.Target var1, int var2, double var3, double var5, int var7) {
      Recovered_1d.Evaluation var8 = new Recovered_1d.Evaluation();
      int var9 = Math.min(var1.intervalCount, 4);
      int var10 = this.feedbackDelay();
      StringBuilder var11 = new StringBuilder(S.d("3qfPXA==", -1524956186))
         .append(var10)
         .append(this.feedbackCount == 0 ? S.d("q7o=", -684809364) : "")
         .append(S.d("Zol24vZM", -396097509))
         .append(round2(var3))
         .append(S.d("uutQ8y/L", 171716717))
         .append(round2(var5 - var3));
      if (var9 < 2) {
         var8.why = S.d("PbHwdmhZZZV0fK+tAd8LPOO7oQJQWsxfu5wizqlUfb4uX9sA/wTjpfMpkFny95hVEOeL5A8MAri0m/Kq", -1864697992)
            + var9
            + S.d("ioNIYUOtBOHpM6ZjZX+TfHO5", 1263332139)
            + (var9 == 1 ? "" : S.d("WVk=", -24182389))
            + S.d("J3A=", -1176061663);
         var8.whyKey = S.d("UlRfQN4jE6RD9Oh+UuLv8ki7dmjyAcRJciw6KBNRfACOL6tVilFq9w==", 1189599743);
         var8.text = var11.append(S.d("fssNZ/8f", 282298818)).append(var8.why).toString();
         return var8;
      }

      int[] var12 = new int[var9];
      var11.append(S.d("8SXy/RoDFPq50A==", -2881075));

      for (int var13 = 0; var13 < var9; var13++) {
         var12[var13] = Math.max(1, var1.lastIncoming + Math.max(10, var1.intervals[var13]) - var2);
         var11.append(var13 == 0 ? "" : S.d("tuk=", -1211993716)).append(var12[var13]);
      }

      double var21 = 0.0;
      boolean var15 = false;
      var11.append(S.d("QdR0R1QZff6BxysR0Fs6M2oCjLE=", 373305870));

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
         var11.append(S.d("6IjmumRIFKg=", 247902968)).append(var16).append(' ').append(round2(var17));
         if (var17 > var21 + 0.5) {
            var21 = var17;
            var8.best = var16;
         }
      }

      if (var8.best > 0) {
         var8.why = S.d(
            "T1SR7K7tyykfXp4NtLu3iwF+GKofbC+xZJzIaY5clNv2l7nCKa/VPhduSYy+QVjXzunRUx5+JkZ4DAQzZ6LriRSlPxE6wLu2xEn7YZlyqf/BbTGS3S+E+QcWw4Vhi7LftENMvKhq0AtNo308iUHYmHENFHut/tNu7W3MolIEY8HYPIbyrpBpcIV3QSoS9kO+534=",
            499747372
         );
      } else if (!var15) {
         var8.why = S.d(
               "LddYOz40l2fyaN5+cVQPLeurf0yIW4qKnr1yDREwBb2gxtc+EW2fM6QjWTAX07cFjakRSrJSLDNs3rmCujpHTiHfEu83cHExXHERnXDsHLBliWBi9qf/HH8WYYXcovN9MYOxfvbC5OkA1awuF4CxGyrTHdh5l8v9XDnGFcA9zf/eJEL5Nlo=",
               -427307150
            )
            + var10
            + S.d("HlNVGPgFwSrkYptqkjPgmXnUPyIBT5pAEGSrBkOSWnwe4QSCSfsMnkm5mxuajEBq8kFm5QW3QPA2uLAu7zR3uxsxC7pi3+2NC00TFA==", -202527608);
         var8.whyKey = S.d("BX9Hpml5tKj/1M+rlorEKZGXKxK3z/IjMwKpUGbctJHg/dxRip76FyvT/uxbTC2MV5NMn3s8AgJVCltsdKByRA==", -339875157);
      } else {
         var8.why = S.d("DINAIDrwkIaAEDkZ/9uMRDunbcv/Pz71K3DMUTl7EtuHcp6o1Kqii0NUp74tQ60QLw23UCOcxvrzQA0V3TMx0KPsNas/OQ==", -1819291703);
         var8.whyKey = S.d("ibW7QXFftVKGx6D/PKg0dVwQxPujKj8pZuAmtClWEoZgGRJ41kg=", -1819011828);
      }

      var8.text = var11.append(S.d("jzEKRgTmgGkuWQ==", 430352501)).append(var8.best).toString();
      return var8;
   }

   public String sprintShadow(int var1, int var2, double var3, double var5, int var7, int var8) {
      Recovered_1d.Target var9 = this.targets.get(var1);
      Recovered_1d.State var10 = var9 == null ? Recovered_1d.State.NORMAL : var9.state;
      String var11 = var7 == 0
         ? S.d("KWaisTcp9CR4s6/ZX30zoxjsGB5heaGyuIYlAxIbqaMA5qBP2bfg0i2T6ukGRnI4", 2075985429)
         : S.d("/Uq5WUru2LCldLjft3iblPvyL6SJwX8IwwyTMwm8fdF6WCBv1kfoBEFKnsyyytBfyhfhLsuImo6RD+/F", -2062963319)
            + (
               var7 > 0
                  ? S.d("HD+RKxdQ6kSpk7IV3J8EpsN3j1uLc4OJ6PBDpLLY14AAo4hq", 1215790567) + var7
                  : S.d("KHxVzmZ09+vckKYkEYMJfxft+wxKSDcmIqR8Ub+tN9Y=", 366750745)
            );
      if (var7 == 0) {
         this.count(S.d("0Eq6Bo0g6mohheI79+9Fj2Dlio8yw4E9VoDXgB3XbwdezjPsdoLoCTp5", 1724218704));
         return var11 + S.d("nSQEu0kEjoJXBJBwwJOB3TQ0IiFatg==", 396937552);
      }

      if (var10 != Recovered_1d.State.TRADING) {
         this.count(S.d("ex8SzIaoMVxi2yRKkNs3tmz0TJ2DgVHub+VYtg==", 725538315) + var10);
         return var11 + S.d("PoYpi+cTYIupEUgpW4ep1mwSfC5rN3ktgsM=", 1980340034) + var10 + S.d("pZo=", -2073243365);
      }

      if (var7 < 0) {
         this.count(S.d("zQJYRAhBYYypnGC9BCCr0sX6Brhx9XKvC41F2dZBtFVsCg47qs0JyFAiyPhJyWLMXXE=", 1502939246));
         return var11 + S.d("nkq8FOcehxFyHt5arGwm5SdliWo7CTR3+zTWlyzZPTSDNT9NCkeBcAb48Ky8UrNJaCSZ33xb/mtfkRmtyOthX+2PXMOSUwRY", 1755111264);
      }

      if (var7 > Math.min(2, var8)) {
         this.count(S.d("g9p6v2J1Zu4crsJUGPlvwUa6r+ATm9e2zjTgUhnG3ViUqgpTsNQlJCu0GcLqTnf8blg1rS5ZZzTalMutRnwXG7jTbBN84aLmCfBHxabTmJJgZYjC", 1536992993));
         return var11 + S.d("q/zOwfzMVU+V9sLg0HhEdv3OUuoQjF7+F2SeLQDcNoNsZ30pN490hmqcPNhQ3hNwYWJSuk737+8aLYUTjsBkfRAdHVAv0IYN+S4=", 1514997982);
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

         var12 = S.d("/verXjipm2Kfpx2d08PXIqQQXbHn7SEZl4hJfzAYaVanNzqyGIIqNxCfUH6Z2CZIHQk=", -864432295)
            + var14
            + S.d("RaE=", -2038814387)
            + var13
            + S.d("SPB/oxL1Ol8lHR/x5D3jUQ==", -501113380);
      }

      this.count(S.d("w+ot7kMldvgEVskTq7EIJ7Z/T0z5uprHd7aL9IADBlMtTUxP9CY=", -990868245) + var7);
      var9.sprintShadowAt = var2;
      var9.sprintShadowWait = var7;
      return var11
         + S.d("3KLFSBsG6BNZ1PUAUzgK//M3CMNwRwjjpRbOzCvQ", 1723533468)
         + var7
         + S.d("9sMU5PoL3vsIbf/oHvC7hHGMDdK33p8JiXAf1Owluc62aTUo1kxeN0928dPME/iZeNc/PxEOZhrZiK9J8Y2BPbE5xrybhbEumlDBOA==", -1934082398)
         + var12
         + S.d("yyY=", -607607006);
   }

   public Recovered_1d.Score shadowScore(int var1, int var2, double var3, double var5, int var7, double var8, double var10, int var12) {
      Recovered_1d.Score var13 = new Recovered_1d.Score();
      Recovered_1d.Target var14 = this.targets.get(var1);
      int var15 = this.feedbackDelay();
      int var16 = var14 == null ? 0 : Math.min(var14.intervalCount, 4);
      int[] var17 = new int[var16];

      for (int var18 = 0; var18 < var16; var18++) {
         var17[var18] = Math.max(1, var14.lastIncoming + Math.max(10, var14.intervals[var18]) - var2);
      }

      StringBuilder var34 = new StringBuilder(S.d("cIVFurXxHlTJSHOfT+V3RBNYle57FQ==", -718610170))
         .append(round2(var8))
         .append('/')
         .append(round2(var10))
         .append(S.d("GX3aIjiG", -209770737))
         .append(var15)
         .append(S.d("DzAONjLBZJqRtTm5q9Fbm17cDM25Unm7cu0=", 123686327))
         .append(var7 < 0 ? S.d("mWA=", -48839425) : String.valueOf(var7));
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

         var34.append(S.d("qPwPXZvtfKI=", -622591193))
            .append(var23)
            .append(var23 == 0 ? "" : S.d("Css=", -1222994104) + round2(var24))
            .append(S.d("vOw97Q==", -1086607659))
            .append(round2(var26))
            .append(S.d("vxpDEQ==", -1696210511))
            .append(round2(var28))
            .append(S.d("0zBw8A==", -93031811))
            .append(round2(var30))
            .append(S.d("MAbJ3g==", -1522772911))
            .append(round2(var36));
         if (var23 == 0 || var36 > var21 + 0.1 && var36 > var19) {
            if (var23 > 0) {
               var13.best = var23;
            }

            var19 = Math.max(var19, var36);
         }
      }

      String var35 = var13.best == 0
         ? S.d("8BbjgR999m7SV2rCFTo=", 107146452)
         : S.d("m3r3I4JylwJzPQ==", -201534150) + var13.best + S.d("ic7SlLJ2IlJQp2KKPiht69/qJsHfcijvbiLnl0NElIc92g1XLN7Tt85n+JfQlh0BCJlqd1Ez", 1326195382);
      this.count(
         S.d("/qadxL/bZjqeYI+ENB4=", -1073572965)
            + (var13.best == 0 ? S.d("h3hmRt0StlpNxRyCCDI=", -479316988) : S.d("4D/kVSs0cG0WhaFBs3JUy+zNv9xBMA==", 180450423) + var13.best)
      );
      if (var13.best > 0 && var14 != null) {
         var14.sprintShadowAt = var2;
         var14.sprintShadowWait = var13.best;
      }

      var13.text = var34.append(S.d("SaWfvEm+4Ss=", -746659971)).append(var35).toString();
      return var13;
   }

   public String takeSprintShadow(int var1, int var2) {
      Recovered_1d.Target var3 = this.targets.get(var1);
      if (var3 != null && var3.sprintShadowAt != -536870912) {
         String var4 = S.d("TFKUWyHqhXi7Se4sE/pZjcY4fC9fwp0OXI8OOj3PkxnfSc+GWhKijvaTzcg/HPDSPMes9t83upk=", 236567601)
            + var3.sprintShadowWait
            + S.d("SqQJYpHXexHBhEDm", -1431155888)
            + var3.sprintShadowAt
            + S.d("IL8MWg==", 286522737)
            + (var2 - var3.sprintShadowAt)
            + S.d("MOhV5Ufv4r8WUeMaufptpsP3HEwK3g==", 661972036);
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
      return String.format(Locale.ROOT, S.d("sqhS9gvI2KU=", 427236656), var0);
   }

   public void tick(int var1, int var2) {
      this.tradeTicks = Math.max(10, var2);
      Iterator var3 = this.targets.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         Recovered_1d.Target var5 = (Recovered_1d.Target)var4.getValue();
         if (var1 - var5.lastEvent > 400) {
            var3.remove();
         } else if (var5.state != Recovered_1d.State.NORMAL && var1 - var5.lastEvent > this.tradeTicks) {
            this.set(
               (Integer)var4.getKey(),
               var5,
               Recovered_1d.State.NORMAL,
               S.d("2Ru0IUYy7GLL3Cnd/0sOvDbR1hxoKINcpnK9/xSywPORx6EnsocH2eg55rN+BDZ1rF+Z/9R8877nhxRZkUVK5D0o7dfnzP/avxcQjApUk0k=", 2124118944)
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
      public Recovered_1d.State state = Recovered_1d.State.NORMAL;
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
      Recovered_1d.State state = Recovered_1d.State.NORMAL;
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
