package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public final class Recovered_2d extends Mod {
   private static final int NONE = 0;
   private static final int GAPPLE = 1;
   private static final int POTION = 2;
   private static final int MILK = 3;
   private static final int SLACK = 1;
   private static final long COOLDOWN_MS = 1500L;
   private final Property gapple;
   private final Property potions;
   private final Property milk;
   private final Property sound;
   private final Map<String, Recovered_2d.State> seen = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private int tick;

   public Recovered_2d(Configuration var1) {
      super(
         var1,
         S.d("pzH9cbz1Sf/0WZjBlVpqnf9ocseT1DRBAW7fEw==", -1214935040),
         S.d("vS9Ju3X377t+sBCLCAU=", -35699203),
         S.d(
            "ey6BQ75Pv6k4/QfHj/ZKrXR7CD7zqtl2lhCkQ3JvEdgmx2uagAmBFASHJYsAYm9sh1tyi/kkTc45n5Ru7jxWWjVit1cW5FF/5c8H+iHPOrPaFtKhVtjCMhy476vlasf55p8etWyKpt8KnK5c/uPz1w==",
            -1460841012
         )
      );
      this.partOf(Recovered_2b.master(var1));
      this.gapple = this.bool(
         S.d("JIpKEFc00Edrjw==", -1814213855),
         S.d("V/Bk6RTaA5DF0okBQtB1eFxbY335b6E2", 1017391568),
         true,
         S.d("KjJ2CpYDd5KY02kx7bDh17epy4GD1/zX6TSz3z2YzJMToEbNsJ9fGgEMgnAg2jZV2y48LOuVlCPW4livKVrOPSVdbqYS8oErVCkvh1goyREyNg==", -1539424187)
      );
      this.potions = this.bool(
         S.d("W3GLuCb0ZSTjcQ==", 1839130729),
         S.d("nLTnkWSg9NG8vHuCHgk=", 1780811444),
         true,
         S.d("ryA4HWH8Ichb8Ews9tBgCRkGeAHp67tClDfISduM52JZjaaY2DzSUr8rP3e+IJVzpBXrVAbVQRiT984FILSyXJ71IYVD2jHYJmM=", 549737449)
      );
      this.milk = this.bool(
         S.d("Dw7E3aPiDwAoCg==", -1273771787),
         S.d("xu1pYdPCkCM=", -1815775001),
         true,
         S.d("DV42cf1Ux1iHXRZgodOORUdwCsxF6jjqk3EGrJZ9UW98SFDCOMzUUYokoyRCDuasXhv0hATMJbAksH1civ/BrNI7", 716162916)
      );
      this.sound = this.bool(
         S.d("eEgV++ax+Gwn4Q==", 1732648451),
         S.d("PIa3LmH3h5l5OQ==", 405401645),
         true,
         S.d("fvcn2dD2jyEMNeEyzzsan8AFoxQXa+MRzlVb0Lr9pqK9tib7sIpK5EZgTfJvolk6ctvbWNNA", 280765786)
      );
   }

   public Property gappleProp() {
      return this.gapple;
   }

   public Property potionsProp() {
      return this.potions;
   }

   public Property milkProp() {
      return this.milk;
   }

   public Property soundProp() {
      return this.sound;
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.seen.clear();
      this.toldAt.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.theWorld != null && var2.thePlayer != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            this.tick++;

            for (EntityPlayer var4 : var2.theWorld.playerEntities) {
               if (var4 != var2.thePlayer && !var4.isDead && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  this.check(var2, var4);
               }
            }
         }
      }
   }

   private void check(Minecraft var1, EntityPlayer var2) {
      String var3 = var2.getName();
      Recovered_2d.State var4 = this.seen.get(var3);
      if (var4 == null) {
         var4 = new Recovered_2d.State();
         this.seen.put(var3, var4);
      }

      ItemStack var5 = var2.getHeldItem();
      int var6 = category(var5);
      boolean var7 = var2.isEating() && var6 != 0;
      if (var4.using && (!var7 || var6 != var4.cat)) {
         if (this.tick - var4.since >= var4.useTicks - 1) {
            this.consumed(var1, var2, var4);
         }

         var4.using = false;
      }

      if (var4.using && this.tick - var4.since >= var4.useTicks + 2) {
         this.consumed(var1, var2, var4);
         var4.since = var4.since + var4.useTicks;
      }

      if (!var4.using && var7) {
         var4.using = true;
         var4.since = this.tick;
         var4.cat = var6;
         var4.useTicks = Math.max(1, var5.getItem().getMaxItemUseDuration(var5));
         var4.stack = ItemStack.copyItemStack(var5);
      }
   }

   private void consumed(Minecraft var1, EntityPlayer var2, Recovered_2d.State var3) {
      String var4 = var3.cat == 2 ? potionName(var3.stack) : "";
      if (this.toggle(var3.cat) && this.cooldown(var2.getName(), var3.cat + var4)) {
         this.tell(var1, var2, var3.cat, var4);
      }
   }

   private static int category(ItemStack var0) {
      if (var0 == null) {
         return 0;
      } else {
         Item var1 = var0.getItem();
         if (var1 == Items.golden_apple) {
            return 1;
         } else if (var1 == Items.milk_bucket) {
            return 3;
         } else {
            return var1 instanceof ItemPotion && !ItemPotion.isSplash(var0.getMetadata()) ? 2 : 0;
         }
      }
   }

   private boolean toggle(int var1) {
      return var1 == 1 ? this.gapple.getBoolean() : (var1 == 2 ? this.potions.getBoolean() : this.milk.getBoolean());
   }

   private boolean cooldown(String var1, String var2) {
      String var3 = var1 + '\u0000' + var2;
      long var4 = System.currentTimeMillis();
      Long var6 = this.toldAt.get(var3);
      if (var6 != null && var4 - var6 < 1500L) {
         return false;
      }

      this.toldAt.put(var3, var4);
      return true;
   }

   static String potionName(ItemStack var0) {
      if (var0 != null && var0.getItem() instanceof ItemPotion) {
         List var1 = ((ItemPotion)var0.getItem()).getEffects(var0);
         StringBuilder var2 = new StringBuilder();
         if (var1 != null) {
            for (PotionEffect var4 : var1) {
               Potion var5 = var4.getPotionID() >= 0 && var4.getPotionID() < Potion.potionTypes.length ? Potion.potionTypes[var4.getPotionID()] : null;
               if (var5 != null) {
                  if (var2.length() > 0) {
                     var2.append(S.d("eyUF2fiwkkJOhw==", -475454662));
                  }

                  var2.append(colour(var5)).append(StatCollector.translateToLocal(var5.getName()));
                  if (var4.getAmplifier() > 0) {
                     var2.append(' ')
                        .append(StatCollector.translateToLocal(S.d("O2r1/12+KFGStU2vhk/qolipqjywTodBnF2MmzdW", -1516431444) + var4.getAmplifier()));
                  }

                  if (!var5.isInstant() && var4.getDuration() > 20) {
                     var2.append(S.d("BgRnTyv840g=", -1882706725)).append(Potion.getDurationString(var4)).append(')');
                  }
               }
            }
         }

         if (var2.length() > 0) {
            return var2.toString();
         }

         String var6 = EnumChatFormatting.getTextWithoutFormattingCodes(var0.getDisplayName());
         return S.d("rOsLlw==", -647515099) + (var6 != null && !var6.isEmpty() ? var6 : S.d("cifrw6lGQuQ92YJI", -1485384924));
      } else {
         return S.d("u5cjpZHWuXpe5gxY4769Tg==", 2123431759);
      }
   }

   private static String colour(Potion var0) {
      if (var0 == Potion.moveSpeed) {
         return S.d("SyXhwg==", -1243281327);
      } else if (var0 == Potion.jump) {
         return S.d("9kwEpQ==", 2130424002);
      } else if (var0 == Potion.invisibility) {
         return S.d("uUF3nw==", -479233452);
      } else if (var0 == Potion.damageBoost) {
         return S.d("Gp4fag==", 709867557);
      } else if (var0 == Potion.fireResistance) {
         return S.d("AWr+TQ==", -820290594);
      } else {
         return var0 == Potion.regeneration ? S.d("1idMVw==", 1894176021) : S.d("k7Ucng==", -1207730588);
      }
   }

   private void tell(Minecraft var1, EntityPlayer var2, int var3, String var4) {
      String var5 = var3 == 1
         ? S.d("ucC1IJiIk0Y2Nmclkyowe4Ng/t1ETrXRQApQnLiUWqt00UcJCoDqtt1O68k=", 39210753)
         : (var3 == 2 ? S.d("nkOgC7Yz14lYgA74W5ivkw==", 999833343) + var4 : S.d("glmQZSilfh+TlTFnfgiZhIVK6noecOz2ffj2zg==", -732564422));
      int var6 = Math.round(var2.getDistanceToEntity(var1.thePlayer));
      String var7 = HudStyle.displayName(var2);
      var1.thePlayer
         .addChatMessage(
            new ChatComponentText(
               S.d("nxIPz4Ke24U8mXkN3HFNcw==", -973193053)
                  + var7
                  + S.d("qQ8=", -1565047886)
                  + var5
                  + S.d("y6zvJdH2lxC/aBQk", 2081083274)
                  + var6
                  + S.d("QGDJBepSeY8=", 1276303860)
            )
         );
      if (this.sound.getBoolean()) {
         var1.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation(S.d("5s0IdQaretY1naDvfrJYtROW41A=", -1192827132)), 1.0F));
      }
   }

   private static final class State {
      boolean using;
      int since;
      int cat;
      int useTicks;
      ItemStack stack;

      private State() {
      }
   }
}
