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

public final class Recovered_2m extends Mod {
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

   public Recovered_2m(Configuration var1) {
      super(
         var1,
         S.d("9JpkKD7uXcyNokjpK2Gw2cZP8OA=", -1363908670),
         S.d("AwBByQ5czLFK66Nh", 1618847493),
         S.d("GmwI2hEDa8HrEnm1suZg2AQ4IQLupPi814JkxquSB4XEfaldmVrOVZAcf4ksNNPZHR6fznwEf0A+uU6keU6YVlnyAEhIbz7aFW0HqTUAdq3gTzLKAyj2CRTG9Z0ORw==", 316149287)
      );
      this.delay = this.num(
         S.d("ZS3sl7iw5eeCnJmP/mg=", 1318025876),
         S.d("wkR4WIAv/qKCGQ==", 1615949384),
         1,
         1,
         3,
         S.d("65KxbZNxUPFNNNP9", 1346142068),
         S.d("n9uzHNMUtQkIuwirOZtJPjrkwJOHk+XqpHBrMihl4ttBKlFKqHnc0RmWM78i/dN6nJJ3ivYafrvnAuqMF643bnWncO+RKJIcRn/lAs8I/zY=", -37023579)
      );
      this.holdTime = this.num(
         S.d("RClGwrxmn7JEpa1MqBc=", 264268688),
         S.d("NqBm07zLm+hz1bwAW9YrEp2y", -696658649),
         0,
         0,
         500,
         S.d("wMRl4w==", -526173031),
         S.d("4pFvyw87b1J9tteDr3VItODhpkpUvNFsdG/K70KaWfts6r6wu/j0wCMrGo66p61uV7LN4M2mpx3Ocr2DwrGW6ZqpGyylnqzMJDZdjfEl2gsBzpehoPRu107hi14=", 1304700768)
      );
      this.fewerPackets = this.bool(
         S.d("4l+0IfKbG6qTUHOWxn8=", -1299216605),
         S.d("sZ/x9rDFeLYrf4FNJd1/cVorsUUsA5yCrQo=", 968671035),
         true,
         S.d("fywNS2d1Qy3iOCsYwX/t+CxFGKp9TNApUHua3Nz0Hy1SuhtKZZzQL/ldpe2g8kmtlk6tIm16kSckTuf/GUmVG/nLDTrBXc/uv7jGp3JxkkUHDUFt9jY=", 1778142038)
      );
      this.blocksOnly = this.bool(
         S.d("yis3qPsiBjCO9rlpKOLS9Y3IZj8=", -1354843817),
         S.d("k4TBRK9HI/u8TENsti6qebpcv1ENqQ==", -709902567),
         true,
         S.d("wTsvLxIp4uvjhGcNz6ehgy9ir4ikI0MU4Bfh8osHwA5W1d/cwqprmOjZra/veqFFI46bjQ==", 654502496)
      );
      this.placeable = this.bool(
         S.d("JGmkZTHQ3vABYr4PipNxaewZiDU=", -1414115034),
         S.d("PuHk6xSYa29XPgKXESKq0p2ksAMq77Qs7CYY3A==", 1419559717),
         true,
         S.d("1dnxJWJEZvAaE3iFZ1k2badJPwlVYuPtambS+jWPuOb0kS1dpZljvL5uGlIXu6h/YoXUAk1N9l6kDSUQyjK8topFxqNAnJ7IUe0=", 857558379)
      );
      this.skipInteractables = this.bool(
         S.d("H/2Vf303JEXPVtYz+uPhw/9cOh4=", -1216841928),
         S.d("H3ivZSqPvZgtryvkPg2qQoVJN/XY6R/4MW32c8Jdsh+gQqXa", 1427657367),
         true,
         S.d(
            "ab3dQcOf1pNcRs42PLNVH2U9TOjtKTbas8JTd8qsGfjM918u5+DP3gaLtKLqWtYY7fQdMPMbMobMjqWjJ0ZZJ9S76TqhCarzjfGlct/koxoNN5cf/Rasn+vgSR79YfY3Z4lCQA==",
            274165345
         )
      );
      this.pitchCheck = this.bool(
         S.d("0BjVtpzkvlQ596zgmrz24lxvis8=", -1224605229),
         S.d("qbEtUVZkyepo3k1VW8D8sqHwvEssyALO", 971303211),
         false,
         S.d("qM4W66LKNLrAVAOwj+ZFWqAOK7KZNPO845A3VtEk3m7w4wwAAd6aSBpPDvJ9Vu4f", 2070760693)
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(1));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.field_71439_g != null && var2.field_71441_e != null) {
         boolean var3 = var2.field_71462_r == null && var2.field_71415_G && (var2.field_71474_y.field_74313_G.func_151470_d() || Mouse.isButtonDown(1));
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
      EntityPlayerSP var2 = var1.field_71439_g;
      ItemStack var3 = var2.func_70694_bm();
      boolean var4 = var3 != null && var3.func_77973_b() instanceof ItemBlock;
      if (this.blocksOnly.getBoolean() && !var4) {
         return false;
      } else if (this.pitchCheck.getBoolean() && var2.field_70125_A < 70.0F) {
         return false;
      } else {
         MovingObjectPosition var5 = var2.func_174822_a(var1.field_71442_b.func_78757_d(), 1.0F);
         boolean var6 = var5 != null && var5.field_72313_a == MovingObjectType.BLOCK;
         if (this.skipInteractables.getBoolean() && var6 && interactive(var1.field_71441_e.func_180495_p(var5.func_178782_a()).func_177230_c())) {
            return false;
         } else {
            return this.placeable.getBoolean() && var4
               ? var6 && ((ItemBlock)var3.func_77973_b()).func_179222_a(var1.field_71441_e, var5.func_178782_a(), var5.field_178784_b, var2, var3)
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
         ItemStack var3 = var2.func_149574_g();
         return var2.func_149568_f() == 255 && var3 != null && var3.func_77973_b() instanceof ItemBlock && this.random.nextFloat() < 0.7F;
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
