package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.chat.ChatClient;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ChatCommands {
   public static final String PREFIX = S.d("CXc=", 1767837350);
   private static final Map<String, k> PREFIXED = new HashMap<>();
   private static final Map<String, k> SLASH = new HashMap<>();

   private ChatCommands() {
   }

   public static synchronized void register(List<k> var0, List<k> var1) {
      put(PREFIXED, var0);
      put(SLASH, var1);
   }

   private static void put(Map<String, k> var0, List<k> var1) {
      if (var1 != null) {
         for (k var3 : var1) {
            var0.put(var3.c().toLowerCase(Locale.ROOT), var3);
            List var4 = var3.b();
            if (var4 != null) {
               for (String var6 : var4) {
                  var0.put(var6.toLowerCase(Locale.ROOT), var3);
               }
            }
         }
      }
   }

   public static synchronized boolean onChatSent(String var0) {
      if (var0 == null) {
         return false;
      }

      if (var0.startsWith(S.d("P4c=", 1029105407))) {
         return ChatClient.get().handleChatInput(var0);
      }

      Map var1;
      if (var0.startsWith(S.d("xc8=", 1043505944))) {
         var1 = PREFIXED;
      } else {
         if (!var0.startsWith(S.d("FJE=", 12716795))) {
            return false;
         }

         var1 = SLASH;
      }

      String[] var2 = var0.substring(1).trim().split(S.d("zQE=", -735107912));
      if (var2.length != 0 && !var2[0].isEmpty()) {
         k var3 = (k)var1.get(var2[0].toLowerCase(Locale.ROOT));
         if (var3 == null) {
            return false;
         }

         ave var4 = ave.A();
         String[] var5 = Arrays.copyOfRange(var2, 1, var2.length);

         try {
            var3.a(var4.h, var5);
         } catch (bz var8) {
            fa var7 = new fa(var8.getMessage());
            var7.b().a(a.m);
            var4.h.a(var7);
         } catch (Throwable var9) {
            Conditions.message(S.d("SZbuXC6la3RHw1Nd", 512765676), S.d("7nTXY4Gs1E/ImwGL4nQS5byEYuPNuIz2wRsPTV1evMdsC5IsQrWMYg==", -335654426) + var9);
         }

         return true;
      } else {
         return false;
      }
   }
}
