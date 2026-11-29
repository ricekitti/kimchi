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
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_41;
import com.snowy.z.l;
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
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_70106630;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Binds {
   public static final String CAT = S.d("NG/2ZOvouHBFYw==", 1677633172);
   public static final String CAT_CYCLE = S.d("uJFATwSrc0S7RpPGJBWn1bG6PCMVSA==", -558072399);
   private final Configuration configuration;
   private final Property clickGui;
   private final Property toggleSound;
   private final Property toggleSoundType;
   private static final String[][] SOUNDS = new String[][]{
      {S.d("RwrsC9mQV7zQDA==", 348215595), S.d("VMAXbTArYZgEwVzmOTZfEqh4dTI4PTgB", -775902032), S.d("stGREes5", 1182839634)},
      {S.d("1K6C8u1foDB9vA==", -1053495051), S.d("/ncMKNDlzwfaJxxgMQ550w9JZgs=", 2099289797), S.d("T0FIyVFh", -860343199)},
      {S.d("2A+Akxpm", 2042406759), S.d("DgFPvN9ouQsRnYmF470WhiwyiWk=", 239591606), S.d("aWsrF+kU", -583248711)},
      {S.d("dO7N9XV6", -864129456), S.d("u0mo/+JakJxFeiZ2/qW6cfV70VQ=", -1416041545), S.d("S7nYpqiU", -1597983814)},
      {S.d("8WyAUt4k", -604455058), S.d("NZASgyQsEys3Ac7q5uj8vg==", 2003539550), S.d("t1WViep1", 1272257491)},
      {S.d("JLPN4m/yg+Q=", 1481913636), S.d("cPJLfuhFO5eAks3G1tCtr6DN", 1985992084), S.d("cn95TiUO", 1665127487)},
      {S.d("kch0wb7yzzo=", -1940538618), S.d("rvyS8DJxqZQa+gdf8teFvDw+", 1793411446), S.d("N6DdLkFF", -500968107)},
      {S.d("YfyokZWh", 2092530340), S.d("lK98mIzUfeGruJItBxkIHdZnH+BMtuyxFyJtEDft8MxzK2kdkzCHCYMZ", -435720538), S.d("eHHmE+jG", -1122223018)},
      {S.d("svjqbkI5Ncg=", -560367413), S.d("NL39zveZdadOBJPM97Ow0fRmq5VlQ56+B+tnoy8FOiU=", 1076728988), S.d("6ZC1O3hu", 1359677870)}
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
         S.d("WZMVJdgs52Exdg==", -716537806),
         S.d("bamaPU1nBxpPF148aRy7EQ==", 715322106),
         0,
         S.d("hAN/ShMGogEw2xDHoIQo7JGjnhtPbPvlIR+LRmCCGcUQC78dgTt4BJHfMWVbTv1XkscG2yswf7D+rLwc", 1533847382)
      );
      this.clickGui.global = true;
      this.toggleSound = var1.get(
         S.d("KwyuVui8GyonwQ==", 1946034677),
         S.d("SqAonztDJcr+MEOTHWUzNKfy2s5+DsrB", 1139290706),
         false,
         S.d("d82MPv+V9WyCunHE4fscsyJIGjY9iSf5Az4IHa/d/k85cg36435ZE80yF3lgzogNQ78ZRIk+WvoNMMOsZzwRvTlRM+geRU2JpUo=", 1795906941)
      );
      String[] var2 = new String[SOUNDS.length];

      for (int var3 = 0; var3 < SOUNDS.length; var3++) {
         var2[var3] = SOUNDS[var3][0];
      }

      this.toggleSoundType = var1.get(
         S.d("HkCy6zWrEghYFA==", -1334197817),
         S.d("LCiGIHFwklySesUkjU9aIHFNDjMQRzOR8AobAYHKpiKb+w==", -1656610315),
         S.d("hqLpsmgZA5Om1Q==", -1679398223),
         S.d("X9qadANu1HC44OadB6OvYpCfWIk2+98IoeO+gWvJCai58A==", -282691360),
         var2
      );
      this.antiPearl = var1.get(
         S.d("buMwfPhLT4GghA==", 548930642), S.d("FUIRr518IDcZ3KcIaQMnhQcF", -263641901), 0, S.d("rxL8I55dkujADS7StippVVSWvYvJ7GLfjU+wyihRwsU1YOog", 622880492)
      );
      this.overlay = var1.get(
         S.d("gtIO02Rf0BnBGw==", -2072188686),
         S.d("97FbjPcEQryQ6IK0T2A=", -1466087705),
         0,
         S.d("AgcWGHpYNCrPpwhWare6HrC5kqBTxM9YlhZXq61V1d77xGJKgjlTvB0pMTLDm5IrlYHjIHbQY5+TCtPMRxaYDBXx", -1362627949)
      );
      this.renderDistance = var1.get(
         S.d("pzAzB7hn4Wh/iQ==", 236495954),
         S.d("dX2HTp9ycKhVYZYyY0lqFG54FjjU5/Jl3YTEfkzBoYzmfVhxNR+YYhkeIYQ=", -1162583359),
         0,
         S.d("MetbXQB0+c2vGoHyj4sCFy13arkH6NBfSWX3s3r1LjbV2H/lz/JeQzQ9yiuFenwfaSAiqCDDAuhNWIe4IBc=", 139300069)
      );
      this.rejoin = var1.get(
         S.d("CGxrcfNkJB4OJQ==", -876355924),
         S.d("nakzQpasESvXMK2b", 1674297068),
         0,
         S.d("e0OsTPcwque7/3NkISQ/0miinLMlUI8Q+t3mxJEgm+ChvjnBQm5rLPb/DRiBRQ==", -328844976)
      );
      this.voidResources = var1.get(
         S.d("+AHUk4I6W1BM2A==", 391030207),
         S.d("2Z7zJ3iyBdqdJVJ4jxrzeWxdC2tKNNUxqLNXTg==", 1083278808),
         0,
         S.d(
            "ZjzEu4qmVfyBitGm2dHS8RhblPb35xdQN6E53ocM3vxzuPJJuH2lcLVpINwc+WabQOrCiOwtf0khqiZFgsVo49z7QHTK3jjsLATSN+tzxHrpGnpDKXeW6zM9g4qUUUACyGF7VQ==",
            -131875651
         )
      );
      this.timerWaterBeacon = var1.get(
         S.d("VvGqU+B5mYXYhA==", 1317372295),
         S.d("gGcpWMbsUvc5e4C+Z4z4H+0JWavZhvc4nTdkmAi8v2iam/2A", -733826085),
         0,
         S.d("xUcEWuQQqosaV3AYVeBQJiLlZ0GV6sTAZ27lxVZ7+hDdmUxK13fuDT6Ullc+qb/IzJfkDYBp", 1721832747)
      );
      this.blockCheck = var1.get(
         S.d("GH+6IE9uF7jUpA==", 71190858),
         S.d("SX9R1dwrMLgrgQTfVZzd6TXDp58x1w==", 2003763562),
         0,
         S.d("WDPC7QaiTvWPfg9RlVRfrC/ZKsoYosY498C9cMqUeJQb3tNMdN5o7g==", -745947715)
      );
      this.bedWars = var1.get(
         S.d("NWTd5pNcW+oKoQ==", 1071607399),
         S.d("1BdQXESdlxJfvwYY5lrTWg==", -1780701860),
         0,
         S.d("fB1tpyYG4pYDjaTo7KXKwQH6wRAFGn6d1Zp88Z4Uk+12Qg==", -1985192307)
      );
      this.partyDodge = var1.get(
         S.d("YO1j06sO8xjVNA==", 990424420),
         S.d("EMb7sBEtBtDg+m3IV1yOryj/0cQGIg==", -1676362355),
         0,
         S.d("9AjAiDsnVm4X17+R6nZqiuMeV3y5spBpLPRJTy7S5wbd7LqYtNlcjQ==", -1350807805)
      );
      this.rankBegger = var1.get(
         S.d("6jI46HrwgN2HEA==", 1628913607),
         S.d("xhYyA0BwnZBUOdLO8MV01BLXxDG7DA==", -1269407244),
         0,
         S.d("PXFwncpKzcixslMN+ojpeOKjDflZMtzLfovT0smijRgLeAj5kxAnPw==", 790516663)
      );
      var1.getCategory(S.d("oueAOXBASA1uDw==", 1292084702)).remove(S.d("4teVCjdbTomstM8/WBuWfeAz6Mb+3ERF", 312497702));
      var1.getCategory(S.d("uwkEH3vpPy7sUw==", 2138421140)).remove(S.d("/YQmXdx9ewsp/zOyx8x7gdb2K4nnljsgk84AhA==", -1419060443));
      var1.getCategory(S.d("yeL/GcI8CcRjHg==", -1679945830)).remove(S.d("axnQTgjq2jBOg5gLrEQiGv1dmWQmJdyg", 986284322));
      var1.getCategory(S.d("+c2/vfJfi7SBgQ==", 290302361)).remove(S.d("9aDPvbh5qBQ7KdQWXvVze4CSIQyf4L7efBgzOtcwqgpBGm8X7X8=", -620939116));
      var1.getCategory(S.d("KWalq8X+UG+8vw==", -921214793)).remove(S.d("C75zqRkPFcqGGXhH3qvYlo/oxct/0w==", -333348332));
      var1.getCategory(S.d("Tio+5+H/0h4+DQ==", -931204380)).remove(S.d("f0GklCWsDZ/0uqp/DzH9f7srxgSLkylM5jpPUJT2KEUf9Ubf", 548122070));
      var1.getCategory(S.d("ST0kAYJsSNPrHQ==", -88175214)).remove(S.d("qNVf5IFMdU4168R4EWE=", 822276840));
      var1.getCategory(S.d("fWKgugv/BsCPTQ==", 1128845447)).remove(S.d("TOhx8bkOOZI4wT56NLERpgtvxlVTeDiir4k5MQ==", 949359007));
      Property var4 = var1.getCategory(S.d("aOHk1xNcV/G0rw==", -942413921)).remove(S.d("NbHKacS/0QvBkt7bX499vYi/u+e22TafslPAWGJt", -1715506159));
      this.velocity = var1.get(
         S.d("jUkKTG5vXnA5CA==", -1473983826),
         S.d("yrCNieKgwawka95DTm7iag==", 52899996),
         var4 != null ? var4.getInt(0) : 0,
         S.d("M18XttGp13dKrSqjIdccnwNcNKtVkb4KrZO6Iw3C+OC2OA==", -1148753163)
      );
      this.autoBuffer = var1.get(
         S.d("sXdqTvlaw2R0fA==", 91964861),
         S.d("jLnMGrB/JRioSo0hQNvKGhpNuZWTbA==", -891574340),
         0,
         S.d("6JXj9E25PXK3hq69NNMtLvsOdLl6G7pVmV8iYq1HV40lu9rHPj46VA==", 2124590025)
      );
      this.displace = var1.get(
         S.d("EMgGWm0SDSABzQ==", -640688113),
         S.d("OEv7PevWsI4uwvl6NLR6rg==", -141770679),
         0,
         S.d("tIok1qg3TDXWpHRqb0mba6sMoqJcsHKdhnjt3nvc9HWPRQ==", -279712332)
      );
      this.fisherMan = var1.get(
         S.d("nhbIlryOf5NdRA==", 1099032579),
         S.d("6TrFrYAoCXlYZqND6F+qqkcI", 1823200720),
         0,
         S.d("YETlEfQXJRJzIOvoBpoi8U2sie8lMokor9dHH4nBqBD3a6ym", 1349935095)
      );
      var1.getCategory(S.d("2ogm5XJ9V8R9Jw==", 343709146)).remove(S.d("PA2xPWXahscTPBlsLm6EVA==", 284680924));
      var1.getCategory(S.d("4PQ4r+nz6QwkNA==", -1763067961)).remove(S.d("NUMl+TSi9JOjrx42JFdL1TB+EgI=", 264853470));
      var1.getCategory(S.d("2pkHJEiSMWeZDQ==", 582801049)).remove(S.d("cnEzIsvdkLY3p+fsvvrRX6CkdZw=", -333643602));
      this.clutchAssist = var1.get(
         S.d("tWk4+sbDKxl2Gg==", -1016822604),
         S.d("LBrYvizl5xutjRlwmUBrAWqQhsURTECaCG4=", -156639199),
         0,
         S.d("cCzc4uBSCQ1BQXNb4z46zIunYKwNONreJkFMieH3ErEgzY994w38e8cUoGE=", 746334119)
      );
      this.fastMine = var1.get(
         S.d("9ukQm/hh3K6wMQ==", -1027528718),
         S.d("dKvwBaj7vH6i123G2jMuG2DE", 1249306955),
         0,
         S.d("hR5HI0VIJRDfmaNVr9vokonXvUPGNlx9HcMHYZzkmHrorebg", 143504227)
      );
      this.bedNuker = var1.get(
         S.d("DzN/Vs02poNNsw==", -1562123162),
         S.d("DdSnlRGqe8GXyzicGBYgsNVM", 1341373906),
         0,
         S.d("ylS3QYhHdZxwAeV+OcJUvnl5xTX4VmMbKSYSY6Y714Z5RyR3", -616643785)
      );
      this.aimAssist = var1.get(
         S.d("o9JOX25MN8PMlw==", 1147170682),
         S.d("1YQXULw5YPCmdTxKa6IQXjN+FY8=", 388903053),
         0,
         S.d("GHrhsHEutHQXv2hoV5jXFyd9YJ/O9yuvCuplDvWg7hS0sZ41DmU=", 1228298236)
      );
      this.autoClicker = var1.get(
         S.d("tl0qyWro9CjS8A==", -412659615),
         S.d("kuljM5SAukXuMSo0kR7sb2Ei60F+w101", -1161769630),
         0,
         S.d("LrLLmAmV6ttTghBCh8sW+YZIQWKbM46hKa+rCV0uGMTtS0ZX3KlVGwSM", -538180857)
      );
      this.autoBlock = var1.get(
         S.d("TLi70xTzoaUAjw==", 1833449400),
         S.d("iVSFs758Pvu3Tf5Z1s33NICVRFk=", -1898934671),
         0,
         S.d("KaOXtb/a7kKfrQd+yjrC/b03Cl61jROu0PwBMu2wf/221TsRdDI=", -909843341)
      );
      this.stasis = var1.get(
         S.d("nXbIbN05+swg/A==", -337216741), S.d("bXD6pQH4xZ5GjArv", 1975902780), 0, S.d("YPHR8eN/J+mtsL5Yxf7hLXJms65OFuxckNZ0CA8m", 684625556)
      );
      this.fly = var1.get(S.d("DfZ5t+xiu6vnrA==", -1562186538), S.d("U9GWt5tJ", -1075977268), 0, S.d("uonr/jpCSaksqEzReffioSO/LP4HNS2k", -1766233538));
      this.veloBuffer = var1.get(
         S.d("fhbe2jzKaYfqSA==", 1663287680),
         S.d("+te6y+/JMtqjtoMR2glnIq98YUM29A==", -411093707),
         0,
         S.d("ZEaP5+yjpB8mHY+yJjyTulHPquArLUwFjqvF2APVBWE1rUFtXisP4g==", 1135282561)
      );
      this.autoChest = var1.get(
         S.d("FERMNhulO7P/4A==", -202555701),
         S.d("Dz/wuWtSkaVeEDA6vNIqMABkm+M=", 528842676),
         0,
         S.d("BmCIAVsE+Eibcj7nD6yxBjIllaQWAu9CSsz/4aGChYIW6Jf3y2I=", -1552465999)
      );
      this.invManager = var1.get(
         S.d("TzPu6+ca7Xqotg==", -1267874327),
         S.d("vvV0PhsYhZ2QhdWy8pBiKwFxuP84Ow==", 1050448727),
         0,
         S.d("XeplKIo5074+mqsNfitMHxkah80wQHK1r/Y7pUhyVsO/ng2tNr6tRg==", 1604997636)
      );
      this.trajectories = var1.get(
         S.d("DKO8/SOAJ+3V8g==", -166905319),
         S.d("prghj7xsrGHcB3+ZKbBYp4wVA5e7H2G1", 113108504),
         0,
         S.d("LaJ8NLkcXLbL3p6O6b0eau7Rbxx2niq/rEdL7DqUeUq5wHxn1p/yHXzY", -734415596)
      );
      this.buildLimit = var1.get(
         S.d("PvknPYkbm5W3gg==", 299220564),
         S.d("yXgSrWlu50GTaVSxO67yVfCDpTQpNA==", -2146024104),
         0,
         S.d("LDZuR3l9rdylKf4Kc2bLANI2R8U0+qi+JUwuZcYG+Cr0sS/Bii9+ow==", -612249867)
      );
      this.packetLossDetect = var1.get(
         S.d("gGu+zXNS/+u0Tw==", 431219078),
         S.d("ahaLlNf1cG0cJ2tvHunz8EiF/FoeYsOqkMpUxVaq5EU/rPqH", -724722525),
         0,
         S.d("XiILxf/2SMXxZPqCVcG1TaibRUoIN2iAaY3ol2GsnTOiFXHJFQI1nEMvMYhAELDWK5PK7rVR", 360792109)
      );
      this.blockIn = var1.get(
         S.d("Uu9HPrGMH6SlEw==", 643859416),
         S.d("bayS5S5asv53Ubz72PlO5Q==", 590049879),
         0,
         S.d("yxlwsewh4LSUaFnUHCFwGxzqp9F2fvszkm+M7hW/BY7VZZzSzHpJ9qJldPUEDKWpoAU=", 2120300619)
      );
      var1.get(
         S.d("9+5wCErlu8jCbg==", 259197218),
         S.d("+9Vv0xzH5MREqpJWEbkixQojKKk4RDMvejksmJrD", -335875217),
         true,
         S.d("sF3DVj55mN8p3jtWIdBSSj0iIZ4aOvIm2/pOmGadhJCQt82pT2/9GbgCNIJaC6rWFC5fC2pooHfm7VKWKh/xd1W9eTaQXS31gOXShGqqDM5CKlWv", -946048409)
      );
      this.replayRat = var1.get(
         S.d("WNfbL7xo9kUL9g==", -2090155642),
         S.d("LV7Lga9lH1kc68/pFMZk1zViBh8=", -24089674),
         0,
         S.d("ezBDSfugQL64qkAwd8UeYZO8mTrJ3fdnIwO2LHLKTFQJBoRl5PY=", 1517465313)
      );
      this.bedDefender = var1.get(
         S.d("5csBfsUDKbAeag==", 670363687),
         S.d("hHgh1q+y0HXSAq/LIm7YY4ov7858gWoY", 1203229492),
         0,
         S.d("AUQfYxKaqBJyR7StjqnteOOl6iQe3RdCuCcW1o/oOVKkW91tvurGPmRl", -505598756)
      );
      this.nickHider = var1.get(
         S.d("v/vuX+7GwJVq+w==", -1635619020),
         S.d("7CMmw1wD7n3AmhAz6KHbaZhmNfg=", 579707175),
         0,
         S.d("QimqHPgEtQBwOvhOkkWH5DWQLUACnveMywHlCMiS1Y0xOA+sKlA=", -808578854)
      );
      this.statusTracker = var1.get(
         S.d("UG+JnNUaAmCirw==", -1592071512),
         S.d("UScuxUdUcYmDCwk2XqGoamapSbkHNVy8TJhFQQ==", -1932587789),
         0,
         S.d("2PTp9q0ZvuclWYHWZARq/CJ7IiFoiSkl7ypoilUdbGw0mohWjwU/nIL2j5bYKQ==", -1403999508)
      );
      this.autoLeave = var1.get(
         S.d("4JDADxQXCSQdSg==", -1974656787),
         S.d("j7XnmPh6v3jPuYACbcqBOXYu3ac=", -2130066617),
         0,
         S.d("i8Q67/1eVStsAPgyQLFKxI6tp/Jd5Nv5+BgjlVZWIhwufH4Zo/I=", -1201811958)
      );
      this.aimbot = var1.get(
         S.d("yQ3priYr8MlD7w==", 826516743), S.d("PYRH9JUBAP2yZRwX", -1426094255), 0, S.d("N8MrCuY5hqs6W1+nfcSpfuOEGMh7uUNXSy4cu0dZ", -141035728)
      );
      this.rodAimbot = var1.get(
         S.d("NO5LIH0bEnXm4w==", 914828789),
         S.d("4nxerYY53ylCg8tRUQCntkuoRXA=", -605607838),
         0,
         S.d("fJw9lYbTPQDeSZ9AzxMWwDJ29KX9saVGCw85xoBAvffH9fQFYlE=", 1656759324)
      );
      var1.getCategory(S.d("0OhPqEr6WhQLsw==", 2100099737)).remove(S.d("a51skrux9x3YFSght2RuQyQllgJGLdmvieY=", -594836455));
      var1.getCategory(S.d("3LOY1XCHXG4t1Q==", 1999601628)).remove(S.d("bnc3EE3iLPO+I9NlRAi1BhoenAeq4K0vcuxSSj1qrxq7HlQK4sgchw==", -1519232354));
      this.anticheat = var1.get(
         S.d("Tsi6d5nIlLY7OA==", 974105131),
         S.d("bNi1PTcdZo8mqIUNTqsp56Pz", -1788793743),
         0,
         S.d("Z3SSQXduHBeVriTmh2VhulHrNW3gKB4QwYsXcvsnd3rX8NlV", -553693672)
      );
      this.antiInvis = var1.get(
         S.d("bG2llUBlWYgTbQ==", -156818267),
         S.d("dvt9IRxeOvS7PR+9asQRn7nGOfI=", 850302712),
         0,
         S.d("vCovjNQsEfjfPUezC8T+9BH7za1YXS1T2akjV20RAERiqrqf2SA=", -844491155)
      );
      var1.getCategory(S.d("66oIpsDFjqR+CA==", 138820754)).remove(S.d("fGY1IFXQHxByxTKEcL5BUgvHK5+puPB4z7cFTkccHVmJm48m", 778671612));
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
            .get(S.d("szOQV4z/CT6ugw==", -2037604948), var1, 0, S.d("E6ncuMrh7pzwEZHttfQjaQ==", 1245240854) + var1 + S.d("6eU=", 1366493170));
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
      this.registerExtra(S.d("1ic/lVJVxCBeUk9RWKO6mRC5qTU=", 1716622389), var1.getGhostHand().enabledProp());
      this.registerExtra(S.d("jcYu88H6moGUEIuXDnFfB83e", -1828504318), var1.getModuleHud().listEnabledProp());
      this.registerExtra(S.d("o6jbg6h8zMRpX/xq559kf3mspEiccAuFHVY=", -647244939), var1.getModuleHud().noticesEnabledProp());
      this.registerExtra(S.d("C8JpoxC4I0/gZu0c", 1460239780), var1.getBedESP().enabledProp());
      this.registerExtra(S.d("2peJa0pKVrMhzwZJCWqyuDRABRc=", 1537459880), var1.getPotionHud().enabledProp());
      this.registerExtra(S.d("gQ96zoAahiny6U3TS1jFk9pi", 674193274), var1.getTabStats().enabledProp());
      this.registerExtra(S.d("QtKZm1LoSzTowg==", -1557752779), var1.getOpsec().enabledProp());
      this.registerExtra(S.d("ujKirMJZa3hIDYuFttZgnMyMp7K6pcWTfm4=", 472006312), var1.getLunarSpoofer().enabledProp());
      this.registerExtra(S.d("HyVxtoqYlFg=", -365821253), var1.getCosmetics().haloProp());
      this.registerExtra(S.d("+48ERvqX2PddbUTy6DzRAwjjbKneGw==", 1114934344), var1.getCosmetics().wingsProp());
      this.registerExtra(S.d("O4kLwYOTUkm+CWW972CuFg==", -1130816633), var1.getCosmetics().earsProp());
      this.registerExtra(S.d("pJXiPPog", 748903334), var1.getCosmetics().petProp());
      this.registerExtra(S.d("RDjMrVvFcj8=", -1256212382), var1.getCosmetics().capeProp());
      this.registerExtra(S.d("fJGPwEp/yQeSySxSR5G6pBleOlfvSLn8A9vCOpXS", -515001457), var1.getServerRotation().enabledProp());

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
            .get(S.d("og0hKzm4Gr9M/g==", -1903334331), var1.name, 0, S.d("KfgpK18xzPtzxHLFgoO7wA==", 73276997) + var1.name + S.d("AXI=", 1122116329));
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
      return (var1 == null ? S.d("qIQ=", 199363022) : var1.name) + S.d("ArVZeMtB", 1826830682) + var0.getName();
   }

   public Property cycleKey(Property var1) {
      Property var2 = this.cycleKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(
               S.d("ywFijVnIvMZ+tbUxIRuDLE284y0c2w==", -1674603588),
               cycleName(var1),
               0,
               S.d("ArDAROArvzTGBoALWD6YKdRKu7bF4rJPTdLUI2u5TDZFgg==", 1762410993)
                  + cycleName(var1)
                  + S.d("7/ykk38BCAO/Co9JuPic15Fjdzcni0UoJPCDIkoF4VONZB0mN6dD74S/btYqT6K06FIQg73KScM=", 4695706)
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
               S.d("aKnxtgeNNG/9+E2IKX0QW1k0WyvDvA==", -160223136),
               cycleName(var1) + S.d("XWqzX3eYKBvCnHG6r9xMOQ==", 2047257768),
               new String[0],
               S.d(
                  "ebkCElRqnKq7RHjgP4y5VLEULUaldJXAeCrfl06y9F76zzQODbhOcXK+E38YxgS3TSAtIz8CeIKTvHxmVJXVusAUSBmmTN4BEkn1N1lGu21lbfhvWH2/MHAilBQrpUk+4zljnaEKt+U7j4Ab0ZIwNA==",
                  -822944073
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
            if (this.configuration.hasCategory(S.d("2Ma2r9bES97GDtcAqb8dmFEM/l620w==", 46455437))) {
               ConfigCategory var1 = this.configuration.getCategory(S.d("w/VgQVz9wvCRnGFXZFnOYnbyzR6ARg==", -603338102));

               for (Mod var3 : Mods.all()) {
                  for (Mod.Option var5 : var3.options()) {
                     if (var5.kind == Mod.Kind.MODE && var1.get(var3.name + S.d("CFtInd/3", 193725984) + var5.prop.getName()) != null) {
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
               var12 == null ? S.d("IbDCFx6i6S8=", -63626852) : var12.name, S.d("BCYiEw==", -1845727106) + var1.getName() + S.d("wVGr31oX", 230934467) + var11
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
         if (!this.configuration.get(S.d("yJTcIn8vx1LKrA==", -900419578), S.d("1g+ZcZTrCx0QpnvZVgnKNmsrPxPiHolL9nM=", 234519521), false, "").getBoolean()) {
            for (Binds.Toggle var2 : this.toggles) {
               if (!S.d("ehR2s2lbozWbxsjwFjlhPA==", -1426043406).equals(var2.key.getName())) {
                  var2.hold.set(false);
               }
            }

            this.configuration.get(S.d("7O+pBIYJxVOT6Q==", -166414313), S.d("Q4KliaREWmNfpmk9FrvdcSKGM4ZpOWPJYPc=", -1656060768), false, "").set(true);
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
         Minecraft var2 = Minecraft.m_20213497();
         int var3 = Math.min(Mouse.getButtonCount(), this.mouseWas.length);

         for (int var4 = 0; var4 < var3; var4++) {
            boolean var5 = Mouse.isButtonDown(var4);
            if (var5 != this.mouseWas[var4]) {
               this.mouseWas[var4] = var5;
               if (!var5) {
                  this.released(var4 - 100);
               } else if (var2.f_70816363 == null && var2.f_92501186) {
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
               } else if (var2.f_70816363 == null && var2.f_92501186) {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var2.f_28396371 != null && this.toggleSound.getBoolean()) {
         String[] var3 = SOUNDS[0];

         for (String[] var7 : SOUNDS) {
            if (var7[0].equals(this.toggleSoundType.getString())) {
               var3 = var7;
            }
         }

         var2.m_08508000().m_76360080(C_70106630.m_45291123(new C_22168528(var3[1]), Float.parseFloat(var3[2])));
      }
   }

   private void pressedKey(int var1) {
      Minecraft var2 = Minecraft.m_20213497();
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
            Conditions.message(S.d("4jJyAVeyHZCgjpDItks=", 58649009), S.d("dj2eywcBhB8jRnNCpoJ59TYP", -1207359791) + var7 + S.d("nTE=", -345884846));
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
            this.toggleSimple(S.d("IsbhnMYIbX3IqNVzAfOIQw==", -494279322), var6.getVelocity().enabledProp());
         }

         if (var1 == this.autoBuffer.getInt() && this.fires(this.autoBuffer)) {
            this.toggleSimple(S.d("Cj4h8nwZnGxbuaXzN0ddwQU8tvjNhw==", 345165924), var6.getAutoBuffer().enabledProp());
         }

         if (var1 == this.displace.getInt() && this.fires(this.displace)) {
            this.toggleSimple(S.d("/rM1b5IY8IAz6y2e+g7Vww==", 625555548), var6.getDisplace().enabledProp());
         }

         if (var1 == this.fisherMan.getInt() && this.fires(this.fisherMan)) {
            this.toggleSimple(S.d("3DP5pl/5ntv3L/EwkjJ6MddC", -760955162), var6.getFisherMan().enabledProp());
         }

         if (var1 == this.antiInvis.getInt() && this.fires(this.antiInvis)) {
            this.toggleSimple(S.d("2ax/buqNVzvjh5hbV5Rpi1eF+Tk=", 1620963613), var6.getAntiInvis().enabledProp());
         }

         if (var1 == this.anticheat.getInt() && this.fires(this.anticheat)) {
            this.toggleSimple(S.d("V8Jvy1kbrhzrAwNrghixCqsO", -1287389951), var6.getAnticheat().enabledProp());
         }

         if (var1 == this.aimbot.getInt() && this.fires(this.aimbot)) {
            this.toggleSimple(S.d("JpcDDRIzFvWAN98f", 70991710), var6.getAimbot().enabledProp());
         }

         if (var1 == this.rodAimbot.getInt() && this.fires(this.rodAimbot)) {
            this.toggleSimple(S.d("jlif+qy/DjYhrWuV29fRXT+pe8A=", -1456917999), var6.getRodAimbot().enabledProp());
         }

         if (var1 == this.packetLossDetect.getInt() && this.fires(this.packetLossDetect)) {
            this.toggleSimple(S.d("amWDMq87XoS6DRFZSr8iuGNOSCLpOu/H0mVb9HmA5iP7z1vi", 989955876), var6.getPacketLossDetect().enabledProp());
         }

         if (var1 == this.blockIn.getInt() && this.fires(this.blockIn)) {
            this.toggleSimple(S.d("qPnjUpEHmYjy0nuPpopGVw==", 2033813253), var6.getBlockIn().enabledProp());
         }

         if (var1 == this.replayRat.getInt() && this.fires(this.replayRat)) {
            this.toggleSimple(S.d("HsCrHNlkTkNyhKALWDBWEleSVOY=", -1372709471), var6.getReplayRat().enabledProp());
         }

         if (var1 == this.bedDefender.getInt() && this.fires(this.bedDefender)) {
            this.toggleSimple(S.d("tiX5MKFb0tyxtb1g2X9b/kpWPm2XflZP", 1335658559), var6.getBedDefender().enabledProp());
         }

         if (var1 == this.nickHider.getInt() && this.fires(this.nickHider)) {
            this.toggleSimple(S.d("ZGuN8JOjU553CT4ixB9m3JbGpg0=", -1386435571), var6.getNickHider().enabledProp());
         }

         if (var1 == this.statusTracker.getInt() && this.fires(this.statusTracker)) {
            this.toggleSimple(S.d("tmlC8HqoBQ7BZX3zYkIZZBMqOXFeg8TF/SQN9Q==", 430218082), var6.getStatusTracker().enabledProp());
         }

         if (var1 == this.autoLeave.getInt() && this.fires(this.autoLeave)) {
            this.toggleSimple(S.d("tEENvfPuXmg39P7pG4Pcl+J8X3o=", -1109335389), var6.getAutoLeave().enabledProp());
         }

         if (var1 == this.buildLimit.getInt() && this.fires(this.buildLimit)) {
            this.toggleSimple(S.d("zX9h1EfnuFO6xQLvYwcKwnaVz5pyBQ==", 524106156), var6.getBuildLimit().enabledProp());
         }

         if (var1 == this.trajectories.getInt() && this.fires(this.trajectories)) {
            this.toggleSimple(S.d("+cixQcEsKPiq/TtdRC4J/aiuaKwCV2Q9", 1482367854), var6.getTrajectories().enabledProp());
         }

         if (var1 == this.autoChest.getInt() && this.fires(this.autoChest)) {
            this.toggleSimple(S.d("u5VhanvEhhzuFbKN1porsFEwasc=", -1908116534), var6.getAutoChest().enabledProp());
         }

         if (var1 == this.invManager.getInt() && this.fires(this.invManager)) {
            this.toggleSimple(S.d("nqA+0tEE6yCMZI442ztuWQQ0BgLIzg==", -1257624694), var6.getInvManager().enabledProp());
         }

         if (var1 == this.veloBuffer.getInt() && this.fires(this.veloBuffer)) {
            this.toggleSimple(S.d("4zWM8qb9GCjQ2GlhpA9qrxjcv784mA==", 295981645), var6.getVeloBuffer().enabledProp());
         }

         if (var1 == this.stasis.getInt() && this.fires(this.stasis)) {
            this.toggleSimple(S.d("Ah8j/FM+8nUj2zIZ", -76393735), var6.getStasis().enabledProp());
         }

         if (var1 == this.clutchAssist.getInt() && this.fires(this.clutchAssist)) {
            this.toggleSimple(S.d("x2gMBfQW5h2AFqqYPs6g4ObJqAl8k4cHu34=", -1457783252), var6.getClutchAssist().enabledProp());
         }

         if (var1 == this.fastMine.getInt() && this.fires(this.fastMine)) {
            this.toggleSimple(S.d("0dgHUipwoJPkdfWWxZKZ7hGq", 551620180), var6.getFastMine().enabledProp());
         }

         if (var1 == this.bedNuker.getInt() && this.fires(this.bedNuker)) {
            this.toggleSimple(S.d("QL6+p0ua0qhQG/UaxCPyNQTK", 1045581552), var6.getBedNuker().enabledProp());
         }

         if (var1 == this.aimAssist.getInt() && this.fires(this.aimAssist)) {
            this.toggleSimple(S.d("Znwlp5yliBGzfuGxk+INcYjNeA4=", -1917205814), var6.getAimAssist().enabledProp());
         }

         if (var1 == this.autoClicker.getInt() && this.fires(this.autoClicker)) {
            this.toggleSimple(S.d("oSraPRHVy/jgynTOnUeswtBGJ9op2DCg", 1364981886), var6.getAutoClicker().enabledProp());
         }

         if (var1 == this.autoBlock.getInt() && this.fires(this.autoBlock)) {
            this.toggleSimple(S.d("AQaXrIoRvUdZ2znMqfyu+G3AjSA=", 1869415506), var6.getAutoBlock().enabledProp());
         }

         if (var1 == this.rankBegger.getInt() && this.fires(this.rankBegger)) {
            Property var12 = var6.getRankBegger().enabledProp();
            var12.set(!var12.getBoolean());
            this.configuration.save();
            if (!var12.getBoolean()) {
               Conditions.toggled(S.d("4Q97tYIYpSHIPSbSpp5HhY4+UET+Vg==", 894052513), false);
            }
         }

         if (var1 == this.partyDodge.getInt() && this.fires(this.partyDodge)) {
            this.toggleSimple(S.d("f8655MJM/MzII0SfMAdRYY1ki1MRhQ==", 1448791808), var6.getPartyDodge().enabledProp());
         }

         if (var1 == this.blockCheck.getInt() && this.fires(this.blockCheck)) {
            this.toggleSimple(S.d("LQwhQFKcEGoGGnn5VX94Xk5S6QmfKA==", 1357677757), var6.getBlockCheck().enabledProp());
         }

         if (var1 == this.bedWars.getInt() && this.fires(this.bedWars)) {
            this.toggleSimple(S.d("egmvZZcOeu5qNnONf8mQmQ==", -104495146), Recovered_1i.master(this.configuration));
         }

         if (var1 == this.timerWaterBeacon.getInt() && this.fires(this.timerWaterBeacon)) {
            this.toggleSimple(S.d("QT0uecOH/4t70Q8f9qxc5b7CllFHM/z181hBApGfuF75PUBk", -37277104), var6.getTimerWaterBeacon().enabledProp());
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

   private static void toggleAntiPearl(Recovered_2o var0, Recovered_12 var1) {
      boolean var2 = !var0.enabled();
      setAntiPearl(var0, var1, var2);
      Conditions.toggled(S.d("wAFAu7YN7hPF88IYMMxxNGID", 1347509902), var2);
   }

   private static void setAntiPearl(Recovered_2o var0, Recovered_12 var1, boolean var2) {
      if (var0.enabled() != var2) {
         var0.setEnabled(var2);
         if (!var2) {
            var1.restoreSlot();
            var1.reset();
         }
      }
   }

   private static void toggleOverlay(Recovered_41 var0) {
      var0.toggleOverlayVisible();
   }

   private void toggleSimple(String var1, Property var2) {
      boolean var3 = !var2.getBoolean();
      var2.set(var3);
      this.configuration.save();
      Conditions.toggled(var1, var3);
   }

   private void toggleRenderDistance(l var1) {
      boolean var2 = !var1.getEnabledProp().getBoolean();
      var1.getEnabledProp().set(var2);
      var1.sync();
      this.configuration.save();
      Conditions.toggled(S.d("igJ1Hwdq8gYxS5ofAFU1aOC+VwUPguPCKsmUjo1GFVQPUj6kRMIgsFEo1Ks=", 1429043505), var2);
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
            S.d("ero9dd8RynKLsA==", 384481643),
            var2.getName() + S.d("nmETo13tmr7FKHLb+og=", 649310437),
            false,
            S.d("IZCh1HioWhyi6q7y8C55WDg9KC+cqDTwtzYrmg==", 345292790)
               + var2.getName()
               + S.d(
                  "+sys3t4GgQm9I43nt5ESQrcr5Iet2UsEovhADhwtZphdSJ/Be+8pT7sC+54LBDZvsua5WkxjVnghqv0Zdx9mnCDlRe4+k49CoBDITBWTpwK4dgelkl1+NYf37cJO28rglmhOdQff1e3R5nHIMyUqJA==",
                  1023069853
               )
         );
         this.doubleTap = var1.get(
            S.d("XQe3pEP4SPyzrQ==", 1679325199),
            var2.getName() + S.d("lblp2UkL7Sx6tr2J4olCKPMt", -984338777),
            false,
            S.d("/q7NT58g5C/OSX/RI7hRZrutJsQ4u8/HvhUHZBmyETGzjYeK0NE8sgDqXVmYj3uaLndYpU9lwqcByg==", -585268235)
               + var2.getName()
               + S.d("Fa5LlQpuIfzLnZwqzYiWiX+ohFW3XzRx1bL5c0AA0fE3tz+dxmrcpk6HZEwyFrMbfm4W6rG59ixL45+BGoRym+poq+X30rmg6M1sjY8q", -1184259461)
         );
      }

      abstract boolean isOn();

      abstract void set(boolean var1);
   }
}
