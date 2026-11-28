package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class PacketRotation {
   private static final Logger LOGGER = LogManager.getLogger(S.d("8j9MZoYfmwPKYPb6FkfP35bc", -19657170));
   private static Field yawField;
   private static Field pitchField;
   private static boolean resolved;

   private PacketRotation() {
   }

   public static boolean apply(C03PacketPlayer var0, float var1, float var2) {
      if (!resolved) {
         resolve();
      }

      if (yawField != null && pitchField != null) {
         try {
            yawField.setFloat(var0, var1);
            pitchField.setFloat(var0, var2);
            return true;
         } catch (Throwable var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean isUsable() {
      if (!resolved) {
         resolve();
      }

      return yawField != null && pitchField != null;
   }

   private static void resolve() {
      resolved = true;
      yawField = find(S.d("sOhffQOJ", -1247444434), S.d("RwKsCoTBNmx02HqdHAwk9z5eDPGQwY5x607f4Q==", 1407688518));
      pitchField = find(S.d("u7F18ArvVJmS6w==", -379807301), S.d("6gqdAjuBs1JP4Zi8p1LmLiRF6fc+PUhJ8zk77g==", -845501301));
      if (yawField == null || pitchField == null) {
         LOGGER.warn(
            S.d(
               "eADZJqeB5IAhmLc1iO01RHp25CbLWjyNj4X5da3uGyhx/Viz6l/HIjjBmjyy8IhT1Ob1xHuq8a3jouODm3w39000Bsc75wgOOicb8+s1v3zdKgjxjHfInQunuHUcTIL3kqXJMgS5akwteGgsRdEmFnJqGT94++nlN2HHZ3a+8PxuA1BTKFr373yiBMCEQA14+A0KCwMLkXhUruOkB+75B5mK0Pt0bM5FuRMC+cXqyttuHzqkNpx7mxy4vSU9Lvl4NJylsj92GSsP0yq4ambnwUq9Igw8YiHa+fr9Q8GOK3tdR1BzL4HWp0ICrRrnan+4dS4OuSblrDjT0988FLnzwW/YHuJLdbOi/yGYPBKy59orEkmBoRmrctYU5rSBV5NNKH2GH6TTvgdqTmZXF3sa/hzBBNHXbooKXGHlsxYktBsi/qoKLw7Njl3nfmlNYiLtHqQ=",
               -1343735913
            )
         );
      }
   }

   private static Field find(String... var0) {
      for (String var4 : var0) {
         try {
            Field var5 = C03PacketPlayer.class.getDeclaredField(var4);
            var5.setAccessible(true);
            return var5;
         } catch (Throwable var6) {
         }
      }

      return null;
   }
}
