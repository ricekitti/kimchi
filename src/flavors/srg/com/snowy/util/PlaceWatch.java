package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.z.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public final class PlaceWatch {
   public static final String CAT = S.d("C8KL8+RV17zegFK6XyupK5gK0+Y=", -1586325887);
   private static final int WINDOW = 40;
   private static PlaceWatch instance;
   private final Property enabled;
   private final List<PlaceWatch.Placed> recent = new ArrayList<>();
   private final Queue<Object[]> answers = new ConcurrentLinkedQueue<>();
   private int ticks;
   private int missed;
   private long lastMessage;

   public PlaceWatch(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("CZMcKy3cVsI7ODM5N8JYpHh3WfY=", -1169833146),
         S.d("GaapezzyEBz0s+AJ7WbyJhpRBuvIJtWik8fKIJpDA3c=", -15369989),
         true,
         S.d(
            "J0GfMiK+emtdzOzRjpHZgSHk0DgfGzWyCUU9W73KRmHmNXlHwYeR8nuEwVEK22C6/roLfhIIyDMjKcSbuH2qUIXwOzoOHIKMXr61CKQJC8f9J363IuF4hc2EYo01zdfSnMBEn4QBkPcR2Q==",
            1722666182
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (PlaceWatch.this.enabled.getBoolean()) {
               if (var1 instanceof S23PacketBlockChange) {
                  S23PacketBlockChange var2 = (S23PacketBlockChange)var1;
                  PlaceWatch.this.answers.add(new Object[]{var2.func_179827_b(), PlaceWatch.air(var2.func_180728_a())});
               } else if (var1 instanceof S22PacketMultiBlockChange) {
                  for (BlockUpdateData var5 : ((S22PacketMultiBlockChange)var1).func_179844_a()) {
                     PlaceWatch.this.answers.add(new Object[]{var5.func_180090_a(), PlaceWatch.air(var5.func_180088_c())});
                  }
               } else if (var1 instanceof S08PacketPlayerPosLook) {
                  PlaceWatch.this.answers.add(new Object[]{null, Boolean.TRUE});
               }
            }
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   private static boolean air(IBlockState var0) {
      return var0 == null || var0.func_177230_c().func_149688_o().func_76222_j();
   }

   public static void placed(String var0, BlockPos var1) {
      PlaceWatch var2 = instance;
      Minecraft var3 = Minecraft.func_71410_x();
      if (var2 != null && var2.enabled.getBoolean() && var3.field_71439_g != null) {
         EntityPlayerSP var4 = var3.field_71439_g;
         RotationManager var5 = RotationManager.get();
         float var6 = Math.abs(MathHelper.func_76142_g(var5.getSentYaw() - var4.field_70177_z));
         float var7 = Math.abs(var5.getSentPitch() - var4.field_70125_A);
         String var8 = String.format(
            S.d(
               "kYKkH4HeinB6un6d3CrL3SvCC+sqBf3S2J7Mr5VKDpUhWUT+b0VCwnxodluwZPsa81PNBthJkPo92gQcdU352Gd1s07sUeKAv7xktx+ANXsd4G0JkBtk5CQ9p8M2+1teeSGo2t5H7nAOzOo9VEh8zRo3/Qm7AV/Rl5nbCwM29/dtQtrcXllGmkC1owu5kVL1NEDenSLSqeMN0/XCnT7Wc1M+vWr6l0og98mC3uNiX3ex8OZ6oKgKcMASIBErioAkn3r7N0cRN9O4iqK59/DldvFkdcnY/9ejL207FowSs8I963lqZ86Cu2QpsJu+Y21M0gDibRIl",
               -1072906127
            ),
            var6,
            var7,
            var4.func_70051_ag() ? S.d("r6l49v6ph+FHT6ZEFPUXad+0D6w0Hg==", 999720763) : "",
            var4.field_70122_E ? "" : S.d("NfVqNLuGFUC1KzjB/4mN91cgcz7TV9nb", 1675348279),
            t.placements(),
            t.turnedAfterPlacement(),
            t.serverMisses()
         );
         var2.recent.add(new PlaceWatch.Placed(var0, var1, var2.ticks, var8));
      }
   }

   public static void missed(String var0) {
      PlaceWatch var1 = instance;
      if (var1 != null) {
         var1.missed++;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.ticks++;

         Object[] var2;
         while ((var2 = this.answers.poll()) != null) {
            BlockPos var3 = (BlockPos)var2[0];
            if (var3 == null) {
               PlaceWatch.Placed var7 = this.recent.isEmpty() ? null : this.recent.get(this.recent.size() - 1);
               if (var7 != null) {
                  this.say(
                     S.d("xPtwGA==", -929080709)
                        + var7.module
                        + S.d("De7gZbMw1hu170xViGVXhlo5uDEVtZ0qO2qdpYIHsYdOX1/jHv6kQJDKsAbPSZspui9+Pw==", 1582859940)
                        + (this.ticks - var7.tick)
                        + S.d("KhZXjiENc5ziQhT/MZsCEZpnIN++W0pKnLwX7dcLAQpLn3DR/WS5yflaL0RnRyfr", 137158667)
                        + var7.context
                        + S.d("4zgvPg==", -1760286409)
                  );
                  this.recent.clear();
               }
            } else if ((Boolean)var2[1]) {
               Iterator var4 = this.recent.iterator();

               while (var4.hasNext()) {
                  PlaceWatch.Placed var5 = (PlaceWatch.Placed)var4.next();
                  if (var5.pos.equals(var3)) {
                     var4.remove();
                     this.say(
                        S.d("pUIaTw==", -1111656282)
                           + var5.module
                           + S.d("8ICl+G8pIILiHpw2xqF8YeI47SGHVb7EPlXwZr88ENtHtrmvW6QtVvi94j3nn1timeJCvxiRjvWJuWFuDujKuEMZHrv2vmMA", -1690239848)
                           + var3.func_177958_n()
                           + S.d("KyE=", 1820182700)
                           + var3.func_177956_o()
                           + S.d("fYQ=", 1958905474)
                           + var3.func_177952_p()
                           + S.d("CeiXMQ==", 2079862216)
                           + var5.context
                           + S.d("MKnvsw==", 293297983)
                           + (
                              this.missed > 0
                                 ? S.d("g4XjLlf5", 191921495)
                                    + this.missed
                                    + S.d(
                                       "nc1l0XzZOuF+HKY5Gi5vl+gx4/+5F4zgU191+2T/mTEbl1jmGcXfvJuiEd3uavCgzka7eE5keWbcpIJSgZpOzP92XT3wmQ5jemEQFVXJT7f7ifXmzO4Sjkfvy6zKVfNpapxIKK3N4JfCZFHa1urSXJEl",
                                       -947138404
                                    )
                                 : ""
                           )
                     );
                     this.missed = 0;
                  }
               }
            }
         }

         Iterator var6 = this.recent.iterator();

         while (var6.hasNext()) {
            if (this.ticks - ((PlaceWatch.Placed)var6.next()).tick > 40) {
               var6.remove();
            }
         }
      }
   }

   private void say(String var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - this.lastMessage >= 500L) {
         this.lastMessage = var2;
         Conditions.message(S.d("pSjpB62vHcEeuuIyjPgh58/b", 1335949899), var1);
      }
   }

   private static final class Placed {
      final String module;
      final BlockPos pos;
      final int tick;
      final String context;

      Placed(String var1, BlockPos var2, int var3, String var4) {
         this.module = var1;
         this.pos = var2;
         this.tick = var3;
         this.context = var4;
      }
   }
}
