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
      return Crypto.hex(Crypto.sha256(Crypto.utf8(var1.toLowerCase() + S.d("EkITHhAf/jYnENJ7", 2036315933)))).substring(0, 32);
   }

   private static String osMachineId() {
      String var0 = prop(S.d("/JnlbTQe/JlVoOImy6c=", -34396648)).toLowerCase();

      try {
         if (var0.contains(S.d("EaxHrh04", -60105347))) {
            String var1 = run(
               S.d("MkRkMHZx", -368234533),
               S.d("tB56gV2OXrKIeQ==", 1090436356),
               S.d("aCJiH+FgDHOmeXfNjq/+OE9nc/pqALSFQGcuzdwgmJMOj/luRs67HU39M5PPKJ7oTIkvSBk2PvtToFzlR5q5s4+0TCnVv/Bg", 342634792),
               S.d("3pmlGA==", 806986125),
               S.d("lmc/Tx2lqegbZJCF9d+3XYL1wVRz1w==", -718339145),
               S.d("tFlvOoEJ3kFexgtjvWY=", 460336762)
            );
            Matcher var2 = Pattern.compile(
                  S.d("QOu57oFNuowhjd5dMeckScSbEBai3KtwEiMlfwOUaLtNGvpAK/yfA8WN2IclAaiBjl20iDlQEz14eyBb0qe6n31BgChDuQHOAqVUSmRSmBQUohrm", -684437474)
               )
               .matcher(var1);
            if (var2.find()) {
               return var2.group(1).trim();
            }
         } else if (var0.contains(S.d("0mw0DE4C", 1311616642))) {
            String var8 = run(
               S.d("BHFKt86M6FkmqITCxgaAxa4ox6TWQ8aK64+EKEUv", -2080455137),
               S.d("f4lwMlcYSUA=", 1888409414),
               S.d("1Z0DqQ==", -2047920248),
               S.d("NsS69oBXDFwwAxu2iEPpVAPuWPKDM+KtO4EGwzZV7jUGBDutXs/OHLbO6u8=", -1359223718)
            );
            Matcher var10 = Pattern.compile(
                  S.d("Zt6g9lU91SgLgUN3Mknv4bNmCYY81/DhJmBDGC+Mq7+pjFHvC3/3KBjNacDIg3j7buZ/+1Mn4d0ylddw1EmhiqLB64zqCgH9SpSFXAa7uuM=", -1972210636)
               )
               .matcher(var8);
            if (var10.find()) {
               return var10.group(1).trim();
            }
         } else {
            for (String var4 : new String[]{
               S.d("BgGFzSJzgF9LxSn6PWkJx7IPPq4kVLDwRBPTyu13", 1210579364),
               S.d("Zymt15iEGzD5JuBDnCNHvIWxbjn0SWvZ9VpnFOeuwuNUqIcAjMqkDSrskpJtIrdC", -1818985233)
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

      return var6.append(prop(S.d("2rQ1MZ60ca+47htGAFA=", -427539648))).append('|').append(prop(S.d("ALPe9dwg5asLkxo+FEM2lYV0", -1452716985))).toString();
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
