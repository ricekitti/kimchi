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

public final class f {
   public static final String CAT = S.d("OxngGV/OGffXwK8eedTXL8CvqrA=", -799217209);
   private static final String NAME = S.d("9DE5KR1nCR95DgVtVoLjx4QvfCAobg==", 1503944940);
   private static f instance;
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

   public f(Configuration var1) {
      Claims.register(this, 70, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK && f.this.counterTicks >= 0;
         }
      });
      instance = this;
      ConfigCategory var2 = var1.getCategory(S.d("xHb+Po/nanTwcKswLbpMSzMIsPg=", -897883281));
      this.enabled = var1.get(
         S.d("nBhWLOmvQYUvacom/CAKkpVAuLs=", 825843045),
         S.d("66lPdZfnZeV4JphfUNM=", 1723318613),
         false,
         S.d("+LzQt1L1BXYJ7C0uie8v41yI9fe/J9Tf3hwoWWGSMBVtNOi8sErzJgrxT91ONOWe9DkHRpJ1IelZnMAsOnMFVPyJq7QM7ILEtqVv5Gq0BvswUbnu+zA=", -1524962064)
      );

      for (String var6 : new String[]{
         S.d("yUokAVVhtWHh2hy7zhL18oDxjt0wGrLc", 192979871),
         S.d("NepllEdxa5hhbKi5oRbQbqxM2XJCYg==", -34252463),
         S.d("KDgISwr4N4eSTbjYEL2FvVYILMff8srW1/VrhQ==", 772338011),
         S.d("hJuaBF1LWWvwvga78sQVubiij/ewlHf6ix/BnIv2Dpo5ITv/MG1LA/GhrCOrgA==", -2068139485),
         S.d("vQXtGXc740/GQYr1FqBsliI/YUiW4w==", 458353255)
      }) {
         var2.remove(var6);
      }

      this.voidDistance = var1.get(
         S.d("JcSTiOxyXP8zSshswuUst9TXig4=", -1745181496),
         S.d("igDHCXkOdu08nU13vcnI+esQbwQCAJ++KCE=", -245309770),
         6,
         S.d(
            "h438w9b9NMxMschGgsqkF0NBcge6BQ+/8qIGMf4KU+cUkttD2whi8/2EOa3RhmE2eHHBfsUw4LlkphCANfXlQ7D1DpuFffohDT4bmFXDMUvqtKL/2CYVInEMulkiEHCswFXJT6AYDED+bdeYwg0fUncsQgXvIMAEw1fRQqFxCzYLVf90/iwtihJGJd7CA+xLpEPFpmgHWjxJSg==",
            -1048590863
         ),
         1,
         12
      );
      boolean var10 = var2.containsKey(S.d("GFk/IYoA0fdrODU4bTH6LCk2u6PEmEZLaZw=", 894172489))
         ? var2.get(S.d("/Qb6qokuOC97xVdNLKH8JMzVNT/vW7M9axg=", 526265070)).getBoolean(true)
         : true;
      double var11 = var2.containsKey(S.d("IJp57A25V3FHq6oTy04mPyAFYVNAX7TU", 499980306))
         ? var2.get(S.d("87/U8HCGv5363RqKtVb4YuETzEtJuiiD", -512135986)).getDouble(0.5)
         : 0.5;
      var2.remove(S.d("UZqYGfhm7/v77yG2EXit5w2vwe5aiLcsuCE=", 750166550));
      var2.remove(S.d("hckZOtTM/fUUWjg2Zvu/r2TRYLc4LYkA", -1492708722));
      this.risingBuffer = var1.get(
         S.d("2DgaXEc8LfiUKXoAmDxhp40xv5A=", 685338502),
         S.d("/57BlcXW174O1Zk5y9elAJHc0UiCwQ==", 41817324),
         var10,
         S.d(
            "TlJ2ozLOCB4ZvMN32AamaVS1x396utvGkt4ovDMfEqP2fgwUk/Mx7xDkMeSJrzoByJkwVpa667qctTykuF/41WALwDZjNB8M4amOp76z0iCzLq50vrEJh5T3585AeEEwWhRkN9+y",
            1008561075
         )
      );
      this.risingSpeed = var1.get(
         S.d("BWyv+YMOndGe7ydE8Shd3GhtjzA=", 36046230),
         S.d("BCqJHhln6Vy7onfjdI64hLdfpBk=", -1384407303),
         var11,
         S.d(
            "2PtV72grekTI/hRt2TruUV4JydAlqA7qYS6y+LFygfoswyTf5iUgoxE6zbuWIGj29zKYsJ64Bq9P0JjrTAVqpoprzaqhP/5S/+l6kL6QaUE2GeRN7CHnVqepiVmcQ973V2WtxXd/wXGCY6Gi",
            610413775
         ),
         0.1,
         2.0
      );
      var2.remove(S.d("aPutUfDDTkCNhsL+XEq8AUCHCOHqZ93QyiR7gr7VmqJpHZqX", 199364383));
      this.landingCounter = var1.get(
         S.d("Z/Ya6uBM3yJELvPkJAtuB2T3/LY=", -527107131),
         S.d("U2lATOU/eLSb0U1Y/7+hGhwt+LgBZ+O23p1iyCmNWJLn5+V9", -2031464767),
         true,
         S.d("1QvroZva+rdKAHeEeXZscaTcdXDV0zRGFLSRU/NvVRD6J6JwfXXZqfEf6OdAycBB9Yw1uxwxUeuXpgGJ+0EFnEx8N2bAMUyJ6PuRal30KS1SQRldoV6sMjXldqKls3+44po=", 497897249)
      );
      var2.remove(S.d("0CwI0SHM5MCCaIecFg6DTLkb", -399473484));
      this.maxTicks = var1.get(
         S.d("gbCwWJ1GMc7vyhU+TDjWamypHZE=", -1067680606),
         S.d("FDz5znqLKGFMT//KQecmK0UCDX7bqfPWxQTkOfAnMtA=", -997498228),
         300,
         S.d("y5qq64wfhvgjVtY1MXvF7bMpVPQqV7ME7peDKxFjm+cfeF/4uesef1zLrRb/v6dTERlbgBIVQ1Mc88t5jpY=", 727046082),
         1,
         300
      );
      this.releaseOnInteract = var1.get(
         S.d("d9aPF9DkZlIbqDCGnXYiR5fJf2E=", 1111325100),
         S.d("7RriBZfH/9j8ALJv7rhaB3+Cq+igBo4WkH/fAmL/0dIaOR6ADUQ=", 754355375),
         false,
         S.d("OTtQjKtYh2E71igZ2MVL2tzkDeP/DfkWcMm5+yfiu4GkeH6FWNLL2pbDK6EtmiLbc0qUlwMvZttaozSHvM+FNQkJkxuLJ7o6sU1mOWzF", 2122297475)
      );
      this.showProgress = var1.get(
         S.d("pmvFXaygkodJrl2E8pHRKOW/avE=", 66598435),
         S.d("U77+DBurhGMIrz42OPL/DVLdC7P4v8B2ex4=", 1346098662),
         true,
         S.d("+cM798Mc3v3nhXUA57puGOvl61S0VbZsGPTihWPf9kcBw19Rp+ZwRBUjHwkUBgey7DhY8BNjpeKoo2lOW42X3/8lzWw/ng==", -1179207201)
      );
      this.showDirection = var1.get(
         S.d("oZUWLLeHID6yWzheo3D6iJ4+r/w=", 34637484),
         S.d("UOCkmUi0o7WXWRevUrewB7wx5fJE237d4juNZfNU6vc3mKQptnYfVJI+okgCdDaC", -662662956),
         true,
         S.d("8PsUR2ZS6BtBdIKV7rAQ4jPPtItk7lovc72J5av2hiHtmCbaqwxiaairU3f2uC8FOPa1afdhlZCZYl9SyxlSRpKD7Uj77THChWgO0pEgCc0U2Q==", -486647318)
      );
      var1.getCategory(S.d("7KUGAzzpDAVWrtBhnxmSEoK54x0=", 1329724228)).remove(S.d("JJlsEeeQ1LZmmg==", -760896881));
      this.debug = Property.alwaysOff(S.d("coaFXO//+DPRhQ==", 1016237658));

      for (String var9 : new String[]{
         S.d("Lpw8jdG0poH3c2YUhqU70ek3Nn5bJj8cl8c=", -1811506902),
         S.d("18lp6TauktJGhDhBe5Y4MEOlnGtQ4AZW0ig=", -344434676),
         S.d("ZUJKq90ftZac6B2kI3WejxgJolnN7gW/B1M=", -852459748),
         S.d("08uCaZp/jo76w2gDWAojNJMdyyPRDmJY8geWf6Cf+OU=", 694441798),
         S.d("nh1O9ssYJvruPnSl1iNTtO23q80=", 51565706),
         S.d("AOlsCyZrFVpJM+fSbAH+JRk853Fm2B1aKmY=", 853379502)
      }) {
         var2.remove(var9);
      }

      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            f.this.onPacket(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public static void notePlacedBlock() {
      f var0 = instance;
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
      f var0 = instance;
      return var0 != null && var0.buffering();
   }

   private boolean buffering() {
      InboundPackets.Hold var1 = this.hold;
      return var1 != null && var1.isActive();
   }

   private void onPacket(Packet<?> var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && var2.theWorld != null) {
         if (this.buffering()) {
            this.captureKnockback(var1);
            if (this.debug.getBoolean() && !isPassthrough(var1) && !isTracked(var1)) {
               this.count(var1);
               if (var1 instanceof S08PacketPlayerPosLook) {
                  S08PacketPlayerPosLook var10 = (S08PacketPlayerPosLook)var1;
                  say(
                     String.format(
                        S.d(
                           "zxW9Ms6RLcrcArUobJ8n/FepyToxFTccCzTzJfgnVsKVwXwY/OXqZVC+/FuIzHq6rjek+WCvgw9KVVsTBHYtkMg02+0a+iLEj+RbN553BtFORu1ZeppAcfA2/lFoqR10MEyNvlAnhUynA4jzHt0csHBXCLChWR99Fa5IYhWR9+Ez/NUPAjMIxjkuR7kC9gSItRDnB+eQkgorrZWTz3IpoxIiSYb4cSGlKY3XFkWueIA7qdoNKJe5U5nk2ZotpPovqHrhcHRUKwXlxIugdtnsmEVyzI//JNhEtt9fPF6Bx/KOZf/lIXg=",
                           -1285284661
                        ),
                        this.bufferedTicks,
                        var10.getX(),
                        var10.getY(),
                        var10.getZ(),
                        j.transactionReplies() - this.startTransactionReplies,
                        j.keepAliveReplies() - this.startKeepAliveReplies
                     )
                  );
               }
            }
         } else if (this.enabled.getBoolean() && !Recovered_1h.handlesKnockback() && !s.isOn()) {
            if (var1 instanceof S08PacketPlayerPosLook) {
               this.ignoreNextKnockback = true;
            } else {
               boolean var3 = isSelfKnockback(var1);
               double var4 = var2.thePlayer.motionY;
               boolean var6 = var3 && this.risingHit(var2);
               if (var6) {
                  if (this.ignoreNextKnockback) {
                     this.ignoreNextKnockback = false;
                  } else {
                     this.bufferedTicks = 0;
                     this.knockbackX = 0.0;
                     this.knockbackZ = 0.0;
                     this.captureKnockback(var1);
                     boolean var7 = var2.thePlayer.isPotionActive(Potion.jump);
                     if ((!var6 || var7) && !this.voidAlongKnockback(var2)) {
                        if (this.debug.getBoolean()) {
                           say(
                              S.d("hWnWiPoqw8j5Qg==", 461317506)
                                 + (var6 ? S.d("f1a7lLbIkoSLskdcow6NOs4LI9C04QP+cZXgXUOg+jd2Fd2ybgnG5s8+", 2068871458) : "")
                                 + S.d("Uc8P+xrIlYdutkVNcC1PZkYKXfGmdBZO4DWBKPGxVOkdlCXoImcrRh01", -106099361)
                                 + this.voidDistance.getInt(6)
                                 + S.d("n780WokGsg+376VE+MdgHIZ7RNJy8UjnTV2S9MAei+j7gcQKn6WI3Zmo1cBuAi56LR34e08cX7df/XLzt8dWeGoKqC/8vCtt53T997Sd", 1071556613)
                           );
                        }
                     } else {
                        this.startedRising = var6;
                        this.heldCounts.clear();
                        this.startTransactionReplies = j.transactionReplies();
                        this.startKeepAliveReplies = j.keepAliveReplies();
                        InboundPackets.takeHandledWhileHeld();
                        if (this.debug.getBoolean()) {
                           this.count(var1);
                           String var8 = "";
                           if (var3) {
                              S12PacketEntityVelocity var9 = (S12PacketEntityVelocity)var1;
                              var8 = String.format(
                                 S.d(
                                    "WzuSdhiIxOcvz06x5m9jSC83Or2F0ucr9HWZq4gkRK25lI5LWDz6736LjkP9RJ2V4Kx6jJqZ+fJP08OWLOpwkhwLesXjTxd5L3Tz4JJIUdojNlZFJIwNq5riR34=",
                                    807990510
                                 ),
                                 Math.hypot(var9.getMotionX(), var9.getMotionZ()) / 8000.0,
                                 var9.getMotionY() / 8000.0
                              );
                           }

                           say(
                              var6
                                 ? String.format(
                                       S.d(
                                          "qgPgjyeR3U/QHkk09cI02urna22Xmuvdn6aMH4eVUxvYgvWiS/JeoyWasH5fg7QoelVPrmoeIXHzu9X+NUZupwm6fL/Oa+ouM/o8FuYT/XF8yzIYx+i/Eo1X5UBb8A+NwHS5ECvwB54WhCEPvmEBbVKYpYefXVXtqaquaGHHlAVpN+uDWYplX3rhrgsms4yVXiVntz9V",
                                          -1905178814
                                       ),
                                       var4 >= 0.0 ? S.d("fI5ozQ==", -1130800949) : S.d("juETGD4EhI8=", 115122626),
                                       Math.abs(var4)
                                    )
                                    + var8
                                 : S.d("c+oJQPAecs3EPOI0ZnG10hwWDFJw02ervUOi5CpKK+W6SQ==", 2002790698) + shortName(var1) + var8
                           );
                        }

                        this.hold = InboundPackets.hold(S.d("WUFfwj5cflGNZKUjt+/PlRJe1FUo5A==", -885168714), new InboundPackets.Rule() {
                           @Override
                           public boolean matches(Packet<?> var1) {
                              return !f.isPassthrough(var1) && !f.isTracked(var1);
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
      EntityPlayerSP var2 = var1.thePlayer;
      return this.risingBuffer.getBoolean() && var2 != null && !var2.onGround && (this.risingJump || var2.motionY > this.risingSpeed.getDouble(0.5));
   }

   private void updateRisingJump(EntityPlayerSP var1) {
      if (var1 != null && !var1.onGround && this.risingBuffer.getBoolean()) {
         if (var1.motionY > this.risingSpeed.getDouble(0.5)) {
            this.risingJump = true;
         }
      } else {
         this.risingJump = false;
      }
   }

   private void captureKnockback(Packet<?> var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var2 != null) {
         if (var1 instanceof S12PacketEntityVelocity && ((S12PacketEntityVelocity)var1).getEntityID() == var2.getEntityId()) {
            this.knockbackX = ((S12PacketEntityVelocity)var1).getMotionX() / 8000.0;
            this.knockbackZ = ((S12PacketEntityVelocity)var1).getMotionZ() / 8000.0;
         } else if (var1 instanceof S27PacketExplosion) {
            this.knockbackX = var2.motionX + ((S27PacketExplosion)var1).func_149149_c();
            this.knockbackZ = var2.motionZ + ((S27PacketExplosion)var1).func_149147_e();
         }
      }
   }

   private static boolean isSelfKnockback(Packet<?> var0) {
      if (!(var0 instanceof S12PacketEntityVelocity)) {
         return false;
      }

      S12PacketEntityVelocity var1 = (S12PacketEntityVelocity)var0;
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      return var2 != null
         && var1.getEntityID() == var2.getEntityId()
         && (var1.getMotionX() != 0 || var1.getMotionY() != 0 || var1.getMotionZ() != 0)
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START) {
         this.ignoreNextKnockback = false;
         if (this.buffering()) {
            if (var2.thePlayer != null && var2.theWorld != null && !var2.thePlayer.isDead) {
               this.bufferedTicks++;
               if (this.bufferedTicks >= this.maxTicks.getInt(300)) {
                  this.release(S.d("qMPOLN+M4i84dLQPHKjSRalj", 1425876481));
                  if (this.landingCounter.getBoolean() && var2.thePlayer.onGround) {
                     this.startCounter(var2);
                  }
               }
            } else {
               this.release(S.d("scz0u2zF9qwFa68ClAZzQ23OA/qadctXR9lePj73qEVUOEMX1GkRQFfIelZDm3BB", 375615090));
            }
         }
      } else {
         boolean var3 = this.enabled.getBoolean() && var2.thePlayer != null && var2.theWorld != null;
         this.notePlacing(var2);
         if (var3) {
            j.ensurePlaced();
            this.checkHook(var2);
         }

         this.updateRisingJump(var3 ? var2.thePlayer : null);
         if (this.buffering()) {
            if (!var3) {
               this.release(S.d("2DP+9tX+k9saX1YwRiSpUPMcT3pdfFwz", -729072459));
            } else if (var2.thePlayer.isInWater() || var2.thePlayer.isInLava()) {
               this.release(S.d("ckAKMPxfOkhKG9XaxHbHIgSUZO/0CFwq6kIPoV2+xtI=", -31660726));
            } else if (this.startedRising) {
               if (var2.thePlayer.onGround) {
                  if (this.voidAlongKnockback(var2)) {
                     this.startedRising = false;
                     if (this.debug.getBoolean()) {
                        Conditions.message(
                           S.d("/kfhNGDtKsE+bKLWJAjVCSlcVzMgmg==", -1254028626),
                           S.d(
                              "B+vQyAvk70MbEtNqgReDhoAdu6bAog+o0/ehsu42okBE5FwUavcWXkowsmmcEWd0rBIOz2zdN2M+r5gB13dSL9d63bnSCtTBOZGhknoVq55K+5108Xxt9I1p5ytvFj4wTPJM5rCAmxw=",
                              -280269024
                           )
                        );
                     }
                  } else {
                     this.release(S.d("D5kcdAFZHvBoS9Ww", 2139868470));
                     if (this.landingCounter.getBoolean()) {
                        this.startCounter(var2);
                     }
                  }
               }
            } else if (!this.voidAlongKnockback(var2)) {
               if (this.landingCounter.getBoolean() && !var2.thePlayer.onGround) {
                  if (!this.waitingToLand && this.debug.getBoolean()) {
                     Conditions.message(
                        S.d("S13Hzj3N3CPPBxu4EYIvCl+g1gmtqQ==", 2025289872),
                        S.d("vfD6+zM7Mh66Jv1Xom2K4xL1G38PbfJijwZ//N9sSiv98CO0799dXMdpfSLI8phigeFYPmW93NLMHbgzJwZ6a4CPbD+ljWpbD98XxOcWDkbaCtwl", 1202114189)
                     );
                  }

                  this.waitingToLand = true;
               } else {
                  this.release(
                     S.d("6KQMk09AQ9bilvKXJq7zPFbM6a44w/s1Vnrzb6t9", -596637483)
                        + this.voidDistance.getInt(6)
                        + S.d("hRNfR52lZKU9TF+nQy6StICUcpwjrK6DSVn72DwhKvIakpXo9TXqKE9czU9akA==", -754607846)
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
      f var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var1.thePlayer != null) {
         var0.startCounter(var1);
         if (var0.counterTicks >= 0) {
            var0.counterExternal = true;
         }
      }
   }

   private void startCounter(Minecraft var1) {
      this.counterExternal = false;
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.placing(var1)) {
         if (this.debug.getBoolean()) {
            Conditions.message(
               S.d("KgYMf4loYHgImsKRBmqbnhHdjMvOAg==", -898538528),
               S.d("2xf1H5Gt+EvGE4iYlf0EOwygiDSBseaNokXSC1njrHvXVKlWkdHbMf1kM+1cZU8R3KY8+dKjXKvKsJc8kYNMtZszuJxnj/hf", 1993291037)
            );
         }
      } else {
         double var3 = var2.motionX;
         double var5 = var2.motionZ;
         double var7 = Math.hypot(var3, var5);
         if (!(var7 < 0.05)) {
            this.counterDirX = var3 / var7;
            this.counterDirZ = var5 / var7;
            this.counterYaw = (float)Math.toDegrees(Math.atan2(this.counterDirX, -this.counterDirZ));
            this.counterFromX = var2.posX;
            this.counterFromZ = var2.posZ;
            this.counterStartSpeed = var7;
            this.counterJumped = false;
            this.counterSprinted = false;
            this.counterAfterFirst = 0.0;
            this.counterTicks = 0;
            if (this.debug.getBoolean()) {
               Conditions.message(
                  S.d("ftjoFPHcFPW7ZjhYjd6pJtVEtay/ag==", 1355693626),
                  String.format(
                     S.d(
                        "i3X7XMxvsbM5L2i/HxnonaylyXIp3vVqQNSz6q4QZLb0lSHTEBCdAD72LvJ0fAKN31/v/PP7gY/g96/UBM5xN/OhqJhO+hTAttACwskyDy5UFLySTvsKR1YF8pEqIaJGqzscW7AAfEyokUaC6azrEXAbGi4PiTwG8PUplw==",
                        -1197522338
                     ),
                     var7,
                     MathHelper.wrapAngleTo180_float(this.counterYaw - var2.rotationYaw)
                  )
               );
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         if (this.counterTicks >= 0) {
            EntityPlayerSP var3 = var2.thePlayer;
            double var4 = var3.motionX * this.counterDirX + var3.motionZ * this.counterDirZ;
            boolean var6 = Math.hypot(var3.posX - var3.prevPosX, var3.posZ - var3.prevPosZ) > 3.0;
            String var7 = !this.enabled.getBoolean() && !this.counterExternal
               ? S.d("Ooczrl5VPo+EgypSoRqy9EZyGiW6YRuJ", 2054744479)
               : (
                  !var3.isDead && !(var3.getHealth() <= 0.0F) && !var6
                     ? (
                        Claims.blocked(this, Claims.Resource.LOOK)
                           ? S.d("Ed7GaB+nLt6czM1U3ZDSffnaQNUtpLiGD2/Ip9ZtfSIWI8eGw01N8vrR6fVOm/P212Xo9ZOn", 650166144)
                           : (
                              this.placing(var2)
                                 ? S.d("WDkZjf+8UsPf4xkVQjBC3VaJ5+5Lt8zVSpI70ZRneEBrIL887c6CPp23Cpc=", -368317779)
                                 : (
                                    var4 <= 0.0
                                       ? S.d("PqpRR1LsShbsrvTAdlE640wGH5FIHSHLES03nISt", -1786267964)
                                       : (
                                          this.counterTicks > 0 && var3.onGround
                                             ? S.d("uV2Fq+wJDJVhnCg2", 1085056021)
                                             : (this.counterTicks >= 20 ? S.d("d/WgXpNaWuCzynyE4YjodqeqsyzXlUUhJLo=", -736979836) : null)
                                       )
                                 )
                           )
                     )
                     : S.d("cULB4Ia0dYgDdR7gVMj+R5VMLAko/1HtCx01Utbpi3ToYJ5W+iG/9JkWXYv7Js3UjvnHB+cz3gfEUM5dmsBNASnr", -1150931307)
               );
            if (var7 != null) {
               if (this.debug.getBoolean()) {
                  double var8 = (var3.posX - this.counterFromX) * this.counterDirX + (var3.posZ - this.counterFromZ) * this.counterDirZ;
                  Conditions.message(
                     S.d("PKgXzZDAYEwpLOgNzj/oaFo5hqxMhA==", -217449299),
                     String.format(
                        S.d(
                           "Z/9N5/gE1P33sedo5lZ8neZ6+9XDM+9K6VkAd8pVBQ0uQt/LVCpQGDhTsPPCQmvmbAQNB5xGqVT7T+cMQthBm2dE5I3XCXc3497uEhUzdbUZAH9C4vCZ0EP1zaWe77ycTogz/69RUD5LZC4xKhLMalbwprpyBZ87BCc1fqqr3aJBVEdE3ONvzXFjPZJbLwNond1y+W/OjFWxpCRhnmUWeTNO2pZ8OstSTu9j5lBkhQ/IjLfgRyZcYybBTiZJVO3TdYZ8fptAMMKkvKDSIw55neCFiFMRaJ4ovIPIoOD55DR0sRRkbtrYYLvPL6RbHYQ0",
                           -508554344
                        ),
                        this.counterTicks,
                        var7,
                        var8,
                        this.counterJumped ? S.d("TdEMcH66BxTRtiQT", 961958685) : S.d("s95P7vuotVyL4iEBI9jT9rHw0RYHdg==", -963656403),
                        this.counterSprinted
                           ? S.d("4fQPO2FIK+HEKqC/uT5iuFx3", -2039171435)
                           : S.d("v6r4bru/sDIdcI2adaCaJ4Kzr2g5XplaNOMbWFgS6k7WJw==", -238691140),
                        this.counterAfterFirst,
                        Math.max(0.0, (this.counterStartSpeed - 0.2 - 0.1274) * 0.546)
                     )
                  );
               }

               this.counterTicks = -1;
            } else {
               RotationManager.get().aim(this, 70, this.counterYaw, var3.rotationPitch, true);
               this.counterForward = true;
               this.counterJump = this.counterTicks == 0;
               this.counterTicks++;
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTickEnd(TickEvent.PlayerTickEvent var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var1.phase == TickEvent.Phase.END && var1.player == var2) {
         if (this.counterJump) {
            this.counterJumped = !var2.onGround;
            this.counterSprinted = var2.isSprinting();
            this.counterAfterFirst = var2.motionX * this.counterDirX + var2.motionZ * this.counterDirZ;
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
      if (var1.thePlayer != null && var1.gameSettings.keyBindUseItem.isKeyDown()) {
         ItemStack var2 = var1.thePlayer.getHeldItem();
         if (var2 != null && var2.getItem() instanceof ItemBlock) {
            this.lastPlaceTick = this.clientTicks;
         }
      }
   }

   private static boolean canSprint(EntityPlayerSP var0) {
      return (var0.getFoodStats().getFoodLevel() > 6 || var0.capabilities.allowFlying)
         && !var0.isUsingItem()
         && !var0.isSneaking()
         && !var0.isPotionActive(Potion.blindness);
   }

   private void sprintForCounter() {
      EntityPlayerSP var1 = Minecraft.getMinecraft().thePlayer;
      if (var1 != null && !var1.isSprinting() && canSprint(var1)) {
         var1.setSprinting(true);
      }
   }

   public static void adjustInput(MovementInput var0) {
      f var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.moveForward = 1.0F;
         var0.moveStrafe = 0.0F;
         var0.sneak = false;
         if (var1.counterJump) {
            var0.jump = true;
         }
      }
   }

   public static void adjustMovement(EntityPlayerSP var0) {
      f var1 = instance;
      if (var1 != null && var1.counterForward && RotationManager.get().isOwner(var1)) {
         var1.sprintForCounter();
         var0.moveForward = 1.0F;
         var0.moveStrafing = 0.0F;
         if (var1.counterJump) {
            var0.setJumping(true);
         }
      }
   }

   private void checkHook(Minecraft var1) {
      if (!var1.isSingleplayer()) {
         long var2 = InboundPackets.interceptedCount();
         this.silentTicks = var2 == this.lastIntercepted ? this.silentTicks + 1 : 0;
         this.lastIntercepted = var2;
         if (this.silentTicks == 100 && !this.hookWarned) {
            this.hookWarned = true;
            Conditions.message(
               S.d("aelNsRfNZHqwcSPXqLbjEWAtIEEUkw==", 2057661506),
               S.d(
                  "6qoJZqYhKLUhQYlTnUrgkU7g1Vk1ymsGFl7dFWWlPUzDc7yyHxwTnHJpGyvoN0Mn3BYmWG3QHDY6s5yxtx6AR8/RL4skb/6VQK07YCx4SzIfKoEFjZZWaM/K4+1ln5SrLEfcx8pyTxwcKQ3wrYoFCHdg+5KQ//nwaFU3ZIELOmHsnwvu5355rG4okYtGVVd8S8t23QEYWj11tk9ODkk1ci8zfsNDs2rdYasWoJisDPDdWIMrhzEzfnkL5s0LZE6E5Zct6v5n60ZdF2YGVpnBres8+1yJMYU64S7nL4wsNvzB32KZE+7XhO/rRMwbkGmdMRBTlkPj2mZtCoS6AxsanRsKLZPwCQbsSzHGls8cV+z09RE8GM/OkpaMSBk6s8F1b+JG4w==",
                  -1521638376
               )
            );
         }
      }
   }

   public static boolean isCountering() {
      f var0 = instance;
      return var0 != null && var0.counterTicks >= 0;
   }

   public static void onInteract() {
      f var0 = instance;
      if (var0 != null && var0.releaseOnInteract.getBoolean() && var0.buffering()) {
         var0.release(S.d("0qlNy6IwyQCb+b+HcINVxQ==", 1145784834));
      }
   }

   public static void onAttackClick() {
      f var0 = instance;
      if (var0 != null && var0.counterTicks >= 0) {
         var0.counterTicks = -1;
         var0.counterForward = false;
         var0.counterJump = false;
         if (var0.debug.getBoolean()) {
            Conditions.message(
               S.d("oDbTzPx8wMrQexJuC84/1pUCRqLjYg==", 208636016),
               S.d("dr1IfjBCHJnLoEC4zFrWJLlgyyWtlGojjGowlYrOz3sbuQBJBDgxmQ7AreN6cxIVcBQpbS2AKRG47A==", -65738466)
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
               var4.append(var4.length() == 0 ? "" : S.d("YDmq7w==", -1973772425)).append((String)var7.getKey()).append('x').append(var7.getValue());
            }

            Conditions.message(
               S.d("ZR5hExkBt9FiVJ1xkTtOtUDB6UQWVw==", -1989565173),
               S.d("EPbOYit+XSDld3NN8Fm7f4ucPkXm9NWBav9bNCWSRDG6oHAdjMM=", 1491844114)
                  + var3
                  + S.d("F2g133eUrVhINQ==", -1182937720)
                  + var1
                  + S.d("zN6Zv9roZTJlipXgi0Vyyg==", -115360714)
                  + var5
                  + (var5 > 0 ? S.d("TBSsLA==", -1461962606) + var4 : "")
            );
            int var10 = j.transactionReplies() - this.startTransactionReplies;
            int var11 = j.keepAliveReplies() - this.startKeepAliveReplies;
            Integer var8 = this.heldCounts.get(S.d("CQnr1R7w", 962344419));
            String var9 = InboundPackets.takeHandledWhileHeld();
            Conditions.message(
               S.d("ltxebTChpQAMp/Zy23AdltcLhSCP5w==", -340604924),
               S.d("LXBD2QMS0dUbv6TYTAJOJ378tE3YYoLlCCh39JxUTiqsR7z6SJs=", 1304174430)
                  + var10
                  + S.d("4kRR41ngM08xDQpWjJYLgOAJHeSEVRxvR/GT1BbRQpFJx9f7wRYtVyMOBiBlOCbBUefpNA==", -210153507)
                  + var11
                  + S.d("GjIFFCPiEoSELg7EOeCAko9qdHo1+jV4dFkq8Q==", 1613696785)
                  + (
                     var10 > 0 && var8 != null
                        ? S.d(
                           "8hflIQFD6I546Eg3NU4zYogn5MVO6msncM4VS0vts5NxJV1uz0m2wu+CVEV8U3SGekXLjYruUh+bVfog5NcPE5G5STV+hkGPfTEzA81lZ9iS+8KGlbxL8D9+2bIRevjcqfX0sZDFlWQ=",
                           189851005
                        )
                        : ""
                  )
                  + (var9.isEmpty() ? "" : S.d("+Q7oH13c8KHDdEEKISS5RMIO26Phy4agQj4dp4rDBujbxkQIAs4BnnnSVLCkJWkgFBD043UHRKQ=", 860178878) + var9)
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
      int var2 = var1.indexOf(S.d("yYBNEOAawghYnEjx", -100676252));
      return var2 > 0 ? var1.substring(0, var2) : var1;
   }

   private static void say(final String var0) {
      Minecraft.getMinecraft().addScheduledTask(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("esmGkO+LmmFi/kQooc8/fdVz0jUrtg==", 95769510), var0);
         }
      });
   }

   private boolean voidAlongKnockback(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      if (var2 != null && var1.theWorld != null) {
         try {
            double var3 = var2.posX;
            double var5 = var2.posZ;
            int var7 = MathHelper.floor_double(var2.getEntityBoundingBox().minY);
            double var8 = this.knockbackX;
            double var10 = this.knockbackZ;
            double var12 = Math.hypot(var8, var10);
            if (var12 < 1.0E-4) {
               return isVoidColumn(var1, MathHelper.floor_double(var3), MathHelper.floor_double(var5), var7);
            }

            var8 /= var12;
            var10 /= var12;
            double var14 = this.voidDistance.getInt(6);

            for (double var16 = 0.0; var16 <= var14; var16 += 0.5) {
               if (isVoidColumn(var1, MathHelper.floor_double(var3 + var8 * var16), MathHelper.floor_double(var5 + var10 * var16), var7)) {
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
         if (var0.theWorld.getBlockState(new BlockPos(var1, var4, var2)).getBlock().getMaterial() != Material.air) {
            return false;
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.thePlayer != null && var2.currentScreen == null && !var2.gameSettings.showDebugInfo) {
         if (this.buffering()) {
            ScaledResolution var3 = var1.resolution;
            double var4 = var3.getScaledWidth() / 2.0;
            double var6 = var3.getScaledHeight() / 2.0;
            if (this.showProgress.getBoolean()) {
               ProgressBar.draw(
                  var3,
                  S.d("s+XoMGlIiHxC+jwmvBk=", -2142529039) + this.bufferedTicks + S.d("NxQ=", 37440561),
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
