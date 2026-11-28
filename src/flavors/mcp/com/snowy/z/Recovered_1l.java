package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.Theme;
import com.snowy.util.WorldDraw;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed.EnumPartType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;

public final class Recovered_1l {
   public static final String CAT = S.d("X/tdBZ+47QdD3GKOuorrV4md", -973890289);
   private static final EnumFacing[] SIDES = new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST};
   private static final long SCAN_INTERVAL = 350L;
   private static final long BUILD_INTERVAL = 50L;
   private static final int MAX_LAYERS = 6;
   private static Recovered_1l instance;
   private final Property enabled;
   private final Property gaps;
   private final Property bedOutline;
   private final Property bedFill;
   private final Property fillOpacity;
   private final Property obsidian;
   private final Property panel;
   private final Property allLayers;
   private final Property showCount;
   private final Property panelScale;
   private final Property panelOffset;
   private final Property panelBackground;
   private final Property onlyTools;
   private final Property themeColour;
   private final Property gapColour;
   private final Property bedColour;
   private final Property obsidianColour;
   private volatile List<BlockPos> bedHeads = new ArrayList<>();
   private volatile List<Recovered_1l.Bed> beds = new ArrayList<>();
   private long lastScan;
   private long lastBuild;
   private final FloatBuffer modelview = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer projection = BufferUtils.createFloatBuffer(16);
   private final IntBuffer viewport = BufferUtils.createIntBuffer(16);
   private final FloatBuffer screen = BufferUtils.createFloatBuffer(4);
   private final float[] mv = new float[16];
   private List<Recovered_1l.Panel> panels = new ArrayList<>();
   private Object pass;
   private final Set<IBlockState> iconFine = new HashSet<>();
   private final Set<IBlockState> iconBroken = new HashSet<>();

   public Recovered_1l(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("3MujY1JuZrD6oxqoBDNAAMb3", 1575893145),
         S.d("Y+vuQRbtnBOmlWlCEiA=", 395388700),
         false,
         S.d("EMWF9s+rgxkY1KSrkHeQe+7RuwPkJ9+dAFLeT8sb7bmqR0obIVgy7qW1LtddijPiaegUVmnW8LD1gYMQUNYg/KH54uFiMJi5NF4NL4pw0vkjv+CXa54Wuum3nB8=", -2134124498)
      );
      this.gaps = var1.get(
         S.d("BQ8cUxQ06P3/FmxX9/cJi4LS", 1960361373),
         S.d("8kArGF2sAVg=", -1140361053),
         true,
         S.d("zHS3G040TXCXQuwzTPN7YRWMnxSepu5t/KVSSTKsWb1bnmtt80ZFY5yuqEPmDdiYyB7Ki3DFJreQyJR+If9wcba+tmBnUNBvD+owSwLgK9U=", 320729564)
      );
      this.bedOutline = var1.get(
         S.d("kkir9hA3bP2CExgG5FjbfAXq", 1104268644),
         S.d("VhqoQ6Ha8k7UuuwZtTTnIckNbotQYQ==", 381752798),
         false,
         S.d("wIwkIoYA2i+Veaj4KGLZDu9jbvBIV1nbyQ7xMAbv3J8f3SlX1ljEQf981K7/k7jT5ofawh6AsSE=", 2006422499)
      );
      this.bedFill = var1.get(
         S.d("oOTAHk6kLKvHH4bsLoDINETR", -567391477),
         S.d("JyOJ65o4T6Nvl132fhqHAA==", -167024792),
         false,
         S.d("JSZf1qpG8dN6oLcPSopM2vqbaxAzxpYDcWZzUQZY3osXH3yvWDfnvR58lu8DhcMr7CI=", -1935217037)
      );
      this.fillOpacity = var1.get(
         S.d("ylM/0qwzzyez3epi9MGx6kKy", -250632030),
         S.d("ek6T8xD2JHcazhkBwt7RH1tsfMhazxwF", -1400502347),
         20,
         S.d("wElyoZi/3rHk+inN09QHCe5slaTJTaAAISQt9hd6XfRiaw==", -1162978122),
         0,
         100
      );
      this.obsidian = var1.get(
         S.d("c+6CWw6Kzz5lXJ6UsdnNk7FY", -51209988),
         S.d("a6ux14ADkXs/QHuUOJfw35o24bBWuphEvkCFI5ko", 685110170),
         false,
         S.d("mfqH8Fgk5rZ3ylNaUv1hsTdk7li+ppdix3nJYqCwuiPDID2R7fNXniaLQZcrK55RYPrpHvaKT5Q214Ul", 693003748)
      );
      this.panel = var1.get(
         S.d("rqgCbMrnWexWT7oxfdbm79Zi", 71461883),
         S.d("LuZ2UbgPAUZH135wQzOC5hUrAv5ugl8KlXM=", 1433825355),
         false,
         S.d("z6IMbROC9VIRATRTCv8hiy820W8rwGw9FPRQsTZrxz1uA2aZiLOd9TqZ7P9jQaOuf9pyWREkn+fXUhMmukcZVMLetQtR3ofj2Z/+MNZcdHpo3g==", -1163928831)
      );
      this.allLayers = var1.get(
         S.d("+l2oSF2ZLyZHnXv3iRakonqi", 33707351),
         S.d("cp9fFCN1hHBLkjLOjr4IXIfOVEE=", 746457267),
         false,
         S.d("7JMxOzwK89qC0qJ9rRyX4PY62u3t5n6pXoKYw+jz70Frko0EMtYMdg/vf4Q+I8BK0DBlgVLF3pfkjXtlfsQPP9Se0vsn97iywdoi5Ggo", 1420800567)
      );
      this.showCount = var1.get(
         S.d("6YR7QHsSON8Dj3MJob3gMksW", -1187830330),
         S.d("vkHhRtppv/kYVJJ25Um3sTQuvok=", -100001935),
         true,
         S.d("wet3lwWP22cw2dj23k6f+PKzrhUSGeuEYYDbeTD0wQSEra70Uy2K4w8If05QyCNEqVraVR/C1dCsZEnbnnwZ7Q==", -1439781357)
      );
      this.panelScale = var1.get(
         S.d("1AKKOz46+SbHknzSZ5TixIwN", 878355120),
         S.d("zTORw+ds86jmXGZVDeE78uk3D/FCJQ==", 359457562),
         1.0,
         S.d("jnW/HdfM8Q8C5dMxSGCAEUov2ZZw5g==", -497259916),
         0.5,
         2.0
      );
      this.panelOffset = var1.get(
         S.d("WN9Gd6tsftHCs0TEl6Byi/od", 966327338),
         S.d("H/ldO9NgpZzHrsONVVxqvEoY2JYKXzKE", 1237142548),
         0,
         S.d("pmpsYJ/7nET4Vlu+2TCB2uvysIHJCN/ADpxk3Atl7jBgFcjTWSD2TJtq6VMkbghexAnpHuEC", 743491121),
         -30,
         120
      );
      this.panelBackground = var1.get(
         S.d("SkfvJLeCq6XwKm4KeKwbA3A5", 1932178414),
         S.d("F3FuItftBiblfZkD1JyWZEpapkGuyG21aE7nHEs42yY=", -203750590),
         true,
         S.d("1kpBecrWgST8i9TGPTt9Vbu+aGdSQkxXDY5OJi8UAb8CBk5GcAeYwz8K7fYA18ZTayekQ3rv8AN6t4PdQn0D9Lu6prZAaQ==", -2106756928)
      );
      this.onlyTools = var1.get(
         S.d("X3mAxcdY0WH4S564L/AJJRmG", -892601783),
         S.d("Y89ylbGNKNPwywXXb/T0AAy9YiEUqi7WB2OB4lysswY=", -603922829),
         false,
         S.d(
            "nJ/FIO/aGEfn0wlEkdC9Dp2U89tQiTrfbT6lkhQGdrTmdBpV71iHyvuiCGwmSS0dNXNrwD3raUU3UzNY5MjeDMcEpXM1RLgnwcRXw1MzWXjUJo/ABZTBGuVp50QVIStYRPqh4rxe0jfLI8Q4+YPRyGsJ9a4lFnNN/U+XiJ2lnTv9l3rA7x3V+g==",
            -945987188
         )
      );
      this.themeColour = var1.get(
         S.d("5e3EYlYtEaNsihu25CoBUYLX", 1938522600),
         S.d("lWN0ZM+IIVwUFm5jmqDrDTuXqBfWYKWD", 117617387),
         true,
         S.d("le0DOR3Pz8bJI3XhSt2R++64k/+TXaT2g1tM6Irjurr3T/NeiyU8LTJOz8d/b4VVI2124HYI6ix7sz7Og0ZlFUSrE2z6AqYhimdQrLdCSGoFUQ==", -266805621)
      );
      this.gapColour = var1.get(
         S.d("b1swDV5Xhkel7O2B4M0VusKQ", -1962535173),
         S.d("kcDPzQDdWORXMnMNA66RYquDwyA=", 917876651),
         S.d("Hk7EZqp1QAwqksV4Eek=", -558891920),
         S.d("/Z0G92GBNjB0Si3jmk3WqqiD75JvMQ==", 1546457838)
      );
      this.bedColour = var1.get(
         S.d("VPu5ZfCDzqQX9L+bT+hVA2Fo", -1331022993),
         S.d("YlskPNyyoUnQiSOLadkQkfdkFNg=", 1486055009),
         S.d("opB6v2UUy5M0oA1DuLA=", 2090045638),
         S.d("VnBrAJZFpEYocZizoZAwX3/f5dl+3+fy4s4i2YjQ", 1307630)
      );
      this.obsidianColour = var1.get(
         S.d("WB1a6xW78idYdQkn7EuwNXk6", -1519795434),
         S.d("6/bfezJlvTLQtn784Lh73PUYP4qTNzuPy769/xUa", 168480055),
         S.d("Z1MQ9hGLeeBAIdoy1ls=", 1147253875),
         S.d("fH5MTk96mUH8zLQA/UGvvk8ekM7DBUl+ik5RWJLBztG5rRwZuVDNnxspwvojlXSc", -1138571724)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property gapsProp() {
      return this.gaps;
   }

   public Property bedOutlineProp() {
      return this.bedOutline;
   }

   public Property bedFillProp() {
      return this.bedFill;
   }

   public Property fillOpacityProp() {
      return this.fillOpacity;
   }

   public Property obsidianProp() {
      return this.obsidian;
   }

   public Property panelProp() {
      return this.panel;
   }

   public Property allLayersProp() {
      return this.allLayers;
   }

   public Property showCountProp() {
      return this.showCount;
   }

   public Property panelScaleProp() {
      return this.panelScale;
   }

   public Property panelOffsetProp() {
      return this.panelOffset;
   }

   public Property panelBackgroundProp() {
      return this.panelBackground;
   }

   public Property onlyToolsProp() {
      return this.onlyTools;
   }

   public static Recovered_1l get() {
      return instance;
   }

   private boolean panelShown() {
      if (!this.panel.getBoolean()) {
         return false;
      } else if (!this.onlyTools.getBoolean()) {
         return true;
      } else {
         EntityPlayerSP var1 = Minecraft.getMinecraft().thePlayer;
         if (var1 != null && var1.getHeldItem() != null) {
            Item var2 = var1.getHeldItem().getItem();
            return var2 instanceof ItemPickaxe || var2 instanceof ItemAxe || var2 instanceof ItemShears;
         } else {
            return false;
         }
      }
   }

   public Property themeColourProp() {
      return this.themeColour;
   }

   public Property gapColourProp() {
      return this.gapColour;
   }

   public Property bedColourProp() {
      return this.bedColour;
   }

   public Property obsidianColourProp() {
      return this.obsidianColour;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.pass = var1;
      this.panels = new ArrayList<>();
      if (this.enabled.getBoolean()) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.theWorld != null && var2.thePlayer != null) {
            long var3 = System.currentTimeMillis();
            if (var3 - this.lastScan >= 350L) {
               this.lastScan = var3;
               this.bedHeads = this.scanHeads(var2);
            }

            if (var3 - this.lastBuild >= 50L) {
               this.lastBuild = var3;
               boolean var5 = this.allLayers.getBoolean();
               ArrayList var6 = new ArrayList();

               for (BlockPos var8 : this.bedHeads) {
                  Recovered_1l.Bed var9 = this.buildBed(var2, var8, var5);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               this.beds = var6;
            }

            List var12 = this.beds;
            if (!var12.isEmpty()) {
               double var13 = var2.getRenderManager().viewerPosX;
               double var14 = var2.getRenderManager().viewerPosY;
               double var10 = var2.getRenderManager().viewerPosZ;
               if (this.gaps.getBoolean() || this.bedOutline.getBoolean() || this.bedFill.getBoolean() || this.obsidian.getBoolean()) {
                  this.drawOutlines(
                     var2,
                     var12,
                     var13,
                     var14,
                     var10,
                     this.gaps.getBoolean(),
                     this.bedOutline.getBoolean(),
                     this.bedFill.getBoolean(),
                     this.obsidian.getBoolean()
                  );
               }

               if (this.panelShown()) {
                  this.project(var2, var12, var13, var14, var10);
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderWorldOverlayEvent var1) {
      if (this.enabled.getBoolean() && this.panelShown()) {
         List var2 = this.panels;
         if (!var2.isEmpty()) {
            Minecraft var3 = Minecraft.getMinecraft();

            for (Recovered_1l.Panel var5 : var2) {
               this.drawPanel(var3, var5);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private void drawOutlines(
      Minecraft var1, List<Recovered_1l.Bed> var2, double var3, double var5, double var7, boolean var9, boolean var10, boolean var11, boolean var12
   ) {
      GlStateManager.pushMatrix();
      GlStateManager.disableTexture2D();
      GlStateManager.disableLighting();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.disableCull();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glShadeModel(7425);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      int[] var13 = Theme.stops();
      int var14 = var13.length > 0 ? var13[0] | 0xFF000000 : -36904;
      int var15 = var13.length > 0 ? var13[var13.length - 1] | 0xFF000000 : -9447169;
      boolean var16 = this.themeColour.getBoolean();
      int var17 = colour(this.bedColour.getString(), -11688193);
      int var18 = var16 ? var14 : lighten(var17, 0.4F);
      int var19 = var16 ? var15 : var17;
      int var20 = colour(this.gapColour.getString(), -9958);
      int var21 = colour(this.obsidianColour.getString(), -6606593);
      int var22 = MathHelper.clamp_int(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);

      for (Recovered_1l.Bed var24 : var2) {
         if (var10 || var11) {
            int var25 = Math.min(var24.head.getX(), var24.foot.getX());
            int var26 = Math.min(var24.head.getZ(), var24.foot.getZ());
            int var27 = Math.max(var24.head.getX(), var24.foot.getX());
            int var28 = Math.max(var24.head.getZ(), var24.foot.getZ());
            AxisAlignedBB var29 = new AxisAlignedBB(
               var25 - var3, var24.head.getY() - var5, var26 - var7, var27 + 1 - var3, var24.head.getY() + 0.5625 - var5, var28 + 1 - var7
            );
            if (var11) {
               gradientFill(var29, withAlpha(var18, var22), withAlpha(var19, Math.round(var22 * 0.55F)));
            }

            if (var10) {
               float var30 = widthScale(var29);
               outlineBox(var29, withAlpha(var18, 66), withAlpha(var19, 66), 5.0F * var30);
               outlineBox(var29, withAlpha(var18, 242), withAlpha(var19, 242), 1.6F * var30);
            }
         }

         if (var12) {
            for (BlockPos var33 : var24.obsidian) {
               glowBox(cube(var33, var3, var5, var7), var21);
            }
         }

         if (var9) {
            for (BlockPos var34 : var24.openGaps) {
               glowBox(cube(var34, var3, var5, var7), var20);
            }
         }
      }

      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GlStateManager.enableCull();
      GL11.glLineWidth(1.0F);
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.disableBlend();
      GlStateManager.enableTexture2D();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.popMatrix();
   }

   private static AxisAlignedBB cube(BlockPos var0, double var1, double var3, double var5) {
      return new AxisAlignedBB(
         var0.getX() - var1, var0.getY() - var3, var0.getZ() - var5, var0.getX() + 1 - var1, var0.getY() + 1 - var3, var0.getZ() + 1 - var5
      );
   }

   private static void glowBox(AxisAlignedBB var0, int var1) {
      int var2 = lighten(var1, 0.35F);
      float var3 = widthScale(var0);
      outlineBox(var0, withAlpha(var2, 58), withAlpha(var1, 58), 5.0F * var3);
      outlineBox(var0, withAlpha(var2, 242), withAlpha(var1, 242), 1.6F * var3);
   }

   private static float widthScale(AxisAlignedBB var0) {
      double var1 = (var0.minX + var0.maxX) / 2.0;
      double var3 = (var0.minY + var0.maxY) / 2.0;
      double var5 = (var0.minZ + var0.maxZ) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return MathHelper.clamp_float((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   private static void outlineBox(AxisAlignedBB var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      var5.begin(1, DefaultVertexFormats.POSITION_COLOR);
      edge(var5, var0.minX, var0.minY, var0.minZ, var0.maxX, var0.minY, var0.minZ, var2, var2);
      edge(var5, var0.maxX, var0.minY, var0.minZ, var0.maxX, var0.minY, var0.maxZ, var2, var2);
      edge(var5, var0.maxX, var0.minY, var0.maxZ, var0.minX, var0.minY, var0.maxZ, var2, var2);
      edge(var5, var0.minX, var0.minY, var0.maxZ, var0.minX, var0.minY, var0.minZ, var2, var2);
      edge(var5, var0.minX, var0.maxY, var0.minZ, var0.maxX, var0.maxY, var0.minZ, var1, var1);
      edge(var5, var0.maxX, var0.maxY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ, var1, var1);
      edge(var5, var0.maxX, var0.maxY, var0.maxZ, var0.minX, var0.maxY, var0.maxZ, var1, var1);
      edge(var5, var0.minX, var0.maxY, var0.maxZ, var0.minX, var0.maxY, var0.minZ, var1, var1);
      edge(var5, var0.minX, var0.minY, var0.minZ, var0.minX, var0.maxY, var0.minZ, var2, var1);
      edge(var5, var0.maxX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.minZ, var2, var1);
      edge(var5, var0.maxX, var0.minY, var0.maxZ, var0.maxX, var0.maxY, var0.maxZ, var2, var1);
      edge(var5, var0.minX, var0.minY, var0.maxZ, var0.minX, var0.maxY, var0.maxZ, var2, var1);
      var4.draw();
   }

   private static void gradientFill(AxisAlignedBB var0, int var1, int var2) {
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      var4.begin(7, DefaultVertexFormats.POSITION_COLOR);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.minY, var0.minZ, var2);
      col(var4, var0.minX, var0.minY, var0.maxZ, var2);
      col(var4, var0.minX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.minX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.minY, var0.minZ, var2);
      col(var4, var0.maxX, var0.maxY, var0.minZ, var1);
      col(var4, var0.maxX, var0.maxY, var0.maxZ, var1);
      col(var4, var0.maxX, var0.minY, var0.maxZ, var2);
      var3.draw();
   }

   private static void edge(WorldRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   private static void col(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.pos(var1, var3, var5).color(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).endVertex();
   }

   private static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | MathHelper.clamp_int(var1, 0, 255) << 24;
   }

   private static int lighten(int var0, float var1) {
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      var2 = Math.round(var2 + (255 - var2) * var1);
      var3 = Math.round(var3 + (255 - var3) * var1);
      var4 = Math.round(var4 + (255 - var4) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private void project(Minecraft var1, List<Recovered_1l.Bed> var2, double var3, double var5, double var7) {
      ((Buffer)this.modelview).clear();
      ((Buffer)this.projection).clear();
      ((Buffer)this.viewport).clear();
      WorldDraw.matricesInto(this.pass, this.modelview, this.projection, this.viewport);
      this.modelview.get(this.mv);
      ((Buffer)this.modelview).rewind();
      ScaledResolution var9 = new ScaledResolution(var1);
      int var10 = var9.getScaleFactor();
      int var11 = var9.getScaledHeight();
      ArrayList var12 = new ArrayList();

      for (Recovered_1l.Bed var14 : var2) {
         if (!var14.defence.isEmpty()) {
            float var15 = (float)((var14.head.getX() + var14.foot.getX()) / 2.0 + 0.5 - var3);
            float var16 = (float)(var14.head.getY() + 1.15 - var5);
            float var17 = (float)((var14.head.getZ() + var14.foot.getZ()) / 2.0 + 0.5 - var7);
            double var18 = this.mv[2] * var15 + this.mv[6] * var16 + this.mv[10] * var17 + this.mv[14];
            if (!(var18 >= -0.1)) {
               ((Buffer)this.screen).clear();
               if (Project.gluProject(var15, var16, var17, this.modelview, this.projection, this.viewport, this.screen)) {
                  double var20 = Math.sqrt((double)var15 * var15 + (double)var16 * var16 + (double)var17 * var17);
                  float var22 = MathHelper.clamp_float((float)(8.0 / Math.max(var20, 0.001)), 0.45F, 1.0F);
                  var12.add(new Recovered_1l.Panel(this.screen.get(0) / var10, var11 - this.screen.get(1) / var10, var22, var14));
               }
            }
         }
      }

      this.panels = var12;
   }

   private float[] drawPanel(Minecraft var1, Recovered_1l.Panel var2) {
      int var3 = var2.bed.defence.size();
      byte var4 = 18;
      byte var5 = 4;
      int var6 = var3 * var4 + var5 * 2;
      int var7 = var4 + var5 * 2;
      float var8 = var2.scale * (float)this.panelScale.getDouble(1.0);
      int var9 = -var6 / 2;
      int var10 = -var7 - 6 - this.panelOffset.getInt(0);
      GlStateManager.pushMatrix();

      try {
         GlStateManager.translate(var2.x, var2.y, 0.0F);
         GlStateManager.scale(var8, var8, 1.0F);
         if (this.panelBackground.getBoolean()) {
            int[] var11 = Theme.stops();
            Draw.glow(var9, var10, var6, var7, 5.0F, 8.0F, 1879048192, null);
            Draw.round(var9, var10, var6, var7, 5.0F, Theme.window() & 16777215 | -436207616);
            Draw.roundGradient(var9, var10, var6, var7, 5.0F, var11, 24);
            Draw.roundVertical(var9, var10, var6, var7, 5.0F, 318767103, 16777215);
            Draw.roundOutline(var9, var10, var6, var7, 5.0F, 1.0F, 1023410175, var11);
         }

         RenderItem var22 = var1.getRenderItem();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.enableDepth();
         RenderHelper.enableGUIStandardItemLighting();
         int var12 = var9 + var5;
         int var13 = var10 + var5;
         ArrayList var14 = new ArrayList();

         for (Entry var16 : var2.bed.defence.entrySet()) {
            this.drawIcon(var22, (IBlockState)var16.getKey(), var12, var13);
            var14.add(new int[]{var12, var13, (Integer)var16.getValue()});
            var12 += var4;
         }

         RenderHelper.disableStandardItemLighting();
         GlStateManager.disableDepth();
         if (this.showCount.getBoolean()) {
            FontRenderer var23 = var1.fontRendererObj;

            for (int[] var17 : var14) {
               String var18 = Integer.toString(var17[2]);
               var23.drawStringWithShadow(var18, var17[0] + 16 - var23.getStringWidth(var18), var17[1] + 9, -1);
            }
         }
      } finally {
         GlStateManager.popMatrix();
      }

      return new float[]{var2.x + var9 * var8, var2.y + var10 * var8, var2.x + (var9 + var6) * var8, var2.y + (var10 + var7) * var8};
   }

   private void drawIcon(RenderItem var1, IBlockState var2, int var3, int var4) {
      if (!this.iconBroken.contains(var2)) {
         ItemStack var5 = stackFor(var2);
         if (var5 == null || var5.getItem() == null) {
            this.iconBroken.add(var2);
         } else if (this.iconFine.contains(var2)) {
            var1.renderItemIntoGUI(var5, var3, var4);
         } else {
            int var6 = GL11.glGetInteger(2979);

            try {
               var1.renderItemIntoGUI(var5, var3, var4);
               this.iconFine.add(var2);
            } catch (Throwable var9) {
               this.iconBroken.add(var2);

               for (int var8 = GL11.glGetInteger(2979); var8 > var6; var8--) {
                  GlStateManager.popMatrix();
               }
            }
         }
      }
   }

   public float[] drawPreviewPanel(Minecraft var1, float var2, float var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(Blocks.wool.getDefaultState(), 14);
      var4.put(Blocks.end_stone.getDefaultState(), 5);
      var4.put(Blocks.obsidian.getDefaultState(), 2);
      Recovered_1l.Bed var5 = new Recovered_1l.Bed(BlockPos.ORIGIN, BlockPos.ORIGIN, Collections.emptyList(), Collections.emptyList(), var4);
      return this.drawPanel(var1, new Recovered_1l.Panel(var2, var3, 1.0F, var5));
   }

   public void drawSampleBox() {
      if (this.bedFill.getBoolean() || this.bedOutline.getBoolean()) {
         GlStateManager.disableTexture2D();
         GlStateManager.disableLighting();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.disableCull();
         GL11.glShadeModel(7425);
         GL11.glEnable(2848);
         int[] var1 = Theme.stops();
         boolean var2 = this.themeColour.getBoolean();
         int var3 = colour(this.bedColour.getString(), -11688193);
         int var4 = var2 ? (var1.length > 0 ? var1[0] | 0xFF000000 : -36904) : lighten(var3, 0.4F);
         int var5 = var2 ? (var1.length > 0 ? var1[var1.length - 1] | 0xFF000000 : -9447169) : var3;
         int var6 = MathHelper.clamp_int(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);
         AxisAlignedBB var7 = new AxisAlignedBB(0.0, 0.0, 0.0, 2.0, 0.5625, 1.0);
         if (this.bedFill.getBoolean()) {
            gradientFill(var7, withAlpha(var4, var6), withAlpha(var5, Math.round(var6 * 0.55F)));
         }

         if (this.bedOutline.getBoolean()) {
            outlineBox(var7, withAlpha(var4, 66), withAlpha(var5, 66), 5.0F);
            outlineBox(var7, withAlpha(var4, 242), withAlpha(var5, 242), 1.6F);
         }

         GL11.glDisable(2848);
         GL11.glShadeModel(7424);
         GL11.glLineWidth(1.0F);
         GlStateManager.enableCull();
         GlStateManager.depthMask(true);
         GlStateManager.enableDepth();
         GlStateManager.enableTexture2D();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static IBlockState asItem(IBlockState var0) {
      Block var1 = var0.getBlock();

      try {
         return var1.getStateFromMeta(var1.damageDropped(var0));
      } catch (Exception var3) {
         return var0;
      }
   }

   private static ItemStack stackFor(IBlockState var0) {
      Block var1 = var0.getBlock();

      try {
         return new ItemStack(var1, 1, var1.damageDropped(var0));
      } catch (Exception var3) {
         return new ItemStack(var1);
      }
   }

   private static int colour(String var0, int var1) {
      Integer var2 = Recovered_3j.parseColour(var0, 230);
      return var2 == null ? var1 : var2;
   }

   private List<BlockPos> scanHeads(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      EntityPlayerSP var3 = var1.thePlayer;
      int var4 = MathHelper.floor_double(var3.posX) >> 4;
      int var5 = MathHelper.floor_double(var3.posZ) >> 4;
      int var6 = var1.gameSettings.renderDistanceChunks;
      int var7 = Block.getIdFromBlock(Blocks.bed);

      for (int var8 = var4 - var6; var8 <= var4 + var6; var8++) {
         for (int var9 = var5 - var6; var9 <= var5 + var6; var9++) {
            Chunk var10 = var1.theWorld.getChunkFromChunkCoords(var8, var9);
            if (var10 != null && var10.isLoaded()) {
               int var11 = var8 << 4;
               int var12 = var9 << 4;

               for (ExtendedBlockStorage var16 : var10.getBlockStorageArray()) {
                  if (var16 != null && !var16.isEmpty()) {
                     int var17 = var16.getYLocation();
                     char[] var18 = var16.getData();

                     for (int var19 = 0; var19 < var18.length; var19++) {
                        char var20 = var18[var19];
                        if (var20 >> 4 == var7 && (var20 & '\b') != 0) {
                           var2.add(new BlockPos(var11 + (var19 & 15), var17 + (var19 >> 8), var12 + (var19 >> 4 & 15)));
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private Recovered_1l.Bed buildBed(Minecraft var1, BlockPos var2, boolean var3) {
      IBlockState var4 = var1.theWorld.getBlockState(var2);
      if (var4.getBlock() instanceof BlockBed && var4.getValue(BlockBed.PART) == EnumPartType.HEAD) {
         EnumFacing var5 = (EnumFacing)var4.getValue(BlockBed.FACING);
         BlockPos var6 = var2.offset(var5.getOpposite());
         return new Recovered_1l.Bed(var2, var6, openGaps(var1, var2, var6), obsidianIn(var1, var2, var6), defence(var1, var2, var6, var3));
      } else {
         return null;
      }
   }

   private static List<BlockPos> openGaps(Minecraft var0, BlockPos var1, BlockPos var2) {
      ArrayList var3 = new ArrayList();
      boolean var4 = false;

      for (BlockPos var6 : wall(var1, var2)) {
         if (covered(var0, var6)) {
            var4 = true;
         } else {
            var3.add(var6);
         }
      }

      return var4 ? var3 : new ArrayList<>();
   }

   private static List<BlockPos> obsidianIn(Minecraft var0, BlockPos var1, BlockPos var2) {
      ArrayList var3 = new ArrayList();

      for (BlockPos var5 : wall(var1, var2)) {
         if (var0.theWorld.getBlockState(var5).getBlock() == Blocks.obsidian) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static List<BlockPos> wall(BlockPos var0, BlockPos var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (BlockPos var6 : new BlockPos[]{var0, var1}) {
         for (EnumFacing var10 : SIDES) {
            BlockPos var11 = var6.offset(var10);
            if (!var11.equals(var0) && !var11.equals(var1)) {
               var2.add(var11);
            }
         }
      }

      return new ArrayList<>(var2);
   }

   private static Map<IBlockState, Integer> defence(Minecraft var0, BlockPos var1, BlockPos var2, boolean var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      final HashMap var5 = new HashMap();
      LinkedHashSet var6 = new LinkedHashSet();
      int var7 = var3 ? 6 : 1;

      for (BlockPos var11 : new BlockPos[]{var1, var2}) {
         for (EnumFacing var15 : SIDES) {
            BlockPos var16 = var11.offset(var15);

            for (int var17 = 0; var17 < var7 && !var16.equals(var1) && !var16.equals(var2); var17++) {
               IBlockState var18 = var0.theWorld.getBlockState(var16);
               if (!solid(var18)) {
                  break;
               }

               if (var6.add(var16)) {
                  IBlockState var19 = asItem(var18);
                  Integer var20 = (Integer)var4.get(var19);
                  var4.put(var19, var20 == null ? 1 : var20 + 1);
                  Integer var21 = (Integer)var5.get(var19);
                  if (var21 == null || var17 < var21) {
                     var5.put(var19, var17);
                  }
               }

               var16 = var16.offset(var15);
            }
         }
      }

      ArrayList var22 = new ArrayList(var4.entrySet());
      Collections.sort(var22, new Comparator<Entry<IBlockState, Integer>>() {
         public int compare(Entry<IBlockState, Integer> var1, Entry<IBlockState, Integer> var2x) {
            return Integer.compare((Integer)var5.get(var1.getKey()), (Integer)var5.get(var2x.getKey()));
         }
      });
      LinkedHashMap var23 = new LinkedHashMap();

      for (Entry var25 : var22) {
         var23.put(var25.getKey(), var25.getValue());
      }

      return var23;
   }

   private static boolean covered(Minecraft var0, BlockPos var1) {
      return solid(var0.theWorld.getBlockState(var1)) || var0.theWorld.getBlockState(var1).getBlock() instanceof BlockBed;
   }

   private static boolean solid(IBlockState var0) {
      Block var1 = var0.getBlock();
      return var1.getMaterial() != Material.air && var1.getMaterial().blocksMovement() && !(var1 instanceof BlockBed);
   }

   private static final class Bed {
      final BlockPos head;
      final BlockPos foot;
      final List<BlockPos> openGaps;
      final List<BlockPos> obsidian;
      final Map<IBlockState, Integer> defence;

      Bed(BlockPos var1, BlockPos var2, List<BlockPos> var3, List<BlockPos> var4, Map<IBlockState, Integer> var5) {
         this.head = var1;
         this.foot = var2;
         this.openGaps = var3;
         this.obsidian = var4;
         this.defence = var5;
      }
   }

   private static final class Panel {
      final float x;
      final float y;
      final float scale;
      final Recovered_1l.Bed bed;

      Panel(float var1, float var2, float var3, Recovered_1l.Bed var4) {
         this.x = var1;
         this.y = var2;
         this.scale = var3;
         this.bed = var4;
      }
   }
}
