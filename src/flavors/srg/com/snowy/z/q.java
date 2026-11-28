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

public final class q {
   public static final String CAT = S.d("0de5BvQUseVBEMQ1un6DL1FPExA=", 497957184);
   static final String[] MODES = new String[]{
      S.d("q3AbgjrFn47TEw==", -891110516), S.d("OfrY8ytza+kjdg2O0NE=", 178065447), S.d("eGiFh4b4603uX8jw", -69095315), S.d("YAeMdb44tFUkMA==", 1957069270)
   };
   private final Property enabled;
   private final Property threshold;
   private final Property twoParties;
   private final Property mode;
   private final Property emptyLobby;
   private final Property maps;
   private final Recovered_44 partyHandler;
   private final x requeueHandler;

   public q(Configuration var1) {
      this.enabled = var1.get(
         S.d("JPO5MQOl75z5a1ra3gAvctX26Ro=", 1639089785),
         S.d("Kq+eRDEFmTew/B2VPoQ=", 213837036),
         false,
         S.d("abBjzqnypGKBNGsJCclfHmGgbeXqzxphAGDowFaf2fYG/n8lPNcoF4c+577YNaOr3ZXqZJG1Z5anjRHeYUbJQuDM3MltEmKJcBtSF+X3", 932285080)
      );
      this.threshold = var1.get(
         S.d("5xGFsQjIJpuEmZGa/5W5mQJbAnk=", -2031864899),
         S.d("QOfENZY5mzKlXM0rpCOmVvsvN6umg4gHraKVzWvU", 420615547),
         3,
         S.d("2Vsr3ug1doJbm3qxEsr75jnDey2bpLDvMQT6q8XqVfTpaDsgGzODuMYkBer6KsYS6Y5VXfHfN7ecLk+9SGuiij1V", -1604121224),
         2,
         8
      );
      this.twoParties = var1.get(
         S.d("RpMndoTEoEl/i8TpMfHNnKr5leE=", 333039396),
         S.d("9LQEZzMbZLHfqb173wlWpniyT7qTTg==", -961870233),
         false,
         S.d(
            "pNSMSzA3eGXaLDCPKjAogpKv8P1C5CYMOcuEIk+JU00csaTkzzZtRNtLYb5OVrwzNXgbH12mV1d0gzkep7h8XRDH45vQKRmDeAc9jt93FB1KbRbkIv9Yof7MyXvL8CIjrg2i0ljcO7VUd2bE3AiCDgrXQNukwwpNW0YjSsLSDiCS+WkVVW0drcNryDqOdmHZ2gSXHDNK90qJ0fXQzUI2mjjnDb+U4p7TFCM9EtjaA5ANfMp3yjV8mW5VvJ65ZOL9MPpe5VjZluRzO9YdRtJlglYmVGrRCtH1iteL2Nbqi5kpoLjJlgJm6n1olkYpl7eT2IQxmLHUwz8/NtgjBlNFtU6cnslYpwtmfUPTdbtWyn/G1PkpwpZk+wMuYSz+BMex/1FPKJLwFH0Gj65GVij+ImxURs6jhR6eRczKefb/0mTx/EVH5yrTTEfJlwLbVtn51Sdm3K9sQAGZiA==",
            142687825
         )
      );
      this.mode = var1.get(
         S.d("sEJKtObppJKYvUMGoM8b7WFsB9E=", -167379437),
         S.d("asOkrDJYmBY=", 1101557662),
         S.d("2RgDvdpov2RKZw==", -1390232780),
         S.d("q86Kmp+sDn3cPEOqdEdsgYun/CIfzY9f3xwSwdwBPv+5z4lTFjwo5+QGtjxNuiqqHa58HO1+DCaGWzUufvbWJ/YICOY=", -258881690),
         MODES
      );
      this.emptyLobby = var1.get(
         S.d("z8K6ieZbnQsjBBam5of4NjWn3zw=", 95555164),
         S.d("vuNnxT5MNPErwYpgtxar5xdXTuTZNA==", 726772606),
         true,
         S.d("kAOimlvL7bN7RVs4S65r1W5AzPDwZSmV5+kKyQnReMHebTgrZvLc3uO2K6YMUcdUbHXHC+MDTWjwt9vdntm0b5DFJrg9qrmSHdk6/zf6d2cDjxCbQZWg6sL8", -926880393)
      );
      this.maps = var1.get(
         S.d("Qfw7F7SAVzB1MNpOJMmdA33R48c=", 83368506),
         S.d("+KiV8Tvnt/A=", -1775461028),
         new String[0],
         S.d(
            "8GvzoELbOt2nBo9NuvBrnDehf5OVCR2YSSKeDEenDt4boM9LcHYr20P8sIPtjJEAFwAksAb3pQaGmx3Ln7N6YJkr2sKWG9Je4woRb3GxppDEIUBB2iCH8pPuwixH7DFmbhj21cTVIkCoa4UGT+vUzyz4k+ENNsEoOsEnp5ny",
            1641358951
         )
      );
      this.partyHandler = new Recovered_44(this);
      this.requeueHandler = new x(this);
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
      Minecraft var0 = Minecraft.func_71410_x();
      Scoreboard var1 = var0.field_71441_e != null ? var0.field_71441_e.func_96441_U() : null;
      if (var1 == null) {
         return var0.field_71441_e != null && S.d("A/TcmuHEK5ojf6q+q8M=", -231508995).equals(var0.field_71441_e.field_73011_w.func_80007_l()) ? 0 : -1;
      }

      ArrayList var2 = new ArrayList();

      try {
         ScoreObjective var3 = var1.func_96539_a(1);
         if (var3 != null) {
            Collection var4 = var1.func_96534_i(var3);
            ArrayList var5 = new ArrayList(var4);

            for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
               String var7 = ((Score)var5.get(var6)).func_96653_e();
               if (var7 != null && !var7.startsWith(S.d("68w=", 1304656924))) {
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

      String var12 = EnumChatFormatting.func_110646_a((String)var2.get(0));
      if (var12 != null && var12.startsWith(S.d("lbTJtuiRCX6GmZiPwNNmLg==", 1905677563))) {
         String var13 = EnumChatFormatting.func_110646_a((String)var2.get(1));
         if (var13 == null) {
            return -1;
         }

         String[] var14 = var13.split(S.d("F7+TBw==", -928710517), -1);
         if (var14.length < 2) {
            return -1;
         }

         String var15 = var14[1];
         if (!var15.isEmpty() && var15.charAt(var15.length() - 1) == ']') {
            var15 = var15.split(S.d("QzU=", 4101030), -1)[0];
         }

         if (!var15.isEmpty() && var15.charAt(0) == 'L') {
            return 1;
         }

         String var8 = EnumChatFormatting.func_110646_a((String)var2.get(5));
         String var9 = EnumChatFormatting.func_110646_a((String)var2.get(6));
         if (var8 != null && var9 != null) {
            if (var8.startsWith(S.d("AHX1zf7NM9EEPT0c", -690319560)) && var9.startsWith(S.d("LwDvIdE8Pmt1hZW6q8E=", -519589708))) {
               return 3;
            }

            if (var9.equals(S.d("b3pAQH3gMwjta9UW3GWgdaPH3lw=", 507568461)) || var9.startsWith(S.d("yt4c7p/vQPdavEt7IT+A4uNJ93NT5A==", -1414314186))) {
               return 2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static void sendAsPlayer(String var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71439_g != null) {
         var1.field_71439_g.func_71165_d(var0);
      }
   }

   static void printMessage(String var0) {
      Conditions.message(S.d("+OeHwte33T415/Og3K5pyPqqV4qQCQ==", 332423124), var0);
   }
}
