package com.snowy.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;

public final class BufferPackets {
   private BufferPackets() {
   }

   public static boolean isConnection(Packet<?> var0) {
      return var0 instanceof S00PacketKeepAlive || var0 instanceof S48PacketResourcePackSend;
   }

   public static boolean isChat(Packet<?> var0) {
      return var0 instanceof S02PacketChat || var0 instanceof S45PacketTitle;
   }

   public static boolean isBlockChange(Packet<?> var0) {
      return var0 instanceof S21PacketChunkData
         || var0 instanceof S22PacketMultiBlockChange
         || var0 instanceof S23PacketBlockChange
         || var0 instanceof S24PacketBlockAction
         || var0 instanceof S25PacketBlockBreakAnim
         || var0 instanceof S26PacketMapChunkBulk
         || var0 instanceof S28PacketEffect
         || var0 instanceof S35PacketUpdateTileEntity
         || var0 instanceof S33PacketUpdateSign;
   }

   public static boolean isHealth(Packet<?> var0) {
      return var0 instanceof S06PacketUpdateHealth
         || var0 instanceof S1CPacketEntityMetadata
         || var0 instanceof S1DPacketEntityEffect
         || var0 instanceof S1EPacketRemoveEntityEffect
         || var0 instanceof S20PacketEntityProperties
         || var0 instanceof S19PacketEntityStatus;
   }

   public static boolean isEntity(Packet<?> var0) {
      if (var0 instanceof S12PacketEntityVelocity) {
         EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
         return var1 == null || ((S12PacketEntityVelocity)var0).func_149412_c() != var1.func_145782_y();
      } else {
         return var0 instanceof S0CPacketSpawnPlayer
            || var0 instanceof S0FPacketSpawnMob
            || var0 instanceof S0EPacketSpawnObject
            || var0 instanceof S10PacketSpawnPainting
            || var0 instanceof S11PacketSpawnExperienceOrb
            || var0 instanceof S2CPacketSpawnGlobalEntity
            || var0 instanceof S13PacketDestroyEntities
            || var0 instanceof S14PacketEntity
            || var0 instanceof S18PacketEntityTeleport
            || var0 instanceof S19PacketEntityHeadLook
            || var0 instanceof S0BPacketAnimation
            || var0 instanceof S0APacketUseBed
            || var0 instanceof S1BPacketEntityAttach
            || var0 instanceof S1CPacketEntityMetadata
            || var0 instanceof S04PacketEntityEquipment
            || var0 instanceof S1DPacketEntityEffect
            || var0 instanceof S1EPacketRemoveEntityEffect
            || var0 instanceof S20PacketEntityProperties
            || var0 instanceof S19PacketEntityStatus
            || var0 instanceof S0DPacketCollectItem;
      }
   }

   public static boolean isScoreboard(Packet<?> var0) {
      return var0 instanceof S3BPacketScoreboardObjective
         || var0 instanceof S3CPacketUpdateScore
         || var0 instanceof S3DPacketDisplayScoreboard
         || var0 instanceof S3EPacketTeams
         || var0 instanceof S38PacketPlayerListItem
         || var0 instanceof S47PacketPlayerListHeaderFooter;
   }

   public static boolean isSound(Packet<?> var0) {
      return var0 instanceof S29PacketSoundEffect || var0 instanceof S28PacketEffect;
   }

   public static boolean isAnyTracked(Packet<?> var0) {
      return isChat(var0) || isBlockChange(var0) || isHealth(var0) || isEntity(var0) || isScoreboard(var0) || isSound(var0);
   }

   public static boolean isLive(Packet<?> var0) {
      return var0 instanceof S00PacketKeepAlive
         || var0 instanceof S40PacketDisconnect
         || var0 instanceof S48PacketResourcePackSend
         || var0 instanceof S46PacketSetCompressionLevel
         || var0 instanceof S06PacketUpdateHealth
         || var0 instanceof S1FPacketSetExperience
         || var0 instanceof S07PacketRespawn
         || var0 instanceof S2BPacketChangeGameState
         || var0 instanceof S03PacketTimeUpdate
         || var0 instanceof S02PacketChat
         || var0 instanceof S45PacketTitle
         || var0 instanceof S29PacketSoundEffect
         || var0 instanceof S28PacketEffect
         || var0 instanceof S2APacketParticles
         || var0 instanceof S19PacketEntityStatus
         || var0 instanceof S04PacketEntityEquipment
         || var0 instanceof S0BPacketAnimation
         || var0 instanceof S0DPacketCollectItem
         || var0 instanceof S1DPacketEntityEffect
         || var0 instanceof S1EPacketRemoveEntityEffect
         || var0 instanceof S38PacketPlayerListItem
         || var0 instanceof S3BPacketScoreboardObjective
         || var0 instanceof S3CPacketUpdateScore
         || var0 instanceof S3DPacketDisplayScoreboard
         || var0 instanceof S3EPacketTeams
         || var0 instanceof S47PacketPlayerListHeaderFooter
         || var0 instanceof S44PacketWorldBorder
         || var0 instanceof S34PacketMaps
         || var0 instanceof S33PacketUpdateSign
         || var0 instanceof S37PacketStatistics
         || var0 instanceof S41PacketServerDifficulty
         || var0 instanceof S42PacketCombatEvent
         || var0 instanceof S2CPacketSpawnGlobalEntity;
   }

   public static boolean isSelfKnockback(Packet<?> var0) {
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

   public static boolean isSignificantExplosion(Packet<?> var0) {
      if (!(var0 instanceof S27PacketExplosion)) {
         return false;
      }

      S27PacketExplosion var1 = (S27PacketExplosion)var0;
      double var2 = var1.func_149149_c();
      double var4 = var1.func_149144_d();
      double var6 = var1.func_149147_e();
      return var2 * var2 + var4 * var4 + var6 * var6 > 1.0E-6;
   }
}
