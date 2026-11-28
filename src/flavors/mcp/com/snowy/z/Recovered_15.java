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

public final class Recovered_15 {
   public static final String CAT = S.d("r2xiXhMA5G1iExJfBxA=", 1514536814);
   private static final double REACH = 4.5;
   private static final double CENTRE = 0.2;
   private static final int MAX_WAY = 8;
   private int wayPlaced;
   private static final EnumFacing[] AROUND = new EnumFacing[]{EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.EAST};
   private static Recovered_15 instance;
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

   public Recovered_15(Configuration var1) {
      instance = this;
      Claims.register(this, 85, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_15.this.enabled.getBoolean() && Recovered_15.this.feet != null;
         }
      });
      this.enabled = var1.get(
         S.d("NW2q1qHGN3QFg3ZN68g=", -1402928244),
         S.d("MTLuROd91n0nFkwlhpA=", -1761099599),
         false,
         S.d("GhNDShFcNVBK6jw0be+JSsrO0RCZbpcxtMP0Pk5VZQrJy+qjEbkLij0or8Ih2wfNoRDU69yu7++T+13TtxthyGbsyEcC1F6VBStHupnWYrlEqakKxZW5ZzMw3e28teQlqvk=", 247977113)
      );
      this.speed = var1.get(
         S.d("4qQSCN0QSjcqy4nTV5s=", 1116800482),
         S.d("R4QQzwUwnq1ymw==", -1493260895),
         1.0,
         S.d("1cbW9zc/tmXlm14GFbgOG+lCLEKssMzey8kgGQVi4tq/XKBAI4nuOsOqPmQgVi/lDYS93n2u125WCqAZ8mg/Yfp6", 1696785201),
         0.1,
         1.0
      );
      this.requireGround = var1.get(
         S.d("JFjDvJ/H0wekBpineN4=", -1838025896),
         S.d("aD5oCAT/oslnTzEjV68Gic5zqoXrFS6k1ZGeLQ==", 679069473),
         true,
         S.d("NDhChRC1W2ouR4oZvHG9Ge0qpMdsxU0br1PFXYwCuE4qg395WQc=", -20584856)
      );
      this.progressBar = var1.get(
         S.d("KrifLz8fEGrmG938DlY=", 764895934),
         S.d("143k8F56i/O82vawZ8cK5zgguDSvPRCQ7M6HGyRkrYv88Q==", 1559577534),
         true,
         S.d("7AJNwOkBeKj1cIO19LgNh+gmTy3b821X80qTXq5e9R5npLZM3nF7i9tUcT/OybFqBaymdG5uOdCQrjMQy2q6cxt4", 1464494986)
      );
      this.strongest = var1.get(
         S.d("p3bKZKA+6OLC42t64fc=", -683610166),
         S.d("0rqzItgjmA6pVt8/oWMWRG+AfD5yYL2f5l3JPD8cNQRfjaqYf1Y+PlkFJ0o=", -685987973),
         true,
         S.d("oum5ZH2iTtlmeuKeQHT3iAo71d9rk9c615VVfW9GiOTCHVKpUi60JCPQJkcRw8GY03Wdtn6JYS7KODzMlx/87Q==", -2050395161)
      );
      this.saveObsidian = var1.get(
         S.d("gfNeedFAkxknVsa7b4Q=", -1158052102),
         S.d("7X+13aPjUB4dkcCOckHpiRwta3Z50ZVqGp8=", 2069409099),
         false,
         S.d("biyGU6ZElAhRp2UNPYaaUdrrm9wNgPd28MkUg6WLzVvZig07O2LCVA==", -453802939)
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
      if (this.feet != null && var1.thePlayer != null && var1.theWorld != null) {
         AxisAlignedBB var2 = var1.thePlayer.getEntityBoundingBox();
         byte var3 = 0;
         int var4 = 0;
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 2; var6++) {
            for (EnumFacing var10 : AROUND) {
               var5.add(this.feet.offset(var10).up(var6));
            }
         }

         var5.add(this.feet.up(2));

         for (BlockPos var12 : var5) {
            boolean var13 = !open(var1, var12);
            if (var13 || !var2.intersectsWith(new AxisAlignedBB(var12, var12.add(1, 1, 1)))) {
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.enabled.getBoolean() && this.progressBar.getBoolean() && !var2.gameSettings.showDebugInfo
         )
       {
         int[] var3 = this.progress(var2);
         if (var3 != null && var3[1] != 0) {
            ProgressBar.draw(
               var1.resolution,
               S.d("5LEm82fRIYp6gcIHgTU6tQKd", 1189863206)
                  + var3[0]
                  + S.d("hoQ=", -2126658402)
                  + var3[1]
                  + (this.centring ? S.d("AkiMtijZNB5/OJW6qomLOlZl", -2107220520) : ""),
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && var2.theWorld != null) {
         EntityPlayerSP var3 = var2.thePlayer;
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
            if (this.requireGround.getBoolean() && !var3.onGround && this.feet == null) {
               this.enabled.set(false);
            } else if (var2.currentScreen == null && !Claims.blocked(this, Claims.Resource.LOOK)) {
               int var5 = this.blockSlot(var3);
               if (var5 < 0) {
                  this.enabled.set(false);
               } else {
                  if (var3.inventory.currentItem != var5) {
                     var3.inventory.currentItem = var5;
                     GameAccess.syncHeldItem(var2.playerController);
                  }

                  if (var3.onGround || this.feet == null) {
                     this.feet = new BlockPos(var3.posX, var3.posY + 0.01, var3.posZ);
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
                           float var13 = var10 + MathHelper.wrapAngleTo180_float(var9[0] - var10) * var12;
                           float var14 = var11 + (var9[1] - var11) * var12;
                           if (!RotationManager.get().aim(this, 85, var13, var14, true)) {
                              return;
                           }

                           j.ensurePlaced();
                           MovingObjectPosition var15 = trace(var2, var3.getPositionEyes(1.0F), var13, var14);
                           if (var15 != null
                              && var15.typeOfHit == MovingObjectType.BLOCK
                              && var15.getBlockPos().equals(this.clickPos)
                              && var15.sideHit == this.clickFace
                              && buildingBlock(var3.getHeldItem())) {
                              RotationManager.get().notePlacing();
                              if (var2.playerController
                                 .onPlayerRightClick(var3, var2.theWorld, var3.getHeldItem(), this.clickPos, this.clickFace, var15.hitVec)) {
                                 PlaceWatch.placed(S.d("q0+D2zWVCZ9uZIwRbpA5RA==", 1627873067), this.clickPos.offset(this.clickFace));
                                 if (this.clickPos.offset(this.clickFace).getY() >= this.feet.getY() + 2
                                    && !this.clickPos.offset(this.clickFace).equals(this.feet.up(2))) {
                                    this.wayPlaced++;
                                 }

                                 var3.swingItem();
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
         if (var3[0].getY() < this.feet.getY() + 2) {
            return false;
         }
      }

      return true;
   }

   private void begin(EntityPlayerSP var1) {
      this.wayPlaced = 0;
      this.previousSlot = var1.inventory.currentItem;
      this.startSide = MathHelper.floor_double(var1.rotationYaw / 90.0F + 0.5) & 3;
      this.feet = null;
      this.clickPos = null;
   }

   private void end(EntityPlayerSP var1) {
      this.feet = null;
      this.clickPos = null;
      this.centring = false;
      if (var1 != null && this.previousSlot >= 0 && this.previousSlot != var1.inventory.currentItem) {
         var1.inventory.currentItem = this.previousSlot;
      }

      this.previousSlot = -1;
   }

   private List<BlockPos[]> plan(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      AxisAlignedBB var3 = var1.thePlayer.getEntityBoundingBox();

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 4; var5++) {
            BlockPos var6 = this.feet.offset(AROUND[this.startSide + var5 & 3]).up(var4);
            if (open(var1, var6) && !var3.intersectsWith(new AxisAlignedBB(var6, var6.add(1, 1, 1)))) {
               var2.add(new BlockPos[]{var6});
            }
         }
      }

      BlockPos var10 = this.feet.up(2);
      if (open(var1, var10)) {
         var2.add(new BlockPos[]{var10});
         boolean var11 = false;

         for (EnumFacing var9 : EnumFacing.values()) {
            if (var9 != EnumFacing.DOWN && !open(var1, var10.offset(var9))) {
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

      Vec3 var5 = var1.thePlayer.getPositionEyes(1.0F);
      HashSet var6 = new HashSet();
      ArrayDeque var7 = new ArrayDeque();
      var6.add(var2);
      var7.add(var2);

      while (!var7.isEmpty() && var4.size() < 300) {
         BlockPos var8 = (BlockPos)var7.poll();

         for (EnumFacing var12 : EnumFacing.values()) {
            BlockPos var13 = var8.offset(var12);
            if (!var6.contains(var13)
               && Math.abs(var13.getX() - this.feet.getX()) <= 4
               && Math.abs(var13.getZ() - this.feet.getZ()) <= 4
               && var13.getY() >= var2.getY()
               && var13.getY() <= var2.getY() + 2
               && !(var5.squareDistanceTo(new Vec3(var13).addVector(0.5, 0.5, 0.5)) > 29.160000000000004)) {
               var6.add(var13);
               boolean var14 = var13.getX() == this.feet.getX() && var13.getZ() == this.feet.getZ() && var13.getY() < var2.getY();
               if (!var14 && open(var1, var13) && !var3.intersectsWith(new AxisAlignedBB(var13, var13.add(1, 1, 1)))) {
                  var4.add(var13);
                  var7.add(var13);
               }
            }
         }
      }

      return var4;
   }

   private float[] aim(Minecraft var1, BlockPos var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      Vec3 var4 = var3.getPositionEyes(1.0F);
      float var5 = RotationManager.get().getSentYaw();
      float var6 = RotationManager.get().getSentPitch();
      float[] var7 = null;
      double var8 = Double.MAX_VALUE;
      MovingObjectPosition var10 = null;

      for (EnumFacing var14 : EnumFacing.values()) {
         BlockPos var15 = var2.offset(var14.getOpposite());
         if (!open(var1, var15) && ((ItemBlock)var3.getHeldItem().getItem()).canPlaceBlockOnSide(var1.theWorld, var15, var14, var3, var3.getHeldItem())) {
            for (double var16 = 0.15; var16 <= 0.86; var16 += 0.175) {
               for (double var18 = 0.15; var18 <= 0.86; var18 += 0.175) {
                  Vec3 var20 = facePoint(var15, var14, var16, var18);
                  if (!(var4.squareDistanceTo(var20) > 20.25)) {
                     double var21 = var20.xCoord - var4.xCoord;
                     double var23 = var20.yCoord - var4.yCoord;
                     double var25 = var20.zCoord - var4.zCoord;
                     float var27 = var5 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var5);
                     float var28 = (float)(-Math.toDegrees(Math.atan2(var23, Math.sqrt(var21 * var21 + var25 * var25))));
                     double var29 = Math.abs(var27 - var5) + Math.abs(var28 - var6);
                     if (!(var29 >= var8)) {
                        MovingObjectPosition var31 = trace(var1, var4, var27, var28);
                        if (var31 != null && var31.typeOfHit == MovingObjectType.BLOCK && var31.getBlockPos().equals(var15) && var31.sideHit == var14) {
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
         this.clickPos = var10.getBlockPos();
         this.clickFace = var10.sideHit;
         this.clickVec = var10.hitVec;
      }

      return var7;
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_15 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.enabled.getBoolean() && var2.thePlayer != null) {
         if (var1.centring) {
            EntityPlayerSP var3 = var2.thePlayer;
            double var4 = Math.floor(var3.posX) + 0.5 - var3.posX;
            double var6 = Math.floor(var3.posZ) + 0.5 - var3.posZ;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            if (!(var8 < 0.001)) {
               var0.jump = false;
               var0.sneak = false;
               double var10 = Math.sqrt(var3.motionX * var3.motionX + var3.motionZ * var3.motionZ);
               if (var8 <= var10 * 0.546 / 0.454 + 0.02) {
                  var0.moveForward = 0.0F;
                  var0.moveStrafe = 0.0F;
               } else {
                  RotationManager var12 = RotationManager.get();
                  float var13 = var12.shouldFixMovement() ? var12.getYaw() : var3.rotationYaw;
                  float var14 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float[] var15 = RotationManager.correctedInput(var14, var13, 1.0F, 0.0F, false);
                  if (var15 != null) {
                     var0.moveForward = var15[0];
                     var0.moveStrafe = var15[1];
                  }
               }
            }
         }
      }
   }

   private static boolean centred(EntityPlayerSP var0) {
      double var1 = var0.posX - Math.floor(var0.posX);
      double var3 = var0.posZ - Math.floor(var0.posZ);
      return Math.abs(var1 - 0.5) <= 0.2 && Math.abs(var3 - 0.5) <= 0.2;
   }

   private static Vec3 facePoint(BlockPos var0, EnumFacing var1, double var2, double var4) {
      double var6 = var0.getX() + 0.5 + var1.getFrontOffsetX() * 0.5;
      double var8 = var0.getY() + 0.5 + var1.getFrontOffsetY() * 0.5;
      double var10 = var0.getZ() + 0.5 + var1.getFrontOffsetZ() * 0.5;
      if (var1.getAxis() == Axis.Y) {
         var6 = var0.getX() + var2;
         var10 = var0.getZ() + var4;
      } else if (var1.getAxis() == Axis.X) {
         var8 = var0.getY() + var2;
         var10 = var0.getZ() + var4;
      } else {
         var6 = var0.getX() + var2;
         var8 = var0.getY() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   private static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3) {
      float var4 = MathHelper.cos(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.cos(-var3 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.sin(-var3 * (float) (Math.PI / 180.0));
      Vec3 var8 = var1.addVector(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.theWorld.rayTraceBlocks(var1, var8, false, false, false);
   }

   private static boolean open(Minecraft var0, BlockPos var1) {
      return var0.theWorld.getBlockState(var1).getBlock().isReplaceable(var0.theWorld, var1);
   }

   private int blockSlot(EntityPlayerSP var1) {
      boolean var2 = this.strongest.getBoolean();
      if (!var2 && this.usable(var1.inventory.getCurrentItem())) {
         return var1.inventory.currentItem;
      }

      int var3 = -1;
      float var4 = -1.0F;

      for (int var5 = 0; var5 < 9; var5++) {
         ItemStack var6 = var1.inventory.mainInventory[var5];
         if (this.usable(var6)) {
            float var7 = var2 ? toughness(((ItemBlock)var6.getItem()).getBlock()) : 0.0F;
            if (var3 < 0 || var7 > var4 + 0.01F || Math.abs(var7 - var4) <= 0.01F && var6.stackSize > var1.inventory.mainInventory[var3].stackSize) {
               var3 = var5;
               var4 = var7;
            }
         }
      }

      return var3;
   }

   private boolean usable(ItemStack var1) {
      return buildingBlock(var1) && (!this.saveObsidian.getBoolean() || ((ItemBlock)var1.getItem()).getBlock() != Blocks.obsidian);
   }

   private static float toughness(Block var0) {
      float var1 = var0.getBlockHardness(Minecraft.getMinecraft().theWorld, BlockPos.ORIGIN);
      return var0.getExplosionResistance(null) * 10.0F + Math.max(0.0F, var1);
   }

   private static boolean buildingBlock(ItemStack var0) {
      return var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock ? allowedBlock(((ItemBlock)var0.getItem()).getBlock()) : false;
   }

   private static boolean allowedBlock(Block var0) {
      return var0 == Blocks.wool
         || var0 == Blocks.log
         || var0 == Blocks.log2
         || var0 == Blocks.planks
         || var0 == Blocks.hardened_clay
         || var0 == Blocks.stained_hardened_clay
         || var0 == Blocks.end_stone
         || var0 == Blocks.sponge
         || var0 == Blocks.packed_ice
         || var0 == Blocks.glass
         || var0 == Blocks.stained_glass;
   }
}
