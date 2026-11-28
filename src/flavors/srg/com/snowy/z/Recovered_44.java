package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.EnumChatFormatting;

final class Recovered_44 {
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
         "wqLPVR8peCHnrz3virFp4TuI5oVrcyByhjFb6JJKh5b72dP3WL0K6fs8bEhY9crUobXQ5Q7AR1yM7E3HF/FQ8Z9ietD3CCoGo6G4h2bk/UfQdHVSb43DjiH+uscpYPOu+IwD5XEopo/WW4CM8xxlzVAqhgFvIsm4fVHU+0fccvkvoEHUCGiZcRpe8BWJtA1Kj7/PLJVAdkTquA==",
         2137236546
      )
   );
   private static final Pattern QUIT = Pattern.compile(
      S.d(
         "nTyEe5/Ins4ccZEL2UsqiJ8wUYOgTXXlrBxIe0DFb8R4EYw/ksM741AO0mQLQQTwX/zkuygSP+XceF/UccWzhYxjcQuM0Cs4smrWrBPM2YU8Z7pxYSf402nTZZNv2SZoXxrwgVWkzLP+wOI0Q6R5P2IlVg1ts6QQ",
         1842036930
      )
   );

   Recovered_44(q var1) {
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
         String var2 = var1.message.func_150254_d();
         String var3 = var1.message.func_150260_c();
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
                     S.d("ABjH7z4NwgbKlP0LNhhC2Ak3ePRULxQyj1A=", 1904900882)
                        + this.joinCount
                        + S.d("XXwav7YZ6PY3Maoj+zLzk0Upy9nWoVv1pCr8XRdMZ99navcKbp41CApi", 787233204)
                        + this.partiesSeen
                        + S.d("s9ExGEQY5HlQAQMv", -780209200)
                  );
               } else {
                  q.printMessage(
                     S.d("LteMsL4mRKAzI3gxJv8NDavPGSUmm9mImrs=", -1910658772)
                        + this.joinCount
                        + S.d("iJHKOhfZrZaITCNeSAXjlt/bqdfZT2KkYJa86qkcsorf2xfN80XyEmbVErVK2A==", 1341111265)
                  );
                  this.requestRequeue();
               }
            } else {
               q.printMessage(S.d("hGIs/eNY3frs5iA4i6/l95H8Jr0NPEwfhhg=", -1577355721) + this.joinCount + S.d("Raw4lPo/OHmiWhoFEB0n0Z1oiCqZ+A==", -1073556492));
            }
         }

         this.joinCount = 0;
      }

      if (this.quitCount > 0 && var1 - this.lastQuitTs >= 50000000L) {
         if (this.quitCount > 1) {
            q.printMessage(S.d("xrLAQwUMvSh7aVXJC479j1XbKaZYL69SRAI=", -1492339768) + this.quitCount + S.d("L+HSzUL8YA5WmctRY/77Hw==", 364553397));
         }

         this.quitCount = 0;
      }
   }

   private void handleJoinLine(String var1, String var2) {
      String var3 = EnumChatFormatting.func_110646_a(var1).trim();
      Matcher var4 = JOIN.matcher(var3);
      if (var4.matches()) {
         if (var1.contains(S.d("EjkxNQ==", -1659900353))) {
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
               q.printMessage(S.d("CwhMFsoHz0e62F91bOFQ97V27bKAPUo9sOKydymrW5RskCK5ab9R59X91ybAsZpnWveroq6nDL5p0A==", 347159741));
               this.requestRequeue();
            }
         }
      }
   }

   private void handleQuitLine(String var1) {
      String var2 = EnumChatFormatting.func_110646_a(var1).trim();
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
