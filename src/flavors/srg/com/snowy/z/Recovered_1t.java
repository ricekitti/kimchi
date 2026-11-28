package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.InboundPackets;
import com.snowy.util.Weapons;
import com.snowy.util.WorldDraw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S14PacketEntity.S16PacketEntityLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Mouse;

public final class Recovered_1t extends Mod {
   public static final String TARGET = S.d("1RT7pHxAQa+uBehw", -498667132);
   public static final String ALL = S.d("XtqyUKMO", -213304993);
   private final Property mode = this.mode(
      S.d("H2iqjVMDtkM=", -269436869),
      S.d("7Cg5cBJU1+s=", 1625843377),
      S.d("CFBgzkdT6xZv5bkN", -874697479),
      new String[]{S.d("9kWnX7fQwYJdIkQg", 97836318), S.d("aI1zGzBY", -148295003)},
      S.d(
         "K1ivOl/uWn/9KuB9yvYrMSd/Tmcw9fh0IsntyipvidE2ADSp5sfJplqQGX2zN+oDhHmV8O9691XUEEhDnMA+RmhgdV1rvyeHUy9N/XpCdSg991Rv6lRRTEcf1TFIGku1HpEJiYAbKDUfCMIuzXQ7cWWDcPBXe71V33Yby1eZJLK7z8KgHJQQrdmVFCWZ9g==",
         370576302
      )
   );
   private final Property delay = this.num(
      S.d("F0/jc0C/aDg=", -1711461277),
      S.d("HOfqkbiwA6A3pQ==", 203503698),
      200,
      50,
      600,
      S.d("N2Iw+g==", 1216859354),
      S.d("nk+KCf5l4oPhn4HYCkJeYCEH33P9CQ3OCup6tmdMgPCmsKfaSFyfO7PI19Ebzc1Qfo4OrbS6Um942YIu3Ed1iPKy14M9vXgxKTTgW7KqBDI=", 92105482)
   );
   private final Property minDistance = this.dec(
      S.d("TB9sfcmid5U=", -1123999365),
      S.d("QYCOXyUxiG4bs4xah99XcidN", 1292719344),
      2.6,
      0.0,
      4.0,
      S.d("MH99JDq5yRSwr04h274=", -1880706810),
      S.d("gaSFi7UPvmE+TnIevSg6K2MWsbOx+UbPvq03FHrCI8W+AnwMmOng6tFWwES72f9FzyTCw/AYqdxgaM3+F7L3K7LF6ddp+Q==", -68018924)
   );
   private final Property maxDistance = this.dec(
      S.d("e+mjbHic8Ag=", -784234828),
      S.d("K0seswKeK6LFwmS+iM+QKzqt", -1516976450),
      5.0,
      3.0,
      8.0,
      S.d("BR4kHViZdxvMeFX6aA0=", -837019535),
      S.d("ipiqlnx8ilmrWzNshL05tIDFIdcVgdN3SEJv9wvZFCOtLgtqpD9envIqKdOR+n4e336bG3qP1TCCY1kGvFN5+Xjl82nK0ZVc", -140021487)
   );
   private final Property cooldown = this.num(
      S.d("n0pw54NykSo=", 1661480450),
      S.d("Z5PEe1czpZD8Ci2L9MmHLQ==", 870364718),
      0,
      0,
      2000,
      S.d("/inghQ==", 605952020),
      S.d("JkVZjmMJCSyrx68OdUwLH24fCMDFzaW2+OgvwP/o/rOfBqgRYfcLrmXTAMI7NWPPsv3/U+t6uJaEp6tncOSb0DXr", -1062666179)
   );
   private final Property leftClick = this.bool(
      S.d("8BAeh1thmn9Z02HAq0M8O55IuF0=", 1841099144),
      S.d("RZfpFf3GKNfrcSysqZhKBT/GqyA4+epAH6mIHV7CdBgTiqSB", -1577003769),
      true,
      S.d("ZuIcFiaUOs/Oafo8ktulBXfbH4Y3r1CzGco+Gf9UQdb25RbJ/OlJyG5+Gxz5lXUxQHp2TmQl6ubD7fw4xT4=", -1900141969)
   );
   private final Property weapon = this.bool(
      S.d("3lCRyC4XO3ZFeHNPafFsyEeuA04=", -708449009),
      S.d("u7NcWPoIXy4XsK+gVB9/QCGyKTxttQVmIh8wWV+tcX0=", 1851800470),
      false,
      S.d("iMmqfB1Gr/gkfEvwMVcRmbdXfDCwgM568kzFilfx00IUPE/36FuqPjAsvOD4dLIII2XvHPq3haiVxwjwlLJgbfF8fzLWk6WGtdYYPPz8BqylUjCUTxgZk/n52/M=", 120355140)
   );
   private final Property hittable = this.bool(
      S.d("YGN0zv9jHyzQJRL1mhYhqxUlQqY=", -809872743),
      S.d("BFZ+AmGSxG4aAoGrWidiUcJ8hhc8fZP1ITg=", -1059990847),
      true,
      S.d("5H1A94+KIHjeP1WeHmKEZYSeX2/RPIuPzmB+FdGjGk7fdXD5bvAuwMKlBd9HfgGSr12QHfQu0M4a2NpVtrc4w4XCevWcb79mIeyQPSEEKw/WQIFw6QC1BqU27d2hMw==", -535717422)
   );
   private final Property realPosition = this.bool(
      S.d("Hg1F0h8wTL/bAP9o/Nk=", -1589640644),
      S.d("nQZ0VqHEujJCLk6gzHf2NicdDrFL0lepA0U=", -2043685736),
      true,
      S.d("IM8eRt5KT+tGgj6Im+xp8TKNVtZAMpbML3xBdH3GmozWVUr4oJRovGODRZ7/Q8bxV15JpR21/hWEIA==", 1317447951)
   );
   private final Property glow = this.bool(
      S.d("aNjlHuD1PRo3J49OwzM=", -359673932), S.d("HWTL2Z19NvE=", -859247614), true, S.d("BlA2xLqL1pCah4hOTjJhd8kKCl8OUxuvmXMt5Q==", 1029373682)
   );
   private volatile EntityPlayer target;
   private volatile long targetAt;
   private volatile double realX;
   private volatile double realY;
   private volatile double realZ;
   private volatile InboundPackets.Hold hold;
   private volatile long releasedAt;
   private volatile boolean flushNow;
   private final InboundPackets.Watcher watcher;

   public Recovered_1t(Configuration var1) {
      super(
         var1,
         S.d("JTQTBsqWABFR6+CIWdOphfIe", 1797910516),
         S.d("72NQLzw+w65vHmS5", -866635051),
         S.d(
            "BB1gNboawj7QUVkW7aAwPB6jVdkXiLoTX3tOimopp93z2beyJMTkljV6IIx1OiEi50cWaAzCVNZtfNJ01taz77HBKjBFBRRXiv6dzXWMeHGPXt5okHpXbixxNCZ1/QptrHyHF47NiD0N65ja0ZLkEAslaPjzXVZtQchHSqRZFt76ctTyCY5FuTlzeTz80u9lLua/Ar+3llnacQ==",
            -72379943
         )
      );
      this.shownWhen(this.glow, this.whenOn(this.realPosition));
      this.watcher = new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_1t.this.onPacket(var1);
         }
      };
      InboundPackets.watch(this.watcher);
   }

   @Override
   public String suffix() {
      return this.delay.getInt(200) + S.d("J8T+DQ==", 1505402942);
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).func_149565_c() == Action.ATTACK) {
         Minecraft var2 = Minecraft.func_71410_x();
         Entity var3 = ((C02PacketUseEntity)var1).func_149564_a(var2.field_71441_e);
         if (var3 instanceof EntityPlayer && var3 != var2.field_71439_g && !Bots.isBot(var2, (EntityPlayer)var3)) {
            if (this.target != var3) {
               this.letGo();
               this.target = (EntityPlayer)var3;
            }

            this.targetAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private void onPacket(Packet<?> var1) {
      if (this.on()) {
         Minecraft var2 = Minecraft.func_71410_x();
         EntityPlayerSP var3 = var2.field_71439_g;
         EntityPlayer var4 = this.target;
         if (var3 != null && var4 != null) {
            if (!(var1 instanceof S08PacketPlayerPosLook)
               && !(var1 instanceof S40PacketDisconnect)
               && !(var1 instanceof S27PacketExplosion)
               && (!(var1 instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)var1).func_149412_c() != var3.func_145782_y())) {
               if (var1 instanceof S13PacketDestroyEntities) {
                  for (int var8 : ((S13PacketDestroyEntities)var1).func_149098_c()) {
                     if (var8 == var4.func_145782_y()) {
                        this.release();
                        return;
                     }
                  }
               } else {
                  double var5;
                  double var7;
                  double var9;
                  if (var1 instanceof S14PacketEntity) {
                     S14PacketEntity var11 = (S14PacketEntity)var1;
                     Entity var12 = var11.func_149065_a(var2.field_71441_e);
                     if (var12 != var4 || var11.func_149062_c() == 0 && var11.func_149061_d() == 0 && var11.func_149064_e() == 0) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = this.realX + var11.func_149062_c() / 32.0;
                     var7 = this.realY + var11.func_149061_d() / 32.0;
                     var9 = this.realZ + var11.func_149064_e() / 32.0;
                  } else {
                     if (!(var1 instanceof S18PacketEntityTeleport)) {
                        return;
                     }

                     S18PacketEntityTeleport var18 = (S18PacketEntityTeleport)var1;
                     if (var18.func_149451_c() != var4.func_145782_y()) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = var18.func_149449_d() / 32.0;
                     var7 = var18.func_149448_e() / 32.0;
                     var9 = var18.func_149446_f() / 32.0;
                  }

                  double var19 = reach(var3, var4, this.realX, this.realY, this.realZ);
                  double var13 = reach(var3, var4, var5, var7, var9);
                  this.realX = var5;
                  this.realY = var7;
                  this.realZ = var9;
                  boolean var15 = var13 > var19
                     && var13 <= this.maxDistance.getDouble(5.0)
                     && var13 > this.minDistance.getDouble(2.6)
                     && this.conditions(var3, var4);
                  if (var15) {
                     if (this.hold == null && System.currentTimeMillis() - this.releasedAt >= this.cooldown.getInt(0)) {
                        this.start(var4);
                     }
                  } else if (this.hold != null) {
                     this.release();
                  }
               }
            } else {
               this.release();
            }
         }
      }
   }

   private void syncReal(EntityPlayer var1) {
      this.realX = var1.field_70118_ct / 32.0;
      this.realY = var1.field_70117_cu / 32.0;
      this.realZ = var1.field_70116_cv / 32.0;
   }

   private void start(final EntityPlayer var1) {
      final boolean var2 = S.d("g07IqQbY", -1753015241).equals(this.mode.getString());
      this.hold = InboundPackets.hold(
         S.d("OZd98rD8kDEOryWRcTf7U33/", -902482674),
         new InboundPackets.Rule() {
            @Override
            public boolean matches(Packet<?> var1x) {
               if (var2) {
                  return !Recovered_1t.passesThrough(var1x);
               } else {
                  return var1x instanceof S14PacketEntity
                     ? ((S14PacketEntity)var1x).func_149065_a(Minecraft.func_71410_x().field_71441_e) == var1
                     : var1x instanceof S18PacketEntityTeleport && ((S18PacketEntityTeleport)var1x).func_149451_c() == var1.func_145782_y();
               }
            }
         }
      );
   }

   private static boolean passesThrough(Packet<?> var0) {
      return var0 instanceof S02PacketChat
         || var0 instanceof S06PacketUpdateHealth
         || var0 instanceof S16PacketEntityLook
         || var0 instanceof S19PacketEntityStatus
         || var0 instanceof S22PacketMultiBlockChange
         || var0 instanceof S23PacketBlockChange
         || var0 instanceof S29PacketSoundEffect
         || var0 instanceof S2APacketParticles
         || var0 instanceof S3BPacketScoreboardObjective
         || var0 instanceof S3CPacketUpdateScore
         || var0 instanceof S3DPacketDisplayScoreboard
         || var0 instanceof S3EPacketTeams;
   }

   private boolean conditions(EntityPlayerSP var1, EntityPlayer var2) {
      if (!var2.field_70128_L && var2.field_70725_aQ <= 0 && !var1.field_71075_bZ.field_75101_c) {
         if (System.currentTimeMillis() - this.targetAt > 1500L) {
            return false;
         }

         if (this.leftClick.getBoolean() && !Mouse.isButtonDown(0)) {
            return false;
         }

         if (this.weapon.getBoolean()) {
            ItemStack var3 = var1.func_70694_bm();
            if (!Weapons.isWeapon(var3)) {
               return false;
            }
         }

         return !this.hittable.getBoolean() || var2.field_70737_aN <= 1;
      } else {
         return false;
      }
   }

   private static double reach(EntityPlayerSP var0, EntityPlayer var1, double var2, double var4, double var6) {
      double var8 = var1.field_70130_N / 2.0;
      Vec3 var10 = new Vec3(var0.field_70165_t, var0.field_70163_u + var0.func_70047_e(), var0.field_70161_v);
      double var11 = Math.max(var2 - var8, Math.min(var10.field_72450_a, var2 + var8));
      double var13 = Math.max(var4, Math.min(var10.field_72448_b, var4 + var1.field_70131_O));
      double var15 = Math.max(var6 - var8, Math.min(var10.field_72449_c, var6 + var8));
      return var10.func_72438_d(new Vec3(var11, var13, var15));
   }

   private void release() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      if (var1 != null) {
         var1.release();
         this.releasedAt = System.currentTimeMillis();
      }
   }

   private void letGo() {
      this.release();
      this.target = null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START) {
         InboundPackets.Hold var3 = this.hold;
         if (this.on() && var2.field_71439_g != null && var2.field_71441_e != null) {
            EntityPlayer var4 = this.target;
            if (var4 == null
               || !var4.field_70128_L && var2.field_71441_e.func_73045_a(var4.func_145782_y()) == var4 && System.currentTimeMillis() - this.targetAt <= 3000L) {
               if (var3 != null) {
                  if (var3.isActive()) {
                     var3.flushOlderThan(this.delay.getInt(200));
                  } else {
                     this.hold = null;
                  }
               }
            } else {
               this.letGo();
            }
         } else {
            this.letGo();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      EntityPlayer var2 = this.target;
      if (this.on() && this.realPosition.getBoolean() && this.hold != null && var2 != null) {
         double var3 = var2.field_70130_N / 2.0 + 0.05;
         AxisAlignedBB var5 = WorldDraw.relative(
            new AxisAlignedBB(this.realX - var3, this.realY, this.realZ - var3, this.realX + var3, this.realY + var2.field_70131_O + 0.1, this.realZ + var3)
         );
         int var6 = WorldDraw.themeTop();
         int var7 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var5, WorldDraw.withAlpha(var6, 34), WorldDraw.withAlpha(var7, 16));
         WorldDraw.box(var5, var6, var7, 0.85F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.letGo();
   }
}
