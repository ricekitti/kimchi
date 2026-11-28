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

final class Recovered_1 {
   private static final long RETRY_MS = 60000L;
   private static final long NO_SUCH_PLAYER_RETRY_MS = 600000L;
   private static final ExecutorService LOOKUPS = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, S.d("Is7jmO++NRMyi7J6fdmpnSciwf+6D672", 1997505581));
      var1.setDaemon(true);
      return var1;
   });
   private static final Map<String, Recovered_1.Skin> SKINS = new HashMap<>();

   private Recovered_1() {
   }

   static jy location(String var0) {
      Recovered_1.Skin var1 = skin(var0);
      return var1 == null ? null : var1.location;
   }

   static String model(String var0) {
      Recovered_1.Skin var1 = skin(var0);
      return var1 != null && var1.location != null ? var1.model : null;
   }

   private static Recovered_1.Skin skin(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase(Locale.ROOT);
         Recovered_1.Skin var2;
         synchronized (SKINS) {
            var2 = SKINS.get(var1);
            if (var2 == null) {
               var2 = new Recovered_1.Skin();
               SKINS.put(var1, var2);
            }
         }

         if (var2.location == null && !var2.loading && System.currentTimeMillis() >= var2.retryAt) {
            var2.loading = true;
            final Recovered_1.Skin var6 = var2;
            final String var4 = var0;
            LOOKUPS.submit(new Runnable() {
               @Override
               public void run() {
                  Recovered_1.lookUp(var6, var4);
               }
            });
         }

         return var2;
      } else {
         return null;
      }
   }

   private static void lookUp(final Recovered_1.Skin var0, String var1) {
      final ave var2 = ave.A();

      try {
         if (!var1.matches(S.d("B9kKhp+7G+jbl/7cizmTl03Yr3YEly6LfGGk0qvd7N5Gq7gp", 1689588070))) {
            fail(var0, var1, S.d("5syNZkSB6DMy4gZ7mXRa2Gw8fc28eGiLROWdAoTF8aOJ9C4PfuDHmw==", 1505199770), 4611686018427387903L);
            return;
         }

         Recovered_7.HttpResult var4 = Recovered_7.get(
            S.d("4vSJy+nC/MhKjBwlLfWRSFDyY9K11XrL0Wx/QzZK3K2WZhxTPTdga+EGeoXkIjJAT2BmtDYHn+HQgmGbPHSlQrZH1dR0Pcf9e/KiUZqtql7tVvFPsGt/Njah5Qrlj46l", -325800540)
               + var1,
            5000
         );
         if (var4.code == 204 || var4.code == 404) {
            fail(var0, var1, S.d("1EtPoaeL5Knp3gR9pOLeXPXs7XMu8jBJRaDjZqAeY6j2g9sYdGERFtOg", 1597441237) + var1, 600000L);
            return;
         }

         if (var4.code != 200 || var4.json == null || !var4.json.has(S.d("gQx9sA==", -2090848626))) {
            fail(var0, var1, S.d("L09gIUIq3L0E+JMTgTs95AAQKRqgq2DRd1ejOGI96PM=", -1492186091) + var4.code, 60000L);
            return;
         }

         GameProfile var3 = new GameProfile(
            dashed(var4.json.get(S.d("E6cK1w==", 1504121970)).getAsString()), var4.json.get(S.d("DeV4iCXI3co=", -1868588196)).getAsString()
         );
         if (!var3.getProperties().containsKey(S.d("tWGRWM2sMcma2PkU3UlIbw==", 645063674))) {
            var3 = var2.aa().fillProfileProperties(var3, true);
         }

         if (!var3.getProperties().containsKey(S.d("kGYNZsySTCzAw26U5ajPiw==", -1121549789))) {
            fail(
               var0,
               var1,
               S.d(
                  "sLVG6iPnRSBpgrcDPSUpB96mi5Qp8T4ydRr4R373gHOBLiAPxzasM1fkb7Y6CJ7rsXlxR0gWDrOMdCsv4feuV+sC/w5Ysg42fF/kDGVUv06HuuXqBUTmB/8G4l7GzoRTxZ+xDYQrTXNnvXG++FiDLLfIBmteSQ==",
                  869674332
               ),
               60000L
            );
            return;
         }

         final GameProfile var5 = var3;
         var2.a(new Runnable() {
            @Override
            public void run() {
               Recovered_1.load(var2, var0, var5);
            }
         });
      } catch (Throwable var6) {
         fail(var0, var1, String.valueOf(var6.getMessage()), 60000L);
      }
   }

   private static void load(ave var0, final Recovered_1.Skin var1, GameProfile var2) {
      Map var3;
      try {
         var3 = var0.aa().getTextures(var2, false);
      } catch (Throwable var6) {
         var3 = new HashMap();
      }

      MinecraftProfileTexture var4 = (MinecraftProfileTexture)var3.get(Type.SKIN);
      if (var4 == null) {
         var1.model = bmz.b(var2.getId());
         var1.location = bmz.a(var2.getId());
         var1.loading = false;
      } else {
         final String var5 = var4.getMetadata(S.d("g024xaiCmB14Cg==", -1137421607)) == null
            ? S.d("GQJOe/LjUoyiYh9qMeI=", 268049579)
            : var4.getMetadata(S.d("Nky31N3KCSr3Sg==", 1896387019));
         var0.ab().a(var4, Type.SKIN, new bnp.a() {
            public void a(Type var1x, jy var2x, MinecraftProfileTexture var3x) {
               if (var1x == Type.SKIN) {
                  var1.model = var5;
                  var1.location = var2x;
                  var1.loading = false;
               }
            }
         });
      }
   }

   private static void fail(Recovered_1.Skin var0, final String var1, final String var2, long var3) {
      var0.retryAt = System.currentTimeMillis() + var3;
      var0.loading = false;
      if (!var0.reported) {
         var0.reported = true;
         final ave var5 = ave.A();
         var5.a(
            new Runnable() {
               @Override
               public void run() {
                  if (var5.h != null) {
                     var5.h
                        .a(
                           new fa(
                              Conditions.prefix(S.d("ALDWSHIYRGmLr+1wRH2HUafH7jM=", -628843239))
                                 + S.d("bg+ShlO/9fu7tvW5C62YFzJDcTzhbjzpfkLYkZdyzts=", -53104622)
                                 + var1
                                 + S.d("HVxWk6tG8G8=", 683627393)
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
            S.d("dAiQaFmwZbAkDp6XuwRKIzKVRejQFZqtNFVVKnOXg7DbjRvItL4imAZvxt1YQa37/LeDF5SAHc96ZqHTxz4/mSH0LWoPaiip", -355605002),
            S.d("cWfNtd3oj0JsRFhqgMquzgiFSGPq5LMNFtad3A==", 1191330325)
         )
      );
   }

   private static final class Skin {
      volatile jy location;
      volatile String model;
      volatile boolean loading;
      volatile long retryAt;
      boolean reported;

      private Skin() {
      }
   }
}
