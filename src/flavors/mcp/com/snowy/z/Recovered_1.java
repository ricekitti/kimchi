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

public final class Recovered_1 {
   public static final String CAT = S.d("BeiljdXE8I+V9Gpf", -103745085);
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
   private Recovered_1.ArrowCheck arrowCheck;
   private int lastDebugTick;
   private float turnRate = 0.45F;
   private final Property turnSpeed;
   private double lagBoost;
   private double lastGap = -1.0;
   private int fallingBehind;
   private final Map<String, Integer> waits = new HashMap<>();
   private Recovered_1.Shot pendingShot;
   private final List<Recovered_1.Shot> shots = new ArrayList<>();
   private final Recovered_2 tracker = new Recovered_2();
   private final Set<Integer> seen = new HashSet<>();
   private EntityPlayer target;
   private Recovered_1.Solution solution;
   private int hitStreak;
   private boolean releasePending;
   private boolean easing;
   private float easedYaw;
   private float easedPitch;
   private double latencyMillis;

   public Recovered_1(Configuration var1) {
      Claims.register(this, 50, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_1.this.target != null;
         }
      });
      this.enabled = var1.get(
         S.d("8231O8InCktWWaG6", 1770940556),
         S.d("5sMpaefzN+A5Hfehh0g=", 629984598),
         false,
         S.d(
            "V/UTklXlxH1+TjO9MbYHFFFgEApCn//UuwaElaz3CKe0OIxWPhuCUT2cLSiXV6rJqxTfrIEP1zutspwIMhllhHFx6EmH+6GldMtqu+P0IhZIKEXFn0/acVvS7ofAIND1ArN83g==",
            -1342467146
         )
      );
      this.fov = var1.get(
         S.d("x4rODpVbJ54anJAo", -2077981017),
         S.d("EnJ/CAcJ", 1244177880),
         16,
         S.d(
            "QCXSCdWL9OoVWE9ZzLZPUwQysOqbWZqvHmxelUgAtjsB3B5sGJJTk3/3PZp05G9get1JUKHD/9DCN7Cx96F9j17E5XA8Az93S4OHr6fQEFZ1a7gmYcxnmWw8LU0ElkhK5gJDbL9FuwYZDhoubaFdCRW27EVVgImN/BHAW7cL+MC52vwFz8N6T68lM9itObBV+8h14TTvphhxXlgEKFXurtoLGk/1wPG+KTpVgJx3",
            1783385811
         ),
         0,
         360
      );
      this.range = var1.get(
         S.d("iwfZn7x5AaFBgFuC", -1970398584),
         S.d("z4FADfDYLKBa5Q==", 374829507),
         80,
         S.d("lp+23wKqU2W8U5MU/bNQ677pCWPRREmZWt7VAY/oz9E4DbAnb+Ablmr/RAl7/fqxKy21MqI2a9uglg==", -1781895661),
         8,
         160
      );
      var1.getCategory(S.d("M07xIK7V/CpigIgG", 1608543564)).remove(S.d("VofEIgM2Ob7WIE6nWAq2f5WEi7U=", -2072835228));
      this.adaptiveDraw = var1.get(
         S.d("vbcFcwFIaCZdkX2P", 566482571),
         S.d("YPAWW4XyzkRb0rD+lBy1F3mMUTHJpMawOKM=", 2121067589),
         true,
         S.d("SKm/7HP0ebk7lluhgMjatwtb5c1+YG03Lk9eiMYvXfq1OVE24x7SQwSsrKNPAYwSxPkwsCxDn8QK56ynmSUL8blbSFSZyhrNJ6jkoIEPwXdUMSnMdZNTzT1iFV/SYxv7", 1697260841)
      );
      this.minimumConfidence = var1.get(
         S.d("FCpHDTEqSRdV34RX", -247145951),
         S.d("N96DfWAbpRu9QHeelGg8wDqv7EpeB6Zp7zjTOtyyb/DwEiDW", -1970750579),
         40,
         S.d("jzZpNnWPKQwkdyd2HWsSrD/SsQLqyhGTRossM4DW9u0bAhGp9XxHA64fJ7an4Ee1RKQ7uBRRMVvO8TBJlG4DlxoN", -1174041170),
         20,
         95
      );
      this.ignoreTeammates = var1.get(
         S.d("0u6Iw92feqNAenCF", -1035194813),
         S.d("3oNgEfA8s4UIOp1AUQSotVqcrO7uUunYP69pNCPZzFw=", -2084350424),
         true,
         S.d("IWG+dLr8RGsHotoDs/Bf/RH8tqlLxNnXWjE3IyPM5unMKfeWGbqWmSya", -968521188)
      );
      this.requireLeftClick = var1.get(
         S.d("fv1jyrdyTR9SR7Um", -1505229559),
         S.d("SJE7NjkuKT+1WXH6LoCqiE3wGDw6QL1TEGp9EjrNagjXruoK", 736458714),
         false,
         S.d("LpOB+olMANcTv+CrvMND5ZdG0SD0r/Ow5jCHbPbAfb5HogHIaiDtBJ70TpHexhSUbrHVk7t4eNP/qmygFEI=", -1777882790)
      );
      this.visualise = var1.get(
         S.d("53/LOC/lDz976rOr", 57568611),
         S.d("Y74tCe7JMTBXl+B5IcFcVSvG", -747717100),
         false,
         S.d("6Cpz5P9hpXIucKmseM1qHixT0Dab8QDVqy/E7hJktpGBbtRWC/Mbbx3Df1XPruwN3CQB2PtCapTzXuaFIfhYfba7PGUvmQH6+bC0zcZADvhBQz4xI3k=", -404557877)
      );
      var1.getCategory(S.d("zljAlpE2aHqPf+dk", 197058865)).remove(S.d("orCCOK6X1w9zh2/S1wsf+kjTZ4uziA==", -1197535556));
      var1.getCategory(S.d("mFvnT5D+VYzmplX9", -719813296)).remove(S.d("NXpP2kAVbFde2NM9XR0p8PmuAprZmpEz", -2125854462));
      this.turnSpeed = var1.get(
         S.d("8EinVabmu1dBaOzG", 1596024357),
         S.d("JMtT8QFiVZHCETiSJ6CYCZr8/Rw=", 1198277442),
         45,
         S.d("wCjS9Okz82riMzBmfpdqXjU4Eia3m8Xf39mxNObX1fse8qQw1ctghebwfHzd1Z3t", 1408395269),
         20,
         100
      );
      var1.getCategory(S.d("ycH9CCKJvqKHKCjo", -394218196)).remove(S.d("+GO7LxHCp6YuTw==", 1407190352));
      var1.getCategory(S.d("ELPp6xda5o+s0pkA", 1026195108)).remove(S.d("WQ69m05WZRl7pZtiFn+4NbJd", -1596911479));
      this.debug = Property.alwaysOff(S.d("Q6bNbGh2vFp5jQ==", -458308175));
      this.logShots = Property.alwaysOff(S.d("jBwBp0VGmh8FeV7AzzoP9swL", -1281003436));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (var1 instanceof S12PacketEntityVelocity) {
               final S12PacketEntityVelocity var2 = (S12PacketEntityVelocity)var1;
               Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                  @Override
                  public void run() {
                     Recovered_1.this.tracker.knocked(var2.getEntityID(), var2.getMotionX() / 8000.0, var2.getMotionY() / 8000.0, var2.getMotionZ() / 8000.0);
                  }
               });
            } else if (var1 instanceof S2BPacketChangeGameState && ((S2BPacketChangeGameState)var1).getGameState() == 6) {
               Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                  @Override
                  public void run() {
                     Recovered_1.this.shotLanded();
                  }
               });
            }
         }
      });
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

   private void noteLag(Recovered_1.Solution var1) {
      double var2 = Math.abs(MathHelper.wrapAngleTo180_float(var1.yaw - this.easedYaw)) + Math.abs(var1.pitch - this.easedPitch);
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
      String var1 = S.d("T9U=", -1926750404);
      int var2 = 0;

      for (Entry var4 : this.waits.entrySet()) {
         if ((Integer)var4.getValue() > var2) {
            var2 = (Integer)var4.getValue();
            var1 = (String)var4.getKey();
         }
      }

      return var2 == 0 ? S.d("sl8=", 1515004608) : var1 + S.d("CfaQ4w==", -736106527) + var2;
   }

   private void shotLanded() {
      long var1 = System.currentTimeMillis();

      for (Recovered_1.Shot var4 : this.shots) {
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
            Recovered_1.Shot var5 = this.shots.get(var4);
            if (var2 > var5.expires && (var5.checked || var2 > var5.expires + 2000L)) {
               write(this.shots.remove(var4));
            }
         }
      }
   }

   private static void write(Recovered_1.Shot var0) {
      File var1 = new File(
         new File(Minecraft.getMinecraft().mcDataDir, S.d("LhvtTS9gwMyXkQ==", -665495684)),
         S.d("NntjgCX9HQvhpDuT/GpMrNpcvy1dpeUr1D9mlpj+zP90Ubkq+ss=", 1882711903)
      );
      boolean var2 = !var1.exists();
      var1.getParentFile().mkdirs();

      try (FileWriter var3 = new FileWriter(var1, true)) {
         if (var2) {
            var3.write(
               S.d(
                  "Bk5jdl22pHwAq/umVLxTV5xj8rdp0haPCeHQqwTbQPUWXTri4V7h+9HlJv9bXvKTGZPXJ55H3HuLYCSe7TWq3fDWHQgKWtpGzisS2C2c3dhtKxWjfVKD4F7ITgcJb2Cew45MgCc6b+KoCIJ0VtAYMuRwLfzJHBEOVCDCEFihNlBveFlLnaWnyfns4Iz9ccEpvuCXbQfq9bLNZAc4LrO5vtwFH1dAZ4g20lzTnmq48jen77FJCy7AE2FY",
                  -1255514906
               )
            );
         }

         var3.write(
            String.format(
               Locale.ROOT,
               S.d(
                  "kB/1/e+sUkx08Y5vXQA6uEZSIQPZJJIBG+5e/Mqu2Puq2/9QeaRAQBVQIM1CvxFJ3qUoX09RrDvtSOdCXrkugycn+xix4TCFrgj/ZIqLEeQvZvJ9ZwikSNqAQrfhtFn6xY8=",
                  1414312045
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         EntityPlayerSP var3 = var2.thePlayer;
         if (this.enabled.getBoolean() && var3 != null && var2.theWorld != null && !var3.isDead) {
            if (this.releasePending) {
               this.releasePending = false;
               if (!RotationManager.get().sentBy(this)) {
                  this.hitStreak = 0;
               } else if (drawingBow(var2) && var3.isUsingItem() && arrowSpeed(var3.getItemInUseDuration()) > 0.0 && this.target != null) {
                  int var4 = var3.getItemInUseDuration();
                  var2.playerController.onStoppedUsingItem(var3);
                  if (this.arrowCheck != null && this.arrowCheck.shot != null) {
                     this.arrowCheck.shot.checked = true;
                  }

                  this.arrowCheck = new Recovered_1.ArrowCheck(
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
            boolean var29 = var2.currentScreen == null
               && var2.inGameHasFocus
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
                  int var6 = var3.isUsingItem() ? var3.getItemInUseDuration() : 0;
                  int var7 = var6 + 1;
                  boolean var8 = this.adaptiveDraw.getBoolean();
                  double var9 = var8 ? arrowSpeed(var7) : 3.0;
                  this.solution = var9 > 0.0 ? this.solve(var2, var3, this.target, var9) : null;
                  if (this.solution != null && this.solution.hit) {
                     this.hitStreak++;
                  } else {
                     this.hitStreak = 0;
                  }

                  double var11 = var3.getDistanceToEntity(this.target);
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
                           S.d("lFhS4AUe5ibJ4veyUXsMx57/qCPRqcWPgTL6EMEGN34Ro46sUWg5xK3SqSTnd9ZhM4yJFg==", 2132836897),
                           this.solution.prediction.confidence * 100.0,
                           var26 * 100.0
                        );
                     } else if (!var19) {
                        var18 = S.d("po1Lq9e4ZLWM06U7ZU+9y6wO", -2040973322)
                           + var6
                           + S.d("yCrsis0e1jtwtHraVJyqSHFR3Ac=", 1309245579)
                           + this.solution.ticks
                           + S.d("JqXr/w==", -1448842728);
                     } else if (!var22) {
                        var18 = S.d("kf55TjLtGX+Nm0FoAb39WaSGEIrD7KX8lrfSpi9ND6ncHmYYHxmP/IN8PdRIp1Gsmu3grvGV1iT+Pfa0HFoA2JqwQMozB2XvoyzXiew/rT0=", -283670194);
                     } else if (this.hitStreak < (!var13 && !var25 ? 2 : 1)) {
                        var18 = S.d("Oa67hDnyDndpC1d8OZf1yRJ1MKXMaZOgwBAvaTKDT58hLQBmFTtK5dzaUzDxJfgZhOH2RNLOkLahP1ms", 1578164301);
                     } else {
                        this.releasePending = true;
                        this.pendingShot = new Recovered_1.Shot(
                           this.solution.prediction.confidence,
                           var11,
                           this.solution.ticks,
                           this.target.onGround ? S.d("e30Vx1Qq8CJP0GBq", 73484255) : S.d("J1SSk1qa", -1164403795)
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
                              ? S.d("cCob6cq047sYuUFjRFWqCaH63bMZvFTIEAHayY1wLqItME8cLLdWbNoGYmmQdw==", 1281104038)
                              : S.d("BCgN497Mxg2ak587MxvWThEqNpDKrXl78OKslr0JXOHRayFCEbM=", -1428252885)
                        )
                        : (
                           !this.solution.hit
                              ? S.d("7rBkjVXWEi1qOptARy9uKYWSnsEygnNWFs0RA0Y/HyAS6PZ73/0rc06hYFgF8cCfv9Y=", -1413813457)
                              : S.d("KGAGWGTR1cN4t40wgb/LXGhe2QFuMWfoPDUt67EIjqZ6snnHpKCNQHH9", 1946581299)
                        );
                  }

                  if (var18 != null) {
                     String var30 = var18.replaceAll(S.d("xju09wL3sem3WW+uh/U=", -2002069114), S.d("8d0=", -1771540191));
                     Integer var31 = this.waits.get(var30);
                     this.waits.put(var30, var31 == null ? 1 : var31 + 1);
                  }

                  if (var18 != null && this.debug.getBoolean() && var3.ticksExisted - this.lastDebugTick >= 10) {
                     this.lastDebugTick = var3.ticksExisted;
                     Conditions.message(
                        S.d("3+Hf++qKeLqABMTH", -1796015441),
                        String.format(S.d("cAVvcbhCwa4IYmycYylNwPqmdzmtSWVO6HZicZnasRqIRE0jM+FZ3NwwNr6ptqKp", 908702815), var18, this.target.getName(), var11)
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
      Recovered_1.ArrowCheck var2 = this.arrowCheck;
      if (var2 != null) {
         if (var2.arrow == null) {
            for (Entity var4 : var1.theWorld.loadedEntityList) {
               if (var4 instanceof EntityArrow && ((EntityArrow)var4).shootingEntity == var1.thePlayer && var4.ticksExisted <= 3) {
                  var2.arrow = (EntityArrow)var4;
                  break;
               }
            }
         }

         EntityArrow var23 = var2.arrow;
         boolean var24 = System.currentTimeMillis() > var2.until
            || var2.target.isDead
            || var23 != null
               && (var23.isDead || var23.ticksExisted > 2 && var23.posX == var23.prevPosX && var23.posY == var23.prevPosY && var23.posZ == var23.prevPosZ);
         if (var23 != null && !var23.isDead) {
            double var5 = var2.target.serverPosX / 32.0;
            double var7 = var2.target.serverPosZ / 32.0;
            double var9 = var23.posX - var5;
            double var11 = var23.posZ - var7;
            double var13 = var23.posY - (var2.target.serverPosY / 32.0 + var2.target.height * 0.5);
            double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
            if (var15 < var2.closest) {
               double var17 = var2.target.posX - var2.target.prevPosX;
               double var19 = var2.target.posZ - var2.target.prevPosZ;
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
                  S.d("NNvJXP/QjygiL4tC", -1326027674),
                  String.format(
                     S.d("G4mEJZE2AHNNO3zpXyK8GCgUkUiWId78XBX9K2UTKqc8EbcIu6kjkeSPnyPvPY/bDz3np2wLXKGrvg5C4UJ6Vl+uQh8fHKW0md/i1HQEXTw=", -1481185241),
                     Math.abs(var2.along),
                     var2.along < 0.0 ? S.d("53oYDVS5Fau6IkJn", 1174900857) : S.d("tgrX1lnIItiw+A==", -335060919),
                     Math.abs(var2.side),
                     var2.side < 0.0 ? S.d("uKlR+ATNCXk=", -261221244) : S.d("M6Yx00NSrPVsLw==", 2121353316),
                     Math.abs(var2.up),
                     var2.up < 0.0 ? S.d("KTDyjuAXLSISVA==", -1475797291) : S.d("GFQg7rUCAU8k4w==", 318168162)
                  )
               );
            }
         }
      }
   }

   private void trackPlayers(Minecraft var1) {
      this.followArrow(var1);
      HashSet var2 = new HashSet();

      for (EntityPlayer var4 : var1.theWorld.playerEntities) {
         if (var4 != var1.thePlayer && !var4.isDead && !(var4.getHealth() <= 0.0F)) {
            var2.add(var4.getEntityId());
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
      NetworkPlayerInfo var7 = var1.getNetHandler() == null ? null : var1.getNetHandler().getPlayerInfo(var1.thePlayer.getUniqueID());
      if (var7 != null && var7.getResponseTime() >= 0) {
         double var9 = Math.min(1000.0, var7.getResponseTime());
         this.latencyMillis = this.latencyMillis == 0.0 ? var9 : this.latencyMillis * 0.85 + var9 * 0.15;
      }
   }

   private EntityPlayer pickTarget(Minecraft var1, EntityPlayer var2) {
      double var3 = this.fov.getInt(16) >= 360 ? 180.0 : this.fov.getInt(16) / 2.0;
      boolean var5 = var2 != null && this.valid(var1, var2, var3);
      double var6 = var5 ? crosshairAngle(var1, var2) : Double.MAX_VALUE;
      EntityPlayer var8 = null;
      double var9 = var3;

      for (EntityPlayer var12 : var1.theWorld.playerEntities) {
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
         || var2 == var1.thePlayer
         || var2.isDead
         || var2.deathTime != 0
         || var2.getHealth() <= 0.0F
         || var1.theWorld.getEntityByID(var2.getEntityId()) != var2) {
         return false;
      }

      if (Bots.isBot(var1, var2)) {
         return false;
      }

      if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return false;
      }

      double var5 = this.range.getInt(80);
      return var1.thePlayer.getDistanceSqToEntity(var2) <= var5 * var5 && var1.thePlayer.canEntityBeSeen(var2) && crosshairAngle(var1, var2) <= var3;
   }

   private static double crosshairAngle(Minecraft var0, EntityPlayer var1) {
      double var2 = var1.posX - var0.thePlayer.posX;
      double var4 = var1.posZ - var0.thePlayer.posZ;
      double var6 = var1.posY + var1.getEyeHeight() * 0.8 - (var0.thePlayer.posY + var0.thePlayer.getEyeHeight());
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var2)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var6, Math.sqrt(var2 * var2 + var4 * var4))));
      return AngleUtils.between(var0.thePlayer.rotationYaw, var0.thePlayer.rotationPitch, var8, var9);
   }

   private Recovered_1.Solution solve(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, double var4) {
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

      Recovered_2.Prediction var34 = this.tracker.predict(var3, var1.theWorld, var6 + var15);
      double var18 = Math.sqrt(var14[0] * var14[0] + var14[2] * var14[2]);
      float var35 = (float)Math.toDegrees(Math.atan2(var14[2], var14[0])) - 90.0F;
      float var21 = (float)(-Math.toDegrees(Math.atan2(var14[1], var18)));
      int var36 = (int)Math.ceil(var15);
      boolean var23 = this.traceHits(var1, var2, var3, var35, var21, var6, var36, var4);
      return new Recovered_1.Solution(var35, var21, var36, var34, var23, var34 != null && var34.confidence >= var8);
   }

   private double[] launchFor(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, double var4, double var6) {
      Recovered_2.Prediction var8 = this.tracker.predict(var3, var1.theWorld, var4 + var6);
      if (var8 == null) {
         return null;
      }

      double var9 = aimHeight(var1, var3, var8);
      double[] var11 = origin(var2);
      double var12 = Math.atan2(var8.z - var11[2], var8.x - var11[0]) - (Math.PI / 2);
      double var14 = var11[0] - Math.cos(var12) * 0.16;
      double var16 = var11[1] + var2.getEyeHeight() - 0.10000000149;
      double var18 = var11[2] - Math.sin(var12) * 0.16;
      double var20 = 0.99;
      double var22 = (1.0 - Math.pow(var20, var6)) / (1.0 - var20);
      double var24 = 0.05 / (1.0 - var20) * (var6 - var22);
      double var26 = (var8.x - var14) / var22;
      double var28 = (var9 - var16 + var24) / var22;
      double var30 = (var8.z - var18) / var22;
      return new double[]{var26, var28, var30, Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30)};
   }

   private static double aimHeight(Minecraft var0, EntityPlayer var1, Recovered_2.Prediction var2) {
      double var3 = var2.y + var1.height * 0.58;
      if (!var2.airborne) {
         return var3;
      }

      double var5 = var1.width * 0.5;
      AxisAlignedBB var7 = new AxisAlignedBB(var2.x - var5, var2.y - 2.0, var2.z - var5, var2.x + var5, var2.y + 0.01, var2.z + var5);
      double var8 = Double.NaN;

      for (AxisAlignedBB var11 : var0.theWorld.getCollidingBoundingBoxes(var1, var7)) {
         if (var11.maxY <= var2.y + 0.01 && (Double.isNaN(var8) || var11.maxY > var8)) {
            var8 = var11.maxY;
         }
      }

      double var12 = Double.isNaN(var8) ? Double.MAX_VALUE : var2.y - var8;
      return var12 > var1.height - 0.4 ? var3 : var2.y + (var1.height - Math.max(0.0, var12)) * 0.5;
   }

   private static double[] origin(EntityPlayerSP var0) {
      double[] var1 = Recovered_1h.serverPosition();
      return var1 != null ? var1 : new double[]{var0.posX, var0.posY, var0.posZ};
   }

   private boolean traceHits(Minecraft var1, EntityPlayerSP var2, EntityPlayer var3, float var4, float var5, double var6, int var8, double var9) {
      double var11 = Math.toRadians(var4);
      double var13 = Math.toRadians(var5);
      double[] var15 = origin(var2);
      double var16 = var15[0] - Math.cos(var11) * 0.16;
      double var18 = var15[1] + var2.getEyeHeight() - 0.10000000149;
      double var20 = var15[2] - Math.sin(var11) * 0.16;
      double var22 = -Math.sin(var11) * Math.cos(var13) * var9;
      double var24 = -Math.sin(var13) * var9;
      double var26 = Math.cos(var11) * Math.cos(var13) * var9;
      double var28 = var3.width * 0.5;

      for (int var30 = 1; var30 <= var8 + 2; var30++) {
         Vec3 var31 = new Vec3(var16, var18, var20);
         Vec3 var32 = new Vec3(var16 + var22, var18 + var24, var20 + var26);
         MovingObjectPosition var33 = var1.theWorld.rayTraceBlocks(var31, var32, false, true, false);
         Recovered_2.Prediction var34 = this.tracker.predict(var3, var1.theWorld, var6 + var30 - 1.0);
         Recovered_2.Prediction var35 = this.tracker.predict(var3, var1.theWorld, var6 + var30);
         if (var34 == null || var35 == null) {
            return false;
         }

         AxisAlignedBB var36 = new AxisAlignedBB(
               Math.min(var34.x, var35.x) - var28,
               Math.min(var34.y, var35.y),
               Math.min(var34.z, var35.z) - var28,
               Math.max(var34.x, var35.x) + var28,
               Math.max(var34.y, var35.y) + var3.height,
               Math.max(var34.z, var35.z) + var28
            )
            .expand(0.3, 0.3, 0.3);
         if (var36.isVecInside(var31)) {
            return true;
         }

         MovingObjectPosition var37 = var36.calculateIntercept(var31, var32);
         double var38 = var33 == null ? Double.MAX_VALUE : var31.squareDistanceTo(var33.hitVec);
         if (var37 != null && var31.squareDistanceTo(var37.hitVec) <= var38) {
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

   private static boolean reachable(Recovered_1.Solution var0, EntityPlayer var1) {
      Recovered_2.Prediction var2 = var0.prediction;
      if (var2 == null) {
         return false;
      }

      if (var2.airborne) {
         return true;
      }

      double var3 = var2.y - var1.serverPosY / 32.0;
      PotionEffect var5 = var1.getActivePotionEffect(Potion.jump);
      double var6 = 1.5 + (var5 == null ? 0.0 : (var5.getAmplifier() + 1) * 0.75);
      return var3 >= -1.5 && var3 <= var6;
   }

   private static boolean drawingBow(Minecraft var0) {
      ItemStack var1 = var0.thePlayer.getHeldItem();
      return Mouse.isButtonDown(1) && var1 != null && var1.getItem() instanceof ItemBow;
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
      this.easedYaw = this.easedYaw + step(MathHelper.wrapAngleTo180_float(var2 - this.easedYaw), 40.0F * var4 / 0.45F, var4);
      this.easedPitch = MathHelper.clamp_float(this.easedPitch + step(var3 - this.easedPitch, 15.0F * var4 / 0.45F, var4), -90.0F, 90.0F);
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
            float var2 = var1.rotationYaw - this.easedYaw;
            float var3 = var1.rotationPitch - this.easedPitch;
            if (Math.abs(var2) < 1.0F && Math.abs(var3) < 1.0F) {
               this.easing = false;
            } else {
               this.easedYaw = this.easedYaw + step(var2, 40.0F);
               this.easedPitch = MathHelper.clamp_float(this.easedPitch + step(var3, 15.0F), -90.0F, 90.0F);
               RotationManager.get().aim(this, 10, this.easedYaw, this.easedPitch, true);
            }
         }
      }
   }

   private static float step(float var0, float var1) {
      return step(var0, var1, 0.45F);
   }

   private static float step(float var0, float var1, float var2) {
      return Math.abs(var0) <= 0.08F ? var0 : MathHelper.clamp_float(var0 * var2, -var1, var1);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean()
         && this.visualise.getBoolean()
         && this.target != null
         && this.solution != null
         && this.solution.prediction != null
         && var2.theWorld != null) {
         Recovered_2.Prediction var3 = this.solution.prediction;
         double var4 = this.target.width * 0.5;
         double var6 = var2.getRenderManager().viewerPosX;
         double var8 = var2.getRenderManager().viewerPosY;
         double var10 = var2.getRenderManager().viewerPosZ;
         AxisAlignedBB var12 = new AxisAlignedBB(
            var3.x - var4 - var6, var3.y - var8, var3.z - var4 - var10, var3.x + var4 - var6, var3.y + this.target.height - var8, var3.z + var4 - var10
         );
         AxisAlignedBB var13 = new AxisAlignedBB(
            var3.x - 0.14 - var6,
            var3.y + this.target.height * 0.58 - 0.14 - var8,
            var3.z - 0.14 - var10,
            var3.x + 0.14 - var6,
            var3.y + this.target.height * 0.58 + 0.14 - var8,
            var3.z + 0.14 - var10
         );
         GlStateManager.pushMatrix();
         GlStateManager.disableTexture2D();
         GL11.glDisable(3553);
         GlStateManager.disableLighting();
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GL11.glLineWidth(2.0F);

         try {
            float var14 = 1.0F;
            float var15 = 0.85F;
            float var16 = 0.25F;
            brackets(var12, var14, var15, var16);
            cross(var13, var14, var15, var16);
         } finally {
            GL11.glLineWidth(1.0F);
            GlStateManager.depthMask(true);
            GlStateManager.enableDepth();
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
         }
      }
   }

   private static void brackets(AxisAlignedBB var0, float var1, float var2, float var3) {
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      double[] var6 = new double[]{var0.minX, var0.maxX};
      double[] var7 = new double[]{var0.minY, var0.maxY};
      double[] var8 = new double[]{var0.minZ, var0.maxZ};
      double var9 = 0.2;
      var5.begin(1, DefaultVertexFormats.POSITION_COLOR);

      for (int var11 = 0; var11 < 2; var11++) {
         for (int var12 = 0; var12 < 2; var12++) {
            for (int var13 = 0; var13 < 2; var13++) {
               double var14 = var6[var11];
               double var16 = var7[var12];
               double var18 = var8[var13];
               double var20 = var11 == 0 ? var9 : -var9;
               double var22 = var12 == 0 ? var9 : -var9;
               double var24 = var13 == 0 ? var9 : -var9;
               var5.pos(var14, var16, var18).color(var1, var2, var3, 1.0F).endVertex();
               var5.pos(var14 + var20, var16, var18).color(var1, var2, var3, 1.0F).endVertex();
               var5.pos(var14, var16, var18).color(var1, var2, var3, 1.0F).endVertex();
               var5.pos(var14, var16 + var22, var18).color(var1, var2, var3, 1.0F).endVertex();
               var5.pos(var14, var16, var18).color(var1, var2, var3, 1.0F).endVertex();
               var5.pos(var14, var16, var18 + var24).color(var1, var2, var3, 1.0F).endVertex();
            }
         }
      }

      var4.draw();
   }

   private static void cross(AxisAlignedBB var0, float var1, float var2, float var3) {
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      double var6 = (var0.minX + var0.maxX) / 2.0;
      double var8 = (var0.minY + var0.maxY) / 2.0;
      double var10 = (var0.minZ + var0.maxZ) / 2.0;
      double var12 = (var0.maxX - var0.minX) / 2.0;
      var5.begin(1, DefaultVertexFormats.POSITION_COLOR);
      var5.pos(var6 - var12, var8, var10).color(var1, var2, var3, 1.0F).endVertex();
      var5.pos(var6 + var12, var8, var10).color(var1, var2, var3, 1.0F).endVertex();
      var5.pos(var6, var8 - var12, var10).color(var1, var2, var3, 1.0F).endVertex();
      var5.pos(var6, var8 + var12, var10).color(var1, var2, var3, 1.0F).endVertex();
      var5.pos(var6, var8, var10 - var12).color(var1, var2, var3, 1.0F).endVertex();
      var5.pos(var6, var8, var10 + var12).color(var1, var2, var3, 1.0F).endVertex();
      var4.draw();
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
      Recovered_1.Shot shot;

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
      String waited = S.d("6jI=", -2005878219);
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
      final Recovered_2.Prediction prediction;
      final boolean hit;
      final boolean sure;

      Solution(float var1, float var2, int var3, Recovered_2.Prediction var4, boolean var5, boolean var6) {
         this.yaw = var1;
         this.pitch = var2;
         this.ticks = var3;
         this.prediction = var4;
         this.hit = var5;
         this.sure = var6;
      }
   }
}
