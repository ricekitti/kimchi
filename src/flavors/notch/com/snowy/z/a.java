package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;

public final class a {
   public static final String CAT = S.d("O6vEZR+3zbWG5jsc", -1655125103);
   private static final long INTERVAL_MS = 500L;
   private static final long LEAVE_TIMEOUT_MS = 10000L;
   private static final long REJOIN_TIMEOUT_MS = 30000L;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;
   private a.Phase phase = a.Phase.IDLE;
   private bdb world;
   private long phaseStartedAt;
   private long startedAt;
   private long nextAt;

   public a(Configuration var1) {
      this.enabled = var1.get(
         S.d("/8eoQ5Ysm9zoAsLF", 119631493),
         S.d("SBY7IuzCRTG/W9ZoYkU=", -555024423),
         true,
         S.d("hTlivlUTziL2BidWdA5fm701MlySdvnvRDOF9OoZ3Fajq3x1FF8qRgcLwbJeIu5CQlbvvdGvgjliVjN8I3fIRXJtP8Xh4k7Z9oGuBCCIqCYs6A==", -1939571648)
      );
      this.bedAlive = var1.get(
         S.d("oxWDWMnMJar0hBU/", -1529751706),
         S.d("G2IKPUcDRni9hXABF4844kxE", -1620314494),
         true,
         S.d("8XqhtuwlAA20CW6RzhQBPW31h+uWCJbTc74z4Jf0mFjjv3MnjIwIKq8HSRZCgLcFB4BcIbQn5caaRA==", -1888581872)
      );
      this.aboveVoid = var1.get(
         S.d("ZYA7WpGAeL9Dh8vq", -229677611),
         S.d("qJod0H1qlCSaTYc2K9xVIKQlvOc=", 195228944),
         true,
         S.d("z7Fl4iKbuqp2CYtIHSsQrZYiFW6eZaA/JfpRKQtE8n+9BtYr47IYWG4CJypKTnhjJzD/Bw==", -1235519)
      );
      var1.getCategory(S.d("+2jZPuUeVanFK0jK", -102236421)).remove(S.d("l3tMTcJ9IZiIXLUEalaFPEA9krqTzoV4iH2wkKqB", -937981246));
      var1.getCategory(S.d("jHXxnr1QZw33XiD1", -1091107781)).remove(S.d("zU4AiyzFjgVh4sMwfAswLQZTiNlgXOEKjJ9qRO6hAWqjR1dK5WVVPw==", 1232140144));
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

   public void trigger() {
      ave var1 = ave.A();
      bew var2 = var1.h;
      if (this.enabled.getBoolean() && var2 != null && var1.f != null && this.phase == a.Phase.IDLE) {
         if (Conditions.check(S.d("KknXr57qXLG5KFAl", 963150289), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            var2.e(S.d("dMdL6A==", 1723877905));
            this.phase = a.Phase.LEAVING;
            this.world = var1.f;
            this.phaseStartedAt = System.currentTimeMillis();
            this.startedAt = this.phaseStartedAt;
            this.nextAt = this.phaseStartedAt + 500L;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != a.Phase.IDLE) {
         ave var2 = ave.A();
         long var3 = System.currentTimeMillis();
         if (var2.h != null && var2.f != null) {
            if (this.phase == a.Phase.LEAVING) {
               if (var2.f != this.world) {
                  this.phase = a.Phase.REJOINING;
                  this.world = var2.f;
                  this.phaseStartedAt = var3;
               } else if (var3 - this.phaseStartedAt > 10000L) {
                  Conditions.message(
                     S.d("I0uNW2USIWdbHdhX", 811824481),
                     S.d("QFwYuDOEdleGwF4fnRKC9BaVyY7OXrwbVw22qZm9iyIexJcsDj+BhGRI4Oe5myjZCEHOnOngGo8uLkwNwUi2j7U0q+6taWBq4ErOOB5V1LaEw3YkR7ESBQ==", -327855121)
                  );
                  this.stop();
                  return;
               }
            }

            if (this.phase == a.Phase.REJOINING && var2.f != this.world) {
               this.stop();
            } else if (var3 - this.startedAt > 30000L) {
               Conditions.message(
                  S.d("tnMhdAmP2C61Eb+F", -220757802),
                  S.d("Mqw75QfHspJW9Bw+5/hp0nKaAdRL6323i1x09HPFoVhfaJGPaumvjxCOv9KncCWLGn3VvKaQ3KKgHWHDHlrmY6y9KRMjvQTMoSVep35s4F9spspf", -1448923622)
               );
               this.stop();
            } else {
               if (var3 >= this.nextAt) {
                  var2.h.e(S.d("ZbL1FC/1sxhbmLzPzAY=", 1191566620));
                  this.nextAt = var3 + 500L;
               }
            }
         } else {
            if (var3 - this.startedAt > 30000L) {
               this.stop();
            }
         }
      }
   }

   private void stop() {
      this.phase = a.Phase.IDLE;
      this.world = null;
   }

   private enum Phase {
      IDLE,
      LEAVING,
      REJOINING;
   }
}
