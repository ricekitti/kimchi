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
         var1 = new C01(((C01PacketChatMessage)var0).func_149439_c());
      } else if (var0 instanceof C02PacketUseEntity) {
         C02PacketUseEntity var2 = (C02PacketUseEntity)var0;
         Minecraft var3 = Minecraft.func_71410_x();
         var1 = new C02(
            Entity.of(var3.field_71441_e == null ? null : var2.func_149564_a(var3.field_71441_e)), var2.func_149565_c().name(), Vec3.of(var2.func_179712_b())
         );
      } else if (var0 instanceof C03PacketPlayer) {
         C03PacketPlayer var4 = (C03PacketPlayer)var0;
         C03 var10 = new C03(var4.func_149465_i());
         if (var4.func_149466_j()) {
            var10.position = new Vec3(var4.func_149464_c(), var4.func_149467_d(), var4.func_149472_e());
         }

         if (var4.func_149463_k()) {
            var10.yaw = var4.func_149462_g();
            var10.pitch = var4.func_149470_h();
         }

         var1 = var10;
      } else if (var0 instanceof C07PacketPlayerDigging) {
         C07PacketPlayerDigging var5 = (C07PacketPlayerDigging)var0;
         var1 = new C07(Vec3.of(var5.func_179715_a()), var5.func_180762_c().name(), var5.func_179714_b() == null ? null : var5.func_179714_b().name());
      } else if (var0 instanceof C08PacketPlayerBlockPlacement) {
         C08PacketPlayerBlockPlacement var6 = (C08PacketPlayerBlockPlacement)var0;
         boolean var11 = var6.func_149568_f() == 255;
         var1 = new C08(
            ItemStack.of(var6.func_149574_g()),
            var11 ? null : Vec3.of(var6.func_179724_a()),
            var6.func_149568_f(),
            new Vec3(var6.func_149573_h(), var6.func_149569_i(), var6.func_149575_j())
         );
      } else if (var0 instanceof C09PacketHeldItemChange) {
         var1 = new C09(((C09PacketHeldItemChange)var0).func_149614_c());
      } else if (var0 instanceof C0APacketAnimation) {
         var1 = new C0A();
      } else if (var0 instanceof C0BPacketEntityAction) {
         C0BPacketEntityAction var7 = (C0BPacketEntityAction)var0;
         var1 = new C0B(var7.func_180764_b().name(), var7.func_149512_e());
      } else if (var0 instanceof C0DPacketCloseWindow) {
         var1 = new C0D(intField(var0));
      } else if (var0 instanceof C0EPacketClickWindow) {
         C0EPacketClickWindow var8 = (C0EPacketClickWindow)var0;
         C0E var12 = new C0E(var8.func_149548_c(), var8.func_149544_d(), var8.func_149543_e(), var8.func_149542_h(), ItemStack.of(var8.func_149546_g()));
         var12.action = var8.func_149547_f();
         var1 = var12;
      } else if (var0 instanceof C0FPacketConfirmTransaction) {
         C0FPacketConfirmTransaction var9 = (C0FPacketConfirmTransaction)var0;
         var1 = new C0F(var9.func_149532_c(), var9.func_149533_d());
      } else if (var0 instanceof C16PacketClientStatus) {
         var1 = new C16(((C16PacketClientStatus)var0).func_149435_c().name());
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
         var1 = new S02(var2.func_179841_c(), var2.func_148915_c() == null ? "" : var2.func_148915_c().func_150254_d());
      } else if (var0 instanceof S04PacketEntityEquipment) {
         S04PacketEntityEquipment var7 = (S04PacketEntityEquipment)var0;
         var1 = new S04(var7.func_149389_d(), var7.func_149388_e(), ItemStack.of(var7.func_149390_c()));
      } else if (var0 instanceof S06PacketUpdateHealth) {
         S06PacketUpdateHealth var8 = (S06PacketUpdateHealth)var0;
         var1 = new S06(var8.func_149332_c(), var8.func_149331_e(), var8.func_149330_d());
      } else if (var0 instanceof S08PacketPlayerPosLook) {
         S08PacketPlayerPosLook var9 = (S08PacketPlayerPosLook)var0;
         HashSet var3 = new HashSet();

         for (Object var5 : var9.func_179834_f()) {
            var3.add(var5.toString());
         }

         var1 = new S08(new Vec3(var9.func_148932_c(), var9.func_148928_d(), var9.func_148933_e()), var9.func_148931_f(), var9.func_148930_g(), var3);
      } else if (var0 instanceof S0BPacketAnimation) {
         S0BPacketAnimation var10 = (S0BPacketAnimation)var0;
         var1 = new S0B(var10.func_148978_c(), var10.func_148977_d());
      } else if (var0 instanceof S12PacketEntityVelocity) {
         S12PacketEntityVelocity var11 = (S12PacketEntityVelocity)var0;
         var1 = new S12(var11.func_149412_c(), new Vec3(var11.func_149411_d() / 8000.0, var11.func_149410_e() / 8000.0, var11.func_149409_f() / 8000.0));
      } else if (var0 instanceof S19PacketEntityStatus) {
         S19PacketEntityStatus var12 = (S19PacketEntityStatus)var0;
         Minecraft var19 = Minecraft.func_71410_x();
         net.minecraft.entity.Entity var22 = var19.field_71441_e == null ? null : var12.func_149161_a(var19.field_71441_e);
         var1 = new S19(var12.func_149160_c(), var22 == null ? -1 : var22.func_145782_y());
      } else if (var0 instanceof S22PacketMultiBlockChange) {
         ArrayList var13 = new ArrayList();

         for (BlockUpdateData var6 : ((S22PacketMultiBlockChange)var0).func_179844_a()) {
            var13.add(new Block(Vec3.of(var6.func_180090_a()), var6.func_180088_c()));
         }

         var1 = new S22(var13);
      } else if (var0 instanceof S23PacketBlockChange) {
         S23PacketBlockChange var14 = (S23PacketBlockChange)var0;
         var1 = new S23(Vec3.of(var14.func_179827_b()), var14.func_180728_a());
      } else if (var0 instanceof S27PacketExplosion) {
         S27PacketExplosion var15 = (S27PacketExplosion)var0;
         ArrayList var21 = new ArrayList();

         for (BlockPos var26 : var15.func_149150_j()) {
            var21.add(Vec3.of(var26));
         }

         var1 = new S27(
            var15.func_149146_i(),
            new Vec3(var15.func_149148_f(), var15.func_149143_g(), var15.func_149145_h()),
            new Vec3(var15.func_149149_c(), var15.func_149144_d(), var15.func_149147_e()),
            var21
         );
      } else if (var0 instanceof S29PacketSoundEffect) {
         S29PacketSoundEffect var16 = (S29PacketSoundEffect)var0;
         var1 = new S29(
            var16.func_149212_c(), new Vec3(var16.func_149207_d(), var16.func_149211_e(), var16.func_149210_f()), var16.func_149208_g(), var16.func_149209_h()
         );
      } else if (var0 instanceof S2FPacketSetSlot) {
         S2FPacketSetSlot var17 = (S2FPacketSetSlot)var0;
         var1 = new S2F(var17.func_149175_c(), var17.func_149173_d(), ItemStack.of(var17.func_149174_e()));
      } else if (var0 instanceof S45PacketTitle) {
         S45PacketTitle var18 = (S45PacketTitle)var0;
         var1 = new S45(
            var18.func_179807_a().name(),
            var18.func_179805_b() == null ? "" : var18.func_179805_b().func_150254_d(),
            var18.func_179806_c(),
            var18.func_179804_d(),
            var18.func_179803_e()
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
