package com.snowy.rotation;

import com.snowy.util.Claims;
import com.snowy.z.j;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public final class RotationManager {
   private static final RotationManager INSTANCE = new RotationManager();
   private boolean active;
   private boolean movementFix;
   private boolean engaged;
   private float yaw;
   private float pitch;
   private Object owner;
   private int priority = Integer.MIN_VALUE;
   private Object lastOwner;
   private boolean ended = true;
   public static final int PRIORITY_ANTIPEARL = 100;
   public static final int PRIORITY_CLUTCH = 95;
   public static final int PRIORITY_AUTO_LADDER = 93;
   public static final int PRIORITY_BED_DEFENDER = 90;
   public static final int PRIORITY_BLOCK_IN = 85;
   public static final int PRIORITY_COUNTER = 70;
   public static final int PRIORITY_DISPLACE = 60;
   public static final int PRIORITY_VELOCITY = 55;
   public static final int PRIORITY_AIMBOT = 50;
   public static final int PRIORITY_BED_NUKER = 1000;
   public static final int PRIORITY_SCRIPT = 20;
   public static final int PRIORITY_TURN_BACK = 10;
   private float lastMoveYaw = Float.NaN;
   private float sentYaw;
   private float sentPitch;
   private int recordedTicks;
   private int spoofedTicks;
   private int spoofedAt = -9999;
   private int updateTicks;
   private int ridingTicks;
   private int walkingTicks;
   private Boolean applied;
   private boolean inputCorrectedThisTick;
   private boolean yawSwapped;
   private float realYaw;
   private boolean builtWithOurLook;
   private boolean placing;
   private Object rawInputOwner;

   public float lastMoveYaw(float var1) {
      return Float.isNaN(this.lastMoveYaw) ? var1 : this.lastMoveYaw;
   }

   private RotationManager() {
   }

   public static RotationManager get() {
      return INSTANCE;
   }

   public void noteInputCorrected() {
      this.inputCorrectedThisTick = true;
   }

   public boolean takeInputCorrected() {
      boolean var1 = this.inputCorrectedThisTick;
      this.inputCorrectedThisTick = false;
      return var1;
   }

   public void beginMovementYaw(Entity var1) {
      if (!this.yawSwapped && this.shouldFixMovement() && this.isLocalPlayer(var1)) {
         this.realYaw = var1.rotationYaw;
         var1.rotationYaw = this.yaw;
         this.yawSwapped = true;
      }
   }

   public void endMovementYaw(Entity var1) {
      if (this.yawSwapped && this.isLocalPlayer(var1)) {
         var1.rotationYaw = this.realYaw;
         this.yawSwapped = false;
      }
   }

   public boolean aim(Object var1, int var2, float var3, float var4, boolean var5) {
      if (Claims.blocked(var1, var2, Claims.Resource.LOOK)) {
         return false;
      }

      if (this.active && var2 < this.priority) {
         return false;
      }

      this.owner = var1;
      this.priority = var2;
      this.yaw = var3;
      this.pitch = var4;
      this.active = true;
      this.movementFix = var5;
      return true;
   }

   public boolean isOwner(Object var1) {
      return this.active && this.owner == var1;
   }

   public boolean sentBy(Object var1) {
      return var1 != null && this.lastOwner == var1;
   }

   public boolean takenOver(Object var1) {
      return this.lastOwner != null && this.lastOwner != var1;
   }

   public void startTick() {
      this.ended = false;
   }

   public void endTick() {
      this.lastMoveYaw = this.active && this.movementFix ? this.yaw : Float.NaN;
      if (!this.ended) {
         this.lastOwner = this.active ? this.owner : null;
         this.ended = true;
      }

      this.active = false;
      this.placing = false;
      this.builtWithOurLook = false;
      this.movementFix = false;
      this.rawInputOwner = null;
      this.owner = null;
      this.priority = Integer.MIN_VALUE;
   }

   public boolean isActive() {
      return this.active;
   }

   public void noteRedirected() {
      this.builtWithOurLook = true;
   }

   public boolean takeBuiltWithOurLook() {
      boolean var1 = this.builtWithOurLook;
      this.builtWithOurLook = false;
      return var1;
   }

   public void notePlacing() {
      this.placing = true;
      j.notePlacementLook(this.yaw, this.pitch);
   }

   public boolean isPlacing() {
      return this.active && this.placing;
   }

   public boolean isEngaged() {
      return this.engaged;
   }

   public void setEngaged(boolean var1) {
      this.engaged = var1;
   }

   public boolean shouldFixMovement() {
      return this.active && this.movementFix;
   }

   public void rawInput(Object var1) {
      this.rawInputOwner = var1;
   }

   public boolean shouldCorrectInput() {
      return this.shouldFixMovement() && (this.rawInputOwner == null || this.rawInputOwner != this.owner);
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getSentYaw() {
      return this.sentYaw;
   }

   public float getSentPitch() {
      return this.sentPitch;
   }

   public void recordSent(float var1, float var2, boolean var3) {
      this.sentYaw = var1;
      this.sentPitch = var2;
      this.recordedTicks++;
      if (var3) {
         this.spoofedTicks++;
         this.spoofedAt = this.recordedTicks;
      }
   }

   public void resetSent(float var1, float var2) {
      this.sentYaw = var1;
      this.sentPitch = var2;
   }

   public boolean isMixinApplied() {
      if (this.applied == null || !this.applied) {
         if (MixinProbe.injectedIntoPlayer() || this.recordedTicks > 0 || this.walkingTicks > 0) {
            this.applied = Boolean.TRUE;
         } else if (this.applied == null) {
            this.applied = Boolean.FALSE;
         }
      }

      return this.applied;
   }

   public boolean isMixinAlive() {
      return this.recordedTicks > 0 || this.walkingTicks > 0;
   }

   public void noteUpdate(boolean var1) {
      this.updateTicks++;
      if (var1) {
         this.ridingTicks++;
      }
   }

   public int getUpdateTicks() {
      return this.updateTicks;
   }

   public int getRidingTicks() {
      return this.ridingTicks;
   }

   public void noteWalkingPlayer() {
      this.walkingTicks++;
   }

   public int getWalkingTicks() {
      return this.walkingTicks;
   }

   public int getRecordedTicks() {
      return this.recordedTicks;
   }

   public int getSpoofedTicks() {
      return this.spoofedTicks;
   }

   public boolean spoofedLastPacket() {
      return this.spoofedAt == this.recordedTicks;
   }

   public boolean isLocalPlayer(Object var1) {
      return var1 == Minecraft.getMinecraft().thePlayer;
   }

   public static float[] correctedInput(float var0, float var1, float var2, float var3, boolean var4) {
      if (var2 == 0.0F && var3 == 0.0F) {
         return null;
      }

      float var5 = var4 ? 0.3F : 1.0F;
      double var6 = MathHelper.wrapAngleTo180_double(Math.toDegrees(direction(var0, var2, var3)));
      float var8 = 0.0F;
      float var9 = 0.0F;
      double var10 = Double.MAX_VALUE;

      for (float var12 = -1.0F; var12 <= 1.0F; var12++) {
         for (float var13 = -1.0F; var13 <= 1.0F; var13++) {
            if (var12 != 0.0F || var13 != 0.0F) {
               float var14 = var12 * var5;
               float var15 = var13 * var5;
               double var16 = MathHelper.wrapAngleTo180_double(Math.toDegrees(direction(var1, var14, var15)));
               double var18 = Math.abs(MathHelper.wrapAngleTo180_double(var6 - var16));
               if (var18 < var10) {
                  var10 = var18;
                  var8 = var14;
                  var9 = var15;
               }
            }
         }
      }

      return new float[]{var8, var9};
   }

   private static double direction(float var0, double var1, double var3) {
      if (var1 < 0.0) {
         var0 += 180.0F;
      }

      float var5 = 1.0F;
      if (var1 < 0.0) {
         var5 = -0.5F;
      } else if (var1 > 0.0) {
         var5 = 0.5F;
      }

      if (var3 > 0.0) {
         var0 -= 90.0F * var5;
      }

      if (var3 < 0.0) {
         var0 += 90.0F * var5;
      }

      return Math.toRadians(var0);
   }
}
