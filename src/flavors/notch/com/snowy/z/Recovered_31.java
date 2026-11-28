package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.WorldDraw;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class Recovered_31 extends Mod {
   private static final double UNIT = 32.0;
   private static final double TELEPORT = 4.0;
   private static final int MAX_AHEAD = 20;
   private static final int WINDOW = 4;
   private static final int STILL = 4;
   private static final double LEAST_SENT = 0.125;
   private static final int HISTORY = 8;
   private static final double APPROACH = 0.05;
   private final Property teammates;
   private final Property onlyApproaching;
   private final Property range;
   private final Property fill;
   private final Property line;
   private final Map<Integer, Recovered_31.Track> tracks = new HashMap<>();
   private int tick;
   private Object world;

   public Recovered_31(Configuration var1) {
      super(
         var1,
         S.d("PSwws6su8tUwP/E99YkO/MJ+9Ibci5qx+TGzXC0D", -225411758),
         S.d("fgR4s9dHgvbZKvPJ", 1068065985),
         S.d(
            "tfbJOyzALwbwnSg6PQYbmHslxFDg0XKsePiStwqStuhvPoWBOzOHEzCVLdFcJamOWDFjyglWR1k9YzOP4JGn1+TWfQeBUEjm90eNQUy9I6GaPBHxpxKyDX062TZL/u2JVI53313aaDCEA4GmFjbsSjlrty74lxudVXH59mZTNA5T8dem4mQ=",
            -1856455329
         )
      );
      if (var1.hasCategory(S.d("WqMY53BvFQePJrlK6w4iQBZWqwOVvQ==", 1799094241))) {
         ConfigCategory var2 = var1.getCategory(S.d("dtG4x1YKi1bGvy/AZUpeyAF/rVgT8Q==", 1903455068));
         ConfigCategory var3 = var1.getCategory(this.cat);

         for (Entry var5 : var2.entrySet()) {
            if (S.d("ngybehwZp0MmorfE2IM=", 1808864067).equals(var5.getKey())) {
               this.enabledProp().set(((Property)var5.getValue()).getBoolean());
            } else if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      this.teammates = this.bool(
         S.d("aYGnz3mXuVzzVh6sOTM=", -654943613),
         S.d("u2eXpBBa0Yie3yB68bRlxW8l", 1975633058),
         false,
         S.d("eIe/dqkOpZpTHTmPsj72LXRdtPNqZvCQVk5zojAWlmuDvSnDsspkgFNlInmew4Pw", -502850743)
      );
      this.onlyApproaching = this.bool(
         S.d("j/uexX9Duj1Kvf9ayIg=", -913979004),
         S.d("QwWukPdv+sV0Shr7sUf4xrL3nunHvR4MUTYPqsaz4Zs=", 1834862283),
         false,
         S.d("zZ7OScetgXisWMzTnLHybrDr6yMsAi2HApDemUBPQPkc6dwSsX3kR8npaIPzeH/iFIqvMhVEkbQFABe76VA=", 700793462)
      );
      this.range = this.num(
         S.d("pqEyg+fqWCaExadEFbI=", 1653172458),
         S.d("ODTmz3xZtHCyUg==", 504888000),
         48,
         8,
         128,
         S.d("GMxKxS+JStcITQwAZ6U=", 1809770488),
         S.d("x6fcv370FIim+xQbwy08iCoXsyCk1OS7Kr5rAQw+4yoIUinys+VpQ3OUv0Q=", -1339058244)
      );
      this.fill = this.num(
         S.d("OiLidinltIc=", 1806014956),
         S.d("w0M0EBCGEl4=", -1667605708),
         15,
         0,
         100,
         S.d("oI8=", -1751086488),
         S.d("4yZJtSy02jcIlu7JYu3JxCiYnbX1kJ+66P1bqgi/oCFH6a/zD21GOuzNI+/b6zpJ8+c=", 1513655920)
      );
      this.line = this.bool(
         S.d("WDbB3z0Ec+o=", -2090558937),
         S.d("O0/zXF/MKsw=", -504363040),
         true,
         S.d("z//CjweDz5i37b6s7Wti6UzrIbTBlP74ri0mT92koBZst1DGSTNKUJZAat0BoaAbLiR7FyM5GeCfVbsny3ONOyvsZqdDpTft7G5jJqVk", 68249477)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f != null && var2.h != null) {
         if (this.world != var2.f) {
            this.world = var2.f;
            this.tracks.clear();
         }

         this.tick++;
         int var3 = Math.min(20, roundTripTicks(var2));
         double var4 = this.range.getInt(48);

         for (wn var7 : var2.f.j) {
            if (this.shown(var2, var7) && !(var2.h.h(var7) > var4 * var4)) {
               Recovered_31.Track var8 = this.tracks.get(var7.F());
               if (var8 == null) {
                  var8 = new Recovered_31.Track();
                  this.tracks.put(var7.F(), var8);
               }

               var8.seen = this.tick;
               this.note(var8, var7);
               var8.approaching = approaching(var2, var8);
               var8.lastGhost = var8.ghost;
               var8.ghost = run(var2, var7, var8, Math.min(20, var3 + Math.max(0, this.tick - var8.at)));
               if (var8.lastGhost == null) {
                  var8.lastGhost = var8.ghost;
               }
            }
         }

         Iterator var9 = this.tracks.values().iterator();

         while (var9.hasNext()) {
            if (((Recovered_31.Track)var9.next()).seen != this.tick) {
               var9.remove();
            }
         }
      }
   }

   private void note(Recovered_31.Track var1, wn var2) {
      double var3 = var2.bW / 32.0;
      double var5 = var2.bX / 32.0;
      double var7 = var2.bY / 32.0;
      var1.ground = var2.C;
      if (var1.at == Integer.MIN_VALUE) {
         var1.x = var3;
         var1.y = var5;
         var1.z = var7;
         var1.at = this.tick;
         var1.keep(this.tick, var3, var5, var7);
      } else {
         int var9 = this.tick - var1.at;
         if (var3 == var1.x && var5 == var1.y && var7 == var1.z) {
            if (var9 >= 4) {
               double var19 = 0.125 / var9;
               var1.vx = clamp(var1.vx, var19);
               var1.vz = clamp(var1.vz, var19);
               if (var1.ground) {
                  var1.vy = 0.0;
               }
            }
         } else {
            double var10 = var3 - var1.x;
            double var12 = var5 - var1.y;
            double var14 = var7 - var1.z;
            if (var10 * var10 + var12 * var12 + var14 * var14 > 16.0) {
               var1.count = 0;
               var1.keep(this.tick, var3, var5, var7);
               var1.vx = var1.vy = var1.vz = 0.0;
            } else {
               if (var9 >= 4) {
                  var1.count = 0;
                  var1.keep(this.tick - 2, var1.x, var1.y, var1.z);
               }

               var1.keep(this.tick, var3, var5, var7);
               int var16 = var1.count - 1;
               int var17 = 0;

               for (int var18 = var16 - 1; var18 >= 0; var18--) {
                  if (this.tick - var1.ht[var18] >= 4) {
                     var17 = var18;
                     break;
                  }
               }

               int var20 = Math.max(1, this.tick - var1.ht[var17]);
               var1.vx = (var3 - var1.hx[var17]) / var20;
               var1.vy = (var5 - var1.hy[var17]) / var20;
               var1.vz = (var7 - var1.hz[var17]) / var20;
               if (!var1.ground) {
                  var1.vy -= 0.08 * (var20 - 1) / 2.0;
               }
            }

            var1.x = var3;
            var1.y = var5;
            var1.z = var7;
            var1.at = this.tick;
         }
      }
   }

   private static double clamp(double var0, double var2) {
      return Math.max(-var2, Math.min(var2, var0));
   }

   private static boolean approaching(ave var0, Recovered_31.Track var1) {
      double var2 = var0.h.s - var1.x;
      double var4 = var0.h.u - var1.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      return var6 > 0.001 && (var1.vx * var2 + var1.vz * var4) / var6 >= 0.05;
   }

   private static double[] run(ave var0, wn var1, Recovered_31.Track var2, int var3) {
      double var4 = var1.J / 2.0;
      aug var6 = new aug(var2.x - var4, var2.y, var2.z - var4, var2.x + var4, var2.y + var1.K, var2.z + var4);
      double var7 = var2.vx;
      double var9 = var2.ground ? 0.0 : var2.vy;
      double var11 = var2.vz;
      boolean var13 = var2.ground;

      for (int var14 = 0; var14 < var3; var14++) {
         if (!var13) {
            var9 = (var9 - 0.08) * 0.98;
         }

         double var15 = var7;
         double var17 = var13 ? -0.08 : var9;
         double var19 = var11;
         List var21 = var0.f.a(var6.a(var15, var17, var19));
         double var22 = var17;

         for (aug var25 : var21) {
            var17 = var25.b(var6, var17);
         }

         var6 = var6.c(0.0, var17, 0.0);

         for (aug var30 : var21) {
            var15 = var30.a(var6, var15);
         }

         var6 = var6.c(var15, 0.0, 0.0);

         for (aug var31 : var21) {
            var19 = var31.c(var6, var19);
         }

         var6 = var6.c(0.0, 0.0, var19);
         if (var22 != var17) {
            var13 = var22 < 0.0;
            var9 = 0.0;
         } else if (var13 && var17 < 0.0) {
            var13 = false;
            var9 = var17;
         }

         if (var15 != var7) {
            var7 = 0.0;
         }

         if (var19 != var11) {
            var11 = 0.0;
         }
      }

      return new double[]{(var6.a + var6.d) / 2.0, var6.b, (var6.c + var6.f) / 2.0};
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.on() && var2.f != null && var2.h != null && !this.tracks.isEmpty()) {
         float var3 = var1.partialTicks;
         int var4 = WorldDraw.themeTop();
         int var5 = WorldDraw.themeBottom();
         int var6 = Math.round(this.fill.getInt(15) * 2.55F);
         WorldDraw.begin(true);

         try {
            for (wn var8 : var2.f.j) {
               Recovered_31.Track var9 = this.tracks.get(var8.F());
               if (var9 != null && var9.ghost != null && (!this.onlyApproaching.getBoolean() || var9.approaching)) {
                  double var10 = var9.lastGhost[0] + (var9.ghost[0] - var9.lastGhost[0]) * var3;
                  double var12 = var9.lastGhost[1] + (var9.ghost[1] - var9.lastGhost[1]) * var3;
                  double var14 = var9.lastGhost[2] + (var9.ghost[2] - var9.lastGhost[2]) * var3;
                  double var16 = var8.J / 2.0;
                  aug var18 = WorldDraw.relative(new aug(var10 - var16, var12, var14 - var16, var10 + var16, var12 + var8.K, var14 + var16));
                  if (var6 > 0) {
                     WorldDraw.fill(var18, WorldDraw.withAlpha(var4, var6), WorldDraw.withAlpha(var5, var6));
                  }

                  WorldDraw.box(var18, var4, var5, 0.7F, true);
                  if (this.line.getBoolean()) {
                     double[] var19 = WorldDraw.at(var8, var3);
                     double[] var20 = new double[]{(var18.a + var18.d) / 2.0, var18.b + 0.05, (var18.c + var18.f) / 2.0};
                     WorldDraw.path(
                        new double[][]{{var19[0], var19[1] + 0.05, var19[2]}, var20},
                        new int[]{WorldDraw.withAlpha(var4, 96), WorldDraw.withAlpha(var5, 224)},
                        1.0F
                     );
                  }
               }
            }
         } finally {
            WorldDraw.end();
         }
      }
   }

   private boolean shown(ave var1, wn var2) {
      return var2 != var1.h && !var2.I && var2.ax <= 0 && !Bots.isBot(var1, var2) ? this.teammates.getBoolean() || !Teams.isTeammate(var1, var2) : false;
   }

   private static int roundTripTicks(ave var0) {
      int var1 = f.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      bdc var2 = var0.u() == null ? null : var0.u().a(var0.h.aK());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.c() / 50.0F)) + 1;
   }

   @Override
   protected void onDisable() {
      this.tracks.clear();
   }

   private static final class Track {
      double x;
      double y;
      double z;
      double vx;
      double vy;
      double vz;
      boolean ground;
      int at = Integer.MIN_VALUE;
      double[] ghost;
      double[] lastGhost;
      int seen;
      boolean approaching;
      final double[] hx = new double[8];
      final double[] hy = new double[8];
      final double[] hz = new double[8];
      final int[] ht = new int[8];
      int count;

      private Track() {
      }

      void keep(int var1, double var2, double var4, double var6) {
         if (this.count == 8) {
            System.arraycopy(this.hx, 1, this.hx, 0, 7);
            System.arraycopy(this.hy, 1, this.hy, 0, 7);
            System.arraycopy(this.hz, 1, this.hz, 0, 7);
            System.arraycopy(this.ht, 1, this.ht, 0, 7);
            this.count--;
         }

         this.hx[this.count] = var2;
         this.hy[this.count] = var4;
         this.hz[this.count] = var6;
         this.ht[this.count] = var1;
         this.count++;
      }
   }
}
