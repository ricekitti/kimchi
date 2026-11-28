package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudElement;
import com.snowy.util.AboveNametag;
import com.snowy.util.Conditions;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_45 implements HudElement {
   public static final String CAT = S.d("+yww5l1Ky2AeWg0rZkvvPm86JCh8Qcq3", 2081554308);
   private static final String NAME = S.d("VjDOlBlolhACM6/WYjDXR9Jagop6SYOvue4=", 206682282);
   private static final int GATHER_TICKS = 12;
   private static final int MAX_PROTECTION = 4;
   private static final int MAX_FEATHER = 2;
   private static final int BOOTS = 1;
   private static final int LEGGINGS = 2;
   private static final Logger LOGGER = LogManager.getLogger(S.d("9IAyrEHgssehew==", -1657324690));
   private static Recovered_45 instance;
   private final Property enabled;
   private final Property chatAlerts;
   private final Property popupCard;
   private final Property style;
   private final Property inNametags;
   private final Property nametagPos;
   private static final String TEXT = S.d("z9zxAJc7j24=", 2143714838);
   private static final String ICONS = S.d("lhS38B+SKqe0Gg==", -1211194506);
   private static final String POS_INLINE = S.d("te3JSh8Avu6qMZo6", 609891290);
   private static final String POS_ABOVE = S.d("+fbhE05Gk5RSNw==", -1002234300);
   private final Property hudX;
   private final Property hudY;
   private final Map<Character, int[]> levels = new LinkedHashMap<>();
   private final Map<Character, Recovered_45.Gather> gathering = new HashMap<>();
   private int ticks;
   private final Map<Integer, Integer> newArmour = new HashMap<>();
   private final Map<Integer, Integer> lastBusy = new HashMap<>();
   private static final int BUSY_TICKS = 10;
   private static final int HELD = 0;
   private static final int NEW_ARMOUR_TICKS = 60;
   private Character ownThisGame;
   private volatile boolean inGame;

   public Recovered_45(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("KtlsJWE65wW8aQWWZOGPW8J3xTCeGquF", -1385203014),
         S.d("qSku74KwZYiKQNakoPU=", 332949705),
         true,
         S.d(
            "vmxk9Vcx8D+HRuQWffFvkEEVgrdKQkrTLGO8c3MK4vBkJApJT9+i4yWH0pADHNqRY9YqOffPXlrSIbpj9sP86FLEoA1v0t7mUH7+QbghuWenjwIfANTvNcN4HtSJAz7unQnfvmYVvePwc76B",
            2066293658
         )
      );
      this.chatAlerts = var1.get(
         S.d("IzQdp695pvxdeRXI+rzHXNs1/b1tkckd", 1128926715),
         S.d("BuNEQ2q6YATGwZVmPzEy+j5GadYabQ==", 29136120),
         false,
         S.d("YCPdN7yowa3fUliaeWL5k/Hp7oXIt8l0wTbP+HtOY+UD6DUzT1Bo3e6/VxSQG/asUp55x6BYOxzHy2fDf2GihA==", 526910157)
      );
      this.popupCard = var1.get(
         S.d("8r+YYI4OZn6APaayJ+i7/rEblwCgkxZG", 1175341948),
         S.d("ElbPsFZ0rIqycm8E164M0VagVw0=", 184170849),
         false,
         S.d("UESm+BbosQwuqcIsBNB3M/xm5olxXNgwjI+H9U5cToZOVdZOwFP6gIZJYzbq3yXd", -1601645240)
      );
      this.style = var1.get(
         S.d("TVElxZxx9GtYlnVkHX9m19ZrWxt/VWBJ", -121468189),
         S.d("6ynZpMOcwJpmBA==", 941904932),
         S.d("33PNbFXRklU=", 1208774476),
         S.d(
            "d/HdbH128BeTRo2CswHy6Mj25EM/z7nzsGvjcc1xMIgizRV1J1TjQhBN/NNsM7JgoFMTkYWvsNF6IVcGL9nhlAwxpTTOdixc6Bo5f+bvooGlMai32Y2jbkfTqWYVVwfFDTM/HvA0PXKP6XeabFDsv/eRNap64rx90jb57X5qlqiNemA17aImrnYUz5/jFT/6+aZDLPRPOTtFBNZQGKoh6IFyBaQVEDuf0xUf7QmQ",
            103569192
         ),
         new String[]{S.d("KHpde8CvLfE=", 1564020864), S.d("hA4N9Pksw0BqOA==", -2031946338)}
      );
      this.inNametags = var1.get(
         S.d("nV92OCdHJx/smGTtg61jzF+CcccFVEOP", 876488000),
         S.d("Lxq6XdLf5+QehOWohBl+klVU/hpPVwoTXeU+JACXIEnPd69FstpCNdmuMac=", -607153926),
         true,
         S.d("jfxxfIJzahLQylraDX4vNuYvCmjhpScmRptBRMt2SEbOtFPeU/cAbo7WsBjjmnyvaisgZVKhectafz2HVTN3g+INn4zT5ovklELmfQdFMZmkn5vu2QbKwc3QJiY=", 1248290762)
      );
      this.nametagPos = var1.get(
         S.d("YchBkgDttSfmGl01PN+xXl/wSk3HIeDa", 2136742419),
         S.d("Csq1UW6deUCZB+fMdHyR6rL4AcTicYB7WyYcz8JazUQ=", 1314805025),
         S.d("50mGlLE2me1VcY5O", -1893288439),
         S.d(
            "fpq1pRm0/sKX2mwvLj92z4TxZCJugv2da2FwkokXKN90CVyF7eoYUv9pTvtp0O2G8eNU7E4ZBJCtVOa9R6DVXbnzLj0szu2lLPpcKDzKuRrbrMGeE+pPCpJGyH+vm5NdVMS4RbGQSc6ByH3Fq3hzRZWo8JH+felFqWUfr8LdpoN08xM+XyM2kxyjWcLw3A==",
            -960725686
         ),
         new String[]{S.d("sVDlGAQh5yMrQ4Nk", -1519699598), S.d("oHiRfuUVg4ZGgA==", -520300023)}
      );
      var1.getCategory(S.d("4OOxwOLznu3Uo5PtaF5t9Vc4Ai4wSrAX", -1544375091)).remove(S.d("2zUf9PTXJZZz2w==", -662196000));
      var1.getCategory(S.d("B1OpOp3l+AWAdNvjon2aAgkrcQOYctTG", 1426869069)).remove(S.d("8TxeAiUpLCdtBQ==", -2014165412));
      this.hudX = var1.get(
         S.d("uSsbUIRxo09mq4CxTT0T84rFoL1R6K2J", 1268602222),
         S.d("0HEydWHEExHDKJpXbS6aJPFu6nPt+R47ZDYDUQ==", -259232778),
         0.02,
         S.d("l61ejKMT+bZqaDa29gSk5uXKW8KVz9k/qwDCc8tWle5xG378gkEeUuS3aXWjeTwkVV37ECjnkSv4UxrwV86/q7n+/mf0TlDYsoCi0Q==", 1276474112),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("J1yu5L0Uvi+NFNtbIIC78f+RF4y3esiu", -1907980520),
         S.d("871G+cq1x5ywmDtjchKBCgRTOMPMmDR9tKSXWw==", 10108038),
         0.3,
         S.d("N09xyTq+lhlzZfqNkO7ecHqJxNrCdsqb91wx7H60pM7Rwe5H+Y1/pIFIy2Ee1zKnxOs3bARpbjjhcx99R9oPCSq8JxtXoZRy", -1082366216),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_2b.on();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property chatAlertsProp() {
      return this.chatAlerts;
   }

   public Property popupCardProp() {
      return this.popupCard;
   }

   public Property styleProp() {
      return this.style;
   }

   public Property inNametagsProp() {
      return this.inNametags;
   }

   public Property nametagPosProp() {
      return this.nametagPos;
   }

   public static boolean inNametags() {
      Recovered_45 var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.inNametags.getBoolean();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("vEzTE3tFYwd7Dw==", 144493080).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("CwNhXRlZrhfQ0Q==", -544348047).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(EntityPlayer var0, List<AboveNametag.Part> var1) {
      Recovered_45 var2 = instance;
      if (var2 != null && var2.active() && var2.inNametags.getBoolean() && var2.inGame) {
         Character var3 = teamOf(var0);
         int[] var4 = var3 == null ? null : var2.levels.get(var3);
         if (var4 != null && var4[0] > 0) {
            var1.add(new AboveNametag.Part(Items.iron_chestplate, S.d("rWudDg==", 1838077483) + roman(var4[0])));
         }
      }
   }

   public Property hudXProp() {
      return this.hudX;
   }

   public Property hudYProp() {
      return this.hudY;
   }

   public static void onEquipment(S04PacketEntityEquipment var0) {
      Recovered_45 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.active() && var1.inGame && var2.theWorld != null && var2.thePlayer != null) {
         int var3 = var0.getEquipmentSlot();
         Entity var4 = var2.theWorld.getEntityByID(var0.getEntityID());
         if (var4 instanceof EntityPlayer && var4 != var2.thePlayer) {
            if (var3 == 0) {
               var1.lastBusy.put(var4.getEntityId(), var1.ticks);
            } else if (var3 == 1 || var3 == 2) {
               ItemStack var5 = ((EntityPlayer)var4).getEquipmentInSlot(var3);
               ItemStack var6 = var0.getItemStack();
               if (var5 != null && var6 != null && var5.getItem() == var6.getItem()) {
                  Integer var7 = var1.newArmour.get(var4.getEntityId());
                  if (var7 != null && var1.ticks - var7 < 60) {
                     LOGGER.info(
                        S.d(
                           "v2VXZl7fcX+tz2p0XIRyssVtkOshrw6HXyO6iM2J02K8NlD+XpsnssFyd6NUuEYqdFbD1AAXIAdqs6V/gJmj6/S6l1fWPXdGdkfAadzM4JDDooIYLoj4ckTpe7hrjrzNtm1CVU2FhBqq91zY66Q3QAck/0IhAfpG07XUV680paI4izoB8DDOGDza",
                           -1630776829
                        ),
                        new Object[]{var4.getName(), var3 == 2 ? S.d("qRqkcdD1eYs=", 419818737) : S.d("hUh35o15LLuqKQ==", 691621788), var1.ticks - var7}
                     );
                  } else if (var6.isItemEnchanted()) {
                     Character var8 = teamOf((EntityPlayer)var4);
                     if (var8 != null && !var8.equals(var1.ownTeamThisGame(var2))) {
                        Recovered_45.Gather var9 = var1.gathering.get(var8);
                        if (var9 == null) {
                           var9 = new Recovered_45.Gather(var1.ticks);
                           var1.gathering.put(var8, var9);
                        }

                        int[] var10 = var9.byPlayer.get(var4.getEntityId());
                        if (var10 == null) {
                           var10 = new int[]{0, 0, var1.ticks};
                           var9.byPlayer.put(var4.getEntityId(), var10);
                           var9.names.put(var4.getEntityId(), var4.getName());
                        }

                        var10[var3 == 2 ? 0 : 1] = 1;
                        var9.items
                           .add(
                              var4.getName()
                                 + (var3 == 2 ? S.d("zAe7HPZ3F4zDXfb5", -673223381) : S.d("Ge22KA6+HJpdgHUGlzA=", 475911388))
                                 + var6.getTagCompound()
                           );
                     }
                  }
               } else {
                  var1.newArmour.put(var4.getEntityId(), var1.ticks);
               }
            }
         }
      }
   }

   public static void onCollect(S0DPacketCollectItem var0) {
      Recovered_45 var1 = instance;
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1 != null && var1.active() && var1.inGame && var2.theWorld != null) {
         Entity var3 = var2.theWorld.getEntityByID(var0.getEntityID());
         if (var3 instanceof EntityPlayer && var3 != var2.thePlayer) {
            var1.lastBusy.put(var3.getEntityId(), var1.ticks);
         }
      }
   }

   private Character ownTeamThisGame(Minecraft var1) {
      if (this.ownThisGame == null) {
         this.ownThisGame = ownTeam(var1);
      }

      return this.ownThisGame;
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.levels.clear();
      this.gathering.clear();
      this.ownThisGame = null;
      this.newArmour.clear();
      this.lastBusy.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && var2.thePlayer != null) {
         this.ticks++;
         this.inGame = var2.theWorld != null && Recovered_9.ownBedAlive() != null;
         if (this.inGame) {
            this.ownTeamThisGame(var2);
         }

         if (!this.active()) {
            this.gathering.clear();
         } else {
            Iterator var3 = this.gathering.entrySet().iterator();

            while (var3.hasNext()) {
               Entry var4 = (Entry)var3.next();
               Recovered_45.Gather var5 = (Recovered_45.Gather)var4.getValue();
               if (this.ticks - var5.start >= 12) {
                  var3.remove();
                  boolean var6 = false;
                  boolean var7 = false;

                  for (Entry var9 : var5.byPlayer.entrySet()) {
                     int[] var10 = (int[])var9.getValue();
                     Integer var11 = this.lastBusy.get(var9.getKey());
                     if (var11 != null && Math.abs(var11 - var10[2]) <= 10) {
                        var5.items
                           .add(
                              var5.names.get(var9.getKey())
                                 + S.d("L1n25RWMxfzb4HIE734d/74/vATEb4rPGThWVXivdCOig5Oyf6E7CTvT4Uq4OGwM32TQ3I/33cBBrbUZw2v6HmSsR9EMjWoP", -599183968)
                                 + (var11 - var10[2])
                                 + S.d("GGAGQAyBwwkOSlonfWntY1dy7Uq8V8/+pR05Bw==", 1389346283)
                           );
                     } else {
                        var6 |= var10[0] != 0;
                        var7 |= var10[1] != 0;
                     }
                  }

                  int[] var12 = this.levelsOf((Character)var4.getKey());
                  String var13 = var6
                     ? S.d("uxtDiXA8OXcAU56g7V1esB2GfP5kMg==", 710931097) + roman(Math.min(4, var12[0] + 1))
                     : (
                        var7
                           ? S.d("VaIauiny58gUdzmNaxBlr9vNIf+ZieVyNAOO4YRkpDk=", -1061873117) + roman(Math.min(2, var12[1] + 1))
                           : S.d("9bukd2umWObVnsp23rI=", 1841336595)
                     );
                  LOGGER.info(
                     S.d("6uUKl4K9TZOtfQj4wmBjN0tSS8/JXO7gfrYjfELEYnZ4e42jvkyUZewWC1wlQIdJynz9WCPVQmXcM1GB5S/m90IiiwBK/8gPGwm2hg9N", -1529581287),
                     new Object[]{
                        fullName((Character)var4.getKey()), var13, this.ownThisGame == null ? S.d("ufo=", -339003000) : fullName(this.ownThisGame), var5.items
                     }
                  );
                  if (var6) {
                     var12[0] = Math.min(4, var12[0] + 1);
                     this.alert((Character)var4.getKey(), S.d("yn15iUULCoJscgOLNwA36Jd69Mkoaw==", 807360967) + roman(var12[0]));
                  } else if (var7) {
                     var12[1] = Math.min(2, var12[1] + 1);
                     this.alert((Character)var4.getKey(), S.d("X5CD2ueVpzqgFE0MhiB5bI1ClukUpXq8AyIAQvqMgjo=", -1645938057) + roman(var12[1]));
                  }
               }
            }
         }
      }
   }

   private int[] levelsOf(Character var1) {
      int[] var2 = this.levels.get(var1);
      if (var2 == null) {
         var2 = new int[2];
         this.levels.put(var1, var2);
      }

      return var2;
   }

   private void alert(Character var1, String var2) {
      if (this.chatAlerts.getBoolean()) {
         Conditions.message(
            S.d("U9HrJTaEkgqxphpSrDQRvmqQI7b4nevRvEo=", 1585329383),
            S.d("Z9w=", 1032563478) + var1 + fullName(var1) + S.d("pMDCjOJmW8KqR6DDIKosj7aR9x/Bj4C2", 1670583996) + var2
         );
      }

      if (this.popupCard.getBoolean()) {
         boolean var3 = this.ownThisGame != null && this.ownThisGame.equals(var1);
         Snowy.instance.getModuleHud().pushCard(fullName(var1) + S.d("3J219CiMnbb+iw==", -1691866919), var2, var3);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.active()
         && this.inGame
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         if (!var3.isEmpty()) {
            HudElement.draw(var2.fontRendererObj, var3, HudElement.box(var2.fontRendererObj, var1.resolution, this, var3));
         }
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      ArrayList var2 = new ArrayList();
      Set var3 = Recovered_9.eliminatedTeams();

      for (Entry var5 : this.levels.entrySet()) {
         int[] var6 = (int[])var5.getValue();
         String var7 = letter((Character)var5.getKey());
         if ((var6[0] != 0 || var6[1] != 0) && var7 != null && !var3.contains(var7.charAt(0))) {
            var2.add(this.row((Character)var5.getKey(), var6[0], var6[1]));
         }
      }

      if (var2.isEmpty() && var1) {
         var2.add(this.row('c', 2, 1));
         var2.add(this.row('9', 1, 0));
      }

      return var2;
   }

   private String row(char var1, int var2, int var3) {
      boolean var4 = S.d("kcvgDknizpzIgw==", 2140781031).equals(this.style.getString());
      StringBuilder var5 = new StringBuilder(S.d("mWI=", 244102828) + var1 + S.d("qZud8g==", -311819284) + letter(var1) + S.d("PeWy2w==", -507614449));
      if (var2 > 0) {
         var5.append(var4 ? S.d("0eikY685jak=", -1489369706) + var2 : S.d("Fck00vVpw7pm7o5Wskiejw==", 461144707) + roman(var2));
      }

      if (var3 > 0) {
         var5.append(var4 ? S.d("5boBdBM/aAM=", 1268761706) + var3 : S.d("fOJ4LiNtt9MEgREo", -386585128) + roman(var3));
      }

      return var5.toString();
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.02);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.3);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   private static Character teamOf(EntityPlayer var0) {
      String var1 = Teams.colourOf(Minecraft.getMinecraft(), var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static Character ownTeam(Minecraft var0) {
      String var1 = Teams.ownColour(var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static String letter(char var0) {
      switch (var0) {
         case '8':
            return S.d("UJY=", -100259252);
         case '9':
            return S.d("7e0=", 106537065);
         case 'a':
            return S.d("THk=", -599786771);
         case 'b':
            return S.d("o3A=", -1448222528);
         case 'c':
            return S.d("phs=", -428388432);
         case 'd':
            return S.d("DYY=", -2073994117);
         case 'e':
            return S.d("O8c=", -287193022);
         case 'f':
            return S.d("ri4=", -1432302908);
         default:
            return null;
      }
   }

   private static String fullName(char var0) {
      switch (var0) {
         case '8':
            return S.d("lKQysATiHXs=", 422291857);
         case '9':
            return S.d("EouP3qJVCT8=", 103476695);
         case 'a':
            return S.d("G4F+dRn4jSEx8Q==", -709707164);
         case 'b':
            return S.d("t2HKJTSz36Y=", -963285444);
         case 'c':
            return S.d("oHnd8mnT", -1749826058);
         case 'd':
            return S.d("/gN3W0fPtyc=", 91895665);
         case 'e':
            return S.d("TQCQOOHzPLOP3JHx", 1379881419);
         case 'f':
            return S.d("ygC7EfA71Qj5eA==", 1225523523);
         default:
            return S.d("bDQ=", -2049538934);
      }
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("Dho=", 1422357969);
         case 2:
            return S.d("ZKGD8w==", 1496718429);
         case 3:
            return S.d("Duf8YzeT", 2088089291);
         case 4:
            return S.d("iv9mIg==", 1882561401);
         default:
            return String.valueOf(var0);
      }
   }

   private static final class Gather {
      final int start;
      final Map<Integer, int[]> byPlayer = new HashMap<>();
      final Map<Integer, String> names = new HashMap<>();
      final List<String> items = new ArrayList<>();

      Gather(int var1) {
         this.start = var1;
      }
   }
}
