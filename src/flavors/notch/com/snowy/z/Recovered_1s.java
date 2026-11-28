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
   public static final String PS_TAG = S.d("hv54gEFF1zAHks0e8wtWs0L/", -1114436246);
   private static final String PS_VALUE = S.d("E0smIVIlXxM=", -1817054174);
   private static final int DAILY_MAGIC_DEATHS_PS = 3;
   private static final int MAX_FINALS_PER_GAME = 15;

   private Recovered_1s() {
   }

   public static void handleUrchin(String var0, String var1, String var2, int var3, Recovered_3y var4) {
      if (var0 != null && !var0.isEmpty()) {
         String var5 = normaliseUuid(var1);
         if (var5 != null && var5.charAt(12) == '4') {
            synchronized (QUEUE) {
               QUEUE.add(new Recovered_1s.Pending(var0, var5, var1, var2, var3, var4));
               if (!flushScheduled) {
                  flushScheduled = true;
                  Recovered_2s.scheduleDelayed(() -> Recovered_2s.async(Recovered_1s::flushBatch), 500L);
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
      var16.add(S.d("muR6ISDAKSPqnw==", 646270396), var3);
      JsonObject var17 = null;
      String var6 = null;

      try {
         Recovered_7.HttpResult var7 = Recovered_7.postJson(
            S.d("rwWj9wQFjt8WhWigQQxzsiv5YfQQalFguAhgbiVSQvdi4yqm2v50DW3fFwkBZDz6bHpRcVNsj4ZcD2s2933xS1QZKSUkehQSMuM=", 784164894) + var0,
            var16.toString(),
            10000
         );
         if (var7.code == 200) {
            var17 = Recovered_2i.jsonObject(var7.json, S.d("7Ii7+si63YERpmOyvVg=", -968021772));
            if (var17 == null) {
               var17 = new JsonObject();
            }
         } else {
            var6 = S.d("05L7fkVbc22k0nLFNr9TQ88jDpNtpwTW00qLYmuA", 1203540071)
               + var7.code
               + S.d("/JfzCFhLjU3iD9F1mrObFvgQfVGZCNhxQXhn+fgyU9yB52kKIwaHq5xHioO0XvgTRQmQtdSvdc7SFw==", -321435997);
            Recovered_2s.log(
               S.d("kbm+OyX17mwLe2Z3LCCk5mVX/4QMbw==", 1536222803)
                  + var7.code
                  + S.d("/tuxU0YBRIaOyEcQa5Bh/cnR+Pad8f9kKvpw4w4zNiIYs5vRaU/fMQYZX1WVJTeA", 978003904)
                  + var1.size()
                  + S.d("fRmDhMrUKGZC9wHPUTgJlw==", -425497275)
            );
         }
      } catch (Exception var15) {
         var6 = S.d("LboYsCnhW7jk9RecYtWQtYamlnG6hNBS6972aQjGTdLS0qPsv21hYhL04WqwxBLMfMa0HBy11KxGVy5tTl0xH/NbtnmYcwjI6yMP6BpiwCGhZxj9V/eyip8j", -489604433);
         Recovered_2s.log(
            S.d("wpZsdmS4hk8tYaPxpy4Gyn/JOUFrKiaJDONFZQv0kZBeDQe35YdQIdHJqSEGojwdzkCIy5DQsuQsC7SILovjXbIYP71fOdQ7DSU=", 1506841833)
               + var1.size()
               + S.d("cAgjPThDzbCVyXxuAlSJxQg+FNg=", 621490417)
               + var15
         );
      }

      if (var6 != null) {
         Recovered_2s.print(S.d("ggd5Dhv/LmZmTvT0AzDgI0wbaFkaksZ5bYeLUUgd14M4onCM9qq0TS6LAlAMh4+TMh+A2A==", -642082770) + var6);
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
               var12.put(S.d("5PKX4LvRMhGD1Q==", -119291407), true);
            } else {
               JsonObject var13 = new JsonObject();
               JsonArray var14 = (JsonArray)var18.get(var20);
               var13.add(S.d("07AqIzLM7Dg=", -1221317452), var14 != null ? var14 : new JsonArray());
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

      String var1 = var0.replace(S.d("KIQ=", 131976618), "").toLowerCase(Locale.ROOT);
      return var1.matches(S.d("ACvMuCxyhrKNTU2L8C6R43cUsEgjv7ey", 900252729)) ? var1 : null;
   }

   public static Map<String, Object> parseUrchin(JsonObject var0, String var1, String var2, Recovered_3y var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonArray var5 = Recovered_2i.jsonArray(var0, S.d("Cbh8hEbzKZI=", -1497369082));
         if (var5 == null || var5.size() == 0) {
            return var4;
         }

         Map var6 = var3.getPlayerData(var1);
         if (var6 == null) {
            return var4;
         }

         Object var7 = var6.get(S.d("8Y6UddFW+SGYT5ZipHl9pElMaoupgYSuDBM=", -652635963));
         if (var7 == null) {
            var7 = var6.get(S.d("mJBc5pfnbrMlI/KKhMD59LuLzbeG6nnER2Qp9ThE", -1808784363));
         }

         if (var7 == null) {
            var7 = var2;
         }

         String var8 = var7.toString();
         StringBuilder var9 = new StringBuilder();

         for (int var10 = 0; var10 < var5.size(); var10++) {
            JsonObject var11 = var5.get(var10).getAsJsonObject();
            String var12 = Recovered_2i.jsonGet(var11, S.d("LWuqYD5amuOyVKrHj1LA4Q==", -1382408791), null);
            String var13 = Recovered_2i.jsonGet(var11, S.d("PQHCMuGEJqJXlu25", -2058512741), S.d("kzUA7/WagGdzrMDKfbPLwTfL", -791612781));
            if (var12 != null) {
               String var14 = TAG_SHORT.get(var12);
               if (var14 != null) {
                  var4.put(S.d("mSOPfmjGHq2j6YmtU4rnv+Tt", -261219964), var14);
               }

               String var15 = var13.replace(S.d("89c=", -1016779973), S.d("ysXm5VUY", -2109705677)).replace(S.d("H8o=", 453674359), S.d("x5E=", -807275816));
               String var16 = Recovered_12.parseTooltip(var15);
               String var17 = Recovered_12.capitalizeWords(var12);
               String var18 = TAG_COLOR.getOrDefault(var12, S.d("YFbwgw==", 1879830718));
               String var19 = Recovered_3w.color(var18 + var17);
               Recovered_2s.print(
                  S.d("/G4UJisuWw2kS+Xxw4I11smP27/S2n2Rwu6NYQfTJ/+ysCNn0vxX7KSZZlGQAAByZ64lZsstYZ+5gw==", -594208985)
                     + var19
                     + S.d("+UnvFNtYUIA=", -811109027)
                     + var8
                     + S.d("v7PyLG+VBPA=", 306386726)
                     + var16
                     + S.d("5hY36MCm", -40622359)
               );
               if (var9.length() > 0) {
                  var9.append('\n');
               }

               var9.append(var19)
                  .append(Recovered_3w.color(S.d("1sUKzDg5wzcBeoDT", 2000228590)))
                  .append(var13.replace(S.d("1tQ=", 1830229176), S.d("h1s=", 110876823)))
                  .append(Recovered_3w.color(S.d("TeqboUPC3xg11w==", -544564120)))
                  .append(addedBy(var11))
                  .append(addedWhen(var11));
            }
         }

         if (var4.containsKey(S.d("4b0OcpnET+4QmGeFbM5RHG8I", -391957090)) && var9.length() > 0) {
            var4.put(Recovered_3i.key(S.d("JKv60diyhpBYINyu+qybQ/HB", 1065645494)), var9.toString());
         }
      } catch (Exception var20) {
         Recovered_2s.print(S.d("knXiQZpeDTim8pJXKDxTbF+MpAouFvgyl2PTctD4V3MbaWBCjWpySDKJ1+w=", -1521981553) + var20);
         Recovered_2s.print(
            S.d(
               "AX3xd0yf6S9L84dm2BOeHDwxawgZnXjCjyfDQpig5LeKIhbTQ/zmpzZkhLd1l76tlBhQo80me6HF17wQXkxPJ+tjyEJeQw4ys05GzUVOAQEwfKraZ45YyjHFPRogn85Q+FzvJmUYUe4P8QeqQlqymz0ArxIQm85Tpnig8NBLNBfvzj3E+YrxCKUwSKxQhwfr2Pc=",
               -801958857
            )
         );
         Recovered_2s.log(String.valueOf(var0));
      }

      return var4;
   }

   public static void handleUrchinMonthly(String var0, String var1, String var2, int var3, Recovered_3y var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "l3xmQxF0PWs/uuUYEHJQ9V9wXEL0d1NjCIaj0mAWUyk3I3OLC0UPteYaJfw3yJezT8M2tI+/VbRtWdU69X4xNUpfLf5FEQGrPvI170nZQsZ39iKt9iX/8t/Ds0wShwxf5EsBIi+tgOYm2kIBX8CztQ==",
                        1281935930
                     )
                     + var2
                     + S.d("urrNjD0w7QqnrA==", 191952361)
                     + var0;
                  Recovered_7.HttpResult var7 = Recovered_7.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinMonthly(var7.json, var2);
                  } else {
                     Recovered_2s.print(
                        S.d("wGMG2sW9htSduW1i7CY6yQ+z1ezdee9cuto2Vm2UuqwU5dAzQ00IU78Tc5f8049ZfDdDpSJTZoRTlfZvh33IyYNlxHMATKwrAAblLvGUfgibZg==", -282776841)
                           + var7.code
                           + S.d("svks4w9/RAbKdPcR4ZqwVRukfM4vH95MElo+bJ+hHmupDPIOM/ZJd47mT+plHD3p4YAiQqTcTawGJ9hvuVumodrUfQvfKAGCqHk=", -617719981)
                     );
                     Recovered_2s.log(
                        S.d("oE3n3wOp0/iPjYC+XcPo8zidSRVgIA==", 1503846096)
                           + var7.code
                           + S.d("/dLnGWus/M8Nr1IaNkZ3gykaDnlkaGeX0VUyUp97vJN89pq4XwWlv62L4gga4QXaDXraFYLE0jbAvUnRFz1mrg==", -1755018801)
                           + var1
                     );
                     var5.put(S.d("SkhnG8bHziq8fw==", 683119187), true);
                  }
               } catch (Exception var8) {
                  Recovered_2s.print(
                     S.d(
                        "40B+/d5BrYZoJ4Ste5YdBq4QLOVHg7Bszbb8b9O9LOgv/Ea1VZXYQYj6AOBopVx6xfxm3J8pDDn/0aaK3kfKvForzSYv2EKHrJjlwxDW1KzGYuxkRfwKrNYTp4WGVK2Ybm7c568D3Ife106l7i5aagTrLz4WzR5zIKHVcYWFN0fhYZGGpzCkw2ZeAICrtSNkDxsezRExGlibokFS6OI=",
                        336479157
                     )
                  );
                  Recovered_2s.log(
                     S.d("+tiEHgu4UbGwQZmgXVBSIFQHAXoGPFZ9r1vIgkmfpVRAVVsxPfMA6MC8COO3Q89oDEqL+vyUY0EWMRrw2d6Q7ccQtclGodc4WDMxjIHAPZDRjaycMaCtDg0+", 1985451895)
                        + var1
                        + S.d("R/KATQ==", -112197785)
                        + var8
                  );
                  var5.put(S.d("PlfvJrZLM+4/kg==", 563122993), true);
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
         JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("kuyS0zcjJxaXjw==", -1218132046));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("i+RteX2ij/l8Qw==", -1482169675));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2i.jsonObject(var4, S.d("cjtlVjSizt4ycxr7E3s=", -1940958192));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("Ehjag1JfxgIHjbvRAMb8pgdnP9DkjVWn/yMHQPjFyZQjWAtubeFsCg==", -962120397), -1L);
         long var7 = var6 < 0 ? -1L : var6;
         int var9 = deltaInt(var5, S.d("NzEn5NO+n2ur6dHaYC00iKTJIJ9DVm8R", 621047821), var7);
         int var10 = deltaInt(var5, S.d("/jUbT/90jcXvPOTlGolVXo1Xt3CfyJ3GVST2Sw==", 710076916), var7);
         int var11 = deltaInt(var5, S.d("qzHS4ciZ01yMg8Zmiwapl7Vgh8a4TdrA9JabLgwHcepgFQ36Xb0=", 1383481697), var7 < 0L ? -1L : var7 * 15L);
         int var12 = deltaInt(var5, S.d("oOrKYCAj+i0lAD8GQXlMbmCo9PZGAWYAcHpKBdvo0LMU9AEaahv0dA==", -1019453714), var7);
         if (var9 < 0 || var10 < 0 || var11 < 0 || var12 < 0) {
            Recovered_2s.log(
               S.d("EgmF8vULe8hYM1RFtval0ViV0BwTXCxhrfOXSjebMpClFlqrW5A=", -1107274689)
                  + var1
                  + S.d("Ul6OXmaiL6sqbI69fx40TamDxZg3qTD9fMP1djioEA+GYwD/BbyeaPNyc6j6jBTYgKokfqA/xMfdn323t4N9irxeNBm4jO6ACRfXnUHU/vHJQ7/3", 537194637)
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
            S.d("ytwsf2qIivCp9gdumoU=", -696537110),
            Recovered_3w.getFkdrColor(var22) + Recovered_3w.color(S.d("LoaKBg==", 1286698946)) + S.d("j8s=", 535088390) + Recovered_3w.getWlrColor(var17)
         );
      } catch (Exception var23) {
         Recovered_2s.print(S.d("XqPP9rwpdNPjHb5Ki+BJJefIbJo3oorOnNpFrrngHQn9tLzwiwwEKq2xMXYUEcZT4eYh24Yc91Hb9w==", 776044706) + var23);
         Recovered_2s.print(
            S.d(
               "HOMt57NqgnyEwuWUwaNfn9v4AUgFeES2DCJFZFMsz9xeJ4Acay/Ohn1IcguEw6IJA3rjMdFWwQE3QKYo5dfckgPfxoWJA712IOLMhCq5bXrYCEZVi7ZsancEFvUp5Was4WFK0kKsU1hywkjnV2xBTCd2xbevWxzZad+4IFfq5Liy8RtYvqv4fhrZvP/3lDaztfw=",
               -1559690911
            )
         );
         Recovered_2s.log(
            S.d("K4FuUHA/MVtmJ5oEgKZ7Hx3mFyizR+rrPhHMzGYFHmrIeGNuQHwZfpIYNS3jw4hGrcBi/3LGnCdcdQ==", 1998784552) + var1 + S.d("RcQdiQ==", 1228505366) + var0
         );
      }

      return var2;
   }

   private static String addedBy(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("Fr0xx+0I1VOKki+oUkkxP+Vf64KdbcVsvD8=", -96418090));
      if (var1 != null && !var1.isJsonNull() && var1.getAsBoolean()) {
         return Recovered_3w.color(S.d("hNR5JwyWLfYkJacC/7qGq2xXjaYk2cpCC5P+N0KV", -746710229));
      }

      JsonElement var2 = var0.get(S.d("+fESRXlkMN58Pz7w8dcCg7vtFZRpsVgMXjHCJ1bfRnXhNg==", -1361758390));
      return var2 != null && !var2.isJsonNull() && !var2.getAsString().isEmpty()
         ? Recovered_3w.color(S.d("CO+/BrVm6XczC5GXoks=", 19264255)) + var2.getAsString()
         : Recovered_3w.color(S.d("sFvPjKQ9l+ii16XwbvpeQ5YsZBh9aZWWjqgb5pwAsFc=", -1696667620));
   }

   private static String addedWhen(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("iCKhBPytKx0V81zpFiQDow==", 1005210364));
      if (var1 != null && !var1.isJsonNull()) {
         try {
            long var2 = var1.getAsLong();
            String var4 = Recovered_3k.calculateRelativeTimestamp(var2, System.currentTimeMillis());
            String var5 = new SimpleDateFormat(S.d("0wKLcbJW8L8ei00rWbgKixImyP57qdTpyKTm/6MLZK0=", 1506311382)).format(new Date(var2));
            return Recovered_3w.color(S.d("U4kYkqLFr6oWN5KotGqTOQ==", 59931136))
               + var5
               + Recovered_3w.color(S.d("HFlpGB+UbOE=", 1819176985))
               + var4
               + Recovered_3w.color(S.d("mq3/AEZflsSUGWvCgdM=", -174304832));
         } catch (Exception var6) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static void handleUrchinDaily(String var0, String var1, String var2, int var3, Recovered_3y var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "qvnnaGrTOdQe6I9L9ysNd+hO/7C6gzp0KMyimcjVFnaP6l9bgzEuS8IbjiMbA6j9CHaOM8cSRvOz7lkbGSyux0jk0sw2ol3tNO+jClpvJ5X4gXBdetoqzuXsZLWUdUfv8fxPe1+Oo9lgr2ns",
                        214553002
                     )
                     + var2
                     + S.d("kAToV8iV4OPz0w==", 1488998819)
                     + var0;
                  Recovered_7.HttpResult var7 = Recovered_7.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinDaily(var7.json, var2);
                  } else {
                     Recovered_2s.print(
                        S.d("JBneiMy2UpfkShTIaXZYml/qs6NQR0026ezqy6LzCFXHNQMQNOPjdUKKLMg8LGnALxe7s8Iyk4JPvooXIYxgga7+cgngrYR5N0+rEony/5LyZg==", 1718323930)
                           + var7.code
                           + S.d("Cur2j7mN76800HOxUKyhsVe/wwMA1RBFxUfus6fPI9QSOhVv9rNyXvkg2zfTtnd6ufhnErpCgMDbScOXjMzQUVA4mg/fIQ==", -1719450512)
                     );
                     Recovered_2s.log(
                        S.d("gwdRWzFyomn8ti6nk7vNxUvwSYMV6w==", -508776229)
                           + var7.code
                           + S.d("2xKT1KCv0vJruMbMA9SukicTGDsXU4RMROPYraj0qc2nz1J5NZk/n1ktMEJc55LXPRC+teqI75Pj8vb3", -3742582)
                           + var1
                     );
                     var5.put(S.d("CL+5Lc6EvaAkHA==", -2075846257), true);
                  }
               } catch (Exception var8) {
                  Recovered_2s.print(
                     S.d(
                        "0kytW52CJV2o+QxUsfnBxoS0AkW/bSIq3SKRcVNVholot3dP6RqILbupU4dyQv/VuyYMEn63DsPD8U56unpbf3fwWd8w9Ep+/Xhx6GmY3lX1a1UotSz/GgiQ6Jvx9t46JyVkh/3FmJ3ohqSaMug/XFQ/bC2/chQzHmFasp6z9uMBBlwTrcXUaz4qEco8XY4k6Jt6Ps4EJrnsCg==",
                        3622105
                     )
                  );
                  Recovered_2s.log(
                     S.d("Mp87X60wkA6WaMNhk2eS/pcq4Qbs+U51btKxaUk/+jy7qLIUIFhPR4betz/79Fesm0Uv3vY1gyDTl9e3orzEveQOedCKuX8pvkOZtkSZPMLye1gHRdg=", 818777283)
                        + var1
                        + S.d("NPfZfg==", -572220905)
                        + var8
                  );
                  var5.put(S.d("TxECgptePkQSsQ==", -488591679), true);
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
         JsonObject var3 = Recovered_2i.jsonObject(var0, S.d("7XBSeAEZMax3nQ==", -586736620));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2i.jsonObject(var3, S.d("TSInawenWPT9SA==", -1393553813));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2i.jsonObject(var4, S.d("6n2XrFslI7lASkPoH8o=", 2097686397));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("gMqLbs+ShF3ehMs2SLnLJ2xILRXIPFkMYF1VvegyvSu9X7/XUAr+5A==", 65910973), -1L);
         int var7 = deltaInt(var5, S.d("o+lSVX0yMOHeMpXC5aBCpodl/ZmWDZKfn7G6jzjpyZhjdygFXhnwMQ==", 719764538), var6);
         int var8 = deltaInt(var5, S.d("X+8whXq16gkhNizhdulBoz3JdSYUg8Q2sH0Pg423KVdamYbMY9ce8u6lS/cDkRSi/U+3Gw==", -1045745528), var7);
         if (var8 < 0) {
            Recovered_2s.log(
               S.d("Z/6p/buuW4l/Y6bZMVv9N4DQj1b1a7/xSinJQWjJjTBfUw==", -1548991663)
                  + var1
                  + S.d(
                     "Z7Y//D7Q4Y6A6UptkpInfc8E1ovs2gvAGL2PWmARYdnMbFQ+ohexd3FxNsNXaWbQAnRBoOXLSAW9TWaiefmJzHUdH7z+mqtsfwPwV259d7Ns4bmud+3tTEi83OK8aA1UG5zRKtd58KkUs6ZUPk0=",
                     411817208
                  )
            );
         } else if (var8 >= 3) {
            Recovered_3i.put(
               var2,
               S.d("KljvmgkQbVMj0SwYtNA/WOr/", -950357506),
               S.d("PQtCvHee2oU=", 1596156685),
               S.d("wzIrTvxSiPNWz+2G+J98mO+MfnhtQbhc4zkg7Ua2", 620700738),
               var8
                  + S.d("CtUGWfjNGk8Qy49tU1L9BJbxyhJcYZASMV8zFarh9gNJri11+AdQeRHjjm7ZB2XPjhN34pRA", -977068840)
                  + 3
                  + S.d("eMYmiPPvO/+UkcK1BwCXXWNn", 204000877)
            );
         }
      } catch (Exception var9) {
         Recovered_2s.print(S.d("Ec/F7lV5sHtZSuReLdsTMYQ/IeI+0wPU5xb6geaQ4L1MC1NnldWMqMA7t6DJqsBZrvhAP2h0", -1792880516) + var9);
         Recovered_2s.print(
            S.d(
               "KoRR9vwomWjQkVIaxOldU/pivQprgo+l0f9TyXOdwbMP12314znJ+BzxjZA0azCuUMSHhF5hNrBLrkdUOXWVNlbX1ZC0VyYkEAMuuhd3+4qhBGwr5NzBaN8SRlUlwOLdKSj2SoKPmkBpcNFD3tgOQW4ZGnl7C9Bsak7P0JQ6HSMbUiIoYHtCxR4UCVVBPFlG2Gk=",
               -1026720144
            )
         );
         Recovered_2s.log(
            S.d("TsUGW7eaHlxocCbUEGU0OoQAM3BXYvATadg5W32ktwM73fv9HEcrj1G69Fq0u2ugSmEy3dqQ", -1099451383) + var1 + S.d("wOwRxg==", 1637598971) + var0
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
            JsonElement var5 = var4.getAsJsonObject().get(S.d("ivXYGyYE", 499532709));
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
      TAG_SHORT.put(S.d("rskExF+/1sSTddLL", 59468663), Recovered_3w.color(S.d("xOhUgo2U", 1027518904)));
      TAG_SHORT.put(S.d("TFHRnlSSAvOacp5ZsMIc97Lc2t2WsEbkifXsL9Xe", 128321222), Recovered_3w.color(S.d("GLCDRJgmwCA=", -35278823)));
      TAG_SHORT.put(S.d("Z7Ad9AniTTOLTgkvZWCPzwVXuozdOVP6", 803493406), Recovered_3w.color(S.d("5mGwO/oAZ64=", 636587525)));
      TAG_SHORT.put(S.d("W7PDohBuu4jmtJChl3pUxbzaNTfW3omA2j9K1+VevsuZmw==", -1365839849), Recovered_3w.color(S.d("bKQeWhJL", -2140309253)));
      TAG_SHORT.put(S.d("rwsIi/gSxCZ+tWzO6oScBveFljfItGScQyzIJkqq", -736682693), Recovered_3w.color(S.d("wPig+jW+UPo=", -1596585406)));
      TAG_SHORT.put(S.d("FitwmdKzbv8+aCCjzn3cNfXOTZsnLJ78rmABPA==", -1122873903), Recovered_3w.color(S.d("VoMyTgvVO6w=", 1807504208)));
      TAG_SHORT.put(S.d("E8WuqRzpMCvb6Ch+Ydo=", 1768094648), Recovered_3w.color(S.d("X02aBlaaekQ=", 58589319)));
      TAG_SHORT.put(S.d("bi64D8AoPNXOcPPjg6E=", 704906796), Recovered_3w.color(S.d("S8d9D8DxSi8=", -1981603714)));
      TAG_SHORT.put(S.d("IVwKYF0Gtpw=", -1954349451), Recovered_3w.color(S.d("Vqe4IKUjlx8=", -1866895836)));
      TAG_COLOR.put(S.d("Ta7miAcScGBgUZ8y", 1120700368), S.d("H0J1jQ==", 585590400));
      TAG_COLOR.put(S.d("KctHTMs4EyGdn8JOaeQp5Gx89QwR/5cpwl8jhAte", 227191314), S.d("Vb4FTw==", 1324713701));
      TAG_COLOR.put(S.d("k1thCuliGjN5ME7Qs8mQPqhAVyfQIPCQ", 398136783), S.d("PefoWg==", -1442652474));
      TAG_COLOR.put(S.d("UdCPSav9amawvOvv/+FnlndjaQaK8rAKiXbqSbZHdoNi9w==", 1250339342), S.d("JM5GZA==", 2019768470));
      TAG_COLOR.put(S.d("AVQaK2zAn+6ufK/lDXm5EHRsoMrfpogZJr+8mnsY", -1941152043), S.d("w+36Hw==", 1611829081));
      TAG_COLOR.put(S.d("nwfkhLoNG3ixqM5a59BRG9SvV8jWdUwmKLZIag==", -2070881007), S.d("Hx1Gng==", 788783817));
      TAG_COLOR.put(S.d("awuTJkR7/OY+hQoHTcc=", -832646242), S.d("w2AkZw==", 1702613570));
      TAG_COLOR.put(S.d("KTo9FAzFYAQbOQ6iSjw=", -802663803), S.d("rmkleA==", -614250794));
      TAG_COLOR.put(S.d("v/Vh9HD/uRY=", 1957785767), S.d("P/ybZw==", -1454379220));
   }

   private static final class Pending {
      final String key;
      final String id;
      final String uuid;
      final String ign;
      final int epoch;
      final Recovered_3y mgr;

      Pending(String var1, String var2, String var3, String var4, int var5, Recovered_3y var6) {
         this.key = var1;
         this.id = var2;
         this.uuid = var3;
         this.ign = var4;
         this.epoch = var5;
         this.mgr = var6;
      }
   }
}
