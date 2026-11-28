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
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_23;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2c;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2h;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2q;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2s;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_2w;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3f;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3k;
import com.snowy.z.Recovered_3t;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_45;
import com.snowy.z.Recovered_6;
import com.snowy.z.a;
import com.snowy.z.b;
import com.snowy.z.c;
import com.snowy.z.f;
import com.snowy.z.j;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.q;
import com.snowy.z.s;
import com.snowy.z.u;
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
import net.minecraft.command.ICommand;
import org.apache.logging.log4j.LogManager;

public final class Snowy {
   public static final EventBus EVENTS = new EventBus();
   public static final String MOD_ID = S.d("e9BIcQnCxmYY01Z2", -712848907);
   private static final String OLD_NAME = S.d("QhZhqmsRyoEkEGG10Zw=", -1241585882);
   public static final String NAME = S.d("EEwjmq2zw5lpaNMB", 568252358);
   public static final String VERSION = S.d("kVo5xUStqN8LQ1g21I0=", -218736033);
   public static Snowy instance;
   private Configuration configuration;
   private Profiles profiles;
   private Binds binds;
   private GuiConfig guiConfig;
   private n entityDistanceConfig;
   private Recovered_2o antiPearlConfig;
   private z antiPearlHandler;
   private Recovered_1w overlayConfig;
   private Recovered_3x overlayManager;
   private a rejoin;
   private Recovered_15 voidResources;
   private ScriptManager scriptManager;
   private Recovered_3j timerWaterBeacon;
   private Recovered_2x blockCheck;
   private q partyDodge;
   private Recovered_6 rankBegger;
   private Recovered_14 ignoreFatigue;
   private Recovered_1b velocity;
   private Recovered_35 autoBuffer;
   private f displace;
   private Recovered_21 fisherMan;
   private b clutchAssist;
   private Recovered_37 fastMine;
   private Recovered_10 bedNuker;
   private Recovered_25 aimAssist;
   private Recovered_41 autoClicker;
   private Recovered_2s autoBlock;
   private Recovered_2g stasis;
   private Recovered_2w fly;
   private Recovered_1r veloBuffer;
   private Recovered_2j autoChest;
   private l opsec;
   private Recovered_3a invManager;
   private o trajectories;
   private Recovered_33 buildLimit;
   private Recovered_1p packetLossDetect;
   private Recovered_2u blockIn;
   private PlaceWatch placeWatch;
   private ServerRotationRender serverRotation;
   private Recovered_1y replayRat;
   private Recovered_26 bedDefender;
   private Recovered_1n nickHider;
   private StatusTracker statusTracker;
   private Recovered_3v autoLeave;
   private Recovered_4 aimbot;
   private Recovered_2r rodAimbot;
   private Recovered_1 anticheat;
   private Recovered_27 antiInvis;
   private u lunarSpoofer;
   private Recovered_2p resourceTracker;
   private Recovered_1d teamUpgrades;
   private AboveNametag aboveNametag;
   private Recovered_45 genTimers;
   private ModuleHud moduleHud;
   private Recovered_1c cosmetics;
   private Recovered_3e ghostHand;
   private j tabStats;
   private s bedPlates;
   private Recovered_20 potionHud;

   public Snowy() {
      instance = this;
   }

   private static void carryOver(File var0, File var1) {
      try {
         copyIfMissing(new File(var0, S.d("8JkvoNby07jnE0jTQ6PBDdCEqRBcxg==", -956675287)), new File(var0, S.d("XoZkWlsnkYKzsFuz6/xjAhCy", -1432433899)));
         File var2 = new File(var1, S.d("JelP4eJU1B77R2pp", 1625566788));
         copyIfMissing(
            new File(var2, S.d("2o5Zn2Co7J4BegDZy7QiDXljpVlbSxcTB66IbLksJ37UNyxWMrfdzYRuhYw=", 1021860818)),
            new File(var2, S.d("rDCb9aE26EwqPhvWGqgoSC1DbgVNfLwDdgZb+NHNVYYasSbRd20nRQ==", -1924733301))
         );
         copyIfMissing(
            new File(var2, S.d("uTfmw/Wa2wWcMospCG2T0hLk6aI80HyoMbL+e5bwUntBpZgDkuvJVCC0tcPR+MaLgd7P0u3f2o2eU5xU", 1200657014)),
            new File(var2, S.d("4IFcBXBle/tocrwsW9AKlUVWuGrOBgIvnVK/AyxEE+XO8aUebxIFVNZFYHm+uF4dQiKcsYQM3to=", 25468720))
         );
         Path var3 = new File(var1, S.d("prqkopNNWknM/m3f2j8=", 508555137)).toPath();
         Path var4 = new File(var1, S.d("KrKMNqsZ5f0xUA==", 1134290634)).toPath();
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
            } else if (var21.toString().endsWith(S.d("+9ROKrRjXXA4Cg==", 1411410520))) {
               String var9 = new String(Files.readAllBytes(var21), S.d("i4Tkdu77Kozasw==", 1868800452));
               var9 = var9.replace(S.d("OT/4hsqMUHDw1FJG9UmUNcMPpLQnwCUZ", -1012003335), S.d("BQQWWBE8ka30Rw1ruUnolnnsRW8=", -1615489043));
               Files.write(var8, var9.getBytes(S.d("AC62A9/doPDOog==", 1536326698)));
            } else {
               Files.copy(var21, var8);
            }
         }

         System.out
            .println(
               S.d("hJHNxa8atWD4RqbGSmRi9cBYIfEZ9LkPAUNVAJfS8ofHsMHLD9P6e5easZk=", -370786340)
                  + var5.size()
                  + S.d("yk1CRFKi3mLR7eoe1Q5UYVhFPf+kvWVF", -710309719)
                  + var3
            );
      } catch (Exception var19) {
         System.out
            .println(
               S.d("NawT4918M1/80ENytMdOQpSQrj2fT3/4PTzYmYdV6xcFXOrZUwEQh/VSR4MVRo2nRC1GfxAI0LNsbJJLO7BK+OQNxxMvCMQmoS8f7Vd/OIoMkwXe5eM4OJDo", -2118840564)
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
      StartProgress.step(24, S.d("27KUhtxhjdC997oZhU25GBxrF0mRsmUaU4Ddw7u6WdK60rPVcTc6dvOp", -1182757613));
      Licensing.enforce(Minecraft.func_71410_x().field_71412_D);
      LogManager.getLogger(S.d("p6h75/G/ehbVVupX", 87716825)).info(S.d("c2snQYd4maezeMlSNJAw156k1fmAJg==", 97728426), new Object[]{Licensing.status()});
      File var2 = var1.getParentFile() != null ? var1.getParentFile() : Minecraft.func_71410_x().field_71412_D;
      carryOver(var1, var2);
      StartProgress.step(27, S.d("jc6Fm7lQzwXa2mqK0uAEhe3svg+GzyUd7MwKYfkFYHPrBROVBOblcdf0", 14894794));
      this.configuration = new Configuration(new File(var1, S.d("ws3IhtAt25fSbrUHfmalzPAu", 373013026)));
      this.profiles = new Profiles(this.configuration, new File(new File(var2, S.d("4ybfu5FJ2mPVQw==", 117113542)), S.d("l2she5XDr1cGRQ+Yoz0=", 127283987)));
      StartProgress.step(32, S.d("u/okX25ePZUjxLL0dWP/5hYJG4EMty+H8H+fKzkq", -286588893));
      this.entityDistanceConfig = new n(this.configuration);
      Weapons.init(this.configuration);
      this.antiPearlConfig = new Recovered_2o(this.configuration);
      this.overlayConfig = new Recovered_1w(this.configuration);
      this.rejoin = new a(this.configuration);
      this.voidResources = new Recovered_15(this.configuration);
      this.scriptManager = new ScriptManager(this.configuration);
      if (this.configuration.hasCategory(S.d("BV3yHZcjG32/EL1kIEOmT0P8XXeQ3Q==", 1930511306))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("uRGIF2LxzGc/e+/x7R3GjnfGLfxTnw==", 355751099)));
      }

      this.timerWaterBeacon = new Recovered_3j(this.configuration);
      this.blockCheck = new Recovered_2x(this.configuration);
      this.partyDodge = new q(this.configuration);
      this.rankBegger = new Recovered_6(this.configuration);
      this.ignoreFatigue = new Recovered_14(this.configuration);
      this.velocity = new Recovered_1b(this.configuration);
      this.autoBuffer = new Recovered_35(this.configuration);
      this.displace = new f(this.configuration);
      this.fisherMan = new Recovered_21(this.configuration);
      StartProgress.step(40, S.d("CdQChG1JVu5FPgFYDGSgduq3yvORa6YG+FY3Tj9l", 602000780));

      for (String var6 : new String[]{
         S.d("TiVJt5dY7a91WHBxEe/x+Cq2", -959878297), S.d("aRfjCQHcrWiSc6NoCuk=", 1716264077), S.d("94/iiIpfS86FRhFT1HebEZK3", -818679930)
      }) {
         if (this.configuration.hasCategory(var6)) {
            this.configuration.removeCategory(this.configuration.getCategory(var6));
         }
      }

      this.clutchAssist = new b(this.configuration);
      this.fastMine = new Recovered_37(this.configuration);
      this.bedNuker = new Recovered_10(this.configuration);
      this.aimAssist = new Recovered_25(this.configuration);
      this.autoClicker = new Recovered_41(this.configuration);
      this.autoBlock = new Recovered_2s(this.configuration);
      this.stasis = new Recovered_2g(this.configuration);
      this.fly = new Recovered_2w(this.configuration);
      this.veloBuffer = new Recovered_1r(this.configuration);
      this.autoChest = new Recovered_2j(this.configuration);
      this.opsec = new l(this.configuration);
      this.invManager = new Recovered_3a(this.configuration);
      this.trajectories = new o(this.configuration);
      this.buildLimit = new Recovered_33(this.configuration);
      this.packetLossDetect = new Recovered_1p(this.configuration);
      this.blockIn = new Recovered_2u(this.configuration);
      StartProgress.step(47, S.d("xJ/mRk7aZOu7rsDPJ6fHF8eWxsz/C/7Y2Zmbm8sw", -119528415));
      this.placeWatch = new PlaceWatch(this.configuration);
      this.serverRotation = new ServerRotationRender(this.configuration);
      this.replayRat = new Recovered_1y(this.configuration);
      this.bedDefender = new Recovered_26(this.configuration);
      this.nickHider = new Recovered_1n(this.configuration);
      this.statusTracker = new StatusTracker(this.configuration);
      this.autoLeave = new Recovered_3v(this.configuration);
      this.aimbot = new Recovered_4(this.configuration);
      this.rodAimbot = new Recovered_2r(this.configuration);
      if (this.configuration.hasCategory(S.d("Gd7stUJC8ybL/aRkuMqz4f9+Z3OPMpJs", -1036919419))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("O5SK3fMvJxsF3HKR6nsld3QfQHo+LcDd", -567005450)));
      }

      this.anticheat = new Recovered_1(this.configuration);
      this.antiInvis = new Recovered_27(this.configuration);
      this.lunarSpoofer = new u(this.configuration);
      this.resourceTracker = new Recovered_2p(this.configuration);
      this.teamUpgrades = new Recovered_1d(this.configuration);
      this.aboveNametag = new AboveNametag(this.configuration);
      this.genTimers = new Recovered_45(this.configuration);
      this.moduleHud = new ModuleHud(this.configuration);
      this.cosmetics = new Recovered_1c(this.configuration);
      this.ghostHand = new Recovered_3e(this.configuration);
      this.tabStats = new j(this.configuration);
      this.bedPlates = new s(this.configuration);
      this.potionHud = new Recovered_20(this.configuration);
      new ChatSettings(this.configuration);
      StartProgress.step(55, S.d("vhhEz7Kn1+5+G660TSkuiB3uwFScN26wWGj2Qymo", -1040025721));
      this.configuration.removeCategory(this.configuration.getCategory(S.d("ZFfQ3iZ18nRC5z97tloGu6qB8Nqro2SpMaNGrjI0D1Y=", 954554200)));
      Mods.makeAll(this.configuration);
      StartProgress.step(76, S.d("Rg6/zUM2nNiVfk+txtrocgqBtjdByAUiNahTp4oagbW0muqCPrDPs5TyToL1FsA9Gr4XeA==", 153163148));
      this.binds = new Binds(this.configuration);
      this.guiConfig = new GuiConfig(this.configuration);
      StartProgress.step(79, S.d("LnXheN8+T7YX3f95CfsyYL/69+st9ctqVPs1J2ZgIrrIZhgHKBQmnQ==", 1088917195));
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
      }, S.d("35QSIglE8lTcDp762glhzqv2lqPoRwCKtp4myKlOgArtdvkc", -1912448294)));
      this.antiPearlHandler = new z(this.antiPearlConfig);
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
      this.overlayManager = new Recovered_3x(this.overlayConfig);
   }

   public void init() {
      StartProgress.step(82, S.d("rtxf4WSfaN1BgCs3ZlksyucbQHabHz45BSm0j+R20n7lgURU", 972079492));
      EVENTS.register(this.antiPearlHandler);
      EVENTS.register(new Recovered_3y(this.antiPearlConfig, this.antiPearlHandler));
      EVENTS.register(this.placeWatch);
      EVENTS.register(new Recovered_42());
      EVENTS.register(this.serverRotation);
      EVENTS.register(new Recovered_3k(this.overlayManager));
      EVENTS.register(new Recovered_2k(this.overlayManager));
      EVENTS.register(new Recovered_3f(this.overlayManager));
      EVENTS.register(new Recovered_2c(this.overlayManager));
      EVENTS.register(new c());
      EVENTS.register(this.rejoin);
      EVENTS.register(this.voidResources);
      EVENTS.register(this.scriptManager);
      EVENTS.register(new GuiFrameInput());
      if (ShotTour.wanted()) {
         EVENTS.register(new ShotTour());
      }

      StartProgress.step(84, S.d("v7r5rIxLK+DmIV6z5gOTGbxNgdND9RmIina3X0Pf", -803154321));
      int[] var1 = this.scriptManager.reload();
      StartProgress.step(88, S.d("A0Q+TxDSNmR8++h0Z2EYHCJ3XHmnJtdiXVVvOlhHWbHkzll9", -1007089277));
      LogManager.getLogger(S.d("D40SNPu5ZD9AjVv0", 1848347323))
         .info(S.d("c4C/wsBp54tIy78jBjsZ9iFltY2kqEAW2SbsT2cWsdacz8dGE9ajaG3gng1XZg6q6U7DqcMD0JmMhw==", -757416357), new Object[]{var1[0], var1[1]});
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
      StartProgress.step(94, S.d("cNY1hKLkuc+a2PrBQqeyJURCJr8zNo4FYamAWQiJggfN2MmvPLs=", -91956984));
      this.profiles.loadDefault();
   }

   public List<ICommand> commands() {
      ArrayList var1 = new ArrayList<>(
         Arrays.asList(
            new Recovered_2h(this.overlayManager),
            new CommandSnowy(),
            new Recovered_3t(this.overlayManager, true),
            new Recovered_3t(this.overlayManager, false),
            new Recovered_1z(),
            new Recovered_23(),
            new Recovered_1q(this.overlayManager)
         )
      );
      var1.addAll(Recovered_2q.commands());
      return var1;
   }

   public List<ICommand> prefixCommands() {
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

   public n getEntityDistanceConfig() {
      return this.entityDistanceConfig;
   }

   public Recovered_2o getAntiPearlConfig() {
      return this.antiPearlConfig;
   }

   public z getAntiPearlHandler() {
      return this.antiPearlHandler;
   }

   public Recovered_1w getOverlayConfig() {
      return this.overlayConfig;
   }

   public Recovered_3x getOverlayManager() {
      return this.overlayManager;
   }

   public a getRejoin() {
      return this.rejoin;
   }

   public Recovered_15 getVoidResources() {
      return this.voidResources;
   }

   public Recovered_3j getTimerWaterBeacon() {
      return this.timerWaterBeacon;
   }

   public Recovered_2x getBlockCheck() {
      return this.blockCheck;
   }

   public q getPartyDodge() {
      return this.partyDodge;
   }

   public Recovered_6 getRankBegger() {
      return this.rankBegger;
   }

   public Recovered_14 getIgnoreFatigue() {
      return this.ignoreFatigue;
   }

   public Recovered_1b getVelocity() {
      return this.velocity;
   }

   public Recovered_35 getAutoBuffer() {
      return this.autoBuffer;
   }

   public f getDisplace() {
      return this.displace;
   }

   public Recovered_21 getFisherMan() {
      return this.fisherMan;
   }

   public Recovered_27 getAntiInvis() {
      return this.antiInvis;
   }

   public Recovered_1 getAnticheat() {
      return this.anticheat;
   }

   public Recovered_4 getAimbot() {
      return this.aimbot;
   }

   public Recovered_2r getRodAimbot() {
      return this.rodAimbot;
   }

   public Recovered_1p getPacketLossDetect() {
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

   public Recovered_1n getNickHider() {
      return this.nickHider;
   }

   public StatusTracker getStatusTracker() {
      return this.statusTracker;
   }

   public Recovered_3v getAutoLeave() {
      return this.autoLeave;
   }

   public Recovered_33 getBuildLimit() {
      return this.buildLimit;
   }

   public o getTrajectories() {
      return this.trajectories;
   }

   public Recovered_3a getInvManager() {
      return this.invManager;
   }

   public l getOpsec() {
      return this.opsec;
   }

   public Recovered_2j getAutoChest() {
      return this.autoChest;
   }

   public Recovered_1r getVeloBuffer() {
      return this.veloBuffer;
   }

   public Recovered_2g getStasis() {
      return this.stasis;
   }

   public Recovered_2w getFly() {
      return this.fly;
   }

   public Recovered_10 getBedNuker() {
      return this.bedNuker;
   }

   public Recovered_25 getAimAssist() {
      return this.aimAssist;
   }

   public Recovered_41 getAutoClicker() {
      return this.autoClicker;
   }

   public Recovered_2s getAutoBlock() {
      return this.autoBlock;
   }

   public Recovered_37 getFastMine() {
      return this.fastMine;
   }

   public b getClutchAssist() {
      return this.clutchAssist;
   }

   public Recovered_2p getResourceTracker() {
      return this.resourceTracker;
   }

   public Recovered_1d getTeamUpgrades() {
      return this.teamUpgrades;
   }

   public Recovered_45 getGenTimers() {
      return this.genTimers;
   }

   public j getTabStats() {
      return this.tabStats;
   }

   public s getBedESP() {
      return this.bedPlates;
   }

   public Recovered_20 getPotionHud() {
      return this.potionHud;
   }

   public Recovered_3e getGhostHand() {
      return this.ghostHand;
   }

   public ModuleHud getModuleHud() {
      return this.moduleHud;
   }

   public Recovered_1c getCosmetics() {
      return this.cosmetics;
   }

   public u getLunarSpoofer() {
      return this.lunarSpoofer;
   }
}
