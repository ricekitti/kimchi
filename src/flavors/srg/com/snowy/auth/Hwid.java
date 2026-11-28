package com.snowy.auth;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Hwid {
   private static volatile String cached;

   private Hwid() {
   }

   public static String get() {
      String var0 = cached;
      if (var0 == null) {
         cached = var0 = compute();
      }

      return var0;
   }

   private static String compute() {
      String var0 = osMachineId();
      String var1 = var0 != null && !var0.isEmpty() ? var0 : macBasis();
      return Crypto.hex(Crypto.sha256(Crypto.utf8(var1.toLowerCase() + S.d("Cv6Pn+ti5H4SA2iV", -328124238)))).substring(0, 32);
   }

   private static String osMachineId() {
      String var0 = prop(S.d("0ISukpYKC0K0Xuysp9o=", 256377187)).toLowerCase();

      try {
         if (var0.contains(S.d("ZJ4y3G9h", -1848699571))) {
            String var1 = run(
               S.d("ZIHp24sI", 81505203),
               S.d("JRo54t1Hj78ZHQ==", 1130914604),
               S.d("kAfZyEu+LCpIOb4V0zXtPM30/S5dI0OjV8NZAcJLlPri/xVT4S03A/eJpujYGJ1g7+sbE4OfEIgsWm9OJJRTL53XtcOz0mZs", -1143495319),
               S.d("EopeOQ==", -1280836050),
               S.d("C0OPhBOhSb1BvXs6EbRRWhkhDRZPvA==", 424223012),
               S.d("zQ5bJ/jVbAXJlOX0/vw=", 518702830)
            );
            Matcher var2 = Pattern.compile(
                  S.d("VKExvbSXhh36cEuk2+LLF+yyutmMr5XtTsF+TOgAyrEYfGvBrkpNn1zqCs1uLg5lWeOp2UtPzFzCpB788YGHsGw6lS1MwCVsHV9ZwkHOzWY95lNU", 1698127342)
               )
               .matcher(var1);
            if (var2.find()) {
               return var2.group(1).trim();
            }
         } else if (var0.contains(S.d("pZWT3cCx", 128603413))) {
            String var8 = run(
               S.d("7FqwSuU1lv3k9xVi21qAJ7Is6nXQS3GrLBGEdk0Y", -824166768),
               S.d("gQ/sN8oBcbE=", -1160552475),
               S.d("y9IN4w==", -606831305),
               S.d("W/fzs8MhOrW+I0jeoZcT9a3h5TtopV2XivGNPYSh5FH21d4NT3uPNwvNpn8=", 210247209)
            );
            Matcher var10 = Pattern.compile(
                  S.d("WGIPRWnox69V2lQLVupeTMmcGbKWPTt7Lt2c+8y34WEBTRdCWklwY4oiqyOZ1gohebc+D+pop42HLoEU5V3yi9MI4fypXzaWXciEAdWFePc=", 146395486)
               )
               .matcher(var8);
            if (var10.find()) {
               return var10.group(1).trim();
            }
         } else {
            for (String var4 : new String[]{
               S.d("moNLic/Ze9fwbXPf2xTtjmasU8NPt1oMmojFl6it", 1765074667), S.d("Qz3McFrUBMUAats9v/Qm/OC+l8yzVvRposuPMUoupgsjq8UBBdq0MT1ohwg76Q/5", 1049796947)
            }) {
               File var5 = new File(var4);
               if (var5.isFile()) {
                  String var6 = new String(Files.readAllBytes(var5.toPath()), Crypto.UTF8).trim();
                  if (!var6.isEmpty()) {
                     return var6;
                  }
               }
            }
         }
      } catch (Throwable var7) {
      }

      return null;
   }

   private static String macBasis() {
      ArrayList var0 = new ArrayList();

      try {
         Enumeration var1 = NetworkInterface.getNetworkInterfaces();

         while (var1 != null && var1.hasMoreElements()) {
            NetworkInterface var2 = (NetworkInterface)var1.nextElement();

            try {
               byte[] var3 = var2.getHardwareAddress();
               if (var3 != null && var3.length == 6 && !allZero(var3) && (var3[0] & 2) == 0) {
                  var0.add(Crypto.hex(var3));
               }
            } catch (Throwable var4) {
            }
         }
      } catch (Throwable var5) {
      }

      Collections.sort(var0);
      StringBuilder var6 = new StringBuilder();

      for (String var8 : var0) {
         var6.append(var8).append('|');
      }

      return var6.append(prop(S.d("EqcKjdVbbJzami8Fsws=", 1380531867))).append('|').append(prop(S.d("qtIRcgokH3FNrzIAGGTtkhpd", -861807149))).toString();
   }

   private static String run(String... var0) throws Exception {
      Process var1 = new ProcessBuilder(var0).redirectErrorStream(true).start();
      StringBuilder var2 = new StringBuilder();
      BufferedReader var3 = new BufferedReader(new InputStreamReader(var1.getInputStream(), Crypto.UTF8));

      String var4;
      while ((var4 = var3.readLine()) != null) {
         var2.append(var4).append('\n');
      }

      var1.waitFor();
      return var2.toString();
   }

   private static boolean allZero(byte[] var0) {
      for (byte var4 : var0) {
         if (var4 != 0) {
            return false;
         }
      }

      return true;
   }

   private static String prop(String var0) {
      try {
         String var1 = System.getProperty(var0);
         return var1 == null ? "" : var1;
      } catch (Throwable var2) {
         return "";
      }
   }
}
