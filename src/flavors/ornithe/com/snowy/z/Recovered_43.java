package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.unmapped.C_49122968;

final class Recovered_43 {
   private static final long GROUP_NANOS = 50000000L;
   private final q mod;
   private long lastJoinTs;
   private long lastQuitTs;
   private int joinCount;
   private int quitCount;
   private int partiesSeen;
   private volatile boolean shouldTriggerRequeue;
   private long triggerAt;
   private final int enableDelay = 500;
   private static final Pattern JOIN = Pattern.compile(
      S.d(
         "Quok9wUnKQvF8rnAMVhXgy87SzySQOqEwd9OtSkhcpsIS86kgMEq2NdVjtGsu9oHZ+L3x0AfdOmZ4Dv5i/Hwtblqq8f7G78Gc89/kK18E6XHQlxjKmThuTOxi+X0uq1Ui079YqyzTuq0piAsgkIpYwY8jKpS4OKD5k3MU4+a/L/JBikFVY/rNE6Lr3JQytRPt5NoCq/oEauYxw==",
         -43235109
      )
   );
   private static final Pattern QUIT = Pattern.compile(
      S.d(
         "SAjot12dNvxOEY51Tmo1SUKGdEwMOv2qwDYsN+NeWJQ+hHnCEwxL4uIjv/zeSv/340FUB18x5F2RCB0wxVhbryjz8p1FdwPLwisijfa+ph1gxa7Z/4zkKeDaPFmyHSX27zukPn8pHyZ/fmLfz1SZqd440ZI8nAiH",
         297712544
      )
   );

   Recovered_43(q var1) {
      this.mod = var1;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (!this.mod.isEnabled()) {
         this.triggerAt = 0L;
         this.partiesSeen = 0;
      } else {
         if (q.bedwarsStatus() != 2) {
            this.partiesSeen = 0;
         }

         this.handleParties();
         if (this.triggerAt != 0L && System.currentTimeMillis() >= this.triggerAt) {
            this.triggerAt = 0L;
            this.shouldTriggerRequeue = true;
         }
      }
   }

   @SubscribeEvent
   public void onChatReceived(ClientChatReceivedEvent var1) {
      if (this.mod.isEnabled() && q.bedwarsStatus() == 2) {
         String var2 = var1.message.m_42269114();
         String var3 = var1.message.m_30058393();
         this.handleJoinLine(var2, var3);
         this.handleQuitLine(var3);
      }
   }

   private void handleParties() {
      long var1 = System.nanoTime();
      if (this.joinCount > 0 && var1 - this.lastJoinTs >= 50000000L) {
         if (this.joinCount > 1) {
            boolean var3 = this.joinCount >= this.mod.dodgeThreshold();
            if (var3) {
               this.partiesSeen++;
               if (this.mod.requireTwoParties() && this.partiesSeen < 2) {
                  q.printMessage(
                     S.d("tQ1Oiou0I8QSkg7Af89AKK6nV709lRgb2lQ=", -518084412)
                        + this.joinCount
                        + S.d("Hr71jF8ilAD2azAA/aIzLaMkz0cGIvKTS7uMwxD4fM5YqBpu3xTdlmEY", 1527993653)
                        + this.partiesSeen
                        + S.d("sDK9KvHyCzbXjWGv", -1668766403)
                  );
               } else {
                  q.printMessage(
                     S.d("2CU24LhN1t4jDyw47K5Io8rhNAITg3NSrb0=", -1535230070)
                        + this.joinCount
                        + S.d("M/sYFHhBXcUVf8nEkrlHIxBpRARKUzv0AVpE/OvH//602ocR/EVJ4SbjqDTdQw==", -1194035126)
                  );
                  this.requestRequeue();
               }
            } else {
               q.printMessage(S.d("2v58UlgbtvlD43UchS6gqz/fzu/gGF+qSNY=", -148815199) + this.joinCount + S.d("D39RDcseT2PmG/DLL9/vT4PbHtCEZg==", -149763664));
            }
         }

         this.joinCount = 0;
      }

      if (this.quitCount > 0 && var1 - this.lastQuitTs >= 50000000L) {
         if (this.quitCount > 1) {
            q.printMessage(S.d("tkSCkIl1psl2hj8AmcOhuAn2g0KTIN46QaA=", 1807823728) + this.quitCount + S.d("C2wXtR/vfUKFQBR2quQLJw==", 1166744116));
         }

         this.quitCount = 0;
      }
   }

   private void handleJoinLine(String var1, String var2) {
      String var3 = C_49122968.m_43649046(var1).trim();
      Matcher var4 = JOIN.matcher(var3);
      if (var4.matches()) {
         if (var1.contains(S.d("6YKl/Q==", -869298519))) {
            this.lastJoinTs = System.nanoTime();
            this.joinCount++;
         } else {
            String var5 = var4.group(1) != null ? var4.group(1) : (var4.group(2) != null ? var4.group(2) : var4.group(3));

            int var6;
            try {
               var6 = Integer.parseInt(var5);
            } catch (NumberFormatException var8) {
               return;
            }

            if (var6 >= 4 + this.mod.dodgeThreshold()) {
               q.printMessage(S.d("FtHVEJbSGdQxmowz+X/gX53uN8wEEKaR/InhdQXSYuhCN6siCZN2Y6vIhYy6+CGi3OsCk3Zy6wvgEg==", 724915048));
               this.requestRequeue();
            }
         }
      }
   }

   private void handleQuitLine(String var1) {
      String var2 = C_49122968.m_43649046(var1).trim();
      if (QUIT.matcher(var2).matches()) {
         this.lastQuitTs = System.nanoTime();
         this.quitCount++;
      }
   }

   private void requestRequeue() {
      this.triggerAt = System.currentTimeMillis() + 500L;
   }

   boolean shouldTriggerRequeue() {
      return this.shouldTriggerRequeue;
   }

   void resetTrigger() {
      this.shouldTriggerRequeue = false;
   }
}
