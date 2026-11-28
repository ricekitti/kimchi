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

      File var2 = new File(new File(var0, S.d("KsWNmScHniYBCg==", 259678388)), S.d("uacvqOgLMpiPx9b7", 2055217428));
      if (!var2.isDirectory() && !var2.mkdirs()) {
         return false;
      }

      file = new File(
         var2,
         S.d("TJ6Rrp1caUBT21PYYShu82E5gIs=", 1641280272)
            + new SimpleDateFormat(S.d("4AHCysMOejNddtKQ1C6uLMPTNCYp0z44A0DJ4rjp", 1005623246)).format(new Date())
            + S.d("fraXBGapHTs=", -296844824)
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
         line(S.d("YszoOiLX", 2087647744));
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
         line(S.d("CFj7yA==", -234277789) + tick + S.d("CsA=", 551952762) + var0);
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
                     "AVT7ZwlxYx7F1cnf1dVu6aEvakgpX0/Y3JBeKz+5fi7sp+ppJFug1TgFSJkUd1M07Qbrgz9l99tAw6F23M1ajV/37zzvlQsNSHoDITlZjE83xzZb5hSU5XC01fbdBHSM9ycjh6uqQECIb8OkriduHmBhO80=",
                     1823505843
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
      return String.format(Locale.ROOT, S.d("9p59Sj80fyY=", -2050313820), var0);
   }
}
