package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class Recovered_43 {
   private static final long GROUP_NANOS = 50000000L;
   private final p mod;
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
         "1zK6x3Nb5RCz3ooBxrnhy28GuAghoarg3V9r/LRZHsF/XoLLvxNvP9Hg62yk3Ywa+qFmyibdhVN8MlDXzckUoJEFX16Hve1d3VvpZywQZIIl4pK37HVYrMw5S3s9WCjI9zeIdO7nScG+JyFlMCGQ0wCdk9vzCJjVmCFYdypn4NfHgRF1nvfp9O0mYzBdWvxN7QIn9xBPaneZ3A==",
         -1215953008
      )
   );
   private static final Pattern QUIT = Pattern.compile(
      S.d(
         "sfFfcd0cUCh5Ayt0zSMgaWmp0r4ucBveaQqVcw8aubNWPb0hlkOi6E/b99gp5jAAmICBw6dZnfot6QVW9V33SUdJnwqzWtFuA4/jRJ43SlUSoYUgnYLndbzf9S3/C/9WIG8HcKEunI+doSZQlMBGPKoVQ7gtd5k7",
         -236630897
      )
   );

   Recovered_43(p var1) {
      this.mod = var1;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (!this.mod.isEnabled()) {
         this.triggerAt = 0L;
         this.partiesSeen = 0;
      } else {
         if (p.bedwarsStatus() != 2) {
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
      if (this.mod.isEnabled() && p.bedwarsStatus() == 2) {
         String var2 = var1.message.d();
         String var3 = var1.message.c();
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
                  p.printMessage(
                     S.d("sR3gQ4f2hIMwlPI7ZDp7b/l9lodzScvUZ10=", 509977600)
                        + this.joinCount
                        + S.d("9AFRRIDReSyWj2azgqAPSISd3rMoue9BX2w7XUyvuljqXjXA2fRGIZGr", 1921811364)
                        + this.partiesSeen
                        + S.d("PTqpCdiJaGiyeitW", 541246143)
                  );
               } else {
                  p.printMessage(
                     S.d("RusugqALDBH2xVCurUNSDSsKcm+GbJN0AV4=", -1438620915)
                        + this.joinCount
                        + S.d("APFM2mCwgqUWTWccYEnfEKXMj52DB15NE0npIaTG+ohUh5lII0g2eh9BaLGjZA==", 197705609)
                  );
                  this.requestRequeue();
               }
            } else {
               p.printMessage(S.d("iyqce25mbBSQ2ULQWgQmwWIzW7o9/bey01U=", 1694293724) + this.joinCount + S.d("sc530Fl0z8vRk1LbWWVV5sDN/BXv2g==", -1512913473));
            }
         }

         this.joinCount = 0;
      }

      if (this.quitCount > 0 && var1 - this.lastQuitTs >= 50000000L) {
         if (this.quitCount > 1) {
            p.printMessage(S.d("msZWVbvAx0Bakv+YQUUGleuBD37PUr+Vv4o=", 1607535428) + this.quitCount + S.d("kKdN7ozE1+dhIy254Jywsw==", 930863609));
         }

         this.quitCount = 0;
      }
   }

   private void handleJoinLine(String var1, String var2) {
      String var3 = a.a(var1).trim();
      Matcher var4 = JOIN.matcher(var3);
      if (var4.matches()) {
         if (var1.contains(S.d("MqoM3g==", 914216118))) {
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
               p.printMessage(S.d("GQKYnx3ka+kBH5fTlqSkmwcH6Wqb2sjtYTvuXrVgIkPXdhPM0nq0gNxQnH9puoGWgIG1HTe3yW7JdA==", 2112983983));
               this.requestRequeue();
            }
         }
      }
   }

   private void handleQuitLine(String var1) {
      String var2 = a.a(var1).trim();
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
