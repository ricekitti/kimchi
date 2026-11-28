package com.snowy.chat;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.gui.ModuleHud;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;

public final class ChatSettings {
   public static final String CAT = S.d("YpX5/TxWGw4X7SLYENBduMUX", 607586490);
   public static final String OFF = S.d("mQtpgQ0f", -1368710651);
   public static final String FRIENDS = S.d("yMz0aKGo5o1HEFvO+5P1/t79RXm4pu3mmKNAgoHfkeADml24", -1975274867);
   public static final String EVERYTHING = S.d("U3XMo+MgPFnWYkMBdMsXa6UVbJo=", -1200984114);
   private static ChatSettings instance;
   private final Property popups;

   public ChatSettings(Configuration var1) {
      instance = this;
      this.popups = var1.get(
         S.d("Vtq0RTD2jz892fCihe1ULhtr", 1629561294),
         S.d("abjI0e4JvgW0PiZFd8Y=", -414687530),
         S.d("0r0IbQLy/50z9/gzmGyS0uJwXDDAUjdG9owCStJsK2DuOQoU", -845102676),
         S.d(
            "8FHuhF5oIJynSmE2s/szLgtfmHPuCb2b3ypsg6Pf3VLmL2CWEhYXZ+ujFkBFNCD0gAZvnjvEBjPMyN/YRtw2SBVjTx9CPnoK9EadzZ2U2537CUuXsRMLUd1oqmEGkXAOcF2985B7IbC2yqgzrry4E1T6vwqaYIB8JeLYX4P3prSuZafCXQTrQksmfQqvg1LROF/JwDylvGisrBI7PFTWXxmsndbVXajsd/6V1PT5zYx8U6gYi+MsN4Jn05GyQE61z/zUdBjxTEcylw6pwgE3vk02PtlLvL+eKHGejyarFfWPkQ==",
            1455754978
         ),
         new String[]{
            S.d("6NXKtAdQ", 1474332674), S.d("25zZDfRS7EdLlwlmXTMlBWmORFV+WlyRHTmh0/+Zdr7gb0RQ", 1109099076), S.d("RJaII3rn/7UI5wgkun6jzq0qiIs=", 1626797020)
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
      return var0 != null && !S.d("IqZIHOU4", -1509072754).equals(var0.popups.getString());
   }

   static void popUp(final ChatClient var0, final ChatClient.Message var1) {
      ChatSettings var2 = instance;
      if (var2 != null
         && !S.d("5PIiqLgY", -122253291).equals(var2.popups.getString())
         && (!S.d("3vZHQUtDitkmGUXq", -316188354).equals(var1.conv) || S.d("srkIuLb34lKjqGTXUtuyPkQCgYc=", 665996745).equals(var2.popups.getString()))) {
         final Minecraft var3 = Minecraft.func_71410_x();
         var3.func_152344_a(
            new Runnable() {
               @Override
               public void run() {
                  if (var3.field_71439_g != null) {
                     String var1x = S.d("l/4381uDIZezJJOv", -1965908801).equals(var1.conv)
                        ? S.d("ey+G7ucvw5jCoAnh", -1207860838)
                        : (var1.conv.startsWith(S.d("99DiD6Qo", 2096488126)) ? S.d("Si6xoNJp1eKz2L1zixU=", 1048015083) : var0.title(var1.conv));
                     Snowy var2x = Snowy.instance;
                     ModuleHud var3x = var2x != null ? var2x.getModuleHud() : null;
                     Conditions.message(
                        S.d("hslaSEzg7tg=", 586185416),
                        S.d("G58jsg==", -1762224628) + var1x + S.d("ghSHr8xM", 84312283) + var1.from + S.d("Mszpkn5c3WlUi+/p", 2125159532) + var1.text
                     );
                     if (var3x != null && var3x.noticesEnabledProp().getBoolean()) {
                        String var4 = var1.text.length() > 60 ? var1.text.substring(0, 57) + S.d("Rb031JHG", -1042323966) : var1.text;
                        var3x.pushCard(S.d("TNxY80O9QHTiJkOMN8w=", 1056062965) + var1x, var1.from + S.d("RgKvqQ==", -2047146969) + var4, true);
                     }
                  }
               }
            }
         );
      }
   }
}
