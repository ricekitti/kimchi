package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.EnumChatFormatting;

final class Recovered_3u {
   private static final long GROUP_NANOS = 50000000L;
   private final Recovered_3t mod;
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
         "5uS5SnR4bfih8ovxNLVBgJNnf0lDmA9K/vE1zJvQkohxCdLiS5gWvazhmNdWrao331ZhyTSyRQ/pr/KeXIxMu7oK87xqBYArloraQE4/vx/EpH+aZ+7B0AFuWa8V4QjaQuMOY0tKQMRj36WfdGJZA1GIGe3Hh5iDScNUVlxLtwByZ85mtW40CKJTcNEDSFiSIy65erJRx5uatA==",
         -572775727
      )
   );
   private static final Pattern QUIT = Pattern.compile(
      S.d(
         "b7h2+JTK0hynsWZ5/BmONC/7EQvf3g17JoNHLdxtTMq10q2785MmtaVOSYFe1wcuLXgyU+VX0Jhuzr0cyBZvi2DInKIDhJwf460gLNigXDX3bKA9ZUYD+uSLmv1m+03xE7IM1fH68YuBdtTRbWA0TqzTelXzBlEP",
         -33775923
      )
   );

   Recovered_3u(Recovered_3t var1) {
      this.mod = var1;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (!this.mod.isEnabled()) {
         this.triggerAt = 0L;
         this.partiesSeen = 0;
      } else {
         if (Recovered_3t.bedwarsStatus() != 2) {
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
      if (this.mod.isEnabled() && Recovered_3t.bedwarsStatus() == 2) {
         String var2 = var1.message.getFormattedText();
         String var3 = var1.message.getUnformattedText();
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
                  Recovered_3t.printMessage(
                     S.d("cCDuJfOZah5gjmwLPjXNlBCpGCKFT0qp1wM=", 38645492)
                        + this.joinCount
                        + S.d("+50hGzdoAyamGKrfgks8eEQoOU1xucumTCYejjNoVztfTZRn0797zWr6", -864308446)
                        + this.partiesSeen
                        + S.d("ou0et7S3ybDpIYdp", -527308837)
                  );
               } else {
                  Recovered_3t.printMessage(
                     S.d("6bJ+D4OWR6cVRgiXaoSR/KjkgCcIQPFOmB0=", 52745748)
                        + this.joinCount
                        + S.d("E8TKp9YKOgvsjJcYw9gwhKHPEnSG4oGxC8ecoxk67lr8saGHA/dTfU/340v80A==", 1837889854)
                  );
                  this.requestRequeue();
               }
            } else {
               Recovered_3t.printMessage(
                  S.d("qpf/GESmMAYWryFg0v9o+8D1Ykp5uNXGBNs=", -232939659) + this.joinCount + S.d("ogjpj2Db1aJwQCEecKQieruMVvf9BA==", -1742275294)
               );
            }
         }

         this.joinCount = 0;
      }

      if (this.quitCount > 0 && var1 - this.lastQuitTs >= 50000000L) {
         if (this.quitCount > 1) {
            Recovered_3t.printMessage(S.d("SyAdZKEWNgCaWixcb+jxAOfWXGaOQcTxrrY=", 1325893414) + this.quitCount + S.d("UYK8Af8bo35KLMUX4wTgnA==", -1459989041));
         }

         this.quitCount = 0;
      }
   }

   private void handleJoinLine(String var1, String var2) {
      String var3 = EnumChatFormatting.getTextWithoutFormattingCodes(var1).trim();
      Matcher var4 = JOIN.matcher(var3);
      if (var4.matches()) {
         if (var1.contains(S.d("XG392g==", 1268080751))) {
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
               Recovered_3t.printMessage(S.d("q3Ji+tIilt80B/sHcPz+HNWj26pyVf3apsqV0DD/fRsOZFg3z+VwSHUASSXhz5w2bmNvDsCjv7SsNQ==", -1547900661));
               this.requestRequeue();
            }
         }
      }
   }

   private void handleQuitLine(String var1) {
      String var2 = EnumChatFormatting.getTextWithoutFormattingCodes(var1).trim();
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
