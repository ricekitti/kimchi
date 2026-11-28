package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mods;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class b {
   public static final String CAT = S.d("LWaJs89XPj+ktylfTykweHEQ5ENZQC+L", -1151855661);
   private static final double REACH = 4.5;
   private static final double[] POINTS = new double[]{0.5, 0.35, 0.65};
   private static final EnumFacing[] SIDES = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
   private static b instance;
   private final Property enabled;
   private final Property fov;
   private final Property maxRotationSpeed;
   private final Property minimumFall;
   private final Property ladder;
   private final Property swapSlot;
   private final Property holdingBlocks;
   private final Property damaged;
   private final Property inAir;
   private final Property holdingRightClick;
   private final Property instantOnJump;
   private final Property simulateFuture;
   private final Property debug;
   private b.Placement target;
   private boolean clutching;
   private boolean returning;
   private boolean turnedAway;
   private static final int SNAPBACK_DELAY = 2;
   private static final int SNAPBACK_DURATION = 2;
   private int delayLeft;
   private int returnLeft;
   private int clutchPhaseLeft;
   private static final int CLUTCH_PHASE_TICKS = 10;
   private boolean placedThisTick;
   private int placed;
   private int placedTick = -1000;
   private BlockPos lastPlaced;
   private BlockPos lastAgainst;
   private boolean damagedInAir;
   private int knockbackTicks;
   private boolean knockbackAirborne;
   private int previousHurtTime;
   private boolean wasInAir;
   private int previousSlot = -1;
   private int useCooldown;
   private int useCooldownTick = -1;
   private boolean clutchingLastTick;
   private int tickId;
   private int lastUserRmbTick = -1000;
   private boolean returningLastTick;
   private boolean holdClicks;
   private int steerTick = -1000;
   private BlockPos steerSpot;
   private static final int KNOCKBACK_TICKS = 30;
   private static final int AIM_OUT = 5;
   private static final int AIM_DOWN = 4;
   private static final double GRID_STEP = 0.2;
   private static final double INSET = 0.05;
   private static final double HALF_WIDTH = 0.3;
   private static final int RESCUE_TICKS = 14;
   private static final int RESCUE_BUILD_TICKS = 6;
   private static final int RESCUE_BLOCKS = 4;
   private static final int RESCUE_RANGE = 6;
   private static final double LADDER_DEPTH = 0.125;

   public b(Configuration var1) {
      Claims.register(this, 95, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.CLICKS ? b.this.clutching || b.this.returning : b.this.clutching;
         }
      });
      instance = this;

      for (String var5 : new String[]{
         S.d("b0Jtl1zSsuGGBw==", 925816843),
         S.d("DB3wgtqN4bqDz4zQ61cOCaSKNop67BMAkrsdzrl+70E=", 308232150),
         S.d("GHTuaDkEkD44bLbCje3EIXggBkU=", -162810509),
         S.d("DFUTkIq3UG0K0mLUBTboAzqyzzi8nsvIjZ8=", -217302807),
         S.d("M4sR2hNSXxHA3sR/LgehamQvZRQ=", 1604055104),
         S.d("DhXYdR9JPq/U2dyLuz/DzdrYZ5t0LA==", 1032601773),
         S.d("am03vUob5M+gp6PkxICX815ktHI1IYEKyxQ6og==", -514544558),
         S.d("zCThAueYrwOpeLnivBkAIpixk2xHEkQxX7hJslrX6OpvmA==", -1289213109),
         S.d("YkpE94pok2JrXhNe5rb5HyPlASUJUAbZDTpxd2T2qWiU1IxWMKA=", 247610069),
         S.d("GU2oE5QVfbDqBQ5AXqIkxVCRwNPgwQ==", 1739842871),
         S.d("b5/ZlDofunB8BVc+ypNr9Ve/fCzwqrD8+5Q=", -2023676531),
         S.d("6zVQZ3FNYVIZ6jRrEbiXPD28", -831618897),
         S.d("kexxvi8kGKg6WXTyHzPNPbE3tDC4dU5JeK6wPQ==", -2140114485),
         S.d("3JD0vGkqRMTofxXTQELhqLhJx2IV7G0NuEmhAi9tA1ObZI7vpks=", -1457835241),
         S.d("9SXqD/Qj1ifMltDGuOtqs/b58CWJsfmcUeI=", -1480001455),
         S.d("2F9bxQ52PhM+dugvOvw6TfEiq10=", 1739742219),
         S.d("9FBvtd2O7VbvFiWmHPAVLbCz2j8BhUuX", 1597708148),
         S.d("WWP5n9SHkXnCdk1qyVsVYQ7mdUFNfpDOWWqiKSS95Ec0xTS9Y/xXzU18", 2008060825),
         S.d("J7FwTg4gheJQjg==", -1242675402),
         S.d("exj68p3DmD9MotLAkjXFzw==", 1935503887),
         S.d("tV9iBaaFTuMFr9Der4QlRDK/5REq1ZyOSLFsfMwCALYX3yWAN2c=", -1850096842),
         S.d("n4bXUQLM820Z0zf3hPc6l4gJsCM3jzjQPXvj7k80yVlXgqkz", -640836820),
         S.d("SL5WlONhi2ieYC9N/B3uSoJPOdY=", 98673825),
         S.d("g5fPtmaL3uSgd4P4DfgY+Llc+CCUcDAROrtSpgMT8L3LoGcHRwI=", 1983209409),
         S.d("nEo5QhPjpcNka58gXG/Uxch6HLxVOYo/rSc=", -389679473),
         S.d("lPwfp400JHWPxhQgLNfL56uXxII8QlDXY//sd0+4dSKnBA==", -502705139),
         S.d("KWp1J9quJZC+Vh7zqbxYEUErIYQ=", 1777965418),
         S.d("D2zxBUjSgfgR2iHZUj+BC5xsF3Z0rmEuH8NtterAbm4sBg==", 419911241),
         S.d("d2AWGwFSxqob0bSo9JOP9VFM3F6bE2bo2kHptghbFlgc5+Mt", 2070134360),
         S.d("CUL3LDjQTdgWrnaFXovf3kaogui2bJas5nI+CH6c", 1960312901),
         S.d("w2xqER6wpdDZouAl1l/Yvvti6OqVNu53RnFjG27R1KD54/Eo", 1158246846),
         S.d("kMuUNwCpvD1Ml2wbg4UnHg/wO2uRoh+y1E5ZB8SlfayNi0AIwWCpQV9E", -1069404151)
      }) {
         var1.getCategory(S.d("ltchqO5rs4N6gw/0sNMBXwp4BubG4RQR", 1757193293)).remove(var5);
      }

      this.enabled = var1.get(
         S.d("hPSoVlgvV1JCKobSemQIcVzKhsbmmIEa", 1930462933),
         S.d("oyAQl2kBvec0Vf/c6qg=", 1228764229),
         false,
         S.d("WbobBT9hiyWNjaRMuP6dWMxBjWcHuG/h+u8kWJuF9vnUxuyv/TF2fFjWI7XF0OZB+VlxM5QTdfZf84UfqHKE36J7AkvB/ZCS4JmiLuaC", -1233894672)
      );
      this.fov = var1.get(
         S.d("+BXEYygQ5OF8Vjv6Pf4gfWnGU+N1GIDW", -1206274868),
         S.d("6iM3Jg0w", 20906030),
         360,
         S.d(
            "8KxVvxuh+rwl+M603sgHfxTYTzHfTA+2HLvZeGz0s3fAdvo0l9XpXo71GD5lKY2theGEtGdkKPzaCP78kkq1pbbl2UE2X/TTrKEel2g3NQy35jfz18wVCcXy+66da8+EO6lzTNfDCSIyYl8qk+acfiD9XASdFdhnuXuBlVnX94GSD59krt8wuvlMzzu6fmm+BHCh2Kz+R8Qn+hcYOB4HiBDwVsKbTWDFfr3yFtPOMWlbAQIBjYP/ykg/Ay/udWL5ZmgtyUhhV7rjMcMU2fmxVXxnvOrxT2nTIFF5M/LO",
            325117830
         ),
         1,
         360
      );
      this.maxRotationSpeed = var1.get(
         S.d("r97onxqO1vCQ6PU27x1nkzKbmNYy4U4s", -500988912),
         S.d("D2L0v2wFAwzjd98qAhonEjfRoeIm1oeDWxsLkPF70G565BeS", 441556188),
         180,
         S.d("JG6ycP3QQbHDCVA2ddEqEFBBCmLFcRX6TPTP7OGlUlxBot3Q8WhIx3MbCQqcR2nMevjDeMuAcZ3HxYx+xKrxIgkWNqE=", -164686362),
         1,
         180
      );
      this.minimumFall = var1.get(
         S.d("pXAJim6pUQYQXNBnR2gE6HOzF7Uw4xdm", -541816438),
         S.d("LvFZbm4r846Fd1rqHzX0UVLHsiBRfGJn", -137637779),
         4,
         S.d(
            "+KiJFoO7bFC69T0EIDgzUGy/ysSNSfGfXOQH3t3lbK5RaSOXeDNdGFy0EBY/l+ui+Vf8ooMAecPl6tZKN6COfJ3/7eJgi3R5xE5yi1p/KRJxQeO9Xtjd7MilcnlLTF4xPu6LL+ycBGHh8meu",
            -1544805263
         ),
         1,
         20
      );
      this.ladder = var1.get(
         S.d("Hp8HfCEosdF6G0xOU4L3jCIu7e021EFJ", -1433392727),
         S.d("QXCdQsj3Q3DrbGz2", -289251905),
         false,
         S.d(
            "JaEXqYk0CM1Vd3yPs3Z+Gkw823bTetmDWIfMNa81IkDG+NjUx2FmuCQyZtC7nSh8yQ5njKY/zFu4BSUDzrXFelULrPS+FXDoZ4Z9B0l6qMQOW95qMdvubSHb7s3u9B+wB0/xX4i54sbwu1Mbsyz0CM/A1cc4SqtL8irFfT3w1vAwfA3zlde6n8LngVgA3n2sofk0/k+AZhbPJWScpE82Bj4Hi677Zwb3vjn2nd6tg0cc7eKqIamGQckD4yN0TFKkT9xCMBdjWG3qnEVkOBvt+mFESZMXZzTHKA+IdbgOpFp2IDkzN45ZBSx8",
            959999767
         )
      );
      this.swapSlot = var1.get(
         S.d("GwmMhQJmIwi3oiao97VhGoELc2YuHoyO", -208893715),
         S.d("4kdqYGMXxuV/R8D5xKvOklKy", -884967571),
         true,
         S.d("er55t+iXGzlm9b9cjMTg3v2oEJH/vLbVA/a5YGptTbEhXcCwgUhEf7UUjIadJYXK/1+/tkrwQ8I1srQLXsAWCvsIw7tE7+SIOaPs791lMtXI69nDkCm9mZD6XRYrdw==", 805696799)
      );
      this.holdingBlocks = var1.get(
         S.d("oooeOFjg0a0OpkqqCCWuyOgZeqt9sWmF", 153821306),
         S.d("GAJHtKMeg7vY0RFBwArWljfZJelRVOqHoSY07A==", 558398442),
         true,
         S.d("K+4z0cgr3MaGJbnkvI4B5xB2SVOrkRhMD9MMJfKTHgG8IN6A0t8VCkfJizCkPAAfjQ5LwPIhlBopt/jDGQmA6Qmxm5k1dxYhPDOC42Cr5BveBIFzIX78FyG3pD8=", 1055631081)
      );
      this.damaged = var1.get(
         S.d("D/BTCALl+j43OlZgPlYCI86gs3LHzV+g", 739153041),
         S.d("OZiQXsjqilthSedcYBc=", 1720995571),
         false,
         S.d("NDLID0G0gJLZY6ituS1yRC4hQS49ARwi/B1ypJ2RuP4iuOtOxdgmTrk0W1w0N0bYK8oK2w1Pv5k=", -777401802)
      );
      this.inAir = var1.get(
         S.d("LieiXulS9xT5s+OhxzXHkPcQ3qmgISSA", 696025159),
         S.d("/R3vzxpZL94mCUaY", 1379065231),
         true,
         S.d("Y149U+wkd6jQ/rzf3/d5a5YsrGQp90LJfvbXp6k3wA1wEldOBBTkf1ciXiI=", 449131687)
      );
      this.holdingRightClick = var1.get(
         S.d("OMWJ+4n/jk8g8cpw6sUMZPsjOKVNp4Xu", -1502286050),
         S.d("/JcuYsWk0ddP8/SJ1r4HyvFMch+uSeBzL2ev0ctbFv4W1e4R5+o=", 329824279),
         false,
         S.d("6EbPk00ylJR18uqQHC8wyJQtssW1w2XsuNpKKoxasox5eGG4YLDm0U9aiM0sz93EncZWwwYZQXPOrRbWX84JXg==", 88333576)
      );
      this.instantOnJump = var1.get(
         S.d("wa6DST0KkKZy5ncovr1DrWBwV/nLWWUO", 1933445776),
         S.d("eAMYtxEZBAD3jdOmkzBEY1ifkMsjutzkNjSPae+m", 1479481327),
         true,
         S.d(
            "pC3gfjB555dC/DRwU90fX4idlz5hKUvctx0gdc1F5JU0aC8caI9ZGvp57iMqAxk8iUfKL5OHGZu3ig9ZbB6/qNdVrfxkA+qOe7qwLfILYcIPUVGqJGO7KJUVarTKzIDKvXSjtjTB+Ge1WgLBy/ER5NW5uR2p57u5LAs1yNl1zLsuFsAHMj86xgf/O+ebwRQlGTkr7HlUU/fmOmqLdRalPzN9UldiIf9U5I3lGGC6P7eXS9vgM2A9cIEQydvJHo2I70f5e0haGtzTM89gEFPhkzHJux+NjYQQ6pRAyS6SmWz0xE3xSyM61yYqy3Ik7KcUxs9mKRTXYiy9HXk3p/aa+c0texccZjsU42SS2W/ZwqzNVY2s29Qng3F+R6Zh+nlG0LmVH8Tc7Bm1Li5yADFRZ5iy0pkDE2PIjRs9bHbya/wYOndP5rP0gk00Ryz4gDLWhWpEQkti+CHQwFqiHipnO7G1N74Evdyeewy4IOTN0gygQVc4HSaebWDqihmpUXgdiVNxDQ0g2XL0TbQG5u6o/BBHUtMJIKv4ayteJA==",
            -438761849
         )
      );
      this.simulateFuture = var1.get(
         S.d("E+874oIdJFhzvOVKJYnSZq4T36rCTfPY", 1898423430),
         S.d("Z1WOaJX4aTElq+eRAHWQHP+7nY2bCqf+Jts5o6HUWJTR2svEQppHMKelpsdzbr11", 2135397592),
         true,
         S.d(
            "jm8yL4hWFnzG5AUt+59wrqZEOuku7N6cFdKmqGKtfam/y0P6u2OmrwxVF+T61wETISDz0Yy2RGSzr4h1CmWoBMBG+6bZlidPcNRBBtvIJg2kfwzIn5WTftXtPLVLsrtz223sEXbeHdBTGcIj5cDqo2d+i+Uen/WH9umgfjTiW7G24s1lpsB5Dg9zG+WkBTUrWjw=",
            436362169
         )
      );
      var1.getCategory(S.d("Awq5Lp1vZrgurGQ6t/A195aNRgTJf9oB", -618725935)).remove(S.d("5nqxIi3ct3UHUw==", 656527763));
      this.debug = Property.alwaysOff(S.d("sxfm/MqyNyhX3g==", 1286119529));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property maxRotationSpeedProp() {
      return this.maxRotationSpeed;
   }

   public Property minimumFallProp() {
      return this.minimumFall;
   }

   public Property ladderProp() {
      return this.ladder;
   }

   public Property swapSlotProp() {
      return this.swapSlot;
   }

   public Property holdingBlocksProp() {
      return this.holdingBlocks;
   }

   public Property damagedProp() {
      return this.damaged;
   }

   public Property inAirProp() {
      return this.inAir;
   }

   public Property holdingRightClickProp() {
      return this.holdingRightClick;
   }

   public Property instantOnJumpProp() {
      return this.instantOnJump;
   }

   public Property simulateFutureProp() {
      return this.simulateFuture;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static boolean isRotating() {
      b var0 = instance;
      return var0 != null && (var0.clutching || var0.returning);
   }

   public static boolean holdsClicks() {
      b var0 = instance;
      return var0 != null && var0.holdClicks;
   }

   public static boolean blocksLeftClick() {
      b var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      return var0 != null && var0.clutching && var1.field_71439_g != null && !var1.field_71439_g.field_70122_E;
   }

   public static void steerPlacement(Minecraft var0) {
      b var1 = instance;
      if (var1 != null && var1.clutching && var0.field_71439_g != null) {
         b.Placement var2 = var1.target;
         if (var2 != null && var2.point != null) {
            var0.field_71476_x = new MovingObjectPosition(var2.point, var2.face, var2.against);
            var1.steerTick = var1.tickId;
            var1.steerSpot = var2.spot();
         }
      }
   }

   public static boolean forcesLook() {
      b var0 = instance;
      return var0 != null && (var0.clutching || var0.returning) && RotationManager.get().isOwner(var0);
   }

   @SubscribeEvent
   public void onClutchTickStart(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tickId++;
         this.clutchingLastTick = this.clutching;
         this.returningLastTick = this.returning;
         this.placedThisTick = false;
         this.holdClicks = this.clutching || this.returning || this.tickId - this.placedTick <= 1;
      } else if (var1.phase == TickEvent.Phase.END && this.lastUserRmbTick == this.tickId && RotationManager.get().spoofedLastPacket()) {
         Minecraft var2 = Minecraft.func_71410_x();
         float var3 = var2.field_71439_g != null ? var2.field_71439_g.field_70177_z : 0.0F;
         float var4 = var2.field_71439_g != null ? var2.field_71439_g.field_70125_A : 0.0F;
         chat(
            String.format(
               S.d(
                  "bwLMNjFBQT5dN+BUIGjKJNbtCG8S4la0hH+suYAF9kUUFYAx7X9XgQiRd4DZ0WOWiJSr+v1YKh/quZGe+O0953gwjxmAk3x4RptgfoBHaFBP6x7oaIaDHzgmrfxKeAIEoOREgjKZQ1nNbNgzsjxoNnR2drsLTctqwyZSmYGCrn7Jti+md8wfsYX7kqt8j6GVBrozIA==",
                  -1639503018
               ),
               this.tickId,
               RotationManager.get().getSentYaw(),
               RotationManager.get().getSentPitch(),
               var3,
               var4
            )
         );
      }
   }

   public static void noteLagback(Object var0) {
      b var1 = instance;
      if (var1 != null && var1.debug.getBoolean() && var0 instanceof S08PacketPlayerPosLook) {
         Minecraft var2 = Minecraft.func_71410_x();
         EntityPlayerSP var3 = var2.field_71439_g;
         if (var3 != null) {
            S08PacketPlayerPosLook var4 = (S08PacketPlayerPosLook)var0;
            double var5 = var4.func_148932_c() - var3.field_70165_t;
            double var7 = var4.func_148928_d() - var3.field_70163_u;
            double var9 = var4.func_148933_e() - var3.field_70161_v;
            double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            double var13 = Math.sqrt(
               var4.func_148932_c() * var4.func_148932_c() + var4.func_148928_d() * var4.func_148928_d() + var4.func_148933_e() * var4.func_148933_e()
            );
            double var15 = Math.min(var11, var13);
            if (!(var15 < 0.3)) {
               chat(
                  String.format(
                     S.d(
                        "5eGAmg2h/Fp5LaihzajtEoM0gX2GLghWaqMSx7KN3pc0iD2HdRU39TICKGbhbOi6ZDJHldvxFHEpzri0duX1R/Q6+7kWCUbNg51aagSxecaHjKQ9faixOVd1r2ANFmvypv5Kqr9xMk1JvdrsPi9l5JdvEmkq+tQ+Y+jYCX0GYMAc94Y+VkQqUputExHXruGyXxd/cCn7xV3k9o38h/L3T4OvcsjUXPm6JzYpMxJf2BhEHjgitGF+vSBO",
                        -1509075980
                     ),
                     var1.tickId,
                     var15,
                     var1.placedTick,
                     var1.tickId - var1.placedTick,
                     var1.clutching,
                     var1.returning,
                     var3.field_70181_x,
                     var3.field_70122_E
                  )
               );
            }
         }
      }
   }

   public static void noteBlockChange(Object var0) {
      b var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null && var1.tickId - var1.placedTick <= 20) {
            if (var0 instanceof S23PacketBlockChange) {
               S23PacketBlockChange var3 = (S23PacketBlockChange)var0;
               var1.logBlockChange(var2, var3.func_179827_b(), var3.func_180728_a());
            } else if (var0 instanceof S22PacketMultiBlockChange) {
               S22PacketMultiBlockChange var9 = (S22PacketMultiBlockChange)var0;
               BlockUpdateData[] var4 = var9.func_179844_a();
               if (var4 != null) {
                  for (BlockUpdateData var8 : var4) {
                     var1.logBlockChange(var2, var8.func_180090_a(), var8.func_180088_c());
                  }
               }
            }
         }
      }
   }

   private void logBlockChange(Minecraft var1, BlockPos var2, IBlockState var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      double var5 = var4.field_70165_t - (var2.func_177958_n() + 0.5);
      double var7 = var4.field_70163_u - (var2.func_177956_o() + 0.5);
      double var9 = var4.field_70161_v - (var2.func_177952_p() + 0.5);
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      boolean var13 = var3 == null || var3.func_177230_c() == Blocks.field_150350_a;
      boolean var14 = var2.equals(this.lastPlaced);
      if (var14 || var13 && var11 <= 4.0) {
         chat(
            String.format(
               S.d(
                  "cjvJ/f2N37a7nT9DXVxoihUapPUah90GVbP3Mw/iF5rJ7VyrEwvCYbVQSArSkSiX9LW/9Q22ICSzY+JTV3nMpXakSGtXX2VVTzPkSXEnBrNF0moN9cgSZ4jLxI22s7cQwlvc0k/2AXDz0OJ8p2XDVbUj86eTyYmJ7hJHrQl4InoSsfjALwcJfmSIz50=",
                  705865561
               ),
               this.tickId,
               var2,
               var13,
               var14,
               var11,
               this.tickId - this.placedTick
            )
         );
      }
   }

   public static void noteUserRightClick() {
      b var0 = instance;
      if (var0 != null) {
         var0.lastUserRmbTick = var0.tickId;
         if (var0.debug.getBoolean()) {
            Minecraft var1 = Minecraft.func_71410_x();
            EntityPlayerSP var2 = var1.field_71439_g;
            RotationManager var3 = RotationManager.get();
            chat(
               String.format(
                  S.d(
                     "OPmmvYjFGhkabH9UeVGnkDHDjWMkgBrHK6BhuP0/fUgw6X8GB9kNqXXMvFa/FmjqUDHn8Zdr/0VYjOYHkrH5vjVYauzpyaVJx6ZkXiw1rQlMzujH10/PgVTHugT2/cVERiYVWxHM8hTBrRV1gALY21PEHOGBTZhYwXDJPA3SIBCNh3zvQNmoLzsXUSswOVJwGcoCPR7KtA0DN8hs1LNHZU4asO53iCK6e+hwzlwobE/xfZZu5AYPJ0CPQHhO9pENtELz0flZDDyZJE/GsdSOFHFgurX1uZC9zn1JvRceOGVWkTqeN3ANC17FJs6UsCPHmXs9GozxaBOxbdyXg3KkncGYWVpWQb4OBgq+iPYmF8AVlBv8",
                     -1430436412
                  ),
                  var0.tickId,
                  var0.clutching,
                  var0.returning,
                  var0.steerTick == var0.tickId,
                  describeMouseOver(),
                  var2 != null && var2.field_70122_E,
                  var2 != null ? var2.field_70181_x : 0.0,
                  var1.field_71474_y.field_74314_A.func_151470_d(),
                  var3.spoofedLastPacket(),
                  var3.getSentYaw(),
                  var3.getSentPitch(),
                  var2 != null ? var2.field_70177_z : 0.0F,
                  var2 != null ? var2.field_70125_A : 0.0F
               )
            );
         }
      }
   }

   public static void noteRightClickBlocked(String var0) {
      b var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         chat(
            String.format(
               S.d(
                  "RchaVfKbTsCf00Ar+LJOuSOF7sh4Eci7zoDmP7NGA+wtYBOFokyecGfda+NbruOxNBDRoOM8sOfUcoLpgXxt3obp/DnlRP3HU2qjXWn9Rs4nuQGoPNNZBG/8RxjTaUdRCgAiOMoPWplK3DglFMLSyiCivuA=",
                  -2132394582
               ),
               var1.tickId,
               var0,
               var1.clutching,
               var1.returning,
               var1.target != null ? var1.target.spot() : S.d("yWHAzlS3dp8=", 2103350182)
            )
         );
      }
   }

   private static void log(String var0) {
      System.out.println(S.d("5TRByzEpaUtTzVmYsbg7wUf4RhD3vPBV+hzrRg==", -849633656) + var0);
   }

   private static void chat(String var0) {
      b var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         System.out.println(S.d("1JkTsfxtkKpmfHCN0ZMw1UEnR3RizMYpJ4YNPQ==", -918616814) + var0);
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null) {
            var2.field_71439_g.func_145747_a(new ChatComponentText(S.d("RoEsjdmF8RV7VVaqPu4MWPI55r8Ejj/FYB0=", -432636885) + var0));
         }
      }
   }

   private static String describeMouseOver() {
      MovingObjectPosition var0 = Minecraft.func_71410_x().field_71476_x;
      if (var0 == null) {
         return S.d("+FGnwa3ijvs=", -1532925816);
      } else {
         return var0.field_72313_a != MovingObjectType.BLOCK
            ? String.valueOf(var0.field_72313_a)
            : var0.func_178782_a() + S.d("nUo=", 178425724) + var0.field_178784_b;
      }
   }

   public static boolean placedThisTick() {
      b var0 = instance;
      return var0 != null && var0.placedThisTick;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && var2.field_71441_e != null) {
         EntityPlayerSP var3 = var2.field_71439_g;
         this.noteKnockback(var3);
         this.clutching = false;
         this.returning = false;
         if (this.enabled.getBoolean()
            && var2.field_71462_r == null
            && !Recovered_2g.isFrozen()
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !Claims.blocked(this, Claims.Resource.SLOT)
            && !Mods.on(Recovered_7.class)) {
            float var4 = RotationManager.get().getSentYaw();
            float var5 = RotationManager.get().getSentPitch();
            if (!this.canStart(var2)) {
               this.target = null;
               this.afterClutch(var2, var3);
            } else {
               b.Placement var6 = blockCount(var3) > 0 ? this.clutchAim(var2, var4, var5) : null;
               if (this.ladder.getBoolean() && ladderSlot(var3) >= 0 && !this.catchesFall(var3, var6)) {
                  b.Placement var7 = this.rescue(var2, var4, var5);
                  if (var7 != null) {
                     var6 = var7;
                  }
               }

               if (var6 == null) {
                  this.target = null;
                  this.afterClutch(var2, var3);
               } else if (!this.clutchingLastTick && this.lastUserRmbTick == this.tickId) {
                  this.target = null;
                  if (this.debug.getBoolean()) {
                     chat(
                        String.format(
                           S.d(
                              "B8e6uUhB56fQ8weVsut/OD2i9xVcSZhwxeDwBq2OK8Qmfi2jzePAHNNJdMO6++mS6ACcKNkyqCgxDIAzpnD+OEYbp7bWqAa21ALzwi4+dZEPocoDZzM+GZ1YDS+5z//4d7CCtKJwRpg=",
                              627707768
                           ),
                           this.tickId
                        )
                     );
                  }
               } else {
                  this.target = this.step(var2, var6, var4, var5);
                  this.clutching = true;
                  this.turnedAway = true;
                  this.delayLeft = 0;
                  this.returnLeft = 0;
                  if (!RotationManager.get().aim(this, 95, this.target.yaw, this.target.pitch, true)) {
                     this.target = null;
                     this.clutching = false;
                  } else {
                     t.ensurePlaced();
                     this.clutchPhaseLeft = 10;
                     if (!this.target.hold) {
                        if (!this.target.onIt) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "gCmrN57Lc9Kj5f4hhvPJ87Ve6D+wICoa8UJQKyNw++w03KL2RUemhjdJuj7mKl4W0WNyXKiEuz4xqMOD/KZFvaYWWgjDctlBzN32ELb5Fw/E0rwAc2mbrdZrEjwMHRe9aviUy0yNlC13ow==",
                                       1697559459
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    this.clutchingLastTick,
                                    this.returningLastTick
                                 )
                              );
                           }
                        } else if (var3.field_70122_E && var2.field_71474_y.field_74314_A.func_151470_d()) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "/Y6fqTb7oDqK6lD3edrliPmaOUDg6pE/eEftcx3sh9BcApdf0bmwSf7VMX9Tk6fAhvLFhNqjuFn8IdZn3tDa49RlH+habptt3Uyqv3Nl1ZUgHBN6K5loNfQM5GE28ryqi5hd3TEoMC65u1DOZ4EROFsvACQUOAisUTU5YH78",
                                       -1260324197
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    var3.field_70181_x
                                 )
                              );
                           }
                        } else {
                           this.place(var2, this.target);
                        }
                     }
                  }
               }
            }
         } else {
            this.target = null;
         }
      }
   }

   private void afterClutch(Minecraft var1, EntityPlayerSP var2) {
      if (this.clutchPhaseLeft > 0) {
         this.clutchPhaseLeft--;
      }

      if (this.turnedAway) {
         this.turnedAway = false;
         this.delayLeft = 2;
         this.returnLeft = 2;
      }

      if (this.delayLeft > 0 || this.returnLeft > 0) {
         RotationManager var3 = RotationManager.get();
         if (var3.takenOver(this)) {
            this.delayLeft = 0;
            this.returnLeft = 0;
         } else if (this.instantOnJump.getBoolean()
            && var2.field_70122_E
            && this.clutchPhaseLeft > 0
            && Recovered_3n.physicallyDown(var1.field_71474_y.field_74314_A.func_151463_i())) {
            if (var3.aim(this, 10, var3.getSentYaw(), var3.getSentPitch(), true)) {
               this.returning = true;
               t.ensurePlaced();
            }

            if (this.debug.getBoolean()) {
               chat(
                  String.format(
                     S.d(
                        "Q1WkIt4ev1URCYRwChFQnhtd/pScBbkLSc12galCE050T/VXSl9El1AXwbmsbg2Nh3Z2U/fItS4z2BiKJfGJwoFpyyEOBBdPAb8siZ0uBpV8f6HptcGrdb7VE1NsGoA2+QvRi+KIux20tPMIReI=",
                        -1701127522
                     ),
                     this.tickId,
                     var3.getSentYaw(),
                     var3.getSentPitch(),
                     var2.field_70122_E,
                     this.placedTick
                  )
               );
            }
         } else {
            float var4 = var3.getSentYaw();
            float var5 = var3.getSentPitch();
            if (this.delayLeft > 0) {
               this.delayLeft--;
               if (var3.aim(this, 10, var4, var5, true)) {
                  this.returning = true;
                  t.ensurePlaced();
               }
            } else {
               float var6 = 1.0F / this.returnLeft--;
               float var7 = var4 + (var2.field_70177_z - var4) * var6;
               float var8 = var5 + (var2.field_70125_A - var5) * var6;
               if (this.returnLeft > 0 && var3.aim(this, 10, var7, var8, true)) {
                  this.returning = true;
                  t.ensurePlaced();
               }
            }
         }
      }
   }

   private void noteKnockback(EntityPlayerSP var1) {
      if (var1.field_70737_aN > this.previousHurtTime && !Knockback.hurtByEnvironment(var1)) {
         this.knockbackTicks = 30;
         this.knockbackAirborne = false;
      } else if (this.knockbackTicks > 0) {
         this.knockbackTicks--;
         if (!var1.field_70122_E) {
            this.knockbackAirborne = true;
         } else if (this.knockbackAirborne && !slidingBack(var1)) {
            this.knockbackTicks = 0;
         }
      }

      this.previousHurtTime = var1.field_70737_aN;
   }

   private static boolean slidingBack(EntityPlayerSP var0) {
      double var1 = var0.field_70159_w * var0.field_70159_w + var0.field_70179_y * var0.field_70179_y;
      if (var1 < 0.0025) {
         return false;
      }

      float var3 = var0.field_70177_z * (float) Math.PI / 180.0F;
      double var4 = -MathHelper.func_76126_a(var3);
      double var6 = MathHelper.func_76134_b(var3);
      return var0.field_70159_w * var4 + var0.field_70179_y * var6 < 0.0;
   }

   private boolean canStart(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.itemUseBlocked(var2)) {
         return false;
      }

      if (var2.func_70090_H() || var2.func_180799_ab()) {
         return false;
      }

      if (this.inAir.getBoolean() && var2.field_70122_E) {
         return false;
      }

      if (this.holdingRightClick.getBoolean() && !Mouse.isButtonDown(1)) {
         return false;
      }

      boolean var3 = this.knockbackTicks > 0;
      if (this.damaged.getBoolean() && !this.damagedInAir && !var3) {
         return false;
      }

      if (!this.swapSlot.getBoolean() && this.holdingBlocks.getBoolean() && !placeable(var2.func_70694_bm())) {
         return false;
      }

      if (blockCount(var2) > 0 || this.ladder.getBoolean() && ladderSlot(var2) >= 0) {
         if (var3) {
            return b.Prediction.of(var2).fallsFar(this.minimumFall.getInt(4));
         } else if (!(var2.field_70181_x >= 0.0) && !this.landsSoon(var1)) {
            int var4 = fallToGround(var1);
            return var4 == -1 || var4 >= this.minimumFall.getInt(4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean itemUseBlocked(EntityPlayerSP var1) {
      if (this.useCooldownTick != var1.field_70173_aa) {
         this.useCooldownTick = var1.field_70173_aa;
         if (var1.func_71039_bw() || var1.func_70632_aY()) {
            this.useCooldown = 3;
         } else if (this.useCooldown > 0) {
            this.useCooldown--;
         }
      }

      return var1.func_71039_bw() || var1.func_70632_aY() || this.useCooldown > 0;
   }

   private static int fallToGround(Minecraft var0) {
      EntityPlayerSP var1 = var0.field_71439_g;
      int var2 = MathHelper.func_76128_c(var1.field_70165_t);
      int var3 = MathHelper.func_76128_c(var1.field_70161_v);
      int var4 = MathHelper.func_76128_c(var1.field_70163_u) - 1;

      for (int var5 = var4; var5 >= 0; var5--) {
         Block var6 = var0.field_71441_e.func_180495_p(new BlockPos(var2, var5, var3)).func_177230_c();
         if (var6.func_149688_o() != Material.field_151579_a && !(var6 instanceof BlockLiquid)) {
            return var4 - var5;
         }
      }

      return -1;
   }

   private boolean landsSoon(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      double var3 = var2.field_70163_u;
      double var5 = var2.field_70181_x;

      for (int var7 = 1; var7 <= 8; var7++) {
         double var8 = var2.field_70165_t + var2.field_70159_w * var7;
         double var10 = var2.field_70161_v + var2.field_70179_y * var7;
         var3 += var5;
         var5 = (var5 - 0.08) * 0.98;
         BlockPos var12 = new BlockPos(MathHelper.func_76128_c(var8), MathHelper.func_76128_c(var3) - 1, MathHelper.func_76128_c(var10));
         if (var12.equals(this.lastPlaced) || landing(var1, var12)) {
            return true;
         }
      }

      return false;
   }

   private static boolean landing(Minecraft var0, BlockPos var1) {
      Block var2 = var0.field_71441_e.func_180495_p(var1).func_177230_c();
      return var2.func_149688_o() != Material.field_151579_a && !(var2 instanceof BlockLiquid) && !var2.func_176200_f(var0.field_71441_e, var1);
   }

   private b.Placement clutchAim(Minecraft var1, float var2, float var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      Vec3 var5 = new Vec3(var4.field_70165_t, var4.field_70163_u, var4.field_70161_v);
      Vec3 var6 = this.simulateFuture.getBoolean() ? b.Prediction.of(var4).fallTo(var5.field_72448_b) : var5;
      int var7 = MathHelper.func_76128_c(var5.field_72450_a);
      int var8 = MathHelper.func_76128_c(var5.field_72448_b);
      int var9 = MathHelper.func_76128_c(var5.field_72449_c);
      ArrayList var10 = new ArrayList();

      for (int var11 = var8 - 1; var11 >= Math.max(0, var8 - 4); var11--) {
         for (int var12 = var7 - 5; var12 < var7 + 5; var12++) {
            for (int var13 = var9 - 5; var13 < var9 + 5; var13++) {
               BlockPos var14 = new BlockPos(var12, var11, var13);
               if (support(var1, var14)) {
                  double var15 = this.simulateFuture.getBoolean() ? distToBlock(var5, var14) * 0.3 + distToBlock(var6, var14) * 0.7 : distToBlock(var5, var14);
                  if (var14.equals(this.lastAgainst)) {
                     var15 *= 0.95;
                  }

                  var10.add(new Object[]{var15, var14});
               }
            }
         }
      }

      Collections.sort(var10, new Comparator<Object[]>() {
         public int compare(Object[] var1, Object[] var2x) {
            return Double.compare((Double)var1[0], (Double)var2x[0]);
         }
      });
      int var17 = biggestBlockSlot(var4);
      ItemStack var18 = this.swapSlot.getBoolean() && var17 >= 0 ? var4.field_71071_by.field_70462_a[var17] : var4.func_70694_bm();

      for (Object[] var20 : var10) {
         BlockPos var21 = (BlockPos)var20[1];
         b.Placement var16 = this.bestRotation(var1, var18, var21, underYou(var21, var5), var2, var3);
         if (var16 != null) {
            return var16;
         }
      }

      return null;
   }

   private b.Placement bestRotation(Minecraft var1, ItemStack var2, BlockPos var3, boolean var4, float var5, float var6) {
      EntityPlayerSP var7 = var1.field_71439_g;
      Vec3 var8 = eyesSent(var7);
      boolean var9 = Math.abs(var8.field_72449_c - (var3.func_177952_p() + 1)) < Math.abs(var8.field_72449_c - var3.func_177952_p());
      boolean var10 = Math.abs(var8.field_72450_a - (var3.func_177958_n() + 1)) < Math.abs(var8.field_72450_a - var3.func_177958_n());
      double var11 = 0.020000000000000004;
      int var13 = (int)Math.round(5.0);
      ArrayList var14 = new ArrayList();
      var14.add(new float[]{0.0F, var5, var6});

      for (int var15 = 0; var15 <= var13; var15++) {
         double var16 = clamp01(var15 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);

         for (int var18 = 0; var18 <= var13; var18++) {
            double var19 = clamp01(var18 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);
            if (var4) {
               addLook(var14, var8, var3.func_177958_n() + var19, var3.func_177956_o() + 1 - 0.05, var3.func_177952_p() + var16, var5, var6);
            }

            addLook(
               var14,
               var8,
               var3.func_177958_n() + var19,
               var3.func_177956_o() + var16,
               var9 ? var3.func_177952_p() + 1 - 0.05 : var3.func_177952_p() + 0.05,
               var5,
               var6
            );
            addLook(
               var14,
               var8,
               var10 ? var3.func_177958_n() + 1 - 0.05 : var3.func_177958_n() + 0.05,
               var3.func_177956_o() + var16,
               var3.func_177952_p() + var19,
               var5,
               var6
            );
         }
      }

      Collections.sort(var14, new Comparator<float[]>() {
         public int compare(float[] var1, float[] var2x) {
            return Float.compare(var1[0], var2x[0]);
         }
      });
      float var21 = this.fov.getInt(360);

      for (float[] var17 : var14) {
         if (AngleUtils.inFov(var21, var17[1], var17[2], var5, var6)) {
            MovingObjectPosition var23 = trace(var1, var8, var17[1], var17[2], false);
            if (var23 != null && var23.field_72313_a == MovingObjectType.BLOCK && var3.equals(var23.func_178782_a())) {
               EnumFacing var24 = var23.field_178784_b;
               if (var24 != EnumFacing.DOWN
                  && (var24 != EnumFacing.UP || var4)
                  && var2 != null
                  && var2.func_77973_b() instanceof ItemBlock
                  && ((ItemBlock)var2.func_77973_b()).func_179222_a(var1.field_71441_e, var3, var24, var7, var2)) {
                  return new b.Placement(var3, var24, var23.field_72307_f, var17[1], var17[2], true, false);
               }
            }
         }
      }

      return null;
   }

   private static void addLook(List<float[]> var0, Vec3 var1, double var2, double var4, double var6, float var8, float var9) {
      double var10 = var2 - var1.field_72450_a;
      double var12 = var4 - var1.field_72448_b;
      double var14 = var6 - var1.field_72449_c;
      float var16 = var8 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var14, var10)) - 90.0F - var8);
      float var17 = MathHelper.func_76131_a((float)(-Math.toDegrees(Math.atan2(var12, Math.sqrt(var10 * var10 + var14 * var14)))), -90.0F, 90.0F);
      float var18 = Math.abs(var16 - var8) + Math.abs(var17 - var9);
      var0.add(new float[]{var18, var16, var17});
   }

   private static boolean underYou(BlockPos var0, Vec3 var1) {
      if (var0.func_177956_o() >= MathHelper.func_76128_c(var1.field_72448_b)) {
         return false;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = MathHelper.func_76128_c(var1.field_72450_a + (var2 % 2 == 0 ? -0.3 : 0.3));
         int var4 = MathHelper.func_76128_c(var1.field_72449_c + (var2 < 2 ? -0.3 : 0.3));
         if (var0.func_177958_n() == var3 && var0.func_177952_p() == var4) {
            return true;
         }
      }

      return false;
   }

   private boolean catchesFall(EntityPlayerSP var1, b.Placement var2) {
      return var2 != null && underYou(var2.spot(), new Vec3(var1.field_70165_t, var1.field_70163_u, var1.field_70161_v));
   }

   private static double distToBlock(Vec3 var0, BlockPos var1) {
      double var2 = Math.max(Math.max(var1.func_177958_n() - var0.field_72450_a, 0.0), var0.field_72450_a - (var1.func_177958_n() + 1));
      double var4 = Math.max(Math.max(var1.func_177956_o() - var0.field_72448_b, 0.0), var0.field_72448_b - (var1.func_177956_o() + 1));
      double var6 = Math.max(Math.max(var1.func_177952_p() - var0.field_72449_c, 0.0), var0.field_72449_c - (var1.func_177952_p() + 1));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static double clamp01(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   private b.Placement rescue(Minecraft var1, float var2, float var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      int var5 = biggestBlockSlot(var4);
      int var6 = blockCount(var4);
      boolean var7 = var5 >= 0 && ((ItemBlock)var4.field_71071_by.field_70462_a[var5].func_77973_b()).func_179223_d().func_149721_r();
      List var8 = fallPath(var1, var4, 14);
      float var9 = var4.func_70047_e();
      HashMap var10 = new HashMap();
      HashMap var11 = new HashMap();
      HashMap var12 = new HashMap();
      ArrayList var13 = new ArrayList();
      BlockPos var14 = new BlockPos(var4.field_70165_t, var4.field_70163_u + var9, var4.field_70161_v);

      for (int var15 = -6; var15 <= 6; var15++) {
         for (int var16 = -8; var16 <= 3; var16++) {
            for (int var17 = -6; var17 <= 6; var17++) {
               BlockPos var18 = var14.func_177982_a(var15, var16, var17);
               if (support(var1, var18)) {
                  var10.put(var18, 0);
                  var11.put(var18, 0);
                  var13.add(var18);
               }
            }
         }
      }

      int var32 = Math.min(4, var6);

      for (int var33 = 1; var33 <= 6 && var33 - 1 < var8.size() && var32 > 0; var33++) {
         Vec3 var35 = eyesAt((AxisAlignedBB)var8.get(var33 - 1), var9);
         ArrayList var37 = new ArrayList();

         for (BlockPos var20 : var13) {
            int var21 = (Integer)var11.get(var20);
            if (var21 < var32) {
               for (EnumFacing var25 : EnumFacing.values()) {
                  BlockPos var26 = var20.func_177972_a(var25);
                  if (!var10.containsKey(var26)
                     && var26.func_177956_o() >= 0
                     && var26.func_177956_o() <= 255
                     && open(var1, var26)
                     && !inPath(var8, var33, var26)
                     && inReach(var35, var20, var25)) {
                     var10.put(var26, var33);
                     var11.put(var26, var21 + 1);
                     var12.put(var26, var20);
                     var37.add(var26);
                  }
               }
            }
         }

         var13.addAll(var37);
      }

      ArrayList var34 = new ArrayList();
      HashSet var36 = new HashSet();

      for (int var38 = 0; var38 < var8.size(); var38++) {
         AxisAlignedBB var40 = (AxisAlignedBB)var8.get(var38);
         if (var38 <= 0 || !(var40.field_72338_b >= ((AxisAlignedBB)var8.get(var38 - 1)).field_72338_b)) {
            BlockPos var42 = feetCell(var40);
            if (var36.add(var42) && var42.func_177956_o() >= 0) {
               BlockPos var44 = var42.func_177977_b();
               if (var38 >= 1 && var10.containsKey(var44) && (Integer)var11.get(var44) > 0 && (Integer)var10.get(var44) <= var38 + 1) {
                  b.Rescue var45 = new b.Rescue();
                  var45.wall = var44;
                  var45.blocks = (Integer)var11.get(var44);
                  var45.cost = var38 + var45.blocks * 3.0 - 1.0;
                  var34.add(var45);
               }

               if (open(var1, var42)) {
                  for (EnumFacing var49 : SIDES) {
                     BlockPos var50 = var42.func_177972_a(var49);
                     EnumFacing var27 = var49.func_176734_d();
                     int var28;
                     int var29;
                     if (support(var1, var50) && var1.field_71441_e.func_180495_p(var50).func_177230_c().func_149721_r()) {
                        var28 = 0;
                        var29 = 0;
                     } else {
                        if (!var7 || !var10.containsKey(var50) || (Integer)var11.get(var50) <= 0) {
                           continue;
                        }

                        var28 = (Integer)var10.get(var50);
                        var29 = (Integer)var11.get(var50);
                     }

                     int var30 = ladderTick(var8, var38, var42, var50, var27, var28, var9);
                     if (var30 >= 0) {
                        b.Rescue var31 = new b.Rescue();
                        var31.wall = var50;
                        var31.face = var27;
                        var31.ladder = true;
                        var31.blocks = var29;
                        var31.ladderTick = var30;
                        var31.cost = var38 + var29 * 3.0 + (var30 == var38 && var38 > 0 ? 2.0 : 0.0);
                        var34.add(var31);
                     }
                  }
               }
            }
         }
      }

      Collections.sort(var34, new Comparator<b.Rescue>() {
         public int compare(b.Rescue var1, b.Rescue var2x) {
            return Double.compare(var1.cost, var2x.cost);
         }
      });

      for (b.Rescue var41 : var34) {
         b.Placement var43 = this.firstClick(var1, var41, var10, var12, var2, var3);
         if (var43 != null) {
            return var43;
         }
      }

      return null;
   }

   private static int ladderTick(List<AxisAlignedBB> var0, int var1, BlockPos var2, BlockPos var3, EnumFacing var4, int var5, float var6) {
      for (int var7 = var5; var7 < var1; var7++) {
         if (inReach(eyesAt((AxisAlignedBB)var0.get(var7), var6), var3, var4)) {
            return var7;
         }
      }

      return var1 >= var5 && clearOfPlates((AxisAlignedBB)var0.get(var1), var2) && inReach(eyesAt((AxisAlignedBB)var0.get(var1), var6), var3, var4) ? var1 : -1;
   }

   private b.Placement firstClick(Minecraft var1, b.Rescue var2, Map<BlockPos, Integer> var3, Map<BlockPos, BlockPos> var4, float var5, float var6) {
      BlockPos var7;
      EnumFacing var8;
      boolean var9;
      int var10;
      if (var2.blocks <= 0) {
         if (!var2.ladder) {
            return null;
         }

         var7 = var2.wall;
         var8 = var2.face;
         var9 = true;
         var10 = var2.ladderTick;
      } else {
         BlockPos var11 = var2.wall;

         while (var4.containsKey(var11) && var3.get(var4.get(var11)) > 0) {
            var11 = (BlockPos)var4.get(var11);
         }

         var7 = (BlockPos)var4.get(var11);
         var8 = facing(var7, var11);
         if (var7 == null || var8 == null) {
            return null;
         }

         var9 = false;
         var10 = (Integer)var3.get(var11) - 1;
      }

      EntityPlayerSP var28 = var1.field_71439_g;
      b.Placement var12 = null;
      float var13 = Float.MAX_VALUE;

      for (double var17 : POINTS) {
         for (double var22 : POINTS) {
            Vec3 var24 = facePoint(var7, var8, var17, var22);
            float[] var25 = angles(var28, var24, var5);
            if (var25 != null) {
               boolean var26 = hits(trace(var1, eyesSent(var28), var25[0], var25[1], false), var7, var8);
               if (var10 != 0 || var26) {
                  float var27 = Math.abs(MathHelper.func_76142_g(var25[0] - var5)) + Math.abs(var25[1] - var6);
                  if (var27 < var13) {
                     var13 = var27;
                     var12 = new b.Placement(var7, var8, var24, var25[0], var25[1], true, var9, !var9, var10 > 0);
                  }
               }
            }
         }
      }

      if (var12 == null && var10 > 0) {
         Vec3 var29 = facePoint(var7, var8, 0.5, 0.5);
         Vec3 var30 = eyesSent(var28);
         double var31 = var29.field_72450_a - var30.field_72450_a;
         double var18 = var29.field_72448_b - var30.field_72448_b;
         double var32 = var29.field_72449_c - var30.field_72449_c;
         double var33 = Math.sqrt(var31 * var31 + var32 * var32);
         float var34 = var33 < 1.0E-4 ? var5 : var5 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var32, var31)) - 90.0F - var5);
         float var35 = MathHelper.func_76131_a((float)(-Math.toDegrees(Math.atan2(var18, var33))), -90.0F, 90.0F);
         var12 = new b.Placement(var7, var8, var29, var34, var35, false, var9, !var9, true);
      }

      return var12;
   }

   private static EnumFacing facing(BlockPos var0, BlockPos var1) {
      if (var0 != null && var1 != null) {
         for (EnumFacing var5 : EnumFacing.values()) {
            if (var0.func_177972_a(var5).equals(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static List<AxisAlignedBB> fallPath(Minecraft var0, EntityPlayerSP var1, int var2) {
      ArrayList var3 = new ArrayList();
      AxisAlignedBB var4 = var1.func_174813_aQ();
      double var5 = var1.field_70159_w;
      double var7 = var1.field_70181_x;
      double var9 = var1.field_70179_y;
      float var11 = var1.field_70702_br;
      float var12 = var1.field_70701_bs;
      float var13 = var1.func_70051_ag() ? 0.026F : 0.02F;
      float var14 = RotationManager.get().lastMoveYaw(var1.field_70177_z) * (float) Math.PI / 180.0F;
      float var15 = MathHelper.func_76126_a(var14);
      float var16 = MathHelper.func_76134_b(var14);

      for (int var17 = 0; var17 <= var2; var17++) {
         var3.add(var4);
         if (var17 == var2 || var4.field_72338_b < -4.0) {
            break;
         }

         float var18 = var11 * var11 + var12 * var12;
         if (var18 >= 1.0E-4F) {
            var18 = Math.max(1.0F, MathHelper.func_76129_c(var18));
            float var19 = var11 * var13 / var18;
            float var20 = var12 * var13 / var18;
            var5 += var19 * var16 - var20 * var15;
            var9 += var20 * var16 + var19 * var15;
         }

         Block var32 = var0.field_71441_e.func_180495_p(feetCell(var4)).func_177230_c();
         if (var32 == Blocks.field_150468_ap || var32 == Blocks.field_150395_bd) {
            var5 = MathHelper.func_151237_a(var5, -0.15, 0.15);
            var9 = MathHelper.func_151237_a(var9, -0.15, 0.15);
            if (var7 < -0.15) {
               var7 = -0.15;
            }

            if (var1.func_70093_af() && var7 < 0.0) {
               var7 = 0.0;
            }
         }

         List var33 = var0.field_71441_e.func_72945_a(var1, var4.func_72321_a(var5, var7, var9));
         double var21 = var7;

         for (AxisAlignedBB var24 : var33) {
            var21 = var24.func_72323_b(var4, var21);
         }

         var4 = var4.func_72317_d(0.0, var21, 0.0);
         double var34 = var5;

         for (AxisAlignedBB var26 : var33) {
            var34 = var26.func_72316_a(var4, var34);
         }

         var4 = var4.func_72317_d(var34, 0.0, 0.0);
         double var35 = var9;

         for (AxisAlignedBB var28 : var33) {
            var35 = var28.func_72322_c(var4, var35);
         }

         var4 = var4.func_72317_d(0.0, 0.0, var35);
         if (var7 < 0.0 && var21 != var7) {
            var3.add(var4);
            break;
         }

         if (var34 != var5) {
            var5 = 0.0;
         }

         if (var35 != var9) {
            var9 = 0.0;
         }

         var7 = (var7 - 0.08) * 0.98F;
         var5 *= 0.91;
         var9 *= 0.91;
      }

      return var3;
   }

   private static BlockPos feetCell(AxisAlignedBB var0) {
      return new BlockPos(
         MathHelper.func_76128_c((var0.field_72340_a + var0.field_72336_d) / 2.0),
         MathHelper.func_76128_c(var0.field_72338_b),
         MathHelper.func_76128_c((var0.field_72339_c + var0.field_72334_f) / 2.0)
      );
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

   private static boolean inPath(List<AxisAlignedBB> var0, int var1, BlockPos var2) {
      AxisAlignedBB var3 = cellBox(var2);

      for (int var4 = 0; var4 < var1 && var4 < var0.size(); var4++) {
         if (((AxisAlignedBB)var0.get(var4)).func_72326_a(var3)) {
            return true;
         }
      }

      return false;
   }

   private static AxisAlignedBB cellBox(BlockPos var0) {
      return new AxisAlignedBB(var0, var0.func_177982_a(1, 1, 1));
   }

   private static boolean clearOfPlates(AxisAlignedBB var0, BlockPos var1) {
      for (EnumFacing var5 : SIDES) {
         double var6 = var1.func_177958_n();
         double var8 = var1.func_177952_p();
         double var10 = var6 + 1.0;
         double var12 = var8 + 1.0;
         switch (var5) {
            case NORTH:
               var12 = var8 + 0.125;
               break;
            case SOUTH:
               var8 = var12 - 0.125;
               break;
            case WEST:
               var10 = var6 + 0.125;
               break;
            default:
               var6 = var10 - 0.125;
         }

         if (var0.func_72326_a(new AxisAlignedBB(var6, var1.func_177956_o(), var8, var10, var1.func_177956_o() + 1.0, var12))) {
            return false;
         }
      }

      return true;
   }

   private static Vec3 eyesSent(EntityPlayerSP var0) {
      return var0.func_174824_e(1.0F);
   }

   private b.Placement step(Minecraft var1, b.Placement var2, float var3, float var4) {
      float var5 = MathHelper.func_76142_g(var2.yaw - var3);
      float var6 = var2.pitch - var4;
      float var7 = Math.abs(var5) < 0.1F ? var3 : var3 + var5;
      float var8 = Math.abs(var6) < 0.1F ? var4 : var2.pitch;
      float var9 = Math.abs(var5) + Math.abs(var6);
      float var10 = this.maxRotationSpeed.getInt(180) * (1.0F - (float)Math.random() * 0.2F);
      if (var9 > var10 && var10 > 0.0F) {
         float var11 = var10 / var9;
         var7 = var3 + var5 * var11;
         var8 = var4 + var6 * var11;
      }

      float var16 = var1.field_71474_y.field_74341_c;
      var7 = AngleUtils.quantize(var7, var3, var16, true);
      var8 = AngleUtils.clampPitch(AngleUtils.quantize(var8, var4, var16, false));
      MovingObjectPosition var12 = trace(var1, eyesSent(var1.field_71439_g), var7, var8, false);
      boolean var13 = hits(var12, var2.against, var2.face);
      return new b.Placement(var2.against, var2.face, var13 ? var12.field_72307_f : var2.point, var7, var8, var13, var2.isLadder, var2.chain, var2.hold);
   }

   public static void beforeMovementPacket() {
      b var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var1.field_71439_g != null && var1.field_71441_e != null) {
         var0.afterMove(var1);
      }
   }

   public static void afterMovementPacket() {
   }

   private void afterMove(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var2.field_70737_aN > 0 && !var2.field_70122_E && !Knockback.hurtByEnvironment(var2)) {
         this.damagedInAir = true;
      }

      if (var2.field_70122_E) {
         if (this.wasInAir) {
            this.placed = 0;
            this.damagedInAir = false;
            this.clutching = false;
         }

         this.wasInAir = false;
      } else {
         this.wasInAir = true;
      }

      if (!this.clutching && this.previousSlot != -1) {
         setSlot(var1, this.previousSlot);
         this.previousSlot = -1;
      }
   }

   private void place(Minecraft var1, b.Placement var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      if (var2 != null && this.enabled.getBoolean() && RotationManager.get().isOwner(this)) {
         if (this.itemUseBlocked(var3)) {
            this.clutching = false;
         } else {
            BlockPos var4 = var2.spot();
            if (open(var1, var4)
               && (var2.isLadder || var2.chain || !inOrAboveYou(var3, var4))
               && (!var2.chain || !var3.func_174813_aQ().func_72326_a(cellBox(var4)))
               && support(var1, var2.against)
               && var2.onIt) {
               if (var2.isLadder ? this.equip(var1, true, true) : blockCount(var3) > 0 && this.equip(var1, false, var2.chain)) {
                  Vec3 var5 = var2.point;
                  boolean var6 = var1.field_71474_y.field_74312_F.func_151470_d()
                     || GameAccess.hittingBlock(var1.field_71442_b)
                     || GameAccess.blockDamage(var1.field_71442_b) > 0.0F;
                  stopMining(var1);
                  if (!var6) {
                     t.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
                     boolean var7 = var1.field_71442_b.func_178890_a(var3, var1.field_71441_e, var3.func_70694_bm(), var2.against, var2.face, var5);
                     if (var7) {
                        var3.func_71038_i();
                        this.placed++;
                        this.placedThisTick = true;
                        this.placedTick = this.tickId;
                        this.lastPlaced = var4;
                        this.lastAgainst = var2.against;
                        PlaceWatch.placed(S.d("g7AFT4INC5EvW3KlmEQbBD17JUKGVBJ5mxc=", -971157073), var4);
                        Recovered_35.notePlacedBlock();
                     }

                     if (this.debug.getBoolean()) {
                        float var8 = RotationManager.get().getSentYaw();
                        float var9 = RotationManager.get().getSentPitch();
                        MovingObjectPosition var10 = trace(var1, var3.func_174824_e(1.0F), var8, var9, true);
                        String var11 = var10 != null && var10.field_72313_a == MovingObjectType.BLOCK
                           ? var10.func_178782_a() + S.d("JXw=", -2097476300) + var10.field_178784_b
                           : S.d("TfxYGqgfhc0=", -1917645582);
                        chat(
                           String.format(
                              S.d(
                                 "+fgWyxVis912qeWEnrCqpLgBK4BrUIowep6QOsiBYSx9iOwlTRRqQGGvYwMhoVIKalzMXTWXvMwaiAO3FmXwRoUuTBMtchBEGsaqp9CoOiWJaIoiBV6rDBhDnM+qqiHr6xRqH+haWjynLWGQuRHV8ygGa8EZuJnT+hhiGrR/Z7ToXUnOKBkSFM0/zJctkEqTa3k6Q9EbgsdJi1LhZAi7dHCKIBaX7Se2xxxLZQoYJaszERIGwd5gZ8qKK7Bu8H8P8ONoCe1LZjyHzqfH3ajvhi05M5Xa7VJroRWyUU2qxfHbgJBs9qxyRjma",
                                 -1383189751
                              ),
                              this.tickId,
                              var4,
                              var2.face,
                              var7,
                              var2.yaw,
                              var2.pitch,
                              var8,
                              var9,
                              var11,
                              this.clutchingLastTick,
                              var3.field_70122_E,
                              var3.field_70181_x,
                              var1.field_71474_y.field_74314_A.func_151470_d()
                           )
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static void stopMining(Minecraft var0) {
      KeyBinding.func_74510_a(var0.field_71474_y.field_74312_F.func_151463_i(), false);
      if (GameAccess.hittingBlock(var0.field_71442_b)) {
         var0.field_71442_b.func_78767_c();
      }

      GameAccess.setBlockDamage(var0.field_71442_b, 0.0F);
      GameAccess.setHitDelay(var0.field_71442_b, 0);
   }

   private boolean equip(Minecraft var1, boolean var2, boolean var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      int var5 = var2 ? ladderSlot(var4) : biggestBlockSlot(var4);
      if (var5 < 0) {
         return false;
      }

      if (this.previousSlot == -1) {
         this.previousSlot = var4.field_71071_by.field_70461_c;
      }

      if (var3 || this.swapSlot.getBoolean()) {
         setSlot(var1, var5);
      }

      ItemStack var6 = var4.func_70694_bm();
      return var2 ? isLadder(var6) : buildingBlock(var6);
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.field_71439_g.field_71071_by.field_70461_c != var1) {
         var0.field_71439_g.field_71071_by.field_70461_c = var1;
         GameAccess.syncHeldItem(var0.field_71442_b);
      }
   }

   private static boolean inOrAboveYou(EntityPlayerSP var0, BlockPos var1) {
      AxisAlignedBB var2 = var0.func_174813_aQ();
      return var1.func_177956_o() >= MathHelper.func_76128_c(var2.field_72338_b)
         ? true
         : var2.func_72326_a(new AxisAlignedBB(var1, var1.func_177982_a(1, 1, 1)));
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
      switch (var1) {
         case WEST:
         case EAST:
            var8 = var0.func_177956_o() + var2;
            var10 = var0.func_177952_p() + var4;
            break;
         case UP:
         case DOWN:
            var6 = var0.func_177958_n() + var2;
            var10 = var0.func_177952_p() + var4;
            break;
         default:
            var6 = var0.func_177958_n() + var2;
            var8 = var0.func_177956_o() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   private static float[] angles(EntityPlayerSP var0, Vec3 var1, float var2) {
      Vec3 var3 = eyesSent(var0);
      double var4 = var1.field_72450_a - var3.field_72450_a;
      double var6 = var1.field_72448_b - var3.field_72448_b;
      double var8 = var1.field_72449_c - var3.field_72449_c;
      if (var4 * var4 + var6 * var6 + var8 * var8 > 20.25) {
         return null;
      }

      double var10 = var4 * var4 + var8 * var8;
      float var12 = var10 < 1.0E-8 ? var2 : var2 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F - var2);
      float var13 = MathHelper.func_76131_a((float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var10)))), -90.0F, 90.0F);
      return new float[]{var12, var13};
   }

   private static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3, boolean var4) {
      float var5 = MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -MathHelper.func_76134_b(-var3 * (float) (Math.PI / 180.0));
      float var8 = MathHelper.func_76126_a(-var3 * (float) (Math.PI / 180.0));
      Vec3 var9 = var1.func_72441_c(var6 * var7 * 4.5, var8 * 4.5, var5 * var7 * 4.5);
      return var0.field_71441_e.func_147447_a(var1, var9, false, var4, false);
   }

   private static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.field_72313_a == MovingObjectType.BLOCK && var1.equals(var0.func_178782_a()) && var0.field_178784_b == var2;
   }

   private static boolean placeable(ItemStack var0) {
      return isLadder(var0) || buildingBlock(var0);
   }

   private static int blockCount(EntityPlayerSP var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (buildingBlock(var3)) {
            var1 += var3.field_77994_a;
         }
      }

      return var1;
   }

   private static int biggestBlockSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (buildingBlock(var3) && (var1 < 0 || var3.field_77994_a > var0.field_71071_by.field_70462_a[var1].field_77994_a)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static int ladderSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.field_70462_a[var2];
         if (isLadder(var3) && (var1 < 0 || var3.field_77994_a > var0.field_71071_by.field_70462_a[var1].field_77994_a)) {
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

   private static boolean buildingBlock(ItemStack var0) {
      if (var0 != null && var0.field_77994_a > 0 && var0.func_77973_b() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.func_77973_b()).func_179223_d();
         return var1.func_149686_d()
            && var1.func_149688_o().func_76220_a()
            && !(var1 instanceof BlockTNT)
            && !(var1 instanceof BlockFalling)
            && !(var1 instanceof BlockContainer)
            && !(var1 instanceof BlockWorkbench);
      } else {
         return false;
      }
   }

   private static final class Placement {
      final BlockPos against;
      final EnumFacing face;
      final Vec3 point;
      final float yaw;
      final float pitch;
      final boolean onIt;
      final boolean isLadder;
      final boolean chain;
      final boolean hold;

      Placement(BlockPos var1, EnumFacing var2, Vec3 var3, float var4, float var5, boolean var6, boolean var7) {
         this(var1, var2, var3, var4, var5, var6, var7, false, false);
      }

      Placement(BlockPos var1, EnumFacing var2, Vec3 var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9) {
         this.against = var1;
         this.face = var2;
         this.point = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.onIt = var6;
         this.isLadder = var7;
         this.chain = var8;
         this.hold = var9;
      }

      BlockPos spot() {
         return this.against.func_177972_a(this.face);
      }
   }

   private static final class Prediction {
      private AxisAlignedBB box;
      private double motionX;
      private double motionY;
      private double motionZ;
      private boolean onGround;

      static b.Prediction of(EntityPlayerSP var0) {
         b.Prediction var1 = new b.Prediction();
         var1.box = var0.func_174813_aQ();
         var1.motionX = var0.field_70159_w;
         var1.motionY = var0.field_70181_x;
         var1.motionZ = var0.field_70179_y;
         var1.onGround = var0.field_70122_E;
         return var1;
      }

      boolean fallsFar(double var1) {
         double var3 = this.box.field_72338_b;
         boolean var5 = !this.onGround;

         for (int var6 = 0; var6 < 60; var6++) {
            this.tick();
            if (this.onGround) {
               if (var5 || Math.abs(this.motionX) + Math.abs(this.motionZ) < 0.003) {
                  return false;
               }
            } else {
               var5 = true;
               if (var3 - this.box.field_72338_b > var1 || this.box.field_72338_b < 0.0) {
                  return true;
               }
            }
         }

         return false;
      }

      Vec3 fallTo(double var1) {
         for (int var3 = 0; var3 < 20; var3++) {
            this.tick();
            if (this.box.field_72338_b < var1 - 2.0 || this.onGround) {
               break;
            }
         }

         return new Vec3(
            (this.box.field_72340_a + this.box.field_72336_d) / 2.0, this.box.field_72338_b, (this.box.field_72339_c + this.box.field_72334_f) / 2.0
         );
      }

      private void tick() {
         double var1 = this.onGround ? 0.546 : 0.91;
         this.motionY -= 0.08;
         double var3 = this.motionX;
         double var5 = this.motionY;
         double var7 = this.motionZ;
         List var9 = Minecraft.func_71410_x().field_71441_e.func_72945_a(Minecraft.func_71410_x().field_71439_g, this.box.func_72321_a(var3, var5, var7));

         for (AxisAlignedBB var11 : var9) {
            var5 = var11.func_72323_b(this.box, var5);
         }

         this.box = this.box.func_72317_d(0.0, var5, 0.0);

         for (AxisAlignedBB var14 : var9) {
            var3 = var14.func_72316_a(this.box, var3);
         }

         this.box = this.box.func_72317_d(var3, 0.0, 0.0);

         for (AxisAlignedBB var15 : var9) {
            var7 = var15.func_72322_c(this.box, var7);
         }

         this.box = this.box.func_72317_d(0.0, 0.0, var7);
         this.onGround = this.motionY != var5 && this.motionY < 0.0;
         if (this.motionX != var3) {
            this.motionX = 0.0;
         }

         if (this.motionY != var5) {
            this.motionY = 0.0;
         }

         if (this.motionZ != var7) {
            this.motionZ = 0.0;
         }

         this.motionY *= 0.98F;
         this.motionX *= var1;
         this.motionZ *= var1;
      }
   }

   private static final class Rescue {
      BlockPos wall;
      EnumFacing face;
      boolean ladder;
      int blocks;
      int ladderTick;
      double cost;

      private Rescue() {
      }
   }
}
