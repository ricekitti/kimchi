package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.GameAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public final class Recovered_37 {
   public static final String CAT = S.d("0weRcEwSthyY49TLjuqEKA==", -568404532);
   private static Recovered_37 instance;
   private final Property enabled;
   private final Property speed;
   private final Property breakDelay;
   private final Property decrementDelay;
   private final Property itemUseFix;
   private final Property groundSpoof;
   private float savedProgress;
   private int lastDelay;
   private static final String OLD_ITEM_USE_FIX = S.d("uKgjS96FYJ3WWZJ1LXG5WqoyLPw=", -1612537895);

   public Recovered_37(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("Q5JlRHbLKtnpHgz6MNnp8A==", -1604750637),
         S.d("vdayU2maxGroclrPORs=", 755386401),
         false,
         S.d("yKhfh+O1GO4ZHJcollS31X47C0unrHb7DGoWSkx2Gco/UWOlki9y17+J", 1078853626)
      );
      this.speed = var1.get(
         S.d("mab1jwF6asPkqxKeKO0utQ==", 349879286),
         S.d("Sx5ZsgF6NcBCVg==", -66528578),
         1.5,
         S.d("IyuFdIozosBIQT7B4f28WcQ1R5cufS99ekgNqaTOUW0VgLWaP/FrD4QGO2lLOA==", 1786957315),
         1.0,
         3.0
      );
      this.breakDelay = var1.get(
         S.d("WapWb5Oe8+u6H8HojK+M7g==", -801126459),
         S.d("0QRD2OjGBMYkNobZ/AyK4ecV8FuFBA==", -1111995505),
         5,
         S.d("sfWc38014nW6yaq1nBFaz2bD60IfNniUC/m1EjSp+++oGiOckFNXMBBnlqvZlQnS0v/tW/Sye8rpO5vb5lj+XCksGVxfNhUbctsn4b8jCuo=", 2118371423),
         0,
         5
      );
      this.decrementDelay = var1.get(
         S.d("QBrtpMKPgvOKRq3rnCYTAQ==", -918590371),
         S.d("/rM1fwzJfRj1wT2hQGpx7jNdsUtkmiTtm3A5K/x++h27mWg/6dTno+NaXLMyBspNTcA=", -1118697424),
         false,
         S.d("4tcFJ2o0+uDu29PyOHJFbZbeGPPThnZUnwdCNrm+eK5iawir69RuTcJ2Wu4Qpv6pGwIRxpevudVQfvrINzoRGMw41IeNIOr4uMF/laIg", -45199380)
      );
      boolean var2 = false;
      if (var1.hasCategory(S.d("LIkBgcJJ8T0UTDR9pdSAALARvS8=", 816434785))) {
         ConfigCategory var3 = var1.getCategory(S.d("TjbtHXOlheD70qVSUSUBiEjubR8=", -481291754));
         var2 = var3.containsKey(S.d("/EN3izAXGF1HnUH7Faw=", 1811168249)) && var3.get(S.d("mEfiVhmpwvkqaD0+69I=", -1073593471)).getBoolean(false);
         var1.removeCategory(var3);
      }

      this.itemUseFix = var1.get(
         S.d("2R4+W/J3RFjyqyc6E1vXrw==", 1872567641),
         S.d("SF7lij8iaomSzKbYBJ8OHwvnKprBeDZh", 661387714),
         false,
         S.d(
            "CL7/V+WSN50a8+3ZyoK2rWaC8da5fd8gX9y6vLTmfyv5pNrXpr/JGbBnKvlaQxWqiyUq56cEl10154SKLxJpDCdjZZxA1XEjV46hEJZF0p612qZcUs0yeYpHD/L4pW4IOxNiC4sGECxxQ+9y0hkjQzQMTqdesfNZhjhVW9TfXM1yyg9HzL6msPJwPNkv5q8R",
            2133560056
         )
      );
      if (var2) {
         this.itemUseFix.set(true);
      }

      this.groundSpoof = var1.get(
         S.d("Ko80WgZStfRq4RU2BLniwQ==", 618693666),
         S.d("1u9By4Fkr+liRMsP0OXByjF8JszoIlI6", 1275008450),
         false,
         S.d(
            "eSDbzPKC9R7ySr0G+W0SG+dINSKrDqJqU9wiODcszh4ClNpwN0mAoyBXmbzfXBoivFGKUIUWz8CSCX747PFg9c9PbzJQscFe7qiDwIFCttbP7me66QdtsP9zhz8aUL+ZPpQugOkGVycs6RgQ06tdth7mk7Ri7gCqQbp1zQWxYPQbF/RganYAo6UtiULl1ZAsnynfKEKkHIlTcDtsfCtYN9IO0WZ6laU2rGUBK21Q/1e3eqb5g8pdyRU2NwxnZZqbQ0MNCcUL3GQWeJk35LP/ke9H7kvlPho1789sowOH8Kbmn5glsvRcQwt8w4RpeA6kLCLwDj7xTaxabBdLRiZh85B5QQXJlrR449yry84fX+cuh3z+6EwQxP5wPt9qwOcNJZLqe8Hbe62c/nw/ipxxji4A8q2xB9yYyfpyNgHtc4U9PxIEKKEvFN72WwNAThbemWhHdEt8Vap+nexF9q3Hnm6cgHi2Ihy0fBRxYBM6",
            -183014052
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

   public static float times(EntityPlayer var0) {
      float var1;
      if (Recovered_10.isDigging() && var0 == Minecraft.func_71410_x().field_71439_g) {
         var1 = Recovered_10.times((EntityPlayerSP)var0);
      } else if (Recovered_14.decidesSpeed(var0)) {
         var1 = Recovered_14.fatigueSpeed(var0);
      } else {
         Recovered_37 var2 = instance;
         var1 = var2 != null && var2.enabled.getBoolean() ? (float)var2.speed.getDouble(1.5) : 1.0F;
      }

      if (instance != null && instance.groundSpoof.getBoolean() && var0 != null && !var0.field_70122_E) {
         var1 *= 5.0F;
      }

      return var1;
   }

   public static void beforeClickBlock(Minecraft var0) {
      Recovered_37 var1 = instance;
      if (var1 != null) {
         if (var0.field_71439_g != null && var0.field_71442_b != null) {
            PlayerControllerMP var2 = var0.field_71442_b;
            var1.savedProgress = GameAccess.blockDamage(var2);
            int var3 = GameAccess.hitDelay(var2);
            if (Recovered_10.isDigging()) {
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
      if (var1 != null && var0.field_71439_g != null && var0.field_71441_e != null && var0.field_71415_G && var0.field_71442_b != null) {
         PlayerControllerMP var2 = var0.field_71442_b;
         float var3 = GameAccess.blockDamage(var2);
         if (GameAccess.hittingBlock(var2) && !(var3 <= 0.0F) && var1.savedProgress == 0.0F) {
            float var4 = times(var0.field_71439_g);
            if (!(var4 <= 1.0F)) {
               int var5 = MathHelper.func_76123_f(1.0F / var3);
               int var6 = MathHelper.func_76123_f(1.0F / var4 / var3);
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
