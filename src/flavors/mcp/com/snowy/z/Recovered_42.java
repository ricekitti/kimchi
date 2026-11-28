package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_42 {
   public static final String CAT = S.d("1heOxmpQyvDl9hD5YKXIZNum", 100501057);
   private static final String NAME = S.d("j/4wm8R5iTzFxOFChTdbB0DDh1c=", -729085589);
   private static final String REPORT = S.d("0fGUzS7zRSCcQTeWXfqiHdOqBTMxg/G2884=", 1164162527);
   private static Recovered_42 instance;
   private final Property enabled;
   private final Property repeats;
   private final Property delay;
   private Recovered_42.Step step = Recovered_42.Step.IDLE;
   private Entity target;
   private String targetName = "";
   private String reason = "";
   private int left;
   private int sent;
   private long nextAt;
   private long giveUpAt;
   private Object world;

   public Recovered_42(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("K5QDhvE6ev+v6XvHjQN1Xg3U", 171314643),
         S.d("QM092F96Tl7DBpyF6Uw=", 1197298131),
         false,
         S.d(
            "6thDKMel7vu8u8qUHP19AVQUKAJTHg/lkq/ZpJytJVUxk3uyauHfLANqwyZKdQNazKELjTB6/D4KjFMlxMclV0XApsKC7THARYZfwcILdLnprQ6fZFJgwje/jfCl2kshH6XUcl5j2Ba885avX8BT99AyywFTQpFlviE3fg==",
            464128932
         )
      );
      this.repeats = var1.get(
         S.d("DgmMWMe9Bh54wdl+bdubvIGr", 1786073973),
         S.d("Wt4MEJ0MlQg4zFtYomg=", 1966544079),
         50,
         S.d("AK/BZQwlSD48rI+7w4uutnP7gfBUbb3DZwdmhS5VwwIVGfSemAxVEtD2wcLn71An1DF23Q==", -1279261342),
         1,
         300
      );
      this.delay = var1.get(
         S.d("E1ZYzl9XP8b7NP2n4lZ93cNF", -811784252),
         S.d("1ys2TGFGAlJJMQ==", -1016849843),
         600,
         S.d("8HsEPGhO6QuuA94b42xXHlJPSVS97c1QN5m6TyyCi7LYX7r/m9oL/W29dXaYdDbACq8=", 833019476),
         150,
         3000
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property repeatsProp() {
      return this.repeats;
   }

   public Property delayProp() {
      return this.delay;
   }

   public static void onClick(Slot var0) {
      Recovered_42 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.enabled.getBoolean() && var0 != null && var0.getHasStack() && var2.thePlayer.openContainer instanceof ContainerChest) {
         String var3 = clean(var0.getStack().getDisplayName());
         if (var1.step == Recovered_42.Step.IDLE && S.d("dNAFuNdcFokADzbC9u1WfuizrD40WKbcwIM=", 190052884).equalsIgnoreCase(var3)) {
            String var4 = clean(((ContainerChest)var2.thePlayer.openContainer).getLowerChestInventory().getDisplayName().getUnformattedText());
            Entity var5 = find(var2, var4);
            if (var5 == null) {
               Conditions.message(
                  S.d("GTSgT1QInlVzkdhyMHdfThx3+vc=", 651949695),
                  S.d(
                     "LMYRHc5jvJ0bppqL5Dmz+0XydPfqXAR7YhmPlmnafZ22mrkFeHh1Zo8ka9fi/ks6eK0U6QEOmPdqP12NlXJ6B+HVPvijFPleDogemLsn+BYIjGz2z3XLlCuhB3R+UA==",
                     -1831426723
                  )
               );
            } else {
               var1.target = var5;
               var1.targetName = var5.getName();
               var1.world = var2.theWorld;
               var1.step = Recovered_42.Step.PICK;
               var1.giveUpAt = System.currentTimeMillis() + 30000L;
            }
         } else {
            if (var1.step == Recovered_42.Step.PICK && isReason(var0.getStack())) {
               var1.reason = var3;
               var1.left = var1.repeats.getInt(50);
               var1.sent = 1;
               var1.step = Recovered_42.Step.REOPEN;
               var1.nextAt = System.currentTimeMillis() + var1.delay.getInt(600);
               var1.giveUpAt = var1.nextAt + 5000L;
               Conditions.message(
                  S.d("qnvTrlU6qP2HLY0DpLLwtbJY+Ak=", 942624102),
                  S.d("0jbG8Ou5Kkws4+IeICRjLUsSOyXD1uG2", -2038625629)
                     + var1.targetName
                     + S.d("qU0P05e+FOUVnYUXQ/E=", -358332660)
                     + var3
                     + S.d("FT7Q0cHct0Pwvm2WxNTXfRVOsOfrT9Ypbd0px87Rq34Q5R91JBmXiQDhqXJRtCuhIUqtw/OB2W9vvA==", -1394575808)
               );
            }
         }
      }
   }

   private static boolean isReason(ItemStack var0) {
      NBTTagCompound var1 = var0.getTagCompound();
      if (var1 != null && var1.hasKey(S.d("aJNS0gktL8g6hqdJLTo=", 487588310), 10)) {
         NBTTagList var2 = var1.getCompoundTag(S.d("0MFcAgE4hFU9OTFLbMc=", -1882524095)).getTagList(S.d("5GeSoU031Qw=", -141143322), 8);

         for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            if (clean(var2.getStringTagAt(var3)).toLowerCase().contains(S.d("1XuGctVvl/pligGe76sbXH0do8pPrhLZrCXDS4GX", -1237685252))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static Entity find(Minecraft var0, String var1) {
      for (EntityPlayer var3 : var0.theWorld.playerEntities) {
         if (var3 != var0.thePlayer && !var1.isEmpty() && (var1.equalsIgnoreCase(var3.getName()) || var1.toLowerCase().contains(var3.getName().toLowerCase()))) {
            return var3;
         }
      }

      return var0.pointedEntity;
   }

   private boolean lookingAt(Minecraft var1) {
      MovingObjectPosition var2 = var1.objectMouseOver;
      return var2 != null && var2.typeOfHit == MovingObjectType.ENTITY && var2.entityHit == this.target || var1.pointedEntity == this.target;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != Recovered_42.Step.IDLE) {
         Minecraft var2 = Minecraft.getMinecraft();
         long var3 = System.currentTimeMillis();
         if (!this.enabled.getBoolean() || var2.thePlayer == null || var2.theWorld != this.world || this.target == null || this.target.isDead) {
            this.stop(null);
         } else if (this.step == Recovered_42.Step.PICK) {
            if (var3 > this.giveUpAt) {
               this.stop(null);
            }
         } else if (!this.lookingAt(var2)) {
            this.stop(
               S.d("gxAXzdbYsSKOsWq9vIT+jfqvdqrwHwi6S5OZV6uYLOa0A7w266da47QzVLfkex/nDSZ8Z/KuexoBQ+HWVKU=", 2137321670)
                  + this.targetName
                  + S.d("pAZtIw==", -1547769654)
                  + this.sent
                  + S.d("zU7sgiT9z27g3IrpD/NyAhuPhZVl2Q==", -1524730889)
            );
         } else if (var3 > this.giveUpAt) {
            this.stop(
               S.d("BJLV+/RgimsT03HeIkKQsQUS+YVK8RrZlXQcj3nTyKKVchB2VUrfC0lFkYwSr2DSHZ/VpPeU8ZNKOTT02s/XQ1Lv4W3kI9doCpc3qNgaVLkwb6wusETfqHA2uTg=", 1192863826)
                  + this.sent
                  + S.d("3Wg=", 840925547)
            );
         } else if (var3 >= this.nextAt) {
            if (this.step == Recovered_42.Step.REOPEN) {
               if (var2.currentScreen != null) {
                  var2.thePlayer.closeScreen();
               }

               MovingObjectPosition var10 = new MovingObjectPosition(this.target, this.target.getPositionVector().addVector(0.0, this.target.height / 2.0, 0.0));
               var2.playerController.isPlayerRightClickingOnEntity(var2.thePlayer, this.target, var10);
               var2.playerController.interactWithEntitySendPacket(var2.thePlayer, this.target);
               this.next(Recovered_42.Step.REPORT, var3);
            } else if (var2.currentScreen instanceof GuiChest && var2.thePlayer.openContainer instanceof ContainerChest) {
               ContainerChest var5 = (ContainerChest)var2.thePlayer.openContainer;
               IInventory var6 = var5.getLowerChestInventory();
               String var7 = this.step == Recovered_42.Step.REPORT ? S.d("jl7YVRCdDo/g9FaXAcAk85KvbzVuQCBZin0=", 258265660) : this.reason;

               for (int var8 = 0; var8 < var6.getSizeInventory(); var8++) {
                  ItemStack var9 = var6.getStackInSlot(var8);
                  if (var9 != null && var7.equalsIgnoreCase(clean(var9.getDisplayName())) && (this.step != Recovered_42.Step.REASON || isReason(var9))) {
                     var2.playerController.windowClick(var5.windowId, var8, 0, 0, var2.thePlayer);
                     if (this.step == Recovered_42.Step.REPORT) {
                        this.next(Recovered_42.Step.REASON, var3);
                        return;
                     } else {
                        this.sent++;
                        this.left--;
                        if (this.left <= 0) {
                           this.stop(
                              S.d("dpj6ooiz/a2oSbOVpT0b/08rlgFLmg==", -398354190)
                                 + this.targetName
                                 + S.d("QcYXqHF1TZOTUA==", 1895757398)
                                 + this.reason
                                 + S.d("8Rc=", 1944990228)
                                 + this.sent
                                 + S.d("b9Q3iREmOGsExLZbGOA=", 1944469862)
                           );
                           return;
                        } else {
                           this.next(Recovered_42.Step.REOPEN, var3);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void next(Recovered_42.Step var1, long var2) {
      this.step = var1;
      this.nextAt = var2 + this.delay.getInt(600);
      this.giveUpAt = this.nextAt + 5000L;
   }

   private void stop(String var1) {
      this.step = Recovered_42.Step.IDLE;
      this.target = null;
      if (var1 != null) {
         Conditions.message(S.d("JgeSCPGwHs9CCkfMWPbEZmhc4W8=", -7201792), var1);
      }
   }

   private static String clean(String var0) {
      String var1 = EnumChatFormatting.getTextWithoutFormattingCodes(var0);
      return var1 == null ? "" : var1.trim();
   }

   private enum Step {
      IDLE,
      PICK,
      REOPEN,
      REPORT,
      REASON;
   }
}
