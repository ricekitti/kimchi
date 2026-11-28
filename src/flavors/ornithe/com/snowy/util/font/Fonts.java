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
import net.minecraft.unmapped.C_23014920;

public final class Fonts {
   public static final String MINECRAFT = S.d("MEY42mpGyyKy78D/WZPTNYGL", 1208710299);
   public static final String POPPINS = S.d("/vW4VgEFlLvm41LvHDk=", -481024796);
   public static final String PIXEL = S.d("d/6QsSsk5U34gA==", -482907259);
   public static final String CAMBRIA = S.d("iTqDDln8Sqr6E5Ys+9s=", 232818951);
   public static final String[] NAMES = new String[]{
      S.d("XjBYE2fGb+hfJ+WTD08AoUEw", 1224084596),
      S.d("Zx5fJWhwoCXO2CIz3PQ=", 1094993856),
      S.d("sU+UmrsTmcKOGw==", -514107679),
      S.d("B0P//bJ1IP+oS5mDKo8=", 889337921)
   };
   private static final String[][] SHIPPED = new String[][]{
      {S.d("QDWy9pA87QQ0vJTZA08=", 2087244027), S.d("ZjDWQR2KZxvh8lb/SK+jF+In2uYF5gbLBwyK2fojT23UrEmpcLBCRQ==", -945471356)},
      {S.d("PDzUFsywDl8WE/k6JiYWRE6EytywtcFa", -2019853198), S.d("CLtlwvHGPLTMo0dKiYqV5p9W24ngsvzV1S1xYfDKwgk=", 1938719216)},
      {S.d("sQK+7jOQ+ymAxQ==", 92496437), S.d("R3ijm9ix26OuwngjEWK6XUVSpq9qGv6BqrfYylHrYXI=", 16216406)},
      {S.d("y9T6Y++YECek9j4flmuHNvmzQWI=", -243502157), S.d("MV+6RPl00CbB7J+j7YjJUum0FMTjZQqwtW+2lEyDdXA=", -396538060)}
   };
   private static final Map<String, C_23014920> MADE = new HashMap<>();
   private static Set<String> installed;

   private Fonts() {
   }

   public static C_23014920 get(String var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && !S.d("RK/tnHGNw8AqRLb68sbpmQoF", -2129355929).equals(var0)) {
         C_23014920 var2 = MADE.get(var0);
         if (var2 != null) {
            return var2;
         }

         Font var3 = shipped(var0);
         if (var3 != null) {
            var2 = new SmoothFont(SmoothFont.sized(var3));
         } else {
            if (!isInstalled(var0)) {
               return var1.f_21497584;
            }

            var2 = new SmoothFont(SmoothFont.sized(var0));
         }

         MADE.put(var0, var2);
         return var2;
      } else {
         return var1.f_21497584;
      }
   }

   public static C_23014920 heading(String var0) {
      return var0 != null && shippedFile(var0 + S.d("Z6Fxf8PYYXRg1g==", 533842504)) != null ? get(var0 + S.d("RpJ3LO5ttYqLqA==", 133295383)) : get(var0);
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

      InputStream var2 = Fonts.class.getResourceAsStream(S.d("PVOjEwxk1ntogl6ODiz/5WM2rA1xXQZFV3fnjE4/ku77k/Qzx2bAYw==", -1051440307) + var1);
      if (var2 == null) {
         return null;
      }

      try {
         Font var3 = Font.createFont(0, var2);
         return var0.equals(S.d("yRCOqA4EPepKNTlSK8RnZHSvfN0=", 1342304345)) ? var3.deriveFont(1) : var3;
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
      return S.d("5jjjYRpFgh7fV5WZEvu2R0wr", 404428449).equals(var0) || shippedFile(var0) != null || isInstalled(var0);
   }
}
