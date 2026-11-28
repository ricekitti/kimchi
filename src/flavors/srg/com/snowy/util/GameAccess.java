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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.Slot;
import net.minecraft.network.NetworkManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Timer;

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
         Minecraft var0 = Minecraft.func_71410_x();
         if (timerField == null) {
            timerField = field(
               Minecraft.class, S.d("o3pVAem2xpKr0A==", -603747935), S.d("uE3/OYwJMtrsMKv4FmSC7pK3rL4b0ckPWF4=", 1959908217), S.d("IBA=", -1046561154)
            );
         }

         Object var1 = timerField.get(var0);
         if (partialField == null) {
            partialField = field(
               var1.getClass(),
               S.d("SvNpcGJ8pJF38FlItEpYZdPi9uQZ7lDCFZBCNpf2wX4Bznj9", -1584644262),
               S.d("y4uKFQn8+OsvVC39konuX0ZCgMLf2vjWClQ=", 1799278516),
               S.d("5qc=", 1542622992)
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
               S.d("4Zz80x0D1gU8Siju6JNBzrH6tdNUwWa0qmvQwqi2F+4=", 345983758),
               S.d("Yo+d6XEjbl/ggctl21jeMOipTb7U3XolQK4=", -1594783457),
               S.d("sH6LCg==", 180371961)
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
               S.d("8BSD7tiEmxph1iiyFNxdh++f3KBzu3vIubo188o2p3M=", 1951786490),
               S.d("dnqQNqn/ZENo8Ny1Fhrzz+zgKBnq5jI4zxc=", 367101920),
               S.d("d6OQAw==", -1981973599)
            );
         }

         return leftClickCounterField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static Timer timer(Minecraft var0) {
      try {
         if (timerField == null) {
            timerField = field(
               Minecraft.class, S.d("KOf6tJENDcx6Zw==", -107286829), S.d("PMACnnyzkYrAFUvUIlyxFwtk3RUXE66JsmQ=", 509756499), S.d("oCM=", -668489188)
            );
         }

         return (Timer)timerField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static int rightClickDelay(Minecraft var0) {
      try {
         if (rightClickDelayField == null) {
            rightClickDelayField = field(
               Minecraft.class,
               S.d("AJHcoV1XAS3EZB9M2Qd5Rv4Tme9wimjUBpfVsytER7msBMcSPK345g==", 2047808225),
               S.d("O9lU1+rRdEyzzdadzJmcxQkT4Xbclrck5uk6Nw==", 1938270901),
               S.d("2WIcRw==", -1489723814)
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
               S.d("6fL0bj6kvU0lOdUstxCM0hcrRy+H10yaOg0n0ve+L5A9qX89Ua03Lw==", 210169782),
               S.d("vwHAZCP6s5rcRYuZHHuTCCu625KCXxx3LAkOJw==", -869509069),
               S.d("Jyyh/w==", 889058608)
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
               S.d("kBBAmLu2r2A7vOn5Q40jOnZZuuNPRj8JZ49b22N8ZkxJekBPJ/BiVz3rSDq4XqGGT3uZW39wDojTQ3Y+", 2091617052),
               S.d("jWWqRdLVRYo9OaWi56fYzb67YBCfSV4ghTjiVgMY", -619727337),
               S.d("HZax2Vq0YZmCMCUpvFIXZmT1cyld92RajXHWTQ==", 1926979088),
               S.d("aHm0nQ==", -1232623060)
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
               S.d("fk76B4HCWgF2k+R5brkBDflWCGdBt85CuCtbww6ZBIzkhAtOdAYQxMIqE0YP4AThTG8zA3F4V+966jqs", 66901617),
               S.d("TPXF4hJbZ3bPM5qNIQG1mD4psVo=", -963782915),
               S.d("Oqx/TcgRSL8zAPD7+NoKrr09rxBMRcPeDpCPVA==", 525247786),
               S.d("t67G/A==", 1070072693)
            );
         }

         leftClickMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean isInWeb(Entity var0) {
      try {
         if (inWebField == null) {
            inWebField = field(
               Entity.class, S.d("u8bZsblvGXrJVRffiNQ=", -591544788), S.d("bODh1yncPaxz5wfbVZAq9nX20TL3t876rvE=", 569864095), S.d("QZA=", -1786102079)
            );
         }

         return inWebField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int jumpTicks(EntityLivingBase var0) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               EntityLivingBase.class,
               S.d("XQF/ui+yggbd81kj+PaVyYUv", 1664265849),
               S.d("HzumRHebQBULxD4bzw8MXq2Mmzol77pevtrdow==", 336940685),
               S.d("l5EMBA==", -287410668)
            );
         }

         return jumpTicksField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setJumpTicks(EntityLivingBase var0, int var1) {
      try {
         if (jumpTicksField == null) {
            jumpTicksField = field(
               EntityLivingBase.class,
               S.d("lFRyBVy4jmi01OQlQzdEkeMP", -551010251),
               S.d("AskpIBF76hWlwcRSZ8nXIUBSSxIsS7/kHJiNyg==", -525745),
               S.d("JjD6hA==", 190026234)
            );
         }

         jumpTicksField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Map<Integer, PotionEffect> potions(EntityLivingBase var0) {
      try {
         if (potionsField == null) {
            potionsField = field(
               EntityLivingBase.class,
               S.d("qAA4ZGNNnZ8lG8U3PEmbB4MptagFbAa/pieko/CngH4=", -224673548),
               S.d("KY7g3GVIMQ2GoIH+iNg/QKiOpPrz4bO3DvFB6A==", 985160667),
               S.d("aGk=", -864591365)
            );
         }

         return (Map<Integer, PotionEffect>)potionsField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean serverSprinting(EntityPlayerSP var0) {
      try {
         if (serverSprintField == null) {
            serverSprintField = field(
               EntityPlayerSP.class,
               S.d("My63eOwzwaFfgfW5+5KY3qWv99AI2/3AMunFJU8h2pqiOQ==", -1046509586),
               S.d("JwZOKs3UHFXDGU9vOn3CPIQftoIl094XpmseW60q", -1573886657),
               S.d("9v+qqg==", 1262465811)
            );
         }

         return serverSprintField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static int currentPlayerItem(PlayerControllerMP var0) {
      try {
         if (currentItemField == null) {
            currentItemField = field(
               PlayerControllerMP.class,
               S.d("5jezeYaeUa2yRVbBU4+x33n9lqqSj7i4BKF15vJQNCAQHg==", 1759114992),
               S.d("yXNUztZ07Lbal+QzjvEsoO7k43+ZSQeRlJE=", 622401329),
               S.d("QaI=", -1924886915)
            );
         }

         return currentItemField.getInt(var0);
      } catch (Throwable var2) {
         return -1;
      }
   }

   public static void syncHeldItem(PlayerControllerMP var0) {
      try {
         if (syncItemMethod == null) {
            syncItemMethod = method(
               PlayerControllerMP.class,
               S.d(
                  "m/Kk9iWIuebd1xOhz41WIaNv+0YYwrDrAHPLtio9vn54V53FOtU8DIRELZLnlR2O7XFgISrONL7ikxs8sgRr0NdJMnCluCkHEKZ0vMcWkwyop5Ccmnir3BA7Ru5Rv22Fm8+aGy1K",
                  370881945
               ),
               S.d("S+9q/l/XjdygEXNiUMYg5TZzptyiQH2SmQICbyPY9GTf8mRtk3A=", -1819643947),
               S.d("q5ZUTl4mjK9QsR4D/2TTOe2GIzjRAWRn", -605327543),
               S.d("6Ic=", -310823641)
            );
         }

         syncItemMethod.invoke(var0);
      } catch (Throwable var2) {
      }
   }

   public static boolean hittingBlock(PlayerControllerMP var0) {
      try {
         if (hittingField == null) {
            hittingField = field(
               PlayerControllerMP.class,
               S.d("3potK3NSDIvbxPJHSOBkticG5VMAko98hes0fw==", 1322787356),
               S.d("9DI/M8yExMSZTsb2FZw/h0OAClwmPJN5u/A=", -665264244),
               S.d("UEo=", 480218416)
            );
         }

         return hittingField.getBoolean(var0);
      } catch (Throwable var2) {
         return false;
      }
   }

   public static void setHittingBlock(PlayerControllerMP var0, boolean var1) {
      try {
         if (hittingField == null) {
            hittingField = field(
               PlayerControllerMP.class,
               S.d("nSUeelFY+R7IFVHDMb27d5xqmPdM6EkHiDTenA==", 1387550533),
               S.d("kexWziNGvcEWjShIIcW6G1wQOBlltZ+MEoY=", -1648657396),
               S.d("T7A=", -1015785361)
            );
         }

         hittingField.setBoolean(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static BlockPos currentBlock(PlayerControllerMP var0) {
      try {
         if (currentBlockField == null) {
            currentBlockField = field(
               PlayerControllerMP.class,
               S.d("kzxNybf9F5lS+DPFbtRpeJzrg8KDK1NS", 633722694),
               S.d("5PQoLtvZZTn6c54bU5z0oVnxmsftlSOFNjXv0A==", 1432721239),
               S.d("huA=", 1609206456)
            );
         }

         return (BlockPos)currentBlockField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static float blockDamage(PlayerControllerMP var0) {
      try {
         if (damageField == null) {
            damageField = field(
               PlayerControllerMP.class,
               S.d("qHF/PQwi0LkeaTGCo6GPeBqY2rjIv+JEDBfcpINFdGo=", -1824194596),
               S.d("RSsUEHFZ6ZQCzYellLeslGPY0JdbBl+0eSM=", 1527317641),
               S.d("zCM=", 792421753)
            );
         }

         return damageField.getFloat(var0);
      } catch (Throwable var2) {
         return 0.0F;
      }
   }

   public static void setBlockDamage(PlayerControllerMP var0, float var1) {
      try {
         if (damageField == null) {
            damageField = field(
               PlayerControllerMP.class,
               S.d("w3udOoOCDKUHrpqHYMZielBsxf3GPcwWFwu5WgMu+7o=", -1800161897),
               S.d("8iXeu3gkBpi1dRO+ZGayYVcYwbMzmRMz/Oc=", -1412082189),
               S.d("DXo=", 539738882)
            );
         }

         damageField.setFloat(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static int hitDelay(PlayerControllerMP var0) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               PlayerControllerMP.class,
               S.d("yQ324jY9bjpvmluiY4rwaCSmNlAxIkSW/rs=", -409004351),
               S.d("IZPjKuoco+K2fx3+7aDJPlJmVvxD50xcsGo=", -1818734107),
               S.d("tzc=", -1004423778)
            );
         }

         return hitDelayField.getInt(var0);
      } catch (Throwable var2) {
         return 0;
      }
   }

   public static void setHitDelay(PlayerControllerMP var0, int var1) {
      try {
         if (hitDelayField == null) {
            hitDelayField = field(
               PlayerControllerMP.class,
               S.d("bp9+b0qMlJGmv13V8V8eXo+weX0Oi8P+qMM=", 211145090),
               S.d("lCUno9jiWz4pEHlG7Ij+c1O5B8nWMPPhraA=", -707752213),
               S.d("NqQ=", -408078991)
            );
         }

         hitDelayField.setInt(var0, var1);
      } catch (Throwable var3) {
      }
   }

   public static Channel channel(NetworkManager var0) {
      try {
         if (channelField == null) {
            channelField = field(
               NetworkManager.class,
               S.d("sFDkOJWupcoHgEjXJSs=", 1167151313),
               S.d("nD0vWLurEYJSJN4MBgOdjNeuEhg3mI0Mvfb6Lg==", -886275954),
               S.d("SCE=", -320839624)
            );
         }

         return (Channel)channelField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static boolean isClientConnection(NetworkManager var0) {
      try {
         if (packetListenerField == null) {
            packetListenerField = field(
               NetworkManager.class,
               S.d("Ej5FTdKC7kRJb6pnJsFY9OpDiOxfj7w5JPg8uA==", 2146509493),
               S.d("UxGNPOP3vnMsptIUU9JALqlJKjMEx6VV3+iLZg==", -2142491374),
               S.d("QEg=", -444739945)
            );
         }

         return packetListenerField.get(var0) instanceof NetHandlerPlayClient;
      } catch (Throwable var2) {
         return false;
      }
   }

   public static List layers(RendererLivingEntity var0) {
      try {
         if (layersField == null) {
            layersField = field(
               RendererLivingEntity.class,
               S.d("vJ9pGo0ZONDz0hFvpHucnbkt8qyYcSZ5oXWOXg==", 273778066),
               S.d("2U2veVVirde5iTnZ7mxBvOKxv7Jqrze5GXui7g==", -694853082),
               S.d("iC8=", -799677381)
            );
         }

         return (List)layersField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Map<String, RenderPlayer> skinMap(RenderManager var0) {
      try {
         if (!skinMapLooked) {
            skinMapLooked = true;

            for (Field var4 : RenderManager.class.getDeclaredFields()) {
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
            return (Map<String, RenderPlayer>)skinMapField.get(var0);
         }
      } catch (Throwable var6) {
      }

      return null;
   }

   public static Slot hoveredSlot(GuiContainer var0) {
      try {
         if (theSlotField == null) {
            theSlotField = field(
               GuiContainer.class,
               S.d("1XshuV9eABToqf2snho=", 1174705006),
               S.d("UeHD98B9USlt0hWXMee5YZDou3vOxv2Hkqyj8Q==", 1897536244),
               S.d("NG0=", -467264307)
            );
         }

         return (Slot)theSlotField.get(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   public static Object tabListFooter(Object var0) {
      try {
         if (footerField == null) {
            footerField = field(
               GuiPlayerTabOverlay.class,
               S.d("/M65F7ksUF8P2Sac", 1066216830),
               S.d("3Jb1JLtY4G+WZWzKVCU+wCS5AoNifqj1h4lYRg==", -1900056842),
               S.d("fJE=", 743225352)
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
               GuiPlayerTabOverlay.class,
               S.d("mvTVmhWOYuJZeuJe", -1673180137),
               S.d("7Mz3tAgFqm1MoCUVIywZynjHnPlCgxX/UfpK8w==", -2077461846),
               S.d("y1Q=", -1900318950)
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

      throw new NoSuchFieldException(var0.getName() + S.d("pOtuHsZysYy79QRj7mqTXxIQncw=", 2099925265) + Arrays.toString(var1));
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

      String var10 = Names.runtimeMethod(var1, var2[0], S.d("BW07/K98", 1501844200));
      if (var10 != null) {
         try {
            Method var11 = var0.getDeclaredMethod(var10);
            var11.setAccessible(true);
            return var11;
         } catch (NoSuchMethodException var8) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + S.d("ryQ3xfXFdzEzPYg6cbFIHimVgXg=", -496503380) + Arrays.toString(var2));
   }
}
