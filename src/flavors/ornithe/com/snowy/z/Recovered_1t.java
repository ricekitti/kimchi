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

public final class Recovered_1t {
   private static final Map<String, String> TAG_SHORT = new HashMap<>();
   private static final Map<String, String> TAG_COLOR = new HashMap<>();
   private static final long BATCH_WINDOW_MS = 500L;
   private static final int BATCH_MAX = 100;
   private static final List<Recovered_1t.Pending> QUEUE = new ArrayList<>();
   private static boolean flushScheduled;
   public static final String PS_TAG = S.d("TO4Wg7F02qWgbNXSqZ8bzQIg", -1226756771);
   private static final String PS_VALUE = S.d("aOooJ4B7BQA=", -162320767);
   private static final int DAILY_MAGIC_DEATHS_PS = 3;
   private static final int MAX_FINALS_PER_GAME = 15;

   private Recovered_1t() {
   }

   public static void handleUrchin(String var0, String var1, String var2, int var3, Recovered_41 var4) {
      if (var0 != null && !var0.isEmpty()) {
         String var5 = normaliseUuid(var1);
         if (var5 != null && var5.charAt(12) == '4') {
            synchronized (QUEUE) {
               QUEUE.add(new Recovered_1t.Pending(var0, var5, var1, var2, var3, var4));
               if (!flushScheduled) {
                  flushScheduled = true;
                  Recovered_2s.scheduleDelayed(() -> Recovered_2s.async(Recovered_1t::flushBatch), 500L);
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

      for (Recovered_1t.Pending var3 : var0) {
         var9.computeIfAbsent(var3.key, var0x -> new ArrayList<>()).add(var3);
      }

      for (Entry var11 : var9.entrySet()) {
         LinkedHashMap var4 = new LinkedHashMap();

         for (Recovered_1t.Pending var6 : (List)var11.getValue()) {
            var4.computeIfAbsent(var6.id, var0x -> new ArrayList<>()).add(var6);
         }

         ArrayList var12 = new ArrayList(var4.keySet());

         for (byte var13 = 0; var13 < var12.size(); var13 += 100) {
            List var7 = var12.subList(var13, Math.min(var12.size(), var13 + 100));
            sendBatch((String)var11.getKey(), var7, var4);
         }
      }
   }

   private static void sendBatch(String var0, List<String> var1, Map<String, List<Recovered_1t.Pending>> var2) {
      JsonArray var3 = new JsonArray();

      for (String var5 : var1) {
         var3.add(new JsonPrimitive(var5));
      }

      JsonObject var16 = new JsonObject();
      var16.add(S.d("me0hfnL8BJk/2g==", 509215352), var3);
      JsonObject var17 = null;
      String var6 = null;

      try {
         Recovered_5.HttpResult var7 = Recovered_5.postJson(
            S.d("ThVvUV7965jrGJgCS7aVrShlmsawZxsFgg+/HH+VIJ2ZEcTuY89IZ8KmqYu5d/UAMbIPJ9l89ShAQdVJmCVMIA+gZz+VxrU0vZs=", -938384182) + var0,
            var16.toString(),
            10000
         );
         if (var7.code == 200) {
            var17 = Recovered_2k.jsonObject(var7.json, S.d("ab/zAhY7WVRC5Sgt3yQ=", 931856715));
            if (var17 == null) {
               var17 = new JsonObject();
            }
         } else {
            var6 = S.d("X0T+3p9PU39UlmGP8cS4vfBzbe3zOu1YxF/WJHR0", 173453848)
               + var7.code
               + S.d("tYY+UmRW9YZszBh3fJQ5CCgjT9+bnHKNy9QK7azzI7cTzaMjNUIAh9aoZeDqikdZ1nFPF0m/b7eCKg==", 1457471582);
            Recovered_2s.log(
               S.d("PDIMUsI4ewWQgLdKjJkofThrB6gvvg==", -622410204)
                  + var7.code
                  + S.d("1NdyORmQiLV6TeXBq+aPLfKstEZLoKnZ4DMl9n3Ko4N1U4VIc7fUGarYz4R7Nd2X", -1958794189)
                  + var1.size()
                  + S.d("nUr+vjb/oOQM/jvoifQ4pA==", 526942390)
            );
         }
      } catch (Exception var15) {
         var6 = S.d("LyhM2PyknAw+fk6zvynfkr0E58Nqg8aMmLCT8+nd9rarh+mfVvcE6M6Uwccte1CZonI4da0FVRLLfx8ih12J7KmdLrWlffFX9zoYuxx8aZ4L57s1pGaAf/fk", -1806434002);
         Recovered_2s.log(
            S.d("MSpBzu5nCGiKpUrlIbP9bofGM1xgbioBW0QcUwmJM+4B9bZASi5qBmAyZ4Tk0PjGgYv8EwwoPQcL8+ewG69yKMCg6DmLk/MPaSc=", -1774098930)
               + var1.size()
               + S.d("IemrF0p7Dbo1+uR0kfhbrKhiAtM=", -545610130)
               + var15
         );
      }

      if (var6 != null) {
         Recovered_2s.print(S.d("tAQFzYmOD0GVkpPX0NUkNok5PMjJ+MSlbH//ZakLGBw0clRi1uaX1X3OH9oLzmEdiV1oJg==", -943805230) + var6);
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
         for (Recovered_1t.Pending var11 : (List)var2.get(var20)) {
            Map var12;
            if (var6 != null) {
               var12 = new ConcurrentHashMap();
               var12.put(S.d("mCExjPy1nEkDGw==", 1656212705), true);
            } else {
               JsonObject var13 = new JsonObject();
               JsonArray var14 = (JsonArray)var18.get(var20);
               var13.add(S.d("UNYFhyVmRSg=", 1867720690), var14 != null ? var14 : new JsonArray());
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

      String var1 = var0.replace(S.d("kV4=", 230387029), "").toLowerCase(Locale.ROOT);
      return var1.matches(S.d("EToBJkmFzdglhyfpxnfuBafmGgSaXBpv", -2024070229)) ? var1 : null;
   }

   public static Map<String, Object> parseUrchin(JsonObject var0, String var1, String var2, Recovered_41 var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      try {
         JsonArray var5 = Recovered_2k.jsonArray(var0, S.d("tdSJ3U9TBvw=", -2033684056));
         if (var5 == null || var5.size() == 0) {
            return var4;
         }

         Map var6 = var3.getPlayerData(var1);
         if (var6 == null) {
            return var4;
         }

         Object var7 = var6.get(S.d("8Aad0eKR8OCQLL0hpAw7tcDzm0Y0wfO/bVw=", -1716501222));
         if (var7 == null) {
            var7 = var6.get(S.d("N2UWgNzYNttyqE3TqCQnmZjXGDJh3lGYraFCW51e", 985696313));
         }

         if (var7 == null) {
            var7 = var2;
         }

         String var8 = var7.toString();
         StringBuilder var9 = new StringBuilder();

         for (int var10 = 0; var10 < var5.size(); var10++) {
            JsonObject var11 = var5.get(var10).getAsJsonObject();
            String var12 = Recovered_2k.jsonGet(var11, S.d("cUFRyFcm3QmrcT/jlbvwIw==", -1324888584), null);
            String var13 = Recovered_2k.jsonGet(var11, S.d("k50KIPttIN2vXs+0", -1802721724), S.d("I579+lTNVQ78qnCfhh6//6mn", 731767414));
            if (var12 != null) {
               String var14 = TAG_SHORT.get(var12);
               if (var14 != null) {
                  var4.put(S.d("7WbR/vvSoeNlbB3AyeCsD5eY", -281156388), var14);
               }

               String var15 = var13.replace(S.d("c9w=", 1441506641), S.d("68rHWQKH", 1396047253)).replace(S.d("YTI=", -1970422117), S.d("uhk=", 1250756387));
               String var16 = Recovered_13.parseTooltip(var15);
               String var17 = Recovered_13.capitalizeWords(var12);
               String var18 = TAG_COLOR.getOrDefault(var12, S.d("OkSBMg==", -1433322547));
               String var19 = Recovered_3w.color(var18 + var17);
               Recovered_2s.print(
                  S.d("nsuFKKLlZPdHA7ZFsfHrvjRMovaAoLxEVFAMrKukKghYO1Hq9PbrcOeRIQI7Ule4vFgXDsQoPv8fbw==", -503971983)
                     + var19
                     + S.d("FCbtJw+Dn2c=", 1234713615)
                     + var8
                     + S.d("VQ3eLivik7E=", -796098552)
                     + var16
                     + S.d("PQUVS9NK", -1260676629)
               );
               if (var9.length() > 0) {
                  var9.append('\n');
               }

               var9.append(var19)
                  .append(Recovered_3w.color(S.d("jyb9u8qnbyP4uYqs", 248216247)))
                  .append(var13.replace(S.d("EPY=", -1726592061), S.d("m0U=", -527736875)))
                  .append(Recovered_3w.color(S.d("t/I5EV8HD98y3A==", -690973003)))
                  .append(addedBy(var11))
                  .append(addedWhen(var11));
            }
         }

         if (var4.containsKey(S.d("Zp7j2rZc9aE4ScRG3JGJiJ+L", -1291164509)) && var9.length() > 0) {
            var4.put(Recovered_3h.key(S.d("4f5ws6K9AkYRkxajolcjSCLt", 2022767584)), var9.toString());
         }
      } catch (Exception var20) {
         Recovered_2s.print(S.d("EFSKamJlTBpaouJK5r/qF3r4yT2nVQ+ONNHMSaTks62k6G6D4NIgFY5ze0A=", -952297586) + var20);
         Recovered_2s.print(
            S.d(
               "AiNsdMJpDADsJQDY9BM7+kuiKOmMrh8v21RjoLSYAUvJhrCYYDO8InNq26+otuGyoz8qJXg8RUEzzqQpjrzWj6KGirbnAxul3XedMp8TXNsUPC1SWGa8dncBP6u/Z/pw4Gh/178zaicZ8EDlBSTBS+viJA0d+oLoDoEYqjO+WhSGyVO1OPuBXdkB+ioLw6vSKbA=",
               -17953246
            )
         );
         Recovered_2s.log(String.valueOf(var0));
      }

      return var4;
   }

   public static void handleUrchinMonthly(String var0, String var1, String var2, int var3, Recovered_41 var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "m4x+ua4BfAPcVRTdWLYHVMdjF8d98cxi6nJ+iY3a8K/WzNu9hy9b5m1X6VmISgdQ9aBX04rWRB5Y1dNj0iYIT6AavJzuWTcK8qw2SVHZfbBFu83M/54j710Suap+BP6fok2zkSeNLWDM9ZLcGEum3A==",
                        -1106186326
                     )
                     + var2
                     + S.d("sxOuD4QkDjonkw==", -1326598772)
                     + var0;
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinMonthly(var7.json, var2);
                  } else {
                     Recovered_2s.print(
                        S.d("kF4Pa9EYxJiIzPqPtCBpBUGQDkRQz+ji0sAFeuokD/TJlCuBeClTytAwP0hBSfHelCQhaSAVec7XRWdCz4ipyN9CpJtlEp4phYtil7h2P3KSEA==", 1260063912)
                           + var7.code
                           + S.d("iqxWAMUQrtk1lyNVbAFo1BH24PEEYGa0A3uLLot7+qAzzQzpZF2XEplM3rRCXkAOOim6MekcNl089yTJucys8jQSfq/6hjrnRwM=", -2019445998)
                     );
                     Recovered_2s.log(
                        S.d("lDTOfcjyBdai/H+OgvIxl2Vu2c/5iA==", -1779925743)
                           + var7.code
                           + S.d("vpANpMXC+6eLo1u2fdjhbmMgqoi0EUkv9943alzqRMasMh9VXLJsuVTghFWiqpcojlz12hzUZ2HvmW00Uomf1A==", -1280451726)
                           + var1
                     );
                     var5.put(S.d("qWLRFmNKr6s8zw==", -307878772), true);
                  }
               } catch (Exception var8) {
                  Recovered_2s.print(
                     S.d(
                        "MVhowZQGERwBdN4WbCLJR0Z++GEEKSXG43DQ9V4USFET/WpCpNfwVl85+M8sgVFYQJkPHu7BuJ4Y+u2DORUS8Stwg74NhyujKON1qBR62+6oN0e9BCWUYiNvWcq7UxUdXGpVZIo9Ny/hABFLPI4e8UBb6hdkJHCXhmOCYwECwfMO4+Xjunaviz3wEzYXNuiF7pM1KJLU6vxZj23nlAU=",
                        1867238808
                     )
                  );
                  Recovered_2s.log(
                     S.d(
                           "yRrAxj328Xn4BSNX2vvDZif7D0UZurXjxQBzhv4kvBFFYpbPAr62xBzHfz+lQIUVMwGlhUrs2mMRWoPcIunOFKwyKTxIGosJKM0EViJQtKzfPwRljTJuFidO",
                           -1618899697
                        )
                        + var1
                        + S.d("eQlthg==", 498134466)
                        + var8
                  );
                  var5.put(S.d("eLrb2fQ5WlSqCA==", -1792333204), true);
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
         JsonObject var3 = Recovered_2k.jsonObject(var0, S.d("Q1MGQ8wrKUHjfg==", -1296967326));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2k.jsonObject(var3, S.d("4+AshpSiKfR57w==", -1823166778));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2k.jsonObject(var4, S.d("2JMcaGar/3jJPSfwI44=", 478510510));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("hHABRcHieUGQ6wRzuQbMj2YjLLwCTsb+52O+V/Zh5vsYASdAm9cEsw==", 1378982332), -1L);
         long var7 = var6 < 0 ? -1L : var6;
         int var9 = deltaInt(var5, S.d("mfJU3gFk/wc9BLOWkGzJycDytDWAl85Y", -1060564503), var7);
         int var10 = deltaInt(var5, S.d("qwCFN2YBQit3S08zlt7KgOxUnxVwnBHqzPvSNw==", -665698736), var7);
         int var11 = deltaInt(var5, S.d("pA+ipoU3MFHEZqJ9INQ6XlJa+a0Vfm7ahu7SkmFek1PYZwRoRkQ=", 783542806), var7 < 0L ? -1L : var7 * 15L);
         int var12 = deltaInt(var5, S.d("U6TxPfHBbrQ2XSCXYlE02X8F5RaA31TbORNMBcWDSH7GhMmQLQHxMw==", 1280356226), var7);
         if (var9 < 0 || var10 < 0 || var11 < 0 || var12 < 0) {
            Recovered_2s.log(
               S.d("y+qi1yR7KcrOOUtrOP1fqhUCzfrKYAz4wdOwh9Rzg9QeJSbFjPk=", -1254792447)
                  + var1
                  + S.d("UENfqoHHim4m/K60qu5nGjLchmvQ5haS6r1JWvkQ9ebvLR0LOoJUULm8uoEMCzbHxJzfhUg/MWd2leyQsNa0mtvYjEAwiOxZzG0pLQ5qhGpBNRLa", -942108835)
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
            S.d("UAq4C32ZRatOiWPwv34=", 1254071618),
            Recovered_3w.getFkdrColor(var22) + Recovered_3w.color(S.d("Ocykow==", 35212046)) + S.d("aNc=", -855074394) + Recovered_3w.getWlrColor(var17)
         );
      } catch (Exception var23) {
         Recovered_2s.print(S.d("FiPFRqh9kDdn4SO2bOVyHKKftplZOPKKZImTJ5KHjY/3QgZNyM5Eu33qbKx6KzpK6Z42MP6nyt4a+A==", 827677068) + var23);
         Recovered_2s.print(
            S.d(
               "bU4mMjPTKrrO9qfxF/x7PWVJEeiH5lbWrj6L4BrqhbFOdCV0A0y/1FE8RmUmUzGuxmUqiPXiutHdewifZW3+LrqpNHXOHPPMzzisAJQbmmpnBB5KuX1dVBuSzaWTcU/8ufrWuRQrT8/lHyAHNvhSGsnfFJGJx02Soq2XfCD2y/4y+CQQKwRWbJNLCx7KUO5Hs5I=",
               -611916099
            )
         );
         Recovered_2s.log(
            S.d("pTRPs685LHgNNwXw1OH2hYdag91XumcNbnkIW3jTLAOsjfA24RNY+zAu3wi4n098AwZiZI1qZtV0Lw==", 919700730) + var1 + S.d("fWwiMQ==", -295155566) + var0
         );
      }

      return var2;
   }

   private static String addedBy(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("DjJEys9u29YjRbTSURsSlylbNSNX0aQCKsg=", -923523258));
      if (var1 != null && !var1.isJsonNull() && var1.getAsBoolean()) {
         return Recovered_3w.color(S.d("eMWUln8UZaGEq3B1QXuesAsn7LHxeMI89WBiIZCn", 1949679319));
      }

      JsonElement var2 = var0.get(S.d("Qs4+P75NBqp3kwr11He8V4+ozkAXbLpqXCde75aladiD3Q==", -1041318784));
      return var2 != null && !var2.isJsonNull() && !var2.getAsString().isEmpty()
         ? Recovered_3w.color(S.d("VILeuo2n6aPFCKZlAGg=", -186723840)) + var2.getAsString()
         : Recovered_3w.color(S.d("hBaFffHn13hA0o6iv3TrwCdaeDEo/uCCk2qe2LjAtO8=", 572775187));
   }

   private static String addedWhen(JsonObject var0) {
      JsonElement var1 = var0.get(S.d("a4LIXTyTqVcX/vwaSxdZZA==", -1425029228));
      if (var1 != null && !var1.isJsonNull()) {
         try {
            long var2 = var1.getAsLong();
            String var4 = Recovered_3k.calculateRelativeTimestamp(var2, System.currentTimeMillis());
            String var5 = new SimpleDateFormat(S.d("CgeaYmk0HERXDjXEh4qmcI+SqBx5OMVAIyJlpXF/BZE=", -1394395296)).format(new Date(var2));
            return Recovered_3w.color(S.d("wpN7gM85JaZ+oOmNFiCfNw==", 538476837))
               + var5
               + Recovered_3w.color(S.d("xmXIflv8PUY=", 1414725313))
               + var4
               + Recovered_3w.color(S.d("7xOaQlBWPHpKwKYnPV4=", 757393638));
         } catch (Exception var6) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static void handleUrchinDaily(String var0, String var1, String var2, int var3, Recovered_41 var4) {
      if (var0 != null && !var0.isEmpty()) {
         Recovered_2s.async(
            () -> {
               Map var5 = new ConcurrentHashMap();

               try {
                  String var6 = S.d(
                        "Bi/mN2TxlRCFDnoO8x8q8DzaAZ2gyIwN6hoKtv0+UnW6dtm/OkOyTjExfjgIBGs5VFmi00tiLrClkh27ttag+zReyUYQU/8UReMob4hzXsOzzRvBbI2G2Us48FyO6e5cjFfTyN0/F/7PgDrG",
                        1596660620
                     )
                     + var2
                     + S.d("AJ/pDwUC/biPUA==", 1839913127)
                     + var0;
                  Recovered_5.HttpResult var7 = Recovered_5.get(var6, 10000);
                  if (var7.code == 200) {
                     var5 = parseUrchinDaily(var7.json, var2);
                  } else {
                     Recovered_2s.print(
                        S.d("K9iTyEbstCJoX1XUKgYFS22YYl72Fpkf/MNVZOqzJgUBCycVcVOPTxJ8GRR9acsz88uWxjM1PJYpf/XBbFZhG/qu8iCDlhruVaCULQeQUoO9Uw==", 1712800581)
                           + var7.code
                           + S.d("Z9T0A+Z+LH8a26uXw62A4WUIJuhRdmTTzPa8CuZiY5J7FKkb+bCrGB2jtAQFtKcytwdbReAVbsn9oOzzmJEyJAusd4PPHQ==", 1398103883)
                     );
                     Recovered_2s.log(
                        S.d("hqlApswnnem4dNS6fywjwXAw1dkYYA==", 1289037163)
                           + var7.code
                           + S.d("wXIMTLFuPxteKKgU5pF9EXYF4mCv/L+OpX/vPKaXLJiynnfKt9fqKb1OgNRDnshXpVEyKPB9JK8YkYn4", 716139600)
                           + var1
                     );
                     var5.put(S.d("/1wvWry25tO2lg==", -1211081907), true);
                  }
               } catch (Exception var8) {
                  Recovered_2s.print(
                     S.d(
                        "fmjT5VFuOIFbGbr7Cffm9ejzd6VEt1Brg3qq75EdNLoQgv/gn5zB1OLroiV/1E1Cy0TIm14THSv8lbHKpitu7mBpURffPZQLf7axbbc/AWh7MWEtTE9Ea9pQ9OzVU8AG1LdBDvQeuP8HdQ2QCkg1tkIilkDxA4BboYqOHqcSoIhjjqKxhOCCc+vKQS6jM1cOv+p8+T3hPKGz2w==",
                        -1911669000
                     )
                  );
                  Recovered_2s.log(
                     S.d("VpZrIsw6EF9HB0mlHrC6BbPeURiKSmGUSOhFHY2onyksg/67fxRT3KnmNqjoJJo1Du6G+V3JELFxbv+YaMHPh2FC81NXuLHzcYUy04tzFcijgiG0oJU=", 1347993614)
                        + var1
                        + S.d("rfR2KA==", -1940420238)
                        + var8
                  );
                  var5.put(S.d("NiD9KyGuulHK4A==", -1322184456), true);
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
         JsonObject var3 = Recovered_2k.jsonObject(var0, S.d("Eu2gWtyNzA37KQ==", -213165050));
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = Recovered_2k.jsonObject(var3, S.d("X32B1Yg2FIslHA==", -1780528964));
         if (var4 == null) {
            return var2;
         }

         JsonObject var5 = Recovered_2k.jsonObject(var4, S.d("lflZSpgwKYKlbzTFo4I=", 1945394914));
         if (var5 == null) {
            return var2;
         }

         int var6 = deltaInt(var5, S.d("vsPCYf198FehKbRB3MeG3qcRQJik9kNZiZUy/0l8cEJQKnkU+IAdbA==", 406256671), -1L);
         int var7 = deltaInt(var5, S.d("HFfW8CxT50SrJ/38G0HRt0O13El5uS2V85v+48kp9pQp43qjgwsAjg==", -927864341), var6);
         int var8 = deltaInt(var5, S.d("+zCgLdJuVsB8kKCRU/vMpDatrKeQnNjTpr4dUi6U3Rwq1KnVcvoF23eRJKtAMacLLJ+BbA==", -634193824), var7);
         if (var8 < 0) {
            Recovered_2s.log(
               S.d("uXxgNCpkwTDRhYDDQz3jCuzUHoS9ERzI3dBkesGzJKjsiQ==", -1963214572)
                  + var1
                  + S.d(
                     "4H+FRpEi3wIxcDPgGjxlFbEkYVoGekk9M1i7kR5KcgNdyhbRszv51jS5Wc7sLQiOQxlLblmATRdh1Bdn7utG8JEZYvj90XNYE+Qmgx04MhsIhmcxLpTnUvXOZnRQriNqzy3SyaVKXa0t93nsWpc=",
                     -1853212000
                  )
            );
         } else if (var8 >= 3) {
            Recovered_3h.put(
               var2,
               S.d("geUBbxeKGpztLmyW88wOhXgJ", 951374907),
               S.d("hLFDKD+NjIs=", 4226815),
               S.d("GdcmxVwj0HTJnoavl2hKvO1Y/+s9NmMsOqbZLKNV", -396427609),
               var8
                  + S.d("7MNiSJ7aTC5osDfooyoOo4nalSTZBB5IHzsIoqg4QPUJRPd+LBKO89G6eSad2GBK6i8psYIZ", -708746282)
                  + 3
                  + S.d("tJrGAB1km27odBsBuEpcOrXq", 1187685047)
            );
         }
      } catch (Exception var9) {
         Recovered_2s.print(S.d("ioK4qfB8eQPixN3PpO3ffypnaSxL7zicagBBtnP9qvVqNZqZYZ9AjJ7OF12pX8IQBes79IsM", -1108472578) + var9);
         Recovered_2s.print(
            S.d(
               "SfCat7sEdKAXAMev91CH8V/eF4VQglP/IOrtYJa9gTy1hJAplSJ10ZGz2AHYIFgx28Y2eY50ISF+7AZkrq5gS41KGpAlN3Mr+6S8itaFTLfdzbhy4rH5YJt0uvhTERJ0jQBqkLOn+IOSkK6en+hTFyGYUQCyr1WIcmsIfow0cVqy5+u1coMaFMrVDIXy6K2b9Oc=",
               1443819785
            )
         );
         Recovered_2s.log(
            S.d("jfxHEiosWOhC7USawaR8VzB1hKl8Tb9O/DKX8v+y47hJ+L9TLjp5zH+DeZXSsKcntIGVNf3W", -360591769) + var1 + S.d("WWNL6Q==", -326992676) + var0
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
            JsonElement var5 = var4.getAsJsonObject().get(S.d("09FCEk2B", -1269683568));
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
      TAG_SHORT.put(S.d("y9qQYimRPtVIKe7I", 9774679), Recovered_3w.color(S.d("CsJXabys", 263408012)));
      TAG_SHORT.put(S.d("lwko1HdNvLC/272Jm4L+aqta96a7Nnax41onJ12i", -1361275330), Recovered_3w.color(S.d("0Rnz8nwpDzU=", -651374019)));
      TAG_SHORT.put(S.d("XZWARb2eyNpviDFCzhH/KgFaEZfgceV+", 1094410195), Recovered_3w.color(S.d("2ClZVW0z1+s=", 1569493894)));
      TAG_SHORT.put(S.d("Om2ZmaHDE/u5i4f+b9Dhl5dxc97qsZ5r1UX7Xym6+565lg==", 1477911526), Recovered_3w.color(S.d("7Iudy0pq", 296150479)));
      TAG_SHORT.put(S.d("WjNVqtTysySrqZTipyNErnPKjbuaKCscxpcpaW8v", 2076993129), Recovered_3w.color(S.d("UE25sIpErv0=", 131650411)));
      TAG_SHORT.put(S.d("NydE8xZa0+XhuawYLN9D+/QvSqTzJJIEfG/bXg==", -1922058562), Recovered_3w.color(S.d("WGnbrnsI05k=", -1171587262)));
      TAG_SHORT.put(S.d("CK/KKgWK1lfPq2rkRwQ=", -1118434377), Recovered_3w.color(S.d("9r6WQtOvPg8=", -693044566)));
      TAG_SHORT.put(S.d("n0hbRwYqbMQ4Dv6X5FA=", 1152836563), Recovered_3w.color(S.d("2AHSe0z2QT8=", -1477839176)));
      TAG_SHORT.put(S.d("VVIxjpyo7nY=", -1981189061), Recovered_3w.color(S.d("GCAg2WiCfpc=", 388139655)));
      TAG_COLOR.put(S.d("W5012Kv1swvtu6pd", -1892739712), S.d("COs19Q==", -1493567669));
      TAG_COLOR.put(S.d("L7Myp2VMc1fvcJyP6YtX1xY/QSYqC3228p1C/URP", -1288357062), S.d("7Mdb7w==", 1161802798));
      TAG_COLOR.put(S.d("UUen4vl6qVbFtd9jaBlmHbVA1ZuEhoQz", 1772891117), S.d("UW+c+g==", -206278847));
      TAG_COLOR.put(S.d("odwc+eWN0p7dlVfQ/zjQLb23JaAUO/JCsyWeEc1sSxDKPQ==", -213683998), S.d("uxiMvQ==", 579397131));
      TAG_COLOR.put(S.d("E9zF/Aq6HTAfka4jI0/+lrnGQHPHcQppj/FlDR9f", 1039016408), S.d("IPfO/g==", -1694085250));
      TAG_COLOR.put(S.d("DNRa+V9DgNbhQsqTufUQeNjFStMTc+WYPsa+9g==", 513201842), S.d("WMFQ4Q==", -1261348264));
      TAG_COLOR.put(S.d("b9dz5SifEAlFSRsX0zA=", -1971668585), S.d("aAt1lQ==", 2067811897));
      TAG_COLOR.put(S.d("Zu9zFC/BrAhl+yghV6o=", 783613465), S.d("BTCHbw==", 1371896567));
      TAG_COLOR.put(S.d("Rdh+DFR2H5M=", 1744205405), S.d("c6/DnQ==", -1113841422));
   }

   private static final class Pending {
      final String key;
      final String id;
      final String uuid;
      final String ign;
      final int epoch;
      final Recovered_41 mgr;

      Pending(String var1, String var2, String var3, String var4, int var5, Recovered_41 var6) {
         this.key = var1;
         this.id = var2;
         this.uuid = var3;
         this.ign = var4;
         this.epoch = var5;
         this.mgr = var6;
      }
   }
}
