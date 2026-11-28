package com.snowy.gui;

import java.util.List;
import net.minecraft.client.gui.FontRenderer;

public final class ListCard {
   private static final int PAD = 5;
   private static final int GAP = 2;

   private ListCard() {
   }

   public static int[] size(FontRenderer var0, String var1, List<String> var2) {
      boolean var3 = var1 != null && !var1.isEmpty();
      int var4 = var3 ? var0.getStringWidth(var1) : 0;

      for (String var6 : var2) {
         var4 = Math.max(var4, var0.getStringWidth(var6));
      }

      int var7 = var2.size() * (var0.FONT_HEIGHT + 2);
      if (var3) {
         var7 += var0.FONT_HEIGHT + 2 + 1;
      }

      return new int[]{var4 + 10, var7 + 10 - 2};
   }

   public static void draw(FontRenderer var0, int var1, int var2, String var3, List<String> var4, boolean var5) {
      int[] var6 = size(var0, var3, var4);
      if (var5) {
         HudStyle.card(var1, var2, var6[0], var6[1], 5.0F, 0.9F, false);
      }

      int var10 = var2 + 5;
      if (var3 != null && !var3.isEmpty()) {
         var0.drawStringWithShadow(var3, var1 + 5, var10, HudStyle.text());
         var10 += var0.FONT_HEIGHT + 2;
         Draw.round(var1 + 5, var10 - 1, var6[0] - 10, 1.0F, 0.5F, 822083583);
         var10++;
      }

      for (String var9 : var4) {
         var0.drawStringWithShadow(var9, var1 + 5, var10, HudStyle.text());
         var10 += var0.FONT_HEIGHT + 2;
      }
   }
}
