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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Recovered_1d implements HudElement {
   public static final String CAT = S.d("L6qqhQ+0Ph1uwIjsrNY1FohZ5/v1bPU7", 1221206633);
   private static final String NAME = S.d("S2g0leB4xjVYxKtPu5GLYBg8joLufi/Qncw=", -1087550855);
   private static final int GATHER_TICKS = 12;
   private static final int MAX_PROTECTION = 4;
   private static final int MAX_FEATHER = 2;
   private static final int BOOTS = 1;
   private static final int LEGGINGS = 2;
   private static final Logger LOGGER = LogManager.getLogger(S.d("WnieL890XuSRsA==", -268255003));
   private static Recovered_1d instance;
   private final Property enabled;
   private final Property chatAlerts;
   private final Property popupCard;
   private final Property style;
   private final Property inNametags;
   private final Property nametagPos;
   private static final String TEXT = S.d("o3AAqzYPLhY=", 443366350);
   private static final String ICONS = S.d("2ETXOvtdplxuLA==", 859848727);
   private static final String POS_INLINE = S.d("w0KNm2OuC4Szu+Oc", -1839472484);
   private static final String POS_ABOVE = S.d("+SulogdlGujo9A==", 2023128743);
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
         S.d("27Y1b2GucgIFLmEoXOPDEKcz9qzMN8/v", 1320461492),
         S.d("AA8tYxtEDg+ao6FBjt0=", -252448207),
         true,
         S.d(
            "XjFDFNgtxdUWgrO/AbV4IfE5FGXW+Mrt4yoIKEdxxt8KWN1WWDmc0pMV5ZzTur4ZGJ8kHcpZpWmLe6Ehta7ZKqPzm3SpxuFfBX/nA+/L/heA3uaH0dB170ZMSy584XcyPVGT7vZtlImNVL48",
            -222164316
         )
      );
      this.chatAlerts = var1.get(
         S.d("Dk84Vim0dD4DyWx/Pd8uUgClGkVULK8K", 1373919422),
         S.d("bSsgBW3JrHQbOmlH3Ji5BdfZM6zoPg==", -376902522),
         false,
         S.d("SDNfSIOln+fPiC8lg5pUPz6qxbEwtLnbEUxC8rlFXcd3yOz8L93xA0EnYL0JYP+GNzu1YyVa/xz/UZoby3ya6Q==", 2027558294)
      );
      this.popupCard = var1.get(
         S.d("q7f6cXCyk6oKT+WCIbh/M4ut83Awny+9", -1420505528),
         S.d("avaunzNWoiGJw9uP9RzI57Ij5pY=", 1070966503),
         false,
         S.d("OXUpfpVXCC+p5gjmsmKQ+7j2K3J67crLeBUvAnh6dXIZKXcBXhTZgOgsSbfFuiE7", -36436390)
      );
      this.style = var1.get(
         S.d("0my4BclmN1LrwStMjyZNHDMGE3d1aqfs", 1996999645),
         S.d("YngCY1R04bm8fg==", -41950290),
         S.d("ODIonzL9AVA=", -788446593),
         S.d(
            "ujwUVQV9+NDA5S0eoN/zSd1u+XuScDle6KIFGeX16eOq8uBki4m6U/PkU3A9nsKaDJ72ZG/MMhVSlRO9dVYMASrozpiAF/mn5t6+G4Yo8CwrNnnLTwyL5QfEQ7F3/LwOFtRVuRQjIjwRTuL4clHXaVnTJ/11Ph1MAwvSiBimmDIo5S2ABux02uQZYLPXLmdJ9HbBYUVtCa5PlL8OCH6vo/+7M15FPwGBoCBfrVFE",
            900470309
         ),
         new String[]{S.d("28sU9E3kX+M=", -2023847649), S.d("hXuha840wNN02A==", 1160320174)}
      );
      this.inNametags = var1.get(
         S.d("wsWLlHPcWBG3yXUsu6tzQjLluBmf8xKB", 1481917257),
         S.d("lNTYl9sUh1XI/PVtOeMzTw8337hMrfFokQ2Bc5ilJ23bg97b3qdth+P2+E4=", 964219995),
         true,
         S.d("UiXSDyNawZLEO9dwy8+n1hVDbD0AigHNBGqvud+faisu44rfsniLblFdjB3IMFrQHpMa7S6O+llhVM774B4B8vPT8C7qaEDmPVVR0e0HkT0kvvd9DeUGCabn4Yo=", 933377424)
      );
      this.nametagPos = var1.get(
         S.d("ZAqi+/LKU9UCsg0d45HLYahTT1jZ+HAk", 982586938),
         S.d("4cX4Yr+Uh2t7xmyfwIBJWuIOegmrS7Y0wz7akWJrUIg=", -362909514),
         S.d("SjUWlZBFU+6F+Tpe", -1091342923),
         S.d(
            "Mshkhj9k41gEvSty9tcoHGPGTDTYObyvdLNmo+Lg2oH6bstJDE5+sntXsFFPDqoHEKRqj35CA7FtJPd0r6OYmoOfLZ4G8x0XrHb8Qpix09lRQUIvt5rGLzZvbw1yaOwGASX7eeUx8ZrbuGXjGP2EuxDyDc6D9CxBJzmV+W/TPuR0MFfzCWb/AFKH1hwJtQ==",
            -1910141963
         ),
         new String[]{S.d("KrIffhP1F5U1dRI0", -779880510), S.d("LKIJEHZzK8n++w==", 1362462586)}
      );
      var1.getCategory(S.d("9my194fIn7piRZ3pMPhBbSYfUo3TcHMl", 232659764)).remove(S.d("tOT6R//YZ/Y5vw==", 439970643));
      var1.getCategory(S.d("0/cptU7wKSbHpopqq/zzIjCfY28TE5vF", -1508465446)).remove(S.d("RX2q+vsvg/Kpfg==", 1456391259));
      this.hudX = var1.get(
         S.d("oV5n48MpFFlbWlyTieCdd15H3hbV2GCS", -296831388),
         S.d("aU8fVLvCWz+OEom2K8Alu/1IR2zJAD1/Olyi3w==", 299044840),
         0.02,
         S.d("CCAIoE/6SkNxDxPwfyyOH5oai5/SOG0zgc9/YjzVoya4ddVR/JrdR/DqDc/LbwGoiAYk8sDyIl4TUehP5Tj6SD18Sw/kIZZljOz5dQ==", 210263322),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("yozkth/HZyvTweKV74c/FDKBsEmeEz+d", 1474676811),
         S.d("kHAgYCksziGibiL1Lmqa/koHoUTGtXJcEykz1w==", 1079496165),
         0.3,
         S.d("yrznkktfkJqSMpcpjxFmxe4afweVmJ7MukCe8QrLjqY1XqhEHKJgTDVtUkt9yv/wNNgCTOhHSmAmTU5MD+B0SyyKIDNN66WS", 782788447),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1k.on();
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
      return inNametags() && !S.d("8FgoCuEaZjTc5w==", 1642677829).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("6KANEJJcxeH42g==", 862267833).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(wn var0, List<AboveNametag.Part> var1) {
      Recovered_1d var2 = instance;
      if (var2 != null && var2.active() && var2.inNametags.getBoolean() && var2.inGame) {
         Character var3 = teamOf(var0);
         int[] var4 = var3 == null ? null : var2.levels.get(var3);
         if (var4 != null && var4[0] > 0) {
            var1.add(new AboveNametag.Part(zy.Z, S.d("tyH7qw==", -1349517785) + roman(var4[0])));
         }
      }
   }

   public Property hudXProp() {
      return this.hudX;
   }

   public Property hudYProp() {
      return this.hudY;
   }

   public static void onEquipment(hn var0) {
      Recovered_1d var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.active() && var1.inGame && var2.f != null && var2.h != null) {
         int var3 = var0.c();
         pk var4 = var2.f.a(var0.b());
         if (var4 instanceof wn && var4 != var2.h) {
            if (var3 == 0) {
               var1.lastBusy.put(var4.F(), var1.ticks);
            } else if (var3 == 1 || var3 == 2) {
               zx var5 = ((wn)var4).p(var3);
               zx var6 = var0.a();
               if (var5 != null && var6 != null && var5.b() == var6.b()) {
                  Integer var7 = var1.newArmour.get(var4.F());
                  if (var7 != null && var1.ticks - var7 < 60) {
                     LOGGER.info(
                        S.d(
                           "DJ76eX1NHVlJjItuTInu83fIdN2JllITzIgr84rxwkHt/gNDlti25gL8S6JDYDyqZJT3aECJqZlqkPtczHkcM4tJiDP5KUHuojlTEI0z0/Zn6XwvISdpklv5R9LD5N4ctzZyyRMh44SSO3VNJ6GsufcMIyHsth0e9swIHDKhPAxXXxXRx+DMSjPi",
                           -2059340738
                        ),
                        new Object[]{var4.e_(), var3 == 2 ? S.d("YcWnhyd7ZPk=", 295009453) : S.d("SbcLbsXbprubJg==", 79054627), var1.ticks - var7}
                     );
                  } else if (var6.w()) {
                     Character var8 = teamOf((wn)var4);
                     if (var8 != null && !var8.equals(var1.ownTeamThisGame(var2))) {
                        Recovered_1d.Gather var9 = var1.gathering.get(var8);
                        if (var9 == null) {
                           var9 = new Recovered_1d.Gather(var1.ticks);
                           var1.gathering.put(var8, var9);
                        }

                        int[] var10 = var9.byPlayer.get(var4.F());
                        if (var10 == null) {
                           var10 = new int[]{0, 0, var1.ticks};
                           var9.byPlayer.put(var4.F(), var10);
                           var9.names.put(var4.F(), var4.e_());
                        }

                        var10[var3 == 2 ? 0 : 1] = 1;
                        var9.items.add(var4.e_() + (var3 == 2 ? S.d("C1oV/aPccFkGp0H5", 917475956) : S.d("fbtyR5pbVYvoCurcAus=", 359462050)) + var6.o());
                     }
                  }
               } else {
                  var1.newArmour.put(var4.F(), var1.ticks);
               }
            }
         }
      }
   }

   public static void onCollect(hy var0) {
      Recovered_1d var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.active() && var1.inGame && var2.f != null) {
         pk var3 = var2.f.a(var0.b());
         if (var3 instanceof wn && var3 != var2.h) {
            var1.lastBusy.put(var3.F(), var1.ticks);
         }
      }
   }

   private Character ownTeamThisGame(ave var1) {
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && var2.h != null) {
         this.ticks++;
         this.inGame = var2.f != null && b.ownBedAlive() != null;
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
                                 + S.d("t+RLvWADtmGiNbeFF28WGldfPpoCl47RqZc2Nk1T4mHqCbmebGVotjs/iofRDXVvndAvJ4EcbaaOC399vSDVFvXxy/vrZdu/", -358201899)
                                 + (var11 - var10[2])
                                 + S.d("6/xOOFHeQAqBS4Ud3RkracHXwlJZc8a4ed+S1w==", 530788079)
                           );
                     } else {
                        var6 |= var10[0] != 0;
                        var7 |= var10[1] != 0;
                     }
                  }

                  int[] var12 = this.levelsOf((Character)var4.getKey());
                  String var13 = var6
                     ? S.d("62+JA0LV6pubAbKaXlAzmLHsg51WWQ==", -461852109) + roman(Math.min(4, var12[0] + 1))
                     : (
                        var7
                           ? S.d("tbBBuWzWnJyv5seMwcliukTM/LVnf/72LyoOdHuGJDw=", -327434194) + roman(Math.min(2, var12[1] + 1))
                           : S.d("X7+kN7tB08KS6ZlFwQU=", -1099871912)
                     );
                  LOGGER.info(
                     S.d("z7vahfc1fuJOHAFmuQGt9Uam0K4qzPBN64iG44wHlh+VPzMTU1KjxVSAlUulARI4Or++307OltvZ2W/KKKNkRL9QWA17eYdUVJByfrWe", 63877243),
                     new Object[]{
                        fullName((Character)var4.getKey()), var13, this.ownThisGame == null ? S.d("pLU=", 2073992810) : fullName(this.ownThisGame), var5.items
                     }
                  );
                  if (var6) {
                     var12[0] = Math.min(4, var12[0] + 1);
                     this.alert((Character)var4.getKey(), S.d("1s0Sz77VaTRISzI08zFQkdJ0oPgmvA==", 698716481) + roman(var12[0]));
                  } else if (var7) {
                     var12[1] = Math.min(2, var12[1] + 1);
                     this.alert((Character)var4.getKey(), S.d("grXbskEdovAL/pmqRuXKlaRLqHmZ5L3w0SKz0SWcyuw=", -532155384) + roman(var12[1]));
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
            S.d("ZVuuzfdc6iK+IJQvf8uOcM5SNq6x7kNZAAY=", 1366551154),
            S.d("CdI=", -811285628) + var1 + fullName(var1) + S.d("0ZiD7aClc+1AmaYMOo5LdDlJXFyw7fGR", 1269575014) + var2
         );
      }

      if (this.popupCard.getBoolean()) {
         boolean var3 = this.ownThisGame != null && this.ownThisGame.equals(var1);
         Snowy.instance.getModuleHud().pushCard(fullName(var1) + S.d("XoYsMxp5Wuv0BQ==", 1831299417), var2, var3);
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.active() && this.inGame && var2.h != null && !var2.t.aC && !(var2.m instanceof HudEditor)
         )
       {
         List var3 = this.hudLines(false);
         if (!var3.isEmpty()) {
            HudElement.draw(var2.k, var3, HudElement.box(var2.k, var1.resolution, this, var3));
         }
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      ArrayList var2 = new ArrayList();
      Set var3 = b.eliminatedTeams();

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
      boolean var4 = S.d("GXxwQQGbF+DFqg==", -1570772383).equals(this.style.getString());
      StringBuilder var5 = new StringBuilder(S.d("q7k=", -520707244) + var1 + S.d("EepaHg==", -688316144) + letter(var1) + S.d("KoK+FA==", 1378592512));
      if (var2 > 0) {
         var5.append(var4 ? S.d("rtQKOvl/tS0=", -835898999) + var2 : S.d("JUVQwo7VqKEfQNEmNuooBQ==", -1358570663) + roman(var2));
      }

      if (var3 > 0) {
         var5.append(var4 ? S.d("7qzNXsd2Nxo=", -2068348282) + var3 : S.d("ycnORjXDIm5pO2rt", -794902825) + roman(var3));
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

   private static Character teamOf(wn var0) {
      String var1 = Teams.colourOf(ave.A(), var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static Character ownTeam(ave var0) {
      String var1 = Teams.ownColour(var0);
      return var1 != null && letter(var1.charAt(0)) != null ? var1.charAt(0) : null;
   }

   private static String letter(char var0) {
      switch (var0) {
         case '8':
            return S.d("BQA=", 2116517975);
         case '9':
            return S.d("4j0=", 4967235);
         case 'a':
            return S.d("epE=", -523079652);
         case 'b':
            return S.d("X4A=", -451862832);
         case 'c':
            return S.d("+Vc=", -386780426);
         case 'd':
            return S.d("4vM=", 362855843);
         case 'e':
            return S.d("gZw=", -660124925);
         case 'f':
            return S.d("V6k=", 1105239989);
         default:
            return null;
      }
   }

   private static String fullName(char var0) {
      switch (var0) {
         case '8':
            return S.d("QMxwHAvh0Iw=", -192683704);
         case '9':
            return S.d("S9NXMle7HyY=", 1664206156);
         case 'a':
            return S.d("xaIJ/LUJSs1Nhg==", -476478174);
         case 'b':
            return S.d("Ie6Ht8BU/l0=", 1560930486);
         case 'c':
            return S.d("q8FWplcC", 1827180272);
         case 'd':
            return S.d("8zBLTjWNGW4=", -1594585403);
         case 'e':
            return S.d("cfHYclebgci58P2R", 680559355);
         case 'f':
            return S.d("1XCQODWsT8hyTA==", -1031927840);
         default:
            return S.d("xSk=", 1821607961);
      }
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("++Y=", -329391607);
         case 2:
            return S.d("xR5Gvw==", 64275477);
         case 3:
            return S.d("Igdrl8c4", 928471286);
         case 4:
            return S.d("Ah732w==", -2070280194);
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
