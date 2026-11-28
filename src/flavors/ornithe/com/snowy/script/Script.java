package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.z.Recovered_3w;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Script {
   public final String name;
   final File file;
   final String category;
   private final Configuration configuration;
   final Property enabled;
   final Property bind;
   final List<String> description = new ArrayList<>();
   final LinkedHashMap<String, Script.Setting> settings = new LinkedHashMap<>();
   private String group;
   Class<?> clazz;
   Object instance;
   boolean error;
   String lastError;
   int headerLines;
   private final Map<String, Object[]> methods = new HashMap<>();
   private static final Object NONE = new Object();
   private volatile Map<String, Object> values;
   private int valuesAt;

   Script(String var1, File var2, Configuration var3) {
      this.name = var1;
      this.file = var2;
      this.configuration = var3;
      this.category = S.d("Q1NQVVUWSwgkaPxrPRg=", -475657495)
         + var1.toLowerCase().replaceAll(S.d("z1ZQA806Cylj87D7CwyQFNcdyuo=", -895026859), S.d("CGI=", 1722517966));
      this.enabled = var3.get(
         S.d("U2OiqF9P3rqf4kDpriA=", 1236384414),
         var1 + S.d("lsC8eC0DnkD7BXG8s5tdWw==", 1167577106),
         false,
         S.d("xdedhrNVzgnBfGNOI9g=", 59229035) + var1 + S.d("YAbUfJ/Q9qLWOFzvn0YcbT4kpusYyfWqr9Y=", -85652255)
      );
      this.bind = var3.get(
         S.d("8OGtoN1UMBMZA7/ssrc=", -1115518335),
         var1 + S.d("1NRpuHJgA4wfYA==", -2073281908),
         0,
         S.d("ImHf9LKHBY6sh7V7Nb9AcZYNvOyejIjjcKW8e+cw", 832873425) + var1 + S.d("Ijo=", -1311727734)
      );
   }

   public boolean isEnabled() {
      return this.enabled.getBoolean() && !this.error && this.instance != null;
   }

   public boolean isBroken() {
      return this.error;
   }

   public String getError() {
      return this.lastError;
   }

   public List<String> getDescription() {
      return this.description;
   }

   public List<Script.Setting> getSettings() {
      return new ArrayList<>(this.settings.values());
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property bindProp() {
      return this.bind;
   }

   Method method(String var1, int var2) {
      Object[] var3 = this.methods.get(var1);
      if (var3 == null || var3.length <= var2) {
         Object[] var4 = new Object[Math.max(var2 + 1, 4)];
         if (var3 != null) {
            System.arraycopy(var3, 0, var4, 0, var3.length);
         }

         var3 = var4;
         this.methods.put(var1, var3);
      }

      if (var3[var2] != null) {
         return var3[var2] == NONE ? null : (Method)var3[var2];
      }

      Method var10 = null;

      for (Class var5 = this.clazz; var5 != null && var5 != ScriptDefaults.class && var10 == null; var5 = var5.getSuperclass()) {
         for (Method var9 : var5.getDeclaredMethods()) {
            if (var9.getName().equals(var1) && var9.getParameterTypes().length == var2) {
               var9.setAccessible(true);
               var10 = var9;
               break;
            }
         }
      }

      var3[var2] = var10 == null ? NONE : var10;
      return var10;
   }

   void addGroup(String var1) {
      this.group = var1;
      this.settings.put(S.d("pPj0CxwipILjNhcmzbo=", -1062414576) + var1, new Script.Setting(Script.Kind.GROUP, var1, null, null, null, null, 0.0, var1));
   }

   void addButton(String var1, String var2, boolean var3) {
      Property var4 = this.configuration.get(this.category, var1, var3, var2 == null ? var1 : var2);
      this.settings.put(var1, new Script.Setting(Script.Kind.BUTTON, var1, var2, var4, null, null, 0.0, this.group));
   }

   void addSlider(String var1, String var2, String var3, double var4, double var6, double var8, double var10) {
      boolean var12 = var10 >= 1.0 && var4 == Math.rint(var4) && var6 == Math.rint(var6) && var8 == Math.rint(var8);
      Property var13 = var12
         ? this.configuration.get(this.category, var1, (int)var4, var2 == null ? var1 : var2, (int)var6, (int)var8)
         : this.configuration.get(this.category, var1, var4, var2 == null ? var1 : var2, var6, var8);
      this.settings.put(var1, new Script.Setting(Script.Kind.SLIDER, var1, var2, var13, null, var3, var10, this.group));
   }

   void addOptions(String var1, String var2, int var3, String[] var4) {
      if (var4 != null && var4.length != 0) {
         String var5 = var4[Math.max(0, Math.min(var4.length - 1, var3))];
         Property var6 = this.configuration.get(this.category, var1, var5, var2 == null ? var1 : var2, var4);
         this.settings.put(var1, new Script.Setting(Script.Kind.OPTIONS, var1, var2, var6, var4, null, 1.0, this.group));
      }
   }

   void addKey(String var1, String var2, int var3) {
      Property var4 = this.configuration.get(this.category, var1, var3, var2 == null ? var1 : var2);
      this.settings.put(var1, new Script.Setting(Script.Kind.KEY, var1, var2, var4, null, null, 0.0, this.group));
   }

   void addColor(String var1, String var2, int var3) {
      Property var4 = this.configuration
         .get(this.category, var1, String.format(S.d("IzYDWuiPoc2pig==", -1644317810), var3 & 16777215), var2 == null ? var1 : var2);
      Script.Setting var5 = new Script.Setting(Script.Kind.COLOR, var1, var2, var4, null, null, 0.0, this.group);
      var5.alpha = var3 >>> 24;
      this.settings.put(var1, var5);
   }

   boolean button(String var1) {
      Script.Setting var2 = this.settings.get(var1);
      return var2 != null && var2.kind == Script.Kind.BUTTON && var2.prop.getBoolean();
   }

   public double sliderValue(String var1) {
      return this.slider(var1);
   }

   public Object value(String var1) {
      return this.values().get(var1);
   }

   double slider(String var1) {
      Script.Setting var2 = this.settings.get(var1);
      if (var2 == null) {
         return 0.0;
      }

      if (var2.kind == Script.Kind.OPTIONS) {
         String var3 = var2.prop.getString();

         for (int var4 = 0; var4 < var2.options.length; var4++) {
            if (var2.options[var4].equals(var3)) {
               return var4;
            }
         }

         return 0.0;
      } else {
         return var2.kind == Script.Kind.SLIDER ? var2.prop.getDouble() : 0.0;
      }
   }

   boolean keyDown(String var1) {
      Script.Setting var2 = this.settings.get(var1);
      if (var2 != null && var2.kind == Script.Kind.KEY) {
         int var3 = var2.prop.getInt(0);
         return var3 > 0 ? Keyboard.isKeyDown(var3) : var3 < 0 && var3 + 100 >= 0 && Mouse.isButtonDown(var3 + 100);
      } else {
         return false;
      }
   }

   int color(String var1) {
      Script.Setting var2 = this.settings.get(var1);
      if (var2 != null && var2.kind == Script.Kind.COLOR) {
         Integer var3 = Recovered_3w.parseColour(var2.prop.getString(), var2.alpha);
         return var3 == null ? -1 : var3;
      } else {
         return -1;
      }
   }

   void set(String var1, Object var2) {
      Script.Setting var3 = this.settings.get(var1);
      if (var3 != null && var3.prop != null) {
         if (var3.kind == Script.Kind.BUTTON && var2 instanceof Boolean) {
            var3.prop.set((Boolean)var2);
         } else if (var3.kind == Script.Kind.SLIDER && var2 instanceof Number) {
            var3.prop.set(((Number)var2).doubleValue());
         } else if (var3.kind == Script.Kind.OPTIONS && var2 instanceof Number) {
            int var5 = ((Number)var2).intValue();
            if (var5 >= 0 && var5 < var3.options.length) {
               var3.prop.set(var3.options[var5]);
            }
         } else if (var3.kind == Script.Kind.KEY && var2 instanceof Number) {
            var3.prop.set(((Number)var2).intValue());
         } else if (var3.kind == Script.Kind.COLOR && var2 instanceof Number) {
            int var4 = ((Number)var2).intValue();
            var3.alpha = var4 >>> 24;
            var3.prop.set(String.format(S.d("6EjarvuQ79hmTQ==", -168277263), var4 & 16777215));
         }
      }
   }

   Map<String, Object> values() {
      if (this.values != null && this.valuesAt == Property.edits) {
         return this.values;
      }

      this.valuesAt = Property.edits;
      LinkedHashMap var1 = new LinkedHashMap();

      for (Script.Setting var3 : this.settings.values()) {
         switch (var3.kind) {
            case BUTTON:
               var1.put(var3.name, var3.prop.getBoolean());
               break;
            case SLIDER:
            case OPTIONS:
               var1.put(var3.name, this.slider(var3.name));
               break;
            case KEY:
               var1.put(var3.name, var3.prop.getInt());
               break;
            case COLOR:
               var1.put(var3.name, this.color(var3.name));
         }
      }

      this.values = Collections.unmodifiableMap(var1);
      return this.values;
   }

   public enum Kind {
      GROUP,
      BUTTON,
      SLIDER,
      OPTIONS,
      KEY,
      COLOR;
   }

   public static final class Setting {
      public final Script.Kind kind;
      public final String name;
      public final String description;
      public final Property prop;
      public final String[] options;
      public final String suffix;
      public final double step;
      public final String group;
      int alpha = 255;

      Setting(Script.Kind var1, String var2, String var3, Property var4, String[] var5, String var6, double var7, String var9) {
         this.kind = var1;
         this.name = var2;
         this.description = var3;
         this.prop = var4;
         this.options = var5;
         this.suffix = var6;
         this.step = var7;
         this.group = var9;
      }
   }
}
