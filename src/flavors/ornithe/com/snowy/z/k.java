package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerSprint;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_57778754;

public final class k extends Mod {
   public static final String LEGIT = S.d("FSuSBLR4PMXkXQ==", 321730701);
   public static final String OMNI = S.d("h4EQkge+ngs=", -317937004);
   private final Property mode = this.mode(
      S.d("vHvF0WkAjRrPjxNrC2YJWQFo", 1819251999),
      S.d("/yVcnsGiAi4=", 433788487),
      S.d("x8ouvhcjNEhiaA==", 2042969655),
      new String[]{S.d("hVM3Ji7q1pizgg==", 925965754), S.d("R9Kk61KZo+s=", -2011239853)},
      S.d(
         "GgF76yDX2tFZW6YgTw94DeE/BTPH9DfWPR/WPRXZvr42jmYXhFYd4QJ6OMb/6AQoNaTHxdqWMAy+MEnGTmKmvsf+GQ+lUDjXUF0gh2cREfJtuiAamI870Sk9pN44rfpgzECd8JM1gnNGzS58Wj11t+yqaPVuBo1fPhAkDnipxa0c1Ib5B7PwD2WpafDQRFLiC2P67oj/WIwFgjA+s4K8hSUyIgdv2ejmyPbHaL7z48TRSly+HsBnxuUNA/Vi3yB/CJ3Oas/4wnbCgX7bNgo2zZpYlA/c4p6vHimgqUAcu7lGGFyBNCktUHlv",
         1853474917
      )
   );
   private final Property usingItem = this.bool(
      S.d("VDGDmSraYgS1CsY0+I3N2VhA", -1797384464),
      S.d("ptNP65H96ZuAWW0EBbfcQsIqwXIC6+2DQ2BlYT0S8oY=", 423332581),
      false,
      S.d(
         "74iSbl7vVPTzO72sB54smnrF+OJp2YDXTrMkShZfwjpa5Y+cydXkxdwVQtfEtqys3s1TNO3QjAICiflq8jeswUXqZNJ5oSU8mzd7vZCGdIqKQ8I5u6s3pKN3ud5WON6H8eDxW9Xo0CfLEdiVSIYsnA==",
         -1438141152
      )
   );
   private boolean holding;

   public k(Configuration var1) {
      super(
         var1,
         S.d("AKhvT/eaWF+thY4D", -2078984580),
         S.d("thIopik9stlzGcDR", -784396369),
         S.d("ZAVvY5C0Wxu/t7sACd8ceovShqiGHNzzsqZGzfKAQFyE7tz90qx3gLHvvGeEgnt3K7iTgbqXhs4=", 1605621289)
      );
      this.shownWhen(this.usingItem, this.whenMode(this.mode, S.d("kXKJ1A1fd+U=", -1813888106)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.f_28396371 != null) {
         boolean var3 = var2.f_70816363 == null && var2.f_92501186 || Recovered_3o.walking();
         int var4 = var2.f_58088711.f_50204069.m_31350030();
         if (var3) {
            C_23708450.m_57566831(var4, true);
            this.holding = true;
         } else if (this.holding) {
            C_23708450.m_57566831(var4, false);
            this.holding = false;
         }
      }
   }

   @Override
   protected void onPreMove(C_57778754 var1) {
      if (S.d("3iSOGbFpoKg=", -1493263068).equals(this.mode.getString()) && !ServerSprint.stoppedThisTick(var1)) {
         boolean var2 = var1.f_21699669 != 0.0F || var1.f_33223369 != 0.0F;
         boolean var3 = var1.m_78327552().m_29515665() > 6 || var1.f_77844715.f_77637162;
         if (var2
            && var3
            && !var1.m_40164672()
            && !var1.f_76585361
            && !var1.m_27258118(C_26934808.f_80991810)
            && (this.usingItem.getBoolean() || !var1.m_14571956())
            && !var1.m_27780286()) {
            var1.m_48388745(true);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.m_20213497();
      if (this.holding) {
         int var2 = var1.f_58088711.f_50204069.m_31350030();
         C_23708450.m_57566831(var2, Recovered_3o.physicallyDown(var2));
         this.holding = false;
      }
   }
}
