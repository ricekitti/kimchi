package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.GameAccess;

public final class Recovered_37 {
   public static final String CAT = S.d("6Sny9V/ZtkAnW1HVeeHUPQ==", 875452086);
   private static Recovered_37 instance;
   private final Property enabled;
   private final Property speed;
   private final Property breakDelay;
   private final Property decrementDelay;
   private final Property itemUseFix;
   private final Property groundSpoof;
   private float savedProgress;
   private int lastDelay;
   private static final String OLD_ITEM_USE_FIX = S.d("MNjW6bZTOJOY7E7v3DqPv9QCF00=", 1146187496);

   public Recovered_37(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("qu6KEm/GxApIGE+owKYKPg==", -410578572),
         S.d("mzrQ4AIMwmlO4DOfbvw=", 166398173),
         false,
         S.d("+ueFeGGAvLT1OaCRoaXCD/DkwbcKiPPH4PXK8G1+lSC7CPM5x9Ep/has", 1882185780)
      );
      this.speed = var1.get(
         S.d("MexP4AWC8tOLhFoYW2za5Q==", 1210939534),
         S.d("xaTJyRGWsViadQ==", 1490283066),
         1.5,
         S.d("nKl5STg05fQa+099A/8BH9xzSVZnn1N+8s2yDPwYEjcb7hOLp5rEpJ2xJQMaCw==", -788133112),
         1.0,
         3.0
      );
      this.breakDelay = var1.get(
         S.d("K7YMSVq7PL7XZ1JY9Oq5QA==", -684183909),
         S.d("DMsk/y+ncIO3zInzTWwwOCMp250y5g==", 1036671046),
         5,
         S.d("r83PLmjeo2RIQDpcseBMQTn6U3bs0PsoYKwN5keRtUZjy3o84pfGUCHx0gkA6gk5sOf2dF23prfe/O+giwWBkQJiB3dRWe2F/xqr0uIv0RU=", -711013823),
         0,
         5
      );
      this.decrementDelay = var1.get(
         S.d("toDfSTGM9uASnuf99QwHPQ==", -191466909),
         S.d("Rv1XLO6oW27S8m8S3/UXKxjZqOhFr7NYfkhhWcH3zoem60DLKKfqWNjm68wo6Do1Ojw=", 1595732909),
         false,
         S.d("NnaJDOyMR3PAxBaOjLahfqyrDsM+LBmylV44bNDHVTiv2Th9r4PiCppeKtm6ZembJq1RMRx354v/9F81oH+4eNsFnfOQCsPu2SYaEkua", -638242014)
      );
      boolean var2 = false;
      if (var1.hasCategory(S.d("1M6tUXxtse3xpeyjIeGdrc5KA2I=", -381633021))) {
         ConfigCategory var3 = var1.getCategory(S.d("7EIpO+1nrQA9QPzEu3NsfjfYQtk=", 1804309325));
         var2 = var3.containsKey(S.d("RpuosOsK9ZKaejJLjds=", 1645780141)) && var3.get(S.d("oM8EBGGlZ6h8VHgjiyo=", 180674422)).getBoolean(false);
         var1.removeCategory(var3);
      }

      this.itemUseFix = var1.get(
         S.d("jrtFXVIiFSPdIZL9zfwPFw==", -1749502439),
         S.d("PxcHSIiaM8LlfJHra+0+VnWXUNGSAiia", 2128620059),
         false,
         S.d(
            "DQ/VIaEELJsayQnHY9JvtIU48zkirmr82WUO9s2nI6dpcMhFWhaaxG9dN7b/RjFMwXp5bfbOyNsNkwF5YzSHzLbzi1ButKKmZa4GguHJKOagbZreaGUT68cc6kT/eqhGIru8QJRtj6VDpSFRY7vjrSxbcftVK/RPtj9AsgJY8FBsCYfMpP7j1tjYMNmGOLwT",
            1297173342
         )
      );
      if (var2) {
         this.itemUseFix.set(true);
      }

      this.groundSpoof = var1.get(
         S.d("WHKOLRHmbI3g0EVqhoGg7Q==", -1884987065),
         S.d("ilpX8OhIai+XB4Iflrd7gwtnvkYGdfA7", 91726797),
         false,
         S.d(
            "mucmod8+fwTc+BvNHfWpFm56ZhTLgrF7rKETAhTIYWIlm3dTo7LxK6Uzb+pGxlpTdZ+fpP9wGlKGXvcrwBL72EOTOmCdvYl3HjN8mXDhK+EyKuSM6tgXyhsSdlzM3UbuMiuG+4MY0B2X3QoAjYoe5XDgUrpBwrFEKhJ7llXDoC2M7uxnf6agFCpNhIVq0wDwsnhIBbDeYhod0jawxfxWP5JIlY/0lij7tVGUGhF11MMc9F3x3zinm61Bq1Vddof4QQ74FRR2fdEDgVeo0y7rHWCx1B5NGXhF17uaI2mIwNm+/NWkMwvi4aLIPAtx68VREqN/wateI0zed+CT/mCVMCxoyXQwjJkFE3/eOgjaphkNE603cMejHmW+T5KJyXHoRitDk9QU4be7K1mQxAReAutBiXNBYroopH7Q8WQw17PdBYfLqyN7FIG+uZQTpLkQI0o0TOriZmprWrZfL/Gvhd0E4kUbRu34rCkw11Op",
            1302298137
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

   public static float times(wn var0) {
      float var1;
      if (Recovered_10.isDigging() && var0 == ave.A().h) {
         var1 = Recovered_10.times((bew)var0);
      } else if (Recovered_14.decidesSpeed(var0)) {
         var1 = Recovered_14.fatigueSpeed(var0);
      } else {
         Recovered_37 var2 = instance;
         var1 = var2 != null && var2.enabled.getBoolean() ? (float)var2.speed.getDouble(1.5) : 1.0F;
      }

      if (instance != null && instance.groundSpoof.getBoolean() && var0 != null && !var0.C) {
         var1 *= 5.0F;
      }

      return var1;
   }

   public static void beforeClickBlock(ave var0) {
      Recovered_37 var1 = instance;
      if (var1 != null) {
         if (var0.h != null && var0.c != null) {
            bda var2 = var0.c;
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

   public static void afterClickBlock(ave var0) {
      Recovered_37 var1 = instance;
      if (var1 != null && var0.h != null && var0.f != null && var0.w && var0.c != null) {
         bda var2 = var0.c;
         float var3 = GameAccess.blockDamage(var2);
         if (GameAccess.hittingBlock(var2) && !(var3 <= 0.0F) && var1.savedProgress == 0.0F) {
            float var4 = times(var0.h);
            if (!(var4 <= 1.0F)) {
               int var5 = ns.f(1.0F / var3);
               int var6 = ns.f(1.0F / var4 / var3);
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
