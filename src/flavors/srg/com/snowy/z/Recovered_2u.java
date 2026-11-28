package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_2u {
   public static final String CAT = S.d("uuxQBy6Hmdg1qhYZGYM=", -1460923577);
   private static final double REACH = 4.5;
   private static final double CENTRE = 0.2;
   private static final int MAX_WAY = 8;
   private int wayPlaced;
   private static final EnumFacing[] AROUND = new EnumFacing[]{EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.EAST};
   private static Recovered_2u instance;
   private final Property enabled;
   private final Property speed;
   private final Property requireGround;
   private final Property progressBar;
   private boolean wasOn;
   private BlockPos feet;
   private int startSide;
   private int previousSlot = -1;
   private boolean centring;
   private Property strongest;
   private Property saveObsidian;
   private BlockPos clickPos;
   private EnumFacing clickFace;
   private Vec3 clickVec;

   public Recovered_2u(Configuration var1) {
      instance = this;
      Claims.register(this, 85, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_2u.this.enabled.getBoolean() && Recovered_2u.this.feet != null;
         }
      });
      this.enabled = var1.get(
         S.d("W0csp+RAD7jTJu1YTT0=", -1031813159),
         S.d("rS+JHqnE7aC4FiCWgFc=", -1531706693),
         false,
         S.d("F3HpqV2sqQkbADhx6bsKs0PtF0k9d+XBYuOtijsl8jayX4gLAoBtAYEqtIkYo5+iGu/fXkRdv8yVms2LvkPS4rCf5RTnwJUnQnZSofye7HA+Hu4kREeqxWqwzUEhcsOS4r4=", -924854902)
      );
      this.speed = var1.get(
         S.d("MRxoc0EviO0Ud4DADbI=", 1216730551),
         S.d("KciptReE9acqpw==", 1000850264),
         1.0,
         S.d("Yu0FV2SKm1SzIYGcPBSzRKihp4UZ22NHTJam89EYmgy5faErEWm78dP/8VdGblx/R+M3ve/9ObAtFOunWRm1IMk+", 1999918615),
         0.1,
         1.0
      );
      this.requireGround = var1.get(
         S.d("Mce6KBwTgu221FjyGPc=", -773001147),
         S.d("5IEk9joX4ACDKPJjMIiyQ54JislKt16JZJjvRQ==", 735305308),
         true,
         S.d("Rq4wZFvB4GCgQaZUIcLj6ak726eoS5Ak6XHU/fQkGT6LD5OdObc=", 1120098114)
      );
      this.progressBar = var1.get(
         S.d("ZH1e+KzgZzCYgXSkC1Q=", -1854817431),
         S.d("FMENEREJTEtaHOLHRjiJb9ss6I0wwXRG1aLi8yDK1aQyDg==", 548260725),
         true,
         S.d("UQBHbpm9QoT8lWoycmvB5r8FuTfpaoNpr0+ofia5aDCpQO5D99vA0Bd6nFn/K/tUXDQm8PxRCBcdVxv0NKoGkPLa", -1692788971)
      );
      this.strongest = var1.get(
         S.d("5/Mou5HKogrAsNOiTmw=", 1658672183),
         S.d("+Ys1E8BJhQIG1Ew4AtO4+/v3uM0pGr8rgbPbce5YWWfBB9FVYXYs2bk5Tu0=", 1612356211),
         true,
         S.d("tGA2OZDa5xfyIPHyEJxM7x7NMSYgxNtQptVAB6j0V1wNESNi9toWyGygY1BfPRhqGg+OptwUeFUnfNOG25c2Cw==", 1224852970)
      );
      this.saveObsidian = var1.get(
         S.d("FKxtWYH9FYxx1H128Oc=", -1036377609),
         S.d("qFjL3F5hchlyPamxdhJJrCnGR2+ldY+3P0c=", 426581288),
         false,
         S.d("7nCa+4fjdVyHIoNtoIOcdEbZbDDmtZqOuZaLr4dQtn965vOPQZQfjw==", -855195486)
      );
   }

   public Property progressBarProp() {
      return this.progressBar;
   }

   public Property strongestProp() {
      return this.strongest;
   }

   public Property saveObsidianProp() {
      return this.saveObsidian;
   }

   private int[] progress(Minecraft var1) {
      if (this.feet != null && var1.field_71439_g != null && var1.field_71441_e != null) {
         AxisAlignedBB var2 = var1.field_71439_g.func_174813_aQ();
         byte var3 = 0;
         int var4 = 0;
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 2; var6++) {
            for (EnumFacing var10 : AROUND) {
               var5.add(this.feet.func_177972_a(var10).func_177981_b(var6));
            }
         }

         var5.add(this.feet.func_177981_b(2));

         for (BlockPos var12 : var5) {
            boolean var13 = !open(var1, var12);
            if (var13 || !var2.func_72326_a(new AxisAlignedBB(var12, var12.func_177982_a(1, 1, 1)))) {
               var4++;
               var3 += var13 ? 1 : 0;
            }
         }

         return new int[]{var3, var4};
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.progressBar.getBoolean()
         && !var2.field_71474_y.field_74330_P) {
         int[] var3 = this.progress(var2);
         if (var3 != null && var3[1] != 0) {
            ProgressBar.draw(
               var1.resolution,
               S.d("pH/u9dLX0jP3/RzPcMfRoJ9u", -702585896)
                  + var3[0]
                  + S.d("nno=", 1245775061)
                  + var3[1]
                  + (this.centring ? S.d("gk+8unfrmjbsc8vIVRZav60E", 2062980125) : ""),
               (float)var3[0] / var3[1]
            );
         }
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property requireGroundProp() {
      return this.requireGround;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && var2.field_71441_e != null) {
         EntityPlayerSP var3 = var2.field_71439_g;
         boolean var4 = this.enabled.getBoolean();
         if (var4 != this.wasOn) {
            this.wasOn = var4;
            if (var4) {
               this.begin(var3);
            } else {
               this.end(var3);
            }
         }

         if (var4) {
            if (this.requireGround.getBoolean() && !var3.field_70122_E && this.feet == null) {
               this.enabled.set(false);
            } else if (var2.field_71462_r == null && !Claims.blocked(this, Claims.Resource.LOOK)) {
               int var5 = this.blockSlot(var3);
               if (var5 < 0) {
                  this.enabled.set(false);
               } else {
                  if (var3.field_71071_by.field_70461_c != var5) {
                     var3.field_71071_by.field_70461_c = var5;
                     GameAccess.syncHeldItem(var2.field_71442_b);
                  }

                  if (var3.field_70122_E || this.feet == null) {
                     this.feet = new BlockPos(var3.field_70165_t, var3.field_70163_u + 0.01, var3.field_70161_v);
                  }

                  this.centring = !centred(var3);
                  List var6 = this.plan(var2);
                  if (var6.isEmpty()) {
                     if (!this.centring) {
                        this.enabled.set(false);
                     }
                  } else {
                     for (BlockPos[] var8 : var6) {
                        float[] var9 = this.aim(var2, var8[0]);
                        if (var9 != null) {
                           float var10 = RotationManager.get().getSentYaw();
                           float var11 = RotationManager.get().getSentPitch();
                           float var12 = (float)this.speed.getDouble(1.0);
                           float var13 = var10 + MathHelper.func_76142_g(var9[0] - var10) * var12;
                           float var14 = var11 + (var9[1] - var11) * var12;
                           if (!RotationManager.get().aim(this, 85, var13, var14, true)) {
                              return;
                           }

                           t.ensurePlaced();
                           MovingObjectPosition var15 = trace(var2, var3.func_174824_e(1.0F), var13, var14);
                           if (var15 != null
                              && var15.field_72313_a == MovingObjectType.BLOCK
                              && var15.func_178782_a().equals(this.clickPos)
                              && var15.field_178784_b == this.clickFace
                              && buildingBlock(var3.func_70694_bm())) {
                              RotationManager.get().notePlacing();
                              if (var2.field_71442_b
                                 .func_178890_a(var3, var2.field_71441_e, var3.func_70694_bm(), this.clickPos, this.clickFace, var15.field_72307_f)) {
                                 PlaceWatch.placed(S.d("vYKZ4olO2zzTd8GIQcEZIA==", 1119307907), this.clickPos.func_177972_a(this.clickFace));
                                 if (this.clickPos.func_177972_a(this.clickFace).func_177956_o() >= this.feet.func_177956_o() + 2
                                    && !this.clickPos.func_177972_a(this.clickFace).equals(this.feet.func_177981_b(2))) {
                                    this.wayPlaced++;
                                 }

                                 var3.func_71038_i();
                              }
                           }

                           return;
                        }
                     }

                     if (!this.centring && this.onlyTopLeft(var6) && !Snowy.instance.getBinds().heldDown(Snowy.instance.getBinds().blockIn())) {
                        this.enabled.set(false);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean onlyTopLeft(List<BlockPos[]> var1) {
      for (BlockPos[] var3 : var1) {
         if (var3[0].func_177956_o() < this.feet.func_177956_o() + 2) {
            return false;
         }
      }

      return true;
   }

   private void begin(EntityPlayerSP var1) {
      this.wayPlaced = 0;
      this.previousSlot = var1.field_71071_by.field_70461_c;
      this.startSide = MathHelper.func_76128_c(var1.field_70177_z / 90.0F + 0.5) & 3;
      this.feet = null;
      this.clickPos = null;
   }

   private void end(EntityPlayerSP var1) {
      this.feet = null;
      this.clickPos = null;
      this.centring = false;
      if (var1 != null && this.previousSlot >= 0 && this.previousSlot != var1.field_71071_by.field_70461_c) {
         var1.field_71071_by.field_70461_c = this.previousSlot;
      }

      this.previousSlot = -1;
   }

   private List<BlockPos[]> plan(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      AxisAlignedBB var3 = var1.field_71439_g.func_174813_aQ();

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 4; var5++) {
            BlockPos var6 = this.feet.func_177972_a(AROUND[this.startSide + var5 & 3]).func_177981_b(var4);
            if (open(var1, var6) && !var3.func_72326_a(new AxisAlignedBB(var6, var6.func_177982_a(1, 1, 1)))) {
               var2.add(new BlockPos[]{var6});
            }
         }
      }

      BlockPos var10 = this.feet.func_177981_b(2);
      if (open(var1, var10)) {
         var2.add(new BlockPos[]{var10});
         boolean var11 = false;

         for (EnumFacing var9 : EnumFacing.values()) {
            if (var9 != EnumFacing.DOWN && !open(var1, var10.func_177972_a(var9))) {
               var11 = true;
            }
         }

         if (!var11) {
            for (BlockPos var14 : this.wayToTop(var1, var10, var3)) {
               var2.add(new BlockPos[]{var14});
            }
         }
      }

      return var2;
   }

   private List<BlockPos> wayToTop(Minecraft var1, BlockPos var2, AxisAlignedBB var3) {
      ArrayList var4 = new ArrayList();
      if (this.wayPlaced >= 8) {
         return var4;
      }

      Vec3 var5 = var1.field_71439_g.func_174824_e(1.0F);
      HashSet var6 = new HashSet();
      ArrayDeque var7 = new ArrayDeque();
      var6.add(var2);
      var7.add(var2);

      while (!var7.isEmpty() && var4.size() < 300) {
         BlockPos var8 = (BlockPos)var7.poll();

         for (EnumFacing var12 : EnumFacing.values()) {
            BlockPos var13 = var8.func_177972_a(var12);
            if (!var6.contains(var13)
               && Math.abs(var13.func_177958_n() - this.feet.func_177958_n()) <= 4
               && Math.abs(var13.func_177952_p() - this.feet.func_177952_p()) <= 4
               && var13.func_177956_o() >= var2.func_177956_o()
               && var13.func_177956_o() <= var2.func_177956_o() + 2
               && !(var5.func_72436_e(new Vec3(var13).func_72441_c(0.5, 0.5, 0.5)) > 29.160000000000004)) {
               var6.add(var13);
               boolean var14 = var13.func_177958_n() == this.feet.func_177958_n()
                  && var13.func_177952_p() == this.feet.func_177952_p()
                  && var13.func_177956_o() < var2.func_177956_o();
               if (!var14 && open(var1, var13) && !var3.func_72326_a(new AxisAlignedBB(var13, var13.func_177982_a(1, 1, 1)))) {
                  var4.add(var13);
                  var7.add(var13);
               }
            }
         }
      }

      return var4;
   }

   private float[] aim(Minecraft var1, BlockPos var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      Vec3 var4 = var3.func_174824_e(1.0F);
      float var5 = RotationManager.get().getSentYaw();
      float var6 = RotationManager.get().getSentPitch();
      float[] var7 = null;
      double var8 = Double.MAX_VALUE;
      MovingObjectPosition var10 = null;

      for (EnumFacing var14 : EnumFacing.values()) {
         BlockPos var15 = var2.func_177972_a(var14.func_176734_d());
         if (!open(var1, var15) && ((ItemBlock)var3.func_70694_bm().func_77973_b()).func_179222_a(var1.field_71441_e, var15, var14, var3, var3.func_70694_bm())
            )
          {
            for (double var16 = 0.15; var16 <= 0.86; var16 += 0.175) {
               for (double var18 = 0.15; var18 <= 0.86; var18 += 0.175) {
                  Vec3 var20 = facePoint(var15, var14, var16, var18);
                  if (!(var4.func_72436_e(var20) > 20.25)) {
                     double var21 = var20.field_72450_a - var4.field_72450_a;
                     double var23 = var20.field_72448_b - var4.field_72448_b;
                     double var25 = var20.field_72449_c - var4.field_72449_c;
                     float var27 = var5 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var5);
                     float var28 = (float)(-Math.toDegrees(Math.atan2(var23, Math.sqrt(var21 * var21 + var25 * var25))));
                     double var29 = Math.abs(var27 - var5) + Math.abs(var28 - var6);
                     if (!(var29 >= var8)) {
                        MovingObjectPosition var31 = trace(var1, var4, var27, var28);
                        if (var31 != null
                           && var31.field_72313_a == MovingObjectType.BLOCK
                           && var31.func_178782_a().equals(var15)
                           && var31.field_178784_b == var14) {
                           var7 = new float[]{var27, var28};
                           var8 = var29;
                           var10 = var31;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var7 != null) {
         this.clickPos = var10.func_178782_a();
         this.clickFace = var10.field_178784_b;
         this.clickVec = var10.field_72307_f;
      }

      return var7;
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_2u var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.enabled.getBoolean() && var2.field_71439_g != null) {
         if (var1.centring) {
            EntityPlayerSP var3 = var2.field_71439_g;
            double var4 = Math.floor(var3.field_70165_t) + 0.5 - var3.field_70165_t;
            double var6 = Math.floor(var3.field_70161_v) + 0.5 - var3.field_70161_v;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            if (!(var8 < 0.001)) {
               var0.field_78901_c = false;
               var0.field_78899_d = false;
               double var10 = Math.sqrt(var3.field_70159_w * var3.field_70159_w + var3.field_70179_y * var3.field_70179_y);
               if (var8 <= var10 * 0.546 / 0.454 + 0.02) {
                  var0.field_78900_b = 0.0F;
                  var0.field_78902_a = 0.0F;
               } else {
                  RotationManager var12 = RotationManager.get();
                  float var13 = var12.shouldFixMovement() ? var12.getYaw() : var3.field_70177_z;
                  float var14 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float[] var15 = RotationManager.correctedInput(var14, var13, 1.0F, 0.0F, false);
                  if (var15 != null) {
                     var0.field_78900_b = var15[0];
                     var0.field_78902_a = var15[1];
                  }
               }
            }
         }
      }
   }

   private static boolean centred(EntityPlayerSP var0) {
      double var1 = var0.field_70165_t - Math.floor(var0.field_70165_t);
      double var3 = var0.field_70161_v - Math.floor(var0.field_70161_v);
      return Math.abs(var1 - 0.5) <= 0.2 && Math.abs(var3 - 0.5) <= 0.2;
   }

   private static Vec3 facePoint(BlockPos var0, EnumFacing var1, double var2, double var4) {
      double var6 = var0.func_177958_n() + 0.5 + var1.func_82601_c() * 0.5;
      double var8 = var0.func_177956_o() + 0.5 + var1.func_96559_d() * 0.5;
      double var10 = var0.func_177952_p() + 0.5 + var1.func_82599_e() * 0.5;
      if (var1.func_176740_k() == Axis.Y) {
         var6 = var0.func_177958_n() + var2;
         var10 = var0.func_177952_p() + var4;
      } else if (var1.func_176740_k() == Axis.X) {
         var8 = var0.func_177956_o() + var2;
         var10 = var0.func_177952_p() + var4;
      } else {
         var6 = var0.func_177958_n() + var2;
         var8 = var0.func_177956_o() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   private static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3) {
      float var4 = MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.func_76134_b(-var3 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.func_76126_a(-var3 * (float) (Math.PI / 180.0));
      Vec3 var8 = var1.func_72441_c(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.field_71441_e.func_147447_a(var1, var8, false, false, false);
   }

   private static boolean open(Minecraft var0, BlockPos var1) {
      return var0.field_71441_e.func_180495_p(var1).func_177230_c().func_176200_f(var0.field_71441_e, var1);
   }

   private int blockSlot(EntityPlayerSP var1) {
      boolean var2 = this.strongest.getBoolean();
      if (!var2 && this.usable(var1.field_71071_by.func_70448_g())) {
         return var1.field_71071_by.field_70461_c;
      }

      int var3 = -1;
      float var4 = -1.0F;

      for (int var5 = 0; var5 < 9; var5++) {
         ItemStack var6 = var1.field_71071_by.field_70462_a[var5];
         if (this.usable(var6)) {
            float var7 = var2 ? toughness(((ItemBlock)var6.func_77973_b()).func_179223_d()) : 0.0F;
            if (var3 < 0 || var7 > var4 + 0.01F || Math.abs(var7 - var4) <= 0.01F && var6.field_77994_a > var1.field_71071_by.field_70462_a[var3].field_77994_a
               )
             {
               var3 = var5;
               var4 = var7;
            }
         }
      }

      return var3;
   }

   private boolean usable(ItemStack var1) {
      return buildingBlock(var1) && (!this.saveObsidian.getBoolean() || ((ItemBlock)var1.func_77973_b()).func_179223_d() != Blocks.field_150343_Z);
   }

   private static float toughness(Block var0) {
      float var1 = var0.func_176195_g(Minecraft.func_71410_x().field_71441_e, BlockPos.field_177992_a);
      return var0.func_149638_a(null) * 10.0F + Math.max(0.0F, var1);
   }

   private static boolean buildingBlock(ItemStack var0) {
      return var0 != null && var0.field_77994_a > 0 && var0.func_77973_b() instanceof ItemBlock
         ? allowedBlock(((ItemBlock)var0.func_77973_b()).func_179223_d())
         : false;
   }

   private static boolean allowedBlock(Block var0) {
      return var0 == Blocks.field_150325_L
         || var0 == Blocks.field_150364_r
         || var0 == Blocks.field_150363_s
         || var0 == Blocks.field_150344_f
         || var0 == Blocks.field_150405_ch
         || var0 == Blocks.field_150406_ce
         || var0 == Blocks.field_150377_bs
         || var0 == Blocks.field_150360_v
         || var0 == Blocks.field_150403_cj
         || var0 == Blocks.field_150359_w
         || var0 == Blocks.field_150399_cn;
   }
}
