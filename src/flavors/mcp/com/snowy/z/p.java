package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Mouse;

public final class p {
   public static final String CAT = S.d("0rI2uA8wRfif/Vq4YHi/jMBw", -697796170);
   public static final String MANUAL = S.d("QKdcdGmHcRGdi7xI", 407504842);
   public static final String AUTOMATIC = S.d("IA8KtKxYUPFw2dU29v0Z4yIl", -1636101636);
   private static final String[] MODES = new String[]{S.d("65jHTbznvj2aQqJQ", 1033367609), S.d("RbPIQLKimCmlaVSjlRhyr0yG", 1097464824)};
   private static final double SWITCH_MARGIN = 1.25;
   private static final double HOOK_SPEED = 0.6000000000000001;
   private static final double HOOK_DRAG = 0.92;
   private static final double HOOK_GRAVITY = 0.03;
   private static final int CAST_TIMEOUT = 12;
   private final Property enabled;
   private final Property mode;
   private final Property fov;
   private final Property minRange;
   private final Property maxRange;
   private final Property turnSpeed;
   private final Property cooldown;
   private final Property autoSwitch;
   private final Property notWhileLeft;
   private final Property opponentLooking;
   private final Property ignoreTeammates;
   private EntityPlayer target;
   private float aimYaw;
   private float aimPitch;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private int aimedStreak;
   private double latencyMillis;
   private int tick;
   private int castedTick = -1000;
   private int cooldownUntil;
   private int previousSlot = -1;
   private boolean castOut;

   public p(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && p.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("C3D204X+AQVUSPlOs05wEfP3", 463561050),
         S.d("ziPn8sQssSOPn594/XU=", 835298739),
         false,
         S.d(
            "v2gFRt4+Xt8lnqaKUSZA1BJFXAbHbZJirnq6yrHg25zjLRJNqaKDsAseRsTqd38M5VidCtHuoCY11nQElAO3GxJxCgpaxFkmOwFRy8SSXDNBRQhiZoF5R8cEKT9C3BeHgXWKoLAEhiywBfxe0ZGvOIANBZV0t3WuiNPiweOjK1HPmd7QqL8/Mw==",
            -890046551
         )
      );
      this.mode = var1.get(
         S.d("+8R0vyf1sQB8meK+8upVCFCV", -2084346653),
         S.d("RtfeNryOctYK6ZKCj6WuIw==", -330105513),
         S.d("qJOq8eVlVcEXDB6Z", -1939329839),
         S.d(
            "IBs6Ej65wbIs2ee6D49ka22hkjGj3RINQciYKaPckzMgp6HsgwoHkINaWQQmRX4Kcj3FNebJgrZaWA06Aj0wK64Znu0LUzfCX3TnYwn3R0WCrYiLF9g7qk5BSZ7igHubUNTOGwQQ2cGAFlvl+ec6PRYI6aewVN8DG2c1aPL/npJHD1x8zFAfQHwwDRg60yD+4gGbEy5xiaN9ecAsgO5n1k0FVlQcHHjea8VvjZNFD7P6aw==",
            -1057130301
         ),
         MODES
      );
      this.fov = var1.get(
         S.d("Jdi4f29iXXePV1ypJyXFwOBd", 1665525338),
         S.d("DaMg/hJa", -815112011),
         60,
         S.d(
            "n8nsMODBug6u7DeJLm0/iwJbu2cTSPz+9yibOwXuv7QEqk99jihQRi+eGRHQZTv2BS+pjS4XfujBaZUio2i3hZtydHoU4ID5+acGW/jB4V9jCxFMObaD1Zw1Mn/h3cufm75rKB/852/+4H93LhbPBGj9uTQra7Gd7+hGmfFzyy8XPb2PnbPus2KsMZXdD7+kvB8EQ1ttM88QhKbzmqG4DsCGeLLe+0ARsDEIDPeP",
            -835078775
         ),
         1,
         360
      );
      this.minRange = var1.get(
         S.d("q9Qvj8zw32yusMEEzKxEhrT2", 2052782404),
         S.d("tvzUBnhGN3Zb9Dcbe8VYnxe/pKp+vj0gHUA=", -339136872),
         2.0,
         S.d(
            "oko8cIiMO84ON+2GsfJpYzQtUPFd9zsVCiGRUELtemQY4nPksQJzb4X9tajGJFuAB97w0c20btsj8aHzwhJRT8QWJE6OLXOA0lqI5MVP37h+BnAUh6SAX91c9hVlN6z421aMn3raIv8zZ4/E9ECMOFbdgYs=",
            1312932307
         ),
         1.0,
         10.0
      );
      this.maxRange = var1.get(
         S.d("7dT5lsXjEx9nDyDIogIRJ5L5", -853056937),
         S.d("F/XEDyOlCzep1pHjWmaRMc9y81unHMN3+R8=", 1918568950),
         5.0,
         S.d(
            "pKllYv9eAXXrm3KOmH8FzJ3GPv+UUEVBoLbhGRtqW9EJBW48ZilCfNqc/dvO0UDr2h+afQ0OGzO0NUMkc9Gs5JUjjNlEp+eGjdZVmZdtztNNbY0Nr4mJOnLojSaEvYZUElX/atE0ySVXM9oGx8jdjyk9Ipz4VM5sAGvbEKZFHkO6yCO+ggPnUm5i",
            1769912329
         ),
         1.0,
         12.0
      );
      this.turnSpeed = var1.get(
         S.d("WkS4hejhLSk+ivvJKd5nCBZd", 1033825347),
         S.d("ZbGrF8ZwXP1wRXWTQ53Q10qVhTI=", -1562764496),
         55,
         S.d("6HRSOvzRIXInuwau2z2CtwtlfxNh4JXTrk05rj2gAhego8h/Q8YqgV+q3Ga+3qYZ", -625387177),
         20,
         100
      );
      this.cooldown = var1.get(
         S.d("GCSHTaOryy4n9vqsiVwwDSTn", 168734185),
         S.d("sbb/98LLwW3owYQTMEqNPg==", -1442784612),
         0.5,
         S.d("va3aeUrCr7xwxiyqgnyLmFd8xKe9sf0LU/9ZPP3UBVKbANCDu3wTfTxF8W73Ebr/dI4ybuOT/lprBprxspjVndAITs2SC+FyhMtNxQjnXcU=", -1452702526),
         0.05,
         1.5
      );
      this.autoSwitch = var1.get(
         S.d("MIY4b1QMv5+buhkgCeu5sSpg", 1324618636),
         S.d("Rsoaw2ijt3OgwxsZ3ARnErjtsfXATQ==", -544997587),
         true,
         S.d(
            "2VZAqsbI3Juxm0uEpFNtQh0f8hCPUE/i6hPyaI6M577asudUJkWWmjxkSLq+gvT5iCHMXu/+IiY4tJsxos4HRHCi+VEq2hXrhYLpx6OuMFfTkXChrVHJNiIPY2cio+NeierNlN74b5EPTuTCLizdkgYNBxCp+iR++OD46b8l",
            1363974542
         )
      );
      this.notWhileLeft = var1.get(
         S.d("ayK9FKNXx3avR4OiIZ6biFdR", 1282189312),
         S.d("xrdk4b+ikjFv2XYAZxitBaKulWMH/+Qt+16MEwUgbn2z4s22ijFZ6Q==", -1265381994),
         true,
         S.d(
            "fzTNmO7ObCOc0mBgEQdS3WX2N/9Cl3q8ukB4tHGvQXAaIbjNPQ5c5LvtwwNF6v/gZ8R6cdI3qE7XZBspJejQssQR0NM05IXshFWcPVLNWAba//ACNcF8zmjA+ZyjsMheMuZwBFv7HhYKNIZO4KA=",
            -399754333
         )
      );
      this.opponentLooking = var1.get(
         S.d("PG3AANwwMbyt3dvMLbeH0wd0", 855427126),
         S.d("MOE26d00F9Q+Rdnana2l0qzXtkQ5l/Ma4voCOHlkFXI=", 1072631261),
         false,
         S.d(
            "6XKRDRGyN18VnDcFTTvPjdb1lusn+SWv1jd7Ufh49EwovGxTrP3m648Kda04tmB7wcb3FiZ3PlAldZox+M6hDorxlkb8cMGvOgGUWCqpBsppNyF7CcDtuaEWeuEc2Xa9PpRNxYq2b8Qs86TlO84OG2rFBJspgMtj/H0=",
            1764388803
         )
      );
      this.ignoreTeammates = var1.get(
         S.d("V0uktWgDuooxpQuUj67mtsfQ", 1706401624),
         S.d("Tu20W/2o91UXEsHQN0yST6ttmsajjdVVkEals6CPyP0=", -564639310),
         true,
         S.d("7LLICgUVGo08FpzjUCVMY/u5azDUq3fDg7fqq5lMKc/H3GaUsBLY3LDa", -38448298)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property minRangeProp() {
      return this.minRange;
   }

   public Property maxRangeProp() {
      return this.maxRange;
   }

   public Property turnSpeedProp() {
      return this.turnSpeed;
   }

   public Property cooldownProp() {
      return this.cooldown;
   }

   public Property autoSwitchProp() {
      return this.autoSwitch;
   }

   public Property notWhileLeftProp() {
      return this.notWhileLeft;
   }

   public Property opponentLookingProp() {
      return this.opponentLooking;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   private boolean automatic() {
      return S.d("15frNHkTTa+CcDYp9RcK+Oki", 556913510).equals(this.mode.getString());
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         EntityPlayerSP var3 = var2.thePlayer;
         if (this.enabled.getBoolean() && var3 != null && var2.theWorld != null && !var3.isDead) {
            this.tick++;
            this.updateLatency(var2);
            boolean var4 = var2.currentScreen == null && var2.inGameHasFocus && !Claims.blocked(this, Claims.Resource.LOOK) && !Recovered_1h.isFrozen();
            boolean var5 = holdingRod(var3) || this.automatic() && this.autoSwitch.getBoolean() && rodSlot(var3) >= 0;
            if (var4 && var5) {
               this.target = this.pickTarget(var2, this.target);
               if (this.target == null) {
                  this.aimedStreak = 0;
                  this.easeBack(var3);
                  if (this.castOut || this.previousSlot != -1) {
                     this.reelAndRestore(var2, var3);
                  }
               } else {
                  float[] var6 = this.aimAt(var2, var3, this.target);
                  this.aimYaw = var6[0];
                  this.aimPitch = var6[1];
                  this.easeToward(var3, this.aimYaw, this.aimPitch);
                  boolean var7 = Math.abs(MathHelper.wrapAngleTo180_float(this.easedYaw - this.aimYaw)) < 2.0F
                     && Math.abs(this.easedPitch - this.aimPitch) < 2.0F
                     && RotationManager.get().sentBy(this);
                  this.aimedStreak = var7 ? this.aimedStreak + 1 : 0;
                  if (this.automatic()) {
                     this.runAutomatic(var2, var3);
                  }
               }
            } else {
               this.target = null;
               this.easeBack(var3);
               if (this.castOut || this.previousSlot != -1) {
                  this.reelAndRestore(var2, var3);
               }
            }
         } else {
            this.reset(var2);
         }
      }
   }

   private void runAutomatic(Minecraft var1, EntityPlayerSP var2) {
      EntityFishHook var3 = var2.fishEntity;
      if (var3 != null && !var3.isDead) {
         this.castOut = true;
         if (this.hookDone(var1, var2, var3)) {
            this.reelAndRestore(var1, var2);
         }
      } else if (this.castOut) {
         this.reelAndRestore(var1, var2);
      } else {
         double var4 = var2.getDistanceToEntity(this.target);
         boolean var6 = var4 >= this.minRange.getDouble(2.0) && var4 <= this.maxRange.getDouble(5.0);
         boolean var7 = this.notWhileLeft.getBoolean() && Mouse.isButtonDown(0);
         if (this.tick >= this.cooldownUntil
            && var6
            && !var7
            && this.aimedStreak >= 2
            && (!this.opponentLooking.getBoolean() || facingUs(var2, this.target))
            && this.reaches(var1, var2)) {
            if (this.autoSwitch.getBoolean() && !holdingRod(var2)) {
               int var8 = rodSlot(var2);
               if (var8 < 0) {
                  return;
               }

               if (this.previousSlot == -1) {
                  this.previousSlot = var2.inventory.currentItem;
               }

               setSlot(var1, var8);
            }

            if (holdingRod(var2)) {
               this.use(var1, var2);
               this.castedTick = this.tick;
               this.castOut = true;
            }
         }
      }
   }

   private boolean hookDone(Minecraft var1, EntityPlayerSP var2, EntityFishHook var3) {
      if (var3.caughtEntity == this.target) {
         return true;
      }

      AxisAlignedBB var4 = this.target.getEntityBoundingBox().expand(0.35, 0.35, 0.35);
      if (var4.isVecInside(new Vec3(var3.posX, var3.posY, var3.posZ))) {
         return true;
      }

      int var5 = this.tick - this.castedTick;
      return var5 > 12 + (int)Math.ceil(this.latencyMillis / 50.0);
   }

   private void reelAndRestore(Minecraft var1, EntityPlayerSP var2) {
      if (var2.fishEntity != null && holdingRod(var2)) {
         this.use(var1, var2);
      }

      if (this.autoSwitch.getBoolean() && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.castOut = false;
      this.cooldownUntil = this.tick + Math.max(1, (int)Math.round(this.cooldown.getDouble(0.5) * 20.0));
   }

   private void use(Minecraft var1, EntityPlayerSP var2) {
      var1.playerController.sendUseItem(var2, var1.theWorld, var2.getHeldItem());
   }

   private void reset(Minecraft var1) {
      this.target = null;
      this.aimedStreak = 0;
      this.easing = false;
      if (this.castOut || this.previousSlot != -1) {
         if (var1.thePlayer != null && this.autoSwitch.getBoolean() && this.previousSlot != -1 && this.previousSlot <= 8) {
            var1.thePlayer.inventory.currentItem = this.previousSlot;
         }

         this.previousSlot = -1;
         this.castOut = false;
      }
   }

   private EntityPlayer pickTarget(Minecraft var1, EntityPlayer var2) {
      double var3 = this.fov.getInt(60) >= 360 ? 180.0 : this.fov.getInt(60) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      EntityPlayer var8 = null;
      double var9 = var3;

      for (EntityPlayer var12 : var1.theWorld.playerEntities) {
         if (this.valid(var1, var12, var3)) {
            double var13 = crosshairAngle(var1, var12);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }
      }

      return var5 && var8 != var2 && !(var9 + 1.25 < var6) ? var2 : var8;
   }

   private boolean valid(Minecraft var1, EntityPlayer var2, double var3) {
      if (var2 == null
         || var2 == var1.thePlayer
         || var2.isDead
         || var2.deathTime != 0
         || var2.getHealth() <= 0.0F
         || var1.theWorld.getEntityByID(var2.getEntityId()) != var2
         || Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.maxRange.getDouble(5.0) + 1.0;
      return var1.thePlayer.getDistanceSqToEntity(var2) <= var5 * var5 && var1.thePlayer.canEntityBeSeen(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, EntityPlayer var1) {
      double var2 = var1.posX - var0.thePlayer.posX;
      double var4 = var1.posZ - var0.thePlayer.posZ;
      double var6 = var1.posY + var1.getEyeHeight() * 0.7 - (var0.thePlayer.posY + var0.thePlayer.getEyeHeight());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.thePlayer.rotationYaw, var0.thePlayer.rotationPitch, var8, var9);
   }

   private static boolean facingUs(EntityPlayerSP var0, EntityPlayer var1) {
      double var2 = var0.posX - var1.posX;
      double var4 = var0.posZ - var1.posZ;
      float var6 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      return Math.abs(MathHelper.wrapAngleTo180_float(var1.rotationYaw - var6)) <= 80.0F;
   }

   private float[] aimAt(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3) {
      double var4 = this.latencyMillis / 50.0 + 1.0;
      double var6 = var3.posX + (var3.posX - var3.prevPosX) * var4;
      double var8 = var3.posY + (var3.posY - var3.prevPosY) * var4 + var3.height * 0.55;
      double var10 = var3.posZ + (var3.posZ - var3.prevPosZ) * var4;
      Vec3 var12 = var2.getPositionEyes(1.0F);
      double var13 = var6 - var12.xCoord;
      double var15 = var8 - var12.yCoord;
      double var17 = var10 - var12.zCoord;
      float var19 = (float)Math.toDegrees(Math.atan2(var17, var13)) - 90.0F;
      float var20 = (float)(-Math.toDegrees(Math.atan2(var15, Math.sqrt(var13 * var13 + var17 * var17))));
      return new float[]{var19, MathHelper.clamp_float(var20, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, EntityPlayerSP var2) {
      float var3 = RotationManager.get().getSentYaw();
      float var4 = RotationManager.get().getSentPitch();
      double var5 = Math.toRadians(var3);
      double var7 = Math.toRadians(var4);
      double var9 = -Math.sin(var5) * Math.cos(var7) * 0.6000000000000001;
      double var11 = -Math.sin(var7) * 0.6000000000000001;
      double var13 = Math.cos(var5) * Math.cos(var7) * 0.6000000000000001;
      Vec3 var15 = var2.getPositionEyes(1.0F);
      double var16 = var15.xCoord;
      double var18 = var15.yCoord;
      double var20 = var15.zCoord;
      AxisAlignedBB var22 = this.target.getEntityBoundingBox().expand(0.35, 0.35, 0.35);
      double var23 = (this.maxRange.getDouble(5.0) + 0.5) * (this.maxRange.getDouble(5.0) + 0.5);

      for (int var25 = 0; var25 < 20; var25++) {
         Vec3 var26 = new Vec3(var16, var18, var20);
         Vec3 var27 = new Vec3(var16 + var9, var18 + var11, var20 + var13);
         if (var22.calculateIntercept(var26, var27) != null || var22.isVecInside(var26)) {
            return true;
         }

         MovingObjectPosition var28 = var1.theWorld.rayTraceBlocks(var26, var27, false, true, false);
         if (var28 != null) {
            return false;
         }

         var16 += var9;
         var18 += var11;
         var20 += var13;
         if (var2.getDistanceSq(var16, var18, var20) > var23) {
            return false;
         }

         var9 *= 0.92;
         var11 = var11 * 0.92 - 0.03;
         var13 *= 0.92;
      }

      return false;
   }

   private void easeToward(EntityPlayerSP var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnSpeed.getInt(55) / 100.0F;
      this.easedYaw = this.easedYaw + step(MathHelper.wrapAngleTo180_float(var2 - this.easedYaw), 55.0F, var4);
      this.easedPitch = MathHelper.clamp_float(this.easedPitch + step(var3 - this.easedPitch, 25.0F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void easeBack(EntityPlayerSP var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.rotationYaw - this.easedYaw;
            float var3 = var1.rotationPitch - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 55.0F, 0.5F);
               this.easedPitch = MathHelper.clamp_float(this.easedPitch + step(var3, 25.0F, 0.5F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : MathHelper.clamp_float(var0 * var2, -var1, var1);
   }

   private static boolean holdingRod(EntityPlayerSP var0) {
      ItemStack var1 = var0.getHeldItem();
      return var1 != null && var1.getItem() instanceof ItemFishingRod;
   }

   private static int rodSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = var0.inventory.mainInventory[var1];
         if (var2 != null && var2.getItem() instanceof ItemFishingRod) {
            return var1;
         }
      }

      return -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.thePlayer.inventory.currentItem != var1) {
         var0.thePlayer.inventory.currentItem = var1;
         GameAccess.syncHeldItem(var0.playerController);
      }
   }

   private void updateLatency(Minecraft var1) {
      NetworkPlayerInfo var2 = var1.getNetHandler() == null ? null : var1.getNetHandler().getPlayerInfo(var1.thePlayer.getUniqueID());
      if (var2 != null && var2.getResponseTime() >= 0) {
         double var3 = Math.min(1000.0, var2.getResponseTime());
         this.latencyMillis = this.latencyMillis == 0.0 ? var3 : this.latencyMillis * 0.85 + var3 * 0.15;
      }
   }
}
