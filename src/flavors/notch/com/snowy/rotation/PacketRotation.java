package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class PacketRotation {
   private static final Logger LOGGER = LogManager.getLogger(S.d("xPNFe18uzBIxrmuLqKJdcL4+", -743631429));
   private static Field yawField;
   private static Field pitchField;
   private static boolean resolved;

   private PacketRotation() {
   }

   public static boolean apply(ip var0, float var1, float var2) {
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
      yawField = find(S.d("UAMWvdwf", 465409372), S.d("v0o94XJZ/oiYozpV1NVgLPAG0vJtD3BsAZjN4g==", 783330412));
      pitchField = find(S.d("C9laDChTH5zQAg==", -493453646), S.d("MtUuvRcF8eIGsd/gCyDSnKNBzTgVdrM6OImBuw==", -915089498));
      if (yawField == null || pitchField == null) {
         LOGGER.warn(
            S.d(
               "3Bx43+Dxw5XCNkSA9GDKMsA0SicJ5EgVJTHhYi9Samv3OymjdHK5jP3v7PmzDuxsLZ8mg5cPTuaGnxifAPw3LPAY+O0F4zBFX4c0jk/XbLCnRycZv5s+H0IcpJeUDFATO7TIPqhmzoPomBNIwmK+XKcDSJVWQFnyXGPhpExSGphQTe+TClW2CBkjjzOkdQd710O9SKtSgNjC+L5zfkZ2y5DkR1CknByykekWmbqA1MHwWxmExe3L/3VCNPB5rnC8cxNJ7PBRv8n5NZ8N2exVV7obyXCbA9DhpWiXpuoYorcmM8eVfU5qpxTOrolVtZT0RcShk6hxvl3thBd4Uj4B5GSnvhCZSnKFDzhPH5XZJSUbG9z79qbqej6Pf7Qo86M2lGDDzSpBF3ad7eebGtku2ZyaeCSoopAj2jgsIjXoZgYNM41WDr6SEmzqbSyS3/5V2lI=",
               957622509
            )
         );
      }
   }

   private static Field find(String... var0) {
      for (String var4 : var0) {
         try {
            Field var5 = ip.class.getDeclaredField(var4);
            var5.setAccessible(true);
            return var5;
         } catch (Throwable var6) {
         }
      }

      return null;
   }
}
