package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_3w;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

abstract class Setting {
   static final int ROW = 14;
   String label;
   String description;
   final Runnable onChange;
   private Setting.BoolGetter shownWhen;
   static final int MODERN_ROW = 22;
   private static final int CLASSIC_INSET = 4;
   static float frameDt = 0.016F;
   static String hoverHint;

   Setting(String var1, String var2, Runnable var3) {
      this.label = var1;
      this.description = var2 == null ? "" : var2;
      this.onChange = var3;
   }

   String tooltip() {
      return this.description;
   }

   int height() {
      return 14;
   }

   Setting shownWhen(Setting.BoolGetter var1) {
      this.shownWhen = var1;
      return this;
   }

   boolean shown() {
      return this.shownWhen == null || this.shownWhen.get();
   }

   abstract void draw(avn var1, int var2, int var3, int var4, int var5, int var6);

   boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
      return false;
   }

   void mouseDragged(int var1, int var2, int var3) {
   }

   void mouseReleased() {
   }

   boolean isFocused() {
      return false;
   }

   void unfocus() {
   }

   boolean keyTyped(char var1, int var2) {
      return false;
   }

   int labelRoom(int var1) {
      return var1 - this.minControl() - 10;
   }

   int minControl() {
      if (this instanceof Setting.Slider) {
         return 96;
      } else if (this instanceof Setting.Bind) {
         return 54;
      } else {
         return this instanceof Setting.Colour ? 44 : 80;
      }
   }

   int controlStart(avn var1, int var2, int var3) {
      return Math.max(controlX(var2, var3), Math.min(var2 + var1.a(this.label) + 10, var2 + var3 - this.minControl()));
   }

   static int controlX(int var0, int var1) {
      return var0 + Math.round(var1 * 0.45F);
   }

   int modernHeight() {
      return Math.max(22, this.height() + 4);
   }

   int modernHeight(int var1) {
      return this.modernHeight();
   }

   void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
      this.draw(var1, var2 - 4, var3 + (this.modernHeight() - this.height()) / 2, var4 + 4, var5, var6);
   }

   boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
      return this.mouseClicked(var1 - 4, var2 + (this.modernHeight() - this.height()) / 2, var3 + 4, var4, var5, var6);
   }

   void dragModern(int var1, int var2, int var3) {
      this.mouseDragged(var1 - 4, var2 + 4, var3);
   }

   static void modernLabel(avn var0, String var1, int var2, int var3, int var4, int var5) {
      var0.a(fit(var0, var1, var4), var2, var3 + 7, var5);
   }

   static String fit(avn var0, String var1, int var2) {
      return var0.a(var1) <= var2 ? var1 : var0.a(var1, Math.max(0, var2 - var0.a(S.d("lvAoaw==", -1756491354)))).trim() + S.d("6JCYmw==", 1118501071);
   }

   static int controlWidth(avn var0, String var1, int var2, int var3, int var4) {
      int var5 = var2 - var0.a(var1) - 10;
      return Math.max(var4, Math.min(var3, Math.max(var5, var4)));
   }

   static void modernField(float var0, float var1, float var2, float var3, boolean var4, boolean var5) {
      if (var4) {
         Draw.glow(var0, var1, var2, var3, 5.0F, 4.0F, 1224736767, Theme.guiStops());
      }

      Draw.round(var0, var1, var2, var3, 5.0F, var5 ? 1879048192 : 1375731712);
      Draw.roundVertical(var0, var1, var2, var3, 5.0F, 218103807, 16777215);
      if (var4) {
         Draw.roundOutline(var0, var1, var2, var3, 5.0F, 1.0F, -1, Theme.guiStops());
      } else {
         Draw.roundOutline(var0, var1, var2, var3, 5.0F, 1.0F, var5 ? 1224736767 : 587202559, null);
      }
   }

   static boolean inside(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= var2 && var0 < var2 + var4 && var1 >= var3 && var1 < var3 + var5;
   }

   static void cardFrame(float var0, float var1, float var2, float var3, float var4, boolean var5, boolean var6, int[] var7) {
      if (var5) {
         int var8 = Theme.ACCENT | 0xFF000000;
         Draw.round(var0, var1, var2, var3, var4, var8 & 16777215 | 369098752);
         Draw.glow(var0, var1, var2, var3, var4, 5.0F, var8 & 16777215 | 855638016, var7);
         Draw.roundOutline(var0, var1, var2, var3, var4, 1.5F, var8, var7);
         float var9 = var0 + var2 - 8.5F;
         float var10 = var1 + 8.0F;
         Draw.circle(var9, var10, 5.2F, var8);
         Draw.line(var9 - 2.1F, var10 + 0.1F, var9 - 0.6F, var10 + 1.9F, 1.1F, -1);
         Draw.line(var9 - 0.6F, var10 + 1.9F, var9 + 2.3F, var10 - 1.8F, 1.1F, -1);
      } else {
         Draw.round(var0, var1, var2, var3, var4, var6 ? 620756991 : 318767103);
         Draw.roundOutline(var0, var1, var2, var3, var4, 1.0F, var6 ? 1191182335 : 520093695, null);
      }
   }

   void changed() {
      if (this.onChange != null) {
         this.onChange.run();
      }

      ClickGui.markDirty();
   }

   static float approach(float var0, float var1, float var2) {
      var0 += (var1 - var0) * (1.0F - (float)Math.exp(-frameDt / Math.max(1.0E-4F, var2)));
      return Math.abs(var1 - var0) < 0.002F ? var1 : var0;
   }

   Property property() {
      return null;
   }

   boolean modified() {
      Property var1 = this.property();
      if (var1 != null && var1.getDefault() != null && !var1.isList()) {
         String var2 = var1.getString();
         String var3 = var1.getDefault();
         if (var2.equals(var3)) {
            return false;
         }

         try {
            return Math.abs(Double.parseDouble(var2) - Double.parseDouble(var3)) > 1.0E-9;
         } catch (NumberFormatException var5) {
            return !var2.equalsIgnoreCase(var3);
         }
      } else {
         return false;
      }
   }

   void reset() {
      Property var1 = this.property();
      if (var1 != null && var1.getDefault() != null && !var1.isList()) {
         var1.set(var1.getDefault());
         this.changed();
      }
   }

   static void drawHudPreview(ave var0, HudMovable var1, int var2, int var3, int var4, int var5) {
      avn var6 = var0.k;
      float var7 = var1.hudScale();
      int[] var8 = var1.previewSize(var6);
      float var9 = Math.max(1, var8[0]) * var7;
      float var10 = Math.max(1, var8[1]) * var7;
      float var11 = Math.min(1.0F, Math.min((var4 - 12) / var9, (var5 - 12) / var10));
      float var12 = var7 * var11;
      bfl.E();
      bfl.b(var2 + (var4 - var8[0] * var12) / 2.0F, var3 + (var5 - var8[1] * var12) / 2.0F, 0.0F);
      bfl.a(var12, var12, 1.0F);
      var1.drawPreview(var6, 0, 0);
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   static final class Bind extends Setting {
      private static final List<Setting.Bind> ALL = new ArrayList<>();
      private final Property prop;
      private final Property hold;
      private final Property doubleTap;
      private boolean listening;
      private int pendingCtrl;
      private int pendingShift;

      @Override
      Property property() {
         return this.prop;
      }

      Bind(String var1, Property var2) {
         this(var1, var2, Snowy.instance.getBinds().holdOf(var2), Snowy.instance.getBinds().doubleOf(var2));
      }

      private Bind(String var1, Property var2, Property var3, Property var4) {
         super(
            var1,
            var2.comment
               + S.d(
                  "KhSvj3fhTUPYdObWrRlvHw1p+9/TSDpkLFpKGbd1m+L+0+/xcP2f67MXbwVjBDeoLMbqiuxNBppVSu769LSpsHWpMsEqtCSQP3R0qYKaO+L2PA8ZgeCGpSkXvlpOdQ495TqN49YyKYI5xvW+TNgXcIPYYkEFWwBIwIfR19METC/EH5+QkHONGfvRLd2chPXpC8R3p6300OE=",
                  -1962025652
               )
               + (
                  var3 != null
                     ? S.d(
                        "Bv4ZNYo0vFWEVB+xfPGN0UByKbZa6rEzKBXFRWSFUmVg2WWaG32Oi7w6XzjZnJkYRanixi9gUS6wcwzeZmagO3fnm0mYWT6/tX1MJPlEzcJz6YHkPGjbxJ/+Wp6KeAuJ0gvWZy5mTXjNxE1aAQuW2rrWPll2xV4lXdwPF04I8THDrd6cO/ND6yZn",
                        1455547835
                     )
                     : ""
               )
               + (
                  var4 != null
                     ? S.d(
                        "1r5BFqoyCi/aHpzJUzvOdsOSMRPdjX9T/awQ694zaUcihb4mboQZVwR5f5zgr7xgMvUUu+6xGDdW2Lh6F07N1oXcPddzElRNonhe6UPKkPxA5W9kqi+rhOTYxWt34Xx5KA1uJeAcyhyGuvZeq+auM/IoXXoJSBdJQ4m7KGhlFf2lZLOEjFH/b0fNAZ1tsVkEm09TryuaoBx6uf0MU3lpbDRMDvF2oO//Aycz0pvscA+54W47",
                        -1480952463
                     )
                     : ""
               ),
            null
         );
         this.prop = var2;
         this.hold = var3;
         this.doubleTap = var4;
         ALL.add(this);
      }

      private boolean isHold() {
         return this.hold != null && this.hold.getBoolean() && this.prop.getInt() != 0;
      }

      private boolean isDouble() {
         return !this.isHold() && this.doubleTap != null && this.doubleTap.getBoolean() && this.prop.getInt() != 0;
      }

      private String mode() {
         return this.isHold() ? S.d("dCWa+BTiRd5D6A==", 597333368) : (this.isDouble() ? S.d("Ts18KoVzwVIGIhMuryY=", -347651943) : "");
      }

      private String pendingMode() {
         return this.pendingCtrl != 0 ? S.d("uF28nqoMNmXXXQ==", 583955655) : (this.pendingShift != 0 ? S.d("ufZovjHRkl2PrgU44Ec=", 2036574354) : "");
      }

      private static boolean isShift(int var0) {
         return var0 == 42 || var0 == 54;
      }

      private static boolean isCtrl(int var0) {
         return var0 == 29 || var0 == 157 || ave.a && (var0 == 219 || var0 == 220);
      }

      private void pollCtrl() {
         if (this.listening && this.pendingCtrl != 0 && !Keyboard.isKeyDown(this.pendingCtrl)) {
            this.set(this.pendingCtrl, false, false);
         } else if (this.listening && this.pendingShift != 0 && this.pendingCtrl == 0 && !Keyboard.isKeyDown(this.pendingShift)) {
            this.set(this.pendingShift, false, false);
         }
      }

      List<String> clashes() {
         ArrayList var1 = new ArrayList();
         int var2 = this.prop.getInt();
         if (var2 == 0) {
            return var1;
         }

         for (Setting.Bind var4 : ALL) {
            if (var4 != this && var4.prop != this.prop && var4.prop.getInt() == var2) {
               var1.add(var4.label);
            }
         }

         return var1;
      }

      @Override
      String tooltip() {
         List var1 = this.clashes();
         if (var1.isEmpty()) {
            return this.description;
         }

         StringBuilder var2 = new StringBuilder(S.d("MU3Tt5Mhpb387vguJ3ADdwFKYyzO83DuR66d3sl8", 159449092));

         for (int var3 = 0; var3 < var1.size(); var3++) {
            var2.append(var3 == 0 ? "" : S.d("l6P3ig==", 1548340835)).append((String)var1.get(var3));
         }

         return var2.toString();
      }

      String headerText() {
         this.pollCtrl();
         return this.listening
            ? S.d("Hbk=", -1152925185) + this.pendingMode() + S.d("UShfwbvDizs=", 1752214644)
            : S.d("ZPg=", -297125718) + this.mode() + keyName(this.prop.getInt()) + S.d("TOA=", 71155480);
      }

      static String keyName(int var0) {
         if (var0 == 0) {
            return S.d("FS7/g50GgaM=", -106857113);
         }

         if (var0 < 0) {
            return S.d("uOk=", 899967799) + (var0 + 100 + 1);
         }

         String var1 = Keyboard.getKeyName(var0);
         return var1 == null ? S.d("wOhg40YlwgY=", 1659052296) + var0 : var1;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.pollCtrl();
         String var7 = this.listening
            ? (
               this.pendingCtrl != 0
                  ? S.d("K6+aWU8qnQa8v+VpIYfgygrd6+sBXncRm+dAY2cqtvuohA88gOW6Cw==", -107621337)
                  : (
                     this.pendingShift != 0
                        ? S.d("QiPr5PNLGbaNP7LpBpac81zuCh87VtwY+O7pLN003sUajxVWrIFfqv8DeNo=", -1597387764)
                        : S.d("BkLygKeeC0VW9ZXUTuKj8vviZdOIp3JMxCBD6A==", 1529220349)
                  )
            )
            : S.d("De4=", 874311068) + this.mode() + keyName(this.prop.getInt()) + S.d("Vcg=", -779723052);
         int var8 = var1.a(var7);
         var1.a(var1.a(this.label, var4 - var8 - 12), var2 + 4, var3 + 3, Theme.TEXT);
         var1.a(var7, var2 + var4 - 4 - var8, var3 + 3, this.listening ? Theme.ACCENT : Theme.ACCENT_TEXT);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 == 0) {
            this.listening = true;
            this.pendingCtrl = 0;
            this.pendingShift = 0;
         }

         return true;
      }

      String chipText() {
         this.pollCtrl();
         return this.listening ? this.pendingMode() + S.d("KDvcscaK", 426354761) : this.mode() + keyName(this.prop.getInt());
      }

      boolean isListening() {
         return this.listening;
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = this.chipText();
         int var8 = this.controlStart(var1, var2, var4);
         int var9 = Math.min(var2 + var4 - var8, Math.max(50, var1.a(var7) + 18));
         int var10 = var2 + var4 - var9;
         modernLabel(var1, this.label, var2, var3, var8 - var2 - 6, Theme.TEXT);
         modernField(var10, var3 + 3, var9, 16.0F, this.listening, inside(var5, var6, var10, var3 + 3, var9, 16));
         if (this.listening) {
            float var11 = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 160.0);
            Draw.glow(var10, var3 + 3, var9, 16.0F, 5.0F, 5.0F, Math.round(112.0F * var11) << 24 | 16777215, Theme.guiStops());
         }

         var1.a(
            var7, var10 + (var9 - var1.a(var7)) / 2.0F, var3 + 7, this.listening ? Theme.ACCENT_TEXT : (this.prop.getInt() == 0 ? Theme.TEXT_DIM : Theme.TEXT)
         );
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.mouseClicked(var1, var2, var3, var4, var5, var6);
      }

      @Override
      boolean isFocused() {
         return this.listening;
      }

      @Override
      void unfocus() {
         this.listening = false;
         this.pendingCtrl = 0;
         this.pendingShift = 0;
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (!this.listening) {
            return false;
         }

         if (var2 == 1 || var2 == 211) {
            this.set(0, false, false);
         } else if (this.hold != null && isCtrl(var2)) {
            this.pendingCtrl = var2;
         } else if (this.doubleTap != null && isShift(var2)) {
            this.pendingShift = var2;
         } else if (var2 != 0) {
            boolean var3 = this.pendingCtrl != 0 || axu.q();
            this.set(var2, this.holdFor(var3), this.doubleFor(var3, this.pendingShift != 0 || axu.r()));
         }

         return true;
      }

      private boolean holdFor(boolean var1) {
         return this.hold != null && var1;
      }

      private boolean doubleFor(boolean var1, boolean var2) {
         return this.doubleTap != null && var2 && !var1;
      }

      boolean mousePressed(int var1) {
         if (this.listening && var1 >= 0) {
            boolean var2 = this.pendingCtrl != 0 || axu.q();
            this.set(var1 - 100, this.holdFor(var2), this.doubleFor(var2, this.pendingShift != 0 || axu.r()));
            return true;
         } else {
            return false;
         }
      }

      private void set(int var1, boolean var2, boolean var3) {
         this.unfocus();
         boolean var4 = false;
         if (this.prop.getInt() != var1) {
            this.prop.set(var1);
            var4 = true;
         }

         if (this.hold != null && this.hold.getBoolean() != var2) {
            this.hold.set(var2);
            var4 = true;
         }

         if (this.doubleTap != null && this.doubleTap.getBoolean() != var3) {
            this.doubleTap.set(var3);
            var4 = true;
         }

         if (var4) {
            this.changed();
         }
      }
   }

   interface BoolGetter {
      boolean get();
   }

   interface BoolSetter {
      void set(boolean var1);
   }

   static final class Button extends Setting {
      private final String action;
      private final Runnable run;

      Button(String var1, String var2, String var3, Runnable var4) {
         super(var1, var2, null);
         this.action = var3;
         this.run = var4;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = var1.a(this.action);
         boolean var8 = inside(var5, var6, var2, var3, var4, 14);
         var1.a(var1.a(this.label, var4 - var7 - 16), var2 + 4, var3 + 3, Theme.TEXT);
         int var9 = var2 + var4 - var7 - 10;
         if (var8) {
            Theme.fill(var9, var3 + 1, var2 + var4 - 2, var3 + 14 - 1);
         } else {
            avp.a(var9, var3 + 1, var2 + var4 - 2, var3 + 14 - 1, Theme.OFF);
         }

         var1.a(this.action, var9 + 4, var3 + 3, Theme.TEXT);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         this.run.run();
         return true;
      }

      @Override
      int modernHeight() {
         return 22;
      }

      private boolean solo() {
         return this.label.equalsIgnoreCase(this.action);
      }

      @Override
      int labelRoom(int var1) {
         return this.solo() ? var1 : var1 - 62;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.solo() ? var2 : Math.max(controlX(var2, var4), Math.min(var2 + var1.a(this.label) + 10, var2 + var4 - 56));
         float var8 = var2 + var4 - var7;
         if (!this.solo()) {
            modernLabel(var1, this.label, var2, var3, var7 - var2 - 6, Theme.TEXT);
         }

         boolean var9 = inside(var5, var6, var7, var3 + 3, (int)var8, 16);
         if (var9) {
            Draw.glow(var7, var3 + 3, var8, 16.0F, 5.0F, 4.0F, 1358954495, Theme.guiStops());
            Draw.roundGradient(var7, var3 + 3, var8, 16.0F, 5.0F, Theme.guiStops(), 192);
         } else {
            Draw.round(var7, var3 + 3, var8, 16.0F, 5.0F, 1375731712);
            Draw.roundOutline(var7, var3 + 3, var8, 16.0F, 5.0F, 1.0F, -1056964609, Theme.guiStops());
         }

         var1.a(this.action, var7 + (var8 - var1.a(this.action)) / 2.0F, var3 + 7, -1);
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.mouseClicked(var1, var2, var3, var4, var5, var6);
      }
   }

   interface CardArt {
      void draw(String var1, float var2, float var3, float var4, float var5, float var6);
   }

   static final class Cards extends Setting {
      private final Property prop;
      private Setting.CardArt art;
      private static final int PER_ROW = 3;
      private static final int CARD_H = 28;
      private static final int ART_CARD_H = 52;
      private static final int GAP = 6;
      private static final int TOP = 15;

      Cards(Property var1, Runnable var2) {
         super(var1.getName(), var1.comment, var2);
         this.prop = var1;
      }

      Setting.Cards art(Setting.CardArt var1) {
         this.art = var1;
         return this;
      }

      private int cardH() {
         return this.art != null ? 52 : 28;
      }

      private static float spin() {
         return (float)(System.currentTimeMillis() % 7200L) / 20.0F;
      }

      @Override
      Property property() {
         return this.prop;
      }

      private String[] options() {
         String[] var1 = this.prop.getValidValues();
         return var1 == null ? new String[0] : var1;
      }

      private int rows() {
         int var1 = this.options().length;
         return (var1 + 3 - 1) / 3;
      }

      @Override
      int modernHeight() {
         return 15 + Math.max(1, this.rows()) * (this.cardH() + 6);
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         modernLabel(var1, this.label, var2, var3, var4, Theme.TEXT);
         String[] var7 = this.options();
         int var8 = (var4 - 12) / 3;
         int var9 = this.cardH();
         float var10 = spin();
         int[] var11 = Theme.guiStops();

         for (int var12 = 0; var12 < var7.length; var12++) {
            int var13 = var12 % 3;
            int var14 = var12 / 3;
            int var15 = var2 + var13 * (var8 + 6);
            int var16 = var3 + 15 + var14 * (var9 + 6);
            boolean var17 = var7[var12].equals(this.prop.getString());
            boolean var18 = inside(var5, var6, var15, var16, var8, var9);
            cardFrame(var15, var16, var8, var9, 5.0F, var17, var18, var11);
            if (this.art != null) {
               int var19 = var9 - 16;
               Draw.round(var15 + 4, var16 + 3, var8 - 8, var19, 4.0F, 1930038550);
               this.art.draw(var7[var12], var15 + 4, var16 + 3, var8 - 8, var19, var10);
               String var20 = fit(var1, this.shown(var7[var12]), var8 - 6);
               int var21 = var1.a(var20);
               var1.a(var20, var15 + (var8 - var21) / 2, var16 + var9 - 11, var17 ? -1 : Theme.TEXT);
            } else {
               String var22 = fit(var1, this.shown(var7[var12]), var8 - 12);
               int var23 = var1.a(var22);
               var1.a(var22, var15 + (var8 - var23) / 2, var16 + (var9 - 8) / 2, var17 ? -1 : Theme.TEXT);
            }
         }
      }

      private String shown(String var1) {
         String var2 = this.label.split(S.d("h7g=", -690692528))[0];
         return var1.length() > var2.length() + 1 && var1.toLowerCase(Locale.ROOT).startsWith(var2.toLowerCase(Locale.ROOT) + S.d("fmw=", 1235127452))
            ? var1.substring(var2.length() + 1)
            : var1;
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         String[] var7 = this.options();
         int var8 = (var3 - 12) / 3;
         int var9 = this.cardH();

         for (int var10 = 0; var10 < var7.length; var10++) {
            int var11 = var10 % 3 * (var8 + 6);
            int var12 = 15 + var10 / 3 * (var9 + 6);
            if (var4 >= var11 && var4 < var11 + var8 && var5 >= var12 && var5 < var12 + var9) {
               if (!var7[var10].equals(this.prop.getString())) {
                  this.prop.set(var7[var10]);
                  this.changed();
               }

               return true;
            }
         }

         return false;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = this.prop.getString();
         int var8 = var1.a(var7);
         var1.a(var1.a(this.label, var4 - var8 - 12), var2 + 4, var3 + 3, Theme.TEXT);
         var1.a(var7, var2 + var4 - 4 - var8, var3 + 3, Theme.ACCENT_TEXT);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0 && var6 != 1) {
            return false;
         }

         String[] var7 = this.options();
         if (var7.length == 0) {
            return false;
         }

         int var8 = 0;

         for (int var9 = 0; var9 < var7.length; var9++) {
            if (var7[var9].equals(this.prop.getString())) {
               var8 = var9;
            }
         }

         var8 = (var8 + (var6 == 0 ? 1 : var7.length - 1)) % var7.length;
         this.prop.set(var7[var8]);
         this.changed();
         return true;
      }
   }

   static final class Colour extends Setting {
      private final Property prop;
      private final Setting.Colour.Edited edited;
      private boolean focused;
      private String buffer = "";

      @Override
      Property property() {
         return this.prop;
      }

      Colour(Property var1, Setting.Colour.Edited var2) {
         super(var1.getName(), var1.comment + S.d("nt/8o8daq9rqGqIWLPpAIMLVEWCPIcOjJXReXXEIxZnLE6u3RHE=", 817698764), null);
         this.prop = var1;
         this.edited = var2;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7;
         if (this.focused) {
            var7 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("9Bs=", 702891942) : S.d("09Y=", 414996460));
         } else {
            var7 = this.prop.getString();
         }

         int var8 = Math.max(var1.a(var7), var1.a(S.d("OXCSbHBkCEjstI2rJa3u7g==", -1288975770)));
         byte var9 = 10;
         var1.a(var1.a(this.label, var4 - var8 - var9 - 16), var2 + 4, var3 + 3, Theme.TEXT);
         int var10 = var2 + var4 - 4 - var8;
         if (this.focused) {
            Theme.fill(var10 - 2, var3 + 1, var2 + var4 - 2, var3 + 14 - 1);
            avp.a(var10 - 1, var3 + 2, var2 + var4 - 3, var3 + 14 - 2, Theme.FIELD);
         }

         var1.a(var7, var10, var3 + 3, this.focused ? Theme.TEXT : Theme.ACCENT_TEXT);
         int var11 = var10 - var9 - 5;
         Integer var12 = Recovered_3w.parseColour(this.focused ? this.buffer : this.prop.getString(), 255);
         avp.a(var11 - 1, var3 + 2, var11 + var9 + 1, var3 + 14 - 2, -5197648);
         avp.a(var11, var3 + 3, var11 + var9, var3 + 14 - 3, var12 != null ? var12 : -12566464);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 == 0 && !this.focused) {
            this.focused = true;
            this.buffer = this.prop.getString();
         }

         return true;
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.controlStart(var1, var2, var4);
         float var8 = var2 + var4 - var7;
         modernLabel(var1, this.label, var2, var3, var7 - var2 - 6, Theme.TEXT);
         if (this.focused) {
            modernField(var7, var3 + 3, var8, 16.0F, true, false);
            String var14 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("4jo=", 455983400) : S.d("BW8=", -429573463));
            var1.a(fit(var1, var14, (int)var8 - 10), var7 + 6, var3 + 7, Theme.TEXT);
         } else {
            String var9 = this.prop.getString();
            int[] var10 = Recovered_3w.gradient(var9);
            if (var10 == null) {
               Integer var11 = Recovered_3w.parseColour(var9, 255);
               int var12 = var11 != null ? var11 : -12566464;
               var10 = new int[]{var12, var12};
            }

            float var15 = var8 - 22.0F;
            boolean var16 = inside(var5, var6, var7, var3 + 3, (int)var8, 16);
            Draw.glow(var7, var3 + 3, var15, 16.0F, 5.0F, 4.0F, var16 ? 1627389951 : 822083583, var10);
            Draw.roundGradient(var7, var3 + 3, var15, 16.0F, 5.0F, var10, 255);
            Draw.roundVertical(var7, var3 + 3, var15, 16.0F, 5.0F, 822083583, 16777215);
            Draw.roundOutline(var7, var3 + 3, var15, 16.0F, 5.0F, 1.0F, 822083583, null);
            if (var16) {
               String var13 = fit(var1, var9, (int)var15 - 10);
               var1.a(var13, var7 + (var15 - var1.a(var13)) / 2.0F, var3 + 7, -1);
            }

            float var17 = var2 + var4 - 16;
            Draw.round(var17, var3 + 3, 16.0F, 16.0F, 5.0F, var10[var10.length - 1] | 0xFF000000);
            Draw.roundVertical(var17, var3 + 3, 16.0F, 16.0F, 5.0F, 956301311, 16777215);
            Draw.roundOutline(var17, var3 + 3, 16.0F, 16.0F, 5.0F, 1.0F, 1358954495, null);
         }
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 == 0 && !this.focused && var4 >= var3 - 18) {
            ColorPicker.open(this.prop, this.edited);
            return true;
         } else {
            return this.mouseClicked(var1, var2, var3, var4, var5, var6);
         }
      }

      @Override
      boolean isFocused() {
         return this.focused;
      }

      @Override
      void unfocus() {
         if (this.focused) {
            this.focused = false;
            String var1 = this.prop.getString();
            String var2 = this.buffer.trim();
            if (!var2.equalsIgnoreCase(var1)) {
               this.prop.set(var2);
               this.edited.edited(this.prop, var1);
               this.changed();
            }
         }
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (!this.focused) {
            return false;
         }

         if (var2 == 1) {
            this.focused = false;
         } else if (var2 == 28 || var2 == 156) {
            this.unfocus();
         } else if (var2 == 14) {
            this.buffer = !axu.q() && !this.buffer.isEmpty() ? this.buffer.substring(0, this.buffer.length() - 1) : "";
         } else if (axu.e(var2)) {
            this.buffer = this.buffer + axu.o().trim();
         } else if (f.a(var1) && var1 != ' ') {
            this.buffer = this.buffer + var1;
         }

         if (this.buffer.length() > 9) {
            this.buffer = this.buffer.substring(0, 9);
         }

         return true;
      }

      interface Edited {
         void edited(Property var1, String var2);
      }
   }

   static final class ColourList extends Setting {
      private static final int ENTRY = 14;
      private static final int BUTTON = 12;
      private static final int SW = 14;
      private final Property prop;
      private final List<String> items = new ArrayList<>();

      @Override
      Property property() {
         return this.prop;
      }

      ColourList(Property var1, Runnable var2) {
         super(
            var1.getName(),
            var1.comment
               + S.d(
                  "MoeMcUpme8qZDooxseajIOGUxenZs0Tc4xCq3yjFf+5Iy2CfOYtVq/3XZ5ldpew9PETv7Dt9HM0mdvF/uiI1PL1eb11M0we9FUdSUBPaW7DdxXM5mYhr5Zsg1fIeZc1LTmenIAQq/sMJKHPgst+OqeG6o5FytCuEUCOrAg==",
                  974040985
               ),
            var2
         );
         this.prop = var1;

         for (String var6 : var1.getStringList()) {
            this.items.add(var6);
         }
      }

      @Override
      int labelRoom(int var1) {
         return var1 - 12 - 8;
      }

      @Override
      int height() {
         return 14 + this.items.size() * 14 + 2;
      }

      private static int colour(String var0) {
         Integer var1 = Recovered_3w.parseColour(var0, 255);
         return var1 != null ? var1 : -12566464;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         var1.a(fit(var1, this.label, var4 - 12 - 8), var2 + 4, var3 + 3, Theme.TEXT);
         boolean var7 = inside(var5, var6, var2 + var4 - 12 - 4, var3, 16, 14);
         var1.a(S.d("LvY=", -1024584492), var2 + var4 - 4 - var1.a(S.d("dHk=", 1124077649)), var3 + 3, var7 ? Theme.TEXT : Theme.ACCENT_TEXT);

         for (int var8 = 0; var8 < this.items.size(); var8++) {
            int var9 = var3 + 14 + var8 * 14;
            int var10 = var2 + 4;
            avp.a(var10, var9, var10 + 14 + 2, var9 + 12, -5197648);
            avp.a(var10 + 1, var9 + 1, var10 + 14 + 1, var9 + 11, colour(this.items.get(var8)));
            var1.a(var1.a(this.items.get(var8), var4 - 14 - 12 - 20), var10 + 14 + 7, var9 + 2, Theme.TEXT);
            boolean var11 = inside(var5, var6, var2 + var4 - 12 - 2, var9, 14, 12);
            var1.a(S.d("Xec=", 205006840), var2 + var4 - 4 - var1.a(S.d("7jc=", 1967805749)), var9 + 2, var11 ? -10166 : Theme.TEXT_DIM);
         }
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         if (var5 < var2 + 14) {
            if (var4 >= var1 + var3 - 12 - 4) {
               this.items.add(S.d("CEFsC19d039qiHTO5oM=", -1328997247));
               this.store();
               this.openPicker(this.items.size() - 1);
            }

            return true;
         } else {
            int var7 = (var5 - var2 - 14) / 14;
            if (var7 >= 0 && var7 < this.items.size()) {
               if (var4 >= var1 + var3 - 12 - 2) {
                  this.items.remove(var7);
                  this.store();
               } else {
                  this.openPicker(var7);
               }

               return true;
            } else {
               return true;
            }
         }
      }

      private void openPicker(final int var1) {
         ColorPicker.open(colour(this.items.get(var1)) & 16777215, new ColorPicker.Sink() {
            @Override
            public void set(int var1x) {
               if (var1 < ColourList.this.items.size()) {
                  ColourList.this.items.set(var1, String.format(S.d("PDFYFfNmMbw2Hg==", 2147382565), var1x & 16777215));
                  ColourList.this.store();
               }
            }
         });
      }

      private void store() {
         this.prop.set(this.items.toArray(new String[0]));
         this.changed();
      }
   }

   static final class Grid extends Setting {
      private static final int HEAD = 12;
      private static final int LINE = 13;
      private static final int BOX = 9;
      private final String[] columns;
      private final String[] columnNames;
      private final String[] rows;
      private final Property[][] cells;
      private avn font;

      Grid(String var1, String var2, String[] var3, String[] var4, String[] var5, Property[][] var6, Runnable var7) {
         super(var1, var2, var7);
         this.columns = var3;
         this.columnNames = var4;
         this.rows = var5;
         this.cells = var6;
      }

      @Override
      int height() {
         return 12 + this.rows.length * 13 + 2;
      }

      @Override
      int modernHeight() {
         return this.height() + 4;
      }

      private static int columnWidth(avn var0, String var1) {
         return Math.max(19, var0.a(var1) + 6);
      }

      private int[] columnMiddles(avn var1, int var2, int var3) {
         int[] var4 = new int[this.columns.length];
         int var5 = var2 + var3;

         for (int var6 = this.columns.length - 1; var6 >= 0; var6--) {
            int var7 = columnWidth(var1, this.columns[var6]);
            var4[var6] = var5 - var7 / 2;
            var5 -= var7;
         }

         return var4;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawGrid(var1, var2 + 4, var3 + 1, var4 - 6, var5, var6);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.clickGrid(var1 + 4, var2 + 1, var3 - 6, var4, var5, var6);
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawGrid(var1, var2, var3 + 2, var4, var5, var6);
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.clickGrid(var1, var2 + 2, var3, var4, var5, var6);
      }

      private void drawGrid(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.font = var1;
         int[] var7 = this.columnMiddles(var1, var2, var4);
         int var8 = var7[0] - columnWidth(var1, this.columns[0]) / 2;
         var1.a(fit(var1, this.label, var8 - var2 - 4), var2, var3 + 2, Theme.TEXT_DIM);

         for (int var9 = 0; var9 < this.columns.length; var9++) {
            int var10 = columnWidth(var1, this.columns[var9]);
            boolean var11 = inside(var5, var6, var7[var9] - var10 / 2, var3, var10, 12);
            if (var11) {
               hoverHint = this.columnNames[var9]
                  + S.d("MCsUDJfHlommfQqtQhQMRNR4Le0eNNqCU7ugBQREhcjerpYKptVgmJLkZj4OfrDE855w6Nhbxhmxf/AbFqjBeKWdZ5wuAA==", 688166558);
            }

            var1.a(this.columns[var9], var7[var9] - var1.a(this.columns[var9]) / 2.0F, var3 + 2, var11 ? Theme.TEXT : Theme.TEXT_DIM);
         }

         for (int var17 = 0; var17 < this.rows.length; var17++) {
            int var18 = var3 + 12 + var17 * 13;
            boolean var19 = inside(var5, var6, var2, var18, var8 - var2, 13);
            if (var19) {
               hoverHint = this.rows[var17] + S.d("tveQb/y4LUE6eIliuuvSo2IJkkU3Zn2YvrPI13LcOzLevyPvuWl4wIFopzFb9zTu8vd9OyNjp39kTHeIzBQvig==", -512115568);
            }

            if (var17 % 2 == 0) {
               Draw.round(var2 - 2, var18, var4 + 4, 13.0F, 3.0F, 285212671);
            }

            var1.a(fit(var1, this.rows[var17], var8 - var2 - 4), var2, var18 + 2.5F, var19 ? Theme.TEXT : Theme.TEXT_DIM);

            for (int var12 = 0; var12 < this.columns.length; var12++) {
               boolean var13 = this.cells[var12][var17].getBoolean();
               float var14 = var7[var12] - 4.5F;
               float var15 = var18 + 2.0F;
               boolean var16 = inside(var5, var6, Math.round(var14) - 3, var18, 15, 13);
               if (var16) {
                  hoverHint = this.cells[var12][var17].comment;
               }

               if (var13) {
                  Draw.roundGradient(var14, var15, 9.0F, 9.0F, 2.5F, Theme.guiStops(), var16 ? 255 : 224);
                  Draw.icon(S.d("oiYhLk8Q9EE=", 1627984539), var14 + 1.5F, var15 + 1.5F, 6.0F, -1);
               } else {
                  Draw.round(var14, var15, 9.0F, 9.0F, 2.5F, var16 ? 1342177280 : 939524096);
                  Draw.roundOutline(var14, var15, 9.0F, 9.0F, 2.5F, 1.0F, var16 ? 1895825407 : 822083583, null);
               }
            }
         }
      }

      private boolean clickGrid(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         avn var7 = this.font != null ? this.font : ave.A().k;
         int[] var8 = this.columnMiddles(var7, var1, var3);
         int var9 = var8[0] - columnWidth(var7, this.columns[0]) / 2;

         for (int var10 = 0; var10 < this.columns.length; var10++) {
            int var11 = columnWidth(var7, this.columns[var10]);
            if (inside(var4, var5, var8[var10] - var11 / 2, var2, var11, 12)) {
               this.setAll(var10, -1);
               return true;
            }
         }

         for (int var13 = 0; var13 < this.rows.length; var13++) {
            int var14 = var2 + 12 + var13 * 13;
            if (inside(var4, var5, var1, var14, var9 - var1, 13)) {
               this.setAll(-1, var13);
               return true;
            }

            for (int var12 = 0; var12 < this.columns.length; var12++) {
               if (inside(var4, var5, Math.round(var8[var12] - 4.5F) - 3, var14, 15, 13)) {
                  this.cells[var12][var13].set(!this.cells[var12][var13].getBoolean());
                  this.changed();
                  return true;
               }
            }
         }

         return false;
      }

      private void setAll(int var1, int var2) {
         boolean var3 = true;

         for (int var4 = 0; var4 < this.columns.length; var4++) {
            for (int var5 = 0; var5 < this.rows.length; var5++) {
               if ((var1 < 0 || var4 == var1) && (var2 < 0 || var5 == var2)) {
                  var3 &= this.cells[var4][var5].getBoolean();
               }
            }
         }

         for (int var6 = 0; var6 < this.columns.length; var6++) {
            for (int var7 = 0; var7 < this.rows.length; var7++) {
               if ((var1 < 0 || var6 == var1) && (var2 < 0 || var7 == var2)) {
                  this.cells[var6][var7].set(!var3);
               }
            }
         }

         this.changed();
      }
   }

   static final class Mode extends Setting {
      private final Property prop;
      private static final Map<String, String> SHORT_OPTIONS = new HashMap<>();
      final float[] box = new float[4];

      @Override
      Property property() {
         return this.prop;
      }

      Mode(Property var1, Runnable var2) {
         super(var1.getName(), var1.comment, var2);
         this.prop = var1;
      }

      String value() {
         return this.prop.getString();
      }

      @Override
      String tooltip() {
         String[] var1 = parts(this.description, this.options(), this.value());
         if (var1 == null) {
            return this.description;
         } else {
            return var1[0].isEmpty() ? var1[1] : (var1[1].isEmpty() ? var1[0] : var1[0] + S.d("uBY=", -391088061) + var1[1]);
         }
      }

      String optionTip(String var1) {
         String[] var2 = parts(this.description, this.options(), var1);
         return var2 != null && !var2[1].isEmpty() ? var2[1] : null;
      }

      static String[] parts(String var0, String[] var1, String var2) {
         if (var0 != null && var1 != null) {
            int var3 = -1;
            int var4 = -1;
            int var5 = var0.length();
            ArrayList var6 = new ArrayList();

            for (String var10 : var1) {
               int var11 = marker(var0, var10);
               if (var11 >= 0) {
                  var6.add(new int[]{var11, var10.equals(var2) ? 1 : 0});
               }
            }

            if (var6.isEmpty()) {
               return null;
            }

            Collections.sort(var6, new Comparator<int[]>() {
               public int compare(int[] var1, int[] var2x) {
                  return Integer.compare(var1[0], var2x[0]);
               }
            });
            var3 = ((int[])var6.get(0))[0];

            for (int var13 = 0; var13 < var6.size(); var13++) {
               if (((int[])var6.get(var13))[1] == 1) {
                  var4 = ((int[])var6.get(var13))[0];
                  var5 = var13 + 1 < var6.size() ? ((int[])var6.get(var13 + 1))[0] : var0.length();
               }
            }

            String var14 = var0.substring(0, var3).trim();
            String var15 = var4 < 0 ? "" : var0.substring(var4, var5).trim();
            return new String[]{var14, var15};
         } else {
            return null;
         }
      }

      private static int marker(String var0, String var1) {
         String var2 = var1 + S.d("yTM=", -39989197);
         int var3 = 0;

         while (true) {
            int var4 = var0.indexOf(var2, var3);
            if (var4 < 0) {
               return -1;
            }

            if (var4 == 0 || var4 >= 2 && var0.charAt(var4 - 1) == ' ' && S.d("I/W1W5Wk13BEJw==", 216379580).indexOf(var0.charAt(var4 - 2)) >= 0) {
               return var4;
            }

            var3 = var4 + 1;
         }
      }

      static boolean supports(Property var0) {
         return !var0.isList() && var0.getType() == Property.Type.STRING && var0.getValidValues() != null && var0.getValidValues().length > 0;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = this.prop.getString();
         int var8 = var1.a(var7);
         var1.a(var1.a(this.label, var4 - var8 - 12), var2 + 4, var3 + 3, Theme.TEXT);
         var1.a(var7, var2 + var4 - 4 - var8, var3 + 3, Theme.ACCENT_TEXT);
      }

      String[] options() {
         return this.prop.getValidValues();
      }

      String shown(String var1) {
         String var2 = SHORT_OPTIONS.get(var1);
         if (var2 != null) {
            return var2;
         }

         String var3 = this.label.split(S.d("xVo=", -1452735540))[0];
         return var1.length() > var3.length() + 1 && var1.toLowerCase(Locale.ROOT).startsWith(var3.toLowerCase(Locale.ROOT) + S.d("w2Q=", 1441037149))
            ? var1.substring(var3.length() + 1)
            : var1;
      }

      void choose(String var1) {
         if (!var1.equals(this.prop.getString())) {
            this.prop.set(var1);
            this.changed();
         }
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = this.shown(this.prop.getString());
         int var8 = var4 - var1.a(this.label) - 12;
         int var9 = Math.max(44, Math.min(var8, var1.a(var7) + 26));
         int var10 = var2 + var4 - var9;
         modernLabel(var1, this.label, var2, var3, var10 - var2 - 6, Theme.TEXT);
         boolean var11 = inside(var5, var6, var10, var3 + 3, var9, 16);
         modernField(var10, var3 + 3, var9, 16.0F, false, var11);
         int var12 = var9 - 24;
         float var13 = Math.max(0.75F, Math.min(1.0F, (float)var12 / Math.max(1, var1.a(var7))));
         bfl.E();
         bfl.b(var10 + 7, var3 + 7 + (1.0F - var13) * 4.0F, 0.0F);
         bfl.a(var13, var13, 1.0F);
         var1.a(fit(var1, var7, Math.round(var12 / var13)), 0.0F, 0.0F, Theme.TEXT);
         bfl.F();
         Draw.icon(S.d("joCIsxwsaRl82rQxylY=", -1216598301), var10 + var9 - 14, var3 + 7, 8.0F, var11 ? Theme.TEXT : Theme.TEXT_DIM);
         this.box[0] = var10;
         this.box[1] = var3 + 3;
         this.box[2] = var9;
         this.box[3] = 16.0F;
      }

      @Override
      int labelRoom(int var1) {
         return var1 - 50;
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return var6 == 0 || var6 == 1;
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0 && var6 != 1) {
            return false;
         }

         int var7 = 0;
         String[] var8 = this.options();

         for (int var9 = 0; var9 < var8.length; var9++) {
            if (var8[var9].equals(this.prop.getString())) {
               var7 = var9;
            }
         }

         var7 = (var7 + (var6 == 0 ? 1 : var8.length - 1)) % var8.length;
         this.prop.set(var8[var7]);
         this.changed();
         return true;
      }

      static {
         String[][] var0 = new String[][]{
            {S.d("ZPHxJ9c3VALES9NBx+E3oIThxRr9sYyeU2q6JBOAXgNph4DN", -867287361), S.d("+TowAmXIdnzedDTHGWzeGvnFVIEorpEtuwzr4g==", -1252197259)},
            {S.d("tNADS5FDQ+UklgL+OtGSTxGJ8J25V3Bb10M=", 946076343), S.d("1YsOV+HRJ4eA60v0tRQiJux1", 373405709)},
            {S.d("rJkl8yqo6F3yDFChtmALDlUNVBw=", 856841797), S.d("KtoaFLxcmbE9oPo5", 1989373575)},
            {S.d("yXNHPjT3DuqwVF3A4HoowRK4jDNR+xn6axo=", 1394483998), S.d("W/ZFGGbAe4k=", -1363073285)},
            {S.d("Nk/TMllExlCQEeLngiHzM5mrvzTAPw+H2/0jyw==", -744165645), S.d("YlVbGkh5uJLhZA==", 724006106)},
            {S.d("d81vg2zFGkDtGm6Oxpt3xuLnYjcOwCz5Nh1tqgBs7rvLgA==", 669162215), S.d("SvrEuyPsgJBkV95AoCnj3a8T", 2041339767)},
            {S.d("TpsdoT9MGDQU7EZmf2QrgGBjYm9liPP2", -1352533041), S.d("7YvL+Bz47nnGQA==", 965273752)},
            {S.d("loq1DjaMla71jmiBP2VQ02/KW8lZ0A==", 732801587), S.d("1/2pEwvmd4h4GOMtmOs=", -1696683325)},
            {S.d("ef8tHf5YL9mfOAtZKQbfSHSYRLu80n08", -1931614425), S.d("n/xzhnnUnyCck1ZaC4Q9u/2E", 1070655832)},
            {S.d("nF1GWvAo/suUHtE1GpbhtAlapZFwGvyc", 173548404), S.d("JvVkl7rNjo8IjQ==", 265899979)}
         };

         for (String[] var4 : var0) {
            SHORT_OPTIONS.put(var4[0], var4[1]);
         }
      }
   }

   static final class ModernSwitch {
      static final float W = 26.0F;
      static final float H = 14.0F;

      private ModernSwitch() {
      }

      static float draw(float var0, float var1, boolean var2, float var3) {
         float var4 = var2 ? 1.0F : 0.0F;
         var3 = var3 < 0.0F ? var4 : Setting.approach(var3, var4, 0.05F);
         float var5 = 7.0F;
         if (var3 > 0.01F) {
            Draw.glow(var0, var1, 26.0F, 14.0F, var5, 4.0F, Math.round(70.0F * var3) << 24 | 16777215, Theme.guiStops());
         }

         Draw.round(var0, var1, 26.0F, 14.0F, var5, 1610612736);
         Draw.roundOutline(var0, var1, 26.0F, 14.0F, var5, 1.0F, Draw.fade(1090519039, 1.0F - var3), null);
         if (var3 > 0.01F) {
            Draw.roundGradient(var0, var1, 26.0F, 14.0F, var5, Theme.guiStops(), Math.round(255.0F * var3));
            Draw.roundVertical(var0, var1, 26.0F, 14.0F, var5, Math.round(48.0F * var3) << 24 | 16777215, 16777215);
         }

         float var6 = var0 + var5 + 12.0F * var3;
         Draw.circle(var6, var1 + var5 + 0.7F, var5 - 1.5F, 1342177280);
         Draw.circle(var6, var1 + var5, var5 - 2.0F, Theme.KNOB | 0xFF000000);
         return var3;
      }
   }

   static final class PetCards extends Setting {
      private final Recovered_1b cosmetics;
      private final Property petType;
      private final Property catBreed;
      private final Property bunnyBreed;
      private final Property bunnyEars;
      private static final int PER_ROW = 3;
      private static final int CARD_H = 62;
      private static final int GAP = 6;
      private static final int TOP = 15;
      private static final float BASE_YAW = 208.0F;
      private final Map<String, float[]> look = new HashMap<>();

      PetCards(Recovered_1b var1) {
         super(S.d("A00WJlBe", -1201174508), S.d("r6qgInDlx+JT941q6ncZxhoEQyqLF7nld8Xj5LRNeo4UG8UO8ErxSUxRz77LQLDqwWNHyVudoDzi2rDBMpfblFkd", -261897363), null);
         this.cosmetics = var1;
         this.petType = var1.petTypeProp();
         this.catBreed = var1.catBreedProp();
         this.bunnyBreed = var1.bunnyBreedProp();
         this.bunnyEars = var1.bunnyEarsProp();
      }

      @Override
      Property property() {
         return this.petType;
      }

      private String[][] opts() {
         String[] var1 = this.catBreed.getValidValues();
         String[] var2 = this.bunnyBreed.getValidValues();
         if (var1 == null) {
            var1 = new String[0];
         }

         if (var2 == null) {
            var2 = new String[0];
         }

         String[][] var3 = new String[var1.length + var2.length][];
         int var4 = 0;

         for (String var8 : var1) {
            var3[var4++] = new String[]{S.d("knS221ZW", -1374582185), var8};
         }

         for (String var12 : var2) {
            var3[var4++] = new String[]{S.d("qQEmIcrl5j/E6A==", 1587971930), var12};
         }

         return var3;
      }

      private boolean selected(String var1, String var2) {
         return !var1.equals(this.petType.getString())
            ? false
            : var2.equals((S.d("MU3gSxbt", -2103018872).equals(var1) ? this.catBreed : this.bunnyBreed).getString());
      }

      private int rows(int var1) {
         return (var1 + 3 - 1) / 3;
      }

      @Override
      int modernHeight() {
         return 15 + Math.max(1, this.rows(this.opts().length)) * 68;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         modernLabel(var1, this.label, var2, var3, var4, Theme.TEXT);
         String[][] var7 = this.opts();
         int var8 = (var4 - 12) / 3;
         boolean var9 = S.d("lUc+hFEJ", 830498099).equals(this.bunnyEars.getString());
         int[] var10 = Theme.guiStops();

         for (int var11 = 0; var11 < var7.length; var11++) {
            int var12 = var2 + var11 % 3 * (var8 + 6);
            int var13 = var3 + 15 + var11 / 3 * 68;
            boolean var14 = S.d("awlWLD6rqSkCjA==", 1418751336).equals(var7[var11][0]);
            boolean var15 = this.selected(var7[var11][0], var7[var11][1]);
            boolean var16 = inside(var5, var6, var12, var13, var8, 62);
            cardFrame(var12, var13, var8, 62.0F, 5.0F, var15, var16, var10);
            byte var17 = 45;
            Draw.round(var12 + 4, var13 + 3, var8 - 8, var17, 4.0F, 1930038550);
            float var18 = var12 + var8 / 2.0F;
            float var19 = var13 + 3 + var17 / 2.0F;
            float var20 = 208.0F;
            float var21 = 12.0F;
            if (var16) {
               float var22 = Math.max(-1.0F, Math.min(1.0F, (var5 - var18) / (var8 / 2.0F)));
               float var23 = Math.max(-1.0F, Math.min(1.0F, (var6 - var19) / (var17 / 2.0F)));
               var20 = 208.0F + var22 * 8.0F;
               var21 = 12.0F + var23 * 6.0F;
            }

            String var27 = var7[var11][0] + var7[var11][1];
            float[] var28 = this.look.get(var27);
            if (var28 == null) {
               var28 = new float[]{var20, var21};
               this.look.put(var27, var28);
            }

            var28[0] += (var20 - var28[0]) * 0.22F;
            var28[1] += (var21 - var28[1]) * 0.22F;
            float var24 = (var16 ? 0.92F : 0.86F) * var17;
            this.cosmetics.drawPetThumb(var14, var7[var11][1], var9, var18, var19, var24, var28[0], var28[1]);
            String var25 = fit(var1, var7[var11][1], var8 - 6);
            int var26 = var1.a(var25);
            var1.a(var25, var12 + (var8 - var26) / 2, var13 + 62 - 11, var15 ? -1 : Theme.TEXT);
         }
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         String[][] var7 = this.opts();
         int var8 = (var3 - 12) / 3;

         for (int var9 = 0; var9 < var7.length; var9++) {
            int var10 = var9 % 3 * (var8 + 6);
            int var11 = 15 + var9 / 3 * 68;
            if (var4 >= var10 && var4 < var10 + var8 && var5 >= var11 && var5 < var11 + 62) {
               this.petType.set(var7[var9][0]);
               (S.d("fNyuQTRW", 1949986346).equals(var7[var9][0]) ? this.catBreed : this.bunnyBreed).set(var7[var9][1]);
               this.changed();
               return true;
            }
         }

         return false;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = (S.d("1yZOJye3", 2109102021).equals(this.petType.getString()) ? this.catBreed : this.bunnyBreed).getString();
         String var8 = this.petType.getString() + S.d("YX6w8ikg", -1870467633) + var7;
         int var9 = var1.a(var8);
         var1.a(var1.a(this.label, var4 - var9 - 12), var2 + 4, var3 + 3, Theme.TEXT);
         var1.a(var8, var2 + var4 - 4 - var9, var3 + 3, Theme.ACCENT_TEXT);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0 && var6 != 1) {
            return false;
         }

         String[][] var7 = this.opts();
         if (var7.length == 0) {
            return false;
         }

         int var8 = 0;

         for (int var9 = 0; var9 < var7.length; var9++) {
            if (this.selected(var7[var9][0], var7[var9][1])) {
               var8 = var9;
            }
         }

         var8 = (var8 + (var6 == 0 ? 1 : var7.length - 1)) % var7.length;
         this.petType.set(var7[var8][0]);
         (S.d("5rKgaPc8", -1529275616).equals(var7[var8][0]) ? this.catBreed : this.bunnyBreed).set(var7[var8][1]);
         this.changed();
         return true;
      }
   }

   static final class Preview extends Setting {
      private final Setting.Preview.Renderer renderer;
      private final int boxHeight;

      Preview(Setting.Preview.Renderer var1, int var2) {
         super("", "", null);
         this.renderer = var1;
         this.boxHeight = var2;
      }

      @Override
      int height() {
         return this.boxHeight + 8;
      }

      @Override
      int modernHeight() {
         return this.boxHeight + 8;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawBox(var2, var3, var4, var5, var6);
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawBox(var2, var3, var4, var5, var6);
      }

      private void drawBox(int var1, int var2, int var3, int var4, int var5) {
         int var6 = var2 + 4;
         modernField(var1, var6, var3, this.boxHeight, false, false);
         ave var7 = ave.A();
         int var8 = new avr(var7).e();
         FloatBuffer var9 = BufferUtils.createFloatBuffer(16);
         GL11.glGetFloat(2982, var9);
         float var10 = var9.get(0);
         float var11 = var9.get(5);
         float var12 = var10 * var1 + var9.get(12);
         float var13 = var11 * var6 + var9.get(13);
         int var14 = Math.round(var12 * var8);
         int var15 = Math.round(var10 * var3 * var8);
         int var16 = Math.round(var11 * this.boxHeight * var8);
         int var17 = var7.e - Math.round(var13 * var8) - var16;
         boolean var18 = GL11.glIsEnabled(3089);
         GL11.glEnable(3089);
         GL11.glScissor(var14, var17, Math.max(0, var15), Math.max(0, var16));

         try {
            this.renderer.draw(var7, var1, var6, var3, this.boxHeight, var4, var5);
         } catch (Throwable var20) {
         }

         if (!var18) {
            GL11.glDisable(3089);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.w();
      }

      interface Renderer {
         void draw(ave var1, int var2, int var3, int var4, int var5, int var6, int var7);
      }
   }

   static final class Slider extends Setting {
      private final Property prop;
      private final boolean integer;
      private final double min;
      private final double max;
      private final double step;
      private final int decimals;
      private boolean dragging;
      private String unit = "";
      private float boxX = Float.MAX_VALUE;
      private boolean typing;
      private String typed = "";
      private float trackX;
      private float bubble;
      private float trackW = 1.0F;
      private boolean stackedNow;
      private static final int STACK_LINE = 12;
      private static final int STACK_BELOW = 220;

      @Override
      Property property() {
         return this.prop;
      }

      Slider(Property var1, Runnable var2) {
         this(var1.getName(), var1, var2);
      }

      Slider(String var1, Property var2, Runnable var3) {
         super(var1, var2.comment, var3);
         this.prop = var2;
         this.integer = var2.getType() == Property.Type.INTEGER;
         this.min = Double.parseDouble(var2.getMinValue());
         this.max = Double.parseDouble(var2.getMaxValue());
         if (this.integer) {
            this.step = 1.0;
            this.decimals = 0;
         } else {
            int var4 = Math.min(0, (int)Math.floor(Math.log10(this.max - this.min)) - 2);
            this.step = Math.pow(10.0, var4);
            this.decimals = Math.max(0, -var4);
         }
      }

      static boolean supports(Property var0) {
         if (var0.isList()) {
            return false;
         }

         Property.Type var1 = var0.getType();
         if (var1 != Property.Type.INTEGER && var1 != Property.Type.DOUBLE) {
            return false;
         }

         try {
            double var2 = Double.parseDouble(var0.getMinValue());
            double var4 = Double.parseDouble(var0.getMaxValue());
            return var4 > var2 && var4 - var2 < 1000000.0;
         } catch (RuntimeException var6) {
            return false;
         }
      }

      Setting.Slider unit(String var1) {
         this.unit = var1;
         return this;
      }

      private double value() {
         return this.integer ? this.prop.getInt() : this.prop.getDouble();
      }

      private String unitFor() {
         return this.value() == 1.0 && this.unit.startsWith(S.d("lPU=", -1342978241)) && this.unit.endsWith(S.d("AhI=", -253316814))
            ? this.unit.substring(0, this.unit.length() - 1)
            : this.unit;
      }

      @Override
      int height() {
         return 17;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = (
               this.integer ? String.valueOf(this.prop.getInt()) : new BigDecimal(this.value()).setScale(this.decimals, RoundingMode.HALF_UP).toPlainString()
            )
            + this.unitFor();
         int var8 = var1.a(var7);
         var1.a(var1.a(this.label, var4 - var8 - 12), var2 + 4, var3 + 2, Theme.TEXT);
         var1.a(var7, var2 + var4 - 4 - var8, var3 + 2, Theme.ACCENT_TEXT);
         int var9 = var3 + 12;
         avp.a(var2 + 4, var9, var2 + var4 - 4, var9 + 2, Theme.OFF);
         double var10 = (this.value() - this.min) / (this.max - this.min);
         var10 = Math.max(0.0, Math.min(1.0, var10));
         int var12 = var2 + 4 + (int)Math.round((var4 - 8) * var10);
         Theme.fill(var2 + 4, var9, var12, var9 + 2);
         avp.a(var12 - 1, var9 - 1, var12 + 1, var9 + 3, Theme.KNOB);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         this.dragging = true;
         this.mouseDragged(var1, var3, var4);
         return true;
      }

      @Override
      void mouseDragged(int var1, int var2, int var3) {
         if (this.dragging) {
            this.setFraction((double)(var3 - (var1 + 4)) / (var2 - 8));
         }
      }

      @Override
      int modernHeight() {
         return 22;
      }

      private boolean stacked(avn var1, int var2) {
         return var2 < 220 || var1.a(this.label) > var2 - this.minControl() - 10;
      }

      @Override
      int modernHeight(int var1) {
         return this.stacked(Snowy.instance.getGuiConfig().guiFont(), var1) ? 34 : 22;
      }

      @Override
      int labelRoom(int var1) {
         return var1 - 52;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         String var7 = (
               this.integer ? String.valueOf(this.prop.getInt()) : new BigDecimal(this.value()).setScale(this.decimals, RoundingMode.HALF_UP).toPlainString()
            )
            + this.unitFor();
         String var8 = this.typing ? this.typed + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("GAg=", -1577636182) : S.d("PBA=", 1810434217)) : var7;
         boolean var9 = this.stacked(var1, var4);
         this.stackedNow = var9;
         int var10 = var9 ? var2 : this.controlStart(var1, var2, var4);
         int var11 = Math.max(28, Math.max(var1.a(var7), var1.a(this.typed + S.d("52A=", -131161467))) + 10);
         float var12 = var2 + var4 - var11;
         this.boxX = var12 - var2;
         modernLabel(var1, this.label, var2, var3, var9 ? Math.round(var12 - var2) - 6 : var10 - var2 - 6, Theme.TEXT);
         boolean var13 = inside(var5, var6, (int)var12, var3, var11, 22);
         modernField(var12, var3 + 3, var11, 16.0F, this.dragging || this.typing, var13);
         var1.a(var8, var12 + (var11 - var1.a(this.typing ? this.typed + S.d("2WU=", 1511872582) : var7)) / 2.0F, var3 + 7, Theme.TEXT);
         this.trackX = var10 + 4;
         this.trackW = var9 ? Math.max(10.0F, var4 - 10.0F) : Math.max(10.0F, var12 - 10.0F - this.trackX);
         float var14 = var9 ? var3 + 22 + 3.0F : var3 + 11.0F - 2.0F;
         double var15 = Math.max(0.0, Math.min(1.0, (this.value() - this.min) / (this.max - this.min)));
         float var17 = (float)(this.trackW * var15);
         Draw.round(this.trackX, var14, this.trackW, 4.0F, 2.0F, 1610612736);
         Draw.glow(this.trackX, var14, Math.max(4.0F, var17), 4.0F, 2.0F, 3.0F, 1090519039, Theme.guiStops());
         Draw.roundGradient(
            this.trackX, var14, Math.max(4.0F, var17), 4.0F, 2.0F, Theme.guiStops(), 255, this.trackX, var14, this.trackX + this.trackW, var14 + 4.0F
         );
         boolean var18 = var9
            ? inside(var5, var6, (int)this.trackX - 4, var3 + 22 - 2, (int)this.trackW + 8, 14)
            : inside(var5, var6, (int)this.trackX - 4, var3, (int)this.trackW + 8, 22);
         float var19 = this.trackX + var17;
         float var20 = var14 + 2.0F;
         if (var18 || this.dragging) {
            Draw.softCircle(var19, var20, 10.0F, Theme.ACCENT & 16777215 | 1879048192);
         }

         Draw.circle(var19, var20 + 0.7F, 4.8F, 1426063360);
         Draw.circle(var19, var20, 4.6F, Theme.KNOB | 0xFF000000);
         Draw.circle(var19, var20, 2.0F, Theme.ACCENT | 0xFF000000);
         this.bubble = approach(this.bubble, this.dragging ? 1.0F : 0.0F, 0.05F);
         if (this.bubble > 0.01F) {
            int var21 = var1.a(var7) + 10;
            float var22 = var20 - 10.0F - 12.0F * this.bubble;
            int var23 = Math.round(255.0F * this.bubble);
            Draw.round(var19 - var21 / 2.0F, var22, var21, 12.0F, 4.0F, Math.round(230.0F * this.bubble) << 24 | Theme.TOOLTIP_BG & 16777215);
            Draw.roundOutline(var19 - var21 / 2.0F, var22, var21, 12.0F, 4.0F, 1.0F, var23 << 24 | 16777215, Theme.guiStops());
            var1.a(var7, var19 - var1.a(var7) / 2.0F, var22 + 2.0F, Math.max(4, var23) << 24 | 16777215);
         }
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         boolean var7 = !this.stackedNow || var5 - var2 < 22;
         if (var6 == 0 && var7 && var4 - var1 >= this.boxX) {
            this.typing = true;
            this.typed = "";
            return true;
         } else if (var6 == 0 && (this.stackedNow ? !var7 : !(var4 < this.trackX - 6.0F))) {
            this.dragging = true;
            this.dragModern(var1, var3, var4);
            return true;
         } else {
            return false;
         }
      }

      @Override
      void dragModern(int var1, int var2, int var3) {
         if (this.dragging) {
            this.setFraction((var3 - this.trackX) / this.trackW);
         }
      }

      private void setFraction(double var1) {
         var1 = Math.max(0.0, Math.min(1.0, var1));
         double var3 = this.min + (this.max - this.min) * var1;
         double var5 = Math.round(var3 / this.step) * this.step;
         var5 = Math.max(this.min, Math.min(this.max, var5));
         if (this.integer) {
            int var7 = (int)Math.round(var5);
            if (var7 != this.prop.getInt()) {
               this.prop.set(var7);
               this.changed();
            }
         } else {
            double var11 = new BigDecimal(var5).setScale(this.decimals, RoundingMode.HALF_UP).doubleValue();
            if (var11 != this.prop.getDouble()) {
               this.prop.set(var11);
               this.changed();
            }
         }
      }

      @Override
      void mouseReleased() {
         this.dragging = false;
      }

      @Override
      boolean isFocused() {
         return this.typing;
      }

      @Override
      void unfocus() {
         if (this.typing) {
            this.typing = false;
            this.commit();
         }
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (!this.typing) {
            return false;
         }

         if (var2 == 1) {
            this.typing = false;
         } else if (var2 == 28 || var2 == 156) {
            this.typing = false;
            this.commit();
         } else if (var2 == 14) {
            this.typed = !axu.q() && !this.typed.isEmpty() ? this.typed.substring(0, this.typed.length() - 1) : "";
         } else if (this.typed.length() < 12
            && (
               Character.isDigit(var1)
                  || var1 == '.' && !this.integer && !this.typed.contains(S.d("QTg=", 1474500149))
                  || var1 == '-' && this.typed.isEmpty() && this.min < 0.0
            )) {
            this.typed = this.typed + var1;
         }

         return true;
      }

      private void commit() {
         double var1;
         try {
            var1 = Double.parseDouble(this.typed);
         } catch (NumberFormatException var5) {
            return;
         }

         var1 = Math.max(this.min, Math.min(this.max, var1));
         if (this.integer) {
            int var3 = (int)Math.round(var1);
            if (var3 != this.prop.getInt()) {
               this.prop.set(var3);
               this.changed();
            }
         } else {
            double var7 = new BigDecimal(var1).setScale(this.decimals, RoundingMode.HALF_UP).doubleValue();
            if (var7 != this.prop.getDouble()) {
               this.prop.set(var7);
               this.changed();
            }
         }
      }
   }

   static final class Text extends Setting {
      private final Property prop;
      private final boolean secret;
      private boolean focused;
      private String buffer = "";

      @Override
      Property property() {
         return this.prop;
      }

      @Override
      boolean modified() {
         return !this.secret && super.modified();
      }

      Text(Property var1, boolean var2, Runnable var3) {
         super(var1.getName(), var1.comment, var3);
         this.prop = var1;
         this.secret = var2;
      }

      static boolean supports(Property var0) {
         return !var0.isList() && var0.getType() == Property.Type.STRING;
      }

      @Override
      int height() {
         return 26;
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.controlStart(var1, var2, var4);
         int var8 = var2 + var4 - var7;
         modernLabel(var1, this.label, var2, var3, var7 - var2 - 6, Theme.TEXT);
         modernField(var7, var3 + 3, var8, 16.0F, this.focused, inside(var5, var6, var7, var3 + 3, var8, 16));
         int var10 = Theme.TEXT;
         String var12;
         if (this.focused) {
            var12 = this.buffer;

            while (var1.a(var12) > var8 - 14 && var12.length() > 0) {
               var12 = var12.substring(1);
            }

            var12 = var12 + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("tWM=", -1286515891) : "");
         } else {
            String var11 = this.prop.getString();
            if (var11.isEmpty()) {
               var12 = S.d("GY1BejonDCidYkmBUXs=", -1014416763);
               var10 = Theme.TEXT_DIM;
            } else if (this.secret) {
               var12 = S.d("mkb0UZbI4pw=", -1008794237) + (var11.length() > 4 ? var11.substring(var11.length() - 4) : "");
            } else {
               var12 = fit(var1, var11, var8 - 12);
            }
         }

         var1.a(var12, var7 + 6, var3 + 7, var10);
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.mouseClicked(var1, var2, var3, var4, var5, var6);
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         var1.a(var1.a(this.label, var4 - 8), var2 + 4, var3 + 2, Theme.TEXT);
         int var7 = var2 + 4;
         int var8 = var3 + 12;
         int var9 = var4 - 8;
         avp.a(var7, var8, var7 + var9, var8 + 12, this.focused ? Theme.ACCENT : Theme.OFF);
         avp.a(var7 + 1, var8 + 1, var7 + var9 - 1, var8 + 11, Theme.FIELD);
         int var11 = Theme.TEXT;
         String var13;
         if (this.focused) {
            boolean var12 = System.currentTimeMillis() / 500L % 2L == 0L;
            var13 = this.buffer;

            while (var1.a(var13) > var9 - 8 && var13.length() > 0) {
               var13 = var13.substring(1);
            }

            var13 = var13 + (var12 ? S.d("9tM=", -876841841) : "");
         } else {
            String var14 = this.prop.getString();
            if (var14.isEmpty()) {
               var13 = S.d("I5egtVPq/gLcuzbL1uE=", -1160428208);
               var11 = Theme.TEXT_DIM;
            } else if (this.secret) {
               var13 = S.d("scDuIHjgDXk=", -382226286) + (var14.length() > 4 ? var14.substring(var14.length() - 4) : "");
            } else {
               var13 = var1.a(var14, var9 - 6);
            }
         }

         var1.a(var13, var7 + 3, var8 + 2, var11);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 == 0 && !this.focused) {
            this.focused = true;
            this.buffer = this.prop.getString();
         }

         return true;
      }

      @Override
      boolean isFocused() {
         return this.focused;
      }

      @Override
      void unfocus() {
         if (this.focused) {
            this.focused = false;
            String var1 = this.buffer.trim();
            if (!var1.equals(this.prop.getString())) {
               this.prop.set(var1);
               this.changed();
            }
         }
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (!this.focused) {
            return false;
         }

         if (var2 == 1) {
            this.focused = false;
         } else if (var2 == 28 || var2 == 156) {
            this.unfocus();
         } else if (var2 == 14) {
            if (axu.q()) {
               this.buffer = "";
            } else if (this.buffer.length() > 0) {
               this.buffer = this.buffer.substring(0, this.buffer.length() - 1);
            }
         } else if (axu.e(var2)) {
            this.buffer = append(this.buffer, f.a(axu.o()));
         } else if (f.a(var1)) {
            this.buffer = append(this.buffer, String.valueOf(var1));
         }

         return true;
      }

      private static String append(String var0, String var1) {
         String var2 = var0 + var1;
         return var2.length() > 256 ? var2.substring(0, 256) : var2;
      }
   }

   static final class TextList extends Setting {
      private static final int ENTRY = 14;
      private static final int BUTTON = 12;
      private final Property prop;
      private final List<String> items = new ArrayList<>();
      private int editing = -1;
      private String buffer = "";
      private boolean unique;

      @Override
      int labelRoom(int var1) {
         return var1 - 12 - 8;
      }

      @Override
      Property property() {
         return this.prop;
      }

      TextList(Property var1, Runnable var2) {
         super(
            var1.getName(),
            var1.comment
               + S.d("apfdDolWTqe281iUQCmwehbpq2jFJ4o8rL5DS13sq1aIZl6VXvAsUCtBqgaWwe6fgTz27TiCbIvkDzft9WfR8Ldblkq5Kzjcj361oKgE/WV82QCEqK4=", 308332712),
            var2
         );
         this.prop = var1;

         for (String var6 : var1.getStringList()) {
            this.items.add(var6);
         }
      }

      Setting.TextList noun(String var1) {
         this.description = this.prop.comment
            + S.d("eunhfxiVZh/kW0IP/PHoVt5xn4ULAzyEhPqTFgQf/N0Ip/Ye", -1035106887)
            + var1
            + S.d("OjPmv4XVGoKAy/jilyOoD7ggo3nbGBpniW855Tc4EMKRwrC6", 1851020463);
         return this;
      }

      Setting.TextList unique() {
         this.unique = true;
         return this;
      }

      private boolean duplicate(String var1, int var2) {
         for (int var3 = 0; var3 < this.items.size(); var3++) {
            if (var3 != var2 && this.items.get(var3).equalsIgnoreCase(var1)) {
               return true;
            }
         }

         return false;
      }

      @Override
      int height() {
         this.sync();
         return 14 + this.items.size() * 14 + 2;
      }

      private void sync() {
         if (this.editing < 0) {
            String[] var1 = this.prop.getStringList();
            boolean var2 = var1.length == this.items.size();

            for (int var3 = 0; var2 && var3 < var1.length; var3++) {
               var2 = var1[var3].equals(this.items.get(var3));
            }

            if (!var2) {
               this.items.clear();
               Collections.addAll(this.items, var1);
            }
         }
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         this.sync();
         var1.a(var1.a(this.label, var4 - 12 - 8), var2 + 4, var3 + 3, Theme.TEXT);
         boolean var7 = inside(var5, var6, var2 + var4 - 12 - 4, var3, 16, 14);
         var1.a(S.d("dSI=", -1180986153), var2 + var4 - 4 - var1.a(S.d("0xc=", 176694478)), var3 + 3, var7 ? Theme.TEXT : Theme.ACCENT_TEXT);

         for (int var8 = 0; var8 < this.items.size(); var8++) {
            int var9 = var3 + 14 + var8 * 14;
            int var10 = var2 + 4;
            int var11 = var4 - 8 - 12;
            boolean var12 = var8 == this.editing;
            avp.a(var10, var9, var10 + var11, var9 + 12, var12 ? Theme.ACCENT : Theme.OFF);
            avp.a(var10 + 1, var9 + 1, var10 + var11 - 1, var9 + 11, Theme.FIELD);
            int var14 = Theme.TEXT;
            String var16;
            if (!var12) {
               if (this.items.get(var8).isEmpty()) {
                  var16 = S.d("Yji8DbVRA47HlA==", 1378141036);
                  var14 = Theme.TEXT_DIM;
               } else {
                  var16 = var1.a(this.items.get(var8), var11 - 6);
               }
            } else {
               boolean var15 = System.currentTimeMillis() / 500L % 2L == 0L;
               var16 = this.buffer;

               while (var1.a(var16) > var11 - 8 && var16.length() > 0) {
                  var16 = var16.substring(1);
               }

               var16 = var16 + (var15 ? S.d("L8I=", 1542418591) : "");
            }

            var1.a(var16, var10 + 3, var9 + 2, var14);
            boolean var17 = inside(var5, var6, var2 + var4 - 12 - 2, var9, 14, 12);
            var1.a(S.d("9GM=", -717841919), var2 + var4 - 4 - var1.a(S.d("Xq4=", -831850605)), var9 + 2, var17 ? -10166 : Theme.TEXT_DIM);
         }
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         if (var5 < var2 + 14) {
            if (var4 >= var1 + var3 - 12 - 4) {
               this.items.add("");
               this.editing = this.items.size() - 1;
               this.buffer = "";
            }

            return true;
         } else {
            int var7 = (var5 - var2 - 14) / 14;
            if (var7 >= 0 && var7 < this.items.size()) {
               if (var4 >= var1 + var3 - 12 - 2) {
                  this.items.remove(var7);
                  this.editing = -1;
                  this.store();
               } else {
                  this.editing = var7;
                  this.buffer = this.items.get(var7);
               }

               return true;
            } else {
               return true;
            }
         }
      }

      @Override
      boolean isFocused() {
         return this.editing >= 0;
      }

      @Override
      void unfocus() {
         if (this.editing >= 0) {
            String var1 = this.buffer.trim();
            if (!var1.isEmpty() && (!this.unique || !this.duplicate(var1, this.editing))) {
               this.items.set(this.editing, var1);
            } else {
               this.items.remove(this.editing);
            }

            this.editing = -1;
            this.store();
         }
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (this.editing < 0) {
            return false;
         }

         if (var2 == 1) {
            if (this.items.get(this.editing).isEmpty()) {
               this.items.remove(this.editing);
               this.store();
            }

            this.editing = -1;
         } else if (var2 == 28 || var2 == 156) {
            this.unfocus();
         } else if (var2 == 14) {
            if (axu.q()) {
               this.buffer = "";
            } else if (this.buffer.length() > 0) {
               this.buffer = this.buffer.substring(0, this.buffer.length() - 1);
            }
         } else if (axu.e(var2)) {
            this.buffer = limit(this.buffer + f.a(axu.o()));
         } else if (f.a(var1)) {
            this.buffer = limit(this.buffer + var1);
         }

         return true;
      }

      private static String limit(String var0) {
         return var0.length() > 100 ? var0.substring(0, 100) : var0;
      }

      private void store() {
         this.prop.set(this.items.toArray(new String[0]));
         this.changed();
      }
   }

   static final class Toggle extends Setting {
      private final Setting.BoolGetter getter;
      private final Setting.BoolSetter setter;
      private Property prop;
      private float knob = -1.0F;

      @Override
      Property property() {
         return this.prop;
      }

      Toggle(String var1, String var2, Setting.BoolGetter var3, Setting.BoolSetter var4, Runnable var5) {
         super(var1, var2, var5);
         this.getter = var3;
         this.setter = var4;
      }

      static Setting.Toggle of(Property var0, Runnable var1) {
         return of(var0.getName(), var0, var1);
      }

      static Setting.Toggle of(String var0, final Property var1, Runnable var2) {
         Setting.Toggle var3 = new Setting.Toggle(var0, var1.comment, new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var1.getBoolean();
            }
         }, new Setting.BoolSetter() {
            @Override
            public void set(boolean var1x) {
               var1.set(var1x);
            }
         }, var2);
         var3.prop = var1;
         return var3;
      }

      @Override
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
         boolean var7 = this.getter.get();
         var1.a(var1.a(this.label, var4 - 26), var2 + 4, var3 + 3, var7 ? Theme.TEXT : Theme.TEXT_DIM);
         int var8 = var2 + var4 - 20;
         int var9 = var3 + 3;
         if (var7) {
            Theme.fill(var8, var9, var8 + 16, var9 + 8);
         } else {
            avp.a(var8, var9, var8 + 16, var9 + 8, Theme.OFF);
         }

         int var10 = var7 ? var8 + 9 : var8 + 1;
         avp.a(var10, var9 + 1, var10 + 6, var9 + 7, Theme.KNOB);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         this.setter.set(!this.getter.get());
         this.changed();
         return true;
      }

      boolean on() {
         return this.getter.get();
      }

      void drawSwitch(float var1, float var2) {
         this.knob = Setting.ModernSwitch.draw(var1, var2, this.getter.get(), this.knob);
      }

      @Override
      int modernHeight() {
         return 22;
      }

      @Override
      int labelRoom(int var1) {
         return var1 - 26 - 10;
      }

      @Override
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         boolean var7 = this.getter.get();
         modernLabel(var1, this.label, var2, var3, var4 - 26 - 10, var7 ? Theme.TEXT : Theme.TEXT_DIM);
         this.knob = Setting.ModernSwitch.draw(var2 + var4 - 26.0F, var3 + 4.0F, var7, this.knob);
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.mouseClicked(var1, var2, var3, var4, var5, var6);
      }
   }
}
