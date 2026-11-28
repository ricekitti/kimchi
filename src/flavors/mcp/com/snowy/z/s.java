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

public final class s {
   public static final String CAT = S.d("RV301oAPjAqcxBEWYnxJVHatUSU=", 946082610);
   private static final String NAME = S.d("X78GLFQnhUiZrJB+T95VkPxNf1Y7GA==", -688727813);
   private static final int MAX_TICKS = 300;
   private static final int LAND_WAIT_TICKS = 10;
   private static s instance;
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

   public s(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("7cpJs69l+OG755VhDcqXKVerpm4=", -1864341193),
         S.d("j8RSwoodqzvnr5aWJbc=", 1980260979),
         false,
         S.d(
            "JaCVlchEdQVRbHP4s5+GpeBRrY0wiWCfL4O0n1e0iIw5KJYchJB1o9VP/kaC7jNnpP0lWQtn0amP4Zm0J2rmPVNm2/a0+gfK2bVl+/7PGj2sTWMSb368qhrqq+hlv0SLY1mXpbfp/AVoC7XrsGhF/8XSWsxSJg==",
            1498923152
         )
      );
      this.disableOnInteract = var1.get(
         S.d("EW+8gT4vNFsbMaPWABCqXR/ZAEc=", 1602666220),
         S.d("kwKe7pGq/kQygQg7lxOdmigD04+QVHCDM1aHYz+XSt00iyariOo=", 142839478),
         false,
         S.d("GdzDqik8aJn2M8Tat4ll9xUJ3fqkbQyTGJfXLGnLWVOdK9g63r2H52jHPFLAuO7R7HS6x9/mk+Da3hIBiTWzNB9SDAMqldlLs+b36+1P9po=", 541750744)
      );
      this.counterOnRelease = var1.get(
         S.d("7zLjKxNIydRatIjdcHMj2WzVS9A=", -611536629),
         S.d("hn2cG9dMWNJIHC3S4v1EHkGb8rmoYjF9RBRbSAzWQc42nn03", 707828468),
         true,
         S.d("NLed1+P+SRxgddJOWYd0+FA/XDzeYvXlKrt8lLSnUQgSIAwBVosTT1TUI1NGw1k7H2F0nn9XF8KiNUKt9OhrwOv+cmHzIRzmmyBrmZoMixk7MGBERONPruHwMnzLOthU+74=", 1007987170)
      );
      this.showProgress = var1.get(
         S.d("84wd0wQt3o8oLjTXboYIbUqSdYk=", -225846096),
         S.d("Hj+gDivDCHmPAaUNSkbfzRYpz9OAPXm4pw73dc6mOj1bjw==", -802443005),
         true,
         S.d("0yubrQt0zAqJMo7n4S0JQQZ6DmtgrJWQS0ZzlvN/jpWQbFTVOViGc5ZPgiAy3Y9xObEcF1Y5ES/Q0Vx/PVsjNVwe8098Gw==", 356509553)
      );
      this.showDirection = var1.get(
         S.d("SAhc2TYZplmNSiqBmXKlegEAMkg=", 645816174),
         S.d("xPN7/NLDq1KQLXyoi+HoRuKnSQqHfouwHjPreIFnV7mTtdd3ZFBJTE2998P1p3Y7", 1719106781),
         true,
         S.d("I9lb+6vbcCKjrf054FPPxoaCKmYKKCIVC3wWm7XguCHHT4jmmUZGM9l/3x2GTx5E8aqGeJgW5Z3kfI07Ucd5lHq+9Pw8flOjOjlX4K61p04OZQ==", 818079252)
      );

      for (String var5 : new String[]{
         S.d("bRgA5jJ4dFbIqfC+rq5+DWQtNwWeKRwl/k4=", 4274636),
         S.d("GtwNaPaOCA1kj7tj2JjE1tYkE/gxOtddjnU=", 1610853222),
         S.d("NUJWWVjOyNPSZRd+UkguUK3UrmDHpknGNXs=", 604118174),
         S.d("wvyNP3XntsJ4nroUv5xs4kM0yauftN8nh1mI2h/GKZ4=", -266497561),
         S.d("dbLhuXwQTvP1GSS0RkbtKY0SS5o=", 1235085051),
         S.d("KDYJHRl9wejshJceGFUBIk9FzxOoe7CBrPc=", -1469539798)
      }) {
         var1.getCategory(S.d("Q5Yk1a8S0OwJooKD3Ml+I6sbod4=", 1922482504)).remove(var5);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            s.this.onPacket(var1);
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
      s var0 = instance;
      return var0 != null && var0.enabled.getBoolean();
   }

   private boolean buffering() {
      InboundPackets.Hold var1 = this.hold;
      return var1 != null && var1.isActive();
   }

   private void onPacket(Packet<?> var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && var2.theWorld != null && this.enabled.getBoolean()) {
         if (this.buffering()) {
            if (!BufferPackets.isConnection(var1) && !this.tracked(var1)) {
               this.captureKnockback(var2, var1);
            }
         } else if (!Recovered_1h.handlesKnockback() && !f.isHoldingKnockback()) {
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
                  this.hold = InboundPackets.hold(S.d("/UK0E7My8f0f4JGAU0YL176v1Hvb8Q==", 1840389336), new InboundPackets.Rule() {
                     @Override
                     public boolean matches(Packet<?> var1) {
                        return !BufferPackets.isConnection(var1) && !s.this.tracked(var1);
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
      EntityPlayerSP var3 = var1.thePlayer;
      if (var2 instanceof S12PacketEntityVelocity && ((S12PacketEntityVelocity)var2).getEntityID() == var3.getEntityId()) {
         this.knockbackX = ((S12PacketEntityVelocity)var2).getMotionX() / 8000.0;
         this.knockbackZ = ((S12PacketEntityVelocity)var2).getMotionZ() / 8000.0;
      } else if (var2 instanceof S27PacketExplosion) {
         this.knockbackX = var3.motionX + ((S27PacketExplosion)var2).func_149149_c();
         this.knockbackZ = var3.motionZ + ((S27PacketExplosion)var2).func_149147_e();
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.getMinecraft();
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
            if (var2.thePlayer != null && var2.theWorld != null && !var2.thePlayer.isDead) {
               this.bufferedTicks++;
               if (this.waitingToLand) {
                  this.landWaitTicks++;
                  if (var2.thePlayer.onGround) {
                     this.release();
                     f.counterAfterRelease();
                  } else if (var2.thePlayer.isInWater() || var2.thePlayer.isInLava()) {
                     this.release();
                  } else if (this.landWaitTicks >= 10) {
                     this.release();
                  }
               } else if (this.bufferedTicks >= 300) {
                  Conditions.message(S.d("o8iiTZ3vQGFkxMjuyV34by1D/MOiNw==", -650779813), S.d("jgJuyNZDggSKdZ0qXvKg3RJlFHeyMHCe", -654373447));
                  this.requestRelease();
               }
            } else {
               this.release();
            }
         }
      }
   }

   public static void onInteract() {
      s var0 = instance;
      if (var0 != null && var0.buffering() && var0.disableOnInteract.getBoolean() && !var0.waitingToLand) {
         var0.enabled.set(false);
         var0.wasEnabled = false;
         var0.requestRelease();
         Conditions.toggled(S.d("DV7VlsAVu34qsb2ixenqGoeWoHt92Q==", -1803827916), false);
      }
   }

   private void requestRelease() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (!this.buffering()) {
         this.release();
      } else if (!this.counterOnRelease.getBoolean() || var1.thePlayer == null) {
         this.release();
      } else if (!var1.thePlayer.onGround) {
         this.waitingToLand = true;
         this.landWaitTicks = 0;
      } else {
         this.release();
         f.counterAfterRelease();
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.buffering()
         && var2.thePlayer != null
         && var2.currentScreen == null
         && !var2.gameSettings.showDebugInfo) {
         double var3 = var1.resolution.getScaledWidth() / 2.0;
         double var5 = var1.resolution.getScaledHeight() / 2.0;
         if (this.showProgress.getBoolean()) {
            ProgressBar.draw(
               var1.resolution, S.d("T45aGLPs5lfIBMVdPxQ=", 101951193) + this.bufferedTicks + S.d("l3I=", -216577086), this.bufferedTicks / 300.0F
            );
         }

         if (this.showDirection.getBoolean()) {
            Theme.refresh();
            KnockbackArrow.draw(var2, var3, var5, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
         }
      }
   }
}
