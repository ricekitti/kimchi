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
      return this.info.func_178845_a().getName();
   }

   public String getDisplayName() {
      return this.info.func_178854_k() != null
         ? this.info.func_178854_k().func_150254_d()
         : ScorePlayerTeam.func_96667_a(this.info.func_178850_i(), this.getName());
   }

   public boolean isSelf() {
      return Teams.isSelf(Minecraft.func_71410_x(), this.info);
   }

   public boolean isTeammate() {
      return Teams.isTeammate(Minecraft.func_71410_x(), this.info);
   }

   public int getPing() {
      return this.info.func_178853_c();
   }

   public String getUUID() {
      return this.info.func_178845_a().getId() == null ? "" : this.info.func_178845_a().getId().toString();
   }

   public String getCape() {
      return this.info.func_178861_h() == null ? null : this.info.func_178861_h().toString();
   }

   public String getSkinData() {
      Iterator var1 = this.info.func_178845_a().getProperties().get(S.d("WqAu1b676gWj8ENUfi5Yaw==", -534375051)).iterator();
      if (var1.hasNext()) {
         Property var2 = (Property)var1.next();
         return var2.getValue();
      } else {
         return null;
      }
   }
}
