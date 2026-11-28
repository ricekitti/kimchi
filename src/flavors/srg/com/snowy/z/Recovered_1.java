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
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.DataWatcher.WatchableObject;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public final class Recovered_1 implements HudMovable {
   public static final String CAT = S.d("Cdwj7YlfBsMv1IW3/AsMmIVG", 2140387905);
   private static final String NAME = S.d("KKXTEPs4DRUxqRScAar/XHJh", 279857326);
   private static final String AUTOBLOCK = S.d("2DXdk91Nnlqro401/h/qiuVS", 1632321138);
   private static final String SCAFFOLD = S.d("fUFLIvv1bkG23erLl0alIg==", -128000241);
   private static final String BRIDGE_ASSIST = S.d("VVA/LSz5zMX6XYP04lOpiuXL1F3v7A/c+08=", -1565161908);
   private static final String STASIS = S.d("kS36SlfCMlU9w9vW", 1100971254);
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
         S.d("QTCybl8NtLbr8338fIHLLZpF", -87561125),
         S.d("D+3VADeUUNdyvniTYRE=", -40954210),
         false,
         S.d("9UAdj4WFy4l4+QaIgoCr1r0CWJyKAjJcgD+rVglzge81JZOhb25/bcFaBf/Up/66G1VYoGvi35CccAFy/8HVCnsUYmwREk2hhoBvnw==", 847194821)
      );
      Property var2 = var1.getCategory(S.d("QkXfENixjZJ0ouVhCmvAxMe0", -684371117))
         .remove(S.d("cqc1HRQZnmF2/4/zoSezeXGrCA+ASYOO5hCBkfcAoX7GZciq2bs8eiMn", -1719110351));
      this.flagInterval = var1.get(
         S.d("q8oZkUeDpSAX/uL9z95ubW5s", 306025130),
         S.d("ZUaASxPyoe1uwGcK5mauovZs4wMqOb+UwQI=", -112779574),
         20,
         S.d(
            "kqWNHM6+SiG/zxH92J5y0YQEF72+zbjhX6G5sXrR7lDkzBxzwPpR3YRAWICp3hw/dPE9hOUQxauRw3ibIzvWzKNe7qXNIoT2NnOEQxA074z/ofiko3Z+YJgelZaNfpkyZu5xE+Za",
            1792658685
         ),
         0,
         60
      );
      if (var2 != null) {
         this.flagInterval.set(Math.max(0, Math.min(60, var2.getInt(400) / 20)));
      }

      this.ignoreTeammates = var1.get(
         S.d("ossNpLlAj5B5dZ4mr92M2fap", 556196764),
         S.d("HdMB9BXDWj/2ICHSqDZ4VrVzmkH5CxxqNgP9cq0iq0E=", -468144328),
         false,
         S.d("kMa+3Hjsmf2ZQ+GwHDfFizCOQqXZoPWLd9sgzgD/z4wXVxG0l22jtjp1", 1351661905)
      );
      this.shouldPing = var1.get(
         S.d("q05eYbUNI3bHMopI5m0cY7Cj", 1408234241),
         S.d("voGteiZ7OZAW82MhJJx1RuUKCqsbkw==", -1449656609),
         true,
         S.d("nrYkFs5bIbCaAFT0sSfTheAZSm94iixFhWLZcXIRkza0yCkg9OqvlThFX3r9hcYpOqmAI36j", -673679836)
      );
      this.tabIcon = var1.get(
         S.d("s9EhUfPsE8noAiwRLhTzO7w/", -698633277),
         S.d("1mD2T4WD6JkyNyHc/nGI2Q==", 1451872434),
         true,
         S.d("Hnyc/Tt8qH7CXrc+hGiXhlzI+0FcHQefp78Fpvf31GhgtneL7NTXlvrqOlFi633S2jsF+JWBj09hzCkuHMQ=", 1290433461)
      );
      this.threshold = var1.get(
         S.d("/Mz+t6RogDng9B3z9cOhj0NH", 158615725),
         S.d("DU/nIdKsaxVZSlkAQsn0Xj0+S6uwfRGiiBaDSft5eZbolg==", 1943388671),
         5,
         S.d("96X29on5vdeOB74RBQc8WqVyyWGkmbDKwkGjvRd1PSEuBeQpfX1BEa8Q5cu7gnnSH1Y83Hf6csTwtrEcBPusQBAnS90sKcGdTAzwYpDhOUUoWb3j", 953570107),
         1,
         20
      );
      this.popup = var1.get(
         S.d("suMKQI//cHz4kt/GJ5/CVQwQ", -668383270),
         S.d("CHUwQGWxiLqYqECQ2T4F26lfTiiiYzkFRZI=", 101099184),
         true,
         S.d("uVSH4TnCx/OIbzmAsfp0Tx6lZBpZayarfot8W099a9fdqTJJY6a9faYrD4knfiGXEaaq/lCt9/OZ2g29l4QWMd77RkExxOf0qLpxLnIP207FWUAHGD6Z/g==", -465626241)
      );
      this.nametagMark = var1.get(
         S.d("AqkgCqhF/oEJCeGXBP0Xlw3I", 718669302),
         S.d("ZDhfTAo6Ix+YAmgyCfgG0I7XlpvkA6qt", -906788400),
         true,
         S.d("AU5mdMijl68PxIQJUH+tLN5kFZ4YFn39MwCdjB24DHMhD1q0jXDSC3S4GtoitugyLdNebRHS/Y+7yQRQ+Xvc+wD5", 331986201)
      );
      this.blacklistWarn = var1.get(
         S.d("P6Pg56vpsHP+npO1fHBLUWBQ", -953421123),
         S.d("rQ9EfGXcSqRvLQqgMwWc5Y5keGCUb31nvGOZfknvxLYvmw==", 632209406),
         true,
         S.d("UL8r3GvlMUFxNoPGaii60/IVe0nspgDqI0bqB45SbqxkqwuIPVWuek8T1u6jaDrF3hNuBnEM6G8olpPJD7rZI8KppFtMtsBTtVZkDy5T/rIsvyfVoY0pzdbiUx4=", 1937770719)
      );
      this.autoblock = var1.get(
         S.d("6t3Y+qA0MvzZ8mFxJsJkhKfB", -1213122666),
         S.d("Qu3eUgiF+BLWi3sBS1ATTGZ7", 593198803),
         true,
         S.d("yHk6zJ8iM0An29hBw7XDbHKgPZpcgNWNRFMzaDhkKSzlf23nmDrxuLtFCl0OjQ==", -283896062)
      );
      Property var3 = var1.getCategory(S.d("h+8FpL6B+BBkSMvdz66g38fq", -156171940)).remove(S.d("o/yFq8Q5zicW5bhy", 1329459596));
      var1.getCategory(S.d("VBGDo4kzL/+SmrTLNldE431p", -943490207)).remove(S.d("XmAX3eWRLci57w==", 1581493084));
      this.scaffold = var1.get(
         S.d("wFFOUQNuKjy9QNwU16axtJBG", -867555026),
         S.d("XisireGBdpW9QWQLECb1Ig==", -831413682),
         var3 == null || var3.getBoolean(true),
         S.d(
            "zzxtP0Qxoeg4iVVR0btjRAkGAfQZLsJANJgbZ6tuQ6bbKgkUXyQoNGyFG4glhLM77ahiY+Hp6oeubt9ibSa9JGgLECyx91o65jyLfDEJnf11oDLmaYA2O0h1odOKFovRwpcPCTTe8+A=",
            -117882190
         )
      );
      this.bridgeAssist = var1.get(
         S.d("ItnIGq2yNFUuJ+bUAAiaJgEk", -260988575),
         S.d("eSVn3tlxlpf6Gqv58dzDN+CGevvxo1P13dg=", 479328397),
         true,
         S.d("fxDRC160k7PfCB9+oZuFnR1hS+P+oPL8IIGso6SYVL05YPtliH1mvYW7uwjgmzzsZ3Zx0vEd4IGxNvI83ieXWucapMmfybbwyIgq/mqe1T7W3G9wMzQ=", 1820987532)
      );
      this.stasis = var1.get(
         S.d("5OJEjCcRMJN1g4DR9ywwfEY1", 806348321),
         S.d("+eCIm1sKOHzEKWG3", -881665030),
         true,
         S.d(
            "Vc7yN/3hWw+hciolTNwL2O+VECPziICnWYidl9lproXw1Vt/NJute/ntpTSJYiOvbYjiRoKa/Hc2hYRIA2f9vbgNWuPZyQQCj42yhIiCP90Nn96PXZ9oCujIUDV/3vRdt30yzkp5a2k=",
            719162125
         )
      );
      this.fastMine = var1.get(
         S.d("cQ31uOInaRbe87JnfQ0E0Ws/", 1771886857),
         S.d("cnbeMMj863rke2FNustP/u0t", -543889223),
         true,
         S.d("vBEkzlpM4C3O8PqOVbvaiUYPiHVoxapO5VigRU3OTjvZYvQDdx8kW5g3j5NFCAyMHiYXF6NlfTYGFY7T+CBA+BEcaka3eu9i6ZGZWZgE+GU/q2PRWxOVzQUHN+U=", -197669773)
      );
      this.noBreakDelay = var1.get(
         S.d("MV98V560XBYqs5ilbPdC3g4Z", 1308857563),
         S.d("SOismbBwLb0/rSoOhMHcpNEhWfHCxItEJBearQ==", 848622736),
         true,
         S.d("1aIMvBLi79rrbYPb1h0PuLCZi/BCoZdaO9CvlBwHhn37Pxm3cubcgNI0X1C0UY2siYjoIb/abjKnlWwt00TIIhuW", -1580498917)
      );
      this.scale = var1.get(
         S.d("KLDcqs8/i/YMHzbY43KRuNwp", -997987437),
         S.d("ZxilytSayajhOzOJuMxGv0Ceu8TFiw==", -592254907),
         100,
         S.d("5QZHTT5n+ol3wl/d7eRM3q1TU6NQfHZi5YTMIyxD", 1269705000),
         50,
         200
      );
      this.hudX = var1.get(S.d("berM+5I8hf4ezmt8oe5MwdAt", 1793097636), S.d("cBHkRkyw2bvt/Z7OOIM=", -310693908), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("Cih/+kijqRkihh614rqtGuQR", 1231900543), S.d("B0eoXgUjs9/IupWLHUE=", 1385814662), 0.12, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (Recovered_1.this.enabled.getBoolean() && Recovered_1.this.bridgeAssist.getBoolean() && var1 instanceof S1CPacketEntityMetadata) {
               Recovered_1.this.noteSneak((S1CPacketEntityMetadata)var1);
            }

            if (Recovered_1.this.enabled.getBoolean() && (Recovered_1.this.fastMine.getBoolean() || Recovered_1.this.noBreakDelay.getBoolean())) {
               Recovered_1.this.breaks.onPacket(var1);
            }

            if (Recovered_1.this.enabled.getBoolean() && Recovered_1.this.stasis.getBoolean()) {
               if (var1 instanceof S23PacketBlockChange) {
                  S23PacketBlockChange var2x = (S23PacketBlockChange)var1;
                  Recovered_1.this.noteBlock(var2x.func_179827_b(), var2x.func_180728_a());
               } else if (var1 instanceof S22PacketMultiBlockChange) {
                  for (BlockUpdateData var5 : ((S22PacketMultiBlockChange)var1).func_179844_a()) {
                     Recovered_1.this.noteBlock(var5.func_180090_a(), var5.func_180088_c());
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

   public static boolean marksNametag(EntityPlayer var0) {
      Recovered_1 var1 = instance;
      return var1 != null
         && var1.enabled.getBoolean()
         && var1.nametagMark.getBoolean()
         && var0 != null
         && var1.isCheater(var0.func_110124_au(), var0.func_70005_c_());
   }

   public static String decorateTab(NetworkPlayerInfo var0, String var1) {
      Recovered_1 var2 = instance;
      return var2 != null
            && var2.enabled.getBoolean()
            && var2.tabIcon.getBoolean()
            && var0 != null
            && var1 != null
            && var2.isCheater(var0.func_178845_a().getId(), var0.func_178845_a().getName())
         ? S.d("bQo1HAT63axBHL6G", 1221546446) + var1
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
               (S.d("qMC1fHwipDkl4lKdWj6NBQLzJRJlLIFppk0=", -2074077837) + var0.toLowerCase()).getBytes(Charset.forName(S.d("1JMCpy5/1IuF8A==", -1632649565)))
            );
            var3 = new Recovered_1.Cheater(var4, var0);
            var2.cheaters.put(var4, var3);
         }

         var3.name = var0;
         var3.reason = var1 != null && !var1.trim().isEmpty() ? var1.trim() : S.d("bDLAF7mswcM+KNEgejOZ4A==", -1942229566);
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
      if (var1.entity == Minecraft.func_71410_x().field_71439_g) {
         this.players.clear();
         this.announced.clear();
         this.breaks.clear();
         this.sneakTimes.clear();
      } else {
         if (this.enabled.getBoolean() && var1.entity instanceof EntityPlayer) {
            EntityPlayer var2 = (EntityPlayer)var1.entity;
            if (!this.announced.contains(var2.func_110124_au())) {
               Recovered_1.Cheater var3 = this.cheaterFor(var2.func_110124_au(), var2.func_70005_c_());
               if (var3 != null) {
                  this.announced.add(var2.func_110124_au());
                  Conditions.message(
                     S.d("Tsocnr5rxo6XeNeVD2WPNoFc", 1934795734),
                     S.d("1l3ZYA==", 2037516882)
                        + var2.func_70005_c_()
                        + S.d("f4eEo8sf529+jr9KRc5N+sqsOKYNMD/RVL6i9jOdthqQhH+2TCWo10rE", 484254201)
                        + var3.describe()
                        + S.d("cZ0=", 900052045)
                  );
                  if (this.popup.getBoolean()) {
                     this.popupName = var2.func_70005_c_();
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
         Minecraft var2 = Minecraft.func_71410_x();
         boolean var3 = var2.func_71356_B() && var2.field_71441_e != null && var2.field_71441_e.field_73010_i.size() <= 1;
         if (this.enabled.getBoolean() && var2.field_71439_g != null && var2.field_71441_e != null && !var3) {
            this.load();
            this.attributePlacements(var2);
            HashSet var4 = new HashSet();

            for (EntityPlayer var6 : new ArrayList(var2.field_71441_e.field_73010_i)) {
               if (var6 != null && var6 != var2.field_71439_g && !ignored(var2, var6)) {
                  UUID var7 = var6.func_110124_au();
                  var4.add(var7);
                  this.announcePrevious(var2, var6);
                  Recovered_1.PlayerData var8 = this.players.get(var7);
                  if (var8 == null) {
                     var8 = new Recovered_1.PlayerData();
                     this.players.put(var7, var8);
                  }

                  this.record(var6, var8);
                  if (this.autoblock.getBoolean() && var8.autoblockTicks >= 10) {
                     this.flag(var2, var6, S.d("DMgEdr9ISt371z4xjdszhjTV", 1723967391), 1);
                     var8.autoblockTicks = 0;
                  }

                  if (this.bridgeAssist.getBoolean() && this.bridgeAssist(var6, var8)) {
                     this.flag(var2, var6, S.d("PA4ddI2lEwcADd9JKq8mk+2xDFW7hxaDqwQ=", 1199920380), 3);
                  }

                  if (this.scaffold.getBoolean() && this.scaffold(var6, var8)) {
                     this.flag(var2, var6, S.d("4XWePGH3Wh720iUUL1GB9w==", -384742280), 1);
                  }

                  if (this.stasis.getBoolean() && this.inStasis(var6, var8)) {
                     if (++var8.stasisTicks % 10 == 0) {
                        this.flag(var2, var6, S.d("RCh/cBT5xTodEZ8Y", -807398877), 1);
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
               public void flag(EntityPlayer var1, String var2x, int var3x) {
                  if (!Recovered_1.ignored(var9, var1)) {
                     Recovered_1.this.flag(var9, var1, var2x, var3x);
                  }
               }
            });
         }
      }
   }

   private static boolean ignored(Minecraft var0, EntityPlayer var1) {
      return Bots.isBot(var0, var1);
   }

   private void record(EntityPlayer var1, Recovered_1.PlayerData var2) {
      boolean var3 = var1.func_70694_bm() != null && var1.func_70694_bm().func_77973_b() instanceof ItemBlock;
      boolean var4 = var3 && var1.field_82175_bq && var1.field_110158_av == 1;
      var2.samples
         .addLast(
            new double[]{
               var1.field_70165_t,
               var1.field_70163_u,
               var1.field_70161_v,
               var1.field_70122_E ? 1.0 : 0.0,
               var1.field_70177_z,
               var1.field_70125_A,
               var3 ? 1.0 : 0.0,
               var4 ? 1.0 : 0.0
            }
         );

      while (var2.samples.size() > 40) {
         var2.samples.removeFirst();
      }

      var2.autoblockTicks = var1.field_82175_bq && var1.func_70632_aY() ? var2.autoblockTicks + 1 : 0;
      int var5 = var1.field_70173_aa;
      int var6 = var1.field_110158_av;
      if (var2.lastSwingProgress == 0 && var6 == 1) {
         var2.lastSwingTick = var5;
         var2.lastSwingItem = var1.func_70694_bm();
      }

      var2.lastSwingProgress = var6;
      boolean var7 = var1.func_70093_af();
      if (var7 && !var2.lastCrouching) {
         var2.lastCrouchedTick = var5;
      }

      if (!var7 && var2.lastCrouching) {
         var2.lastStopCrouchingTick = var5;
      }

      var2.lastCrouching = var7;
   }

   private boolean scaffold(EntityPlayer var1, Recovered_1.PlayerData var2) {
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

   private static boolean scaffoldGate(EntityPlayer var0, Recovered_1.PlayerData var1, boolean var2) {
      int var3 = var0.field_70173_aa;
      boolean var4 = var0.field_70125_A >= 70.0F;
      boolean var5 = var1.lastSwingItem != null && var1.lastSwingItem.func_77973_b() instanceof ItemBlock;
      return var4
            && var5
            && var3 - var1.lastSwingTick <= 10
            && var1.lastStopCrouchingTick >= var1.lastCrouchedTick
            && var3 - var1.lastStopCrouchingTick > 30
            && var1.samples.size() >= 20
         ? !var2 || Math.abs(moveYaw(var0.field_70165_t - var0.field_70142_S, var0.field_70161_v - var0.field_70136_U, var0.field_70177_z)) >= 90.0F
         : false;
   }

   private static boolean scaffoldShape(EntityPlayer var0, Recovered_1.PlayerData var1, double[][] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var2.length - 1; var5++) {
         var3 += Math.max(Math.abs(var2[var5][0] - var2[var5 + 1][0]), Math.abs(var2[var5][2] - var2[var5 + 1][2]));
      }

      double var19 = var3 / (var2.length - 1);
      double var7 = var0.field_70142_S;
      double var9 = var0.field_70136_U;
      double var11 = Math.toRadians(Math.toDegrees(Math.atan2(var0.field_70161_v - var9, var0.field_70165_t - var7)) - 90.0);
      int var13 = baseY(var7, var0.field_70163_u, var9);
      double var14 = distance(var2[var2.length - 1], var2[0]);
      boolean var16 = air(var0.field_70165_t + 2.0 * Math.cos(var11), var13, var0.field_70161_v + 2.0 * Math.sin(var11));
      boolean var17 = standsOn(var1.lastSwingItem, var7, var13, var9);
      boolean var18 = true;
      if (var0.field_70122_E) {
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
      int var6 = MathHelper.func_76128_c(var2);

      for (int var7 = 0; var7 < 3; var7++) {
         if (!air(var0, var6 - var7, var4)) {
            return var6 - var7;
         }
      }

      return var6;
   }

   private static boolean standsOn(ItemStack var0, double var1, int var3, double var4) {
      Minecraft var6 = Minecraft.func_71410_x();
      if (var6.field_71441_e != null && var0 != null && var0.func_77973_b() instanceof ItemBlock) {
         Block var7 = var6.field_71441_e.func_180495_p(new BlockPos(MathHelper.func_76128_c(var1), var3, MathHelper.func_76128_c(var4))).func_177230_c();
         return var7 == ((ItemBlock)var0.func_77973_b()).func_179223_d();
      } else {
         return false;
      }
   }

   private static boolean air(double var0, int var2, double var3) {
      Minecraft var5 = Minecraft.func_71410_x();
      return var5.field_71441_e != null && var5.field_71441_e.func_175623_d(new BlockPos(MathHelper.func_76128_c(var0), var2, MathHelper.func_76128_c(var3)));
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

   private void noteBlock(BlockPos var1, IBlockState var2) {
      Block var3 = var2.func_177230_c();
      if (var3.func_149688_o() != Material.field_151579_a && var3.func_149688_o().func_76230_c() && var3.func_149686_d()) {
         this.placeEvents.add(new Recovered_1.Placed(var1, var3));
      }
   }

   private void attributePlacements(Minecraft var1) {
      if (var1.field_71441_e != null) {
         Recovered_1.Placed var2;
         while ((var2 = this.placeEvents.poll()) != null) {
            EntityPlayer var3 = null;
            double var4 = 36.0;
            double var6 = var2.pos.func_177958_n() + 0.5;
            double var8 = var2.pos.func_177956_o() + 0.5;
            double var10 = var2.pos.func_177952_p() + 0.5;

            for (EntityPlayer var13 : var1.field_71441_e.field_73010_i) {
               Recovered_1.PlayerData var14 = var13 == var1.field_71439_g ? null : this.players.get(var13.func_110124_au());
               ItemStack var15 = var13.func_70694_bm();
               if (var14 != null
                  && var15 != null
                  && var15.func_77973_b() instanceof ItemBlock
                  && ((ItemBlock)var15.func_77973_b()).func_179223_d() == var2.block
                  && (var13.field_82175_bq || var13.field_70173_aa - var14.lastSwingTick <= 3)) {
                  double var16 = var13.field_70165_t - var6;
                  double var18 = var13.field_70163_u + var13.func_70047_e() - var8;
                  double var20 = var13.field_70161_v - var10;
                  double var22 = var16 * var16 + var18 * var18 + var20 * var20;
                  if (var22 < var4) {
                     var4 = var22;
                     var3 = var13;
                  }
               }
            }

            if (var3 != null) {
               Recovered_1.PlayerData var24 = this.players.get(var3.func_110124_au());
               var24.placeTicks.addLast(var3.field_70173_aa);

               while (var24.placeTicks.size() > 40) {
                  var24.placeTicks.removeFirst();
               }
            }
         }
      }
   }

   private boolean inStasis(EntityPlayer var1, Recovered_1.PlayerData var2) {
      if (var1.func_70115_ae() || var1.func_70694_bm() == null || !(var1.func_70694_bm().func_77973_b() instanceof ItemBlock)) {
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
         if (!var1.field_82175_bq && var1.field_70173_aa - var2.lastSwingTick > 4) {
            return false;
         }

         for (int var12 : var2.placeTicks) {
            int var13 = var1.field_70173_aa - var12;
            if (var13 >= 0 && var13 <= 10) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean hasSupportBelow(EntityPlayer var0) {
      Minecraft var1 = Minecraft.func_71410_x();
      if (var1.field_71441_e == null) {
         return true;
      }

      AxisAlignedBB var2 = var0.func_174813_aQ();
      int var3 = MathHelper.func_76128_c(var2.field_72338_b - 0.1);
      int var4 = MathHelper.func_76128_c(var2.field_72340_a);
      int var5 = MathHelper.func_76128_c(var2.field_72336_d);
      int var6 = MathHelper.func_76128_c(var2.field_72339_c);
      int var7 = MathHelper.func_76128_c(var2.field_72334_f);

      for (int var8 = var4; var8 <= var5; var8++) {
         for (int var9 = var6; var9 <= var7; var9++) {
            if (!var1.field_71441_e.func_175623_d(new BlockPos(var8, var3, var9))) {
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

   private void noteSneak(S1CPacketEntityMetadata var1) {
      List var2 = var1.func_149376_c();
      if (var2 != null) {
         for (Object var4 : var2) {
            WatchableObject var5 = (WatchableObject)var4;
            if (var5.func_75672_a() == 0 && var5.func_75669_b() instanceof Byte) {
               boolean var6 = ((Byte)var5.func_75669_b() & 2) != 0;
               long var7 = System.currentTimeMillis();
               long[] var9 = this.sneakTimes.get(var1.func_149375_d());
               if (var9 == null) {
                  if (!var6) {
                     continue;
                  }

                  if (this.sneakTimes.size() > 256) {
                     this.pruneSneaks(var7);
                  }

                  var9 = new long[]{0L, 0L, -1L, 0L};
                  this.sneakTimes.put(var1.func_149375_d(), var9);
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

   private long lastTapMs(EntityPlayer var1) {
      long[] var2 = this.sneakTimes.get(var1.func_145782_y());
      return var2 != null && var2[2] >= 0L && System.currentTimeMillis() - var2[1] <= 400L ? var2[2] : -1L;
   }

   private boolean bridgeAssist(EntityPlayer var1, Recovered_1.PlayerData var2) {
      int var3 = var1.field_70173_aa;
      int var4 = var2.lastStopCrouchingTick;
      if (!var1.func_70093_af() && var4 > 0 && var4 != var2.lastCountedUnsneak && var3 - var4 <= 2) {
         int var5 = var4 - var2.lastCrouchedTick;
         boolean var6 = var1.func_70694_bm() != null && var1.func_70694_bm().func_77973_b() instanceof ItemBlock;
         boolean var7 = var2.lastSwingTick >= var4 - 1 && var2.lastSwingTick <= var4 + 2;
         long var8 = this.lastTapMs(var1);
         boolean var10 = var5 >= 1 && (var8 >= 0L ? var8 <= 80L : var5 * 50L <= 80L);
         if (var10 && var6 && var1.field_70125_A >= 70.0F && var7) {
            var2.lastCountedUnsneak = var4;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void flag(Minecraft var1, EntityPlayer var2, String var3, int var4) {
      if (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var2)) {
         Recovered_1.PlayerData var5 = this.players.get(var2.func_110124_au());
         if (var5 == null) {
            var5 = new Recovered_1.PlayerData();
            this.players.put(var2.func_110124_au(), var5);
         }

         int var6 = var5.flags.containsKey(var3) ? var5.flags.get(var3) + 1 : 1;
         var5.flags.put(var3, var6);
         if (var6 >= var4) {
            long var7 = System.currentTimeMillis();
            int var9 = 0;

            for (int var11 : var5.flags.values()) {
               var9 += var11;
            }

            boolean var14 = this.isCheater(var2.func_110124_au(), var2.func_70005_c_());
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
                  S.d("FoAbYe1hjC4BXwyfZyK5KWQp", 392499158),
                  teamName(var1, var2) + S.d("ILmCBw9IxlWFW7T2l2BJWeEyIwfCyGLzrGc=", -756365438) + var3 + S.d("DVEUAhXHLyFY1arZ", 1247136397) + var6,
                  flagLineId(var2, var3)
               );
               if (this.shouldPing.getBoolean() && var7 - this.lastPing >= 1500L) {
                  this.lastPing = var7;
                  var1.field_71439_g.func_85030_a(S.d("BKsvtqvmzumrRrNjWBrrxulyLxU=", -378186948), 1.0F, 1.0F);
               }
            }
         }
      }
   }

   private static int flagLineId(EntityPlayer var0, String var1) {
      int var2 = 31 * var0.func_110124_au().hashCode() + var1.hashCode();
      return var2 == 0 ? 1 : var2;
   }

   private static String teamName(Minecraft var0, EntityPlayer var1) {
      if (var0.field_71441_e == null) {
         return var1.func_70005_c_();
      }

      ScorePlayerTeam var2 = var0.field_71441_e.func_96441_U().func_96509_i(var1.func_70005_c_());
      return ScorePlayerTeam.func_96667_a(var2, var1.func_70005_c_());
   }

   private void markCheater(Minecraft var1, EntityPlayer var2, Recovered_1.PlayerData var3) {
      Recovered_1.Cheater var4 = this.remember(var2, var3);
      this.announced.add(var2.func_110124_au());
      Conditions.message(
         S.d("Y5LEfHQXPbPi4YCoO545Vdpz", -170055082),
         S.d("HxJGcw==", 281990181)
            + teamName(var1, var2)
            + S.d("iotASEThPalSU7UJCzJ2cAynTx4PXXisNgzyFdGVO+i9RoPK", -1442144998)
            + var4.describe()
            + S.d("0HM=", 1119773767)
      );
      if (this.popup.getBoolean()) {
         this.popupName = var2.func_70005_c_();
         this.popupFlags = var4.describe();
         this.popupAt = System.currentTimeMillis();
      }

      var1.field_71439_g.func_85030_a(S.d("GF6fnAwxv7Syc6RO3rZylz/KXXY=", 585415884), 1.0F, 0.5F);
   }

   private Recovered_1.Cheater remember(EntityPlayer var1, Recovered_1.PlayerData var2) {
      Recovered_1.Cheater var3 = this.cheaters.get(var1.func_110124_au());
      if (var3 == null) {
         var3 = new Recovered_1.Cheater(var1.func_110124_au(), var1.func_70005_c_());
         this.cheaters.put(var1.func_110124_au(), var3);
      }

      var3.name = var1.func_70005_c_();

      for (Entry var5 : var2.flags.entrySet()) {
         Integer var6 = var3.flags.get(var5.getKey());
         var3.flags.put((String)var5.getKey(), Math.max(var6 == null ? 0 : var6, (Integer)var5.getValue()));
      }

      this.save();
      return var3;
   }

   private void announcePrevious(Minecraft var1, EntityPlayer var2) {
      UUID var3 = var2.func_110124_au();
      if (!this.announced.contains(var3)) {
         Recovered_1.Cheater var4 = this.cheaterFor(var3, var2.func_70005_c_());
         if (var4 != null) {
            this.announced.add(var3);
            Conditions.message(
               S.d("yRrRr0cD6TwMEFgKOHzVu7jl", -1029908693),
               S.d("l10jW53k5S0hg2yF", 2029068480)
                  + var2.func_70005_c_()
                  + S.d(
                     "T1uEDTqLSyUyuQPJpDSYj54lXSgMQtDDa8inITBxzOuyN+z2w3YVbdba9tgcaZBECu7ygcR1nF8r26eU+mF/q2htEaMFmySRK/QBDvDVyAHbQoNCI5842OCfpE5IaJGBNcVebw==",
                     1241408154
                  )
                  + var4.describe()
            );
            if (this.blacklistWarn.getBoolean() && this.shouldPing.getBoolean() && System.currentTimeMillis() - this.lastPing >= 1500L) {
               this.lastPing = System.currentTimeMillis();
               var1.field_71439_g.func_85030_a(S.d("BIL2s22jazHSVHshanCeEhnQSxk=", 1465026462), 1.0F, 0.5F);
            }
         }
      }
   }

   private static File file() {
      return new File(
         new File(Minecraft.func_71410_x().field_71412_D, S.d("FmF41UxbIDg5Og==", -59987467)),
         S.d("Mc9Ylowy2lhwZCEjdu21B7Cr9m4o7GCQhF/U7bFifm5JPK6QzyIitUtlduD0th/5", -865622687)
      );
   }

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         File var1 = file();
         if (var1.exists()) {
            try (FileReader var2 = new FileReader(var1)) {
               JsonObject var4 = new JsonParser().parse(var2).getAsJsonObject();

               for (JsonElement var7 : var4.has(S.d("GD3PXQ7bJcoLChabqUM=", -1114458269)) && var4.get(S.d("whiHjzbVWHsBfKUeyus=", 1458934536)).isJsonArray()
                  ? var4.getAsJsonArray(S.d("BOnqsnjsloViF4iydNs=", 1330500433))
                  : new JsonArray()) {
                  JsonObject var8 = var7.getAsJsonObject();
                  UUID var9 = UUID.fromString(var8.get(S.d("u260Ac2gJK4=", 1397258720)).getAsString());
                  Recovered_1.Cheater var10 = new Recovered_1.Cheater(
                     var9, var8.has(S.d("t0+NN/zj8/0=", 606941731)) ? var8.get(S.d("DkozVyjtCWg=", 1342614152)).getAsString() : ""
                  );
                  if (var8.has(S.d("U1y0HZXWDV7rLnnP", -643503859))) {
                     var10.reason = var8.get(S.d("h9IB4CfIQ2zLbjcL", 2143776810)).getAsString();
                  }

                  if (var8.has(S.d("8dbktqB+sCndcA==", -797911459)) && var8.get(S.d("bwNVNwk/NTCtVA==", -5526916)).isJsonObject()) {
                     for (Entry var12 : var8.getAsJsonObject(S.d("Jd1+0n5PrhBCUA==", -1778059572)).entrySet()) {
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
            var7.addProperty(S.d("QLK/zV9xFlU=", 265624954), var6.uuid.toString());
            var7.addProperty(S.d("zN4ecYdnVVE=", 1436635274), var6.name);
            if (var6.reason != null) {
               var7.addProperty(S.d("R7jCxW2lAXzjlRjy", 1823441928), var6.reason);
            }

            JsonObject var8 = new JsonObject();

            for (Entry var10 : var6.flags.entrySet()) {
               var8.addProperty((String)var10.getKey(), (Number)var10.getValue());
            }

            var7.add(S.d("VFdL8Y0t4VVaiw==", 2100821532), var8);
            var4.add(var7);
         }

         var3.add(S.d("iHzaTA877WtXrdPt/+s=", -1740678440), var4);

         try (FileWriter var22 = new FileWriter(var1)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(var3, var22);
         } catch (Exception var21) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.popupName != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         long var3 = System.currentTimeMillis() - this.popupAt;
         if (var3 > 5000L) {
            this.popupName = null;
         } else {
            FontRenderer var5 = font();
            int[] var6 = size(var5, this.popupName, this.popupFlags);
            float var7 = this.hudScale();
            int var8 = Math.round(var6[0] * var7);
            int var9 = Math.round(var6[1] * var7);
            int[] var10 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), var8, var9);
            float var11 = var3 < 300L ? (float)var3 / 300.0F : (var3 > 4700L ? (float)(5000L - var3) / 300.0F : 1.0F);
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
            int var13 = Math.round(-var9 + (var10[1] + var9) * var12);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var10[0], var13, 0.0F);
            GlStateManager.func_179152_a(var7, var7, 1.0F);
            drawPopup(var5, 0, 0, var6[0], var6[1], this.popupName, this.popupFlags, 1.0F);
            GlStateManager.func_179121_F();
         }
      }
   }

   private static FontRenderer font() {
      return Snowy.instance.getGuiConfig().noticeFont();
   }

   private static int[] size(FontRenderer var0, String var1, String var2) {
      String var3 = S.d("90TDz8aHNzxMOAb03ezQpON1n7EoA4U2A2x6R81CEH1KC5+pAcn9fA==", -375372209);
      int var4 = Math.max(var0.func_78256_a(var3), Math.max(var0.func_78256_a(var1), var0.func_78256_a(var2)));
      return new int[]{var4 + 16, 38};
   }

   private static void drawPopup(FontRenderer var0, int var1, int var2, int var3, int var4, String var5, String var6, float var7) {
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
               .drawGlow(S.d("/BAN9kYQlsrZMs+p+hwKzlJ/92i9F+kfhbNA/+40pTkh88Xzrd2G4A==", 1046223677), var1 + 9, var2 + 4, -1275068416 | var8 & 16777215);
         }

         var0.func_175063_a(S.d("mZdHgUEcfpZvvWHI539I9ozSGbdG/Ekvj4vaI1yFqDKcMFUxQ8rNUg==", 1069999046), var1 + 9, var2 + 4, var8);
         var0.func_175063_a(var5, var1 + 9, var2 + 15, Theme.text());
         var0.func_175063_a(var6, var1 + 9, var2 + 26, Theme.textDim());
      } else {
         Gui.func_73734_a(var1, var2, var1 + var3, var2 + var4, Theme.window());
         Gradient.rect(var1, var2, var1 + var3, var2 + var4, var9, 34);
         Gradient.rect(var1, var2, var1 + 2, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         Gradient.rect(var1 + 2, var2 + var4 - 1, var1 + var3, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         var0.func_175063_a(S.d("7zmfiFdp/zcTuiJbDabN8mhXiJvaecry0JwmyRXRbM4bRSI+M3BFtA==", 1144703458), var1 + 7, var2 + 4, var8);
         var0.func_175063_a(var5, var1 + 7, var2 + 15, Theme.text());
         var0.func_175063_a(var6, var1 + 7, var2 + 26, Theme.textDim());
      }
   }

   public void samplePopup() {
      this.popupName = S.d("I/M4XkIwRZN1DQ==", -596445711);
      this.popupFlags = S.d("cn+L7zMCKhJ+QQLdNrKOh2E11jQBQt9BVSKyOPyVD+sUXO+9azpM2uSTOAyN7/FJ0EQ=", 1150378871);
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
   public int[] previewSize(FontRenderer var1) {
      return size(font(), S.d("Ga2vlKiQ7JzYMw==", -545104280), S.d("Ko8jxRS370qilnChyjeoQ8NuVzRyKfUD0AEbf3NC14s7iCvuL3qoASsrJO7UR7XngHY=", -2089197106));
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      int[] var4 = this.previewSize(var1);
      drawPopup(
         font(),
         var2,
         var3,
         var4[0],
         var4[1],
         S.d("8XwKXvtdGvCvYQ==", 1916655880),
         S.d("yNvHTgu+nRNXbIdZ4RZe2/GrcP412JohrTscVDHZsQ0MHDofN89S6k+CKG0kddAK/3w=", 1913085446),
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
            var1.append(var1.length() == 0 ? "" : S.d("RR8Rqg==", -497993301))
               .append((String)var3.getKey())
               .append(S.d("9L4tPg==", 163434195))
               .append(var3.getValue());
         }

         return var1.toString();
      }
   }

   private static final class Placed {
      final BlockPos pos;
      final Block block;

      Placed(BlockPos var1, Block var2) {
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
      ItemStack lastSwingItem;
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
