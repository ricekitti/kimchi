package com.snowy.util;

import com.snowy.auth.S;
import java.lang.reflect.Field;
import java.util.Arrays;
import net.minecraft.client.renderer.GlStateManager;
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
         Class<GlStateManager> var0 = GlStateManager.class;
         Object var1 = value(
            var0, null, S.d("vBAvsYkUVJFxKxBaIHdznpcf+CQ=", 1887832565), S.d("/94TrVj9NOxZuhKcZ1rKY7R3bv5MHKzhBvdtWw==", -1436307408), S.d("Xy4=", 1894174505)
         );
         alphaTest = value(
            var1.getClass(),
            var1,
            S.d("Jr9Jl+v7EEXCxtPks34P/zlt", -500824101),
            S.d("9sRSW/0PNuLHZz7UFxfeze6c/lY40fLYoBJzfA==", 1478279413),
            S.d("ySU=", -1059528276)
         );
         lighting = value(
            var0,
            null,
            S.d("CLpuUxYmU69fxSSRf64BbZLvLiBOHPeBwns=", -1082516968),
            S.d("1A/QRMeE4afyERQlf5npN/llJHSaxOMlLxz58w==", 575906415),
            S.d("/yc=", 1539727319)
         );
         Object var2 = value(
            var0, null, S.d("j8W/+DO3EiyqMwk42gUyFbz5nMc=", 1796324145), S.d("38NJzuFCjpUquyR7cT9hL29Ys4XDMBYIWlgwZg==", -1812502734), S.d("0gY=", -1610759682)
         );
         blend = value(
            var2.getClass(), var2, S.d("r+ob+QVOb3u3Vg==", -853247151), S.d("JbrlTV4UGbEPnCiiNR1U0cicpL2FTNMGG2ii7w==", -262019616), S.d("7yI=", -637706675)
         );
         depthState = value(
            var0, null, S.d("f2TtypRplYnMZn3sZb7meAcHYWc=", 1151042604), S.d("8LwKJ98rSBhyTDjpVfGE6IWk31o32M2kQLVbIA==", 977118668), S.d("li4=", 17066084)
         );
         depthTest = value(
            depthState.getClass(),
            depthState,
            S.d("ZctznlnGZbYZMSSpiCt5zZ/C", 1134008069),
            S.d("+EqsS4SCGEm1m8s+J5E5lS0xYlFTyu03eLYTow==", 124310840),
            S.d("JtE=", -167988701)
         );
         maskEnabled = field(
            depthState.getClass(),
            S.d("RNONOHXGOlM9SovtUUmcij8+tXmi/Q==", -1359532953),
            S.d("VaSvGDCxd5c3cuwMXPi3dmux00vfsnAoGrXd9Q==", 395092773),
            S.d("yp0=", 774288531)
         );
         Object var3 = value(
            var0, null, S.d("j5RucoCQWm/C2zdy6R01Tfeh", -132456791), S.d("WBgKoJfdyrJkNmxAj7ABUyC4McbxHKXBHtBn7g==", 1191503687), S.d("Fb4=", 530045770)
         );
         cullFace = value(
            var3.getClass(),
            var3,
            S.d("CJ6Ivq1ewLqB3RPG9JLY9Q==", -2000507210),
            S.d("WPILB4bfQBuj9cBL5d8ehpiVgf/Om4uvuZpOvQ==", -497865616),
            S.d("A2k=", 314071561)
         );
         activeTextureUnit = field(
            var0,
            S.d("X1HCHzWo6kw/iANRdkVTpXizavh11r/x/AVCn+Lo9fjcHw==", 1432408522),
            S.d("r0+mrz35Hr/G6Dinzsfh8nJJ++bslLAnznJHfA==", 169582640),
            S.d("OWI=", 31286984)
         );
         textureStates = (Object[])value(
            var0,
            null,
            S.d("ON72uYEpEJfdMa/AzS1+lg6MkaD+57vq", -399565683),
            S.d("Uo1RRJKb3YIi8ayF7dGxw22nV4Zuyah82zMBvg==", -306409519),
            S.d("Ht4=", -991488514)
         );
         texture2DState = field(
            textureStates[0].getClass(),
            S.d("lwJda6fLbGfRl6rqbMN4hLeiPNfpVO1C6kjIlw==", -1223450874),
            S.d("82O/cMymr43NiTyX9/yQ1aEGp/Gf2JJyATagLQ==", 158427139),
            S.d("lVU=", -1948057395)
         );
         Class var4 = alphaTest.getClass();
         currentState = field(
            var4, S.d("HcKrJWr3bTXgtV2zwL7zKAJy2CkvcPV5", 1880874782), S.d("G+lAH8uxyA2xFU9N96UBO+VT0s8YtJ2VMGohUQ==", 571285638), S.d("UKQ=", 1163367581)
         );
         Field var5 = field(
            var4, S.d("I/avOEyAEhER2qhnKXyOY8dnx9M=", 1812279307), S.d("nQb5DoOHEejNgyc83f/p+2XpRN8rcypgmxSLeg==", -1887722650), S.d("gLU=", -433708814)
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

      throw new NoSuchFieldException(var0.getName() + S.d("mxHhNg==", -1755496826) + Arrays.toString(var1));
   }
}
