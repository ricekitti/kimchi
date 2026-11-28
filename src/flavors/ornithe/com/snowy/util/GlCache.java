package com.snowy.util;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import java.util.Arrays;
import net.minecraft.unmapped.C_37925375;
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
         Class<C_37925375> var0 = C_37925375.class;
         Object var1 = value(
            var0, null, S.d("Hu9uPEkNDpJLKbUJJ9hQhvr49eg=", -2017437601), S.d("6zudTn/m82dnfwXfSy7j2pqAYy2um1ItONowWA==", -879998027), S.d("TzI=", 109109948)
         );
         alphaTest = value(
            var1.getClass(),
            var1,
            S.d("cigH77DyKUFdU4jzmi4BpxAV", 1963745440),
            S.d("ODT5LTdEQMdUYvPfBO/b8KNFb4JN+cIpQ6zo7A==", 124830367),
            S.d("fAc=", -817512931)
         );
         lighting = value(
            var0,
            null,
            S.d("kYIqKiUY9e4rJcNSuuTqlf1VUHble2/e/0g=", 1946368442),
            S.d("o98sFi2RshGPTcceyjC9PLaCvcZPssH4nhElmQ==", -1182188422),
            S.d("JJc=", -705284380)
         );
         Object var2 = value(
            var0, null, S.d("cQyzCVOS/M9sP2sjeni2k5IUeik=", -1167670101), S.d("qaaCc8ZXC1xyJqeS7RWeK9xtn5n2J50LAJrYAQ==", 60650916), S.d("Tow=", 1560680203)
         );
         blend = value(
            var2.getClass(), var2, S.d("XVm+djdkUYMBkA==", -183885520), S.d("eL9uiY9Tz1aEBfBPsrLFeIGThu97tgeXXuGRPw==", 1161812948), S.d("qnM=", 338065269)
         );
         depthState = value(
            var0, null, S.d("pIqp9DK5WfxSEy9n+zrDxXbsfFw=", -1554644785), S.d("NS5Bm26fNJKRCmXXzheiMZtZZ7w3AR6zGwgVEQ==", 2101746977), S.d("APc=", -202954990)
         );
         depthTest = value(
            depthState.getClass(),
            depthState,
            S.d("datMP7Pp/xlMNVKOO12kOMr1", -539180607),
            S.d("Kxi0clz4UVhOqRCBtAAsDql8C/5ai8cbCQvZnA==", -660876099),
            S.d("mj8=", -831722635)
         );
         maskEnabled = field(
            depthState.getClass(),
            S.d("097uIsUE9WOFHPbq05Xt3V8gxlaq/A==", -7499237),
            S.d("edKAjop/uOdNMEqLb6UQ94f6suj5P/2TikSo6Q==", 90854354),
            S.d("Jfo=", 1543560855)
         );
         Object var3 = value(
            var0, null, S.d("h7mdQOuPA+BFEgMda5nDxqlx", 1712241617), S.d("M8iP83oDbeEJvsUk9ZXB6DNb3qgmQyNhtvR7Vw==", 1298682198), S.d("c3c=", 1973981971)
         );
         cullFace = value(
            var3.getClass(),
            var3,
            S.d("RSI3LluFls/BSfOiFcnYVA==", -1073802622),
            S.d("b8Pvw3PWm/OmpjPkW3I+ONwKWcMnwNgtyayREA==", -511586627),
            S.d("7ys=", 2060285322)
         );
         activeTextureUnit = field(
            var0,
            S.d("+WEfA4DLzAZIAEmCnvYJdLrB8oO4PQOceYGD65/27YG+Tw==", -1972443471),
            S.d("SPXru/o+Y7OJXWkvvqeLalzPHoV7v/uAiLxhpA==", -748770855),
            S.d("k2w=", 406107123)
         );
         textureStates = (Object[])value(
            var0,
            null,
            S.d("GgFHe8z1LS6ILVuqixhFPEUJHku7FFcw", 1423541976),
            S.d("6whtF0YAFvH8Y5TMM8Kw6GRhmaOE1RWnarMSAA==", 842852734),
            S.d("vKc=", -676316867)
         );
         texture2DState = field(
            textureStates[0].getClass(),
            S.d("l86VFzGmWnHTiImrnpAo3icxXctDrf9/C7B+WA==", -1343248167),
            S.d("D39ehZ1dj5fUqILHzDoI6xw0JGK/SjlBkb9T1A==", 1289706219),
            S.d("muc=", -1908713959)
         );
         Class var4 = alphaTest.getClass();
         currentState = field(
            var4, S.d("hJkamhFTwNqpX0YF0OT+FGjNRJBmbM7r", -2062969872), S.d("xRiEv7/WaAqyZkrwgxB/ZHnAACOqp06hsGboCA==", -772875446), S.d("H1A=", -1321035155)
         );
         Field var5 = field(
            var4, S.d("7kmNvtKXCu1/d4lSsiq0uuftBtg=", 438112588), S.d("eEsbM2ycVchS2dlh0vrQwwBNJNMPCrIUv4xyQA==", -2141384605), S.d("6hk=", -2045274980)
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

      throw new NoSuchFieldException(var0.getName() + S.d("4YWMpw==", 1735436732) + Arrays.toString(var1));
   }
}
