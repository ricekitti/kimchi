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

public final class Recovered_15 {
   public static final String CAT = S.d("ql22YVvhqkfuuWQsR3TPfZrQAUq81RjJV+4=", -452853313);
   private static final int MODE_THROW = 4;
   private static final int BUTTON_WHOLE_STACK = 1;
   private static final Item[] RESOURCES = new Item[]{Items.field_151042_j, Items.field_151043_k, Items.field_151045_i, Items.field_151166_bC};
   private static volatile boolean blockingMovement;
   private Recovered_15.Phase phase = Recovered_15.Phase.IDLE;
   private int ticks;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;

   public Recovered_15(Configuration var1) {
      this.enabled = var1.get(
         S.d("0Q6rUVKP80iERT5vUPALYbGz2CjeYYz3fTc=", 107394041),
         S.d("YnptfoGA3ONuPXyG3Iw=", -703018974),
         true,
         S.d("8kl9LJUAuGuxXnFfu+ha5kZSdcphg4x6PB3UxG/OLg+wMVQjwcdugYyskzNuuqiU7l0qRmuzc8P+NpVnm2+ArVgQ06FN2wF8XpoeOG9YbrWYSKhT", 69208281)
      );
      this.bedAlive = var1.get(
         S.d("Hvms4sxPsRkzS913Dt8FTsra2BC3XgeF0KQ=", 1100263649),
         S.d("mfvjJMBjJC8tWbM+Db8xTpIH", -1730718366),
         true,
         S.d("OiKdumNUhkEK+BP+qKhBsrbOpnLFfxKvRy8RRTcs6CE1gFbvY6kWwTBPabJfpS6ySkHvxv59i3laYg==", 1241769202)
      );
      this.aboveVoid = var1.get(
         S.d("D7rdgxKlS08ulxpLbASNntvM+tyqK6USIrk=", -1561564599),
         S.d("G/wxLOumCCNtwO8wmvbINwcyFtI=", -1639966815),
         true,
         S.d("Ovi3Db6Srab+lhW1ibTFFdoVXd8QULZN8/B9ThlF7yP6szXM7rC0MJ0NmlqHdZ9iVSfP7A==", -967058910)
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
      Minecraft var1 = Minecraft.func_71410_x();
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.enabled.getBoolean() && var2 != null && var1.field_71442_b != null && this.phase == Recovered_15.Phase.IDLE) {
         if (Conditions.check(S.d("3J3SDmnJukYkUKA+TiGK4jV15BZyOYByzECvwA==", -394072215), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            blockingMovement = true;
            this.phase = Recovered_15.Phase.SETTLING;
            this.ticks = 0;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_15.Phase.IDLE) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null && var2.field_71442_b != null) {
            this.ticks++;
            if (this.phase == Recovered_15.Phase.SETTLING) {
               if (this.ticks >= 2) {
                  throwResources(var2, var2.field_71439_g);
                  this.phase = Recovered_15.Phase.RELEASING;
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
      this.phase = Recovered_15.Phase.IDLE;
   }

   private static void throwResources(Minecraft var0, EntityPlayerSP var1) {
      int var2 = var1.field_71069_bz.field_75152_c;

      for (int var3 = 0; var3 < var1.field_71071_by.field_70462_a.length; var3++) {
         ItemStack var4 = var1.field_71071_by.field_70462_a[var3];
         if (var4 != null && isResource(var4.func_77973_b())) {
            int var5 = var3 < 9 ? var3 + 36 : var3;
            var0.field_71442_b.func_78753_a(var2, var5, 1, 4, var1);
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
