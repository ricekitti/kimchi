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

public final class Recovered_3o {
   private static final Map<String, ResourceLocation> LOADED = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> PENDING = new ConcurrentHashMap<>();
   private static final Map<String, Boolean> FAILED = new ConcurrentHashMap<>();

   private Recovered_3o() {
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
            Recovered_36.async(() -> load(var0));
         }

         return null;
      } else {
         return null;
      }
   }

   public static ResourceLocation getDefaultHead() {
      return get(
         S.d(
            "NSYPNL2o0SkJkYjJHS+MzNQ9G/MooOLzQbwrB7YVi0csEgWulb/Xf3YZ6WdAoa73FUqrGTuSMdO/6SPSwXdxQoPJuJqeN8noGoEWgn6jWloLRhZ49fpdffYgkKvZC01uZyHWqO/3VRW9ut5GAAaqJ7ERDdnkkxE1Q17CBTQrRSe6U6gHYKqCIa5LbKMWZireIhQW64q2owWCN2kae8H9Bos6",
            -1478375291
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

         Minecraft var2 = Minecraft.getMinecraft();
         var2.addScheduledTask(
            () -> {
               try {
                  DynamicTexture var3x = new DynamicTexture(var1);
                  ResourceLocation var4 = new ResourceLocation(
                     S.d("5UgGESlAQOcGooG+LJo=", 1189452615), S.d("Jla5KArOGqXb0BqamjQVOw==", 1663056296) + Integer.toHexString(var0.hashCode())
                  );
                  var2.getTextureManager().loadTexture(var4, var3x);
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
