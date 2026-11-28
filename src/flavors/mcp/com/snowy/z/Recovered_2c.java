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

public final class Recovered_2c {
   public static final String CAT = S.d("2roldeqoiacPgy7kVtPb5r6bkSs=", 42307443);
   private static final long QUEUE_INTERVAL_MS = 5000L;
   private static final long MIN_SEND_GAP_MS = 1500L;
   private static final long QUEUE_REPLY_WINDOW_MS = 3000L;
   private final Property enabled;
   private final Property queueIgn;
   private final Property debug;
   private final Property redirect;
   private static Recovered_2c instance;
   private static boolean redirecting;
   private long nextQueueCheckAt;
   private long queueSentAt;
   private boolean awaitingQueueReply;
   private String currentTarget = "";
   private int rotateIndex;
   private final Set<String> alerted = new HashSet<>();

   public Recovered_2c(Configuration var1) {
      this.enabled = var1.get(
         S.d("pqypJw92753GOyJaCM8vMFhPumE=", 1802464116),
         S.d("9BJEOI6XmZU5Yotu8qE=", 616282520),
         false,
         S.d(
            "24ceOMAKCvD9uSs6g2q8ZmK1PQNotCc7FPIj11YupH0c+YG9y+/5atVdrmC02ZWYZ7bXZEmpFiVRXuraqk+qOuvwzgVXuN0F5yXUyKuoli/VE9hS4TpHrGyq2RKDMmt1rWvmbOcTeWVYP64Oompxd7nuTlsCs8VYfBEsy2b5mURQBNjiC1roOaDx/E2UW/FQL3ZvfM4q9qHpPkiKfUrTJEOePJk=",
            521804471
         )
      );
      this.queueIgn = var1.get(
         S.d("qvBDdZBrAk3PQxGyuQ8120ZQj6U=", -1041162159),
         S.d("DhEI8nxxEnYSKwC+Ta08+Kae", -1179506519),
         "",
         S.d(
            "xR/c0GUzWMm4V4ZCf8X83OyCWY/5GrYQTtZv18vK5hjdWHb4lDasZQqIdfw/TRIj+YZyoFSUiRfC2dSOuSHbTnA++bmNKDG5cbnWG5aPjmpqZeRI7fmRN7+rioP3tqyRoJOJripugogKuTvx/rwwKG21/HmaV0V3cFh81IlEI72SzsOcJODD4oWyZiLb5Q==",
            -799956891
         )
      );
      this.debug = var1.get(
         S.d("l//UMjI12mInDae6VDBg28LlM5c=", -574991231),
         S.d("3t09khpjzDlq4Q==", 367024768),
         false,
         S.d(
            "tUKchWr3HYSu8H3glaseNAjdHgZwBUF/h7LlnJjgwMTjNSNsIZ9tkUy4pjJepcogtK4rJqeZfGtq5V9rkksqZDLwpxqtgpxYKJx2FzTJTnVf6xSLnQv1vvRago61Sb9gs8BVPVOgea+R+q1hJO+RyOTm9i54sQrxpLGmHIfozLXS5ab7SeU6sg==",
            1686052934
         )
      );
      this.redirect = var1.get(
         S.d("W4fkl/oU8xtXQGYuZNgnYEOUEe8=", 1189710002),
         S.d("AZi6hxqAL39Ejm3tKX2dowW35IA=", -1910265932),
         true,
         S.d(
            "b1yLzmevLslvstc+EKYqKA50q2mJwNGcw9YpVnsHzDVw6Ham6dqsR/IGFiT5NItn0nO4d6USh7K9zRqUlUuaAAgtqxS1pl+R9xkNOG2MvA4BzFtFqINBrcNDnGniIlcLGLwVVA0VQyclPAY7MT5eXJY3XQidSqlLVZIliOSVG75SBj+37lACOwOL/EMK6ux4DtumHk0NW4Y6AA7rh5FwWMvL7fZlFEZVfJ0FBq1XMKw=",
            661546351
         )
      );
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("sOGF7vyBjtGghKbPrNucROs1+GQ=", 128351790));
      Property var3 = var2.get(S.d("Tr4XAs0p8DDPzpu1M61FoDkqlfHtsg==", -694645212));
      if (var3 != null) {
         this.enabled.set(this.enabled.getBoolean() && var3.getBoolean());
         var2.remove(S.d("zyAuQbOqUsCfu6Ir46RcwvQcboBkKA==", -1589088260));
      }

      var2.remove(S.d("bFqJjtGQ8zisY7sPoYXacxOKG/ScrscKv047+JT5Jlw=", 66293379));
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
      Recovered_2c var1 = instance;
      if (var1 != null && !redirecting && var0 != null) {
         if (var1.enabled.getBoolean() && var1.redirect.getBoolean() && Recovered_3t.bedwarsStatus() == 2) {
            String var2 = var0.trim();
            if (var2.isEmpty()) {
               return null;
            } else if (var2.equalsIgnoreCase(S.d("F9GdK3H3", 475661099)) || var2.regionMatches(true, 0, S.d("csDkVZBw468=", -1453073213), 0, 4)) {
               return var2.substring(3).trim();
            } else {
               return var0.startsWith(S.d("GqY=", 1225404100)) ? null : S.d("Fk5BSwFcapw=", 1025162327) + var0;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void sendRedirected(String var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer != null) {
         redirecting = true;

         try {
            var1.thePlayer.sendChatMessage(var0);
         } finally {
            redirecting = false;
         }
      }
   }

   private List<String> targets() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.queueIgn.getString().split(S.d("kqY=", 1395884853))) {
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
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null && var2.theWorld != null) {
            long var3 = System.currentTimeMillis();
            if (Recovered_3t.bedwarsStatus() != 2) {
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
                     var2.thePlayer.sendChatMessage(S.d("Di93ojtJFC5QYw+PZ+d4JAxsSx4QG7zN", 1311083504) + var6);
                     this.currentTarget = var6;
                     this.queueSentAt = var3;
                     this.awaitingQueueReply = true;
                     this.nextQueueCheckAt = var3 + Math.max(1500L, 5000L / var5.size());
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("6HWVHwUmcg/2QhbICQ0RnES6d5gx5w==", -816710368),
                           S.d("y/eTBzVy7uIXuOqkJ9krR3q1LUj24FnUUkeJO5lkgmUI6ZJflZj+61Lr", -1429420851) + var6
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
         String var2 = var1.message.getUnformattedText().trim();
         if (!var2.contains(S.d("Ange3g==", 1194230771)) && System.currentTimeMillis() - this.queueSentAt <= 3000L) {
            boolean var3 = !this.debug.getBoolean();
            if (var2.contains(S.d("Z3ShgHzMHvZBEaGuy6rOepIUQGsAxoYmjv0nGiDKAEaZNrnNR5y4tDeQAmvECA==", -890260330))) {
               if (var3) {
                  var1.setCanceled(true);
               }

               this.awaitingQueueReply = false;
            } else {
               if (var2.startsWith(S.d("IlgPBsAsMXXnFUTJk4i+cg==", 2340845))
                  || var2.contains(S.d("1OqSH2ZRpTQORpNgxugx1lgy74Nd8Jx2jUshp1z2sFhwvr9Av94gvKFMNWx0QYLJdOIXT4r4uMFGbSCi1O27A1W7FH37GQ==", -1204645787))) {
                  if (var3) {
                     var1.setCanceled(true);
                  }

                  this.awaitingQueueReply = false;
                  this.alerted.add(this.currentTarget.toLowerCase(Locale.ROOT));
                  Conditions.message(
                     S.d("5xJk5Gs6aCArqQbf7pHuU2Ghj60jSA==", -1665220735),
                     S.d("/XWgnA==", -1748093280) + this.currentTarget + S.d("XarLL80SXvTw/6YgJsC/GD7jH1f/zH5CN1UadDF9t9uw0XdOoL9Kcg==", -1535817162)
                  );
                  Minecraft var4 = Minecraft.getMinecraft();
                  if (var4.thePlayer != null) {
                     var4.getSoundHandler()
                        .playSound(PositionedSoundRecord.create(new ResourceLocation(S.d("PJmqDdcfAPSdhuotPW+ahA5O7Jk=", 1785044689)), 1.0F));
                  }
               }
            }
         }
      }
   }
}
