package com.snowy.chat;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.gui.ModuleHud;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;

public final class ChatSettings {
   public static final String CAT = S.d("x/K5PABBGuv30OiyhcquOp5C", 703323722);
   public static final String OFF = S.d("Sl9khazH", -614010901);
   public static final String FRIENDS = S.d("2RXGB1jVAPabiEHVsK3Sk4n2U4gLIVnF3yu8WHUyIX9PDjlD", 1863609567);
   public static final String EVERYTHING = S.d("9XLIgkPHGYco8cipynxDB7D6e+I=", -1080053005);
   private static ChatSettings instance;
   private final Property popups;

   public ChatSettings(Configuration var1) {
      instance = this;
      this.popups = var1.get(
         S.d("OR/dMvsHC5YRwjs/Jtdp+1/E", 2083844906),
         S.d("riOwkUEHvUUbftmZFXY=", -579677660),
         S.d("us74iAfCOYYVonS7XNqi0iXi99P/UIZk2OC8Uv7OlUeb7cXV", -1696018733),
         S.d(
            "OsTdr+/zzTMb1RTRZdKmVaK0NzG8ZnB9neeLipXPJKdsuyOCd0RKxvnXq0c2/0yefP6mjOfq4l/ufrQy5CM5s3gJslymFT0BH1qO60C684y8InXh1/4u8U1Lc1jYY83e2durZV93ve/R16z3f7DKAVVqVQ/zqN8VTnKUDXSQuXIlkSuboXLxDu6JXbDBXQqtaFZfKdRsfw8DSXzdMns6nGvCl+dIVTn+lXm0ejEjcvTDz2/ZijzjM0Bn7w4Y5dY+vax8F4ll2eVcExwnf68xqlfuPio/GHxYZt+7UN/GYjPbEA==",
            -317812501
         ),
         new String[]{
            S.d("yglZd/RR", -402927884), S.d("zbya64B5P3EVzm1fn93HaTiy8G9tujjXOaRFmtebffpSOAkg", 1037529977), S.d("wfheWQUUF9cWG4TwPTQqqS2th5A=", 1911669937)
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
      return var0 != null && !S.d("Mv76Ij9x", -1955657680).equals(var0.popups.getString());
   }

   static void popUp(final ChatClient var0, final ChatClient.Message var1) {
      ChatSettings var2 = instance;
      if (var2 != null
         && !S.d("Ga9TqxWF", 598904829).equals(var2.popups.getString())
         && (!S.d("ByrXvVVhq/bazvPo", 1944219130).equals(var1.conv) || S.d("lCDpyxBoErfMTcGpuv4rlcJlzfw=", -1335642135).equals(var2.popups.getString()))) {
         final Minecraft var3 = Minecraft.getMinecraft();
         var3.addScheduledTask(
            new Runnable() {
               @Override
               public void run() {
                  if (var3.thePlayer != null) {
                     String var1x = S.d("u/Mfmx3qd9g980Y+", 1155799841).equals(var1.conv)
                        ? S.d("WKJL6FgPYOFMPiRD", -1343285039)
                        : (var1.conv.startsWith(S.d("E2TZ+9vb", -1549943939)) ? S.d("2B0B6sXy5PsGNpvw368=", 1287634478) : var0.title(var1.conv));
                     Snowy var2x = Snowy.instance;
                     ModuleHud var3x = var2x != null ? var2x.getModuleHud() : null;
                     Conditions.message(
                        S.d("UpFjEHKHowk=", -1887222327),
                        S.d("DvrNyQ==", -81545343) + var1x + S.d("SSoW8DOD", -185020154) + var1.from + S.d("uCNAApi2mNKRhL5A", 1720706120) + var1.text
                     );
                     if (var3x != null && var3x.noticesEnabledProp().getBoolean()) {
                        String var4 = var1.text.length() > 60 ? var1.text.substring(0, 57) + S.d("uh4MlhBN", 900499564) : var1.text;
                        var3x.pushCard(S.d("sHGRbS5mYcD4zv29hhs=", -2092192921) + var1x, var1.from + S.d("tg1/6w==", -2110748525) + var4, true);
                     }
                  }
               }
            }
         );
      }
   }
}
