package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerSprint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.potion.Potion;

public final class m extends Mod {
   public static final String LEGIT = S.d("wepw995xp83jhw==", 1888008821);
   public static final String OMNI = S.d("CiktOBaRO2o=", -700962507);
   private final Property mode = this.mode(
      S.d("4hyhru712H1iVNi8v9fqA01/", -1738358473),
      S.d("RdFXuwtsm10=", -825246529),
      S.d("6soZdDrtOdSJmQ==", 989738025),
      new String[]{S.d("CYIJamedV4ap3g==", 1722434974), S.d("Jd67vUVI7+w=", -1184125223)},
      S.d(
         "FkCe7C5PfSGdrLP8l+CJnWry7uRdD2mcKuxGTOrHVLSpdcw2aPYVFGNh+tl6CmO7o2/B3xbNz0vu/awch7UHUkSViBzL50KCc++NM6TrkVsu62nJWIZUd9J4Lwwysij/hfgvA2JgoT9mDsoJvL5KYxt6wzDtwKaUxzv+p2w32/GQQk6CjVrYYqHmmE8ooCznevggQh8xetHpnY7Y0C6/BU1M8G+Nlia06+WxQmxfpC2TO3Iew94+x86TOOcCw1YhJx8Ndk0BEcDr//r9Lzs21h25hs0ltd8X8lquQTcYPSSQI3EJXDBlvY6g",
         -833766786
      )
   );
   private final Property usingItem = this.bool(
      S.d("ZALEQAsRYSEXL7/zQGQ8FpZ0", 1258936940),
      S.d("Pao/0crMEaKmGVQVCbpCZRCvfEvGHnxplAa3f0OebhE=", 1393687793),
      false,
      S.d(
         "9Jf9O6FDRp6NrFxLzEiPsCOA4VzxfjdR81uejNHu22HI0bxjiNMemOYtpmny2nN+6FF66bzb43EllNzv8ZTC5CvxogHAoTZjXHWJNCf+7H7RQpWPBxiVklq2qpzIOYM2F0ZiS7mTK/vVqGtLnczFJw==",
         -636933562
      )
   );
   private boolean holding;

   public m(Configuration var1) {
      super(
         var1,
         S.d("eYNqVisaCkogdKZV", -804802868),
         S.d("7itiB7ukEApvFksz", 2067466086),
         S.d("3yeDdUwXUFmhUsGGMb7hQQBIG+WlzaQPq/ou3a99MbXIS+yIEkbsTO9P/VOIVWmIR5MRy1pNAL0=", -220758190)
      );
      this.shownWhen(this.usingItem, this.whenMode(this.mode, S.d("D0mrkzVU40A=", -1603654192)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.field_71439_g != null) {
         boolean var3 = var2.field_71462_r == null && var2.field_71415_G || Recovered_3n.walking();
         int var4 = var2.field_71474_y.field_151444_V.func_151463_i();
         if (var3) {
            KeyBinding.func_74510_a(var4, true);
            this.holding = true;
         } else if (this.holding) {
            KeyBinding.func_74510_a(var4, false);
            this.holding = false;
         }
      }
   }

   @Override
   protected void onPreMove(EntityPlayerSP var1) {
      if (S.d("dTd3qowL77M=", 572265440).equals(this.mode.getString()) && !ServerSprint.stoppedThisTick(var1)) {
         boolean var2 = var1.field_70701_bs != 0.0F || var1.field_70702_br != 0.0F;
         boolean var3 = var1.func_71024_bL().func_75116_a() > 6 || var1.field_71075_bZ.field_75101_c;
         if (var2
            && var3
            && !var1.func_70093_af()
            && !var1.field_70123_F
            && !var1.func_70644_a(Potion.field_76440_q)
            && (this.usingItem.getBoolean() || !var1.func_71039_bw())
            && !var1.func_70051_ag()) {
            var1.func_70031_b(true);
         }
      }
   }

   @Override
   protected void onDisable() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.holding) {
         int var2 = var1.field_71474_y.field_151444_V.func_151463_i();
         KeyBinding.func_74510_a(var2, Recovered_3n.physicallyDown(var2));
         this.holding = false;
      }
   }
}
