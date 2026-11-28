package com.snowy.util;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import java.util.Arrays;
import org.lwjgl.opengl.GL11;

public final class GlCache {
   private static boolean ready;
   private static boolean failed;
   private static Field currentState;
   private static Object alphaTest;
   private static Object lighting;
   private static Object blend;
   private static Object depthTest;
   private static Object cullFace;
   private static Object depthState;
   private static Field maskEnabled;
   private static Field activeTextureUnit;
   private static Object[] textureStates;
   private static Field texture2DState;

   private GlCache() {
   }

   public static boolean alphaTest() {
      return read(alphaTest, 3008);
   }

   public static boolean lighting() {
      return read(lighting, 2896);
   }

   public static boolean blend() {
      return read(blend, 3042);
   }

   public static boolean depthTest() {
      return read(depthTest, 2929);
   }

   public static boolean cull() {
      return read(cullFace, 2884);
   }

   public static boolean depthMask() {
      if (init()) {
         try {
            return maskEnabled.getBoolean(depthState);
         } catch (Throwable var1) {
         }
      }

      return GL11.glGetBoolean(2930);
   }

   public static boolean texture2D() {
      if (init()) {
         try {
            int var0 = activeTextureUnit.getInt(null);
            if (var0 >= 0 && var0 < textureStates.length) {
               return currentState.getBoolean(texture2DState.get(textureStates[var0]));
            }
         } catch (Throwable var1) {
         }
      }

      return GL11.glIsEnabled(3553);
   }

   private static boolean read(Object var0, int var1) {
      if (init()) {
         try {
            return currentState.getBoolean(var0);
         } catch (Throwable var3) {
         }
      }

      return GL11.glIsEnabled(var1);
   }

   private static boolean init() {
      if (ready) {
         return true;
      }

      if (failed) {
         return false;
      }

      try {
         Class<bfl> var0 = bfl.class;
         Object var1 = value(
            var0, null, S.d("e7swRCJUTmcevV6GyW0cV91xw5o=", 1669237175), S.d("sBYwgk//3ZjacRJpM3iaw2A3L+eVGPsQNU93lA==", -1643342536), S.d("sek=", 1087661661)
         );
         alphaTest = value(
            var1.getClass(),
            var1,
            S.d("ZxZEjMb6R1Hvee7XNdjVvl71", 1272744258),
            S.d("UuWb/AEycmQhQoMWyDF97kEOUWoYHea7XtJPYQ==", 2032112660),
            S.d("k6w=", -2142718614)
         );
         lighting = value(
            var0,
            null,
            S.d("I034D6yUcIFCe5yJHXl7c8PxUh0NKZVC7dw=", -2000590209),
            S.d("aABWDj2oKVoyv1VPEDjvlBrHPpfmLsA9ScWoCg==", -774664939),
            S.d("gCQ=", -71232904)
         );
         Object var2 = value(
            var0, null, S.d("vYdWet4yikScHuq8KA0DjgMH3sg=", 372214012), S.d("r4EqTf6FPYFRYUUWqJfbJ+06GDfgB+LCsVJw1w==", -446802221), S.d("4IU=", 1963071695)
         );
         blend = value(
            var2.getClass(), var2, S.d("uoLfsU0h4Co5RA==", -632515186), S.d("xF6TaVNy3rZTqimAgdls2p0a7DAxqVzeRHJ+pQ==", 116727390), S.d("Rdg=", 1418181800)
         );
         depthState = value(
            var0, null, S.d("3QLtNqtwihFpdzRJFtSENWAVJ98=", 675152461), S.d("KkYK9H2cnashT3aUlhvqb5c+2GVmAMmNTgO/xA==", -64203262), S.d("gHY=", -1220524643)
         );
         depthTest = value(
            depthState.getClass(),
            depthState,
            S.d("EJLK3CpBKM4B3n0C0W6+JT61", -192473111),
            S.d("V1PjiVS1Dtp9/5r4He9pgx+7M2XuEiqN31/Qxg==", -784951144),
            S.d("BOc=", 1165544517)
         );
         maskEnabled = field(
            depthState.getClass(),
            S.d("gsIKUR9ZDHg10py9jm+OlJFLEhOx4g==", -409057579),
            S.d("d3193FPu0CJpRg6WlHWA7jcP7AWlKI+WAEUZhQ==", 1010022015),
            S.d("E8Y=", -963968646)
         );
         Object var3 = value(
            var0, null, S.d("F1xDYnEGqWrkLz9PKXPZ0C7O", -83787631), S.d("EVq2E5TBTc5mh+Zidk8z7+JNHzit2pogITYLbA==", 1926695908), S.d("NUs=", 741356018)
         );
         cullFace = value(
            var3.getClass(),
            var3,
            S.d("S8TaglMM2ZbraQFCP0K1Aw==", 1567644756),
            S.d("Sz+3AJ5x06FDesLzTgD0P/uIOJ/3SaTk9q0LjA==", 1220826923),
            S.d("x+M=", 65909088)
         );
         activeTextureUnit = field(
            var0,
            S.d("aZP02NFZd86jO3UwkFaGDPGjum6Vj5DNUlHkKrSijMD7aQ==", -2007802026),
            S.d("OsfOaPYwTq4uNTWKUksIkYzFBHPH7usbqKSFAQ==", -2129215954),
            S.d("M/0=", 752278759)
         );
         textureStates = (Object[])value(
            var0,
            null,
            S.d("MdUjxzUBYhmTjwjc79Ttx7LOCSAqJRYL", -1209748790),
            S.d("5DgR1hjbsclvyzSj+DUCcH1kt7T+08bADCZrCQ==", -808068764),
            S.d("nBE=", -648455408)
         );
         texture2DState = field(
            textureStates[0].getClass(),
            S.d("JP1mjx2V+ddmqSgMHz/DeDBxR1fFtzcJf9KTqQ==", 653875185),
            S.d("zAiwc05N+5m5mpjDT0CV9LQTW0cFiinC7Muh2Q==", 1830561283),
            S.d("OYc=", 415992038)
         );
         Class var4 = alphaTest.getClass();
         currentState = field(
            var4, S.d("pPvvwpaz0/cCpnIS7Oo/2jP2coO+B4nU", -499683185), S.d("alIQNZAlXghKtxUK2LJwcLpL1mz024ato04OLg==", 1917034697), S.d("+pw=", 613661182)
         );
         Field var5 = field(
            var4, S.d("JPWRKfnQ76t76ksJuYuhctcvMiw=", -1442656424), S.d("/fSFpBIz+dwczAwqeNOZOgvXJ+ECidDa2BuYAQ==", 2002306474), S.d("Qak=", 651691919)
         );
         boolean var6 = currentState.getType() == boolean.class
            && maskEnabled.getType() == boolean.class
            && activeTextureUnit.getType() == int.class
            && var5.getType() == int.class
            && var5.getInt(alphaTest) == 3008
            && var5.getInt(lighting) == 2896
            && var5.getInt(blend) == 3042
            && var5.getInt(depthTest) == 2929
            && var5.getInt(cullFace) == 2884
            && var5.getInt(texture2DState.get(textureStates[0])) == 3553;
         if (!var6) {
            failed = true;
            return false;
         } else {
            ready = true;
            return true;
         }
      } catch (Throwable var7) {
         failed = true;
         return false;
      }
   }

   private static Object value(Class<?> var0, Object var1, String... var2) throws Exception {
      return field(var0, var2).get(var1);
   }

   private static Field field(Class<?> var0, String... var1) throws NoSuchFieldException {
      for (String var5 : var1) {
         try {
            Field var6 = var0.getDeclaredField(var5);
            var6.setAccessible(true);
            return var6;
         } catch (NoSuchFieldException var7) {
         }
      }

      throw new NoSuchFieldException(var0.getName() + S.d("HGvmpw==", 1740729526) + Arrays.toString(var1));
   }
}
