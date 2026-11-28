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

final class Recovered_16 {
   static final String GAP = S.d("O9fpeJPkc8ku9A==", -1185650145);
   private static final int SIZE = 8;
   private static final FloatBuffer MODELVIEW = BufferUtils.createFloatBuffer(16);
   private static boolean captured;
   private static final int TEXTURE = 32;
   private static final Map<String, Integer> NAMES = new HashMap<>();
   private static final List<int[]> PENDING = new ArrayList<>();
   private static ResourceLocation texture;
   private static final String BUNDLED = S.d(
      "mcveOS56rwKKWrNO++1N+BuwtWdFrz0jG3qgEA5tIUCuYUKdloT9dA6TR644Lzq/jCLBpoeTDdcfpISIMNaKA+ku28+cLiz3OMbWHAV3U4csrO4uEEjCGLdMztCgvg==", -1802581469
   );
   private static final String[] LOGOS = new String[]{
      S.d("FwHOqlIo7k+DgYOFxQGjzHuj7MzH4yUhCLLKGFNi0gBmFVVJlGqqX7Y1Ne6mOyji6tA32muSjQGvrnef3QazUA==", 319175794),
      S.d("TlMhojntfD04d8PLz9rCgZH5HVoGXIxcHRoypXufhlMxxNUOa5nf/z1r3AWk2YZjFd0gGKm/vro3qYqv+tIsAw==", 1541497524),
      S.d("suw0zVSNSWtI4BBXebi+MHZjBGMplas+g97HyqSzl7EKdMOl7WS2nCHZe2CMdb0Hh3EdljxaIe6dt94NumMjwg==", 1612337827)
   };

   private Recovered_16() {
   }

   static String mark(String var0, int var1) {
      String var2 = S.d("OWgJ+t6OrUzX3A==", 1076137768) + var0;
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
         Minecraft.func_71410_x().func_110434_K().func_110577_a(texture());
         GL11.glPushMatrix();

         try {
            if (captured) {
               ((Buffer)MODELVIEW).rewind();
               GL11.glLoadMatrix(MODELVIEW);
            }

            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179098_w();
            GlStateManager.func_179140_f();
            GL11.glDisable(2896);
            GL11.glEnable(3553);
            GL11.glEnable(3042);

            for (int[] var1 : PENDING) {
               GlStateManager.func_179131_c((var1[2] >> 16 & 0xFF) / 255.0F, (var1[2] >> 8 & 0xFF) / 255.0F, (var1[2] & 0xFF) / 255.0F, 1.0F);
               Gui.func_146110_a(var1[0], var1[1], 0.0F, 0.0F, 8, 8, 8.0F, 8.0F);
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         } finally {
            GL11.glPopMatrix();
         }

         captured = false;
         PENDING.clear();
      }
   }

   private static BufferedImage lunarLogo() {
      File var0 = new File(
         System.getProperty(S.d("0r6qjqMC2oNSd2oshoOr9hPI", 1985301402)), S.d("7aV9OwoyuiO3nAXn63anzCLo5mw+aKpU3oo5bwDrYoPvZ/KhSBjM+Q==", 935298854)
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
            } else if (var8.equals(S.d("bW0Pkb/Z8+NL2ZEGYpVBJRnS", 1511304925))
               || var8.startsWith(S.d("XNWY66aWQVDng8LSfgv2RG9+YwYx4OOa", 2042169151)) && var8.endsWith(S.d("66Nm37fokFM=", 391300939))) {
               var1.add(var7);
            }
         }
      }
   }

   private static ResourceLocation texture() {
      if (texture == null) {
         BufferedImage var0 = null;

         try (InputStream var1 = Recovered_16.class
               .getResourceAsStream(
                  S.d(
                     "tfYxwsE6aK+L5n9693tXmkHBE7yp6sB8c88Cx+wZS8gjoEwaw0tQDx83wr2FZ9mfdBRzsmZWUuEB2Sj+5VP198MMvCbF4YEa5a0/oF/8MSk0/GlUfG3LWMw4tDmyOw==",
                     -876547193
                  )
               )) {
            var0 = var1 != null ? ImageIO.read(var1) : null;
         } catch (Throwable var16) {
            u.LOG.debug(S.d("VKJlxSQr9ZFLNaWtholgw2lzgxo2mG4jqtlc55V4Vul/HgQ+b1SJP8yJi/88pNhJlObUTYLK+CBeVf5Fjfd3RO6Rsg67M4+Abfs=", -795322307), var16);
         }

         try {
            if (var0 == null) {
               var0 = lunarLogo();
            }
         } catch (Throwable var12) {
            u.LOG.debug(S.d("z3/PkXnpiIDv9ezEinGCLId2VwdG8Hg3iaHupQK+IGrc6JaYl4Zx8agVdvu3bFcLbjabXpqo", 973228009), var12);
         }

         if (var0 != null) {
            texture = Minecraft.func_71410_x()
               .func_110434_K()
               .func_110578_a(S.d("gTRWD66EekxVEpK9t8vLf1Cr0VgsXfvkkbVG7eDB0Zo=", 946005113), new DynamicTexture(var0));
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
         texture = Minecraft.func_71410_x()
            .func_110434_K()
            .func_110578_a(S.d("t10vuwGqlI2zZ5s7BbB2AazAsFzv5SdUzlRiw2sDtvc=", 2097336361), new DynamicTexture(var17));
      }

      return texture;
   }
}
