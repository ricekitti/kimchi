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

public final class Recovered_1u extends Mod {
   public static final String HOLD = S.d("Z2i/PId8ioM=", -1974909693);
   public static final String TOGGLE = S.d("TSHjKqZboFitWyiJ", 388803928);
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
   private static Recovered_1u instance;
   private boolean renderSwapped;
   private float renderSavedPitch;
   private float renderSavedPrevPitch;

   public Recovered_1u(Configuration var1) {
      super(
         var1,
         S.d("734WsBCYSDRNlo7YcDymiX/g", 1419215071),
         S.d("M7OytXHYmGkuZoRr", 1200719838),
         S.d("8zW5P1GQwf/DIZMtGvUyGFDA3bzzqXeYCuy5tlJZKLoL15JS/iNSGQTbtC4kFuy6Zthk6JdRNZ91TgvgJgdJ4AIEE9vuJs2tGwjuCiYDladfdx2hWA6x03hQz61be+gv", -369307420)
      );
      instance = this;
      this.key = this.key(
         S.d("NNLQoPEl7gk=", -990549052), S.d("ZVC+yQEl", -1456238015), 56, S.d("ep/jgf1gUGxhn+TLSiJSnzkAW5vFBbu8iqQ38CNvgxUMnwb+", 1653092682)
      );
      this.mode = this.mode(
         S.d("OahoOaVfHSI=", -1397369458),
         S.d("fdghnZg5aPs=", -1712875570),
         S.d("YGOvZrk70Zo=", -1958524445),
         new String[]{S.d("AgTSDsBykec=", 2142175743), S.d("E+UFKG8Y8PaEEBCK", -648272328)},
         S.d(
            "g0uBzk4TpFbr1xnmHor/EBfrhbSI2opWSgJh1RPqfFxUWI7s4K11KB14Rj4QvBKstcY8uOPh5iUgihUm5lCA/MSPXEV3E3PLWO7qCsOV4/QE/RVHCUNjQh3sv4zF6Z4bIHhpMO4G6mVsuFXqSxIW1z0X89t9yE5YSYK8qQQkEmoNzrU8rOPR4A==",
            -981045126
         )
      );
      this.thirdPerson = this.bool(
         S.d("gTBd981kW94=", 1768196359),
         S.d("1AfgLn1/3uDVYYb23xCsY/Kz5iURdDjU", -1652723846),
         true,
         S.d("VRkOBTSGuBRbgSEcSYqrDlZag+oljpUamnHFKp2y7sT4oc9pecN4YkT7A5yfqRlk62ws11/OsyPX6435WhTCG0aa3fTUkzo+73mqIU83", 48182761)
      );
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1.phase == TickEvent.Phase.END) {
         if (this.swapped && var3 != null) {
            this.camYaw = var3.rotationYaw;
            this.camPitch = MathHelper.clamp_float(var3.rotationPitch, -90.0F, 90.0F);
            var3.rotationYaw = this.realYaw;
            var3.rotationPitch = this.realPitch;
            var3.prevRotationYaw = this.realPrevYaw;
            var3.prevRotationPitch = this.realPrevPitch;
            var2.objectMouseOver = this.realOver;
            var2.pointedEntity = this.realPointed;
         }

         this.swapped = false;
         this.realOver = null;
         this.realPointed = null;
      } else if (var3 != null && var2.theWorld != null) {
         boolean var4 = Display.isActive();
         boolean var5 = keyDown(this.key.getInt());
         if (!var4) {
            this.needRelease = true;
            this.stop(var2);
         } else if (this.needRelease && !var5) {
            this.needRelease = false;
         }

         boolean var6 = this.on() && var4 && !this.needRelease && var2.currentScreen == null && var2.inGameHasFocus && var5;
         if (S.d("3Xmjq1VC9CQC0ycA", -387216853).equals(this.mode.getString())) {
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
            this.realYaw = var3.rotationYaw;
            this.realPitch = var3.rotationPitch;
            this.realPrevYaw = var3.prevRotationYaw;
            this.realPrevPitch = var3.prevRotationPitch;
            this.realOver = var2.objectMouseOver;
            this.realPointed = var2.pointedEntity;
            var3.rotationYaw = this.camYaw;
            var3.prevRotationYaw = this.camYaw;
            var3.rotationPitch = this.camPitch;
            var3.prevRotationPitch = this.camPitch;
            this.swapped = true;
         }
      } else {
         this.stop(var2);
      }
   }

   public static void beforeRender(EntityLivingBase var0) {
      Recovered_1u var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.active && var1.swapped && var0 == var2.thePlayer && var2.gameSettings.thirdPersonView != 0) {
         if (!ServerRotationRender.showing()) {
            var1.renderSavedPitch = var0.rotationPitch;
            var1.renderSavedPrevPitch = var0.prevRotationPitch;
            var0.rotationPitch = var1.realPitch;
            var0.prevRotationPitch = var1.realPrevPitch;
            var1.renderSwapped = true;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_1u var1 = instance;
      if (var1 != null && var1.active && var1.swapped && var0.thePlayer != null) {
         var0.objectMouseOver = var1.realOver;
         var0.pointedEntity = var1.realPointed;
      }
   }

   public static void afterRender(EntityLivingBase var0) {
      Recovered_1u var1 = instance;
      if (var1 != null && var1.renderSwapped) {
         var1.renderSwapped = false;
         var0.rotationPitch = var1.renderSavedPitch;
         var0.prevRotationPitch = var1.renderSavedPrevPitch;
      }
   }

   private void start(Minecraft var1, EntityPlayerSP var2) {
      this.active = true;
      this.camYaw = var2.rotationYaw;
      this.camPitch = var2.rotationPitch;
      this.perspectiveBefore = var1.gameSettings.thirdPersonView;
      if (this.thirdPerson.getBoolean() && this.perspectiveBefore != 1) {
         perspective(var1, 1);
      }
   }

   private void stop(Minecraft var1) {
      if (this.active) {
         this.active = false;
         if (var1.gameSettings.thirdPersonView != this.perspectiveBefore) {
            perspective(var1, this.perspectiveBefore);
         }
      }
   }

   private static void perspective(Minecraft var0, int var1) {
      var0.gameSettings.thirdPersonView = var1;
      if (var0.renderGlobal != null) {
         var0.renderGlobal.setDisplayListEntitiesDirty();
      }
   }

   @Override
   protected void onDisable() {
      this.stop(Minecraft.getMinecraft());
   }
}
