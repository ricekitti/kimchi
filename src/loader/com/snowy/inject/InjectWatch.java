package com.snowy.inject;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

   InjectWatch(String nonce) {
      this.file = InjectLog.file();
      this.nonce = nonce;
      this.offset = this.file.length();

      try {
         this.calibrate();
      } catch (Throwable ignored) {
         this.calPercent = null;
      }

      this.partial = "";
   }

   String follow(InjectWatch.Listener listener) throws Exception {
      long start = System.currentTimeMillis();
      long lastLine = start;
      long stepAt = start;
      boolean any = false;
      int percent = 0;
      String what = "Waiting for the game";

      while (true) {
         long now = System.currentTimeMillis();

         for (String line : this.readNew()) {
            int at;
            if ((at = line.indexOf("[Snowy] progress " + this.nonce + " ")) >= 0) {
               String[] parts = line.substring(at + 18 + this.nonce.length()).split(" ", 2);
               int p = parseInt(parts[0]);
               if (p > percent) {
                  percent = p;
                  what = parts.length > 1 ? parts[1].trim() : what;
                  stepAt = now;
               }

               any = true;
               lastLine = now;
            } else {
               if ((at = line.indexOf("[Snowy] done " + this.nonce + " ")) >= 0) {
                  listener.step(1.0F, "Started");
                  String said = line.substring(at + 14 + this.nonce.length()).trim();
                  return said.isEmpty() ? "Injected" : said;
               }

               if ((at = line.indexOf("[Snowy] failed " + this.nonce + " ")) >= 0) {
                  throw new IllegalStateException(line.substring(at + 16 + this.nonce.length()).trim());
               }
            }
         }

         if (!any && now - start > 10000L) {
            return null;
         }

         if (any && now - lastLine > 90000L) {
            throw new IllegalStateException("No word from the game for 90 seconds - check it in game");
         }

         listener.step(any ? this.shown(percent, now - stepAt) : 0.03F, what);
         Thread.sleep(80L);
      }
   }

   private float shown(int percent, long inStep) {
      float f;
      if (this.calPercent == null) {
         f = percent / 100.0F;
         float next = Math.min(100, percent + 5) / 100.0F;
         f += (next - f) * (float)(0.9 * (1.0 - Math.exp(-inStep / 2500.0)));
      } else {
         long t = this.timeAt(percent);
         int i = 0;

         while (i < this.calPercent.length && this.calPercent[i] <= percent) {
            i++;
         }

         long nextT = i < this.calPercent.length ? this.calMs[i] : this.calTotal;
         f = (float)t / (float)this.calTotal;
         float next = (float)nextT / (float)this.calTotal;
         long expected = nextT - t;
         if (expected > 0L) {
            f += (next - f) * Math.min(0.9F, (float)inStep / (float)expected);
         }
      }

      return 0.03F + 0.97F * Math.max(0.0F, Math.min(1.0F, f));
   }

   private long timeAt(int percent) {
      int prevP = 0;
      long prevT = 0L;

      for (int i = 0; i < this.calPercent.length; i++) {
         if (this.calPercent[i] == percent) {
            return this.calMs[i];
         }

         if (this.calPercent[i] > percent) {
            return prevT + (this.calMs[i] - prevT) * (percent - prevP) / Math.max(1, this.calPercent[i] - prevP);
         }

         prevP = this.calPercent[i];
         prevT = this.calMs[i];
      }

      return prevT + (this.calTotal - prevT) * (percent - prevP) / Math.max(1, 100 - prevP);
   }

   private void calibrate() throws Exception {
      long length = this.file.length();
      if (length > 0L) {
         List<String> lines = this.read(Math.max(0L, length - 524288L), length);
         Map<String, List<long[]>> sessions = new HashMap<>();

         for (String line : lines) {
            int at;
            if ((at = line.indexOf("[Snowy] progress ")) >= 0) {
               String[] parts = line.substring(at + 17).split(" ", 3);
               long ms = stamp(line);
               int p = parts.length > 1 ? parseInt(parts[1]) : -1;
               if (ms >= 0L && p >= 0) {
                  List<long[]> steps = sessions.get(parts[0]);
                  if (steps == null) {
                     steps = new ArrayList<>();
                     sessions.put(parts[0], steps);
                  }

                  if (steps.isEmpty() || p > steps.get(steps.size() - 1)[0]) {
                     steps.add(new long[]{p, ms});
                  }
               }
            } else if ((at = line.indexOf("[Snowy] done ")) >= 0) {
               List<long[]> steps = sessions.remove(line.substring(at + 13).split(" ", 2)[0]);
               long ms = stamp(line);
               if (steps != null && steps.size() >= 3 && ms >= 0L) {
                  long first = steps.get(0)[1];
                  long total = since(first, ms);
                  if (total > 0L && total <= 600000L) {
                     int[] p = new int[steps.size()];
                     long[] t = new long[steps.size()];

                     for (int i = 0; i < p.length; i++) {
                        p[i] = (int)steps.get(i)[0];
                        t[i] = Math.min(total, since(first, steps.get(i)[1]));
                     }

                     this.calPercent = p;
                     this.calMs = t;
                     this.calTotal = total;
                  }
               }
            }
         }
      }
   }

   private List<String> readNew() {
      long length = this.file.length();
      if (length < this.offset) {
         this.offset = 0L;
         this.partial = "";
      }

      if (length == this.offset) {
         return new ArrayList<>();
      }

      try {
         List<String> lines = this.read(this.offset, length);
         this.offset = length;
         return lines;
      } catch (Throwable t) {
         return new ArrayList<>();
      }
   }

   private List<String> read(long from, long to) throws Exception {
      RandomAccessFile raf = new RandomAccessFile(this.file, "r");

      byte[] bytes;
      try {
         raf.seek(from);
         bytes = new byte[(int)Math.min(2147483647L, to - from)];
         raf.readFully(bytes);
      } finally {
         raf.close();
      }

      String text = this.partial + new String(bytes, Charset.defaultCharset());
      ArrayList lines = new ArrayList();
      int start = 0;

      int nl;
      while ((nl = text.indexOf(10, start)) >= 0) {
         lines.add(text.substring(start, nl).replace("\r", ""));
         start = nl + 1;
      }

      this.partial = text.substring(start);
      return lines;
   }

   private static long stamp(String line) {
      if (line.length() >= 12 && line.charAt(2) == ':' && line.charAt(5) == ':' && line.charAt(8) == '.') {
         try {
            return Integer.parseInt(line.substring(0, 2)) * 3600000L
               + Integer.parseInt(line.substring(3, 5)) * 60000L
               + Integer.parseInt(line.substring(6, 8)) * 1000L
               + Integer.parseInt(line.substring(9, 12));
         } catch (NumberFormatException e) {
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   private static long since(long from, long to) {
      long d = to - from;
      return d < 0L ? d + 86400000L : d;
   }

   private static int parseInt(String s) {
      try {
         return Integer.parseInt(s.trim());
      } catch (NumberFormatException e) {
         return -1;
      }
   }

   interface Listener {
      void step(float var1, String var2);
   }
}
