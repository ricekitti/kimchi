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

public final class Recovered_22 extends Mod {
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
   private final Map<Integer, Recovered_22.Track> tracks = new HashMap<>();
   private int tick;
   private Object world;

   public Recovered_22(Configuration var1) {
      super(
         var1,
         S.d("vLuf0h3aPTiWvG6kE8D9JsiWJiS9damD9iXNXXNr", -330611875),
         S.d("OGAk1gk2hVib/L1Z", 23224602),
         S.d(
            "VqV5MC0RqXTb7n1TF0J4dy+n/Ig/j5cCrcRT516m2rPHqGvoZcJQfe5l0cB6ve9IBGUMNTnq3GVVqDT7+iopM4kqn03IMcrqOLSbiHjt2x8QwYGsQIrwCFRlLWnScY9pM15n+HOHKuH/vhaD9xoHAJ+i4Wjj03Z524l/Pd+FIaPQenrppME=",
            -1920995625
         )
      );
      if (var1.hasCategory(S.d("9SVcm/yARLQoLXUEqgmWB50DMGOtNw==", 593324364))) {
         ConfigCategory var2 = var1.getCategory(S.d("UwI2vIlUai1N38fxET+7QbQgiukAtA==", -1748977706));
         ConfigCategory var3 = var1.getCategory(this.cat);

         for (Entry var5 : var2.entrySet()) {
            if (S.d("YuBQ/TDdwJHD1aXxtOM=", 181285713).equals(var5.getKey())) {
               this.enabledProp().set(((Property)var5.getValue()).getBoolean());
            } else if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      this.teammates = this.bool(
         S.d("y+bwBha5NzVXbGpR6I4=", 1093779714),
         S.d("KU3vVQJWpL+kjTI+fkpMLPoL", -30995982),
         false,
         S.d("QzX+5GLYHNsgEew++NKRi1lFChS9LrHfMMzi/Vba46n2VLJaiUYSbdypjanD5PC6", -1741912824)
      );
      this.onlyApproaching = this.bool(
         S.d("qtNh9gQwCT84yTPw/Nw=", -2107936244),
         S.d("AkxLJjyuUc0WiX1ib8PDvBfkbveYZOZbOGH68A4DLcU=", -1084018328),
         false,
         S.d("YU8JgtUftWtO78W4Dsg/jBgyrDqUqwdudKBNd/RQvIfeh8YfRd31SBIA8paMGuIs1IS1s0FvsxMv4fMps9g=", 148237212)
      );
      this.range = this.num(
         S.d("6EMLDZYNJb4im1ufXPY=", 804860092),
         S.d("fzrbFZMsXb01Xg==", -1377119683),
         48,
         8,
         128,
         S.d("ma63bB9EK3HJCLtNnaQ=", 1843817131),
         S.d("MRzVNs7QLsi7qe3ep+Gq7LpR54OJrFndOEGrcX50zMohUSxLI0tZBwzq5U4=", 959920564)
      );
      this.fill = this.num(
         S.d("thSuge6nBtM=", -268952290),
         S.d("v5zHdS27/Cc=", -637347982),
         15,
         0,
         100,
         S.d("KdQ=", -1236143754),
         S.d("oe8oHKty4cTkOaVPBZotq2wlzoPO6sjKfG45OE1KQVWWQz62746jwRbX4jr2WO8iSxU=", 281278524)
      );
      this.line = this.bool(
         S.d("ty4vtYa1ckY=", 2076172756),
         S.d("2225Um7cVuE=", 812890458),
         true,
         S.d("Fv6dmD+1FQkBcsHguza8QDwlMP8vdzDBZWsmjNocfCGM2qiQFDR9tqg7Ab37Ul4fp21ud7TzdGv+Z2QhuvQV2SgbYV0ffL1XSBNI4Cdr", -1213336144)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.theWorld != null && var2.thePlayer != null) {
         if (this.world != var2.theWorld) {
            this.world = var2.theWorld;
            this.tracks.clear();
         }

         this.tick++;
         int var3 = Math.min(20, roundTripTicks(var2));
         double var4 = this.range.getInt(48);

         for (EntityPlayer var7 : var2.theWorld.playerEntities) {
            if (this.shown(var2, var7) && !(var2.thePlayer.getDistanceSqToEntity(var7) > var4 * var4)) {
               Recovered_22.Track var8 = this.tracks.get(var7.getEntityId());
               if (var8 == null) {
                  var8 = new Recovered_22.Track();
                  this.tracks.put(var7.getEntityId(), var8);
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
            if (((Recovered_22.Track)var9.next()).seen != this.tick) {
               var9.remove();
            }
         }
      }
   }

   private void note(Recovered_22.Track var1, EntityPlayer var2) {
      double var3 = var2.serverPosX / 32.0;
      double var5 = var2.serverPosY / 32.0;
      double var7 = var2.serverPosZ / 32.0;
      var1.ground = var2.onGround;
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

   private static boolean approaching(Minecraft var0, Recovered_22.Track var1) {
      double var2 = var0.thePlayer.posX - var1.x;
      double var4 = var0.thePlayer.posZ - var1.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      return var6 > 0.001 && (var1.vx * var2 + var1.vz * var4) / var6 >= 0.05;
   }

   private static double[] run(Minecraft var0, EntityPlayer var1, Recovered_22.Track var2, int var3) {
      double var4 = var1.width / 2.0;
      AxisAlignedBB var6 = new AxisAlignedBB(var2.x - var4, var2.y, var2.z - var4, var2.x + var4, var2.y + var1.height, var2.z + var4);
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
         List var21 = var0.theWorld.getCollisionBoxes(var6.addCoord(var15, var17, var19));
         double var22 = var17;

         for (AxisAlignedBB var25 : var21) {
            var17 = var25.calculateYOffset(var6, var17);
         }

         var6 = var6.offset(0.0, var17, 0.0);

         for (AxisAlignedBB var30 : var21) {
            var15 = var30.calculateXOffset(var6, var15);
         }

         var6 = var6.offset(var15, 0.0, 0.0);

         for (AxisAlignedBB var31 : var21) {
            var19 = var31.calculateZOffset(var6, var19);
         }

         var6 = var6.offset(0.0, 0.0, var19);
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

      return new double[]{(var6.minX + var6.maxX) / 2.0, var6.minY, (var6.minZ + var6.maxZ) / 2.0};
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on() && var2.theWorld != null && var2.thePlayer != null && !this.tracks.isEmpty()) {
         float var3 = var1.partialTicks;
         int var4 = WorldDraw.themeTop();
         int var5 = WorldDraw.themeBottom();
         int var6 = Math.round(this.fill.getInt(15) * 2.55F);
         WorldDraw.begin(true);

         try {
            for (EntityPlayer var8 : var2.theWorld.playerEntities) {
               Recovered_22.Track var9 = this.tracks.get(var8.getEntityId());
               if (var9 != null && var9.ghost != null && (!this.onlyApproaching.getBoolean() || var9.approaching)) {
                  double var10 = var9.lastGhost[0] + (var9.ghost[0] - var9.lastGhost[0]) * var3;
                  double var12 = var9.lastGhost[1] + (var9.ghost[1] - var9.lastGhost[1]) * var3;
                  double var14 = var9.lastGhost[2] + (var9.ghost[2] - var9.lastGhost[2]) * var3;
                  double var16 = var8.width / 2.0;
                  AxisAlignedBB var18 = WorldDraw.relative(
                     new AxisAlignedBB(var10 - var16, var12, var14 - var16, var10 + var16, var12 + var8.height, var14 + var16)
                  );
                  if (var6 > 0) {
                     WorldDraw.fill(var18, WorldDraw.withAlpha(var4, var6), WorldDraw.withAlpha(var5, var6));
                  }

                  WorldDraw.box(var18, var4, var5, 0.7F, true);
                  if (this.line.getBoolean()) {
                     double[] var19 = WorldDraw.at(var8, var3);
                     double[] var20 = new double[]{(var18.minX + var18.maxX) / 2.0, var18.minY + 0.05, (var18.minZ + var18.maxZ) / 2.0};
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
      return var2 != var1.thePlayer && !var2.isDead && var2.deathTime <= 0 && !Bots.isBot(var1, var2)
         ? this.teammates.getBoolean() || !Teams.isTeammate(var1, var2)
         : false;
   }

   private static int roundTripTicks(Minecraft var0) {
      int var1 = h.roundTripTicks();
      if (var1 >= 0) {
         return var1;
      }

      NetworkPlayerInfo var2 = var0.getNetHandler() == null ? null : var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
      return var2 == null ? 0 : Math.max(0, Math.round(var2.getResponseTime() / 50.0F)) + 1;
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
