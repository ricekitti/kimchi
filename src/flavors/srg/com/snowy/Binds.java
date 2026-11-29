package com.snowy;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ClickGui;
import com.snowy.gui.GuiOpener;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.script.Script;
import com.snowy.script.ScriptManager;
import com.snowy.util.Conditions;
import com.snowy.util.PhysicalKeys;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3x;
import com.snowy.z.n;
import com.snowy.z.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Binds {
   public static final String CAT = S.d("c0lw8bUGtRf1ZA==", 801562529);
   public static final String CAT_CYCLE = S.d("V4RN3PBwS1KAY2+m3/hzfr1QuobjRw==", -1917403582);
   private final Configuration configuration;
   private final Property clickGui;
   private final Property toggleSound;
   private final Property toggleSoundType;
   private static final String[][] SOUNDS = new String[][]{
      {S.d("BoZQ7GIpswV54A==", 1030910373), S.d("+xHEBWVtfBKOum488leeDCz7OihrU22Q", 1949486468), S.d("a7TIQDSt", -2110170183)},
      {S.d("1v5i+1UCdtN+pA==", -1230878257), S.d("k7npQT3qfCeVMDULJAl25FfSOT8=", -60594771), S.d("CDkx0I0T", -233898486)},
      {S.d("J0tfS/1H", -2129732799), S.d("1mjZvdZ0eHznsYgCqBfvAK0Mz5s=", -14884049), S.d("yVGrRUNy", 960967820)},
      {S.d("v1DJxOoM", -1068168575), S.d("EyyDwS7bJfZFw5qZqs/Wvlgqf1M=", 1545342747), S.d("f6qX9AaV", 2043530470)},
      {S.d("U+B4WOGV", -1486584998), S.d("WMxrjaXupariAG70L2Tg4w==", -1804870819), S.d("Z4HnxK76", -1204867610)},
      {S.d("IXkzkSlVxhw=", -1484623092), S.d("oF/J/uuEaNZV6prfhcvyyHdw", -831557435), S.d("iXuunG/W", -709013837)},
      {S.d("CAORPCumTfc=", 1985287824), S.d("Ncyz59lX6GnAmLOhVfXHmyzN", 1049573518), S.d("ehpOCrAY", -2135281133)},
      {S.d("6BMyfQCy", -718624022), S.d("mzirCca12pZ4gZUA4PaKlERPpFc2sUdXTBtz2PLVIZmUlIUKG8n3p5aq", -982786313), S.d("LqdTI5BD", 160271100)},
      {S.d("hPmzRrSUTCM=", -1755055001), S.d("iJJPn7tXUZ1KjsyAl/Fpdb5mG6maSw8XumFbGNvVi4w=", 357107891), S.d("S1LJYPu5", 1878862035)}
   };
   private final Property antiPearl;
   private final Property overlay;
   private final Property renderDistance;
   private final Property rejoin;
   private final Property voidResources;
   private final Property timerWaterBeacon;
   private final Property blockCheck;
   private final Property bedWars;
   private final Property partyDodge;
   private final Property rankBegger;
   private final Property velocity;
   private final Property autoBuffer;
   private final Property displace;
   private final Property fisherMan;
   private final Property clutchAssist;
   private final Property fastMine;
   private final Property bedNuker;
   private final Property aimAssist;
   private final Property autoClicker;
   private final Property autoBlock;
   private final Property stasis;
   private final Property fly;
   private final Property veloBuffer;
   private final Property autoChest;
   private final Property invManager;
   private final Property trajectories;
   private final Property buildLimit;
   private final Property packetLossDetect;
   private final Property blockIn;
   private final Property replayRat;
   private final Property bedDefender;
   private final Property nickHider;
   private final Property statusTracker;
   private final Property autoLeave;
   private final Property aimbot;
   private final Property rodAimbot;
   private final Property anticheat;
   private final Property antiInvis;
   private static boolean swallowNextGuiKey;
   private final List<Binds.Toggle> toggles = new ArrayList<>();
   private final List<Binds.Extra> extras = new ArrayList<>();
   private final Map<String, Property> extraKeys = new HashMap<>();
   private final Map<Mod, Property> modKeys = new HashMap<>();
   private final Map<String, Property> multiKeys = new HashMap<>();
   private final Set<String> heldMulti = new HashSet<>();
   private final Map<Property, Property> cycleKeys = new LinkedHashMap<>();
   private final Map<Property, Property> cycleOpts = new HashMap<>();
   private boolean cyclesLoaded;
   private final boolean[] mouseWas = new boolean[16];
   private final boolean[] keyWas = new boolean[256];
   private static final long DOUBLE_TAP_MS = 300L;
   private final Map<Integer, Long> lastPress = new HashMap<>();
   private boolean doubleNow;

   Binds(Configuration var1) {
      this.configuration = var1;
      this.clickGui = var1.get(
         S.d("6QTuO8OM4IBv3w==", -969431575),
         S.d("Ggb7FrB5Udmf+asz5H6p6w==", 1849527093),
         0,
         S.d("BESgHS4U3N2mb93xRef/EkGGIwAbpDVpJP9kKoL92+FR9vE9T/Hsaav0uUkgremsm+XTrHNniVQbk51c", 613184698)
      );
      this.clickGui.global = true;
      this.toggleSound = var1.get(
         S.d("u/GSXQzEYJfguA==", -910725605),
         S.d("15DFXvSNfBZsxFCmwaG7LrulT7rafivl", -162753127),
         false,
         S.d("0iDpBa+pzRkILuiVMEyS2Iq8JSqdag9mh1JFQjwLf2DoF+VJgCDuoK75mqFDSrBbmO/gu03fA3+aXQFChe7eWn6UqeYkUtmZlgg=", 1984798196)
      );
      String[] var2 = new String[SOUNDS.length];

      for (int var3 = 0; var3 < SOUNDS.length; var3++) {
         var2[var3] = SOUNDS[var3][0];
      }

      this.toggleSoundType = var1.get(
         S.d("rvoOXWr99huocA==", -738436173),
         S.d("2XI01spUgqjFAVekiPJbN/XkQDVb4KUM0853ISM4pZMl6A==", -436095549),
         S.d("wqovuu6dMAKLHw==", 1502238298),
         S.d("BnAiggwxnyjtDaD1H5dwjGNCbuMbgHvlu0eS0MrwvWuDpg==", -1606593879),
         var2
      );
      this.antiPearl = var1.get(
         S.d("e6oH36ZnpYcCWw==", -1053252804),
         S.d("bfeqtEh+PFBng0l5dU7PsJ3r", 1782160445),
         0,
         S.d("bZVEuUYrKfyu5AK8UMOyNQ+y4gv3OxdTqkK6jgWDx7ovtGgI", -1483603372)
      );
      this.overlay = var1.get(
         S.d("aPF1faZWXcibwg==", 182825362),
         S.d("Xl8VabqLhjU09AMRYs4=", 1604459457),
         0,
         S.d("E95GnW2BRB834EON6tqhnin3B+JLJEInHuLcC8mJRkQA+4OA5J9EIAf2rslVXiJWzLQMetenJ0Y8/4fcSPvVs9FG", 1579645321)
      );
      this.renderDistance = var1.get(
         S.d("8z9YbwRx4iM74Q==", 311481638),
         S.d("8xWBEkios1Ckhw9wa8irXpL5+bpbzbljlK+zHOpjIx6+ohx/HSNh6OGl21w=", -1368368804),
         0,
         S.d("IxnOVoBK0tIaVFSxV5qx9yQTk5B/VAKDWDWFLx0tMITXH80Jy3thUi6MaRVoWyX1Hr67UHZHuRQg0o4Beqc=", -598088890)
      );
      this.rejoin = var1.get(
         S.d("hYaUg/8j59cWpQ==", -1759931762),
         S.d("LMqtUovKgy50Wkcx", -246168074),
         0,
         S.d("jOtI9eo3/oAVHbd+7VfV59ccpBzL+/0xFr4WDkZwWERzQvqhtERdqWHzfxI+/Q==", -980545119)
      );
      this.voidResources = var1.get(
         S.d("k8nt6HGqyC7qdQ==", 2077253530),
         S.d("vCjXLSeq8se9c2gZs2BlOaMGR5tnrISR34/0uw==", -1031841475),
         0,
         S.d(
            "mjLkpFtuczS+AKt4ZyvCnYzxV9ydEBQoYVzgYKG0FKLZCkfuBcxP67z3ZzZfvVXroyclKsEEDD+a4azI2i7x1uQ3+IILm89Ij6H0tB6BTRB/9uHl9ABwsU1N0GJoj4V7hgyEsA==",
            405941960
         )
      );
      this.timerWaterBeacon = var1.get(
         S.d("c15D0yY871+khA==", -1792704079),
         S.d("OoiuW5IJNxCzs5ITJVv27m5l62b4VpYwhqR90QemxwlRN/Tn", 202188747),
         0,
         S.d("owTgYR57oAmgbXXGieNfvXwnlBg1T6sIdxkb+u4qimX1NvoDC8eNj8rrt3lcdXfO3M695JN9", 2033584885)
      );
      this.blockCheck = var1.get(
         S.d("5oYvnbIeQbknpw==", -1557457645),
         S.d("ixE/teRgy9UliuOyVPAVUg+AQONBgg==", 175116180),
         0,
         S.d("YIwpNK65rK0QhQ+Jbn0DzHBDlpJSuHQYLCjIg7Qki0GkYgNX3jN7hQ==", 923242716)
      );
      this.bedWars = var1.get(
         S.d("Ja49v51ST34cdw==", -1416212183),
         S.d("bl8vSTDJjBxlOBIRQ0dJyQ==", -2060064879),
         0,
         S.d("7+vUbHxqKN8tU5TYFlgIDiCOCHKN5IfnIa4y1NOxm7qlwg==", 576138063)
      );
      this.partyDodge = var1.get(
         S.d("LQahNy7ocTuOqw==", -1313943115),
         S.d("g6lYZRCiXTtsnZ8d43XPMe40x2ZAkw==", -1255618497),
         0,
         S.d("04fxkkPpVowbTiNvQQxAwMI5C9kSzuZ4qbA2qxO0JYc7/qoqKkhZIA==", 796968278)
      );
      this.rankBegger = var1.get(
         S.d("k3Q/ToW4Sw9xyQ==", -247166362),
         S.d("X2/9Q5uJP+sm4sjS8JHqpDaSRD2uZg==", -88346022),
         0,
         S.d("nIhHwYDm0fV4HVRTNstsihbToRttWCR2tVe23NvtncmfBVxnTiGqsA==", -723414853)
      );
      var1.getCategory(S.d("STc39264XZoTpA==", 1281597988)).remove(S.d("mAL8x8Q5eI22l/MqSElGl4Xp1ruWg7Uw", 79435682));
      var1.getCategory(S.d("JchhOaYh5iTqNg==", 928447072)).remove(S.d("ojneP2rIlyz7BAjz4GxqPKI6FytOLzbAlOU6iw==", -232698212));
      var1.getCategory(S.d("mSbkvjyvwgvTKA==", -1368335363)).remove(S.d("ZAvpbr5nORc/4MONQlCMdiF0L+xaii9U", 1346280212));
      var1.getCategory(S.d("QsHIopBRMcI/9w==", 238817947)).remove(S.d("c9P6z9YCPMYG6SfXEvkpviJx5UJ3ar4MzrsttmLWXMkGsRTGMm0=", 1908161285));
      var1.getCategory(S.d("Ci0S2NOETYQ11A==", -645851656)).remove(S.d("fWA4Xu1f8mvbhGA0HSWBqIMHngRNBA==", -1050648999));
      var1.getCategory(S.d("KG04IF6e5UULrg==", 1940164124)).remove(S.d("B5a8tBw2ETflwvLj8Rx4tY+TYHLI5LjyOteWStB2v99lnyZ6", 1059990560));
      var1.getCategory(S.d("zdY+sDcwDklpkw==", -1423872936)).remove(S.d("BYaxOlNDm3/Nl9k7GFM=", 1408192798));
      var1.getCategory(S.d("TAIMDhBSfkF5oA==", -1543303590)).remove(S.d("k/AXFF8aytV7A0ubrtwdxNKT0TyC+PgMZp+aSQ==", 254588735));
      Property var4 = var1.getCategory(S.d("LpfPpb5C5MLjrg==", -1364699686)).remove(S.d("Y7iByuiE/M7O9X4vKPcKt1/C7Svyczmzbxqjhqlb", 850948582));
      this.velocity = var1.get(
         S.d("YrHwiRps+yKm7w==", 14759598),
         S.d("NIx8IaeTpaCjNTm/54C3pQ==", -1607020221),
         var4 != null ? var4.getInt(0) : 0,
         S.d("HavNM5RZNxd8G/K2wfSdO+GgJUSzcGC91laKoWeWf+zlIw==", 950453837)
      );
      this.autoBuffer = var1.get(
         S.d("Uirfjx2JFc2WXg==", 1144291082),
         S.d("5q05i8AQZ9qq1vD74RmNKGhHV+ypcg==", -987716860),
         0,
         S.d("0nM99uAcwksddJJQjZwHVhCzkmn3xlB15K5izrqxviQkKzKlD/C4xg==", 1574146369)
      );
      this.displace = var1.get(
         S.d("ux9ETRSkkfeG8A==", -223320472),
         S.d("qQLzIcXv/Je/7PKkaCQ/nw==", -530566143),
         0,
         S.d("uJshnOh/bvm1iBO8N0fLeI2zi3HODWfqyd4I0w3WjkYMxg==", 734533071)
      );
      this.fisherMan = var1.get(
         S.d("49DKJnQOdaGkbw==", 841480546),
         S.d("iaDaVFWTAF7kl42vt7B/7/hh", -1798376233),
         0,
         S.d("M44IsMhJN3X0vQqYEVsAsBOa81bzHwu7cZEYjr744IxFHmXC", 1183094497)
      );
      var1.getCategory(S.d("pzCAkqCNPjnpaQ==", 2040598845)).remove(S.d("gM0pM72KYpYu46vlxzEV5A==", -1985615350));
      var1.getCategory(S.d("3tRtdjHOTIVYMQ==", 44180630)).remove(S.d("4mzTh1tmFd8UysG2OBpiltanD3w=", 1928862245));
      var1.getCategory(S.d("hNRec5n2oDx6IA==", -1652994132)).remove(S.d("sLANz6la2mg3JsbwY/ZMrOZ+kU0=", 68461371));
      this.clutchAssist = var1.get(
         S.d("srAmaHcGtb1mAw==", 1349422210),
         S.d("lYORf6uutDhr0irm1BGmao3KSYJpbhP+TQY=", -433482064),
         0,
         S.d("668HGkgUdK6ViViaq9GGpOzZP+RfJYe43oscWQC13H7RebvFPWSZ5GN4L3k=", -1071722661)
      );
      this.fastMine = var1.get(
         S.d("ziRl5wFuGkDlCQ==", 391477308),
         S.d("1WzCslzVUZQ6eHik/0cktNUp", -1653375955),
         0,
         S.d("HCHHnsDtMR9vACpfjSXQougNFbyy2LvfpyKwlI173w13TorJ", -1009622510)
      );
      this.bedNuker = var1.get(
         S.d("0HIFJ17ZHsYo7w==", 191128932),
         S.d("e2lCoU0vFFwKj+GKOSac2nQK", -112354955),
         0,
         S.d("J7DwNj5/7OmTlX3w3JaIY/zu44Q64+43QtsCKcLED072S+oh", -1912026639)
      );
      this.aimAssist = var1.get(
         S.d("JzqDvGioYZfY9A==", -348322551),
         S.d("k5apq2QpIBEOr90dcDhVu72SEtg=", 1105726441),
         0,
         S.d("McqemBXox2M/5E4dVOHKWvvQowAaLIMWvC3GgKOmiwbXMCr55P0=", -1719134052)
      );
      this.autoClicker = var1.get(
         S.d("t4YAyhGP8nlMkA==", 780332615),
         S.d("8suHqY93Wa1lk/lc/x8VSCMWJY/vZst5", -1939712439),
         0,
         S.d("C/SG0v3WzqdUaA+5haLAKHsF1WMGt5l6Qyqmc6uPTsLOV+uD2yWPuxVC", 120807309)
      );
      this.autoBlock = var1.get(
         S.d("DdosQTyUeYgM8Q==", -961443050),
         S.d("0ek4YlDInuMVxxI/FHbIpxUF/Uw=", 1760362585),
         0,
         S.d("z80rruvcWkGBUJzT62xzgJL5v4m9P7Vf4EQ5yjzgSg8R4+elIrQ=", -1854472833)
      );
      this.stasis = var1.get(
         S.d("ktWiZDkr5XNtCg==", 878837798), S.d("kA6gH6ILuJTrycwg", -230625641), 0, S.d("DtLlabRx8RhCbQOF0BgL9G7DzaGTB5WHaKnhzQ+x", 277702613)
      );
      this.fly = var1.get(S.d("xeo/293Ut/E+mQ==", -2053135725), S.d("/KwtPYvh", -2147432272), 0, S.d("7FwKaMbyJuTjEY+biR/kVmBOqACd/Mah", 1672983563));
      this.veloBuffer = var1.get(
         S.d("2R0tlCy4QYemdQ==", 2316291),
         S.d("dKKLGwjxP4vtFqZ1vz92qXW/h5eCyA==", -2145235666),
         0,
         S.d("D/x4B4FtMHVx8hDdqn3QygQR4PTTjAH3+0FiMOoQT/3gbeWM5o5gWA==", -2087447932)
      );
      this.autoChest = var1.get(
         S.d("EK5cASjX0YMzCA==", 1058870456),
         S.d("5NXMQDxlgf43SUxqCvBAkprmHEI=", 1612212249),
         0,
         S.d("yFHBysZYSsmpfxo5ji6tvXjUCKTy0vK9RnyN/qLY3wuQIJFZMTQ=", -607143813)
      );
      this.invManager = var1.get(
         S.d("oOCm2cPN4dUETw==", -1520273464),
         S.d("RXRKJ6Pc/aZlVi/FgkJmYNZPSh3pVg==", 368514467),
         0,
         S.d("LYqsMn7Z7iKyjDzWxg7iFsUNpPkYUVPDZLu4OXLAxy4nepcGA5aO+A==", -238887731)
      );
      this.trajectories = var1.get(
         S.d("1q2nHitUMfkFtg==", -54026448),
         S.d("GFNUg7BvSCfff1CqPKwsJWwfdpDfRWvx", 889506089),
         0,
         S.d("fbfsSpAc3XuXjqFfSYzeB99b4KY8yyohA/6T1DNGOyRDp13asY65Yyx5", 21355827)
      );
      this.buildLimit = var1.get(
         S.d("5ZsXCXIXkRxMwQ==", 428504876),
         S.d("4YTuVAPs7OGF/t2hzlKDjwwOvLlBxw==", 929514447),
         0,
         S.d("8EcuwmekGJZd6/112cKVatgwUel/sGa4+HJfIkI6VOJ0RinhLfZFtg==", -1542247737)
      );
      this.packetLossDetect = var1.get(
         S.d("1ltBA95v3TWW6w==", -1809039596),
         S.d("BOhhCKo8o2HhSt+HP4zqB7VuZdH+MItsHZg7q4cbNC/y4z5w", 1284168874),
         0,
         S.d("CQ8+69347BqyZFgomqekmQEaJHH7qrL6eJkLR27IRFcnPnRvB9pWcWhc6vH/nBfgpMuKXp0a", -1302218456)
      );
      this.blockIn = var1.get(
         S.d("wasBWZ4uS7JkpA==", -313357199),
         S.d("hMeIA+zkgR6xYxdcwdCpsA==", -1942314402),
         0,
         S.d("7neP5S3nuOsUmotd8lem81ip8G6dmCKRofcJuTJzCajt/uyTvcbT10jzCoIY5AiTIMs=", -865342343)
      );
      var1.get(
         S.d("KMxKApWi4mBw4w==", 1073065763),
         S.d("haHinb0KRcmZvBc2RRP6Z+zCplM/k+qho8fzrrER", 591720722),
         true,
         S.d("I2nAYcHA026RF4A2xsNFXOChuFjhNR+Hv3/J/3JzFaDN9GDi9+frIAS56PeI+XwiPreBdOtTF65nSobVhigPMT97pYzqOxABE8jzLbE7ouZE/biw", -1677744651)
      );
      this.replayRat = var1.get(
         S.d("VYbmzeITycrNPA==", 517576222),
         S.d("8Fhg/LKA1BSpPHfd6mKEVCJguT8=", 254592956),
         0,
         S.d("gDIsCYdVHxdIf2imT/rY7ok1c59CZy8/RajbaSOx9XStaEkxUwA=", -1506657942)
      );
      this.bedDefender = var1.get(
         S.d("ay7hZ/Xi8vR9Bg==", 1221863218),
         S.d("te67DqHyuZtNUfKVZ3V8L1bXIWRouO6/", 579470656),
         0,
         S.d("tVCjODVWId2AWwyEnEZyYpRMgKOw9+3BaCYZUjImmcT9/qgepeCJnAJ1", 1783412813)
      );
      this.nickHider = var1.get(
         S.d("C0Z2eAqZPW1DEQ==", -2132384256),
         S.d("EdZq6FuTiqXqe51lofU+OuWbDBg=", -1139896638),
         0,
         S.d("6Du5nzHMotHse4fAck/nPbslwmC+1/SurkhN28E01NlHsWrpanY=", -749062462)
      );
      this.statusTracker = var1.get(
         S.d("ep/ODMlCYnVhJQ==", -1419592941),
         S.d("OGoQ2Y62ijRwzVnkoR1YpmdPsBTu3uinWzY+GQ==", -306346922),
         0,
         S.d("HJY8B68B1G9/GhGYlc07CpqHUzMFH/wuFrnCDM+aTnap5LyeOJ9C/MofzO0/ZA==", -467433522)
      );
      this.autoLeave = var1.get(
         S.d("mUGaeLY7oIc+pA==", -688501996),
         S.d("oYaGypnKfMMdZNXlkg8RVYtII0s=", 391517418),
         0,
         S.d("/B4UWTdjjlp7CXjNMjvtxp6RgQeMMy1G239sOvm/np8VOjm3sIY=", -1973109922)
      );
      this.aimbot = var1.get(
         S.d("1symvaILB9DzuQ==", 33064284), S.d("rZRtI0s2EPG5d0va", 2097424838), 0, S.d("v+zIExFN7O9w1aDTo6O0M9OZ7emmoJr1LyyyYLD5", 1668723547)
      );
      this.rodAimbot = var1.get(
         S.d("dGGpMj+hPjnDCQ==", 2067475245),
         S.d("o6o/VGhJrzk8VK7YKO5YBGpI7Vc=", 336509428),
         0,
         S.d("eFeeCma1hNrFDmIsI+lF7VB0nt4VsPoB6J7Gaq2GWDMcCysPcEE=", 2115783261)
      );
      var1.getCategory(S.d("XLFa+z2yhkEiBA==", -2058803496)).remove(S.d("07jQ/VmBJ5lSgqsTCcFdBKDUdl1XQ5p4iNk=", -692808722));
      var1.getCategory(S.d("qmpwfvGM1TBwYQ==", -1301060218)).remove(S.d("QN4hpg/W9tWps3IaGa++gXqsGfBw1sCkjDK07mK5aOefRt8EFesmhQ==", 222672490));
      this.anticheat = var1.get(
         S.d("1Pv45RELHo5N4w==", -794723003),
         S.d("1OLYmKcND7r5FYoLkbnLCa4J", -2134181864),
         0,
         S.d("E0mhUV/Sb2ksRgOA//62+4CHCl5V4cdpLsszPFGqVlboYNoO", 902602123)
      );
      this.antiInvis = var1.get(
         S.d("UmgPqoWw1InqpA==", -1385719593),
         S.d("9nuw8DkoduoKycOLCyoSjKL1Eoc=", -650985286),
         0,
         S.d("coK4VO/DC4Cn2OU1TemoUl9vB3KcN6xqOTALz1BbMGhrGz+UiAE=", -173298205)
      );
      var1.getCategory(S.d("AbVxeTezXIb/EA==", 799535977)).remove(S.d("LGkmOXcl43kJNYlKtU0pssDNJ/n+Bn7NIbuzdCogsrvNf27G", 812904068));
   }

   /** Current assigned keys, including the persistent Click GUI key. */
   public Map<String, Integer> activeBinds() {
      Map<String, Integer> result = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);
      for (java.lang.reflect.Field field : Binds.class.getDeclaredFields()) {
         if (field.getType() != Property.class) continue;
         try {
            field.setAccessible(true);
            Property prop = (Property) field.get(this);
            if (prop != null && prop.getType() == Property.Type.INTEGER && (prop.getInt() != 0 || field.getName().equals("clickGui"))) {
               String label = field.getName().replaceAll("([a-z])([A-Z])", "$1 $2");
               if (field.getName().equals("clickGui")) label = "Click GUI (global)";
               result.put(label, prop.getInt());
            }
         } catch (IllegalAccessException ignored) { }
      }
      for (Map.Entry<Mod, Property> entry : this.modKeys.entrySet()) {
         if (entry.getValue().getInt() != 0) result.put(entry.getKey().name, entry.getValue().getInt());
      }
      for (Map.Entry<String, Property> entry : this.extraKeys.entrySet()) {
         if (entry.getValue().getInt() != 0) result.put(entry.getKey(), entry.getValue().getInt());
      }
      for (Map.Entry<Property, Property> entry : this.cycleKeys.entrySet()) {
         if (entry.getValue().getInt() != 0) result.put("Cycle " + cycleName(entry.getKey()), entry.getValue().getInt());
      }
      return result;
   }

   public Property clickGui() {
      return this.clickGui;
   }

   public Property antiPearl() {
      return this.antiPearl;
   }

   public Property overlay() {
      return this.overlay;
   }

   public Property renderDistance() {
      return this.renderDistance;
   }

   public Property rejoin() {
      return this.rejoin;
   }

   public Property voidResources() {
      return this.voidResources;
   }

   public Property timerWaterBeacon() {
      return this.timerWaterBeacon;
   }

   public Property bedWars() {
      return this.bedWars;
   }

   public Property blockCheck() {
      return this.blockCheck;
   }

   public Property partyDodge() {
      return this.partyDodge;
   }

   public Property rankBegger() {
      return this.rankBegger;
   }

   public Property velocity() {
      return this.velocity;
   }

   public Property autoBuffer() {
      return this.autoBuffer;
   }

   public Property displace() {
      return this.displace;
   }

   public Property fisherMan() {
      return this.fisherMan;
   }

   public Property antiInvis() {
      return this.antiInvis;
   }

   public Property anticheat() {
      return this.anticheat;
   }

   public Property aimbot() {
      return this.aimbot;
   }

   public Property rodAimbot() {
      return this.rodAimbot;
   }

   public Property packetLossDetect() {
      return this.packetLossDetect;
   }

   public Property blockIn() {
      return this.blockIn;
   }

   public Property replayRat() {
      return this.replayRat;
   }

   public Property bedDefender() {
      return this.bedDefender;
   }

   public Property nickHider() {
      return this.nickHider;
   }

   public Property statusTracker() {
      return this.statusTracker;
   }

   public Property autoLeave() {
      return this.autoLeave;
   }

   public Property buildLimit() {
      return this.buildLimit;
   }

   public Property trajectories() {
      return this.trajectories;
   }

   public Property autoChest() {
      return this.autoChest;
   }

   public Property invManager() {
      return this.invManager;
   }

   public Property veloBuffer() {
      return this.veloBuffer;
   }

   public Property stasis() {
      return this.stasis;
   }

   public Property fly() {
      return this.fly;
   }

   public Property bedNuker() {
      return this.bedNuker;
   }

   public Property aimAssist() {
      return this.aimAssist;
   }

   public Property autoClicker() {
      return this.autoClicker;
   }

   public Property autoBlock() {
      return this.autoBlock;
   }

   public Property fastMine() {
      return this.fastMine;
   }

   public Property clutchAssist() {
      return this.clutchAssist;
   }

   public static void swallowNextGuiKey() {
      swallowNextGuiKey = true;
   }

   public Property extraKey(String var1) {
      Property var2 = this.extraKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(S.d("kcXgUCCAbY5n0w==", -1831788921), var1, 0, S.d("uSBtOiRpsLAyDftb8bTCHQ==", -459303945) + var1 + S.d("qX0=", -1398629093));
         this.extraKeys.put(var1, var2);
      }

      return var2;
   }

   private void registerExtra(String var1, Property var2) {
      Binds.Extra var3 = new Binds.Extra(var1, var2, this.extraKey(var1));
      this.extras.add(var3);
      this.addSimple(var3.key, var2);
   }

   private void addToggles() {
      final Snowy var1 = Snowy.instance;
      this.toggles.add(new Binds.Toggle(this.configuration, this.antiPearl) {
         @Override
         boolean isOn() {
            return var1.getAntiPearlConfig().enabled();
         }

         @Override
         void set(boolean var1x) {
            Binds.setAntiPearl(var1.getAntiPearlConfig(), var1.getAntiPearlHandler(), var1x);
         }
      });
      this.toggles.add(new Binds.Toggle(this.configuration, this.overlay) {
         @Override
         boolean isOn() {
            return var1.getOverlayManager().isOverlayVisible();
         }

         @Override
         void set(boolean var1x) {
            if (var1x != this.isOn()) {
               var1.getOverlayManager().toggleOverlayVisible();
            }
         }
      });
      this.toggles.add(new Binds.Toggle(this.configuration, this.renderDistance) {
         @Override
         boolean isOn() {
            return var1.getEntityDistanceConfig().getEnabledProp().getBoolean();
         }

         @Override
         void set(boolean var1x) {
            var1.getEntityDistanceConfig().getEnabledProp().set(var1x);
            var1.getEntityDistanceConfig().sync();
         }
      });
      this.addSimple(this.velocity, var1.getVelocity().enabledProp());
      this.addSimple(this.autoBuffer, var1.getAutoBuffer().enabledProp());
      this.addSimple(this.displace, var1.getDisplace().enabledProp());
      this.addSimple(this.fisherMan, var1.getFisherMan().enabledProp());
      this.addSimple(this.clutchAssist, var1.getClutchAssist().enabledProp());
      this.addSimple(this.fastMine, var1.getFastMine().enabledProp());
      this.addSimple(this.bedNuker, var1.getBedNuker().enabledProp());
      this.addSimple(this.aimAssist, var1.getAimAssist().enabledProp());
      this.addSimple(this.autoClicker, var1.getAutoClicker().enabledProp());
      this.addSimple(this.autoBlock, var1.getAutoBlock().enabledProp());
      this.addSimple(this.stasis, var1.getStasis().enabledProp());
      this.addSimple(this.veloBuffer, var1.getVeloBuffer().enabledProp());
      this.addSimple(this.autoChest, var1.getAutoChest().enabledProp());
      this.addSimple(this.invManager, var1.getInvManager().enabledProp());
      this.addSimple(this.trajectories, var1.getTrajectories().enabledProp());
      this.addSimple(this.buildLimit, var1.getBuildLimit().enabledProp());
      this.addSimple(this.packetLossDetect, var1.getPacketLossDetect().enabledProp());
      this.addSimple(this.blockIn, var1.getBlockIn().enabledProp());
      this.addSimple(this.replayRat, var1.getReplayRat().enabledProp());
      this.addSimple(this.bedDefender, var1.getBedDefender().enabledProp());
      this.addSimple(this.nickHider, var1.getNickHider().enabledProp());
      this.addSimple(this.statusTracker, var1.getStatusTracker().enabledProp());
      this.addSimple(this.autoLeave, var1.getAutoLeave().enabledProp());
      this.addSimple(this.aimbot, var1.getAimbot().enabledProp());
      this.addSimple(this.rodAimbot, var1.getRodAimbot().enabledProp());
      this.addSimple(this.anticheat, var1.getAnticheat().enabledProp());
      this.addSimple(this.antiInvis, var1.getAntiInvis().enabledProp());
      this.addSimple(this.rankBegger, var1.getRankBegger().enabledProp());
      this.addSimple(this.partyDodge, var1.getPartyDodge().enabledProp());
      this.addSimple(this.blockCheck, var1.getBlockCheck().enabledProp());
      this.addSimple(this.bedWars, Recovered_1i.master(this.configuration));
      this.addSimple(this.timerWaterBeacon, var1.getTimerWaterBeacon().enabledProp());
      this.registerExtra(S.d("bwnzEZqss74KwRJoX9ARXKMEEmk=", -1506530287), var1.getGhostHand().enabledProp());
      this.registerExtra(S.d("mhVCQsUQsQf1ggQnq1CGevmM", -1828652424), var1.getModuleHud().listEnabledProp());
      this.registerExtra(S.d("yaDqr6SsHCsfyuLtl4cspnxOMnfL2nSW9L0=", 1609915750), var1.getModuleHud().noticesEnabledProp());
      this.registerExtra(S.d("jKOhqY40WjPq9cHo", -1202125807), var1.getBedESP().enabledProp());
      this.registerExtra(S.d("UBEMHmyv1i8K9gjQv5ynp7q4Nck=", 903474429), var1.getPotionHud().enabledProp());
      this.registerExtra(S.d("6llxGijZHXoyCBAX53MW0DRP", 1867346521), var1.getTabStats().enabledProp());
      this.registerExtra(S.d("NAvxBjNN/gwQDQ==", 2008033500), var1.getOpsec().enabledProp());
      this.registerExtra(S.d("VQbnljQpH1xxCPQS3xhJ1gOLQCws636CgHo=", -1853497772), var1.getLunarSpoofer().enabledProp());
      this.registerExtra(S.d("lZ7eVShT/AE=", -1526530064), var1.getCosmetics().haloProp());
      this.registerExtra(S.d("T6xUG483EZ2wZlR6cPyP519OKfaesQ==", 310711740), var1.getCosmetics().wingsProp());
      this.registerExtra(S.d("qatYjXIkLJvmkT2pUbcGbg==", 1915475733), var1.getCosmetics().earsProp());
      this.registerExtra(S.d("Xhg01ICX", -1198049811), var1.getCosmetics().petProp());
      this.registerExtra(S.d("NcFHsRIejPY=", -100572076), var1.getCosmetics().capeProp());
      this.registerExtra(S.d("8dYCQXY41u05eIjC2/uuz3XMw8cdrivUG/qiOfM1", -1616652807), var1.getServerRotation().enabledProp());

      for (Mod var3 : Mods.all()) {
         if (!var3.isPart()) {
            this.addSimple(this.keyOf(var3), var3.enabledProp());
         }
      }
   }

   public Property keyOf(Mod var1) {
      Property var2 = this.modKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(S.d("wbI7mt2oH/xWow==", 1393284238), var1.name, 0, S.d("55Yr6t+I7kAKyyFUlDk2ZQ==", -159251833) + var1.name + S.d("X58=", 1529679145));
         this.modKeys.put(var1, var2);
      }

      return var2;
   }

   private Property multiKeyOf(String module) {
      Property result = this.multiKeys.get(module);
      if (result == null) {
         result = this.configuration.get("Multi Binds", module, new String[0], "Additional regular and hold binds for " + module);
         this.multiKeys.put(module, result);
      }
      return result;
   }

   public String[] multiBindings(String module) {
      return this.multiKeyOf(module).getStringList();
   }

   public void migrateBinding(String module, Property old) {
      if (old == null || old.getInt() == 0) return;
      int code = old.getInt();
      Property hold = this.holdOf(old);
      String entry = code + ":" + (hold != null && hold.getBoolean() ? "H" : "T");
      List<String> entries = new ArrayList<>(Arrays.asList(this.multiBindings(module)));
      boolean exists = false;
      for (String value : entries) if (value.startsWith(code + ":")) exists = true;
      if (!exists) entries.add(entry);
      this.multiKeyOf(module).set(entries.toArray(new String[0]));
      old.set(0);
      this.configuration.save();
   }

   public boolean toggleMultiBinding(String module, int code, boolean hold, Property old) {
      this.migrateBinding(module, old);
      List<String> entries = new ArrayList<>(Arrays.asList(this.multiBindings(module)));
      boolean removed = entries.removeIf(value -> value.startsWith(code + ":"));
      if (!removed) entries.add(code + ":" + (hold ? "H" : "T"));
      this.multiKeyOf(module).set(entries.toArray(new String[0]));
      this.configuration.save();
      return !removed;
   }

   public void clearMultiBindings(String module, Property old) {
      if (old != null) old.set(0);
      this.multiKeyOf(module).set(new String[0]);
      this.configuration.save();
   }

   private void pressMulti(int code) {
      for (String module : ClickGui.boundModuleNames()) {
         for (String entry : this.multiBindings(module)) {
            String[] parts = entry.split(":", 2);
            if (parts.length != 2) continue;
            try {
               if (Integer.parseInt(parts[0]) != code) continue;
            } catch (NumberFormatException ignored) { continue; }
            if (parts[1].equals("H")) {
               this.heldMulti.add(module + ":" + code);
               ClickGui.boundSet(module, true);
            } else ClickGui.boundToggle(module);
         }
      }
   }

   private void releaseMulti(int code) {
      for (String module : ClickGui.boundModuleNames()) {
         if (this.heldMulti.remove(module + ":" + code)) {
            boolean anotherHeld = false;
            for (String held : this.heldMulti) if (held.startsWith(module + ":")) anotherHeld = true;
            if (!anotherHeld) ClickGui.boundSet(module, false);
         }
      }
   }

   private static Mod ownerOfMode(Property var0) {
      for (Mod var2 : Mods.all()) {
         for (Mod.Option var4 : var2.options()) {
            if (var4.prop == var0) {
               return var2;
            }
         }
      }

      return null;
   }

   private static String cycleName(Property var0) {
      Mod var1 = ownerOfMode(var0);
      return (var1 == null ? S.d("pio=", 1880978037) : var1.name) + S.d("h5DqmxhY", -991933826) + var0.getName();
   }

   public Property cycleKey(Property var1) {
      Property var2 = this.cycleKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(
               S.d("JVVfYaFu81UpxYWmqhT83o03PhefxQ==", -83674797),
               cycleName(var1),
               0,
               S.d("IIiYVBxvCli7MaUhvYu2QxkM1BczhhY2s6e/YKyZthseAA==", 1125023001)
                  + cycleName(var1)
                  + S.d("9xlDU1swhDvYcDi1hav42Hgq9jQjBwbb2A9Xef5o01QhUxdTJJLJhyf/DY40mNbdpkJYW5yBgBM=", -861149913)
            );
         this.cycleKeys.put(var1, var2);
      }

      return var2;
   }

   public Property cycleOptions(Property var1) {
      Property var2 = this.cycleOpts.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(
               S.d("MfAlUyyQ9dJ0LyWWv/BQmmcryG+SJw==", -1070011641),
               cycleName(var1) + S.d("DTB9Q8aqXyzr3vj8TVvuhw==", -1157138645),
               new String[0],
               S.d(
                  "I2mYlxvUx3dnqRsBhXKuyw/7kvPPYh+ldKAVIpq2/Lz+SQALspCB77T5IzNXXf2HPd/FKwxsB6lB7hwP9l+fXswitWrHE7bc0SJEAij3vPX8CgK2io32kP2vfvcOYM9sRAWy3m+qf4dYR+t2Zw7vXw==",
                  -426864694
               )
            );
         this.cycleOpts.put(var1, var2);
      }

      return var2;
   }

   private void ensureCycles() {
      if (!this.cyclesLoaded) {
         if (!Mods.all().isEmpty()) {
            this.cyclesLoaded = true;
            if (this.configuration.hasCategory(S.d("NFG66VaOCoP5VmAWQEQRnRczM/14bg==", -805727400))) {
               ConfigCategory var1 = this.configuration.getCategory(S.d("LCJeKIYJ/6a+UBRvY246bKCnwS5WfA==", -493106007));

               for (Mod var3 : Mods.all()) {
                  for (Mod.Option var5 : var3.options()) {
                     if (var5.kind == Mod.Kind.MODE && var1.get(var3.name + S.d("DCQpK8Cm", 669034745) + var5.prop.getName()) != null) {
                        this.cycleKey(var5.prop);
                        this.cycleOptions(var5.prop);
                     }
                  }
               }
            }
         }
      }
   }

   private void cycleMode(Property var1) {
      String[] var2 = var1.getValidValues();
      if (var2 != null && var2.length != 0) {
         Property var3 = this.cycleOpts.get(var1);
         List var4 = var3 == null ? Collections.emptyList() : Arrays.asList(var3.getStringList());
         ArrayList var5 = new ArrayList();

         for (String var9 : var2) {
            if (var4.isEmpty() || var4.contains(var9)) {
               var5.add(var9);
            }
         }

         if (!var5.isEmpty()) {
            int var10 = var5.indexOf(var1.getString());
            String var11 = (String)var5.get((var10 + 1) % var5.size());
            if (!var11.equals(var1.getString())) {
               var1.set(var11);
               this.configuration.save();
            }

            Mod var12 = ownerOfMode(var1);
            Conditions.message(
               var12 == null ? S.d("RcTF6t7Eszs=", 1615398003) : var12.name, S.d("XLpDKQ==", 431441577) + var1.getName() + S.d("F+6Ii1Rg", 1951009014) + var11
            );
         }
      }
   }

   private void addSimple(Property var1, final Property var2) {
      this.toggles.add(new Binds.Toggle(this.configuration, var1) {
         @Override
         boolean isOn() {
            return var2.getBoolean();
         }

         @Override
         void set(boolean var1) {
            var2.set(var1);
         }
      });
   }

   public Property holdOf(Property var1) {
      for (Binds.Toggle var3 : this.toggles()) {
         if (var3.key == var1) {
            return var3.hold;
         }
      }

      return null;
   }

   public Property doubleOf(Property var1) {
      for (Binds.Toggle var3 : this.toggles()) {
         if (var3.key == var1) {
            return var3.doubleTap;
         }
      }

      return null;
   }

   public boolean heldDown(Property var1) {
      for (Binds.Toggle var3 : this.toggles()) {
         if (var3.key == var1) {
            return var3.heldOn;
         }
      }

      return false;
   }

   private List<Binds.Toggle> toggles() {
      if (this.toggles.isEmpty()) {
         this.addToggles();
         if (!this.configuration.get(S.d("urfVwazIdOMcQg==", -1333569958), S.d("sKGV+1ibzAc15fbhid8kCU8h80b8b5a7k0Y=", -807101007), false, "").getBoolean()) {
            for (Binds.Toggle var2 : this.toggles) {
               if (!S.d("iSe6JwmrHCnuUKeuczA8xg==", -2094386598).equals(var2.key.getName())) {
                  var2.hold.set(false);
               }
            }

            this.configuration.get(S.d("7YGRw3f5WcH8zw==", -1272769909), S.d("APrpOV9XSXDHgX5PVZQ9aMgVC3u/DUjAjzg=", -1518636419), false, "").set(true);
         }
      }

      return this.toggles;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         for (Binds.Toggle var3 : this.toggles()) {
            if (var3.heldOn && !keyDown(var3.key.getInt())) {
               this.release(var3);
            }
         }
      }
   }

   private static boolean keyDown(int var0) {
      return var0 < 0
         ? var0 + 100 >= 0 && var0 + 100 < Mouse.getButtonCount() && Mouse.isButtonDown(var0 + 100)
         : var0 > 0 && var0 < 256 && Keyboard.isKeyDown(var0) && PhysicalKeys.mayBeDown(var0);
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.func_71410_x();
         int var3 = Math.min(Mouse.getButtonCount(), this.mouseWas.length);

         for (int var4 = 0; var4 < var3; var4++) {
            boolean var5 = Mouse.isButtonDown(var4);
            if (var5 != this.mouseWas[var4]) {
               this.mouseWas[var4] = var5;
               if (!var5) {
                  this.released(var4 - 100);
               } else if (var2.field_71462_r == null && var2.field_71415_G) {
                  this.pressed(var4 - 100);
               }
            }
         }

         for (int var6 = 1; var6 < this.keyWas.length; var6++) {
            boolean var7 = Keyboard.isKeyDown(var6) && PhysicalKeys.mayBeDown(var6);
            if (var7 != this.keyWas[var6]) {
               this.keyWas[var6] = var7;
               if (!var7) {
                  this.released(var6);
               } else if (var2.field_71462_r == null && var2.field_71415_G) {
                  if (var6 == this.clickGui.getInt() && swallowNextGuiKey) {
                     swallowNextGuiKey = false;
                  } else {
                     this.pressed(var6);
                  }
               }
            }
         }
      }
   }

   private void release(Binds.Toggle var1) {
      if (var1.isOn()) {
         this.click(false);
      }

      var1.heldOn = false;
      var1.set(false);
      this.configuration.save();
   }

   private void released(int var1) {
      this.releaseMulti(var1);
      for (Binds.Toggle var3 : this.toggles()) {
         if (var3.heldOn && var1 != 0 && var1 == var3.key.getInt()) {
            this.release(var3);
         }
      }
   }

   private void pressed(int var1) {
      boolean[] var2 = this.states();
      this.pressedKey(var1);
      if (var1 != this.clickGui.getInt()) this.pressMulti(var1);
      this.sounds(var2);
   }

   public Property toggleSoundProp() {
      return this.toggleSound;
   }

   public Property toggleSoundTypeProp() {
      return this.toggleSoundType;
   }

   private boolean[] states() {
      List var1 = this.toggles();
      boolean[] var2 = new boolean[var1.size()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = ((Binds.Toggle)var1.get(var3)).isOn();
      }

      return var2;
   }

   private void sounds(boolean[] var1) {
      if (this.toggleSound.getBoolean()) {
         List var2 = this.toggles();

         for (int var3 = 0; var3 < var1.length && var3 < var2.size(); var3++) {
            boolean var4 = ((Binds.Toggle)var2.get(var3)).isOn();
            if (var4 != var1[var3]) {
               this.click(var4);
               return;
            }
         }
      }
   }

   private void click(boolean var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71439_g != null && this.toggleSound.getBoolean()) {
         String[] var3 = SOUNDS[0];

         for (String[] var7 : SOUNDS) {
            if (var7[0].equals(this.toggleSoundType.getString())) {
               var3 = var7;
            }
         }

         var2.func_147118_V().func_147682_a(PositionedSoundRecord.func_147674_a(new ResourceLocation(var3[1]), Float.parseFloat(var3[2])));
      }
   }

   private void pressedKey(int var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      long var3 = System.currentTimeMillis();
      Long var5 = this.lastPress.get(var1);
      this.doubleNow = var5 != null && var3 - var5 <= 300L;
      if (this.doubleNow) {
         this.lastPress.remove(var1);
      } else {
         this.lastPress.put(var1, var3);
      }

      if (var1 == this.clickGui.getInt()) {
         GuiOpener.INSTANCE.open(ClickGui.create());
      } else {
         Snowy var6 = Snowy.instance;
         Recovered_3v.onKey(var1);
         String var7 = var6.getProfiles().onKey(var1);
         if (var7 != null) {
            Conditions.message(S.d("dnV+OnVWy42LNQvFADM=", 657255067), S.d("sBysZYKeH+TPB6sy6MnCGbpJ", 1413384392) + var7 + S.d("0eg=", 1888679486));
         }

         for (Binds.Toggle var9 : this.toggles()) {
            if (var1 == var9.key.getInt() && var9.hold.getBoolean()) {
               var9.heldOn = true;
               if (!var9.isOn()) {
                  var9.set(true);
               }
            }
         }

         if (var1 == this.antiPearl.getInt() && this.fires(this.antiPearl)) {
            toggleAntiPearl(var6.getAntiPearlConfig(), var6.getAntiPearlHandler());
         }

         if (var1 == this.overlay.getInt() && this.fires(this.overlay)) {
            toggleOverlay(var6.getOverlayManager());
         }

         if (var1 == this.renderDistance.getInt() && this.fires(this.renderDistance)) {
            this.toggleRenderDistance(var6.getEntityDistanceConfig());
         }

         if (var1 == this.velocity.getInt() && this.fires(this.velocity)) {
            this.toggleSimple(S.d("+CzxSBfwmat6bXq9IsmrCw==", -1729964207), var6.getVelocity().enabledProp());
         }

         if (var1 == this.autoBuffer.getInt() && this.fires(this.autoBuffer)) {
            this.toggleSimple(S.d("3+hBX8cA35c29fkpf56fzReb2+rWWw==", 903286035), var6.getAutoBuffer().enabledProp());
         }

         if (var1 == this.displace.getInt() && this.fires(this.displace)) {
            this.toggleSimple(S.d("JNd4+HrD6IKR4mPDX5sahw==", -1108384457), var6.getDisplace().enabledProp());
         }

         if (var1 == this.fisherMan.getInt() && this.fires(this.fisherMan)) {
            this.toggleSimple(S.d("W+NQAKsg+PSR68h+1+sVhIAI", -91817068), var6.getFisherMan().enabledProp());
         }

         if (var1 == this.antiInvis.getInt() && this.fires(this.antiInvis)) {
            this.toggleSimple(S.d("OHMqZKTT/YRiFGuFSA8XoCAgZSg=", 463589087), var6.getAntiInvis().enabledProp());
         }

         if (var1 == this.anticheat.getInt() && this.fires(this.anticheat)) {
            this.toggleSimple(S.d("Tzw+7JhjnGaX8ice0t++zsqh", -1717825185), var6.getAnticheat().enabledProp());
         }

         if (var1 == this.aimbot.getInt() && this.fires(this.aimbot)) {
            this.toggleSimple(S.d("mA0oDbcFuUcGpUWx", -727904814), var6.getAimbot().enabledProp());
         }

         if (var1 == this.rodAimbot.getInt() && this.fires(this.rodAimbot)) {
            this.toggleSimple(S.d("BJi85DCHhTWCejOaTKmGWTCm6v8=", -1893246859), var6.getRodAimbot().enabledProp());
         }

         if (var1 == this.packetLossDetect.getInt() && this.fires(this.packetLossDetect)) {
            this.toggleSimple(S.d("wIEFnOJcZq1bvIG+DxCyWPZ2MZX1Gx3oVO7FYHuE+G95Pjyn", 1524911859), var6.getPacketLossDetect().enabledProp());
         }

         if (var1 == this.blockIn.getInt() && this.fires(this.blockIn)) {
            this.toggleSimple(S.d("I8DepfBfoWDD/zX+6YG59g==", 1340648183), var6.getBlockIn().enabledProp());
         }

         if (var1 == this.replayRat.getInt() && this.fires(this.replayRat)) {
            this.toggleSimple(S.d("6AvDmzu9ZMgsBY6ojnSHaVDC8Uw=", 1727451631), var6.getReplayRat().enabledProp());
         }

         if (var1 == this.bedDefender.getInt() && this.fires(this.bedDefender)) {
            this.toggleSimple(S.d("FHxb7W2uM+QdPwTjn30GP3K/oINMoRNM", -708056030), var6.getBedDefender().enabledProp());
         }

         if (var1 == this.nickHider.getInt() && this.fires(this.nickHider)) {
            this.toggleSimple(S.d("Tik6U12b7Fd8hnC3wPz9FjyUNZ4=", -1842033918), var6.getNickHider().enabledProp());
         }

         if (var1 == this.statusTracker.getInt() && this.fires(this.statusTracker)) {
            this.toggleSimple(S.d("tVpiX3w9owQ9DsCuHRRzkBJuv4CLQW0W+EWMRg==", -1710527840), var6.getStatusTracker().enabledProp());
         }

         if (var1 == this.autoLeave.getInt() && this.fires(this.autoLeave)) {
            this.toggleSimple(S.d("7QPmV6C7yjiw7Exci3DlrK+Bwic=", -592574314), var6.getAutoLeave().enabledProp());
         }

         if (var1 == this.buildLimit.getInt() && this.fires(this.buildLimit)) {
            this.toggleSimple(S.d("vZ3PWmMkCklfPj8P5QycD7StMUhMRw==", -1668467354), var6.getBuildLimit().enabledProp());
         }

         if (var1 == this.trajectories.getInt() && this.fires(this.trajectories)) {
            this.toggleSimple(S.d("pTs6CbDM4kJ069t5zBQs55eqlQXCr5Vt", -1571307449), var6.getTrajectories().enabledProp());
         }

         if (var1 == this.autoChest.getInt() && this.fires(this.autoChest)) {
            this.toggleSimple(S.d("9JOaMuSMiZEa0IeTHbiTslkYfaw=", -507002439), var6.getAutoChest().enabledProp());
         }

         if (var1 == this.invManager.getInt() && this.fires(this.invManager)) {
            this.toggleSimple(S.d("k2yKkyzBwP9Zj7+uxPL3zBExaoqRyA==", -2021919933), var6.getInvManager().enabledProp());
         }

         if (var1 == this.veloBuffer.getInt() && this.fires(this.veloBuffer)) {
            this.toggleSimple(S.d("r/cQqhG1p2hYSDSXYNLBKamCSGMzYw==", -1506674677), var6.getVeloBuffer().enabledProp());
         }

         if (var1 == this.stasis.getInt() && this.fires(this.stasis)) {
            this.toggleSimple(S.d("IUkz8We5tApnpR9d", 1628528686), var6.getStasis().enabledProp());
         }

         if (var1 == this.clutchAssist.getInt() && this.fires(this.clutchAssist)) {
            this.toggleSimple(S.d("RIMv6a25axLm2EwPT8cY9xrtyOLSyKLAWZ0=", 331704020), var6.getClutchAssist().enabledProp());
         }

         if (var1 == this.fastMine.getInt() && this.fires(this.fastMine)) {
            this.toggleSimple(S.d("5O/xNxiQL6DJXnen1LgXep4O", 1230801131), var6.getFastMine().enabledProp());
         }

         if (var1 == this.bedNuker.getInt() && this.fires(this.bedNuker)) {
            this.toggleSimple(S.d("l65Ek2dRi7024psfQiERDj1D", -481475185), var6.getBedNuker().enabledProp());
         }

         if (var1 == this.aimAssist.getInt() && this.fires(this.aimAssist)) {
            this.toggleSimple(S.d("a62Pd/GOgjuSm7+71khTym8bCt0=", 78707958), var6.getAimAssist().enabledProp());
         }

         if (var1 == this.autoClicker.getInt() && this.fires(this.autoClicker)) {
            this.toggleSimple(S.d("ClnuN9432WQh0lyikViDFuVD47Vtuchr", 213446535), var6.getAutoClicker().enabledProp());
         }

         if (var1 == this.autoBlock.getInt() && this.fires(this.autoBlock)) {
            this.toggleSimple(S.d("EYtviWOcy+LqZ3tgRfCZHf1MSZs=", 813460796), var6.getAutoBlock().enabledProp());
         }

         if (var1 == this.rankBegger.getInt() && this.fires(this.rankBegger)) {
            Property var12 = var6.getRankBegger().enabledProp();
            var12.set(!var12.getBoolean());
            this.configuration.save();
            if (!var12.getBoolean()) {
               Conditions.toggled(S.d("4OosRNf4TU/WukhqGeEld3SFMPiqIw==", -1922573032), false);
            }
         }

         if (var1 == this.partyDodge.getInt() && this.fires(this.partyDodge)) {
            this.toggleSimple(S.d("QsSko50BiC7ogXRCPOJK6TlvY9dRmA==", -304866159), var6.getPartyDodge().enabledProp());
         }

         if (var1 == this.blockCheck.getInt() && this.fires(this.blockCheck)) {
            this.toggleSimple(S.d("1KKapFb3MpW1m3BzoNJ1Actp6fNyug==", -426003580), var6.getBlockCheck().enabledProp());
         }

         if (var1 == this.bedWars.getInt() && this.fires(this.bedWars)) {
            this.toggleSimple(S.d("DCgMA1UWwQBo3fK8jNeptg==", 1014536233), Recovered_1i.master(this.configuration));
         }

         if (var1 == this.timerWaterBeacon.getInt() && this.fires(this.timerWaterBeacon)) {
            this.toggleSimple(S.d("r8U4BbsAPtBQVW8KvtVTbFAkNg49OmjcF/rAPTZTCTYP3RF0", 961222308), var6.getTimerWaterBeacon().enabledProp());
         }

         for (Mod var17 : Mods.all()) {
            if (!var17.isPart()) {
               Property var10 = this.keyOf(var17);
               if (var1 == var10.getInt() && this.fires(var10)) {
                  this.toggleSimple(var17.name, var17.enabledProp());
               }
            }
         }

         for (Binds.Extra var18 : this.extras) {
            if (var1 == var18.key.getInt() && this.fires(var18.key)) {
               this.toggleSimple(var18.name, var18.enabled);
            }
         }

         this.ensureCycles();

         for (Entry var19 : this.cycleKeys.entrySet()) {
            Property var21 = (Property)var19.getValue();
            if (var21.getInt() != 0 && var1 == var21.getInt()) {
               this.cycleMode((Property)var19.getKey());
            }
         }

         try {
            for (Script var20 : ScriptManager.get().scripts()) {
               if (var20.bindProp().getInt() != 0 && var1 == var20.bindProp().getInt()) {
                  boolean var22 = !var20.enabledProp().getBoolean();
                  ScriptManager.get().setEnabled(var20, var22);
                  this.configuration.save();
                  Conditions.toggled(var20.name, var22);
               }
            }
         } catch (Throwable var11) {
         }

         if (var1 == this.voidResources.getInt()) {
            var6.getVoidResources().trigger();
         }

         if (var1 == this.rejoin.getInt()) {
            var6.getRejoin().trigger();
         }
      }
   }

   private boolean isHold(Property var1) {
      Property var2 = this.holdOf(var1);
      return var2 != null && var2.getBoolean();
   }

   private boolean fires(Property var1) {
      if (this.isHold(var1)) {
         return false;
      }

      Property var2 = this.doubleOf(var1);
      return var2 == null || !var2.getBoolean() || this.doubleNow;
   }

   private static void toggleAntiPearl(Recovered_2o var0, z var1) {
      boolean var2 = !var0.enabled();
      setAntiPearl(var0, var1, var2);
      Conditions.toggled(S.d("gfyO5N9FjS6AoqYWL8rgYy/p", -1400023602), var2);
   }

   private static void setAntiPearl(Recovered_2o var0, z var1, boolean var2) {
      if (var0.enabled() != var2) {
         var0.setEnabled(var2);
         if (!var2) {
            var1.restoreSlot();
            var1.reset();
         }
      }
   }

   private static void toggleOverlay(Recovered_3x var0) {
      var0.toggleOverlayVisible();
   }

   private void toggleSimple(String var1, Property var2) {
      boolean var3 = !var2.getBoolean();
      var2.set(var3);
      this.configuration.save();
      Conditions.toggled(var1, var3);
   }

   private void toggleRenderDistance(n var1) {
      boolean var2 = !var1.getEnabledProp().getBoolean();
      var1.getEnabledProp().set(var2);
      var1.sync();
      this.configuration.save();
      Conditions.toggled(S.d("9yPMDV3ODZWft75gt6QICzhsstqB6XfnNkZPWe8WN1rDgHZFuUK89pqPK40=", 706104551), var2);
   }

   private static final class Extra {
      final String name;
      final Property enabled;
      final Property key;

      Extra(String var1, Property var2, Property var3) {
         this.name = var1;
         this.enabled = var2;
         this.key = var3;
      }
   }

   private abstract static class Toggle {
      final Property key;
      final Property hold;
      final Property doubleTap;
      boolean heldOn;

      Toggle(Configuration var1, Property var2) {
         this.key = var2;
         this.hold = var1.get(
            S.d("/7hSIn6jYk3A9A==", 260115918),
            var2.getName() + S.d("/QNV/dNL8eshlQG4sFg=", -1170101687),
            false,
            S.d("C1idbxPD1BVMVBqMF8OImRNsZCKUSvK4ZZpYvg==", -488465368)
               + var2.getName()
               + S.d(
                  "oU3i9afLcQc671ynzZUfFGxVCvi27QnlJ05YPHeacqFKdohwon42o22R/yOhDGHbXkTTnyCFgWXU4CFZgmkDAkZhqEkDX2jvlW2uJiB5/uNfJYKnIBYcVYt1FsqML7mhkF8d14GS7E+PKMTOKOSy5Q==",
                  1802832792
               )
         );
         this.doubleTap = var1.get(
            S.d("gQLMsr4Kc+culA==", 267734573),
            var2.getName() + S.d("DkyTfraYcLTSk9mJbM0cyqs0", 29279),
            false,
            S.d("Y1u+Y57riRqFIO5dcdHJrYTM/HTWnCcDb/do2ZKm7ndOZAbbAA3tX2WHkpM9HD2xVf9Z1gTmdUH8/g==", -606091774)
               + var2.getName()
               + S.d("ADt9VwXgBPxIAppQPfHK8mHZ7bGQqkgfED9VLAJWk8/un8QSqQXFQ+eZeYRNNgcfqwg9uwEFV7oY5ZQYxa+6pvumED7imFPRE6WCv/o0", 1669463910)
         );
      }

      abstract boolean isOn();

      abstract void set(boolean var1);
   }
}
