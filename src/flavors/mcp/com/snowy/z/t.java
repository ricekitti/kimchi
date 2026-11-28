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

final class t {
   private final Property reduce;
   private int window;
   private boolean attacking;
   private static final int WINDOW_TICKS = 3;

   boolean isAttacking() {
      return this.attacking;
   }

   t(Configuration var1, String var2) {
      this.reduce = var1.get(
         var2,
         S.d("yXUMElJr8LxCTIXG", 1931229152),
         true,
         S.d(
            "carHtpYQazNDEYQHKjYuq1yWUQksahJF0DUy/1oIzWx7AIvgvuOC+YZxAW6BTDs9jIHJKdQETUUB8XuPJ6qfnEjKULt1/Gp7WfOgHag4pJAEBKeF8L8a8P7NNECWg94l9WYr1LhkZlm56E94IXwNOvVpGR9CvVugazSWvYIUXQGRu9TO2003nWJNWC6ZsiLMYIXpHra/l1ProQ==",
            -1825713117
         )
      );

      for (String var6 : new String[]{
         S.d("hK51ZKz4aBw/JHsk8YPZRQAfqJ/h30VAFB8D2Vio365czm+HK4c=", -1836457044),
         S.d("UqapwrPjcLCrNu6A8FK4JePrT6fIEcfMjU89y84Ttq38NNMybJaJzsDlVLROITGeXyE7jQ==", 266548775),
         S.d("gleqecZpNtkegbF0O5fk+fKXybZOiOVxZQYtidn2C0Go0zjoUmvacMvI+Aknh+6ujKM5yusRX8Q=", -1489632554),
         S.d("vpHFvW+lgwifT7uiMpIolZOEwwGkerf9mZh05oUF2zF95Rf1LGU=", -1433615703),
         S.d("8lwHZWjJIakNW8b/lNEXFFQlZEw5kagcjTa79g==", 1942674017),
         S.d("rnPm9dtCOI7K9lI6VJfAE0v1P+RmFOP3s7idZNqE8muPvw==", 1600857435),
         S.d("xwTPbxA5d2Qm+KZIoahZQe2gCK8=", 1776204273),
         S.d("hRzP6sjKTDjdcdQ72j2oemMNZNukdEnGGY+S6Q==", 1850273932)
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
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer == null || var1.theWorld == null || var1.thePlayer.isDead) {
         this.reset();
      } else if (this.window > 0 && var1.currentScreen == null) {
         this.window--;
         if (!TickActions.busy()) {
            EntityPlayer var2 = crosshairTarget(3.0);
            if (this.isValidReductionTarget(var2)) {
               this.attacking = true;

               try {
                  var1.thePlayer.swingItem();
                  var1.playerController.attackEntity(var1.thePlayer, var2);
               } finally {
                  this.attacking = false;
               }
            }
         }
      }
   }

   private boolean isValidReductionTarget(EntityLivingBase var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1 == null || var1 == var3 || var1.isDead || var1.deathTime != 0) {
         return false;
      } else if (var3.isUsingItem()) {
         return false;
      } else if (GameAccess.isInWeb(var3)) {
         return false;
      } else {
         return var3.moveForward == 0.0F && var3.moveStrafing == 0.0F ? false : var3.isSprinting();
      }
   }

   private static EntityPlayer crosshairTarget(double var0) {
      Minecraft var2 = Minecraft.getMinecraft();
      MovingObjectPosition var3 = var2.objectMouseOver;
      Entity var4 = var3 != null ? var3.entityHit : null;
      if (!(var4 instanceof EntityPlayer)) {
         return null;
      }

      EntityPlayer var5 = (EntityPlayer)var4;
      return isValidTarget(var5) && withinRange(var5, var0) ? var5 : null;
   }

   private static boolean isValidTarget(EntityPlayer var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      return var0 != null && var0 != var1.thePlayer && !var0.isDead && var0.deathTime == 0 && !Teams.isTeammate(var1, var0) && !Bots.isBot(var1, var0);
   }

   private static boolean withinRange(EntityPlayer var0, double var1) {
      return Minecraft.getMinecraft().thePlayer.getDistanceSqToEntity(var0) <= var1 * var1;
   }

   static boolean isAttack(Packet<?> var0) {
      return var0 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var0).getAction() == Action.ATTACK;
   }
}
