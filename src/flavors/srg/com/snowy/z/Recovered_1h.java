package com.snowy.z;

import com.snowy.auth.S;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class Recovered_1h {
   private static final int NONE = -536870912;
   private static final int MIN_INTERVAL = 10;
   private static final int MAX_INTERVAL = 30;
   private static final int HISTORY = 4;
   private final StringBuilder transitions = new StringBuilder();
   private final Map<Integer, Recovered_1h.Target> targets = new HashMap<>();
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
         return S.d("/ZCEwMlgHOROJDhrHaQ=", 1890695299);
      }

      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.stats.entrySet()) {
         if (var1.length() > 0) {
            var1.append(S.d("EFzR3g==", -395699680));
         }

         var1.append((String)var3.getKey()).append('=').append(var3.getValue());
      }

      this.stats.clear();
      return var1.toString();
   }

   private Recovered_1h.Target get(int var1, int var2) {
      Recovered_1h.Target var3 = this.targets.get(var1);
      if (var3 == null) {
         var3 = new Recovered_1h.Target();
         this.targets.put(var1, var3);
      }

      var3.lastEvent = var2;
      return var3;
   }

   private void set(int var1, Recovered_1h.Target var2, Recovered_1h.State var3, String var4) {
      if (var2.state != var3) {
         if (this.transitions.length() > 0) {
            this.transitions.append('\n');
         }

         this.transitions
            .append(S.d("c+Fi7SlccYbqYkW4How=", 850102853))
            .append(var1)
            .append(' ')
            .append(var2.state)
            .append(S.d("9K6opGj2Cro=", 1567436484))
            .append(var3)
            .append(S.d("dKr5OA==", -1583611070))
            .append(var4)
            .append(')');
         var2.state = var3;
         this.count(S.d("AWQT/2+KBwL3xzoPF6Rsvw==", -2090039419) + var3);
         if (var3 == Recovered_1h.State.COUNTER) {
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

   public Recovered_1h.State state(int var1) {
      Recovered_1h.Target var2 = this.targets.get(var1);
      return var2 == null ? Recovered_1h.State.NORMAL : var2.state;
   }

   public void attackSent(int var1, int var2, boolean var3) {
      Recovered_1h.Target var4 = this.get(var1, var2);
      var4.lastOut = var2;
      if (var3) {
         var4.lastCounted = var2;
         var4.confirmedSinceCounted = false;
      }
   }

   public void flinch(int var1, int var2, boolean var3) {
      Recovered_1h.Target var4 = this.targets.get(var1);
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
            this.count(S.d("w4XYYPEIwEWLoHpIRZ1QAM6XPMnO0v+CwiNdsQ==", 537957624));
         }

         if (var4.inARow >= 2 && var4.fromCounter) {
            var4.fromCounter = false;
            this.count(S.d("M+fMepEmbRvou/213Y/sIbdbW7VbMXpZklJ0FsxDQpvgski3d0VcQyiqdpBwXA==", 720473976));
         }

         if (var4.inARow < 2 || var4.lastIncoming != -536870912 && var4.lastIncoming >= var4.lastConfirmed) {
            if (this.recent(var4.lastIncoming, var2)) {
               this.set(
                  var1,
                  var4,
                  Recovered_1h.State.TRADING,
                  S.d("Q2immSATRqnocj4W6/9wf3EYwGtvwkYHRV7Y64mop7H4fpKLAOX/NQRAvQjId8j+kuesZXEcWdXYV7cZCwT44pcSD37u5MdDrcNYGdcF", -1455362105)
               );
            }
         } else {
            this.set(
               var1,
               var4,
               Recovered_1h.State.COMBO_ADVANTAGE,
               var4.inARow
                  + S.d(
                     "MA0jbLeTYyHpVJdBBat89E5bl/CnqwvO187g9Tq0zn1HziisEKeBdHDU+Kzm8jO/Odiql6+gxfjNbCyeB06o2Kfub76I/EZSM2wt1wlImrtxYrnvz8MODfiOcZw=", 1497522377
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
            Recovered_1h.Target var8 = this.targets.get(var7);
            if (var8 != null
               && this.recent(var8.lastConfirmed, var2)
               && var8.state != Recovered_1h.State.TRADING
               && var8.state != Recovered_1h.State.SELECT_WINDOW) {
               var8.lastEvent = var2;
               this.set(
                  var7,
                  var8,
                  Recovered_1h.State.POSSIBLE_TRADE,
                  S.d(
                     "B40/Q4+F6hgdHGVoUukVRUyBKpqqPuhXCRyrmJEUuM4TeKBpm0/+pcEmdn3e+MbY4N3QVpC3/AXTNex9512Ig5e4Dx96Kei7Mset0hhd5XVl43NmMEmwdf6yNnhj440pzYBgNg==",
                     1330386281
                  )
               );
            }
         }
      } else {
         Recovered_1h.Target var4 = this.get(var1, var2);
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
         if (var4.state == Recovered_1h.State.SELECT_WINDOW) {
            this.set(
               var1,
               var4,
               Recovered_1h.State.COUNTER,
               S.d(
                  "++WwYHEWOrxAEvFCg/S9c/kBdIiBVKeQha7bbUzmfiZ4xM2glJBwU1BL2XODEl0PkOF4+Bd8VH+dcmjtj8G0Lzzzf8xmZ/OhjKRfgOsqle6TAwlwNtYICL7Ec+jiy8sQQOo=",
                  1230640429
               )
            );
         } else if (this.recent(var4.lastConfirmed, var2)) {
            this.set(
               var1,
               var4,
               Recovered_1h.State.TRADING,
               var4.state == Recovered_1h.State.COMBO_ADVANTAGE
                  ? S.d("7lMBZlDhkUUKafy0zxqkdcwCS6nqp8TNpXiKoTT2l/T/AGl5qP+3KQ==", 712254240)
                  : S.d("Cu1cn4L85sIJN2+YzVPdF4mZCTl/AVmiKXc=", 60283069)
            );
         }
      }
   }

   public Recovered_1h.Decision decide(int var1, int var2, double var3, double var5, boolean var7, int var8, boolean var9) {
      Recovered_1h.Decision var10 = new Recovered_1h.Decision();
      Recovered_1h.Target var11 = this.targets.get(var1);
      var10.state = var11 == null ? Recovered_1h.State.NORMAL : var11.state;
      if (var11 == null) {
         var10.reason = S.d("TgnHeSFFXbTkkU0LUBxRY/6TEfxTuGhXl4wNo9ZzEysjR5CS1CBqgQ==", -1240298472);
         this.count(S.d("g9O50Ezci5NOjPlIwAEqNZeHAn+doYojkR/3flkStEMXlCjg2KdG8sJFk5bqfYiztWE=", 136936348));
         return var10;
      }

      if (var11.state != Recovered_1h.State.SELECT_WINDOW) {
         this.count(S.d("GjJQVjjt4IvD/qSaNeMhzlt1x45a0IyHF4yB+Fk4yAc9ww==", 1916963662) + var11.state);
      }

      if (var11.state == Recovered_1h.State.SELECT_WINDOW) {
         if (var7) {
            this.set(
               var1,
               var11,
               Recovered_1h.State.COUNTER,
               S.d(
                  "uyRjOtW36JHUiGqtZ/1xBVCTvJw+1sQfWg3IrHMeAlZYVLsV7yd1b/bobq9Qy1Iuo6oybC0YfBfkx0Z0EAIRCOVRWj74vkxZuKxCr/4wDrqFOUgnkJvy46V+5w0/WB9kEmg=",
                  -974974576
               )
            );
            var10.state = var11.state;
            var10.reason = S.d("t7H58Y3bjCHTnqgO3q51dOZzW911zFNj+uOXCnlFB7sB5mjtuRH/Fb5TK2eLjWYWpH20aN/PXOc=", -2106498074);
            return var10;
         } else if (var2 >= var11.selectUntil) {
            this.count(S.d("stX9fn1/kmN0IZr0qnPZMahreEMuD6U5NcP307/ZDLq7ajRW00wbEMqgN3emijyo2yK0u7kw+7D7QkzyqTXMzdbP", -2137072497));
            this.set(var1, var11, Recovered_1h.State.TRADING, S.d("Pk5wYtOZ4kx2z7aa40eFRvlVNZpgicSQcMeTlDv+4OfAPqTTy8pjDm317+tMcJKr6q64IkAB4V1SQA==", 1487851));
            var10.state = var11.state;
            var10.reason = S.d("cgmMkz523LQ4o3gXr5Y8wOQKwco7M42usqvfcshO3KsuS2PLtiZHpGQNzx84WQ==", -2015654975);
            return var10;
         } else {
            var10.hold = true;
            var10.waitLeft = var11.selectUntil - var2;
            var10.reason = S.d("b9w4JVQNMF1yHbFAw4/SQR2rOYrgE5mkzlGe3f09lgmv2QxQnXzCfb9kXjU+4g==", -294260538)
               + var10.waitLeft
               + S.d("GuH8fA9VOV+6ag==", -1567237502)
               + (var10.waitLeft == 1 ? "" : S.d("jq8=", 2124615923))
               + S.d("EnUkH/u6WA/g+UJ/", -1667415952);
            return var10;
         }
      } else if (var7) {
         var10.reason = S.d("750guK3ym9kBiQHnVBFpgFj0PkEgN3o/6ykZ3XdcUxFq/OtFHTwmGnC8X3cTafpTYNJXEo6Ta6t/c/s+QxpqSfbd", -1179048524);
         if (var11.state == Recovered_1h.State.TRADING) {
            this.count(S.d("hBkh93VsfSbKp7rw/xHbUgSSpGxc+EP/qadwQHpOdEODUwRV9e1kmi+/aCOhXbSY3bD7F4uII/A=", -814984825));
         }

         return var10;
      } else if (var11.state == Recovered_1h.State.COUNTER) {
         this.set(var1, var11, Recovered_1h.State.TRADING, S.d("8iU1gykcACmz9FA6qGyxySGNz8fz7XD1", -1899194148));
         var10.state = var11.state;
         var10.reason = S.d("vOv4IzZWdF2jpZ/507c=", 960865754);
         return var10;
      } else if (var11.state == Recovered_1h.State.COMBO_ADVANTAGE) {
         var10.reason = S.d("q03akEAglNhUMynhy1L5OCvw29p54n7nGt++3YLfmUKwHngTqfE7BDhUnpsXJoyj", -971229723);
         return var10;
      } else if (var11.state != Recovered_1h.State.TRADING) {
         var10.reason = var11.state == Recovered_1h.State.POSSIBLE_TRADE
            ? S.d("cs9VSIkjb6LQUfacbZoVPzoC6uq7wt7Lm/isA6gdxDoE3oJsGVC+gUJCtpYKol8i/nB/xnWGwD3oSlhjmucJnSZuBLs=", -1021857174)
            : S.d("4sU2AIgb270R9Yb2/uBbPChJsP9FPQ==", 1926556393);
         return var10;
      } else if (var8 <= 0) {
         var10.reason = S.d("s6AhctUvqg5RhhAZxHSSSDrAsEx2+78vk12+ji4UJfUKgLN4jDulw+tQ4pVjDQ==", 1640331555);
         this.count(S.d("gIfZ5I7mIaqiPsSezZjo8Qkz/vYUm3FRzXgPq683BPmLa0AdLIXZM5n6AvrjBgfxymb2IUMg", 1628542271));
         return var10;
      } else if (var11.selectUsedFor == var11.lastCounted) {
         var10.reason = S.d("44+wMCwMX3Rf/fF11ylck0JRXA3DQfSpzsRIuqZE4vARgtzgvcrHsvZrdAnYIETEMSWK5owm9ef8pu0eXzFkuJo6Nz+8Dc6J", 1636985876);
         this.count(S.d("QwDgK2xMWh6PeXXGbpDVzp1IfzGnH/sBGeZU8TjbxBtAs6yBUA9rTMIl0PY/rrYv4S2GC2ynlDTyMzC6rbZryO8+BrXFB5G7YUI=", -1294989632));
         return var10;
      } else if (!var9) {
         var10.reason = S.d("HzQhyCxKJ3mTv+Qjnp4fchquDcBlNeZKo3IAS4Rmse4p5lUOg9ihzyjLuT3FF4U/R6KKOH9vLm1KDg==", 1180622933);
         this.count(S.d("ksyo1oGyga7hu+ond72D2RS+seu6ooBKkZX+ugLR8xlBUeF0Ka0=", 949029899));
         return var10;
      } else {
         Recovered_1h.Evaluation var12 = this.evaluate(var11, var2, var3, var5, var8);
         var10.candidates = var12.text;
         if (var12.best == 0) {
            var10.reason = var12.why;
            this.count(S.d("9DMoofyKwV3Cv4sS3Fa39G4L", -1905522892) + var12.whyKey);
            return var10;
         } else {
            var11.selectUntil = var2 + var12.best;
            var11.selectUsedFor = var11.lastCounted;
            this.set(
               var1,
               var11,
               Recovered_1h.State.SELECT_WINDOW,
               S.d("FIUen8h/Bb+qvWyHbJi4Pw==", 285567290)
                  + var12.best
                  + S.d("wGIl4AL1HMX5hA==", -61527896)
                  + (var12.best == 1 ? "" : S.d("cDg=", 1099747816))
                  + S.d("HZ4v6dm1BxglLmWlbN0=", -204679141)
                  + var12.why
            );
            this.count(
               S.d("S0E29CY1zB+lRQ==", 1317380730) + var12.best + S.d("KW8Mf/WL9j6Yxw==", 1222878467) + (var12.best == 1 ? "" : S.d("pMs=", -2002197502))
            );
            var10.state = var11.state;
            var10.hold = true;
            var10.waitLeft = var12.best;
            var10.reason = S.d("hvEONC6TGtLSLpn28Nw39a08zjFO6EKYen22qN4BabqZYR/SuDBp5P7ce8gGRQ==", 669543143)
               + var12.best
               + S.d("JSxF7uOOinYBxA==", -751126208)
               + (var12.best == 1 ? "" : S.d("mRc=", 1390768322))
               + S.d("rV3jpB4j", 341117572)
               + var12.why;
            return var10;
         }
      }
   }

   private Recovered_1h.Evaluation evaluate(Recovered_1h.Target var1, int var2, double var3, double var5, int var7) {
      Recovered_1h.Evaluation var8 = new Recovered_1h.Evaluation();
      int var9 = Math.min(var1.intervalCount, 4);
      int var10 = this.feedbackDelay();
      StringBuilder var11 = new StringBuilder(S.d("4YtgHg==", -236450333))
         .append(var10)
         .append(this.feedbackCount == 0 ? S.d("760=", 172683135) : "")
         .append(S.d("8chSiVyv", 1173363385))
         .append(round2(var3))
         .append(S.d("F608vAi1", 1820148042))
         .append(round2(var5 - var3));
      if (var9 < 2) {
         var8.why = S.d("0h+r5G49TtyT7IG84demSnIWwq6Fg3As9oPwbbFwXTGbcibwlOuN+2sP4UWGzN5usT3ujiMAbmeJeNYR", 738795054)
            + var9
            + S.d("WWst/B0AradVANvrhFuqmLGR", -1056261076)
            + (var9 == 1 ? "" : S.d("MlQ=", 1296006265))
            + S.d("iek=", -1089767461);
         var8.whyKey = S.d("LmKWA+PqgcuG4lLsyx+UuLe10qgzCdGQ8vOWGachequXrP/VDAjEWw==", 1849752217);
         var8.text = var11.append(S.d("eD2QI+pM", -1120661928)).append(var8.why).toString();
         return var8;
      }

      int[] var12 = new int[var9];
      var11.append(S.d("i/SUynt4Q7SiHA==", 1576092113));

      for (int var13 = 0; var13 < var9; var13++) {
         var12[var13] = Math.max(1, var1.lastIncoming + Math.max(10, var1.intervals[var13]) - var2);
         var11.append(var13 == 0 ? "" : S.d("Td0=", -592388970)).append(var12[var13]);
      }

      double var21 = 0.0;
      boolean var15 = false;
      var11.append(S.d("obELaAep21OMOJX9elhZkyWsThM=", -177028907));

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
         var11.append(S.d("R9lsSW2dGrE=", 199634304)).append(var16).append(' ').append(round2(var17));
         if (var17 > var21 + 0.5) {
            var21 = var17;
            var8.best = var16;
         }
      }

      if (var8.best > 0) {
         var8.why = S.d(
            "ClmV7JFbtOXjOixqIr2/F5rxVbCDpD1JUJVgS6wUYohmm69LBwy1TWFBu/43vCkkZVrg4OMEoRsqzf+bswwtFP8j3cMkYWGqfGS9Im5YMGiJCBLcpOxfJRa0tJATpbkBpQhkFUDFPd1TGiUeQ0aVGHVyN11rsAx6Vkbdr6H1ot02snx9XBOogEcukVOnJ6tOg6o=",
            1660085399
         );
      } else if (!var15) {
         var8.why = S.d(
               "tehTrXaYLMZetj6PwMCeVwx8moD5HAvfRGt42JxeBYqdX77P2lJQ4ytYGJ73etDgaEssF8pZEtuFeFU5aZUByOhkRsxO2h5JGJvc2qzYjpqyhLZO9gi6b1dfMW5Z7nAvbSQDgl1F5A4GM7S/JffUfhVMkC8eY5FwnMlPc1ibe+Eiyv1fiDQ=",
               -837015766
            )
            + var10
            + S.d("6pAP50aittwoPEJrv2Ln/Wf3rsSvEgig3ZWZQxlpkJLrLlXqd02OXFzvJ595IyUkvSiE9vuMWTHDMYE4jwQc3JlyCwzZQzZbJfyFSA==", 761346254);
         var8.whyKey = S.d("Dz80zjV2ybfng37HGydPXc9A4CNGuVqEP/eUmYw0WJmJrbuypybhuRRs648ovnhkuunE/bProf5iXLUw9yxQvA==", -816657629);
      } else {
         var8.why = S.d("dYaHvYmThBVG+0mMYSReDF9TbDZbxMgNjGLBYeyknQ0D5PAa0eluK+GqfJDyQYUE68ZQ7/dYCyRRw/3MiNKbUKR4ibSDwg==", -638771032);
         var8.whyKey = S.d("lvBLQq4XRGw077ynl3Jcmi2Tvx7lj8bF+I3UqdopI1FWBfUGuNw=", -1708812725);
      }

      var8.text = var11.append(S.d("tA9gtLe6/Rtybw==", -1857449391)).append(var8.best).toString();
      return var8;
   }

   public String sprintShadow(int var1, int var2, double var3, double var5, int var7, int var8) {
      Recovered_1h.Target var9 = this.targets.get(var1);
      Recovered_1h.State var10 = var9 == null ? Recovered_1h.State.NORMAL : var9.state;
      String var11 = var7 == 0
         ? S.d("u3rkXr8hGrVh2PZDcksDOYs1N/ochcB43CBjv383IglRG3FXXaGskG0sVAyyfxol", -231597675)
         : S.d("33/Dae7XHB3/c7jmh2pV6cOD2rZ+LTo1fy7cWysyb1Uc9lMIGGH5t3z3T646h/BaNaG9Xq9Oxd63/RcJ", 1805919276)
            + (
               var7 > 0
                  ? S.d("DBdc2TacWvP0ztimso6T10XbSVm1tD/tym0hw1QSV6R8NFq9", 147887266) + var7
                  : S.d("pIAFjqXp4rkF9Ik27nhUvaxGnb237GLFhIhRc4WQUlo=", -692463372)
            );
      if (var7 == 0) {
         this.count(S.d("eGB/lyqcvDA5g2kRL9d4NkmylRYuVlLHqL92YiHQK6TP6rcoOtlCJsd2", -1621033965));
         return var11 + S.d("EmQNwUbRB8diwf0+Ks3jQ0DfcifeMA==", -1544290274);
      }

      if (var10 != Recovered_1h.State.TRADING) {
         this.count(S.d("x2W8XePVzbtbZqOYIySFM5n/UbsXQe8gkKzZ5Q==", -124897020) + var10);
         return var11 + S.d("zwaAie0TZr6YXBkjHbsj5wevJ8nYLct4PcM=", 1107313206) + var10 + S.d("EnI=", 1990829078);
      }

      if (var7 < 0) {
         this.count(S.d("tmZ5FhTvU68oaqKtlBhuN4kJJTGyHQq8ViXkwmoLqmIxAmTmD9KWEVPNAULC3s7G2B0=", -1979376373));
         return var11 + S.d("jp1jcIkhewjofAa2ESc5Tz/wFRNeUf4vM9sDZkdgCyn2LN/BGQfcIRqEUqS0h2KwGF0Rk88Gih9OpOhsjRkxmR8smm0afo44", -366275098);
      }

      if (var7 > Math.min(2, var8)) {
         this.count(S.d("vRZ83f1Wohd/jS2L/pLLyrfUDNmFdGvkhTH3Cwo1NELcBIQr8udT/Y58pia43E6daT96XXEu7okdGk9LiTmvA2PzjFcDn7oSX6dxEZBF1UBKr4k+", -1178682908));
         return var11 + S.d("UywsXFtUEEL9+F1ZwTjd2iNfUrOvuFdgz1BYMUIkX1GC7hdPEvRXQ5rLnXQBFWL3YRJbWu+PXCcuovyqKWC2VaU469U67HeyBpY=", -1763168276);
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

         var12 = S.d("G+EmhjXhncY6g2ajN2KkK2GqoVbjrLOdtzaPnr1vg67gJDd/s/s2o9LExQQRtr1QTK4=", 1624029209)
            + var14
            + S.d("8lE=", 528878608)
            + var13
            + S.d("GV3V/buwDLGVV1H9aM8SnQ==", 1912623294);
      }

      this.count(S.d("K+2B1VJH346RVJA91Q9qmGnld04Tje6nI32y5hAyuh6Hsmy/F2M=", -289268093) + var7);
      var9.sprintShadowAt = var2;
      var9.sprintShadowWait = var7;
      return var11
         + S.d("RCk3/35tU3ZqU2y9K72ZvD1ehdCoHkbCI/I6IvIc", 1990831178)
         + var7
         + S.d("T8uZFS6cC6kR6Ui/Jegkz4CMMABZUabk/iFB1PwphNcvAUhplrJYhD0oDtB1yDS9tCo31Hq5oTpGSvwB8EST4MPaoJc2mkgC9dA56w==", 1624577169)
         + var12
         + S.d("u7E=", 2095346010);
   }

   public Recovered_1h.Score shadowScore(int var1, int var2, double var3, double var5, int var7, double var8, double var10, int var12) {
      Recovered_1h.Score var13 = new Recovered_1h.Score();
      Recovered_1h.Target var14 = this.targets.get(var1);
      int var15 = this.feedbackDelay();
      int var16 = var14 == null ? 0 : Math.min(var14.intervalCount, 4);
      int[] var17 = new int[var16];

      for (int var18 = 0; var18 < var16; var18++) {
         var17[var18] = Math.max(1, var14.lastIncoming + Math.max(10, var14.intervals[var18]) - var2);
      }

      StringBuilder var34 = new StringBuilder(S.d("TqjPwQq79HPYvNKiozNqgI4rT5On/Q==", 557886600))
         .append(round2(var8))
         .append('/')
         .append(round2(var10))
         .append(S.d("K2SRP64u", 1361972226))
         .append(var15)
         .append(S.d("vl+2VoaOTKUXriv/XdS/hRQvNnMFnotdcwo=", -1088932366))
         .append(var7 < 0 ? S.d("rZk=", 30277449) : String.valueOf(var7));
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

         var34.append(S.d("VuzpELR7leE=", 1208708784))
            .append(var23)
            .append(var23 == 0 ? "" : S.d("Qvw=", 606752454) + round2(var24))
            .append(S.d("BxOdzw==", 2007636142))
            .append(round2(var26))
            .append(S.d("FkYJ7g==", 2051196023))
            .append(round2(var28))
            .append(S.d("0R/ZKA==", 721534292))
            .append(round2(var30))
            .append(S.d("tm407w==", -652798138))
            .append(round2(var36));
         if (var23 == 0 || var36 > var21 + 0.1 && var36 > var19) {
            if (var23 > 0) {
               var13.best = var23;
            }

            var19 = Math.max(var19, var36);
         }
      }

      String var35 = var13.best == 0
         ? S.d("AH9UG1/fcykxLpwWStM=", 669052640)
         : S.d("dEYqrnvh2LpwVQ==", -276180777) + var13.best + S.d("WJVf+vZzxNVkBdTlaN8o73W/bw/Y5j37ljyLbZsBEQ8mYkiXY2MTl42HWMM20cHascZbBHzJ", 700892483);
      this.count(
         S.d("FsVuw4u0Z0+0YO6Vkdg=", -1303980644)
            + (var13.best == 0 ? S.d("eJVVQx9oIWCc1WYhuSw=", 1873388350) : S.d("RAtKEgoX8vypZYYZx3DbDLxnQupeOA==", -2082623425) + var13.best)
      );
      if (var13.best > 0 && var14 != null) {
         var14.sprintShadowAt = var2;
         var14.sprintShadowWait = var13.best;
      }

      var13.text = var34.append(S.d("8Ep5gXfymUs=", 683495891)).append(var35).toString();
      return var13;
   }

   public String takeSprintShadow(int var1, int var2) {
      Recovered_1h.Target var3 = this.targets.get(var1);
      if (var3 != null && var3.sprintShadowAt != -536870912) {
         String var4 = S.d("+iu8PAUFZ2gmwtzTTNTS5k9CricJKqu0zyF+bFNMfe4HDAZreh+fL69Za29p4+M/WltvkFW0Gps=", 202951126)
            + var3.sprintShadowWait
            + S.d("whkrnBXe/YH5olDo", -768441531)
            + var3.sprintShadowAt
            + S.d("7MPm6Q==", 1878104720)
            + (var2 - var3.sprintShadowAt)
            + S.d("77/zl1VYnrp/TamEJqnoIzzQ1u/CUA==", -986864583);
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
      return String.format(Locale.ROOT, S.d("QTBALOE4PS8=", -369415503), var0);
   }

   public void tick(int var1, int var2) {
      this.tradeTicks = Math.max(10, var2);
      Iterator var3 = this.targets.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         Recovered_1h.Target var5 = (Recovered_1h.Target)var4.getValue();
         if (var1 - var5.lastEvent > 400) {
            var3.remove();
         } else if (var5.state != Recovered_1h.State.NORMAL && var1 - var5.lastEvent > this.tradeTicks) {
            this.set(
               (Integer)var4.getKey(),
               var5,
               Recovered_1h.State.NORMAL,
               S.d("QEDhw9VIs4YylmxTw/cd9KLaF81oXmlPicoetISTFZueS4rnMJEt+xpn5skbIIIslmvtqGCStUqqUNO1MTd/at3PQcOKyABqJizXENkC/wE=", 1666832566)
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
      public Recovered_1h.State state = Recovered_1h.State.NORMAL;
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
      Recovered_1h.State state = Recovered_1h.State.NORMAL;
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
