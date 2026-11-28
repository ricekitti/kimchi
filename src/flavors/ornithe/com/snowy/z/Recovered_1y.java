package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_74087615;
import net.minecraft.unmapped.C_79370641;
import net.minecraft.unmapped.C_80147496;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_24654288.C_25850426;

public final class Recovered_1y {
   public static final String CAT = S.d("C8iw/BHBHgMefwAVEHFH1PZK", 469642797);
   private static final String NAME = S.d("vQkLuCeVZN5kbfUzKN7ph5nr1mQ=", -1648667117);
   private static final String REPORT = S.d("oVfclNIkqKpv3AP8Lyl1OVlo1mc0osSi2D0=", -42723606);
   private static Recovered_1y instance;
   private final Property enabled;
   private final Property repeats;
   private final Property delay;
   private Recovered_1y.Step step = Recovered_1y.Step.IDLE;
   private C_42232651 target;
   private String targetName = "";
   private String reason = "";
   private int left;
   private int sent;
   private long nextAt;
   private long giveUpAt;
   private Object world;

   public Recovered_1y(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("tTVS3ulMJECxMMLU2oFVlznk", -634625380),
         S.d("pYUUMoXqhFR0eXmSmTA=", -774711414),
         false,
         S.d(
            "3FVs2mCyaDO9VHMmnFjJaQbTwdZoJlbLxuR1f1RXzk5L8q7rgp+TRr+DwaKbMl5/MNu23HW/4dMdMDhYyfPPp6bFpXmcfLDXFUxy0Nb5/frgf/1Qqn87akzUdRqszFNIrR1m4JWJm/63WdbEIbyZcI3nSvm6cCQ+GyKXdQ==",
            195810632
         )
      );
      this.repeats = var1.get(
         S.d("S3bhVB2GV9mAgZEDsZYT+6HW", 2009822037),
         S.d("Hr9POrmQip0+RfxaaRM=", -862599639),
         50,
         S.d("Pa/Tn2BZLyCGBZN8E4jKY16guSnY5JyEeiX+lvj/87RpZ7nPvqc/tCG7EhLnaPLJqP8sSw==", 924184868),
         1,
         300
      );
      this.delay = var1.get(
         S.d("B0TQ2jlwWLIF/I1yA6F30bwN", 97075479),
         S.d("WSzBZ/MoHYHKvA==", 2068107317),
         600,
         S.d("QeasCaKj5vL01OVBRghV1Aj7SK3dYVwxiXDEvfctmCoOUt8muC5Sr5bXvGCoAKtOGdo=", -1595504153),
         150,
         3000
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property repeatsProp() {
      return this.repeats;
   }

   public Property delayProp() {
      return this.delay;
   }

   public static void onClick(C_12356698 var0) {
      Recovered_1y var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.enabled.getBoolean() && var0 != null && var0.m_66326040() && var2.f_28396371.f_25936683 instanceof C_04419417) {
         String var3 = clean(var0.m_96527510().m_33380262());
         if (var1.step == Recovered_1y.Step.IDLE && S.d("sTuUuK4YNTE11Y86R65vGDM6c4CUJu6kqWE=", 1863701721).equalsIgnoreCase(var3)) {
            String var4 = clean(((C_04419417)var2.f_28396371.f_25936683).m_95200425().m_33641726().m_30058393());
            C_42232651 var5 = find(var2, var4);
            if (var5 == null) {
               Conditions.message(
                  S.d("8gbCE8oJ4X5PoL710jntxpZr4wk=", -1928910044),
                  S.d(
                     "rig2vigdqPCFHpMw3AWfWA4qDrmW6bZYccZbDYLrr9laBJVLqYttybbR7If7RV0Vz25BXAoTXuu1jQOLR+/kLMwayUBSbXP178PfOGHO0e+nVEuFQcOsWW31pM72oQ==",
                     -976986087
                  )
               );
            } else {
               var1.target = var5;
               var1.targetName = var5.m_98997855();
               var1.world = var2.f_26407825;
               var1.step = Recovered_1y.Step.PICK;
               var1.giveUpAt = System.currentTimeMillis() + 30000L;
            }
         } else {
            if (var1.step == Recovered_1y.Step.PICK && isReason(var0.m_96527510())) {
               var1.reason = var3;
               var1.left = var1.repeats.getInt(50);
               var1.sent = 1;
               var1.step = Recovered_1y.Step.REOPEN;
               var1.nextAt = System.currentTimeMillis() + var1.delay.getInt(600);
               var1.giveUpAt = var1.nextAt + 5000L;
               Conditions.message(
                  S.d("A7cQRioRrOUCbgAQuCnfxYBTqMM=", 1370182980),
                  S.d("Y03VjBVaiT156h2xi4MwoMAEpDBVlVMj", 350732508)
                     + var1.targetName
                     + S.d("rdFTERDeqyFKfaDP+nc=", 1275722110)
                     + var3
                     + S.d("hNFUEN4mYve82ZQb2ooFgp/7cUYdad+/YtYg7B4t3vqOiE91piPIAnpEs7oGSL1+dRCoPtA+IY6nxA==", 89788061)
               );
            }
         }
      }
   }

   private static boolean isReason(C_88708284 var0) {
      C_74087615 var1 = var0.m_26390291();
      if (var1 != null && var1.m_14958915(S.d("Q6eG5kNvrJJ7WopZ7ps=", 982786987), 10)) {
         C_79370641 var2 = var1.m_81819352(S.d("T+kihRPpNK0PnXTMweQ=", -992022281)).m_95654166(S.d("F5Jddnt7TRI=", -749500208), 8);

         for (int var3 = 0; var3 < var2.m_89439680(); var3++) {
            if (clean(var2.m_13831592(var3)).toLowerCase().contains(S.d("QQAjKCYg+NHuNLEV/JYpqIRS0DngNh7W3FMjedeC", 430103689))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static C_42232651 find(Minecraft var0, String var1) {
      for (C_40996800 var3 : var0.f_26407825.f_51003174) {
         if (var3 != var0.f_28396371
            && !var1.isEmpty()
            && (var1.equalsIgnoreCase(var3.m_98997855()) || var1.toLowerCase().contains(var3.m_98997855().toLowerCase()))) {
            return var3;
         }
      }

      return var0.f_30642501;
   }

   private boolean lookingAt(Minecraft var1) {
      C_24654288 var2 = var1.f_81460813;
      return var2 != null && var2.f_92820457 == C_25850426.f_19478796 && var2.f_38514196 == this.target || var1.f_30642501 == this.target;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != Recovered_1y.Step.IDLE) {
         Minecraft var2 = Minecraft.m_20213497();
         long var3 = System.currentTimeMillis();
         if (!this.enabled.getBoolean() || var2.f_28396371 == null || var2.f_26407825 != this.world || this.target == null || this.target.f_42219270) {
            this.stop(null);
         } else if (this.step == Recovered_1y.Step.PICK) {
            if (var3 > this.giveUpAt) {
               this.stop(null);
            }
         } else if (!this.lookingAt(var2)) {
            this.stop(
               S.d("WtwHhsGkov7QCfRPzkXYwBNvbQR9ehMpL+xhqjtOL32wt92QnaHHZstzbpsVj2opJrL90rkCl3Yk0eNqUD8=", -1801413555)
                  + this.targetName
                  + S.d("JZhCnA==", -1292364538)
                  + this.sent
                  + S.d("Qk8wC+Dk9dhN9n4Cn/Phb/Z4aBMQzA==", -60763198)
            );
         } else if (var3 > this.giveUpAt) {
            this.stop(
               S.d("985jlK1EXXBQ2xHIDzNldmfHYxLOwBAU1Qxle7BTOaMW01VoskY3sfK/b8Kr4Sr/BRKEKyYtfWHN15QsRhFUYWhJSr5R9bT9iPz/GyOY3CICih/o9A3ba31R08w=", -201523862)
                  + this.sent
                  + S.d("KBI=", 1532207652)
            );
         } else if (var3 >= this.nextAt) {
            if (this.step == Recovered_1y.Step.REOPEN) {
               if (var2.f_70816363 != null) {
                  var2.f_28396371.m_13107648();
               }

               C_24654288 var10 = new C_24654288(this.target, this.target.m_22446477().m_88858529(0.0, this.target.f_80245663 / 2.0, 0.0));
               var2.f_17639899.m_71565527(var2.f_28396371, this.target, var10);
               var2.f_17639899.m_00790586(var2.f_28396371, this.target);
               this.next(Recovered_1y.Step.REPORT, var3);
            } else if (var2.f_70816363 instanceof C_80147496 && var2.f_28396371.f_25936683 instanceof C_04419417) {
               C_04419417 var5 = (C_04419417)var2.f_28396371.f_25936683;
               C_43616774 var6 = var5.m_95200425();
               String var7 = this.step == Recovered_1y.Step.REPORT ? S.d("oh+xvx41QVfkjFE6+WItbHn2moWzsLpp8fU=", -790545751) : this.reason;

               for (int var8 = 0; var8 < var6.m_54518913(); var8++) {
                  C_88708284 var9 = var6.m_87969967(var8);
                  if (var9 != null && var7.equalsIgnoreCase(clean(var9.m_33380262())) && (this.step != Recovered_1y.Step.REASON || isReason(var9))) {
                     var2.f_17639899.m_01117962(var5.f_66294390, var8, 0, 0, var2.f_28396371);
                     if (this.step == Recovered_1y.Step.REPORT) {
                        this.next(Recovered_1y.Step.REASON, var3);
                        return;
                     } else {
                        this.sent++;
                        this.left--;
                        if (this.left <= 0) {
                           this.stop(
                              S.d("mNJczkOrk4bAySy1JIV2vHK6YR6CNA==", -1058001762)
                                 + this.targetName
                                 + S.d("7Stwq4TQNg42Bw==", -1285047715)
                                 + this.reason
                                 + S.d("Ezs=", 1145135156)
                                 + this.sent
                                 + S.d("FI3icCCLKRV+ffxT1Ns=", 455745076)
                           );
                           return;
                        } else {
                           this.next(Recovered_1y.Step.REOPEN, var3);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void next(Recovered_1y.Step var1, long var2) {
      this.step = var1;
      this.nextAt = var2 + this.delay.getInt(600);
      this.giveUpAt = this.nextAt + 5000L;
   }

   private void stop(String var1) {
      this.step = Recovered_1y.Step.IDLE;
      this.target = null;
      if (var1 != null) {
         Conditions.message(S.d("Iqz0VPAfhiAkdbnV0G4eB6oB7kg=", -1170281161), var1);
      }
   }

   private static String clean(String var0) {
      String var1 = C_49122968.m_43649046(var0);
      return var1 == null ? "" : var1.trim();
   }

   private enum Step {
      IDLE,
      PICK,
      REOPEN,
      REPORT,
      REASON;
   }
}
