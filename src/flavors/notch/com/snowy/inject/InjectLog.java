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
      System.getProperty(S.d("mfegao/QengAJL1LjXLHYsr8U0PePE5BC8sggg==", 1987288253), S.d("cUA=", -2098902192)),
      S.d("oDkEUKPRPIwJ8z6O+RXI2suamOuJzjvQ5mJcpdkSBlqvUg==", -1908783076)
   );
   private static final SimpleDateFormat STAMP = new SimpleDateFormat(S.d("JI0eda8/r+6CEBngXldDMBF/lv/BjIYE", 525045717));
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
            S.d("qhKReLFt8Mg=", 692822862),
            S.d("U2KY/tjuXaKCGKricQ238bI6zJ/0MIqn5vPHsAtie7+Q0w==", 474401693) + var2 + S.d("T4Q=", -53010120) + var0 + S.d("fgI=", 599326422) + var1
         );
      }
   }

   static synchronized void done(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(S.d("T5+hhszIhJ4=", 517063732), S.d("Pq58KW947wg6Uvva6iySyowSD+vum62cKyk=", 498785535) + var1 + S.d("dUs=", 1287818369) + var0);
         session = null;
      }
   }

   static synchronized void failed(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(
            S.d("59oi+AkQ", 1692087697),
            S.d("puXHEhVeeAwpOANX3Sy5EzHWKOAzuR9305W49NU8", -1383794409) + var1 + S.d("dTY=", 122882450) + var0.replace('\r', ' ').replace('\n', ' ')
         );
         session = null;
      }
   }

   static void out(String var0) {
      System.out.println(var0);
      write(S.d("mRgHYYf6/Wc=", 2105095465), var0);
   }

   static void err(String var0) {
      System.err.println(var0);
      write(S.d("nOb44bLX", -1702580640), var0);
   }

   static void err(String var0, Throwable var1) {
      System.err.println(var0);
      var1.printStackTrace();
      StringWriter var2 = new StringWriter();
      var1.printStackTrace(new PrintWriter(var2));
      write(S.d("TMH+ZWuK", 770303843), var0 + System.lineSeparator() + var2);
   }

   private static synchronized void write(String var0, String var1) {
      FileWriter var2 = null;

      try {
         var2 = new FileWriter(FILE, true);
         var2.write(STAMP.format(new Date()) + S.d("kqQYgQ==", -802618817) + var0 + S.d("yd9ZUg==", -1759342586) + var1 + System.lineSeparator());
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
