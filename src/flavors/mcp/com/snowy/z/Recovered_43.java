package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.AboveNametag;
import com.snowy.util.Conditions;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

public final class Recovered_43 {
   public static final String CAT = S.d("7upAlDyolQZ5zNRXg4r0ZhwFJPaRiZYDb7sBDMN0", 580379626);
   private static final String NAME = S.d("Az4ENeUNAzLAVr3AzNUe9TDp", -427786148);
   private static final int CHAT_ID_BASE = 1390739456;
   private static final double SHOP_RANGE = 3.5;
   private static Recovered_43 instance;
   private final Property enabled;
   private final Property diamonds;
   private final Property emeralds;
   private final Property ignoreTeammates;
   private final Property timeout;
   private final Property popupCard;
   private final Map<String, Recovered_43.Tally> tallies = new HashMap<>();
   private volatile boolean inGame;
   private int nextChatId;
   private final Property showCarried;
   private final Property nametagPos;
   private static final String POS_INLINE = S.d("O0u/OqtNvFuFoS4y", 2036394616);
   private static final String POS_ABOVE = S.d("68v12z7Q34t35Q==", -1093803900);
   private final Map<String, int[]> carrying = new HashMap<>();
   private static final double STASH_RANGE = 3.5;
   private final Map<Integer, double[]> freshItems = new HashMap<>();
   private final Set<Integer> judgedItems = new HashSet<>();
   private int ticks;

   public Recovered_43(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("O4DsOb1MQJ5LwygTCjto6C7oQvxU8rHeck9o7P7M", 884634935),
         S.d("hbYd2MbhCYSw/IPqu1Q=", -1990906021),
         true,
         S.d("ElTc7u5P9dCJL9npsp21CJW6maW1aaLCDiLojnqBzvfEjYkzHW+hecOjziBAqg9XypKJSNx5Kij/DlPtZU+u5oTFjZx8AFQ/C/pa1TbtXQR/JxoN2cJqYzlNmsxIthWG", -1701881089)
      );
      this.diamonds = var1.get(
         S.d("gYj5ICN7Y7ftaxVwufgAEwj6KtdVTHCBcLejGfi9", 566401604),
         S.d("uWmX4X9EBpLfHRGaN/8TLA==", 872700279),
         true,
         S.d("yWIGlNN8TwyACPHQQkeTp4AOLwPygZVvcMJfU66Mr9w=", 1483865592)
      );
      this.emeralds = var1.get(
         S.d("iX0xU0UZFyNtb3+wkawWUrlHMHtSz1F78WAsULNo", 757992725),
         S.d("Tw9puGKCPHD3922k2lCcdQ==", -1680813008),
         true,
         S.d("B5n+dKlEyjsonn5yxLCMsRgPP2RPJFBZvQNicmSx+Tg=", -977585230)
      );
      this.ignoreTeammates = var1.get(
         S.d("ttrpM0R98obycmw/aXReL2h5Uc/1J3AvhjwasBmy", 1223064398),
         S.d("vnbKJwnA2dIuUkKC8UwkJMdv8+GZ3n1Ty9BdiF9zL4Q=", 1287445470),
         false,
         S.d("hynyu/ibKvrxuk3QPnasGwxD5dyd5DzD77Ey/mZv+iMvfQJPXy0zsTzhmjA0wQ/fimNfGw==", -212653538)
      );
      this.timeout = var1.get(
         S.d("iOH8XCAAnaNT3GZXASz7ft5ovuapivlaS6oHU34V", 1691790778),
         S.d("D74TylLebxgXWoXkB06pZNXuCMe5cHbuwU4WaxtntT8MoA==", 2115209762),
         30,
         S.d("zjWv+bw/fT4JHyL9gTBpHYq6brPBokslnwQ9xlqRYW9iyr1ws113qKf8x6+00Kyhq6sLj6LZjHFGEm7T58Zoq5dhVQDfcTictheHf+ZP", -1302185876),
         5,
         120
      );
      this.popupCard = var1.get(
         S.d("zLDemf4zDmeglMNQUNybaYW/ZE6ovxVIW2UPQuhz", 2035142752),
         S.d("4M+q/zxg+GVaHMw67vEtNdyNw/Y=", 1716213662),
         false,
         S.d("g9lLYa2qAc0T8l3/RKB38bkBDUUFD2+SqSgC/MwDeNv1GDTeH+urnqGUX3Vktg==", -925548524)
      );
      this.showCarried = var1.get(
         S.d("c+xhoYA1pR8jyqsAzmy8hD2Tj9JDdS5F0iQOIg3I", -402049362),
         S.d("T4P6v5P8USThJtXvvyWrRSQ8QCAJnuLI7v8nhXBk6O0=", -1316919375),
         true,
         S.d("zUE3cKNX9RNFvzMaifKggzfGNBfvFmmgN4xv6421SiJ/Dds3G/PvMzbyaINbjVagDgTiyeGX5TMiEOCkkoVoR33MsRC3rzLkqwxs/Q==", -186043531)
      );
      this.nametagPos = var1.get(
         S.d("Mz2qKHaxiW2eEQaWWFhxltiumyxnqKhRe/6FBlEB", -1618710509),
         S.d("PgvTOgwpaO6X4XjXRDscJFhm11PVttuq2O4VxYQB2+M=", 2120071377),
         S.d("VRBnuTiPNbP5YKdn", -1779085614),
         S.d(
            "AUmdC4A2o3IHOKYCLOlhUnDjwgsmyEZTEkcYjZpyol0icPC8GbphmzJP/6G9PRvrDRCctUvlcOUyyzGXaYNf9uIOeNluYpzVJ0Z9vRo1AJ+09rto4K8wuRJE7zPga9VGDYgttftkGFxf06iaXSO3c5YkNxqMJBTHb6vgco6rahcP1FKRJqsmCVt4s0PPHQ==",
            -1527037607
         ),
         new String[]{S.d("I0iXo6Td5Rn5+d0F", -530454509), S.d("8Q6yLjXYEvCWPg==", 668298466)}
      );
   }

   public static boolean inNametags() {
      Recovered_43 var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.showCarried.getBoolean() && !var0.carrying.isEmpty();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("qzFofPacVXryPA==", 954005845).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("yW9B4hzVXaXofg==", 1382021046).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(EntityPlayer var0, List<AboveNametag.Part> var1) {
      Recovered_43 var2 = instance;
      if (var2 != null && var2.active() && var2.showCarried.getBoolean() && var2.inGame) {
         int[] var3 = var2.carrying.get(var0.getName());
         if (var3 != null) {
            if (var3[0] > 0) {
               var1.add(new AboveNametag.Part(Items.diamond, S.d("NbnEXw==", -846506499) + var3[0]));
            }

            if (var3[1] > 0) {
               var1.add(new AboveNametag.Part(Items.emerald, S.d("3iz/1g==", -1365737289) + var3[1]));
            }
         }
      }
   }

   public Property showCarriedProp() {
      return this.showCarried;
   }

   public Property nametagPosProp() {
      return this.nametagPos;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_2b.on();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property timeoutProp() {
      return this.timeout;
   }

   public Property popupCardProp() {
      return this.popupCard;
   }

   public static void onCollect(S0DPacketCollectItem var0) {
      Recovered_43 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.active() && var1.inGame && var2.theWorld != null && var2.thePlayer != null) {
         Entity var3 = var2.theWorld.getEntityByID(var0.getCollectedItemEntityID());
         Entity var4 = var2.theWorld.getEntityByID(var0.getEntityID());
         if (var3 instanceof EntityItem && var4 instanceof EntityPlayer) {
            ItemStack var5 = var3.getDataWatcher().getWatchableObjectItemStack(10);
            if (var5 != null && var5.stackSize > 0) {
               Item var6 = var5.getItem();
               if (var6 == Items.diamond && var1.diamonds.getBoolean() || var6 == Items.emerald && var1.emeralds.getBoolean()) {
                  EntityPlayer var7 = (EntityPlayer)var4;
                  if (!var1.ignoreTeammates.getBoolean() || var7 != var2.thePlayer && !Teams.isTeammate(var2, var7)) {
                     var1.add(var2, var7, var6, var5.stackSize);
                  }
               }
            }
         }
      }
   }

   private void add(Minecraft var1, EntityPlayer var2, Item var3, int var4) {
      long var5 = System.currentTimeMillis();
      String var7 = var2.getName() + S.d("Ur8=", 410738616) + Item.getIdFromItem(var3);
      Recovered_43.Tally var8 = this.tallies.get(var7);
      if (var8 == null || var8.closed || var5 - var8.lastAt > this.timeout.getInt(30) * 1000L) {
         var8 = new Recovered_43.Tally(var2.getName(), var3, 1390739456 + (this.nextChatId++ & 65535));
         this.tallies.put(var7, var8);
      }

      var8.count += var4;
      var8.lastAt = var5;
      print(var1, var2, var8);
      if (this.popupCard.getBoolean()) {
         boolean var9 = var3 == Items.diamond;
         String var10 = var8.count
            + S.d("pqI=", -645794876)
            + (var9 ? S.d("IeSGm8CQuHmbefhPZjw=", 1864697831) : S.d("rvoTkS0enry6+gPSQys=", -1964560369))
            + (var8.count == 1 ? "" : S.d("9S4=", -1488659276));
         boolean var11 = var2 == var1.thePlayer || Teams.isTeammate(var1, var2);
         Snowy.instance.getModuleHud().pushCard(var2.getName(), var10, var11);
      }

      int[] var12 = this.carrying.get(var2.getName());
      if (var12 == null) {
         var12 = new int[5];
         this.carrying.put(var2.getName(), var12);
      }

      var12[var3 == Items.diamond ? 0 : 1] = var12[var3 == Items.diamond ? 0 : 1] + var4;
      var12[2] = 0;
      var12[3] = var2.getEntityId();
      var12[4] = (int)(var5 / 1000L);
   }

   private static void print(Minecraft var0, EntityPlayer var1, Recovered_43.Tally var2) {
      String var3 = Teams.colourOf(var0, var1);
      String var4 = var3 == null ? S.d("o3w=", 1544334929) : var3;
      String var5 = teamName(var3);
      boolean var6 = var2.item == Items.diamond;
      String var7 = (var6 ? S.d("BlToGQ==", -882705532) : S.d("+VHJpQ==", -1178103560))
         + var2.count
         + S.d("N44=", -38728745)
         + (var6 ? S.d("D6J2LY6+nHpfhZAAJBM=", 229718212) : S.d("Lq4Nxgk1AofQMUUaG2A=", -1882263330))
         + (var2.count == 1 ? "" : S.d("YRc=", 446251633));
      String var8 = Conditions.prefix(S.d("pgCsNkl1GfMX5FIuYE2KCtVc", -1741456048))
         + (var5 == null ? "" : S.d("D5A=", 671827549) + var4 + var5 + S.d("me4=", 852522050))
         + S.d("P9A=", -1276976817)
         + var4
         + var2.player
         + S.d("890+xWWI4d/0fCsRky1/SaAHvYmGoCRhMm0=", -1276423415)
         + var7;
      var0.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(var8), var2.chatId);
   }

   private static String teamName(String var0) {
      if (var0 == null) {
         return null;
      }

      switch (var0.charAt(0)) {
         case '8':
            return S.d("sk8=", 1675328188);
         case '9':
            return S.d("74M=", -883485830);
         case 'a':
            return S.d("iQE=", -1769511068);
         case 'b':
            return S.d("CPc=", -726888779);
         case 'c':
            return S.d("kA8=", 1324811713);
         case 'd':
            return S.d("8Ss=", -657467172);
         case 'e':
            return S.d("I4w=", -318301445);
         case 'f':
            return S.d("TXw=", -573164991);
         default:
            return null;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END) {
         this.inGame = var2.theWorld != null && Recovered_9.ownBedAlive() != null;
         if (this.inGame && this.active()) {
            int var3 = (int)(System.currentTimeMillis() / 1000L);
            Iterator var4 = this.carrying.entrySet().iterator();

            while (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               int[] var6 = (int[])var5.getValue();
               if (var3 - var6[4] > this.timeout.getInt(30)) {
                  var4.remove();
               } else {
                  EntityPlayer var7 = var2.theWorld.getPlayerEntityByName((String)var5.getKey());
                  if (var7 != null) {
                     boolean var8 = var7.isDead || var7.getHealth() <= 0.0F || var7.getEntityId() != var6[3];
                     if (var8 || nearStash(var2, var7)) {
                        var4.remove();
                     }
                  }
               }
            }

            this.watchDrops(var2);
            long var11 = System.currentTimeMillis();
            long var12 = this.timeout.getInt(30) * 1000L;
            Iterator var13 = this.tallies.values().iterator();

            while (var13.hasNext()) {
               Recovered_43.Tally var9 = (Recovered_43.Tally)var13.next();
               if (!var9.closed && var11 - var9.lastAt <= var12) {
                  EntityPlayer var10 = var2.theWorld.getPlayerEntityByName(var9.player);
                  if (var10 != null) {
                     if (var10.isDead || var10.getHealth() <= 0.0F) {
                        var9.closed = true;
                     } else if (nearStash(var2, var10)) {
                        var9.closed = true;
                     }
                  }
               } else {
                  var13.remove();
               }
            }
         } else {
            this.tallies.clear();
            this.carrying.clear();
            this.freshItems.clear();
            this.judgedItems.clear();
         }
      }
   }

   private static boolean nearStash(Minecraft var0, EntityPlayer var1) {
      if (atShopkeeper(var0, var1)) {
         return true;
      }

      int var2 = (int)Math.ceil(3.5);
      double var3 = 12.25;
      BlockPos var5 = new BlockPos(var1.posX, var1.posY, var1.posZ);

      for (int var6 = -var2; var6 <= var2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            for (int var8 = -var2; var8 <= var2; var8++) {
               BlockPos var9 = var5.add(var6, var7, var8);
               Block var10 = var0.theWorld.getBlockState(var9).getBlock();
               if (var10 == Blocks.chest || var10 == Blocks.ender_chest) {
                  double var11 = var9.getX() + 0.5 - var1.posX;
                  double var13 = var9.getZ() + 0.5 - var1.posZ;
                  if (var11 * var11 + var13 * var13 <= var3) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private void watchDrops(Minecraft var1) {
      this.ticks++;

      for (Entity var3 : var1.theWorld.loadedEntityList) {
         if (var3 instanceof EntityItem
            && var3.ticksExisted <= 2
            && !this.judgedItems.contains(var3.getEntityId())
            && !this.freshItems.containsKey(var3.getEntityId())) {
            this.freshItems.put(var3.getEntityId(), new double[]{var3.posX, var3.posY, var3.posZ, this.ticks});
         }
      }

      Iterator var11 = this.freshItems.entrySet().iterator();

      while (var11.hasNext()) {
         Entry var12 = (Entry)var11.next();
         double[] var4 = (double[])var12.getValue();
         Entity var5 = var1.theWorld.getEntityByID((Integer)var12.getKey());
         if (var5 != null && !(this.ticks - var4[3] > 10.0)) {
            ItemStack var6 = var5.getDataWatcher().getWatchableObjectItemStack(10);
            if (var6 != null) {
               var11.remove();
               this.judgedItems.add((Integer)var12.getKey());
               Item var7 = var6.getItem();
               if (var7 == Items.diamond || var7 == Items.emerald) {
                  String var8 = this.throwerAt(var1, var4);
                  int[] var9 = var8 == null ? null : this.carrying.get(var8);
                  if (var9 != null) {
                     int var10 = var7 == Items.diamond ? 0 : 1;
                     var9[var10] = Math.max(0, var9[var10] - var6.stackSize);
                     if (var9[0] == 0 && var9[1] == 0) {
                        this.carrying.remove(var8);
                     }
                  }
               }
            }
         } else {
            var11.remove();
         }
      }

      if (this.judgedItems.size() > 4096) {
         this.judgedItems.clear();
      }
   }

   private String throwerAt(Minecraft var1, double[] var2) {
      String var3 = null;
      double var4 = 1.44;

      for (String var7 : this.carrying.keySet()) {
         EntityPlayer var8 = var1.theWorld.getPlayerEntityByName(var7);
         if (var8 != null) {
            double var9 = var2[0] - var8.posX;
            double var11 = var2[2] - var8.posZ;
            double var13 = var2[1] - var8.posY;
            double var15 = var9 * var9 + var11 * var11;
            if (var13 > 0.9 && var13 < 1.9 && var15 < var4) {
               var4 = var15;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private static boolean atShopkeeper(Minecraft var0, EntityPlayer var1) {
      double var2 = 12.25;

      for (Entity var5 : var0.theWorld.loadedEntityList) {
         if (var5 != var1) {
            double var6 = var5.posX - var1.posX;
            double var8 = var5.posZ - var1.posZ;
            if (!(var6 * var6 + var8 * var8 > var2) && !(Math.abs(var5.posY - var1.posY) > 4.0)) {
               if (var5 instanceof EntityVillager) {
                  return true;
               }

               if (var5 instanceof EntityArmorStand && var5.hasCustomName()) {
                  String var10 = EnumChatFormatting.getTextWithoutFormattingCodes(var5.getCustomNameTag()).toUpperCase();
                  if (var10.contains(S.d("TEEK6c60ayxnToB3xqf94s9R", 1727916073)) || var10.contains(S.d("dLuCWQtQpf/4X1rhuyrRjw==", -591056397))) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static final class Tally {
      final String player;
      final Item item;
      final int chatId;
      int count;
      long lastAt;
      boolean closed;

      Tally(String var1, Item var2, int var3) {
         this.player = var1;
         this.item = var2;
         this.chatId = var3;
      }
   }
}
