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
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_3m extends Mod {
   private static Recovered_3m instance;
   private final Property blindness;
   private final Property nausea;
   private final Property notify;
   private C_30281404 hidden;
   private C_57778754 hiddenFrom;
   private boolean hadBlindness;
   private boolean hadNausea;

   public Recovered_3m(Configuration var1) {
      super(
         var1,
         S.d("dzPIyUqBwLjrdq9eCU51F3WYNMvrIw==", 1994890237),
         S.d("x42S1U501LFkOoxQ", -1634652316),
         S.d("e7jLOXJ2yTobouNEtF1gk/M6LW6iwJptj/A2Kjq7Saf2O7DYMeyHpGawP35INsfRJyxjv/S8", -1556301095)
      );
      instance = this;
      this.blindness = this.bool(
         S.d("+0FxMNDjEflVmOLD38c=", -1294263307),
         S.d("xuWA4iCz11ljYeUcysHghig6", -667349),
         true,
         S.d("WtRH8SmdVPCaMye108oQWlEaHU1E6vdJV3/45XaMvOtQFA==", 1813354050)
      );
      this.nausea = this.bool(
         S.d("YQHSSSK362e4R7WmMhw=", 1085904333), S.d("SDRqmizor1ucYXZy", 46597106), true, S.d("8iRyYTrW5/cW+Nb6FfYEFNF+HObBIMkx9EcWbr5hHM5ACw==", -227855390)
      );
      this.notify = this.bool(
         S.d("NSmNuLn6go8TlHxYeCs=", -871660088),
         S.d("c6XDHQzcXrgnrUJm", 1999892562),
         true,
         S.d("VXVZ7hewdVshNV8VtvHLOcYg+0k04CPbJg7gm6k7g3oPCGMHW2COzRhPOTHd17luvRV4zw==", 1219601767)
      );
   }

   public static Collection<C_30281404> withHidden(Collection<C_30281404> var0) {
      Recovered_3m var1 = instance;
      if (var1 != null && var1.hidden != null) {
         ArrayList var2 = new ArrayList(var0);
         var2.add(var1.hidden);
         return var2;
      } else {
         return var0;
      }
   }

   public static C_30281404 effect(C_57778754 var0, C_26934808 var1) {
      Recovered_3m var2 = instance;
      return var2 != null && var2.hidden != null && var1 == C_26934808.f_80991810 ? var2.hidden : var0.m_71815087(var1);
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.END) {
         this.putBack(var3);
      } else if (this.on() && var3 != null) {
         if (this.nausea.getBoolean()) {
            var3.f_12371388 = 0.0F;
            var3.f_52763846 = 0.0F;
         }

         if (this.blindness.getBoolean() && this.hidden == null) {
            Map var4 = GameAccess.potions(var3);
            if (var4 != null) {
               this.hidden = (C_30281404)var4.remove(C_26934808.f_80991810.f_00979005);
               this.hiddenFrom = var3;
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.START && var3 != null) {
         this.putBack(var3);
         if (this.on()) {
            boolean var4 = var3.m_27258118(C_26934808.f_80991810);
            boolean var5 = var3.m_27258118(C_26934808.f_90408006);
            if (this.notify.getBoolean()) {
               if (var4 && !this.hadBlindness && this.blindness.getBoolean()) {
                  card(S.d("vjSqi5f5HFG6yeoCVgvx/hKN", -1287991775), var3.m_71815087(C_26934808.f_80991810));
               }

               if (var5 && !this.hadNausea && this.nausea.getBoolean()) {
                  card(S.d("ExZzFcUmNlb3qM2x", 1529025830), var3.m_71815087(C_26934808.f_90408006));
               }
            }

            this.hadBlindness = var4;
            this.hadNausea = var5;
         }
      }
   }

   private static void card(String var0, C_30281404 var1) {
      int var2 = var1 == null ? 0 : var1.m_58936292() / 20;
      ModuleHud var3 = Snowy.instance.getModuleHud();
      if (var3 != null) {
         var3.pushCard(var0, S.d("vra0vaE4VECFpXa5E4TI3g5eRPvH1g==", -208773782) + var2 + S.d("dFc=", -1122642388), false);
      }
   }

   private void putBack(C_57778754 var1) {
      if (this.hidden != null) {
         if (var1 != null && var1 == this.hiddenFrom) {
            Map var2 = GameAccess.potions(var1);
            if (var2 != null && !var2.containsKey(C_26934808.f_80991810.f_00979005)) {
               var2.put(C_26934808.f_80991810.f_00979005, this.hidden);
            }
         }

         this.hidden = null;
      }
   }

   @Override
   protected void onDisable() {
      this.putBack(Minecraft.m_20213497().f_28396371);
   }
}
