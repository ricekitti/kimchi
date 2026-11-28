package com.snowy.chat;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.gui.ModuleHud;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;

public final class ChatSettings {
   public static final String CAT = S.d("RNhngGdVGRziCL2IWV5D/MBA", -442696763);
   public static final String OFF = S.d("4oragVX2", -1076292062);
   public static final String FRIENDS = S.d("JjYxb2Dr2mri1WFxRpdNmXCmdZgMdaodlKWTgM0OOGPR7s+k", -890686032);
   public static final String EVERYTHING = S.d("mbT72vL3hgQSVKhrzg3T6RzJalA=", -1273766833);
   private static ChatSettings instance;
   private final Property popups;

   public ChatSettings(Configuration var1) {
      instance = this;
      this.popups = var1.get(
         S.d("NqzQtoMCQXVP3XGyKxTxKc/s", -1970658979),
         S.d("4VwpBlXfhzqqap2ZDBo=", 1574751590),
         S.d("zi0VJ33z6bU7r1s22uve26dC/vXSzPxhk6qZLgcsporttV85", 1703931568),
         S.d(
            "O9j2KaTr45s3lxyvkzM1mpPbC7lMY2XcIlTwSt1NSid6grFeExqcC/dn50nuZlchHCww+GSWHQoEM/FElaeQtzWlyqSagga85OeWmdW6dF0FZjr3nlBkT4YIqspkG8tMfcS42M5a1zIv5Ofug9Yp7pgtrutEpXhhDXO7wYsMZ8IxNN8911NE/cUJKbPFPZxjrBI3HuH4vfS0eCHmYQFQb7QP0vFTsueFFd1DOvT0zJdPrHzAqCGf/Tz2g3ko+KPPwhuqc2upa0thNFAyRDW4A9/Q4J3amgWku41Fn/L3yBXhfg==",
            -1513052825
         ),
         new String[]{
            S.d("rfDVLaIF", -497961354), S.d("4HltAt4F0GZPXnSph9TicCdkxq3Bd1QKl81oUyaerz1nEPQV", 664310431), S.d("T5iycntCM3bxGyZHom8epGAPB2g=", -1287624348)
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
      return var0 != null && !S.d("IU22EOt1", 1602542281).equals(var0.popups.getString());
   }

   static void popUp(final ChatClient var0, final ChatClient.Message var1) {
      ChatSettings var2 = instance;
      if (var2 != null
         && !S.d("/93fcjYY", 730581338).equals(var2.popups.getString())
         && (!S.d("txIDQrJSqkS0M09r", -1710058166).equals(var1.conv) || S.d("5rAuQwmfG59JARMcOpzYKg4QpY8=", -199459126).equals(var2.popups.getString()))) {
         final Minecraft var3 = Minecraft.m_20213497();
         var3.m_78135006(
            new Runnable() {
               @Override
               public void run() {
                  if (var3.f_28396371 != null) {
                     String var1x = S.d("2ziVY/kp3aFmBrX7", 618890885).equals(var1.conv)
                        ? S.d("/74klozX8QRY6LOb", -1566103011)
                        : (var1.conv.startsWith(S.d("COEIvVXy", 1753301707)) ? S.d("oyT/1HaD0n1zzF1C0uk=", 1438381954) : var0.title(var1.conv));
                     Snowy var2x = Snowy.instance;
                     ModuleHud var3x = var2x != null ? var2x.getModuleHud() : null;
                     Conditions.message(
                        S.d("6+AagADyTBc=", 1572027448),
                        S.d("Um7pew==", 570733269) + var1x + S.d("DfPKI0/F", 470178412) + var1.from + S.d("1UmZt2r71Off8MLc", 689517442) + var1.text
                     );
                     if (var3x != null && var3x.noticesEnabledProp().getBoolean()) {
                        String var4 = var1.text.length() > 60 ? var1.text.substring(0, 57) + S.d("eJsEmTzW", 350936677) : var1.text;
                        var3x.pushCard(S.d("xEuk9yIn1na2E2utoi4=", 1147743214) + var1x, var1.from + S.d("F0wx3A==", -1995453124) + var4, true);
                     }
                  }
               }
            }
         );
      }
   }
}
