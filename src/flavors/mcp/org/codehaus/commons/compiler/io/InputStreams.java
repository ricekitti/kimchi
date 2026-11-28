package org.codehaus.commons.compiler.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class InputStreams {
   private InputStreams() {
   }

   public static byte[] readAll(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      copy(var0, var1);
      return var1.toByteArray();
   }

   public static void copy(InputStream var0, OutputStream var1) throws IOException {
      byte[] var2 = new byte[8192];

      while (true) {
         int var3 = var0.read(var2);
         if (var3 == -1) {
            return;
         }

         var1.write(var2, 0, var3);
      }
   }
}
