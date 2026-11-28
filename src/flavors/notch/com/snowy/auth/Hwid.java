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
      return Crypto.hex(Crypto.sha256(Crypto.utf8(var1.toLowerCase() + S.d("7z4SDwc3TthGZNCC", 1033773081)))).substring(0, 32);
   }

   private static String osMachineId() {
      String var0 = prop(S.d("0wHRkI1dzxvY+dnucG0=", -834704487)).toLowerCase();

      try {
         if (var0.contains(S.d("2CGuerzq", 1399064165))) {
            String var1 = run(
               S.d("QZ9jEWd+", 1148580665),
               S.d("xyWFaQzcBKF5fA==", -1793470500),
               S.d("fEISP1RiJy3yzbgl2vMCCKwLDVZ8CvjphRgRZJVEVwON3SeZoSWeP00rdW01eTwXYXnTdM+Sc4GZypfKCIBm1qBToGoJIpYy", -122599491),
               S.d("/D1zOQ==", -849669737),
               S.d("r+yhxeyVTa+wVTvATUerz2/ARdZ/xg==", 774134118),
               S.d("klMk8uotFC4mb4TWhWY=", -1564749675)
            );
            Matcher var2 = Pattern.compile(
                  S.d("9dQco2ZEuR4UMzNjeSJbelJAeT289BGCzSm368A8k2+27agBimguY1QB4NkNQ0Cn7syOs7VE6QljcDJ8fqvSHJsYhkwjcIkINZRkHdSuZCJ7GbPr", -1471379402)
               )
               .matcher(var1);
            if (var2.find()) {
               return var2.group(1).trim();
            }
         } else if (var0.contains(S.d("v2rd+b5M", 878082182))) {
            String var8 = run(
               S.d("agk7yU6M0iY/oZL+QYpB+uVtwtfNr3YnANHnMWNh", -714082500),
               S.d("quUBtdEFJDQ=", -45736343),
               S.d("MWvdzQ==", -1558529423),
               S.d("pK/QozNEiwln0pUwOkcnAmEhL06yHvwkI3UGiigAQMmR59vgsNpMOAqep5A=", -916344179)
            );
            Matcher var10 = Pattern.compile(
                  S.d("E1C7v2buq7HzCTcRST4h1XdLwSurroXGozHICKmOAP2j0daH+yv2Qcb9dhW9lmTAFQ0vAz/FyuO+Y9iJLpL+P0TE6t39BsVkePID/kP1atI=", -1131577924)
               )
               .matcher(var8);
            if (var10.find()) {
               return var10.group(1).trim();
            }
         } else {
            for (String var4 : new String[]{
               S.d("02EOgZKPW5PJKya36mXmuXvIlctj893sExo/pO21", -2058104331),
               S.d("Gr2UVwQcdHX5KUcJli9SP+2gEgLRb6eRO/EPXi3KIhxuJHv7y8RrL5Fkt4CadibH", 2060581591)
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

      return var6.append(prop(S.d("0Nr0dH1pn8uNS+3ZA9c=", -79073991))).append('|').append(prop(S.d("vVFsCHmR0m7lEptn/8wjrEE8", -976863975))).toString();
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
