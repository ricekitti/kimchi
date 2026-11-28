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

public final class o {
   public static final String CAT = S.d("QiKwbezO9Gm+uWs3IxjrFdGIfOP1gd7W", 527480780);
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
   private final Map<Entity, o.Path> paths = new IdentityHashMap<>();
   private o.Path heldPath;
   private boolean heldKnown;
   private long heldAt;
   private float heldYaw;
   private float heldPitch;
   private double heldX;
   private double heldY;
   private double heldZ;
   private ItemStack heldStack;
   private int heldUse;

   public o(Configuration var1) {
      this.enabled = var1.get(
         S.d("wpW9GXe+pyaLrdmz/h12uTYqVOUi1AtS", -110253934),
         S.d("/FqjbVtgc70y8aNFGFU=", -220805044),
         false,
         S.d("HbllozX6nEQd/eP/+iGNJUPZyoWssM8pipAyIgNh1xSb8oGe9JLDxdMnYKi1yq3pJOlFBZMUvZ1BC5nuQ4OkWFcl6JnZBpBL1FXtifk4ZYPMeqZAGBVb+KViIIXpfw==", 1524208963)
      );
      this.fireballs = var1.get(
         S.d("rDkTXvD0CtkGJlcfFXYxm993kBS+gJKi", 1885115723),
         S.d("1+auIT2MnwGsEkYvnckdl65L41piw+5jQzijMO1ukYc=", 1663519863),
         true,
         S.d("REq7sPP/y0X76Cy3amUA8GiMa3H64+ANz4wOCQNpREw=", -1686948525)
      );
      this.pearls = var1.get(
         S.d("SFFkgFhbPWGteJ1I9QPm7U+Maxmq1Edv", -1919473604),
         S.d("tLL7PDtbY5bRt2ZxC301fq3+EXZoa0DiLPzTJ43C659lhV6ZWDw=", -939033241),
         true,
         S.d("qMxsu+acZRiKmuenU780eUcVqRekfze4W+oyyAOeEFNLUL+vY+c=", 1416795159)
      );
      this.arrows = var1.get(
         S.d("NJ7x7RQ2Z1oR1VARPBxf9K5l2MI9q71+", -234351054),
         S.d("QpZ4IGowSK/Bwup40dzKIGhetNo6SrZbqY8=", -1245493013),
         true,
         S.d("TIv+rlnS+PO6an8tgdNFrLmWVahwx6+Jbig=", 360945515)
      );
      this.eggs = var1.get(
         S.d("lmMag3T74f7WSonslznl4/LB0Dtd8HaV", 506325817),
         S.d("Wa8vf+6ZP0ITZ6bBYbOheFyyuBgmvQ==", -1505789679),
         true,
         S.d("qXKQfTH8o9zYbtTD5LHdxRrhKZlV0A==", 260536806)
      );
      this.snowballs = var1.get(
         S.d("ogxdWlqg3+1FRdddKSYNEH652FENUrUP", -501632604),
         S.d("d9ybtv9d3FjV2s4V+7NKLEqkcayamjCoinEX4HGsnZw=", -141603873),
         true,
         S.d("+A2aBYuy+fsS2zwqVESbkyuKmeEUHgGt3SQviorMqd8=", 1210876808)
      );

      for (String var5 : new String[]{
         S.d("ELo7bkDpFUWj4Ke4/JZmibRd", -1633893032),
         S.d("ntmbMgEuwho8Yg==", -1320175321),
         S.d("ZVsH8bNOHMyJgsB64GPjsIr4k8oqh6MN/0CfPQ==", 953090435),
         S.d("7bjpayY95T5Ely8hMtnsiXuMRo33CHZuUlrjoQ==", -1457541479),
         S.d("EgF2cc2tRy/mVgubQpLcPUm8lNHxnsjN", -210338847),
         S.d("mvoy/4yh3UyZPjLpfBIrYFDys6y9VnI0YLLJ4g==", 231528670),
         S.d("G+SaL8VekLxi7gyRnJRrtx2W5Xgxv5Sni4s=", -895165277),
         S.d("+MRBEs8teJ2bQ/PrK4yhSpDc14fjou1ab/bwPzFU", -974238240),
         S.d("ybhIcbze6JHZqHTF4lc8YYBaTzTMdw==", -350257733),
         S.d("W1djBreAtPTcTu2Ptz2aS9h0iMb13s1w6fKVm7suxds9qShTMJvhEA==", -1351092765),
         S.d("XP0+L2cLp8gDd1KzDoIUhz3CQ7ChRSEjUZ9kuN3zQHI9bw==", 979802752),
         S.d("MvxMq9Qn5PWEkRqGM/KjEEWbRDh+G8Mr5w5TFKxp38CnXg==", 1238291976),
         S.d("ewpKbvvea/xBUVZe8vMZZE0AbtT28UOCPq6YpPOo", -650087907),
         S.d("+iGcFA5MLjh+Dez5D453hr/ugXBnV89OJE6EvcET0W8VdMkSGnjcOQ==", -1106174704),
         S.d("nevdA5sDoTg/BkhvC60mZhsk/AQV0wnO1cbCstHG7gLJIHM9", 1245611297)
      }) {
         var1.getCategory(S.d("fRHEKEdVoIJT2XVfBZUnTQUotZ1XMqrj", 84842113)).remove(var5);
      }

      this.thickness = var1.get(
         S.d("iya7Xw4aMBF1q++PZ/rIN9s7SFwE/hi0", -1572368157),
         S.d("TlDV0U8HYVdpO4fLLbcqq5tQUUs=", -830753322),
         2.0,
         S.d("iwvduv7kjc/v0Z5OPAYqyZMxwlWyy6HktYZE+pVr", 652054430),
         1.0,
         5.0
      );
      this.entityLanding = var1.get(
         S.d("tn6tq+n44RbdgPXKnrDxWPvdGEKGpBa8", -704849297),
         S.d("ZE9RVAqKgjtk2amNXzFmR5SI7EZgMV0rgP4=", 537977454),
         S.d("in8AApzCKTqkWij6PaI=", -2047308211),
         S.d("Hcj2u1ZVxBJXOMXDuzFd+rIw8JX14uyDtwMRgCp2sO5h9GqR8H3syIjN4jPNkanu0RSOP4fGkwTyxZI6YLUyJg==", -2005110118)
      );
      this.wallLanding = var1.get(
         S.d("nRWI0IvSKiWvKg6C6ZAmDYCR4ro17HBp", 2008196325),
         S.d("NqtRds5gU5VGorCa4AKNf76dsBGe+w==", 939006408),
         S.d("+S5O+35OeFCrXJF6/G0=", 1525421197),
         S.d("kaKzn6YZWySXQY9mv30GlJg5BepproSXxxKE66qZh7HtaMU0oirEAxa1q5y3ODY7X0pQuiUsaL5dUwq+", -1875669744)
      );
      this.groundLanding = var1.get(
         S.d("JJfrlW9wE+oqgvjjitm9u0Dx7qrtpZtH", -518161326),
         S.d("9DyCFWUwaawX1WnXRNL5mjruRgxDNv4oxehEn9XI", 741043468),
         S.d("5r+lPj4a6GRUp8VyS0Q=", -675393221),
         S.d("zeA9/oNoe/gbN4bJIq2xHdu56+Aqt7wewxwQWahoIb0rIBWN2jIV7LJKGIspp+MSgLE0BfdVdWfp7LazHeGEubLcG0A=", -722891437)
      );
      this.landingPoint = var1.get(
         S.d("ZSGywmurIYIoLnN6BS2/fkywx29V+qXw", 2049374523),
         S.d("A/9cSV2kq3wawUxaEZj3ZMae/HYsj7uq", 1839796228),
         true,
         S.d("bRoFDf6ybi7kqm1ss8E9Rx2Gt4d2Xw1BIuBHkSdOStKEZs82e2AhIi7p", 120026982)
      );
      this.collisionTimer = var1.get(
         S.d("mCrQGT4DFIqXSAyEBdBtshn8sy31BF34", -1198184881),
         S.d("5NVYMOU0xPjnKdTz4Ksgch71t1qYv3yNrz715A==", -2076570582),
         true,
         S.d("uKzUbnF3aJ27PTKW3jK4Zj5bP8FCmQKz8sY8RGotaYM0ZHQmXzSNSKroSgaGFe9RzIJ3AvG4", -288934637)
      );
      this.pathOpacity = var1.get(
         S.d("z6tvQxVgPEy5lhnYrsyIo95VLQe9soxM", 1393892755),
         S.d("dTyTQ5Z+9leu2oDxiYmTkloeCTxocmbz", 932074772),
         100,
         S.d("MmjUcSBiS7kicrtgrinSe2DBDXDWwsJjUju6gsBElApjtQ==", -234737946),
         0,
         100
      );
      this.explosion = var1.get(
         S.d("yPONmoRRw5u6wmsi4Kv4hYhVa9JUYzyf", 968931413),
         S.d("PbVyg4sIayybJ1qlRn7pFs8hTOQIPmYOkwk81BcYX3M=", 2105635862),
         true,
         S.d("+OP57HliURWnjUw/o8Gir4mnZN7x/qKkaM2vt5bzQOeqbr1IzaIjkIL6f4Ux7vOu/fmNYopZ/Ev9hW9gEpObeE55liOI7hWA", 611318421)
      );
      this.explosionSize = var1.get(
         S.d("AHMdJEpBV4HxT8MN9zblk2Yr7PaCJeCY", 1330640099),
         S.d("IChxuqnj5o2wonmz0V+tEfTz1CBR1NUUxXqP+Q==", 1237244164),
         3.0,
         S.d("3Dor3EwOoB62RpWqUhl1A/yEImelj5Mf7DWVg7y1Il2ABymXj4HanSnMj8+4q7lF7uP1jilYe5f6lf6LNY4/GA==", 1716980899),
         1.0,
         8.0
      );
      this.explosionOpacity = var1.get(
         S.d("zHpLrvCPtn+za7JEL8J8Ygd2VTx4gNVS", 1674759596),
         S.d("JEAML4o2sqPdYBxhJAig9Mf2GdRFAIaq7//1lLokmF2hFw==", -1194217733),
         30,
         S.d("lK7p4Og4BmHrHpjBJ7bQVLA1kenpuQWdmhmSWJs71ZKr8aICnnN7KXYKkyA=", -377838307),
         0,
         100
      );
      this.heldItem = var1.get(
         S.d("mw6vhsZsmTEOHpaTVD0PZHqGlsKrtnMg", -804190428),
         S.d("iZD/uWKkr4XtTdBT9QYBTlef", -1204360864),
         true,
         S.d("5griJc3RVWa9Cde4Pesdja6tRzqgsaueiZ0olzbjt8kItH1525gX9NRCmycoNDcdGRpFkqPbXBxVrqHURzf2uPf1cMTd7XzyQWNXvENljVONZIW5R3Y5OW+Q0nM2Nmi4", -1559882146)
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
         Minecraft var2 = Minecraft.func_71410_x();
         if (this.enabled.getBoolean() && var2.field_71441_e != null && var2.field_71439_g != null) {
            for (Entity var4 : var2.field_71441_e.field_72996_f) {
               if (!var4.field_70128_L) {
                  o.Path var5 = null;
                  if (var4 instanceof EntityFireball) {
                     if (this.fireballs.getBoolean()) {
                        var5 = this.fireball(var2, (EntityFireball)var4);
                     }
                  } else if (var4 instanceof EntityArrow) {
                     if (this.arrows.getBoolean() && flying(var4)) {
                        var5 = this.falling(var2, var4, ((EntityArrow)var4).field_70250_c, 0.99, 0.6, 0.05, 200);
                     }
                  } else if (var4 instanceof EntityEnderPearl
                     ? this.pearls.getBoolean()
                     : (var4 instanceof EntityEgg ? this.eggs.getBoolean() : var4 instanceof EntitySnowball && this.snowballs.getBoolean())) {
                     var5 = this.falling(var2, var4, ((EntityThrowable)var4).func_85052_h(), 0.99, 0.8, 0.03, 200);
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
      return var0.field_70173_aa < 2
         || var0.field_70165_t != var0.field_70169_q
         || var0.field_70163_u != var0.field_70167_r
         || var0.field_70161_v != var0.field_70166_s;
   }

   private o.Path falling(Minecraft var1, Entity var2, Entity var3, double var4, double var6, double var8, int var10) {
      o.Path var11 = new o.Path();
      double var12 = var2.field_70165_t;
      double var14 = var2.field_70163_u;
      double var16 = var2.field_70161_v;
      double var18 = var2.field_70159_w;
      double var20 = var2.field_70181_x;
      double var22 = var2.field_70179_y;
      int var24 = var2.field_70173_aa;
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
         boolean var28 = var1.field_71441_e.func_180495_p(new BlockPos(var12, var14, var16)).func_177230_c().func_149688_o() == Material.field_151586_h;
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

   private o.Path held(Minecraft var1, float var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      ItemStack var4 = var3.func_70694_bm();
      if (var4 == null) {
         return null;
      }

      Item var5 = var4.func_77973_b();
      float var6 = var3.field_70126_B + (var3.field_70177_z - var3.field_70126_B) * var2;
      float var7 = var3.field_70127_C + (var3.field_70125_A - var3.field_70127_C) * var2;
      double var12 = 0.8;
      float var14 = 0.0F;
      double var8;
      double var10;
      int var15;
      if (var5 instanceof ItemBow) {
         if (!var3.func_71039_bw()) {
            return null;
         }

         float var16 = (var4.func_77988_m() - var3.func_71052_bv()) / 20.0F;
         var16 = (var16 * var16 + var16 * 2.0F) / 3.0F;
         if (var16 < 0.1F) {
            return null;
         }

         var8 = Math.min(1.0F, var16) * 3.0;
         var10 = 0.05;
         var12 = 0.6;
         var15 = 2;
      } else if (!(var5 instanceof ItemEnderPearl) && !(var5 instanceof ItemSnowball) && !(var5 instanceof ItemEgg)) {
         if (!(var5 instanceof ItemPotion) || !ItemPotion.func_77831_g(var4.func_77960_j())) {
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

      double var39 = var3.field_70142_S + (var3.field_70165_t - var3.field_70142_S) * var2 - MathHelper.func_76134_b(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var18 = var3.field_70137_T + (var3.field_70163_u - var3.field_70137_T) * var2 + var3.func_70047_e() - 0.1;
      double var20 = var3.field_70136_U + (var3.field_70161_v - var3.field_70136_U) * var2 - MathHelper.func_76126_a(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var22 = -MathHelper.func_76126_a(var6 / 180.0F * (float) Math.PI) * MathHelper.func_76134_b(var7 / 180.0F * (float) Math.PI);
      double var24 = MathHelper.func_76134_b(var6 / 180.0F * (float) Math.PI) * MathHelper.func_76134_b(var7 / 180.0F * (float) Math.PI);
      double var26 = -MathHelper.func_76126_a((var7 + var14) / 180.0F * (float) Math.PI);
      double var28 = Math.sqrt(var22 * var22 + var26 * var26 + var24 * var24);
      var22 = var22 / var28 * var8;
      var26 = var26 / var28 * var8;
      var24 = var24 / var28 * var8;
      o.Path var30 = new o.Path();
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
         boolean var35 = var1.field_71441_e.func_180495_p(new BlockPos(var39, var18, var20)).func_177230_c().func_149688_o() == Material.field_151586_h;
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

   private o.Path fireball(Minecraft var1, EntityFireball var2) {
      o.Path var3 = new o.Path();
      var3.kind = 0;
      double var4 = var2.field_70159_w;
      double var6 = var2.field_70181_x;
      double var8 = var2.field_70179_y;
      if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
         var4 = var2.field_70232_b;
         var6 = var2.field_70233_c;
         var8 = var2.field_70230_d;
         if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
            return null;
         }
      }

      double var10 = var2.field_70165_t;
      double var12 = var2.field_70163_u;
      double var14 = var2.field_70161_v;
      int var16 = var2.field_70173_aa;
      var3.points.add(new Vec3(var10, var12, var14));

      for (int var17 = 0; var17 < 300; var17++) {
         Vec3 var18 = new Vec3(var10, var12, var14);
         Vec3 var19 = new Vec3(var10 + var4, var12 + var6, var14 + var8);
         if (step(var1, var2, var2.field_70235_a, var16, 25, var18, var19, var2.field_70130_N * 0.5, var3, var17)) {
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

   private static boolean step(Minecraft var0, Entity var1, Entity var2, int var3, int var4, Vec3 var5, Vec3 var6, double var7, o.Path var9, int var10) {
      MovingObjectPosition var11 = var0.field_71441_e.func_147447_a(var5, var6, false, true, false);
      Vec3 var12 = var11 != null && var11.field_72307_f != null ? var11.field_72307_f : var6;
      double var13 = var5.func_72436_e(var12);
      Entity var15 = null;
      Vec3 var16 = null;
      AxisAlignedBB var17 = new AxisAlignedBB(
            var5.field_72450_a, var5.field_72448_b, var5.field_72449_c, var5.field_72450_a, var5.field_72448_b, var5.field_72449_c
         )
         .func_72321_a(var6.field_72450_a - var5.field_72450_a, var6.field_72448_b - var5.field_72448_b, var6.field_72449_c - var5.field_72449_c)
         .func_72314_b(1.0 + var7, 1.0 + var7, 1.0 + var7);

      for (Entity var19 : var0.field_71441_e.func_72839_b(var1, var17)) {
         if (var19.func_70067_L() && !(var19 instanceof EntityArmorStand) && var19 instanceof EntityLivingBase && (var19 != var2 || var3 >= var4)) {
            double var20 = 0.3 + var7;
            AxisAlignedBB var22 = var19.func_174813_aQ().func_72314_b(var20, var20, var20);
            MovingObjectPosition var23 = var22.func_72327_a(var5, var12);
            Vec3 var24 = var23 != null ? var23.field_72307_f : (var22.func_72318_a(var5) ? var5 : null);
            if (var24 != null) {
               double var25 = var5.func_72436_e(var24);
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
      } else if (var11 != null && var11.field_72313_a == MovingObjectType.BLOCK && var11.field_72307_f != null) {
         var9.points.add(var11.field_72307_f);
         var9.face = var11.field_178784_b;
         var9.hitType = var11.field_178784_b.func_176740_k() == Axis.Y ? 3 : 2;
         var9.landing = var11.field_72307_f;
         var9.ticks = var10 + fraction(var5, var6, var11.field_72307_f);
         return true;
      } else {
         return false;
      }
   }

   private static double fraction(Vec3 var0, Vec3 var1, Vec3 var2) {
      double var3 = var0.func_72436_e(var1);
      return var3 <= 1.0E-7 ? 0.0 : Math.max(0.0, Math.min(1.0, Math.sqrt(var0.func_72436_e(var2) / var3)));
   }

   private o.Path heldPath(Minecraft var1, float var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      float var4 = var3.field_70126_B + (var3.field_70177_z - var3.field_70126_B) * var2;
      float var5 = var3.field_70127_C + (var3.field_70125_A - var3.field_70127_C) * var2;
      double var6 = var3.field_70142_S + (var3.field_70165_t - var3.field_70142_S) * var2;
      double var8 = var3.field_70137_T + (var3.field_70163_u - var3.field_70137_T) * var2;
      double var10 = var3.field_70136_U + (var3.field_70161_v - var3.field_70136_U) * var2;
      ItemStack var12 = var3.func_70694_bm();
      int var13 = var3.func_71052_bv();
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean() && var2.field_71441_e != null && var2.field_71439_g != null) {
         RenderManager var3 = var2.func_175598_ae();
         float var4 = var1.partialTicks;
         o.Path var5 = this.heldItem.getBoolean() ? this.heldPath(var2, var4) : null;
         if (!this.paths.isEmpty() || var5 != null && var5.points.size() >= 2) {
            Map var6 = this.paths;
            if (var5 != null && var5.points.size() >= 2) {
               var6 = new IdentityHashMap<>(this.paths);
               var6.put(var2.field_71439_g, var5);
            }

            float var7 = this.pathOpacity.getInt(100) / 100.0F;
            float var8 = this.explosionOpacity.getInt(30) / 100.0F;
            GlStateManager.func_179094_E();
            GlStateManager.func_179090_x();
            GL11.glDisable(3553);
            GlStateManager.func_179140_f();
            GL11.glDisable(2896);
            GlStateManager.func_179129_p();
            GlStateManager.func_179097_i();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GL11.glEnable(2848);
            Tessellator var9 = Tessellator.func_178181_a();
            WorldRenderer var10 = var9.func_178180_c();
            ArrayList var11 = new ArrayList();

            try {
               for (Entry var13 : var6.entrySet()) {
                  Entity var14 = (Entity)var13.getKey();
                  o.Path var15 = (o.Path)var13.getValue();
                  boolean var16 = var15 == var5;
                  double var17 = var16 ? var15.points.get(0).field_72450_a : var14.field_70142_S + (var14.field_70165_t - var14.field_70142_S) * var4;
                  double var19 = var16 ? var15.points.get(0).field_72448_b : var14.field_70137_T + (var14.field_70163_u - var14.field_70137_T) * var4;
                  double var21 = var16 ? var15.points.get(0).field_72449_c : var14.field_70136_U + (var14.field_70161_v - var14.field_70136_U) * var4;
                  int var23 = withAlpha(KIND_COLOURS[var15.kind], var7);
                  GL11.glLineWidth((float)this.thickness.getDouble(2.0));
                  int var24 = var15.points.size();
                  var10.func_181668_a(3, DefaultVertexFormats.field_181706_f);
                  vertex(var10, var17 - var3.field_78730_l, var19 - var3.field_78731_m, var21 - var3.field_78728_n, var23);

                  for (int var25 = 1; var25 < var24; var25++) {
                     Vec3 var26 = var15.points.get(var25);
                     float var27 = 1.0F - 0.7F * var25 / Math.max(1, var24 - 1);
                     vertex(
                        var10,
                        var26.field_72450_a - var3.field_78730_l,
                        var26.field_72448_b - var3.field_78731_m,
                        var26.field_72449_c - var3.field_78728_n,
                        withAlpha(var23, var27)
                     );
                  }

                  var9.func_78381_a();
                  if (this.landingPoint.getBoolean() && var15.landing != null) {
                     if (var15.hitType == 1 && var15.hitEntity != null) {
                        brackets(var10, var9, interpolatedBox(var15.hitEntity, var4).func_72314_b(0.1, 0.1, 0.1), var3, colour(this.entityLanding, 16731501));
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
               GlStateManager.func_179098_w();
               GlStateManager.func_179132_a(true);
               GlStateManager.func_179126_j();
               GlStateManager.func_179089_o();
               GlStateManager.func_179084_k();
               GlStateManager.func_179141_d();
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.func_179121_F();
            }

            for (Object[] var32 : var11) {
               label(var2, var3, (Vec3)var32[0], String.format(S.d("mAXTGmayPp9pSg==", -1625883837), (Double)var32[1]));
            }
         }
      }
   }

   private static void vertex(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.func_181662_b(var1, var3, var5)
         .func_181666_a((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, (var7 >>> 24) / 255.0F)
         .func_181675_d();
   }

   private static void blast(WorldRenderer var0, Tessellator var1, Vec3 var2, double var3, RenderManager var5, int var6, float var7) {
      double var8 = var2.field_72450_a - var5.field_78730_l;
      double var10 = var2.field_72448_b - var5.field_78731_m;
      double var12 = var2.field_72449_c - var5.field_78728_n;
      byte var14 = 10;
      byte var15 = 20;
      int var16 = withAlpha(var6, var7 * 0.6F);
      var0.func_181668_a(7, DefaultVertexFormats.field_181706_f);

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

      var1.func_78381_a();
      int var27 = withAlpha(var6, Math.min(1.0F, var7 * 2.0F));
      var0.func_181668_a(2, DefaultVertexFormats.field_181706_f);

      for (int var28 = 0; var28 < 48; var28++) {
         double var19 = (Math.PI * 2) * var28 / 48.0;
         vertex(var0, var8 + Math.cos(var19) * var3, var10, var12 + Math.sin(var19) * var3, var27);
      }

      var1.func_78381_a();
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
      double var6 = var2.field_72450_a - var4.field_78730_l + var3.func_82601_c() * 0.004;
      double var8 = var2.field_72448_b - var4.field_78731_m + var3.func_96559_d() * 0.004;
      double var10 = var2.field_72449_c - var4.field_78728_n + var3.func_82599_e() * 0.004;
      double var12;
      double var14;
      double var16;
      double var18;
      double var20;
      double var22;
      if (var3.func_176740_k() == Axis.Y) {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else if (var3.func_176740_k() == Axis.X) {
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
      var0.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      vertex(var0, var6 - var12 * var24 - var18 * var24, var8 - var14 * var24 - var20 * var24, var10 - var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 - var18 * var24, var8 + var14 * var24 - var20 * var24, var10 + var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 + var18 * var24, var8 + var14 * var24 + var20 * var24, var10 + var16 * var24 + var22 * var24, var26);
      vertex(var0, var6 - var12 * var24 + var18 * var24, var8 - var14 * var24 + var20 * var24, var10 - var16 * var24 + var22 * var24, var26);
      var1.func_78381_a();
      GL11.glLineWidth(2.0F);
      var0.func_181668_a(1, DefaultVertexFormats.field_181706_f);
      double var27 = var24 * 1.4;
      vertex(var0, var6 - var12 * var27, var8 - var14 * var27, var10 - var16 * var27, var5);
      vertex(var0, var6 + var12 * var27, var8 + var14 * var27, var10 + var16 * var27, var5);
      vertex(var0, var6 - var18 * var27, var8 - var20 * var27, var10 - var22 * var27, var5);
      vertex(var0, var6 + var18 * var27, var8 + var20 * var27, var10 + var22 * var27, var5);
      var1.func_78381_a();
   }

   private static void brackets(WorldRenderer var0, Tessellator var1, AxisAlignedBB var2, RenderManager var3, int var4) {
      double[] var5 = new double[]{var2.field_72340_a - var3.field_78730_l, var2.field_72336_d - var3.field_78730_l};
      double[] var6 = new double[]{var2.field_72338_b - var3.field_78731_m, var2.field_72337_e - var3.field_78731_m};
      double[] var7 = new double[]{var2.field_72339_c - var3.field_78728_n, var2.field_72334_f - var3.field_78728_n};
      double var8 = Math.min(0.25, (var2.field_72336_d - var2.field_72340_a) * 0.35);
      GL11.glLineWidth(2.0F);
      var0.func_181668_a(1, DefaultVertexFormats.field_181706_f);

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

      var1.func_78381_a();
   }

   private static AxisAlignedBB interpolatedBox(Entity var0, float var1) {
      double var2 = var0.field_70142_S + (var0.field_70165_t - var0.field_70142_S) * var1 - var0.field_70165_t;
      double var4 = var0.field_70137_T + (var0.field_70163_u - var0.field_70137_T) * var1 - var0.field_70163_u;
      double var6 = var0.field_70136_U + (var0.field_70161_v - var0.field_70136_U) * var1 - var0.field_70161_v;
      return var0.func_174813_aQ().func_72317_d(var2, var4, var6);
   }

   private static void label(Minecraft var0, RenderManager var1, Vec3 var2, String var3) {
      FontRenderer var4 = var0.field_71466_p;
      double var5 = var2.field_72450_a - var1.field_78730_l;
      double var7 = var2.field_72448_b - var1.field_78731_m + 0.35;
      double var9 = var2.field_72449_c - var1.field_78728_n;
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      float var13 = (float)(0.016 * Math.max(1.0, var11 / 6.0));
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(var5, var7, var9);
      GlStateManager.func_179114_b(-var1.field_78735_i, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(var1.field_78732_j, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179152_a(-var13, -var13, var13);
      GlStateManager.func_179140_f();
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(false);
      GlStateManager.func_179147_l();
      int var14 = var4.func_78256_a(var3) / 2;
      Gui.func_73734_a(-var14 - 3, -2, var14 + 3, var4.field_78288_b, -1609560048);
      GlStateManager.func_179147_l();
      GlStateManager.func_179098_w();
      var4.func_78276_b(var3, -var14, 0, -1);
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179126_j();
      GlStateManager.func_179084_k();
      GlStateManager.func_179121_F();
   }

   private static int colour(Property var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0.getString(), 255);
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
