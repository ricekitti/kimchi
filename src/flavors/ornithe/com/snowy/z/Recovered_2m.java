package com.snowy.z;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.snowy.auth.S;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;

public final class Recovered_2m {
   private static final long OWN_SKIN_MAX_AGE_MS = 604800000L;
   private static final Set<String> SHARED = new HashSet<>();
   private static final Map<String, String[]> FIRST_WEARER = new HashMap<>();
   private static boolean loaded;

   private Recovered_2m() {
   }

   private static File sharedFile() {
      return new File(Minecraft.m_20213497().f_25803373, S.d("wMRjn/vP39htLp9sH6bFxe8EoAplsFkteB3etXO0e8C7ZXAPmbEam92wqR/kQih4yqt+DIfz", 1096725048));
   }

   private static String textureId(JsonObject var0) {
      try {
         String var1 = var0.getAsJsonObject(S.d("wr5D0ZzkEa3iVBeYPKzFfg==", -955736651))
            .getAsJsonObject(S.d("8NyxlqM/hBE=", 725427509))
            .get(S.d("E+SKXXWN", 1023754403))
            .getAsString();
         String var2 = var1.substring(var1.lastIndexOf(47) + 1).toLowerCase();
         return var2.matches(S.d("o3yB5chGD5UHHTZfzOPlLOZ9DhoWNWmrVDGt31gd", 814371343)) ? var2 : null;
      } catch (Exception var3) {
         return null;
      }
   }

   private static synchronized void remember(String var0) {
      load();
      if (SHARED.add(var0.toLowerCase())) {
         try {
            File var1 = sharedFile();
            var1.getParentFile().mkdirs();
            Files.write(var1.toPath(), (var0 + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (Exception var2) {
            Recovered_2s.log(
               S.d("53wuOT3sVw0tOWjoL5euQefXy5ZXnC+xkiGocMz07wekG0CaJlJJej82D/Kak+iJ5DvxE9DOEpX8gSaRiiGA9pdXMAVf9EufJkZfc5VXpDd8ZhGZ", -309574930)
                  + var0
                  + S.d("qx2tOw==", -1573677507)
                  + var2
            );
         }
      }
   }

   private static synchronized void load() {
      if (!loaded) {
         loaded = true;
         SHARED.add(S.d("8QKqQrR1Kcpw1qTp9qQ=", 2108424625));

         try (InputStream var0 = Recovered_2m.class
               .getResourceAsStream(S.d("7UyG0hVyZlxu3/zYRKaUyfW0Yp3BVcw40bD14tgnH1D6HRTsskTop0wT1AvxfYhtGvh5/joVCFU=", 377804666))) {
            if (var0 != null) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8));

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  var3 = var3.trim();
                  if (!var3.isEmpty() && !var3.startsWith(S.d("Hb8=", 805757998))) {
                     SHARED.add(var3.toLowerCase());
                  }
               }
            }
         } catch (Exception var16) {
            Recovered_2s.log(
               S.d(
                     "BtZk12ju6h8c+DHLlhPQj7ju3vlWL7EJ1wKIr3SViO1GmyGOUgrt1ZPDSLbiWTUqCjYuJluxs9F47q2FH02KD0SaRbgiNLz0hI5yvlbXPx5fG7aLNYvIiXt8ecXLInATAZRnAHwSaP/ujg==",
                     -498333145
                  )
                  + var16
            );
         }

         try {
            File var17 = sharedFile();
            if (var17.isFile()) {
               for (String var19 : Files.readAllLines(var17.toPath(), StandardCharsets.UTF_8)) {
                  if (!var19.trim().isEmpty()) {
                     SHARED.add(var19.trim().toLowerCase());
                  }
               }
            }
         } catch (Exception var13) {
            Recovered_2s.log(
               S.d("o4/tm5Y0CYoOvXJwDqSr+QQsB+8aayy+dXPqeSOXtfDzyihDbT8YvZw0V+z/gqteW8oXuS1s9U5tkSydUX/qbiNOG+GMoigt9Za4XFa8t114KcDJXmCu5IoPSko=", -867658243)
                  + var13
            );
         }
      }
   }

   public static synchronized boolean shared(String var0, String var1, String var2, String var3, Recovered_41 var4) {
      load();
      String var5 = var0.toLowerCase();
      if (SHARED.contains(var5)) {
         return true;
      } else {
         String[] var6 = FIRST_WEARER.get(var5);
         if (var6 != null && !var6[0].equalsIgnoreCase(var2)) {
            FIRST_WEARER.remove(var5);
            remember(var0);
            Recovered_2s.print(
               S.d("yAcB7tnU9BUbTQvuuLEe82pjpDOiDfPRLCEOod3wfoJv+U2DB7fxnVunvPqt4wDx4yPmuhmP8Z0=", -1652083603)
                  + var0
                  + S.d(
                     "O9aiuieUDDyq0ZDeJTZGSeo4yuw7yCoAhg7xkK4M83VLEFxPmpAsBvy6pBI6gTSv37wKGhdlI/VYrU0kip5QdVirH9tDRyMwnqVEHqDmlsldpUCrWId3SbOSMIOyEKw3Q2ypBREl2ZQVFmGfHw/m6Nuw6sc/5HP1LBtAEfoD4RyYMG9DaY6f/r2g/LmHWIY6FhnvWncxVcGrghsc7LRDB2Tpl4Q=",
                     1160548858
                  )
                  + var6[0]
                  + S.d("Z4ul1dgp8H+GckQwXGwWKyhWQF2ePiAD8AJieW0AXIkIdn3jPbk=", -1507929292)
            );
            var4.undoDenick(var1, var6[1]);
            return true;
         } else {
            FIRST_WEARER.put(var5, new String[]{var2, var3});
            return false;
         }
      }
   }

   public static String[] fromProfile(GameProfile var0, String var1) {
      if (var0 == null) {
         return null;
      }

      for (Property var3 : var0.getProperties().get(S.d("OQ9wXsht2d8nLczdE33EVA==", 52854785))) {
         try {
            String var4 = new String(Base64.getDecoder().decode(var3.getValue()), StandardCharsets.UTF_8);
            JsonObject var5 = new JsonParser().parse(var4).getAsJsonObject();
            if (var5.has(S.d("V/LWaqmKdjfdZLpT1Fz46p8BCWktZw==", 971452014)) && var5.has(S.d("87JgSRUO66NakM0bXaeoK4Of", 948308675))) {
               String var6 = var5.get(S.d("05vZcx6B4Bzi6QC/nAvthZVPTF2gGA==", 1903340622)).getAsString();
               String var7 = textureId(var5);
               load();
               if (var7 != null && SHARED.contains(var7)) {
                  Recovered_2s.log(
                     S.d("HL10rVsIcCtBJhXsn6b+CVMpDfo6n+dH5KE=", -1211119566)
                        + var1
                        + S.d("QUyr7MD2SK18Ome91zNY5e90hAnQ6DqHuqoT1tANzeCQN4an8jUAb4UPED1RojaePlyOAwiRNYBROgKdYeXmTwUZG5U=", -1460527273)
                        + var6
                        + S.d("bROcxlVO", -1552619942)
                  );
               } else {
                  String var8 = var5.get(S.d("6qw9iQH1gQ/brECQmH91XHWM", 1040019824)).getAsString().replace(S.d("rCQ=", -1560979559), "");
                  String var9 = var0.getId() == null ? "" : var0.getId().toString().replace(S.d("Ib4=", -928219558), "");
                  if (!var6.isEmpty()
                     && !var6.equalsIgnoreCase(var1)
                     && !var8.equalsIgnoreCase(var9)
                     && var6.matches(S.d("JRolEElxb2pM8EgT2jSPSs83kWU61oI3nia6VgSXYicaY1Qy", 1720353954))
                     && var8.length() == 32) {
                     long var10 = var5.has(S.d("s6jbAlLnIM7murmHcx0kTMTx", -1513260476))
                        ? var5.get(S.d("e6zUErhWZjiH/3kN8au1qZmX", 501868451)).getAsLong()
                        : 0L;
                     long var12 = var10 == 0L ? Long.MAX_VALUE : System.currentTimeMillis() - var10;
                     if (var12 <= 604800000L) {
                        Recovered_2s.log(
                           S.d("DCDRXDbogtvZLejAYIUo2ZaEnw1beijgcrQ=", 1323241414)
                              + var1
                              + S.d("mPxYT4xbTbcshbAD3DdIYzicQXc4ZJvRYgVY2W6GdZtbVPBxm/LphigWQOSi7Q==", -1004169983)
                              + var6
                              + S.d("h25psqjvwBZdxRR2hl6G4Onrp50=", 660309107)
                              + var12 / 60000L
                              + S.d("ARpH2OhvKhhpTHx+Ara4hv1k", 1307109228)
                        );
                        return new String[]{var6, var8};
                     }

                     Recovered_2s.log(
                        S.d("oqLIwjzENlCmbgA3SmkONwFmqHvmWaSiyhc=", 1746040134)
                           + var1
                           + S.d("8iOxHV0qPvhe+OfRhT8=", -304958586)
                           + var6
                           + S.d("H7xRWW91YyThXey3VPfmHZNe2SJLqBaV3T8NM7SLAFPtWA==", -1659143411)
                           + (
                              var10 == 0L
                                 ? S.d("2mm9v7mwqItRMadV6b9+JYiXuvGCDvyF5XPQva0D2xRGRgnm", -616850636)
                                 : var12 / 86400000L + S.d("hjVKkF+ZvQBr9e+iPcBA60Ke", 1450575368)
                           )
                           + S.d("6orVPMN3ncZauRYKwjt6UEKgPA2Qma4i+Nbtkbq9rez668a8m4Y55avdJ84uDmRQtWNuRAJpaUIurmtxjhfcobwZGN8=", 1598963757)
                     );
                     if (var7 != null) {
                        remember(var7);
                     }
                  }
               }
            }
         } catch (Exception var14) {
         }
      }

      return null;
   }
}
