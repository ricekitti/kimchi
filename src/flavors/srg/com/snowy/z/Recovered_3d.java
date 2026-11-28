package com.snowy.z;

import com.snowy.auth.S;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;

public final class Recovered_3d {
   private static final Map<String, ResourceLocation> LOADED = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> PENDING = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> FAILED = new ConcurrentHashMap<>();

   private Recovered_3d() {
   }

   public static ResourceLocation get(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         ResourceLocation var1 = LOADED.get(var0);
         if (var1 != null) {
            return var1;
         }

         if (FAILED.containsKey(var0)) {
            return null;
         }

         if (PENDING.putIfAbsent(var0, Boolean.TRUE) == null) {
            Recovered_2t.async(() -> load(var0));
         }

         return null;
      } else {
         return null;
      }
   }

   public static ResourceLocation getDefaultHead() {
      return get(
         S.d(
            "PdqqdblmgkS8Pog76pcGcYOCEjnVcdkxL5WKHtuSfb7A3znP6MA0lr+RSZjcd9iCuy7LmOEb7oyKMjTxoER/5UiJ8TPmYA2bE4JN1efACg0diICKNeAj9mnSlWxkeJ2zXXUP4rnMjojn61DTSz3ui7ADW+bKDpi78hVgT5ZuPqMV53NI4o28PfrOIILU5KjxXtafYbVyVH6vhWe+NJwz/GKD",
            660165682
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

         Minecraft var2 = Minecraft.func_71410_x();
         var2.func_152344_a(
            () -> {
               try {
                  DynamicTexture var3x = new DynamicTexture(var1);
                  ResourceLocation var4 = new ResourceLocation(
                     S.d("Ven7At9gPSZyuXCox4M=", 1526339418), S.d("ILAAxChLVEluzF+s2gQHIQ==", 1495393646) + Integer.toHexString(var0.hashCode())
                  );
                  var2.func_110434_K().func_110579_a(var4, var3x);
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
