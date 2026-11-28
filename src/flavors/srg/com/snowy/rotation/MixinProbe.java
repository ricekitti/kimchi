package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Method;
import net.minecraft.client.entity.EntityPlayerSP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class MixinProbe {
   private static final Logger LOGGER = LogManager.getLogger(S.d("mOHLJju2Mno1TuzFXBVs6NCT", 825512159));
   private static final String CONFIG = S.d("yvkdqaMw/tTXtmbkUcAbRIr+JAhiAK1oDRNt6+c4L73cpg==", -1524885223);
   private static final String WALKING_SRG = S.d("rwQBG0ayNAtP/y+ePipXTZIePwenSlGZ/Hc=", 771398844);

   private MixinProbe() {
   }

   public static void report() {
      LOGGER.info(
         S.d("90M/ZsnghfPwLVLaTxQxG4z13qwqrQto20a58tQTy6RQ8q69ZX/65IjB/KyDgC0ZuCaNhM3TtzSBhwYO/Znxk9ATM8YwJFW2xDrNCuQ9aOSsEp2C64yfSpO1", -728009380),
         new Object[]{System.identityHashCode(RotationManager.get()), RotationManager.class.getClassLoader()}
      );
      if (injectedIntoPlayer()) {
         LOGGER.info(
            S.d(
               "I++Q/5U4Azfro7wNTyiUr61VgbNF0SPhXfAJRKcJq+8+/ybSM/0GvTzjOpIPqDVhabL1JgJhK3YPXKfD8P99+mrRS7fj4pEIIx0dyPP+deqnIwKWWm8eEqF6soObpq/vbKDi53IuKjTH+x1d9TAJ1sTqH7esVY9+yH+KzYgFe44ICZY6V11OOw==",
               1158767792
            )
         );
      } else {
         LOGGER.warn(
            S.d(
               "7oP299siWhBQgWKryFA2Xe931VBrUk42aXC1US+PFc8f2si39qYPCUjFM6I5cZCOsalIfm8I32Cr/HVq2s9nkAl/TPI43p3p3RsOUOfZdhOfNqUB9mw9PbPPIObIKk3u7IqgjEqO7cs1Q5CRurGyy6+ZwxOXd2LVkURk3C7Mbe8lesUbJcMvS50+0lLzBWkO1U0foDXpIS5CxDq3pdjxysBcYxjWOhX6FYWOFUluDosVnsLNd7FKl8qSLnKQkuGSvjFAzXt6zd52SnVXsRDorffcxjjvpvQQSpjAASIV5wVsN3ZfLK9nTwpcKxyuclscdShALrePfAKYCxiv9h2EBjKDOv9/ecdsuplX60J1lcps8wdWCxCuA/BwRg9b/WAdfsvsD5Sj0u8t3RATaadky9UwdLVXN+lhpEXDnGpHVqmlvYH9k6KkzLlGNIaM3rEEnnyAT3wI/ykH9GEnhd1P80+g8xrJ9TmAt2OCsV/+5AwJGy92zVUK8xE3gnob0zvDp4CZcO74uoj/ljT1t6IzBFQc2RGAVQ9sDau3iruLiRJVeD7rQD/W52LIayADlAI9Mkowv5zNyc1SWTraDXQ0Rb7rH1C5PhcnPZYKszHSzHC5KgYWvnSSAPSSPUe5006OciOz7IfQhPK/Ajk6qLnRHcMKO/xPVhBQKnQ2lF3l77AchQrbEw83LZSBKfhj2CRC+0Bq6x2W+PR9WRWzlb7O5pliR3MyhHRgyXVWuRLdEsgd7vq4jvGGDfnXtwVj1uVIuuRewXSx5TrfBULxVDLhUg==",
               1803857503
            )
         );
         listPendingConfigs();
      }
   }

   public static boolean injectedIntoPlayer() {
      try {
         for (Method var3 : EntityPlayerSP.class.getDeclaredMethods()) {
            if (var3.getName().contains(S.d("D190WiDEfEiP01gblpcKAE9k", 1827756223))) {
               return true;
            }
         }
      } catch (Throwable var4) {
      }

      return false;
   }

   public static void reportPlayer(Object var0) {
      if (var0 != null) {
         StringBuilder var1 = new StringBuilder();

         for (Class var2 = var0.getClass(); var2 != null && !Object.class.equals(var2); var2 = var2.getSuperclass()) {
            var1.append(var1.length() == 0 ? "" : S.d("R1JrcGhUjYM=", 995981041)).append(var2.getName());
         }

         boolean var10 = EntityPlayerSP.class.equals(var0.getClass());
         LOGGER.info(
            S.d("UNBFd1TnicJ9jACKV/0EK9LT73wfzWDaDTCHWY7OBdj06NIcemCsTOo6", -59445053),
            new Object[]{var1, var10 ? "" : S.d("EAKAbGNfZ/I3F5fvxgIRWT6UMtDxlU0/WakHSC7XCH5EN5ev/7iWot0EBCojv1W0+7WWtZZvzO30aZ32GvpzNA==", -1274859074)}
         );
         StringBuilder var3 = new StringBuilder();

         try {
            for (Method var7 : EntityPlayerSP.class.getDeclaredMethods()) {
               if (var7.getName().contains(S.d("JIbOyfQ4ZfWlv+HEmWmoLMBt", -831024897))) {
                  var3.append(var3.length() == 0 ? "" : S.d("B9KAqA==", -1459488617)).append(var7.getName());
               }
            }
         } catch (Throwable var9) {
            var3.append(S.d("Fjpbf12/ZCqb9+IoFC0cSFsgYHfzbSKBCr12f6cwCu6GlQ==", -1836239131));
         }

         LOGGER.info(
            S.d("hm1LWlviUf7LcwH4BQmo9Fnw3ryRHB4lw2SMEFzcVrQ/UWtnmxJntISne0aSB5ySK6ngGeTtSjb0EuzJEp1MC6IhNSNN4/ln/8Bh8ARzILM=", 1605369202),
            new Object[]{var3.length() == 0 ? S.d("cJ+nioeo6X0=", -1606946902) : var3}
         );

         try {
            Method var11 = var0.getClass().getMethod(S.d("srIzrTnRMbh0lTJwAGBopG0d2vT1z0QDG7s=", -2037493883));
            LOGGER.info(
               S.d("YC9+TxllYsgDGRTDy0CJwXz2aOu09WJ5W63H1YgVDtJ1weQeuIVKrg==", 1772315521),
               new Object[]{S.d("W/xblrTRGdrnU9+oek5wdDBvf/iPRjDUuaU=", -1385650022), var11.getDeclaringClass().getName()}
            );
         } catch (Throwable var8) {
            LOGGER.info(
               S.d(
                  "/jcgbMCmS7hb31lyTRkoJyqzldZAYWG8ESnQ3zZ7RizOkCQ7bZiaCtXGgnvCvknyHsSuVMryrzVxR4cHJXFeur34lk/GG0zpoZMLvmFRgOXnVmfEQq3xdj8COuVJ6/ymtGHAyhI2Tgu+QNC8t6FCluvq",
                  1527597704
               ),
               new Object[]{S.d("XB+eVIlCyfie76G/Dokwa/fe4+DUl2EJnWo=", -830331111)}
            );
         }
      }
   }

   private static void listPendingConfigs() {
      try {
         ClassLoader var0 = launchClassLoader();
         Class var1 = Class.forName(S.d("KT0L6GUx18P4dOB4+IkvyXAqCUevCz6IISZptl+lzf/pUysy7JqFZ5YcooREiR/uBYnEKDvGR4SNRViFngXATM8A6dE=", 1394244514), true, var0);
         LOGGER.info(S.d("6k5qEPB+smDnaO+fcVoweXx9/k6bx45hCrp5imwd9/0=", -357715114), new Object[]{sourceOf(var1)});
         Object var2 = var1.getMethod(S.d("onQ0PPuM8uJ0bUqpHig8G2pHPlk=", 303739607)).invoke(null);
         StringBuilder var3 = new StringBuilder();

         for (Object var5 : (Iterable)var2) {
            var3.append(var3.length() == 0 ? "" : S.d("Cjx+yA==", -819932384))
               .append(var5.getClass().getMethod(S.d("49KVgmXqxw5RC/qfAlc=", -146768914)).invoke(var5));
         }

         LOGGER.info(
            S.d("3+jYEt6uMcRKBBqKTpmCXrKT2iW5BqXVxMcF1cJSCe0lMQnFBO1DfcYkr+W3z6o3HIPdv/xaLB3v9Zjpw8w6Pr58ysFEMS6H", -1435767635),
            new Object[]{var3.length() == 0 ? S.d("uV6OI9eac/I=", 1581690718) : var3}
         );
      } catch (Throwable var6) {
         LOGGER.warn(
            S.d("jdQbq4MO2KaA1HA3GaAkcN+MbuvnOccDzBhn9JDDLXwZ5eBW1bKt2Ak+6wOd+hpYq4hXGFbVdDHsq9EGihQd+n1ZiNpto9xf3XbeD9F272dnC2HYiug=", 109511252), var6
         );
      }
   }

   private static String sourceOf(Class<?> var0) {
      try {
         return var0.getProtectionDomain().getCodeSource().getLocation()
            + S.d("YQENlBlVN3/nDw7RrbIw5r7j", 312341202)
            + var0.getClassLoader()
            + S.d("c/c=", -1537486160);
      } catch (Throwable var2) {
         return S.d("Ak7OcudBCM08QQwT5gZLV3FWuW0w4x+jELCYBaaeGpZQ8nFhaYU=", 57115587);
      }
   }

   private static ClassLoader launchClassLoader() {
      try {
         Object var0 = Class.forName(S.d("OS6AHCWFlOmZSghowPdGTL1S+jv/ZpDZ+15RlniLAR+42MM8Nv3cvD4Cvs4k1om1Uddw+09vjl+NmH4i6GM6X+ShV6E=", -670395099))
            .getField(S.d("o3JT6qqeysV6qorv9IQjYo/qDROGdw==", -1083667970))
            .get(null);
         if (var0 instanceof ClassLoader) {
            return (ClassLoader)var0;
         }
      } catch (Throwable var1) {
      }

      return MixinProbe.class.getClassLoader();
   }
}
