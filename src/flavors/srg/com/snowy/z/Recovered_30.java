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
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;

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
         S.d("BrKeKJyDuHqZXhoU5ZTX2qkUcaPJxfkEblFOS4MW", 1991436884),
         S.d("iaABQLyj1Qc1B6zx", 675371750),
         S.d(
            "ZF0n+/2ZdLeTjkpd7XhSPwK2zuPRjq+L3ofgx6hVKzlYKx3Vx1essmcqEjDuPAPmq5vnLgK8HXx83mSB788k5SmPNstIVlFWvv/WnwBnRzKSJ7WzyLOvVj3uQUNLqN4Bvp0Pu0NWHzTyIrCYgfBklRjM41SigU0MIofkdGmdz3HU34qwA+w=",
            -603272411
         )
      );
      if (var1.hasCategory(S.d("VUu1W1u0VPGLcVymr/78OSemr3gnZQ==", -2068037231))) {
         ConfigCategory var2 = var1.getCategory(S.d("GzHOEJimD4sI/ybBf8UJetzt0D4hyw==", 320734026));
         ConfigCategory var3 = var1.getCategory(this.cat);

         for (Entry var5 : var2.entrySet()) {
            if (S.d("6c6DdHW6tXOyiZ++mbw=", -104443279).equals(var5.getKey())) {
               this.enabledProp().set(((Property)var5.getValue()).getBoolean());
            } else if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      this.teammates = this.bool(
         S.d("BkumnbO2wJFkMzNpW50=", 965740436),
         S.d("JpqD3eBxBcIYdn4/7dxcIukf", 1036408003),
         false,
         S.d("dZDEaAX9SkQuACmdpaYPdeEsvHQBvr7k9PEP2iGqB5osBVNwrKpeI/DlhXKqAipB", 428988148)
      );
      this.onlyApproaching = this.bool(
         S.d("FnqtFMtOyqzDfRawgcQ=", 757297921),
         S.d("VQLovUQpbkjEQ4cf5aey+8F7o1mQ2o2zPCwb8xNogd8=", 2064704680),
         false,
         S.d("MgI0cLr3zdRvWcJTzCRfZx4FcDeV/FSIocHAcdbk/dRM4pwqZVvl+kxvDmyqvPyZRbhp8yq4/wV9jlJQ4I8=", 1452908861)
      );
      this.range = this.num(
         S.d("9po0V/2xmWmudCc80s8=", -1040787359),
         S.d("7NnlGx09IOnViA==", -1484598155),
         48,
         8,
         128,
         S.d("2we3ClUzwBpKnwGO24A=", 571263879),
         S.d("j+mVFU+//iFPjdLIPRDcxTphH19XWEDjb1UbMqvJ2XKLQz4kgBo2sBeJ3ZM=", -1449908487)
      );
      this.fill = this.num(
         S.d("/MfTgwQ+CF4=", -1238359290),
         S.d("xLrVrDqMOxQ=", -112608986),
         15,
         0,
         100,
         S.d("nds=", 192804688),
         S.d("4PIXZE7dHf31VuKAvosnY14hG0qpfZiTz+iEvfD7TCbmri72ZMB1CeWi+uYmbOUNmik=", 859382525)
      );
      this.line = this.bool(
         S.d("M+0/Dr5RbGc=", -1534281608),
         S.d("IYySjygOxJU=", 1585312350),
         true,
         S.d("cW8m6+RJDCxTFpfWxsi6kR2CA4gx8v4nYkq4pl1uPjHWrLI4ICkVkjC4MjwsXwPr3ZiUR3cwLH6uXcwUDByVycVS/PaA+52POkVnazXK", -432704892)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         if (this.world != var2.field_71441_e) {
            this.world = var2.field_71441_e;
            this.tracks.clear();
         }

         this.tick++;
         int var3 = Math.min(20, roundTripTicks(var2));
         double var4 = this.range.getInt(48);

         for (EntityPlayer var7 : var2.field_71441_e.field_73010_i) {
            if (this.shown(var2, var7) && !(var2.field_71439_g.func_70068_e(var7) > var4 * var4)) {
               Recovered_30.Track var8 = this.tracks.get(var7.func_145782_y());
               if (var8 == null) {
                  var8 = new Recovered_30.Track();
                  this.tracks.put(var7.func_145782_y(), var8);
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

   private void note(Recovered_30.Track var1, EntityPlayer var2) {
      double var3 = var2.field_70118_ct / 32.0;
      double var5 = var2.field_70117_cu / 32.0;
      double var7 = var2.field_70116_cv / 32.0;
      var1.ground = var2.field_70122_E;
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
      double var2 = var0.field_71439_g.field_70165_t - var1.x;
      double var4 = var0.field_71439_g.field_70161_v - var1.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      return var6 > 0.001 && (var1.vx * var2 + var1.vz * var4) / var6 >= 0.05;
   }

   private static double[] run(Minecraft var0, EntityPlayer var1, Recovered_30.Track var2, int var3) {
      double var4 = var1.field_70130_N / 2.0;
      AxisAlignedBB var6 = new AxisAlignedBB(var2.x - var4, var2.y, var2.z - var4, var2.x + var4, var2.y + var1.field_70131_O, var2.z + var4);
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
         List var21 = var0.field_71441_e.func_147461_a(var6.func_72321_a(var15, var17, var19));
         double var22 = var17;

         for (AxisAlignedBB var25 : var21) {
            var17 = var25.func_72323_b(var6, var17);
         }

         var6 = var6.func_72317_d(0.0, var17, 0.0);

         for (AxisAlignedBB var30 : var21) {
            var15 = var30.func_72316_a(var6, var15);
         }

         var6 = var6.func_72317_d(var15, 0.0, 0.0);

         for (AxisAlignedBB var31 : var21) {
            var19 = var31.func_72322_c(var6, var19);
         }

         var6 = var6.func_72317_d(0.0, 0.0, var19);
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

      return new double[]{(var6.field_72340_a + var6.field_72336_d) / 2.0, var6.field_72338_b, (var6.field_72339_c + var6.field_72334_f) / 2.0};
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on() && var2.field_71441_e != null && var2.field_71439_g != null && !this.tracks.isEmpty()) {
         float var3 = var1.partialTicks;
         int var4 = WorldDraw.themeTop();
         int var5 = WorldDraw.themeBottom();
         int var6 = Math.round(this.fill.getInt(15) * 2.55F);
         WorldDraw.begin(true);

         try {
            for (EntityPlayer var8 : var2.field_71441_e.field_73010_i) {
               Recovered_30.Track var9 = this.tracks.get(var8.func_145782_y());
               if (var9 != null && var9.ghost != null && (!this.onlyApproaching.getBoolean() || var9.approaching)) {
                  double var10 = var9.lastGhost[0] + (var9.ghost[0] - var9.lastGhost[0]) * var3;
                  double var12 = var9.lastGhost[1] + (var9.ghost[1] - var9.lastGhost[1]) * var3;
                  double var14 = var9.lastGhost[2] + (var9.ghost[2] - var9.lastGhost[2]) * var3;
                  double var16 = var8.field_70130_N / 2.0;
                  AxisAlignedBB var18 = WorldDraw.relative(
                     new AxisAlignedBB(var10 - var16, var12, var14 - var16, var10 + var16, var12 + var8.field_70131_O, var14 + var16)
                  );
                  if (var6 > 0) {
                     WorldDraw.fill(var18, WorldDraw.withAlpha(var4, var6), WorldDraw.withAlpha(var5, var6));
                  }

                  WorldDraw.box(var18, var4, var5, 0.7F, true);
                  if (this.line.getBoolean()) {
                     double[] var19 = WorldDraw.at(var8, var3);
                     double[] var20 = new double[]{
                        (var18.field_72340_a + var18.field_72336_d) / 2.0, var18.field_72338_b + 0.05, (var18.field_72339_c + var18.field_72334_f) / 2.0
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

   private boolean shown(Minecraft var1, EntityPlayer var2) {
      return var2 != var1.field_71439_g && !var2.field_70128_L && var2.field_70725_aQ <= 0 && !Bots.isBot(var1, var2)
         ? this.teammates.getBoolean() || !Teams.isTeammate(var1, var2)
         : false;
   }

   private static int roundTripTicks(Minecraft var0) {
      int var1 = f.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      NetworkPlayerInfo var2 = var0.func_147114_u() == null ? null : var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.func_178853_c() / 50.0F)) + 1;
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
