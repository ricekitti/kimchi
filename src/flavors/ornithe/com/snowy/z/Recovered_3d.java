package com.snowy.z;

import com.snowy.auth.S;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_66554568;

public final class Recovered_3d {
   private static final Map<String, C_22168528> LOADED = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> PENDING = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> FAILED = new ConcurrentHashMap<>();

   private Recovered_3d() {
   }

   public static C_22168528 get(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         C_22168528 var1 = LOADED.get(var0);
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

   public static C_22168528 getDefaultHead() {
      return get(
         S.d(
            "0yo5lxU6GHBQXKB+GXxbsw+VInnxyrjv1h95m8ewzTw4S2hRT/nHZX9Po7juTa64iPRGUeJePuNg/DqMa4pYidnIsr12XaBERBWIUJ2mz6SAICt/wEmxwcKZaSLuUlIZF2SZgK4jNuIHgcCGVKIwqnFrwEAp1hGZENGI7OQiOXGsAYL4ydEpeSz/PQlXrSVHxo5pw+3zN2jEbTrYx+O5cwz0",
            -1101370497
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

         Minecraft var2 = Minecraft.m_20213497();
         var2.m_78135006(
            () -> {
               try {
                  C_66554568 var3x = new C_66554568(var1);
                  C_22168528 var4 = new C_22168528(
                     S.d("ILCpU0iFt3thzjETZIM=", -686125002), S.d("sZi0S/f9zVw+cdKjZMRcCQ==", 540942903) + Integer.toHexString(var0.hashCode())
                  );
                  var2.m_65924382().m_33729172(var4, var3x);
                  LOADED.put(var0, var4);
               } catch (Exception var8) {
                  FAILED.put(var0, Boolean.TRUE);
               } finally {
                  PENDING.remove(var0);
               }
            }
         );
      } catch (Exception var3) {
         FAILED.put(var0, Boolean.TRUE);
         PENDING.remove(var0);
      }
   }
}
