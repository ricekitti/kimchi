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

public final class Recovered_1i extends Mod {
   private static Recovered_1i instance;
   private final Property blindness;
   private final Property nausea;
   private final Property notify;
   private PotionEffect hidden;
   private EntityPlayerSP hiddenFrom;
   private boolean hadBlindness;
   private boolean hadNausea;

   public Recovered_1i(Configuration var1) {
      super(
         var1,
         S.d("A3lozH/YdTRvWulKAqZUhFaw7r7jAg==", 1527505710),
         S.d("aqGKPf/WnmcpL5od", 825114060),
         S.d("+vtvh6kTO/cGuAlNRHemxp+MbMHwjTl4wrFWMMWr0F/d3qIehr7B4iIONketnObD4jxzz5jT", 1638850148)
      );
      instance = this;
      this.blindness = this.bool(
         S.d("/l23ctsEOUf8Ya1OTXQ=", -463370935),
         S.d("bpvgqopfXHF/r6ObAswXTT24", -1700020217),
         true,
         S.d("EdkbTQE55pJWqn+coYn3HBjIhkeyajRig0MyvlaayZx4ag==", 1609612045)
      );
      this.nausea = this.bool(
         S.d("inOLYcdJRPQDwp/XfiI=", -585064185),
         S.d("MpGEkR4460iJlFeA", 1557557642),
         true,
         S.d("YgFlK8hqA3iFTRlwhSoAWrZ5/xVh2/8QBwgvkUreC+/BhQ==", -1722741360)
      );
      this.notify = this.bool(
         S.d("xyFZ6c34iGeASYzKl3U=", -2093722601),
         S.d("REDZy0qvbg3XvMlb", 872848217),
         true,
         S.d("2ZUjtzONl+KEak4x+c05Phr+em1BKqBCJVmiLajbe/H8Yb/FuEomtTBIF6pUfUbAEyGCqQ==", 1398393422)
      );
   }

   public static Collection<PotionEffect> withHidden(Collection<PotionEffect> var0) {
      Recovered_1i var1 = instance;
      if (var1 != null && var1.hidden != null) {
         ArrayList var2 = new ArrayList(var0);
         var2.add(var1.hidden);
         return var2;
      } else {
         return var0;
      }
   }

   public static PotionEffect effect(EntityPlayerSP var0, Potion var1) {
      Recovered_1i var2 = instance;
      return var2 != null && var2.hidden != null && var1 == Potion.blindness ? var2.hidden : var0.getActivePotionEffect(var1);
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.END) {
         this.putBack(var3);
      } else if (this.on() && var3 != null) {
         if (this.nausea.getBoolean()) {
            var3.timeInPortal = 0.0F;
            var3.prevTimeInPortal = 0.0F;
         }

         if (this.blindness.getBoolean() && this.hidden == null) {
            Map var4 = GameAccess.potions(var3);
            if (var4 != null) {
               this.hidden = (PotionEffect)var4.remove(Potion.blindness.id);
               this.hiddenFrom = var3;
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.START && var3 != null) {
         this.putBack(var3);
         if (this.on()) {
            boolean var4 = var3.isPotionActive(Potion.blindness);
            boolean var5 = var3.isPotionActive(Potion.confusion);
            if (this.notify.getBoolean()) {
               if (var4 && !this.hadBlindness && this.blindness.getBoolean()) {
                  card(S.d("tRQS8IM0U/bb/k9TSyZaJ1IV", 1927927349), var3.getActivePotionEffect(Potion.blindness));
               }

               if (var5 && !this.hadNausea && this.nausea.getBoolean()) {
                  card(S.d("lnqsW5UZXmujHbJh", 1351255981), var3.getActivePotionEffect(Potion.confusion));
               }
            }

            this.hadBlindness = var4;
            this.hadNausea = var5;
         }
      }
   }

   private static void card(String var0, PotionEffect var1) {
      int var2 = var1 == null ? 0 : var1.getDuration() / 20;
      ModuleHud var3 = Snowy.instance.getModuleHud();
      if (var3 != null) {
         var3.pushCard(var0, S.d("l0CrV0LlNFMAL7UyG5Z14mwRi+PGYg==", -76233729) + var2 + S.d("+HI=", -1063799427), false);
      }
   }

   private void putBack(EntityPlayerSP var1) {
      if (this.hidden != null) {
         if (var1 != null && var1 == this.hiddenFrom) {
            Map var2 = GameAccess.potions(var1);
            if (var2 != null && !var2.containsKey(Potion.blindness.id)) {
               var2.put(Potion.blindness.id, this.hidden);
            }
         }

         this.hidden = null;
      }
   }

   @Override
   protected void onDisable() {
      this.putBack(Minecraft.getMinecraft().thePlayer);
   }
}
