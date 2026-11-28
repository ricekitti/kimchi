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
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_24605386;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_30227151.C_70826231;

final class Recovered_0 {
   private static final long RETRY_MS = 60000L;
   private static final long NO_SUCH_PLAYER_RETRY_MS = 600000L;
   private static final ExecutorService LOOKUPS = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, S.d("dY6jUhWO4joJOWbTpFiSBjyKE41MDQ==", -1917714186));
      var1.setDaemon(true);
      return var1;
   });
   private static final Map<String, Recovered_0.Skin> SKINS = new HashMap<>();

   private Recovered_0() {
   }

   static C_22168528 location(String var0) {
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
      final Minecraft var2 = Minecraft.m_20213497();

      try {
         if (!var1.matches(S.d("hHV1twCIJsFDDVWlnHr5iPcFLA/ZqJahSN31yj0ZmxaHKbSC", 1901139522))) {
            fail(var0, var1, S.d("5saZKkoA1Y/qMayE55nrADTMOCCm+Tgn1ireQt0xcLHMXOsy+kBy0Q==", 1210727790), 4611686018427387903L);
            return;
         }

         Recovered_5.HttpResult var4 = Recovered_5.get(
            S.d("Hgh03t7m5mKdR5OFFj4dcWf1EMil88dUlgg7retowLaoIvcuMaj4JV2iX4JD5luWRzdURM2zZF2nc2BKi/NK0pa8vLdg6YUx6FRVlSoxGtTwa2fVKLbvUqPNBoeUweq0", 1916026138)
               + var1,
            5000
         );
         if (var4.code == 204 || var4.code == 404) {
            fail(var0, var1, S.d("5v827D51SEsN7VW/XSYW2ukP7PWnHYxmNCarnQ+ERRCHGQdJjfrq2o9L", -1875355491) + var1, 600000L);
            return;
         }

         if (var4.code != 200 || var4.json == null || !var4.json.has(S.d("rR5WYg==", 779928926))) {
            fail(var0, var1, S.d("LC6LKGqRyp7g3S/fKK3BJ6ozD//Vr70ggcYtFpFD+jI=", 1264863628) + var4.code, 60000L);
            return;
         }

         GameProfile var3 = new GameProfile(
            dashed(var4.json.get(S.d("jsGmag==", -1221814671)).getAsString()), var4.json.get(S.d("Tr9x0dPVAHM=", -811085918)).getAsString()
         );
         if (!var3.getProperties().containsKey(S.d("SW5DBS5JRbEvMK508bd0Iw==", 328884936))) {
            var3 = var2.m_00670264().fillProfileProperties(var3, true);
         }

         if (!var3.getProperties().containsKey(S.d("BiCC/+HJ0M1Jio8Wu4QG2Q==", 2082901328))) {
            fail(
               var0,
               var1,
               S.d(
                  "WNn3LjJqPqnFYGOsbT+Uo0YQ7N11CXmaqZrs6Is4ey1oIHeaMM9W09/9lj7uammM1iZibhdhrfWVg/PzANzo9UQeA+7CdvGy0XcAupC/QIspx9ENUzdNvAvYb0x6w8JaEJ9JlPg/pheZ3/s/o0YGshWJQkpfDw==",
                  -1691068882
               ),
               60000L
            );
            return;
         }

         final GameProfile var5 = var3;
         var2.m_78135006(new Runnable() {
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
         var3 = var0.m_00670264().getTextures(var2, false);
      } catch (Throwable var6) {
         var3 = new HashMap();
      }

      MinecraftProfileTexture var4 = (MinecraftProfileTexture)var3.get(Type.SKIN);
      if (var4 == null) {
         var1.model = C_24605386.m_08049402(var2.getId());
         var1.location = C_24605386.m_86876235(var2.getId());
         var1.loading = false;
      } else {
         final String var5 = var4.getMetadata(S.d("rX0TTsS30oXwqA==", 43272571)) == null
            ? S.d("y2q2yr9aUWAe57yS1t4=", -1346090861)
            : var4.getMetadata(S.d("tkmoWDEQOMUKoQ==", 555726131));
         var0.m_00917909().m_30810890(var4, Type.SKIN, new C_70826231() {
            public void m_56425081(Type var1x, C_22168528 var2x, MinecraftProfileTexture var3x) {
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
         final Minecraft var5 = Minecraft.m_20213497();
         var5.m_78135006(
            new Runnable() {
               @Override
               public void run() {
                  if (var5.f_28396371 != null) {
                     var5.f_28396371
                        .m_28323918(
                           new C_69136080(
                              Conditions.prefix(S.d("ldM/qmzVhGb3ZtNUSkHCtJ3Lj6U=", 183601840))
                                 + S.d("uatqVLlSUpYfdmk/j+TbLJOJWS1hsWGdjpXK1DVZhrU=", 1454626979)
                                 + var1
                                 + S.d("o5lCqugC1jM=", -1915198470)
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
            S.d("g60Qw4XPqJeIcmutyweUi7vU/fPCrpgBftFqWT9oxh/vmTTkSgSpLVSeLJoTCgqbDXvz9bnEAoMvLEJTF5b4m76f97xg043D", 593536783),
            S.d("QlUJKbIsrGDPQPiW7Wqb1oLHszvaZLZ5aTkrEQ==", 331532878)
         )
      );
   }

   private static final class Skin {
      volatile C_22168528 location;
      volatile String model;
      volatile boolean loading;
      volatile long retryAt;
      boolean reported;

      private Skin() {
      }
   }
}
