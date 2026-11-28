package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import com.snowy.util.Teams;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class Recovered_4 {
   public static final String CAT = S.d("Thk0BiOpYAc7pmpO", -1618882365);
   private static final double ARROW_SPEED = 3.0;
   private static final int SHORT_FLIGHT = 8;
   private static final int MIN_DRAW = 6;
   private static final double NEAR = 12.0;
   private static final double CLOSE = 8.0;
   private static final double FAR = 20.0;
   private static final int PATIENCE = 30;
   private static final double ARROW_DRAG = 0.99;
   private static final double ARROW_GRAVITY = 0.05;
   private static final int MAX_FLIGHT = 70;
   private static final double SWITCH_MARGIN = 1.25;
   private final Property enabled;
   private final Property fov;
   private final Property range;
   private final Property adaptiveDraw;
   private final Property minimumConfidence;
   private final Property ignoreTeammates;
   private final Property requireLeftClick;
   private final Property visualise;
   private final Property logShots;
   private final Property debug;
   private Recovered_4.ArrowCheck arrowCheck;
   private int lastDebugTick;
   private float turnRate = 0.45F;
   private final Property turnSpeed;
   private double lagBoost;
   private double lastGap = -1.0;
   private int fallingBehind;
   private final Map<String, Integer> waits = new HashMap<>();
   private Recovered_4.Shot pendingShot;
   private final List<Recovered_4.Shot> shots = new ArrayList<>();
   private final p tracker = new p();
   private final Set<Integer> seen = new HashSet<>();
   private EntityPlayer target;
   private Recovered_4.Solution solution;
   private int hitStreak;
   private boolean releasePending;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private double latencyMillis;

   public Recovered_4(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_4.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("m2kDC9DWGGFSzuhJ", -496988049),
         S.d("GJij3ieyGW1fBv5kErg=", -993321736),
         false,
         S.d(
            "0mMD1f7SD5Q581rqbm8Du7cYCw+GDnIBTBLDyg4Hd30xbM8d2y4d7wKwmbs58aK0sts8hzRAQRY8d5Y+WLHf/cp02qefxwokqkIsQdpS0QkVDuPix7meDo4eJcKj/lu8+Qj7dw==",
            -550406993
         )
      );
      this.fov = var1.get(
         S.d("IqBDFWfGbqCJT3gQ", 637828861),
         S.d("EdmEhJWQ", 590747549),
         16,
         S.d(
            "qj+j0gfOEaV8ecVo0gN7GcpzP8/7g9sDA4Gm3W8DMdwWr+Hw04u/6ebpzqKZXvgTKcYd9wEw9W2+ZK1cgCWDjLStcdHtyWUDwkUDo3bHiTXJOKlHWPD7fUWcgVHcgbTZUyRxpCL8GelfGd3lu1La7056VVcS1RQM1rqpAQe2vUBPP4dUnS2oBcAJGQLS/IwsSuF5j0mydRErx69EDjmZ6AijetK7bCXDlKA7Q4z0",
            677057530
         ),
         0,
         360
      );
      this.range = var1.get(
         S.d("lMB4WIdEy4EfWXn5", 1516256011),
         S.d("1L3OrVOUc4cIWw==", 1147434026),
         80,
         S.d("ckH8aPxoXMsLlviBdzJwZUrmakJYiQYx13J5bi0H8NzzXdo51A0NDhmTkZXcs6az7njRW10QFobAkQ==", -732006868),
         8,
         160
      );
      var1.getCategory(S.d("VKZepFOI2NfoVH+W", -1544841087)).remove(S.d("1RnY2QmpWL6hi0zswimG5F0QDK8=", -1407043853));
      this.adaptiveDraw = var1.get(
         S.d("cG2YaNwRHW7wmADn", -1407002076),
         S.d("3tJDsx7UVVkWq/s9c+K6O37wgp4+12d/IoY=", -96465266),
         true,
         S.d("+beHUjTN4SXPcxsuYCUpGfLfXR/wo6BKQEZHWVtW1rad8Ap1sCSoCiK8gD8Qflxh29kp5OnEoXYD5Yg3V6m0Dm81DLy20dEoZ6GhuO5X62M4OYEswtjZv/KPWNHWavVT", 793534850)
      );
      this.minimumConfidence = var1.get(
         S.d("R9VcrXTpKWP4Q66i", -1087912673),
         S.d("GGUygxAgVlfYb7RKdeObpQVe7/0Dr0kWK5ecEGnhS/aLoEE2", -801975775),
         40,
         S.d("GuLe3AF3csdsHAr2YdhVCvOifnX1vJK9FQIWu2SsQ2ZguphzN1s+SNV8cRJvXzy+xWNf8EJ1A29CdIjFoVsTDs6v", 252031262),
         20,
         95
      );
      this.ignoreTeammates = var1.get(
         S.d("Dc12v4QJoy+b7Sle", 1531550550),
         S.d("vs2BKGwkudzjeRiRZZArKzaBDOrvmjIiR0L3ffndljA=", -65705715),
         true,
         S.d("jtBGr3jLMb6iJoeDIwcK1PWQoxjq5gwXMFN115ULef7r3g49WWEUUSgM", -1914600567)
      );
      this.requireLeftClick = var1.get(
         S.d("22UPjf7HEETnntJM", -581326235),
         S.d("DZx0gRAIiwPZAnjuErFu6SHEFrdgOiggnqrU7AsosXtyu3Gt", -1596845395),
         false,
         S.d("et8LAHHAFiLfGbXebvnxwRgIUYS479iZibcYsBHkDDhJzTVGs1tRBzR9ezEwGuo/VM7T/aPxS8esOgbPLGo=", 2018201312)
      );
      this.visualise = var1.get(
         S.d("AIFQyF0PR2fKtCZb", -861191664),
         S.d("rGgbbdh7FvjWm5WRoerbGocn", -2134052456),
         false,
         S.d("xKvDmUp/tvew63gn3hMyrpvT3u2frnN5wreARNKmPcUm4rlSwjsvEUHctFiAC+kOsPdfbjKRc8iyaMrhqUJElbiwQSkInwOBxGW5RKB4buD/WNy1UbE=", -1704944959)
      );
      var1.getCategory(S.d("QLD8qXR2DAY4ZENx", 1770555269)).remove(S.d("5+oiC6tjHZvqKNlIVgeyWRpUeCrjwA==", 200573191));
      var1.getCategory(S.d("3XZd2JEFaXXIOiQG", 295975781)).remove(S.d("xEapnAr023T7PXz6Gc0EhlzGMRmXTy1W", -1378278706));
      this.turnSpeed = var1.get(
         S.d("B7N1rvcbMRiqiH1b", 2034459415),
         S.d("V0WLjXHGPD7SRtbFWRhNfnsqqtI=", 1292773359),
         45,
         S.d("XRIrBqXR4nu+dp+dMih5vEGgarmwtcWdEWOzx9ew/U5VQsBDZCAbxC/i+RvVqWGl", 2099049710),
         20,
         100
      );
      var1.getCategory(S.d("vhTHpJCKfsHJPnJM", -81973568)).remove(S.d("IlvXwwZToIeMnA==", 474123652));
      var1.getCategory(S.d("KtV6kms5TnfSiXJW", -1907221425)).remove(S.d("VM8ZLclHGUEqniB1FqErFd5p", 2077780757));
      this.debug = Property.alwaysOff(S.d("vjglnJjmtrDwCQ==", -1214077138));
      this.logShots = Property.alwaysOff(S.d("5NoVufPX/2uGJ+Y/BNrUOc2j", 1570296176));
      InboundPackets.watch(
         new InboundPackets.Watcher() {
            @Override
            public void seen(Packet<?> var1) {
               if (var1 instanceof S12PacketEntityVelocity) {
                  final S12PacketEntityVelocity var2 = (S12PacketEntityVelocity)var1;
                  Minecraft.func_71410_x()
                     .func_152344_a(
                        new Runnable() {
                           @Override
                           public void run() {
                              Recovered_4.this.tracker
                                 .knocked(var2.func_149412_c(), var2.func_149411_d() / 8000.0, var2.func_149410_e() / 8000.0, var2.func_149409_f() / 8000.0);
                           }
                        }
                     );
               } else if (var1 instanceof S2BPacketChangeGameState && ((S2BPacketChangeGameState)var1).func_149138_c() == 6) {
                  Minecraft.func_71410_x().func_152344_a(new Runnable() {
                     @Override
                     public void run() {
                        Recovered_4.this.shotLanded();
                     }
                  });
               }
            }
         }
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property adaptiveDrawProp() {
      return this.adaptiveDraw;
   }

   public Property minimumConfidenceProp() {
      return this.minimumConfidence;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property visualiseProp() {
      return this.visualise;
   }

   public Property logShotsProp() {
      return this.logShots;
   }

   public Property debugProp() {
      return this.debug;
   }

   public Property turnSpeedProp() {
      return this.turnSpeed;
   }

   private static int minDraw(double var0) {
      return (int)Math.max(6.0, Math.min(20.0, Math.ceil(6.0 + (var0 - 3.0) * 1.5)));
   }

   private void noteLag(Recovered_4.Solution var1) {
      double var2 = Math.abs(MathHelper.func_76142_g(var1.yaw - this.easedYaw)) + Math.abs(var1.pitch - this.easedPitch);
      if (var2 < 2.0) {
         this.fallingBehind = 0;
         this.lagBoost = Math.max(0.0, this.lagBoost - 0.1);
      } else if (this.lastGap >= 0.0 && var2 >= this.lastGap - 0.5 && ++this.fallingBehind >= 3) {
         this.lagBoost = Math.min(0.5, this.lagBoost + 0.15);
         this.fallingBehind = 0;
      }

      this.lastGap = var2;
   }

   private String mainWait() {
      String var1 = S.d("L2o=", -878832441);
      int var2 = 0;

      for (Entry var4 : this.waits.entrySet()) {
         if ((Integer)var4.getValue() > var2) {
            var2 = (Integer)var4.getValue();
            var1 = (String)var4.getKey();
         }
      }

      return var2 == 0 ? S.d("jPo=", 238789114) : var1 + S.d("ytB1iQ==", 1687368839) + var2;
   }

   private void shotLanded() {
      long var1 = System.currentTimeMillis();

      for (Recovered_4.Shot var4 : this.shots) {
         if (!var4.hit && var1 <= var4.expires) {
            var4.hit = true;
            return;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && !this.shots.isEmpty()) {
         long var2 = System.currentTimeMillis();

         for (int var4 = this.shots.size() - 1; var4 >= 0; var4--) {
            Recovered_4.Shot var5 = this.shots.get(var4);
            if (var2 > var5.expires && (var5.checked || var2 > var5.expires + 2000L)) {
               write(this.shots.remove(var4));
            }
         }
      }
   }

   private static void write(Recovered_4.Shot var0) {
      File var1 = new File(
         new File(Minecraft.func_71410_x().field_71412_D, S.d("rIYX+v9GHfxwkw==", 1105175897)),
         S.d("JuWkh1goORD6kF62C8YahqYkO03Nsuj6XLpEg3Dqll8SrIbKx68=", 775948644)
      );
      boolean var2 = !var1.exists();
      var1.getParentFile().mkdirs();

      try (FileWriter var3 = new FileWriter(var1, true)) {
         if (var2) {
            var3.write(
               S.d(
                  "0slETn/gOD/IKQEFhblB76oNYDKJEN7ZpNAcFNnONo45AB75uUxpF3a7IZpvN1pjqyFu/8kUm9YsbHppG2Mg9aJW9djX04lnLbp4Q5eZEpQFF3BG6q4vN89Yv7bJ2dCdKe5BxTCPn8qY0/jWlLTh0d3KVFyQy2EBrp6PAdLSCoBuVAZ+B//SvyFRDSQx/6m/CuGSHe6ddzZiEhQCzoB+FpoSygjhHGUWF72eRWNwnHlBfW9xIMfIV+2t",
                  -1233739583
               )
            );
         }

         var3.write(
            String.format(
               Locale.ROOT,
               S.d(
                  "FusGQdU89zo2IZtRmDKuS6d9tBiCg0+aHIppBLKIMgEXYSAa287WJetAal0xXU90+E2lLOeHhTMa6OSWH1svM+i/5hYnjG0lPAc4J2pTW/hoM3rNIjMA7Kb+NqacLsuXx6c=",
                  -492201590
               ),
               var0.at,
               var0.confidence,
               var0.distance,
               var0.flight,
               var0.draw,
               var0.target,
               var0.hit ? 1 : 0,
               var0.closest,
               var0.along,
               var0.side,
               var0.up,
               var0.waited.replace(',', ';')
            )
         );
      } catch (IOException var16) {
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         EntityPlayerSP var3 = var2.field_71439_g;
         if (this.enabled.getBoolean() && var3 != null && var2.field_71441_e != null && !var3.field_70128_L) {
            if (this.releasePending) {
               this.releasePending = false;
               if (!RotationManager.get().sentBy(this)) {
                  this.hitStreak = 0;
               } else if (drawingBow(var2) && var3.func_71039_bw() && arrowSpeed(var3.func_71057_bx()) > 0.0 && this.target != null) {
                  int var4 = var3.func_71057_bx();
                  var2.field_71442_b.func_78766_c(var3);
                  if (this.arrowCheck != null && this.arrowCheck.shot != null) {
                     this.arrowCheck.shot.checked = true;
                  }

                  this.arrowCheck = new Recovered_4.ArrowCheck(
                     this.target, System.currentTimeMillis() + (this.solution != null ? this.solution.ticks : 20) * 50L + 800L
                  );
                  this.hitStreak = 0;
                  this.waits.clear();
                  if (this.logShots.getBoolean() && this.pendingShot != null) {
                     this.pendingShot.draw = var4;
                     this.pendingShot.at = System.currentTimeMillis();
                     this.pendingShot.expires = this.pendingShot.at + (this.pendingShot.flight + 10) * 50L;
                     this.shots.add(this.pendingShot);
                     this.arrowCheck.shot = this.pendingShot;
                  }
               }

               this.pendingShot = null;
            }

            this.trackPlayers(var2);
            boolean var29 = var2.field_71462_r == null
               && var2.field_71415_G
               && drawingBow(var2)
               && (!this.requireLeftClick.getBoolean() || Mouse.isButtonDown(0))
               && !Claims.blocked(this, Claims.Resource.LOOK);
            if (!var29) {
               this.target = null;
               this.solution = null;
               this.hitStreak = 0;
               this.waits.clear();
               this.easeBack(var3);
            } else {
               EntityPlayer var5 = this.target;
               this.target = this.pickTarget(var2, this.target);
               if (this.target != var5) {
                  this.solution = null;
                  this.hitStreak = 0;
               }

               if (this.target == null) {
                  this.easeBack(var3);
               } else {
                  int var6 = var3.func_71039_bw() ? var3.func_71057_bx() : 0;
                  int var7 = var6 + 1;
                  boolean var8 = this.adaptiveDraw.getBoolean();
                  double var9 = var8 ? arrowSpeed(var7) : 3.0;
                  this.solution = var9 > 0.0 ? this.solve(var2, var3, this.target, var9) : null;
                  if (this.solution != null && this.solution.hit) {
                     this.hitStreak++;
                  } else {
                     this.hitStreak = 0;
                  }

                  double var11 = var3.func_70032_d(this.target);
                  boolean var13 = var11 <= 12.0;
                  double var14 = this.turnSpeed.getInt(45) / 100.0;
                  double var16 = var13 ? (12.0 - var11) / 12.0 * 0.45 : 0.0;
                  this.turnRate = (float)Math.min(1.0, var14 + var16 + this.lagBoost);
                  String var18 = null;
                  if (this.solution != null) {
                     this.easeToward(var3, this.solution.yaw, this.solution.pitch);
                     this.noteLag(this.solution);
                  }

                  if (this.solution != null && this.solution.hit && reachable(this.solution, this.target)) {
                     boolean var19 = !var8 ? var6 >= 20 : this.solution.ticks <= 8 && var7 >= minDraw(var11) || var7 >= 20;
                     double var20 = this.lead();
                     boolean var22 = this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks, var9);
                     if (var22 && var8 && var7 < 20) {
                        double var23 = arrowSpeed(var7 - 1);
                        var22 = (var23 <= 0.0 || this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks + 2, var23))
                           && this.traceHits(var2, var3, this.target, this.easedYaw, this.easedPitch, var20, this.solution.ticks, arrowSpeed(var7 + 1));
                     }

                     double var32 = Math.max(0.0, Math.min(1.0, (var11 - 8.0) / 12.0));
                     boolean var25 = var6 >= 30;
                     double var26 = var25 ? 0.0 : this.minimumConfidence.getInt(40) / 100.0 * var32;
                     boolean var28 = this.solution.prediction != null && this.solution.prediction.confidence >= var26;
                     if (!var28) {
                        var18 = String.format(
                           S.d("DwmJVfsndtd/VykQZIiUTpycZSfqND5+U6D3eZ+NiBvYzdY6U8kAs3rmCyLg9hU5BQkyOw==", 380299003),
                           this.solution.prediction.confidence * 100.0,
                           var26 * 100.0
                        );
                     } else if (!var19) {
                        var18 = S.d("qMLcvsDgmAgOVj33bJkNVZbr", 1405670708)
                           + var6
                           + S.d("pnJoThcXdGa/wyz8Vj0tmTfsz4M=", 701379992)
                           + this.solution.ticks
                           + S.d("tObjXg==", 1617281275);
                     } else if (!var22) {
                        var18 = S.d("qTkGlbMVid2mgch/o8Rs7QH3FpvaCQhCjc58M+CG+xZ1UHll3i0vBf2dd+OICkrrsiTreMq0IE2ZmLGT2/9OSXbTTN5a0XmJnZrUy9Of5zs=", 1559390453);
                     } else if (this.hitStreak < (!var13 && !var25 ? 2 : 1)) {
                        var18 = S.d("RGwXkib0fiaZqpOkYOUb+eOVPQzbU5IvfxAl/cAZMO5DJz260zmTaEZSzhIXR5UXUGUrNWMRYI6Gwy5B", -1116807907);
                     } else {
                        this.releasePending = true;
                        this.pendingShot = new Recovered_4.Shot(
                           this.solution.prediction.confidence,
                           var11,
                           this.solution.ticks,
                           this.target.field_70122_E ? S.d("qWhiEFE2GlQSQpa/", 49247735) : S.d("5Ua47Mqa", -2088275309)
                        );
                        this.pendingShot.waited = this.mainWait();
                     }
                  } else {
                     if (this.solution == null) {
                        this.holdEased();
                     }

                     var18 = this.solution == null
                        ? (
                           var9 <= 0.0
                              ? S.d("CClq/Ya+R+qzVS2RJ+Uc7VtyRMJyZi5RCUN1KGnvYTYArmHFeJgNdVXqdNyNtg==", 433338027)
                              : S.d("E9L/9V0z1qHaXHmvG/NF9XgcwfrvkxuPz3FCkhpS3UHf+wTE5Bc=", 166973418)
                        )
                        : (
                           !this.solution.hit
                              ? S.d("gMitDGfb6M1cKk4y6KJPEt0Ru7wrHbqscD3mV4RdDrWYjqmvlP8WquN5Jt1u8av+7aM=", 1036287785)
                              : S.d("birWUS9FYy9e2dNI8sIt7hHX+8k6MpSb6UmqrTSKkG9wBk1xvD5/cHmT", 961209143)
                        );
                  }

                  if (var18 != null) {
                     String var30 = var18.replaceAll(S.d("vGmspll2GqYq8RQcoXk=", -237194642), S.d("aqI=", 1604178854));
                     Integer var31 = this.waits.get(var30);
                     this.waits.put(var30, var31 == null ? 1 : var31 + 1);
                  }

                  if (var18 != null && this.debug.getBoolean() && var3.field_70173_aa - this.lastDebugTick >= 10) {
                     this.lastDebugTick = var3.field_70173_aa;
                     Conditions.message(
                        S.d("+u2Fwr8srQAfKEe9", -692700404),
                        String.format(
                           S.d("lmEvgV3G4EVpvQSV9F3GhGT1+y4qEyDM0IxYR2W/u1AEnDiX7rnCu0yOnQgm5nrR", -119434131), var18, this.target.func_70005_c_(), var11
                        )
                     );
                  }
               }
            }
         } else {
            this.reset();
         }
      }
   }

   private void reset() {
      this.target = null;
      this.solution = null;
      this.hitStreak = 0;
      this.releasePending = false;
      this.easing = false;
   }

   private double lead() {
      return this.latencyMillis / 50.0 + 1.5;
   }

   private void followArrow(Minecraft var1) {
      Recovered_4.ArrowCheck var2 = this.arrowCheck;
      if (var2 != null) {
         if (var2.arrow == null) {
            for (Entity var4 : var1.field_71441_e.field_72996_f) {
               if (var4 instanceof EntityArrow && ((EntityArrow)var4).field_70250_c == var1.field_71439_g && var4.field_70173_aa <= 3) {
                  var2.arrow = (EntityArrow)var4;
                  break;
               }
            }
         }

         EntityArrow var23 = var2.arrow;
         boolean var24 = System.currentTimeMillis() > var2.until
            || var2.target.field_70128_L
            || var23 != null
               && (
                  var23.field_70128_L
                     || var23.field_70173_aa > 2
                        && var23.field_70165_t == var23.field_70169_q
                        && var23.field_70163_u == var23.field_70167_r
                        && var23.field_70161_v == var23.field_70166_s
               );
         if (var23 != null && !var23.field_70128_L) {
            double var5 = var2.target.field_70118_ct / 32.0;
            double var7 = var2.target.field_70116_cv / 32.0;
            double var9 = var23.field_70165_t - var5;
            double var11 = var23.field_70161_v - var7;
            double var13 = var23.field_70163_u - (var2.target.field_70117_cu / 32.0 + var2.target.field_70131_O * 0.5);
            double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
            if (var15 < var2.closest) {
               double var17 = var2.target.field_70165_t - var2.target.field_70169_q;
               double var19 = var2.target.field_70161_v - var2.target.field_70166_s;
               double var21 = Math.sqrt(var17 * var17 + var19 * var19);
               var2.closest = var15;
               var2.speed = var21;
               var2.along = var21 > 1.0E-4 ? (var9 * var17 + var11 * var19) / var21 : 0.0;
               var2.side = var21 > 1.0E-4 ? (var9 * -var19 + var11 * var17) / var21 : 0.0;
               var2.up = var13;
            }
         }

         if (var24) {
            this.arrowCheck = null;
            if (var2.shot != null) {
               var2.shot.checked = true;
               if (var23 != null && var2.closest < Double.MAX_VALUE) {
                  var2.shot.closest = var2.closest;
                  var2.shot.along = var2.along;
                  var2.shot.side = var2.side;
                  var2.shot.up = var2.up;
               }
            }

            if (this.debug.getBoolean() && var23 != null && var2.closest < Double.MAX_VALUE) {
               Conditions.message(
                  S.d("pyYYVEZCBDizKU2w", -1506807334),
                  String.format(
                     S.d("G81T0ye4XlXrcT3QLZdN6JgF20aFIzkMeXZfjg156h+bpL8iC4lyllOzCIp03K2zCbSGoPTBsSq1KIm3hNpdVzZKhp8ANVf0qx8m/HxqxVM=", -1006259155),
                     Math.abs(var2.along),
                     var2.along < 0.0 ? S.d("EmRkWBCLRNj7ViUb", -1279316716) : S.d("Y3ut3Tm+3YXJSw==", 1549088523),
                     Math.abs(var2.side),
                     var2.side < 0.0 ? S.d("e1DEgmL75lo=", 448920703) : S.d("37NNOB/xUxgNnQ==", 1098966783),
                     Math.abs(var2.up),
                     var2.up < 0.0 ? S.d("fe0yWSb0zuYJBg==", 829393813) : S.d("nK1+h9s2smOK1Q==", 480871728)
                  )
               );
            }
         }
      }
   }

   private void trackPlayers(Minecraft var1) {
      this.followArrow(var1);
      HashSet var2 = new HashSet();

      for (EntityPlayer var4 : var1.field_71441_e.field_73010_i) {
         if (var4 != var1.field_71439_g && !var4.field_70128_L && !(var4.func_110143_aJ() <= 0.0F)) {
            var2.add(var4.func_145782_y());
            this.tracker.update(var4);
         }
      }

      for (Integer var8 : this.seen) {
         if (!var2.contains(var8)) {
            this.tracker.forget(var8);
         }
      }

      this.seen.clear();
      this.seen.addAll(var2);
      NetworkPlayerInfo var7 = var1.func_147114_u() == null ? null : var1.func_147114_u().func_175102_a(var1.field_71439_g.func_110124_au());
      if (var7 != null && var7.func_178853_c() >= 0) {
         double var9 = Math.min(1000.0, var7.func_178853_c());
         this.latencyMillis = this.latencyMillis == 0.0 ? var9 : this.latencyMillis * 0.85 + var9 * 0.15;
      }
   }

   private EntityPlayer pickTarget(Minecraft var1, EntityPlayer var2) {
      double var3 = this.fov.getInt(16) >= 360 ? 180.0 : this.fov.getInt(16) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      EntityPlayer var8 = null;
      double var9 = var3;

      for (EntityPlayer var12 : var1.field_71441_e.field_73010_i) {
         if (this.valid(var1, var12, var3)) {
            double var13 = crosshairAngle(var1, var12);
            if (var13 < var9) {
               var9 = var13;
               var8 = var12;
            }
         }
      }

      return var5 && var8 != var2 && !(var9 + 1.25 < var6) ? var2 : var8;
   }

   private boolean valid(Minecraft var1, EntityPlayer var2, double var3) {
      if (var2 == null
         || var2 == var1.field_71439_g
         || var2.field_70128_L
         || var2.field_70725_aQ != 0
         || var2.func_110143_aJ() <= 0.0F
         || var1.field_71441_e.func_73045_a(var2.func_145782_y()) != var2) {
         return false;
      }

      if (Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.range.getInt(80);
      return var1.field_71439_g.func_70068_e(var2) <= var5 * var5 && var1.field_71439_g.func_70685_l(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, EntityPlayer var1) {
      double var2 = var1.field_70165_t - var0.field_71439_g.field_70165_t;
      double var4 = var1.field_70161_v - var0.field_71439_g.field_70161_v;
      double var6 = var1.field_70163_u + var1.func_70047_e() * 0.8 - (var0.field_71439_g.field_70163_u + var0.field_71439_g.func_70047_e());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.field_71439_g.field_70177_z, var0.field_71439_g.field_70125_A, var8, var9);
   }

   private Recovered_4.Solution solve(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, double var4) {
      double var6 = this.lead();
      double var8 = this.minimumConfidence.getInt(40) / 100.0;
      double var10 = -1.0;
      double var12 = 0.0;
      double[] var14 = null;
      double var15 = -1.0;

      for (double var17 = 0.5; var17 <= 70.0; var17 += 0.5) {
         double[] var19 = this.launchFor(var1, var2, var3, var6, var17);
         if (var19 != null) {
            double var20 = var19[3] - var4;
            if (var10 >= 0.0 && (var20 == 0.0 || var20 < 0.0 != var12 < 0.0)) {
               double var22 = var10;
               double var24 = var17;
               double var26 = var12;

               for (int var28 = 0; var28 < 12; var28++) {
                  double var29 = (var22 + var24) * 0.5;
                  double[] var31 = this.launchFor(var1, var2, var3, var6, var29);
                  if (var31 == null) {
                     break;
                  }

                  double var32 = var31[3] - var4;
                  if (var32 < 0.0 == var26 < 0.0) {
                     var22 = var29;
                     var26 = var32;
                  } else {
                     var24 = var29;
                  }
               }

               var15 = (var22 + var24) * 0.5;
               var14 = this.launchFor(var1, var2, var3, var6, var15);
               break;
            }

            var10 = var17;
            var12 = var20;
         }
      }

      if (var14 == null) {
         return null;
      }

      p.Prediction var34 = this.tracker.predict(var3, var1.field_71441_e, var6 + var15);
      double var18 = Math.sqrt(var14[0] * var14[0] + var14[2] * var14[2]);
      float var35 = (float)Math.toDegrees(Math.atan2(var14[2], var14[0])) - 90.0F;
      float var21 = (float)(-Math.toDegrees(Math.atan2(var14[1], var18)));
      int var36 = (int)Math.ceil(var15);
      boolean var23 = this.traceHits(var1, var2, var3, var35, var21, var6, var36, var4);
      return new Recovered_4.Solution(var35, var21, var36, var34, var23, var34 != null && var34.confidence >= var8);
   }

   private double[] launchFor(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, double var4, double var6) {
      p.Prediction var8 = this.tracker.predict(var3, var1.field_71441_e, var4 + var6);
      if (var8 == null) {
         return null;
      }

      double var9 = aimHeight(var1, var3, var8);
      double[] var11 = origin(var2);
      double var12 = Math.atan2(var8.z - var11[2], var8.x - var11[0]) - (Math.PI / 2);
      double var14 = var11[0] - Math.cos(var12) * 0.16;
      double var16 = var11[1] + var2.func_70047_e() - 0.10000000149;
      double var18 = var11[2] - Math.sin(var12) * 0.16;
      double var20 = 0.99;
      double var22 = (1.0 - Math.pow(var20, var6)) / (1.0 - var20);
      double var24 = 0.05 / (1.0 - var20) * (var6 - var22);
      double var26 = (var8.x - var14) / var22;
      double var28 = (var9 - var16 + var24) / var22;
      double var30 = (var8.z - var18) / var22;
      return new double[]{var26, var28, var30, Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30)};
   }

   private static double aimHeight(Minecraft var0, EntityPlayer var1, p.Prediction var2) {
      double var3 = var2.y + var1.field_70131_O * 0.58;
      if (!var2.airborne) {
         return var3;
      }

      double var5 = var1.field_70130_N * 0.5;
      AxisAlignedBB var7 = new AxisAlignedBB(var2.x - var5, var2.y - 2.0, var2.z - var5, var2.x + var5, var2.y + 0.01, var2.z + var5);
      double var8 = Double.NaN;

      for (AxisAlignedBB var11 : var0.field_71441_e.func_72945_a(var1, var7)) {
         if (var11.field_72337_e <= var2.y + 0.01 && (Double.isNaN(var8) || var11.field_72337_e > var8)) {
            var8 = var11.field_72337_e;
         }
      }

      double var12 = Double.isNaN(var8) ? Double.MAX_VALUE : var2.y - var8;
      return var12 > var1.field_70131_O - 0.4 ? var3 : var2.y + (var1.field_70131_O - Math.max(0.0, var12)) * 0.5;
   }

   private static double[] origin(EntityPlayerSP var0) {
      double[] var1 = Recovered_2g.serverPosition();
      return var1 != null ? var1 : new double[]{var0.field_70165_t, var0.field_70163_u, var0.field_70161_v};
   }

   private boolean traceHits(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, float var4, float var5, double var6, int var8, double var9) {
      double var11 = Math.toRadians(var4);
      double var13 = Math.toRadians(var5);
      double[] var15 = origin(var2);
      double var16 = var15[0] - Math.cos(var11) * 0.16;
      double var18 = var15[1] + var2.func_70047_e() - 0.10000000149;
      double var20 = var15[2] - Math.sin(var11) * 0.16;
      double var22 = -Math.sin(var11) * Math.cos(var13) * var9;
      double var24 = -Math.sin(var13) * var9;
      double var26 = Math.cos(var11) * Math.cos(var13) * var9;
      double var28 = var3.field_70130_N * 0.5;

      for (int var30 = 1; var30 <= var8 + 2; var30++) {
         Vec3 var31 = new Vec3(var16, var18, var20);
         Vec3 var32 = new Vec3(var16 + var22, var18 + var24, var20 + var26);
         MovingObjectPosition var33 = var1.field_71441_e.func_147447_a(var31, var32, false, true, false);
         p.Prediction var34 = this.tracker.predict(var3, var1.field_71441_e, var6 + var30 - 1.0);
         p.Prediction var35 = this.tracker.predict(var3, var1.field_71441_e, var6 + var30);
         if (var34 == null || var35 == null) {
            return false;
         }

         AxisAlignedBB var36 = new AxisAlignedBB(
               Math.min(var34.x, var35.x) - var28,
               Math.min(var34.y, var35.y),
               Math.min(var34.z, var35.z) - var28,
               Math.max(var34.x, var35.x) + var28,
               Math.max(var34.y, var35.y) + var3.field_70131_O,
               Math.max(var34.z, var35.z) + var28
            )
            .func_72314_b(0.3, 0.3, 0.3);
         if (var36.func_72318_a(var31)) {
            return true;
         }

         MovingObjectPosition var37 = var36.func_72327_a(var31, var32);
         double var38 = var33 == null ? Double.MAX_VALUE : var31.func_72436_e(var33.field_72307_f);
         if (var37 != null && var31.func_72436_e(var37.field_72307_f) <= var38) {
            return true;
         }

         if (var33 != null) {
            return false;
         }

         var16 += var22;
         var18 += var24;
         var20 += var26;
         var22 *= 0.99;
         var24 = var24 * 0.99 - 0.05;
         var26 *= 0.99;
      }

      return false;
   }

   private static boolean reachable(Recovered_4.Solution var0, EntityPlayer var1) {
      p.Prediction var2 = var0.prediction;
      if (var2 == null) {
         return false;
      }

      if (var2.airborne) {
         return true;
      }

      double var3 = var2.y - var1.field_70117_cu / 32.0;
      PotionEffect var5 = var1.func_70660_b(Potion.field_76430_j);
      double var6 = 1.5 + (var5 == null ? 0.0 : (var5.func_76458_c() + 1) * 0.75);
      return var3 >= -1.5 && var3 <= var6;
   }

   private static boolean drawingBow(Minecraft var0) {
      ItemStack var1 = var0.field_71439_g.func_70694_bm();
      return Mouse.isButtonDown(1) && var1 != null && var1.func_77973_b() instanceof ItemBow;
   }

   static double arrowSpeed(int var0) {
      double var1 = var0 / 20.0;
      double var3 = Math.min(1.0, (var1 * var1 + var1 * 2.0) / 3.0);
      return var3 < 0.1 ? 0.0 : var3 * 3.0;
   }

   private void easeToward(EntityPlayerSP var1, float var2, float var3) {
      if (!this.easing || !RotationManager.get().sentBy(this)) {
         this.easedYaw = RotationManager.get().getSentYaw();
         this.easedPitch = RotationManager.get().getSentPitch();
         this.easing = true;
      }

      float var4 = this.turnRate;
      this.easedYaw = this.easedYaw + step(MathHelper.func_76142_g(var2 - this.easedYaw), 40.0F * var4 / 0.45F, var4);
      this.easedPitch = MathHelper.func_76131_a(this.easedPitch + step(var3 - this.easedPitch, 15.0F * var4 / 0.45F, var4), -90.0F, 90.0F);
      RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
   }

   private void holdEased() {
      if (this.easing) {
         if (!RotationManager.get().sentBy(this)) {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
         }

         RotationManager.get().aim(this, 50, this.easedYaw, this.easedPitch, true);
      }
   }

   private void easeBack(EntityPlayerSP var1) {
      if (this.easing) {
         if (RotationManager.get().takenOver(this)) {
            this.easing = false;
         } else {
            this.easedYaw = RotationManager.get().getSentYaw();
            this.easedPitch = RotationManager.get().getSentPitch();
            float var2 = var1.field_70177_z - this.easedYaw;
            float var3 = var1.field_70125_A - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 40.0F);
               this.easedPitch = MathHelper.func_76131_a(this.easedPitch + step(var3, 15.0F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1) {
      return step(var0, var1, 0.45F);
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : MathHelper.func_76131_a(var0 * var2, -var1, var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean()
         && this.visualise.getBoolean()
         && this.target != null
         && this.solution != null
         && this.solution.prediction != null
         && var2.field_71441_e != null) {
         p.Prediction var3 = this.solution.prediction;
         double var4 = this.target.field_70130_N * 0.5;
         double var6 = var2.func_175598_ae().field_78730_l;
         double var8 = var2.func_175598_ae().field_78731_m;
         double var10 = var2.func_175598_ae().field_78728_n;
         AxisAlignedBB var12 = new AxisAlignedBB(
            var3.x - var4 - var6, var3.y - var8, var3.z - var4 - var10, var3.x + var4 - var6, var3.y + this.target.field_70131_O - var8, var3.z + var4 - var10
         );
         AxisAlignedBB var13 = new AxisAlignedBB(
            var3.x - 0.14 - var6,
            var3.y + this.target.field_70131_O * 0.58 - 0.14 - var8,
            var3.z - 0.14 - var10,
            var3.x + 0.14 - var6,
            var3.y + this.target.field_70131_O * 0.58 + 0.14 - var8,
            var3.z + 0.14 - var10
         );
         GlStateManager.func_179094_E();
         GlStateManager.func_179090_x();
         GL11.glDisable(3553);
         GlStateManager.func_179140_f();
         GlStateManager.func_179097_i();
         GlStateManager.func_179132_a(false);
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GL11.glLineWidth(2.0F);

         try {
            float var14 = 1.0F;
            float var15 = 0.85F;
            float var16 = 0.25F;
            brackets(var12, var14, var15, var16);
            cross(var13, var14, var15, var16);
         } finally {
            GL11.glLineWidth(1.0F);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179126_j();
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.func_179121_F();
         }
      }
   }

   private static void brackets(AxisAlignedBB var0, float var1, float var2, float var3) {
      Tessellator var4 = Tessellator.func_178181_a();
      WorldRenderer var5 = var4.func_178180_c();
      double[] var6 = new double[]{var0.field_72340_a, var0.field_72336_d};
      double[] var7 = new double[]{var0.field_72338_b, var0.field_72337_e};
      double[] var8 = new double[]{var0.field_72339_c, var0.field_72334_f};
      double var9 = 0.2;
      var5.func_181668_a(1, DefaultVertexFormats.field_181706_f);

      for (int var11 = 0; var11 < 2; var11++) {
         for (int var12 = 0; var12 < 2; var12++) {
            for (int var13 = 0; var13 < 2; var13++) {
               double var14 = var6[var11];
               double var16 = var7[var12];
               double var18 = var8[var13];
               double var20 = var11 == 0 ? var9 : -var9;
               double var22 = var12 == 0 ? var9 : -var9;
               double var24 = var13 == 0 ? var9 : -var9;
               var5.func_181662_b(var14, var16, var18).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
               var5.func_181662_b(var14 + var20, var16, var18).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
               var5.func_181662_b(var14, var16, var18).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
               var5.func_181662_b(var14, var16 + var22, var18).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
               var5.func_181662_b(var14, var16, var18).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
               var5.func_181662_b(var14, var16, var18 + var24).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
            }
         }
      }

      var4.func_78381_a();
   }

   private static void cross(AxisAlignedBB var0, float var1, float var2, float var3) {
      Tessellator var4 = Tessellator.func_178181_a();
      WorldRenderer var5 = var4.func_178180_c();
      double var6 = (var0.field_72340_a + var0.field_72336_d) / 2.0;
      double var8 = (var0.field_72338_b + var0.field_72337_e) / 2.0;
      double var10 = (var0.field_72339_c + var0.field_72334_f) / 2.0;
      double var12 = (var0.field_72336_d - var0.field_72340_a) / 2.0;
      var5.func_181668_a(1, DefaultVertexFormats.field_181706_f);
      var5.func_181662_b(var6 - var12, var8, var10).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var5.func_181662_b(var6 + var12, var8, var10).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var5.func_181662_b(var6, var8 - var12, var10).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var5.func_181662_b(var6, var8 + var12, var10).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var5.func_181662_b(var6, var8, var10 - var12).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var5.func_181662_b(var6, var8, var10 + var12).func_181666_a(var1, var2, var3, 1.0F).func_181675_d();
      var4.func_78381_a();
   }

   private static final class ArrowCheck {
      final EntityPlayer target;
      final long until;
      EntityArrow arrow;
      double closest = Double.MAX_VALUE;
      double along;
      double side;
      double up;
      double speed;
      Recovered_4.Shot shot;

      ArrowCheck(EntityPlayer var1, long var2) {
         this.target = var1;
         this.until = var2;
      }
   }

   private static final class Shot {
      final double confidence;
      final double distance;
      final int flight;
      final String target;
      int draw;
      long at;
      long expires;
      String waited = S.d("s7A=", -843429251);
      boolean hit;
      boolean checked;
      double closest = -1.0;
      double along;
      double side;
      double up;

      Shot(double var1, double var3, int var5, String var6) {
         this.confidence = var1;
         this.distance = var3;
         this.flight = var5;
         this.target = var6;
      }
   }

   private static final class Solution {
      final float yaw;
      final float pitch;
      final int ticks;
      final p.Prediction prediction;
      final boolean hit;
      final boolean sure;

      Solution(float var1, float var2, int var3, p.Prediction var4, boolean var5, boolean var6) {
         this.yaw = var1;
         this.pitch = var2;
         this.ticks = var3;
         this.prediction = var4;
         this.hit = var5;
         this.sure = var6;
      }
   }
}
