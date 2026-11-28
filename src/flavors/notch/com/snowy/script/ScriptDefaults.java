package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Conditions;
import com.snowy.z.Recovered_33;
import com.snowy.z.b;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class ScriptDefaults {
   static ave mc() {
      return ave.A();
   }

   public static class bedwars {
      public static boolean isInGame() {
         return b.ownBedAlive() != null;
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
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.a(new fa(ScriptDefaults.util.color(var0)));
         }
      }

      public static void print(Object var0) {
         print(String.valueOf(var0));
      }

      public static void print(String var0, int var1) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().q.d().a(new fa(ScriptDefaults.util.color(var0)), var1);
         }
      }

      public static void print(Message var0) {
         if (ScriptDefaults.mc().h != null && var0 != null) {
            ScriptDefaults.mc().h.a(var0.component);
         }
      }

      public static void chat(String var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.e(var0);
         }
      }

      public static void log(Object var0) {
         LogManager.getLogger(S.d("dXxBv4K+xUGQhgmilSK1//OTCx7zVTRrmFk=", -2091594826)).info(String.valueOf(var0));
      }

      public static Entity getPlayer() {
         return Entity.of(ScriptDefaults.mc().h);
      }

      public static String getScreen() {
         axu var0 = ScriptDefaults.mc().m;
         return var0 == null ? "" : var0.getClass().getSimpleName();
      }

      public static void closeScreen() {
         if (ScriptDefaults.mc().h != null && ScriptDefaults.mc().m != null) {
            ScriptDefaults.mc().h.n();
         }
      }

      public static void sendPacket(CPacket var0) {
         ff var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().u() != null) {
            ScriptDefaults.mc().u().a(var1);
         }
      }

      public static void sendPacketNoEvent(CPacket var0) {
         ff var1 = var0 == null ? null : var0.toMinecraft();
         if (var1 != null && ScriptDefaults.mc().u() != null) {
            ScriptManager.sendingNoEvent = true;

            try {
               ScriptDefaults.mc().u().a(var1);
            } finally {
               ScriptManager.sendingNoEvent = false;
            }
         }
      }

      public static void setRotations(float var0, float var1) {
         RotationManager.get().aim(ScriptDefaults.class, 20, var0, var1, movementFix);
      }

      public static void setYaw(float var0) {
         setRotations(var0, getServerPitch() != null ? getServerPitch() : ScriptDefaults.mc().h.z);
      }

      public static void setPitch(float var0) {
         setRotations(getServerYaw() != null ? getServerYaw() : ScriptDefaults.mc().h.y, var0);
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
         avr var0 = new avr(ScriptDefaults.mc());
         return new int[]{var0.a(), var0.b(), var0.e()};
      }

      public static boolean isMoving() {
         return ScriptDefaults.mc().h != null && (ScriptDefaults.mc().h.b.b != 0.0F || ScriptDefaults.mc().h.b.a != 0.0F);
      }

      public static boolean isDiagonal() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.b.b != 0.0F && ScriptDefaults.mc().h.b.a != 0.0F;
      }

      public static float getForward() {
         return ScriptDefaults.mc().h == null ? 0.0F : ScriptDefaults.mc().h.b.b;
      }

      public static float getStrafe() {
         return ScriptDefaults.mc().h == null ? 0.0F : ScriptDefaults.mc().h.b.a;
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
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.i(var0);
         }
      }

      public static boolean isJump() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.b.c;
      }

      public static void setSneak(boolean var0) {
         sneak = var0;
      }

      public static void setSneaking(boolean var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.c(var0);
         }
      }

      public static boolean isSneak() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.b.d;
      }

      public static void setSprinting(boolean var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.d(var0);
         }
      }

      public static void jump() {
         if (ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.C) {
            ScriptDefaults.mc().h.bF();
         }
      }

      public static void swing() {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.bw();
         }
      }

      public static void attack(Entity var0) {
         if (ScriptDefaults.mc().h != null && var0 != null && ScriptDefaults.mc().c != null) {
            ScriptDefaults.mc().h.bw();
            ScriptDefaults.mc().c.a(ScriptDefaults.mc().h, var0.entity);
         }
      }

      public static long time() {
         return System.currentTimeMillis();
      }

      public static int ping() {
         if (ScriptDefaults.mc().h != null && ScriptDefaults.mc().u() != null) {
            bdc var0 = ScriptDefaults.mc().u().a(ScriptDefaults.mc().h.aK());
            return var0 == null ? 0 : Math.max(0, var0.c());
         } else {
            return 0;
         }
      }

      public static String getServerIP() {
         return ScriptDefaults.mc().D() == null ? "" : ScriptDefaults.mc().D().b;
      }

      public static String getUser() {
         return ScriptDefaults.mc().L().c();
      }

      public static int getFPS() {
         return ave.ai();
      }

      public static boolean isSinglePlayer() {
         return ScriptDefaults.mc().F();
      }

      public static boolean isCreative() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bA.d;
      }

      public static boolean isHudHidden() {
         return ScriptDefaults.mc().t.aA;
      }

      public static boolean isSpectator() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.v();
      }

      public static boolean isFlying() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bA.b;
      }

      public static void setFlying(boolean var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.bA.b = var0;
         }
      }

      public static boolean allowFlying() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bA.c;
      }

      public static boolean allowEditing() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bA.e;
      }

      public static boolean isRiding() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.m != null;
      }

      public static boolean inFocus() {
         return Display.isActive();
      }

      public static Vec3 getMotion() {
         return ScriptDefaults.mc().h == null ? new Vec3(0.0, 0.0, 0.0) : new Vec3(ScriptDefaults.mc().h.v, ScriptDefaults.mc().h.w, ScriptDefaults.mc().h.x);
      }

      public static void setMotion(double var0, double var2, double var4) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.v = var0;
            ScriptDefaults.mc().h.w = var2;
            ScriptDefaults.mc().h.x = var4;
         }
      }

      public static void multiplyMotion(double var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.v *= var0;
            ScriptDefaults.mc().h.x *= var0;
         }
      }

      public static void setSpeed(double var0) {
         if (ScriptDefaults.mc().h != null) {
            bew var2 = ScriptDefaults.mc().h;
            float var3 = var2.y;
            float var4 = var2.b.b;
            float var5 = var2.b.a;
            if (var4 != 0.0F || var5 != 0.0F) {
               var3 += (var4 < 0.0F ? 180.0F : 0.0F)
                  + (
                     var5 > 0.0F
                        ? (var4 == 0.0F ? -90.0F : (var4 > 0.0F ? -45.0F : 45.0F))
                        : (var5 < 0.0F ? (var4 == 0.0F ? 90.0F : (var4 > 0.0F ? 45.0F : -45.0F)) : 0.0F)
                  );
            }

            double var6 = Math.toRadians(var3);
            var2.v = -Math.sin(var6) * var0;
            var2.x = Math.cos(var6) * var0;
         }
      }

      public static void dropItem(boolean var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.a(var0);
         }
      }

      public static int getItemInUseCount() {
         return ScriptDefaults.mc().h == null ? 0 : ScriptDefaults.mc().h.bR();
      }

      public static int getItemInUseDuration() {
         return ScriptDefaults.mc().h == null ? 0 : ScriptDefaults.mc().h.bT();
      }

      public static void removePotionEffect(int var0) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.l(var0);
         }
      }

      public static void playSound(String var0, float var1, float var2) {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().h.a(var0, var1, var2);
         }
      }

      public static float[] getRotationsToEntity(Entity var0) {
         pk var1 = var0.entity;
         return rotationsTo(var1.s, var1.t + var1.aS() * 0.9, var1.u);
      }

      public static float[] getRotationsToBlock(Vec3 var0) {
         return rotationsTo(Math.floor(var0.x) + 0.5, Math.floor(var0.y) + 0.5, Math.floor(var0.z) + 0.5);
      }

      private static float[] rotationsTo(double var0, double var2, double var4) {
         bew var6 = ScriptDefaults.mc().h;
         double var7 = var0 - var6.s;
         double var9 = var2 - (var6.t + var6.aS());
         double var11 = var4 - var6.u;
         float var13 = (float)Math.toDegrees(Math.atan2(var11, var7)) - 90.0F;
         float var14 = (float)(-Math.toDegrees(Math.atan2(var9, Math.sqrt(var7 * var7 + var11 * var11))));
         return new float[]{ns.g(var13), var14};
      }

      public static void async(Runnable var0) {
         Thread var1 = new Thread(var0, S.d("8gK5ytrqKbR8xfOvqOMw/hGw4xgzRlZOgpg=", 409203994));
         var1.setDaemon(true);
         var1.start();
      }

      public static void sleep(long var0) {
         if (!ScriptDefaults.mc().aJ()) {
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
         if (ScriptDefaults.mc().f != null) {
            ScriptDefaults.mc().f.H();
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
         return ScriptDefaults.mc().h == null ? 0 : ScriptDefaults.mc().h.bi.c;
      }

      public static void setSlot(int var0) {
         if (ScriptDefaults.mc().h != null && var0 >= 0 && var0 < 9) {
            ScriptDefaults.mc().h.bi.c = var0;
         }
      }

      public static void click(int var0, int var1, int var2) {
         if (ScriptDefaults.mc().h != null && ScriptDefaults.mc().c != null) {
            ScriptDefaults.mc().c.a(ScriptDefaults.mc().h.bk.d, var0, var1, var2, ScriptDefaults.mc().h);
         }
      }

      public static ItemStack getStackInSlot(int var0) {
         return ScriptDefaults.mc().h != null && var0 >= 0 && var0 < ScriptDefaults.mc().h.bi.o_() ? ItemStack.of(ScriptDefaults.mc().h.bi.a(var0)) : null;
      }

      public static int getSize() {
         return ScriptDefaults.mc().h == null ? 0 : ScriptDefaults.mc().h.bi.a.length;
      }

      public static List<String> getBookContents() {
         if (!(ScriptDefaults.mc().m instanceof ayo)) {
            return null;
         }

         List var0 = null;

         try {
            for (Field var4 : ayo.class.getDeclaredFields()) {
               if (var4.getType() == List.class) {
                  var4.setAccessible(true);
                  var0 = (List)var4.get(ScriptDefaults.mc().m);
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
         int var7 = Math.min(128 / ScriptDefaults.mc().k.a, var0.size());

         for (int var8 = 0; var8 < var7; var8++) {
            Object var9 = var0.get(var8);
            if (var9 instanceof eu) {
               var6.add(((eu)var9).c());
            }
         }

         return var6.isEmpty() ? null : var6;
      }

      public static String getChest() {
         return ScriptDefaults.mc().m instanceof ayr && ScriptDefaults.mc().h.bk instanceof xo ? ((xo)ScriptDefaults.mc().h.bk).e().f_().c() : "";
      }

      public static String getContainer() {
         String var0 = getChest();
         return !var0.isEmpty() ? var0 : ScriptDefaults.client.getScreen();
      }

      public static int getChestSize() {
         return ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bk instanceof xo ? ((xo)ScriptDefaults.mc().h.bk).e().o_() : 0;
      }

      public static ItemStack getStackInChestSlot(int var0) {
         if (ScriptDefaults.mc().h != null && ScriptDefaults.mc().h.bk instanceof xo) {
            og var1 = ((xo)ScriptDefaults.mc().h.bk).e();
            return var0 >= 0 && var0 < var1.o_() ? ItemStack.of(var1.a(var0)) : null;
         } else {
            return null;
         }
      }

      public static void open() {
         if (ScriptDefaults.mc().h != null) {
            ScriptDefaults.mc().a(new azc(ScriptDefaults.mc().h));
         }
      }
   }

   public static class keybinds {
      private static avb binding(String var0) {
         avh var1 = ScriptDefaults.mc().t;
         switch (var0.toLowerCase()) {
            case S.d("TD/QcZyLMA6PrY15Lxo=", -1705394785):
               return var1.Y;
            case S.d("YoY6F6ihOiM=", -912691933):
               return var1.aa;
            case S.d("+h29nVc0ORk=", 748018769):
               return var1.Z;
            case S.d("Ria085IsewHlZw==", 1549876471):
               return var1.ab;
            case S.d("sT9zKbs/BBA=", -133094859):
               return var1.ac;
            case S.d("n1eE4kvYxR9WEg==", -1957144900):
               return var1.ad;
            case S.d("WXLkqF+p0da1syqG", 874537943):
               return var1.ae;
            case S.d("sabWGiyITgbKL/ey", 1431890714):
               return var1.ai;
            case S.d("pNQJP7Zs", -746834327):
               return var1.ag;
            case S.d("vmEvO6H6eMU=", 763409876):
               return var1.ah;
            case S.d("MaglU4AhDpTfKfA3ZghlAE20", -1968752851):
               return var1.af;
            case S.d("K3QIYWyeof4=", 1764490916):
               return var1.ak;
            case S.d("kJTK6TrD2MOfLl0fOA8=", 302473523):
               return var1.am;
            case S.d("Tw6GD06J7dU=", 1612557314):
            case S.d("59pHbIlu1F+GStXs+u0HDupV", -664813668):
               return var1.aj;
            case S.d("cDFl2cqPVod/zpYhffS20EkHGFc=", 498507474):
               return var1.al;
            case S.d("re6LD2liz4hT0IDkOwJXGPljmEQGyw==", -187884861):
               return var1.ao;
            case S.d("WaKjf1v04Svm9RQ2UCTTjzeLWic=", 657144143):
               return var1.an;
            default:
               if (var0.toLowerCase().startsWith(S.d("wOAXp6C/ZL1olXBg", 782805244))) {
                  try {
                     return var1.aw[Integer.parseInt(var0.substring(6).trim()) - 1];
                  } catch (Exception var5) {
                     return null;
                  }
               } else {
                  return null;
               }
         }
      }

      public static int getKeyCode(String var0) {
         avb var1 = binding(var0);
         return var1 == null ? 0 : var1.i();
      }

      public static int getKeyIndex(String var0) {
         return Keyboard.getKeyIndex(var0.toUpperCase());
      }

      public static boolean isPressed(String var0) {
         avb var1 = binding(var0);
         return var1 != null && var1.d();
      }

      public static void setPressed(String var0, boolean var1) {
         avb var2 = binding(var0);
         if (var2 != null) {
            avb.a(var2.i(), var1);
         }
      }

      public static void onTick(String var0) {
         avb var1 = binding(var0);
         if (var1 != null) {
            avb.a(var1.i());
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
         avb.a(ScriptDefaults.mc().t.ai.i());
      }

      public static void rightClick() {
         avb.a(ScriptDefaults.mc().t.ag.i());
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
         var1.put(S.d("CBkhTYqvba6H1OYqLJI=", -1625195477), new ArrayList<>(ScriptManager.get().names()));
         return var1;
      }
   }

   public static class render {
      public static int getFontWidth(String var0) {
         return ScriptDefaults.mc().k.a(var0);
      }

      public static int getFontHeight() {
         return ScriptDefaults.mc().k.a;
      }

      public static void text2d(String var0, float var1, float var2, float var3, int var4, boolean var5) {
         bfl.E();
         bfl.b(var1, var2, 0.0F);
         bfl.a(var3, var3, 1.0F);
         ScriptDefaults.mc().k.a(var0, 0.0F, 0.0F, var4, var5);
         bfl.F();
      }

      public static void rect(float var0, float var1, float var2, float var3, int var4) {
         avp.a(Math.round(var0), Math.round(var1), Math.round(var2), Math.round(var3), var4);
      }

      public static void roundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
         rect(var0, var1, var2, var3, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5) {
         gradientRect(var0, var1, var2, var3, var4, var4, var5, var5);
      }

      public static void gradientRect(float var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7) {
         bfl.x();
         bfl.l();
         bfl.c();
         bfl.a(770, 771, 1, 0);
         bfl.j(7425);
         bfx var8 = bfx.a();
         bfd var9 = var8.c();
         var9.a(7, bms.f);
         vertex(var9, var2, var1, var5);
         vertex(var9, var0, var1, var4);
         vertex(var9, var0, var3, var7);
         vertex(var9, var2, var3, var6);
         var8.b();
         bfl.j(7424);
         bfl.d();
         bfl.w();
      }

      private static void vertex(bfd var0, float var1, float var2, int var3) {
         var0.b(var1, var2, 0.0).b(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, var3 >>> 24).d();
      }

      public static void line2D(double var0, double var2, double var4, double var6, float var8, int var9) {
         bfl.x();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(var8);
         bfx var10 = bfx.a();
         bfd var11 = var10.c();
         var11.a(1, bms.f);
         var11.b(var0, var2, 0.0).b(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).d();
         var11.b(var4, var6, 0.0).b(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var9 >>> 24).d();
         var10.b();
         GL11.glLineWidth(1.0F);
         bfl.w();
      }

      public static void item(ItemStack var0, float var1, float var2, float var3) {
         if (var0 != null) {
            bfl.E();
            bfl.b(var1, var2, 0.0F);
            bfl.a(var3, var3, 1.0F);
            HudStyle.beforeItems();
            avc.c();
            ScriptDefaults.mc().ag().b(var0.stack, 0, 0);
            ScriptDefaults.mc().ag().a(ScriptDefaults.mc().k, var0.stack, 0, 0, null);
            avc.a();
            HudStyle.afterItems();
            bfl.F();
            bfl.l();
            bfl.d();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      public static double[] getRotations() {
         pk var0 = ScriptDefaults.mc().ac();
         return var0 == null ? new double[2] : new double[]{var0.y, var0.z};
      }

      public static double[] getCameraRotations() {
         return getRotations();
      }

      public static Vec3 getPosition() {
         biu var0 = ScriptDefaults.mc().af();
         return new Vec3(var0.h, var0.i, var0.j);
      }

      public static void block(Vec3 var0, int var1, boolean var2, boolean var3) {
         block((int)Math.floor(var0.x), (int)Math.floor(var0.y), (int)Math.floor(var0.z), var1, var2, var3);
      }

      public static void block(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
         box(new aug(var0, var1, var2, var0 + 1, var1 + 1, var2 + 1), var3, var4, var5);
      }

      public static void entity(Entity var0, int var1, float var2, boolean var3, boolean var4) {
         pk var5 = var0.entity;
         double var6 = var5.P + (var5.s - var5.P) * var2 - var5.s;
         double var8 = var5.Q + (var5.t - var5.Q) * var2 - var5.t;
         double var10 = var5.R + (var5.u - var5.R) * var2 - var5.u;
         box(var5.aR().c(var6, var8, var10), var1, var3, var4);
      }

      public static void tracer(Entity var0, float var1, int var2, float var3) {
         pk var4 = var0.entity;
         Vec3 var5 = getPosition();
         double var6 = var4.P + (var4.s - var4.P) * var1;
         double var8 = var4.Q + (var4.t - var4.Q) * var1 + var4.K / 2.0F;
         double var10 = var4.R + (var4.u - var4.R) * var1;
         aui var12 = ScriptDefaults.mc().ac().d(var1);
         line3D(var5.x + var12.a, var5.y + ScriptDefaults.mc().ac().aS() + var12.b, var5.z + var12.c, var6, var8, var10, var3, var2);
      }

      public static void line3D(Vec3 var0, Vec3 var1, float var2, int var3) {
         line3D(var0.x, var0.y, var0.z, var1.x, var1.y, var1.z, var2, var3);
      }

      public static void line3D(double var0, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
         Vec3 var14 = getPosition();
         begin3d();
         GL11.glLineWidth(var12);
         bfx var15 = bfx.a();
         bfd var16 = var15.c();
         var16.a(1, bms.f);
         var16.b(var0 - var14.x, var2 - var14.y, var4 - var14.z).b(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24).d();
         var16.b(var6 - var14.x, var8 - var14.y, var10 - var14.z).b(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24).d();
         var15.b();
         GL11.glLineWidth(1.0F);
         end3d();
      }

      public static boolean isInView(Entity var0) {
         bic var1 = new bic();
         Vec3 var2 = getPosition();
         var1.a(var2.x, var2.y, var2.z);
         return var1.a(var0.entity.aR());
      }

      private static void box(aug var0, int var1, boolean var2, boolean var3) {
         Vec3 var4 = getPosition();
         aug var5 = var0.c(-var4.x, -var4.y, -var4.z);
         begin3d();
         float var6 = (var1 >> 16 & 0xFF) / 255.0F;
         float var7 = (var1 >> 8 & 0xFF) / 255.0F;
         float var8 = (var1 & 0xFF) / 255.0F;
         float var9 = (var1 >>> 24) / 255.0F;
         if (var9 == 0.0F) {
            var9 = 1.0F;
         }

         if (var3) {
            bfl.c(var6, var7, var8, var9 * 0.25F);
            bfx var10 = bfx.a();
            bfd var11 = var10.c();
            var11.a(7, bms.e);
            double[][] var12 = new double[][]{
               {var5.a, var5.b, var5.c, var5.d, var5.b, var5.c, var5.d, var5.b, var5.f, var5.a, var5.b, var5.f},
               {var5.a, var5.e, var5.c, var5.a, var5.e, var5.f, var5.d, var5.e, var5.f, var5.d, var5.e, var5.c},
               {var5.a, var5.b, var5.c, var5.a, var5.e, var5.c, var5.d, var5.e, var5.c, var5.d, var5.b, var5.c},
               {var5.a, var5.b, var5.f, var5.d, var5.b, var5.f, var5.d, var5.e, var5.f, var5.a, var5.e, var5.f},
               {var5.a, var5.b, var5.c, var5.a, var5.b, var5.f, var5.a, var5.e, var5.f, var5.a, var5.e, var5.c},
               {var5.d, var5.b, var5.c, var5.d, var5.e, var5.c, var5.d, var5.e, var5.f, var5.d, var5.b, var5.f}
            };

            for (double[] var16 : var12) {
               for (byte var17 = 0; var17 < 12; var17 += 3) {
                  var11.b(var16[var17], var16[var17 + 1], var16[var17 + 2]).d();
               }
            }

            var10.b();
         }

         if (var2) {
            bfl.c(var6, var7, var8, var9);
            GL11.glLineWidth(1.5F);
            bfr.a(var5);
            GL11.glLineWidth(1.0F);
         }

         end3d();
      }

      private static void begin3d() {
         bfl.E();
         bfl.x();
         bfl.f();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.i();
         bfl.a(false);
         bfl.p();
      }

      private static void end3d() {
         bfl.o();
         bfl.a(true);
         bfl.j();
         bfl.w();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }

   public static class util {
      public static final String colorSymbol = S.d("dq4=", -873801453);

      public static String color(String var0) {
         return var0 == null
            ? ""
            : var0.replaceAll(S.d("FuAp3t+VvIdDievv/XUwhQTIHtdYsSe/JIZ2UOf9yJWgs0qPmqmBPuI4IWQ=", -75129186), S.d("oeIAfUEv", -1986974172));
      }

      public static String strip(String var0) {
         return var0 == null ? "" : a.a(var0);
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
         return ScriptDefaults.mc().f == null ? "" : ScriptDefaults.mc().f.t.k();
      }

      public static List<Entity> getEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().f != null) {
            for (pk var2 : ScriptDefaults.mc().f.f) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static Entity getEntityById(int var0) {
         return ScriptDefaults.mc().f == null ? null : Entity.of(ScriptDefaults.mc().f.a(var0));
      }

      public static List<Entity> getPlayerEntities() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().f != null) {
            for (wn var2 : ScriptDefaults.mc().f.j) {
               var0.add(Entity.of(var2));
            }
         }

         return var0;
      }

      public static List<NetworkPlayer> getNetworkPlayers() {
         ArrayList var0 = new ArrayList();
         if (ScriptDefaults.mc().u() != null) {
            for (bdc var2 : ScriptDefaults.mc().u().d()) {
               var0.add(new NetworkPlayer(var2));
            }
         }

         return var0;
      }

      public static List<String> getScoreboard() {
         if (ScriptDefaults.mc().f == null) {
            return null;
         }

         auo var0 = ScriptDefaults.mc().f.Z();
         auk var1 = var0.a(1);
         if (var1 == null) {
            return null;
         }

         ArrayList var2 = new ArrayList();
         var2.add(var1.d());
         ArrayList var3 = new ArrayList(var0.i(var1));

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            aum var5 = (aum)var3.get(var4);
            if (var5.e() != null && !var5.e().startsWith(S.d("XaI=", -43864321))) {
               var2.add(aul.a(var0.h(var5.e()), var5.e()));
            }
         }

         return var2;
      }

      public static Map<String, List<String>> getTeams() {
         LinkedHashMap var0 = new LinkedHashMap();
         if (ScriptDefaults.mc().f != null) {
            for (aul var2 : ScriptDefaults.mc().f.Z().g()) {
               var0.put(var2.b(), new ArrayList(var2.d()));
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
