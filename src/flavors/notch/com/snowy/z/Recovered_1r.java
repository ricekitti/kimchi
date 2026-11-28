package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.util.BufferPackets;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import com.snowy.util.KnockbackArrow;

public final class Recovered_1r {
   public static final String CAT = S.d("rrR9MaRsTToK8QdUiLWR9B5HAv8=", -928508651);
   private static final String NAME = S.d("sCDTaLYyEE5h0EdKzogSE9GsRlSNww==", 583924606);
   private static final int MAX_TICKS = 300;
   private static final int LAND_WAIT_TICKS = 10;
   private static Recovered_1r instance;
   private final Property enabled;
   private final Property disableOnInteract;
   private final Property counterOnRelease;
   private final Property showProgress;
   private final Property showDirection;
   private boolean wasEnabled;
   private boolean waitingToLand;
   private int landWaitTicks;
   private volatile InboundPackets.Hold hold;
   private volatile boolean ignoreNextKnockback;
   private int bufferedTicks;
   private volatile double knockbackX;
   private volatile double knockbackZ;

   public Recovered_1r(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("ET7AuE1+BQb2pFc+4NlRR1RNJ3I=", 1979767487),
         S.d("GWpk1u1An9hOXuWd5FQ=", -438522541),
         false,
         S.d(
            "h6EJ0dEQ36tToLWZHarC4Xv4iYot+pmZhE+lj2NrACTC0orNN0AJbWnkxeQyJLg0jBsmJYQtqEAI3lf3Da5v5cEkMB/Tlhkuw3IxeA++5LipwLNAESigiywz3D/YDv9nvly9NlKZZC4WDccZBbwu/DwTXUXBAw==",
            -2134160539
         )
      );
      this.disableOnInteract = var1.get(
         S.d("Ev/roi5byjOOSY+rkqD42404lrQ=", 1973960312),
         S.d("T0IL0YyjKDqsskpLY25yPB74asPlGuc3kQYaWJ6AoNGwWNZ61/I=", -180269181),
         false,
         S.d("60whMRd2V6wM8sjyTDiOLziNP0faGcKKzcFcwVeEiFAfAoPZ02ErTa0spL/TSYESxrgfkRwA5ivd76i+f2d1q1UP5FqS6Nd+DeBatAHXWT8=", 174230006)
      );
      this.counterOnRelease = var1.get(
         S.d("eHaC/quoZWtqkPEK+cZrGu8FPcY=", 17052631),
         S.d("PzQkD2YBuNgcCfUNg1nswVBpGZzGmzcNsDuLIFsF4AEt6UaA", -838716177),
         true,
         S.d(
            "ySDwMmpQwWqIFdKqFGJimlhIefiB5Fae2HYnF/zqLUNu0QjuNvXL+EpZbz4fobHYVVWa/AzGryp5I12nCz4Qel//8wXe9vAEtrk1+d24ESpvphTcb+PYiVIVUgVbAxcCbt8=", -2068723322
         )
      );
      this.showProgress = var1.get(
         S.d("MxMJq0ofFXzvaEFMbR+eEazVtwE=", -1392801680),
         S.d("gi0ErmkyIFVkut20b1yCNrPtiPcznvGfWbt9WJVYnV5ECw==", -756036210),
         true,
         S.d("JBwDG2jX3PeqXElPSw0ihZX9gfYdcLSCVEQAjvE8xBbrBucxCjVqorT1gWMLEfgAxGfNai2aZ+INka+es+OcQkucEqhURA==", -1191334909)
      );
      this.showDirection = var1.get(
         S.d("wHOEYTYRm5M8U7wO2l8WuZrgkwA=", -218134494),
         S.d("uHQIyVY+/lgC1Bk+HHYlySLs8oMIomIeVA98BczcuMvHk8LzjnUWt043AnFUHwIk", 1988455240),
         true,
         S.d("YORdSYtCj947gYEnrtvVcR3WfLGNZ7kQmMRwlVsbrfj+4wm+Ui51ylcaVNr7aeT+8iHIfO3sgj24BQuXKR/iXpwJN/L9XCdBTFXgBbr9rknYHA==", 968891192)
      );

      for (String var5 : new String[]{
         S.d("mNykF/ZulwGnyx3rEagZ/cbQUlrxNU2KGWc=", 2035561111),
         S.d("XCDCboudeenr4uOUljh5762gv1aObFNUPZQ=", -1991381103),
         S.d("X40eYaeUcRvnWLMu4jM9aQg6KOsSLj6F36w=", 260579840),
         S.d("50+Z3XTXLlbsS4LUkSJhYZGhokMibc2easlMwzzZR5o=", -777715202),
         S.d("Hz/13vBS1InuWPNTFea42l/QrRM=", 1535482651),
         S.d("+AHSNZNvzHF0njTJtw5gkC6IUC4iMbiGFBI=", -560787789)
      }) {
         var1.getCategory(S.d("BUvyVbzeIa4+jXp+odtvd/YxB2E=", -2022124150)).remove(var5);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            Recovered_1r.this.onPacket(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property disableOnInteractProp() {
      return this.disableOnInteract;
   }

   public Property counterOnReleaseProp() {
      return this.counterOnRelease;
   }

   public Property showProgressProp() {
      return this.showProgress;
   }

   public Property showDirectionProp() {
      return this.showDirection;
   }

   public static boolean isOn() {
      Recovered_1r var0 = instance;
      return var0 != null && var0.enabled.getBoolean();
   }

   private boolean buffering() {
      InboundPackets.Hold var1 = this.hold;
      return var1 != null && var1.isActive();
   }

   private void onPacket(ff<?> var1) {
      ave var2 = ave.A();
      if (var2.h != null && var2.f != null && this.enabled.getBoolean()) {
         if (this.buffering()) {
            if (!BufferPackets.isConnection(var1) && !this.tracked(var1)) {
               this.captureKnockback(var2, var1);
            }
         } else if (!Recovered_2g.handlesKnockback() && !Recovered_35.isHoldingKnockback()) {
            if (var1 instanceof fi) {
               this.ignoreNextKnockback = true;
            } else {
               boolean var3 = BufferPackets.isSelfKnockback(var1);
               if (var3 && this.ignoreNextKnockback) {
                  this.ignoreNextKnockback = false;
               } else if (var3 || BufferPackets.isSignificantExplosion(var1)) {
                  this.bufferedTicks = 0;
                  this.knockbackX = 0.0;
                  this.knockbackZ = 0.0;
                  this.captureKnockback(var2, var1);
                  this.hold = InboundPackets.hold(S.d("cJ+DotbuNDD8uUaVIif2RB6K72b5Ow==", -679948570), new InboundPackets.Rule() {
                     @Override
                     public boolean matches(ff<?> var1) {
                        return !BufferPackets.isConnection(var1) && !Recovered_1r.this.tracked(var1);
                     }
                  });
               }
            }
         }
      }
   }

   private boolean tracked(ff<?> var1) {
      return BufferPackets.isChat(var1)
         || BufferPackets.isBlockChange(var1)
         || BufferPackets.isHealth(var1)
         || BufferPackets.isEntity(var1)
         || BufferPackets.isScoreboard(var1)
         || BufferPackets.isSound(var1);
   }

   private void captureKnockback(ave var1, ff<?> var2) {
      bew var3 = var1.h;
      if (var2 instanceof hm && ((hm)var2).a() == var3.F()) {
         this.knockbackX = ((hm)var2).b() / 8000.0;
         this.knockbackZ = ((hm)var2).d() / 8000.0;
      } else if (var2 instanceof gk) {
         this.knockbackX = var3.v + ((gk)var2).a();
         this.knockbackZ = var3.x + ((gk)var2).c();
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         ave var2 = ave.A();
         this.ignoreNextKnockback = false;
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            if (!var3) {
               this.requestRelease();
            }
         }

         if (this.hold != null && !this.hold.isActive()) {
            this.reset();
         }

         if (this.buffering()) {
            if (var2.h != null && var2.f != null && !var2.h.I) {
               this.bufferedTicks++;
               if (this.waitingToLand) {
                  this.landWaitTicks++;
                  if (var2.h.C) {
                     this.release();
                     Recovered_35.counterAfterRelease();
                  } else if (var2.h.V() || var2.h.ab()) {
                     this.release();
                  } else if (this.landWaitTicks >= 10) {
                     this.release();
                  }
               } else if (this.bufferedTicks >= 300) {
                  Conditions.message(S.d("pifqFOw7B9vitO3e0uDgNg9EebCuog==", -363552993), S.d("CixzKkYk6l7Qpi9s758H5wWsF2VCzI29", 1343241486));
                  this.requestRelease();
               }
            } else {
               this.release();
            }
         }
      }
   }

   public static void onInteract() {
      Recovered_1r var0 = instance;
      if (var0 != null && var0.buffering() && var0.disableOnInteract.getBoolean() && !var0.waitingToLand) {
         var0.enabled.set(false);
         var0.wasEnabled = false;
         var0.requestRelease();
         Conditions.toggled(S.d("E0vQoeLTj56JU7C+EnrOIJF8MSX5Kw==", 566020091), false);
      }
   }

   private void requestRelease() {
      ave var1 = ave.A();
      if (!this.buffering()) {
         this.release();
      } else if (!this.counterOnRelease.getBoolean() || var1.h == null) {
         this.release();
      } else if (!var1.h.C) {
         this.waitingToLand = true;
         this.landWaitTicks = 0;
      } else {
         this.release();
         Recovered_35.counterAfterRelease();
      }
   }

   private void release() {
      InboundPackets.Hold var1 = this.hold;
      this.reset();
      if (var1 != null) {
         var1.release();
      }
   }

   private void reset() {
      this.hold = null;
      this.waitingToLand = false;
      this.landWaitTicks = 0;
      this.ignoreNextKnockback = false;
      this.bufferedTicks = 0;
      this.knockbackX = 0.0;
      this.knockbackZ = 0.0;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.buffering() && var2.h != null && var2.m == null && !var2.t.aC) {
         double var3 = var1.resolution.a() / 2.0;
         double var5 = var1.resolution.b() / 2.0;
         if (this.showProgress.getBoolean()) {
            ProgressBar.draw(
               var1.resolution, S.d("V3Y032c8LWaOBET/8sk=", 1508191864) + this.bufferedTicks + S.d("HgA=", -1791907799), this.bufferedTicks / 300.0F
            );
         }

         if (this.showDirection.getBoolean()) {
            Theme.refresh();
            KnockbackArrow.draw(var2, var3, var5, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
         }
      }
   }
}
