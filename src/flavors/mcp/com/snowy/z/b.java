package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class b {
   private static final double PEARL_DRAG = 0.99;
   private static final double PEARL_GRAVITY = 0.03;
   private static final int PREDICT_MAX_TICKS = 200;
   private static final double THROWER_RADIUS = 3.0;
   private static final int TRACE_BACK_TICKS = 80;
   private final Recovered_4 config;
   private final a model;
   private final Map<String, LinkedList<double[]>> throwPoints = new HashMap<>();
   private final Set<Integer> answered = new HashSet<>();
   private final Set<Integer> seen = new HashSet<>();
   private final Set<Integer> teammatePearls = new HashSet<>();
   private final Set<Integer> ownPearls = new HashSet<>();
   private final Map<Integer, String> throwerName = new HashMap<>();
   private int targetId = -1;
   private Vec3 interceptPoint;
   private double ticksToIntercept = -1.0;
   private int agreement;
   private boolean hadTarget;
   private boolean targetFresh;
   private int launchDelay = 1;
   private int pearlsSeen;
   private String lastReject = S.d("a30=", 416146076);
   private final Map<Integer, String> cantReach = new HashMap<>();
   private static final int VELOCITY_WINDOW = 4;
   private final Map<Integer, LinkedList<double[]>> tracks = new HashMap<>();

   public void setLaunchDelay(int var1) {
      this.launchDelay = var1;
   }

   public b(Recovered_4 var1, a var2) {
      this.config = var1;
      this.model = var2;
   }

   public void reset() {
      this.answered.clear();
      this.seen.clear();
      this.teammatePearls.clear();
      this.ownPearls.clear();
      this.throwerName.clear();
      this.clearTarget();
      this.hadTarget = false;
      this.tracks.clear();
      this.throwPoints.clear();
   }

   public void clearTarget() {
      this.targetId = -1;
      this.interceptPoint = null;
      this.ticksToIntercept = -1.0;
      this.agreement = 0;
      this.targetFresh = false;
   }

   public int getTargetId() {
      return this.targetId;
   }

   public Vec3 getInterceptPoint() {
      return this.interceptPoint;
   }

   public double getTicksToIntercept() {
      return this.ticksToIntercept;
   }

   public boolean isStable() {
      return this.agreement >= 2 || this.agreement >= 1 && this.targetFresh;
   }

   public int getAgreement() {
      return this.agreement;
   }

   public int getPearlsSeen() {
      return this.pearlsSeen;
   }

   public String getLastReject() {
      return this.lastReject;
   }

   public Map<Integer, String> cantReach() {
      return this.cantReach;
   }

   public void markAnswered(int var1) {
      this.answered.add(var1);
   }

   public void tick(Vec3 var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.targetId != -1) {
         Entity var3 = var2.theWorld.getEntityByID(this.targetId);
         if (var3 == null || var3.isDead) {
            this.clearTarget();
         }
      }

      this.recordThrowPoints(var2);
      Vec3 var27 = new Vec3(var2.thePlayer.posX, var2.thePlayer.posY, var2.thePlayer.posZ);
      this.pearlsSeen = 0;
      this.lastReject = S.d("Qws=", -212025077);
      this.cantReach.clear();
      HashSet var4 = new HashSet();
      int var5 = -1;
      Vec3 var6 = null;
      double var7 = Double.MAX_VALUE;
      double var9 = Double.MAX_VALUE;
      boolean var11 = false;

      for (Object var13 : var2.theWorld.loadedEntityList) {
         Entity var14 = (Entity)var13;
         if (var14 instanceof EntityEnderPearl) {
            this.pearlsSeen++;
            Integer var15 = var14.getEntityId();
            var4.add(var15);
            if (this.seen.add(var15)) {
               this.identifyThrower(var2, var15, var14);
            }

            boolean var16 = this.ownPearls.contains(var15) || var14.ticksExisted <= 4 && var2.thePlayer.getDistanceSqToEntity(var14) < 9.0;
            if (var16 && !this.config.self()) {
               this.lastReject = S.d("QUuW9FRdEKmMwCil2VJ/L1PkP8JUpTu7", -1761714275);
            } else if (this.config.ignoreTeammates() && this.teammatePearls.contains(var15)) {
               this.lastReject = S.d("xjeB4tcUkH1nGx5MmtqScxElZ+g=", 15509158) + this.throwerName.get(var15);
            } else if (this.answered.contains(var15)) {
               this.lastReject = S.d("xUw19kPViNVbJ3qoKjDIXbQzv3MZLJ/bErZGTtFM6i4=", 303101539);
            } else {
               double[] var17 = this.velocityOf(var14, var15);
               double var18 = var17[0] * var17[0] + var17[1] * var17[1] + var17[2] * var17[2];
               if (var18 < 4.0E-4) {
                  this.lastReject = S.d("egFWy8aFJVgf5EEx2ZZt0H4MnDcP+5CY2c4=", -2112567601);
               } else {
                  Object[] var20 = this.predictIntercept(var14, var17, var1);
                  if (var20 == null) {
                     this.lastReject = S.d("lxS1V0isLDEh4/ZB+M4xDeVXTebBXA==", 120147493);
                     LinkedList var28 = this.tracks.get(var15);
                     if (!var16 && var28 != null && var28.size() >= 2 && this.predictLanding(var14, var17) != null) {
                        this.cantReach.put(var15, this.throwerName.get(var15));
                     }
                  } else {
                     Object[] var21 = this.predictLanding(var14, var17);
                     double var22;
                     if (var16) {
                        if (var21 != null) {
                           this.lastReject = S.d("KdseGQ2lmaHS1WOHFaioAi6TYMHndwfco6d8pg8kqDodeKVm69K88qcBVbPWog==", -177753973);
                           continue;
                        }

                        var22 = new Vec3(var14.posX, var14.posY, var14.posZ).distanceTo(var27);
                     } else {
                        if (var21 == null) {
                           this.lastReject = S.d("3ochjDlLJtuBHeZJYFvVDE3ffHrwZuNVp+ozkzEhW/dPbXN4y3A=", 907215180);
                           continue;
                        }

                        Vec3 var24 = (Vec3)var21[0];
                        var22 = var24.distanceTo(var27);
                        if (this.config.ignoreTeammates() && !this.throwerName.containsKey(var15) && this.nearTeammate(var2, var24, 4.0)) {
                           this.lastReject = S.d("alMgdPGFN+OvmpKWKJkLaaHB1AMb0FaekzcAQ/yzYGfUwqKPtxk=", -922386721);
                           continue;
                        }
                     }

                     double var29 = (Double)var20[1];
                     if (var29 < var7 || var29 == var7 && var22 < var9) {
                        var5 = var14.getEntityId();
                        var6 = (Vec3)var20[0];
                        var7 = var29;
                        var9 = var22;
                        LinkedList var26 = this.tracks.get(var15);
                        var11 = var14.ticksExisted <= 2 && var26 != null && var26.size() < 2;
                     }
                  }
               }
            }
         }
      }

      this.tracks.keySet().retainAll(var4);
      if (var5 == -1) {
         this.clearTarget();
         this.hadTarget = false;
      } else {
         if (var5 != this.targetId) {
            this.targetId = var5;
            this.agreement = 0;
         }

         this.agreement = this.hadTarget && Math.abs(var7 - this.ticksToIntercept) <= 2.0 ? this.agreement + 1 : 1;
         this.interceptPoint = var6;
         this.ticksToIntercept = var7;
         this.targetFresh = var11;
         this.hadTarget = true;
      }
   }

   private double[] velocityOf(Entity var1, Integer var2) {
      LinkedList var3 = this.tracks.get(var2);
      if (var3 == null) {
         var3 = new LinkedList();
         this.tracks.put(var2, var3);
      }

      var3.addLast(new double[]{var1.posX, var1.posY, var1.posZ});

      while (var3.size() > 4) {
         var3.removeFirst();
      }

      if (var3.size() < 2) {
         return new double[]{var1.motionX, var1.motionY, var1.motionZ};
      }

      double[] var4 = (double[])var3.getFirst();
      double[] var5 = (double[])var3.getLast();
      int var6 = var3.size() - 1;
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 1.0;

      for (int var13 = 0; var13 < var6; var13++) {
         var9 += var7;
         var7 += var11;
         var11 *= 0.99;
      }

      double[] var19 = new double[3];

      for (int var14 = 0; var14 < 3; var14++) {
         double var15 = var14 == 1 ? 0.03 : 0.0;
         double var17 = (var5[var14] - var4[var14] + var15 * var9) / var7;
         var19[var14] = var11 * var17 - var15 * var7;
      }

      return var19;
   }

   private Object[] predictLanding(Entity var1, double[] var2) {
      double var3 = var1.posX;
      double var5 = var1.posY;
      double var7 = var1.posZ;
      double var9 = var2[0];
      double var11 = var2[1];
      double var13 = var2[2];

      for (int var15 = 1; var15 <= 200; var15++) {
         Vec3 var16 = this.traceStep(var3, var5, var7, var9, var11, var13);
         if (var16 != null) {
            return new Object[]{var16, var15};
         }

         var3 += var9;
         var5 += var11;
         var7 += var13;
         var9 *= 0.99;
         var13 *= 0.99;
         var11 = var11 * 0.99 - 0.03;
         if (var5 < 0.0) {
            return null;
         }
      }

      return null;
   }

   private Object[] predictIntercept(Entity var1, double[] var2, Vec3 var3) {
      double var4 = var1.posX;
      double var6 = var1.posY;
      double var8 = var1.posZ;
      double var10 = var2[0];
      double var12 = var2[1];
      double var14 = var2[2];
      Vec3 var16 = new Vec3(var4, var6, var8);
      double var17 = -(this.model.leadFlightTicksToExact(var3, var16) + this.launchDelay);

      for (int var19 = 1; var19 <= 200; var19++) {
         Vec3 var20 = this.traceStep(var4, var6, var8, var10, var12, var14);
         boolean var21 = var20 != null;
         if (var21) {
            var4 = var20.xCoord;
            var6 = var20.yCoord;
            var8 = var20.zCoord;
         } else {
            var4 += var10;
            var6 += var12;
            var8 += var14;
         }

         if (var6 < 0.0) {
            return null;
         }

         Vec3 var22 = new Vec3(var4, var6, var8);
         double var23 = var19 - (this.model.leadFlightTicksToExact(var3, var22) + this.launchDelay);
         if (var23 >= 0.0) {
            double var25 = var23 - var17;
            double var27 = var25 <= 1.0E-9 ? 1.0 : -var17 / var25;
            var27 = var27 < 0.0 ? 0.0 : (var27 > 1.0 ? 1.0 : var27);
            return new Object[]{between(var16, var22, var27), var19 - 1 + var27};
         }

         if (var21) {
            return null;
         }

         var16 = var22;
         var17 = var23;
         var10 *= 0.99;
         var14 *= 0.99;
         var12 = var12 * 0.99 - 0.03;
      }

      return null;
   }

   private static Vec3 between(Vec3 var0, Vec3 var1, double var2) {
      return new Vec3(
         var0.xCoord + (var1.xCoord - var0.xCoord) * var2, var0.yCoord + (var1.yCoord - var0.yCoord) * var2, var0.zCoord + (var1.zCoord - var0.zCoord) * var2
      );
   }

   private Vec3 traceStep(double var1, double var3, double var5, double var7, double var9, double var11) {
      MovingObjectPosition var13 = Minecraft.getMinecraft()
         .theWorld
         .rayTraceBlocks(new Vec3(var1, var3, var5), new Vec3(var1 + var7, var3 + var9, var5 + var11), false, true, false);
      return var13 == null ? null : var13.hitVec;
   }

   private void identifyThrower(Minecraft var1, Integer var2, Entity var3) {
      EntityPlayer var4 = null;
      double var5 = 9.0;

      for (Object var8 : var1.theWorld.playerEntities) {
         EntityPlayer var9 = (EntityPlayer)var8;
         double var10 = var9.posX - var3.posX;
         double var12 = var9.posY + var9.getEyeHeight() - 0.1 - var3.posY;
         double var14 = var9.posZ - var3.posZ;
         double var16 = var10 * var10 + var12 * var12 + var14 * var14;
         if (var16 < var5) {
            var5 = var16;
            var4 = var9;
         }
      }

      if (var4 == null) {
         var4 = this.traceBack(var1, var3);
      }

      if (var4 != null) {
         this.throwerName.put(var2, var4.getName());
         if (var4 == var1.thePlayer) {
            this.ownPearls.add(var2);
         } else if (this.isTeammate(var1, var4)) {
            this.teammatePearls.add(var2);
         }
      }
   }

   private EntityPlayer traceBack(Minecraft var1, Entity var2) {
      double var3 = var2.posX;
      double var5 = var2.posY;
      double var7 = var2.posZ;
      double var9 = var2.motionX;
      double var11 = var2.motionY;
      double var13 = var2.motionZ;
      EntityPlayer var15 = null;
      double var16 = 9.0;

      for (int var18 = 1; var18 <= 80; var18++) {
         var9 /= 0.99;
         var13 /= 0.99;
         var11 = (var11 + 0.03) / 0.99;
         var3 -= var9;
         var5 -= var11;
         var7 -= var13;

         for (Object var20 : var1.theWorld.playerEntities) {
            EntityPlayer var21 = (EntityPlayer)var20;
            LinkedList var22 = this.throwPoints.get(var21.getName());
            if (var22 != null && var22.size() > var18) {
               double[] var23 = (double[])var22.get(var22.size() - 1 - var18);
               double var24 = var23[0] - var3;
               double var26 = var23[1] - var5;
               double var28 = var23[2] - var7;
               double var30 = var24 * var24 + var26 * var26 + var28 * var28;
               if (var30 < var16) {
                  var16 = var30;
                  var15 = var21;
               }
            }
         }
      }

      return var15;
   }

   private void recordThrowPoints(Minecraft var1) {
      HashSet var2 = new HashSet();

      for (Object var4 : var1.theWorld.playerEntities) {
         EntityPlayer var5 = (EntityPlayer)var4;
         String var6 = var5.getName();
         var2.add(var6);
         LinkedList var7 = this.throwPoints.get(var6);
         if (var7 == null) {
            var7 = new LinkedList();
            this.throwPoints.put(var6, var7);
         }

         var7.addLast(new double[]{var5.posX, var5.posY + var5.getEyeHeight() - 0.1, var5.posZ});

         while (var7.size() > 81) {
            var7.removeFirst();
         }
      }

      this.throwPoints.keySet().retainAll(var2);
   }

   public String getTargetThrower() {
      Integer var1 = this.targetId;
      String var2 = this.throwerName.get(var1);
      if (var2 == null) {
         return this.targetId == -1
            ? S.d("5Xg=", -956955397)
            : S.d("Ll7wXmkCKxGeu6ujU33HxObQJnlETItFQ1SbhaamnRfW9/D+Q7xt789M2SpYdRaGuCRpAaF8sCasOr3VaiZs1T9TsKE=", -1278209056);
      }

      Minecraft var3 = Minecraft.getMinecraft();
      EntityPlayer var4 = null;

      for (Object var6 : var3.theWorld.playerEntities) {
         EntityPlayer var7 = (EntityPlayer)var6;
         if (var2.equals(var7.getName())) {
            var4 = var7;
            break;
         }
      }

      return var2
         + S.d("r8aJ9tKr0fn/YLxuOnA=", 1505499294)
         + this.teamLabel(var4)
         + S.d("0bw9BecsIzM=", -1051575179)
         + this.teamLabel(var3.thePlayer)
         + S.d("YIH/Jg6No6s=", 1992524237)
         + (this.teammatePearls.contains(var1) ? S.d("Ecrtavr5jqbOiVrY+lXxDg==", -402738755) : S.d("RGCIcmxpYyw+2r9IykJEK89mNayaoi4Zax0AEg==", 966826184));
   }

   private boolean nearTeammate(Minecraft var1, Vec3 var2, double var3) {
      for (Object var6 : var1.theWorld.playerEntities) {
         EntityPlayer var7 = (EntityPlayer)var6;
         if (var7 != var1.thePlayer && this.isTeammate(var1, var7) && var2.distanceTo(new Vec3(var7.posX, var7.posY, var7.posZ)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private boolean isTeammate(Minecraft var1, EntityPlayer var2) {
      try {
         Team var3 = Teams.ownTeam(var1);
         Team var4 = var2.getTeam();
         if (var3 == null || var4 == null) {
            return false;
         }

         if (var3.isSameTeam(var4)) {
            return true;
         }

         String var5 = colourOf(var3);
         return var5 != null && var5.equals(colourOf(var4));
      } catch (Throwable var6) {
         return false;
      }
   }

   private static String colourOf(Team var0) {
      String var1;
      try {
         var1 = var0.formatString("");
      } catch (Throwable var4) {
         return null;
      }

      if (var1 == null) {
         return null;
      }

      for (int var2 = 0; var2 + 1 < var1.length(); var2++) {
         if (var1.charAt(var2) == 167) {
            char var3 = Character.toLowerCase(var1.charAt(var2 + 1));
            if (S.d("EvtLX2lNsbOQkoYeG5/LEMyPjgv1LKla+kZcf8OyzJw=", -1862154130).indexOf(var3) >= 0) {
               return String.valueOf(var3);
            }
         }
      }

      return null;
   }

   private String teamLabel(EntityPlayer var1) {
      if (var1 == null) {
         return S.d("7DU=", 1937343565);
      }

      Team var2;
      try {
         var2 = var1.getTeam();
      } catch (Throwable var4) {
         return S.d("eFM=", 1877478321);
      }

      if (var2 == null) {
         return S.d("j7dFyoqORmk=", -1814526044);
      }

      String var3 = colourOf(var2);
      return var2.getRegisteredName() + (var3 == null ? "" : S.d("Z8znIg==", -1666428865) + var3);
   }
}
