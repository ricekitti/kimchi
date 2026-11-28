package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

final class InjectLog {
   private static final File FILE = new File(
      System.getProperty(S.d("01k8/H09J6hANAbfzLVD3J4O+n4u89U6QWZVkA==", -1673015323), S.d("I80=", -1706676026)),
      S.d("Nbd8AYii2kvY4ILqkGLQLlgEqY6SbJQch6YkZZmSoKeLfA==", 1870036918)
   );
   private static final SimpleDateFormat STAMP = new SimpleDateFormat(S.d("e4uBoU9m2fp7F9TxtVeypQEHorR4H7Bu", -1851851106));
   private static volatile String session;
   private static int lastPercent = -1;

   private InjectLog() {
   }

   static String path() {
      return FILE.getAbsolutePath();
   }

   static File file() {
      return FILE;
   }

   static synchronized void session(String var0) {
      session = var0 != null && !var0.trim().isEmpty() ? var0.trim() : null;
      lastPercent = -1;
   }

   static synchronized void progress(int var0, String var1) {
      String var2 = session;
      if (var2 != null && var0 > lastPercent) {
         lastPercent = var0;
         write(
            S.d("V0h1z1W9uDI=", -1406626322),
            S.d("n2ZZ3QXL1sO+7+HPdM5vjdbkYqMu0gKdDQb4n3TbuItxeQ==", 2040843383) + var2 + S.d("32o=", -441614350) + var0 + S.d("oyw=", -947706628) + var1
         );
      }
   }

   static synchronized void done(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(S.d("u7koTnnIKqs=", 1475620701), S.d("MycBwOLzAOX+GYCbLxzGbapLBXVZgALtFjE=", 112902006) + var1 + S.d("CP8=", 92091284) + var0);
         session = null;
      }
   }

   static synchronized void failed(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(
            S.d("jdFoW5BE", -603899824),
            S.d("okheb9u7jGtkGqsNAaVOx/FfoXgzWS8H6x0HlLRy", -921112683) + var1 + S.d("f2w=", 951701337) + var0.replace('\r', ' ').replace('\n', ' ')
         );
         session = null;
      }
   }

   static void out(String var0) {
      System.out.println(var0);
      write(S.d("DQVehNFDdfY=", 196680998), var0);
   }

   static void err(String var0) {
      System.err.println(var0);
      write(S.d("A2PDAc/A", -1890897112), var0);
   }

   static void err(String var0, Throwable var1) {
      System.err.println(var0);
      var1.printStackTrace();
      StringWriter var2 = new StringWriter();
      var1.printStackTrace(new PrintWriter(var2));
      write(S.d("VkIqDl1i", 642476037), var0 + System.lineSeparator() + var2);
   }

   private static synchronized void write(String var0, String var1) {
      FileWriter var2 = null;

      try {
         var2 = new FileWriter(FILE, true);
         var2.write(STAMP.format(new Date()) + S.d("c3qgRQ==", -165818056) + var0 + S.d("8mGSOA==", -1860255281) + var1 + System.lineSeparator());
      } catch (Throwable var12) {
      } finally {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var11) {
            }
         }
      }
   }
}
