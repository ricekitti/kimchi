package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.ServerRotationRender;
import org.lwjgl.opengl.Display;

public final class u extends Mod {
   public static final String HOLD = S.d("pKT4XQE3kzM=", -1482888804);
   public static final String TOGGLE = S.d("ODx217KPfKLJun6+", 727903282);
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
   private auh realOver;
   private pk realPointed;
   private static u instance;
   private boolean renderSwapped;
   private float renderSavedPitch;
   private float renderSavedPrevPitch;

   public u(Configuration var1) {
      super(
         var1,
         S.d("8bTQk9hZvFbYAsX7SQEBAPln", -1575247309),
         S.d("n1SWZ7hSR72OU4YY", -835570733),
         S.d("Aix3H1ftk2ioxPdl/bi4ZiX53Y3lDnHar3+F7TX8Jik3711rV2sMAKAXCpsJVN4c9hKpblEXU96Od2RWIFe3KowR+bXf5e4bpSj0+0O5O0QXwdLmuZKpRRB/Qun8yNIU", 1899163264)
      );
      instance = this;
      this.key = this.key(S.d("BK0zDBxHsOo=", 1722158156), S.d("+dmP3JTR", -530471297), 56, S.d("GpN8AAdfFFg3Ti4cLYhiOOnS+cGwgriltDgEYpX2EeGA7PHS", -972090159));
      this.mode = this.mode(
         S.d("CP9bdBvLo+g=", -860555737),
         S.d("ZdSveWsmYmY=", 1457753852),
         S.d("eYiyVy38zJ8=", -1153994128),
         new String[]{S.d("wiDwmeai8B4=", -1639348970), S.d("jZXwbv31YbHT2JXb", -2059966327)},
         S.d(
            "86PyAuH27NQ2C/vKS9+GqvHRDRNImI9lUVsB3Mh1ncgeZ7Oyqvw/FP+3S3G1+inlw73xJh8iqN/OpZPQsLzGRp/G2wttTw0wcH6adPPaoovkNbwD1nWv4zOadd94Y0kTba/jO279XAAcsJ5tyH2oBG2WmkDCx8HnHkHljn8ApDhXS01UHCqrTA==",
            768789284
         )
      );
      this.thirdPerson = this.bool(
         S.d("OGffbRcbYoo=", -292473701),
         S.d("C6ddsWZCcsdotulNjPk26RE0utDzTvGy", -2033208816),
         true,
         S.d("uQ4UzTDNejbPmAzWbk2JM/WwcakhUVF6P0o8Yc48KfJF0NpZFpEHzU7X2EOEb0FRAtav9Uvdc1BzTo4o8jrJ7i7Yju1QTLY87W3P04dt", -850612140)
      );
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.END) {
         if (this.swapped && var3 != null) {
            this.camYaw = var3.y;
            this.camPitch = ns.a(var3.z, -90.0F, 90.0F);
            var3.y = this.realYaw;
            var3.z = this.realPitch;
            var3.A = this.realPrevYaw;
            var3.B = this.realPrevPitch;
            var2.s = this.realOver;
            var2.i = this.realPointed;
         }

         this.swapped = false;
         this.realOver = null;
         this.realPointed = null;
      } else if (var3 != null && var2.f != null) {
         boolean var4 = Display.isActive();
         boolean var5 = keyDown(this.key.getInt());
         if (!var4) {
            this.needRelease = true;
            this.stop(var2);
         } else if (this.needRelease && !var5) {
            this.needRelease = false;
         }

         boolean var6 = this.on() && var4 && !this.needRelease && var2.m == null && var2.w && var5;
         if (S.d("xOD95uskxmpDXNQN", -918143485).equals(this.mode.getString())) {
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
            this.realYaw = var3.y;
            this.realPitch = var3.z;
            this.realPrevYaw = var3.A;
            this.realPrevPitch = var3.B;
            this.realOver = var2.s;
            this.realPointed = var2.i;
            var3.y = this.camYaw;
            var3.A = this.camYaw;
            var3.z = this.camPitch;
            var3.B = this.camPitch;
            this.swapped = true;
         }
      } else {
         this.stop(var2);
      }
   }

   public static void beforeRender(pr var0) {
      u var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.active && var1.swapped && var0 == var2.h && var2.t.aB != 0) {
         if (!ServerRotationRender.showing()) {
            var1.renderSavedPitch = var0.z;
            var1.renderSavedPrevPitch = var0.B;
            var0.z = var1.realPitch;
            var0.B = var1.realPrevPitch;
            var1.renderSwapped = true;
         }
      }
   }

   public static void afterMouseOver(ave var0) {
      u var1 = instance;
      if (var1 != null && var1.active && var1.swapped && var0.h != null) {
         var0.s = var1.realOver;
         var0.i = var1.realPointed;
      }
   }

   public static void afterRender(pr var0) {
      u var1 = instance;
      if (var1 != null && var1.renderSwapped) {
         var1.renderSwapped = false;
         var0.z = var1.renderSavedPitch;
         var0.B = var1.renderSavedPrevPitch;
      }
   }

   private void start(ave var1, bew var2) {
      this.active = true;
      this.camYaw = var2.y;
      this.camPitch = var2.z;
      this.perspectiveBefore = var1.t.aB;
      if (this.thirdPerson.getBoolean() && this.perspectiveBefore != 1) {
         perspective(var1, 1);
      }
   }

   private void stop(ave var1) {
      if (this.active) {
         this.active = false;
         if (var1.t.aB != this.perspectiveBefore) {
            perspective(var1, this.perspectiveBefore);
         }
      }
   }

   private static void perspective(ave var0, int var1) {
      var0.t.aB = var1;
      if (var0.g != null) {
         var0.g.m();
      }
   }

   @Override
   protected void onDisable() {
      this.stop(ave.A());
   }
}
