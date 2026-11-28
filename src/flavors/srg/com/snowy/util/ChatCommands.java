package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.chat.ChatClient;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

public final class ChatCommands {
   public static final String PREFIX = S.d("sUg=", 754970160);
   private static final Map<String, ICommand> PREFIXED = new HashMap<>();
   private static final Map<String, ICommand> SLASH = new HashMap<>();

   private ChatCommands() {
   }

   public static synchronized void register(List<ICommand> var0, List<ICommand> var1) {
      put(PREFIXED, var0);
      put(SLASH, var1);
   }

   private static void put(Map<String, ICommand> var0, List<ICommand> var1) {
      if (var1 != null) {
         for (ICommand var3 : var1) {
            var0.put(var3.func_71517_b().toLowerCase(Locale.ROOT), var3);
            List var4 = var3.func_71514_a();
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

      if (var0.startsWith(S.d("BME=", 1293197324))) {
         return ChatClient.get().handleChatInput(var0);
      }

      Map var1;
      if (var0.startsWith(S.d("Slo=", -439529417))) {
         var1 = PREFIXED;
      } else {
         if (!var0.startsWith(S.d("Sec=", 1678028411))) {
            return false;
         }

         var1 = SLASH;
      }

      String[] var2 = var0.substring(1).trim().split(S.d("I5I=", 786206314));
      if (var2.length != 0 && !var2[0].isEmpty()) {
         ICommand var3 = (ICommand)var1.get(var2[0].toLowerCase(Locale.ROOT));
         if (var3 == null) {
            return false;
         }

         Minecraft var4 = Minecraft.func_71410_x();
         String[] var5 = Arrays.copyOfRange(var2, 1, var2.length);

         try {
            var3.func_71515_b(var4.field_71439_g, var5);
         } catch (CommandException var8) {
            ChatComponentText var7 = new ChatComponentText(var8.getMessage());
            var7.func_150256_b().func_150238_a(EnumChatFormatting.RED);
            var4.field_71439_g.func_145747_a(var7);
         } catch (Throwable var9) {
            Conditions.message(S.d("N/NPdxRVa9eFgKH8", -1425108299), S.d("oKlJqeJY82O3i/MLU18o4fu34jK3H+tB14KJem00mm1wA+6XcH1TnQ==", -100456188) + var9);
         }

         return true;
      } else {
         return false;
      }
   }
}
