package com.snowy.gui;

import com.snowy.util.Icons;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;

public interface HudElement extends HudMovable {
   int LINE = 10;
   int PAD = 2;

   List<String> hudLines(boolean var1);

   @Override
   default int[] previewSize(FontRenderer var1) {
      int[] var2 = box(var1, 0, 0, this, this.hudLines(true));
      return new int[]{var2[2], var2[3]};
   }

   @Override
   default void drawPreview(FontRenderer var1, int var2, int var3) {
      List var4 = this.hudLines(true);
      int[] var5 = box(var1, 0, 0, this, var4);
      draw(var1, var4, new int[]{var2, var3, var5[2], var5[3]});
   }

   static int[] box(FontRenderer var0, ScaledResolution var1, HudElement var2, List<String> var3) {
      return box(var0, var1.getScaledWidth(), var1.getScaledHeight(), var2, var3);
   }

   static int[] box(FontRenderer var0, int var1, int var2, HudElement var3, List<String> var4) {
      int var5 = 0;

      for (String var7 : var4) {
         var5 = Math.max(var5, Icons.width(var0, var7));
      }

      int var9 = var5 + 4;
      int var10 = var4.size() * 10 + 2;
      int[] var8 = place(var3, var1, var2, var9, var10);
      return new int[]{var8[0], var8[1], var9, var10};
   }

   static int[] place(HudMovable var0, int var1, int var2, int var3, int var4) {
      int var5 = (int)Math.round(clamp(var0.hudX()) * Math.max(0, var1 - var3));
      int var6 = (int)Math.round(clamp(var0.hudY()) * Math.max(0, var2 - var4));
      return new int[]{var5, var6};
   }

   static void draw(FontRenderer var0, List<String> var1, int[] var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         Icons.draw(var0, (String)var1.get(var3), var2[0] + 2, var2[1] + 2 + var3 * 10, -1);
      }
   }

   static double clamp(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }
}
