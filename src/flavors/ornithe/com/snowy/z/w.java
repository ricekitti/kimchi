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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_32974152;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_46053237;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_80147496;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_94816707.C_11587539;

final class w {
   private final Minecraft mc = Minecraft.m_20213497();
   private final q mod;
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
   private final C_94584382 spawnPoint = new C_94584382(-38.0, 72.0, 0.0);
   private final Map<String, C_94584382> queueingCache = new HashMap<>();
   private final int aimDelay = 500;
   private static final long GIVE_UP_MS = 25000L;
   private static final long MISSING_MS = 1500L;
   private static final long SELECTOR_OPEN_MS = 3000L;
   private static final int SELECTOR_TRIES = 2;
   private long startedAt;
   private long missingSince;
   private int selectorAttempts;
   private final Deque<Object[]> timedCommands = new ArrayDeque<>();

   w(q var1) {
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
      if (this.mc.f_28396371 != null) {
         this.serverYaw = this.mc.f_28396371.f_80130373;
         this.serverPitch = this.mc.f_28396371.f_03549461;
      }

      q.printMessage(S.d("SUU+6OL5gG3UUSj8nqs7UvXmtsP1R/Jp6g0b+Ce7+fO2OCVylO9oohdEFWJ15MjC", 235020074));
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
      q.printMessage(S.d("AniemhbP17z/8W0QA1pigHtMrHyHtHzsuRcg1W59BS+SFZZoUszrzNWoMck+7DNW", -461701604));
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (this.enabled && this.mc.f_28396371 != null && this.mc.f_26407825 != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.startedAt > 25000L) {
            q.printMessage(
               S.d("v2SyZ2wShpzylJO8q7/JHSp4wOO9aNLq9Z+tdujGRS/biQCGW/e3NJNirn0bLoVl7kvCYa+rkVsqxFBEbVLzfho5AYZh4MqfddCqqm9n6MkGpqlR6cxirg==", 768140798)
            );
            this.disable();
         } else {
            this.sendDueCommands(var2);
            this.status = q.bedwarsStatus();
            C_57778754 var4 = this.mc.f_28396371;
            this.chestTicks++;
            if (this.mc.f_70816363 instanceof C_80147496) {
               C_80147496 var5 = (C_80147496)this.mc.f_70816363;
               C_46053237 var6 = var5.f_76651046;
               if (var6 instanceof C_04419417) {
                  C_04419417 var7 = (C_04419417)var6;
                  String var8 = var7.m_95200425().m_33641726().m_30058393();
                  if (var8.equals(S.d("YiNAo4KBqmKd9toJQ/YefKKhCSrKow28Xzw=", -365476634))) {
                     this.step = 2;
                     this.lastUpdate = var2;
                  } else if (var8.equals(S.d("wV6Sx3lvFTciG71NQOLpU1Y8", 2144223642) + this.getArmorStandName())) {
                     this.step = 3;
                     this.lastUpdate = var2;
                  } else if (var8.contains(S.d("ryXpgDKpyYkDSVnquvs42UkFwYgYlthMN/hT4w==", 1455615353)) && this.emptyLobbyStep && !this.emptyLobbyCompleted) {
                     this.handleEmptyLobbySelection(var2, var7);
                     return;
                  }
               }
            } else if (this.step > 1 && this.mc.f_70816363 == null) {
               this.step = 1;
               this.lastUpdate = var2;
            }

            this.executeStep(var2, var4);
         }
      }
   }

   private void sendDueCommands(long var1) {
      while (!this.timedCommands.isEmpty() && var1 >= this.timedCommands.peekFirst()[0]) {
         q.sendAsPlayer((String)this.timedCommands.pollFirst()[1]);
      }
   }

   private void executeStep(long var1, C_40996800 var3) {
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
            this.timedCommands.addLast(new Object[]{var1 + var3 * 150L, S.d("Nkm/mnFfdlZYQg==", 431791855)});
         }

         this.sendDueCommands(var1);
      } else if (this.status == 1) {
         q.sendAsPlayer(S.d("dfxVMSjmbTCmIwfx", -1247769001));
      } else {
         q.sendAsPlayer(S.d("ZdgPPWAl8VzHcJMjC3FC5g==", -778168273));
      }
   }

   private void executeStep1(long var1, C_40996800 var3) {
      if (this.enabled) {
         if (this.waiting) {
            double var4 = var3.m_84092620(this.spawnPoint.f_96140729, this.spawnPoint.f_95060918, this.spawnPoint.f_88390642);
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
            C_88708284 var17 = var3.m_68650840();
            if (var17 != null && registryName(var17).contains(S.d("J40jkpYj2eRa71Ku4rqsI8C4zr+U5g==", 2031362717))) {
               long var20 = var1 - this.lastItemSwitch;
               if (var20 >= 300L) {
                  long var21 = var1 - this.lastAction;
                  if (var21 >= 200L) {
                     this.mc.f_28396371.f_92520382.m_43500316(new C_18902094(var17));
                     this.emptyLobbyStep = true;
                     this.lastAction = var1;
                     this.selectorAttempts++;
                  }
               }
            } else if (var1 - this.lastItemSwitch >= 300L) {
               int var19 = hotbarSlot(var3, S.d("Nu9A2s9dkMv5pLGu+AGNCRachdDpSQ==", 1621673148), 8);
               if (var19 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     q.printMessage(
                        S.d(
                           "qcI+kF9N5y46gMTpq+JnqmjqmIqwpp7M63Vl4jRG3x0Q3W4Ro63Oc0X3NSQhw/S9Wd8j1RMkgrroZ4f6ry8LFPvFgFwXsAcxeYIz/5OKvfXelFA2bdVxfA5PiulmjfuCR6nAHGZpbJXppUUpndidZRfIpKHim2fC2SiQ+BPfVN6rU3zCJiW9WMW9Q2Fifz8n9g2tMg==",
                           1951233661
                        )
                     );
                     this.emptyLobbyStep = true;
                     this.emptyLobbyCompleted = true;
                     this.missingSince = 0L;
                  }
               } else {
                  this.missingSince = 0L;
                  var3.f_29439708.f_13682807 = var19;
                  this.lastItemSwitch = var1;
                  q.printMessage(S.d("Gl/WCazuttQy0Hy26qsIgWleWgsCKbiX0Oif+SqUgjcoNLlmTFMSYPHyONQ=", -335083432));
               }
            }
         } else if (this.goToEmptyLobby() && !this.emptyLobbyCompleted) {
            if (!(this.mc.f_70816363 instanceof C_80147496) && var1 - this.lastAction > 3000L) {
               if (this.selectorAttempts >= 2) {
                  q.printMessage(
                     S.d(
                        "Gj1K7uCglwDr0idijZHZ7eM7UhGWLZZXjpBf6vEuSyaqHttT8Jf+PfoPW5DpES0sb5PWUuhYvKyirKCjN1/KbW8tgM8L+95u2cy6JNjw1ZZtVFEi0OQKIFbDAF+VqE3tCSlkzrdqAV+JXjAFhIskAA==",
                        -541625087
                     )
                  );
                  this.emptyLobbyCompleted = true;
               } else {
                  this.emptyLobbyStep = false;
               }
            }
         } else {
            C_88708284 var16 = var3.m_68650840();
            if (var16 != null && registryName(var16).contains(S.d("DisKIMceGywYteVpF2EXii8h", 55823024))) {
               long var18 = var1 - this.lastItemSwitch;
               if (var18 >= 300L) {
                  C_42232651 var7 = this.findQueueingNPC();
                  if (var7 != null) {
                     C_94584382 var8 = new C_94584382(var7.f_78826675, var7.f_31030949, var7.f_97691941);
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
                        var3.f_80130373 = var14;
                        var3.f_03549461 = var15;
                        this.serverYaw = var14;
                        this.serverPitch = var15;
                        if (var7.m_10588239(var3) < 9.0) {
                           this.tpAimingTicks = 0;
                           if (++this.attackingTicks > 3 && var1 - this.lastAttack > 2000L) {
                              this.mc.f_28396371.f_92520382.m_43500316(new C_94816707(var7, C_11587539.f_13181237));
                              this.lastAttack = var1;
                           }
                        } else {
                           this.attackingTicks = 0;
                           if (++this.tpAimingTicks > 10) {
                              if (var1 - this.lastAction < 100L) {
                                 return;
                              }

                              this.mc.f_28396371.f_92520382.m_43500316(new C_18902094(var16));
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
               int var5 = hotbarSlot(var3, S.d("bCxNY5AhHIhVUjXvR/2AqRFp", 1964281107), 5);
               if (var5 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     q.printMessage(
                        S.d(
                           "3940hsLmF6I4zvqQvGGSej5THfUGb8B2wSXoWB88ZEmUfWoecvVvTI7mcvQqiI3QngVs69QMuo7EQI+fmnRXFbOwXt1kFLk5mXE99v8Y3JJtRdXGZT0A/2f03kNO/tVEMpGCLkzlsPjXLuhCeIP7tVy66nBaq7hk6NbYL9bQ",
                           1163184309
                        )
                     );
                     this.disable();
                  }
               } else {
                  this.missingSince = 0L;
                  var3.f_29439708.f_13682807 = var5;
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

         if (this.mc.f_70816363 instanceof C_80147496 && this.chestTicks >= 6) {
            C_80147496 var3 = (C_80147496)this.mc.f_70816363;
            if (var3.f_76651046 instanceof C_04419417) {
               C_04419417 var4 = (C_04419417)var3.f_76651046;

               for (int var5 = 0; var5 < var4.m_95200425().m_54518913(); var5++) {
                  C_88708284 var6 = var4.m_95200425().m_87969967(var5);
                  if (var6 != null) {
                     String var7 = var6.m_33380262();
                     if (var7 != null && var7.startsWith(S.d("+q5TtPi4a4OlEMtd0NpzVgKGwcHQFOR+KdHaOA==", 847423270))) {
                        if (var1 - this.lastAction < 400L) {
                           return;
                        }

                        this.mc.f_17639899.m_01117962(var4.f_66294390, var5, 0, 0, this.mc.f_28396371);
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

         if (this.mc.f_70816363 instanceof C_80147496 && this.chestTicks >= 7) {
            C_80147496 var3 = (C_80147496)this.mc.f_70816363;
            if (var3.f_76651046 instanceof C_04419417) {
               C_04419417 var4 = (C_04419417)var3.f_76651046;
               if (var1 - this.lastAction >= 300L) {
                  List var5 = this.mod.maps();
                  if (!var5.isEmpty()) {
                     int var6 = this.poolMapSlot(var4, var5);
                     if (var6 >= 0) {
                        this.clickMap(
                           var1,
                           var4,
                           var6,
                           S.d("JXFrMB1z4yYedLjnN29oJaYg", -1601219743) + C_49122968.m_43649046(var4.m_95200425().m_87969967(var6).m_33380262())
                        );
                        return;
                     }

                     int var7 = slotNamed(var4, S.d("GESc6/L4QQxoLuLuJI7vtlDI", -1711326736));
                     if (var7 >= 0 && this.pagesTurned < 6) {
                        this.pagesTurned++;
                        this.mc.f_17639899.m_01117962(var4.f_66294390, var7, 0, 0, this.mc.f_28396371);
                        this.chestTicks = 0;
                        this.lastUpdate = var1;
                        this.lastAction = var1;
                        return;
                     }

                     q.printMessage(
                        S.d(
                           "93+aMMUibNtjMqxZME/bJJIPHVbS0jThSoec/KM8UxI89H07ggO9DTYGM1bRtAscIg4Z2nGgTHvI7kJ3ALfDgRGTy3yRDcvF/CBC97P12tm/55zE1cIu7ex7HvyQFrMTB1j9tamf/GDMdG485+lpO1bav/JsDzqK/u4OJAUib7wPZ9DkvNCDgw==",
                           -2028315687
                        )
                     );
                  }

                  ArrayList var11 = new ArrayList();
                  int var12 = 0;

                  for (int var8 = 0; var8 < var4.m_95200425().m_54518913(); var8++) {
                     C_88708284 var9 = var4.m_95200425().m_87969967(var8);
                     if (var9 != null) {
                        String var10 = var9.m_33380262();
                        if (var10 != null) {
                           if (var10.startsWith(S.d("I5/pXg==", 294601745))) {
                              var11.add(var8);
                           } else if (var10.startsWith(S.d("G/nuhFYQGEFudex7pE3OzkvtGj3RBtmD", -520441071))) {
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

   private void clickMap(long var1, C_04419417 var3, int var4, String var5) {
      if (var5 != null) {
         q.printMessage(var5);
      }

      this.mc.f_17639899.m_01117962(var3.f_66294390, var4, 0, 0, this.mc.f_28396371);
      this.mc.f_28396371.m_13107648();
      this.clickedMap = true;
      this.lastUpdate = var1;
      this.lastAction = var1;
      q.printMessage(S.d("kX454pYRVnsIfOSbgL8dOz2NDfWrq6qUqFHQlWYuZhrKFuw6Tm2CAhHES5LhnQMewjFaUrgEkeho9xW23AyYkA==", -412018273));
      this.disable();
   }

   private int poolMapSlot(C_04419417 var1, List<String> var2) {
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var1.m_95200425().m_54518913(); var4++) {
         C_88708284 var5 = var1.m_95200425().m_87969967(var4);
         String var6 = var5 == null ? null : C_49122968.m_43649046(var5.m_33380262());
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

   private static int slotNamed(C_04419417 var0, String var1) {
      for (int var2 = 0; var2 < var0.m_95200425().m_54518913(); var2++) {
         C_88708284 var3 = var0.m_95200425().m_87969967(var2);
         String var4 = var3 == null ? null : C_49122968.m_43649046(var3.m_33380262());
         if (var4 != null && var4.contains(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void handleEmptyLobbySelection(long var1, C_04419417 var3) {
      if (var1 - this.lastUpdate > 3000L) {
         this.step = 1;
         if (this.selectorAttempts >= 2) {
            q.printMessage(S.d("UAFvEJRo/c1H+FLvDlQVRvJQtWwpkNujFKl9ciAI10w4xmjnKZXrivzcsXms6EHYyAMizJEs1bQtUjiDzWc4VZJceq6I0fad", -1886293167));
            this.mc.f_28396371.m_13107648();
            this.emptyLobbyCompleted = true;
         } else {
            this.emptyLobbyStep = false;
         }
      } else if (this.chestTicks >= 8) {
         int var4 = -1;
         int var5 = -1;

         for (int var6 = 0; var6 < var3.m_95200425().m_54518913(); var6++) {
            C_88708284 var7 = var3.m_95200425().m_87969967(var6);
            if (var7 != null) {
               boolean var8 = false;
               boolean var9 = false;

               try {
                  List var10 = var7.m_01428935(this.mc.f_28396371, false);
                  if (var10 != null) {
                     for (String var12 : var10) {
                        String var13 = C_49122968.m_43649046(var12);
                        if (var13 != null && var13.contains(S.d("/h0s48AInl4=", 494755829))) {
                           var8 = true;
                           break;
                        }
                     }
                  }
               } catch (Exception var14) {
               }

               String var16 = var7.m_33380262();
               if (var16 != null) {
                  String var17 = C_49122968.m_43649046(var16);
                  if (var17 != null && var17.contains(S.d("Gv9xrWCj", -1300188073))) {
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
            this.mc.f_17639899.m_01117962(var3.f_66294390, var15, 0, 0, this.mc.f_28396371);
            this.mc.f_28396371.m_13107648();
            this.emptyLobbyCompleted = true;
            this.lastUpdate = var1;
         }
      }
   }

   private C_42232651 findQueueingNPC() {
      C_57778754 var1 = this.mc.f_28396371;
      String var2 = this.getArmorStandName();
      C_94584382 var3 = this.queueingCache.get(var2);
      if (var3 != null) {
         for (C_40996800 var5 : this.mc.f_26407825.f_51003174) {
            if (var5 != var1 && var5.m_84092620(var3.f_96140729, var3.f_95060918, var3.f_88390642) <= 4.0) {
               this.queueingCache.put(var2, new C_94584382(var5.f_78826675, var5.f_31030949, var5.f_97691941));
               return var5;
            }
         }
      }

      C_42232651 var8 = null;

      for (C_42232651 var6 : this.mc.f_26407825.f_97717459) {
         if (var6 instanceof C_32974152 && var6.m_98997855().contains(var2)) {
            var8 = var6;
            break;
         }
      }

      if (var8 == null) {
         return null;
      }

      C_94584382 var10 = new C_94584382(var8.f_78826675, var8.f_31030949, var8.f_97691941);

      for (C_40996800 var7 : this.mc.f_26407825.f_51003174) {
         if (var7 != var1 && var7.m_84092620(var10.f_96140729, var10.f_95060918, var10.f_88390642) <= 4.0) {
            this.queueingCache.put(var2, new C_94584382(var7.f_78826675, var7.f_31030949, var7.f_97691941));
            return var7;
         }
      }

      return null;
   }

   private String getArmorStandName() {
      switch (this.selectMode()) {
         case 0:
            return S.d("7RwV8BSvUh0=", 1452281647);
         case 1:
            return S.d("r/JH03NHrwYRmfhDPPw=", -815890715);
         case 2:
            return S.d("iLNEC1oC7Q/arIx3ki0=", 341127218);
         case 3:
            return S.d("ZbHEALHRslVEaGvh3Nk=", -270892290);
         default:
            return S.d("lx24llWZkqNt/6uMyGs=", 154869574);
      }
   }

   private float[] getRotations(C_94584382 var1) {
      C_57778754 var2 = this.mc.f_28396371;
      C_94584382 var3 = new C_94584382(var2.f_78826675, var2.f_31030949 + var2.m_75246573(), var2.f_97691941);
      double var4 = var1.f_96140729 - var3.f_96140729;
      double var6 = var1.f_95060918 - var3.f_95060918;
      double var8 = var1.f_88390642 - var3.f_88390642;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
      float var13 = (float)Math.toDegrees(-Math.atan2(var6, var10));
      var12 = (var12 % 360.0F + 360.0F) % 360.0F;
      if (var12 > 180.0F) {
         var12 -= 360.0F;
      }

      return new float[]{var12, var13};
   }

   private static int hotbarSlot(C_40996800 var0, String var1, int var2) {
      C_88708284 var3 = var0.f_29439708.f_35249023[var2];
      if (var3 != null && registryName(var3).contains(var1)) {
         return var2;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         C_88708284 var5 = var0.f_29439708.f_35249023[var4];
         if (var5 != null && registryName(var5).contains(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private static String registryName(C_88708284 var0) {
      Object var1 = C_98888256.f_01608225.m_55287479(var0.m_23235460());
      return var1 == null ? "" : var1.toString();
   }
}
