package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_89604096;

public final class Recovered_3v {
   public static final String CAT = S.d("rCDzlw5KcTXdrbFBhInzaMKP", 1553570702);
   private static final String NAME = S.d("C2RtKihjQiW6rRD6kbbZGaLxdZM=", 1350865122);
   private static Recovered_3v instance;
   private final Property enabled;
   private final Property health;
   private final Property inVoid;
   private final Property voidFall;
   private final Property leaveKey;
   private C_64041439 leftWorld;

   public Recovered_3v(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("f4qV77+fiPFvfk1iVaGsuqBN", -1141790144),
         S.d("FdAYWDox2xGkXQrMW0A=", 1560353673),
         false,
         S.d("tkPU3T9zxlqOLarZ4W4ae99mIWI8c83MIh/DyNydNSo3XBCVLwqBWRBrPwBQ9rs+AXPeOmXA2G5jLVYy", 2009988393)
      );
      this.health = var1.get(
         S.d("Rq74xM4pF23vP1p8AHXc2E+Y", 667645179),
         S.d("UpGqh9UYu2JxYXKM", 1053270596),
         6.0,
         S.d("yEHBPGg9WTD+3LGbkBVirZzCXoc9loBhwei/vCppVGyopgIvyVulx9wN7NbtHFtpudmBH/0lqT3b6lP7TH/lV9EfpuKGYKomDGJGOBpqv4ht3Q==", -25220199),
         0.0,
         20.0
      );
      this.inVoid = var1.get(
         S.d("/oKTtTefUc4BSBeE3JDy5smQ", 1780134459),
         S.d("jQEH3a8/xSLV9FafXsE=", 1699433676),
         true,
         S.d("QBPhZmRv9A/DCUnYzKoeXCeB8Q8+s9vNDQmad+U1MyneiWvMrTdHFY2V4iH2sgvtZNwt0UQMMgDLmuLWz/Z9T6L/M+c=", -685124403)
      );
      this.voidFall = var1.get(
         S.d("IxnwFwLZncHwXSjF0SVdrT5X", 1978244385),
         S.d("NoM6/RgrassIkzFRjtBqdlQG", 881374744),
         4,
         S.d("evkj/Eyhc4R4ctSePYdbouJTDIKjwk0p/peXGsTDqRfoe1ixmeeg6IRcwn8qYVUJdgAFa/JM4S94+R41WyKAgJb+oqhuL3fcKoGxxY5ppq8DcvR4CqU=", -387187904),
         1,
         30
      );
      this.leaveKey = var1.get(
         S.d("pbmYubL11pumAc5YPq6svuTm", 750196449),
         S.d("28qVjg843pC/R2KaGLO7gT/G", -100436766),
         0,
         S.d("+fn92BfYuwZ0c8N0sT8xbVPb6/QZnQCpA7qTMtoh", -1783027975)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property healthProp() {
      return this.health;
   }

   public Property inVoidProp() {
      return this.inVoid;
   }

   public Property voidFallProp() {
      return this.voidFall;
   }

   public Property leaveKeyProp() {
      return this.leaveKey;
   }

   public static void onKey(int var0) {
      Recovered_3v var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0 && var0 == var1.leaveKey.getInt()) {
         var1.leave(Minecraft.m_20213497(), S.d("VUhlgS9Z", 595956182));
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.enabled.getBoolean()) {
         Minecraft var2 = Minecraft.m_20213497();
         C_57778754 var3 = var2.f_28396371;
         if (var3 != null && var2.f_26407825 != null && var2.f_26407825 != this.leftWorld && !var3.f_42219270 && !var3.f_77844715.f_86452611 && inSkyWarsGame()
            )
          {
            double var4 = this.health.getDouble(6.0);
            if (var4 > 0.0 && var3.m_09697920() > 0.0F && var3.m_09697920() <= var4) {
               this.leave(var2, S.d("ElgroJ8EYDlH9sgUQJ2mOmm7ee4=", 1152946472));
            } else if (this.inVoid.getBoolean() && var3.f_35148123 < 0.0 && var3.f_80036488 >= this.voidFall.getInt(4) && overVoid(var2, var3)) {
               this.leave(var2, S.d("sjo3/d/FZ4SXCrYXTOXeIjMcoW/YrHr58NwmA8HxYJiakUXUBYSB9Gcs", -109949861));
            }
         }
      }
   }

   private void leave(Minecraft var1, String var2) {
      if (var1.f_28396371 != null && var1.f_26407825 != this.leftWorld) {
         this.leftWorld = var1.f_26407825;
         var1.f_28396371.m_83442988(S.d("Nhua6w==", 1736815186));
         Conditions.message(S.d("hc1pEaRHiI2K7EPGDYhkbkH3RpY=", -1159302311), S.d("UbC3H6usr7eezbN7mK5LFQ==", 790262188) + var2 + S.d("J9HfGw==", 151525946));
      }
   }

   private static boolean overVoid(Minecraft var0, C_57778754 var1) {
      int var2 = C_45510667.m_80489169(var1.f_78826675);
      int var3 = C_45510667.m_80489169(var1.f_97691941);

      for (int var4 = C_45510667.m_80489169(var1.f_31030949); var4 >= 0; var4--) {
         if (var0.f_26407825.m_77852500(new C_32594356(var2, var4, var3)).m_41958956().m_80029306() != C_89604096.f_74758574) {
            return false;
         }
      }

      return true;
   }

   private static boolean inSkyWarsGame() {
      List var0 = Recovered_36.getScoreboardLines();
      if (var0 != null && !var0.isEmpty() && strip((String)var0.get(0)).toUpperCase(Locale.ROOT).contains(S.d("H8SytRRAa8zv5pJpAfI=", -1049418186))) {
         boolean var1 = false;
         boolean var2 = false;

         for (int var3 = 1; var3 < var0.size(); var3++) {
            String var4 = strip((String)var0.get(var3)).toLowerCase(Locale.ROOT);
            if (var4.contains(S.d("RiNS3Wwy69xKokpOcw2S8pfDJI/hRy3P", -479521930))) {
               return true;
            }

            var1 |= var4.contains(S.d("BI/7l7Wzc9tM1WtEH+K53qolmFk=", 1989637599));
            var2 |= var4.contains(S.d("jz9RyaPORReEiV2+", 2013040143));
         }

         return var1 && var2;
      } else {
         return false;
      }
   }

   private static String strip(String var0) {
      return C_49122968.m_43649046(var0).replaceAll(S.d("yrstfT4xpCQrdyvUL9WF5U/8v7TSqYeT", 1064383737), "");
   }
}
