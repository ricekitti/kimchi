package com.snowy.z;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;

public final class Recovered_29 {
   private Recovered_29() {
   }

   public static Collection<NetworkPlayerInfo> getNetworkPlayers() {
      Minecraft var0 = Minecraft.func_71410_x();
      return var0.field_71439_g == null ? Collections.emptyList() : var0.field_71439_g.field_71174_a.func_175106_d();
   }

   public static String getUuid(NetworkPlayerInfo var0) {
      return var0.func_178845_a().getId().toString();
   }

   public static String getName(NetworkPlayerInfo var0) {
      return var0.func_178845_a().getName();
   }

   public static int getPing(NetworkPlayerInfo var0) {
      return var0.func_178853_c();
   }

   public static String getDisplayName(NetworkPlayerInfo var0) {
      IChatComponent var1 = var0.func_178854_k();
      if (var1 != null) {
         return var1.func_150254_d();
      }

      ScorePlayerTeam var2 = var0.func_178850_i();
      return ScorePlayerTeam.func_96667_a(var2, var0.func_178845_a().getName());
   }
}
