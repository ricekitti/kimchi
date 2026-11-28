package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.z.s;
import fz.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class PlaceWatch {
   public static final String CAT = S.d("aJMCxeQHhArjdTuIzKbew1xx8Hw=", -78678818);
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
         S.d("DZe7G5dOUVRgUofpmC47pzYSWWA=", 151336371),
         S.d("RbbDOVVLUFOTQLJ7bKpMN02bYmrOWDb4bdX3oArK0AM=", 1154053567),
         true,
         S.d(
            "WXm69Xn3+9DfJJhNNOOK+Xtfq5E0zz+KP0mhnIAEUGIZq7PniEtTFCwUl76/HG51h70o2PKpe15UT94o/We8j4MU9alzSmdR7UFuvAY2PvJ6G24KdVcxYWae1ZdE8fKM5A60miaUya6Bdw==",
            2131127992
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            if (PlaceWatch.this.enabled.getBoolean()) {
               if (var1 instanceof fv) {
                  fv var2 = (fv)var1;
                  PlaceWatch.this.answers.add(new Object[]{var2.b(), PlaceWatch.air(var2.a())});
               } else if (var1 instanceof fz) {
                  for (a var5 : ((fz)var1).a()) {
                     PlaceWatch.this.answers.add(new Object[]{var5.a(), PlaceWatch.air(var5.c())});
                  }
               } else if (var1 instanceof fi) {
                  PlaceWatch.this.answers.add(new Object[]{null, Boolean.TRUE});
               }
            }
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   private static boolean air(alz var0) {
      return var0 == null || var0.c().t().j();
   }

   public static void placed(String var0, cj var1) {
      PlaceWatch var2 = instance;
      ave var3 = ave.A();
      if (var2 != null && var2.enabled.getBoolean() && var3.h != null) {
         bew var4 = var3.h;
         RotationManager var5 = RotationManager.get();
         float var6 = Math.abs(ns.g(var5.getSentYaw() - var4.y));
         float var7 = Math.abs(var5.getSentPitch() - var4.z);
         String var8 = String.format(
            S.d(
               "Jveoi0o4F6oJ07rZbZPXS526T/ABPgVyePTSImGFMfrhJtSNzmoCmlDrOUEkg/1lXgJxLtXMc/9DLl7c/JakVOMeFtnWTvC2eYEWrBhbjLIGDlTcRYtNdj5P07sLI9LUgYeT/ydYZCA/OddlJ0UBFobAO8/zLfHCaFEC7LTz79Dd6ghlXp4r1bB4Cv11PSkEzdcGmjIK/R8Bc3kkbgDoseqGUjqkEri/ktTjRafvEQNkE+P0uI2xfesDYBlFEqKrlgYAcw+6/5FWSBLy66jnd+Mt+ftzCpjBMWGyBNdv8dj1ZIARWo7lj9nlPr/QFL8eixQxs+El",
               1233796611
            ),
            var6,
            var7,
            var4.aw() ? S.d("zCemfVOu1nYVV3RGN7v9uUgWWKjE+w==", 277112211) : "",
            var4.C ? "" : S.d("RZzc8E1iot4D/9kqP+TnHCrs13BI7gkd", -1207181373),
            s.placements(),
            s.turnedAfterPlacement(),
            s.serverMisses()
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
            cj var3 = (cj)var2[0];
            if (var3 == null) {
               PlaceWatch.Placed var7 = this.recent.isEmpty() ? null : this.recent.get(this.recent.size() - 1);
               if (var7 != null) {
                  this.say(
                     S.d("kGfBHQ==", 284258008)
                        + var7.module
                        + S.d("2jCwMuyapCGx4qdpXbNjmQOncS9eNJM/ryBFN0fbLIGQsLW5MKgwJpe3+RXdqqtmewRqaA==", 790013507)
                        + (this.ticks - var7.tick)
                        + S.d("154GmaIv6QeoeTTtKjMNcN7jt8tqisAYo2J9UJOWPdluF2TXIiaHB9TgfLvFncUP", -893193386)
                        + var7.context
                        + S.d("I61y4g==", 1189234961)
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
                        S.d("SzluHA==", -670209074)
                           + var5.module
                           + S.d("d7mphfJQxogBx7Jwo7eM36jyxV/B+tMm24z+hI+vDxkpYKydFeW1xim3RXUdtWhoQnXarHjlFJVaRkmOKWTh85r9v2qqtvoL", -1752670252)
                           + var3.n()
                           + S.d("iuI=", 2087706711)
                           + var3.o()
                           + S.d("NPk=", -1402488062)
                           + var3.p()
                           + S.d("1v2yRQ==", -685702635)
                           + var5.context
                           + S.d("3kVO3A==", -1356384479)
                           + (
                              this.missed > 0
                                 ? S.d("qt8b3oGc", -584336865)
                                    + this.missed
                                    + S.d(
                                       "StJpgZrGsYJcbpVJ/gZ5Z0D4WFcjThVxr+jAyOc9YrOYnk7L1y0VScIZoxYy1fwOBT7Jd4qRqBjyiJpMUsrqNx25PSNwsa6z9YuFgnyGd2Prcvm1TXyrD6dX2Ng0D+6CUpRbBMNjVrJpPhqGdbsx73yi",
                                       1892331333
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
         Conditions.message(S.d("nUEWHgCaQDAWfBhEcvaIUscG", 1394018001), var1);
      }
   }

   private static final class Placed {
      final String module;
      final cj pos;
      final int tick;
      final String context;

      Placed(String var1, cj var2, int var3, String var4) {
         this.module = var1;
         this.pos = var2;
         this.tick = var3;
         this.context = var4;
      }
   }
}
