package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.script.ScriptManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.InputLock;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.opengl.GL11;

public final class f {
   public static final String CAT = S.d("nrao9pMvW5Tcck3yhUS1DQ==", 1150458162);
   public static final String DYNAMIC = S.d("jTHFmYoqPysTjdaTdOu4nsHu", -1500671645);
   public static final String LEFT = S.d("XTH2i50U+XE=", -1734591921);
   public static final String RIGHT = S.d("TRuB+eP962pNJg==", 1841242884);
   private static final String[] DIRECTIONS = new String[]{
      S.d("84cseurV+cy0VL6xMRSj+ABV", 987929984), S.d("X9pYrcaQNTQ=", 170058536), S.d("s3bjiwWL+3NEgQ==", -998689880)
   };
   public static final String NORMAL = S.d("wxOGFlVwosPUWQ==", -1285104430);
   public static final String BLATANT = S.d("X1ItTWu8G+c=", 402013338);
   private static final String[] MODES = new String[]{S.d("1W/rRE9iRI1OTQ==", 896776934), S.d("fmo6daowioc=", 1752809878)};
   private static final double REACH = 3.0;
   private static final double HELD_REACH_LEEWAY = 0.3;
   private boolean heldHit;
   private static final int SCAN_DIRECTIONS = 32;
   private static final double SCAN_STEP = 0.5;
   private static final double SCAN_DISTANCE = 12.0;
   private static final double SCAN_SIDE = 0.45;
   private static final double WALL_STEP = 0.25;
   private static final int VOID_DEPTH = 10;
   private static final long ARROW_FADE_MS = 250L;
   private static final int IDLE = 0;
   private static final int AIM = 1;
   private static final int ATTACK = 2;
   private static f instance;
   private final Property enabled;
   private final Property direction;
   private final Property yawOffset;
   private final Property targetHurtTime;
   private final Property ignoreTeammates;
   private final Property hasKnockback;
   private final Property showDirection;
   private final Property debug;
   private final Property maxTurn;
   private final Property randomOffset;
   private final Random random = new Random();
   private final Property delay;
   private final Property autoHurtTime;
   private final Property autoSprint;
   private final Property mode;
   private final Property blatantDelay;
   private int lastClickTick = -100;
   private final Map<Integer, Integer> blatantRounds = new HashMap<>();
   private static final int ROUND_TICKS = 10;
   private long lastDisplaceAt;
   private int waitTargetId = -1;
   private int waitSince;
   private int tickCounter;
   private static final int HIT_WAIT_TICKS = 12;
   private int state = 0;
   private int targetId = -1;
   private float displaceYaw;
   private float turnYaw;
   private float turnPitch;
   private boolean turnPitchForced;
   private boolean displaceLeft;
   private boolean forceForward;
   private boolean sprintWanted;
   private boolean sprintResetDone;
   private int retries;
   private static final int MAX_RETRIES = 3;
   private int preferredId = -1;
   private int preferredTick;
   private boolean forceForwardWasUsed;
   private boolean compensateNext;
   private boolean armWire;
   private Float arrowYaw;
   private EntityPlayer arrowTarget;
   private long arrowSeenAt;
   private int swallowedTick = -100;
   private double measuredRtt = -1.0;
   private final int[] rttSamples = new int[7];
   private int rttSampleCount;
   private int rttSampleNext;
   private int probeTargetId = -1;
   private int probeSentTick;
   private int probePrevHurt;
   private Packet<?> pendingSwing;
   private boolean releasingSwing;
   private boolean swingOwed;
   private boolean spamSwingOwed;
   private boolean reissuing;
   private static final int CHECK_TICKS = 20;
   private static final int FOLLOW_TICKS = 6;
   private int checkTargetId = -1;
   private int checkSentTick;
   private boolean checkHurtSeen;
   private int checkPrevHurt;
   private int checkHurtTick;
   private double checkStartX;
   private double checkStartZ;
   private float checkTurnYaw;
   private float checkAwayYaw;
   private boolean checkServerSprint;
   private boolean checkKnockbackItem;
   private long sentCheckAt;
   private int sentCheckTick;
   private boolean fishing;
   private String skipModule = S.d("HHayeel8qWK2zJGTk3D8Hg==", -1106503155);
   private String lastWhyNot = "";
   private String lastSkip;
   private long lastSkipAt;
   private static final long COMBO_MS = 1000L;
   private final Map<Integer, f.Combo> combos = new HashMap<>();
   private static final int LAND_RADIUS = 8;
   private static final int LAND_UP = 1;
   private static final int LAND_DOWN = 3;

   private float[] jittered(float var1, float var2, float var3) {
      float var4 = this.randomOffset.getInt(5);
      if (var4 <= 0.0F) {
         return new float[]{var1, var3};
      }

      float var5 = MathHelper.func_76142_g(var1 - var2);
      float var6 = Math.min(Math.abs(var5), this.random.nextFloat() * var4);
      float var7 = var2 + Math.signum(var5) * (Math.abs(var5) - var6);
      float var8 = var4 * (0.2F + this.random.nextFloat() * 0.3F);
      float var9 = MathHelper.func_76131_a(var3 + (this.random.nextBoolean() ? var8 : -var8), -90.0F, 90.0F);
      return new float[]{var7, var9};
   }

   private static boolean inSight(Minecraft var0, EntityPlayerSP var1, Entity var2) {
      Vec3 var3 = var1.func_174824_e(1.0F);
      double var4 = var2.func_70111_Y();
      AxisAlignedBB var6 = var2.func_174813_aQ().func_72314_b(var4, var4, var4);
      Vec3 var7 = new Vec3(
         Math.max(var6.field_72340_a, Math.min(var3.field_72450_a, var6.field_72336_d)),
         Math.max(var6.field_72338_b, Math.min(var3.field_72448_b, var6.field_72337_e)),
         Math.max(var6.field_72339_c, Math.min(var3.field_72449_c, var6.field_72334_f))
      );
      Vec3 var8 = new Vec3(
         (var6.field_72340_a + var6.field_72336_d) / 2.0, (var6.field_72338_b + var6.field_72337_e) / 2.0, (var6.field_72339_c + var6.field_72334_f) / 2.0
      );
      return var0.field_71441_e.func_147447_a(var3, var7, false, true, false) == null
         || var0.field_71441_e.func_147447_a(var3, var8, false, true, false) == null;
   }

   private static boolean underCrosshair(Minecraft var0, Entity var1) {
      MovingObjectPosition var2 = var0.field_71476_x;
      return var2 != null && var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g == var1 ? true : Recovered_25.target() == var1;
   }

   private static double reachTo(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.func_174824_e(1.0F);
      double var3 = var1.func_70111_Y();
      AxisAlignedBB var5 = var1.func_174813_aQ().func_72314_b(var3, var3, var3);
      double var6 = Math.max(var5.field_72340_a, Math.min(var2.field_72450_a, var5.field_72336_d));
      double var8 = Math.max(var5.field_72338_b, Math.min(var2.field_72448_b, var5.field_72337_e));
      double var10 = Math.max(var5.field_72339_c, Math.min(var2.field_72449_c, var5.field_72334_f));
      double var12 = var2.field_72450_a - var6;
      double var14 = var2.field_72448_b - var8;
      double var16 = var2.field_72449_c - var10;
      return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public f(Configuration var1) {
      Claims.register(this, 60, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK ? f.this.state != 0 : var1 == Claims.Resource.ATTACK && f.isBusy();
         }
      });
      instance = this;
      this.enabled = var1.get(
         S.d("KgCYaKOYUlElATIsdj+png==", -429906652),
         S.d("CKMwc1B3O4nDMNBKXrg=", 1178433026),
         false,
         S.d(
            "WkI6A0A/ppBH+RHipqa+oK4Ymt/WUfAk7iJvZt5ncok3/MF/Eb9wM/LjnUDBUq3NjUb+iNQgj8D3FrXzF+JsvyQFvdEB7tmYNJfgAujzIlnFdINSah5eQb4DUkK0zqnAGN1W6DcToqJed8UM6Bg=",
            -1235876991
         )
      );
      this.direction = var1.get(
         S.d("S6ir3B9LRuXgS4kM7UxBjg==", -1910129350),
         S.d("mdiHljyOZCVabz3lmoruc2tn", 770157422),
         S.d("amU9GL1uuAbIM8q+rqMoz6Wi", 810815309),
         S.d(
            "jF5oFd23MxAR0wrAN5lnEHI1YiNTBrTnQmi/N4PL1L3gtOOH8S5r3MWzIbmpOvN68UWQVfMlMx8kw1YiBHy3nj2WPwDXewWYSDbQbotLo87A+StkSXhgkpVxZSQzcNSIrQJBuM/fwYzrJmlJayeqcGFd+FPK1t0SqoYsGm6U8NNYfZxo3C5xd18IAFpSLUwKfDERgL1wFB00S/K5IBeQyLT4ovBMoi8urdiv2xRj2Oe0n2+W/YDqNHKmINuN2qjK/BmBiSTzwCux4ft80W69nHYa58Jmm1D+/AxvH7+2Q5KsZG7ww8kAX+LjaM+gfOUrYS78nMcxfDP3nmmG+LsDqnS/WQFhLw9DPcq0ZMX5bLg=",
            1352754003
         ),
         DIRECTIONS
      );
      this.yawOffset = var1.get(
         S.d("gQRmCv72D7M17CucCg2aZA==", -1134014215),
         S.d("8JOz3F4Wf4qMaOChnKdiX25uYzc=", 1096109440),
         90,
         S.d("wJmOvUfzE7RrnXPN3gTJuJyW4f9yejP6gHcMTB8s7RkH5jm4QmbINxOE0C4oUnxNs+uWhs8H7+4EwXDiCtc=", -865067549),
         0,
         180
      );
      this.targetHurtTime = var1.get(
         S.d("1Tn/jXa43qx0Hy5540B3NQ==", -55626780),
         S.d("7x8jUznycxVic35cfinGxmPHbnqMyJm+ZM2akofS7rg=", 1892925373),
         0,
         S.d(
            "j9t48PjUCr3kAPEtXHZkAQhlHWbYZk8YLgUlFNZ4832rHnc0JkNkmz1zzms5em4RRwJyDn/215m0HJNbwZMW9rw9x0uPkr2+c+9uIyqbPFn6N6gjuEyjrTrQ/4TWkepzlGqF5FegQhA9rgSDJZhNDZGaWdWX/2WeOVQbEFvdmzoBY8el+u7ftj7iOkgmrjSz",
            1878298812
         ),
         0,
         10
      );
      var1.getCategory(S.d("17Xvj/0WUs+0W+tNnS2BgQ==", 1391120614)).remove(S.d("s9tY3Vg2uGgL8VnMHtp+5Q==", -232094947));
      this.maxTurn = var1.get(
         S.d("hGSDrpxmGvceU0Xsk+00cQ==", 1399406835),
         S.d("2BomFxzUgZXQ08YKgxSMShsdTjtvrhJ3UvpL9H2CrS0=", 824232378),
         180,
         S.d("zcrhFx0eibjut9MxzWC98r5e7yIXauzDotbeI7rbJ1+BWKjlVNuMzRPMqhl9N5nDWlyOZkmxtjGzPhXBwb837fxqn1WntmEx5Ntb1dN1", -205546548),
         10,
         180
      );
      this.randomOffset = var1.get(
         S.d("4ZEirZj0IyXTWL1rUJZS6g==", 831150955),
         S.d("L9qLdQieuYe+uIf3SHpne+01SmJrchhZq5E=", 1748715587),
         5,
         S.d(
            "v9BBaSB4LRADjxYkASGcTB2dMbyTRWiK3lrioUNVaMsb9qcOUvMW7r+g5S4EEamX5j4gDCczZmNTm4nE34oCnfpj43+/3Qry66TkwDIOMZQ5rMWhpGf/qNV1dfx+vX+nHLkH+U+elMas6W0Xe85P1Z5yASdFTqfMenknes/mL/pXcWn4/mKNwJiaDRO3FFPpaaISubMM0KxcfTqCJvP5qrrr4Trc85ko+w3QP28QADZ7nN6sUnfmlk2ze3tO6TUqoj1Uf0C+dmCfAR9z9JW44rTwi2CHKYs+",
            -1296755660
         ),
         0,
         15
      );
      var1.getCategory(S.d("m4e5S9pxqzM3HI5cB06N4g==", 1106116930)).remove(S.d("dtf+y7sKM+QF3w==", -617742632));
      this.delay = var1.get(
         S.d("S6Q3v7q+7r+6OTSOPto9RA==", 1375118613),
         S.d("KILqhZKvOYc3arFSI6bGzbXf", -445688251),
         0,
         S.d("YsOFODeyhmw2mZm5EenwRSJXQwOJ511npr38RNopVhCW8LtA/m/69ZGJUvynxnPR+rNyqtgUb/fo6lCzAnU1eA==", 2054334541),
         0,
         2000
      );
      this.autoHurtTime = var1.get(
         S.d("EHppV9s7gUiUAZyQsHS2eQ==", -442941607),
         S.d("wq7q25bi1W8xceCTrQ8NE/spRewJ/jNRir/Qkw==", 1717540438),
         true,
         S.d("PexyGWEPt28avwJ5/0i+Nf0OHEgAnETomAvU5kPi4BFnFMBu7tx/pGWaEcjF4rgvWx4LzJgagaBX0cl5K9JOuneMUxPQk7wU7rY=", -962346286)
      );
      this.autoSprint = var1.get(
         S.d("tCSFOJGBUI4uy00zlPtRrw==", 131735475),
         S.d("ks4oOA+s2hoGjYy8vA/L9wId3+ZEIg==", -693270428),
         true,
         S.d(
            "jcBLvlNgLORVPccPPXpebDQabJLWT2+OEUvCep6N/AWgC6z8tb8WDY43TfrKKEJbaq5BUblk+UmBMF7GvwG1m6CrRNgUqduDx5h6tGuUwtjPkX0BEgCU/nv9/iy0vaE5PrOAg6qLgnXh3FolOkXJ+EDjgTmawOScmpLpBSsy/78P3yVJlWfA+X6J13hIch3DxwefLXtucdalXj5tUdR3vIzTvBJ6kSk9n5dA7QPOZ6bSAaxvfw0JiQ==",
            -156903813
         )
      );
      Property var2 = var1.getCategory(S.d("atosjbVBQ/5U7BHlVM5fOw==", 981569352)).get(S.d("H50BfQU/d64=", -961416296));
      if (var2 != null && S.d("CCLfUsQ5et5mRejq", -1401852474).equals(var2.getString())) {
         var2.set(S.d("WqpImCeRE80hJw==", 975102917));
      } else if (var2 != null && S.d("4JN5vGYXKdb4VxgJQ3k=", -251604857).equals(var2.getString())) {
         var2.set(S.d("f0FdSigqEUI=", 2084764011));
      }

      this.mode = var1.get(
         S.d("oelK65pdOGY6j4MP9BXbpw==", 2025968562),
         S.d("rG5Pn05rAA8=", 220596422),
         S.d("HonycNXI8eD2Hw==", 1151120157),
         S.d(
            "rP7RgYUbUVHBRSfZ98ihYt6pTg80HaiR2SQGYdzJOYsw2IBjsWG90fOc/ugnFyB1GlzJpRf3zfpmqKziSoOjfzfC6qUAbmL69guVgPkgDh5b2IJ9Vxr868vr1HRAJ3cEG9GWOFkdR7X0or7qqh4quJnAAY/ZA3bUxZtonOys1i1DKihtA4EgAfJYqpGeeD0MEz2wHNHiqE+PVwA2YjXkw+33XprN0WU4t2z1xInvaDGIEQMsC00hICrQJamJfm06Ey8EQNpkRDyNcTRuLtHXlaxmllbgPTT0U8VH28n/6v+Wjw/rouLQh50Xi98NYf4Vtx1pNg==",
            -498469374
         ),
         MODES
      );
      Property var3 = var1.getCategory(S.d("j3dfq2lgj2zwMoHI2TJaLQ==", -1520106468)).get(S.d("DnLGKxLCdSg7nCwn+cXH4UrVeiPJP6dJ9YQ=", -1814697692));
      int var4 = var3 != null ? var3.getInt(0) : 0;
      var1.getCategory(S.d("bwYBBLcPAtcT/Q0lHtPbUA==", -193166665)).remove(S.d("9rdWZUe+8jNlxyQqOExnTTQ9daJqpJyXVrY=", 1041367555));
      this.blatantDelay = var1.get(
         S.d("gisJSMduG7UamzQiB1ee/A==", 1151944007),
         S.d("VhBtqGaXRZDjnfX9qIsCn57o9DU=", 826775197),
         var4,
         S.d("UQhx9tq4RwVIETkTyQ6IhXNZzBr7r9YeYWwDJoSG0hl541CSsYb+m59pJXDkSQTaFGjJNJjI8Qrc1lG/sqMRsgG3yfw9QXJJqQyFCjhMcpSGweuXHMM=", -287230765),
         0,
         500
      );
      this.ignoreTeammates = var1.get(
         S.d("46Fms+jX1EnkHKEyj/3G8g==", -240758650),
         S.d("4p54jheRfkgo5kHh7fmrL//m0mI/lU683l/JZNC5YzA=", -214055523),
         true,
         S.d("nzBwBR88qP4PXfPl3Jw4dfk/Jw/kgbRKibyVtry6BlKUe/SGBKPXuVHW", -734039477)
      );
      this.hasKnockback = var1.get(
         S.d("4XPGo+lJscwIA9CrhYuHDQ==", -338400582),
         S.d("BKtNVMQ1m0q1B9GX+oeLpy50RC8Ixra4syk=", -116966408),
         false,
         S.d("21JmDms7Pge/37MyxstN0VKIZlBISBzNyUIaFMMLv1QGsDNvwPGbVoaTxz3BaDts+o4Mrl8vb97rWK+NHdtIvvjQlPQqBtu6", 1804464318)
      );
      this.showDirection = var1.get(
         S.d("DssSozADqiL8JYsYYIpMdQ==", -1980735960),
         S.d("f0Cs3rXh082e0hzvn5nz2UfVK+0o+uP4lrtovw==", 1718689453),
         true,
         S.d("yyLhLUANqT/AHpHjcfPSWPvUPmEZhyoFP884UmJj9t1jPIIUArfdujqStHPbFlfneKrWiZcJoQkr2+bjZadWJM4Mwyo99gutmi2zKMyG9HWhdTiwnMH1qY7O", 497597762)
      );
      var1.getCategory(S.d("N5JzXVUsGr/u6y1Fli/ZMA==", 517243354)).remove(S.d("PTUDd6qgSGTe3g==", -1962802477));
      this.debug = Property.alwaysOff(S.d("CJk8Thk2Jwun6Q==", 334327902));
   }

   public Property debugProp() {
      return this.debug;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property blatantDelayProp() {
      return this.blatantDelay;
   }

   private boolean blatant() {
      return this.enabled.getBoolean() && S.d("Rm0hbg07wbI=", -2042711767).equals(this.mode.getString());
   }

   public static boolean isBusy() {
      f var0 = instance;
      return var0 == null ? false : var0.state != 0 || var0.tickCounter - var0.swallowedTick <= 1;
   }

   public static void noteClick() {
      f var0 = instance;
      if (var0 != null) {
         var0.lastClickTick = var0.tickCounter;
      }
   }

   public Property randomOffsetProp() {
      return this.randomOffset;
   }

   public Property maxTurnProp() {
      return this.maxTurn;
   }

   public Property delayProp() {
      return this.delay;
   }

   public Property autoSprintProp() {
      return this.autoSprint;
   }

   private boolean withinMaxTurn(Minecraft var1, float var2) {
      return Math.abs(MathHelper.func_76142_g(var2 - RotationManager.get().getSentYaw())) <= this.maxTurn.getInt(180);
   }

   public static boolean sentLastTick() {
      f var0 = instance;
      return var0 != null && RotationManager.get().sentBy(var0);
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property directionProp() {
      return this.direction;
   }

   public Property yawOffsetProp() {
      return this.yawOffset;
   }

   public Property targetHurtTimeProp() {
      return this.targetHurtTime;
   }

   public Property autoHurtTimeProp() {
      return this.autoHurtTime;
   }

   private int hurtTimeLimit(Minecraft var1) {
      return this.autoHurtTime.getBoolean() && !(this.measuredRtt < 0.0)
         ? MathHelper.func_76125_a((int)Math.round(this.measuredRtt) + 1, 0, 10)
         : this.targetHurtTime.getInt(0);
   }

   public static int roundTripTicks() {
      f var0 = instance;
      return var0 != null && !(var0.measuredRtt < 0.0) ? (int)Math.round(var0.measuredRtt) : -1;
   }

   private void probeHit(Entity var1) {
      if (this.probeTargetId < 0 && var1 instanceof EntityPlayer && ((EntityPlayer)var1).field_70737_aN == 0) {
         this.probeTargetId = var1.func_145782_y();
         this.probeSentTick = this.tickCounter;
         this.probePrevHurt = 0;
      }
   }

   private void updateProbe(Minecraft var1) {
      if (this.probeTargetId >= 0) {
         Entity var2 = var1.field_71441_e != null ? var1.field_71441_e.func_73045_a(this.probeTargetId) : null;
         if (var2 instanceof EntityPlayer && this.tickCounter - this.probeSentTick <= 20) {
            int var3 = ((EntityPlayer)var2).field_70737_aN;
            if (var3 > this.probePrevHurt) {
               this.addRttSample(this.tickCounter - this.probeSentTick - 1);
               this.probeTargetId = -1;
            } else {
               this.probePrevHurt = var3;
            }
         } else {
            this.probeTargetId = -1;
         }
      }
   }

   private void addRttSample(int var1) {
      if (var1 >= 1 && var1 <= 10) {
         this.rttSamples[this.rttSampleNext] = var1;
         this.rttSampleNext = (this.rttSampleNext + 1) % this.rttSamples.length;
         this.rttSampleCount = Math.min(this.rttSampleCount + 1, this.rttSamples.length);
         int[] var2 = Arrays.copyOf(this.rttSamples, this.rttSampleCount);
         Arrays.sort(var2);
         this.measuredRtt = var2.length % 2 == 1 ? var2[var2.length / 2] : (var2[var2.length / 2 - 1] + var2[var2.length / 2]) / 2.0;
      }
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property hasKnockbackProp() {
      return this.hasKnockback;
   }

   public Property showDirectionProp() {
      return this.showDirection;
   }

   public static boolean onAttack(Entity var0) {
      f var1 = instance;
      if (var1 == null) {
         return false;
      }

      f.Combo var2 = var0 != null ? var1.combos.get(var0.func_145782_y()) : null;
      if (var2 != null && System.currentTimeMillis() - var2.at <= 1000L) {
         var2.at = System.currentTimeMillis();
      }

      boolean var3 = var1.state == 0;
      boolean var4 = var1.attackHeld(var0);
      if (var4) {
         if (var3 && var1.state == 1) {
            var1.swingOwed = var1.pendingSwing != null;
         } else if (var1.state == 0 && var1.pendingSwing != null) {
            var1.spamSwingOwed = true;
         }

         var1.pendingSwing = null;
      } else {
         var1.releaseSwing();
         var1.probeHit(var0);
      }

      return var4;
   }

   public static boolean deferSend(Packet<?> var0) {
      f var1 = instance;
      if (var1 != null && !var1.releasingSwing) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (!var2.func_152345_ab()) {
            return false;
         }

         if (ScriptManager.isSendingNoEvent()) {
            if (var1.pendingSwing != null) {
               var1.releaseSwing();
            }

            return false;
         } else {
            if (var0 instanceof C0APacketAnimation
               && var1.active()
               && var2.field_71439_g != null
               && var2.field_71476_x != null
               && var2.field_71476_x.field_72308_g instanceof EntityPlayer) {
               var1.releaseSwing();
               var1.pendingSwing = var0;
               return true;
            }

            if (var1.pendingSwing != null) {
               var1.releaseSwing();
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void releaseSwing() {
      Packet var1 = this.pendingSwing;
      this.pendingSwing = null;
      NetHandlerPlayClient var2 = Minecraft.func_71410_x().func_147114_u();
      if (var1 != null && var2 != null) {
         this.releasingSwing = true;

         try {
            var2.func_147297_a(var1);
         } finally {
            this.releasingSwing = false;
         }
      }
   }

   private void payOwedSwing(Minecraft var1) {
      if (this.swingOwed && var1.field_71439_g != null && !var1.field_71439_g.func_71039_bw()) {
         var1.field_71439_g.func_71038_i();
      }

      this.swingOwed = false;
   }

   private void followUpHit(Minecraft var1) {
      if (this.checkTargetId >= 0) {
         Entity var2 = var1.field_71441_e != null ? var1.field_71441_e.func_73045_a(this.checkTargetId) : null;
         if (!(var2 instanceof EntityPlayer)) {
            this.checkTargetId = -1;
         } else {
            EntityPlayer var3 = (EntityPlayer)var2;
            if (!this.checkHurtSeen) {
               boolean var14 = var3.field_70737_aN > this.checkPrevHurt;
               this.checkPrevHurt = var3.field_70737_aN;
               if (var14) {
                  this.checkHurtSeen = true;
                  this.checkHurtTick = this.tickCounter;
                  this.checkStartX = var3.field_70165_t;
                  this.checkStartZ = var3.field_70161_v;
               } else if (this.tickCounter - this.checkSentTick > 20) {
                  this.checkTargetId = -1;
                  if (this.debug.getBoolean()) {
                     Conditions.message(
                        this.fishing ? S.d("DNzDfIYRYkRgS5limGHtm1R7", -1516443837) : S.d("wFL8W4RCSTxTPo4pk9APUw==", -2037437037),
                        S.d(
                           "BfRA+LsRVFUgMfyC3FdhLNzs4hRusMmn/bYmqW4e0WIbpjvwGIbJsB8c2CMIlquiKL1APC+ojDItRRhPGqo4rBuQC5Ph+6BYwKHs8ksmJI2tAe8/514V6ycjaf9rnPkF9cfWZwUiYOAvTK2KPAumg4csOJ8125XoEiL8ZpwpEg5vulamWN4evh/eyY6WfyTTbx4ej+UWKadJ2wihNQ+dikuIOh8=",
                           2114995361
                        )
                     );
                  }
               }
            } else if (this.tickCounter - this.checkHurtTick >= 6) {
               this.checkTargetId = -1;
               if (this.debug.getBoolean()) {
                  double var4 = var3.field_70165_t - this.checkStartX;
                  double var6 = var3.field_70161_v - this.checkStartZ;
                  double var8 = Math.hypot(var4, var6);
                  float var10 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float var11 = Math.abs(MathHelper.func_76142_g(var10 - this.checkTurnYaw));
                  float var12 = Math.abs(MathHelper.func_76142_g(var10 - this.checkAwayYaw));
                  String var13 = var8 < 0.3
                     ? S.d("DQi98/2VN15KqRJO521I29CuzTf3rjEzvKwSFA==", 2050854903)
                     : (
                        var11 + 20.0F < var12
                           ? S.d("bLtFwmbAvyf8d08cyRhYytR0BgJS0RoxYo69rWlHVnI=", 633260861)
                           : (
                              var12 + 20.0F < var11
                                 ? S.d(
                                    "HWsNf47I92iIIPomS/s6q9QexoLKvUoILE8ljdWn/ipmyWI1xFaKM84eEw0iMX5JrO2kClgMlGi4iwjLTU0De8rLG07nFa7FcSuAmPRavtAQDj+E9Rs=",
                                    110987932
                                 )
                                 : S.d("EfAp/ekjuVNvtc1YdCjYICigdW2Lphzv4Xw5uCND0H+liYcBNgnTRa6KQPt4jywh", 171224163)
                           )
                     );
                  Conditions.message(
                     this.fishing ? S.d("9RIs+gRmRDhDqpUqufbyBNqe", -306414757) : S.d("pUojsobdaJfb9scm687U4Q==", -2142710248),
                     String.format(
                        S.d(
                           "CA+qc63BBoZjx8zC5VvJ3gwcRyP3wcEQrIQA3jLd89g8tdp4pifcyD8OuDijYh0Wis3j6Tm77/8y5sacZU4tiKlgfRb6sirT09+ePYCJFqwQEIAuE44b725fb6YM9Zh244y1Jds9canFoaYM5X7IFkEk2BvbmSa7+ENdW9Wud+QAVmJT0zhzJM2NuMw/K/h3IjXwT8ChLBdwwYg1s1kMqfKQTs+yOzGlfH5RVVtxREBtn3VNQFQvPmy5Ne1wKK2GsCVLsYvJWp7pkjoYAUFg9g==",
                           702562193
                        ),
                        var13,
                        var11,
                        var12,
                        var8,
                        this.checkKnockbackItem
                           ? S.d("Nu2iTsZzMMxQxyoXK3im4mKyO9WbmP7rdE9rkQwCNTrvwZpT", -777500966)
                           : (
                              this.checkServerSprint
                                 ? S.d("Sbfpx0bni89CUN9sbqm0ERs6BiPGYs88mx0=", 231720589)
                                 : S.d(
                                    "idChU2EJlQzRguwH4yBdCBPHFnEku6L85NMVnPWnJKlR3yuhAePIy6BL+5UGTlTTEWGaipsgBOeLH3z8LK6lyi7xlrIKGKJfAajIAr0VRqC5lXsIMHtxKPsCvcqW0TE0whRs68kK9RU=",
                                    596442496
                                 )
                           ),
                        this.measuredRtt < 0.0
                           ? S.d("0Y30m0hiRNlN8TYVQKBqpkd4BMr4R/Il55gX0DJaYq0=", 464202314)
                           : String.format(S.d("Z28iv2AvUWOB9ONepNVJ1nwS83k=", 324080382), this.measuredRtt),
                        this.hurtTimeLimit(var1)
                     )
                  );
               }
            }
         }
      }
   }

   private boolean active() {
      return this.enabled.getBoolean() || Recovered_21.isEnabled();
   }

   private Float chooseYaw(Minecraft var1, EntityPlayer var2) {
      return this.chooseYaw(var1, var2, true);
   }

   private Float chooseYaw(Minecraft var1, EntityPlayer var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      if (this.enabled.getBoolean() && var3) {
         boolean var5 = this.displaceLeft;
         String var6 = this.displaceAllowed(var1, var2);
         Float var7 = null;
         if (var6 == null) {
            var7 = this.pushYaw(var1, var2);
            if (var7 != null && !this.withinMaxTurn(var1, var7) && this.combos.remove(var2.func_145782_y()) != null) {
               var7 = this.pushYaw(var1, var2);
            }

            if (var7 == null) {
               var6 = S.d("Ex+coIzB+ZT9QBMSggJfceT4ZBWwO8ni9oWNM0fac+S8u2y6Eo46z/uINiXD6PwM6dI=", 1296129205);
            } else if (!this.withinMaxTurn(var1, var7)) {
               var6 = String.format(
                  S.d("4V8YpR+HmzbStXB2pjLoQ7abzykzOshJPqJw23S9yUWYXXHewwoRVpvqZ4QGrfu5AxCz3vqss4KZczTr", 1037169939),
                  Math.abs(MathHelper.func_76142_g(var7 - RotationManager.get().getSentYaw())),
                  this.maxTurn.getInt(180)
               );
            }
         }

         if (var6 == null) {
            this.fishing = false;
            return var7;
         }

         this.displaceLeft = var5;
         var4.append(var6);
      }

      if (Recovered_21.isEnabled()) {
         String var8 = fisherAllowed(var1, var2);
         if (var8 == null) {
            var8 = Recovered_21.whyNot(var1, var2);
         }

         if (var8 == null) {
            this.fishing = true;
            if (Recovered_21.voidOn()) {
               Float var9 = this.voidYawNear(var1, var2, 6);
               if (var9 != null) {
                  return var9;
               }
            }

            return Recovered_21.pullYaw(var1, var2);
         }

         var4.append(var4.length() == 0 ? "" : S.d("2n6m5Q==", 890554326)).append(S.d("3znVES3nOmujuYSRaqWPdzQpAxxMzA==", 878339127)).append(var8);
      }

      this.lastWhyNot = var4.toString();
      return null;
   }

   private String displaceAllowed(Minecraft var1, EntityPlayer var2) {
      if (Bots.isBot(var1, var2)) {
         return S.d("LdbDYRh4", -1073829491);
      } else if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return S.d("w+buFBxb+YreG1d/Be+yOw==", 424842292);
      } else {
         return this.hasKnockback.getBoolean() && !holdsKnockback(var1.field_71439_g)
            ? S.d("EH4LGKxExfpcSo4SwzZ5LmPsKSjZaDPD/1f+MoebG9hxBw==", 1436616643)
            : null;
      }
   }

   private static String fisherAllowed(Minecraft var0, EntityPlayer var1) {
      if (Bots.isBot(var0, var1)) {
         return S.d("Rjic060J", -1250955689);
      } else if (Recovered_21.ignoresTeammates() && Teams.isTeammate(var0, var1)) {
         return S.d("YsptsXXbeiUxMWdg/yu1Cg==", 787081284);
      } else {
         return Recovered_21.needsKnockbackItem() && !holdsKnockback(var0.field_71439_g)
            ? S.d("jM6MIHTS1EG9aOsI0TEr6ptMY8RGGYhRhOzP9Vgvy+a2VA==", 191710494)
            : null;
      }
   }

   private boolean attackHeld(Entity var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (!this.reissuing
         && this.active()
         && var2.field_71439_g != null
         && var2.field_71441_e != null
         && !Claims.blocked(this, Claims.Resource.LOOK)
         && var1 instanceof EntityPlayer) {
         EntityPlayer var3 = (EntityPlayer)var1;
         if (this.state != 0) {
            return var3.func_145782_y() == this.targetId;
         }

         if (this.blatant()) {
            boolean var4 = this.displaceLeft;
            boolean var5 = this.blatantSkip(var2, var3) == null && this.chooseYaw(var2, var3) != null && !this.fishing;
            this.displaceLeft = var4;
            this.preferredId = var3.func_145782_y();
            this.preferredTick = this.tickCounter;
            if (var5) {
               this.swallowedTick = this.tickCounter;
               return true;
            }

            if (!Recovered_21.isEnabled()) {
               return false;
            }
         }

         boolean var9 = this.blatant();
         this.skipModule = this.enabled.getBoolean() && !var9 ? S.d("Cru9Ne2yqT4Yxt3Dr83KjQ==", 380604316) : S.d("xPQBU61U/On5phTfy4Ju9vBC", -553050935);
         if (!underCrosshair(var2, var3)) {
            this.noteSkip(var3, S.d("ydRpAjKesJGXo4udFJWtwsnoqLsNsN1OTDbRJe/GPMxn468iwfPhukQv0RJHVqoQ", -1607009115));
            return false;
         } else {
            String var10 = this.skipReason(var2, var3);
            if (var10 != null) {
               this.noteSkip(var3, var10);
               return false;
            } else {
               Float var6 = this.chooseYaw(var2, var3, !var9);
               if (var6 == null) {
                  this.noteSkip(var3, this.lastWhyNot);
                  return false;
               } else {
                  long var7 = System.currentTimeMillis();
                  this.lastDisplaceAt = var7;
                  this.waitTargetId = var3.func_145782_y();
                  this.waitSince = this.tickCounter;
                  this.targetId = var3.func_145782_y();
                  this.displaceYaw = var6;
                  this.state = 1;
                  this.sprintResetDone = false;
                  this.heldHit = true;
                  this.retries = 0;
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && this.state == 1) {
         if (Claims.blocked(this, Claims.Resource.LOOK)) {
            this.state = 0;
            this.payOwedSwing(var2);
         } else if (var2.field_71462_r != null && !Recovered_3n.walking()) {
            this.state = 0;
            this.swingOwed = false;
         } else if (this.autoSprint.getBoolean() && !this.sprintResetDone && ServerSprint.spent() && GameAccess.serverSprinting(var2.field_71439_g)) {
            ServerSprint.requestStop();
            this.sprintResetDone = true;
         } else {
            this.sprintResetDone = false;
            float var3 = RotationManager.get().getSentYaw();
            float var4 = var3 + MathHelper.func_76142_g(this.displaceYaw - var3);
            float var5 = RotationManager.get().getSentPitch();
            float[] var6 = this.jittered(var4, var3, var5);
            float var7 = var2.field_71474_y.field_74341_c;
            this.turnYaw = AngleUtils.quantize(var6[0], var3, var7, true);
            this.turnPitch = AngleUtils.clampPitch(AngleUtils.quantize(var6[1], var5, var7, false));
            this.turnPitchForced = this.randomOffset.getInt(5) > 0;
            RotationManager.get().aim(this, 60, this.turnYaw, this.turnPitch, true);
            this.forceForwardWasUsed = false;
            boolean var8 = true;
            this.sprintWanted = var8 && this.autoSprint.getBoolean();
            this.forceForward = var8 && (movementKeyDown(var2) || this.autoSprint.getBoolean());
            this.armWire = true;
            this.state = 2;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase != TickEvent.Phase.START) {
         this.releaseSwing();
         this.forceForward = false;
         this.sprintWanted = false;
         this.armWire = false;
         this.tickCounter++;
         this.updateHitWait(var2);
         if (this.sentCheckAt != 0L && this.tickCounter - this.sentCheckTick >= 2) {
            if (t.lastAttackOnWire() < this.sentCheckAt) {
               this.checkTargetId = -1;
               Conditions.message(
                  this.fishing ? S.d("peyb60j0MggJAR4lkuy+blTW", -396739976) : S.d("QQ+GrugU8Oa2KoTCfrQUBw==", -458940745),
                  S.d(
                     "DX03qGLNKwHUMBXmujI/MsaUxhXxhwkQ8VKYxayRf1Ec/ZC0vWqCrbUpWPn1+9ei7EHlq37pKkm8uVqHNgVM3hKqrQ22x415+LqP61FFr8Af6wkXWKmvIH0at6Xo+LBvHkW1Llimjiq+yWbKnF4Mg1QwG6Bc4w7htxw=",
                     -660037089
                  )
               );
            }

            this.sentCheckAt = 0L;
         }

         this.followUpHit(var2);
         this.updateProbe(var2);
         this.blatantTick(var2);
         if (this.active()) {
            t.ensurePlaced();
         }

         if (this.spamSwingOwed) {
            this.spamSwingOwed = false;
            if (this.state != 0) {
               this.swingOwed = true;
            } else if (var2.field_71439_g != null && !var2.field_71439_g.func_71039_bw()) {
               var2.field_71439_g.func_71038_i();
               this.releaseSwing();
            }
         }

         this.updateArrow(var2);
      } else {
         if (this.state == 2 && !RotationManager.get().sentBy(this)) {
            this.state = ++this.retries <= 3 && var2.field_71439_g != null && this.active() ? 1 : 0;
            if (this.state == 0) {
               this.payOwedSwing(var2);
            }

            if (this.state == 0 && this.debug.getBoolean()) {
               Conditions.message(
                  this.fishing ? S.d("xF6SEJsr2p4Vb0tF32YWqDzb", 1416810812) : S.d("zXXqZpNSJ77RMBjh/tZrMg==", 395063986),
                  S.d(
                     "0xVCQ4Q9NWd3qDnzZIJFHr9WHIBdmk3mroocXLafVvWszCDQVPCgZ4jBOLFQYTbgpueSJGRgTfCYClTK7JyXZFGpNfmYWvaJvrR/9pMdhIGYpUpi5L5d68LoRhzvf550wYN6B4RUiSkBes4CZ/lnM7bI",
                     1354115339
                  )
               );
            }
         } else if (this.state == 2) {
            this.state = 0;
            this.attack(var2);
         } else if (this.state == 1 && (var2.field_71439_g == null || !this.active())) {
            this.state = 0;
            this.payOwedSwing(var2);
         }
      }
   }

   private void updateHitWait(Minecraft var1) {
      if (this.waitTargetId >= 0) {
         Entity var2 = var1.field_71441_e != null ? var1.field_71441_e.func_73045_a(this.waitTargetId) : null;
         boolean var3 = var2 instanceof EntityPlayer && ((EntityPlayer)var2).field_70737_aN > this.hurtTimeLimit(var1);
         if (var3 || var2 == null || this.tickCounter - this.waitSince >= 12) {
            this.waitTargetId = -1;
         }
      }
   }

   public static void onQueued(Packet<?> var0) {
      f var1 = instance;
      if (var1 != null && var1.armWire && var0 instanceof C03PacketPlayer) {
         var1.armWire = false;
         if (!RotationManager.get().isOwner(var1)) {
            return;
         }

         EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
         t.forceNextMovementLook(
            var1.turnYaw,
            var1.turnPitchForced ? var1.turnPitch : Float.NaN,
            var2 != null ? var2.field_70177_z : var1.turnYaw,
            var2 != null ? var2.field_70125_A : 0.0F
         );
      }
   }

   private void attack(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var2 != null && var1.field_71441_e != null && var1.field_71442_b != null) {
         Entity var3 = var1.field_71441_e.func_73045_a(this.targetId);
         if (var2.func_71039_bw()) {
            this.swingOwed = false;
         } else {
            boolean var4 = !(var3 instanceof EntityPlayer) || var3.field_70128_L;
            boolean var5 = !var4 && (this.heldHit ? reachTo(var2, var3) > 3.0 || !inSight(var1, var2, var3) : reachTo(var2, var3) > 3.3);
            if (!var4 && !var5) {
               if (this.debug.getBoolean()) {
                  this.sentCheckAt = System.nanoTime();
                  this.sentCheckTick = this.tickCounter;
                  float var6 = MathHelper.func_76142_g(this.turnYaw - var2.field_70177_z);
                  Float var7 = t.lastForcedYaw();
                  Conditions.message(
                     this.fishing ? S.d("9WbaRyuOeFpsSWbiUawn7ETj", 1738565802) : S.d("hFo9gKrieQpmUSzRpZjdSA==", 829964709),
                     String.format(
                        S.d(
                           "4w+Pra8bqr8Kku4hnyL6WkiHWGl6nwmLczPvl2kMzUNF4NM1YKZVmbIzngxcwMeSmBXw56j9MPFZI85mm47kQayeaNkgvvqqn2PYwv/XOqzqyHo5LCkyjVkunyER67WNMe9EGt99zShHOmKaVOY=",
                           -204664723
                        ),
                        var6,
                        this.turnYaw,
                        var7 == null ? S.d("FT3CKZf18u1QMXdUM82NOqQi", 1772751137) : String.format(S.d("FzfFyAtUFhiLmahA", -876796705), var7),
                        var3.func_70005_c_()
                     )
                  );
               }

               this.checkServerSprint = ServerSprint.sprinting(var2);
               this.checkKnockbackItem = holdsKnockback(var2);
               this.swingOwed = false;
               var2.func_71038_i();
               this.reissuing = true;

               try {
                  var1.field_71442_b.func_78764_a(var2, var3);
               } finally {
                  this.reissuing = false;
               }

               double var12 = var3.field_70165_t - var2.field_70165_t;
               double var8 = var3.field_70161_v - var2.field_70161_v;
               this.checkAwayYaw = (float)Math.toDegrees(Math.atan2(-var12, var8));
               this.checkTurnYaw = this.turnYaw;
               this.checkSentTick = this.tickCounter;
               this.checkHurtSeen = false;
               this.checkPrevHurt = ((EntityPlayer)var3).field_70737_aN;
               this.checkTargetId = var3.func_145782_y();
               this.compensateNext = this.forceForwardWasUsed && !this.fishing;
               this.forceForwardWasUsed = false;
            } else {
               this.payOwedSwing(var1);
               if (this.debug.getBoolean()) {
                  Conditions.message(
                     this.fishing ? S.d("3oAbcJNOw1vFM0SPPdlOjKPw", -394025895) : S.d("YxoMOW7PuSUALDzhqBzmuA==", -1492009176),
                     var4
                        ? S.d("gzT3H7l0gdZp1SBRAvXx9gxX2BwzS90LCt+PsYKt/eoUPEJOMlEk0yul0522OMg9nPKsiDg+7MwzHli3U41l2jaOkASNPVsy", 1525396303)
                        : S.d(
                           "Nel9fMjaqzzPSU9VJwdt4jJ008Yp9i9FEPrWaeNMxG6vN2W4bNxvIgn87NTHylgYInbHu3yvjboBbmfG2r8VG16jdJlBxOq6fgfe3QohY04dKPPDlmC1WIQglxuxVuMdBoEXtRERkG5BBvuo8pZtfcPhcXsB7BxP/nH2O3I2C+qrIyPonv2sRFqYZEI=",
                           -814573304
                        )
                  );
               }
            }
         }
      } else {
         this.swingOwed = false;
      }
   }

   public static boolean keepsSprint() {
      f var0 = instance;
      return var0 != null && var0.sprintWanted && RotationManager.get().isOwner(var0);
   }

   public static void adjustInput(MovementInput var0) {
      float[] var1 = adjust(var0.field_78900_b, var0.field_78902_a, var0.field_78899_d);
      var0.field_78900_b = var1[0];
      var0.field_78902_a = var1[1];
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      float[] var1 = adjust(var0.field_70701_bs, var0.field_70702_br, var0.func_70093_af() || var0.func_71039_bw());
      var0.field_70701_bs = var1[0];
      var0.field_70702_br = var1[1];
   }

   private static float[] adjust(float var0, float var1, boolean var2) {
      f var3 = instance;
      if (var3 != null && var2) {
         var3.compensateNext = false;
         return new float[]{var0, var1};
      }

      if (var3 != null) {
         boolean var4 = RotationManager.get().isOwner(var3);
         if (var4 && var3.sprintWanted) {
            EntityPlayerSP var5 = Minecraft.func_71410_x().field_71439_g;
            if (var5 != null && !var5.func_70051_ag() && canStartSprint(var5)) {
               var5.func_70031_b(true);
            }
         }

         var3.compensateNext = false;
      }

      return new float[]{var0, var1};
   }

   private void blatantTick(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.blatant() && this.state == 0 && var2 != null && var1.field_71441_e != null && var1.field_71462_r == null) {
         boolean var3 = var1.field_71474_y.field_74312_F.func_151470_d() || this.tickCounter - this.lastClickTick <= 1;
         if (var3 && !var2.func_71039_bw() && !InputLock.locked() && !Claims.blocked(this, Claims.Resource.LOOK)) {
            if (var1.field_71476_x == null || var1.field_71476_x.field_72313_a != MovingObjectType.BLOCK) {
               long var4 = System.currentTimeMillis();
               this.blatantRounds.values().removeIf(var1x -> this.tickCounter - var1x > 100);
               ArrayList var6 = new ArrayList();

               for (EntityPlayer var8 : var1.field_71441_e.field_73010_i) {
                  if (var8 != var2 && this.blatantSkip(var1, var8) == null) {
                     var6.add(var8);
                  }
               }

               var6.sort((var1x, var2x) -> Double.compare(reachTo(var2, var1x), reachTo(var2, var2x)));
               if (this.preferredId >= 0 && this.tickCounter - this.preferredTick <= 10) {
                  for (int var14 = 0; var14 < var6.size(); var14++) {
                     if (((EntityPlayer)var6.get(var14)).func_145782_y() == this.preferredId) {
                        EntityPlayer var16 = (EntityPlayer)var6.get(var14);
                        var6.clear();
                        var6.add(var16);
                        break;
                     }
                  }
               }

               for (EntityPlayer var17 : var6) {
                  Integer var9 = this.blatantRounds.get(var17.func_145782_y());
                  boolean var10 = var9 == null || this.tickCounter - var9 >= 10;
                  int var11 = (int)Math.ceil(this.blatantDelay.getInt(0) / 50.0);
                  if (var10 || var11 <= 0 || this.tickCounter - var9 >= var11) {
                     boolean var12 = this.displaceLeft;
                     Float var13 = this.chooseYaw(var1, var17);
                     if (var13 != null && !this.fishing) {
                        if (var10) {
                           this.blatantRounds.put(var17.func_145782_y(), this.tickCounter);
                        }

                        this.lastDisplaceAt = var4;
                        this.targetId = var17.func_145782_y();
                        this.displaceYaw = var13;
                        this.state = 1;
                        this.sprintResetDone = false;
                        this.heldHit = false;
                        this.retries = 0;
                        return;
                     }

                     this.displaceLeft = var12;
                  }
               }
            }
         }
      }
   }

   private String blatantSkip(Minecraft var1, EntityPlayer var2) {
      if (!var2.field_70128_L && var2.field_70725_aQ == 0 && !var2.func_175149_v()) {
         if (reachTo(var1.field_71439_g, var2) > 3.0) {
            return S.d("e0A5JCkBuXn7iJiZc7u5CE2RERfAaQRa", 278477945);
         } else {
            String var3 = this.displaceAllowed(var1, var2);
            if (var3 != null) {
               return var3;
            } else {
               boolean var4 = holdsKnockback(var1.field_71439_g);
               if (var4 || var1.field_71439_g.func_70051_ag() || this.autoSprint.getBoolean() && canStartSprint(var1.field_71439_g)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("adf2kgg54NsBGkrX5ZI4BLpgN0mfym6ffSJff9pWl3hqAJIoimhHw+NerqU9YOVOVxaho+eeKKAqnOeZYZY=", -128190406)
                     : null;
               } else {
                  return S.d("zj01WGVpjqUPrdqpF/HPl057xQAUF5pWX8p+qdYsnENLinre9bHiMLwbetZD2wuh0toJlkIA1mP+ZcK91sPAGQ==", 1129253749);
               }
            }
         }
      } else {
         return S.d("gxoOQ4ZqDRQ=", -811959157);
      }
   }

   private String skipReason(Minecraft var1, EntityPlayer var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         return S.d("ID5CGQUkF8eEFExZ0na4ItDmux+YHeViQ13Wuje090W5qNAHocBas9IFSqJaxcRrexmVSrr9", 1073124995);
      }

      if (!var2.field_70128_L && var2.field_70725_aQ == 0) {
         if (reachTo(var1.field_71439_g, var2) > 3.0) {
            return S.d("29lUM+vGYFq96E4DxKFxlk7s1eYX8bB3/n4v4M5XM6XXfak8aSk=", -2055759513);
         } else {
            int var3 = this.hurtTimeLimit(var1);
            if (var2.field_70737_aN > var3) {
               return S.d("nRmnxHu/DbvAds9QfeWUngKqIlejS4gHDMHcW3eH6i0=", 599380236)
                  + var2.field_70737_aN
                  + S.d("rL4VgGm9", 668937449)
                  + var3
                  + S.d("U4z56trEjfLr/hzFGMk3kwspOrxgHHNUT/7iLozjcAfSFkAh8yU=", -30734182);
            } else if (var2.func_145782_y() == this.waitTargetId) {
               return S.d("2cn0kc9iKVhE0KFtzPWYmYl+XSb1gtHZTYIu+mPOhScf3zXm51EAx5fDO4dcwOMbLln7k1Piw9WPjpARXlkyOgoMIZi3opHQ", 718885363);
            } else if (System.currentTimeMillis() - this.lastDisplaceAt < this.delay.getInt(0)) {
               return S.d("s2ei63yediG68qdg+vv5IfvH", -1620933966);
            } else {
               boolean var4 = holdsKnockback(var1.field_71439_g);
               if (var4 || var1.field_71439_g.func_70051_ag() || this.autoSprint.getBoolean() && canStartSprint(var1.field_71439_g)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("mUKJxVTfe7stIpWei0E1Szok7Ihcp5wH5p4hArf/lmCVqc5C02Lsnf79FO/94JLHU3a1bz+m3+34OdnS6kY=", -948442142)
                     : null;
               } else {
                  return S.d("Z9JuBDsSaH/7JpkQqGs6z/qNXw+HFz4JJxUBleSCIJu3wvOgWRYViTKe4jnN1rhiFHfszq+eH0J+Mabk1cCF8g==", 1529996463);
               }
            }
         }
      } else {
         return S.d("KySpAhIaOMlXTGsw05D5giq9jqU1+A==", -1599926935);
      }
   }

   private void noteSkip(EntityPlayer var1, String var2) {
      if (this.debug.getBoolean()) {
         long var3 = System.currentTimeMillis();
         if (!var2.equals(this.lastSkip) || var3 - this.lastSkipAt >= 500L) {
            this.lastSkip = var2;
            this.lastSkipAt = var3;
            Conditions.message(
               this.skipModule, S.d("rCKPG66wzlGt+5KkBrfDgwQ0gp56FlQm2Ss8Yg==", 819187513) + var1.func_70005_c_() + S.d("I2TQtCqU", 1343997633) + var2
            );
         }
      }
   }

   private static boolean canStartSprint(EntityPlayerSP var0) {
      return (var0.func_71024_bL().func_75116_a() > 6 || var0.field_71075_bZ.field_75101_c)
         && !var0.func_71039_bw()
         && !var0.func_70644_a(Potion.field_76440_q)
         && !var0.func_70093_af()
         && !var0.field_70123_F;
   }

   private static boolean holdsKnockback(EntityPlayerSP var0) {
      return EnchantmentHelper.func_77501_a(var0) > 0;
   }

   private static boolean movementKeyDown(Minecraft var0) {
      return var0.field_71474_y.field_74351_w.func_151470_d()
         || var0.field_71474_y.field_74368_y.func_151470_d()
         || var0.field_71474_y.field_74370_x.func_151470_d()
         || var0.field_71474_y.field_74366_z.func_151470_d();
   }

   private EntityPlayer crosshairPlayer(Minecraft var1) {
      MovingObjectPosition var2 = var1.field_71476_x;
      if (var2 != null && var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g instanceof EntityPlayer) {
         EntityPlayer var3 = (EntityPlayer)var2.field_72308_g;
         return !var3.field_70128_L && var3.field_70725_aQ == 0 && !(reachTo(var1.field_71439_g, var3) > 3.0) ? var3 : null;
      } else {
         return null;
      }
   }

   private Float pushYaw(Minecraft var1, EntityPlayer var2) {
      String var3 = this.direction.getString();
      if (!S.d("SpNnamrrIhk=", 1114350976).equals(var3) && !S.d("x7akiQ0UvrIweQ==", 1069954021).equals(var3)) {
         long var13 = System.currentTimeMillis();
         f.Combo var6 = this.combos.get(var2.func_145782_y());
         if (var6 != null && var13 - var6.at <= 1000L) {
            double var14 = var2.field_70165_t - var1.field_71439_g.field_70165_t;
            double var9 = var2.field_70161_v - var1.field_71439_g.field_70161_v;
            double var11 = Math.toRadians(var6.yaw);
            this.displaceLeft = var14 * Math.cos(var11) + var9 * Math.sin(var11) < 0.0;
            return var6.yaw;
         }

         Float var7 = this.dynamicYaw(var1, var2);
         if (var7 != null) {
            if (this.combos.size() > 32) {
               Iterator var8 = this.combos.values().iterator();

               while (var8.hasNext()) {
                  if (var13 - ((f.Combo)var8.next()).at > 1000L) {
                     var8.remove();
                  }
               }
            }

            this.combos.put(var2.func_145782_y(), new f.Combo(var7, var13));
         }

         return var7;
      } else {
         this.displaceLeft = S.d("jgYBw+fTUAI=", -1114877892).equals(var3);
         float var4 = var1.field_71439_g.field_70177_z;
         float var5 = this.yawOffset.getInt(90);
         return this.displaceLeft ? var4 - var5 : var4 + var5;
      }
   }

   private Float dynamicYaw(Minecraft var1, EntityPlayer var2) {
      double var3 = this.kbTravel(var1);
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;

      for (int var11 = 0; var11 < 32; var11++) {
         double var12 = (Math.PI * 2) * var11 / 32.0;
         double var14 = Math.cos(var12);
         double var16 = Math.sin(var12);
         double var18 = this.scorePath(var1, var2, var14, var16);
         if (var18 > 0.0) {
            var18 *= this.landingOpenness(var1, var2, var14, var16, var3);
         }

         if (var18 > var9) {
            var9 = var18;
            var5 = var14;
            var7 = var16;
         }
      }

      if (var9 <= 0.0) {
         return null;
      }

      double var20 = var2.field_70165_t - var1.field_71439_g.field_70165_t;
      double var13 = var2.field_70161_v - var1.field_71439_g.field_70161_v;
      double var15 = var2.field_70165_t + var5 - var1.field_71439_g.field_70165_t;
      double var17 = var2.field_70161_v + var7 - var1.field_71439_g.field_70161_v;
      this.displaceLeft = var20 * var17 - var13 * var15 < 0.0;
      return (float)(Math.toDegrees(Math.atan2(var7, var5)) - 90.0);
   }

   private double scorePath(Minecraft var1, EntityPlayer var2, double var3, double var5) {
      double var7 = -var5;
      double var9 = var3;
      double var11 = 0.0;
      double var13 = 0.0;
      int var15 = 0;
      AxisAlignedBB var16 = var2.func_174813_aQ().func_72331_e(0.03, 0.0, 0.03);

      for (int var17 = 1; var17 <= 24; var17++) {
         double var18 = var17 * 0.5;
         if (!pathClear(var1, var2, var16, var3, var5, var13, var18)) {
            break;
         }

         var13 = var18;
         boolean var20 = false;

         for (int var21 = -1; var21 <= 1; var21++) {
            double var22 = var2.field_70165_t + var3 * var18 + var7 * var21 * 0.45;
            double var24 = var2.field_70161_v + var5 * var18 + var9 * var21 * 0.45;
            if (isVoidColumn(var1, var22, var2.field_70163_u, var24)) {
               var11 += (var21 == 0 ? 1.4 : 1.0) * (12.5 - var18);
               var20 |= var21 == 0;
            }
         }

         if (var20) {
            var11 += ++var15 * 2.0;
         } else {
            var15 = 0;
         }
      }

      return var11;
   }

   private static boolean pathClear(Minecraft var0, EntityPlayer var1, AxisAlignedBB var2, double var3, double var5, double var7, double var9) {
      for (double var11 = var7 + 0.25; var11 <= var9 + 1.0E-4; var11 += 0.25) {
         if (!var0.field_71441_e.func_72945_a(var1, var2.func_72317_d(var3 * var11, 0.0, var5 * var11)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private static boolean isVoidColumn(Minecraft var0, double var1, double var3, double var5) {
      int var7 = MathHelper.func_76128_c(var1);
      int var8 = MathHelper.func_76128_c(var5);
      int var9 = MathHelper.func_76128_c(var3) - 1;
      int var10 = Math.max(0, var9 - 10);

      for (int var11 = var9; var11 >= var10; var11--) {
         if (!var0.field_71441_e.func_175623_d(new BlockPos(var7, var11, var8))) {
            return false;
         }
      }

      return true;
   }

   private Float voidYawNear(Minecraft var1, EntityPlayer var2, int var3) {
      int var4 = MathHelper.func_76128_c(var2.field_70165_t);
      int var5 = MathHelper.func_76128_c(var2.field_70161_v);
      double var6 = Double.MAX_VALUE;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = -var3; var10 <= var3; var10++) {
         for (int var11 = -var3; var11 <= var3; var11++) {
            double var12 = var10 * var10 + var11 * var11;
            if (!(var12 < 1.0)
               && !(var12 > (double)var3 * var3)
               && var12 < var6
               && isVoidColumn(var1, var4 + var10 + 0.5, var2.field_70163_u, var5 + var11 + 0.5)) {
               var6 = var12;
               var8 = var10;
               var9 = var11;
            }
         }
      }

      return var6 == Double.MAX_VALUE ? null : (float)(Math.toDegrees(Math.atan2(var9, var8)) - 90.0);
   }

   private double kbTravel(Minecraft var1) {
      int var2 = 1;
      if (var1.field_71439_g != null) {
         var2 += EnchantmentHelper.func_77501_a(var1.field_71439_g);
      }

      return 2.0 + var2 * 2.5;
   }

   private double landingOpenness(Minecraft var1, EntityPlayer var2, double var3, double var5, double var7) {
      int var9 = MathHelper.func_76128_c(var2.field_70165_t + var3 * var7);
      int var10 = MathHelper.func_76128_c(var2.field_70161_v + var5 * var7);
      int var11 = MathHelper.func_76128_c(var2.field_70163_u);
      double var12 = 64.0;

      for (int var14 = -8; var14 <= 8; var14++) {
         for (int var15 = -8; var15 <= 8; var15++) {
            double var16 = var14 * var14 + var15 * var15;
            if (var16 < var12 && landColumn(var1, var9 + var14, var11, var10 + var15)) {
               var12 = var16;
            }
         }
      }

      return 0.25 + 0.75 * Math.min(1.0, Math.sqrt(var12) / 8.0);
   }

   private static boolean landColumn(Minecraft var0, int var1, int var2, int var3) {
      for (int var4 = var2 + 1; var4 >= var2 - 3; var4--) {
         BlockPos var5 = new BlockPos(var1, var4, var3);
         if (!var0.field_71441_e.func_175623_d(var5) && var0.field_71441_e.func_180495_p(var5).func_177230_c().func_149688_o().func_76230_c()) {
            return true;
         }
      }

      return false;
   }

   private void updateArrow(Minecraft var1) {
      if (this.active() && this.showDirection.getBoolean() && var1.field_71439_g != null && var1.field_71441_e != null) {
         EntityPlayer var2 = this.crosshairPlayer(var1);
         boolean var3 = this.displaceLeft;
         boolean var4 = this.fishing;
         Float var5 = var2 != null ? this.chooseYaw(var1, var2) : null;
         this.displaceLeft = var3;
         this.fishing = var4;
         if (var5 != null) {
            this.arrowTarget = var2;
            this.arrowYaw = var5;
            this.arrowSeenAt = System.currentTimeMillis();
         }
      } else {
         this.arrowTarget = null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayer var3 = this.arrowTarget;
      Float var4 = this.arrowYaw;
      if (var3 != null && var4 != null && !var3.field_70128_L && this.showDirection.getBoolean() && this.active()) {
         long var5 = System.currentTimeMillis() - this.arrowSeenAt;
         float var7 = var5 <= 60L ? 1.0F : 1.0F - (float)(var5 - 60L) / 250.0F;
         if (var7 <= 0.0F) {
            this.arrowTarget = null;
         } else {
            float var8 = var1.partialTicks;
            double var9 = var3.field_70142_S + (var3.field_70165_t - var3.field_70142_S) * var8 - var2.func_175598_ae().field_78730_l;
            double var11 = var3.field_70137_T
               + (var3.field_70163_u - var3.field_70137_T) * var8
               + var3.field_70131_O * 0.5
               - var2.func_175598_ae().field_78731_m;
            double var13 = var3.field_70136_U + (var3.field_70161_v - var3.field_70136_U) * var8 - var2.func_175598_ae().field_78728_n;
            double var15 = Math.toRadians(var4.floatValue());
            double var17 = -Math.sin(var15);
            double var19 = Math.cos(var15);
            double var21 = var3.field_70130_N * 0.5 + 0.24;
            double var23 = var9 + var17 * var21;
            double var25 = var13 + var19 * var21;
            double var27 = var23 + var17 * 0.74;
            double var29 = var25 + var19 * 0.74;
            double var31 = var23 + var17 * 0.56;
            double var33 = var25 + var19 * 0.56;
            double var35 = var27 + var17 * 0.52;
            double var37 = var29 + var19 * 0.52;
            GL11.glPushMatrix();
            GL11.glPushAttrib(24837);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glDisable(3553);
            GL11.glDisable(2896);
            GL11.glDisable(2929);
            GL11.glDisable(2884);
            GL11.glDepthMask(false);
            GL11.glEnable(2848);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.82F * var7);
            GL11.glBegin(4);
            GL11.glVertex3d(var23, var11, var25);
            GL11.glVertex3d(var27, var11 - 0.08, var29);
            GL11.glVertex3d(var27, var11 + 0.08, var29);
            GL11.glVertex3d(var31, var11 - 0.3, var33);
            GL11.glVertex3d(var35, var11, var37);
            GL11.glVertex3d(var31, var11 + 0.3, var33);
            GL11.glEnd();
            GL11.glLineWidth(2.0F);
            GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.95F * var7);
            GL11.glBegin(2);
            GL11.glVertex3d(var23, var11, var25);
            GL11.glVertex3d(var27, var11 - 0.08, var29);
            GL11.glVertex3d(var31, var11 - 0.3, var33);
            GL11.glVertex3d(var35, var11, var37);
            GL11.glVertex3d(var31, var11 + 0.3, var33);
            GL11.glVertex3d(var27, var11 + 0.08, var29);
            GL11.glEnd();
            GL11.glDepthMask(true);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
         }
      }
   }

   private static final class Combo {
      final float yaw;
      long at;

      Combo(float var1, long var2) {
         this.yaw = var1;
         this.at = var2;
      }
   }
}
