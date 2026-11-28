package com.snowy.z;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import com.snowy.auth.S;
import com.snowy.util.Conditions;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager.SkinAvailableCallback;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;

final class Recovered_20 {
   private static final long RETRY_MS = 60000L;
   private static final long NO_SUCH_PLAYER_RETRY_MS = 600000L;
   private static final ExecutorService LOOKUPS = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, S.d("bBCf3Vtih5rJceXVo7MRszUdryKZHwkp", 131994938));
      var1.setDaemon(true);
      return var1;
   });
   private static final Map<String, Recovered_20.Skin> SKINS = new HashMap<>();

   private Recovered_20() {
   }

   static ResourceLocation location(String var0) {
      Recovered_20.Skin var1 = skin(var0);
      return var1 == null ? null : var1.location;
   }

   static String model(String var0) {
      Recovered_20.Skin var1 = skin(var0);
      return var1 != null && var1.location != null ? var1.model : null;
   }

   private static Recovered_20.Skin skin(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase(Locale.ROOT);
         Recovered_20.Skin var2;
         synchronized (SKINS) {
            var2 = SKINS.get(var1);
            if (var2 == null) {
               var2 = new Recovered_20.Skin();
               SKINS.put(var1, var2);
            }
         }

         if (var2.location == null && !var2.loading && System.currentTimeMillis() >= var2.retryAt) {
            var2.loading = true;
            final Recovered_20.Skin var6 = var2;
            final String var4 = var0;
            LOOKUPS.submit(new Runnable() {
               @Override
               public void run() {
                  Recovered_20.lookUp(var6, var4);
               }
            });
         }

         return var2;
      } else {
         return null;
      }
   }

   private static void lookUp(final Recovered_20.Skin var0, String var1) {
      final Minecraft var2 = Minecraft.getMinecraft();

      try {
         if (!var1.matches(S.d("G+H2bNhkB7vW4V8GDG1Bt61qkq/ZLE8EmXpI3lqd/Htv8oJr", 1402115664))) {
            fail(var0, var1, S.d("IkgeREjo+UBhi6B0CuwGyrS4R57z3t3f6JSv5twDRmIzPwwGnW9Ieg==", 1557118765), 4611686018427387903L);
            return;
         }

         Recovered_2w.HttpResult var4 = Recovered_2w.get(
            S.d("SAbXapDL8HoWC/PgaU4UUD27rWduQzFVZ9BFaDuUz0hY+H852hWKKShY8zgT7wPan/y5Om8SVYDXu6d3nl2DsOryLKRszlFKa9HiH5BtywSxpVb7z33coJM5Z9HuQFi6", -1635431272)
               + var1,
            5000
         );
         if (var4.code == 204 || var4.code == 404) {
            fail(var0, var1, S.d("8hPNItYmWpft17tA8bc2i84CXl1GLtsMX0wfmO07Od2c78cwSq1IcVTn", 1425834533) + var1, 600000L);
            return;
         }

         if (var4.code != 200 || var4.json == null || !var4.json.has(S.d("pu6EWg==", 861774540))) {
            fail(var0, var1, S.d("gvobwGbq2qPyqa/f1VN/s9Kla5YnLqfYf2cD6Cu9gs8=", 1897343087) + var4.code, 60000L);
            return;
         }

         GameProfile var3 = new GameProfile(
            dashed(var4.json.get(S.d("EA4SlA==", -379324816)).getAsString()), var4.json.get(S.d("IdtSiyjtE8Q=", -1006617510)).getAsString()
         );
         if (!var3.getProperties().containsKey(S.d("ZxB0j4GhqA6zozKmJADP4Q==", 421515575))) {
            var3 = var2.getSessionService().fillProfileProperties(var3, true);
         }

         if (!var3.getProperties().containsKey(S.d("kt2CmvmVAGHED1qVsF4IYw==", -602226868))) {
            fail(
               var0,
               var1,
               S.d(
                  "rbmzMQ+puLrDTkCesDEgu8qtrUGhBMWLcDH79b5BO5B0QJud0RQ+NkAuuzoHJVgPXG0wYVVqNMrNnPXNU5ZGCiy5dd+g0N4SPvktQ3jBtq7K7AqE0+2G6FpSfZea8KuGFcP43kQfNdUjzL+vmCsICZu1b9P1dQ==",
                  1566900429
               ),
               60000L
            );
            return;
         }

         final GameProfile var5 = var3;
         var2.addScheduledTask(new Runnable() {
            @Override
            public void run() {
               Recovered_20.load(var2, var0, var5);
            }
         });
      } catch (Throwable var6) {
         fail(var0, var1, String.valueOf(var6.getMessage()), 60000L);
      }
   }

   private static void load(Minecraft var0, final Recovered_20.Skin var1, GameProfile var2) {
      Map var3;
      try {
         var3 = var0.getSessionService().getTextures(var2, false);
      } catch (Throwable var6) {
         var3 = new HashMap();
      }

      MinecraftProfileTexture var4 = (MinecraftProfileTexture)var3.get(Type.SKIN);
      if (var4 == null) {
         var1.model = DefaultPlayerSkin.getSkinType(var2.getId());
         var1.location = DefaultPlayerSkin.getDefaultSkin(var2.getId());
         var1.loading = false;
      } else {
         final String var5 = var4.getMetadata(S.d("Rh0jYUZLrIS0GQ==", 1428091037)) == null
            ? S.d("PWYjUklO3yPveqw/xdA=", 8167661)
            : var4.getMetadata(S.d("JdytltfaTaBaig==", -2013369161));
         var0.getSkinManager().loadSkin(var4, Type.SKIN, new SkinAvailableCallback() {
            public void skinAvailable(Type var1x, ResourceLocation var2x, MinecraftProfileTexture var3x) {
               if (var1x == Type.SKIN) {
                  var1.model = var5;
                  var1.location = var2x;
                  var1.loading = false;
               }
            }
         });
      }
   }

   private static void fail(Recovered_20.Skin var0, final String var1, final String var2, long var3) {
      var0.retryAt = System.currentTimeMillis() + var3;
      var0.loading = false;
      if (!var0.reported) {
         var0.reported = true;
         final Minecraft var5 = Minecraft.getMinecraft();
         var5.addScheduledTask(
            new Runnable() {
               @Override
               public void run() {
                  if (var5.thePlayer != null) {
                     var5.thePlayer
                        .addChatMessage(
                           new ChatComponentText(
                              Conditions.prefix(S.d("ZppCx+h/X0E9gm/f17Y4FHnU5Pw=", 1055775076))
                                 + S.d("pAQrkxFz2CCS5FwmZ8GSywqBbe4dCp7jUDtiMM+3W6E=", 327414664)
                                 + var1
                                 + S.d("iqQjwYXUTFY=", 2038412432)
                                 + var2
                           )
                        );
                  }
               }
            }
         );
      }
   }

   private static UUID dashed(String var0) {
      return UUID.fromString(
         var0.replaceFirst(
            S.d("tiDLyso9oduhx/ivsVllNtHSR2uZ46PXwWa3qj/qOLeq5JG4sNX9eZBETNFRbI4kJ+VrMCXguzSFwpr56gl8MIfTw66D/FEl", 26917062),
            S.d("q4XC5d3HwsrNtkziXaKQezCMTWzGQlKqqhWaPQ==", -617074043)
         )
      );
   }

   private static final class Skin {
      volatile ResourceLocation location;
      volatile String model;
      volatile boolean loading;
      volatile long retryAt;
      boolean reported;

      private Skin() {
      }
   }
}
