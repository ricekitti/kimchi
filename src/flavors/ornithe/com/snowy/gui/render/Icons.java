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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_66554568;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class Icons {
   private static final Map<String, C_22168528> FOUND = new HashMap<>();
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

      C_37925375.m_64365553((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, var5 / 255.0F);
      C_96603444 var6 = C_96603444.m_23865043();
      C_93396801 var7 = var6.m_74061400();
      var7.m_90389466(7, C_90362304.f_42968381);
      var7.m_07150154(var1, var2 + var3, 0.0).m_37170459(0.0, 1.0).m_27858740();
      var7.m_07150154(var1 + var3, var2 + var3, 0.0).m_37170459(1.0, 1.0).m_27858740();
      var7.m_07150154(var1 + var3, var2, 0.0).m_37170459(1.0, 0.0).m_27858740();
      var7.m_07150154(var1, var2, 0.0).m_37170459(0.0, 0.0).m_27858740();
      var6.m_70070273();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   public static boolean draw(String var0, float var1, float var2, float var3, int var4, int var5) {
      if (!bind(var0)) {
         return false;
      }

      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      int var6 = var4 >>> 24;
      int var7 = var5 >>> 24;
      if (var6 == 0) {
         var6 = 255;
      }

      if (var7 == 0) {
         var7 = 255;
      }

      C_96603444 var8 = C_96603444.m_23865043();
      C_93396801 var9 = var8.m_74061400();
      var9.m_90389466(7, C_90362304.f_70949019);
      var9.m_07150154(var1, var2 + var3, 0.0).m_37170459(0.0, 1.0).m_78017585(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7).m_27858740();
      var9.m_07150154(var1 + var3, var2 + var3, 0.0).m_37170459(1.0, 1.0).m_78017585(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var7).m_27858740();
      var9.m_07150154(var1 + var3, var2, 0.0).m_37170459(1.0, 0.0).m_78017585(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).m_27858740();
      var9.m_07150154(var1, var2, 0.0).m_37170459(0.0, 0.0).m_78017585(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var6).m_27858740();
      var8.m_70070273();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      return true;
   }

   private static boolean bind(String var0) {
      C_22168528 var1 = resource(var0);
      if (var1 == null) {
         return false;
      }

      try {
         Minecraft.m_20213497().m_65924382().m_69671809(var1);
      } catch (Throwable var3) {
         MISSING.add(slug(var0));
         return false;
      }

      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      C_37925375.m_33736929();
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      return true;
   }

   private static C_22168528 resource(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = slug(var0);
      if (MISSING.contains(var1)) {
         return null;
      }

      C_22168528 var2 = FOUND.get(var1);
      if (var2 != null) {
         return var2;
      }

      InputStream var3 = Icons.class
         .getResourceAsStream(
            S.d("Yl/eww1+Nwc1G+/4hfp2oA/CKV3BQi+pNBJJxHKEPBpmOxvsSRs49Ziq6k3jaAGBMshJos+JUEWjMw==", 236256681) + var1 + S.d("HjAzx77OR3A=", -429284673)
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
         C_66554568 var5 = new C_66554568(var4);
         var2 = Minecraft.m_20213497().m_65924382().m_87114534(S.d("EPz3lIsh4A4olILJbXR1Psd5CMfJHw==", -2117858198) + var1, var5);
         C_37925375.m_20466433(var5.m_94041999());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         FOUND.put(var1, var2);
         return var2;
      }
   }

   private static String slug(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll(S.d("MoIVn2mTiapTORzR7uYqTb18", 2090634863), "");
   }

   public static void clearCache() {
      FOUND.clear();
      MISSING.clear();
   }
}
