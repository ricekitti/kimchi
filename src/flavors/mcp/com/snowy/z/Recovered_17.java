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

public final class Recovered_17 {
   public static final String CAT = S.d("5fanYLKQwolAZS1xd9xovw==", 1976612117);
   private static Recovered_17 instance;
   private final Property enabled;
   private final Property speed;
   private final Property breakDelay;
   private final Property decrementDelay;
   private final Property itemUseFix;
   private final Property groundSpoof;
   private float savedProgress;
   private int lastDelay;
   private static final String OLD_ITEM_USE_FIX = S.d("9JWUQSjpGBnab742Shd6CiZj6RM=", -849806795);

   public Recovered_17(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("f03d+NSGnDX/TVmSEV0pgQ==", 877951076),
         S.d("zYW3m7vqxj3L6YKw3XQ=", 1524911854),
         false,
         S.d("lDiekbPeKwGPyliX3N8LXsNPti2bg7jIckxX5hxLc8voxhpvNmPo8OPN", 168377937)
      );
      this.speed = var1.get(
         S.d("cjB/3xbyKgs2ZRc0k3Q8DA==", 1739867494),
         S.d("wQDiAYvvDLo37Q==", -1265999957),
         1.5,
         S.d("E2IrlOxbdgiQAFvgTh/yyFKQ3UMeImdaFq9YK2L1Sz3a5bfSkpSTqg/FvCDJfQ==", 1086274441),
         1.0,
         3.0
      );
      this.breakDelay = var1.get(
         S.d("f6JJ7hf3ofgw1hnV2mlnyw==", -1968637865),
         S.d("cJXVpsmKpu3Dk/wV5eZX8spF48Kbtg==", -1374669796),
         5,
         S.d("8BRILNcB8oD++2A6OriKblZgr2hTWKA/UWzn1cBOU83lQiprQrZG7COU3s9EIyzBHdT2Asj9ILsv1plYM55mRYbIwpnV/E04zKGCSIXeJ3o=", 734946176),
         0,
         5
      );
      this.decrementDelay = var1.get(
         S.d("xvRJ5Qm1gxF8hqKYYaYeUA==", 609632417),
         S.d("5fWwdQQ+FzeWcOAPG4GLA136Xd6zN/O6RHgs0fz9S0OsAMcTXkx7h4QBHqnwnfcsxos=", 1968705420),
         false,
         S.d("kcNUW85OC1q6OpphYHvmdLdANpIAms5IwgftZdoRsh5vaW+VqiVBoijHDOw+TLd84+en0xxJJruEISkyZPqDmxwGky0T/VYC4b2/rQNw", 2116638011)
      );
      boolean var2 = false;
      if (var1.hasCategory(S.d("fbqTwNkNYR9nAXmy7kJb/qt61nc=", 644170903))) {
         ConfigCategory var3 = var1.getCategory(S.d("E/FPugeIozU9evsUn2nWITlPJqk=", -784855023));
         var2 = var3.containsKey(S.d("tPoO/FI0pPNR4s7ro5A=", -2059790201)) && var3.get(S.d("nOhSrOQBQYQwIYJoERo=", -1520135095)).getBoolean(false);
         var1.removeCategory(var3);
      }

      this.itemUseFix = var1.get(
         S.d("kei/TyuQfyWzdb/PTwRiCQ==", -822451162),
         S.d("PLy59mK1I1suJEWA8WrS6OEvEU8JCD7H", 647228365),
         false,
         S.d(
            "1onn8VQNbHJ2XC4B63HbWbnov2aKtPolqUMJVG7Ua7G61f4qb5bEpQJksA7N+w1Jo9vv7gsxw8OEqFS38cEmHbdgLjhNSK3jXegmaJTMOCJGOw/47/59ckpweocCtiaNsclAqrJ4ilg8OQ+zHUX6r8e0W3twk2joPZoUrM6IHyxU5+2VfPDfe9QzxjmH6hlj",
            -857243910
         )
      );
      if (var2) {
         this.itemUseFix.set(true);
      }

      this.groundSpoof = var1.get(
         S.d("12ivLDdL2S8bRrfhfjkJag==", 1994066038),
         S.d("XMtxl99eLp/XjmN7PdS/+hzbFJJRzuyc", -563846235),
         false,
         S.d(
            "UMd3KeBl347hdGefjpzSAa2uDJh6If9ffO4//7i4mRRhTYbBgvaqDna+hR0O99AY6tH1toRbe4SekAhV9v7Dvk/Y+tKTwn6xck64iNnChWVdM9Gkd7L0/RHjRuWxelfiTyfanDjEHo9o82uwtVcBNHTLsri720h/9YAUTFExSTEWsbkofAGoW5jYtjo2y6R3phIV/3RSFHWlJ7XIxkD5VcM0Q1BmRSiCB0NzKCL7rHoQZcUpOIJsyERDpF/pL5gsCPB5VaAByiEu2udQRQQ8MZwSGJySfs5vO9B9RqFfPwyhah1XE3x2SuYbNtu2pBpV4CEdXEHJO2oAT/F67Mq9sko9mkm1lXTeKMuNXyBN5DUX53ShZGD2+GRVz0nh5yDsf8YBWpO8nZfaTK9e8PSfnfMt7MjTaNvjpDANFwwYkzyIz5bpXvm3xE4hVxLlBtJ4BrSGJZhGlVFWP3ueZuZMRLOAQ6KLble3kJySsELI",
            371967063
         )
      );
      if ((n.wasOnItsOwn() || var2) && !this.enabled.getBoolean()) {
         this.enabled.set(true);
         this.speed.set(1.0);
      }
   }

   public static boolean itemUseFixOn() {
      Recovered_17 var0 = instance;
      return var0 != null && var0.itemUseFix.getBoolean();
   }

   public static boolean isOn() {
      Recovered_17 var0 = instance;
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
      if (Recovered_14.isDigging() && var0 == Minecraft.getMinecraft().thePlayer) {
         var1 = Recovered_14.times((EntityPlayerSP)var0);
      } else if (n.decidesSpeed(var0)) {
         var1 = n.fatigueSpeed(var0);
      } else {
         Recovered_17 var2 = instance;
         var1 = var2 != null && var2.enabled.getBoolean() ? (float)var2.speed.getDouble(1.5) : 1.0F;
      }

      if (instance != null && instance.groundSpoof.getBoolean() && var0 != null && !var0.onGround) {
         var1 *= 5.0F;
      }

      return var1;
   }

   public static void beforeClickBlock(Minecraft var0) {
      Recovered_17 var1 = instance;
      if (var1 != null) {
         if (var0.thePlayer != null && var0.playerController != null) {
            PlayerControllerMP var2 = var0.playerController;
            var1.savedProgress = GameAccess.blockDamage(var2);
            int var3 = GameAccess.hitDelay(var2);
            if (Recovered_14.isDigging()) {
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
      Recovered_17 var1 = instance;
      if (var1 != null && var0.thePlayer != null && var0.theWorld != null && var0.inGameHasFocus && var0.playerController != null) {
         PlayerControllerMP var2 = var0.playerController;
         float var3 = GameAccess.blockDamage(var2);
         if (GameAccess.hittingBlock(var2) && !(var3 <= 0.0F) && var1.savedProgress == 0.0F) {
            float var4 = times(var0.thePlayer);
            if (!(var4 <= 1.0F)) {
               int var5 = MathHelper.ceiling_float_int(1.0F / var3);
               int var6 = MathHelper.ceiling_float_int(1.0F / var4 / var3);
               int var7 = var5 - var6 + 1;
               if (var7 > 1) {
                  float var8 = var7 * var3;
                  GameAccess.setBlockDamage(var2, var8);
                  n.onSkipped(var8);
               }
            }
         }
      }
   }
}
