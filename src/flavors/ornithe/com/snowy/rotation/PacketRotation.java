package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import net.minecraft.unmapped.C_20099658;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class PacketRotation {
   private static final Logger LOGGER = LogManager.getLogger(S.d("GudFXg4GiRyTGXkVFh10zk6c", -66461425));
   private static Field yawField;
   private static Field pitchField;
   private static boolean resolved;

   private PacketRotation() {
   }

   public static boolean apply(C_20099658 var0, float var1, float var2) {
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
      yawField = find(S.d("DadDjOuI", 1652341758), S.d("VuxXIoxSmX8dYXaT0WAO0OpPPQSuyzExVg4KFg==", -1595792910));
      pitchField = find(S.d("Eqi9J6r/v3wOVg==", -1685804109), S.d("VcpOb9yL7JKtRy6bybpYaf6gxrcooHaOgMC0Og==", 317072051));
      if (yawField == null || pitchField == null) {
         LOGGER.warn(
            S.d(
               "5uksZ7bN8Y6LHXoEY+ehqOqVOTJL0d3ngRE2jixAluXVYZ7QylpKiQd5nGx6NpY94Dv+att3VdB5V3UzuDOi/iy4b5dlh1phkCTAlF+VS5CWLfIQvy5XxwGo7hImAFyKkOteB69cb6CLZHOXGRxguCEjCtAcCg+A8Crg9n3I5jUP8fEGZaLt+duFO7cjsYwoR6aZ3tlwUtrg+cpX1f9+tb8a2qrcyj5jIZ0F1xrjyenIcoqgc7IRz8eiM2LlXBn7b97uEU8jjHbmjHRsYXg4UbjIxtl8o5Y+JyJ795QRc6tLzhY6tr7ccWmRjEzgj+CywCMG8uTGhuR2UW38rzvyP20DP2b+LBK1mtbDR2zW0Zs+fve28hXeomqIwm2tYL8syTS12FL7OyVTAAMaJ3evF0sJmH9s2cPjNwJp5nOktinnVPba5XKughXtpK6Le9j92X4=",
               -44492268
            )
         );
      }
   }

   private static Field find(String... var0) {
      for (String var4 : var0) {
         try {
            Field var5 = C_20099658.class.getDeclaredField(var4);
            var5.setAccessible(true);
            return var5;
         } catch (Throwable var6) {
         }
      }

      return null;
   }
}
