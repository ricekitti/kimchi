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

public final class h {
   public static final String CAT = S.d("2Hv5XbJcyFxj+MDQjW/6+A==", 297091454);
   public static final String DYNAMIC = S.d("jY34Vn+vB7qGTBDNRSxsFM4a", 1355743288);
   public static final String LEFT = S.d("TXJ/TBKZHIE=", 1840719204);
   public static final String RIGHT = S.d("UJGkpbGxJ/2UpQ==", -488209147);
   private static final String[] DIRECTIONS = new String[]{
      S.d("yfAzw9jJN33dRhKNdN+arPQH", -617326059), S.d("LH22BCU1uwc=", -1653822881), S.d("OUcqziloBob96w==", 728245560)
   };
   public static final String NORMAL = S.d("G6IbnrwEVqZs5Q==", -2109934460);
   public static final String BLATANT = S.d("HZ6nOEyst24=", -844112686);
   private static final String[] MODES = new String[]{S.d("9fiy8ewWl6Oj+A==", 840072417), S.d("I8tNSihAj/o=", -637056161)};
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
   private static h instance;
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
   private String skipModule = S.d("bCKs1IPkxRmyy7XM8izMww==", 1289041674);
   private String lastWhyNot = "";
   private String lastSkip;
   private long lastSkipAt;
   private static final long COMBO_MS = 1000L;
   private final Map<Integer, h.Combo> combos = new HashMap<>();
   private static final int LAND_RADIUS = 8;
   private static final int LAND_UP = 1;
   private static final int LAND_DOWN = 3;

   private float[] jittered(float var1, float var2, float var3) {
      float var4 = this.randomOffset.getInt(5);
      if (var4 <= 0.0F) {
         return new float[]{var1, var3};
      }

      float var5 = MathHelper.wrapAngleTo180_float(var1 - var2);
      float var6 = Math.min(Math.abs(var5), this.random.nextFloat() * var4);
      float var7 = var2 + Math.signum(var5) * (Math.abs(var5) - var6);
      float var8 = var4 * (0.2F + this.random.nextFloat() * 0.3F);
      float var9 = MathHelper.clamp_float(var3 + (this.random.nextBoolean() ? var8 : -var8), -90.0F, 90.0F);
      return new float[]{var7, var9};
   }

   private static boolean inSight(Minecraft var0, EntityPlayerSP var1, Entity var2) {
      Vec3 var3 = var1.getPositionEyes(1.0F);
      double var4 = var2.getCollisionBorderSize();
      AxisAlignedBB var6 = var2.getEntityBoundingBox().expand(var4, var4, var4);
      Vec3 var7 = new Vec3(
         Math.max(var6.minX, Math.min(var3.xCoord, var6.maxX)),
         Math.max(var6.minY, Math.min(var3.yCoord, var6.maxY)),
         Math.max(var6.minZ, Math.min(var3.zCoord, var6.maxZ))
      );
      Vec3 var8 = new Vec3((var6.minX + var6.maxX) / 2.0, (var6.minY + var6.maxY) / 2.0, (var6.minZ + var6.maxZ) / 2.0);
      return var0.theWorld.rayTraceBlocks(var3, var7, false, true, false) == null || var0.theWorld.rayTraceBlocks(var3, var8, false, true, false) == null;
   }

   private static boolean underCrosshair(Minecraft var0, Entity var1) {
      MovingObjectPosition var2 = var0.objectMouseOver;
      return var2 != null && var2.typeOfHit == MovingObjectType.ENTITY && var2.entityHit == var1 ? true : Recovered_0.target() == var1;
   }

   private static double reachTo(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.getPositionEyes(1.0F);
      double var3 = var1.getCollisionBorderSize();
      AxisAlignedBB var5 = var1.getEntityBoundingBox().expand(var3, var3, var3);
      double var6 = Math.max(var5.minX, Math.min(var2.xCoord, var5.maxX));
      double var8 = Math.max(var5.minY, Math.min(var2.yCoord, var5.maxY));
      double var10 = Math.max(var5.minZ, Math.min(var2.zCoord, var5.maxZ));
      double var12 = var2.xCoord - var6;
      double var14 = var2.yCoord - var8;
      double var16 = var2.zCoord - var10;
      return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public h(Configuration var1) {
      Claims.register(this, 60, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK ? h.this.state != 0 : var1 == Claims.Resource.ATTACK && h.isBusy();
         }
      });
      instance = this;
      this.enabled = var1.get(
         S.d("ybrPutiuFkyY9HVMze7ybQ==", 423379657),
         S.d("C5OhlQxuzwllucoMwbE=", 1869318497),
         false,
         S.d(
            "2y22Xnq9gYLZY4iYLk2cj7eydxrzHZvHMhCTvUf4GvxqtAPCZlMQ/YFf7D0B88fL6gdzO0bWO5G2RA9doazgfS2mLIKOn26xseDaFizCCefzY9O8xGYEzLmozoYT73bVKDAZk0gKqUR2m3hr7G4=",
            -379670472
         )
      );
      this.direction = var1.get(
         S.d("yj6iBboZGdBPiXFRD7JjyQ==", -143896794),
         S.d("QxnV/PBtIW5uG4xChw0rIRRK", 124274940),
         S.d("qfmB1mvlFGNdrqaPrn4s+zFS", 1855192687),
         S.d(
            "88/b1xP04iwZ5cmUY+1fNFGl1ZEjoygJ1WPKV78xXSGTdT6OoyNJVpzMWJCYpBOs/OHaMG1LKi7v1qVUwFQmMMhUyNNeXlJ+XmCCfYIZDRCiI9KI++zpsogrlG+HgWnhd1BfLZrMoGPmMfzL8Tyod9ke/tnhpaFRjQd7VHiq7HSmjEqSIlukfqERb6C1qP9/kCxzEuJL+2anpxa2v2VrQy6+2MBSNzK8Eb6oilTFCtXe1oT1+FX5azVl3AxPbfIU1a5Iny17sp8jSpJZBpkr4WCWVV5F0N/sdZpaOuvHZ8y1L+EY1VLC8oaP+I97FDYy0pEelgaoWf9bupLhagm8e4+RURozo3eNuhD75bU4CIk=",
            795734791
         ),
         DIRECTIONS
      );
      this.yawOffset = var1.get(
         S.d("DifsqY+4zwz2Csz/7hrI9w==", 1844819802),
         S.d("zoekdt+911YZxdVef+PmbXoeHc4=", 1014542495),
         90,
         S.d("P9KSmgnrgUvYyd04Lump7KkBzy2kMzEM1WrNOKfrcGy+pzbnR5IKg4UPLW+rkfkmZr7C0HWVCd07AfNv9rY=", 540955576),
         0,
         180
      );
      this.targetHurtTime = var1.get(
         S.d("+l0gm1tdfyh9qzwYFliYbA==", 1320667843),
         S.d("aMa8wZFw/qawO9vrOWXtKpbrPPkjqm+ZzwYWpCltuIk=", 934163811),
         0,
         S.d(
            "wo9L9BSyT+3aHu/vwn04IiEdD5E8Wyb2/quFWBSqF/xYs0C+yJGLO8RR36jn47a/VpBd440siuarZAQojyArhXNyYs/VhXMTwXqr4uXNX9AlTD2kPS7a1rpvKR/IvPcdoUNx+YMq7VUl2GdUPdaIbrpKJCqY1wAYetMl0+TxkTqYMMdiXC6KlCcyl1g/lUkM",
            -1503107487
         ),
         0,
         10
      );
      var1.getCategory(S.d("i43z1skLwRZon3XNnCCnKg==", 383420547)).remove(S.d("2Z30ykKasLF56fh04xuu3g==", 1093768782));
      this.maxTurn = var1.get(
         S.d("aQSSvumULu/qervjqkAV5w==", 1076090639),
         S.d("44rOkrJHoZF55wyliLz5fGzqJJB3IoXzDoPtC1S3c+U=", -1224237221),
         180,
         S.d("xH4kZ7r5sSCRVf3CRgfpyGSIQzH2E7EKaiACzV1Y9Ij4hUzzXB0lF1tBGIlggMQcWvExiGQi6chlsOTZZF2VAHKW8jaWO8/rJFEI0sP8", -1441280699),
         10,
         180
      );
      this.randomOffset = var1.get(
         S.d("uyxjlWXoQpXR6z+87f8pKQ==", -111699708),
         S.d("vBMrXZQ/zb3lbl5tbFHnJi32idQMyonKjgc=", -158106881),
         5,
         S.d(
            "auLGwhooGn+Twg5qGMioytGGjKlqcUqfWxLZ+LUrh9KdffPtmq1oly6kSRldjLUXQh4D2LvWmYnRLOa/i53DJKswq6n7aJxpvkBZ5Eoh4B2zA1ywM/QXAJ5zigaWKEMwdkpkL4bJU5l9skAD+NuZD2HSosNPvkRHOn3Wh8l2W5I8OIE3+VaLmhDAPH3oiRkaPkBxmkrIBFu6SjdCqM22rtS2NFD9IHtzYbiaz6WJ8C046MKxsrzp5AFVe5UCZ8QpeijoiWrc5hB1B1KnFH2JpuZgbYGi0CcI",
            -731960187
         ),
         0,
         15
      );
      var1.getCategory(S.d("3q2Gna2RbOa+Cvp63XiVoA==", -1793506305)).remove(S.d("fwhnJdPSnKOUDQ==", 934067542));
      this.delay = var1.get(
         S.d("08inzaA5d3Wbsgro3ZN3GQ==", -1232100947),
         S.d("9xVZDWuDHJG+7wfhgBGz2MmH", -281996950),
         0,
         S.d("UoKym2G4pzYFnsQOtMcZACG2YfqgwuOzpqsifIuHFvbxJL8Hi3EDa2UvmA91txCyBnB/FH7+GjPT0+gpXL1aGQ==", -1735662877),
         0,
         2000
      );
      this.autoHurtTime = var1.get(
         S.d("HcrkUTXwRs7xobYaSme9ow==", 1591438490),
         S.d("sqJmPTdhowNw7p88cL4FOuHi3JXF4CjcybZrQA==", 1800719024),
         true,
         S.d("NHYSKHKj6NmeY32Ovh24Nub5CqX37Wn3wZWe65LIo74U0ORyfvh3K04aG1OlV5zC5Eo42OylExzSUyraEqai8Z7nK8qIzfc4UoM=", -866168289)
      );
      this.autoSprint = var1.get(
         S.d("dKPubNY9Pst5J1j59+Cmxw==", -1922736835),
         S.d("P7JvGoThl4vTrB3HEB2lAWMUlRAmuA==", 1584107547),
         true,
         S.d(
            "0aYO55BZLnTp9qHUbphHBon/yNaHGUS6BzwjYq062mejSygEiuvWXolc2d6i59jWxfgdlfYc7uqp8tY8WREoScU62XepqIRhOKElV8YgREyIT7spmkN+kyeIznBqMIxZHiAbohRwCxi9HsRo4E91jyVvR9jpgliN8GcenjmXRwHN9Vj60MxvnelR4EbBv0bum6iyG1J0wDHrxJF6idS0bvnCXWR9uJO/YFQT2V2OYVNWfsEGr35Xlg==",
            1521476159
         )
      );
      Property var2 = var1.getCategory(S.d("I//HARc7WV8ULZ1siqMfXA==", -585290639)).get(S.d("t9D2606hzqI=", 2133735057));
      if (var2 != null && S.d("PZUm6FZlLjYViyCD", 1320095607).equals(var2.getString())) {
         var2.set(S.d("TnMB0vwjsJP+kA==", 1335853811));
      } else if (var2 != null && S.d("ZrPK8tQ0uVRPGBMSZPo=", -547475363).equals(var2.getString())) {
         var2.set(S.d("mOrkfHK5eHM=", -298359809));
      }

      this.mode = var1.get(
         S.d("d289Aao2c9LQSpQ2HP7ycQ==", 1355243562),
         S.d("G7rDpr8pxv4=", -1340010544),
         S.d("ibyeo7W2AP09Uw==", -549852220),
         S.d(
            "hdbQGIPMB3Vn/1sT8A3V2ePPUaYIV/uM/U766x/NZyK8DGMInZUe7q4xeaYAqbwIW3NBOzTXHqRGnu/8ZjKJMKh+Lo97KUXqeJAURvNrvQbFqGqk+n09l2pRhTvrkGZ7PIYJpy2T2EBRSwAGYfv6PWcoCx9XbqXyx9AUT+9e9a1Me11BeDltJ67g6SjzGw5kdMGtqMs8JgB39yXvgBKX1vmVHK7WGqNIwDwCnDbqEosgX4j7J8JBaW1zBiyzMEKLJNlokrAHAU/MX+EPrvtsLUWgxTkcM43naJbYvpmyQmoczaQKKbonivv4fz27CBNseABHhA==",
            1430134767
         ),
         MODES
      );
      Property var3 = var1.getCategory(S.d("y2kVgsaItZwJW5A8yCmYRA==", -121898395)).get(S.d("4lt8POZju+Lg9J8qsSdBzEbfimVinfmOvMY=", 1629940357));
      int var4 = var3 != null ? var3.getInt(0) : 0;
      var1.getCategory(S.d("3nERzx4U5ygbxCXYSge8Bg==", 2050104670)).remove(S.d("nVNxN+ryTIZTYKTxHBQaRDempgEW86UKEvM=", 1896272873));
      this.blatantDelay = var1.get(
         S.d("1SNA2iDyX0rYo63tzExVrA==", 1321387812),
         S.d("ladtb6PxoJWpIwwel9w0FN5SRiI=", 935676402),
         var4,
         S.d("oGbXYv1Lw1vlhOakU+uZrza5viDEiLNKDA5RH85Yde23nuphKg48VXMvytNsL8NXOgn1YPtYmdvLUTvVycQp7ldIW1IALUELZnS0IfdRm4Z3Ua0X2K0=", -1850432785),
         0,
         500
      );
      this.ignoreTeammates = var1.get(
         S.d("O0zsEir5u+ovV0wJrGJGuA==", -1381876540),
         S.d("cDInPEMxckq5M6p7FrjlfQRulpA4yQrFid89yaE3l6s=", -44508289),
         true,
         S.d("Z5xhpqCHgGGIgMtwAYb9GjwldqEFyGT1amu23A9Cfe/revGGzNucFc2z", 1534555371)
      );
      this.hasKnockback = var1.get(
         S.d("Rf7sskPLEM76Vx4WEh5/dw==", 2047973049),
         S.d("AFPaQD/CDv71+dxlvlfE4F1XaZTqTUMs8kM=", 43920642),
         false,
         S.d("cZ1V4kkL0bTMinPsjQYOEZ//LCBrvqJ125lC+pHLN9zI+LFuNJJ5oxhxgq/375eKl6CBUoslTgZ8qNHCw24fd5NQFVARs93r", -858057409)
      );
      this.showDirection = var1.get(
         S.d("MqfSp+H62myclSpChgXdVA==", -1288215237),
         S.d("lu79LpInHz+0iuj6Pnic0IJ6HsJy0p9WTy+Ghw==", 1773228081),
         true,
         S.d("hQiatDFu2Ag+nzgnv3x8YyaDHE1wWU51T5/m8q3ZPBUsyQwonlLu6f1/nSRmLE5VjTOM1Wt1UIQgk20wWNz+iXaOJmz0E346fAKPITxq+eE0Wjf+9/hu5nwu", -1886023302)
      );
      var1.getCategory(S.d("+34M4EWLJz0UDM1ElNsmOA==", 808676531)).remove(S.d("MphvWRnsD2lfsA==", -901900565));
      this.debug = Property.alwaysOff(S.d("nWikJywFcCZMrw==", -1327678475));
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
      return this.enabled.getBoolean() && S.d("1xazjfPS3sc=", 2074713143).equals(this.mode.getString());
   }

   public static boolean isBusy() {
      h var0 = instance;
      return var0 == null ? false : var0.state != 0 || var0.tickCounter - var0.swallowedTick <= 1;
   }

   public static void noteClick() {
      h var0 = instance;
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
      return Math.abs(MathHelper.wrapAngleTo180_float(var2 - RotationManager.get().getSentYaw())) <= this.maxTurn.getInt(180);
   }

   public static boolean sentLastTick() {
      h var0 = instance;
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
         ? MathHelper.clamp_int((int)Math.round(this.measuredRtt) + 1, 0, 10)
         : this.targetHurtTime.getInt(0);
   }

   public static int roundTripTicks() {
      h var0 = instance;
      return var0 != null && !(var0.measuredRtt < 0.0) ? (int)Math.round(var0.measuredRtt) : -1;
   }

   private void probeHit(Entity var1) {
      if (this.probeTargetId < 0 && var1 instanceof EntityPlayer && ((EntityPlayer)var1).hurtTime == 0) {
         this.probeTargetId = var1.getEntityId();
         this.probeSentTick = this.tickCounter;
         this.probePrevHurt = 0;
      }
   }

   private void updateProbe(Minecraft var1) {
      if (this.probeTargetId >= 0) {
         Entity var2 = var1.theWorld != null ? var1.theWorld.getEntityByID(this.probeTargetId) : null;
         if (var2 instanceof EntityPlayer && this.tickCounter - this.probeSentTick <= 20) {
            int var3 = ((EntityPlayer)var2).hurtTime;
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
      h var1 = instance;
      if (var1 == null) {
         return false;
      }

      h.Combo var2 = var0 != null ? var1.combos.get(var0.getEntityId()) : null;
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
      h var1 = instance;
      if (var1 != null && !var1.releasingSwing) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (!var2.isCallingFromMinecraftThread()) {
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
               && var2.thePlayer != null
               && var2.objectMouseOver != null
               && var2.objectMouseOver.entityHit instanceof EntityPlayer) {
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
      NetHandlerPlayClient var2 = Minecraft.getMinecraft().getNetHandler();
      if (var1 != null && var2 != null) {
         this.releasingSwing = true;

         try {
            var2.addToSendQueue(var1);
         } finally {
            this.releasingSwing = false;
         }
      }
   }

   private void payOwedSwing(Minecraft var1) {
      if (this.swingOwed && var1.thePlayer != null && !var1.thePlayer.isUsingItem()) {
         var1.thePlayer.swingItem();
      }

      this.swingOwed = false;
   }

   private void followUpHit(Minecraft var1) {
      if (this.checkTargetId >= 0) {
         Entity var2 = var1.theWorld != null ? var1.theWorld.getEntityByID(this.checkTargetId) : null;
         if (!(var2 instanceof EntityPlayer)) {
            this.checkTargetId = -1;
         } else {
            EntityPlayer var3 = (EntityPlayer)var2;
            if (!this.checkHurtSeen) {
               boolean var14 = var3.hurtTime > this.checkPrevHurt;
               this.checkPrevHurt = var3.hurtTime;
               if (var14) {
                  this.checkHurtSeen = true;
                  this.checkHurtTick = this.tickCounter;
                  this.checkStartX = var3.posX;
                  this.checkStartZ = var3.posZ;
               } else if (this.tickCounter - this.checkSentTick > 20) {
                  this.checkTargetId = -1;
                  if (this.debug.getBoolean()) {
                     Conditions.message(
                        this.fishing ? S.d("tH+do5qa8ngcNceaTc9wbnGm", -1977020476) : S.d("cSqvLV2bur00ITpMafpiig==", -1713174588),
                        S.d(
                           "R90N9vu3oguAjudn43tnIrdthrmriIg/nNqLr+AmgEm08bflyIBMMn1qG4Yj6bbSU6KMhDQ5ssjVngSLAf9YrOXgcb5XJcupZnt2kI94v/xFYKiOqD5TORpP6d25at3omPrpxZ/uwacB6HypfVFs2VkidtooHtFH4aKhh8hRp3ca4OCrkNXkyWvkufL13YPIfH8uXf/DOzc4kugS4HGsHzQ+wvs=",
                           -2144747780
                        )
                     );
                  }
               }
            } else if (this.tickCounter - this.checkHurtTick >= 6) {
               this.checkTargetId = -1;
               if (this.debug.getBoolean()) {
                  double var4 = var3.posX - this.checkStartX;
                  double var6 = var3.posZ - this.checkStartZ;
                  double var8 = Math.hypot(var4, var6);
                  float var10 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float var11 = Math.abs(MathHelper.wrapAngleTo180_float(var10 - this.checkTurnYaw));
                  float var12 = Math.abs(MathHelper.wrapAngleTo180_float(var10 - this.checkAwayYaw));
                  String var13 = var8 < 0.3
                     ? S.d("+oXO6S79TBcHcSTbfVkQQVFy04WbJeVLZk9lbA==", 514341280)
                     : (
                        var11 + 20.0F < var12
                           ? S.d("Xft/xj5a1+goSteb6524I2UYLDY/KUbSTPhVqrHaBsc=", 1965988423)
                           : (
                              var12 + 20.0F < var11
                                 ? S.d(
                                    "hJJ5vLEWlKzqELsu+/r/avosLt27FRFwMOHomCH4hdr9x5Wb5UNZODRAa4OnuOj4ca51IMWWklKRE6slJ72jtqHQe1pEQeA3AKDC4+JD8qLN7YDeCZU=",
                                    678800145
                                 )
                                 : S.d("7o9YrK96yfJ2BcN1G3JAm774uama+KurVr+P1uIjutsSlxp+jj4rIgSTv8VFF3qZ", -1715562225)
                           )
                     );
                  Conditions.message(
                     this.fishing ? S.d("CwsuV3LiubTrkWp7R1U+4K2P", -532532264) : S.d("fcZcStKueg3S3cIPRyHuLg==", -915734638),
                     String.format(
                        S.d(
                           "kCjEo6T8JXYOTm0eP19Xheh2DxuIT95Qwm0edTaSkcXGbyI7dvYcOIoD94vicJDr/OqQ1AUHNJvz6JafL1NxJxYwSPSaYPqBX6bNXQd0oRGYySJEkkcF0Bougluj4szx0fu2TJRUKkz2/0pmJMS5ewREE+S4KKFbB2MsmQ/5eVLg6wGIWv2siArne+zMb9lg4zUiYuetX6qdqK9E4NZV3A+ok040ObMaKfUs4VrsqH63qSgs1cSMUidxSxDLMttSoMnZ/PSrYCWo6bW41tAAvA==",
                           -917252695
                        ),
                        var13,
                        var11,
                        var12,
                        var8,
                        this.checkKnockbackItem
                           ? S.d("ULyDgIsYf6ZvHRJD/JjhnNv+4EMiP7MwBdZMDo9Zq/zcDpDr", -878806409)
                           : (
                              this.checkServerSprint
                                 ? S.d("1VmxRrBS7/qre3kb+ucWWUhfOMeIZRJX9X0=", -1292523417)
                                 : S.d(
                                    "45N9bhCdZH1m2nbICC/O2k9CoXd+5MRGR4+pMOQ35B7RadroUA9KzLhVo5HEbSrfscI2RG5mLoxlt+mFt3xbk3XMofbMPtI/OmSaKAG3X4B/toJguFE2OHacP7loUHoUlS9l5AH9qiQ=",
                                    1131346257
                                 )
                           ),
                        this.measuredRtt < 0.0
                           ? S.d("/eMtMU3kIYDXj5xEQb+BBfJ0GFN0UOfKgWw5B0twRIM=", 489449003)
                           : String.format(S.d("dsWg9C3f7yfZdI58RStLLJaBCLU=", 98943223), this.measuredRtt),
                        this.hurtTimeLimit(var1)
                     )
                  );
               }
            }
         }
      }
   }

   private boolean active() {
      return this.enabled.getBoolean() || i.isEnabled();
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
            if (var7 != null && !this.withinMaxTurn(var1, var7) && this.combos.remove(var2.getEntityId()) != null) {
               var7 = this.pushYaw(var1, var2);
            }

            if (var7 == null) {
               var6 = S.d("LQuul3TqxoTv/syJhk8FafvKdpolnN7MZwxNb1LK7K0Z2bJQ3lk0CymswCPflJrnah4=", -1284000743);
            } else if (!this.withinMaxTurn(var1, var7)) {
               var6 = String.format(
                  S.d("0k7uWzPmI0PpwPzHpakaLtqC8mUWRg3+KoyQYW3GzJV1eecHGs06BnANPQy1kQmRjC9MLhmrinaTu2YM", -2100162662),
                  Math.abs(MathHelper.wrapAngleTo180_float(var7 - RotationManager.get().getSentYaw())),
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

      if (i.isEnabled()) {
         String var8 = fisherAllowed(var1, var2);
         if (var8 == null) {
            var8 = i.whyNot(var1, var2);
         }

         if (var8 == null) {
            this.fishing = true;
            if (i.voidOn()) {
               Float var9 = this.voidYawNear(var1, var2, 6);
               if (var9 != null) {
                  return var9;
               }
            }

            return i.pullYaw(var1, var2);
         }

         var4.append(var4.length() == 0 ? "" : S.d("jUJSmw==", 1519234443)).append(S.d("4RV/SUAAVCWN8FkiU76HzfI4K4r7Nw==", 50565116)).append(var8);
      }

      this.lastWhyNot = var4.toString();
      return null;
   }

   private String displaceAllowed(Minecraft var1, EntityPlayer var2) {
      if (Bots.isBot(var1, var2)) {
         return S.d("fEjj162X", 2092071206);
      } else if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return S.d("/T/80QPuqnejtBbJmdoODA==", -401633730);
      } else {
         return this.hasKnockback.getBoolean() && !holdsKnockback(var1.thePlayer) ? S.d("uSZSNb6hoBuhrGPJi36P+cs7sD2OyQ0hk7wNf7FEm62ldQ==", 1255365581) : null;
      }
   }

   private static String fisherAllowed(Minecraft var0, EntityPlayer var1) {
      if (Bots.isBot(var0, var1)) {
         return S.d("RgvbTA05", -126896110);
      } else if (i.ignoresTeammates() && Teams.isTeammate(var0, var1)) {
         return S.d("+CwUqwI35qdPmbB2AumvDg==", -904207469);
      } else {
         return i.needsKnockbackItem() && !holdsKnockback(var0.thePlayer) ? S.d("TZUaw5Hz6hpFZqyBhL4ITpoDoLxn+0QsU3rP0StRtVV9lg==", -2052261023) : null;
      }
   }

   private boolean attackHeld(Entity var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (!this.reissuing
         && this.active()
         && var2.thePlayer != null
         && var2.theWorld != null
         && !Claims.blocked(this, Claims.Resource.LOOK)
         && var1 instanceof EntityPlayer) {
         EntityPlayer var3 = (EntityPlayer)var1;
         if (this.state != 0) {
            return var3.getEntityId() == this.targetId;
         }

         if (this.blatant()) {
            boolean var4 = this.displaceLeft;
            boolean var5 = this.blatantSkip(var2, var3) == null && this.chooseYaw(var2, var3) != null && !this.fishing;
            this.displaceLeft = var4;
            this.preferredId = var3.getEntityId();
            this.preferredTick = this.tickCounter;
            if (var5) {
               this.swallowedTick = this.tickCounter;
               return true;
            }

            if (!i.isEnabled()) {
               return false;
            }
         }

         boolean var9 = this.blatant();
         this.skipModule = this.enabled.getBoolean() && !var9 ? S.d("QFsxUtyUA4A/ROlAZdfWFA==", 780137745) : S.d("JmUlfU1mP90OwBE//6FqFRCB", -2020400742);
         if (!underCrosshair(var2, var3)) {
            this.noteSkip(var3, S.d("3TJTL9XuXUyOqoz9ljESjYwFq+lFV7IP8fqsU7NofvxG6GuCxgeIoxm6dnTz5WRF", 1349767127));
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
                  this.waitTargetId = var3.getEntityId();
                  this.waitSince = this.tickCounter;
                  this.targetId = var3.getEntityId();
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && this.state == 1) {
         if (Claims.blocked(this, Claims.Resource.LOOK)) {
            this.state = 0;
            this.payOwedSwing(var2);
         } else if (var2.currentScreen != null && !w.walking()) {
            this.state = 0;
            this.swingOwed = false;
         } else if (this.autoSprint.getBoolean() && !this.sprintResetDone && ServerSprint.spent() && GameAccess.serverSprinting(var2.thePlayer)) {
            ServerSprint.requestStop();
            this.sprintResetDone = true;
         } else {
            this.sprintResetDone = false;
            float var3 = RotationManager.get().getSentYaw();
            float var4 = var3 + MathHelper.wrapAngleTo180_float(this.displaceYaw - var3);
            float var5 = RotationManager.get().getSentPitch();
            float[] var6 = this.jittered(var4, var3, var5);
            float var7 = var2.gameSettings.mouseSensitivity;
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase != TickEvent.Phase.START) {
         this.releaseSwing();
         this.forceForward = false;
         this.sprintWanted = false;
         this.armWire = false;
         this.tickCounter++;
         this.updateHitWait(var2);
         if (this.sentCheckAt != 0L && this.tickCounter - this.sentCheckTick >= 2) {
            if (j.lastAttackOnWire() < this.sentCheckAt) {
               this.checkTargetId = -1;
               Conditions.message(
                  this.fishing ? S.d("HPeGz/9/49vEvgdeQTyUU760", 1850374080) : S.d("cTkeKMlVyx1KAWM1cKwZjA==", -1974858367),
                  S.d(
                     "WsJLp/80vdBDewaOw/+TmDZIWNWotLgKNTNMvOM3C9VohOKW7pA7bVVD42XyiRTEdeaG57LsDVncrkGA6roPrGNBgv23aqkFghaN4iyZgvnb9jcd/GvCu+yhczQ7a6T01OBceaa51lEo2Ml+RZfJgByJA+mfplhetgA=",
                     870708578
                  )
               );
            }

            this.sentCheckAt = 0L;
         }

         this.followUpHit(var2);
         this.updateProbe(var2);
         this.blatantTick(var2);
         if (this.active()) {
            j.ensurePlaced();
         }

         if (this.spamSwingOwed) {
            this.spamSwingOwed = false;
            if (this.state != 0) {
               this.swingOwed = true;
            } else if (var2.thePlayer != null && !var2.thePlayer.isUsingItem()) {
               var2.thePlayer.swingItem();
               this.releaseSwing();
            }
         }

         this.updateArrow(var2);
      } else {
         if (this.state == 2 && !RotationManager.get().sentBy(this)) {
            this.state = ++this.retries <= 3 && var2.thePlayer != null && this.active() ? 1 : 0;
            if (this.state == 0) {
               this.payOwedSwing(var2);
            }

            if (this.state == 0 && this.debug.getBoolean()) {
               Conditions.message(
                  this.fishing ? S.d("J5IAq3gBzFBXR1OVr2HjVBAp", -1757879476) : S.d("MrfKvRFfJ3EmxuTiErjbeA==", 306844366),
                  S.d(
                     "AUCXmOFp13/iIJkeQ5QE45u5+5ZwgGN7nR4b4pVb+wzJlRVEFD+egrP0A1RwSCj6ms5Fy4D8CiYeBhbxYbHePSjHJNtF7B0gttaZvxA2qnbPZLevEWevR9I2o7T1y8ddrcV9Wi1nLXbYNu9t0Wju55xo",
                     -4215111
                  )
               );
            }
         } else if (this.state == 2) {
            this.state = 0;
            this.attack(var2);
         } else if (this.state == 1 && (var2.thePlayer == null || !this.active())) {
            this.state = 0;
            this.payOwedSwing(var2);
         }
      }
   }

   private void updateHitWait(Minecraft var1) {
      if (this.waitTargetId >= 0) {
         Entity var2 = var1.theWorld != null ? var1.theWorld.getEntityByID(this.waitTargetId) : null;
         boolean var3 = var2 instanceof EntityPlayer && ((EntityPlayer)var2).hurtTime > this.hurtTimeLimit(var1);
         if (var3 || var2 == null || this.tickCounter - this.waitSince >= 12) {
            this.waitTargetId = -1;
         }
      }
   }

   public static void onQueued(Packet<?> var0) {
      h var1 = instance;
      if (var1 != null && var1.armWire && var0 instanceof C03PacketPlayer) {
         var1.armWire = false;
         if (!RotationManager.get().isOwner(var1)) {
            return;
         }

         EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
         j.forceNextMovementLook(
            var1.turnYaw,
            var1.turnPitchForced ? var1.turnPitch : Float.NaN,
            var2 != null ? var2.rotationYaw : var1.turnYaw,
            var2 != null ? var2.rotationPitch : 0.0F
         );
      }
   }

   private void attack(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (var2 != null && var1.theWorld != null && var1.playerController != null) {
         Entity var3 = var1.theWorld.getEntityByID(this.targetId);
         if (var2.isUsingItem()) {
            this.swingOwed = false;
         } else {
            boolean var4 = !(var3 instanceof EntityPlayer) || var3.isDead;
            boolean var5 = !var4 && (this.heldHit ? reachTo(var2, var3) > 3.0 || !inSight(var1, var2, var3) : reachTo(var2, var3) > 3.3);
            if (!var4 && !var5) {
               if (this.debug.getBoolean()) {
                  this.sentCheckAt = System.nanoTime();
                  this.sentCheckTick = this.tickCounter;
                  float var6 = MathHelper.wrapAngleTo180_float(this.turnYaw - var2.rotationYaw);
                  Float var7 = j.lastForcedYaw();
                  Conditions.message(
                     this.fishing ? S.d("YyPfGtsYUQ42NaRpYFnesEXl", 433392569) : S.d("FTI61Qxhng0bN+WN+dV9vA==", -1820029566),
                     String.format(
                        S.d(
                           "dxMjeutLWn0dQfgqUAiMzZyEtlpF3mad3BsOgL8DUUXXu/DFXDZtE4VBI7h5ApkfWPT8D/4B/0ekQgmjzHRB+yy+uRM8h43cwlni71d3maNRFkRlq7+JBr085oOwHD4rkBEbs38eZVoWtlzmrKw=",
                           631926312
                        ),
                        var6,
                        this.turnYaw,
                        var7 == null ? S.d("DDd7gBhcR54y2wg6cpevdZ8w", -1591326804) : String.format(S.d("N+6gEH3JO1w/hiOJ", -1237268513), var7),
                        var3.getName()
                     )
                  );
               }

               this.checkServerSprint = ServerSprint.sprinting(var2);
               this.checkKnockbackItem = holdsKnockback(var2);
               this.swingOwed = false;
               var2.swingItem();
               this.reissuing = true;

               try {
                  var1.playerController.attackEntity(var2, var3);
               } finally {
                  this.reissuing = false;
               }

               double var12 = var3.posX - var2.posX;
               double var8 = var3.posZ - var2.posZ;
               this.checkAwayYaw = (float)Math.toDegrees(Math.atan2(-var12, var8));
               this.checkTurnYaw = this.turnYaw;
               this.checkSentTick = this.tickCounter;
               this.checkHurtSeen = false;
               this.checkPrevHurt = ((EntityPlayer)var3).hurtTime;
               this.checkTargetId = var3.getEntityId();
               this.compensateNext = this.forceForwardWasUsed && !this.fishing;
               this.forceForwardWasUsed = false;
            } else {
               this.payOwedSwing(var1);
               if (this.debug.getBoolean()) {
                  Conditions.message(
                     this.fishing ? S.d("/YqQ1XdzSMU4+tjsHEv8Jdtq", -26228589) : S.d("+O7XCPa6p+FkQEYlrWKPhA==", -1009628777),
                     var4
                        ? S.d("QIUhx9CljQJtVCrWxwISkaxsohXl9FnH2rCrxMTnjcbBcAoIFWY+iRnoDJBGy/15I7/nMT1ex8hpiruAZX/nCxR24hqLphBt", -1215009009)
                        : S.d(
                           "l5oQ7/VAWOuvKDn6/90YXPd0pH2Hls52RXkP9uDearctoAIjw0MdRUF+n0qK/qrAjLAiVG+iyYTzCl5L6Khyg94LV0LQjhM+gM9CBhXBMzw9yDXAOvLHK/48MkCWu2HIhBzi/BmYKqNLwStqzV5XhukawotGen9gO5hqXVjr/1uE21YEK6sA1zwIStE=",
                           -552064567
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
      h var0 = instance;
      return var0 != null && var0.sprintWanted && RotationManager.get().isOwner(var0);
   }

   public static void adjustInput(MovementInput var0) {
      float[] var1 = adjust(var0.moveForward, var0.moveStrafe, var0.sneak);
      var0.moveForward = var1[0];
      var0.moveStrafe = var1[1];
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      float[] var1 = adjust(var0.moveForward, var0.moveStrafing, var0.isSneaking() || var0.isUsingItem());
      var0.moveForward = var1[0];
      var0.moveStrafing = var1[1];
   }

   private static float[] adjust(float var0, float var1, boolean var2) {
      h var3 = instance;
      if (var3 != null && var2) {
         var3.compensateNext = false;
         return new float[]{var0, var1};
      }

      if (var3 != null) {
         boolean var4 = RotationManager.get().isOwner(var3);
         if (var4 && var3.sprintWanted) {
            EntityPlayerSP var5 = Minecraft.getMinecraft().thePlayer;
            if (var5 != null && !var5.isSprinting() && canStartSprint(var5)) {
               var5.setSprinting(true);
            }
         }

         var3.compensateNext = false;
      }

      return new float[]{var0, var1};
   }

   private void blatantTick(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.blatant() && this.state == 0 && var2 != null && var1.theWorld != null && var1.currentScreen == null) {
         boolean var3 = var1.gameSettings.keyBindAttack.isKeyDown() || this.tickCounter - this.lastClickTick <= 1;
         if (var3 && !var2.isUsingItem() && !InputLock.locked() && !Claims.blocked(this, Claims.Resource.LOOK)) {
            if (var1.objectMouseOver == null || var1.objectMouseOver.typeOfHit != MovingObjectType.BLOCK) {
               long var4 = System.currentTimeMillis();
               this.blatantRounds.values().removeIf(var1x -> this.tickCounter - var1x > 100);
               ArrayList var6 = new ArrayList();

               for (EntityPlayer var8 : var1.theWorld.playerEntities) {
                  if (var8 != var2 && this.blatantSkip(var1, var8) == null) {
                     var6.add(var8);
                  }
               }

               var6.sort((var1x, var2x) -> Double.compare(reachTo(var2, var1x), reachTo(var2, var2x)));
               if (this.preferredId >= 0 && this.tickCounter - this.preferredTick <= 10) {
                  for (int var14 = 0; var14 < var6.size(); var14++) {
                     if (((EntityPlayer)var6.get(var14)).getEntityId() == this.preferredId) {
                        EntityPlayer var16 = (EntityPlayer)var6.get(var14);
                        var6.clear();
                        var6.add(var16);
                        break;
                     }
                  }
               }

               for (EntityPlayer var17 : var6) {
                  Integer var9 = this.blatantRounds.get(var17.getEntityId());
                  boolean var10 = var9 == null || this.tickCounter - var9 >= 10;
                  int var11 = (int)Math.ceil(this.blatantDelay.getInt(0) / 50.0);
                  if (var10 || var11 <= 0 || this.tickCounter - var9 >= var11) {
                     boolean var12 = this.displaceLeft;
                     Float var13 = this.chooseYaw(var1, var17);
                     if (var13 != null && !this.fishing) {
                        if (var10) {
                           this.blatantRounds.put(var17.getEntityId(), this.tickCounter);
                        }

                        this.lastDisplaceAt = var4;
                        this.targetId = var17.getEntityId();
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
      if (!var2.isDead && var2.deathTime == 0 && !var2.isSpectator()) {
         if (reachTo(var1.thePlayer, var2) > 3.0) {
            return S.d("rn2oEQnNJQTRqdHJTopl9Y/nc8sVArYP", -1722397968);
         } else {
            String var3 = this.displaceAllowed(var1, var2);
            if (var3 != null) {
               return var3;
            } else {
               boolean var4 = holdsKnockback(var1.thePlayer);
               if (var4 || var1.thePlayer.isSprinting() || this.autoSprint.getBoolean() && canStartSprint(var1.thePlayer)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("gISgrQ9+LtHf/N73kdS49fHdHEuyshYsgcWlRED/L2OQOEVnhqeMf3U0ZP2xePgQZYtpl2VdqS9FOjwM+xs=", -1737996590)
                     : null;
               } else {
                  return S.d("lMw4SYD4GLeUK7+lwidjp8oOb+5TL5XLrg+FxV8M6KHhLj6px85EdblgqThsYOJNO6TIidBUtikyYCE7Fdma3g==", 243731358);
               }
            }
         }
      } else {
         return S.d("6j99yXZXuWg=", 1414167849);
      }
   }

   private String skipReason(Minecraft var1, EntityPlayer var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         return S.d("dD2qxAah1gzASwQGgptRlkkOMu8EvPySwKJjnUrVlebJQmKD2ARwgjZ7WpwFEBfMkOzue6Xu", 1363063196);
      }

      if (!var2.isDead && var2.deathTime == 0) {
         if (reachTo(var1.thePlayer, var2) > 3.0) {
            return S.d("3nQFSvL+BXAkXGRh4vQUIHQYDjcj17YLYJZZEldwB5ngIJMLFOg=", 1560498593);
         } else {
            int var3 = this.hurtTimeLimit(var1);
            if (var2.hurtTime > var3) {
               return S.d("np360fycCNM5mh6c76zjGMU4t4Al9qXIuW4nvVWbQa4=", -1875767640)
                  + var2.hurtTime
                  + S.d("Dvx+mG9d", -327349388)
                  + var3
                  + S.d("UTpIDpCU8r0lyUHkGgB2AuP5iDc4SywaWmrkzkObysukRZfy/Zk=", -145278551);
            } else if (var2.getEntityId() == this.waitTargetId) {
               return S.d("uiZhdDt3FWxuazj/0jiw5uGwsR/LGblsWqhwFMPkRHAUvOZDWboXdeB/blHO2/uLCzS0YZCrnXzIH2KChJ/NNfsIj1DoTeAa", 1200468974);
            } else if (System.currentTimeMillis() - this.lastDisplaceAt < this.delay.getInt(0)) {
               return S.d("zSUjl7s5qOObawCSLOyXHFTS", -1999072456);
            } else {
               boolean var4 = holdsKnockback(var1.thePlayer);
               if (var4 || var1.thePlayer.isSprinting() || this.autoSprint.getBoolean() && canStartSprint(var1.thePlayer)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("2xJtzIazQnvsCQ+JWa7Wwcl1E9blYjB2iAx5H5Bk7UoRZyTBPjHYeLZNSvlvnlUSer53LkNRhsmVFganfxI=", -1087039836)
                     : null;
               } else {
                  return S.d("71Jo3PSJGuelxA/6n7hOmhzUkj26VrmgYdNFzhRhWPBddjHte0mBzggFPWgiPVtzRjMr+FgT0JKXtPdL7xQsBA==", -666470088);
               }
            }
         }
      } else {
         return S.d("iMWLJgsnnWlWbQnL7Z8yviDkR/aMng==", 1776337303);
      }
   }

   private void noteSkip(EntityPlayer var1, String var2) {
      if (this.debug.getBoolean()) {
         long var3 = System.currentTimeMillis();
         if (!var2.equals(this.lastSkip) || var3 - this.lastSkipAt >= 500L) {
            this.lastSkip = var2;
            this.lastSkipAt = var3;
            Conditions.message(
               this.skipModule, S.d("5ZVmNQQmcHHfaWEyPeav8tOoJ9mcQMj9lOKSEw==", -1724984843) + var1.getName() + S.d("V4wywFRs", -419296564) + var2
            );
         }
      }
   }

   private static boolean canStartSprint(EntityPlayerSP var0) {
      return (var0.getFoodStats().getFoodLevel() > 6 || var0.capabilities.allowFlying)
         && !var0.isUsingItem()
         && !var0.isPotionActive(Potion.blindness)
         && !var0.isSneaking()
         && !var0.isCollidedHorizontally;
   }

   private static boolean holdsKnockback(EntityPlayerSP var0) {
      return EnchantmentHelper.getKnockbackModifier(var0) > 0;
   }

   private static boolean movementKeyDown(Minecraft var0) {
      return var0.gameSettings.keyBindForward.isKeyDown()
         || var0.gameSettings.keyBindBack.isKeyDown()
         || var0.gameSettings.keyBindLeft.isKeyDown()
         || var0.gameSettings.keyBindRight.isKeyDown();
   }

   private EntityPlayer crosshairPlayer(Minecraft var1) {
      MovingObjectPosition var2 = var1.objectMouseOver;
      if (var2 != null && var2.typeOfHit == MovingObjectType.ENTITY && var2.entityHit instanceof EntityPlayer) {
         EntityPlayer var3 = (EntityPlayer)var2.entityHit;
         return !var3.isDead && var3.deathTime == 0 && !(reachTo(var1.thePlayer, var3) > 3.0) ? var3 : null;
      } else {
         return null;
      }
   }

   private Float pushYaw(Minecraft var1, EntityPlayer var2) {
      String var3 = this.direction.getString();
      if (!S.d("C8L25Os0ji8=", -1104134143).equals(var3) && !S.d("GXvS+tFChvk+CA==", 905510346).equals(var3)) {
         long var13 = System.currentTimeMillis();
         h.Combo var6 = this.combos.get(var2.getEntityId());
         if (var6 != null && var13 - var6.at <= 1000L) {
            double var14 = var2.posX - var1.thePlayer.posX;
            double var9 = var2.posZ - var1.thePlayer.posZ;
            double var11 = Math.toRadians(var6.yaw);
            this.displaceLeft = var14 * Math.cos(var11) + var9 * Math.sin(var11) < 0.0;
            return var6.yaw;
         }

         Float var7 = this.dynamicYaw(var1, var2);
         if (var7 != null) {
            if (this.combos.size() > 32) {
               Iterator var8 = this.combos.values().iterator();

               while (var8.hasNext()) {
                  if (var13 - ((h.Combo)var8.next()).at > 1000L) {
                     var8.remove();
                  }
               }
            }

            this.combos.put(var2.getEntityId(), new h.Combo(var7, var13));
         }

         return var7;
      } else {
         this.displaceLeft = S.d("Z9jDQkfx0NU=", 633373602).equals(var3);
         float var4 = var1.thePlayer.rotationYaw;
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

      double var20 = var2.posX - var1.thePlayer.posX;
      double var13 = var2.posZ - var1.thePlayer.posZ;
      double var15 = var2.posX + var5 - var1.thePlayer.posX;
      double var17 = var2.posZ + var7 - var1.thePlayer.posZ;
      this.displaceLeft = var20 * var17 - var13 * var15 < 0.0;
      return (float)(Math.toDegrees(Math.atan2(var7, var5)) - 90.0);
   }

   private double scorePath(Minecraft var1, EntityPlayer var2, double var3, double var5) {
      double var7 = -var5;
      double var9 = var3;
      double var11 = 0.0;
      double var13 = 0.0;
      int var15 = 0;
      AxisAlignedBB var16 = var2.getEntityBoundingBox().contract(0.03, 0.0, 0.03);

      for (int var17 = 1; var17 <= 24; var17++) {
         double var18 = var17 * 0.5;
         if (!pathClear(var1, var2, var16, var3, var5, var13, var18)) {
            break;
         }

         var13 = var18;
         boolean var20 = false;

         for (int var21 = -1; var21 <= 1; var21++) {
            double var22 = var2.posX + var3 * var18 + var7 * var21 * 0.45;
            double var24 = var2.posZ + var5 * var18 + var9 * var21 * 0.45;
            if (isVoidColumn(var1, var22, var2.posY, var24)) {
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
         if (!var0.theWorld.getCollidingBoundingBoxes(var1, var2.offset(var3 * var11, 0.0, var5 * var11)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private static boolean isVoidColumn(Minecraft var0, double var1, double var3, double var5) {
      int var7 = MathHelper.floor_double(var1);
      int var8 = MathHelper.floor_double(var5);
      int var9 = MathHelper.floor_double(var3) - 1;
      int var10 = Math.max(0, var9 - 10);

      for (int var11 = var9; var11 >= var10; var11--) {
         if (!var0.theWorld.isAirBlock(new BlockPos(var7, var11, var8))) {
            return false;
         }
      }

      return true;
   }

   private Float voidYawNear(Minecraft var1, EntityPlayer var2, int var3) {
      int var4 = MathHelper.floor_double(var2.posX);
      int var5 = MathHelper.floor_double(var2.posZ);
      double var6 = Double.MAX_VALUE;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = -var3; var10 <= var3; var10++) {
         for (int var11 = -var3; var11 <= var3; var11++) {
            double var12 = var10 * var10 + var11 * var11;
            if (!(var12 < 1.0) && !(var12 > (double)var3 * var3) && var12 < var6 && isVoidColumn(var1, var4 + var10 + 0.5, var2.posY, var5 + var11 + 0.5)) {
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
      if (var1.thePlayer != null) {
         var2 += EnchantmentHelper.getKnockbackModifier(var1.thePlayer);
      }

      return 2.0 + var2 * 2.5;
   }

   private double landingOpenness(Minecraft var1, EntityPlayer var2, double var3, double var5, double var7) {
      int var9 = MathHelper.floor_double(var2.posX + var3 * var7);
      int var10 = MathHelper.floor_double(var2.posZ + var5 * var7);
      int var11 = MathHelper.floor_double(var2.posY);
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
         if (!var0.theWorld.isAirBlock(var5) && var0.theWorld.getBlockState(var5).getBlock().getMaterial().blocksMovement()) {
            return true;
         }
      }

      return false;
   }

   private void updateArrow(Minecraft var1) {
      if (this.active() && this.showDirection.getBoolean() && var1.thePlayer != null && var1.theWorld != null) {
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
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayer var3 = this.arrowTarget;
      Float var4 = this.arrowYaw;
      if (var3 != null && var4 != null && !var3.isDead && this.showDirection.getBoolean() && this.active()) {
         long var5 = System.currentTimeMillis() - this.arrowSeenAt;
         float var7 = var5 <= 60L ? 1.0F : 1.0F - (float)(var5 - 60L) / 250.0F;
         if (var7 <= 0.0F) {
            this.arrowTarget = null;
         } else {
            float var8 = var1.partialTicks;
            double var9 = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var8 - var2.getRenderManager().viewerPosX;
            double var11 = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var8 + var3.height * 0.5 - var2.getRenderManager().viewerPosY;
            double var13 = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var8 - var2.getRenderManager().viewerPosZ;
            double var15 = Math.toRadians(var4.floatValue());
            double var17 = -Math.sin(var15);
            double var19 = Math.cos(var15);
            double var21 = var3.width * 0.5 + 0.24;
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
