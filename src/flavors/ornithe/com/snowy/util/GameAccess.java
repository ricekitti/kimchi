package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.inject.Names;
import io.netty.channel.Channel;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_05587068;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_16311865;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_34267874;
import net.minecraft.unmapped.C_34859172;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71252617;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_82837181;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_88014908;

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
         Minecraft var0 = Minecraft.m_20213497();
         if (timerField == null) {
            timerField = field(
               Minecraft.class, S.d("MqyrIYxI1pU6kQ==", 1888658303), S.d("n7d+pSy89fECQirFMP1UsftSD5sqQpHooJI=", 897985277), S.d("Cz0=", 1625875773)
            );
         }

         Object var1 = timerField.get(var0);
         if (partialField == null) {
            partialField = field(
               var1.getClass(),
               S.d("aPFlUCpOZj1fMa76omYyhr2/znMSXT1hvxQcy+JK3Lg3iSXe", -1984760781),
               S.d("+M/Qoev/sJKhc8B91ZpEpsVK2Z0+ftBfSjY=", 528761720),
               S.d("hQU=", -844581077)
            );
         }

         return partialField.getFloat(var1);
      } catch (Throwable var2) {
         return 1.0F;
      }
   }

   public static void setLeftClickCounter(Minecraft var0, int var1) {
      try {
         if (leftClickCounterField == null) {
            leftClickCounterField = field(
               Minecraft.class,
               S.d("6avh1pS5CNwuFalofg1Vaws0iTyeYpV+s1ihz2ASd+w=", 299008188),
               S.d("REKGY7pd/ARBHTXST2PR5DeYd7zfqyHAlsc=", -1339023721),
               S.d("2IePdQ==", 1236852449)
            );
         }

         leftClickCounterField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static int leftClickCounter(Minecraft var0) {
      try {
         if (leftClickCounterField == null) {
            leftClickCounterField = field(
               Minecraft.class,
               S.d("G9iOioyDxRlbC02DCWbZKu+74VxqnIkFCm29BpVMA1g=", 1746292952),
               S.d("bA+22uNi4Vi1bNQkHRh0mgoGtXdwOoT0584=", -750113066),
               S.d("H+nLBg==", -622362114)
            );
         }

         return leftClickCounterField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static C_82837181 timer(Minecraft var0) {
      try {
         if (timerField == null) {
            timerField = field(
               Minecraft.class, S.d("UBpNOv9TXByDOw==", 70090211), S.d("7tPYafMIMNhA0vkn2iiGH+nmvsZ/XfnkpS0=", 1410654591), S.d("E7I=", 1039887598)
            );
         }

         return (C_82837181)timerField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static int rightClickDelay(Minecraft var0) {
      try {
         if (rightClickDelayField == null) {
            rightClickDelayField = field(
               Minecraft.class,
               S.d("4pK5u4/AZ0OtUfnTBOt1XlinBuhM32gGWs7csDp3gu7wSOVdbXP59g==", 1368930092),
               S.d("PH6HE4U1JfvilIjO/sm2UjTTnjXpjlM1D4v+6w==", 885781189),
               S.d("RQVjqg==", -1529036251)
            );
         }

         return rightClickDelayField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setRightClickDelay(Minecraft var0, int var1) {
      try {
         if (rightClickDelayField == null) {
            rightClickDelayField = field(
               Minecraft.class,
               S.d("pZZNCz/fd1FIhtTz8gmsUJwBhfSa31oULgnEktwv4lrFTLtyXIV7cA==", -2094155650),
               S.d("TvP/jQO1G3GjBSepbIb+5vjtobwBw/hfTfVFWw==", 511991264),
               S.d("wCdMXA==", 517142380)
            );
         }

         rightClickDelayField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static void rightClickMouse(Minecraft var0) {
      try {
         if (rightClickMethod == null) {
            rightClickMethod = method(
               Minecraft.class,
               S.d("5khdD0wCP2n7RxV9ymwO15rDsPIn3ImMi37t4QRUW1ZxJEtSgU0zk0P+Aowern0NqsYJlNjQuh9hpEy7", 841081990),
               S.d("iWyxQJ0Kxpapy7QZIGevr66a2vOebQNL6EDiA0ua", -165686725),
               S.d("tRswyh3T1x01bQX88lOAumhtGenyTEOAMS3gCw==", -1513157850),
               S.d("DgXVTw==", -949739739)
            );
         }

         rightClickMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static void clickMouse(Minecraft var0) {
      try {
         if (leftClickMethod == null) {
            leftClickMethod = method(
               Minecraft.class,
               S.d("83hBMQyciV3FZalKxALFIiuLN6OMGB+Z2t1gx5IJp12kb2ry9VAkg7XG684b+7HnpnWqxfFewQCSHtTw", -932586607),
               S.d("OXN20WkGMiPRQKE95CrSBXWk/KI=", 1328648054),
               S.d("9Snj56OsbQphfGXlD5psNOFsSjEK7/r9g2XNZA==", -1868936983),
               S.d("VF1ThA==", -111632222)
            );
         }

         leftClickMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean isInWeb(C_42232651 var0) {
      try {
         if (inWebField == null) {
            inWebField = field(
               C_42232651.class, S.d("u3nlLlU/PsufksL2eF0=", -1412073705), S.d("XSCw+MXyg9eQTcJqo3YYW4+dqnRepjPX3IE=", 529456580), S.d("xs8=", 1162672844)
            );
         }

         return inWebField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int jumpTicks(C_74425583 var0) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               C_74425583.class,
               S.d("rGAONb0effAf6tA1f3bPAvd0", 302660674),
               S.d("50rRpAxvL0IJdQHrKOLXAbSDL91ErCFsxrLQeA==", -2026117442),
               S.d("iRBaiw==", -770384671)
            );
         }

         return jumpTicksField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setJumpTicks(C_74425583 var0, int var1) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               C_74425583.class,
               S.d("/q5G0kxwOP36qLKZryA68xw0", -1265517511),
               S.d("MpXc2XajMq/6oGk+Hjrrotq038Xn6RQKb4CN6A==", 1473102485),
               S.d("QgOuTQ==", -857696197)
            );
         }

         jumpTicksField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Map<Integer, C_30281404> potions(C_74425583 var0) {
      try {
         if (potionsField == null) {
            potionsField = field(
               C_74425583.class,
               S.d("0TdoflQqAuAcaVSmpTe8L0Z+zsZiwlK8GZ9EZP2ImuM=", 777269969),
               S.d("qDuVuoHtQnx2YK1LY9UYadNSRp1g0wIUUf4tcg==", 35457977),
               S.d("uOk=", -1431240929)
            );
         }

         return (Map<Integer, C_30281404>)potionsField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean serverSprinting(C_57778754 var0) {
      try {
         if (serverSprintField == null) {
            serverSprintField = field(
               C_57778754.class,
               S.d("+9LrZ0BLAXOfbazdbdi9g6jqmPTeqVXXpyJ7O/40hocu7A==", -51624768),
               S.d("HKprgSOCXuAP1frPQFi3vbmgh1BfScNnSlQiINW5", 455212615),
               S.d("gt1oTg==", -1034266746)
            );
         }

         return serverSprintField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int currentPlayerItem(C_34267874 var0) {
      try {
         if (currentItemField == null) {
            currentItemField = field(
               C_34267874.class,
               S.d("TvnkGuti5bE16W5Zg6ietByrsFgMugm9/dMSQjlT7hmpzA==", 820382554),
               S.d("O4d5WN+q+QIMo7N8FfL3hyINbMUh170VTPs=", 2070208946),
               S.d("woI=", 2036009802)
            );
         }

         return currentItemField.getInt(var0);
      } catch (Throwable var2) {
         return -1;
      }
   }

   public static void syncHeldItem(C_34267874 var0) {
      try {
         if (syncItemMethod == null) {
            syncItemMethod = method(
               C_34267874.class,
               S.d(
                  "SsdFQC9cXKYeDV+zSZ7L/vT2dGAj69byGlQAVebdGauYz2qnwGSM7lEFHAcPzpx1dTYoDg5NwOEpP+F4CRG64TPt8DkJe4UBPDQG7dq/Bb+VwQfo5WZU+MFD4BZf0PMj4+eSFPeU",
                  1074052958
               ),
               S.d("/tyng2LUb98oq+HDgAWIS1lV33c1dqOLgC4xKZQyst29vZQ8F1E=", -1100853759),
               S.d("ddetP7Px9MmOgTdTmHESutMirX2e7b7a", -756586338),
               S.d("zJI=", 1670589974)
            );
         }

         syncItemMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean hittingBlock(C_34267874 var0) {
      try {
         if (hittingField == null) {
            hittingField = field(
               C_34267874.class,
               S.d("tpqDilWhat3PW69dBiVCOkYmw1x6uMheWslqxg==", -1482055783),
               S.d("u+89aVqSRFZZucsTQBzIxFY1hnSJIawallk=", 852994699),
               S.d("hE8=", -568219027)
            );
         }

         return hittingField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static void setHittingBlock(C_34267874 var0, boolean var1) {
      try {
         if (hittingField == null) {
            hittingField = field(
               C_34267874.class,
               S.d("svRo6z+qviWha2fGiy5KWsR6c4vNgG5Ry4VQ5A==", 379906112),
               S.d("M2XlxRbdLnBgdKZT5opxJ6LYENRth58sov8=", -1872742019),
               S.d("5LU=", -1231903499)
            );
         }

         hittingField.setBoolean(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static C_32594356 currentBlock(C_34267874 var0) {
      try {
         if (currentBlockField == null) {
            currentBlockField = field(
               C_34267874.class,
               S.d("7CmJPTu7PdzJnF9QvPlyYOiNy6Lhd/IF", 926523863),
               S.d("Zi63XncsrM9Wn2ORoxqOEFGLHoE6UVPEbRUUFQ==", -810304484),
               S.d("Cs0=", 836963537)
            );
         }

         return (C_32594356)currentBlockField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static float blockDamage(C_34267874 var0) {
      try {
         if (damageField == null) {
            damageField = field(
               C_34267874.class,
               S.d("elQ10NHZ5eR9Taco/936IZsgUcMCbMeIIBH6eXdc0Bo=", 1982889412),
               S.d("UJ6J6L0bCL4KsqlvPVylCqq32ib2f+LZ2Xg=", 221444373),
               S.d("NTo=", 947245666)
            );
         }

         return damageField.getFloat(var0);
      } catch (Throwable var2) {
         return 0.0F;
      }
   }

   public static void setBlockDamage(C_34267874 var0, float var1) {
      try {
         if (damageField == null) {
            damageField = field(
               C_34267874.class,
               S.d("53AZ3bEGnIa8PX8hZpNk6oETlpT2AmTRgcktnzqIlmg=", -1779648849),
               S.d("mdx0LOtfMWoD8VoBu87/1xCIZ2ItCINh+M4=", 1523354186),
               S.d("Zf0=", -1556433190)
            );
         }

         damageField.setFloat(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static int hitDelay(C_34267874 var0) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               C_34267874.class,
               S.d("EXfKWEC8k0TnS+CMZ+xIorlcweXsIEoYG5s=", -1598040561),
               S.d("1RZIVGdK5Sg/OyAdB1viaga1hllBmK0g8hA=", 780364190),
               S.d("pbM=", -529248985)
            );
         }

         return hitDelayField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setHitDelay(C_34267874 var0, int var1) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               C_34267874.class,
               S.d("eoT9kjOcokn4OXLdRxmw9+d+FJSmjeDI3rs=", -3389821),
               S.d("KWnhboioyLlKKvbHKE3z2p9YyX/4znLLVHo=", 2123901576),
               S.d("Sw8=", -1040493857)
            );
         }

         hitDelayField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Channel channel(C_05587068 var0) {
      try {
         if (channelField == null) {
            channelField = field(
               C_05587068.class, S.d("qwdHhvoFpUn7fm4OOHI=", -73002222), S.d("Ff/ztL9qyxFdGmnP0Y/8L9J4TdeaHSMWfnLv1A==", -517845108), S.d("UAo=", 449110021)
            );
         }

         return (Channel)channelField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean isClientConnection(C_05587068 var0) {
      try {
         if (packetListenerField == null) {
            packetListenerField = field(
               C_05587068.class,
               S.d("pKOebu5/khAlvrtPXhWBgjOQ4l8CruU6I5Ii1Q==", 1898545415),
               S.d("4bihxJWxmcqyWgYpIi7QeH2zp9DF2eQurqNAyA==", 1620449241),
               S.d("1SQ=", -862384058)
            );
         }

         return packetListenerField.get(var0) instanceof C_88014908;
      } catch (Throwable var2) {
         return false;
      }
   }

   public static List layers(C_71252617 var0) {
      try {
         if (layersField == null) {
            layersField = field(
               C_71252617.class,
               S.d("awuMeWYtjaqiAP6pcFs+QKwD657FSB4wmbIrzQ==", 823790124),
               S.d("flaiZPXxH9vxBQsxQO/RbweLM7FsCaH2DLRJzQ==", 1908809677),
               S.d("qrs=", 540178342)
            );
         }

         return (List)layersField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Map<String, C_34859172> skinMap(C_32232284 var0) {
      try {
         if (!skinMapLooked) {
            skinMapLooked = true;

            for (Field var4 : C_32232284.class.getDeclaredFields()) {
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
            return (Map<String, C_34859172>)skinMapField.get(var0);
         }
      } catch (Throwable var6) {
      }

      return null;
   }

   public static C_12356698 hoveredSlot(C_87711245 var0) {
      try {
         if (theSlotField == null) {
            theSlotField = field(
               C_87711245.class, S.d("wRxsGesQsaPXY9VVukk=", -691064890), S.d("0mmD3bApRmBn+K8m7EabT+KUf3uIVFU+MGltKw==", -939238148), S.d("QOU=", -1214898907)
            );
         }

         return (C_12356698)theSlotField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Object tabListFooter(Object var0) {
      try {
         if (footerField == null) {
            footerField = field(
               C_16311865.class, S.d("7WDm/3F5N9La5SP3", -1617006461), S.d("ciJLzwRChdFf08FdwedLaSuvnTgw5zus5bXVnw==", -1649591520), S.d("zbU=", -467258388)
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
               C_16311865.class, S.d("k99QNU9CrNnZn1Bp", 1340181389), S.d("SF7jdzgvNNdR9v5z9r+XUHZeLIHwFXSXOUKvQQ==", 1667348511), S.d("0Qg=", 1531658709)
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

      throw new NoSuchFieldException(var0.getName() + S.d("2S9YwfbwgVqlY19uXjw2DEhSeQk=", -1315215533) + Arrays.toString(var1));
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

      String var10 = Names.runtimeMethod(var1, var2[0], S.d("KsJhd3db", 1430082981));
      if (var10 != null) {
         try {
            Method var11 = var0.getDeclaredMethod(var10);
            var11.setAccessible(true);
            return var11;
         } catch (NoSuchMethodException var8) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + S.d("D70+j4l4QhEEqZNa4GAdUkiLs1M=", -133109294) + Arrays.toString(var2));
   }
}
