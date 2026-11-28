package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.InboundPackets;
import com.snowy.util.Knockback;
import com.snowy.util.OwnFireballs;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class v {
   public static final String CAT = S.d("MJBN29SFqKrz9DEGCUXQcQ==", 615240384);
   private static final String OLD_CAT = S.d("gctdprzl9Q4J/AcZb0baZK3DE2gqpXxRtEUUmA==", -1648940970);
   public static final String LEGIT = S.d("bJLiTLmpUEa8+A==", 1500014061);
   public static final String INTAVE = S.d("XtfOgPDy+HGghfRz", 168912546);
   public static final String DELAY_SELECT = S.d("DSDhETZ/T8rZJwqvd87KoAjtMvTJlfGe", 546807969);
   private static final String OLD_JUMP_RESET = S.d("67R9MSuG+249yhdh4QSWq8N35Eg=", 830236744);
   public static final String REDUCE = S.d("AynoaOCT4xSmKbP9COs=", 1270665926);
   private static final String[] MODES = new String[]{
      S.d("3hDr8iP7Wk8Y3A==", 760908746),
      S.d("fytaag2qa7jfbIQj", -672522076),
      S.d("xGE+sofTdvmmkD9+Q1np0nZJ1Eq6Cl71", -308130912),
      S.d("GVeajchDHTyaBKA8vaE=", 1183709547)
   };
   private static final String INTAVE_LATEST = S.d("54i53ypQQfTK7U17FXx/KWlBmbXj+N6m9Yw=", 1945945527);
   private static final String INTAVE_13 = S.d("B7UxGIlQVshdVIToVOFmVzzS", -83180317);
   private static final String[] INTAVE_MODES = new String[]{
      S.d("ufPTVuz2XLAlNGc2hZHDL/z3c3oVypilATQ=", 1263414220), S.d("5IHrqzs7+CJRvA1ij335VXWk", -356579604)
   };
   private static final int M_LEGIT = 0;
   private static final int M_INTAVE = 1;
   private static final int M_DELAY = 2;
   private static final int M_REDUCE = 3;
   private static final int HOLD_CAP_TICKS = 100;
   private static v instance;
   private final Property enabled;
   private final Property mode;
   private final Property intaveMode;
   private final t jadeReduce;
   private final u reduceMode;
   private final Property requireRange;
   private final Property range;
   private final Property requireWeapon;
   private final Property requireForward;
   private final Property requireLeftClick;
   private final Property jumpReset;
   private boolean wasEnabled;
   private volatile InboundPackets.Hold delayHold;
   private volatile int delayTicks;
   private volatile boolean resetPending;
   private boolean delayJumped;
   private volatile boolean allowed = true;
   private final Property chance;
   private final Random chanceRandom = new Random();
   private volatile boolean skipThisHit;
   private final Set<Packet<?>> heldHits = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private double fallDistance;
   private long fallIgnoreUntil;
   private long projectileAt;
   private long projectileScannedAt;
   private Object projectileScannedWorld;

   public v(Configuration var1) {
      instance = this;
      if (var1.hasCategory(S.d("HL0EaxC9OBYfdN0z6oM0R5KoHQxpMX5/yzUxew==", 286008422))) {
         ConfigCategory var2 = var1.getCategory(S.d("vxWioYoxTCr8R/rws2ffySBmlgGv34595EepVg==", -2064186130));
         ConfigCategory var3 = var1.getCategory(S.d("uHnNuhtw2ksITbmWZQG36g==", -1065804128));

         for (Entry var5 : var2.entrySet()) {
            if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      ConfigCategory var8 = var1.getCategory(S.d("i58CVF1TgYIbGL04R5TYPw==", 288082418));

      for (String var6 : new String[]{
         S.d("AW5eWfNj613ycK3Y", 1208767004),
         S.d("SFxIBM3p3xoYy505EWiW76O0", 1720738110),
         S.d("4QcLOgfbH62Qr+ZcdDOKuEhJggeR8A==", 2135077749),
         S.d("Nl9PrPmVFcrEqC3+o5nYEz3ovTA=", 1415273221),
         S.d("6KQDlwiRfzc0Dup3CwAGbuE4", 402097171),
         S.d("znD/7zn4pIQiZp5itzxBHMhI3uM=", -1263395728),
         S.d("rfc4HlietHYS1iogu6hMdUOHt0E=", 978657701),
         S.d("oyHK7du+dhqKZOHcvYCqtFe+c5w=", -1916509585),
         S.d("vP6spe2SRRX7CgRfzV7Km36+42cFeeuhi0/GWA==", 1666233755),
         S.d("4pqRbKZzKUYC9KxO+jlYBajUWQqp+URi", -1549975964),
         S.d("xRc3C0teDHa+tPGz1MA95iPS7nUBOsXG+mW/pA==", 1379672668),
         S.d("ZMBRi/hYP6u1YV+UvVsLE/vspca58GiIc3r/QyfQv3qirr6lckdCzpuvaqg=", -821732051)
      }) {
         var8.remove(var6);
      }

      this.enabled = var1.get(
         S.d("DosMX0O/JSGtSjs0Jti7tQ==", -1690294263),
         S.d("BmxkHCl9JwsjNyfztSE=", 474247242),
         false,
         S.d("5qkTp8FlYub8MZPDR1ls4FMsZzv2vLob6NZJiAlgpQ/yGGhSpA4/ftV/TSa4i7LJIBYk16S0WAqU6zJ+qQY=", 1554075912)
      );
      Property var10 = var8.get(S.d("5NPCbwb34s8=", 1839008317));
      if (var10 != null && S.d("UlhcYr/40yqDwzIW", -1050782023).equals(var10.getString())) {
         var10.set(S.d("9LkOWg9LAA3mH7HjCvU=", 1117878868));
      }

      this.mode = var1.get(
         S.d("VEgT03VmOg3px9gDzXjooA==", 529688822),
         S.d("K9fNonl9N/I=", 644088181),
         S.d("bICqoWkj007vECfc", -1553225899),
         S.d(
            "rB8Fd6YTiEO/xK2ygk+3mWqugN+QOhpmrQ8b2QG+tOhdhDlv2GYQx6QWfpIe46bT9Ydc6WKmnUf98gL84/KNrqdzJt8yHXr9sT74WCvdtVBRXvZipGi5rCqoi5W+5Tr1lWRm/d7BnAlHLRnp/uQFyjIiyN6w9GyEXGC4a4IIn5ED+FO2l0NXZce6e7Sx7sJe+eDSoRTUkkM0+BKvynFVtisHLdct4FDFa+OKGHHjELN/zcPJlW2oDK2KbfeuPY0CX1njBTiv/fGND+HLxjD5JRvRh+EhC6G46IyVgc88FvuiV8QaveYhSAWQUnezK7P7HucUUOs+BBicFyiUKeX8hov1P8Jvd/aBnJ+E4+wjBauEFvmbnQ8+4Y3xkRpqSpMF+1pr6nkdXfI8BMBDhbHYSggubpNAjM50mNyXNgvL2tPG0Kvyi1mAQhpb7iT4rcxJUJqLPaDvsr3FVc1gmdlGf3i3ljp4EKbg58Z2sdWu9KVq33jM3M1x2IgPwZpzYLx36pXbSgTpzz+VW2mSQneq7W2ynaESgHxtn3DLMOJ2cnC5kKf6mMvWn57may/+S/V8lxYIH7BmjNDjUvi1bQzozOOruWac1KN0B1odNDUk62pyPJSGVxKLGA6oyo/93uX9UBM=",
            1643669677
         ),
         MODES
      );
      if (S.d("SRl7C2sZxPTgpTrYcHf0KTSOfiM=", 641415485).equals(this.mode.getString())) {
         this.mode.set(S.d("s3FXJtoGo8SuaJFp81HLAaHv60FnFzeB", 268985232));
      }

      if (!Arrays.asList(MODES).contains(this.mode.getString())) {
         this.mode.set(S.d("XGNoEydMoiDGG5VD", -459515306));
      }

      var8.remove(S.d("fSqr50CaH5itYtJjQHamGW2g", 1307806633));
      var8.remove(S.d("wJzazml4AADKA0lVAeeM2vUkS75v9g==", -1980730662));
      var8.remove(S.d("0/pORobuCxI=", 722204553));
      this.intaveMode = var1.get(
         S.d("A8+BVafOJ83E8QEFVyridA==", 2090106826),
         S.d("WmDw6SHqWskslDHdOd5va/JEq1gqKw==", 1854064444),
         S.d("7ZibB3vyzWyfhjoCKqbOGUTLDglA+Hg+aqU=", 2023142684),
         S.d(
            "zqbdUGAwkfMM4o92G7prDDi6XRTMN9JyhGJ4cbvNjeNw4f9H86z++Vm2k6p4HGV86fWiZav0wjnNY7VRGA7FQrMpmUCzqN3y3mT2GsYiLQEG1cQmXgohC5liAU20qxxsijgOrLg6l9pW4rIqFypOjpM7chAmIK6nmdCjq1VRA7AlQu8LYnfUS4G4269fm0Oty8VYVm3X5lKD54dndZiPR9m4mQTMJpl44X9qpNFY9Wx07UwytXWxubTzaosFvlaS",
            1425426731
         ),
         INTAVE_MODES
      );
      this.requireRange = var1.get(
         S.d("QQNhLI5lyPYVcFgnOUKyeQ==", -743967656),
         S.d("DA2ixqEb3Z3VS0Rb328lmTuzmuZ2qJHXFesTf7xXVZWzuwda4GRJr1VmGoRYMg==", -65280592),
         false,
         S.d("99gZy8kCBMGngyHSkaYeCvYmpczUYhpXUuAXDpmcoyDn2I63WQtC55XG9CVZcvaiQXdNa4lCybbcp64FquXHA3BI084QsSXuYVLEFw==", -62686142)
      );
      this.range = var1.get(
         S.d("QyIus56eXJJeMbcrZJOgag==", 359767273),
         S.d("7IZz/O6MNYhcRUwR0tgrqCAyZPOHEg==", -1162958207),
         5.3,
         S.d("LpMpWmgeDz3NMjzRUs0b6WBLidLqU+3mc6wv4SvBuMh2ks74nTYirx6qNed+k/lMp0vt/R2TkWEb3WlYP0rY57hrgJn4G92e", -1046421102),
         3.0,
         12.0
      );
      this.requireWeapon = var1.get(
         S.d("o5AFLpGryTw+wYoQ6WCcWg==", 900453986),
         S.d("URRPsBD/wgFDwoI68C9ADWYEK3Cqs3wfrIdEfmFpcCK5h2rCMOQXbbNE", 1881328874),
         false,
         S.d("gc/z9iwkW/MIds3C4CVaXeLxTntUXRi86OYVdjTT5u5KhlBdw8KUhLcP48rwMsIRDAvuuCK8tsouxpl0ZoSQ5/f7kxAjikvPznpHyRucFWutqUxcksjnS0B8dnVa0w==", -620903384)
      );
      this.requireForward = var1.get(
         S.d("OjWmzVlIig0hP/1m+namSw==", -1811129619),
         S.d("ZzqOBYrFUnZLAsseNogroRnTnXtTp64ASFBtzNqJFsVPe6oc2CQ=", 1708065419),
         false,
         S.d("xnQKfgzx51UEek/TJAo5p6xZayBw7it+DZBCcPm4ZwLdDfCCCYFgmN3RdOq8qmvyrtB5SABq", 981033832)
      );
      this.requireLeftClick = var1.get(
         S.d("M7oxzSOTIv3AUJFJNV1XeA==", 1427783763),
         S.d("5oBlYE7CR4nn+DrYNMO/n+gjPLq8QuvCowxje/PCM8hdu+KX9wk7IgVBon/WYg==", -1789678662),
         false,
         S.d("Oj3fheIgFUtol/wHt3tAb+NHy3LEEPKq46YD7Jwm8qdoQMhNpj3kqQxt83HBQtWyJHciy87bD3bSqzpUM4M=", -108437970)
      );
      this.jadeReduce = new t(var1, S.d("oxuiGoDcURfZT32Ec9tQqA==", -1699314118));
      this.jumpReset = var1.get(
         S.d("JVNAQu81W41+asJ60SlTTA==", -1832763085),
         S.d("YFp8lMh3nMlz+ra5ATWDpJqy3oQ=", -84848746),
         true,
         S.d(
            "/N67XuLj/Yv2gyBE/r5wUtCw1Av11fj8wQ5o2GhDrPImfM3D1fNpLmO/4V9N1z5tsz7gEraDrt/kRNqQmC8pwZOfxC9v0lKyHs7/HNoMCkOT0VxdMh4foKIpFTZjvIf08YdCu0nY6RVh7B9b+h0jm7LvWYH6dqZNxXOrkic4XGGEPlDhJn332g==",
            496911545
         )
      );
      this.reduceMode = new u(var1, S.d("tHzQzkvP21QnxG8OTkN4bQ==", 1379829678));

      for (String var7 : new String[]{
         S.d("OMKAwWvOQJNZS2FWdFxWE5RZFoY=", -1892274591),
         S.d("siNhO4XkBmdu2PHiyAAkHKpBZGzfHiDguzvdAEz8RzykyUURxmqAqw==", 411144885),
         S.d("AEurhmMMZ+n+TR58t3IcnKtqWHEjDfxGC26QLeqkPwwirYz3", -376584828),
         S.d("1/2r+c3u", 1647456412),
         S.d("AiosAEBMXuw9uUH+DOUdfngY", 1199257450),
         S.d("SnNUlSp4yreDErWA6oY8gs9RB73vtswV", -1224295402)
      }) {
         var8.remove(var7);
      }

      Property var13 = var8.get(S.d("E1W5XzW7xkgpBAK+", -982166544));
      if (var13 != null && !var13.isIntValue()) {
         var8.remove(S.d("bdytmzHg2R2bIgjv", -477489225));
      }

      this.chance = var1.get(
         S.d("FjJbKcYAb09lGu9DV2S5WQ==", -1478165875),
         S.d("b8ylwFphzWvEzzYl", -1727453448),
         100,
         S.d("nZKzt0shQPJen5b3Fv+tI1aiLL0OkmYygnLjhkJY91NRbg2KuSJLTOiBIFK7rYLzZcZjG7RXOiYeGw==", -1853303347),
         0,
         100
      );
      Knockback.init();
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            v.this.onReceivePacket(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property requireRangeProp() {
      return this.requireRange;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property requireWeaponProp() {
      return this.requireWeapon;
   }

   public Property requireForwardProp() {
      return this.requireForward;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property chanceProp() {
      return this.chance;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property intaveModeProp() {
      return this.intaveMode;
   }

   public Property reduceProp() {
      return this.jadeReduce.reduceProp();
   }

   public Property jumpResetProp() {
      return this.jumpReset;
   }

   public Property forceReduceProp() {
      return this.reduceMode.forceReduceProp();
   }

   public Property autoSprintProp() {
      return this.reduceMode.autoSprintProp();
   }

   public Property reduceTicksProp() {
      return this.reduceMode.reduceTicksProp();
   }

   public static boolean reduceAttacking() {
      return u.isAttacking() || instance != null && instance.jadeReduce.isAttacking();
   }

   public Property hardResetProp() {
      return this.reduceMode.hardResetProp();
   }

   public Property hitWhileBlockingProp() {
      return this.reduceMode.whileBlockingProp();
   }

   private void onDisable() {
      this.jadeReduce.reset();
      this.reduceMode.reset();
      this.releaseDelay();
      if (this.delayJumped) {
         this.delayJumped = false;
         restoreJumpKey();
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.startTick();
      } else {
         boolean var2 = this.enabled.getBoolean();
         if (this.wasEnabled && !var2) {
            this.onDisable();
         }

         this.wasEnabled = var2;
         this.reduceMode.releaseKeys(!var2 || this.effectiveMode() != 3);
         OwnFireballs.tick();
         this.updateAllowed();
         this.delayTickEnd(var2);
      }
   }

   private void onReceivePacket(Packet<?> var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean() && nullCheck(var2) && var1 instanceof S12PacketEntityVelocity) {
         S12PacketEntityVelocity var3 = (S12PacketEntityVelocity)var1;
         if (var3.getEntityID() == var2.thePlayer.getEntityId()) {
            if ((this.delayHold == null || !this.delayHold.isActive()) && InboundPackets.wouldHold(var1)) {
               this.heldHits.add(var3);
            } else {
               this.skipThisHit = this.chanceRandom.nextInt(100) >= this.chance.getInt(100);
               if (this.allowed && !this.skipThisHit && !Knockback.onFire(var2.thePlayer)) {
                  int var4 = this.effectiveMode();
                  if (var4 == 2) {
                     this.delayOnVelocity(var3);
                  }
               }
            }
         }
      }
   }

   public static void onPreUpdate() {
      v var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.getMinecraft();
         if (nullCheck(var1) && Knockback.onFire(var1.thePlayer)) {
            var0.jadeReduce.closeWindow();
            var0.reduceMode.closeWindow();
         } else {
            if (var0.allowedNow() && !var0.skipThisHit && !f.isHoldingKnockback()) {
               var0.preUpdate();
            }
         }
      }
   }

   private void startTick() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (this.enabled.getBoolean() && nullCheck(var1) && this.effectiveMode() == 0) {
         if (Knockback.onFire(var1.thePlayer)) {
            this.jadeReduce.closeWindow();
         }
      }
   }

   private boolean allowedNow() {
      this.updateAllowed();
      return this.allowed;
   }

   private void preUpdate() {
      int var1 = this.effectiveMode();
      if (var1 == 3) {
         this.reduceMode.onPreUpdate();
      } else if (var1 == 0) {
         this.jadeReduce.onPreUpdate();
         this.reduceMode.jumpResetNow(Minecraft.getMinecraft(), false);
      }
   }

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      v var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 == null || !var1.heldHits.remove(var0)) {
         if (var1 != null
            && var1.enabled.getBoolean()
            && !var1.skipThisHit
            && nullCheck(var2)
            && var0.getEntityID() == var2.thePlayer.getEntityId()
            && var1.allowedNow()) {
            int var3 = var1.effectiveMode();
            if (var3 == 0) {
               var1.jadeReduce.onVelocity(var0);
               if (var1.jumpReset.getBoolean() && !OwnFireballs.pushingUs()) {
                  var1.reduceMode.armJumpReset(var0);
               }
            } else if (var3 == 3 && !OwnFireballs.pushingUs()) {
               var1.reduceMode.onVelocity(var0);
            }
         }
      }
   }

   private boolean sentThrough(Packet<?> var1) {
      int var2 = this.effectiveMode();
      if (var2 == 3) {
         this.reduceMode.onPacketSend(var1);
         return false;
      } else {
         return false;
      }
   }

   public static boolean onPacketSend(Packet<?> var0) {
      OwnFireballs.onSend(var0);
      v var1 = instance;
      return var1 != null
         && var1.enabled.getBoolean()
         && var1.allowed
         && !f.isHoldingKnockback()
         && nullCheck(Minecraft.getMinecraft())
         && var1.sentThrough(var0);
   }

   public static boolean onAttack(Entity var0) {
      v var1 = instance;
      if (var1 == null || !var1.enabled.getBoolean() || !var1.allowedNow()) {
         return false;
      }

      if (f.isHoldingKnockback()) {
         return false;
      }

      var1.attack(var0);
      return false;
   }

   private void attack(Entity var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (nullCheck(var2)) {
         if (this.effectiveMode() == 1) {
            if (var1 instanceof EntityLivingBase) {
               EntityPlayerSP var3 = var2.thePlayer;
               if (S.d("1F1/bbIRuWt54qgqzkOUmM8C", -1799382490).equals(this.intaveMode.getString())) {
                  if (var3.hurtTime > 0 && !this.isInLiquidOrWeb()) {
                     if (var3.onGround) {
                        var3.motionX *= 0.52;
                        var3.motionZ *= 0.52;
                     } else {
                        var3.motionX *= 0.8;
                        var3.motionZ *= 0.8;
                     }
                  }
               } else {
                  if (var3.hurtTime > 0 && var3.isSprinting()) {
                     var3.motionX *= 0.6;
                     var3.motionZ *= 0.6;
                     var3.setSprinting(false);
                  }
               }
            }
         }
      }
   }

   private void delayOnVelocity(S12PacketEntityVelocity var1) {
      InboundPackets.Hold var2 = this.delayHold;
      if (var2 == null || !var2.isActive()) {
         if (var1.getMotionX() != 0 || var1.getMotionZ() != 0) {
            if (Minecraft.getMinecraft().thePlayer.onGround) {
               this.resetPending = true;
            } else {
               this.delayTicks = 0;
               this.delayHold = InboundPackets.hold(S.d("Jkqfmd/24RWVogowpO38QVLMVuocZ7kI", 751588290), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(Packet<?> var1) {
                     return true;
                  }
               });
            }
         }
      }
   }

   private void delayTickEnd(boolean var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.delayJumped) {
         this.delayJumped = false;
         restoreJumpKey();
      }

      boolean var3 = var1 && this.effectiveMode() == 2 && nullCheck(var2);
      InboundPackets.Hold var4 = this.delayHold;
      if (var4 != null && !var4.isActive()) {
         this.delayHold = null;
         var4 = null;
      }

      if (var4 != null) {
         if (var3 && !var2.thePlayer.isDead && this.allowed && !this.isInLiquidOrWeb()) {
            this.delayTicks++;
            if (this.delayTicks >= 1 && var2.thePlayer.onGround) {
               this.releaseDelay();
               this.pressJump(var2);
            } else if (this.delayTicks >= 100) {
               this.releaseDelay();
            }
         } else {
            this.releaseDelay();
         }
      }

      if (this.resetPending) {
         this.resetPending = false;
         if (var3 && this.allowed && var2.thePlayer.onGround) {
            this.pressJump(var2);
         }
      }
   }

   private void pressJump(Minecraft var1) {
      if (!this.isInLiquidOrWeb()) {
         int var2 = var1.gameSettings.keyBindJump.getKeyCode();
         KeyBinding.setKeyBindState(var2, true);
         KeyBinding.onTick(var2);
         this.delayJumped = true;
      }
   }

   private void updateAllowed() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (!nullCheck(var1)) {
         this.allowed = false;
      } else {
         EntityPlayerSP var2 = var1.thePlayer;
         if (!var2.capabilities.allowFlying) {
            this.fallDistance = Math.max(this.fallDistance, var2.fallDistance);
            if (var2.onGround) {
               if (this.fallDistance > 3.0) {
                  this.fallIgnoreUntil = System.currentTimeMillis() + 750L;
               }

               this.fallDistance = 0.0;
            }
         }

         this.allowed = this.whyNot(var1, var2) == null;
      }
   }

   private String whyNot(Minecraft var1, EntityPlayerSP var2) {
      if (Recovered_1h.isFrozen()) {
         return S.d("8HCffXWRsnx02G4PMSVrBHjB0Yn9Easa7XViieCv3fUJbNIDa5nmf2GJ", 1981480844);
      }

      if (s.isOn()) {
         return S.d("Y8t37iTTgdlJQcSIzabHVze6wdth3m/9sdu8egIA8O94QQ==", 648262652);
      }

      if (Knockback.onFire(var2)) {
         return S.d("E5l1KtqC6qyRDuuZo9FYgJ5/8ZQ0pzkZaTLiM6hX4OXVH11e", 2075412818);
      }

      if (!var2.isPotionActive(Potion.jump) && !var2.isPotionActive(Potion.poison) && !var2.isPotionActive(Potion.wither)) {
         if (System.currentTimeMillis() < this.fallIgnoreUntil) {
            return S.d("FI1V3bai8zSjpU8z8xrAZ9oqVxzWPH142YqKvhZ7BtfPld30ciP8ULRq4I7xzg==", -1399941397);
         }

         if (this.projectileNear(var1, var2)) {
            return null;
         }

         if (this.requireForward.getBoolean() && !var1.gameSettings.keyBindForward.isKeyDown()) {
            return S.d("pifKDAmL9cq9p4cft5KlFUWzJUrPxivJFIpGbOdE/T3lJeuH", -850931371);
         }

         if (this.requireLeftClick.getBoolean() && this.effectiveMode() == 3 && !Mouse.isButtonDown(0)) {
            return S.d("WrMsHzlpWcODmn/PI4+jhIjgY0BvMGutWzWYgFFIrFSW+HdGssjlz+AWUEA=", -197008895);
         }

         if (this.requireWeapon.getBoolean()) {
            ItemStack var3 = var2.getHeldItem();
            if (!Weapons.isWeapon(var3)) {
               return S.d("NZQ2xPZZmpNRkEbQV8H+WV5Cyv3Ycnxz53q9uPQaO/M7Gn8k52ErSw==", -779566923);
            }
         }

         return this.requireRange.getBoolean() && !enemyWithin(var1, this.range.getDouble(5.3))
            ? S.d("shn6q89/J53NQSQce+O0c1Z1Q9aRTICbDSs3cwCargF2JA==", -1851162039)
            : null;
      } else {
         return S.d("/WGhIS2cBMtl0eQi8ngq2fMmeaWtvCCjhwCeqaaXlEHVARNaDz3tDhuDC1OPdUrB5aFPmE69MdM=", -701130754);
      }
   }

   private boolean projectileNear(Minecraft var1, EntityPlayerSP var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.projectileScannedAt < 40L && var1.theWorld == this.projectileScannedWorld) {
         return var3 - this.projectileAt <= 500L;
      }

      this.projectileScannedAt = var3;
      this.projectileScannedWorld = var1.theWorld;

      for (Entity var6 : var1.theWorld.loadedEntityList) {
         if (var6 instanceof EntityArrow
               && var6.motionX * var6.motionX + var6.motionY * var6.motionY + var6.motionZ * var6.motionZ > 0.01
               && var2.getDistanceToEntity(var6) <= 4.0F
            || var6 instanceof EntityFireball && !OwnFireballs.isOurs(var6) && var2.getDistanceToEntity(var6) <= 6.0F) {
            this.projectileAt = var3;
            break;
         }
      }

      return var3 - this.projectileAt <= 500L;
   }

   private static boolean enemyWithin(Minecraft var0, double var1) {
      for (EntityPlayer var4 : var0.theWorld.playerEntities) {
         if (var4 != var0.thePlayer
            && !var4.isDead
            && var4.getHealth() > 0.0F
            && !Teams.isTeammate(var0, var4)
            && !Bots.isBot(var0, var4)
            && var0.thePlayer.getDistanceToEntity(var4) <= var1) {
            return true;
         }
      }

      return false;
   }

   private void releaseDelay() {
      InboundPackets.Hold var1 = this.delayHold;
      this.delayHold = null;
      if (var1 != null) {
         var1.release();
      }
   }

   private boolean isInLiquidOrWeb() {
      EntityPlayerSP var1 = Minecraft.getMinecraft().thePlayer;
      return var1.isInWater() || var1.isInLava() || GameAccess.isInWeb(var1);
   }

   private int effectiveMode() {
      int var1 = this.modeIndex();
      return var1 == 1 && this.isHoldingKnockback() ? 0 : var1;
   }

   private int modeIndex() {
      String var1 = this.mode.getString();

      for (int var2 = 0; var2 < MODES.length; var2++) {
         if (MODES[var2].equals(var1)) {
            return var2;
         }
      }

      return 1;
   }

   private boolean isHoldingKnockback() {
      Minecraft var1 = Minecraft.getMinecraft();
      if (!nullCheck(var1)) {
         return false;
      }

      ItemStack var2 = var1.thePlayer.getHeldItem();
      return var2 != null && EnchantmentHelper.getEnchantmentLevel(Enchantment.knockback.effectId, var2) > 0;
   }

   private static void restoreJumpKey() {
      int var0 = Minecraft.getMinecraft().gameSettings.keyBindJump.getKeyCode();
      boolean var1 = var0 < 0 ? Mouse.isButtonDown(var0 + 100) : var0 > 0 && Keyboard.isKeyDown(var0);
      KeyBinding.setKeyBindState(var0, var1);
   }

   private static boolean nullCheck(Minecraft var0) {
      return var0.thePlayer != null && var0.theWorld != null;
   }
}
