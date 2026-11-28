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
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;

public final class Recovered_35 {
   public static final String CAT = S.d("aAi6zqnh5ORSBa/QirHo3yUrZvM=", 1546509657);
   private static final String NAME = S.d("M+/3KkxZ0ld8L3Ebv4mvWLX4gm8C3g==", -789184231);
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
      ConfigCategory var2 = var1.getCategory(S.d("aOPFB/2hYiAb/7FBJUPPRn585RU=", -716020557));
      this.enabled = var1.get(
         S.d("+eouxq9OOcninL+8MSIvqe9KSrg=", 408498834),
         S.d("uk2yIMtMIjQzgmPXnQo=", -1357013885),
         false,
         S.d("fHvPKCwtyY29Zh2+1WLZhqGwJBKKkDOv9zYUvjPpv++CspAlfC6XQvGREVnnxzpDXskNnLqrvd6EC/14nWfx9x/sOZtwKRfreft/gM3puacs6GEToEs=", -1425009942)
      );

      for (String var6 : new String[]{
         S.d("ZOJ8vSUBm9yQrU2rGzs33PxGKKkdsWKl", -1182291565),
         S.d("FecxCcALIJ3tmJCD9h08ukmETJRvGw==", -808046194),
         S.d("E5FVTOcvToeQU/ac1JqgOlBHzqXxEEbsOueuDw==", -912187725),
         S.d("uCRlQ6PLgbsPWFMoXKOzSrtYLb3vtmHkEPVbARSzp4D6PA9MADqa9mhFGwkn6Q==", -1139602907),
         S.d("QIVU3tjNz72wUDnu7EkU9f/8dePnzw==", 1430673025)
      }) {
         var2.remove(var6);
      }

      this.voidDistance = var1.get(
         S.d("CRz+kNP3LSOUBc5RsZw6o+ulBXs=", 728375131),
         S.d("X+y8NfermlyCqnVsF/Lrbx1b8YSe+ep+m18=", 87031553),
         6,
         S.d(
            "Kymf0e0oNxBRGr26HcNCArKj1NlNpLtPvCT/e/fXU+iprHfOPq8eSkH3QQyJXr0IlZ19bowrxkAshMdECLOpgrb131ii889w69u3y4siPDgSM9UwFgCy/haMRm1skA5Ycfrb92l+qapGB/SwdwfemcbJ+AReqmSY04baqxB9idspDn+Nrip1vQnUp2K1nI5rxB/JEHL35vZrFw==",
            -1306568817
         ),
         1,
         12
      );
      boolean var10 = var2.containsKey(S.d("/6iWHsAOC+TEV6HhuYmTjsFuMVZpfd+Wha0=", -611542439))
         ? var2.get(S.d("8Humsp4C3bD7341btHs6WyGF76PxWgSA6CQ=", -83088586)).getBoolean(true)
         : true;
      double var11 = var2.containsKey(S.d("8wq5/xbPtCF7cBcGTYn31FOera3s5eBQ", 498696398))
         ? var2.get(S.d("Tg7Yhqo8uVk2bGDKHcCcwO309e2E/uRJ", -301252125)).getDouble(0.5)
         : 0.5;
      var2.remove(S.d("1GjBTMpL8+EliCAIzKJqHfFTL04Je9kMnWk=", -1386975137));
      var2.remove(S.d("TSjW0WR2Ylbt3sm+xCiny1P0vZ/y0bg0", -198560191));
      this.risingBuffer = var1.get(
         S.d("6Jy+facoFh/0Gg6jN64TYGMt6NA=", 1971835071),
         S.d("hRYh3lhEAr4CyagbschaRAmPmNCoCQ==", 260499091),
         var10,
         S.d(
            "9ol30rYa5tnCJL27md+8/QYpWf1Nn2o9BY/MIFbH8ldIQZ3AT2TOHcDa3hykgFdKxaEtOzyTMpmTbZUi4Z8lPg2czPdgQLi6SM08IWrTyNVJK9YoH6Ku7cg9Z+zxA/zdqIwL54OD",
            30807681
         )
      );
      this.risingSpeed = var1.get(
         S.d("ymYoCsk4G2G7rt15Xvl58is+Mpk=", 182863474),
         S.d("SXqC+EaQJuEIonk9adeUO0PnLSU=", -626970976),
         var11,
         S.d(
            "zP8dHisChK5ku+nHjQUe46chBCKaYHa6GxFZ3MhUmztPyWPVPiYS1l3m6lSXUVxIiOGYvcPgPzKbwsspMSHoPLoPVlKPi80QvOX7Gb9DrIZ60PB1H3BhuxmN9AmKVzKjqzr9RM9S129AkLVl",
            -1588729893
         ),
         0.1,
         2.0
      );
      var2.remove(S.d("0Gh/Nbko6CfEuUhWhqUb1VRHPH7GNUvxdf2kL8rrrg7gSx3R", -1400560674));
      this.landingCounter = var1.get(
         S.d("tKr7NtxEJy+EwyxSWImk+bQZQiU=", 1522775247),
         S.d("vaCZhm6nv0AKQZ1CF7UCdH/Jx233HmbEONrskRd1Q6NKBYuY", -537439867),
         true,
         S.d("w223fvyYjk5PBbZvH5v/LswkhZRCisbjQDuVShJ/ja+BC+PgnCAqP6Zt15NfvRV1w9SOUyA7qfQWckVvY0aEPxlI4ISJOQ1vz9MgNdPBYI4IknmpRS7dUHNhZiSqrgUMtZY=", 796747795)
      );
      var2.remove(S.d("HEgvRCbzjmq6ln0bRwn+yW0C", 1760166795));
      this.maxTicks = var1.get(
         S.d("WHEjz/6zVIZuris5Htnqk/of1kk=", -79918377),
         S.d("6kfB4xZJUDAYudcwgzVsTAVdxXbqA9aN3zWNnjMsnic=", 1374054962),
         300,
         S.d("RwSJ/IuaeB6/tZ63o9tJ4UWxS7f2BgBXUeSjjex4uJB+AS9LSBKimLpibjJrJ/+X2TDkgL/vIFB07Yc851M=", -369236412),
         1,
         300
      );
      this.releaseOnInteract = var1.get(
         S.d("/ev7Cy/NiGt1rUrEGZbErIETT3k=", -833497197),
         S.d("JPqqZN7uxBXh7hj9YtO9xZWdafBZy1hCNEQmS+AtxnMlPwC8MX4=", -2025143485),
         false,
         S.d("qxzX/xhisp0KQCz3O3+KNMzEccOG/4VqgksO/5VgBwLth0xI3jj1t9TveD7TQuhCzn1Gcrx+EC5Emx/0ov20QPoYuPJZEP6r+smpEe+z", -105420868)
      );
      this.showProgress = var1.get(
         S.d("C2JZ/4H7/+9QkFcRSwX5/Kt1oWk=", 1809174526),
         S.d("phgrBHAd9OHrstNjn02IycyjAHNDGLGALYI=", -1536489408),
         true,
         S.d("axZQd1pSTQSDjdnOCBdFE0mrYrmCqf2m8D/OCTVtlfxMZE8yl2tfmwixYWJPu9oZuCRZRaORWSRAbfxn6iCm1fACtuXyQA==", -679976466)
      );
      this.showDirection = var1.get(
         S.d("YNbKsxCjpBptqfPSafSjjsgjVyU=", -118529425),
         S.d("N/AzKxUovVQB+7XG67FLFl8dgmMQxDYnPvZZkTyJxd9fG6t6oYU/tZlW6m5btrt7", 942857320),
         true,
         S.d("Ch8rpsszMs7Q52ZjZd8WBqdLb712VUJjc0A6RHdQXAsFkxzXqifCGXlPq1qTzGadJ2GEICHkiDVI53i7XaA5ghjmyFtePVSBxyrsa38UligqVw==", -695925864)
      );
      var1.getCategory(S.d("oY2wfAdLFsO4QWzSJ6TlTCGY+D8=", -540764400)).remove(S.d("evJQ8mVthca+Cw==", -1385148174));
      this.debug = Property.alwaysOff(S.d("/3Do7mX+WZwevQ==", 1950712984));

      for (String var9 : new String[]{
         S.d("I8iHmW8408fQ0hFSy6zBwUYSnpC0zmUdq1k=", -1987186390),
         S.d("ekCzQ8GvXoE1n6h96mnSUPXOmPUG8MiSXa0=", -1394908750),
         S.d("n5ojCkFFjBoi2l3uPROXsy/8CO0I6rmpkTw=", -653431895),
         S.d("ILCKMpP+rm13AUhnhaEVDi9tWTEDRTVvHQpiPFxp8Iw=", 1793797413),
         S.d("WUgVnDI+Zb/IxGr2+KolRUF5QpE=", -1185849846),
         S.d("XLmYzxkhaVgeZ9WXqlJe0lIFo9tp7b1fRhg=", -1308596899)
      }) {
         var2.remove(var9);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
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

   private void onPacket(Packet<?> var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && var2.field_71441_e != null) {
         if (this.buffering()) {
            this.captureKnockback(var1);
            if (this.debug.getBoolean() && !isPassthrough(var1) && !isTracked(var1)) {
               this.count(var1);
               if (var1 instanceof S08PacketPlayerPosLook) {
                  S08PacketPlayerPosLook var10 = (S08PacketPlayerPosLook)var1;
                  say(
                     String.format(
                        S.d(
                           "MPpT4ufcVDSrgg3/OrLTF3yoZQQ0I1plSsCRpB4x3IS3uj8cv0Rte56fEzEUTHqVv6sScg2yZmjMGNmNGTrtn3YTA8wh7vX91Uj7Y7AoMdIh74SYyGpJfWVNpj1+PxhquVs0i8jmug5YNiTDYDpddt7PoEzLoFJ7iJCC1/NcsUU0FQyLgoNsx54nDYOC27RAn0BncVJEYPl/v/s1SaQU+wUp3ncoR26I9Y8aYVoQovi5hGgo+uOozMvzZa+z4l2wYuucXuptXRODUTr/GORsXCvoYCc1bxn1jp/Ew53eC0PrvSwPsPo=",
                           -461905318
                        ),
                        this.bufferedTicks,
                        var10.func_148932_c(),
                        var10.func_148928_d(),
                        var10.func_148933_e(),
                        t.transactionReplies() - this.startTransactionReplies,
                        t.keepAliveReplies() - this.startKeepAliveReplies
                     )
                  );
               }
            }
         } else if (this.enabled.getBoolean() && !Recovered_2g.handlesKnockback() && !Recovered_1r.isOn()) {
            if (var1 instanceof S08PacketPlayerPosLook) {
               this.ignoreNextKnockback = true;
            } else {
               boolean var3 = isSelfKnockback(var1);
               double var4 = var2.field_71439_g.field_70181_x;
               boolean var6 = var3 && this.risingHit(var2);
               if (var6) {
                  if (this.ignoreNextKnockback) {
                     this.ignoreNextKnockback = false;
                  } else {
                     this.bufferedTicks = 0;
                     this.knockbackX = 0.0;
                     this.knockbackZ = 0.0;
                     this.captureKnockback(var1);
                     boolean var7 = var2.field_71439_g.func_70644_a(Potion.field_76430_j);
                     if ((!var6 || var7) && !this.voidAlongKnockback(var2)) {
                        if (this.debug.getBoolean()) {
                           say(
                              S.d("0Xl6H/hBIRIfEA==", 1641600249)
                                 + (var6 ? S.d("2hTkf213z638sLNnUUYe+VunDXY+shgYcZrnVHa5DEnLklqD2No5h79w", 1478960409) : "")
                                 + S.d("HFCds1fDL9pHOGKwvi2ov6vNufxnD63L2sXDbzdNkDbisltGwnRca/Ia", -2115705067)
                                 + this.voidDistance.getInt(6)
                                 + S.d("FbJ3VhUmdHrVQsLhpihtxDez75nniIYmxSZ0YtHmqDJ316Eyc1y++N/WJDHkdF6wlJeRpadHje9N7gnjJbLXRmaOfx0umn41O/ydUD7r", -1668364270)
                           );
                        }
                     } else {
                        this.startedRising = var6;
                        this.heldCounts.clear();
                        this.startTransactionReplies = t.transactionReplies();
                        this.startKeepAliveReplies = t.keepAliveReplies();
                        InboundPackets.takeHandledWhileHeld();
                        if (this.debug.getBoolean()) {
                           this.count(var1);
                           String var8 = "";
                           if (var3) {
                              S12PacketEntityVelocity var9 = (S12PacketEntityVelocity)var1;
                              var8 = String.format(
                                 S.d(
                                    "ohG5OL68T8givd7JCF4N6+qLsloyV3rjI3TySG9QlUY+UgBR8DHxZPA7XacRMgkGF7zgNZFreLYc/IGP9zqpN1DaTVn369OnjoqOGgsv1LJi7DzJdu7pJbtcHC0=",
                                    817978731
                                 ),
                                 Math.hypot(var9.func_149411_d(), var9.func_149409_f()) / 8000.0,
                                 var9.func_149410_e() / 8000.0
                              );
                           }

                           say(
                              var6
                                 ? String.format(
                                       S.d(
                                          "B8GNB4wbYyvUb3UKOoJ8A2ShXxxzMRZJ2NTtg3TvnJh/61q00+VCopU2aJBKXYrF8aqnkohfYkkInzy088/mPJt6Alpr/enpVLiK6wKN+ROzfKeNQS0JUrw+GLIB597SJLiGLOyCL9wtrdEb1ZRA7g7Z4Q6sfPfNHngXP+ZPHQRtgtT8cbyTREzym4M2tAIOBW0bRWDc",
                                          -646834295
                                       ),
                                       var4 >= 0.0 ? S.d("nNc1zA==", 1672226181) : S.d("To5fAA/ADqg=", -194553527),
                                       Math.abs(var4)
                                    )
                                    + var8
                                 : S.d("9iOuWu23SQbszb1VbPUDKVnJmWmRP16jrM6PV+dzHLOsnQ==", 789561228) + shortName(var1) + var8
                           );
                        }

                        this.hold = InboundPackets.hold(S.d("G3pvC8/3VnuxUntNELgd3uiW/++3xw==", -1220400737), new InboundPackets.Rule() {
                           @Override
                           public boolean matches(Packet<?> var1) {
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
      EntityPlayerSP var2 = var1.field_71439_g;
      return this.risingBuffer.getBoolean() && var2 != null && !var2.field_70122_E && (this.risingJump || var2.field_70181_x > this.risingSpeed.getDouble(0.5));
   }

   private void updateRisingJump(EntityPlayerSP var1) {
      if (var1 != null && !var1.field_70122_E && this.risingBuffer.getBoolean()) {
         if (var1.field_70181_x > this.risingSpeed.getDouble(0.5)) {
            this.risingJump = true;
         }
      } else {
         this.risingJump = false;
      }
   }

   private void captureKnockback(Packet<?> var1) {
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      if (var2 != null) {
         if (var1 instanceof S12PacketEntityVelocity && ((S12PacketEntityVelocity)var1).func_149412_c() == var2.func_145782_y()) {
            this.knockbackX = ((S12PacketEntityVelocity)var1).func_149411_d() / 8000.0;
            this.knockbackZ = ((S12PacketEntityVelocity)var1).func_149409_f() / 8000.0;
         } else if (var1 instanceof S27PacketExplosion) {
            this.knockbackX = var2.field_70159_w + ((S27PacketExplosion)var1).func_149149_c();
            this.knockbackZ = var2.field_70179_y + ((S27PacketExplosion)var1).func_149147_e();
         }
      }
   }

   private static boolean isSelfKnockback(Packet<?> var0) {
      if (!(var0 instanceof S12PacketEntityVelocity)) {
         return false;
      }

      S12PacketEntityVelocity var1 = (S12PacketEntityVelocity)var0;
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      return var2 != null
         && var1.func_149412_c() == var2.func_145782_y()
         && (var1.func_149411_d() != 0 || var1.func_149410_e() != 0 || var1.func_149409_f() != 0)
         && !Knockback.isEnvironmental(var1);
   }

   public static boolean isPassthrough(Packet<?> var0) {
      return BufferPackets.isConnection(var0);
   }

   public static boolean isTracked(Packet<?> var0) {
      return BufferPackets.isAnyTracked(var0);
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START) {
         this.ignoreNextKnockback = false;
         if (this.buffering()) {
            if (var2.field_71439_g != null && var2.field_71441_e != null && !var2.field_71439_g.field_70128_L) {
               this.bufferedTicks++;
               if (this.bufferedTicks >= this.maxTicks.getInt(300)) {
                  this.release(S.d("KeK7CtgsGGwUBn2/sft6b52g", 702578811));
                  if (this.landingCounter.getBoolean() && var2.field_71439_g.field_70122_E) {
                     this.startCounter(var2);
                  }
               }
            } else {
               this.release(S.d("1RXt5fPhH9Pv4cfpnhnEYhy1gVVbtgLzSFcmglRbbrFBL6yGfmnQmsrn6QNotsdT", -1005518780));
            }
         }
      } else {
         boolean var3 = this.enabled.getBoolean() && var2.field_71439_g != null && var2.field_71441_e != null;
         this.notePlacing(var2);
         if (var3) {
            t.ensurePlaced();
            this.checkHook(var2);
         }

         this.updateRisingJump(var3 ? var2.field_71439_g : null);
         if (this.buffering()) {
            if (!var3) {
               this.release(S.d("8sz/fqGeDRkabrooesGNcGvJylGFGQfo", 1300153024));
            } else if (var2.field_71439_g.func_70090_H() || var2.field_71439_g.func_180799_ab()) {
               this.release(S.d("zBfE+IwtMS8l5cR8t7/HC6oh8BOwPBcLqOjLX5GfkWY=", 1315317691));
            } else if (this.startedRising) {
               if (var2.field_71439_g.field_70122_E) {
                  if (this.voidAlongKnockback(var2)) {
                     this.startedRising = false;
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("O6iRp/1mVpi6zUk5qfv7pqbeq38X4Q==", 642720662),
                           S.d(
                              "jOy+6Sb4cFvPUUiNQWGnD8J0wBZIvf/cxF7BYvFHYZhnPZ4n/sRXLgEV0YqINbmJDsBy/V+GW6TSRbPTedpTVi9WVkol87NPGWRjw5ndl2X8MyU1nENGPjzIIrSKjx9vx1UzcmiqRA8=",
                              1852488634
                           )
                        );
                     }
                  } else {
                     this.release(S.d("aaeBzkFzpgkFf57o", 1130170513));
                     if (this.landingCounter.getBoolean()) {
                        this.startCounter(var2);
                     }
                  }
               }
            } else if (!this.voidAlongKnockback(var2)) {
               if (this.landingCounter.getBoolean() && !var2.field_71439_g.field_70122_E) {
                  if (!this.waitingToLand && this.debug.getBoolean()) {
                     Conditions.message(
                        S.d("u1oQljMIeCFVU0DVXnuKnpB00cPw6Q==", 108345237),
                        S.d("bF3LgwU4BXSbLF2Gu7ret5csM3yOguxBqjzqOjeaMPefgLwaavD1o+p9RmDS8UXd6D8KqD2feqI5NIyH14XExGUZWJNZDhbr3LxIsvdQxyy/vpsR", -488167364)
                     );
                  }

                  this.waitingToLand = true;
               } else {
                  this.release(
                     S.d("ziXHZ7hGssFbgY5ioIi6v6WkImvcTW6FfVkj7IhW", -174732358)
                        + this.voidDistance.getInt(6)
                        + S.d("P/wUvxPVRk0gHg+QyrGT+W9DzkHLbut80iluK6qZtE9S//3tC62QmEJbMVpghA==", 1692762559)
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
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var1.field_71439_g != null) {
         var0.startCounter(var1);
         if (var0.counterTicks >= 0) {
            var0.counterExternal = true;
         }
      }
   }

   private void startCounter(Minecraft var1) {
      this.counterExternal = false;
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.placing(var1)) {
         if (this.debug.getBoolean()) {
            Conditions.message(
               S.d("lhx4hdy2YRSj/de5e/hPExBj/hkfug==", 1427679688),
               S.d("cEynpVaHDv68dS5Nst0NZMVefAcYdhHZrdOkatqdX0ZkQQ0Q7i6PkJ5jxTiRPDeQaIwUSde0Eic4VgCtuVXfm6HP37Jr2FQE", 2014601938)
            );
         }
      } else {
         double var3 = var2.field_70159_w;
         double var5 = var2.field_70179_y;
         double var7 = Math.hypot(var3, var5);
         if (!(var7 < 0.05)) {
            this.counterDirX = var3 / var7;
            this.counterDirZ = var5 / var7;
            this.counterYaw = (float)Math.toDegrees(Math.atan2(this.counterDirX, -this.counterDirZ));
            this.counterFromX = var2.field_70165_t;
            this.counterFromZ = var2.field_70161_v;
            this.counterStartSpeed = var7;
            this.counterJumped = false;
            this.counterSprinted = false;
            this.counterAfterFirst = 0.0;
            this.counterTicks = 0;
            if (this.debug.getBoolean()) {
               Conditions.message(
                  S.d("n7rz3PLgXdQEcMqN6RwFYQUeypvkzQ==", -1746155317),
                  String.format(
                     S.d(
                        "F0VaPMbVqJzLKJsuB1ZClp2n/ihxdR42DRhB3DDEHKxfp74ijsgyujTmWDkh1raj1vEsWaIOeNxRrBqxiD/9KU5AxOBpwuzbUW1aSRDscV05HA0Tf2mKxAUba3rj2OVXYrWxU/l4oHloAlE8LLlrPfxa67gj2dxIyHm0Ag==",
                        503423131
                     ),
                     var7,
                     MathHelper.func_76142_g(this.counterYaw - var2.field_70177_z)
                  )
               );
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         if (this.counterTicks >= 0) {
            EntityPlayerSP var3 = var2.field_71439_g;
            double var4 = var3.field_70159_w * this.counterDirX + var3.field_70179_y * this.counterDirZ;
            boolean var6 = Math.hypot(var3.field_70165_t - var3.field_70169_q, var3.field_70161_v - var3.field_70166_s) > 3.0;
            String var7 = !this.enabled.getBoolean() && !this.counterExternal
               ? S.d("O9gB4KiGoo7/sEki946S4ZJzo4fKE8gl", -1184702572)
               : (
                  !var3.field_70128_L && !(var3.func_110143_aJ() <= 0.0F) && !var6
                     ? (
                        Claims.blocked(this, Claims.Resource.LOOK)
                           ? S.d("sNgC2e0WAiKc6udQQ+78pnT7mZASxSCJ2P6IGTa7sPSNEqdC/uoTWCDX8XdOju4H2bpopExe", 1159498068)
                           : (
                              this.placing(var2)
                                 ? S.d("EkwTWA3NE7lNqMlZXrOAwPQrQGct6l33/HPQjyzlGgkccQoz7yAWoeep56k=", -599008108)
                                 : (
                                    var4 <= 0.0
                                       ? S.d("/O8CCCdLYCrhX8M1iF9cW5pRM/GeN1+tOf3LmKxL", 1166559455)
                                       : (
                                          this.counterTicks > 0 && var3.field_70122_E
                                             ? S.d("DjM6Yn41kowxljzs", 764334128)
                                             : (this.counterTicks >= 20 ? S.d("9jO0vUnBFoMqlVsdB7CJtDyTfuoBKgVOB1A=", 1719302462) : null)
                                       )
                                 )
                           )
                     )
                     : S.d("S9MDXL8XRkI5YfSzcAZFpjX3+gvyof3GIMZFz99rrS+yEK5aE0P7IlmjXQONW4KubiFr6x+g7SFh8UvFGE9XK7WK", 1809665831)
               );
            if (var7 != null) {
               if (this.debug.getBoolean()) {
                  double var8 = (var3.field_70165_t - this.counterFromX) * this.counterDirX + (var3.field_70161_v - this.counterFromZ) * this.counterDirZ;
                  Conditions.message(
                     S.d("ymh/9B+DxtjHCILRFourYG4L/SEg8w==", -243377390),
                     String.format(
                        S.d(
                           "s/f9dJU2m87ky+KduI7Sei1Q9fVMiNj0JP+LU9Lp63z2QwQuUxGLhrdJ6HAATMdTDTP7YMUU1MilF737E59lvVy63xFLvon3Go7G8omF9SjVB8doKTyaKb0GUzGyYZBB4UWzBuQxtIZ2A6wvfHrLPXUZLsqxwla1zLI3jg+rSPi3m0Qxrae/Tlbxk+k/2SYHfINVBxcd2pzNyiTc+PAESn5+4oGYpggBn7Npil01jrjpV/fBI3yFJeT99IWxQgyocvHaZK+PIfbReYtl3W1v0qSOBjMlmxrm31fvLU4JyMAhxwenx5vkHvUS702gWIMy",
                           -283394435
                        ),
                        this.counterTicks,
                        var7,
                        var8,
                        this.counterJumped ? S.d("gBXCC+GhKyCcaw8Q", -1489520902) : S.d("b+BYa8PNP43xzFC61RuP7sB3bvhK1g==", -859682857),
                        this.counterSprinted
                           ? S.d("Mwnai7HuAbEnDKxslu8OnjTK", 1038274946)
                           : S.d("qjIa3PEinmmQi5+yyUymTbnBrHl9OHh925xoilHAcytj8Q==", 1749007536),
                        this.counterAfterFirst,
                        Math.max(0.0, (this.counterStartSpeed - 0.2 - 0.1274) * 0.546)
                     )
                  );
               }

               this.counterTicks = -1;
            } else {
               RotationManager.get().aim(this, 70, this.counterYaw, var3.field_70125_A, true);
               this.counterForward = true;
               this.counterJump = this.counterTicks == 0;
               this.counterTicks++;
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTickEnd(TickEvent.PlayerTickEvent var1) {
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      if (var1.phase == TickEvent.Phase.END && var1.player == var2) {
         if (this.counterJump) {
            this.counterJumped = !var2.field_70122_E;
            this.counterSprinted = var2.func_70051_ag();
            this.counterAfterFirst = var2.field_70159_w * this.counterDirX + var2.field_70179_y * this.counterDirZ;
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
      if (var1.field_71439_g != null && var1.field_71474_y.field_74313_G.func_151470_d()) {
         ItemStack var2 = var1.field_71439_g.func_70694_bm();
         if (var2 != null && var2.func_77973_b() instanceof ItemBlock) {
            this.lastPlaceTick = this.clientTicks;
         }
      }
   }

   private static boolean canSprint(EntityPlayerSP var0) {
      return (var0.func_71024_bL().func_75116_a() > 6 || var0.field_71075_bZ.field_75101_c)
         && !var0.func_71039_bw()
         && !var0.func_70093_af()
         && !var0.func_70644_a(Potion.field_76440_q);
   }

   private void sprintForCounter() {
      EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
      if (var1 != null && !var1.func_70051_ag() && canSprint(var1)) {
         var1.func_70031_b(true);
      }
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.field_78900_b = 1.0F;
         var0.field_78902_a = 0.0F;
         var0.field_78899_d = false;
         if (var1.counterJump) {
            var0.field_78901_c = true;
         }
      }
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      Recovered_35 var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.field_70701_bs = 1.0F;
         var0.field_70702_br = 0.0F;
         if (var1.counterJump) {
            var0.func_70637_d(true);
         }
      }
   }

   private void checkHook(Minecraft var1) {
      if (!var1.func_71356_B()) {
         long var2 = InboundPackets.interceptedCount();
         this.silentTicks = var2 == this.lastIntercepted ? this.silentTicks + 1 : 0;
         this.lastIntercepted = var2;
         if (this.silentTicks == 100 && !this.hookWarned) {
            this.hookWarned = true;
            Conditions.message(
               S.d("Q25ZZ3QnAiJ44saoX7n280nwQtBirg==", 1541489883),
               S.d(
                  "gWjPc3VNZZfdSpqDjTBS15dv3CveWs3GuhScC95IoCpp8aZaYoz9nn2M7e79T8vjSnMLjmMquG/ncOzGRTI2KE54p1Ogiu2x0dUqBTZZiPXTNda2yufvmnX5RU2syyBqWv9yc0uLskNb+f6oWt5G3U/S5kw1j2wRroNzsaTUURPk0gwT02SA706K+JEyV4SvybLsZ8JXBxGoS8dxKqPk0ihHWQhzFG5o1XM0frnY2gd5OimJal26CfKTMlsxbHzrW56Cx7a3S5TlvlCZnh7ixIkX8U1oYr0Ttf+xrMvc3NoZnlQPejt7+1h53AQM3wxpXUQkd87cZ6SvLGOniX6z/RywauVrPFQaaYajFmJYowpPpR0VNvm4jvW9rNuMCSPjAkoGlA==",
                  1930760185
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
         var0.release(S.d("dizr9cIZ+sLyboalqK271A==", 773190833));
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
               S.d("n4K020NKnszP94mnRxfFbIKyqcAK+A==", 995246578),
               S.d("dDZKbfqsE9QX4pIO9HkpusLGwBGrehmb7uGGoBZe/HbMvcliiy6YB6afebpTDwjNZ7u9bU92bHgjlA==", -292479765)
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
               var4.append(var4.length() == 0 ? "" : S.d("c+Euqg==", -391487893)).append((String)var7.getKey()).append('x').append(var7.getValue());
            }

            Conditions.message(
               S.d("4moe31JQOS7k2pqUBpD4+/VfeTjWZQ==", 1237453149),
               S.d("BHZeE0u40kUk4rpNxWJm+Nqs4D/X57Hbo6RQLJLwPie3vFLOnxs=", -827238927)
                  + var3
                  + S.d("ePfRYS0IWC2jfw==", 1039423666)
                  + var1
                  + S.d("hEMxjtAvDFtqMdzI1wTwVw==", -80627066)
                  + var5
                  + (var5 > 0 ? S.d("JidhHg==", -1894159863) + var4 : "")
            );
            int var10 = t.transactionReplies() - this.startTransactionReplies;
            int var11 = t.keepAliveReplies() - this.startKeepAliveReplies;
            Integer var8 = this.heldCounts.get(S.d("DyVYpRe+", -1550680870));
            String var9 = InboundPackets.takeHandledWhileHeld();
            Conditions.message(
               S.d("6YeIjLI/EJYa5cueSK8/KXRNRrOAhw==", -228936670),
               S.d("xOhnKNC+nD/roGAHTc+C5KiQAltH9ftOZASUgu6qnk8iMmF6di4=", -248408805)
                  + var10
                  + S.d("t1U9bgyor/AYDBb2Xmb+4tsua+wSxOLJzqklGAopER1LMsxcrWfLfojK6YJ63Pc/slxOIQ==", -1978460656)
                  + var11
                  + S.d("x0GUQLAJjknsi2Ms7oPafLXzKmDOQDldVdUgdA==", -507012390)
                  + (
                     var10 > 0 && var8 != null
                        ? S.d(
                           "kR+5gCYGuLsfnBMYRx6W7Q/3lO+TupvDrzYu1VUnk0QzcG1m+EU2uFXQxFlxttFl6fhyKZf4AADn4ZxukiPByRelFBZbL1HJlFmVA2v6TjBucmzJGwMB5hANYXRj5esPsqOw67iO84o=",
                           446956743
                        )
                        : ""
                  )
                  + (var9.isEmpty() ? "" : S.d("CSuwV8KEk0laYrN8FLAWHHs3E8B17BV3NFu+Uk3CT26aVmm0zsw2q5K3INr58s1pMOHf2u0N/MQ=", -1339309676) + var9)
            );
         }

         var2.release();
      }
   }

   private void count(Packet<?> var1) {
      String var2 = shortName(var1);
      Integer var3 = this.heldCounts.get(var2);
      this.heldCounts.put(var2, var3 == null ? 1 : var3 + 1);
   }

   private static String shortName(Packet<?> var0) {
      String var1 = var0.getClass().getSimpleName();
      int var2 = var1.indexOf(S.d("j58iqEdzhydNtxKm", 1006149117));
      return var2 > 0 ? var1.substring(0, var2) : var1;
   }

   private static void say(final String var0) {
      Minecraft.func_71410_x().func_152344_a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("+SMOjnI3faqOQT9G/dgixHebr/AkZQ==", -2016081335), var0);
         }
      });
   }

   private boolean voidAlongKnockback(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var2 != null && var1.field_71441_e != null) {
         try {
            double var3 = var2.field_70165_t;
            double var5 = var2.field_70161_v;
            int var7 = MathHelper.func_76128_c(var2.func_174813_aQ().field_72338_b);
            double var8 = this.knockbackX;
            double var10 = this.knockbackZ;
            double var12 = Math.hypot(var8, var10);
            if (var12 < 1.0E-4) {
               return isVoidColumn(var1, MathHelper.func_76128_c(var3), MathHelper.func_76128_c(var5), var7);
            }

            var8 /= var12;
            var10 /= var12;
            double var14 = this.voidDistance.getInt(6);

            for (double var16 = 0.0; var16 <= var14; var16 += 0.5) {
               if (isVoidColumn(var1, MathHelper.func_76128_c(var3 + var8 * var16), MathHelper.func_76128_c(var5 + var10 * var16), var7)) {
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
         if (var0.field_71441_e.func_180495_p(new BlockPos(var1, var4, var2)).func_177230_c().func_149688_o() != Material.field_151579_a) {
            return false;
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.field_71439_g != null && var2.field_71462_r == null && !var2.field_71474_y.field_74330_P) {
         if (this.buffering()) {
            ScaledResolution var3 = var1.resolution;
            double var4 = var3.func_78326_a() / 2.0;
            double var6 = var3.func_78328_b() / 2.0;
            if (this.showProgress.getBoolean()) {
               ProgressBar.draw(
                  var3,
                  S.d("nKeKyTRT502gmBDvfL0=", 653265889) + this.bufferedTicks + S.d("wzM=", 1613852732),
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
