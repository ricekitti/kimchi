package com.snowy.script;

import com.mojang.authlib.properties.Property;
import com.snowy.auth.S;
import com.snowy.util.Teams;
import java.util.Iterator;

public class NetworkPlayer {
   final bdc info;

   NetworkPlayer(bdc var1) {
      this.info = var1;
   }

   public static void clearCache() {
   }

   public String getName() {
      return this.info.a().getName();
   }

   public String getDisplayName() {
      return this.info.k() != null ? this.info.k().d() : aul.a(this.info.i(), this.getName());
   }

   public boolean isSelf() {
      return Teams.isSelf(ave.A(), this.info);
   }

   public boolean isTeammate() {
      return Teams.isTeammate(ave.A(), this.info);
   }

   public int getPing() {
      return this.info.c();
   }

   public String getUUID() {
      return this.info.a().getId() == null ? "" : this.info.a().getId().toString();
   }

   public String getCape() {
      return this.info.h() == null ? null : this.info.h().toString();
   }

   public String getSkinData() {
      Iterator var1 = this.info.a().getProperties().get(S.d("w/3jHrQZBPT0MrxKpLABCg==", 1021197020)).iterator();
      if (var1.hasNext()) {
         Property var2 = (Property)var1.next();
         return var2.getValue();
      } else {
         return null;
      }
   }
}
