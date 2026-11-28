package com.snowy.util.font;

import com.snowy.auth.S;
import com.snowy.util.GlCache;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_52500310;
import net.minecraft.unmapped.C_65593626;
import net.minecraft.unmapped.C_66554568;
import net.minecraft.unmapped.C_67935091;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class MinecraftGlow {
   private static final C_22168528 ASCII = new C_22168528(S.d("6EK7KqMPxGC8o/7l9I4KjNV1Y16tGW+NjZl/1q/4wY3/OrjJnQ6gHNoM4oMCeQ==", -1642405019));
   private static final float SIGMA = 1.1F;
   private static final float GAIN = 2.2F;
   private static C_66554568 sheet;
   private static int cell;
   private static int pad;
   private static boolean failed;
   private static boolean listening;

   private MinecraftGlow() {
   }

   public static boolean draw(C_23014920 var0, String var1, float var2, float var3, int var4) {
      if (var0 != null && !var0.m_04045367() && ready()) {
         float var5 = 8.0F / cell;
         int var6 = cell + pad * 2;
         float var7 = var6 * 16.0F;
         float var8 = var6 * var5;
         float var9 = pad * var5;
         boolean var10 = GlCache.alphaTest();
         C_37925375.m_34926523();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_33736929();
         C_37925375.m_20466433(sheet.m_94041999());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         C_37925375.m_64365553((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >>> 24) / 255.0F);
         C_96603444 var11 = C_96603444.m_23865043();
         C_93396801 var12 = var11.m_74061400();
         var12.m_90389466(7, C_90362304.f_42968381);
         float var13 = var2;

         for (int var14 = 0; var14 < var1.length(); var14++) {
            char var15 = var1.charAt(var14);
            if (var15 > ' ' && var15 < 127) {
               float var16 = var15 % 16 * var6 / var7;
               float var17 = var15 / 16 * var6 / var7;
               float var18 = var16 + var6 / var7;
               float var19 = var17 + var6 / var7;
               float var20 = var13 - var9;
               float var21 = var3 - var9;
               var12.m_07150154(var20, var21 + var8, 0.0).m_37170459(var16, var19).m_27858740();
               var12.m_07150154(var20 + var8, var21 + var8, 0.0).m_37170459(var18, var19).m_27858740();
               var12.m_07150154(var20 + var8, var21, 0.0).m_37170459(var18, var17).m_27858740();
               var12.m_07150154(var20, var21, 0.0).m_37170459(var16, var17).m_27858740();
            }

            var13 += var0.m_11668766(var15);
         }

         var11.m_70070273();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10) {
            C_37925375.m_65692258();
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean ready() {
      if (sheet != null) {
         return true;
      }

      if (failed) {
         return false;
      }

      Minecraft var0 = Minecraft.m_20213497();
      if (!listening && var0.m_11332062() instanceof C_67935091) {
         listening = true;
         ((C_67935091)var0.m_11332062()).m_53526000(new C_65593626() {
            public void m_94505059(C_52500310 var1) {
               if (MinecraftGlow.sheet != null) {
                  MinecraftGlow.sheet.m_39685013();
                  MinecraftGlow.sheet = null;
               }

               MinecraftGlow.failed = false;
            }
         });
      }

      try {
         InputStream var2 = var0.m_11332062().m_47960211(ASCII).m_96038928();

         BufferedImage var1;
         try {
            var1 = ImageIO.read(var2);
         } finally {
            var2.close();
         }

         sheet = new C_66554568(blur(var1));
         return true;
      } catch (Throwable var7) {
         failed = true;
         return false;
      }
   }

   private static BufferedImage blur(BufferedImage var0) {
      cell = Math.max(1, var0.getWidth() / 16);
      float var1 = 1.1F * cell / 8.0F;
      int var2 = (int)Math.ceil(var1 * 3.0F);
      pad = var2 + 1;
      int var3 = cell + pad * 2;
      int var4 = var3 * 16;
      float[] var5 = new float[var4 * var4];

      for (int var6 = 0; var6 < 16; var6++) {
         for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < cell; var8++) {
               for (int var9 = 0; var9 < cell; var9++) {
                  int var10 = var7 * cell + var9;
                  int var11 = var6 * cell + var8;
                  if (var10 < var0.getWidth() && var11 < var0.getHeight()) {
                     var5[(var6 * var3 + pad + var8) * var4 + var7 * var3 + pad + var9] = (var0.getRGB(var10, var11) >>> 24) / 255.0F;
                  }
               }
            }
         }
      }

      float[] var15 = new float[var2 * 2 + 1];
      float var16 = 0.0F;

      for (int var17 = -var2; var17 <= var2; var17++) {
         var15[var17 + var2] = (float)Math.exp(-(var17 * var17) / (2.0F * var1 * var1));
         var16 += var15[var17 + var2];
      }

      for (int var18 = 0; var18 < var15.length; var18++) {
         var15[var18] /= var16;
      }

      float[] var19 = new float[var4 * var4];

      for (int var20 = 0; var20 < var4; var20++) {
         for (int var22 = 0; var22 < var4; var22++) {
            float var24 = 0.0F;

            for (int var12 = -var2; var12 <= var2; var12++) {
               int var13 = var22 + var12;
               if (var13 >= 0 && var13 < var4) {
                  var24 += var5[var20 * var4 + var13] * var15[var12 + var2];
               }
            }

            var19[var20 * var4 + var22] = var24;
         }
      }

      BufferedImage var21 = new BufferedImage(var4, var4, 2);

      for (int var23 = 0; var23 < var4; var23++) {
         for (int var25 = 0; var25 < var4; var25++) {
            float var26 = 0.0F;

            for (int var27 = -var2; var27 <= var2; var27++) {
               int var14 = var23 + var27;
               if (var14 >= 0 && var14 < var4) {
                  var26 += var19[var14 * var4 + var25] * var15[var27 + var2];
               }
            }

            int var28 = Math.min(255, Math.round(var26 * 255.0F * 2.2F));
            var21.setRGB(var25, var23, var28 << 24 | 16777215);
         }
      }

      return var21;
   }
}
