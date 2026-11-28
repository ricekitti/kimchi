package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Conditions;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_8;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.network.Packet;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class ScriptDefaults {
   static Minecraft mc() {
      return Minecraft.func_71410_x();
   }

   public static class bedwars {
      public static boolean isInGame() {
         return Recovered_8.ownBedAlive() != null;
      }

      public static String getMap() {
         return Recovered_33.currentMap();
      }

      public static int[] getBuildLimit(String var0) {
         int[] var1 = Recovered_33.limitsFor(var0);
         return var1 == null ? null : (int[])var1.clone();
      }

      public static int[] getBuildLimit() {
         int[] var0 = Recovered_33.currentLimits();
         return var0 == null ? null : (int[])var0.clone();
      }

      public static boolean setBuildLimit(String var0, int var1, int var2) {
         return Recovered_33.setLimits(var0, var1, var2);
      }

      public static boolean resetBuildLimit(String var0) {
         return Recovered_33.removeLimits(var0);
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
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_145747_a(new ChatComponentText(ScriptDefaults.util.color(var0)));
         }
      }

      public static void print(Object var0) {
         print(String.valueOf(var0));
      }

      public static void print(String var0, int var1) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71456_v.func_146158_b().func_146234_a(new ChatComponentText(ScriptDefaults.util.color(var0)), var1);
         }
      }

      public static void print(Message var0) {
         if (ScriptDefaults.mc().field_71439_g != null && var0 != null) {
            ScriptDefaults.mc().field_71439_g.func_145747_a(var0.component);
         }
      }

      public static void chat(String var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_71165_d(var0);
         }
      }

      public static void log(Object var0) {
         LogManager.getLogger(S.d("Ib74hes27sOwzJecD/uC4oS1PlmefE/BgAs=", 1001363171)).info(String.valueOf(var0));
      }

      public static Entity getPlayer() {
         return Entity.of(ScriptDefaults.mc().field_71439_g);
      }

      public static String getScreen() {
         GuiScreen var0 = ScriptDefaults.mc().field_71462_r;
         return var0 == null ? "" : var0.getClass().getSimpleName();
      }

      public static void closeScreen() {
         if (ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71462_r != null) {
            ScriptDefaults.mc().field_71439_g.func_71053_j();
         }
      }

      public static void sendPacket(CPacket var0) {
         Packet var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().func_147114_u() != null) {
            ScriptDefaults.mc().func_147114_u().func_147297_a(var1);
         }
      }

      public static void sendPacketNoEvent(CPacket var0) {
         Packet var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().func_147114_u() != null) {
            ScriptManager.sendingNoEvent = true;

            try {
               ScriptDefaults.mc().func_147114_u().func_147297_a(var1);
            } finally {
               ScriptManager.sendingNoEvent = false;
            }
         }
      }

      public static void setRotations(float var0, float var1) {
         RotationManager.get().aim(ScriptDefaults.class, 20, var0, var1, movementFix);
      }

      public static void setYaw(float var0) {
         setRotations(var0, getServerPitch() != null ? getServerPitch() : ScriptDefaults.mc().field_71439_g.field_70125_A);
      }

      public static void setPitch(float var0) {
         setRotations(getServerYaw() != null ? getServerYaw() : ScriptDefaults.mc().field_71439_g.field_70177_z, var0);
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
         ScaledResolution var0 = new ScaledResolution(ScriptDefaults.mc());
         return new int[]{var0.func_78326_a(), var0.func_78328_b(), var0.func_78325_e()};
      }

      public static boolean isMoving() {
         return ScriptDefaults.mc().field_71439_g != null
            && (ScriptDefaults.mc().field_71439_g.field_71158_b.field_78900_b != 0.0F || ScriptDefaults.mc().field_71439_g.field_71158_b.field_78902_a != 0.0F);
      }

      public static boolean isDiagonal() {
         return ScriptDefaults.mc().field_71439_g != null
            && ScriptDefaults.mc().field_71439_g.field_71158_b.field_78900_b != 0.0F
            && ScriptDefaults.mc().field_71439_g.field_71158_b.field_78902_a != 0.0F;
      }

      public static float getForward() {
         return ScriptDefaults.mc().field_71439_g == null ? 0.0F : ScriptDefaults.mc().field_71439_g.field_71158_b.field_78900_b;
      }

      public static float getStrafe() {
         return ScriptDefaults.mc().field_71439_g == null ? 0.0F : ScriptDefaults.mc().field_71439_g.field_71158_b.field_78902_a;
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
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_70637_d(var0);
         }
      }

      public static boolean isJump() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71158_b.field_78901_c;
      }

      public static void setSneak(boolean var0) {
         sneak = var0;
      }

      public static void setSneaking(boolean var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_70095_a(var0);
         }
      }

      public static boolean isSneak() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71158_b.field_78899_d;
      }

      public static void setSprinting(boolean var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_70031_b(var0);
         }
      }

      public static void jump() {
         if (ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_70122_E) {
            ScriptDefaults.mc().field_71439_g.func_70664_aZ();
         }
      }

      public static void swing() {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_71038_i();
         }
      }

      public static void attack(Entity var0) {
         if (ScriptDefaults.mc().field_71439_g != null && var0 != null && ScriptDefaults.mc().field_71442_b != null) {
            ScriptDefaults.mc().field_71439_g.func_71038_i();
            ScriptDefaults.mc().field_71442_b.func_78764_a(ScriptDefaults.mc().field_71439_g, var0.entity);
         }
      }

      public static long time() {
         return System.currentTimeMillis();
      }

      public static int ping() {
         if (ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().func_147114_u() != null) {
            NetworkPlayerInfo var0 = ScriptDefaults.mc().func_147114_u().func_175102_a(ScriptDefaults.mc().field_71439_g.func_110124_au());
            return var0 == null ? 0 : Math.max(0, var0.func_178853_c());
         } else {
            return 0;
         }
      }

      public static String getServerIP() {
         return ScriptDefaults.mc().func_147104_D() == null ? "" : ScriptDefaults.mc().func_147104_D().field_78845_b;
      }

      public static String getUser() {
         return ScriptDefaults.mc().func_110432_I().func_111285_a();
      }

      public static int getFPS() {
         return Minecraft.func_175610_ah();
      }

      public static boolean isSinglePlayer() {
         return ScriptDefaults.mc().func_71356_B();
      }

      public static boolean isCreative() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71075_bZ.field_75098_d;
      }

      public static boolean isHudHidden() {
         return ScriptDefaults.mc().field_71474_y.field_74319_N;
      }

      public static boolean isSpectator() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.func_175149_v();
      }

      public static boolean isFlying() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71075_bZ.field_75100_b;
      }

      public static void setFlying(boolean var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.field_71075_bZ.field_75100_b = var0;
         }
      }

      public static boolean allowFlying() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71075_bZ.field_75101_c;
      }

      public static boolean allowEditing() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71075_bZ.field_75099_e;
      }

      public static boolean isRiding() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_70154_o != null;
      }

      public static boolean inFocus() {
         return Display.isActive();
      }

      public static Vec3 getMotion() {
         return ScriptDefaults.mc().field_71439_g == null
            ? new Vec3(0.0, 0.0, 0.0)
            : new Vec3(
               ScriptDefaults.mc().field_71439_g.field_70159_w,
               ScriptDefaults.mc().field_71439_g.field_70181_x,
               ScriptDefaults.mc().field_71439_g.field_70179_y
            );
      }

      public static void setMotion(double var0, double var2, double var4) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.field_70159_w = var0;
            ScriptDefaults.mc().field_71439_g.field_70181_x = var2;
            ScriptDefaults.mc().field_71439_g.field_70179_y = var4;
         }
      }

      public static void multiplyMotion(double var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.field_70159_w *= var0;
            ScriptDefaults.mc().field_71439_g.field_70179_y *= var0;
         }
      }

      public static void setSpeed(double var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            EntityPlayerSP var2 = ScriptDefaults.mc().field_71439_g;
            float var3 = var2.field_70177_z;
            float var4 = var2.field_71158_b.field_78900_b;
            float var5 = var2.field_71158_b.field_78902_a;
            if (var4 != 0.0F || var5 != 0.0F) {
               var3 += (var4 < 0.0F ? 180.0F : 0.0F)
                  + (
                     var5 > 0.0F
                        ? (var4 == 0.0F ? -90.0F : (var4 > 0.0F ? -45.0F : 45.0F))
                        : (var5 < 0.0F ? (var4 == 0.0F ? 90.0F : (var4 > 0.0F ? 45.0F : -45.0F)) : 0.0F)
                  );
            }

            double var6 = Math.toRadians(var3);
            var2.field_70159_w = -Math.sin(var6) * var0;
            var2.field_70179_y = Math.cos(var6) * var0;
         }
      }

      public static void dropItem(boolean var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_71040_bB(var0);
         }
      }

      public static int getItemInUseCount() {
         return ScriptDefaults.mc().field_71439_g == null ? 0 : ScriptDefaults.mc().field_71439_g.func_71052_bv();
      }

      public static int getItemInUseDuration() {
         return ScriptDefaults.mc().field_71439_g == null ? 0 : ScriptDefaults.mc().field_71439_g.func_71057_bx();
      }

      public static void removePotionEffect(int var0) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_70618_n(var0);
         }
      }

      public static void playSound(String var0, float var1, float var2) {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().field_71439_g.func_85030_a(var0, var1, var2);
         }
      }

      public static float[] getRotationsToEntity(Entity var0) {
         net.minecraft.entity.Entity var1 = var0.entity;
         return rotationsTo(var1.field_70165_t, var1.field_70163_u + var1.func_70047_e() * 0.9, var1.field_70161_v);
      }

      public static float[] getRotationsToBlock(Vec3 var0) {
         return rotationsTo(Math.floor(var0.x) + 0.5, Math.floor(var0.y) + 0.5, Math.floor(var0.z) + 0.5);
      }

      private static float[] rotationsTo(double var0, double var2, double var4) {
         EntityPlayerSP var6 = ScriptDefaults.mc().field_71439_g;
         double var7 = var0 - var6.field_70165_t;
         double var9 = var2 - (var6.field_70163_u + var6.func_70047_e());
         double var11 = var4 - var6.field_70161_v;
         float var13 = (float)Math.toDegrees(Math.atan2(var11, var7)) - 90.0F;
         float var14 = (float)(-Math.toDegrees(Math.atan2(var9, Math.sqrt(var7 * var7 + var11 * var11))));
         return new float[]{MathHelper.func_76142_g(var13), var14};
      }

      public static void async(Runnable var0) {
         Thread var1 = new Thread(var0, S.d("nWdvjiQab5XS/PTNKuDWKdxogknn1MorOCE=", 943712917));
         var1.setDaemon(true);
         var1.start();
      }

      public static void sleep(long var0) {
         if (!ScriptDefaults.mc().func_152345_ab()) {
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
         if (ScriptDefaults.mc().field_71441_e != null) {
            ScriptDefaults.mc().field_71441_e.func_72882_A();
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
         return ScriptDefaults.mc().field_71439_g == null ? 0 : ScriptDefaults.mc().field_71439_g.field_71071_by.field_70461_c;
      }

      public static void setSlot(int var0) {
         if (ScriptDefaults.mc().field_71439_g != null && var0 >= 0 && var0 < 9) {
            ScriptDefaults.mc().field_71439_g.field_71071_by.field_70461_c = var0;
         }
      }

      public static void click(int var0, int var1, int var2) {
         if (ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71442_b != null) {
            ScriptDefaults.mc()
               .field_71442_b
               .func_78753_a(ScriptDefaults.mc().field_71439_g.field_71070_bA.field_75152_c, var0, var1, var2, ScriptDefaults.mc().field_71439_g);
         }
      }

      public static ItemStack getStackInSlot(int var0) {
         return ScriptDefaults.mc().field_71439_g != null && var0 >= 0 && var0 < ScriptDefaults.mc().field_71439_g.field_71071_by.func_70302_i_()
            ? ItemStack.of(ScriptDefaults.mc().field_71439_g.field_71071_by.func_70301_a(var0))
            : null;
      }

      public static int getSize() {
         return ScriptDefaults.mc().field_71439_g == null ? 0 : ScriptDefaults.mc().field_71439_g.field_71071_by.field_70462_a.length;
      }

      public static List<String> getBookContents() {
         if (!(ScriptDefaults.mc().field_71462_r instanceof GuiScreenBook)) {
            return null;
         }

         List var0 = null;

         try {
            for (Field var4 : GuiScreenBook.class.getDeclaredFields()) {
               if (var4.getType() == List.class) {
                  var4.setAccessible(true);
                  var0 = (List)var4.get(ScriptDefaults.mc().field_71462_r);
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
         int var7 = Math.min(128 / ScriptDefaults.mc().field_71466_p.field_78288_b, var0.size());

         for (int var8 = 0; var8 < var7; var8++) {
            Object var9 = var0.get(var8);
            if (var9 instanceof IChatComponent) {
               var6.add(((IChatComponent)var9).func_150260_c());
            }
         }

         return var6.isEmpty() ? null : var6;
      }

      public static String getChest() {
         return ScriptDefaults.mc().field_71462_r instanceof GuiChest && ScriptDefaults.mc().field_71439_g.field_71070_bA instanceof ContainerChest
            ? ((ContainerChest)ScriptDefaults.mc().field_71439_g.field_71070_bA).func_85151_d().func_145748_c_().func_150260_c()
            : "";
      }

      public static String getContainer() {
         String var0 = getChest();
         return !var0.isEmpty() ? var0 : ScriptDefaults.client.getScreen();
      }

      public static int getChestSize() {
         return ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71070_bA instanceof ContainerChest
            ? ((ContainerChest)ScriptDefaults.mc().field_71439_g.field_71070_bA).func_85151_d().func_70302_i_()
            : 0;
      }

      public static ItemStack getStackInChestSlot(int var0) {
         if (ScriptDefaults.mc().field_71439_g != null && ScriptDefaults.mc().field_71439_g.field_71070_bA instanceof ContainerChest) {
            IInventory var1 = ((ContainerChest)ScriptDefaults.mc().field_71439_g.field_71070_bA).func_85151_d();
            return var0 >= 0 && var0 < var1.func_70302_i_() ? ItemStack.of(var1.func_70301_a(var0)) : null;
         } else {
            return null;
         }
      }

      public static void open() {
         if (ScriptDefaults.mc().field_71439_g != null) {
            ScriptDefaults.mc().func_147108_a(new GuiInventory(ScriptDefaults.mc().field_71439_g));
         }
      }
   }

   public static class keybinds {
      private static KeyBinding binding(String var0) {
         GameSettings var1 = ScriptDefaults.mc().field_71474_y;
         switch (var0.toLowerCase()) {
            case S.d("yiK9rpWJA19bTf9prQ4=", 1518047900):
               return var1.field_74351_w;
            case S.d("PkzEAOtPemA=", -1782965273):
               return var1.field_74368_y;
            case S.d("HLsezc5W8Cc=", -1328428416):
               return var1.field_74370_x;
            case S.d("N5wQmfLEEhveFQ==", 1984106461):
               return var1.field_74366_z;
            case S.d("uIpwr1C+XL4=", 889931705):
               return var1.field_74314_A;
            case S.d("4jR6T3D3DLi6qg==", 1097499104):
               return var1.field_74311_E;
            case S.d("kTq75VE+qzfRqTWN", -2090861106):
               return var1.field_151444_V;
            case S.d("W1K86956IET3qy8W", -582195845):
               return var1.field_74312_F;
            case S.d("bSn8vH9m", 1505889128):
               return var1.field_74313_G;
            case S.d("prQsjYhn0Rw=", -263699238):
               return var1.field_74316_C;
            case S.d("hEYtv64ltxF5LvU1kvYES18h", -1830290211):
               return var1.field_151445_Q;
            case S.d("ZcRfwZz9nts=", 89399723):
               return var1.field_74310_D;
            case S.d("H1yrhbSfuWzp3UH+tJU=", 1987556699):
               return var1.field_74323_J;
            case S.d("77Pm5mrrNH8=", -2014332112):
            case S.d("eg2vLo2EMmdiD+731YHTwg2w", 1199023827):
               return var1.field_74322_I;
            case S.d("T9vQh/2YFXltZFiAihQD+TjzqaA=", 1723122293):
               return var1.field_74321_H;
            case S.d("fXwG/+WwmAaOJ1mVuOmdHNK9edaM0g==", 1493819658):
               return var1.field_151457_aa;
            case S.d("sDpMhES1p6YxklEg39KXibUCUOo=", 577929473):
               return var1.field_151447_Z;
            default:
               if (var0.toLowerCase().startsWith(S.d("ZtZ/glIAxOeO+TgY", -1657275780))) {
                  try {
                     return var1.field_151456_ac[Integer.parseInt(var0.substring(6).trim()) - 1];
                  } catch (Exception var5) {
                     return null;
                  }
               } else {
                  return null;
               }
         }
      }

      public static int getKeyCode(String var0) {
         KeyBinding var1 = binding(var0);
         return var1 == null ? 0 : var1.func_151463_i();
      }

      public static int getKeyIndex(String var0) {
         return Keyboard.getKeyIndex(var0.toUpperCase());
      }

      public static boolean isPressed(String var0) {
         KeyBinding var1 = binding(var0);
         return var1 != null && var1.func_151470_d();
      }

      public static void setPressed(String var0, boolean var1) {
         KeyBinding var2 = binding(var0);
         if (var2 != null) {
            KeyBinding.func_74510_a(var2.func_151463_i(), var1);
         }
      }

      public static void onTick(String var0) {
         KeyBinding var1 = binding(var0);
         if (var1 != null) {
            KeyBinding.func_74507_a(var1.func_151463_i());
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
         KeyBinding.func_74507_a(ScriptDefaults.mc().field_71474_y.field_74312_F.func_151463_i());
      }

      public static void rightClick() {
         KeyBinding.func_74507_a(ScriptDefaults.mc().field_71474_y.field_74313_G.func_151463_i());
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
         var1.put(S.d("KMouBn56jW0A5yjO3Do=", 1416405389), new ArrayList<>(ScriptManager.get().names()));
         return var1;
      }
   }

   public static class render {
      public static int getFontWidth(String var0) {
         return ScriptDefaults.mc().field_71466_p.func_78256_a(var0);
      }

      public static int getFontHeight() {
         return ScriptDefaults.mc().field_71466_p.field_78288_b;
      }

      public static void text2d(String var0, float var1, float var2, float var3, int var4, boolean var5) {
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b(var1, var2, 0.0F);
         GlStateManager.func_179152_a(var3, var3, 1.0F);
         ScriptDefaults.mc().field_71466_p.func_175065_a(var0, 0.0F, 0.0F, var4, var5);
         GlStateManager.func_179121_F();
      }

      public static void rect(float var0, float var1, float var2, float var3, int var4) {
         Gui.func_73734_a(Math.round(var0), Math.round(var1), Math.round(var2), Math.round(var3), var4);
      }

      public static void roundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
         rect(var0, var1, var2, var3, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5) {
         gradientRect(var0, var1, var2, var3, var4, var4, var5, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7) {
         GlStateManager.func_179090_x();
         GlStateManager.func_179147_l();
         GlStateManager.func_179118_c();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179103_j(7425);
         Tessellator var8 = Tessellator.func_178181_a();
         WorldRenderer var9 = var8.func_178180_c();
         var9.func_181668_a(7, DefaultVertexFormats.field_181706_f);
         vertex(var9, var2, var1, var5);
         vertex(var9, var0, var1, var4);
         vertex(var9, var0, var3, var7);
         vertex(var9, var2, var3, var6);
         var8.func_78381_a();
         GlStateManager.func_179103_j(7424);
         GlStateManager.func_179141_d();
         GlStateManager.func_179098_w();
      }

      private static void vertex(WorldRenderer var0, float var1, float var2, int var3) {
         var0.func_181662_b(var1, var2, 0.0).func_181669_b(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, var3 >>> 24).func_181675_d();
      }

      public static void line2D(double var0, double var2, double var4, double var6, float var8, int var9) {
         GlStateManager.func_179090_x();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GL11.glLineWidth(var8);
         Tessellator var10 = Tessellator.func_178181_a();
         WorldRenderer var11 = var10.func_178180_c();
         var11.func_181668_a(1, DefaultVertexFormats.field_181706_f);
         var11.func_181662_b(var0, var2, 0.0).func_181669_b(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).func_181675_d();
         var11.func_181662_b(var4, var6, 0.0).func_181669_b(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).func_181675_d();
         var10.func_78381_a();
         GL11.glLineWidth(1.0F);
         GlStateManager.func_179098_w();
      }

      public static void item(ItemStack var0, float var1, float var2, float var3) {
         if (var0 != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var1, var2, 0.0F);
            GlStateManager.func_179152_a(var3, var3, 1.0F);
            HudStyle.beforeItems();
            RenderHelper.func_74520_c();
            ScriptDefaults.mc().func_175599_af().func_180450_b(var0.stack, 0, 0);
            ScriptDefaults.mc().func_175599_af().func_180453_a(ScriptDefaults.mc().field_71466_p, var0.stack, 0, 0, null);
            RenderHelper.func_74518_a();
            HudStyle.afterItems();
            GlStateManager.func_179121_F();
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      public static double[] getRotations() {
         net.minecraft.entity.Entity var0 = ScriptDefaults.mc().func_175606_aa();
         return var0 == null ? new double[2] : new double[]{var0.field_70177_z, var0.field_70125_A};
      }

      public static double[] getCameraRotations() {
         return getRotations();
      }

      public static Vec3 getPosition() {
         RenderManager var0 = ScriptDefaults.mc().func_175598_ae();
         return new Vec3(var0.field_78730_l, var0.field_78731_m, var0.field_78728_n);
      }

      public static void block(Vec3 var0, int var1, boolean var2, boolean var3) {
         block((int)Math.floor(var0.x), (int)Math.floor(var0.y), (int)Math.floor(var0.z), var1, var2, var3);
      }

      public static void block(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
         box(new AxisAlignedBB(var0, var1, var2, var0 + 1, var1 + 1, var2 + 1), var3, var4, var5);
      }

      public static void entity(Entity var0, int var1, float var2, boolean var3, boolean var4) {
         net.minecraft.entity.Entity var5 = var0.entity;
         double var6 = var5.field_70142_S + (var5.field_70165_t - var5.field_70142_S) * var2 - var5.field_70165_t;
         double var8 = var5.field_70137_T + (var5.field_70163_u - var5.field_70137_T) * var2 - var5.field_70163_u;
         double var10 = var5.field_70136_U + (var5.field_70161_v - var5.field_70136_U) * var2 - var5.field_70161_v;
         box(var5.func_174813_aQ().func_72317_d(var6, var8, var10), var1, var3, var4);
      }

      public static void tracer(Entity var0, float var1, int var2, float var3) {
         net.minecraft.entity.Entity var4 = var0.entity;
         Vec3 var5 = getPosition();
         double var6 = var4.field_70142_S + (var4.field_70165_t - var4.field_70142_S) * var1;
         double var8 = var4.field_70137_T + (var4.field_70163_u - var4.field_70137_T) * var1 + var4.field_70131_O / 2.0F;
         double var10 = var4.field_70136_U + (var4.field_70161_v - var4.field_70136_U) * var1;
         net.minecraft.util.Vec3 var12 = ScriptDefaults.mc().func_175606_aa().func_70676_i(var1);
         line3D(
            var5.x + var12.field_72450_a,
            var5.y + ScriptDefaults.mc().func_175606_aa().func_70047_e() + var12.field_72448_b,
            var5.z + var12.field_72449_c,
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
         Tessellator var15 = Tessellator.func_178181_a();
         WorldRenderer var16 = var15.func_178180_c();
         var16.func_181668_a(1, DefaultVertexFormats.field_181706_f);
         var16.func_181662_b(var0 - var14.x, var2 - var14.y, var4 - var14.z)
            .func_181669_b(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24)
            .func_181675_d();
         var16.func_181662_b(var6 - var14.x, var8 - var14.y, var10 - var14.z)
            .func_181669_b(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24)
            .func_181675_d();
         var15.func_78381_a();
         GL11.glLineWidth(1.0F);
         end3d();
      }

      public static boolean isInView(Entity var0) {
         Frustum var1 = new Frustum();
         Vec3 var2 = getPosition();
         var1.func_78547_a(var2.x, var2.y, var2.z);
         return var1.func_78546_a(var0.entity.func_174813_aQ());
      }

      private static void box(AxisAlignedBB var0, int var1, boolean var2, boolean var3) {
         Vec3 var4 = getPosition();
         AxisAlignedBB var5 = var0.func_72317_d(-var4.x, -var4.y, -var4.z);
         begin3d();
         float var6 = (var1 >> 16 & 0xFF) / 255.0F;
         float var7 = (var1 >> 8 & 0xFF) / 255.0F;
         float var8 = (var1 & 0xFF) / 255.0F;
         float var9 = (var1 >>> 24) / 255.0F;
         if (var9 == 0.0F) {
            var9 = 1.0F;
         }

         if (var3) {
            GlStateManager.func_179131_c(var6, var7, var8, var9 * 0.25F);
            Tessellator var10 = Tessellator.func_178181_a();
            WorldRenderer var11 = var10.func_178180_c();
            var11.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            double[][] var12 = new double[][]{
               {
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72334_f,
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72334_f
               },
               {
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72339_c,
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72334_f,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72334_f,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72339_c
               },
               {
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72339_c,
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72339_c
               },
               {
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72334_f,
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72334_f,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72334_f,
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72334_f
               },
               {
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72339_c,
                     var5.field_72340_a,
                     var5.field_72338_b,
                     var5.field_72334_f,
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72334_f,
                     var5.field_72340_a,
                     var5.field_72337_e,
                     var5.field_72339_c
               },
               {
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72339_c,
                     var5.field_72336_d,
                     var5.field_72337_e,
                     var5.field_72334_f,
                     var5.field_72336_d,
                     var5.field_72338_b,
                     var5.field_72334_f
               }
            };

            for (double[] var16 : var12) {
               for (byte var17 = 0; var17 < 12; var17 += 3) {
                  var11.func_181662_b(var16[var17], var16[var17 + 1], var16[var17 + 2]).func_181675_d();
               }
            }

            var10.func_78381_a();
         }

         if (var2) {
            GlStateManager.func_179131_c(var6, var7, var8, var9);
            GL11.glLineWidth(1.5F);
            RenderGlobal.func_181561_a(var5);
            GL11.glLineWidth(1.0F);
         }

         end3d();
      }

      private static void begin3d() {
         GlStateManager.func_179094_E();
         GlStateManager.func_179090_x();
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179097_i();
         GlStateManager.func_179132_a(false);
         GlStateManager.func_179129_p();
      }

      private static void end3d() {
         GlStateManager.func_179089_o();
         GlStateManager.func_179132_a(true);
         GlStateManager.func_179126_j();
         GlStateManager.func_179098_w();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.func_179121_F();
      }
   }

   public static class util {
      public static final String colorSymbol = S.d("nqY=", -129821891);

      public static String color(String var0) {
         return var0 == null
            ? ""
            : var0.replaceAll(S.d("3XDDIPpSbTjURAZSc8BAZgBKDqr6Pn0/ddnjcGz6ji/4tPoE/ZtOxkXlxBs=", 2019108356), S.d("aiQOFQ+Y", 269394293));
      }

      public static String strip(String var0) {
         return var0 == null ? "" : EnumChatFormatting.func_110646_a(var0);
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
         return ScriptDefaults.mc().field_71441_e == null ? "" : ScriptDefaults.mc().field_71441_e.field_73011_w.func_80007_l();
      }

      public static List<Entity> getEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().field_71441_e != null) {
            for (net.minecraft.entity.Entity var2 : ScriptDefaults.mc().field_71441_e.field_72996_f) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static Entity getEntityById(int var0) {
         return ScriptDefaults.mc().field_71441_e == null ? null : Entity.of(ScriptDefaults.mc().field_71441_e.func_73045_a(var0));
      }

      public static List<Entity> getPlayerEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().field_71441_e != null) {
            for (EntityPlayer var2 : ScriptDefaults.mc().field_71441_e.field_73010_i) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static List<NetworkPlayer> getNetworkPlayers() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().func_147114_u() != null) {
            for (NetworkPlayerInfo var2 : ScriptDefaults.mc().func_147114_u().func_175106_d()) {
               var0.add(new NetworkPlayer(var2));
            }
         }

         return var0;
      }

      public static List<String> getScoreboard() {
         if (ScriptDefaults.mc().field_71441_e == null) {
            return null;
         }

         Scoreboard var0 = ScriptDefaults.mc().field_71441_e.func_96441_U();
         ScoreObjective var1 = var0.func_96539_a(1);
         if (var1 == null) {
            return null;
         }

         ArrayList var2 = new ArrayList();
         var2.add(var1.func_96678_d());
         ArrayList var3 = new ArrayList(var0.func_96534_i(var1));

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            Score var5 = (Score)var3.get(var4);
            if (var5.func_96653_e() != null && !var5.func_96653_e().startsWith(S.d("83A=", 175603695))) {
               var2.add(ScorePlayerTeam.func_96667_a(var0.func_96509_i(var5.func_96653_e()), var5.func_96653_e()));
            }
         }

         return var2;
      }

      public static Map<String, List<String>> getTeams() {
         LinkedHashMap var0 = new LinkedHashMap();
         if (ScriptDefaults.mc().field_71441_e != null) {
            for (ScorePlayerTeam var2 : ScriptDefaults.mc().field_71441_e.func_96441_U().func_96525_g()) {
               var0.put(var2.func_96661_b(), new ArrayList(var2.func_96670_d()));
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
