package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_11134548;
import net.minecraft.unmapped.C_13860305;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_21479319;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_26036426;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_31847740;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_89634238;
import net.minecraft.unmapped.C_20099658.C_12465969;

public final class Recovered_2x {
   public static final String CAT = S.d("YwwtqANL", -1345837426);
   private static final String NAME = S.d("deS964F1", -632109373);
   public static final String INSTANT = S.d("Mu7kOcL1yM/BJ7kIs4o=", 850214695);
   public static final String VEHICLE = S.d("FdW7UcN08O5w0J5kh1k=", -236643647);
   public static final String BOAT = S.d("RNhK+6jI8//YjqLo8FwYP6o9", 1491327538);
   public static final String BLOCK_UNDER = S.d("lC+L0XHq8gNySxYho0TMzaPNZDwUgA==", -1559199311);
   public static final String KNOCKBACK = S.d("GNg/HCGndvDsl0YdSinu8k0Q", 1207414200);
   public static final String EXPLOSION = S.d("rC/5seJIBc5m0g1LLT39597Y", 1466032351);
   public static final String HURT = S.d("NNk7aqCkxc8=", 1696282315);
   public static final String TELEPORT = S.d("Vd465GkAOF98Tz1BSb8OfA==", -644873531);
   public static final String POTION_END = S.d("UJVwNqsb92U7EjGt5UlK7ehbxio=", -2105780581);
   private static final String[] MODES = new String[]{
      S.d("PkGmnSsLxf7xB19i0Z4=", -1370336955),
      S.d("Zn8YNmX1J0l7N0OJT7o=", -713330688),
      S.d("NAQeZH+jG8RIBVQ0UeU96eIf", 1383595710),
      S.d("Od4x2p5gER5Pbnsjl8+E5DPb9Pf0mA==", 773660092),
      S.d("Dsjwvf9N+maaT4CKf4qeyRJN", 1443866601),
      S.d("1YFXIDiBPYZn1lDdMIQtjS3o", 853641603),
      S.d("tAPk/Q4Hz/A=", 416966752),
      S.d("3FhGkFgnT99gFukz+Cr+BQ==", -1359094606),
      S.d("WOFbHROQ5a5nEHhsQhllN0XPEkk=", 518959153)
   };
   private static Recovered_2x instance;
   private final Property enabled;
   private final Property mode;
   private final Property speed;
   private final Property verticalSpeed;
   private final Property holdKeepAlives;
   private final Property maxHold;
   private final Property stopOnSetback;
   private final Property stealth;
   private boolean wasEnabled;
   private boolean armed;
   private volatile boolean active;
   private volatile boolean triggered;
   private volatile boolean setbackSeen;
   private volatile InboundPackets.Hold hold;
   private int heldTicks;
   private int[] armBlock;
   private double flyX;
   private double flyY;
   private double flyZ;
   private double startX;
   private double startY;
   private double startZ;

   public Recovered_2x(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("gTVcjagj", 1497010182),
         S.d("Ot0X0izKvdQy/SZ/cUg=", -530188418),
         false,
         S.d(
            "j5LXZ5fkYLs51UAewQfqG8ALSU2hQJg+UuJoRAp9+pD6L7Z2IBNIWsyNZIduVF92yx/eHxuvrjyJugeKgBGpz9OFbXXDudoRKX/WKvk2y+mnM9lMjD/QGZdUPsB/4rVS+D3iULTQdTgwtIJKoykMYdWfdLRO+q9AB6tIlFkau5Bd0TDRvM9V0T9S8FAzkJfc7clghrqUCKMTcKCcg4z/KV2hE5JjBI2hHCHFZLgJt7QY+eK5g7yFxCx6QPujYzk88Q0lRUGsdnkZC0qDq/PVcglBbh5SaLhlO2HlUi+iCklDHlbF4dr74VEy",
            -478837273
         )
      );
      this.mode = var1.get(
         S.d("HhTZUskQ", 1812563944),
         S.d("FiZ3tDDu/5KyiqPneLQ=", 2051651141),
         S.d("Le9jKKRWDgfu83bKbqI=", -732949958),
         S.d(
            "yxP3mHH/PQ2b8cDmmV5EP1pWSY1GC4nUbwX+oAp3Makp0TS262JZOL9f+fVhjWKQ/hqNyh5Zy+jnsEwdDXUq1LALAYSZ96WzpyxzQNSQMva4a3h0Zu7qzypRv84kUS7eQMicyRE0inONYwtk+wLWC+lraTSSCdSRo7rDsM4b24BDwFj8vNBGWKDbCXDODlJVyfz85JKugKYEwxT6Cn6ZKlmRdLeHUgbKq8EW7qzD8h1V3leLKHDW3qySD3JODOhHyQzM2hL64UIcbWpY02g9SZgxoUz66lST6OWRd+1QP+q+OyD4cKIL50uiz9NDb2lmYbzxVBKBj/w=",
            1177686795
         ),
         MODES
      );
      this.speed = var1.get(
         S.d("EBV/lPEW", -1552853307),
         S.d("ttJ4HxrdszQMWA==", 277526783),
         1.0,
         S.d("FFxCzGuzGjktLN/ZJgnp/xGWNcJ++aDt9q/gWbdm3bxW/M71rTIJpSyuHVvy/2raUNDk12DOvKJ9WoU3z/4=", -1718067328),
         0.25,
         5.0
      );
      this.verticalSpeed = var1.get(
         S.d("CTUobZGL", -640260878),
         S.d("1PT+un+BulFMTySuZeSL0qezU4QpiDB4oAMS8w==", -1241295510),
         0.6,
         S.d("5smHJnRBMH8b1qdk6SEcEIVK5jQ6Z5e+b/PvPAmP4qmp0KFRt7QrgNDkbgu0cHK9uR/Zlm/QeuQhv/Y+dPxt+ZoDuRxdQrrjOiRgFdzvd7kgAILa", -1835314969),
         0.1,
         3.0
      );
      this.holdKeepAlives = var1.get(
         S.d("+HOpkaXj", 1162078885),
         S.d("24BiE49jGGAHhIc8bBll7KY6tpIoQTnA2h9nNqIQ63s=", -783705596),
         false,
         S.d(
            "x1YHL4xSkuT8vplHnSVfbVZAZtIpkV94JrG6i4y4a6V683uor7Qc2tbF3W3jaK874PvBYC4LWL9rsbEfrMQAjIDC3SuVsxMiM7TztAcCHCFYgFPjZWutBYX1N+szilPI+DGqqBW33ga93BuIsqZWDaK2uyauDamjgZRL9MSF5uI117aXNz46kZWLN7SS387tbp3jDk7rZ2J2RA7AbQM05FW2R7qW7N4v4QabdTqQcC081D85vxnGpw==",
            688651895
         )
      );
      this.maxHold = var1.get(
         S.d("4uPsXyXf", 2118283603),
         S.d("awhuZvvCpNJi9dTgT2phkw==", 488687757),
         100,
         S.d(
            "2359yvgWjgwpDfMFNDCFjZdPCExro5y10mEgH7kf64mAuyzba2VQfPrilePcF0DScwxt902c4mzpxEX4+WY9DyrdZfZuafrpdsdfUIIp9XhpkaWnhlqAxybGX8MwsM3elw3PBCnlnVlpPtDQ6qe3CZiBBFnO2NQRpaVMdkJf",
            -333546351
         ),
         20,
         200
      );
      this.stopOnSetback = var1.get(
         S.d("6AMfIJeZ", 1640258359),
         S.d("ptDKM5sBNbeuqsxwB+yBmoWrF5vM+V7NJ6GgdzpJ", -1717583460),
         true,
         S.d(
            "Usqx0S+XUQ1LXkWSKXvWC/f2AvFpdXZwYy02P79jgZTbjwr3HZH/DEaQCOg90zq/8+gZzFB93do073YZdPH9y5bfAb4OwrUYHMwJFvxRL5MZbhrHHFeXe3WS71723E0veTJly50MGJyrX5HCB4A08S1fZx8MpXY/lY1NjHgB9yVuTNnD+KTEicrQHdg=",
            -1318176652
         )
      );
      this.stealth = var1.get(
         S.d("cgS0VIAE", -1656123831),
         S.d("LC6/IXL6CnRqNh9xTnxFN3WpZYPsf7i8t4nSyQ==", -703652859),
         false,
         S.d(
            "FcrdWzwevT3q61Kaxj7Q/u4BU8+OkIxUo8pI7ePwFW8E6amPiyAnFVzrmKiCJyxsLjQDMBonhmizRAmfMEW4Uvucr74nyqSB68+IEmbApEd9HRBSfOgMjlDOWulM/dO2+g5Qmt4avjgpjXSSH89J8TnhmJOdbKRdgMi6gpkwP+xw4JdvDytVTdPTVx3QQH+4PG9xcquHVxP6OwV67Te5dC84R72dirZG6KGCa7zFxUwYX1POgrWzBFpzGH4MCbDoJu6LUo7Hw+cYboh3iBt+O1XjtCnNSbe0bJvByts9rtzbO/lV1+hnd2lj5oF/yoYDwNn1ZU6FsfmUPMxErCjbga7KJMcyrpxudx+O4a6CWORy5Y61A99zXegdXF0bUHNcaS4so9WKi4ySdjuEv6kMr39CeG/t3Jc8KtcsOJQ/5O3JWmGztVX4rN6m3ltYA/S76QDpq7JI5pI28PUQS9KqtaRKPCPDF8LBWv2c2/lW24t/2mlLnIQFqtkoHJc=",
            -876030041
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_2x.this.onPacketReceive(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property verticalSpeedProp() {
      return this.verticalSpeed;
   }

   public Property holdKeepAlivesProp() {
      return this.holdKeepAlives;
   }

   public Property maxHoldProp() {
      return this.maxHold;
   }

   public Property stopOnSetbackProp() {
      return this.stopOnSetback;
   }

   public Property stealthProp() {
      return this.stealth;
   }

   private static boolean inWorld(Minecraft var0) {
      return var0.f_28396371 != null && var0.f_26407825 != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            if (var3) {
               this.onEnable(var2);
            } else {
               this.onDisable(var2);
            }
         }

         if (this.active) {
            if (!inWorld(var2) || var2.f_28396371.f_42219270) {
               this.stop(var2, S.d("ud9YZN6XhbXIcrq2voyto7fdJ1mOsBx/MH+Mtw==", -1293972246));
               return;
            }

            if (this.setbackSeen) {
               Conditions.message(
                  S.d("j2ZihJ8u", 258463473),
                  S.d("PnSiVBXTBseD8rEmOzEan+yApzkMvtomW5sTiG5IhoMvCtRR8B0PaBRxVAqeBbhT4L1zBPnz4kDlKRRxoXcypcpmRP9544PKpYaXPpw8iWOL325WYKqqNMN7C9M=", 574903020)
                     + this.mode.getString()
                     + S.d("dK0=", -1251539004)
               );
               if (this.stopOnSetback.getBoolean()) {
                  this.stop(var2, S.d("ye8C/vSLzN3eidtVvrg=", 636887327));
                  return;
               }

               this.setbackSeen = false;
            }

            if (++this.heldTicks >= this.maxHold.getInt(100)) {
               this.stop(var2, S.d("v+sSIw0M3/HZrQvaWEGMag==", -417895852));
               return;
            }
         } else if (this.armed && inWorld(var2) && (this.triggered || this.armTriggerMet(var2))) {
            this.startFlight(var2);
         }
      }
   }

   private void onEnable(Minecraft var1) {
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      if (inWorld(var1)) {
         if (S.d("sgcxBa7W6t2mXBVVbFo=", 1714140301).equals(this.mode.getString())) {
            this.startFlight(var1);
         } else {
            this.armed = true;
            if (S.d("Gh5ngOxFxBhOBjhQhKbxxFG5PpeQRg==", -1480467018).equals(this.mode.getString())) {
               C_57778754 var2 = var1.f_28396371;
               this.armBlock = new int[]{
                  C_45510667.m_80489169(var2.f_78826675), C_45510667.m_80489169(var2.f_31030949 - 0.5), C_45510667.m_80489169(var2.f_97691941)
               };
            }

            Conditions.message(
               S.d("BY3P6ZMU", -240198048),
               S.d("kT/75J5zN4KmAiABmGIqSXB3xW4=", 1987959159) + this.mode.getString() + S.d("vC5qWrtMkLs=", 1927250757) + this.hint(this.mode.getString())
            );
         }
      }
   }

   private void onDisable(Minecraft var1) {
      if (this.active) {
         this.stop(var1, S.d("AE8AFMBP6jZtb1DKdRNw8Q==", 181375762));
      }

      this.armed = false;
   }

   private String hint(String var1) {
      if (S.d("QGno05cgwn/Y/9ncQfI=", 205788641).equals(var1)) {
         return S.d("OPIY1I6cBgWbhCINv/hlvVtMw/Vtr+AiK7bxp5sj0WWaD9gRvMF83fnSbzRQytzLAhICaoXC31p5T5DoLk8vo5P9GB2hoIP1O1c=", -1373109489);
      } else if (S.d("kmUoG0cdRKICV/D/qOM2g3yt", 844138638).equals(var1)) {
         return S.d(
            "t3TitX36nw1M44aTZfaHupcpZc+isy/XZKdqAJvkHZrIaynM/E2r21m66vYhYeBqUmXrE9ERR63uh78kyffiRmRFqn2veJ11Ke9kpxHzXcSnZSYhHZi1yYgZdu9ly1s4yZr8sE1RFmjOJeXLUULL4RMvro9dj1c0cc8R7pt9qkP2OK6/KIPc1UJdR5Ay0BC9GqHpBNMyiru9HA==",
            -1566173492
         );
      } else if (S.d("9f6zE7dGe6z7nEvu+okyIn0PN0k91A==", -309546308).equals(var1)) {
         return S.d("/7zSZKRo92RSRbHVAeFr1W3fyBn5LAMqMv7a4k+YJ1zvXGdgoU2F8qNnhbjAK1KE", -365824201);
      } else if (S.d("WTMNKV6q8GnHjrdM1AtBVYtp", -641351515).equals(var1)) {
         return S.d("EMvVXkxYPQvYW4/ktqU=", 926710286);
      } else if (S.d("WhYclCpuje3WMVJc2eDTcWUD", -275904455).equals(var1)) {
         return S.d(
            "1VLfT2tSL+YVbeMh3S/wG88KyW4cgpeJy+/IPgReW88ZG8/jJX2TZm9Sf+iT/vvgt8lfG9YSNqBV79u94ny32eCtxM0AgY3KZXqexsSnix38M5jqd2eSWsTZas5oeTb392NTDhDVReE2AlXK9Mc14N3wp9XaVlQlGpZ3/g==",
            777839197
         );
      } else if (S.d("YbHTv0rHM4Y=", 1631100013).equals(var1)) {
         return S.d(
            "Dq79QZQQpRf2IHdL6CVNFOfCh5wmuoCgesUiyHK0N2IDESCN0EM2dHOGEqUQQPJzZzL3qiNnT/iekECj7kDhcon4wlTQHXHVjpC6AG9R+DmBZPGeWS0RoukkOX5j25MoxoNsaWpQIwFQXj3iWnyNnNpOdfL20GuDPQDTwUIAsxUZNcWp7m8Iqmy74glAtflPckvfNsNBvUs=",
            -1072310709
         );
      } else if (S.d("6EqEuFBt+jyMXDXNxOMLgQ==", -479870896).equals(var1)) {
         return S.d(
            "f2aZ1Qcv3AQf+ZYkPXUhWu95AswGrmNbtZzdYFoIvfvF+3jTkYuHEdispTE8ktOnnv4ata5jkFDNEbImGqIiTtt7LYjTLX42TsvHvX10LSwTxKRgGOr91++sxTzOyjCu", 329528189
         );
      } else {
         return S.d("fdDoWro4tskbcgamsALz+UbTcGM=", -65471085).equals(var1)
            ? S.d("/yB4RI+TsP+zArtnyp9+oqvEAsHx8Fprcw+6BDn4q02ntH+tIpY1QTwDyNuSWifoKBtnnZ1b", -1922301804)
            : "";
      }
   }

   private boolean armTriggerMet(Minecraft var1) {
      String var2 = this.mode.getString();
      if (S.d("EhF1W1OcXWyXQWqk1rA=", 520466027).equals(var2)) {
         return var1.f_28396371.m_38054694();
      } else if (S.d("RkbBoV7JKvR1FHoK7sLroUsC", -1522372206).equals(var2)) {
         return this.hardColliderNear(var1);
      } else if (S.d("yriLfaD/WLfyMkTrPFe2kNeCR5zxiw==", -351121166).equals(var2) && this.armBlock != null) {
         C_81592558 var3 = var1.f_26407825.m_77852500(new C_32594356(this.armBlock[0], this.armBlock[1], this.armBlock[2])).m_41958956();
         return var3.m_80029306() == C_89604096.f_74758574;
      } else {
         return false;
      }
   }

   private boolean hardColliderNear(Minecraft var1) {
      C_82690114 var2 = var1.f_28396371.m_41837471().m_76425512(1.0, 1.0, 1.0);

      for (Object var4 : var1.f_26407825.m_31939869(var1.f_28396371, var2)) {
         if (var4 instanceof C_13860305 || var4 instanceof C_21479319) {
            return true;
         }
      }

      return false;
   }

   private void startFlight(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      this.flyX = this.startX = var2.f_78826675;
      this.flyY = this.startY = var2.f_31030949;
      this.flyZ = this.startZ = var2.f_97691941;
      this.active = true;
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      this.heldTicks = 0;
      final boolean var3 = this.holdKeepAlives.getBoolean();
      this.hold = InboundPackets.hold(S.d("hchv8o9c", -1157521878), new InboundPackets.Rule() {
         @Override
         public boolean matches(C_03562565<?> var1) {
            return var1 instanceof C_31847740 || var3 && var1 instanceof C_26036426;
         }
      });
      Conditions.message(
         S.d("bW/UMmQG", 1871940207),
         S.d("LZalsiiuJfJJT0X83uvuXlzvWueereSU", 1965651016)
            + this.mode.getString()
            + S.d("aFQKXZoP4niJyPzk9k3u9pIwD45miIK4DM8ER8KkdgaIsQrLU1QUEMj+06zoOA==", -1810011337)
      );
   }

   private void stop(Minecraft var1, String var2) {
      InboundPackets.Hold var3 = this.hold;
      this.hold = null;
      this.active = false;
      this.armed = false;
      int var4 = var3 == null ? 0 : var3.size();
      if (var3 != null) {
         var3.release();
      }

      double var5 = inWorld(var1)
         ? Math.sqrt(sq(var1.f_28396371.f_78826675 - this.startX) + sq(var1.f_28396371.f_31030949 - this.startY) + sq(var1.f_28396371.f_97691941 - this.startZ))
         : 0.0;
      Conditions.message(
         S.d("pfihDZkv", 455634515),
         S.d("fLqSBWITG1v4n56V/f/65s5TVDQQXQ==", -1193617411)
            + var2
            + S.d("j6WLqpi67L7k3CDxDRwhJVEbcSiumuQbdCBRZg==", -461835)
            + var4
            + S.d("WnW+qGrTkSJRvZzvQePMBdHALAEVHXzwhBYphIshxnEsvRndnFLrk4daflnLMQO7", -457110584)
            + round(var5)
            + S.d("XTt9h3p8+AILrQ7ybl8td/ed", 1677843825)
      );
   }

   private static double sq(double var0) {
      return var0 * var0;
   }

   private static double round(double var0) {
      return Math.round(var0 * 10.0) / 10.0;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && this.active && inWorld(var2)) {
         C_57778754 var3 = var2.f_28396371;
         if (var2.f_70816363 == null) {
            double var4 = (down(var2, var2.f_58088711.f_15607202) ? 1 : 0) - (down(var2, var2.f_58088711.f_46759128) ? 1 : 0);
            double var6 = (down(var2, var2.f_58088711.f_20678369) ? 1 : 0) - (down(var2, var2.f_58088711.f_25268871) ? 1 : 0);
            if (var4 != 0.0 || var6 != 0.0) {
               double var8 = Math.sqrt(var4 * var4 + var6 * var6);
               double var10 = this.speed.getDouble(1.0) / var8;
               double var12 = Math.sin(Math.toRadians(var3.f_80130373));
               double var14 = Math.cos(Math.toRadians(var3.f_80130373));
               this.flyX += (var6 * var14 - var4 * var12) * var10;
               this.flyZ += (var4 * var14 + var6 * var12) * var10;
            }

            double var16 = this.verticalSpeed.getDouble(0.6);
            if (this.stealth.getBoolean()) {
               var16 = Math.min(var16, 0.03);
            }

            if (down(var2, var2.f_58088711.f_94470987)) {
               this.flyY += var16;
            } else if (down(var2, var2.f_58088711.f_89071996)) {
               this.flyY -= var16;
            }
         }

         var3.m_70517412(this.flyX, this.flyY, this.flyZ);
         var3.f_24826402 = 0.0;
         var3.f_35148123 = 0.0;
         var3.f_21201587 = 0.0;
         var3.f_80036488 = 0.0F;
         var3.f_47825615 = false;
      }
   }

   private static boolean down(Minecraft var0, C_23708450 var1) {
      return var1.m_31350030() != 0 && var1.m_70603120();
   }

   public static void adjustInput(C_54206210 var0) {
      Recovered_2x var1 = instance;
      if (var1 != null && var1.active) {
         var0.f_81168741 = 0.0F;
         var0.f_54482307 = 0.0F;
         var0.f_92317429 = false;
         var0.f_28813338 = false;
      }
   }

   public static boolean onPacketSend(C_03562565<?> var0) {
      Recovered_2x var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.active && inWorld(var2) && var0 instanceof C_20099658) {
         if (var2.m_55181026() != null) {
            var2.m_55181026()
               .m_35397109()
               .m_48086380(new C_12465969(var1.flyX, var1.flyY, var1.flyZ, var2.f_28396371.f_80130373, var2.f_28396371.f_03549461, false));
         }

         return true;
      } else {
         return false;
      }
   }

   private void onPacketReceive(C_03562565<?> var1) {
      if (this.active) {
         if (var1 instanceof C_24866764) {
            this.setbackSeen = true;
         }
      } else if (this.armed && !this.triggered) {
         Minecraft var2 = Minecraft.m_20213497();
         if (inWorld(var2)) {
            String var3 = this.mode.getString();
            if (S.d("+Lj4uSKE+54Xj0QU74LdFJeI", 744455668).equals(var3) && var1 instanceof C_27971442) {
               C_27971442 var6 = (C_27971442)var1;
               if (var6.m_74342766() == var2.f_28396371.m_27036738() && (var6.m_07745354() != 0 || var6.m_20197962() != 0 || var6.m_21923455() != 0)) {
                  this.triggered = true;
               }
            } else if (S.d("Ef0yo//diyeXWCN2ZE7cIlmH", -105274166).equals(var3) && var1 instanceof C_04411667) {
               C_04411667 var5 = (C_04411667)var1;
               if (var5.m_40370179() != 0.0F || var5.m_03717471() != 0.0F || var5.m_62577504() != 0.0F) {
                  this.triggered = true;
               }
            } else if (S.d("e0ajrethntI=", 1142761953).equals(var3) && var1 instanceof C_11134548) {
               C_11134548 var4 = (C_11134548)var1;
               if (var4.m_59227312() == 2 && var4.m_16748207(var2.f_26407825) == var2.f_28396371) {
                  this.triggered = true;
               }
            } else if (S.d("U+FQNPO2BAOywK0PI4gEVA==", -1160956593).equals(var3) && var1 instanceof C_24866764) {
               this.triggered = true;
            } else if (S.d("fD6Ndap0COSMY34WwMZ1rmrdbDg=", 1048826426).equals(var3) && var1 instanceof C_89634238) {
               this.triggered = true;
            }
         }
      }
   }

   public static boolean isActive() {
      return instance != null && instance.active;
   }
}
