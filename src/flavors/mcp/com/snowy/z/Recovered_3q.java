package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public final class Recovered_3q {
   private Recovered_3q() {
   }

   public static JsonObject parseObject(String var0) {
      try {
         JsonElement var1 = new JsonParser().parse(var0);
         return var1 != null && var1.isJsonObject() ? var1.getAsJsonObject() : null;
      } catch (Exception var2) {
         return null;
      }
   }

   public static String jsonGet(JsonObject var0, String var1, String var2) {
      if (var0 != null && var0.has(var1)) {
         JsonElement var3 = var0.get(var1);
         if (var3 != null && !var3.isJsonNull()) {
            try {
               return var3.getAsString();
            } catch (Exception var5) {
               return var2;
            }
         } else {
            return var2;
         }
      } else {
         return var2;
      }
   }

   public static JsonObject jsonObject(JsonObject var0, String var1) {
      if (var0 != null && var0.has(var1)) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
      } else {
         return null;
      }
   }

   public static JsonArray jsonArray(JsonObject var0, String var1) {
      if (var0 != null && var0.has(var1)) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonArray() ? var2.getAsJsonArray() : null;
      } else {
         return null;
      }
   }
}
