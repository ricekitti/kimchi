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

public final class s {
   public static final String CAT = S.d("4rzD8/NwJnWXhoVVyNQS0yP6", 71350188);
   private static final EnumFacing[] SIDES = new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST};
   private static final long SCAN_INTERVAL = 350L;
   private static final long BUILD_INTERVAL = 50L;
   private static final int MAX_LAYERS = 6;
   private static s instance;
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
   private volatile List<s.Bed> beds = new ArrayList<>();
   private long lastScan;
   private long lastBuild;
   private final FloatBuffer modelview = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer projection = BufferUtils.createFloatBuffer(16);
   private final IntBuffer viewport = BufferUtils.createIntBuffer(16);
   private final FloatBuffer screen = BufferUtils.createFloatBuffer(4);
   private final float[] mv = new float[16];
   private List<s.Panel> panels = new ArrayList<>();
   private Object pass;
   private final Set<IBlockState> iconFine = new HashSet<>();
   private final Set<IBlockState> iconBroken = new HashSet<>();

   public s(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("T26UmKAag+aKvBCBT62793uc", -55426321),
         S.d("Awp+o+ZEH1HspxWwnoQ=", 1320451946),
         false,
         S.d("B+jo3ZIZD0mczl/cPK3XM4+AP7hoEnerWeNNjA+j6XPdn8/aMDP4/Ep6GyYeIRz1GSEW/kZSZhO9ImdlgYO7PMzXtJab4GdgSLP0jVOfBWaNpc9CjLksKx6QhQ4=", 695641646)
      );
      this.gaps = var1.get(
         S.d("A0Adp7Jla2X+fIW7ZIo43sZX", -1204901162),
         S.d("+SQXMnUfaKI=", -850771275),
         true,
         S.d("5YT3nL9o9XXgBGFQGF7l+pUpgA8CU42yehmlMMbrDelBXKp19whoCyQD1TWjCLNhLDDNTTUWA0mEQFusuJnk9/XVWi912fkHngHzP5oPVHM=", -1303541894)
      );
      this.bedOutline = var1.get(
         S.d("qcyzdeJM0QGZQHCO9czabcxX", -931867953),
         S.d("JZ7EECbLshCcQ3dTVBQHQUzHjrrh/Q==", -943566602),
         false,
         S.d("pWzOfSyWvdh70DxnEVZ//0o5E0ZuPJuPX67imAhroofBrgGwqlt3csmUGSTO3gfVcQWjHniMzHQ=", -1145868627)
      );
      this.bedFill = var1.get(
         S.d("ifuFmFwKElarQzRFT4J8y0w1", -1002458992),
         S.d("Vfuj/qix5P5OaCs0aH4czg==", 751374186),
         false,
         S.d("SbynB8120FCS8XIJ1EB9wnSlml6Wk1VRxOq8IMIJ/8QyUO6vLswb5RRh7OMRuLwIrwI=", -1829219216)
      );
      this.fillOpacity = var1.get(
         S.d("EwnPwJbupdSwalntzrNmD27C", 74358432),
         S.d("n5ktJpLGvTxA87/FWgBW/SrAXpaDp1ym", -619770667),
         20,
         S.d("oIH7R4yQVwCj1Mgk2VXbjojy+GqfdF+xuu5oV1MOszq7TQ==", 1221668310),
         0,
         100
      );
      this.obsidian = var1.get(
         S.d("WVDnVAGKtIz5mao89EXdpd2i", -1967964916),
         S.d("HVL77pAQYoG06Jn64Ma+qGU3fCVgJrJWoWDCV/Kj", -271788477),
         false,
         S.d("jhxnfOQ+9wqnNDJtD7caL68f8hcDYXPy/zFo2Ws8UzghCRGQ04nd4SG5z8QUDkVbM9sbAtsa+wIpaMEa", -661616139)
      );
      this.panel = var1.get(
         S.d("gwiimp5epOGcIFecssZR3VvU", 1392265403),
         S.d("YvHloofmfW0GgLYY/Y2LupIYo6Sv4vwZPMg=", -1154824626),
         false,
         S.d("zq/9wMrMqDMGEWRc8wLbMRRqyLyHXcxqmP/YXyF2e35oiJLDzW2JfJxhZyv5FAivmWm0wbRgFfZzeLaMz0xvug/5i0W7bkmYSPYjclcmrOtWNg==", 1690701516)
      );
      this.allLayers = var1.get(
         S.d("dJ4vHcIPaUdC5/rKQ7iqpbJy", -722944731),
         S.d("yLZDjLEKbIjaecuDnSSLu56htjI=", 188954949),
         false,
         S.d("Hlkkzfuoo6xNuv451gN5T051kQePQaUCDHkhikZ/hL9SVdEVnbB6V4hAPG/ZIvHTLsHOwFmgVk1ncmKSzr6CMLvfkcgPRCUaXil9R0qL", 870692124)
      );
      this.showCount = var1.get(
         S.d("DKrg1bcJjHC1huKsGjDudpbg", -814053945),
         S.d("I52xFjKwcmjGB0fDlGFq+mmTiyU=", -203625626),
         true,
         S.d("mzTGj3rDEmG6ap8Cicwq2F8ya+JKno1KHAwsjNqDnJAVpXN5QqJbISfSpyFrFNDVcsEc6GYQIcb8fmFFL5wCmg==", -221891565)
      );
      this.panelScale = var1.get(
         S.d("2Hsg3LHOn0/657QToAiTXJkG", -1714887772),
         S.d("7XoeTiM0Di6fNSQqWO+P2flQ+0fZYQ==", -2072402647),
         1.0,
         S.d("f2KhO+IXqnsMqcmpzBxJY6YOoEpQ1g==", -1460284918),
         0.5,
         2.0
      );
      this.panelOffset = var1.get(
         S.d("Fhn5X1d8gnW3WIbNWGvNkw1s", -529350283),
         S.d("YePdo0t+4hykOtrbF9yFILcyQG1RhVrW", 1991288700),
         0,
         S.d("5O96/PyuuWYmk7gD1Z1wA5JjnZc5IkPn40mSCveKLO/MkSn/bgo6Bp1QLgPl4+/0Vb53bOmt", -670639963),
         -30,
         120
      );
      this.panelBackground = var1.get(
         S.d("F+iEDWe9kwJGTqnPS0sPmrTd", -119016585),
         S.d("cVm5zqafVk1hSjVLJ9FushQ6tOf4Cx7BJh9ABAqzsiE=", 1276413143),
         true,
         S.d("RV6RZe5FaKfsCJWs96qo1ml2A1nnFHWqzhH//w+rXWD51wcza/yQt47mNQyqFqbhRCx8Dm1b6byl1lU5PXMeCOtdz5S6yA==", -1179126262)
      );
      this.onlyTools = var1.get(
         S.d("62tCccTWiLlktaGfzsvqDO0O", -347741122),
         S.d("dnkYP0p+iB33Tb70Sfbzgxu2BLYDKB5sK3sjNhdJlsA=", -743609302),
         false,
         S.d(
            "xfEoRI9TMhSwexURxMcv1PzxCbJ5JUQjeKBDd4s4kVtzddXDL0HBh6td3VVPQtUXLdwMUDQMkJ2vbI2vsMcYqSyQKgMYHDpR1isOovEaQBqRh1nHPdmqDojNRCkW3W8f8GMCx9qRdJg7Vz2HMUW4oUv9hawCigIrD72eRGMf5EJv6HR7qwUb2w==",
            -1201240201
         )
      );
      this.themeColour = var1.get(
         S.d("PKF4KhjDxjarLLIeZvHRwjk8", 1604512549),
         S.d("mgK52/MTOU93l+FZj2j7YejHA/ueJBky", 1841139741),
         true,
         S.d("6aYyYTewMMm3E6YYVmGwwyEp/4H+23OYIkycl41UOZMPqaXDpIZQnyVMWSk+O9wHeg82BAC8vnsX/BMG0oj+Um9qHZNBM/gkaMlSvguUEFTwww==", 519672831)
      );
      this.gapColour = var1.get(
         S.d("oPbwBHo8Aly2KvN3ecs832nA", -1411253666),
         S.d("zzR6Uwux4A2G3XgWbQJQb5wNhfk=", -1978100228),
         S.d("J+yXftm+dr3KkNdhTEA=", 154713508),
         S.d("4OHFgw4PRRVFLMxbas6UXTWdGkqt3A==", -1536233554)
      );
      this.bedColour = var1.get(
         S.d("Z4+EeL4lVMEP7hpBKx4SI2te", -1302158451),
         S.d("r97TA2qcwRrAlAEE5/bvP7QA3Cg=", -1330499530),
         S.d("RiAWSPPildG++pv1qAM=", -33867326),
         S.d("pKZkgEJN7/8QZqMQt+7nsLQZY1mw+1uwHvSTRnTu", -964413800)
      );
      this.obsidianColour = var1.get(
         S.d("tKVSXksF7pnX++XHgfjf0qSY", 1854433909),
         S.d("1z+QPrildkcLM8b8n5XGVQRnQnULSnDe1ZTb1IeJ", -1096539302),
         S.d("UUQISL4dZ8/EM3IzfbU=", 1321263240),
         S.d("Y9eBeoRsndVH1JjHVI3+SMRswPzZJh0Lh1cfPxwsMrwWHQLlZ722H6jl0kaa49yW", -1702006588)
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

   public static s get() {
      return instance;
   }

   private boolean panelShown() {
      if (!this.panel.getBoolean()) {
         return false;
      } else if (!this.onlyTools.getBoolean()) {
         return true;
      } else {
         EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
         if (var1 != null && var1.func_70694_bm() != null) {
            Item var2 = var1.func_70694_bm().func_77973_b();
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
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71441_e != null && var2.field_71439_g != null) {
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
                  s.Bed var9 = this.buildBed(var2, var8, var5);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               this.beds = var6;
            }

            List var12 = this.beds;
            if (!var12.isEmpty()) {
               double var13 = var2.func_175598_ae().field_78730_l;
               double var14 = var2.func_175598_ae().field_78731_m;
               double var10 = var2.func_175598_ae().field_78728_n;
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
            Minecraft var3 = Minecraft.func_71410_x();

            for (s.Panel var5 : var2) {
               this.drawPanel(var3, var5);
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private void drawOutlines(Minecraft var1, List<s.Bed> var2, double var3, double var5, double var7, boolean var9, boolean var10, boolean var11, boolean var12) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179090_x();
      GlStateManager.func_179140_f();
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(false);
      GlStateManager.func_179129_p();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
      int var22 = MathHelper.func_76125_a(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);

      for (s.Bed var24 : var2) {
         if (var10 || var11) {
            int var25 = Math.min(var24.head.func_177958_n(), var24.foot.func_177958_n());
            int var26 = Math.min(var24.head.func_177952_p(), var24.foot.func_177952_p());
            int var27 = Math.max(var24.head.func_177958_n(), var24.foot.func_177958_n());
            int var28 = Math.max(var24.head.func_177952_p(), var24.foot.func_177952_p());
            AxisAlignedBB var29 = new AxisAlignedBB(
               var25 - var3, var24.head.func_177956_o() - var5, var26 - var7, var27 + 1 - var3, var24.head.func_177956_o() + 0.5625 - var5, var28 + 1 - var7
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
      GlStateManager.func_179089_o();
      GL11.glLineWidth(1.0F);
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179126_j();
      GlStateManager.func_179084_k();
      GlStateManager.func_179098_w();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179121_F();
   }

   private static AxisAlignedBB cube(BlockPos var0, double var1, double var3, double var5) {
      return new AxisAlignedBB(
         var0.func_177958_n() - var1,
         var0.func_177956_o() - var3,
         var0.func_177952_p() - var5,
         var0.func_177958_n() + 1 - var1,
         var0.func_177956_o() + 1 - var3,
         var0.func_177952_p() + 1 - var5
      );
   }

   private static void glowBox(AxisAlignedBB var0, int var1) {
      int var2 = lighten(var1, 0.35F);
      float var3 = widthScale(var0);
      outlineBox(var0, withAlpha(var2, 58), withAlpha(var1, 58), 5.0F * var3);
      outlineBox(var0, withAlpha(var2, 242), withAlpha(var1, 242), 1.6F * var3);
   }

   private static float widthScale(AxisAlignedBB var0) {
      double var1 = (var0.field_72340_a + var0.field_72336_d) / 2.0;
      double var3 = (var0.field_72338_b + var0.field_72337_e) / 2.0;
      double var5 = (var0.field_72339_c + var0.field_72334_f) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return MathHelper.func_76131_a((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   private static void outlineBox(AxisAlignedBB var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      Tessellator var4 = Tessellator.func_178181_a();
      WorldRenderer var5 = var4.func_178180_c();
      var5.func_181668_a(1, DefaultVertexFormats.field_181706_f);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2, var2);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2, var2);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2, var2);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2, var2);
      edge(var5, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1, var1);
      edge(var5, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1, var1);
      edge(var5, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1, var1);
      edge(var5, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1, var1);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var2, var1);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var2, var1);
      edge(var5, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var2, var1);
      edge(var5, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var2, var1);
      var4.func_78381_a();
   }

   private static void gradientFill(AxisAlignedBB var0, int var1, int var2) {
      Tessellator var3 = Tessellator.func_178181_a();
      WorldRenderer var4 = var3.func_178180_c();
      var4.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72340_a, var0.field_72338_b, var0.field_72334_f, var2);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72340_a, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72339_c, var2);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72339_c, var1);
      col(var4, var0.field_72336_d, var0.field_72337_e, var0.field_72334_f, var1);
      col(var4, var0.field_72336_d, var0.field_72338_b, var0.field_72334_f, var2);
      var3.func_78381_a();
   }

   private static void edge(WorldRenderer var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   private static void col(WorldRenderer var0, double var1, double var3, double var5, int var7) {
      var0.func_181662_b(var1, var3, var5).func_181669_b(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).func_181675_d();
   }

   private static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | MathHelper.func_76125_a(var1, 0, 255) << 24;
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

   private void project(Minecraft var1, List<s.Bed> var2, double var3, double var5, double var7) {
      ((Buffer)this.modelview).clear();
      ((Buffer)this.projection).clear();
      ((Buffer)this.viewport).clear();
      WorldDraw.matricesInto(this.pass, this.modelview, this.projection, this.viewport);
      this.modelview.get(this.mv);
      ((Buffer)this.modelview).rewind();
      ScaledResolution var9 = new ScaledResolution(var1);
      int var10 = var9.func_78325_e();
      int var11 = var9.func_78328_b();
      ArrayList var12 = new ArrayList();

      for (s.Bed var14 : var2) {
         if (!var14.defence.isEmpty()) {
            float var15 = (float)((var14.head.func_177958_n() + var14.foot.func_177958_n()) / 2.0 + 0.5 - var3);
            float var16 = (float)(var14.head.func_177956_o() + 1.15 - var5);
            float var17 = (float)((var14.head.func_177952_p() + var14.foot.func_177952_p()) / 2.0 + 0.5 - var7);
            double var18 = this.mv[2] * var15 + this.mv[6] * var16 + this.mv[10] * var17 + this.mv[14];
            if (!(var18 >= -0.1)) {
               ((Buffer)this.screen).clear();
               if (Project.gluProject(var15, var16, var17, this.modelview, this.projection, this.viewport, this.screen)) {
                  double var20 = Math.sqrt((double)var15 * var15 + (double)var16 * var16 + (double)var17 * var17);
                  float var22 = MathHelper.func_76131_a((float)(8.0 / Math.max(var20, 0.001)), 0.45F, 1.0F);
                  var12.add(new s.Panel(this.screen.get(0) / var10, var11 - this.screen.get(1) / var10, var22, var14));
               }
            }
         }
      }

      this.panels = var12;
   }

   private float[] drawPanel(Minecraft var1, s.Panel var2) {
      int var3 = var2.bed.defence.size();
      byte var4 = 18;
      byte var5 = 4;
      int var6 = var3 * var4 + var5 * 2;
      int var7 = var4 + var5 * 2;
      float var8 = var2.scale * (float)this.panelScale.getDouble(1.0);
      int var9 = -var6 / 2;
      int var10 = -var7 - 6 - this.panelOffset.getInt(0);
      GlStateManager.func_179094_E();

      try {
         GlStateManager.func_179109_b(var2.x, var2.y, 0.0F);
         GlStateManager.func_179152_a(var8, var8, 1.0F);
         if (this.panelBackground.getBoolean()) {
            int[] var11 = Theme.stops();
            Draw.glow(var9, var10, var6, var7, 5.0F, 8.0F, 1879048192, null);
            Draw.round(var9, var10, var6, var7, 5.0F, Theme.window() & 16777215 | -436207616);
            Draw.roundGradient(var9, var10, var6, var7, 5.0F, var11, 24);
            Draw.roundVertical(var9, var10, var6, var7, 5.0F, 318767103, 16777215);
            Draw.roundOutline(var9, var10, var6, var7, 5.0F, 1.0F, 1023410175, var11);
         }

         RenderItem var22 = var1.func_175599_af();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.func_179126_j();
         RenderHelper.func_74520_c();
         int var12 = var9 + var5;
         int var13 = var10 + var5;
         ArrayList var14 = new ArrayList();

         for (Entry var16 : var2.bed.defence.entrySet()) {
            this.drawIcon(var22, (IBlockState)var16.getKey(), var12, var13);
            var14.add(new int[]{var12, var13, (Integer)var16.getValue()});
            var12 += var4;
         }

         RenderHelper.func_74518_a();
         GlStateManager.func_179097_i();
         if (this.showCount.getBoolean()) {
            FontRenderer var23 = var1.field_71466_p;

            for (int[] var17 : var14) {
               String var18 = Integer.toString(var17[2]);
               var23.func_175063_a(var18, var17[0] + 16 - var23.func_78256_a(var18), var17[1] + 9, -1);
            }
         }
      } finally {
         GlStateManager.func_179121_F();
      }

      return new float[]{var2.x + var9 * var8, var2.y + var10 * var8, var2.x + (var9 + var6) * var8, var2.y + (var10 + var7) * var8};
   }

   private void drawIcon(RenderItem var1, IBlockState var2, int var3, int var4) {
      if (!this.iconBroken.contains(var2)) {
         ItemStack var5 = stackFor(var2);
         if (var5 == null || var5.func_77973_b() == null) {
            this.iconBroken.add(var2);
         } else if (this.iconFine.contains(var2)) {
            var1.func_175042_a(var5, var3, var4);
         } else {
            int var6 = GL11.glGetInteger(2979);

            try {
               var1.func_175042_a(var5, var3, var4);
               this.iconFine.add(var2);
            } catch (Throwable var9) {
               this.iconBroken.add(var2);

               for (int var8 = GL11.glGetInteger(2979); var8 > var6; var8--) {
                  GlStateManager.func_179121_F();
               }
            }
         }
      }
   }

   public float[] drawPreviewPanel(Minecraft var1, float var2, float var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(Blocks.field_150325_L.func_176223_P(), 14);
      var4.put(Blocks.field_150377_bs.func_176223_P(), 5);
      var4.put(Blocks.field_150343_Z.func_176223_P(), 2);
      s.Bed var5 = new s.Bed(BlockPos.field_177992_a, BlockPos.field_177992_a, Collections.emptyList(), Collections.emptyList(), var4);
      return this.drawPanel(var1, new s.Panel(var2, var3, 1.0F, var5));
   }

   public void drawSampleBox() {
      if (this.bedFill.getBoolean() || this.bedOutline.getBoolean()) {
         GlStateManager.func_179090_x();
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179097_i();
         GlStateManager.func_179132_a(false);
         GlStateManager.func_179129_p();
         GL11.glShadeModel(7425);
         GL11.glEnable(2848);
         int[] var1 = Theme.stops();
         boolean var2 = this.themeColour.getBoolean();
         int var3 = colour(this.bedColour.getString(), -11688193);
         int var4 = var2 ? (var1.length > 0 ? var1[0] | 0xFF000000 : -36904) : lighten(var3, 0.4F);
         int var5 = var2 ? (var1.length > 0 ? var1[var1.length - 1] | 0xFF000000 : -9447169) : var3;
         int var6 = MathHelper.func_76125_a(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);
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
         GlStateManager.func_179089_o();
         GlStateManager.func_179132_a(true);
         GlStateManager.func_179126_j();
         GlStateManager.func_179098_w();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static IBlockState asItem(IBlockState var0) {
      Block var1 = var0.func_177230_c();

      try {
         return var1.func_176203_a(var1.func_180651_a(var0));
      } catch (Exception var3) {
         return var0;
      }
   }

   private static ItemStack stackFor(IBlockState var0) {
      Block var1 = var0.func_177230_c();

      try {
         return new ItemStack(var1, 1, var1.func_180651_a(var0));
      } catch (Exception var3) {
         return new ItemStack(var1);
      }
   }

   private static int colour(String var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0, 230);
      return var2 == null ? var1 : var2;
   }

   private List<BlockPos> scanHeads(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      EntityPlayerSP var3 = var1.field_71439_g;
      int var4 = MathHelper.func_76128_c(var3.field_70165_t) >> 4;
      int var5 = MathHelper.func_76128_c(var3.field_70161_v) >> 4;
      int var6 = var1.field_71474_y.field_151451_c;
      int var7 = Block.func_149682_b(Blocks.field_150324_C);

      for (int var8 = var4 - var6; var8 <= var4 + var6; var8++) {
         for (int var9 = var5 - var6; var9 <= var5 + var6; var9++) {
            Chunk var10 = var1.field_71441_e.func_72964_e(var8, var9);
            if (var10 != null && var10.func_177410_o()) {
               int var11 = var8 << 4;
               int var12 = var9 << 4;

               for (ExtendedBlockStorage var16 : var10.func_76587_i()) {
                  if (var16 != null && !var16.func_76663_a()) {
                     int var17 = var16.func_76662_d();
                     char[] var18 = var16.func_177487_g();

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

   private s.Bed buildBed(Minecraft var1, BlockPos var2, boolean var3) {
      IBlockState var4 = var1.field_71441_e.func_180495_p(var2);
      if (var4.func_177230_c() instanceof BlockBed && var4.func_177229_b(BlockBed.field_176472_a) == EnumPartType.HEAD) {
         EnumFacing var5 = (EnumFacing)var4.func_177229_b(BlockBed.field_176387_N);
         BlockPos var6 = var2.func_177972_a(var5.func_176734_d());
         return new s.Bed(var2, var6, openGaps(var1, var2, var6), obsidianIn(var1, var2, var6), defence(var1, var2, var6, var3));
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
         if (var0.field_71441_e.func_180495_p(var5).func_177230_c() == Blocks.field_150343_Z) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static List<BlockPos> wall(BlockPos var0, BlockPos var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (BlockPos var6 : new BlockPos[]{var0, var1}) {
         for (EnumFacing var10 : SIDES) {
            BlockPos var11 = var6.func_177972_a(var10);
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
            BlockPos var16 = var11.func_177972_a(var15);

            for (int var17 = 0; var17 < var7 && !var16.equals(var1) && !var16.equals(var2); var17++) {
               IBlockState var18 = var0.field_71441_e.func_180495_p(var16);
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

               var16 = var16.func_177972_a(var15);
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
      return solid(var0.field_71441_e.func_180495_p(var1)) || var0.field_71441_e.func_180495_p(var1).func_177230_c() instanceof BlockBed;
   }

   private static boolean solid(IBlockState var0) {
      Block var1 = var0.func_177230_c();
      return var1.func_149688_o() != Material.field_151579_a && var1.func_149688_o().func_76230_c() && !(var1 instanceof BlockBed);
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
      final s.Bed bed;

      Panel(float var1, float var2, float var3, s.Bed var4) {
         this.x = var1;
         this.y = var2;
         this.scale = var3;
         this.bed = var4;
      }
   }
}
