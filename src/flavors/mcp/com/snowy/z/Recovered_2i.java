package com.snowy.z;

import com.snowy.inject.Names;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

final class Recovered_2i {
   static final int UP = 0;
   static final int DOWN = 1;
   static final int NORTH = 2;
   static final int SOUTH = 3;
   static final int WEST = 4;
   static final int EAST = 5;
   private static final float[] SHADE = new float[]{1.0F, 0.55F, 0.85F, 0.85F, 0.7F, 0.7F};
   private static final Map<Recovered_2i.Part, Map<String, Integer>> LISTS = new IdentityHashMap<>();
   private static final int LOOKS_PER_PART = 12;

   private Recovered_2i() {
   }

   static void render(Recovered_2i.Part var0, Recovered_2i.Painter var1) {
      render(var0, var1, false, var1.key());
   }

   static void shadow(float var0, float var1, float var2, float var3, float var4) {
      if (!(var4 <= 0.01F) && !(var3 <= 0.01F)) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.depthMask(false);
         Tessellator var5 = Tessellator.getInstance();
         WorldRenderer var6 = var5.getWorldRenderer();
         var6.begin(6, DefaultVertexFormats.POSITION_COLOR);
         var6.pos(var0, var1, var2).color(0, 0, 0, Math.round(var4 * 255.0F)).endVertex();

         for (int var7 = 0; var7 <= 20; var7++) {
            double var8 = (Math.PI * 2) * var7 / 20.0;
            var6.pos(var0 + Math.cos(var8) * var3, var1, var2 + Math.sin(var8) * var3).color(0, 0, 0, 0).endVertex();
         }

         var5.draw();
         GlStateManager.depthMask(true);
         GlStateManager.disableBlend();
      }
   }

   private static void render(Recovered_2i.Part var0, Recovered_2i.Painter var1, boolean var2, String var3) {
      boolean var4 = var2 || var0.ao;
      GlStateManager.pushMatrix();
      GlStateManager.translate(var0.px, var0.py, var0.pz);
      if (var0.scale != 1.0F || var0.sx != 1.0F || var0.sy != 1.0F || var0.sz != 1.0F) {
         GlStateManager.scale(var0.scale * var0.sx, var0.scale * var0.sy, var0.scale * var0.sz);
      }

      if (var0.rz != 0.0F) {
         GlStateManager.rotate(var0.rz, 0.0F, 0.0F, 1.0F);
      }

      if (var0.ry != 0.0F) {
         GlStateManager.rotate(var0.ry, 0.0F, 1.0F, 0.0F);
      }

      if (var0.rx != 0.0F) {
         GlStateManager.rotate(var0.rx, 1.0F, 0.0F, 0.0F);
      }

      if (!var0.boxes.isEmpty()) {
         boolean var5 = false;
         float var6 = 0.0F;
         float var7 = 0.0F;
         if (var0.glow) {
            try {
               var6 = OpenGlHelper.lastBrightnessX;
               var7 = OpenGlHelper.lastBrightnessY;
               OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
               var5 = true;
            } catch (Throwable var10) {
               var5 = false;
            }
         }

         if (var3 != null && !Names.isOrnitheRuntime()) {
            GlStateManager.callList(list(var0, var3, var1, var4));
         } else {
            boxes(var0, var1, var4);
         }

         if (var5) {
            try {
               OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var6, var7);
            } catch (Throwable var9) {
            }
         }
      }

      for (Recovered_2i.Part var12 : var0.children) {
         render(var12, var1, var4, var3);
      }

      GlStateManager.popMatrix();
   }

   private static void boxes(Recovered_2i.Part var0, Recovered_2i.Painter var1, boolean var2) {
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      var4.begin(7, DefaultVertexFormats.POSITION_COLOR);

      for (float[] var6 : var0.boxes) {
         box(var4, var0.name, var6, var1, var2);
      }

      var3.draw();
   }

   private static int list(Recovered_2i.Part var0, String var1, Recovered_2i.Painter var2, boolean var3) {
      Map var4 = LISTS.get(var0);
      if (var4 == null) {
         var4 = new HashMap();
         LISTS.put(var0, var4);
      }

      Integer var5 = (Integer)var4.get(var1);
      if (var5 == null) {
         if (var4.size() >= 12) {
            for (Integer var7 : var4.values()) {
               GLAllocation.deleteDisplayLists(var7);
            }

            var4.clear();
         }

         var5 = GLAllocation.generateDisplayLists(1);
         GL11.glNewList(var5, 4864);
         boxes(var0, var2, var3);
         GL11.glEndList();
         var4.put(var1, var5);
      }

      return var5;
   }

   private static int occluded(int var0, float var1) {
      if (var0 >>> 24 == 0) {
         return var0;
      }

      float var2 = 1.0F - 0.22F * var1 * var1;
      return var0 & 0xFF000000 | Math.round((var0 >> 16 & 0xFF) * var2) << 16 | Math.round((var0 >> 8 & 0xFF) * var2) << 8 | Math.round((var0 & 0xFF) * var2);
   }

   private static void box(WorldRenderer var0, String var1, float[] var2, Recovered_2i.Painter var3, boolean var4) {
      float var5 = var2[0];
      float var6 = var2[1];
      float var7 = var2[2];
      float var8 = var5 + var2[3];
      float var9 = var6 + var2[4];
      float var10 = var7 + var2[5];
      int var11 = cells(var2[3]);
      int var12 = cells(var2[4]);
      int var13 = cells(var2[5]);
      float var14 = var2[3] / var11;
      float var15 = var2[4] / var12;
      float var16 = var2[5] / var13;

      for (int var17 = 0; var17 < var11; var17++) {
         for (int var18 = 0; var18 < var13; var18++) {
            float var19 = var5 + var17 * var14;
            float var20 = var7 + var18 * var16;
            quadY(var0, var3.colour(var1, 0, var19 + var14 / 2.0F, var6, var20 + var16 / 2.0F), 0, var19, var19 + var14, var6, var20, var20 + var16);
            quadY(var0, var3.colour(var1, 1, var19 + var14 / 2.0F, var9, var20 + var16 / 2.0F), 1, var19, var19 + var14, var9, var20, var20 + var16);
         }
      }

      for (int var22 = 0; var22 < var11; var22++) {
         for (int var24 = 0; var24 < var12; var24++) {
            float var26 = var5 + var22 * var14;
            float var28 = var6 + var24 * var15;
            float var21 = var4 ? (var24 + 0.5F) / var12 : 0.0F;
            quadZ(
               var0,
               occluded(var3.colour(var1, 2, var26 + var14 / 2.0F, var28 + var15 / 2.0F, var7), var21),
               2,
               var26,
               var26 + var14,
               var28,
               var28 + var15,
               var7
            );
            quadZ(
               var0,
               occluded(var3.colour(var1, 3, var26 + var14 / 2.0F, var28 + var15 / 2.0F, var10), var21),
               3,
               var26,
               var26 + var14,
               var28,
               var28 + var15,
               var10
            );
         }
      }

      for (int var23 = 0; var23 < var13; var23++) {
         for (int var25 = 0; var25 < var12; var25++) {
            float var27 = var7 + var23 * var16;
            float var29 = var6 + var25 * var15;
            float var30 = var4 ? (var25 + 0.5F) / var12 : 0.0F;
            quadX(
               var0,
               occluded(var3.colour(var1, 4, var5, var29 + var15 / 2.0F, var27 + var16 / 2.0F), var30),
               4,
               var5,
               var29,
               var29 + var15,
               var27,
               var27 + var16
            );
            quadX(
               var0,
               occluded(var3.colour(var1, 5, var8, var29 + var15 / 2.0F, var27 + var16 / 2.0F), var30),
               5,
               var8,
               var29,
               var29 + var15,
               var27,
               var27 + var16
            );
         }
      }
   }

   private static int cells(float var0) {
      return Math.max(1, Math.round(var0));
   }

   private static void quadY(WorldRenderer var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      if (var1 >>> 24 != 0) {
         int[] var8 = shaded(var1, var2);
         vertex(var0, var3, var5, var6, var8);
         vertex(var0, var4, var5, var6, var8);
         vertex(var0, var4, var5, var7, var8);
         vertex(var0, var3, var5, var7, var8);
      }
   }

   private static void quadZ(WorldRenderer var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      if (var1 >>> 24 != 0) {
         int[] var8 = shaded(var1, var2);
         vertex(var0, var3, var5, var7, var8);
         vertex(var0, var4, var5, var7, var8);
         vertex(var0, var4, var6, var7, var8);
         vertex(var0, var3, var6, var7, var8);
      }
   }

   private static void quadX(WorldRenderer var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      if (var1 >>> 24 != 0) {
         int[] var8 = shaded(var1, var2);
         vertex(var0, var3, var4, var6, var8);
         vertex(var0, var3, var4, var7, var8);
         vertex(var0, var3, var5, var7, var8);
         vertex(var0, var3, var5, var6, var8);
      }
   }

   private static int[] shaded(int var0, int var1) {
      float var2 = SHADE[var1];
      return new int[]{Math.round((var0 >> 16 & 0xFF) * var2), Math.round((var0 >> 8 & 0xFF) * var2), Math.round((var0 & 0xFF) * var2), var0 >>> 24};
   }

   private static void vertex(WorldRenderer var0, float var1, float var2, float var3, int[] var4) {
      var0.pos(var1, var2, var3).color(var4[0], var4[1], var4[2], var4[3]).endVertex();
   }

   interface Painter {
      int colour(String var1, int var2, float var3, float var4, float var5);

      default String key() {
         return null;
      }
   }

   static final class Part {
      final String name;
      float px;
      float py;
      float pz;
      float rx;
      float ry;
      float rz;
      boolean glow;
      boolean ao;
      float scale = 1.0F;
      float sx = 1.0F;
      float sy = 1.0F;
      float sz = 1.0F;
      final List<float[]> boxes = new ArrayList<>();
      final List<Recovered_2i.Part> children = new ArrayList<>();

      Part(String var1, float var2, float var3, float var4) {
         this.name = var1;
         this.px = var2;
         this.py = var3;
         this.pz = var4;
      }

      Recovered_2i.Part box(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.boxes.add(new float[]{var1, var2, var3, var4, var5, var6});
         return this;
      }

      Recovered_2i.Part child(Recovered_2i.Part var1) {
         this.children.add(var1);
         return var1;
      }
   }
}
