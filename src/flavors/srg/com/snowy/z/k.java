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

public final class k extends Mod {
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

   public k(Configuration var1) {
      super(
         var1,
         S.d("SbVMvC7YQtZFgsbMYmGuvzZHXnJR4fOy4pc=", 1832462296),
         S.d("q+dkgr1qfK98s63z", -923250774),
         S.d(
            "xEkfD4t8G/yM7IGblQwmD3Mrqt83IyMBX7JOZ6QoF/OIBdyFWWtxxMFk8jbBonzJaRRWu+pBrpCuUQEVosYbMcJz5uQn53GSHHPJr6fbqnL8GglD4lPbe6cNuvTpTBQhEj3R5nJhmunajQo3BAc99/rMdazy/zrMlDs=",
            -932667293
         )
      );
      Claims.register(this, 92, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return k.this.aiming && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.CLICKS);
         }
      });
      this.range = this.dec(
         S.d("tO9wmRvZyKG6YLTXJ/4=", -1345474819),
         S.d("H9r/AB8VV0SM7w==", 152869958),
         5.0,
         3.0,
         8.0,
         S.d("76If6qznNAqD27f+kFg=", 927367893),
         S.d("aJhsX1u2GI/NTU8oOMDajM/eVmTmPcFPHj538VaGIjEfJZHic5H5dIfaUxCVl6BfxcI0NU+8NHYbduqNjOoxONz4NctkBGMsFTFYAgGOicZYxLvTC5KKwlnlUqN7ce4uyqw=", 1304943235)
      );
      this.fov = this.num(
         S.d("5a4NcnFdnr+zy0jGlBo=", -1759310412),
         S.d("V14o5nQA", -1863796403),
         360,
         1,
         360,
         S.d("rNA=", 134797815),
         S.d("N4DLgRvbKU5qa7KZfVt9y+4GqjAAooph7ohEFrtRHLRBMq/gv4+NA8chNs3MVXOpY6wW6V7ZI9AkNYUmlDXCPJXour7nqXT0qTJelIwQRzVqEEbrD8OGvEVXP7c=", -32290432)
      );
      this.speed = this.num(
         S.d("YsPvk7WIE04FOMylPtQ=", -716046970),
         S.d("mUUuadJK8Qk7TvJhev16KRoz2cg=", -1590561041),
         30,
         1,
         30,
         "",
         S.d("wN5qs/uVXwP0JWSvWKUy0QW4ElqddI3eqqMWX0R+E6ipnEeAz3AMhykNNf+Sh5DCeefK6Q==", 1205908455)
      );
      this.toEnemies = this.bool(
         S.d("24UuWJ8cZxgwAFRlchk=", -1655064647),
         S.d("xRRnp8K6EnKRYE48BCl794cx45YLq/ohraXj5qKQ", 687495617),
         true,
         S.d("Wc2GZLR9ybqOJcD2/KgBffvyYfLrsGv8SwESP4XSwb8ZT/w5t+0WGlpkz3pi+5omo1VYzxboqNbsqbojQMzqsroGp/4L4MDnAgn+NLQJuJ7nEwt3Ryq3L/WUcwvFwQVm", 382117124)
      );
      this.once = this.bool(
         S.d("Lz+ZO7RN1pLxi52uahI=", 383229968),
         S.d("HFlY22vbJuj92WOu23b1KDLJxsPC8c+6Jtc=", -2014713403),
         false,
         S.d(
            "F7uM1c62nVUQZ6ANhUIEJ35Z4WMW4ur4gcYcs/4GveI/po9a0kd2GmdF/a9rTJtx0BVOzi7FuFc8qUZipQz7HB+7dcRyEO7jq3Bux3njQa12AUllZxV5RW6rIeB1i4MpghapTq+sx8XCgm6LI7dLhQLKlFkjrs09SiS2+O8B8kXlTcECX+c1faDiunWCrVS0jnpzjwit+9lxVWHu",
            412461723
         )
      );
      this.withBlocks = this.bool(
         S.d("YjNUd/li9b51FQPwK1Q4EsiqYJ0=", -397367163),
         S.d("bj8duW3/s1xp2EQD3siflyU9pu9DDbWR6csj7Q==", 351800423),
         false,
         S.d("uhCF0ulD5SLWKTwKJFUvpig4/jx0ZjtlKHHhvbejm8GsL+nR4Xuay2diRR0LztXLN7hICSqk0nqzAtbNOyy1iA/7THAaTBbd/h6Qwihqwv66MM6v", 277735243)
      );
      this.withProjectiles = this.bool(
         S.d("ZXnjUkOFfXOXe+2mKm96bDYmxig=", 1063388737),
         S.d("gLRDrxOidCwpOvANGibGJIzOxRKhc3kSvxrZqe1l3Kc=", -1023457018),
         false,
         S.d(
            "Y46+HG7g7k0A8RkjT0P3orfQRy+gnTluI5dYxOcweGqwDgh4YCgIOkwaIgdquc8t1ysX1mUSZKQ2Q8p1zD/JdxA89sv/cFyTYv/0HwdVRLqC3m0udWQXrelb+TyZqvqD2Mq3wHQTYJY=",
            -1829871976
         )
      );
      this.sneak = this.bool(
         S.d("voCIjFgZlhqCYtmjsrQeznRqrks=", 1169649200),
         S.d("Un6PBHGJv5qryw==", -1913557200),
         false,
         S.d(
            "NxDMgsBYeIqckLSs84YDP7Gck4nhmiyYfn1Fsb0n3RE1PUbRXc4Yh7jFdMlnJnc7GgtOKsrW3d5x/MllfYVxWedRQXzaeapgHA0vGvqrNoHakJ8SAoyiONIRypxkOUthyWFef1YIXSAcx1hxvNcCTg/c",
            599904900
         )
      );
      this.showTarget = this.bool(
         S.d("tiGj5jM7VWAZNCJfBWw=", 369486978),
         S.d("gsiHqtnv6prfgtC8A1UINOB8vEcQ0w==", 241038328),
         true,
         S.d("StS1eUs302jKak040T45NINdRa2DJ4pS4qjI7DPiN6fLFZ7lxiT5sbqzriWGZIzYYLQAoxiCwMHtbkDTl/k=", 169886660)
      );
      this.glow = this.bool(
         S.d("eV4BrOkp/NRqZK7FAdw=", -1344008351), S.d("B0HZOWIqk1k=", -1676113947), true, S.d("jk+4VlLuN9l5H2S7p9tRj/VDtrXifWZXlZXaOQ==", 812702053)
      );
      this.shownWhen(this.glow, this.whenOn(this.showTarget));
   }

   @SubscribeEvent
   public void onJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.func_71410_x().field_71439_g) {
         this.far.clear();
         this.near.clear();
         this.hitInReach = -1;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && this.on()) {
         this.sort(var2, var3);
         boolean var4 = this.aiming;
         this.aiming = false;
         this.target = var2.field_71462_r == null && this.allowed(var3) ? this.find(var2, var3) : null;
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
               float var10 = var2.field_71474_y.field_74341_c;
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
                  } else if (this.hitInReach != this.target.func_145782_y()) {
                     var3.func_71038_i();
                     var2.field_71442_b.func_78764_a(var3, this.target);
                     this.hitInReach = this.target.func_145782_y();
                  }
               } else {
                  var3.func_71038_i();
                  if (distance(var3, this.target) <= this.range.getDouble(5.0)) {
                     var2.field_71442_b.func_78764_a(var3, this.target);
                  }
               }
            }
         }
      }
   }

   private void sort(Minecraft var1, EntityPlayerSP var2) {
      this.present.clear();

      for (Entity var4 : var1.field_71441_e.field_72996_f) {
         if (var4 instanceof EntityFireball) {
            Integer var5 = var4.func_145782_y();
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
         float var7 = var4 + (var1.field_70177_z - var4) * var6;
         float var8 = var5 + (var1.field_70125_A - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private boolean allowed(EntityPlayerSP var1) {
      if (var1.func_175149_v()) {
         return false;
      }

      ItemStack var2 = var1.func_70694_bm();
      if (var2 != null) {
         if (!this.withBlocks.getBoolean() && var2.func_77973_b() instanceof ItemBlock && Mouse.isButtonDown(1)) {
            return false;
         }

         if (!this.withProjectiles.getBoolean()
            && (
               var2.func_77973_b() instanceof ItemBow
                  || var2.func_77973_b() instanceof ItemSnowball
                  || var2.func_77973_b() instanceof ItemEgg
                  || var2.func_77973_b() instanceof ItemEnderPearl
                  || var2.func_77973_b() instanceof ItemFireball
            )) {
            return false;
         }
      }

      return !var1.func_71039_bw();
   }

   private static boolean turns(EntityPlayerSP var0) {
      ItemStack var1 = var0.func_70694_bm();
      return var1 == null
         || var1.field_77994_a < 1
         || !(var1.func_77973_b() instanceof ItemBlock) && !(var1.func_77973_b() instanceof ItemBow) && !(var1.func_77973_b() instanceof ItemFireball);
   }

   private EntityFireball find(Minecraft var1, EntityPlayerSP var2) {
      if (var2.field_71075_bZ.field_75101_c) {
         return null;
      }

      double var3 = this.range.getDouble(5.0) + 3.0;
      int var5 = this.fov.getInt(360);
      EntityFireball var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Entity var10 : var1.field_71441_e.field_72996_f) {
         if (var10 instanceof EntityFireball && this.far.contains(var10.func_145782_y()) && !OwnFireballs.isOurs(var10) && !hasNaN(var10.func_174813_aQ())) {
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

         for (EntityPlayer var8 : var1.field_71441_e.field_73010_i) {
            if (var8 != var2 && var8.field_70725_aQ == 0 && !var8.func_82150_aj() && !Teams.isTeammate(var1, var8) && !Bots.isBot(var1, var8)) {
               var6.add(var8);
            }
         }

         final EntityPlayerSP var19 = var2;
         Collections.sort(var6, new Comparator<EntityPlayer>() {
            public int compare(EntityPlayer var1, EntityPlayer var2x) {
               return Double.compare(var19.func_70068_e(var1), var19.func_70068_e(var2x));
            }
         });

         for (EntityPlayer var9 : var6) {
            float[] var10 = lookAt(var2, var9.field_70165_t, var9.field_70163_u + var9.func_70047_e() * 0.6, var9.field_70161_v, var4);
            if (this.reaches(var1, var2, var3, var10[0], var10[1])) {
               return var10;
            }
         }
      }

      Vec3 var18 = var2.func_174824_e(1.0F);
      AxisAlignedBB var20 = grown(var3);
      if (var20.func_72318_a(var18)) {
         return new float[]{var4, var5};
      }

      double var22 = clamp(var18.field_72450_a, var20.field_72340_a + 0.1, var20.field_72336_d - 0.1);
      double var23 = clamp(var18.field_72448_b, var20.field_72338_b + 0.1, var20.field_72337_e - 0.1);
      double var12 = clamp(var18.field_72449_c, var20.field_72339_c + 0.1, var20.field_72334_f - 0.1);
      float[] var14 = lookAt(var2, var22, var23, var12, var4);
      float var15 = var14[0] - var4;
      float var16 = var14[1] - var5;
      float var17 = 1.0F - 0.5F * Math.max(0.0F, this.random.nextFloat() * 0.2F - 0.1F);
      var15 = Math.abs(var15) <= 1.0F ? 0.0F : var15 * var17;
      var16 = Math.abs(var16) <= 1.0F ? 0.0F : var16 * var17;
      return new float[]{var4 + var15, MathHelper.func_76131_a(var5 + var16, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, EntityPlayerSP var2, EntityFireball var3, float var4, float var5) {
      if (this.once.getBoolean()) {
         return pointedAt(var1, var2, var4, var5) == var3;
      }

      Vec3 var6 = var2.func_174824_e(1.0F);
      double var7 = this.range.getDouble(5.0);
      AxisAlignedBB var9 = grown(var3);
      return var9.func_72318_a(var6)
         || var9.func_72327_a(var6, var6.func_72441_c(lookX(var4, var5) * var7, lookY(var5) * var7, lookZ(var4, var5) * var7)) != null;
   }

   private static Entity pointedAt(Minecraft var0, EntityPlayerSP var1, float var2, float var3) {
      double var4 = var0.field_71442_b.func_78757_d();
      boolean var6 = var0.field_71442_b.func_78749_i();
      Vec3 var7 = var1.func_174824_e(1.0F);
      double var8 = lookX(var2, var3);
      double var10 = lookY(var3);
      double var12 = lookZ(var2, var3);
      MovingObjectPosition var14 = var0.field_71441_e.func_147447_a(var7, var7.func_72441_c(var8 * var4, var10 * var4, var12 * var4), false, false, true);
      double var15 = var6 ? 6.0 : var4;
      double var17 = var14 != null ? var14.field_72307_f.func_72438_d(var7) : var15;
      Vec3 var19 = var7.func_72441_c(var8 * var15, var10 * var15, var12 * var15);
      Entity var20 = null;
      Vec3 var21 = null;
      double var22 = var17;

      for (Entity var26 : var0.field_71441_e
         .func_72839_b(var1, var1.func_174813_aQ().func_72321_a(var8 * var15, var10 * var15, var12 * var15).func_72314_b(1.0, 1.0, 1.0))) {
         if (var26.func_70067_L() && (!(var26 instanceof EntityPlayer) || !((EntityPlayer)var26).func_175149_v())) {
            float var27 = var26.func_70111_Y();
            AxisAlignedBB var28 = var26.func_174813_aQ().func_72314_b(var27, var27, var27);
            MovingObjectPosition var29 = var28.func_72327_a(var7, var19);
            if (var28.func_72318_a(var7)) {
               if (var22 >= 0.0) {
                  var20 = var26;
                  var21 = var29 == null ? var7 : var29.field_72307_f;
                  var22 = 0.0;
               }
            } else if (var29 != null) {
               double var30 = var7.func_72438_d(var29.field_72307_f);
               if (var30 < var22 || var22 == 0.0) {
                  if (var26 != var1.field_70154_o || var1.canRiderInteract()) {
                     var20 = var26;
                     var21 = var29.field_72307_f;
                     var22 = var30;
                  } else if (var22 == 0.0) {
                     var20 = var26;
                     var21 = var29.field_72307_f;
                  }
               }
            }
         }
      }

      if (var20 != null && !var6 && var4 > 3.0 && var7.func_72438_d(var21) > 3.0) {
         return null;
      } else {
         return var20 == null || !(var22 < var17) && var14 != null ? null : var20;
      }
   }

   private static double lookX(float var0, float var1) {
      return MathHelper.func_76126_a(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -MathHelper.func_76134_b(-var1 * (float) (Math.PI / 180.0));
   }

   private static double lookY(float var0) {
      return MathHelper.func_76126_a(-var0 * (float) (Math.PI / 180.0));
   }

   private static double lookZ(float var0, float var1) {
      return MathHelper.func_76134_b(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -MathHelper.func_76134_b(-var1 * (float) (Math.PI / 180.0));
   }

   private static AxisAlignedBB grown(Entity var0) {
      float var1 = var0.func_70111_Y();
      return var0.func_174813_aQ().func_72314_b(var1, var1, var1);
   }

   private static double distance(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.func_174824_e(1.0F);
      AxisAlignedBB var3 = grown(var1);
      if (var3.func_72318_a(var2)) {
         return 0.0;
      }

      double var4 = clamp(var2.field_72450_a, var3.field_72340_a, var3.field_72336_d) - var2.field_72450_a;
      double var6 = clamp(var2.field_72448_b, var3.field_72338_b, var3.field_72337_e) - var2.field_72448_b;
      double var8 = clamp(var2.field_72449_c, var3.field_72339_c, var3.field_72334_f) - var2.field_72449_c;
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   private static float angleTo(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.func_174824_e(1.0F);
      if (grown(var1).func_72318_a(var2)) {
         return 0.0F;
      }

      float var3 = (float)Math.toDegrees(Math.atan2(var1.field_70161_v - var2.field_72449_c, var1.field_70165_t - var2.field_72450_a)) - 90.0F;
      return Math.abs(MathHelper.func_76142_g(var3 - var0.field_70177_z)) * 2.0F;
   }

   private static boolean hasNaN(AxisAlignedBB var0) {
      return Double.isNaN(var0.field_72340_a)
         || Double.isNaN(var0.field_72338_b)
         || Double.isNaN(var0.field_72339_c)
         || Double.isNaN(var0.field_72336_d)
         || Double.isNaN(var0.field_72337_e)
         || Double.isNaN(var0.field_72334_f);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] lookAt(EntityPlayerSP var0, double var1, double var3, double var5, float var7) {
      Vec3 var8 = var0.func_174824_e(1.0F);
      double var9 = var1 - var8.field_72450_a;
      double var11 = var3 - var8.field_72448_b;
      double var13 = var5 - var8.field_72449_c;
      double var15 = Math.sqrt(var9 * var9 + var13 * var13);
      float var17 = (float)Math.toDegrees(Math.atan2(var13, var9)) - 90.0F;
      float var18 = (float)(-Math.toDegrees(Math.atan2(var11, var15)));
      return new float[]{var7 + MathHelper.func_76142_g(var17 - var7), MathHelper.func_76131_a(var18, -90.0F, 90.0F)};
   }

   @Override
   protected void onInput(MovementInput var1) {
      if (this.aiming && this.sneak.getBoolean() && !var1.field_78899_d) {
         var1.field_78899_d = true;
         var1.field_78900_b *= 0.3F;
         var1.field_78902_a *= 0.3F;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      EntityFireball var2 = this.target;
      if (this.on() && this.showTarget.getBoolean() && var2 != null && !var2.field_70128_L) {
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
