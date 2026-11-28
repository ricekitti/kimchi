package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudMovable;
import com.snowy.module.Mod;
import com.snowy.util.FallDamage;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.BlockPos.MutableBlockPos;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_1s extends Mod implements HudMovable {
   private static final float MIN_FALL = 2.5F;
   private static final float RED_FALL = 20.0F;
   private static final String HEARTS = S.d("ZIwxY8Qj9DskabXJDA1+kalHF3TXmw==", 419391779);
   private static final String HP = S.d("oBfb+XpNhGRDZeY8DEM=", -1872802208);
   private final Property damage;
   private final Property distance;
   private final Property units;
   private final Property threshold;
   private final Property onlySneaking;
   private final Property hideFlying;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private String damageText;
   private int damageColour = -1;
   private String distanceText;
   private int distanceColour = -1;
   private boolean visible;
   private float fade;
   private long lastFrame;

   public Recovered_1s(Configuration var1) {
      super(
         var1,
         S.d("tDpXq42Hw401wbV9PPQYdeX7", 317027899),
         S.d("N/jHThlkxQoaPBry", -799429592),
         S.d("JB1SxR1XR3XvS+99ZA+GPpEV8330K/HqA2TdB2IfjwR+DzFIuphyajN54+C65BGxpWIXttcADaeEtGFu0rH/szkdT+M=", 1743714886)
      );

      for (String var5 : new String[]{
         S.d("SujkPBGopOM/rUls", -560090341),
         S.d("5kQNeQaqJKXB0Urqww5JXQ==", 1357851404),
         S.d("guDY7+YC/O/xcQ==", 1777840446),
         S.d("RNoan3RarNf5x6tKa30lnp8NEQt6TyvU", -1127932699)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      this.damage = this.bool(
         S.d("QdacbA/abDw=", -1439378978),
         S.d("lAY3XsRXoDDyYxkKggFKGPPbot/h5w==", 847020250),
         true,
         S.d("FTEWDGmABhUzu1tQpKEHtyTDqU7szavQXjUkvQudkGBA+JtsE1/OgS/B1bUc4DPFue9s1rE3ZUSAUNnWSksBQAUsF9XMboZr4DKVRTayRDDrlTxkm/I4AA==", -1913451806)
      );
      this.units = this.mode(
         S.d("8yF9i1d4Hm0=", 692962902),
         S.d("FeTsCiu1hUtjUNHvhEKMp2NC", 230748538),
         S.d("NsQNNEWTeqaFIcuNfciU/bO7SwCjeQ==", -677858407),
         new String[]{S.d("p6bZOZxxB5CrsENAE1L1hlScg/ianA==", -35211170), S.d("VcDHESZ8S4Cv8i7j3ow=", 1990037667)},
         S.d(
            "+H28yeAV0ldnLdSHoKodmk+AUkUZqrhpWeSY8YtXIaBcg4wKeK9uE0EJqA/ljbefeQn6/uC9DxDVFfFBadZx/p3jWkgXgGVvkrITkgn82mBgTSVnD2pQzn/HYvnBwH4ypfZUG5F4/9jnPlRxJksH8+q167QqrRAcjvADLhBAu/vI3ZzbpXAeEvw8tW8StvSYZtWr6bCR1/gOi/bJ8VV8ww==",
            -888074707
         )
      );
      this.distance = this.bool(
         S.d("imGrTipjgY4=", 947440753),
         S.d("E/E/+UoE+JA5L7BmIUPOhV8t8AXly5geTYg=", -817755722),
         false,
         S.d("KTQWOPrCb+/GXjIcvPKJzFhqswv5ozLp/guo2/SMKXpXlfJogPmXv6OCO4YiTWxMRIAtSLQu", 1770670787)
      );
      this.threshold = this.num(
         S.d("gd5mEKlufKynUhda8MBNzdw5gR4=", 300464932),
         S.d("pJeF+StdwCobOT82SJkbzbXMrZnl1qxU4KRLT1fgWO0=", 2046417090),
         0,
         0,
         100,
         S.d("oY8=", -98327451),
         S.d("z9Ay118bR1JAVEWGyVWMYVRPfzzrvcoxPevPkQpjnd/dXPmzn+1BMpNi9EW9n890SZeOFHvUN36ph5qbMld9nTUaWRnDzSRnacUdoJOFkh6R2YOn8NHWlg==", -904548032)
      );
      this.onlySneaking = this.bool(
         S.d("7C5CgYPT9EcJE7auYpAOxn+kRJg=", -108783535),
         S.d("22HPk1sG2QoZu2TSgqH/HmPMQlxvMzkXEWSH3encmQEYlp/MkKc=", -1323496088),
         false,
         S.d("YXlDIDMVEw2GBCYEFLZBhJtbHF9act6GWOd8Byp6vgVA8DfDVXLEUK7w", -1751933108)
      );
      this.hideFlying = this.bool(
         S.d("oPfvZ406Y/zWzt1+vkf0fUQtr1o=", 1949863193),
         S.d("XZGWihr3EcsoCgIsiKg+XUnv/VkMtnm9Ew4LS1j3R6SH8L0fwk14FKmds95c+Mum", 1459933569),
         true,
         S.d("AbpHLqH8gC1sq9pVf2p3vcCX1EAsk0USYWb6/60HsnKax1XLHFvx2zVr6KE9JX0c", -1693689281)
      );
      this.scale = var1.get(this.cat, S.d("UNH26E9DBotNIDTjSI1YJL9M", -844174873), 100, S.d("NDc6fr4Sl+gVlD2MimfKWpOOpPrwZti++Zk=", 554065129), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("Fb9GlllLsDsg/lAKoUAP27uUZ7RBXFjUbnC1AQ==", -1865975123),
         0.5,
         S.d("tgQBxcDWr0RIlxIZir72OLjOpyhxAZTIin1fVdJauAP8BnKbf+lMEwNnU1oBicLj7/vg3h2nOWSZywOHlv3nF1o7mel9VDEcCgfX1A==", 1054224873),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("yo08HjW281hzQpiW8SyEgeCN3rvfqu92d3O9lg==", -2100989247),
         0.56,
         S.d("lYmUyW+SxpxdHV6kXMKdVEFQuIl9YUZP3HAqUX8PH7YKhnEQHIibAE4q/GPuDotqySY2z0PN2WfQgNe8MBF5gDP9nnEocEi0", -872420280),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.getMinecraft();
         EntityPlayerSP var3 = var2.thePlayer;
         if (this.on()
            && var3 != null
            && var2.theWorld != null
            && var2.currentScreen == null
            && !var3.capabilities.isCreativeMode
            && (!this.hideFlying.getBoolean() || !var3.capabilities.allowFlying)
            && (!this.onlySneaking.getBoolean() || var3.isSneaking())
            && (this.damage.getBoolean() || this.distance.getBoolean())) {
            float var4 = var3.onGround ? lookDownFall(var2, var3) : fallAhead(var2, var3);
            if (var4 <= 2.5F) {
               this.visible = false;
            } else {
               String var5 = null;
               if (this.damage.getBoolean()) {
                  float[] var6 = FallDamage.of(var3, var4);
                  float var7 = var3.getHealth();
                  if (var6[0] > 0.0F && var7 > 0.0F && var6[0] * 100.0F / var7 > this.threshold.getInt(0)) {
                     var5 = oneDecimal(S.d("rOuhLl1b2kBC7aRw3TcgU2uNe6v+aQ==", 1052892559).equals(this.units.getString()) ? var6[0] / 2.0F : var6[0]);
                     this.damageColour = damageColour(var6[0], var6[1], var7 + var3.getAbsorptionAmount());
                  }
               }

               String var8 = this.distance.getBoolean() ? oneDecimal(var4) + S.d("U34=", -877164082) : null;
               if (var5 == null && var8 == null) {
                  this.visible = false;
               } else {
                  this.damageText = var5;
                  this.distanceText = var8;
                  this.distanceColour = distanceColour(var4);
                  this.visible = true;
               }
            }
         } else {
            this.visible = false;
         }
      }
   }

   private static float fallAhead(Minecraft var0, EntityPlayerSP var1) {
      double var2 = groundBelow(var0, var1.posX, var1.posZ, var1.posY);
      return var2 < 0.0 ? 0.0F : (float)(var1.fallDistance + Math.max(0.0, var1.posY - var2) + riseLeft(var1.motionY));
   }

   private static double riseLeft(double var0) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < 200 && var0 > 0.0; var4++) {
         var2 += var0;
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var2;
   }

   private static float lookDownFall(Minecraft var0, EntityPlayerSP var1) {
      if (var1.rotationPitch <= 0.0F) {
         return 0.0F;
      }

      Vec3 var2 = var1.getLook(1.0F);
      Vec3 var3 = var1.getPositionEyes(1.0F);
      MovingObjectPosition var4 = null;

      for (double var5 = 256.0; var5 > 0.0 && var4 == null; var5 -= 96.0) {
         double var7 = Math.min(var5, 96.0);
         Vec3 var9 = var3.addVector(var2.xCoord * var7, var2.yCoord * var7, var2.zCoord * var7);
         var4 = var0.theWorld.rayTraceBlocks(var3, var9, false, true, false);
         var3 = var9;
      }

      if (var4 != null && var4.typeOfHit == MovingObjectType.BLOCK && var4.getBlockPos() != null) {
         BlockPos var10 = var4.getBlockPos();
         double var6 = groundBelow(var0, var10.getX() + 0.5, var10.getZ() + 0.5, var1.posY);
         return var6 < 0.0 ? 0.0F : (float)Math.max(0.0, var1.posY - var6);
      } else {
         return 0.0F;
      }
   }

   private static double groundBelow(Minecraft var0, double var1, double var3, double var5) {
      int var7 = MathHelper.floor_double(var1);
      int var8 = MathHelper.floor_double(var3);
      MutableBlockPos var9 = new MutableBlockPos();

      for (int var10 = MathHelper.floor_double(var5); var10 >= 0; var10--) {
         var9.set(var7, var10, var8);
         Block var11 = var0.theWorld.getBlockState(var9).getBlock();
         Material var12 = var11.getMaterial();
         if (var12 == Material.water) {
            return -1.0;
         }

         if (!var11.isReplaceable(var0.theWorld, var9) && var12 != Material.lava) {
            return var10 + 1.0;
         }
      }

      return -1.0;
   }

   private static int damageColour(float var0, float var1, float var2) {
      float var3 = var0 / var2;
      return var1 >= var2 ? -5636096 : (var3 >= 0.7F ? -43691 : (var3 >= 0.5F ? -22016 : (var3 >= 0.3F ? -171 : -11141291)));
   }

   private static String oneDecimal(float var0) {
      float var1 = Math.round(var0 * 10.0F) / 10.0F;
      return var1 == (int)var1 ? String.valueOf((int)var1) : String.valueOf(var1);
   }

   private static int distanceColour(float var0) {
      float var1 = MathHelper.clamp_float((var0 - 2.5F) / 17.5F, 0.0F, 1.0F);
      return -65536 | Math.round(255.0F * (1.0F - var1)) << 8;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      long var3 = System.currentTimeMillis();
      float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
      this.lastFrame = var3;
      this.fade = Math.max(0.0F, Math.min(1.0F, this.fade + (this.visible && this.on() ? var5 : -var5) * 6.0F));
      if (!(this.fade <= 0.0F) && var2.thePlayer != null && var2.currentScreen == null && !var2.gameSettings.hideGUI) {
         FontRenderer var6 = font();
         int[] var7 = this.previewSize(var6);
         float var8 = this.hudScale();
         int[] var9 = this.placeBox(var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var7[0] * var8), Math.round(var7[1] * var8));
         GlStateManager.pushMatrix();
         GlStateManager.translate(var9[0], var9[1], 0.0F);
         GlStateManager.scale(var8, var8, 1.0F);
         draw(var6, 0, 0, var7[0], this.damageText, this.damageColour, this.distanceText, this.distanceColour, this.fade);
         GlStateManager.popMatrix();
      }
   }

   private static void draw(FontRenderer var0, int var1, int var2, int var3, String var4, int var5, String var6, int var7, float var8) {
      int var9 = Math.max(4, Math.round(var8 * 255.0F)) << 24;
      float var10 = var2;
      if (var4 != null) {
         float var11 = 9.0F;
         float var12 = var1 + (var3 - var11 - var0.getStringWidth(var4)) / 2.0F;
         Draw.icon(S.d("pARS97+u5Sr/Hqe+I1clG3EG", -91242198), var12, var10 + (var0.FONT_HEIGHT - 7) / 2.0F - 0.5F, 7.0F, var9 | var5 & 16777215);
         var0.drawStringWithShadow(var4, var12 + var11, var10, var9 | var5 & 16777215);
         var10 += var0.FONT_HEIGHT + 2;
      }

      if (var6 != null) {
         var0.drawStringWithShadow(var6, var1 + (var3 - var0.getStringWidth(var6)) / 2.0F, var10, var9 | var7 & 16777215);
      }
   }

   private static FontRenderer font() {
      return Minecraft.getMinecraft().fontRendererObj;
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.56);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      return new int[]{44, var1.FONT_HEIGHT * 2 + 2};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      draw(
         font(),
         var2,
         var3,
         44,
         S.d("dwULpuXeGbHFiG8U76KjbYm1m1r6Fg==", -1796375184).equals(this.units.getString()) ? S.d("a94W3wFP", -251655048) : S.d("ik0=", -1363716508),
         -171,
         this.distance.getBoolean() ? S.d("JkygE1G9", 1102575142) : null,
         distanceColour(10.0F),
         1.0F
      );
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }
}
