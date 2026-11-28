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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;

public final class Recovered_1r {
   public static final String CAT = S.d("eqEHaMt3Qyi3W0nPdJx9FXEhBnw=", -2066033267);
   private static final String NAME = S.d("IC/yWtZocDQL+ATEk5W6fS1DzYtcrA==", 213508992);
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
         S.d("uAVTkH4pUyAxZ9TrsyH6E2ho934=", -1018963087),
         S.d("uEDQWCBa9+toFfFHPII=", -1740811570),
         false,
         S.d(
            "eN+Pegr7itTOA2KiHM8qJEo7jwsYhmXgGWZD4laln6ncO9Tj0n7POGYtKHR19+7u3uDwOK3TMqyu0eigmxl2EtVXR/c4OT9XqvDtkgbRRuvD3xBAwAydxvAp7nZl2Rm0IhrABuuEY3kaQYqHfkUXPnXHWicnZQ==",
            -624529985
         )
      );
      this.disableOnInteract = var1.get(
         S.d("IHVaHO7hP+SyUpVmuDgRNjsbRc8=", -1313185640),
         S.d("turFOvtX0IKEb+aqBbuzXDT3fv4moRhInyi3+xQ83k1wM6Mf2bQ=", 168282391),
         false,
         S.d("YKVmF5LgOQsuYR1rFTviPEIoVpS527HRLsf3QUjS1qr9QLp/syYetI8ckfmOaIoaJvSuyylE/fi4D4j4Pm32sfbeYpAgolIR9GpoYYNSroE=", 1711926225)
      );
      this.counterOnRelease = var1.get(
         S.d("rMLHTxQpc6gVyuGhpH4fyXJFTKw=", 1413504139),
         S.d("0T1KxTdTmOLDjGBRedEUCypmUYAu3kTGljumk5XPlfMjAshF", -1549146884),
         true,
         S.d("mY8LDIqH/6WRsYXrSV13sH8MrVnh6Iqby7l2cQk4Cd6Nm5OxlmTLGOqpaTV2UshK+MvBwPHEDATspX1x19rUVmvu4kdORwjWn8TUM2YSd2WavjLhznLIixpNI7IyTauqZF0=", 483088049)
      );
      this.showProgress = var1.get(
         S.d("T3Ec3qQBOA8nCnnM8/0ZV7H30/A=", -1103942407),
         S.d("YxVKrhGNEhO76U6YfzbD5fbcSQEJ3hStwTF01Lyv9kguVQ==", 11604225),
         true,
         S.d("1C9H0ErEnxbwg1K5EcPD8rmPT4YRHKIMH7N5m0sU+qcCjpGNCt7puYtDun5ykRWTeOC06aCEp5YzfuVhmq3rmmlKn7Y5MQ==", 830636892)
      );
      this.showDirection = var1.get(
         S.d("dAKDyyMg9rH7DZFwe5pIlXF4sdk=", 1639639844),
         S.d("kFud37q68m6kswW5J7eqcALl5FZi+Mxt6F+al31XuR/JRAqLTSOzxuXl3S6m0j9o", -1346539278),
         true,
         S.d("MwhQXTjxr8XPmCh4eGx/5b1Cs5oXzgsz0Z/eVWseaZCqe0KMM3Kb9TDbKWggnGAwzKUG7ql9lKZripxZD+FMfje0p1/z0Pp/za/X2/YPkbmjuw==", -324720946)
      );

      for (String var5 : new String[]{
         S.d("gsQYbYlQQH4D63ZLqCPeRUBhkPiZqNj9TMw=", 1397470721),
         S.d("Aet0y/H16SOMqwGW5qHk+XJZx7vJMwDuUrs=", 1963239697),
         S.d("6IcSzkueez8nVAC66KKhCpDxsjejbc/xRxE=", 1746936595),
         S.d("Sl8aqSdGPMh2GjxG5fIq7jWYLqJRV60HkCwK/Az7bec=", 541889621),
         S.d("V1pHcUhb9eVTO16NH/0ssdAZXzA=", -727886775),
         S.d("Llj3yjHxm1qboobBHU3YmwCksGL/YKNy7Z4=", -1279654313)
      }) {
         var1.getCategory(S.d("Rb2giStfl2Jk4VzZZNZZvDhKAs0=", 690215562)).remove(var5);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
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

   private void onPacket(Packet<?> var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && var2.field_71441_e != null && this.enabled.getBoolean()) {
         if (this.buffering()) {
            if (!BufferPackets.isConnection(var1) && !this.tracked(var1)) {
               this.captureKnockback(var2, var1);
            }
         } else if (!Recovered_2g.handlesKnockback() && !Recovered_35.isHoldingKnockback()) {
            if (var1 instanceof S08PacketPlayerPosLook) {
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
                  this.hold = InboundPackets.hold(S.d("7eHqMwoOV3LEj7E5dYe24/T3+il0Iw==", 124581846), new InboundPackets.Rule() {
                     @Override
                     public boolean matches(Packet<?> var1) {
                        return !BufferPackets.isConnection(var1) && !Recovered_1r.this.tracked(var1);
                     }
                  });
               }
            }
         }
      }
   }

   private boolean tracked(Packet<?> var1) {
      return BufferPackets.isChat(var1)
         || BufferPackets.isBlockChange(var1)
         || BufferPackets.isHealth(var1)
         || BufferPackets.isEntity(var1)
         || BufferPackets.isScoreboard(var1)
         || BufferPackets.isSound(var1);
   }

   private void captureKnockback(Minecraft var1, Packet<?> var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      if (var2 instanceof S12PacketEntityVelocity && ((S12PacketEntityVelocity)var2).func_149412_c() == var3.func_145782_y()) {
         this.knockbackX = ((S12PacketEntityVelocity)var2).func_149411_d() / 8000.0;
         this.knockbackZ = ((S12PacketEntityVelocity)var2).func_149409_f() / 8000.0;
      } else if (var2 instanceof S27PacketExplosion) {
         this.knockbackX = var3.field_70159_w + ((S27PacketExplosion)var2).func_149149_c();
         this.knockbackZ = var3.field_70179_y + ((S27PacketExplosion)var2).func_149147_e();
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.func_71410_x();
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
            if (var2.field_71439_g != null && var2.field_71441_e != null && !var2.field_71439_g.field_70128_L) {
               this.bufferedTicks++;
               if (this.waitingToLand) {
                  this.landWaitTicks++;
                  if (var2.field_71439_g.field_70122_E) {
                     this.release();
                     Recovered_35.counterAfterRelease();
                  } else if (var2.field_71439_g.func_70090_H() || var2.field_71439_g.func_180799_ab()) {
                     this.release();
                  } else if (this.landWaitTicks >= 10) {
                     this.release();
                  }
               } else if (this.bufferedTicks >= 300) {
                  Conditions.message(S.d("sGfuy6/8piv0BHuitrFcqIq2isWZeA==", -1656175869), S.d("SDi8pltbEu+htMi3l+nVLqhB8r+K2d1B", -1833642020));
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
         Conditions.toggled(S.d("8eVjw16cfgPsE0Otid1Fs7DW2UsspQ==", -508922664), false);
      }
   }

   private void requestRelease() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (!this.buffering()) {
         this.release();
      } else if (!this.counterOnRelease.getBoolean() || var1.field_71439_g == null) {
         this.release();
      } else if (!var1.field_71439_g.field_70122_E) {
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.buffering()
         && var2.field_71439_g != null
         && var2.field_71462_r == null
         && !var2.field_71474_y.field_74330_P) {
         double var3 = var1.resolution.func_78326_a() / 2.0;
         double var5 = var1.resolution.func_78328_b() / 2.0;
         if (this.showProgress.getBoolean()) {
            ProgressBar.draw(
               var1.resolution, S.d("LfXzPFeoqXbWLH3ubMA=", 1095307979) + this.bufferedTicks + S.d("5lY=", -1477159428), this.bufferedTicks / 300.0F
            );
         }

         if (this.showDirection.getBoolean()) {
            Theme.refresh();
            KnockbackArrow.draw(var2, var3, var5, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
         }
      }
   }
}
