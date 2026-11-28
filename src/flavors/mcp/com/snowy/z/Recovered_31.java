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

public final class Recovered_31 {
   private static final Map<String, String> TAG_SHORT = new HashMap<>();
   private static final Map<String, String> TAG_COLOR = new HashMap<>();
   private static final long BATCH_WINDOW_MS = 500L;
   private static final int BATCH_MAX = 100;
   private static final List<Recovered_31.Pending> QUEUE = new ArrayList<>();
   private static boolean flushScheduled;
   public static final String PS_TAG = S.d("cZYkQJaJuireJh+o5LCVd4uq", -1366457258);
   private static final String PS_VALUE = S.d("fz9Gf1FMC2I=", -1803003530);
   private static final int DAILY_MAGIC_DEATHS_PS = 3;
   private static final int MAX_FINALS_PER_GAME = 15;

   private Recovered_31() {
   }

   public static void handleUrchin(String var0, String var1, String var2, int var3, Recovered_3b var4) {
      if (var0 != null && !var0.isEmpty()) {
         String var5 = normaliseUuid(var1);
         if (var5 != null && var5.charAt(12) == '4') {
            synchronized (QUEUE) {
               QUEUE.add(new Recovered_31.Pending(var0, var5, var1, var2, var3, var4));
               if (!flushScheduled) {
                  flushScheduled = true;
                  Recovered_36.scheduleDelayed(() -> Recovered_36.async(Recovered_31::flushBatch), 500L);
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

      for (Recovered_31.Pending var3 : var0) {
         var9.computeIfAbsent(var3.key, var0x -> new ArrayList<>()).add(var3);
      }

      for (Entry var11 : var9.entrySet()) {
         LinkedHashMap var4 = new LinkedHashMap();

         for (Recovered_31.Pending var6 : (List)var11.getValue()) {
            var4.computeIfAbsent(var6.id, var0x -> new ArrayList<>()).add(var6);
         }

         ArrayList var12 = new ArrayList(var4.keySet());

         for (byte var13 = 0; var13 < var12.size(); var13 += 100) {
            List var7 = var12.subList(var13, Math.min(var12.size(), var13 + 100));
            sendBatch((String)var11.getKey(), var7, var4);
         }
      }
   }

   private static void sendBatch(String var0, List<String> var1, Map<String, List<Recovered_31.Pending>> var2) {
      JsonArray var3 = new JsonArray();

      for (String var5 : var1) {
         var3.add(new JsonPrimitive(var5));
      }

      JsonObject var16 = new JsonObject();
      var16.add(S.d("/6cF+CdTEglrNQ==", 1015830985), var3);
      JsonObject var17 = null;
      String var6 = null;

      try {
         Recovered_2w.HttpResult var7 = Recovered_2w.postJson(
            S.d("sHngQMNnG7dcCEvu4u7Q4sNi05YwqiVnE5g/vBGGX0T4bM6lKHXIlrUSmqgMg8gO/I8PBXi5Smfo0ZY/cb68+OHkfn68AiFhbGM=", 997072051) + var0,
            var16.toString(),
            10000
         );
         if (var7.code == 200) {
            var17 = Recovered_3q.jsonObject(var7.json, S.d("cuUk8mzmVFu+xd6zvVg=", 1853524591));
            if (var17 == null) {
               var17 = new JsonObject();
            }
         } else {
            var6 = S.d("niH8ZlYgeA3nPNHRuSrsq5dV5U+gD2H6iOSQ0RUQ", 735748002)
               + var7.code
               + S.d("pHjffx3J8mzzAE8eSqu/k9zn/PVymk2v7fECIfLYzAkog+QfxR0AEyBsgLj9YCH0D+wgBH3aVmaRXg==", 1146454939);
            Recovered_36.log(
               S.d("7fYlxg0iX0p5Tfc2TyRuqLsBqmiegw==", 1006051777)
                  + var7.code
                  + S.d("q8s47ZtcjfPFeah4yhROD8a9wqe04VO3H8qCSYDrLrzGD26cdsWeMoZXelpr5QWj", -1167866870)
                  + var1.size()
                  + S.d("4yDnGq12y+I9At/AvNhn9g==", 1017989897)
            );
         }
      } catch (Exception var15) {
         var6 = S.d("bHDCqpP/HGqgpdteT2XyV12mDTQeeqECXYHIfA7MZ0Cc+zmRz8csP2dOPqN8qEPBQorrkOeEr+xiT1tuxJcwT+RVEpt0jBpxk3jPaULAHHb4yfF5kAjqE/Yw", -2100450412);
         Recovered_36.log(
            S.d("V4Nv4YEWg+i3gHbejWcGWTvTKXhks8B09cNcfOvtetIuq0XAQ2zmYvTHVl84Eo2o/aHD/nTgtJyM90NFnoqUQYuj1HaZhqXkKqc=", -907354559)
               + var1.size()
               + S.d("BxRVv8pIgwXlYRgu2EzViiCDCg0=", -2013438703)
               + var15
         );
      }

      if (var6 != null) {
         Recovered_36.print(S.d("tlkaTEVvzfGOYZee2cYM2zEnUlmBBXc11xXZ6C8+phYi1Hmk8yzvry7G+LQ3dM7AFmVEiw==", -292794562) + var6);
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
         for (Recovered_31.Pending var11 : (List)var2.get(var20)) {
            Map var12;
            if (var6 != null) {
               var12 = new ConcurrentHashMap();
               var12.put(S.d("WBBZYPVERbtvvA==", 551651181), true);
            } else {
               JsonObject var13 = new JsonObject();
               JsonArray var14 = (JsonArray)var18.get(var20);
               var13.add(S.d("j0+FksEdZ3k=", 157195151), var14 != null ? var14 : new JsonArray());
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

      String var1 = var0.replace(S.d("Qjc=", -1683449714), "").toLowerCase(Locale.ROOT);
      return var1.matches(S.d("g3vSh8jhSc9FCf3w2aw9skld072hTwNt", 2099509028)) ? var1 : null;
   }

   public static Map<String, Object> parseUrchin(JsonObject var0, String var1, String var2, Recovered_3b var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonArray var5 = Recovered_3q.jsonArray(var0, S.d("N73HKQP+rKU=", -1771994900));
         if (var5 == null || var5.size() == 0) {
            return var4;
         }

         Map var6 = var3.getPlayerData(var1);
         if (var6 == null) {
            return var4;
         }

         Object var7 = var6.get(S.d("ypwvkvL3FcCPY5sAC8LPxVmkmp+VsdNxWu0=", 602492354));
         if (var7 == null) {
            var7 = var6.get(S.d("o//oia8mbiB0xE5hBFjl5JuS1taA6J2ACHcISzFK", 466357523));
         }

         if (var7 == null) {
            var7 = var2;
         }

         String var8 = var7.toString();
         StringBuilder var9 = new StringBuilder();

         for (int var10 = 0; var10 < var5.size(); var10++) {
            JsonObject var11 = var5.get(var10).getAsJsonObject();
            String var12 = Recovered_3q.jsonGet(var11, S.d("j5GuQgbbE2vU8CRubOG5RA==", 1420999490), null);
            String var13 = Recovered_3q.jsonGet(var11, S.d("3GnbuPGQEpb8MFSg", 2078835302), S.d("9Lfd/sFfP+fS2EtSzfk5Ou6u", 89604060));
            if (var12 != null) {
               String var14 = TAG_SHORT.get(var12);
               if (var14 != null) {
                  var4.put(S.d("ZbpQFgPRm0gTbdqd/uFe0Pnn", 771403483), var14);
               }

               String var15 = var13.replace(S.d("jBk=", -1611338978), S.d("vrHGQP8q", -1547401339)).replace(S.d("b6k=", 1433390908), S.d("diM=", 1568593966));
               String var16 = Recovered_3n.parseTooltip(var15);
               String var17 = Recovered_3n.capitalizeWords(var12);
               String var18 = TAG_COLOR.getOrDefault(var12, S.d("CzxjCg==", 1326520273));
               String var19 = Recovered_3j.color(var18 + var17);
               Recovered_36.print(
                  S.d("aHO53Jo44GLH0CIqbKSqZB1yQKJE+NDfxFJ5XYbMYJoR6rOPObajubQU5aUSe4cZhKvw0V51XuU6bg==", 215021131)
                     + var19
                     + S.d("J9ua4kCF36Q=", -1835603369)
                     + var8
                     + S.d("jZohnjebVYM=", -270339062)
                     + var16
                     + S.d("nhHWvd5J", 1715999704)
               );
               if (var9.length() > 0) {
                  var9.append('\n');
               }

               var9.append(var19)
                  .append(Recovered_3j.color(S.d("al+/139LlUK307WA", 850330710)))
                  .append(var13.replace(S.d("bQY=", 930825895), S.d("+PQ=", -913854721)))
                  .append(Recovered_3j.color(S.d("Ib6eeoXurQrItQ==", 201628711)))
                  .append(addedBy(var11))
                  .append(addedWhen(var11));
            }
         }

         if (var4.containsKey(S.d("nXp/uCMZmqEeEO+S1lIlw4Ff", 1388883045)) && var9.length() > 0) {
            var4.put(Recovered_3l.key(S.d("S5cGjLYSmFCbSacUHC8V1wkn", -1818394142)), var9.toString());
         }
      } catch (Exception var20) {
         Recovered_36.print(S.d("J84nRGZQzYfzqye4bg0mZ8upjZGyDN7pTmjrHzjHB+kGZuXm9EL4KnvKic4=", -1158557094) + var20);
         Recovered_36.print(
            S.d(
               "0aqyafmtz/IrmuWgbdE8ebGVCKWaI32UPBTo39X028oyQbjFIq+VmvOjMl0BxRpUJEUAb631HOHnxHFN90uYwhir2SdYMuPHOXnkpNZG7F9Q2bz44qXoNyClRJW7Uuhjzpp/dAXwtj/cb1VJc28qaDEjGuwYH7nanlkB9c25hV735bquTN5oFVNJUcq3rmIWHds=",
               -1558970749
            )
         );
         Recovered_36.log(String.valueOf(var0));
      }

      return var4;
   }

   public static void handleUrchinMonthly(String var0, String var1, String var2, int var3, Recovered_3b var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_36.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "o39KFIBIzej5LxyMYJGYq9GOjqaWrZn9r+r/Yv4Z/rBuFFks7DTlKfsG87btz9diwSdP22ayvrWMXMZTadP2N0N+Dyy0LxNUwgFgOs4KRrxMAu5qwsXzTWoxT+jtEvsupqNQYS9rrzDMay0DV577zg==",
                        655067193
                     )
                     + var2
                     + S.d("5gVP42njvnKHuQ==", 531144940)
                     + var0;
                  Recovered_2w.HttpResult var7 = Recovered_2w.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinMonthly(var7.json, var2);
                  } else {
                     Recovered_36.print(
                        S.d("eySagci5/dcOfmS0mthivswQ3eR/NRZsR3nWTbvz6cua7oDR03iGD2gBtQU8BMTqNffFZFwgAc9wDtlSjPDO4AvMek0Fjd4gm9hfiOW9aDm61Q==", 97122842)
                           + var7.code
                           + S.d("zTzILR/u0O/HDwRNrZVauuB+RReQO5MDtwKg36r3s7NovAiTa+kL0YDZOJLFmCjIfTXx5t8FrfUnO/ovbLAodcSRgHgamM78TsY=", 1674562939)
                     );
                     Recovered_36.log(
                        S.d("wniK2akErG16A7o8rcTt7BbIg26eYw==", -1135762667)
                           + var7.code
                           + S.d("vZt+a85BS7FSHcIZl3wS0x6xcsKIlPRWtE/rxoIQA/7MEs2q5V7q3jAAX0Sb96YZ/G7JXWideWuOBtsZN0awwg==", 595409880)
                           + var1
                     );
                     var5.put(S.d("QOG0JD/VM+ekgA==", 1669641985), true);
                  }
               } catch (Exception var8) {
                  Recovered_36.print(
                     S.d(
                        "d6LOAZ2gCqNEUBpF2wpC3VhCRKd4O5PtJt2q49uY2P+y9syvIYtL4ycGTSnn07+//LwLbYaJx8toPWPC6ELqgt4hDIz+J7lONfcBSDA0IeqOzgibpfFvpHVEvDOOq0xN7CfWYtSxvdJK/ZcUYbFfUx+9MfA4++ihd1CK8ENbmvm/DVihXPpeAqF/JxzrSP0q1Qhd1iIP+s1zLhoUjU0=",
                        401920625
                     )
                  );
                  Recovered_36.log(
                     S.d("dITwxukE+Mv7lc7byL2VfddbOVMmN6DnVSoH+58hSNfNQ7wSDt93DEocxZMPgmSE6YAzB4lKlEqyd5RrTGGE6tZBvUaSF+PmQsY6sw5maK5r1b+RqKXKFu46", 1826502)
                        + var1
                        + S.d("0ixLww==", -1675585978)
                        + var8
                  );
                  var5.put(S.d("ea3UxQOlOC1rRQ==", -125709776), true);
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
         JsonObject var3 = Recovered_3q.jsonObject(var0, S.d("ph6lSFpAndfbtQ==", -1454442470));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_3q.jsonObject(var3, S.d("gQsOrvxuT3U9ug==", 848011887));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_3q.jsonObject(var4, S.d("irVSvieiLgJD+7iAhT8=", -310891131));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("6/kdzMsN4SkE/ZT+Y8mC8FVcqVKcSICjOKCsAtEJGdA//kAHibybwQ==", 814895377), -1L);
         long var7 = var6 < 0 ? -1L : var6;
         int var9 = deltaInt(var5, S.d("T0sP/YpPQ+9YVYXIqGQXNItCcssrwwKw", -1523801599), var7);
         int var10 = deltaInt(var5, S.d("IqPJ3AqaeW2mOScSf65RYMhvx+8PzRA5rilbxg==", -881874155), var7);
         int var11 = deltaInt(var5, S.d("GPomN4NzoXAYlNkcQYrBxuBWYVA01+U9CHJ6aIHdwcXSk88WPNI=", 1033646509), var7 < 0L ? -1L : var7 * 15L);
         int var12 = deltaInt(var5, S.d("Gm+/cFBkvRijIx4V1YQqIuL3chmgBOrgH+jRXXC9KQEuoBa7ps7sbA==", 581570345), var7);
         if (var9 < 0 || var10 < 0 || var11 < 0 || var12 < 0) {
            Recovered_36.log(
               S.d("p6hzD875eesAmmiN9zVur2RhLKCrwycqiLABzlUN+frzGQc5/tc=", 435311568)
                  + var1
                  + S.d("+FglkyIwEt+JoZRzS+iKZXuA3offc9sjnBsj16XRj3iTzxGaYIbNqsyfcq51elQo1cOeCPdgmDA4KOYTspAH37ed7QN9yAlotg3JaY+9Ij7n3OA0", 558314997)
            );
            return var2;
         }

         if (var9 == 0 && var10 == 0 && var11 == 0 && var12 == 0) {
            return var2;
         }

         double var13 = var10 == 0 ? var9 : (double)var9 / var10;
         double var15 = round(var13, 1);
         String var17 = var10 == 0 ? String.valueOf(var9) : Recovered_3j.formatDoubleStr(var15);
         double var18 = var12 == 0 ? var11 : (double)var11 / var12;
         double var20 = round(var18, 1);
         String var22 = var12 == 0 ? String.valueOf(var11) : Recovered_3j.formatDoubleStr(var20);
         var2.put(
            S.d("K7wmLuJJ3X6Jp/ScGtU=", 417211301),
            Recovered_3j.getFkdrColor(var22) + Recovered_3j.color(S.d("p/YxZQ==", 519057263)) + S.d("Mdg=", -1957559056) + Recovered_3j.getWlrColor(var17)
         );
      } catch (Exception var23) {
         Recovered_36.print(S.d("hvXHQ9dZYzN18LVQWKpN16PeVLeEE3gNbbLusiMxzeAq46/CmeHWCS+lMQD4lE4ipL0+mEqrXBym0Q==", -1761260870) + var23);
         Recovered_36.print(
            S.d(
               "fg4sf41IDA6B9wAxxDz3YjsCaFQhxERu3RjZDrNZ6fMxYdFXEgBZhiD+JkJqG5FzLUKlbSSnL/nZjrLxrHgvThenXPzaD17w3QkoyghDtqWTg9jBjbEiXt+LmnCZw/335c2fRyM/1sR7dnJ6PQhCckl1Tb8t+L3CJaTKYd2mbj7JgEzJGJod86ei/P1kZsFQgEc=",
               -2037905398
            )
         );
         Recovered_36.log(
            S.d("Mt7G+rl7PcBpdH+5jvkUkKcmRNm7diI7+uFJcb3zzBmbeRLIARrmBDY7PNYXdmWDzHsbBfnUd5lJ/A==", -98367708) + var1 + S.d("JEWK1w==", -1827455684) + var0
         );
      }

      return var2;
   }

   private static String addedBy(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("lMTRFZaTtvHfa9DrCCKFS94yNfjXKB/3hdQ=", -1858149362));
      if (var1 != null && !var1.isJsonNull() && var1.getAsBoolean()) {
         return Recovered_3j.color(S.d("kb3sym7rr0vjOxiPIYjqTMRsnjLdeBvkC/UCo8bt", 1559801254));
      }

      JsonElement var2 = var0.get(S.d("BQ+GQJ9rnNrCVclhJQlFol1DT8T1hK3aVQWA7ZHWr+HsNQ==", 547589817));
      return var2 != null && !var2.isJsonNull() && !var2.getAsString().isEmpty()
         ? Recovered_3j.color(S.d("RgguKkL8cm5/jYvd0d0=", -736765873)) + var2.getAsString()
         : Recovered_3j.color(S.d("Ak3qY3MJtM8m3In7lVio58rjXypBVfqWtru6kRtdhDg=", -524140536));
   }

   private static String addedWhen(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("ponyCw9M4I6JBKv/xYNdlQ==", -374703591));
      if (var1 != null && !var1.isJsonNull()) {
         try {
            long var2 = var1.getAsLong();
            String var4 = Recovered_3m.calculateRelativeTimestamp(var2, System.currentTimeMillis());
            String var5 = new SimpleDateFormat(S.d("d+MOBE9cNKb/CWD3wLZTOZml95pyqK0cbuHr4Fi67O0=", 476437413)).format(new Date(var2));
            return Recovered_3j.color(S.d("RKK723pIf7Rv8hMHHrk2vA==", 1979212644))
               + var5
               + Recovered_3j.color(S.d("eq4rn09HEGU=", -1759700606))
               + var4
               + Recovered_3j.color(S.d("j6+hgFnQ7tUwDFgV7sg=", 130538678));
         } catch (Exception var6) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static void handleUrchinDaily(String var0, String var1, String var2, int var3, Recovered_3b var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_36.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "OqTLGmrqxQtg6eYvPw0t23TM882B2gIldlvwbHF6qmzVqLbByjvuyqInxVdhog5vsosY+x0QlHmBpTuyMSCLYkquKm6ML7K1D264biEvm3BVLMuC4gQiv0j8BrFzY281JsT4aRQcvcL3ABJx",
                        1606081712
                     )
                     + var2
                     + S.d("yTjvRuV1DXpnvw==", 1358760764)
                     + var0;
                  Recovered_2w.HttpResult var7 = Recovered_2w.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinDaily(var7.json, var2);
                  } else {
                     Recovered_36.print(
                        S.d("JRcvghqKzEvyTSYXJZ+0qfRyqFAjJEt1ynvX0s3s13KED8ILiLSbzX1gWK3+wKIlC6gdQ5B3A2vQdHVKeu2xXXO4A+GWFjNetDzaTB3jYYZilg==", -1730381298)
                           + var7.code
                           + S.d("5s6/QNsbqhAh/RNviu7nprSWqp1L4KhjSKpacZ1VbQZ45I9C+YfQ7fAdnd1ybD16ei7DsMYNMb7h7bf6O8QqPAWXYsSUWw==", -1985949176)
                     );
                     Recovered_36.log(
                        S.d("VrtekZYcQ5r3/ESHiQv8ly60CeePMA==", 2037876644)
                           + var7.code
                           + S.d("UAgFkHpHH1F9EuB3BJN9K+0TPkk/3EZDnzpruHA9LoukepyZVX5+SnLDSYwV9MlnMU4+Dc5Z4vbYsnWI", -176627765)
                           + var1
                     );
                     var5.put(S.d("KlQQku4Zk1fINQ==", -1255979910), true);
                  }
               } catch (Exception var8) {
                  Recovered_36.print(
                     S.d(
                        "5mXmamAfamyFU5WkomnViVFOMVNUQuqUk60HGUVeVKcbwgebo/vcVDZROuJXvvJEse1u5bCft3lkkyl6MtMjQM18dK6y9Gt/pjUb4PXeY9mAmqHXMahUlFvATwciWv3+9h63jjDGGGMnVbTJeBpIkIXj2LDJBksCKWvauAijNU2LjFHC5mQw9C3V8gFSneEwcraelYxHfVTZNQ==",
                        -840676821
                     )
                  );
                  Recovered_36.log(
                     S.d("vpN2lHAPUScgc9ts8JyuNN84UUXDeKg9BJj+kEU4lYngHi0QIZtM1i43Kmsi9AoyQ9y1JnQWofUr9TDAW9c+32Fergz793Nx6+3ms96bM55S/HDqRu8=", -1424618871)
                        + var1
                        + S.d("YBIFiA==", -1109724914)
                        + var8
                  );
                  var5.put(S.d("XecY3i6j8/ZNNg==", 270611600), true);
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
         JsonObject var3 = Recovered_3q.jsonObject(var0, S.d("dm97FVrejxj8pQ==", 865002359));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_3q.jsonObject(var3, S.d("GgP9OW6SYj6eAg==", 456923040));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_3q.jsonObject(var4, S.d("PqCROioatjNeNsnSVUA=", -181632889));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("ihO31LsWgBln/DQlnYtyI1PRbJcglwKdbMY95xC089YWSMpPJbN/kQ==", 1910082474), -1L);
         int var7 = deltaInt(var5, S.d("x3a5OdUdsvf031KFo57zyfBxwJB2Yv0m3evim/7h5u7K4k5Xuz5q6w==", 1338170414), var6);
         int var8 = deltaInt(var5, S.d("+TBKwO3lhvtRe/lNTDt4UePs1YQzHTJ0SE+EyR+LVSntG7fdj3EGKfvGAN11eAJ9Lf9bZg==", -329555181), var7);
         if (var8 < 0) {
            Recovered_36.log(
               S.d("CN0ZLVUg3ijyGIJI5a6SQRXMPkR9BGg9MEUx/6RHFQdvWA==", 180983694)
                  + var1
                  + S.d(
                     "4oHt2tBX73khRceU2XBjANpphxQX9Qu/ONiZE1y/U74yJQElehj8dghnudU5m4aoheB7qXVYQfqWQBDez+2NKAo7rhtxFGPxJnXHN61qpMU0e+Ud74E2ExEtnyviVFYgrxpopRQQdvrmpVMFtQ4=",
                     356052835
                  )
            );
         } else if (var8 >= 3) {
            Recovered_3l.put(
               var2,
               S.d("/8dRxLznmPpGoVlJJlXXIG62", 176737736),
               S.d("UtdGrcsz5eU=", -1609837032),
               S.d("DHMkIA7UAxWlmc6otEDdRCZzCSx3OFltnrhFjtLT", -1775364151),
               var8
                  + S.d("+PZ69aQ4SI83kENNk6I2t+zgWrJZZD8lxQpNIxjnqKgH65o9fcVS2XmOJL4sR5pNvtABDW4U", 62087214)
                  + 3
                  + S.d("R3TN7ACEbYB0XKoipcc3W4C7", 1146956056)
            );
         }
      } catch (Exception var9) {
         Recovered_36.print(S.d("a3seLzXWotq/i48Yvs4vd0bcmepX2i6mEijlPA+E0JaYKjA5NLCeH3xlzmMEU+yao1GAOAzP", 1908882265) + var9);
         Recovered_36.print(
            S.d(
               "/MwmBzCc+UIn0vQ8Y8wqsYIFaIsHt4KYpqgcKBjRmasLxeh7sHNM4i7R+YjSJ2+IZDj3N1fIX0/kTH+vBtDj3jCzL4uTaFu6yBgtdn0xFMgGNhySq/PdGnDcy6EDUZeX9bKsew2WDr1v3IZEFNp3jSlwWzpzBwxVsXM9vs0s1/E7k/A1vKEXIsJt9YtFyVEUFvQ=",
               1196166755
            )
         );
         Recovered_36.log(
            S.d("/Iz2gaOMlMr/NQB/ADI3tUN8eV+J2gBnl8AZLzIVaGREUHB8M6LzmJJ2HmKbSqZOfluCAAhd", -412018142) + var1 + S.d("El/9XQ==", -1957267492) + var0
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
            JsonElement var5 = var4.getAsJsonObject().get(S.d("gTrEIXoa", 1988921423));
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
      TAG_SHORT.put(S.d("l4ApThVxpyVVYQh1", -709742003), Recovered_3j.color(S.d("ecy6kcLU", 1451225722)));
      TAG_SHORT.put(S.d("3QLtdUDDroMmUvW8NhBHYp3RqEDw1ZXguPJX7VpJ", -1793483565), Recovered_3j.color(S.d("L/dlKrwx9So=", 1851180057)));
      TAG_SHORT.put(S.d("rM7cQ/5cEjCLgrjLdaqdf+dK8f8D/3VZ", 99653722), Recovered_3j.color(S.d("P92OiL61EIs=", 34220749)));
      TAG_SHORT.put(S.d("zPAU2ntxRfYmIpAXYwsFgOVsEfOeBYKLpu4Fe2OBaGJJVg==", -1564009293), Recovered_3j.color(S.d("DuWB/zRH", 456821009)));
      TAG_SHORT.put(S.d("1uo/6e9LN+UVoJaV6n3sfKraFmhCNQXK2urWzmIq", 849458800), Recovered_3j.color(S.d("RVizj6lFTlY=", -1106711477)));
      TAG_SHORT.put(S.d("y+c3HaVN5OooMiB+AX3pIrETdot526hf0k6qSA==", 888466917), Recovered_3j.color(S.d("LqQuyMvHza8=", 795038074)));
      TAG_SHORT.put(S.d("mh4CBjvVwAAgILL0lMA=", 487889989), Recovered_3j.color(S.d("YDrz63L+hlU=", 1616337459)));
      TAG_SHORT.put(S.d("I+8X1npHUiQ+j00kb3M=", -631436120), Recovered_3j.color(S.d("qM+u4E8/OQ8=", 2127335460)));
      TAG_SHORT.put(S.d("aRr4KBd2Jm8=", -1805144068), Recovered_3j.color(S.d("GrSZqcAO/P4=", 229188990)));
      TAG_COLOR.put(S.d("dbRO7WDPq7vFItCS", -258189779), S.d("G92NsQ==", 1541737200));
      TAG_COLOR.put(S.d("Kuv0qg9RxFyAhVC/8jExKKIHvMXmLYq3Dw11ZRmA", -2083972094), S.d("dfNk/w==", 1159055390));
      TAG_COLOR.put(S.d("fwjY+d9KNH5FiNuG6tUp0RYhGwHGuLX3", 1080679565), S.d("BjyCjA==", -847588938));
      TAG_COLOR.put(S.d("mw5soZPV47W8C+MtKOa0hIfUKpfnSSsuyt+y13SJxBbWLA==", 972015130), S.d("wxcHfw==", 453357706));
      TAG_COLOR.put(S.d("7y6LBO7dCzqFYZS/t6g1OH605Toj9tVpwrUXWoI0", -1084553732), S.d("reP2Og==", 523583336));
      TAG_COLOR.put(S.d("jUyDC0bI5C6eycCPmK3Sj3xgfm5GZ3dMPo2Jvg==", -817617995), S.d("eDVL2A==", -53993094));
      TAG_COLOR.put(S.d("+2d+c7LUSbObYffr+WQ=", -1100092609), S.d("C05Kvw==", -1370789513));
      TAG_COLOR.put(S.d("zMiZfiWBKsK98xmR6aY=", -1613660282), S.d("6d8/cA==", -582956561));
      TAG_COLOR.put(S.d("MGz/nH/j+q4=", -2110346917), S.d("is2lNQ==", -702045835));
   }

   private static final class Pending {
      final String key;
      final String id;
      final String uuid;
      final String ign;
      final int epoch;
      final Recovered_3b mgr;

      Pending(String var1, String var2, String var3, String var4, int var5, Recovered_3b var6) {
         this.key = var1;
         this.id = var2;
         this.uuid = var3;
         this.ign = var4;
         this.epoch = var5;
         this.mgr = var6;
      }
   }
}
