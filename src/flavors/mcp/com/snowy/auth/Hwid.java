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
      return Crypto.hex(Crypto.sha256(Crypto.utf8(var1.toLowerCase() + S.d("mQ9U73ojzEjZhZwK", 2127756914)))).substring(0, 32);
   }

   private static String osMachineId() {
      String var0 = prop(S.d("PJyAAzhjQH1EkTgPNK8=", -1564605170)).toLowerCase();

      try {
         if (var0.contains(S.d("BOP/XHlk", -1177599084))) {
            String var1 = run(
               S.d("rCI+UbRG", -180271633),
               S.d("R28FeyhLHrqe+w==", -1989852166),
               S.d("EdknkGlHb9V5VCa7DQQ29vGhrtMCYTvXSY8flXdKR6qt4MJbGT6Tmj/WiCoH7w1lsRXazYYByi2XLV/3lHHWtWlXBZBhqS1x", 488871932),
               S.d("sxnX6A==", 2137596165),
               S.d("HLkndUoHz9cVqLxmCXYgRxgm2ObtWg==", 2085151697),
               S.d("uFWbNm1DZ5sG5fbtG1Q=", -435266050)
            );
            Matcher var2 = Pattern.compile(
                  S.d("zuFQ8xLqNmhy9GgZW/C8gAoQIoFHjjPEzYHQUwcgfDv2cxBQY8cMchW9N7DL3/5e8cgjlsxhK+gpeQb9IbolKTDrUrGYUyF8At6LbvpKdcvkLWQd", -85008650)
               )
               .matcher(var1);
            if (var2.find()) {
               return var2.group(1).trim();
            }
         } else if (var0.contains(S.d("MNw66P5f", 611589910))) {
            String var8 = run(
               S.d("N4o2pifTzPJGP5b1xrB+2l+MXX5A9yTTrt5pEvBc", -1201338247),
               S.d("7+iSdIdTG20=", -755172233),
               S.d("z6k7kA==", -1316148699),
               S.d("UXpVoMvABK8UFdMy6fxz9RugfcXJtA9TgrwkB5FV9pPUn7qY8xN/7Iu640o=", -78672474)
            );
            Matcher var10 = Pattern.compile(
                  S.d("G4Vv0NybtlfG3YUOv7hAoxyTfu01Yt8D5TaVIT52wLCcRRYePh1+dtvrZ79KlcikMDHM8TRGG4PQLio9nK7jFudZSALseM+gfk60NUKwIws=", -844582031)
               )
               .matcher(var8);
            if (var10.find()) {
               return var10.group(1).trim();
            }
         } else {
            for (String var4 : new String[]{
               S.d("j323+aAswQOKponHKt1OmM8+V15/c0D6FSoLnEWg", -1541598846), S.d("SXiLtr1+v6tETvPP08MrB5Tfnb2RD2YMbDsaXOjOUhk04d6s9nHx+gRwg7YrrZwb", 638328407)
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

      return var6.append(prop(S.d("yNS0Eey/Gl/VeypA1Ww=", -1045925481))).append('|').append(prop(S.d("/j9d8lOTN1j9qHYGlm6RtDVQ", 1919941558))).toString();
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
