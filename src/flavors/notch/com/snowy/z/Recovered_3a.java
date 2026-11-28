package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;

public final class Recovered_3a extends Mod {
   private final Property delay = this.num(
      S.d("u5vbS6j96cXpBbxbJIk=", -2102483550),
      S.d("p3r7XCbooIrgMA==", 2055322053),
      0,
      0,
      9,
      S.d("ndl3ohioUYI234Rv", 2079437862),
      S.d(
         "LhPPVawf4FNIzOX5du5/xipft+Q6D2oT4Y9egc6DQANjZMqGvedcf+ROmnH7KkSQtQjqexKfdyi9hj7MHwUmF6IQO5yKlDs2Jdf6TVcBGYJUJ3+82Zg3aCuho8f7HXVOR46i+9jKOUHmBid49zyi6A==",
         -318797393
      )
   );
   private final Property onlyMoving = this.bool(
      S.d("IrNjQI1iUyP5haYt0Go=", -782844900),
      S.d("9ChzUdkju2HNip7K5oQMzUnzLP5NSgIgrsQ3f4xHRtR0OA==", -682230418),
      false,
      S.d("mYUvHPnoPuCYBMZmJkDoiiH34YpHFxdyuehfsF9oXP5zzowA", 2072172849)
   );

   public Recovered_3a(Configuration var1) {
      super(
         var1,
         S.d("Y6ubHxhzt/GWul9TtA8ggRfHwwc7UJlJAbI=", -2122460026),
         S.d("VS9RcOd3MuC6HnWD", -786492961),
         S.d(
            "h9GSRbQxlfXf9rVX4sQcW9JqmnTeRJBpAYhSnwZreqwmheK3Nk8FqGf7ahrU8dl0YTTjhSGfV6F+FvYTOqEKBiHTi6KxRww98lIluazd0Zmi4t1r+gs7WXhYwpuHC9LLVvgPHw==",
            -33133814
         )
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(0));
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null) {
         if (!this.onlyMoving.getBoolean() || var3.b == null || var3.b.b != 0.0F || var3.b.a != 0.0F) {
            int var4 = this.delay.getInt(0) + 1;
            if (GameAccess.jumpTicks(var3) > var4) {
               GameAccess.setJumpTicks(var3, var4);
            }
         }
      }
   }
}
