package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public final class n {
   public static final String CAT = S.d("lhDR8XrLFdQO8ejcozvpAQFLl12HoINFXqM=", 1687284603);
   private static final String OLD_CAT = S.d("OSnsxzr7syhIYn3PZawN5uAB9VDXkw==", -119260180);
   private static final String NAME = S.d("babPHb1cgsad/5OJBItDKtdhKjvJ5dLEktImdA==", -513647608);
   public static final String OFF = S.d("bTOn7rWP", 2104877259);
   public static final String HOLD_PACKET = S.d("PsX3QaOLZWI=", 1915898418);
   public static final String INCREASE_FASTMINE = S.d("WLvFaq5hwvMFkdvtFVsQRg==", -1209568848);
   private static final String[] MODES = new String[]{
      S.d("V5bZ3ZyM", -269073741), S.d("amamXKHvlAY=", 281284934), S.d("rvTkGKIVivwZtiWWOCnhqQ==", -1059117462)
   };
   private static boolean wasOnItsOwn;
   private static final int FATIGUE = Potion.digSlowdown.id;
   private static final long GRACE_MS = 5000L;
   private static n instance;
   private final Property mode;
   private final Property speed;
   private final Property debug;
   private BlockPos digPos;
   private int digStartTick;
   private float digSkippedTo;
   private volatile InboundPackets.Hold hold;
   private volatile long expectedEndAt;

   public n(Configuration var1) {
      instance = this;
      boolean var2 = true;
      if (var1.hasCategory(S.d("An1SQFaWFQyvWuKYzcp7skNkdPLq5Q==", -418923097))) {
         ConfigCategory var3 = var1.getCategory(S.d("TSyzG20lmIFfDnuaWiotxHuVk+sA4g==", -848345892));
         if (var3.containsKey(S.d("1kOeM91hCWWwRPJ51D8=", -718808134))) {
            var2 = var3.get(S.d("gnZNXH3MGArBs4CtpfQ=", 286008390)).getBoolean(true);
         }

         var1.removeCategory(var3);
      }

      ConfigCategory var9 = var1.getCategory(S.d("UzKIGsZx6Tee+U5eH+JRDNBe9ys3O7toc30=", 2060879206));
      Property var4 = var9.remove(S.d("TIqOS5X4yDntVlvBmnQ=", -72162019));
      Property var5 = var9.remove(S.d("1m5xQW07eqk=", 1178102220));
      String var6 = var5 == null ? S.d("kpTCC32pdsc5e7ivPRYOyw==", 308089914) : var5.getString();
      if (S.d("U/y/xTXmNuH5Ae/g97Z05pWk7O+Z2A==", 1141409027).equals(var6)) {
         var6 = S.d("cztjINazjS0=", -327732098);
      } else if (S.d("rk2FN1FsAl1Oacbhk1hn5ZGN1uQ98aRRWwM77Nc5hpnj4Q==", -1295868717).equals(var6)) {
         var6 = S.d("5tt++HuD5O/cM8q6EeNJaQ==", 1594643128);
      }

      boolean var7 = var4 == null ? var2 : var4.getBoolean(true);
      wasOnItsOwn = var4 != null && var7;
      this.mode = var1.get(
         S.d("KLWa505mRo+UHzqwIB19sPi2IrFqhQ84REI=", -380922810),
         S.d("o07FsvQ8no/HKeF6P6JHzH8aiQxFNdEX1oYFDA==", -2120676864),
         var4 == null && !var2 ? S.d("+us7DqH/", -1946462152) : (var7 ? var6 : S.d("b6Q7An28", -1395682443)),
         S.d(
            "z8ucC/ScN9yTved0xwFcCre638GRiJb+mKeCxja/C7s0zfRqGJ+gGelEoe5m2IPenG9glle1rk+vMKEj3cIT5CLq1ULVNVLQ9xsIlsd4N4TaamyPPk5hkJSeM3tpJqlnKZqGmrbdUmzaYWvxG7XHcj49KOwi2k6S7tnx0D21W7kliP0i8rBjFawVouIuSFnBv8xrToG0u0rg9S0h3n24PxOdPXH8hvrWNAiSYBVuPqbejtXkwKxwsioAbP7O8Go6mzdOCY+aibtipXgexwhu4qFk3NoTJ1HPVTCPx3dmtyPv+yJpb7bEz3mBlC6NIYgDFIej95fguQgImoHw88EltQ==",
            -871852206
         ),
         MODES
      );
      var1.getCategory(S.d("9NKznJmqjWLV9WI8V8guj3HF1PXQhpBtIx8=", 1418446774)).remove(S.d("6b9NXfN5WlKvsJBPY7KdJg==", -698154474));
      var1.getCategory(S.d("5hQmuhJTJU41bdezV0AQD5jer90Q5mRiApM=", -1883089520))
         .remove(S.d("APHnLFDIxJjEAScHLjgoicXFMowFkSxhfifKFVprdthy5KMGfz5m2w==", 43254757));
      Property var8 = var1.getCategory(S.d("JZq26nOo3wzQOglgbXaehejsGjDzlmeBGrw=", -1486016324)).remove(S.d("KFYGbHa3d9Y/Dg==", 1986057249));
      this.speed = var1.get(
         S.d("4zc5Bz7XK3V+/i/LAxdoAD/G3hV+hLBmko8=", -312202082),
         S.d("saq+xzpnKVj+WKjFn/JLiTXD", 2055927518),
         75,
         S.d("RMYQ+F1yv2GQP68cEnLW8PUeW8guiU0gPWjIjbYyNcMPzTJQJ8zd5dnCX/6DGHgP0fFTWiCf9fd7enBFuGGw0G+8vk5+I5IdQcNOVsjYnlMHfLTs", -173266329),
         30,
         150
      );
      if (var8 != null) {
         this.speed.set((int)Math.round(var8.getDouble(2.5) * 30.0));
      }

      var1.getCategory(S.d("U3mmX3+jOxdq08Cqyz0j5yNTYvyNbJumZ2E=", -859318589))
         .remove(S.d("oga0Svf/IzdJC+oo9z93wT4FplR9EjPbDW0arWd4S2be5sB3/QMkY6z8", -670431485));
      var1.getCategory(S.d("zUDZs1SUO2I1rXuBeZVcNm1+8aPbllI6QpE=", -626156033)).remove(S.d("J7x9CL3Z4Yu3sQ==", -776086339));
      this.debug = Property.alwaysOff(S.d("KO8qq0PB91+9jw==", 1527638663));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            n.this.onPacket(var1);
         }
      });
   }

   public static boolean wasOnItsOwn() {
      return wasOnItsOwn;
   }

   private boolean on() {
      return Recovered_17.isOn() && !S.d("tDFZ4Irl", 1290601859).equals(this.mode.getString());
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static void onDigStart(BlockPos var0) {
      n var1 = instance;
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var1 != null && var2 != null && var1.debug.getBoolean()) {
         var1.digPos = var0;
         var1.digStartTick = var2.ticksExisted;
         var1.digSkippedTo = 0.0F;
      }
   }

   public static void onSkipped(float var0) {
      n var1 = instance;
      if (var1 != null) {
         var1.digSkippedTo = var0;
      }
   }

   public static void onDigEnd(BlockPos var0) {
      n var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      EntityPlayerSP var3 = var2.thePlayer;
      if (var1 != null && var3 != null && var2.theWorld != null && var1.debug.getBoolean() && var1.digPos != null && var1.digPos.equals(var0)) {
         var1.digPos = null;
         int var4 = var3.ticksExisted - var1.digStartTick + 1;
         Block var5 = var2.theWorld.getBlockState(var0).getBlock();
         float var6 = var5.getPlayerRelativeBlockHardness(var3, var2.theWorld, var0);
         PotionEffect var7 = var3.getActivePotionEffect(Potion.digSlowdown);
         StringBuilder var8 = new StringBuilder();
         var8.append(S.d("8klQJg==", -649070092))
            .append(var4)
            .append(S.d("08Q6vz0XrL0=", 1428153895))
            .append(var5.getLocalizedName())
            .append(S.d("9w0YaOJn", 815760314));
         if (var7 == null) {
            var8.append(S.d("54dre7EQ5wVFvB6xVrRNebQdNog0TuBZAEcEzeJZdFkGVEmww/bCSoluJcGmfZPIvqVcXRUMUrawaS5N1KY7rw==", 781629464))
               .append(ticksFor(var6, 1.0F))
               .append('t');
         } else {
            float var9 = fatigueFactor(var7.getAmplifier());
            var8.append(S.d("E4tGRQwmr5G4Kh5z7hC5rA==", 109460628))
               .append(var7.getAmplifier() + 1)
               .append(S.d("W6/0pmQpLcrksO1FiDmMVZtp23MyzKKVotX/NsSW", -258107804))
               .append(ticksFor(var6 / var9, 1.0F))
               .append(S.d("tjw5Fo6hSYO2G3PTT5wllZAZvj3COB04zKeMnz+l", -1136591793))
               .append(ticksFor(var6, 1.0F))
               .append(S.d("wiCpUyUtEM8oQK6XHl2JZWIPDroEbh6oCoVxvYtnHkCrPzAsAzIB359gpSV1aowP+6kiafFaRYY=", 286512133))
               .append(ticksFor(var6, Recovered_17.times(var3)))
               .append('t');
         }

         var8.append(
            var1.digSkippedTo > 0.0F
               ? String.format(S.d("uIcvwo91M4QVYHQ20QgK7T5PiZKa5tHigOYzQc09bAV30dkWMVIRGA==", 2143438694), var1.digSkippedTo)
               : S.d("rCaTgIJHyN/ld8JP+/wcfr3b5MiSg4YY", 2142856385)
         );
         if (!var3.onGround) {
            var8.append(S.d("eZfciwl0R+cZZS7c0nkQtvKHej8L1eQmKI4hH2F/", -535257085));
         }

         Conditions.message(S.d("5mihUlMHPiVz9Ic4diHJ0fKO8tUy0EC454SrkQ==", 844347178), var8.toString());
      }
   }

   private static int ticksFor(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 1;
      } else {
         return var0 <= 0.0F ? -1 : Math.max(1, MathHelper.ceiling_float_int(1.0F / Math.max(1.0F, var1) / var0));
      }
   }

   private boolean holdMode() {
      return S.d("UzzYdzCk5bw=", 1777077861).equals(this.mode.getString());
   }

   public static boolean decidesSpeed(EntityPlayer var0) {
      n var1 = instance;
      return var1 != null && var1.on() && !var1.holdMode() && !var0.capabilities.isCreativeMode && var0.isPotionActive(Potion.digSlowdown);
   }

   public static float fatigueSpeed(EntityPlayer var0) {
      n var1 = instance;
      PotionEffect var2 = var0.getActivePotionEffect(Potion.digSlowdown);
      if (var1 != null && var1.on() && !var1.holdMode() && !var0.capabilities.isCreativeMode && var2 != null) {
         ItemStack var3 = var0.getHeldItem();
         boolean var4 = var3 != null && (var3.getItem() == Items.wooden_pickaxe || var3.getItem() == Items.wooden_axe);
         float var5 = var1.speed.getInt(75) / 100.0F * (var4 ? 0.71999997F : 1.0F);
         return Math.max(1.0F, var5 / fatigueFactor(var2.getAmplifier()));
      } else {
         return 1.0F;
      }
   }

   private static float fatigueFactor(int var0) {
      switch (var0) {
         case 0:
            return 0.3F;
         case 1:
            return 0.09F;
         case 2:
            return 0.0027F;
         default:
            return 8.1E-4F;
      }
   }

   private void onPacket(Packet<?> var1) {
      if (this.on()) {
         InboundPackets.Hold var2 = this.hold;
         if (var2 != null && !var2.isActive()) {
            this.hold = null;
            var2 = null;
         }

         if (var1 instanceof S1DPacketEntityEffect) {
            S1DPacketEntityEffect var3 = (S1DPacketEntityEffect)var1;
            if (var3.getEffectId() != FATIGUE || !isMe(var3.getEntityId())) {
               return;
            }

            int var4 = var3.getDuration() / 20;
            if (!this.holdMode()) {
               if (var2 == null) {
                  say(
                     String.format(
                        S.d("k7thS29pUgUBwatXarh2p3Fn4BkhihJ2ZKKtRVjpj1psuIzfabam6AVui5i/YF0TCItWqjJfKXneWqxYf/VfLcLpsEZaTJ1St28b/5159/p49pNq", 846927238),
                        var3.getAmplifier() + 1,
                        this.speed.getInt(75),
                        var4
                     )
                  );
               }

               return;
            }

            long var5 = System.currentTimeMillis() + var3.getDuration() * 50L;
            this.expectedEndAt = Math.max(this.expectedEndAt, var5);
            if (var2 == null) {
               this.hold = InboundPackets.hold(
                  S.d("v2ifXDJKebRzXFU2svdqGyztr+KmSt+O9VSaQw==", -754264383),
                  new InboundPackets.Rule() {
                     @Override
                     public boolean matches(Packet<?> var1) {
                        return var1 instanceof S1DPacketEntityEffect
                           && ((S1DPacketEntityEffect)var1).getEffectId() == n.FATIGUE
                           && n.isMe(((S1DPacketEntityEffect)var1).getEntityId());
                     }
                  }
               );
               say(S.d("9aZgc1Aa57SjH8CA76R2ROd46FRi5oSF5/sac17ZVskBcF6OD/cZ1SUEWAsICNu3Ksg=", 145509530) + var4 + S.d("M5VCmA==", 794223367));
            }
         } else if (var1 instanceof S1EPacketRemoveEntityEffect) {
            S1EPacketRemoveEntityEffect var7 = (S1EPacketRemoveEntityEffect)var1;
            if (var2 == null || var7.getEffectId() != FATIGUE || !isMe(var7.getEntityId())) {
               return;
            }

            this.release();
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.hold != null) {
         if (!this.hold.isActive()) {
            this.hold = null;
         } else if (this.on() && this.holdMode()) {
            if (System.currentTimeMillis() > this.expectedEndAt + 5000L) {
               this.release();
            }
         } else {
            this.release();
         }
      }
   }

   private synchronized void release() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      this.expectedEndAt = 0L;
      if (var1 != null) {
         var1.release();
      }
   }

   private static boolean isMe(int var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      return var1.thePlayer != null && var1.thePlayer.getEntityId() == var0;
   }

   private static void say(final String var0) {
      Minecraft.getMinecraft().addScheduledTask(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("XizxmSjrnF9gbWHERTvuBEohcWpdUQjb0rmeqQ==", -1195527314), var0);
         }
      });
   }
}
