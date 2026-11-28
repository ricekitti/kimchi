package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Conditions;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_9;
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
      return Minecraft.getMinecraft();
   }

   public static class bedwars {
      public static boolean isInGame() {
         return Recovered_9.ownBedAlive() != null;
      }

      public static String getMap() {
         return Recovered_1m.currentMap();
      }

      public static int[] getBuildLimit(String var0) {
         int[] var1 = Recovered_1m.limitsFor(var0);
         return var1 == null ? null : (int[])var1.clone();
      }

      public static int[] getBuildLimit() {
         int[] var0 = Recovered_1m.currentLimits();
         return var0 == null ? null : (int[])var0.clone();
      }

      public static boolean setBuildLimit(String var0, int var1, int var2) {
         return Recovered_1m.setLimits(var0, var1, var2);
      }

      public static boolean resetBuildLimit(String var0) {
         return Recovered_1m.removeLimits(var0);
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
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.addChatMessage(new ChatComponentText(ScriptDefaults.util.color(var0)));
         }
      }

      public static void print(Object var0) {
         print(String.valueOf(var0));
      }

      public static void print(String var0, int var1) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(ScriptDefaults.util.color(var0)), var1);
         }
      }

      public static void print(Message var0) {
         if (ScriptDefaults.mc().thePlayer != null && var0 != null) {
            ScriptDefaults.mc().thePlayer.addChatMessage(var0.component);
         }
      }

      public static void chat(String var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.sendChatMessage(var0);
         }
      }

      public static void log(Object var0) {
         LogManager.getLogger(S.d("MixH/ZszlJF2jkKcWawIJz/kTEax2FeZw8k=", -805801460)).info(String.valueOf(var0));
      }

      public static Entity getPlayer() {
         return Entity.of(ScriptDefaults.mc().thePlayer);
      }

      public static String getScreen() {
         GuiScreen var0 = ScriptDefaults.mc().currentScreen;
         return var0 == null ? "" : var0.getClass().getSimpleName();
      }

      public static void closeScreen() {
         if (ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().currentScreen != null) {
            ScriptDefaults.mc().thePlayer.closeScreen();
         }
      }

      public static void sendPacket(CPacket var0) {
         Packet var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().getNetHandler() != null) {
            ScriptDefaults.mc().getNetHandler().addToSendQueue(var1);
         }
      }

      public static void sendPacketNoEvent(CPacket var0) {
         Packet var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().getNetHandler() != null) {
            ScriptManager.sendingNoEvent = true;

            try {
               ScriptDefaults.mc().getNetHandler().addToSendQueue(var1);
            } finally {
               ScriptManager.sendingNoEvent = false;
            }
         }
      }

      public static void setRotations(float var0, float var1) {
         RotationManager.get().aim(ScriptDefaults.class, 20, var0, var1, movementFix);
      }

      public static void setYaw(float var0) {
         setRotations(var0, getServerPitch() != null ? getServerPitch() : ScriptDefaults.mc().thePlayer.rotationPitch);
      }

      public static void setPitch(float var0) {
         setRotations(getServerYaw() != null ? getServerYaw() : ScriptDefaults.mc().thePlayer.rotationYaw, var0);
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
         return new int[]{var0.getScaledWidth(), var0.getScaledHeight(), var0.getScaleFactor()};
      }

      public static boolean isMoving() {
         return ScriptDefaults.mc().thePlayer != null
            && (ScriptDefaults.mc().thePlayer.movementInput.moveForward != 0.0F || ScriptDefaults.mc().thePlayer.movementInput.moveStrafe != 0.0F);
      }

      public static boolean isDiagonal() {
         return ScriptDefaults.mc().thePlayer != null
            && ScriptDefaults.mc().thePlayer.movementInput.moveForward != 0.0F
            && ScriptDefaults.mc().thePlayer.movementInput.moveStrafe != 0.0F;
      }

      public static float getForward() {
         return ScriptDefaults.mc().thePlayer == null ? 0.0F : ScriptDefaults.mc().thePlayer.movementInput.moveForward;
      }

      public static float getStrafe() {
         return ScriptDefaults.mc().thePlayer == null ? 0.0F : ScriptDefaults.mc().thePlayer.movementInput.moveStrafe;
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
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.setJumping(var0);
         }
      }

      public static boolean isJump() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.movementInput.jump;
      }

      public static void setSneak(boolean var0) {
         sneak = var0;
      }

      public static void setSneaking(boolean var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.setSneaking(var0);
         }
      }

      public static boolean isSneak() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.movementInput.sneak;
      }

      public static void setSprinting(boolean var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.setSprinting(var0);
         }
      }

      public static void jump() {
         if (ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.onGround) {
            ScriptDefaults.mc().thePlayer.jump();
         }
      }

      public static void swing() {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.swingItem();
         }
      }

      public static void attack(Entity var0) {
         if (ScriptDefaults.mc().thePlayer != null && var0 != null && ScriptDefaults.mc().playerController != null) {
            ScriptDefaults.mc().thePlayer.swingItem();
            ScriptDefaults.mc().playerController.attackEntity(ScriptDefaults.mc().thePlayer, var0.entity);
         }
      }

      public static long time() {
         return System.currentTimeMillis();
      }

      public static int ping() {
         if (ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().getNetHandler() != null) {
            NetworkPlayerInfo var0 = ScriptDefaults.mc().getNetHandler().getPlayerInfo(ScriptDefaults.mc().thePlayer.getUniqueID());
            return var0 == null ? 0 : Math.max(0, var0.getResponseTime());
         } else {
            return 0;
         }
      }

      public static String getServerIP() {
         return ScriptDefaults.mc().getCurrentServerData() == null ? "" : ScriptDefaults.mc().getCurrentServerData().serverIP;
      }

      public static String getUser() {
         return ScriptDefaults.mc().getSession().getUsername();
      }

      public static int getFPS() {
         return Minecraft.getDebugFPS();
      }

      public static boolean isSinglePlayer() {
         return ScriptDefaults.mc().isSingleplayer();
      }

      public static boolean isCreative() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.capabilities.isCreativeMode;
      }

      public static boolean isHudHidden() {
         return ScriptDefaults.mc().gameSettings.hideGUI;
      }

      public static boolean isSpectator() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.isSpectator();
      }

      public static boolean isFlying() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.capabilities.isFlying;
      }

      public static void setFlying(boolean var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.capabilities.isFlying = var0;
         }
      }

      public static boolean allowFlying() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.capabilities.allowFlying;
      }

      public static boolean allowEditing() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.capabilities.allowEdit;
      }

      public static boolean isRiding() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.ridingEntity != null;
      }

      public static boolean inFocus() {
         return Display.isActive();
      }

      public static Vec3 getMotion() {
         return ScriptDefaults.mc().thePlayer == null
            ? new Vec3(0.0, 0.0, 0.0)
            : new Vec3(ScriptDefaults.mc().thePlayer.motionX, ScriptDefaults.mc().thePlayer.motionY, ScriptDefaults.mc().thePlayer.motionZ);
      }

      public static void setMotion(double var0, double var2, double var4) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.motionX = var0;
            ScriptDefaults.mc().thePlayer.motionY = var2;
            ScriptDefaults.mc().thePlayer.motionZ = var4;
         }
      }

      public static void multiplyMotion(double var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.motionX *= var0;
            ScriptDefaults.mc().thePlayer.motionZ *= var0;
         }
      }

      public static void setSpeed(double var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            EntityPlayerSP var2 = ScriptDefaults.mc().thePlayer;
            float var3 = var2.rotationYaw;
            float var4 = var2.movementInput.moveForward;
            float var5 = var2.movementInput.moveStrafe;
            if (var4 != 0.0F || var5 != 0.0F) {
               var3 += (var4 < 0.0F ? 180.0F : 0.0F)
                  + (
                     var5 > 0.0F
                        ? (var4 == 0.0F ? -90.0F : (var4 > 0.0F ? -45.0F : 45.0F))
                        : (var5 < 0.0F ? (var4 == 0.0F ? 90.0F : (var4 > 0.0F ? 45.0F : -45.0F)) : 0.0F)
                  );
            }

            double var6 = Math.toRadians(var3);
            var2.motionX = -Math.sin(var6) * var0;
            var2.motionZ = Math.cos(var6) * var0;
         }
      }

      public static void dropItem(boolean var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.dropOneItem(var0);
         }
      }

      public static int getItemInUseCount() {
         return ScriptDefaults.mc().thePlayer == null ? 0 : ScriptDefaults.mc().thePlayer.getItemInUseCount();
      }

      public static int getItemInUseDuration() {
         return ScriptDefaults.mc().thePlayer == null ? 0 : ScriptDefaults.mc().thePlayer.getItemInUseDuration();
      }

      public static void removePotionEffect(int var0) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.removePotionEffectClient(var0);
         }
      }

      public static void playSound(String var0, float var1, float var2) {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().thePlayer.playSound(var0, var1, var2);
         }
      }

      public static float[] getRotationsToEntity(Entity var0) {
         net.minecraft.entity.Entity var1 = var0.entity;
         return rotationsTo(var1.posX, var1.posY + var1.getEyeHeight() * 0.9, var1.posZ);
      }

      public static float[] getRotationsToBlock(Vec3 var0) {
         return rotationsTo(Math.floor(var0.x) + 0.5, Math.floor(var0.y) + 0.5, Math.floor(var0.z) + 0.5);
      }

      private static float[] rotationsTo(double var0, double var2, double var4) {
         EntityPlayerSP var6 = ScriptDefaults.mc().thePlayer;
         double var7 = var0 - var6.posX;
         double var9 = var2 - (var6.posY + var6.getEyeHeight());
         double var11 = var4 - var6.posZ;
         float var13 = (float)Math.toDegrees(Math.atan2(var11, var7)) - 90.0F;
         float var14 = (float)(-Math.toDegrees(Math.atan2(var9, Math.sqrt(var7 * var7 + var11 * var11))));
         return new float[]{MathHelper.wrapAngleTo180_float(var13), var14};
      }

      public static void async(Runnable var0) {
         Thread var1 = new Thread(var0, S.d("gAgXk9gMIraDehlXSQ/iJDeTLCuyuZHeZKM=", 311090237));
         var1.setDaemon(true);
         var1.start();
      }

      public static void sleep(long var0) {
         if (!ScriptDefaults.mc().isCallingFromMinecraftThread()) {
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
         if (ScriptDefaults.mc().theWorld != null) {
            ScriptDefaults.mc().theWorld.sendQuittingDisconnectingPacket();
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
         return ScriptDefaults.mc().thePlayer == null ? 0 : ScriptDefaults.mc().thePlayer.inventory.currentItem;
      }

      public static void setSlot(int var0) {
         if (ScriptDefaults.mc().thePlayer != null && var0 >= 0 && var0 < 9) {
            ScriptDefaults.mc().thePlayer.inventory.currentItem = var0;
         }
      }

      public static void click(int var0, int var1, int var2) {
         if (ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().playerController != null) {
            ScriptDefaults.mc()
               .playerController
               .windowClick(ScriptDefaults.mc().thePlayer.openContainer.windowId, var0, var1, var2, ScriptDefaults.mc().thePlayer);
         }
      }

      public static ItemStack getStackInSlot(int var0) {
         return ScriptDefaults.mc().thePlayer != null && var0 >= 0 && var0 < ScriptDefaults.mc().thePlayer.inventory.getSizeInventory()
            ? ItemStack.of(ScriptDefaults.mc().thePlayer.inventory.getStackInSlot(var0))
            : null;
      }

      public static int getSize() {
         return ScriptDefaults.mc().thePlayer == null ? 0 : ScriptDefaults.mc().thePlayer.inventory.mainInventory.length;
      }

      public static List<String> getBookContents() {
         if (!(ScriptDefaults.mc().currentScreen instanceof GuiScreenBook)) {
            return null;
         }

         List var0 = null;

         try {
            for (Field var4 : GuiScreenBook.class.getDeclaredFields()) {
               if (var4.getType() == List.class) {
                  var4.setAccessible(true);
                  var0 = (List)var4.get(ScriptDefaults.mc().currentScreen);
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
         int var7 = Math.min(128 / ScriptDefaults.mc().fontRendererObj.FONT_HEIGHT, var0.size());

         for (int var8 = 0; var8 < var7; var8++) {
            Object var9 = var0.get(var8);
            if (var9 instanceof IChatComponent) {
               var6.add(((IChatComponent)var9).getUnformattedText());
            }
         }

         return var6.isEmpty() ? null : var6;
      }

      public static String getChest() {
         return ScriptDefaults.mc().currentScreen instanceof GuiChest && ScriptDefaults.mc().thePlayer.openContainer instanceof ContainerChest
            ? ((ContainerChest)ScriptDefaults.mc().thePlayer.openContainer).getLowerChestInventory().getDisplayName().getUnformattedText()
            : "";
      }

      public static String getContainer() {
         String var0 = getChest();
         return !var0.isEmpty() ? var0 : ScriptDefaults.client.getScreen();
      }

      public static int getChestSize() {
         return ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.openContainer instanceof ContainerChest
            ? ((ContainerChest)ScriptDefaults.mc().thePlayer.openContainer).getLowerChestInventory().getSizeInventory()
            : 0;
      }

      public static ItemStack getStackInChestSlot(int var0) {
         if (ScriptDefaults.mc().thePlayer != null && ScriptDefaults.mc().thePlayer.openContainer instanceof ContainerChest) {
            IInventory var1 = ((ContainerChest)ScriptDefaults.mc().thePlayer.openContainer).getLowerChestInventory();
            return var0 >= 0 && var0 < var1.getSizeInventory() ? ItemStack.of(var1.getStackInSlot(var0)) : null;
         } else {
            return null;
         }
      }

      public static void open() {
         if (ScriptDefaults.mc().thePlayer != null) {
            ScriptDefaults.mc().displayGuiScreen(new GuiInventory(ScriptDefaults.mc().thePlayer));
         }
      }
   }

   public static class keybinds {
      private static KeyBinding binding(String var0) {
         GameSettings var1 = ScriptDefaults.mc().gameSettings;
         switch (var0.toLowerCase()) {
            case S.d("LlPut2ICfJ/dLt3MgbI=", -2140426765):
               return var1.keyBindForward;
            case S.d("it/qwqVwwaw=", -61228910):
               return var1.keyBindBack;
            case S.d("MO7+zpw6+JY=", 1134552463):
               return var1.keyBindLeft;
            case S.d("urjAQdhEI5zwOQ==", -619323117):
               return var1.keyBindRight;
            case S.d("eVLNMwDnNxI=", 1680341945):
               return var1.keyBindJump;
            case S.d("osLyjQlPU9MGfg==", -623515386):
               return var1.keyBindSneak;
            case S.d("Rg0iyZlr6DSOSk5d", 283068434):
               return var1.keyBindSprint;
            case S.d("njVCL66DZuQ8c4UT", -82137967):
               return var1.keyBindAttack;
            case S.d("QV5wnMeP", 1979703196):
               return var1.keyBindUseItem;
            case S.d("9YFqHzzoJWc=", -2122572428):
               return var1.keyBindDrop;
            case S.d("4RCXp9Srbl589UlX+ETZC9T1", -340330509):
               return var1.keyBindInventory;
            case S.d("InhRbKDSXpU=", -1166699285):
               return var1.keyBindChat;
            case S.d("wqxSqrKeZE8Odo/7r8k=", -201488669):
               return var1.keyBindCommand;
            case S.d("Wmy/H+WMwp0=", 122827844):
            case S.d("bDSuoElbdyGEvUqB3d8ehrIB", 1630126867):
               return var1.keyBindPickBlock;
            case S.d("Xod53WgdJ3Ki6JY7AFq51dqFwxA=", -1766694991):
               return var1.keyBindPlayerList;
            case S.d("YX+aOkOKlYazbllyBnoMsqaND2OdEg==", -1015046482):
               return var1.keyBindTogglePerspective;
            case S.d("+7dgQkd+8PsXfWxgHCYOU8mwf3o=", -876388828):
               return var1.keyBindScreenshot;
            default:
               if (var0.toLowerCase().startsWith(S.d("FdgGhqQH87duWMaG", -1132887258))) {
                  try {
                     return var1.keyBindsHotbar[Integer.parseInt(var0.substring(6).trim()) - 1];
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
         return var1 == null ? 0 : var1.getKeyCode();
      }

      public static int getKeyIndex(String var0) {
         return Keyboard.getKeyIndex(var0.toUpperCase());
      }

      public static boolean isPressed(String var0) {
         KeyBinding var1 = binding(var0);
         return var1 != null && var1.isKeyDown();
      }

      public static void setPressed(String var0, boolean var1) {
         KeyBinding var2 = binding(var0);
         if (var2 != null) {
            KeyBinding.setKeyBindState(var2.getKeyCode(), var1);
         }
      }

      public static void onTick(String var0) {
         KeyBinding var1 = binding(var0);
         if (var1 != null) {
            KeyBinding.onTick(var1.getKeyCode());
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
         KeyBinding.onTick(ScriptDefaults.mc().gameSettings.keyBindAttack.getKeyCode());
      }

      public static void rightClick() {
         KeyBinding.onTick(ScriptDefaults.mc().gameSettings.keyBindUseItem.getKeyCode());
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
         var1.put(S.d("B1wPb8EG9vI/Lm3Sz9E=", -1041712663), new ArrayList<>(ScriptManager.get().names()));
         return var1;
      }
   }

   public static class render {
      public static int getFontWidth(String var0) {
         return ScriptDefaults.mc().fontRendererObj.getStringWidth(var0);
      }

      public static int getFontHeight() {
         return ScriptDefaults.mc().fontRendererObj.FONT_HEIGHT;
      }

      public static void text2d(String var0, float var1, float var2, float var3, int var4, boolean var5) {
         GlStateManager.pushMatrix();
         GlStateManager.translate(var1, var2, 0.0F);
         GlStateManager.scale(var3, var3, 1.0F);
         ScriptDefaults.mc().fontRendererObj.drawString(var0, 0.0F, 0.0F, var4, var5);
         GlStateManager.popMatrix();
      }

      public static void rect(float var0, float var1, float var2, float var3, int var4) {
         Gui.drawRect(Math.round(var0), Math.round(var1), Math.round(var2), Math.round(var3), var4);
      }

      public static void roundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
         rect(var0, var1, var2, var3, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5) {
         gradientRect(var0, var1, var2, var3, var4, var4, var5, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7) {
         GlStateManager.disableTexture2D();
         GlStateManager.enableBlend();
         GlStateManager.disableAlpha();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.shadeModel(7425);
         Tessellator var8 = Tessellator.getInstance();
         WorldRenderer var9 = var8.getWorldRenderer();
         var9.begin(7, DefaultVertexFormats.POSITION_COLOR);
         vertex(var9, var2, var1, var5);
         vertex(var9, var0, var1, var4);
         vertex(var9, var0, var3, var7);
         vertex(var9, var2, var3, var6);
         var8.draw();
         GlStateManager.shadeModel(7424);
         GlStateManager.enableAlpha();
         GlStateManager.enableTexture2D();
      }

      private static void vertex(WorldRenderer var0, float var1, float var2, int var3) {
         var0.pos(var1, var2, 0.0).color(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, var3 >>> 24).endVertex();
      }

      public static void line2D(double var0, double var2, double var4, double var6, float var8, int var9) {
         GlStateManager.disableTexture2D();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GL11.glLineWidth(var8);
         Tessellator var10 = Tessellator.getInstance();
         WorldRenderer var11 = var10.getWorldRenderer();
         var11.begin(1, DefaultVertexFormats.POSITION_COLOR);
         var11.pos(var0, var2, 0.0).color(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).endVertex();
         var11.pos(var4, var6, 0.0).color(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).endVertex();
         var10.draw();
         GL11.glLineWidth(1.0F);
         GlStateManager.enableTexture2D();
      }

      public static void item(ItemStack var0, float var1, float var2, float var3) {
         if (var0 != null) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(var1, var2, 0.0F);
            GlStateManager.scale(var3, var3, 1.0F);
            HudStyle.beforeItems();
            RenderHelper.enableGUIStandardItemLighting();
            ScriptDefaults.mc().getRenderItem().renderItemAndEffectIntoGUI(var0.stack, 0, 0);
            ScriptDefaults.mc().getRenderItem().renderItemOverlayIntoGUI(ScriptDefaults.mc().fontRendererObj, var0.stack, 0, 0, null);
            RenderHelper.disableStandardItemLighting();
            HudStyle.afterItems();
            GlStateManager.popMatrix();
            GlStateManager.enableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      public static double[] getRotations() {
         net.minecraft.entity.Entity var0 = ScriptDefaults.mc().getRenderViewEntity();
         return var0 == null ? new double[2] : new double[]{var0.rotationYaw, var0.rotationPitch};
      }

      public static double[] getCameraRotations() {
         return getRotations();
      }

      public static Vec3 getPosition() {
         RenderManager var0 = ScriptDefaults.mc().getRenderManager();
         return new Vec3(var0.viewerPosX, var0.viewerPosY, var0.viewerPosZ);
      }

      public static void block(Vec3 var0, int var1, boolean var2, boolean var3) {
         block((int)Math.floor(var0.x), (int)Math.floor(var0.y), (int)Math.floor(var0.z), var1, var2, var3);
      }

      public static void block(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
         box(new AxisAlignedBB(var0, var1, var2, var0 + 1, var1 + 1, var2 + 1), var3, var4, var5);
      }

      public static void entity(Entity var0, int var1, float var2, boolean var3, boolean var4) {
         net.minecraft.entity.Entity var5 = var0.entity;
         double var6 = var5.lastTickPosX + (var5.posX - var5.lastTickPosX) * var2 - var5.posX;
         double var8 = var5.lastTickPosY + (var5.posY - var5.lastTickPosY) * var2 - var5.posY;
         double var10 = var5.lastTickPosZ + (var5.posZ - var5.lastTickPosZ) * var2 - var5.posZ;
         box(var5.getEntityBoundingBox().offset(var6, var8, var10), var1, var3, var4);
      }

      public static void tracer(Entity var0, float var1, int var2, float var3) {
         net.minecraft.entity.Entity var4 = var0.entity;
         Vec3 var5 = getPosition();
         double var6 = var4.lastTickPosX + (var4.posX - var4.lastTickPosX) * var1;
         double var8 = var4.lastTickPosY + (var4.posY - var4.lastTickPosY) * var1 + var4.height / 2.0F;
         double var10 = var4.lastTickPosZ + (var4.posZ - var4.lastTickPosZ) * var1;
         net.minecraft.util.Vec3 var12 = ScriptDefaults.mc().getRenderViewEntity().getLook(var1);
         line3D(
            var5.x + var12.xCoord,
            var5.y + ScriptDefaults.mc().getRenderViewEntity().getEyeHeight() + var12.yCoord,
            var5.z + var12.zCoord,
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
         Tessellator var15 = Tessellator.getInstance();
         WorldRenderer var16 = var15.getWorldRenderer();
         var16.begin(1, DefaultVertexFormats.POSITION_COLOR);
         var16.pos(var0 - var14.x, var2 - var14.y, var4 - var14.z).color(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24).endVertex();
         var16.pos(var6 - var14.x, var8 - var14.y, var10 - var14.z).color(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24).endVertex();
         var15.draw();
         GL11.glLineWidth(1.0F);
         end3d();
      }

      public static boolean isInView(Entity var0) {
         Frustum var1 = new Frustum();
         Vec3 var2 = getPosition();
         var1.setPosition(var2.x, var2.y, var2.z);
         return var1.isBoundingBoxInFrustum(var0.entity.getEntityBoundingBox());
      }

      private static void box(AxisAlignedBB var0, int var1, boolean var2, boolean var3) {
         Vec3 var4 = getPosition();
         AxisAlignedBB var5 = var0.offset(-var4.x, -var4.y, -var4.z);
         begin3d();
         float var6 = (var1 >> 16 & 0xFF) / 255.0F;
         float var7 = (var1 >> 8 & 0xFF) / 255.0F;
         float var8 = (var1 & 0xFF) / 255.0F;
         float var9 = (var1 >>> 24) / 255.0F;
         if (var9 == 0.0F) {
            var9 = 1.0F;
         }

         if (var3) {
            GlStateManager.color(var6, var7, var8, var9 * 0.25F);
            Tessellator var10 = Tessellator.getInstance();
            WorldRenderer var11 = var10.getWorldRenderer();
            var11.begin(7, DefaultVertexFormats.POSITION);
            double[][] var12 = new double[][]{
               {var5.minX, var5.minY, var5.minZ, var5.maxX, var5.minY, var5.minZ, var5.maxX, var5.minY, var5.maxZ, var5.minX, var5.minY, var5.maxZ},
               {var5.minX, var5.maxY, var5.minZ, var5.minX, var5.maxY, var5.maxZ, var5.maxX, var5.maxY, var5.maxZ, var5.maxX, var5.maxY, var5.minZ},
               {var5.minX, var5.minY, var5.minZ, var5.minX, var5.maxY, var5.minZ, var5.maxX, var5.maxY, var5.minZ, var5.maxX, var5.minY, var5.minZ},
               {var5.minX, var5.minY, var5.maxZ, var5.maxX, var5.minY, var5.maxZ, var5.maxX, var5.maxY, var5.maxZ, var5.minX, var5.maxY, var5.maxZ},
               {var5.minX, var5.minY, var5.minZ, var5.minX, var5.minY, var5.maxZ, var5.minX, var5.maxY, var5.maxZ, var5.minX, var5.maxY, var5.minZ},
               {var5.maxX, var5.minY, var5.minZ, var5.maxX, var5.maxY, var5.minZ, var5.maxX, var5.maxY, var5.maxZ, var5.maxX, var5.minY, var5.maxZ}
            };

            for (double[] var16 : var12) {
               for (byte var17 = 0; var17 < 12; var17 += 3) {
                  var11.pos(var16[var17], var16[var17 + 1], var16[var17 + 2]).endVertex();
               }
            }

            var10.draw();
         }

         if (var2) {
            GlStateManager.color(var6, var7, var8, var9);
            GL11.glLineWidth(1.5F);
            RenderGlobal.drawSelectionBoundingBox(var5);
            GL11.glLineWidth(1.0F);
         }

         end3d();
      }

      private static void begin3d() {
         GlStateManager.pushMatrix();
         GlStateManager.disableTexture2D();
         GlStateManager.disableLighting();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.disableCull();
      }

      private static void end3d() {
         GlStateManager.enableCull();
         GlStateManager.depthMask(true);
         GlStateManager.enableDepth();
         GlStateManager.enableTexture2D();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.popMatrix();
      }
   }

   public static class util {
      public static final String colorSymbol = S.d("KAA=", 775982641);

      public static String color(String var0) {
         return var0 == null
            ? ""
            : var0.replaceAll(S.d("Iif9iWNYItJYA8NcSDOIkBhMr1m1KOxoOmop1RDgc1t+MmbV/g4WiQAyDQU=", 1767733608), S.d("ca0bWxyH", 1286467237));
      }

      public static String strip(String var0) {
         return var0 == null ? "" : EnumChatFormatting.getTextWithoutFormattingCodes(var0);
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
         return ScriptDefaults.mc().theWorld == null ? "" : ScriptDefaults.mc().theWorld.provider.getDimensionName();
      }

      public static List<Entity> getEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().theWorld != null) {
            for (net.minecraft.entity.Entity var2 : ScriptDefaults.mc().theWorld.loadedEntityList) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static Entity getEntityById(int var0) {
         return ScriptDefaults.mc().theWorld == null ? null : Entity.of(ScriptDefaults.mc().theWorld.getEntityByID(var0));
      }

      public static List<Entity> getPlayerEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().theWorld != null) {
            for (EntityPlayer var2 : ScriptDefaults.mc().theWorld.playerEntities) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static List<NetworkPlayer> getNetworkPlayers() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().getNetHandler() != null) {
            for (NetworkPlayerInfo var2 : ScriptDefaults.mc().getNetHandler().getPlayerInfoMap()) {
               var0.add(new NetworkPlayer(var2));
            }
         }

         return var0;
      }

      public static List<String> getScoreboard() {
         if (ScriptDefaults.mc().theWorld == null) {
            return null;
         }

         Scoreboard var0 = ScriptDefaults.mc().theWorld.getScoreboard();
         ScoreObjective var1 = var0.getObjectiveInDisplaySlot(1);
         if (var1 == null) {
            return null;
         }

         ArrayList var2 = new ArrayList();
         var2.add(var1.getDisplayName());
         ArrayList var3 = new ArrayList(var0.getSortedScores(var1));

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            Score var5 = (Score)var3.get(var4);
            if (var5.getPlayerName() != null && !var5.getPlayerName().startsWith(S.d("DsU=", -664702614))) {
               var2.add(ScorePlayerTeam.formatPlayerName(var0.getPlayersTeam(var5.getPlayerName()), var5.getPlayerName()));
            }
         }

         return var2;
      }

      public static Map<String, List<String>> getTeams() {
         LinkedHashMap var0 = new LinkedHashMap();
         if (ScriptDefaults.mc().theWorld != null) {
            for (ScorePlayerTeam var2 : ScriptDefaults.mc().theWorld.getScoreboard().getTeams()) {
               var0.put(var2.getRegisteredName(), new ArrayList(var2.getMembershipCollection()));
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
