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

public final class g {
   public static final String CAT = S.d("A9cVu+pP2JNhossTbvFe85vzMb0Iwp9X", -1127340247);
   private static final double REACH = 4.5;
   private static final double[] POINTS = new double[]{0.5, 0.35, 0.65};
   private static final EnumFacing[] SIDES = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
   private static g instance;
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
   private g.Placement target;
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

   public g(Configuration var1) {
      Claims.register(this, 95, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.CLICKS ? g.this.clutching || g.this.returning : g.this.clutching;
         }
      });
      instance = this;

      for (String var5 : new String[]{
         S.d("XC7WatdqIWJIGA==", 802152885),
         S.d("5cos7fzla/6mQ9wF/cUmTxXyrgRp4eetdKo8Mm2Rk4w=", -1207912841),
         S.d("qXV7BvHiWmnUu7/HNCfelIzvfOc=", -1592560082),
         S.d("xgsdE0UnTeIsGNz02i2ProHHy+NVSOZxPeI=", -1137800997),
         S.d("K80YEQhXnWYFMvLJDY5naweDvGs=", -908791228),
         S.d("Miy2FcHKzSjRuNRg5YguHB0AlJUFJQ==", -1017732542),
         S.d("BWj+t5hzxGsLOphpwVKS2vxvCaBNPcHPv5Si4w==", 1101670776),
         S.d("Aca71nJC42bx7UrsmPatUc6lS6ExO6KTmuDwwoE56jeaTw==", -1038689371),
         S.d("/5DvTWhLlv7FmxCr5LN1P71+dUxcEgFKEWoyyzv6fVgnNAj2/2g=", -1013263398),
         S.d("8JlnZM8KeENZXUE4iXwiJJyP97La+w==", -172156606),
         S.d("cX0kP/2+mG152pbTbzCyioXNCgOb6y9TKLk=", 1905555733),
         S.d("vmd6jf+7vV6ny9445Qh0o7PW", 1663049005),
         S.d("ZZcboMQgng/jw7Cb08Gihvsqp3ZzK3LrXuVKTQ==", -1077911225),
         S.d("fs0ijyoPnptoIbBDnsQ+VtfCh9uUROEebI96JVHSlX/P6IqmX2M=", -2060229012),
         S.d("0UWJ6f9MIQOPR0zh0PO/QP8vxxjBeR1pOiU=", -1893220535),
         S.d("BhgMbY3rUFIHki0cW7bdz4xadxM=", 1504774972),
         S.d("8PljMs5SJ5Pd1gC6QL5VXnwz++T+WH0z", -1140075441),
         S.d("u1Ql4SdruIXdhyqVodMbGw7vRO+iiZPXoYNsCSpM+PmItgezrMkdJCAf", 1870050354),
         S.d("fHwvwCpq8voeHg==", 1043125000),
         S.d("jGR5aATvWhBRGTrUsCNHcA==", 8652620),
         S.d("/Vj1G3tWbupyx9ySydU8R4SEMvGHtkY0sJX+1mxC85CZ3lXcG7U=", -69707603),
         S.d("0oiJkFUkgVx3YczFNhfAbWEOKLKPXyKyOQF+fgEzOXCmorBW", -1133560519),
         S.d("Ii+o7enjSwDH3ck/564EPXjPJiY=", -938509160),
         S.d("PIfsV5cIzOBqFVXpUXnITw8FJH4pmZmwUdGaPWApM5cjWtFFjGM=", -1462298532),
         S.d("9e4XBRqr2nRyRMUYATBPk2N/sbZuVDhjag0=", 1671121754),
         S.d("q3/WVrOoJneppV2E0IC38iAZdEt+QAXmzjm7+DljBzhhrA==", 2004046927),
         S.d("vE6w/Uh5CsnMJBl1la7URUCyoFM=", 1669206131),
         S.d("QLT0uXSV/LJ785yVkE7lwCTbxvs+XxEh04qKZGFUfDaD9g==", 12170754),
         S.d("o/9eym/daY7ZoN+oj1/GZy0ocrAq1fu+9st3W1yG6MwPx6fL", 2062002702),
         S.d("coyS1EOi0UB4SFcMqXrfOaRYccKXMgyFHzmQ3D83", -425822308),
         S.d("U60tXrpTbahoNo1OT/bZnwgLuHipaRIgJkj8rterzpdfJ3pb", -877833103),
         S.d("/FqOi0o7+Yf9bEW9CC5IyMcDeJrTDwzEwg4OMRCtBrCv1Fgq8p0hZgUV", -268193594)
      }) {
         var1.getCategory(S.d("+Wutf17xpaEFECbO6ZLp+YJ68QJ+fLJF", 1538946823)).remove(var5);
      }

      this.enabled = var1.get(
         S.d("Fib7351PxAGn1iIjc7BVHC2fZ6TvSKtI", 11133718),
         S.d("ucdQtFmAh/OAkQOf5N4=", -1676471514),
         false,
         S.d("dns+nELt01KWbHHJdalz0iaFAZDY9PErmitszco3+DR9RUcEDRjxMyNL4Ufndy9qSrasak57Omv0xxAvmIh7gq3KKOKYGyYpZ+ZtURSz", -547238996)
      );
      this.fov = var1.get(
         S.d("QtyzOL30Ub6e0DOSyvrkuSCPSpy0tcoC", 826479880),
         S.d("IJzvci0M", -1231595974),
         360,
         S.d(
            "lh20zABFfAosCIYUjoMIpqycVBGx2nVjSj/HZQk6J5Ffz7EplzZsSjFRiE/rcb8TAjhfRqTr3ezIpaNXOn/OO9EEJNCatrac7mqWEB8Fqz03zzGLv6SGSHC+ayASz49CMRUN1KzoAhh5Wn3kvdspSu1b+hkE0vQsq47y5In97Ua4c7JMZg/+Kp75faEPoe5SCSpfAqWLfAawHWH0+rck8GSblLzr9FHCfNvmJNMK8X5w+zJC9OywXRaC0cU9IOrkxz/7mrv2XbVcIwhnlvlWA9Hzc06Pf0ohlBoCpj25",
            1974206856
         ),
         1,
         360
      );
      this.maxRotationSpeed = var1.get(
         S.d("MQKxx45djfjVovydz90DeflTvIR6lnUB", 1318705938),
         S.d("lJC9vn4+Dq1xrznzmfoeCPgV1ITuhbfn8EYbP75mAzrTsaYK", -1442390108),
         180,
         S.d("nV/ynxCZXqi+Uqd9zLICuF3sFFwMIMJG5r0DGRtI2xie6SU3MognDIIS6DGlPaudkpEDGv8SHJ1Ln1HgP+0W5bN2jGA=", -564789000),
         1,
         180
      );
      this.minimumFall = var1.get(
         S.d("9O/n9TjQb+bRbZEKlHz8A/hAD0g4O/qK", 487054037),
         S.d("xM7U0npqQMhMrb4nv3oJ4oCMV2sRNgqU", -286163780),
         4,
         S.d(
            "ykNgPfMPRKi+B2aWHAyLFoKKnIN4JvhAqi9/S+1FQ4BbODOQlLfjojAc+0/WHXH85KyiaFMuv8VWPxg80u9Vtp1eHZugrcphW7oJ3KaotoddW4/Vx7jzts5bBhB91/I3GwLLLPJWh8ZOZgKl",
            -1989180485
         ),
         1,
         20
      );
      this.ladder = var1.get(
         S.d("Cpd108kiSEyamHPi1ra+qcwGUEfN2TcS", 563399662),
         S.d("owHoNFaPOJMpkQUC", -1096755533),
         false,
         S.d(
            "+V41kvQlQO+yQt7wy0gjbziWOW2O19+ozLq9l7cfDk74X8U7j/HLD/Bi7GZtS1LJZ7+OU+vrkoBExObFjfbslvbAM5f6/NZPLO6en8YdknmoWQUaXE9R4Ri3625Ju4k1tbMZ4pv/ijHMJFi8ldIfOePguYezkPysXlC3zWhyLX+IwWJVqQED3S15ccsqT1HE4KF6TYlMin4vq2xXKZmEpHExwDwX26hoRQpe4/4HLrJqgE0xGrQc4ngSB12Y+DtvP9gmPNH4mY50Gf9ht4H+0k+nwL+s24L+wITSiaZq71XZ45HcfSCrDIWZ",
            1908391213
         )
      );
      this.swapSlot = var1.get(
         S.d("5T4aVakvwBgcgSJasCTU7biyKReuzqBl", -1211638715),
         S.d("xeUN7sU3+23zLhAjHEJjHupL", 2004119513),
         true,
         S.d("uwAAVRqtCPBmfPXv9FxlDPs61bDIR0tpHsZWD/EKYOc4bgfvE7eaK/OdqVQ/hATChN7QRQviLlOHsnkRv5NCCfMdD6SIPDiNn3dhPg10keGc7esUT8zI1Yrmoa7OHw==", -139338344)
      );
      this.holdingBlocks = var1.get(
         S.d("QFkoSL0AObnPnOv5ERBmxEa4bo/Yx8jf", -1025294792),
         S.d("BHNJ70CXoZy00lNTzcKqkupLwww4Jr6jqxp2yw==", 899897166),
         true,
         S.d("XJNZH+SQf1lK7GFD7rdAdO0iEHoMQqUP/TOeDLtVLwich1oNvTIfKXFvIAD1C3QFvMb7yWZZRGT8WA0v1OC4JzhqRjq2oiPGExDtNPWW8zLv3x9SQSjtwxQXz9A=", 1140789320)
      );
      this.damaged = var1.get(
         S.d("MKYnwLMvYlN59+3qtNFka7YC2VdabNjI", 1729175404),
         S.d("rhKSYX6aV/qHZYXbejo=", 811315925),
         false,
         S.d("0JkmJ5S6SljtDNyEzoxGAC/GQlRi1J4ICeF5pmjHIchahos4ctAIQnJkZOWQLFkaHxDC6rq7juM=", -588765375)
      );
      this.inAir = var1.get(
         S.d("JCsmwfHT/sxBlf+MaX94eRDEUVmZbIsb", 343035282),
         S.d("0yNAXylEZvtc/COC", -1983188885),
         true,
         S.d("g3At5KjpLHgf293AFlpcfDpgMG/E+Mv3m/AAHEcq6mtDxZPXnDS3b3Tqk/Q=", -723598280)
      );
      this.holdingRightClick = var1.get(
         S.d("CkWUKsw2+JFozHVrK7jtN8QsCSoluAu+", 242533480),
         S.d("/cfz0ln2K5FhoQjGgfDa173o9r82PfAZY3sa7P/KJ3IuTe4LDNg=", 516162057),
         false,
         S.d("/wAlODZNsBoBQh0aer3S9M7/FYhXxJDa33wEqJveMxj+bCPh9DCzErvUXl2bUUqXGyE0hc/IgyfJ7pEG8t6XWQ==", -862777264)
      );
      this.instantOnJump = var1.get(
         S.d("qZUm0Y3JONjONJczoKQvOt5kvcOX7tYU", -1741835233),
         S.d("1SkdDo/8wWS862O9Cv7AaxzIEJOXdz7P3IrH/i4i", 1138590387),
         true,
         S.d(
            "rCpmhiIPb8xEcX4FO8oVOFvo+ZJ55cVLtZ7CGdYlLbtEJ/TNtzVEqDq8cJrEynZsD62Smi7JzsLzyUrdv6adUn9zSA8FUH7whsrGVd1l0MfKtUlrbCiGBELI2oyYqOeai+w51bsj7lk5IGnZyTP70Ng4vCFNU9FwL3nWK6kOPX8jfSmkUzryWqN6lsaqBoHTkqJ11SBsig1cvTRsRnBC3FOULs95VAePMDuFPeOl9Ob/XacP1Sa04knYabjVwcd7rD/0RTJqT1Rcrpl80ilXS7a3ownugqoxvu9zx1Fdkfk2z+hET86EOtYpaFfNEhQvPeAt+jUJ6P0aQJyZDl5gA/66tfoAoNppsh8JIUCWZqU8CnOudBrlE0u8nG5RnzWWyzzFsl0c7HJzOVcuxZGXmBmvTWdLpDD3VJ5V81D6MrJjPTqHL7aNOoEcwvbjQhj9q3eZbGW6XxE/v0VFa4VUgg4qXVsODwT8WdhamwhPJbwjyRdGhXR1l5xBTyZDA2HxCsGBKpPWByetzr5uAfmJGQCCyGZen2ucqlLpWg==",
            -1399251345
         )
      );
      this.simulateFuture = var1.get(
         S.d("5VITCH+yRld7c9oGoVmbkjBIneJC8quS", -1277116497),
         S.d("RXpaNc0LYmUstDGcebR/NwimeLuGYhQ8SiWNAN+k/0FxOKU8++iZ5JVk9HDx8fLG", -294498197),
         true,
         S.d(
            "TVEAkwIOcOKmbI+mEfuJlHP/6E/J0UfDgPOJuARBLdL56U8g61yO6U4DJ+IwOKbkBsx8MHferq3qadiSn8i1pMQmr1UM7PSJbcJ+0bdNrBpMqdU3hu2MlmrHnb68R7WEkh6OvyuU2s830oB6nfxHoyXwoZ73UJpIDPZz9nXm/EqN6Wk2lzbVLF9oNEWdsioUqI8=",
            -246988873
         )
      );
      var1.getCategory(S.d("p4PwyuJJKWTCL2qT7sbxvGAhEBFd6xqz", -1586931288)).remove(S.d("N0yfL+StiCyXBQ==", 451692450));
      this.debug = Property.alwaysOff(S.d("eVqjMJbv5cds/w==", -1254159374));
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
      g var0 = instance;
      return var0 != null && (var0.clutching || var0.returning);
   }

   public static boolean holdsClicks() {
      g var0 = instance;
      return var0 != null && var0.holdClicks;
   }

   public static boolean blocksLeftClick() {
      g var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      return var0 != null && var0.clutching && var1.thePlayer != null && !var1.thePlayer.onGround;
   }

   public static void steerPlacement(Minecraft var0) {
      g var1 = instance;
      if (var1 != null && var1.clutching && var0.thePlayer != null) {
         g.Placement var2 = var1.target;
         if (var2 != null && var2.point != null) {
            var0.objectMouseOver = new MovingObjectPosition(var2.point, var2.face, var2.against);
            var1.steerTick = var1.tickId;
            var1.steerSpot = var2.spot();
         }
      }
   }

   public static boolean forcesLook() {
      g var0 = instance;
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
         Minecraft var2 = Minecraft.getMinecraft();
         float var3 = var2.thePlayer != null ? var2.thePlayer.rotationYaw : 0.0F;
         float var4 = var2.thePlayer != null ? var2.thePlayer.rotationPitch : 0.0F;
         chat(
            String.format(
               S.d(
                  "l3yyM7Naw6mx/u+r3k70LYSWVtHLGPht8AwwPpGmJYpEaWZuiHDnW3YMBlkKYz0GlSFIJE+2G10LB0G/cIZD79Uet6P5Y3xfmh77Eef0sfDZEeQ2hCzWT6G2H0GnPQzJVy8LZEaUgS31IDwvVqRhHWH4U0D69foZBp3MWK/hj0lJCbCGOSaN/f1gSV1+VdBM9XQ/gQ==",
                  1882221817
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
      g var1 = instance;
      if (var1 != null && var1.debug.getBoolean() && var0 instanceof S08PacketPlayerPosLook) {
         Minecraft var2 = Minecraft.getMinecraft();
         EntityPlayerSP var3 = var2.thePlayer;
         if (var3 != null) {
            S08PacketPlayerPosLook var4 = (S08PacketPlayerPosLook)var0;
            double var5 = var4.getX() - var3.posX;
            double var7 = var4.getY() - var3.posY;
            double var9 = var4.getZ() - var3.posZ;
            double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            double var13 = Math.sqrt(var4.getX() * var4.getX() + var4.getY() * var4.getY() + var4.getZ() * var4.getZ());
            double var15 = Math.min(var11, var13);
            if (!(var15 < 0.3)) {
               chat(
                  String.format(
                     S.d(
                        "ZF6WISt2U7ITHFrFqwACbwqnF7XHwUuZZPs9jXAIDjl+9RzVneuyCmfyCWxX341dxKH1PlPWWueIup+VeBkmbsRYrkLBlDUhSXX/palilNEse2VnmS7RwkNMJetgvrrR0uos0EWHKHSKbJp6JYcDA/XEmeIUcyu3m+JGVjJ4W+Uxl1XXBDOIfcym2yqrBlkdglAgcIxbyMyfps5u5T/UVWohv/GP++wftkTw5tdNWrVRMkrbAKiUCeb/",
                        -2147375183
                     ),
                     var1.tickId,
                     var15,
                     var1.placedTick,
                     var1.tickId - var1.placedTick,
                     var1.clutching,
                     var1.returning,
                     var3.motionY,
                     var3.onGround
                  )
               );
            }
         }
      }
   }

   public static void noteBlockChange(Object var0) {
      g var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null && var1.tickId - var1.placedTick <= 20) {
            if (var0 instanceof S23PacketBlockChange) {
               S23PacketBlockChange var3 = (S23PacketBlockChange)var0;
               var1.logBlockChange(var2, var3.getBlockPosition(), var3.getBlockState());
            } else if (var0 instanceof S22PacketMultiBlockChange) {
               S22PacketMultiBlockChange var9 = (S22PacketMultiBlockChange)var0;
               BlockUpdateData[] var4 = var9.getChangedBlocks();
               if (var4 != null) {
                  for (BlockUpdateData var8 : var4) {
                     var1.logBlockChange(var2, var8.getPos(), var8.getBlockState());
                  }
               }
            }
         }
      }
   }

   private void logBlockChange(Minecraft var1, BlockPos var2, IBlockState var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      double var5 = var4.posX - (var2.getX() + 0.5);
      double var7 = var4.posY - (var2.getY() + 0.5);
      double var9 = var4.posZ - (var2.getZ() + 0.5);
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      boolean var13 = var3 == null || var3.getBlock() == Blocks.air;
      boolean var14 = var2.equals(this.lastPlaced);
      if (var14 || var13 && var11 <= 4.0) {
         chat(
            String.format(
               S.d(
                  "UC+3tvIchM+J8jUg61Gcn78I+MTLUcMXhdNmhDJyWUuRN+DFA44+IHcwX5Sog0JPUqlw9IVXMVPxOWY55M3HGzfTTOSoOk0yxMNozu5d7ezkt5V/S08zHbqT4HtpDiE2nfTZ0bYwUu51NJ+TKR65J/sYeRbOtoYh+LimR8MVsZ4rB9c2FVo55fpwfxw=",
                  67819431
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
      g var0 = instance;
      if (var0 != null) {
         var0.lastUserRmbTick = var0.tickId;
         if (var0.debug.getBoolean()) {
            Minecraft var1 = Minecraft.getMinecraft();
            EntityPlayerSP var2 = var1.thePlayer;
            RotationManager var3 = RotationManager.get();
            chat(
               String.format(
                  S.d(
                     "6KsDiY5OW2cPbpNCk1wTEqIpXuGRzzvnN6ZKn/rhRvat1Ne49P+c1+y7Zebp2zYbAZ1V3mC9FASx/aO5caW1zM1+g8pm9ViHIvLyVDI2ADclzvU9xssFiPtygfLiGMptrFKGEta9KZJpaIbsvMQzFcQYnSGI5i3T1QfcG9yfyuL+j+doIc9VX9Yet4+eFF+Aw/M9a6rmkLA+MR9HcLihOZdoFb+nIMVdQ6M43JlIQ+Gksn2YOWcl2iwWd074NV+8LzVTZyQSWmL0NnKmrhbv7td0eIgVlr3prftb9Tx8XAWKCnqslHRoMbVRm3WC0AzRIbCwaAGa/dXwbScLAKI7HGHQknSFZYzVcymeDAc3DjwU8kko",
                     -1170780013
                  ),
                  var0.tickId,
                  var0.clutching,
                  var0.returning,
                  var0.steerTick == var0.tickId,
                  describeMouseOver(),
                  var2 != null && var2.onGround,
                  var2 != null ? var2.motionY : 0.0,
                  var1.gameSettings.keyBindJump.isKeyDown(),
                  var3.spoofedLastPacket(),
                  var3.getSentYaw(),
                  var3.getSentPitch(),
                  var2 != null ? var2.rotationYaw : 0.0F,
                  var2 != null ? var2.rotationPitch : 0.0F
               )
            );
         }
      }
   }

   public static void noteRightClickBlocked(String var0) {
      g var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         chat(
            String.format(
               S.d(
                  "ITspJ7FGmL3whx3Ba4l8iddPFSj+mDBVQhwCVP6xbL1PShfB4h2Pbp6DDB7/ZF/+IGQYuwcHnljE6mHmv0kZ2rtmSyNSxypfLQXBemOmaakvbNhqixgerX9kzJrJnWIM/q9Wn0CWUjlstseuhdM7WbzWNec=",
                  -1857422739
               ),
               var1.tickId,
               var0,
               var1.clutching,
               var1.returning,
               var1.target != null ? var1.target.spot() : S.d("qP4/juox0i8=", 272804816)
            )
         );
      }
   }

   private static void log(String var0) {
      System.out.println(S.d("FI4W4i1WhEdKk+E6SMXWUv4V5sRinIePNk1x6Q==", -1521492536) + var0);
   }

   private static void chat(String var0) {
      g var1 = instance;
      if (var1 != null && var1.debug.getBoolean()) {
         System.out.println(S.d("VH332FaUaSo6VKejLQ5E/RTtAzYsvHbfc/CT7Q==", -1977459063) + var0);
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null) {
            var2.thePlayer.addChatMessage(new ChatComponentText(S.d("qEQ2YkVL+IL1UP9O414LxwxBOZ9Ukv8UNxw=", 1972757817) + var0));
         }
      }
   }

   private static String describeMouseOver() {
      MovingObjectPosition var0 = Minecraft.getMinecraft().objectMouseOver;
      if (var0 == null) {
         return S.d("px+u++zpQ6c=", -635987444);
      } else {
         return var0.typeOfHit != MovingObjectType.BLOCK ? String.valueOf(var0.typeOfHit) : var0.getBlockPos() + S.d("FOo=", 19479804) + var0.sideHit;
      }
   }

   public static boolean placedThisTick() {
      g var0 = instance;
      return var0 != null && var0.placedThisTick;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && var2.theWorld != null) {
         EntityPlayerSP var3 = var2.thePlayer;
         this.noteKnockback(var3);
         this.clutching = false;
         this.returning = false;
         if (this.enabled.getBoolean()
            && var2.currentScreen == null
            && !Recovered_1h.isFrozen()
            && !Claims.blocked(this, Claims.Resource.LOOK)
            && !Claims.blocked(this, Claims.Resource.SLOT)
            && !Mods.on(Recovered_1f.class)) {
            float var4 = RotationManager.get().getSentYaw();
            float var5 = RotationManager.get().getSentPitch();
            if (!this.canStart(var2)) {
               this.target = null;
               this.afterClutch(var2, var3);
            } else {
               g.Placement var6 = blockCount(var3) > 0 ? this.clutchAim(var2, var4, var5) : null;
               if (this.ladder.getBoolean() && ladderSlot(var3) >= 0 && !this.catchesFall(var3, var6)) {
                  g.Placement var7 = this.rescue(var2, var4, var5);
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
                              "dNjH93oIlOzmv8YNNlegahF/8QOknGkUBm0vDSz3vFr68RwkN5ufqVvCPU94j79OCG0k4OfSRctJ/sZKYrhTNxJRT3sPlBRQ6984f3Ls3zOo0Sb71euipP0E8z92NpQH4DZwZngRqfo=",
                              -1602466556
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
                     j.ensurePlaced();
                     this.clutchPhaseLeft = 10;
                     if (!this.target.hold) {
                        if (!this.target.onIt) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "u6s30adGhKpCqq/6P/ysh3u2gddbsVaj6cNH1U8pz8QhTSQJ+vOOqFAWzxuT/JaTrcWKreT9eZ1VWSCT84J45iy5PhvqtvFPxWVG3g53i7VMuCrqKU7LER4fliztytopw6LOXuruVm3s7Q==",
                                       -166105410
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    this.clutchingLastTick,
                                    this.returningLastTick
                                 )
                              );
                           }
                        } else if (var3.onGround && var2.gameSettings.keyBindJump.isKeyDown()) {
                           if (this.debug.getBoolean()) {
                              chat(
                                 String.format(
                                    S.d(
                                       "lalzZB2D9xqW4uK+mELPQAi7BQd9e9GLLogUFmWS0n1jRo+XtlfaCYd0P+LcCYwwKO3SRbO8Sb2ymlULK5jLcrS07IKGCHoHtiOzRYvcWk4S08vqo4676/S3rRmF2BOvpCtI0KS4YqnjjC6+swTq2nDvs8DAhI/JFP6+fMAe",
                                       -1720370208
                                    ),
                                    this.tickId,
                                    this.target.spot(),
                                    var3.motionY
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
            && var2.onGround
            && this.clutchPhaseLeft > 0
            && w.physicallyDown(var1.gameSettings.keyBindJump.getKeyCode())) {
            if (var3.aim(this, 10, var3.getSentYaw(), var3.getSentPitch(), true)) {
               this.returning = true;
               j.ensurePlaced();
            }

            if (this.debug.getBoolean()) {
               chat(
                  String.format(
                     S.d(
                        "qgFh9OjGjNztDt7TOK+25UG7W7cJZj6+SQF3WFqP4+dFQTKluAynw4gueocEFPZEPV1Mty1Nbh+dp6h4XTmDWiUCSl/AEnt8sx0jToraSntSJoDOd0LFZYGkq6PeUjfMf7aAAnI2fs7Q2hEalCo=",
                        -702675507
                     ),
                     this.tickId,
                     var3.getSentYaw(),
                     var3.getSentPitch(),
                     var2.onGround,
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
                  j.ensurePlaced();
               }
            } else {
               float var6 = 1.0F / this.returnLeft--;
               float var7 = var4 + (var2.rotationYaw - var4) * var6;
               float var8 = var5 + (var2.rotationPitch - var5) * var6;
               if (this.returnLeft > 0 && var3.aim(this, 10, var7, var8, true)) {
                  this.returning = true;
                  j.ensurePlaced();
               }
            }
         }
      }
   }

   private void noteKnockback(EntityPlayerSP var1) {
      if (var1.hurtTime > this.previousHurtTime && !Knockback.hurtByEnvironment(var1)) {
         this.knockbackTicks = 30;
         this.knockbackAirborne = false;
      } else if (this.knockbackTicks > 0) {
         this.knockbackTicks--;
         if (!var1.onGround) {
            this.knockbackAirborne = true;
         } else if (this.knockbackAirborne && !slidingBack(var1)) {
            this.knockbackTicks = 0;
         }
      }

      this.previousHurtTime = var1.hurtTime;
   }

   private static boolean slidingBack(EntityPlayerSP var0) {
      double var1 = var0.motionX * var0.motionX + var0.motionZ * var0.motionZ;
      if (var1 < 0.0025) {
         return false;
      }

      float var3 = var0.rotationYaw * (float) Math.PI / 180.0F;
      double var4 = -MathHelper.sin(var3);
      double var6 = MathHelper.cos(var3);
      return var0.motionX * var4 + var0.motionZ * var6 < 0.0;
   }

   private boolean canStart(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.itemUseBlocked(var2)) {
         return false;
      }

      if (var2.isInWater() || var2.isInLava()) {
         return false;
      }

      if (this.inAir.getBoolean() && var2.onGround) {
         return false;
      }

      if (this.holdingRightClick.getBoolean() && !Mouse.isButtonDown(1)) {
         return false;
      }

      boolean var3 = this.knockbackTicks > 0;
      if (this.damaged.getBoolean() && !this.damagedInAir && !var3) {
         return false;
      }

      if (!this.swapSlot.getBoolean() && this.holdingBlocks.getBoolean() && !placeable(var2.getHeldItem())) {
         return false;
      }

      if (blockCount(var2) > 0 || this.ladder.getBoolean() && ladderSlot(var2) >= 0) {
         if (var3) {
            return g.Prediction.of(var2).fallsFar(this.minimumFall.getInt(4));
         } else if (!(var2.motionY >= 0.0) && !this.landsSoon(var1)) {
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
      if (this.useCooldownTick != var1.ticksExisted) {
         this.useCooldownTick = var1.ticksExisted;
         if (var1.isUsingItem() || var1.isBlocking()) {
            this.useCooldown = 3;
         } else if (this.useCooldown > 0) {
            this.useCooldown--;
         }
      }

      return var1.isUsingItem() || var1.isBlocking() || this.useCooldown > 0;
   }

   private static int fallToGround(Minecraft var0) {
      EntityPlayerSP var1 = var0.thePlayer;
      int var2 = MathHelper.floor_double(var1.posX);
      int var3 = MathHelper.floor_double(var1.posZ);
      int var4 = MathHelper.floor_double(var1.posY) - 1;

      for (int var5 = var4; var5 >= 0; var5--) {
         Block var6 = var0.theWorld.getBlockState(new BlockPos(var2, var5, var3)).getBlock();
         if (var6.getMaterial() != Material.air && !(var6 instanceof BlockLiquid)) {
            return var4 - var5;
         }
      }

      return -1;
   }

   private boolean landsSoon(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      double var3 = var2.posY;
      double var5 = var2.motionY;

      for (int var7 = 1; var7 <= 8; var7++) {
         double var8 = var2.posX + var2.motionX * var7;
         double var10 = var2.posZ + var2.motionZ * var7;
         var3 += var5;
         var5 = (var5 - 0.08) * 0.98;
         BlockPos var12 = new BlockPos(MathHelper.floor_double(var8), MathHelper.floor_double(var3) - 1, MathHelper.floor_double(var10));
         if (var12.equals(this.lastPlaced) || landing(var1, var12)) {
            return true;
         }
      }

      return false;
   }

   private static boolean landing(Minecraft var0, BlockPos var1) {
      Block var2 = var0.theWorld.getBlockState(var1).getBlock();
      return var2.getMaterial() != Material.air && !(var2 instanceof BlockLiquid) && !var2.isReplaceable(var0.theWorld, var1);
   }

   private g.Placement clutchAim(Minecraft var1, float var2, float var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      Vec3 var5 = new Vec3(var4.posX, var4.posY, var4.posZ);
      Vec3 var6 = this.simulateFuture.getBoolean() ? g.Prediction.of(var4).fallTo(var5.yCoord) : var5;
      int var7 = MathHelper.floor_double(var5.xCoord);
      int var8 = MathHelper.floor_double(var5.yCoord);
      int var9 = MathHelper.floor_double(var5.zCoord);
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
      ItemStack var18 = this.swapSlot.getBoolean() && var17 >= 0 ? var4.inventory.mainInventory[var17] : var4.getHeldItem();

      for (Object[] var20 : var10) {
         BlockPos var21 = (BlockPos)var20[1];
         g.Placement var16 = this.bestRotation(var1, var18, var21, underYou(var21, var5), var2, var3);
         if (var16 != null) {
            return var16;
         }
      }

      return null;
   }

   private g.Placement bestRotation(Minecraft var1, ItemStack var2, BlockPos var3, boolean var4, float var5, float var6) {
      EntityPlayerSP var7 = var1.thePlayer;
      Vec3 var8 = eyesSent(var7);
      boolean var9 = Math.abs(var8.zCoord - (var3.getZ() + 1)) < Math.abs(var8.zCoord - var3.getZ());
      boolean var10 = Math.abs(var8.xCoord - (var3.getX() + 1)) < Math.abs(var8.xCoord - var3.getX());
      double var11 = 0.020000000000000004;
      int var13 = (int)Math.round(5.0);
      ArrayList var14 = new ArrayList();
      var14.add(new float[]{0.0F, var5, var6});

      for (int var15 = 0; var15 <= var13; var15++) {
         double var16 = clamp01(var15 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);

         for (int var18 = 0; var18 <= var13; var18++) {
            double var19 = clamp01(var18 * 0.2 + (Math.random() * 2.0 - 1.0) * var11);
            if (var4) {
               addLook(var14, var8, var3.getX() + var19, var3.getY() + 1 - 0.05, var3.getZ() + var16, var5, var6);
            }

            addLook(var14, var8, var3.getX() + var19, var3.getY() + var16, var9 ? var3.getZ() + 1 - 0.05 : var3.getZ() + 0.05, var5, var6);
            addLook(var14, var8, var10 ? var3.getX() + 1 - 0.05 : var3.getX() + 0.05, var3.getY() + var16, var3.getZ() + var19, var5, var6);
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
            if (var23 != null && var23.typeOfHit == MovingObjectType.BLOCK && var3.equals(var23.getBlockPos())) {
               EnumFacing var24 = var23.sideHit;
               if (var24 != EnumFacing.DOWN
                  && (var24 != EnumFacing.UP || var4)
                  && var2 != null
                  && var2.getItem() instanceof ItemBlock
                  && ((ItemBlock)var2.getItem()).canPlaceBlockOnSide(var1.theWorld, var3, var24, var7, var2)) {
                  return new g.Placement(var3, var24, var23.hitVec, var17[1], var17[2], true, false);
               }
            }
         }
      }

      return null;
   }

   private static void addLook(List<float[]> var0, Vec3 var1, double var2, double var4, double var6, float var8, float var9) {
      double var10 = var2 - var1.xCoord;
      double var12 = var4 - var1.yCoord;
      double var14 = var6 - var1.zCoord;
      float var16 = var8 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var14, var10)) - 90.0F - var8);
      float var17 = MathHelper.clamp_float((float)(-Math.toDegrees(Math.atan2(var12, Math.sqrt(var10 * var10 + var14 * var14)))), -90.0F, 90.0F);
      float var18 = Math.abs(var16 - var8) + Math.abs(var17 - var9);
      var0.add(new float[]{var18, var16, var17});
   }

   private static boolean underYou(BlockPos var0, Vec3 var1) {
      if (var0.getY() >= MathHelper.floor_double(var1.yCoord)) {
         return false;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = MathHelper.floor_double(var1.xCoord + (var2 % 2 == 0 ? -0.3 : 0.3));
         int var4 = MathHelper.floor_double(var1.zCoord + (var2 < 2 ? -0.3 : 0.3));
         if (var0.getX() == var3 && var0.getZ() == var4) {
            return true;
         }
      }

      return false;
   }

   private boolean catchesFall(EntityPlayerSP var1, g.Placement var2) {
      return var2 != null && underYou(var2.spot(), new Vec3(var1.posX, var1.posY, var1.posZ));
   }

   private static double distToBlock(Vec3 var0, BlockPos var1) {
      double var2 = Math.max(Math.max(var1.getX() - var0.xCoord, 0.0), var0.xCoord - (var1.getX() + 1));
      double var4 = Math.max(Math.max(var1.getY() - var0.yCoord, 0.0), var0.yCoord - (var1.getY() + 1));
      double var6 = Math.max(Math.max(var1.getZ() - var0.zCoord, 0.0), var0.zCoord - (var1.getZ() + 1));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static double clamp01(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   private g.Placement rescue(Minecraft var1, float var2, float var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      int var5 = biggestBlockSlot(var4);
      int var6 = blockCount(var4);
      boolean var7 = var5 >= 0 && ((ItemBlock)var4.inventory.mainInventory[var5].getItem()).getBlock().isNormalCube();
      List var8 = fallPath(var1, var4, 14);
      float var9 = var4.getEyeHeight();
      HashMap var10 = new HashMap();
      HashMap var11 = new HashMap();
      HashMap var12 = new HashMap();
      ArrayList var13 = new ArrayList();
      BlockPos var14 = new BlockPos(var4.posX, var4.posY + var9, var4.posZ);

      for (int var15 = -6; var15 <= 6; var15++) {
         for (int var16 = -8; var16 <= 3; var16++) {
            for (int var17 = -6; var17 <= 6; var17++) {
               BlockPos var18 = var14.add(var15, var16, var17);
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
                  BlockPos var26 = var20.offset(var25);
                  if (!var10.containsKey(var26)
                     && var26.getY() >= 0
                     && var26.getY() <= 255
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
         if (var38 <= 0 || !(var40.minY >= ((AxisAlignedBB)var8.get(var38 - 1)).minY)) {
            BlockPos var42 = feetCell(var40);
            if (var36.add(var42) && var42.getY() >= 0) {
               BlockPos var44 = var42.down();
               if (var38 >= 1 && var10.containsKey(var44) && (Integer)var11.get(var44) > 0 && (Integer)var10.get(var44) <= var38 + 1) {
                  g.Rescue var45 = new g.Rescue();
                  var45.wall = var44;
                  var45.blocks = (Integer)var11.get(var44);
                  var45.cost = var38 + var45.blocks * 3.0 - 1.0;
                  var34.add(var45);
               }

               if (open(var1, var42)) {
                  for (EnumFacing var49 : SIDES) {
                     BlockPos var50 = var42.offset(var49);
                     EnumFacing var27 = var49.getOpposite();
                     int var28;
                     int var29;
                     if (support(var1, var50) && var1.theWorld.getBlockState(var50).getBlock().isNormalCube()) {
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
                        g.Rescue var31 = new g.Rescue();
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

      Collections.sort(var34, new Comparator<g.Rescue>() {
         public int compare(g.Rescue var1, g.Rescue var2x) {
            return Double.compare(var1.cost, var2x.cost);
         }
      });

      for (g.Rescue var41 : var34) {
         g.Placement var43 = this.firstClick(var1, var41, var10, var12, var2, var3);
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

   private g.Placement firstClick(Minecraft var1, g.Rescue var2, Map<BlockPos, Integer> var3, Map<BlockPos, BlockPos> var4, float var5, float var6) {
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

      EntityPlayerSP var28 = var1.thePlayer;
      g.Placement var12 = null;
      float var13 = Float.MAX_VALUE;

      for (double var17 : POINTS) {
         for (double var22 : POINTS) {
            Vec3 var24 = facePoint(var7, var8, var17, var22);
            float[] var25 = angles(var28, var24, var5);
            if (var25 != null) {
               boolean var26 = hits(trace(var1, eyesSent(var28), var25[0], var25[1], false), var7, var8);
               if (var10 != 0 || var26) {
                  float var27 = Math.abs(MathHelper.wrapAngleTo180_float(var25[0] - var5)) + Math.abs(var25[1] - var6);
                  if (var27 < var13) {
                     var13 = var27;
                     var12 = new g.Placement(var7, var8, var24, var25[0], var25[1], true, var9, !var9, var10 > 0);
                  }
               }
            }
         }
      }

      if (var12 == null && var10 > 0) {
         Vec3 var29 = facePoint(var7, var8, 0.5, 0.5);
         Vec3 var30 = eyesSent(var28);
         double var31 = var29.xCoord - var30.xCoord;
         double var18 = var29.yCoord - var30.yCoord;
         double var32 = var29.zCoord - var30.zCoord;
         double var33 = Math.sqrt(var31 * var31 + var32 * var32);
         float var34 = var33 < 1.0E-4 ? var5 : var5 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var32, var31)) - 90.0F - var5);
         float var35 = MathHelper.clamp_float((float)(-Math.toDegrees(Math.atan2(var18, var33))), -90.0F, 90.0F);
         var12 = new g.Placement(var7, var8, var29, var34, var35, false, var9, !var9, true);
      }

      return var12;
   }

   private static EnumFacing facing(BlockPos var0, BlockPos var1) {
      if (var0 != null && var1 != null) {
         for (EnumFacing var5 : EnumFacing.values()) {
            if (var0.offset(var5).equals(var1)) {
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
      AxisAlignedBB var4 = var1.getEntityBoundingBox();
      double var5 = var1.motionX;
      double var7 = var1.motionY;
      double var9 = var1.motionZ;
      float var11 = var1.moveStrafing;
      float var12 = var1.moveForward;
      float var13 = var1.isSprinting() ? 0.026F : 0.02F;
      float var14 = RotationManager.get().lastMoveYaw(var1.rotationYaw) * (float) Math.PI / 180.0F;
      float var15 = MathHelper.sin(var14);
      float var16 = MathHelper.cos(var14);

      for (int var17 = 0; var17 <= var2; var17++) {
         var3.add(var4);
         if (var17 == var2 || var4.minY < -4.0) {
            break;
         }

         float var18 = var11 * var11 + var12 * var12;
         if (var18 >= 1.0E-4F) {
            var18 = Math.max(1.0F, MathHelper.sqrt_float(var18));
            float var19 = var11 * var13 / var18;
            float var20 = var12 * var13 / var18;
            var5 += var19 * var16 - var20 * var15;
            var9 += var20 * var16 + var19 * var15;
         }

         Block var32 = var0.theWorld.getBlockState(feetCell(var4)).getBlock();
         if (var32 == Blocks.ladder || var32 == Blocks.vine) {
            var5 = MathHelper.clamp_double(var5, -0.15, 0.15);
            var9 = MathHelper.clamp_double(var9, -0.15, 0.15);
            if (var7 < -0.15) {
               var7 = -0.15;
            }

            if (var1.isSneaking() && var7 < 0.0) {
               var7 = 0.0;
            }
         }

         List var33 = var0.theWorld.getCollidingBoundingBoxes(var1, var4.addCoord(var5, var7, var9));
         double var21 = var7;

         for (AxisAlignedBB var24 : var33) {
            var21 = var24.calculateYOffset(var4, var21);
         }

         var4 = var4.offset(0.0, var21, 0.0);
         double var34 = var5;

         for (AxisAlignedBB var26 : var33) {
            var34 = var26.calculateXOffset(var4, var34);
         }

         var4 = var4.offset(var34, 0.0, 0.0);
         double var35 = var9;

         for (AxisAlignedBB var28 : var33) {
            var35 = var28.calculateZOffset(var4, var35);
         }

         var4 = var4.offset(0.0, 0.0, var35);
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
         MathHelper.floor_double((var0.minX + var0.maxX) / 2.0), MathHelper.floor_double(var0.minY), MathHelper.floor_double((var0.minZ + var0.maxZ) / 2.0)
      );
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

   private static boolean inPath(List<AxisAlignedBB> var0, int var1, BlockPos var2) {
      AxisAlignedBB var3 = cellBox(var2);

      for (int var4 = 0; var4 < var1 && var4 < var0.size(); var4++) {
         if (((AxisAlignedBB)var0.get(var4)).intersectsWith(var3)) {
            return true;
         }
      }

      return false;
   }

   private static AxisAlignedBB cellBox(BlockPos var0) {
      return new AxisAlignedBB(var0, var0.add(1, 1, 1));
   }

   private static boolean clearOfPlates(AxisAlignedBB var0, BlockPos var1) {
      for (EnumFacing var5 : SIDES) {
         double var6 = var1.getX();
         double var8 = var1.getZ();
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

         if (var0.intersectsWith(new AxisAlignedBB(var6, var1.getY(), var8, var10, var1.getY() + 1.0, var12))) {
            return false;
         }
      }

      return true;
   }

   private static Vec3 eyesSent(EntityPlayerSP var0) {
      return var0.getPositionEyes(1.0F);
   }

   private g.Placement step(Minecraft var1, g.Placement var2, float var3, float var4) {
      float var5 = MathHelper.wrapAngleTo180_float(var2.yaw - var3);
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

      float var16 = var1.gameSettings.mouseSensitivity;
      var7 = AngleUtils.quantize(var7, var3, var16, true);
      var8 = AngleUtils.clampPitch(AngleUtils.quantize(var8, var4, var16, false));
      MovingObjectPosition var12 = trace(var1, eyesSent(var1.thePlayer), var7, var8, false);
      boolean var13 = hits(var12, var2.against, var2.face);
      return new g.Placement(var2.against, var2.face, var13 ? var12.hitVec : var2.point, var7, var8, var13, var2.isLadder, var2.chain, var2.hold);
   }

   public static void beforeMovementPacket() {
      g var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var1.thePlayer != null && var1.theWorld != null) {
         var0.afterMove(var1);
      }
   }

   public static void afterMovementPacket() {
   }

   private void afterMove(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (var2.hurtTime > 0 && !var2.onGround && !Knockback.hurtByEnvironment(var2)) {
         this.damagedInAir = true;
      }

      if (var2.onGround) {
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

   private void place(Minecraft var1, g.Placement var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      if (var2 != null && this.enabled.getBoolean() && RotationManager.get().isOwner(this)) {
         if (this.itemUseBlocked(var3)) {
            this.clutching = false;
         } else {
            BlockPos var4 = var2.spot();
            if (open(var1, var4)
               && (var2.isLadder || var2.chain || !inOrAboveYou(var3, var4))
               && (!var2.chain || !var3.getEntityBoundingBox().intersectsWith(cellBox(var4)))
               && support(var1, var2.against)
               && var2.onIt) {
               if (var2.isLadder ? this.equip(var1, true, true) : blockCount(var3) > 0 && this.equip(var1, false, var2.chain)) {
                  Vec3 var5 = var2.point;
                  boolean var6 = var1.gameSettings.keyBindAttack.isKeyDown()
                     || GameAccess.hittingBlock(var1.playerController)
                     || GameAccess.blockDamage(var1.playerController) > 0.0F;
                  stopMining(var1);
                  if (!var6) {
                     j.notePlacementLook(RotationManager.get().getYaw(), RotationManager.get().getPitch());
                     boolean var7 = var1.playerController.onPlayerRightClick(var3, var1.theWorld, var3.getHeldItem(), var2.against, var2.face, var5);
                     if (var7) {
                        var3.swingItem();
                        this.placed++;
                        this.placedThisTick = true;
                        this.placedTick = this.tickId;
                        this.lastPlaced = var4;
                        this.lastAgainst = var2.against;
                        PlaceWatch.placed(S.d("aUNUmMoyz2w5rcG6ynAHPwDKlwdqJY61HTU=", 1153302517), var4);
                        f.notePlacedBlock();
                     }

                     if (this.debug.getBoolean()) {
                        float var8 = RotationManager.get().getSentYaw();
                        float var9 = RotationManager.get().getSentPitch();
                        MovingObjectPosition var10 = trace(var1, var3.getPositionEyes(1.0F), var8, var9, true);
                        String var11 = var10 != null && var10.typeOfHit == MovingObjectType.BLOCK
                           ? var10.getBlockPos() + S.d("KUY=", -103989289) + var10.sideHit
                           : S.d("o3R1StdGjes=", 267914283);
                        chat(
                           String.format(
                              S.d(
                                 "qRKTuK7HFuy2BillVEnd3IKOdPDdULekO+lQNX+664zWmnLdKw8QqYxvZ6XPItAJyovel1PJCOs4jKPGARjruWtBJDpUzlQpAaMk0UuanFXKYCH9a7cFJtes6h2BaphAIKzC4jMbMRF0kV4IU/I2FwZyMHI3LC7daI06/QWmWtX8hQ8K40q8uOf4iI6LxiPNiv8WxIOZNGe3KloPJTBWS6x4gFX1l9fxW05Ndzb9UaH6lh0Eab/UZLnW3JbO4sSde55Dp+qGl/dVw92HDYcClUG0bZLqeAvEvx/vKyQTTt9wd8vUBbcAN7lS",
                                 1227724090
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
                              var3.onGround,
                              var3.motionY,
                              var1.gameSettings.keyBindJump.isKeyDown()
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
      KeyBinding.setKeyBindState(var0.gameSettings.keyBindAttack.getKeyCode(), false);
      if (GameAccess.hittingBlock(var0.playerController)) {
         var0.playerController.resetBlockRemoving();
      }

      GameAccess.setBlockDamage(var0.playerController, 0.0F);
      GameAccess.setHitDelay(var0.playerController, 0);
   }

   private boolean equip(Minecraft var1, boolean var2, boolean var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      int var5 = var2 ? ladderSlot(var4) : biggestBlockSlot(var4);
      if (var5 < 0) {
         return false;
      }

      if (this.previousSlot == -1) {
         this.previousSlot = var4.inventory.currentItem;
      }

      if (var3 || this.swapSlot.getBoolean()) {
         setSlot(var1, var5);
      }

      ItemStack var6 = var4.getHeldItem();
      return var2 ? isLadder(var6) : buildingBlock(var6);
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.thePlayer.inventory.currentItem != var1) {
         var0.thePlayer.inventory.currentItem = var1;
         GameAccess.syncHeldItem(var0.playerController);
      }
   }

   private static boolean inOrAboveYou(EntityPlayerSP var0, BlockPos var1) {
      AxisAlignedBB var2 = var0.getEntityBoundingBox();
      return var1.getY() >= MathHelper.floor_double(var2.minY) ? true : var2.intersectsWith(new AxisAlignedBB(var1, var1.add(1, 1, 1)));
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
      switch (var1) {
         case WEST:
         case EAST:
            var8 = var0.getY() + var2;
            var10 = var0.getZ() + var4;
            break;
         case UP:
         case DOWN:
            var6 = var0.getX() + var2;
            var10 = var0.getZ() + var4;
            break;
         default:
            var6 = var0.getX() + var2;
            var8 = var0.getY() + var4;
      }

      return new Vec3(var6, var8, var10);
   }

   private static float[] angles(EntityPlayerSP var0, Vec3 var1, float var2) {
      Vec3 var3 = eyesSent(var0);
      double var4 = var1.xCoord - var3.xCoord;
      double var6 = var1.yCoord - var3.yCoord;
      double var8 = var1.zCoord - var3.zCoord;
      if (var4 * var4 + var6 * var6 + var8 * var8 > 20.25) {
         return null;
      }

      double var10 = var4 * var4 + var8 * var8;
      float var12 = var10 < 1.0E-8 ? var2 : var2 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F - var2);
      float var13 = MathHelper.clamp_float((float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var10)))), -90.0F, 90.0F);
      return new float[]{var12, var13};
   }

   private static MovingObjectPosition trace(Minecraft var0, Vec3 var1, float var2, float var3, boolean var4) {
      float var5 = MathHelper.cos(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -MathHelper.cos(-var3 * (float) (Math.PI / 180.0));
      float var8 = MathHelper.sin(-var3 * (float) (Math.PI / 180.0));
      Vec3 var9 = var1.addVector(var6 * var7 * 4.5, var8 * 4.5, var5 * var7 * 4.5);
      return var0.theWorld.rayTraceBlocks(var1, var9, false, var4, false);
   }

   private static boolean hits(MovingObjectPosition var0, BlockPos var1, EnumFacing var2) {
      return var0 != null && var0.typeOfHit == MovingObjectType.BLOCK && var1.equals(var0.getBlockPos()) && var0.sideHit == var2;
   }

   private static boolean placeable(ItemStack var0) {
      return isLadder(var0) || buildingBlock(var0);
   }

   private static int blockCount(EntityPlayerSP var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (buildingBlock(var3)) {
            var1 += var3.stackSize;
         }
      }

      return var1;
   }

   private static int biggestBlockSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (buildingBlock(var3) && (var1 < 0 || var3.stackSize > var0.inventory.mainInventory[var1].stackSize)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static int ladderSlot(EntityPlayerSP var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.mainInventory[var2];
         if (isLadder(var3) && (var1 < 0 || var3.stackSize > var0.inventory.mainInventory[var1].stackSize)) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean isLadder(ItemStack var0) {
      return var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock && ((ItemBlock)var0.getItem()).getBlock() == Blocks.ladder;
   }

   private static boolean buildingBlock(ItemStack var0) {
      if (var0 != null && var0.stackSize > 0 && var0.getItem() instanceof ItemBlock) {
         Block var1 = ((ItemBlock)var0.getItem()).getBlock();
         return var1.isFullCube()
            && var1.getMaterial().isSolid()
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
         return this.against.offset(this.face);
      }
   }

   private static final class Prediction {
      private AxisAlignedBB box;
      private double motionX;
      private double motionY;
      private double motionZ;
      private boolean onGround;

      static g.Prediction of(EntityPlayerSP var0) {
         g.Prediction var1 = new g.Prediction();
         var1.box = var0.getEntityBoundingBox();
         var1.motionX = var0.motionX;
         var1.motionY = var0.motionY;
         var1.motionZ = var0.motionZ;
         var1.onGround = var0.onGround;
         return var1;
      }

      boolean fallsFar(double var1) {
         double var3 = this.box.minY;
         boolean var5 = !this.onGround;

         for (int var6 = 0; var6 < 60; var6++) {
            this.tick();
            if (this.onGround) {
               if (var5 || Math.abs(this.motionX) + Math.abs(this.motionZ) < 0.003) {
                  return false;
               }
            } else {
               var5 = true;
               if (var3 - this.box.minY > var1 || this.box.minY < 0.0) {
                  return true;
               }
            }
         }

         return false;
      }

      Vec3 fallTo(double var1) {
         for (int var3 = 0; var3 < 20; var3++) {
            this.tick();
            if (this.box.minY < var1 - 2.0 || this.onGround) {
               break;
            }
         }

         return new Vec3((this.box.minX + this.box.maxX) / 2.0, this.box.minY, (this.box.minZ + this.box.maxZ) / 2.0);
      }

      private void tick() {
         double var1 = this.onGround ? 0.546 : 0.91;
         this.motionY -= 0.08;
         double var3 = this.motionX;
         double var5 = this.motionY;
         double var7 = this.motionZ;
         List var9 = Minecraft.getMinecraft().theWorld.getCollidingBoundingBoxes(Minecraft.getMinecraft().thePlayer, this.box.addCoord(var3, var5, var7));

         for (AxisAlignedBB var11 : var9) {
            var5 = var11.calculateYOffset(this.box, var5);
         }

         this.box = this.box.offset(0.0, var5, 0.0);

         for (AxisAlignedBB var14 : var9) {
            var3 = var14.calculateXOffset(this.box, var3);
         }

         this.box = this.box.offset(var3, 0.0, 0.0);

         for (AxisAlignedBB var15 : var9) {
            var7 = var15.calculateZOffset(this.box, var7);
         }

         this.box = this.box.offset(0.0, 0.0, var7);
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
