package org.codehaus.janino;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import org.codehaus.commons.nullanalysis.Nullable;

public class UnicodeUnescapeReader extends FilterReader {
   private int unreadChar = -1;
   private boolean oddPrecedingBackslashes;

   public UnicodeUnescapeReader(Reader var1) {
      super(var1);
   }

   @Override
   public int read() throws IOException {
      int var1;
      if (this.unreadChar == -1) {
         var1 = this.in.read();
      } else {
         var1 = this.unreadChar;
         this.unreadChar = -1;
      }

      if (var1 == 92 && !this.oddPrecedingBackslashes) {
         var1 = this.in.read();
         if (var1 != 117) {
            this.unreadChar = var1;
            this.oddPrecedingBackslashes = true;
            return 92;
         }

         do {
            var1 = this.in.read();
            if (var1 == -1) {
               throw new UnicodeUnescapeException("Incomplete escape sequence");
            }
         } while (var1 == 117);

         char[] var2 = new char[4];
         var2[0] = (char)var1;
         if (this.in.read(var2, 1, 3) != 3) {
            throw new UnicodeUnescapeException("Incomplete escape sequence");
         }

         try {
            return Integer.parseInt(new String(var2), 16);
         } catch (NumberFormatException var4) {
            throw new UnicodeUnescapeException("Invalid escape sequence \"\\u" + new String(var2) + "\"", var4);
         }
      } else {
         this.oddPrecedingBackslashes = false;
         return var1;
      }
   }

   @Override
   public int read(@Nullable char[] var1, int var2, int var3) throws IOException {
      assert var1 != null;
      if (var3 == 0) {
         return 0;
      }

      int var4 = 0;

      do {
         int var5 = this.read();
         if (var5 == -1) {
            break;
         }

         var1[var2++] = (char)var5;
      } while (++var4 < var3);

      return var4 == 0 ? -1 : var4;
   }

   public static void main(String[] var0) throws IOException {
      UnicodeUnescapeReader var1 = new UnicodeUnescapeReader(new StringReader(var0[0]));

      while (true) {
         int var2 = var1.read();
         if (var2 == -1) {
            System.out.println();
            return;
         }

         System.out.print((char)var2);
      }
   }
}
