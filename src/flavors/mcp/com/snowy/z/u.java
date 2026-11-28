package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

final class u {
   private static final double AIR_PUSH_FROM = 11.0;
   private static final double REACH = 3.0;
   private static final int LAST_HIT_TICKS = 40;
   private static u instance;
   private final Property reduceTicks;
   private final Property whileBlocking;
   private final Property hardReset;
   private final Property forceReduce;
   private final Property autoSprint;
   private boolean resetPending;
   private double resetSpeed;
   private boolean jumpHeld;
   private boolean forwardHeld;
   private long forwardUntil;
   private int ticks = -1;
   private int attackedTick = Integer.MIN_VALUE;
   private int lastHitId = -1;
   private int lastHitTick = Integer.MIN_VALUE;
   private boolean attacking;

   u(Configuration var1, String var2) {
      Claims.register(this, 55, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return false;
         }
      });
      instance = this;
      this.reduceTicks = var1.get(
         var2,
         S.d("3dYMJ1jW45xNcx2lfpSnQx3vxnLBbHck", -537111882),
         3,
         S.d("wWRwGfvAw4xWVzvxFlhGSMil97786xWt0yaKjG64SrAuZvX43PZMC1rFYbjemAi5p/xbL/PHTK7lgpdQFyD7RTGy+3OuExe5hcOYRTbPihs=", -1549894618),
         0,
         5
      );
      var1.getCategory(var2).remove(S.d("YVQ/vslqQLb1mXEwz6iw/w==", -2024551461));
      this.forceReduce = var1.get(
         var2,
         S.d("fQjtzCnEf0DUlfLihmoxNQD1qAWx3bIc", -213523798),
         false,
         S.d(
            "CyPG/iy0KAHXeFN31CIZ5qxmeHccmYa98EUTKkecfI2H1lwNhFM9zU3iTiAtnbNJ5qnMwZUUPUEtBwWIN135qH1glhaE+8h1M13h+7v/E5d/iwBnzt55BOqs9tlDLOdml2l3LiMG5EmWoeSwTv9GJUunUfHr5czlAGRvhIDqenlRsJpmgcIeX7Eb",
            939459138
         )
      );
      this.whileBlocking = var1.get(
         var2,
         S.d("qAgnjMvfYKHHU9U6jXmjmhSSgdLd4cdmIpMW6LjoV3LLwPHe", -1006604988),
         false,
         S.d("OBDjQJ/eID74k+EHUFeLXMs7MFhCbaqlOsFH7QdBRbIeALSQu3czhSobwx62kL84t+A=", -1638442040)
      );
      this.hardReset = var1.get(
         var2,
         S.d("QySrtsTmB7QAJWRexIhmADvwoEc=", 251262333),
         false,
         S.d("MJhOb3T9dICaJ//oNnsSZ68N8ocM3sek5vrUjO0AmQwutOUAlPWSyDi5x8YDBIXZbhdVXZYJ27HfmQcrEdKJFd6qBRPj6+glH0lTGhJZemLWzRhplEI=", 1237773829)
      );
      this.autoSprint = var1.get(
         var2,
         S.d("xNfHxKfFk4ZDqKrQ8Y7p5HZez9oPUw==", -410188509),
         true,
         S.d(
            "tXZ2kinX7coQNixkhtkIpjkiF80QqXR8JCWz91dgeukZZm7BgM3Bcynm91BB7jKOKJHq9SxsGmGb1QQqRtkqtzCHogZdoFF3Y2fJGL117T9q44oRYG3dmj3BnDIcKZ7N0sBSjn624E8ECtf+wLm0rl3v+ZpWsCLhLWdwgU5pA4l3ISEFdyqgxqZW3LS04ROwFL1QrYLfHo3UOw==",
            -1858813771
         )
      );
   }

   Property hardResetProp() {
      return this.hardReset;
   }

   Property forceReduceProp() {
      return this.forceReduce;
   }

   Property autoSprintProp() {
      return this.autoSprint;
   }

   Property reduceTicksProp() {
      return this.reduceTicks;
   }

   Property whileBlockingProp() {
      return this.whileBlocking;
   }

   static boolean isAttacking() {
      u var0 = instance;
      return var0 != null && var0.attacking;
   }

   void closeWindow() {
      this.ticks = -1;
   }

   void reset() {
      this.ticks = -1;
      this.resetPending = false;
      this.releaseKeys(true);
   }

   void onVelocity(S12PacketEntityVelocity var1) {
      if (var1.getMotionY() > 0 && this.reduceTicks.getInt(3) != 0) {
         this.ticks = 0;
      }

      if (this.hardReset.getBoolean()) {
         this.armJumpReset(var1);
      }
   }

   void armJumpReset(S12PacketEntityVelocity var1) {
      double var2 = var1.getMotionX() / 8000.0;
      double var4 = var1.getMotionZ() / 8000.0;
      this.resetPending = true;
      this.resetSpeed = Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void hardResetNow(Minecraft var1) {
      this.jumpResetNow(var1, true);
   }

   void jumpResetNow(Minecraft var1, boolean var2) {
      if (this.resetPending) {
         this.resetPending = false;
         EntityPlayerSP var3 = var1.thePlayer;
         if (!var3.isBurning() && !var3.isPotionActive(Potion.jump) && !var3.isPotionActive(Potion.poison) && !var3.isPotionActive(Potion.wither)) {
            KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), true);
            this.jumpHeld = true;
            if (var2) {
               double var4 = Math.max(0.0, Math.min(1.0, (this.resetSpeed - 0.45) / 0.3));
               long var6 = 180L + Math.round(180.0 * var4);
               this.forwardUntil = Math.max(this.forwardUntil, System.currentTimeMillis() + var6);
               if (!physicallyDown(var1.gameSettings.keyBindForward)) {
                  KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), true);
                  this.forwardHeld = true;
               }
            }
         }
      }
   }

   void releaseKeys(boolean var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      this.resetPending = false;
      if (var2.gameSettings != null) {
         if (this.jumpHeld) {
            this.jumpHeld = false;
            if (!physicallyDown(var2.gameSettings.keyBindJump)) {
               KeyBinding.setKeyBindState(var2.gameSettings.keyBindJump.getKeyCode(), false);
            }
         }

         if (this.forwardHeld && (var1 || System.currentTimeMillis() >= this.forwardUntil)) {
            this.forwardHeld = false;
            if (!physicallyDown(var2.gameSettings.keyBindForward)) {
               KeyBinding.setKeyBindState(var2.gameSettings.keyBindForward.getKeyCode(), false);
            }
         }
      }
   }

   private static boolean physicallyDown(KeyBinding var0) {
      int var1 = var0.getKeyCode();
      return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : var1 > 0 && Keyboard.isKeyDown(var1);
   }

   void onPacketSend(Packet<?> var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var3 != null && var2.theWorld != null && t.isAttack(var1)) {
         this.attackedTick = var3.ticksExisted;
         Entity var4 = ((C02PacketUseEntity)var1).getEntityFromWorld(var2.theWorld);
         if (var4 instanceof EntityPlayer && var3.getDistanceToEntity(var4) < 11.0) {
            this.lastHitId = var4.getEntityId();
            this.lastHitTick = var3.ticksExisted;
         }
      }
   }

   void onPreUpdate() {
      Minecraft var1 = Minecraft.getMinecraft();
      EntityPlayerSP var2 = var1.thePlayer;
      if (var2 != null && var1.theWorld != null && !var2.isDead) {
         if (this.hardReset.getBoolean()) {
            this.hardResetNow(var1);
         }

         if (this.ticks >= 0 && this.ticks < this.reduceTicks.getInt(3) && var1.currentScreen == null) {
            this.ticks++;
            if (!Claims.blocked(this, Claims.Resource.ATTACK)) {
               if (!TickActions.busy()) {
                  if (!var2.isUsingItem() || this.whileBlocking.getBoolean() && var2.isBlocking()) {
                     boolean var3 = var2.isSprinting() && GameAccess.serverSprinting(var2);
                     if (!var3 && EnchantmentHelper.getKnockbackModifier(var2) <= 0) {
                        if (this.autoSprint.getBoolean() && this.ticks < this.reduceTicks.getInt(3) && this.anyTarget(var1)) {
                           ServerSprint.prepareStart(var2);
                        }
                     } else {
                        EntityPlayer var4 = this.forceReduce.getBoolean() ? farthestBeyond(var1, 11.0) : null;
                        if (var4 != null) {
                           this.hit(var1, var4);
                        } else {
                           MovingObjectPosition var5 = var1.objectMouseOver;
                           if (var5 != null && var5.entityHit instanceof EntityPlayer && enemy(var1, (EntityPlayer)var5.entityHit)) {
                              this.hit(var1, (EntityPlayer)var5.entityHit);
                           } else {
                              EntityPlayer var6 = null;
                              float[] var7 = null;
                              Entity var8 = var2.ticksExisted - this.lastHitTick <= 40 ? var1.theWorld.getEntityByID(this.lastHitId) : null;
                              if (var8 instanceof EntityPlayer && enemy(var1, (EntityPlayer)var8)) {
                                 var7 = lookInReach(var1, (EntityPlayer)var8);
                                 var6 = var7 != null ? (EntityPlayer)var8 : null;
                              }

                              if (var6 == null) {
                                 double var9 = Double.MAX_VALUE;

                                 for (EntityPlayer var12 : var1.theWorld.playerEntities) {
                                    if (enemy(var1, var12)) {
                                       double var13 = var2.getDistanceSqToEntity(var12);
                                       if (!(var13 >= var9)) {
                                          float[] var15 = lookInReach(var1, var12);
                                          if (var15 != null) {
                                             var9 = var13;
                                             var6 = var12;
                                             var7 = var15;
                                          }
                                       }
                                    }
                                 }
                              }

                              if (var6 != null && RotationManager.get().aim(this, 55, var7[0], var7[1], true)) {
                                 this.hit(var1, var6);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private boolean anyTarget(Minecraft var1) {
      if (this.forceReduce.getBoolean() && farthestBeyond(var1, 11.0) != null) {
         return true;
      }

      MovingObjectPosition var2 = var1.objectMouseOver;
      if (var2 != null && var2.entityHit instanceof EntityPlayer && enemy(var1, (EntityPlayer)var2.entityHit)) {
         return true;
      }

      for (EntityPlayer var4 : var1.theWorld.playerEntities) {
         if (enemy(var1, var4) && lookInReach(var1, var4) != null) {
            return true;
         }
      }

      return false;
   }

   private void hit(Minecraft var1, EntityPlayer var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      if (var1.playerController != null) {
         this.attacking = true;

         try {
            var3.swingItem();
            var1.playerController.attackEntity(var3, var2);
         } finally {
            this.attacking = false;
         }

         this.attackedTick = var3.ticksExisted;
      }
   }

   private static float[] lookInReach(Minecraft var0, EntityPlayer var1) {
      EntityPlayerSP var2 = var0.thePlayer;
      Vec3 var3 = var2.getPositionEyes(1.0F);
      double var4 = var1.getCollisionBorderSize();
      AxisAlignedBB var6 = var1.getEntityBoundingBox().expand(var4, var4, var4).contract(0.05, 0.05, 0.05);
      Vec3 var7 = new Vec3(
         Math.max(var6.minX, Math.min(var3.xCoord, var6.maxX)),
         Math.max(var6.minY, Math.min(var3.yCoord, var6.maxY)),
         Math.max(var6.minZ, Math.min(var3.zCoord, var6.maxZ))
      );
      if (var3.distanceTo(var7) > 3.0) {
         return null;
      }

      if (var0.theWorld.rayTraceBlocks(var3, var7, false, true, false) != null) {
         return null;
      }

      double var8 = var7.xCoord - var3.xCoord;
      double var10 = var7.yCoord - var3.yCoord;
      double var12 = var7.zCoord - var3.zCoord;
      float var14 = (float)Math.toDegrees(Math.atan2(var12, var8)) - 90.0F;
      float var15 = (float)(-Math.toDegrees(Math.atan2(var10, Math.hypot(var8, var12))));
      return new float[]{var14, var15};
   }

   private static boolean enemy(Minecraft var0, EntityPlayer var1) {
      return alive(var0, var1) && !Teams.isTeammate(var0, var1);
   }

   private static EntityPlayer farthestBeyond(Minecraft var0, double var1) {
      EntityPlayer var3 = null;
      double var4 = -1.0;

      for (EntityPlayer var7 : var0.theWorld.playerEntities) {
         if (alive(var0, var7)) {
            double var8 = var0.thePlayer.getDistanceToEntity(var7);
            if (var8 >= var1 && var8 > var4) {
               var3 = var7;
               var4 = var8;
            }
         }
      }

      return var3;
   }

   private static boolean alive(Minecraft var0, EntityPlayer var1) {
      return var1 != var0.thePlayer && !var1.isDead && var1.deathTime <= 0 && var1.getHealth() > 0.0F && !Bots.isBot(var0, var1);
   }
}
