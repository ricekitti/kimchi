package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Weapons;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_12 extends Mod {
   private final Property holdDelay;
   private final Property hoverDelay;
   private final Property sneaking;
   private final Property notWithBlocks;
   private final Property notWhenTargeting;
   private final Property useWeapon;
   private final Property useTools;
   private final Property useBlocks;
   private final Property useOthers;
   private final Property[] kinds;
   private static final Object[][] KINDS = new Object[][]{
      {S.d("S63Jth7Houo=", -20395704), Blocks.bed},
      {S.d("doO9ccIltOI=", 1644453525), Blocks.wool},
      {S.d("Kyoc3keDUNI=", -1005336892), Blocks.stained_hardened_clay, Blocks.hardened_clay},
      {S.d("p9DssF/f/6g=", 2115592097), Blocks.planks, Blocks.log, Blocks.log2},
      {S.d("jbpGKFwvDVfvd//bAAUGGQSI", -68634664), Blocks.end_stone},
      {S.d("8KhbyRuowTLcuvoriiwqjA==", -1872887408), Blocks.obsidian},
      {S.d("hcxOpmKCo5nsLA==", 1424075450), Blocks.glass, Blocks.stained_glass, Blocks.glass_pane, Blocks.stained_glass_pane},
      {S.d("2d8dsXvs5+j5IUhT19c=", -141880462), Blocks.ladder}
   };
   private final Property switchBack;
   private int previousSlot;
   private int toolSlot;
   private long heldSince;
   private BlockPos hovered;
   private long hoveredSince;

   public Recovered_12(Configuration var1) {
      super(
         var1,
         S.d("dKKuXhkNqrNjuFIWkWrrWeCT", 1922220461),
         S.d("Zy8LVHrUokHeNcjQ", 1999298645),
         S.d(
            "nD2AMQ8dREsyBgNv9nWZObUS305o9gtCV9FRTTefNZlCrRh/Zx2wER59CMoa0KgKRiEn07xDqprDV4SQgbxCq3KHK5Fwxd/L1aaCGPjWSntgzsZD7LluI/muBleJerwzzk2C2A==",
            1365633317
         )
      );
      this.kinds = new Property[KINDS.length];
      this.previousSlot = -1;
      this.toolSlot = -1;
      this.holdDelay = this.num(
         S.d("xkktMZBpJo+n3xPv", -1357912579),
         S.d("wI2+5YHpw472sQLH39gdmaJwfGw=", -2118667068),
         0,
         0,
         1000,
         S.d("NxPaSg==", -95217565),
         S.d("v1jOXe78dswvifY8XmJv04Iz+CKf9IhMP09HjUHtKc7RBJT1DdUtIUNSuevjB9ThfDEsjejgU73xht8sSfkUeLNLUmK4M59Q5u7l51r10EhlXwHaFd0zMqRw", -499963824)
      );
      this.hoverDelay = this.num(
         S.d("tUqCNgVjWPkm5Pz3", -380949118),
         S.d("dAO5EtJWXf3NcdAYVXFcmyCxRVqLPg==", -1652193662),
         0,
         0,
         1000,
         S.d("anI1Ww==", 1751435256),
         S.d("HIVjgVADE3RA+dbV8+MstHJZTVM6NSISI20y9x86g9h5jTZ0WFGTczsTlSlEv9dEqz38NYcADTso985/rRmtMB6CM3VxV/QxDV1ZgASlANOcZll6d5CzWi2SMJw=", 1733220224)
      );
      this.sneaking = this.bool(
         S.d("FeSP8WazGDUw7wrxyEnU3OwIlGU=", 1547468433),
         S.d("dci2LeJbNeL4uLjnNbE8p99Z06tLDAKaedyHehXjVnLFCpsTBKs=", -769273605),
         false,
         S.d("OzDF1jCCuZwI+uoOOWsCJ9iqaiIfOTGNKTz64l93AWAVznbEt9m5xg==", -360493371)
      );
      this.notWithBlocks = this.bool(
         S.d("f1E5gnywtJHQRdUT4oWbr2LLCNs=", 599746216),
         S.d("w+HPmeR5ezNkVUF9moj2Dh+J/cQZ2Mlb0povbxA0ChQPKA+i", -369721425),
         false,
         S.d("PXQiFt+UQPwDixtXFtdY6QvIuwtOSO05gyUSR3vJKzwLTckeApXryi79Y6I/YeSJv7o=", 1554615788)
      );
      this.notWhenTargeting = this.bool(
         S.d("ykaAEkuVHMCHtszPkHqftFvjqnk=", 781552210),
         S.d("L8Btr2uaNJbfpsqAVDizHxZxicz1K4RdcE8+Q8+FZGuji22S", 1892040165),
         false,
         S.d("fa00vuvrL7vm2oIZtR6mETtnoBQodXmNj1Y8kSy37jmlw3uVnmqI3gM/pdPhAKxRoB2lKXkGKjPYVcao2pXC+6FGmpU=", 358407461)
      );
      this.useWeapon = this.bool(
         S.d("18HKzdvoqz9Pxc4+KdZO0JAwUrEV24UpeRg9bJITtOQg5w==", -648348346),
         S.d("PjE8Q8egr6bgHUxZ", -1360030669),
         true,
         S.d("RQax51E5k78pmMxILIg78SSabu2N9c70g6iEZHKsjYelchPyIlMT76hLJlc4USKtmIceZiEqtqo7eWX8etye61j4Wyx1UDxmNartSeEuju0pdFgaVbrQamshqVfkHpxGgSc=", 838365596)
      );
      this.useTools = this.bool(
         S.d("qoS90rZQugYKYIUhLNTOyINae+9duwAwSbdlEViQJauI+w==", -340700068),
         S.d("mM+m0WTWyXlK0w==", -1234636819),
         true,
         S.d("9jJtlWRio4xGZ0foeq2ps4rLjRFrIvuVuaXTqcgQ0rzIoYWjSuchBeOkcLd83p7SGEfan59+nMJaPT47F841Q8ugbwQGSG6KP94KYvF+POcz+k/r/2GvaQd3SPw=", 1327345529)
      );
      this.useBlocks = this.bool(
         S.d("YuV24LYxLeTeu5mZN1Y+5gjgfs5q7Bmu2HQmYU3HHvGaGQ==", 1743525087),
         S.d("1CzJZ2+uqJSUxU1t", -594173842),
         true,
         S.d("VKxIfcgIQA0slt35Sp8UUc5Y4rABmj6najGYllUiYOzofl1u0N4ECZqwziq19v+Sok1Q33qojI0=", 1471511228)
      );
      this.useOthers = this.bool(
         S.d("MfvJO7jlz8VnKOlwqIAx4UwXFBFS5HCdJY/ca0hH3IKBYg==", -814999189),
         S.d("upOKi2p0QlXwdXKg", -461517292),
         true,
         S.d(
            "XuHAPXem26Z8L9d3O03QOCZ969I0tXyN0Wp8btPT/Aww8kZeQUN7xzNfc8gzmnQDTRtPzhdpsRCZFlQFft/J0SfkkiHyJzH923Sej2lgiBBN3154rddGa7d3efKj80Gxvf0euyPYlGftNm4Pa3XrOE+IVVnEWM7/",
            1046944760
         )
      );
      var1.getCategory(this.cat).remove(S.d("tsxk2dLe3YMnj47n", -860990004));

      for (int var2 = 0; var2 < KINDS.length; var2++) {
         String var3 = (String)KINDS[var2][0];
         this.kinds[var2] = this.bool(
            S.d("QSYXNLqP2fPueRno", 1783542134),
            var3,
            false,
            S.d("r16+jwmwROQsqWkmiJjFwVE7", -574058024)
               + var3.toLowerCase(Locale.ROOT)
               + S.d("uuwYp8NPCRlDCbBGW4fB/1WCnQSviK4bjfpRGfNF7fMDdlS0PASGZxOZTUf8QA==", 1976708149)
         );
      }

      this.switchBack = this.bool(
         S.d("ml4YiB1rCr8=", 716532726),
         S.d("zam/t2REDsZSrYBqzxU2jmYbQ/fa8w==", 159820897),
         true,
         S.d("AW8OC0DJzBZKzpm605CNU+MoKKVL21cj2EIn8mV4IZ3QXrbTxxJEKb9M0Lynv5fj0Q3rNFgj+vC+rl/2uNue0WeQSX/1tg==", -1172068320)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && this.on()) {
         EntityPlayerSP var3 = var2.thePlayer;
         if (var3 != null
            && var2.theWorld != null
            && var2.currentScreen == null
            && var2.inGameHasFocus
            && var3.capabilities.allowEdit
            && !Claims.blocked(this, Claims.Resource.SLOT)) {
            long var4 = System.currentTimeMillis();
            boolean var6 = Mouse.isButtonDown(0) || var2.gameSettings.keyBindAttack.isKeyDown();
            this.heldSince = var6 ? (this.heldSince == 0L ? var4 : this.heldSince) : 0L;
            MovingObjectPosition var7 = var2.objectMouseOver;
            BlockPos var8 = var7 != null && var7.typeOfHit == MovingObjectType.BLOCK ? var7.getBlockPos() : null;
            if (var8 == null || !var8.equals(this.hovered)) {
               this.hovered = var8;
               this.hoveredSince = var4;
            }

            if (this.toolSlot >= 0 && var3.inventory.currentItem != this.toolSlot) {
               this.previousSlot = var3.inventory.currentItem;
               this.toolSlot = -1;
            }

            if (var8 != null
               && var6
               && !var3.isUsingItem()
               && (!this.sneaking.getBoolean() || var3.isSneaking())
               && var4 - this.heldSince >= this.holdDelay.getInt(0)
               && var4 - this.hoveredSince >= this.hoverDelay.getInt(0)
               && (!this.notWhenTargeting.getBoolean() || !Recovered_0.hasTarget())) {
               int var9 = this.previousSlot >= 0 ? this.previousSlot : var3.inventory.currentItem;
               ItemStack var10 = var3.inventory.mainInventory[var9];
               if (this.notWithBlocks.getBoolean() && var10 != null && var10.getItem() instanceof ItemBlock) {
                  this.restore(var2);
               } else if (!this.allowsHeld(var10)) {
                  this.restore(var2);
               } else {
                  Block var11 = var2.theWorld.getBlockState(var8).getBlock();
                  if (var11.getMaterial() != Material.air && !(var11.getBlockHardness(var2.theWorld, var8) < 0.0F)) {
                     if (!this.listed(var11)) {
                        this.restore(var2);
                     } else {
                        int var12 = bestSlot(var3, var11, var9);
                        if (var12 >= 0) {
                           if (var12 != var3.inventory.currentItem) {
                              if (this.previousSlot < 0) {
                                 this.previousSlot = var3.inventory.currentItem;
                              }

                              setSlot(var2, var12);
                           }

                           this.toolSlot = var12;
                        }
                     }
                  }
               }
            } else {
               this.restore(var2);
            }
         } else {
            this.restore(var2);
         }
      }
   }

   private boolean allowsHeld(ItemStack var1) {
      if (var1 == null) {
         return this.useOthers.getBoolean();
      }

      Item var2 = var1.getItem();
      if (!(var2 instanceof ItemSword) && (!Weapons.isWeapon(var1) || var2 instanceof ItemTool)) {
         if (var2 instanceof ItemTool) {
            return this.useTools.getBoolean();
         } else {
            return var2 instanceof ItemBlock ? this.useBlocks.getBoolean() : this.useOthers.getBoolean();
         }
      } else {
         return this.useWeapon.getBoolean();
      }
   }

   private boolean listed(Block var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < KINDS.length; var3++) {
         if (this.kinds[var3].getBoolean()) {
            var2 = true;

            for (int var4 = 1; var4 < KINDS[var3].length; var4++) {
               if (KINDS[var3][var4] == var1) {
                  return true;
               }
            }
         }
      }

      return !var2;
   }

   private static int bestSlot(EntityPlayerSP var0, Block var1, int var2) {
      float var3 = speed(var0.inventory.mainInventory[var2], var1);
      boolean var4 = harvests(var0.inventory.mainInventory[var2], var1);
      int var5 = var2;

      for (int var6 = 0; var6 < 9; var6++) {
         ItemStack var7 = var0.inventory.mainInventory[var6];
         float var8 = speed(var7, var1);
         boolean var9 = harvests(var7, var1);
         if (var9 && !var4 || var9 == var4 && var8 > var3 + 0.01F) {
            var5 = var6;
            var3 = var8;
            var4 = var9;
         }
      }

      return var5;
   }

   private static float speed(ItemStack var0, Block var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = var0.getStrVsBlock(var1);
      if (var2 > 1.0F) {
         int var3 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private static boolean harvests(ItemStack var0, Block var1) {
      return var1.getMaterial().isToolNotRequired() || var0 != null && var0.canHarvestBlock(var1);
   }

   private void restore(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.thePlayer != null && this.switchBack.getBoolean()) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.toolSlot = -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.thePlayer.inventory.currentItem != var1) {
         var0.thePlayer.inventory.currentItem = var1;
         GameAccess.syncHeldItem(var0.playerController);
      }
   }

   @Override
   protected void onDisable() {
      this.restore(Minecraft.getMinecraft());
      this.heldSince = 0L;
      this.hovered = null;
   }
}
