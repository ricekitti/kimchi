package com.snowy.util.font;

import com.snowy.auth.S;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public final class Fonts {
   public static final String MINECRAFT = S.d("BDcvvh1n0U9etmfAALRD70IR", 415222309);
   public static final String POPPINS = S.d("qPpE7CMv3xSp0OqfQO4=", 1322319229);
   public static final String PIXEL = S.d("1dPs56B7ksjJpA==", 356709366);
   public static final String CAMBRIA = S.d("ymC4Idn+G1tFW6UWFr0=", -1986960099);
   public static final String[] NAMES = new String[]{
      S.d("VUwsm7EaXJiL3OyxuJFWviCc", 678022741),
      S.d("j+38EhQCpJP5q/gDNuc=", -190748849),
      S.d("/yXMQSAskVprjg==", -423007566),
      S.d("wJeZFAh+n4u6lZcqim4=", 1199253184)
   };
   private static final String[][] SHIPPED = new String[][]{
      {S.d("y13y/aoHoXjq2T4kAJI=", -2087487929), S.d("vlautS27Puz2IctSIRF+ee7F7BEBuniW04xHPUNCgOwYxowoNAIYWA==", -383855238)},
      {S.d("dGJm4vTVeOOt2HIpm351cxw/h316WU0G", 1003070419), S.d("qPqd8cDfpQy32O0n6d+z1vnBtw7tlX8zXYeN2Wrm6Nk=", -2131996725)},
      {S.d("yBz8w7ozN214Xg==", -187560292), S.d("1nTdmRUcnF4abTlPPH+hHQ2t2qtPAvn83UdCm90IR7g=", 1828172898)},
      {S.d("usBHKAo0n2KN1wfpRwWJzgkO+ec=", -1062953683), S.d("HUaIMhWShIPgSTVdC+BEd90WKXQ/MLHFXPLa35PpOAk=", -891577980)}
   };
   private static final Map<String, FontRenderer> MADE = new HashMap<>();
   private static Set<String> installed;

   private Fonts() {
   }

   public static FontRenderer get(String var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && !S.d("27km7gFcqpI8w6w2R1OWovve", -1634614136).equals(var0)) {
         FontRenderer var2 = MADE.get(var0);
         if (var2 != null) {
            return var2;
         }

         Font var3 = shipped(var0);
         if (var3 != null) {
            var2 = new SmoothFont(SmoothFont.sized(var3));
         } else {
            if (!isInstalled(var0)) {
               return var1.fontRendererObj;
            }

            var2 = new SmoothFont(SmoothFont.sized(var0));
         }

         MADE.put(var0, var2);
         return var2;
      } else {
         return var1.fontRendererObj;
      }
   }

   public static FontRenderer heading(String var0) {
      return var0 != null && shippedFile(var0 + S.d("Ox3sAZIXQrGiOQ==", 444178584)) != null ? get(var0 + S.d("fBE5DPpMBJkiKw==", 1402552867)) : get(var0);
   }

   private static String shippedFile(String var0) {
      for (String[] var4 : SHIPPED) {
         if (var4[0].equals(var0)) {
            return var4[1];
         }
      }

      return null;
   }

   private static Font shipped(String var0) {
      String var1 = shippedFile(var0);
      if (var1 == null) {
         return null;
      }

      InputStream var2 = Fonts.class.getResourceAsStream(S.d("QhuRy7QGgWfvVADo8qpavmPo4RPdsAWLwIroACuqQrnxWgsz/ZMU5Q==", -1375948461) + var1);
      if (var2 == null) {
         return null;
      }

      try {
         Font var3 = Font.createFont(0, var2);
         return var0.equals(S.d("WZxLSWjk0ZAJtF6vLR2TN1XqZoQ=", -1066013266)) ? var3.deriveFont(1) : var3;
      } catch (Exception var14) {
         return null;
      } finally {
         try {
            var2.close();
         } catch (IOException var13) {
         }
      }
   }

   private static boolean isInstalled(String var0) {
      if (installed == null) {
         installed = new HashSet<>();

         try {
            for (String var4 : GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()) {
               installed.add(var4.toLowerCase(Locale.ROOT));
            }
         } catch (Throwable var5) {
         }
      }

      return installed.contains(var0.toLowerCase(Locale.ROOT));
   }

   public static boolean available(String var0) {
      return S.d("hCQa6Yg3mO62652TOXmJBKta", -624078921).equals(var0) || shippedFile(var0) != null || isInstalled(var0);
   }
}
