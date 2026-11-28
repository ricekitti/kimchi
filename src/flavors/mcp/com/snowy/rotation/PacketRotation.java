package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class PacketRotation {
   private static final Logger LOGGER = LogManager.getLogger(S.d("6vOKsDXY+6KSYsILaC+3FK+m", 547357413));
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
      yawField = find(S.d("M+9alIi/", 1785703326), S.d("HBkdDBGlv53WgXUoqZZ6hxsNphX2dQP9mx/Ynw==", -1469812730));
      pitchField = find(S.d("VXItGszHTQBr+A==", 1581291454), S.d("xeJCRLN2xgY2teRJw88GRz7mjtGnZgLXAZHSGA==", -136940670));
      if (yawField == null || pitchField == null) {
         LOGGER.warn(
            S.d(
               "Ksypxi6Jh7dYZyBdASkXRgXTYvzOYoBidy+dZ7kCNrKJ8joi2gtGVDp8izu9qOTf214R/PFS/c6gaXhCj3rolDAPMWAvxZWaPta6VFPcBsOXi9kL5GUHyFAJIBK8546pKsmdMaywzCjBH7FHJKS2KwhYGoeSJkp2o9vkRBuLcfBAsgnWhQjGz/Clq6bV35EDyL6jMnxLCWL9FUdN1QmDpI9laJD+5BpG0O76DGRx7OTQzcawyQJC25S95Ue6bjeqxxw37tDoGsiZrI1HqHb3+qKw+HKaYd1d90xD0gkRJ39Y3gDzP4Ak4RJclC8MMKr5ShOkUPTq4B/rxD3AUIZFZPAcbuVxi44dHubgHqZP8+0ZeiONY9VTZ2tXKGals+eJIoiuI8yN/9f6Kdi3Sf9cI+JBKU4LEPxHdBGwcBdwjpjXTJNrI4gTqkDhsrsBw8ePGnM=",
               -262811488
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
