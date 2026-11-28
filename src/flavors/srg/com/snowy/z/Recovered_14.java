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

public final class Recovered_14 {
   public static final String CAT = S.d("yq5d+U3YXtupGsWh8Y6ibgArxndKo8WHAIM=", 895932400);
   private static final String OLD_CAT = S.d("HCXWG0zPM03DxcUMeN3GfRzOZFjL7Q==", -357892313);
   private static final String NAME = S.d("fwUD9dJYhtTor1t4e9ATIwZDdqVmyV6RgxjhlA==", -1527626328);
   public static final String OFF = S.d("TTLxQ20H", -1748705979);
   public static final String HOLD_PACKET = S.d("BQeEGvYj4FU=", -107453157);
   public static final String INCREASE_FASTMINE = S.d("S3nuyWe0ZvM2tsYrhn+gjA==", -896110968);
   private static final String[] MODES = new String[]{S.d("XkrHvLDy", 923374427), S.d("JVBnSh6BTSo=", 1303270733), S.d("we/LF3fLh+UaUUiXxv7aIQ==", 1954095647)};
   private static boolean wasOnItsOwn;
   private static final int FATIGUE = Potion.field_76419_f.field_76415_H;
   private static final long GRACE_MS = 5000L;
   private static Recovered_14 instance;
   private final Property mode;
   private final Property speed;
   private final Property debug;
   private BlockPos digPos;
   private int digStartTick;
   private float digSkippedTo;
   private volatile InboundPackets.Hold hold;
   private volatile long expectedEndAt;

   public Recovered_14(Configuration var1) {
      instance = this;
      boolean var2 = true;
      if (var1.hasCategory(S.d("Suf4eSUz5X+daplW4an67bF14GOVIw==", -737588600))) {
         ConfigCategory var3 = var1.getCategory(S.d("y+07kuO0gO6Xl/7tqcw6Yrfnukr0bQ==", -879491513));
         if (var3.containsKey(S.d("tlH0/Dp9I3InJYmzRvA=", 1249413730))) {
            var2 = var3.get(S.d("tcSyLslC9AP5H81SS0c=", -12714256)).getBoolean(true);
         }

         var1.removeCategory(var3);
      }

      ConfigCategory var9 = var1.getCategory(S.d("l6A7s8ppuvua50pM+5xyEHdOTiBLLF1Bz/c=", -978552277));
      Property var4 = var9.remove(S.d("4YEvR1Wai5nh19uunJs=", -1473598667));
      Property var5 = var9.remove(S.d("AjmuvszDV7c=", 1994709993));
      String var6 = var5 == null ? S.d("pc0uFmDiV4CZUxyvLM8x4A==", -688137442) : var5.getString();
      if (S.d("uKox/DuhUvg3KTkYRmfj65BEuS+44w==", -1986233789).equals(var6)) {
         var6 = S.d("kCDjKR5z0vg=", -1517724060);
      } else if (S.d("urlG1p2CBdyzDV67LYYrNkxQzeq3KwZWWSNX84RQGrn5mA==", 1999920293).equals(var6)) {
         var6 = S.d("7pouhSYmBIG3KMHc5hXHlg==", 954815249);
      }

      boolean var7 = var4 == null ? var2 : var4.getBoolean(true);
      wasOnItsOwn = var4 != null && var7;
      this.mode = var1.get(
         S.d("dQDgtCltJPrLNOwvmh3T1ZgZpkQYEHy/p3E=", 1938929601),
         S.d("/dOJ8PK9qDMN5+4fI8GcU3q/rq4A1nwbppJlDA==", 1209441282),
         var4 == null && !var2 ? S.d("Lr+qMPGB", -972646252) : (var7 ? var6 : S.d("eBhoZ8zg", 786736734)),
         S.d(
            "6JuzwD6boHEr6jlbmeuJn/7VW9A23A3L/zsVsNoc0+puXG3rgxUgo5suEeR3z5DgznFuN89GZ9fK9ouWumshILVwaEzHC9TF0wLm4TN3YOH1Pn1rCN7CB9sYrAdGsUhU950MxO1qclpLFUuvvGjdzqD0RidzCxz3tjMHIqRENJcAHnk4YjCTmvOmSXaxZNsvSe0pCu73ynA7nVx0Uen/uzNt/uel81G1kxDGbFRmaWpLpadhSAj+wf1cvfNiHASQYtXf0qXHgXuDFTIryJLj0UV/xs/gtHnm33fMRoZLx5XAGYxaaqG6u4g2DenuX/RJJ65uE5aM/nMX6vdeRqm/8g==",
            -1668671412
         ),
         MODES
      );
      var1.getCategory(S.d("3NObD6bliDLepHqO+rOTGOzFEYDXgXKh37w=", -828518350)).remove(S.d("UMOQ/k/3WCzWB2iwDgMf2w==", 1346949576));
      var1.getCategory(S.d("L1sV6y8ooc7Mbx2e7b1vqM9axug4J+xc1yE=", 734658528))
         .remove(S.d("JiTE57FCZZi2KhdFM6KvYUQ1qCJCIvhwQPeA7qYpRE1QK83LOAH/hw==", 609740169));
      Property var8 = var1.getCategory(S.d("6ONKssPAFAczqJ2qXduRxzs06GkAK7Nod1s=", 1580767996)).remove(S.d("1JujIZH8Bf8kzQ==", -142268599));
      this.speed = var1.get(
         S.d("dJKVMi9lY1xfQ9bSTJD/8NEz3PKoXEngEDk=", 910679243),
         S.d("nw9fPpkRU9OwIgO7y6G2p03E", -1591891813),
         75,
         S.d("30Y4a3/1PADO9Ijtl5gIkOjY0nfus6btJethKKDunW3yHFpXA506irPTlE3liyRIswK8yFstj3khlESrIrBELidp0sNufCDwjF13PXRzSf8ns58d", -1762402427),
         30,
         150
      );
      if (var8 != null) {
         this.speed.set((int)Math.round(var8.getDouble(2.5) * 30.0));
      }

      var1.getCategory(S.d("8vWpBDlJTPNYWY4uOiFRCFp1Cwgg9isy8k0=", 1136838201))
         .remove(S.d("VJB3xWoW6lZ/euUuVyhWv6nHddiC6Ko0cvBu5JY0WJEJb/NJkgchPYw6", -1767223039));
      var1.getCategory(S.d("7DbKn3Yk7Hw2aFRKefB4lh9KRtxj1Vq0who=", -1817331219)).remove(S.d("xR8uI1rLlk/afA==", 2086277759));
      this.debug = Property.alwaysOff(S.d("0ppC9Ka624Z1lQ==", -1814722247));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            Recovered_14.this.onPacket(var1);
         }
      });
   }

   public static boolean wasOnItsOwn() {
      return wasOnItsOwn;
   }

   private boolean on() {
      return Recovered_37.isOn() && !S.d("umLjMC+2", -1708802909).equals(this.mode.getString());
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
      Recovered_14 var1 = instance;
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      if (var1 != null && var2 != null && var1.debug.getBoolean()) {
         var1.digPos = var0;
         var1.digStartTick = var2.field_70173_aa;
         var1.digSkippedTo = 0.0F;
      }
   }

   public static void onSkipped(float var0) {
      Recovered_14 var1 = instance;
      if (var1 != null) {
         var1.digSkippedTo = var0;
      }
   }

   public static void onDigEnd(BlockPos var0) {
      Recovered_14 var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      EntityPlayerSP var3 = var2.field_71439_g;
      if (var1 != null && var3 != null && var2.field_71441_e != null && var1.debug.getBoolean() && var1.digPos != null && var1.digPos.equals(var0)) {
         var1.digPos = null;
         int var4 = var3.field_70173_aa - var1.digStartTick + 1;
         Block var5 = var2.field_71441_e.func_180495_p(var0).func_177230_c();
         float var6 = var5.func_180647_a(var3, var2.field_71441_e, var0);
         PotionEffect var7 = var3.func_70660_b(Potion.field_76419_f);
         StringBuilder var8 = new StringBuilder();
         var8.append(S.d("x4A5ag==", 1777109294))
            .append(var4)
            .append(S.d("+gnrhstkTXI=", -1582335006))
            .append(var5.func_149732_F())
            .append(S.d("38qptINh", -1073894901));
         if (var7 == null) {
            var8.append(S.d("rcp8FcDVPNMx+ls1gO7vMItF9lyhd0JGhPW30FnSOhIO/WJPx8sFUbrsMLoOqhR/Zmi8n+J/Ru6bozqXyOrc0A==", 1168033515))
               .append(ticksFor(var6, 1.0F))
               .append('t');
         } else {
            float var9 = fatigueFactor(var7.func_76458_c());
            var8.append(S.d("f4rizdmdUoev56iGgFaJdw==", 1556144541))
               .append(var7.func_76458_c() + 1)
               .append(S.d("cRLfGyzRUvnx28A3apzx6HBDkGK741xaZtOAj5oK", 1833197531))
               .append(ticksFor(var6 / var9, 1.0F))
               .append(S.d("aRaExDmvtTtJfVUK5IACCrTbhuGobgMytyvP2ySY", -308385416))
               .append(ticksFor(var6, 1.0F))
               .append(S.d("u+jClGmVILMv1xCWdmhXl+Di/5D7+nMoEXxDMuplL11Khh/aWbnpq84NI9wKv3LdGhCQ1XBdwTk=", 326545977))
               .append(ticksFor(var6, Recovered_37.times(var3)))
               .append('t');
         }

         var8.append(
            var1.digSkippedTo > 0.0F
               ? String.format(S.d("r4HY2wLK3gIdbdyZuend7fffxU+AZSHu49We72cMozNPc9iL02Cq8w==", -1374835066), var1.digSkippedTo)
               : S.d("Pe/16uXdHnnI/tl/lUiGc9C0eq9cM3aA", -2079571195)
         );
         if (!var3.field_70122_E) {
            var8.append(S.d("sbcbI9ZiRMkNOma5TdrpU6K/QMp+Mff0JsxqGYqM", 1037881716));
         }

         Conditions.message(S.d("LqV/sszd80j/q2zp7+p2s0p0UMaaKbvLTVNviA==", 549477739), var8.toString());
      }
   }

   private static int ticksFor(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 1;
      } else {
         return var0 <= 0.0F ? -1 : Math.max(1, MathHelper.func_76123_f(1.0F / Math.max(1.0F, var1) / var0));
      }
   }

   private boolean holdMode() {
      return S.d("d50rnw3GnDc=", -1729821685).equals(this.mode.getString());
   }

   public static boolean decidesSpeed(EntityPlayer var0) {
      Recovered_14 var1 = instance;
      return var1 != null && var1.on() && !var1.holdMode() && !var0.field_71075_bZ.field_75098_d && var0.func_70644_a(Potion.field_76419_f);
   }

   public static float fatigueSpeed(EntityPlayer var0) {
      Recovered_14 var1 = instance;
      PotionEffect var2 = var0.func_70660_b(Potion.field_76419_f);
      if (var1 != null && var1.on() && !var1.holdMode() && !var0.field_71075_bZ.field_75098_d && var2 != null) {
         ItemStack var3 = var0.func_70694_bm();
         boolean var4 = var3 != null && (var3.func_77973_b() == Items.field_151039_o || var3.func_77973_b() == Items.field_151053_p);
         float var5 = var1.speed.getInt(75) / 100.0F * (var4 ? 0.71999997F : 1.0F);
         return Math.max(1.0F, var5 / fatigueFactor(var2.func_76458_c()));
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
            if (var3.func_149427_e() != FATIGUE || !isMe(var3.func_149426_d())) {
               return;
            }

            int var4 = var3.func_180755_e() / 20;
            if (!this.holdMode()) {
               if (var2 == null) {
                  say(
                     String.format(
                        S.d("Hl4sNHAfwfLduSuXot518RLG8QeXFkS0Xrlj7mzZ3fIe/1Qq74GdeQ1w/iR7+XEJvYUFXOoXqER0yifofL9giywwpqTifPIIpPi3x7UXSZ9HkJ5u", -169296426),
                        var3.func_149428_f() + 1,
                        this.speed.getInt(75),
                        var4
                     )
                  );
               }

               return;
            }

            long var5 = System.currentTimeMillis() + var3.func_180755_e() * 50L;
            this.expectedEndAt = Math.max(this.expectedEndAt, var5);
            if (var2 == null) {
               this.hold = InboundPackets.hold(
                  S.d("fmGo1WYWtdPYkTKQK52raLTHvnKt47Bq0nsHbA==", 1785066879),
                  new InboundPackets.Rule() {
                     @Override
                     public boolean matches(Packet<?> var1) {
                        return var1 instanceof S1DPacketEntityEffect
                           && ((S1DPacketEntityEffect)var1).func_149427_e() == Recovered_14.FATIGUE
                           && Recovered_14.isMe(((S1DPacketEntityEffect)var1).func_149426_d());
                     }
                  }
               );
               say(S.d("lz5xtZ4Sa5K/R3zwWOLlq5H9yCx2moRFRpXkTTWTpDIlVUhpnXUM4Gtcw1hc3uQTjg8=", 531859057) + var4 + S.d("KpHJTw==", -757305305));
            }
         } else if (var1 instanceof S1EPacketRemoveEntityEffect) {
            S1EPacketRemoveEntityEffect var7 = (S1EPacketRemoveEntityEffect)var1;
            if (var2 == null || var7.func_149075_d() != FATIGUE || !isMe(var7.func_149076_c())) {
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
      Minecraft var1 = Minecraft.func_71410_x();
      return var1.field_71439_g != null && var1.field_71439_g.func_145782_y() == var0;
   }

   private static void say(final String var0) {
      Minecraft.func_71410_x().func_152344_a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("sNX71FnydJdDfb+fpN9wo3/dizKVvc5ptQ9dyw==", -1303063807), var0);
         }
      });
   }
}
