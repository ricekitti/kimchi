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
import net.minecraft.unmapped.C_21829382;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_70193960;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_1e implements HudElement {
   public static final String CAT = S.d("mfS05bbN4ZkXu7+EBUaDYTMc9ZkyltDG", 313027564);
   private static final String NAME = S.d("THveJ9Bxg6GauH5WDZiXx2fwFe+r5Rx1Pbo=", 928030767);
   private static final int GATHER_TICKS = 12;
   private static final int MAX_PROTECTION = 4;
   private static final int MAX_FEATHER = 2;
   private static final int BOOTS = 1;
   private static final int LEGGINGS = 2;
   private static final Logger LOGGER = LogManager.getLogger(S.d("Cyi6ahNCuRzVZg==", 1319310388));
   private static Recovered_1e instance;
   private final Property enabled;
   private final Property chatAlerts;
   private final Property popupCard;
   private final Property style;
   private final Property inNametags;
   private final Property nametagPos;
   private static final String TEXT = S.d("DuigqT9BTDA=", -1460499622);
   private static final String ICONS = S.d("w3/mh9XriEdVCA==", -974960209);
   private static final String POS_INLINE = S.d("v10yNmse2ojVMjXw", 1836231954);
   private static final String POS_ABOVE = S.d("nSokVp4E7vd3YA==", -283773184);
   private final Property hudX;
   private final Property hudY;
   private final Map<Character, int[]> levels = new LinkedHashMap<>();
   private final Map<Character, Recovered_1e.Gather> gathering = new HashMap<>();
   private int ticks;
   private final Map<Integer, Integer> newArmour = new HashMap<>();
   private final Map<Integer, Integer> lastBusy = new HashMap<>();
   private static final int BUSY_TICKS = 10;
   private static final int HELD = 0;
   private static final int NEW_ARMOUR_TICKS = 60;
   private Character ownThisGame;
   private volatile boolean inGame;

   public Recovered_1e(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("FAxK4oZymw7r7piAyL0Vcwagm4rsMnEs", 1402121062),
         S.d("IkHo2CGSIzTZ0bVr44Q=", -585233130),
         true,
         S.d(
            "+XWCwANp7oYfkL4KUViNWA4zOT/HtqUs5zAlPHAgcC+tvrq78DZtIw6eLX0oRG3tu2wzA91FRzUYlbNM+MYfANSmRoHhOu+T5m48zTyamlYZzQrQiary+N6H6sSuNFt4KwlUdPqfVx6hx7hY",
            -2119816400
         )
      );
      this.chatAlerts = var1.get(
         S.d("KNxr6HTTU2OT0bz+lb/w3u3KsZO2erOf", -862597368),
         S.d("4Z9m+L0gFV7eP0ZiCwB3rh0sm1HWWQ==", -1733322003),
         false,
         S.d("YN91iAn1tKDusFZs1H9hU3k2iwClFyQ2x+l68EeJoDem3naXnO7MoD2+FuNg/xylynOzvCZv/Bu8XkN7dBkgnA==", -1000447078)
      );
      this.popupCard = var1.get(
         S.d("LPQGR5kzl+dUZZIR0IqQholpCZcV9Tjq", 778095365),
         S.d("aNgSg6KbLHrRjMdi3ZH0y2kMq+Y=", -1871791477),
         false,
         S.d("l1gfvxc2gTBYGSFKIzkaCuuXiW+5uPMDizajXCnapL9XLkYp5XtH99jIEYNhg+x3", 230636400)
      );
      this.style = var1.get(
         S.d("5pAUrnVK772M0h4GhVWe4Z6eOP/Nv4d2", -209925463),
         S.d("L9x/KPqMwRL1fQ==", 1443920267),
         S.d("r/BFPa+XqPM=", -1957524165),
         S.d(
            "k71YbdN5v/mOSOMgCkcGWap15bE5W7qCEMOAtaJaAg/vEL9oZd6xhRrvJGzyZ0VIYzM6wHPpxd6f8cUfJQkt7eo1mg3BsNECK0YDOjP9ceYatOihIHNtWuZuWLrypp7CfOd1gezylz2uQYKofW9spcZ24tT0SQdUXyfl+EJmU70AgRmDv1/DaUZOHPEJAf63J1GI0395kFwGRkN1AaRcyHYeglVgaFARMGPDolns",
            -1684857185
         ),
         new String[]{S.d("1aIfNJfe4qw=", -77121697), S.d("3Kn9guTEOPeS/Q==", -691253838)}
      );
      this.inNametags = var1.get(
         S.d("JkQHPYWuC6Pys6nOUi9zqXam62aAn4Wp", 331443941),
         S.d("XEERmzVL8o5aUF2qo6PAKr9JyhbBuW/Z2bSx13FGx5HPJVYy+EB1SgBSs0o=", -1911123052),
         true,
         S.d("m3LMhMQZI1oPSvJkOrjzFwZgIMwZMsbCYZFDAE8mBKyKCuPcwfEVqI0drd4ITf9W/PczRh+aZF/iviWxREqWeh3h/ool2MKZh98SOsyUKW0XJbeOHwTQmUiVYB0=", 2122024815)
      );
      this.nametagPos = var1.get(
         S.d("lAJLt6NojAAU465OQoYTC6WtO0Qojeoj", 1530415696),
         S.d("MP8TB8iDe2lunXGAsSgv2tCSI0a5hFq6CsTIeIUzeCo=", -1745889824),
         S.d("qD6H1ea2K8+ZadQs", -208623267),
         S.d(
            "K1KfNIt7tBsaM8hkcd/vzEeUM/flqfj0ODBwJkACDaB0TP0QxxrdJNhqYuzY9eGargqr/pwjbbI1P92VClDOzAqd675L4bHVZ54ukYo7UEbaZ3TmKt5DxSG1q1He/nf9+DrXL8IT0vsn/fsiAvlpDGNWUUhLbXboUn1iPPBYiYXGjroxSrmiXludIggsHw==",
            -678089894
         ),
         new String[]{S.d("Uv2nXr6DVUHXdFg4", -1036939704), S.d("GtdxYG8WOO40cw==", 243752545)}
      );
      var1.getCategory(S.d("LNI40vmHE1UD01xpgd3rENUr9vFwLITo", 967136695)).remove(S.d("nVsBrtQ5HZQdjw==", -1324433443));
      var1.getCategory(S.d("nTIORgeQ+WtZwLgvTEZcZOYR6Hr1wT7j", -380968216)).remove(S.d("XBcI0lvn7KylPQ==", 298664717));
      this.hudX = var1.get(
         S.d("72i5vcbsCtqyZJt8uUw+tgPCTLpmDRcd", -847526884),
         S.d("n/dAaErA89mqIs0fzwREQbnPLNlskQBYgIAW4w==", -272676182),
         0.02,
         S.d("lI1zULrBqyZ+xAsrbo4cJoDZwdA0EIWAFkyy5eS7Ut8LVUUC7dphmBHgYvIcxnTqFxPgp1vtyCelP5c5phcqhRubbTV1HBQjEOU+WQ==", 1293503635),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("41EGBAbKNUDTSZ3lf4LtmAcRdb8Plrb0", 2036288207),
         S.d("dH/A/0FEPQA7Qaqgz38Sjy4hZOTFjdiS/uR1qw==", 1716261120),
         0.3,
         S.d("GKjPrRdPldMj3XjguYfkGoc6UEzMdkeCatdtzcqJam+VbGpyBPPHQi1ehfmN+OSRn7QI555sY8BQqLEbyc7PAYZXn/sjmpky", 1648496219),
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
      Recovered_1e var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.inNametags.getBoolean();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("ayGa1tv5OVqNlg==", 807829919).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("znAoszPbyiDsNg==", 410075115).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(C_40996800 var0, List<AboveNametag.Part> var1) {
      Recovered_1e var2 = instance;
      if (var2 != null && var2.active() && var2.inNametags.getBoolean() && var2.inGame) {
         Character var3 = teamOf(var0);
         int[] var4 = var3 == null ? null : var2.levels.get(var3);
         if (var4 != null && var4[0] > 0) {
            var1.add(new AboveNametag.Part(C_97448347.f_58688586, S.d("K6PrlA==", 1559688534) + roman(var4[0])));
         }
      }
   }

   public Property hudXProp() {
      return this.hudX;
   }

   public Property hudYProp() {
      return this.hudY;
   }

   public static void onEquipment(C_21829382 var0) {
      Recovered_1e var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.active() && var1.inGame && var2.f_26407825 != null && var2.f_28396371 != null) {
         int var3 = var0.m_70397643();
         C_42232651 var4 = var2.f_26407825.m_99124674(var0.m_17125344());
         if (var4 instanceof C_40996800 && var4 != var2.f_28396371) {
            if (var3 == 0) {
               var1.lastBusy.put(var4.m_27036738(), var1.ticks);
            } else if (var3 == 1 || var3 == 2) {
               C_88708284 var5 = ((C_40996800)var4).m_92665564(var3);
               C_88708284 var6 = var0.m_10776202();
               if (var5 != null && var6 != null && var5.m_23235460() == var6.m_23235460()) {
                  Integer var7 = var1.newArmour.get(var4.m_27036738());
                  if (var7 != null && var1.ticks - var7 < 60) {
                     LOGGER.info(
                        S.d(
                           "vIj17Fe5xI35wNVn8rs3FzDUzQ06Po1WgfYQ8+9MDLI39UVYG1RBk5fRICwZAC6xTH+iUnEIYmyK/W8ZYET05XJ5oeDUGL07qxqHtWAznBTID+NlUYis9ggN/63EauLZgZ8UkIblGvL5vJLcbgyDjqA9R+gMopIZPXJua8VB/kViTc5bZa9A/moQ",
                           -430757469
                        ),
                        new Object[]{var4.m_98997855(), var3 == 2 ? S.d("fEYBF5LVVw8=", -1772524672) : S.d("tiH+aei2c6yAoA==", -226343853), var1.ticks - var7}
                     );
                  } else if (var6.m_07959487()) {
                     Character var8 = teamOf((C_40996800)var4);
                     if (var8 != null && !var8.equals(var1.ownTeamThisGame(var2))) {
                        Recovered_1e.Gather var9 = var1.gathering.get(var8);
                        if (var9 == null) {
                           var9 = new Recovered_1e.Gather(var1.ticks);
                           var1.gathering.put(var8, var9);
                        }

                        int[] var10 = var9.byPlayer.get(var4.m_27036738());
                        if (var10 == null) {
                           var10 = new int[]{0, 0, var1.ticks};
                           var9.byPlayer.put(var4.m_27036738(), var10);
                           var9.names.put(var4.m_27036738(), var4.m_98997855());
                        }

                        var10[var3 == 2 ? 0 : 1] = 1;
                        var9.items
                           .add(
                              var4.m_98997855()
                                 + (var3 == 2 ? S.d("nQOX6X46id8Yva2N", -1670502824) : S.d("syLcq8mD8Td0cDvP/YE=", -872778298))
                                 + var6.m_26390291()
                           );
                     }
                  }
               } else {
                  var1.newArmour.put(var4.m_27036738(), var1.ticks);
               }
            }
         }
      }
   }

   public static void onCollect(C_70193960 var0) {
      Recovered_1e var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.active() && var1.inGame && var2.f_26407825 != null) {
         C_42232651 var3 = var2.f_26407825.m_99124674(var0.m_19638776());
         if (var3 instanceof C_40996800 && var3 != var2.f_28396371) {
            var1.lastBusy.put(var3.m_27036738(), var1.ticks);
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && var2.f_28396371 != null) {
         this.ticks++;
         this.inGame = var2.f_26407825 != null && Recovered_8.ownBedAlive() != null;
         if (this.inGame) {
            this.ownTeamThisGame(var2);
         }

         if (!this.active()) {
            this.gathering.clear();
         } else {
            Iterator var3 = this.gathering.entrySet().iterator();

            while (var3.hasNext()) {
               Entry var4 = (Entry)var3.next();
               Recovered_1e.Gather var5 = (Recovered_1e.Gather)var4.getValue();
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
                                 + S.d("YsH3v9S9Dgono9endDHQlstoQ0ge5faV2uOSIVcuDYK7Gp/GdKgveVlJbymQfaIzqEZH3VpNoANG5ErwBeslEiiihmR6vYw6", -1392306651)
                                 + (var11 - var10[2])
                                 + S.d("bb0sHVqgnW1YrC0NFaICaNsbgpkucvnLZJ9f+g==", -1876781255)
                           );
                     } else {
                        var6 |= var10[0] != 0;
                        var7 |= var10[1] != 0;
                     }
                  }

                  int[] var12 = this.levelsOf((Character)var4.getKey());
                  String var13 = var6
                     ? S.d("yThJcj7NGP8Sq27MjCHRwybaR/MUMQ==", -438538872) + roman(Math.min(4, var12[0] + 1))
                     : (
                        var7
                           ? S.d("oDI1sjmom5ZPGBd2uQJ3RBzfl4OxdJ5v+ndSwEY1q4g=", 2078365770) + roman(Math.min(2, var12[1] + 1))
                           : S.d("YEvY8c+5Q2IHmGEHCjI=", 566276514)
                     );
                  LOGGER.info(
                     S.d("3nlxVEKu38r/uk4xXFlmj/o4IXMv/m1G7H4dGM7hvJ0ai494KCJ/uJ8W+ghMZRcrRPjbYiisHoOp0BbnMQQR5KEFX6pE5VqfZHphD2Pn", -975724571),
                     new Object[]{
                        fullName((Character)var4.getKey()), var13, this.ownThisGame == null ? S.d("pS4=", 887667953) : fullName(this.ownThisGame), var5.items
                     }
                  );
                  if (var6) {
                     var12[0] = Math.min(4, var12[0] + 1);
                     this.alert((Character)var4.getKey(), S.d("x71KistIhKKNMAXcgt77EcZB4V0aDQ==", 315063278) + roman(var12[0]));
                  } else if (var7) {
                     var12[1] = Math.min(2, var12[1] + 1);
                     this.alert((Character)var4.getKey(), S.d("AnHRs7O7hztnnH9KGZW7d/3t1j8fJ8EymAefaraymBs=", 1246333454) + roman(var12[1]));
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
            S.d("X4H+2uN+MgeFaNEywFjicbsTd39AEwXmOww=", -239775289),
            S.d("i0A=", 1683997618) + var1 + fullName(var1) + S.d("axMuV9QHvAocXAZlf7yDhdV/z/ZVkoLs", 987079899) + var2
         );
      }

      if (this.popupCard.getBoolean()) {
         boolean var3 = this.ownThisGame != null && this.ownThisGame.equals(var1);
         Snowy.instance.getModuleHud().pushCard(fullName(var1) + S.d("pFO+mpmE3n6nvw==", -817227346), var2, var3);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.active()
         && this.inGame
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         if (!var3.isEmpty()) {
            HudElement.draw(var2.f_21497584, var3, HudElement.box(var2.f_21497584, var1.resolution, this, var3));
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
      boolean var4 = S.d("aZuFbCn82NcH/A==", 2116107727).equals(this.style.getString());
      StringBuilder var5 = new StringBuilder(S.d("O6c=", -297548100) + var1 + S.d("YWQmkA==", -70446055) + letter(var1) + S.d("NzH7bw==", 719034706));
      if (var2 > 0) {
         var5.append(var4 ? S.d("4h7B+Ac3EDk=", -89856772) + var2 : S.d("hqCAPp298z5svyHiVxPS3A==", -335887910) + roman(var2));
      }

      if (var3 > 0) {
         var5.append(var4 ? S.d("fk6+Y+66HcU=", 671428164) + var3 : S.d("knZe4HxFPnTk50xk", -1170623745) + roman(var3));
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

   private static Character teamOf(C_40996800 var0) {
      String var1 = Teams.colourOf(Minecraft.m_20213497(), var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static Character ownTeam(Minecraft var0) {
      String var1 = Teams.ownColour(var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static String letter(char var0) {
      switch (var0) {
         case '8':
            return S.d("6fU=", -574287342);
         case '9':
            return S.d("CKA=", -1068559119);
         case 'a':
            return S.d("okQ=", 219175294);
         case 'b':
            return S.d("ag8=", -606752431);
         case 'c':
            return S.d("mg4=", -872800205);
         case 'd':
            return S.d("IHA=", -285456729);
         case 'e':
            return S.d("X4A=", 1213086413);
         case 'f':
            return S.d("tC0=", 91701641);
         default:
            return null;
      }
   }

   private static String fullName(char var0) {
      switch (var0) {
         case '8':
            return S.d("dPG0AmPuWLg=", -1356246773);
         case '9':
            return S.d("3DHGPgNnc3I=", 698186891);
         case 'a':
            return S.d("f6y6VS4Bn9b6lA==", -743368245);
         case 'b':
            return S.d("U0Oh53Hj854=", 915919060);
         case 'c':
            return S.d("IiAHLiak", -1398713981);
         case 'd':
            return S.d("ZIJx8yBmlbc=", 875963868);
         case 'e':
            return S.d("FFF/pyiGUZWABaVh", -1176987456);
         case 'f':
            return S.d("9xcyy1aM2vsHmA==", 1286084684);
         default:
            return S.d("LjQ=", 1070275335);
      }
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("NLA=", 1854933705);
         case 2:
            return S.d("uZzZoA==", 853159840);
         case 3:
            return S.d("gU+YrdXK", -1342596786);
         case 4:
            return S.d("Xn7mFQ==", -792382042);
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
