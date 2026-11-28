package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ModuleHud;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class Recovered_3m extends Mod {
   private static Recovered_3m instance;
   private final Property blindness;
   private final Property nausea;
   private final Property notify;
   private PotionEffect hidden;
   private EntityPlayerSP hiddenFrom;
   private boolean hadBlindness;
   private boolean hadNausea;

   public Recovered_3m(Configuration var1) {
      super(
         var1,
         S.d("7VizLF5CtOdxiGUkxo3QVwIoCLUkGQ==", 1399986704),
         S.d("qZN6opd54PoReJhe", 586161130),
         S.d("IWx9BiR0ButR4ub96cZXOLAX6MPWwOUgit4fn25z84/9XBHqxGukIccrpRjovGgagfeAF1Mp", 1832031579)
      );
      instance = this;
      this.blindness = this.bool(
         S.d("nrrtRRHloVoJM0jO/ms=", -286507672),
         S.d("aPZjXZlIQB0MpYcELR8umkqH", 46089586),
         true,
         S.d("lBAYZDuzZ8EH3elyen1kMbZullOXgKxzI6mfCWzAq52+mA==", 1744932770)
      );
      this.nausea = this.bool(
         S.d("jZO0v1QvEpYpVqGO86s=", 785077232),
         S.d("kYZx/r52CGIWunA3", -1328694122),
         true,
         S.d("wy1IZ2hGOuJPgqO7ZovIE/F7DGZ9kU/JMh5Ieyn81x9C4g==", -1138706329)
      );
      this.notify = this.bool(
         S.d("fe6EezxUuDThiL/ZAfU=", 2135855445),
         S.d("fBgfYq7MuB9hGeW/", -50776286),
         true,
         S.d("g8PJy0kRiedjJWFaXQPL8o7QwtbBkFOhnIGMr6qTgujmkfmbn9U49PTkV0lY0P/JkDhpnQ==", 1817871784)
      );
   }

   public static Collection<PotionEffect> withHidden(Collection<PotionEffect> var0) {
      Recovered_3m var1 = instance;
      if (var1 != null && var1.hidden != null) {
         ArrayList var2 = new ArrayList(var0);
         var2.add(var1.hidden);
         return var2;
      } else {
         return var0;
      }
   }

   public static PotionEffect effect(EntityPlayerSP var0, Potion var1) {
      Recovered_3m var2 = instance;
      return var2 != null && var2.hidden != null && var1 == Potion.field_76440_q ? var2.hidden : var0.func_70660_b(var1);
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.END) {
         this.putBack(var3);
      } else if (this.on() && var3 != null) {
         if (this.nausea.getBoolean()) {
            var3.field_71086_bY = 0.0F;
            var3.field_71080_cy = 0.0F;
         }

         if (this.blindness.getBoolean() && this.hidden == null) {
            Map var4 = GameAccess.potions(var3);
            if (var4 != null) {
               this.hidden = (PotionEffect)var4.remove(Potion.field_76440_q.field_76415_H);
               this.hiddenFrom = var3;
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.START && var3 != null) {
         this.putBack(var3);
         if (this.on()) {
            boolean var4 = var3.func_70644_a(Potion.field_76440_q);
            boolean var5 = var3.func_70644_a(Potion.field_76431_k);
            if (this.notify.getBoolean()) {
               if (var4 && !this.hadBlindness && this.blindness.getBoolean()) {
                  card(S.d("DL6m3hQMQbU7rW+NsQJlV7Rl", 189673561), var3.func_70660_b(Potion.field_76440_q));
               }

               if (var5 && !this.hadNausea && this.nausea.getBoolean()) {
                  card(S.d("Vc+7Aot+OmuOmjl0", -787956427), var3.func_70660_b(Potion.field_76431_k));
               }
            }

            this.hadBlindness = var4;
            this.hadNausea = var5;
         }
      }
   }

   private static void card(String var0, PotionEffect var1) {
      int var2 = var1 == null ? 0 : var1.func_76459_b() / 20;
      ModuleHud var3 = Snowy.instance.getModuleHud();
      if (var3 != null) {
         var3.pushCard(var0, S.d("62h69nNzdjP58HgGZCzDCtJNdGiLpQ==", -68637950) + var2 + S.d("628=", 1274090042), false);
      }
   }

   private void putBack(EntityPlayerSP var1) {
      if (this.hidden != null) {
         if (var1 != null && var1 == this.hiddenFrom) {
            Map var2 = GameAccess.potions(var1);
            if (var2 != null && !var2.containsKey(Potion.field_76440_q.field_76415_H)) {
               var2.put(Potion.field_76440_q.field_76415_H, this.hidden);
            }
         }

         this.hidden = null;
      }
   }

   @Override
   protected void onDisable() {
      this.putBack(Minecraft.func_71410_x().field_71439_g);
   }
}
