package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import com.snowy.util.TickActions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.MovingObjectPosition;

final class Recovered_2f {
   private final Property reduce;
   private int window;
   private boolean attacking;
   private static final int WINDOW_TICKS = 3;

   boolean isAttacking() {
      return this.attacking;
   }

   Recovered_2f(Configuration var1, String var2) {
      this.reduce = var1.get(
         var2,
         S.d("xzCGrOI0lzNGgXba", 1104370062),
         true,
         S.d(
            "JwwAv2lpn6h84UWNEWn6xvEJeM/kKK2ePv6vPrrFychCBKRDJh55ornPx7ZDZL03/SzENIbeLK/RVC8PqunkUrUXnYHdi4L+3LsxetwnP/nNgRbvaGre+mm/Uv6GCaKb8AyR0/1OOVPUjaRAYhCL4NbYqZPqI+bGKX0U5oVkxbs/sXOM1jaTRyhNWDm0/gk7B5nnSKelG/1yBw==",
            -1656817672
         )
      );

      for (String var6 : new String[]{
         S.d("lP27E2GF/1YChumvAFx7fz9YfzXwNtPzphtyddm0g18rl7V0nag=", -1846059585),
         S.d("J3bQ4Fe4LYrsSCEeULYwA2e1qUtpIK7TBokIDhM70IvpE+ylJxWd8QFP4b4DVul4xtRfHA==", 1059715078),
         S.d("qe89Z5Ygh5wIEv0tkugnaMj3iP8eF/XpAbutZNa1LxzlzbSImMKuC222HZqLWh7v8OrtQu0kj4A=", 1199903605),
         S.d("jIhX7SjEL4p0cVQlojwI6QaBl19FmJ28dZsG/b4aJ6lYlcsEAFw=", -2073604332),
         S.d("7Gz2V5ZIDrvsdunpfmNhaJ/LHtYZVqHACdggQw==", -76667603),
         S.d("a0QjR4mLpDHcNMUvQubgRP/ttF35+Phmjvibz+ulvKmLWw==", 669182202),
         S.d("N9QD+WVIX3Hh/vF3HyGuHlvYjsE=", -532068055),
         S.d("Vsmpd3Evv4Dr7qPLlUIOG2cZqTVK0qkt67wh0Q==", 491991783)
      }) {
         var1.getCategory(var2).remove(var6);
      }
   }

   Property reduceProp() {
      return this.reduce;
   }

   void reset() {
      this.window = 0;
   }

   void closeWindow() {
      this.window = 0;
   }

   void onVelocity(S12PacketEntityVelocity var1) {
      if (this.reduce.getBoolean()) {
         this.window = 3;
      }
   }

   void onPreUpdate() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g == null || var1.field_71441_e == null || var1.field_71439_g.field_70128_L) {
         this.reset();
      } else if (this.window > 0 && var1.field_71462_r == null) {
         this.window--;
         if (!TickActions.busy()) {
            EntityPlayer var2 = crosshairTarget(3.0);
            if (this.isValidReductionTarget(var2)) {
               this.attacking = true;

               try {
                  var1.field_71439_g.func_71038_i();
                  var1.field_71442_b.func_78764_a(var1.field_71439_g, var2);
               } finally {
                  this.attacking = false;
               }
            }
         }
      }
   }

   private boolean isValidReductionTarget(EntityLivingBase var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1 == null || var1 == var3 || var1.field_70128_L || var1.field_70725_aQ != 0) {
         return false;
      } else if (var3.func_71039_bw()) {
         return false;
      } else if (GameAccess.isInWeb(var3)) {
         return false;
      } else {
         return var3.field_70701_bs == 0.0F && var3.field_70702_br == 0.0F ? false : var3.func_70051_ag();
      }
   }

   private static EntityPlayer crosshairTarget(double var0) {
      Minecraft var2 = Minecraft.func_71410_x();
      MovingObjectPosition var3 = var2.field_71476_x;
      Entity var4 = var3 != null ? var3.field_72308_g : null;
      if (!(var4 instanceof EntityPlayer)) {
         return null;
      }

      EntityPlayer var5 = (EntityPlayer)var4;
      return isValidTarget(var5) && withinRange(var5, var0) ? var5 : null;
   }

   private static boolean isValidTarget(EntityPlayer var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      return var0 != null
         && var0 != var1.field_71439_g
         && !var0.field_70128_L
         && var0.field_70725_aQ == 0
         && !Teams.isTeammate(var1, var0)
         && !Bots.isBot(var1, var0);
   }

   private static boolean withinRange(EntityPlayer var0, double var1) {
      return Minecraft.func_71410_x().field_71439_g.func_70068_e(var0) <= var1 * var1;
   }

   static boolean isAttack(Packet<?> var0) {
      return var0 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var0).func_149565_c() == Action.ATTACK;
   }
}
