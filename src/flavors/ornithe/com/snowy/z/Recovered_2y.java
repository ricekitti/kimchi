package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_70106630;

public final class Recovered_2y {
   public static final String CAT = S.d("oxMk/sIOfShH+C6sW8w6lv2QSM8=", 1370277003);
   private static final long QUEUE_INTERVAL_MS = 5000L;
   private static final long MIN_SEND_GAP_MS = 1500L;
   private static final long QUEUE_REPLY_WINDOW_MS = 3000L;
   private final Property enabled;
   private final Property queueIgn;
   private final Property debug;
   private final Property redirect;
   private static Recovered_2y instance;
   private static boolean redirecting;
   private long nextQueueCheckAt;
   private long queueSentAt;
   private boolean awaitingQueueReply;
   private String currentTarget = "";
   private int rotateIndex;
   private final Set<String> alerted = new HashSet<>();

   public Recovered_2y(Configuration var1) {
      this.enabled = var1.get(
         S.d("AtC+tLCwcVGWXELsrdaSPdSzFEI=", -1131065418),
         S.d("S1nJtHUZnu2cSjWgkiY=", -946266642),
         false,
         S.d(
            "Q7Sq2HdQpWNY9JVk2BrBjR4MiscF2/79QBR6sbNTDjFvgF2cZOIc2ikGBID2tYJKvCN5AxAKZEKDr/Gft2GNQxu03Ft71qnc0EQhzu7uqMNoGROWd0n7oAnpKvaq52K9nqNNvsU6ovdYnPya4yoIRAkGMiCde6WNUjl2Ku4GMwhv3U38y6q1wZOFZh6TnTg0n/hoEsnEaatl+5kaIG9zZOFzV1U=",
            1254556223
         )
      );
      this.queueIgn = var1.get(
         S.d("Y/bN8zyZkChCfXb/btleXKLCMik=", 751464740),
         S.d("1NiT3aZko4Jq4p56jPjf/6pH", -456076814),
         "",
         S.d(
            "tvMIJa8j7i4MfAhTNoi9TBwNzUzryRGUF4EMVbPwo1XHHPsQoQ+TLK/I78JCEzhHUOId2B7Pso84tIvxBvKAupLxq9v107idBsZB1haLJXr4vqidyX1hDXuJ9WnBnj3HN+eMxn1aWbhNCGa+6DjztsAwZJhdZbRWYdHGmjScsdjGxDF0yuUXYvbVmgDE4A==",
            668378876
         )
      );
      this.debug = var1.get(
         S.d("8i9u3VxVc0aLBEtrHuxDCfDmli4=", -1737024108),
         S.d("KtYBmKzq1xrRkw==", 318864756),
         false,
         S.d(
            "9dnV1/pP7KBZ5bRNiNXyWrWgnxdiNuLRsyhTmsbkcKOYKabvrgzty35Pb4WjDqH31Pr0/ThMVTSfbEmTEopnwJUIW9akPVgvOgpyUVh3J8afKNmVEY0Cc0A6T7MjUTO9GsZsjX3MtdFjr9Mfq3p9c53Md4B29rQb/L4OZBfETSzkwn680/D05w==",
            2126855817
         )
      );
      this.redirect = var1.get(
         S.d("WmvqgxA15Cuqbh851XcNY00isws=", -775506093),
         S.d("Yg5mToF6KShwEyiwkruehJtEyWQ=", 1085596001),
         true,
         S.d(
            "MaehRtvls+YW+CRxCTrBv4T2ERJe3vMatCVvOXtlqpzSObEcctHzCu7qMK2jGlZz9nFiOOnTt7GI20HB/E8uIXl6uCgF19kW7GXeP04LSaVNn5rr/jOYwZBbqY8P4ZT51Bn/X+wblXkeKKY+VCwJ1m4BFVuuZ+psvi9MTRuq4PEUy7/mQNzkU6/ykSKND+/r6h/75NIcoJAASBAqZVuW/KtTHFLuaGbFn1OA9TVjqH8=",
            1643997176
         )
      );
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("/vhHmxOm5JkBe185QdbwBiBv9/4=", 1733501915));
      Property var3 = var2.get(S.d("Y2uVhHIkjZoKVcRXVHmeYXy2WC0nHA==", -1755038566));
      if (var3 != null) {
         this.enabled.set(this.enabled.getBoolean() && var3.getBoolean());
         var2.remove(S.d("4wS7S6nguJ1z7clIokeI7hW+CXKHvQ==", -1190007136));
      }

      var2.remove(S.d("yTpvUTDkjiejpeGIqb5+W8MyjeqDqMzx8ZR4qb5lPTI=", 830721937));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property queueIgnProp() {
      return this.queueIgn;
   }

   public Property debugProp() {
      return this.debug;
   }

   public Property redirectProp() {
      return this.redirect;
   }

   public static String redirectChat(String var0) {
      Recovered_2y var1 = instance;
      if (var1 != null && !redirecting && var0 != null) {
         if (var1.enabled.getBoolean() && var1.redirect.getBoolean() && q.bedwarsStatus() == 2) {
            String var2 = var0.trim();
            if (var2.isEmpty()) {
               return null;
            } else if (var2.equalsIgnoreCase(S.d("jCh7UOAs", 1618140717)) || var2.regionMatches(true, 0, S.d("XelPPWwysAY=", 362792601), 0, 4)) {
               return var2.substring(3).trim();
            } else {
               return var0.startsWith(S.d("v0I=", -1025094187)) ? null : S.d("Gj6o7DtDC3k=", 403106619) + var0;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void sendRedirected(String var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 != null) {
         redirecting = true;

         try {
            var1.f_28396371.m_83442988(var0);
         } finally {
            redirecting = false;
         }
      }
   }

   private List<String> targets() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.queueIgn.getString().split(S.d("Xik=", -331315011))) {
         String var6 = var5.trim();
         if (!var6.isEmpty()) {
            var1.add(var6);
         }
      }

      return var1;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null && var2.f_26407825 != null) {
            long var3 = System.currentTimeMillis();
            if (q.bedwarsStatus() != 2) {
               this.alerted.clear();
               this.awaitingQueueReply = false;
               this.nextQueueCheckAt = 0L;
               this.rotateIndex = 0;
            } else if (this.enabled.getBoolean() && var3 >= this.nextQueueCheckAt) {
               List var5 = this.targets();
               if (!var5.isEmpty()) {
                  String var6 = null;

                  for (int var7 = 0; var7 < var5.size(); var7++) {
                     String var8 = (String)var5.get((this.rotateIndex + var7) % var5.size());
                     if (!this.alerted.contains(var8.toLowerCase(Locale.ROOT))) {
                        var6 = var8;
                        this.rotateIndex = (this.rotateIndex + var7 + 1) % var5.size();
                        break;
                     }
                  }

                  if (var6 != null) {
                     var2.f_28396371.m_83442988(S.d("EBtlDxG9gkX8ovGKdqJGJtp7smgP8vcM", 1232938167) + var6);
                     this.currentTarget = var6;
                     this.queueSentAt = var3;
                     this.awaitingQueueReply = true;
                     this.nextQueueCheckAt = var3 + Math.max(1500L, 5000L / var5.size());
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("BJbd4SIXxaCn8NZFjYmGh03DHr9csA==", 841029694),
                           S.d("W9p7B1dx7EI765KyGXXvJsj/KRpY2SHB5LZykRB1GtLIJ21ZCWKPT5dI", 1567771945) + var6
                        );
                     }
                  }
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (var1.type != 2 && var1.message != null && this.awaitingQueueReply) {
         String var2 = var1.message.m_30058393().trim();
         if (!var2.contains(S.d("OVt4fw==", 44919830)) && System.currentTimeMillis() - this.queueSentAt <= 3000L) {
            boolean var3 = !this.debug.getBoolean();
            if (var2.contains(S.d("MvvXstBm1n4844OxLGs4nKVJ0UA+lfd3AzIfl9xvW8Q7TuWK+LDaBN0hvTlG6w==", -483469379))) {
               if (var3) {
                  var1.setCanceled(true);
               }

               this.awaitingQueueReply = false;
            } else {
               if (var2.startsWith(S.d("y+9j7C8rOQEzot1zm1OBew==", -790757304))
                  || var2.contains(S.d("3pVYjwjNeN72Wg07QznMD7uHPgGsfxFvUhodiAk1lGwe5WB6pmooL/QLsDmoWij4SwyCWacMm/ULYKr3iiOUkD//j06kKw==", -1654770643))) {
                  if (var3) {
                     var1.setCanceled(true);
                  }

                  this.awaitingQueueReply = false;
                  this.alerted.add(this.currentTarget.toLowerCase(Locale.ROOT));
                  Conditions.message(
                     S.d("5tWVzrNv/JT81qEM1pSUv4GbrcfctQ==", -56001115),
                     S.d("7Kdcnw==", -1546626080) + this.currentTarget + S.d("40s90AJtb+PK2ms8Qcx/cBWODXszTJQfCyxtRfSx8wtaAnuQ6cVZ1A==", 1508273477)
                  );
                  Minecraft var4 = Minecraft.m_20213497();
                  if (var4.f_28396371 != null) {
                     var4.m_08508000().m_76360080(C_70106630.m_45291123(new C_22168528(S.d("FMqGskusgr+j3neKC+zsHsaWIbA=", 282857309)), 1.0F));
                  }
               }
            }
         }
      }
   }
}
