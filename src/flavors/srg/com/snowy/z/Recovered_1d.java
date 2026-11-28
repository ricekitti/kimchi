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

public final class Recovered_1d implements HudElement {
   public static final String CAT = S.d("7gwscYZECcj4v5kS9Ll1VD+Pn4ElWr2h", 616382603);
   private static final String NAME = S.d("KnvTmcJH5FymfBCaHN3k5W9DAbPrhpSKcIE=", -1687894702);
   private static final int GATHER_TICKS = 12;
   private static final int MAX_PROTECTION = 4;
   private static final int MAX_FEATHER = 2;
   private static final int BOOTS = 1;
   private static final int LEGGINGS = 2;
   private static final Logger LOGGER = LogManager.getLogger(S.d("tqT4Il2I8Be6JA==", 1858349251));
   private static Recovered_1d instance;
   private final Property enabled;
   private final Property chatAlerts;
   private final Property popupCard;
   private final Property style;
   private final Property inNametags;
   private final Property nametagPos;
   private static final String TEXT = S.d("UBHbrTaRIuQ=", 1737556012);
   private static final String ICONS = S.d("dfAOxa3AdarlKQ==", -1137807717);
   private static final String POS_INLINE = S.d("Gf0LY3ZCqQmD0LKZ", 1800739388);
   private static final String POS_ABOVE = S.d("CV1piSlE7jjEJg==", 1839170273);
   private final Property hudX;
   private final Property hudY;
   private final Map<Character, int[]> levels = new LinkedHashMap<>();
   private final Map<Character, Recovered_1d.Gather> gathering = new HashMap<>();
   private int ticks;
   private final Map<Integer, Integer> newArmour = new HashMap<>();
   private final Map<Integer, Integer> lastBusy = new HashMap<>();
   private static final int BUSY_TICKS = 10;
   private static final int HELD = 0;
   private static final int NEW_ARMOUR_TICKS = 60;
   private Character ownThisGame;
   private volatile boolean inGame;

   public Recovered_1d(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("5xd0PJLIxQ/W4VslOd6vrnEVez0Wm1ck", 1898054162),
         S.d("USMVMv3XrLQg4T4WvH8=", 1929355084),
         true,
         S.d(
            "wmhj4nJyDmktEOng6Hj8+brnm5ojr3YNUPTSqI+SAWd9xuLerKK+MxsSH/AP7f5dsiu+tTkgELXUQJ6FX/dFlH4qHXGzBy1H08UL6zq8yE6Zdz76zOLvWYJRDqvRgmDgxZqHsojBW4QMkY+0",
            903429497
         )
      );
      this.chatAlerts = var1.get(
         S.d("HrUdNouAFa4R/5+oZ3RrdL3nPgCjq/xd", -586096771),
         S.d("wrkArqVOaYUdvwVQXJDDut8ggdwjNQ==", 266711988),
         false,
         S.d("kEOAVV6WNWYTlH1McAW1FlrDS78mSPWTfuZ0TnU0T9plo6sHQJWbOtxNlgfUaHBKtbSeVMjTQBh7kdFi7XLigw==", 1855813501)
      );
      this.popupCard = var1.get(
         S.d("B1XgskDyXbuJaUBct3t3Cs0odfiqMNRZ", -260397999),
         S.d("KCD7nil5kFu6EYs9yWUJIgVdzYY=", 1362594972),
         false,
         S.d("+qRloAZbhgszAqgYWMdTHyyelChiSB1xGXQOGu931ohJ6+UH0C76rofC8252wVX3", 970300417)
      );
      this.style = var1.get(
         S.d("Zc3zd+IdnQ0Sn/Z9RTjQuYWxxZeIuxNV", -1906854687),
         S.d("fewCUBIR5IeGYg==", 2022878766),
         S.d("fBZgQUMjZMQ=", -1700435587),
         S.d(
            "723vxuMVmeNgJIhBWLIfLskC9SSZuZ6+d9mOip38IjBpC70pvoYCpeWD2wjkXoWThi0KwTHMK06JvSFuZK9yURRhFYlVXFdahNJFe2LeIwmi0C1B9aQhDsfw4MtK7pBCPDZo9VdV7u9/9jm/GUxGPdtqaxXIlYz7XSCON0dUC2q9y7tRRK2X1EJ1kjFlzoZWKHjOXc9BfoGGAyxTMyMSCQ05zdAU3NZORkeJJunX",
            2115234715
         ),
         new String[]{S.d("xsM1XpnAi/8=", -1852666853), S.d("LcDFfq1dQkQ63w==", 1133460401)}
      );
      this.inNametags = var1.get(
         S.d("RzuKJCTdJOdtrU7GdOtO5zSjBJx2Py3o", -710543488),
         S.d("4HBGvBShARXHURxGw+uzOdoNlXpqyjhT0Gk0XfEvSQzbktqwVGq1pkBYY1U=", 261462636),
         true,
         S.d("CdvnCMk+Llmsww2stwJ5b1ZAARBTBr7SEbBFrTCRDi3sjOw/lIKTxFDz2p5eMen01AkEIgAR7PoDZmp+e2WvNbsGr9BF3B4N/zBVnpeJA5W5Tsxq5BREDyowEuc=", 2044943199)
      );
      this.nametagPos = var1.get(
         S.d("GuS4fI1Z8Jep00BoyIsjEJn6qhEW7ksS", -357395715),
         S.d("qj2XjEijX8CCTw7BFpnXQWD1fVgvrABa3stZ6uXjc5A=", 2131123273),
         S.d("I9o+8I6PZ4/jWrYl", -205770843),
         S.d(
            "4EBnpVep9io0m1iZMehjnjVF48u6Ns+m0B7hTdTkwgw+D4MmXp8/Ayu3L8AKJ4yygDxllTIiEpLgCDo/jYa0X6yAnnK7/1QVwtu7SRrcddiwS7FiUzz3uWyJ9ZbgmFi7GDhAwaqvy8ZXGIP4EzozI0BKVzuUDib06eEwAKxxFrQ0hSjd6GZeO3yKBcaVGg==",
            1743678499
         ),
         new String[]{S.d("H8MJ2NDxCDgkOhn5", 460755282), S.d("DhdDGhrFmAdVpA==", -400892786)}
      );
      var1.getCategory(S.d("Rt/CJGuQieWC67EzxcFmUZxlEGXVqWmh", 1752532483)).remove(S.d("MiBZoZKm3JfwtQ==", -2014143466));
      var1.getCategory(S.d("FXDIlt0CFOHXfAmbj+cqlF4R1f2KpIRD", 566153979)).remove(S.d("h3I48V/4rIyV/A==", -1675579343));
      this.hudX = var1.get(
         S.d("BGjL0euNm33+c//nTL6ABRpokd7svqAB", -841150381),
         S.d("KbXi5Kr+IKcRQj5GAo6xf9XIQLtcCWZRl8Xwgg==", 280109393),
         0.02,
         S.d("ddLziCytIkvX8rLNSDeT/GCDunr4h1AtNx6Pj6xLmzEGA2aaJhsVde31UCL2KljoQezd8agV+zz93Tu9hpe1E9YshIFuG8kpeXLeiA==", -1993673366),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("d8a0avAkg0/LDNByLoUleYvv/+IvEuuu", 685802385),
         S.d("psCLtBZVz8ywWqrwbKOuGUS6MNwsIg3KqF52+A==", 621699640),
         0.3,
         S.d("72Q4gPANgzkc1dxABDKvwd5emOHlJj+apgq1pfOUV//zcdJGY2ENVxkaWanhAJx7LJgcdaRz+oUR2S4HrmHhBLdbwExbjerm", 1990647244),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1i.on();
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
      Recovered_1d var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.inNametags.getBoolean();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("zANQiVb1oXyDhA==", 1950898081).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("DDAwrxPq3pOdTg==", 99039772).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(EntityPlayer var0, List<AboveNametag.Part> var1) {
      Recovered_1d var2 = instance;
      if (var2 != null && var2.active() && var2.inNametags.getBoolean() && var2.inGame) {
         Character var3 = teamOf(var0);
         int[] var4 = var3 == null ? null : var2.levels.get(var3);
         if (var4 != null && var4[0] > 0) {
            var1.add(new AboveNametag.Part(Items.field_151030_Z, S.d("1YxbJw==", 982581548) + roman(var4[0])));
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
      Recovered_1d var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.active() && var1.inGame && var2.field_71441_e != null && var2.field_71439_g != null) {
         int var3 = var0.func_149388_e();
         Entity var4 = var2.field_71441_e.func_73045_a(var0.func_149389_d());
         if (var4 instanceof EntityPlayer && var4 != var2.field_71439_g) {
            if (var3 == 0) {
               var1.lastBusy.put(var4.func_145782_y(), var1.ticks);
            } else if (var3 == 1 || var3 == 2) {
               ItemStack var5 = ((EntityPlayer)var4).func_71124_b(var3);
               ItemStack var6 = var0.func_149390_c();
               if (var5 != null && var6 != null && var5.func_77973_b() == var6.func_77973_b()) {
                  Integer var7 = var1.newArmour.get(var4.func_145782_y());
                  if (var7 != null && var1.ticks - var7 < 60) {
                     LOGGER.info(
                        S.d(
                           "nTzRggITxmcc7DlPFKnylqytPlTcBgg9UzZcER44bypuj3mxGJ9mnxxg4BCYTePw06H1+icPeZyrOjOmVwODZL3+kPHaK6Q9pj13sXMyqA+8USszsHhMTwzgiRn+iuOMGiDyFhTRzljPaJSXGKHc26QQmxLES/SFzYVbAJei47/wKrD/BHAUizH3",
                           -2124155374
                        ),
                        new Object[]{
                           var4.func_70005_c_(), var3 == 2 ? S.d("jawvR/qTlHg=", 1786051794) : S.d("ELQq+Rz1kYCXfw==", 1022346792), var1.ticks - var7
                        }
                     );
                  } else if (var6.func_77948_v()) {
                     Character var8 = teamOf((EntityPlayer)var4);
                     if (var8 != null && !var8.equals(var1.ownTeamThisGame(var2))) {
                        Recovered_1d.Gather var9 = var1.gathering.get(var8);
                        if (var9 == null) {
                           var9 = new Recovered_1d.Gather(var1.ticks);
                           var1.gathering.put(var8, var9);
                        }

                        int[] var10 = var9.byPlayer.get(var4.func_145782_y());
                        if (var10 == null) {
                           var10 = new int[]{0, 0, var1.ticks};
                           var9.byPlayer.put(var4.func_145782_y(), var10);
                           var9.names.put(var4.func_145782_y(), var4.func_70005_c_());
                        }

                        var10[var3 == 2 ? 0 : 1] = 1;
                        var9.items
                           .add(
                              var4.func_70005_c_()
                                 + (var3 == 2 ? S.d("SCYcBoNFZxeo9EdX", 1119994308) : S.d("JendD09yq5JjFnHCGq0=", -2131910856))
                                 + var6.func_77978_p()
                           );
                     }
                  }
               } else {
                  var1.newArmour.put(var4.func_145782_y(), var1.ticks);
               }
            }
         }
      }
   }

   public static void onCollect(S0DPacketCollectItem var0) {
      Recovered_1d var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.active() && var1.inGame && var2.field_71441_e != null) {
         Entity var3 = var2.field_71441_e.func_73045_a(var0.func_149353_d());
         if (var3 instanceof EntityPlayer && var3 != var2.field_71439_g) {
            var1.lastBusy.put(var3.func_145782_y(), var1.ticks);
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && var2.field_71439_g != null) {
         this.ticks++;
         this.inGame = var2.field_71441_e != null && Recovered_8.ownBedAlive() != null;
         if (this.inGame) {
            this.ownTeamThisGame(var2);
         }

         if (!this.active()) {
            this.gathering.clear();
         } else {
            Iterator var3 = this.gathering.entrySet().iterator();

            while (var3.hasNext()) {
               Entry var4 = (Entry)var3.next();
               Recovered_1d.Gather var5 = (Recovered_1d.Gather)var4.getValue();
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
                                 + S.d("gAQEZPx2BZZ1uXD62x+ZZbTyU8phOOF519AKI3TrnhG3kQwq8QFzCfW+QJhNc9QQWdKXbYITYUAYQ0L4/TB9tU1fANoYhbu2", 1715172681)
                                 + (var11 - var10[2])
                                 + S.d("HPNK1WDWT96mY9W2A8VNbyLxVCNBih8G+JpnIA==", -2072892925)
                           );
                     } else {
                        var6 |= var10[0] != 0;
                        var7 |= var10[1] != 0;
                     }
                  }

                  int[] var12 = this.levelsOf((Character)var4.getKey());
                  String var13 = var6
                     ? S.d("QpmFIwO1RKpgBoT1aLz7dMiDrAmwHA==", -98683593) + roman(Math.min(4, var12[0] + 1))
                     : (
                        var7
                           ? S.d("42kBXh9RsHzUgEDyizArM+Y5KfAJlGm5E5zRzEasIu8=", 1072388107) + roman(Math.min(2, var12[1] + 1))
                           : S.d("0l+7Rv467c4ifFEx1Zk=", -402001527)
                     );
                  LOGGER.info(
                     S.d("SgfYDVbV/GmJPzIHmFuINR29g0JcSrXA1nDm3LGxh7YRgKIBLiHnoPv1gc0az3cCOP+C+D5bNwdXKhhJ2soxB3qszKX1sjvwT1xTJLa4", -1879509432),
                     new Object[]{
                        fullName((Character)var4.getKey()), var13, this.ownThisGame == null ? S.d("L+I=", -157619424) : fullName(this.ownThisGame), var5.items
                     }
                  );
                  if (var6) {
                     var12[0] = Math.min(4, var12[0] + 1);
                     this.alert((Character)var4.getKey(), S.d("wWo2WixplqEySiS7BvkVUBgiBbjj3Q==", -1121451640) + roman(var12[0]));
                  } else if (var7) {
                     var12[1] = Math.min(2, var12[1] + 1);
                     this.alert((Character)var4.getKey(), S.d("Bc13WVqMyZNGOtLmR2P0WNT/zyyAz+Ao8w4iixCm3Kw=", 715449269) + roman(var12[1]));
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
            S.d("iHPbiLPYu4DHNStzro0vnTuDl9zC+9cRUh8=", -501229196),
            S.d("lKQ=", 2054523778) + var1 + fullName(var1) + S.d("6/ZoqaarTvyo0gSbKlDbMKS53UDqWvaT", 639011472) + var2
         );
      }

      if (this.popupCard.getBoolean()) {
         boolean var3 = this.ownThisGame != null && this.ownThisGame.equals(var1);
         Snowy.instance.getModuleHud().pushCard(fullName(var1) + S.d("tteDBJPABxpngw==", 1641534258), var2, var3);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.active()
         && this.inGame
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         if (!var3.isEmpty()) {
            HudElement.draw(var2.field_71466_p, var3, HudElement.box(var2.field_71466_p, var1.resolution, this, var3));
         }
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      ArrayList var2 = new ArrayList();
      Set var3 = Recovered_8.eliminatedTeams();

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
      boolean var4 = S.d("kjC73kRWA/bpSQ==", -1355606856).equals(this.style.getString());
      StringBuilder var5 = new StringBuilder(S.d("B/s=", -1065349875) + var1 + S.d("ShGKIA==", -464968996) + letter(var1) + S.d("ON/UQw==", 518866569));
      if (var2 > 0) {
         var5.append(var4 ? S.d("JXWBlrzMfGA=", -1232016880) + var2 : S.d("j7ozgenWGMkEvka7YGLoBA==", -437089377) + roman(var2));
      }

      if (var3 > 0) {
         var5.append(var4 ? S.d("yBZEqayS8SQ=", -332125907) + var3 : S.d("8XgZVe7AKiYqVw+k", -1415518319) + roman(var3));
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
      String var1 = Teams.colourOf(Minecraft.func_71410_x(), var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static Character ownTeam(Minecraft var0) {
      String var1 = Teams.ownColour(var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static String letter(char var0) {
      switch (var0) {
         case '8':
            return S.d("Mcs=", -565650671);
         case '9':
            return S.d("5jQ=", -1968864500);
         case 'a':
            return S.d("8e8=", 1802848456);
         case 'b':
            return S.d("X7A=", 278508556);
         case 'c':
            return S.d("vhM=", 292247443);
         case 'd':
            return S.d("G6Y=", -1150649823);
         case 'e':
            return S.d("b90=", -506640948);
         case 'f':
            return S.d("dPE=", 1181643298);
         default:
            return null;
      }
   }

   private static String fullName(char var0) {
      switch (var0) {
         case '8':
            return S.d("BrqCNcny0ro=", 1819636033);
         case '9':
            return S.d("HH9nMgDa/zk=", -1250612761);
         case 'a':
            return S.d("I8D5urtf8KA+vQ==", 1366022870);
         case 'b':
            return S.d("jJWIn0OieMM=", -897383244);
         case 'c':
            return S.d("0zqyDQd1", 1980694730);
         case 'd':
            return S.d("UXwhIz1++c0=", -1279880994);
         case 'e':
            return S.d("1AzrlOc47e5DEHMs", -293849493);
         case 'f':
            return S.d("6qhZ5xgn8eNO2A==", 771247396);
         default:
            return S.d("HFo=", -1037466464);
      }
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("52w=", 73122854);
         case 2:
            return S.d("QCD1dg==", 541469954);
         case 3:
            return S.d("cM64fdyJ", 1926976182);
         case 4:
            return S.d("nZ5oNA==", -1523307292);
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
