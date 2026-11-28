package com.snowy.util;

import com.snowy.auth.S;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class CombatTrace {
   private static final long MAX_BYTES = 4194304L;
   private static volatile boolean on;
   private static final StringBuilder buffer = new StringBuilder();
   private static File file;
   private static long written;
   private static volatile int tick;

   private CombatTrace() {
   }

   public static boolean on() {
      return on;
   }

   public static synchronized File file() {
      return file;
   }

   public static synchronized boolean start(File var0, String var1) {
      if (on) {
         return true;
      }

      File var2 = new File(new File(var0, S.d("ZkXregOIUBntIA==", -810905768)), S.d("qFuAo4fK0ArES565", 431190033));
      if (!var2.isDirectory() && !var2.mkdirs()) {
         return false;
      }

      file = new File(
         var2,
         S.d("kP+6SwySZdehOZxwovlBC1yLlF8=", 814906501)
            + new SimpleDateFormat(S.d("qS1W1tidT4Ec5bGaKIGIVA+65z9ul2nCb3UksyCa", -1241055217)).format(new Date())
            + S.d("vI4MA4sjCR0=", -136806784)
      );
      written = 0L;
      buffer.setLength(0);
      buffer.append(var1).append('\n');
      on = true;
      flush();
      return on;
   }

   public static synchronized void stop() {
      if (on) {
         line(S.d("y7iOj7bj", -746139078));
         flush();
         on = false;
      }
   }

   public static synchronized void line(String var0) {
      if (on) {
         buffer.append(var0).append('\n');
      }
   }

   public static void setTick(int var0) {
      tick = var0;
   }

   public static void event(String var0) {
      if (on) {
         line(S.d("vcvqAg==", 1314243) + tick + S.d("rhg=", 1738949721) + var0);
      }
   }

   public static synchronized void flush() {
      if (on && buffer.length() != 0 && file != null) {
         byte[] var0 = buffer.toString().getBytes(StandardCharsets.UTF_8);
         buffer.setLength(0);
         OutputStreamWriter var1 = null;

         try {
            var1 = new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8);
            var1.write(new String(var0, StandardCharsets.UTF_8));
            written += var0.length;
            if (written > 4194304L) {
               var1.write(
                  S.d(
                     "/AzDeJyk9n7ioSPLSr95oDq7X679cmzCZ0Z3CC8jWIvoGrsbjp2hxy5s7k5NuflGvMs1Pzh6vWvxYJpHuPvs9SNCSBgUV5N4BQHiodX9M0gOcgwki6WiZrSHZ+o79u+Xj1EM4AEEpxrVD62xa2jTdZOh348=",
                     1137328873
                  )
               );
               on = false;
            }
         } catch (IOException var11) {
            on = false;
         } finally {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (IOException var10) {
               }
            }
         }
      }
   }

   public static String f2(double var0) {
      return String.format(Locale.ROOT, S.d("N9F7VX1EHnM=", 401198875), var0);
   }
}
