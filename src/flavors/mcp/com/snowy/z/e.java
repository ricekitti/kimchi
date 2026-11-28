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

public final class e extends Mod {
   public static final String TARGET = S.d("tcJJp5KoqcgMpt1Q", 1779989522);
   public static final String ALL = S.d("FZyNdkfr", -1182149949);
   private final Property mode = this.mode(
      S.d("5gsi1qVfLQ8=", -475829133),
      S.d("nX55N8yyBnQ=", -283336751),
      S.d("R6oaJMxQyKjkKAUw", -126040417),
      new String[]{S.d("6Xu5hrm8fxPwN4FJ", 240374654), S.d("G1RpOvSC", 1388314447)},
      S.d(
         "fD8h1/OrOv+AipjmEJwkqgjpWupRyhA9vu7orZnvfkSca7dF2XzbUEEgvB0IQdUOPzL2ac/HMwrqAYfLGe/t2I3BcMHdKhuqazyOYo7OpTI2fV4QlXVJSae4pSyhc5VLo8WeLzTJfYyVjaJ6gZ/zfuQ2FGYYm3B0cUGmYbIr4dLNkJ7ypn+8DzB3RnDQ4g==",
         -1654751468
      )
   );
   private final Property delay = this.num(
      S.d("nLl/wq6IHJk=", -788021998),
      S.d("vDxY5jOkRU9Iqg==", 365522091),
      200,
      50,
      600,
      S.d("mgkPBA==", -1347582676),
      S.d("2ROYhAY7BXG4ZrwyoyCMLgnlm+JrtIsta5m8cmZtOT6YlRSfKCHG4u3RfRf58CsjVsmGS2FaT/WSFO06S6WYLj2AMS/v/rZk68JMXN4PdLw=", 1196974051)
   );
   private final Property minDistance = this.dec(
      S.d("FX+DCO59bzg=", -19472548),
      S.d("uHDoUmGCyLJhxgHFirm3Ms9R", 1484011592),
      2.6,
      0.0,
      4.0,
      S.d("bByVNln4S2f+W0vfQFI=", 2022348215),
      S.d("HTtT3Qbiea8fnrRRSpLvu1hSRDQHGdSgxpOALhyRWjjcQHesR0qonStBrUpl0TAnWi6d9TsuwDMl25wR4K8b9ADY0NcM5g==", 67836438)
   );
   private final Property maxDistance = this.dec(
      S.d("hdOsPurlWAs=", -99443087),
      S.d("lc1eDfJLa9K/pX8KT9SC1GQR", 1960094586),
      5.0,
      3.0,
      8.0,
      S.d("uCpQ+/BrRcBxUfcmrjo=", -1336760692),
      S.d("Ym66MsxeHqS3IOvBmjRbKFqxJAzRBOMV2fnAQOiMUPpOeO1dFoPqVvbb3cR1a5B1fb3FjJe4aLZ1Yd91VQ4pQQdrsycmAXWy", -70269764)
   );
   private final Property cooldown = this.num(
      S.d("xKdfEvGM/S4=", 899538876),
      S.d("R6Fk/jihr4IJmeMkuMTqFg==", -617784325),
      0,
      0,
      2000,
      S.d("icAurA==", 759132430),
      S.d("nBUawtzlMnweGAynPrdR0OjfLgO+2QmFvMzwLmRmQ6Yngg6/7pfJZuJZXJJHL+O/+C7rrP4qx3rLi9maru0fh+HH", 12355939)
   );
   private final Property leftClick = this.bool(
      S.d("BvsdzP3oXCRkkmdtNuvVzQSak0c=", 1384319246),
      S.d("6ukFCXnXIlJ5UmiTfAg4PDNuhbCV8jkDUNQ8XVFg0QksIg6X", 1218334461),
      true,
      S.d("tIg/K54oNQgvQ16KQR88wWlWTAgU5/Q2FPNLhndWcrwMrhMPBFE7ig8MjeZ0F41zObxSWEnkFzEhbZMEN54=", -25534085)
   );
   private final Property weapon = this.bool(
      S.d("+RuwpRMKRj0a2Qm2UbEswYbCdpw=", 57468822),
      S.d("I/02hp2Gqv1S+2OuNaoB/deqci/Uvv35wZcJeJGKpJ0=", 2073122771),
      false,
      S.d("n7Lepgym41CzC9IMfqTLFQ1IdKjPER7XMo+yEgvOcCJwhCaQtZgvo5gxK6UycSS1cQNMsBoNsQpsnfBZWlxF6A9J5xu5H1WAA6S+Nv8upWappuNzgzI/qZJJerk=", -1586769336)
   );
   private final Property hittable = this.bool(
      S.d("TEFeg4F6b27hWc8+JbX31Ihij8w=", 1754096442),
      S.d("rPPApeBJJSov2QNAFo65q0aO5PyRBYJsE0s=", 470559910),
      true,
      S.d("dN3Eu2QHTR3q44DKYTgZNgUJlpQCObmKPfXEJtg+/S2Bm1AeQB62V8Dn4ZDQ9AihqyaAs0CPVF9z8GeUWyMPm/MqaXIcdtnPbpkNnBR3STnlvkTkINNpbGBaThB7sA==", 119273350)
   );
   private final Property realPosition = this.bool(
      S.d("gp8TlZmkaZbuBblpNV4=", -931707995),
      S.d("yxqOFDo6IC3O2+c3f2LystVw4S/DkY1RjUQ=", -1356620169),
      true,
      S.d("4dZRkT6o5LIERfPLiVH3y0/eBDqqeR1bxkOxtTp72/CKaCxcHd955kdPd444lWEyIpVECPSYt8RS9g==", -1205263443)
   );
   private final Property glow = this.bool(
      S.d("An6x+c41vqkRzQE2aVk=", -437286042), S.d("Zb4Yp1HxF84=", -2123208065), true, S.d("6QHWctLZZY13O3apN1Mw79q4Ao/kLMGUk0D0Kg==", 1654651633)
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

   public e(Configuration var1) {
      super(
         var1,
         S.d("HQqpBQOvBqo88R0OwD3NcU8d", -38911369),
         S.d("Czupf2JQrMajHJe0", 1476987593),
         S.d(
            "8BsbCsKOLdzHeFXEFsCL7NoTOQ72Ray2whGxkT31B5FL4DE/mOzHM5uDKFblj5uslUnfuO7SGk3gBR/6yI0em/trJ2uQDRSW8VvjkZbL/WH3i8WaR2Y+3+sHH6lyyoBK+EjL3VzqdaoH3OXsMM28zvSu10e7M9U74olPGozZo+MFzG+AvqvIDRLcxVZd8Y8j7UirYRRuqpZdcA==",
            859647878
         )
      );
      this.shownWhen(this.glow, this.whenOn(this.realPosition));
      this.watcher = new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            e.this.onPacket(var1);
         }
      };
      InboundPackets.watch(this.watcher);
   }

   @Override
   public String suffix() {
      return this.delay.getInt(200) + S.d("UptOWA==", 1355170255);
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).getAction() == Action.ATTACK) {
         Minecraft var2 = Minecraft.getMinecraft();
         Entity var3 = ((C02PacketUseEntity)var1).getEntityFromWorld(var2.theWorld);
         if (var3 instanceof EntityPlayer && var3 != var2.thePlayer && !Bots.isBot(var2, (EntityPlayer)var3)) {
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
         Minecraft var2 = Minecraft.getMinecraft();
         EntityPlayerSP var3 = var2.thePlayer;
         EntityPlayer var4 = this.target;
         if (var3 != null && var4 != null) {
            if (!(var1 instanceof S08PacketPlayerPosLook)
               && !(var1 instanceof S40PacketDisconnect)
               && !(var1 instanceof S27PacketExplosion)
               && (!(var1 instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)var1).getEntityID() != var3.getEntityId())) {
               if (var1 instanceof S13PacketDestroyEntities) {
                  for (int var8 : ((S13PacketDestroyEntities)var1).getEntityIDs()) {
                     if (var8 == var4.getEntityId()) {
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
                     Entity var12 = var11.getEntity(var2.theWorld);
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
                     if (var18.getEntityId() != var4.getEntityId()) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = var18.getX() / 32.0;
                     var7 = var18.getY() / 32.0;
                     var9 = var18.getZ() / 32.0;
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
      this.realX = var1.serverPosX / 32.0;
      this.realY = var1.serverPosY / 32.0;
      this.realZ = var1.serverPosZ / 32.0;
   }

   private void start(final EntityPlayer var1) {
      final boolean var2 = S.d("kEvh4YhC", 1990860649).equals(this.mode.getString());
      this.hold = InboundPackets.hold(
         S.d("7QWl6GSZYn8Qdz38ghO+yCCD", 683427782),
         new InboundPackets.Rule() {
            @Override
            public boolean matches(Packet<?> var1x) {
               if (var2) {
                  return !e.passesThrough(var1x);
               } else {
                  return var1x instanceof S14PacketEntity
                     ? ((S14PacketEntity)var1x).getEntity(Minecraft.getMinecraft().theWorld) == var1
                     : var1x instanceof S18PacketEntityTeleport && ((S18PacketEntityTeleport)var1x).getEntityId() == var1.getEntityId();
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
      if (!var2.isDead && var2.deathTime <= 0 && !var1.capabilities.allowFlying) {
         if (System.currentTimeMillis() - this.targetAt > 1500L) {
            return false;
         }

         if (this.leftClick.getBoolean() && !Mouse.isButtonDown(0)) {
            return false;
         }

         if (this.weapon.getBoolean()) {
            ItemStack var3 = var1.getHeldItem();
            if (!Weapons.isWeapon(var3)) {
               return false;
            }
         }

         return !this.hittable.getBoolean() || var2.hurtTime <= 1;
      } else {
         return false;
      }
   }

   private static double reach(EntityPlayerSP var0, EntityPlayer var1, double var2, double var4, double var6) {
      double var8 = var1.width / 2.0;
      Vec3 var10 = new Vec3(var0.posX, var0.posY + var0.getEyeHeight(), var0.posZ);
      double var11 = Math.max(var2 - var8, Math.min(var10.xCoord, var2 + var8));
      double var13 = Math.max(var4, Math.min(var10.yCoord, var4 + var1.height));
      double var15 = Math.max(var6 - var8, Math.min(var10.zCoord, var6 + var8));
      return var10.distanceTo(new Vec3(var11, var13, var15));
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START) {
         InboundPackets.Hold var3 = this.hold;
         if (this.on() && var2.thePlayer != null && var2.theWorld != null) {
            EntityPlayer var4 = this.target;
            if (var4 == null || !var4.isDead && var2.theWorld.getEntityByID(var4.getEntityId()) == var4 && System.currentTimeMillis() - this.targetAt <= 3000L) {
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
         double var3 = var2.width / 2.0 + 0.05;
         AxisAlignedBB var5 = WorldDraw.relative(
            new AxisAlignedBB(this.realX - var3, this.realY, this.realZ - var3, this.realX + var3, this.realY + var2.height + 0.1, this.realZ + var3)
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
