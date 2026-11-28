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
            var0, null, S.d("qstZ8zNYIIozmvvEHsKUKSUJN2Y=", -2095662516), S.d("ktVfg3rPvog+DAsrxiMWnzhuJ7k3PMwJF+UDjA==", -299383248), S.d("sFQ=", -1234444721)
         );
         alphaTest = value(
            var1.getClass(),
            var1,
            S.d("7+wO63tQr/SXvZA/BygkOAdA", -2138051809),
            S.d("5ZJuoSavBPNiocQuAtgjsEASzUd4+fsmRl3dlQ==", 382758095),
            S.d("Rrw=", 1097646840)
         );
         lighting = value(
            var0,
            null,
            S.d("RwJJQDj8TpK2RDM+Fo5buAw03TTdJZfqbPE=", 437033825),
            S.d("21wXT0t0pjAzOU84BY+15oU8k0+ihEOx6njV1g==", 1810501169),
            S.d("6Gw=", 659020942)
         );
         Object var2 = value(
            var0, null, S.d("YuILBtOEV7espbVvo9NhJssTn5U=", 646339376), S.d("tWxBAttcC2itM+lyU6kmvulbz5caSV1NbzI2xQ==", 959101126), S.d("Shk=", -1956942307)
         );
         blend = value(
            var2.getClass(), var2, S.d("xqjNZoRsgi3thg==", 1233534705), S.d("I22GpFwWyvmtMhw+VHlym/RaX+gTfl45uxcBSQ==", 1866155158), S.d("Sdw=", -611137950)
         );
         depthState = value(
            var0, null, S.d("dZusL4ali/q5KEVK8lgys4WnAGc=", -1049133216), S.d("NcCPg3UuSr0BZgGPFq/vgY0vjF5zt7QmEAU2aQ==", -2058549963), S.d("Jng=", 636005504)
         );
         depthTest = value(
            depthState.getClass(),
            depthState,
            S.d("y0qvPYsL4eiDnd5REdtY367Y", -1737488020),
            S.d("3hvSYPA81mA65ewJAo4wz8UpW/PbphugG5oRog==", -313739670),
            S.d("TQk=", 730021947)
         );
         maskEnabled = field(
            depthState.getClass(),
            S.d("CmOgPuULl4AjfNB64eTiY5/QLiKTKg==", 20328737),
            S.d("O4/C53xxeUzJA4iMekwjD9S/YSrxiDfNfOoK0g==", -1903118748),
            S.d("BYs=", -1334678400)
         );
         Object var3 = value(
            var0, null, S.d("4j4R9PxfiCaYf9EgKGCytfdX", 1609887132), S.d("ewrfh/as2dERlxSAGQGetsrJITXQGOFnQLIZaA==", 1345956618), S.d("YBs=", 1415534148)
         );
         cullFace = value(
            var3.getClass(),
            var3,
            S.d("cFNLKU8CraNTHJYzSkIanQ==", 286633700),
            S.d("6saLR0vCiEtquX9V8Vw/aZMkIwQdR1B9NtckwQ==", -938376704),
            S.d("/ac=", -279999757)
         );
         activeTextureUnit = field(
            var0,
            S.d("5Vih2xMwwVn1zsTotsYbvtYpUrW+D+FIj0pe6+eYpJcb6Q==", 82889461),
            S.d("pme+K592MRssrXmVyeFv3v9CDew440Vw4zgPOg==", 1407278132),
            S.d("GaE=", -1386724176)
         );
         textureStates = (Object[])value(
            var0, null, S.d("LkbFOdhE5klTGwUE9kW3yLkOQCaVaYjC", 250924988), S.d("IkdPkgKbzyB1ep8I9SxsVHESXHThhGk/UBeYnA==", 25798404), S.d("rqE=", 545272847)
         );
         texture2DState = field(
            textureStates[0].getClass(),
            S.d("FV+mpnTEvYli/8WbdY5iqDDLLnxPn9nSfxrmLQ==", 100028520),
            S.d("cv2f/BIIcKK3i1KOT/N2vA4TGjwg1nZMJJCk7g==", 1866193070),
            S.d("78I=", 99929237)
         );
         Class var4 = alphaTest.getClass();
         currentState = field(
            var4, S.d("Rm3UfdAx661Hzo/PZLdqZdV6YmJ6uVBr", 507362558), S.d("Nn0+tAsDlQq0fIRtNyYA7Xlgtc3p4+2kIM8n4Q==", 1510165873), S.d("mKo=", 1816500229)
         );
         Field var5 = field(
            var4, S.d("n5vNiOmln8GO9G71O3u3884cB4M=", 1697679255), S.d("j3n1suXtB7/48Lynm7WghcTFw/Ww4543U70UsA==", -1892342640), S.d("iHQ=", -855164689)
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

      throw new NoSuchFieldException(var0.getName() + S.d("XqNO0g==", -692262478) + Arrays.toString(var1));
   }
}
