package com.snowy.util;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.script.Script;
import com.snowy.script.ScriptManager;
import com.snowy.z.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Uninject {
   private static final int LET_GO_TICKS = 5;
   private static volatile Uninject.Unhooker unhooker;
   private static volatile boolean off;
   private static int countdown;
   private static boolean listening;
   private static final List<Property> switchedOff = new ArrayList<>();
   private static final List<Script> scriptsOff = new ArrayList<>();
   private static WeakReference<adm> worldAtUninject;

   private Uninject() {
   }

   public static void install(Uninject.Unhooker var0) {
      unhooker = var0;
   }

   public static boolean available() {
      return unhooker != null;
   }

   public static boolean off() {
      return off;
   }

   public static void start() {
      Snowy var0 = Snowy.instance;
      if (unhooker != null && !off && countdown <= 0 && var0 != null) {
         ave.A().a(null);
         worldAtUninject = new WeakReference<>(ave.A().f);
         Configuration var1 = var0.getConfiguration();
         var1.save();
         Configuration.freeze(true);
         if (var0.getModuleHud() != null) {
            var0.getModuleHud().quietly();
         }

         switchedOff.clear();
         scriptsOff.clear();
         ScriptManager var2 = ScriptManager.get();
         if (var2 != null) {
            for (Script var4 : var2.scripts()) {
               if (var4.isEnabled()) {
                  scriptsOff.add(var4);
                  var2.setEnabled(var4, false);
               }
            }
         }

         switchAllOff(var1);
         if (var0.getAntiPearlHandler() != null) {
            var0.getAntiPearlHandler().restoreSlot();
            var0.getAntiPearlHandler().reset();
         }

         if (!listening) {
            Snowy.EVENTS.register(new Uninject());
            listening = true;
         }

         countdown = 5;
      }
   }

   private static boolean switchAllOff(Configuration var0) {
      boolean var1 = false;

      for (String var3 : var0.getCategoryNames()) {
         Property var4 = var0.getCategory(var3).get(S.d("koHYhlZVM7YIkIUQ9M4=", -1713219171));
         if (var4 != null && var4.isBooleanValue() && var4.getBoolean()) {
            if (!switchedOff.contains(var4)) {
               switchedOff.add(var4);
            }

            var4.set(false);
            var1 = true;
         }
      }

      return var1;
   }

   private static boolean switchedBackOn(Snowy var0) {
      boolean var1 = switchAllOff(var0.getConfiguration());
      ScriptManager var2 = ScriptManager.get();
      if (var2 != null) {
         for (Script var4 : var2.scripts()) {
            if (var4.isEnabled()) {
               if (!scriptsOff.contains(var4)) {
                  scriptsOff.add(var4);
               }

               var2.setEnabled(var4, false);
               var1 = true;
            }
         }
      }

      return var1;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && countdown > 0 && --countdown <= 0) {
         ave var2 = ave.A();
         Snowy var3 = Snowy.instance;
         if (var3 != null && switchedBackOn(var3)) {
            countdown = 1;
         } else {
            for (InboundPackets.Hold var5 : InboundPackets.active()) {
               var5.release();
            }

            avl var7 = GameAccess.timer(var2);
            if (var7 != null) {
               var7.d = 1.0F;
            }

            releaseKeys(var2);
            off = true;
            s.remove();

            try {
               unhooker.unhook();
            } catch (Throwable var6) {
            }
         }
      }
   }

   private static void releaseKeys(ave var0) {
      avb.a();
      if (var0.m == null && var0.t != null) {
         for (avb var4 : var0.t.ax) {
            int var5 = var4.i();
            boolean var6 = var5 < 0 ? Mouse.isButtonDown(var5 + 100) : var5 > 0 && var5 < 256 && Keyboard.isKeyDown(var5);
            if (var6) {
               avb.a(var5, true);
            }
         }
      }
   }

   public static void restore() {
      if (off) {
         Configuration.freeze(false);
         Snowy var0 = Snowy.instance;
         if (var0 != null && var0.getModuleHud() != null) {
            var0.getModuleHud().quietly();
         }

         for (Property var2 : switchedOff) {
            var2.set(true);
         }

         ScriptManager var4 = ScriptManager.get();
         if (var4 != null) {
            for (Script var3 : scriptsOff) {
               var4.setEnabled(var3, true);
            }
         }

         switchedOff.clear();
         scriptsOff.clear();
         off = false;
         ave var6 = ave.A();
         adm var7 = worldAtUninject == null ? null : worldAtUninject.get();
         worldAtUninject = null;
         if (var6.f != null && var6.f != var7) {
            Snowy.EVENTS.post(new WorldEvent.Load(var6.f));
            if (var6.h != null) {
               Snowy.EVENTS.post(new EntityJoinWorldEvent(var6.h, var6.f));
            }
         }
      }
   }

   public interface Unhooker {
      void unhook();
   }
}
