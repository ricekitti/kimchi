package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;

public final class Recovered_15 {
   public static final String CAT = S.d("akyx8oqIH1KQHmdoJfUyci2nOjSPMzcHFIY=", -1551120888);
   private static final int MODE_THROW = 4;
   private static final int BUTTON_WHOLE_STACK = 1;
   private static final zw[] RESOURCES = new zw[]{zy.j, zy.k, zy.i, zy.bO};
   private static volatile boolean blockingMovement;
   private Recovered_15.Phase phase = Recovered_15.Phase.IDLE;
   private int ticks;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;

   public Recovered_15(Configuration var1) {
      this.enabled = var1.get(
         S.d("hrVX5EPfCG/sy2q+iDDQ7QBGnvjt4uAej0E=", -1919653921),
         S.d("FJSs02UUu14DZCMvKzA=", -878500447),
         true,
         S.d("FBXiyskl9rwoiRpq0O/XcVY1Buh7Yz6CwNy16+z9+VPSpLqxd5kacmQLapIkI2qZk7S/ZgG3qbp5AykmHmhKeg84g/KWRGtYue6jlvSb/3TuCcpx", -594411209)
      );
      this.bedAlive = var1.get(
         S.d("cwFnSkCLJIT5PAqEh43pju8urlHZmwZ11Q0=", 2017865810),
         S.d("y8hsZ/XUREQEVKuMX2VLGsBq", -1458749874),
         true,
         S.d("H3AUzb4lOA+m/Fm8UZj/fVeGMrH5eR5a2TyU4UCOmQquoXa2+8jPTwBMIXxAcUtKhgW6bhSJ4fgYnQ==", -1656216683)
      );
      this.aboveVoid = var1.get(
         S.d("fDjw4Ob0xjzbG+7wW0iZmBLn56FJ0Dgt5QY=", -1563735384),
         S.d("8ovvuTsw11Ir5tFeXMg4pnE473o=", 756621231),
         true,
         S.d("BRhwXnAKD4+d5hZfa3PjiFRCAnC3mlP7oWZmc+N/giDm5St9cr0lyz7IJgR+iXvT1k6cGA==", 739778803)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property bedAliveProp() {
      return this.bedAlive;
   }

   public Property aboveVoidProp() {
      return this.aboveVoid;
   }

   public static boolean isBlockingMovement() {
      return blockingMovement;
   }

   public void trigger() {
      ave var1 = ave.A();
      bew var2 = var1.h;
      if (this.enabled.getBoolean() && var2 != null && var1.c != null && this.phase == Recovered_15.Phase.IDLE) {
         if (Conditions.check(S.d("elXF1odZO3B+DINKCsYODQbgBmVEzT0SrLYc+g==", 1942246948), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            blockingMovement = true;
            this.phase = Recovered_15.Phase.SETTLING;
            this.ticks = 0;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_15.Phase.IDLE) {
         ave var2 = ave.A();
         if (var2.h != null && var2.c != null) {
            this.ticks++;
            if (this.phase == Recovered_15.Phase.SETTLING) {
               if (this.ticks >= 2) {
                  throwResources(var2, var2.h);
                  this.phase = Recovered_15.Phase.RELEASING;
                  this.ticks = 0;
               }
            } else if (this.ticks >= 1) {
               this.finish();
            }
         } else {
            this.finish();
         }
      }
   }

   private void finish() {
      blockingMovement = false;
      this.phase = Recovered_15.Phase.IDLE;
   }

   private static void throwResources(ave var0, bew var1) {
      int var2 = var1.bj.d;

      for (int var3 = 0; var3 < var1.bi.a.length; var3++) {
         zx var4 = var1.bi.a[var3];
         if (var4 != null && isResource(var4.b())) {
            int var5 = var3 < 9 ? var3 + 36 : var3;
            var0.c.a(var2, var5, 1, 4, var1);
         }
      }
   }

   private static boolean isResource(zw var0) {
      for (zw var4 : RESOURCES) {
         if (var0 == var4) {
            return true;
         }
      }

      return false;
   }

   private enum Phase {
      IDLE,
      SETTLING,
      RELEASING;
   }
}
