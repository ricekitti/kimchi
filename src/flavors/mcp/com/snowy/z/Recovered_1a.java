package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_1a {
   public static final String CAT = S.d("dG0EwbgTpaT4dzD7qENv1Qg3", -902956224);
   public static final String[] CATS = new String[]{
      S.d("knCcqbir7YhrUI7PcF0JGfZ/", -1473125053),
      S.d("79h3FJHVRy4=", -1347057489),
      S.d("7ow2bEaZ3kHB7YmBEOk=", -1113618802),
      S.d("Z9FMb7teU3SVwQ0n1rS3bFxeuaqFVmso", -1333990573)
   };
   private static final String[] CAT_IDS = new String[]{
      S.d("gH98xKmiTcBE6Y3ERfkssyZ7BSvrPwnAsFpXqFfWvDlb9cgbeHQ=", -1544042091),
      S.d("nkeF2XFIs/550TSTeCwvcp6END84arH378EnqQ==", 988453986),
      S.d("iuQC+FVtXkeQDiOmOwOCPzgZHW0DxrsCKOi7W6lMD7X9zg==", -550008815),
      S.d("iLOc0DWgoB6XQnEdz3x5CN6heYmXlCp0blcsSno31naiTwJESZedMMSt", -1702328727)
   };
   private static final int TEAMMATES = 0;
   private static final int BOTS = 1;
   private static final int ENEMIES = 2;
   private static final int ARMORSTANDS = 3;
   public static final String[] ITEMS = new String[]{
      S.d("pQ75SRvWnEEJROKu", -394895898),
      S.d("mTieiU0kGOQ=", -267201438),
      S.d("NkOYtWkMhL0=", 2075584249),
      S.d("ZBV21Z9NUZ5JoMgl", -1554261597),
      S.d("ghuXre7U7/SsUScCMItkJenVgg8TSIBhh9Q=", 1961242722),
      S.d("O1kI1YTrrH9c8Amw", 730962387),
      S.d("lH2I3Larl9w8xg==", -1994838005)
   };
   private static final int WEAPON = 0;
   private static final int TOOL = 1;
   private static final int FIST = 2;
   private static final int BUCKET = 3;
   private static final int FLINT = 4;
   private static final int COBWEB = 5;
   private static final int OTHER = 6;
   private static Recovered_1a instance;
   private final Property enabled;
   private final Property requireUse;
   private final Property[][] gate = new Property[CATS.length][ITEMS.length];

   public Recovered_1a(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("oXlMLcTpIsqbWHKzDYCq2hcx", 106486866),
         S.d("9HKuly9XnuIBZFXJeWE=", -352064517),
         false,
         S.d(
            "ukCPu0HVZGL4pPYiZWTvJU5S5rDyJibU3Tzz3KwsGmi5yMR6+AzFgvQhEJbuaPAZWu2mHEG/6moad2fomyw3No2Mvwnk2EdSjQPC5kf5hmAsDAGV30klirHXSNNJlQemMY6n0lLjyMw=",
            -160231759
         )
      );
      this.requireUse = var1.get(
         S.d("eUeWae8ov2lpcb6G+DsWSXPE", 1372125417),
         S.d("ID9r1qmNVQKD3ti25I1p0wnP0ckE3yEfwwZkTGUEodQ=", 1269126478),
         false,
         S.d("swE8Fepf4xGbk+CoEFObbcGpmvu1ngeDIHvmo6xw36+G5D/1fTxRb8vtFpOgTYU3kiIElVRUXy6LLnIeky4=", -186542103)
      );
      var1.getCategory(S.d("V/bVR7uffDzcFS9QvxPUUoqK", -637873945)).remove(S.d("dKkdLaeSFuE5pa3UsCpc0kWq", -867955379));

      for (int var2 = 0; var2 < CATS.length; var2++) {
         Property var3 = var1.getCategory(CAT_IDS[var2]).remove(S.d("Q9db9gKhugJ36w==", 383205909));

         for (int var4 = 0; var4 < ITEMS.length; var4++) {
            this.gate[var2][var4] = var1.get(
               CAT_IDS[var2],
               ITEMS[var4],
               var4 != 0 || var3 == null || var3.getBoolean(),
               S.d("S05XO8ccinLY6nswR4U6OjC9DsvvtYIWbYsIVlo0k8Q=", -388837356)
                  + CATS[var2].toLowerCase()
                  + S.d("qsKDns4oIbNV33etuGlhs2Xj7V4wxJ5AR5mBsb/0", 326111291)
                  + article(ITEMS[var4])
                  + (var4 == 0 ? S.d("J7lrI9Q5POoWZOSdE8DJcOnuQ4Eie0akIYUAKEddTqEB/GHCTO8kTHbohLY=", 667371436) : S.d("huw=", 152141330))
            );
         }
      }
   }

   private static String article(String var0) {
      if (S.d("L+2P3gOucfk=", 571435492).equals(var0)) {
         return S.d("4zQAVCCf5v6yPA9GHCs=", 1498057713);
      }

      char var1 = Character.toLowerCase(var0.charAt(0));
      boolean var2 = var1 == 'a' || var1 == 'e' || var1 == 'i' || var1 == 'o' || var1 == 'u';
      return (var2 ? S.d("NUnEUrtP", 1089124862) : S.d("IVwqBA==", -153114564)) + var0.toLowerCase();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireUseProp() {
      return this.requireUse;
   }

   public Property[][] gates() {
      return this.gate;
   }

   private static int itemIndex(ItemStack var0) {
      if (var0 == null) {
         return 2;
      } else {
         Item var1 = var0.getItem();
         if (Weapons.isWeapon(var0)) {
            return 0;
         } else if (var1 instanceof ItemPickaxe
            || var1 instanceof ItemAxe
            || var1 instanceof ItemSpade
            || var1 instanceof ItemHoe
            || var1 instanceof ItemShears) {
            return 1;
         } else if (var1 instanceof ItemBucket) {
            return 3;
         } else if (var1 instanceof ItemFlintAndSteel) {
            return 4;
         } else {
            return var1 instanceof ItemBlock && ((ItemBlock)var1).getBlock() == Blocks.web ? 5 : 6;
         }
      }
   }

   private static int catIndex(Minecraft var0, EntityPlayer var1) {
      if (Bots.isBot(var0, var1)) {
         return 1;
      } else {
         return Teams.isTeammate(var0, var1) ? 0 : 2;
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_1a var1 = instance;
      if (var1 != null && var1.enabled.getBoolean()) {
         if (var0 != null && var0.thePlayer != null && var0.theWorld != null) {
            MovingObjectPosition var2 = var0.objectMouseOver;
            if (var2 != null && var2.typeOfHit == MovingObjectType.ENTITY && var2.entityHit != null) {
               boolean var3 = var2.entityHit instanceof EntityArmorStand;
               if (var2.entityHit instanceof EntityPlayer || var3) {
                  if (!var1.requireUse.getBoolean() || var0.gameSettings.keyBindUseItem.isKeyDown()) {
                     int var4 = var3 ? 3 : catIndex(var0, (EntityPlayer)var2.entityHit);
                     int var5 = itemIndex(var0.thePlayer.getHeldItem());
                     if (var1.gate[var4][var5].getBoolean()) {
                        EntityPlayerSP var6 = var0.thePlayer;
                        float var7 = var0.playerController.getBlockReachDistance();
                        Vec3 var8 = var6.getPositionEyes(1.0F);
                        Vec3 var9 = var6.getLook(1.0F);
                        Vec3 var10 = var8.addVector(var9.xCoord * var7, var9.yCoord * var7, var9.zCoord * var7);
                        MovingObjectPosition var11 = var0.theWorld.rayTraceBlocks(var8, var10, false, true, false);
                        if (var11 == null) {
                           var11 = var0.theWorld.rayTraceBlocks(var8, var10, false, false, true);
                        }

                        var0.objectMouseOver = var11;
                        var0.pointedEntity = null;
                     }
                  }
               }
            }
         }
      }
   }
}
