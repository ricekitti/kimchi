package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.opengl.GL11;

public final class Recovered_24 {
   public static final String CAT = S.d("nP7BsTh22h6ohdEwQEUckEecsVJVJwb9", -220758823);
   private static final int HIT_NONE = 0;
   private static final int HIT_ENTITY = 1;
   private static final int HIT_WALL = 2;
   private static final int HIT_GROUND = 3;
   private static final int FIREBALL = 0;
   private static final int PEARL = 1;
   private static final int ARROW = 2;
   private static final int EGG = 3;
   private static final int SNOWBALL = 4;
   private static final int POTION = 5;
   private static final int[] KIND_COLOURS = new int[]{-38339, -4956929, -1, -1, -1, -37930};
   private static final double ENTITY_EXPANSION = 0.3;
   private final Property enabled;
   private final Property fireballs;
   private final Property pearls;
   private final Property arrows;
   private final Property eggs;
   private final Property snowballs;
   private final Property thickness;
   private final Property entityLanding;
   private final Property wallLanding;
   private final Property groundLanding;
   private final Property landingPoint;
   private final Property collisionTimer;
   private final Property pathOpacity;
   private final Property explosion;
   private final Property explosionSize;
   private final Property explosionOpacity;
   private final Property heldItem;
   private final Map<Entity, Recovered_24.Path> paths = new IdentityHashMap<>();
   private Recovered_24.Path heldPath;
   private boolean heldKnown;
   private long heldAt;
   private float heldYaw;
   private float heldPitch;
   private double heldX;
   private double heldY;
   private double heldZ;
   private ItemStack heldStack;
   private int heldUse;

   public Recovered_24(Configuration var1) {
      this.enabled = var1.get(
         S.d("DqhXflV59JMmiRvhCZQzZHRpFiiEq8eF", -1910515032),
         S.d("jUktOIVgfJfjdzgaOI8=", 2054634102),
         false,
         S.d("D+7sOV+nHLYIsvwWLa4LSbIfqnV23Dxex5HaKdSRuICfBx6EMIYpUHPtvlXEawI4yq4ZEbGhz58cPh4saCXgVtxq6mXjIkU0dtLOIRFiGWyVAVRtfEkaoGFlomBspg==", 1261187074)
      );
      this.fireballs = var1.get(
         S.d("K1DyvEtVfbTpbP7Asl392OjUXMhwRgPd", 1389408826),
         S.d("K0p0wS6OoqWJdK6ENqAX4uNUJ+XBV+fDbV33b630ueI=", -1451951397),
         true,
         S.d("SrJ1pfTaoGTyyyIjGLiVbz0eckOBmN9tQcHRD2mEhgw=", 1259121982)
      );
      this.pearls = var1.get(
         S.d("EKO52rdvzaCS5G1fx2gIboNPvoGueyCn", -1248409250),
         S.d("NoNhh6sD7ACVzErLKRT3jDUk7leB/mP7qovs34B/L44r+pexfzw=", -1950281008),
         true,
         S.d("DFn9Clzp6BbonGLxKzPu98yNZrMj+8GwpNyxCnbGQaW7brngA1k=", -611289330)
      );
      this.arrows = var1.get(
         S.d("GePS+YExs/YWocoPGytW+eJD4bOiY+tw", 1546327561),
         S.d("VNo2W9rTg2n/unfi9FDOG3EKFhDolzwEGXc=", -1291210152),
         true,
         S.d("4kojH9t6bx6qIcNlNAoftX842SouM0pPtkE=", 198129435)
      );
      this.eggs = var1.get(
         S.d("5U+ufSkSXMpHa5t9DeIWWuuMApa36t8N", 1637032510),
         S.d("EoVW56ZhSVpDvWqbR90u8nMmjvL41A==", 823348266),
         true,
         S.d("XnGjDYgxh57FLcWrPwMlGSRldYyqBg==", 602592991)
      );
      this.snowballs = var1.get(
         S.d("B0o2Kb8W2zogZXI4psE99UutFm5MKDdA", -1768936689),
         S.d("lJrsSpi1XL+150FYhIXiYbHbRcErk2R8faQ8feiJeVQ=", 89101235),
         true,
         S.d("+Xhsep/Dvj0fAr342CK09IkFj9j9qe6zvR+Z1dX+ApY=", 1088306411)
      );

      for (String var5 : new String[]{
         S.d("9QqDjSgYLvkHQZlJq2hpXajK", -926113624),
         S.d("vpsnAJOgSxuh/g==", 2043520392),
         S.d("lo2DE/1aGVdgVAmMJpatp12w0qhmk18jH4n6dw==", -820398200),
         S.d("POYS4iLCIfBm/8WLPX64T4kauCExwJPLpLQA5A==", -647754814),
         S.d("Ml24FPNDLw6Ar4kxSouGzAee04h7ZRlN", 1303733586),
         S.d("36XP1z2HDheAmFEEkXDXte/aU/SLOCADfyDOHg==", 1226065313),
         S.d("jmdeNn3tysZ7GzC3Qvo8ij5a0P7lElbINk8=", 232809322),
         S.d("vuJOg8Y3kgzD74mWMTRNHaG4Pc6jH5g/JYbReIPn", -1434943037),
         S.d("8lGHVSuB2bgOFogqCnaLgCYnyNETZg==", 904729291),
         S.d("+zJEasieh2lKsclMMFiGqHutDzgZpAo/Nivvu2yVMQFKhgP8SX4a7w==", -1319644858),
         S.d("qzhj8YRKAOsnR075hhLWSPCeEn3wCrKNo2/Xno9T8XQ9eA==", 214234015),
         S.d("4bi37bg4c6FPoTaeHzkU3d+T/sRV1/6KEoZRnMgQqo35tg==", -2042986410),
         S.d("Ghte8kP7Y9c+NH+dYt7luvcXDJycVUC3tab9PJcU", -187777551),
         S.d("AqKegUL12MqimZkPtYOn8G6u7crb9hK9cz0xOG3MlF+sQDVZLFdjlw==", 126109959),
         S.d("RBThlgfJ+JHn9YLbvVT+Al+LOzxZ4knx0WlF89dx041qWoaN", 1042363466)
      }) {
         var1.getCategory(S.d("+52xNiZDhOruKeZ0jVi6xoVzRpWzg5Aw", 81488681)).remove(var5);
      }

      this.thickness = var1.get(
         S.d("rxP23Wg4romeZZuvShUzbHc9FYtxLDoY", 399636348),
         S.d("vIHnhieIf7RdTZX5x+7G4nY+yCk=", -1964251857),
         2.0,
         S.d("3VZ7rJrnAGN7vd/PDmj8XqUFdN0Rn4CG6/mCZFGC", -64218387),
         1.0,
         5.0
      );
      this.entityLanding = var1.get(
         S.d("ke3vZJi6N1T/GdqgxsAx3iiKLR08BnXz", 119455079),
         S.d("t+XvErTSt6U0745FNdf8XhX1q/2fp4mYDVE=", 450497306),
         S.d("1Uh0+OgC6yr5VPO/Kuc=", 1794068501),
         S.d("aqdVfeecuw+PhWx1Q3arV7jBzy9BTM0sd9v2p66KdCz8huXsRfvjrYqRyhDJTJjQKs0N2KJYHqoUJ6bzkKVeaw==", -1284369362)
      );
      this.wallLanding = var1.get(
         S.d("+u+4JQyGZskbHx93yMEg90swJTMe+1aJ", -1977532886),
         S.d("MVWNC1C13xMm4hT67j/r1UMPs4mCTg==", -2145940261),
         S.d("vEK6SdxOeAZYqkrdVLw=", -1489063503),
         S.d("83+1Un4o0qn2w8tyw3eGcWQoGuCLaykAJNq5Ki+MIPIknVCmqBeNreLREdNV+c8z1jHfcUaSupl+x9r+", -748820003)
      );
      this.groundLanding = var1.get(
         S.d("J89vhQL7vwApcR8Tq+fGm1hGRhSkS00V", -1812297683),
         S.d("GpdNlxXZWldE53m9ChrjBqGTbIHzDsaJO3ixozD/", -492119857),
         S.d("OHVUQjSSuD23IU3CX8Q=", -521707407),
         S.d("y/x7KU+AnnYH7x4+1owY7C5yoMvO5MKYjQqfA99XAqYbNHzrtq4bldJ5lMQTn7p05vff/yh6ktasSVNnIl5fB4mKSqA=", -111442635)
      );
      this.landingPoint = var1.get(
         S.d("QLA9fwyNzuDxasqCGGzP0gE8HNpBijBM", -624764731),
         S.d("dpzLGq9y5Uulx7Ti02te+fumgY8gvTJd", -1392744212),
         true,
         S.d("sxhIA7FLHk8M5eP6dQ5OO0y5wdCKZ/Tm1gen7QL0CMN6M2AZm3Tyb21x", 1095453517)
      );
      this.collisionTimer = var1.get(
         S.d("L8vytt2ShrCwN0rsGb5SOKwOfnVxZACA", -1276243615),
         S.d("C3Fj51JzhZZKA6keMTLp7iGCxsSgo3KbX9RLtQ==", 28465681),
         true,
         S.d("lMCR7xW56qltB7NS/Hs2wcFPbRSvAky02Hn92Q3q4IAh1BsW3nk46RJuZf1UvTSSDFfWUNJU", -1146477259)
      );
      this.pathOpacity = var1.get(
         S.d("Roo24413L+cu7btzpXoWrU9IGpOUKhIc", 677146904),
         S.d("FeRNxDx+EOn7d2VMHS0i7IczqIkn/UE4", -123256254),
         100,
         S.d("iPUviNq4gXSE/m5vfWEuYSXCv071MXdClYB8MsgaMOefqQ==", 833510512),
         0,
         100
      );
      this.explosion = var1.get(
         S.d("jKhAAnZeu/JMlcQJT1pHNvtUvP0d6POA", -1036578279),
         S.d("c1VD/XpDlKlI+QVvMdSebkkVZV0ri/85Z4045FW6qPg=", 1581775129),
         true,
         S.d("uMC20+9FFhEvnydRo+SxZw5y3+Pcf0lTB16q+yWRGIkI+iuhKJcu8F7Ua82RTsTgRE5bUQBjotBdKAphwU7M0uq9vT5DFL7K", 42320751)
      );
      this.explosionSize = var1.get(
         S.d("AzUi08JP9XiZjhdgbb+pRruBxLUQ6xIR", 1860973363),
         S.d("JM5CcAkMSq8bHVVfA0aRzwQ8kMJ9TDZpivscig==", -1583546088),
         3.0,
         S.d("e3ufn0spNcN8JEAIPeB7xJzYwKypD0qZ6mKjFmLYehsS57GtCuaJoko3qESsKhWVqTnssIGFgQsgf2vTdOL1fQ==", -480132902),
         1.0,
         8.0
      );
      this.explosionOpacity = var1.get(
         S.d("kl6QoieAQbbCXP6KWkW7X6wqQ247okEB", 303895421),
         S.d("VEv8M/fBDXdPJJWGO5/hQrfU4B6BTrxZhqJ125N6b8/nYg==", 1402513555),
         30,
         S.d("4E8Hu4feQAYaBRLgQ3pNQFpDVGOKtd61RaABbkbcmECm0qpfjPaHtgo7ai4=", -793368660),
         0,
         100
      );
      this.heldItem = var1.get(
         S.d("14pONmYL3ZUTuKjDS9NkaSEx5vlFlUwR", 349860671),
         S.d("HTazy8+Esd/gu/b+DQukPo3A", 1179209599),
         true,
         S.d("OUgluziwuaACnh+cMpYY8n/+3GfEAbNwuzyASYt09zxd4QdOCqxLuNycZiPuVBWe9fws9gcQRdE63ZBejCBEzN1T8WSIgIBWadFeSXm0rAg+ogXAdnag6bdl0pRWxvt9", -219267867)
      );
   }

   public Property heldItemProp() {
      return this.heldItem;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property pearlsProp() {
      return this.pearls;
   }

   public Property arrowsProp() {
      return this.arrows;
   }

   public Property eggsProp() {
      return this.eggs;
   }

   public Property snowballsProp() {
      return this.snowballs;
   }

   public Property thicknessProp() {
      return this.thickness;
   }

   public Property entityLandingProp() {
      return this.entityLanding;
   }

   public Property wallLandingProp() {
      return this.wallLanding;
   }

   public Property groundLandingProp() {
      return this.groundLanding;
   }

   public Property landingPointProp() {
      return this.landingPoint;
   }

   public Property collisionTimerProp() {
      return this.collisionTimer;
   }

   public Property pathOpacityProp() {
      return this.pathOpacity;
   }

   public Property explosionProp() {
      return this.explosion;
   }

   public Property explosionSizeProp() {
      return this.explosionSize;
   }

   public Property explosionOpacityProp() {
      return this.explosionOpacity;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.paths.clear();
         Minecraft var2 = Minecraft.getMinecraft();
         if (this.enabled.getBoolean() && var2.theWorld != null && var2.thePlayer != null) {
            for (Entity var4 : var2.theWorld.loadedEntityList) {
               if (!var4.isDead) {
                  Recovered_24.Path var5 = null;
                  if (var4 instanceof EntityFireball) {
                     if (this.fireballs.getBoolean()) {
                        var5 = this.fireball(var2, (EntityFireball)var4);
                     }
                  } else if (var4 instanceof EntityArrow) {
                     if (this.arrows.getBoolean() && flying(var4)) {
                        var5 = this.falling(var2, var4, ((EntityArrow)var4).shootingEntity, 0.99, 0.6, 0.05, 200);
                     }
                  } else if (var4 instanceof EntityEnderPearl
                     ? this.pearls.getBoolean()
                     : (var4 instanceof EntityEgg ? this.eggs.getBoolean() : var4 instanceof EntitySnowball && this.snowballs.getBoolean())) {
                     var5 = this.falling(var2, var4, ((EntityThrowable)var4).getThrower(), 0.99, 0.8, 0.03, 200);
                     var5.kind = var4 instanceof EntityEnderPearl ? 1 : (var4 instanceof EntityEgg ? 3 : 4);
                  }

                  if (var5 != null && var5.points.size() >= 2) {
                     this.paths.put(var4, var5);
                  }
               }
            }
         }
      }
   }

   private static boolean flying(Entity var0) {
      return var0.ticksExisted < 2 || var0.posX != var0.prevPosX || var0.posY != var0.prevPosY || var0.posZ != var0.prevPosZ;
   }

   private Recovered_24.Path falling(Minecraft var1, Entity var2, Entity var3, double var4, double var6, double var8, int var10) {
      Recovered_24.Path var11 = new Recovered_24.Path();
      double var12 = var2.posX;
      double var14 = var2.posY;
      double var16 = var2.posZ;
      double var18 = var2.motionX;
      double var20 = var2.motionY;
      double var22 = var2.motionZ;
      int var24 = var2.ticksExisted;
      var11.points.add(new Vec3(var12, var14, var16));

      for (int var25 = 0; var25 < var10; var25++) {
         Vec3 var26 = new Vec3(var12, var14, var16);
         Vec3 var27 = new Vec3(var12 + var18, var14 + var20, var16 + var22);
         if (step(var1, var2, var3, var24, 5, var26, var27, 0.0, var11, var25)) {
            return var11;
         }

         var12 += var18;
         var14 += var20;
         var16 += var22;
         var11.points.add(new Vec3(var12, var14, var16));
         boolean var28 = var1.theWorld.getBlockState(new BlockPos(var12, var14, var16)).getBlock().getMaterial() == Material.water;
         double var29 = var28 ? var6 : var4;
         var18 *= var29;
         var20 = var20 * var29 - var8;
         var22 *= var29;
         var24++;
         if (var14 < -64.0) {
            break;
         }
      }

      var11.ticks = var10;
      return var11;
   }

   private Recovered_24.Path held(Minecraft var1, float var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      ItemStack var4 = var3.getHeldItem();
      if (var4 == null) {
         return null;
      }

      Item var5 = var4.getItem();
      float var6 = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * var2;
      float var7 = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * var2;
      double var12 = 0.8;
      float var14 = 0.0F;
      double var8;
      double var10;
      int var15;
      if (var5 instanceof ItemBow) {
         if (!var3.isUsingItem()) {
            return null;
         }

         float var16 = (var4.getMaxItemUseDuration() - var3.getItemInUseCount()) / 20.0F;
         var16 = (var16 * var16 + var16 * 2.0F) / 3.0F;
         if (var16 < 0.1F) {
            return null;
         }

         var8 = Math.min(1.0F, var16) * 3.0;
         var10 = 0.05;
         var12 = 0.6;
         var15 = 2;
      } else if (!(var5 instanceof ItemEnderPearl) && !(var5 instanceof ItemSnowball) && !(var5 instanceof ItemEgg)) {
         if (!(var5 instanceof ItemPotion) || !ItemPotion.isSplash(var4.getMetadata())) {
            return null;
         }

         var8 = 0.5;
         var10 = 0.05;
         var14 = -20.0F;
         var15 = 5;
      } else {
         var8 = 1.5;
         var10 = 0.03;
         var15 = var5 instanceof ItemEnderPearl ? 1 : (var5 instanceof ItemEgg ? 3 : 4);
      }

      double var39 = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var2 - MathHelper.cos(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var18 = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var2 + var3.getEyeHeight() - 0.1;
      double var20 = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var2 - MathHelper.sin(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var22 = -MathHelper.sin(var6 / 180.0F * (float) Math.PI) * MathHelper.cos(var7 / 180.0F * (float) Math.PI);
      double var24 = MathHelper.cos(var6 / 180.0F * (float) Math.PI) * MathHelper.cos(var7 / 180.0F * (float) Math.PI);
      double var26 = -MathHelper.sin((var7 + var14) / 180.0F * (float) Math.PI);
      double var28 = Math.sqrt(var22 * var22 + var26 * var26 + var24 * var24);
      var22 = var22 / var28 * var8;
      var26 = var26 / var28 * var8;
      var24 = var24 / var28 * var8;
      Recovered_24.Path var30 = new Recovered_24.Path();
      var30.kind = var15;
      var30.points.add(new Vec3(var39, var18, var20));
      int var31 = 0;

      for (int var32 = 0; var32 < 200; var32++) {
         Vec3 var33 = new Vec3(var39, var18, var20);
         Vec3 var34 = new Vec3(var39 + var22, var18 + var26, var20 + var24);
         if (step(var1, null, var3, var31, 5, var33, var34, 0.0, var30, var32)) {
            return var30;
         }

         var39 += var22;
         var18 += var26;
         var20 += var24;
         var30.points.add(new Vec3(var39, var18, var20));
         boolean var35 = var1.theWorld.getBlockState(new BlockPos(var39, var18, var20)).getBlock().getMaterial() == Material.water;
         double var36 = var35 ? var12 : 0.99;
         var22 *= var36;
         var26 = var26 * var36 - var10;
         var24 *= var36;
         var31++;
         if (var18 < -64.0) {
            break;
         }
      }

      var30.ticks = 200.0;
      return var30;
   }

   private Recovered_24.Path fireball(Minecraft var1, EntityFireball var2) {
      Recovered_24.Path var3 = new Recovered_24.Path();
      var3.kind = 0;
      double var4 = var2.motionX;
      double var6 = var2.motionY;
      double var8 = var2.motionZ;
      if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
         var4 = var2.accelerationX;
         var6 = var2.accelerationY;
         var8 = var2.accelerationZ;
         if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
            return null;
         }
      }

      double var10 = var2.posX;
      double var12 = var2.posY;
      double var14 = var2.posZ;
      int var16 = var2.ticksExisted;
      var3.points.add(new Vec3(var10, var12, var14));

      for (int var17 = 0; var17 < 300; var17++) {
         Vec3 var18 = new Vec3(var10, var12, var14);
         Vec3 var19 = new Vec3(var10 + var4, var12 + var6, var14 + var8);
         if (step(var1, var2, var2.shootingEntity, var16, 25, var18, var19, var2.width * 0.5, var3, var17)) {
            return var3;
         }

         var10 += var4;
         var12 += var6;
         var14 += var8;
         var3.points.add(new Vec3(var10, var12, var14));
         var16++;
         if (var12 < -64.0) {
            break;
         }
      }

      var3.ticks = 300.0;
      return var3;
   }

   private static boolean step(
      Minecraft var0, Entity var1, Entity var2, int var3, int var4, Vec3 var5, Vec3 var6, double var7, Recovered_24.Path var9, int var10
   ) {
      MovingObjectPosition var11 = var0.theWorld.rayTraceBlocks(var5, var6, false, true, false);
      Vec3 var12 = var11 != null && var11.hitVec != null ? var11.hitVec : var6;
      double var13 = var5.squareDistanceTo(var12);
      Entity var15 = null;
      Vec3 var16 = null;
      AxisAlignedBB var17 = new AxisAlignedBB(var5.xCoord, var5.yCoord, var5.zCoord, var5.xCoord, var5.yCoord, var5.zCoord)
         .addCoord(var6.xCoord - var5.xCoord, var6.yCoord - var5.yCoord, var6.zCoord - var5.zCoord)
         .expand(1.0 + var7, 1.0 + var7, 1.0 + var7);

      for (Entity var19 : var0.theWorld.getEntitiesWithinAABBExcludingEntity(var1, var17)) {
         if (var19.canBeCollidedWith() && !(var19 instanceof EntityArmorStand) && var19 instanceof EntityLivingBase && (var19 != var2 || var3 >= var4)) {
            double var20 = 0.3 + var7;
            AxisAlignedBB var22 = var19.getEntityBoundingBox().expand(var20, var20, var20);
            MovingObjectPosition var23 = var22.calculateIntercept(var5, var12);
            Vec3 var24 = var23 != null ? var23.hitVec : (var22.isVecInside(var5) ? var5 : null);
            if (var24 != null) {
               double var25 = var5.squareDistanceTo(var24);
               if (var25 + 1.0E-7 < var13) {
                  var13 = var25;
                  var15 = var19;
                  var16 = var24;
               }
            }
         }
      }

      if (var15 != null) {
         var9.points.add(var16);
         var9.hitType = 1;
         var9.hitEntity = var15;
         var9.landing = var16;
         var9.ticks = var10 + fraction(var5, var6, var16);
         return true;
      } else if (var11 != null && var11.typeOfHit == MovingObjectType.BLOCK && var11.hitVec != null) {
         var9.points.add(var11.hitVec);
         var9.face = var11.sideHit;
         var9.hitType = var11.sideHit.getAxis() == Axis.Y ? 3 : 2;
         var9.landing = var11.hitVec;
         var9.ticks = var10 + fraction(var5, var6, var11.hitVec);
         return true;
      } else {
         return false;
      }
   }

   private static double fraction(Vec3 var0, Vec3 var1, Vec3 var2) {
      double var3 = var0.squareDistanceTo(var1);
      return var3 <= 1.0E-7 ? 0.0 : Math.max(0.0, Math.min(1.0, Math.sqrt(var0.squareDistanceTo(var2) / var3)));
   }

   private Recovered_24.Path heldPath(Minecraft var1, float var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      float var4 = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * var2;
      float var5 = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * var2;
      double var6 = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var2;
      double var8 = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var2;
      double var10 = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var2;
      ItemStack var12 = var3.getHeldItem();
      int var13 = var3.getItemInUseCount();
      long var14 = System.nanoTime();
      long var16 = var14 - this.heldAt;
      boolean var18 = this.heldKnown
         && var4 == this.heldYaw
         && var5 == this.heldPitch
         && var6 == this.heldX
         && var8 == this.heldY
         && var10 == this.heldZ
         && var12 == this.heldStack
         && var13 == this.heldUse;
      if (!var18 || var16 >= 50000000L) {
         this.heldPath = this.held(var1, var2);
         this.heldKnown = true;
         this.heldAt = var14;
         this.heldYaw = var4;
         this.heldPitch = var5;
         this.heldX = var6;
         this.heldY = var8;
         this.heldZ = var10;
         this.heldStack = var12;
         this.heldUse = var13;
      }

      return this.heldPath;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean() && var2.theWorld != null && var2.thePlayer != null) {
         RenderManager var3 = var2.getRenderManager();
         float var4 = var1.partialTicks;
         Recovered_24.Path var5 = this.heldItem.getBoolean() ? this.heldPath(var2, var4) : null;
         if (!this.paths.isEmpty() || var5 != null && var5.points.size() >= 2) {
            Map var6 = this.paths;
            if (var5 != null && var5.points.size() >= 2) {
               var6 = new IdentityHashMap<>(this.paths);
               var6.put(var2.thePlayer, var5);
            }

            float var7 = this.pathOpacity.getInt(100) / 100.0F;
            float var8 = this.explosionOpacity.getInt(30) / 100.0F;
            GlStateManager.pushMatrix();
            GlStateManager.disableTexture2D();
            GL11.glDisable(3553);
            GlStateManager.disableLighting();
            GL11.glDisable(2896);
            GlStateManager.disableCull();
            GlStateManager.disableDepth();
            GlStateManager.depthMask(false);
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GL11.glEnable(2848);
            Tessellator var9 = Tessellator.getInstance();
            WorldRenderer var10 = var9.getWorldRenderer();
            ArrayList var11 = new ArrayList();

            try {
               for (Entry var13 : var6.entrySet()) {
                  Entity var14 = (Entity)var13.getKey();
                  Recovered_24.Path var15 = (Recovered_24.Path)var13.getValue();
                  boolean var16 = var15 == var5;
                  double var17 = var16 ? var15.points.get(0).xCoord : var14.lastTickPosX + (var14.posX - var14.lastTickPosX) * var4;
                  double var19 = var16 ? var15.points.get(0).yCoord : var14.lastTickPosY + (var14.posY - var14.lastTickPosY) * var4;
                  double var21 = var16 ? var15.points.get(0).zCoord : var14.lastTickPosZ + (var14.posZ - var14.lastTickPosZ) * var4;
                  int var23 = withAlpha(KIND_COLOURS[var15.kind], var7);
                  GL11.glLineWidth((float)this.thickness.getDouble(2.0));
                  int var24 = var15.points.size();
                  var10.begin(3, DefaultVertexFormats.POSITION_COLOR);
                  vertex(var10, var17 - var3.viewerPosX, var19 - var3.viewerPosY, var21 - var3.viewerPosZ, var23);

                  for (int var25 = 1; var25 < var24; var25++) {
                     Vec3 var26 = var15.points.get(var25);
                     float var27 = 1.0F - 0.7F * var25 / Math.max(1, var24 - 1);
                     vertex(var10, var26.xCoord - var3.viewerPosX, var26.yCoord - var3.viewerPosY, var26.zCoord - var3.viewerPosZ, withAlpha(var23, var27));
                  }

                  var9.draw();
                  if (this.landingPoint.getBoolean() && var15.landing != null) {
                     if (var15.hitType == 1 && var15.hitEntity != null) {
                        brackets(var10, var9, interpolatedBox(var15.hitEntity, var4).expand(0.1, 0.1, 0.1), var3, colour(this.entityLanding, 16731501));
                     } else if (var15.hitType == 2 || var15.hitType == 3) {
                        mark(
                           var10,
                           var9,
                           var15.landing,
                           var15.face,
                           var3,
                           var15.hitType == 2 ? colour(this.wallLanding, 16765503) : colour(this.groundLanding, 8191851)
                        );
                     }
                  }

                  if (this.explosion.getBoolean() && var15.kind == 0 && var15.landing != null) {
                     blast(var10, var9, var15.landing, this.explosionSize.getDouble(3.0), var3, KIND_COLOURS[0], var8);
                  }

                  if (this.collisionTimer.getBoolean() && var15.landing != null) {
                     var11.add(new Object[]{var15.landing, Math.max(0.0, var15.ticks - (var16 ? 0.0F : var4)) / 20.0});
                  }
               }
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               GlStateManager.enableTexture2D();
               GlStateManager.depthMask(true);
               GlStateManager.enableDepth();
               GlStateManager.enableCull();
               GlStateManager.disableBlend();
               GlStateManager.enableAlpha();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.popMatrix();
            }

            for (Object[] var32 : var11) {
               label(var2, var3, (Vec3)var32[0], String.format(S.d("ZQFvPQDCaacofg==", 1701757030), (Double)var32[1]));
            }
         }
      }
   }

   private static void vertex(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.pos(var1, var3, var5).color((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, (var7 >>> 24) / 255.0F).endVertex();
   }

   private static void blast(WorldRenderer var0, Tessellator var1, Vec3 var2, double var3, RenderManager var5, int var6, float var7) {
      double var8 = var2.xCoord - var5.viewerPosX;
      double var10 = var2.yCoord - var5.viewerPosY;
      double var12 = var2.zCoord - var5.viewerPosZ;
      byte var14 = 10;
      byte var15 = 20;
      int var16 = withAlpha(var6, var7 * 0.6F);
      var0.begin(7, DefaultVertexFormats.POSITION_COLOR);

      for (int var17 = 0; var17 < var14; var17++) {
         double var18 = Math.PI * var17 / var14 - (Math.PI / 2);
         double var20 = Math.PI * (var17 + 1) / var14 - (Math.PI / 2);

         for (int var22 = 0; var22 < var15; var22++) {
            double var23 = (Math.PI * 2) * var22 / var15;
            double var25 = (Math.PI * 2) * (var22 + 1) / var15;
            sphereVertex(var0, var8, var10, var12, var3, var18, var23, var16);
            sphereVertex(var0, var8, var10, var12, var3, var18, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var23, var16);
         }
      }

      var1.draw();
      int var27 = withAlpha(var6, Math.min(1.0F, var7 * 2.0F));
      var0.begin(2, DefaultVertexFormats.POSITION_COLOR);

      for (int var28 = 0; var28 < 48; var28++) {
         double var19 = (Math.PI * 2) * var28 / 48.0;
         vertex(var0, var8 + Math.cos(var19) * var3, var10, var12 + Math.sin(var19) * var3, var27);
      }

      var1.draw();
   }

   private static void sphereVertex(WorldRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      double var14 = Math.cos(var9) * var7;
      vertex(var0, var1 + Math.cos(var11) * var14, var3 + Math.sin(var9) * var7, var5 + Math.sin(var11) * var14, var13);
   }

   private static int withAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private static void mark(WorldRenderer var0, Tessellator var1, Vec3 var2, EnumFacing var3, RenderManager var4, int var5) {
      double var6 = var2.xCoord - var4.viewerPosX + var3.getFrontOffsetX() * 0.004;
      double var8 = var2.yCoord - var4.viewerPosY + var3.getFrontOffsetY() * 0.004;
      double var10 = var2.zCoord - var4.viewerPosZ + var3.getFrontOffsetZ() * 0.004;
      double var12;
      double var14;
      double var16;
      double var18;
      double var20;
      double var22;
      if (var3.getAxis() == Axis.Y) {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else if (var3.getAxis() == Axis.X) {
         var12 = 0.0;
         var14 = 1.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 1.0;
         var22 = 0.0;
      }

      double var24 = 0.22;
      int var26 = withAlpha(var5, 0.3F);
      var0.begin(7, DefaultVertexFormats.POSITION_COLOR);
      vertex(var0, var6 - var12 * var24 - var18 * var24, var8 - var14 * var24 - var20 * var24, var10 - var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 - var18 * var24, var8 + var14 * var24 - var20 * var24, var10 + var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 + var18 * var24, var8 + var14 * var24 + var20 * var24, var10 + var16 * var24 + var22 * var24, var26);
      vertex(var0, var6 - var12 * var24 + var18 * var24, var8 - var14 * var24 + var20 * var24, var10 - var16 * var24 + var22 * var24, var26);
      var1.draw();
      GL11.glLineWidth(2.0F);
      var0.begin(1, DefaultVertexFormats.POSITION_COLOR);
      double var27 = var24 * 1.4;
      vertex(var0, var6 - var12 * var27, var8 - var14 * var27, var10 - var16 * var27, var5);
      vertex(var0, var6 + var12 * var27, var8 + var14 * var27, var10 + var16 * var27, var5);
      vertex(var0, var6 - var18 * var27, var8 - var20 * var27, var10 - var22 * var27, var5);
      vertex(var0, var6 + var18 * var27, var8 + var20 * var27, var10 + var22 * var27, var5);
      var1.draw();
   }

   private static void brackets(WorldRenderer var0, Tessellator var1, AxisAlignedBB var2, RenderManager var3, int var4) {
      double[] var5 = new double[]{var2.minX - var3.viewerPosX, var2.maxX - var3.viewerPosX};
      double[] var6 = new double[]{var2.minY - var3.viewerPosY, var2.maxY - var3.viewerPosY};
      double[] var7 = new double[]{var2.minZ - var3.viewerPosZ, var2.maxZ - var3.viewerPosZ};
      double var8 = Math.min(0.25, (var2.maxX - var2.minX) * 0.35);
      GL11.glLineWidth(2.0F);
      var0.begin(1, DefaultVertexFormats.POSITION_COLOR);

      for (int var10 = 0; var10 < 2; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            for (int var12 = 0; var12 < 2; var12++) {
               double var13 = var5[var10];
               double var15 = var6[var11];
               double var17 = var7[var12];
               double var19 = var10 == 0 ? var8 : -var8;
               double var21 = var11 == 0 ? var8 : -var8;
               double var23 = var12 == 0 ? var8 : -var8;
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13 + var19, var15, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15 + var21, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15, var17 + var23, var4);
            }
         }
      }

      var1.draw();
   }

   private static AxisAlignedBB interpolatedBox(Entity var0, float var1) {
      double var2 = var0.lastTickPosX + (var0.posX - var0.lastTickPosX) * var1 - var0.posX;
      double var4 = var0.lastTickPosY + (var0.posY - var0.lastTickPosY) * var1 - var0.posY;
      double var6 = var0.lastTickPosZ + (var0.posZ - var0.lastTickPosZ) * var1 - var0.posZ;
      return var0.getEntityBoundingBox().offset(var2, var4, var6);
   }

   private static void label(Minecraft var0, RenderManager var1, Vec3 var2, String var3) {
      FontRenderer var4 = var0.fontRendererObj;
      double var5 = var2.xCoord - var1.viewerPosX;
      double var7 = var2.yCoord - var1.viewerPosY + 0.35;
      double var9 = var2.zCoord - var1.viewerPosZ;
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      float var13 = (float)(0.016 * Math.max(1.0, var11 / 6.0));
      GlStateManager.pushMatrix();
      GlStateManager.translate(var5, var7, var9);
      GlStateManager.rotate(-var1.playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(var1.playerViewX, 1.0F, 0.0F, 0.0F);
      GlStateManager.scale(-var13, -var13, var13);
      GlStateManager.disableLighting();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.enableBlend();
      int var14 = var4.getStringWidth(var3) / 2;
      Gui.drawRect(-var14 - 3, -2, var14 + 3, var4.FONT_HEIGHT, -1609560048);
      GlStateManager.enableBlend();
      GlStateManager.enableTexture2D();
      var4.drawString(var3, -var14, 0, -1);
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.disableBlend();
      GlStateManager.popMatrix();
   }

   private static int colour(Property var0, int var1) {
      Integer var2 = Recovered_3j.parseColour(var0.getString(), 255);
      return var2 == null ? 0xFF000000 | var1 : var2;
   }

   private static final class Path {
      final List<Vec3> points = new ArrayList<>();
      int hitType = 0;
      Vec3 landing;
      EnumFacing face = EnumFacing.UP;
      Entity hitEntity;
      double ticks;
      int kind = 2;

      private Path() {
      }
   }
}
