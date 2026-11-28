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

public final class Recovered_1o extends Mod {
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

   public Recovered_1o(Configuration var1) {
      super(
         var1,
         S.d("JAG6Ms3M+e9YErfGwitbCcPEB6P8Ug==", -1878523795),
         S.d("CXIyOc/emeWfqGmq", -2124828955),
         S.d("CKzjPleVwmpTwMb+Xg11pCJ9Wr4XxHi4wf3Ldo63jtrY+aW4cTU05sJlckmzjJQWE/9i9Ip/fqeNilZpj3Cj6pXTf2C+TUnHkbZUuGQ5COnWoBB7g5uO3ItQHfttbeM3", -2028168548)
      );
      this.damageOver = this.num(
         S.d("7V1+ZIzOuFE=", -281441636),
         S.d("9wo2x+M5VZoEhk3Yp0OIwKqXS82Ttg==", 2000596364),
         2,
         0,
         20,
         S.d("TWei/YE3", -47705507),
         S.d(
            "SaisA7JeAIgtQwVWTy7WCFSHend1pQ0HbJjlfKw5sQlutMaasTZKpdz56RzhkP1bE8o3UHLn+D/5Qi+gXtTnrivT9QOQeFbB++XX329m1CAIIC4Xe1beE1a1aBNGl+3fkcWVocM9QuitbO07a/FVJu4TahTHBJ/FBzxUG6u6jEThFYOw/9TI37mrAulWQYqPU5ag8hG0Ad0jMCpPGaxD08ZnYahLbQ/VWSrEOPyqsNcP+WV+U8ASlee34TQlIzqhVr0BnWyeL4cLXS5bfIDbR5tlYzcVIvon/KCW0MnaucBSWIV35UNEnXL9",
            -1420228339
         )
      );
      var1.getCategory(this.cat).remove(S.d("n98Xepe9CYAPIolT2mO0RA==", -2053078335));
      this.onlyHolding = this.bool(
         S.d("3TC2RNLZodc=", -879036940),
         S.d("TR4a8HoYfDTPMiFaOIBdHMdoWoAZhnTI9C3j9FIlkb7lD18Qcos=", -222301914),
         false,
         S.d(
            "cG4eJtUaQlDECZbQmmS7aPU32hR7UQQO3RIKazvoNddYcDy4LQAMHs6w6oJkIFrDWsD01E2Ldv0ScePGYEOy14x6DlRkNr7x8+sghrqUCJEy0UhbE9MAXtDTUO0Beb3pEv4=", -1205002414
         )
      );
      this.onlyRightClick = this.bool(
         S.d("BqOcRib6N40=", -953649047),
         S.d("b0sxWw2XnDe8gWN7ObjcTD6gsJ5iZ+Xsgbg9N6uHXMUZ36RDFBj5NXrzS2SvLwIv", 240991453),
         false,
         S.d(
            "vKLyYpal4lzoqAN4STw4jqIEWDOJ1zDdQE1J0XJoyB9MlFFmnUrFn06VMPijQzsLkZqyeF9SF+VVZgOLPqpmqNKsVqlXQG2Olrc/qZ8exrQfpEZx5x3tzVk9d+kIdAvuv70O8XxWEsRRXnO1VAGHBcqspN/0IkoZR93hVb1xgTOUxQ==",
            -73801502
         )
      );
      this.buildWall = this.bool(
         S.d("hrcBGAeL1eqx3jwX5o8=", -982829121),
         S.d("O7ckhMaPaH/MsZaTikNbBTxlP+wjJ4hh", 1873447351),
         true,
         S.d(
            "8hEELt42O4vbTqk6g4AAn86dyf0+wbKl9yFnJHo/KuCrl4QUmKppyuXVpDP2foSAqXHfRInglw0tgbyFaVICvDRAbSpauw2m5Bg4JOHDuGo3r4P8TpyM/wEukjGrFecaGPHcSZIW1q9Zvc6amQhasRFt4zUZ+nhynazUUC04nFySQw9G9kG/MN1FxpJBAgh6xhCuNewiszf811BsEwzOFcwpfiE=",
            -474395858
         )
      );
      this.turnSpeed = this.num(
         S.d("cf+xwshv0Of1nZX+OsI=", 371727546),
         S.d("udAOJhx+luwAv2nyAMMXU4yV+Fw=", -775207823),
         180,
         30,
         180,
         S.d("tZo=", 1662266219),
         S.d("iN/hy3phGEz2630oIHnmU3BpOIvYO9onNhE5G/XWZHDYo7kwnzUv1GAfSHn9CZgMQLv5JcUYTJZarhXBx+zWaNCt", -1126952381)
      );
      this.switchBack = this.bool(
         S.d("isxI9K+u6YDF34Di68I=", -2003924262),
         S.d("vkthaDj05gC3+cf9PlOiVdxJaHEVtg==", 1058757044),
         true,
         S.d("mARwDeGZ8oL3HnaGUil3cuHvBZWB7BzRDAzfZBYq+aJBrRqEXBVcFfn5dp2etg69lSiF7oT4Nf2QCxpOuDwrruE+mgxIOQnMx/ncYSOhJRA=", 1989668215)
      );
      this.centerBlock = this.bool(
         S.d("rvsENghZD8uryf63Bh8=", -493594895),
         S.d("YtznUeZp7Ga4JWwm0Cp5nIyT/pJLOqlHQUs9SrIn", 349250846),
         true,
         S.d(
            "5wm5UdHNOvYsoP3b//zvFcFfw5+gmorIacV478gsFwsts29TS8iFEbmNq3UQU8fkdZVvxjoFd+pRXZKmZXVyEbo2FN9qLDWd5R88gGcp3NFYrXrjNauQA/V6oxedBaOGEV/4UBOLcR0J/A7OCGsRDUtmGtcaljVnEPdN6VIyabcTTU858t3rSdOnj3NprlHkjW9K1mTVXTYVHW293gYYwk68UlQ0XuUrrxq3peiN7yLJRV5FGBi1Ngt3yQa+tLji",
            1510210212
         )
      );
      Claims.register(
         this,
         93,
         new Claims.Holder() {
            @Override
            public boolean holds(Claims.Resource var1) {
               return var1 == Claims.Resource.CLICKS
                  ? Recovered_1o.this.working || Recovered_1o.this.claimNext || Recovered_1o.this.returning
                  : (Recovered_1o.this.working || Recovered_1o.this.claimNext) && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.SLOT);
            }
         }
      );
   }

   @Override
   protected void onDisable() {
      this.endFall(Minecraft.func_71410_x());
      this.working = false;
      this.returning = false;
   }

   @Override
   protected boolean onUseClick(Minecraft var1) {
      this.userClickTick = var1.field_71439_g.field_70173_aa;
      return false;
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
      this.userClickTick = var1.field_71439_g.field_70173_aa;
      return false;
   }

   private static boolean holdingUse(Minecraft var0) {
      return var0.field_71415_G && (var0.field_71474_y.field_74313_G.func_151470_d() || Mouse.isButtonDown(1));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && var2.field_71441_e != null) {
         this.working = false;
         this.holdKeys = false;
         this.steerCell = null;
         this.steerAt = null;
         this.steerSide = null;
         this.steerLate = false;
         if (!this.on()) {
            this.claimNext = false;
         } else {
            EntityPlayerSP var3 = var2.field_71439_g;
            this.noteTeleport(var2, var3);
            if (!var3.field_70122_E && !var3.func_70617_f_() && !var3.func_70090_H() && !var3.func_180799_ab()) {
               if (!this.falling) {
                  this.falling = true;
                  this.startedHolding = isLadder(var3.func_70694_bm());
               }

               if (var2.field_71462_r == null
                  && !var3.field_71075_bZ.field_75101_c
                  && var3.field_70154_o == null
                  && !Mods.on(Recovered_7.class)
                  && (!this.onlyHolding.getBoolean() || this.startedHolding)
                  && (!this.onlyRightClick.getBoolean() || holdingUse(var2))) {
                  if (this.placedCell == null && var3.field_70143_R - this.fallBase < 3.0F) {
                     this.claimNext = false;
                     this.turnBack(var2, var3);
                  } else if (this.placedCell != null && this.followLadder(var2, var3)) {
                     this.holdKeys = true;
                     this.turnBack(var2, var3);
                  } else {
                     boolean var4 = this.engaged || this.claimNext;
                     this.holdKeys = this.engaged;
                     if (!var4) {
                        Recovered_1o.Fall var5 = this.simulate(var2, var3, false, Integer.MAX_VALUE);
                        if (var5 == null || !this.harmful(var3, var5)) {
                           this.trace(
                              var5 == null
                                 ? S.d("NIap6yRmvHa6f4wyAi3sjHRvMNyzgNf9qfxl7SHgdIk=", 2068673747) + this.simWhy
                                 : S.d(
                                    "q5x8sa6WXA3xTWbv75QZOG9iJJCjBiH/K0N+LdK1Hc21clnZ2gFi1PqqAXrF/QmQ9pxfQq7DVsHo01DDcrMu+PpYpZF+KkfUa3sN+JNYl/DW1Porik4=",
                                    -576419642
                                 )
                           );
                           this.claimNext = false;
                           this.turnBack(var2, var3);
                           return;
                        }
                     }

                     Recovered_1o.Plan var8 = this.plan(var2, var3, 0);
                     if (var8 == null) {
                        this.trace(this.planWhy);
                        this.claimNext = false;
                        this.turnBack(var2, var3);
                     } else {
                        if (!this.engaged && !this.claimNext && ladderTick(var8) > this.leadTicks(var3, var8)) {
                           if (ladderTick(var8) > this.leadTicks(var3, var8) + 1) {
                              this.trace(
                                 this.planWhy
                                    + S.d("l492pvw3jepHk34kidNYCtlmvFqySeogF1Alr0rQGrgo33XeuUweUd3XtiusBbh+VjAdmDmBeCTMcw==", 1404287245)
                                    + var8.k
                                    + S.d("wuyKz/Oo3qY9uxMZYcZNjnEE6OAW5qUpVh1gdF0GZID/4ESfxUh2LLz/uyrFqw==", -1632498666)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           String var6 = this.planWhy;
                           Recovered_1o.Plan var7 = var3.field_70701_bs == 0.0F && var3.field_70702_br == 0.0F ? var8 : this.plan(var2, var3, 1);
                           this.planWhy = var6;
                           if (var7 != null && (var7.low || !var8.low && var7.after <= var8.after) && ladderTick(var7) - 1 >= this.leadTicks(var3, var7)) {
                              this.trace(
                                 this.planWhy
                                    + S.d("j2nFCWVG9eGpRUzsCn3HS4iwgK7pZHebXnee/M3VEgA7u05I1w1WlwyvwpjT5nR50idvWTBExCXF9Q==", -856244595)
                                    + var8.k
                                    + S.d("tCTkPR2IN1l5bSy/njclckyRQK0uV/y8Ky3wPbUtlZJ8NkPMpuIF/M7FVSdMfw==", -1457239659)
                                    + this.leadTicks(var3, var8)
                              );
                              this.turnBack(var2, var3);
                              return;
                           }

                           this.trace(
                              S.d(
                                    "UTY7l/Ue7yde3O5Q6h7mX3hz4rLuvA9zt0Co/1VPU4S3hCgwQnfTpShnr3Dn5pX9pG6zrRyUe3JewyRfzcl5luidzkVqRvRAYzv/t8XB+nhhaF3pAAy6J4t2+iCsUrojLi9xF8fzJjqZSAqFyMpmcaPbYZWvxvMj",
                                    801190661
                                 )
                                 + (
                                    var7 == null
                                       ? S.d("sDpEAnvpzV67q5892t3Lemhy", 343052728)
                                       : S.d("iKe77IPCdKvwIDvfCMTDBvyl4SJyG74oMx3ww0LIDzHE96Du", -730988509)
                                          + var7.k
                                          + S.d("nbJcoHqKqQmFmUSA6vOMtAYzREKJB3MdSsQJy1miesot0TpLtI2tYhBV/rFfzA==", -1737725647)
                                          + this.leadTicks(var3, var7)
                                 )
                                 + S.d("+8o=", -559945544)
                           );
                        }

                        this.trace(
                           this.planWhy
                              + S.d("INVBmTVMkZ7FNun/t06buV/sbwdYfg==", 1818925430)
                              + (var8.ladder ? S.d("5ngBBzK12Y5OFh2V", 295745812) : S.d("DnVFIslFndB+5l790sjmOjwl1jA=", -1255122569))
                              + (
                                 var8.late
                                    ? S.d(
                                       "GVihZYFCvB6GsgiUzabPboj5oS1M7IscuRz2/32PWtidv0K7misHApUOsFd4mg77SXm1jPRYHb3NQW/45ZnKvvfY82KECSXZgVGmYy3fDXxxOkqZ4xDrpBblgugwZjPmEhXwumwcK34=",
                                       1866176214
                                    )
                                    : ""
                              )
                              + S.d("dFItG8pW/64=", 1029175583)
                              + var8.cell
                              + S.d("20/brCtZc5c=", -1036924492)
                              + var8.k
                              + S.d("iSO8MlT7rhIMAAsH", 913596049)
                              + (
                                 var8.reachable
                                    ? ""
                                    : S.d("FACxOTGTF1li7UE9eunh1QhHGQf3XtHlY5/llWTy1NqY8fsU6Jj4laU1Ck82Yb6Vj5SZ2Ylo7R094Rn8pDaYAZAt8cg=", 379913739)
                              )
                        );
                        RotationManager var9 = RotationManager.get();
                        if (!this.engaged && !this.claimNext && (this.userClickTick == var3.field_70173_aa || var9.isActive() && !var9.isOwner(this))) {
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
                              t.ensurePlaced();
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

   private void click(Minecraft var1, EntityPlayerSP var2, Recovered_1o.Plan var3, float[] var4) {
      if (var3.reachable) {
         MovingObjectPosition var5 = trace(var1, var2.func_174824_e(1.0F), var4[0], var4[1]);
         if (!hits(var5, var3.against, var3.face)) {
            this.trace(S.d("bV8dRAsNeAFmnss+YE5cK7DTeHq09gT3+qfQZzXG8p/y3D+6I+H0zU4IKc5h7lH0PdFhxei4BtalG5ES40Btgl1ICFfYLkxEH+mvqFFlAUusSI1e", 1441645128));
         } else {
            BlockPos var6 = var3.against.func_177972_a(var3.face);
            AxisAlignedBB var7 = var2.func_174813_aQ();
            if (!var7.func_72326_a(new AxisAlignedBB(var6, var6.func_177982_a(1, 1, 1))) || var3.ladder && clearOfPlates(var7, var6)) {
               if (var2.func_71039_bw()) {
                  var1.field_71442_b.func_78766_c(var2);
               } else if (GameAccess.hittingBlock(var1.field_71442_b)) {
                  var1.field_71442_b.func_78767_c();
               } else if (this.equip(var1, var2, var3.ladder)) {
                  t.notePlacementLook(var4[0], var4[1]);
                  boolean var8 = var1.field_71442_b.func_178890_a(var2, var1.field_71441_e, var2.func_70694_bm(), var3.against, var3.face, var5.field_72307_f);
                  this.trace(
                     (var3.ladder ? S.d("3u0bWWMgsPjCY1ZB", 252873516) : S.d("pTCX05xO9Ik=", 1797886064))
                        + (
                           var8
                              ? S.d("cde/NxyXnaazbhfgEQGzRXwRiINAGw==", -1231493839)
                              : S.d("9WCcHqIUuVBvfCuUi+t8rJvHPVr/ioGRX9tggU8hRQ0omgchxS8ZQkAo/ac=", 1785232060)
                        )
                        + var6
                  );
                  if (var8) {
                     var2.func_71038_i();
                     PlaceWatch.placed(S.d("6oQ58uGivcXxLWFusPYnub2gzwNN7g==", -882125140), var6);
                     if (var3.ladder && var1.field_71441_e.func_180495_p(var6).func_177230_c() == Blocks.field_150468_ap) {
                        this.placedCell = var6;
                        this.placedSide = var3.side;
                     }
                  }
               }
            } else {
               this.trace(
                  S.d("UljQhEaW62z60Kg6cY44oeOWrRWgZHcNv8cRpgJj/KndLTsB2cV0Oo4yilCv78mVZP/NC+DjURanaWB7NjFW1QcU", -1859804352)
                     + (var3.ladder ? S.d("Sg1s9lqUckVvZRc1kl25zdW3ODuxGQwg/QG0AYWxVPMKr3p+jYYa2mjbDyH/hu1S", -1434452103) : "")
               );
            }
         }
      }
   }

   private boolean followLadder(Minecraft var1, EntityPlayerSP var2) {
      if (var1.field_71441_e.func_180495_p(this.placedCell).func_177230_c() != Blocks.field_150468_ap) {
         this.placedCell = null;
         return false;
      }

      Recovered_1o.Fall var3 = this.simulate(var1, var2, true, 0);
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
      Minecraft var2 = Minecraft.func_71410_x();
      BlockPos var3 = this.steerCell;
      AxisAlignedBB var4 = this.steerAt;
      EnumFacing var5 = this.steerSide;
      if (var2.field_71439_g != null && !var2.field_71439_g.field_70122_E) {
         if (var3 != null && var4 != null && var5 != null) {
            double var6 = var3.func_177958_n() + 0.5 - (var4.field_72340_a + var4.field_72336_d) / 2.0;
            double var8 = var3.func_177952_p() + 0.5 - (var4.field_72339_c + var4.field_72334_f) / 2.0;
            double var10 = -(var6 * var5.func_82601_c() + var8 * var5.func_82599_e());
            double var12 = var5.func_176740_k() == Axis.X ? var8 : var6;
            if (this.steerLate
               ? !(Math.abs(var6) < 0.06000000000000002) || !(Math.abs(var8) < 0.06000000000000002)
               : !(var10 < 0.05) || !(var10 > -0.12) || !(Math.abs(var12) < 0.12)) {
               float var14 = var2.field_71439_g.field_70177_z * (float) Math.PI / 180.0F;
               double var15 = MathHelper.func_76126_a(var14);
               double var17 = MathHelper.func_76134_b(var14);
               double var19 = -var6 * var15 + var8 * var17;
               double var21 = var6 * var17 + var8 * var15;
               double var23 = Math.max(Math.abs(var19), Math.abs(var21));
               var1.field_78900_b = Math.abs(var19) > var23 * 0.35 ? (float)Math.signum(var19) : 0.0F;
               var1.field_78902_a = Math.abs(var21) > var23 * 0.35 ? (float)Math.signum(var21) : 0.0F;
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
         var1.field_78900_b = 0.0F;
         var1.field_78902_a = 0.0F;
      }
   }

   private static boolean clearOfPlates(AxisAlignedBB var0, BlockPos var1) {
      return var0.field_72340_a >= var1.func_177958_n() + 0.125
         && var0.field_72336_d <= var1.func_177958_n() + 1.0 - 0.125
         && var0.field_72339_c >= var1.func_177952_p() + 0.125
         && var0.field_72334_f <= var1.func_177952_p() + 1.0 - 0.125;
   }

   private void trace(String var1) {
      if (CombatTrace.on() && var1 != null && !var1.equals(this.lastTraced)) {
         this.lastTraced = var1;
         CombatTrace.event(S.d("OSzfmhNxkV0DQDvX/Mk=", 2116883812) + var1);
      }
   }

   private void endFall(Minecraft var1) {
      if (this.falling) {
         this.trace(S.d("G/D2waCLZTMdfI3g+cmHGBD/", -307037228));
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
      if (this.lastWorld == var1.field_71441_e) {
         double var3 = var2.field_70165_t - this.lastX;
         double var5 = var2.field_70163_u - this.lastY;
         double var7 = var2.field_70161_v - this.lastZ;
         if (var3 * var3 + var5 * var5 + var7 * var7 > 25.0) {
            this.fallBase = var2.field_70143_R;
         }
      } else {
         this.fallBase = 0.0F;
      }

      this.lastWorld = var1.field_71441_e;
      this.lastX = var2.field_70165_t;
      this.lastY = var2.field_70163_u;
      this.lastZ = var2.field_70161_v;
   }

   private void turnBack(Minecraft var1, EntityPlayerSP var2) {
      if (this.returning) {
         RotationManager var3 = RotationManager.get();
         float var4 = var3.getSentYaw();
         float var5 = var3.getSentPitch();
         float var6 = var2.field_70177_z - var4;
         float var7 = var2.field_70125_A - var5;
         if (!(Math.abs(var6) + Math.abs(var7) < 2.0F) && !var3.takenOver(this)) {
            float var8 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
            float var9 = Math.abs(var6) + Math.abs(var7);
            float var10 = var9 > var8 ? var8 / var9 : 1.0F;
            float var11 = var1.field_71474_y.field_74341_c;
            float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
            float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
            if (var3.aim(this, 10, var12, var13, true)) {
               t.ensurePlaced();
            }
         } else {
            this.returning = false;
         }
      }
   }

   private Recovered_1o.Fall simulate(Minecraft var1, EntityPlayerSP var2, boolean var3, int var4) {
      this.simWhy = S.d("0Ns9wwYitBGFKJM/DprV2GkyzUzKcsjqSCT6WUqfLzpv7vClcF31HEJ3EeuBcbO2WohvFKgdjU1b7Lw+KGA=", -716749952);
      Recovered_1o.Fall var5 = new Recovered_1o.Fall();
      AxisAlignedBB var6 = var2.func_174813_aQ();
      double var7 = var2.field_70159_w;
      double var9 = var2.field_70181_x;
      double var11 = var2.field_70179_y;
      float var13 = Math.max(0.0F, var2.field_70143_R - this.fallBase);
      float var14 = var2.field_70702_br;
      float var15 = var2.field_70701_bs;
      float var16 = var2.func_70051_ag() ? 0.026F : 0.02F;
      float var17 = RotationManager.get().lastMoveYaw(var2.field_70177_z) * (float) Math.PI / 180.0F;
      float var18 = MathHelper.func_76126_a(var17);
      float var19 = MathHelper.func_76134_b(var17);

      for (int var20 = 0; var20 < 100; var20++) {
         var5.starts.add(var6);
         if (var20 > 0 && !var3 && atLadder(var1, var6)) {
            this.simWhy = S.d("yck0YuTx24XuhPwdR2f+nyeVicXfxw+K/0j7zIsOYE+pKs/cMQAXnD6AJXdg0ocdv4Ow1m0Y9bE8/zoh438=", -646002860);
            return null;
         }

         float var21 = var14 * var14 + var15 * var15;
         if (var20 < var4 && var21 >= 1.0E-4F) {
            var21 = Math.max(1.0F, MathHelper.func_76129_c(var21));
            float var22 = var14 * var16 / var21;
            float var23 = var15 * var16 / var21;
            var7 += var22 * var19 - var23 * var18;
            var11 += var23 * var19 + var22 * var18;
         }

         AxisAlignedBB var35 = var6;
         List var36 = var1.field_71441_e.func_72945_a(var2, var6.func_72321_a(var7, var9, var11));
         double var24 = var9;

         for (AxisAlignedBB var27 : var36) {
            var24 = var27.func_72323_b(var6, var24);
         }

         var6 = var6.func_72317_d(0.0, var24, 0.0);
         double var37 = var7;

         for (AxisAlignedBB var29 : var36) {
            var37 = var29.func_72316_a(var6, var37);
         }

         var6 = var6.func_72317_d(var37, 0.0, 0.0);
         double var38 = var11;

         for (AxisAlignedBB var31 : var36) {
            var38 = var31.func_72322_c(var6, var38);
         }

         var6 = var6.func_72317_d(0.0, 0.0, var38);
         AxisAlignedBB var39 = new AxisAlignedBB(
               Math.min(var35.field_72340_a, var6.field_72340_a),
               Math.min(var35.field_72338_b, var6.field_72338_b),
               Math.min(var35.field_72339_c, var6.field_72339_c),
               Math.max(var35.field_72336_d, var6.field_72336_d),
               Math.max(var35.field_72337_e, var6.field_72337_e),
               Math.max(var35.field_72334_f, var6.field_72334_f)
            )
            .func_72331_e(0.001, 0.001, 0.001);
         if (var1.field_71441_e.func_72875_a(var39, Material.field_151586_h) || var1.field_71441_e.func_72875_a(var39, Material.field_151569_G)) {
            this.simWhy = S.d("AvyS1jUJoWIYtEpYNt/k/eUT2Vw8eDnyuC0Cv04Q44dyX8B47jocQ4qLGyVjSXfBAcVqYBgXFmp2o7hBItQ=", -134641691);
            return null;
         }

         if (var9 < 0.0 && var24 != var9) {
            Block var40 = var1.field_71441_e
               .func_180495_p(
                  new BlockPos(
                     MathHelper.func_76128_c((var6.field_72340_a + var6.field_72336_d) / 2.0),
                     MathHelper.func_76128_c(var6.field_72338_b - 0.2),
                     MathHelper.func_76128_c((var6.field_72339_c + var6.field_72334_f) / 2.0)
                  )
               )
               .func_177230_c();
            if (var40 == Blocks.field_180399_cE && !var2.func_70093_af()) {
               this.simWhy = S.d("nk5W+/XH5vT3vvg+X1RCj9NscI+1xIUYlnx2QAsz4c/jJH9Bs8RZQCzwACYN6jdxZXY=", -536112102);
               return null;
            }

            if (var40 == Blocks.field_150407_cf) {
               var5.multiplier = 0.2F;
            }

            var5.distance = var13;
            var5.ground = var6.field_72338_b;
            return var5;
         }

         if (var24 < 0.0) {
            var13 -= (float)var24;
         }

         if (var6.field_72338_b < 0.0) {
            this.simWhy = S.d("UgU9Q6ETvzlpI3sfyPx20ovlWXtb/SDoFANlOfiUBm4XooHdB87utaIj7Fg=", -806565176);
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
      Block var2 = var0.field_71441_e.func_180495_p(feetCell(var1)).func_177230_c();
      return var2 == Blocks.field_150468_ap || var2 == Blocks.field_150395_bd;
   }

   private static BlockPos feetCell(AxisAlignedBB var0) {
      return new BlockPos(
         MathHelper.func_76128_c((var0.field_72340_a + var0.field_72336_d) / 2.0),
         MathHelper.func_76128_c(var0.field_72338_b),
         MathHelper.func_76128_c((var0.field_72339_c + var0.field_72334_f) / 2.0)
      );
   }

   private Recovered_1o.Plan plan(Minecraft var1, EntityPlayerSP var2, int var3) {
      if (ladderSlot(var2) < 0) {
         this.planWhy = S.d("LRN1I3ZFZcnMtjDuyTsH7+AC1y3lNImrfvejt6UQvT0Fkrc+X4CDovrPsQSIffTJ", 1688351795);
         return null;
      }

      Recovered_1o.Fall var4 = this.simulate(var1, var2, false, var3);
      if (var4 == null) {
         this.planWhy = this.simWhy;
         return null;
      }

      float[] var5 = FallDamage.of(var2, var4.distance, var4.multiplier);
      float var6 = var2.func_110143_aJ() + var2.func_110139_bj();
      double var7 = Math.max(0, this.damageOver.getInt(2));
      if (!(var5[1] <= 0.0F) && (!(var5[1] <= var7) || !(var5[1] < var6))) {
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = var2.func_70644_a(Potion.field_76430_j) ? var2.func_70660_b(Potion.field_76430_j).func_76458_c() + 1 : 0;
         boolean var15 = this.buildWall.getBoolean() && wallSlot(var2) >= 0;
         AxisAlignedBB var16 = var2.func_174813_aQ();
         Vec3 var17 = var2.func_174824_e(1.0F);
         float var18 = var2.func_70047_e();
         float var19 = RotationManager.get().getSentYaw();
         float var20 = RotationManager.get().getSentPitch();
         Recovered_1o.Plan[] var21 = new Recovered_1o.Plan[2];
         HashSet var22 = new HashSet();
         ArrayList var23 = new ArrayList();
         if (var2.field_70181_x < 0.0) {
            var22.add(feetCell(var4.starts.get(0)));
            var23.add(0);
         }

         for (int var24 = 1; var24 < var4.starts.size(); var24++) {
            if (!(var4.starts.get(var24).field_72338_b >= var4.starts.get(var24 - 1).field_72338_b) && var22.add(feetCell(var4.starts.get(var24)))) {
               var23.add(var24);
            }
         }

         for (int var54 = var23.size() - 1; var54 >= 0; var54--) {
            int var25 = (Integer)var23.get(var54);
            AxisAlignedBB var26 = var4.starts.get(var25);
            BlockPos var27 = feetCell(var26);
            double var28 = var26.field_72338_b - var4.ground;
            if (!(var28 < 0.0) && open(var1, var27)) {
               float var30 = FallDamage.of(var2, (float)var28, var4.multiplier)[1];
               if (!(var30 >= var6)) {
                  boolean var31 = var30 <= var7;
                  if (!var31 && (var21[0] != null || var21[1] != null)) {
                     break;
                  }

                  double var32 = Math.max(
                     Math.abs((var26.field_72340_a + var26.field_72336_d) / 2.0 - (var27.func_177958_n() + 0.5)),
                     Math.abs((var26.field_72339_c + var26.field_72334_f) / 2.0 - (var27.func_177952_p() + 0.5))
                  );
                  double var34 = var28 <= 3.0 + var14 ? 0.0 : var30 * 4.0;
                  if (var31) {
                     var9++;
                  }

                  float var36 = var2.func_70051_ag() ? 0.026F : 0.02F;
                  Vec3 var37 = var25 >= 1 ? eyesAt(var4.starts.get(var25 - 1), var18) : null;
                  Vec3 var38 = eyesAt(var26, var18);
                  double var39 = var32 - 0.06500000000000002;
                  boolean var41 = var39 <= 0.0 || var25 >= 2 && this.centerBlock.getBoolean() && centerTicks(var39, var36) <= var25 - 1;

                  for (EnumFacing var45 : SIDES) {
                     BlockPos var46 = var27.func_177972_a(var45);
                     EnumFacing var47 = var45.func_176734_d();
                     boolean var48 = var25 >= 1 && !ladderBlocked(var4, var25, var27, var45, var16, this.centerBlock.getBoolean(), var36);
                     if (!var48 && !var41) {
                        var10++;
                     } else {
                        Block var49 = var1.field_71441_e.func_180495_p(var46).func_177230_c();
                        double var50 = var34 + var25 * 0.05 + var32 * 3.0;
                        if (var49.func_149721_r() && support(var1, var46)) {
                           Recovered_1o.Plan var57 = null;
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
                           && !inTheWay(var4, var4.starts.size(), new AxisAlignedBB(var46, var46.func_177982_a(1, 1, 1)))) {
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

         Recovered_1o.Plan var55 = var21[0];
         Recovered_1o.Plan var56 = var21[1];
         if (var55 == null && var56 != null) {
            this.planWhy = S.d(
               "pWYw8AVwKDBql+AtCfJAj34pxDa9jNRlLzcJXS9xDonicSN+Dnonj/f/TmjMqUK1gbEARP4FH8iE/JJQfBp/w4gM5wVXTGkqEKFfCytZNiJiasl/Pp6JavDtEsaXQb+FMfeZSSPbL0WZA1XVh/RHVM7wND1TJRaRp+JUMS6xqF6kuRJ3",
               1835459026
            );
            return var56;
         } else {
            this.planWhy = var55 != null
               ? S.d("fSLAnjtZFyoJ3NAOWMM7mYZfqpI=", -564473637)
               : S.d("KMKt3XWxYwYydW/kCPDojYRr0p3AyTdeMvg6nf4Ctlo=", -1233474494)
                  + var9
                  + S.d("0iuH7bkUKRFVoiVP9Z5JlqXUm82nrvl1A/aXTn9YH9S/qkhHZxIDhXFnVVSXK7imc+e3o6sNUQPeZhYIm8wX2a9s8YA=", -1669334129)
                  + var10
                  + S.d("sHeUJKLH7AgnqARs/XA4U1XflEzGE9AMLwMvG7Rb", 2017859244)
                  + var11
                  + S.d("Ex+csCq/VqK7CVRhDcf5tl1efpSfzurWVM1Rs/Yt2Qr9JeqYv8GYqXX8kuJ/tWta4V8MZQa8hpRU8MtXj6dhYrJ/", -1859485488)
                  + var12
                  + S.d("n12VsgMbGmaV+Q/96beas7YjaE6xebF+cAl6WF/zal1cb0D3LEoPIm0CXbE9yAfZTWg300iSxgdQ/9W1bRaCAAQ5hhIiXPm1JMOPYSIA", 1134351669)
                  + var13
                  + S.d("uKtd51f5sHdK6b7jdoQlplhZ5Ygc6DyzwbGiSrkcb51b/Q1fxsOZpERaT60NfIVX", 270715717)
                  + String.format(Locale.ROOT, S.d("OHTiGlKZMeY=", 1614840540), var4.starts.get(var4.starts.size() - 1).field_72338_b - var4.ground)
                  + S.d(
                     "tMyrUjVdobZL/QiM4tm9vKgfzTnOiSFxXhzbdZc9bHTmsSa2DTkya34T1v1St3vAUfk7N557Adkk5/qRuxmyz59MCZehOHGRWeTRMpMJv2gPnbuvdfHqp2EteMpkgS2xoJFL6u+WIMO5KFGoDEQKCGvFnNNk4DOwSxXlJCO+y2SxQiqC8HG/ncRBprsMWlXg1cIJtdrydYaxtCgr",
                     128097877
                  )
                  + Math.round(var4.distance)
                  + S.d("4ZQ0xlVN5Kg460nMWMh0NhvhHyNbaXBQ40nIYTkI", -1665773998)
                  + String.format(Locale.ROOT, S.d("3FRmUiQU0Ec=", 2002652722), -var2.field_70181_x)
                  + S.d("JZ9/W7zCN22cFCEV", -900239592);
            return var55;
         }
      } else {
         this.planWhy = S.d("i45qZCtUXdghXmQTm3665Rv7BpY=", 1327552647)
            + Math.round(var4.distance)
            + S.d("rJSf/ubRnsY0zhD7VcoUSTGtNUKysvmcnrZonWTOdmiVWFQ3jmwJ/Jr3ZqU=", 1641216172)
            + var5[1]
            + S.d("pRhHRVQCNO/t0BAoheUIDuLrhtHJ5746Vh27/kVPK/WEbmpP0WXn9Dr69H8c35ttytc=", -870311691);
         return null;
      }
   }

   private boolean harmful(EntityPlayerSP var1, Recovered_1o.Fall var2) {
      float var3 = FallDamage.of(var1, var2.distance, var2.multiplier)[1];
      float var4 = var1.func_110143_aJ() + var1.func_110139_bj();
      return var3 > 0.0F && (var3 > Math.max(0, this.damageOver.getInt(2)) || var3 >= var4);
   }

   private static Vec3 eyesAt(AxisAlignedBB var0, float var1) {
      return new Vec3((var0.field_72340_a + var0.field_72336_d) / 2.0, var0.field_72338_b + var1, (var0.field_72339_c + var0.field_72334_f) / 2.0);
   }

   private static boolean inReach(Vec3 var0, BlockPos var1, EnumFacing var2) {
      for (double var6 : POINTS) {
         for (double var11 : POINTS) {
            if (facePoint(var1, var2, var6, var11).func_72436_e(var0) <= 20.25) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean ladderBlocked(Recovered_1o.Fall var0, int var1, BlockPos var2, EnumFacing var3, AxisAlignedBB var4, boolean var5, float var6) {
      double var7 = var2.func_177958_n();
      double var9 = var2.func_177952_p();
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

      AxisAlignedBB var15 = new AxisAlignedBB(var7, var2.func_177956_o(), var9, var11, var2.func_177956_o() + 1.0, var13);
      if (!var4.func_72326_a(var15) && !inTheWay(var0, var1, var15)) {
         AxisAlignedBB var16 = var0.starts.get(var1);
         AxisAlignedBB var17 = var0.starts.get(var1 - 1);
         AxisAlignedBB var18 = var17.func_72321_a(0.0, var16.field_72338_b - var17.field_72338_b, 0.0);
         if (!var16.func_72326_a(var15) && !var18.func_72326_a(var15)) {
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
            return var1.field_72334_f - var0.field_72339_c;
         case SOUTH:
            return var0.field_72334_f - var1.field_72339_c;
         case WEST:
            return var1.field_72336_d - var0.field_72340_a;
         default:
            return var0.field_72336_d - var1.field_72340_a;
      }
   }

   private static boolean inTheWay(Recovered_1o.Fall var0, int var1, AxisAlignedBB var2) {
      for (int var3 = 0; var3 < var1 && var3 < var0.starts.size(); var3++) {
         if (var0.starts.get(var3).func_72326_a(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Recovered_1o.Plan aimAt(Minecraft var0, Vec3 var1, float var2, float var3, BlockPos var4, EnumFacing var5, boolean var6, double var7) {
      Recovered_1o.Plan var9 = null;

      for (double var13 : POINTS) {
         for (double var18 : POINTS) {
            Vec3 var20 = facePoint(var4, var5, var13, var18);
            double var21 = var20.field_72450_a - var1.field_72450_a;
            double var23 = var20.field_72448_b - var1.field_72448_b;
            double var25 = var20.field_72449_c - var1.field_72449_c;
            double var27 = Math.sqrt(var21 * var21 + var25 * var25);
            float var29 = var27 < 1.0E-4 ? var2 : var2 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var2);
            float var30 = MathHelper.func_76131_a((float)(-Math.toDegrees(Math.atan2(var23, var27))), -90.0F, 90.0F);
            boolean var31 = var21 * var21 + var23 * var23 + var25 * var25 <= 20.25;
            boolean var32 = var31 && hits(trace(var0, var1, var29, var30), var4, var5);
            if (!var31 || var32) {
               double var33 = Math.abs(MathHelper.func_76142_g(var29 - var2)) + Math.abs(var30 - var3);
               double var35 = var7 + var33 * 0.02 + (var32 ? 0.0 : 5.0);
               if (var9 == null || var35 < var9.cost) {
                  var9 = new Recovered_1o.Plan();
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

   private static void keep(Recovered_1o.Plan[] var0, Recovered_1o.Plan var1, boolean var2) {
      int var3 = var2 ? 0 : 1;
      var0[var3] = better(var0[var3], var1);
   }

   private boolean wallFrom(
      Minecraft var1,
      Recovered_1o.Plan[] var2,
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

      for (EnumFacing var21 : new EnumFacing[]{EnumFacing.DOWN, var8.func_176746_e(), var8.func_176735_f(), var8}) {
         BlockPos var22 = var7.func_177972_a(var21);
         if (support(var1, var22) && inReach(var3, var22, var21.func_176734_d())) {
            Recovered_1o.Plan var23 = aimAt(var1, var4, var5, var6, var22, var21.func_176734_d(), false, var9);
            if (var23 != null) {
               var23.late = var11;
               keep(var2, this.sticky(at(var23, var12, var13, var8, var14, var15, var16)), var15);
               var17 = true;
            }
         }
      }

      return var17;
   }

   private static Recovered_1o.Plan at(Recovered_1o.Plan var0, BlockPos var1, AxisAlignedBB var2, EnumFacing var3, int var4, boolean var5, float var6) {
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

   private Recovered_1o.Plan sticky(Recovered_1o.Plan var1) {
      if (var1 != null && this.lastAgainst != null && var1.against.equals(this.lastAgainst) && var1.face == this.lastFace) {
         var1.cost -= 2.0;
      }

      return var1;
   }

   private static Recovered_1o.Plan better(Recovered_1o.Plan var0, Recovered_1o.Plan var1) {
      if (var1 == null) {
         return var0;
      } else {
         return var0 != null && !(var1.cost < var0.cost) ? var0 : var1;
      }
   }

   private static int ladderTick(Recovered_1o.Plan var0) {
      return var0.late ? var0.k : var0.k - 1;
   }

   private int leadTicks(EntityPlayerSP var1, Recovered_1o.Plan var2) {
      RotationManager var3 = RotationManager.get();
      float var4 = Math.max(1, this.turnSpeed.getInt(180)) * 0.85F;
      float var5 = Math.abs(MathHelper.func_76142_g(var2.yaw - var3.getSentYaw())) + Math.abs(var2.pitch - var3.getSentPitch());
      int var6 = (int)Math.ceil(var5 / var4);
      if (!var2.ladder) {
         var6 += 1 + (int)Math.ceil(90.0F / var4);
      }

      if (this.centerBlock.getBoolean() && var2.at != null && var2.cell != null) {
         double var7 = Math.max(
               Math.abs((var2.at.field_72340_a + var2.at.field_72336_d) / 2.0 - (var2.cell.func_177958_n() + 0.5)),
               Math.abs((var2.at.field_72339_c + var2.at.field_72334_f) / 2.0 - (var2.cell.func_177952_p() + 0.5))
            )
            - (var2.late ? 0.06500000000000002 : 0.075);
         if (var7 > 0.0) {
            var6 = Math.max(var6, centerTicks(var7, var1.func_70051_ag() ? 0.026F : 0.02F));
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
      float var6 = MathHelper.func_76142_g(var2 - var4);
      float var7 = var3 - var5;
      float var8 = Math.abs(var6) + Math.abs(var7);
      float var9 = this.turnSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.15F);
      float var10 = var8 > var9 && var8 > 0.0F ? var9 / var8 : 1.0F;
      float var11 = var1.field_71474_y.field_74341_c;
      float var12 = AngleUtils.quantize(var4 + var6 * var10, var4, var11, true);
      float var13 = AngleUtils.clampPitch(AngleUtils.quantize(var5 + var7 * var10, var5, var11, false));
      return new float[]{var12, var13};
   }

   private static boolean open(Minecraft var0, BlockPos var1) {
      Block var2 = var0.field_71441_e.func_180495_p(var1).func_177230_c();
      return !(var2 instanceof BlockLiquid) && (var2.func_149688_o() == Material.field_151579_a || var2.func_176200_f(var0.field_71441_e, var1));
   }

   private static boolean support(Minecraft var0, BlockPos var1) {
      Block var2 = var0.field_71441_e.func_180495_p(var1).func_177230_c();
      return var2.func_149688_o() != Material.field_151579_a
         && !var2.func_176200_f(var0.field_71441_e, var1)
         && !(var2 instanceof BlockLiquid)
         && !interactive(var2);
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

   private static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.field_72313_a == MovingObjectType.BLOCK && var1.equals(var0.func_178782_a()) && var0.field_178784_b == var2;
   }

   private boolean equip(Minecraft var1, EntityPlayerSP var2, boolean var3) {
      int var4 = var3 ? ladderSlot(var2) : wallSlot(var2);
      if (var4 < 0) {
         return false;
      }

      if (var2.field_71071_by.field_70461_c != var4) {
         if (this.previousSlot == -1) {
            this.previousSlot = var2.field_71071_by.field_70461_c;
         }

         var2.field_71071_by.field_70461_c = var4;
         GameAccess.syncHeldItem(var1.field_71442_b);
      }

      ItemStack var5 = var2.func_70694_bm();
      return var3 ? isLadder(var5) : wallBlock(var5);
   }

   private void restoreSlot(Minecraft var1) {
      if (this.previousSlot >= 0
         && this.previousSlot <= 8
         && var1.field_71439_g != null
         && var1.field_71439_g.field_71071_by.field_70461_c != this.previousSlot) {
         var1.field_71439_g.field_71071_by.field_70461_c = this.previousSlot;
         GameAccess.syncHeldItem(var1.field_71442_b);
      }

      this.previousSlot = -1;
   }

   private static int ladderSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isLadder(var0.field_71071_by.field_70462_a[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static int wallSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (wallBlock(var3) && (var1 < 0 || var3.field_77994_a > var0.field_71071_by.field_70462_a[var1].field_77994_a)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(ItemStack var0) {
      return var0 != null
         && var0.field_77994_a > 0
         && var0.func_77973_b() instanceof ItemBlock
         && ((ItemBlock)var0.func_77973_b()).func_179223_d() == Blocks.field_150468_ap;
   }

   private static boolean wallBlock(ItemStack var0) {
      if (var0 != null && var0.field_77994_a > 0 && var0.func_77973_b() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.func_77973_b()).func_179223_d();
         return var1.func_149721_r() && !(var1 instanceof BlockTNT) && !(var1 instanceof BlockFalling) && !interactive(var1);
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
