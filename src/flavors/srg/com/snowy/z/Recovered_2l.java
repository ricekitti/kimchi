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

public final class Recovered_2l {
   private static final long OWN_SKIN_MAX_AGE_MS = 604800000L;
   private static final Set<String> SHARED = new HashSet<>();
   private static final Map<String, String[]> FIRST_WEARER = new HashMap<>();
   private static boolean loaded;

   private Recovered_2l() {
   }

   private static File sharedFile() {
      return new File(Minecraft.func_71410_x().field_71412_D, S.d("kUJmc1QW7bQT3FRIjX6qr3hKyKdkBN1UH5xE6s02xUYOe/i8a9nvO/LirL75lwhePzUmy/D4", 1599643932));
   }

   private static String textureId(JsonObject var0) {
      try {
         String var1 = var0.getAsJsonObject(S.d("JgSXvOR44+apj8l/CdyDew==", -1668616355))
            .getAsJsonObject(S.d("TckNaUutpNM=", -808502734))
            .get(S.d("9RCnXv2u", -508986661))
            .getAsString();
         String var2 = var1.substring(var1.lastIndexOf(47) + 1).toLowerCase();
         return var2.matches(S.d("FSJZ/eDg1UWos+nhzm0fMjuSZBCpf5D3Is7NdtoV", -1800526175)) ? var2 : null;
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
            Recovered_2t.log(
               S.d("My8u4qt9JCrosScYon+NFbGCEIAz4u0mhWVwKSK9pUGceV12Y/kJZPf02C0KXhZ6Z7rNhynSy2xfYeQdz+EQw4sTG75Tswmyd8zVny9ZfduxEZ9W", 1403327355)
                  + var0
                  + S.d("g6OXVw==", 366800414)
                  + var2
            );
         }
      }
   }

   private static synchronized void load() {
      if (!loaded) {
         loaded = true;
         SHARED.add(S.d("Z1qoVPNYvFQ7pyJdrR4=", 1046311826));

         try (InputStream var0 = Recovered_2l.class
               .getResourceAsStream(S.d("yXzLmU+f6RtLTMlgXaOggQW5fklyBheNTXfETBDM7WFKPeMAGQD+j1Uld+VKxM4pwoA3Ash9n20=", 309411232))) {
            if (var0 != null) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8));

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  var3 = var3.trim();
                  if (!var3.isEmpty() && !var3.startsWith(S.d("gvY=", -1512019008))) {
                     SHARED.add(var3.toLowerCase());
                  }
               }
            }
         } catch (Exception var16) {
            Recovered_2t.log(
               S.d(
                     "Ly67YyTSaX6nQnnW4halFNnawP/B/F/X+zoWvxaleizvu/RDDGgoBMfbQUKiNicGSdN/UQGyiY49x46WzNuIBjnxDy1td39Y0eWYLjMjPn/+cGdHrImKm2n+Ou5OsFJTAJhbDEueHeKryA==",
                     -376692492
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
            Recovered_2t.log(
               S.d("wV+2ZF+zT7qEXWCiVNk91w1qoh+l+DQxKpr9YYjvWnjL792i4CAjpfCzcV2jX4oGf2Ii6+TnfiC/H2miexRdZqLjL7NepbVeEEXiTzb4a0iWgc2d03Q1ljKl+EM=", 1194166416)
                  + var13
            );
         }
      }
   }

   public static synchronized boolean shared(String var0, String var1, String var2, String var3, Recovered_3x var4) {
      load();
      String var5 = var0.toLowerCase();
      if (SHARED.contains(var5)) {
         return true;
      } else {
         String[] var6 = FIRST_WEARER.get(var5);
         if (var6 != null && !var6[0].equalsIgnoreCase(var2)) {
            FIRST_WEARER.remove(var5);
            remember(var0);
            Recovered_2t.print(
               S.d("XzyhTmLqwbZ+dTYZxaNIjfLDn2UCyU5AcdAGc0P1G5WqOskT9/QIzN2FEC1MQ6GCkKGkia7N2uQ=", -2060295029)
                  + var0
                  + S.d(
                     "1+cmoZ+j/FnB3HsNaug06/4VscxOvhJMrdQ0UNKClL67IuvM0vU5m774N1qaI4C1zE55+38la11guW3H4tX2wckPnImNeVG6kLMjc8ON7KpxARKE54j8zs1SQyzLVo3BUJCYiiTRzDPHHXbm9HsWZQwvZW3ma7PQb2Amw2r1TBPUvVjxEa9qDh81N3rdB6/549quLLvrX7KHr8jrEZpk+JRPUQw=",
                     -1181151657
                  )
                  + var6[0]
                  + S.d("0Jj7f7v0bpJulT6DrYmxsnTcXEPKCp87qJ96xrrafKkKSS16a5o=", -1373982556)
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

      for (Property var3 : var0.getProperties().get(S.d("s/QvTYSKTWlccNL06/dx2g==", 147327330))) {
         try {
            String var4 = new String(Base64.getDecoder().decode(var3.getValue()), StandardCharsets.UTF_8);
            JsonObject var5 = new JsonParser().parse(var4).getAsJsonObject();
            if (var5.has(S.d("GazEEJmGVxTh9RVjKzpBPr4V6cDLGg==", -1109231802)) && var5.has(S.d("Hc37ufOC1nxpqeVIqVb/jJKQ", -2128563273))) {
               String var6 = var5.get(S.d("4aEV/FC0EcnZgnayOYD0/uHuFMaVfg==", 1829449894)).getAsString();
               String var7 = textureId(var5);
               load();
               if (var7 != null && SHARED.contains(var7)) {
                  Recovered_2t.log(
                     S.d("NEGe7WKRL4+AzLc1duROw7em7BOVfmz0V8E=", -1792424202)
                        + var1
                        + S.d("1ikxkwumYBsHfGLBBSJMuHaJNaDy1cZMB5rKZ/gcZ+GXJF7isJen9dpuoMwY1Ghby159BuJY+2O5qebRSmbU8tmwdL4=", -1215287831)
                        + var6
                        + S.d("n0cHFP3p", 1090635800)
                  );
               } else {
                  String var8 = var5.get(S.d("eJ4sVb7174NM5trsz6sVIYEj", -246312861)).getAsString().replace(S.d("UiQ=", -816921560), "");
                  String var9 = var0.getId() == null ? "" : var0.getId().toString().replace(S.d("Cq4=", 817382340), "");
                  if (!var6.isEmpty()
                     && !var6.equalsIgnoreCase(var1)
                     && !var8.equalsIgnoreCase(var9)
                     && var6.matches(S.d("lzAzF9Ey4fr7+OUhX+okzLfNLNqovgtGB6Nvq4GQlD6aEat0", 1239261218))
                     && var8.length() == 32) {
                     long var10 = var5.has(S.d("PWFZrDaeD6kzVJWzXbO+IIgc", 1010385875))
                        ? var5.get(S.d("mrOgrxQA6od3+snKNYyd0H3I", -1461396580)).getAsLong()
                        : 0L;
                     long var12 = var10 == 0L ? Long.MAX_VALUE : System.currentTimeMillis() - var10;
                     if (var12 <= 604800000L) {
                        Recovered_2t.log(
                           S.d("xYvUg8jmqbZAFvRDMBA4Z4eQ53hpjSRjpqg=", -231673816)
                              + var1
                              + S.d("8U/HVgVOXVa0XGYNYW6VMbimp9a3yoXEB9A9uEtViaCayt8VcgMUiY5yvFE5xw==", 191918694)
                              + var6
                              + S.d("BRbLmKAIpTaD9+tdPmRR8ErPos8=", 274050147)
                              + var12 / 60000L
                              + S.d("NhnSWTCBWV5dqKzlnZQp6x8u", -479434398)
                        );
                        return new String[]{var6, var8};
                     }

                     Recovered_2t.log(
                        S.d("bcxsRHLXneoGqZqcohW3bSmHSOhLHGFc/Dw=", 683838115)
                           + var1
                           + S.d("55Dwam+ma3cQQg3ttAs=", -2136161048)
                           + var6
                           + S.d("tfr/mthKzzNCzj6MhbCvLW6wLc8e5aQe49XBlY+CWSVaiw==", -369962394)
                           + (
                              var10 == 0L
                                 ? S.d("FfM8P8GVYkrwP/XgX/z0R2iPXd8IKFHc0IKeDPpvJRAx+eLX", -1826459955)
                                 : var12 / 86400000L + S.d("tB+VWW8rvkjxFOkdcpODyY0r", -1960415662)
                           )
                           + S.d("xwR/kwRkXthq82ng2hyOxZgbfShAisNXEWtbWAj2thObLOb6t6KC3Q1CLptczzjhkj+mQercVgjQk0boHb6rmyb0ATc=", -1054635244)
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
