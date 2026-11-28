package com.snowy.z;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.Theme;
import com.snowy.util.Bots;
import com.snowy.util.Conditions;
import com.snowy.util.Gradient;
import com.snowy.util.InboundPackets;
import com.snowy.util.Teams;
import com.snowy.util.font.SmoothFont;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42699272;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;
import net.minecraft.unmapped.C_36877109.C_29575995;
import net.minecraft.unmapped.C_61027059.C_95179189;

public final class Recovered_1 implements HudMovable {
   public static final String CAT = S.d("mZTYkip8CByWM54s3kUwIBM8", 1436195193);
   private static final String NAME = S.d("7YlosyP+lEhYSXTk5KeulhL2", -593473685);
   private static final String AUTOBLOCK = S.d("LzdJHDF75DqC6R2HkJFSA97J", 1550925755);
   private static final String SCAFFOLD = S.d("229kCp+28eTqrRJiOCc6Kw==", 695928840);
   private static final String BRIDGE_ASSIST = S.d("y0mrJmAye3Uu3yeBi/pUhyTPFoxhb7W5PXg=", -2132152245);
   private static final String STASIS = S.d("VlcoKJL14DlmkiBd", 450684663);
   private static final long POPUP_MS = 5000L;
   private static Recovered_1 instance;
   private final Property enabled;
   private final Property flagInterval;
   private final Property ignoreTeammates;
   private final Property shouldPing;
   private final Property tabIcon;
   private final Property threshold;
   private final Property popup;
   private final Property nametagMark;
   private final Property blacklistWarn;
   private final Property autoblock;
   private final Property scaffold;
   private final Property bridgeAssist;
   private final Property stasis;
   private final Property fastMine;
   private final Property noBreakDelay;
   private final Recovered_2d breaks = new Recovered_2d();
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Map<UUID, Recovered_1.PlayerData> players = new HashMap<>();
   private final Map<UUID, Recovered_1.Cheater> cheaters = new LinkedHashMap<>();
   private boolean loaded;
   private final Set<UUID> announced = new HashSet<>();
   private long lastPing;
   private String popupName;
   private String popupFlags;
   private long popupAt;
   private final Queue<Recovered_1.Placed> placeEvents = new ConcurrentLinkedQueue<>();
   private static final int SCAFFOLD_VL = 10;
   private static final long SCAFFOLD_COOLDOWN_MS = 1000L;
   private static final int SCAFFOLD_WINDOW = 20;
   private static final double PLACE_REACH = 6.0;
   private static final int STASIS_WINDOW = 4;
   private static final double STASIS_EPS = 0.05;
   private static final int STASIS_FLAG_EVERY = 10;
   private static final long TAP_MS = 80L;
   private final Map<Integer, long[]> sneakTimes = new ConcurrentHashMap<>();

   public Recovered_1(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("9sB2zRl2EeUpvIuhoR3dS3bY", -789080715),
         S.d("eL13wyj8O3TTgblAHGo=", 1540552195),
         false,
         S.d("MowmW2CdfSF2dh1WTwwA9nlpFZ3i+k+jiaQ8THb7SMjawI6aTgm/STsOIDMlWjS0vEUDai8wHVKAwoGtVXRBbCLDNoPruXed3GsBYQ==", -867896376)
      );
      Property var2 = var1.getCategory(S.d("3CJ9JkN911HXncc/0N7Vrt40", -1493051777))
         .remove(S.d("pwHBQBtmUWPbl00wJN6x1k52EgmiZRTwwGCxU3qyJy33g7wmFdEJxbyh", -2120594376));
      this.flagInterval = var1.get(
         S.d("7mhoUBbX8S8M46cPE4kAvWYp", 554019122),
         S.d("vCN/KHoZNMNeio7S5R/R+s+7vqt87lzwG0Q=", 1672091653),
         20,
         S.d(
            "avybeG6vsz0I/kzWP8Y111+idCmyXu0ydopwArh/mXvYgjLuSFm32tkRX+km5XlHITkEcE57Pk/YxlAK53dAnRwrbD/a2Ci18N554rCl5m3O2CvEGm53hAfvme44Dazej5BPOLa+",
            -181698709
         ),
         0,
         60
      );
      if (var2 != null) {
         this.flagInterval.set(Math.max(0, Math.min(60, var2.getInt(400) / 20)));
      }

      this.ignoreTeammates = var1.get(
         S.d("V0OFcIwtCM7mk3/YO6bKDg9W", -220035720),
         S.d("KL50K1M9/z2qvDDaIOvQlig6Dsac5raKI56Xpk7RvWM=", 1341896106),
         false,
         S.d("gD0zfGyDJKIAM2KtQQnNY6QhQNDn/oHeAuRyYn0Rtmrj1W4is1kEaYAJ", 625658747)
      );
      this.shouldPing = var1.get(
         S.d("mm89qSzixb2/WG7hmULofykt", -1714692449),
         S.d("sUX7ysF2MozheSFQoCE9hi/CwPAoFw==", 1818921136),
         true,
         S.d("UaMu4DFoTNyL0YDJnypYMNxPXFiLM4rN+gYUUIgbaoqWi40xodcpbyTy3LYvFQREfoEpzMok", -2089662792)
      );
      this.tabIcon = var1.get(
         S.d("HuGDCnOzqlKtvUq1p+6a9N4U", 1394774309),
         S.d("pgqriJ98cd3CQUqgwnV3kg==", 1217804338),
         true,
         S.d("hdJFkA9dKoV4Raqt0xd8n+l/D3XDjnKzHWADc4Obw60XfZFDZq9wDPL8Z2Xv/V7n4B3kcd/PVmImy4/f0w0=", -1942067690)
      );
      this.threshold = var1.get(
         S.d("QVKTbqkbxLN7jPIYCoWSHWyb", 1739635461),
         S.d("RozIh2y/5zj0Jl0oWLURRChruRlBIcgnFrsCSL9Qakxc7w==", -1966619302),
         5,
         S.d("VaT4yItYPFsEvV1ZoFb0Hqaa6tN6jFoIsMcO34IbCULfbdCbDaFOw4Z1P6M1KxB4OLNlHbFmGK1GvLkRUNjraacRKJRBwOMJQV7CmfTL2kuXQdoc", -1205440214),
         1,
         20
      );
      this.popup = var1.get(
         S.d("szOl4xo8EeO56unltDtVmPVL", -2042439063),
         S.d("FmpSZBapBvU2DT1SEmTUTl6Z/uUZkSbtOLI=", 447330056),
         true,
         S.d("Q3VdVMz0NGcwBR945ZFyBfY3Sy/2f1VeW/AIA4zpvs2eGLZHphjJofoHbfZNbp1gEU45zcge0+jlCdNZE4voDuvSDlgGK2XGXBj9iqr9haMSLTGzH9G2RA==", 84193581)
      );
      this.nametagMark = var1.get(
         S.d("FG+HX28KrBMyFxm5GYxmgPj9", -708171507),
         S.d("YNLR8CPSCR42lHtiP5lC4s60W2AkKFN9", -901764371),
         true,
         S.d("WQPZjuPgxU7M+EjjEdm0pKH/OPLz47dFXyjof7WJw8k+3fgU4CzdHtXf2ZaXASVLn1tDTEP+89OMWmzu9mnxy7+q", -336172356)
      );
      this.blacklistWarn = var1.get(
         S.d("NqxhCHHt0hEhqHvAZjz+xFmb", 1852043286),
         S.d("tu1/nqkfpuRjF9CYCyKrYrnPs6yzeYsW2pJD8UP2wGs4CA==", 130635959),
         true,
         S.d("82ZwqCtv8g3TcL3hQlqapse5IkXQEtqZXifdSLUVkDHn8JjUqXKvVOK96EZMESo5Gfr7nHMTrOUGYlCI86CD6F3G85NHKGXZGXxbJKDcpkzHK+hrsPt871kpqqQ=", -1091551821)
      );
      this.autoblock = var1.get(
         S.d("R0ilcL4885T0KXKEPhlhiY0L", 39059091),
         S.d("lahBXIEb1taX2QjBlV+tPNZD", 376114129),
         true,
         S.d("SLUQ/+J8GSJ7Af/GU6pziHJ5Us7knePm/WmAI6lK6F4cMVnRMHndj07mGIfc2Q==", 1603897966)
      );
      Property var3 = var1.getCategory(S.d("oHRKnGFqZEHGwn17nMH4Rts2", 815755806)).remove(S.d("RzR+/rseMaHOdCBm", 173431721));
      var1.getCategory(S.d("+a9aQVKNCn17DtO7u8VXsofI", -1719111034)).remove(S.d("QFU50twrejTLQA==", -528220365));
      this.scaffold = var1.get(
         S.d("u5QxNEoIjSrSrl5sypwzHAje", -320602719),
         S.d("njjsW7j816u1yGVUFySMow==", -1115503812),
         var3 == null || var3.getBoolean(true),
         S.d(
            "gxVpZTEfc2Rg4f06XAAdQnVDyaocI81d2+/UV6XuJmGGw3vfHLrCq8vf892LzSxKDllTmBcle+l9pB1StTE9DSwfrRifY3jZU/rB4rGUZK7yqFhIP7aKwUDRx4wPEnuVzaLvGPGu6ak=",
            -2107102423
         )
      );
      this.bridgeAssist = var1.get(
         S.d("zxkkNagNI6jH1Hi1Rd3t7rf1", 1324897626),
         S.d("28yWy1IP+g87LTUK1WQrwsfpiPBPQ6Eu6xs=", 854053069),
         true,
         S.d("pb5egBoI06D0yVCTXfZJrqup3d6ny+gM7gSj7vCjN1m5i+CaZAsJqbCj6nmaEw9NgQJ2YLj95biblpdL+qy/kRwgBX9aQuJxF2ONG9DmEFAm+onPdC4=", -1388844708)
      );
      this.stasis = var1.get(
         S.d("y3vP964qj1E9iIeCuMaYD+ft", -323687389),
         S.d("mDSmvZfeInWsjMHw", 239764573),
         true,
         S.d(
            "kLj/Nu/ShLgQ4RQlJv6BPsyITtbpTpR3mMM5zhgejxI5iPX6RZTfEnlWK4LRMmXUUa3OeAtvriSd7ubulppJ5CaU/iauq2FeCHyTArQ3LIZMnFAuupXSL+jYZDEqUBfYMVB5aXsoL+c=",
            -855816054
         )
      );
      this.fastMine = var1.get(
         S.d("/1YUIU2VgJus/K+li44HJE4i", 552634078),
         S.d("uwwoEfBW2/mdn0DivPhnW7wI", 461469745),
         true,
         S.d("x3Rdn1Y60+k9cvzeGIAJIlWsQdGHmd28u0jkr8dT610xdH+MiXOwA6Qdfar1d2A6RrYrNCBlZLmDNXvlJvInvBzXoWKlzlJcWJ20RJiEEHObVKfxlMLC12Bj308=", 791953900)
      );
      this.noBreakDelay = var1.get(
         S.d("xfagCISmO65+5hwSQfbmsxg2", 83308452),
         S.d("mBstrSQatcvunuoENN2TKow0oE6EEdj2O1yrcw==", 248026774),
         true,
         S.d("K6hA/O8Kpr4YC+OeLY0GxViBt5Q3afdIJJecp++TX74VB8muL8nUHaUd2JIqqHzFoOBGuAnMXpj9NTAbEbOdRmsv", -2098174580)
      );
      this.scale = var1.get(
         S.d("eMVJSUj5myjn5qaFJiSen05p", 375333959),
         S.d("ShFu9Cafd4q5+tgozKnk1IWNQRTSKg==", 625005705),
         100,
         S.d("40PlU5f2QCAygY14ADHBI/R8sAiOqKJEmVuZGUQ/", -1090735676),
         50,
         200
      );
      this.hudX = var1.get(S.d("GedGfdWC/XLnnqM3OlqIVBwV", -1519471798), S.d("KRgfjuRhv0TTyS6VB5g=", -1061284400), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("3xHuZ28THKMLU0LwrAbOuzDV", -717539504), S.d("9hegxXHoQqbhxwIMEgM=", -1164034098), 0.12, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            if (Recovered_1.this.enabled.getBoolean() && Recovered_1.this.bridgeAssist.getBoolean() && var1 instanceof C_42699272) {
               Recovered_1.this.noteSneak((C_42699272)var1);
            }

            if (Recovered_1.this.enabled.getBoolean() && (Recovered_1.this.fastMine.getBoolean() || Recovered_1.this.noBreakDelay.getBoolean())) {
               Recovered_1.this.breaks.onPacket(var1);
            }

            if (Recovered_1.this.enabled.getBoolean() && Recovered_1.this.stasis.getBoolean()) {
               if (var1 instanceof C_92666871) {
                  C_92666871 var2x = (C_92666871)var1;
                  Recovered_1.this.noteBlock(var2x.m_55588133(), var2x.m_57300253());
               } else if (var1 instanceof C_36877109) {
                  for (C_29575995 var5 : ((C_36877109)var1).m_20124707()) {
                     Recovered_1.this.noteBlock(var5.m_83138081(), var5.m_22058575());
                  }
               }
            }
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property flagIntervalProp() {
      return this.flagInterval;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property shouldPingProp() {
      return this.shouldPing;
   }

   public Property tabIconProp() {
      return this.tabIcon;
   }

   public Property thresholdProp() {
      return this.threshold;
   }

   public Property popupProp() {
      return this.popup;
   }

   public Property nametagMarkProp() {
      return this.nametagMark;
   }

   public Property blacklistWarnProp() {
      return this.blacklistWarn;
   }

   public Property autoblockProp() {
      return this.autoblock;
   }

   public Property scaffoldProp() {
      return this.scaffold;
   }

   public Property bridgeAssistProp() {
      return this.bridgeAssist;
   }

   public Property stasisProp() {
      return this.stasis;
   }

   public Property fastMineProp() {
      return this.fastMine;
   }

   public Property noBreakDelayProp() {
      return this.noBreakDelay;
   }

   public static boolean marksNametag(C_40996800 var0) {
      Recovered_1 var1 = instance;
      return var1 != null && var1.enabled.getBoolean() && var1.nametagMark.getBoolean() && var0 != null && var1.isCheater(var0.m_90846921(), var0.m_98997855());
   }

   public static String decorateTab(C_97147141 var0, String var1) {
      Recovered_1 var2 = instance;
      return var2 != null
            && var2.enabled.getBoolean()
            && var2.tabIcon.getBoolean()
            && var0 != null
            && var1 != null
            && var2.isCheater(var0.m_15269411().getId(), var0.m_15269411().getName())
         ? S.d("ypw0uX0/cPrH1pPG", -1422405373) + var1
         : var1;
   }

   private boolean isCheater(UUID var1, String var2) {
      return this.cheaterFor(var1, var2) != null;
   }

   public static boolean isCheater(String var0) {
      Recovered_1 var1 = instance;
      return var1 != null && var0 != null && var1.cheaterFor(null, var0) != null;
   }

   public static boolean blacklist(String var0, String var1) {
      Recovered_1 var2 = instance;
      if (var2 != null && var0 != null && !var0.trim().isEmpty()) {
         var0 = var0.trim();
         var2.load();
         Recovered_1.Cheater var3 = var2.cheaterFor(null, var0);
         if (var3 == null) {
            UUID var4 = UUID.nameUUIDFromBytes(
               (S.d("DmEjJt1goHQWYIgVx6j/da0xxUBJGUDkaEI=", 684846555) + var0.toLowerCase()).getBytes(Charset.forName(S.d("pfJvbGZe0PGzzQ==", -1808755715)))
            );
            var3 = new Recovered_1.Cheater(var4, var0);
            var2.cheaters.put(var4, var3);
         }

         var3.name = var0;
         var3.reason = var1 != null && !var1.trim().isEmpty() ? var1.trim() : S.d("HCSIrqBznqjavS2Cood09g==", 1647209775);
         var2.save();
         return true;
      } else {
         return false;
      }
   }

   public static boolean unblacklist(String var0) {
      Recovered_1 var1 = instance;
      if (var1 != null && var0 != null) {
         var1.load();
         Iterator var2 = var1.cheaters.values().iterator();
         boolean var3 = false;

         while (var2.hasNext()) {
            if (var0.equalsIgnoreCase(((Recovered_1.Cheater)var2.next()).name)) {
               var2.remove();
               var3 = true;
            }
         }

         if (var3) {
            var1.save();
         }

         return var3;
      } else {
         return false;
      }
   }

   private Recovered_1.Cheater cheaterFor(UUID var1, String var2) {
      this.load();
      if (var1 != null) {
         Recovered_1.Cheater var3 = this.cheaters.get(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (var2 != null && !var2.isEmpty()) {
         for (Recovered_1.Cheater var4 : this.cheaters.values()) {
            if (var2.equalsIgnoreCase(var4.name)) {
               return var4;
            }
         }
      }

      return null;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.m_20213497().f_28396371) {
         this.players.clear();
         this.announced.clear();
         this.breaks.clear();
         this.sneakTimes.clear();
      } else {
         if (this.enabled.getBoolean() && var1.entity instanceof C_40996800) {
            C_40996800 var2 = (C_40996800)var1.entity;
            if (!this.announced.contains(var2.m_90846921())) {
               Recovered_1.Cheater var3 = this.cheaterFor(var2.m_90846921(), var2.m_98997855());
               if (var3 != null) {
                  this.announced.add(var2.m_90846921());
                  Conditions.message(
                     S.d("Wux0VXoABeV2G0018JsnhpRk", -48235337),
                     S.d("LVfOHQ==", 1163805384)
                        + var2.m_98997855()
                        + S.d("YElk3jYO5Wj/0Cki/HeIdKmHUbzG1lkYIWBCIP9G17K1Udt5DqArEEih", -1551905533)
                        + var3.describe()
                        + S.d("6hQ=", 1300045231)
                  );
                  if (this.popup.getBoolean()) {
                     this.popupName = var2.m_98997855();
                     this.popupFlags = var3.describe();
                     this.popupAt = System.currentTimeMillis();
                  }
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = var2.m_10057689() && var2.f_26407825 != null && var2.f_26407825.f_51003174.size() <= 1;
         if (this.enabled.getBoolean() && var2.f_28396371 != null && var2.f_26407825 != null && !var3) {
            this.load();
            this.attributePlacements(var2);
            HashSet var4 = new HashSet();

            for (C_40996800 var6 : new ArrayList(var2.f_26407825.f_51003174)) {
               if (var6 != null && var6 != var2.f_28396371 && !ignored(var2, var6)) {
                  UUID var7 = var6.m_90846921();
                  var4.add(var7);
                  this.announcePrevious(var2, var6);
                  Recovered_1.PlayerData var8 = this.players.get(var7);
                  if (var8 == null) {
                     var8 = new Recovered_1.PlayerData();
                     this.players.put(var7, var8);
                  }

                  this.record(var6, var8);
                  if (this.autoblock.getBoolean() && var8.autoblockTicks >= 10) {
                     this.flag(var2, var6, S.d("lVkbP9fTQOS7BCe1Ci+B1efE", -1005839633), 1);
                     var8.autoblockTicks = 0;
                  }

                  if (this.bridgeAssist.getBoolean() && this.bridgeAssist(var6, var8)) {
                     this.flag(var2, var6, S.d("pWAbjdt1ZCdifUhKjAaRp8tGqRZrgeaoiUY=", 1959840084), 3);
                  }

                  if (this.scaffold.getBoolean() && this.scaffold(var6, var8)) {
                     this.flag(var2, var6, S.d("etgLFRciGxYw1GnCsZ1GaA==", 1521842697), 1);
                  }

                  if (this.stasis.getBoolean() && this.inStasis(var6, var8)) {
                     if (++var8.stasisTicks % 10 == 0) {
                        this.flag(var2, var6, S.d("ZSv7SPqfjmKEH/hw", 843599316), 1);
                     }
                  } else {
                     var8.stasisTicks = 0;
                  }
               }
            }

            this.players.keySet().retainAll(var4);
            final Minecraft var9 = var2;
            this.breaks.process(var2, this.fastMine.getBoolean(), this.noBreakDelay.getBoolean(), new Recovered_2d.Flagger() {
               @Override
               public void flag(C_40996800 var1, String var2x, int var3x) {
                  if (!Recovered_1.ignored(var9, var1)) {
                     Recovered_1.this.flag(var9, var1, var2x, var3x);
                  }
               }
            });
         }
      }
   }

   private static boolean ignored(Minecraft var0, C_40996800 var1) {
      return Bots.isBot(var0, var1);
   }

   private void record(C_40996800 var1, Recovered_1.PlayerData var2) {
      boolean var3 = var1.m_68650840() != null && var1.m_68650840().m_23235460() instanceof C_71827890;
      boolean var4 = var3 && var1.f_02492148 && var1.f_06061990 == 1;
      var2.samples
         .addLast(
            new double[]{
               var1.f_78826675,
               var1.f_31030949,
               var1.f_97691941,
               var1.f_47825615 ? 1.0 : 0.0,
               var1.f_80130373,
               var1.f_03549461,
               var3 ? 1.0 : 0.0,
               var4 ? 1.0 : 0.0
            }
         );

      while (var2.samples.size() > 40) {
         var2.samples.removeFirst();
      }

      var2.autoblockTicks = var1.f_02492148 && var1.m_12809585() ? var2.autoblockTicks + 1 : 0;
      int var5 = var1.f_41909716;
      int var6 = var1.f_06061990;
      if (var2.lastSwingProgress == 0 && var6 == 1) {
         var2.lastSwingTick = var5;
         var2.lastSwingItem = var1.m_68650840();
      }

      var2.lastSwingProgress = var6;
      boolean var7 = var1.m_40164672();
      if (var7 && !var2.lastCrouching) {
         var2.lastCrouchedTick = var5;
      }

      if (!var7 && var2.lastCrouching) {
         var2.lastStopCrouchingTick = var5;
      }

      var2.lastCrouching = var7;
   }

   private boolean scaffold(C_40996800 var1, Recovered_1.PlayerData var2) {
      int var3 = var2.scaffoldVl;
      boolean var4 = false;
      if (scaffoldGate(var1, var2, true) && scaffoldShape(var1, var2, window(var2))) {
         var3++;
         long var5 = System.currentTimeMillis();
         if (var3 >= 10 && var5 - var2.scaffoldLastAlert > 1000L) {
            var2.scaffoldLastAlert = var5;
            var4 = true;
         }
      } else {
         var3 = Math.max(var3 - 1, 0);
      }

      var2.scaffoldVl = var3;
      return var4;
   }

   private static boolean scaffoldGate(C_40996800 var0, Recovered_1.PlayerData var1, boolean var2) {
      int var3 = var0.f_41909716;
      boolean var4 = var0.f_03549461 >= 70.0F;
      boolean var5 = var1.lastSwingItem != null && var1.lastSwingItem.m_23235460() instanceof C_71827890;
      return var4
            && var5
            && var3 - var1.lastSwingTick <= 10
            && var1.lastStopCrouchingTick >= var1.lastCrouchedTick
            && var3 - var1.lastStopCrouchingTick > 30
            && var1.samples.size() >= 20
         ? !var2 || Math.abs(moveYaw(var0.f_78826675 - var0.f_09368719, var0.f_97691941 - var0.f_84066837, var0.f_80130373)) >= 90.0F
         : false;
   }

   private static boolean scaffoldShape(C_40996800 var0, Recovered_1.PlayerData var1, double[][] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var2.length - 1; var5++) {
         var3 += Math.max(Math.abs(var2[var5][0] - var2[var5 + 1][0]), Math.abs(var2[var5][2] - var2[var5 + 1][2]));
      }

      double var19 = var3 / (var2.length - 1);
      double var7 = var0.f_09368719;
      double var9 = var0.f_84066837;
      double var11 = Math.toRadians(Math.toDegrees(Math.atan2(var0.f_97691941 - var9, var0.f_78826675 - var7)) - 90.0);
      int var13 = baseY(var7, var0.f_31030949, var9);
      double var14 = distance(var2[var2.length - 1], var2[0]);
      boolean var16 = air(var0.f_78826675 + 2.0 * Math.cos(var11), var13, var0.f_97691941 + 2.0 * Math.sin(var11));
      boolean var17 = standsOn(var1.lastSwingItem, var7, var13, var9);
      boolean var18 = true;
      if (var0.f_47825615) {
         var18 = air(var7, var13 - 1, var9) && air(var7, var13 - 2, var9);
      }

      return var19 >= 0.14 && var14 > 3.4 && var16 && var17 && var18;
   }

   private static double[][] window(Recovered_1.PlayerData var0) {
      double[][] var1 = var0.samples.toArray(new double[0][]);
      double[][] var2 = new double[20][];

      for (int var3 = 0; var3 < 20; var3++) {
         var2[var3] = var1[var1.length - 1 - var3];
      }

      return var2;
   }

   private static int baseY(double var0, double var2, double var4) {
      int var6 = C_45510667.m_80489169(var2);

      for (int var7 = 0; var7 < 3; var7++) {
         if (!air(var0, var6 - var7, var4)) {
            return var6 - var7;
         }
      }

      return var6;
   }

   private static boolean standsOn(C_88708284 var0, double var1, int var3, double var4) {
      Minecraft var6 = Minecraft.m_20213497();
      if (var6.f_26407825 != null && var0 != null && var0.m_23235460() instanceof C_71827890) {
         C_81592558 var7 = var6.f_26407825.m_77852500(new C_32594356(C_45510667.m_80489169(var1), var3, C_45510667.m_80489169(var4))).m_41958956();
         return var7 == ((C_71827890)var0.m_23235460()).m_96251309();
      } else {
         return false;
      }
   }

   private static boolean air(double var0, int var2, double var3) {
      Minecraft var5 = Minecraft.m_20213497();
      return var5.f_26407825 != null && var5.f_26407825.m_64558657(new C_32594356(C_45510667.m_80489169(var0), var2, C_45510667.m_80489169(var3)));
   }

   private static double distance(double[] var0, double[] var1) {
      double var2 = var0[0] - var1[0];
      double var4 = var0[1] - var1[1];
      double var6 = var0[2] - var1[2];
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   private static float moveYaw(double var0, double var2, float var4) {
      return Math.abs(var0) < 1.0E-8 && Math.abs(var2) < 1.0E-8 ? 0.0F : (float)movementYawOffset(var0, var2, var4);
   }

   private void noteBlock(C_32594356 var1, C_15815210 var2) {
      C_81592558 var3 = var2.m_41958956();
      if (var3.m_80029306() != C_89604096.f_74758574 && var3.m_80029306().m_99009358() && var3.m_76696200()) {
         this.placeEvents.add(new Recovered_1.Placed(var1, var3));
      }
   }

   private void attributePlacements(Minecraft var1) {
      if (var1.f_26407825 != null) {
         Recovered_1.Placed var2;
         while ((var2 = this.placeEvents.poll()) != null) {
            C_40996800 var3 = null;
            double var4 = 36.0;
            double var6 = var2.pos.m_32364273() + 0.5;
            double var8 = var2.pos.m_62825721() + 0.5;
            double var10 = var2.pos.m_23514936() + 0.5;

            for (C_40996800 var13 : var1.f_26407825.f_51003174) {
               Recovered_1.PlayerData var14 = var13 == var1.f_28396371 ? null : this.players.get(var13.m_90846921());
               C_88708284 var15 = var13.m_68650840();
               if (var14 != null
                  && var15 != null
                  && var15.m_23235460() instanceof C_71827890
                  && ((C_71827890)var15.m_23235460()).m_96251309() == var2.block
                  && (var13.f_02492148 || var13.f_41909716 - var14.lastSwingTick <= 3)) {
                  double var16 = var13.f_78826675 - var6;
                  double var18 = var13.f_31030949 + var13.m_75246573() - var8;
                  double var20 = var13.f_97691941 - var10;
                  double var22 = var16 * var16 + var18 * var18 + var20 * var20;
                  if (var22 < var4) {
                     var4 = var22;
                     var3 = var13;
                  }
               }
            }

            if (var3 != null) {
               Recovered_1.PlayerData var24 = this.players.get(var3.m_90846921());
               var24.placeTicks.addLast(var3.f_41909716);

               while (var24.placeTicks.size() > 40) {
                  var24.placeTicks.removeFirst();
               }
            }
         }
      }
   }

   private boolean inStasis(C_40996800 var1, Recovered_1.PlayerData var2) {
      if (var1.m_38054694() || var1.m_68650840() == null || !(var1.m_68650840().m_23235460() instanceof C_71827890)) {
         return false;
      }

      if (hasSupportBelow(var1)) {
         return false;
      }

      double[][] var3 = var2.samples.toArray(new double[0][]);
      int var4 = var3.length;
      if (var4 < 4) {
         return false;
      }

      double var5 = var3[var4 - 1][0] - var3[var4 - 4][0];
      double var7 = var3[var4 - 1][1] - var3[var4 - 4][1];
      double var9 = var3[var4 - 1][2] - var3[var4 - 4][2];
      if (!(Math.abs(var5) > 0.05) && !(Math.abs(var7) > 0.05) && !(Math.abs(var9) > 0.05)) {
         if (!var1.f_02492148 && var1.f_41909716 - var2.lastSwingTick > 4) {
            return false;
         }

         for (int var12 : var2.placeTicks) {
            int var13 = var1.f_41909716 - var12;
            if (var13 >= 0 && var13 <= 10) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean hasSupportBelow(C_40996800 var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_26407825 == null) {
         return true;
      }

      C_82690114 var2 = var0.m_41837471();
      int var3 = C_45510667.m_80489169(var2.f_80314167 - 0.1);
      int var4 = C_45510667.m_80489169(var2.f_87518512);
      int var5 = C_45510667.m_80489169(var2.f_89130367);
      int var6 = C_45510667.m_80489169(var2.f_85940458);
      int var7 = C_45510667.m_80489169(var2.f_24562106);

      for (int var8 = var4; var8 <= var5; var8++) {
         for (int var9 = var6; var9 <= var7; var9++) {
            if (!var1.f_26407825.m_64558657(new C_32594356(var8, var3, var9))) {
               return true;
            }
         }
      }

      return false;
   }

   private static double movementYawOffset(double var0, double var2, float var4) {
      double var5 = Math.toDegrees(Math.atan2(var2, var0)) - 90.0;
      double var7 = (var5 - var4) % 360.0;
      if (var7 < -180.0) {
         var7 += 360.0;
      } else if (var7 > 180.0) {
         var7 -= 360.0;
      }

      return var7;
   }

   private void noteSneak(C_42699272 var1) {
      List var2 = var1.m_11915367();
      if (var2 != null) {
         for (Object var4 : var2) {
            C_95179189 var5 = (C_95179189)var4;
            if (var5.m_34487317() == 0 && var5.m_25249027() instanceof Byte) {
               boolean var6 = ((Byte)var5.m_25249027() & 2) != 0;
               long var7 = System.currentTimeMillis();
               long[] var9 = this.sneakTimes.get(var1.m_15683224());
               if (var9 == null) {
                  if (!var6) {
                     continue;
                  }

                  if (this.sneakTimes.size() > 256) {
                     this.pruneSneaks(var7);
                  }

                  var9 = new long[]{0L, 0L, -1L, 0L};
                  this.sneakTimes.put(var1.m_15683224(), var9);
               }

               boolean var10 = var9[3] != 0L;
               if (var6 && !var10) {
                  var9[0] = var7;
               } else if (!var6 && var10) {
                  var9[1] = var7;
                  var9[2] = var9[0] > 0L ? var7 - var9[0] : -1L;
               }

               var9[3] = var6 ? 1L : 0L;
            }
         }
      }
   }

   private void pruneSneaks(long var1) {
      Iterator var3 = this.sneakTimes.values().iterator();

      while (var3.hasNext()) {
         long[] var4 = (long[])var3.next();
         if (var1 - Math.max(var4[0], var4[1]) > 10000L) {
            var3.remove();
         }
      }
   }

   private long lastTapMs(C_40996800 var1) {
      long[] var2 = this.sneakTimes.get(var1.m_27036738());
      return var2 != null && var2[2] >= 0L && System.currentTimeMillis() - var2[1] <= 400L ? var2[2] : -1L;
   }

   private boolean bridgeAssist(C_40996800 var1, Recovered_1.PlayerData var2) {
      int var3 = var1.f_41909716;
      int var4 = var2.lastStopCrouchingTick;
      if (!var1.m_40164672() && var4 > 0 && var4 != var2.lastCountedUnsneak && var3 - var4 <= 2) {
         int var5 = var4 - var2.lastCrouchedTick;
         boolean var6 = var1.m_68650840() != null && var1.m_68650840().m_23235460() instanceof C_71827890;
         boolean var7 = var2.lastSwingTick >= var4 - 1 && var2.lastSwingTick <= var4 + 2;
         long var8 = this.lastTapMs(var1);
         boolean var10 = var5 >= 1 && (var8 >= 0L ? var8 <= 80L : var5 * 50L <= 80L);
         if (var10 && var6 && var1.f_03549461 >= 70.0F && var7) {
            var2.lastCountedUnsneak = var4;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void flag(Minecraft var1, C_40996800 var2, String var3, int var4) {
      if (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var2)) {
         Recovered_1.PlayerData var5 = this.players.get(var2.m_90846921());
         if (var5 == null) {
            var5 = new Recovered_1.PlayerData();
            this.players.put(var2.m_90846921(), var5);
         }

         int var6 = var5.flags.containsKey(var3) ? var5.flags.get(var3) + 1 : 1;
         var5.flags.put(var3, var6);
         if (var6 >= var4) {
            long var7 = System.currentTimeMillis();
            int var9 = 0;

            for (int var11 : var5.flags.values()) {
               var9 += var11;
            }

            boolean var14 = this.isCheater(var2.m_90846921(), var2.m_98997855());
            if (var9 >= this.threshold.getInt(5) && !var14) {
               this.markCheater(var1, var2, var5);
            } else if (var14) {
               this.remember(var2, var5);
            }

            long var15 = this.flagInterval.getInt(20) * 1000L;
            Long var13 = var5.lastFlagAt.get(var3);
            if (var15 <= 0L || var13 == null || var7 - var13 > var15) {
               var5.lastFlagAt.put(var3, var7);
               Conditions.message(
                  S.d("fz0hpRqK8jiPUwn4OlNqi4ms", -1152619231),
                  teamName(var1, var2) + S.d("ofo8ws7gH89K3fDssf+ogbfL3iYe2aK6q7I=", 1777259819) + var3 + S.d("wYAwBFoN1h50hVxH", -1352622351) + var6,
                  flagLineId(var2, var3)
               );
               if (this.shouldPing.getBoolean() && var7 - this.lastPing >= 1500L) {
                  this.lastPing = var7;
                  var1.f_28396371.m_78335131(S.d("Y4UV1rFUwm2y73LDE/DQODTUzl8=", 99325848), 1.0F, 1.0F);
               }
            }
         }
      }
   }

   private static int flagLineId(C_40996800 var0, String var1) {
      int var2 = 31 * var0.m_90846921().hashCode() + var1.hashCode();
      return var2 == 0 ? 1 : var2;
   }

   private static String teamName(Minecraft var0, C_40996800 var1) {
      if (var0.f_26407825 == null) {
         return var1.m_98997855();
      }

      C_97595263 var2 = var0.f_26407825.m_63054104().m_42132668(var1.m_98997855());
      return C_97595263.m_12027240(var2, var1.m_98997855());
   }

   private void markCheater(Minecraft var1, C_40996800 var2, Recovered_1.PlayerData var3) {
      Recovered_1.Cheater var4 = this.remember(var2, var3);
      this.announced.add(var2.m_90846921());
      Conditions.message(
         S.d("N2aABX/b8zKaiOnKNQko7k4d", -1484666280),
         S.d("QlKlHQ==", 729927361)
            + teamName(var1, var2)
            + S.d("4fStD58XXhQUfQhWKlTCTjOT5FvHUdTTfM2wItZUv2tv82ci", 2060275477)
            + var4.describe()
            + S.d("yEM=", -684274085)
      );
      if (this.popup.getBoolean()) {
         this.popupName = var2.m_98997855();
         this.popupFlags = var4.describe();
         this.popupAt = System.currentTimeMillis();
      }

      var1.f_28396371.m_78335131(S.d("+GOHYN14cT0DUJKNzC6pQDJtg38=", 1141587476), 1.0F, 0.5F);
   }

   private Recovered_1.Cheater remember(C_40996800 var1, Recovered_1.PlayerData var2) {
      Recovered_1.Cheater var3 = this.cheaters.get(var1.m_90846921());
      if (var3 == null) {
         var3 = new Recovered_1.Cheater(var1.m_90846921(), var1.m_98997855());
         this.cheaters.put(var1.m_90846921(), var3);
      }

      var3.name = var1.m_98997855();

      for (Entry var5 : var2.flags.entrySet()) {
         Integer var6 = var3.flags.get(var5.getKey());
         var3.flags.put((String)var5.getKey(), Math.max(var6 == null ? 0 : var6, (Integer)var5.getValue()));
      }

      this.save();
      return var3;
   }

   private void announcePrevious(Minecraft var1, C_40996800 var2) {
      UUID var3 = var2.m_90846921();
      if (!this.announced.contains(var3)) {
         Recovered_1.Cheater var4 = this.cheaterFor(var3, var2.m_98997855());
         if (var4 != null) {
            this.announced.add(var3);
            Conditions.message(
               S.d("jykzNM9HJrGCCQTt6U31+zy5", -621497759),
               S.d("S5TR8iupDUSyt6sD", 162513107)
                  + var2.m_98997855()
                  + S.d(
                     "tITcYEqBf2yCFpjyyS92KGDnrOeSQT24Yw+r9gID5S4h+5UxksOAshGE65YEy17sd5KavbHk9/zZTSmhUF/pzqYadR7H82kV2gmH/Zkaj/05PLekhsETTqPc87rcoUmrPExtnw==",
                     595453466
                  )
                  + var4.describe()
            );
            if (this.blacklistWarn.getBoolean() && this.shouldPing.getBoolean() && System.currentTimeMillis() - this.lastPing >= 1500L) {
               this.lastPing = System.currentTimeMillis();
               var1.f_28396371.m_78335131(S.d("D9NwfRx2sLyIHdixI3lp6abRP9g=", 7614830), 1.0F, 0.5F);
            }
         }
      }
   }

   private static File file() {
      return new File(
         new File(Minecraft.m_20213497().f_25803373, S.d("HvDf1bfJxR772Q==", 2053237893)),
         S.d("sdfvdAhUM9PPCYZUDjziCh7H6aCqcUUz13f/1gYW/SLq5v5p6vpW+DuXZa2/dqbg", -647064245)
      );
   }

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         File var1 = file();
         if (var1.exists()) {
            try (FileReader var2 = new FileReader(var1)) {
               JsonObject var4 = new JsonParser().parse(var2).getAsJsonObject();

               for (JsonElement var7 : var4.has(S.d("bi2Th/p0TxQn3bdTxjk=", 1281595873)) && var4.get(S.d("LttB6oQOt9TzK2DRiHY=", 1144619648)).isJsonArray()
                  ? var4.getAsJsonArray(S.d("bvhfw0usj83n77TzeQo=", 582100840))
                  : new JsonArray()) {
                  JsonObject var8 = var7.getAsJsonObject();
                  UUID var9 = UUID.fromString(var8.get(S.d("urgwbTvQik4=", 744708199)).getAsString());
                  Recovered_1.Cheater var10 = new Recovered_1.Cheater(
                     var9, var8.has(S.d("0Cp2omy//lw=", 637764990)) ? var8.get(S.d("2NO7xSwWlnA=", -1816252925)).getAsString() : ""
                  );
                  if (var8.has(S.d("lWIwTK2TeaAmXkcm", 727834073))) {
                     var10.reason = var8.get(S.d("TXfTaCRwjgyNpb17", -1370194661)).getAsString();
                  }

                  if (var8.has(S.d("Ds+iV/WuxUPh/Q==", 506963575)) && var8.get(S.d("7hqoQjXjSv48xQ==", 867069752)).isJsonObject()) {
                     for (Entry var12 : var8.getAsJsonObject(S.d("iCHpoTXqcHHO4A==", -393427118)).entrySet()) {
                        var10.flags.put((String)var12.getKey(), ((JsonElement)var12.getValue()).getAsInt());
                     }
                  }

                  this.cheaters.put(var9, var10);
               }
            } catch (Exception var23) {
               this.cheaters.clear();
            }
         }
      }
   }

   private void save() {
      File var1 = file();
      File var2 = var1.getParentFile();
      if (var2.exists() || var2.mkdirs()) {
         JsonObject var3 = new JsonObject();
         JsonArray var4 = new JsonArray();

         for (Recovered_1.Cheater var6 : this.cheaters.values()) {
            JsonObject var7 = new JsonObject();
            var7.addProperty(S.d("fiOljfxUNzo=", -1663280659), var6.uuid.toString());
            var7.addProperty(S.d("GVqdyDSsHuY=", 956332093), var6.name);
            if (var6.reason != null) {
               var7.addProperty(S.d("HxS0sYS1mDVz3c5u", 1117420044), var6.reason);
            }

            JsonObject var8 = new JsonObject();

            for (Entry var10 : var6.flags.entrySet()) {
               var8.addProperty((String)var10.getKey(), (Number)var10.getValue());
            }

            var7.add(S.d("3M9Qpk6RUQFZMQ==", 1715171657), var8);
            var4.add(var7);
         }

         var3.add(S.d("SbzewrCxRdzIfyStzaU=", 1889855927), var4);

         try (FileWriter var22 = new FileWriter(var1)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(var3, var22);
         } catch (Exception var21) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.popupName != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         long var3 = System.currentTimeMillis() - this.popupAt;
         if (var3 > 5000L) {
            this.popupName = null;
         } else {
            C_23014920 var5 = font();
            int[] var6 = size(var5, this.popupName, this.popupFlags);
            float var7 = this.hudScale();
            int var8 = Math.round(var6[0] * var7);
            int var9 = Math.round(var6[1] * var7);
            int[] var10 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), var8, var9);
            float var11 = var3 < 300L ? (float)var3 / 300.0F : (var3 > 4700L ? (float)(5000L - var3) / 300.0F : 1.0F);
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
            int var13 = Math.round(-var9 + (var10[1] + var9) * var12);
            C_37925375.m_55305366();
            C_37925375.m_36201038(var10[0], var13, 0.0F);
            C_37925375.m_77345436(var7, var7, 1.0F);
            drawPopup(var5, 0, 0, var6[0], var6[1], this.popupName, this.popupFlags, 1.0F);
            C_37925375.m_23590488();
         }
      }
   }

   private static C_23014920 font() {
      return Snowy.instance.getGuiConfig().noticeFont();
   }

   private static int[] size(C_23014920 var0, String var1, String var2) {
      String var3 = S.d("DL9UYbwXC4nLe6rvwGEKf5hVljSehjDBnKDntP7sh8dqhiAdiqfS+g==", 2060853152);
      int var4 = Math.max(var0.m_09235706(var3), Math.max(var0.m_09235706(var1), var0.m_09235706(var2)));
      return new int[]{var4 + 16, 38};
   }

   private static void drawPopup(C_23014920 var0, int var1, int var2, int var3, int var4, String var5, String var6, float var7) {
      Theme.refresh();
      int var8 = Theme.accent();
      int[] var9 = Theme.stops();
      if (Snowy.instance.getGuiConfig().glow()) {
         Draw.glow(var1, var2, var3, var4, 5.0F, 8.0F, 1879048192, null);
         Draw.round(var1, var2, var3, var4, 5.0F, Theme.window() & 16777215 | -436207616);
         Draw.roundGradient(var1, var2, var3, var4, 5.0F, var9, 24);
         Draw.roundVertical(var1, var2, var3, var4, 5.0F, 318767103, 16777215);
         Draw.roundOutline(var1, var2, var3, var4, 5.0F, 1.0F, 1023410175, var9);
         Draw.roundGradient(var1 + 3, var2 + 6, 2.0F, var4 - 12, 1.0F, var9, 255);
         if (var0 instanceof SmoothFont) {
            ((SmoothFont)var0)
               .drawGlow(S.d("TpPzqcrQwPZBzItYyfUtS1gOfJZTCsHNbRd/PleD/yMqH8bW1lJhxg==", -1853869194), var1 + 9, var2 + 4, -1275068416 | var8 & 16777215);
         }

         var0.m_27673420(S.d("HdCkXs+QnvN4809lYhm7WjRq9KoYN5Fb9pQCB3KhLUnwyNi9rFNPNA==", 182491589), var1 + 9, var2 + 4, var8);
         var0.m_27673420(var5, var1 + 9, var2 + 15, Theme.text());
         var0.m_27673420(var6, var1 + 9, var2 + 26, Theme.textDim());
      } else {
         C_29058632.m_57734177(var1, var2, var1 + var3, var2 + var4, Theme.window());
         Gradient.rect(var1, var2, var1 + var3, var2 + var4, var9, 34);
         Gradient.rect(var1, var2, var1 + 2, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         Gradient.rect(var1 + 2, var2 + var4 - 1, var1 + var3, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         var0.m_27673420(S.d("XO6YzKS7Gyi9aEHZuKJcH9roBy1i5eLRO++FY38bcC1xP2zAjsBIVA==", -2070391637), var1 + 7, var2 + 4, var8);
         var0.m_27673420(var5, var1 + 7, var2 + 15, Theme.text());
         var0.m_27673420(var6, var1 + 7, var2 + 26, Theme.textDim());
      }
   }

   public void samplePopup() {
      this.popupName = S.d("VZqvntUARFgeTQ==", 2065455493);
      this.popupFlags = S.d("SetvoDh1Ra5T7HMvzdkThkPsagARXHhTyxLWB0tyNwcbYh8NtimvSoFD9LJ5fYVlTV8=", 1301122083);
      this.popupAt = System.currentTimeMillis();
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.12);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(C_23014920 var1) {
      return size(font(), S.d("i34LMxAfdMvAZA==", 1136205619), S.d("KyVnhipxUz3Sf4LVXI8P/wo8j9DJxuUNQsVeOxVOSJKb/1ZNPXaZ6az5TIlGSZduOsM=", -1683847784));
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      int[] var4 = this.previewSize(var1);
      drawPopup(
         font(),
         var2,
         var3,
         var4[0],
         var4[1],
         S.d("mOOwKuXO+qjTeg==", -698736425),
         S.d("oPo7VLg6vJTGtNOvt2LptRKQiZMgOGutM6dK6kRij+pb6XmBaIbmDqdAgLv6xxCOiis=", 903569749),
         1.0F
      );
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }

   private static final class Cheater {
      final UUID uuid;
      String name;
      String reason;
      final Map<String, Integer> flags = new LinkedHashMap<>();

      Cheater(UUID var1, String var2) {
         this.uuid = var1;
         this.name = var2;
      }

      String describe() {
         StringBuilder var1 = new StringBuilder();
         if (this.reason != null && !this.reason.isEmpty()) {
            var1.append(this.reason);
         }

         for (Entry var3 : this.flags.entrySet()) {
            var1.append(var1.length() == 0 ? "" : S.d("1QtZRw==", -311151828))
               .append((String)var3.getKey())
               .append(S.d("YA1H2A==", 1968900256))
               .append(var3.getValue());
         }

         return var1.toString();
      }
   }

   private static final class Placed {
      final C_32594356 pos;
      final C_81592558 block;

      Placed(C_32594356 var1, C_81592558 var2) {
         this.pos = var1;
         this.block = var2;
      }
   }

   private static final class PlayerData {
      final ArrayDeque<double[]> samples = new ArrayDeque<>();
      final Map<String, Integer> flags = new HashMap<>();
      final Map<String, Long> lastFlagAt = new HashMap<>();
      int autoblockTicks;
      int lastSwingProgress;
      int lastSwingTick;
      C_88708284 lastSwingItem;
      boolean lastCrouching;
      int lastCrouchedTick;
      int lastStopCrouchingTick;
      int lastCountedUnsneak = Integer.MIN_VALUE;
      int scaffoldVl;
      long scaffoldLastAlert;
      final ArrayDeque<Integer> placeTicks = new ArrayDeque<>();
      int stasisTicks;

      private PlayerData() {
      }
   }
}
