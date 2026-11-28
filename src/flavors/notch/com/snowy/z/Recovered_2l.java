package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;
import org.lwjgl.input.Mouse;

public final class Recovered_2l extends Mod {
   private final Property delay;
   private final Property holdTime;
   private final Property blocksOnly;
   private final Property placeable;
   private final Property skipInteractables;
   private final Property pitchCheck;
   private final Property fewerPackets;
   private final Random random = new Random();
   private long heldSince;
   private boolean fast;

   public Recovered_2l(Configuration var1) {
      super(
         var1,
         S.d("sN56002x0wg7TggWOu6LRfdnBMk=", 17135127),
         S.d("ikcdpX4vIKeaVVtT", -1613937777),
         S.d("mtQ+APAlutq4QrNPNzY7eBtmx+ZBAo1zIzwz2dPy0UvLcoA8oJ6wQEAV8HwYup+Gw0aGLhyErzY/i3spsfU6hVrbwKc8T/853xiMJacjfuCgA7NMN2R37mtRzL92Uw==", -2050623501)
      );
      this.delay = this.num(
         S.d("txDIFXzcnEbEZnwjgGQ=", -1435344683),
         S.d("EPAeKZKYxUyyWg==", 1183032358),
         1,
         1,
         3,
         S.d("sGt+jwaZuinc7EOz", -1057388245),
         S.d("4HsWKuwBDNQJryPqaK4PjQZrC9w+jiNB8V5O7PJrbP2sznCpIhbNb8b5LuBSb2eZaarIev6A8Ev1/peFW/I2/w1DWFyN1CjcS5dB4kA7kPM=", -780502250)
      );
      this.holdTime = this.num(
         S.d("JRigYQZMKnjGTDlpFQ8=", -25487281),
         S.d("1TODFv6d6Vfs4pQOIdMG94JY", 739158810),
         0,
         0,
         500,
         S.d("ENcRxw==", -1365817774),
         S.d("exQ2HOogv2pFgxihUZd+zrD69/wpzkgsJjAZM8WXLESW9buSmrWlEH/2xj45Cyoov5m0ARSixukoshT8P5ZiXbSaXkG98gqHkYmhdWJlOOD7nRuJaQS0QyIgolo=", -1276902730)
      );
      this.fewerPackets = this.bool(
         S.d("lo4ihI4FhHuDiDo9GfQ=", -729909646),
         S.d("E8iypCam2pdUwnK2J2lv8T4VQWRfezrtxIc=", -263304973),
         true,
         S.d("bXSu0TlNU9r6zNr1eQ89ZICSX+ySxSWzxjZ86etEyIjag3N5CPNxO0aAL9GgQNkaWXSgkC15UKrXK37fJIdLSJKH3UU3wUYvh1+gsk9Rh5cJF6riPDI=", -1281756011)
      );
      this.blocksOnly = this.bool(
         S.d("VW4dGNJlwdxdbbvL1WGehzi70aw=", 1318383610),
         S.d("XXTRDdmqIvbYRgtqkuSn1nuGLdXtqA==", -919304592),
         true,
         S.d("H2YokugJhOT1oCoa7yQhdS3Ss2IZlx1tN8ZOJjrf4fruIEnX/H6va09s+MtlR+UzrrF28w==", -53651882)
      );
      this.placeable = this.bool(
         S.d("UZbGbxTfDcpVtcuSFeRvVv7je6E=", 573935784),
         S.d("GgALoSrhWG+PO6urpmdngkJOm78/cnDD3lygLQ==", -2056772214),
         true,
         S.d("aBs7wGvOmj+tqZLWSklLQwrKXzMGH/hcXm3ZYroL9kHcnYa9xg/ppv/ZP+rpxeez/7E4x28fO/AaAVbXshYIcx28d8KfukY5BoY=", -299729555)
      );
      this.skipInteractables = this.bool(
         S.d("BViPCgbBFcEbWm182526uBqtSJY=", 1706746073),
         S.d("vG53CGwktbA1wmgaa3sDlTvAHd0JmUuPXaZSsfJIlGkB2Mym", 1700782424),
         true,
         S.d(
            "IO9IueHLqdikejK2IM8IMM+oEIlHeY1WbMd4autpsURZQ0+xBuOEjCGCZaq5IUWzHMHj6OAe5hYKjWE0VgUSrwOM4i7i38Jf9uD5rDWb8S/+PexFS8GNR7XFmYfRLahiJs6AoA==",
            -1724156554
         )
      );
      this.pitchCheck = this.bool(
         S.d("SgAOoOO8nhs/s7uGYPmJ0d0876c=", 803626137),
         S.d("gVfN1NLO7Vy6FecCX6dkec8lNn619KrN", 774645117),
         false,
         S.d("aZcxZ12WYYtXB76pF0392QxD3nJn3heYzq/bUFWYrcWTiOJOft7uNOBsw/3boldy", -1045775941)
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(1));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.h != null && var2.f != null) {
         boolean var3 = var2.m == null && var2.w && (var2.t.ag.d() || Mouse.isButtonDown(1));
         long var4 = System.currentTimeMillis();
         if (!var3) {
            this.heldSince = 0L;
            this.fast = false;
         } else {
            if (this.heldSince == 0L) {
               this.heldSince = var4;
            }

            this.fast = var4 - this.heldSince >= this.holdTime.getInt(0) && this.allowed(var2);
            if (this.fast) {
               int var6 = this.delay.getInt(1);
               if (GameAccess.rightClickDelay(var2) > var6) {
                  GameAccess.setRightClickDelay(var2, var6);
               }
            }
         }
      }
   }

   private boolean allowed(ave var1) {
      bew var2 = var1.h;
      zx var3 = var2.bA();
      boolean var4 = var3 != null && var3.b() instanceof yo;
      if (this.blocksOnly.getBoolean() && !var4) {
         return false;
      } else if (this.pitchCheck.getBoolean() && var2.z < 70.0F) {
         return false;
      } else {
         auh var5 = var2.a(var1.c.d(), 1.0F);
         boolean var6 = var5 != null && var5.a == auh.a.b;
         if (this.skipInteractables.getBoolean() && var6 && interactive(var1.f.p(var5.a()).c())) {
            return false;
         } else {
            return this.placeable.getBoolean() && var4 ? var6 && ((yo)var3.b()).a(var1.f, var5.a(), var5.b, var2, var3) : true;
         }
      }
   }

   private static boolean interactive(afh var0) {
      return var0 instanceof afc
         || var0 instanceof afy
         || var0 instanceof afg
         || var0 instanceof agh
         || var0 instanceof akh
         || var0 instanceof agu
         || var0 instanceof afn
         || var0 instanceof ahu
         || var0 instanceof aez;
   }

   @Override
   protected boolean onSend(ff<?> var1) {
      if (this.fast && this.fewerPackets.getBoolean() && var1 instanceof ja) {
         ja var2 = (ja)var1;
         zx var3 = var2.c();
         return var2.b() == 255 && var3 != null && var3.b() instanceof yo && this.random.nextFloat() < 0.7F;
      } else {
         return false;
      }
   }

   @Override
   protected void onDisable() {
      this.heldSince = 0L;
      this.fast = false;
   }
}
