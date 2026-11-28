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

final class Recovered_3v {
   private final Minecraft mc = Minecraft.getMinecraft();
   private final Recovered_3t mod;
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

   Recovered_3v(Recovered_3t var1) {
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
      if (this.mc.thePlayer != null) {
         this.serverYaw = this.mc.thePlayer.rotationYaw;
         this.serverPitch = this.mc.thePlayer.rotationPitch;
      }

      Recovered_3t.printMessage(S.d("G05CoQv5BTqrrWJmiOJE9DMCzDQTZCo2KfOpsS461Z9PZxd899vRCDR5ZN1Oanq+", -814016157));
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
      Recovered_3t.printMessage(S.d("ioEmP3wkuBszExxe9r9KWykco7onS727uP5LDYFhCoyglTV2ZnE7RER8ZgNDGCrS", 433152657));
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (this.enabled && this.mc.thePlayer != null && this.mc.theWorld != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.startedAt > 25000L) {
            Recovered_3t.printMessage(
               S.d("IOnM37dx7XLIxrUe4RhJkkILVLWXSl3I4meCJx8BfManF5OgeHqmjbgR7OplXKA80Hh6hNiBm/uk3BVysn3tkmrASnVqG3QtITB8hWttJmlpeXlMS1l69g==", 256950352)
            );
            this.disable();
         } else {
            this.sendDueCommands(var2);
            this.status = Recovered_3t.bedwarsStatus();
            EntityPlayerSP var4 = this.mc.thePlayer;
            this.chestTicks++;
            if (this.mc.currentScreen instanceof GuiChest) {
               GuiChest var5 = (GuiChest)this.mc.currentScreen;
               Container var6 = var5.inventorySlots;
               if (var6 instanceof ContainerChest) {
                  ContainerChest var7 = (ContainerChest)var6;
                  String var8 = var7.getLowerChestInventory().getDisplayName().getUnformattedText();
                  if (var8.equals(S.d("9CFJAO2BBf69unNQpliS4UpLZJ/Js/YBE3E=", 704040338))) {
                     this.step = 2;
                     this.lastUpdate = var2;
                  } else if (var8.equals(S.d("VxiXcXCMkGnCMbi+ca8bNU/Y", -463648520) + this.getArmorStandName())) {
                     this.step = 3;
                     this.lastUpdate = var2;
                  } else if (var8.contains(S.d("aWQMQFswrvOSNRAoESHB+WtRTukWPSE61a9klA==", 558525433)) && this.emptyLobbyStep && !this.emptyLobbyCompleted) {
                     this.handleEmptyLobbySelection(var2, var7);
                     return;
                  }
               }
            } else if (this.step > 1 && this.mc.currentScreen == null) {
               this.step = 1;
               this.lastUpdate = var2;
            }

            this.executeStep(var2, var4);
         }
      }
   }

   private void sendDueCommands(long var1) {
      while (!this.timedCommands.isEmpty() && var1 >= this.timedCommands.peekFirst()[0]) {
         Recovered_3t.sendAsPlayer((String)this.timedCommands.pollFirst()[1]);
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
            this.timedCommands.addLast(new Object[]{var1 + var3 * 150L, S.d("kieeOMTLAX1NeA==", 2031640884)});
         }

         this.sendDueCommands(var1);
      } else if (this.status == 1) {
         Recovered_3t.sendAsPlayer(S.d("4RfekHBRg9/CaBQb", -1702679138));
      } else {
         Recovered_3t.sendAsPlayer(S.d("iAmmzsH9J05vqgDuQbrmVg==", -1392148422));
      }
   }

   private void executeStep1(long var1, EntityPlayer var3) {
      if (this.enabled) {
         if (this.waiting) {
            double var4 = var3.getDistanceSq(this.spawnPoint.xCoord, this.spawnPoint.yCoord, this.spawnPoint.zCoord);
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
            ItemStack var17 = var3.getHeldItem();
            if (var17 != null && registryName(var17).contains(S.d("rgHvwwmqsPR6OMWfVBn+bpzjxouC/A==", -1704145167))) {
               long var20 = var1 - this.lastItemSwitch;
               if (var20 >= 300L) {
                  long var21 = var1 - this.lastAction;
                  if (var21 >= 200L) {
                     this.mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(var17));
                     this.emptyLobbyStep = true;
                     this.lastAction = var1;
                     this.selectorAttempts++;
                  }
               }
            } else if (var1 - this.lastItemSwitch >= 300L) {
               int var19 = hotbarSlot(var3, S.d("+dH8DzvmhNiVgVL9rV6mhTbl1JFV1g==", -1940728012), 8);
               if (var19 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     Recovered_3t.printMessage(
                        S.d(
                           "ob/i71JFELLRpSK8d4ZlKaRdqbngUwKGMtiwbEObSfpKh0Ma9wXAoMRJyBjr2f6rtsByqOVII4rsnBIUJkWooboAgSz4g9TwTouYDNGQrZ6+UCFHzQvecW8zECx9VhDgyLdb9ExGaMX2Yvl2EWe+u2NjShylo9W57JORDEhlLf5brZLKQr2UKS7Zz4Yu+apqDPXPrw==",
                           -1564838270
                        )
                     );
                     this.emptyLobbyStep = true;
                     this.emptyLobbyCompleted = true;
                     this.missingSince = 0L;
                  }
               } else {
                  this.missingSince = 0L;
                  var3.inventory.currentItem = var19;
                  this.lastItemSwitch = var1;
                  Recovered_3t.printMessage(S.d("kPVuEH4qGQZi4Bi1HT6GuhKyyNDDszvfV80y9fbd6Hh9E7P4Yp6ErITF5Js=", -990121751));
               }
            }
         } else if (this.goToEmptyLobby() && !this.emptyLobbyCompleted) {
            if (!(this.mc.currentScreen instanceof GuiChest) && var1 - this.lastAction > 3000L) {
               if (this.selectorAttempts >= 2) {
                  Recovered_3t.printMessage(
                     S.d(
                        "iqgG04jieORlmn5rBMzJKlhNvYDhyL/pQxErW+qTyhev79j4pnee1a7kE+AOhBZb4nKf8XKBCBV2GP1bHDhtYovw16ve3b8EtFgPGqM008J3+CNvLI1jFoEwNt+aEQRecKq291FfSWe1djS9ivzoXQ==",
                        -1423144687
                     )
                  );
                  this.emptyLobbyCompleted = true;
               } else {
                  this.emptyLobbyStep = false;
               }
            }
         } else {
            ItemStack var16 = var3.getHeldItem();
            if (var16 != null && registryName(var16).contains(S.d("tVIcbcGiijsXc6pMfJqTKsQO", 77963186))) {
               long var18 = var1 - this.lastItemSwitch;
               if (var18 >= 300L) {
                  Entity var7 = this.findQueueingNPC();
                  if (var7 != null) {
                     Vec3 var8 = new Vec3(var7.posX, var7.posY, var7.posZ);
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
                        var3.rotationYaw = var14;
                        var3.rotationPitch = var15;
                        this.serverYaw = var14;
                        this.serverPitch = var15;
                        if (var7.getDistanceSqToEntity(var3) < 9.0) {
                           this.tpAimingTicks = 0;
                           if (++this.attackingTicks > 3 && var1 - this.lastAttack > 2000L) {
                              this.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(var7, Action.ATTACK));
                              this.lastAttack = var1;
                           }
                        } else {
                           this.attackingTicks = 0;
                           if (++this.tpAimingTicks > 10) {
                              if (var1 - this.lastAction < 100L) {
                                 return;
                              }

                              this.mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(var16));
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
               int var5 = hotbarSlot(var3, S.d("a263ZBfaJEEPt+nA0D68Mvy+", -1705429559), 5);
               if (var5 < 0) {
                  if (this.missingSince == 0L) {
                     this.missingSince = var1;
                  } else if (var1 - this.missingSince > 1500L) {
                     Recovered_3t.printMessage(
                        S.d(
                           "iS2AcSzE8Txwpw88MMFlTPBKdzZl/MTA57f/3cIi2DFTxrigSd8PKviy0TxxQV+CInC17eSw9Xztxs9xhDMcmqxC24oq18uMGNHvXgyWapQH50VlSJO8Yo9j6j5kn3HDLUQXinT98nePIGbPA5Vq/UBe63Fz2OinR9lPnMQ1",
                           728391254
                        )
                     );
                     this.disable();
                  }
               } else {
                  this.missingSince = 0L;
                  var3.inventory.currentItem = var5;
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

         if (this.mc.currentScreen instanceof GuiChest && this.chestTicks >= 6) {
            GuiChest var3 = (GuiChest)this.mc.currentScreen;
            if (var3.inventorySlots instanceof ContainerChest) {
               ContainerChest var4 = (ContainerChest)var3.inventorySlots;

               for (int var5 = 0; var5 < var4.getLowerChestInventory().getSizeInventory(); var5++) {
                  ItemStack var6 = var4.getLowerChestInventory().getStackInSlot(var5);
                  if (var6 != null) {
                     String var7 = var6.getDisplayName();
                     if (var7 != null && var7.startsWith(S.d("Kt5ew1KfTM2apYfaWtxK81JI9RjHTXONHnlq9Q==", -104564582))) {
                        if (var1 - this.lastAction < 400L) {
                           return;
                        }

                        this.mc.playerController.windowClick(var4.windowId, var5, 0, 0, this.mc.thePlayer);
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

         if (this.mc.currentScreen instanceof GuiChest && this.chestTicks >= 7) {
            GuiChest var3 = (GuiChest)this.mc.currentScreen;
            if (var3.inventorySlots instanceof ContainerChest) {
               ContainerChest var4 = (ContainerChest)var3.inventorySlots;
               if (var1 - this.lastAction >= 300L) {
                  List var5 = this.mod.maps();
                  if (!var5.isEmpty()) {
                     int var6 = this.poolMapSlot(var4, var5);
                     if (var6 >= 0) {
                        this.clickMap(
                           var1,
                           var4,
                           var6,
                           S.d("ZaqVUroGnabJadvqPym03GNG", -1331531904)
                              + EnumChatFormatting.getTextWithoutFormattingCodes(var4.getLowerChestInventory().getStackInSlot(var6).getDisplayName())
                        );
                        return;
                     }

                     int var7 = slotNamed(var4, S.d("dYi4R9KWV6/tp8Pi8pfPCWw+", -175339817));
                     if (var7 >= 0 && this.pagesTurned < 6) {
                        this.pagesTurned++;
                        this.mc.playerController.windowClick(var4.windowId, var7, 0, 0, this.mc.thePlayer);
                        this.chestTicks = 0;
                        this.lastUpdate = var1;
                        this.lastAction = var1;
                        return;
                     }

                     Recovered_3t.printMessage(
                        S.d(
                           "y8gizV+n7TtqoxsmoQZIX8iEv+mnhynEcdILOmUL7WIJ4IkX1KPxYnnW5zpYRLr9bQ7QO20qU50sBL2dx1QIZXmgQnXr8yAprM7qgpAxWJWr+KeClxBypCYzMImyB7fkauvZWSE8Vr6al+EExVrIG12PhorkFGSekyT/9VgKX1BE9LZ8eVLeqA==",
                           -549478160
                        )
                     );
                  }

                  ArrayList var11 = new ArrayList();
                  int var12 = 0;

                  for (int var8 = 0; var8 < var4.getLowerChestInventory().getSizeInventory(); var8++) {
                     ItemStack var9 = var4.getLowerChestInventory().getStackInSlot(var8);
                     if (var9 != null) {
                        String var10 = var9.getDisplayName();
                        if (var10 != null) {
                           if (var10.startsWith(S.d("McMy9g==", -1266918798))) {
                              var11.add(var8);
                           } else if (var10.startsWith(S.d("/tYIB+S5V2QZHYZGl4xh5gLRsvBtkdmQ", 1190916755))) {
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
         Recovered_3t.printMessage(var5);
      }

      this.mc.playerController.windowClick(var3.windowId, var4, 0, 0, this.mc.thePlayer);
      this.mc.thePlayer.closeScreen();
      this.clickedMap = true;
      this.lastUpdate = var1;
      this.lastAction = var1;
      Recovered_3t.printMessage(S.d("i/DZ5XpL81t7n41J8M2ttT1CLB6urtR1jzR9sAXEHn/3XwIMn8x70GHYo7dr8jd1830czdMpH2RfyeRQ4ifyyQ==", 1116957333));
      this.disable();
   }

   private int poolMapSlot(ContainerChest var1, List<String> var2) {
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var1.getLowerChestInventory().getSizeInventory(); var4++) {
         ItemStack var5 = var1.getLowerChestInventory().getStackInSlot(var4);
         String var6 = var5 == null ? null : EnumChatFormatting.getTextWithoutFormattingCodes(var5.getDisplayName());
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
      for (int var2 = 0; var2 < var0.getLowerChestInventory().getSizeInventory(); var2++) {
         ItemStack var3 = var0.getLowerChestInventory().getStackInSlot(var2);
         String var4 = var3 == null ? null : EnumChatFormatting.getTextWithoutFormattingCodes(var3.getDisplayName());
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
            Recovered_3t.printMessage(S.d("zYEUEIqpXAt1cP+B+iVvCwMV4Qnw/9EnqTLoCkbTPkRZzgOyMRpxUR2RBiqOFDTK3Eln31eoecKyW1ZfK3s6HLGCOyfcFn32", -724611297));
            this.mc.thePlayer.closeScreen();
            this.emptyLobbyCompleted = true;
         } else {
            this.emptyLobbyStep = false;
         }
      } else if (this.chestTicks >= 8) {
         int var4 = -1;
         int var5 = -1;

         for (int var6 = 0; var6 < var3.getLowerChestInventory().getSizeInventory(); var6++) {
            ItemStack var7 = var3.getLowerChestInventory().getStackInSlot(var6);
            if (var7 != null) {
               boolean var8 = false;
               boolean var9 = false;

               try {
                  List var10 = var7.getTooltip(this.mc.thePlayer, false);
                  if (var10 != null) {
                     for (String var12 : var10) {
                        String var13 = EnumChatFormatting.getTextWithoutFormattingCodes(var12);
                        if (var13 != null && var13.contains(S.d("hsXgVs4dGQo=", 331490413))) {
                           var8 = true;
                           break;
                        }
                     }
                  }
               } catch (Exception var14) {
               }

               String var16 = var7.getDisplayName();
               if (var16 != null) {
                  String var17 = EnumChatFormatting.getTextWithoutFormattingCodes(var16);
                  if (var17 != null && var17.contains(S.d("bw7lhKFd", -1055239435))) {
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
            this.mc.playerController.windowClick(var3.windowId, var15, 0, 0, this.mc.thePlayer);
            this.mc.thePlayer.closeScreen();
            this.emptyLobbyCompleted = true;
            this.lastUpdate = var1;
         }
      }
   }

   private Entity findQueueingNPC() {
      EntityPlayerSP var1 = this.mc.thePlayer;
      String var2 = this.getArmorStandName();
      Vec3 var3 = this.queueingCache.get(var2);
      if (var3 != null) {
         for (EntityPlayer var5 : this.mc.theWorld.playerEntities) {
            if (var5 != var1 && var5.getDistanceSq(var3.xCoord, var3.yCoord, var3.zCoord) <= 4.0) {
               this.queueingCache.put(var2, new Vec3(var5.posX, var5.posY, var5.posZ));
               return var5;
            }
         }
      }

      Entity var8 = null;

      for (Entity var6 : this.mc.theWorld.loadedEntityList) {
         if (var6 instanceof EntityArmorStand && var6.getName().contains(var2)) {
            var8 = var6;
            break;
         }
      }

      if (var8 == null) {
         return null;
      }

      Vec3 var10 = new Vec3(var8.posX, var8.posY, var8.posZ);

      for (EntityPlayer var7 : this.mc.theWorld.playerEntities) {
         if (var7 != var1 && var7.getDistanceSq(var10.xCoord, var10.yCoord, var10.zCoord) <= 4.0) {
            this.queueingCache.put(var2, new Vec3(var7.posX, var7.posY, var7.posZ));
            return var7;
         }
      }

      return null;
   }

   private String getArmorStandName() {
      switch (this.selectMode()) {
         case 0:
            return S.d("R2K1qpXDpG0=", 757822804);
         case 1:
            return S.d("63h6H4r9Qd77hsgUqVY=", 360882000);
         case 2:
            return S.d("kiWK6EqvmcXSzO8WaHQ=", -2046279731);
         case 3:
            return S.d("RkDAEiKSZdHfuN8mCdU=", 452770560);
         default:
            return S.d("by4lHLBG8eYTKfgIvP0=", -327158038);
      }
   }

   private float[] getRotations(Vec3 var1) {
      EntityPlayerSP var2 = this.mc.thePlayer;
      Vec3 var3 = new Vec3(var2.posX, var2.posY + var2.getEyeHeight(), var2.posZ);
      double var4 = var1.xCoord - var3.xCoord;
      double var6 = var1.yCoord - var3.yCoord;
      double var8 = var1.zCoord - var3.zCoord;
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
      ItemStack var3 = var0.inventory.mainInventory[var2];
      if (var3 != null && registryName(var3).contains(var1)) {
         return var2;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var0.inventory.mainInventory[var4];
         if (var5 != null && registryName(var5).contains(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private static String registryName(ItemStack var0) {
      Object var1 = Item.itemRegistry.getNameForObject(var0.getItem());
      return var1 == null ? "" : var1.toString();
   }
}
