package com.snowy.script;

import com.mojang.authlib.properties.Property;
import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;

public class NetworkPlayer {
   final C_97147141 info;

   NetworkPlayer(C_97147141 var1) {
      this.info = var1;
   }

   public static void clearCache() {
   }

   public String getName() {
      return this.info.m_15269411().getName();
   }

   public String getDisplayName() {
      return this.info.m_93267006() != null ? this.info.m_93267006().m_42269114() : C_97595263.m_12027240(this.info.m_04726704(), this.getName());
   }

   public boolean isSelf() {
      return Teams.isSelf(Minecraft.m_20213497(), this.info);
   }

   public boolean isTeammate() {
      return Teams.isTeammate(Minecraft.m_20213497(), this.info);
   }

   public int getPing() {
      return this.info.m_77971615();
   }

   public String getUUID() {
      return this.info.m_15269411().getId() == null ? "" : this.info.m_15269411().getId().toString();
   }

   public String getCape() {
      return this.info.m_32742639() == null ? null : this.info.m_32742639().toString();
   }

   public String getSkinData() {
      Iterator var1 = this.info.m_15269411().getProperties().get(S.d("mp2Dz9NebHDJCGUiSUTAVw==", 1317053754)).iterator();
      if (var1.hasNext()) {
         Property var2 = (Property)var1.next();
         return var2.getValue();
      } else {
         return null;
      }
   }
}
