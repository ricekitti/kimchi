package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

final class Recovered_32 {
   private static final double AIR_PUSH_FROM = 11.0;
   private static final double REACH = 3.0;
   private static final int LAST_HIT_TICKS = 40;
   private static Recovered_32 instance;
   private final Property reduceTicks;
   private final Property whileBlocking;
   private final Property hardReset;
   private final Property forceReduce;
   private final Property autoSprint;
   private boolean resetPending;
   private double resetSpeed;
   private boolean jumpHeld;
   private boolean forwardHeld;
   private long forwardUntil;
   private int ticks = -1;
   private int attackedTick = Integer.MIN_VALUE;
   private int lastHitId = -1;
   private int lastHitTick = Integer.MIN_VALUE;
   private boolean attacking;

   Recovered_32(Configuration var1, String var2) {
      Claims.register(this, 55, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return false;
         }
      });
      instance = this;
      this.reduceTicks = var1.get(
         var2,
         S.d("KL5tiUXzwHkSb3ajbHbI5JN0wBxpmnr8", 892222584),
         3,
         S.d("NsBX236VUYWJpEJLKkSdzLYClRnVzmnV441/QKzVJ1RQV4tw5dtj6mDeaRibzUfJ9TGUNgdpVkStJ4lxQ/TnJZ3A2Og2Ki2D+5J3hzOENEo=", 1424711017),
         0,
         5
      );
      var1.getCategory(var2).remove(S.d("h55N/ulWbnZQBQKYrd9xMg==", 1375759628));
      this.forceReduce = var1.get(
         var2,
         S.d("3kwrSwJn6kD6ZtlZV71ZCOLREN5BQwJi", 1989543005),
         false,
         S.d(
            "5xdTeVIbpQ36PQyyNpd6/Czwhih8+mLnXyd6cTMSekp2xPuY+MLb454hg88IlDEacfVBVDMeitIfh4sUm5/qwiGJytPabRRK5CBcx0hCsa/qKKZCFf8M+Q8/KFUS2SjsYdHv73ktuz0AUZLOMUH6ASyEzGfU8POYtHKHT3Mw3JJqzxrFvtbzLx5H",
            -700711659
         )
      );
      this.whileBlocking = var1.get(
         var2,
         S.d("3Io2fM1oJ1wGDJzPTuBURvbVL2tBJj7kbvx9jlYOdMolQluC", -1538506400),
         false,
         S.d("OE2Sntm/udzDwqrRaSZQkcOyLiYJkl0Ik32RlX6ZRdhxDzHG0dTWWOxN4oEL9lLpQAE=", 903623886)
      );
      this.hardReset = var1.get(
         var2,
         S.d("aThh4E1NKwd9lQ+o5V3eRfixr8A=", -383167526),
         false,
         S.d("CYbckohLfE/nnQvwHJxXAwnBtRR9Xyov1Yfy5+tsZAD+VafZGNBhkSp8EHU6iJNGS4bQgZ4DZzQpfghP+BwSIPD+eTWuGheY4hCTfPJ35ngVMQ+G32o=", 1839989866)
      );
      this.autoSprint = var1.get(
         var2,
         S.d("nf8YxpEAqqz10/lORJnOsfdn+Hv/Mw==", 221615751),
         true,
         S.d(
            "5hJ9t28R4oRNMRLE8PzeCNqN/7xAcmjQIlVLxlTNz+X5UMhKb9KCq7EMPuNfqWe9HzN6B8GDaT/umk6gEGmQygzGzr6Nuv2WbARAJSwcPBBRFZkG0WhkYVmCcwt6uucdQG8bcMeYbiG9/6joydbov/edB0ViWqDnBPCUNT3TpojfupfXQEP2VKIXMZteZa2h1BwrREHBidUfnw==",
            1238060838
         )
      );
   }

   Property hardResetProp() {
      return this.hardReset;
   }

   Property forceReduceProp() {
      return this.forceReduce;
   }

   Property autoSprintProp() {
      return this.autoSprint;
   }

   Property reduceTicksProp() {
      return this.reduceTicks;
   }

   Property whileBlockingProp() {
      return this.whileBlocking;
   }

   static boolean isAttacking() {
      Recovered_32 var0 = instance;
      return var0 != null && var0.attacking;
   }

   void closeWindow() {
      this.ticks = -1;
   }

   void reset() {
      this.ticks = -1;
      this.resetPending = false;
      this.releaseKeys(true);
   }

   void onVelocity(C_27971442 var1) {
      if (var1.m_20197962() > 0 && this.reduceTicks.getInt(3) != 0) {
         this.ticks = 0;
      }

      if (this.hardReset.getBoolean()) {
         this.armJumpReset(var1);
      }
   }

   void armJumpReset(C_27971442 var1) {
      double var2 = var1.m_07745354() / 8000.0;
      double var4 = var1.m_21923455() / 8000.0;
      this.resetPending = true;
      this.resetSpeed = Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void hardResetNow(Minecraft var1) {
      this.jumpResetNow(var1, true);
   }

   void jumpResetNow(Minecraft var1, boolean var2) {
      if (this.resetPending) {
         this.resetPending = false;
         C_57778754 var3 = var1.f_28396371;
         if (!var3.m_52552341()
            && !var3.m_27258118(C_26934808.f_92758341)
            && !var3.m_27258118(C_26934808.f_28356883)
            && !var3.m_27258118(C_26934808.f_30018412)) {
            C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), true);
            this.jumpHeld = true;
            if (var2) {
               double var4 = Math.max(0.0, Math.min(1.0, (this.resetSpeed - 0.45) / 0.3));
               long var6 = 180L + Math.round(180.0 * var4);
               this.forwardUntil = Math.max(this.forwardUntil, System.currentTimeMillis() + var6);
               if (!physicallyDown(var1.f_58088711.f_15607202)) {
                  C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), true);
                  this.forwardHeld = true;
               }
            }
         }
      }
   }

   void releaseKeys(boolean var1) {
      Minecraft var2 = Minecraft.m_20213497();
      this.resetPending = false;
      if (var2.f_58088711 != null) {
         if (this.jumpHeld) {
            this.jumpHeld = false;
            if (!physicallyDown(var2.f_58088711.f_94470987)) {
               C_23708450.m_57566831(var2.f_58088711.f_94470987.m_31350030(), false);
            }
         }

         if (this.forwardHeld && (var1 || System.currentTimeMillis() >= this.forwardUntil)) {
            this.forwardHeld = false;
            if (!physicallyDown(var2.f_58088711.f_15607202)) {
               C_23708450.m_57566831(var2.f_58088711.f_15607202.m_31350030(), false);
            }
         }
      }
   }

   private static boolean physicallyDown(C_23708450 var0) {
      int var1 = var0.m_31350030();
      return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : var1 > 0 && Keyboard.isKeyDown(var1);
   }

   void onPacketSend(C_03562565<?> var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var3 != null && var2.f_26407825 != null && Recovered_2f.isAttack(var1)) {
         this.attackedTick = var3.f_41909716;
         C_42232651 var4 = ((C_94816707)var1).m_22189017(var2.f_26407825);
         if (var4 instanceof C_40996800 && var3.m_22973163(var4) < 11.0) {
            this.lastHitId = var4.m_27036738();
            this.lastHitTick = var3.f_41909716;
         }
      }
   }

   void onPreUpdate() {
      Minecraft var1 = Minecraft.m_20213497();
      C_57778754 var2 = var1.f_28396371;
      if (var2 != null && var1.f_26407825 != null && !var2.f_42219270) {
         if (this.hardReset.getBoolean()) {
            this.hardResetNow(var1);
         }

         if (this.ticks >= 0 && this.ticks < this.reduceTicks.getInt(3) && var1.f_70816363 == null) {
            this.ticks++;
            if (!Claims.blocked(this, Claims.Resource.ATTACK)) {
               if (!TickActions.busy()) {
                  if (!var2.m_14571956() || this.whileBlocking.getBoolean() && var2.m_12809585()) {
                     boolean var3 = var2.m_27780286() && GameAccess.serverSprinting(var2);
                     if (!var3 && C_47465897.m_81396724(var2) <= 0) {
                        if (this.autoSprint.getBoolean() && this.ticks < this.reduceTicks.getInt(3) && this.anyTarget(var1)) {
                           ServerSprint.prepareStart(var2);
                        }
                     } else {
                        C_40996800 var4 = this.forceReduce.getBoolean() ? farthestBeyond(var1, 11.0) : null;
                        if (var4 != null) {
                           this.hit(var1, var4);
                        } else {
                           C_24654288 var5 = var1.f_81460813;
                           if (var5 != null && var5.f_38514196 instanceof C_40996800 && enemy(var1, (C_40996800)var5.f_38514196)) {
                              this.hit(var1, (C_40996800)var5.f_38514196);
                           } else {
                              C_40996800 var6 = null;
                              float[] var7 = null;
                              C_42232651 var8 = var2.f_41909716 - this.lastHitTick <= 40 ? var1.f_26407825.m_99124674(this.lastHitId) : null;
                              if (var8 instanceof C_40996800 && enemy(var1, (C_40996800)var8)) {
                                 var7 = lookInReach(var1, (C_40996800)var8);
                                 var6 = var7 != null ? (C_40996800)var8 : null;
                              }

                              if (var6 == null) {
                                 double var9 = Double.MAX_VALUE;

                                 for (C_40996800 var12 : var1.f_26407825.f_51003174) {
                                    if (enemy(var1, var12)) {
                                       double var13 = var2.m_10588239(var12);
                                       if (!(var13 >= var9)) {
                                          float[] var15 = lookInReach(var1, var12);
                                          if (var15 != null) {
                                             var9 = var13;
                                             var6 = var12;
                                             var7 = var15;
                                          }
                                       }
                                    }
                                 }
                              }

                              if (var6 != null && RotationManager.get().aim(this, 55, var7[0], var7[1], true)) {
                                 this.hit(var1, var6);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private boolean anyTarget(Minecraft var1) {
      if (this.forceReduce.getBoolean() && farthestBeyond(var1, 11.0) != null) {
         return true;
      }

      C_24654288 var2 = var1.f_81460813;
      if (var2 != null && var2.f_38514196 instanceof C_40996800 && enemy(var1, (C_40996800)var2.f_38514196)) {
         return true;
      }

      for (C_40996800 var4 : var1.f_26407825.f_51003174) {
         if (enemy(var1, var4) && lookInReach(var1, var4) != null) {
            return true;
         }
      }

      return false;
   }

   private void hit(Minecraft var1, C_40996800 var2) {
      C_57778754 var3 = var1.f_28396371;
      if (var1.f_17639899 != null) {
         this.attacking = true;

         try {
            var3.m_68509015();
            var1.f_17639899.m_41462154(var3, var2);
         } finally {
            this.attacking = false;
         }

         this.attackedTick = var3.f_41909716;
      }
   }

   private static float[] lookInReach(Minecraft var0, C_40996800 var1) {
      C_57778754 var2 = var0.f_28396371;
      C_94584382 var3 = var2.m_53162711(1.0F);
      double var4 = var1.m_27118460();
      C_82690114 var6 = var1.m_41837471().m_76425512(var4, var4, var4).m_06884845(0.05, 0.05, 0.05);
      C_94584382 var7 = new C_94584382(
         Math.max(var6.f_87518512, Math.min(var3.f_96140729, var6.f_89130367)),
         Math.max(var6.f_80314167, Math.min(var3.f_95060918, var6.f_98553650)),
         Math.max(var6.f_85940458, Math.min(var3.f_88390642, var6.f_24562106))
      );
      if (var3.m_74339345(var7) > 3.0) {
         return null;
      }

      if (var0.f_26407825.m_39818017(var3, var7, false, true, false) != null) {
         return null;
      }

      double var8 = var7.f_96140729 - var3.f_96140729;
      double var10 = var7.f_95060918 - var3.f_95060918;
      double var12 = var7.f_88390642 - var3.f_88390642;
      float var14 = (float)Math.toDegrees(Math.atan2(var12, var8)) - 90.0F;
      float var15 = (float)(-Math.toDegrees(Math.atan2(var10, Math.hypot(var8, var12))));
      return new float[]{var14, var15};
   }

   private static boolean enemy(Minecraft var0, C_40996800 var1) {
      return alive(var0, var1) && !Teams.isTeammate(var0, var1);
   }

   private static C_40996800 farthestBeyond(Minecraft var0, double var1) {
      C_40996800 var3 = null;
      double var4 = -1.0;

      for (C_40996800 var7 : var0.f_26407825.f_51003174) {
         if (alive(var0, var7)) {
            double var8 = var0.f_28396371.m_22973163(var7);
            if (var8 >= var1 && var8 > var4) {
               var3 = var7;
               var4 = var8;
            }
         }
      }

      return var3;
   }

   private static boolean alive(Minecraft var0, C_40996800 var1) {
      return var1 != var0.f_28396371 && !var1.f_42219270 && var1.f_74213954 <= 0 && var1.m_09697920() > 0.0F && !Bots.isBot(var0, var1);
   }
}
