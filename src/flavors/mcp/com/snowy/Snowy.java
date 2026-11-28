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
import com.snowy.z.Recovered_0;
import com.snowy.z.Recovered_1;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_17;
import com.snowy.z.Recovered_19;
import com.snowy.z.Recovered_1a;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1j;
import com.snowy.z.Recovered_1k;
import com.snowy.z.Recovered_1l;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1x;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_29;
import com.snowy.z.Recovered_2a;
import com.snowy.z.Recovered_2c;
import com.snowy.z.Recovered_2e;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_32;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_34;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3f;
import com.snowy.z.Recovered_3g;
import com.snowy.z.Recovered_3h;
import com.snowy.z.Recovered_3i;
import com.snowy.z.Recovered_3t;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_43;
import com.snowy.z.Recovered_44;
import com.snowy.z.Recovered_45;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_6;
import com.snowy.z.Recovered_7;
import com.snowy.z.c;
import com.snowy.z.d;
import com.snowy.z.f;
import com.snowy.z.g;
import com.snowy.z.h;
import com.snowy.z.i;
import com.snowy.z.n;
import com.snowy.z.p;
import com.snowy.z.s;
import com.snowy.z.v;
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
   public static final String MOD_ID = S.d("JKGexLiiHjtP7mpq", 1122157485);
   private static final String OLD_NAME = S.d("ILY37IQOx3mOcqAOS0U=", 1273762686);
   public static final String NAME = S.d("k4ssdrPAikyRmWEK", 1978502865);
   public static final String VERSION = S.d("+HYt6IGkscN7LtY/lbk=", -287521774);
   public static Snowy instance;
   private Configuration configuration;
   private Profiles profiles;
   private Binds binds;
   private GuiConfig guiConfig;
   private Recovered_1p entityDistanceConfig;
   private Recovered_4 antiPearlConfig;
   private Recovered_6 antiPearlHandler;
   private Recovered_35 overlayConfig;
   private Recovered_3b overlayManager;
   private Recovered_41 rejoin;
   private Recovered_46 voidResources;
   private ScriptManager scriptManager;
   private Recovered_1k timerWaterBeacon;
   private Recovered_2c blockCheck;
   private Recovered_3t partyDodge;
   private Recovered_3z rankBegger;
   private n ignoreFatigue;
   private v velocity;
   private f autoBuffer;
   private h displace;
   private i fisherMan;
   private g clutchAssist;
   private Recovered_17 fastMine;
   private Recovered_14 bedNuker;
   private Recovered_0 aimAssist;
   private d autoClicker;
   private c autoBlock;
   private Recovered_1h stasis;
   private Recovered_19 fly;
   private s veloBuffer;
   private Recovered_10 autoChest;
   private Recovered_2r opsec;
   private Recovered_1b invManager;
   private Recovered_24 trajectories;
   private Recovered_1m buildLimit;
   private Recovered_1x packetLossDetect;
   private Recovered_15 blockIn;
   private PlaceWatch placeWatch;
   private ServerRotationRender serverRotation;
   private Recovered_42 replayRat;
   private Recovered_13 bedDefender;
   private Recovered_1z nickHider;
   private StatusTracker statusTracker;
   private Recovered_2a autoLeave;
   private Recovered_1 aimbot;
   private p rodAimbot;
   private Recovered_27 anticheat;
   private Recovered_1j antiInvis;
   private Recovered_2p lunarSpoofer;
   private Recovered_43 resourceTracker;
   private Recovered_45 teamUpgrades;
   private AboveNametag aboveNametag;
   private Recovered_2j genTimers;
   private ModuleHud moduleHud;
   private Recovered_2e cosmetics;
   private Recovered_1a ghostHand;
   private Recovered_44 tabStats;
   private Recovered_1l bedPlates;
   private Recovered_21 potionHud;

   public Snowy() {
      instance = this;
   }

   private static void carryOver(File var0, File var1) {
      try {
         copyIfMissing(new File(var0, S.d("UIJMnQoPCox42vGPfHlbfolKcuxtQQ==", 450221777)), new File(var0, S.d("+3Lg2rOVR3eucrSA0T1+83Sw", 171784063)));
         File var2 = new File(var1, S.d("QIYvXlnPlMC65nqz", 1444741647));
         copyIfMissing(
            new File(var2, S.d("QQxNlIw+umZO7xbPzRjWTvJiAjpBEGLJ1SO5et1+QJjO+d11yqTS0W6f9dA=", 1445610873)),
            new File(var2, S.d("ZRi4V+bPCDxDk79fXFd2iLTUWrwBrRBcERmR59ekX0EjkiO8emMOBw==", 1366485274))
         );
         copyIfMissing(
            new File(var2, S.d("WwkCcJ9SqfPPiHCqAEr83daPBDR2LobSwrM/RLs389K8lRuwZKxfEn8jkXtM5CDTVa3+YsEbkp39UI76", -450885918)),
            new File(var2, S.d("mpv3hDSe3XOBEOUgrCce+oqa/ldI3UuDta4zGayGpBC9j7Z1ca/Q2wa1eLStgZmLovhyd7+v8i0=", -989827566))
         );
         Path var3 = new File(var1, S.d("DQn8wrS5AZ1B5rdHPvo=", 2110497283)).toPath();
         Path var4 = new File(var1, S.d("WWgpQrbEQV8NVA==", -77037353)).toPath();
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
            } else if (var21.toString().endsWith(S.d("1oDXKOxJJNc3bw==", 555663025))) {
               String var9 = new String(Files.readAllBytes(var21), S.d("pzSznyG+UCJ2IA==", 485014121));
               var9 = var9.replace(S.d("v9aEkCb691738idxB47/pZxsycIedThm", -573093133), S.d("0TNt7OrB+L0TihMLF5a9oEbSXos=", 1567014538));
               Files.write(var8, var9.getBytes(S.d("svK/wUw14FpUmg==", 373899947)));
            } else {
               Files.copy(var21, var8);
            }
         }

         System.out
            .println(
               S.d("A4JhHsBeMTALuf4/u6msI8NLIss8D2YWGCKiHED64aYBpLZoSXBEU/CsYh4=", 750373724)
                  + var5.size()
                  + S.d("kj0Lh6VPhh3nax6Xo0RToW33M2X2mH4S", 591039724)
                  + var3
            );
      } catch (Exception var19) {
         System.out
            .println(
               S.d("aE81Tt9O8zgGEtPHSzwTOQmlxAAxkTUnzovJb/DyabGrraN7ocDR/Up3Wfhpcaf84QEC2g7sptCK5cX4plgKp+e1DFi4Vc/Kdx89iSoY/bQsV0m8OafluylR", 1506708169)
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
      StartProgress.step(24, S.d("hUJsNmi9Oy/KSuZstElAs4LwHOYn5M+FFxTOHAZcNIALY/NSKwWgpZKm", 1457641642));
      Licensing.enforce(Minecraft.getMinecraft().mcDataDir);
      LogManager.getLogger(S.d("wrTw94rc7Kmk61xK", -1656594433)).info(S.d("EKh5hOnRzKrEHwGggCsUFd5U+MrNNw==", -1776669728), new Object[]{Licensing.status()});
      File var2 = var1.getParentFile() != null ? var1.getParentFile() : Minecraft.getMinecraft().mcDataDir;
      carryOver(var1, var2);
      StartProgress.step(27, S.d("ZNfPaF4HNHD7YXeUjwv1yXXYdZPxgs7dudB1tRUndwSJDhjCWzPaD29S", 1933089602));
      this.configuration = new Configuration(new File(var1, S.d("ayNoT91VurfARZdNrJjZf0JA", 688644960)));
      this.profiles = new Profiles(this.configuration, new File(new File(var2, S.d("nCZG/U28ugkQmA==", -229685029)), S.d("8YZ3Z8PRMXdD63AwrMA=", 1766325994)));
      StartProgress.step(32, S.d("RCymweMGerZBLvSpTS3XjCEEwznX5wcBFNp2pyC+", -889633793));
      this.entityDistanceConfig = new Recovered_1p(this.configuration);
      Weapons.init(this.configuration);
      this.antiPearlConfig = new Recovered_4(this.configuration);
      this.overlayConfig = new Recovered_35(this.configuration);
      this.rejoin = new Recovered_41(this.configuration);
      this.voidResources = new Recovered_46(this.configuration);
      this.scriptManager = new ScriptManager(this.configuration);
      if (this.configuration.hasCategory(S.d("s5AYnW6t7wdb8/LoLoXpxQWUCyL2Eg==", 899617859))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("+5jC45lVxOLpnK8KnwbAJGb7eXmCig==", 1583932622)));
      }

      this.timerWaterBeacon = new Recovered_1k(this.configuration);
      this.blockCheck = new Recovered_2c(this.configuration);
      this.partyDodge = new Recovered_3t(this.configuration);
      this.rankBegger = new Recovered_3z(this.configuration);
      this.ignoreFatigue = new n(this.configuration);
      this.velocity = new v(this.configuration);
      this.autoBuffer = new f(this.configuration);
      this.displace = new h(this.configuration);
      this.fisherMan = new i(this.configuration);
      StartProgress.step(40, S.d("xzQ501UwfJvZMiKsJUx4qG4W4nLESgzDynVWgYmG", -95029925));

      for (String var6 : new String[]{
         S.d("NLq8f1AEShFOcEJCDr3N7M11", -2043045655), S.d("Vz9vhXo7wy+YEtqo5Ls=", -2052634426), S.d("CeOoxBT6p1anoLjEGBDidxUG", -1762588625)
      }) {
         if (this.configuration.hasCategory(var6)) {
            this.configuration.removeCategory(this.configuration.getCategory(var6));
         }
      }

      this.clutchAssist = new g(this.configuration);
      this.fastMine = new Recovered_17(this.configuration);
      this.bedNuker = new Recovered_14(this.configuration);
      this.aimAssist = new Recovered_0(this.configuration);
      this.autoClicker = new d(this.configuration);
      this.autoBlock = new c(this.configuration);
      this.stasis = new Recovered_1h(this.configuration);
      this.fly = new Recovered_19(this.configuration);
      this.veloBuffer = new s(this.configuration);
      this.autoChest = new Recovered_10(this.configuration);
      this.opsec = new Recovered_2r(this.configuration);
      this.invManager = new Recovered_1b(this.configuration);
      this.trajectories = new Recovered_24(this.configuration);
      this.buildLimit = new Recovered_1m(this.configuration);
      this.packetLossDetect = new Recovered_1x(this.configuration);
      this.blockIn = new Recovered_15(this.configuration);
      StartProgress.step(47, S.d("S5uPxKGJHMZSnr6OBMrtp4ndk/1/yXNMZ4CG+Igb", 1294719250));
      this.placeWatch = new PlaceWatch(this.configuration);
      this.serverRotation = new ServerRotationRender(this.configuration);
      this.replayRat = new Recovered_42(this.configuration);
      this.bedDefender = new Recovered_13(this.configuration);
      this.nickHider = new Recovered_1z(this.configuration);
      this.statusTracker = new StatusTracker(this.configuration);
      this.autoLeave = new Recovered_2a(this.configuration);
      this.aimbot = new Recovered_1(this.configuration);
      this.rodAimbot = new p(this.configuration);
      if (this.configuration.hasCategory(S.d("nL+ihLkINf1MXAtHDyKvDV4pPOucyLdk", -155016302))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("9C9pQ4cOG7QprDkNDvx5KbPHm3BiuHlI", -68647223)));
      }

      this.anticheat = new Recovered_27(this.configuration);
      this.antiInvis = new Recovered_1j(this.configuration);
      this.lunarSpoofer = new Recovered_2p(this.configuration);
      this.resourceTracker = new Recovered_43(this.configuration);
      this.teamUpgrades = new Recovered_45(this.configuration);
      this.aboveNametag = new AboveNametag(this.configuration);
      this.genTimers = new Recovered_2j(this.configuration);
      this.moduleHud = new ModuleHud(this.configuration);
      this.cosmetics = new Recovered_2e(this.configuration);
      this.ghostHand = new Recovered_1a(this.configuration);
      this.tabStats = new Recovered_44(this.configuration);
      this.bedPlates = new Recovered_1l(this.configuration);
      this.potionHud = new Recovered_21(this.configuration);
      new ChatSettings(this.configuration);
      StartProgress.step(55, S.d("9WBgfx5pahwokD+JsaZhGZfYj1eOpGL4sXqJ54Dy", 2031465013));
      this.configuration.removeCategory(this.configuration.getCategory(S.d("R0WYLIdeVnI6e/Trs77U9Q23euBkOAg/sRRNb1W0sDM=", 1183212049)));
      Mods.makeAll(this.configuration);
      StartProgress.step(76, S.d("e0PQfUjtaPTM66Y4T5VeL28EfFgUn5C0yoRwNyT7yoQ7sA0NQLqe3RyaTcXvBcTmkDIItw==", 320844078));
      this.binds = new Binds(this.configuration);
      this.guiConfig = new GuiConfig(this.configuration);
      StartProgress.step(79, S.d("6nS+5TkShbxJYflOchmZvLyHqdzI+F2NIHLBC/FmG3h72V9A3kV/8w==", -1321087919));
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
      }, S.d("qy5oanTiFSqAABkeSrMQTaP7YfrNVKMc/Vr309mzGK0BBJ4F", -1200671592)));
      this.antiPearlHandler = new Recovered_6(this.antiPearlConfig);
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
      this.overlayManager = new Recovered_3b(this.overlayConfig);
   }

   public void init() {
      StartProgress.step(82, S.d("URk+HfsnbJytBKroA7xqHB4rwXpi2w6IqWIU+BYryE5iOtHl", -535072949));
      EVENTS.register(this.antiPearlHandler);
      EVENTS.register(new Recovered_7(this.antiPearlConfig, this.antiPearlHandler));
      EVENTS.register(this.placeWatch);
      EVENTS.register(new Recovered_1c());
      EVENTS.register(this.serverRotation);
      EVENTS.register(new Recovered_3f(this.overlayManager));
      EVENTS.register(new Recovered_3e(this.overlayManager));
      EVENTS.register(new Recovered_3g(this.overlayManager));
      EVENTS.register(new Recovered_3i(this.overlayManager));
      EVENTS.register(new Recovered_3h());
      EVENTS.register(this.rejoin);
      EVENTS.register(this.voidResources);
      EVENTS.register(this.scriptManager);
      EVENTS.register(new GuiFrameInput());
      if (ShotTour.wanted()) {
         EVENTS.register(new ShotTour());
      }

      StartProgress.step(84, S.d("WO5pF+TG+aRxfYOcv8h47GdNIyiZc01hNCh7Jdzc", 1888025826));
      int[] var1 = this.scriptManager.reload();
      StartProgress.step(88, S.d("82p1Yf5uDl5EhKET0qNGaXqX1Mzl7G10QGBm908KdC6GNSRA", 557885051));
      LogManager.getLogger(S.d("+RrTLL/lCxumfoXZ", 879145336))
         .info(S.d("4WtqPRJdqYiWxQE8LBnlImbvKe8YsnJiFJqKZcY9nhOq0YQ4nDaxG2ivXBSQJqevc2v3uHlGYL3BsQ==", 1619556546), new Object[]{var1[0], var1[1]});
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
      StartProgress.step(94, S.d("u8IaWXJsKyPqb9jw6DxLKX2Pp9MfGRXBkVTiFPsK5OaLYUysx8k=", -799524287));
      this.profiles.loadDefault();
   }

   public List<ICommand> commands() {
      ArrayList var1 = new ArrayList<>(
         Arrays.asList(
            new Recovered_33(this.overlayManager),
            new CommandSnowy(),
            new Recovered_32(this.overlayManager, true),
            new Recovered_32(this.overlayManager, false),
            new Recovered_1n(),
            new Recovered_29(),
            new Recovered_34(this.overlayManager)
         )
      );
      var1.addAll(Recovered_3x.commands());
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

   public Recovered_1p getEntityDistanceConfig() {
      return this.entityDistanceConfig;
   }

   public Recovered_4 getAntiPearlConfig() {
      return this.antiPearlConfig;
   }

   public Recovered_6 getAntiPearlHandler() {
      return this.antiPearlHandler;
   }

   public Recovered_35 getOverlayConfig() {
      return this.overlayConfig;
   }

   public Recovered_3b getOverlayManager() {
      return this.overlayManager;
   }

   public Recovered_41 getRejoin() {
      return this.rejoin;
   }

   public Recovered_46 getVoidResources() {
      return this.voidResources;
   }

   public Recovered_1k getTimerWaterBeacon() {
      return this.timerWaterBeacon;
   }

   public Recovered_2c getBlockCheck() {
      return this.blockCheck;
   }

   public Recovered_3t getPartyDodge() {
      return this.partyDodge;
   }

   public Recovered_3z getRankBegger() {
      return this.rankBegger;
   }

   public n getIgnoreFatigue() {
      return this.ignoreFatigue;
   }

   public v getVelocity() {
      return this.velocity;
   }

   public f getAutoBuffer() {
      return this.autoBuffer;
   }

   public h getDisplace() {
      return this.displace;
   }

   public i getFisherMan() {
      return this.fisherMan;
   }

   public Recovered_1j getAntiInvis() {
      return this.antiInvis;
   }

   public Recovered_27 getAnticheat() {
      return this.anticheat;
   }

   public Recovered_1 getAimbot() {
      return this.aimbot;
   }

   public p getRodAimbot() {
      return this.rodAimbot;
   }

   public Recovered_1x getPacketLossDetect() {
      return this.packetLossDetect;
   }

   public ServerRotationRender getServerRotation() {
      return this.serverRotation;
   }

   public PlaceWatch getPlaceWatch() {
      return this.placeWatch;
   }

   public Recovered_15 getBlockIn() {
      return this.blockIn;
   }

   public Recovered_42 getReplayRat() {
      return this.replayRat;
   }

   public Recovered_13 getBedDefender() {
      return this.bedDefender;
   }

   public Recovered_1z getNickHider() {
      return this.nickHider;
   }

   public StatusTracker getStatusTracker() {
      return this.statusTracker;
   }

   public Recovered_2a getAutoLeave() {
      return this.autoLeave;
   }

   public Recovered_1m getBuildLimit() {
      return this.buildLimit;
   }

   public Recovered_24 getTrajectories() {
      return this.trajectories;
   }

   public Recovered_1b getInvManager() {
      return this.invManager;
   }

   public Recovered_2r getOpsec() {
      return this.opsec;
   }

   public Recovered_10 getAutoChest() {
      return this.autoChest;
   }

   public s getVeloBuffer() {
      return this.veloBuffer;
   }

   public Recovered_1h getStasis() {
      return this.stasis;
   }

   public Recovered_19 getFly() {
      return this.fly;
   }

   public Recovered_14 getBedNuker() {
      return this.bedNuker;
   }

   public Recovered_0 getAimAssist() {
      return this.aimAssist;
   }

   public d getAutoClicker() {
      return this.autoClicker;
   }

   public c getAutoBlock() {
      return this.autoBlock;
   }

   public Recovered_17 getFastMine() {
      return this.fastMine;
   }

   public g getClutchAssist() {
      return this.clutchAssist;
   }

   public Recovered_43 getResourceTracker() {
      return this.resourceTracker;
   }

   public Recovered_45 getTeamUpgrades() {
      return this.teamUpgrades;
   }

   public Recovered_2j getGenTimers() {
      return this.genTimers;
   }

   public Recovered_44 getTabStats() {
      return this.tabStats;
   }

   public Recovered_1l getBedESP() {
      return this.bedPlates;
   }

   public Recovered_21 getPotionHud() {
      return this.potionHud;
   }

   public Recovered_1a getGhostHand() {
      return this.ghostHand;
   }

   public ModuleHud getModuleHud() {
      return this.moduleHud;
   }

   public Recovered_2e getCosmetics() {
      return this.cosmetics;
   }

   public Recovered_2p getLunarSpoofer() {
      return this.lunarSpoofer;
   }
}
