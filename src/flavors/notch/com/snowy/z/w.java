package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class w {
   private final ave mc = ave.A();
   private final p mod;
   volatile boolean enabled;
   private int status = -1;
   private int step;
   private int tpAimingTicks;
   private int attackingTicks;
   private int chestTicks;
   private int lastFavorite = -1;
   private String lastPoolMap;
   private int pagesTurned;
   private static final int MAX_PAGES = 6;
   private int stopLookingNOW;
   private boolean emptyLobbyStep;
   private boolean emptyLobbyCompleted;
   private float serverYaw;
   private float serverPitch;
   private boolean clickedMap;
   private boolean waiting;
   private long lastItemSwitch;
   private long lastAction;
   private long lastUpdate = System.currentTimeMillis();
   private long lastAttack = System.currentTimeMillis();
   private final aui spawnPoint = new aui(-38.0, 72.0, 0.0);
   private final Map<String, aui> queueingCache = new HashMap<>();
   private final int aimDelay = 500;
   private static final long GIVE_UP_MS = 25000L;
   private static final long MISSING_MS = 1500L;
   private static final long SELECTOR_OPEN_MS = 3000L;
   private static final int SELECTOR_TRIES = 2;
   private long startedAt;
   private long missingSince;
   private int selectorAttempts;
   private final Deque<Object[]> timedCommands = new ArrayDeque<>();

   w(p var1) {
      this.mod = var1;
   }

   private int selectMode() {
      return this.mod.selectMode();
   }

   private boolean goToEmptyLobby() {
      return this.mod.goToEmptyLobby();
   }

   void enable() {
      this.enabled = true;
      this.step = 0;
      this.tpAimingTicks = 0;
      this.attackingTicks = 0;
      this.chestTicks = 0;
      this.stopLookingNOW = 0;
      this.clickedMap = false;
      this.emptyLobbyStep = false;
      this.emptyLobbyCompleted = false;
      this.waiting = false;
      this.lastUpdate = System.currentTimeMillis();
      this.lastAttack = System.currentTimeMillis();
      this.lastItemSwitch = 0L;
      this.lastAction = 0L;
      this.timedCommands.clear();
      this.startedAt = System.currentTimeMillis();
      this.missingSince = 0L;
      this.selectorAttempts = 0;
      this.pagesTurned = 0;
      if (this.mc.h != null) {
         this.serverYaw = this.mc.h.y;
         this.serverPitch = this.mc.h.z;
      }

      p.printMessage(S.d("A2/kDIRTzxduuBwnV2cfKr9trcMKrsgPI2TaRc4N9346bfpogHMuj/LcqBJbfOsw", -1928735183));
      this.step = -1;
   }

   void disable() {
      this.enabled = false;
      this.step = 0;
      this.tpAimingTicks = 0;
      this.attackingTicks = 0;
      this.chestTicks = 0;
      this.waiting = false;
      this.clickedMap = false;
      this.emptyLobbyStep = false;
      this.emptyLobbyCompleted = false;
      this.timedCommands.clear();
      p.printMessage(S.d("l9NIi6XEccVaAL5QSHRnhGwXGgNdpruR97jy4WLp8wpQ3COoKkRt2vVUh0i+h/sJ", 731881037));
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (this.enabled && this.mc.h != null && this.mc.f != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.startedAt > 25000L) {
            p.printMessage(
               S.d("DtNSTehQB/W1c+IyGMEhGmdgPY3Me5tSgwpLYuAL91V7uD4fliXGWMp3b6xXcIj5KakYZDuL0VMV/QAokFQ9bhBd6DC6Oy6otbPsgKuTT9xQYyAJFEwRnA==", 1021421487)
            );
            this.disable();
         } else {
            this.sendDueCommands(var2);
            this.status = p.bedwarsStatus();
            bew var4 = this.mc.h;
            this.chestTicks++;
            if (this.mc.m instanceof ayr) {
               ayr var5 = (ayr)this.mc.m;
               xi var6 = var5.h;
               if (var6 instanceof xo) {
                  xo var7 = (xo)var6;
                  String var8 = var7.e().f_().c();
                  if (var8.equals(S.d("huIB4mE6ZB87CfmUcRuhhjKTTzQru8l7heE=", -785802950))) {
                     this.step = 2;
                     this.lastUpdate = var2;
                  } else if (var8.equals(S.d("JLNliblsRRhbUGFN+jgCQCNd", -1378638425) + this.getArmorStandName())) {
                     this.step = 3;
                     this.lastUpdate = var2;
                  } else if (var8.contains(S.d("w5QRC8Y3m2Eu6ENorIclvFOXpP8Cjy6HMZmLIQ==", -1299643245)) && this.emptyLobbyStep && !this.emptyLobbyCompleted) {
                     this.handleEmptyLobbySelection(var2, var7);
                     return;
                  }
               }
            } else if (this.step > 1 && this.mc.m == null) {
               this.step = 1;
               this.lastUpdate = var2;
            }

            this.executeStep(var2, var4);
         }
      }
   }

   private void sendDueCommands(long var1) {
      while (!this.timedCommands.isEmpty() && var1 >= this.timedCommands.peekFirst()[0]) {
         p.sendAsPlayer((String)this.timedCommands.pollFirst()[1]);
      }
   }

   private void executeStep(long var1, wn var3) {
      switch (this.step) {
         case -1:
            this.step = 0;
            this.executeStep0(var1);
            break;
         case 0:
            this.executeStep0(var1);
            break;
         case 1:
            this.executeStep1(var1, var3);
            break;
         case 2:
            this.executeStep2(var1);
            break;
         case 3:
            this.executeStep3(var1);
      }
   }

   private void executeStep0(long var1) {
      this.lastAttack = 0L;
      this.step++;
      this.waiting = true;
      this.lastUpdate = var1;
      if (this.status >= 2) {
         if (this.status == 3) {
            return;
         }

         this.timedCommands.clear();

         for (int var3 = 0; var3 < 5; var3++) {
            this.timedCommands.addLast(new Object[]{var1 + var3 * 150L, S.d("F+hcg8kNmf256Q==", -1088346683)});
         }

         this.sendDueCommands(var1);
      } else if (this.status == 1) {
         p.sendAsPlayer(S.d("lp0xm9PnSrrxmWjm", -2125984052));
      } else {
         p.sendAsPlayer(S.d("dqjxqbPhqD2ll6AcapTs8A==", 1955259659));
      }
   }

   private void executeStep1(long var1, wn var3) {
      if (this.enabled) {
         if (this.waiting) {
            double var4 = var3.e(this.spawnPoint.a, this.spawnPoint.b, this.spawnPoint.c);
            if (var1 - this.lastUpdate > 3000L) {
               this.step--;
               this.waiting = false;
               return;
            }

            if (var4 > 9.0) {
               return;
            }

            this.waiting = false;
            this.tpAimingTicks = 0;
         }

         if (this.goToEmptyLobby() && !this.emptyLobbyStep) {
            zx var17 = var3.bA();
            if (var17 != null && registryName(var17).contains(S.d("CM8Sm5q9ySXL11nA3LTr6Atvhesh0Q==", 619278543))) {
               long var20 = var1 - this.lastItemSwitch;
               if (var20 >= 300L) {
                  long var21 = var1 - this.lastAction;
                  if (var21 >= 200L) {
                     this.mc.h.a.a(new ja(var17));
                     this.emptyLobbyStep = true;
                     this.lastAction = var1;
                     this.selectorAttempts++;
                  }
               }
            } else if (var1 - this.lastItemSwitch >= 300L) {
               int var19 = hotbarSlot(var3, S.d("4qTAhmAmfqxnkivteMCS0YCwLtSZog==", -1160384221), 8);
               if (var19 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     p.printMessage(
                        S.d(
                           "NKcAgn6svBVL+mdiftegRTG98PMLVuDNfokbKst3r2NLWViFkaFeHeHx1OlWxX8Nl/eMl3NPMQS5nXBvqyTF3uY4TTT4PdA/+FZTwVf+jWbvYe4wDlkjTFgvba3MIvu/OvQPFaywxnK2OaobaQg31ntNqdgD3Nr4LTjy/KFZbMm+6yiGlECWgCP8UwPU4y4mrhPg7Q==",
                           323276450
                        )
                     );
                     this.emptyLobbyStep = true;
                     this.emptyLobbyCompleted = true;
                     this.missingSince = 0L;
                  }
               } else {
                  this.missingSince = 0L;
                  var3.bi.c = var19;
                  this.lastItemSwitch = var1;
                  p.printMessage(S.d("u3wHByaOrwv5cAu/trcc1nuN2DvryqvOjFn/M9bfBbiVFDDA0uS4QJD0VU4=", -1379371450));
               }
            }
         } else if (this.goToEmptyLobby() && !this.emptyLobbyCompleted) {
            if (!(this.mc.m instanceof ayr) && var1 - this.lastAction > 3000L) {
               if (this.selectorAttempts >= 2) {
                  p.printMessage(
                     S.d(
                        "tD92Q/Qnsgzi3AnLKHOfH8UER50ZI7w4yAx39Puk0x43uvXbVIa3yqvBUZnXOWmAoslh1G3xN30ma9OYtWq/zIuK0Uu/znF51QeR6SDHrhmuaBb9Y28OE/RZlYG3lsesDV17QM64ggLK3tLVLoViow==",
                        -346234059
                     )
                  );
                  this.emptyLobbyCompleted = true;
               } else {
                  this.emptyLobbyStep = false;
               }
            }
         } else {
            zx var16 = var3.bA();
            if (var16 != null && registryName(var16).contains(S.d("XAZv2PmtxU0mDxmHH9Qvtm+N", -190756375))) {
               long var18 = var1 - this.lastItemSwitch;
               if (var18 >= 300L) {
                  pk var7 = this.findQueueingNPC();
                  if (var7 != null) {
                     aui var8 = new aui(var7.s, var7.t, var7.u);
                     float[] var9 = this.getRotations(var8);
                     int var10 = (int)Math.floor(this.serverYaw / 360.0);
                     float var11 = var9[0] + 360 * var10;
                     if (var11 < this.serverYaw - 180.0F) {
                        var11 += 360.0F;
                     } else if (var11 > this.serverYaw + 180.0F) {
                        var11 -= 360.0F;
                     }

                     float var12 = var11 - this.serverYaw;
                     float var13 = var9[1] - this.serverPitch;
                     if (--this.stopLookingNOW <= 0) {
                        float var14 = this.serverYaw + (Math.abs(var12) > 0.1 ? var12 : 0.0F);
                        float var15 = this.serverPitch + (Math.abs(var13) > 0.1 ? var13 : 0.0F);
                        var3.y = var14;
                        var3.z = var15;
                        this.serverYaw = var14;
                        this.serverPitch = var15;
                        if (var7.h(var3) < 9.0) {
                           this.tpAimingTicks = 0;
                           if (++this.attackingTicks > 3 && var1 - this.lastAttack > 2000L) {
                              this.mc.h.a.a(new in(var7, in.a.b));
                              this.lastAttack = var1;
                           }
                        } else {
                           this.attackingTicks = 0;
                           if (++this.tpAimingTicks > 10) {
                              if (var1 - this.lastAction < 100L) {
                                 return;
                              }

                              this.mc.h.a.a(new ja(var16));
                              this.lastAction = var1;
                              this.tpAimingTicks = 0;
                           }
                        }
                     } else {
                        this.attackingTicks = 0;
                        this.tpAimingTicks = 0;
                     }
                  }
               }
            } else if (var1 - this.lastItemSwitch >= 300L) {
               int var5 = hotbarSlot(var3, S.d("QLG+bPKaLxsMqU4+iOCW184D", 1207529564), 5);
               if (var5 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     p.printMessage(
                        S.d(
                           "looaSrJQT01woqqoQ8AfwF5Po8x4DwA2Tv90rwOZd2uZdKDar4y+TbIiHQTm3FSlvbNH9ASlrMpYn8hqGvs2Gxtjj83PizWg+fNTuCRuvL2ZV4fN6LAUdbBPazYIEFWXoRPua5zUjf4wOrNop5ULYa9W4WIC4HOSzuwc1gqz",
                           -1633260919
                        )
                     );
                     this.disable();
                  }
               } else {
                  this.missingSince = 0L;
                  var3.bi.c = var5;
                  this.lastItemSwitch = var1;
               }
            }
         }
      }
   }

   private void executeStep2(long var1) {
      if (this.enabled) {
         if (var1 - this.lastUpdate > 1500L) {
            this.step = 1;
         }

         if (this.mc.m instanceof ayr && this.chestTicks >= 6) {
            ayr var3 = (ayr)this.mc.m;
            if (var3.h instanceof xo) {
               xo var4 = (xo)var3.h;

               for (int var5 = 0; var5 < var4.e().o_(); var5++) {
                  zx var6 = var4.e().a(var5);
                  if (var6 != null) {
                     String var7 = var6.q();
                     if (var7 != null && var7.startsWith(S.d("KGSEqN80Ffkc03PSWZCDJ0XKxVsGRza5t7TdrA==", 1276536635))) {
                        if (var1 - this.lastAction < 400L) {
                           return;
                        }

                        this.mc.c.a(var4.d, var5, 0, 0, this.mc.h);
                        this.chestTicks = 0;
                        this.lastUpdate = var1;
                        this.lastAction = var1;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void executeStep3(long var1) {
      if (this.enabled) {
         if (var1 - this.lastUpdate > 2500L) {
            this.step = 1;
         }

         if (this.mc.m instanceof ayr && this.chestTicks >= 7) {
            ayr var3 = (ayr)this.mc.m;
            if (var3.h instanceof xo) {
               xo var4 = (xo)var3.h;
               if (var1 - this.lastAction >= 300L) {
                  List var5 = this.mod.maps();
                  if (!var5.isEmpty()) {
                     int var6 = this.poolMapSlot(var4, var5);
                     if (var6 >= 0) {
                        this.clickMap(var1, var4, var6, S.d("5SgIprvbtgkSuUn5t8em+g5R", 840017752) + a.a(var4.e().a(var6).q()));
                        return;
                     }

                     int var7 = slotNamed(var4, S.d("7ywS91Eb50cAL01iaRSfE1cA", 735824563));
                     if (var7 >= 0 && this.pagesTurned < 6) {
                        this.pagesTurned++;
                        this.mc.c.a(var4.d, var7, 0, 0, this.mc.h);
                        this.chestTicks = 0;
                        this.lastUpdate = var1;
                        this.lastAction = var1;
                        return;
                     }

                     p.printMessage(
                        S.d(
                           "cMg/NXtBFFjqSfkVTso7SHTQ2BnZnnbB7IQpUqDTGIEphpVugwwVoFMsPP9VOS+SDL3sBQ/qck9xTwCFUw1oC61jz4f9Ir87Y6BZLwWXwCdCBVFhb9LRcZSHpgppESSS+LYzEelXq5DfgBWuei+VtbrbN97+0/tspd0Pp4DSIUs+YM8KaO72xg==",
                           -209074543
                        )
                     );
                  }

                  ArrayList var11 = new ArrayList();
                  int var12 = 0;

                  for (int var8 = 0; var8 < var4.e().o_(); var8++) {
                     zx var9 = var4.e().a(var8);
                     if (var9 != null) {
                        String var10 = var9.q();
                        if (var10 != null) {
                           if (var10.startsWith(S.d("BAV1ew==", 1137556624))) {
                              var11.add(var8);
                           } else if (var10.startsWith(S.d("6SOEiPeX7qmIVJQBI063I3HE1hoEkGOs", 1972297659))) {
                              var12 = var8;
                           }
                        }
                     }
                  }

                  int var13;
                  if (var11.isEmpty()) {
                     var13 = var12;
                  } else {
                     int var14 = var11.indexOf(this.lastFavorite);
                     int var15 = var14 == -1 ? 0 : (var14 + 1) % var11.size();
                     var13 = (Integer)var11.get(var15);
                     this.lastFavorite = var13;
                  }

                  this.clickMap(var1, var4, var13, null);
               }
            }
         }
      }
   }

   private void clickMap(long var1, xo var3, int var4, String var5) {
      if (var5 != null) {
         p.printMessage(var5);
      }

      this.mc.c.a(var3.d, var4, 0, 0, this.mc.h);
      this.mc.h.n();
      this.clickedMap = true;
      this.lastUpdate = var1;
      this.lastAction = var1;
      p.printMessage(S.d("ENSnrkrR1vgjGtTdNvD0Wf41rsRZoD+s8XtFDTHoZiZ8Tnr6yy5q7jw3HFUZiw3egqqa8EuX2OMN4nD9KeFBUA==", 1150404488));
      this.disable();
   }

   private int poolMapSlot(xo var1, List<String> var2) {
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var1.e().o_(); var4++) {
         zx var5 = var1.e().a(var4);
         String var6 = var5 == null ? null : a.a(var5.q());
         if (var6 != null && !var3.containsKey(var6.trim().toLowerCase())) {
            var3.put(var6.trim().toLowerCase(), var4);
         }
      }

      int var8 = 0;
      if (this.lastPoolMap != null) {
         for (int var9 = 0; var9 < var2.size(); var9++) {
            if (((String)var2.get(var9)).equalsIgnoreCase(this.lastPoolMap)) {
               var8 = (var9 + 1) % var2.size();
            }
         }
      }

      for (int var10 = 0; var10 < var2.size(); var10++) {
         String var11 = ((String)var2.get((var8 + var10) % var2.size())).toLowerCase();
         Integer var7 = (Integer)var3.get(var11);
         if (var7 != null) {
            this.lastPoolMap = var11;
            return var7;
         }
      }

      return -1;
   }

   private static int slotNamed(xo var0, String var1) {
      for (int var2 = 0; var2 < var0.e().o_(); var2++) {
         zx var3 = var0.e().a(var2);
         String var4 = var3 == null ? null : a.a(var3.q());
         if (var4 != null && var4.contains(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void handleEmptyLobbySelection(long var1, xo var3) {
      if (var1 - this.lastUpdate > 3000L) {
         this.step = 1;
         if (this.selectorAttempts >= 2) {
            p.printMessage(S.d("9hY+HegMfn044gfn0wThVEcC/PlhAj/ChzKddYx8HKuIhJn/xi735u12T5efSl2yXszajc3FsKKupYwiY1eoY9iG30ib1/DO", -754071764));
            this.mc.h.n();
            this.emptyLobbyCompleted = true;
         } else {
            this.emptyLobbyStep = false;
         }
      } else if (this.chestTicks >= 8) {
         int var4 = -1;
         int var5 = -1;

         for (int var6 = 0; var6 < var3.e().o_(); var6++) {
            zx var7 = var3.e().a(var6);
            if (var7 != null) {
               boolean var8 = false;
               boolean var9 = false;

               try {
                  List var10 = var7.a(this.mc.h, false);
                  if (var10 != null) {
                     for (String var12 : var10) {
                        String var13 = a.a(var12);
                        if (var13 != null && var13.contains(S.d("J9nKLnVWQjA=", -1792402611))) {
                           var8 = true;
                           break;
                        }
                     }
                  }
               } catch (Exception var14) {
               }

               String var16 = var7.q();
               if (var16 != null) {
                  String var17 = a.a(var16);
                  if (var17 != null && var17.contains(S.d("HUbKwapH", 1929800324))) {
                     var9 = true;
                  }
               }

               if (var8) {
                  var4 = var6;
                  break;
               }

               if (var9 && var5 == -1) {
                  var5 = var6;
               }
            }
         }

         byte var15 = (byte)(var4 != -1 ? var4 : var5);
         if (var15 != -1) {
            this.mc.c.a(var3.d, var15, 0, 0, this.mc.h);
            this.mc.h.n();
            this.emptyLobbyCompleted = true;
            this.lastUpdate = var1;
         }
      }
   }

   private pk findQueueingNPC() {
      bew var1 = this.mc.h;
      String var2 = this.getArmorStandName();
      aui var3 = this.queueingCache.get(var2);
      if (var3 != null) {
         for (wn var5 : this.mc.f.j) {
            if (var5 != var1 && var5.e(var3.a, var3.b, var3.c) <= 4.0) {
               this.queueingCache.put(var2, new aui(var5.s, var5.t, var5.u));
               return var5;
            }
         }
      }

      pk var8 = null;

      for (pk var6 : this.mc.f.f) {
         if (var6 instanceof um && var6.e_().contains(var2)) {
            var8 = var6;
            break;
         }
      }

      if (var8 == null) {
         return null;
      }

      aui var10 = new aui(var8.s, var8.t, var8.u);

      for (wn var7 : this.mc.f.j) {
         if (var7 != var1 && var7.e(var10.a, var10.b, var10.c) <= 4.0) {
            this.queueingCache.put(var2, new aui(var7.s, var7.t, var7.u));
            return var7;
         }
      }

      return null;
   }

   private String getArmorStandName() {
      switch (this.selectMode()) {
         case 0:
            return S.d("uBXztwn4h0o=", 853927226);
         case 1:
            return S.d("chZdQwscMDryIwJ/Tlo=", -1866438149);
         case 2:
            return S.d("R+sV09lY4YhfT4yknjA=", 1385727850);
         case 3:
            return S.d("PGEQ5xLIfKPYTXqb40c=", 1444356276);
         default:
            return S.d("n4gG08Dk3zqZG3g4vrU=", 1987180855);
      }
   }

   private float[] getRotations(aui var1) {
      bew var2 = this.mc.h;
      aui var3 = new aui(var2.s, var2.t + var2.aS(), var2.u);
      double var4 = var1.a - var3.a;
      double var6 = var1.b - var3.b;
      double var8 = var1.c - var3.c;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
      float var13 = (float)Math.toDegrees(-Math.atan2(var6, var10));
      var12 = (var12 % 360.0F + 360.0F) % 360.0F;
      if (var12 > 180.0F) {
         var12 -= 360.0F;
      }

      return new float[]{var12, var13};
   }

   private static int hotbarSlot(wn var0, String var1, int var2) {
      zx var3 = var0.bi.a[var2];
      if (var3 != null && registryName(var3).contains(var1)) {
         return var2;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         zx var5 = var0.bi.a[var4];
         if (var5 != null && registryName(var5).contains(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private static String registryName(zx var0) {
      Object var1 = zw.e.c(var0.b());
      return var1 == null ? "" : var1.toString();
   }
}
