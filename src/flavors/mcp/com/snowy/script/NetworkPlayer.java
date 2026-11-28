package com.snowy.script;

import com.mojang.authlib.properties.Property;
import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;

public class NetworkPlayer {
   final NetworkPlayerInfo info;

   NetworkPlayer(NetworkPlayerInfo var1) {
      this.info = var1;
   }

   public static void clearCache() {
   }

   public String getName() {
      return this.info.getGameProfile().getName();
   }

   public String getDisplayName() {
      return this.info.getDisplayName() != null
         ? this.info.getDisplayName().getFormattedText()
         : ScorePlayerTeam.formatPlayerName(this.info.getPlayerTeam(), this.getName());
   }

   public boolean isSelf() {
      return Teams.isSelf(Minecraft.getMinecraft(), this.info);
   }

   public boolean isTeammate() {
      return Teams.isTeammate(Minecraft.getMinecraft(), this.info);
   }

   public int getPing() {
      return this.info.getResponseTime();
   }

   public String getUUID() {
      return this.info.getGameProfile().getId() == null ? "" : this.info.getGameProfile().getId().toString();
   }

   public String getCape() {
      return this.info.getLocationCape() == null ? null : this.info.getLocationCape().toString();
   }

   public String getSkinData() {
      Iterator var1 = this.info.getGameProfile().getProperties().get(S.d("6GwtH9BiG305FecP0+7BBw==", 1735494743)).iterator();
      if (var1.hasNext()) {
         Property var2 = (Property)var1.next();
         return var2.getValue();
      } else {
         return null;
      }
   }
}
