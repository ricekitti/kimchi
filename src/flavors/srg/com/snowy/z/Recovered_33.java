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

public final class Recovered_33 implements HudElement {
   public static final String CAT = S.d("/NqutHDUKgvaVlgyY97i+98I63w=", 1245453926);
   private static final Map<String, int[]> LIMITS = load();
   private static final Map<String, int[]> CUSTOM = new HashMap<>();
   private static final Map<String, String> CUSTOM_NAMES = new HashMap<>();
   private static Recovered_33 instance;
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

   public Recovered_33(Configuration var1) {
      instance = this;
      loadCustom();
      this.enabled = var1.get(
         S.d("l12Uth4KH7D0tumZ91L4iU6I44Y=", 1515515102),
         S.d("5MEmY2m4APzjNZEwvsM=", 554770609),
         false,
         S.d(
            "DVtO+AKhCnT4HgVffhE4Zikw/1fLd842yd3gNbWvR555Lz2vD/bGtDnvZtGfYP33iefx4TlZ/q+zWkhwZ5z2IFOWfVT4E3Y0pWuHSblrq6GMr+KuGXSepKDbWc6SoA/dEaYcbw==",
            1150759718
         )
      );
      this.effect = var1.get(
         S.d("B9Esynu/FLbSrobAuCZf5C/QHyc=", 1825020538),
         S.d("ksO2qU+AonrMDaq6vcZP9Vr9mQnFXsFdIlzupdTZ0jr2wODa", 1599221316),
         true,
         S.d(
            "hG0EeStNgMUENgk6YrpNnNlG9dSItfrroXvuLK9yJhv7kdSn/TQ2jTzYr1PeygNKKhOZH0v4a7gqjsc4CjhnBeytsPM2S41IIfZDj96Vo39LRWaL0p5AhTOUcniCWuRJ/oes/w==",
            -2072829681
         )
      );
      var1.getCategory(S.d("AOQthEn4XFarTV3DoNw+a7gE9Xc=", -1014124344)).remove(S.d("SXSjlUZRZ8BiqX+zQvtpcZbFW4mZ4Nc6uzY=", -1099522472));
      this.hud = var1.get(
         S.d("BWWTMbTgO6XcYyiH6hUP+Lo3ydo=", 1879085082),
         S.d("IS1y+CAy79HdO6T4V2NNcq7t4+nLla9HMf54FxQm", 1657289811),
         true,
         S.d("iX3DLmz0oEVDNCFYSWXzgcHAfDnXOWpr0Jw5gblkIN/46Om8mfV5FEurr+Q6ywy7BNUVMQ3r3WH18mu3I8E1AcLAGGRZI/3WNNTjZ6Ekm5dzMRyIJydQFYfYu+Q=", 987753947)
      );
      this.hudX = var1.get(S.d("oKit8dRlS4uoramnWDnNpPoAfQk=", -1784686298), S.d("BUWjcU2jo3Qj9g==", 907917581), 0.01, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("JTX3KMmaJASedntAP2G9obskM3Y=", -1850132335), S.d("AiPZBKKVUfz5lQ==", -523005620), 0.6, "", 0.0, 1.0);
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (var1 instanceof S02PacketChat) {
               S02PacketChat var2 = (S02PacketChat)var1;
               if (var2.func_179841_c() != 2 && var2.func_148915_c() != null) {
                  final String var3 = var2.func_148915_c().func_150260_c().trim();
                  if (Recovered_33.isLocraw(var3)) {
                     Minecraft.func_71410_x().func_152344_a(new Runnable() {
                        @Override
                        public void run() {
                           Recovered_33.this.locraw(var3);
                        }
                     });
                  }
               }
            }
         }
      });
   }

   private static boolean isLocraw(String var0) {
      return var0.startsWith(S.d("vEo=", 1433720272))
         && var0.endsWith(S.d("h7s=", -1340742044))
         && var0.contains(S.d("43ez+7usk1BD2n2z8yu2kA==", -328416207))
         && var0.contains(S.d("Sqmwa7uSLZrH4S+U6YxOzS12w6k=", -12322564));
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
      if (var1.entity == Minecraft.func_71410_x().field_71439_g) {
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
         Minecraft var2 = Minecraft.func_71410_x();
         this.faces.clear();
         if (this.enabled.getBoolean() && var2.field_71439_g != null && var2.field_71441_e != null) {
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
                     var2.field_71439_g.func_71165_d(S.d("Jq9s4Yyh7BleMMioZCo=", 890677734));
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
      ScoreObjective var1 = var0.field_71441_e.func_96441_U().func_96539_a(1);
      return var1 != null
         && EnumChatFormatting.func_110646_a(var1.func_96678_d()).toUpperCase(Locale.ROOT).contains(S.d("rde5QakEcXy422T/H/CDhg==", -1380264641));
   }

   private static boolean inGame() {
      return Recovered_8.ownBedAlive() != null;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && var1.message != null && var1.type != 2) {
         String var2 = var1.message.func_150260_c().trim();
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
            String var3 = var2.has(S.d("3YzYkuNfaqwjg7KZXUx1xg==", -978591775)) ? var2.get(S.d("kW2I/dzuPehvX3RwhHarqg==", -1991995745)).getAsString() : "";
            String var4 = var2.has(S.d("h0dO2Oka", -936840525)) ? var2.get(S.d("NzsAzU1K", -1398178781)).getAsString() : "";
            if (S.d("chZREOevR/0aEmJMOsM=", -1584499764).equalsIgnoreCase(var3) && var4.trim().length() > 0) {
               this.map = normalise(var4);
               this.limits = limitsFor(var4);
            }

            if (var2.has(S.d("v0Lba0Qv", -610728218)) || !S.d("du/QELZyARUxaYc47UA=", 1743720334).equalsIgnoreCase(var3)) {
               this.locrawAnswered = true;
            }
         } catch (Exception var5) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.hud.getBoolean()
         && inGame()
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.field_71466_p, var3, HudElement.box(var2.field_71466_p, var1.resolution, this, var3));
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.limits == null && !var1) {
         return Collections.singletonList(
            S.d("ZYzk1vbRPq8=", 2039699637) + (var2.field_71439_g == null ? 0 : MathHelper.func_76128_c(var2.field_71439_g.field_70163_u))
         );
      }

      int var3 = this.limits != null ? this.limits[0] : 60;
      int var4 = this.limits != null ? this.limits[1] : 100;
      int var5 = !var1 && var2.field_71439_g != null ? MathHelper.func_76128_c(var2.field_71439_g.field_70163_u) : var4 - 10;
      int var6 = Math.abs(var4 - var5);
      int var7 = Math.abs(var5 - var3);
      boolean var8 = var6 <= var7;
      int var9 = var8 ? var6 : var7;
      String var10 = var9 <= 0
         ? S.d("mIuFYQ==", 1715438603)
         : (var9 == 1 ? S.d("dCB3XQ==", -1169166624) : (var9 == 2 ? S.d("M2imWg==", 424815983) : S.d("iGui6g==", -1817684539)));
      return Collections.singletonList(
         S.d("BmmBvbolZtc=", 1483454556)
            + var5
            + S.d("lflJbBVmGDCzNQ==", 1269705629)
            + var10
            + (var8 ? S.d("JIM=", -620496955) : S.d("0AA=", 2007666062))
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
      double var2 = var1.field_71439_g.field_70163_u;
      float var4 = fade(var2, this.limits[0]);
      float var5 = fade(var2, this.limits[1]);
      int var6 = MathHelper.func_76128_c(var1.field_71439_g.field_70165_t);
      int var7 = MathHelper.func_76128_c(var1.field_71439_g.field_70161_v);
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
               if (var1.field_71441_e.func_175667_e(var8) && placed(var1.field_71441_e.func_180495_p(var8).func_177230_c())) {
                  for (EnumFacing var12 : EnumFacing.values()) {
                     BlockPos var13 = var8.func_177972_a(var12);
                     if (var1.field_71441_e.func_180495_p(var13).func_177230_c().func_176200_f(var1.field_71441_e, var13)) {
                        this.faces.add(new int[]{var8.func_177958_n(), var8.func_177956_o(), var8.func_177952_p(), var12.ordinal(), var5});
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean placed(Block var0) {
      return var0 == Blocks.field_150325_L
         || var0 == Blocks.field_150406_ce
         || var0 == Blocks.field_150405_ch
         || var0 == Blocks.field_150377_bs
         || var0 == Blocks.field_150344_f
         || var0 == Blocks.field_150343_Z
         || var0 == Blocks.field_150359_w
         || var0 == Blocks.field_150399_cn;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean() && this.effect.getBoolean() && this.limits != null && inGame() && var2.field_71439_g != null) {
         float var3 = var1.partialTicks;
         RenderManager var4 = var2.func_175598_ae();
         double var5 = var2.field_71439_g.field_70142_S + (var2.field_71439_g.field_70165_t - var2.field_71439_g.field_70142_S) * var3;
         double var7 = var2.field_71439_g.field_70137_T + (var2.field_71439_g.field_70163_u - var2.field_71439_g.field_70137_T) * var3;
         double var9 = var2.field_71439_g.field_70136_U + (var2.field_71439_g.field_70161_v - var2.field_71439_g.field_70136_U) * var3;
         GlStateManager.func_179094_E();
         GlStateManager.func_179090_x();
         GL11.glDisable(3553);
         GlStateManager.func_179140_f();
         GL11.glDisable(2896);
         GlStateManager.func_179118_c();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179126_j();
         GL11.glEnable(2929);
         GL11.glDepthFunc(515);
         GlStateManager.func_179103_j(7425);

         try {
            if (!this.faces.isEmpty()) {
               GlStateManager.func_179089_o();
               GlStateManager.func_179132_a(true);
               GlStateManager.func_179135_a(false, false, false, false);
               this.drawFaces(var4, false);
               GlStateManager.func_179135_a(true, true, true, true);
               GlStateManager.func_179132_a(false);
               this.drawFaces(var4, true);
            }
         } finally {
            GlStateManager.func_179135_a(true, true, true, true);
            GlStateManager.func_179103_j(7424);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179089_o();
            GlStateManager.func_179141_d();
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.func_179121_F();
         }
      }
   }

   private void drawFaces(RenderManager var1, boolean var2) {
      Tessellator var3 = Tessellator.func_178181_a();
      WorldRenderer var4 = var3.func_178180_c();
      var4.func_181668_a(7, DefaultVertexFormats.field_181706_f);

      for (int[] var6 : this.faces) {
         double var7 = var6[0] - 0.002 - var1.field_78730_l;
         double var9 = var6[1] - 0.002 - var1.field_78731_m;
         double var11 = var6[2] - 0.002 - var1.field_78728_n;
         double var13 = var6[0] + 1.002 - var1.field_78730_l;
         double var15 = var6[1] + 1.002 - var1.field_78731_m;
         double var17 = var6[2] + 1.002 - var1.field_78728_n;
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

      var3.func_78381_a();
   }

   private static void v(WorldRenderer var0, double var1, double var3, double var5, float var7, float var8, float var9, float var10) {
      var0.func_181662_b(var1, var3, var5).func_181666_a(var7, var8, var9, var10).func_181675_d();
   }

   private static float fade(double var0, double var2) {
      return (float)smoothStep(1.0 - Math.abs(var0 - var2) / 12.0);
   }

   private static double smoothStep(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static int argb(int var0, int var1, int var2, float var3) {
      return MathHelper.func_76125_a(Math.round(var3 * 255.0F), 0, 255) << 24 | var0 << 16 | var1 << 8 | var2;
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
      Recovered_33 var0 = instance;
      return var0 == null ? "" : var0.map;
   }

   public static int[] currentLimits() {
      Recovered_33 var0 = instance;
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
      Recovered_33 var1 = instance;
      if (var1 != null && key(var0).equals(key(var1.map))) {
         var1.limits = limitsFor(var1.map);
      }
   }

   private static File customFile() {
      return new File(
         new File(Minecraft.func_71410_x().field_71412_D, S.d("YsbuQ+/Hpzm6yA==", -505140463)), S.d("lgkqnHPMCxfFQvQiORyYtNCzErrqILYIGElohwdqbco=", 1382043668)
      );
   }

   private static void loadCustom() {
      File var0 = customFile();
      if (var0.exists()) {
         String var3;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
            while ((var3 = var1.readLine()) != null) {
               String[] var4 = var3.split(S.d("BW4=", -1512373627));
               if (!var3.startsWith(S.d("3YY=", -251302853)) && var4.length >= 3) {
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
            "u8442UyNrvJ4cbweUH0KslIyjlu/avzu+APVvu8QPDyhDg4LpXfbOyQvBACG6U5VrgesyagyOIQ6+7IuLPGTwsAqWDEcUTLafUw1ImWY0KW0abH836Sxc6PTVh54veoXfB6VkkUYmna/ZBbhgHYDHWEa8xBB14sflaPy/g==",
            724218698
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
      InputStream var1 = Recovered_33.class
         .getResourceAsStream(S.d("Gv1AjLl7J4TaBEMZGzFGxrq8vjDLkxvpZuBAi5lybD4azDttQXNB8zw4dZXP1/VXfP4PuQdkSiZHN3zbynfpy7FAUxZ2xf3JAZW6gQ==", 416345414));
      if (var1 == null) {
         return var0;
      }

      String var4;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
         while ((var4 = var2.readLine()) != null) {
            if (!var4.isEmpty() && var4.charAt(0) != '#') {
               String[] var5 = var4.split(S.d("L6E=", 1170424198));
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
      if (var1.regionMatches(true, 0, S.d("GhDF+1UbvKg=", 1557526189), 0, 4)) {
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
