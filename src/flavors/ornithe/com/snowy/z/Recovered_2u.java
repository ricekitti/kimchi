package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_28786548.C_08529626;

public final class Recovered_2u {
   public static final String CAT = S.d("QPYffldg0Z8S2BizoLg=", 288307006);
   private static final double REACH = 4.5;
   private static final double CENTRE = 0.2;
   private static final int MAX_WAY = 8;
   private int wayPlaced;
   private static final C_28786548[] AROUND = new C_28786548[]{C_28786548.f_69435489, C_28786548.f_22873477, C_28786548.f_85894169, C_28786548.f_13837784};
   private static Recovered_2u instance;
   private final Property enabled;
   private final Property speed;
   private final Property requireGround;
   private final Property progressBar;
   private boolean wasOn;
   private C_32594356 feet;
   private int startSide;
   private int previousSlot = -1;
   private boolean centring;
   private Property strongest;
   private Property saveObsidian;
   private C_32594356 clickPos;
   private C_28786548 clickFace;
   private C_94584382 clickVec;

   public Recovered_2u(Configuration var1) {
      instance = this;
      Claims.register(this, 85, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_2u.this.enabled.getBoolean() && Recovered_2u.this.feet != null;
         }
      });
      this.enabled = var1.get(
         S.d("IVxJ9KNfJ6wgTq+50jM=", 2109261866),
         S.d("VlTHkQKaooemkYtKdNg=", 1987717473),
         false,
         S.d("NHtxI0rjRNnWf8EQy5Qj1wKZ473aWrwQr1RMKeERSL522iVbPvjN2plv6uMjs9mqIRQIQN9zWB3NG3O8+8BgLxXhpM5rfXjXwzM/fMmxpqnmI4d6ReZ9LUFodHZUKhffpHw=", -442443162)
      );
      this.speed = var1.get(
         S.d("3gt5SelXWEKbaf4H2gI=", 1241445095),
         S.d("oUOePIQnhRvHgw==", -1908067420),
         1.0,
         S.d("JdtUEpiuBhIL3TsVD1fhmXtsnrL/QLi/5kt2kPpCeWFyYSYt1FMiLpTC7WQlfhkXc24lIFeMfH41VTvVgViShdZX", 1043857394),
         0.1,
         1.0
      );
      this.requireGround = var1.get(
         S.d("rA0tYHoWN0Fc9bonglM=", -1380828511),
         S.d("e7137nLcX6jKUdkQa6BbfdFFhn1BbZI37kaoVQ==", 986655033),
         true,
         S.d("EG+UKZichbLEfXnlY75G8VrdzwbFF1hdV6kxW6heLmVnhJJA2u0=", 192242524)
      );
      this.progressBar = var1.get(
         S.d("HealL2UpTEHQLMHinoQ=", 568504973),
         S.d("q4ll+vMJuVvlKDvP2LqzTi32TUf/AU/gHSFpaPPcuc/c+g==", -569859211),
         true,
         S.d("WdaIhQrLMXr0mWjPQUGyYHoenXKa6u/L5J/2P5Tqwlor/94mAF0wvE0/9K9+Q5CAHK1w0CX9M/7drKyKkY4ZH8dH", -163888817)
      );
      this.strongest = var1.get(
         S.d("UX0ju7rjdI/Ygg6CCVE=", -1362302554),
         S.d("NZgsghl1YL6pPssyEQ2vWNKPiadNMSaVAQ4njU7DDxDhoUWW+dEkL148wHc=", -767911287),
         true,
         S.d("aDsJwlch/UJ97GDGCESH7514FvWA0mkWpjIj/VZzxeefbYTGpDAzOCpjkSCfK1vhHeEB84jOXRvn4yAYrBhHOQ==", 1110168700)
      );
      this.saveObsidian = var1.get(
         S.d("r1JcX4uKL1R8av2AuyA=", -1807698500),
         S.d("Z048cAX7Bu59YHY9BwgCdZ/mUwd4Ojvg3ZA=", 682288316),
         false,
         S.d("x0apcmtqyPE48X/kC2KNHgSfBOhTZTFFB9hpg0px1slGADCUtGRyFg==", -53982051)
      );
   }

   public Property progressBarProp() {
      return this.progressBar;
   }

   public Property strongestProp() {
      return this.strongest;
   }

   public Property saveObsidianProp() {
      return this.saveObsidian;
   }

   private int[] progress(Minecraft var1) {
      if (this.feet != null && var1.f_28396371 != null && var1.f_26407825 != null) {
         C_82690114 var2 = var1.f_28396371.m_41837471();
         byte var3 = 0;
         int var4 = 0;
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 2; var6++) {
            for (C_28786548 var10 : AROUND) {
               var5.add(this.feet.m_39481470(var10).m_64154259(var6));
            }
         }

         var5.add(this.feet.m_64154259(2));

         for (C_32594356 var12 : var5) {
            boolean var13 = !open(var1, var12);
            if (var13 || !var2.m_39770760(new C_82690114(var12, var12.m_78204897(1, 1, 1)))) {
               var4++;
               var3 += var13 ? 1 : 0;
            }
         }

         return new int[]{var3, var4};
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.enabled.getBoolean() && this.progressBar.getBoolean() && !var2.f_58088711.f_63869242) {
         int[] var3 = this.progress(var2);
         if (var3 != null && var3[1] != 0) {
            ProgressBar.draw(
               var1.resolution,
               S.d("5gi36TTD+VrSCMhScmYU211z", 1027539476)
                  + var3[0]
                  + S.d("4m0=", -1148764852)
                  + var3[1]
                  + (this.centring ? S.d("q5pmmHJ4PIyIBUvO90gjZTRf", -929501945) : ""),
               (float)var3[0] / var3[1]
            );
         }
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property requireGroundProp() {
      return this.requireGround;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && var2.f_26407825 != null) {
         C_57778754 var3 = var2.f_28396371;
         boolean var4 = this.enabled.getBoolean();
         if (var4 != this.wasOn) {
            this.wasOn = var4;
            if (var4) {
               this.begin(var3);
            } else {
               this.end(var3);
            }
         }

         if (var4) {
            if (this.requireGround.getBoolean() && !var3.f_47825615 && this.feet == null) {
               this.enabled.set(false);
            } else if (var2.f_70816363 == null && !Claims.blocked(this, Claims.Resource.LOOK)) {
               int var5 = this.blockSlot(var3);
               if (var5 < 0) {
                  this.enabled.set(false);
               } else {
                  if (var3.f_29439708.f_13682807 != var5) {
                     var3.f_29439708.f_13682807 = var5;
                     GameAccess.syncHeldItem(var2.f_17639899);
                  }

                  if (var3.f_47825615 || this.feet == null) {
                     this.feet = new C_32594356(var3.f_78826675, var3.f_31030949 + 0.01, var3.f_97691941);
                  }

                  this.centring = !centred(var3);
                  List var6 = this.plan(var2);
                  if (var6.isEmpty()) {
                     if (!this.centring) {
                        this.enabled.set(false);
                     }
                  } else {
                     for (C_32594356[] var8 : var6) {
                        float[] var9 = this.aim(var2, var8[0]);
                        if (var9 != null) {
                           float var10 = RotationManager.get().getSentYaw();
                           float var11 = RotationManager.get().getSentPitch();
                           float var12 = (float)this.speed.getDouble(1.0);
                           float var13 = var10 + C_45510667.m_83449261(var9[0] - var10) * var12;
                           float var14 = var11 + (var9[1] - var11) * var12;
                           if (!RotationManager.get().aim(this, 85, var13, var14, true)) {
                              return;
                           }

                           u.ensurePlaced();
                           C_24654288 var15 = trace(var2, var3.m_53162711(1.0F), var13, var14);
                           if (var15 != null
                              && var15.f_92820457 == C_25850426.f_13890456
                              && var15.m_76126067().equals(this.clickPos)
                              && var15.f_72698539 == this.clickFace
                              && buildingBlock(var3.m_68650840())) {
                              RotationManager.get().notePlacing();
                              if (var2.f_17639899.m_10759796(var3, var2.f_26407825, var3.m_68650840(), this.clickPos, this.clickFace, var15.f_94083482)) {
                                 PlaceWatch.placed(S.d("tPZH/+UJ9QV9MwVQen4DNg==", 2117673946), this.clickPos.m_39481470(this.clickFace));
                                 if (this.clickPos.m_39481470(this.clickFace).m_62825721() >= this.feet.m_62825721() + 2
                                    && !this.clickPos.m_39481470(this.clickFace).equals(this.feet.m_64154259(2))) {
                                    this.wayPlaced++;
                                 }

                                 var3.m_68509015();
                              }
                           }

                           return;
                        }
                     }

                     if (!this.centring && this.onlyTopLeft(var6) && !Snowy.instance.getBinds().heldDown(Snowy.instance.getBinds().blockIn())) {
                        this.enabled.set(false);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean onlyTopLeft(List<C_32594356[]> var1) {
      for (C_32594356[] var3 : var1) {
         if (var3[0].m_62825721() < this.feet.m_62825721() + 2) {
            return false;
         }
      }

      return true;
   }

   private void begin(C_57778754 var1) {
      this.wayPlaced = 0;
      this.previousSlot = var1.f_29439708.f_13682807;
      this.startSide = C_45510667.m_80489169(var1.f_80130373 / 90.0F + 0.5) & 3;
      this.feet = null;
      this.clickPos = null;
   }

   private void end(C_57778754 var1) {
      this.feet = null;
      this.clickPos = null;
      this.centring = false;
      if (var1 != null && this.previousSlot >= 0 && this.previousSlot != var1.f_29439708.f_13682807) {
         var1.f_29439708.f_13682807 = this.previousSlot;
      }

      this.previousSlot = -1;
   }

   private List<C_32594356[]> plan(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      C_82690114 var3 = var1.f_28396371.m_41837471();

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 4; var5++) {
            C_32594356 var6 = this.feet.m_39481470(AROUND[this.startSide + var5 & 3]).m_64154259(var4);
            if (open(var1, var6) && !var3.m_39770760(new C_82690114(var6, var6.m_78204897(1, 1, 1)))) {
               var2.add(new C_32594356[]{var6});
            }
         }
      }

      C_32594356 var10 = this.feet.m_64154259(2);
      if (open(var1, var10)) {
         var2.add(new C_32594356[]{var10});
         boolean var11 = false;

         for (C_28786548 var9 : C_28786548.values()) {
            if (var9 != C_28786548.f_49145803 && !open(var1, var10.m_39481470(var9))) {
               var11 = true;
            }
         }

         if (!var11) {
            for (C_32594356 var14 : this.wayToTop(var1, var10, var3)) {
               var2.add(new C_32594356[]{var14});
            }
         }
      }

      return var2;
   }

   private List<C_32594356> wayToTop(Minecraft var1, C_32594356 var2, C_82690114 var3) {
      ArrayList var4 = new ArrayList();
      if (this.wayPlaced >= 8) {
         return var4;
      }

      C_94584382 var5 = var1.f_28396371.m_53162711(1.0F);
      HashSet var6 = new HashSet();
      ArrayDeque var7 = new ArrayDeque();
      var6.add(var2);
      var7.add(var2);

      while (!var7.isEmpty() && var4.size() < 300) {
         C_32594356 var8 = (C_32594356)var7.poll();

         for (C_28786548 var12 : C_28786548.values()) {
            C_32594356 var13 = var8.m_39481470(var12);
            if (!var6.contains(var13)
               && Math.abs(var13.m_32364273() - this.feet.m_32364273()) <= 4
               && Math.abs(var13.m_23514936() - this.feet.m_23514936()) <= 4
               && var13.m_62825721() >= var2.m_62825721()
               && var13.m_62825721() <= var2.m_62825721() + 2
               && !(var5.m_07468360(new C_94584382(var13).m_88858529(0.5, 0.5, 0.5)) > 29.160000000000004)) {
               var6.add(var13);
               boolean var14 = var13.m_32364273() == this.feet.m_32364273()
                  && var13.m_23514936() == this.feet.m_23514936()
                  && var13.m_62825721() < var2.m_62825721();
               if (!var14 && open(var1, var13) && !var3.m_39770760(new C_82690114(var13, var13.m_78204897(1, 1, 1)))) {
                  var4.add(var13);
                  var7.add(var13);
               }
            }
         }
      }

      return var4;
   }

   private float[] aim(Minecraft var1, C_32594356 var2) {
      C_57778754 var3 = var1.f_28396371;
      C_94584382 var4 = var3.m_53162711(1.0F);
      float var5 = RotationManager.get().getSentYaw();
      float var6 = RotationManager.get().getSentPitch();
      float[] var7 = null;
      double var8 = Double.MAX_VALUE;
      C_24654288 var10 = null;

      for (C_28786548 var14 : C_28786548.values()) {
         C_32594356 var15 = var2.m_39481470(var14.m_12506097());
         if (!open(var1, var15) && ((C_71827890)var3.m_68650840().m_23235460()).m_65420170(var1.f_26407825, var15, var14, var3, var3.m_68650840())) {
            for (double var16 = 0.15; var16 <= 0.86; var16 += 0.175) {
               for (double var18 = 0.15; var18 <= 0.86; var18 += 0.175) {
                  C_94584382 var20 = facePoint(var15, var14, var16, var18);
                  if (!(var4.m_07468360(var20) > 20.25)) {
                     double var21 = var20.f_96140729 - var4.f_96140729;
                     double var23 = var20.f_95060918 - var4.f_95060918;
                     double var25 = var20.f_88390642 - var4.f_88390642;
                     float var27 = var5 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var5);
                     float var28 = (float)(-Math.toDegrees(Math.atan2(var23, Math.sqrt(var21 * var21 + var25 * var25))));
                     double var29 = Math.abs(var27 - var5) + Math.abs(var28 - var6);
                     if (!(var29 >= var8)) {
                        C_24654288 var31 = trace(var1, var4, var27, var28);
                        if (var31 != null && var31.f_92820457 == C_25850426.f_13890456 && var31.m_76126067().equals(var15) && var31.f_72698539 == var14) {
                           var7 = new float[]{var27, var28};
                           var8 = var29;
                           var10 = var31;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var7 != null) {
         this.clickPos = var10.m_76126067();
         this.clickFace = var10.f_72698539;
         this.clickVec = var10.f_94083482;
      }

      return var7;
   }

   public static void adjustInput(C_54206210 var0) {
      Recovered_2u var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.enabled.getBoolean() && var2.f_28396371 != null) {
         if (var1.centring) {
            C_57778754 var3 = var2.f_28396371;
            double var4 = Math.floor(var3.f_78826675) + 0.5 - var3.f_78826675;
            double var6 = Math.floor(var3.f_97691941) + 0.5 - var3.f_97691941;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            if (!(var8 < 0.001)) {
               var0.f_92317429 = false;
               var0.f_28813338 = false;
               double var10 = Math.sqrt(var3.f_24826402 * var3.f_24826402 + var3.f_21201587 * var3.f_21201587);
               if (var8 <= var10 * 0.546 / 0.454 + 0.02) {
                  var0.f_81168741 = 0.0F;
                  var0.f_54482307 = 0.0F;
               } else {
                  RotationManager var12 = RotationManager.get();
                  float var13 = var12.shouldFixMovement() ? var12.getYaw() : var3.f_80130373;
                  float var14 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float[] var15 = RotationManager.correctedInput(var14, var13, 1.0F, 0.0F, false);
                  if (var15 != null) {
                     var0.f_81168741 = var15[0];
                     var0.f_54482307 = var15[1];
                  }
               }
            }
         }
      }
   }

   private static boolean centred(C_57778754 var0) {
      double var1 = var0.f_78826675 - Math.floor(var0.f_78826675);
      double var3 = var0.f_97691941 - Math.floor(var0.f_97691941);
      return Math.abs(var1 - 0.5) <= 0.2 && Math.abs(var3 - 0.5) <= 0.2;
   }

   private static C_94584382 facePoint(C_32594356 var0, C_28786548 var1, double var2, double var4) {
      double var6 = var0.m_32364273() + 0.5 + var1.m_48689500() * 0.5;
      double var8 = var0.m_62825721() + 0.5 + var1.m_29389506() * 0.5;
      double var10 = var0.m_23514936() + 0.5 + var1.m_22521050() * 0.5;
      if (var1.m_25426570() == C_08529626.f_23042298) {
         var6 = var0.m_32364273() + var2;
         var10 = var0.m_23514936() + var4;
      } else if (var1.m_25426570() == C_08529626.f_01109032) {
         var8 = var0.m_62825721() + var2;
         var10 = var0.m_23514936() + var4;
      } else {
         var6 = var0.m_32364273() + var2;
         var8 = var0.m_62825721() + var4;
      }

      return new C_94584382(var6, var8, var10);
   }

   private static C_24654288 trace(Minecraft var0, C_94584382 var1, float var2, float var3) {
      float var4 = C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -C_45510667.m_64246150(-var3 * (float) (Math.PI / 180.0));
      float var7 = C_45510667.m_61414107(-var3 * (float) (Math.PI / 180.0));
      C_94584382 var8 = var1.m_88858529(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.f_26407825.m_39818017(var1, var8, false, false, false);
   }

   private static boolean open(Minecraft var0, C_32594356 var1) {
      return var0.f_26407825.m_77852500(var1).m_41958956().m_46234029(var0.f_26407825, var1);
   }

   private int blockSlot(C_57778754 var1) {
      boolean var2 = this.strongest.getBoolean();
      if (!var2 && this.usable(var1.f_29439708.m_27760697())) {
         return var1.f_29439708.f_13682807;
      }

      int var3 = -1;
      float var4 = -1.0F;

      for (int var5 = 0; var5 < 9; var5++) {
         C_88708284 var6 = var1.f_29439708.f_35249023[var5];
         if (this.usable(var6)) {
            float var7 = var2 ? toughness(((C_71827890)var6.m_23235460()).m_96251309()) : 0.0F;
            if (var3 < 0 || var7 > var4 + 0.01F || Math.abs(var7 - var4) <= 0.01F && var6.f_60602012 > var1.f_29439708.f_35249023[var3].f_60602012) {
               var3 = var5;
               var4 = var7;
            }
         }
      }

      return var3;
   }

   private boolean usable(C_88708284 var1) {
      return buildingBlock(var1) && (!this.saveObsidian.getBoolean() || ((C_71827890)var1.m_23235460()).m_96251309() != C_53524147.f_17954586);
   }

   private static float toughness(C_81592558 var0) {
      float var1 = var0.m_01230849(Minecraft.m_20213497().f_26407825, C_32594356.f_39884733);
      return var0.m_54529911(null) * 10.0F + Math.max(0.0F, var1);
   }

   private static boolean buildingBlock(C_88708284 var0) {
      return var0 != null && var0.f_60602012 > 0 && var0.m_23235460() instanceof C_71827890
         ? allowedBlock(((C_71827890)var0.m_23235460()).m_96251309())
         : false;
   }

   private static boolean allowedBlock(C_81592558 var0) {
      return var0 == C_53524147.f_06064716
         || var0 == C_53524147.f_20454299
         || var0 == C_53524147.f_50366577
         || var0 == C_53524147.f_63873065
         || var0 == C_53524147.f_23521663
         || var0 == C_53524147.f_61414588
         || var0 == C_53524147.f_97447241
         || var0 == C_53524147.f_93847550
         || var0 == C_53524147.f_68264879
         || var0 == C_53524147.f_75048302
         || var0 == C_53524147.f_21511884;
   }
}
