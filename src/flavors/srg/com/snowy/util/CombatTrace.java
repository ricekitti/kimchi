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

      File var2 = new File(new File(var0, S.d("mxxS/L/Z5PZtZA==", -1919455670)), S.d("aPgJkvrBQBP1EKKO", 1936365031));
      if (!var2.isDirectory() && !var2.mkdirs()) {
         return false;
      }

      file = new File(
         var2,
         S.d("Dgh0s6rZXhWg9Dc+jmnOmIQHdp4=", 575095519)
            + new SimpleDateFormat(S.d("GnuVQEBKRO1A1LfPafM8SfOig93aNylTD6vJwugX", 1995470931)).format(new Date())
            + S.d("pnNr2KkaHwU=", 1539610013)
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
         line(S.d("3AqNbfie", -1105291577));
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
         line(S.d("Qxb2ww==", -1461936748) + tick + S.d("ca4=", 1403141354) + var0);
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
                     "7PpOKghLqDNLzGrUGNTmxG4J43I2G4PXiDRQ9HthI/YkWV6gREChzq9nA/3Ep8Ec7o/2vx+R9eZ3hTfsRDDSXEfCBswjtLxLShJ1AhPc6TvFLt25dibL3SLTsVkaUP0PXaAuwfJGG3yaXsRbn8RggvQxaJM=",
                     -201294713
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
      return String.format(Locale.ROOT, S.d("Y+0pam6sFwI=", -632280525), var0);
   }
}
