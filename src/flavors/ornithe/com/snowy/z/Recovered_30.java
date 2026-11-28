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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_97147141;

public final class Recovered_30 extends Mod {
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
   private final Map<Integer, Recovered_30.Track> tracks = new HashMap<>();
   private int tick;
   private Object world;

   public Recovered_30(Configuration var1) {
      super(
         var1,
         S.d("RzqaVm0dxmKmowryIaO5Rzl0A33AIIuR37zTeYbw", 364194066),
         S.d("iMZn/tKYydlIWF1S", -1783523865),
         S.d(
            "5Aw4JHF3CMOtrrVmUn1mwViBRzMNCRfo9omtc7rB1JnhC1xSrOBjVsY9ORr5acWQNPoTRHr4AvYof6LFiIVFmUwXATsQa3AJ+55qpmWpqDwkEqh67lWGRU524pneJWrnPFhfXiS0y+SZ4CmaMxE7EIoNpg0R0XgfvWiWSJUzBJQY+y6Bt0E=",
            -357766311
         )
      );
      if (var1.hasCategory(S.d("lIGXe4QM6NYPKc6qJFLloz99gfHBaQ==", -149351486))) {
         ConfigCategory var2 = var1.getCategory(S.d("IxfGwv0QIKxJsEqcQWSYf4ZjgmkRlg==", 1102976882));
         ConfigCategory var3 = var1.getCategory(this.cat);

         for (Entry var5 : var2.entrySet()) {
            if (S.d("iPakumFXudMpNCdYnRQ=", 468115484).equals(var5.getKey())) {
               this.enabledProp().set(((Property)var5.getValue()).getBoolean());
            } else if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      this.teammates = this.bool(
         S.d("6rOEgsxP/BCF58PYxWA=", -1578967725),
         S.d("fUYmLJhYRedtXMqRMi8jBLvG", -262371612),
         false,
         S.d("TBEaVeJrckQRZootAyNVhQCzWIaSDxNLZzpGgyeRfgv2F0aEob+ehodlRhnBntr6", -2059903019)
      );
      this.onlyApproaching = this.bool(
         S.d("OFlOiPYyeuVUAD/jXwM=", 730661989),
         S.d("4Vg2oXZGDl7Pz2MusZO0GFZObjwthg/IX1bgkxDqalU=", 1426581025),
         false,
         S.d("eeAzZWv8brlhPeFyBWUQPQQGyr6g/xegd2goEjiBGHDVz/olho8yWkRl1gvvBCl7XLl2YGCCRaKzhcB/f/U=", 1777428514)
      );
      this.range = this.num(
         S.d("6b9uDeyiSK57uYjU5uE=", -1999230095),
         S.d("q/yF0BbWN+6GDw==", -655861352),
         48,
         8,
         128,
         S.d("B7xUf2A0oJJAVtxejVw=", 1434753868),
         S.d("8Fx2m1jJkIxC0EuTyvgpqQ4Kpli8/U1F4a0z4eXYl0UK/Z/+jftT6NJ69kY=", 960443895)
      );
      this.fill = this.num(
         S.d("m1iTlo3mQNs=", -1956013897),
         S.d("+vgr6G1p+IA=", -242996993),
         15,
         0,
         100,
         S.d("WSg=", 1233737964),
         S.d("TmV2+EeHG2uPPA/MwVcnEazkrS2amFBcX0uooVwWv8fRZIYT2zYbX89+2wrkNEf7QXw=", -344498007)
      );
      this.line = this.bool(
         S.d("Kc9y8DZeRgA=", -1420890477),
         S.d("9BJLN8D0v0k=", -483812789),
         true,
         S.d("kSvM2roCl/An0IPuoTyYaD8Md5ZhedmbKD+wCz/hy53MbENlB/s6YpaZk/9UmrzAdLReEKWrfOmxTkBX6eTjFv/8WQPH4qk9koAgez36", 2015228050)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         if (this.world != var2.f_26407825) {
            this.world = var2.f_26407825;
            this.tracks.clear();
         }

         this.tick++;
         int var3 = Math.min(20, roundTripTicks(var2));
         double var4 = this.range.getInt(48);

         for (C_40996800 var7 : var2.f_26407825.f_51003174) {
            if (this.shown(var2, var7) && !(var2.f_28396371.m_10588239(var7) > var4 * var4)) {
               Recovered_30.Track var8 = this.tracks.get(var7.m_27036738());
               if (var8 == null) {
                  var8 = new Recovered_30.Track();
                  this.tracks.put(var7.m_27036738(), var8);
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
            if (((Recovered_30.Track)var9.next()).seen != this.tick) {
               var9.remove();
            }
         }
      }
   }

   private void note(Recovered_30.Track var1, C_40996800 var2) {
      double var3 = var2.f_16319839 / 32.0;
      double var5 = var2.f_59722398 / 32.0;
      double var7 = var2.f_79826809 / 32.0;
      var1.ground = var2.f_47825615;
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

   private static boolean approaching(Minecraft var0, Recovered_30.Track var1) {
      double var2 = var0.f_28396371.f_78826675 - var1.x;
      double var4 = var0.f_28396371.f_97691941 - var1.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      return var6 > 0.001 && (var1.vx * var2 + var1.vz * var4) / var6 >= 0.05;
   }

   private static double[] run(Minecraft var0, C_40996800 var1, Recovered_30.Track var2, int var3) {
      double var4 = var1.f_89295741 / 2.0;
      C_82690114 var6 = new C_82690114(var2.x - var4, var2.y, var2.z - var4, var2.x + var4, var2.y + var1.f_80245663, var2.z + var4);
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
         List var21 = var0.f_26407825.m_85066240(var6.m_92810883(var15, var17, var19));
         double var22 = var17;

         for (C_82690114 var25 : var21) {
            var17 = var25.m_08070438(var6, var17);
         }

         var6 = var6.m_64578311(0.0, var17, 0.0);

         for (C_82690114 var30 : var21) {
            var15 = var30.m_02398608(var6, var15);
         }

         var6 = var6.m_64578311(var15, 0.0, 0.0);

         for (C_82690114 var31 : var21) {
            var19 = var31.m_03668526(var6, var19);
         }

         var6 = var6.m_64578311(0.0, 0.0, var19);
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

      return new double[]{(var6.f_87518512 + var6.f_89130367) / 2.0, var6.f_80314167, (var6.f_85940458 + var6.f_24562106) / 2.0};
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on() && var2.f_26407825 != null && var2.f_28396371 != null && !this.tracks.isEmpty()) {
         float var3 = var1.partialTicks;
         int var4 = WorldDraw.themeTop();
         int var5 = WorldDraw.themeBottom();
         int var6 = Math.round(this.fill.getInt(15) * 2.55F);
         WorldDraw.begin(true);

         try {
            for (C_40996800 var8 : var2.f_26407825.f_51003174) {
               Recovered_30.Track var9 = this.tracks.get(var8.m_27036738());
               if (var9 != null && var9.ghost != null && (!this.onlyApproaching.getBoolean() || var9.approaching)) {
                  double var10 = var9.lastGhost[0] + (var9.ghost[0] - var9.lastGhost[0]) * var3;
                  double var12 = var9.lastGhost[1] + (var9.ghost[1] - var9.lastGhost[1]) * var3;
                  double var14 = var9.lastGhost[2] + (var9.ghost[2] - var9.lastGhost[2]) * var3;
                  double var16 = var8.f_89295741 / 2.0;
                  C_82690114 var18 = WorldDraw.relative(
                     new C_82690114(var10 - var16, var12, var14 - var16, var10 + var16, var12 + var8.f_80245663, var14 + var16)
                  );
                  if (var6 > 0) {
                     WorldDraw.fill(var18, WorldDraw.withAlpha(var4, var6), WorldDraw.withAlpha(var5, var6));
                  }

                  WorldDraw.box(var18, var4, var5, 0.7F, true);
                  if (this.line.getBoolean()) {
                     double[] var19 = WorldDraw.at(var8, var3);
                     double[] var20 = new double[]{
                        (var18.f_87518512 + var18.f_89130367) / 2.0, var18.f_80314167 + 0.05, (var18.f_85940458 + var18.f_24562106) / 2.0
                     };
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

   private boolean shown(Minecraft var1, C_40996800 var2) {
      return var2 != var1.f_28396371 && !var2.f_42219270 && var2.f_74213954 <= 0 && !Bots.isBot(var1, var2)
         ? this.teammates.getBoolean() || !Teams.isTeammate(var1, var2)
         : false;
   }

   private static int roundTripTicks(Minecraft var0) {
      int var1 = e.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      C_97147141 var2 = var0.m_55181026() == null ? null : var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.m_77971615() / 50.0F)) + 1;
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
