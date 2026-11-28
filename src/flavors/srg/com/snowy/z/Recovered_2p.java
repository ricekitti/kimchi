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

public final class Recovered_2p {
   public static final String CAT = S.d("/7OnKCfLzVOArGOo+5w2jCyb/1VxVzSsSkKZuRUq", -1056783769);
   private static final String NAME = S.d("1imzBitWVmP5M17FFvN0gN4m", 1273429139);
   private static final int CHAT_ID_BASE = 1390739456;
   private static final double SHOP_RANGE = 3.5;
   private static Recovered_2p instance;
   private final Property enabled;
   private final Property diamonds;
   private final Property emeralds;
   private final Property ignoreTeammates;
   private final Property timeout;
   private final Property popupCard;
   private final Map<String, Recovered_2p.Tally> tallies = new HashMap<>();
   private volatile boolean inGame;
   private int nextChatId;
   private final Property showCarried;
   private final Property nametagPos;
   private static final String POS_INLINE = S.d("L6pHBqGn2xI4NS99", 580621624);
   private static final String POS_ABOVE = S.d("g382uXbJn21w0A==", 103944408);
   private final Map<String, int[]> carrying = new HashMap<>();
   private static final double STASH_RANGE = 3.5;
   private final Map<Integer, double[]> freshItems = new HashMap<>();
   private final Set<Integer> judgedItems = new HashSet<>();
   private int ticks;

   public Recovered_2p(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("gDq1u967eA/uwhyVdj7QuS5Uu2gsI8EBEroZVLWc", -1402382553),
         S.d("Fbx8l87XDHZG7S6bDIk=", -675721318),
         true,
         S.d("uwcJaDotAkv1j5aHD35Fk5wNu1MJyNJe6u2DeJc3Z9oAL/LdP3BDgCVR2KVVsm6FLyOCQYiD80QafzqQbNLF88D6cPOVJ7sqfNRHFBGKtcf5X07GkA17dAa69fyzrzsA", -827773855)
      );
      this.diamonds = var1.get(
         S.d("tzIFjuT6ECqDZ9RfJ+OWneKS00A3kEm5gBwXLTXO", -836504643),
         S.d("qD3TumumzPItcep833ppgQ==", 2076813226),
         true,
         S.d("es9zawv9p+fKwQmdkt8aEEOhmprvkcIrH+WaMfPC13Q=", 1411535365)
      );
      this.emeralds = var1.get(
         S.d("zZDl0HRzp1KkuWtyP7Qc8Xe5vLE0E8ifDwaQmock", 1197256132),
         S.d("1WrhH2NtI5NELRfrAtdNPw==", -140925206),
         true,
         S.d("mjTZwW9fLMkRgvDAGP1UoV+vvgyguRQ+qejVZfdNy/g=", -1698457353)
      );
      this.ignoreTeammates = var1.get(
         S.d("Dx1YAnMEvvveWSMuZQEu9Q0caxMuFRHh5FOSZnBH", -1736146003),
         S.d("X/wULpe9YsbLSN/dHvbkhaVP+hYT35CeWehPs6x4NSY=", 274702037),
         false,
         S.d("tDU0IOC78vNMpb9ZD6zMqRNOXQiXipAnU4Ig7jmJ/kRGUjma1nQBqHn7S9FAC2g3zHkDYw==", -2036282632)
      );
      this.timeout = var1.get(
         S.d("pNHgp0zzBWZdNwnACRGddnKvoi1UHOlLglq/WHJ0", -1367248846),
         S.d("OJr+eKrlZ3umHTygHUsRCNUCdCHkat7UeBlXaHhpzC2fFQ==", -577354005),
         30,
         S.d("d2zuEvSUj4G3dFGVwPMYMlr3FYuSzbVlwf69AUx2jDFt1UQTmaioIwQH/BusbjrPiojTBxXAkhc7PjiUb0LCBR+nlbEkS607P7qyBJrN", 57495016),
         5,
         120
      );
      this.popupCard = var1.get(
         S.d("Sc2CZzEm0f1KHwnYmnP2f1SnL9OP+x3vC9LaHnex", 108184100),
         S.d("xMQKlQjZuI4ZvLuGJEu1Gp8QEZI=", 565391695),
         false,
         S.d("QBOspUufNrjk9OSdTSc/VPRjwmr5YBNZEfBGFSncQHi3XXhOgzNe/ZPxpIs2iw==", -482952046)
      );
      this.showCarried = var1.get(
         S.d("pWMa0LIgsXXd7ygxOhjvHcX4cXkcJB5dy56cQXnu", 1630029212),
         S.d("DE183olsUs9oB9hr/WWz1OOa0gqso/x4fr68A5dqrhE=", 1328002578),
         true,
         S.d("LL2KMZddmG/HdDDW2jDhbkBwAZMyzMfcg8kTZp8AqR79cFh6no0dhrc2+Bc99r5qSGMq8cJyVNj4pAfewAS72zmBpT6Gi7NAmp+WAQ==", -1684842611)
      );
      this.nametagPos = var1.get(
         S.d("nFmJF4B8gAdjeX7BC00vTzmx0puJlaH4DsFdAG88", 1827073055),
         S.d("rGjIChdSCyvjfp5Eb9VooYhNgkSdKj1Uucm9y4yFZ+s=", -759225608),
         S.d("yr6e+1/FdkJJa0nH", -226878171),
         S.d(
            "pKXIYfYC3NfN0RuxCzZAsxo0W7uEQBCKxfMknDwNf76J4nNT7mrp4iaAfBj3fM3o8kprDsVsH0fw7EAIA0xrnbfiEn2NQYszAFH9fD81RJuJU0KyYj2i76N2sgH9fjXL+LKHdUS6k2jjD3EF34cHUEfcCWXyDpnsT2AIrddZmnJqgjTdECsIGRJSK4h58Q==",
            -1168108990
         ),
         new String[]{S.d("q2i4mZnxgigXTY3L", -1867465937), S.d("zsK75zOa8He4gw==", 998648272)}
      );
   }

   public static boolean inNametags() {
      Recovered_2p var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.showCarried.getBoolean() && !var0.carrying.isEmpty();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("ejtSzXOu6QV1+A==", -106118897).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("CF9fQgUoqxBGBw==", 10815966).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(EntityPlayer var0, List<AboveNametag.Part> var1) {
      Recovered_2p var2 = instance;
      if (var2 != null && var2.active() && var2.showCarried.getBoolean() && var2.inGame) {
         int[] var3 = var2.carrying.get(var0.func_70005_c_());
         if (var3 != null) {
            if (var3[0] > 0) {
               var1.add(new AboveNametag.Part(Items.field_151045_i, S.d("IPDIEQ==", 507602993) + var3[0]));
            }

            if (var3[1] > 0) {
               var1.add(new AboveNametag.Part(Items.field_151166_bC, S.d("hZJtVg==", -1620362387) + var3[1]));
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
      return this.enabled.getBoolean() && Recovered_1i.on();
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
      Recovered_2p var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.active() && var1.inGame && var2.field_71441_e != null && var2.field_71439_g != null) {
         Entity var3 = var2.field_71441_e.func_73045_a(var0.func_149354_c());
         Entity var4 = var2.field_71441_e.func_73045_a(var0.func_149353_d());
         if (var3 instanceof EntityItem && var4 instanceof EntityPlayer) {
            ItemStack var5 = var3.func_70096_w().func_82710_f(10);
            if (var5 != null && var5.field_77994_a > 0) {
               Item var6 = var5.func_77973_b();
               if (var6 == Items.field_151045_i && var1.diamonds.getBoolean() || var6 == Items.field_151166_bC && var1.emeralds.getBoolean()) {
                  EntityPlayer var7 = (EntityPlayer)var4;
                  if (!var1.ignoreTeammates.getBoolean() || var7 != var2.field_71439_g && !Teams.isTeammate(var2, var7)) {
                     var1.add(var2, var7, var6, var5.field_77994_a);
                  }
               }
            }
         }
      }
   }

   private void add(Minecraft var1, EntityPlayer var2, Item var3, int var4) {
      long var5 = System.currentTimeMillis();
      String var7 = var2.func_70005_c_() + S.d("KXg=", -877520213) + Item.func_150891_b(var3);
      Recovered_2p.Tally var8 = this.tallies.get(var7);
      if (var8 == null || var8.closed || var5 - var8.lastAt > this.timeout.getInt(30) * 1000L) {
         var8 = new Recovered_2p.Tally(var2.func_70005_c_(), var3, 1390739456 + (this.nextChatId++ & 65535));
         this.tallies.put(var7, var8);
      }

      var8.count += var4;
      var8.lastAt = var5;
      print(var1, var2, var8);
      if (this.popupCard.getBoolean()) {
         boolean var9 = var3 == Items.field_151045_i;
         String var10 = var8.count
            + S.d("V0M=", -1343360727)
            + (var9 ? S.d("zEEa0r6hORjMMkb0A9o=", 237272155) : S.d("McwsGxobvq14A01LESk=", 425726828))
            + (var8.count == 1 ? "" : S.d("71I=", 1699550985));
         boolean var11 = var2 == var1.field_71439_g || Teams.isTeammate(var1, var2);
         Snowy.instance.getModuleHud().pushCard(var2.func_70005_c_(), var10, var11);
      }

      int[] var12 = this.carrying.get(var2.func_70005_c_());
      if (var12 == null) {
         var12 = new int[5];
         this.carrying.put(var2.func_70005_c_(), var12);
      }

      var12[var3 == Items.field_151045_i ? 0 : 1] = var12[var3 == Items.field_151045_i ? 0 : 1] + var4;
      var12[2] = 0;
      var12[3] = var2.func_145782_y();
      var12[4] = (int)(var5 / 1000L);
   }

   private static void print(Minecraft var0, EntityPlayer var1, Recovered_2p.Tally var2) {
      String var3 = Teams.colourOf(var0, var1);
      String var4 = var3 == null ? S.d("cfE=", 641361615) : var3;
      String var5 = teamName(var3);
      boolean var6 = var2.item == Items.field_151045_i;
      String var7 = (var6 ? S.d("zV17/A==", -966301471) : S.d("CkfZsA==", 405860070))
         + var2.count
         + S.d("llk=", 1741724106)
         + (var6 ? S.d("ptFZxxm0tocAdyMZciU=", 839904030) : S.d("A6xQB/U01Dia60ZIAs8=", -1849867420))
         + (var2.count == 1 ? "" : S.d("LlA=", -2030304815));
      String var8 = Conditions.prefix(S.d("WSZu8KbyWf2xrYOna0UN0PL1", -1750839122))
         + (var5 == null ? "" : S.d("iXs=", -1416696307) + var4 + var5 + S.d("/Ng=", 465393064))
         + S.d("7Xs=", 2061524645)
         + var4
         + var2.player
         + S.d("sIy53NTCpSay3hy2O8pALYWsDKNb8TUGEfw=", -1224037269)
         + var7;
      var0.field_71456_v.func_146158_b().func_146234_a(new ChatComponentText(var8), var2.chatId);
   }

   private static String teamName(String var0) {
      if (var0 == null) {
         return null;
      }

      switch (var0.charAt(0)) {
         case '8':
            return S.d("y20=", 422616520);
         case '9':
            return S.d("n2E=", 1196323978);
         case 'a':
            return S.d("u/A=", -1346292670);
         case 'b':
            return S.d("St8=", 109067209);
         case 'c':
            return S.d("75Q=", -1279510145);
         case 'd':
            return S.d("ujY=", -463174128);
         case 'e':
            return S.d("iVU=", -720563520);
         case 'f':
            return S.d("aeQ=", -1627631056);
         default:
            return null;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END) {
         this.inGame = var2.field_71441_e != null && Recovered_8.ownBedAlive() != null;
         if (this.inGame && this.active()) {
            int var3 = (int)(System.currentTimeMillis() / 1000L);
            Iterator var4 = this.carrying.entrySet().iterator();

            while (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               int[] var6 = (int[])var5.getValue();
               if (var3 - var6[4] > this.timeout.getInt(30)) {
                  var4.remove();
               } else {
                  EntityPlayer var7 = var2.field_71441_e.func_72924_a((String)var5.getKey());
                  if (var7 != null) {
                     boolean var8 = var7.field_70128_L || var7.func_110143_aJ() <= 0.0F || var7.func_145782_y() != var6[3];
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
               Recovered_2p.Tally var9 = (Recovered_2p.Tally)var13.next();
               if (!var9.closed && var11 - var9.lastAt <= var12) {
                  EntityPlayer var10 = var2.field_71441_e.func_72924_a(var9.player);
                  if (var10 != null) {
                     if (var10.field_70128_L || var10.func_110143_aJ() <= 0.0F) {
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
      BlockPos var5 = new BlockPos(var1.field_70165_t, var1.field_70163_u, var1.field_70161_v);

      for (int var6 = -var2; var6 <= var2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            for (int var8 = -var2; var8 <= var2; var8++) {
               BlockPos var9 = var5.func_177982_a(var6, var7, var8);
               Block var10 = var0.field_71441_e.func_180495_p(var9).func_177230_c();
               if (var10 == Blocks.field_150486_ae || var10 == Blocks.field_150477_bB) {
                  double var11 = var9.func_177958_n() + 0.5 - var1.field_70165_t;
                  double var13 = var9.func_177952_p() + 0.5 - var1.field_70161_v;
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

      for (Entity var3 : var1.field_71441_e.field_72996_f) {
         if (var3 instanceof EntityItem
            && var3.field_70173_aa <= 2
            && !this.judgedItems.contains(var3.func_145782_y())
            && !this.freshItems.containsKey(var3.func_145782_y())) {
            this.freshItems.put(var3.func_145782_y(), new double[]{var3.field_70165_t, var3.field_70163_u, var3.field_70161_v, this.ticks});
         }
      }

      Iterator var11 = this.freshItems.entrySet().iterator();

      while (var11.hasNext()) {
         Entry var12 = (Entry)var11.next();
         double[] var4 = (double[])var12.getValue();
         Entity var5 = var1.field_71441_e.func_73045_a((Integer)var12.getKey());
         if (var5 != null && !(this.ticks - var4[3] > 10.0)) {
            ItemStack var6 = var5.func_70096_w().func_82710_f(10);
            if (var6 != null) {
               var11.remove();
               this.judgedItems.add((Integer)var12.getKey());
               Item var7 = var6.func_77973_b();
               if (var7 == Items.field_151045_i || var7 == Items.field_151166_bC) {
                  String var8 = this.throwerAt(var1, var4);
                  int[] var9 = var8 == null ? null : this.carrying.get(var8);
                  if (var9 != null) {
                     int var10 = var7 == Items.field_151045_i ? 0 : 1;
                     var9[var10] = Math.max(0, var9[var10] - var6.field_77994_a);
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
         EntityPlayer var8 = var1.field_71441_e.func_72924_a(var7);
         if (var8 != null) {
            double var9 = var2[0] - var8.field_70165_t;
            double var11 = var2[2] - var8.field_70161_v;
            double var13 = var2[1] - var8.field_70163_u;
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

      for (Entity var5 : var0.field_71441_e.field_72996_f) {
         if (var5 != var1) {
            double var6 = var5.field_70165_t - var1.field_70165_t;
            double var8 = var5.field_70161_v - var1.field_70161_v;
            if (!(var6 * var6 + var8 * var8 > var2) && !(Math.abs(var5.field_70163_u - var1.field_70163_u) > 4.0)) {
               if (var5 instanceof EntityVillager) {
                  return true;
               }

               if (var5 instanceof EntityArmorStand && var5.func_145818_k_()) {
                  String var10 = EnumChatFormatting.func_110646_a(var5.func_95999_t()).toUpperCase();
                  if (var10.contains(S.d("CXxilgHbckaIJ5Y8tq7hYsE0", 1408366193)) || var10.contains(S.d("lBk36UmTFJymatj8z7uTIg==", -1055703167))) {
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
