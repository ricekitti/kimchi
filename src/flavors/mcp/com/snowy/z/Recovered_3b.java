package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Property;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.network.NetworkPlayerInfo;

public final class Recovered_3b {
   private static final Map<String, Integer> TEAM_ORDER = new HashMap<>();
   private final Recovered_35 config;
   private final Map<String, Map<String, Object>> overlayPlayers = new ConcurrentHashMap<>();
   private final Map<String, Map<String, Object>> statsCache = new ConcurrentHashMap<>();
   private final Map<String, String> ignoredPlayers = new HashMap<>();
   private final Set<String> safelist = ConcurrentHashMap.newKeySet();
   private final List<String> currentPlayers = new ArrayList<>();
   private final List<Recovered_37> columns = new ArrayList<>();
   private final List<String> tags = Recovered_3c.TAGS;
   private final Map<String, List<Object[]>> playerEncounters = new HashMap<>();
   private final Map<String, String> teams = new HashMap<>();
   private final Map<String, Boolean> apiPlayers = new HashMap<>();
   private String currentLobby = "";
   private int lobbyEpoch = 0;
   private boolean dowho = true;
   private boolean didwho = false;
   private boolean ascending = false;
   private boolean showYourself = false;
   private boolean hideTeammate = false;
   private boolean showTeamPrefix = false;
   private boolean showRank = false;
   private boolean lastRank;
   private boolean lastTeam;
   private boolean lastTeamPrefix;
   private boolean showTeamColors = false;
   private boolean showHeads = false;
   private final Property shown;
   private boolean processingNetworkPlayers = false;
   private String sortBy = S.d("9JBt8BKboQKQVLDn8RUzAnTz", 1953732143);
   private int status = 0;
   private int overlayTicks = 5;
   private float fontHeight;
   private float offsetY = 3.0F;
   private float lineHeight;
   private float textScale = 1.0F;
   private float headsSize;
   private float endX;
   private float endY;
   private String hypixelKey;
   private String urchinKey;
   private String seraphKey;
   private String auroraKey;
   private long lastRequestTime = 0L;
   private static final long REQUEST_INTERVAL = 1000L;
   private static final String LOCAL_QUEUE_URL = S.d("GYhcG9fFAvT0buJGSq1JiLUE25HrTVkLM4gbqFXQemKRCHbEEdM7FeSC/dWEnWeHNhdXVVT0", -2089275123);
   private final Comparator<String> comparator = this::compareUuids;
   private static Recovered_3b instance;
   private boolean firstEnable = false;
   private boolean announcedKeys = false;
   private boolean keysLoaded;
   private final Map<String, String> realToRow = new ConcurrentHashMap<>();
   private static final String TEAM_LETTERS = S.d("gjAjMgodUK2QHz/Zyqaxuw==", 681816797);
   private String parsedLobby = "";
   private String pendingLobby = "";
   private int pendingLobbyTicks;
   private int statusMisses;
   private static final int SETTLE_TICKS = 20;
   private boolean replayLatched;

   public Recovered_3b(Recovered_35 var1) {
      instance = this;
      this.config = var1;
      this.shown = var1.shownProp();
      this.initColumns();
      this.reloadKeysFromConfig();
      this.loadSafelist();
   }

   public static String tabStats(UUID var0) {
      Recovered_3b var1 = instance;
      if (var1 != null && var0 != null && Recovered_44.active()) {
         Map var2 = var1.overlayPlayers.get(var0.toString().replace(S.d("F2A=", -2141821253), ""));
         if (var2 == null) {
            return null;
         }

         StringBuilder var3 = new StringBuilder();
         Object var4 = var2.get(S.d("tYsMeQVXkqE=", 784047208));
         Object var5 = var2.get(S.d("2eLIOobRBt0=", 1322909894));
         if (Recovered_44.showStar() && var4 != null && !var4.toString().isEmpty()) {
            var3.append(' ').append(var4);
         }

         if (Recovered_44.showFkdr() && var5 != null && !var5.toString().isEmpty()) {
            var3.append(' ').append(var5);
         }

         if (Recovered_44.showTags()) {
            for (String var7 : var1.tags) {
               Object var8 = var2.get(var7);
               if (var8 != null && !var8.toString().isEmpty()) {
                  var3.append(' ').append(var8);
               }
            }
         }

         return var3.length() == 0 ? null : var3.toString();
      } else {
         return null;
      }
   }

   private void initColumns() {
      FontRenderer var1 = Minecraft.getMinecraft().fontRendererObj;

      for (Recovered_3c.ColumnDef var3 : Recovered_3c.COLUMNS) {
         float var4 = var1 != null ? var1.getStringWidth(var3.header) : var3.header.length() * 6;
         this.columns.add(new Recovered_37(var3.display, var3.header, var3.key, var4));
      }
   }

   public void onEnable() {
      if (!this.firstEnable) {
         this.firstEnable = true;
         this.reloadKeysFromConfig();
      }

      this.overlayTicks = 5;
      this.defaultSettings();
      this.updateStatus();
      this.doColumns(false);
   }

   private void announceMissingKeys() {
      if (this.urchinKey == null || this.urchinKey.isEmpty()) {
         Recovered_36.print(
            S.d(
               "J3YuwD7QvfB7RqsSmcj8ZZh0UbA7CQpqv/9dIfajGqmaJK5L/cA7QHovfgWC5LXT61wb2jVwm9PHZRBNhffi3gZXXyyPeB675AGGWkKTI2u1VKCa8LPTN2srCwQ3jLkQ48Y8fIlH4LWTTCIMipg=",
               -497515557
            )
         );
      }

      if ((this.hypixelKey == null || this.hypixelKey.isEmpty()) && !this.config.isKeylessMode()) {
         Recovered_36.print(
            S.d(
               "ljEzuz20Gosh28rh3lg+uaa8izRozCMddir/lmWrApntxyIsZmoArANeQxF6kS2R1scRF7ZlsLWSkeJzuKQiUUu6TdiUxsbxQJb6VC1fgx+YuuuEmGG4hNdhKomTa8IP2ESfN7jGQ338FirEdmhelrpVeGofdiB7D/PPKamS+uHXc3YuMT9pgw8nO0sgBSluI88GURgNCKi6TbtwRAwO6OINbjc1l9x/t/dBpdjw+0FdySBBtWbIzJA5I7kj5Rvn8ic=",
               647434442
            )
         );
      }

      if (this.seraphKey == null || this.seraphKey.isEmpty()) {
         Recovered_36.print(
            S.d(
               "CteFuLBnCbLucpa77YlDSrzpJKkA095C0qIy6gs4hDa2prdPqipl17qlFzZV0s83kB3FyUewMovBELahRR6E8VAlYplnoBM0GHH1C1W18MqzDBLS1ortOVW/TlMEIFvRVkODTJZtbiWZwSDGQ4s=",
               168221636
            )
         );
      }

      if (this.auroraKey == null || this.auroraKey.isEmpty()) {
         Recovered_36.print(
            S.d(
               "myRb0ezrYB/yCC3nZikkOuTUDnNxtxz5QZxDnz0MceCpQwoflBkHl49yg06qIxTeoCM0e15cq5RjHkcG/wDPnwEzuIT66LSRcGlO1fb7Pd3kPehMpIr/R8La2i1SWS6GK1jO94fCo9SayVAwKQQ=",
               55635710
            )
         );
      }
   }

   public void reloadKeysFromConfig() {
      String var1 = this.hypixelKey;
      this.hypixelKey = this.config.getHypixelKey();
      if (this.keysLoaded) {
         this.onHypixelKeyChanged(var1, this.hypixelKey);
      }

      this.keysLoaded = true;
      this.urchinKey = this.config.getUrchinKey();
      this.seraphKey = this.config.getSeraphKey();
      this.auroraKey = this.config.getAuroraKey();
   }

   private void defaultSettings() {
      this.showHeads = this.config.isColumnEnabled(S.d("P2AuwZQg1Qoc+/dKuw+m2hfh8UylwIPT", -231377653));
      this.showYourself = this.config.isShowYourself();
      this.hideTeammate = this.config.isHideTeammate();
      this.showTeamPrefix = this.config.isTeamPrefix();
      this.showRank = this.config.isShowRanks();
      this.showTeamColors = this.config.isTeams();
      boolean var1 = this.config.isSortAscending();
      if (this.overlayPlayers.size() > 1 && var1 != this.ascending) {
         this.ascending = var1;
         this.sortOverlay();
      }

      this.ascending = var1;
      String var2 = this.config.getSortByKey();
      if (this.overlayPlayers.size() > 1 && !var2.equals(this.sortBy)) {
         this.sortBy = var2;
         this.sortOverlay();
      }

      this.sortBy = var2;
      FontRenderer var3 = Minecraft.getMinecraft().fontRendererObj;
      int var4 = var3 != null ? var3.FONT_HEIGHT : 9;
      this.textScale = this.config.getFontSize() / var4;
      this.fontHeight = var4 * this.textScale;
      this.headsSize = (var4 - 1.0F * this.textScale) * this.textScale;
      this.offsetY = 3.0F * this.textScale;
      this.lineHeight = this.fontHeight + this.offsetY;
      if (this.showRank != this.lastRank || this.showTeamColors != this.lastTeam || this.showTeamPrefix != this.lastTeamPrefix) {
         this.doColumns(false);
      }

      this.lastRank = this.showRank;
      this.lastTeam = this.showTeamColors;
      this.lastTeamPrefix = this.showTeamPrefix;
   }

   public void onPlayerAdd(String var1) {
      int var2 = this.getLobbyEpoch();
      this.handlePlayerStats(var1, var2);
      this.handlePlayerBlacklist(var1);
      Recovered_2x.handleRecentGames(this.hypixelKey, var1, var2, this);
      Map var3 = this.overlayPlayers.get(var1);
      String var4 = var3 != null ? String.valueOf(var3.get(S.d("rxwGaIVnbglTE4/AYCJq8Q==", 1125576035))) : "";
      Recovered_31.handleUrchin(this.urchinKey, var1, var4, var2, this);
      Recovered_31.handleUrchinMonthly(this.urchinKey, var1, var4, var2, this);
      Recovered_31.handleUrchinDaily(this.urchinKey, var1, var4, var2, this);
      this.handleClient(var1);
      Recovered_2z.handleSeraph(this.seraphKey, var1, var2, this);
      Recovered_2u.handleAurora(this.auroraKey, var1, var2, this);
   }

   public void onManualPlayerAdd(String var1) {
      this.statsCache.remove(var1);
      this.onPlayerAdd(var1);
   }

   private void handlePlayerStats(String var1, int var2) {
      Recovered_2x.handlePlayerStats(this.hypixelKey, var1, var2, this);
   }

   private void handlePlayerBlacklist(String var1) {
   }

   private void handleClient(String var1) {
   }

   public void onWorldJoin() {
      this.dowho = true;
      this.didwho = false;
      this.overlayTicks = 0;
      this.currentLobby = "";
      this.pendingLobbyTicks = 0;
      this.clearMaps();
   }

   public Map<String, Map<String, Object>> getOverlayPlayers() {
      return this.overlayPlayers;
   }

   private void onHypixelKeyChanged(String var1, String var2) {
      if (var2 != null && !var2.trim().isEmpty() && !var2.equals(var1) && this.config.isKeylessMode()) {
         this.config.setKeylessMode(false);
         this.config.save();
         Recovered_36.print(
            S.d(
               "cL4VcVVFVqEfqIWnU8HMQT+UnMOIuBjFmMe+GITK0AkaP1WFf7PGovh/mKDe/4os9HnSQc5XjoElsCwrv+NIINvXSMTNMQVUYz51kg9xpwweB+FohDLOt8i9tPXJ4pkxfhvesbSIhWmnUyQkFV26hG6doLeVNMYUNa1jo/0nVW3igfdgmzbu1oQURvfamrDhzfxlzQo2n4LFDn7K",
               1757426054
            )
         );
      }
   }

   public static String withRealName(String var0, Map<String, Object> var1) {
      Object var2 = var1.get(S.d("w9+6uUBq8xpVwp5adl+MmQ==", -747824805));
      return var2 == null ? var0 : var0 + '§' + S.d("3bAvCkwZ", 628344062) + var2 + '§' + S.d("lx2KTA==", 1433385151);
   }

   public boolean isKeylessMode() {
      if (this.config.isKeylessMode()) {
         return true;
      }

      String var1 = this.config.getHypixelKey();
      return var1 == null || var1.trim().isEmpty();
   }

   public synchronized void enableKeylessAfter403() {
      if (!this.config.isKeylessMode()) {
         this.config.setKeylessMode(true);
         Minecraft.getMinecraft().addScheduledTask(this.config::save);
         if (this.isOverlayVisible()) {
            Recovered_36.print(
               S.d(
                  "DYGNOkLHiqA14MP79yvbuJHaK8Y7aopybPvMpcuEJZZqbAOS7hFkSQvSDhP6SiBDMYGTLI3W+6e9TlxzcrQPECv24uK5CFtx6nkBGCUfao8kgN/RzVgh7vbvYEejlw9WBvfkwiAO1YHIu3hGb0LH/j3B8SbbZ/9I+X7u5rheCRXd1hkhrVDucHh55z7ZduBUdDNZsoTZ4nUiIuC/6CYJ7/ZgIl+vKKllvJzQKCBB4GY94u+Vyo8RYZ7+d3lMcRV5j8qC5BX2aVdV1HfmE6p8IiCBQEIMhSKbHHPGi6/k8p8gztNDX7tNAxcVaKz59cjCNpi9UnpmJcYIb0piZ2JbVK0g1+jMjNSH5ggH4Is0lvNDoXQcA6LHjpk0wzM9VfFX",
                  1632501434
               )
            );
         }
      }
   }

   public Map<String, Map<String, Object>> getStatsCache() {
      return this.statsCache;
   }

   public List<Recovered_37> getColumns() {
      return this.columns;
   }

   public List<String> getCurrentPlayersLock() {
      return this.currentPlayers;
   }

   public Map<String, String> getTeams() {
      return this.teams;
   }

   public int getWinstreakMode() {
      return this.config.getWinstreakModeIndex();
   }

   public boolean isShowTeamColors() {
      return this.showTeamColors;
   }

   public boolean isShowTeamPrefix() {
      return this.showTeamPrefix;
   }

   public boolean isShowRank() {
      return this.showRank;
   }

   public int getStatus() {
      return this.status;
   }

   public boolean isOverlayVisible() {
      return this.shown.getBoolean();
   }

   public void toggleOverlayVisible() {
      this.shown.set(!this.shown.getBoolean());
      this.config.save();
   }

   public int getOverlayTicks() {
      return this.overlayTicks;
   }

   public int getBackground() {
      return this.config.getBackgroundColor();
   }

   public int getColumnTitleColor() {
      return this.config.getHeaderColor();
   }

   public int[] getBorderStops() {
      return this.config.getBorderStops();
   }

   public int[] getHeaderStops() {
      return this.config.getHeaderStops();
   }

   public int getBorderColor() {
      return this.config.getBorderColor();
   }

   public float getBorderWidth() {
      return this.config.getBorderWidth();
   }

   public Recovered_35 getConfig() {
      return this.config;
   }

   public float getFontHeight() {
      return this.fontHeight;
   }

   public float getOffsetY() {
      return this.offsetY;
   }

   public float getLineHeight() {
      return this.lineHeight;
   }

   public float getTextScale() {
      return this.textScale;
   }

   public float getHeadsSize() {
      return this.headsSize;
   }

   public float getEndX() {
      return this.endX;
   }

   public float getEndY() {
      return this.endY;
   }

   public float getOverlayX() {
      return this.config.getOverlayX();
   }

   public float getOverlayY() {
      return this.config.getOverlayY();
   }

   public float getCornerRadius() {
      return this.config.getCornerRadius();
   }

   public List<String> getTags() {
      return this.tags;
   }

   public boolean isInOverlay(String var1) {
      return this.overlayPlayers.containsKey(this.rowOf(var1));
   }

   public String rowOf(String var1) {
      String var2 = this.realToRow.get(var1);
      return var2 != null ? var2 : var1;
   }

   public Map<String, Object> getPlayerData(String var1) {
      return this.overlayPlayers.get(this.rowOf(var1));
   }

   public void linkReal(String var1, String var2) {
      this.realToRow.put(var1, var2);
   }

   public void undoDenick(String var1, String var2) {
      if (var2.equals(this.realToRow.get(var1))) {
         this.realToRow.remove(var1);
      }

      Map var3 = this.overlayPlayers.get(var2);
      if (var3 != null) {
         var3.remove(S.d("6BiGD1bm10pCNl80lzawYw==", -1149213288));
         var3.put(S.d("H9A5MgVcskog/E7q", -1404615795), true);
         Object var4 = var3.get(S.d("lGAHeDeyx24yY5U2LmIT9Q==", -789085225));
         if (var4 != null) {
            var3.put(S.d("1bL9x4UALsGWGVLJ", 505836488), Recovered_3j.color(S.d("QTnU3Q==", 8584907) + var4));
         }

         var3.put(
            S.d("W8WJHBaPrRbC5RPqZfg9i1OlLhM=", 2058444157),
            S.d(
               "EdFcDrHV5Icqiewc2MOnE/zGuilBAn7PsT1VAs9W0/nGeq2WuzEvVXFk8uWmk+COrGPj28SSbpLLg2i1P1J6FPb2GP2eQbyQCUsNz0lDaqgoEhKxBhE69AhtQVggLZvA1g+mKUVnLL3Dmk9uSdqu1oTOX/5lyGRuZ4fo7EK72BElhAIsMKgTYkxWw/hLtuc+8xJVsDc5GvsFW7VaCbBVjJx0",
               -356231129
            )
         );
         this.doColumns(false);
         this.sortOverlay();
      }
   }

   public void onDenicked(String var1, String var2, String var3, int var4) {
      this.linkReal(var1, var3);
      if (!this.hasChangedEpoch(var4) && this.isInOverlay(var3)) {
         this.handlePlayerBlacklist(var1);
         Recovered_2x.handleRecentGames(this.hypixelKey, var1, var4, this);
         Recovered_31.handleUrchin(this.urchinKey, var1, var2, var4, this);
         Recovered_31.handleUrchinMonthly(this.urchinKey, var1, var2, var4, this);
         Recovered_31.handleUrchinDaily(this.urchinKey, var1, var2, var4, this);
         this.handleClient(var1);
         Recovered_2z.handleSeraph(this.seraphKey, var1, var4, this);
         Recovered_2u.handleAurora(this.auroraKey, var1, var4, this);
      }
   }

   public String getLobbyId() {
      return this.currentLobby;
   }

   public int getLobbyEpoch() {
      return this.lobbyEpoch;
   }

   public boolean hasChangedEpoch(int var1) {
      return var1 != this.lobbyEpoch;
   }

   private String parseTeamColor(String var1) {
      if (var1.contains(S.d("w6e9QA==", -886152471))) {
         return S.d("Mjo=", 225913033);
      } else if (var1.contains(S.d("1qFpUA==", -736233964))) {
         return S.d("5FA=", -480259149);
      } else if (var1.contains(S.d("mD/SKw==", -1592900137))) {
         return S.d("ta0=", 61629897);
      } else if (var1.contains(S.d("aqOpNg==", -151271954))) {
         return S.d("Yuc=", 1061814606);
      } else if (var1.contains(S.d("Tphynw==", -639276349))) {
         return S.d("pQA=", -295906745);
      } else if (var1.contains(S.d("yoIbbA==", -444902640))) {
         return S.d("/cw=", -577048295);
      } else if (var1.contains(S.d("kLeCQw==", -1798407028))) {
         return S.d("8dI=", 1550441258);
      } else {
         return var1.contains(S.d("VsxA0A==", -2017667523)) ? S.d("ZiQ=", 50779466) : "";
      }
   }

   private String getSelfTeam() {
      String var1 = Recovered_36.getPlayerUuidNoDashes();

      for (NetworkPlayerInfo var3 : Recovered_3s.getNetworkPlayers()) {
         if (Recovered_3s.getUuid(var3).replace(S.d("OKc=", -1255679443), "").equals(var1)) {
            return this.parseTeamColor(Recovered_3s.getDisplayName(var3));
         }
      }

      return "";
   }

   private String getTeamForUsername(String var1) {
      for (NetworkPlayerInfo var3 : Recovered_3s.getNetworkPlayers()) {
         if (Recovered_3s.getName(var3).equalsIgnoreCase(var1)) {
            return this.parseTeamColor(Recovered_3s.getDisplayName(var3));
         }
      }

      return "";
   }

   private boolean isHiddenTeammate(String var1) {
      if (this.hideTeammate && this.status == 3) {
         String var2 = this.getSelfTeam();
         if (var2.isEmpty()) {
            return false;
         }

         String var3 = this.getTeamForUsername(var1);
         return !var3.isEmpty() && var3.equals(var2);
      } else {
         return false;
      }
   }

   private boolean isBot(NetworkPlayerInfo var1) {
      String var2 = Recovered_3s.getUuid(var1);
      if (Recovered_3s.getPing(var1) < 0) {
         return true;
      } else if (Recovered_3s.getName(var1).length() < 2) {
         return true;
      } else if (var2.charAt(14) != '4' && var2.charAt(14) != '1') {
         return true;
      } else {
         String var3 = Recovered_3s.getDisplayName(var1);
         if (this.overlayTicks < 80 && var3.startsWith(S.d("j1HIcg==", -1481919960)) && !var3.contains(S.d("ubs=", 1868997000))) {
            return true;
         } else {
            return !this.showYourself && var2.equals(Minecraft.getMinecraft().thePlayer.getUniqueID().toString())
               ? true
               : this.status == 3 && !var3.contains(S.d("SAQ=", -1451186386));
         }
      }
   }

   private void addPlaceholderStats(String var1, String var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      for (Recovered_37 var6 : this.columns) {
         if (var6.enabled) {
            String var7 = var6.key;
            if (!var7.equals(S.d("Ihlk/HJ3++s=", -2100989578))) {
               if (var7.equals(S.d("J1sW+Ro8mJVjeGwt", -1432804247))) {
                  if (var3) {
                     var4.put(var7, Recovered_3j.color(S.d("XfNGJA==", 304274474)) + var2);
                  }
               } else if (var7.equals(S.d("BW95e1Tuznf4sNRrxZRjlgkXSJ4=", 1576245360))) {
                  if (this.showHeads) {
                     var4.put(
                        S.d("SlfJPVBcHebE/J9dFxKN/7CThgo=", 274272510),
                        S.d("0G9Y0qEzJNHz3rWDOwlN79j9vCgNB+zJuKqxlrGSdHocnnu9SM8WHXbJWFdv5ZxH8t9T6IjxrooDZg==", 960739178)
                           + var1
                           + S.d("ymSDP3CAiweF1ICjnaAwV6KFZ24i0m7sA6ubIZCq6Ym+0B5bztAfmg==", 689743765)
                     );
                  }
               } else if (var7.equals(S.d("59fAFIkBJVQbEMXZ", -565455717))) {
                  var4.put(var7, "");
               } else {
                  var4.put(var7, S.d("q0hHvgNo", 1085891927));
               }
            }
         }
      }

      var4.put(S.d("iHwEjqRebe00KlUSVe4J+zIg", -1409404892), (int)(Recovered_36.time() / 1000L) * -1);
      if (var3) {
         this.overlayPlayers.put(var1, var4);
      } else {
         this.addToOverlay(var1, var4);
      }
   }

   public void addToOverlay(String var1, Map<String, Object> var2) {
      var1 = this.rowOf(var1);

      try {
         Map var3 = this.overlayPlayers.get(var1);
         if (var3 == null) {
            return;
         }

         var3.putAll(var2);
         this.overlayPlayers.put(var1, var3);
         this.doColumns(false);
         this.sortOverlay();
      } catch (Exception var4) {
         Recovered_36.log(S.d("Xv/gMZtb90bSgv0aPJ+sNiNfaiq/NLqq3gEgb2Rm9/V7zuqyMZ/jJ7rcDKxIDg==", 612499912) + var4);
         if (this.isOverlayVisible()) {
            Recovered_36.print(
               S.d(
                  "s6a7eUxuHBKY/5NQSnxpvC/pxw8A9tKmhJ88Wa+sNVMyhR5gbnfAipZjoQNt6LQ2r6lCEdefbhfZ88F/NLUeRYMFky+P1AkvqvSbXZkgGfoos5OcrnWPokane66SoPuLAQ3GcTlCzDK0/0oIr2VPVJLUOKu/1HKqRP+H0bNFRrmVpsKtGr46W3t2CfuCCNeT",
                  1988843228
               )
            );
         }
      }
   }

   public void sortOverlay() {
      synchronized (this.currentPlayers) {
         Collections.sort(this.currentPlayers, this.comparator);
      }
   }

   private int compareUuids(String var1, String var2) {
      try {
         Map var3 = this.overlayPlayers.get(var1);
         Map var4 = this.overlayPlayers.get(var2);
         boolean var5 = var3 != null && Boolean.TRUE.equals(var3.get(S.d("jVoSXFnbWmy7zrdU", 696194435)));
         boolean var6 = var4 != null && Boolean.TRUE.equals(var4.get(S.d("aRsbfT3+9KEoBEe7", -691935124)));
         if (this.sortBy.equals(S.d("np1eN/Tl0RyiOB9lqEXg7Lvj", -57607963))) {
            return this.compareByTeams(var3, var4, var5, var6);
         }

         if (!this.sortBy.equals(S.d("XVhAUHJIX0ziHsELvrUnKbe5", -1003497460))) {
            if (var5 && !var6) {
               return this.ascending ? -1 : 1;
            }

            if (!var5 && var6) {
               return this.ascending ? 1 : -1;
            }
         }

         String var7 = var3 != null && var3.get(this.sortBy) != null ? var3.get(this.sortBy).toString() : S.d("+A8=", -1124945241);
         String var8 = var4 != null && var4.get(this.sortBy) != null ? var4.get(this.sortBy).toString() : S.d("z18=", 986289820);
         var7 = var7.replaceAll(S.d("wcm6pg==", -1559493632), "");
         var8 = var8.replaceAll(S.d("nRj04g==", 1207638254), "");
         boolean var9 = this.containsDigit(var7);
         boolean var10 = this.containsDigit(var8);
         if (!var9 && !var10) {
            return 0;
         }

         if (!var9) {
            return this.ascending ? 1 : -1;
         }

         if (!var10) {
            return this.ascending ? -1 : 1;
         }

         double var11 = Double.parseDouble(var7);
         double var13 = Double.parseDouble(var8);
         return this.ascending ? Double.compare(var13, var11) : Double.compare(var11, var13);
      } catch (NumberFormatException var15) {
         Recovered_36.log(
            S.d("YrKmnjxPMFl4nuCkOGKqo6kuFMLyQX0S4Y5Q+lCvrhF/70TnCqM3BGymLe+xSfeO+GbDdQ==", 1035824894) + var1 + S.d("o1WqIqRpaw0=", 1310616435) + var2
         );
         return this.ascending ? -1 : 1;
      }
   }

   private static String extractUsername(String var0) {
      String[] var1 = var0.split(S.d("2rA=", -1990552263));

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         String var3 = Recovered_3j.strip(var1[var2]);
         if (var3.length() == 1 && S.d("uHb0FNGaMInX0kSadTdB+g==", -947974988).indexOf(var3.charAt(0)) != -1) {
            return var1[var2 + 1];
         }
      }

      return var1[var1.length - 1];
   }

   private boolean containsDigit(String var1) {
      for (char var5 : var1.toCharArray()) {
         if (Character.isDigit(var5)) {
            return true;
         }
      }

      return false;
   }

   private int compareByTeams(Map<String, Object> var1, Map<String, Object> var2, boolean var3, boolean var4) {
      try {
         Object var5 = var1 != null ? var1.get(S.d("/8B3g349urqlcZGUVrJJWECK", 1601818640)) : null;
         Object var6 = var2 != null ? var2.get(S.d("tNiYG2imbSeEhEIPrzLhQflD", -1187075527)) : null;
         double var7 = this.getPlayerIndex(var1);
         double var9 = this.getPlayerIndex(var2);
         if (var5 == null || var6 == null || !var5.equals(var6)) {
            double var11 = this.calculateRawTeamTotalIndex(var5);
            double var13 = this.calculateRawTeamTotalIndex(var6);
            boolean var15 = this.teamHasNickedPlayer(var5);
            boolean var16 = this.teamHasNickedPlayer(var6);
            if (var15 == var16) {
               int var17 = Double.compare(var13, var11);
               if (var17 != 0) {
                  return var17;
               } else {
                  double var23 = this.getTeamOrderValue(var5);
                  double var19 = this.getTeamOrderValue(var6);
                  int var21 = Double.compare(var23, var19);
                  if (var21 != 0) {
                     return var21;
                  } else if (var5 != null && var6 != null) {
                     return var5.toString().compareTo(var6.toString());
                  } else if (var5 != null) {
                     return -1;
                  } else {
                     return var6 != null ? 1 : Double.compare(var9, var7);
                  }
               }
            } else {
               return var15 ? -1 : 1;
            }
         } else if (var3 && !var4) {
            return -1;
         } else {
            return !var3 && var4 ? 1 : Double.compare(var9, var7);
         }
      } catch (Exception var22) {
         Recovered_36.log(S.d("Jp6MkqJ+EmmKijew4OEGwSfluYt2g8odr8t6aJT12sINcIOiBvEWV8LE4hGNZcz5+k8=", 106445068) + var22);
         return 0;
      }
   }

   private double getPlayerIndex(Map<String, Object> var1) {
      if (var1 == null) {
         return 0.0;
      }

      Object var2 = var1.get(S.d("b3UGPSFHH0rFwCRiqZvpdnyJlPY=", 1977853896));
      if (var2 == null) {
         return 0.0;
      }

      try {
         return Double.parseDouble(var2.toString());
      } catch (NumberFormatException var4) {
         return 0.0;
      }
   }

   private double calculateRawTeamTotalIndex(Object var1) {
      if (var1 == null) {
         return 0.0;
      }

      double var2 = 0.0;

      for (Map var5 : this.overlayPlayers.values()) {
         if (var5 != null) {
            Object var6 = var5.get(S.d("hN+GaeUiUXxldprXNcTyBJlw", -278867934));
            if (var6 != null && var6.equals(var1)) {
               var2 += this.getPlayerIndex(var5);
            }
         }
      }

      return var2;
   }

   private boolean teamHasNickedPlayer(Object var1) {
      if (var1 == null) {
         return false;
      }

      for (Map var3 : this.overlayPlayers.values()) {
         if (var3 != null) {
            Object var4 = var3.get(S.d("VyFMI/C9iojxxOc7Qz6KMexa", 601038630));
            if (var4 != null && var4.equals(var1) && Boolean.TRUE.equals(var3.get(S.d("RkAm/JeHyF+QEH8M", 1680201447)))) {
               return true;
            }
         }
      }

      return false;
   }

   private double getTeamOrderValue(Object var1) {
      if (var1 == null) {
         return 99.0;
      }

      try {
         return var1 instanceof Number ? ((Number)var1).doubleValue() : Double.parseDouble(var1.toString());
      } catch (Exception var3) {
         return 99.0;
      }
   }

   private int getBedwarsStatus() {
      try {
         List var1 = Recovered_3r.getScoreboardLines();
         if (var1 == null) {
            return S.d("aL3xbqSWxDIzPbiUcHY=", -1233889592).equals(Recovered_3r.getDimensionName()) ? 0 : -1;
         }

         int var2 = var1.size();
         if (var2 < 7) {
            return -1;
         }

         if (!Recovered_3j.strip((String)var1.get(0)).startsWith(S.d("8e+NPfw2CQ4cfWxT0eHHew==", -215801104))) {
            return -1;
         }

         String var3 = Recovered_3j.strip((String)var1.get(1))
               .replaceAll(S.d("Nph5J/bz3WKdrLnMcTzaYKfJ5ToWksQW", -119859196), "")
               .split(S.d("V/uTJw==", 1467344636))[1]
            .trim();
         if (var3.charAt(var3.length() - 1) == ']') {
            var3 = var3.split(S.d("NsQ=", -673226287))[0];
         }

         this.parsedLobby = var3;
         if (var3.charAt(0) == 'L') {
            return 1;
         } else if (Recovered_3j.strip((String)var1.get(5)).startsWith(S.d("6m3ldjQuygo1VDha", -792358503))
            && Recovered_3j.strip((String)var1.get(6)).startsWith(S.d("7ni+a7dvoQL2iU0O9xY=", -1223900397))) {
            return 3;
         } else {
            return waitingLine(var1) != null ? 2 : -1;
         }
      } catch (Exception var4) {
         return -1;
      }
   }

   private int getBwStatus() {
      try {
         List var1 = Recovered_3r.getScoreboardLines();
         if (var1 == null) {
            return S.d("ieSGBwbVIotKhWKPiTg=", 373080).equals(Recovered_3r.getDimensionName()) ? 0 : -1;
         } else if (var1.size() < 7) {
            return -1;
         } else if (!Recovered_3j.strip((String)var1.get(0)).startsWith(S.d("tMMR6J6cCIGVxMJND9/1sQ==", -1259225089))) {
            return -1;
         } else if (Recovered_3j.strip((String)var1.get(5)).startsWith(S.d("B+niKS4nxeWYs+EG", -195911206))
            && Recovered_3j.strip((String)var1.get(6)).startsWith(S.d("4VwFesQNexPbOl0BwPc=", 1436686380))) {
            return 3;
         } else {
            return waitingLine(var1) != null ? 2 : -1;
         }
      } catch (Exception var2) {
         return -1;
      }
   }

   private static String waitingLine(List<String> var0) {
      for (String var2 : var0) {
         String var3 = Recovered_3j.strip(var2).replaceAll(S.d("MOPFjNFBp2HpiNSLfvP0zNQzFNQdZ2np", 310569524), "").trim();
         if (var3.startsWith(S.d("FW07sF6jsdN1CWBwqsw=", -885121228)) || var3.startsWith(S.d("eeahIGU0ve71458dG152dlGySt1c5w==", -1499267970))) {
            return var3;
         }
      }

      return null;
   }

   private int timeUntilStart() {
      try {
         List var1 = Recovered_3r.getScoreboardLines();
         if (var1 != null && var1.size() >= 7) {
            String var2 = waitingLine(var1);
            if (var2 == null) {
               return -1;
            }

            if (!var2.startsWith(S.d("W0tmPqReu2Pagvw7bC6E6c2XbwH560Rl", -827805656))) {
               return 20;
            }

            String[] var3 = var2.split(S.d("WXY=", -1069662325));
            String var4 = var3[var3.length - 1];
            return !var4.endsWith(S.d("5/Q=", 700851225)) ? -1 : Integer.parseInt(var4.substring(0, var4.length() - 1));
         } else {
            return -1;
         }
      } catch (Exception var5) {
         return -1;
      }
   }

   private void updateStatus() {
      this.parsedLobby = "";
      int var1 = this.getBedwarsStatus();
      if (var1 == -1 && (this.status == 2 || this.status == 3) && ++this.statusMisses < 20) {
         var1 = this.status;
      } else if (var1 != -1) {
         this.statusMisses = 0;
      }

      int var2 = this.status;
      this.status = var1;
      if (var2 == 2 && var1 == 3) {
         this.removeChatQueuePlayers();
      }

      String var3 = this.parsedLobby;
      if (var3.isEmpty() || var3.equals(this.currentLobby)) {
         this.pendingLobbyTicks = 0;
      } else if (this.currentLobby.isEmpty()) {
         this.currentLobby = var3;
      } else if (!var3.equals(this.pendingLobby)) {
         this.pendingLobby = var3;
         this.pendingLobbyTicks = 1;
      } else {
         if (++this.pendingLobbyTicks >= 20) {
            this.currentLobby = var3;
            this.pendingLobbyTicks = 0;
            this.clearMaps();
         }
      }
   }

   private void clearMaps() {
      this.lobbyEpoch++;
      this.teams.clear();
      this.overlayPlayers.clear();
      this.realToRow.clear();
      this.replayLatched = false;
      synchronized (this.currentPlayers) {
         this.currentPlayers.clear();
      }
   }

   public void doColumns(boolean var1) {
      float var2 = this.config.getOverlayX();
      float var3 = var2 + 5.0F * this.textScale;
      FontRenderer var4 = Minecraft.getMinecraft().fontRendererObj;

      for (Recovered_37 var6 : this.columns) {
         float var7 = var6.width * this.textScale;
         String var8 = var6.key;
         boolean var9;
         if (var1) {
            var9 = this.config.isColumnEnabled(var6.display);
            var6.enabled = var9;
         } else {
            var9 = var6.enabled;
         }

         if (var9) {
            synchronized (this.currentPlayers) {
               for (String var12 : this.currentPlayers) {
                  if (var12 != null) {
                     Map var13 = this.overlayPlayers.get(var12);
                     if (var13 != null) {
                        Object var14 = var13.get(var8);
                        if (var14 != null) {
                           String var26;
                           if (var8.equals(S.d("9rzi90tsTxU=", 916539157))) {
                              StringBuilder var29 = new StringBuilder();

                              for (String var18 : this.tags) {
                                 Object var19 = var13.get(var18);
                                 if (var19 != null) {
                                    var29.append(var19);
                                 }
                              }

                              var26 = var29.toString();
                           } else if (!var8.equals(S.d("iCN0iRwthQPxTl1t", 1886203522))) {
                              var26 = var14.toString();
                           } else {
                              var26 = "";
                              if (this.showTeamColors && this.status == 3) {
                                 Object var28 = this.showTeamPrefix
                                    ? var13.get(S.d("HnL9FJmiSEGRK5qpReijwFvYleWqrlZOXtM=", 2113973228))
                                    : var13.get(S.d("9SAZZE2/95VvIEgoneW11ogKNocqfaJgfFMqQmzC", -173463966));
                                 if (var28 != null) {
                                    var26 = var28.toString();
                                 }
                              } else if (this.showRank) {
                                 Object var16 = var13.get(S.d("68SQxWDEjyqO3iToQWzEQm/5/yqMn4wgQlyYaJeL9kI=", -75143965));
                                 if (var16 != null) {
                                    var26 = var16.toString();
                                 }
                              } else {
                                 Object var27 = var13.get(S.d("jA5Q2cG79VRmTlUuKCdWauk4qnYl4y3vtBrsuI6TWq/x0k2e0iKJY3VR", -2046746310));
                                 if (var27 != null) {
                                    var26 = var27.toString();
                                 }
                              }

                              if (var26.isEmpty()) {
                                 var26 = var14.toString();
                              }

                              var26 = withRealName(var26, var13);
                           }

                           float var30 = (var4 != null ? var4.getStringWidth(var26) : var26.length() * 6) * this.textScale;
                           if (var8.equals(S.d("aO+2ycspM3wj+38byLPOSGG3K58=", 711107216))) {
                              var30 = this.headsSize * this.textScale;
                           }

                           if (var30 > var7) {
                              var7 = var30;
                           }
                        }
                     }
                  }
               }
            }

            var6.maxWidth = var7;
            var6.position = var3;
            var3 += var7 + 5.0F * this.textScale;
         }
      }

      this.endX = var3;
      int var24;
      synchronized (this.currentPlayers) {
         var24 = this.currentPlayers.size();
      }

      this.endY = this.config.getOverlayY() + this.lineHeight + var24 * this.lineHeight + (var24 > 0 ? 5.0F * this.textScale : this.textScale);
   }

   private void addToPlayers(String var1) {
      synchronized (this.currentPlayers) {
         if (this.ascending) {
            if (var1.charAt(12) == '4') {
               this.currentPlayers.add(var1);
            } else {
               this.currentPlayers.add(0, var1);
            }
         } else if (var1.charAt(12) == '4') {
            this.currentPlayers.add(0, var1);
         } else {
            this.currentPlayers.add(var1);
         }

         this.doColumns(false);
      }
   }

   public void tick() {
      if (!this.firstEnable) {
         this.onEnable();
      }

      if (this.isOverlayVisible() && !this.announcedKeys) {
         this.announcedKeys = true;
         this.announceMissingKeys();
      }

      if (this.getBwStatus() == 2) {
         long var1 = Recovered_36.time();
         if (var1 - this.lastRequestTime >= 1000L) {
            Recovered_36.async(this::requestUsernamesFromApi);
            this.lastRequestTime = var1;
         }
      } else {
         this.lastRequestTime = 0L;
      }

      this.updateStatus();
      if (this.overlayTicks++ % 5 == 0) {
         this.defaultSettings();
         this.doColumns(true);
         if (this.inReplay()) {
            this.scanReplayPlayers();
         } else if (this.status > 1) {
            this.scanNetworkPlayers();
         }

         synchronized (this.currentPlayers) {
            if (this.status != 3) {
               Iterator var2 = this.currentPlayers.iterator();

               while (var2.hasNext()) {
                  String var3 = (String)var2.next();
                  if (!this.isInOverlay(var3)) {
                     var2.remove();
                     this.doColumns(false);
                  }
               }
            }

            for (String var8 : this.overlayPlayers.keySet()) {
               if (!this.currentPlayers.contains(var8)) {
                  this.currentPlayers
                     .add(var8.charAt(12) == '4' ? (this.ascending ? this.currentPlayers.size() : 0) : (this.ascending ? 0 : this.currentPlayers.size()), var8);
                  this.doColumns(false);
               }
            }
         }
      }
   }

   private void scanNetworkPlayers() {
      this.processingNetworkPlayers = true;
      HashMap var1 = new HashMap();
      int var2 = this.config.getEncountersTimeoutMinutes() * 60000;
      String var3 = Recovered_36.getPlayerUuidNoDashes();
      String var4 = this.hideTeammate ? this.getSelfTeam() : "";

      for (NetworkPlayerInfo var6 : Recovered_3s.getNetworkPlayers()) {
         long var7 = Recovered_36.time();
         String var9 = Recovered_3s.getUuid(var6).replace(S.d("660=", 155970901), "");
         String var10 = Recovered_3s.getDisplayName(var6);
         if (!this.showYourself && var9.equals(var3)) {
            this.removeFromOverlay(var9);
         } else if (!this.hideTeammate || this.status != 2) {
            String var11 = this.parseTeamColor(var10);
            int var12 = TEAM_ORDER.getOrDefault(var11, 99);
            if (!var10.startsWith(S.d("JVBkfQ==", 231625499))) {
               String var13 = Recovered_3s.getName(var6);
               if (this.ignoredPlayers.containsKey(var13.toLowerCase())) {
                  this.removeFromOverlay(var9);
               } else if (this.hideTeammate && !var4.isEmpty() && var11.equals(var4) && !var9.equals(var3)) {
                  this.removeFromOverlay(var9);
               } else {
                  var1.put(var9, true);
                  if (!this.isBot(var6)) {
                     if (this.isInOverlay(var9)) {
                        if (this.status == 3 && !this.teams.containsKey(var9) && var10.contains(S.d("DrM=", -1385923844))) {
                           this.teams.put(var9, var10);
                           HashMap var20 = new HashMap();
                           var20.put(S.d("4vH3poqWzgCflz63+sY6p0ULiiR/fP8Ajto=", -765368145), var10);
                           var20.put(S.d("GGH/Pmus8oB2YLIPnRt3hamuef8jOjDkSVNuhDQu", 128004236), extractUsername(var10));
                           var20.put(S.d("8HtosUOVbkmln5F2WwYQym9G", 1300304973), var12);
                           this.addToOverlay(var9, var20);
                        }
                     } else {
                        List var14 = var9.charAt(12) == '4'
                           ? this.playerEncounters.getOrDefault(var9, new ArrayList<>())
                           : this.playerEncounters.getOrDefault(var13, new ArrayList<>());
                        if (!var14.isEmpty()) {
                           var14.removeIf(var3x -> var7 - (Long)var3x[1] > var2);
                        }

                        if (var14.isEmpty() || !((Object[])var14.get(var14.size() - 1))[0].equals(this.getLobbyId())) {
                           var14.add(new Object[]{this.getLobbyId(), var7});
                        }

                        if (var9.charAt(12) == '4') {
                           this.playerEncounters.put(var9, var14);
                        } else {
                           this.playerEncounters.put(var13, var14);
                        }

                        String var15 = Recovered_3j.getSeenColor(var14.size());
                        ConcurrentHashMap var16 = new ConcurrentHashMap();
                        var16.put(S.d("tT65VeNqE/I=", -1362490495), var15);
                        var16.put(S.d("V1iQ94RAT1PWtjIrSUQX82GM", -1847578610), var14.size());
                        var16.put(S.d("S00Kr9iV4OobJ3cV", -915218183), var10);
                        var16.put(S.d("yhQKLwlYnZR09Z1RCX7cdw==", -1985585380), var13);
                        if (var9.charAt(12) != '4') {
                           var16.put(S.d("QE2WSzpZ9yj34ZfIusYFbYEb", 1577097781), (int)(Recovered_36.time() / 1000L) * -1);
                           var16.put(S.d("5jM7VQYhry/pJN89", -1031289124), true);
                           var16.put(S.d("7b1LCKc9qMItCcxU", 973635114), Recovered_3j.color(S.d("9Qsb/Q==", 1986528307) + var13));
                           var16.put(
                              S.d("BNvTLXlOch9AhT5VM0hsyTjgvco=", 1669367578),
                              S.d(
                                 "AhQQrvso3/CQC7AhYPHXTjiEz3N9X4LEijkcWspgwSc5MRfhq5X6BU8ppqWy6Ymsb/+gl7SifXa8e9u4C1oBistay58Q8o8kMXh/qSdxhfGPPKHHfzM8iDhmzzzfMl/lzI2kZ8+fBMtSYoX/Sl5oL4jOLKxQepy1Ryg5eCgUs9x+if+heKEYW/z8QbrDdXTfCPYfGXmqxykU6JFaoUlPCUfG",
                                 -548343617
                              )
                           );
                           this.overlayPlayers.put(var9, var16);
                           this.sortOverlay();
                           String[] var17 = Recovered_30.fromProfile(var6.getGameProfile(), var13);
                           if (var17 != null && Recovered_30.shared(var17[0], var17[1], var13, var9, this)) {
                              var17 = null;
                           }

                           if (var17 != null) {
                              Recovered_2v.handleKnown(this.hypixelKey, var9, var13, var17, S.d("0Fgrl6qBkUk=", -75039795), this.getLobbyEpoch(), this);
                           } else {
                              Recovered_2v.handleNick(this.config.getBedlifyKey(), this.hypixelKey, var9, var13, this.getLobbyEpoch(), this);
                           }
                        } else {
                           this.overlayPlayers.put(var9, var16);
                           this.addPlaceholderStats(var9, var10, false);
                           this.onPlayerAdd(var9);
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.status == 2) {
         Iterator var18 = this.overlayPlayers.entrySet().iterator();

         while (var18.hasNext()) {
            Entry var19 = (Entry)var18.next();
            if (!var1.containsKey(var19.getKey()) && !((Map)var19.getValue()).containsKey(S.d("EhiWaiS/TJsr5BdJ", -540393608))) {
               var18.remove();
               this.doColumns(false);
            }
         }
      }

      this.processingNetworkPlayers = false;
   }

   private boolean inReplay() {
      if (this.replayLatched) {
         return true;
      }

      for (NetworkPlayerInfo var2 : Recovered_3s.getNetworkPlayers()) {
         if (Recovered_3j.strip(Recovered_3s.getDisplayName(var2)).contains(S.d("43U67TnlkTfbeGCMKs++6g==", 1211635179))) {
            this.replayLatched = true;
            return true;
         }
      }

      List var3 = Recovered_3r.getScoreboardLines();
      if (var3 != null && !var3.isEmpty()) {
         String var4 = Recovered_3j.strip((String)var3.get(0)).replaceAll(S.d("OGPaBWlI8Qi01hfYvluqpBWS708Sr2DX", -1825391320), "").trim();
         if (var4.toUpperCase().startsWith(S.d("aNG+buyEQu0puyim", -1238697098))) {
            this.replayLatched = true;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void scanReplayPlayers() {
      Minecraft var1 = Minecraft.getMinecraft();

      for (NetworkPlayerInfo var3 : Recovered_3s.getNetworkPlayers()) {
         String var4 = Recovered_3s.getName(var3);
         String var5 = Recovered_3j.strip(Recovered_3s.getDisplayName(var3));
         if (var4 != null
            && var4.matches(S.d("TvG6nQNf5UIX7KDwXJHazw==", -301176702))
            && !var5.contains(S.d("UANjMDeRaInNpqA2RDfIDg==", -1272002684))
            && (var1.thePlayer == null || !var4.equalsIgnoreCase(var1.thePlayer.getName()))
            && !this.ignoredPlayers.containsKey(var4.toLowerCase())
            && !this.chatPlayerExists(var4)) {
            this.addChatPlayer(var4);
            this.doColumns(false);
         }
      }
   }

   private void removeFromOverlay(String var1) {
      if (this.isInOverlay(var1)) {
         this.overlayPlayers.remove(var1);
         synchronized (this.currentPlayers) {
            this.currentPlayers.remove(var1);
         }
      }
   }

   public void handleChat(String var1) {
      String var2 = Recovered_3j.strip(var1);
      if (var2.contains(S.d("PmnuKIL//857K1WBjUKvFyo/4ec=", 1194290926))) {
         String var3 = var2.trim().replaceAll(S.d("vYH+GIWZwXYAV4Km4N9Y+qpsOVP5ka4B0crSxbFr79AvoQ==", 4611744), "");
         int var4 = var3.indexOf(32);
         String var5 = (var4 > 0 ? var3.substring(0, var4) : var3).replaceAll(S.d("zP6uMBSs8msp8g==", -780159415), "");
         if (var5.matches(S.d("9G0asbqI6bHVwqGWixmNRQ==", 247096704))) {
            this.safelistVictim(var5);
         }
      }

      if (this.isOverlayVisible()) {
         String var7 = Recovered_3j.strip(var1);
         if (this.status == 2) {
            String var8 = S.d(
               "qiHCpz+MRjYjKZuS6MMiCeYadCFZ15UzD4+FEM0RxAVpqbXNR6gu/2FtvdC+kOX5cEmmw4cbdtQIrK14QBlxDvv8YXTUiMAB88rBWHVzhs63Tub9Kd4NA3rcPgaZg2lRQTiZl1B8K+bBF37W0DKEqA==",
               -191903462
            );
            String var9 = var7.replaceAll(S.d("H3fdiuR9uEmB063mU7GADwY8lUh6wFbUXqgQwjp15BI=", -738822927), "").trim();
            if (var9.matches(var8)) {
               String var6 = var9.replaceAll(var8, S.d("VzHtKw==", 760875548));
               if (!this.chatPlayerExists(var6)) {
                  this.addChatPlayer(var6);
               }
            }
         }

         if (var7.startsWith(S.d("ZDqFn8kMrYkaW3/09BCt4w==", 226927652)) && !this.processingNetworkPlayers) {
            this.handleOnlineList(var7);
         } else {
            if (this.sortBy.equals(S.d("NpugA4k4minVO8+aUomrX3K3", -591014656))
               && this.dowho
               && (
                  var7.endsWith(S.d("w/E=", -1961342270)) && var7.contains(S.d("INMWVzi/OG3/bbE80Qm+upSE6dI=", -1225394729))
                     || var7.startsWith(S.d("qV4PhuyNv/Ad8pQh5ZcyI3/SPTM5NOE0nKmVAjX3Nl/W3k2ogTo=", -665158021))
               )) {
               this.dowho = false;
               Recovered_36.async(() -> {
                  try {
                     Thread.sleep(500L);
                  } catch (InterruptedException var2x) {
                     Thread.currentThread().interrupt();
                  }

                  if (this.status > 1 && this.timeUntilStart() > 5) {
                     Recovered_36.chat(S.d("RUFJyqjLV14=", 1876869035));
                  }
               });
            }
         }
      }
   }

   private void removeChatQueuePlayers() {
      for (String var2 : new ArrayList<>(this.overlayPlayers.keySet())) {
         if (var2.startsWith(S.d("2zCbkLrnDIH/rdqnyaWxDeGiTItoiu/ElV5cQ1e99NknOz9dFtQqlHByE14=", 1047360910))) {
            this.removeFromOverlay(var2);
         }
      }

      this.doColumns(false);
   }

   private static File safelistFile() {
      return new File(
         new File(Minecraft.getMinecraft().mcDataDir, S.d("HkNRnkRxYOhWHQ==", 508877790)),
         S.d("YPjT4Xo7FxPJiyREaIYXWJWI25VxmJbS+Swv7Cbr/+R7cw1mt/5HIw==", -934252204)
      );
   }

   private void loadSafelist() {
      try {
         File var1 = safelistFile();
         if (var1.isFile()) {
            for (String var3 : Files.readAllLines(var1.toPath())) {
               String var4 = var3.trim().toLowerCase();
               if (!var4.isEmpty()) {
                  this.safelist.add(var4);
               }
            }
         }
      } catch (Exception var5) {
      }
   }

   private void saveSafelist() {
      try {
         File var1 = safelistFile();
         File var2 = var1.getParentFile();
         if (var2 != null && !var2.isDirectory()) {
            var2.mkdirs();
         }

         Files.write(var1.toPath(), new ArrayList<>(this.safelist));
      } catch (Exception var3) {
      }
   }

   public static boolean isSafelisted(String var0) {
      Recovered_3b var1 = instance;
      if (var1 != null && var0 != null) {
         String var2 = var0.toLowerCase();
         if (!var1.safelist.contains(var2)) {
            return false;
         } else if (Recovered_27.isCheater(var0)) {
            var1.safelist.remove(var2);
            var1.saveSafelist();
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private void safelistVictim(String var1) {
      if (var1 != null && !var1.isEmpty() && !Recovered_27.isCheater(var1)) {
         if (this.safelist.add(var1.toLowerCase())) {
            this.saveSafelist();
         }
      }
   }

   public boolean addToSafelist(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         var1 = var1.trim();
         if (Recovered_27.isCheater(var1)) {
            return false;
         }

         if (this.safelist.add(var1.toLowerCase())) {
            this.saveSafelist();
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean chatPlayerExists(String var1) {
      for (Map var3 : this.overlayPlayers.values()) {
         Object var4 = var3.get(S.d("rbqixz2C45Og/W2VlKnCpQ==", 949268673));
         if (var4 instanceof String && var4.equals(var1)) {
            return true;
         }

         Object var5 = var3.get(S.d("i3+yUF3B1rfXhNg3", -277718040));
         if (var5 instanceof String) {
            String var6 = extractUsername(Recovered_3j.strip((String)var5));
            if (var6.equals(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private void addChatPlayer(String var1) {
      String var2 = String.format(S.d("bxwWvYAuUqaltFRC7X7g91as18EfAUJJ3ig3nWMmC2UMuJMHTnMyeZmM/2CeYpmPqHIciiLu", -1317589368), Math.abs(var1.hashCode()));
      ConcurrentHashMap var3 = new ConcurrentHashMap();
      var3.put(S.d("Fm4KbBh7Lm4=", -592973023), Recovered_3j.getSeenColor(1));
      var3.put(S.d("Icrxm6TS0UUhinFtQT3j0Ytr", 1997206788), 1);
      var3.put(S.d("0DXPau4ikSLjK8Ya", -2067254989), Recovered_3j.color(S.d("MskgCg==", 1507498690) + var1));
      var3.put(S.d("NuNnpogzamNQ/gXH6Pobhg==", -869801869), var1);
      var3.put(S.d("6eX+jtKa1fLVOmfGc8EEBqOo", -1752308216), (int)(Recovered_36.time() / 1000L) * -1);
      var3.put(
         S.d("mGMXIIgBOxuVuRikVZF2Hrgixz8=", 161155504),
         S.d(
            "AVeoZT4A0foUfhxB6hf5bRbxoOCgBSu3ApF4R9M36Ezyzj7KnQLzjrA42eF+gjj/KJ0FCrDNnKXeNH16EFvwNM/QPjbwYlKXF3CzDbuy+7duDyx6hdC1LuwiMt8jZfUIT6nQHyNXee82P69425f7G+FWxgL7mERNlz36Trbe+9w1xjwjCvm2wIvhAtOg8VNdBJV5sauO1BzuZ2zW8hLIg5XY",
            333431244
         )
      );
      var3.put(S.d("1XI3ch05VAcNWhTQprwKhw==", 180783195), true);
      var3.put(S.d("8xKu8LHIIDGbeUoS", 957197419), true);
      this.overlayPlayers.put(var2, var3);
      Recovered_36.async(() -> {
         String[] var4 = Recovered_2y.convertPlayer(var1);
         String var5 = var4[0];
         if (var5 != null && !var5.isEmpty()) {
            this.overlayPlayers.remove(var2);
            String var6 = var5.replace(S.d("/D4=", 1189231017), "");
            var3.put(S.d("uTGvZTFidbY=", -2056320584), var5);
            this.overlayPlayers.put(var6, var3);
            this.onPlayerAdd(var6);
         }
      });
      this.sortOverlay();
   }

   private void handleOnlineList(String var1) {
      String[] var2 = var1.substring(8).split(S.d("QZccdw==", 933983501));
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3.put(Recovered_3j.strip(var2[var4]), var2.length - 1 - var4);
      }

      this.overlayPlayers.forEach((var1x, var2x) -> {
         Object var3x = var2x.get(S.d("fAVbTp1KdNwTc8DF", -1851245312));
         if (var3x instanceof String) {
            String var4x = extractUsername(Recovered_3j.strip((String)var3x));
            Integer var5 = (Integer)var3.get(var4x);
            if (var5 != null) {
               var2x.put(S.d("Sg6mXZM6b0kzhFvyQ7VZoePf", 1633417705), var5);
            }
         }
      });

      for (String var7 : var2) {
         String var8 = Recovered_3j.strip(var7);
         if (!this.isHiddenTeammate(var8) && !this.onlineListPlayerExists(var8)) {
            String var9 = S.d("miNG2rXM5Bcit+fbGRF4Ybw2FCnumkYk/BVs8k4WtHrrlSwmebA3B93dyxWMmE1a", 1580923371)
               + String.format(S.d("2g2MbDwyZgBVpw==", -1909776841), Math.abs(var7.hashCode()) % 1000000000000L);
            ConcurrentHashMap var10 = new ConcurrentHashMap();
            var10.put(S.d("hSjfxSFuAjs=", -1837508087), Recovered_3j.getSeenColor(1));
            var10.put(S.d("YT4tFrOg4RutL8IXN1FRevZg", 971685879), 1);
            var10.put(S.d("RcuoWbYFvrV+1uOe", 1171731051), Recovered_3j.color(S.d("KlDh2A==", 1641310058) + var7));
            var10.put(S.d("Z19h8RTOIkP50Zp01TbixQ==", -2126964831), var7);
            var10.put(S.d("omyyqPOwuQ+uBKJwhnRDZJfw", -1499383053), var3.get(var7));
            var10.put(
               S.d("HUIWQCCDGiUp/nNL9r3+rM2CNCI=", 1865716709),
               S.d(
                  "rKHR27lENjedOvtwukpuyxHZt8ok6r+UzWwOoZi/jyg9A4T3JWPEChawc6l3jgEInxHIAQxbt2Y+IzP7qZxnO8tx6bNB/NR++ZNt3CxrBitgHEvGgwY+H2TrC57gPaQG4eBSdnmnkuILeANWMxT5hilTYu1xARycBjWZ2pYeh/IKJy2tg62rjLECPb9Zb2X6CigQR9gxkJGgSlnFTTswId5I",
                  1594888271
               )
            );
            var10.put(S.d("7lp3ib90Yt/Y22ygksKnaCydEzAnPojaDX0Whw==", -54818632), true);
            this.overlayPlayers.put(var9, var10);
            Integer var11 = (Integer)var3.get(var8);
            Recovered_36.async(() -> {
               String[] var5 = Recovered_2y.convertPlayer(var8);
               String var6 = var5[0];
               if (var6 != null && !var6.isEmpty()) {
                  String var7x = var6.replace(S.d("K4c=", 180338244), "");
                  if (this.overlayPlayers.containsKey(var7x)) {
                     this.overlayPlayers.remove(var9);
                     Map var8x = this.overlayPlayers.get(var7x);
                     if (var8x != null && var11 != null) {
                        var8x.put(S.d("Abjarj2gn0VMtnwYqabbUcKt", 1608635417), var11);
                     }
                  } else {
                     this.overlayPlayers.remove(var9);
                     var10.put(S.d("ALhSM0enTGA=", 826722885), var6);
                     this.overlayPlayers.put(var7x, var10);
                     this.onPlayerAdd(var7x);
                  }
               }
            });
         }
      }

      this.sortOverlay();
      if (!this.didwho) {
         this.didwho = true;
      }
   }

   private boolean onlineListPlayerExists(String var1) {
      for (Map var3 : this.overlayPlayers.values()) {
         Object var4 = var3.get(S.d("9ItP6KjT1HLUGOvk", 145857134));
         if (var4 instanceof String) {
            String var5 = extractUsername(Recovered_3j.strip((String)var4));
            if (var5.equals(var1)) {
               return true;
            }
         }

         Object var6 = var3.get(S.d("tui4V165Tc0pmceuEsIlxg==", -86351675));
         if (var6 instanceof String && var6.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void requestUsernamesFromApi() {
      try {
         Recovered_2w.RawResult var1 = Recovered_2w.getRaw(S.d("MZXDKauhQr5B9IorOLrbKf34lTX0jh5Tze/ZBvEiVM2IX9eohYEoiTmk4IIZyTZHYRUQevrY", 853400682), 2000);
         if (var1.code != 200 || var1.body.isEmpty() || var1.body.equals(S.d("AcyTBw==", 1031080381))) {
            return;
         }

         if (!var1.body.contains(S.d("NJ0jdDABl83H+3IuH4T9aXuk", -852900846))) {
            return;
         }

         int var2 = var1.body.indexOf(S.d("dCq2TP8xfg9blNbYY/17Ll3yG/ujEg==", -437790202));
         if (var2 == -1) {
            return;
         }

         int var3 = var1.body.indexOf(S.d("5NY=", -2049366560), var2);
         int var4 = var1.body.indexOf(S.d("NSs=", -1699042195), var3);
         if (var3 == -1 || var4 == -1) {
            return;
         }

         String var5 = var1.body.substring(var3 + 1, var4);
         String[] var6 = var5.split(S.d("IQU=", 478322010));
         ArrayList var7 = new ArrayList();

         for (String var11 : var6) {
            var11 = var11.trim().replace(S.d("HEA=", -1505219521), "");
            if (!var11.isEmpty()) {
               var7.add(var11);
            }
         }

         if (!var7.isEmpty()) {
            HashMap var13 = new HashMap();

            for (String var18 : var7) {
               var13.put(var18, true);
            }

            ArrayList var16 = new ArrayList();

            for (String var23 : this.apiPlayers.keySet()) {
               if (!var13.containsKey(var23)) {
                  var16.add(var23);
               }
            }

            for (String var24 : var16) {
               this.removeApiPlayerFromOverlay(var24);
            }

            for (String var25 : var7) {
               this.addUsernameToOverlay(var25);
            }

            this.apiPlayers.clear();
            this.apiPlayers.putAll(var13);
         } else {
            for (String var17 : this.apiPlayers.keySet()) {
               this.removeApiPlayerFromOverlay(var17);
            }

            this.apiPlayers.clear();
         }
      } catch (Exception var12) {
      }
   }

   private void addUsernameToOverlay(String var1) {
      try {
         boolean var2 = false;

         for (Map var4 : this.overlayPlayers.values()) {
            Object var5 = var4.get(S.d("STrQYO7Lz9H7wygZ", 485908521));
            if (var5 instanceof String) {
               String var6 = extractUsername(Recovered_3j.strip((String)var5));
               if (var6.equals(var1)) {
                  var2 = true;
                  break;
               }
            }

            Object var10 = var4.get(S.d("FbmLZQyVrnZHjlZGeesQvg==", 1422988920));
            if (var10 instanceof String && var10.equals(var1)) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            String var8 = String.format(S.d("DKMdPUKgyXKpD0t34MYtwriskOSbBicX/FsR1FJtfeSvxtwqIkk43c3sS0SQkafCDWhyzO6n", 1123397480), Math.abs(var1.hashCode()));
            ConcurrentHashMap var9 = new ConcurrentHashMap();
            var9.put(S.d("JLmhnJIvzPo=", 1741269219), Recovered_3j.getSeenColor(1));
            var9.put(S.d("Z/EzQ4ER4Eo9BRrVQvTJFw9w", 2089390595), 1);
            var9.put(S.d("5P+L69MDnzrPNGlb", -718297500), Recovered_3j.color(S.d("yZR67w==", 443069461) + var1));
            var9.put(S.d("86FFBFlVu6PG486yaVgplw==", 748212164), var1);
            var9.put(S.d("ljTbD9NU5NJoXwvdEn17jNL7", -2065302871), (int)(Recovered_36.time() / 1000L) * -1);
            var9.put(
               S.d("J/aMavg8TLbsv3/3sDWPdXTniA4=", 819364529),
               S.d(
                  "LpHqEqBXi2ax4bSDCDfOshhxZku9EWd4bjF1+LaYS1VMuo0c9/6aKI5mAmO+3AJuCrn7OhPAdZFL3Us7uZuNbKOYk/D8NohnlktEQba6P5j35HcmhTUfPLPHKta0bdHU7kowZph3qXl/U5QvSfyVfp6+OI4Q3Ts2rffZq0r/DBe3m7FaTAVA8FfdEuYv4dLULL+IN8464RgKCGt3/UJvA+kN",
                  131883082
               )
            );
            var9.put(S.d("pF9yWpGWY7hlzL6SFlY=", -1666978599), true);
            var9.put(S.d("p9LVbG3tTaVQkTB6", -1472833980), true);
            this.overlayPlayers.put(var8, var9);
            Recovered_36.async(() -> {
               String[] var4x = Recovered_2y.convertPlayer(var1);
               String var5x = var4x[0];
               if (var5x != null && !var5x.isEmpty()) {
                  String var6x = var5x.replace(S.d("mtU=", 1406775319), "");
                  if (this.overlayPlayers.containsKey(var6x)) {
                     this.overlayPlayers.remove(var8);
                  } else {
                     this.overlayPlayers.remove(var8);
                     var9.put(S.d("nsBofdDssZY=", 598577510), var5x);
                     this.overlayPlayers.put(var6x, var9);
                     this.onPlayerAdd(var6x);
                  }
               }
            });
            this.sortOverlay();
         }
      } catch (Exception var7) {
         Recovered_36.log(
            S.d("0T7dXdnWw2zJ1T41ShQfI6kOaKf+lor7W4di3e4uKs+k0jMv7c4+v6LcWRgsJ3Yv", 366212926)
               + var1
               + S.d("/0GpGtxGKJMFyYQgHCE7ax1ktYjeZd0gEYs=", -1085472883)
               + var7
         );
      }
   }

   private void removeApiPlayerFromOverlay(String var1) {
      try {
         Iterator var2 = this.overlayPlayers.entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            Map var4 = (Map)var3.getValue();
            if (Boolean.TRUE.equals(var4.get(S.d("4N98RPOd4sqwmABJe2g=", -59486656)))) {
               Object var5 = var4.get(S.d("F/LQSZjcot8k5lYkhvT0vA==", 1865446817));
               if (var5 instanceof String && var5.equals(var1)) {
                  var2.remove();
                  break;
               }
            }
         }

         this.sortOverlay();
      } catch (Exception var6) {
         Recovered_36.log(
            S.d("Zenjt3q8/2aj3HhszRC2xjF+kxaxWZ7JJ2NJQB18gQB513Cqj4jrzR+N5VRGgeWNwZVt6w==", -1745369877)
               + var1
               + S.d("kmrOI7ql3vQK41cjHoxWH/HHZ6F6O6UXZIfNpVOf", 684242142)
               + var6
         );
      }
   }

   public void ovManualAdd(String var1) {
      Recovered_36.async(
         () -> {
            String[] var2 = Recovered_2y.convertPlayer(var1);
            String var3 = var2[0];
            String var4 = var2[1];
            if (var3 == null || var3.isEmpty()) {
               String[] var5 = Recovered_2y.convertPlayerPlayerdb(var1);
               var3 = var5[0];
               var4 = var5[1];
               if (var3 == null || var3.isEmpty()) {
                  Recovered_36.print(
                     S.d(
                           "tQinMNq/BMgxlwdQNWx5GQ6mAGq3cCqKxVAV5am7m4j5Nq9E1mN45eshYGEMkdADMv2wa+sIgBpKCoIAC/jQ4XRcPozn65O1WiMw0D+ln7MJVblseG1Q3BPIXzIuLXWT",
                           1539580231
                        )
                        + var1
                        + S.d("WbnNAUWd", -1768265079)
                  );
                  return;
               }
            }

            String var11 = var3;
            String var6 = var4;
            synchronized (this.currentPlayers) {
               this.overlayPlayers.remove(var11);
               this.currentPlayers.remove(var11);
               this.addPlaceholderStats(var11, var6, true);
               this.addToPlayers(var11);
               ConcurrentHashMap var8 = new ConcurrentHashMap();
               var8.put(S.d("JUX1aI9B4qDvTvsI", 1291238738), true);
               var8.put(S.d("le+qjgAlUyToyxVKE/RWjA==", -1985113428), var6);
               this.addToOverlay(var11, var8);
               this.onManualPlayerAdd(var11);
               Recovered_36.print(
                  S.d("8GpJVsZL3e1zavXE6kPrde7jHmqaV98Mzz7BFbpU6HrdjMEPIPwPgAvVQ2MKvNuJy5Ywf19wAGUCimUoLvZaN6bMKslNsGav", 1868795545)
                     + var6
                     + S.d("Rdf525uXvcoGmZfIFr0wgWHVg0uiSfPD3vVnXW/VWiLrJZtR", 1824548073)
               );
            }
         }
      );
   }

   public void ovHide(String var1) {
      this.ignoredPlayers.put(var1.toLowerCase(), "");
      Recovered_36.print(
         S.d("7ccmRhO52Mptjgh/i/eriRJ+XptCBNKKiEMZ3G0zau9czmuZrphQcke26a5h9k6uo2Ujq3uI678=", 1364612741)
            + var1
            + S.d("ZKrxUJL65ykZpzi70qIEhkv19zS2+IrdzPUFLAtLflARVA==", -1388438235)
      );
   }

   public void ovClearHidden() {
      int var1 = this.ignoredPlayers.size();
      this.ignoredPlayers.clear();
      Recovered_36.print(
         S.d("3khc0HJtLQ94rxHhhzlFn+dRIdgkRZakiJR+GTpendGhz81LczN5gl5XNE0NxjpH2bqw6oNRo3/0B8h/ZUhrO6ijEcLr+quXs9qPbQ==", 1064912766)
            + var1
            + S.d("aes0tlFsF26KT/A9X4ykDKpR", -1989643068)
            + (var1 != 1 ? S.d("q8XO3g==", 1719267108) : S.d("OeY=", -538943747))
      );
   }

   public void ovReload() {
      ConcurrentHashMap var1 = new ConcurrentHashMap<>(this.overlayPlayers);
      this.clearMaps();

      for (String var3 : var1.keySet()) {
         if (var3.charAt(12) != '4') {
            this.addToOverlay(var3, (Map<String, Object>)var1.get(var3));
         } else {
            this.addPlaceholderStats(var3, String.valueOf(((Map)var1.get(var3)).get(S.d("DAoVSIjzzFiQdyGC", 692032970))), true);
            this.addToPlayers(var3);
            this.onPlayerAdd(var3);
            ConcurrentHashMap var4 = new ConcurrentHashMap();
            var4.put(S.d("lqIZU2nKrNMzkuHWHQSG9Q==", -401208158), String.valueOf(((Map)var1.get(var3)).get(S.d("DJ2HAHyWaQFSc/bwCo3jBQ==", 961093452))));
            this.addToOverlay(var3, var4);
         }
      }

      this.overlayTicks = 5;
      Recovered_36.print(
         S.d("aPNbFXMMN0rxZ3eFaUnvILKBT6fJyOaRkiLLjWULes0BLzQ6WtapBsNxiL/hexKd9SADs1HYJUJm5tqN3uqicVLznL3wgli06WknmgZZ", 263316633)
            + var1.size()
            + S.d("cHjcmlBGCFZ1vCvBXf2ZBoar", 835256333)
            + (var1.size() != 1 ? S.d("ydU=", -1982149810) : "")
            + S.d("KmM=", 1389021925)
      );
   }

   public void ovClear() {
      int var1 = this.overlayPlayers.size();
      this.clearMaps();
      this.overlayTicks = 5;
      Recovered_36.print(
         S.d("XLN/PR7TIH6CHJZDgHgmULrH8wBY/DP0jrLRQl8ZKvim526xrugVRyI2kDq1P2pjGzLPx1MqzANyGBX1L78mJJ7GXPTN2LtxDWLA0w==", 650107738)
            + var1
            + S.d("bIAu3g4WXj7n2Bd6PXjjcEhK", -341733222)
            + (var1 != 1 ? S.d("558=", 689413859) : "")
            + S.d("W4E=", 214162900)
      );
   }

   public void ovSetKey(String var1, String var2) {
      switch (var1) {
         case S.d("Pe3ZY93ocr4r2+KMRcEM+7QsLkI=", 121141385):
            String var5 = this.hypixelKey;
            this.hypixelKey = var2;
            this.config.setHypixelKey(var2);
            this.onHypixelKeyChanged(var5, var2);
            break;
         case S.d("Ti3wLPGYzdXv+irhDVC70Fq6", 1328444087):
            this.urchinKey = var2;
            this.config.setUrchinKey(var2);
            break;
         case S.d("1DVX/1+gYa1aGCuGl/w5XY5S", 532724694):
            this.seraphKey = var2;
            this.config.setSeraphKey(var2);
            break;
         case S.d("CeXwfGoa8042SYC6uIoUa5VP", -2086049923):
            this.auroraKey = var2;
            this.config.setAuroraKey(var2);
            break;
         default:
            return;
      }

      Recovered_36.print(
         S.d("VnOpItJsqwBimv1UlBaxcFATsm6Etv+okvnFp+fElrEzXqcRmVbAEzt/Ks8u5UNrlMB/Zi8vti8=", -370587509)
            + var1
            + S.d("hEWqFzJW7cT5zGgOVP+b8RLMKb/NL9QiB1U/dbrEN5GeXnGiuwUub7Qg8Zw=", -1920048184)
      );
   }

   static {
      TEAM_ORDER.put(S.d("3ug=", 2067684262), 7);
      TEAM_ORDER.put(S.d("cnE=", 211772408), 6);
      TEAM_ORDER.put(S.d("IN8=", 1984418854), 5);
      TEAM_ORDER.put(S.d("k64=", 1607733547), 4);
      TEAM_ORDER.put(S.d("lLQ=", -691908437), 3);
      TEAM_ORDER.put(S.d("APw=", 1884553026), 2);
      TEAM_ORDER.put(S.d("Rt0=", 1333546461), 1);
      TEAM_ORDER.put(S.d("5FE=", -68904591), 0);
   }
}
