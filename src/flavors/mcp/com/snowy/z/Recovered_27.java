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

public final class Recovered_27 implements HudMovable {
   public static final String CAT = S.d("blUq/Dqba4uDoU1+fUwP8tn9", 722743598);
   private static final String NAME = S.d("D03oUxtRaMHBd1v+gVPvV0Ws", -1102965058);
   private static final String AUTOBLOCK = S.d("HOSf/EJTK0dqA4pmGXKARVXE", -319252532);
   private static final String SCAFFOLD = S.d("UAVtv0K7v/zJcGeO84jjoQ==", 1243090513);
   private static final String BRIDGE_ASSIST = S.d("yY36TyVEQ04XqFpz49HmmnpKAx9ZueZZz0k=", -2042856875);
   private static final String STASIS = S.d("MnpdZ9/WLfp7Rlqr", 1952972176);
   private static final long POPUP_MS = 5000L;
   private static Recovered_27 instance;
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
   private final Recovered_28 breaks = new Recovered_28();
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Map<UUID, Recovered_27.PlayerData> players = new HashMap<>();
   private final Map<UUID, Recovered_27.Cheater> cheaters = new LinkedHashMap<>();
   private boolean loaded;
   private final Set<UUID> announced = new HashSet<>();
   private long lastPing;
   private String popupName;
   private String popupFlags;
   private long popupAt;
   private final Queue<Recovered_27.Placed> placeEvents = new ConcurrentLinkedQueue<>();
   private static final int SCAFFOLD_VL = 10;
   private static final long SCAFFOLD_COOLDOWN_MS = 1000L;
   private static final int SCAFFOLD_WINDOW = 20;
   private static final double PLACE_REACH = 6.0;
   private static final int STASIS_WINDOW = 4;
   private static final double STASIS_EPS = 0.05;
   private static final int STASIS_FLAG_EVERY = 10;
   private static final long TAP_MS = 80L;
   private final Map<Integer, long[]> sneakTimes = new ConcurrentHashMap<>();

   public Recovered_27(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("i8j5V212JdMTvGAvFbzuh+bF", -1073284590),
         S.d("HHgsTPPGoy9VHpMJJ68=", 736324219),
         false,
         S.d("N231LBwXNYmY/hTC42Ht2Blmk7dR0ZQK9/+/LiQPK8u0EA3ZTOOQLGacpMot+VMD4mjxIR4O1dcJ8VTWHNucYcKsgx1QD/tQskutRA==", 2016804716)
      );
      Property var2 = var1.getCategory(S.d("K5qVxNeKPjmeymZWLJ0XXkWG", -1577701836))
         .remove(S.d("0ZuqiAxQitLUnm8nwWWUW5qPXddQ2Dn8iNvWTpkAHgMUgjxsOvNX3ip/", -910963576));
      this.flagInterval = var1.get(
         S.d("cBItN++0+0NqnFiXK1IDPEH+", -1250660644),
         S.d("LdFhF3oMvSfMZyvKbYyyJ11/bexc9W1zIS0=", -1362531930),
         20,
         S.d(
            "S8pjK/GRmkVOjV6JPTondwT4Yf7P7/1X7os9RVqbRsR6j2X7i1KaeMjShptluKeVNcudOuznkqdFKNkyVeBP3UQJNY/tlrwcu0ckYI0iRGLBqKitA6gMuyU4SCoOxSt+4pElyjyt",
            944040348
         ),
         0,
         60
      );
      if (var2 != null) {
         this.flagInterval.set(Math.max(0, Math.min(60, var2.getInt(400) / 20)));
      }

      this.ignoreTeammates = var1.get(
         S.d("N0xM1Hl1DmIHAOta3eNRxGx3", 315408194),
         S.d("CNGRPbU/j9BCFYTwcIqgk2x08BIKPDwvNtPFVzcL4UU=", -1402277728),
         false,
         S.d("TyBfdDTzHyLoPRLymiChXh0A7/s4ZlwoxaS7nvK6gLZqqWD800IXY8na", -2087759221)
      );
      this.shouldPing = var1.get(
         S.d("BEwU2eFQh5yngPxxWYSUsxzs", -1647795190),
         S.d("c431wXP+GInKvV00hk49OKGDNPbDDw==", 541239000),
         true,
         S.d("2p5pa4Kar4l7uFaY61szTBhbDGTZKdT59nBYfa0BlOxRhydeEPK88AdhK0gIw/DXWswQ8Rdy", -303187944)
      );
      this.tabIcon = var1.get(
         S.d("NMTWoW0jJv5IM2aILFIIAI1h", 24009883),
         S.d("YGpocMQg9mbFZR/Q8QXfQg==", 477116424),
         true,
         S.d("tdfu+YzqlulFRRDD2BeaCpMhwxLJUmmDkB7VYkghUZH4KAMW/8AyYlkxEYzWZ6yaQW9msnKIeMVH+4YE1FY=", 83147486)
      );
      this.threshold = var1.get(
         S.d("yOacqx5crqiwwAJSzNVynzbU", 849171581),
         S.d("O5VOvhS+XbNRfmZCFrjdb78hGQ3syHN3dV0ej/fVXDjv1g==", 898211408),
         5,
         S.d("smrIEnhceuMwaRhKxQJnaPxEZp2Ip15JO3eCUmw/SVqgfMTRc8IXbOoi5dGdWokfcNCFFLm2IflMJwPo0i+vZgXQRs+X2IW9OM7YZ0xbYtBNATuI", -191226502),
         1,
         20
      );
      this.popup = var1.get(
         S.d("A3Ajwo6WMGi6GLcRZmKbDvSI", -1133682326),
         S.d("imBxs8VHMLFZPxabH3LrZnbx7QnlUdpLn8Q=", 1702845220),
         true,
         S.d("w7DuL1SeIOUaBC0bXddSFSj612xs2NmI1Nehc6dK0aprSiHEscx986tTjIJwS3coaXBW6Xoh6L4jgCv9CzN06ua4YE3FayxptrJQGIDtg/4mneJVHcbF8g==", -400342213)
      );
      this.nametagMark = var1.get(
         S.d("NTykUsve8VbbBcbitXRIyyJj", 2005491185),
         S.d("VTnvdk0fZdeUdH7oXxA3dN1NSYIpE/+K", -1751011629),
         true,
         S.d("KbQe5geSz04OnlTP9oBbdHPGRxN6p06z7KZkysymbcuTd8/egTYmMhmmJZHR/s04OYaSuhKMf+58cxAmPuuudPwn", -1090394640)
      );
      this.blacklistWarn = var1.get(
         S.d("6kYurZ+pRu+iE40WhpOCcH39", 1806015340),
         S.d("1pf8BSwNv0EkUpRaU7RVNkWl5zezGTn+qoO4WeXkJjvSAg==", 977599041),
         true,
         S.d("6SqQSWfBTx6qcEL+ZorKuf5d0PJ3NctIWUH2HG28EQSDoMor9oB1zzBz9ANw6L7/ZJ6/N2XDG50/Qbk43DFcmEb4w975A2xGQefEt0kScclASKvzhW7RdikUMuM=", -1748853317)
      );
      this.autoblock = var1.get(
         S.d("gXeo342GvKJnR1GNyXq0She1", -2079062777),
         S.d("cE/Zwe2MiMhlHLspZI6NcEET", -635224809),
         true,
         S.d("GcK8ggLBhQsXj2RNhDAfxvBx3ftTRwvLiuWNJysJO/wgCwxs/bf+ejjUE+D/Og==", -1634757296)
      );
      Property var3 = var1.getCategory(S.d("GhjzVNDsMKJe8i2pOx8h6Dux", -1768209584)).remove(S.d("IrE8Pib9G/MVtCSd", -1632313));
      var1.getCategory(S.d("DEwfyf1uC0k2cAFHBcnj3+dI", -1148904333)).remove(S.d("gau4VpVEqkWxRQ==", -1137805264));
      this.scaffold = var1.get(
         S.d("tfGBP37zLyjFPCMDREpIv40I", -2115533874),
         S.d("naac5DqFjeU6q5Y5Z5r18A==", -1883750149),
         var3 == null || var3.getBoolean(true),
         S.d(
            "FvG7w+rkg3OZAFPt9mdxEQ73kDLBnkos9lX0Og1NITbxGkKxXCmCih+ZtzaeezT2Na/4VsZ0Vv0bMiWVfOVk3eJmhOyLNUEka3hZDF5GQ3np4rTCS5fKI8wR4G5XH3iHNIaOvFiYDuo=",
            1084734949
         )
      );
      this.bridgeAssist = var1.get(
         S.d("Hml3dc7T+F/f6rB8c5gBxR3m", 949240688),
         S.d("zntIyz/KqHYLS/9rjGHTKgtsNA05wp69vl8=", -607974585),
         true,
         S.d("rdfHshGWKa1xg9yKbM86EZsf5Ke1i3o4GQJO70CoFnQzmFMOxrOE/kq3C6TJWcvLRWk4RmyZ4bNSst4nJc1K6CY5VGCYZF9Rbivuxi80AmpzRsOAsiI=", 1379953225)
      );
      this.stasis = var1.get(
         S.d("NgSCuDJLM0K2lRTX4mQKfiCO", 1612113502),
         S.d("S5rKPO4/6L1yoXfK", 2004148655),
         true,
         S.d(
            "g0YxfdQrFSkvEbq5wIHk6rG3052tNGZFFyXT0fQtFtn4U4DH6Dm5MXSiYWLLFMU6qPuxCmaZp4DHeLesoFsLY8Dxf/h9xdehm4tEzrMetH5XdxU11mLs9F5A9Cqnb+ghgrfz+XgMOX8=",
            1309183654
         )
      );
      this.fastMine = var1.get(
         S.d("pYIUX0owaIYnOAioH98PEi4I", -480474385),
         S.d("2Pjw5RCE7nAS4sy9DfTEQatd", 841575936),
         true,
         S.d("ml20dGOUaV3omukwIDjWT9mhFbccLCg/f4p7sfdpZbNCqxgODQzYuWqBywOGV783xxD2lUpK4CBE68HUIzQfWuDUecQbDQm9Khz3/y4vw7a0jG6czeBfs8y2RD4=", 957190001)
      );
      this.noBreakDelay = var1.get(
         S.d("mthPcRDTXzrqqgxGq6kG7bKw", -713713423),
         S.d("0vxczI9jxAgJaWwpH8DNt36BZ0A7iHTaFM7amQ==", 392635822),
         true,
         S.d("qe6coa2T8x+WOdgl67xD62uPalzBLaMnh1rlJ7d0MsRjImlrcsMBoS0l8PreKSPIF6qQxRlX9Ho1Rpo3TVkFuIDi", -768272121)
      );
      this.scale = var1.get(
         S.d("vAlU3yuen4IfSQc+Trsk4wEw", -1136325579),
         S.d("u5VKof93QchMTq85T4eBg5p6sNppNA==", -874026803),
         100,
         S.d("V2PytizXk58ScxZPxGR4jfChwszGQG7OyQjtoTC6", -1277742587),
         50,
         200
      );
      this.hudX = var1.get(S.d("nTohcNo1tC2bvlK0qzqo/aR1", -743662874), S.d("Vvfe2if5F9pelEW2/IU=", -1334490938), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("Fw1BAVK7jg+GDgFfLt+8paJf", -1689673145), S.d("0l7/DAr7hX4wFAE5kWs=", -347609950), 0.12, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (Recovered_27.this.enabled.getBoolean() && Recovered_27.this.bridgeAssist.getBoolean() && var1 instanceof S1CPacketEntityMetadata) {
               Recovered_27.this.noteSneak((S1CPacketEntityMetadata)var1);
            }

            if (Recovered_27.this.enabled.getBoolean() && (Recovered_27.this.fastMine.getBoolean() || Recovered_27.this.noBreakDelay.getBoolean())) {
               Recovered_27.this.breaks.onPacket(var1);
            }

            if (Recovered_27.this.enabled.getBoolean() && Recovered_27.this.stasis.getBoolean()) {
               if (var1 instanceof S23PacketBlockChange) {
                  S23PacketBlockChange var2x = (S23PacketBlockChange)var1;
                  Recovered_27.this.noteBlock(var2x.getBlockPosition(), var2x.getBlockState());
               } else if (var1 instanceof S22PacketMultiBlockChange) {
                  for (BlockUpdateData var5 : ((S22PacketMultiBlockChange)var1).getChangedBlocks()) {
                     Recovered_27.this.noteBlock(var5.getPos(), var5.getBlockState());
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
      Recovered_27 var1 = instance;
      return var1 != null && var1.enabled.getBoolean() && var1.nametagMark.getBoolean() && var0 != null && var1.isCheater(var0.getUniqueID(), var0.getName());
   }

   public static String decorateTab(NetworkPlayerInfo var0, String var1) {
      Recovered_27 var2 = instance;
      return var2 != null
            && var2.enabled.getBoolean()
            && var2.tabIcon.getBoolean()
            && var0 != null
            && var1 != null
            && var2.isCheater(var0.getGameProfile().getId(), var0.getGameProfile().getName())
         ? S.d("NZZtXHig46/onjEu", 1920477104) + var1
         : var1;
   }

   private boolean isCheater(UUID var1, String var2) {
      return this.cheaterFor(var1, var2) != null;
   }

   public static boolean isCheater(String var0) {
      Recovered_27 var1 = instance;
      return var1 != null && var0 != null && var1.cheaterFor(null, var0) != null;
   }

   public static boolean blacklist(String var0, String var1) {
      Recovered_27 var2 = instance;
      if (var2 != null && var0 != null && !var0.trim().isEmpty()) {
         var0 = var0.trim();
         var2.load();
         Recovered_27.Cheater var3 = var2.cheaterFor(null, var0);
         if (var3 == null) {
            UUID var4 = UUID.nameUUIDFromBytes(
               (S.d("tdfUvH64vDSogE8wqrbqM+ml+cg7azpXcR4=", 502343377) + var0.toLowerCase()).getBytes(Charset.forName(S.d("el7HHEAnNnV0cw==", -585639727)))
            );
            var3 = new Recovered_27.Cheater(var4, var0);
            var2.cheaters.put(var4, var3);
         }

         var3.name = var0;
         var3.reason = var1 != null && !var1.trim().isEmpty() ? var1.trim() : S.d("ykJMAbQFA3aPSMBRLaT/oA==", -581956843);
         var2.save();
         return true;
      } else {
         return false;
      }
   }

   public static boolean unblacklist(String var0) {
      Recovered_27 var1 = instance;
      if (var1 != null && var0 != null) {
         var1.load();
         Iterator var2 = var1.cheaters.values().iterator();
         boolean var3 = false;

         while (var2.hasNext()) {
            if (var0.equalsIgnoreCase(((Recovered_27.Cheater)var2.next()).name)) {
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

   private Recovered_27.Cheater cheaterFor(UUID var1, String var2) {
      this.load();
      if (var1 != null) {
         Recovered_27.Cheater var3 = this.cheaters.get(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (var2 != null && !var2.isEmpty()) {
         for (Recovered_27.Cheater var4 : this.cheaters.values()) {
            if (var2.equalsIgnoreCase(var4.name)) {
               return var4;
            }
         }
      }

      return null;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.getMinecraft().thePlayer) {
         this.players.clear();
         this.announced.clear();
         this.breaks.clear();
         this.sneakTimes.clear();
      } else {
         if (this.enabled.getBoolean() && var1.entity instanceof EntityPlayer) {
            EntityPlayer var2 = (EntityPlayer)var1.entity;
            if (!this.announced.contains(var2.getUniqueID())) {
               Recovered_27.Cheater var3 = this.cheaterFor(var2.getUniqueID(), var2.getName());
               if (var3 != null) {
                  this.announced.add(var2.getUniqueID());
                  Conditions.message(
                     S.d("TLIawNhJOGVz4CCN/Lh5Ma0z", 536557497),
                     S.d("uBadvA==", 846077367)
                        + var2.getName()
                        + S.d("or5pp8dtgEF6UkvYrdpaGNyXO5Oasm8jB4CQzKfgcjpXNyyr3XemelaY", 417281417)
                        + var3.describe()
                        + S.d("4pw=", 1841753798)
                  );
                  if (this.popup.getBoolean()) {
                     this.popupName = var2.getName();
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
         Minecraft var2 = Minecraft.getMinecraft();
         boolean var3 = var2.isSingleplayer() && var2.theWorld != null && var2.theWorld.playerEntities.size() <= 1;
         if (this.enabled.getBoolean() && var2.thePlayer != null && var2.theWorld != null && !var3) {
            this.load();
            this.attributePlacements(var2);
            HashSet var4 = new HashSet();

            for (EntityPlayer var6 : new ArrayList(var2.theWorld.playerEntities)) {
               if (var6 != null && var6 != var2.thePlayer && !ignored(var2, var6)) {
                  UUID var7 = var6.getUniqueID();
                  var4.add(var7);
                  this.announcePrevious(var2, var6);
                  Recovered_27.PlayerData var8 = this.players.get(var7);
                  if (var8 == null) {
                     var8 = new Recovered_27.PlayerData();
                     this.players.put(var7, var8);
                  }

                  this.record(var6, var8);
                  if (this.autoblock.getBoolean() && var8.autoblockTicks >= 10) {
                     this.flag(var2, var6, S.d("ODr8vqC4V4WgkNztz9DsLncT", -532651651), 1);
                     var8.autoblockTicks = 0;
                  }

                  if (this.bridgeAssist.getBoolean() && this.bridgeAssist(var6, var8)) {
                     this.flag(var2, var6, S.d("IziJ7Kz0rmJY8yMG3AFBM6n5Vea17+QW3HY=", -391980892), 3);
                  }

                  if (this.scaffold.getBoolean() && this.scaffold(var6, var8)) {
                     this.flag(var2, var6, S.d("J3xHvRKmz5hgGxworzcUfA==", -1220690495), 1);
                  }

                  if (this.stasis.getBoolean() && this.inStasis(var6, var8)) {
                     if (++var8.stasisTicks % 10 == 0) {
                        this.flag(var2, var6, S.d("uO8efMZ8ibD5FtpA", -1904217303), 1);
                     }
                  } else {
                     var8.stasisTicks = 0;
                  }
               }
            }

            this.players.keySet().retainAll(var4);
            final Minecraft var9 = var2;
            this.breaks.process(var2, this.fastMine.getBoolean(), this.noBreakDelay.getBoolean(), new Recovered_28.Flagger() {
               @Override
               public void flag(EntityPlayer var1, String var2x, int var3x) {
                  if (!Recovered_27.ignored(var9, var1)) {
                     Recovered_27.this.flag(var9, var1, var2x, var3x);
                  }
               }
            });
         }
      }
   }

   private static boolean ignored(Minecraft var0, EntityPlayer var1) {
      return Bots.isBot(var0, var1);
   }

   private void record(EntityPlayer var1, Recovered_27.PlayerData var2) {
      boolean var3 = var1.getHeldItem() != null && var1.getHeldItem().getItem() instanceof ItemBlock;
      boolean var4 = var3 && var1.isSwingInProgress && var1.swingProgressInt == 1;
      var2.samples
         .addLast(
            new double[]{var1.posX, var1.posY, var1.posZ, var1.onGround ? 1.0 : 0.0, var1.rotationYaw, var1.rotationPitch, var3 ? 1.0 : 0.0, var4 ? 1.0 : 0.0}
         );

      while (var2.samples.size() > 40) {
         var2.samples.removeFirst();
      }

      var2.autoblockTicks = var1.isSwingInProgress && var1.isBlocking() ? var2.autoblockTicks + 1 : 0;
      int var5 = var1.ticksExisted;
      int var6 = var1.swingProgressInt;
      if (var2.lastSwingProgress == 0 && var6 == 1) {
         var2.lastSwingTick = var5;
         var2.lastSwingItem = var1.getHeldItem();
      }

      var2.lastSwingProgress = var6;
      boolean var7 = var1.isSneaking();
      if (var7 && !var2.lastCrouching) {
         var2.lastCrouchedTick = var5;
      }

      if (!var7 && var2.lastCrouching) {
         var2.lastStopCrouchingTick = var5;
      }

      var2.lastCrouching = var7;
   }

   private boolean scaffold(EntityPlayer var1, Recovered_27.PlayerData var2) {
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

   private static boolean scaffoldGate(EntityPlayer var0, Recovered_27.PlayerData var1, boolean var2) {
      int var3 = var0.ticksExisted;
      boolean var4 = var0.rotationPitch >= 70.0F;
      boolean var5 = var1.lastSwingItem != null && var1.lastSwingItem.getItem() instanceof ItemBlock;
      return var4
            && var5
            && var3 - var1.lastSwingTick <= 10
            && var1.lastStopCrouchingTick >= var1.lastCrouchedTick
            && var3 - var1.lastStopCrouchingTick > 30
            && var1.samples.size() >= 20
         ? !var2 || Math.abs(moveYaw(var0.posX - var0.lastTickPosX, var0.posZ - var0.lastTickPosZ, var0.rotationYaw)) >= 90.0F
         : false;
   }

   private static boolean scaffoldShape(EntityPlayer var0, Recovered_27.PlayerData var1, double[][] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var2.length - 1; var5++) {
         var3 += Math.max(Math.abs(var2[var5][0] - var2[var5 + 1][0]), Math.abs(var2[var5][2] - var2[var5 + 1][2]));
      }

      double var19 = var3 / (var2.length - 1);
      double var7 = var0.lastTickPosX;
      double var9 = var0.lastTickPosZ;
      double var11 = Math.toRadians(Math.toDegrees(Math.atan2(var0.posZ - var9, var0.posX - var7)) - 90.0);
      int var13 = baseY(var7, var0.posY, var9);
      double var14 = distance(var2[var2.length - 1], var2[0]);
      boolean var16 = air(var0.posX + 2.0 * Math.cos(var11), var13, var0.posZ + 2.0 * Math.sin(var11));
      boolean var17 = standsOn(var1.lastSwingItem, var7, var13, var9);
      boolean var18 = true;
      if (var0.onGround) {
         var18 = air(var7, var13 - 1, var9) && air(var7, var13 - 2, var9);
      }

      return var19 >= 0.14 && var14 > 3.4 && var16 && var17 && var18;
   }

   private static double[][] window(Recovered_27.PlayerData var0) {
      double[][] var1 = var0.samples.toArray(new double[0][]);
      double[][] var2 = new double[20][];

      for (int var3 = 0; var3 < 20; var3++) {
         var2[var3] = var1[var1.length - 1 - var3];
      }

      return var2;
   }

   private static int baseY(double var0, double var2, double var4) {
      int var6 = MathHelper.floor_double(var2);

      for (int var7 = 0; var7 < 3; var7++) {
         if (!air(var0, var6 - var7, var4)) {
            return var6 - var7;
         }
      }

      return var6;
   }

   private static boolean standsOn(ItemStack var0, double var1, int var3, double var4) {
      Minecraft var6 = Minecraft.getMinecraft();
      if (var6.theWorld != null && var0 != null && var0.getItem() instanceof ItemBlock) {
         Block var7 = var6.theWorld.getBlockState(new BlockPos(MathHelper.floor_double(var1), var3, MathHelper.floor_double(var4))).getBlock();
         return var7 == ((ItemBlock)var0.getItem()).getBlock();
      } else {
         return false;
      }
   }

   private static boolean air(double var0, int var2, double var3) {
      Minecraft var5 = Minecraft.getMinecraft();
      return var5.theWorld != null && var5.theWorld.isAirBlock(new BlockPos(MathHelper.floor_double(var0), var2, MathHelper.floor_double(var3)));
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
      Block var3 = var2.getBlock();
      if (var3.getMaterial() != Material.air && var3.getMaterial().blocksMovement() && var3.isFullCube()) {
         this.placeEvents.add(new Recovered_27.Placed(var1, var3));
      }
   }

   private void attributePlacements(Minecraft var1) {
      if (var1.theWorld != null) {
         Recovered_27.Placed var2;
         while ((var2 = this.placeEvents.poll()) != null) {
            EntityPlayer var3 = null;
            double var4 = 36.0;
            double var6 = var2.pos.getX() + 0.5;
            double var8 = var2.pos.getY() + 0.5;
            double var10 = var2.pos.getZ() + 0.5;

            for (EntityPlayer var13 : var1.theWorld.playerEntities) {
               Recovered_27.PlayerData var14 = var13 == var1.thePlayer ? null : this.players.get(var13.getUniqueID());
               ItemStack var15 = var13.getHeldItem();
               if (var14 != null
                  && var15 != null
                  && var15.getItem() instanceof ItemBlock
                  && ((ItemBlock)var15.getItem()).getBlock() == var2.block
                  && (var13.isSwingInProgress || var13.ticksExisted - var14.lastSwingTick <= 3)) {
                  double var16 = var13.posX - var6;
                  double var18 = var13.posY + var13.getEyeHeight() - var8;
                  double var20 = var13.posZ - var10;
                  double var22 = var16 * var16 + var18 * var18 + var20 * var20;
                  if (var22 < var4) {
                     var4 = var22;
                     var3 = var13;
                  }
               }
            }

            if (var3 != null) {
               Recovered_27.PlayerData var24 = this.players.get(var3.getUniqueID());
               var24.placeTicks.addLast(var3.ticksExisted);

               while (var24.placeTicks.size() > 40) {
                  var24.placeTicks.removeFirst();
               }
            }
         }
      }
   }

   private boolean inStasis(EntityPlayer var1, Recovered_27.PlayerData var2) {
      if (var1.isRiding() || var1.getHeldItem() == null || !(var1.getHeldItem().getItem() instanceof ItemBlock)) {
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
         if (!var1.isSwingInProgress && var1.ticksExisted - var2.lastSwingTick > 4) {
            return false;
         }

         for (int var12 : var2.placeTicks) {
            int var13 = var1.ticksExisted - var12;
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
      Minecraft var1 = Minecraft.getMinecraft();
      if (var1.theWorld == null) {
         return true;
      }

      AxisAlignedBB var2 = var0.getEntityBoundingBox();
      int var3 = MathHelper.floor_double(var2.minY - 0.1);
      int var4 = MathHelper.floor_double(var2.minX);
      int var5 = MathHelper.floor_double(var2.maxX);
      int var6 = MathHelper.floor_double(var2.minZ);
      int var7 = MathHelper.floor_double(var2.maxZ);

      for (int var8 = var4; var8 <= var5; var8++) {
         for (int var9 = var6; var9 <= var7; var9++) {
            if (!var1.theWorld.isAirBlock(new BlockPos(var8, var3, var9))) {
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
            if (var5.getDataValueId() == 0 && var5.getObject() instanceof Byte) {
               boolean var6 = ((Byte)var5.getObject() & 2) != 0;
               long var7 = System.currentTimeMillis();
               long[] var9 = this.sneakTimes.get(var1.getEntityId());
               if (var9 == null) {
                  if (!var6) {
                     continue;
                  }

                  if (this.sneakTimes.size() > 256) {
                     this.pruneSneaks(var7);
                  }

                  var9 = new long[]{0L, 0L, -1L, 0L};
                  this.sneakTimes.put(var1.getEntityId(), var9);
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
      long[] var2 = this.sneakTimes.get(var1.getEntityId());
      return var2 != null && var2[2] >= 0L && System.currentTimeMillis() - var2[1] <= 400L ? var2[2] : -1L;
   }

   private boolean bridgeAssist(EntityPlayer var1, Recovered_27.PlayerData var2) {
      int var3 = var1.ticksExisted;
      int var4 = var2.lastStopCrouchingTick;
      if (!var1.isSneaking() && var4 > 0 && var4 != var2.lastCountedUnsneak && var3 - var4 <= 2) {
         int var5 = var4 - var2.lastCrouchedTick;
         boolean var6 = var1.getHeldItem() != null && var1.getHeldItem().getItem() instanceof ItemBlock;
         boolean var7 = var2.lastSwingTick >= var4 - 1 && var2.lastSwingTick <= var4 + 2;
         long var8 = this.lastTapMs(var1);
         boolean var10 = var5 >= 1 && (var8 >= 0L ? var8 <= 80L : var5 * 50L <= 80L);
         if (var10 && var6 && var1.rotationPitch >= 70.0F && var7) {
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
         Recovered_27.PlayerData var5 = this.players.get(var2.getUniqueID());
         if (var5 == null) {
            var5 = new Recovered_27.PlayerData();
            this.players.put(var2.getUniqueID(), var5);
         }

         int var6 = var5.flags.containsKey(var3) ? var5.flags.get(var3) + 1 : 1;
         var5.flags.put(var3, var6);
         if (var6 >= var4) {
            long var7 = System.currentTimeMillis();
            int var9 = 0;

            for (int var11 : var5.flags.values()) {
               var9 += var11;
            }

            boolean var14 = this.isCheater(var2.getUniqueID(), var2.getName());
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
                  S.d("p/Cwy9b+ZcpTByCbVcTvfhKm", 787377599),
                  teamName(var1, var2) + S.d("qLYi/AugA9JBOZmRi4LvDktsF1cegXIdOTk=", 2112430560) + var3 + S.d("tfIRNagE85DCdFj4", 1521548731) + var6,
                  flagLineId(var2, var3)
               );
               if (this.shouldPing.getBoolean() && var7 - this.lastPing >= 1500L) {
                  this.lastPing = var7;
                  var1.thePlayer.playSound(S.d("w69n5zHxW40c0aEgyoIyXyt/9aE=", 560292655), 1.0F, 1.0F);
               }
            }
         }
      }
   }

   private static int flagLineId(EntityPlayer var0, String var1) {
      int var2 = 31 * var0.getUniqueID().hashCode() + var1.hashCode();
      return var2 == 0 ? 1 : var2;
   }

   private static String teamName(Minecraft var0, EntityPlayer var1) {
      if (var0.theWorld == null) {
         return var1.getName();
      }

      ScorePlayerTeam var2 = var0.theWorld.getScoreboard().getPlayersTeam(var1.getName());
      return ScorePlayerTeam.formatPlayerName(var2, var1.getName());
   }

   private void markCheater(Minecraft var1, EntityPlayer var2, Recovered_27.PlayerData var3) {
      Recovered_27.Cheater var4 = this.remember(var2, var3);
      this.announced.add(var2.getUniqueID());
      Conditions.message(
         S.d("bKkPBOF/pvYNmT/8rC73/UKf", 1480067573),
         S.d("I2LeiQ==", -691884187)
            + teamName(var1, var2)
            + S.d("qNfwAR2kS/dLo1ISMAvraGu4wjdNpOvMLpqNYwu1SD2Q53z7", -329376844)
            + var4.describe()
            + S.d("iqY=", 711860735)
      );
      if (this.popup.getBoolean()) {
         this.popupName = var2.getName();
         this.popupFlags = var4.describe();
         this.popupAt = System.currentTimeMillis();
      }

      var1.thePlayer.playSound(S.d("TCAX0nIuSavMvXvZBJulnLKuOjU=", 2032778467), 1.0F, 0.5F);
   }

   private Recovered_27.Cheater remember(EntityPlayer var1, Recovered_27.PlayerData var2) {
      Recovered_27.Cheater var3 = this.cheaters.get(var1.getUniqueID());
      if (var3 == null) {
         var3 = new Recovered_27.Cheater(var1.getUniqueID(), var1.getName());
         this.cheaters.put(var1.getUniqueID(), var3);
      }

      var3.name = var1.getName();

      for (Entry var5 : var2.flags.entrySet()) {
         Integer var6 = var3.flags.get(var5.getKey());
         var3.flags.put((String)var5.getKey(), Math.max(var6 == null ? 0 : var6, (Integer)var5.getValue()));
      }

      this.save();
      return var3;
   }

   private void announcePrevious(Minecraft var1, EntityPlayer var2) {
      UUID var3 = var2.getUniqueID();
      if (!this.announced.contains(var3)) {
         Recovered_27.Cheater var4 = this.cheaterFor(var3, var2.getName());
         if (var4 != null) {
            this.announced.add(var3);
            Conditions.message(
               S.d("Jt2aUyvB9TDnXcuGlCmLYUjz", 1761977520),
               S.d("bfrMbkUssgRAhhfH", -719743197)
                  + var2.getName()
                  + S.d(
                     "bIM7EORorWNsofVrhX2adyPxCUw6rEwjCb21Zh2xP+f1nrtXIeWk0++Yn3LbXhULJeMzpwCLp9r0/c5q+NcnYKbCsI2IBelQwa0vcycMAfCSs1vYjaajnRg6L4tRHnu4FFvdgA==",
                     1483813605
                  )
                  + var4.describe()
            );
            if (this.blacklistWarn.getBoolean() && this.shouldPing.getBoolean() && System.currentTimeMillis() - this.lastPing >= 1500L) {
               this.lastPing = System.currentTimeMillis();
               var1.thePlayer.playSound(S.d("7d91IAGTR0S1uZU/YHUd7DHUFnA=", -1160773243), 1.0F, 0.5F);
            }
         }
      }
   }

   private static File file() {
      return new File(
         new File(Minecraft.getMinecraft().mcDataDir, S.d("FC8zGamQGrTwBA==", 695131611)),
         S.d("LT+ZgMeGaW8DhcXvmCDsA/Q9KN4edO+13qHYyfgvJmZvuJkyFpUPBXYpNuQSHLgx", 580204610)
      );
   }

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         File var1 = file();
         if (var1.exists()) {
            try (FileReader var2 = new FileReader(var1)) {
               JsonObject var4 = new JsonParser().parse(var2).getAsJsonObject();

               for (JsonElement var7 : var4.has(S.d("04sDHVw7QD90TozxGDw=", 1687506058)) && var4.get(S.d("YsT8YjfANsDO5ogVgj0=", -18240463)).isJsonArray()
                  ? var4.getAsJsonArray(S.d("wawqxXjfLD1vT1H3DqI=", -811247637))
                  : new JsonArray()) {
                  JsonObject var8 = var7.getAsJsonObject();
                  UUID var9 = UUID.fromString(var8.get(S.d("ejLLcaJM9nA=", -1845562419)).getAsString());
                  Recovered_27.Cheater var10 = new Recovered_27.Cheater(
                     var9, var8.has(S.d("G1QpWqpliYg=", 1229581157)) ? var8.get(S.d("+KAij0tug+E=", -1451688451)).getAsString() : ""
                  );
                  if (var8.has(S.d("nMz6Zs89VJpM1I7y", -1734653337))) {
                     var10.reason = var8.get(S.d("/CPfaTROI5DxPpAv", 2093205257)).getAsString();
                  }

                  if (var8.has(S.d("vL4fXcyjmI5u3Q==", 1855625073)) && var8.get(S.d("0Kk61pYcwQOgBw==", -1429730723)).isJsonObject()) {
                     for (Entry var12 : var8.getAsJsonObject(S.d("70nNdau5E2ragQ==", 1760478761)).entrySet()) {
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

         for (Recovered_27.Cheater var6 : this.cheaters.values()) {
            JsonObject var7 = new JsonObject();
            var7.addProperty(S.d("e5HsSoLMHrI=", -1915367417), var6.uuid.toString());
            var7.addProperty(S.d("9BTshDhzouc=", 696537376), var6.name);
            if (var6.reason != null) {
               var7.addProperty(S.d("OUXBPGeJdyVOhr5R", 2140885776), var6.reason);
            }

            JsonObject var8 = new JsonObject();

            for (Entry var10 : var6.flags.entrySet()) {
               var8.addProperty((String)var10.getKey(), (Number)var10.getValue());
            }

            var7.add(S.d("DJeu/alaNJYYAw==", -927666825), var8);
            var4.add(var7);
         }

         var3.add(S.d("utuKJQDar3d6P3U9W7g=", -1778047447), var4);

         try (FileWriter var22 = new FileWriter(var1)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(var3, var22);
         } catch (Exception var21) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.popupName != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         long var3 = System.currentTimeMillis() - this.popupAt;
         if (var3 > 5000L) {
            this.popupName = null;
         } else {
            FontRenderer var5 = font();
            int[] var6 = size(var5, this.popupName, this.popupFlags);
            float var7 = this.hudScale();
            int var8 = Math.round(var6[0] * var7);
            int var9 = Math.round(var6[1] * var7);
            int[] var10 = this.placeBox(var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), var8, var9);
            float var11 = var3 < 300L ? (float)var3 / 300.0F : (var3 > 4700L ? (float)(5000L - var3) / 300.0F : 1.0F);
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
            int var13 = Math.round(-var9 + (var10[1] + var9) * var12);
            GlStateManager.pushMatrix();
            GlStateManager.translate(var10[0], var13, 0.0F);
            GlStateManager.scale(var7, var7, 1.0F);
            drawPopup(var5, 0, 0, var6[0], var6[1], this.popupName, this.popupFlags, 1.0F);
            GlStateManager.popMatrix();
         }
      }
   }

   private static FontRenderer font() {
      return Snowy.instance.getGuiConfig().noticeFont();
   }

   private static int[] size(FontRenderer var0, String var1, String var2) {
      String var3 = S.d("HF+DxGMCnyLPcfd6cwjhugTaoVX4FP1/0KBAkrTGFIVPhpFjuLOChQ==", 167795087);
      int var4 = Math.max(var0.getStringWidth(var3), Math.max(var0.getStringWidth(var1), var0.getStringWidth(var2)));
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
               .drawGlow(S.d("a+4+M93RyOQUh1RwQGjGQkEvA5ASuxggkXjqJlfX2kw2IGIgK0sF7w==", -1013465539), var1 + 9, var2 + 4, -1275068416 | var8 & 16777215);
         }

         var0.drawStringWithShadow(S.d("6ODrhhb+gC3Mj/T2IuCzolhBpO/ojzCS7pRFl73PMcX4AbZjsoVUig==", -180872875), var1 + 9, var2 + 4, var8);
         var0.drawStringWithShadow(var5, var1 + 9, var2 + 15, Theme.text());
         var0.drawStringWithShadow(var6, var1 + 9, var2 + 26, Theme.textDim());
      } else {
         Gui.drawRect(var1, var2, var1 + var3, var2 + var4, Theme.window());
         Gradient.rect(var1, var2, var1 + var3, var2 + var4, var9, 34);
         Gradient.rect(var1, var2, var1 + 2, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         Gradient.rect(var1 + 2, var2 + var4 - 1, var1 + var3, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         var0.drawStringWithShadow(S.d("8ijUvF3NW7Jl2pNB+91voBVcNyE2J7QdtcPXPx5jmCjABParFxUUew==", 820983525), var1 + 7, var2 + 4, var8);
         var0.drawStringWithShadow(var5, var1 + 7, var2 + 15, Theme.text());
         var0.drawStringWithShadow(var6, var1 + 7, var2 + 26, Theme.textDim());
      }
   }

   public void samplePopup() {
      this.popupName = S.d("qDI9Ck327gPKaA==", -1627993606);
      this.popupFlags = S.d("RlAVY/h6HLKdr0CYaQPdrqGSWJYF27njwXTMLe4z5F1kZr1frNHKbt9F91/31j2ccJw=", -896578856);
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
      return size(font(), S.d("g3zRfyEC5dkP6Q==", 350388244), S.d("TxOMg4/i60mB1qLFKbrAO58wwLrNnzzzbA3j2JiIKIZBWrywhUvKGd1qLUVHg1GVc0I=", -1711232312));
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
         S.d("V4JY80aXlX8yEg==", 1937682033),
         S.d("35E31nhttu7KZLl0RH/IU2ChCMC3arMieB1tXqf6Ac3Ns0sQqEVnwhKsQQO+tBUusTA=", -1027987638),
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
            var1.append(var1.length() == 0 ? "" : S.d("4x0Jig==", -2117574797))
               .append((String)var3.getKey())
               .append(S.d("Z71lMg==", -1257889900))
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
