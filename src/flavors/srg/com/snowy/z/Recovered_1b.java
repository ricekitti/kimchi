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

public final class Recovered_1b {
   public static final String CAT = S.d("X3Kt4ZYrXGPGUZRAyf05vQ==", -1558237911);
   private static final String OLD_CAT = S.d("OYwNoYkJRUxT7v725netU1yAmC9FCyE6YWB0Jw==", 630037977);
   public static final String LEGIT = S.d("YAelXFu07ALv0w==", -1503946773);
   public static final String INTAVE = S.d("0qabLKPW+MZwFpIM", -987906510);
   public static final String DELAY_SELECT = S.d("rackJU+RvaolCNsjRBULMHo9yDQEVVm3", -413265065);
   private static final String OLD_JUMP_RESET = S.d("x1k2FXYXWG9HKDR5EQqHpEfXOJ8=", 1779364190);
   public static final String REDUCE = S.d("m452BgyHX1bHVqZh9Uo=", 1751644453);
   private static final String[] MODES = new String[]{
      S.d("i0K5kWZ93LHIBg==", 2091219872),
      S.d("i+huABs4e/5rKTIj", -619350338),
      S.d("LzV8fo8B7uWOMDKyl7j5EWw9efqR+cWr", 1953497477),
      S.d("POjJmQSdDZmtEZV19nY=", 2045269892)
   };
   private static final String INTAVE_LATEST = S.d("TxX/OHKiCj1d2Xh7oGJNKdKhJYomSIFApS8=", 1575017822);
   private static final String INTAVE_13 = S.d("KLtXQqH8NZlBYojVxAo5AiHE", -1577043923);
   private static final String[] INTAVE_MODES = new String[]{
      S.d("jDk5iYl9FhqzrghwXAXkWBjpyWVHd4OIBBo=", -1322011022), S.d("Jorwy0rw8BSnx1l7OfwLPwiY", 2081135309)
   };
   private static final int M_LEGIT = 0;
   private static final int M_INTAVE = 1;
   private static final int M_DELAY = 2;
   private static final int M_REDUCE = 3;
   private static final int HOLD_CAP_TICKS = 100;
   private static Recovered_1b instance;
   private final Property enabled;
   private final Property mode;
   private final Property intaveMode;
   private final Recovered_2f jadeReduce;
   private final Recovered_32 reduceMode;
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

   public Recovered_1b(Configuration var1) {
      instance = this;
      if (var1.hasCategory(S.d("Xa2GauxX0INdU02lu2VU7/1eMscZxoIR9m3DWQ==", 860160))) {
         ConfigCategory var2 = var1.getCategory(S.d("0bq3dsiKaB+4dgOke4sJln/UXLdRUgJFh4cDyQ==", 1049597317));
         ConfigCategory var3 = var1.getCategory(S.d("MYDhVJfPwBgzsu3gFkRXQg==", 6249708));

         for (Entry var5 : var2.entrySet()) {
            if (!var3.containsKey((String)var5.getKey())) {
               var3.put((String)var5.getKey(), (Property)var5.getValue());
            }
         }

         var1.removeCategory(var2);
      }

      ConfigCategory var8 = var1.getCategory(S.d("4YT2h03DyROJFWZB+emGqg==", -1489764478));

      for (String var6 : new String[]{
         S.d("6PO3jRlSBk7fDiAp", 1309530012),
         S.d("QJxSTWAV3gpWMiB+H0jkKNzT", 753726240),
         S.d("3Q0yI7uf1UClgb+No8ZTy8NNDFkN4w==", -1821086342),
         S.d("ihK2frV093xYvChGKDFMHpO7XIA=", -1396375261),
         S.d("lYIJfiWzuPCK9hkyE/+gYH/p", 1123286335),
         S.d("SS1tE76tQvEW2zaPxS16GBrC5t0=", 1792764356),
         S.d("OhW3kaH/9OEo28qCs+yWxZXz9Rc=", -240547222),
         S.d("jDJ4e2R1YWSVv5fWZa/tR31SFnk=", 225010563),
         S.d("VKMrP4vI/CnC7hGBgY0PuNOntw9xKTeflKKUmQ==", -1265999685),
         S.d("69bwzmcixDoBYX7qClESFWkk6sEKF9M+", 823950291),
         S.d("58qf8NYLJBUt3+BUcmTJaI+Ie5z64rzN5Aa4fw==", -1035102870),
         S.d("iw02q88qQ3akp/Hf+qnjmKZliMj4j1c5PHp5lLHaG2DKdC7jCgc++oxAzc8=", -1472536032)
      }) {
         var8.remove(var6);
      }

      this.enabled = var1.get(
         S.d("ReRGH2OzXclLO5jR0O5wEw==", -375791643),
         S.d("gDYE18X1NsP6JzYTKvc=", -257919749),
         false,
         S.d("U/vIKZjN/bfVK4UFlNmuAne9lLy6a0ZlxudlWhP84yQLP1CcuCUisBFqvkyDdBcvEvm8r7xPhI4BvhG7vXo=", 805788262)
      );
      Property var10 = var8.get(S.d("KytcCUyL4jk=", 1914233463));
      if (var10 != null && S.d("ynFK+YWnBSufBevV", 326687386).equals(var10.getString())) {
         var10.set(S.d("Zd4MfLTm38pvsGvxAzo=", 1652975600));
      }

      this.mode = var1.get(
         S.d("008hum1HcP9NGGa/pW122Q==", -1330361043),
         S.d("v7GPv6h3gAI=", -1190098211),
         S.d("rzyd1lQ1CHlhWWqJ", 1766810370),
         S.d(
            "BlNW1/nvPnrd0zPxiPPnn7v0ZimZ8qQj9wZpWKeJj0LK2TdMHETm4pLRIznXESiPDCSCcRudKBzgqa9OKOWkkco4VnJbwxnXngsxty7r0NsPM57Yed3SCv+x8sXmiHDoR4ZQiFa0Gck5MAPg2azRth6IXQ3E3tMGBfZikXF4fL5GetrgTuPUfV+csra8NyFCys73McEedDNG5nOakPzWn1ZoNnmKqB/vvRf22J2NWP+zdsbI3G3wn5MPcDpO9Bj2PFS5edcchyGQT2iO52wtmgb15/+doyYBwfeRkeTHiuhx54C85/14fxZq2LZU+eJ/o6lRATKc1o/gEmtxT0POo54Rwz3+w3esJxTazUDTyKUu8UMMDVqT3INYqHA4rj5snGcsxuyZdyAlkf2p90i1SYqpm6sPxUJHPtO+qREoyX24ZShcjaXF3gdb9G4VoP/Ap72TDZk9z4aiZwp1noppcMkAIDo3KhGKVLulsFKgzFMIoFR1XKzklALDqYHtk+Cy+12WKUAOvloTFQ7idLzDwKXzZFwrZDw613dqCnslJgB/MTZ8fW6uQFH3xHZCHG+vNdJAkO2oQQNq9PTDLwuLn7vu3JL6nzkxe6nYstluwvmBWhn+W789sZL7FXaHfF/OOoY=",
            -567159973
         ),
         MODES
      );
      if (S.d("9+mADi2Ip4JOEYaKAGuVlG3HvJQ=", -943522476).equals(this.mode.getString())) {
         this.mode.set(S.d("i9Ii6i0JvAQfvkjjWKw5rlFuyAA10NeZ", -1221660018));
      }

      if (!Arrays.asList(MODES).contains(this.mode.getString())) {
         this.mode.set(S.d("L71mouzbPg/VAP03", 758623768));
      }

      var8.remove(S.d("0k4VMjn+oiVWdC1GNKME7A2h", -555671023));
      var8.remove(S.d("J8jKsrf3k2ICzLZqwLAAtl0UJX0NBQ==", 1717986394));
      var8.remove(S.d("cZkJ4t56QOE=", -507658490));
      this.intaveMode = var1.get(
         S.d("m5FDPw7+/fms5vfOPYTULg==", -1076459415),
         S.d("Io4aLzqXaFOlN4kBd389Uss8Gk2LNA==", -248546680),
         S.d("IspXhDzOXy0aaysjA3ld+wozf3Z0p9Afmak=", -2094173684),
         S.d(
            "OAqF+toJyEtYKANup5LlARhKUamu1ztvn7a+jxMJ0WNKcDrYTJnj4E7UUUkD945zfwSNP6T6pzF2xw9TsmDCFq/Sf7cwMLY27jDmT0+IXaHHaToyvuqgkahz4n9HrW7h2lLjx3qzSsPnUsniH4i14njcD3ZltvcJID2SD31eqczCWQ8u+T8E13Hc0RZSqkpyuLjG9ksGZE7HhVYfR3NRUiYLhdyhUgwsi9fAGGFRx1WR5TkL61S2MVGMq7thUug8",
            -1055145329
         ),
         INTAVE_MODES
      );
      this.requireRange = var1.get(
         S.d("ISePizdzph9ehpmViMPppA==", -1367354597),
         S.d("qILKHNmiZI6leCEa/tqWVC0hV8d9aYC8NljMFbHXp7f1HLv9x4NxrjL2EgntiQ==", 949981574),
         false,
         S.d("uGEQOX6sE75GErISSmrj7UNJ+gz1pVp6NO3woZ28PZleWOlqNYEtoAKAjJfHZp1VgfPOaFF8MkbU5LYxUW+wjPsTc+mtc9IjcbARIA==", 89946922)
      );
      this.range = var1.get(
         S.d("AVcGH+NJv8Ab+JHML/LeoQ==", -1234669541),
         S.d("KZNRg3mDFcrguBC40SgoDTiqhj6NTw==", -2034807503),
         5.3,
         S.d("hwGnKz8Fw3wS/Kfg30ib/NsJNSS3ABp991sZjjw4mMzoovtJSgaByzWEq2hhJ8lIAnzRtc+9fq17f+umbaD4iUGV/kgGN+k2", -1259047910),
         3.0,
         12.0
      );
      this.requireWeapon = var1.get(
         S.d("7Hz8cQvJe1wOwtTUdyJ1zg==", -702779829),
         S.d("atJuP+qZ8lfwcdq6PVzYT9LZwkkxbJm1lvYlbMFHgfQDbzvB3ca9yQR6", 810694739),
         false,
         S.d("VMahooNhR5NeXjJXsvHsT0vOlLQ8nSN/koVE11SzwIP9i1dKhE6hZaelxyinVPecGXGt99D4zyznV2+Maa4Vww6530mSfNXl3Hm6bwEnaw4TH2wvJtknULFB+7AC6w==", -534893300)
      );
      this.requireForward = var1.get(
         S.d("06EKKMcsEqEFrlGzSDAPZg==", -235373361),
         S.d("Z8afm51GjjrP3I/G799ijSTviRojeupBl4nvkqPf6UoOUnY9CRA=", -1670515971),
         false,
         S.d("+8rqcbNXvN6w1Rx5drYetsnqapof/cws2D7x+g/LnDINphSZqg9hiLQ8duJaaPJr/VVuUbBX", 214246383)
      );
      this.requireLeftClick = var1.get(
         S.d("kA3B3ghclL6pPADnRh7oSQ==", -270381516),
         S.d("/UBqz0MpMMiDTPPOwMtioleMan0EEVa2ypNvkuHn76PbromGeSC9mvvPoUzmQw==", -643700705),
         false,
         S.d("isq0ZAM2hA+UdH26mCnzuILGHnFlKGaSIXZslXcIA8JPdfg6bNKYjpSmkpdmouImLlPRJ5+0KPS8nN9oWuY=", -2029201616)
      );
      this.jadeReduce = new Recovered_2f(var1, S.d("l05tA3M623bvdsQLgb16FA==", 1933066055));
      this.jumpReset = var1.get(
         S.d("5E6CU0yQBhLo6UGtteQYjA==", -1899235496),
         S.d("uyor7UePS//9ATtAomZOpYP/m94=", -1417167834),
         true,
         S.d(
            "jzPTagcgRa9dkry4Vi/qwA7bJuMlzJ5oW+Xm6Opk3xzxaaL3EwUYwqlhopt6RbDnVa+lkGkLKC73GQyGh5mxOEcODap8Qnc7VfaoQaMmtqZmXStmAV5Yho6eNI5Wg449UcqgyCCxxcM2n4lNulrAdTbdmXE3lFuGyPucAfqyYOCVAX77JHsyrg==",
            1666346707
         )
      );
      this.reduceMode = new Recovered_32(var1, S.d("XxpUPhnrTalPPHUEb8cffQ==", 1479387946));

      for (String var7 : new String[]{
         S.d("+akiD3TVIO3qiqc7YE/xUmtLiV4=", -1588364141),
         S.d("jifwaTh1/kQfJWHoSHOi5JGASwr0KcHGMLFhNSsO71rpibeV2xYrhw==", 1284568983),
         S.d("VfbFNFsgEDtq1zKsJykKnzQ36goJ/mJpUHj8PGw7uCC1NWM3", -806630977),
         S.d("cuq1sVSK", 794978030),
         S.d("XSNAOjjg2OusBRSlhbhBAF78", -2013773328),
         S.d("DkpH+zcwcNbvQs6B1jRDjzqUaHITtI4a", 301153267)
      }) {
         var8.remove(var7);
      }

      Property var13 = var8.get(S.d("q+QxWUpdqxdmwzr8", 2015552468));
      if (var13 != null && !var13.isIntValue()) {
         var8.remove(S.d("V64RWajR3qjQEKqC", -2073548856));
      }

      this.chance = var1.get(
         S.d("LznwjrTWXHRGkZZ2yhPVaQ==", -1448680912),
         S.d("QAhY/gq05gUvsaI8", 708142839),
         100,
         S.d("nttXoNV+a7ChsmGVmgkdpTy9ttMKOzEJmD72gJa30FMPBwPNhd01qImZlEFeY+zx9h00gRt130KtFg==", 784872289),
         0,
         100
      );
      Knockback.init();
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_1b.this.onReceivePacket(var1);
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
      return Recovered_32.isAttacking() || instance != null && instance.jadeReduce.isAttacking();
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean() && nullCheck(var2) && var1 instanceof S12PacketEntityVelocity) {
         S12PacketEntityVelocity var3 = (S12PacketEntityVelocity)var1;
         if (var3.func_149412_c() == var2.field_71439_g.func_145782_y()) {
            if ((this.delayHold == null || !this.delayHold.isActive()) && InboundPackets.wouldHold(var1)) {
               this.heldHits.add(var3);
            } else {
               this.skipThisHit = this.chanceRandom.nextInt(100) >= this.chance.getInt(100);
               if (this.allowed && !this.skipThisHit && !Knockback.onFire(var2.field_71439_g)) {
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
      Recovered_1b var0 = instance;
      if (var0 != null && var0.enabled.getBoolean()) {
         Minecraft var1 = Minecraft.func_71410_x();
         if (nullCheck(var1) && Knockback.onFire(var1.field_71439_g)) {
            var0.jadeReduce.closeWindow();
            var0.reduceMode.closeWindow();
         } else {
            if (var0.allowedNow() && !var0.skipThisHit && !Recovered_35.isHoldingKnockback()) {
               var0.preUpdate();
            }
         }
      }
   }

   private void startTick() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (this.enabled.getBoolean() && nullCheck(var1) && this.effectiveMode() == 0) {
         if (Knockback.onFire(var1.field_71439_g)) {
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
         this.reduceMode.jumpResetNow(Minecraft.func_71410_x(), false);
      }
   }

   public static void onVelocityHandled(S12PacketEntityVelocity var0) {
      Recovered_1b var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 == null || !var1.heldHits.remove(var0)) {
         if (var1 != null
            && var1.enabled.getBoolean()
            && !var1.skipThisHit
            && nullCheck(var2)
            && var0.func_149412_c() == var2.field_71439_g.func_145782_y()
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
      Recovered_1b var1 = instance;
      return var1 != null
         && var1.enabled.getBoolean()
         && var1.allowed
         && !Recovered_35.isHoldingKnockback()
         && nullCheck(Minecraft.func_71410_x())
         && var1.sentThrough(var0);
   }

   public static boolean onAttack(Entity var0) {
      Recovered_1b var1 = instance;
      if (var1 == null || !var1.enabled.getBoolean() || !var1.allowedNow()) {
         return false;
      }

      if (Recovered_35.isHoldingKnockback()) {
         return false;
      }

      var1.attack(var0);
      return false;
   }

   private void attack(Entity var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (nullCheck(var2)) {
         if (this.effectiveMode() == 1) {
            if (var1 instanceof EntityLivingBase) {
               EntityPlayerSP var3 = var2.field_71439_g;
               if (S.d("co7fzqwGzvNSMLy+/OM0T//Z", 1110757725).equals(this.intaveMode.getString())) {
                  if (var3.field_70737_aN > 0 && !this.isInLiquidOrWeb()) {
                     if (var3.field_70122_E) {
                        var3.field_70159_w *= 0.52;
                        var3.field_70179_y *= 0.52;
                     } else {
                        var3.field_70159_w *= 0.8;
                        var3.field_70179_y *= 0.8;
                     }
                  }
               } else {
                  if (var3.field_70737_aN > 0 && var3.func_70051_ag()) {
                     var3.field_70159_w *= 0.6;
                     var3.field_70179_y *= 0.6;
                     var3.func_70031_b(false);
                  }
               }
            }
         }
      }
   }

   private void delayOnVelocity(S12PacketEntityVelocity var1) {
      InboundPackets.Hold var2 = this.delayHold;
      if (var2 == null || !var2.isActive()) {
         if (var1.func_149411_d() != 0 || var1.func_149409_f() != 0) {
            if (Minecraft.func_71410_x().field_71439_g.field_70122_E) {
               this.resetPending = true;
            } else {
               this.delayTicks = 0;
               this.delayHold = InboundPackets.hold(S.d("cCQsQboZIDgWV0tyIGKQuUdgnsGFiK5I", 1385463242), new InboundPackets.Rule() {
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
      Minecraft var2 = Minecraft.func_71410_x();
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
         if (var3 && !var2.field_71439_g.field_70128_L && this.allowed && !this.isInLiquidOrWeb()) {
            this.delayTicks++;
            if (this.delayTicks >= 1 && var2.field_71439_g.field_70122_E) {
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
         if (var3 && this.allowed && var2.field_71439_g.field_70122_E) {
            this.pressJump(var2);
         }
      }
   }

   private void pressJump(Minecraft var1) {
      if (!this.isInLiquidOrWeb()) {
         int var2 = var1.field_71474_y.field_74314_A.func_151463_i();
         KeyBinding.func_74510_a(var2, true);
         KeyBinding.func_74507_a(var2);
         this.delayJumped = true;
      }
   }

   private void updateAllowed() {
      Minecraft var1 = Minecraft.func_71410_x();
      if (!nullCheck(var1)) {
         this.allowed = false;
      } else {
         EntityPlayerSP var2 = var1.field_71439_g;
         if (!var2.field_71075_bZ.field_75101_c) {
            this.fallDistance = Math.max(this.fallDistance, var2.field_70143_R);
            if (var2.field_70122_E) {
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
      if (Recovered_2g.isFrozen()) {
         return S.d("K1VHj+hzaP4eQLsYQ9UY3qNb6uAyvfXlz2NkswglAw1dJz4VqH3wR/4F", -650260651);
      }

      if (Recovered_1r.isOn()) {
         return S.d("2N7CorwI6qAdiuF8ES8h3gTI3TSvdnyU+ZrKJwG7IOIqIg==", 1488730569);
      }

      if (Knockback.onFire(var2)) {
         return S.d("u1zWkOV47u0jJBUZ+BC5/XRpQqkYd5iKp5Z1HSMazKxgsOJ7", 920150936);
      }

      if (!var2.func_70644_a(Potion.field_76430_j) && !var2.func_70644_a(Potion.field_76436_u) && !var2.func_70644_a(Potion.field_82731_v)) {
         if (System.currentTimeMillis() < this.fallIgnoreUntil) {
            return S.d("qwUmhwrgCFSK2jQTVriaRMJ/56Qdn9/DsZN+eQAuihliczSoQwyDh4MhHD4haQ==", -658827097);
         }

         if (this.projectileNear(var1, var2)) {
            return null;
         }

         if (this.requireForward.getBoolean() && !var1.field_71474_y.field_74351_w.func_151470_d()) {
            return S.d("638suDI2vnK/JZdKp1A1JpzurQ13frD7ED4q3NxKdtGbkkSS", 619641442);
         }

         if (this.requireLeftClick.getBoolean() && this.effectiveMode() == 3 && !Mouse.isButtonDown(0)) {
            return S.d("r6rZUtOMCEJY42hVB8U9EW4PT/mcdMbw0l2EJdeB21EAkOjzsePJfiH+WgU=", -1035767362);
         }

         if (this.requireWeapon.getBoolean()) {
            ItemStack var3 = var2.func_70694_bm();
            if (!Weapons.isWeapon(var3)) {
               return S.d("XDOoy06HY/7KZ97hKrjC/FXUS47FIioZq7HR5PxLYJdiS+WaShmHFA==", -617211555);
            }
         }

         return this.requireRange.getBoolean() && !enemyWithin(var1, this.range.getDouble(5.3))
            ? S.d("1bDa67CkpdPyABUi70nMevpVBG3A/aAbQ33+svw0G+Idkg==", 2142360224)
            : null;
      } else {
         return S.d("RwXxMmndGzjymxFVAs85RkeLXAN22FXDE3yDSr+6uNN58Og3ebYLxVucSEglfJm1M+wvjEMeVpk=", 1406236210);
      }
   }

   private boolean projectileNear(Minecraft var1, EntityPlayerSP var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.projectileScannedAt < 40L && var1.field_71441_e == this.projectileScannedWorld) {
         return var3 - this.projectileAt <= 500L;
      }

      this.projectileScannedAt = var3;
      this.projectileScannedWorld = var1.field_71441_e;

      for (Entity var6 : var1.field_71441_e.field_72996_f) {
         if (var6 instanceof EntityArrow
               && var6.field_70159_w * var6.field_70159_w + var6.field_70181_x * var6.field_70181_x + var6.field_70179_y * var6.field_70179_y > 0.01
               && var2.func_70032_d(var6) <= 4.0F
            || var6 instanceof EntityFireball && !OwnFireballs.isOurs(var6) && var2.func_70032_d(var6) <= 6.0F) {
            this.projectileAt = var3;
            break;
         }
      }

      return var3 - this.projectileAt <= 500L;
   }

   private static boolean enemyWithin(Minecraft var0, double var1) {
      for (EntityPlayer var4 : var0.field_71441_e.field_73010_i) {
         if (var4 != var0.field_71439_g
            && !var4.field_70128_L
            && var4.func_110143_aJ() > 0.0F
            && !Teams.isTeammate(var0, var4)
            && !Bots.isBot(var0, var4)
            && var0.field_71439_g.func_70032_d(var4) <= var1) {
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
      EntityPlayerSP var1 = Minecraft.func_71410_x().field_71439_g;
      return var1.func_70090_H() || var1.func_180799_ab() || GameAccess.isInWeb(var1);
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
      Minecraft var1 = Minecraft.func_71410_x();
      if (!nullCheck(var1)) {
         return false;
      }

      ItemStack var2 = var1.field_71439_g.func_70694_bm();
      return var2 != null && EnchantmentHelper.func_77506_a(Enchantment.field_180313_o.field_77352_x, var2) > 0;
   }

   private static void restoreJumpKey() {
      int var0 = Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151463_i();
      boolean var1 = var0 < 0 ? Mouse.isButtonDown(var0 + 100) : var0 > 0 && Keyboard.isKeyDown(var0);
      KeyBinding.func_74510_a(var0, var1);
   }

   private static boolean nullCheck(Minecraft var0) {
      return var0.field_71439_g != null && var0.field_71441_e != null;
   }
}
