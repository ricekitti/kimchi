package com.snowy.z;

import com.snowy.auth.S;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

final class Recovered_9 {
   private static final int VARINT = 0;
   private static final int FIXED64 = 1;
   private static final int LENGTH = 2;
   private static final int FIXED32 = 5;

   private Recovered_9() {
   }

   static Recovered_9.Writer uuid(UUID var0) {
      return new Recovered_9.Writer().fixed64(1, var0.getMostSignificantBits()).fixed64(2, var0.getLeastSignificantBits());
   }

   static UUID readUuid(byte[] var0) throws IOException {
      Recovered_9.Reader var1 = new Recovered_9.Reader(var0);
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
               throw new IOException(S.d("gSKl74R9tqRwIBOBhiCeeLREuNs6T9f/oQzz5TGFrVG9R3SV5Nct8SGR34b1fQ==", -622075065));
            }

            byte var4 = this.data[this.pos++];
            var1 |= (long)(var4 & 127) << var3;
            if ((var4 & 128) == 0) {
               return var1;
            }
         }

         throw new IOException(S.d("DHa3jI3HqkgWLG19iCPFOV+CYXVbtV9tHHRGTgdI", 1941046641));
      }

      long fixed64() throws IOException {
         if (this.pos + 8 > this.data.length) {
            throw new IOException(S.d("zbbSAdqd3iBzds5ksIVk/dPGCjqHEq0hlAuIi6o7Nv4TI7Kc7y1e7lKUmX5YV7LW", -1939371019));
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
            throw new IOException(S.d("+l9//6JG4CI5yrbCK1pBQUXNPUzA4jobOBNH0RcPK5gntPTlSwX/3yMFL9Q=", -196452078));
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
               throw new IOException(S.d("82eTTr72m3OjI532JOwgMw8C2Fyan5f9A80ws/OrjgwjAuNT", 192897953) + (this.key & 7));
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

      Recovered_9.Writer int32(int var1, int var2) {
         if (var2 != 0) {
            this.key(var1, 0);
            this.varint(var2);
         }

         return this;
      }

      Recovered_9.Writer fixed64(int var1, long var2) {
         if (var2 != 0L) {
            this.key(var1, 1);

            for (int var4 = 0; var4 < 8; var4++) {
               this.out.write((int)(var2 >>> 8 * var4));
            }
         }

         return this;
      }

      Recovered_9.Writer bytes(int var1, byte[] var2) {
         if (var2 != null && var2.length > 0) {
            this.key(var1, 2);
            this.varint(var2.length);
            this.out.write(var2, 0, var2.length);
         }

         return this;
      }

      Recovered_9.Writer string(int var1, String var2) {
         return var2 == null ? this : this.bytes(var1, var2.getBytes(StandardCharsets.UTF_8));
      }

      Recovered_9.Writer message(int var1, Recovered_9.Writer var2) {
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
