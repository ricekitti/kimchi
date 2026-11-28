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

final class Recovered_0 {
   private static final long RETRY_MS = 60000L;
   private static final long NO_SUCH_PLAYER_RETRY_MS = 600000L;
   private static final ExecutorService LOOKUPS = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, S.d("8OvHKmfI4SzM8H/rgjFQyfpTS/ibQQ==", 1779749100));
      var1.setDaemon(true);
      return var1;
   });
   private static final Map<String, Recovered_0.Skin> SKINS = new HashMap<>();

   private Recovered_0() {
   }

   static ResourceLocation location(String var0) {
      Recovered_0.Skin var1 = skin(var0);
      return var1 == null ? null : var1.location;
   }

   static String model(String var0) {
      Recovered_0.Skin var1 = skin(var0);
      return var1 != null && var1.location != null ? var1.model : null;
   }

   private static Recovered_0.Skin skin(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase(Locale.ROOT);
         Recovered_0.Skin var2;
         synchronized (SKINS) {
            var2 = SKINS.get(var1);
            if (var2 == null) {
               var2 = new Recovered_0.Skin();
               SKINS.put(var1, var2);
            }
         }

         if (var2.location == null && !var2.loading && System.currentTimeMillis() >= var2.retryAt) {
            var2.loading = true;
            final Recovered_0.Skin var6 = var2;
            final String var4 = var0;
            LOOKUPS.submit(new Runnable() {
               @Override
               public void run() {
                  Recovered_0.lookUp(var6, var4);
               }
            });
         }

         return var2;
      } else {
         return null;
      }
   }

   private static void lookUp(final Recovered_0.Skin var0, String var1) {
      final Minecraft var2 = Minecraft.func_71410_x();

      try {
         if (!var1.matches(S.d("W3bOLsrPv6X0772D1vwYOxCl29GoIF9YTVIpfihkezPYVliW", 66012922))) {
            fail(var0, var1, S.d("vEOc8zeB8n6EN1G0ZXlz0dEPDf+IUZemNtEtz2H1hq3Pq2OA5u2hSg==", 842702769), 4611686018427387903L);
            return;
         }

         Recovered_5.HttpResult var4 = Recovered_5.get(
            S.d("Ofg5g8thi1Por81znY8Bv9PM/CPo8MI4/6ujQw4ZkFFM8CbL9mS60biQQ5Sfpt0hh6evMPSjfIV8BaqFKGSFrVxsAqj4KCV88ABOjlEHe/KrhCF/JFl9vKNjCaky4czW", -1780486259)
               + var1,
            5000
         );
         if (var4.code == 204 || var4.code == 404) {
            fail(var0, var1, S.d("kr1n8HjrasS13k9itBM1XhuWFmIOyiK//y9/2oRE3Lh48IFnzGC7S6ZI", 259527015) + var1, 600000L);
            return;
         }

         if (var4.code != 200 || var4.json == null || !var4.json.has(S.d("EFHdWQ==", -1924523967))) {
            fail(var0, var1, S.d("n0Sjt62/BMFdnDPhwdzmG6Mpu06P/hollzYvCmbTJQg=", -2072096407) + var4.code, 60000L);
            return;
         }

         GameProfile var3 = new GameProfile(
            dashed(var4.json.get(S.d("LE1HWg==", 1473202699)).getAsString()), var4.json.get(S.d("xdykK0PIVTE=", 293544521)).getAsString()
         );
         if (!var3.getProperties().containsKey(S.d("graUCLmEMpxufwU1gPvoBQ==", -908315358))) {
            var3 = var2.func_152347_ac().fillProfileProperties(var3, true);
         }

         if (!var3.getProperties().containsKey(S.d("7esBAWmTXiEfkdL0KpAe0w==", 2088777448))) {
            fail(
               var0,
               var1,
               S.d(
                  "El3iIia7sjjNcRE6+Kw/Adn+0OUJgxcCrpA3cmSzLicyzuBF31PIp82Z1uwLAYylY5jBcPsmcRBA9aiRHAhpMYR0tUJwYPPGVwLFLnmNYM2dAnFk+8SuF076Z+bTLEK6/De6vAvxrRelVMUv2cqX61ZXXIqGjQ==",
                  -1587365229
               ),
               60000L
            );
            return;
         }

         final GameProfile var5 = var3;
         var2.func_152344_a(new Runnable() {
            @Override
            public void run() {
               Recovered_0.load(var2, var0, var5);
            }
         });
      } catch (Throwable var6) {
         fail(var0, var1, String.valueOf(var6.getMessage()), 60000L);
      }
   }

   private static void load(Minecraft var0, final Recovered_0.Skin var1, GameProfile var2) {
      Map var3;
      try {
         var3 = var0.func_152347_ac().getTextures(var2, false);
      } catch (Throwable var6) {
         var3 = new HashMap();
      }

      MinecraftProfileTexture var4 = (MinecraftProfileTexture)var3.get(Type.SKIN);
      if (var4 == null) {
         var1.model = DefaultPlayerSkin.func_177332_b(var2.getId());
         var1.location = DefaultPlayerSkin.func_177334_a(var2.getId());
         var1.loading = false;
      } else {
         final String var5 = var4.getMetadata(S.d("Fob+sDtuXuJEag==", -1744607216)) == null
            ? S.d("cBJ4P6SVgh5q7kb7ujk=", -865886705)
            : var4.getMetadata(S.d("TV6mP41Heyckcg==", 2093531225));
         var0.func_152342_ad().func_152789_a(var4, Type.SKIN, new SkinAvailableCallback() {
            public void func_180521_a(Type var1x, ResourceLocation var2x, MinecraftProfileTexture var3x) {
               if (var1x == Type.SKIN) {
                  var1.model = var5;
                  var1.location = var2x;
                  var1.loading = false;
               }
            }
         });
      }
   }

   private static void fail(Recovered_0.Skin var0, final String var1, final String var2, long var3) {
      var0.retryAt = System.currentTimeMillis() + var3;
      var0.loading = false;
      if (!var0.reported) {
         var0.reported = true;
         final Minecraft var5 = Minecraft.func_71410_x();
         var5.func_152344_a(
            new Runnable() {
               @Override
               public void run() {
                  if (var5.field_71439_g != null) {
                     var5.field_71439_g
                        .func_145747_a(
                           new ChatComponentText(
                              Conditions.prefix(S.d("aPSreAZQ/8AeIduprj5LxFzEwC8=", 1443665817))
                                 + S.d("U804m1MeC6BRpOB98ikp0ITOLF0LBbkuJQSWM9VBXDk=", 1949093666)
                                 + var1
                                 + S.d("1FCCn1OWBu4=", -307508429)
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
            S.d("eerdXEKX7QN0Nzg+wFXizJKFr4UWKreEy8s2qF5vWGemFwrPWjLjjYFGiLqZJ+buF3izBRSicYZLpgoPT4xYVN9QmlSvLhCK", 1167487253),
            S.d("zyTb48HajciV7khsVRPEox0GOmkpc5KuhA3Juw==", -647488435)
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
