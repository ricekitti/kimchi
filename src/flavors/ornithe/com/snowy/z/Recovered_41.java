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
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_97147141;

public final class Recovered_41 {
   private static final Map<String, Integer> TEAM_ORDER = new HashMap<>();
   private final Recovered_1w config;
   private final Map<String, Map<String, Object>> overlayPlayers = new ConcurrentHashMap<>();
   private final Map<String, Map<String, Object>> statsCache = new ConcurrentHashMap<>();
   private final Map<String, String> ignoredPlayers = new HashMap<>();
   private final Set<String> safelist = ConcurrentHashMap.newKeySet();
   private final List<String> currentPlayers = new ArrayList<>();
   private final List<Recovered_33> columns = new ArrayList<>();
   private final List<String> tags = r.TAGS;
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
   private String sortBy = S.d("M/ZEZlhDafSWqMvuBM8l+U9v", -724906009);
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
   private static final String LOCAL_QUEUE_URL = S.d("XUuy1dQXT46H0doarqB9s6Spej8Ozl2a+t6MND3V1j8DuFgTjsHZxqLkSz2ME3kIOdx3ouOt", 306231836);
   private final Comparator<String> comparator = this::compareUuids;
   private static Recovered_41 instance;
   private boolean firstEnable = false;
   private boolean announcedKeys = false;
   private boolean keysLoaded;
   private final Map<String, String> realToRow = new ConcurrentHashMap<>();
   private static final String TEAM_LETTERS = S.d("0ZJn8jH6W3BXltfeYNawFA==", 2066929229);
   private String parsedLobby = "";
   private String pendingLobby = "";
   private int pendingLobbyTicks;
   private int statusMisses;
   private static final int SETTLE_TICKS = 20;
   private boolean replayLatched;

   public Recovered_41(Recovered_1w var1) {
      instance = this;
      this.config = var1;
      this.shown = var1.shownProp();
      this.initColumns();
      this.reloadKeysFromConfig();
      this.loadSafelist();
   }

   public static String tabStats(UUID var0) {
      Recovered_41 var1 = instance;
      if (var1 != null && var0 != null && i.active()) {
         Map var2 = var1.overlayPlayers.get(var0.toString().replace(S.d("kX8=", -815126468), ""));
         if (var2 == null) {
            return null;
         }

         StringBuilder var3 = new StringBuilder();
         Object var4 = var2.get(S.d("oJUinv4oXOg=", -1959542320));
         Object var5 = var2.get(S.d("QGfV3qEqXiA=", -1158965112));
         if (i.showStar() && var4 != null && !var4.toString().isEmpty()) {
            var3.append(' ').append(var4);
         }

         if (i.showFkdr() && var5 != null && !var5.toString().isEmpty()) {
            var3.append(' ').append(var5);
         }

         if (i.showTags()) {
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
      C_23014920 var1 = Minecraft.m_20213497().f_21497584;

      for (r.ColumnDef var3 : r.COLUMNS) {
         float var4 = var1 != null ? var1.m_09235706(var3.header) : var3.header.length() * 6;
         this.columns.add(new Recovered_33(var3.display, var3.header, var3.key, var4));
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
         Recovered_2s.print(
            S.d(
               "yzwO+S59WrSpsMwoaA0b/nYN4frqxnJ17FuJhpESDNUJ2dgy0FppPaXzkJbcIqqHyrNxSxsL9Na5wQ5lctudBIzTmkienmf337kaMTqhaBUi584k5Y5v4mtKl5YNlNv/4c79lkTs+SayuXbuMuQ=",
               1842710120
            )
         );
      }

      if ((this.hypixelKey == null || this.hypixelKey.isEmpty()) && !this.config.isKeylessMode()) {
         Recovered_2s.print(
            S.d(
               "PWKfTj1Bo252A60yKppNW6CuDcUatlkTDFYs6N45rZqjeRvBXW2hnceK/EwFyclOhq0VKnRhm5W1G9SMksvCSQMwkIBxcIRWB8CufM66RaxB0kVvem8AcSrDhurCXWXfMq5tjmM1GF0fJJZCWDbXtVKIqLn+413S1Y4eTUlovpO06rz2FZlJu7te14If0OobnbTB1ChVnXf/a4qvFUdxDuO+F/qNwYRaI5UDaxDXwSaGx6S3DbW8Vz08kAklQxN70Q0=",
               -246858059
            )
         );
      }

      if (this.seraphKey == null || this.seraphKey.isEmpty()) {
         Recovered_2s.print(
            S.d(
               "OA0HccZGPVkZ1kxsoHfO6YmSPNJdn6iT4+x57rNaISq7NCpIyvmX2pBuoEH+N+keG4pUkkuY+vMoYvq0Xn43pKE9uLRLjAq56FjpTeBsIhY0QpQIKZo6pHiXbS2W3jRpZ+/8OZs90HCNK6X0f24=",
               84010716
            )
         );
      }

      if (this.auroraKey == null || this.auroraKey.isEmpty()) {
         Recovered_2s.print(
            S.d(
               "LX8CLMk0FytbbbI2o6rYfYyqUSr+9GeQBmkkKf4vdcE0z3K8snKmAXhBzcVFiJK/etLHLgylrQmLpWp8k1mlqEv0+qkGQF8PHDh1Ru5IaSWm0MamuLvLfpj3lQcF2lParv0CEABoDgYd+chzQx4=",
               -689344214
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
      this.showHeads = this.config.isColumnEnabled(S.d("kL9O99wqdnkEzq5WiT/35Gku+cRp+G6D", -502853062));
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
      C_23014920 var3 = Minecraft.m_20213497().f_21497584;
      int var4 = var3 != null ? var3.f_30706543 : 9;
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
      Recovered_2w.handleRecentGames(this.hypixelKey, var1, var2, this);
      Map var3 = this.overlayPlayers.get(var1);
      String var4 = var3 != null ? String.valueOf(var3.get(S.d("9gYPqO5J3T2jPx1mK1Sl9g==", -2011578191))) : "";
      Recovered_1t.handleUrchin(this.urchinKey, var1, var4, var2, this);
      Recovered_1t.handleUrchinMonthly(this.urchinKey, var1, var4, var2, this);
      Recovered_1t.handleUrchinDaily(this.urchinKey, var1, var4, var2, this);
      this.handleClient(var1);
      Recovered_31.handleSeraph(this.seraphKey, var1, var2, this);
      g.handleAurora(this.auroraKey, var1, var2, this);
   }

   public void onManualPlayerAdd(String var1) {
      this.statsCache.remove(var1);
      this.onPlayerAdd(var1);
   }

   private void handlePlayerStats(String var1, int var2) {
      Recovered_2w.handlePlayerStats(this.hypixelKey, var1, var2, this);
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
         Recovered_2s.print(
            S.d(
               "N+8YCGgrkMU+3RmZ57WdM5/IIeFqg92XHj+Bfj07PaylQ9ghBrCBDKM/aSwA8pwujUfr/IAk2DRDC/UflT7GTgWGkExrGKvD4yUX7T2YGlxWw3vt4+mwt9WyfjWoynYNhg1yA7R5Qi3STw0ToYF/hYlvbCjmyqY32RIY2vlm64+t3BuIEtmk07Q5FddVpUAV8QfAIsWPs9BdPjuS",
               216353537
            )
         );
      }
   }

   public static String withRealName(String var0, Map<String, Object> var1) {
      Object var2 = var1.get(S.d("uDAR8Yp32/SBzz5jahiCYA==", 878327103));
      return var2 == null ? var0 : var0 + '§' + S.d("5y/m8kv2", -1749628897) + var2 + '§' + S.d("ClVZcw==", 327468132);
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
         Minecraft.m_20213497().m_78135006(this.config::save);
         if (this.isOverlayVisible()) {
            Recovered_2s.print(
               S.d(
                  "7LU4Vyih50NoO9bOZLzKNXMIq6unty7phktusuW9B0LA/0+oTJcpRSTCk3A5MDp81Gc0tBTDPaCWZ47jh2NeLEQm+5NwD3DkF4GAFs+3CPRi03a/AcKWU25TRaOrP0rDAKF7HkkfqMJ7n5lOW0+/gQ6OzQJdF/5HDlB06GUTsNud0vd3Mjxl4F4to06IOF3VoWNQf9FiTKv1dX9wcLY8D3Y5bxBi1LrE6Kfg0X3mFfXPxjV2U+gtChDTa3Prr07MoylrwRvXeYAFM5mJ7XaG8reP5lKbOMHlTtH/xTKJTyYtbJ7H7NogQfQ2k1FHE0Q3B+M/R3PlXeY4Ta+RnR49oJouuBX4AZJ4x4lTlOB5DrI0odu48ZrxpD4IFnMgPx/z",
                  -1181694471
               )
            );
         }
      }
   }

   public Map<String, Map<String, Object>> getStatsCache() {
      return this.statsCache;
   }

   public List<Recovered_33> getColumns() {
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

   public Recovered_1w getConfig() {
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
         var3.remove(S.d("gcPM8EMKZLZQPgS8evXKVA==", -127302397));
         var3.put(S.d("h1j/mHw7/qN1DqcE", 811202676), true);
         Object var4 = var3.get(S.d("o47uO3pPe43zhpwrnBU71Q==", -493821176));
         if (var4 != null) {
            var3.put(S.d("KoPW6/FciRyiJGgG", -999326441), Recovered_3w.color(S.d("1PW7Jg==", 947128108) + var4));
         }

         var3.put(
            S.d("+wyyUKcnjjPUaVCBemIQhT5ZvPg=", -77749062),
            S.d(
               "M3utnOZ0+MFg7ixl/RwYEu0hOCBf3xLG6uEcbD8RX1HxBXyZ5ltgKB18ndZ336z4jllRvs+q/V1A9O0Q/G/ZYN1sNNOSXPgtP7Dql/Iz6axf7AVMY03XWc5fAFZxaRnSWAnvmYRpnd6MNiZ+H4xUL6fIL2OAqw+8/ML4V61dcPE/HQVUgKuRtY/pXrCKFPT2IZp6XIC4By1FeLWT8AzXO+FG",
               1629035027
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
         Recovered_2w.handleRecentGames(this.hypixelKey, var1, var4, this);
         Recovered_1t.handleUrchin(this.urchinKey, var1, var2, var4, this);
         Recovered_1t.handleUrchinMonthly(this.urchinKey, var1, var2, var4, this);
         Recovered_1t.handleUrchinDaily(this.urchinKey, var1, var2, var4, this);
         this.handleClient(var1);
         Recovered_31.handleSeraph(this.seraphKey, var1, var4, this);
         g.handleAurora(this.auroraKey, var1, var4, this);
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
      if (var1.contains(S.d("T3AReA==", 126320231))) {
         return S.d("HFI=", 1746259774);
      } else if (var1.contains(S.d("zpiSvg==", -274233006))) {
         return S.d("E2c=", 993266603);
      } else if (var1.contains(S.d("8Vq3AQ==", 1464363539))) {
         return S.d("6iE=", -1568123619);
      } else if (var1.contains(S.d("ABczNQ==", -378044537))) {
         return S.d("1f8=", 132797017);
      } else if (var1.contains(S.d("C/gNEQ==", 1129369096))) {
         return S.d("tHk=", -1037053469);
      } else if (var1.contains(S.d("KA03hw==", 510557138))) {
         return S.d("cYk=", 1464982525);
      } else if (var1.contains(S.d("36spvw==", 482023384))) {
         return S.d("RBk=", -421456397);
      } else {
         return var1.contains(S.d("zxJ+hw==", -1173312424)) ? S.d("4oA=", -686850047) : "";
      }
   }

   private String getSelfTeam() {
      String var1 = Recovered_2s.getPlayerUuidNoDashes();

      for (C_97147141 var3 : Recovered_2a.getNetworkPlayers()) {
         if (Recovered_2a.getUuid(var3).replace(S.d("xMM=", 2116894945), "").equals(var1)) {
            return this.parseTeamColor(Recovered_2a.getDisplayName(var3));
         }
      }

      return "";
   }

   private String getTeamForUsername(String var1) {
      for (C_97147141 var3 : Recovered_2a.getNetworkPlayers()) {
         if (Recovered_2a.getName(var3).equalsIgnoreCase(var1)) {
            return this.parseTeamColor(Recovered_2a.getDisplayName(var3));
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

   private boolean isBot(C_97147141 var1) {
      String var2 = Recovered_2a.getUuid(var1);
      if (Recovered_2a.getPing(var1) < 0) {
         return true;
      } else if (Recovered_2a.getName(var1).length() < 2) {
         return true;
      } else if (var2.charAt(14) != '4' && var2.charAt(14) != '1') {
         return true;
      } else {
         String var3 = Recovered_2a.getDisplayName(var1);
         if (this.overlayTicks < 80 && var3.startsWith(S.d("Z9YJ3Q==", 1650863182)) && !var3.contains(S.d("sFc=", 644643767))) {
            return true;
         } else {
            return !this.showYourself && var2.equals(Minecraft.m_20213497().f_28396371.m_90846921().toString())
               ? true
               : this.status == 3 && !var3.contains(S.d("oJo=", -761314095));
         }
      }
   }

   private void addPlaceholderStats(String var1, String var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      for (Recovered_33 var6 : this.columns) {
         if (var6.enabled) {
            String var7 = var6.key;
            if (!var7.equals(S.d("69RJ2B2RouQ=", 2012518575))) {
               if (var7.equals(S.d("xXprsw51zs138NM4", -1000775899))) {
                  if (var3) {
                     var4.put(var7, Recovered_3w.color(S.d("Afypjw==", 1860729857)) + var2);
                  }
               } else if (var7.equals(S.d("HRDmLaRZhX35yow1At6nC5DeDT4=", 1708591242))) {
                  if (this.showHeads) {
                     var4.put(
                        S.d("SFL1gJtjiH3D/BKve7Lr0SCqw30=", 321474974),
                        S.d("sKpC7ZAwI4Ihp9qXPHpJtr8iZ0/WBnDCJSsf+hu8d+87bmOHbNtxW33UwvqEcx5ZhvYlyEME3zQfDA==", 2144563630)
                           + var1
                           + S.d("5hSMbzcoNm0feZoz1z1BoOV3yOsgflKbLxLAGhZkDLleZ4ZU3v+Jkg==", 2060877320)
                     );
                  }
               } else if (var7.equals(S.d("QZnNhloCaWJ+O5dj", -14778127))) {
                  var4.put(var7, "");
               } else {
                  var4.put(var7, S.d("36eZV7P3", -1603554364));
               }
            }
         }
      }

      var4.put(S.d("IiaDKsNDBqmc2Nxa+ttV93hx", 266543930), (int)(Recovered_2s.time() / 1000L) * -1);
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
         Recovered_2s.log(S.d("UGci93PsjGrtEettrQ3HgQ7DqeTky+2KrtLonu0Nv2jkFEVfE2LqYb/XK12B1A==", 579492059) + var4);
         if (this.isOverlayVisible()) {
            Recovered_2s.print(
               S.d(
                  "keqSRFXbzlvrH4rMM25P5+Sr4Eo7w4Jks4Q3xRp7RtQeXgVzlyVN5hILNz6kakXnrP7l47PzbMgHv1dK6PE/AH0c8lSAVxHRa/NCQDEkQAuWnqATYRkEwj2SGG/AHYzEUDfbXcSTxtc2QzX3QVeCrp4I8EFkCWuMHkGwnWtOWNpbC9RvLXqXIpZ+MP2Bus9r",
                  923977382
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
         boolean var5 = var3 != null && Boolean.TRUE.equals(var3.get(S.d("smcSXbWDYVVAyKBc", -477685235)));
         boolean var6 = var4 != null && Boolean.TRUE.equals(var4.get(S.d("vok6DolTa+htVKhr", -1869525113)));
         if (this.sortBy.equals(S.d("6M8hmrXWS9cymdhFu2kNr8Tq", -1332271727))) {
            return this.compareByTeams(var3, var4, var5, var6);
         }

         if (!this.sortBy.equals(S.d("WNq/xOK7PL8UsTYeLtdXLpQf", -335880296))) {
            if (var5 && !var6) {
               return this.ascending ? -1 : 1;
            }

            if (!var5 && var6) {
               return this.ascending ? 1 : -1;
            }
         }

         String var7 = var3 != null && var3.get(this.sortBy) != null ? var3.get(this.sortBy).toString() : S.d("xB8=", -1285218906);
         String var8 = var4 != null && var4.get(this.sortBy) != null ? var4.get(this.sortBy).toString() : S.d("vCQ=", 177619026);
         var7 = var7.replaceAll(S.d("qLfyjA==", -1849822396), "");
         var8 = var8.replaceAll(S.d("a5E2Sw==", 198573243), "");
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
         Recovered_2s.log(
            S.d("01bZ2SlfOrTyDGmttZudUWxQR9XAmrOyUFvZnmgY/e/5VXeOzhG260kV+pYhOn084lUBMQ==", -948071522) + var1 + S.d("SxeZ7Ld++lw=", -1793457103) + var2
         );
         return this.ascending ? -1 : 1;
      }
   }

   private static String extractUsername(String var0) {
      String[] var1 = var0.split(S.d("220=", 1699034976));

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         String var3 = Recovered_3w.strip(var1[var2]);
         if (var3.length() == 1 && S.d("vtQohHFrkVTvG29R+JXNcg==", -1893507336).indexOf(var3.charAt(0)) != -1) {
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
         Object var5 = var1 != null ? var1.get(S.d("5MXI24qs9+l+mwXlsvuPr6p5", -1080672053)) : null;
         Object var6 = var2 != null ? var2.get(S.d("NsJjhSWQJyxxi0URlucl2BZZ", 1814224542)) : null;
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
         Recovered_2s.log(S.d("vgpUxSSCTX6RtXXGqGJC1py0HB0CEXSD40KdpZGySI/gSLibUD+CQEA1dxNHYznx+C8=", 1830845981) + var22);
         return 0;
      }
   }

   private double getPlayerIndex(Map<String, Object> var1) {
      if (var1 == null) {
         return 0.0;
      }

      Object var2 = var1.get(S.d("QYiGYernaWsmIpWMm8omt2I7MkI=", 336533349));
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
            Object var6 = var5.get(S.d("zcwV6H5Gas0YqrqtSv4NK59Z", -1301321750));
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
            Object var4 = var3.get(S.d("JDRAgWQMSJVGBMHIz9QkSTtf", -118348458));
            if (var4 != null && var4.equals(var1) && Boolean.TRUE.equals(var3.get(S.d("OEOxmlLtyhGMOaew", 1841569609)))) {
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
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 == null) {
            return S.d("OHlle4t9REG1ScpNpvY=", -55699786).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         }

         int var2 = var1.size();
         if (var2 < 7) {
            return -1;
         }

         if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("CfvZp8gF5MhaDXhls6f7kw==", -634874359))) {
            return -1;
         }

         String var3 = Recovered_3w.strip((String)var1.get(1))
               .replaceAll(S.d("qqOY9szt4Rltes7MkvqTJVl4QNCHEViM", -322887964), "")
               .split(S.d("wa0BQA==", 1224276810))[1]
            .trim();
         if (var3.charAt(var3.length() - 1) == ']') {
            var3 = var3.split(S.d("UO4=", 1319583730))[0];
         }

         this.parsedLobby = var3;
         if (var3.charAt(0) == 'L') {
            return 1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("EFLJolVuQRWE4Lzk", 201019689))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("ekIyrTWyKoXtQT+hrMU=", 726972024))) {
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
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 == null) {
            return S.d("IeOz8g8GIdf1QSK/coU=", 834700387).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         } else if (var1.size() < 7) {
            return -1;
         } else if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("uwBHQ1nuqZjpM87noqMVmg==", 776893033))) {
            return -1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("7Zsp4K9ptd5iVAqZ", 849317150))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("36VG+rXeACQcnKxJMIw=", -1560798980))) {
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
         String var3 = Recovered_3w.strip(var2).replaceAll(S.d("Dz7K7vMoqer5PWDDliptW2PVBeygkjtk", -241592266), "").trim();
         if (var3.startsWith(S.d("bT+L7G42jAPnMg1mq7A=", 907132644)) || var3.startsWith(S.d("oXMmBseagTSkCp0oDkx3DdGjY05Uzw==", -913831238))) {
            return var3;
         }
      }

      return null;
   }

   private int timeUntilStart() {
      try {
         List var1 = Recovered_36.getScoreboardLines();
         if (var1 != null && var1.size() >= 7) {
            String var2 = waitingLine(var1);
            if (var2 == null) {
               return -1;
            }

            if (!var2.startsWith(S.d("gc2lY30xLveTV7MxXGgKxiA0i9tKABA6", -270823576))) {
               return 20;
            }

            String[] var3 = var2.split(S.d("Uts=", -847581815));
            String var4 = var3[var3.length - 1];
            return !var4.endsWith(S.d("Suc=", 476593182)) ? -1 : Integer.parseInt(var4.substring(0, var4.length() - 1));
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
      C_23014920 var4 = Minecraft.m_20213497().f_21497584;

      for (Recovered_33 var6 : this.columns) {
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
                           if (var8.equals(S.d("7RMs/lbyPgc=", -1989999318))) {
                              StringBuilder var29 = new StringBuilder();

                              for (String var18 : this.tags) {
                                 Object var19 = var13.get(var18);
                                 if (var19 != null) {
                                    var29.append(var19);
                                 }
                              }

                              var26 = var29.toString();
                           } else if (!var8.equals(S.d("NCi/Y4YRywh+js+m", -86627755))) {
                              var26 = var14.toString();
                           } else {
                              var26 = "";
                              if (this.showTeamColors && this.status == 3) {
                                 Object var28 = this.showTeamPrefix
                                    ? var13.get(S.d("/gs0KZI9Fe6b5ziKmU/mRwFeVL1w4JSEgQE=", -1562371508))
                                    : var13.get(S.d("sRj3S9dmhFC+VaVDUUsyAQAlso2YKziHOGFWDpqi", -915067277));
                                 if (var28 != null) {
                                    var26 = var28.toString();
                                 }
                              } else if (this.showRank) {
                                 Object var16 = var13.get(S.d("x3VKPoZyrVMLqQ+bAgOoxY7EqKBNQWsPQEjkWwO4ONo=", -433204833));
                                 if (var16 != null) {
                                    var26 = var16.toString();
                                 }
                              } else {
                                 Object var27 = var13.get(S.d("5LYdFqopHT6umLkPqVcpBnoA5/CkxnbpdLfoGkiQ5xWaLgDIo86guq5W", -1403120944));
                                 if (var27 != null) {
                                    var26 = var27.toString();
                                 }
                              }

                              if (var26.isEmpty()) {
                                 var26 = var14.toString();
                              }

                              var26 = withRealName(var26, var13);
                           }

                           float var30 = (var4 != null ? var4.m_09235706(var26) : var26.length() * 6) * this.textScale;
                           if (var8.equals(S.d("60as4YcvTUtxZzdjyyk3bBOdmu0=", -1886226982))) {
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
         long var1 = Recovered_2s.time();
         if (var1 - this.lastRequestTime >= 1000L) {
            Recovered_2s.async(this::requestUsernamesFromApi);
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
      String var3 = Recovered_2s.getPlayerUuidNoDashes();
      String var4 = this.hideTeammate ? this.getSelfTeam() : "";

      for (C_97147141 var6 : Recovered_2a.getNetworkPlayers()) {
         long var7 = Recovered_2s.time();
         String var9 = Recovered_2a.getUuid(var6).replace(S.d("ue0=", -779520297), "");
         String var10 = Recovered_2a.getDisplayName(var6);
         if (!this.showYourself && var9.equals(var3)) {
            this.removeFromOverlay(var9);
         } else if (!this.hideTeammate || this.status != 2) {
            String var11 = this.parseTeamColor(var10);
            int var12 = TEAM_ORDER.getOrDefault(var11, 99);
            if (!var10.startsWith(S.d("KkRxnQ==", 1659917616))) {
               String var13 = Recovered_2a.getName(var6);
               if (this.ignoredPlayers.containsKey(var13.toLowerCase())) {
                  this.removeFromOverlay(var9);
               } else if (this.hideTeammate && !var4.isEmpty() && var11.equals(var4) && !var9.equals(var3)) {
                  this.removeFromOverlay(var9);
               } else {
                  var1.put(var9, true);
                  if (!this.isBot(var6)) {
                     if (this.isInOverlay(var9)) {
                        if (this.status == 3 && !this.teams.containsKey(var9) && var10.contains(S.d("c2c=", 1702138993))) {
                           this.teams.put(var9, var10);
                           HashMap var20 = new HashMap();
                           var20.put(S.d("f2d3BmRrR5WgalERGPgUYe7JTVaEYx6vM38=", 564616063), var10);
                           var20.put(S.d("QcLnnWxYPyEY7ADJUhxFVuvlj9UZdO2zCeI2cutL", 500727049), extractUsername(var10));
                           var20.put(S.d("820o3Zt0f+epSqtzmupU+lYa", -249596674), var12);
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

                        String var15 = Recovered_3w.getSeenColor(var14.size());
                        ConcurrentHashMap var16 = new ConcurrentHashMap();
                        var16.put(S.d("VNO5k0hNkB4=", -1501547349), var15);
                        var16.put(S.d("d6gaN+7kWV6N9MKTp7zTfdyY", -1396600518), var14.size());
                        var16.put(S.d("ZX3jEn+a515VHBU8", -1336604409), var10);
                        var16.put(S.d("dwNAnRhhqYjGJU5oDFcyjg==", -806099815), var13);
                        if (var9.charAt(12) != '4') {
                           var16.put(S.d("Ulo2C1IpoQmdVp++AIytcO2k", 551578468), (int)(Recovered_2s.time() / 1000L) * -1);
                           var16.put(S.d("0NjKPo7ssmZpu6w3", -29632829), true);
                           var16.put(S.d("MalznfEW6rq/ALkt", -436355132), Recovered_3w.color(S.d("6pAB6g==", -1930103135) + var13));
                           var16.put(
                              S.d("oywpNTre2Jl2EPomcJfSB6/h9gs=", 950784199),
                              S.d(
                                 "tT57EATlUMucXFxMxujT+X7z51bQPUTCYVz68BN2AvaVvbr2QKCb1ssX6SVwiBORE9UpV7mJzfiI6Pt6wivmIfoSSWTyS0Gr9E7H8AJbE2uERkhBncqXyWQKdc4n9R+Iew3AQx8OSBYpN9GcplkcACyPm8rhsvLguNtph9YHE3XgG0j+oNdpN6hecO1MUhqmoZGXkJOeXF6kwu7GmlY0z8Bb",
                                 -1883316017
                              )
                           );
                           this.overlayPlayers.put(var9, var16);
                           this.sortOverlay();
                           String[] var17 = Recovered_2m.fromProfile(var6.m_15269411(), var13);
                           if (var17 != null && Recovered_2m.shared(var17[0], var17[1], var13, var9, this)) {
                              var17 = null;
                           }

                           if (var17 != null) {
                              Recovered_45.handleKnown(this.hypixelKey, var9, var13, var17, S.d("YsRizTVLOGw=", 1529362200), this.getLobbyEpoch(), this);
                           } else {
                              Recovered_45.handleNick(this.config.getBedlifyKey(), this.hypixelKey, var9, var13, this.getLobbyEpoch(), this);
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
            if (!var1.containsKey(var19.getKey()) && !((Map)var19.getValue()).containsKey(S.d("zemSWAGewrr/6fDI", -1462938704))) {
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

      for (C_97147141 var2 : Recovered_2a.getNetworkPlayers()) {
         if (Recovered_3w.strip(Recovered_2a.getDisplayName(var2)).contains(S.d("WG5FYRQhtcvMFl+symY7NA==", -1581067175))) {
            this.replayLatched = true;
            return true;
         }
      }

      List var3 = Recovered_36.getScoreboardLines();
      if (var3 != null && !var3.isEmpty()) {
         String var4 = Recovered_3w.strip((String)var3.get(0)).replaceAll(S.d("aS6NEeO5rKtE72DwIVgSBh01K0Kfh2mU", 1462060177), "").trim();
         if (var4.toUpperCase().startsWith(S.d("9RK1vZetGRMt9GZv", -892021513))) {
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
      Minecraft var1 = Minecraft.m_20213497();

      for (C_97147141 var3 : Recovered_2a.getNetworkPlayers()) {
         String var4 = Recovered_2a.getName(var3);
         String var5 = Recovered_3w.strip(Recovered_2a.getDisplayName(var3));
         if (var4 != null
            && var4.matches(S.d("FSjNc0uUbS4CnoyApLB9wg==", -461784201))
            && !var5.contains(S.d("7I4e4QgD532+tDG9uGJyhw==", -2089922230))
            && (var1.f_28396371 == null || !var4.equalsIgnoreCase(var1.f_28396371.m_98997855()))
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
      String var2 = Recovered_3w.strip(var1);
      if (var2.contains(S.d("Y0FA1wD2he+ks/yUggkO4Jzelbw=", -4974716))) {
         String var3 = var2.trim().replaceAll(S.d("JarItuDRHt7rEIDau+f1ENas+cZSrhmUQUnms0f0m5RXZw==", -1945834011), "");
         int var4 = var3.indexOf(32);
         String var5 = (var4 > 0 ? var3.substring(0, var4) : var3).replaceAll(S.d("n7m7Z2bLOQ+OKg==", -1455410138), "");
         if (var5.matches(S.d("gS1upb7AuQMkCsPgMlOyTw==", 962761741))) {
            this.safelistVictim(var5);
         }
      }

      if (this.isOverlayVisible()) {
         String var7 = Recovered_3w.strip(var1);
         if (this.status == 2) {
            String var8 = S.d(
               "ifsAe8txJ/zB3kaOZjcxFZGe3xoBBRJ1AZ3eQgqB445v4KiFqH1HRXTQm5Vg+H/5uffOLKFAVohk/rs7ZumOAphRGp5BT1Qzg6q5vgoarFggQoXMIbUcauF1yy7OSH4mPfwqGEC8JxA9pZjRqVRpsQ==",
               1272399719
            );
            String var9 = var7.replaceAll(S.d("9kuvDGhBghHYBLMRj5fDEJIs4CD1sH/gcYxMVMFnfs8=", 28300969), "").trim();
            if (var9.matches(var8)) {
               String var6 = var9.replaceAll(var8, S.d("ebX/Qg==", 1272990737));
               if (!this.chatPlayerExists(var6)) {
                  this.addChatPlayer(var6);
               }
            }
         }

         if (var7.startsWith(S.d("QcRsUYxUgTAA2YNg2HUj5g==", 91530538)) && !this.processingNetworkPlayers) {
            this.handleOnlineList(var7);
         } else {
            if (this.sortBy.equals(S.d("3mhR71XP4ndP9ofB1hToyuZ0", 1945955977))
               && this.dowho
               && (
                  var7.endsWith(S.d("5VM=", -1299522240)) && var7.contains(S.d("stvfx5unWIl2g76gMnjFgfI/2L0=", -279752304))
                     || var7.startsWith(S.d("4o4uRkJZsrFBfElFFExxGU315sLZjxKi8Bao0Fuzp3ndTICFhK0=", -1948717742))
               )) {
               this.dowho = false;
               Recovered_2s.async(() -> {
                  try {
                     Thread.sleep(500L);
                  } catch (InterruptedException var2x) {
                     Thread.currentThread().interrupt();
                  }

                  if (this.status > 1 && this.timeUntilStart() > 5) {
                     Recovered_2s.chat(S.d("9LKTZRuzkH8=", 124064099));
                  }
               });
            }
         }
      }
   }

   private void removeChatQueuePlayers() {
      for (String var2 : new ArrayList<>(this.overlayPlayers.keySet())) {
         if (var2.startsWith(S.d("3ejlDTr6cnaRRHgM0H4wZJK4Jey9TDvI8mk/uFOjQUltYW03moIpanLPUgw=", -283432890))) {
            this.removeFromOverlay(var2);
         }
      }

      this.doColumns(false);
   }

   private static File safelistFile() {
      return new File(
         new File(Minecraft.m_20213497().f_25803373, S.d("hKCJYEIZfiLZXQ==", 1218665748)),
         S.d("WMHyFJsg3YvVhlogL6Aw+DzGhaM2pHxdd4yAPktsy+Ar+JHCsIkzXw==", 2138940710)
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
      Recovered_41 var1 = instance;
      if (var1 != null && var0 != null) {
         String var2 = var0.toLowerCase();
         if (!var1.safelist.contains(var2)) {
            return false;
         } else if (Recovered_1.isCheater(var0)) {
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
      if (var1 != null && !var1.isEmpty() && !Recovered_1.isCheater(var1)) {
         if (this.safelist.add(var1.toLowerCase())) {
            this.saveSafelist();
         }
      }
   }

   public boolean addToSafelist(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         var1 = var1.trim();
         if (Recovered_1.isCheater(var1)) {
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
         Object var4 = var3.get(S.d("e9/7ZGLvJZ37uv0npYq0kQ==", -778074445));
         if (var4 instanceof String && var4.equals(var1)) {
            return true;
         }

         Object var5 = var3.get(S.d("7dHikz2dGbEGIZNi", 1344285137));
         if (var5 instanceof String) {
            String var6 = extractUsername(Recovered_3w.strip((String)var5));
            if (var6.equals(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private void addChatPlayer(String var1) {
      String var2 = String.format(S.d("WL3v8OWVWxKYBGRoS8kIbI4muSOV2EvBK/IU+666+XDT3uJj4D/3G5A4AqI9apWkTer+cTOj", 1560896109), Math.abs(var1.hashCode()));
      ConcurrentHashMap var3 = new ConcurrentHashMap();
      var3.put(S.d("DdDXtkjoMvw=", -23033372), Recovered_3w.getSeenColor(1));
      var3.put(S.d("uTzaJ2GsxK8iN92jtBfB9VCu", 1267978126), 1);
      var3.put(S.d("cFb0fDoLOy0rlIJr", -247160013), Recovered_3w.color(S.d("UgDCqA==", 1421644071) + var1));
      var3.put(S.d("85GBPRorfFDyWH9zmRAgvQ==", 862853135), var1);
      var3.put(S.d("sQ0G0P0eAmsy9nplvw8AC9sN", -806743547), (int)(Recovered_2s.time() / 1000L) * -1);
      var3.put(
         S.d("jqnYsgjZlTyT0jhp1SsnyT6/U9c=", 1865723026),
         S.d(
            "tLk8XNh2yH+PUqPNmF1QPNuic2+8DPQ4ZCWwcaLpqNAfz+TJiiQk4p1WKDdiN66a/8RykvADdLUoRwoJxkbU8ZNAyJbYvmNVfIMjXITwRN8KDzXHd41sNxqjwrEwfqApVT5EMVjLedPSzmc0GTWHT02PN+XX6lPcpgz1uoB9KyM31liiK3uvGsJpaDWv7DIiIyS1WNxU8fUESNHUHpnWfQtC",
            1223967397
         )
      );
      var3.put(S.d("83LyNXOZQenYriu4WCS8EA==", -1885915648), true);
      var3.put(S.d("cF/ZO6p01qszzQ9r", 2021610809), true);
      this.overlayPlayers.put(var2, var3);
      Recovered_2s.async(() -> {
         String[] var4 = Recovered_3u.convertPlayer(var1);
         String var5 = var4[0];
         if (var5 != null && !var5.isEmpty()) {
            this.overlayPlayers.remove(var2);
            String var6 = var5.replace(S.d("XYc=", -1565821876), "");
            var3.put(S.d("VB9zSbczPKU=", 1913581534), var5);
            this.overlayPlayers.put(var6, var3);
            this.onPlayerAdd(var6);
         }
      });
      this.sortOverlay();
   }

   private void handleOnlineList(String var1) {
      String[] var2 = var1.substring(8).split(S.d("Oxjn0A==", 1787020214));
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3.put(Recovered_3w.strip(var2[var4]), var2.length - 1 - var4);
      }

      this.overlayPlayers.forEach((var1x, var2x) -> {
         Object var3x = var2x.get(S.d("aX/EsmLwtPunquUA", 1887922342));
         if (var3x instanceof String) {
            String var4x = extractUsername(Recovered_3w.strip((String)var3x));
            Integer var5 = (Integer)var3.get(var4x);
            if (var5 != null) {
               var2x.put(S.d("dSAfF5l4TO78LQgfiuOkpW8v", 253352605), var5);
            }
         }
      });

      for (String var7 : var2) {
         String var8 = Recovered_3w.strip(var7);
         if (!this.isHiddenTeammate(var8) && !this.onlineListPlayerExists(var8)) {
            String var9 = S.d("lnJIhLobsDkGGrcJEYKAImtxitfZYWseY97LlWml6he4wDi0CbGK7bFAOkD6jCBu", -923332859)
               + String.format(S.d("RNMfyBr9UZxLXQ==", -238699701), Math.abs(var7.hashCode()) % 1000000000000L);
            ConcurrentHashMap var10 = new ConcurrentHashMap();
            var10.put(S.d("Lpzf/h/Qc9g=", -1826837612), Recovered_3w.getSeenColor(1));
            var10.put(S.d("dw7hj5usgQbAl7B3JQxVZfnT", 1512349129), 1);
            var10.put(S.d("P+Wxtzcd9Zfi6vLo", 1984247188), Recovered_3w.color(S.d("IbbpUw==", 544416291) + var7));
            var10.put(S.d("LRnZzNYROTYvgQA8A9ScpQ==", 309367394), var7);
            var10.put(S.d("v8t02Bf3plj9QlReNuwSiryb", 635818333), var3.get(var7));
            var10.put(
               S.d("60v2K9RdqQD8c8p4RWChUyjl0yk=", 1874052),
               S.d(
                  "OOX0u9m+iWOPvnCGiSX/ecgy9xO72yMyNnCwLcOo+bezWJ530Uz5zeJ+ksG/YpLLoanfLqd4dqr76snsFGpVp8Zin/banOuvuNjDXMiBz6/VdPTHSge8jvFgR9X85f5Wq2s09vFMesZllcUqCUrORIug8peRZmdTpU+Z8ERCmN+fVvj1tq6NjGnd98nod/J0gaP2HGtojLs80Ma7+vpc69tm",
                  -1758565636
               )
            );
            var10.put(S.d("HRkPeTo5vb1QE2K4o01yaQRySH+1cOAwjzGW+w==", -762956122), true);
            this.overlayPlayers.put(var9, var10);
            Integer var11 = (Integer)var3.get(var8);
            Recovered_2s.async(() -> {
               String[] var5 = Recovered_3u.convertPlayer(var8);
               String var6 = var5[0];
               if (var6 != null && !var6.isEmpty()) {
                  String var7x = var6.replace(S.d("aQ0=", 61565691), "");
                  if (this.overlayPlayers.containsKey(var7x)) {
                     this.overlayPlayers.remove(var9);
                     Map var8x = this.overlayPlayers.get(var7x);
                     if (var8x != null && var11 != null) {
                        var8x.put(S.d("2Tuu89q2WCc0HvIb8MWMUKTj", -120817204), var11);
                     }
                  } else {
                     this.overlayPlayers.remove(var9);
                     var10.put(S.d("huvq/Muciw8=", -1856738720), var6);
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
         Object var4 = var3.get(S.d("wRCv+wquAt8tg9GK", -1065313101));
         if (var4 instanceof String) {
            String var5 = extractUsername(Recovered_3w.strip((String)var4));
            if (var5.equals(var1)) {
               return true;
            }
         }

         Object var6 = var3.get(S.d("HGqAEExpiVfKqHDREp8H3w==", -1064026148));
         if (var6 instanceof String && var6.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void requestUsernamesFromApi() {
      try {
         Recovered_5.RawResult var1 = Recovered_5.getRaw(S.d("Sqgc7ZLSZVXzQ9vuAimoYPXaTf4dwKhUqmI7XtahFIohnNqJOiXrruo7GLG5HALAYcFZtZ61", 1944721010), 2000);
         if (var1.code != 200 || var1.body.isEmpty() || var1.body.equals(S.d("BVFHXA==", -945048789))) {
            return;
         }

         if (!var1.body.contains(S.d("kQn8nps2bq8nS5UNAxJ1mLO+", -1915270086))) {
            return;
         }

         int var2 = var1.body.indexOf(S.d("fYfPErhC75uyoYXraYzt4ssamtu+yg==", 1324914607));
         if (var2 == -1) {
            return;
         }

         int var3 = var1.body.indexOf(S.d("mwg=", 404052329), var2);
         int var4 = var1.body.indexOf(S.d("3KM=", -2076861479), var3);
         if (var3 == -1 || var4 == -1) {
            return;
         }

         String var5 = var1.body.substring(var3 + 1, var4);
         String[] var6 = var5.split(S.d("G+E=", 1339360597));
         ArrayList var7 = new ArrayList();

         for (String var11 : var6) {
            var11 = var11.trim().replace(S.d("8HE=", 1341185424), "");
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
            Object var5 = var4.get(S.d("cBGIKZMXCbvc5VBr", -405672076));
            if (var5 instanceof String) {
               String var6 = extractUsername(Recovered_3w.strip((String)var5));
               if (var6.equals(var1)) {
                  var2 = true;
                  break;
               }
            }

            Object var10 = var4.get(S.d("0MTqHnN3biCgiBhfWSjTzA==", -1449170359));
            if (var10 instanceof String && var10.equals(var1)) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            String var8 = String.format(S.d("H16UUCVTs/kt2sWm5lokxyJZ4KZpl7qPRtkF48I4YIbOzbseQRXesAv0TzrB9nJKGKhqFd16", -482805407), Math.abs(var1.hashCode()));
            ConcurrentHashMap var9 = new ConcurrentHashMap();
            var9.put(S.d("J2vBKIIbZM4=", -410422971), Recovered_3w.getSeenColor(1));
            var9.put(S.d("MAQK2eK0ZKjeMWDhNO1icIE6", -1698025606), 1);
            var9.put(S.d("mETxu3Y9bhHbODxg", -378691686), Recovered_3w.color(S.d("RWS0hg==", -776780554) + var1));
            var9.put(S.d("L3F5IFO4gbRazqVqwPLxxg==", -1429865287), var1);
            var9.put(S.d("N9EhIMwGHAyZ9vW13XV31gYp", -733919593), (int)(Recovered_2s.time() / 1000L) * -1);
            var9.put(
               S.d("YXoQY7Smx+/gFV0+oX1RrftzI20=", 1529851781),
               S.d(
                  "eg8+oK42kZLgmLD+ECA5Y7E7+3ANZEa6jiTcZJqA4D75VTlqYko9oE6Y3RWobFOU3whZkEE6eHJqswS4sK3ktD95v5WCyzCqJuz0nG4UhJi1PyDeNCc46CHEnXdG9Ls6ju56XRsVYtlob1bS+Oi+2E3SZNmWduA5UDDuxX0N61BQFF//0Cc/W6ffqVjnBb02DJ3ejGnQRpBJnd6Cr+RDr27U",
                  -1202061460
               )
            );
            var9.put(S.d("nlylih2vi1MmSGc8Sr4=", 823764791), true);
            var9.put(S.d("oCwBDhVVvjFwMRXD", 1563540799), true);
            this.overlayPlayers.put(var8, var9);
            Recovered_2s.async(() -> {
               String[] var4x = Recovered_3u.convertPlayer(var1);
               String var5x = var4x[0];
               if (var5x != null && !var5x.isEmpty()) {
                  String var6x = var5x.replace(S.d("jns=", -149287617), "");
                  if (this.overlayPlayers.containsKey(var6x)) {
                     this.overlayPlayers.remove(var8);
                  } else {
                     this.overlayPlayers.remove(var8);
                     var9.put(S.d("jntYhUt2fm4=", -1249475451), var5x);
                     this.overlayPlayers.put(var6x, var9);
                     this.onPlayerAdd(var6x);
                  }
               }
            });
            this.sortOverlay();
         }
      } catch (Exception var7) {
         Recovered_2s.log(
            S.d("36SIDT97luAVp6SCI9sOF8J9COeQFComOCfs4OqhgNeT/B72DnsYqBjg9fv7nz7r", -1672673106)
               + var1
               + S.d("nJdRkwIs0Cr2ITqmT/Pwcjwh2gK7DQagRNU=", -1931395424)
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
            if (Boolean.TRUE.equals(var4.get(S.d("ZY3RBEnoRkkB/NTECtw=", 1364379605)))) {
               Object var5 = var4.get(S.d("dLE0xYXobhTqspdKdqmJyw==", -236148055));
               if (var5 instanceof String && var5.equals(var1)) {
                  var2.remove();
                  break;
               }
            }
         }

         this.sortOverlay();
      } catch (Exception var6) {
         Recovered_2s.log(
            S.d("CeufXUL0h3arQhnu97AMoRLBNC9jzjrZ7G2XAeHxalBT6Yu8atoLmozhQFmWudB0fSy1uQ==", 2099891773)
               + var1
               + S.d("UknXlwiAwpscEXI84J5mC6qrsKWY/TFSKYDHC1vK", -1050078473)
               + var6
         );
      }
   }

   public void ovManualAdd(String var1) {
      Recovered_2s.async(
         () -> {
            String[] var2 = Recovered_3u.convertPlayer(var1);
            String var3 = var2[0];
            String var4 = var2[1];
            if (var3 == null || var3.isEmpty()) {
               String[] var5 = Recovered_3u.convertPlayerPlayerdb(var1);
               var3 = var5[0];
               var4 = var5[1];
               if (var3 == null || var3.isEmpty()) {
                  Recovered_2s.print(
                     S.d(
                           "8naWhLjLj2JooQcMg6OQkX5FZnJEqdDM9F2R62W9tCR9gyKWDpp5OmdG8wW0VB5VnYVH/My+st6VVxyC3ZNeXwbPplhRvtG1V0TCPHWGE2ZykMtF33qZjkRbuFXyxvhA",
                           1076716922
                        )
                        + var1
                        + S.d("cYGzVgp6", 1410206645)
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
               var8.put(S.d("XGr+GS1gM4cGVX97", -171861925), true);
               var8.put(S.d("vKkGmm2icsI3KQXwA47wpw==", 1647519489), var6);
               this.addToOverlay(var11, var8);
               this.onManualPlayerAdd(var11);
               Recovered_2s.print(
                  S.d("8Rem41ICEWXG2Ulaj7gtDbk2sfEPHxN47ygALjW7g+mT8PPsmdAFTPMlzD7863uFJ7yJulfvl/E2oXHu0SL8KvBY+yXv3gaQ", -370967472)
                     + var6
                     + S.d("xtQrTUUBsm/y696aFTuqAxyFmfACjlx0nB3454s/pUjGeLBo", -1177105074)
               );
            }
         }
      );
   }

   public void ovHide(String var1) {
      this.ignoredPlayers.put(var1.toLowerCase(), "");
      Recovered_2s.print(
         S.d("dpgd42Avep2Lm0ob8qZbBwIihgo5PP4EPsPx/xub8NyUMtYNhNw6cqGPn0Gyi2pOpvAgBYDTQXE=", 1013631789)
            + var1
            + S.d("CKhY9s3XqIeZkS2gWa897VyKo3/KbfiJPovbPXwpr+baBA==", 1324235370)
      );
   }

   public void ovClearHidden() {
      int var1 = this.ignoredPlayers.size();
      this.ignoredPlayers.clear();
      Recovered_2s.print(
         S.d("rLFJO0IV0htPGLrow9WP6LkEKIzi37mVdZvsXsn5W7zeDfppHzLYaUo2LxK+k2u9/Cw1Y38F5ptStFBBm7S5ZKwYBqnWbc7e+CMPYA==", -756738387)
            + var1
            + S.d("v6qhbA+/GiwiTeaBjHOjNVZV", 1113636770)
            + (var1 != 1 ? S.d("BIR+9A==", -1836957613) : S.d("rjg=", 482502751))
      );
   }

   public void ovReload() {
      ConcurrentHashMap var1 = new ConcurrentHashMap<>(this.overlayPlayers);
      this.clearMaps();

      for (String var3 : var1.keySet()) {
         if (var3.charAt(12) != '4') {
            this.addToOverlay(var3, (Map<String, Object>)var1.get(var3));
         } else {
            this.addPlaceholderStats(var3, String.valueOf(((Map)var1.get(var3)).get(S.d("b9K/5ukkAwOhAE9U", 1455145955))), true);
            this.addToPlayers(var3);
            this.onPlayerAdd(var3);
            ConcurrentHashMap var4 = new ConcurrentHashMap();
            var4.put(S.d("EbHYl/g6OL0F0VNGCFZobg==", -332483805), String.valueOf(((Map)var1.get(var3)).get(S.d("uYOatMGZZ5azR1gilGrJqA==", -161726206))));
            this.addToOverlay(var3, var4);
         }
      }

      this.overlayTicks = 5;
      Recovered_2s.print(
         S.d("BdtfCDThGfCG1LRznMFTkBrxOMDT/feQVH1uevThyrACwPu1fl6r/Mk4mIRfaEaNpz4LYTINESL/GHCdSK7l6PUZvAS7BN+FAKHPRSih", -1021372720)
            + var1.size()
            + S.d("P6yVgdy7dAUQX7uQPHxgJAmc", -1724364670)
            + (var1.size() != 1 ? S.d("I+c=", -1019149296) : "")
            + S.d("W1o=", -1188321000)
      );
   }

   public void ovClear() {
      int var1 = this.overlayPlayers.size();
      this.clearMaps();
      this.overlayTicks = 5;
      Recovered_2s.print(
         S.d("+CJga+3JnvtmRwZRmcmK5jL7YBj6w+D8nH4pz3PGoQ/AnbU4SjCKost/9WL22t/e3k5DNDfX5tpqJ++2fW8iglEHUnQRSxoYvyBgOA==", -1509498159)
            + var1
            + S.d("+Zca62uL95Jv9icss/U8VLm6", -653726083)
            + (var1 != 1 ? S.d("n7Q=", 1495430679) : "")
            + S.d("Lhg=", -558378684)
      );
   }

   public void ovSetKey(String var1, String var2) {
      switch (var1) {
         case S.d("Haorh9bGMnRJ1k/87BMu/9oHINE=", 521820907):
            String var5 = this.hypixelKey;
            this.hypixelKey = var2;
            this.config.setHypixelKey(var2);
            this.onHypixelKeyChanged(var5, var2);
            break;
         case S.d("oGQUxZqQGNdtZ8qd60XZMFQC", -1193577747):
            this.urchinKey = var2;
            this.config.setUrchinKey(var2);
            break;
         case S.d("WbiCQ9abFbPv7OyIzMLklrRz", 141314881):
            this.seraphKey = var2;
            this.config.setSeraphKey(var2);
            break;
         case S.d("1s7JRs1REHh7DVtvYg+27Lnm", -939147011):
            this.auroraKey = var2;
            this.config.setAuroraKey(var2);
            break;
         default:
            return;
      }

      Recovered_2s.print(
         S.d("vulFxJUg/gu7dFg5W8QO4YfZ7pb5mTZQo6olKFA7TgeI0DN85r4mkQcLerzcGOsQ8GofU/Q/TBo=", -814515204)
            + var1
            + S.d("Wbyu8P2U7uY4AuEuJDCARKBoOH7uggoHFFLQCEnrx5D7KNZYWT8y0o0pk7o=", 641076003)
      );
   }

   static {
      TEAM_ORDER.put(S.d("AUw=", -1266823990), 7);
      TEAM_ORDER.put(S.d("FnM=", 1358405941), 6);
      TEAM_ORDER.put(S.d("hlI=", -2015197598), 5);
      TEAM_ORDER.put(S.d("ido=", 1332196632), 4);
      TEAM_ORDER.put(S.d("dWQ=", 1986185801), 3);
      TEAM_ORDER.put(S.d("eJI=", 505309100), 2);
      TEAM_ORDER.put(S.d("egE=", 303797634), 1);
      TEAM_ORDER.put(S.d("rEY=", -1653497070), 0);
   }
}
