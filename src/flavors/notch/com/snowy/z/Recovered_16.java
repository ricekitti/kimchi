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
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

final class Recovered_16 {
   static final String GAP = S.d("TBRbWQYZW9/Jdg==", 234003704);
   private static final int SIZE = 8;
   private static final FloatBuffer MODELVIEW = BufferUtils.createFloatBuffer(16);
   private static boolean captured;
   private static final int TEXTURE = 32;
   private static final Map<String, Integer> NAMES = new HashMap<>();
   private static final List<int[]> PENDING = new ArrayList<>();
   private static jy texture;
   private static final String BUNDLED = S.d(
      "sUzUJtcY3RQftm4oP/AM+Qi+rJ6B8YuApqNScdHZ69Z+ifj+Ncv+fLL6bw+xFej2NNz2UeU3pEotdQedL638p0Bn9u41WSay06OCLRaDhtHVlqmp3EZWFndrInhuFQ==", -285854778
   );
   private static final String[] LOGOS = new String[]{
      S.d("/P8+9nqDGv6rSsH0pnKKFyqstVAqGrC/Jg0GnzZpvKXd8eZdRb1BnR6gODGa2WhK5hqH616gzXPXL3EaLzaT2g==", 230113621),
      S.d("5weJKW+X0EmP966qd1ZtnLB8GAeUiLLRWy4iT1BkvQxTNTwMgVnQ+M8kq3nIpOHcJty8eORxqQC0oIHC4ULaKA==", -1622926059),
      S.d("uv/vNBOoW2J3N71iEuTVvD+r3rHfDbq+A9VfJHJ26qp9x7/zvKE0eFIWO1zitLktX5bmbLlicOCKhi0DQGe++Q==", -213360873)
   };

   private Recovered_16() {
   }

   static String mark(String var0, int var1) {
      String var2 = S.d("hZ3PBlIappWZxw==", 231380215) + var0;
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
         ave.A().P().a(texture());
         GL11.glPushMatrix();

         try {
            if (captured) {
               ((Buffer)MODELVIEW).rewind();
               GL11.glLoadMatrix(MODELVIEW);
            }

            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.w();
            bfl.f();
            GL11.glDisable(2896);
            GL11.glEnable(3553);
            GL11.glEnable(3042);

            for (int[] var1 : PENDING) {
               bfl.c((var1[2] >> 16 & 0xFF) / 255.0F, (var1[2] >> 8 & 0xFF) / 255.0F, (var1[2] & 0xFF) / 255.0F, 1.0F);
               avp.a(var1[0], var1[1], 0.0F, 0.0F, 8, 8, 8.0F, 8.0F);
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         } finally {
            GL11.glPopMatrix();
         }

         captured = false;
         PENDING.clear();
      }
   }

   private static BufferedImage lunarLogo() {
      File var0 = new File(
         System.getProperty(S.d("EyuzBDnoXTkngGnKPXBLUQP7", 364807596)), S.d("bdkvVyZ26rU2TR29gxTX1h9moRuDapE1fGVm7dZ0ar890uWzLDSkRw==", -1612227312)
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
            } else if (var8.equals(S.d("w57wRdsc8xaEfSG0XuxCiRW2", 2121839526))
               || var8.startsWith(S.d("/8ASQyA4oDo+Lf8RdwNNitMU6tyz4VUL", 191005091)) && var8.endsWith(S.d("gwAI6Ss6dNo=", -1418016555))) {
               var1.add(var7);
            }
         }
      }
   }

   private static jy texture() {
      if (texture == null) {
         BufferedImage var0 = null;

         try (InputStream var1 = Recovered_16.class
               .getResourceAsStream(
                  S.d(
                     "uxbvcBy9GcXwYKnEwL/aa5pEIs59Kolp9Rz6pM6U6fnzQkj55dqRHPKgmTSTxXahr3MPgUbw9gko4+pTsxm3Rz6Fqc8s1kDNKJaeZG/44ROkWgZlIviSBohZRgW7tQ==",
                     -1332064073
                  )
               )) {
            var0 = var1 != null ? ImageIO.read(var1) : null;
         } catch (Throwable var16) {
            v.LOG.debug(S.d("WoZwxFT42TqVtTi6/vB+MNcw0E1OfiksEO6zNVn1j+Z6ji6uQ21G1tivys7v0eTEGTB3UpH9TXsiNfo3ZcuAHoFxXelT1lM3EyQ=", -671185808), var16);
         }

         try {
            if (var0 == null) {
               var0 = lunarLogo();
            }
         } catch (Throwable var12) {
            v.LOG.debug(S.d("2K8o+EgpFJpDVizJUD8LugxeULh1JrfdjVYUuQ6L58oK8JzXkWKsQyGO0XrYcF3ixJqTnT/l", 952170786), var12);
         }

         if (var0 != null) {
            texture = ave.A().P().a(S.d("1WTs94Rf9HMc17XfnvfCTwpsqC3hXup4jbtYLxPUuQo=", -1143169370), new blz(var0));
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
         texture = ave.A().P().a(S.d("vNT75ITO9drMx3ipQUWxj93BD0gHtPZ1HfMEKSKKzeQ=", 181503748), new blz(var17));
      }

      return texture;
   }
}
