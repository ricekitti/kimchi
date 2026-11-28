package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.z.j;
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
   public static final String CAT = S.d("KrSoGZzyT9zP2ZWzv/WQGaMLpYU=", -2141845123);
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
         S.d("XbcRG5f245w9F+L7IavvMofGWQw=", 423737146),
         S.d("TmV6GIq7+tGZgn+Bczb36bsGFO2Vuy4Fdz5SaACp5Q0=", 223324706),
         true,
         S.d(
            "fmaArpAwaJfYWlRUb0pJmkDoMlz9VfY3HJ9pstv8Pk14vsLurzWzEvS0maW0nHmub1m+rT00YZdzjkJz+86d9IyK97+wTD4243IplUHABB7xTt09sTMFPEkwZcf/PIhZ0OK6toal69hFtA==",
            1468526361
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (PlaceWatch.this.enabled.getBoolean()) {
               if (var1 instanceof S23PacketBlockChange) {
                  S23PacketBlockChange var2 = (S23PacketBlockChange)var1;
                  PlaceWatch.this.answers.add(new Object[]{var2.getBlockPosition(), PlaceWatch.air(var2.getBlockState())});
               } else if (var1 instanceof S22PacketMultiBlockChange) {
                  for (BlockUpdateData var5 : ((S22PacketMultiBlockChange)var1).getChangedBlocks()) {
                     PlaceWatch.this.answers.add(new Object[]{var5.getPos(), PlaceWatch.air(var5.getBlockState())});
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
      return var0 == null || var0.getBlock().getMaterial().isReplaceable();
   }

   public static void placed(String var0, BlockPos var1) {
      PlaceWatch var2 = instance;
      Minecraft var3 = Minecraft.getMinecraft();
      if (var2 != null && var2.enabled.getBoolean() && var3.thePlayer != null) {
         EntityPlayerSP var4 = var3.thePlayer;
         RotationManager var5 = RotationManager.get();
         float var6 = Math.abs(MathHelper.wrapAngleTo180_float(var5.getSentYaw() - var4.rotationYaw));
         float var7 = Math.abs(var5.getSentPitch() - var4.rotationPitch);
         String var8 = String.format(
            S.d(
               "12gxxvnfF1Li8S1p+EmYImk+LLyjju5oS/bhB/4nMgrr2ErqzaqPr1ER8xBy137NmLBY+SVwBQlQcefs6zgN/Gok4CwoObpXiTGJBdJb3s0OqFZ49JTw9X+UMBABdfjVsPaQ6tXc9ME9e/jd+v14IWNN85WpjFlS9QgcmU7ECYyExKBGvPXKwkF2hsbIlp2LcMfCne6Mgyp9gRT2IsfECpZKpNDNppMVTrQFrXS8AbpemFEHnhTSTCrCw08peDVALnzrpIBKguGj4/wIj48aNPfH+sP9erNV0Q4xkZ/riU5DRrK57LNQtHVo70hRuI4PsRGK4+pB",
               1740383717
            ),
            var6,
            var7,
            var4.isSprinting() ? S.d("ij93jC/tHxeSUsrguojXnJxRrIPAGA==", -1411255593) : "",
            var4.onGround ? "" : S.d("qGlnVb4YMbdZFGEKgvDCgjX7JfLFZsk3", -82663047),
            j.placements(),
            j.turnedAfterPlacement(),
            j.serverMisses()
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
                     S.d("ABLw9g==", -897940459)
                        + var7.module
                        + S.d("RTyGDoTg5fVGF7j+52KPP5WzMHcOuIqxxCOYBilGq4xd8wQFLgZHW30kjsBAI43D666SbA==", -1463517022)
                        + (this.ticks - var7.tick)
                        + S.d("VXoZT3sQ+4mfA+/LHorBmdh6UC6GR8kcOIEtPki/04uH5E5hniNwVT2LvIojm1BK", 558185618)
                        + var7.context
                        + S.d("IQgYkw==", 1806346748)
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
                        S.d("juNZCQ==", 1710300659)
                           + var5.module
                           + S.d("3gh2fRKYKyD93hZ7Zmr0pOhMpwUDv2dHwzTBR67xJeB81O75FS9fqXTwv9z70EPhkS0JxCqVre5BhMIlcu+8oFCQnOgJ+z4N", 42880770)
                           + var3.getX()
                           + S.d("fUk=", -1109447365)
                           + var3.getY()
                           + S.d("FC8=", 226389983)
                           + var3.getZ()
                           + S.d("+k33Dg==", -1281943762)
                           + var5.context
                           + S.d("Hneu4w==", 859143435)
                           + (
                              this.missed > 0
                                 ? S.d("LDma4kz8", -374979852)
                                    + this.missed
                                    + S.d(
                                       "pKZtVIZjorHl47JUav23XOJDkSKd2AOzaUL0MRFM1UezxQ1iGnjUsRV9CKS7x1ltFRZpw6oiiU0WHjXvfhgNbLLfYQt388EQNNdEPArkbDYz6UPQK30eWc6pokeXF8DvsMsDOAwB9zC0IQahC1jZY5OO",
                                       -2060354563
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
         Conditions.message(S.d("I64reb6PJDbGBTOLi15uSODA", 1440021168), var1);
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
