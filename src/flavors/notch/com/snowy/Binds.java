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
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_1k;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3y;
import com.snowy.z.n;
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
import net.minecraft.obf.*;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class Binds {
   public static final String CAT = S.d("JGb5x+uKsQ5/4w==", 1142024761);
   public static final String CAT_CYCLE = S.d("IwHzqPP9yoGfGB6R5SDqlq6yn2i95A==", -1547852043);
   private final Configuration configuration;
   private final Property clickGui;
   private final Property toggleSound;
   private final Property toggleSoundType;
   private static final String[][] SOUNDS = new String[][]{
      {S.d("O3p9sLAaiGineQ==", 891238414), S.d("Rst/mNqJvaLnB0K+rDrnEXza5tUN2caR", 362743556), S.d("cOd9dGxS", 435109384)},
      {S.d("ttbZN963TMScqQ==", -942073879), S.d("IVhxDMTYC3oLf8er03K3T/OveF0=", 1892480196), S.d("kk2hG1zw", 93080840)},
      {S.d("To4kDtI9", -1019565685), S.d("nIdeJRNWODgDgr2u9oV5CMwIfg4=", -1475844312), S.d("8qK37WfO", -1195448142)},
      {S.d("2t5l+etV", 1760844474), S.d("VVjAcRArORO+rp8jXMxJ7WBRTHA=", 686687650), S.d("lBwnsa5U", 1146852573)},
      {S.d("ZqEKWbNR", 1073689140), S.d("3tiZUKRaF80lLm3E+3kNgQ==", 1996308290), S.d("NrYjo+XV", 127458201)},
      {S.d("bm2Y5r9vmRI=", -1048444421), S.d("OSmiJGKtwLGoOp2VFo5rikwe", -144731361), S.d("UtbQiaaz", -871977600)},
      {S.d("IR8lRc/PpXo=", -1725467762), S.d("dOtI9z/UIARoYWZTyLxnbvDD", 1970025591), S.d("3OXzl+gy", 1040730113)},
      {S.d("IrV6tDa8", 1452456951), S.d("J32BJMRPemf7n5TY+ZY/e67CRudtqWO/eqrK87CzqsFAQgA2zWb2nKnb", 492947285), S.d("l4RsDTQv", -1245570462)},
      {S.d("x8QfRF0JRGQ=", 948342700), S.d("Y+PxOBTUtMEoI3J6knduG5Gez0/ggX3LfAeaftct1/k=", -605671415), S.d("cF+Q1P3y", -1045676132)}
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
         S.d("H7ky7hZ1g97O3A==", -220433348),
         S.d("KOMqGBcoKftc2LJnN8SzXQ==", 695383503),
         0,
         S.d("dLxWoTa4OiI4UPF8sX1KBldNlx5c2BaBasvA/ud7HrZs00nzriM+iB+poTqcz5bdmtuSI/Ayv9S+WUdC", -1265978259)
      );
      this.clickGui.global = true;
      this.toggleSound = var1.get(
         S.d("0meVYNykHpr/fQ==", 1261034930),
         S.d("ld74QrUkPRf3bm9Un/AbNHmazZ7tx3aH", 386941514),
         false,
         S.d("vCtTtDxn7JxFVEWH673dCybTUmsqPT/oQ6DGKCNEK4mB/1wFVHsswyKf7evS8JyXD3+G6Ua63ANJ6zI4l3Ku8eBZ5rHRCsZslvQ=", -2068448950)
      );
      String[] var2 = new String[SOUNDS.length];

      for (int var3 = 0; var3 < SOUNDS.length; var3++) {
         var2[var3] = SOUNDS[var3][0];
      }

      this.toggleSoundType = var1.get(
         S.d("q7FEcJqVi/rZnw==", 78491362),
         S.d("ZhiR5u/VuX8t2/rq40EcOhYLDODNdbwImtq23raKYKYp8Q==", 1259624053),
         S.d("y59S+zUEDdgbxA==", -793458187),
         S.d("RIvCrRU5Rhd37WI3asR1HilksvTkgp3f8+FWZLDU+bLRpA==", -689015305),
         var2
      );
      this.antiPearl = var1.get(
         S.d("WOp4TEJn9u6H7g==", -2120454849),
         S.d("4nUo9tfHWNTwys/Dhs94oaUV", 1131760770),
         0,
         S.d("A5tYhIehyK9I/aVWSJey0j7pIhEHvcdWswx52gCDtvGGeUCc", 618392770)
      );
      this.overlay = var1.get(
         S.d("Tbk/L6m1J5IYxw==", -1263201937),
         S.d("WfRUW5qQdtHaf7erYR0=", -1258613540),
         0,
         S.d("xDhK+dGucObZ426KDYnF2C5gXXRas4Rg2BFY2TH44JTf1maeSR+ySw3pDVI21ZKIlMO51VhXGWHgHg8xy15C6Ufm", 2101635166)
      );
      this.renderDistance = var1.get(
         S.d("MO/W5KrvRcEw0A==", -1298530274),
         S.d("0776Euz4V8QMhpAGXj/Qp4OKWA3ucAViy2lo3hzELXhDd0v+7uFhVdp3rJA=", -631727333),
         0,
         S.d("iiA+L8yeHsSY6F+OyhRtYv0ACLtzJlch9hbNsLC1paG9rq1DGFD3scJLETSnkPVzGe3CoxW2Y6pgKGoAu+M=", -462523840)
      );
      this.rejoin = var1.get(
         S.d("pRn0yZqaEW2c1A==", -1051698312),
         S.d("aiDatd0ZmrQJQ+0O", 1426561715),
         0,
         S.d("Omul96zs0Fco3kC2+ku836JtsC8OoAlvAbIk7ZdTXNCmNvGLUFlcsr8tHUultg==", -427052806)
      );
      this.voidResources = var1.get(
         S.d("E5vCZOmZv7mQFg==", -1512146801),
         S.d("lxnKY496b1fbX9AzAh2GONUmiIONYTAphJ2zeQ==", 1308712077),
         0,
         S.d(
            "f9oJePWo4YBFFfzDXz7/AYnnYu80f6UBiOodJA/bsdHxejrQrne6t+jJRlhkqruUGBt60TnI83BiivHi/e/kvGsGoR1Xc5MjejCATACgGjJ5BE9KaLdE6DfPKeSIf2uYADmzrw==",
            -419273988
         )
      );
      this.timerWaterBeacon = var1.get(
         S.d("zV2Kp0MfbfTa6w==", -1249530720),
         S.d("hGINZLt+qSuJSLry3mIG/sUNBnSJskRTcbX5UGHZ4W7ow0m/", 958186561),
         0,
         S.d("8vAO3Q41HMHkgWtBj48rVtMbsRMXMW7dKSrAblB30KooF7zNM9bQC8Zeq30p4am7Qa0lG0t4", 849118797)
      );
      this.blockCheck = var1.get(
         S.d("iJWgXPy+fkm07A==", 487830299),
         S.d("GZktUbS7wMAe/yXKzPPU7TgWFMSfJg==", 1054268545),
         0,
         S.d("v10HSqHXwzQKlSdXb7TN5rmP9Msv1NZrRzovO6kW9t+O/S3m1w8+Lw==", 1768166676)
      );
      this.bedWars = var1.get(
         S.d("Q9YNsrKpySjPMw==", -552862657),
         S.d("VdliDsjR554c9tH7KfT81w==", 1224549866),
         0,
         S.d("943AS866x7uqWXQPt3Uudj4jVqdtmEknUBAzD01yj3cRXQ==", -2056221329)
      );
      this.partyDodge = var1.get(
         S.d("ndv+x2kcdlxfLg==", 922809155),
         S.d("6PeACP20ulBB33+9pyVzEzwIcC8bRw==", 1225390561),
         0,
         S.d("ssotGKEw9c/shjzFcuZDNNeFoHTkVGl0fjptPKKTCrJWznv8GbfnRg==", 165175631)
      );
      this.rankBegger = var1.get(
         S.d("BhpgPPYxEyu1gw==", -2107266975),
         S.d("a9rVPYc3VSB9hbsqFxXkKlzqZKnchg==", 1103295480),
         0,
         S.d("TRgwobL5PDCCGxiM1NGagND0jZ5wAewZFQT5Auf5K1+0nKoIQop3Rg==", -1261752302)
      );
      var1.getCategory(S.d("5EEdeWJNfGb05Q==", -1665617453)).remove(S.d("TRdCo6Z4Ed3ZxJjy/PIHW/AWs5DKhyMx", 1878059125));
      var1.getCategory(S.d("RGA00Iv7POqRAg==", -1831251714)).remove(S.d("1ddsT8XP/vJ33EQszEAwM3ese5mCR9EtwBmFlw==", -903408460));
      var1.getCategory(S.d("/XgjvTicx2y17A==", -1181594763)).remove(S.d("Ifdu+3DLFhDuRUDGMMTjIfz4fGJnnRHO", 932834615));
      var1.getCategory(S.d("Ld50VhRtYBlSWg==", -1615542342)).remove(S.d("smX8lAkUBTgJvfjgBermXYBUG7gPszXw+lVJYssofNc4ixIZK3g=", -570226547));
      var1.getCategory(S.d("a9Hs5Xa/Cy4tgQ==", -1072413764)).remove(S.d("PFufE093oVBBQFwKvzkHaNg0pwLO8g==", 1143123235));
      var1.getCategory(S.d("kPbFiWJ1VqdnOg==", 179565403)).remove(S.d("7vweORXP5MqrzxeyUTtho9ZL0I12/Muj+obaT06crsDu2BOT", 347043693));
      var1.getCategory(S.d("SL01JkcPttEXCg==", -580937461)).remove(S.d("fMHlAjE17HGNni57caI=", -1703211928));
      var1.getCategory(S.d("lTWB8EGk9B9uSA==", 285120080)).remove(S.d("exgKT2oHPJo7hbBNuMx/F9k6hZ3Xo9CTdntgWw==", 2067027606));
      Property var4 = var1.getCategory(S.d("i7mKJZnJTR8W9w==", -950609096)).remove(S.d("3N2QctLnLe6BfD/MjKI/OMtXqfC5Mk6vA9kY2Lxp", -326067218));
      this.velocity = var1.get(
         S.d("gniwD90tqmugjA==", -1035499782),
         S.d("BC+bLm6497F6wVd22AGCjQ==", 1300014423),
         var4 != null ? var4.getInt(0) : 0,
         S.d("Ur+5wF4XeZMXnK4++xqNKMKoPo46hFnt4aV90f/ng6o4yA==", -2115548834)
      );
      this.autoBuffer = var1.get(
         S.d("QElV3KMkUcScgA==", -1582512998),
         S.d("/0J2L+0VOhftZcnVHyX7FrqQWCVhXw==", 108278691),
         0,
         S.d("IE3s8maUnw7QF2kE0yK+7yZE6W/vb3adAAXKkK/sbaoFcrCMSr5j2Q==", 472306682)
      );
      this.displace = var1.get(
         S.d("1Y2F7hiHacRknQ==", 1197832434),
         S.d("N2ZQewfXIYBTQ1llwqwWow==", 1651761872),
         0,
         S.d("BFADFTA382GhtqTL/tpBQyoOq9U32Pg0FOcoeG/Jk2Q7LA==", 1101263277)
      );
      this.fisherMan = var1.get(
         S.d("8du0YX4e9o0Dzg==", 1354380511),
         S.d("XworDZrMNwP4ai86/NmIsijM", 1545918996),
         0,
         S.d("bXEnGopwx4VWwYkuniL1m4Er3B/xhqF9T8rk2+YSBo3yGtI7", 649860665)
      );
      var1.getCategory(S.d("GgfnI5C7xgDiMQ==", -1207923698)).remove(S.d("GyezsRZRAdhedlhWnOtHDA==", -127935512));
      var1.getCategory(S.d("FzP/KH9T2Y63cg==", 538094887)).remove(S.d("D2outMt5LvPJdsB4cW4HT3lUOWk=", -1449473595));
      var1.getCategory(S.d("PigyiQnN71AWzw==", -77282053)).remove(S.d("7S3ZRMZVfkUK8yRJBVpNgEtxnok=", -1237348328));
      this.clutchAssist = var1.get(
         S.d("OR+W16du3M3l3A==", -1131266653),
         S.d("9rhChz2bFqyp93RzZp6wjeulV73TB1fv/dg=", 1618229235),
         0,
         S.d("8wjmfIOxwfmIgRmxrXCVOLAcxejhPuy5isIpW9KClarDm7TLBjTF1hoe+uw=", -193151261)
      );
      this.fastMine = var1.get(
         S.d("TESOB26XB+8wew==", 495432566), S.d("TwpbVKIaMk7xZ03IY3f0p9wk", 308377129), 0, S.d("dRMbk8hk0gOVFDmEk1+Qq4cQ1F3U2XJ1tQUUe4/1dbL1pSO8", -53973169)
      );
      this.bedNuker = var1.get(
         S.d("jnfAIOemnzx1WA==", -87064418), S.d("mjfI2NEhtmw0asu3XycMJmRI", 1915831607), 0, S.d("PjoaNoDgQcxpIjOozu6p9Ujm0LSVaSYq9lwxiMns14GyRoGV", 405414359)
      );
      this.aimAssist = var1.get(
         S.d("ocU4K14pD5KKhg==", 1110285116),
         S.d("Ga/Y1SSPSR/cWg0xVGu5U21E6mc=", -631240474),
         0,
         S.d("RaJS8wwA1yLYX7mz9ahxj2OQ/wYfHzU+U9IWgRtJveszR6QyxoQ=", 1291805211)
      );
      this.autoClicker = var1.get(
         S.d("wix8paASlCeB5g==", 1339387613),
         S.d("azLFGSC6n+aO3nKdSnDynNjMuw9SeYWq", -1163946765),
         0,
         S.d("jZl/Fev6n1Rc1WAtaiOmQACNGSl+NYVYdIZ19QCcj3J3YTWxEmP3vOo1", 1032299781)
      );
      this.autoBlock = var1.get(
         S.d("cvdakYQIxrXqLw==", -582228202),
         S.d("vQ1NOVYz7s2IqqW1cth1BPhHV/w=", -872642992),
         0,
         S.d("TxB3JS0MUIC2b/0nxvAHtRrjwj5fVlvo4AG+GAXqKsUis5nb6ZI=", -11992885)
      );
      this.stasis = var1.get(
         S.d("Ke7eWp46bPfg1w==", 1301446352), S.d("rLlD19dwAX3EI9uZ", 1747524147), 0, S.d("XSzPE8bCNqsDtDrccIi2/GeSsoGUFU+GgziBq2lv", -114668226)
      );
      this.fly = var1.get(S.d("dNx81A43w49WuA==", -747996230), S.d("icLwQoo4", 1203934675), 0, S.d("AxhJWCD0iHx6zREH7Vw87mgz9w4c/U2z", 981106101));
      this.veloBuffer = var1.get(
         S.d("73uLASQ0GDfRSQ==", -581983487),
         S.d("YITzQCC+NV9g9Skg7Kcm5e7b8H0Qpg==", -431448805),
         0,
         S.d("XAU7uVNaKJIyJ885ptMEcpqSCCrdodzweRJ/gmgrDUtykR8VmrZ5Zw==", 2112657357)
      );
      this.autoChest = var1.get(
         S.d("rgfmPI71FQCPew==", -115003009),
         S.d("I2iworQxazbQRhfuCt6IdRMs/5A=", 873246936),
         0,
         S.d("siOLZS5dFbRIO3a96kko03pY8tivGcq2f8rzFaOS3V7jNalG5dk=", 1884410033)
      );
      this.invManager = var1.get(
         S.d("jYEIwGP/6azCNQ==", -1255846818),
         S.d("WklLGhFBuNEobSWPM90KpeiMwZbrrQ==", 563775157),
         0,
         S.d("JJWF1vbf3boP3BRkC55wyHy+pSZAk+0vz7kpk+vUF+shEMOv/67TLg==", -41476429)
      );
      this.trajectories = var1.get(
         S.d("J1tB67qglXs/kg==", 54086891),
         S.d("/CvzjzgXqR+AO4ikam0la5APPXJ4NRo/", -114456578),
         0,
         S.d("5+SdRFIJsL7NIT+YBCKXjzn5v+lg4W+bd3OL15gz8vKhRF7ZQlYpzAol", -1677350494)
      );
      this.buildLimit = var1.get(
         S.d("ofqqFLyab8Zb9A==", 414073165),
         S.d("cax9j94EjVrW09isq88d406KdlcxEA==", 1289005417),
         0,
         S.d("T3ov1MDPtkzk+ZHKsMyEqEB9MSS3KFL0GT+R7jJOP6dHUROG+qgb6w==", -474621391)
      );
      this.packetLossDetect = var1.get(
         S.d("iuGbFB8zw43UpQ==", -1852865061),
         S.d("aW8oL0sbG+UPgyKu0/KoNLE5Dojy2JLyYhpNOXh233i2gJtj", 105616768),
         0,
         S.d("BlUYciF0FAx/LXE2mdQOyP3w9UmERK0WECTL7CVpzT/eAKRf8/xjGu+cU1kjfORmuD4NNFt3", 2103302590)
      );
      this.blockIn = var1.get(
         S.d("o1iqdJzTBRafpA==", -1837995272),
         S.d("NZSysH/CPDoK33XLuzLtnw==", -893761371),
         0,
         S.d("vhpPnm1Yyumjo6jhjrgaQVOdjDYuLeMYfcSAeFxLaSfYC/SLRYZImk7CMGKkXSnhNj4=", 961486036)
      );
      var1.get(
         S.d("badfifQZxI2PBg==", -1013739401),
         S.d("W46v6Z+liVdQteaT3Y4tDbMVh3l7HrriaFjTy4j+", 1502264202),
         true,
         S.d("A/XUy7zHFkxawTT8/ggZptm3FTmouj5mK3Fj/vKmniyY+SrDDTlKeeTgIG3qrApGAbOqC6x7cSJVfV9hGh4LN673agSPeYDeqkdOpNi0AxXLlFD7", -838326893)
      );
      this.replayRat = var1.get(
         S.d("k/Zcx6zPugqBaQ==", 2007789400),
         S.d("4jm9ZdIxHyZUsUqppFZzD/77v5c=", 1884180060),
         0,
         S.d("Zg1XIHNq0z5xM2gfZCgY8RQnEk1jpr5P4+V1WKCjH9lTYu2hdx0=", -528990652)
      );
      this.bedDefender = var1.get(
         S.d("baNaxhB13RzxQA==", -734576269),
         S.d("x1bknCAT0u+hMiX0F8JmsY/wiTerDV/X", -283732299),
         0,
         S.d("U/nb1W7QanXJmKlotDufpRW/f3CAn8oxnHE3v/iWiQHA9Fou9Gb6jSYs", -541023755)
      );
      this.nickHider = var1.get(
         S.d("obbx1jKvZsDO4w==", 824310237),
         S.d("ehocGEIK7iKLlXDxD8qlkxm7C6I=", -1751718038),
         0,
         S.d("dvewUkmUokbyP43nNdwMwmjcREwPnpogcH6bWhdFd0LOWFeIEFs=", 1060505215)
      );
      this.statusTracker = var1.get(
         S.d("HGnFPEgAl7S2AA==", 352148303),
         S.d("jQ7c/goF3HhE6hi+Scq6olO4fP4ysAXFBs5FyQ==", 858958813),
         0,
         S.d("TVve9wa7uv0mTzYsKWH5p/yw8qLh/OpaHeOd8JRGPYoks4o+47xjqqyl8IZK6w==", -1785172898)
      );
      this.autoLeave = var1.get(
         S.d("wEJ40tdHVDnEQQ==", -388676146),
         S.d("4vWjEeFpm2yjel9H31H05JE7Vo0=", -590956544),
         0,
         S.d("Dy9yO+yMztYxEU7si3o7m6hSEf9ACvFj0PC0qKREold+Qj9QD8M=", -1417011633)
      );
      this.aimbot = var1.get(
         S.d("/WsreGb3X3/C7Q==", -1090493293), S.d("Gl0v7NapxuU3s7Fn", 875961869), 0, S.d("qmNC10VEatzS8u5bVIcMnopo/AXPDZJEzDCIzBOQ", 1800784743)
      );
      this.rodAimbot = var1.get(
         S.d("E5ZJFLdBmXayIQ==", -1467898699),
         S.d("Ejjj++2wAjRUfZMdHkGKz3guMSM=", -498921576),
         0,
         S.d("a8zsdOJX1EY0LWOpHXu2p69h5nQsj9WI3PZgBFoi2nrCoTOlwtU=", -1316330735)
      );
      var1.getCategory(S.d("T8PSg2jZVgGsJQ==", 1576642360)).remove(S.d("PlNheizNogmqVhIylenYnuVuZJ1vWpGldN4=", 46593083));
      var1.getCategory(S.d("cD+hUqISSBFz/Q==", -1897849244)).remove(S.d("XofmT24RVxSJfu6gJJ+6OUlHivo0bcXfLqXjNWMz0GHdOeGCJkT5Xw==", 1118349421));
      this.anticheat = var1.get(
         S.d("thfX+kKDAgpPIQ==", 962725943),
         S.d("KbQUjDVUtW2UosVxUwq8G/v9", 1997523760),
         0,
         S.d("TsvofNJNlL3TNOHIjfGSThHZnMwIvrZdcUwgLl7c5obx5B8Y", 1716008891)
      );
      this.antiInvis = var1.get(
         S.d("UsyWKB5lzS96rQ==", 96892931),
         S.d("NU1SAOvDgdNsLsAelZ3UjZx5dFE=", 1348569923),
         0,
         S.d("Of2jN1EbhX4Av8z+8IEKXFSEzyYwSzJh7LmZ9+DwDtyXei36JpU=", -1172563023)
      );
      var1.getCategory(S.d("+gSGGv6J4swt5A==", 151838422)).remove(S.d("HLh7J33avgaDPhiooVBfV2jVK/RNY303ZY+KuGtKkSJ2XqeQ", 864476638));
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
            .get(S.d("W8kGLw8eVH/6hA==", 556773013), var1, 0, S.d("gxawAjLUK6HKYa1LOEiflA==", -1650217562) + var1 + S.d("OHY=", 881434690));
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
      this.addSimple(this.bedWars, Recovered_1k.master(this.configuration));
      this.addSimple(this.timerWaterBeacon, var1.getTimerWaterBeacon().enabledProp());
      this.registerExtra(S.d("+2M6uqdHv2oyCwXSxWF7aAWjm0g=", -666542785), var1.getGhostHand().enabledProp());
      this.registerExtra(S.d("SDHyPTVVOc01J0e0rryI8uW0", -655154359), var1.getModuleHud().listEnabledProp());
      this.registerExtra(S.d("eEheuP9Y+nxbofrFtvBpYeChvkU9mheuu+U=", -181965838), var1.getModuleHud().noticesEnabledProp());
      this.registerExtra(S.d("gGDA99yOkjrPyAUm", 2135533832), var1.getBedESP().enabledProp());
      this.registerExtra(S.d("hhRAsU7AbEQN2IzP3RdsXS9tYUk=", 1584571125), var1.getPotionHud().enabledProp());
      this.registerExtra(S.d("hhNCt8CwvFr8arodPhAuKu46", -1025428706), var1.getTabStats().enabledProp());
      this.registerExtra(S.d("jKq41ny7/MXb0Q==", -462565146), var1.getOpsec().enabledProp());
      this.registerExtra(S.d("T8z1qFB7uF0EywxqejbASg9RzD11WZ985tE=", 543370253), var1.getLunarSpoofer().enabledProp());
      this.registerExtra(S.d("EfxXK9nzPgg=", -681998095), var1.getCosmetics().haloProp());
      this.registerExtra(S.d("glupG8j8h3lxMYgPT+mOqhkOFJPLoA==", -372818311), var1.getCosmetics().wingsProp());
      this.registerExtra(S.d("Mfp/oZT0Injc7l/nRIfw4Q==", -772463115), var1.getCosmetics().earsProp());
      this.registerExtra(S.d("sJtiStbG", -1589102149), var1.getCosmetics().petProp());
      this.registerExtra(S.d("8f4zqhikxKY=", 1442332441), var1.getCosmetics().capeProp());
      this.registerExtra(S.d("GOtEykhiYJ02arFn5unUI7jLtEpBJDQ3S7jNZw41", 1553962671), var1.getServerRotation().enabledProp());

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
            .get(S.d("nPYJg90ZcEx5pQ==", -2061661522), var1.name, 0, S.d("vX21Vu+Djr3A/yx15RlaQA==", 2027613665) + var1.name + S.d("spY=", 503491932));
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
      return (var1 == null ? S.d("iBg=", 421738627) : var1.name) + S.d("73Z64vs9", 1568143078) + var0.getName();
   }

   public Property cycleKey(Property var1) {
      Property var2 = this.cycleKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(
               S.d("WSjyQkLzzPUzB2vg+cVxGySZiW/htw==", -1275324457),
               cycleName(var1),
               0,
               S.d("QQ7cuYTEF8+slyl9AWdSjJhRsQGpc0+JJRrW2SxiHfhVqA==", -857709818)
                  + cycleName(var1)
                  + S.d("cvYoDvJTGuagD+pAYEFpQKY6qFU9sgfxL0IVwo5LC0pbxiyKLm/taF4e4wieSlEgEHmHmqcXK7A=", 509487853)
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
               S.d("axOpYY/ERpyM+VtEo3+FAnxvVh2ngA==", -574182348),
               cycleName(var1) + S.d("YJozuMGQE+8/pjQLcE6EVQ==", -1181105946),
               new String[0],
               S.d(
                  "yWhOkYJx9Z7utE4JiE0BO53M6Xw4lU1j9CAzvGPipKiUvr1o7Kwg7cObwFX3uqiqCxuh2y0ip1V3J7z4zrMX0FxFmjJzaC0BYUlQJqXlHxM63VHGRGbHmG0IAY/rYuXvLDitFwM4fWTotD+yrH4+gw==",
                  2093590356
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
            if (this.configuration.hasCategory(S.d("wjmnQqgceLUJqacbJbNSJMH4YH7umA==", 493127197))) {
               ConfigCategory var1 = this.configuration.getCategory(S.d("4jcuqSugqhx+hBF8Hcc7GOz2Xggf9Q==", 2098121377));

               for (Mod var3 : Mods.all()) {
                  for (Mod.Option var5 : var3.options()) {
                     if (var5.kind == Mod.Kind.MODE && var1.get(var3.name + S.d("I/4ZLKMq", 1219835110) + var5.prop.getName()) != null) {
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
               var12 == null ? S.d("4+J9goFFbSs=", -2008252597) : var12.name,
               S.d("7/qAIA==", 1940022974) + var1.getName() + S.d("1UKYWhQL", 1239547040) + var11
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
         if (!this.configuration.get(S.d("qGRialkDAO1mmw==", 1278112039), S.d("5ev7x3IhGbVzpVeTcDTZkrFpVlgN+ab/Jok=", 1874574533), false, "").getBoolean()) {
            for (Binds.Toggle var2 : this.toggles) {
               if (!S.d("+sRTVruhvdhdA04b/GSBZQ==", -517910145).equals(var2.key.getName())) {
                  var2.hold.set(false);
               }
            }

            this.configuration.get(S.d("GtWS2V1kzXhcVQ==", 318926395), S.d("4cH/N6VSahlZ9sUVj/ql4fyQ/W5g/wmk/o8=", 1956453780), false, "").set(true);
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
         ave var2 = ave.A();
         int var3 = Math.min(Mouse.getButtonCount(), this.mouseWas.length);

         for (int var4 = 0; var4 < var3; var4++) {
            boolean var5 = Mouse.isButtonDown(var4);
            if (var5 != this.mouseWas[var4]) {
               this.mouseWas[var4] = var5;
               if (!var5) {
                  this.released(var4 - 100);
               } else if (var2.m == null && var2.w) {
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
               } else if (var2.m == null && var2.w) {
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
      ave var2 = ave.A();
      if (var2.h != null && this.toggleSound.getBoolean()) {
         String[] var3 = SOUNDS[0];

         for (String[] var7 : SOUNDS) {
            if (var7[0].equals(this.toggleSoundType.getString())) {
               var3 = var7;
            }
         }

         var2.W().a(bpf.a(new jy(var3[1]), Float.parseFloat(var3[2])));
      }
   }

   private void pressedKey(int var1) {
      ave var2 = ave.A();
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
         Recovered_3x.onKey(var1);
         String var7 = var6.getProfiles().onKey(var1);
         if (var7 != null) {
            Conditions.message(S.d("P77oAvciPdKaptT+bF8=", 798452428), S.d("ZWs6E6cG4+snNo+JN5jp0XXc", -641611058) + var7 + S.d("iNk=", -1678605425));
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
            this.toggleSimple(S.d("7xqDuEacQygAj4txrViHrw==", -2107804651), var6.getVelocity().enabledProp());
         }

         if (var1 == this.autoBuffer.getInt() && this.fires(this.autoBuffer)) {
            this.toggleSimple(S.d("a1GlzGGmxVSuv9FzObHZdjHARW7PUQ==", 1746873130), var6.getAutoBuffer().enabledProp());
         }

         if (var1 == this.displace.getInt() && this.fires(this.displace)) {
            this.toggleSimple(S.d("U8B7nl9Zq8xRnCzts5LGqA==", 2064656102), var6.getDisplace().enabledProp());
         }

         if (var1 == this.fisherMan.getInt() && this.fires(this.fisherMan)) {
            this.toggleSimple(S.d("N1wWgRwINySBLGfqTicoz6HX", -1222311302), var6.getFisherMan().enabledProp());
         }

         if (var1 == this.antiInvis.getInt() && this.fires(this.antiInvis)) {
            this.toggleSimple(S.d("ZevjrssF6cj5Omz2JAF4OrUzAGE=", 997833269), var6.getAntiInvis().enabledProp());
         }

         if (var1 == this.anticheat.getInt() && this.fires(this.anticheat)) {
            this.toggleSimple(S.d("4ISyeMTQdB5w1ta4SSW39y12", 808737088), var6.getAnticheat().enabledProp());
         }

         if (var1 == this.aimbot.getInt() && this.fires(this.aimbot)) {
            this.toggleSimple(S.d("TSWbY4b8jkwc4OIL", 1967642124), var6.getAimbot().enabledProp());
         }

         if (var1 == this.rodAimbot.getInt() && this.fires(this.rodAimbot)) {
            this.toggleSimple(S.d("j1NvDMNfpsgLn60bUw1HklVVm80=", -1181113454), var6.getRodAimbot().enabledProp());
         }

         if (var1 == this.packetLossDetect.getInt() && this.fires(this.packetLossDetect)) {
            this.toggleSimple(S.d("cq2jD9v8BNDDJkc8r3I3cIU6lmds5kSImgdMuMabvQGNda8H", -2004930299), var6.getPacketLossDetect().enabledProp());
         }

         if (var1 == this.blockIn.getInt() && this.fires(this.blockIn)) {
            this.toggleSimple(S.d("i055r+XECaDthB6PGhs1Tw==", -1984231914), var6.getBlockIn().enabledProp());
         }

         if (var1 == this.replayRat.getInt() && this.fires(this.replayRat)) {
            this.toggleSimple(S.d("VQfNuQTRYk9gY/TFKQ3ZkhDzfLc=", 1971892500), var6.getReplayRat().enabledProp());
         }

         if (var1 == this.bedDefender.getInt() && this.fires(this.bedDefender)) {
            this.toggleSimple(S.d("jeNg6Z9N3AfgfMy7kDxAlg6QHyWPzWt6", -1745011112), var6.getBedDefender().enabledProp());
         }

         if (var1 == this.nickHider.getInt() && this.fires(this.nickHider)) {
            this.toggleSimple(S.d("i5zchJvaop9OXIB1RwweX+YZRSk=", -1697145025), var6.getNickHider().enabledProp());
         }

         if (var1 == this.statusTracker.getInt() && this.fires(this.statusTracker)) {
            this.toggleSimple(S.d("KyOp0IORnUGIgUnG7z0naXunONUO2VwuVJ4+Sg==", -1190780493), var6.getStatusTracker().enabledProp());
         }

         if (var1 == this.autoLeave.getInt() && this.fires(this.autoLeave)) {
            this.toggleSimple(S.d("K6hn5R7BTu1ZPBXHT+z43y2bVKM=", 2104887850), var6.getAutoLeave().enabledProp());
         }

         if (var1 == this.buildLimit.getInt() && this.fires(this.buildLimit)) {
            this.toggleSimple(S.d("/S528/0RpcnpHpBCEki15IHYzt6I+w==", -1960573779), var6.getBuildLimit().enabledProp());
         }

         if (var1 == this.trajectories.getInt() && this.fires(this.trajectories)) {
            this.toggleSimple(S.d("HTfymAMnrYct6HgllSo6TP5YqQ3OHddx", 758045101), var6.getTrajectories().enabledProp());
         }

         if (var1 == this.autoChest.getInt() && this.fires(this.autoChest)) {
            this.toggleSimple(S.d("AjcKg7HXnlMHkQvO/89WW+rTTK8=", 1556899247), var6.getAutoChest().enabledProp());
         }

         if (var1 == this.invManager.getInt() && this.fires(this.invManager)) {
            this.toggleSimple(S.d("A2s6kIHHY1u0hv4vxEECbCTeO/QKtA==", -1179679282), var6.getInvManager().enabledProp());
         }

         if (var1 == this.veloBuffer.getInt() && this.fires(this.veloBuffer)) {
            this.toggleSimple(S.d("oSL15wjqcEW1GT3zc2/4jIyAVQfbBA==", 2082963844), var6.getVeloBuffer().enabledProp());
         }

         if (var1 == this.stasis.getInt() && this.fires(this.stasis)) {
            this.toggleSimple(S.d("gr6cYQFUP6ERxk2C", 1694363083), var6.getStasis().enabledProp());
         }

         if (var1 == this.clutchAssist.getInt() && this.fires(this.clutchAssist)) {
            this.toggleSimple(S.d("Lbo6OgUmtHmD8KCvyfjjRCBdN+JdsZdAw2w=", 99144966), var6.getClutchAssist().enabledProp());
         }

         if (var1 == this.fastMine.getInt() && this.fires(this.fastMine)) {
            this.toggleSimple(S.d("fSS3wEggZJOiXuj4Ncx9i0sS", -1055916000), var6.getFastMine().enabledProp());
         }

         if (var1 == this.bedNuker.getInt() && this.fires(this.bedNuker)) {
            this.toggleSimple(S.d("blDshu+FeiGG9IEkCVEzHcjX", -958837032), var6.getBedNuker().enabledProp());
         }

         if (var1 == this.aimAssist.getInt() && this.fires(this.aimAssist)) {
            this.toggleSimple(S.d("d/wtMuNoEVjTh+sS9Tkphme0pwI=", 30134955), var6.getAimAssist().enabledProp());
         }

         if (var1 == this.autoClicker.getInt() && this.fires(this.autoClicker)) {
            this.toggleSimple(S.d("tRcafL445e/xPvTHxuCNadWhNXXDBHh+", 1057154350), var6.getAutoClicker().enabledProp());
         }

         if (var1 == this.autoBlock.getInt() && this.fires(this.autoBlock)) {
            this.toggleSimple(S.d("dooQItdnKxoKA3IVeqwhvTRfUow=", 580846173), var6.getAutoBlock().enabledProp());
         }

         if (var1 == this.rankBegger.getInt() && this.fires(this.rankBegger)) {
            Property var12 = var6.getRankBegger().enabledProp();
            var12.set(!var12.getBoolean());
            this.configuration.save();
            if (!var12.getBoolean()) {
               Conditions.toggled(S.d("0ScwqCH+eKqMc9vwr/3LvzwIZXbzDg==", 1725347552), false);
            }
         }

         if (var1 == this.partyDodge.getInt() && this.fires(this.partyDodge)) {
            this.toggleSimple(S.d("5VjS1Tz03ed3O//JcamZvS8a0VlXRQ==", -447888360), var6.getPartyDodge().enabledProp());
         }

         if (var1 == this.blockCheck.getInt() && this.fires(this.blockCheck)) {
            this.toggleSimple(S.d("izeXjQEIQr33tw9yNme1tb5LaphknQ==", -781736854), var6.getBlockCheck().enabledProp());
         }

         if (var1 == this.bedWars.getInt() && this.fires(this.bedWars)) {
            this.toggleSimple(S.d("xLRHrcl/AYG+mT3FCL/xWw==", -68842327), Recovered_1k.master(this.configuration));
         }

         if (var1 == this.timerWaterBeacon.getInt() && this.fires(this.timerWaterBeacon)) {
            this.toggleSimple(S.d("O6GBh/78Ii2bZTdPRKIq4I3zAC6eBqxPK7ReFii5Os8EK4es", 530101377), var6.getTimerWaterBeacon().enabledProp());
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

   private static void toggleAntiPearl(Recovered_2o var0, Recovered_13 var1) {
      boolean var2 = !var0.enabled();
      setAntiPearl(var0, var1, var2);
      Conditions.toggled(S.d("Qt3ZQi0EamUaD9kPHnvKl+3N", -2054181890), var2);
   }

   private static void setAntiPearl(Recovered_2o var0, Recovered_13 var1, boolean var2) {
      if (var0.enabled() != var2) {
         var0.setEnabled(var2);
         if (!var2) {
            var1.restoreSlot();
            var1.reset();
         }
      }
   }

   private static void toggleOverlay(Recovered_3y var0) {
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
      Conditions.toggled(S.d("Exan5/2plFO1048yWaWXR2vY/PqHCHVJRFl2GneVQd449kARbY0R1E9ClDg=", -1893830304), var2);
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
            S.d("W5jad9GFSesPJg==", 323205379),
            var2.getName() + S.d("DZEqErKZlgjICoGAx8U=", 1521013619),
            false,
            S.d("0egZL7/vQRVK4o5YdodZ1mNjmsz5+ZEdtMDaIw==", -1201744073)
               + var2.getName()
               + S.d(
                  "p/Y78issuw5gXQFin5gGoV8XC8Y4Wa+hYtCE1Rs5AYl05M6TF5d/4efbrWAK+JWzxqo4J5ctVba99hfqE17FcBBK3VsShVa2C7BHG/l+y3nEy/SDxR6smFwonbX1ExBRmbgOHo0ny0cRXXlquQY8ag==",
                  -180918284
               )
         );
         this.doubleTap = var1.get(
            S.d("7HdPLJC97YSlyg==", -1128976993),
            var2.getName() + S.d("gq+geVDCckg2Q+o7WKzhLvH2", 867411744),
            false,
            S.d("vV8uYAzc0V5UtoEADz3vB1xayG6iZgGZHlEY6ZRNT65ajjdR2dZIXFh7w5VKcEwlWCGsDlFQDIA+Iw==", 1830708398)
               + var2.getName()
               + S.d("0m0jfa9DowWnqnc8kxAVxzw3rnn1CZ0DL/ADaJlUXzgFpNHJK+3m2Z5N/UIrxqQIJcym1CIwBYSD9aibghcPnbo5H4GxUmuAYmpIYMaW", 1607645448)
         );
      }

      abstract boolean isOn();

      abstract void set(boolean var1);
   }
}
