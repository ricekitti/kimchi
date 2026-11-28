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

public final class Recovered_19 {
   public static final String CAT = S.d("eK/+VITS", 488042543);
   private static final String NAME = S.d("wK7cvLyd", 941288874);
   public static final String INSTANT = S.d("XqpYCznnaZ0H0DhgnCQ=", -301039332);
   public static final String VEHICLE = S.d("CCvqrc2X3jawKL681qE=", 55412387);
   public static final String BOAT = S.d("lQS3sFPj6CE5zUnzF5SKylp9", -386676027);
   public static final String BLOCK_UNDER = S.d("+RqbRNBislU9ZijTPVcs/KJ0njkIfg==", -1191436958);
   public static final String KNOCKBACK = S.d("azsBXE8FkkNl1HipzBYzlA+6", -1482400024);
   public static final String EXPLOSION = S.d("oJ9QgHvLhOPcbLGzh7DSWsow", 1606069964);
   public static final String HURT = S.d("0LsFlPwbwEM=", 888524163);
   public static final String TELEPORT = S.d("wp2ihUoL6Q8L3b6Iw68NOA==", -1603032693);
   public static final String POTION_END = S.d("abWtJuEJMsBtVP6wVQQgJIGOaKQ=", 925439832);
   private static final String[] MODES = new String[]{
      S.d("mmaUvZFSxx/SXu9A97E=", -1925648384),
      S.d("1akIo8QyUS4+yE+9XmY=", 783414656),
      S.d("JPkUZilbgQPVjeKlPDZ5XcuJ", -960370445),
      S.d("rIPS5I57ET9wdVbvZiFk9OLsUdHBuQ==", -504514696),
      S.d("NzUEMWWRK2fp4+WAEd7h8xbs", 940282390),
      S.d("AL3sM2tdy5uLYdBg7zYUzB+Y", 1439782185),
      S.d("/yuC0dvHYBw=", -1034581273),
      S.d("FyeXzFRawE7l21tBTp5Fxg==", 776975811),
      S.d("wyAKIkyyGb/K8PIxEBIb8Ua2Pxg=", -1939309500)
   };
   private static Recovered_19 instance;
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

   public Recovered_19(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("0bradNye", -1488579950),
         S.d("Y/Agm3Y5ceR5L6PjXDk=", -155723726),
         false,
         S.d(
            "uNaCvJ+CnfPqJHxJ3ReSxnjoVCUcdlR1FMMmM2GwoVx2jAOLAEm+xpXKMzosxlDfj9j0JOmEPyepVdP9McqzaItBHr5th0HIRKBOFQcFzsVbPM2mbcSTLOE6L46IktvHwU/gocEZgcOgzHkYytAH0nuMszjp+8IChyIZx+K0g3Ci9r4oLwa3YoxpKp1q2Oj1nrzPtgZnk8cOlHJFuW8otNspWwwW1pwE3uxKEscIkRidq3TBTj18t8YrpWp+iXsVpaJlFbTwQvlqutpK1+p5/gBvQfH/bixotwIAN9G4OSXtX4hUPABhpQzp",
            -1002563423
         )
      );
      this.mode = var1.get(
         S.d("9S2yNlUf", -98913391),
         S.d("DtbwvkTjZKvRYokfts0=", -1827023307),
         S.d("kvYWDtpgtKItZ4M650o=", 1539994352),
         S.d(
            "82GSJD0RzgXWGHowsYWGmA5wWQlMlN6C/CxZn7tJ2CP9WaWtMc7pFCYjir7BRcIAeEN4Yr6w5Qdyvr6kuJvm0OMxYY8SfCbrgmj8OmLKsRA3m30JOZTgkEVQ443kReYd3Y4pn9IujAfmyJrbwhKwfj6XAD6D8NstM+tIYTUwD8EYtAi1Vrl0AOYq/uuS9i4MfIc0mD20V6dlwjbafJCmdo1NhuuPvaSy66uMFBH+jUCLuNOZNCMUiIOWYeeqNiLPa10o30gECoVVliDS18Xx2Az5kxhbAI1dp7ahCcn20f3O27sEqEJ119fv6sIo72rptWMciyB20+g=",
            -1322470161
         ),
         MODES
      );
      this.speed = var1.get(
         S.d("/KWqpie1", -339031465),
         S.d("qvDX2y07se41VA==", -1679290863),
         1.0,
         S.d("DlvPhW5VOQTGs4mDC7ywH8EZbazXTYnd6sizHJZK9+bw53LM/Q/5IrT3/BpRICEfmR1ajF/orZjjZDCSj0M=", 170250369),
         0.25,
         5.0
      );
      this.verticalSpeed = var1.get(
         S.d("3IPVAVjC", 504904164),
         S.d("MPxiNS2N8m70+F3XiLJ8fCuhsNguMIB4OLbFXg==", 629185267),
         0.6,
         S.d("AjzlQywJTZEzIrSlZZI8FpiZqzjftAAGZ10N3yEqLsgaaibmmTGO8JZxLgxM6oh2n/1sJFczClWpMC16zJTeAsxZrQc3mcs9AvsL0XXeeb+xnRAo", 2115367595),
         0.1,
         3.0
      );
      this.holdKeepAlives = var1.get(
         S.d("ZrL8oZtR", 818158361),
         S.d("6+sD95jjkTurGRnRM0yaZ1ubzFfdBKrwI/Wtk9vnTzo=", -732856716),
         false,
         S.d(
            "/CrwUC+rVPLthkZgQJQ8CfzC7hKTF5G3OmPRqqQKlLvuyBkOHaW4VqZ3PGeUpypVLg8Fpfk8eVD6fNrYOYDehh5txeA9WZ5zxlCM/1zISm//HVoGuuJXqwuo0kDIOGy0zUaa3e6qxLoE5DXIzGJ3KA2UklZSHq+4evawiqEiECabATqK+z1vCb4mM7QhTnhTSIq3HZnHdfEnIXc3zoNqFCOQd/lyuR+q6fvGXyVwTpcjmutyFIQmSw==",
            -234946025
         )
      );
      this.maxHold = var1.get(
         S.d("1Kp6nstB", -1001080778),
         S.d("1Yllqbs/gbB6uJIeG6ub3A==", -1706144464),
         100,
         S.d(
            "v1gx/C2jLLir/LPg3wFljzUdYzonSKWKFQT/oRcsoykXThA0UVhBkBgkZOOD/2OiUyHIau+WVcBCZN9/CBcH8ld9cOnrJrZ602a+HVCD8w6XFHrSNkqUEy1pYsPytQ6+krSWycbBt7Lt2V9/LEz9z6IXpG9uXgjnnbuEtdnv",
            1679841315
         ),
         20,
         200
      );
      this.stopOnSetback = var1.get(
         S.d("6rzIrRVm", 1635185395),
         S.d("533sOPowcKnG4WpQJsj5m9NT3Nxuh9sisd+5EaK6", 1766691874),
         true,
         S.d(
            "+fNRF7kRf2y8mcDWv6xXRd5ebSR2XRQ3PylmYhp2LtmHk0BWnbLPN8RG+tZeVGIiWYoGE7SHwQO2wScwRRyAZeAShg9zS8EzJZv0JyxbP8KfxjopvpQn+c4jVhxoCr3d1CYGt1K2PNrgcjaOXC3TCjvna9kWIeu8Ujg/6ulQ3MW+aDco2FY6horpIuU=",
            -1932686967
         )
      );
      this.stealth = var1.get(
         S.d("J2nCPPkH", 1409920184),
         S.d("vAlGGD5r/tzl22ym23r5d16FW+L2GMmklIqbBg==", -936068901),
         false,
         S.d(
            "OtMdNRPdbSorxfzHuVcUK/C6+tmgDywn5y3+r//uJ45p+YcDkGYPSM3AzAxnxcQ4sqg4o3z6gmTyrOj20f4pRy757WiSz94vn40jR5jWV35s+xgFjQRH8wU6XcCJcj6MX2FiCrVVvCio8kT3SFMvvXKjAIJgqUWJiyPkkfZp7WHugOZiiMdrISuGikgwvKs/vlY0eJvl8CAicWehsRr7AtgSzpPqCjPNZl7r4jrptB+lXaZhKnYwD4+MFhzqh3p15JIB6G6Ri+P/zvXt5Pl2Llpp8YSfpAc/+GRORarloDBsgSdxGuhxC4Qz8JfzEiAYgE1UiKs6irX/FJzBQDF3r49ka8NBXUN+YXlkdnn7IDiM4z97P124Bnh8IGcMwoSHYCRDc47udY4cLZjl5GlL+/ztrFFaXO9Q0gC4EgIyZv5qPUREnp6lmF0vsA7QFGsF77Lx3m6S5T0ByJJBrGVItwHwOpHCvI/vfNzFYnnwwZ3ROtLUltwzCZ8Fu40=",
            730859512
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_19.this.onPacketReceive(var1);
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
      return var0.thePlayer != null && var0.theWorld != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.getMinecraft();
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
            if (!inWorld(var2) || var2.thePlayer.isDead) {
               this.stop(var2, S.d("3+DVyrqfilGlc0fHRo7UeGzN078WkF6nXKLCQw==", 1892380527));
               return;
            }

            if (this.setbackSeen) {
               Conditions.message(
                  S.d("L6PVTlIl", -67605712),
                  S.d(
                        "cZM+IsU5CrQNLmu5SEBaPJ6bNnwGt/C8J661nryKJBYlwR2iRFoJ3HmY/ueWtt2IWK9bWVRc5z4t1IQrz4y723HD2WE1/hhPM3mN5NM0Nrdz8yIMTmUIT105ydQ=",
                        -139645146
                     )
                     + this.mode.getString()
                     + S.d("AMc=", -157710999)
               );
               if (this.stopOnSetback.getBoolean()) {
                  this.stop(var2, S.d("WQ2DfxiI4TTWgej5nwI=", 23916353));
                  return;
               }

               this.setbackSeen = false;
            }

            if (++this.heldTicks >= this.maxHold.getInt(100)) {
               this.stop(var2, S.d("Eu0OgsKqTinblBW+2IFn1A==", 2101911541));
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
         if (S.d("FiufZTcOdVq57IklbIA=", -2025057447).equals(this.mode.getString())) {
            this.startFlight(var1);
         } else {
            this.armed = true;
            if (S.d("hyEG2IRYU5qLm7lFMmwt0PXGzRu9oQ==", 833273763).equals(this.mode.getString())) {
               EntityPlayerSP var2 = var1.thePlayer;
               this.armBlock = new int[]{MathHelper.floor_double(var2.posX), MathHelper.floor_double(var2.posY - 0.5), MathHelper.floor_double(var2.posZ)};
            }

            Conditions.message(
               S.d("9wSrM+SR", 1439130417),
               S.d("eVco4KXtpld0wCPl1UwKi8xZV1U=", -51177393) + this.mode.getString() + S.d("m2EYd0MSb7o=", 349361541) + this.hint(this.mode.getString())
            );
         }
      }
   }

   private void onDisable(Minecraft var1) {
      if (this.active) {
         this.stop(var1, S.d("XQQmsQ1fK39V/bN511sgMQ==", 730873318));
      }

      this.armed = false;
   }

   private String hint(String var1) {
      if (S.d("TJFvk1b97gKBFQjDZgg=", 1902637128).equals(var1)) {
         return S.d("TF/s0JuW//S6itXGby3NrjS3qPAY4aTHB8F3nXjkyf9gy7MENEGx/41aeLSpP1k47x2f71SJAwMXxP2BzFYWOaF+CGUlrt116fg=", -1240774374);
      } else if (S.d("cgRXnRJLU/BgTmsjXuuHDcS2", 120163053).equals(var1)) {
         return S.d(
            "Z/3QdLd85wd6LxR+S1DjXYaTpz1z2Th37MxivqV3G4S2fYUNh+QGwOrsjaTLEKm66YIoae9OQCrKl9zRCGbzriDFj7DhV+OWMbbM003KOUzN/oijr79azkfes84TZcrJFs+dzJzupFbsKa/xtxmAInKBONWKQA+/G4UNY5NWpdUAs6RSMXGespFjk3/aVocrgivt/YOwPOjs5w==",
            -1362558121
         );
      } else if (S.d("i3nKt5uTwul4b7shjvjqJWU+4DfYqQ==", -1560185940).equals(var1)) {
         return S.d("MChOZ/fQINPE6PAGuXBo2fPYCDjxy62FpAldJu1hxT46SZXjS6rC5dtdh2q2EnHc", 1068002489);
      } else if (S.d("Lss8TMWZ3G8pRhtS9viPFXWt", -126228757).equals(var1)) {
         return S.d("01jkIA1yR72zVFE9fSU=", -1798348780);
      } else if (S.d("28CL26DvKlMvDafuOdUNAZVT", -1128955867).equals(var1)) {
         return S.d(
            "/s7daGK2TlASJutFM/UU0XULAGNseIxe0FoDYrKtpbK6G/84sxRdp3VNuPcdc9Nx1OQFIZv4geOk/sxJArvxa3YWjhpzggVfLgzFJfOoD2HQIZKgPFiWXWTGBFY+FDt3ijSegfry3vGEzC5oi2Qgpkd5BmbvFk47oigM4A==",
            1164840010
         );
      } else if (S.d("oVVzgkiDE3I=", -2021237229).equals(var1)) {
         return S.d(
            "OdAb3J75OIP0OyegdpriY70gVnZKyybKzzXPZUARWapR0Qd8Tn1htxcqi5BYt3Dgj3rYS0cD7LmpTxVIi+IkYNYxJG11rcGg4C3jInnI1Rh9arP5mo54Gia2bGVgblq2gpFKh9nT5ZPzO57AhzZNmK2h7E3DQET2h5oe7eV55RwKuRjUHq15XyC49pgDVdVtcyubCoudmzQ=",
            -822788217
         );
      } else if (S.d("MlX1qdvzTK+y3VuvSAFoGQ==", -709808163).equals(var1)) {
         return S.d(
            "UfgzLjw4HDKALeqgx66AwOLmql98vrPw5j12CMxk8/kFZ4DVxKgD3hR59KicPZ3Du7Lch8g6I/cltB2XLCG3SyO0LQwLx9Qi2qeX8fiSCdtQZy+7iCy5hxH2yscDVnN/", 880240667
         );
      } else {
         return S.d("rRmvPcRfH+j2t0FCDkS+B/Bo9zg=", 1521342360).equals(var1)
            ? S.d("HNtLe6RkrC7rrrB7LNKKIlOuc6UxAxgdcrtfE2/jaerPd2Gbl+Ky+UTAWddxJmVaWUmVXvK1", 1082558463)
            : "";
      }
   }

   private boolean armTriggerMet(Minecraft var1) {
      String var2 = this.mode.getString();
      if (S.d("hWwrEyXFdYMA36JtkYw=", -2128687513).equals(var2)) {
         return var1.thePlayer.isRiding();
      } else if (S.d("WBEfJaXmInJ7hsSXm2+Vst8o", -223579301).equals(var2)) {
         return this.hardColliderNear(var1);
      } else if (S.d("+CHkZMejgmXSrSnJ9+F/miKBfrKELQ==", -1423011602).equals(var2) && this.armBlock != null) {
         Block var3 = var1.theWorld.getBlockState(new BlockPos(this.armBlock[0], this.armBlock[1], this.armBlock[2])).getBlock();
         return var3.getMaterial() == Material.air;
      } else {
         return false;
      }
   }

   private boolean hardColliderNear(Minecraft var1) {
      AxisAlignedBB var2 = var1.thePlayer.getEntityBoundingBox().expand(1.0, 1.0, 1.0);

      for (Object var4 : var1.theWorld.getEntitiesWithinAABBExcludingEntity(var1.thePlayer, var2)) {
         if (var4 instanceof EntityBoat || var4 instanceof EntityMinecart) {
            return true;
         }
      }

      return false;
   }

   private void startFlight(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      this.flyX = this.startX = var2.posX;
      this.flyY = this.startY = var2.posY;
      this.flyZ = this.startZ = var2.posZ;
      this.active = true;
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      this.heldTicks = 0;
      final boolean var3 = this.holdKeepAlives.getBoolean();
      this.hold = InboundPackets.hold(S.d("GwVrby6u", 905535356), new InboundPackets.Rule() {
         @Override
         public boolean matches(Packet<?> var1) {
            return var1 instanceof S32PacketConfirmTransaction || var3 && var1 instanceof S00PacketKeepAlive;
         }
      });
      Conditions.message(
         S.d("quTGWReC", 922328834),
         S.d("zsMHO9FlEEuJ95izFiSlO3k2rBeCBTkY", -2084677868)
            + this.mode.getString()
            + S.d("LFfAKQjnNKYLRWIAYLzbdF1thEhelSMOg9XDcvX5WaxzTWWdtNP3qhTjVU32aQ==", -1287579727)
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
         ? Math.sqrt(sq(var1.thePlayer.posX - this.startX) + sq(var1.thePlayer.posY - this.startY) + sq(var1.thePlayer.posZ - this.startZ))
         : 0.0;
      Conditions.message(
         S.d("Ig0ukfpc", -1726125622),
         S.d("rurIVtkMbK6GElyQ/ZyqcjRmpxR6ig==", -1872674019)
            + var2
            + S.d("3Svicw5QuaUPWiZouklKJspgqojvYBjSfNr/bg==", -1602965416)
            + var4
            + S.d("ff0oE7dUPW23KNE2MZ1sq4HE3xsWVJIr5rK+M20uj9/4cT6Yk2KO2J25TslWhK6Q", -271680059)
            + round(var5)
            + S.d("TG4bbatd9j/dkb/I5gjflJWz", -407350320)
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && this.active && inWorld(var2)) {
         EntityPlayerSP var3 = var2.thePlayer;
         if (var2.currentScreen == null) {
            double var4 = (down(var2, var2.gameSettings.keyBindForward) ? 1 : 0) - (down(var2, var2.gameSettings.keyBindBack) ? 1 : 0);
            double var6 = (down(var2, var2.gameSettings.keyBindLeft) ? 1 : 0) - (down(var2, var2.gameSettings.keyBindRight) ? 1 : 0);
            if (var4 != 0.0 || var6 != 0.0) {
               double var8 = Math.sqrt(var4 * var4 + var6 * var6);
               double var10 = this.speed.getDouble(1.0) / var8;
               double var12 = Math.sin(Math.toRadians(var3.rotationYaw));
               double var14 = Math.cos(Math.toRadians(var3.rotationYaw));
               this.flyX += (var6 * var14 - var4 * var12) * var10;
               this.flyZ += (var4 * var14 + var6 * var12) * var10;
            }

            double var16 = this.verticalSpeed.getDouble(0.6);
            if (this.stealth.getBoolean()) {
               var16 = Math.min(var16, 0.03);
            }

            if (down(var2, var2.gameSettings.keyBindJump)) {
               this.flyY += var16;
            } else if (down(var2, var2.gameSettings.keyBindSneak)) {
               this.flyY -= var16;
            }
         }

         var3.setPosition(this.flyX, this.flyY, this.flyZ);
         var3.motionX = 0.0;
         var3.motionY = 0.0;
         var3.motionZ = 0.0;
         var3.fallDistance = 0.0F;
         var3.onGround = false;
      }
   }

   private static boolean down(Minecraft var0, KeyBinding var1) {
      return var1.getKeyCode() != 0 && var1.isKeyDown();
   }

   public static void adjustInput(MovementInput var0) {
      Recovered_19 var1 = instance;
      if (var1 != null && var1.active) {
         var0.moveForward = 0.0F;
         var0.moveStrafe = 0.0F;
         var0.jump = false;
         var0.sneak = false;
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      Recovered_19 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.active && inWorld(var2) && var0 instanceof C03PacketPlayer) {
         if (var2.getNetHandler() != null) {
            var2.getNetHandler()
               .getNetworkManager()
               .sendPacket(new C06PacketPlayerPosLook(var1.flyX, var1.flyY, var1.flyZ, var2.thePlayer.rotationYaw, var2.thePlayer.rotationPitch, false));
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
         Minecraft var2 = Minecraft.getMinecraft();
         if (inWorld(var2)) {
            String var3 = this.mode.getString();
            if (S.d("BC4eG8MIWuMJdXK8c/dKY9T3", 920552734).equals(var3) && var1 instanceof S12PacketEntityVelocity) {
               S12PacketEntityVelocity var6 = (S12PacketEntityVelocity)var1;
               if (var6.getEntityID() == var2.thePlayer.getEntityId() && (var6.getMotionX() != 0 || var6.getMotionY() != 0 || var6.getMotionZ() != 0)) {
                  this.triggered = true;
               }
            } else if (S.d("AQGJJqVJI2pq1ojKqQ6u2n0P", 1238629818).equals(var3) && var1 instanceof S27PacketExplosion) {
               S27PacketExplosion var5 = (S27PacketExplosion)var1;
               if (var5.func_149149_c() != 0.0F || var5.func_149144_d() != 0.0F || var5.func_149147_e() != 0.0F) {
                  this.triggered = true;
               }
            } else if (S.d("fcB9vtwvzCI=", -854381635).equals(var3) && var1 instanceof S19PacketEntityStatus) {
               S19PacketEntityStatus var4 = (S19PacketEntityStatus)var1;
               if (var4.getOpCode() == 2 && var4.getEntity(var2.theWorld) == var2.thePlayer) {
                  this.triggered = true;
               }
            } else if (S.d("K3z6c6NwQttuqHV9/Kc5Cw==", -1441841111).equals(var3) && var1 instanceof S08PacketPlayerPosLook) {
               this.triggered = true;
            } else if (S.d("LEIVvKKJ+XuExtLQckLvAEpgqkw=", 1155763038).equals(var3) && var1 instanceof S1EPacketRemoveEntityEffect) {
               this.triggered = true;
            }
         }
      }
   }

   public static boolean isActive() {
      return instance != null && instance.active;
   }
}
