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
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1o;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2d;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2h;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2q;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2w;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_2z;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_38;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3h;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3l;
import com.snowy.z.Recovered_3t;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_6;
import com.snowy.z.Recovered_8;
import com.snowy.z.a;
import com.snowy.z.c;
import com.snowy.z.f;
import com.snowy.z.i;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.p;
import com.snowy.z.t;
import com.snowy.z.v;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;

public final class Snowy {
   public static final EventBus EVENTS = new EventBus();
   public static final String MOD_ID = S.d("ItIcH6dRs/lAl7LL", 1160153459);
   private static final String OLD_NAME = S.d("HCP6FWKXfLmWrvjn64g=", -1167284853);
   public static final String NAME = S.d("q0ifGK/Qn3rORIfv", -2123151684);
   public static final String VERSION = S.d("PkPgMdkztZV6y4mTyIY=", 1596320489);
   public static Snowy instance;
   private Configuration configuration;
   private Profiles profiles;
   private Binds binds;
   private GuiConfig guiConfig;
   private n entityDistanceConfig;
   private Recovered_2o antiPearlConfig;
   private Recovered_13 antiPearlHandler;
   private Recovered_1w overlayConfig;
   private Recovered_3y overlayManager;
   private a rejoin;
   private Recovered_15 voidResources;
   private ScriptManager scriptManager;
   private Recovered_3j timerWaterBeacon;
   private Recovered_2w blockCheck;
   private p partyDodge;
   private Recovered_6 rankBegger;
   private Recovered_14 ignoreFatigue;
   private Recovered_1c velocity;
   private Recovered_35 autoBuffer;
   private f displace;
   private Recovered_22 fisherMan;
   private c clutchAssist;
   private Recovered_37 fastMine;
   private Recovered_10 bedNuker;
   private Recovered_20 aimAssist;
   private Recovered_41 autoClicker;
   private Recovered_2t autoBlock;
   private Recovered_2g stasis;
   private Recovered_2z fly;
   private Recovered_1r veloBuffer;
   private Recovered_2k autoChest;
   private l opsec;
   private Recovered_38 invManager;
   private o trajectories;
   private Recovered_33 buildLimit;
   private Recovered_1p packetLossDetect;
   private Recovered_2x blockIn;
   private PlaceWatch placeWatch;
   private ServerRotationRender serverRotation;
   private Recovered_1y replayRat;
   private Recovered_26 bedDefender;
   private Recovered_1i nickHider;
   private StatusTracker statusTracker;
   private Recovered_3x autoLeave;
   private Recovered_3 aimbot;
   private Recovered_2r rodAimbot;
   private Recovered_0 anticheat;
   private Recovered_27 antiInvis;
   private v lunarSpoofer;
   private Recovered_2p resourceTracker;
   private Recovered_1d teamUpgrades;
   private AboveNametag aboveNametag;
   private Recovered_46 genTimers;
   private ModuleHud moduleHud;
   private Recovered_1b cosmetics;
   private Recovered_3e ghostHand;
   private i tabStats;
   private t bedPlates;
   private Recovered_21 potionHud;

   public Snowy() {
      instance = this;
   }

   private static void carryOver(File var0, File var1) {
      try {
         copyIfMissing(new File(var0, S.d("hvZbreQwZOqPYnlBdA4kqLNDh9hcAg==", 596464464)), new File(var0, S.d("BFepaEkAg7+WMhvnywLsEspc", -1507463031)));
         File var2 = new File(var1, S.d("nXt1wkVqBKkF/CAP", -284231903));
         copyIfMissing(
            new File(var2, S.d("q4wsJtb5v5rz3hEQqVwddV5DAAXqtD6aiJZAo2yFOzYOj9jzOjbwTWUoZwQ=", -977538739)),
            new File(var2, S.d("Pw+KgiZhmw/FWPo0UOfSjCuZOvuqp6VQiUYHbtFcimYIlTME5vxRlQ==", -1372796356))
         );
         copyIfMissing(
            new File(var2, S.d("fBSlK6yY5eoQL1aJ8HX2OoOMjIYp4JDAUjD+nz90ZOspHkuYtoHX+hEHUx+3AACKOl0gAYDqPchatVj5", 1960564329)),
            new File(var2, S.d("HsWNhDk7bYj45t+zIQ33PTTrVnV2BaNlW3HuiRrfCJxrUKmETuZ9LvDGjyB/FED7mtY8PZ4Ub7Y=", -1253403353))
         );
         Path var3 = new File(var1, S.d("doVzq6AXw/xshw3PX4k=", 219305466)).toPath();
         Path var4 = new File(var1, S.d("dVnQMWNODUhh1A==", -169294370)).toPath();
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
            } else if (var21.toString().endsWith(S.d("qDEe6SwP+vWeLg==", -726503170))) {
               String var9 = new String(Files.readAllBytes(var21), S.d("cvbOFy9b6GqSEw==", 1497878771));
               var9 = var9.replace(S.d("fytHXqw5a9X4ZXMqqfPXrAcyA9K0RDq0", -103014958), S.d("38PBh0MT6oQyxslhGLZ9Wl8VWKI=", 638720542));
               Files.write(var8, var9.getBytes(S.d("4yQjf1M8ysFlxw==", -292726972)));
            } else {
               Files.copy(var21, var8);
            }
         }

         System.out
            .println(
               S.d("TL8s0TEcv53XqCcE+radRfbRonSkfde6jdR6D7z+eFNCItHJisLWUwoiF08=", 241051507)
                  + var5.size()
                  + S.d("56KkpOT/uvCGAWfXzIggCVs6P1MqgqjZ", 801347613)
                  + var3
            );
      } catch (Exception var19) {
         System.out
            .println(
               S.d("MsbegUqoJgKkWN6secM6aul9c+4Nl+ShgqmTpyjF9W+zeK64QNv01bgdjzYNjew27DDvqSnMfsRCYEdIWQewFXMFvzPvPyeiiEuVflw/2LZ0RFAssodOCBeA", -315508060)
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
      StartProgress.step(24, S.d("ilRrSpyHv4G5woss9lepiXgrPSHXtlp3ConlPNzCpA6AYsJk1SLOxceM", 1937202835));
      Licensing.enforce(ave.A().v);
      LogManager.getLogger(S.d("w03chT1bFs7P/1Fa", 541040109)).info(S.d("q4SjFfcyFQr3c7APJGVpthZGUGsNZg==", 1043544079), new Object[]{Licensing.status()});
      File var2 = var1.getParentFile() != null ? var1.getParentFile() : ave.A().v;
      carryOver(var1, var2);
      StartProgress.step(27, S.d("WNZidK1/0qmmuT/axmE1upxEEirJzCk6Bhoxkguf9fNmkLgR8slTqKfR", 387845790));
      this.configuration = new Configuration(new File(var1, S.d("9nwdm7BXiRSRWlcvJFuGOz9W", -1851171564)));
      this.profiles = new Profiles(this.configuration, new File(new File(var2, S.d("vwnl8P+/e9n69Q==", 880657764)), S.d("8Ps8bX18qnu5Al/aA74=", -550248865)));
      StartProgress.step(32, S.d("NB9SBDg59p8aVpOpnel0ysPPN/JFetvqZM9QVVo3", 875248831));
      this.entityDistanceConfig = new n(this.configuration);
      Weapons.init(this.configuration);
      this.antiPearlConfig = new Recovered_2o(this.configuration);
      this.overlayConfig = new Recovered_1w(this.configuration);
      this.rejoin = new a(this.configuration);
      this.voidResources = new Recovered_15(this.configuration);
      this.scriptManager = new ScriptManager(this.configuration);
      if (this.configuration.hasCategory(S.d("9w6fYRMYrVeq9mXda01IFPK61cLXAw==", 336994161))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("d89jp0jy12ZsMgRtLrVm9N1EtZmh8Q==", 298913856)));
      }

      this.timerWaterBeacon = new Recovered_3j(this.configuration);
      this.blockCheck = new Recovered_2w(this.configuration);
      this.partyDodge = new p(this.configuration);
      this.rankBegger = new Recovered_6(this.configuration);
      this.ignoreFatigue = new Recovered_14(this.configuration);
      this.velocity = new Recovered_1c(this.configuration);
      this.autoBuffer = new Recovered_35(this.configuration);
      this.displace = new f(this.configuration);
      this.fisherMan = new Recovered_22(this.configuration);
      StartProgress.step(40, S.d("Sq1vF7wdRUY3iw2kB3AJWokHzDg7bUrP0S5EfX7o", 317564954));

      for (String var6 : new String[]{
         S.d("OG88EKEqqyfPGfMa/uUYG0t7", -1941589110), S.d("IfvvuoPPYS6MCTY8LGY=", 1372816843), S.d("kHL1H1UIurjdMBdjnF9FtSTz", 1221418541)
      }) {
         if (this.configuration.hasCategory(var6)) {
            this.configuration.removeCategory(this.configuration.getCategory(var6));
         }
      }

      this.clutchAssist = new c(this.configuration);
      this.fastMine = new Recovered_37(this.configuration);
      this.bedNuker = new Recovered_10(this.configuration);
      this.aimAssist = new Recovered_20(this.configuration);
      this.autoClicker = new Recovered_41(this.configuration);
      this.autoBlock = new Recovered_2t(this.configuration);
      this.stasis = new Recovered_2g(this.configuration);
      this.fly = new Recovered_2z(this.configuration);
      this.veloBuffer = new Recovered_1r(this.configuration);
      this.autoChest = new Recovered_2k(this.configuration);
      this.opsec = new l(this.configuration);
      this.invManager = new Recovered_38(this.configuration);
      this.trajectories = new o(this.configuration);
      this.buildLimit = new Recovered_33(this.configuration);
      this.packetLossDetect = new Recovered_1p(this.configuration);
      this.blockIn = new Recovered_2x(this.configuration);
      StartProgress.step(47, S.d("Jh6e271cYXXIwkDfXhEX+QSMsx+0GcT2OnlnK3Fk", -664381772));
      this.placeWatch = new PlaceWatch(this.configuration);
      this.serverRotation = new ServerRotationRender(this.configuration);
      this.replayRat = new Recovered_1y(this.configuration);
      this.bedDefender = new Recovered_26(this.configuration);
      this.nickHider = new Recovered_1i(this.configuration);
      this.statusTracker = new StatusTracker(this.configuration);
      this.autoLeave = new Recovered_3x(this.configuration);
      this.aimbot = new Recovered_3(this.configuration);
      this.rodAimbot = new Recovered_2r(this.configuration);
      if (this.configuration.hasCategory(S.d("sTQjqa2z2Ln3tAfgPDngcUXzIVV73EAX", 603353551))) {
         this.configuration.removeCategory(this.configuration.getCategory(S.d("/RAENrrqeQlLyHGoXilzAFygQkf+MYwG", 2076441585)));
      }

      this.anticheat = new Recovered_0(this.configuration);
      this.antiInvis = new Recovered_27(this.configuration);
      this.lunarSpoofer = new v(this.configuration);
      this.resourceTracker = new Recovered_2p(this.configuration);
      this.teamUpgrades = new Recovered_1d(this.configuration);
      this.aboveNametag = new AboveNametag(this.configuration);
      this.genTimers = new Recovered_46(this.configuration);
      this.moduleHud = new ModuleHud(this.configuration);
      this.cosmetics = new Recovered_1b(this.configuration);
      this.ghostHand = new Recovered_3e(this.configuration);
      this.tabStats = new i(this.configuration);
      this.bedPlates = new t(this.configuration);
      this.potionHud = new Recovered_21(this.configuration);
      new ChatSettings(this.configuration);
      StartProgress.step(55, S.d("R2ugutRAyJnYvNEwp4MO5v2J/YWUixUxrF6ALp10", 1861804610));
      this.configuration.removeCategory(this.configuration.getCategory(S.d("pgUuNwUf5+pRs0E3mbsj8M+150mCax2dBtvulI7t/5E=", 1245029727)));
      Mods.makeAll(this.configuration);
      StartProgress.step(76, S.d("D/nKJZGAGf0cYW+3KjuYTSO6ohL+O7mNc/0tKc5TV8LcEkLsz70U3vBYpPHDjMmGIqmsfg==", 2068108149));
      this.binds = new Binds(this.configuration);
      this.guiConfig = new GuiConfig(this.configuration);
      StartProgress.step(79, S.d("rx+gN9wW8oPo/KbMt6/8WdPafQf6dGURFlOAGfldk461Cm3bRagLRw==", 2103623885));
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
      }, S.d("8oC+LlpgKPIGN7zcdUAgOeCweRxU3/FSiwqe0Mmjm+HC0/9P", -722942106)));
      this.antiPearlHandler = new Recovered_13(this.antiPearlConfig);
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
      this.overlayManager = new Recovered_3y(this.overlayConfig);
   }

   public void init() {
      StartProgress.step(82, S.d("9FEb8JTfZkH5HZzgTgRxHMv7fNS4ubNXgC7h2lsIkd6qpjd6", 681123743));
      EVENTS.register(this.antiPearlHandler);
      EVENTS.register(new Recovered_3z(this.antiPearlConfig, this.antiPearlHandler));
      EVENTS.register(this.placeWatch);
      EVENTS.register(new Recovered_42());
      EVENTS.register(this.serverRotation);
      EVENTS.register(new Recovered_3l(this.overlayManager));
      EVENTS.register(new Recovered_2j(this.overlayManager));
      EVENTS.register(new Recovered_3h(this.overlayManager));
      EVENTS.register(new Recovered_2d(this.overlayManager));
      EVENTS.register(new Recovered_8());
      EVENTS.register(this.rejoin);
      EVENTS.register(this.voidResources);
      EVENTS.register(this.scriptManager);
      EVENTS.register(new GuiFrameInput());
      if (ShotTour.wanted()) {
         EVENTS.register(new ShotTour());
      }

      StartProgress.step(84, S.d("sj7O+h37FdU8o0uxTjTyBqMhU88Y7gzGIODpRora", 1398924922));
      int[] var1 = this.scriptManager.reload();
      StartProgress.step(88, S.d("VG7m/QN6nJ8KszHaSwUrXE55X+SN//HkGnaUi5ShBGKoeKFx", -322391775));
      LogManager.getLogger(S.d("pjeSm6vFP/XZj8LP", -61262097))
         .info(S.d("JBl3q/wiGW/Wew074OvbJVjQ8PHRIr4wPJWa118xz4WIUEXnyX7Bjl3DYmQW9BvhUlCmqUXO5OTqvA==", 248925470), new Object[]{var1[0], var1[1]});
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
      StartProgress.step(94, S.d("plDX+W1zXXz+rogBBrE0pjE1QfjSjU0tiD5lMqcCHSytp56daYs=", -599421896));
      this.profiles.loadDefault();
   }

   public List<k> commands() {
      ArrayList var1 = new ArrayList<>(
         Arrays.asList(
            new Recovered_2h(this.overlayManager),
            new CommandSnowy(),
            new Recovered_3t(this.overlayManager, true),
            new Recovered_3t(this.overlayManager, false),
            new Recovered_1z(),
            new Recovered_25(),
            new Recovered_1o(this.overlayManager)
         )
      );
      var1.addAll(Recovered_2q.commands());
      return var1;
   }

   public List<k> prefixCommands() {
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

   public Recovered_13 getAntiPearlHandler() {
      return this.antiPearlHandler;
   }

   public Recovered_1w getOverlayConfig() {
      return this.overlayConfig;
   }

   public Recovered_3y getOverlayManager() {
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

   public Recovered_2w getBlockCheck() {
      return this.blockCheck;
   }

   public p getPartyDodge() {
      return this.partyDodge;
   }

   public Recovered_6 getRankBegger() {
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

   public f getDisplace() {
      return this.displace;
   }

   public Recovered_22 getFisherMan() {
      return this.fisherMan;
   }

   public Recovered_27 getAntiInvis() {
      return this.antiInvis;
   }

   public Recovered_0 getAnticheat() {
      return this.anticheat;
   }

   public Recovered_3 getAimbot() {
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

   public Recovered_2x getBlockIn() {
      return this.blockIn;
   }

   public Recovered_1y getReplayRat() {
      return this.replayRat;
   }

   public Recovered_26 getBedDefender() {
      return this.bedDefender;
   }

   public Recovered_1i getNickHider() {
      return this.nickHider;
   }

   public StatusTracker getStatusTracker() {
      return this.statusTracker;
   }

   public Recovered_3x getAutoLeave() {
      return this.autoLeave;
   }

   public Recovered_33 getBuildLimit() {
      return this.buildLimit;
   }

   public o getTrajectories() {
      return this.trajectories;
   }

   public Recovered_38 getInvManager() {
      return this.invManager;
   }

   public l getOpsec() {
      return this.opsec;
   }

   public Recovered_2k getAutoChest() {
      return this.autoChest;
   }

   public Recovered_1r getVeloBuffer() {
      return this.veloBuffer;
   }

   public Recovered_2g getStasis() {
      return this.stasis;
   }

   public Recovered_2z getFly() {
      return this.fly;
   }

   public Recovered_10 getBedNuker() {
      return this.bedNuker;
   }

   public Recovered_20 getAimAssist() {
      return this.aimAssist;
   }

   public Recovered_41 getAutoClicker() {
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

   public Recovered_1d getTeamUpgrades() {
      return this.teamUpgrades;
   }

   public Recovered_46 getGenTimers() {
      return this.genTimers;
   }

   public i getTabStats() {
      return this.tabStats;
   }

   public t getBedESP() {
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
