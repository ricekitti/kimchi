package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerSprint;

public final class k extends Mod {
   public static final String LEGIT = S.d("1QulD7FzBiUyZw==", -842042393);
   public static final String OMNI = S.d("sEvQi6izOvQ=", 1003738877);
   private final Property mode = this.mode(
      S.d("bNtPKeztbtTNfAajO5Po+geO", 1742945832),
      S.d("3u7kMUJA4To=", 148494050),
      S.d("mAmNx8QT6hI74Q==", -489437118),
      new String[]{S.d("wJap4IDvwKyJhA==", -1001744558), S.d("opVgRbT1694=", 518283964)},
      S.d(
         "o2kC+OeF3a7ZcA0ambP4mOICS1Taosh/hATcgIH99fZPj0Ra4bHHUMolJUiuNS3DcQ5GJ773YKhEIIuR/R7cSCt/TDmPW698oN/+2zeS9d98YIbowrdfg2NEDdBUz3dHptMDtKihzKd2hronNYEFXI4BZxm87LtZ69I3g/C2zkPe5mIAC09FUgx0X1OQh9YfiuBVjddzP+4kaK8arFPl3tsNYOxAyVW5hfR1uCus6pv2eJe9dhePeAJAC6Je/MkZ5dVX+PGjCcA4Ko1IJ0GCc2GLqqZOE5hC+xyDC44U+wEzgohv3uAE94un",
         -1524970851
      )
   );
   private final Property usingItem = this.bool(
      S.d("Te8kLwNcRGB4YkZ5TTJkfwrI", 1747234694),
      S.d("M7w66HWZpi3cdgXUsPl/LcFZSn3g+yvEg3I0cyzBFqw=", 579891572),
      false,
      S.d(
         "Gqrn2l99ILoDZMUXtixd3Md2wr1CuFo/oGW/nCQNXfNvuQwYr5/R3M2qMX4N8XUV2Bx451drGa17iVkgHZyRqsPBVKB4qA577KQQBCBhHv56GaKnUD2+jNsxm1XzvCVC6u5oBSi2FMQk4pBd6zOafQ==",
         -617480075
      )
   );
   private boolean holding;

   public k(Configuration var1) {
      super(
         var1,
         S.d("G4+qst6fU96mjWil", 1566964102),
         S.d("/UytEcIuKn42XFOa", 286721945),
         S.d("UjnFAkNpZAoOuY1rM/abA7NFk6uqIN2+t0TNZVt34Ts8oS2inwkWSe3NYw9olTtBQ5/8xs4VvGs=", -1729846169)
      );
      this.shownWhen(this.usingItem, this.whenMode(this.mode, S.d("p+xL9CkKE/4=", -241667450)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.h != null) {
         boolean var3 = var2.m == null && var2.w || Recovered_3n.walking();
         int var4 = var2.t.ae.i();
         if (var3) {
            avb.a(var4, true);
            this.holding = true;
         } else if (this.holding) {
            avb.a(var4, false);
            this.holding = false;
         }
      }
   }

   @Override
   protected void onPreMove(bew var1) {
      if (S.d("Pi/+kL7p9dw=", 255004901).equals(this.mode.getString()) && !ServerSprint.stoppedThisTick(var1)) {
         boolean var2 = var1.ba != 0.0F || var1.aZ != 0.0F;
         boolean var3 = var1.cl().a() > 6 || var1.bA.c;
         if (var2 && var3 && !var1.av() && !var1.D && !var1.a(pe.q) && (this.usingItem.getBoolean() || !var1.bS()) && !var1.aw()) {
            var1.d(true);
         }
      }
   }

   @Override
   protected void onDisable() {
      ave var1 = ave.A();
      if (this.holding) {
         int var2 = var1.t.ae.i();
         avb.a(var2, Recovered_3n.physicallyDown(var2));
         this.holding = false;
      }
   }
}
