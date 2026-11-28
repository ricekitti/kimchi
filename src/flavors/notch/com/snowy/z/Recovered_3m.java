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

public final class Recovered_3m extends Mod {
   private static Recovered_3m instance;
   private final Property blindness;
   private final Property nausea;
   private final Property notify;
   private pf hidden;
   private bew hiddenFrom;
   private boolean hadBlindness;
   private boolean hadNausea;

   public Recovered_3m(Configuration var1) {
      super(
         var1,
         S.d("G1dBzMXqGnChZtctaJ9ShsMgw3O0bQ==", 2012781652),
         S.d("EpzYDhOP3Ens6oUV", -973821300),
         S.d("D4YfFVJZgfj5V4aPSgfR7VuC/+TJbZj/kDdg7T5Ms0FcHDSEsMQl7hPGZpCkpmxUMIs6IfLT", -1046032414)
      );
      instance = this;
      this.blindness = this.bool(
         S.d("p6RFDv1eJDXHodv/pJE=", -493992810),
         S.d("w/NSzaGHiTKQxfxMMwTngpdC", -1300674476),
         true,
         S.d("rlttqc4aXItjsyC3FGSFpsqddnV48B4Rhl3B7Gp7L/qCvA==", 1525301085)
      );
      this.nausea = this.bool(
         S.d("m0RlGsbRKc18u3T5G3k=", 252207350), S.d("cN1XpLiSH8WPPSLR", -347307599), true, S.d("kVjL3emM7/U2O0vJDRZTDV4Iy2HURuAbBWWocIMUPhccvw==", 698775459)
      );
      this.notify = this.bool(
         S.d("3z/8qvk3iwIjsoT41dE=", -450881830),
         S.d("3sjjXOri0Ndr6xgd", -586940414),
         true,
         S.d("oaWU3XG8pKMwclhBrkUPvbAi9LF/3RYxHnkvhNm97VdFUrFAmopv5Ea7mALnebCk0hoJUg==", 1535511144)
      );
   }

   public static Collection<pf> withHidden(Collection<pf> var0) {
      Recovered_3m var1 = instance;
      if (var1 != null && var1.hidden != null) {
         ArrayList var2 = new ArrayList(var0);
         var2.add(var1.hidden);
         return var2;
      } else {
         return var0;
      }
   }

   public static pf effect(bew var0, pe var1) {
      Recovered_3m var2 = instance;
      return var2 != null && var2.hidden != null && var1 == pe.q ? var2.hidden : var0.b(var1);
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.END) {
         this.putBack(var3);
      } else if (this.on() && var3 != null) {
         if (this.nausea.getBoolean()) {
            var3.bH = 0.0F;
            var3.bI = 0.0F;
         }

         if (this.blindness.getBoolean() && this.hidden == null) {
            Map var4 = GameAccess.potions(var3);
            if (var4 != null) {
               this.hidden = (pf)var4.remove(pe.q.H);
               this.hiddenFrom = var3;
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.START && var3 != null) {
         this.putBack(var3);
         if (this.on()) {
            boolean var4 = var3.a(pe.q);
            boolean var5 = var3.a(pe.k);
            if (this.notify.getBoolean()) {
               if (var4 && !this.hadBlindness && this.blindness.getBoolean()) {
                  card(S.d("KLAw4Xfc8ZsWg3ywhv3Ci9rG", -1231559456), var3.b(pe.q));
               }

               if (var5 && !this.hadNausea && this.nausea.getBoolean()) {
                  card(S.d("WC8Fh/NEA/fh7f1+", -1313867083), var3.b(pe.k));
               }
            }

            this.hadBlindness = var4;
            this.hadNausea = var5;
         }
      }
   }

   private static void card(String var0, pf var1) {
      int var2 = var1 == null ? 0 : var1.b() / 20;
      ModuleHud var3 = Snowy.instance.getModuleHud();
      if (var3 != null) {
         var3.pushCard(var0, S.d("pLzW/bLBISfrryNPZeKtzKdIUYaDtg==", 1090055115) + var2 + S.d("atw=", -1127545078), false);
      }
   }

   private void putBack(bew var1) {
      if (this.hidden != null) {
         if (var1 != null && var1 == this.hiddenFrom) {
            Map var2 = GameAccess.potions(var1);
            if (var2 != null && !var2.containsKey(pe.q.H)) {
               var2.put(pe.q.H, this.hidden);
            }
         }

         this.hidden = null;
      }
   }

   @Override
   protected void onDisable() {
      this.putBack(ave.A().h);
   }
}
