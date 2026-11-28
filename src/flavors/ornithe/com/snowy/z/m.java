package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import com.snowy.util.WorldDraw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_54839583;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_75579916;
import net.minecraft.unmapped.C_76154632;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_86487224;
import net.minecraft.unmapped.C_87686542;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import org.lwjgl.input.Mouse;

public final class m extends Mod {
   public static final int PRIORITY = 92;
   private static final double FIRST_SEEN = 3.0;
   private static final double LOOK_AHEAD = 3.0;
   private static final double INSET = 0.1;
   private final Property range;
   private final Property fov;
   private final Property speed;
   private final Property toEnemies;
   private final Property once;
   private final Property withBlocks;
   private final Property withProjectiles;
   private final Property sneak;
   private final Property showTarget;
   private final Property glow;
   private final Set<Integer> far = new HashSet<>();
   private final Set<Integer> near = new HashSet<>();
   private final Set<Integer> present = new HashSet<>();
   private final Random random = new Random();
   private C_34253829 target;
   private boolean aiming;
   private int returnLeft;
   private int hitInReach = -1;

   public m(Configuration var1) {
      super(
         var1,
         S.d("1edZyNzfJ8Al7756XZ6wSfK29h23QAjXrx8=", -1993134017),
         S.d("t9QXZdsTfJ3bFyZF", -1660042931),
         S.d(
            "07BMKOytcccOkhL7rG26M7/wbfMr89Qd2gSVUWdP8FAgaLFB1Oag+QGs0SR5D8S5mPYAJp3/L1U7c9vv72dyBKper4Gny4jgdRqzWlM4A9meD9BIC/AihCF5GF65bq2D++Dcba5AN2tswW31TOZan+LczA+de2ESx5E=",
            -481323492
         )
      );
      Claims.register(this, 92, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return m.this.aiming && (var1 == Claims.Resource.LOOK || var1 == Claims.Resource.CLICKS);
         }
      });
      this.range = this.dec(
         S.d("FTPU/nmJ5W1tshUGc0g=", -992087418),
         S.d("lFa0Di04nTnzcQ==", 161900884),
         5.0,
         3.0,
         8.0,
         S.d("L74jZXrBXbi5DLq2s4g=", 1281082179),
         S.d(
            "u/sF2kBEQNtw2MkiIFXyEObkSTWzEP/uW/VuwVcv+gvOkq26DP2BXin3f8LQUja7wc6aK+NhEd0YH8qu25VNGCoNKR6Ey8bSLvYTRe0IADSavCI1zt8wgF6V0Ra6dJjNN/M=", -1908273689
         )
      );
      this.fov = this.num(
         S.d("GBWtVxVdl1qYPinCJ1c=", -1028260460),
         S.d("tB9yMn6t", -1492763419),
         360,
         1,
         360,
         S.d("56M=", -1916464606),
         S.d("HhZkh79Mv5+vFw9L2pF+TylmcS4wk24qHFKXzg4rooKYWrlY+X3aGW3cNw58sDNEgSVPRmG0YBBuT+M0+joNc8FFtx5ncrzUBu03m4p6Q9SS8qqE3d4H4mBF2G4=", -1791709558)
      );
      this.speed = this.num(
         S.d("At6glR3iw7x0yw5uuXI=", 67783405),
         S.d("cf1UP6QuDtiVQOwmTf+Wd7tVNGw=", -628623097),
         30,
         1,
         30,
         "",
         S.d("lWsfpVd3SLT3tLAgfijfrTVQZb8NIhjWmlhTtLNzvK5IrBVvdEnwC0xUSRwR99RpZWd51w==", -1737303642)
      );
      this.toEnemies = this.bool(
         S.d("1242JzfYNf3NL6xCFjg=", 64539710),
         S.d("wjOlYMbPI/1Feuf2vJAPrxIRYjPVs2nKOEHnRcXF", 694458477),
         true,
         S.d("eXN2wnsAEmyQRDa+/YIb9XKSZsd28FgXXu2Jldjby0mQLlgHiFc40o4hYcdfjc//WXdMX/GDB5H11vQwZDBJCaq35a6sd1U1myMllR5H9rU08StV7mPENev0lENNMumX", 1359273986)
      );
      this.once = this.bool(
         S.d("wColYyKmk1XxhOCYDdg=", 2086410166),
         S.d("idMcGlnRx9aZ7HSjl/oSIM9+MuT8aJvsqOE=", -2136933998),
         false,
         S.d(
            "VUiGsSKQNC1sehNOzwiASevlDDNN4ELYuZmO/T7YvSS9gvJMId8mtql9hzNqiop1KgfOczA6o0aZuRju5yxD3oE+488X5doIy07y23yrrxUJdEIITKNH2cRktZBevdkEo8hnMrcFUI2stEcxYz20DoBQRSO2gvtVqqBCJhD+4BG/YBeg2xVWFgFPWkW6fADtLqsvXoTII5RndDBO",
            -1215851879
         )
      );
      this.withBlocks = this.bool(
         S.d("v4ORI9tTW+SO7D60eF/kh0Y2jCk=", 1992306282),
         S.d("4KJwmrqqyzwFgEJIaYNjJDQePpxFyDMPqIaDlQ==", -2122568983),
         false,
         S.d("sVBdq7kZGDpY5BZQzg0ygNPGqA9oOmrvfWQ36dqwIaRs2s7kTq+nm0FL7BrUWf64XrGwcyt6MQdP1+pmJ6I+RXL4ZmrN4Lo51jsSy3L6HiqWvCP1", -1263120990)
      );
      this.withProjectiles = this.bool(
         S.d("4E3YWlu+vy2/EVv9aNd7tf8fKgw=", -2015334212),
         S.d("6o8F9k3z1Ll0CYnCsuYHr0cYwF1m02vEqVLmVCt7EnA=", -1824592272),
         false,
         S.d(
            "yiqMGz2kgUpXiUODUpiuuq9qi2L46gYkI37yaHYRMDO5q2jXopZ6rKd9g/Fn3qPiPuRDaKkirqDi8XxxwKEulXKHuOXjhHeNDPitXwuggZtat/YCakx59k0hiYBm3+B7viMhMPSyqQQ=",
            -1811593909
         )
      );
      this.sneak = this.bool(
         S.d("zrzaaOSOj1nKneey4Am9IrON+YA=", 1967085961),
         S.d("SLlBUjM9gm7zLg==", -80498862),
         false,
         S.d(
            "6sbBtZW1B4ZZ8VDvEadLTLOlhnkXUSDwdMayl51D6o9JlWUUMW4rzPJxwoD37Yo0c/5y5NBfsXBXk9Nsr2q1cnO+x/pa8OqyIXtVDS4jEZhe47oMc7+6yvz2JTieptDzVhApn7xuTDfDNwuo4ye8xmBR",
            410594421
         )
      );
      this.showTarget = this.bool(
         S.d("ls4AtWTw183uneHm0l4=", 33605472),
         S.d("B45N74v57v65XJH5ze76loYE3H9q5A==", -233012973),
         true,
         S.d("OPcv9/7874x5pKYK0z2P6UG9a+kOlM10JO4p0uwVFaIZfoXfEzxDT9kzyYc2msKQJWicI29slfwqyzRWal4=", -177173334)
      );
      this.glow = this.bool(
         S.d("KrTqG+b2j9NOfNNVwcs=", -49192736), S.d("cJuSjAwSeVc=", 359384936), true, S.d("rZghzDYL13jZagNYkgVbwqtNOnIqdtl0uTmjLA==", -1606112585)
      );
      this.shownWhen(this.glow, this.whenOn(this.showTarget));
   }

   @SubscribeEvent
   public void onJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.m_20213497().f_28396371) {
         this.far.clear();
         this.near.clear();
         this.hitInReach = -1;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1.phase == TickEvent.Phase.START && var1.player == var3 && var3 != null && this.on()) {
         this.sort(var2, var3);
         boolean var4 = this.aiming;
         this.aiming = false;
         this.target = var2.f_70816363 == null && this.allowed(var3) ? this.find(var2, var3) : null;
         RotationManager var5 = RotationManager.get();
         if (this.target == null) {
            this.hitInReach = -1;
            this.turnBack(var3, var5, var4);
         } else {
            if (turns(var3) && !Claims.blocked(this, Claims.Resource.LOOK)) {
               this.returnLeft = 0;
               float var6 = var5.getSentYaw();
               float var7 = var5.getSentPitch();
               float[] var8 = this.aim(var2, var3, this.target, var6, var7);
               float[] var9 = AngleUtils.step(var6, var7, var8[0], var8[1], this.speed.getInt(30), 1.0F, 0, null);
               float var10 = var2.f_58088711.f_92231362;
               float var11 = AngleUtils.quantize(var9[0], var6, var10, true);
               float var12 = AngleUtils.clampPitch(AngleUtils.quantize(var9[1], var7, var10, false));
               this.aiming = var5.aim(this, 92, var11, var12, true);
            } else {
               this.turnBack(var3, var5, var4);
            }

            if (!TickActions.busy()) {
               if (this.once.getBoolean()) {
                  if (pointedAt(var2, var3, var5.getSentYaw(), var5.getSentPitch()) != this.target) {
                     this.hitInReach = -1;
                  } else if (this.hitInReach != this.target.m_27036738()) {
                     var3.m_68509015();
                     var2.f_17639899.m_41462154(var3, this.target);
                     this.hitInReach = this.target.m_27036738();
                  }
               } else {
                  var3.m_68509015();
                  if (distance(var3, this.target) <= this.range.getDouble(5.0)) {
                     var2.f_17639899.m_41462154(var3, this.target);
                  }
               }
            }
         }
      }
   }

   private void sort(Minecraft var1, C_57778754 var2) {
      this.present.clear();

      for (C_42232651 var4 : var1.f_26407825.f_97717459) {
         if (var4 instanceof C_34253829) {
            Integer var5 = var4.m_27036738();
            this.present.add(var5);
            if (!this.far.contains(var5) && !this.near.contains(var5)) {
               (distance(var2, var4) > 3.0 ? this.far : this.near).add(var5);
            }
         }
      }

      this.far.retainAll(this.present);
      this.near.retainAll(this.present);
   }

   private void turnBack(C_57778754 var1, RotationManager var2, boolean var3) {
      if (var3) {
         this.returnLeft = 3;
      }

      if (this.returnLeft > 0 && !var2.takenOver(this)) {
         float var4 = var2.getSentYaw();
         float var5 = var2.getSentPitch();
         float var6 = 1.0F / this.returnLeft--;
         float var7 = var4 + (var1.f_80130373 - var4) * var6;
         float var8 = var5 + (var1.f_03549461 - var5) * var6;
         if (this.returnLeft > 0) {
            var2.aim(this, 10, var7, var8, true);
         }
      } else {
         this.returnLeft = 0;
      }
   }

   private boolean allowed(C_57778754 var1) {
      if (var1.m_13836848()) {
         return false;
      }

      C_88708284 var2 = var1.m_68650840();
      if (var2 != null) {
         if (!this.withBlocks.getBoolean() && var2.m_23235460() instanceof C_71827890 && Mouse.isButtonDown(1)) {
            return false;
         }

         if (!this.withProjectiles.getBoolean()
            && (
               var2.m_23235460() instanceof C_76154632
                  || var2.m_23235460() instanceof C_87686542
                  || var2.m_23235460() instanceof C_54839583
                  || var2.m_23235460() instanceof C_75579916
                  || var2.m_23235460() instanceof C_86487224
            )) {
            return false;
         }
      }

      return !var1.m_14571956();
   }

   private static boolean turns(C_57778754 var0) {
      C_88708284 var1 = var0.m_68650840();
      return var1 == null
         || var1.f_60602012 < 1
         || !(var1.m_23235460() instanceof C_71827890) && !(var1.m_23235460() instanceof C_76154632) && !(var1.m_23235460() instanceof C_86487224);
   }

   private C_34253829 find(Minecraft var1, C_57778754 var2) {
      if (var2.f_77844715.f_77637162) {
         return null;
      }

      double var3 = this.range.getDouble(5.0) + 3.0;
      int var5 = this.fov.getInt(360);
      C_34253829 var6 = null;
      double var7 = Double.MAX_VALUE;

      for (C_42232651 var10 : var1.f_26407825.f_97717459) {
         if (var10 instanceof C_34253829 && this.far.contains(var10.m_27036738()) && !OwnFireballs.isOurs(var10) && !hasNaN(var10.m_41837471())) {
            double var11 = distance(var2, var10);
            if (!(var11 > var3) && !(var11 >= var7) && !(angleTo(var2, var10) > var5)) {
               var6 = (C_34253829)var10;
               var7 = var11;
            }
         }
      }

      return var6;
   }

   private float[] aim(Minecraft var1, C_57778754 var2, C_34253829 var3, float var4, float var5) {
      if (this.toEnemies.getBoolean()) {
         ArrayList var6 = new ArrayList();

         for (C_40996800 var8 : var1.f_26407825.f_51003174) {
            if (var8 != var2 && var8.f_74213954 == 0 && !var8.m_69151229() && !Teams.isTeammate(var1, var8) && !Bots.isBot(var1, var8)) {
               var6.add(var8);
            }
         }

         final C_57778754 var19 = var2;
         Collections.sort(var6, new Comparator<C_40996800>() {
            public int compare(C_40996800 var1, C_40996800 var2x) {
               return Double.compare(var19.m_10588239(var1), var19.m_10588239(var2x));
            }
         });

         for (C_40996800 var9 : var6) {
            float[] var10 = lookAt(var2, var9.f_78826675, var9.f_31030949 + var9.m_75246573() * 0.6, var9.f_97691941, var4);
            if (this.reaches(var1, var2, var3, var10[0], var10[1])) {
               return var10;
            }
         }
      }

      C_94584382 var18 = var2.m_53162711(1.0F);
      C_82690114 var20 = grown(var3);
      if (var20.m_95858943(var18)) {
         return new float[]{var4, var5};
      }

      double var22 = clamp(var18.f_96140729, var20.f_87518512 + 0.1, var20.f_89130367 - 0.1);
      double var23 = clamp(var18.f_95060918, var20.f_80314167 + 0.1, var20.f_98553650 - 0.1);
      double var12 = clamp(var18.f_88390642, var20.f_85940458 + 0.1, var20.f_24562106 - 0.1);
      float[] var14 = lookAt(var2, var22, var23, var12, var4);
      float var15 = var14[0] - var4;
      float var16 = var14[1] - var5;
      float var17 = 1.0F - 0.5F * Math.max(0.0F, this.random.nextFloat() * 0.2F - 0.1F);
      var15 = Math.abs(var15) <= 1.0F ? 0.0F : var15 * var17;
      var16 = Math.abs(var16) <= 1.0F ? 0.0F : var16 * var17;
      return new float[]{var4 + var15, C_45510667.m_08389758(var5 + var16, -90.0F, 90.0F)};
   }

   private boolean reaches(Minecraft var1, C_57778754 var2, C_34253829 var3, float var4, float var5) {
      if (this.once.getBoolean()) {
         return pointedAt(var1, var2, var4, var5) == var3;
      }

      C_94584382 var6 = var2.m_53162711(1.0F);
      double var7 = this.range.getDouble(5.0);
      C_82690114 var9 = grown(var3);
      return var9.m_95858943(var6) || var9.m_06512568(var6, var6.m_88858529(lookX(var4, var5) * var7, lookY(var5) * var7, lookZ(var4, var5) * var7)) != null;
   }

   private static C_42232651 pointedAt(Minecraft var0, C_57778754 var1, float var2, float var3) {
      double var4 = var0.f_17639899.m_36718273();
      boolean var6 = var0.f_17639899.m_13345205();
      C_94584382 var7 = var1.m_53162711(1.0F);
      double var8 = lookX(var2, var3);
      double var10 = lookY(var3);
      double var12 = lookZ(var2, var3);
      C_24654288 var14 = var0.f_26407825.m_39818017(var7, var7.m_88858529(var8 * var4, var10 * var4, var12 * var4), false, false, true);
      double var15 = var6 ? 6.0 : var4;
      double var17 = var14 != null ? var14.f_94083482.m_74339345(var7) : var15;
      C_94584382 var19 = var7.m_88858529(var8 * var15, var10 * var15, var12 * var15);
      C_42232651 var20 = null;
      C_94584382 var21 = null;
      double var22 = var17;

      for (C_42232651 var26 : var0.f_26407825
         .m_31939869(var1, var1.m_41837471().m_92810883(var8 * var15, var10 * var15, var12 * var15).m_76425512(1.0, 1.0, 1.0))) {
         if (var26.m_23617273() && (!(var26 instanceof C_40996800) || !((C_40996800)var26).m_13836848())) {
            float var27 = var26.m_27118460();
            C_82690114 var28 = var26.m_41837471().m_76425512(var27, var27, var27);
            C_24654288 var29 = var28.m_06512568(var7, var19);
            if (var28.m_95858943(var7)) {
               if (var22 >= 0.0) {
                  var20 = var26;
                  var21 = var29 == null ? var7 : var29.f_94083482;
                  var22 = 0.0;
               }
            } else if (var29 != null) {
               double var30 = var7.m_74339345(var29.f_94083482);
               if (var30 < var22 || var22 == 0.0) {
                  if (var26 != var1.f_03824457 || var1.canRiderInteract()) {
                     var20 = var26;
                     var21 = var29.f_94083482;
                     var22 = var30;
                  } else if (var22 == 0.0) {
                     var20 = var26;
                     var21 = var29.f_94083482;
                  }
               }
            }
         }
      }

      if (var20 != null && !var6 && var4 > 3.0 && var7.m_74339345(var21) > 3.0) {
         return null;
      } else {
         return var20 == null || !(var22 < var17) && var14 != null ? null : var20;
      }
   }

   private static double lookX(float var0, float var1) {
      return C_45510667.m_61414107(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -C_45510667.m_64246150(-var1 * (float) (Math.PI / 180.0));
   }

   private static double lookY(float var0) {
      return C_45510667.m_61414107(-var0 * (float) (Math.PI / 180.0));
   }

   private static double lookZ(float var0, float var1) {
      return C_45510667.m_64246150(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI) * -C_45510667.m_64246150(-var1 * (float) (Math.PI / 180.0));
   }

   private static C_82690114 grown(C_42232651 var0) {
      float var1 = var0.m_27118460();
      return var0.m_41837471().m_76425512(var1, var1, var1);
   }

   private static double distance(C_57778754 var0, C_42232651 var1) {
      C_94584382 var2 = var0.m_53162711(1.0F);
      C_82690114 var3 = grown(var1);
      if (var3.m_95858943(var2)) {
         return 0.0;
      }

      double var4 = clamp(var2.f_96140729, var3.f_87518512, var3.f_89130367) - var2.f_96140729;
      double var6 = clamp(var2.f_95060918, var3.f_80314167, var3.f_98553650) - var2.f_95060918;
      double var8 = clamp(var2.f_88390642, var3.f_85940458, var3.f_24562106) - var2.f_88390642;
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   private static float angleTo(C_57778754 var0, C_42232651 var1) {
      C_94584382 var2 = var0.m_53162711(1.0F);
      if (grown(var1).m_95858943(var2)) {
         return 0.0F;
      }

      float var3 = (float)Math.toDegrees(Math.atan2(var1.f_97691941 - var2.f_88390642, var1.f_78826675 - var2.f_96140729)) - 90.0F;
      return Math.abs(C_45510667.m_83449261(var3 - var0.f_80130373)) * 2.0F;
   }

   private static boolean hasNaN(C_82690114 var0) {
      return Double.isNaN(var0.f_87518512)
         || Double.isNaN(var0.f_80314167)
         || Double.isNaN(var0.f_85940458)
         || Double.isNaN(var0.f_89130367)
         || Double.isNaN(var0.f_98553650)
         || Double.isNaN(var0.f_24562106);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] lookAt(C_57778754 var0, double var1, double var3, double var5, float var7) {
      C_94584382 var8 = var0.m_53162711(1.0F);
      double var9 = var1 - var8.f_96140729;
      double var11 = var3 - var8.f_95060918;
      double var13 = var5 - var8.f_88390642;
      double var15 = Math.sqrt(var9 * var9 + var13 * var13);
      float var17 = (float)Math.toDegrees(Math.atan2(var13, var9)) - 90.0F;
      float var18 = (float)(-Math.toDegrees(Math.atan2(var11, var15)));
      return new float[]{var7 + C_45510667.m_83449261(var17 - var7), C_45510667.m_08389758(var18, -90.0F, 90.0F)};
   }

   @Override
   protected void onInput(C_54206210 var1) {
      if (this.aiming && this.sneak.getBoolean() && !var1.f_28813338) {
         var1.f_28813338 = true;
         var1.f_81168741 *= 0.3F;
         var1.f_54482307 *= 0.3F;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      C_34253829 var2 = this.target;
      if (this.on() && this.showTarget.getBoolean() && var2 != null && !var2.f_42219270) {
         float var3 = GameAccess.renderPartialTicks();
         C_82690114 var4 = WorldDraw.box(var2, var3, 0.1);
         int var5 = WorldDraw.themeTop();
         int var6 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var4, WorldDraw.withAlpha(var5, 42), WorldDraw.withAlpha(var6, 20));
         WorldDraw.box(var4, var5, var6, 1.0F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.aiming = false;
      this.target = null;
      this.far.clear();
      this.near.clear();
      this.hitInReach = -1;
   }
}
