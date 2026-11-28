package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_18 extends Mod {
   private final Property delay;
   private final Property holdTime;
   private final Property blocksOnly;
   private final Property placeable;
   private final Property skipInteractables;
   private final Property pitchCheck;
   private final Property fewerPackets;
   private final Random random = new Random();
   private long heldSince;
   private boolean fast;

   public Recovered_18(Configuration var1) {
      super(
         var1,
         S.d("TWBhaVR+uszUlegHqWuooowzbXo=", 1099865378),
         S.d("uJqPG+jX9PyCPhh+", 14089226),
         S.d("0ljTPx0w+Po2srMGRYCdLVMWj4/r3WBrNEmhOFVMu7ZeehIEGt6Oa8SzqwB/CBb7381C9glsOnyoME21ZiARo4SXfm0aeKyLUMw8m5msASgEFNoEHxR+WLq7m4hwmA==", -695161520)
      );
      this.delay = this.num(
         S.d("WC0Z44qYDDF3ZQHrsQY=", -1050698112),
         S.d("yfp0LDghZpGyhQ==", 1802402580),
         1,
         1,
         3,
         S.d("JgcsDM9rcyA0L+ir", 659310842),
         S.d("YzneVMY39RBRDaWhaGMWp3/hdyuWB4fn84V7h2WZ6e6x7oE1WCfSLAdp72ZqYdnQ3iduuk9y1kFcvCaZ6G5drW4HmQI584QfdufaYAljNk0=", -1998816618)
      );
      this.holdTime = this.num(
         S.d("kt/AnD/TMwDDMF8YI+w=", 1099908493),
         S.d("YgGEAcN+C6+R8QavNG6Gr1/j", -1403466141),
         0,
         0,
         500,
         S.d("Dpd7SA==", -861672823),
         S.d("cb/+LFKsecBb9DBKCfThT86kxdzU8+ViTf0IgxIqNNwQ62weXmrHCssjdL/D/qlWsZuDyHE9IUHFuEvuYWcRLRHz4yg4C+3qsxJl7W1M874fCFTDDImhCANHkyk=", -1775525313)
      );
      this.fewerPackets = this.bool(
         S.d("mGZG/2TyMOYpleI/Nso=", -526810677),
         S.d("THctcU0SbybXD7CoXoNP+8TlBKd7YNelpvs=", -323718730),
         true,
         S.d("LWpGnLIDx6O8ssRtFE7AnVd43Q+r2+K+V6/XMiQZaBED37GlhYm20v48tOY9AUsQXG0Sybip9MJojqul1OevXbqM0DfL00Zf3q061+vGI76BGH5Djjs=", -1207883104)
      );
      this.blocksOnly = this.bool(
         S.d("j2P6WNM0Y2CpS12xxGkPMcVgGhI=", -1663443416),
         S.d("tfsL+3buM2Ly07MwCtwc+ZLz5Em2UA==", 1168004284),
         true,
         S.d("qtB3lJ284DURW0zkKXlxLjxetlLIIZ1CUTAkj0PoieDWSuUcxbFjqbC59bnfrtyObiBgAw==", 1705034793)
      );
      this.placeable = this.bool(
         S.d("C7CDOssVjPdt7FCKGjHeNlgwZwA=", 12790314),
         S.d("lz0dNnYmRJeU5CvM9qIHpKzTZ+YOnmM2v2ZlTw==", -189413794),
         true,
         S.d("c2No6LUOPOUW0UEPfUDlX/Qr81UErCiMroYqs2Hj6sGcJKHIFBwDA7nffeuYdaW3OzNcJ4mB/YYOwYFGx47qJPeOAmndGAFJNxM=", 1869014802)
      );
      this.skipInteractables = this.bool(
         S.d("4y+W6BSfn+eiGm6fIhqq+UWgPok=", -1285548976),
         S.d("nnObDernyNr6rgCFjPl59AXiWAJSxDxQAcd/cg2m3MsOFmJF", -1582691899),
         true,
         S.d(
            "5ZEMpJjPap4Dxk3FVIpImlZyTjda/t9b/TwlLfJuJV8S2Ao1UJk2WDq0KmxbEJZfEGtINDqJjDs8Hzk7/YHAVz1C/V6dFE9E1U8iD30B2E99WPpLkLBX8opYvuOFTnZOe7GZAQ==",
            1448402366
         )
      );
      this.pitchCheck = this.bool(
         S.d("ywKBDQSC76tBPQHaMWd+7aiWfss=", 1438270081),
         S.d("uuRIWFGK4CT1rFbdaO2GUTlUdM9mWdvi", -858835077),
         false,
         S.d("f4Fk5S6K4G0l2+51MWyVkvsAI6AOrQAr+LRyjxy7t1nbbPnL6JSDQQ0QeZ+YiBDU", -1285985866)
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(1));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.thePlayer != null && var2.theWorld != null) {
         boolean var3 = var2.currentScreen == null && var2.inGameHasFocus && (var2.gameSettings.keyBindUseItem.isKeyDown() || Mouse.isButtonDown(1));
         long var4 = System.currentTimeMillis();
         if (!var3) {
            this.heldSince = 0L;
            this.fast = false;
         } else {
            if (this.heldSince == 0L) {
               this.heldSince = var4;
            }

            this.fast = var4 - this.heldSince >= this.holdTime.getInt(0) && this.allowed(var2);
            if (this.fast) {
               int var6 = this.delay.getInt(1);
               if (GameAccess.rightClickDelay(var2) > var6) {
                  GameAccess.setRightClickDelay(var2, var6);
               }
            }
         }
      }
   }

   private boolean allowed(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      ItemStack var3 = var2.getHeldItem();
      boolean var4 = var3 != null && var3.getItem() instanceof ItemBlock;
      if (this.blocksOnly.getBoolean() && !var4) {
         return false;
      } else if (this.pitchCheck.getBoolean() && var2.rotationPitch < 70.0F) {
         return false;
      } else {
         MovingObjectPosition var5 = var2.rayTrace(var1.playerController.getBlockReachDistance(), 1.0F);
         boolean var6 = var5 != null && var5.typeOfHit == MovingObjectType.BLOCK;
         if (this.skipInteractables.getBoolean() && var6 && interactive(var1.theWorld.getBlockState(var5.getBlockPos()).getBlock())) {
            return false;
         } else {
            return this.placeable.getBoolean() && var4
               ? var6 && ((ItemBlock)var3.getItem()).canPlaceBlockOnSide(var1.theWorld, var5.getBlockPos(), var5.sideHit, var2, var3)
               : true;
         }
      }
   }

   private static boolean interactive(Block var0) {
      return var0 instanceof BlockContainer
         || var0 instanceof BlockWorkbench
         || var0 instanceof BlockBed
         || var0 instanceof BlockDoor
         || var0 instanceof BlockTrapDoor
         || var0 instanceof BlockFenceGate
         || var0 instanceof BlockButton
         || var0 instanceof BlockLever
         || var0 instanceof BlockAnvil;
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (this.fast && this.fewerPackets.getBoolean() && var1 instanceof C08PacketPlayerBlockPlacement) {
         C08PacketPlayerBlockPlacement var2 = (C08PacketPlayerBlockPlacement)var1;
         ItemStack var3 = var2.getStack();
         return var2.getPlacedBlockDirection() == 255 && var3 != null && var3.getItem() instanceof ItemBlock && this.random.nextFloat() < 0.7F;
      } else {
         return false;
      }
   }

   @Override
   protected void onDisable() {
      this.heldSince = 0L;
      this.fast = false;
   }
}
