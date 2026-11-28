package com.snowy.script;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData;
import net.minecraft.util.BlockPos;

public final class Packets {
   private Packets() {
   }

   static CPacket sent(Packet<?> var0) {
      CPacket var1;
      if (var0 instanceof C01PacketChatMessage) {
         var1 = new C01(((C01PacketChatMessage)var0).getMessage());
      } else if (var0 instanceof C02PacketUseEntity) {
         C02PacketUseEntity var2 = (C02PacketUseEntity)var0;
         Minecraft var3 = Minecraft.getMinecraft();
         var1 = new C02(Entity.of(var3.theWorld == null ? null : var2.getEntityFromWorld(var3.theWorld)), var2.getAction().name(), Vec3.of(var2.getHitVec()));
      } else if (var0 instanceof C03PacketPlayer) {
         C03PacketPlayer var4 = (C03PacketPlayer)var0;
         C03 var10 = new C03(var4.isOnGround());
         if (var4.isMoving()) {
            var10.position = new Vec3(var4.getPositionX(), var4.getPositionY(), var4.getPositionZ());
         }

         if (var4.getRotating()) {
            var10.yaw = var4.getYaw();
            var10.pitch = var4.getPitch();
         }

         var1 = var10;
      } else if (var0 instanceof C07PacketPlayerDigging) {
         C07PacketPlayerDigging var5 = (C07PacketPlayerDigging)var0;
         var1 = new C07(Vec3.of(var5.getPosition()), var5.getStatus().name(), var5.getFacing() == null ? null : var5.getFacing().name());
      } else if (var0 instanceof C08PacketPlayerBlockPlacement) {
         C08PacketPlayerBlockPlacement var6 = (C08PacketPlayerBlockPlacement)var0;
         boolean var11 = var6.getPlacedBlockDirection() == 255;
         var1 = new C08(
            ItemStack.of(var6.getStack()),
            var11 ? null : Vec3.of(var6.getPosition()),
            var6.getPlacedBlockDirection(),
            new Vec3(var6.getPlacedBlockOffsetX(), var6.getPlacedBlockOffsetY(), var6.getPlacedBlockOffsetZ())
         );
      } else if (var0 instanceof C09PacketHeldItemChange) {
         var1 = new C09(((C09PacketHeldItemChange)var0).getSlotId());
      } else if (var0 instanceof C0APacketAnimation) {
         var1 = new C0A();
      } else if (var0 instanceof C0BPacketEntityAction) {
         C0BPacketEntityAction var7 = (C0BPacketEntityAction)var0;
         var1 = new C0B(var7.getAction().name(), var7.getAuxData());
      } else if (var0 instanceof C0DPacketCloseWindow) {
         var1 = new C0D(intField(var0));
      } else if (var0 instanceof C0EPacketClickWindow) {
         C0EPacketClickWindow var8 = (C0EPacketClickWindow)var0;
         C0E var12 = new C0E(var8.getWindowId(), var8.getSlotId(), var8.getUsedButton(), var8.getMode(), ItemStack.of(var8.getClickedItem()));
         var12.action = var8.getActionNumber();
         var1 = var12;
      } else if (var0 instanceof C0FPacketConfirmTransaction) {
         C0FPacketConfirmTransaction var9 = (C0FPacketConfirmTransaction)var0;
         var1 = new C0F(var9.getWindowId(), var9.getUid());
      } else if (var0 instanceof C16PacketClientStatus) {
         var1 = new C16(((C16PacketClientStatus)var0).getStatus().name());
      } else {
         var1 = new CPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      var1.original = var0;
      return var1;
   }

   public static SPacket received(Packet<?> var0) {
      SPacket var1;
      if (var0 instanceof S02PacketChat) {
         S02PacketChat var2 = (S02PacketChat)var0;
         var1 = new S02(var2.getType(), var2.getChatComponent() == null ? "" : var2.getChatComponent().getFormattedText());
      } else if (var0 instanceof S04PacketEntityEquipment) {
         S04PacketEntityEquipment var7 = (S04PacketEntityEquipment)var0;
         var1 = new S04(var7.getEntityID(), var7.getEquipmentSlot(), ItemStack.of(var7.getItemStack()));
      } else if (var0 instanceof S06PacketUpdateHealth) {
         S06PacketUpdateHealth var8 = (S06PacketUpdateHealth)var0;
         var1 = new S06(var8.getHealth(), var8.getSaturationLevel(), var8.getFoodLevel());
      } else if (var0 instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook var9 = (S08PacketPlayerPosLook)var0;
         HashSet var3 = new HashSet();

         for (Object var5 : var9.func_179834_f()) {
            var3.add(var5.toString());
         }

         var1 = new S08(new Vec3(var9.getX(), var9.getY(), var9.getZ()), var9.getYaw(), var9.getPitch(), var3);
      } else if (var0 instanceof S0BPacketAnimation) {
         S0BPacketAnimation var10 = (S0BPacketAnimation)var0;
         var1 = new S0B(var10.getEntityID(), var10.getAnimationType());
      } else if (var0 instanceof S12PacketEntityVelocity) {
         S12PacketEntityVelocity var11 = (S12PacketEntityVelocity)var0;
         var1 = new S12(var11.getEntityID(), new Vec3(var11.getMotionX() / 8000.0, var11.getMotionY() / 8000.0, var11.getMotionZ() / 8000.0));
      } else if (var0 instanceof S19PacketEntityStatus) {
         S19PacketEntityStatus var12 = (S19PacketEntityStatus)var0;
         Minecraft var19 = Minecraft.getMinecraft();
         net.minecraft.entity.Entity var22 = var19.theWorld == null ? null : var12.getEntity(var19.theWorld);
         var1 = new S19(var12.getOpCode(), var22 == null ? -1 : var22.getEntityId());
      } else if (var0 instanceof S22PacketMultiBlockChange) {
         ArrayList var13 = new ArrayList();

         for (BlockUpdateData var6 : ((S22PacketMultiBlockChange)var0).getChangedBlocks()) {
            var13.add(new Block(Vec3.of(var6.getPos()), var6.getBlockState()));
         }

         var1 = new S22(var13);
      } else if (var0 instanceof S23PacketBlockChange) {
         S23PacketBlockChange var14 = (S23PacketBlockChange)var0;
         var1 = new S23(Vec3.of(var14.getBlockPosition()), var14.getBlockState());
      } else if (var0 instanceof S27PacketExplosion) {
         S27PacketExplosion var15 = (S27PacketExplosion)var0;
         ArrayList var21 = new ArrayList();

         for (BlockPos var26 : var15.getAffectedBlockPositions()) {
            var21.add(Vec3.of(var26));
         }

         var1 = new S27(
            var15.getStrength(),
            new Vec3(var15.getX(), var15.getY(), var15.getZ()),
            new Vec3(var15.func_149149_c(), var15.func_149144_d(), var15.func_149147_e()),
            var21
         );
      } else if (var0 instanceof S29PacketSoundEffect) {
         S29PacketSoundEffect var16 = (S29PacketSoundEffect)var0;
         var1 = new S29(var16.getSoundName(), new Vec3(var16.getX(), var16.getY(), var16.getZ()), var16.getVolume(), var16.getPitch());
      } else if (var0 instanceof S2FPacketSetSlot) {
         S2FPacketSetSlot var17 = (S2FPacketSetSlot)var0;
         var1 = new S2F(var17.func_149175_c(), var17.func_149173_d(), ItemStack.of(var17.func_149174_e()));
      } else if (var0 instanceof S45PacketTitle) {
         S45PacketTitle var18 = (S45PacketTitle)var0;
         var1 = new S45(
            var18.getType().name(),
            var18.getMessage() == null ? "" : var18.getMessage().getFormattedText(),
            var18.getFadeInTime(),
            var18.getDisplayTime(),
            var18.getFadeOutTime()
         );
      } else {
         var1 = new SPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      return var1;
   }

   private static int intField(Object var0) {
      for (Field var4 : var0.getClass().getDeclaredFields()) {
         if (var4.getType() == int.class && !Modifier.isStatic(var4.getModifiers())) {
            try {
               var4.setAccessible(true);
               return var4.getInt(var0);
            } catch (Exception var6) {
               return 0;
            }
         }
      }

      return 0;
   }
}
