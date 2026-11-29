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
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_2a;
import com.snowy.z.Recovered_2b;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_6;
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
   public static final String CAT = S.d("tT3gRwZkY7/ojQ==", -1568705516);
   public static final String CAT_CYCLE = S.d("YdixpRCbLf97JcCQUMsMSKpPtcQXAA==", 675388289);
   private final Configuration configuration;
   private final Property clickGui;
   private final Property toggleSound;
   private final Property toggleSoundType;
   private static final String[][] SOUNDS = new String[][]{
      {S.d("dGPe18qkzkeomA==", 1688043640), S.d("4GWaXMdf3DRR5FxLPvl8MrIb5s2XxhbA", -932317445), S.d("XGc4r1YP", -231383759)},
      {S.d("utKSI7p6p0vWjg==", 1131590346), S.d("UgcuukyA6zvhjVIirBEwN6WyS1s=", 1072050340), S.d("IYVSO3ha", 1317985637)},
      {S.d("KzETzyh1", -215527733), S.d("twdRH/k8kI+fWJ+QCQiox+1ycyw=", -554629238), S.d("Bc7FY90n", 1632643974)},
      {S.d("GjbYtjsW", 2018790612), S.d("ccg6qRGuUQTQi8KSkJPpWzF27Ic=", -1375225513), S.d("dninWrMZ", 698553610)},
      {S.d("D+gQykFu", 571582512), S.d("v0TuvLmZkPJjd3MCSQsGMw==", -1438573485), S.d("+LS0Dslu", 389897962)},
      {S.d("zMzPQeRMtU0=", 1930886725), S.d("4g2BpQvoNcr3NxZrgjfaII4J", -1084972783), S.d("cwYgf/41", 1316546042)},
      {S.d("NX9j0D6m+U4=", 1686363180), S.d("kdHFZE0UTx0D7TKiewylpklc", -876513909), S.d("jNfkHejo", -1441635666)},
      {S.d("yvke9j1G", -1117683305), S.d("Sxac27KbZO6RqZpAKSdLqUF+Ab2c2sUc2T5eb+0zj9C9KIHhvByH8oXH", 1963735083), S.d("5Da3OsiL", 193163723)},
      {S.d("Wyz9P5+Itu4=", -2121477743), S.d("YNapAABZK3fVzjH7ES6iGKJeiCV6noqjKzkWJ47vS0Y=", -317782646), S.d("Nwyfx9C7", 360062316)}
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
         S.d("zaINWUB25DoKgg==", -105484337),
         S.d("pQMAST2ah6bdhrPVW/vvFw==", 1453995305),
         0,
         S.d("G5N9c+v7q329t+oiwZk2ifIJrghRhFnLy/vcjW94OOXFnG0ZKFywJtj/KF9euRm3MdeWfUOpzxGIcPBx", 1353709967)
      );
      this.clickGui.global = true;
      this.toggleSound = var1.get(
         S.d("7e0eAtY6VbdvhQ==", 1349388253),
         S.d("vJm7cFzizs9D5qAEpcDmOx7s/ApkZj5e", 140992843),
         false,
         S.d("AYyswqHNw17/+FJx8CSq/JNmGAd39UKAV5rOOcDSHrZG/80M/9eWH6PojDsBnAfrUUhj7B82OoFjztHbqmRKE26nAdgoY13Ch3E=", -757313888)
      );
      String[] var2 = new String[SOUNDS.length];

      for (int var3 = 0; var3 < SOUNDS.length; var3++) {
         var2[var3] = SOUNDS[var3][0];
      }

      this.toggleSoundType = var1.get(
         S.d("nwc/i1YzZ7l+hQ==", -1154644882),
         S.d("Egc1dedpS1bt09GNt4bqg/JOMAyXr0eg3KpaNxuulHvPCQ==", 1370872786),
         S.d("O933Sp8AHwuAmA==", 1045841802),
         S.d("ik/Xw7xw+qxSsXRjcE22Tr6wMwxYQOF2VQmpIO8JMIMegQ==", 933822035),
         var2
      );
      this.antiPearl = var1.get(
         S.d("lx1RwwECZfYy7w==", 1951179673),
         S.d("hyyZ7FfMlCcnQiPtUel6+Cpt", -1499699004),
         0,
         S.d("zk5bwz+yywNKwkuIoDSxxLjK0XpPv3dOKODZYU337Jfotjgn", -1184083241)
      );
      this.overlay = var1.get(
         S.d("YO5+jtK9AnLF+g==", 1767696844),
         S.d("WvC7jgh5QdVjHLu0Yk0=", 931566589),
         0,
         S.d("xZ9svql4HvVkRWf4jwUfxcLQn2MVgKdS9iYu/eyYjIwyyVzW0vhzh1leB21GZVS+rOL6ZnUQgGDTl74rvcYSkn9O", -1562613043)
      );
      this.renderDistance = var1.get(
         S.d("av2gZZhdz7rhmA==", -690864472),
         S.d("BVMM7m6WjzlfjL2xak4UQVu348qbbIcyinGaMYjdalSL0hKaslYGRmYAzVc=", 1034402283),
         0,
         S.d("D3sgYys1dOKRHfOssB2+nk6upwlLoEW4BYWvE0qr7thcLDR0PU7lzIo3hK1HsdrmdLOAhEL/VqDfRZm2Ol4=", 2053923372)
      );
      this.rejoin = var1.get(
         S.d("oIScMvV/oEXn/g==", 329672017),
         S.d("dTLIiziobyseS5ne", -118919130),
         0,
         S.d("3WUkJiPsGsLlwpfPGE6k1gTiiewK7N6EKze46BwbKHxByoTAs5k3t5d7NBouIw==", 835236122)
      );
      this.voidResources = var1.get(
         S.d("7kuFvO/0oe5E/Q==", -1668966780),
         S.d("cnaLy3fG1VP3KjMbXFTtmRj+G4YfBq020YkosQ==", -1723316658),
         0,
         S.d(
            "VTORL9Dnk39A6GzCKg5ViEaBjd0KOA3f/6ie6KIWl3+5eXonFhYdrVp7ywlEtGhWO080eahs7bXpPKfjj4r4pcW1bkHjqh/c70m1svezzUjUjzfwLmyZSypRTqvn0M+Bt6ql6Q==",
            -1176897301
         )
      );
      this.timerWaterBeacon = var1.get(
         S.d("XIu24jENkq9l5Q==", 204599493),
         S.d("+Um+8FCGA0wqYFizXG6AY63+AV79Xx1OQmi7KQQGKpcYDnLD", 153812881),
         0,
         S.d("zbpmX2B/M3h+rSwBf2zBwVqW/jy1qEhOFPE8YXoggYG8oHc90mCR85M7/icBTtBANZjB0xZF", -279221512)
      );
      this.blockCheck = var1.get(
         S.d("7+w/b5DJ8aHoLg==", -1883799028),
         S.d("mx18pe5zzRMSVoXEm6C4grn9I9lXHQ==", 185999881),
         0,
         S.d("lvpoB8MqEw6+cjPkc9Ul67a+a0TPS1TFe00s6ARdDgA0hjFdATTXeQ==", -312918353)
      );
      this.bedWars = var1.get(
         S.d("ZXIchSqR4UM39g==", 1626724740),
         S.d("zHS2FadUHFWCzUIrWh4GtQ==", -1495571622),
         0,
         S.d("04WzTWwLlN4jb3x161sU0WJ6iuN+cfIui+YkLGyhz8LDAg==", 945517994)
      );
      this.partyDodge = var1.get(
         S.d("+UKoyFo20jHXig==", -720569613),
         S.d("55uSbgb9CjkHkSEUvtfORrF7lFUCBw==", 1087685700),
         0,
         S.d("pIDgxECkoKPKvpZ2z+kEBwF2feEJEvN4G6MXAK40G2g/Zs8D3FHJCg==", 1815243493)
      );
      this.rankBegger = var1.get(
         S.d("u78E6+4OJ+rtTQ==", -1817563318),
         S.d("PyPZGKPC+J8J1IY9+wzqM5Hn7DIheA==", 276094540),
         0,
         S.d("fUQXsM+pDheVjGsCHJKrJmW9G3qWd7Bl/AWpkUL8T+OgsX1DB/II2g==", 2118363635)
      );
      var1.getCategory(S.d("nUiyysw32DFQqg==", 1075910849)).remove(S.d("CUOanfCvLTJ3OUM0hF4HDbJo3qtjGeow", 1543253976));
      var1.getCategory(S.d("xxd2TmTESvZ3Bw==", 929284324)).remove(S.d("seD5+UPPtA+pEvcc6Cth+jLXpn01gKfoA8fzWQ==", -404445358));
      var1.getCategory(S.d("ldZDajMa0DPwXA==", 1804161804)).remove(S.d("wnwFnqHZfr/mbX+b+8wTDp5jdifXGveT", -294243514));
      var1.getCategory(S.d("T/v2DU0VmpPBng==", 858760907)).remove(S.d("o3Es0AmuRYOTCGLllahk2W8cxnli56eq4Bv5UNiNn7nV5aarDiE=", -1028403725));
      var1.getCategory(S.d("jUHn49rA2jlUEA==", 1336464942)).remove(S.d("QZ+vImUk3JJFRWa2tMf8IYb08m8sfw==", 2007676286));
      var1.getCategory(S.d("QhgumTL7wl2Svw==", 2060481495)).remove(S.d("ei5WXQXhQMZgyebSfs0cEDkeMjLJvwNYKT7IlFnJ+8XJqg6p", -2031578028));
      var1.getCategory(S.d("gsJWi/tHPqM0Bg==", 121103714)).remove(S.d("YgkWE5cAF8POrKqi/94=", 1374794390));
      var1.getCategory(S.d("MvIcSqGeyP68NQ==", 1557887429)).remove(S.d("Sv5Io3YtV2d9Dr3emcPBeY0oFXXx6wfNDwDt4w==", -1560956114));
      Property var4 = var1.getCategory(S.d("K7J8xm49YTGN2Q==", 799276918)).remove(S.d("Kf7V06s+reiXX+pQKXaGrZy0PKwb7JzqQ2BTag8j", 243250753));
      this.velocity = var1.get(
         S.d("JmK3SW/DqeZSrw==", 1831290019),
         S.d("/H1A1ZG8dFFcA+LlawB6yA==", 2014905359),
         var4 != null ? var4.getInt(0) : 0,
         S.d("7rFwU5KtNxhwCgob2HHKp5l+u6QTA9F4A+Ne5Dkfkb///g==", 1018862542)
      );
      this.autoBuffer = var1.get(
         S.d("86Biules07+B2g==", 848948873),
         S.d("xnInMayOQwx5skAUdx366vq9NK5ysQ==", 850741618),
         0,
         S.d("iFT78hONHeQCimmpmAD3NW5EIOEuxoME26NfOnN8Z0fqOjYDyqX7jA==", -1863174874)
      );
      this.displace = var1.get(
         S.d("Debo2ZXV/h83FQ==", -1143721042),
         S.d("YFBUeSJGTLO+iepDpyPg0w==", -34851398),
         0,
         S.d("vh5ci0g39vWmrocGDTeb77MrP32aZuI+um4xQoOzfUR0fQ==", -1405789434)
      );
      this.fisherMan = var1.get(
         S.d("pHFfuDpyIXzE3Q==", -1565497763),
         S.d("tSEuEVrIf6+8+UUOc0KWyqRz", -170910793),
         0,
         S.d("15jYSlaWxFCpqbUkrOFe6uabnbGHFT6AoaUum5/UZNuQwJ9i", -1511962719)
      );
      var1.getCategory(S.d("7DhLCInwGXD7Lg==", -128906959)).remove(S.d("EEOf16GR72OUb8tcn3FQ8A==", -640416851));
      var1.getCategory(S.d("3j3UbfTc0Wp/HA==", -449449550)).remove(S.d("bvB3lsqw+tIQiIvK65QWqOUGa7c=", 1395430902));
      var1.getCategory(S.d("ETI2C1Aob+FJnA==", -1859432928)).remove(S.d("PLh19LCqIVzCxRPLpaRSw1Bn5tw=", 1971548332));
      this.clutchAssist = var1.get(
         S.d("JtmRmDL+Nnmmpg==", -270949748),
         S.d("5SgmwRNkIwBal6e0DkHEB8zDl4w4HuLV1sA=", -1917292522),
         0,
         S.d("d8/c49TxKICjZRNGj+HWy3Tl2XWzTjU4RFcSntYkOZasm0SYPoFoUS05ALw=", -362598908)
      );
      this.fastMine = var1.get(
         S.d("BV5ngU7D/5IWDw==", -851027606),
         S.d("xrTHc/Maf8+cCgDMATOE52zQ", -39105375),
         0,
         S.d("toSCMIP9YL6Aiwl92/veAWE/xOhY6A6IYTLfzmRPFwNaHS3t", 1193439732)
      );
      this.bedNuker = var1.get(
         S.d("rGxRFypqmHWu1g==", -1800524556),
         S.d("tpuS7bsH+Vuv0yKBJpZzy5Zm", -1511736194),
         0,
         S.d("lpnIzvwzVz2apoJ8251hX8gAVRxahB2z4gcmuEqHxfCEYzZ1", -1590918596)
      );
      this.aimAssist = var1.get(
         S.d("KfGC+Go4POVEmA==", 941321809),
         S.d("7xW20MAyaBKSglcy/WrpgMv78Xk=", 738836241),
         0,
         S.d("TQXl3j6Q1HH1lJfMGt3yIEVukykz3eiscyZIz+xbo7f29YI2s80=", -1604058533)
      );
      this.autoClicker = var1.get(
         S.d("SsjfjUdBXWeVMw==", 362328158),
         S.d("kkOYIwDQ4QKSAwtfNtdXU2yXQLhwiM+s", 413091883),
         0,
         S.d("ih30t8L2+cu+OILEPfoll+UzqIKU4GsGM0vmonndhnl7Bp3R65NxdvQq", -2083449110)
      );
      this.autoBlock = var1.get(
         S.d("TzXSUwlEjRwOYA==", -1829915161),
         S.d("+XOu8jBFUVadIOeyPByIciEHyMY=", -479810114),
         0,
         S.d("VEGxHaavwyZsW5LPHMV7p0sMvx8il/PZv9z0QAPDvbN6LmvL7xk=", 1632399218)
      );
      this.stasis = var1.get(
         S.d("vFflovErcUfkjQ==", -1594427870), S.d("jj7hhXuNFvhOZXQK", -1810845106), 0, S.d("SU+2O4cECgs1ocIIv0U3ST27H+VlPe2TOku5YQ+0", 1369814545)
      );
      this.fly = var1.get(S.d("/3sWPs6w5z3N9g==", -1268124415), S.d("n9cD0gLP", -461806512), 0, S.d("B+A2F3iLRmxDmA3tseJ6dHazWp5BSPgT", 1451678226));
      this.veloBuffer = var1.get(
         S.d("h8Q/sKYlTrzYUg==", 974673291),
         S.d("nTaZ5bRi02golIds0bsQyZili8qDXQ==", -223974965),
         0,
         S.d("/aAMlEyLHhIaioVJqbsDgmRuRQTHyeDXnt88GmR8rOu4/wsta62AWg==", 958361638)
      );
      this.autoChest = var1.get(
         S.d("bfHFB7IIlB5lqQ==", 1672915814),
         S.d("icbwaZ2kzHuoF7qJi8oPRWEIx1U=", -216790876),
         0,
         S.d("fFiUdnB8FxmslDh4tMVqXyeHMrDh/oelmttfj8tnle+WzY74E1k=", -108462763)
      );
      this.invManager = var1.get(
         S.d("wUNLpT5EZAGc3A==", 1978621652),
         S.d("kSAUsPNAHWM9CEa1aoxgccb375X3+g==", -1630976580),
         0,
         S.d("ea0og0Sc6oPfn5XsbRVP9h0yx5rWFjLi7yHEnwK8csIde0nuo35taA==", 1700041759)
      );
      this.trajectories = var1.get(
         S.d("W5XJJ20TvEqVoQ==", 1798410083),
         S.d("vZtz45fXNHgO0mf6crdnTKda4WxWKJve", 1691217326),
         0,
         S.d("7VTNvxzRNjV7R9zEugm4R0iFyhtUjYOj55sJz+73Al7sytwWPOPTJvLL", -425544548)
      );
      this.buildLimit = var1.get(
         S.d("Ig4GAGjAwzoXYg==", -379692729),
         S.d("CObaOyvf6g86YKkp/C1s42TO8nBmHg==", -275011338),
         0,
         S.d("MV1uGdwmoTcuN2KOJPRF1cLT8lKbD++BOguMQlGzUHP2fnJf/IpYvQ==", -794981876)
      );
      this.packetLossDetect = var1.get(
         S.d("BNSWLrKizNvrJw==", 1670615991),
         S.d("Rv9lkaUGxBtcU3tbvTsadbqMQuX4pGnt2XOWzZyAA7KOe9Nb", -1879364997),
         0,
         S.d("XWA9/1e82SBukkkzChEQ87/7IBxqVEld6urBbeMgmFrDFs8/AW2/zziK7GJmON9EYFvLVXCg", -1704750987)
      );
      this.blockIn = var1.get(
         S.d("3X/Py5KbJM4/ww==", -1572953231),
         S.d("NFg4aqzo17OX7W9CNcz4gQ==", 460873788),
         0,
         S.d("gRVwdQ0ojipNetjwmRzcu0xvAIwGvZ2lWyMuWyXszEXc12SMnAS8ry3zsS5VGsvAgXY=", 672228333)
      );
      var1.get(
         S.d("Gxuut2kY2HZsxA==", 1951132969),
         S.d("JOWKCzUP9qMEnap3bQIPP3j6mGEOOwjZJlBj0Ges", -968852498),
         true,
         S.d("1Ty9j5GyG63rrjzH3/rv4wpFV0YWNAeDPgWutUD7C/4SPR7d/B3mPrjo1BSYVvEZaAWW9oyJ/p7JZ8WJocfqtkpd1ykp9FPr6lnTK/OzX6YeVN8G", 1835797353)
      );
      this.replayRat = var1.get(
         S.d("0dGUZE9AmL7g8w==", -775074650),
         S.d("CdsRhkchvHZ7D1jUa6WfwO+jx3M=", 951430638),
         0,
         S.d("QEClj6xC/KvT5HPjWjcMakCKWwba86SXdOJMdURWkjGK4ZbQODE=", 1478761160)
      );
      this.bedDefender = var1.get(
         S.d("e7YhGrzDnAQFLQ==", -1971805596),
         S.d("RicZNes16HedOrQDdiWfeigypDcX/Np0", -1475279923),
         0,
         S.d("edsk8nJLQZBcXCzySm8U94p+XZ624s2VkmkR4/YEPSCkb7Dy8drjNYHt", -1138546905)
      );
      this.nickHider = var1.get(
         S.d("hKuxq8tqPYaQ8Q==", 1242121560),
         S.d("Wp8DcASRF4b3vk5wUf2VfmDliE0=", 1812602698),
         0,
         S.d("oPiwemsH55ap95aXOUjqSO5ZOAXbg6+vqgf8pqJCDzfCBS1WEJc=", -308314585)
      );
      this.statusTracker = var1.get(
         S.d("9Kgtfjp1nw3r0Q==", -184902670),
         S.d("pA2+ZhtKy/vYTUDKbdE7BeeCByPzdIypeDS2zQ==", 2058854962),
         0,
         S.d("REQpKvIkJnvo38uan6Fy+CGpQnPLL5pzL/fTeGJq8suVs1UdhKKaM0Ughl14Gw==", 143964040)
      );
      this.autoLeave = var1.get(
         S.d("vs3hRb1wwWUW6A==", -272934943),
         S.d("BbqwJRLw45Uo7k8lRWTho0n3CNA=", -2108971364),
         0,
         S.d("AIhY5TXNX66YVfcO96D4mHLs9J2QdBVfWCF1jShh7/k6STLJpbQ=", 1450470025)
      );
      this.aimbot = var1.get(
         S.d("ROCfCd+EOz+prQ==", 203504490), S.d("BXsL9/TDiayP+AFR", 742030989), 0, S.d("lKlqYbt3Ek/O9pskMLjdfGKQuk1AXfeyb33mhOYM", -1063373737)
      );
      this.rodAimbot = var1.get(
         S.d("TDtSAZ1zL73iHA==", -885568047),
         S.d("OSmqyYc/1k1hnDx+c8MYu2d9Y0w=", 1787255537),
         0,
         S.d("R6zNeQeFgZB2wwNqUYbouuYGx93eG1B3v3QctAOMBbHweyRYIdk=", 966522730)
      );
      var1.getCategory(S.d("ee2kTWdRMSxNww==", -368506838)).remove(S.d("q/GdP5y4k9IFXe7P8+k9ZYJFPTv500xMnCs=", 2094492582));
      var1.getCategory(S.d("k5D92AH0ROaBhg==", 356967400)).remove(S.d("cwbSWgTHlBTqey4hOcm/N0l7LfKZsq99BfIrTbBEy0+zpi3mOvnCeg==", -188922392));
      this.anticheat = var1.get(
         S.d("Op8Dp4vKIDMQFQ==", -2143749848),
         S.d("/L6b9K5kxFTrXPSmiZ/IZ0UB", -604796948),
         0,
         S.d("MKRXq1c1fr/cTzbBuigByWHbVtVRIAenQWLcL+VnI/ptKPI2", -1536275143)
      );
      this.antiInvis = var1.get(
         S.d("IehhD+mqVr+WeA==", -710855062),
         S.d("L269K0whK0oMcBUthOe3CG6fEpE=", -470720540),
         0,
         S.d("Ezu6oGWAEgDteE4CynPHV4SCzuz9dXIZTemx8ilMjHRdvOGOniU=", -1998136010)
      );
      var1.getCategory(S.d("l1EBUTDt8IsFiA==", 437134204)).remove(S.d("OVM1Pua97vVpgTHlASf3EZOKzcFXqyf27X7VI4HRTVRXJnL2", 1267863885));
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
            .get(S.d("eB43Ymv+GQCU1g==", -920557789), var1, 0, S.d("SZ7dvgd+I2IzLSfJxB2/lw==", 1699623275) + var1 + S.d("xJc=", 664677072));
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
      this.addSimple(this.bedWars, Recovered_2b.master(this.configuration));
      this.addSimple(this.timerWaterBeacon, var1.getTimerWaterBeacon().enabledProp());
      this.registerExtra(S.d("dFj+D180DjJlet+8ULQ+8EIqa5w=", 755333672), var1.getGhostHand().enabledProp());
      this.registerExtra(S.d("bnXlKCUctGLvT73QNKyuk7lb", 1613837267), var1.getModuleHud().listEnabledProp());
      this.registerExtra(S.d("uP35nP2ILo9QDU+HTDaQqXd0BY4GhMg6eEA=", -390655834), var1.getModuleHud().noticesEnabledProp());
      this.registerExtra(S.d("7an2AJL3w7MU2xcK", -1380824594), var1.getBedESP().enabledProp());
      this.registerExtra(S.d("L6d9x2JnRcZE0QrV5gaQLVQJbq4=", -1320648875), var1.getPotionHud().enabledProp());
      this.registerExtra(S.d("pdmQq0WPv5aDvbIDLVjSASKB", -1763268), var1.getTabStats().enabledProp());
      this.registerExtra(S.d("BcqkHF4OP2HqYw==", -498249122), var1.getOpsec().enabledProp());
      this.registerExtra(S.d("wIwPFsSTTNqtUkw9zZtDLoAX0iNDqx1+QCM=", 229282426), var1.getLunarSpoofer().enabledProp());
      this.registerExtra(S.d("fjEKSCjhAoo=", -446784080), var1.getCosmetics().haloProp());
      this.registerExtra(S.d("lgs4T7Ha5ycXZP+d04rkE85kU3lyfQ==", -1234942347), var1.getCosmetics().wingsProp());
      this.registerExtra(S.d("4DuoG1cbVOmYhqkwD8ZYaA==", 1475955911), var1.getCosmetics().earsProp());
      this.registerExtra(S.d("qiR2nXcg", 1676343964), var1.getCosmetics().petProp());
      this.registerExtra(S.d("1Z83gJP0byY=", -219759458), var1.getCosmetics().capeProp());
      this.registerExtra(S.d("14A6yW+6/hrltSwr/JYO7G87tSjUUibAHOxj6YRT", -19679720), var1.getServerRotation().enabledProp());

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
            .get(S.d("593yEvBgezptXQ==", -576497033), var1.name, 0, S.d("Y16B83Ol3wwZZLdT1rPKaQ==", -992175153) + var1.name + S.d("S3s=", -75143600));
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
      return (var1 == null ? S.d("pLk=", 1926050104) : var1.name) + S.d("W77TO02z", -1552443829) + var0.getName();
   }

   public Property cycleKey(Property var1) {
      Property var2 = this.cycleKeys.get(var1);
      if (var2 == null) {
         var2 = this.configuration
            .get(
               S.d("tBJJFz8eA36vN+l+rhhOW/rVoFpzlw==", 415468280),
               cycleName(var1),
               0,
               S.d("kKklITUAdyxCec5A7P2uAYzZScTQ7FYmjkCE199B8CSgvA==", 1568915529)
                  + cycleName(var1)
                  + S.d("uzP9gL3/TTmy5MYKFqstATpw7uFursa3+djUD1hGXYvHpjvhVlg+HRq+AIop1Kkrvbc824ScZ+0=", 1728429203)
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
               S.d("F4qHj3bA4iWOslSH/lvidjyWmcUODg==", -766578294),
               cycleName(var1) + S.d("ZiswnE33dV1yyU8aCPxrig==", 2140249530),
               new String[0],
               S.d(
                  "t0UNBajGPmLtwgq+JaKSIjrVUhgt0FnBkv2c3WwK8NtzxcQKsR50Aj8XZaJf/0JA/D8jTc6Tj9mvwHIsc0k3M0SvKJe53Yln2JAbEcewRnadBKQFfR7x2UZp83NM5HbmE2STcp9JzThDGK0CVpIdPg==",
                  1397164061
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
            if (this.configuration.hasCategory(S.d("PglGo20lKDuSzySlbG8xWVuhWqb8BA==", 670420740))) {
               ConfigCategory var1 = this.configuration.getCategory(S.d("VQePSL/bsIitHjY8elR7wXTXkuDoGw==", 940640331));

               for (Mod var3 : Mods.all()) {
                  for (Mod.Option var5 : var3.options()) {
                     if (var5.kind == Mod.Kind.MODE && var1.get(var3.name + S.d("zSRcLSOs", 529510664) + var5.prop.getName()) != null) {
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
               var12 == null ? S.d("mBbl8LZdUPs=", 1866242170) : var12.name, S.d("HIPHig==", -511112134) + var1.getName() + S.d("w23z02mr", 87316500) + var11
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
         if (!this.configuration.get(S.d("VJF/O9exD2KWtw==", -1656994565), S.d("g/7fDjtNgG2/J/5mtl23d2mJW9w61ITWhEw=", 621984364), false, "").getBoolean()) {
            for (Binds.Toggle var2 : this.toggles) {
               if (!S.d("RL3E8vtmotWEhXfk95LPGg==", -83724626).equals(var2.key.getName())) {
                  var2.hold.set(false);
               }
            }

            this.configuration.get(S.d("XHATNBQcOsXb8Q==", -1766277948), S.d("EHtfGsgWUOTwkD0SueIR0Ob0EAjV9WpWfmI=", 22512101), false, "").set(true);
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
         Minecraft var2 = Minecraft.getMinecraft();
         int var3 = Math.min(Mouse.getButtonCount(), this.mouseWas.length);

         for (int var4 = 0; var4 < var3; var4++) {
            boolean var5 = Mouse.isButtonDown(var4);
            if (var5 != this.mouseWas[var4]) {
               this.mouseWas[var4] = var5;
               if (!var5) {
                  this.released(var4 - 100);
               } else if (var2.currentScreen == null && var2.inGameHasFocus) {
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
               } else if (var2.currentScreen == null && var2.inGameHasFocus) {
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.thePlayer != null && this.toggleSound.getBoolean()) {
         String[] var3 = SOUNDS[0];

         for (String[] var7 : SOUNDS) {
            if (var7[0].equals(this.toggleSoundType.getString())) {
               var3 = var7;
            }
         }

         var2.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation(var3[1]), Float.parseFloat(var3[2])));
      }
   }

   private void pressedKey(int var1) {
      Minecraft var2 = Minecraft.getMinecraft();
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
         Recovered_2a.onKey(var1);
         String var7 = var6.getProfiles().onKey(var1);
         if (var7 != null) {
            Conditions.message(S.d("lxaLEEbwb8f4azqTF10=", -1881749796), S.d("07IBqbI0lYpmfV/SNPwxJ3Xj", -509784878) + var7 + S.d("Jbw=", 1196578738));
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
            this.toggleSimple(S.d("VkTGpGw0t/NChAyb2ANC7Q==", -1593705819), var6.getVelocity().enabledProp());
         }

         if (var1 == this.autoBuffer.getInt() && this.fires(this.autoBuffer)) {
            this.toggleSimple(S.d("LwQ/WWHAUQY06D8ogUPJQ+oOemeFYg==", -418030503), var6.getAutoBuffer().enabledProp());
         }

         if (var1 == this.displace.getInt() && this.fires(this.displace)) {
            this.toggleSimple(S.d("Vxz8uYvErjruVYlBLv308g==", 1614939526), var6.getDisplace().enabledProp());
         }

         if (var1 == this.fisherMan.getInt() && this.fires(this.fisherMan)) {
            this.toggleSimple(S.d("bbc6uDrX2h3U5dE5rByBYLdW", -1254537963), var6.getFisherMan().enabledProp());
         }

         if (var1 == this.antiInvis.getInt() && this.fires(this.antiInvis)) {
            this.toggleSimple(S.d("/zybZGesUKZ9dB/5XPk+giOZCBk=", 1683275836), var6.getAntiInvis().enabledProp());
         }

         if (var1 == this.anticheat.getInt() && this.fires(this.anticheat)) {
            this.toggleSimple(S.d("OvJeIdj7VLQ05QrA5LUbzyrP", -1818120934), var6.getAnticheat().enabledProp());
         }

         if (var1 == this.aimbot.getInt() && this.fires(this.aimbot)) {
            this.toggleSimple(S.d("RpQFk+kzuOI6OuGv", -332783665), var6.getAimbot().enabledProp());
         }

         if (var1 == this.rodAimbot.getInt() && this.fires(this.rodAimbot)) {
            this.toggleSimple(S.d("6bWDglPWmgzQQwR9R/l+Oll/c2g=", 578077605), var6.getRodAimbot().enabledProp());
         }

         if (var1 == this.packetLossDetect.getInt() && this.fires(this.packetLossDetect)) {
            this.toggleSimple(S.d("7q7p4+r0NCdQCsZQN0oOIU47mh/cxzuf9pfDuBExiSIzfx/Q", 254712480), var6.getPacketLossDetect().enabledProp());
         }

         if (var1 == this.blockIn.getInt() && this.fires(this.blockIn)) {
            this.toggleSimple(S.d("NRYEnU6ybHCtD5nwVr1lfg==", -881514173), var6.getBlockIn().enabledProp());
         }

         if (var1 == this.replayRat.getInt() && this.fires(this.replayRat)) {
            this.toggleSimple(S.d("y1kKSrO2X45lobu7wkmwOncC7kY=", -456869430), var6.getReplayRat().enabledProp());
         }

         if (var1 == this.bedDefender.getInt() && this.fires(this.bedDefender)) {
            this.toggleSimple(S.d("3CCPfTa9ImlxLbZa0q7ouQ0za/GwwEJN", -910249342), var6.getBedDefender().enabledProp());
         }

         if (var1 == this.nickHider.getInt() && this.fires(this.nickHider)) {
            this.toggleSimple(S.d("GRXifSexbjkhYBvmRkvlLr6I+YU=", -1889830192), var6.getNickHider().enabledProp());
         }

         if (var1 == this.statusTracker.getInt() && this.fires(this.statusTracker)) {
            this.toggleSimple(S.d("xMlnphr9ibUNtRPXizsHm8eZZ7fokrIKXS9Y+w==", -882308761), var6.getStatusTracker().enabledProp());
         }

         if (var1 == this.autoLeave.getInt() && this.fires(this.autoLeave)) {
            this.toggleSimple(S.d("akxxpGxdbXeP8gNHOcg33sesZNA=", 64561886), var6.getAutoLeave().enabledProp());
         }

         if (var1 == this.buildLimit.getInt() && this.fires(this.buildLimit)) {
            this.toggleSimple(S.d("s5KsYzS0oFk05zENGQYxHNGn0hTzsw==", -1937340075), var6.getBuildLimit().enabledProp());
         }

         if (var1 == this.trajectories.getInt() && this.fires(this.trajectories)) {
            this.toggleSimple(S.d("8wsmpsK22TDlW8Tfs0jyTZNhVTDW7K2R", -1208452568), var6.getTrajectories().enabledProp());
         }

         if (var1 == this.autoChest.getInt() && this.fires(this.autoChest)) {
            this.toggleSimple(S.d("H9huFIr55/Q7re2pxpI4lI4ZeF0=", -1314947762), var6.getAutoChest().enabledProp());
         }

         if (var1 == this.invManager.getInt() && this.fires(this.invManager)) {
            this.toggleSimple(S.d("0rQjBFkZh876EmLY1OWi0QOt2b9quQ==", -251405008), var6.getInvManager().enabledProp());
         }

         if (var1 == this.veloBuffer.getInt() && this.fires(this.veloBuffer)) {
            this.toggleSimple(S.d("ZlrjwVztzOJ0v/aTbQN0kg+gbNZ62Q==", -43438412), var6.getVeloBuffer().enabledProp());
         }

         if (var1 == this.stasis.getInt() && this.fires(this.stasis)) {
            this.toggleSimple(S.d("oPYz1M0cObXpZgsn", -1119356170), var6.getStasis().enabledProp());
         }

         if (var1 == this.clutchAssist.getInt() && this.fires(this.clutchAssist)) {
            this.toggleSimple(S.d("zI35dofn8tQ+17NQBvliMZAMIEnyxif3eDs=", 747274999), var6.getClutchAssist().enabledProp());
         }

         if (var1 == this.fastMine.getInt() && this.fires(this.fastMine)) {
            this.toggleSimple(S.d("4Mf3WVMsSqSx3+dFx5ec5aVG", -1669479845), var6.getFastMine().enabledProp());
         }

         if (var1 == this.bedNuker.getInt() && this.fires(this.bedNuker)) {
            this.toggleSimple(S.d("E+gcKBACPNczHqD9fF86FTpJ", -538619701), var6.getBedNuker().enabledProp());
         }

         if (var1 == this.aimAssist.getInt() && this.fires(this.aimAssist)) {
            this.toggleSimple(S.d("aIqEmcCT2drcH4JuhfxfyQOlbV4=", -1957773748), var6.getAimAssist().enabledProp());
         }

         if (var1 == this.autoClicker.getInt() && this.fires(this.autoClicker)) {
            this.toggleSimple(S.d("N7LKkcpQ0FpF5MbRm3GstbTV+UXPglu8", 1960487392), var6.getAutoClicker().enabledProp());
         }

         if (var1 == this.autoBlock.getInt() && this.fires(this.autoBlock)) {
            this.toggleSimple(S.d("FNNnKNaWQ4OqwYFgKpPrJ5S83RE=", 669269856), var6.getAutoBlock().enabledProp());
         }

         if (var1 == this.rankBegger.getInt() && this.fires(this.rankBegger)) {
            Property var12 = var6.getRankBegger().enabledProp();
            var12.set(!var12.getBoolean());
            this.configuration.save();
            if (!var12.getBoolean()) {
               Conditions.toggled(S.d("NICCSLFsbNrb+qRnySGoVniHmVbe3w==", 141173815), false);
            }
         }

         if (var1 == this.partyDodge.getInt() && this.fires(this.partyDodge)) {
            this.toggleSimple(S.d("Wuez/g2SCG+WqTmmfdAKNNg1DYV1xA==", 499909399), var6.getPartyDodge().enabledProp());
         }

         if (var1 == this.blockCheck.getInt() && this.fires(this.blockCheck)) {
            this.toggleSimple(S.d("kTx2Inu2C0+CMEltL2UIhVnTfsFUBw==", -1400879484), var6.getBlockCheck().enabledProp());
         }

         if (var1 == this.bedWars.getInt() && this.fires(this.bedWars)) {
            this.toggleSimple(S.d("pvdwzY1/rAhQyBVnTgBnFw==", 1672797147), Recovered_2b.master(this.configuration));
         }

         if (var1 == this.timerWaterBeacon.getInt() && this.fires(this.timerWaterBeacon)) {
            this.toggleSimple(S.d("8pX91YJgdZxCTNfkvNjejGU4z8+lcntms8ZGxN2e5imiYCJS", -2124894923), var6.getTimerWaterBeacon().enabledProp());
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

   private static void toggleAntiPearl(Recovered_4 var0, Recovered_6 var1) {
      boolean var2 = !var0.enabled();
      setAntiPearl(var0, var1, var2);
      Conditions.toggled(S.d("WjyhtMyAQoD1llYgEMcK0iSR", 246153840), var2);
   }

   private static void setAntiPearl(Recovered_4 var0, Recovered_6 var1, boolean var2) {
      if (var0.enabled() != var2) {
         var0.setEnabled(var2);
         if (!var2) {
            var1.restoreSlot();
            var1.reset();
         }
      }
   }

   private static void toggleOverlay(Recovered_3b var0) {
      var0.toggleOverlayVisible();
   }

   private void toggleSimple(String var1, Property var2) {
      boolean var3 = !var2.getBoolean();
      var2.set(var3);
      this.configuration.save();
      Conditions.toggled(var1, var3);
   }

   private void toggleRenderDistance(Recovered_1p var1) {
      boolean var2 = !var1.getEnabledProp().getBoolean();
      var1.getEnabledProp().set(var2);
      var1.sync();
      this.configuration.save();
      Conditions.toggled(S.d("4qLjKGXYzmVIL2mXTvHI23RF9FpcFTN8yRS34Lnigb2cr1M5QdXWon2+iu4=", -695346652), var2);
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
            S.d("rTnY8AZJKdb+CQ==", -1884082304),
            var2.getName() + S.d("bFOGRa21secptM5GnzE=", 1072102753),
            false,
            S.d("852R/cb1JszmY/cmQyja3/fo+A4Ymv+dOPYGMg==", -976899870)
               + var2.getName()
               + S.d(
                  "l4xPQ6iqZiZ4NjOUSR4sCQk3bH8ppChv8e44UKxRr61DoPIHXthWYeCR6PX7jbk5BvnwrZvtxxgLg8PEcrW8mmFaaMA8QVsvhLcCLEjU6xy911yv4xWmTwCQBNtdu+rlqOsd1pfQl2cOLzpGqafaYA==",
                  -1275758822
               )
         );
         this.doubleTap = var1.get(
            S.d("l/mprn+SztRSOQ==", 1256506770),
            var2.getName() + S.d("AYfbOeYDPJUaobxomTIUUfhA", -572512002),
            false,
            S.d("bkzmYodN2BndvN8oIcys+7OUQ88IiM5lmFm8F0HjdlMYFGdJwTRhZUDt6oiCvmVnj+9csPcr9IZGbw==", -1454442766)
               + var2.getName()
               + S.d("27uWvtuJCqA69LyUn8QUYPmhz9Pokj4J4F5YhRukVlxH8m9kJUuwjrzMNjkM4Fn+fj0swyvlmr9/nirzJa/+IUR2okg3tkzXBEc0Wrsf", 1346024004)
         );
      }

      abstract boolean isOn();

      abstract void set(boolean var1);
   }
}
