package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.z.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_36877109.C_29575995;

public final class PlaceWatch {
   public static final String CAT = S.d("zs+ybAfgNIrO+zZno6sOhmOXJkI=", 2094085260);
   private static final int WINDOW = 40;
   private static PlaceWatch instance;
   private final Property enabled;
   private final List<PlaceWatch.Placed> recent = new ArrayList<>();
   private final Queue<Object[]> answers = new ConcurrentLinkedQueue<>();
   private int ticks;
   private int missed;
   private long lastMessage;

   public PlaceWatch(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("5EfuVbnHvzEi4f8eDt9TzcpsC0Y=", -298460768),
         S.d("H6i09BRUT32e9XLiYhi/5V6a6PN9IfFlg53RDW7P/7M=", -327607851),
         true,
         S.d(
            "/85iioq1UyVtPyGFTDJKFvR6M1ya84CpuXUokaXmjuxIGnFw2CnqAGizDnnRbHTWtuvUXpy5y/mq/475ncvAbFuvoBW/mOxX5J+vnz131Oc1dnZOf87ici/XyxqCBd2ydYH8ebKjMLMvOA==",
            -124112073
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            if (PlaceWatch.this.enabled.getBoolean()) {
               if (var1 instanceof C_92666871) {
                  C_92666871 var2 = (C_92666871)var1;
                  PlaceWatch.this.answers.add(new Object[]{var2.m_55588133(), PlaceWatch.air(var2.m_57300253())});
               } else if (var1 instanceof C_36877109) {
                  for (C_29575995 var5 : ((C_36877109)var1).m_20124707()) {
                     PlaceWatch.this.answers.add(new Object[]{var5.m_83138081(), PlaceWatch.air(var5.m_22058575())});
                  }
               } else if (var1 instanceof C_24866764) {
                  PlaceWatch.this.answers.add(new Object[]{null, Boolean.TRUE});
               }
            }
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   private static boolean air(C_15815210 var0) {
      return var0 == null || var0.m_41958956().m_80029306().m_12141751();
   }

   public static void placed(String var0, C_32594356 var1) {
      PlaceWatch var2 = instance;
      Minecraft var3 = Minecraft.m_20213497();
      if (var2 != null && var2.enabled.getBoolean() && var3.f_28396371 != null) {
         C_57778754 var4 = var3.f_28396371;
         RotationManager var5 = RotationManager.get();
         float var6 = Math.abs(C_45510667.m_83449261(var5.getSentYaw() - var4.f_80130373));
         float var7 = Math.abs(var5.getSentPitch() - var4.f_03549461);
         String var8 = String.format(
            S.d(
               "KFGK2P7iUhV5y7vB3XwmcqWc0UKZuuJ+n2jzgPeLz0Vr7dEZ9gkeokFWHumEoUpPJ0kY00k2qZHjzJoD+OkPcGl4s7LZJ3KhwdHpLRg9SzkZh92GgwKbXY/3hQr+Wf3vSXZ+6y41+GDwvV588q9PYrnfE0AFv79UkVY+bke/rtCZs00DZ33AdHiE9CTd65vps+DbSLUDQ8BoBkKGT+bSu5sGJUMDtjNa7F48V4H7sylv451xOTp+5ofheCrgljIB8EiKjMNt1bPF9oYqVvw/YO1AASgjOJ4mwxe/dyS0Ode9gT33GoTBcGPaYIlS6PJdhX4wkl5K",
               1063110180
            ),
            var6,
            var7,
            var4.m_27780286() ? S.d("iSJE0LHnAsH3K1Ex4nylwsBhlWMa6A==", -906214729) : "",
            var4.f_47825615 ? "" : S.d("JxPcr12E0gKVNqNqr7pcoHRtNdPA4Fda", -1133395706),
            u.placements(),
            u.turnedAfterPlacement(),
            u.serverMisses()
         );
         var2.recent.add(new PlaceWatch.Placed(var0, var1, var2.ticks, var8));
      }
   }

   public static void missed(String var0) {
      PlaceWatch var1 = instance;
      if (var1 != null) {
         var1.missed++;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.ticks++;

         Object[] var2;
         while ((var2 = this.answers.poll()) != null) {
            C_32594356 var3 = (C_32594356)var2[0];
            if (var3 == null) {
               PlaceWatch.Placed var7 = this.recent.isEmpty() ? null : this.recent.get(this.recent.size() - 1);
               if (var7 != null) {
                  this.say(
                     S.d("XChBXQ==", -1540938843)
                        + var7.module
                        + S.d("m9dhWWWWWFhmkqAWOT7clLU/cg+d/45NXkPnbn6MYlbTBQp27B8t73gZeXmACGBckhEhfQ==", -535685852)
                        + (this.ticks - var7.tick)
                        + S.d("AuYXwK0Red1V/c4FEJ8pggA6gCV+Qi5rZcqX0Ho4guO9aq/mLg5jun38uS2mJ6lv", -2020525774)
                        + var7.context
                        + S.d("mhvVhQ==", 1482483359)
                  );
                  this.recent.clear();
               }
            } else if ((Boolean)var2[1]) {
               Iterator var4 = this.recent.iterator();

               while (var4.hasNext()) {
                  PlaceWatch.Placed var5 = (PlaceWatch.Placed)var4.next();
                  if (var5.pos.equals(var3)) {
                     var4.remove();
                     this.say(
                        S.d("/obJUw==", -1147169820)
                           + var5.module
                           + S.d("qzFnT+JJYEji6gvQMiQU2WFWCuy3OqT9I337/9+NWp9txlTvbAHFqFF5XwKCUIXJyyBXPdQlGH+AubaAVQDufIY6vibdtpVV", 212207704)
                           + var3.m_32364273()
                           + S.d("Bew=", -421586240)
                           + var3.m_62825721()
                           + S.d("6yc=", 1317595271)
                           + var3.m_23514936()
                           + S.d("Kj6X9Q==", 1947091375)
                           + var5.context
                           + S.d("41X6vA==", -976445132)
                           + (
                              this.missed > 0
                                 ? S.d("Danj4Vij", 76845811)
                                    + this.missed
                                    + S.d(
                                       "wvf2sVIG4FqsgXedvpp7PkJBlIDmaalJev/AYoXXIY04pxrodGliezLwYUHGce+cobo85EVxWUdaNpIsKKMDGKNEYQeI2Z8Epsj+JvCrWWiTCxbdxvXzPrvKJkQKFCfhreKZUjt3v14Q1O2akzpvGdAj",
                                       146759762
                                    )
                                 : ""
                           )
                     );
                     this.missed = 0;
                  }
               }
            }
         }

         Iterator var6 = this.recent.iterator();

         while (var6.hasNext()) {
            if (this.ticks - ((PlaceWatch.Placed)var6.next()).tick > 40) {
               var6.remove();
            }
         }
      }
   }

   private void say(String var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - this.lastMessage >= 500L) {
         this.lastMessage = var2;
         Conditions.message(S.d("6k4/Qy68cB0qiuTWpnFnomGG", 1822738402), var1);
      }
   }

   private static final class Placed {
      final String module;
      final C_32594356 pos;
      final int tick;
      final String context;

      Placed(String var1, C_32594356 var2, int var3, String var4) {
         this.module = var1;
         this.pos = var2;
         this.tick = var3;
         this.context = var4;
      }
   }
}
