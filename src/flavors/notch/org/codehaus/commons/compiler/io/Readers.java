package org.codehaus.commons.compiler.io;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;
import java.util.Iterator;
import org.codehaus.commons.compiler.util.LineAndColumnTracker;
import org.codehaus.commons.nullanalysis.NotNullByDefault;
import org.codehaus.commons.nullanalysis.Nullable;

public final class Readers {
   public static final Reader EMPTY_READER = new StringReader("");

   private Readers() {
   }

   public static Reader onFirstChar(Reader var0, final Runnable var1) {
      return new FilterReader(var0) {
         private boolean hadChars;

         @Override
         public int read() throws IOException {
            this.aboutToRead();
            return super.read();
         }

         @NotNullByDefault(false)
         @Override
         public int read(char[] var1x, int var2, int var3) throws IOException {
            this.aboutToRead();
            return super.read(var1x, var2, var3);
         }

         @Override
         public long skip(long var1x) throws IOException {
            this.aboutToRead();
            return super.skip(var1x);
         }

         private void aboutToRead() {
            if (!this.hadChars) {
               var1.run();
               this.hadChars = true;
            }
         }
      };
   }

   public static Reader trackLineAndColumn(Reader var0, final LineAndColumnTracker var1) {
      return new FilterReader(var0) {
         @Override
         public int read() throws IOException {
            int var1x = super.read();
            if (var1x >= 0) {
               var1.consume((char)var1x);
            }

            return var1x;
         }

         @NotNullByDefault(false)
         @Override
         public int read(char[] var1x, int var2, int var3) throws IOException {
            if (var3 <= 0) {
               return 0;
            }

            int var4 = this.read();
            if (var4 < 0) {
               return -1;
            }

            var1x[var2] = (char)var4;
            return 1;
         }

         @Override
         public long skip(long var1x) throws IOException {
            if (var1x <= 0L) {
               return 0L;
            }

            int var3 = this.read();
            return var3 < 0 ? 0L : 1L;
         }

         @Override
         public boolean markSupported() {
            return false;
         }

         @Override
         public void mark(int var1x) throws IOException {
            throw new IOException();
         }

         @Override
         public void reset() throws IOException {
            throw new IOException();
         }
      };
   }

   public static Reader concat(Reader... var0) {
      return concat(Arrays.asList(var0));
   }

   public static Reader concat(final Iterable<Reader> var0) {
      return new Reader() {
         private final Iterator<Reader> delegateIterator = var0.iterator();
         private Reader currentDelegate = Readers.EMPTY_READER;

         @Override
         public void close() throws IOException {
            for (Reader var2 : var0) {
               var2.close();
            }
         }

         @Override
         public int read() throws IOException {
            while (true) {
               int var1 = this.currentDelegate.read();
               if (var1 != -1) {
                  return var1;
               }

               if (!this.delegateIterator.hasNext()) {
                  return -1;
               }

               this.currentDelegate = this.delegateIterator.next();
            }
         }

         @Override
         public long skip(long var1) throws IOException {
            while (true) {
               long var3 = this.currentDelegate.skip(var1);
               if (var3 != -1L) {
                  return var3;
               }

               if (!this.delegateIterator.hasNext()) {
                  return 0L;
               }

               this.currentDelegate = this.delegateIterator.next();
            }
         }

         @Override
         public int read(@Nullable char[] var1, int var2, int var3) throws IOException {
            while (true) {
               int var4 = this.currentDelegate.read(var1, var2, var3);
               if (var4 != -1L) {
                  return var4;
               }

               if (!this.delegateIterator.hasNext()) {
                  return -1;
               }

               this.currentDelegate = this.delegateIterator.next();
            }
         }
      };
   }

   public static Reader teeReader(Reader var0, final Writer var1, final boolean var2) {
      return new FilterReader(var0) {
         @Override
         public void close() throws IOException {
            this.in.close();
            var1.close();
         }

         @Override
         public int read() throws IOException {
            int var1x = this.in.read();
            if (var1x == -1) {
               if (var2) {
                  var1.close();
               } else {
                  var1.flush();
               }
            } else {
               var1.write(var1x);
            }

            return var1x;
         }

         @Override
         public int read(@Nullable char[] var1x, int var2x, int var3) throws IOException {
            int var4 = this.in.read(var1x, var2x, var3);
            if (var4 == -1) {
               if (var2) {
                  var1.close();
               } else {
                  var1.flush();
               }
            } else {
               var1.write(var1x, var2x, var4);
            }

            return var4;
         }
      };
   }

   public static String readAll(Reader var0) throws IOException {
      StringWriter var1 = new StringWriter();
      copy(var0, var1);
      return var1.toString();
   }

   public static void copy(Reader var0, Writer var1) throws IOException {
      char[] var2 = new char[8192];

      while (true) {
         int var3 = var0.read(var2);
         if (var3 == -1) {
            return;
         }

         var1.write(var2, 0, var3);
      }
   }
}
