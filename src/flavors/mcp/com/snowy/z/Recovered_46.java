package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class Recovered_46 {
   public static final String CAT = S.d("8tHJ9up5N3YsxjWLNQ1Ztkm/wSFDgDrm8z4=", 1683408719);
   private static final int MODE_THROW = 4;
   private static final int BUTTON_WHOLE_STACK = 1;
   private static final Item[] RESOURCES = new Item[]{Items.iron_ingot, Items.gold_ingot, Items.diamond, Items.emerald};
   private static volatile boolean blockingMovement;
   private Recovered_46.Phase phase = Recovered_46.Phase.IDLE;
   private int ticks;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;

   public Recovered_46(Configuration var1) {
      this.enabled = var1.get(
         S.d("Rve2V1S0tnW8spoKDrH30gAC3pSxFnRtM8A=", 1004568445),
         S.d("npmJTwwxja8Rvd/8X0g=", -1633697773),
         true,
         S.d("qrSSbdEIvF9lMcP4vc5iaqwpxRdVxIBm/VWqT2BbVqMgtldOWrE9G0i/Zy1wAoBxYcZ5RFHxVKMZFgdmY38QZYSrtFJSMRzfe7QwlXHHDjfQwqFI", 533585564)
      );
      this.bedAlive = var1.get(
         S.d("EZOQ/cZ6e27Pcex/nNT5NZ8WfIGLurrlaSg=", -1558867838),
         S.d("aZ9t27ZfHWwu5srsNes2eSd0", 1457558096),
         true,
         S.d("lG5g9CtD8wtrKvWxq/KH+kMemlx6U0UMfXwAxA42+NQNG+BsWw8NVNFUc8GeT9DmXluXhxL1GTY/rw==", 649444976)
      );
      this.aboveVoid = var1.get(
         S.d("00S9FQYp4zEiVVjYOe2blT8g6mtslLxxGqg=", 1209777667),
         S.d("w8y2050gxOesRTZsttESnrY9cVU=", 948696642),
         true,
         S.d("12KX8w/Dnbb7mmg3+xPFnSs/ZCWZAHrvcpXznYU9lLLg5FNQ0hZtf/GOmsilLNXeA+db2g==", 1228603691)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property bedAliveProp() {
      return this.bedAlive;
   }

   public Property aboveVoidProp() {
      return this.aboveVoid;
   }

   public static boolean isBlockingMovement() {
      return blockingMovement;
   }

   public void trigger() {
      Minecraft var1 = Minecraft.getMinecraft();
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.enabled.getBoolean() && var2 != null && var1.playerController != null && this.phase == Recovered_46.Phase.IDLE) {
         if (Conditions.check(S.d("GBm0U7BZ9o+P64L9/a8FQ5aZLZFv9IQHvztnfA==", -813231862), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            blockingMovement = true;
            this.phase = Recovered_46.Phase.SETTLING;
            this.ticks = 0;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_46.Phase.IDLE) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null && var2.playerController != null) {
            this.ticks++;
            if (this.phase == Recovered_46.Phase.SETTLING) {
               if (this.ticks >= 2) {
                  throwResources(var2, var2.thePlayer);
                  this.phase = Recovered_46.Phase.RELEASING;
                  this.ticks = 0;
               }
            } else if (this.ticks >= 1) {
               this.finish();
            }
         } else {
            this.finish();
         }
      }
   }

   private void finish() {
      blockingMovement = false;
      this.phase = Recovered_46.Phase.IDLE;
   }

   private static void throwResources(Minecraft var0, EntityPlayerSP var1) {
      int var2 = var1.inventoryContainer.windowId;

      for (int var3 = 0; var3 < var1.inventory.mainInventory.length; var3++) {
         ItemStack var4 = var1.inventory.mainInventory[var3];
         if (var4 != null && isResource(var4.getItem())) {
            int var5 = var3 < 9 ? var3 + 36 : var3;
            var0.playerController.windowClick(var2, var5, 1, 4, var1);
         }
      }
   }

   private static boolean isResource(Item var0) {
      for (Item var4 : RESOURCES) {
         if (var0 == var4) {
            return true;
         }
      }

      return false;
   }

   private enum Phase {
      IDLE,
      SETTLING,
      RELEASING;
   }
}
