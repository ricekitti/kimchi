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

public final class Recovered_2m {
   private static final long OWN_SKIN_MAX_AGE_MS = 604800000L;
   private static final Set<String> SHARED = new HashSet<>();
   private static final Map<String, String[]> FIRST_WEARER = new HashMap<>();
   private static boolean loaded;

   private Recovered_2m() {
   }

   private static File sharedFile() {
      return new File(ave.A().v, S.d("iqaqgJfNwWXAIn2EAM/qSMq/Dh8gJ16UCC0IUQ2aSGwyDlVu64QQFUke6JdX6HJUofG3I0rT", 2083289083));
   }

   private static String textureId(JsonObject var0) {
      try {
         String var1 = var0.getAsJsonObject(S.d("YgEcfKKGIeu5HeHTE4gZDw==", 1928217814))
            .getAsJsonObject(S.d("TPiX3e/JYFw=", 679464307))
            .get(S.d("t25Dv4cu", -1675534074))
            .getAsString();
         String var2 = var1.substring(var1.lastIndexOf(47) + 1).toLowerCase();
         return var2.matches(S.d("wYS5CbEq1sbdZeKdbco83R1XPKDOjHIkg76xbLwW", 133356110)) ? var2 : null;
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
               S.d("ecAbz3lFl29RuXQ1EMbDz+Zt9b+MNkv88F+FfMjv4GpOiSqmYBn79zMRHDLM7b/rtbP13ciip3uxkY8un90VoJPl4ro6FkN4ECk0PDiTz4+eRMjL", 60619862)
                  + var0
                  + S.d("Rjqrlg==", -1402951848)
                  + var2
            );
         }
      }
   }

   private static synchronized void load() {
      if (!loaded) {
         loaded = true;
         SHARED.add(S.d("bCt8uIYpgX7xrISL3Ik=", 522195477));

         try (InputStream var0 = Recovered_2m.class
               .getResourceAsStream(S.d("YL4pDLNfr6lCrAn2UokbJm49qVAYObfdUu0DnqhViEw69cy+bTli7XbRFu/DpQb+fbiGqFjaUBc=", 901412721))) {
            if (var0 != null) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8));

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  var3 = var3.trim();
                  if (!var3.isEmpty() && !var3.startsWith(S.d("LrI=", 315996290))) {
                     SHARED.add(var3.toLowerCase());
                  }
               }
            }
         } catch (Exception var16) {
            Recovered_2s.log(
               S.d(
                     "eVNYdu8TrhjxqUcLjkDTaHqOf3fA1Eo4bw1Tl/HfJxrYvM+QrKP/fC6PwAABHxA+3HZeSvc6FynFVIBzUPTVgFkEytQFoIO3JxZ5h7iIoatujH9vbEHpaszTmo7lHj7Ib4a2IEcedQdZ2w==",
                     55292647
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
               S.d("Y3GywqXTsSAD5+TITQzl5sjZO4qmT7z/dgfvxy2PYb+QYJvuTs2caqwlyv+VJEEx3Rvm3HeKEaztd1GzOAUn0Xv176EuXQrEX1C1NJ/tAgRAlj4o/PNO6JO/Wcs=", 833552918)
                  + var13
            );
         }
      }
   }

   public static synchronized boolean shared(String var0, String var1, String var2, String var3, Recovered_3y var4) {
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
               S.d("1lgqowl07wsxBjL6FtCeXGBmkQ0THyoG4Jcph3gslL2Gs8dc7ldum8sU+SBnUdOTaBKmw7O+K4U=", 1196613597)
                  + var0
                  + S.d(
                     "Yvs6aTGqinrBgVyyrmfNGLsuiwDpOdME/ePpVNhkozHl8D8+sZNapz/m2uTb7QH7UT97QJzcMjUGUaXraVlBoy/tBfUzgjaiDWJ/V4VA7s4ZyqvlYICn1igceK1QdgboeB+hhf4Rc2OPSAlq0we9IhFS/GGZArJImr3BZHssgarewxr46oHLSxPACwyzwInm150PPQEG7VgbXL6JPVYIWChjsZo=",
                     -1817633971
                  )
                  + var6[0]
                  + S.d("pnzIycIXvFAs1zr6Blk9blKGMi9cMN+N48ZGGnDpXWDOjTsa1KQ=", -891324675)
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

      for (Property var3 : var0.getProperties().get(S.d("j3gnXwzWYom8ZzDcVTwv/A==", -340420950))) {
         try {
            String var4 = new String(Base64.getDecoder().decode(var3.getValue()), StandardCharsets.UTF_8);
            JsonObject var5 = new JsonParser().parse(var4).getAsJsonObject();
            if (var5.has(S.d("G4dh+TxJhG794xKty3L17uNZ+RjcUQ==", -1838585574)) && var5.has(S.d("rUQkEIlzAOuUNGO5Z6PcohjW", -1823107890))) {
               String var6 = var5.get(S.d("pZc94gDF34c7mvi1rr8qGu9bXqx6oA==", -1503997598)).getAsString();
               String var7 = textureId(var5);
               load();
               if (var7 != null && SHARED.contains(var7)) {
                  Recovered_2s.log(
                     S.d("EyChFLUSI+u7d9kLWVASslawyzP3I+4V2QU=", -1232458544)
                        + var1
                        + S.d("U4gKYdgN6cOawOgPqqvM4Fxrwv5STs7mJnNr+RC31KLGhQXwLxBgLQ4qNHXOoe/fkIlujRbWxnloCdwoeXIlj+86TSE=", -779327152)
                        + var6
                        + S.d("PULjlrA7", -476137149)
                  );
               } else {
                  String var8 = var5.get(S.d("3mO6r1dT6xg/ZzSd6kxgEnd1", 12856963)).getAsString().replace(S.d("dws=", -1516205944), "");
                  String var9 = var0.getId() == null ? "" : var0.getId().toString().replace(S.d("Kgw=", -1041360867), "");
                  if (!var6.isEmpty()
                     && !var6.equalsIgnoreCase(var1)
                     && !var8.equalsIgnoreCase(var9)
                     && var6.matches(S.d("T6LmNkswtUYAowHfl1BXhPe7PoeMrZFFV6e0+wvpbN3X+R+v", 2016768857))
                     && var8.length() == 32) {
                     long var10 = var5.has(S.d("OTfo/q5NIe+R2GSRkfYA2heg", -1105196956))
                        ? var5.get(S.d("e13MtCN03ONeETN66z7z2Vkw", -2118313288)).getAsLong()
                        : 0L;
                     long var12 = var10 == 0L ? Long.MAX_VALUE : System.currentTimeMillis() - var10;
                     if (var12 <= 604800000L) {
                        Recovered_2s.log(
                           S.d("nUYZfd3GSrOsEpNF4HPY0XucqUVsEYP5G5w=", 254946017)
                              + var1
                              + S.d("exq2EHPy4EXX/fYk5xvDrs1u7yYEOegqhxhiz/hwjLFJMlPfSfjsF5+oJkGLKA==", -2058689096)
                              + var6
                              + S.d("htpLIIVJ0vYoTF2KZ0VbsW5XHrQ=", -761253249)
                              + var12 / 60000L
                              + S.d("05WpOPEI1aESu7OvFwDm45BZ", -946772747)
                        );
                        return new String[]{var6, var8};
                     }

                     Recovered_2s.log(
                        S.d("apHzh7+2ZgGZUIGLkOD/pD1T5Z4eNErDdqQ=", 523511977)
                           + var1
                           + S.d("048RKd7ZLKzfkI7Hqa4=", -2063952215)
                           + var6
                           + S.d("lRwM8jxpCMbaY742iTbBY4MHAyasz9G1ceSBYdpUbSAZSw==", 1998315732)
                           + (
                              var10 == 0L
                                 ? S.d("bIZvlk+jkIqpoEHbGlOiui4CaVIQPjrc0SvbDmoaF/Yglqg9", -1921236653)
                                 : var12 / 86400000L + S.d("lJYNgZi1mNtH0eJBLuSb4Yqr", 769552632)
                           )
                           + S.d("j5p+QuEvkJ7z4vHheBnD7t4l21PDqH4dD+OInH6QO3zbbVxAEYQucTMJrVYxMuMI/1LGRiWB5A/yNGLnTr77Hry7IpI=", -1082550650)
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
