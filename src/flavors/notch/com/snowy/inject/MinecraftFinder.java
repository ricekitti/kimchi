package com.snowy.inject;

import com.snowy.auth.S;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

final class MinecraftFinder {
   private MinecraftFinder() {
   }

   static List<String> find(Consumer<String> var0) throws Exception {
      if (!System.getProperty(S.d("WMZfNKFpMGoSGvyXImI=", -1266806203), "").startsWith(S.d("KkpqfAcAGZEuzUEwIks=", -1584610102))) {
         throw new IllegalStateException(
            S.d(
               "FhYd90BCm42b3gmJzj26Ly57VEtk6fb2JsRovDsAFWtF0LbxNlwmMmBtu+izjg7CqnaommIRYJD8Z9T79zo3kArO9G/l6+2FYJTs2AfRWDVqp23q28G7LEUqlMtkyTglpHwlm/xSehorG0XYbYX63+IcemYn9mxrvnC7yK7s",
               1676700348
            )
         );
      }

      InputStream var2 = MinecraftFinder.class.getResourceAsStream(S.d("YvSYfxpGxxHrgjmc8uD1VpfYfZcGE0RKT1vZ9rdZBnrIlGDtCbQ=", 894654694));
      if (var2 == null) {
         throw new IOException(
            S.d("oVFBqAWRldrxe2CuY5lL5VdDWVR71pa3nEyKYClt+mTrM5I2oOm3goKXVBVttFxtsxb6hoZi8f8g12ARiCWouhQiL7SkMj6W5zcpUBAl7ljp8NFGi7vDn9q77ujfIg==", 1440013426)
         );
      }

      String var1;
      try {
         var1 = readAll(var2);
      } finally {
         var2.close();
      }

      String var3 = Base64.getEncoder().encodeToString(var1.getBytes(StandardCharsets.UTF_16LE));
      String var4 = System.getenv(S.d("BVPXmSB1I0RBOXe3+bR3Zyt7odM=", 1564975358))
         + S.d("G1M7ap6vactLD+ZOD3Tq5BHRE8VnT59g2eG8Hcbi2MQVtAEohanhiY/hej+838KcB7IS69ytvGv2+p7NOasxhOuVrkxMTcvKiqgudC9TfMS2eigepsi22R7EwKV1kw==", 1553594448);
      Process var5 = new ProcessBuilder(
            var4,
            S.d("v6ZAwr8sNpjS4B8FCWnGg+scbsI=", 1147976942),
            S.d("bPxjNRO7r30DFtEQ4tyUt0J4NIEGzufToiatj0/3", -380816025),
            S.d("GlJ6M0uFKl7HKz0bDI9YiOUHhpL27Rac", 1452371761),
            S.d("a8UOowKiZzc+XoOj", -1560837799),
            S.d("QOGsiVQkWPaE7BVa3j0XfJ37moSL4TWscCk5X5k6", -1231552612),
            var3
         )
         .redirectErrorStream(true)
         .start();
      final ByteArrayOutputStream var6 = new ByteArrayOutputStream();
      final InputStream var7 = var5.getInputStream();
      Thread var8 = new Thread(new Runnable() {
         @Override
         public void run() {
            try {
               byte[] var1x = new byte[4096];

               int var2x;
               while ((var2x = var7.read(var1x)) != -1) {
                  var6.write(var1x, 0, var2x);
               }
            } catch (IOException var3x) {
            }
         }
      }, S.d("ZLGD5rzHKhT2BDXTAeaUmXIhfE2iApmNGt1A0ft12E0n4n8j2EUoqg==", -2058052627));
      var8.setDaemon(true);
      var8.start();

      try {
         if (!var5.waitFor(20L, TimeUnit.SECONDS)) {
            throw new IOException(
               S.d(
                  "uEbMhVRa4yl+vr8ktff0XvmiArL24SIekZ8N3MJxM3WNXwLN2gcxalG0rBgszH75hM7q5Bwu2bj0u7EKPHG0yG3PTEkSnk7lDlGG7Nbo7JPJkL/VSwrGlV2VvUdOqg8r7ZNlgdp9t3m9zGApt2i+lyWd4q22ur1sY/YjhG23Ef1awbH+",
                  -1061587825
               )
            );
         }

         var8.join(2000L);
         LinkedHashSet var9 = new LinkedHashSet();

         for (String var13 : new String(var6.toByteArray(), StandardCharsets.UTF_8).split(S.d("DaTGXg==", 320299122))) {
            if (var13.matches(S.d("vTDqbBTqHGY4q2Z+HPdhyr8oK7NtW1rvvdYb+vD/", -132131811))) {
               var9.add(var13.substring(4));
            } else if (var13.startsWith(S.d("/K0DXUetO7OhkA==", 816169946))) {
               var0.accept(var13.substring(5));
            }
         }

         return new ArrayList<>(var9);
      } finally {
         if (var5.isAlive()) {
            var5.destroyForcibly();
         }
      }
   }

   private static String readAll(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[4096];

      int var3;
      while ((var3 = var0.read(var2)) != -1) {
         var1.write(var2, 0, var3);
      }

      return new String(var1.toByteArray(), StandardCharsets.UTF_8);
   }
}
