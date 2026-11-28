package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.util.Gradient;
import com.snowy.z.Recovered_3j;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;

public final class ColorPicker {
   private static final int PAD = 10;
   private static final int BW = 220;
   private static final int BH = 10;
   static final int WIDTH = 240;
   static final int HEIGHT = 114;
   private static final int[] HUE_STOPS = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
   private static ColorPicker active;
   private final Property prop;
   private final Setting.Colour.Edited edited;
   private final ColorPicker.Sink sink;
   private float hue;
   private float sat;
   private float light;
   private int x;
   private int y;
   private boolean placed;
   private int drag;
   private boolean editing;
   private String typed = "";

   private ColorPicker(Property var1, Setting.Colour.Edited var2) {
      this.prop = var1;
      this.edited = var2;
      this.sink = null;
      Integer var3 = Recovered_3j.parseColour(var1.getString(), 255);
      int var4 = var3 != null ? var3 : -1;
      float[] var5 = rgbToHsl(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF);
      this.hue = var5[0];
      this.sat = var5[1];
      this.light = var5[2];
   }

   private ColorPicker(int var1, ColorPicker.Sink var2) {
      this.prop = null;
      this.edited = null;
      this.sink = var2;
      float[] var3 = rgbToHsl(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF);
      this.hue = var3[0];
      this.sat = var3[1];
      this.light = var3[2];
   }

   static void open(Property var0, Setting.Colour.Edited var1) {
      active = new ColorPicker(var0, var1);
   }

   static void open(int var0, ColorPicker.Sink var1) {
      active = new ColorPicker(var0, var1);
   }

   static ColorPicker active() {
      return active;
   }

   static void close() {
      active = null;
   }

   private int argb() {
      return hsl(this.hue, this.sat, this.light);
   }

   void place(int var1, int var2) {
      if (!this.placed) {
         this.x = (var1 - 240) / 2;
         this.y = (var2 - 114) / 2;
         this.placed = true;
      }

      this.x = Math.max(2, Math.min(this.x, var1 - 240 - 2));
      this.y = Math.max(2, Math.min(this.y, var2 - 114 - 2));
   }

   boolean inside(int var1, int var2) {
      return var1 >= this.x && var1 < this.x + 240 && var2 >= this.y && var2 < this.y + 114;
   }

   private int barX() {
      return this.x + 10;
   }

   private int hueBarY() {
      return this.y + 30;
   }

   private int satBarY() {
      return this.y + 58;
   }

   private int lightBarY() {
      return this.y + 86;
   }

   void draw(FontRenderer var1, int var2, int var3) {
      if (this.drag != 0) {
         if (Mouse.isButtonDown(0)) {
            this.updateDrag(var2, var3);
         } else {
            this.drag = 0;
         }
      }

      Draw.round(this.x, this.y, 240.0F, 114.0F, 6.0F, Theme.WINDOW & 16777215 | -234881024);
      Draw.roundOutline(this.x, this.y, 240.0F, 114.0F, 6.0F, 1.0F, 1358954495, null);
      int var4 = this.argb();
      if (this.editing) {
         Draw.round(this.x + 10 - 3, this.y + 10 - 2, 196.0F, 14.0F, 3.0F, 1342177280);
         Draw.roundOutline(this.x + 10 - 3, this.y + 10 - 2, 196.0F, 14.0F, 3.0F, 1.0F, -1862270977, null);
         String var5 = S.d("TpU=", -2070154796) + this.typed + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("7jU=", -251177810) : "");
         var1.drawStringWithShadow(var5, this.x + 10, this.y + 10 + 1, Theme.ACCENT_TEXT);
      } else {
         var1.drawStringWithShadow(String.format(S.d("g5u/mn7v09M5aQ==", -603738867), var4 & 16777215), this.x + 10, this.y + 10 + 1, -1);
      }

      Draw.round(this.x + 240 - 10 - 24, this.y + 10 - 1, 24.0F, 12.0F, 3.0F, var4);
      Draw.roundOutline(this.x + 240 - 10 - 24, this.y + 10 - 1, 24.0F, 12.0F, 3.0F, 1.0F, 1895825407, null);
      int[] var7 = new int[]{hsl(this.hue, 0.0F, this.light), hsl(this.hue, 1.0F, this.light)};
      int[] var6 = new int[]{-16777216, hsl(this.hue, this.sat, 0.5F), -1};
      this.slider(var1, S.d("GmgfXKIW", -835376724), this.hueBarY(), HUE_STOPS, this.hue);
      this.slider(var1, S.d("rxyz8KBGlx78tdksUnnFXfw9anc=", -1639690932), this.satBarY(), var7, this.sat);
      this.slider(var1, S.d("EG0Yt/l7T8KOaPUyDK70KPaK", 1947764225), this.lightBarY(), var6, this.light);
   }

   private void slider(FontRenderer var1, String var2, int var3, int[] var4, float var5) {
      int var6 = this.barX();
      var1.drawStringWithShadow(var2, var6, var3 - 11, Theme.textDim());
      Gradient.rect(var6, var3, var6 + 220, var3 + 10, var4, 255);
      Draw.roundOutline(var6, var3, 220.0F, 10.0F, 3.0F, 1.0F, 1627389951, null);
      float var7 = var6 + clamp(var5) * 220.0F;
      Draw.round(var7 - 1.5F, var3 - 2.0F, 3.0F, 14.0F, 1.5F, -1);
      Draw.roundOutline(var7 - 1.5F, var3 - 2.0F, 3.0F, 14.0F, 1.5F, 1.0F, -1342177280, null);
   }

   boolean mouseClicked(int var1, int var2, int var3) {
      if (var3 != 0) {
         return this.inside(var1, var2);
      } else if (this.onHexField(var1, var2)) {
         this.editing = true;
         this.typed = String.format(S.d("oHfaCm3Qeg0=", -473302579), this.argb() & 16777215);
         return true;
      } else {
         this.editing = false;
         if (this.onBar(var1, var2, this.hueBarY())) {
            this.drag = 1;
            this.updateDrag(var1, var2);
            return true;
         } else if (this.onBar(var1, var2, this.satBarY())) {
            this.drag = 2;
            this.updateDrag(var1, var2);
            return true;
         } else if (this.onBar(var1, var2, this.lightBarY())) {
            this.drag = 3;
            this.updateDrag(var1, var2);
            return true;
         } else {
            return this.inside(var1, var2);
         }
      }
   }

   private boolean onBar(int var1, int var2, int var3) {
      return var1 >= this.barX() - 3 && var1 <= this.barX() + 220 + 3 && var2 >= var3 - 3 && var2 <= var3 + 10 + 3;
   }

   private boolean onHexField(int var1, int var2) {
      short var3 = 192;
      return var1 >= this.x + 10 - 3 && var1 < this.x + 10 - 3 + var3 && var2 >= this.y + 10 - 2 && var2 < this.y + 10 + 12;
   }

   boolean keyTyped(char var1, int var2) {
      if (!this.editing) {
         return false;
      }

      if (var2 == 28 || var2 == 156) {
         this.applyTyped();
         this.editing = false;
      } else if (var2 == 1) {
         this.editing = false;
      } else if (var2 == 14) {
         if (!this.typed.isEmpty()) {
            this.typed = this.typed.substring(0, this.typed.length() - 1);
            this.applyTyped();
         }
      } else if (var2 == 47 && GuiScreen.isCtrlKeyDown()) {
         String var3 = GuiScreen.getClipboardString();
         if (var3 != null) {
            for (int var4 = 0; var4 < var3.length() && this.typed.length() < 6; var4++) {
               if (isHex(var3.charAt(var4))) {
                  this.typed = this.typed + Character.toUpperCase(var3.charAt(var4));
               }
            }

            this.applyTyped();
         }
      } else if (isHex(var1) && this.typed.length() < 6) {
         this.typed = this.typed + Character.toUpperCase(var1);
         this.applyTyped();
      }

      return true;
   }

   private static boolean isHex(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F';
   }

   private void applyTyped() {
      String var1 = this.typed;
      if (var1.length() == 3) {
         var1 = "" + var1.charAt(0) + var1.charAt(0) + var1.charAt(1) + var1.charAt(1) + var1.charAt(2) + var1.charAt(2);
      }

      if (var1.length() == 6) {
         Integer var2 = Recovered_3j.parseColour(S.d("po0=", -964369599) + var1, 255);
         if (var2 != null) {
            float[] var3 = rgbToHsl(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF);
            this.hue = var3[0];
            this.sat = var3[1];
            this.light = var3[2];
            this.commit(S.d("iFw=", 1217137939) + var1);
         }
      }
   }

   private void updateDrag(int var1, int var2) {
      float var3 = clamp((var1 - this.barX()) / 220.0F);
      if (this.drag == 1) {
         this.hue = var3;
      } else if (this.drag == 2) {
         this.sat = var3;
      } else if (this.drag == 3) {
         this.light = var3;
      }

      this.commit();
   }

   private void commit() {
      this.commit(String.format(S.d("EqdirV5cvG8Clw==", -878237845), this.argb() & 16777215));
   }

   private void commit(String var1) {
      if (this.sink != null) {
         Integer var3 = Recovered_3j.parseColour(var1, 255);
         this.sink.set((var3 == null ? this.argb() : var3) & 16777215);
         ClickGui.markDirty();
      } else {
         String var2 = this.prop.getString();
         if (!var1.equalsIgnoreCase(var2)) {
            this.prop.set(var1);
            if (this.edited != null) {
               this.edited.edited(this.prop, var2);
            }

            ClickGui.markDirty();
         }
      }
   }

   private static float clamp(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private static int hsl(float var0, float var1, float var2) {
      float var3;
      float var4;
      float var5;
      if (var1 <= 0.0F) {
         var5 = var2;
         var4 = var2;
         var3 = var2;
      } else {
         float var6 = var2 < 0.5F ? var2 * (1.0F + var1) : var2 + var1 - var2 * var1;
         float var7 = 2.0F * var2 - var6;
         var3 = hue2rgb(var7, var6, var0 + 0.33333334F);
         var4 = hue2rgb(var7, var6, var0);
         var5 = hue2rgb(var7, var6, var0 - 0.33333334F);
      }

      return 0xFF000000 | Math.round(var3 * 255.0F) << 16 | Math.round(var4 * 255.0F) << 8 | Math.round(var5 * 255.0F);
   }

   private static float hue2rgb(float var0, float var1, float var2) {
      if (var2 < 0.0F) {
         var2++;
      }

      if (var2 > 1.0F) {
         var2--;
      }

      if (var2 < 0.16666667F) {
         return var0 + (var1 - var0) * 6.0F * var2;
      } else if (var2 < 0.5F) {
         return var1;
      } else {
         return var2 < 0.6666667F ? var0 + (var1 - var0) * (0.6666667F - var2) * 6.0F : var0;
      }
   }

   private static float[] rgbToHsl(int var0, int var1, int var2) {
      float var3 = var0 / 255.0F;
      float var4 = var1 / 255.0F;
      float var5 = var2 / 255.0F;
      float var6 = Math.max(var3, Math.max(var4, var5));
      float var7 = Math.min(var3, Math.min(var4, var5));
      float var8 = (var6 + var7) / 2.0F;
      float var9;
      float var10;
      if (var6 == var7) {
         var9 = 0.0F;
         var10 = 0.0F;
      } else {
         float var11 = var6 - var7;
         var10 = var8 > 0.5F ? var11 / (2.0F - var6 - var7) : var11 / (var6 + var7);
         if (var6 == var3) {
            var9 = (var4 - var5) / var11 + (var4 < var5 ? 6.0F : 0.0F);
         } else if (var6 == var4) {
            var9 = (var5 - var3) / var11 + 2.0F;
         } else {
            var9 = (var3 - var4) / var11 + 4.0F;
         }

         var9 /= 6.0F;
      }

      return new float[]{var9, var10, var8};
   }

   public interface Sink {
      void set(int var1);
   }
}
