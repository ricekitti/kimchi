package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.RotationManager;
import com.snowy.util.BufferPackets;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import com.snowy.util.Knockback;
import com.snowy.util.KnockbackArrow;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;

public final class Recovered_35 {
   public static final String CAT = S.d("tB+ZI40p2fcmVRQaesUe60VX5Ec=", -1909939475);
   private static final String NAME = S.d("Fmo/0mhyiD1y5Dzo7aLevNW6x5yXug==", -2077483414);
   private static Recovered_35 instance;
   private final Property enabled;
   private final Property voidDistance;
   private final Property risingBuffer;
   private final Property risingSpeed;
   private final Property landingCounter;
   private final Property maxTicks;
   private final Property releaseOnInteract;
   private final Property showProgress;
   private final Property showDirection;
   private final Property debug;
   private final Map<String, Integer> heldCounts = new ConcurrentHashMap<>();
   private volatile boolean ignoreNextKnockback;
   private volatile InboundPackets.Hold hold;
   private int bufferedTicks;
   private volatile double knockbackX;
   private volatile double knockbackZ;
   private volatile boolean startedRising;
   private volatile boolean risingJump;
   private boolean waitingToLand;
   private static final int COUNTER_MAX_TICKS = 20;
   private int counterTicks = -1;
   private boolean counterExternal;
   private float counterYaw;
   private double counterDirX;
   private double counterDirZ;
   private double counterFromX;
   private double counterFromZ;
   private double counterStartSpeed;
   private boolean counterJumped;
   private boolean counterSprinted;
   private double counterAfterFirst;
   private boolean counterForward;
   private boolean counterJump;
   private volatile int startTransactionReplies;
   private volatile int startKeepAliveReplies;
   private long lastIntercepted = -1L;
   private int silentTicks;
   private boolean hookWarned;
   private int lastPlaceTick = -100;
   private int clientTicks;

   public Recovered_35(Configuration var1) {
      Claims.register(this, 70, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && Recovered_35.this.counterTicks >= 0;
         }
      });
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("jXGxBCOEfd3LvTVP/6YY7QzUumY=", 1850096378));
      this.enabled = var1.get(
         S.d("mRZL+cQvHpHp87H6XYBsFUD5314=", -1177003505),
         S.d("2iVssYz2D+EovVpZpew=", -551616699),
         false,
         S.d("Sh/3ZYEWpHngGyEbmmG/FwlIRIloNUEgGlqgNcNLKAFZuNaEF2R0V8UWfnqjSEKYZpAX91VavdUBL/F3O/K64SNS5RKhbHlMdcNX5i339gzc1vHPjWc=", 1381004535)
      );

      for (String var6 : new String[]{
         S.d("EtAcYdHktwdAQN9hEaTM8b7JGYezSSsr", 266965101),
         S.d("XHuykI/O865gy+tVIk4P15mqpl4GwA==", -1937373733),
         S.d("178Jr7RJ9mYyVsaoIZkZcVDMDaNC25mzFCWQcA==", 1921947777),
         S.d("TbYrFKcMEzgBR63+vc5kHq6EXA/v/es4m4cMlIjSZ3on2aDZSiIDqVi7q4NhMQ==", 397704283),
         S.d("/PymkOFkQ6P4r6VAQ8/tgGms9RRloQ==", 610278537)
      }) {
         var2.remove(var6);
      }

      this.voidDistance = var1.get(
         S.d("RFWw7Ii+/yPqgWHzdgihgjYXsO8=", -287905550),
         S.d("YoVj9w4ZzcZEaENM7DpSNRpKmjUUZkG4Evs=", -181160881),
         6,
         S.d(
            "DTfi25x1U5ej/JJJs1Vr8+BEp58VOigfjQJW6TyX0K7llKBcz72ch3brMaql251pIqN0Y/NKw4jARiC+pkDYL6h2/oczmPOK8uAnHTB0wds/zSTb0Cq2BxnFycr6TEg6GGXSeEqJvkSVflPxWcfsy63WmGvlQof/ufT1lWijV/Q1pq+S66icqtwLWUh+xgyUEImAf0Wja6Z05A==",
            -950846196
         ),
         1,
         12
      );
      boolean var10 = var2.containsKey(S.d("WuBDrVvRvfE8iWeCd8bKExT/viJFfW5ZknY=", -1877137442))
         ? var2.get(S.d("3GdRSDzB64IDoqfFUJfamvl58eqA0pkCVnE=", -1667978594)).getBoolean(true)
         : true;
      double var11 = var2.containsKey(S.d("QF1KQn5mwaWiOO01MqsaC+xkah1SwMMc", -1110693491))
         ? var2.get(S.d("dGIbiX0xVmL/3Y1ZjXbUmA1aM4mYDjxw", 1381279319)).getDouble(0.5)
         : 0.5;
      var2.remove(S.d("NhI2gAM3HcydeX+kPkY0zndRymY1BY4O75g=", -1077021549));
      var2.remove(S.d("8vwJVKGZjiubltr97rLELaIX837IMpGP", -1489049627));
      this.risingBuffer = var1.get(
         S.d("r1KVVVB/a3Y4RvDLlVyXCZrY5n4=", -1592448142),
         S.d("Q2GvGsV+/TZIi5AQbd9Ewe5taBXgHQ==", 1110701537),
         var10,
         S.d(
            "znlZJsxl8tka18onacWn8HWdN2xw6W1TajlGgTJpIlIYxqMEWrjJFa+TOoryB3hQnyjIqBjBt2cJ+F3he6xV3HJmDA80ARXVjJZ39hA3pjv1/wz79OhxqAk6yVdJOIryX9bnLSJ/",
            -1833945410
         )
      );
      this.risingSpeed = var1.get(
         S.d("qUPhcgXzILRnjFCeWrwLf2/NTrU=", -1301813418),
         S.d("tr5e56yrc6K8VeNZmMmvuxLNlyM=", -1619661817),
         var11,
         S.d(
            "7FeB4SgtJ1HABQBtF3mI1/SsnAvuDT7aIRnu0fc+sXl/X2Tb8NjylqHHjSpf0gx0mLFBB8FrAjnsR89cbr/NQV7kesT0ncz5Fa6G8mZU/dIoFhAhwt6eWPELBeyQAvat/UmT6JP2B0saxwQ+",
            1397431054
         ),
         0.1,
         2.0
      );
      var2.remove(S.d("ZxrgI2RJunJyDMG11o9K4tnVQgEe8IdVBLTJ4ydVPc7OfLNg", -1150861835));
      this.landingCounter = var1.get(
         S.d("EBA4EsjiHe4iYKnsxiWBRblfP+U=", 1581401348),
         S.d("yJ4wjg1sWfEfdD6uw+4RiIocf0hLkCryMhS9wswBZLq6ZTzy", -1752337962),
         true,
         S.d("5TdcYUCPMFvZUdg88R4/hltQPJImKBmqE94m+zEuqXgfLphW9Ec52Rg4LYYc+3Q6Kbzbo/RW8j+qbk6AFMkG0xYokr9s3CNQHjWa+jSDc6SNlbAkHFYS79HPO8DtvJCSBhY=", 52849830)
      );
      var2.remove(S.d("VOeNj/t33d67iIq+ce0WXAY2", 973186085));
      this.maxTicks = var1.get(
         S.d("/ki0H58p/xMC0rGEtFUWdH8O4do=", 1519311571),
         S.d("fjMvRrddh9EX6B0BYuS7BchQ7o2YzP1RVubA7Geuz70=", 719033568),
         300,
         S.d("KSphAwJYjdSAiPqNj9b/Micz3xnrLmY+kifWSec4GYWlJi6EvN0zI8k5leH6XYfjz8I3GbXMSlxvq0JBShg=", -2002021194),
         1,
         300
      );
      this.releaseOnInteract = var1.get(
         S.d("ms+3P16iNhvK8RYB7Th3gGqR+zQ=", 715822497),
         S.d("KJEJkoFm9XWI9PAHKMVPlRtDHXi4FJUOphBoTfSIB/41IJa7tb0=", 2034919666),
         false,
         S.d("mBXrfUk0Dmk8m0Dq/VkS2f7SyKYsJXpkExkmHUfy4CJQIkLD5jaKUadvLlOkXugg5rnhTrkjrwTQ2itGby7iqYIZh45JrX6ebz3eGIeD", -2000136493)
      );
      this.showProgress = var1.get(
         S.d("GQJhOD+FldYDdNo0so8Sc/MhIVo=", 1198053044),
         S.d("zQFs4haAVA+OQJ0eJI9mVI/aIZtd/cKwe/E=", -123795842),
         true,
         S.d("5mU9e29RXDyC7Q66+wTQnZDmvUyaxX84wuXX6r5jW6cfRxiaDeApNjjBNIlU2XVJDXGtis/xfIhEPmSPk8murn5lgnRJAg==", -1334918489)
      );
      this.showDirection = var1.get(
         S.d("DjiVXtYU1o4W2J6SjQ7O0rRbJDw=", -120845700),
         S.d("vVvXynNvl77D5pxz3y18olAnyTH7EvKj8VH2OIIRygMufDibKEZAr/l66bXysySM", -1391455258),
         true,
         S.d("ab7vfeaBkfIvtFEuzL+4jC6m5ogj6di/CGZ9cD8RO3IHMEjW489mEr313URfJvuqqcjC7G2otXIyt7eTYCCfd/AVPQIxbc2Kn3zz3Pwe7CdjTQ==", -172988131)
      );
      var1.getCategory(S.d("dudJ/Ak87970hUpdTeA4spxo0ZY=", -1257012399)).remove(S.d("yZPsTh6rrjl7LA==", -1582432646));
      this.debug = Property.alwaysOff(S.d("+2jO7/zBFYhP+g==", -898420221));

      for (String var9 : new String[]{
         S.d("bqTYtr9tj0aJT/5jX6W74jTyx7QSpM2O0T8=", 421771784),
         S.d("mxqUtoBpS+a7ADDY8TYbWSZSmb0IbVXBKg8=", 1685491627),
         S.d("FPCkEpgXjtKvazGUakuUAUnd9QNgmr36jGc=", 150380340),
         S.d("RHD4td6R0aFmwDYfYEtJriUaT1lwuJUziMYbVpSUrLs=", 109955097),
         S.d("zEeorHjGsY2jDzzyXH228ZIr23k=", 106231042),
         S.d("XID6XZGGudSVuH5uFDDYcuwNrpn9zqJZDN0=", -1187715251)
      }) {
         var2.remove(var9);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_35.this.onPacket(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void notePlacedBlock() {
      Recovered_35 var0 = instance;
      if (var0 != null) {
         var0.lastPlaceTick = var0.clientTicks;
      }
   }

   public Property voidDistanceProp() {
      return this.voidDistance;
   }

   public Property risingBufferProp() {
      return this.risingBuffer;
   }

   public Property risingSpeedProp() {
      return this.risingSpeed;
   }

   public Property landingCounterProp() {
      return this.landingCounter;
   }

   public Property maxTicksProp() {
      return this.maxTicks;
   }

   public Property releaseOnInteractProp() {
      return this.releaseOnInteract;
   }

   public Property showProgressProp() {
      return this.showProgress;
   }

   public Property showDirectionProp() {
      return this.showDirection;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static boolean isHoldingKnockback() {
      Recovered_35 var0 = instance;
      return var0 != null && var0.buffering();
   }

   private boolean buffering() {
      InboundPackets.Hold var1 = this.hold;
      return var1 != null && var1.isActive();
   }

   private void onPacket(C_03562565<?> var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && var2.f_26407825 != null) {
         if (this.buffering()) {
            this.captureKnockback(var1);
            if (this.debug.getBoolean() && !isPassthrough(var1) && !isTracked(var1)) {
               this.count(var1);
               if (var1 instanceof C_24866764) {
                  C_24866764 var10 = (C_24866764)var1;
                  say(
                     String.format(
                        S.d(
                           "h+VG82M1wFPDig3ryiPxNM6hACvs+MnzAhUVUqHJObHurYaWh3FObhlP72b5lKEqAMXMG7agoDb6X1CmZtOb4rADgs2JAweVO/DFVkkI7mGEfgFh8qYXT8+RwiWKpGK0TFMzmq90cubAaKlC+iA13a0FSVI15P4ufsn8PYH921DF7Tn5wF8uVLjwFSvoc2h7W/scpVuU21yI/Hznmy0+yDSEQdpZ8pD7IzG7aFQMWj8UuovgoPCBwXVKkakpLu5SAC3OFRhdN6pvNDVtl8izIY8jJsPQ56X5BPV+LX3pZiaFXdgKjUw=",
                           638403596
                        ),
                        this.bufferedTicks,
                        var10.m_08637855(),
                        var10.m_74552989(),
                        var10.m_29318203(),
                        u.transactionReplies() - this.startTransactionReplies,
                        u.keepAliveReplies() - this.startKeepAliveReplies
                     )
                  );
               }
            }
         } else if (this.enabled.getBoolean() && !Recovered_2g.handlesKnockback() && !Recovered_1r.isOn()) {
            if (var1 instanceof C_24866764) {
               this.ignoreNextKnockback = true;
            } else {
               boolean var3 = isSelfKnockback(var1);
               double var4 = var2.f_28396371.f_35148123;
               boolean var6 = var3 && this.risingHit(var2);
               if (var6) {
                  if (this.ignoreNextKnockback) {
                     this.ignoreNextKnockback = false;
                  } else {
                     this.bufferedTicks = 0;
                     this.knockbackX = 0.0;
                     this.knockbackZ = 0.0;
                     this.captureKnockback(var1);
                     boolean var7 = var2.f_28396371.m_27258118(C_26934808.f_92758341);
                     if ((!var6 || var7) && !this.voidAlongKnockback(var2)) {
                        if (this.debug.getBoolean()) {
                           say(
                              S.d("q1jxjJfisvlMMw==", 1283601842)
                                 + (var6 ? S.d("6Nw/wf55TjlU7XRGdVILARNs1+YJVub4L4yxKSfDUV6fL3ICUP7ZBiIb", -1854650536) : "")
                                 + S.d("Bb33Zkn3sqtR6hNxCvqoZgMrI69zpK+nWO35DBGXckeQBZ8lh7GNWIKv", -2004841864)
                                 + this.voidDistance.getInt(6)
                                 + S.d("MlPOyLTNowLVrF2JqTiltBP9tuC07ap7usqxRtHAIBQlcR+/uo1h8zCv/Mg3/8GgHIe6MrV454ZQjv7k4phYHoD2BOU+qSvlL4uNDdVm", 659102676)
                           );
                        }
                     } else {
                        this.startedRising = var6;
                        this.heldCounts.clear();
                        this.startTransactionReplies = u.transactionReplies();
                        this.startKeepAliveReplies = u.keepAliveReplies();
                        InboundPackets.takeHandledWhileHeld();
                        if (this.debug.getBoolean()) {
                           this.count(var1);
                           String var8 = "";
                           if (var3) {
                              C_27971442 var9 = (C_27971442)var1;
                              var8 = String.format(
                                 S.d(
                                    "v1G1n+YjHaRCn4dcBHkdUsm63+7YhAdRaAWPSUqa8BSARQcfvA7tuzjhepi7fgq+f3vlNjelGhH/j9QRTrhSrfZC4qF2LrijqYLMEamC/cym89uVwG76F+jlEZc=",
                                    -1154578382
                                 ),
                                 Math.hypot(var9.m_07745354(), var9.m_21923455()) / 8000.0,
                                 var9.m_20197962() / 8000.0
                              );
                           }

                           say(
                              var6
                                 ? String.format(
                                       S.d(
                                          "bH89OEQ3IW9ebcGaDjwcd0W05WO6jmKSiCzGbLLKkNWYOhf8MFEImHO5EujPnI6g0CmFuCz+Kp3KLM6UFM81gSgAM+n65droNyZmVZU5CiFap/BmMt4x5MQojtPJQk1IFmuvfCmyLsU5CDTy2+jzpKt+ganLWhTslFNek/Gw4WHGWbfktRKqOqY01PiUhSrqkHJn0DAt",
                                          2016646013
                                       ),
                                       var4 >= 0.0 ? S.d("r0rSMw==", -1398245358) : S.d("56vdgFjJCKY=", 1606413440),
                                       Math.abs(var4)
                                    )
                                    + var8
                                 : S.d("Zfb8SXZM7rQagAti2N4N/Bgoue9GRo8gg2qYCzqntEEnoQ==", 2019545731) + shortName(var1) + var8
                           );
                        }

                        this.hold = InboundPackets.hold(S.d("RvEgyN8EOH6ZBggVv581vVee+VYKGg==", 1922046421), new InboundPackets.Rule() {
                           @Override
                           public boolean matches(C_03562565<?> var1) {
                              return !Recovered_35.isPassthrough(var1) && !Recovered_35.isTracked(var1);
                           }
                        });
                     }
                  }
               }
            }
         }
      }
   }

   private boolean risingHit(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      return this.risingBuffer.getBoolean() && var2 != null && !var2.f_47825615 && (this.risingJump || var2.f_35148123 > this.risingSpeed.getDouble(0.5));
   }

   private void updateRisingJump(C_57778754 var1) {
      if (var1 != null && !var1.f_47825615 && this.risingBuffer.getBoolean()) {
         if (var1.f_35148123 > this.risingSpeed.getDouble(0.5)) {
            this.risingJump = true;
         }
      } else {
         this.risingJump = false;
      }
   }

   private void captureKnockback(C_03562565<?> var1) {
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      if (var2 != null) {
         if (var1 instanceof C_27971442 && ((C_27971442)var1).m_74342766() == var2.m_27036738()) {
            this.knockbackX = ((C_27971442)var1).m_07745354() / 8000.0;
            this.knockbackZ = ((C_27971442)var1).m_21923455() / 8000.0;
         } else if (var1 instanceof C_04411667) {
            this.knockbackX = var2.f_24826402 + ((C_04411667)var1).m_40370179();
            this.knockbackZ = var2.f_21201587 + ((C_04411667)var1).m_62577504();
         }
      }
   }

   private static boolean isSelfKnockback(C_03562565<?> var0) {
      if (!(var0 instanceof C_27971442)) {
         return false;
      }

      C_27971442 var1 = (C_27971442)var0;
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      return var2 != null
         && var1.m_74342766() == var2.m_27036738()
         && (var1.m_07745354() != 0 || var1.m_20197962() != 0 || var1.m_21923455() != 0)
         && !Knockback.isEnvironmental(var1);
   }

   public static boolean isPassthrough(C_03562565<?> var0) {
      return BufferPackets.isConnection(var0);
   }

   public static boolean isTracked(C_03562565<?> var0) {
      return BufferPackets.isAnyTracked(var0);
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START) {
         this.ignoreNextKnockback = false;
         if (this.buffering()) {
            if (var2.f_28396371 != null && var2.f_26407825 != null && !var2.f_28396371.f_42219270) {
               this.bufferedTicks++;
               if (this.bufferedTicks >= this.maxTicks.getInt(300)) {
                  this.release(S.d("eI1kfDd/iOmZc/8VX6XxBF5A", -736884753));
                  if (this.landingCounter.getBoolean() && var2.f_28396371.f_47825615) {
                     this.startCounter(var2);
                  }
               }
            } else {
               this.release(S.d("n+tivhCXFeILGr2G/eUySwbwtUlUIJICCQLDUNylxfb4Bz1BjnCCK74SddPRRNNm", 1779735069));
            }
         }
      } else {
         boolean var3 = this.enabled.getBoolean() && var2.f_28396371 != null && var2.f_26407825 != null;
         this.notePlacing(var2);
         if (var3) {
            u.ensurePlaced();
            this.checkHook(var2);
         }

         this.updateRisingJump(var3 ? var2.f_28396371 : null);
         if (this.buffering()) {
            if (!var3) {
               this.release(S.d("PBHgPpt6MwylfspHOL/tnFnySZ+ZrlYa", 284220147));
            } else if (var2.f_28396371.m_26067036() || var2.f_28396371.m_16897760()) {
               this.release(S.d("Ejhddc+ZW++mB2p5F2yr6xmvjxpnQtct1Ads2Szj7y4=", -1236444464));
            } else if (this.startedRising) {
               if (var2.f_28396371.f_47825615) {
                  if (this.voidAlongKnockback(var2)) {
                     this.startedRising = false;
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("lyOIqX2LMuyd6YHxcn7k3NspZ1zvZQ==", -1507646127),
                           S.d(
                              "fxbqgBYnexcdUYvq399v/s+ZEAuy7Xlt7yXAPvgrnELfNVWsv2Oe3HXu1wr05ZxUa0sHs89B6YVu2/LNj5Crahj/zQ1hTvtLhjV0kiVyH3jsQn4ysRwIoXgwoVp8JSRqLWS8N83Xs4E=",
                              -1171085055
                           )
                        );
                     }
                  } else {
                     this.release(S.d("xz1ZQIAF6H5QzKWL", 478888796));
                     if (this.landingCounter.getBoolean()) {
                        this.startCounter(var2);
                     }
                  }
               }
            } else if (!this.voidAlongKnockback(var2)) {
               if (this.landingCounter.getBoolean() && !var2.f_28396371.f_47825615) {
                  if (!this.waitingToLand && this.debug.getBoolean()) {
                     Conditions.message(
                        S.d("HdO/fTiW1ETSfEhAELeTgEhmQYhEIA==", 1936950843),
                        S.d("gjcxOVb90oH9Kibvy/wJIp24gFAPGlbWS3AEGzosMMud1ZRlGFYZJ4O8vRBA0/QSoUGGkFfWqWwrEgrSXo4giq5uVCGBWOirMZ8bbgX/67GW3k//", -696701518)
                     );
                  }

                  this.waitingToLand = true;
               } else {
                  this.release(
                     S.d("lHPXkCPKlmD3t/7lIpUbiNxdklia9et+RKKYpgJg", 1828925252)
                        + this.voidDistance.getInt(6)
                        + S.d("q+yG7485TgvcQl1BgQDJEzLGQyuWBeqxCqKJ2c9nuwRnzqy1mj8OM4zZ/bUbQg==", 1838190468)
                  );
                  if (this.landingCounter.getBoolean()) {
                     this.startCounter(var2);
                  }
               }
            } else {
               this.waitingToLand = false;
            }
         }

         if (this.hold != null && !this.hold.isActive()) {
            this.hold = null;
         }
      }
   }

   public static void counterAfterRelease() {
      Recovered_35 var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var1.f_28396371 != null) {
         var0.startCounter(var1);
         if (var0.counterTicks >= 0) {
            var0.counterExternal = true;
         }
      }
   }

   private void startCounter(Minecraft var1) {
      this.counterExternal = false;
      C_57778754 var2 = var1.f_28396371;
      if (this.placing(var1)) {
         if (this.debug.getBoolean()) {
            Conditions.message(
               S.d("nVKm4LFY3c2opUtZLUxD+1lW1YGabA==", 846531538),
               S.d("xR1pyNXJ2r/5LpT2tsVE+FoFxY11sOwRujJcddtG4+qpoJ1DHI9CvxkpxLNRaAgIycjPVYBbNyZr8kCrbaE+XI/J2OCYERZP", -1689225280)
            );
         }
      } else {
         double var3 = var2.f_24826402;
         double var5 = var2.f_21201587;
         double var7 = Math.hypot(var3, var5);
         if (!(var7 < 0.05)) {
            this.counterDirX = var3 / var7;
            this.counterDirZ = var5 / var7;
            this.counterYaw = (float)Math.toDegrees(Math.atan2(this.counterDirX, -this.counterDirZ));
            this.counterFromX = var2.f_78826675;
            this.counterFromZ = var2.f_97691941;
            this.counterStartSpeed = var7;
            this.counterJumped = false;
            this.counterSprinted = false;
            this.counterAfterFirst = 0.0;
            this.counterTicks = 0;
            if (this.debug.getBoolean()) {
               Conditions.message(
                  S.d("3LuyMFGN670vMjzmFPiDaPNBePV6qA==", -1527060114),
                  String.format(
                     S.d(
                        "SgGyrcP3ZHMfJgULU7RxssLg+XUPxvoaVorCKLNFyT+oK46WIVE+/gubO4FxTkGx+3mo1qvQBqDNrAgZuOWBSuT55OezN6kKBJ2Y4/xS4cBeMPY7buW8HcT3NEauKVC9JloEJ/vIh3U00fe3gqrr2E8eb57wb2pHFmV8ag==",
                        1310895559
                     ),
                     var7,
                     C_45510667.m_83449261(this.counterYaw - var2.f_80130373)
                  )
               );
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         if (this.counterTicks >= 0) {
            C_57778754 var3 = var2.f_28396371;
            double var4 = var3.f_24826402 * this.counterDirX + var3.f_21201587 * this.counterDirZ;
            boolean var6 = Math.hypot(var3.f_78826675 - var3.f_59999765, var3.f_97691941 - var3.f_88346412) > 3.0;
            String var7 = !this.enabled.getBoolean() && !this.counterExternal
               ? S.d("OLL5jbUuJOp8udeBeB/8yvg37UywvjUh", -1429987047)
               : (
                  !var3.f_42219270 && !(var3.m_09697920() <= 0.0F) && !var6
                     ? (
                        Claims.blocked(this, Claims.Resource.LOOK)
                           ? S.d("zvcQIjdWZ3+8aNSbvJYfPpZALy1JU6N/qRSj/K9sBp5ki1j22zeC0AXISrHpGOL9IqzrUjax", -1540856207)
                           : (
                              this.placing(var2)
                                 ? S.d("cZm36oDQ6B/Phs0ZwRNyPdZ74kcK36pS7Yvdu2/wEKOew/a1JU5Y0CCUZnw=", 1889134067)
                                 : (
                                    var4 <= 0.0
                                       ? S.d("N/aKWu6fL0LUYoI8COCIcF9+VMJjQruJodVorZ92", 198856811)
                                       : (
                                          this.counterTicks > 0 && var3.f_47825615
                                             ? S.d("0EoGuj7IRJadjdc2", 37957015)
                                             : (this.counterTicks >= 20 ? S.d("6YWq/jbB/+KNc3gqrQunYgZH0hjKbbtj42w=", -1016824103) : null)
                                       )
                                 )
                           )
                     )
                     : S.d("Q0sYPsg53eWsaywxAFPnWmD8U+POzPK9XfsUVivqrPXO5AdCoeg3v2WKFzACOs9UfVoiUADY/SJZO+TA2IZmwuFl", -1731148120)
               );
            if (var7 != null) {
               if (this.debug.getBoolean()) {
                  double var8 = (var3.f_78826675 - this.counterFromX) * this.counterDirX + (var3.f_97691941 - this.counterFromZ) * this.counterDirZ;
                  Conditions.message(
                     S.d("rqaY2sV6hZNjiBgSC1az8MJg7dKsWw==", -1238347150),
                     String.format(
                        S.d(
                           "5YuTJMbdHt7pKmOB60DRD7RpMMl1COQTl/2/L39WypFjUtjlmlkAs6GOSg0OkuzhfmiV65PWnvlbeQ9MUxiVASdB0j+GKcF1MwZh8ZzZBzMrF3KVghSZcUiz9zeRuedMKrDxFLHmSaPg2aKgMZKJXV6/yZoO9fKy6wh8n0x7xEq51JpglWBiVIJdHP7YkpVJCXG8VsqNOk+LDYNrpeE68mVpIrECHdIz0prOlFNJ+0ZUC4/NFlsXHHkoMHhN6/VnsonojI0Rd3PzI+CCbSpRiUYqxGydzaVKh16So7QLEmGbsnapdBA/AdDOrXVMibcb",
                           -2008980141
                        ),
                        this.counterTicks,
                        var7,
                        var8,
                        this.counterJumped ? S.d("3SUGpQyqMh2DJMUz", -2036193411) : S.d("F4GNPbI+oVoxLVSn0q8JyHUr1Dz9qw==", -2118743231),
                        this.counterSprinted
                           ? S.d("8aG9y7H6CFVFMGNzG+0/JL4e", -1870051410)
                           : S.d("aXdfUbMOBvgqMgseXaOtG4s7KH85RRUyDnwTULYW7HF26A==", -1957803494),
                        this.counterAfterFirst,
                        Math.max(0.0, (this.counterStartSpeed - 0.2 - 0.1274) * 0.546)
                     )
                  );
               }

               this.counterTicks = -1;
            } else {
               RotationManager.get().aim(this, 70, this.counterYaw, var3.f_03549461, true);
               this.counterForward = true;
               this.counterJump = this.counterTicks == 0;
               this.counterTicks++;
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTickEnd(TickEvent.PlayerTickEvent var1) {
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      if (var1.phase == TickEvent.Phase.END && var1.player == var2) {
         if (this.counterJump) {
            this.counterJumped = !var2.f_47825615;
            this.counterSprinted = var2.m_27780286();
            this.counterAfterFirst = var2.f_24826402 * this.counterDirX + var2.f_21201587 * this.counterDirZ;
         }

         this.counterForward = false;
         this.counterJump = false;
      }
   }

   private boolean placing(Minecraft var1) {
      return this.clientTicks - this.lastPlaceTick <= 10;
   }

   private void notePlacing(Minecraft var1) {
      this.clientTicks++;
      if (var1.f_28396371 != null && var1.f_58088711.f_49149367.m_70603120()) {
         C_88708284 var2 = var1.f_28396371.m_68650840();
         if (var2 != null && var2.m_23235460() instanceof C_71827890) {
            this.lastPlaceTick = this.clientTicks;
         }
      }
   }

   private static boolean canSprint(C_57778754 var0) {
      return (var0.m_78327552().m_29515665() > 6 || var0.f_77844715.f_77637162)
         && !var0.m_14571956()
         && !var0.m_40164672()
         && !var0.m_27258118(C_26934808.f_80991810);
   }

   private void sprintForCounter() {
      C_57778754 var1 = Minecraft.m_20213497().f_28396371;
      if (var1 != null && !var1.m_27780286() && canSprint(var1)) {
         var1.m_48388745(true);
      }
   }

   public static void adjustInput(C_54206210 var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.f_81168741 = 1.0F;
         var0.f_54482307 = 0.0F;
         var0.f_28813338 = false;
         if (var1.counterJump) {
            var0.f_92317429 = true;
         }
      }
   }

   public static void adjustMovement(C_57778754 var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.f_21699669 = 1.0F;
         var0.f_33223369 = 0.0F;
         if (var1.counterJump) {
            var0.m_31683081(true);
         }
      }
   }

   private void checkHook(Minecraft var1) {
      if (!var1.m_10057689()) {
         long var2 = InboundPackets.interceptedCount();
         this.silentTicks = var2 == this.lastIntercepted ? this.silentTicks + 1 : 0;
         this.lastIntercepted = var2;
         if (this.silentTicks == 100 && !this.hookWarned) {
            this.hookWarned = true;
            Conditions.message(
               S.d("vI+7BLuuB5im3phFZfsXiK94ysXhug==", -1330845933),
               S.d(
                  "9lcvWlTLPkkrQQPncxDcx2qmN1XLarqfZ0Ykk1SEdE2I3mKla8XZrFatvWhjzYQIQOsuWniihgRmaTsThU+6F414EB29jRtJANsAO6+XV+ut+zEA+RK8w+NzLAjlsNuigvOLng4gzg4eiua97Nig4c130Qe82dh0pp4miad7OOhvfcIP1tjiQZa0FWsi0AAE36KwTWDbVCNSwIhb7M9eIMM57rt9GQxmrOvsBM3pnd3ftrD5q5K1ks1KGGenqL4xvlibjpxbdASDGratYsAdsdySpZWs28LJP+v3iN2/EWOi8/8DDQ6znLdHgDty7sJ0HaWxNPDMCZ1+hO0ttXR9cS/2Kb5SUkDqFPxE5MQYYMQLMqUknk5a2xYkabVsWSCurfGlmQ==",
                  35720713
               )
            );
         }
      }
   }

   public static boolean isCountering() {
      Recovered_35 var0 = instance;
      return var0 != null && var0.counterTicks >= 0;
   }

   public static void onInteract() {
      Recovered_35 var0 = instance;
      if (var0 != null && var0.releaseOnInteract.getBoolean() && var0.buffering()) {
         var0.release(S.d("mX4Tu7ffu5oDhr88KKCOdA==", -63091280));
      }
   }

   public static void onAttackClick() {
      Recovered_35 var0 = instance;
      if (var0 != null && var0.counterTicks >= 0) {
         var0.counterTicks = -1;
         var0.counterForward = false;
         var0.counterJump = false;
         if (var0.debug.getBoolean()) {
            Conditions.message(
               S.d("x20L46uyz9bElEqj8P1W6EKMBpt4pw==", -2076988768),
               S.d("+kEkrThTSHuPjf9/tAJH+0jCfC4ur0N8XYP7VnCN+hMuTF9HgYmNIeSTbJlip3i7JMW54AMVAWLajA==", 261169951)
            );
         }
      }
   }

   private void release(String var1) {
      InboundPackets.Hold var2 = this.hold;
      this.hold = null;
      this.waitingToLand = false;
      int var3 = this.bufferedTicks;
      this.bufferedTicks = 0;
      if (var2 != null) {
         if (this.debug.getBoolean()) {
            StringBuilder var4 = new StringBuilder();
            int var5 = 0;

            for (Entry var7 : this.heldCounts.entrySet()) {
               var5 += var7.getValue();
               var4.append(var4.length() == 0 ? "" : S.d("nVKIWg==", 807584837)).append((String)var7.getKey()).append('x').append(var7.getValue());
            }

            Conditions.message(
               S.d("rf8EJifFNkD5KVGm/pNgB9A7W/VSAA==", 972656650),
               S.d("BLR5xbNTgALeh8Ogs5cumJFqrPwTKJLWRNxqy1bCTGNKJNZrUUI=", -719622033)
                  + var3
                  + S.d("ezKG9qioLWjy/w==", -1532042506)
                  + var1
                  + S.d("8s7RqN4MXLwYdiY6EIovSw==", 1736659448)
                  + var5
                  + (var5 > 0 ? S.d("mAWX0A==", -78911497) + var4 : "")
            );
            int var10 = u.transactionReplies() - this.startTransactionReplies;
            int var11 = u.keepAliveReplies() - this.startKeepAliveReplies;
            Integer var8 = this.heldCounts.get(S.d("j+riAhu9", -934056948));
            String var9 = InboundPackets.takeHandledWhileHeld();
            Conditions.message(
               S.d("tpvkE0Clckn8ZoFY2eR4ropMmoWB7A==", 1496190786),
               S.d("YuaxKqKINJ3/GeW1dhW2LO4NKIhs2ZiS2PPV2Xq1EVSI9p7fxJo=", 1371667841)
                  + var10
                  + S.d("0LGNIT5DiqkjXXaA1jYcrClCH+ZQhm8sJpcvMRUXpu7TE1gXZvQwrXbq5/zZroEbEvDENQ==", -1910315840)
                  + var11
                  + S.d("qTgamCfaMFbi6XmCr1gg/lhL6Lf8SCATtB7VFg==", -1853177968)
                  + (
                     var10 > 0 && var8 != null
                        ? S.d(
                           "XguV68Q3QcSPmA6WP64MFCAInwTdmwZOQcAiabKdcz4HeN+dbrC0paSmQsMwA7HnXAQjYtgL/RP3AUpcPByQCFtRklrsAUm12hBT6649BeYnqHSjsH/srY2V10vJABoXbIP2X6iwxWM=",
                           1263913733
                        )
                        : ""
                  )
                  + (var9.isEmpty() ? "" : S.d("9MThYy9QvPHn4C8cIP/T9baG9lBtEQUmfdYretJZ6m30HeiwcO6qr3CVadnkf+omfSZEX35yS3Y=", -705679788) + var9)
            );
         }

         var2.release();
      }
   }

   private void count(C_03562565<?> var1) {
      String var2 = shortName(var1);
      Integer var3 = this.heldCounts.get(var2);
      this.heldCounts.put(var2, var3 == null ? 1 : var3 + 1);
   }

   private static String shortName(C_03562565<?> var0) {
      String var1 = var0.getClass().getSimpleName();
      int var2 = var1.indexOf(S.d("W1bN45+69tqH4UNN", 815494752));
      return var2 > 0 ? var1.substring(0, var2) : var1;
   }

   private static void say(final String var0) {
      Minecraft.m_20213497().m_78135006(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("F/9TCyrWpX8OeVAjPdM1OuYGv0eN8g==", 1793148997), var0);
         }
      });
   }

   private boolean voidAlongKnockback(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (var2 != null && var1.f_26407825 != null) {
         try {
            double var3 = var2.f_78826675;
            double var5 = var2.f_97691941;
            int var7 = C_45510667.m_80489169(var2.m_41837471().f_80314167);
            double var8 = this.knockbackX;
            double var10 = this.knockbackZ;
            double var12 = Math.hypot(var8, var10);
            if (var12 < 1.0E-4) {
               return isVoidColumn(var1, C_45510667.m_80489169(var3), C_45510667.m_80489169(var5), var7);
            }

            var8 /= var12;
            var10 /= var12;
            double var14 = this.voidDistance.getInt(6);

            for (double var16 = 0.0; var16 <= var14; var16 += 0.5) {
               if (isVoidColumn(var1, C_45510667.m_80489169(var3 + var8 * var16), C_45510667.m_80489169(var5 + var10 * var16), var7)) {
                  return true;
               }
            }

            return false;
         } catch (RuntimeException var18) {
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean isVoidColumn(Minecraft var0, int var1, int var2, int var3) {
      for (int var4 = var3; var4 >= 0; var4--) {
         if (var0.f_26407825.m_77852500(new C_32594356(var1, var4, var2)).m_41958956().m_80029306() != C_89604096.f_74758574) {
            return false;
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.f_28396371 != null && var2.f_70816363 == null && !var2.f_58088711.f_63869242) {
         if (this.buffering()) {
            C_43718703 var3 = var1.resolution;
            double var4 = var3.m_39119333() / 2.0;
            double var6 = var3.m_16103615() / 2.0;
            if (this.showProgress.getBoolean()) {
               ProgressBar.draw(
                  var3,
                  S.d("o3cMm33KdnU2Xopxp2k=", 1256382072) + this.bufferedTicks + S.d("cyY=", -2079205155),
                  (float)this.bufferedTicks / this.maxTicks.getInt(300)
               );
            }

            if (this.showDirection.getBoolean()) {
               this.drawDirection(var2, var4, var6);
            }
         }
      }
   }

   private void drawDirection(Minecraft var1, double var2, double var4) {
      Theme.refresh();
      KnockbackArrow.draw(var1, var2, var4, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
   }
}
