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
   public static final String MINECRAFT = S.d("RHdEjL/0TBFhRwHEMUOEWdGp", 1003573903);
   public static final String POPPINS = S.d("tabj5PP6+NeZs8oCXsM=", -1820688578);
   public static final String PIXEL = S.d("6TyNzt3QKNSXnA==", -392763055);
   public static final String CAMBRIA = S.d("oOn46fDVkK+HDUNhk7E=", 495659780);
   public static final String[] NAMES = new String[]{
      S.d("bM5bpwNfmH2p6nBdYWJ6G1WV", -2027518790),
      S.d("Wh3nAfz4dhDfgpadEco=", -164778498),
      S.d("qccphmMalM/iiw==", 1229228996),
      S.d("cMiJe+xYXyy5y30AlYQ=", -967579428)
   };
   private static final String[][] SHIPPED = new String[][]{
      {S.d("0FyG9xN7cngv1hoTgoM=", -1770772032), S.d("T9u0NYsfdhVxEAU1QtJQQArfLd5zk2ACcplRyNXAbeXJtcxgBskujg==", 466562523)},
      {S.d("nYfnKqr5jBBdRFnz97cMkY3EsT7Kb3q2", -2034367290), S.d("RX/GM6Qf1lLBKxGTnG1QqjcSbN6xqZMNscdq8NzYNp8=", -867183344)},
      {S.d("AoA8Mr7B6xxSHg==", 508338643), S.d("j1mR8j84HLar14mTHQT+iR1Zxwrpy99bBgZXy+anIhY=", 595034023)},
      {S.d("XvPj7GTXDBdLcwdPvNQPdtUjzyU=", 970546553), S.d("ElfkIXQMGcaNfNTWtg0rjU10EDlq4Z1C+fGYmEkxyXc=", 37825238)}
   };
   private static final Map<String, FontRenderer> MADE = new HashMap<>();
   private static Set<String> installed;

   private Fonts() {
   }

   public static FontRenderer get(String var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && !S.d("Wl7gyeNzRWhCzKC829FmJs5H", 484187630).equals(var0)) {
         FontRenderer var2 = MADE.get(var0);
         if (var2 != null) {
            return var2;
         }

         Font var3 = shipped(var0);
         if (var3 != null) {
            var2 = new SmoothFont(SmoothFont.sized(var3));
         } else {
            if (!isInstalled(var0)) {
               return var1.field_71466_p;
            }

            var2 = new SmoothFont(SmoothFont.sized(var0));
         }

         MADE.put(var0, var2);
         return var2;
      } else {
         return var1.field_71466_p;
      }
   }

   public static FontRenderer heading(String var0) {
      return var0 != null && shippedFile(var0 + S.d("bJeNuGJEuPpmiA==", 366105523)) != null ? get(var0 + S.d("V0EG8IEeq+76AA==", -1576075152)) : get(var0);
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

      InputStream var2 = Fonts.class.getResourceAsStream(S.d("8YpV0L8VxKKlj9hYVFDG5g8JCHNk125dLxHYhZH0pKdSvBvVUCmscQ==", -1977431547) + var1);
      if (var2 == null) {
         return null;
      }

      try {
         Font var3 = Font.createFont(0, var2);
         return var0.equals(S.d("ef0apbXBOmFYTzqfd4uxokddzFo=", 247150741)) ? var3.deriveFont(1) : var3;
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
      return S.d("8o0VvGgTBLDiJmsVvKXtgf84", -247769932).equals(var0) || shippedFile(var0) != null || isInstalled(var0);
   }
}
