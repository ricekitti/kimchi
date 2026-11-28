package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.snowy.auth.S;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public final class Recovered_1s {
   private static final Map<String, String> TAG_SHORT = new HashMap<>();
   private static final Map<String, String> TAG_COLOR = new HashMap<>();
   private static final long BATCH_WINDOW_MS = 500L;
   private static final int BATCH_MAX = 100;
   private static final List<Recovered_1s.Pending> QUEUE = new ArrayList<>();
   private static boolean flushScheduled;
   public static final String PS_TAG = S.d("oLGShSdxzqwumJJ1MwybbSqC", -565276493);
   private static final String PS_VALUE = S.d("4uk1l7uC2QQ=", -215201155);
   private static final int DAILY_MAGIC_DEATHS_PS = 3;
   private static final int MAX_FINALS_PER_GAME = 15;

   private Recovered_1s() {
   }

   public static void handleUrchin(String var0, String var1, String var2, int var3, Recovered_3x var4) {
      if (var0 != null && !var0.isEmpty()) {
         String var5 = normaliseUuid(var1);
         if (var5 != null && var5.charAt(12) == '4') {
            synchronized (QUEUE) {
               QUEUE.add(new Recovered_1s.Pending(var0, var5, var1, var2, var3, var4));
               if (!flushScheduled) {
                  flushScheduled = true;
                  Recovered_2t.scheduleDelayed(() -> Recovered_2t.async(Recovered_1s::flushBatch), 500L);
               }
            }
         }
      }
   }

   private static void flushBatch() {
      ArrayList var0;
      synchronized (QUEUE) {
         var0 = new ArrayList<>(QUEUE);
         QUEUE.clear();
         flushScheduled = false;
      }

      LinkedHashMap var9 = new LinkedHashMap();

      for (Recovered_1s.Pending var3 : var0) {
         var9.computeIfAbsent(var3.key, var0x -> new ArrayList<>()).add(var3);
      }

      for (Entry var11 : var9.entrySet()) {
         LinkedHashMap var4 = new LinkedHashMap();

         for (Recovered_1s.Pending var6 : (List)var11.getValue()) {
            var4.computeIfAbsent(var6.id, var0x -> new ArrayList<>()).add(var6);
         }

         ArrayList var12 = new ArrayList(var4.keySet());

         for (byte var13 = 0; var13 < var12.size(); var13 += 100) {
            List var7 = var12.subList(var13, Math.min(var12.size(), var13 + 100));
            sendBatch((String)var11.getKey(), var7, var4);
         }
      }
   }

   private static void sendBatch(String var0, List<String> var1, Map<String, List<Recovered_1s.Pending>> var2) {
      JsonArray var3 = new JsonArray();

      for (String var5 : var1) {
         var3.add(new JsonPrimitive(var5));
      }

      JsonObject var16 = new JsonObject();
      var16.add(S.d("J106vCTNTW2zqw==", -156494623), var3);
      JsonObject var17 = null;
      String var6 = null;

      try {
         Recovered_5.HttpResult var7 = Recovered_5.postJson(
            S.d("KBa7Bny/LhGz9Nvq0Zl91U9lARgv38DpZ7M1LIx4LshWWPYhWhhZHIqeTsB4JCu4XmqA6iLL4EGPPwT4g/n59vXSCCP90cZCQeY=", 237001229) + var0,
            var16.toString(),
            10000
         );
         if (var7.code == 200) {
            var17 = Recovered_2i.jsonObject(var7.json, S.d("RJuT08gMfg/h+EV8xeA=", -1077354864));
            if (var17 == null) {
               var17 = new JsonObject();
            }
         } else {
            var6 = S.d("ZOUBantMqbvhxop9yAF5myc3y6S0y6FleC6PyGPW", -1645087153)
               + var7.code
               + S.d("PoubqW0KzA+yWY/klR6QBYNr/obpDXrPQPvdm477Ls+W2TK4KEzbp9lWl+uvsBPpt+kNX2SAr70DaQ==", -457489245);
            Recovered_2t.log(
               S.d("f8VRJf9+o5Exnx973h0ZpsL0vpYigA==", 22133930)
                  + var7.code
                  + S.d("JsBHXKmVBWuJjYAor/autODNLPvYkJ51YGYcfBm0B3sX13Da5m4cZLRpEkc2HMdj", 731103077)
                  + var1.size()
                  + S.d("SB8Zag+qh3eTvnTi8MqOnQ==", -946068854)
            );
         }
      } catch (Exception var15) {
         var6 = S.d("2AeDNHJVo8epp3hHbpfZIFCXoWU0h6LJBAfq0cEnFVM7o7/n4/udqkGYMG2c48oKUBgXPgBn0+UKd/dEbOd5ex+795F5kZ8hq7UTKhDbSG69MRz7wJ5PZ6Rc", 586388137);
         Recovered_2t.log(
            S.d("6yDAEtZtkinvpCBlTBW+EATN3TCYnoKZ7YyAL2rEjpL2CrO6CDdnDiWbrY1cfp3u3A7qSP2ROPJpD7+gq8/8FLK0DtB7PtYKoDg=", -1240090969)
               + var1.size()
               + S.d("cJvNNvCwrGyhGykbUlL21pczZsU=", 1618233346)
               + var15
         );
      }

      if (var6 != null) {
         Recovered_2t.print(S.d("40/S3XsuGBN313SprltMuAaJc6gI1jHztJ4WBnoV+ZnkCwrnO4xTGuJMNggWXX9JIDMyyw==", -1678387305) + var6);
      }

      HashMap var18 = new HashMap();
      if (var17 != null) {
         for (Entry var9 : var17.entrySet()) {
            String var10 = normaliseUuid((String)var9.getKey());
            if (var10 != null && var9.getValue() != null && ((JsonElement)var9.getValue()).isJsonArray()) {
               var18.put(var10, ((JsonElement)var9.getValue()).getAsJsonArray());
            }
         }
      }

      for (String var20 : var1) {
         for (Recovered_1s.Pending var11 : (List)var2.get(var20)) {
            Map var12;
            if (var6 != null) {
               var12 = new ConcurrentHashMap();
               var12.put(S.d("RNhjWnjpPYcmkw==", -1401231620), true);
            } else {
               JsonObject var13 = new JsonObject();
               JsonArray var14 = (JsonArray)var18.get(var20);
               var13.add(S.d("sgO3EmTjYjA=", 140077627), var14 != null ? var14 : new JsonArray());
               var12 = parseUrchin(var13, var11.uuid, var11.ign, var11.mgr);
            }

            if (!var11.mgr.hasChangedEpoch(var11.epoch)) {
               var11.mgr.addToOverlay(var11.uuid, var12);
            }
         }
      }
   }

   private static String normaliseUuid(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.replace(S.d("BA0=", 1544059151), "").toLowerCase(Locale.ROOT);
      return var1.matches(S.d("bD//KQJ6AvMkrJutol74zglxmN5EkCo1", 1815859337)) ? var1 : null;
   }

   public static Map<String, Object> parseUrchin(JsonObject var0, String var1, String var2, Recovered_3x var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonArray var5 = Recovered_2i.jsonArray(var0, S.d("+e45l+WqvH0=", 1120109351));
         if (var5 == null || var5.size() == 0) {
            return var4;
         }

         Map var6 = var3.getPlayerData(var1);
         if (var6 == null) {
            return var4;
         }

         Object var7 = var6.get(S.d("B8YBbIBqa5DrWTwENA/HZcPLk1yrQFEmOAU=", 1348724847));
         if (var7 == null) {
            var7 = var6.get(S.d("3VDE7h5hpix516f4oSoyjDdNX4lf58cphr6ffq3F", -78236433));
         }

         if (var7 == null) {
            var7 = var2;
         }

         String var8 = var7.toString();
         StringBuilder var9 = new StringBuilder();

         for (int var10 = 0; var10 < var5.size(); var10++) {
            JsonObject var11 = var5.get(var10).getAsJsonObject();
            String var12 = Recovered_2i.jsonGet(var11, S.d("M1kmxeFJ8c7kz9nR7rUVWQ==", 1419367415), null);
            String var13 = Recovered_2i.jsonGet(var11, S.d("issplZeeou/lFYVY", -1006326207), S.d("c8GEeHc78Vl0sY6Vrzoapxaz", -1435302195));
            if (var12 != null) {
               String var14 = TAG_SHORT.get(var12);
               if (var14 != null) {
                  var4.put(S.d("89HyNiHx1kk5o9V2dJBdIzXE", 2055337323), var14);
               }

               String var15 = var13.replace(S.d("vZo=", 1867997901), S.d("PyTNBchZ", 499359018)).replace(S.d("RU4=", 1382243414), S.d("OhQ=", 831043469));
               String var16 = Recovered_13.parseTooltip(var15);
               String var17 = Recovered_13.capitalizeWords(var12);
               String var18 = TAG_COLOR.getOrDefault(var12, S.d("a/H6zg==", 1746927713));
               String var19 = Recovered_3w.color(var18 + var17);
               Recovered_2t.print(
                  S.d("ZQ2DDrGDMEJkOtfIMo2llQ0fteTAmP6gPkJqc890ID3V0n1ioj3fAlsHs14KkfbQqeCJEW45Gw3d4Q==", -1110697196)
                     + var19
                     + S.d("jB425o8SpC4=", -156853832)
                     + var8
                     + S.d("wGOvB1FAUZc=", -1571667506)
                     + var16
                     + S.d("VKWxHke2", -973117500)
               );
               if (var9.length() > 0) {
                  var9.append('\n');
               }

               var9.append(var19)
                  .append(Recovered_3w.color(S.d("G6aa7ao2M+EET+xs", -1410550203)))
                  .append(var13.replace(S.d("PAM=", -95768384), S.d("T88=", -98621325)))
                  .append(Recovered_3w.color(S.d("sqe35C27kgwXjQ==", -1554300326)))
                  .append(addedBy(var11))
                  .append(addedWhen(var11));
            }
         }

         if (var4.containsKey(S.d("h22RrLEiNwAKrm8Bt/hhZdgI", -507349734)) && var9.length() > 0) {
            var4.put(Recovered_3g.key(S.d("A6hCXgUjKrvWN8PkFjo8bjh9", 856129293)), var9.toString());
         }
      } catch (Exception var20) {
         Recovered_2t.print(S.d("fcqQOeiW/+GqnK4pSjyXQk3ohSJ1pQ0IxMLgx83Bi/MNqKGZiJRaJ97Ttfc=", -1163381709) + var20);
         Recovered_2t.print(
            S.d(
               "qleyMwmrWDldr/udfQ/pNd85Z1drped32j20GQhgUet/NqbAGxWPX9uWics+Tqjp6HDbx9+KPGGBuyXvCUehvV2PgRcPyPmJG6ut+6RjrihT9A1E89kVDXNmMR/29JdyP/+YnGcjOckIlDMlivndksn7b/DTELYh4qLEmInA6Ng9h1CuSwN/KSygXeGK8R2g/7I=",
               -1111936083
            )
         );
         Recovered_2t.log(String.valueOf(var0));
      }

      return var4;
   }

   public static void handleUrchinMonthly(String var0, String var1, String var2, int var3, Recovered_3x var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2t.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "8U9ZbqYLGRlHDGuek+9qgGVn7vCaXabL+KovD2umUO9XaqKK80M/2NZhWcSIYocOOTXMtbdLbfXT+i3rUVjij7DMSFWiulYpjiwbd3xCQU6Qtw5Prq3qTx8JMppc5r0iYqDgiKFFAZUVvUDiMU2ewA==",
                        1098141712
                     )
                     + var2
                     + S.d("TdVTk9gxFZ3BhQ==", -501046987)
                     + var0;
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinMonthly(var7.json, var2);
                  } else {
                     Recovered_2t.print(
                        S.d("Eo08TVHycPC5NNc5XbNlCcmgO1EyT4xpI+Tg2zBaZ3TrGqnPIbTQrsLzvFjLwk9Uif8RHkm1HETkvv8yBDzNgjySV15r8jhhFshrxhW0Xvhm1Q==", 2120057341)
                           + var7.code
                           + S.d("XySkpe7TdkJFQ2lapBp2PwmFGOkVGJukZqAirK+kuM+IHdpLw8aH7UnfO6mZr0OtnamZIB8kB44SJTUkvx1qDXjHBVDcdGXkl2M=", 2009918398)
                     );
                     Recovered_2t.log(
                        S.d("7szYVZKA1J7BWP8FqeOjY3wG6RoGgw==", 439790846)
                           + var7.code
                           + S.d("AA7qZ/PCCljs+uGMg2Wkfa7mEELBPMswwD0lYzNtPumqGBTDEa9XrK2aXmniKXLSwEjIduEljdxBmi8P6iToNg==", 1620579159)
                           + var1
                     );
                     var5.put(S.d("ha4JjwnQWbbJVg==", 1823333440), true);
                  }
               } catch (Exception var8) {
                  Recovered_2t.print(
                     S.d(
                        "3+wQhgQI04hGNInM12g9XOwIGRONYHvSd4fsDaUWZ2fpNgzkUrLxkjSDt5C/XFrqIrYe+eJ7zGJsYiGTn0eG8OcAAYteR2xcLZBx8odvjzg45tk73mM79bGOHRyQoqfwUSA1Ogb1gYfuhFkQQ6Nx7z2SUOtwuCL4R8naXDdDqiKdITyKgDdfpi08zDgqPuEgbJtfP5NmdjlZTVEke40=",
                        -1433671156
                     )
                  );
                  Recovered_2t.log(
                     S.d(
                           "3z6KrArdcaLPROK/i6ZqrTQw7JTcVgg/FGfC5ICNvHJbjWOwhqbM4VQFkpq9n7MGoOc2Wo0pRLZq0+7cCMklvjBQt9Xs7/WuCHp6kQ3it/+nkav1irzB4F5o",
                           -1251318863
                        )
                        + var1
                        + S.d("UGuUCw==", 459026223)
                        + var8
                  );
                  var5.put(S.d("q6ScU4ZujG8GMQ==", 504058910), true);
               }

               if (!var4.hasChangedEpoch(var3)) {
                  var4.addToOverlay(var1, var5);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseUrchinMonthly(JsonObject var0, String var1) {
      ConcurrentHashMap var2 = new ConcurrentHashMap();

      try {
         JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("8kjxCZO6+WNKgA==", -1340319922));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("vseudFHUA2HA5g==", -1653608442));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2i.jsonObject(var4, S.d("Zij6377I60N3QhEQRdY=", 2088439581));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("jwd/wXbjS01PofVva77SmVCqwBIAw6dap3+LNt4xD4vvDzYZW791Vg==", -1799795075), -1L);
         long var7 = var6 < 0 ? -1L : var6;
         int var9 = deltaInt(var5, S.d("VJLTgZJ2sBFwmLGQ3Ve/lkwqCXkIV6DS", 993994620), var7);
         int var10 = deltaInt(var5, S.d("dO0dz0PX3ko9Oo6bjvVQGMSLb8M0McG1oxr6xg==", -776025587), var7);
         int var11 = deltaInt(var5, S.d("8amzy2YiUqcvX61+5ykBeJ0/lFAjqgJKZIlA/p+VWOJpB+g/Jho=", -293971016), var7 < 0L ? -1L : var7 * 15L);
         int var12 = deltaInt(var5, S.d("SfknF7N/y8N8sD893QYX/iGjK3Zcs6YrpVYUM0hMx2oLtCHfNvIpDg==", -711309541), var7);
         if (var9 < 0 || var10 < 0 || var11 < 0 || var12 < 0) {
            Recovered_2t.log(
               S.d("FS8AQ/odlLLrk1OhfWnpg2upfDZPvl0XCZ3Ket/c6uwKO2bSYTg=", 1154900194)
                  + var1
                  + S.d("l/h0g4v+kBD92XRSgAjaArXALeUNzhJg79tIl+dAX00EqOgKmD16GgtrL5IW0ZfWQ+IkOJqIGYp/Uu9/WCAMB28CHK5YRVdLKmIo//mE652S6h0N", 914791156)
            );
            return var2;
         }

         if (var9 == 0 && var10 == 0 && var11 == 0 && var12 == 0) {
            return var2;
         }

         double var13 = var10 == 0 ? var9 : (double)var9 / var10;
         double var15 = round(var13, 1);
         String var17 = var10 == 0 ? String.valueOf(var9) : Recovered_3w.formatDoubleStr(var15);
         double var18 = var12 == 0 ? var11 : (double)var11 / var12;
         double var20 = round(var18, 1);
         String var22 = var12 == 0 ? String.valueOf(var11) : Recovered_3w.formatDoubleStr(var20);
         var2.put(
            S.d("mXKDnV8mjCB3UR6ClgM=", 203790955),
            Recovered_3w.getFkdrColor(var22) + Recovered_3w.color(S.d("YXpZjg==", 1075705590)) + S.d("X/M=", -1813566105) + Recovered_3w.getWlrColor(var17)
         );
      } catch (Exception var23) {
         Recovered_2t.print(S.d("hOt8ZXDihMabgk1ILCo19idRHDv0kJ/A5yVx2cakol7j8wxB7Q7tDtFw+t7CBo13KZfV4Y8/Yh9NcQ==", 923760559) + var23);
         Recovered_2t.print(
            S.d(
               "qlGCzhk0TanrkDUTrxaMJPPj9nQ4UpgwLRdnDplhgAlfGUnDRBG8wR+tI4fFzmdnH/c55xfP6J7KZ8VL2illxzSKgbQMx/QIB1xPCDvS3u3U8eUQ8bYYfSYUkqeT7GYkrSP9raGmUWokd9yZHkAJjFV6iep+CAjT/v9m28oSKR+N2RH7aTXTrjGkOsHLvX57kwE=",
               1336901919
            )
         );
         Recovered_2t.log(
            S.d("umQsiNw9Yf/SADhsgXMCjMH8tRRVrM5Hl2jub5UT3X4Ol2QJzi3vuzyzLQGq7EEEcqK8hRekTXS78w==", 268043638) + var1 + S.d("plTWuw==", -1931034658) + var0
         );
      }

      return var2;
   }

   private static String addedBy(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("IOMZ01L4rjIB2h5E5Q87mKbRY66LLBKKeZA=", 1218741067));
      if (var1 != null && !var1.isJsonNull() && var1.getAsBoolean()) {
         return Recovered_3w.color(S.d("zv6h2jb/MNNWSWPhja5pAA8QxUkzo9hoJU9Hi8LP", -1674598110));
      }

      JsonElement var2 = var0.get(S.d("vA9BiP5HH8k7iMGiQpESisoaZpbnCMzmCDnEMbKCC1X0LQ==", 1550436872));
      return var2 != null && !var2.isJsonNull() && !var2.getAsString().isEmpty()
         ? Recovered_3w.color(S.d("3IiaeGz3iFmeYGAkAXw=", -1480691426)) + var2.getAsString()
         : Recovered_3w.color(S.d("B9ItwJEBLVgZVOWvLTFlhHtJ59cpN52ytsX6aD0rmpw=", -1234858356));
   }

   private static String addedWhen(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("8BkZupyLVYl8J3yH2xcTvQ==", 430356302));
      if (var1 != null && !var1.isJsonNull()) {
         try {
            long var2 = var1.getAsLong();
            String var4 = Recovered_3l.calculateRelativeTimestamp(var2, System.currentTimeMillis());
            String var5 = new SimpleDateFormat(S.d("a00RH/VioOltHFF13Zt0ZsLMrURwrt3NqFr7gS+KNkw=", -1154237575)).format(new Date(var2));
            return Recovered_3w.color(S.d("ImhiCQwUtk4u9hPYW1aEGg==", 2111123943))
               + var5
               + Recovered_3w.color(S.d("9QFiY6n+Xfc=", 991393344))
               + var4
               + Recovered_3w.color(S.d("0eOzjdIpRQITnRkmGX0=", -27630998));
         } catch (Exception var6) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static void handleUrchinDaily(String var0, String var1, String var2, int var3, Recovered_3x var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2t.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "63Ap6bH3psV5ySa6PfqJ2X/1ZavzXzYXTAFdHup3tBztJ1mlK/bKolqYip1oJGLH1gDmkym9+of2NHwQVe0gaZ8juCAPIbMw+dYYgL10udZK8kzwfhP5g5Dy1WIqTb5+nzEoz+9XK+uwJPkB",
                        1005194096
                     )
                     + var2
                     + S.d("pvDi/PIXF59WBw==", -1182732763)
                     + var0;
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinDaily(var7.json, var2);
                  } else {
                     Recovered_2t.print(
                        S.d("e01lwyHxO7Ic3VLBNZ+p4qf0x/tjZCZVDM2YoItHCiGReuG+D3UgKQeM6O/7Fg40K0aHTF2xLk8ppxnFbY+QVR1cHTlod0JlBLBI3igR0x9fqw==", 2028183352)
                           + var7.code
                           + S.d("t8CSLEMkLG1i/9buPgbxR5CuGfTIKZe1LX6W1C3D3+HjQ10taPJIIsjJtd3dpNPe3NV44GHft0YztUZDkknmwgsyKdpqzw==", 837057703)
                     );
                     Recovered_2t.log(
                        S.d("ig4LJsrYJJCarFgeC+mMzu04rvrXNg==", 1405487915)
                           + var7.code
                           + S.d("IOJR4op0k047qCqqIlnIRMZpNN9miNl5w2CyBHd/bn2nOSHlpuj25SNPPXBcDXj0li0q/smWKXzOewME", -1974823535)
                           + var1
                     );
                     var5.put(S.d("tdw9oH43FCGxIQ==", 382894110), true);
                  }
               } catch (Exception var8) {
                  Recovered_2t.print(
                     S.d(
                        "gT/uJTqEBWUX3j5u5gT7Gwnx3YNkh/5B685mcgjjukxB9jCX3EWs1XchGGhxg7BH1NbSx6n0i2qHjdGNimsyuNCITlunFFNa7bvt8Q0kE6su9CWNhXcD3P89KEqLiKs8pV0ZXCljELjoRZKqJvTGVUxzD7q6WKjYHpCe2XeHUHh3T4x/QzzhrFPoTPTiwB91OPHvbJPur0aFOQ==",
                        -527208631
                     )
                  );
                  Recovered_2t.log(
                     S.d("8wKiXxcsFm0uaiA8B/GKRiW2z+ci/z27tBZ/1uzCWNmrCqBHDB0BBTUhVRvXA0qeCeoWbPytRpCXCFb/X45VpkI+pMkfpGZqwaUbLKInXg9SeMOK7o8=", -1094739124)
                        + var1
                        + S.d("kK5r0Q==", 1011265729)
                        + var8
                  );
                  var5.put(S.d("dj3y65BdHLkbDg==", 595906883), true);
               }

               if (!var4.hasChangedEpoch(var3)) {
                  var4.addToOverlay(var1, var5);
               }
            }
         );
      }
   }

   public static Map<String, Object> parseUrchinDaily(JsonObject var0, String var1) {
      ConcurrentHashMap var2 = new ConcurrentHashMap();

      try {
         JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("38Ys5wOGeo6elQ==", 1187381383));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("EscGmlV06dtEMg==", 470215584));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2i.jsonObject(var4, S.d("ETyyhXTzRWy/GQwVYTY=", 2055757369));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("DCgeHkIPcyseCkY+WZ2M8Pvpz2PnbcMgOJDbozDdeAFIBWHNRv4dyA==", -1451164721), -1L);
         int var7 = deltaInt(var5, S.d("EN+lvbsDewSakGsMm1fnPiEvz1bQ+1gnUTk/rD3BsHQ9m8ZSzoyCIQ==", 1160967605), var6);
         int var8 = deltaInt(var5, S.d("K9YFg8KBJZ9eHgdiUWMHKIZdy8ZoAzTCRpX8hNGZATAjgVNEmSHS6nliB8NCq1fsjlBlNA==", -966977052), var7);
         if (var8 < 0) {
            Recovered_2t.log(
               S.d("tQgFraWJKo6c5e97XUXK551qhxbhd1863tSQYSvQ3rbhzA==", 156612347)
                  + var1
                  + S.d(
                     "lZuofOXFZsy5PXeu5jKn3hriYvwsJyQnoo0DQIGQsxkzZZm2QotQB68Cluwahsbelmq98l4vhofDORoAT8Nxs1l0EUieVe/Iva8ixm7OkuDywagMbeh8qfiEUUfcJg3WCj4FVdIWew7NYzIT2X0=",
                     -930455986
                  )
            );
         } else if (var8 >= 3) {
            Recovered_3g.put(
               var2,
               S.d("xcP3JZuPrZGUnrmMvNgm7H99", -2129675169),
               S.d("VqrvLH7mzjA=", -1198908707),
               S.d("/fWphOVb0LmgrPdN9OqzkIL+nmYSxqI6TdSmjZxZ", -1836103662),
               var8
                  + S.d("qXyiCpVHVPP+ZYIEuuCClUkIhv95dAKKHudtNyZH8Uc4IyJkMslmS7RJRQRqj+3kIJ943ia/", -322017456)
                  + 3
                  + S.d("if4YgQ0+DkCu5b5ecXNgRRft", -1429985523)
            );
         }
      } catch (Exception var9) {
         Recovered_2t.print(S.d("AO20U+fxn0NcgXDM9bCNqGK0Rkp3AtdLq6MccJzg6gx1t8b/9dGV4e8wPjlhQK6TeAZA1DJu", 660300926) + var9);
         Recovered_2t.print(
            S.d(
               "il5BN2xwSiq9PZ1BB5mZDBwvsZ2qPwjFyM/56D58h1nGjwMxjbNf8oR5DUk1rpFcJR8i1zz3JA10uNTLlcXyjIMYZCNrNAm3vZHw2Kx0VTR4VHHebea4lvWB+fH9DaRLj2YkWotfZAP2THw+YgOxlo3CnUTLRbYj716PE4AEkjZyF8/Vc94PRR0gEyHj6kUXNtY=",
               -2121053927
            )
         );
         Recovered_2t.log(
            S.d("zWAj5pWQmc1eB23/qfB9pTeZP3Sv2lnk0C/cma/wDkkz06WtxJfF3joW8ayDVtaaKI3KBmDJ", -918069697) + var1 + S.d("I5tfyw==", 570201867) + var0
         );
      }

      return var2;
   }

   private static double round(double var0, int var2) {
      BigDecimal var3 = BigDecimal.valueOf(var0);
      var3 = var3.setScale(var2, RoundingMode.HALF_UP);
      return var3.doubleValue();
   }

   private static int deltaInt(JsonObject var0, String var1, long var2) {
      if (var0 != null && var0.has(var1)) {
         JsonElement var4 = var0.get(var1);
         if (var4 == null || var4.isJsonNull()) {
            return 0;
         }

         if (!var4.isJsonObject()) {
            try {
               return var4.getAsInt();
            } catch (Exception var7) {
               return 0;
            }
         } else {
            JsonElement var5 = var4.getAsJsonObject().get(S.d("lI3Y8/Aa", -273165184));
            if (var5 != null && !var5.isJsonNull()) {
               try {
                  int var6 = var5.getAsInt();
                  return var2 >= 0L && var6 <= var2 ? var6 : -1;
               } catch (Exception var8) {
                  return -1;
               }
            } else {
               return 0;
            }
         }
      } else {
         return 0;
      }
   }

   static {
      TAG_SHORT.put(S.d("kgik+1m/g+F7SGjA", 2039042340), Recovered_3w.color(S.d("7qZxB2oe", 2125108968)));
      TAG_SHORT.put(S.d("PPUtpYNGOC/TA6voQySh60AjUGSFhVo4gzX3ZfFu", 382573171), Recovered_3w.color(S.d("8xm1r6V3Dlo=", 1085545185)));
      TAG_SHORT.put(S.d("yfsHwpBpaeX2UOsVL8wutKe+eKX6mA3c", 586397384), Recovered_3w.color(S.d("t89RxUD3SY0=", -515639227)));
      TAG_SHORT.put(S.d("jfrNDUszV63k6MdFNKe9TbINYvY1f2cni4aH4XRJf9cKBQ==", -1506745464), Recovered_3w.color(S.d("rLNwkEWO", 1692854260)));
      TAG_SHORT.put(S.d("oaoEecvfU7LHfJcwxX20RXF9Owex1I7OzWLSNPj4", -1223362275), Recovered_3w.color(S.d("AX3o8OByrQE=", -1873843628)));
      TAG_SHORT.put(S.d("Cns6AMdS3tkhvBxxbGYKyoi/3eovg5DF+AHhPQ==", -532212426), Recovered_3w.color(S.d("D0ktH8W6+I8=", 732140676)));
      TAG_SHORT.put(S.d("wnK2vbFb/3dw/8533os=", -1084630147), Recovered_3w.color(S.d("+Wp+4CXK4pM=", -414826805)));
      TAG_SHORT.put(S.d("HKHRWE4tY5wMIfql5/w=", 1292718494), Recovered_3w.color(S.d("v4I5RAX2n0w=", -681095836)));
      TAG_SHORT.put(S.d("zN+frbS/liI=", -1451877236), Recovered_3w.color(S.d("/DspeppDtXk=", -1499097837)));
      TAG_COLOR.put(S.d("eY80geZ0H7zzTpGO", -1746491286), S.d("KklvOg==", 1314881328));
      TAG_COLOR.put(S.d("pz/0nRTzavy1u0BKG+so0Db0rI5WVhbMrOe4SIJh", 1617648009), S.d("qBhPPg==", -1249207034));
      TAG_COLOR.put(S.d("VAkv7oxhW17yRmrZrvFwhvrzymmKY8bu", -405758906), S.d("yGEpKw==", 2006769845));
      TAG_COLOR.put(S.d("R2zYE7O4CuQK0bTJon+D3QrO3wojXK8cLFNXNszbEAU2kw==", 583684838), S.d("hdeIiw==", -1886797318));
      TAG_COLOR.put(S.d("EvbjI+YgJ5Mc5CcuO9YlA+XxdRSNlf3wx6/TUWqn", 341183376), S.d("9Xeb4w==", -1585299568));
      TAG_COLOR.put(S.d("zSZTsugvvUy65x878tyvdovRCJnRg6QfQaVGNw==", -1964284391), S.d("S5eXsA==", -1449197058));
      TAG_COLOR.put(S.d("qR5zTo6syJ72Hac/JVQ=", -117739445), S.d("dB/+3Q==", -717163756));
      TAG_COLOR.put(S.d("At97GhJwI0HHwtl6IDA=", -1940631372), S.d("IEfKug==", -231344797));
      TAG_COLOR.put(S.d("K1VPnYoivQU=", -1793414312), S.d("/mQt9A==", 1273960816));
   }

   private static final class Pending {
      final String key;
      final String id;
      final String uuid;
      final String ign;
      final int epoch;
      final Recovered_3x mgr;

      Pending(String var1, String var2, String var3, String var4, int var5, Recovered_3x var6) {
         this.key = var1;
         this.id = var2;
         this.uuid = var3;
         this.ign = var4;
         this.epoch = var5;
         this.mgr = var6;
      }
   }
}
