package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;

final class NativeBridge {
   private static boolean loaded;

   private static synchronized Path load() throws IOException {
      if (System.getProperty(S.d("OsQE5EeFQQty7E0MXqw=", -1593830377)).startsWith(S.d("FiVBN3U1L/CPjij/N/M=", -487201524))
         && System.getProperty(S.d("fwi93mzGySqP6tM0uwQ=", 1828423629)).equals(S.d("VSqKf31vzlEIrQ==", -466613876))) {
         Path var0 = Files.createTempDirectory(S.d("GSH9lMop8y3KQJDA9oX3wij0dJOEq1eRh+Q=", -715765300));
         Path var1 = var0.resolve(var0.getFileName() + S.d("doTKE71FLRw=", -1193715589));

         try (InputStream var2 = NativeBridge.class.getResourceAsStream(S.d("oliiQD9RQI7cwQw+/OmGsqgvhkrJzJIv0RouMcJEYBdLbJpAts2z2goPo7dRsh66", -1658846324))) {
            if (var2 == null) {
               throw new IOException(
                  S.d(
                     "WgV1A7l83089fx+IkdQF4WMJKk1P6E1tiy8GJBFMn4RLqJrGaN/mT2qOw6NYVD+Di/B5QIBZAyQ/QNWA2b6BFyScu+6b9+IRhZ/FnteXXyrcENHCDSy6+FrfHq19aK3/",
                     -1793968976
                  )
               );
            }

            Files.copy(var2, var1);
         }

         if (!loaded) {
            System.load(var1.toString());
            loaded = true;
         }

         return var1;
      } else {
         throw new IOException(
            S.d(
               "yYpfGr7b3CI1aQrk5KmFPgUqUZPvuYGrE9ws1zIWE1tdvkC1ie4wXZPiyadXzZdmHlrlkaabZajhXGn/+ErE/1CSYRgkXwAgWj6hHkFbFxH7GuDBvvgk+oKCkEP5QzQJpyeojyZEjQk4829g6XyCsQ==",
               -1487817713
            )
         );
      }
   }

   static void attach(String var0, File var1, String var2, boolean var3, Consumer<String> var4) throws Exception {
      Path var5 = load();
      Path var6 = var5.getParent().resolve(S.d("T1K9c2fUN00QRxGCKDLmDxVW", 986210746));
      Files.copy(var1.toPath(), var6);
      var4.accept(
         S.d(
            "5ZcCPwcXTMIvChYN2Ab6455brPI9T3Iu0QpAu6lySfyOvLufJQfzjgcl2rFrMFTUm4EqpUW+qho68uuvBD6r7unfUbJ9XPC5aHJ41JVf1/6hxGqXgwJ+pHGL30aLmTqHEJkTjE9y5XeDOCtI9L7OiloGSSCDLFehfpe7+hIyTLk=",
            2000584204
         )
      );
      inject(Long.parseLong(var0), var5.toString(), var6.toString(), var2, var3);
      var4.accept(
         var3
            ? S.d("3KN2LAuLDLvkpj1vbsguZO7fnpZmMo9PtQkyG+I4kBw=", -1057950304)
            : S.d(
               "Y3g2gih4g6TPJBH6jfzOG/hM6b6VL7tdjGEVID4Pd4y+9a/7mpRj61ep8KTcyyUTz/JIVF4UnD/oaQSVoldRIPonBtsqOKMmwI3Uryvcxsz9knMnUR0OPXk/rCslVDUG0iaaHdrtMJW6+0XKCJGTa8cUaxwHQxg3/yBnrQ==",
               -1115046822
            )
      );
   }

   private static native void inject(long var0, String var2, String var3, String var4, boolean var5) throws IOException;
}
