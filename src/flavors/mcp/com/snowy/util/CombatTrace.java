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

      File var2 = new File(new File(var0, S.d("7mXdEhCNW3ZwZA==", 1920158722)), S.d("mOZd0whBNi8ZkeM0", 345254919));
      if (!var2.isDirectory() && !var2.mkdirs()) {
         return false;
      }

      file = new File(
         var2,
         S.d("njt5BnTf7AV47tn+UAwxnhpMkUA=", 1549878916)
            + new SimpleDateFormat(S.d("ZzizBPTC0bQDUgu7rVEmrOTDsJhZrHdYZoQ3W26p", -628553615)).format(new Date())
            + S.d("HA1+Hv5s4f4=", -906253104)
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
         line(S.d("MDZDuq4l", -1269488511));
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
         line(S.d("gwqf1A==", -487007465) + tick + S.d("MpI=", -669234337) + var0);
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
                     "UyEcsJeMpeOo/w1uLAv/ZxJACgRIOYt0ezhJjbCf3AkNfjNJFHMXs0VTH6/W3Fuy1qSFM5VVSA8YSBCmoRAISMdQxfwv7MEDMb7AtJJZRp2hXPs07bQbMZ6phe9GStIaQyd6R7JmMJ5OnsZysd8nnTKYKNA=",
                     1464111284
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
      return String.format(Locale.ROOT, S.d("dzZdwyXGStI=", 2099489326), var0);
   }
}
