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

public final class Recovered_30 {
   private static final long OWN_SKIN_MAX_AGE_MS = 604800000L;
   private static final Set<String> SHARED = new HashSet<>();
   private static final Map<String, String[]> FIRST_WEARER = new HashMap<>();
   private static boolean loaded;

   private Recovered_30() {
   }

   private static File sharedFile() {
      return new File(Minecraft.getMinecraft().mcDataDir, S.d("OaTM1CEfDKQqhk8TjXkE1o8YWIYKsvsXx/hPTlO2T/1SFUPmM1cxkQtKKwAAbK3QJMNq2+x1", -243539532));
   }

   private static String textureId(JsonObject var0) {
      try {
         String var1 = var0.getAsJsonObject(S.d("l9cLTzKGMi6I17VmvMKM6w==", -1699172496))
            .getAsJsonObject(S.d("PBzWPQOhTVw=", 1928107109))
            .get(S.d("QOxkf0a/", 1307005987))
            .getAsString();
         String var2 = var1.substring(var1.lastIndexOf(47) + 1).toLowerCase();
         return var2.matches(S.d("hx8tDeCVyt/W6OBwJCSxUt2VZjQ+6Z2kOK/x8Obm", 1143726833)) ? var2 : null;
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
            Recovered_36.log(
               S.d("zZ5pkVeMTPbCj+3/oSEnZp8hIngibbMdh9bMCL0HA+xt3WuiNtSljfiOdkoU5xv+dh8vE1pPSgULYUAZgnBb9lmX1eBgvJNXVD40tEjZ3f+GB3RY", 810833286)
                  + var0
                  + S.d("z7L72A==", -1228694281)
                  + var2
            );
         }
      }
   }

   private static synchronized void load() {
      if (!loaded) {
         loaded = true;
         SHARED.add(S.d("LuKO1aVb3Wg43xylMbo=", 1227357538));

         try (InputStream var0 = Recovered_30.class
               .getResourceAsStream(S.d("9Ax6XicjzbRwREA/QsLdKhhVsvNDoHNeVZ1UKUKEEi95e0pwS/718Ul+MSdM5VsdQv0dCM5YNmM=", -208790151))) {
            if (var0 != null) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8));

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  var3 = var3.trim();
                  if (!var3.isEmpty() && !var3.startsWith(S.d("zp0=", -449081911))) {
                     SHARED.add(var3.toLowerCase());
                  }
               }
            }
         } catch (Exception var16) {
            Recovered_36.log(
               S.d(
                     "VQnW33P41k4NfP07iOv/iUu68upFPTaXGpFq2lOyBfEQ3RbfPJm/lxEvZRaXxBxaxFyRdJnvSmAwKgLNOCl/1Dv9eIAWSIadCva2wKC3yHGU1S4TizZXFOUB81+NhebgoCVTmufXkIT85g==",
                     1727672784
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
            Recovered_36.log(
               S.d("jAeVWqL9r9EYL0WN5AhDHJhriLMzKQ1qsJYOr6FFyxvULEdyFeq1eqL5M10DAguUxfmv/h7S1dumaYY+k9D17xud2e0gftqtbu3AsNC/+MlxZmcSPBqwhPlELL0=", 2056032842)
                  + var13
            );
         }
      }
   }

   public static synchronized boolean shared(String var0, String var1, String var2, String var3, Recovered_3b var4) {
      load();
      String var5 = var0.toLowerCase();
      if (SHARED.contains(var5)) {
         return true;
      } else {
         String[] var6 = FIRST_WEARER.get(var5);
         if (var6 != null && !var6[0].equalsIgnoreCase(var2)) {
            FIRST_WEARER.remove(var5);
            remember(var0);
            Recovered_36.print(
               S.d("NG4q2tV+xAl/z3Wz514V2nUV9N+vWyp5ONQCoB0bgNvGtP6E6qe6YvJ6h3EvmT+Ah+3INUOi0js=", -1991868034)
                  + var0
                  + S.d(
                     "qrYbRMUqfZN73QeB3pY2uweRT0/kTAd+kvkUBklGiVPoYLNVryGw2Qst9G8p7cjrwDjn7s/B/5jZ2Fk0lGFjfIsZobPHVXtz1/68Ba2YOEiaFba+xFM1+fCm4kZ+NnVxQsY3AxfnvBLWpuzOGXQF0IGV8Kxjw5vZuhhjbQCP6EdMlMa5Mzckv+C7qjAFXZIpL1jem+digk4UNzvNJEn9YJOOiCM=",
                     132187009
                  )
                  + var6[0]
                  + S.d("E1QNosMruGPdAMaURVu+nzZbAtfkNrb48pzXbIDczPbU6KWUQHA=", -274118399)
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

      for (Property var3 : var0.getProperties().get(S.d("kWrM+i6D2OkBCm1FFtHgBA==", 914991131))) {
         try {
            String var4 = new String(Base64.getDecoder().decode(var3.getValue()), StandardCharsets.UTF_8);
            JsonObject var5 = new JsonParser().parse(var4).getAsJsonObject();
            if (var5.has(S.d("bgEczGFOS5mzN522Mr/1KAbIo0X4dw==", 1443113483)) && var5.has(S.d("BCm439aAcG+n7Iu79HAJWKbr", -170792566))) {
               String var6 = var5.get(S.d("6eWuEbsMbbs0uKDwFUVeU7XXAiVlUg==", -297607729)).getAsString();
               String var7 = textureId(var5);
               load();
               if (var7 != null && SHARED.contains(var7)) {
                  Recovered_36.log(
                     S.d("1kb65kZu8MoRBM00vzDIgqMigSPS6mo4izE=", 1828270074)
                        + var1
                        + S.d("UIkbXr7GZGFhLu7JeD6PI3NUxeJQpRuvrw9emp1DTkCIN378ofo6RzPkD3Av8AumeTvoJ5sXz/7rg7eKiGAwoK7eD6s=", -1442493882)
                        + var6
                        + S.d("qv+ejZsR", 1706891335)
                  );
               } else {
                  String var8 = var5.get(S.d("Zdnx5qWAr6oj29ttJFe26nvz", 1349708179)).getAsString().replace(S.d("O/g=", 414271493), "");
                  String var9 = var0.getId() == null ? "" : var0.getId().toString().replace(S.d("Rjs=", -292148491), "");
                  if (!var6.isEmpty()
                     && !var6.equalsIgnoreCase(var1)
                     && !var8.equalsIgnoreCase(var9)
                     && var6.matches(S.d("vb3y8IyvSDOTYRe/qDmFVCee8p6yON9J7tmQPuZAE1Dry0sG", -2013686058))
                     && var8.length() == 32) {
                     long var10 = var5.has(S.d("OOnWmyZUEQHvBqjTHeDkSLE5", -1600354591))
                        ? var5.get(S.d("Cr/eiSKts82/EytKw8/LA7xY", -611415642)).getAsLong()
                        : 0L;
                     long var12 = var10 == 0L ? Long.MAX_VALUE : System.currentTimeMillis() - var10;
                     if (var12 <= 604800000L) {
                        Recovered_36.log(
                           S.d("GpvZ7TkFJUs9gA5wTR2z1LpSMOi+4bjpc/s=", -1110056663)
                              + var1
                              + S.d("EDbpcjClHn524r6wtzzRlJ+ZRTK8IIri5WyRyLDJVSTNKZsS4BT4tUtWPbgfxw==", -295994729)
                              + var6
                              + S.d("QTD7sYrfZ1PsEd9GEK+TfzCLqkE=", -2011181389)
                              + var12 / 60000L
                              + S.d("WM1swPkJ326Cax8XPv5uWzG5", 144605658)
                        );
                        return new String[]{var6, var8};
                     }

                     Recovered_36.log(
                        S.d("uTV48CIJIjASsjVuF3P2QFbuFWgFnS78wMM=", 1715731522)
                           + var1
                           + S.d("i5ZoFoE3fw4fGxF8kM4=", -581958780)
                           + var6
                           + S.d("afCB+tuek/j1nAbE71Z65U0pmLeoIdK/9iWVCt+ZICf+1g==", 1348707052)
                           + (
                              var10 == 0L
                                 ? S.d("tLU6DZKLbd++lYgvv/lGDH2hibBREaifq0IPsGUJm1eibiDU", -1331402452)
                                 : var12 / 86400000L + S.d("BtkkFBN6+AW2DmNpGlXuUab6", -171671614)
                           )
                           + S.d("bcnfbDjZ1myNg3ceHImVkt6vR8zzhEfU2NGEPd1Ssh98mg7JVlzWQRyo/JxtYuExugnI4u7KS6u2mK14fFk6XjeEjMw=", 403541891)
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
