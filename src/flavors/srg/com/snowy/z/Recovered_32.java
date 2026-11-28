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

final class Recovered_32 {
   private static final double AIR_PUSH_FROM = 11.0;
   private static final double REACH = 3.0;
   private static final int LAST_HIT_TICKS = 40;
   private static Recovered_32 instance;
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

   Recovered_32(Configuration var1, String var2) {
      Claims.register(this, 55, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return false;
         }
      });
      instance = this;
      this.reduceTicks = var1.get(
         var2,
         S.d("IZwE6xXN6mPN8EjUx2FbudXancMox0uk", 738804821),
         3,
         S.d("QlI9Kci0NnQVNB8GtBtO40md724BAW2ee4XHYEsT9bkkGkdQ7WR8X3Nc5jki5ooE8Yts3Suuj/ovwvWgen6hgzy/ZXnaCEnYttdoMf/YgaA=", -604918341),
         0,
         5
      );
      var1.getCategory(var2).remove(S.d("stkBE1WD5O2W6FZLvAZX/A==", -1548542976));
      this.forceReduce = var1.get(
         var2,
         S.d("PW5s1/4WMdhLEWUPHh4oybjpnQYUmesr", 492737082),
         false,
         S.d(
            "JOrdSSx2G68oNP9Ij+wtKWgxs12za8yGjAoNpTYwSxOZdwXdAdkhV57Sd7UtNHwioGP8Wr6p+1JgWvs2BuhGbDqbRarWi/LG0NV5n1JnIVjyC+bU2MTek+2VyZthP1TCRR8bNduRYejIr1VhmrTAGK73dPSgKTbgL0M84qzQuG/UzOg+eMr1VY+P",
            -1833276939
         )
      );
      this.whileBlocking = var1.get(
         var2,
         S.d("iIT6S9CCU4W0wM0o8WM2+2PIy+JS+TCDI5XFDmB1ZSScGSaA", -1373206556),
         false,
         S.d("JW9GLAys3YD1PJWoJmlSocuLfp5RpPBXh0Lf2Fb3MNmT711/Q7v7sDgKsPZtuwD7TwI=", -347039598)
      );
      this.hardReset = var1.get(
         var2,
         S.d("kye8WeO4Fq0F0dWmDjsZBOPmpKc=", 1924954359),
         false,
         S.d("TTr70lrDxhhB+nOD1t0tNIDipZA7dxrpc+v3GIT26VvcQx2ITGAKrHJHq5CphO3xiFLe+Y6LYQcibrDMpEUNJbA8sPT0Jvw9wRUGhT3PrpIK+n/r99w=", -1052912167)
      );
      this.autoSprint = var1.get(
         var2,
         S.d("hrxsWgzZmLcldm3dUnmU2k60DjYCCQ==", -1087502283),
         true,
         S.d(
            "IzS/49dZyQgt+x+Pfw5sYzSOmjcA3VZnJNVHIdcjA3EO/18M+7TlVZP9SOyg/ZG+rInN6bcxIGCrhylhpUe0drpKiMQkod6b2rHXZAGKT+hAh7J5EbJLvvFh/BAjbrXASLLrUOycCWR2xbIgBMhnaKsmJLbc+pZ/1eyBec/Gg7l1Vv+PyG/dXKGiQdcrvWx/UqYwSSEwAtf+Zw==",
            -1484874425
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
      Recovered_32 var0 = instance;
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
      if (var1.func_149410_e() > 0 && this.reduceTicks.getInt(3) != 0) {
         this.ticks = 0;
      }

      if (this.hardReset.getBoolean()) {
         this.armJumpReset(var1);
      }
   }

   void armJumpReset(S12PacketEntityVelocity var1) {
      double var2 = var1.func_149411_d() / 8000.0;
      double var4 = var1.func_149409_f() / 8000.0;
      this.resetPending = true;
      this.resetSpeed = Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void hardResetNow(Minecraft var1) {
      this.jumpResetNow(var1, true);
   }

   void jumpResetNow(Minecraft var1, boolean var2) {
      if (this.resetPending) {
         this.resetPending = false;
         EntityPlayerSP var3 = var1.field_71439_g;
         if (!var3.func_70027_ad()
            && !var3.func_70644_a(Potion.field_76430_j)
            && !var3.func_70644_a(Potion.field_76436_u)
            && !var3.func_70644_a(Potion.field_82731_v)) {
            KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), true);
            this.jumpHeld = true;
            if (var2) {
               double var4 = Math.max(0.0, Math.min(1.0, (this.resetSpeed - 0.45) / 0.3));
               long var6 = 180L + Math.round(180.0 * var4);
               this.forwardUntil = Math.max(this.forwardUntil, System.currentTimeMillis() + var6);
               if (!physicallyDown(var1.field_71474_y.field_74351_w)) {
                  KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), true);
                  this.forwardHeld = true;
               }
            }
         }
      }
   }

   void releaseKeys(boolean var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      this.resetPending = false;
      if (var2.field_71474_y != null) {
         if (this.jumpHeld) {
            this.jumpHeld = false;
            if (!physicallyDown(var2.field_71474_y.field_74314_A)) {
               KeyBinding.func_74510_a(var2.field_71474_y.field_74314_A.func_151463_i(), false);
            }
         }

         if (this.forwardHeld && (var1 || System.currentTimeMillis() >= this.forwardUntil)) {
            this.forwardHeld = false;
            if (!physicallyDown(var2.field_71474_y.field_74351_w)) {
               KeyBinding.func_74510_a(var2.field_71474_y.field_74351_w.func_151463_i(), false);
            }
         }
      }
   }

   private static boolean physicallyDown(KeyBinding var0) {
      int var1 = var0.func_151463_i();
      return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : var1 > 0 && Keyboard.isKeyDown(var1);
   }

   void onPacketSend(Packet<?> var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var3 != null && var2.field_71441_e != null && Recovered_2f.isAttack(var1)) {
         this.attackedTick = var3.field_70173_aa;
         Entity var4 = ((C02PacketUseEntity)var1).func_149564_a(var2.field_71441_e);
         if (var4 instanceof EntityPlayer && var3.func_70032_d(var4) < 11.0) {
            this.lastHitId = var4.func_145782_y();
            this.lastHitTick = var3.field_70173_aa;
         }
      }
   }

   void onPreUpdate() {
      Minecraft var1 = Minecraft.func_71410_x();
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var2 != null && var1.field_71441_e != null && !var2.field_70128_L) {
         if (this.hardReset.getBoolean()) {
            this.hardResetNow(var1);
         }

         if (this.ticks >= 0 && this.ticks < this.reduceTicks.getInt(3) && var1.field_71462_r == null) {
            this.ticks++;
            if (!Claims.blocked(this, Claims.Resource.ATTACK)) {
               if (!TickActions.busy()) {
                  if (!var2.func_71039_bw() || this.whileBlocking.getBoolean() && var2.func_70632_aY()) {
                     boolean var3 = var2.func_70051_ag() && GameAccess.serverSprinting(var2);
                     if (!var3 && EnchantmentHelper.func_77501_a(var2) <= 0) {
                        if (this.autoSprint.getBoolean() && this.ticks < this.reduceTicks.getInt(3) && this.anyTarget(var1)) {
                           ServerSprint.prepareStart(var2);
                        }
                     } else {
                        EntityPlayer var4 = this.forceReduce.getBoolean() ? farthestBeyond(var1, 11.0) : null;
                        if (var4 != null) {
                           this.hit(var1, var4);
                        } else {
                           MovingObjectPosition var5 = var1.field_71476_x;
                           if (var5 != null && var5.field_72308_g instanceof EntityPlayer && enemy(var1, (EntityPlayer)var5.field_72308_g)) {
                              this.hit(var1, (EntityPlayer)var5.field_72308_g);
                           } else {
                              EntityPlayer var6 = null;
                              float[] var7 = null;
                              Entity var8 = var2.field_70173_aa - this.lastHitTick <= 40 ? var1.field_71441_e.func_73045_a(this.lastHitId) : null;
                              if (var8 instanceof EntityPlayer && enemy(var1, (EntityPlayer)var8)) {
                                 var7 = lookInReach(var1, (EntityPlayer)var8);
                                 var6 = var7 != null ? (EntityPlayer)var8 : null;
                              }

                              if (var6 == null) {
                                 double var9 = Double.MAX_VALUE;

                                 for (EntityPlayer var12 : var1.field_71441_e.field_73010_i) {
                                    if (enemy(var1, var12)) {
                                       double var13 = var2.func_70068_e(var12);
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

      MovingObjectPosition var2 = var1.field_71476_x;
      if (var2 != null && var2.field_72308_g instanceof EntityPlayer && enemy(var1, (EntityPlayer)var2.field_72308_g)) {
         return true;
      }

      for (EntityPlayer var4 : var1.field_71441_e.field_73010_i) {
         if (enemy(var1, var4) && lookInReach(var1, var4) != null) {
            return true;
         }
      }

      return false;
   }

   private void hit(Minecraft var1, EntityPlayer var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      if (var1.field_71442_b != null) {
         this.attacking = true;

         try {
            var3.func_71038_i();
            var1.field_71442_b.func_78764_a(var3, var2);
         } finally {
            this.attacking = false;
         }

         this.attackedTick = var3.field_70173_aa;
      }
   }

   private static float[] lookInReach(Minecraft var0, EntityPlayer var1) {
      EntityPlayerSP var2 = var0.field_71439_g;
      Vec3 var3 = var2.func_174824_e(1.0F);
      double var4 = var1.func_70111_Y();
      AxisAlignedBB var6 = var1.func_174813_aQ().func_72314_b(var4, var4, var4).func_72331_e(0.05, 0.05, 0.05);
      Vec3 var7 = new Vec3(
         Math.max(var6.field_72340_a, Math.min(var3.field_72450_a, var6.field_72336_d)),
         Math.max(var6.field_72338_b, Math.min(var3.field_72448_b, var6.field_72337_e)),
         Math.max(var6.field_72339_c, Math.min(var3.field_72449_c, var6.field_72334_f))
      );
      if (var3.func_72438_d(var7) > 3.0) {
         return null;
      }

      if (var0.field_71441_e.func_147447_a(var3, var7, false, true, false) != null) {
         return null;
      }

      double var8 = var7.field_72450_a - var3.field_72450_a;
      double var10 = var7.field_72448_b - var3.field_72448_b;
      double var12 = var7.field_72449_c - var3.field_72449_c;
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

      for (EntityPlayer var7 : var0.field_71441_e.field_73010_i) {
         if (alive(var0, var7)) {
            double var8 = var0.field_71439_g.func_70032_d(var7);
            if (var8 >= var1 && var8 > var4) {
               var3 = var7;
               var4 = var8;
            }
         }
      }

      return var3;
   }

   private static boolean alive(Minecraft var0, EntityPlayer var1) {
      return var1 != var0.field_71439_g && !var1.field_70128_L && var1.field_70725_aQ <= 0 && var1.func_110143_aJ() > 0.0F && !Bots.isBot(var0, var1);
   }
}
