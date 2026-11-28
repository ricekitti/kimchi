package com.snowy.chat;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.gui.ModuleHud;
import com.snowy.util.Conditions;

public final class ChatSettings {
   public static final String CAT = S.d("i6TRqQz4Nk9yufKKlY5OqrIM", 1601785872);
   public static final String OFF = S.d("txzJwwPZ", -159399617);
   public static final String FRIENDS = S.d("gqgUl1xPyldCzUuROqW6X/HDn1PJL9Fma0y7veHkTNrh7yIc", -1739922485);
   public static final String EVERYTHING = S.d("oZuSvFlfaqUt0fvo4A8dN2YClyk=", -824261882);
   private static ChatSettings instance;
   private final Property popups;

   public ChatSettings(Configuration var1) {
      instance = this;
      this.popups = var1.get(
         S.d("k5UWRGR3N4pwl4DywgATLYFU", -1613829141),
         S.d("VeU8DGxMBbecfqTP6FI=", 1618634832),
         S.d("Osxzw9/prIhDrM2thn6CW7RRPp/UGx9L5f8cQh1YO2lvFGDY", -943062105),
         S.d(
            "GPzPVuqJmlll2/G/7CDP18FMP0XIH4s//Yf2S1+Yd0emSlM0ngrQZnDjyLklMvlZBbavl+1IesPFEqxNfBACQ1lBQw+CSZQCIl8PdIPuD021Ll7vkAaBO4hll1KHlLk/lx95uiyvRjwT8dqOehwx6S8Hh2Kbu0W3Ip4YWsmp+oqW2COjS0WgVfgeAQIybq3PE2Skw1Ag6xose8zhg2YEpVskVC4YWWezJe1C3aPEvyiwuZO08UD8lIKLUaaeVm6vtNEVAmldce9noS5TqOGfzqGUyu8uv+575Ac6moXQEnjtLQ==",
            -1738698427
         ),
         new String[]{
            S.d("IgPz3YAp", -620537608), S.d("84r0VQspYK2HK8Pc+jzAy8snxQo9Mh0PO+Q2wf/gzE+u1BL5", 1576299241), S.d("agVOlZTImo0x6l51VhvOhj0eYZk=", -370150414)
         }
      );
   }

   public static ChatSettings get() {
      return instance;
   }

   public Property popupsProp() {
      return this.popups;
   }

   static boolean popupsWanted() {
      ChatSettings var0 = instance;
      return var0 != null && !S.d("TTNmxFlq", 2067044463).equals(var0.popups.getString());
   }

   static void popUp(final ChatClient var0, final ChatClient.Message var1) {
      ChatSettings var2 = instance;
      if (var2 != null
         && !S.d("rK23DrA4", 11725037).equals(var2.popups.getString())
         && (!S.d("ecIPQ2u7Fig2mdCA", 1514221145).equals(var1.conv) || S.d("4PQJVRwdaG++2T7N37noDzLKX5M=", -487167465).equals(var2.popups.getString()))) {
         final ave var3 = ave.A();
         var3.a(
            new Runnable() {
               @Override
               public void run() {
                  if (var3.h != null) {
                     String var1x = S.d("OD8Yw8UoQFlXWjuy", 445755622).equals(var1.conv)
                        ? S.d("yYJi6llWwueiG6Sw", 116658292)
                        : (var1.conv.startsWith(S.d("VSP/6pjV", -817576884)) ? S.d("qk5oYF9xqz2hxH0uYfc=", -1367916509) : var0.title(var1.conv));
                     Snowy var2x = Snowy.instance;
                     ModuleHud var3x = var2x != null ? var2x.getModuleHud() : null;
                     Conditions.message(
                        S.d("AFNi56+9RUU=", 754480857),
                        S.d("tPSKXw==", -33931709) + var1x + S.d("eVPB/Rxp", 417456850) + var1.from + S.d("KjiDQE56pB64KWUh", 250742701) + var1.text
                     );
                     if (var3x != null && var3x.noticesEnabledProp().getBoolean()) {
                        String var4 = var1.text.length() > 60 ? var1.text.substring(0, 57) + S.d("aWhIa8OO", -2026931532) : var1.text;
                        var3x.pushCard(S.d("dRM5iT7TkcEfD5Y3j/Y=", 78908582) + var1x, var1.from + S.d("OZbKwg==", 1679852314) + var4, true);
                     }
                  }
               }
            }
         );
      }
   }
}
