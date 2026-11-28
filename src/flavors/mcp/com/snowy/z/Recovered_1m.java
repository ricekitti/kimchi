package com.snowy.z;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudElement;
import com.snowy.util.InboundPackets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public final class Recovered_1m implements HudElement {
   public static final String CAT = S.d("MHbMtPZdGIXZkcH1oIuZTxkvK1Y=", -449032191);
   private static final Map<String, int[]> LIMITS = load();
   private static final Map<String, int[]> CUSTOM = new HashMap<>();
   private static final Map<String, String> CUSTOM_NAMES = new HashMap<>();
   private static Recovered_1m instance;
   private final Property enabled;
   private final Property effect;
   private final Property hud;
   private final Property hudX;
   private final Property hudY;
   private int[] limits;
   private String map = "";
   private int locrawDelay = -1;
   private boolean locrawPending;
   private boolean locrawAnswered;
   private long lastLocraw;
   private final List<int[]> faces = new ArrayList<>();

   public Recovered_1m(Configuration var1) {
      instance = this;
      loadCustom();
      this.enabled = var1.get(
         S.d("zto+HhjMhgteOOuyiqvFJdAgUR8=", 1460754030),
         S.d("TmO6LGd9/o3kBXqdwQo=", -222056130),
         false,
         S.d(
            "bsbl/JkRjUE3CQFvSvJ83xLJYSrx0UXGEd3835OlFCQBtY/2C9dmfxx2RIsqtyfqYaKH4OzS3yt/nxFm1M8qfJ2I4zqXWNDFDRhFje/OR8Ve5KNHDYgx9oBRSO0hC7Pik6n35w==",
            -1983372922
         )
      );
      this.effect = var1.get(
         S.d("pGcomVfHq5Y6eGzI1R/m1LYqpRk=", -91041388),
         S.d("yTF4QEKf8X4eeR455bhcuvqf5RVHaviPq/J+kZKDbxv/POxI", 395846647),
         true,
         S.d(
            "hJhYsg2K4HAGI9ETX8sURh5VCzojuKP3Q91OEhhPLgKHAs0ualutdbbt2SNBS9CoJBCsgooLv7KWQHksFGEgxAzcOeRJzAv5kCt6eWJrVvh/crHn7B2OGFKrret8hOZ+yc4WTg==",
            1770681921
         )
      );
      var1.getCategory(S.d("r4pG8E6KBhnk9aTv04uDhQ0AjS4=", 1923187753)).remove(S.d("Y5zZv60i9/icH8IbNfX+DQyto/dK4rlEi4A=", 1262403021));
      this.hud = var1.get(
         S.d("j5dJkGdihSUnFpSdm0KfEyxUGEE=", 545653885),
         S.d("Jbe99bAYlEoc70En+Js/rA0DAtVnfxkoG77O6u6e", -1857767064),
         true,
         S.d("ieEj0jpaD6t6VtojBDftvWTDdyBl8YwPGbENiAcxUUZ0IWbpPXSBE4Hc7bRpaVE6BN1XuKFcKbPek2fjDBDPZdIEfoljeIyKKwM7Jjds7ocuvnJou+1xH2uKOCE=", -1395546203)
      );
      this.hudX = var1.get(S.d("pZV9Tumi50XXmSJLhIKUifQ3Zco=", 1866139205), S.d("k0yRI9JvM20e2w==", -1741858005), 0.01, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("dFM3iLDeVL0KlKbbqdy/ex6LG9o=", 83510072), S.d("aS7KArgHxm6pdA==", 1141664098), 0.6, "", 0.0, 1.0);
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (var1 instanceof S02PacketChat) {
               S02PacketChat var2 = (S02PacketChat)var1;
               if (var2.getType() != 2 && var2.getChatComponent() != null) {
                  final String var3 = var2.getChatComponent().getUnformattedText().trim();
                  if (Recovered_1m.isLocraw(var3)) {
                     Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                        @Override
                        public void run() {
                           Recovered_1m.this.locraw(var3);
                        }
                     });
                  }
               }
            }
         }
      });
   }

   private static boolean isLocraw(String var0) {
      return var0.startsWith(S.d("noM=", -1013346140))
         && var0.endsWith(S.d("Bbs=", 819952668))
         && var0.contains(S.d("kIX4peyHRmM4Qe/aaFiTmw==", -1129165826))
         && var0.contains(S.d("UXQ/2+GYx+Jsia8ME/MTN7akLf8=", -333980718));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property effectProp() {
      return this.effect;
   }

   public Property hudProp() {
      return this.hud;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.getMinecraft().thePlayer) {
         this.limits = null;
         this.map = "";
         this.locrawDelay = 20;
         this.locrawPending = false;
         this.locrawAnswered = false;
         this.lastLocraw = 0L;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.getMinecraft();
         this.faces.clear();
         if (this.enabled.getBoolean() && var2.thePlayer != null && var2.theWorld != null) {
            if (!this.locrawAnswered && this.locrawDelay >= 0 && bedWarsBoard(var2)) {
               if (this.locrawDelay > 0) {
                  this.locrawDelay--;
               } else {
                  long var3 = System.currentTimeMillis();
                  if (this.locrawPending && var3 - this.lastLocraw > 5000L) {
                     this.locrawPending = false;
                  }

                  if (!this.locrawPending && var3 - this.lastLocraw >= 1500L) {
                     this.locrawPending = true;
                     this.lastLocraw = var3;
                     var2.thePlayer.sendChatMessage(S.d("Sj8w+JQjkVxS/4owYSE=", -1715008147));
                  }
               }
            }

            if (this.limits != null && this.effect.getBoolean() && inGame()) {
               this.collectFaces(var2);
            }
         }
      }
   }

   private static boolean bedWarsBoard(Minecraft var0) {
      ScoreObjective var1 = var0.theWorld.getScoreboard().getObjectiveInDisplaySlot(1);
      return var1 != null
         && EnumChatFormatting.getTextWithoutFormattingCodes(var1.getDisplayName())
            .toUpperCase(Locale.ROOT)
            .contains(S.d("VvTaVclLLofEvnI+iTKd+w==", 1531962145));
   }

   private static boolean inGame() {
      return Recovered_9.ownBedAlive() != null;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && var1.message != null && var1.type != 2) {
         String var2 = var1.message.getUnformattedText().trim();
         if (isLocraw(var2)) {
            if (this.locrawPending) {
               var1.setCanceled(true);
            }

            this.locrawPending = false;
         }
      }
   }

   private void locraw(String var1) {
      if (this.enabled.getBoolean()) {
         try {
            JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
            String var3 = var2.has(S.d("WRrG+K/Eyf4smBo8KhOw9w==", 429253962)) ? var2.get(S.d("JyBvatUekVZEis4WtEUt+w==", -450796333)).getAsString() : "";
            String var4 = var2.has(S.d("5Hus3ANP", -1522089834)) ? var2.get(S.d("eSDw9+O6", -164785471)).getAsString() : "";
            if (S.d("kPgrKAlO9GuRG4+z4A0=", -2058680675).equalsIgnoreCase(var3) && var4.trim().length() > 0) {
               this.map = normalise(var4);
               this.limits = limitsFor(var4);
            }

            if (var2.has(S.d("1Zh2Q+Jj", 1893457495)) || !S.d("/qlIxhKZ1grOnAIdsIE=", 973717339).equalsIgnoreCase(var3)) {
               this.locrawAnswered = true;
            }
         } catch (Exception var5) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.hud.getBoolean()
         && inGame()
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.fontRendererObj, var3, HudElement.box(var2.fontRendererObj, var1.resolution, this, var3));
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.limits == null && !var1) {
         return Collections.singletonList(S.d("oql9dH6BipM=", 306503553) + (var2.thePlayer == null ? 0 : MathHelper.floor_double(var2.thePlayer.posY)));
      }

      int var3 = this.limits != null ? this.limits[0] : 60;
      int var4 = this.limits != null ? this.limits[1] : 100;
      int var5 = !var1 && var2.thePlayer != null ? MathHelper.floor_double(var2.thePlayer.posY) : var4 - 10;
      int var6 = Math.abs(var4 - var5);
      int var7 = Math.abs(var5 - var3);
      boolean var8 = var6 <= var7;
      int var9 = var8 ? var6 : var7;
      String var10 = var9 <= 0
         ? S.d("AKj3ag==", -1415106207)
         : (var9 == 1 ? S.d("bagHHg==", -1613980346) : (var9 == 2 ? S.d("k/TfDQ==", -56903858) : S.d("pZwD4Q==", 249310052)));
      return Collections.singletonList(
         S.d("I+Pvl9vEV6k=", 877912088)
            + var5
            + S.d("J817V9XEP+jawg==", -1272479070)
            + var10
            + (var8 ? S.d("L8Y=", -1234398542) : S.d("9E4=", 2082624948))
            + var9
      );
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.01);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.6);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   private void collectFaces(Minecraft var1) {
      double var2 = var1.thePlayer.posY;
      float var4 = fade(var2, this.limits[0]);
      float var5 = fade(var2, this.limits[1]);
      int var6 = MathHelper.floor_double(var1.thePlayer.posX);
      int var7 = MathHelper.floor_double(var1.thePlayer.posZ);
      if (var4 > 0.0F) {
         this.layer(var1, var6, var7, this.limits[0] + 2, argb(0, 0, 0, 0.12F * var4));
         this.layer(var1, var6, var7, this.limits[0] + 1, argb(0, 0, 0, 0.25F * var4));
         this.layer(var1, var6, var7, this.limits[0], argb(0, 0, 0, 0.4F * var4));
      }

      if (var5 > 0.0F) {
         this.layer(var1, var6, var7, this.limits[1] - 3, argb(0, 0, 0, 0.12F * var5));
         this.layer(var1, var6, var7, this.limits[1] - 2, argb(0, 0, 0, 0.25F * var5));
         this.layer(var1, var6, var7, this.limits[1] - 1, argb(0, 0, 0, 0.4F * var5));
      }
   }

   private void layer(Minecraft var1, int var2, int var3, int var4, int var5) {
      for (int var6 = -8; var6 <= 8; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            if (var6 * var6 + var7 * var7 <= 64) {
               BlockPos var8 = new BlockPos(var2 + var6, var4, var3 + var7);
               if (var1.theWorld.isBlockLoaded(var8) && placed(var1.theWorld.getBlockState(var8).getBlock())) {
                  for (EnumFacing var12 : EnumFacing.values()) {
                     BlockPos var13 = var8.offset(var12);
                     if (var1.theWorld.getBlockState(var13).getBlock().isReplaceable(var1.theWorld, var13)) {
                        this.faces.add(new int[]{var8.getX(), var8.getY(), var8.getZ(), var12.ordinal(), var5});
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean placed(Block var0) {
      return var0 == Blocks.wool
         || var0 == Blocks.stained_hardened_clay
         || var0 == Blocks.hardened_clay
         || var0 == Blocks.end_stone
         || var0 == Blocks.planks
         || var0 == Blocks.obsidian
         || var0 == Blocks.glass
         || var0 == Blocks.stained_glass;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean() && this.effect.getBoolean() && this.limits != null && inGame() && var2.thePlayer != null) {
         float var3 = var1.partialTicks;
         RenderManager var4 = var2.getRenderManager();
         double var5 = var2.thePlayer.lastTickPosX + (var2.thePlayer.posX - var2.thePlayer.lastTickPosX) * var3;
         double var7 = var2.thePlayer.lastTickPosY + (var2.thePlayer.posY - var2.thePlayer.lastTickPosY) * var3;
         double var9 = var2.thePlayer.lastTickPosZ + (var2.thePlayer.posZ - var2.thePlayer.lastTickPosZ) * var3;
         GlStateManager.pushMatrix();
         GlStateManager.disableTexture2D();
         GL11.glDisable(3553);
         GlStateManager.disableLighting();
         GL11.glDisable(2896);
         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.enableDepth();
         GL11.glEnable(2929);
         GL11.glDepthFunc(515);
         GlStateManager.shadeModel(7425);

         try {
            if (!this.faces.isEmpty()) {
               GlStateManager.enableCull();
               GlStateManager.depthMask(true);
               GlStateManager.colorMask(false, false, false, false);
               this.drawFaces(var4, false);
               GlStateManager.colorMask(true, true, true, true);
               GlStateManager.depthMask(false);
               this.drawFaces(var4, true);
            }
         } finally {
            GlStateManager.colorMask(true, true, true, true);
            GlStateManager.shadeModel(7424);
            GlStateManager.depthMask(true);
            GlStateManager.enableCull();
            GlStateManager.enableAlpha();
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
         }
      }
   }

   private void drawFaces(RenderManager var1, boolean var2) {
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      var4.begin(7, DefaultVertexFormats.POSITION_COLOR);

      for (int[] var6 : this.faces) {
         double var7 = var6[0] - 0.002 - var1.viewerPosX;
         double var9 = var6[1] - 0.002 - var1.viewerPosY;
         double var11 = var6[2] - 0.002 - var1.viewerPosZ;
         double var13 = var6[0] + 1.002 - var1.viewerPosX;
         double var15 = var6[1] + 1.002 - var1.viewerPosY;
         double var17 = var6[2] + 1.002 - var1.viewerPosZ;
         int var19 = var2 ? var6[4] : -1;
         float var20 = (var19 >>> 24) / 255.0F;
         float var21 = (var19 >> 16 & 0xFF) / 255.0F;
         float var22 = (var19 >> 8 & 0xFF) / 255.0F;
         float var23 = (var19 & 0xFF) / 255.0F;
         switch (EnumFacing.values()[var6[3]]) {
            case UP:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case DOWN:
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               break;
            case NORTH:
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case SOUTH:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               break;
            case EAST:
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               break;
            default:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
         }
      }

      var3.draw();
   }

   private static void v(WorldRenderer var0, double var1, double var3, double var5, float var7, float var8, float var9, float var10) {
      var0.pos(var1, var3, var5).color(var7, var8, var9, var10).endVertex();
   }

   private static float fade(double var0, double var2) {
      return (float)smoothStep(1.0 - Math.abs(var0 - var2) / 12.0);
   }

   private static double smoothStep(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static int argb(int var0, int var1, int var2, float var3) {
      return MathHelper.clamp_int(Math.round(var3 * 255.0F), 0, 255) << 24 | var0 << 16 | var1 << 8 | var2;
   }

   public static int[] limitsFor(String var0) {
      if (var0 == null) {
         return null;
      }

      for (String var4 : new String[]{key(var0), key(normalise(var0))}) {
         if (CUSTOM.containsKey(var4)) {
            return CUSTOM.get(var4);
         }
      }

      int[] var5 = LIMITS.get(key(var0));
      return var5 != null ? var5 : LIMITS.get(key(normalise(var0)));
   }

   public static String currentMap() {
      Recovered_1m var0 = instance;
      return var0 == null ? "" : var0.map;
   }

   public static int[] currentLimits() {
      Recovered_1m var0 = instance;
      return var0 == null ? null : var0.limits;
   }

   public static boolean setLimits(String var0, int var1, int var2) {
      if (var0 != null && !var0.trim().isEmpty() && var1 < var2) {
         String var3 = normalise(var0);
         CUSTOM.put(key(var3), new int[]{var1, var2});
         CUSTOM_NAMES.put(key(var3), var3);
         saveCustom();
         refresh(var3);
         return true;
      } else {
         return false;
      }
   }

   public static boolean removeLimits(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = key(normalise(var0));
      boolean var2 = CUSTOM.remove(var1) != null;
      CUSTOM_NAMES.remove(var1);
      if (var2) {
         saveCustom();
         refresh(normalise(var0));
      }

      return var2;
   }

   private static void refresh(String var0) {
      Recovered_1m var1 = instance;
      if (var1 != null && key(var0).equals(key(var1.map))) {
         var1.limits = limitsFor(var1.map);
      }
   }

   private static File customFile() {
      return new File(
         new File(Minecraft.getMinecraft().mcDataDir, S.d("SRJwc+2RD6UwIQ==", 1693332696)), S.d("sKDS6iVbI+Bc1cW8uksd60DDF5Mqosd9/0zFBNr7KDA=", 184056556)
      );
   }

   private static void loadCustom() {
      File var0 = customFile();
      if (var0.exists()) {
         String var3;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
            while ((var3 = var1.readLine()) != null) {
               String[] var4 = var3.split(S.d("9fE=", 220171785));
               if (!var3.startsWith(S.d("JXU=", 1907221251)) && var4.length >= 3) {
                  try {
                     int var5 = Integer.parseInt(var4[1].trim());
                     int var6 = Integer.parseInt(var4[2].trim());
                     if (var5 < var6) {
                        String var7 = normalise(var4[0]);
                        CUSTOM.put(key(var7), new int[]{var5, var6});
                        CUSTOM_NAMES.put(key(var7), var7);
                     }
                  } catch (NumberFormatException var17) {
                  }
               }
            }
         } catch (Exception var20) {
         }
      }
   }

   private static void saveCustom() {
      File var0 = customFile();
      var0.getParentFile().mkdirs();
      StringBuilder var1 = new StringBuilder(
         S.d(
            "T7kFMtWHUvtsNJ5rnTO/Uf1iNKEESxKvCnTBKAFEtX3FcdORVjwHyI9cW92p/Fh7VNkD7Sut7JuFeZg7L+cxq5pALMn9g82lrIxHibGstLAOwvKygCasm/ULGZZ0qT3HlRtJSksx4pwzSYid7+6nS1ovnOQM9Z0YfbB0WQ==",
            -1899062538
         )
      );

      for (Entry var3 : CUSTOM.entrySet()) {
         String var4 = CUSTOM_NAMES.containsKey(var3.getKey()) ? CUSTOM_NAMES.get(var3.getKey()) : (String)var3.getKey();
         var1.append(var4).append('\t').append(((int[])var3.getValue())[0]).append('\t').append(((int[])var3.getValue())[1]).append('\n');
      }

      try (OutputStreamWriter var16 = new OutputStreamWriter(new FileOutputStream(var0), StandardCharsets.UTF_8)) {
         var16.write(var1.toString());
      } catch (Exception var15) {
      }
   }

   private static Map<String, int[]> load() {
      HashMap var0 = new HashMap();
      InputStream var1 = Recovered_1m.class
         .getResourceAsStream(S.d("F8zVrqVwVwVns3mW4jkqscW9kOqmK0xEM+429DbO595yJeGuKBo3myAx6Ic5cJE6TsRZ+iUou9F7drAHOGOZDYF2+NNhxZ+OJZcmXA==", 1599803333));
      if (var1 == null) {
         return var0;
      }

      String var4;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
         while ((var4 = var2.readLine()) != null) {
            if (!var4.isEmpty() && var4.charAt(0) != '#') {
               String[] var5 = var4.split(S.d("Its=", -1992453396));
               if (var5.length >= 3) {
                  try {
                     int var6 = Integer.parseInt(var5[1].trim());
                     int var7 = Integer.parseInt(var5[2].trim());
                     if (var6 < var7) {
                        int[] var8 = new int[]{var6, var7};
                        var0.put(key(normalise(var5[0])), var8);
                        var0.put(key(var5[0]), var8);
                     }
                  } catch (NumberFormatException var18) {
                  }
               }
            }
         }
      } catch (Exception var21) {
      }

      return var0;
   }

   private static String normalise(String var0) {
      String var1 = var0.trim();
      if (var1.regionMatches(true, 0, S.d("Q2O9AIh9rhQ=", 964174188), 0, 4)) {
         var1 = var1.substring(4).trim();
      }

      int var2 = var1.indexOf(40);
      return var2 > 0 ? var1.substring(0, var2).trim() : var1;
   }

   private static String key(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toLowerCase(Locale.ROOT).trim().toCharArray()) {
         if (Character.isLetterOrDigit(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }
}
