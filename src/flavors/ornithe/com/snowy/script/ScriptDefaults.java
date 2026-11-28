package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Conditions;
import com.snowy.z.Recovered_34;
import com.snowy.z.Recovered_8;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24384787;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_60973827;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_80147496;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_85740840;
import net.minecraft.unmapped.C_88380901;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_95231345;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class ScriptDefaults {
   static Minecraft mc() {
      return Minecraft.m_20213497();
   }

   public static class bedwars {
      public static boolean isInGame() {
         return Recovered_8.ownBedAlive() != null;
      }

      public static String getMap() {
         return Recovered_34.currentMap();
      }

      public static int[] getBuildLimit(String var0) {
         int[] var1 = Recovered_34.limitsFor(var0);
         return var1 == null ? null : (int[])var1.clone();
      }

      public static int[] getBuildLimit() {
         int[] var0 = Recovered_34.currentLimits();
         return var0 == null ? null : (int[])var0.clone();
      }

      public static boolean setBuildLimit(String var0, int var1, int var2) {
         return Recovered_34.setLimits(var0, var1, var2);
      }

      public static boolean resetBuildLimit(String var0) {
         return Recovered_34.removeLimits(var0);
      }
   }

   public static class client {
      private static final Set<String> FRIENDS = new HashSet<>();
      private static final Set<String> ENEMIES = new HashSet<>();
      static Float forward;
      static Float strafe;
      static Boolean jump;
      static Boolean sneak;
      private static boolean movementFix;

      public static void print(String var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_28323918(new C_69136080(ScriptDefaults.util.color(var0)));
         }
      }

      public static void print(Object var0) {
         print(String.valueOf(var0));
      }

      public static void print(String var0, int var1) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28235293.m_20387035().m_21304075(new C_69136080(ScriptDefaults.util.color(var0)), var1);
         }
      }

      public static void print(Message var0) {
         if (ScriptDefaults.mc().f_28396371 != null && var0 != null) {
            ScriptDefaults.mc().f_28396371.m_28323918(var0.component);
         }
      }

      public static void chat(String var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_83442988(var0);
         }
      }

      public static void log(Object var0) {
         LogManager.getLogger(S.d("9RFXDTzS0fTf9rVHKs9HDCoE7qlMM3vPpiQ=", 1635225421)).info(String.valueOf(var0));
      }

      public static Entity getPlayer() {
         return Entity.of(ScriptDefaults.mc().f_28396371);
      }

      public static String getScreen() {
         C_85740840 var0 = ScriptDefaults.mc().f_70816363;
         return var0 == null ? "" : var0.getClass().getSimpleName();
      }

      public static void closeScreen() {
         if (ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_70816363 != null) {
            ScriptDefaults.mc().f_28396371.m_13107648();
         }
      }

      public static void sendPacket(CPacket var0) {
         C_03562565 var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().m_55181026() != null) {
            ScriptDefaults.mc().m_55181026().m_43500316(var1);
         }
      }

      public static void sendPacketNoEvent(CPacket var0) {
         C_03562565 var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().m_55181026() != null) {
            ScriptManager.sendingNoEvent = true;

            try {
               ScriptDefaults.mc().m_55181026().m_43500316(var1);
            } finally {
               ScriptManager.sendingNoEvent = false;
            }
         }
      }

      public static void setRotations(float var0, float var1) {
         RotationManager.get().aim(ScriptDefaults.class, 20, var0, var1, movementFix);
      }

      public static void setYaw(float var0) {
         setRotations(var0, getServerPitch() != null ? getServerPitch() : ScriptDefaults.mc().f_28396371.f_03549461);
      }

      public static void setPitch(float var0) {
         setRotations(getServerYaw() != null ? getServerYaw() : ScriptDefaults.mc().f_28396371.f_80130373, var0);
      }

      public static Float getServerYaw() {
         return RotationManager.get().getSentYaw();
      }

      public static Float getServerPitch() {
         return RotationManager.get().getSentPitch();
      }

      public static boolean isRotationActive() {
         return RotationManager.get().isActive();
      }

      public static boolean isRotationLocked() {
         return RotationManager.get().isEngaged();
      }

      public static void enableMovementFix() {
         movementFix = true;
      }

      public static void disableMovementFix() {
         movementFix = false;
      }

      public static boolean isMovementFixActive() {
         return movementFix;
      }

      public static int[] getDisplaySize() {
         C_43718703 var0 = new C_43718703(ScriptDefaults.mc());
         return new int[]{var0.m_39119333(), var0.m_16103615(), var0.m_51467571()};
      }

      public static boolean isMoving() {
         return ScriptDefaults.mc().f_28396371 != null
            && (ScriptDefaults.mc().f_28396371.f_92990329.f_81168741 != 0.0F || ScriptDefaults.mc().f_28396371.f_92990329.f_54482307 != 0.0F);
      }

      public static boolean isDiagonal() {
         return ScriptDefaults.mc().f_28396371 != null
            && ScriptDefaults.mc().f_28396371.f_92990329.f_81168741 != 0.0F
            && ScriptDefaults.mc().f_28396371.f_92990329.f_54482307 != 0.0F;
      }

      public static float getForward() {
         return ScriptDefaults.mc().f_28396371 == null ? 0.0F : ScriptDefaults.mc().f_28396371.f_92990329.f_81168741;
      }

      public static float getStrafe() {
         return ScriptDefaults.mc().f_28396371 == null ? 0.0F : ScriptDefaults.mc().f_28396371.f_92990329.f_54482307;
      }

      public static void setForward(float var0) {
         forward = var0;
      }

      public static void setStrafe(float var0) {
         strafe = var0;
      }

      public static void setJump(boolean var0) {
         jump = var0;
      }

      public static void setJumping(boolean var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_31683081(var0);
         }
      }

      public static boolean isJump() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_92990329.f_92317429;
      }

      public static void setSneak(boolean var0) {
         sneak = var0;
      }

      public static void setSneaking(boolean var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_22136189(var0);
         }
      }

      public static boolean isSneak() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_92990329.f_28813338;
      }

      public static void setSprinting(boolean var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_48388745(var0);
         }
      }

      public static void jump() {
         if (ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_47825615) {
            ScriptDefaults.mc().f_28396371.m_47773948();
         }
      }

      public static void swing() {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_68509015();
         }
      }

      public static void attack(Entity var0) {
         if (ScriptDefaults.mc().f_28396371 != null && var0 != null && ScriptDefaults.mc().f_17639899 != null) {
            ScriptDefaults.mc().f_28396371.m_68509015();
            ScriptDefaults.mc().f_17639899.m_41462154(ScriptDefaults.mc().f_28396371, var0.entity);
         }
      }

      public static long time() {
         return System.currentTimeMillis();
      }

      public static int ping() {
         if (ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().m_55181026() != null) {
            C_97147141 var0 = ScriptDefaults.mc().m_55181026().m_00890679(ScriptDefaults.mc().f_28396371.m_90846921());
            return var0 == null ? 0 : Math.max(0, var0.m_77971615());
         } else {
            return 0;
         }
      }

      public static String getServerIP() {
         return ScriptDefaults.mc().m_73689431() == null ? "" : ScriptDefaults.mc().m_73689431().f_01631523;
      }

      public static String getUser() {
         return ScriptDefaults.mc().m_69521290().m_46001946();
      }

      public static int getFPS() {
         return Minecraft.m_10005242();
      }

      public static boolean isSinglePlayer() {
         return ScriptDefaults.mc().m_10057689();
      }

      public static boolean isCreative() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_77844715.f_63336874;
      }

      public static boolean isHudHidden() {
         return ScriptDefaults.mc().f_58088711.f_06955029;
      }

      public static boolean isSpectator() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.m_13836848();
      }

      public static boolean isFlying() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_77844715.f_86452611;
      }

      public static void setFlying(boolean var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.f_77844715.f_86452611 = var0;
         }
      }

      public static boolean allowFlying() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_77844715.f_77637162;
      }

      public static boolean allowEditing() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_77844715.f_90521408;
      }

      public static boolean isRiding() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_03824457 != null;
      }

      public static boolean inFocus() {
         return Display.isActive();
      }

      public static Vec3 getMotion() {
         return ScriptDefaults.mc().f_28396371 == null
            ? new Vec3(0.0, 0.0, 0.0)
            : new Vec3(ScriptDefaults.mc().f_28396371.f_24826402, ScriptDefaults.mc().f_28396371.f_35148123, ScriptDefaults.mc().f_28396371.f_21201587);
      }

      public static void setMotion(double var0, double var2, double var4) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.f_24826402 = var0;
            ScriptDefaults.mc().f_28396371.f_35148123 = var2;
            ScriptDefaults.mc().f_28396371.f_21201587 = var4;
         }
      }

      public static void multiplyMotion(double var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.f_24826402 *= var0;
            ScriptDefaults.mc().f_28396371.f_21201587 *= var0;
         }
      }

      public static void setSpeed(double var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            C_57778754 var2 = ScriptDefaults.mc().f_28396371;
            float var3 = var2.f_80130373;
            float var4 = var2.f_92990329.f_81168741;
            float var5 = var2.f_92990329.f_54482307;
            if (var4 != 0.0F || var5 != 0.0F) {
               var3 += (var4 < 0.0F ? 180.0F : 0.0F)
                  + (
                     var5 > 0.0F
                        ? (var4 == 0.0F ? -90.0F : (var4 > 0.0F ? -45.0F : 45.0F))
                        : (var5 < 0.0F ? (var4 == 0.0F ? 90.0F : (var4 > 0.0F ? 45.0F : -45.0F)) : 0.0F)
                  );
            }

            double var6 = Math.toRadians(var3);
            var2.f_24826402 = -Math.sin(var6) * var0;
            var2.f_21201587 = Math.cos(var6) * var0;
         }
      }

      public static void dropItem(boolean var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_15592321(var0);
         }
      }

      public static int getItemInUseCount() {
         return ScriptDefaults.mc().f_28396371 == null ? 0 : ScriptDefaults.mc().f_28396371.m_91163182();
      }

      public static int getItemInUseDuration() {
         return ScriptDefaults.mc().f_28396371 == null ? 0 : ScriptDefaults.mc().f_28396371.m_42839784();
      }

      public static void removePotionEffect(int var0) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_21027143(var0);
         }
      }

      public static void playSound(String var0, float var1, float var2) {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().f_28396371.m_78335131(var0, var1, var2);
         }
      }

      public static float[] getRotationsToEntity(Entity var0) {
         C_42232651 var1 = var0.entity;
         return rotationsTo(var1.f_78826675, var1.f_31030949 + var1.m_75246573() * 0.9, var1.f_97691941);
      }

      public static float[] getRotationsToBlock(Vec3 var0) {
         return rotationsTo(Math.floor(var0.x) + 0.5, Math.floor(var0.y) + 0.5, Math.floor(var0.z) + 0.5);
      }

      private static float[] rotationsTo(double var0, double var2, double var4) {
         C_57778754 var6 = ScriptDefaults.mc().f_28396371;
         double var7 = var0 - var6.f_78826675;
         double var9 = var2 - (var6.f_31030949 + var6.m_75246573());
         double var11 = var4 - var6.f_97691941;
         float var13 = (float)Math.toDegrees(Math.atan2(var11, var7)) - 90.0F;
         float var14 = (float)(-Math.toDegrees(Math.atan2(var9, Math.sqrt(var7 * var7 + var11 * var11))));
         return new float[]{C_45510667.m_83449261(var13), var14};
      }

      public static void async(Runnable var0) {
         Thread var1 = new Thread(var0, S.d("AvpUXsVNHdWotVhPGVnkGkewWKEXINbQM/c=", 425340066));
         var1.setDaemon(true);
         var1.start();
      }

      public static void sleep(long var0) {
         if (!ScriptDefaults.mc().m_33616981()) {
            try {
               Thread.sleep(var0);
            } catch (InterruptedException var3) {
               Thread.currentThread().interrupt();
            }
         }
      }

      public static void sleep(int var0) {
         sleep((long)var0);
      }

      public static void disconnect() {
         if (ScriptDefaults.mc().f_26407825 != null) {
            ScriptDefaults.mc().f_26407825.m_99760164();
         }
      }

      public static void addFriend(String var0) {
         FRIENDS.add(var0.toLowerCase());
      }

      public static void removeFriend(String var0) {
         FRIENDS.remove(var0.toLowerCase());
      }

      public static boolean isFriend(String var0) {
         return FRIENDS.contains(var0.toLowerCase());
      }

      public static void addEnemy(String var0) {
         ENEMIES.add(var0.toLowerCase());
      }

      public static void removeEnemy(String var0) {
         ENEMIES.remove(var0.toLowerCase());
      }

      public static boolean isEnemy(String var0) {
         return ENEMIES.contains(var0.toLowerCase());
      }

      public static long getTotalMemory() {
         return Runtime.getRuntime().totalMemory();
      }

      public static long getFreeMemory() {
         return Runtime.getRuntime().freeMemory();
      }

      public static long getMaxMemory() {
         return Runtime.getRuntime().maxMemory();
      }
   }

   public static class config {
      public static String get(String var0) {
         return ScriptManager.get().data(var0);
      }

      public static boolean set(String var0, String var1) {
         ScriptManager.get().setData(var0, var1);
         return true;
      }
   }

   public static class inventory {
      public static int getSlot() {
         return ScriptDefaults.mc().f_28396371 == null ? 0 : ScriptDefaults.mc().f_28396371.f_29439708.f_13682807;
      }

      public static void setSlot(int var0) {
         if (ScriptDefaults.mc().f_28396371 != null && var0 >= 0 && var0 < 9) {
            ScriptDefaults.mc().f_28396371.f_29439708.f_13682807 = var0;
         }
      }

      public static void click(int var0, int var1, int var2) {
         if (ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_17639899 != null) {
            ScriptDefaults.mc().f_17639899.m_01117962(ScriptDefaults.mc().f_28396371.f_25936683.f_66294390, var0, var1, var2, ScriptDefaults.mc().f_28396371);
         }
      }

      public static ItemStack getStackInSlot(int var0) {
         return ScriptDefaults.mc().f_28396371 != null && var0 >= 0 && var0 < ScriptDefaults.mc().f_28396371.f_29439708.m_54518913()
            ? ItemStack.of(ScriptDefaults.mc().f_28396371.f_29439708.m_87969967(var0))
            : null;
      }

      public static int getSize() {
         return ScriptDefaults.mc().f_28396371 == null ? 0 : ScriptDefaults.mc().f_28396371.f_29439708.f_35249023.length;
      }

      public static List<String> getBookContents() {
         if (!(ScriptDefaults.mc().f_70816363 instanceof C_88380901)) {
            return null;
         }

         List var0 = null;

         try {
            for (Field var4 : C_88380901.class.getDeclaredFields()) {
               if (var4.getType() == List.class) {
                  var4.setAccessible(true);
                  var0 = (List)var4.get(ScriptDefaults.mc().f_70816363);
                  break;
               }
            }
         } catch (Exception var5) {
            return null;
         }

         if (var0 == null) {
            return null;
         }

         ArrayList var6 = new ArrayList();
         int var7 = Math.min(128 / ScriptDefaults.mc().f_21497584.f_30706543, var0.size());

         for (int var8 = 0; var8 < var7; var8++) {
            Object var9 = var0.get(var8);
            if (var9 instanceof C_95231345) {
               var6.add(((C_95231345)var9).m_30058393());
            }
         }

         return var6.isEmpty() ? null : var6;
      }

      public static String getChest() {
         return ScriptDefaults.mc().f_70816363 instanceof C_80147496 && ScriptDefaults.mc().f_28396371.f_25936683 instanceof C_04419417
            ? ((C_04419417)ScriptDefaults.mc().f_28396371.f_25936683).m_95200425().m_33641726().m_30058393()
            : "";
      }

      public static String getContainer() {
         String var0 = getChest();
         return !var0.isEmpty() ? var0 : ScriptDefaults.client.getScreen();
      }

      public static int getChestSize() {
         return ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_25936683 instanceof C_04419417
            ? ((C_04419417)ScriptDefaults.mc().f_28396371.f_25936683).m_95200425().m_54518913()
            : 0;
      }

      public static ItemStack getStackInChestSlot(int var0) {
         if (ScriptDefaults.mc().f_28396371 != null && ScriptDefaults.mc().f_28396371.f_25936683 instanceof C_04419417) {
            C_43616774 var1 = ((C_04419417)ScriptDefaults.mc().f_28396371.f_25936683).m_95200425();
            return var0 >= 0 && var0 < var1.m_54518913() ? ItemStack.of(var1.m_87969967(var0)) : null;
         } else {
            return null;
         }
      }

      public static void open() {
         if (ScriptDefaults.mc().f_28396371 != null) {
            ScriptDefaults.mc().m_52715402(new C_85589673(ScriptDefaults.mc().f_28396371));
         }
      }
   }

   public static class keybinds {
      private static C_23708450 binding(String var0) {
         C_76792751 var1 = ScriptDefaults.mc().f_58088711;
         switch (var0.toLowerCase()) {
            case S.d("fxR3nmLNDDq3VerX8T8=", -1573395527):
               return var1.f_15607202;
            case S.d("JrAbf2ICAh4=", 1635564808):
               return var1.f_46759128;
            case S.d("ESwzyLveGks=", 760353050):
               return var1.f_20678369;
            case S.d("lsKbnHfzzhxWCw==", -479211326):
               return var1.f_25268871;
            case S.d("cYnkYPX/BF4=", 564512846):
               return var1.f_94470987;
            case S.d("T2ee5Qo7TgiJbQ==", 1737755542):
               return var1.f_89071996;
            case S.d("tpx5XSAhB+PM5AJ9", 1210419975):
               return var1.f_50204069;
            case S.d("/gGtaqCd6PUWZagY", 571312436):
               return var1.f_16700522;
            case S.d("JLNR3iri", -872070070):
               return var1.f_49149367;
            case S.d("/aSFCJjy68M=", 1979350615):
               return var1.f_53542110;
            case S.d("vDBxa66RmDHo56eWMEqgkPlH", 503948469):
               return var1.f_09184409;
            case S.d("wck/fcs3viY=", -2098121022):
               return var1.f_02302636;
            case S.d("Jqdm+9ebBxDjFZnKJnE=", -713290799):
               return var1.f_38000340;
            case S.d("9VfS72ocycw=", -411735803):
            case S.d("HJ3YbS4vUjP8eBdhKgLTmbr1", -906090722):
               return var1.f_77334082;
            case S.d("gldmrPbRGY7vN/RtNetKOmO6vn8=", 530115857):
               return var1.f_34423269;
            case S.d("xUywDsq4kCAle4CTPL3FmpbvixQFkg==", -333917966):
               return var1.f_14746766;
            case S.d("pA9Ym2Rbq+yT7x5IotD/QMVp89g=", -341521623):
               return var1.f_17783657;
            default:
               if (var0.toLowerCase().startsWith(S.d("kBfBQmtHVZqLvKg2", -1175053208))) {
                  try {
                     return var1.f_81621289[Integer.parseInt(var0.substring(6).trim()) - 1];
                  } catch (Exception var5) {
                     return null;
                  }
               } else {
                  return null;
               }
         }
      }

      public static int getKeyCode(String var0) {
         C_23708450 var1 = binding(var0);
         return var1 == null ? 0 : var1.m_31350030();
      }

      public static int getKeyIndex(String var0) {
         return Keyboard.getKeyIndex(var0.toUpperCase());
      }

      public static boolean isPressed(String var0) {
         C_23708450 var1 = binding(var0);
         return var1 != null && var1.m_70603120();
      }

      public static void setPressed(String var0, boolean var1) {
         C_23708450 var2 = binding(var0);
         if (var2 != null) {
            C_23708450.m_57566831(var2.m_31350030(), var1);
         }
      }

      public static void onTick(String var0) {
         C_23708450 var1 = binding(var0);
         if (var1 != null) {
            C_23708450.m_48437315(var1.m_31350030());
         }
      }

      public static boolean isMouseDown(int var0) {
         return Mouse.isButtonDown(var0);
      }

      public static boolean isKeyDown(int var0) {
         return var0 > 0 && Keyboard.isKeyDown(var0);
      }

      public static int[] getMousePosition() {
         return new int[]{Mouse.getX(), Mouse.getY()};
      }

      public static void leftClick() {
         C_23708450.m_48437315(ScriptDefaults.mc().f_58088711.f_16700522.m_31350030());
      }

      public static void rightClick() {
         C_23708450.m_48437315(ScriptDefaults.mc().f_58088711.f_49149367.m_31350030());
      }
   }

   public static class modules {
      private final String owner;

      public modules(String var1) {
         this.owner = var1;
      }

      private Script mine() {
         return ScriptManager.get().script(this.owner);
      }

      public void registerDescription(String var1) {
         Script var2 = this.mine();
         if (var2 != null) {
            var2.description.add(var1);
         }
      }

      public void registerGroup(String var1) {
         Script var2 = this.mine();
         if (var2 != null) {
            var2.addGroup(var1);
         }
      }

      public void registerButton(String var1, boolean var2) {
         Script var3 = this.mine();
         if (var3 != null) {
            var3.addButton(var1, null, var2);
         }
      }

      public void registerButton(String var1, String var2, boolean var3) {
         Script var4 = this.mine();
         if (var4 != null) {
            var4.addButton(var1, var2, var3);
         }
      }

      public void registerSlider(String var1, double var2, double var4, double var6, double var8) {
         this.registerSlider(var1, "", var2, var4, var6, var8);
      }

      public void registerSlider(String var1, String var2, double var3, double var5, double var7, double var9) {
         Script var11 = this.mine();
         if (var11 != null) {
            var11.addSlider(var1, null, var2, var3, var5, var7, var9);
         }
      }

      public void registerSlider(String var1, String var2, String var3, double var4, double var6, double var8, double var10) {
         Script var12 = this.mine();
         if (var12 != null) {
            var12.addSlider(var1, var2, var3, var4, var6, var8, var10);
         }
      }

      public void registerSlider(String var1, int var2, String[] var3) {
         this.registerSlider(var1, (String)null, var2, var3);
      }

      public void registerSlider(String var1, String var2, int var3, String[] var4) {
         Script var5 = this.mine();
         if (var5 != null) {
            var5.addOptions(var1, var2, var3, var4);
         }
      }

      public void registerSlider(String var1, String var2, String var3, int var4, String[] var5) {
         this.registerSlider(var1, var2, var4, var5);
      }

      public void registerKey(String var1, int var2) {
         this.registerKey(var1, null, var2);
      }

      public void registerKey(String var1, String var2, int var3) {
         Script var4 = this.mine();
         if (var4 != null) {
            var4.addKey(var1, var2, var3);
         }
      }

      public void registerColor(String var1, int var2, int var3, int var4) {
         this.registerColor(var1, null, var2, var3, var4, 255);
      }

      public void registerColor(String var1, int var2, int var3, int var4, int var5) {
         this.registerColor(var1, null, var2, var3, var4, var5);
      }

      public void registerColor(String var1, String var2, int var3, int var4, int var5) {
         this.registerColor(var1, var2, var3, var4, var5, 255);
      }

      public void registerColor(String var1, String var2, int var3, int var4, int var5, int var6) {
         Script var7 = this.mine();
         if (var7 != null) {
            var7.addColor(var1, var2, (var6 & 0xFF) << 24 | (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF);
         }
      }

      public boolean getButton(String var1, String var2) {
         Script var3 = ScriptManager.get().script(var1);
         return var3 != null && var3.button(var2);
      }

      public double getSlider(String var1, String var2) {
         Script var3 = ScriptManager.get().script(var1);
         return var3 == null ? 0.0 : var3.slider(var2);
      }

      public boolean getKeyPressed(String var1, String var2) {
         Script var3 = ScriptManager.get().script(var1);
         return var3 != null && var3.keyDown(var2);
      }

      public int getColor(String var1, String var2) {
         Script var3 = ScriptManager.get().script(var1);
         return var3 == null ? -1 : var3.color(var2);
      }

      public void setButton(String var1, String var2, boolean var3) {
         Script var4 = ScriptManager.get().script(var1);
         if (var4 != null) {
            var4.set(var2, var3);
         }
      }

      public void setSlider(String var1, String var2, double var3) {
         Script var5 = ScriptManager.get().script(var1);
         if (var5 != null) {
            var5.set(var2, var3);
         }
      }

      public void setKey(String var1, String var2, int var3) {
         Script var4 = ScriptManager.get().script(var1);
         if (var4 != null) {
            var4.set(var2, var3);
         }
      }

      public void setColor(String var1, String var2, int var3, int var4, int var5) {
         this.setColor(var1, var2, var3, var4, var5, 255);
      }

      public void setColor(String var1, String var2, int var3, int var4, int var5, int var6) {
         Script var7 = ScriptManager.get().script(var1);
         if (var7 != null) {
            var7.set(var2, (var6 & 0xFF) << 24 | (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF);
         }
      }

      public boolean isEnabled(String var1) {
         Script var2 = ScriptManager.get().script(var1);
         return var2 != null && var2.isEnabled();
      }

      public void enable(String var1) {
         Script var2 = ScriptManager.get().script(var1);
         if (var2 != null) {
            ScriptManager.get().setEnabled(var2, true);
         }
      }

      public void disable(String var1) {
         Script var2 = ScriptManager.get().script(var1);
         if (var2 != null) {
            ScriptManager.get().setEnabled(var2, false);
         }
      }

      public boolean isHidden(String var1) {
         return false;
      }

      public Map<String, Object> getSettings(String var1) {
         Script var2 = ScriptManager.get().script(var1);
         return var2 == null ? new LinkedHashMap<>() : var2.values();
      }

      public Map<String, List<String>> getCategories() {
         LinkedHashMap var1 = new LinkedHashMap();
         var1.put(S.d("2LG1oKuT8KjbXVtj+G8=", -445968993), new ArrayList<>(ScriptManager.get().names()));
         return var1;
      }
   }

   public static class render {
      public static int getFontWidth(String var0) {
         return ScriptDefaults.mc().f_21497584.m_09235706(var0);
      }

      public static int getFontHeight() {
         return ScriptDefaults.mc().f_21497584.f_30706543;
      }

      public static void text2d(String var0, float var1, float var2, float var3, int var4, boolean var5) {
         C_37925375.m_55305366();
         C_37925375.m_36201038(var1, var2, 0.0F);
         C_37925375.m_77345436(var3, var3, 1.0F);
         ScriptDefaults.mc().f_21497584.m_11445413(var0, 0.0F, 0.0F, var4, var5);
         C_37925375.m_23590488();
      }

      public static void rect(float var0, float var1, float var2, float var3, int var4) {
         C_29058632.m_57734177(Math.round(var0), Math.round(var1), Math.round(var2), Math.round(var3), var4);
      }

      public static void roundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
         rect(var0, var1, var2, var3, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5) {
         gradientRect(var0, var1, var2, var3, var4, var4, var5, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7) {
         C_37925375.m_52015173();
         C_37925375.m_94088189();
         C_37925375.m_34926523();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_10475227(7425);
         C_96603444 var8 = C_96603444.m_23865043();
         C_93396801 var9 = var8.m_74061400();
         var9.m_90389466(7, C_90362304.f_58409821);
         vertex(var9, var2, var1, var5);
         vertex(var9, var0, var1, var4);
         vertex(var9, var0, var3, var7);
         vertex(var9, var2, var3, var6);
         var8.m_70070273();
         C_37925375.m_10475227(7424);
         C_37925375.m_65692258();
         C_37925375.m_33736929();
      }

      private static void vertex(C_93396801 var0, float var1, float var2, int var3) {
         var0.m_07150154(var1, var2, 0.0).m_78017585(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, var3 >>> 24).m_27858740();
      }

      public static void line2D(double var0, double var2, double var4, double var6, float var8, int var9) {
         C_37925375.m_52015173();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         GL11.glLineWidth(var8);
         C_96603444 var10 = C_96603444.m_23865043();
         C_93396801 var11 = var10.m_74061400();
         var11.m_90389466(1, C_90362304.f_58409821);
         var11.m_07150154(var0, var2, 0.0).m_78017585(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).m_27858740();
         var11.m_07150154(var4, var6, 0.0).m_78017585(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).m_27858740();
         var10.m_70070273();
         GL11.glLineWidth(1.0F);
         C_37925375.m_33736929();
      }

      public static void item(ItemStack var0, float var1, float var2, float var3) {
         if (var0 != null) {
            C_37925375.m_55305366();
            C_37925375.m_36201038(var1, var2, 0.0F);
            C_37925375.m_77345436(var3, var3, 1.0F);
            HudStyle.beforeItems();
            C_14999373.m_28358909();
            ScriptDefaults.mc().m_84598725().m_28591838(var0.stack, 0, 0);
            ScriptDefaults.mc().m_84598725().m_69117106(ScriptDefaults.mc().f_21497584, var0.stack, 0, 0, null);
            C_14999373.m_94129982();
            HudStyle.afterItems();
            C_37925375.m_23590488();
            C_37925375.m_94088189();
            C_37925375.m_65692258();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      public static double[] getRotations() {
         C_42232651 var0 = ScriptDefaults.mc().m_67314413();
         return var0 == null ? new double[2] : new double[]{var0.f_80130373, var0.f_03549461};
      }

      public static double[] getCameraRotations() {
         return getRotations();
      }

      public static Vec3 getPosition() {
         C_32232284 var0 = ScriptDefaults.mc().m_64046137();
         return new Vec3(var0.f_38088493, var0.f_85335818, var0.f_51446732);
      }

      public static void block(Vec3 var0, int var1, boolean var2, boolean var3) {
         block((int)Math.floor(var0.x), (int)Math.floor(var0.y), (int)Math.floor(var0.z), var1, var2, var3);
      }

      public static void block(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
         box(new C_82690114(var0, var1, var2, var0 + 1, var1 + 1, var2 + 1), var3, var4, var5);
      }

      public static void entity(Entity var0, int var1, float var2, boolean var3, boolean var4) {
         C_42232651 var5 = var0.entity;
         double var6 = var5.f_09368719 + (var5.f_78826675 - var5.f_09368719) * var2 - var5.f_78826675;
         double var8 = var5.f_93723721 + (var5.f_31030949 - var5.f_93723721) * var2 - var5.f_31030949;
         double var10 = var5.f_84066837 + (var5.f_97691941 - var5.f_84066837) * var2 - var5.f_97691941;
         box(var5.m_41837471().m_64578311(var6, var8, var10), var1, var3, var4);
      }

      public static void tracer(Entity var0, float var1, int var2, float var3) {
         C_42232651 var4 = var0.entity;
         Vec3 var5 = getPosition();
         double var6 = var4.f_09368719 + (var4.f_78826675 - var4.f_09368719) * var1;
         double var8 = var4.f_93723721 + (var4.f_31030949 - var4.f_93723721) * var1 + var4.f_80245663 / 2.0F;
         double var10 = var4.f_84066837 + (var4.f_97691941 - var4.f_84066837) * var1;
         C_94584382 var12 = ScriptDefaults.mc().m_67314413().m_95361306(var1);
         line3D(
            var5.x + var12.f_96140729,
            var5.y + ScriptDefaults.mc().m_67314413().m_75246573() + var12.f_95060918,
            var5.z + var12.f_88390642,
            var6,
            var8,
            var10,
            var3,
            var2
         );
      }

      public static void line3D(Vec3 var0, Vec3 var1, float var2, int var3) {
         line3D(var0.x, var0.y, var0.z, var1.x, var1.y, var1.z, var2, var3);
      }

      public static void line3D(double var0, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
         Vec3 var14 = getPosition();
         begin3d();
         GL11.glLineWidth(var12);
         C_96603444 var15 = C_96603444.m_23865043();
         C_93396801 var16 = var15.m_74061400();
         var16.m_90389466(1, C_90362304.f_58409821);
         var16.m_07150154(var0 - var14.x, var2 - var14.y, var4 - var14.z)
            .m_78017585(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24)
            .m_27858740();
         var16.m_07150154(var6 - var14.x, var8 - var14.y, var10 - var14.z)
            .m_78017585(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24)
            .m_27858740();
         var15.m_70070273();
         GL11.glLineWidth(1.0F);
         end3d();
      }

      public static boolean isInView(Entity var0) {
         C_60973827 var1 = new C_60973827();
         Vec3 var2 = getPosition();
         var1.m_17202372(var2.x, var2.y, var2.z);
         return var1.m_81792172(var0.entity.m_41837471());
      }

      private static void box(C_82690114 var0, int var1, boolean var2, boolean var3) {
         Vec3 var4 = getPosition();
         C_82690114 var5 = var0.m_64578311(-var4.x, -var4.y, -var4.z);
         begin3d();
         float var6 = (var1 >> 16 & 0xFF) / 255.0F;
         float var7 = (var1 >> 8 & 0xFF) / 255.0F;
         float var8 = (var1 & 0xFF) / 255.0F;
         float var9 = (var1 >>> 24) / 255.0F;
         if (var9 == 0.0F) {
            var9 = 1.0F;
         }

         if (var3) {
            C_37925375.m_64365553(var6, var7, var8, var9 * 0.25F);
            C_96603444 var10 = C_96603444.m_23865043();
            C_93396801 var11 = var10.m_74061400();
            var11.m_90389466(7, C_90362304.f_63729920);
            double[][] var12 = new double[][]{
               {
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_24562106,
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_24562106
               },
               {
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_85940458,
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_24562106,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_24562106,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_85940458
               },
               {
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_85940458,
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_85940458
               },
               {
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_24562106,
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_24562106,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_24562106,
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_24562106
               },
               {
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_85940458,
                     var5.f_87518512,
                     var5.f_80314167,
                     var5.f_24562106,
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_24562106,
                     var5.f_87518512,
                     var5.f_98553650,
                     var5.f_85940458
               },
               {
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_85940458,
                     var5.f_89130367,
                     var5.f_98553650,
                     var5.f_24562106,
                     var5.f_89130367,
                     var5.f_80314167,
                     var5.f_24562106
               }
            };

            for (double[] var16 : var12) {
               for (byte var17 = 0; var17 < 12; var17 += 3) {
                  var11.m_07150154(var16[var17], var16[var17 + 1], var16[var17 + 2]).m_27858740();
               }
            }

            var10.m_70070273();
         }

         if (var2) {
            C_37925375.m_64365553(var6, var7, var8, var9);
            GL11.glLineWidth(1.5F);
            C_24384787.m_15065293(var5);
            GL11.glLineWidth(1.0F);
         }

         end3d();
      }

      private static void begin3d() {
         C_37925375.m_55305366();
         C_37925375.m_52015173();
         C_37925375.m_04437956();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_21251773();
         C_37925375.m_94091499(false);
         C_37925375.m_96682108();
      }

      private static void end3d() {
         C_37925375.m_15324905();
         C_37925375.m_94091499(true);
         C_37925375.m_62426402();
         C_37925375.m_33736929();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         C_37925375.m_23590488();
      }
   }

   public static class util {
      public static final String colorSymbol = S.d("4/s=", 776627176);

      public static String color(String var0) {
         return var0 == null
            ? ""
            : var0.replaceAll(S.d("KZb/vDE3IDkThQ5fofEJJC0DAHLOhFh1qPvXQvbt5H8AnRAoUPMDnrXfRDw=", -1694469777), S.d("2Pg4uIoU", 1229696817));
      }

      public static String strip(String var0) {
         return var0 == null ? "" : C_49122968.m_43649046(var0);
      }

      public static String prefix(String var0) {
         return Conditions.prefix(var0);
      }

      public static double round(double var0, int var2) {
         double var3 = Math.pow(10.0, var2);
         return Math.round(var0 * var3) / var3;
      }

      public static int randomInt(int var0, int var1) {
         return var0 + (int)(Math.random() * (var1 - var0 + 1));
      }

      public static double randomDouble(double var0, double var2) {
         return var0 + Math.random() * (var2 - var0);
      }
   }

   public static class world {
      public static Block getBlockAt(int var0, int var1, int var2) {
         return new Block(var0, var1, var2);
      }

      public static Block getBlockAt(Vec3 var0) {
         return new Block(var0);
      }

      public static String getDimension() {
         return ScriptDefaults.mc().f_26407825 == null ? "" : ScriptDefaults.mc().f_26407825.f_00524883.m_72284464();
      }

      public static List<Entity> getEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().f_26407825 != null) {
            for (C_42232651 var2 : ScriptDefaults.mc().f_26407825.f_97717459) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static Entity getEntityById(int var0) {
         return ScriptDefaults.mc().f_26407825 == null ? null : Entity.of(ScriptDefaults.mc().f_26407825.m_99124674(var0));
      }

      public static List<Entity> getPlayerEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().f_26407825 != null) {
            for (C_40996800 var2 : ScriptDefaults.mc().f_26407825.f_51003174) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static List<NetworkPlayer> getNetworkPlayers() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().m_55181026() != null) {
            for (C_97147141 var2 : ScriptDefaults.mc().m_55181026().m_14477822()) {
               var0.add(new NetworkPlayer(var2));
            }
         }

         return var0;
      }

      public static List<String> getScoreboard() {
         if (ScriptDefaults.mc().f_26407825 == null) {
            return null;
         }

         C_73166169 var0 = ScriptDefaults.mc().f_26407825.m_63054104();
         C_30593188 var1 = var0.m_63794212(1);
         if (var1 == null) {
            return null;
         }

         ArrayList var2 = new ArrayList();
         var2.add(var1.m_42112106());
         ArrayList var3 = new ArrayList(var0.m_58722273(var1));

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            C_25287165 var5 = (C_25287165)var3.get(var4);
            if (var5.m_94164059() != null && !var5.m_94164059().startsWith(S.d("hMA=", 814238131))) {
               var2.add(C_97595263.m_12027240(var0.m_42132668(var5.m_94164059()), var5.m_94164059()));
            }
         }

         return var2;
      }

      public static Map<String, List<String>> getTeams() {
         LinkedHashMap var0 = new LinkedHashMap();
         if (ScriptDefaults.mc().f_26407825 != null) {
            for (C_97595263 var2 : ScriptDefaults.mc().f_26407825.m_63054104().m_72794923()) {
               var0.put(var2.m_76154159(), new ArrayList(var2.m_97938750()));
            }
         }

         return var0;
      }

      public static String getTabHeader() {
         return "";
      }

      public static String getTabFooter() {
         return "";
      }
   }
}
