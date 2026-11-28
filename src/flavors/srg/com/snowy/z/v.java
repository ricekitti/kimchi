package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerRotationRender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.lwjgl.opengl.Display;

public final class v extends Mod {
   public static final String HOLD = S.d("YQ67EYuGpIs=", -1677861910);
   public static final String TOGGLE = S.d("NAAaqi3NmNJgQLsC", -1868473209);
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
   private MovingObjectPosition realOver;
   private Entity realPointed;
   private static v instance;
   private boolean renderSwapped;
   private float renderSavedPitch;
   private float renderSavedPrevPitch;

   public v(Configuration var1) {
      super(
         var1,
         S.d("Pmrfw9YDXCcC0S3kypg7BgKE", -1825090585),
         S.d("oWbei+PMKmraaFAX", -1316102873),
         S.d("Hn8oKMwox1D40WACYJsCFNhlyVMGOhG1BlT8WCW0UMvcm2NtDU4jVj7cV2AqlnQ/n2jxp8mLSHLHzOMJWeTHLAAsegq4yNin87OZRVDgm99DXZAzjqj7jlzVdMRyjDcF", 788442349)
      );
      instance = this;
      this.key = this.key(S.d("u4HIwogPFwo=", -1158197763), S.d("2hRGV4v3", 516468609), 56, S.d("ot9NjmXEv9VBoPl/GdbnY7GDFtNmodzuXwmSl+mbrsI4z47g", -779942765));
      this.mode = this.mode(
         S.d("PkS0nTfZbOw=", 30120418),
         S.d("1xN7rcZpEp8=", -2026927886),
         S.d("+ZPkHaQb6M4=", 41749443),
         new String[]{S.d("x2zn5+8XMYQ=", -1848050782), S.d("zV/5fpYH7nxfy685", 807390538)},
         S.d(
            "JYhak7pRfWJrJCcAN9//BuxpGVvS3nPb0dXh3lywSKwKIjTntoEgkKlfcw3UlVftuopJ1NyRDKVxRhyPvlYIZwnMAMwd2Z0HHRlutuMSS+QmRKanyuIwaXgtkMOmUmTsjkkH7NsLXmwiIFMcQER1s5TTdtbc4wDQNDRT2P62kk6cSjJWXbWO+Q==",
            -939692748
         )
      );
      this.thirdPerson = this.bool(
         S.d("qN4M85sColM=", 1853622074),
         S.d("UVQQqkvscafXqfVzBeJWytnXUZBuonqC", 2039233220),
         true,
         S.d("BddCJsHwW/jwxKNrRVhVqHLQd+KBIP/gdZKIpXhSJApdYqQHAcqG8oNU3l1tLyl4DLGQ4shEydQ3kiV/0P3T53Em4yI1GZXfYio8sllA", 5001008)
      );
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1.phase == TickEvent.Phase.END) {
         if (this.swapped && var3 != null) {
            this.camYaw = var3.field_70177_z;
            this.camPitch = MathHelper.func_76131_a(var3.field_70125_A, -90.0F, 90.0F);
            var3.field_70177_z = this.realYaw;
            var3.field_70125_A = this.realPitch;
            var3.field_70126_B = this.realPrevYaw;
            var3.field_70127_C = this.realPrevPitch;
            var2.field_71476_x = this.realOver;
            var2.field_147125_j = this.realPointed;
         }

         this.swapped = false;
         this.realOver = null;
         this.realPointed = null;
      } else if (var3 != null && var2.field_71441_e != null) {
         boolean var4 = Display.isActive();
         boolean var5 = keyDown(this.key.getInt());
         if (!var4) {
            this.needRelease = true;
            this.stop(var2);
         } else if (this.needRelease && !var5) {
            this.needRelease = false;
         }

         boolean var6 = this.on() && var4 && !this.needRelease && var2.field_71462_r == null && var2.field_71415_G && var5;
         if (S.d("qgUY4reIsL/BqEod", -389271900).equals(this.mode.getString())) {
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
            this.realYaw = var3.field_70177_z;
            this.realPitch = var3.field_70125_A;
            this.realPrevYaw = var3.field_70126_B;
            this.realPrevPitch = var3.field_70127_C;
            this.realOver = var2.field_71476_x;
            this.realPointed = var2.field_147125_j;
            var3.field_70177_z = this.camYaw;
            var3.field_70126_B = this.camYaw;
            var3.field_70125_A = this.camPitch;
            var3.field_70127_C = this.camPitch;
            this.swapped = true;
         }
      } else {
         this.stop(var2);
      }
   }

   public static void beforeRender(EntityLivingBase var0) {
      v var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.active && var1.swapped && var0 == var2.field_71439_g && var2.field_71474_y.field_74320_O != 0) {
         if (!ServerRotationRender.showing()) {
            var1.renderSavedPitch = var0.field_70125_A;
            var1.renderSavedPrevPitch = var0.field_70127_C;
            var0.field_70125_A = var1.realPitch;
            var0.field_70127_C = var1.realPrevPitch;
            var1.renderSwapped = true;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      v var1 = instance;
      if (var1 != null && var1.active && var1.swapped && var0.field_71439_g != null) {
         var0.field_71476_x = var1.realOver;
         var0.field_147125_j = var1.realPointed;
      }
   }

   public static void afterRender(EntityLivingBase var0) {
      v var1 = instance;
      if (var1 != null && var1.renderSwapped) {
         var1.renderSwapped = false;
         var0.field_70125_A = var1.renderSavedPitch;
         var0.field_70127_C = var1.renderSavedPrevPitch;
      }
   }

   private void start(Minecraft var1, EntityPlayerSP var2) {
      this.active = true;
      this.camYaw = var2.field_70177_z;
      this.camPitch = var2.field_70125_A;
      this.perspectiveBefore = var1.field_71474_y.field_74320_O;
      if (this.thirdPerson.getBoolean() && this.perspectiveBefore != 1) {
         perspective(var1, 1);
      }
   }

   private void stop(Minecraft var1) {
      if (this.active) {
         this.active = false;
         if (var1.field_71474_y.field_74320_O != this.perspectiveBefore) {
            perspective(var1, this.perspectiveBefore);
         }
      }
   }

   private static void perspective(Minecraft var0, int var1) {
      var0.field_71474_y.field_74320_O = var1;
      if (var0.field_71438_f != null) {
         var0.field_71438_f.func_174979_m();
      }
   }

   @Override
   protected void onDisable() {
      this.stop(Minecraft.func_71410_x());
   }
}
