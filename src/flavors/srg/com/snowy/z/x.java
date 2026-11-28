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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.Vec3;

final class x {
   private final Minecraft mc = Minecraft.func_71410_x();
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
   private final Vec3 spawnPoint = new Vec3(-38.0, 72.0, 0.0);
   private final Map<String, Vec3> queueingCache = new HashMap<>();
   private final int aimDelay = 500;
   private static final long GIVE_UP_MS = 25000L;
   private static final long MISSING_MS = 1500L;
   private static final long SELECTOR_OPEN_MS = 3000L;
   private static final int SELECTOR_TRIES = 2;
   private long startedAt;
   private long missingSince;
   private int selectorAttempts;
   private final Deque<Object[]> timedCommands = new ArrayDeque<>();

   x(q var1) {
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
      if (this.mc.field_71439_g != null) {
         this.serverYaw = this.mc.field_71439_g.field_70177_z;
         this.serverPitch = this.mc.field_71439_g.field_70125_A;
      }

      q.printMessage(S.d("k3yPcKbfIDWoCmvsGi4LHdflL2MG79xU0bQiOGHlU4D8cxkBrng30VxqKcxThZuJ", -1184449238));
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
      q.printMessage(S.d("lbVNy9agEnR1EdrQi5YmHoB0qGfLyT8eTqT1uMCCJKtZLVxDTQoJ0cwtjCSgT8X9", -2071912812));
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (this.enabled && this.mc.field_71439_g != null && this.mc.field_71441_e != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.startedAt > 25000L) {
            q.printMessage(
               S.d("eU2lveYvtgDxlw0UYrtLJ4g2k05BgIyW4386edBWzIpxCkjeZAaFkTS5ELZTJRcBMCrpvzeyIBlun5rD+1+y78mbwcZitPEJgDNwvMYomqzaBsPYFZskmw==", 1007425153)
            );
            this.disable();
         } else {
            this.sendDueCommands(var2);
            this.status = q.bedwarsStatus();
            EntityPlayerSP var4 = this.mc.field_71439_g;
            this.chestTicks++;
            if (this.mc.field_71462_r instanceof GuiChest) {
               GuiChest var5 = (GuiChest)this.mc.field_71462_r;
               Container var6 = var5.field_147002_h;
               if (var6 instanceof ContainerChest) {
                  ContainerChest var7 = (ContainerChest)var6;
                  String var8 = var7.func_85151_d().func_145748_c_().func_150260_c();
                  if (var8.equals(S.d("OtIF3KIV85ztK1qknZksiLp5v4X/0DL67bY=", 491929344))) {
                     this.step = 2;
                     this.lastUpdate = var2;
                  } else if (var8.equals(S.d("xqAZYyZtQqlSfwqNhRc8VO6T", -226514824) + this.getArmorStandName())) {
                     this.step = 3;
                     this.lastUpdate = var2;
                  } else if (var8.contains(S.d("YPBlMRTbjFAe/0h2+ePBqWsrvg5sH6zmRHRQvA==", 632154733)) && this.emptyLobbyStep && !this.emptyLobbyCompleted) {
                     this.handleEmptyLobbySelection(var2, var7);
                     return;
                  }
               }
            } else if (this.step > 1 && this.mc.field_71462_r == null) {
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

   private void executeStep(long var1, EntityPlayer var3) {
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
            this.timedCommands.addLast(new Object[]{var1 + var3 * 150L, S.d("tmQkgTQYo6qPjg==", -1829227726)});
         }

         this.sendDueCommands(var1);
      } else if (this.status == 1) {
         q.sendAsPlayer(S.d("HRsZC7tbQC/jhStf", 1137041703));
      } else {
         q.sendAsPlayer(S.d("xz/0h4Jof76kPncfRCaOyA==", -211829585));
      }
   }

   private void executeStep1(long var1, EntityPlayer var3) {
      if (this.enabled) {
         if (this.waiting) {
            double var4 = var3.func_70092_e(this.spawnPoint.field_72450_a, this.spawnPoint.field_72448_b, this.spawnPoint.field_72449_c);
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
            ItemStack var17 = var3.func_70694_bm();
            if (var17 != null && registryName(var17).contains(S.d("yl7LY1Aj94hLTnktxbDIhN3QjG19Dg==", -1241371982))) {
               long var20 = var1 - this.lastItemSwitch;
               if (var20 >= 300L) {
                  long var21 = var1 - this.lastAction;
                  if (var21 >= 200L) {
                     this.mc.field_71439_g.field_71174_a.func_147297_a(new C08PacketPlayerBlockPlacement(var17));
                     this.emptyLobbyStep = true;
                     this.lastAction = var1;
                     this.selectorAttempts++;
                  }
               }
            } else if (var1 - this.lastItemSwitch >= 300L) {
               int var19 = hotbarSlot(var3, S.d("wVvlqHYPapfGWatJkPASQJZGmMlkCg==", 1566328373), 8);
               if (var19 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     q.printMessage(
                        S.d(
                           "YmJ0JwlZOtAslkTbL+EAUPivHDEJ2LWYUkgyTV+UWA+YMGbvznz/pGjkjEuIS1JW5wuu0qcmlcik27BDqmsXm41eNaYsYzA2kO8GkMEf0j5r2qWahoYkuLF1lvhw0AH6JZYZHZ1YJTBpfh6ISoABwuTsDfq4YV/a1sm1idJq903BxNj6lV24rjbZF9piTURa/oqFXA==",
                           781302083
                        )
                     );
                     this.emptyLobbyStep = true;
                     this.emptyLobbyCompleted = true;
                     this.missingSince = 0L;
                  }
               } else {
                  this.missingSince = 0L;
                  var3.field_71071_by.field_70461_c = var19;
                  this.lastItemSwitch = var1;
                  q.printMessage(S.d("DPnRCeWirEkakFFHPk+P1oM7sS27xwVxPo525zR237NG7aN/Vy73jvlKa+w=", -1655444286));
               }
            }
         } else if (this.goToEmptyLobby() && !this.emptyLobbyCompleted) {
            if (!(this.mc.field_71462_r instanceof GuiChest) && var1 - this.lastAction > 3000L) {
               if (this.selectorAttempts >= 2) {
                  q.printMessage(
                     S.d(
                        "mmOR3j+iaTMCkUEt9ES5ru4hEMDljb3cJLb9M3iRKY1CnFQ5xIDEoM8A9CzrW3GjKfrUu6SqBvBDTw7m22gLuDWB8Qts11cfUhnDYZaZU6uVDg3bUIggDa8DSlxRzCrkuBxfJJDtC2bwPNtWStxSIg==",
                        -1756619558
                     )
                  );
                  this.emptyLobbyCompleted = true;
               } else {
                  this.emptyLobbyStep = false;
               }
            }
         } else {
            ItemStack var16 = var3.func_70694_bm();
            if (var16 != null && registryName(var16).contains(S.d("aM2fP39cc2DQP94qliNEuIYS", 1377759430))) {
               long var18 = var1 - this.lastItemSwitch;
               if (var18 >= 300L) {
                  Entity var7 = this.findQueueingNPC();
                  if (var7 != null) {
                     Vec3 var8 = new Vec3(var7.field_70165_t, var7.field_70163_u, var7.field_70161_v);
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
                        var3.field_70177_z = var14;
                        var3.field_70125_A = var15;
                        this.serverYaw = var14;
                        this.serverPitch = var15;
                        if (var7.func_70068_e(var3) < 9.0) {
                           this.tpAimingTicks = 0;
                           if (++this.attackingTicks > 3 && var1 - this.lastAttack > 2000L) {
                              this.mc.field_71439_g.field_71174_a.func_147297_a(new C02PacketUseEntity(var7, Action.ATTACK));
                              this.lastAttack = var1;
                           }
                        } else {
                           this.attackingTicks = 0;
                           if (++this.tpAimingTicks > 10) {
                              if (var1 - this.lastAction < 100L) {
                                 return;
                              }

                              this.mc.field_71439_g.field_71174_a.func_147297_a(new C08PacketPlayerBlockPlacement(var16));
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
               int var5 = hotbarSlot(var3, S.d("DTw3bCfdYAj1yoOebMtTKbXJ", 726602506), 5);
               if (var5 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     q.printMessage(
                        S.d(
                           "eIJwLhkfhj324TvIjNBp/9V6lvXaz1YvhUAzobbh8a0m4yqcPuU6wJLFwh/Z0mhEMrRFT4eq+mVSV9Y1usD1iwe+5J+T4ZaAMQQDhmiVYi+/TIpD/mOkV3SKq8xTxq84GjDpAtBHCVm1UGk7CaB6MlUEUP1vlANin3AcTV7y",
                           -76144245
                        )
                     );
                     this.disable();
                  }
               } else {
                  this.missingSince = 0L;
                  var3.field_71071_by.field_70461_c = var5;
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

         if (this.mc.field_71462_r instanceof GuiChest && this.chestTicks >= 6) {
            GuiChest var3 = (GuiChest)this.mc.field_71462_r;
            if (var3.field_147002_h instanceof ContainerChest) {
               ContainerChest var4 = (ContainerChest)var3.field_147002_h;

               for (int var5 = 0; var5 < var4.func_85151_d().func_70302_i_(); var5++) {
                  ItemStack var6 = var4.func_85151_d().func_70301_a(var5);
                  if (var6 != null) {
                     String var7 = var6.func_82833_r();
                     if (var7 != null && var7.startsWith(S.d("HXciIKxyg18tnA6fhyiglz2u+cmcdg550q4ngQ==", 1982356412))) {
                        if (var1 - this.lastAction < 400L) {
                           return;
                        }

                        this.mc.field_71442_b.func_78753_a(var4.field_75152_c, var5, 0, 0, this.mc.field_71439_g);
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

         if (this.mc.field_71462_r instanceof GuiChest && this.chestTicks >= 7) {
            GuiChest var3 = (GuiChest)this.mc.field_71462_r;
            if (var3.field_147002_h instanceof ContainerChest) {
               ContainerChest var4 = (ContainerChest)var3.field_147002_h;
               if (var1 - this.lastAction >= 300L) {
                  List var5 = this.mod.maps();
                  if (!var5.isEmpty()) {
                     int var6 = this.poolMapSlot(var4, var5);
                     if (var6 >= 0) {
                        this.clickMap(
                           var1,
                           var4,
                           var6,
                           S.d("RrrnRoQGwUSUZTGTS04mAPRt", -756366623)
                              + EnumChatFormatting.func_110646_a(var4.func_85151_d().func_70301_a(var6).func_82833_r())
                        );
                        return;
                     }

                     int var7 = slotNamed(var4, S.d("cUuwtwpwYAHPQ4brki+P6O2A", 337209445));
                     if (var7 >= 0 && this.pagesTurned < 6) {
                        this.pagesTurned++;
                        this.mc.field_71442_b.func_78753_a(var4.field_75152_c, var7, 0, 0, this.mc.field_71439_g);
                        this.chestTicks = 0;
                        this.lastUpdate = var1;
                        this.lastAction = var1;
                        return;
                     }

                     q.printMessage(
                        S.d(
                           "h1GRIenIRvMPIUZn0vFLRp6EfhKAjrGu0YJaLcC5mMwTSzwF3S+1Wf0r6kRpYsUEnMo/5Ni3tt4jvT2xP6P6u3E9TzJQnT6YecIjuq9Ux8J9+3MHqEw2y6de7xmH+09yS3AJhkGLwRASRT9QLduP7NUb54k8cTVuKWj7wr85pUt3ZbVAHjWAmw==",
                           -395786222
                        )
                     );
                  }

                  ArrayList var11 = new ArrayList();
                  int var12 = 0;

                  for (int var8 = 0; var8 < var4.func_85151_d().func_70302_i_(); var8++) {
                     ItemStack var9 = var4.func_85151_d().func_70301_a(var8);
                     if (var9 != null) {
                        String var10 = var9.func_82833_r();
                        if (var10 != null) {
                           if (var10.startsWith(S.d("vBu13w==", 2069793417))) {
                              var11.add(var8);
                           } else if (var10.startsWith(S.d("E/UsDxdNzp5Z3b3zVrQ2hfP/KCdOgaUo", 1663712553))) {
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

   private void clickMap(long var1, ContainerChest var3, int var4, String var5) {
      if (var5 != null) {
         q.printMessage(var5);
      }

      this.mc.field_71442_b.func_78753_a(var3.field_75152_c, var4, 0, 0, this.mc.field_71439_g);
      this.mc.field_71439_g.func_71053_j();
      this.clickedMap = true;
      this.lastUpdate = var1;
      this.lastAction = var1;
      q.printMessage(S.d("+51orHqAnExv8QmrmyJbExbpRHiYbgA9ZqWnVDLo45BjjM0gsx077UxUh4GYTtTGkgaBbsv9c+Gkphjor6m8pA==", -658634873));
      this.disable();
   }

   private int poolMapSlot(ContainerChest var1, List<String> var2) {
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var1.func_85151_d().func_70302_i_(); var4++) {
         ItemStack var5 = var1.func_85151_d().func_70301_a(var4);
         String var6 = var5 == null ? null : EnumChatFormatting.func_110646_a(var5.func_82833_r());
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

   private static int slotNamed(ContainerChest var0, String var1) {
      for (int var2 = 0; var2 < var0.func_85151_d().func_70302_i_(); var2++) {
         ItemStack var3 = var0.func_85151_d().func_70301_a(var2);
         String var4 = var3 == null ? null : EnumChatFormatting.func_110646_a(var3.func_82833_r());
         if (var4 != null && var4.contains(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void handleEmptyLobbySelection(long var1, ContainerChest var3) {
      if (var1 - this.lastUpdate > 3000L) {
         this.step = 1;
         if (this.selectorAttempts >= 2) {
            q.printMessage(S.d("Ny8VmqCDClCdpFi3LKdcc5/uVRBfeupq+WNxwjEGwbapPDns6VKTTgNGLlHaaa18UmLxm6eXCLAlhbtrADiM6DlvzAV4ml4X", -1186562034));
            this.mc.field_71439_g.func_71053_j();
            this.emptyLobbyCompleted = true;
         } else {
            this.emptyLobbyStep = false;
         }
      } else if (this.chestTicks >= 8) {
         int var4 = -1;
         int var5 = -1;

         for (int var6 = 0; var6 < var3.func_85151_d().func_70302_i_(); var6++) {
            ItemStack var7 = var3.func_85151_d().func_70301_a(var6);
            if (var7 != null) {
               boolean var8 = false;
               boolean var9 = false;

               try {
                  List var10 = var7.func_82840_a(this.mc.field_71439_g, false);
                  if (var10 != null) {
                     for (String var12 : var10) {
                        String var13 = EnumChatFormatting.func_110646_a(var12);
                        if (var13 != null && var13.contains(S.d("TCnaybTF928=", -999736580))) {
                           var8 = true;
                           break;
                        }
                     }
                  }
               } catch (Exception var14) {
               }

               String var16 = var7.func_82833_r();
               if (var16 != null) {
                  String var17 = EnumChatFormatting.func_110646_a(var16);
                  if (var17 != null && var17.contains(S.d("esUrO2ZZ", 1655147786))) {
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
            this.mc.field_71442_b.func_78753_a(var3.field_75152_c, var15, 0, 0, this.mc.field_71439_g);
            this.mc.field_71439_g.func_71053_j();
            this.emptyLobbyCompleted = true;
            this.lastUpdate = var1;
         }
      }
   }

   private Entity findQueueingNPC() {
      EntityPlayerSP var1 = this.mc.field_71439_g;
      String var2 = this.getArmorStandName();
      Vec3 var3 = this.queueingCache.get(var2);
      if (var3 != null) {
         for (EntityPlayer var5 : this.mc.field_71441_e.field_73010_i) {
            if (var5 != var1 && var5.func_70092_e(var3.field_72450_a, var3.field_72448_b, var3.field_72449_c) <= 4.0) {
               this.queueingCache.put(var2, new Vec3(var5.field_70165_t, var5.field_70163_u, var5.field_70161_v));
               return var5;
            }
         }
      }

      Entity var8 = null;

      for (Entity var6 : this.mc.field_71441_e.field_72996_f) {
         if (var6 instanceof EntityArmorStand && var6.func_70005_c_().contains(var2)) {
            var8 = var6;
            break;
         }
      }

      if (var8 == null) {
         return null;
      }

      Vec3 var10 = new Vec3(var8.field_70165_t, var8.field_70163_u, var8.field_70161_v);

      for (EntityPlayer var7 : this.mc.field_71441_e.field_73010_i) {
         if (var7 != var1 && var7.func_70092_e(var10.field_72450_a, var10.field_72448_b, var10.field_72449_c) <= 4.0) {
            this.queueingCache.put(var2, new Vec3(var7.field_70165_t, var7.field_70163_u, var7.field_70161_v));
            return var7;
         }
      }

      return null;
   }

   private String getArmorStandName() {
      switch (this.selectMode()) {
         case 0:
            return S.d("UHMJpma/4Z0=", 553092673);
         case 1:
            return S.d("dnQbpT9pW3bSaJtmRwg=", -469782869);
         case 2:
            return S.d("nD8H+/E7sRXMIBBl00w=", -1881570609);
         case 3:
            return S.d("YPUdbEqurSVhjFRL7sk=", -886479071);
         default:
            return S.d("AmIO7c5inuwD4l5Nh18=", 10262163);
      }
   }

   private float[] getRotations(Vec3 var1) {
      EntityPlayerSP var2 = this.mc.field_71439_g;
      Vec3 var3 = new Vec3(var2.field_70165_t, var2.field_70163_u + var2.func_70047_e(), var2.field_70161_v);
      double var4 = var1.field_72450_a - var3.field_72450_a;
      double var6 = var1.field_72448_b - var3.field_72448_b;
      double var8 = var1.field_72449_c - var3.field_72449_c;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
      float var13 = (float)Math.toDegrees(-Math.atan2(var6, var10));
      var12 = (var12 % 360.0F + 360.0F) % 360.0F;
      if (var12 > 180.0F) {
         var12 -= 360.0F;
      }

      return new float[]{var12, var13};
   }

   private static int hotbarSlot(EntityPlayer var0, String var1, int var2) {
      ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
      if (var3 != null && registryName(var3).contains(var1)) {
         return var2;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var0.field_71071_by.field_70462_a[var4];
         if (var5 != null && registryName(var5).contains(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private static String registryName(ItemStack var0) {
      Object var1 = Item.field_150901_e.func_177774_c(var0.func_77973_b());
      return var1 == null ? "" : var1.toString();
   }
}
