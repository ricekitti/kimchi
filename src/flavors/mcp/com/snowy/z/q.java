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

public final class q extends Mod {
   public static final String W_TAP = S.d("z6bFPqm19Zr3PQ==", -17658539);
   public static final String S_TAP = S.d("nVHaru1cNSQvAA==", 601031864);
   public static final String SHIFT_TAP = S.d("YZPSHIzb7K7GuJ82qHoSQsO/", 1666430610);
   public static final String SPRINT = S.d("R2zns+uhc5a8eqrR", -166485070);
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
   private static q instance;
   private final r plan = new r();
   private static final int LAND_WINDOW = 10;
   private int tick;
   private final Map<Integer, Integer> lastLanding = new HashMap<>();
   private World landingWorld;
   private int seenPushes = Knockback.hitPushes();

   public q(Configuration var1) {
      super(
         var1,
         S.d("jDfoPNZKY8XcZrbM/AktcmR03RLPWODP", -1403152316),
         S.d("J5tUPF2AhQLiAUHD", -1798261365),
         S.d(
            "/z04WM+o/QaiAiDu2bkUI7akpPm4yo6FotGAytm+LXaAkeRL8xrferrAXXwWKriaHCRjrPRNBHWpN4w0x5mvpjAdPR/FbqCCAsEmSnj8Y/XZNAo7Uxkbv9XVYl2O2mIPgjZ26xqinfbhJg==",
            896662916
         )
      );
      instance = this;
      this.mode = this.mode(
         S.d("aD6UFzX5IpTGyg==", 112501038),
         S.d("4r6yRwTA2q8=", 557536523),
         S.d("oy9yfSYVGmTFFA==", -1992384300),
         new String[]{
            S.d("G4MnhQexqcE4sQ==", 210187087),
            S.d("VCxr+jEZk10Zlw==", -514090055),
            S.d("59dk4rRYxS3PAImEEzpnN33j", 420671508),
            S.d("H5N9Rzj8ck8MrEfR", -108336886)
         },
         S.d(
            "i6YypUK8PlYbyMkkw8/t2JdAT1G5Uib0xIyl1IYxx10qtx+PRdTMVK0BlL65PRDde8hafrJLTBWPXMV22gmradd9OwcNjwwqEVBhpdX2dN/h2XRHy7HBaBlmRqaTAa253boEozVTK7+iwURSiF9LKjAc0DczSjz6LGky+BSmXDx1vOPWbKhE71wKySIa+WNwz/M4BO26YbgdLZ8nRryWDUc9znvOTR8JFejAJZU8mphXugzfDw10BspL/Zrc1p1ZGjMLKABd2vMa39olNQZetWDQdjznuj2TIRQ08Jczr+5Su7hM3OO4Xh8CD0j/dxGV/yL7ZJJ7K31dIT6p72EUOB9zgChbPPaBfRk=",
            1787149912
         )
      );
      this.delay = this.num(
         S.d("gOOhntLDEIGatw==", -1769033549),
         S.d("PBMDi/yo5IFuLw==", -955299820),
         50,
         0,
         500,
         S.d("w0q7+Q==", -1334326165),
         S.d("LAehm7XeFtIJkD6NvoFWSuKimugpSmjuhCziv9H3tYbQd9tTjtzRgAdY7zKyNmgwqrJyqCNE", -1895334243)
      );
      this.duration = this.num(
         S.d("iKiJU5IrA95wCg==", 538660978),
         S.d("LXpLb599sjYTuj2GNmNyYw==", 444245113),
         2,
         1,
         5,
         S.d("Aw2BjLbcWYoJ3w//", -682933540),
         S.d("wclnJDWSpEXvwApdSPlq3vVvsCw6z51wdXJHhFThzy0=", -1070095406)
      );
      this.shownWhen(this.duration, new Mod.Shown() {
         @Override
         public boolean shown() {
            return !S.d("cMjkwY6Mby5bfibX", 604470177).equals(q.this.mode.getString());
         }
      });
      this.between = this.num(
         S.d("YKKnBPnJXs5W7Q==", -1731290779),
         S.d("3KSajhHqLJhM4NUjxng=", 1789795573),
         300,
         0,
         1000,
         S.d("YuA16w==", 661563677),
         S.d("9l/dZtI2jWOlu2s2XaI/YaycZR6kBink2B5PbCoX3Gj9oLoRw8KjuRPbwU7ZgHLasx1fmgQn", -879801723)
      );
      this.chance = this.num(
         S.d("584CjZ2QZY8mdw==", -1759340437),
         S.d("nNuXVPIElpInWJfo", -535726787),
         100,
         0,
         100,
         S.d("AuQ=", 260139837),
         S.d("GIXCpGdVTPoAgRQ5ISXe4Orc3ORd88L4Y31/kmgvei1fgOSKKWOmmRCMZKpRhXIFmIXhk1uFws6/TtSuhnhFJw==", 1323059074)
      );
      this.randomize = this.bool(
         S.d("d6Yb/Tun2RRIQg==", -1743865247),
         S.d("/wyyAkzz5ddUkmhSSWso/ZJiHX6zvKsItGQxGPKR1Vs=", 1096184077),
         false,
         S.d("hYhNNbSGPr+8Rk2o92kQXCwdZ+hJM2ncNosWVMyNVjkyCF5d4/NP2fPgXnzo+KrsLKM=", 1321689680)
      );
      this.playersOnly = this.bool(
         S.d("RdvM1cLngg8dxkTirnUEce4cqCk=", -2007054984),
         S.d("rw47+ksEHMJf18n1NT4IgpdI6uLl2x5H", -1032502531),
         true,
         S.d("tf0606a7F4LvPGHO5fNP8LqJMrU0FWSucgAe+4j0rM8TSyRJ6arcHHHF09C8CA==", -448338832)
      );
      this.landingOnly = this.bool(
         S.d("csvbK6EAoyDZXZGPAfZt54vXiLE=", 53664096),
         S.d("RjDHM99h0Fw8DMG4oTU1+IblKDxWjDAFfHcoGrPE/MZVjpKemSI=", 2054199515),
         true,
         S.d(
            "huHXuMs/2RehyY5ygcU3y7b/wmXlkcSm0BmlkC0uf4wsRuGkqQvBa55s+VYTyh4aw87ZBAg42kCrlOplOeNsttyZ23GW5vsHWn1o5IOLE9fDyY/uKF0KBuv1GdYs7N5VP3o+K+wcEI3J83ynUAlKgju7j+O0DSxo2KwEkxgDja0jwMQGTLgZ7c5khgwQZU/TOTl1hHd4",
            2029051098
         )
      );
      this.weaponOnly = this.bool(
         S.d("FCCGBvmnzsfSJG2P96i8GI2rO84=", -1590885315),
         S.d("8UxkBZxg7c8dC87/e4HuSbMI/yz4CrZTC5+wLROFel8=", -1781174879),
         false,
         S.d("BhP1NfB12nf2ZeGcQmwkiHHEYha1TL79YfkF716itOEMEppHS+vx6Y+iShc31L+c52bbSh3f3CmrMzBxHLnHlAOVaZphsjl3W31ksrcwhPAvaujztSCy28U4AOI=", -923570676)
      );
      this.damagedOnly = this.bool(
         S.d("+EAkM14ozaZjqBqKFi75WMDHWaw=", 1617073874),
         S.d("BO4p6j9/cCln8+4/snoXEOMsMv7+gGQGT2zzraMJdqGBQXLVm/NMBA==", -2041464092),
         false,
         S.d("okDmThAFDwr+jJbMpgqoWYCegR3Kefx5CH+k8ZQJLwUNvQ5ARGUo/+X9GXLGvz/f4Xn/tdVBixDlUKg7rKybMwMZ", 109198823)
      );
      this.zestTap = this.bool(
         S.d("hA0TXQknxlQSURvf1j4UJQ==", -84855369),
         S.d("mIkHWg2RN3ph/CwLHCecGg==", 382853779),
         false,
         S.d(
            "pXGf4kfGvjn3FKVBy7fro9iMZ3m93RdOJs+5Y9JxymnFCEKeCHs7+UWsLA2HVwe6P5JID+ITlA7OlEgcmCCqC1z8ewRzMqz3lNeQJKWWDtL1rpu75BRef5I3Nlgb6zO4SIjyqJfwRTKL+vYvL48JaWopkJHUF1PL1oxe3n4f89pBBVJqrQTmfR1EO4erFti22XCRuLaLvyUssxlDlOS6PeunLkl+4iQulmEft307b0iXQ08Ztj37UeWCgzs4vVTavZiQ3by4msxb8q3BKOOCmnVfgqq+es65hctO6qZ4tg54FRNCUTrBy1EearDYPf4KKDNCgWMyp+kSdMule5aBnL+a/iayTTUw",
            109380970
         )
      );
      this.disableBlockhit = this.bool(
         S.d("oVYaR1lRNPIGAG48h32cOg==", 891231580),
         S.d("9RqFfzzaDAvjvWUEGTzdZ9/Sz8ghfJGD+vrJCy/TKXM=", 2074899325),
         false,
         S.d(
            "7mu4VvGGPjoeY1Dggb9By79ER7Rk/OmA8hIbyZc9e8wLdEj99g2KGd0hYqZn17RyS+7TtaHrBYTvJrgJ9HKxZUBl+0mT0dmZ8LMX6cqma0YQjP+91RkndqUtZSe2iYbtWXszgD0+Kr/XRSgrERED6G/nS1Q6BBuCDIp7ddlRGuZvg6Gpley6RTkSlHN3YqGm5Q8pCmSxed5iwxIz4VpanT3h+6dttnyBdUqUy6qkr6T1ho1Uzr4tuOuE1x2CmEIaaApsskOc3tD2+pBNfCO7705ZCYG0poKOxXnQyASLSIYXSQE0iIc=",
            87386220
         )
      );
      this.shownWhen(this.disableBlockhit, new Mod.Shown() {
         @Override
         public boolean shown() {
            return q.this.zestTap.getBoolean();
         }
      });
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).getAction() == Action.ATTACK) {
         Minecraft var2 = Minecraft.getMinecraft();
         EntityPlayerSP var3 = var2.thePlayer;
         if (var3 != null && var2.theWorld != null) {
            Entity var4 = ((C02PacketUseEntity)var1).getEntityFromWorld(var2.theWorld);
            if (var4 instanceof EntityLivingBase && ((EntityLivingBase)var4).deathTime == 0) {
               Integer var5 = this.lastLanding.get(var4.getEntityId());
               boolean var6 = var5 == null || this.tick - var5 >= 10;
               if (var6) {
                  this.lastLanding.put(var4.getEntityId(), this.tick);
                  if (var4.getEntityId() == this.comboTarget && this.comboHits > 0 && this.tick - this.comboLastTick <= 20) {
                     this.comboHits++;
                  } else {
                     this.comboTarget = var4.getEntityId();
                     this.comboHits = 1;
                  }

                  this.comboLastTick = this.tick;
               }

               if (this.playersOnly.getBoolean() && !(var4 instanceof EntityPlayer)) {
                  return false;
               }

               if (!var3.isSprinting()) {
                  trace(S.d("eAiAJpoJdz4AfcnsOisqQ8n9y87JOffvOfxmhBRbLKO5YPInNgThA+aeNpOpoPs5I2A7ha9ClYevkdqV/TY=", -731865935));
                  return false;
               }

               if (this.landingOnly.getBoolean() && !var6) {
                  trace(
                     S.d("n3rprYIYVl5juI4gH+IuCtxAxSA=", 1154071917)
                        + (this.tick - var5)
                        + S.d(
                           "gg+Uvx9c8VB2cWvgmDvckbOS3xGIceOk+l+naCQcg1sTLcdXY/inhh2Pf5BGBV1U6lsCG/UQ9Za9p06uyuEaNJy8NeDRjS2HvkWn4MDF1l4izvhmxYw7nh+N6MUw0zLRQcs=",
                           2048152274
                        )
                  );
                  return false;
               }

               if (this.weaponOnly.getBoolean() && !weapon(var3.getHeldItem())) {
                  trace(S.d("bTTykfSKlB2hppu10RwsxDaVvtN/TnQSE3sn2RUyLdIupamzQ10=", -925580184));
                  return false;
               }

               if (!this.damagedOnly.getBoolean() || var3.hurtTime > 0 && !Knockback.hurtByEnvironment(var3)) {
                  if (this.plan.waiting() || this.plan.running()) {
                     trace(
                        S.d("BXLf5A78ZV3hpu55mbkq/XX4iGPzpOfIMDugop0Z/VlxL1iCgJMKjvC8aFc=", -1647246588)
                           + (this.plan.running() ? S.d("HkpfUUdgZ9cM8wSVMvQ=", 1718265383) : S.d("Lfklasovklaap21/tg8=", 1130397853))
                     );
                     return false;
                  }

                  if (this.random.nextInt(100) >= this.chance.getInt(100)) {
                     trace(S.d("0jodKm4/yezfNYTwfwJSCzYzQvYaVC4hRvO4Td0r8kQ=", 311995827));
                     return false;
                  }

                  long var7 = this.delay.getInt(50);
                  if (this.randomize.getBoolean()) {
                     var7 = Math.max(0L, var7 + this.random.nextInt(51) - 25L);
                  }

                  trace(
                     S.d("D7lj4q+c4DA=", 1725037308)
                        + this.plan.hit(this.tick, (int)Math.round(var7 / 50.0), (int)Math.round(this.between.getInt(300) / 50.0), this.tapLength())
                        + S.d("u90b0Q==", 2049455178)
                        + this.mode.getString()
                        + S.d("vOs=", -1528897339)
                  );
                  return false;
               } else {
                  trace(S.d("F6yFK72AY++dXnbEYJBZX4ASjUk8UYzaBAR7EBndxOJfkwOlEdgeK9SE", 943025917));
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && this.on() && var2.thePlayer != null && var2.theWorld != null) {
         this.tick++;
         this.holdUseUp(var2);
         if (this.landingWorld != var2.theWorld) {
            this.landingWorld = var2.theWorld;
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
               trace(S.d("RtwzwbrV8cs=", -645041310) + var4);
            }
         }

         boolean var7 = (!this.landingOnly.getBoolean() || ServerSprint.spent()) && !this.inZestNonSprintWindow();
         String var5 = this.plan.startOfTick(this.tick, var7);
         if (var5 != null) {
            trace(S.d("iO3yg2Rhu+Y=", 1045111249) + var5 + S.d("SOTqHQ==", 1074657293) + this.mode.getString() + S.d("FZA=", -1117695219));
         }

         if (this.plan.running() && S.d("rU97Z0kv4SVIpf0P", 1100236295).equals(this.mode.getString())) {
            ServerSprint.requestStop();
            this.plan.applied();
            this.plan.ran();
         }
      }
   }

   @Override
   protected void onInput(MovementInput var1) {
      if (this.plan.running() && !S.d("e0CYFz5uYR2YNIre", 871363223).equals(this.mode.getString())) {
         String var2 = this.mode.getString();
         if (var1.moveForward > 0.0F) {
            if (S.d("mddKG0c+hJL5Aw==", 806893094).equals(var2)) {
               var1.moveForward = 0.0F;
            } else if (S.d("TPbIZX4w0ZJu+g==", -1352689107).equals(var2)) {
               var1.moveForward = -1.0F;
            } else if (S.d("SMCzpLxsK++kLvIe2wEkj/KO", 951712140).equals(var2) && !var1.sneak) {
               var1.sneak = true;
               var1.moveForward *= 0.3F;
               var1.moveStrafe *= 0.3F;
            }

            this.plan.applied();
         }

         this.plan.ran();
      }
   }

   public static int ticksUntilSprintBack() {
      q var0 = instance;
      return var0 != null && var0.on() ? var0.plan.ticksUntilStart(var0.tick) : -1;
   }

   public static boolean blocksSwordBlock() {
      q var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      return var0 != null && var0.on() && var0.disableBlockhit.getBoolean() && var0.inZestNonSprintWindow();
   }

   private static boolean knockbackItem(EntityPlayerSP var0) {
      return EnchantmentHelper.getKnockbackModifier(var0) > 0;
   }

   private void holdUseUp(Minecraft var1) {
      int var2 = var1.gameSettings.keyBindUseItem.getKeyCode();
      if (blocksSwordBlock() && var1.thePlayer.getHeldItem() != null && var1.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
         if (var1.thePlayer.isBlocking() || this.useHeldUp) {
            KeyBinding.setKeyBindState(var2, false);
            this.useHeldUp = true;
         }
      } else if (this.useHeldUp) {
         this.useHeldUp = false;
         KeyBinding.setKeyBindState(var2, GameSettings.isKeyDown(var1.gameSettings.keyBindUseItem));
      }
   }

   public static boolean blocksRightClick() {
      Minecraft var0 = Minecraft.getMinecraft();
      if (blocksSwordBlock() && var0.thePlayer != null) {
         ItemStack var1 = var0.thePlayer.getHeldItem();
         boolean var2 = var0.objectMouseOver != null && var0.objectMouseOver.typeOfHit == MovingObjectType.BLOCK;
         return var1 != null && var1.getItem() instanceof ItemSword && !var2;
      } else {
         return false;
      }
   }

   private boolean inZestNonSprintWindow() {
      EntityPlayerSP var1 = Minecraft.getMinecraft().thePlayer;
      return this.zestTap.getBoolean() && var1 != null && !knockbackItem(var1) && this.comboHits > 0 && this.skipsReset(this.comboHits + 1);
   }

   private boolean skipsReset(int var1) {
      return var1 >= 2 && var1 % 3 != 1;
   }

   private static void trace(String var0) {
      CombatTrace.event(var0);
   }

   private int tapLength() {
      return S.d("4MtOYtxnw8Q7q2h4", 1462890797).equals(this.mode.getString()) ? 1 : this.duration.getInt(2);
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
