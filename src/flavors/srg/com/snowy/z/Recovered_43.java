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

public final class Recovered_43 extends Mod {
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
      {S.d("ibpgiHEgxQw=", -1856537733), Blocks.field_150324_C},
      {S.d("22glCD6Weck=", 1437957011), Blocks.field_150325_L},
      {S.d("9cB7DpwAt1g=", -1488729600), Blocks.field_150406_ce, Blocks.field_150405_ch},
      {S.d("rLhnN8NzK1s=", -2046182852), Blocks.field_150344_f, Blocks.field_150364_r, Blocks.field_150363_s},
      {S.d("Jt6OewAPpoV4eebztNGSGIy/", 203837926), Blocks.field_150377_bs},
      {S.d("wIOPmMaxJ78BRgfx6/6JkQ==", 1194910850), Blocks.field_150343_Z},
      {S.d("1i6TJHhIUm5U2Q==", -2097920386), Blocks.field_150359_w, Blocks.field_150399_cn, Blocks.field_150410_aZ, Blocks.field_150397_co},
      {S.d("kkYjo7GXcuUjJByOYkg=", 787531131), Blocks.field_150468_ap}
   };
   private final Property switchBack;
   private int previousSlot;
   private int toolSlot;
   private long heldSince;
   private BlockPos hovered;
   private long hoveredSince;

   public Recovered_43(Configuration var1) {
      super(
         var1,
         S.d("a2tAPIlI868WrWRXmHRmY5YQ", 165936976),
         S.d("E3fkw0EuluRImczi", 1886358324),
         S.d(
            "cvMBw1Bt9rIRwh/M4GIuHw6rSOJJJ2CB+9PAWvV3FhVIN+X1WB0M1ZC6ACE9d65Sxc4h1uSSC+vVG1etWRBVONM/Q3A8bZCMw2WZZz2lzEtllbrlAe86xeLNhr5UDH8e035nfg==",
            -1951353216
         )
      );
      this.kinds = new Property[KINDS.length];
      this.previousSlot = -1;
      this.toolSlot = -1;
      this.holdDelay = this.num(
         S.d("9j+ZDEyVSmVb+szm", -245502274),
         S.d("amyeFNkTYwnbsPLkJ3PKbAhgBnA=", -2015873265),
         0,
         0,
         1000,
         S.d("BdeSVg==", -1472601500),
         S.d("3U1grcEQ2SCZnNUDYl+9L2fA9UidnwdTe6ZG7np/LIosI3GG3oqnfSK1J5Fp8usN619ODpkPrs1tKZUKpjUYvQVmQwM1c3n2okzi0nPWDeUNWyisbh+LEXPr", 1067466314)
      );
      this.hoverDelay = this.num(
         S.d("8vsEDjYLcwMvSnSi", 1523584763),
         S.d("L/Bl8Mg348HIrgh30FsT9UaEkusr/Q==", -425042101),
         0,
         0,
         1000,
         S.d("vsyPvg==", -818075840),
         S.d("mz4uoLQecxdjR4dyUYysThM5VNkMG+X1PTiCj1zEcezgIcZbon0so9CsjDtUz33wz0zsynYYH8NLbiAvHOQUhhN+9E4R8U9XptcZLDj6jPzecrQ4iGxwvS3djCs=", 1673948529)
      );
      this.sneaking = this.bool(
         S.d("DkTIlaIEzvz/fkh3+gWzHtYOcAU=", 2021694682),
         S.d("vm4nIO4zLkqpxLPj/WmmkeZqqs44LubTinZHDGzqfziYo6xl4Oc=", -683365883),
         false,
         S.d("6skx45lvBd9joEiD+i7BiW85TvQ715dss2K55Mm+30DckcZODzB0Uw==", 1785113233)
      );
      this.notWithBlocks = this.bool(
         S.d("KTwhyliZY1MA/mWC6VAnuJLeTXY=", 1773092432),
         S.d("62vtOelXZZtRVzBuUiQaYSV+z3Jpdao5zo14w54ABTniwlC4", 2004421093),
         false,
         S.d("NX/loAgAZIRLzf/ivNVdK5anj/rMxT0Fm+iOP7nUI+omiDGHAEwpKfo2g3eAPf2K2V0=", -1371679892)
      );
      this.notWhenTargeting = this.bool(
         S.d("GyvSyMpGIBqvUtHkRg5H6zHYtuA=", 792522025),
         S.d("uBhm+i2pQNpDoixPPVATWou1QN15Rl6wQdLTD++hF1Ytj39d", 1630092173),
         false,
         S.d("5XCzTvCQeRVFRQkhPRDwmEzklnf7pZwAFQ3LEAnz4mfBdYxa/hJU281cU5sou0Crwa0BAAorxwmCR1CnHMUGBymZ9/8=", 1555033285)
      );
      this.useWeapon = this.bool(
         S.d("AT4eMJGK+NB02+oo3IctHixjA75unGDzZ3JAVUw5vqNfMQ==", -1812681565),
         S.d("u4TmEbohYWYj2jIg", 586534235),
         true,
         S.d(
            "fvqb68TPYsgum/lo0DDXNXJ1HA4K4RNRmyL68/XY7xIbE3At07oo2OivB8aIN4n1lUUX1gBJ+oPrf1uZFmzlTqmNfQ7KbjNgAAUu9sSCns4EfTMnfRuaU+e9KdIQlmnLEqo=", -1602416006
         )
      );
      this.useTools = this.bool(
         S.d("aG5T8MSE9RLUKo3V4NHoV+4bGnXvy5rJ2GSLFFTjc469yw==", 1047014868),
         S.d("9YjoLzNYKxu0Hg==", -460124474),
         true,
         S.d("LGhlYPjL95//PRsUER/PPSE2/x+m+BY1bJHSkC0v3LXUAvPj595+fmwU9DCS7W3JI8nRgh0KY0CTwrHsmh1gWpUqWcVOuOPRjJcf1zNmZlFJiydNiSkg+W0BIRM=", -1581410388)
      );
      this.useBlocks = this.bool(
         S.d("FF5sNyrIuxkyGlyX+EAH9RKw+TCBmQ4esAHqRJwqWwm9VA==", 882993086),
         S.d("6Zvyf7Lu/s1zzEVh", -629282576),
         true,
         S.d("lGHI1MaZCilyYiopvoq1s2NVNCC8sgIWtarMvzPXT5/Y9HbFgDFeeIn3hnaM+fVBXt8qxZEba/w=", 1226734126)
      );
      this.useOthers = this.bool(
         S.d("gTqlnOdz590700H33/hcg0zxOllk8WHqnzQZTeQW0HSIeg==", -997069110),
         S.d("XFhLmDCnYhEGk2x8", 1489293876),
         true,
         S.d(
            "ZX4m2NJ5wRrl6GDuSNRjUS7gmGIVquRfcPDEfgoByYktSj3RglYUf7VcaCqmmdmztM/6qD+SEShRZJSSdxUrv9ocurGbbZfAtdAtp64FJBtA3y9THk/NhbovSPcuzH/1PjZh0AHG5EI7jYo2t+tRPufzBQWtDNVF",
            1975457938
         )
      );
      var1.getCategory(this.cat).remove(S.d("+XiFnabNfxw+DpBH", -2007177740));

      for (int var2 = 0; var2 < KINDS.length; var2++) {
         String var3 = (String)KINDS[var2][0];
         this.kinds[var2] = this.bool(
            S.d("qaGFhgqACmqQ/tPL", -1429291332),
            var3,
            false,
            S.d("Aw9BS0UkED6rsOUFx+RZjQds", -1245569006)
               + var3.toLowerCase(Locale.ROOT)
               + S.d("IG9Uvhw9u2Vfz5iT+VYv0hUdV5M4L+MhU1QnJ783DKN3PymeXntpyO7NrOp9QA==", 1270570526)
         );
      }

      this.switchBack = this.bool(
         S.d("CkaO9e2G0kk=", 1438155700),
         S.d("c18s0Vl4/54J+IMw7aKA45Iiz+SQfQ==", -1548046502),
         true,
         S.d("upQJ0CY+jeYsHQMzCFWOiTy7Sf0bv6Tmi3ab59J4PeN62evPWLrU+UjzFJrXnl5gWNjH2VlHxM75PveLZLWNmzSHFhG5Qg==", 1555122765)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && this.on()) {
         EntityPlayerSP var3 = var2.field_71439_g;
         if (var3 != null
            && var2.field_71441_e != null
            && var2.field_71462_r == null
            && var2.field_71415_G
            && var3.field_71075_bZ.field_75099_e
            && !Claims.blocked(this, Claims.Resource.SLOT)) {
            long var4 = System.currentTimeMillis();
            boolean var6 = Mouse.isButtonDown(0) || var2.field_71474_y.field_74312_F.func_151470_d();
            this.heldSince = var6 ? (this.heldSince == 0L ? var4 : this.heldSince) : 0L;
            MovingObjectPosition var7 = var2.field_71476_x;
            BlockPos var8 = var7 != null && var7.field_72313_a == MovingObjectType.BLOCK ? var7.func_178782_a() : null;
            if (var8 == null || !var8.equals(this.hovered)) {
               this.hovered = var8;
               this.hoveredSince = var4;
            }

            if (this.toolSlot >= 0 && var3.field_71071_by.field_70461_c != this.toolSlot) {
               this.previousSlot = var3.field_71071_by.field_70461_c;
               this.toolSlot = -1;
            }

            if (var8 != null
               && var6
               && !var3.func_71039_bw()
               && (!this.sneaking.getBoolean() || var3.func_70093_af())
               && var4 - this.heldSince >= this.holdDelay.getInt(0)
               && var4 - this.hoveredSince >= this.hoverDelay.getInt(0)
               && (!this.notWhenTargeting.getBoolean() || !Recovered_25.hasTarget())) {
               int var9 = this.previousSlot >= 0 ? this.previousSlot : var3.field_71071_by.field_70461_c;
               ItemStack var10 = var3.field_71071_by.field_70462_a[var9];
               if (this.notWithBlocks.getBoolean() && var10 != null && var10.func_77973_b() instanceof ItemBlock) {
                  this.restore(var2);
               } else if (!this.allowsHeld(var10)) {
                  this.restore(var2);
               } else {
                  Block var11 = var2.field_71441_e.func_180495_p(var8).func_177230_c();
                  if (var11.func_149688_o() != Material.field_151579_a && !(var11.func_176195_g(var2.field_71441_e, var8) < 0.0F)) {
                     if (!this.listed(var11)) {
                        this.restore(var2);
                     } else {
                        int var12 = bestSlot(var3, var11, var9);
                        if (var12 >= 0) {
                           if (var12 != var3.field_71071_by.field_70461_c) {
                              if (this.previousSlot < 0) {
                                 this.previousSlot = var3.field_71071_by.field_70461_c;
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

      Item var2 = var1.func_77973_b();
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
      float var3 = speed(var0.field_71071_by.field_70462_a[var2], var1);
      boolean var4 = harvests(var0.field_71071_by.field_70462_a[var2], var1);
      int var5 = var2;

      for (int var6 = 0; var6 < 9; var6++) {
         ItemStack var7 = var0.field_71071_by.field_70462_a[var6];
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

      float var2 = var0.func_150997_a(var1);
      if (var2 > 1.0F) {
         int var3 = EnchantmentHelper.func_77506_a(Enchantment.field_77349_p.field_77352_x, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private static boolean harvests(ItemStack var0, Block var1) {
      return var1.func_149688_o().func_76229_l() || var0 != null && var0.func_150998_b(var1);
   }

   private void restore(Minecraft var1) {
      if (this.previousSlot >= 0 && var1.field_71439_g != null && this.switchBack.getBoolean()) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.toolSlot = -1;
   }

   private static void setSlot(Minecraft var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.field_71439_g.field_71071_by.field_70461_c != var1) {
         var0.field_71439_g.field_71071_by.field_70461_c = var1;
         GameAccess.syncHeldItem(var0.field_71442_b);
      }
   }

   @Override
   protected void onDisable() {
      this.restore(Minecraft.func_71410_x());
      this.heldSince = 0L;
      this.hovered = null;
   }
}
