package com.snowy.z;

import com.snowy.util.Bots;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;

final class Recovered_1j {
   private static final int[][] DIRS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   private static final double BODY = 0.35;
   private static final double JUMP_GAP_MS = 600.0;
   private final Random random = new Random();
   private List<BlockPos> path = Collections.emptyList();
   private int pathIndex;
   private long restUntil;
   private long pathStartTime;
   private BlockPos stuckCheckPos;
   private long stuckCheckTime;
   private long bumpingSince;
   private boolean sprintThisPath;
   private boolean activeForward;
   private boolean activeJump;
   private boolean activeSprint;
   private long jumpReleaseAt;
   private long lastJumpAt;
   private float lookYaw;
   private float lookPitch;
   private boolean hasLook;
   private float cruisePitch;
   private long nextPitchChange;
   private long nextGlance;
   private EntityPlayer glanceTarget;
   private int swingsLeft;
   private long nextSwingAt;

   void reset() {
      this.glanceTarget = null;
      this.swingsLeft = 0;
      this.path = Collections.emptyList();
      this.pathIndex = 0;
      this.restUntil = 0L;
      this.pathStartTime = 0L;
      this.bumpingSince = 0L;
      this.hasLook = false;
      this.release();
   }

   void release() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.activeForward) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), false);
         this.activeForward = false;
      }

      if (this.activeJump) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), false);
         this.activeJump = false;
      }

      if (this.activeSprint) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_151444_V.func_151463_i(), false);
         this.activeSprint = false;
      }

      this.jumpReleaseAt = 0L;
   }

   private void forward(Minecraft var1, boolean var2) {
      if (var2 != this.activeForward) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), var2);
         this.activeForward = var2;
      }
   }

   private void sprint(Minecraft var1, boolean var2) {
      if (var2 != this.activeSprint) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_151444_V.func_151463_i(), var2);
         this.activeSprint = var2;
      }
   }

   void tick(Minecraft var1, long var2) {
      EntityPlayerSP var4 = var1.field_71439_g;
      WorldClient var5 = var1.field_71441_e;
      if (var4 != null && var5 != null) {
         if (this.jumpReleaseAt != 0L && var2 >= this.jumpReleaseAt) {
            KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), false);
            this.activeJump = false;
            this.jumpReleaseAt = 0L;
         }

         if (!this.hasLook) {
            this.lookYaw = var4.field_70177_z;
            this.lookPitch = var4.field_70125_A;
            this.hasLook = true;
         }

         BlockPos var6 = new BlockPos(var4.field_70165_t, var4.field_70163_u, var4.field_70161_v);
         if (!this.path.isEmpty() && this.pathIndex < this.path.size()) {
            this.walk(var1, var4, var6, var2);
         } else {
            this.rest(var1, var4, var5, var6, var2);
         }
      }
   }

   private void rest(Minecraft var1, EntityPlayerSP var2, World var3, BlockPos var4, long var5) {
      this.forward(var1, false);
      this.sprint(var1, false);
      if (var5 >= this.nextGlance) {
         this.pickGlance(var1, var2);
         this.nextGlance = var5 + 1200L + this.random.nextInt(2200);
      }

      float var7 = this.turnTowards(var2, this.lookYaw, this.lookPitch, 0.18F, 8.0F);
      this.swing(var2, var7, var5);
      if (var5 >= this.restUntil) {
         this.restUntil = var5 + 800L;
         BlockPos var8 = this.findRandomTarget(var3, var4);
         if (var8 != null) {
            List var9 = astar(var3, var4, var8);
            if (var9 != null && var9.size() > 1) {
               this.path = simplifyPath(var3, var9);
               this.pathIndex = 1;
               this.stuckCheckPos = var4;
               this.stuckCheckTime = var5 + 3000L;
               this.pathStartTime = var5;
               this.bumpingSince = 0L;
               this.sprintThisPath = this.random.nextFloat() < 0.15F;
               this.nextPitchChange = 0L;
            }
         }
      }
   }

   private void pickGlance(Minecraft var1, EntityPlayerSP var2) {
      EntityPlayer var3 = null;
      double var4 = 144.0;

      for (EntityPlayer var7 : var1.field_71441_e.field_73010_i) {
         if (var7 != var2 && !var7.func_82150_aj() && !Bots.isBot(var1, var7)) {
            double var8 = var7.func_70068_e(var2);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }
      }

      this.glanceTarget = null;
      this.swingsLeft = 0;
      if (var3 != null && this.random.nextFloat() < 0.6F) {
         this.glanceTarget = var3;
         if (this.random.nextFloat() < 0.25F) {
            this.swingsLeft = 1 + this.random.nextInt(3);
            this.nextSwingAt = 0L;
         }

         double var12 = var3.field_70165_t - var2.field_70165_t;
         double var13 = var3.field_70163_u + var3.func_70047_e() - (var2.field_70163_u + var2.func_70047_e());
         double var10 = var3.field_70161_v - var2.field_70161_v;
         this.lookYaw = (float)Math.toDegrees(Math.atan2(-var12, var10));
         this.lookPitch = (float)Math.toDegrees(-Math.atan2(var13, Math.sqrt(var12 * var12 + var10 * var10)));
      } else {
         this.lookYaw = var2.field_70177_z + (this.random.nextFloat() - 0.5F) * 120.0F;
         this.lookPitch = -10.0F + this.random.nextFloat() * 30.0F;
      }

      this.lookYaw = this.lookYaw + (this.random.nextFloat() - 0.5F) * 6.0F;
      this.lookPitch = clampPitch(this.lookPitch + (this.random.nextFloat() - 0.5F) * 4.0F);
   }

   private void swing(EntityPlayerSP var1, float var2, long var3) {
      if (this.swingsLeft > 0 && this.glanceTarget != null) {
         if (this.glanceTarget.field_70128_L || this.glanceTarget.func_70068_e(var1) > 144.0) {
            this.swingsLeft = 0;
         } else if (!(Math.abs(var2) > 12.0F) && var3 >= this.nextSwingAt) {
            leftClick(Minecraft.func_71410_x());
            this.swingsLeft--;
            this.nextSwingAt = var3 + 150L + this.random.nextInt(200);
         }
      }
   }

   private static void leftClick(Minecraft var0) {
      EntityPlayerSP var1 = var0.field_71439_g;
      var1.func_71038_i();
      MovingObjectPosition var2 = var0.field_71476_x;
      if (var2 != null && var0.field_71442_b != null) {
         if (var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g != null) {
            var0.field_71442_b.func_78764_a(var1, var2.field_72308_g);
         } else if (var2.field_72313_a == MovingObjectType.BLOCK) {
            BlockPos var3 = var2.func_178782_a();
            if (var3 != null && !var0.field_71441_e.func_175623_d(var3)) {
               var0.field_71442_b.func_180511_b(var3, var2.field_178784_b);
            }
         }
      }
   }

   private void walk(Minecraft var1, EntityPlayerSP var2, BlockPos var3, long var4) {
      if (var2.field_70123_F) {
         if (this.bumpingSince == 0L) {
            this.bumpingSince = var4;
         } else if (var4 - this.bumpingSince > 400L) {
            this.abandon(var1, var4, 600L);
            return;
         }
      } else {
         this.bumpingSince = 0L;
      }

      if (var4 > this.stuckCheckTime) {
         if (var3.equals(this.stuckCheckPos)) {
            this.abandon(var1, var4, 500L);
            return;
         }

         this.stuckCheckPos = var3;
         this.stuckCheckTime = var4 + 3000L;
      }

      if (var4 - this.pathStartTime > 8000L) {
         this.abandon(var1, var4, 1000L);
      } else {
         BlockPos var6 = this.path.get(this.pathIndex);
         double var7 = var6.func_177958_n() + 0.5 - var2.field_70165_t;
         double var9 = var6.func_177952_p() + 0.5 - var2.field_70161_v;
         double var11 = Math.sqrt(var7 * var7 + var9 * var9);
         boolean var13 = this.pathIndex == this.path.size() - 1;
         if (var11 < (var13 ? 0.6 : 1.0) && Math.abs(var6.func_177956_o() - var2.field_70163_u) <= 1.1) {
            this.pathIndex++;
            if (this.pathIndex >= this.path.size()) {
               this.path = Collections.emptyList();
               this.forward(var1, false);
               this.sprint(var1, false);
               this.restUntil = var4 + 1500L + this.random.nextInt(4500);
               this.nextGlance = var4 + 300L + this.random.nextInt(700);
            }
         } else {
            if (var4 >= this.nextPitchChange) {
               this.cruisePitch = -4.0F + this.random.nextFloat() * 18.0F;
               this.nextPitchChange = var4 + 1500L + this.random.nextInt(2500);
            }

            this.lookYaw = (float)Math.toDegrees(Math.atan2(-var7, var9));
            this.lookPitch = this.cruisePitch;
            float var14 = this.turnTowards(var2, this.lookYaw, this.lookPitch, 0.32F, 14.0F);
            boolean var15 = Math.abs(var14) < 40.0F;
            this.forward(var1, var15);
            this.sprint(var1, var15 && this.sprintThisPath && var11 > 2.0);
            boolean var16 = var6.func_177956_o() > var3.func_177956_o() && var2.field_70122_E && var15;
            if (var16 && !this.activeJump && var4 - this.lastJumpAt > 600.0) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), true);
               this.activeJump = true;
               this.lastJumpAt = var4;
               this.jumpReleaseAt = var4 + 100L;
            }
         }
      }
   }

   private void abandon(Minecraft var1, long var2, long var4) {
      this.path = Collections.emptyList();
      this.bumpingSince = 0L;
      this.forward(var1, false);
      this.sprint(var1, false);
      this.restUntil = var2 + var4;
   }

   private float turnTowards(EntityPlayerSP var1, float var2, float var3, float var4, float var5) {
      float var6 = wrapDegrees(var2 - var1.field_70177_z);
      float var7 = var3 - var1.field_70125_A;
      float var8 = clamp(var6 * var4, -var5, var5);
      float var9 = clamp(var7 * var4 * 0.6F, -var5 * 0.5F, var5 * 0.5F);
      if (Math.abs(var6) > 0.5F) {
         var8 += (this.random.nextFloat() - 0.5F) * 0.4F;
      }

      var1.field_70177_z += var8;
      var1.field_70125_A = clampPitch(var1.field_70125_A + var9);
      return var6 - var8;
   }

   private BlockPos findRandomTarget(World var1, BlockPos var2) {
      for (int var3 = 0; var3 < 30; var3++) {
         double var4 = this.random.nextDouble() * 2.0 * Math.PI;
         int var6 = 6 + this.random.nextInt(9);
         int var7 = var2.func_177958_n() + (int)Math.round(Math.cos(var4) * var6);
         int var8 = var2.func_177952_p() + (int)Math.round(Math.sin(var4) * var6);
         Integer var9 = findWalkableY(var1, var7, var2.func_177956_o(), var8, 2);
         if (var9 != null && openAround(var1, var7, var9, var8)) {
            return new BlockPos(var7, var9, var8);
         }
      }

      return null;
   }

   private static boolean openAround(World var0, int var1, int var2, int var3) {
      for (int[] var7 : DIRS) {
         if (!standable(var0, var1 + var7[0], var2, var3 + var7[1])) {
            return false;
         }
      }

      return true;
   }

   private static Integer findWalkableY(World var0, int var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 <= var4; var5++) {
         if (standable(var0, var1, var2 + var5, var3)) {
            return var2 + var5;
         }

         if (var5 > 0 && standable(var0, var1, var2 - var5, var3)) {
            return var2 - var5;
         }
      }

      return null;
   }

   private static boolean standable(World var0, int var1, int var2, int var3) {
      Block var4 = var0.func_180495_p(new BlockPos(var1, var2 - 1, var3)).func_177230_c();
      Block var5 = var0.func_180495_p(new BlockPos(var1, var2, var3)).func_177230_c();
      Block var6 = var0.func_180495_p(new BlockPos(var1, var2 + 1, var3)).func_177230_c();
      boolean var7 = !(var4 instanceof BlockAir) && !(var4 instanceof BlockLiquid);
      return var7 && var5 instanceof BlockAir && var6 instanceof BlockAir;
   }

   private static List<BlockPos> astar(World var0, BlockPos var1, BlockPos var2) {
      PriorityQueue var3 = new PriorityQueue();
      HashSet var4 = new HashSet();
      HashMap var5 = new HashMap();
      var3.add(new Recovered_1j.Node(var1, 0.0F, heuristic(var1, var2), null));
      var5.put(var1, 0.0F);
      int var6 = 0;

      while (!var3.isEmpty() && var6++ < 1500) {
         Recovered_1j.Node var7 = (Recovered_1j.Node)var3.poll();
         if (!var4.contains(var7.pos)) {
            if (var7.pos.equals(var2) || heuristic(var7.pos, var2) < 1.5F) {
               return reconstructPath(var7);
            }

            var4.add(var7.pos);

            for (BlockPos var9 : neighbors(var0, var7.pos)) {
               if (!var4.contains(var9)) {
                  float var10 = var7.g + moveCost(var0, var7.pos, var9);
                  Float var11 = (Float)var5.get(var9);
                  if (var11 == null || var10 < var11) {
                     var5.put(var9, var10);
                     var3.add(new Recovered_1j.Node(var9, var10, heuristic(var9, var2), var7));
                  }
               }
            }
         }
      }

      return null;
   }

   private static List<BlockPos> neighbors(World var0, BlockPos var1) {
      ArrayList var2 = new ArrayList();

      for (int[] var6 : DIRS) {
         int var7 = var1.func_177958_n() + var6[0];
         int var8 = var1.func_177952_p() + var6[1];
         boolean var9 = var6[0] != 0 && var6[1] != 0;
         if (!var9
            || standable(var0, var1.func_177958_n() + var6[0], var1.func_177956_o(), var1.func_177952_p())
               && standable(var0, var1.func_177958_n(), var1.func_177956_o(), var1.func_177952_p() + var6[1])) {
            Integer var10 = findWalkableY(var0, var7, var1.func_177956_o(), var8, 1);
            if (var10 != null && (!var9 || var10 == var1.func_177956_o())) {
               var2.add(new BlockPos(var7, var10, var8));
            }
         }
      }

      return var2;
   }

   private static float moveCost(World var0, BlockPos var1, BlockPos var2) {
      boolean var3 = var1.func_177958_n() != var2.func_177958_n() && var1.func_177952_p() != var2.func_177952_p();
      float var4 = var3 ? 1.414F : 1.0F;
      var4 += Math.abs(var2.func_177956_o() - var1.func_177956_o()) * 0.5F;

      for (int var5 = 0; var5 < 4; var5++) {
         if (!standable(var0, var2.func_177958_n() + DIRS[var5][0], var2.func_177956_o(), var2.func_177952_p() + DIRS[var5][1])) {
            var4 += 0.6F;
         }
      }

      return var4;
   }

   private static float heuristic(BlockPos var0, BlockPos var1) {
      float var2 = var0.func_177958_n() - var1.func_177958_n();
      float var3 = var0.func_177952_p() - var1.func_177952_p();
      float var4 = var0.func_177956_o() - var1.func_177956_o();
      return (float)Math.sqrt(var2 * var2 + var3 * var3) + Math.abs(var4);
   }

   private static List<BlockPos> reconstructPath(Recovered_1j.Node var0) {
      ArrayList var1 = new ArrayList();

      for (Recovered_1j.Node var2 = var0; var2 != null; var2 = var2.parent) {
         var1.add(0, var2.pos);
      }

      return var1;
   }

   private static List<BlockPos> simplifyPath(World var0, List<BlockPos> var1) {
      if (var1.size() <= 2) {
         return var1;
      }

      ArrayList var2 = new ArrayList();
      var2.add(var1.get(0));
      int var3 = 0;

      while (var3 < var1.size() - 1) {
         int var4 = var3 + 1;

         for (int var5 = var3 + 2; var5 < var1.size(); var5++) {
            if (clearLine(var0, (BlockPos)var1.get(var3), (BlockPos)var1.get(var5))) {
               var4 = var5;
            }
         }

         var2.add(var1.get(var4));
         var3 = var4;
      }

      return var2;
   }

   private static boolean clearLine(World var0, BlockPos var1, BlockPos var2) {
      if (var1.func_177956_o() != var2.func_177956_o()) {
         return false;
      }

      double var3 = var1.func_177958_n() + 0.5;
      double var5 = var1.func_177952_p() + 0.5;
      double var7 = var2.func_177958_n() + 0.5;
      double var9 = var2.func_177952_p() + 0.5;
      double var11 = Math.sqrt((var7 - var3) * (var7 - var3) + (var9 - var5) * (var9 - var5));
      if (var11 < 0.001) {
         return true;
      }

      double var13 = -(var9 - var5) / var11 * 0.35;
      double var15 = (var7 - var3) / var11 * 0.35;
      int var17 = (int)Math.ceil(var11 / 0.25);

      for (int var18 = 0; var18 <= var17; var18++) {
         double var19 = (double)var18 / var17;
         double var21 = var3 + (var7 - var3) * var19;
         double var23 = var5 + (var9 - var5) * var19;

         for (int var25 = -1; var25 <= 1; var25++) {
            int var26 = (int)Math.floor(var21 + var13 * var25);
            int var27 = (int)Math.floor(var23 + var15 * var25);
            if (!standable(var0, var26, var1.func_177956_o(), var27)) {
               return false;
            }
         }
      }

      return true;
   }

   private static float wrapDegrees(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 > 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float clampPitch(float var0) {
      return clamp(var0, -90.0F, 90.0F);
   }

   private static final class Node implements Comparable<Recovered_1j.Node> {
      final BlockPos pos;
      final float g;
      final float h;
      final Recovered_1j.Node parent;

      Node(BlockPos var1, float var2, float var3, Recovered_1j.Node var4) {
         this.pos = var1;
         this.g = var2;
         this.h = var3;
         this.parent = var4;
      }

      public int compareTo(Recovered_1j.Node var1) {
         return Float.compare(this.g + this.h, var1.g + var1.h);
      }
   }
}
