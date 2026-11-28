package com.snowy.gui;

import net.minecraft.unmapped.C_23014920;

public interface HudMovable {
   double hudX();

   double hudY();

   void setHud(double var1, double var3);

   int[] previewSize(C_23014920 var1);

   void drawPreview(C_23014920 var1, int var2, int var3);

   default boolean scalable() {
      return false;
   }

   default float hudScale() {
      return 1.0F;
   }

   default void setHudScale(float var1) {
   }

   default void resetHud() {
      this.setHud(0.5, 0.0);
      this.setHudScale(1.0F);
   }

   default int[] placeBox(int var1, int var2, int var3, int var4) {
      return HudElement.place(this, var1, var2, var3, var4);
   }

   default void moveBox(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.setHud(HudElement.clamp((double)var1 / Math.max(1, var5 - var3)), HudElement.clamp((double)var2 / Math.max(1, var6 - var4)));
   }
}
