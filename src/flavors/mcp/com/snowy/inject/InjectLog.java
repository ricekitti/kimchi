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
      System.getProperty(S.d("Mpt1b4PiRe3GqH3aD6O+7eJ01127V2+TqV/l+Q==", 780046292), S.d("LUs=", -2006500925)),
      S.d("v1OSUgtxSoxcTtl/skIIDqayd0CJZgOEoAFHY6omLUUzGg==", -1482226170)
   );
   private static final SimpleDateFormat STAMP = new SimpleDateFormat(S.d("sh2GdQf68BfvA5/wb/2rjpzdXJEr6Bny", -1168022532));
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
            S.d("VuKpO5vUuJw=", -1590191599),
            S.d("RwfBTtG1DN3TQYxoC4acK4DJlZQjG3rImCICbb1mBjVi5g==", 280902593) + var2 + S.d("5eg=", 1028989530) + var0 + S.d("GLI=", -704680954) + var1
         );
      }
   }

   static synchronized void done(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(S.d("IItkkN/4BU8=", 550524265), S.d("DeE5jg6/Hy0QH20F7QIrZWZbbDYwNP5xBnI=", 301847117) + var1 + S.d("jo8=", -775756244) + var0);
         session = null;
      }
   }

   static synchronized void failed(String var0) {
      String var1 = session;
      if (var1 != null) {
         write(
            S.d("LdfMvBA3", 694413092),
            S.d("nqdBZ3uQTQ3s10m9uhQ2aWIguh2RmRWzO3ywUTWU", 377104736) + var1 + S.d("lHA=", -1289837496) + var0.replace('\r', ' ').replace('\n', ' ')
         );
         session = null;
      }
   }

   static void out(String var0) {
      System.out.println(var0);
      write(S.d("GGXGbUBvo0w=", -1208846979), var0);
   }

   static void err(String var0) {
      System.err.println(var0);
      write(S.d("vxBy/GvB", 849818637), var0);
   }

   static void err(String var0, Throwable var1) {
      System.err.println(var0);
      var1.printStackTrace();
      StringWriter var2 = new StringWriter();
      var1.printStackTrace(new PrintWriter(var2));
      write(S.d("dDo7m70A", -1367564548), var0 + System.lineSeparator() + var2);
   }

   private static synchronized void write(String var0, String var1) {
      FileWriter var2 = null;

      try {
         var2 = new FileWriter(FILE, true);
         var2.write(STAMP.format(new Date()) + S.d("J6DzNw==", -1485684113) + var0 + S.d("M1+ROw==", -2052802364) + var1 + System.lineSeparator());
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
