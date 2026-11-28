package com.snowy.z;

import com.snowy.auth.S;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D.Float;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

final class Recovered_2m {
   static final String GAP = S.d("hujrTmAjaJhjJA==", -886903835);
   private static final int SIZE = 8;
   private static final FloatBuffer MODELVIEW = BufferUtils.createFloatBuffer(16);
   private static boolean captured;
   private static final int TEXTURE = 32;
   private static final Map<String, Integer> NAMES = new HashMap<>();
   private static final List<int[]> PENDING = new ArrayList<>();
   private static ResourceLocation texture;
   private static final String BUNDLED = S.d(
      "IAZCjH2C2DCwawPI8ye46wjxK5cPW9OFtKMCu5rgeInA78hGtJSj7d8fTWRIGBD5V6YDGJ5UzfMWdef0WbxvbtzsERrKWr5IU3WjxDX7zaCp+M36oMzzlXsygYKJ/g==", -23328739
   );
   private static final String[] LOGOS = new String[]{
      S.d("ub2m+TfEnpXzfZAVJNgIcszcQ6L0xuImeRnlZpyXoPqLA+XVUhNDW6wcpaWgXIfQqoUPadpvOrvNew/0I6OGqw==", -1830720356),
      S.d("+pvUDR8kETdOg5/AgrbnZXExnlSV3IXkDesfon4Ba5WQt//42WC4/08O4FN+2NGa3G31cLJbr+dfKVru6W63Nw==", 2083588742),
      S.d("drn8NEs44+b5siqoqv+uTgMq/qdUrZDUnmiWDQEPjrSyFUojHktFbaLHTxDIeh5ACx+IOTg4Vf7UJk8wNwpn2w==", -161639910)
   };

   private Recovered_2m() {
   }

   static String mark(String var0, int var1) {
      String var2 = S.d("vJhg3lvTiblDDQ==", 2116356520) + var0;
      NAMES.put(var2, var1);
      return var2;
   }

   static void beginFrame() {
      NAMES.clear();
      PENDING.clear();
   }

   static void drawn(String var0, float var1, float var2) {
      if (var0 != null && !NAMES.isEmpty()) {
         Integer var3 = NAMES.get(var0);
         if (var3 == null && var0.length() > 2 && var0.charAt(0) == 167) {
            var3 = NAMES.get(var0.substring(2));
         }

         if (var3 != null) {
            if (PENDING.isEmpty()) {
               ((Buffer)MODELVIEW).clear();
               GL11.glGetFloat(2982, MODELVIEW);
               captured = true;
            }

            PENDING.add(new int[]{Math.round(var1), Math.round(var2), var3});
         }
      }
   }

   static void drawPending() {
      if (!PENDING.isEmpty()) {
         Minecraft.getMinecraft().getTextureManager().bindTexture(texture());
         GL11.glPushMatrix();

         try {
            if (captured) {
               ((Buffer)MODELVIEW).rewind();
               GL11.glLoadMatrix(MODELVIEW);
            }

            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.enableTexture2D();
            GlStateManager.disableLighting();
            GL11.glDisable(2896);
            GL11.glEnable(3553);
            GL11.glEnable(3042);

            for (int[] var1 : PENDING) {
               GlStateManager.color((var1[2] >> 16 & 0xFF) / 255.0F, (var1[2] >> 8 & 0xFF) / 255.0F, (var1[2] & 0xFF) / 255.0F, 1.0F);
               Gui.drawModalRectWithCustomSizedTexture(var1[0], var1[1], 0.0F, 0.0F, 8, 8, 8.0F, 8.0F);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         } finally {
            GL11.glPopMatrix();
         }

         captured = false;
         PENDING.clear();
      }
   }

   private static BufferedImage lunarLogo() {
      File var0 = new File(
         System.getProperty(S.d("QqNllpBjPuNXKgWsMErHPXRb", -2125043819)), S.d("fUHjZgxDc4PEp0w2r81uzHSwco6Y6VcxzpEsK0QuS5lnadvgDwiFvw==", 118428557)
      );
      ArrayList var1 = new ArrayList();
      findJars(var0, var1, 0);

      for (String var5 : LOGOS) {
         for (File var7 : var1) {
            try (ZipFile var8 = new ZipFile(var7)) {
               ZipEntry var10 = var8.getEntry(var5);
               if (var10 != null) {
                  try (InputStream var11 = var8.getInputStream(var10)) {
                     BufferedImage var13 = ImageIO.read(var11);
                     if (var13 != null) {
                        return var13;
                     }
                  }
               }
            } catch (Exception var46) {
            }
         }
      }

      return null;
   }

   private static void findJars(File var0, List<File> var1, int var2) {
      File[] var3 = var0.listFiles();
      if (var3 != null && var2 <= 3) {
         for (File var7 : var3) {
            String var8 = var7.getName();
            if (var7.isDirectory()) {
               findJars(var7, var1, var2 + 1);
            } else if (var8.equals(S.d("Pv+ji6CSOY+Owtx+h7gWqf5f", 1811343705))
               || var8.startsWith(S.d("nNfz8KaDoAypXrssBK+3ZkJ1D5HNs/xA", -1570969761)) && var8.endsWith(S.d("2Iih8fQWmBk=", 690330846))) {
               var1.add(var7);
            }
         }
      }
   }

   private static ResourceLocation texture() {
      if (texture == null) {
         BufferedImage var0 = null;

         try (InputStream var1 = Recovered_2m.class
               .getResourceAsStream(
                  S.d(
                     "uU5Z3hZyNS/ESuCFNzxB/lW2wh9/Q2PZJTKle196VfmU5nm5NLgWaJGPWZEDqm/7IS+0Sn0Xj9ukTdpBB6+Ti0WQ6GbFwlUurzNf5WsH5PoHsysK6/GXNlLOcKpGuw==",
                     -1495105669
                  )
               )) {
            var0 = var1 != null ? ImageIO.read(var1) : null;
         } catch (Throwable var16) {
            Recovered_2p.LOG
               .debug(S.d("bbhN9lCV89tnBdIF5nQ2YdJmrPQuZ9GpUgg9jHTgNEeQ4GnAvrmXHQwK4W5kjWr+puAZSen1dSHiAxCKlJFvFFAuL9rDabhcjSI=", -1546143021), var16);
         }

         try {
            if (var0 == null) {
               var0 = lunarLogo();
            }
         } catch (Throwable var12) {
            Recovered_2p.LOG.debug(S.d("XCW/c4idGjh7azSHjCsX3WDOQsWaPRqxjvAclfNSnCtMhB/pP9TgSS79hL3v6rOnEwOVfa1Y", 640626195), var12);
         }

         if (var0 != null) {
            texture = Minecraft.getMinecraft()
               .getTextureManager()
               .getDynamicTextureLocation(S.d("Y73xsnfUUgpKvaWIag+jSvyfbrmqX7+AhHgLnYfbyho=", 1536135963), new DynamicTexture(var0));
            return texture;
         }

         BufferedImage var17 = new BufferedImage(32, 32, 2);
         Graphics2D var18 = var17.createGraphics();
         var18.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Area var3 = new Area(new Float(2.0F, 2.0F, 28.0F, 28.0F));
         var3.subtract(new Area(new Float(11.0F, -3.0F, 26.0F, 26.0F)));
         var18.setColor(Color.WHITE);
         var18.fill(var3);
         var18.dispose();
         texture = Minecraft.getMinecraft()
            .getTextureManager()
            .getDynamicTextureLocation(S.d("7DU0J7ybCEHK3VKgvm/osNMM9wXq7w63o9zlJFuGKOk=", -1402931503), new DynamicTexture(var17));
      }

      return texture;
   }
}
