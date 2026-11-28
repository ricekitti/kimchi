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

public final class Recovered_2w {
   public static final String CAT = S.d("gS3VkfHHL7AHj/p/5oUbYHpeGJg=", -425998629);
   private static final long QUEUE_INTERVAL_MS = 5000L;
   private static final long MIN_SEND_GAP_MS = 1500L;
   private static final long QUEUE_REPLY_WINDOW_MS = 3000L;
   private final Property enabled;
   private final Property queueIgn;
   private final Property debug;
   private final Property redirect;
   private static Recovered_2w instance;
   private static boolean redirecting;
   private long nextQueueCheckAt;
   private long queueSentAt;
   private boolean awaitingQueueReply;
   private String currentTarget = "";
   private int rotateIndex;
   private final Set<String> alerted = new HashSet<>();

   public Recovered_2w(Configuration var1) {
      this.enabled = var1.get(
         S.d("jdOO1C7BpjH/OgUr9nYG4TzEPFY=", -1576225500),
         S.d("5Ad0LiCNv8DfpYbmMTI=", 2029948322),
         false,
         S.d(
            "ZTGRGDMyRZWNIChE40qU2qhtx1q8BUio75RI49bwA44r51903/Q1PXA9TI+owpEM/Qb4jnRu+HSqj3JVgYw2T5WrOn1kmoE2LjZsD84UvUGArUMbdrMLwTvBoUYKUUmvex7uHrPBZdmO7ClFclDcFvl8Vw5agSMfxplMicdM+gNGFRXlnaTH+g5bXt2g3SnWbJ0UPS9ZwZ9CxCIHPRSewrkqn90=",
            852857925
         )
      );
      this.queueIgn = var1.get(
         S.d("xxH4xzxPxkpFj5VIBmKJFZgiHnw=", -82421077),
         S.d("OfRt+oOFvLZnCrBvU+H2K0ZY", 2045570225),
         "",
         S.d(
            "beyLOzg6ohCOJQQ+ejr7T2zqNu02R0XNFkj2vSx5mZJDEQI/2b+Y+bkV90mr2lzw1C0e0m14+2Vs2bts7agpC4cRbgDNlN71xHjsW5T0z4Kfb2rGTc9+e/Np46XgcD61C93c149zR1X+TaOf7om3uHH9NpnVoYfOO1+p1PQb4DjOQaZRFsvrZxA7RzLhlQ==",
            -1071319273
         )
      );
      this.debug = var1.get(
         S.d("FUAB/Jxlz66d0s3ELlfOls3FMTw=", -68524135),
         S.d("vJ70M3wm5Vxb+g==", 432258819),
         false,
         S.d(
            "wi/qU/A7IVodU+HMoGP5HENog52uzCwyTrE2y4Zp+mvjVRfzoeW1jaouMaJcjSCx+24vD+kGpR/cqzDRMSgHmG75og3r2tCMSvukiyW1y5ggonpOtp1A0Ni2FBtYnf4VO/fAxQw320nzkA8lZT6LB4P1+rwqxs8xKKCwSx9vFAHMzPHRiMrvUw==",
            -1550695793
         )
      );
      this.redirect = var1.get(
         S.d("LIXMgR0fMnUAHPGpHoND/IqiNoo=", 1307558465),
         S.d("36uWkBkIM3OIKmgLOY4LTMGV2/k=", -466163481),
         true,
         S.d(
            "JpTi74CYOAWPcg12mFgq8wMsnNSBCuwxNHjABuTgaCHlhITFm3IS6X+66EgaTIauKurjB/TMU74puu/Zxtf68Ahk+JkoQqzqutIbNjYv3J3dyPE/ttZ1O6bYnPREzoiUPHQZwSYoVrAM/d+FUoGAs/fUBslofcmGCftASZOgCxSyV/GNecTtNSM50x0Kl6QNETwNr8FY6djZE52J1QzP59mFmvPeMxSybUuB2tLYzQ8=",
            1531673560
         )
      );
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("jaK1JXpkjLRHZ7KCYjnpFjTLYmU=", 1679464496));
      Property var3 = var2.get(S.d("kC6csSA8rqUM5PMih+kdxfg2VX4Sfw==", -1737901802));
      if (var3 != null) {
         this.enabled.set(this.enabled.getBoolean() && var3.getBoolean());
         var2.remove(S.d("FtGIp5usWp6moMklL2hdWGdQZ1Wc9Q==", 748981226));
      }

      var2.remove(S.d("+iyzbSrovOtzBkbNc4YIVKLWcAwhdw1TOlwfbp4yJAc=", 1738112351));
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
      Recovered_2w var1 = instance;
      if (var1 != null && !redirecting && var0 != null) {
         if (var1.enabled.getBoolean() && var1.redirect.getBoolean() && p.bedwarsStatus() == 2) {
            String var2 = var0.trim();
            if (var2.isEmpty()) {
               return null;
            } else if (var2.equalsIgnoreCase(S.d("opdwPC8w", 1845570799)) || var2.regionMatches(true, 0, S.d("b3Cui6RDH9s=", -1034401044), 0, 4)) {
               return var2.substring(3).trim();
            } else {
               return var0.startsWith(S.d("16s=", 455826208)) ? null : S.d("1VnErLiMqpQ=", -673880573) + var0;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void sendRedirected(String var0) {
      ave var1 = ave.A();
      if (var1.h != null) {
         redirecting = true;

         try {
            var1.h.e(var0);
         } finally {
            redirecting = false;
         }
      }
   }

   private List<String> targets() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.queueIgn.getString().split(S.d("7dA=", 913878100))) {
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
         ave var2 = ave.A();
         if (var2.h != null && var2.f != null) {
            long var3 = System.currentTimeMillis();
            if (p.bedwarsStatus() != 2) {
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
                     var2.h.e(S.d("3bulbj3NeitPHwVKl6N9H2PBSp2Wp52K", -99305610) + var6);
                     this.currentTarget = var6;
                     this.queueSentAt = var3;
                     this.awaitingQueueReply = true;
                     this.nextQueueCheckAt = var3 + Math.max(1500L, 5000L / var5.size());
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("64CAfjKxeR5BEFdrH2zQFVMqM96fmg==", -1429177942),
                           S.d("1g3IbrDjve90X3vedhsRueJq6ybVto1jr+jbrf+m+uFyuQpBZFHvIX+h", 1151513717) + var6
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
         String var2 = var1.message.c().trim();
         if (!var2.contains(S.d("sOIVJA==", 459365527)) && System.currentTimeMillis() - this.queueSentAt <= 3000L) {
            boolean var3 = !this.debug.getBoolean();
            if (var2.contains(S.d("NeLp70ej24iVGXrAGuMrQ4O0HOtZoqqDT5e6kfM742nVK0RLVpyAj3i6n5tfRg==", 718828781))) {
               if (var3) {
                  var1.setCanceled(true);
               }

               this.awaitingQueueReply = false;
            } else {
               if (var2.startsWith(S.d("a5Qd/73Gho7JxmnWEP4GMA==", -51355786))
                  || var2.contains(S.d("4s04P8PbSuoBFnqXASSCCbCGVm3wgHucoFF15kpBaLIShpNXADSNcHJHI5kFfka6PJFgAH3XzAHrwxQcQfHn1bnK+paPTQ==", -571164921))) {
                  if (var3) {
                     var1.setCanceled(true);
                  }

                  this.awaitingQueueReply = false;
                  this.alerted.add(this.currentTarget.toLowerCase(Locale.ROOT));
                  Conditions.message(
                     S.d("BvqbJvA7774/lRV+SKvIZRUE9+S5vQ==", -1634389662),
                     S.d("1E/Bsw==", -642955891) + this.currentTarget + S.d("d3ZXwiWZXtfOEoxjEMkrXPWWFNu8UBOsJAZJ/AJLx5oIQOZJm/XQJg==", 2108568479)
                  );
                  ave var4 = ave.A();
                  if (var4.h != null) {
                     var4.W().a(bpf.a(new jy(S.d("q9eB4eGh3CYZQNRFCNfMugeC+rI=", 98426938)), 1.0F));
                  }
               }
            }
         }
      }
   }
}
