package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerRotationRender;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import org.lwjgl.opengl.Display;

public final class t extends Mod {
   public static final String HOLD = S.d("CK1QJOYFe/Y=", -301766061);
   public static final String TOGGLE = S.d("C5E56CKhfTBn5+8d", 1113011396);
   private final Property key;
   private final Property mode;
   private final Property thirdPerson;
   private boolean active;
   private boolean keyWas;
   private boolean needRelease;
   private float camYaw;
   private float camPitch;
   private int perspectiveBefore;
   private boolean swapped;
   private float realYaw;
   private float realPitch;
   private float realPrevYaw;
   private float realPrevPitch;
   private C_24654288 realOver;
   private C_42232651 realPointed;
   private static t instance;
   private boolean renderSwapped;
   private float renderSavedPitch;
   private float renderSavedPrevPitch;

   public t(Configuration var1) {
      super(
         var1,
         S.d("rV7vFyDtzmDduZHd/LpdyNVg", 142075543),
         S.d("ZfnL7adYh0lqgtnM", -949990874),
         S.d("+pSI3YLmKuqRVaDQzpQMkKdL1QWkhpmL5lXx6h0pZWcf4jml+BcCo8fLlVaTN2NCzT82LZsqq1Ogu/vSYnm59vVt7+ijIV6KSGYllw1PrbgRbLPHeGpLuDfefEYJZPPZ", 1386144450)
      );
      instance = this;
      this.key = this.key(S.d("hc/JWMOT8qI=", 529405318), S.d("63oDbbRQ", -429192392), 56, S.d("p76Ud/qNAw0VyrXFDJuDdnQBo+AYCbYfPx57IGWBZ2n7e+or", -741986465));
      this.mode = this.mode(
         S.d("BTBgqkP0R0o=", 2020940967),
         S.d("yqpKEtsn1tI=", 1844402285),
         S.d("QywSsJDaTig=", -794020885),
         new String[]{S.d("p1H1EPGOAko=", -1310844556), S.d("elLXHJz+zIODsiT3", 1509966269)},
         S.d(
            "FvmT0LCIqKD+3Ib6TieVJzSa/+NrEeTiRD2U4ImDncumHo4/cgPdMeSp8yDhs1nBppWeGqLzaMJU6pDPvXPBAnPNJrPwbEONuvpMzMC2TYjEwqQ2PssxlVdcRlhwefRswnbtUNOPDUud/t2Jt44G6zNU98DU2YvMj6uFHmufZ4475Smu6XBQwg==",
            -974002117
         )
      );
      this.thirdPerson = this.bool(
         S.d("SqT08UMYR4U=", 1542200192),
         S.d("XVdTD9flZKpHdgQ5HkhZujOpd2Hh6DbV", 115805436),
         true,
         S.d("ANYgFZZJTXS+wQcbRAIO82aTPiGaTn1MjcT68IrHO7Y+qng/42HejoIh+C46QTPCTrUHRjUseVI9VvMiT4Z8HAc4UD4/LJIYUtTK5vEV", 1614453735)
      );
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.END) {
         if (this.swapped && var3 != null) {
            this.camYaw = var3.f_80130373;
            this.camPitch = C_45510667.m_08389758(var3.f_03549461, -90.0F, 90.0F);
            var3.f_80130373 = this.realYaw;
            var3.f_03549461 = this.realPitch;
            var3.f_74900774 = this.realPrevYaw;
            var3.f_45219594 = this.realPrevPitch;
            var2.f_81460813 = this.realOver;
            var2.f_30642501 = this.realPointed;
         }

         this.swapped = false;
         this.realOver = null;
         this.realPointed = null;
      } else if (var3 != null && var2.f_26407825 != null) {
         boolean var4 = Display.isActive();
         boolean var5 = keyDown(this.key.getInt());
         if (!var4) {
            this.needRelease = true;
            this.stop(var2);
         } else if (this.needRelease && !var5) {
            this.needRelease = false;
         }

         boolean var6 = this.on() && var4 && !this.needRelease && var2.f_70816363 == null && var2.f_92501186 && var5;
         if (S.d("cDpv+nW5N8ZhO5Rt", -1817179703).equals(this.mode.getString())) {
            if (var6 && !this.keyWas) {
               if (this.active) {
                  this.stop(var2);
               } else {
                  this.start(var2, var3);
               }
            }
         } else if (var6 && !this.active) {
            this.start(var2, var3);
         } else if (!var6 && this.active) {
            this.stop(var2);
         }

         this.keyWas = var6;
         if (this.active && !this.on()) {
            this.stop(var2);
         }

         if (this.active) {
            this.realYaw = var3.f_80130373;
            this.realPitch = var3.f_03549461;
            this.realPrevYaw = var3.f_74900774;
            this.realPrevPitch = var3.f_45219594;
            this.realOver = var2.f_81460813;
            this.realPointed = var2.f_30642501;
            var3.f_80130373 = this.camYaw;
            var3.f_74900774 = this.camYaw;
            var3.f_03549461 = this.camPitch;
            var3.f_45219594 = this.camPitch;
            this.swapped = true;
         }
      } else {
         this.stop(var2);
      }
   }

   public static void beforeRender(C_74425583 var0) {
      t var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.active && var1.swapped && var0 == var2.f_28396371 && var2.f_58088711.f_33865429 != 0) {
         if (!ServerRotationRender.showing()) {
            var1.renderSavedPitch = var0.f_03549461;
            var1.renderSavedPrevPitch = var0.f_45219594;
            var0.f_03549461 = var1.realPitch;
            var0.f_45219594 = var1.realPrevPitch;
            var1.renderSwapped = true;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      t var1 = instance;
      if (var1 != null && var1.active && var1.swapped && var0.f_28396371 != null) {
         var0.f_81460813 = var1.realOver;
         var0.f_30642501 = var1.realPointed;
      }
   }

   public static void afterRender(C_74425583 var0) {
      t var1 = instance;
      if (var1 != null && var1.renderSwapped) {
         var1.renderSwapped = false;
         var0.f_03549461 = var1.renderSavedPitch;
         var0.f_45219594 = var1.renderSavedPrevPitch;
      }
   }

   private void start(Minecraft var1, C_57778754 var2) {
      this.active = true;
      this.camYaw = var2.f_80130373;
      this.camPitch = var2.f_03549461;
      this.perspectiveBefore = var1.f_58088711.f_33865429;
      if (this.thirdPerson.getBoolean() && this.perspectiveBefore != 1) {
         perspective(var1, 1);
      }
   }

   private void stop(Minecraft var1) {
      if (this.active) {
         this.active = false;
         if (var1.f_58088711.f_33865429 != this.perspectiveBefore) {
            perspective(var1, this.perspectiveBefore);
         }
      }
   }

   private static void perspective(Minecraft var0, int var1) {
      var0.f_58088711.f_33865429 = var1;
      if (var0.f_48619021 != null) {
         var0.f_48619021.m_75387701();
      }
   }

   @Override
   protected void onDisable() {
      this.stop(Minecraft.m_20213497());
   }
}
