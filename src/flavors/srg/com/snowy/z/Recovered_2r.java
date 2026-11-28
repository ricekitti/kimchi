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

public final class Recovered_2r {
   public static final String CAT = S.d("OTiJCE7uuo/fGz/pLprFoBKq", 1447473775);
   public static final String MANUAL = S.d("WH4cJZKJafQJy7mR", 2080026811);
   public static final String AUTOMATIC = S.d("x6L4fiCnIh1SGx2+tPqrY6w+", -1246848639);
   private static final String[] MODES = new String[]{S.d("0PrwTlW0wP0SDd7Q", -223748891), S.d("ItIDUwZvJ3FAZNVy8bujtNlQ", -99437898)};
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

   public Recovered_2r(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_2r.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("3l/d+aSZWR6+iwLDhNJcAz6t", 372678270),
         S.d("sOe6KT5bUw+WrSd2MoI=", -1079656963),
         false,
         S.d(
            "Ju3yYd4XpQK7un5ebfR1jx8BASGvGieJC/v1LnEvbsay37P2f5R6KmU3iBWGIx0kvX4COSnEw+98jXFJlQj7uJvZcd22rMYAwHP3dd5f4IJsnoU24JRoM4I3YE03h2IGnbZMycNW9MiIhMHU00bXADEA1eb8xtVY8nEVheeeI5gT3Lq5cGD5BA==",
            1357216882
         )
      );
      this.mode = var1.get(
         S.d("pXYqM20+XlI3XJHKfKyA9fsg", -2013385334),
         S.d("uUP+vHgpU5XWElDuqv7D1w==", 1521592015),
         S.d("H1tZzQInemAuRgPE", 1081614073),
         S.d(
            "jxa6vQBVtkyDhc1/y5Xi78h8o9s8Tyhw7vuPrK8hGKpC37cVKWIWythmIj6MPExwM1x+CRNIQovhicZXJ8XZEO9TZiFRsfjZEeJiQqDDACjP3Di/sflI7CVFHmtk2kzeC8rE+HUmVM0hx1hDyRiK5HvejBKrNU39ivNCq7XxRJYb2Z8j6tTRlhN7bSZckANu+Xysq21ZphW4COh8NiuwVqWl9pSjO7W+CwDesmCyGIglog==",
            314564407
         ),
         MODES
      );
      this.fov = var1.get(
         S.d("TOiEY7VCi58NN9HPdnsJZUDN", -193723880),
         S.d("ZR6mIdxy", 1228197390),
         60,
         S.d(
            "xitCIZc5qWGHGgfgXShI1gXCFoK0fS5qziEQbodbAsCYZ82et7u2Np91Gu76rpm/QNCLHzJDmyIvT2OXGrEaqBDE+TElYZE7oqmQEXGvsPmmJ/VkqAGYm2F57zbNVkrFqcH8NT+LkQdhlCLixVs7cFMsW8AWFDM1HGmpZVkAvHAXGqN2o3VWZlX/2ii/tqOrkxs+y1sLXlBgWRU2zwwFfu80oLuEdQCEntHy14I4",
            862190113
         ),
         1,
         360
      );
      this.minRange = var1.get(
         S.d("+UnYOqsz8VKSZ/sYAo9pmKl1", 1945098920),
         S.d("AvtHFVeLpTTheJJpWBd2GLXL1CY6z2zrr+Y=", -580753691),
         2.0,
         S.d(
            "k40rlM/62uK+zmf+NGrmjXiVF6a7sZ7rIYRndU1VlG51D+H+YcSR/ovZy24Z7lauSnzlTlXKoP5bkhkBWdLkASvJ+5Yzi9ZGs5MpMD10ppQJcb69weyQPpG4gafxjXZw6EBkK+2zNF1S4cxdTCI1kC3cfDM=",
            1094426176
         ),
         1.0,
         10.0
      );
      this.maxRange = var1.get(
         S.d("X9rkJp2aMoJmGM6QfsfsoW8S", 431483789),
         S.d("C/Wlpt4AZYDyrPMclhmmC62gvuYTSjFVjoE=", 732343646),
         5.0,
         S.d(
            "5QJmYa98jVQu27VLkOfcpI6W9vl/lCPeIjiJ3e3i75w/druEdm/HJ25wx74bN6vkIG+tdCRd7hAnM/ARp38bq4G377QYR3xs8s0Aup+uXveV9qMOY3Sd/c+RT7fNmMUvsTRvxHrDSMnFOQ0bUh8iSDV+O3o5vmXwazyr0pF0YnP7EWVi2CtYH90V",
            -1218197123
         ),
         1.0,
         12.0
      );
      this.turnSpeed = var1.get(
         S.d("6JSGNnTOSo/6O6pobHuGjFHJ", -114802789),
         S.d("yGSHFEBjmbTIXaLMfowl4u0CAKk=", 247586068),
         55,
         S.d("aGI19nYB4bmeTCyFjkaVcAPLqQQ9hxQ3/lHA+TuSKJhNStx4huO82bmkMFOZkXLA", -1468890145),
         20,
         100
      );
      this.cooldown = var1.get(
         S.d("t8uvoibM9VEEo6MwlE0bV133", -1165298850),
         S.d("RzxpNBrzYojb+06uZHvdjw==", -1138901104),
         0.5,
         S.d("DSx9D6T1iXw2/au5gIbRvJgO4VJAd2BUeRPy4VkDutzO8OkEUqJ7TLK0TxDJlHwjSl9k9Yzq1i8VJVqbozb/XmJ/QSPwO8DL/AvwJAxYyAA=", 691854078),
         0.05,
         1.5
      );
      this.autoSwitch = var1.get(
         S.d("4ICMqs6nzYlAMyDBJSANzCso", 1728823623),
         S.d("YhaN1hTkur0dCB7REE13rCZqvPi9rg==", 1983795147),
         true,
         S.d(
            "CSi0GGmmGeq7f1P9AiBROEPFYVGsOMvbYKHbUUS7ZM3Ev0+YTg5PzCcjIoBUsUNLMdJDa93TlXIZNsOzYlXvBaHKv301lbm8F1rVv4M5AT+ivycjpws1Kw4j18nDCGM/4d1R9O9QuYrZsIMHwjU4Q8FMdQtaWPZAPYXd9tmy",
            -1769389045
         )
      );
      this.notWhileLeft = var1.get(
         S.d("340I/fWaCo349tQnFyyos/ys", -260374532),
         S.d("Ih411EJUfWEBRq1WEW1XJhnj2GPmbEKpK6QSnQy5OQ/aL94ma/r24w==", -1675907549),
         true,
         S.d(
            "5vlFSYxbuklaDTQkpNW3XRjaaCaWe0cax4SMAXL9etlY8DHqfmxuQoiSX4N7J+PmAJqaXTLL5Hu1xc42LohI/2BIQcKnNNBQhlOWFh+8nighxRbJiiYypaJvJfmG551WEymYRlt2k6xIQc6jM/E=",
            -1910424865
         )
      );
      this.opponentLooking = var1.get(
         S.d("ugGbzrutngj+Le6UneqOOXpx", -1594577160),
         S.d("IcPqVXAzV5vCAc4XMRydA+lQblx7Hk2pHXfB5SG1deA=", -1397904292),
         false,
         S.d(
            "X66TZTndjRYjp/Go2lrMBqvZhdit8cd95FCYnngZGxFIMIHbAfCNYM+y7iJWTTwN1YH+3aVfvVrhKZNa4XyuKaHQNRrT68wHLMyJMJcEfqyP+RMP2y1CoEXSdjEMw5xBqugx9+3qpNKcYqvFaZ7GXDnchqoRL43SfG0=",
            1082438048
         )
      );
      this.ignoreTeammates = var1.get(
         S.d("6erMBUpGJKuCLu/MtPM5KIbT", -1118130716),
         S.d("wgjlVmPzmqTMq01TIDCMtD6P6r7z/B4ZLREW1DMv4B4=", -1721666039),
         true,
         S.d("cdO3mqXd21l29auZ0A4xjmcLJPck1IT9u6chEq1kwjDv5MjhsCkAwdYS", 824015992)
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
      return S.d("MuUJ9hJcld/zJPR9+nVYWnvP", 1033009380).equals(this.mode.getString());
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         EntityPlayerSP var3 = var2.field_71439_g;
         if (this.enabled.getBoolean() && var3 != null && var2.field_71441_e != null && !var3.field_70128_L) {
            this.tick++;
            this.updateLatency(var2);
            boolean var4 = var2.field_71462_r == null && var2.field_71415_G && !Claims.blocked(this, Claims.Resource.LOOK) && !Recovered_2g.isFrozen();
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
                  boolean var7 = Math.abs(MathHelper.func_76142_g(this.easedYaw - this.aimYaw)) < 2.0F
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
      EntityFishHook var3 = var2.field_71104_cf;
      if (var3 != null && !var3.field_70128_L) {
         this.castOut = true;
         if (this.hookDone(var1, var2, var3)) {
            this.reelAndRestore(var1, var2);
         }
      } else if (this.castOut) {
         this.reelAndRestore(var1, var2);
      } else {
         double var4 = var2.func_70032_d(this.target);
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
                  this.previousSlot = var2.field_71071_by.field_70461_c;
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
      if (var3.field_146043_c == this.target) {
         return true;
      }

      AxisAlignedBB var4 = this.target.func_174813_aQ().func_72314_b(0.35, 0.35, 0.35);
      if (var4.func_72318_a(new Vec3(var3.field_70165_t, var3.field_70163_u, var3.field_70161_v))) {
         return true;
      }

      int var5 = this.tick - this.castedTick;
      return var5 > 12 + (int)Math.ceil(this.latencyMillis / 50.0);
   }

   private void reelAndRestore(Minecraft var1, EntityPlayerSP var2) {
      if (var2.field_71104_cf != null && holdingRod(var2)) {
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
      var1.field_71442_b.func_78769_a(var2, var1.field_71441_e, var2.func_70694_bm());
   }

   private void reset(Minecraft var1) {
      this.target = null;
      this.aimedStreak = 0;
      this.easing = false;
      if (this.castOut || this.previousSlot != -1) {
         if (var1.field_71439_g != null && this.autoSwitch.getBoolean() && this.previousSlot != -1 && this.previousSlot <= 8) {
            var1.field_71439_g.field_71071_by.field_70461_c = this.previousSlot;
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

      for (EntityPlayer var12 : var1.field_71441_e.field_73010_i) {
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
         || var2 == var1.field_71439_g
         || var2.field_70128_L
         || var2.field_70725_aQ != 0
         || var2.func_110143_aJ() <= 0.0F
         || var1.field_71441_e.func_73045_a(var2.func_145782_y()) != var2
         || Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.maxRange.getDouble(5.0) + 1.0;
      return var1.field_71439_g.func_70068_e(var2) <= var5 * var5 && var1.field_71439_g.func_70685_l(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, EntityPlayer var1) {
      double var2 = var1.field_70165_t - var0.field_71439_g.field_70165_t;
      double var4 = var1.field_70161_v - var0.field_71439_g.field_70161_v;
      double var6 = var1.field_70163_u + var1.func_70047_e() * 0.7 - (var0.field_71439_g.field_70163_u + var0.field_71439_g.func_70047_e());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.field_71439_g.field_70177_z, var0.field_71439_g.field_70125_A, var8, var9);
   }

   private static boolean facingUs(EntityPlayerSP var0, EntityPlayer var1) {
      double var2 = var0.field_70165_t - var1.field_70165_t;
      double var4 = var0.field_70161_v - var1.field_70161_v;
      float var6 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      return Math.abs(MathHelper.func_76142_g(var1.field_70177_z - var6)) <= 80.0F;
   }

   private float[] aimAt(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3) {
      double var4 = this.latencyMillis / 50.0 + 1.0;
      double var6 = var3.field_70165_t + (var3.field_70165_t - var3.field_70169_q) * var4;
      double var8 = var3.field_70163_u + (var3.field_70163_u - var3.field_70167_r) * var4 + var3.field_70131_O * 0.55;
      double var10 = var3.field_70161_v + (var3.field_70161_v - var3.field_70166_s) * var4;
      Vec3 var12 = var2.func_174824_e(1.0F);
      double var13 = var6 - var12.field_72450_a;
      double var15 = var8 - var12.field_72448_b;
      double var17 = var10 - var12.field_72449_c;
      float var19 = (float)Math.toDegrees(Math.atan2(var17, var13)) - 90.0F;
      float var20 = (float)(-Math.toDegrees(Math.atan2(var15, Math.sqrt(var13 * var13 + var17 * var17))));
      return new float[]{var19, MathHelper.func_76131_a(var20, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, EntityPlayerSP var2) {
      float var3 = RotationManager.get().getSentYaw();
      float var4 = RotationManager.get().getSentPitch();
      double var5 = Math.toRadians(var3);
      double var7 = Math.toRadians(var4);
      double var9 = -Math.sin(var5) * Math.cos(var7) * 0.6000000000000001;
      double var11 = -Math.sin(var7) * 0.6000000000000001;
      double var13 = Math.cos(var5) * Math.cos(var7) * 0.6000000000000001;
      Vec3 var15 = var2.func_174824_e(1.0F);
      double var16 = var15.field_72450_a;
      double var18 = var15.field_72448_b;
      double var20 = var15.field_72449_c;
      AxisAlignedBB var22 = this.target.func_174813_aQ().func_72314_b(0.35, 0.35, 0.35);
      double var23 = (this.maxRange.getDouble(5.0) + 0.5) * (this.maxRange.getDouble(5.0) + 0.5);

      for (int var25 = 0; var25 < 20; var25++) {
         Vec3 var26 = new Vec3(var16, var18, var20);
         Vec3 var27 = new Vec3(var16 + var9, var18 + var11, var20 + var13);
         if (var22.func_72327_a(var26, var27) != null || var22.func_72318_a(var26)) {
            return true;
         }

         MovingObjectPosition var28 = var1.field_71441_e.func_147447_a(var26, var27, false, true, false);
         if (var28 != null) {
            return false;
         }

         var16 += var9;
         var18 += var11;
         var20 += var13;
         if (var2.func_70092_e(var16, var18, var20) > var23) {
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
      this.easedYaw = this.easedYaw + step(MathHelper.func_76142_g(var2 - this.easedYaw), 55.0F, var4);
      this.easedPitch = MathHelper.func_76131_a(this.easedPitch + step(var3 - this.easedPitch, 25.0F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void easeBack(EntityPlayerSP var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.field_70177_z - this.easedYaw;
            float var3 = var1.field_70125_A - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 55.0F, 0.5F);
               this.easedPitch = MathHelper.func_76131_a(this.easedPitch + step(var3, 25.0F, 0.5F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : MathHelper.func_76131_a(var0 * var2, -var1, var1);
   }

   private static boolean holdingRod(EntityPlayerSP var0) {
      ItemStack var1 = var0.func_70694_bm();
      return var1 != null && var1.func_77973_b() instanceof ItemFishingRod;
   }

   private static int rodSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = var0.field_71071_by.field_70462_a[var1];
         if (var2 != null && var2.func_77973_b() instanceof ItemFishingRod) {
            return var1;
         }
      }

      return -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.field_71439_g.field_71071_by.field_70461_c != var1) {
         var0.field_71439_g.field_71071_by.field_70461_c = var1;
         GameAccess.syncHeldItem(var0.field_71442_b);
      }
   }

   private void updateLatency(Minecraft var1) {
      NetworkPlayerInfo var2 = var1.func_147114_u() == null ? null : var1.func_147114_u().func_175102_a(var1.field_71439_g.func_110124_au());
      if (var2 != null && var2.func_178853_c() >= 0) {
         double var3 = Math.min(1000.0, var2.func_178853_c());
         this.latencyMillis = this.latencyMillis == 0.0 ? var3 : this.latencyMillis * 0.85 + var3 * 0.15;
      }
   }
}
