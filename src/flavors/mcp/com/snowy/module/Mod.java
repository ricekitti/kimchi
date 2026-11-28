package com.snowy.module;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.PhysicalKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.util.MovementInput;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class Mod {
   public final String name;
   public final String category;
   public final String description;
   protected final String cat;
   protected final Configuration configuration;
   private final Property enabled;
   private Property parent;
   private final List<Mod.Option> options = new ArrayList<>();
   private boolean wasOn;

   protected Mod(Configuration var1, String var2, String var3, String var4) {
      this.configuration = var1;
      this.name = var2;
      this.category = var3;
      this.description = var4;
      this.cat = var2.toLowerCase(Locale.ROOT).replace(S.d("ZDo=", 961945157), "");
      this.enabled = var1.get(this.cat, S.d("30HzwJa+cyDHgDf2GwU=", -358376437), false, var4);
   }

   public final Property enabledProp() {
      return this.enabled;
   }

   public final boolean on() {
      return Licensing.ok() && this.enabled.getBoolean() && (this.parent == null || this.parent.getBoolean());
   }

   protected final void partOf(Property var1) {
      this.parent = var1;
   }

   public final boolean isPart() {
      return this.parent != null;
   }

   public final List<Mod.Option> options() {
      return Collections.unmodifiableList(this.options);
   }

   protected void onEnable() {
   }

   protected void onDisable() {
   }

   protected boolean onSend(Packet<?> var1) {
      return false;
   }

   protected boolean onUseClick(Minecraft var1) {
      return false;
   }

   protected boolean onAttackClick(Minecraft var1) {
      return false;
   }

   protected void beforeRenderLiving(EntityLivingBase var1) {
   }

   protected void afterRenderLiving(EntityLivingBase var1) {
   }

   protected boolean hidesName(EntityLivingBase var1) {
      return false;
   }

   protected void onInput(MovementInput var1) {
   }

   protected void onPreMove(EntityPlayerSP var1) {
   }

   protected void onPostMove(EntityPlayerSP var1) {
   }

   final boolean send(Packet<?> var1) {
      try {
         return this.onSend(var1);
      } catch (RuntimeException var3) {
         LogManager.getLogger(S.d("jMfLGTzxsyXdlKRD", -905136444))
            .error(S.d("KNPE5g6iTneBsYE0BZQ23mk+kRkbhTvJDLL1MM++3tKMgp3dGAdosMpl", -1838077679), new Object[]{this.name, var3});
         return false;
      }
   }

   public String suffix() {
      return null;
   }

   final void checkSwitch() {
      boolean var1 = this.on();
      if (var1 != this.wasOn) {
         this.wasOn = var1;

         try {
            if (var1) {
               this.onEnable();
            } else {
               this.onDisable();
            }
         } catch (RuntimeException var3) {
            LogManager.getLogger(S.d("UFgrGbswVzEhqM5C", -1879054907))
               .error(S.d("nGgeqk8eOdmqsVilImV4GmGBGUtdyLAU16ZgbcYxNRI=", -1742716), new Object[]{this.name, var3});
         }
      }
   }

   protected final Property bool(String var1, String var2, boolean var3, String var4) {
      return this.add(var1, this.configuration.get(this.cat, var2, var3, var4), Mod.Kind.TOGGLE, "");
   }

   protected final Property num(String var1, String var2, int var3, int var4, int var5, String var6, String var7) {
      return this.add(var1, this.configuration.get(this.cat, var2, var3, var7, var4, var5), Mod.Kind.SLIDER, var6);
   }

   protected final Property dec(String var1, String var2, double var3, double var5, double var7, String var9, String var10) {
      return this.add(var1, this.configuration.get(this.cat, var2, var3, var10, var5, var7), Mod.Kind.SLIDER, var9);
   }

   protected final Property mode(String var1, String var2, String var3, String[] var4, String var5) {
      Property var6 = this.configuration.get(this.cat, var2, var3, var5);
      var6.setValidValues(var4);
      boolean var7 = false;

      for (String var11 : var4) {
         var7 |= var11.equals(var6.getString());
      }

      if (!var7) {
         var6.set(var3);
      }

      return this.add(var1, var6, Mod.Kind.MODE, "");
   }

   protected final Property colour(String var1, String var2, String var3, String var4) {
      return this.add(var1, this.configuration.get(this.cat, var2, var3, var4), Mod.Kind.COLOUR, "");
   }

   protected final Property key(String var1, String var2, int var3, String var4) {
      return this.add(var1, this.configuration.get(this.cat, var2, var3, var4), Mod.Kind.KEY, "");
   }

   public static boolean keyDown(int var0) {
      if (var0 < 0) {
         int var1 = var0 + 100;
         return var1 >= 0 && var1 < Mouse.getButtonCount() && Mouse.isButtonDown(var1);
      } else {
         return var0 > 0 && var0 < 256 && Keyboard.isKeyDown(var0) && PhysicalKeys.mayBeDown(var0);
      }
   }

   protected final void shownWhen(Property var1, Mod.Shown var2) {
      for (Mod.Option var4 : this.options) {
         if (var4.prop == var1) {
            var4.shown = var2;
         }
      }
   }

   protected final Mod.Shown whenOn(final Property var1) {
      return new Mod.Shown() {
         @Override
         public boolean shown() {
            return var1.getBoolean();
         }
      };
   }

   protected final Mod.Shown whenMode(final Property var1, final String... var2) {
      return new Mod.Shown() {
         @Override
         public boolean shown() {
            for (String var4 : var2) {
               if (var4.equals(var1.getString())) {
                  return true;
               }
            }

            return false;
         }
      };
   }

   private Property add(String var1, Property var2, Mod.Kind var3, String var4) {
      this.options.add(new Mod.Option(var1, var2, var3, var4));
      return var2;
   }

   public static int rgb(Property var0, int var1) {
      String var2 = var0.getString().trim();
      if (var2.startsWith(S.d("JH4=", -451960443))) {
         var2 = var2.substring(1);
      }

      try {
         return 0xFF000000 | (int)Long.parseLong(var2, 16);
      } catch (NumberFormatException var4) {
         return var1;
      }
   }

   public enum Kind {
      TOGGLE,
      SLIDER,
      MODE,
      COLOUR,
      KEY;
   }

   public static final class Option {
      public final String card;
      public final Property prop;
      public final Mod.Kind kind;
      public final String unit;
      private Mod.Shown shown;

      Option(String var1, Property var2, Mod.Kind var3, String var4) {
         this.card = var1;
         this.prop = var2;
         this.kind = var3;
         this.unit = var4;
      }

      public boolean shown() {
         return this.shown == null || this.shown.shown();
      }
   }

   public interface Shown {
      boolean shown();
   }
}
