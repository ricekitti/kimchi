package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_34267874;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_37 {
   public static final String CAT = S.d("9+t9hBLUfC3unzt50gZZ1Q==", 1013504533);
   private static Recovered_37 instance;
   private final Property enabled;
   private final Property speed;
   private final Property breakDelay;
   private final Property decrementDelay;
   private final Property itemUseFix;
   private final Property groundSpoof;
   private float savedProgress;
   private int lastDelay;
   private static final String OLD_ITEM_USE_FIX = S.d("t/qdE5rjsX5BRc3660CnZhXRZio=", -1221590609);

   public Recovered_37(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("pPcORTHyb1Xl69Um7nG60w==", 1424309565),
         S.d("zbkdgVPEeiVZbxpibmg=", 52166515),
         false,
         S.d("rkhkClk/wBlrsIBTuK0E/EWWj3WzeEc9BcJq9rjRF//slAq30+QsNRbK", 1764775707)
      );
      this.speed = var1.get(
         S.d("4A33WHcSNFVzsgaXLr/oiA==", 308572538),
         S.d("J5rS3UG+kLuFKQ==", 1447231392),
         1.5,
         S.d("9sgKMufDjsQlfbA4FI9fsR478kuhmStDCVnzkHnG/k04ZNKKPbDIJWkTO6F7mQ==", 509140686),
         1.0,
         3.0
      );
      this.breakDelay = var1.get(
         S.d("Bm3t3KklRpKLkISKWG8XWg==", -341171179),
         S.d("ynfS5QIE2IGcAfCzhjJbArprNJl7Bg==", 745747750),
         5,
         S.d("nHNcS6pq9o7yJ3kGyGjRqkwvKm8V+l1z3IminJCayvL3W/+3vWa6U6IpQqjKhgFWg7TFa/E1U3O7ElV7dt+K/RGY8SBI6WceykoO6EsnR80=", -835675118),
         0,
         5
      );
      this.decrementDelay = var1.get(
         S.d("/2/WlLLA1X4yTlRf18o3Hw==", -1782442731),
         S.d("R5kW1C/QDIQ412dRaX7BSbJnRreYEKI8cn6C3endT2iqugGIZzT6rrUPkRQh50zhUlg=", -703269477),
         false,
         S.d("qdWXIz8DynuHAD52qzYynH1ZP/1QlXGRx1HkVeT8VZb+k439L0rA4VWRxCJ+WZrXV2+WguNInv/IrdirEjCGO9RUEQj+VQzLXA1hbEY+", -1495302463)
      );
      boolean var2 = false;
      if (var1.hasCategory(S.d("pE8CPHYKc0o5sjM7y5lj9Ztb2Ss=", 505365992))) {
         ConfigCategory var3 = var1.getCategory(S.d("IRxNBP5B2iu9/uTJ6GK4eTe4688=", 687401542));
         var2 = var3.containsKey(S.d("y8vq71y6nDBHSnlT6ns=", -1012422874)) && var3.get(S.d("9mPoa66I8Ma5swcO2q8=", 1687233128)).getBoolean(false);
         var1.removeCategory(var3);
      }

      this.itemUseFix = var1.get(
         S.d("XMLRXNyg7lJMOAk0y/LPrg==", -1074448211),
         S.d("dFGAJ3fBvWgTh0dsIT3kMfcFflVpVBJZ", 627702917),
         false,
         S.d(
            "kmie2AAn46ldjaDbJcla+wVPVZqb3LVpipbq098w6kNa+7lm5sFPRFIvBBZUIziDIOgBYxDVIvfjL1kSQLf6sCkEElZDxRPtWS/oK2eiGsfOyGzu6jOE65Y4byrALPDwUM77F65mzs65580oe9YteoaPFu5n+k+gRprrpZJTmAh0jY1JucBXB4hZWYJK/OI6",
            1860404869
         )
      );
      if (var2) {
         this.itemUseFix.set(true);
      }

      this.groundSpoof = var1.get(
         S.d("TG0LsEp9jUHA6BXUGGYmRA==", -808712482),
         S.d("ksUta6QwJbF8OiKOLFlfcrDsqjp7wiVJ", 626064947),
         false,
         S.d(
            "1se6eKAw2zuVWUBCtmAY5apVn38loukfUMRczAD0WkMtmy6y3uHsRxiu41I1VOuFyX0+VpyYLq2zKnnBOD9GhDlAkTRQl76hgOr3tLB5nBCef9klNlPLKiPCUGeiw5npu+3KGCEUR1rBGjiXRidWfytTsujFHeklpw5R1ydlSKMhFGzG98SpVbpkO0NnoGYfAi/0o+ZMPO76eV5hj2xlBcx+uK7pzmqXZ1rwJH6XiJNyF/jCgs0t/+7SPKulEI1+Mg/FG8567ed0WRVPEJRFWWjeHpafGfoPTUY5kHkobzYfq38wuWC5NvXP6R+P4zy5p9hZb5ISDBj409f587QkSNJGIfP9to6DVHM4by8m7jvQ9CKeIL7NNp1ij+kXRnUq+x4GFVtkljxDLubPFd8ve/GDyd1CBkmx4X6ED9y2r2ge9XDWGvYn9/PsSn18a6MMYEyf98bA65Xxb7cDPDoRe+ogR5DxKbK5C0K6hd58",
            -648540499
         )
      );
      if ((Recovered_14.wasOnItsOwn() || var2) && !this.enabled.getBoolean()) {
         this.enabled.set(true);
         this.speed.set(1.0);
      }
   }

   public static boolean itemUseFixOn() {
      Recovered_37 var0 = instance;
      return var0 != null && var0.itemUseFix.getBoolean();
   }

   public static boolean isOn() {
      Recovered_37 var0 = instance;
      return var0 != null && var0.enabled.getBoolean();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property breakDelayProp() {
      return this.breakDelay;
   }

   public Property decrementDelayProp() {
      return this.decrementDelay;
   }

   public Property itemUseFixProp() {
      return this.itemUseFix;
   }

   public Property groundSpoofProp() {
      return this.groundSpoof;
   }

   public static float times(C_40996800 var0) {
      float var1;
      if (z.isDigging() && var0 == Minecraft.m_20213497().f_28396371) {
         var1 = z.times((C_57778754)var0);
      } else if (Recovered_14.decidesSpeed(var0)) {
         var1 = Recovered_14.fatigueSpeed(var0);
      } else {
         Recovered_37 var2 = instance;
         var1 = var2 != null && var2.enabled.getBoolean() ? (float)var2.speed.getDouble(1.5) : 1.0F;
      }

      if (instance != null && instance.groundSpoof.getBoolean() && var0 != null && !var0.f_47825615) {
         var1 *= 5.0F;
      }

      return var1;
   }

   public static void beforeClickBlock(Minecraft var0) {
      Recovered_37 var1 = instance;
      if (var1 != null) {
         if (var0.f_28396371 != null && var0.f_17639899 != null) {
            C_34267874 var2 = var0.f_17639899;
            var1.savedProgress = GameAccess.blockDamage(var2);
            int var3 = GameAccess.hitDelay(var2);
            if (z.isDigging()) {
               GameAccess.setHitDelay(var2, 0);
            } else if (var1.enabled.getBoolean()) {
               int var4 = var1.breakDelay.getInt(5);
               if (var3 > var4) {
                  GameAccess.setHitDelay(var2, var4);
               } else if (var3 > 0 && var1.decrementDelay.getBoolean() && var3 == var1.lastDelay) {
                  GameAccess.setHitDelay(var2, var3 - 1);
               }
            }

            var1.lastDelay = var3;
         } else {
            var1.savedProgress = 0.0F;
            var1.lastDelay = 0;
         }
      }
   }

   public static void afterClickBlock(Minecraft var0) {
      Recovered_37 var1 = instance;
      if (var1 != null && var0.f_28396371 != null && var0.f_26407825 != null && var0.f_92501186 && var0.f_17639899 != null) {
         C_34267874 var2 = var0.f_17639899;
         float var3 = GameAccess.blockDamage(var2);
         if (GameAccess.hittingBlock(var2) && !(var3 <= 0.0F) && var1.savedProgress == 0.0F) {
            float var4 = times(var0.f_28396371);
            if (!(var4 <= 1.0F)) {
               int var5 = C_45510667.m_16134950(1.0F / var3);
               int var6 = C_45510667.m_16134950(1.0F / var4 / var3);
               int var7 = var5 - var6 + 1;
               if (var7 > 1) {
                  float var8 = var7 * var3;
                  GameAccess.setBlockDamage(var2, var8);
                  Recovered_14.onSkipped(var8);
               }
            }
         }
      }
   }
}
