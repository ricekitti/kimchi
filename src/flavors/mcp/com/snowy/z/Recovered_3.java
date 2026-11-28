package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Mouse;

public final class Recovered_3 extends Mod {
   public static final int PRIORITY = 92;
   private static final double FIRST_SEEN = 3.0;
   private static final double LOOK_AHEAD = 3.0;
   private static final double INSET = 0.1;
   private final Property range;
   private final Property fov;
   private final Property speed;
   private final Property toEnemies;
   private final Property once;
   private final Property withBlocks;
   private final Property withProjectiles;
   private final Property sneak;
   private final Property showTarget;
   private final Property glow;
   private final Set<Integer> far = new HashSet<>();
   private final Set<Integer> near = new HashSet<>();
   private final Set<Integer> present = new HashSet<>();
   private final Random random = new Random();
   private EntityFireball target;
   private boolean aiming;
   private int returnLeft;
   private int hitInReach = -1;

   public Recovered_3(Configuration var1) {
      super(
         var1,
         S.d("fhjWG7XnB0zp5vmfwIn8KlXmTYpjGFDRAXQ=", 1004884350),
         S.d("INxTif3zgG0OvEk9", 1249749969),
         S.d(
            "6J9dRSafkIG04fLOVUpsyjrnDEbaySpyCrfKDmIcRTZF23kxoN2M/NIioFZxPvMoKH14GbKJoQ1kE+HHwthnyxe3DbkkayxVkZe1DlzbgkdyCFbL41lW0LHl0AI+oxAE2fj1D78LEi+38Ys/lqEh/rGwO3CVPuoMoVg=",
            1887057435
         )
      );
      Claims.register(this, 92, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_3.this.aiming && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.CLICKS);
         }
      });
      this.range = this.dec(
         S.d("8Sn1YBJU6A5DXd8lGSg=", 640344560),
         S.d("6UG4yrRm78D+DQ==", -667615086),
         5.0,
         3.0,
         8.0,
         S.d("9OuXRXrcbF0ukXl9gtk=", 1609255719),
         S.d("N8TgL45HBpUZq5/Z93vUbL6LqVvXM5BQ3evNg7p5DPTLpXnSBppX5tWXY+l4NBH474oHHL6ffg/GMNKmHpth9PzDc5Z4UBtSOYaaWPdshHrQN/U9IWRBPRVSpv9uDqappB8=", -24767589)
      );
      this.fov = this.num(
         S.d("cQINkpZQLbjePsMcYY0=", -1651450052),
         S.d("dJi+7YoV", 195887961),
         360,
         1,
         360,
         S.d("SBU=", 1188897519),
         S.d("q7K3saI8CXsH+VX0UMb6EmyLwWAA7mTK0zdaF/MyMDVzwJU6NHa9G3mvXAyHgFdfYBAUmnYDok93eni4yhnB/rSjgmlII7javbI+52F20VObluujXFnVasVUvd0=", 1594646218)
      );
      this.speed = this.num(
         S.d("e2+MEYL8kj9HmfRry5E=", 567260737),
         S.d("gHtEzlM6n5imTSRWzCniAOMy4BQ=", 667003600),
         30,
         1,
         30,
         "",
         S.d("CvPrhdMzZBDKaT5hkSoGweN2LXOExCjcieQQfFNwZBNyK7dsyvO+uqCdzlIy/8pqQM9NAw==", -577145119)
      );
      this.toEnemies = this.bool(
         S.d("A5VceyG1TjrqB46QsNE=", 512077563),
         S.d("JNcIUrg8F4w4lqY+u8cqo2atu4rwWdjtWsIQZTwl", 2126108614),
         true,
         S.d("qBlUZAjKP+A4wbJgqF/NbbRMMampzEBpBJkrA+twgfNDTKNJqqQAF4a/UzQ9Hy+FuIkpe9x6Mn/7dykdQnXLdfN0CCYJysofeJYmKgq52W6MTAihy4igcUdO6GSZRTJY", 365417596)
      );
      this.once = this.bool(
         S.d("e82zP/rXzpXC0VZbmGE=", 1616890425),
         S.d("367C9f1wx8UVkGk2tqcE6nNeHtEOYFAnhlE=", 1511625190),
         false,
         S.d(
            "kWsqWuiCjDYyZrx3viHPU/BSNo5TcGoPBObQNqOVbT8/2Udbd7IcNxiFxI9gBObZ0Wgi9ndDiPJHwKbocvDZQfhhwd1zP8/K8kdcjfPo4l+lKR0blqNsyIxnnaBD5+W77xO+iBJZX5YVRvVUiiU3dNpNDK5Bbkvwa0v2DdkWYG3F1OsWhOLNSt+cuMvgqK8Taw5SOOh4YXMGbwqB",
            -502275611
         )
      );
      this.withBlocks = this.bool(
         S.d("BG4EQWAQdaCC6eQ3GQp2yWMLmYM=", 1716470447),
         S.d("Y++NGmUSaMAJ/XZ+8MZTsTOBPVpRdtUj20YoYA==", 1960676519),
         false,
         S.d("yeaaD9v/gKY4Rx+uJcnILacx/rbVCg9eIX7PLHVP/LARFtz7C4HQm1YO4FGt7r79LyDkVD9eVNrLrkXwWHSOPUKEEpi/pQQ9eAziEW1LliD+DTSw", 2090821512)
      );
      this.withProjectiles = this.bool(
         S.d("ELHEEtQYX1VH7LzJF7b/kfZliz4=", -2002970587),
         S.d("E5DXcCpMVF6mAL1uLfJzBKv/QqzTFaM00cKT9uBksmc=", -1533823735),
         false,
         S.d(
            "6xIL0xeydz/i8AbLzaDNCIsHvLcV2aPrrWNbdt0/koJQXuFFWS/oF5nZ5KUfgOOXXA6MtkVxqFW3XtzcscOSMTqcVC130mbBM8hk2zbdYIxzTorw6d9Fy2SYj3kL30/6ofe+Gg1xx+c=",
            1594630792
         )
      );
      this.sneak = this.bool(
         S.d("jTgnl5CbOSZtMP82Cp7VouXbpnI=", -461989817),
         S.d("O1Z5iZSr570BTA==", -1122318137),
         false,
         S.d(
            "n+PfL+3tNn8oFi0jyn6gVuSVO37Fa1jeKy18/mGE+uNJqd+kkDJi8YJpShXGnLV7N5S24MXyCkUNVD+TBmZum2+fGLGlflJc4IgwnIBqtHDsuXOHzayukt7iJkqrjVA/OO4feu5qNEIxeFDDszLbjkMt",
            1808303425
         )
      );
      this.showTarget = this.bool(
         S.d("dM8aLzBSlSf8cLONQ4M=", 2112535643),
         S.d("HI9dTrHhn4aZINCHD6ZpoAafu3f/kQ==", 757696856),
         true,
         S.d("uH0EYqNFVQiuZd8hRJw+B0dPeSTfgccdyN0ugY5p6trSaBijUO0SbUUfTWDfA3mIH0VAduJBJq5a5Z1a66o=", -1638648992)
      );
      this.glow = this.bool(
         S.d("YLsz/wjP6lQ+fJDHqoo=", -302330843), S.d("/7IArzcWH78=", 2126098797), true, S.d("eIJ8KeFpuLdWSeHqEkheKDOTiiI86hSHPj5OhQ==", 153154405)
      );
      this.shownWhen(this.glow, this.whenOn(this.showTarget));
   }

   @SubscribeEvent
   public void onJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.getMinecraft().thePlayer) {
         this.far.clear();
         this.near.clear();
         this.hitInReach = -1;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && this.on()) {
         this.sort(var2, var3);
         boolean var4 = this.aiming;
         this.aiming = false;
         this.target = var2.currentScreen == null && this.allowed(var3) ? this.find(var2, var3) : null;
         RotationManager var5 = RotationManager.get();
         if (this.target == null) {
            this.hitInReach = -1;
            this.turnBack(var3, var5, var4);
         } else {
            if (turns(var3) && !Claims.blocked(this, Claims.Resource.LOOK)) {
               this.returnLeft = 0;
               float var6 = var5.getSentYaw();
               float var7 = var5.getSentPitch();
               float[] var8 = this.aim(var2, var3, this.target, var6, var7);
               float[] var9 = AngleUtils.step(var6, var7, var8[0], var8[1], this.speed.getInt(30), 1.0F, 0, null);
               float var10 = var2.gameSettings.mouseSensitivity;
               float var11 = AngleUtils.quantize(var9[0], var6, var10, true);
               float var12 = AngleUtils.clampPitch(AngleUtils.quantize(var9[1], var7, var10, false));
               this.aiming = var5.aim(this, 92, var11, var12, true);
            } else {
               this.turnBack(var3, var5, var4);
            }

            if (!TickActions.busy()) {
               if (this.once.getBoolean()) {
                  if (pointedAt(var2, var3, var5.getSentYaw(), var5.getSentPitch()) != this.target) {
                     this.hitInReach = -1;
                  } else if (this.hitInReach != this.target.getEntityId()) {
                     var3.swingItem();
                     var2.playerController.attackEntity(var3, this.target);
                     this.hitInReach = this.target.getEntityId();
                  }
               } else {
                  var3.swingItem();
                  if (distance(var3, this.target) <= this.range.getDouble(5.0)) {
                     var2.playerController.attackEntity(var3, this.target);
                  }
               }
            }
         }
      }
   }

   private void sort(Minecraft var1, EntityPlayerSP var2) {
      this.present.clear();

      for (Entity var4 : var1.theWorld.loadedEntityList) {
         if (var4 instanceof EntityFireball) {
            Integer var5 = var4.getEntityId();
            this.present.add(var5);
            if (!this.far.contains(var5) && !this.near.contains(var5)) {
               (distance(var2, var4) > 3.0 ? this.far : this.near).add(var5);
            }
         }
      }

      this.far.retainAll(this.present);
      this.near.retainAll(this.present);
   }

   private void turnBack(EntityPlayerSP var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.rotationYaw - var4) * var6;
         float var8 = var5 + (var1.rotationPitch - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private boolean allowed(EntityPlayerSP var1) {
      if (var1.isSpectator()) {
         return false;
      }

      ItemStack var2 = var1.getHeldItem();
      if (var2 != null) {
         if (!this.withBlocks.getBoolean() && var2.getItem() instanceof ItemBlock && Mouse.isButtonDown(1)) {
            return false;
         }

         if (!this.withProjectiles.getBoolean()
            && (
               var2.getItem() instanceof ItemBow
                  || var2.getItem() instanceof ItemSnowball
                  || var2.getItem() instanceof ItemEgg
                  || var2.getItem() instanceof ItemEnderPearl
                  || var2.getItem() instanceof ItemFireball
            )) {
            return false;
         }
      }

      return !var1.isUsingItem();
   }

   private static boolean turns(EntityPlayerSP var0) {
      ItemStack var1 = var0.getHeldItem();
      return var1 == null
         || var1.stackSize < 1
         || !(var1.getItem() instanceof ItemBlock) && !(var1.getItem() instanceof ItemBow) && !(var1.getItem() instanceof ItemFireball);
   }

   private EntityFireball find(Minecraft var1, EntityPlayerSP var2) {
      if (var2.capabilities.allowFlying) {
         return null;
      }

      double var3 = this.range.getDouble(5.0) + 3.0;
      int var5 = this.fov.getInt(360);
      EntityFireball var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Entity var10 : var1.theWorld.loadedEntityList) {
         if (var10 instanceof EntityFireball && this.far.contains(var10.getEntityId()) && !OwnFireballs.isOurs(var10) && !hasNaN(var10.getEntityBoundingBox())) {
            double var11 = distance(var2, var10);
            if (!(var11 > var3) && !(var11 >= var7) && !(angleTo(var2, var10) > var5)) {
               var6 = (EntityFireball)var10;
               var7 = var11;
            }
         }
      }

      return var6;
   }

   private float[] aim(Minecraft var1, EntityPlayerSP var2, EntityFireball var3, float var4, float var5) {
      if (this.toEnemies.getBoolean()) {
         ArrayList var6 = new ArrayList();

         for (EntityPlayer var8 : var1.theWorld.playerEntities) {
            if (var8 != var2 && var8.deathTime == 0 && !var8.isInvisible() && !Teams.isTeammate(var1, var8) && !Bots.isBot(var1, var8)) {
               var6.add(var8);
            }
         }

         final EntityPlayerSP var19 = var2;
         Collections.sort(var6, new Comparator<EntityPlayer>() {
            public int compare(EntityPlayer var1, EntityPlayer var2x) {
               return Double.compare(var19.getDistanceSqToEntity(var1), var19.getDistanceSqToEntity(var2x));
            }
         });

         for (EntityPlayer var9 : var6) {
            float[] var10 = lookAt(var2, var9.posX, var9.posY + var9.getEyeHeight() * 0.6, var9.posZ, var4);
            if (this.reaches(var1, var2, var3, var10[0], var10[1])) {
               return var10;
            }
         }
      }

      Vec3 var18 = var2.getPositionEyes(1.0F);
      AxisAlignedBB var20 = grown(var3);
      if (var20.isVecInside(var18)) {
         return new float[]{var4, var5};
      }

      double var22 = clamp(var18.xCoord, var20.minX + 0.1, var20.maxX - 0.1);
      double var23 = clamp(var18.yCoord, var20.minY + 0.1, var20.maxY - 0.1);
      double var12 = clamp(var18.zCoord, var20.minZ + 0.1, var20.maxZ - 0.1);
      float[] var14 = lookAt(var2, var22, var23, var12, var4);
      float var15 = var14[0] - var4;
      float var16 = var14[1] - var5;
      float var17 = 1.0F - 0.5F * Math.max(0.0F, this.random.nextFloat() * 0.2F - 0.1F);
      var15 = Math.abs(var15) <= 1.0F ? 0.0F : var15 * var17;
      var16 = Math.abs(var16) <= 1.0F ? 0.0F : var16 * var17;
      return new float[]{var4 + var15, MathHelper.clamp_float(var5 + var16, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, EntityPlayerSP var2, EntityFireball var3, float var4, float var5) {
      if (this.once.getBoolean()) {
         return pointedAt(var1, var2, var4, var5) == var3;
      }

      Vec3 var6 = var2.getPositionEyes(1.0F);
      double var7 = this.range.getDouble(5.0);
      AxisAlignedBB var9 = grown(var3);
      return var9.isVecInside(var6)
         || var9.calculateIntercept(var6, var6.addVector(lookX(var4, var5) * var7, lookY(var5) * var7, lookZ(var4, var5) * var7)) != null;
   }

   private static Entity pointedAt(Minecraft var0, EntityPlayerSP var1, float var2, float var3) {
      double var4 = var0.playerController.getBlockReachDistance();
      boolean var6 = var0.playerController.extendedReach();
      Vec3 var7 = var1.getPositionEyes(1.0F);
      double var8 = lookX(var2, var3);
      double var10 = lookY(var3);
      double var12 = lookZ(var2, var3);
      MovingObjectPosition var14 = var0.theWorld.rayTraceBlocks(var7, var7.addVector(var8 * var4, var10 * var4, var12 * var4), false, false, true);
      double var15 = var6 ? 6.0 : var4;
      double var17 = var14 != null ? var14.hitVec.distanceTo(var7) : var15;
      Vec3 var19 = var7.addVector(var8 * var15, var10 * var15, var12 * var15);
      Entity var20 = null;
      Vec3 var21 = null;
      double var22 = var17;

      for (Entity var26 : var0.theWorld
         .getEntitiesWithinAABBExcludingEntity(var1, var1.getEntityBoundingBox().addCoord(var8 * var15, var10 * var15, var12 * var15).expand(1.0, 1.0, 1.0))) {
         if (var26.canBeCollidedWith() && (!(var26 instanceof EntityPlayer) || !((EntityPlayer)var26).isSpectator())) {
            float var27 = var26.getCollisionBorderSize();
            AxisAlignedBB var28 = var26.getEntityBoundingBox().expand(var27, var27, var27);
            MovingObjectPosition var29 = var28.calculateIntercept(var7, var19);
            if (var28.isVecInside(var7)) {
               if (var22 >= 0.0) {
                  var20 = var26;
                  var21 = var29 == null ? var7 : var29.hitVec;
                  var22 = 0.0;
               }
            } else if (var29 != null) {
               double var30 = var7.distanceTo(var29.hitVec);
               if (var30 < var22 || var22 == 0.0) {
                  if (var26 != var1.ridingEntity || var1.canRiderInteract()) {
                     var20 = var26;
                     var21 = var29.hitVec;
                     var22 = var30;
                  } else if (var22 == 0.0) {
                     var20 = var26;
                     var21 = var29.hitVec;
                  }
               }
            }
         }
      }

      if (var20 != null && !var6 && var4 > 3.0 && var7.distanceTo(var21) > 3.0) {
         return null;
      } else {
         return var20 == null || !(var22 < var17) && var14 != null ? null : var20;
      }
   }

   private static double lookX(float var0, float var1) {
      return MathHelper.sin(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -MathHelper.cos(-var1 * (float) (Math.PI / 180.0));
   }

   private static double lookY(float var0) {
      return MathHelper.sin(-var0 * (float) (Math.PI / 180.0));
   }

   private static double lookZ(float var0, float var1) {
      return MathHelper.cos(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -MathHelper.cos(-var1 * (float) (Math.PI / 180.0));
   }

   private static AxisAlignedBB grown(Entity var0) {
      float var1 = var0.getCollisionBorderSize();
      return var0.getEntityBoundingBox().expand(var1, var1, var1);
   }

   private static double distance(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.getPositionEyes(1.0F);
      AxisAlignedBB var3 = grown(var1);
      if (var3.isVecInside(var2)) {
         return 0.0;
      }

      double var4 = clamp(var2.xCoord, var3.minX, var3.maxX) - var2.xCoord;
      double var6 = clamp(var2.yCoord, var3.minY, var3.maxY) - var2.yCoord;
      double var8 = clamp(var2.zCoord, var3.minZ, var3.maxZ) - var2.zCoord;
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   private static float angleTo(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.getPositionEyes(1.0F);
      if (grown(var1).isVecInside(var2)) {
         return 0.0F;
      }

      float var3 = (float)Math.toDegrees(Math.atan2(var1.posZ - var2.zCoord, var1.posX - var2.xCoord)) - 90.0F;
      return Math.abs(MathHelper.wrapAngleTo180_float(var3 - var0.rotationYaw)) * 2.0F;
   }

   private static boolean hasNaN(AxisAlignedBB var0) {
      return Double.isNaN(var0.minX)
         || Double.isNaN(var0.minY)
         || Double.isNaN(var0.minZ)
         || Double.isNaN(var0.maxX)
         || Double.isNaN(var0.maxY)
         || Double.isNaN(var0.maxZ);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] lookAt(EntityPlayerSP var0, double var1, double var3, double var5, float var7) {
      Vec3 var8 = var0.getPositionEyes(1.0F);
      double var9 = var1 - var8.xCoord;
      double var11 = var3 - var8.yCoord;
      double var13 = var5 - var8.zCoord;
      double var15 = Math.sqrt(var9 * var9 + var13 * var13);
      float var17 = (float)Math.toDegrees(Math.atan2(var13, var9)) - 90.0F;
      float var18 = (float)(-Math.toDegrees(Math.atan2(var11, var15)));
      return new float[]{var7 + MathHelper.wrapAngleTo180_float(var17 - var7), MathHelper.clamp_float(var18, -90.0F, 90.0F)};
   }

   @Override
   protected void onInput(MovementInput var1) {
      if (this.aiming && this.sneak.getBoolean() && !var1.sneak) {
         var1.sneak = true;
         var1.moveForward *= 0.3F;
         var1.moveStrafe *= 0.3F;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      EntityFireball var2 = this.target;
      if (this.on() && this.showTarget.getBoolean() && var2 != null && !var2.isDead) {
         float var3 = GameAccess.renderPartialTicks();
         AxisAlignedBB var4 = WorldDraw.box(var2, var3, 0.1);
         int var5 = WorldDraw.themeTop();
         int var6 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var4, WorldDraw.withAlpha(var5, 42), WorldDraw.withAlpha(var6, 20));
         WorldDraw.box(var4, var5, var6, 1.0F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.aiming = false;
      this.target = null;
      this.far.clear();
      this.near.clear();
      this.hitInReach = -1;
   }
}
