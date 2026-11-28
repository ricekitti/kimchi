package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.CombatTrace;
import com.snowy.util.FallDamage;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;
import org.lwjgl.input.Mouse;

public final class Recovered_11 extends Mod {
   private static final double REACH = 4.5;
   private static final int LOOKAHEAD = 100;
   private static final double[] POINTS = new double[]{0.5, 0.3, 0.7, 0.85, 0.15};
   private static final EnumFacing[] SIDES = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
   private static final double LADDER_DEPTH = 0.125;
   private static final double PLATE_CLEAR = 0.06500000000000002;
   private static final double LATE_COST = 3.0;
   private static final float FALL_MIN = 3.0F;
   private final Property damageOver;
   private final Property centerBlock;
   private final Property buildWall;
   private final Property onlyHolding;
   private final Property onlyRightClick;
   private final Property turnSpeed;
   private final Property switchBack;
   private boolean working;
   private boolean claimNext;
   private boolean engaged;
   private boolean returning;
   private BlockPos placedCell;
   private EnumFacing placedSide;
   private int previousSlot = -1;
   private boolean startedHolding;
   private boolean falling;
   private boolean holdKeys;
   private BlockPos steerCell;
   private AxisAlignedBB steerAt;
   private EnumFacing steerSide;
   private boolean steerLate;
   private BlockPos lastAgainst;
   private EnumFacing lastFace;
   private int userClickTick = Integer.MIN_VALUE;
   private float fallBase;
   private String planWhy = "";
   private String simWhy = "";
   private String lastTraced = "";
   private World lastWorld;
   private double lastX;
   private double lastY;
   private double lastZ;

   public Recovered_11(Configuration var1) {
      super(
         var1,
         S.d("xznE9O7YWF62YpThgCK3u8N/+Ho/Pg==", -2046693816),
         S.d("vf7q5NXEcm4kTHnL", 350739776),
         S.d("LalZBeOFvru6/ExUqzP2L1NjIM1SbgdOJsgjC+cW0TdXjIzXXtK1RAGwU3hV/89iZcgxgGv+c3L6obqdTb04/TP5o/+9vuKRrYy9UmiUe0UyduzXtpDgK1ydO0NwUPqi", 1779887746)
      );
      this.damageOver = this.num(
         S.d("rFqEbH5Uv+E=", 392675282),
         S.d("uvM+/ZZ0YQ9wgNZdDw+uq5gHd+8uHA==", -572370719),
         2,
         0,
         20,
         S.d("igz1pVPc", -185906648),
         S.d(
            "WPh0ozK5c/0MXZkF9zueaxqjhaOTDkSz3OcdoKj63OQZSbANlgYdCthwETRGXxx9RBjrs8DSFWllj08aMJZMVuX/eL9GtVdwB9MQOWEECyVpEHQv3Dnms38Kq2EncQNqaBVr1NwXrBS8gxzA5xx8mzki4bgxqP0b1IhgDPEKIXqC+jcob9RpOZSD3BwWOVJSoaTtJcHsRnYZMTpbQdenjOhLOBvL4YtVboRSxn3qxtRoCogndGLTACjpvV3y0nuE0WQd9VApMCgtx4rX13u6ORnWDm60mAAlRAYKYKYaOd/BTClcTYVTUyxP",
            2109088070
         )
      );
      var1.getCategory(this.cat).remove(S.d("pFTufi6WNY7Xb+aEV1FCMA==", -458332815));
      this.onlyHolding = this.bool(
         S.d("JYKnVgNY8tQ=", -2090688986),
         S.d("viexbiNiunANPuv0DxHfcbH36p94x/qwqBVvytO1ADatSiakiqw=", 1452572163),
         false,
         S.d("tSYqIg7QEa9R2XEMZybwdeIuvSlIU5IfAmmdnz1SuhweZkRtcByL5czeA6WGKu1khIQMPU/ewOYXFzvQ1Qc/emwi2YzvMc88IPTOGimOO5BYbFWdFyS3onstem8jbPGz4w4=", -890486389)
      );
      this.onlyRightClick = this.bool(
         S.d("8nVRoj4XHug=", -1858682436),
         S.d("NlJjeELFR7qTiaULQ95LvN8z5ju3z8uo7mrR0aWGyuIFs/17yDaeFl1TEloOW5fj", -1323622379),
         false,
         S.d(
            "Phkq3WsQYsLD94ywtDRsMq50YdG9VzlPPFCLEwepZjAMD7hizdpvmXlF72heNbSQ5+mqWP9Pf3L31klujL6fibqwoXrnqQI528XWifzFCEwMQa199J6obbohodWnwTmeoIfub+kiMsM4WJS4x1nsjYDlzPPpwZrgUbW5RBKg9cLoFw==",
            -288903176
         )
      );
      this.buildWall = this.bool(
         S.d("ZpRunmHEldka/TPYv9k=", 845878609),
         S.d("/knUc3s4qf1KUtAUbgadtxBp3+s2vRxq", 2080666792),
         true,
         S.d(
            "s2rjDr7wx/p94FH4sJ73XjIKgPa2ym4r7JjK3qvjA7pKeYV7/MCKQ3JXZfaRv96BKReS9V3m2i/0+Joia+bQpwZ2jQRzFYGNQPCfuvvX9GkDjnqB0HATRGBQcrHhBN7lTusScrkoLh0cjhG/qr52gxb3tqLtxUFtPnlOWdO3GzKBPv4+DWUF4OZNeO5QRHke4Hd43qOw1SeFgNPvavPVsXtAoI4=",
            -40535560
         )
      );
      this.turnSpeed = this.num(
         S.d("bDml7iGEn6z8Yh1KE8w=", -14777198),
         S.d("/5ufm+hhuO8RD/cip1Ll+I+Ve3o=", -2041116732),
         180,
         30,
         180,
         S.d("lMA=", 1398990534),
         S.d("V7hvQvZU/eB2LEp0mo5XFlMZygePtYOkrh29F9Q3bDL74ajKn++sztik43xlw1vo9xOv/kmmqQ8+NwurL2f3L56S", -1400051714)
      );
      this.switchBack = this.bool(
         S.d("vGpjCceVOg/cDCTIIo4=", -1680730172),
         S.d("n21GyfkjETy6Zd0pQMa+UYSndPHjWQ==", 1201472758),
         true,
         S.d("UGlk220Cft421urQ78rFEaDUYtdhuJFBiZ9QmpxB0MuUX6fBQmxcHHYguieHgxjVaen/QlRDDo1kg4FWfNj0gKn3ZnAaUCURYTyNKJ79ZeU=", 2009566444)
      );
      this.centerBlock = this.bool(
         S.d("xgGtS5L0unLYpmojWZE=", -1522899962),
         S.d("HED3GESTcKbJuwMs6QSMyzsMTYygE+5gpbj6+mYP", -1095949523),
         true,
         S.d(
            "uDrgj6J7KPQQ3Grc6ZOJ8vXNe0pd8RP1rdrc4rX7tmyblmz3cGChAsySVn1t+kqTtUC+mwuBb+OmXOANP7SitL+Ue2q5vR233eXsELHG5q3FhY1ZTHjCDtVeqqsXxo5lzyLmmvDrGw+sSZ4nKd2FExieDNQ159YO+chFDf+h7x4AvJBgYW2yRGAsPVW2So25u04mXhS8A0B1lNtMzLeArGIf/vi/4Sjkn32kHZiphCB9t/HJsbIFt3gcNxarIcCv",
            -2078417714
         )
      );
      Claims.register(
         this,
         93,
         new Claims.Holder() {
            @Override
            public boolean holds(Claims.Resource var1) {
               return var1 == Claims.Resource.CLICKS
                  ? Recovered_11.this.working || Recovered_11.this.claimNext || Recovered_11.this.returning
                  : (Recovered_11.this.working || Recovered_11.this.claimNext) && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.SLOT);
            }
         }
      );
   }

   @Override
   protected void onDisable() {
      this.endFall(Minecraft.getMinecraft());
      this.working = false;
      this.returning = false;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.userClickTick = var1.thePlayer.ticksExisted;
      return false;
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
      this.userClickTick = var1.thePlayer.ticksExisted;
      return false;
   }

   private static boolean holdingUse(Minecraft var0) {
      return var0.inGameHasFocus && (var0.gameSettings.keyBindUseItem.isKeyDown() || Mouse.isButtonDown(1));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && var2.theWorld != null) {
         this.working = false;
         this.holdKeys = false;
         this.steerCell = null;
         this.steerAt = null;
         this.steerSide = null;
         this.steerLate = false;
         if (!this.on()) {
            this.claimNext = false;
         } else {
            EntityPlayerSP var3 = var2.thePlayer;
            this.noteTeleport(var2, var3);
            if (!var3.onGround && !var3.isOnLadder() && !var3.isInWater() && !var3.isInLava()) {
               if (!this.falling) {
                  this.falling = true;
                  this.startedHolding = isLadder(var3.getHeldItem());
               }

               if (var2.currentScreen == null
                  && !var3.capabilities.allowFlying
                  && var3.ridingEntity == null
                  && !Mods.on(Recovered_1f.class)
                  && (!this.onlyHolding.getBoolean() || this.startedHolding)
                  && (!this.onlyRightClick.getBoolean() || holdingUse(var2))) {
                  if (this.placedCell == null && var3.fallDistance - this.fallBase < 3.0F) {
                     this.claimNext = false;
                     this.turnBack(var2, var3);
                  } else if (this.placedCell != null && this.followLadder(var2, var3)) {
                     this.holdKeys = true;
                     this.turnBack(var2, var3);
                  } else {
                     boolean var4 = this.engaged || this.claimNext;
                     this.holdKeys = this.engaged;
                     if (!var4) {
                        Recovered_11.Fall var5 = this.simulate(var2, var3, false, Integer.MAX_VALUE);
                        if (var5 == null || !this.harmful(var3, var5)) {
                           this.trace(
                              var5 == null
                                 ? S.d("IQaNwF0efIHq8B0xS4heLzY9Cdr09qxYkNBf0E6iK4c=", 1612857876) + this.simWhy
                                 : S.d(
                                    "pch7obZ6uBM4oMLfQr5dSFdwYMOyW7BOsekwU8f0/4XFZIo/nbmoVysyfPnGJWzzWvS5EMAwnEaM88QqEQ87dJDo/iuC2TMvkqOmocJHskJ5og6Qjqg=",
                                    -276970562
                                 )
                           );
                           this.claimNext = false;
                           this.turnBack(var2, var3);
                           return;
                        }
                     }

                     Recovered_11.Plan var8 = this.plan(var2, var3, 0);
                     if (var8 == null) {
                        this.trace(this.planWhy);
                        this.claimNext = false;
                        this.turnBack(var2, var3);
                     } else {
                        if (!this.engaged && !this.claimNext && ladderTick(var8) > this.leadTicks(var3, var8)) {
                           if (ladderTick(var8) > this.leadTicks(var3, var8) + 1) {
                              this.trace(
                                 this.planWhy
                                    + S.d("sW3BFwdxdqPN1qXTmeK2Bpl2s2V9dCDq6n/PoCOOgMsBNnqNM7RC4g7TFKsUjfmQvyoK7ChWhiSU4A==", -1794915170)
                                    + var8.k
                                    + S.d("DeM67Sl8OS1fvRorfTo9C8tNijh6DTZXJp1jBZlzB8uuqGpluXAMDObk1R2p9g==", 523788607)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           String var6 = this.planWhy;
                           Recovered_11.Plan var7 = var3.moveForward == 0.0F && var3.moveStrafing == 0.0F ? var8 : this.plan(var2, var3, 1);
                           this.planWhy = var6;
                           if (var7 != null && (var7.low || !var8.low && var7.after <= var8.after) && ladderTick(var7) - 1 >= this.leadTicks(var3, var7)) {
                              this.trace(
                                 this.planWhy
                                    + S.d("miguMwUjFxbRXQzbZk3wh5BL00gskqAbkhfzUJjiudHuOolGhoMq295Lqmc6KSKvOzdIK1A5esAyCg==", -2084643965)
                                    + var8.k
                                    + S.d("t09SA0DYi/XXOyBch6Y8sdgU172av+kjiEobdDdUyc8NwiBVIIJCi0eLpq9ZCg==", -1120787476)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           this.trace(
                              S.d(
                                    "RApAbmnSWwR1piurUgYTww2q3+oRQco1nCWJKuUk379xcarGiPCmJWVyYT9d/Cya8Il7MvC9Mnw6P8V6EoTX+nMwoNXOBewaR5zgGz+1pOiKAiUj9UBUqMhtlY+P+lfh8+W6bQ1d6EWoOMykd83eUG/G99F/2lwx",
                                    444770520
                                 )
                                 + (
                                    var7 == null
                                       ? S.d("OoppvU3bkKkeT8GbdOs7pDtf", 1092268988)
                                       : S.d("SdBc+4Fn5cC4lYP792shb5F3fcY4zxR8JSEPevmDLx+jPW6E", -899065043)
                                          + var7.k
                                          + S.d("RKumXxgv7dOL0jPKpZ/G2FubTd+IGFq8x0DoVNo+NIbQ8gFm3MPVyDm1s5TM0w==", -619891445)
                                          + this.leadTicks(var3, var7)
                                 )
                                 + S.d("YnU=", -1216373095)
                           );
                        }

                        this.trace(
                           this.planWhy
                              + S.d("ytKkNtlBOMkiAb9aFQGQL0CdJZaUFQ==", 584480234)
                              + (var8.ladder ? S.d("W+CBs438dyMhkhxK", -1833409449) : S.d("R1P3v2G8TWJn5OSi62QyrP7iy7k=", 38681881))
                              + (
                                 var8.late
                                    ? S.d(
                                       "P7qXEyxQfTPKfOlIKQbTZPvGVlrbk2pWKIWgV/7u5l+3imwJSLCzkZtsvnD3GfFX0Uy7vbgFFf+xsJftL5O1t2y9NplTohByG8Og7fl+37Lw2POQKKTanGnT017cJ/DkmxFrS3h5EBo=",
                                       -879634983
                                    )
                                    : ""
                              )
                              + S.d("qOorLOxfia4=", 616223127)
                              + var8.cell
                              + S.d("h/VcnyNJBFE=", 108516990)
                              + var8.k
                              + S.d("RDe6jfUazCit0VR5", 326820527)
                              + (
                                 var8.reachable
                                    ? ""
                                    : S.d("3xQ4vu4tnEuBRndbmRxl2vIBxNetSeBbgaCUsu5sD4CRw+cFt1HM6Or04k/PDErYdS8cu6hCk02J6Ny15WyXEooNRFY=", -589803696)
                              )
                        );
                        RotationManager var9 = RotationManager.get();
                        if (!this.engaged && !this.claimNext && (this.userClickTick == var3.ticksExisted || var9.isActive() && !var9.isOwner(this))) {
                           this.claimNext = true;
                           this.holdKeys = true;
                        } else if (!Claims.blocked(this, Claims.Resource.LOOK) && !Claims.blocked(this, Claims.Resource.SLOT)) {
                           this.engaged = true;
                           this.claimNext = false;
                           this.holdKeys = true;
                           if (this.centerBlock.getBoolean()) {
                              this.steerCell = var8.cell;
                              this.steerAt = var8.at;
                              this.steerSide = var8.side;
                              this.steerLate = var8.late;
                           }

                           float[] var10 = this.step(var2, var8.yaw, var8.pitch, var9.getSentYaw(), var9.getSentPitch());
                           if (var9.aim(this, 93, var10[0], var10[1], true)) {
                              this.working = true;
                              this.returning = true;
                              this.lastAgainst = var8.against;
                              this.lastFace = var8.face;
                              j.ensurePlaced();
                              this.click(var2, var3, var8, var10);
                           }
                        } else {
                           this.claimNext = false;
                        }
                     }
                  }
               } else {
                  this.claimNext = false;
                  this.turnBack(var2, var3);
               }
            } else {
               this.endFall(var2);
               this.turnBack(var2, var3);
            }
         }
      }
   }

   private void click(Minecraft var1, EntityPlayerSP var2, Recovered_11.Plan var3, float[] var4) {
      if (var3.reachable) {
         MovingObjectPosition var5 = trace(var1, var2.getPositionEyes(1.0F), var4[0], var4[1]);
         if (!hits(var5, var3.against, var3.face)) {
            this.trace(S.d("pOZDYemeJg397nASBJveXTsrdhU4qgCKxLsnA7efj7PlfJahVcnNdtv5YrqhefydHuS88k2gq41/d3ycb/7zuE5ZlAdgYS0b6zJNN2PXaqeTzVX2", 2100464618));
         } else {
            BlockPos var6 = var3.against.offset(var3.face);
            AxisAlignedBB var7 = var2.getEntityBoundingBox();
            if (!var7.intersectsWith(new AxisAlignedBB(var6, var6.add(1, 1, 1))) || var3.ladder && clearOfPlates(var7, var6)) {
               if (var2.isUsingItem()) {
                  var1.playerController.onStoppedUsingItem(var2);
               } else if (GameAccess.hittingBlock(var1.playerController)) {
                  var1.playerController.resetBlockRemoving();
               } else if (this.equip(var1, var2, var3.ladder)) {
                  j.notePlacementLook(var4[0], var4[1]);
                  boolean var8 = var1.playerController.onPlayerRightClick(var2, var1.theWorld, var2.getHeldItem(), var3.against, var3.face, var5.hitVec);
                  this.trace(
                     (var3.ladder ? S.d("t14vqQPOTPUSNSYZ", 1706639420) : S.d("xZaqGbZ9YLI=", -1215064100))
                        + (
                           var8
                              ? S.d("k/lN+qOkTc+ltm7BaTWiEFZXUdXsGw==", -2094944809)
                              : S.d("vDfQqtFjlZ9itLLMnmM3zuuAZvh8TxLS5kjEtagLKxQ40gJIYWPV0BATTGE=", -1558796537)
                        )
                        + var6
                  );
                  if (var8) {
                     var2.swingItem();
                     PlaceWatch.placed(S.d("3lrWK4nz6Ju8djh4gdvfJnD2L2/Wdg==", -968004000), var6);
                     if (var3.ladder && var1.theWorld.getBlockState(var6).getBlock() == Blocks.ladder) {
                        this.placedCell = var6;
                        this.placedSide = var3.side;
                     }
                  }
               }
            } else {
               this.trace(
                  S.d("x3TWsIH+BpHauDjZr8oGaCqZCuNek5s2kedUFpq/+qJClaXKhbGNSapM5KqtyXP+rZYxT17VCZ2ZNdv6ttRMS/7X", -530075017)
                     + (var3.ladder ? S.d("5deUuclecmCrZpxbA7xhtXLS6P/TLh3GrsAyHDwCublnfsGWAaQtf1MIv0PU+xxq", 1068832081) : "")
               );
            }
         }
      }
   }

   private boolean followLadder(Minecraft var1, EntityPlayerSP var2) {
      if (var1.theWorld.getBlockState(this.placedCell).getBlock() != Blocks.ladder) {
         this.placedCell = null;
         return false;
      }

      Recovered_11.Fall var3 = this.simulate(var1, var2, true, 0);
      if (var3 == null) {
         return true;
      }

      for (int var4 = 0; var4 < var3.starts.size(); var4++) {
         if (feetCell(var3.starts.get(var4)).equals(this.placedCell)) {
            if (this.centerBlock.getBoolean()) {
               this.steerCell = this.placedCell;
               this.steerAt = var3.starts.get(var4);
               this.steerSide = this.placedSide;
            }

            return true;
         }
      }

      this.placedCell = null;
      return false;
   }

   @Override
   protected void onInput(MovementInput var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      BlockPos var3 = this.steerCell;
      AxisAlignedBB var4 = this.steerAt;
      EnumFacing var5 = this.steerSide;
      if (var2.thePlayer != null && !var2.thePlayer.onGround) {
         if (var3 != null && var4 != null && var5 != null) {
            double var6 = var3.getX() + 0.5 - (var4.minX + var4.maxX) / 2.0;
            double var8 = var3.getZ() + 0.5 - (var4.minZ + var4.maxZ) / 2.0;
            double var10 = -(var6 * var5.getFrontOffsetX() + var8 * var5.getFrontOffsetZ());
            double var12 = var5.getAxis() == Axis.X ? var8 : var6;
            if (this.steerLate
               ? !(Math.abs(var6) < 0.06000000000000002) || !(Math.abs(var8) < 0.06000000000000002)
               : !(var10 < 0.05) || !(var10 > -0.12) || !(Math.abs(var12) < 0.12)) {
               float var14 = var2.thePlayer.rotationYaw * (float) Math.PI / 180.0F;
               double var15 = MathHelper.sin(var14);
               double var17 = MathHelper.cos(var14);
               double var19 = -var6 * var15 + var8 * var17;
               double var21 = var6 * var17 + var8 * var15;
               double var23 = Math.max(Math.abs(var19), Math.abs(var21));
               var1.moveForward = Math.abs(var19) > var23 * 0.35 ? (float)Math.signum(var19) : 0.0F;
               var1.moveStrafe = Math.abs(var21) > var23 * 0.35 ? (float)Math.signum(var21) : 0.0F;
            } else {
               this.letGo(var1);
            }
         } else {
            this.letGo(var1);
         }
      }
   }

   private void letGo(MovementInput var1) {
      if (this.holdKeys) {
         var1.moveForward = 0.0F;
         var1.moveStrafe = 0.0F;
      }
   }

   private static boolean clearOfPlates(AxisAlignedBB var0, BlockPos var1) {
      return var0.minX >= var1.getX() + 0.125
         && var0.maxX <= var1.getX() + 1.0 - 0.125
         && var0.minZ >= var1.getZ() + 0.125
         && var0.maxZ <= var1.getZ() + 1.0 - 0.125;
   }

   private void trace(String var1) {
      if (CombatTrace.on() && var1 != null && !var1.equals(this.lastTraced)) {
         this.lastTraced = var1;
         CombatTrace.event(S.d("o8800fCeOl9j+oEvb6Q=", 1060166630) + var1);
      }
   }

   private void endFall(Minecraft var1) {
      if (this.falling) {
         this.trace(S.d("QbF/vWrbK2JZ6gOXiGRX8sNq", -2126899052));
      }

      this.falling = false;
      this.engaged = false;
      this.claimNext = false;
      this.holdKeys = false;
      this.placedCell = null;
      this.placedSide = null;
      this.lastAgainst = null;
      this.lastFace = null;
      this.fallBase = 0.0F;
      if (this.switchBack.getBoolean()) {
         this.restoreSlot(var1);
      } else {
         this.previousSlot = -1;
      }
   }

   private void noteTeleport(Minecraft var1, EntityPlayerSP var2) {
      if (this.lastWorld == var1.theWorld) {
         double var3 = var2.posX - this.lastX;
         double var5 = var2.posY - this.lastY;
         double var7 = var2.posZ - this.lastZ;
         if (var3 * var3 + var5 * var5 + var7 * var7 > 25.0) {
            this.fallBase = var2.fallDistance;
         }
      } else {
         this.fallBase = 0.0F;
      }

      this.lastWorld = var1.theWorld;
      this.lastX = var2.posX;
      this.lastY = var2.posY;
      this.lastZ = var2.posZ;
   }

   private void turnBack(Minecraft var1, EntityPlayerSP var2) {
      if (this.returning) {
         RotationManager var3 = RotationManager.get();
         float var4 = var3.getSentYaw();
         float var5 = var3.getSentPitch();
         float var6 = var2.rotationYaw - var4;
         float var7 = var2.rotationPitch - var5;
         if (!(Math.abs(var6) + Math.abs(var7) < 2.0F) && !var3.takenOver(this)) {
            float var8 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
            float var9 = Math.abs(var6) + Math.abs(var7);
            float var10 = var9 > var8 ? var8 / var9 : 1.0F;
            float var11 = var1.gameSettings.mouseSensitivity;
            float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
            float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
            if (var3.aim(this, 10, var12, var13, true)) {
               j.ensurePlaced();
            }
         } else {
            this.returning = false;
         }
      }
   }

   private Recovered_11.Fall simulate(Minecraft var1, EntityPlayerSP var2, boolean var3, int var4) {
      this.simWhy = S.d("L5+yxf7fX0tu7XZLQ3ZxtiDlKKK9itgUUV7NrlVk+1dqv5rGVN0elpBhFvScGyAwKPcwbveF9+JrIxfgdKw=", -1271633108);
      Recovered_11.Fall var5 = new Recovered_11.Fall();
      AxisAlignedBB var6 = var2.getEntityBoundingBox();
      double var7 = var2.motionX;
      double var9 = var2.motionY;
      double var11 = var2.motionZ;
      float var13 = Math.max(0.0F, var2.fallDistance - this.fallBase);
      float var14 = var2.moveStrafing;
      float var15 = var2.moveForward;
      float var16 = var2.isSprinting() ? 0.026F : 0.02F;
      float var17 = RotationManager.get().lastMoveYaw(var2.rotationYaw) * (float) Math.PI / 180.0F;
      float var18 = MathHelper.sin(var17);
      float var19 = MathHelper.cos(var17);

      for (int var20 = 0; var20 < 100; var20++) {
         var5.starts.add(var6);
         if (var20 > 0 && !var3 && atLadder(var1, var6)) {
            this.simWhy = S.d("bU7TV84FGnnn3y2ZChV6/popi0wizl9wlWeNyhot8XTdSm1Sw74nUdU7IRyVTvztImmtYDluP4ttZlGe1O0=", -799618993);
            return null;
         }

         float var21 = var14 * var14 + var15 * var15;
         if (var20 < var4 && var21 >= 1.0E-4F) {
            var21 = Math.max(1.0F, MathHelper.sqrt_float(var21));
            float var22 = var14 * var16 / var21;
            float var23 = var15 * var16 / var21;
            var7 += var22 * var19 - var23 * var18;
            var11 += var23 * var19 + var22 * var18;
         }

         AxisAlignedBB var35 = var6;
         List var36 = var1.theWorld.getCollidingBoundingBoxes(var2, var6.addCoord(var7, var9, var11));
         double var24 = var9;

         for (AxisAlignedBB var27 : var36) {
            var24 = var27.calculateYOffset(var6, var24);
         }

         var6 = var6.offset(0.0, var24, 0.0);
         double var37 = var7;

         for (AxisAlignedBB var29 : var36) {
            var37 = var29.calculateXOffset(var6, var37);
         }

         var6 = var6.offset(var37, 0.0, 0.0);
         double var38 = var11;

         for (AxisAlignedBB var31 : var36) {
            var38 = var31.calculateZOffset(var6, var38);
         }

         var6 = var6.offset(0.0, 0.0, var38);
         AxisAlignedBB var39 = new AxisAlignedBB(
               Math.min(var35.minX, var6.minX),
               Math.min(var35.minY, var6.minY),
               Math.min(var35.minZ, var6.minZ),
               Math.max(var35.maxX, var6.maxX),
               Math.max(var35.maxY, var6.maxY),
               Math.max(var35.maxZ, var6.maxZ)
            )
            .contract(0.001, 0.001, 0.001);
         if (var1.theWorld.isMaterialInBB(var39, Material.water) || var1.theWorld.isMaterialInBB(var39, Material.web)) {
            this.simWhy = S.d("WThRjwreITeRRNtRx+hejK5VZQQdcMIi8D4UmnTqV1hSxHv46gsiMrO1zLibTP4JpK9qi8zx6a5HqxGC+C4=", -623501573);
            return null;
         }

         if (var9 < 0.0 && var24 != var9) {
            Block var40 = var1.theWorld
               .getBlockState(
                  new BlockPos(
                     MathHelper.floor_double((var6.minX + var6.maxX) / 2.0),
                     MathHelper.floor_double(var6.minY - 0.2),
                     MathHelper.floor_double((var6.minZ + var6.maxZ) / 2.0)
                  )
               )
               .getBlock();
            if (var40 == Blocks.slime_block && !var2.isSneaking()) {
               this.simWhy = S.d("ebmekTd4Fx6tZcHf55Jt9njHTotGNlKQ3V5uC1HBYtb080EOuJSiTbxMuoJPTe6oVsw=", -1864959764);
               return null;
            }

            if (var40 == Blocks.hay_block) {
               var5.multiplier = 0.2F;
            }

            var5.distance = var13;
            var5.ground = var6.minY;
            return var5;
         }

         if (var24 < 0.0) {
            var13 -= (float)var24;
         }

         if (var6.minY < 0.0) {
            this.simWhy = S.d("YOFz5CEihO3WMSaM8yL7rw4F7iQsSNHQBNw+JJh8YOOt2PZKJzOrICY3TsU=", 749989509);
            return null;
         }

         if (var37 != var7) {
            var7 = 0.0;
         }

         if (var38 != var11) {
            var11 = 0.0;
         }

         var9 = (var9 - 0.08) * 0.98F;
         var7 *= 0.91F;
         var11 *= 0.91F;
      }

      return null;
   }

   private static boolean atLadder(Minecraft var0, AxisAlignedBB var1) {
      Block var2 = var0.theWorld.getBlockState(feetCell(var1)).getBlock();
      return var2 == Blocks.ladder || var2 == Blocks.vine;
   }

   private static BlockPos feetCell(AxisAlignedBB var0) {
      return new BlockPos(
         MathHelper.floor_double((var0.minX + var0.maxX) / 2.0), MathHelper.floor_double(var0.minY), MathHelper.floor_double((var0.minZ + var0.maxZ) / 2.0)
      );
   }

   private Recovered_11.Plan plan(Minecraft var1, EntityPlayerSP var2, int var3) {
      if (ladderSlot(var2) < 0) {
         this.planWhy = S.d("4uy6ZfHmIx4ksDdbzskzRdgtnWNO9UxW1AMezCDeJMVoW/LHBkuaV5XciqWrnjMQ", 1557249514);
         return null;
      }

      Recovered_11.Fall var4 = this.simulate(var1, var2, false, var3);
      if (var4 == null) {
         this.planWhy = this.simWhy;
         return null;
      }

      float[] var5 = FallDamage.of(var2, var4.distance, var4.multiplier);
      float var6 = var2.getHealth() + var2.getAbsorptionAmount();
      double var7 = Math.max(0, this.damageOver.getInt(2));
      if (!(var5[1] <= 0.0F) && (!(var5[1] <= var7) || !(var5[1] < var6))) {
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = var2.isPotionActive(Potion.jump) ? var2.getActivePotionEffect(Potion.jump).getAmplifier() + 1 : 0;
         boolean var15 = this.buildWall.getBoolean() && wallSlot(var2) >= 0;
         AxisAlignedBB var16 = var2.getEntityBoundingBox();
         Vec3 var17 = var2.getPositionEyes(1.0F);
         float var18 = var2.getEyeHeight();
         float var19 = RotationManager.get().getSentYaw();
         float var20 = RotationManager.get().getSentPitch();
         Recovered_11.Plan[] var21 = new Recovered_11.Plan[2];
         HashSet var22 = new HashSet();
         ArrayList var23 = new ArrayList();
         if (var2.motionY < 0.0) {
            var22.add(feetCell(var4.starts.get(0)));
            var23.add(0);
         }

         for (int var24 = 1; var24 < var4.starts.size(); var24++) {
            if (!(var4.starts.get(var24).minY >= var4.starts.get(var24 - 1).minY) && var22.add(feetCell(var4.starts.get(var24)))) {
               var23.add(var24);
            }
         }

         for (int var54 = var23.size() - 1; var54 >= 0; var54--) {
            int var25 = (Integer)var23.get(var54);
            AxisAlignedBB var26 = var4.starts.get(var25);
            BlockPos var27 = feetCell(var26);
            double var28 = var26.minY - var4.ground;
            if (!(var28 < 0.0) && open(var1, var27)) {
               float var30 = FallDamage.of(var2, (float)var28, var4.multiplier)[1];
               if (!(var30 >= var6)) {
                  boolean var31 = var30 <= var7;
                  if (!var31 && (var21[0] != null || var21[1] != null)) {
                     break;
                  }

                  double var32 = Math.max(
                     Math.abs((var26.minX + var26.maxX) / 2.0 - (var27.getX() + 0.5)), Math.abs((var26.minZ + var26.maxZ) / 2.0 - (var27.getZ() + 0.5))
                  );
                  double var34 = var28 <= 3.0 + var14 ? 0.0 : var30 * 4.0;
                  if (var31) {
                     var9++;
                  }

                  float var36 = var2.isSprinting() ? 0.026F : 0.02F;
                  Vec3 var37 = var25 >= 1 ? eyesAt(var4.starts.get(var25 - 1), var18) : null;
                  Vec3 var38 = eyesAt(var26, var18);
                  double var39 = var32 - 0.06500000000000002;
                  boolean var41 = var39 <= 0.0 || var25 >= 2 && this.centerBlock.getBoolean() && centerTicks(var39, var36) <= var25 - 1;

                  for (EnumFacing var45 : SIDES) {
                     BlockPos var46 = var27.offset(var45);
                     EnumFacing var47 = var45.getOpposite();
                     boolean var48 = var25 >= 1 && !ladderBlocked(var4, var25, var27, var45, var16, this.centerBlock.getBoolean(), var36);
                     if (!var48 && !var41) {
                        var10++;
                     } else {
                        Block var49 = var1.theWorld.getBlockState(var46).getBlock();
                        double var50 = var34 + var25 * 0.05 + var32 * 3.0;
                        if (var49.isNormalCube() && support(var1, var46)) {
                           Recovered_11.Plan var57 = null;
                           if (var48 && inReach(var37, var46, var47)) {
                              var57 = aimAt(var1, var17, var19, var20, var46, var47, true, var50);
                           } else if (var41 && inReach(var38, var46, var47)) {
                              var57 = aimAt(var1, var17, var19, var20, var46, var47, true, var50 + 3.0);
                              if (var57 != null) {
                                 var57.late = true;
                              }
                           }

                           if (var57 == null) {
                              var11++;
                           } else {
                              keep(var21, this.sticky(at(var57, var27, var26, var45, var25, var31, var30)), var31);
                           }
                        } else if (var15
                           && var25 >= 1
                           && open(var1, var46)
                           && !inTheWay(var4, var4.starts.size(), new AxisAlignedBB(var46, var46.add(1, 1, 1)))) {
                           boolean var52 = false;
                           boolean var53 = false;
                           if (var48 && var25 >= 2 && inReach(var37, var46, var47)) {
                              var52 = true;
                              var53 = this.wallFrom(
                                 var1,
                                 var21,
                                 eyesAt(var4.starts.get(var25 - 2), var18),
                                 var17,
                                 var19,
                                 var20,
                                 var46,
                                 var45,
                                 var50 + 30.0,
                                 false,
                                 var27,
                                 var26,
                                 var25,
                                 var31,
                                 var30
                              );
                           }

                           if (!var53 && var41 && inReach(var38, var46, var47)) {
                              var52 = true;
                              var53 = this.wallFrom(
                                 var1,
                                 var21,
                                 eyesAt(var4.starts.get(var25 - 1), var18),
                                 var17,
                                 var19,
                                 var20,
                                 var46,
                                 var45,
                                 var50 + 30.0 + 3.0,
                                 true,
                                 var27,
                                 var26,
                                 var25,
                                 var31,
                                 var30
                              );
                           }

                           if (!var53) {
                              if (var52) {
                                 var13++;
                              } else {
                                 var11++;
                              }
                           }
                        } else {
                           var12++;
                        }
                     }
                  }
               }
            }
         }

         Recovered_11.Plan var55 = var21[0];
         Recovered_11.Plan var56 = var21[1];
         if (var55 == null && var56 != null) {
            this.planWhy = S.d(
               "EZg3nHwp3Rq1vOxrmtvxmRSXI8KRMGVJ2prcJb5qGUO7KpN/Bcos7BiarkDz4F9QR3wXm53xsl7Ajivzlfn+dhBSg5XEtcqJcKNfH2xBnsiTXzBeuYeKF4EEAMhid39uvGnJWjWdHm3zvMV7/YulLAq+rldn2CBjJE6CvNSkZei9sbcv",
               -1121641178
            );
            return var56;
         } else {
            this.planWhy = var55 != null
               ? S.d("mMbVDHJ3iQeirG4+0o1BCrLZGPY=", -1884577574)
               : S.d("9+mgPvwDL5Y6i3/zLeIGAapzF8WJE8li+KDs/BlUyF8=", 2041333205)
                  + var9
                  + S.d("ecFuyELi79ORg89gCT8S8rfMgD74cBTbVYePHU8hrOIXLh7V+I3rH8omVxXQ7wfwE++xFV+/mGvt8M8iHP+9BQkPKos=", 1018848814)
                  + var10
                  + S.d("WgF4fk5b6uErrbipYBaz0IokcvSH97OAao38AtEd", 267155218)
                  + var11
                  + S.d("Hej/2ngLQeVvWXb3/HHO7iF8U+Z3+bhnMZcD78i6E+qM/ULa8qFxOgxG/q4dnNptPFI7vKloRsV4DgVP0sI8eLjn", 1109924336)
                  + var12
                  + S.d("uX0cozv+tBdrqPxMraxwiv0V8+wAdYgiUjwg/PVe1ZzAInAmKiIKdClmou6YVPj8tPPeSPRH18Y43mnLrmPaLtkQy/g6Z7Pg+BV+xJUA", -1516318525)
                  + var13
                  + S.d("9Pfq2cBclZu6QiHG1H0HQjKpy05uiV13TO/+fwnAx2nmMIKaYynezDCAl7vsR1SD", 393952587)
                  + String.format(Locale.ROOT, S.d("Hg2fB/9FcY8=", 915755288), var4.starts.get(var4.starts.size() - 1).minY - var4.ground)
                  + S.d(
                     "PQrttzrfToX9JmCAZYhBvc0IjLQX5nvC3Zrmbxty9tlC49MPQcxkqp9stoygm7Hy3Webp2vC0SWqOWXUMW29uwOrOs6m9EgoH5KneMJ9mWLeqTQ3fd2IbGbtLHX13hqfrwuOfaE0KRIH0884s7caIUwmsiZ3AYOQ5FE51ZiVImmhY6m/iAiWrBMD3CH2yP+yG0pNN9MkfiJAyXn5",
                     -188435631
                  )
                  + Math.round(var4.distance)
                  + S.d("f3Zih6+2Sw8FWrP/vcVzHdFx95dBYB0TUctUixC0", 333808014)
                  + String.format(Locale.ROOT, S.d("onTiSKWBCdQ=", -785516003), -var2.motionY)
                  + S.d("eMLmbHhRHGvlSvVx", -1916295550);
            return var55;
         }
      } else {
         this.planWhy = S.d("trIOEh0e1ee6m29tDKmEm+JN1DY=", 48320697)
            + Math.round(var4.distance)
            + S.d("RLCjp+gMWsF+dHL8PaYG/DoRollvCopG91rehH/AsGQ0PTmbwIJyzVZJayI=", -1824358011)
            + var5[1]
            + S.d("8JKtl7gsfFUWM9NXRifP9j/E5diKeWAlvkEy6rEpFtqBwr+SXC0iZ0ukCqL6uxV0xZQ=", -100918123);
         return null;
      }
   }

   private boolean harmful(EntityPlayerSP var1, Recovered_11.Fall var2) {
      float var3 = FallDamage.of(var1, var2.distance, var2.multiplier)[1];
      float var4 = var1.getHealth() + var1.getAbsorptionAmount();
      return var3 > 0.0F && (var3 > Math.max(0, this.damageOver.getInt(2)) || var3 >= var4);
   }

   private static Vec3 eyesAt(AxisAlignedBB var0, float var1) {
      return new Vec3((var0.minX + var0.maxX) / 2.0, var0.minY + var1, (var0.minZ + var0.maxZ) / 2.0);
   }

   private static boolean inReach(Vec3 var0, BlockPos var1, EnumFacing var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).squareDistanceTo(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean ladderBlocked(Recovered_11.Fall var0, int var1, BlockPos var2, EnumFacing var3, AxisAlignedBB var4, boolean var5, float var6) {
      double var7 = var2.getX();
      double var9 = var2.getZ();
      double var11 = var7 + 1.0;
      double var13 = var9 + 1.0;
      switch (var3) {
         case NORTH:
            var13 = var9 + 0.125;
            break;
         case SOUTH:
            var9 = var13 - 0.125;
            break;
         case WEST:
            var11 = var7 + 0.125;
            break;
         default:
            var7 = var11 - 0.125;
      }

      AxisAlignedBB var15 = new AxisAlignedBB(var7, var2.getY(), var9, var11, var2.getY() + 1.0, var13);
      if (!var4.intersectsWith(var15) && !inTheWay(var0, var1, var15)) {
         AxisAlignedBB var16 = var0.starts.get(var1);
         AxisAlignedBB var17 = var0.starts.get(var1 - 1);
         AxisAlignedBB var18 = var17.addCoord(0.0, var16.minY - var17.minY, 0.0);
         if (!var16.intersectsWith(var15) && !var18.intersectsWith(var15)) {
            return false;
         }

         if (!var5) {
            return true;
         }

         double var19 = Math.max(intoPlate(var16, var15, var3), intoPlate(var18, var15, var3)) + 0.02;
         return centerTicks(var19, var6) > var1 - 2;
      } else {
         return true;
      }
   }

   private static double intoPlate(AxisAlignedBB var0, AxisAlignedBB var1, EnumFacing var2) {
      switch (var2) {
         case NORTH:
            return var1.maxZ - var0.minZ;
         case SOUTH:
            return var0.maxZ - var1.minZ;
         case WEST:
            return var1.maxX - var0.minX;
         default:
            return var0.maxX - var1.minX;
      }
   }

   private static boolean inTheWay(Recovered_11.Fall var0, int var1, AxisAlignedBB var2) {
      for (int var3 = 0; var3 < var1 && var3 < var0.starts.size(); var3++) {
         if (var0.starts.get(var3).intersectsWith(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Recovered_11.Plan aimAt(Minecraft var0, Vec3 var1, float var2, float var3, BlockPos var4, EnumFacing var5, boolean var6, double var7) {
      Recovered_11.Plan var9 = null;

      for (double var13 : POINTS) {
         for (double var18 : POINTS) {
            Vec3 var20 = facePoint(var4, var5, var13, var18);
            double var21 = var20.xCoord - var1.xCoord;
            double var23 = var20.yCoord - var1.yCoord;
            double var25 = var20.zCoord - var1.zCoord;
            double var27 = Math.sqrt(var21 * var21 + var25 * var25);
            float var29 = var27 < 1.0E-4 ? var2 : var2 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var2);
            float var30 = MathHelper.clamp_float((float)(-Math.toDegrees(Math.atan2(var23, var27))), -90.0F, 90.0F);
            boolean var31 = var21 * var21 + var23 * var23 + var25 * var25 <= 20.25;
            boolean var32 = var31 && hits(trace(var0, var1, var29, var30), var4, var5);
            if (!var31 || var32) {
               double var33 = Math.abs(MathHelper.wrapAngleTo180_float(var29 - var2)) + Math.abs(var30 - var3);
               double var35 = var7 + var33 * 0.02 + (var32 ? 0.0 : 5.0);
               if (var9 == null || var35 < var9.cost) {
                  var9 = new Recovered_11.Plan();
                  var9.against = var4;
                  var9.face = var5;
                  var9.ladder = var6;
                  var9.yaw = var29;
                  var9.pitch = var30;
                  var9.reachable = var32;
                  var9.cost = var35;
               }
            }
         }
      }

      return var9;
   }

   private static void keep(Recovered_11.Plan[] var0, Recovered_11.Plan var1, boolean var2) {
      int var3 = var2 ? 0 : 1;
      var0[var3] = better(var0[var3], var1);
   }

   private boolean wallFrom(
      Minecraft var1,
      Recovered_11.Plan[] var2,
      Vec3 var3,
      Vec3 var4,
      float var5,
      float var6,
      BlockPos var7,
      EnumFacing var8,
      double var9,
      boolean var11,
      BlockPos var12,
      AxisAlignedBB var13,
      int var14,
      boolean var15,
      float var16
   ) {
      boolean var17 = false;

      for (EnumFacing var21 : new EnumFacing[]{EnumFacing.DOWN, var8.rotateY(), var8.rotateYCCW(), var8}) {
         BlockPos var22 = var7.offset(var21);
         if (support(var1, var22) && inReach(var3, var22, var21.getOpposite())) {
            Recovered_11.Plan var23 = aimAt(var1, var4, var5, var6, var22, var21.getOpposite(), false, var9);
            if (var23 != null) {
               var23.late = var11;
               keep(var2, this.sticky(at(var23, var12, var13, var8, var14, var15, var16)), var15);
               var17 = true;
            }
         }
      }

      return var17;
   }

   private static Recovered_11.Plan at(Recovered_11.Plan var0, BlockPos var1, AxisAlignedBB var2, EnumFacing var3, int var4, boolean var5, float var6) {
      if (var0 != null) {
         var0.cell = var1;
         var0.at = var2;
         var0.side = var3;
         var0.k = var4;
         var0.low = var5;
         var0.after = var6;
      }

      return var0;
   }

   private Recovered_11.Plan sticky(Recovered_11.Plan var1) {
      if (var1 != null && this.lastAgainst != null && var1.against.equals(this.lastAgainst) && var1.face == this.lastFace) {
         var1.cost -= 2.0;
      }

      return var1;
   }

   private static Recovered_11.Plan better(Recovered_11.Plan var0, Recovered_11.Plan var1) {
      if (var1 == null) {
         return var0;
      } else {
         return var0 != null && !(var1.cost < var0.cost) ? var0 : var1;
      }
   }

   private static int ladderTick(Recovered_11.Plan var0) {
      return var0.late ? var0.k : var0.k - 1;
   }

   private int leadTicks(EntityPlayerSP var1, Recovered_11.Plan var2) {
      RotationManager var3 = RotationManager.get();
      float var4 = Math.max(1, this.turnSpeed.getInt(180)) * 0.85F;
      float var5 = Math.abs(MathHelper.wrapAngleTo180_float(var2.yaw - var3.getSentYaw())) + Math.abs(var2.pitch - var3.getSentPitch());
      int var6 = (int)Math.ceil(var5 / var4);
      if (!var2.ladder) {
         var6 += 1 + (int)Math.ceil(90.0F / var4);
      }

      if (this.centerBlock.getBoolean() && var2.at != null && var2.cell != null) {
         double var7 = Math.max(
               Math.abs((var2.at.minX + var2.at.maxX) / 2.0 - (var2.cell.getX() + 0.5)),
               Math.abs((var2.at.minZ + var2.at.maxZ) / 2.0 - (var2.cell.getZ() + 0.5))
            )
            - (var2.late ? 0.06500000000000002 : 0.075);
         if (var7 > 0.0) {
            var6 = Math.max(var6, centerTicks(var7, var1.isSprinting() ? 0.026F : 0.02F));
         }
      }

      return var6 + 2;
   }

   private static int centerTicks(double var0, float var2) {
      double var3 = var2 * 0.7;
      double var5 = 0.0;
      double var7 = 0.0;

      for (int var9 = 1; var9 <= 40; var9++) {
         var5 += var3;
         var7 += var5;
         var5 *= 0.91;
         if (var7 >= var0) {
            return var9;
         }
      }

      return 40;
   }

   private float[] step(Minecraft var1, float var2, float var3, float var4, float var5) {
      float var6 = MathHelper.wrapAngleTo180_float(var2 - var4);
      float var7 = var3 - var5;
      float var8 = Math.abs(var6) + Math.abs(var7);
      float var9 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
      float var10 = var8 > var9 && var8 > 0.0F ? var9 / var8 : 1.0F;
      float var11 = var1.gameSettings.mouseSensitivity;
      float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
      float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
      return new float[]{var12, var13};
   }

   private static boolean open(Minecraft var0, BlockPos var1) {
      Block var2 = var0.theWorld.getBlockState(var1).getBlock();
      return !(var2 instanceof BlockLiquid) && (var2.getMaterial() == Material.air || var2.isReplaceable(var0.theWorld, var1));
   }

   private static boolean support(Minecraft var0, BlockPos var1) {
      Block var2 = var0.theWorld.getBlockState(var1).getBlock();
      return var2.getMaterial() != Material.air && !var2.isReplaceable(var0.theWorld, var1) && !(var2 instanceof BlockLiquid) && !interactive(var2);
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

   private static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.typeOfHit == MovingObjectType.BLOCK && var1.equals(var0.getBlockPos()) && var0.sideHit == var2;
   }

   private boolean equip(Minecraft var1, EntityPlayerSP var2, boolean var3) {
      int var4 = var3 ? ladderSlot(var2) : wallSlot(var2);
      if (var4 < 0) {
         return false;
      }

      if (var2.inventory.currentItem != var4) {
         if (this.previousSlot == -1) {
            this.previousSlot = var2.inventory.currentItem;
         }

         var2.inventory.currentItem = var4;
         GameAccess.syncHeldItem(var1.playerController);
      }

      ItemStack var5 = var2.getHeldItem();
      return var3 ? isLadder(var5) : wallBlock(var5);
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0 && this.previousSlot <= 8 && var1.thePlayer != null && var1.thePlayer.inventory.currentItem != this.previousSlot) {
         var1.thePlayer.inventory.currentItem = this.previousSlot;
         GameAccess.syncHeldItem(var1.playerController);
      }

      this.previousSlot = -1;
   }

   private static int ladderSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isLadder(var0.inventory.mainInventory[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static int wallSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (wallBlock(var3) && (var1 < 0 || var3.stackSize > var0.inventory.mainInventory[var1].stackSize)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(ItemStack var0) {
      return var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock && ((ItemBlock)var0.getItem()).getBlock() == Blocks.ladder;
   }

   private static boolean wallBlock(ItemStack var0) {
      if (var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.getItem()).getBlock();
         return var1.isNormalCube() && !(var1 instanceof BlockTNT) && !(var1 instanceof BlockFalling) && !interactive(var1);
      } else {
         return false;
      }
   }

   private static final class Fall {
      final List<AxisAlignedBB> starts = new ArrayList<>();
      float distance;
      double ground;
      float multiplier = 1.0F;

      private Fall() {
      }
   }

   private static final class Plan {
      BlockPos against;
      EnumFacing face;
      boolean ladder;
      float yaw;
      float pitch;
      boolean reachable;
      boolean late;
      boolean low;
      float after;
      double cost;
      BlockPos cell;
      AxisAlignedBB at;
      EnumFacing side;
      int k;

      private Plan() {
      }
   }
}
