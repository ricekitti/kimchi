package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

final class InjectWatch {
   private static final long FIRST_WORD_MS = 10000L;
   private static final long QUIET_MS = 90000L;
   private static final long CALIBRATE_BYTES = 524288L;
   static final float ATTACH = 0.03F;
   private static final long DAY_MS = 86400000L;
   private final File file;
   private final String nonce;
   private long offset;
   private String partial = "";
   private int[] calPercent;
   private long[] calMs;
   private long calTotal;

   InjectWatch(String var1) {
      this.file = InjectLog.file();
      this.nonce = var1;
      this.offset = this.file.length();

      try {
         this.calibrate();
      } catch (Throwable var3) {
         this.calPercent = null;
      }

      this.partial = "";
   }

   String follow(InjectWatch.Listener var1) throws Exception {
      long var2 = System.currentTimeMillis();
      long var4 = var2;
      long var6 = var2;
      boolean var8 = false;
      int var9 = 0;
      String var10 = S.d("sptghQ7O+psaS7Que02lBIRdZyjqwGva+wQT0Jv+Zo1OGkhpbTRKEQ==", -599956344);

      while (true) {
         long var11 = System.currentTimeMillis();

         for (String var14 : this.readNew()) {
            int var15;
            if ((var15 = var14.indexOf(S.d("DNC5GfUYwBzTqFroNhk49LD/a2C9nzBzs1cPoBm4uNxv+g==", 260656856) + this.nonce + S.d("9+U=", 1649843761))) >= 0) {
               String[] var16 = var14.substring(var15 + 18 + this.nonce.length()).split(S.d("Pfc=", -2021442889), 2);
               int var17 = parseInt(var16[0]);
               if (var17 > var9) {
                  var9 = var17;
                  var10 = var16.length > 1 ? var16[1].trim() : var10;
                  var6 = var11;
               }

               var8 = true;
               var4 = var11;
            } else {
               if ((var15 = var14.indexOf(S.d("MYA4kS3zOtwApVSfodirUZ5NxkWthhm6bs8=", -1978537803) + this.nonce + S.d("En4=", -1558836887))) >= 0) {
                  var1.step(1.0F, S.d("j4lZ3oNVHZdk3xmYfSM=", 1414383997));
                  String var20 = var14.substring(var15 + 14 + this.nonce.length()).trim();
                  return var20.isEmpty() ? S.d("4mqv0sIJnUoVf/f6Li0xQg==", -1988462065) : var20;
               }

               if ((var15 = var14.indexOf(S.d("ixUOPDppiCkxbfsz5TSLCGSUGZFIGYsXhPD74V40", -1157498971) + this.nonce + S.d("Lhw=", 641756625))) >= 0) {
                  throw new IllegalStateException(var14.substring(var15 + 16 + this.nonce.length()).trim());
               }
            }
         }

         if (!var8 && var11 - var2 > 10000L) {
            return null;
         }

         if (var8 && var11 - var4 > 90000L) {
            throw new IllegalStateException(
               S.d(
                  "4DffJ5a2bJiJvGQMRuD+cUngQU7nzkPWokXQEJbAPFFGAZgNbZO33AZYshROZzGg7W2HcQ9em33b9Emz9Y4e23lUIv9vXu+L22NQ26uZwrtOpOJ3bjJOh/niKvZST6diMMUdn0seXdl3OaCIJV4=",
                  999165968
               )
            );
         }

         var1.step(var8 ? this.shown(var9, var11 - var6) : 0.03F, var10);
         Thread.sleep(80L);
      }
   }

   private float shown(int var1, long var2) {
      float var13;
      if (this.calPercent == null) {
         var13 = var1 / 100.0F;
         float var5 = Math.min(100, var1 + 5) / 100.0F;
         var13 += (var5 - var13) * (float)(0.9 * (1.0 - Math.exp(-var2 / 2500.0)));
      } else {
         long var14 = this.timeAt(var1);
         int var7 = 0;

         while (var7 < this.calPercent.length && this.calPercent[var7] <= var1) {
            var7++;
         }

         long var8 = var7 < this.calPercent.length ? this.calMs[var7] : this.calTotal;
         var13 = (float)var14 / (float)this.calTotal;
         float var10 = (float)var8 / (float)this.calTotal;
         long var11 = var8 - var14;
         if (var11 > 0L) {
            var13 += (var10 - var13) * Math.min(0.9F, (float)var2 / (float)var11);
         }
      }

      return 0.03F + 0.97F * Math.max(0.0F, Math.min(1.0F, var13));
   }

   private long timeAt(int var1) {
      int var2 = 0;
      long var3 = 0L;

      for (int var5 = 0; var5 < this.calPercent.length; var5++) {
         if (this.calPercent[var5] == var1) {
            return this.calMs[var5];
         }

         if (this.calPercent[var5] > var1) {
            return var3 + (this.calMs[var5] - var3) * (var1 - var2) / Math.max(1, this.calPercent[var5] - var2);
         }

         var2 = this.calPercent[var5];
         var3 = this.calMs[var5];
      }

      return var3 + (this.calTotal - var3) * (var1 - var2) / Math.max(1, 100 - var2);
   }

   private void calibrate() throws Exception {
      long var1 = this.file.length();
      if (var1 > 0L) {
         List var3 = this.read(Math.max(0L, var1 - 524288L), var1);
         HashMap var4 = new HashMap();

         for (String var6 : var3) {
            int var7;
            if ((var7 = var6.indexOf(S.d("CZrZ8PG7aAFUUpQO0niBEUMydZWfDo5Aic12BCcR52jX9w==", -1488157996))) >= 0) {
               String[] var19 = var6.substring(var7 + 17).split(S.d("57Q=", 1621510796), 3);
               long var20 = stamp(var6);
               int var21 = var19.length > 1 ? parseInt(var19[1]) : -1;
               if (var20 >= 0L && var21 >= 0) {
                  List var12 = (List)var4.get(var19[0]);
                  if (var12 == null) {
                     var12 = new ArrayList();
                     var4.put(var19[0], var12);
                  }

                  if (var12.isEmpty() || var21 > ((long[])var12.get(var12.size() - 1))[0]) {
                     var12.add(new long[]{var21, var20});
                  }
               }
            } else if ((var7 = var6.indexOf(S.d("usWwrtsegG5yQAD8F6gd/2CD4wUfbhV06x8=", -2007615996))) >= 0) {
               List var8 = (List)var4.remove(var6.substring(var7 + 13).split(S.d("yO0=", 125367707), 2)[0]);
               long var9 = stamp(var6);
               if (var8 != null && var8.size() >= 3 && var9 >= 0L) {
                  long var11 = ((long[])var8.get(0))[1];
                  long var13 = since(var11, var9);
                  if (var13 > 0L && var13 <= 600000L) {
                     int[] var15 = new int[var8.size()];
                     long[] var16 = new long[var8.size()];

                     for (int var17 = 0; var17 < var15.length; var17++) {
                        var15[var17] = (int)((long[])var8.get(var17))[0];
                        var16[var17] = Math.min(var13, since(var11, ((long[])var8.get(var17))[1]));
                     }

                     this.calPercent = var15;
                     this.calMs = var16;
                     this.calTotal = var13;
                  }
               }
            }
         }
      }
   }

   private List<String> readNew() {
      long var1 = this.file.length();
      if (var1 < this.offset) {
         this.offset = 0L;
         this.partial = "";
      }

      if (var1 == this.offset) {
         return new ArrayList<>();
      }

      try {
         List var3 = this.read(this.offset, var1);
         this.offset = var1;
         return var3;
      } catch (Throwable var4) {
         return new ArrayList<>();
      }
   }

   private List<String> read(long var1, long var3) throws Exception {
      RandomAccessFile var5 = new RandomAccessFile(this.file, S.d("WGw=", 21079097));

      byte[] var6;
      try {
         var5.seek(var1);
         var6 = new byte[(int)Math.min(2147483647L, var3 - var1)];
         var5.readFully(var6);
      } finally {
         var5.close();
      }

      String var7 = this.partial + new String(var6, Charset.defaultCharset());
      ArrayList var8 = new ArrayList();
      int var9 = 0;

      int var10;
      while ((var10 = var7.indexOf(10, var9)) >= 0) {
         var8.add(var7.substring(var9, var10).replace(S.d("T68=", -1656726814), ""));
         var9 = var10 + 1;
      }

      this.partial = var7.substring(var9);
      return var8;
   }

   private static long stamp(String var0) {
      if (var0.length() >= 12 && var0.charAt(2) == ':' && var0.charAt(5) == ':' && var0.charAt(8) == '.') {
         try {
            return Integer.parseInt(var0.substring(0, 2)) * 3600000L
               + Integer.parseInt(var0.substring(3, 5)) * 60000L
               + Integer.parseInt(var0.substring(6, 8)) * 1000L
               + Integer.parseInt(var0.substring(9, 12));
         } catch (NumberFormatException var2) {
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   private static long since(long var0, long var2) {
      long var4 = var2 - var0;
      return var4 < 0L ? var4 + 86400000L : var4;
   }

   private static int parseInt(String var0) {
      try {
         return Integer.parseInt(var0.trim());
      } catch (NumberFormatException var2) {
         return -1;
      }
   }

   interface Listener {
      void step(float var1, String var2);
   }
}
