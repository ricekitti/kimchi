package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.CombatTrace;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Weapons;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;

public final class Recovered_11 extends Mod {
   public static final String W_TAP = S.d("lBIYRDpFjZBqVg==", -1871151766);
   public static final String S_TAP = S.d("0tutDGufVkggRw==", 2007212311);
   public static final String SHIFT_TAP = S.d("Dd7TjpCyiXQpu8F/ARNFo3Mx", -666443132);
   public static final String SPRINT = S.d("A/VWHmbxqWh9XFLn", -1611492386);
   private final Property mode;
   private final Property delay;
   private final Property duration;
   private final Property between;
   private final Property chance;
   private final Property randomize;
   private final Property playersOnly;
   private final Property landingOnly;
   private final Property weaponOnly;
   private final Property damagedOnly;
   private final Property zestTap;
   private final Property disableBlockhit;
   private boolean useHeldUp;
   private static final int COMBO_GAP = 20;
   private int comboTarget = -1;
   private int comboHits;
   private int comboLastTick;
   private final Random random = new Random();
   private static Recovered_11 instance;
   private final Recovered_18 plan = new Recovered_18();
   private static final int LAND_WINDOW = 10;
   private int tick;
   private final Map<Integer, Integer> lastLanding = new HashMap<>();
   private World landingWorld;
   private int seenPushes = Knockback.hitPushes();

   public Recovered_11(Configuration var1) {
      super(
         var1,
         S.d("mH7sQz1V25RR+W3y3kLiAEI2nWRE0td3", 260989450),
         S.d("Fps6vuHVGhV4OuI6", 1607965025),
         S.d(
            "V/qhrKAplwGy4r5pHBD+DP/3D47nOSbKnFJk2edhrb7trmfVmhA5AqK/yy5SfXCgxq8UlL8KOUUy4oCzyZuY7jL+cFnjdwA/gzpfbe7v5CaSXPkIbhQjPPOlrNJWqA1ALpDC4pRy5FaWsQ==",
            -1114801100
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("BfGGJVlL5CCXlQ==", 1668488540),
         S.d("RO2GgNKI4c8=", -1657941626),
         S.d("IFiovKMTiL24/w==", -684772779),
         new String[]{
            S.d("z+2av4WSwR73cA==", 2063356526),
            S.d("i5UGJLpi0jHdPw==", -539866273),
            S.d("Eptdx7fGhy+YqEtrmFFLMpIf", -1603087966),
            S.d("u81RCV5hotJGW7WP", -1491829191)
         },
         S.d(
            "aAbTFEAreYpW/UINtqWsaZk3pqvA9ryz1Lxckf6jRNv5VzCd8v5qkmTYzPBr41OAcL/ZxzWsBQpgzjQRMsPlh8F5r2sXps4mWvpUmvqEv5VK6TnSwJwQTywUM5WiKyXt/NlHLsrxj91YscdY3mbRqbo5HcGGzSLnzPT5bNne+pfPOydLtOBwQ7Cm4TOi6gOmiE4pVQJckvfMaX7UF9EUoRVj/I7mR4WRfXYCjkYnlXuzuszqRtFry2rephg+i0Cy479tg/9KJ1j1sYXQJWLH0NMJloqz2HTAlW/dHLKQoyiLiqOuSVUwHq7L66sOa/az3Ii891taIl5yowJogKxKIWvHpdaZpFiwTC8=",
            -2026091533
         )
      );
      this.delay = this.num(
         S.d("eVmo86tzs/60kQ==", 641199445),
         S.d("owZ9pJ+4yzpP0g==", 1579191687),
         50,
         0,
         500,
         S.d("QhFEag==", -1113830008),
         S.d("btuPcCEfB3BErsMogkcV7UX3PEZ9GOjKRDtyQOsnkldOGIkvuC3zV24NzZHRA3FOQUlNfTr+", -258260698)
      );
      this.duration = this.num(
         S.d("WV+De/Pd8OZjwg==", 1447418626),
         S.d("0ZhD5lhcFAH13O+ZtG2Y6w==", 1933978236),
         2,
         1,
         5,
         S.d("bBCbNJQx+U9BJae/", 896880708),
         S.d("7bzp5Np0b/3FJhQal/3aNM2T0PzUy+ve/iXUBQvdUno=", -1678919039)
      );
      this.shownWhen(this.duration, new Mod.Shown() {
         @Override
         public boolean shown() {
            return !S.d("g7H+zYTv2lcSuYCY", 95488093).equals(Recovered_11.this.mode.getString());
         }
      });
      this.between = this.num(
         S.d("TIqGXqOsgPcY+A==", -919739611),
         S.d("eoTsxaA7lmKVNTxIflI=", 1785324903),
         300,
         0,
         1000,
         S.d("DVuv3g==", 1131953965),
         S.d("C4cTyDoqNLtomGKLy1k5+FtBH0ucNnNegMj3GPz4V/Y0d9QPhKKAdp+3XE0JxDaCFIBWtxPQ", 65352632)
      );
      this.chance = this.num(
         S.d("apvTG5Wz/KV7Sg==", 653179338),
         S.d("/Fu0JZ7E+/+/l/XO", 302646419),
         100,
         0,
         100,
         S.d("GwM=", -1116412881),
         S.d("/okSwdXWv869hqFlOTkiPujYrRUCCIXPnhUxzOtqMjmGGEM78xjw3RgP8PbBsx5rqyf2KEbmo8s/JhYpNX56KA==", 920972574)
      );
      this.randomize = this.bool(
         S.d("EJGAmCyhf1ow6Q==", 1849751516),
         S.d("L08yjFYCmMzyGCiAQm7z52ZxhFgZzlntgUYamj6gdr8=", -1097555534),
         false,
         S.d("Q6HXRw3gPTfN2yKev6RuDM0jivi7LbEhK7WHnYBLJ9vda566NH/1bOeIl8HtfmDT9yU=", -2082294245)
      );
      this.playersOnly = this.bool(
         S.d("iKB/6UkM8IQD8V33cGPv9yyCtTI=", 621277000),
         S.d("Xm5JWgvcrz9cSA5VHRft6wxZaGMJtg56", 664535037),
         true,
         S.d("Jz3BqhCMZfrYe0xbsqWmW2NjxRUm3V83p4lvJSbZUTMj2eilBzprfsJzfuvSQw==", 881037350)
      );
      this.landingOnly = this.bool(
         S.d("ec9lk4Y2to6oHdvuWI1wVrWHs6k=", 2136144794),
         S.d("gBfmQSAKr83ffSmoVFOtjXXuBk6LhV/8IyrYzyHHtcPQtTYLCvE=", -435084049),
         true,
         S.d(
            "C8iH5HIO2jAIz0LMDMn0R2QiynCjuND9hkFWRsQDFfCtFtqoM3JAAtCHsHVGX+7UC61mT8EYup6VGxFA07lmDI+0ltgtegG880L6uePUS3BPl+o1nJ2YHlMOpTGvMlp4q4jaZOoKc9ySukVarKkUzh9OrBN2yxaehvT3lE/Pvh3mcdfyLEMCGZN2VvQ0zaXiYBuPh9OD",
            2044976282
         )
      );
      this.weaponOnly = this.bool(
         S.d("slzKG/vrqXXZ+Kqa6CzNe/ZqBdk=", -1101405317),
         S.d("tqaj3lBjrraXhqZdvRz/jlayEsTVbd4+uyJ0kNTGu14=", 1038985565),
         false,
         S.d("Mgikvhd08BUXk6cjR9FPeLhrArIbyPs9y+fqVhiKa5tGZF4SL5XEatQi3GliwHick5CQ60OAoe3Xg0/JJNrFtVqZ3L4HJYwb4LMzR1w0zlP/CAtsZhO7YeSJlaI=", -416764134)
      );
      this.damagedOnly = this.bool(
         S.d("7iEZ7CKxtldspw4w5zHOsp0HYR8=", -2033292487),
         S.d("0C1NWrpoCt/dOzibCEeRl5M+CpaF120WBry/fjTOza+J2EBc0rwAgA==", 840227384),
         false,
         S.d("K2VNGjuHdlqWmP3HyZ/g0hW98uwPqy83pLucl+T9eCrCd3p7X/Ptor1RcAry+lcSZuP1jVsSzaQ7+OgzU9OH80gY", 471953305)
      );
      this.zestTap = this.bool(
         S.d("cM/SPqGapDMLCYd1TlKMLA==", 1758975868),
         S.d("0c5kQHB3tPjKAVICkpVWIg==", -1759549163),
         false,
         S.d(
            "ezjbOrD5fABrn7NTIXDpcYMpA6PvJn3Fe44tadoNzTHU01uxEVsBYsxq+F3aoyiefOwSiBsVQDCNKQIqp+lJdjyrnXUb3f7+28BhQ3ExR2LSXlMOZobxhu6dZtbvLoLWYWRXqG+cR/Y8im53+Ipqe/OfHTAz/YvzQ0sVPgZ21HbVkSCgEtEPeN3I+Ny3UmVl1Vvfq8SOrSW0mmOlbSSjYVzavkG9N51lnZfjnI6+5s/7grQG0BkgLK4zanocKd79GLiIkajdlZLA/UMzIk1wfOJd/FY9Rd12E3zZZrypQxSGIZP8iB6K/Enicm5A5uNQEQsJGrSIYYbELMVdJO/fuKU5JHBdzIKE",
            -1434832681
         )
      );
      this.disableBlockhit = this.bool(
         S.d("xUs+26jd/SdV8kI3+1J/tQ==", -1992119630),
         S.d("mkeXSv/mWN2nPCebt+jEwIGBSJ7Z6FUf8XQKOOyuKvo=", -2132327142),
         false,
         S.d(
            "On9CMdhEeQ7gcu4h6Pjtl3SchMexDgPMWlrp12MbuLetx4CB4cjHlh6OFE8Ts9Wc6CsaUUvY9IMSUiFmsWbQfJLGnL1vlrPiCNRkMi6j5GndYZtRTuZLRSfdxC5oqZx9nEZL86XSwiTQGPvQ82hIYP2P8aHoppw1hNPrrBWgW4lN/LMZU4Xl/METzJXcY2qAuzvSgdL8PY+DbENHBbR4yzylsWKYBzFI241MR8UCrbroV+rAhPMQPvtXVSnRSCcxRrYS/W8T85j15enBCguM69UzNM7nueimT/tdEE4OaBKvo50iR7c=",
            1220556011
         )
      );
      this.shownWhen(this.disableBlockhit, new Mod.Shown() {
         @Override
         public boolean shown() {
            return Recovered_11.this.zestTap.getBoolean();
         }
      });
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).func_149565_c() == Action.ATTACK) {
         Minecraft var2 = Minecraft.func_71410_x();
         EntityPlayerSP var3 = var2.field_71439_g;
         if (var3 != null && var2.field_71441_e != null) {
            Entity var4 = ((C02PacketUseEntity)var1).func_149564_a(var2.field_71441_e);
            if (var4 instanceof EntityLivingBase && ((EntityLivingBase)var4).field_70725_aQ == 0) {
               Integer var5 = this.lastLanding.get(var4.func_145782_y());
               boolean var6 = var5 == null || this.tick - var5 >= 10;
               if (var6) {
                  this.lastLanding.put(var4.func_145782_y(), this.tick);
                  if (var4.func_145782_y() == this.comboTarget && this.comboHits > 0 && this.tick - this.comboLastTick <= 20) {
                     this.comboHits++;
                  } else {
                     this.comboTarget = var4.func_145782_y();
                     this.comboHits = 1;
                  }

                  this.comboLastTick = this.tick;
               }

               if (this.playersOnly.getBoolean() && !(var4 instanceof EntityPlayer)) {
                  return false;
               }

               if (!var3.func_70051_ag()) {
                  trace(S.d("px9C8jp+IQS5mI/m1wq1AjctS4FwSwofQunYqGnvEZsmuWimQoeBm1OSSkgzRyvR8UiqCbtOgzzshNJOSOA=", 113910032));
                  return false;
               }

               if (this.landingOnly.getBoolean() && !var6) {
                  trace(
                     S.d("eqaD8LJ/ugqaVij+WvjxeDOcwBk=", -1671681226)
                        + (this.tick - var5)
                        + S.d(
                           "BqKuoLcha7u63PHyV/PRBHFJUF1qeOuRxGR6BUMxXgqn4X9O9gtmIr6JTxjsWUAXwnglrEDh9HAzMKPqsqlKDpaMRmYrbWFoMd2VLDvYS20iazT3BOXufIQKoHXs+dI9tTk=",
                           -136751312
                        )
                  );
                  return false;
               }

               if (this.weaponOnly.getBoolean() && !weapon(var3.func_70694_bm())) {
                  trace(S.d("uo3vt6xGTRR/MYoMuepiPszChCBaSmuJUXiWj0mGJDSBO/iCTz4=", 1269914134));
                  return false;
               }

               if (!this.damagedOnly.getBoolean() || var3.field_70737_aN > 0 && !Knockback.hurtByEnvironment(var3)) {
                  if (this.plan.waiting() || this.plan.running()) {
                     trace(
                        S.d("xd0UXhaHsJ8u94mtPnXUBYTgvP0vY7muMLLCUykdUXTICV8TNUmcsWw1hBk=", 976226572)
                           + (this.plan.running() ? S.d("aQjOMqOT5DsIsp1qvNs=", 16042581) : S.d("+Mwo2thtWzUw12kCZnE=", -1004455719))
                     );
                     return false;
                  }

                  if (this.random.nextInt(100) >= this.chance.getInt(100)) {
                     trace(S.d("xsMCGaUjM4+Jp7jIgdxyyt75pCJbsXkXu79Ijt8zrNs=", -133351238));
                     return false;
                  }

                  long var7 = this.delay.getInt(50);
                  if (this.randomize.getBoolean()) {
                     var7 = Math.max(0L, var7 + this.random.nextInt(51) - 25L);
                  }

                  trace(
                     S.d("J2Q7D+VLgm0=", 1653994988)
                        + this.plan.hit(this.tick, (int)Math.round(var7 / 50.0), (int)Math.round(this.between.getInt(300) / 50.0), this.tapLength())
                        + S.d("XoDeKA==", -2072900643)
                        + this.mode.getString()
                        + S.d("AKk=", 819224571)
                  );
                  return false;
               } else {
                  trace(S.d("v/UlTL7+CNUNk7zzqQAzLX/KTXwRZkL91Gd8U9cDSG7+vknijnSuzeV9", -285503139));
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.field_71439_g != null && var2.field_71441_e != null) {
         this.tick++;
         this.holdUseUp(var2);
         if (this.landingWorld != var2.field_71441_e) {
            this.landingWorld = var2.field_71441_e;
            this.lastLanding.clear();
         } else if (this.tick % 200 == 0) {
            Iterator var3 = this.lastLanding.values().iterator();

            while (var3.hasNext()) {
               if (this.tick - (Integer)var3.next() > 200) {
                  var3.remove();
               }
            }
         }

         int var6 = Knockback.hitPushes();
         if (var6 != this.seenPushes) {
            this.seenPushes = var6;
            this.comboHits = 0;
            String var4 = this.plan.knockback(this.tick);
            if (var4 != null) {
               trace(S.d("MzoFU3VzvuE=", 1801370285) + var4);
            }
         }

         boolean var7 = (!this.landingOnly.getBoolean() || ServerSprint.spent()) && !this.inZestNonSprintWindow();
         String var5 = this.plan.startOfTick(this.tick, var7);
         if (var5 != null) {
            trace(S.d("eVzWB/4aLno=", 1816642321) + var5 + S.d("LLvz6A==", -1348477058) + this.mode.getString() + S.d("ToE=", -1564382311));
         }

         if (this.plan.running() && S.d("FvNZPWUbWNFvbVZS", 1102118789).equals(this.mode.getString())) {
            ServerSprint.requestStop();
            this.plan.applied();
            this.plan.ran();
         }
      }
   }

   @Override
   protected void onInput(MovementInput var1) {
      if (this.plan.running() && !S.d("bAxGk+V7MhGnUroG", -1979445715).equals(this.mode.getString())) {
         String var2 = this.mode.getString();
         if (var1.field_78900_b > 0.0F) {
            if (S.d("5pdT5R5gJ4skaA==", -721798347).equals(var2)) {
               var1.field_78900_b = 0.0F;
            } else if (S.d("lDYRKKp77acy6g==", 512458039).equals(var2)) {
               var1.field_78900_b = -1.0F;
            } else if (S.d("LhBYJg0fuDhBJASxrSv2K+LM", -1231205146).equals(var2) && !var1.field_78899_d) {
               var1.field_78899_d = true;
               var1.field_78900_b *= 0.3F;
               var1.field_78902_a *= 0.3F;
            }

            this.plan.applied();
         }

         this.plan.ran();
      }
   }

   public static int ticksUntilSprintBack() {
      Recovered_11 var0 = instance;
      return var0 != null && var0.on() ? var0.plan.ticksUntilStart(var0.tick) : -1;
   }

   public static boolean blocksSwordBlock() {
      Recovered_11 var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      return var0 != null && var0.on() && var0.disableBlockhit.getBoolean() && var0.inZestNonSprintWindow();
   }

   private static boolean knockbackItem(EntityPlayerSP var0) {
      return EnchantmentHelper.func_77501_a(var0) > 0;
   }

   private void holdUseUp(Minecraft var1) {
      int var2 = var1.field_71474_y.field_74313_G.func_151463_i();
      if (blocksSwordBlock() && var1.field_71439_g.func_70694_bm() != null && var1.field_71439_g.func_70694_bm().func_77973_b() instanceof ItemSword) {
         if (var1.field_71439_g.func_70632_aY() || this.useHeldUp) {
            KeyBinding.func_74510_a(var2, false);
            this.useHeldUp = true;
         }
      } else if (this.useHeldUp) {
         this.useHeldUp = false;
         KeyBinding.func_74510_a(var2, GameSettings.func_100015_a(var1.field_71474_y.field_74313_G));
      }
   }

   public static boolean blocksRightClick() {
      Minecraft var0 = Minecraft.func_71410_x();
      if (blocksSwordBlock() && var0.field_71439_g != null) {
         ItemStack var1 = var0.field_71439_g.func_70694_bm();
         boolean var2 = var0.field_71476_x != null && var0.field_71476_x.field_72313_a == MovingObjectType.BLOCK;
         return var1 != null && var1.func_77973_b() instanceof ItemSword && !var2;
      } else {
         return false;
      }
   }

   private boolean inZestNonSprintWindow() {
      EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
      return this.zestTap.getBoolean() && var1 != null && !knockbackItem(var1) && this.comboHits > 0 && this.skipsReset(this.comboHits + 1);
   }

   private boolean skipsReset(int var1) {
      return var1 >= 2 && var1 % 3 != 1;
   }

   private static void trace(String var0) {
      CombatTrace.event(var0);
   }

   private int tapLength() {
      return S.d("zvt4QpPi266zs3RH", -1510323811).equals(this.mode.getString()) ? 1 : this.duration.getInt(2);
   }

   private static boolean weapon(ItemStack var0) {
      return Weapons.isWeapon(var0);
   }

   @Override
   protected void onDisable() {
      this.plan.reset();
      this.lastLanding.clear();
      this.comboHits = 0;
      this.comboTarget = -1;
      this.seenPushes = Knockback.hitPushes();
   }
}
