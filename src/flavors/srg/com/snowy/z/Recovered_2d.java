package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;

public final class Recovered_2d {
   static final String FAST_MINE = S.d("lC3oHRA7ECRjIcvIMlbyihuD", -1168174091);
   static final String NO_BREAK_DELAY = S.d("zviuYwIBI/4g9lbx76QtPb2/ysxalFKlUm7jLQ==", 1998743243);
   private static final double FAST_SHARE = 0.85;
   private static final int MIN_TICKS = 5;
   private static final long NO_DELAY_MS = 180L;
   private static final int QUICK_STARTS = 2;
   private final Queue<Recovered_2d.Seen> seen = new ConcurrentLinkedQueue<>();
   private final Map<Integer, Recovered_2d.Dig> digs = new HashMap<>();

   public void onPacket(Packet<?> var1) {
      if (var1 instanceof S25PacketBlockBreakAnim || var1 instanceof S28PacketEffect && ((S28PacketEffect)var1).func_149242_d() == 2001) {
         this.seen.add(new Recovered_2d.Seen(var1, System.currentTimeMillis()));
      }
   }

   void clear() {
      this.seen.clear();
      this.digs.clear();
   }

   public void process(Minecraft var1, boolean var2, boolean var3, Recovered_2d.Flagger var4) {
      Recovered_2d.Seen var5;
      while ((var5 = this.seen.poll()) != null) {
         if (var1.field_71441_e != null && var1.field_71439_g != null) {
            if (var5.packet instanceof S25PacketBlockBreakAnim) {
               this.crack(var1, (S25PacketBlockBreakAnim)var5.packet, var5.at, var3, var4);
            } else {
               this.broken(var1, (S28PacketEffect)var5.packet, var5.at, var2, var4);
            }
         }
      }

      long var6 = System.currentTimeMillis();
      Iterator var8 = this.digs.values().iterator();

      while (var8.hasNext()) {
         if (var6 - ((Recovered_2d.Dig)var8.next()).lastAt > 10000L) {
            var8.remove();
         }
      }
   }

   private void crack(Minecraft var1, S25PacketBlockBreakAnim var2, long var3, boolean var5, Recovered_2d.Flagger var6) {
      int var7 = var2.func_148845_c();
      if (var7 != var1.field_71439_g.func_145782_y() && var2.func_148846_g() >= 0 && var2.func_148846_g() <= 9) {
         Recovered_2d.Dig var8 = this.digs.get(var7);
         if (var8 == null) {
            var8 = new Recovered_2d.Dig();
            this.digs.put(var7, var8);
         }

         var8.lastAt = var3;
         if (!var2.func_179821_b().equals(var8.pos)) {
            if (var8.brokenAt >= 0L) {
               if (var3 - var8.brokenAt < 180L) {
                  var8.quickStarts++;
                  EntityPlayer var9 = player(var1, var7);
                  if (var5 && var9 != null && var8.quickStarts >= 2) {
                     var6.flag(var9, S.d("p1BLtiaZeTODx2gK6cO9ejDBmbrqobe/SUSJhw==", 1273367031), 1);
                     var8.quickStarts = 0;
                  }
               } else {
                  var8.quickStarts = 0;
               }

               var8.brokenAt = -1L;
            }

            var8.pos = var2.func_179821_b();
            var8.startedAt = var2.func_148846_g() == 0 ? var3 : -1L;
         }
      }
   }

   private void broken(Minecraft var1, S28PacketEffect var2, long var3, boolean var5, Recovered_2d.Flagger var6) {
      BlockPos var7 = var2.func_179746_d();

      for (Entry var9 : this.digs.entrySet()) {
         Recovered_2d.Dig var10 = (Recovered_2d.Dig)var9.getValue();
         if (var7.equals(var10.pos)) {
            var10.pos = null;
            var10.lastAt = var3;
            EntityPlayer var11 = player(var1, (Integer)var9.getKey());
            int var12 = var11 == null ? -1 : leastTicks(var11, Block.func_176220_d(var2.func_149241_e()), var7);
            if (var5 && var12 >= 5) {
               boolean var13 = var10.startedAt >= 0L && (var3 - var10.startedAt) / 50.0 < var12 * 0.85;
               boolean var14 = var10.lastBrokeAt >= 0L && (var3 - var10.lastBrokeAt) / 50.0 < var12 * 0.85;
               if (var13 || var14) {
                  var6.flag(var11, S.d("ag7Ng6xtRVFfXDfHffjreefS", 643913220), 2);
               }
            }

            var10.lastBrokeAt = var3;
            var10.brokenAt = var12 >= 5 ? var3 : -1L;
            return;
         }
      }
   }

   private static EntityPlayer player(Minecraft var0, int var1) {
      Entity var2 = var0.field_71441_e.func_73045_a(var1);
      return var2 instanceof EntityPlayer && var2 != var0.field_71439_g ? (EntityPlayer)var2 : null;
   }

   private static int leastTicks(EntityPlayer var0, IBlockState var1, BlockPos var2) {
      Block var3 = var1.func_177230_c();
      float var4 = var3.func_176195_g(var0.field_70170_p, var2);
      if (var4 <= 0.0F) {
         return -1;
      }

      ItemStack var5 = var0.func_70694_bm();
      float var6 = var5 == null ? 1.0F : var5.func_150997_a(var3);
      int var7 = EnchantmentHelper.func_77509_b(var0);
      if (var6 > 1.0F && var7 > 0) {
         var6 += var7 * var7 + 1;
      }

      int var8;
      if (var0.func_70644_a(Potion.field_76422_e)) {
         var8 = var0.func_70660_b(Potion.field_76422_e).func_76458_c();
      } else if (hasHiddenEffect(var0)) {
         var8 = 1;
      } else {
         var8 = -1;
      }

      var6 *= 1.0F + (var8 + 1) * 0.2F;
      boolean var9 = var3.func_149688_o().func_76229_l() || var5 != null && var5.func_150998_b(var3);
      float var10 = var6 / var4 / (var9 ? 30.0F : 100.0F);
      return var10 >= 1.0F ? -1 : (int)Math.ceil(1.0F / var10);
   }

   private static boolean hasHiddenEffect(EntityPlayer var0) {
      try {
         return var0.func_70096_w().func_75679_c(7) != 0;
      } catch (Throwable var2) {
         return false;
      }
   }

   private static final class Dig {
      BlockPos pos;
      long startedAt;
      long lastAt;
      long brokenAt = -1L;
      int quickStarts;
      long lastBrokeAt = -1L;

      private Dig() {
      }
   }

   public interface Flagger {
      void flag(EntityPlayer var1, String var2, int var3);
   }

   private static final class Seen {
      final Packet<?> packet;
      final long at;

      Seen(Packet<?> var1, long var2) {
         this.packet = var1;
         this.at = var2;
      }
   }
}
