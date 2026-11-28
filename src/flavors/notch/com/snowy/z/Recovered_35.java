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

public final class Recovered_35 {
   public static final String CAT = S.d("tcFxDt990KkNPeeVoYaKxzuOuY8=", -900459540);
   private static final String NAME = S.d("5jMx9f+Fu9HHRDhseNPFCLyHKWiyOA==", 125346670);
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
      ConfigCategory var2 = var1.getCategory(S.d("Qu16h7+bkd/vkCsjEMDhTv1jSGI=", -145779382));
      this.enabled = var1.get(
         S.d("VvuaLed0jp71Dibs53KGHuHX3yI=", 1163341749),
         S.d("tZoNYDMtMyDT79aqN5Y=", 1146814207),
         false,
         S.d("2TnX7DrjNX3pvecp8M0lAwI5e/cppjyR6nL4MB7nBSpTcAbbJ7rri56JptLgi4T+FgCOv8cYzeKV9xGERS29JPqLqAz2v5eTmBxfQQlMCDtz+CN2oks=", 1024906976)
      );

      for (String var6 : new String[]{
         S.d("0YWx2UlWfkNSfPJHFcSkzhS9MpPUgSjW", 1530276691),
         S.d("XR9QtcPJGwmNgwW4zKI1dzjgTkhQQQ==", -1202841187),
         S.d("WWoG7OVeQhlTU5CGmqyr9fYejx2+b3HleO5qqw==", -264594553),
         S.d("75C0Fn/s3FJ3Syjpvkg2/yiIcUMHs2McltrEbyPWXjmUP30aBms3GlX/7a1Fmw==", -1950690196),
         S.d("2qSOeOUaM6OAzUEFXMVJ4Nc6ZeL7BA==", -518208364)
      }) {
         var2.remove(var6);
      }

      this.voidDistance = var1.get(
         S.d("+JaxP6MulI0mgkLeBzIZNaoZV+4=", 1769780021),
         S.d("unxLTeuTGBikStOnuyZJzaJBgCQ1nrmhRD0=", 1829624197),
         6,
         S.d(
            "yvj7mOsfyoZ8M1NpmgV8LO0HuDZR0lTTbZrp/7oG3g29z6/4GSHdcOG4d2vsZLDu/EEKMa+zQvLdxz3TUevwum6cUuciYDVZmP80hO3GMmlBtl9ZBVL4Zn+RxM2hvQX+45NKvaX8SAqtYbG6F5oYTu/DMot3jRpritj3+n7fwji7iz4HP/yy24RBLHP9KmVTm7ZI6gRHPZbz/w==",
            1293351075
         ),
         1,
         12
      );
      boolean var10 = var2.containsKey(S.d("SeQgXFHckA/R6bMNKRHsL3otRNG0E6ZUzjs=", 945490938))
         ? var2.get(S.d("m2TwU8DMgT3zimURSwlhm9W/RmiJtLRku6g=", -1365192255)).getBoolean(true)
         : true;
      double var11 = var2.containsKey(S.d("SGpnWEF9fDOSF0lkQhYg/fONFnsAnDTB", 377521184))
         ? var2.get(S.d("lb1+XmNYLOcR7UY+bH3Cizolvzsc9F9/", 1466426348)).getDouble(0.5)
         : 0.5;
      var2.remove(S.d("hx2Qx/TVfitsgAIt55Nlf8gJqrCPLVuADBA=", -1220781729));
      var2.remove(S.d("UN3/rIQlrrSjGqPc95WHq50XA2Jyxee/", -443300272));
      this.risingBuffer = var1.get(
         S.d("VFK9BfRgbtH1fuSRhyHl4GU8ibM=", 235517833),
         S.d("bTxDd5hraA6b3ooF1vNbT4Y7HICjiw==", 1010691468),
         var10,
         S.d(
            "O6MXQsOfLphuLWnY4OVpb45ojcTMxv8rutrkSa8czAjMZlJaCP+xhnr9Yb5fFjKUR+kzfXt0IOiyYaduFPh/Rp0bPAh+TPi7apsw3Zt5LsstjA4taUsuDz/5o0/eONrkAShB4FJK",
            1584572500
         )
      );
      this.risingSpeed = var1.get(
         S.d("XHk10Tr/yh98SbP6Y4G2aJK04aQ=", -1432254671),
         S.d("uJCyD8kUdDqYQajhEHHIB78skio=", 2083962719),
         var11,
         S.d(
            "SgA1FVRfRKg1cTFaAIbqhldvDSNKSWYF2mYeAVa2iV2kOTSZrv8I0mWUbskYJIZPE0wuEeGSOfR/bEmkQl52cCPzhW6qNWEZmFCc6teIv03zH6S07jIT1zLoIk9+/ERAbI/l9F4E0FdSWYA/",
            358329400
         ),
         0.1,
         2.0
      );
      var2.remove(S.d("FlNOdikP3twCAZ4Od4ZP5tgnHAUozd3bMejM5G1oV4C/+5Iw", 1123792671));
      this.landingCounter = var1.get(
         S.d("T1HlA272BDctC6KT1+4+EPsWuQ8=", -660308827),
         S.d("Qg5tl1kUChJWmIAZFs5hRAsP5cAjZNcpUykM6czf4x48uIfd", 1683683157),
         true,
         S.d("wjRDFnAc/0zL4NvQ1fks/m66CNQIe54Fm2LwkNWxWgDn6yVJETigAoIe5Gu+CPhmXjr+2RXEf5hmoY6rOSLk3gXrn452sPosSBV14qHQ/hgkBFDRCDjnlWzGEhy0FDBLLb4=", -107219989)
      );
      var2.remove(S.d("LS9+iMhhOncAXWETJhz6f8Ta", -846556665));
      this.maxTicks = var1.get(
         S.d("VEXcc/FLacAy7e+JFTuWdGnazkA=", -1228610347),
         S.d("6N2jubKKi4H6T8lhLLdPvqYSIWPnK6Zgsy7ISu7qWUo=", -808807918),
         300,
         S.d("FkSnWR5bbMn/C/WP4fUeXIz5sAnLJHptp1VjKuHMbjNY7vWzFxnujfa/dJ5rclPtDdHJOcvlTyEKvjswhG8=", 1171873017),
         1,
         300
      );
      this.releaseOnInteract = var1.get(
         S.d("UhOp19i/EXdi3D5FCjL+j0yhADg=", -1494741298),
         S.d("c9KmfV7ql51iYtanDlSr6uBwqxGTxbYyarIekKwSckblngdcOK4=", -1573518586),
         false,
         S.d("w7c0YixrJ/koB8jFP9xAq1FZcDOcOD+zpltPTIDQvQowqrga+JWqeiCeNibXmujFjneN+Bzn1/90W1js9Q3mk2+FNRsvCHZQggGvLNty", -1480562088)
      );
      this.showProgress = var1.get(
         S.d("Zxms0eLewEdDbMmrgmotuiwhMeI=", -488724380),
         S.d("AiNG7KntIXQIkaWKhFssbrELNLTE8l61dBU=", -824116098),
         true,
         S.d("ZndW/+gG2UjDR+PT+2OuwolERlwq4YJjGhocJ/4FIAKGiRUKHLSDpIcGYuJc2G3rz5ddW+NWLL1E22uiQYd+7HUz1SrmBw==", -784691702)
      );
      this.showDirection = var1.get(
         S.d("qR6SyAWXNi8NccPktox4IroENCw=", 611140199),
         S.d("LVU03z7DjD0uziTi26Pl7Xkt/e7nlL2BeLtqFX28SjFcWQtby9B7fX87dRlR1RDv", 1778947438),
         true,
         S.d("YoVm8w8dlBA0yfF/lZaKJGG8opNx/ULl+3evmsXceBdIyl+aTMPS6fTHjkMtUcWLVJUlrp7CWiDCmxKxdUPaohV4nkXjVUUiwmlpj4TBRHwJ/A==", -679408792)
      );
      var1.getCategory(S.d("MBNV5DPI8MIuPjTLPViu47a7Mek=", -748875271)).remove(S.d("96y/B2v1FDDdAw==", 917575075));
      this.debug = Property.alwaysOff(S.d("2V5k5gx5KyLykQ==", 599194735));

      for (String var9 : new String[]{
         S.d("Q7wrI7UlWFLuby+eQ7ROdZLhMWZn4LUsR9g=", 1824895337),
         S.d("ioKQIbHt9AzqB7l1BMDhYwNREKx5O3MoNxg=", 2019572001),
         S.d("QgtsVfjaU4TttfC1DGap5jv3neg2sG1W+Rc=", -1763352460),
         S.d("c0FSVSxVXbzyf+V3CnE3MPkyTy7MgStkumq1jWgK6Pk=", 238306024),
         S.d("iAP/028HRWju+qphFi7YwGBfSmU=", -1847292305),
         S.d("PSTEuxPHcBGTOq5ms+2ArlTE3AN8e1HcmW4=", 1194733626)
      }) {
         var2.remove(var9);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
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

   private void onPacket(ff<?> var1) {
      ave var2 = ave.A();
      if (var2.h != null && var2.f != null) {
         if (this.buffering()) {
            this.captureKnockback(var1);
            if (this.debug.getBoolean() && !isPassthrough(var1) && !isTracked(var1)) {
               this.count(var1);
               if (var1 instanceof fi) {
                  fi var10 = (fi)var1;
                  say(
                     String.format(
                        S.d(
                           "0DlkuWGbyHT9fL8yAc49Iwexy+PrNOMxL/cGggikpiMW/fnjt4Cc1hNh62uKkfM9R8KRemg21p4mKwZN4JJcSyzCm9tXg6gHyV2S40wdwjppF1kjy6LT9oJ0ixjEuUaa4tj2k5Bp8nz39QTinVuv3uLw0oW5VIeUWDMarLLQHOT8Pw0RjDWag50MkNdsg9xKZaQiTCzt2+PeI37+wBu8koH7oiqg3cxiPHGojcX/qbCuakKLxh98tK7PzTT4QcbBMtjIbeP06gIZ2BiY820AGwhG+QNwGwWawPvTva6FWZzMvQHIIjU=",
                           673809005
                        ),
                        this.bufferedTicks,
                        var10.a(),
                        var10.b(),
                        var10.c(),
                        s.transactionReplies() - this.startTransactionReplies,
                        s.keepAliveReplies() - this.startKeepAliveReplies
                     )
                  );
               }
            }
         } else if (this.enabled.getBoolean() && !Recovered_2g.handlesKnockback() && !Recovered_1r.isOn()) {
            if (var1 instanceof fi) {
               this.ignoreNextKnockback = true;
            } else {
               boolean var3 = isSelfKnockback(var1);
               double var4 = var2.h.w;
               boolean var6 = var3 && this.risingHit(var2);
               if (var6) {
                  if (this.ignoreNextKnockback) {
                     this.ignoreNextKnockback = false;
                  } else {
                     this.bufferedTicks = 0;
                     this.knockbackX = 0.0;
                     this.knockbackZ = 0.0;
                     this.captureKnockback(var1);
                     boolean var7 = var2.h.a(pe.j);
                     if ((!var6 || var7) && !this.voidAlongKnockback(var2)) {
                        if (this.debug.getBoolean()) {
                           say(
                              S.d("M7bRaWMUEVUz/Q==", 1989639383)
                                 + (var6 ? S.d("8JhjmvdIbPbE/xcQGzYQprYSRCGqtHkX4q9Rhoq296pAu+7ZZfON/tUo", 1962218811) : "")
                                 + S.d("v3PyudjiSO9ceI3cluvNW8y1F2mBIv+3wyyFw5zG4M0ORUCpYITW6L8n", -1752327715)
                                 + this.voidDistance.getInt(6)
                                 + S.d("fcozR1iYNMMuCE7rELY8aMi7RC2Wj4VKPRuh9MiEowqw8JigV8ZPDkUrRz+6T9MzvqmkhyP4edaTgimM07b4Wm6iyfS1vU1uosw+4O8W", -2096062800)
                           );
                        }
                     } else {
                        this.startedRising = var6;
                        this.heldCounts.clear();
                        this.startTransactionReplies = s.transactionReplies();
                        this.startKeepAliveReplies = s.keepAliveReplies();
                        InboundPackets.takeHandledWhileHeld();
                        if (this.debug.getBoolean()) {
                           this.count(var1);
                           String var8 = "";
                           if (var3) {
                              hm var9 = (hm)var1;
                              var8 = String.format(
                                 S.d(
                                    "T/Cm47vT1DjjwgXaMMCjwKSlb7n/VLmiahXLRzf4s3fh4DnIFJoVh3Uxcy6ANOJJLq2Sj7tCKxhhgQca7pV7jWc0wK8rxhxi4bw/wIvLqyg8ZgQ1bxe6uizYcig=",
                                    -795422900
                                 ),
                                 Math.hypot(var9.b(), var9.d()) / 8000.0,
                                 var9.c() / 8000.0
                              );
                           }

                           say(
                              var6
                                 ? String.format(
                                       S.d(
                                          "dcw31CJ9g4579O/m3idR+4tIIK4mTP1IXgocgT/Fc7rn9+7fDdMR4KiB7q4tVNyYpS6J3Eui2gSZwzVj8bEI5OAgN481IAD51klrd+zHeAgsdlEwsPDL6FzYBfntwqPjb5fEWHLVLOLJpSs26vqh7tGV6L/Uo0MUD//0DZY6gqdRj8F3onO4uDRU92vD04JjNsUR0y2+",
                                          -1870300057
                                       ),
                                       var4 >= 0.0 ? S.d("2tSTnw==", 1450558775) : S.d("zqxtM7JJdIs=", -1096638833),
                                       Math.abs(var4)
                                    )
                                    + var8
                                 : S.d("8LG2LWHvmc6T0HHTNWGQ4ul5Ed4xJCUNX2dRZ11MuqiCNA==", -612046788) + shortName(var1) + var8
                           );
                        }

                        this.hold = InboundPackets.hold(S.d("7cTCDiBBedHzsPJYh8xncBkkzD8MSA==", 1956592555), new InboundPackets.Rule() {
                           @Override
                           public boolean matches(ff<?> var1) {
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

   private boolean risingHit(ave var1) {
      bew var2 = var1.h;
      return this.risingBuffer.getBoolean() && var2 != null && !var2.C && (this.risingJump || var2.w > this.risingSpeed.getDouble(0.5));
   }

   private void updateRisingJump(bew var1) {
      if (var1 != null && !var1.C && this.risingBuffer.getBoolean()) {
         if (var1.w > this.risingSpeed.getDouble(0.5)) {
            this.risingJump = true;
         }
      } else {
         this.risingJump = false;
      }
   }

   private void captureKnockback(ff<?> var1) {
      bew var2 = ave.A().h;
      if (var2 != null) {
         if (var1 instanceof hm && ((hm)var1).a() == var2.F()) {
            this.knockbackX = ((hm)var1).b() / 8000.0;
            this.knockbackZ = ((hm)var1).d() / 8000.0;
         } else if (var1 instanceof gk) {
            this.knockbackX = var2.v + ((gk)var1).a();
            this.knockbackZ = var2.x + ((gk)var1).c();
         }
      }
   }

   private static boolean isSelfKnockback(ff<?> var0) {
      if (!(var0 instanceof hm)) {
         return false;
      }

      hm var1 = (hm)var0;
      bew var2 = ave.A().h;
      return var2 != null && var1.a() == var2.F() && (var1.b() != 0 || var1.c() != 0 || var1.d() != 0) && !Knockback.isEnvironmental(var1);
   }

   public static boolean isPassthrough(ff<?> var0) {
      return BufferPackets.isConnection(var0);
   }

   public static boolean isTracked(ff<?> var0) {
      return BufferPackets.isAnyTracked(var0);
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START) {
         this.ignoreNextKnockback = false;
         if (this.buffering()) {
            if (var2.h != null && var2.f != null && !var2.h.I) {
               this.bufferedTicks++;
               if (this.bufferedTicks >= this.maxTicks.getInt(300)) {
                  this.release(S.d("RG76fhXg5qnUiKDnPX+oyoGP", 411245561));
                  if (this.landingCounter.getBoolean() && var2.h.C) {
                     this.startCounter(var2);
                  }
               }
            } else {
               this.release(S.d("/cQLL7PykHC5oq1AGUUTmZ48Y+OATl1SWnulASPGUo0zDBQEArXtgY1K/g37C3xN", -644334986));
            }
         }
      } else {
         boolean var3 = this.enabled.getBoolean() && var2.h != null && var2.f != null;
         this.notePlacing(var2);
         if (var3) {
            s.ensurePlaced();
            this.checkHook(var2);
         }

         this.updateRisingJump(var3 ? var2.h : null);
         if (this.buffering()) {
            if (!var3) {
               this.release(S.d("U2xHn/KySNCYBTRfym4wi8JXaIoOqECj", 1259184020));
            } else if (var2.h.V() || var2.h.ab()) {
               this.release(S.d("/CISYa9zNAOmrIjlrcAvPSYo+g6Yrzq9SsfmeBdHTEs=", -297821861));
            } else if (this.startedRising) {
               if (var2.h.C) {
                  if (this.voidAlongKnockback(var2)) {
                     this.startedRising = false;
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("mKKy78GdlQfoxUuNLvl2SW20JY+JpA==", 620231570),
                           S.d(
                              "O0YplzYKvERsmbVgcmASoKW5wV0RChheyoN1+bIpYQiA/yyzaXOogbm1KHimfnjCGYg0m/GbJgvvnULbJbCMnqwghWQ/7T2/aCtYlF8CCmIs5LMI69bHsnTkCqNfUBcF9zD+FHiPeLA=",
                              -2116801271
                           )
                        );
                     }
                  } else {
                     this.release(S.d("ryJ2PrMc0EEqJrws", -151841391));
                     if (this.landingCounter.getBoolean()) {
                        this.startCounter(var2);
                     }
                  }
               }
            } else if (!this.voidAlongKnockback(var2)) {
               if (this.landingCounter.getBoolean() && !var2.h.C) {
                  if (!this.waitingToLand && this.debug.getBoolean()) {
                     Conditions.message(
                        S.d("G9lx0Y8JRUk4c/ixbO4uJuzL+hMrgg==", 294456371),
                        S.d("D4gdITWzjp8JlmuB0uwA4OdS3U6cn/CJ5K4tcH5m0u0ubSjhfKCFIfOy1f+JIZrdZtipuj78BsfCO8zouqlTgMYIKKHo8//AykQOumYZAnfvy0E8", -586846816)
                     );
                  }

                  this.waitingToLand = true;
               } else {
                  this.release(
                     S.d("/pW4wHStO4v8tCv3PY/m7ijYgmSfsRwLxjsCMFtq", -744885111)
                        + this.voidDistance.getInt(6)
                        + S.d("6KpcJm3y1f+mEGDfyqtDVBuhLzdf/kIdrvmEQYyk9pRry7Ia3TgO96c98cdzJQ==", 2001592910)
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
      ave var1 = ave.A();
      if (var0 != null && var1.h != null) {
         var0.startCounter(var1);
         if (var0.counterTicks >= 0) {
            var0.counterExternal = true;
         }
      }
   }

   private void startCounter(ave var1) {
      this.counterExternal = false;
      bew var2 = var1.h;
      if (this.placing(var1)) {
         if (this.debug.getBoolean()) {
            Conditions.message(
               S.d("9qe+wy6Q4utvg7lreEeXg1DuAllE/g==", -1604684457),
               S.d("KaGye7sCi2DJKfxEnkbUrcV0dAUJkbAUz+ZPiPmhTzgERpS7vk29agW+H9P9llGOdnIsZr83iO80Qe/iWmxtpedpL3j74Ucv", 997880739)
            );
         }
      } else {
         double var3 = var2.v;
         double var5 = var2.x;
         double var7 = Math.hypot(var3, var5);
         if (!(var7 < 0.05)) {
            this.counterDirX = var3 / var7;
            this.counterDirZ = var5 / var7;
            this.counterYaw = (float)Math.toDegrees(Math.atan2(this.counterDirX, -this.counterDirZ));
            this.counterFromX = var2.s;
            this.counterFromZ = var2.u;
            this.counterStartSpeed = var7;
            this.counterJumped = false;
            this.counterSprinted = false;
            this.counterAfterFirst = 0.0;
            this.counterTicks = 0;
            if (this.debug.getBoolean()) {
               Conditions.message(
                  S.d("Jk821jU9bbB+YB0AVPII/sz27PRb8w==", 388286075),
                  String.format(
                     S.d(
                        "xPp1Mid+Il6O9XrOjECNL3buhR36w+CoDhE40RX56iV8sSUxKak+HnXibp7xr4CNSqGLzl2GdGyX9wK+wgBj64uT+YkOJKsM8+mHXalGhG0L+Rb2IerpesKKjIFgQWICmwkPvM+KzYvnWUep2MbZfz/UyJyIbUCcI1Bk3A==",
                        1340615326
                     ),
                     var7,
                     ns.g(this.counterYaw - var2.y)
                  )
               );
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         if (this.counterTicks >= 0) {
            bew var3 = var2.h;
            double var4 = var3.v * this.counterDirX + var3.x * this.counterDirZ;
            boolean var6 = Math.hypot(var3.s - var3.p, var3.u - var3.r) > 3.0;
            String var7 = !this.enabled.getBoolean() && !this.counterExternal
               ? S.d("Jn8nUtEyESybSyAyHqXQyQtM9FQwrfz4", 1612019348)
               : (
                  !var3.I && !(var3.bn() <= 0.0F) && !var6
                     ? (
                        Claims.blocked(this, Claims.Resource.LOOK)
                           ? S.d("FVAHgWxs/OXTbdNir1yqKXvOh0vlMNXNyT0iIxUMDcJPaUROc5GrevKj101mokrOd0OPRXrc", 2017958283)
                           : (
                              this.placing(var2)
                                 ? S.d("4H/KkfSeYd+zzlkgUpTuiPvUv/kjA/fq7e+xFe0zR2qSnpIN1hLDW/ho9Ck=", -1099649509)
                                 : (
                                    var4 <= 0.0
                                       ? S.d("hl6UaKrExFkdPT94XUQUQ1FqPpLIc/9Lc6Dtzv8/", -1337104149)
                                       : (
                                          this.counterTicks > 0 && var3.C
                                             ? S.d("5uLiVZJfHDtF7fil", -85342732)
                                             : (this.counterTicks >= 20 ? S.d("1/1/1GU5KT4O3etv8f3flT4DMP3AYofYtY0=", 1256810925) : null)
                                       )
                                 )
                           )
                     )
                     : S.d("Y7TFmeU163EFRCMWzbVBXMqCPhENR9t+izKH3YAMkd6qmTQdKgZ6chmdRWliVJKNE/JBLOc0Tfk60ka1f+pHobfq", 191879667)
               );
            if (var7 != null) {
               if (this.debug.getBoolean()) {
                  double var8 = (var3.s - this.counterFromX) * this.counterDirX + (var3.u - this.counterFromZ) * this.counterDirZ;
                  Conditions.message(
                     S.d("x6WI0nmgddEFfpeCn1qIxShdokeHfA==", -1847582082),
                     String.format(
                        S.d(
                           "bznPO++QzhsTGXwyMaJj51s3PkyooUQmvT0i55aYj3Pn80OtYUQ2HNurcNwLw3VnGbWgGqrJoTdKMagUSt0ZPUy+Et4lTWjh5VkvA5Fw+gV4I5o1zugIEBE2agj/9XHbw3bU6ZtbqNoini8euQsDn3UN+1juDoLeTv6C4WR5WxCDWhKoQuX9BkeKM5XIlYE0d8LvseEy6MLlDl3pw0Mq4VL3hOBM4emYfVNvdLyb2/8qCk5u1E3EHjS0pHIkhgROoEpORrXtU93LhILLqK2QZKfPmxvIKghpuyqy3IGHGsWzne7qyyzdLt/OuuSIRDG6",
                           1507112784
                        ),
                        this.counterTicks,
                        var7,
                        var8,
                        this.counterJumped ? S.d("8/M356D1zpu/1Iby", 1749513095) : S.d("tn0Y0KO4E7I29LiFPzGeeFZQIHAZ4w==", 650058372),
                        this.counterSprinted
                           ? S.d("J8NmxSLOXKEu2gXE0JK6JQyd", 1712091185)
                           : S.d("o7AsYUlOlBGkiiP9Em00192qx9EaBTT6P/vY1060i+Ja4A==", 1716953518),
                        this.counterAfterFirst,
                        Math.max(0.0, (this.counterStartSpeed - 0.2 - 0.1274) * 0.546)
                     )
                  );
               }

               this.counterTicks = -1;
            } else {
               RotationManager.get().aim(this, 70, this.counterYaw, var3.z, true);
               this.counterForward = true;
               this.counterJump = this.counterTicks == 0;
               this.counterTicks++;
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTickEnd(TickEvent.PlayerTickEvent var1) {
      bew var2 = ave.A().h;
      if (var1.phase == TickEvent.Phase.END && var1.player == var2) {
         if (this.counterJump) {
            this.counterJumped = !var2.C;
            this.counterSprinted = var2.aw();
            this.counterAfterFirst = var2.v * this.counterDirX + var2.x * this.counterDirZ;
         }

         this.counterForward = false;
         this.counterJump = false;
      }
   }

   private boolean placing(ave var1) {
      return this.clientTicks - this.lastPlaceTick <= 10;
   }

   private void notePlacing(ave var1) {
      this.clientTicks++;
      if (var1.h != null && var1.t.ag.d()) {
         zx var2 = var1.h.bA();
         if (var2 != null && var2.b() instanceof yo) {
            this.lastPlaceTick = this.clientTicks;
         }
      }
   }

   private static boolean canSprint(bew var0) {
      return (var0.cl().a() > 6 || var0.bA.c) && !var0.bS() && !var0.av() && !var0.a(pe.q);
   }

   private void sprintForCounter() {
      bew var1 = ave.A().h;
      if (var1 != null && !var1.aw() && canSprint(var1)) {
         var1.d(true);
      }
   }

   public static void adjustInput(beu var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.b = 1.0F;
         var0.a = 0.0F;
         var0.d = false;
         if (var1.counterJump) {
            var0.c = true;
         }
      }
   }

   public static void adjustMovement(bew var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.ba = 1.0F;
         var0.aZ = 0.0F;
         if (var1.counterJump) {
            var0.i(true);
         }
      }
   }

   private void checkHook(ave var1) {
      if (!var1.F()) {
         long var2 = InboundPackets.interceptedCount();
         this.silentTicks = var2 == this.lastIntercepted ? this.silentTicks + 1 : 0;
         this.lastIntercepted = var2;
         if (this.silentTicks == 100 && !this.hookWarned) {
            this.hookWarned = true;
            Conditions.message(
               S.d("jHk7S5QBOw3Yx5dm2TWg0hSKf2F57g==", -101919293),
               S.d(
                  "DGD/PjDHjtfVoCD/mOUOGkEwAhhvwX95LQpCQbZhgq3kkF6OCoqKjMtPBBtrqydoYBv4CNbHI5y664YstFhGPnJKrF1ypSH6WmP/5dRZ6+YOJ2c63ZVrIemmkOWwh7VUUdxWEpFumEHzGenY5e2mEAv2a1qpAmNudB8GkAU1HAaGejHuA7Elyyvr+sJdYMd26z7B+j7nSx2JibuE0R6fJkBRmhfqVBPNgLQ+KqsaCerN4UdARk4+XfgWtf4zYFmnvmOtrIAWULQCXkhbr2lMPCzMgiUFr8GD3ot3R01FNa8lFYh3OsRMREnhFP1sNrV3ZOG9CFV/xsKWC0BA5JJCy5eDYoJRlewGFoyxlxAue4+9PGfVmjS7aiJ8E2vMo/Y0JcXyaQ==",
                  517381127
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
         var0.release(S.d("52cpevmERKpOp31BVJR/QQ==", 1277862946));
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
               S.d("KSTKZxxwS9WeOifcm+tOXZcNDo9yog==", 1700244527),
               S.d("WdZvWPex65YMmFz2SdpUSaHpN17Zx5W1yC+AYBwA3NpiLp8Tui3H1NzVll45KZSgAsuL8n9M8K4/bw==", -300347676)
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
               var4.append(var4.length() == 0 ? "" : S.d("lbsQrA==", -1667418782)).append((String)var7.getKey()).append('x').append(var7.getValue());
            }

            Conditions.message(
               S.d("vYhoINcuD+vA+l1BtvhHnFpo8iZzFw==", 1977723610),
               S.d("fsoF1X9mU5xXfqho1UPqR7V7IJWubsY+Gzs4FpXqdVkDUp1lh80=", -432587079)
                  + var3
                  + S.d("HDYvo57b1YNBnA==", 144176003)
                  + var1
                  + S.d("FOf79ynSdqk/siWVZE/tIA==", 474290713)
                  + var5
                  + (var5 > 0 ? S.d("hP8RSA==", 1706895565) + var4 : "")
            );
            int var10 = s.transactionReplies() - this.startTransactionReplies;
            int var11 = s.keepAliveReplies() - this.startKeepAliveReplies;
            Integer var8 = this.heldCounts.get(S.d("QQtchZWk", -215140165));
            String var9 = InboundPackets.takeHandledWhileHeld();
            Conditions.message(
               S.d("H71FI1CIuCcBnxFu7hxVAfLvT8qEbQ==", -198439673),
               S.d("3fw7BsLKDtmEGpd9sFSXnwci/8I/ZC3NudT9HQmQpNb+WzO01To=", -1072910989)
                  + var10
                  + S.d("3iTkH0JOg7Qnb5uUJQJsmPAwQkfUNiIj6CVPM2zgC0Qy/xcp40+J4IASuNaNoH2YHewFpw==", -2092891149)
                  + var11
                  + S.d("RrMDQUFQ2jAj10K/qjBd8yMcaf6NziBom+ZHrA==", -676954840)
                  + (
                     var10 > 0 && var8 != null
                        ? S.d(
                           "kz5UAyEumd/nIuZgNvrmNFLgGMidg/uLAHq8uRDzSybWLK5IXPyhUyS26tlst2u6lzBXFNE/bMfoeUrYPqRxL2DUq2KWaJ12VWiFBUEgqtV8pdiB5zEPFdKS4IvO1l+CoWInuouB0Zc=",
                           1769066331
                        )
                        : ""
                  )
                  + (var9.isEmpty() ? "" : S.d("+0dz9CvatkOQaGeiZVkimfFSRXcBDXepV2v6xdwSJu1QkvPab8vXILXT5cEsBIH6O3hcV56qYgk=", -1691609067) + var9)
            );
         }

         var2.release();
      }
   }

   private void count(ff<?> var1) {
      String var2 = shortName(var1);
      Integer var3 = this.heldCounts.get(var2);
      this.heldCounts.put(var2, var3 == null ? 1 : var3 + 1);
   }

   private static String shortName(ff<?> var0) {
      String var1 = var0.getClass().getSimpleName();
      int var2 = var1.indexOf(S.d("2DgYFwrNJ4wIF3bK", -1582075241));
      return var2 > 0 ? var1.substring(0, var2) : var1;
   }

   private static void say(final String var0) {
      ave.A().a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("u20MHkcFv5s+NwCO79DJ3Dq08vaIPA==", 655680478), var0);
         }
      });
   }

   private boolean voidAlongKnockback(ave var1) {
      bew var2 = var1.h;
      if (var2 != null && var1.f != null) {
         try {
            double var3 = var2.s;
            double var5 = var2.u;
            int var7 = ns.c(var2.aR().b);
            double var8 = this.knockbackX;
            double var10 = this.knockbackZ;
            double var12 = Math.hypot(var8, var10);
            if (var12 < 1.0E-4) {
               return isVoidColumn(var1, ns.c(var3), ns.c(var5), var7);
            }

            var8 /= var12;
            var10 /= var12;
            double var14 = this.voidDistance.getInt(6);

            for (double var16 = 0.0; var16 <= var14; var16 += 0.5) {
               if (isVoidColumn(var1, ns.c(var3 + var8 * var16), ns.c(var5 + var10 * var16), var7)) {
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

   private static boolean isVoidColumn(ave var0, int var1, int var2, int var3) {
      for (int var4 = var3; var4 >= 0; var4--) {
         if (var0.f.p(new cj(var1, var4, var2)).c().t() != arm.a) {
            return false;
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.h != null && var2.m == null && !var2.t.aC) {
         if (this.buffering()) {
            avr var3 = var1.resolution;
            double var4 = var3.a() / 2.0;
            double var6 = var3.b() / 2.0;
            if (this.showProgress.getBoolean()) {
               ProgressBar.draw(
                  var3,
                  S.d("VBuuhVxMSPqWWStukcM=", -1861240125) + this.bufferedTicks + S.d("j8s=", -69995040),
                  (float)this.bufferedTicks / this.maxTicks.getInt(300)
               );
            }

            if (this.showDirection.getBoolean()) {
               this.drawDirection(var2, var4, var6);
            }
         }
      }
   }

   private void drawDirection(ave var1, double var2, double var4) {
      Theme.refresh();
      KnockbackArrow.draw(var1, var2, var4, this.knockbackX, this.knockbackZ, -436207616 | Theme.accent() & 16777215);
   }
}
