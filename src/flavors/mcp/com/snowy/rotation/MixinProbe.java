package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Method;
import net.minecraft.client.entity.EntityPlayerSP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class MixinProbe {
   private static final Logger LOGGER = LogManager.getLogger(S.d("+Y6NoJqKaB3nHemYc7bF2Gwd", 446038819));
   private static final String CONFIG = S.d("E9maZbMmXcPnuNJB0FuESZJD0d06t3EuRK+b9TkNamkmDA==", 580024102);
   private static final String WALKING_SRG = S.d("A1VMjPgqweH5rr8+1Vrw38b4DkcQ6RsDfyQ=", -942276081);

   private MixinProbe() {
   }

   public static void report() {
      LOGGER.info(
         S.d("IiflbAMyLg0BTMQ40ttoQRYyxUtxKukjqT6x1YVEElovXWJgNZ/Jw2iA5sHuiv1KdtwKEieb6FBlyn7h7ja+DMiTd+nzNSa1VkFAGQcbt3ohlHpQpq0v1002", -1817079268),
         new Object[]{System.identityHashCode(RotationManager.get()), RotationManager.class.getClassLoader()}
      );
      if (injectedIntoPlayer()) {
         LOGGER.info(
            S.d(
               "0GTiBhxD6pK1maDujljLYO7hnauaVVjQ9f+4jJCZtKww/YLF3jrlnBgQyBVCwJCN8rW+1oLRUzMxwV4REaXdVOjYnr4otDuB9uQbiq1TYkIV6nqEy1+cwor6p8CMoyAnII4oWhOKjJrKWxAWHU1qWw/9bXCmZlDJY625fCz5OrN0QeHm1RSFKQ==",
               -713674610
            )
         );
      } else {
         LOGGER.warn(
            S.d(
               "QKBre+kuBxYCTG6MEKvrbaMTV5KQ22aH+YjnBXqE2i0rewyRMATCopLW4BAKe/0dY0VexW6S4s3X5ir8ZCFIvc7L1sDWZLApDm2nQJF9WmwZSp4UJvwBLaqgHy2IyQjWT0/IjcIqNGodmdZZxXiRqo9iSZZO9Dn6WprK46BSeW9OeEzr5FgmSl47pXgWPVTA6zPkSQbQ/vpQqDCv4it5Xk328Ay1uvPyV7UBQ4WSPomgqn8mxmM/Z9ZEb8jxtqMYA+QDkGn0QdHv4pEj8l9bQfKBewZV+X5dWI1IeGdPI8xa7yBdBN9XKLLhLi8HeR6y5ZKpkjBmWk8nqXZNiXFN8gBkpR8MFLFbqMS8hxvnogqaJuOsiqdm63xDpr+fhVFjT2i6ileab8Vf+d54Pk1E0n2mD3moTiHZWSriVQZP1PMU0+LrupRH1liqdiexcbKvQ0LcdiTUCHXR95lI6v0EAJ4Q4Pj60BaIBZ2Ul0PYkNDv0/0qGwL4hF+CJJUyLkT/ahRlQ9emvDjoLtxQ8UfIGtXyqQFc0fihWk2GS6D8DkMrI1BJqpb8BCG6vbvmlg0zSdBWuHpWC4YXj5fnoQBsC8UNWdc+fP+zOWJGHaR9L0xzpg5+TNRdqZNx3N+V7Cex7RbMOEFYgmG2z/t4HkCX6n40//0GcCj+cz4c7fgbWgeAy7M69AHmJt0xYBdDll+Vc8hjEV/2Jg5nJiyhqNAiVHNOmKcvJnNXnaStzRHUU/SR4v3JXp3hOBXWsABTauUVsIvRr6TUkhq530e/IHF8mQ==",
               1361540603
            )
         );
         listPendingConfigs();
      }
   }

   public static boolean injectedIntoPlayer() {
      try {
         for (Method var3 : EntityPlayerSP.class.getDeclaredMethods()) {
            if (var3.getName().contains(S.d("olTgb2WwRUDEow74RcOXh686", 815778366))) {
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
            var1.append(var1.length() == 0 ? "" : S.d("L+7gMcCtmE8=", 1010939413)).append(var2.getName());
         }

         boolean var10 = EntityPlayerSP.class.equals(var0.getClass());
         LOGGER.info(
            S.d("ymYyATZjoskkDbR9bUG9Kw2GCZpo6w4ewCVANbvpKTX7EvlGMwIyuif3", 1383467874),
            new Object[]{var1, var10 ? "" : S.d("FPxMIJEoijpVxJdX72zU0mZdhEir3o6q7l0C52bzUtECn1RbVHcPQKRWaXjsdTtpQewCoWf8u8klbWootaogFg==", -703126373)}
         );
         StringBuilder var3 = new StringBuilder();

         try {
            for (Method var7 : EntityPlayerSP.class.getDeclaredMethods()) {
               if (var7.getName().contains(S.d("nkk+2W5saOkJ5czGDR/CPu6I", -2057314019))) {
                  var3.append(var3.length() == 0 ? "" : S.d("ew+/zw==", -1233724542)).append(var7.getName());
               }
            }
         } catch (Throwable var9) {
            var3.append(S.d("x1TMXxu0oB918G48zoX9C5brzSA3Ns+Rs33YAJkVJ70Bnw==", -1721098391));
         }

         LOGGER.info(
            S.d("JY+0EoRSyOgQKDkgakIXMqy+RsZypJpzynTG7r+dn6ACz11bJ7LhlyKO0K3b3VaEj2ZDsTgfXzxn6ujIMPqrSJnHoQISwpGdEl1y3JdWT/M=", -608925927),
            new Object[]{var3.length() == 0 ? S.d("8EyOM0Zj884=", 200618127) : var3}
         );

         try {
            Method var11 = var0.getClass().getMethod(S.d("EmnHwO8a3aqhphCicaASYCsEjhkui9mxXJA=", -1929849433));
            LOGGER.info(
               S.d("qNr9nTHdzeWTeUhN9zQnJcpzygbTuhy9fmKKAwVJRvKVp8t5ZSJKWg==", 1027121001),
               new Object[]{S.d("3gu+GVaHe7sk5SkzW3ZfPCgXfWewRro9RGA=", -1248366152), var11.getDeclaringClass().getName()}
            );
         } catch (Throwable var8) {
            LOGGER.info(
               S.d(
                  "Up6mJyl3HBkRDLUZcFCDxw6Y/5KVF+8vLD4M5xCis/wmplV5d5OMVxmh5QM+e915T41+eAcNbyVzz4gyQED7XqQexIUSHbH1d/vvKqr1CibOMOf9fF5OJKivpVNVUTJJ17YbSov5+wlqEbxT+imLDidf",
                  -2132167403
               ),
               new Object[]{S.d("zkF7me3rHY/1tRZbTCTfQyb2Px8/NduTH8A=", -1854551796)}
            );
         }
      }
   }

   private static void listPendingConfigs() {
      try {
         ClassLoader var0 = launchClassLoader();
         Class var1 = Class.forName(S.d("TnrMmhypgU1xRdjZN6pGG/7OHug+HWGyfWD17Niz5vYwdMynuwfY6zzqcBETD0Tt5Ud1uCZBiknFeGr3KvNZTb+lzH4=", 367438261), true, var0);
         LOGGER.info(S.d("vKkEQ6LZxfdY0Wxi7+uE2rRE0robxfhacTKIcmpeAMI=", -1900824519), new Object[]{sourceOf(var1)});
         Object var2 = var1.getMethod(S.d("imVcL2hxeMQrfvm2q8AGX2R8Www=", 1046585714)).invoke(null);
         StringBuilder var3 = new StringBuilder();

         for (Object var5 : (Iterable)var2) {
            var3.append(var3.length() == 0 ? "" : S.d("gWhP3w==", 380277636))
               .append(var5.getClass().getMethod(S.d("nXk4CNCOTE/HrXHYKTw=", -548394524)).invoke(var5));
         }

         LOGGER.info(
            S.d("PihznEE3St8hWDxhRusqYm7xulVyxbm4wI1MpLzHVc0f2uLN3J3b9/pjnF5CgXsadhcrun5dfDLJBjU2Wqn9GV1x9xSQmEeZ", 1549533055),
            new Object[]{var3.length() == 0 ? S.d("O8mbxnpNsJA=", -1210582657) : var3}
         );
      } catch (Throwable var6) {
         LOGGER.warn(
            S.d("cCSLKOsV8jcltbF/xNJo4Z5Ls6arGV8ob/5EqgHeCQzXML4iwm2v5e7i9/3C8iucdtIzrsNMyzjG9FqS/Zp9c68DKCwyy9a5qK/tu3xlDXc1lq2/AMc=", -1506070422), var6
         );
      }
   }

   private static String sourceOf(Class<?> var0) {
      try {
         return var0.getProtectionDomain().getCodeSource().getLocation()
            + S.d("swggBqnpWXf+H7iDcoqTPvyU", 1997513155)
            + var0.getClassLoader()
            + S.d("hqI=", 1366132081);
      } catch (Throwable var2) {
         return S.d("yN5+5sze/WUWR+sDBihrh84/NsuhKIJvYeXacJp6C9hzpzWM/48=", -678853061);
      }
   }

   private static ClassLoader launchClassLoader() {
      try {
         Object var0 = Class.forName(S.d("auUJSaKCdw0GES6R2t53ZkDDwQalkg3tND1OYC1lldEL1rWVjRI4Orp/yXgQix9uMf8mcmEkxVTpRmZAuQ+qV7jHxR4=", 955686190))
            .getField(S.d("SoDbZ1cQ2u33qNuaAAUU0gW9SeTOxw==", -228258420))
            .get(null);
         if (var0 instanceof ClassLoader) {
            return (ClassLoader)var0;
         }
      } catch (Throwable var1) {
      }

      return MixinProbe.class.getClassLoader();
   }
}
