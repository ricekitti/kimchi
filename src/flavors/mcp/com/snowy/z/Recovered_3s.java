package com.snowy.z;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;

public final class Recovered_3s {
   private Recovered_3s() {
   }

   public static Collection<NetworkPlayerInfo> getNetworkPlayers() {
      Minecraft var0 = Minecraft.getMinecraft();
      return var0.thePlayer == null ? Collections.emptyList() : var0.thePlayer.sendQueue.getPlayerInfoMap();
   }

   public static String getUuid(NetworkPlayerInfo var0) {
      return var0.getGameProfile().getId().toString();
   }

   public static String getName(NetworkPlayerInfo var0) {
      return var0.getGameProfile().getName();
   }

   public static int getPing(NetworkPlayerInfo var0) {
      return var0.getResponseTime();
   }

   public static String getDisplayName(NetworkPlayerInfo var0) {
      IChatComponent var1 = var0.getDisplayName();
      if (var1 != null) {
         return var1.getFormattedText();
      }

      ScorePlayerTeam var2 = var0.getPlayerTeam();
      return ScorePlayerTeam.formatPlayerName(var2, var0.getGameProfile().getName());
   }
}
