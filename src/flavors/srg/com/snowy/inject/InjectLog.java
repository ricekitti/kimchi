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
      System.getProperty(S.d("WIZjafGNjvrUi25G2zN4mWLHe0r6+15Zk8MLug==", 1451957452), S.d("N8I=", 1806141201)),
      S.d("zipQqyQvcG1BAjdvN1Q2II9ZD+Pxm/O8rMj93N0n+nCnwg==", -329312312)
   );
   private static final SimpleDateFormat STAMP = new SimpleDateFormat(S.d("hhxdlfjSu74Z8mEKWwPXGS7MSXUqHoVi", -1693430404));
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
            S.d("X+9009wDIDs=", 1154247922),
            S.d("h/M6JOjwi2HJVtAGLRqwoCf+JtohAPlLMtG2G6DY+3V9Nw==", -914082754) + var2 + S.d("3X4=", 1166069883) + var0 + S.d("5jo=", 140996061) + var1
         );
      }
   }

   static synchronized void done(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(S.d("LD4z0AMRMHI=", -63754129), S.d("+O2lmGE4Kbx6KGTmiLV1vg5aIAApm4ol51w=", -693785600) + var1 + S.d("0ws=", -143811790) + var0);
         session = null;
      }
   }

   static synchronized void failed(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(
            S.d("xQiIdX0p", 467763481),
            S.d("XRz6ES3VCcunbm6qbILB2yhtLSJtqahIFU45WNmg", 930535679) + var1 + S.d("op4=", -639258394) + var0.replace('\r', ' ').replace('\n', ' ')
         );
         session = null;
      }
   }

   static void out(String var0) {
      System.out.println(var0);
      write(S.d("VreLS5S9YGQ=", -1192117098), var0);
   }

   static void err(String var0) {
      System.err.println(var0);
      write(S.d("6gitBvGe", -512122413), var0);
   }

   static void err(String var0, Throwable var1) {
      System.err.println(var0);
      var1.printStackTrace();
      StringWriter var2 = new StringWriter();
      var1.printStackTrace(new PrintWriter(var2));
      write(S.d("gHwTPrGO", -1334301606), var0 + System.lineSeparator() + var2);
   }

   private static synchronized void write(String var0, String var1) {
      FileWriter var2 = null;

      try {
         var2 = new FileWriter(FILE, true);
         var2.write(STAMP.format(new Date()) + S.d("fKePiw==", 417179913) + var0 + S.d("1GtlXA==", 772335736) + var1 + System.lineSeparator());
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
