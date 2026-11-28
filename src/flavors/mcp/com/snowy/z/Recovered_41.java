package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;

public final class Recovered_41 {
   public static final String CAT = S.d("/E0w15sC2iKlLdkT", -1525942725);
   private static final long INTERVAL_MS = 500L;
   private static final long LEAVE_TIMEOUT_MS = 10000L;
   private static final long REJOIN_TIMEOUT_MS = 30000L;
   private final Property enabled;
   private final Property bedAlive;
   private final Property aboveVoid;
   private Recovered_41.Phase phase = Recovered_41.Phase.IDLE;
   private WorldClient world;
   private long phaseStartedAt;
   private long startedAt;
   private long nextAt;

   public Recovered_41(Configuration var1) {
      this.enabled = var1.get(
         S.d("KKkNaoh4zYVWOwIq", -929535300),
         S.d("xzXhZE+5AY4BryPnfYA=", -1822831505),
         true,
         S.d("l4xX+yaSjw//itHJp1VyA/CGe5niE7oL8PxCCeZBW58YvUhlnOprZpS4J8hDAl+L/GU1KiG3UeVdXVtHUzC0vs/24ilnegwaN+mULqMFaazmQA==", 1709908187)
      );
      this.bedAlive = var1.get(
         S.d("Kl1HxANj2DHNYrQC", 2073564738),
         S.d("Wh9DHsEgyp2lGNUlihfnMeMD", 1626428249),
         true,
         S.d("AqU47Y3ur3z/l6WgkaqxnwX5Mf75yBmIiit7bYE88ty3iyzorbFXPPbDIvWqEDrWgy7DDU8LrgpNtg==", -164338815)
      );
      this.aboveVoid = var1.get(
         S.d("131CYNPLgo8tSUkn", -1768118230),
         S.d("lBsXT3dTPCLfA1yRxsjYdIuc+Eo=", 970202701),
         true,
         S.d("vuDzgHGrDxfXejd1CfSvvCHicb7BJhaaok0+cC9kdSTzE2rxCCv4A7i0ZDzab9KotGRjnw==", -1032428126)
      );
      var1.getCategory(S.d("qanXc1Aip2Y+SuC+", -636480179)).remove(S.d("90gwn0ie/iwHgO1Q+GZYgk/IDy2Dr03ZxDMRCpx1", 421784036));
      var1.getCategory(S.d("3Bm/74wb/TPwV/G/", 278133108)).remove(S.d("D+t67tZtGDiJ9b80X2ooknKyXc3TmMegbO6V55EF/OddsXVprshwqg==", -1536041093));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property bedAliveProp() {
      return this.bedAlive;
   }

   public Property aboveVoidProp() {
      return this.aboveVoid;
   }

   public void trigger() {
      Minecraft var1 = Minecraft.getMinecraft();
      EntityPlayerSP var2 = var1.thePlayer;
      if (this.enabled.getBoolean() && var2 != null && var1.theWorld != null && this.phase == Recovered_41.Phase.IDLE) {
         if (Conditions.check(S.d("cYe2EmcL2HuKxEu8", -435235337), this.bedAlive.getBoolean(), this.aboveVoid.getBoolean())) {
            var2.sendChatMessage(S.d("DQ6xKQ==", -672740507));
            this.phase = Recovered_41.Phase.LEAVING;
            this.world = var1.theWorld;
            this.phaseStartedAt = System.currentTimeMillis();
            this.startedAt = this.phaseStartedAt;
            this.nextAt = this.phaseStartedAt + 500L;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.phase != Recovered_41.Phase.IDLE) {
         Minecraft var2 = Minecraft.getMinecraft();
         long var3 = System.currentTimeMillis();
         if (var2.thePlayer != null && var2.theWorld != null) {
            if (this.phase == Recovered_41.Phase.LEAVING) {
               if (var2.theWorld != this.world) {
                  this.phase = Recovered_41.Phase.REJOINING;
                  this.world = var2.theWorld;
                  this.phaseStartedAt = var3;
               } else if (var3 - this.phaseStartedAt > 10000L) {
                  Conditions.message(
                     S.d("ZnHlpAjPyF7uablm", -184566513),
                     S.d("ZsZKxLbdmByxdBM/fDwIVPFh2DJuzAK0Klh1agFHQ6W2hGG5vDB877ZCy4Vd8I9KXRk/NpMtNbNx9c9X8xoBZCasL1pDww3JL09GMY6vtQlozvECVWELIQ==", 1849155106)
                  );
                  this.stop();
                  return;
               }
            }

            if (this.phase == Recovered_41.Phase.REJOINING && var2.theWorld != this.world) {
               this.stop();
            } else if (var3 - this.startedAt > 30000L) {
               Conditions.message(
                  S.d("3iT+0ShP71pm3fea", -1539028877),
                  S.d("WrfLSxno51erbsQSo+4HDFW/F0wthJyANsqjC8seCe9n7+/6Pn0PiCDkpUuUenvMahpiGC6RKjFf4FbMwn1Yl/S83UzBNTxwwPDhKtqIpUOUe83w", 84484224)
               );
               this.stop();
            } else {
               if (var3 >= this.nextAt) {
                  var2.thePlayer.sendChatMessage(S.d("pTJzMhp6l0+aIriY4BA=", -1949553990));
                  this.nextAt = var3 + 500L;
               }
            }
         } else {
            if (var3 - this.startedAt > 30000L) {
               this.stop();
            }
         }
      }
   }

   private void stop() {
      this.phase = Recovered_41.Phase.IDLE;
      this.world = null;
   }

   private enum Phase {
      IDLE,
      LEAVING,
      REJOINING;
   }
}
