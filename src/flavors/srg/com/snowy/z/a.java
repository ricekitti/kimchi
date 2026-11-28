package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;

public final class a {
   public static final String CAT = S.d("m9MJ2pW0bnDp4chX", -1332873610);
   private static final long INTERVAL_MS = 500L;
   private static final long LEAVE_TIMEOUT_MS = 10000L;
   private static final long REJOIN_TIMEOUT_MS = 30000L;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;
   private a.Phase phase = a.Phase.IDLE;
   private WorldClient world;
   private long phaseStartedAt;
   private long startedAt;
   private long nextAt;

   public a(Configuration var1) {
      this.enabled = var1.get(
         S.d("VYt7ufYSN6b54Q5F", 1445143995),
         S.d("3GC6pO4sEQAoP0HuQxs=", 1716323026),
         true,
         S.d("IDvBB5koFiz0c/taLTKZ2npBb5LXs9vsiMwQaXZ6aJUqsiIe5ljDwobc7QFjjutJXaYabxXyZUIRo3+sm/bomBAv5VPsAl5UsnxVMKy3wmPUYw==", 249001671)
      );
      this.bedAlive = var1.get(
         S.d("0vKGLRUQciYlJbt5", -1153073594),
         S.d("plBWJdutTj3gdDoT/MoVNDw9", -531639891),
         true,
         S.d("kNVxogZvLOX4lad5qI0DxS7cQq5N1J/4s75V06L6IixRIfLPP00Dga2tx7RNgWI04q6WLh9x5LGByg==", 363577576)
      );
      this.aboveVoid = var1.get(
         S.d("Tvy6r8V6y1Ff1VHw", -451964576),
         S.d("QPYH/cfHy3zjqoy734ymSizs2Gs=", 1397463461),
         true,
         S.d("5J/fVfLANNkt9e7rQJtp1O9gOixw8fqOA3MU4r0NG8aRKZkQtGk+Ziy2J+hfe6pt37kmHQ==", 1100445403)
      );
      var1.getCategory(S.d("q0LpJRv3tCAszXK3", -1786617966)).remove(S.d("q+9L/e6tfvv14Ru0v7RsIn/AAsYsO85rPu/QKCu+", 375707574));
      var1.getCategory(S.d("9evm7q9DYm5xlJCs", -584888554)).remove(S.d("uVAPA8Pw9SdAw2/6BTf9Rc8f0+8U1z3XgnJqBxR+LRt80O/4BOHZ1Q==", 931773292));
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
      Minecraft var1 = Minecraft.func_71410_x();
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.enabled.getBoolean() && var2 != null && var1.field_71441_e != null && this.phase == a.Phase.IDLE) {
         if (Conditions.check(S.d("+1hK2YQdHjm4/nfx", -1062118651), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            var2.func_71165_d(S.d("n9EsyQ==", 1018263024));
            this.phase = a.Phase.LEAVING;
            this.world = var1.field_71441_e;
            this.phaseStartedAt = System.currentTimeMillis();
            this.startedAt = this.phaseStartedAt;
            this.nextAt = this.phaseStartedAt + 500L;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != a.Phase.IDLE) {
         Minecraft var2 = Minecraft.func_71410_x();
         long var3 = System.currentTimeMillis();
         if (var2.field_71439_g != null && var2.field_71441_e != null) {
            if (this.phase == a.Phase.LEAVING) {
               if (var2.field_71441_e != this.world) {
                  this.phase = a.Phase.REJOINING;
                  this.world = var2.field_71441_e;
                  this.phaseStartedAt = var3;
               } else if (var3 - this.phaseStartedAt > 10000L) {
                  Conditions.message(
                     S.d("9TWPgSa/SCDxzXas", 101523263),
                     S.d("h+lTey+mDwvIklIjEjBY3PKBXtk78gp5sWJZRUZ6zw2EZ9eR7VzphowoiNcDoSUxxRJ+B7LwhF2p2YayfG0a1Qwwpmji2FvNQ9/JigFn4MoSVX9a8RprCQ==", 82432628)
                  );
                  this.stop();
                  return;
               }
            }

            if (this.phase == a.Phase.REJOINING && var2.field_71441_e != this.world) {
               this.stop();
            } else if (var3 - this.startedAt > 30000L) {
               Conditions.message(
                  S.d("9OMgeFl2sWI1s6UX", -2097974900),
                  S.d("lLuru+DG9tIGG+nzj/CYJiOD8bpI7cR62RZcs2teX6L3GtIDEUbsDL4dzIRsumsPwSTpAFAz8Y01wE9uw+DQIlA0SVWN7Q+Fkg4r6jTX0otRuzA2", -1928487011)
               );
               this.stop();
            } else {
               if (var3 >= this.nextAt) {
                  var2.field_71439_g.func_71165_d(S.d("pXQcmZPWP58ICVhwnFY=", 219909838));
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
