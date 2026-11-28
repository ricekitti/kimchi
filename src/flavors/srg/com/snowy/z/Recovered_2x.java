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
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.ResourceLocation;

public final class Recovered_2x {
   public static final String CAT = S.d("OkJKEjTIlepFJt68gzSkqVGuv1g=", -876482674);
   private static final long QUEUE_INTERVAL_MS = 5000L;
   private static final long MIN_SEND_GAP_MS = 1500L;
   private static final long QUEUE_REPLY_WINDOW_MS = 3000L;
   private final Property enabled;
   private final Property queueIgn;
   private final Property debug;
   private final Property redirect;
   private static Recovered_2x instance;
   private static boolean redirecting;
   private long nextQueueCheckAt;
   private long queueSentAt;
   private boolean awaitingQueueReply;
   private String currentTarget = "";
   private int rotateIndex;
   private final Set<String> alerted = new HashSet<>();

   public Recovered_2x(Configuration var1) {
      this.enabled = var1.get(
         S.d("ZDaeFK2/V+UNX+/IhjTj0l4g1o4=", 2109232301),
         S.d("DvvUe9a9Tm91bL6uoy0=", -658213963),
         false,
         S.d(
            "ttNHAjz0y/787HaOeA7SikfLqN9baPFG0zPU8QaSz1rDB8wVzZj10MyPccqsNeuImL8iluUb+4roJDLdU74Hoq2Sw9CUAPG7Nl8qvGHhm899cT49CRI4Rtdv3IjK0qNGdvmUvtROHHNvozl/lpIw+3METwnUZYsf4cH3kS++GZMqD0/FblmSLm2UB15H+jYBv+FtufY36nyv6XXj/J2pO3WikOQ=",
            1364476315
         )
      );
      this.queueIgn = var1.get(
         S.d("77RObRWrxiUh0r+IHjcjayoTvUU=", 390742886),
         S.d("XVbjV4k/tvUDPPpvVMot+cf+", 786148259),
         "",
         S.d(
            "2bLUYlmkaYZrI+U3mpKdv1l0dostexQCaUswsUwOQ1Zs0NVJ5eR5qqjz19u+u6q3Hea1NNlHTUE7U7DbBpo58VV+JyvqfBU68hY+4uDs3I0hqNXQDBKm96T72ftSVaUG6iREgXfbE7bU6YB8cF+EX6eOwwzpRC7SkefBEQ21jTlUUHyv833iBNIR1DsNew==",
            -195047575
         )
      );
      this.debug = var1.get(
         S.d("qfkPMMnEHQ/fr9Orn9nHhBdyUWI=", 1167596465),
         S.d("5R6JK/hnVGHX9w==", 422921140),
         false,
         S.d(
            "ebTRKuDTINj6ctUw6hsV7TDVZWUhqXFmG1yRkEoHRuVv/ynTtGvYVWGynv66z8SB0pQ0HzATTmZT8zntQCEMhnqGfP6NDZEoluBoXGvokIIa/2M6emNUl1nOR7RggN6kRhT3fPYKXtf80lz7dS7UftTTtJOHUqxwva7qxmq/rBvwjGbObCWWlQ==",
            -613814269
         )
      );
      this.redirect = var1.get(
         S.d("9UDha0u5AoeibNEmwvVPFMV0OSI=", 115574297),
         S.d("LQzeLPFTLcgpzrj6jR4/Fv09fms=", -1746035456),
         true,
         S.d(
            "ZlyDBFJZmZ5fJT5wrOfNnvFZ8vECemguk43i1iSpHUHG/3kTC3R00m/K7mRVVPPo1KXZWvKkdA7u4bCiE3hOyoeDQQAWFt52egIZZtx5lOP6Px730nnO5qiZ/ahvJ57ZW87yfIObluOVrmQiEtVhEUouPcX4VX9b0XE3R3YL+82Rs7RfDPe7rW+CYa5s0T8wNr3CBV8CHbNRykuHwRcnvMSuuhRKyF8Ph89igex/0WU=",
            -322591359
         )
      );
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("1xnHuxi4LNImNYmCsN6VbRp7vPs=", -1977099377));
      Property var3 = var2.get(S.d("5+o5HtdImOBwSPvBavaFzTOGfb4+1w==", -47440966));
      if (var3 != null) {
         this.enabled.set(this.enabled.getBoolean() && var3.getBoolean());
         var2.remove(S.d("XAgR22BisAwrG5hfj4K0pR9XsKIN6g==", 372242444));
      }

      var2.remove(S.d("Y/i4NMrA4jc3I6emaR3iFyFakYw6lPkpNORHoUoP2C8=", -1929340469));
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
      Recovered_2x var1 = instance;
      if (var1 != null && !redirecting && var0 != null) {
         if (var1.enabled.getBoolean() && var1.redirect.getBoolean() && q.bedwarsStatus() == 2) {
            String var2 = var0.trim();
            if (var2.isEmpty()) {
               return null;
            } else if (var2.equalsIgnoreCase(S.d("/8YzckA7", 1740361031)) || var2.regionMatches(true, 0, S.d("yxg/6e2BPu8=", -295949796), 0, 4)) {
               return var2.substring(3).trim();
            } else {
               return var0.startsWith(S.d("2dU=", 223586610)) ? null : S.d("3agmCSFIirw=", 1673320704) + var0;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void sendRedirected(String var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g != null) {
         redirecting = true;

         try {
            var1.field_71439_g.func_71165_d(var0);
         } finally {
            redirecting = false;
         }
      }
   }

   private List<String> targets() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.queueIgn.getString().split(S.d("oPk=", -437914321))) {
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
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null && var2.field_71441_e != null) {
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
                     var2.field_71439_g.func_71165_d(S.d("bjcszg9N32IbAPzoUemSXcX05Gxjb+kM", 784931679) + var6);
                     this.currentTarget = var6;
                     this.queueSentAt = var3;
                     this.awaitingQueueReply = true;
                     this.nextQueueCheckAt = var3 + Math.max(1500L, 5000L / var5.size());
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("CPq12Z2H+56b6dCt7anaOpskKw7Sbg==", -2103045616),
                           S.d("N4ywo0L7O7klZ0YJ4mePJRMG3HCWFSB8a9JKBYbYCnjZksdHVvUXrwBo", -947673969) + var6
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
         String var2 = var1.message.func_150260_c().trim();
         if (!var2.contains(S.d("RviWww==", 1210644564)) && System.currentTimeMillis() - this.queueSentAt <= 3000L) {
            boolean var3 = !this.debug.getBoolean();
            if (var2.contains(S.d("yHIk+88WNzUzYbFKNzljHcXn6l3W75j2OFKNuHkrGsveEDeB3hX7uch6PgTfrA==", 1658099621))) {
               if (var3) {
                  var1.setCanceled(true);
               }

               this.awaitingQueueReply = false;
            } else {
               if (var2.startsWith(S.d("LP41pjHQpHAztYYUppy5HA==", -857675996))
                  || var2.contains(S.d("+cdGiEPFlfl2EtkIYPouM+w20zZ+yq1sitA5d5aL5h+J98doxEKWhiBY8+FP8HtYualr+j92K5/G4LYlw+woUHFfPsg1Ew==", -393753156))) {
                  if (var3) {
                     var1.setCanceled(true);
                  }

                  this.awaitingQueueReply = false;
                  this.alerted.add(this.currentTarget.toLowerCase(Locale.ROOT));
                  Conditions.message(
                     S.d("NHi+Ta79QkKMKkYv6exn33ejhWIdRA==", -1668656879),
                     S.d("uzTiSQ==", -167601656) + this.currentTarget + S.d("/cAIjPjzCiR9TUxaRdEDTkoOypmHJCje1QPturHnCeMkHju58r33Eg==", 139744179)
                  );
                  Minecraft var4 = Minecraft.func_71410_x();
                  if (var4.field_71439_g != null) {
                     var4.func_147118_V()
                        .func_147682_a(PositionedSoundRecord.func_147674_a(new ResourceLocation(S.d("OyAGPCP9c+Ev12uUXaf5IvZZogw=", -251275853)), 1.0F));
                  }
               }
            }
         }
      }
   }
}
