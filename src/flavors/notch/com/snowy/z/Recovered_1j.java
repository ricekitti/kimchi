package com.snowy.z;

import com.snowy.util.Bots;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

final class Recovered_1j {
   private static final int[][] DIRS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   private static final double BODY = 0.35;
   private static final double JUMP_GAP_MS = 600.0;
   private final Random random = new Random();
   private List<cj> path = Collections.emptyList();
   private int pathIndex;
   private long restUntil;
   private long pathStartTime;
   private cj stuckCheckPos;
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
   private wn glanceTarget;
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
      ave var1 = ave.A();
      if (this.activeForward) {
         avb.a(var1.t.Y.i(), false);
         this.activeForward = false;
      }

      if (this.activeJump) {
         avb.a(var1.t.ac.i(), false);
         this.activeJump = false;
      }

      if (this.activeSprint) {
         avb.a(var1.t.ae.i(), false);
         this.activeSprint = false;
      }

      this.jumpReleaseAt = 0L;
   }

   private void forward(ave var1, boolean var2) {
      if (var2 != this.activeForward) {
         avb.a(var1.t.Y.i(), var2);
         this.activeForward = var2;
      }
   }

   private void sprint(ave var1, boolean var2) {
      if (var2 != this.activeSprint) {
         avb.a(var1.t.ae.i(), var2);
         this.activeSprint = var2;
      }
   }

   void tick(ave var1, long var2) {
      bew var4 = var1.h;
      bdb var5 = var1.f;
      if (var4 != null && var5 != null) {
         if (this.jumpReleaseAt != 0L && var2 >= this.jumpReleaseAt) {
            avb.a(var1.t.ac.i(), false);
            this.activeJump = false;
            this.jumpReleaseAt = 0L;
         }

         if (!this.hasLook) {
            this.lookYaw = var4.y;
            this.lookPitch = var4.z;
            this.hasLook = true;
         }

         cj var6 = new cj(var4.s, var4.t, var4.u);
         if (!this.path.isEmpty() && this.pathIndex < this.path.size()) {
            this.walk(var1, var4, var6, var2);
         } else {
            this.rest(var1, var4, var5, var6, var2);
         }
      }
   }

   private void rest(ave var1, bew var2, adm var3, cj var4, long var5) {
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
         cj var8 = this.findRandomTarget(var3, var4);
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

   private void pickGlance(ave var1, bew var2) {
      wn var3 = null;
      double var4 = 144.0;

      for (wn var7 : var1.f.j) {
         if (var7 != var2 && !var7.ax() && !Bots.isBot(var1, var7)) {
            double var8 = var7.h(var2);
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

         double var12 = var3.s - var2.s;
         double var13 = var3.t + var3.aS() - (var2.t + var2.aS());
         double var10 = var3.u - var2.u;
         this.lookYaw = (float)Math.toDegrees(Math.atan2(-var12, var10));
         this.lookPitch = (float)Math.toDegrees(-Math.atan2(var13, Math.sqrt(var12 * var12 + var10 * var10)));
      } else {
         this.lookYaw = var2.y + (this.random.nextFloat() - 0.5F) * 120.0F;
         this.lookPitch = -10.0F + this.random.nextFloat() * 30.0F;
      }

      this.lookYaw = this.lookYaw + (this.random.nextFloat() - 0.5F) * 6.0F;
      this.lookPitch = clampPitch(this.lookPitch + (this.random.nextFloat() - 0.5F) * 4.0F);
   }

   private void swing(bew var1, float var2, long var3) {
      if (this.swingsLeft > 0 && this.glanceTarget != null) {
         if (this.glanceTarget.I || this.glanceTarget.h(var1) > 144.0) {
            this.swingsLeft = 0;
         } else if (!(Math.abs(var2) > 12.0F) && var3 >= this.nextSwingAt) {
            leftClick(ave.A());
            this.swingsLeft--;
            this.nextSwingAt = var3 + 150L + this.random.nextInt(200);
         }
      }
   }

   private static void leftClick(ave var0) {
      bew var1 = var0.h;
      var1.bw();
      auh var2 = var0.s;
      if (var2 != null && var0.c != null) {
         if (var2.a == auh.a.c && var2.d != null) {
            var0.c.a(var1, var2.d);
         } else if (var2.a == auh.a.b) {
            cj var3 = var2.a();
            if (var3 != null && !var0.f.d(var3)) {
               var0.c.b(var3, var2.b);
            }
         }
      }
   }

   private void walk(ave var1, bew var2, cj var3, long var4) {
      if (var2.D) {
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
         cj var6 = this.path.get(this.pathIndex);
         double var7 = var6.n() + 0.5 - var2.s;
         double var9 = var6.p() + 0.5 - var2.u;
         double var11 = Math.sqrt(var7 * var7 + var9 * var9);
         boolean var13 = this.pathIndex == this.path.size() - 1;
         if (var11 < (var13 ? 0.6 : 1.0) && Math.abs(var6.o() - var2.t) <= 1.1) {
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
            boolean var16 = var6.o() > var3.o() && var2.C && var15;
            if (var16 && !this.activeJump && var4 - this.lastJumpAt > 600.0) {
               avb.a(var1.t.ac.i(), true);
               this.activeJump = true;
               this.lastJumpAt = var4;
               this.jumpReleaseAt = var4 + 100L;
            }
         }
      }
   }

   private void abandon(ave var1, long var2, long var4) {
      this.path = Collections.emptyList();
      this.bumpingSince = 0L;
      this.forward(var1, false);
      this.sprint(var1, false);
      this.restUntil = var2 + var4;
   }

   private float turnTowards(bew var1, float var2, float var3, float var4, float var5) {
      float var6 = wrapDegrees(var2 - var1.y);
      float var7 = var3 - var1.z;
      float var8 = clamp(var6 * var4, -var5, var5);
      float var9 = clamp(var7 * var4 * 0.6F, -var5 * 0.5F, var5 * 0.5F);
      if (Math.abs(var6) > 0.5F) {
         var8 += (this.random.nextFloat() - 0.5F) * 0.4F;
      }

      var1.y += var8;
      var1.z = clampPitch(var1.z + var9);
      return var6 - var8;
   }

   private cj findRandomTarget(adm var1, cj var2) {
      for (int var3 = 0; var3 < 30; var3++) {
         double var4 = this.random.nextDouble() * 2.0 * Math.PI;
         int var6 = 6 + this.random.nextInt(9);
         int var7 = var2.n() + (int)Math.round(Math.cos(var4) * var6);
         int var8 = var2.p() + (int)Math.round(Math.sin(var4) * var6);
         Integer var9 = findWalkableY(var1, var7, var2.o(), var8, 2);
         if (var9 != null && openAround(var1, var7, var9, var8)) {
            return new cj(var7, var9, var8);
         }
      }

      return null;
   }

   private static boolean openAround(adm var0, int var1, int var2, int var3) {
      for (int[] var7 : DIRS) {
         if (!standable(var0, var1 + var7[0], var2, var3 + var7[1])) {
            return false;
         }
      }

      return true;
   }

   private static Integer findWalkableY(adm var0, int var1, int var2, int var3, int var4) {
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

   private static boolean standable(adm var0, int var1, int var2, int var3) {
      afh var4 = var0.p(new cj(var1, var2 - 1, var3)).c();
      afh var5 = var0.p(new cj(var1, var2, var3)).c();
      afh var6 = var0.p(new cj(var1, var2 + 1, var3)).c();
      boolean var7 = !(var4 instanceof aey) && !(var4 instanceof ahv);
      return var7 && var5 instanceof aey && var6 instanceof aey;
   }

   private static List<cj> astar(adm var0, cj var1, cj var2) {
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

            for (cj var9 : neighbors(var0, var7.pos)) {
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

   private static List<cj> neighbors(adm var0, cj var1) {
      ArrayList var2 = new ArrayList();

      for (int[] var6 : DIRS) {
         int var7 = var1.n() + var6[0];
         int var8 = var1.p() + var6[1];
         boolean var9 = var6[0] != 0 && var6[1] != 0;
         if (!var9 || standable(var0, var1.n() + var6[0], var1.o(), var1.p()) && standable(var0, var1.n(), var1.o(), var1.p() + var6[1])) {
            Integer var10 = findWalkableY(var0, var7, var1.o(), var8, 1);
            if (var10 != null && (!var9 || var10 == var1.o())) {
               var2.add(new cj(var7, var10, var8));
            }
         }
      }

      return var2;
   }

   private static float moveCost(adm var0, cj var1, cj var2) {
      boolean var3 = var1.n() != var2.n() && var1.p() != var2.p();
      float var4 = var3 ? 1.414F : 1.0F;
      var4 += Math.abs(var2.o() - var1.o()) * 0.5F;

      for (int var5 = 0; var5 < 4; var5++) {
         if (!standable(var0, var2.n() + DIRS[var5][0], var2.o(), var2.p() + DIRS[var5][1])) {
            var4 += 0.6F;
         }
      }

      return var4;
   }

   private static float heuristic(cj var0, cj var1) {
      float var2 = var0.n() - var1.n();
      float var3 = var0.p() - var1.p();
      float var4 = var0.o() - var1.o();
      return (float)Math.sqrt(var2 * var2 + var3 * var3) + Math.abs(var4);
   }

   private static List<cj> reconstructPath(Recovered_1j.Node var0) {
      ArrayList var1 = new ArrayList();

      for (Recovered_1j.Node var2 = var0; var2 != null; var2 = var2.parent) {
         var1.add(0, var2.pos);
      }

      return var1;
   }

   private static List<cj> simplifyPath(adm var0, List<cj> var1) {
      if (var1.size() <= 2) {
         return var1;
      }

      ArrayList var2 = new ArrayList();
      var2.add(var1.get(0));
      int var3 = 0;

      while (var3 < var1.size() - 1) {
         int var4 = var3 + 1;

         for (int var5 = var3 + 2; var5 < var1.size(); var5++) {
            if (clearLine(var0, (cj)var1.get(var3), (cj)var1.get(var5))) {
               var4 = var5;
            }
         }

         var2.add(var1.get(var4));
         var3 = var4;
      }

      return var2;
   }

   private static boolean clearLine(adm var0, cj var1, cj var2) {
      if (var1.o() != var2.o()) {
         return false;
      }

      double var3 = var1.n() + 0.5;
      double var5 = var1.p() + 0.5;
      double var7 = var2.n() + 0.5;
      double var9 = var2.p() + 0.5;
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
            if (!standable(var0, var26, var1.o(), var27)) {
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
      final cj pos;
      final float g;
      final float h;
      final Recovered_1j.Node parent;

      Node(cj var1, float var2, float var3, Recovered_1j.Node var4) {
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
