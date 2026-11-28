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
         Minecraft var0 = Minecraft.getMinecraft();
         if (timerField == null) {
            timerField = field(
               Minecraft.class, S.d("nLiuyVUjIgZQ7g==", -349140046), S.d("d+Zuua33xSXxC2ke6y5o/5D2LOi/vQ0fj04=", -66765626), S.d("R4M=", 102352984)
            );
         }

         Object var1 = timerField.get(var0);
         if (partialField == null) {
            partialField = field(
               var1.getClass(),
               S.d("ldgA1LaAEeCilWnk31WQtBbDrz8r41OVGoqVvA5Dk/T9h1qU", 767552226),
               S.d("ZqOszrwLfAUCB1H4L+aoPMBDvhWH7sABBiY=", -531721081),
               S.d("pnE=", 748921823)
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
               S.d("B3GNdR3RyMM89jtAz9A781nCZvl+zHqX00S8g7d+mik=", 980593909),
               S.d("7pWHWNiOEoYh6RVDoKPUMV9B75SYkegVBBU=", 238354609),
               S.d("GUaeQQ==", 753043029)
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
               S.d("hAfn2KM6kk4qP4XYdnsVDlXf85ClJCtT5pfGQmYT5tg=", 1092249042),
               S.d("gckFfUsKlZO5qv/kyzzrYAaLZ8cPsY9020E=", -1043369089),
               S.d("RDxMEA==", 1624084236)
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
               Minecraft.class, S.d("h0RwYuiVTHcuiw==", 115655451), S.d("VqwFMhv/vWoFL0z//Zi1iDQv1DKgiujX8Bw=", -45115757), S.d("p3o=", -1490698621)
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
               S.d("MrkaYYhd1pc4rX8DF4phGXgGIbnU+OlRUX8khAnyZwBMB8ShcDEFYQ==", -1802312711),
               S.d("04sB9g4lbzsM/L5hzXcz2rh1cglZlsljHyr8sw==", -2092175428),
               S.d("gStoZg==", 1634719434)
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
               S.d("9nMm3NSfhcIwKCjgXPKI9BjUWubXjGJjVk7AGRZp5p7ud1Qrvfm9yQ==", -320238932),
               S.d("PWeExVDx2C+ezT4sprptNJsm5CxjprlVZx5vyg==", -1917527590),
               S.d("zeFdaw==", 968807937)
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
               S.d("Rrbgqo5hzEoJKn80cKgizyIa3H8QEPUoCBPMoH7yXP/EbMrQD4PSBFuhnaaQ9mmhqzbwSX9itKfigQup", 23799679),
               S.d("mHs3kkCwOSgopffWWvLlKEZVCejk9oGYTKSWW33K", 894896741),
               S.d("H5SrNGNGoLM3AiCNj43hxvnnVgxZ1DkdORH+6A==", 1535226955),
               S.d("dwA/xw==", -621550876)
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
               S.d("0D6n02lVIfRQXgzcX+KvFRKviciIHTohKyfyA98kRW00Yl8YW8d0DlExZ+uGs4+A8Nem/gP0dohBE7h1", 901694737),
               S.d("FKeQGsQTjVic6TezKQhB6VWC7Q4=", 1410078658),
               S.d("3GeFZg8BZXUKX7cLO3bBKEhIKTGGVspW9R29Ig==", -918653394),
               S.d("RX+2kA==", -325860085)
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
               Entity.class, S.d("RdVpDx+Gz3OCWvVvlNQ=", 1326267756), S.d("wnfWewfDfB3S264Iwo3Qn41B28hEMWTTBBk=", 2041340064), S.d("sdY=", 1541801219)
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
               S.d("3dHrW6NtxsNK7U8TF4K+DyS4", -154603630),
               S.d("I5+qKtVY8I/kOeo9b3hxKzsaamMHctnz7jy/ZQ==", 1885681018),
               S.d("sSePZQ==", 1482273034)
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
               S.d("i1Dod8wW/ngEvIZvy2VsMEfj", 946253180),
               S.d("jMpbjABm1GQ4DtPB6Qx9B4/G5ysf3VLWHLRefA==", 1644037389),
               S.d("L3W3EQ==", 757764569)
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
               S.d("WiQ7i7KiTwxbENKQ9ldr9CtBya+105vwZpKCj2UcYQw=", 2021392350),
               S.d("tu/p3W0aGDCrS6IAgVLMEGCwo+4v8UNd9G813Q==", -681910960),
               S.d("hKc=", 451505868)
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
               S.d("jr3QQlW/WcUZQbFPJBlbWj/TUeT7JQQigAYGQC4IFXLKXw==", 916256463),
               S.d("zQImYT2uqmxpRU8UBBue2ne6+c4uHMKIb/aDiS9f", 2129338799),
               S.d("RJGs+w==", -38590897)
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
               S.d("20wqaTBElNBx5CQ8uLT1nDS5Gd0PXrsa8OD1hgWskNecSQ==", 1613014112),
               S.d("UkYXJWzQop48m2Ggx39jgS42nlpc+dlYcnQ=", 892457850),
               S.d("g9Q=", 172377581)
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
                  "SzACQRtvtV4qUKaXlM4vLmNVI339qFlAMKry3k4J/CYnE1OkrdN+RcSeZM3Cka/PmoPJXPhLeHEvueYiBytS+E4obUY+3YZXmxBYMY21c3k0LA9jNPIFGBMr/DBe2ai0DYSfBhbx",
                  714399414
               ),
               S.d("7Fa+V+a6FYx5UlbN0gXthEFshyR5jcWTwOp2xavXIbkYiqDiNXA=", 863102814),
               S.d("46FIXdEv4PnBKFxBzgaxS+ysnAqw+kTv", -1163432885),
               S.d("/VM=", 459514435)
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
               S.d("sq0+4eyLErtrRg/DA/x7VI0ydSz3gP8UQfPOlg==", 454161092),
               S.d("hMwCRET/qxh6h4Ov1Za6HL1Yps4z9wA/Elg=", 565933922),
               S.d("2YU=", 504993973)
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
               S.d("Do1x7IRkI+rWR4uHOTnW/BU4lPl8nnChfFGQmA==", 1719988288),
               S.d("vUmYiVb+R9LFQl9WbMunRskmGk8Am0m+Q8g=", -1852589172),
               S.d("lWM=", 201556567)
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
               S.d("fBCwoqXiSemA2L9plGMLiok1K92iViOK", 314058784),
               S.d("mmze6suFM67OKLSU89ceO/36bHJZaUiuqci2hQ==", 111386936),
               S.d("FTw=", -1306792180)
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
               S.d("4K+5Y33lolCH19ghXo/rb4bm1w5LhMskUslvuKX4mss=", 1898730740),
               S.d("eT2CUhSS5u9XOaFWZquWc7qe4J9pRDco2JA=", 524952099),
               S.d("5Q8=", -1812861844)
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
               S.d("Ui8U993FVXsBlX5Du9y3mTII/Ns31HjouOPHAmbE4u4=", -887358081),
               S.d("iTdLHoYO3MP4xqr/p+n34QH+TXA89wCmjlg=", 1358204809),
               S.d("JTc=", 2007520755)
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
               S.d("UsKDegEi8J22nr3kSefB36NrpstlN3HRPwo=", -1327752344),
               S.d("enonU6fF29J1gjYGFHZp9URPpLMwjGWaHrA=", -1378586641),
               S.d("Ai4=", 66806523)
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
               S.d("Lvtn5rNLCf+tfi6msFqcbA920zy6tTIKJlI=", 2097999125),
               S.d("j9/kqsfA09Au2FARZQ+14Hpm8zuRM30f4Vo=", 2141698220),
               S.d("HbU=", -30204915)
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
               S.d("FyW6LdfmwH7trqEKAGI=", 2136807948),
               S.d("PVSyzVaYLqF3xn8AOENxgJb4Nq+Gi6iBOlC2Zg==", -1380125349),
               S.d("jms=", -997948274)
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
               S.d("VinUZoUJvWfq6R4QY/gbRVLoxtb3mrBSWp0mtA==", 1782595908),
               S.d("4LT3VWLaxk7uoEDNENqW2D2FRNk0zrkLzXjl9w==", 481850079),
               S.d("eiM=", -1687415283)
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
               S.d("qysxfK/r2RbMcG+UnuZQSFkDRmErzK8QmOCDdA==", -2034412450),
               S.d("yC5JWoo5rSHeleD+/oJC7T/ijFk3WicogOzERg==", 563602187),
               S.d("OwI=", -1653502789)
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
               S.d("84221vnC5xIrmb38/Pc=", -1727404955),
               S.d("6zrXiIwM2NYDBWpsjL0R1RWAFzIJmA8ePbsyHQ==", -34258997),
               S.d("0vQ=", 1601041530)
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
               S.d("Oy5MCN4+ODlxo/T8", 839872014),
               S.d("DqYieP//FaSPBTwzS+4nMmTNh6UfuYRBDLmEYA==", -408188096),
               S.d("Pzc=", 1346355332)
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
               S.d("qDgahZKjprSfLBK4", 1785800992),
               S.d("zTPHB45QmFZeRKn8nkek9e8SNyraZi4vMpGxqA==", -1864538443),
               S.d("4YI=", -432293357)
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

      throw new NoSuchFieldException(var0.getName() + S.d("NYP8w1qdEBTIJA4xF/NUN+LPIiE=", -777476062) + Arrays.toString(var1));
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

      String var10 = Names.runtimeMethod(var1, var2[0], S.d("FmI/kNTy", 784957203));
      if (var10 != null) {
         try {
            Method var11 = var0.getDeclaredMethod(var10);
            var11.setAccessible(true);
            return var11;
         } catch (NoSuchMethodException var8) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + S.d("yrWs4Sft8+QDfC0CPFXNKIHuM84=", -641084806) + Arrays.toString(var2));
   }
}
