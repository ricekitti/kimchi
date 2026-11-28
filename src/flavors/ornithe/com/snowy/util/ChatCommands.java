package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.chat.ChatClient;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_33664827;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_53421322;
import net.minecraft.unmapped.C_69136080;

public final class ChatCommands {
   public static final String PREFIX = S.d("GBQ=", 1364327984);
   private static final Map<String, C_53421322> PREFIXED = new HashMap<>();
   private static final Map<String, C_53421322> SLASH = new HashMap<>();

   private ChatCommands() {
   }

   public static synchronized void register(List<C_53421322> var0, List<C_53421322> var1) {
      put(PREFIXED, var0);
      put(SLASH, var1);
   }

   private static void put(Map<String, C_53421322> var0, List<C_53421322> var1) {
      if (var1 != null) {
         for (C_53421322 var3 : var1) {
            var0.put(var3.m_72533879().toLowerCase(Locale.ROOT), var3);
            List var4 = var3.m_19041456();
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

      if (var0.startsWith(S.d("7YA=", -1366570748))) {
         return ChatClient.get().handleChatInput(var0);
      }

      Map var1;
      if (var0.startsWith(S.d("VvM=", -1760278060))) {
         var1 = PREFIXED;
      } else {
         if (!var0.startsWith(S.d("7lY=", 985094627))) {
            return false;
         }

         var1 = SLASH;
      }

      String[] var2 = var0.substring(1).trim().split(S.d("l1c=", -309801065));
      if (var2.length != 0 && !var2[0].isEmpty()) {
         C_53421322 var3 = (C_53421322)var1.get(var2[0].toLowerCase(Locale.ROOT));
         if (var3 == null) {
            return false;
         }

         Minecraft var4 = Minecraft.m_20213497();
         String[] var5 = Arrays.copyOfRange(var2, 1, var2.length);

         try {
            var3.m_57379810(var4.f_28396371, var5);
         } catch (C_33664827 var8) {
            C_69136080 var7 = new C_69136080(var8.getMessage());
            var7.m_07293437().m_28212849(C_49122968.f_40250287);
            var4.f_28396371.m_28323918(var7);
         } catch (Throwable var9) {
            Conditions.message(S.d("QbMfP8RApXrmZw==", -1993506981), S.d("9SVvTvCKVR3ImuCZiDz8xlWGm3wNBl3SQOUc+dFLk/AaV0oROVn3Bw==", -510210695) + var9);
         }

         return true;
      } else {
         return false;
      }
   }
}
