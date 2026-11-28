package com.snowy.gui.render;

import com.snowy.auth.S;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;
import org.lwjgl.opengl.GL11;

public final class Icons {
   private static final Map<String, jy> FOUND = new HashMap<>();
   private static final Set<String> MISSING = new HashSet<>();

   private Icons() {
   }

   public static boolean draw(String var0, float var1, float var2, float var3, int var4) {
      if (!bind(var0)) {
         return false;
      }

      int var5 = var4 >>> 24;
      if (var5 == 0) {
         var5 = 255;
      }

      bfl.c((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, var5 / 255.0F);
      bfx var6 = bfx.a();
      bfd var7 = var6.c();
      var7.a(7, bms.g);
      var7.b(var1, var2 + var3, 0.0).a(0.0, 1.0).d();
      var7.b(var1 + var3, var2 + var3, 0.0).a(1.0, 1.0).d();
      var7.b(var1 + var3, var2, 0.0).a(1.0, 0.0).d();
      var7.b(var1, var2, 0.0).a(0.0, 0.0).d();
      var6.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   public static boolean draw(String var0, float var1, float var2, float var3, int var4, int var5) {
      if (!bind(var0)) {
         return false;
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int var6 = var4 >>> 24;
      int var7 = var5 >>> 24;
      if (var6 == 0) {
         var6 = 255;
      }

      if (var7 == 0) {
         var7 = 255;
      }

      bfx var8 = bfx.a();
      bfd var9 = var8.c();
      var9.a(7, bms.i);
      var9.b(var1, var2 + var3, 0.0).a(0.0, 1.0).b(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7).d();
      var9.b(var1 + var3, var2 + var3, 0.0).a(1.0, 1.0).b(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7).d();
      var9.b(var1 + var3, var2, 0.0).a(1.0, 0.0).b(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).d();
      var9.b(var1, var2, 0.0).a(0.0, 0.0).b(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).d();
      var8.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   private static boolean bind(String var0) {
      jy var1 = resource(var0);
      if (var1 == null) {
         return false;
      }

      try {
         ave.A().P().a(var1);
      } catch (Throwable var3) {
         MISSING.add(slug(var0));
         return false;
      }

      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      bfl.w();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      return true;
   }

   private static jy resource(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = slug(var0);
      if (MISSING.contains(var1)) {
         return null;
      }

      jy var2 = FOUND.get(var1);
      if (var2 != null) {
         return var2;
      }

      InputStream var3 = Icons.class
         .getResourceAsStream(
            S.d("1LN0EdIDwiTawA5HHTcnTpgo+Rh2zuTWKrbtH0vPIO8Ijs6djz1OdRYTkxByhneSvBadad2/gAPBMQ==", 1218408883) + var1 + S.d("xcXj0ClEfug=", -168637909)
         );
      if (var3 == null) {
         MISSING.add(var1);
         return null;
      }

      BufferedImage var4;
      try {
         var4 = ImageIO.read(var3);
      } catch (Throwable var16) {
         MISSING.add(var1);
         return null;
      } finally {
         try {
            var3.close();
         } catch (IOException var15) {
         }
      }

      if (var4 == null) {
         MISSING.add(var1);
         return null;
      } else {
         blz var5 = new blz(var4);
         var2 = ave.A().P().a(S.d("To1gX1oF6AngvBh7MvVNv68WkOcXZA==", 379598699) + var1, var5);
         bfl.i(var5.b());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         FOUND.put(var1, var2);
         return var2;
      }
   }

   private static String slug(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll(S.d("f0rl51AZ3BbunaBdfyF58cls", -992897535), "");
   }

   public static void clearCache() {
      FOUND.clear();
      MISSING.clear();
   }
}
