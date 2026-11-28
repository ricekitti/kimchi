package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.inject.Names;
import io.netty.channel.Channel;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class GameAccess {
   private static Field timerField;
   private static Field partialField;
   private static Method rightClickMethod;
   private static Method leftClickMethod;
   private static Field leftClickCounterField;
   private static Field rightClickDelayField;
   private static Field inWebField;
   private static Field jumpTicksField;
   private static Field potionsField;
   private static Field serverSprintField;
   private static Field currentItemField;
   private static Field hittingField;
   private static Field currentBlockField;
   private static Field damageField;
   private static Field hitDelayField;
   private static Method syncItemMethod;
   private static Field channelField;
   private static Field packetListenerField;
   private static Field layersField;
   private static Field skinMapField;
   private static boolean skinMapLooked;
   private static Field theSlotField;
   private static Field footerField;

   private GameAccess() {
   }

   public static float renderPartialTicks() {
      try {
         ave var0 = ave.A();
         if (timerField == null) {
            timerField = field(ave.class, S.d("IFURuOVMSoO7hw==", 202740803), S.d("PuWXpBRrmZ6AjHK3aNctNVi6rz8Nmrs5PoQ=", -71856252), S.d("3DM=", -1412078561));
         }

         Object var1 = timerField.get(var0);
         if (partialField == null) {
            partialField = field(
               var1.getClass(),
               S.d("SedCs5NSXNfuJdnTbG3YUMIUr3HbA2MDxhta3iAvMTbFlDQD", 1622345707),
               S.d("Wp0yrlG4+gRDhgS0OSwlwMtIesJMkadUzBk=", 28529843),
               S.d("6Bs=", -154147960)
            );
         }

         return partialField.getFloat(var1);
      } catch (Throwable var2) {
         return 1.0F;
      }
   }

   public static void setLeftClickCounter(ave var0, int var1) {
      try {
         if (leftClickCounterField == null) {
            leftClickCounterField = field(
               ave.class,
               S.d("8I1PWR+Jez6GBHWVMB/BjaEM5kdXjq4sRqrXo6KPqFE=", -168305712),
               S.d("1KZmhGglMWQUvZy4B1asHUxuy2PbGzzB4Ok=", 301092499),
               S.d("KCOdlA==", 170745382)
            );
         }

         leftClickCounterField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static int leftClickCounter(ave var0) {
      try {
         if (leftClickCounterField == null) {
            leftClickCounterField = field(
               ave.class,
               S.d("yNdX6vrwzQv/Rqch9UJSsDu4iqZWztnCUFhWBnZu4WE=", 2027670288),
               S.d("yLC5QaM7I0ThvQF9cBMqb3cZ2ugwbAHbp9g=", 1297580608),
               S.d("HGAyxA==", 1850441213)
            );
         }

         return leftClickCounterField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static avl timer(ave var0) {
      try {
         if (timerField == null) {
            timerField = field(ave.class, S.d("Csp/qz3y3iiq7Q==", -381819824), S.d("vGFb6LaR26Jonc8W7L2jQ0IcHqCkRwvqwbk=", -965890330), S.d("fr0=", 533855489));
         }

         return (avl)timerField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static int rightClickDelay(ave var0) {
      try {
         if (rightClickDelayField == null) {
            rightClickDelayField = field(
               ave.class,
               S.d("/UyfW9g1ZZMCG2yBurRsK6W3XNQTU4Pszj2iGx2QqGKoMVRdRnVn2g==", 178185448),
               S.d("HlBEIcDKRbAncqfHmNjGz2yUYl1ts1o31FJ8cA==", 672857528),
               S.d("Bbi1Yg==", 1853937508)
            );
         }

         return rightClickDelayField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setRightClickDelay(ave var0, int var1) {
      try {
         if (rightClickDelayField == null) {
            rightClickDelayField = field(
               ave.class,
               S.d("Qnod/dA2InuZLXHL3SY6EkG40YDHen6wCMWDnJf7VGEnoohFUxTCZQ==", -804688169),
               S.d("Z0mP0Ttx2r7F/9RyaAqHvGRycwOPyX+TOX5JAQ==", 2042906104),
               S.d("/lzKeA==", -1454501626)
            );
         }

         rightClickDelayField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static void rightClickMouse(ave var0) {
      try {
         if (rightClickMethod == null) {
            rightClickMethod = method(
               ave.class,
               S.d("ZBA7GVM5H5o64jTZOzWW9JFQR0EQpFZn6YJA4l+erYqEQOL5wqGymHa720bV7da15M7f3XVZ0MqI6DJw", 2081294959),
               S.d("FfoKyfwqjNXSotcUNF5kXLkRmKfKeDxDyM3CCaCK", -1937444710),
               S.d("hW8IDkm20X7efJ3PCZy3QisJ6/TyQY/lHu2PVQ==", 1009461452),
               S.d("UWeN3Q==", -817999232)
            );
         }

         rightClickMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static void clickMouse(ave var0) {
      try {
         if (leftClickMethod == null) {
            leftClickMethod = method(
               ave.class,
               S.d("MJAhowXZP20a7pnWl2hdr1FHy8OJzQSqecAyrNsA9r63AhKrWzJXsE3EuMKIrzlnzhx4z36AYrai2WCE", 2037879971),
               S.d("RCStcUOqDg87P7ZOQHO3DYB+fLc=", 1759851616),
               S.d("Ti+bSdz9U/h4o0nf/mRDw3qj2bouGt+JtahJLw==", 1661380687),
               S.d("0Neo1g==", 1588008402)
            );
         }

         leftClickMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean isInWeb(pk var0) {
      try {
         if (inWebField == null) {
            inWebField = field(
               pk.class, S.d("WYS0Tu+Md3ZZy3e5XZM=", -2096090673), S.d("vn2D+0Fj/UP/tFj7aI7vqPm22xVp04BWuYs=", 1495119578), S.d("OgA=", 708268622)
            );
         }

         return inWebField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int jumpTicks(pr var0) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               pr.class, S.d("IrEUvsuCGMedkZNuzQRN/PZv", -1703217139), S.d("JfmZ1zFNanOmh0f8SXl6am1xqUGyrgSu3xv9uw==", 1917028515), S.d("evw3sQ==", 314909438)
            );
         }

         return jumpTicksField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setJumpTicks(pr var0, int var1) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               pr.class, S.d("pZotpvx3+NcY8YGvZ0VZPlRh", 876276811), S.d("X0KGE34OB2AOZYOdIOHr3iehGk1QEKAmu2j+6Q==", 2134975985), S.d("KJMZsg==", -1340199512)
            );
         }

         jumpTicksField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Map<Integer, pf> potions(pr var0) {
      try {
         if (potionsField == null) {
            potionsField = field(
               pr.class,
               S.d("tsKcXvUkLL9v7PkLgUH1zVvT6hkmH2zG8MgmcmPAz8k=", 882232294),
               S.d("a0N3mtlF9ZIydUaRPOrBCdy25PyOCcANAniJZQ==", -544001648),
               S.d("A6I=", 17449583)
            );
         }

         return (Map<Integer, pf>)potionsField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean serverSprinting(bew var0) {
      try {
         if (serverSprintField == null) {
            serverSprintField = field(
               bew.class,
               S.d("vP93TzVGru37cejQ6bkqRx+AceJ1eUjZFTdThD0rOeaepA==", -1755422353),
               S.d("Vgexvy6XwnVS/3HqEsoOvwtJ2JN98wgKUXEWAwRI", -2107547401),
               S.d("cIivhQ==", 177331846)
            );
         }

         return serverSprintField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int currentPlayerItem(bda var0) {
      try {
         if (currentItemField == null) {
            currentItemField = field(
               bda.class,
               S.d("MUL8bRwnIi66z2QYLsmaByu+B+TsVevuaTtrsMLYMvWD5A==", 82751848),
               S.d("Nb4PTnuna01vlPcfAjS92XNQMHVg2dTgkWs=", 185990669),
               S.d("Q1E=", 38355014)
            );
         }

         return currentItemField.getInt(var0);
      } catch (Throwable var2) {
         return -1;
      }
   }

   public static void syncHeldItem(bda var0) {
      try {
         if (syncItemMethod == null) {
            syncItemMethod = method(
               bda.class,
               S.d(
                  "TnOY0E2iqJYH1B1Qg8AtRz9x94ojGLzliMuGmH/WQq64xoAnDpCPNS6+VXC6oz9D7B+5icj6oioH+kA4Ta1UvaGoRgJq0Aq4p7FGBAKZKrkEa3nXRvWWtAefs0IczPn9aaJXHLXK",
                  -896950969
               ),
               S.d("hqUksuCuAg13A8M1bRFywhhcxNcsOpPK7DWmTqRQrT/3g8bwtrI=", -975156549),
               S.d("05qWFOWwdVtkeARr59DMBkZIC11Ww2jK", 1249462214),
               S.d("SdY=", 2034174774)
            );
         }

         syncItemMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean hittingBlock(bda var0) {
      try {
         if (hittingField == null) {
            hittingField = field(
               bda.class,
               S.d("WZagzhDk2S0a6X5AeGjpEHpmGrNTWoyhGRUlEg==", 860399472),
               S.d("QmNwvf1XN6VN82297TFd5NfcdQYe3baHf0Y=", -122308226),
               S.d("FS4=", 1274909959)
            );
         }

         return hittingField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static void setHittingBlock(bda var0, boolean var1) {
      try {
         if (hittingField == null) {
            hittingField = field(
               bda.class,
               S.d("TQmNi2kMf6Gso6pxHkScD/HoIsc4jf4wt32zEA==", 786915685),
               S.d("fDeiTJN5+EVThPJUFyToBWaPRWscTeS8Mnc=", 1958424892),
               S.d("dhM=", 1693846410)
            );
         }

         hittingField.setBoolean(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static cj currentBlock(bda var0) {
      try {
         if (currentBlockField == null) {
            currentBlockField = field(
               bda.class,
               S.d("rgKvA6CSSQHQY5DZbZQo/PJilWocMobK", 1957036441),
               S.d("mCu/zrntfj9NCP7zyfkyGIRnARSBOsc3sVMW3w==", 775087560),
               S.d("K8c=", -874450482)
            );
         }

         return (cj)currentBlockField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static float blockDamage(bda var0) {
      try {
         if (damageField == null) {
            damageField = field(
               bda.class,
               S.d("mqW+OFBYY1ds0VcESqB63KR5PoZWC7qzp6fDszHxViY=", -1689307844),
               S.d("2slpfZCC/RJK26Wa+1OUDG1AYqxrrpXF+f4=", 864788756),
               S.d("qHg=", -157289964)
            );
         }

         return damageField.getFloat(var0);
      } catch (Throwable var2) {
         return 0.0F;
      }
   }

   public static void setBlockDamage(bda var0, float var1) {
      try {
         if (damageField == null) {
            damageField = field(
               bda.class,
               S.d("QKWgbkMw/M1aK1IScfJke5tSim828QezI7Bo7Y2UmPw=", 455236813),
               S.d("zM+CmXzGojbyms3/+JA+IGKN6OPuhz1Wzas=", -804614790),
               S.d("MaA=", 2022827153)
            );
         }

         damageField.setFloat(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static int hitDelay(bda var0) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               bda.class,
               S.d("V7bz9YAMaF/PDbjmNciMJ9doT+QrijLS/4M=", -195453857),
               S.d("5HUlpriyKhWc/0UPPunSG0LYXQxu4fUc3s4=", 1506238773),
               S.d("m1k=", -1015118348)
            );
         }

         return hitDelayField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setHitDelay(bda var0, int var1) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               bda.class,
               S.d("JBLMKqJYjVlB386j6Ps17AfuOOPZ1VYe/qk=", -1357961309),
               S.d("As8WVreivxIGOBvxpiyq2EHX4hJJAPphqxM=", 831451911),
               S.d("28w=", 1679475052)
            );
         }

         hitDelayField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Channel channel(ek var0) {
      try {
         if (channelField == null) {
            channelField = field(
               ek.class, S.d("k317dK5RPSPIIkY6a4c=", -1397939284), S.d("Shr2y31spuDM4KaptKicLPQ9406ssMaEz+l1Yw==", -1791190906), S.d("DQU=", -1012428078)
            );
         }

         return (Channel)channelField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean isClientConnection(ek var0) {
      try {
         if (packetListenerField == null) {
            packetListenerField = field(
               ek.class,
               S.d("gRhYNtrJwCv/5r2QFnERqWAt37hqTaa4Mc2HCA==", 1524783251),
               S.d("mgqfToGxPWblu6sVYgzDrHwDfQmeBmdfuitW6Q==", -1355613257),
               S.d("Q8E=", 650112921)
            );
         }

         return packetListenerField.get(var0) instanceof bcy;
      } catch (Throwable var2) {
         return false;
      }
   }

   public static List layers(bjl var0) {
      try {
         if (layersField == null) {
            layersField = field(
               bjl.class,
               S.d("jUlJ7U+3xJDcdMza+d2n/8JapOvPzNTo55jWcA==", 430504790),
               S.d("2CO+gbL+Z2xKLsCcaiiggNAxazgqSeTP7c3q2w==", -1836719841),
               S.d("1AY=", -308103100)
            );
         }

         return (List)layersField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Map<String, bln> skinMap(biu var0) {
      try {
         if (!skinMapLooked) {
            skinMapLooked = true;

            for (Field var4 : biu.class.getDeclaredFields()) {
               if (Map.class.isAssignableFrom(var4.getType())) {
                  var4.setAccessible(true);
                  Object var5 = var4.get(var0);
                  if (var5 instanceof Map && !((Map)var5).isEmpty() && ((Map)var5).keySet().iterator().next() instanceof String) {
                     skinMapField = var4;
                     break;
                  }
               }
            }
         }

         if (skinMapField != null) {
            return (Map<String, bln>)skinMapField.get(var0);
         }
      } catch (Throwable var6) {
      }

      return null;
   }

   public static yg hoveredSlot(ayl var0) {
      try {
         if (theSlotField == null) {
            theSlotField = field(
               ayl.class, S.d("pOa67gtx4UVfEQRmY7Q=", -1093359095), S.d("FXAMc+V8vWZWShZBTgSq4WnRAo6KeMR0xm3hjg==", -932035173), S.d("DO4=", -977071961)
            );
         }

         return (yg)theSlotField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Object tabListFooter(Object var0) {
      try {
         if (footerField == null) {
            footerField = field(
               awh.class, S.d("f3ErbZbepU5UUyaq", 1889888733), S.d("PVD9kYPUXYPlGi0pUsptmtn+IULQ45+9x+b72g==", 1824635854), S.d("cFE=", -475389698)
            );
         }

         return footerField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static void setTabListFooter(Object var0, Object var1) {
      try {
         if (footerField == null) {
            footerField = field(
               awh.class, S.d("oSpRf/N1yDxYj5+1", -1637409537), S.d("DQvOn0ItBO/kiQ3ZNlf28OXWbJM87Vx/C1wiiA==", 301476077), S.d("5sg=", 1050930395)
            );
         }

         footerField.set(var0, var1);
      } catch (Throwable var3) {
      }
   }

   private static Field field(Class<?> var0, String... var1) throws NoSuchFieldException {
      for (String var5 : var1) {
         try {
            Field var6 = var0.getDeclaredField(var5);
            var6.setAccessible(true);
            return var6;
         } catch (NoSuchFieldException var8) {
         }
      }

      String var9 = Names.runtimeField(var1[0]);
      if (var9 != null) {
         try {
            Field var10 = var0.getDeclaredField(var9);
            var10.setAccessible(true);
            return var10;
         } catch (NoSuchFieldException var7) {
         }
      }

      throw new NoSuchFieldException(var0.getName() + S.d("/spvlj1pn7Sh/rWTP9iJfUxvgP4=", -1449837993) + Arrays.toString(var1));
   }

   private static Method method(Class<?> var0, String var1, String... var2) throws NoSuchMethodException {
      for (String var6 : var2) {
         try {
            Method var7 = var0.getDeclaredMethod(var6);
            var7.setAccessible(true);
            return var7;
         } catch (NoSuchMethodException var9) {
         }
      }

      String var10 = Names.runtimeMethod(var1, var2[0], S.d("Rn5tflKC", -848101756));
      if (var10 != null) {
         try {
            Method var11 = var0.getDeclaredMethod(var10);
            var11.setAccessible(true);
            return var11;
         } catch (NoSuchMethodException var8) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + S.d("li0qrUqNvB0BrQHlZvxHYgmSPec=", 1424214913) + Arrays.toString(var2));
   }
}
