package com.snowy.util;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class GameMatrices {
   private static final long CHECK_EVERY_NANOS = 2000000000L;
   private static final int MISMATCHES_ALLOWED = 3;
   private static final int FIND_TRIES = 200;
   private static FloatBuffer modelview;
   private static FloatBuffer projection;
   private static IntBuffer viewport;
   private static boolean failed;
   private static int findTries;
   private static int mismatches;
   private static long checkedAt;
   private static final FloatBuffer REAL_MV = BufferUtils.createFloatBuffer(16);
   private static final FloatBuffer REAL_PR = BufferUtils.createFloatBuffer(16);
   private static final IntBuffer REAL_VP = BufferUtils.createIntBuffer(16);

   private GameMatrices() {
   }

   static boolean copyInto(FloatBuffer var0, FloatBuffer var1, IntBuffer var2) {
      if (!failed && find()) {
         long var3 = System.nanoTime();
         if (var3 - checkedAt >= 2000000000L) {
            checkedAt = var3;
            ((Buffer)REAL_MV).clear();
            ((Buffer)REAL_PR).clear();
            ((Buffer)REAL_VP).clear();
            GL11.glGetFloat(2982, REAL_MV);
            GL11.glGetFloat(2983, REAL_PR);
            GL11.glGetInteger(2978, REAL_VP);
            if (!same()) {
               if (++mismatches >= 3) {
                  failed = true;
                  LogManager.getLogger(S.d("g2Szs/GsAm52tXM0", 1902125477))
                     .info(
                        S.d(
                           "BdG16A/Z0WK+1i3tr1XSn+7NkqYfU6ywT0+603P9V5i3nOgOJCnlkOSVeYmYzV7XF9+rtUVCRyvmNteY9+RWgVVU+aKMRkWrMJ5PxF6QDVNusa+/ZtkOWX8pqlcGQIPmesykniyGYyiEXb6LAPEwUDOsqfdcUojjC3FS/fBoD7IQyjS8Jm+TuWvknd95yERIESljrg==",
                           -1052446490
                        )
                     );
               }

               copy(REAL_MV, REAL_PR, REAL_VP, var0, var1, var2);
               return true;
            }
         }

         copy(modelview, projection, viewport, var0, var1, var2);
         return true;
      } else {
         return false;
      }
   }

   private static void copy(FloatBuffer var0, FloatBuffer var1, IntBuffer var2, FloatBuffer var3, FloatBuffer var4, IntBuffer var5) {
      for (int var6 = 0; var6 < 16; var6++) {
         var3.put(var6, var0.get(var6));
         var4.put(var6, var1.get(var6));
         var5.put(var6, var2.get(var6));
      }
   }

   private static boolean same() {
      for (int var0 = 0; var0 < 16; var0++) {
         if (!near(modelview.get(var0), REAL_MV.get(var0))) {
            return false;
         }

         if (var0 != 10 && var0 != 14 && !near(projection.get(var0), REAL_PR.get(var0))) {
            return false;
         }
      }

      for (int var1 = 0; var1 < 4; var1++) {
         if (viewport.get(var1) != REAL_VP.get(var1)) {
            return false;
         }
      }

      return true;
   }

   private static boolean near(float var0, float var1) {
      return Math.abs(var0 - var1) <= 0.001F * Math.max(1.0F, Math.abs(var1));
   }

   private static boolean find() {
      if (modelview != null) {
         return true;
      }

      if (++findTries > 200) {
         failed = true;
         return false;
      }

      try {
         IntBuffer var0 = null;
         FloatBuffer var1 = null;
         FloatBuffer var2 = null;

         for (Field var6 : ActiveRenderInfo.class.getDeclaredFields()) {
            if (Modifier.isStatic(var6.getModifiers())) {
               var6.setAccessible(true);
               Object var7 = var6.get(null);
               if (var7 instanceof IntBuffer && ((IntBuffer)var7).capacity() >= 16) {
                  if (var0 != null) {
                     failed = true;
                     return false;
                  }

                  var0 = (IntBuffer)var7;
               } else if (var7 instanceof FloatBuffer && ((FloatBuffer)var7).capacity() == 16) {
                  if (var1 == null) {
                     var1 = (FloatBuffer)var7;
                  } else {
                     if (var2 != null) {
                        failed = true;
                        return false;
                     }

                     var2 = (FloatBuffer)var7;
                  }
               }
            }
         }

         if (var0 != null && var1 != null && var2 != null) {
            if (isProjection(var1) && isCamera(var2)) {
               projection = var1;
               modelview = var2;
            } else {
               if (!isProjection(var2) || !isCamera(var1)) {
                  return false;
               }

               projection = var2;
               modelview = var1;
            }

            viewport = var0;
            return true;
         } else {
            failed = true;
            return false;
         }
      } catch (Throwable var8) {
         failed = true;
         return false;
      }
   }

   private static boolean isProjection(FloatBuffer var0) {
      return Math.abs(var0.get(11) + 1.0F) < 0.001F && Math.abs(var0.get(15)) < 0.001F && var0.get(0) != 0.0F;
   }

   private static boolean isCamera(FloatBuffer var0) {
      return Math.abs(var0.get(15) - 1.0F) < 0.001F && Math.abs(var0.get(3)) < 0.001F && Math.abs(var0.get(7)) < 0.001F && Math.abs(var0.get(11)) < 0.001F;
   }
}
