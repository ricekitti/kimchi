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

public final class Fonts {
   public static final String MINECRAFT = S.d("02RxLskgRQivOkGTFCFO5T94", 1374838609);
   public static final String POPPINS = S.d("itnpFNEaikjGj77jGbg=", -1272254511);
   public static final String PIXEL = S.d("ODtqCXBZrXUq7A==", -479645845);
   public static final String CAMBRIA = S.d("TcKLqREsDwpfME0b3fA=", -361985002);
   public static final String[] NAMES = new String[]{
      S.d("FDd0MrQXnuuPvICqq8MYEe1T", 1064024432),
      S.d("rLBCvCh9SSCY1ZWHfeY=", -838953179),
      S.d("KDh9pfZi2KpFRw==", 1729038811),
      S.d("gdVREULJ2GI86MOYNeQ=", -1542509125)
   };
   private static final String[][] SHIPPED = new String[][]{
      {S.d("bt9L+Nq3Q+Wl5LLp1XU=", 541451844), S.d("Mndcv64xBxEEA5E9bA0KZHVeLpaJb+ReDyj4Jvjxh00WgrXdq5VWpA==", 417845775)},
      {S.d("Ecgic8qEQtZC1QBmqX+TNMTxAEI/1sF2", -1766351905), S.d("WSCVRFCs9ben81IfWRM/FnzIcuUDfATCPOVwjZPJHCA=", 1096456792)},
      {S.d("irbbEVZkUo+NIw==", -1515629127), S.d("VGqpA4vKFvdDDtwJ03O6s8F3PTy76NKQ3xUqDf5HwH8=", 1949987372)},
      {S.d("0C06Ko3tcTrZk2epJwpVoiH5UzI=", 86519278), S.d("gZ5XmJ1j9FLJnQBWDnGFJWBvjDYm7tAhI5e5mefj1kA=", -1378418046)}
   };
   private static final Map<String, avn> MADE = new HashMap<>();
   private static Set<String> installed;

   private Fonts() {
   }

   public static avn get(String var0) {
      ave var1 = ave.A();
      if (var0 != null && !S.d("fmG4hKRmdNUNefTTr7P7PS9z", 1242146108).equals(var0)) {
         avn var2 = MADE.get(var0);
         if (var2 != null) {
            return var2;
         }

         Font var3 = shipped(var0);
         if (var3 != null) {
            var2 = new SmoothFont(SmoothFont.sized(var3));
         } else {
            if (!isInstalled(var0)) {
               return var1.k;
            }

            var2 = new SmoothFont(SmoothFont.sized(var0));
         }

         MADE.put(var0, var2);
         return var2;
      } else {
         return var1.k;
      }
   }

   public static avn heading(String var0) {
      return var0 != null && shippedFile(var0 + S.d("HObQQPZveJM5xA==", -2075300494)) != null ? get(var0 + S.d("IyO2PiK4pwl/sQ==", 1127472584)) : get(var0);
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

      InputStream var2 = Fonts.class.getResourceAsStream(S.d("n7YRm5coOgzwftb1nyd2w3OQH81rgg4A5m4ObJqtNYIP5bksbZVhnw==", 971436279) + var1);
      if (var2 == null) {
         return null;
      }

      try {
         Font var3 = Font.createFont(0, var2);
         return var0.equals(S.d("tt8L3/3g1dbClktLLpBU9w6xquE=", 371280185)) ? var3.deriveFont(1) : var3;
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
      return S.d("iB8dH/RLFjlBZ/pTLZXAiJlt", -1043065590).equals(var0) || shippedFile(var0) != null || isInstalled(var0);
   }
}
