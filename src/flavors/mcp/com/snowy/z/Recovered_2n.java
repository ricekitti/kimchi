package com.snowy.z;

import com.snowy.auth.S;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

final class Recovered_2n {
   private static final int VARINT = 0;
   private static final int FIXED64 = 1;
   private static final int LENGTH = 2;
   private static final int FIXED32 = 5;

   private Recovered_2n() {
   }

   static Recovered_2n.Writer uuid(UUID var0) {
      return new Recovered_2n.Writer().fixed64(1, var0.getMostSignificantBits()).fixed64(2, var0.getLeastSignificantBits());
   }

   static UUID readUuid(byte[] var0) throws IOException {
      Recovered_2n.Reader var1 = new Recovered_2n.Reader(var0);
      long var2 = 0L;
      long var4 = 0L;

      while (var1.next()) {
         if (var1.field() == 1) {
            var2 = var1.fixed64();
         } else if (var1.field() == 2) {
            var4 = var1.fixed64();
         } else {
            var1.skip();
         }
      }

      return new UUID(var2, var4);
   }

   static final class Reader {
      private final byte[] data;
      private int pos;
      private int key;

      Reader(byte[] var1) {
         this.data = var1;
      }

      boolean next() throws IOException {
         if (this.pos >= this.data.length) {
            return false;
         }

         this.key = (int)this.varint();
         return true;
      }

      int field() {
         return this.key >>> 3;
      }

      long varint() throws IOException {
         long var1 = 0L;

         for (byte var3 = 0; var3 < 64; var3 += 7) {
            if (this.pos >= this.data.length) {
               throw new IOException(S.d("2HyY209wURKioIjX9sJgfoHVDs7Tmx2EWhm4+g3FysFAZLDzTOFhBKbTiywY6g==", -433468958));
            }

            byte var4 = this.data[this.pos++];
            var1 |= (long)(var4 & 127) << var3;
            if ((var4 & 128) == 0) {
               return var1;
            }
         }

         throw new IOException(S.d("5nl9YT8RNR+F6QhoIiEUJ4g+Pui7wrhGdD2l/xmP", -1386649365));
      }

      long fixed64() throws IOException {
         if (this.pos + 8 > this.data.length) {
            throw new IOException(S.d("c2dIn8D6OgFc7ip+QYN173QSPIXSe9fVBu3vwODNfQx5MhZx3I5eP5XGNI4S6ZPX", 861155919));
         }

         long var1 = 0L;

         for (int var3 = 0; var3 < 8; var3++) {
            var1 |= (this.data[this.pos++] & 255L) << 8 * var3;
         }

         return var1;
      }

      byte[] bytes() throws IOException {
         int var1 = (int)this.varint();
         if (var1 >= 0 && this.pos + var1 <= this.data.length) {
            byte[] var2 = new byte[var1];
            System.arraycopy(this.data, this.pos, var2, 0, var1);
            this.pos += var1;
            return var2;
         } else {
            throw new IOException(S.d("FBJ30V6LdhctxhLX4OcQawtpenKykfrukFqiUFJ6YFWzemIYkT9ZzMB4rsE=", -1498006799));
         }
      }

      String string() throws IOException {
         return new String(this.bytes(), StandardCharsets.UTF_8);
      }

      void skip() throws IOException {
         switch (this.key & 7) {
            case 0:
               this.varint();
               break;
            case 1:
               this.pos += 8;
               break;
            case 2:
               this.bytes();
               break;
            case 3:
            case 4:
            default:
               throw new IOException(S.d("JQpNycLXg4gS9iKufa2Fd7jW36/bdq4MVvm1psXz879jwpLO", -180061619) + (this.key & 7));
            case 5:
               this.pos += 4;
         }
      }
   }

   static final class Writer {
      private final ByteArrayOutputStream out = new ByteArrayOutputStream();

      private void key(int var1, int var2) {
         this.varint((long)var1 << 3 | var2);
      }

      private void varint(long var1) {
         while ((var1 & -128L) != 0L) {
            this.out.write((int)(var1 & 127L) | 128);
            var1 >>>= 7;
         }

         this.out.write((int)var1);
      }

      Recovered_2n.Writer int32(int var1, int var2) {
         if (var2 != 0) {
            this.key(var1, 0);
            this.varint(var2);
         }

         return this;
      }

      Recovered_2n.Writer fixed64(int var1, long var2) {
         if (var2 != 0L) {
            this.key(var1, 1);

            for (int var4 = 0; var4 < 8; var4++) {
               this.out.write((int)(var2 >>> 8 * var4));
            }
         }

         return this;
      }

      Recovered_2n.Writer bytes(int var1, byte[] var2) {
         if (var2 != null && var2.length > 0) {
            this.key(var1, 2);
            this.varint(var2.length);
            this.out.write(var2, 0, var2.length);
         }

         return this;
      }

      Recovered_2n.Writer string(int var1, String var2) {
         return var2 == null ? this : this.bytes(var1, var2.getBytes(StandardCharsets.UTF_8));
      }

      Recovered_2n.Writer message(int var1, Recovered_2n.Writer var2) {
         byte[] var3 = var2.toByteArray();
         this.key(var1, 2);
         this.varint(var3.length);
         this.out.write(var3, 0, var3.length);
         return this;
      }

      byte[] toByteArray() {
         return this.out.toByteArray();
      }
   }
}
