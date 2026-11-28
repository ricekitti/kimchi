package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;

public final class Recovered_2w {
   public static final String CAT = S.d("/3re6f7a", -124030111);
   private static final String NAME = S.d("fkNnFHYB", 1786802649);
   public static final String INSTANT = S.d("qzJMd1LKq4CAOdsXMHw=", -443587866);
   public static final String VEHICLE = S.d("OLG/eEcjzOagSFC6J+k=", 1245704770);
   public static final String BOAT = S.d("rKckykve5e6ntq1/tax7J4vi", -2068466130);
   public static final String BLOCK_UNDER = S.d("WMLherk1p5R0/W8xAoDtZGMAYEKx5w==", 2140466730);
   public static final String KNOCKBACK = S.d("zpJ+tB1mbMvGW3CAfQGFfnXi", 173496719);
   public static final String EXPLOSION = S.d("YXjF7HRsI9lqP3R+qMHw4hqS", 1914319120);
   public static final String HURT = S.d("zS2uYv+W5rs=", -452438320);
   public static final String TELEPORT = S.d("GnGV6j22YpwXRsgg9uvBlA==", 1525557936);
   public static final String POTION_END = S.d("ZepXfD/Wt62ohmD6aFyukh/4fUk=", 496079880);
   private static final String[] MODES = new String[]{
      S.d("NARKoxz07bcEzRfX9vA=", -128381733),
      S.d("cgZtaKAuVETtwV49vcs=", 922519104),
      S.d("4IqPeE5t6Adn8vW3MKBlEcKI", 845315665),
      S.d("+u2IccVhFJYKQ2kmavbzI1n8Q6MWGg==", 354820944),
      S.d("13vF4sFR+m72u6w6Sgp1EMEN", -453127304),
      S.d("w/aPoEax5hDM5Fq2GfizoYZ8", -1799900117),
      S.d("l61aZRWdG/A=", -1179187570),
      S.d("q0zSBTbf3ntXx/gYTvlljg==", 1825129731),
      S.d("L4ESkFpKzO/IrO7chWaGffDCdWM=", -335511427)
   };
   private static Recovered_2w instance;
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

   public Recovered_2w(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("pfzF2Isv", -1460560669),
         S.d("r55gwlTac3WjmhPUNhc=", 1265250072),
         false,
         S.d(
            "a3NPRClb4EHd9wnfNK4Bd6Y227kjeADPK0ieHNWIDOfRV1AZgL5La7qZO1oqiBRqUUubX4h+G09EqOUfGkF2JCY4vSOU11THsEF90VA/jKq/2rQgVR0GwIwrd3THZgG2uosU4kgD+Ih/h2PrLuvYsPTFwtxWRgk/XAQIvi8DPh6OF3rl2hd1H4by13v3NjM4vD1BAKnQ1j2QyJfPSdtzy4EmEJ7c6ITIUIZG8Ou2W7X8UtHTIMyKv/Btboq+OYkfQjF4F48sWmVukllMCWjLTswMNL2SpMg4RpZnncxhb2tNx+tn2n/SVsnp",
            -1468221932
         )
      );
      this.mode = var1.get(
         S.d("8X37Gwcv", -1366544626),
         S.d("R5ZE14He3g7DyqdEBl0=", -4230805),
         S.d("TwGwDDjU5g6d5Pa23bE=", -1014201683),
         S.d(
            "CghVQkAIqdIzGHru4LX4o8BRURsowlQxGDBzI9BXNVHNCtr6AoisaRLZz8C9Z+JzDpCqnBZnDkoq4qCsGB46Nb1WGf9N9moqPhGV445HyvuZHrGEDHriN5mFfL4Y2OZqVufHaWcdlFNsoUmx1bW/IqdT/W3rVWePgQXFuGQfMPTm67AUb2forUnZhncKarRBelt4xMg0rVq8v1HzIsD598jHdmxaMxiUOVT+/lvlGEBrb7fhxFgmxgdhRcU/vcFEBSUi3WPuUnffVHu4h9iqtrhOTqZdwK836umf/IvCgt0qmo5cY0PldvS/77VRoYq5ONyzf2wAhdw=",
            1008167645
         ),
         MODES
      );
      this.speed = var1.get(
         S.d("vkM9/LN/", 1567802231),
         S.d("TnYsRbmHq3gxsQ==", -337443944),
         1.0,
         S.d("7rC9PixrJoOhFjxpm0an6cqxoBCvyho3AIIkNh0X8ml8dlhOUbb8qoe8fzazhYJb9dk4vyVB6QmUxoloRl4=", -1775294583),
         0.25,
         5.0
      );
      this.verticalSpeed = var1.get(
         S.d("NhUGwR+R", 1303343618),
         S.d("ehr2Mm3461aUeLQ05TqznWQfgYevkruDUcS6dQ==", -521949675),
         0.6,
         S.d("fSum6w3g+crZh8gtf3XPAcnBDYQrB1KvyytCuv8N0KRuoRYmvyLXLA6tFBE8zewXl1RitMf16e4EUV8BkEk/D8LTxgRUyjR3tWFoOm/+iZQiu39t", 1050202330),
         0.1,
         3.0
      );
      this.holdKeepAlives = var1.get(
         S.d("ljlrUgaj", -1504695004),
         S.d("zlB3NQLZUj455pV7VDHtBGPIoFPNRS30mtiVPn2nYc4=", -779872562),
         false,
         S.d(
            "OF7wqNTV0XRjIMzYGP74Kea7+ckudlOki3emEPGs06uveHi1BaMhPd9mjlFq0V4bnHigaDvigLzgRYPX87uIyrNYjwHY/p417dN8PyZLF0heoH4eoXbUddUcy2BokwJ9AdK9AcSChdziElpjyRbGTX3CE4WdOuaaqHdIsw8PhrIv9BsU2Cw1yDtbDwOHbksnxFhBZCOJv/sNObPcFnA0kmwLfisiQ7Hl0gLuXwskQ2atOYKRaXV6YQ==",
            -465996126
         )
      );
      this.maxHold = var1.get(
         S.d("ue3HSkk2", 53290958),
         S.d("1O0EME+XhOfxy7R2JRV4Lg==", -1248457214),
         100,
         S.d(
            "VGuML1T4+T6WVYQvRa1imCgbfaf1J3bKkzKXYDeFcLySeaCek4rGLH5IQ48dPdHKDvfTCKdt7iLlK/U4LMephKwxuCJkqLVWnMD1G1kVt3gQdC+WtEEC3AnCh9C5pKAA+pwVmwEtzi3PYjdkD3efI7lhZh6c61uOC3BSGBNY",
            -1986702378
         ),
         20,
         200
      );
      this.stopOnSetback = var1.get(
         S.d("rUVBDy0W", 122223864),
         S.d("g5YCR1UcA06XsK07V76spVV96pn+uW7zxZUVb3+v", 547693323),
         true,
         S.d(
            "tf6xLK4m5IhnmTC1uRX49gupyylefztqduFMvM9O3pJAjArsoP0OxhQz4YTC89xi+hr/TCcFu5ZUJgEcdqRuq5KcTw6TYsYa57M9WqgqydJIIz0Ksl+PM2SodszKMl82vdgjlmAyqmO7EMg7lnMm77dxwxQ/BMGPFQ854MP1RDxld8gbll/YO0ZP60I=",
            792628516
         )
      );
      this.stealth = var1.get(
         S.d("8G1a0MqV", -952216225),
         S.d("/h13pR4Has2LnN7Y8/pbDY7IpDUk3hrGnIE5uA==", 176215455),
         false,
         S.d(
            "Xiz+FfiTzN4m/3vd0og3HEHMmwMHjLA2ipPLSTXv8kcSryWw7NAdnVWDclABep8Y/J4L9z/ByUe3sYE/qP4TPmByCHew6qNT67TTHRvZk3YDazrcOVPpnDMxNZtiW0mbjum910IfmyFlkqU3dHUCmaZnrOThA99f3udRB96V/onIMJUCZI/UdIQZRjTVKEmnWPpy66n7ubj9DMXGnEV8UP7R8eWUNpfNs0Lf4Aq/BJUpDlYG1AYv0M+Hlq4Ge6nWpmL6ye9zX4jlGCyxG+6SsQMV92+3BkeKXGjNSA61CKE8A1vbFHfWyw4PRJSWAzebYnBLZbQHk4N1UiIcJvjDyhXUwodbVhQdhq3XSSYl3Fq2PvSkG5ugjdaquHAUaEO6c6SX6oAKSVa688b2oDw9Qty7GOHLefLb7WKQcLeN8Vi4YgiqsHCbTJx1zXfjND3a2zSQcD6podZWrRKUkXHvXZ8sAI8lP9z9QzYQWS0oI9azpkoU2i8vBAKoW50=",
            11930651
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_2w.this.onPacketReceive(var1);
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
      return var0.field_71439_g != null && var0.field_71441_e != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.func_71410_x();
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
            if (!inWorld(var2) || var2.field_71439_g.field_70128_L) {
               this.stop(var2, S.d("ieiJq0+tt786gqvGRb/BKNyu5hzI5fNeDDJ9lQ==", 1108965057));
               return;
            }

            if (this.setbackSeen) {
               Conditions.message(
                  S.d("PDh7Dx2a", -2113192452),
                  S.d("4uTZKPAf27GRpWGPLNrNjeEZCX4IwFCqFtS/omxYHl4wFMcZA7FhfPIOnNgV7K2TCAzT61pfm7Yx4gQB4HiPBguTW5e82kshPuPKABQKTJ3uNWx3mV1RtaE+8Ds=", 365517734)
                     + this.mode.getString()
                     + S.d("Bls=", 1419864775)
               );
               if (this.stopOnSetback.getBoolean()) {
                  this.stop(var2, S.d("1CBBxgF0vKqwnOhc31c=", 1923233845));
                  return;
               }

               this.setbackSeen = false;
            }

            if (++this.heldTicks >= this.maxHold.getInt(100)) {
               this.stop(var2, S.d("ndWcdny0IGiPCJOqlzG37Q==", 940839291));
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
         if (S.d("fV2OslYsVlHzL1kpG9U=", 812878774).equals(this.mode.getString())) {
            this.startFlight(var1);
         } else {
            this.armed = true;
            if (S.d("Te5wTBXBifervkp71qm9Oy0rpfPc9g==", 221004951).equals(this.mode.getString())) {
               EntityPlayerSP var2 = var1.field_71439_g;
               this.armBlock = new int[]{
                  MathHelper.func_76128_c(var2.field_70165_t), MathHelper.func_76128_c(var2.field_70163_u - 0.5), MathHelper.func_76128_c(var2.field_70161_v)
               };
            }

            Conditions.message(
               S.d("1Z2JCJ4m", 1476821817),
               S.d("p1tNm8Jv0CtPcp6V83rxo05Fi+s=", -329192959) + this.mode.getString() + S.d("OXN+nd9Q2kg=", -825099165) + this.hint(this.mode.getString())
            );
         }
      }
   }

   private void onDisable(Minecraft var1) {
      if (this.active) {
         this.stop(var1, S.d("022wv4+jtfnW2kSGmBMcsw==", -649310056));
      }

      this.armed = false;
   }

   private String hint(String var1) {
      if (S.d("+/zAqTcrjY27acnV8u0=", -652775339).equals(var1)) {
         return S.d("FRSnhJ/YPoXSO3h0l9VVv9sVez+KKHR3/MWyl0ylWRrO5TBxmiSD7q1+vBFKBksQ/t47JHzZRABvxHQr8C2SGnX3+udxiSxeH7Q=", 427416436);
      } else if (S.d("pOaWHFGWnobQhTtFmDz3j7U3", -1208449083).equals(var1)) {
         return S.d(
            "jIxiFW3TivwzUXHGbOIOcVqgxhouY0M6ROyZSEiK1Ib4ImwCTZ6tll5haad2Zw9GkzrKVt+Pfm6Rp0gIA6KfKqrs76jrL4SCtQuyZTIjadjwEz1Pkm+Nyi4SjFMIXwcpDmeRBHxRgr2sp6SQ4G0Ejcd4XHqtjAt2sAo7y4SxCcij98hDHTWpBbSJpH4ZhgYTViOpB+BFie7mwg==",
            -678550689
         );
      } else if (S.d("CGhIJNbtrMcqynt7O1MU1w8pinOp3g==", -1945774958).equals(var1)) {
         return S.d("7Ik26nbNBw2nbZjUNbisX0vjoGUXgmA+aAgqpmDeiAXS/KsIXlngFI9FS0zmTQjV", -1014552296);
      } else if (S.d("nFZxHnU8PBbUgT3h7LibO+q5", 1490319943).equals(var1)) {
         return S.d("mjmEg0Jl8HCGijDrzeQ=", -1260153010);
      } else if (S.d("aMyrTg5jgH5vwHMN/jRXsfpJ", 1554103922).equals(var1)) {
         return S.d(
            "nq7hMiphvy9nfh29uosHIXvlc453FN4p3ybm8AxODnj7x1NBPE74ohrceszVVV+UnNt+nLVK/b1wxEVST9t1l5ONGCDKASrrwcpNSLDSJDuIq29410EjJpjjG3nP/3iBDFvfauoXFYUJUU3iVfHjxqwOxQXDS3eyBpp1tA==",
            344764796
         );
      } else if (S.d("2mxn0TvwI0w=", -627549506).equals(var1)) {
         return S.d(
            "ruIAZDnNXAK4Kgtk/xe0Meek3ciTpYwfnEddbZ/e7+LmcnJu/ziXuFc6wUy1bmGfO4oi2CcjWKa7PGBTf3/LQZF84FtmbmJKqHRLh0Kw54k0kZdHnwpfoUxem8Gq1Xvw6GX2YUq6T9q8lbWkSN2F79GClJEIQEmvJZMLik+F7uYpLrEHdEFcg6XwtUe+WoCeBZMxOUW5/Xc=",
            -658901739
         );
      } else if (S.d("w13wEraLEKnTi6KKpc04QQ==", 199249444).equals(var1)) {
         return S.d(
            "ikkAyvNP+SI9Wa5bDWfnTTzUHSEl1dYDJJHEhkkEjxBUfCusWIROAfiLccaUqPzFDmnDSfM13rDdDv1CkbCDJQHghE4SOzOFwE+jz9aPxCfmWQwuLKa6kXs6SD/4RYPJ", 1351988375
         );
      } else {
         return S.d("CFPmS7OK69PgsqfMbFeCcVOLWuE=", 1318297533).equals(var1)
            ? S.d("t7JgnfRRPmiZ/sBhC4rnWjv6PJndeZ8nzesdeYq8dit9r2/hineEHCb8GsPAweZ7E4nsndz1", -567566213)
            : "";
      }
   }

   private boolean armTriggerMet(Minecraft var1) {
      String var2 = this.mode.getString();
      if (S.d("zkd+Y/Ygo9KlLMkYWzc=", -1477813005).equals(var2)) {
         return var1.field_71439_g.func_70115_ae();
      } else if (S.d("kHQCKaVRRJKPlQch8dVapKk/", 357849133).equals(var2)) {
         return this.hardColliderNear(var1);
      } else if (S.d("F9djLHNai/JWtHOYd53xCb2rn+4kBQ==", -633346521).equals(var2) && this.armBlock != null) {
         Block var3 = var1.field_71441_e.func_180495_p(new BlockPos(this.armBlock[0], this.armBlock[1], this.armBlock[2])).func_177230_c();
         return var3.func_149688_o() == Material.field_151579_a;
      } else {
         return false;
      }
   }

   private boolean hardColliderNear(Minecraft var1) {
      AxisAlignedBB var2 = var1.field_71439_g.func_174813_aQ().func_72314_b(1.0, 1.0, 1.0);

      for (Object var4 : var1.field_71441_e.func_72839_b(var1.field_71439_g, var2)) {
         if (var4 instanceof EntityBoat || var4 instanceof EntityMinecart) {
            return true;
         }
      }

      return false;
   }

   private void startFlight(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      this.flyX = this.startX = var2.field_70165_t;
      this.flyY = this.startY = var2.field_70163_u;
      this.flyZ = this.startZ = var2.field_70161_v;
      this.active = true;
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      this.heldTicks = 0;
      final boolean var3 = this.holdKeepAlives.getBoolean();
      this.hold = InboundPackets.hold(S.d("mK9F/DNr", -585544354), new InboundPackets.Rule() {
         @Override
         public boolean matches(Packet<?> var1) {
            return var1 instanceof S32PacketConfirmTransaction || var3 && var1 instanceof S00PacketKeepAlive;
         }
      });
      Conditions.message(
         S.d("V+n2v4HB", -1456887808),
         S.d("51X/4kWZBtFjX6adkM3MUfpqd2/5+eT1", 51023479)
            + this.mode.getString()
            + S.d("DYaa1u29kLyqxyEKlN5XvGFUneL+WXvU/iMhiLPWP6CbhIGrKE5NjOnZR+IUiw==", -1194164988)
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
         ? Math.sqrt(
            sq(var1.field_71439_g.field_70165_t - this.startX)
               + sq(var1.field_71439_g.field_70163_u - this.startY)
               + sq(var1.field_71439_g.field_70161_v - this.startZ)
         )
         : 0.0;
      Conditions.message(
         S.d("cG09/K2O", -1741487880),
         S.d("DKHbndd6OxUMKr4U2zMZls5MNYfX3g==", -974032336)
            + var2
            + S.d("jhLTYuvbLYbLRShRT+2sZdKaWilhezrva/cUWg==", 1103643394)
            + var4
            + S.d("31L2qd8I4L99gSDJOHk22h0mk9nCIkk09Q25wp76DR39Uqb/ShKhs/Dti+Grwe33", -314942824)
            + round(var5)
            + S.d("Qj3YbhWzcGNqhOuqrJvlggXQ", -1229364381)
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && this.active && inWorld(var2)) {
         EntityPlayerSP var3 = var2.field_71439_g;
         if (var2.field_71462_r == null) {
            double var4 = (down(var2, var2.field_71474_y.field_74351_w) ? 1 : 0) - (down(var2, var2.field_71474_y.field_74368_y) ? 1 : 0);
            double var6 = (down(var2, var2.field_71474_y.field_74370_x) ? 1 : 0) - (down(var2, var2.field_71474_y.field_74366_z) ? 1 : 0);
            if (var4 != 0.0 || var6 != 0.0) {
               double var8 = Math.sqrt(var4 * var4 + var6 * var6);
               double var10 = this.speed.getDouble(1.0) / var8;
               double var12 = Math.sin(Math.toRadians(var3.field_70177_z));
               double var14 = Math.cos(Math.toRadians(var3.field_70177_z));
               this.flyX += (var6 * var14 - var4 * var12) * var10;
               this.flyZ += (var4 * var14 + var6 * var12) * var10;
            }

            double var16 = this.verticalSpeed.getDouble(0.6);
            if (this.stealth.getBoolean()) {
               var16 = Math.min(var16, 0.03);
            }

            if (down(var2, var2.field_71474_y.field_74314_A)) {
               this.flyY += var16;
            } else if (down(var2, var2.field_71474_y.field_74311_E)) {
               this.flyY -= var16;
            }
         }

         var3.func_70107_b(this.flyX, this.flyY, this.flyZ);
         var3.field_70159_w = 0.0;
         var3.field_70181_x = 0.0;
         var3.field_70179_y = 0.0;
         var3.field_70143_R = 0.0F;
         var3.field_70122_E = false;
      }
   }

   private static boolean down(Minecraft var0, KeyBinding var1) {
      return var1.func_151463_i() != 0 && var1.func_151470_d();
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_2w var1 = instance;
      if (var1 != null && var1.active) {
         var0.field_78900_b = 0.0F;
         var0.field_78902_a = 0.0F;
         var0.field_78901_c = false;
         var0.field_78899_d = false;
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      Recovered_2w var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.active && inWorld(var2) && var0 instanceof C03PacketPlayer) {
         if (var2.func_147114_u() != null) {
            var2.func_147114_u()
               .func_147298_b()
               .func_179290_a(
                  new C06PacketPlayerPosLook(var1.flyX, var1.flyY, var1.flyZ, var2.field_71439_g.field_70177_z, var2.field_71439_g.field_70125_A, false)
               );
         }

         return true;
      } else {
         return false;
      }
   }

   private void onPacketReceive(Packet<?> var1) {
      if (this.active) {
         if (var1 instanceof S08PacketPlayerPosLook) {
            this.setbackSeen = true;
         }
      } else if (this.armed && !this.triggered) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (inWorld(var2)) {
            String var3 = this.mode.getString();
            if (S.d("bZEcE39zzqMRoqHB31o6wzM4", -692399769).equals(var3) && var1 instanceof S12PacketEntityVelocity) {
               S12PacketEntityVelocity var6 = (S12PacketEntityVelocity)var1;
               if (var6.func_149412_c() == var2.field_71439_g.func_145782_y()
                  && (var6.func_149411_d() != 0 || var6.func_149410_e() != 0 || var6.func_149409_f() != 0)) {
                  this.triggered = true;
               }
            } else if (S.d("m0sThxJvBmQrCLLL7faXW6bg", 543486422).equals(var3) && var1 instanceof S27PacketExplosion) {
               S27PacketExplosion var5 = (S27PacketExplosion)var1;
               if (var5.func_149149_c() != 0.0F || var5.func_149144_d() != 0.0F || var5.func_149147_e() != 0.0F) {
                  this.triggered = true;
               }
            } else if (S.d("NkFCPSrBwkI=", -1117794639).equals(var3) && var1 instanceof S19PacketEntityStatus) {
               S19PacketEntityStatus var4 = (S19PacketEntityStatus)var1;
               if (var4.func_149160_c() == 2 && var4.func_149161_a(var2.field_71441_e) == var2.field_71439_g) {
                  this.triggered = true;
               }
            } else if (S.d("y067fzDnho4PPCJW/9qZcw==", -1237047970).equals(var3) && var1 instanceof S08PacketPlayerPosLook) {
               this.triggered = true;
            } else if (S.d("b7YhfLseWmUGtJcYzbR6lQtnzRg=", -809755915).equals(var3) && var1 instanceof S1EPacketRemoveEntityEffect) {
               this.triggered = true;
            }
         }
      }
   }

   public static boolean isActive() {
      return instance != null && instance.active;
   }
}
