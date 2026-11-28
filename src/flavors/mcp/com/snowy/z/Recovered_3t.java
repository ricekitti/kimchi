package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;

public final class Recovered_3t {
   public static final String CAT = S.d("dFRqYjTB4o2Mha4QSI3mTuC/8dY=", -248546175);
   static final String[] MODES = new String[]{
      S.d("kKV80z1cen49Pg==", 1228337997), S.d("T/gknQKDxnuQ55qUUKc=", 1429760387), S.d("3X03WNjX5FQ+PWrd", -1317857539), S.d("YdgCOGcXjZ/ZVw==", -954579656)
   };
   private final Property enabled;
   private final Property threshold;
   private final Property twoParties;
   private final Property mode;
   private final Property emptyLobby;
   private final Property maps;
   private final Recovered_3u partyHandler;
   private final Recovered_3v requeueHandler;

   public Recovered_3t(Configuration var1) {
      this.enabled = var1.get(
         S.d("xIKYJ+KwCcQKKI49Dp+aWnGDH4g=", -2142594514),
         S.d("omWV4SotjwpuF9Vm2IQ=", -1745931642),
         false,
         S.d("XRHFrJPKrEfPEcV2NolUbnL8ocFMVephik31rDxY51euUNLZEUf+WEV82trctDa3odAC0ieXQEMCEV5ryLpGSQsWtfbbhnVArK29TW4i", -1932657352)
      );
      this.threshold = var1.get(
         S.d("hWqwWcTCXJ3cJYWonVaoGwAV8tA=", 1778127217),
         S.d("ed7cWJ3ziW6K9UB0nMojkOyPuLoYCZ2XJwnZWk42", 1705265782),
         3,
         S.d("02pR0onzaT9LGM2RL8sF5H9LeNphogw7eE00FzDeV6GUTaHHyBXt6OeNz0QUJytValH8F6vzVIePcGRbmnRNP87f", -1891312577),
         2,
         8
      );
      this.twoParties = var1.get(
         S.d("DgmV3WBpkrZo3OFnXPN3WYz5fGw=", -862420687),
         S.d("oNUpB0ediimQRjLSgj3Roo/G6RhCCQ==", 407397600),
         false,
         S.d(
            "Ob9C0bqfq1PFmWHNDCRlrrfpF/mUOr6Bw3/yAda/ATFnv5zmnjzqaZYMl7ajgPKAIPkPMyMpZAqnxVhHVuTPMjN7TR+OHQK6xLa6jTOcKFNKPZFrR/omtWNK1VyM1cwuWR2Y2sut5s5TBoo1tRwqwUkFLh75tVhyWd3upy3QKDnHN4+gISUewkioJvTqQNUMJg2Lw2U1xZmRUhjyxYo3uyj3zLEKTOr6yWAqNMhKA2VvmrjBqgC9K5tMVFEdM6iiK3OZau3OIz1mj6n2+i21XxPfvHj/Rf+07vJDkb3QOr6ZFjXGrDbpP6lW+RV0QmN8od2Rk81Wh2ZoZzVVIFBJfgn8v41eaaUSTffv2SZl1Ih2H9Pzs/G3E2am9PFIjCieo2Mq5AWc7A7ZUVHRGoJJXjsvHXPN2GFbPzwfXIlbrS+uQ5JaxuAXIXU9FbxCiF6Mo709QANhdJIWHw==",
            975250191
         )
      );
      this.mode = var1.get(
         S.d("Eq2SUK1HrseLik63AtiDsVIZh/Q=", -632309),
         S.d("48pDXEks2a4=", -613006951),
         S.d("uKV9AXKcOX0Fgg==", 517746836),
         S.d("fqBuQP1Mcp9I0eHc0Q42SLNl3yGcDTrN7smCmoAPMxpUvBtWS3m975PZfcD+fOurQw3DK/87Ex3UHpxw0825uwsAaj4=", 2118151155),
         MODES
      );
      this.emptyLobby = var1.get(
         S.d("G4C139F95/0Sf0pz1PbICWtqyew=", -711306179),
         S.d("5StjoT5YzEAVN8tab3ssDwAlwIwx/Q==", -870504611),
         true,
         S.d("Z9g/nALeNioBMm8VuQH8OVGA1bMg6Vv/3pe/8/5asprb4DAFFWx6dU2PcGq9KCHQmp0nSzfTb3QDNHBmPequFDHxK++K6EC4RXOUrVET8GxVvatbKg50u1vf", -961988224)
      );
      this.maps = var1.get(
         S.d("SeYfu23SlW5mILBt5FBu1FMOgWM=", -1635417746),
         S.d("BwKfnRcS110=", 965450016),
         new String[0],
         S.d(
            "vSX7hqrzvu5t2g8zIiy5Tim3G8hMRMWfXvWBp4IxCRBNpnfQ1jNxZmTcNQj1KaEtppxD8OcMHK42hffgBqn3AFjvfd2H1Ba5YHcc4kwegcn90RAQP+RcZP0d2ZKw5JQKzPGJJqGVCM7Pg2ajR/Be9O5pACjVwy2FtttQCCfQ",
            -514692813
         )
      );
      this.partyHandler = new Recovered_3u(this);
      this.requeueHandler = new Recovered_3v(this);
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property thresholdProp() {
      return this.threshold;
   }

   public Property twoPartiesProp() {
      return this.twoParties;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property emptyLobbyProp() {
      return this.emptyLobby;
   }

   public Property mapsProp() {
      return this.maps;
   }

   List<String> maps() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.maps.getStringList()) {
         String var6 = var5 == null ? "" : var5.trim();
         boolean var7 = false;

         for (String var9 : var1) {
            var7 |= var9.equalsIgnoreCase(var6);
         }

         if (!var6.isEmpty() && !var7) {
            var1.add(var6);
         }
      }

      return var1;
   }

   boolean isEnabled() {
      return this.enabled.getBoolean();
   }

   int dodgeThreshold() {
      return this.threshold.getInt(3);
   }

   boolean requireTwoParties() {
      return this.twoParties.getBoolean();
   }

   int selectMode() {
      String var1 = this.mode.getString();

      for (int var2 = 0; var2 < MODES.length; var2++) {
         if (MODES[var2].equals(var1)) {
            return var2;
         }
      }

      return 3;
   }

   boolean goToEmptyLobby() {
      return this.emptyLobby.getBoolean();
   }

   public Object[] handlers() {
      return new Object[]{this.partyHandler, this.requeueHandler};
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (!this.isEnabled()) {
            if (this.requeueHandler.enabled) {
               this.requeueHandler.disable();
            }

            this.partyHandler.resetTrigger();
         } else {
            if (this.partyHandler.shouldTriggerRequeue()) {
               this.requeueHandler.enable();
               this.partyHandler.resetTrigger();
            }
         }
      }
   }

   public static int bedwarsStatus() {
      Minecraft var0 = Minecraft.getMinecraft();
      Scoreboard var1 = var0.theWorld != null ? var0.theWorld.getScoreboard() : null;
      if (var1 == null) {
         return var0.theWorld != null && S.d("/NrcpMukcmTiPaaxhQ4=", 1833467778).equals(var0.theWorld.provider.getDimensionName()) ? 0 : -1;
      }

      ArrayList var2 = new ArrayList();

      try {
         ScoreObjective var3 = var1.getObjectiveInDisplaySlot(1);
         if (var3 != null) {
            Collection var4 = var1.getSortedScores(var3);
            ArrayList var5 = new ArrayList(var4);

            for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
               String var7 = ((Score)var5.get(var6)).getPlayerName();
               if (var7 != null && !var7.startsWith(S.d("9DE=", -434346856))) {
                  var2.add(var7);
               }
            }
         }
      } catch (Exception var10) {
         return -1;
      }

      int var11 = var2.size();
      if (var11 < 7) {
         return -1;
      }

      String var12 = EnumChatFormatting.getTextWithoutFormattingCodes((String)var2.get(0));
      if (var12 != null && var12.startsWith(S.d("m4I/0Y/A/ad8EDuEpXPqhw==", 1853963560))) {
         String var13 = EnumChatFormatting.getTextWithoutFormattingCodes((String)var2.get(1));
         if (var13 == null) {
            return -1;
         }

         String[] var14 = var13.split(S.d("Ni6TUA==", -2104559174), -1);
         if (var14.length < 2) {
            return -1;
         }

         String var15 = var14[1];
         if (!var15.isEmpty() && var15.charAt(var15.length() - 1) == ']') {
            var15 = var15.split(S.d("pLM=", 723614389), -1)[0];
         }

         if (!var15.isEmpty() && var15.charAt(0) == 'L') {
            return 1;
         }

         String var8 = EnumChatFormatting.getTextWithoutFormattingCodes((String)var2.get(5));
         String var9 = EnumChatFormatting.getTextWithoutFormattingCodes((String)var2.get(6));
         if (var8 != null && var9 != null) {
            if (var8.startsWith(S.d("5UIGgTBqYB/JxF+d", -535277537)) && var9.startsWith(S.d("F3Xz6vsIjPAtYWkjyfk=", -1903424918))) {
               return 3;
            }

            if (var9.equals(S.d("mQ+YZGOzQsGFS/ffcV2QD4Hg0ZU=", 704263136)) || var9.startsWith(S.d("C2vkZwgEx1QQfeItlYtJMOLNj7b50Q==", 37181954))) {
               return 2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static void sendAsPlayer(String var0) {
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.thePlayer != null) {
         var1.thePlayer.sendChatMessage(var0);
      }
   }

   static void printMessage(String var0) {
      Conditions.message(S.d("/rEWBR+6Ir6VqlBhOk8U+zK6NlO9Ww==", -1283435191), var0);
   }
}
