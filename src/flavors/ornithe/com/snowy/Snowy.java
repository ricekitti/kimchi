package com.snowy;

import com.snowy.auth.Licensing;
import com.snowy.auth.Presence;
import com.snowy.auth.S;
import com.snowy.chat.ChatClient;
import com.snowy.chat.ChatSettings;
import com.snowy.config.Configuration;
import com.snowy.config.Profiles;
import com.snowy.core.event.EventBus;
import com.snowy.gui.CommandFriend;
import com.snowy.gui.CommandSnowy;
import com.snowy.gui.GuiConfig;
import com.snowy.gui.GuiFrameInput;
import com.snowy.gui.GuiOpener;
import com.snowy.gui.ModuleHud;
import com.snowy.gui.ShotTour;
import com.snowy.gui.Theme;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.module.utility.statustracker.StatusTracker;
import com.snowy.rotation.MixinProbe;
import com.snowy.script.ScriptManager;
import com.snowy.util.AboveNametag;
import com.snowy.util.FriendClick;
import com.snowy.util.InboundPackets;
import com.snowy.util.PlaceWatch;
import com.snowy.util.ServerRotationRender;
import com.snowy.util.StartProgress;
import com.snowy.util.Weapons;
import com.snowy.util.WorldOverlay;
import com.snowy.z.Recovered_1;
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2c;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2h;
import com.snowy.z.Recovered_2i;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2q;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_2y;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_34;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3g;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3l;
import com.snowy.z.Recovered_3t;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_7;
import com.snowy.z.Recovered_9;
import com.snowy.z.a;
import com.snowy.z.c;
import com.snowy.z.e;
import com.snowy.z.i;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.q;
import com.snowy.z.s;
import com.snowy.z.v;
import com.snowy.z.z;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_53421322;
import org.apache.logging.log4j.LogManager;

public final class Snowy {
   public static final EventBus EVENTS = new EventBus();
   public static final String MOD_ID = S.d("VEf4UJAXP4JYCuS2", 1336507654);
   private static final String OLD_NAME = S.d("+nFGjG9bKwJBBGIkmYk=", 528251625);
   public static final String NAME = S.d("ickGkrk8/a6RqrxM", -1037107675);
   public static final String VERSION = S.d("YTEN6he5mWx1nBnQrQI=", -1811421023);
   public static Snowy instance;
   private Configuration configuration;
   private Profiles profiles;
   private Binds binds;
   private GuiConfig guiConfig;
   private l entityDistanceConfig;
   private Recovered_2o antiPearlConfig;
   private Recovered_12 antiPearlHandler;
   private Recovered_1w overlayConfig;
   private Recovered_41 overlayManager;
   private Recovered_9 rejoin;
   private Recovered_15 voidResources;
   private ScriptManager scriptManager;
   private Recovered_3j timerWaterBeacon;
   private Recovered_2y blockCheck;
   private q partyDodge;
   private Recovered_7 rankBegger;
   private Recovered_14 ignoreFatigue;
   private Recovered_1c velocity;
   private Recovered_35 autoBuffer;
   private e displace;
   private Recovered_20 fisherMan;
   private c clutchAssist;
   private Recovered_37 fastMine;
   private z bedNuker;
   private Recovered_22 aimAssist;
   private Recovered_40 autoClicker;
   private Recovered_2t autoBlock;
   private Recovered_2g stasis;
   private Recovered_2x fly;
   private Recovered_1r veloBuffer;
   private Recovered_2i autoChest;
   private n opsec;
   private Recovered_3a invManager;
   private o trajectories;
   private Recovered_34 buildLimit;
   private Recovered_1q packetLossDetect;
   private Recovered_2u blockIn;
   private PlaceWatch placeWatch;
   private ServerRotationRender serverRotation;
   private Recovered_1y replayRat;
   private Recovered_26 bedDefender;
   private Recovered_1h nickHider;
   private StatusTracker statusTracker;
   private Recovered_3v autoLeave;
   private Recovered_3 aimbot;
   private Recovered_2r rodAimbot;
   private Recovered_1 anticheat;
   private Recovered_28 antiInvis;
   private v lunarSpoofer;
   private Recovered_2p resourceTracker;
   private Recovered_1e teamUpgrades;
   private AboveNametag aboveNametag;
   private Recovered_46 genTimers;
   private ModuleHud moduleHud;
   private Recovered_1b cosmetics;
   private Recovered_3e ghostHand;
   private i tabStats;
   private s bedPlates;
   private Recovered_21 potionHud;

   public Snowy() {
      instance = this;
   }

   private static void carryOver(File var0, File var1) {
      try {
         copyIfMissing(new File(var0, S.d("lBHUuP7nqGgRdHNe7DPdP49iBMO4MA==", 128528999)), new File(var0, S.d("usB7babiF7gliUdqHtEbgYNi", -378555075)));
         File var2 = new File(var1, S.d("ZZMJ6SE+HkHwcyh6", -1868143819));
         copyIfMissing(
            new File(var2, S.d("kkoOQJOUfriUDOgiaXvQwfGnK9hLiirm9USHkgc9ZsJ8+z19VQ2QS7JUUvo=", -2098598696)),
            new File(var2, S.d("2oV6BTKc3Zta0k+kBXHFE6186frord7GdiMJ8OZvyD3oyreCI3ALZw==", -1788731063))
         );
         copyIfMissing(
            new File(var2, S.d("2BDo4LzU7ZIgXQu4/mmlqbRQw4AKgPjGAQPRWg5TtPs/xGdVb4MhJL6qVMpgq2O+09MBA1Rar3gMScue", 141791362)),
            new File(var2, S.d("vQXs8CLsqSOXBr06IS9axWmLOLSYj1wbAZXaOMPzFT6uQxD6Imbga87ZGw796Xr4M1RyLlV8WfM=", 625017209))
         );
         Path var3 = new File(var1, S.d("nIuZTR1Xjlb8LVH4KgM=", -620931588)).toPath();
         Path var4 = new File(var1, S.d("bfmtyL3MeMnbxQ==", 1326471018)).toPath();
         if (!Files.isDirectory(var3) || Files.exists(var4)) {
            return;
         }

         ArrayList var5 = new ArrayList();

         try (Stream var6 = Files.walk(var3)) {
            var6.forEach(var5::add);
         }

         for (Path var21 : var5) {
            Path var8 = var4.resolve(var3.relativize(var21).toString());
            if (Files.isDirectory(var21)) {
               Files.createDirectories(var8);
            } else if (var21.toString().endsWith(S.d("nXEsaRXwWBXkrg==", 503352214))) {
               String var9 = new String(Files.readAllBytes(var21), S.d("nq4zvbOJ01askw==", 515987360));
               var9 = var9.replace(S.d("hWCqHT2pZ6gkDUQiXDAEpPGqr+r5pvI0", -202497385), S.d("Cyt3JTsZw55tVQqe5Ac9mFuj+Mk=", -1059410904));
               Files.write(var8, var9.getBytes(S.d("zeJcriETr/UDxQ==", 122550982)));
            } else {
               Files.copy(var21, var8);
            }
         }

         System.out
            .println(
               S.d("RlFiaGIxJ618x+bIn3tYnVHjtjzMpxD1DYEDZ4jHfau79Q2UqcztOdnD7Qc=", -879164415)
                  + var5.size()
                  + S.d("+d+q5xTJwfEm7wfDv2pdf8t8/keLNxZC", -594257883)
                  + var3
            );
      } catch (Exception var19) {
         System.out
            .println(
               S.d("WzHoQbnXPFm0RGLbWlIQ5fC4S7/WQwk41S9IG7zzZv9kFxnZVtEaUrAOY35yOzqHoQZxuliEFe7sD0lVKe2XBnkohiHw8j7r6N8L00idtt9nsSp+DxC1ZXCY", -1895823954)
                  + var19
            );
      }
   }

   private static void copyIfMissing(File var0, File var1) throws IOException {
      if (var0.isFile() && !var1.exists()) {
         var1.getParentFile().mkdirs();
         Files.copy(var0.toPath(), var1.toPath());
      }
   }

   public void preInit(File var1) {
      StartProgress.step(24, S.d("ZL0GFe1xDU3Ie3BFNQ0c6eBgI7sOr78IW8PBSbBCgsO542buSHfY3urc", 154429216));
      Licensing.enforce(Minecraft.m_20213497().f_25803373);
      LogManager.getLogger(S.d("advCctGpu7X1M7Je", -1530689639)).info(S.d("Gp5yV/6YTD9KMU28ONv0kpKxdKz1ug==", -2094120778), new Object[]{Licensing.status()});
      File var2 = var1.getParentFile() != null ? var1.getParentFile() : Minecraft.m_20213497().f_25803373;
      carryOver(var1, var2);
      StartProgress.step(27, S.d("gdd5nj63ypzzz3XuLyFtoW0o/I7aPyMVaqoguuZ2/3GqJ65dYm6Pd9QO", 1157600560));
      this.configuration = new Configuration(new File(var1, S.d("wPgCXeAcmSkPIhyiEV18ILXh", -1323020438)));
      this.profiles = new Profiles(this.configuration, new File(new File(var2, S.d("207+Vqtg1ZzKOA==", 1092724198)), S.d("wSE08LKC7RzIqHv2bho=", -1986062590)));
      StartProgress.step(32, S.d("bSW98swtDMBmWT4Spx7/9Qttlqdr95CtlMKObcZ2", -44952715));
      this.entityDistanceConfig = new l(this.configuration);
      Weapons.init(this.configuration);
      this.antiPearlConfig = new Recovered_2o(this.configuration);
      this.overlayConfig = new Recovered_1w(this.configuration);
      this.rejoin = new Recovered_9(this.configuration);
      this.voidResources = new Recovered_15(this.configuration);
      this.scriptManager = new ScriptManager(this.configuration);
      if (this.configuration.hasCategory(S.d("iThs/dexdoX0MEWQxXLap4bYJQKJLw==", -317488043))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("r29bKh29Cu44dp80T8mh5EUGoISc3A==", -565158122)));
      }

      this.timerWaterBeacon = new Recovered_3j(this.configuration);
      this.blockCheck = new Recovered_2y(this.configuration);
      this.partyDodge = new q(this.configuration);
      this.rankBegger = new Recovered_7(this.configuration);
      this.ignoreFatigue = new Recovered_14(this.configuration);
      this.velocity = new Recovered_1c(this.configuration);
      this.autoBuffer = new Recovered_35(this.configuration);
      this.displace = new e(this.configuration);
      this.fisherMan = new Recovered_20(this.configuration);
      StartProgress.step(40, S.d("S9Ym6qflg2klb8ZTBZhJPyVabuQ/+N7N8TRohnGE", 2128863168));

      for (String var6 : new String[]{
         S.d("bok0+tFqhs84TJR+bxiQUxvr", 81510805), S.d("Z4BEwZnHM7+4y/VZfFI=", -1134062606), S.d("Og6XZk++dC3KFLsXiSYJ/5eD", -135075743)
      }) {
         if (this.configuration.hasCategory(var6)) {
            this.configuration.removeCategory(this.configuration.getCategory(var6));
         }
      }

      this.clutchAssist = new c(this.configuration);
      this.fastMine = new Recovered_37(this.configuration);
      this.bedNuker = new z(this.configuration);
      this.aimAssist = new Recovered_22(this.configuration);
      this.autoClicker = new Recovered_40(this.configuration);
      this.autoBlock = new Recovered_2t(this.configuration);
      this.stasis = new Recovered_2g(this.configuration);
      this.fly = new Recovered_2x(this.configuration);
      this.veloBuffer = new Recovered_1r(this.configuration);
      this.autoChest = new Recovered_2i(this.configuration);
      this.opsec = new n(this.configuration);
      this.invManager = new Recovered_3a(this.configuration);
      this.trajectories = new o(this.configuration);
      this.buildLimit = new Recovered_34(this.configuration);
      this.packetLossDetect = new Recovered_1q(this.configuration);
      this.blockIn = new Recovered_2u(this.configuration);
      StartProgress.step(47, S.d("1qbdksxhuWsDzGrRwHR8DTlrLxy52a1eVWShAkgf", 1928070199));
      this.placeWatch = new PlaceWatch(this.configuration);
      this.serverRotation = new ServerRotationRender(this.configuration);
      this.replayRat = new Recovered_1y(this.configuration);
      this.bedDefender = new Recovered_26(this.configuration);
      this.nickHider = new Recovered_1h(this.configuration);
      this.statusTracker = new StatusTracker(this.configuration);
      this.autoLeave = new Recovered_3v(this.configuration);
      this.aimbot = new Recovered_3(this.configuration);
      this.rodAimbot = new Recovered_2r(this.configuration);
      if (this.configuration.hasCategory(S.d("WxqzjQW1BMuCQNajvLo8Y0OHo+7ktJqa", 1098330628))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("FlU+zZBHkSFppY2lMPUG4Jfz39ZoXYCM", 1364654181)));
      }

      this.anticheat = new Recovered_1(this.configuration);
      this.antiInvis = new Recovered_28(this.configuration);
      this.lunarSpoofer = new v(this.configuration);
      this.resourceTracker = new Recovered_2p(this.configuration);
      this.teamUpgrades = new Recovered_1e(this.configuration);
      this.aboveNametag = new AboveNametag(this.configuration);
      this.genTimers = new Recovered_46(this.configuration);
      this.moduleHud = new ModuleHud(this.configuration);
      this.cosmetics = new Recovered_1b(this.configuration);
      this.ghostHand = new Recovered_3e(this.configuration);
      this.tabStats = new i(this.configuration);
      this.bedPlates = new s(this.configuration);
      this.potionHud = new Recovered_21(this.configuration);
      new ChatSettings(this.configuration);
      StartProgress.step(55, S.d("6zHd3iJaXzmjcSQxlAvse35ocengCTcaKB3s9mbS", -201767246));
      this.configuration.removeCategory(this.configuration.getCategory(S.d("RDMYfPHsbVpI426Hjs8c/Rzm94zvZN5O+SD13o3ti98=", -2033679852)));
      Mods.makeAll(this.configuration);
      StartProgress.step(76, S.d("2UiDqv+TkDbw/11MlZUZKVmUx7gM1+dZdlvKGJaMWbCFfbRo3rqXHGzpxgN4rXxNf/hWOQ==", -361423410));
      this.binds = new Binds(this.configuration);
      this.guiConfig = new GuiConfig(this.configuration);
      StartProgress.step(79, S.d("NWtSsYcQOQesLpIAUXz2dIix6pSGTeRPN7MAZq1g+ZmR/bQQI0wKzA==", 195165655));
      this.configuration.save();
      final Configuration var7 = this.configuration;
      Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
         @Override
         public void run() {
            try {
               var7.save();
            } catch (Throwable var2x) {
            }
         }
      }, S.d("TKVJmONSzYMNW1ToOLqY++Yz73+FaS0p1loZW5wu4+pzOfwI", -1763479668)));
      this.antiPearlHandler = new Recovered_12(this.antiPearlConfig);
      this.profiles.onLoaded(new Runnable() {
         @Override
         public void run() {
            Snowy.this.entityDistanceConfig.sync();
            Weapons.listChanged();
            if (!Snowy.this.antiPearlConfig.enabled()) {
               Snowy.this.antiPearlHandler.restoreSlot();
               Snowy.this.antiPearlHandler.reset();
            }

            Theme.refresh();
            if (Snowy.this.moduleHud != null) {
               Snowy.this.moduleHud.configLoaded(Snowy.this.profiles.lastLoaded());
            }
         }
      });
      MixinProbe.report();
      this.overlayManager = new Recovered_41(this.overlayConfig);
   }

   public void init() {
      StartProgress.step(82, S.d("xIIvmFsahWutTPCzRjRTFl1lwSXRh92TrQNM66Zyp2pqLut6", -956447618));
      EVENTS.register(this.antiPearlHandler);
      EVENTS.register(new Recovered_3x(this.antiPearlConfig, this.antiPearlHandler));
      EVENTS.register(this.placeWatch);
      EVENTS.register(new Recovered_42());
      EVENTS.register(this.serverRotation);
      EVENTS.register(new Recovered_3l(this.overlayManager));
      EVENTS.register(new Recovered_2j(this.overlayManager));
      EVENTS.register(new Recovered_3g(this.overlayManager));
      EVENTS.register(new Recovered_2c(this.overlayManager));
      EVENTS.register(new a());
      EVENTS.register(this.rejoin);
      EVENTS.register(this.voidResources);
      EVENTS.register(this.scriptManager);
      EVENTS.register(new GuiFrameInput());
      if (ShotTour.wanted()) {
         EVENTS.register(new ShotTour());
      }

      StartProgress.step(84, S.d("Yn4SEBzBDvxDqxU8Xy89nZfUX1406lidYbJ+3yuZ", 2095958563));
      int[] var1 = this.scriptManager.reload();
      StartProgress.step(88, S.d("mtOUntq93XNiNsFTqH2l/HJpjIefAAaCR8i52eWk+b0TND1r", -1373662287));
      LogManager.getLogger(S.d("Ytl5IG2m66qBnVMx", 1218122795))
         .info(S.d("fsgK7Z0ZCAyG2sMkomgw73cCEc9WzYeY7GSAhpemM55IUTJUGx2Ie38KlSFaLhFA4mRqy35JRVAvdQ==", -1510901145), new Object[]{var1[0], var1[1]});
      EVENTS.register(this.timerWaterBeacon);
      EVENTS.register(this.blockCheck);
      EVENTS.register(this.partyDodge);

      for (Object var5 : this.partyDodge.handlers()) {
         EVENTS.register(var5);
      }

      EVENTS.register(this.rankBegger);
      EVENTS.register(this.ignoreFatigue);
      EVENTS.register(this.velocity);
      EVENTS.register(this.autoBuffer);
      EVENTS.register(this.displace);
      EVENTS.register(this.fisherMan);
      EVENTS.register(this.clutchAssist);
      EVENTS.register(this.bedNuker);
      EVENTS.register(this.aimAssist);
      EVENTS.register(this.autoClicker);
      EVENTS.register(this.autoBlock);
      EVENTS.register(this.stasis);
      EVENTS.register(this.veloBuffer);
      EVENTS.register(this.autoChest);
      EVENTS.register(this.opsec);
      EVENTS.register(this.trajectories);
      EVENTS.register(this.buildLimit);
      EVENTS.register(this.packetLossDetect);
      EVENTS.register(this.blockIn);
      EVENTS.register(this.replayRat);
      EVENTS.register(this.bedDefender);
      EVENTS.register(this.nickHider);
      EVENTS.register(this.statusTracker);
      EVENTS.register(this.autoLeave);
      EVENTS.register(this.aimbot);
      EVENTS.register(this.rodAimbot);
      EVENTS.register(this.anticheat);
      EVENTS.register(this.antiInvis);
      EVENTS.register(this.lunarSpoofer);
      EVENTS.register(this.resourceTracker);
      EVENTS.register(this.teamUpgrades);
      EVENTS.register(this.aboveNametag);
      EVENTS.register(this.genTimers);
      EVENTS.register(this.moduleHud);
      EVENTS.register(this.cosmetics);
      EVENTS.register(this.bedPlates);
      EVENTS.register(this.potionHud);
      EVENTS.register(Mods.WATCHER);

      for (Mod var7 : Mods.all()) {
         EVENTS.register(var7);
      }

      EVENTS.register(new InboundPackets.Lifecycle());
      EVENTS.register(this.binds);
      EVENTS.register(GuiOpener.INSTANCE);
      ChatClient.get().start();
      Presence.start();
      EVENTS.register(new FriendClick());
      EVENTS.register(new WorldOverlay());
      StartProgress.step(94, S.d("D8dGkOa8l/mnkTSzKzD40BkTD7OlzBOzJrGxerhxRTi9xsnJpiY=", -125517290));
      this.profiles.loadDefault();
   }

   public List<C_53421322> commands() {
      ArrayList var1 = new ArrayList<>(
         Arrays.asList(
            new Recovered_2h(this.overlayManager),
            new CommandSnowy(),
            new Recovered_3t(this.overlayManager, true),
            new Recovered_3t(this.overlayManager, false),
            new Recovered_1z(),
            new Recovered_25(),
            new Recovered_1p(this.overlayManager)
         )
      );
      var1.addAll(Recovered_2q.commands());
      return var1;
   }

   public List<C_53421322> prefixCommands() {
      return new ArrayList<>(Arrays.asList(new CommandFriend()));
   }

   public Profiles getProfiles() {
      return this.profiles;
   }

   public Configuration getConfiguration() {
      return this.configuration;
   }

   public Binds getBinds() {
      return this.binds;
   }

   public GuiConfig getGuiConfig() {
      return this.guiConfig;
   }

   public l getEntityDistanceConfig() {
      return this.entityDistanceConfig;
   }

   public Recovered_2o getAntiPearlConfig() {
      return this.antiPearlConfig;
   }

   public Recovered_12 getAntiPearlHandler() {
      return this.antiPearlHandler;
   }

   public Recovered_1w getOverlayConfig() {
      return this.overlayConfig;
   }

   public Recovered_41 getOverlayManager() {
      return this.overlayManager;
   }

   public Recovered_9 getRejoin() {
      return this.rejoin;
   }

   public Recovered_15 getVoidResources() {
      return this.voidResources;
   }

   public Recovered_3j getTimerWaterBeacon() {
      return this.timerWaterBeacon;
   }

   public Recovered_2y getBlockCheck() {
      return this.blockCheck;
   }

   public q getPartyDodge() {
      return this.partyDodge;
   }

   public Recovered_7 getRankBegger() {
      return this.rankBegger;
   }

   public Recovered_14 getIgnoreFatigue() {
      return this.ignoreFatigue;
   }

   public Recovered_1c getVelocity() {
      return this.velocity;
   }

   public Recovered_35 getAutoBuffer() {
      return this.autoBuffer;
   }

   public e getDisplace() {
      return this.displace;
   }

   public Recovered_20 getFisherMan() {
      return this.fisherMan;
   }

   public Recovered_28 getAntiInvis() {
      return this.antiInvis;
   }

   public Recovered_1 getAnticheat() {
      return this.anticheat;
   }

   public Recovered_3 getAimbot() {
      return this.aimbot;
   }

   public Recovered_2r getRodAimbot() {
      return this.rodAimbot;
   }

   public Recovered_1q getPacketLossDetect() {
      return this.packetLossDetect;
   }

   public ServerRotationRender getServerRotation() {
      return this.serverRotation;
   }

   public PlaceWatch getPlaceWatch() {
      return this.placeWatch;
   }

   public Recovered_2u getBlockIn() {
      return this.blockIn;
   }

   public Recovered_1y getReplayRat() {
      return this.replayRat;
   }

   public Recovered_26 getBedDefender() {
      return this.bedDefender;
   }

   public Recovered_1h getNickHider() {
      return this.nickHider;
   }

   public StatusTracker getStatusTracker() {
      return this.statusTracker;
   }

   public Recovered_3v getAutoLeave() {
      return this.autoLeave;
   }

   public Recovered_34 getBuildLimit() {
      return this.buildLimit;
   }

   public o getTrajectories() {
      return this.trajectories;
   }

   public Recovered_3a getInvManager() {
      return this.invManager;
   }

   public n getOpsec() {
      return this.opsec;
   }

   public Recovered_2i getAutoChest() {
      return this.autoChest;
   }

   public Recovered_1r getVeloBuffer() {
      return this.veloBuffer;
   }

   public Recovered_2g getStasis() {
      return this.stasis;
   }

   public Recovered_2x getFly() {
      return this.fly;
   }

   public z getBedNuker() {
      return this.bedNuker;
   }

   public Recovered_22 getAimAssist() {
      return this.aimAssist;
   }

   public Recovered_40 getAutoClicker() {
      return this.autoClicker;
   }

   public Recovered_2t getAutoBlock() {
      return this.autoBlock;
   }

   public Recovered_37 getFastMine() {
      return this.fastMine;
   }

   public c getClutchAssist() {
      return this.clutchAssist;
   }

   public Recovered_2p getResourceTracker() {
      return this.resourceTracker;
   }

   public Recovered_1e getTeamUpgrades() {
      return this.teamUpgrades;
   }

   public Recovered_46 getGenTimers() {
      return this.genTimers;
   }

   public i getTabStats() {
      return this.tabStats;
   }

   public s getBedESP() {
      return this.bedPlates;
   }

   public Recovered_21 getPotionHud() {
      return this.potionHud;
   }

   public Recovered_3e getGhostHand() {
      return this.ghostHand;
   }

   public ModuleHud getModuleHud() {
      return this.moduleHud;
   }

   public Recovered_1b getCosmetics() {
      return this.cosmetics;
   }

   public v getLunarSpoofer() {
      return this.lunarSpoofer;
   }
}
