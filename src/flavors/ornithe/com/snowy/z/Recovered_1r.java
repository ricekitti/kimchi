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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_57778754;

public final class Recovered_1r {
   public static final String CAT = S.d("3CIkhZSC7Az4PVW7HurU1O3CUm0=", -1092177391);
   private static final String NAME = S.d("7P3ahhwnfuG5NCgl82GB1RiXRWkoXw==", -1949700703);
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
         S.d("cV/xDhhPm5w8WHbRaD3inzQXi/Q=", 767419270),
         S.d("2vn0kEC3L+n6t2Bx790=", 1024937749),
         false,
         S.d(
            "zdE5mm33fDBLdXxgN7sSPKkjw8C3gRaXhERyiZXMZ9fzeQ6fxXAMCnJWmoNPvunYiaJAGIkGgy1oX+DuL6Jl0y8AqyR7rWiy9waSAXR8WIJoughnC/WiK5f4nms65yGU+uzFUNp6TEC7YlZox6DaiKfHH/UUjA==",
            -562585164
         )
      );
      this.disableOnInteract = var1.get(
         S.d("l4Mjay+y3H/KWaProDWExwQAJDE=", -1331774084),
         S.d("6nmb8Fl1Nc+M9TyOtke+Q/ykkZqB99ApNph4E6CpqN2UMrKdTCg=", 2040658938),
         false,
         S.d("JYIQIK+ZOcqvAirTZvkXnO54UpKRBaTpghhg2PzJGsoANatcETvTGIrIFOvhuomJNZe/BzB584dqdHRlwCafLq0hGVAkKWTus00mpr6Y4+M=", -741461916)
      );
      this.counterOnRelease = var1.get(
         S.d("X2SOESLdDjobCa6ABPdoGGAbQb0=", 1950325717),
         S.d("jkptW7nDBvZIri2oilfxmTAYy1TObY8kCxRjvTGvz6WD9e8/", -1943290550),
         true,
         S.d("ZxgWD3oBABSL58riQHWly63jfiFlk8xurRei5paSZkwd8mE2CXBbTIW16+XVhGP6SU36ksTAhjFfXTmHZpBWasyazxa5SQep/879UlqP6/5xjLaFD8cgkTYhFgYtXDs2QRg=", -951935761)
      );
      this.showProgress = var1.get(
         S.d("Yg0t7v2PBeoC4Wbpr5+Han6UXjc=", -1810431906),
         S.d("mY3gMTA+/sjWKY4nHtCue5HJZ2D5LJBwqUYXqbNqLAeV9Q==", 1348999880),
         true,
         S.d("BkUawRoHh5nqr+vLSjIUQJBsAA5PtuZdX1k9xUVfHEnzHIPc8yPU9MSo3IK2yzLC/tKYZhLEJD3+and8K7cwc4PusGiOfw==", 903110761)
      );
      this.showDirection = var1.get(
         S.d("WDjKC/2swybgjlrarFbZFGpb9lQ=", -1348855195),
         S.d("Z2NXHFBNIZv9w7bUbZhqIotK92lCrJsTG4+nDonKyk6Wk/WKf0SUyV05RNzqDdcY", -173094040),
         true,
         S.d("aikML6BL1o/9MSeDltbKwwJyKkvn6y7YVwHPjCpHsmCuv3XQhNLUhRvtlcC8z/cPdR4VRbYf1/7Ldu9+1WvrcieC3V/6Zd9kh+PRhHOe6WELXQ==", -639299391)
      );

      for (String var5 : new String[]{
         S.d("d/JKnX272ghboMHVOxYHGQF7cRm33bC74yc=", -2039992054),
         S.d("oKS8sf/QfOdwCX8wP7RtvLfLt+pfVlZ7qN8=", 939026438),
         S.d("WkedbbPFgt/EErWs0kJxV+iqKrxcCqyqIxw=", -1279219593),
         S.d("tYkvLgxdANRRWEEyA6+y4cHufOyh0SeTHIca81QPf6M=", 528320739),
         S.d("eGYlFzUHd4E1YgTulGkcAO5Kr8Y=", -1369788153),
         S.d("tWScvPUgpyMMev43wocbbh8CPOQf4y6CSag=", 997450360)
      }) {
         var1.getCategory(S.d("vAwUJ2I8s71YD+xk+EouuQBWiQ8=", 2017257940)).remove(var5);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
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

   private void onPacket(C_03562565<?> var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && var2.f_26407825 != null && this.enabled.getBoolean()) {
         if (this.buffering()) {
            if (!BufferPackets.isConnection(var1) && !this.tracked(var1)) {
               this.captureKnockback(var2, var1);
            }
         } else if (!Recovered_2g.handlesKnockback() && !Recovered_35.isHoldingKnockback()) {
            if (var1 instanceof C_24866764) {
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
                  this.hold = InboundPackets.hold(S.d("TwzbFp9jiOEKKyK8bS1FQ/Nm4clVIQ==", 241926829), new InboundPackets.Rule() {
                     @Override
                     public boolean matches(C_03562565<?> var1) {
                        return !BufferPackets.isConnection(var1) && !Recovered_1r.this.tracked(var1);
                     }
                  });
               }
            }
         }
      }
   }

   private boolean tracked(C_03562565<?> var1) {
      return BufferPackets.isChat(var1)
         || BufferPackets.isBlockChange(var1)
         || BufferPackets.isHealth(var1)
         || BufferPackets.isEntity(var1)
         || BufferPackets.isScoreboard(var1)
         || BufferPackets.isSound(var1);
   }

   private void captureKnockback(Minecraft var1, C_03562565<?> var2) {
      C_57778754 var3 = var1.f_28396371;
      if (var2 instanceof C_27971442 && ((C_27971442)var2).m_74342766() == var3.m_27036738()) {
         this.knockbackX = ((C_27971442)var2).m_07745354() / 8000.0;
         this.knockbackZ = ((C_27971442)var2).m_21923455() / 8000.0;
      } else if (var2 instanceof C_04411667) {
         this.knockbackX = var3.f_24826402 + ((C_04411667)var2).m_40370179();
         this.knockbackZ = var3.f_21201587 + ((C_04411667)var2).m_62577504();
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.m_20213497();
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
            if (var2.f_28396371 != null && var2.f_26407825 != null && !var2.f_28396371.f_42219270) {
               this.bufferedTicks++;
               if (this.waitingToLand) {
                  this.landWaitTicks++;
                  if (var2.f_28396371.f_47825615) {
                     this.release();
                     Recovered_35.counterAfterRelease();
                  } else if (var2.f_28396371.m_26067036() || var2.f_28396371.m_16897760()) {
                     this.release();
                  } else if (this.landWaitTicks >= 10) {
                     this.release();
                  }
               } else if (this.bufferedTicks >= 300) {
                  Conditions.message(S.d("jdDgOUaGKNRl2VGqmJAGRTEtblJMdQ==", -34733493), S.d("cOPxhIRLQ7ohVTTNHnAohe0dcUJ2HJ2u", -326313486));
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
         Conditions.toggled(S.d("tEfkSMROdluYMRCeh7I9VaFGH8iSkQ==", 359405091), false);
      }
   }

   private void requestRelease() {
      Minecraft var1 = Minecraft.m_20213497();
      if (!this.buffering()) {
         this.release();
      } else if (!this.counterOnRelease.getBoolean() || var1.f_28396371 == null) {
         this.release();
      } else if (!var1.f_28396371.f_47825615) {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.buffering()
         && var2.f_28396371 != null
         && var2.f_70816363 == null
         && !var2.f_58088711.f_63869242) {
         double var3 = var1.resolution.m_39119333() / 2.0;
         double var5 = var1.resolution.m_16103615() / 2.0;
         if (this.showProgress.getBoolean()) {
            ProgressBar.draw(
               var1.resolution, S.d("AiFm3iXZbje9ozz9Xhk=", 156864692) + this.bufferedTicks + S.d("zlI=", 1907700080), this.bufferedTicks / 300.0F
            );
         }

         if (this.showDirection.getBoolean()) {
            Theme.refresh();
            KnockbackArrow.draw(var2, var3, var5, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
         }
      }
   }
}
