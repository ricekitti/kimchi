package com.snowy.z;

import com.snowy.auth.S;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;

public final class Recovered_3d {
   private static final Map<String, jy> LOADED = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> PENDING = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> FAILED = new ConcurrentHashMap<>();

   private Recovered_3d() {
   }

   public static jy get(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         jy var1 = LOADED.get(var0);
         if (var1 != null) {
            return var1;
         }

         if (FAILED.containsKey(var0)) {
            return null;
         }

         if (PENDING.putIfAbsent(var0, Boolean.TRUE) == null) {
            Recovered_2s.async(() -> load(var0));
         }

         return null;
      } else {
         return null;
      }
   }

   public static jy getDefaultHead() {
      return get(
         S.d(
            "81rzAip5YSb4WAJCLK/DeuwORGU2L5XP9Tu08CP9HokwCXSdfLyWzbY98vWEYM9CGFppmSHLGOoRlGLb51+QNCE4ak7qa9cBfl9B/K8NzWkhOFIsBz2MJ6RMCvj8AXG1S63j/7BOVq+0fZsVpRYszj3D9wU2Cmf8QLZn+QvqvZ4EpUjx+1ySUVMd3bC7YmlUco/td2VAAvnfoMqT4PYHgnwP",
            2039978103
         )
      );
   }

   private static void load(String var0) {
      try {
         BufferedImage var1 = ImageIO.read(new URL(var0));
         if (var1 == null) {
            FAILED.put(var0, Boolean.TRUE);
            PENDING.remove(var0);
            return;
         }

         ave var2 = ave.A();
         var2.a(() -> {
            try {
               blz var3x = new blz(var1);
               jy var4 = new jy(S.d("oHTEaJa14ZUh8zF4cKY=", -235767661), S.d("/2DuUZ0VDLp1AN5urEFioA==", 1947135680) + Integer.toHexString(var0.hashCode()));
               var2.P().a(var4, var3x);
               LOADED.put(var0, var4);
            } catch (Exception var8) {
               FAILED.put(var0, Boolean.TRUE);
            } finally {
               PENDING.remove(var0);
            }
         });
      } catch (Exception var3) {
         FAILED.put(var0, Boolean.TRUE);
         PENDING.remove(var0);
      }
   }
}
