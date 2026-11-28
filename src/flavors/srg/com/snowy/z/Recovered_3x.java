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

public final class Recovered_3x {
   private static final Map<String, Integer> TEAM_ORDER = new HashMap<>();
   private final Recovered_1w config;
   private final Map<String, Map<String, Object>> overlayPlayers = new ConcurrentHashMap<>();
   private final Map<String, Map<String, Object>> statsCache = new ConcurrentHashMap<>();
   private final Map<String, String> ignoredPlayers = new HashMap<>();
   private final Set<String> safelist = ConcurrentHashMap.newKeySet();
   private final List<String> currentPlayers = new ArrayList<>();
   private final List<Recovered_34> columns = new ArrayList<>();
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
   private String sortBy = S.d("ogXCcJQVoxYHbS0G63uLRlv7", -676899578);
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
   private static final String LOCAL_QUEUE_URL = S.d("epnd2OhoIjbMf9olVfqyCnlTx/8LdTtkCzWRYhnLOk3RfvZTS1VJNMw+BkGJJfKsTQYCqWge", -1978299023);
   private final Comparator<String> comparator = this::compareUuids;
   private static Recovered_3x instance;
   private boolean firstEnable = false;
   private boolean announcedKeys = false;
   private boolean keysLoaded;
   private final Map<String, String> realToRow = new ConcurrentHashMap<>();
   private static final String TEAM_LETTERS = S.d("YVbgaU7zianzqz9OQUEuag==", -1361603422);
   private String parsedLobby = "";
   private String pendingLobby = "";
   private int pendingLobbyTicks;
   private int statusMisses;
   private static final int SETTLE_TICKS = 20;
   private boolean replayLatched;

   public Recovered_3x(Recovered_1w var1) {
      instance = this;
      this.config = var1;
      this.shown = var1.shownProp();
      this.initColumns();
      this.reloadKeysFromConfig();
      this.loadSafelist();
   }

   public static String tabStats(UUID var0) {
      Recovered_3x var1 = instance;
      if (var1 != null && var0 != null && j.active()) {
         Map var2 = var1.overlayPlayers.get(var0.toString().replace(S.d("HNM=", -886398293), ""));
         if (var2 == null) {
            return null;
         }

         StringBuilder var3 = new StringBuilder();
         Object var4 = var2.get(S.d("sNNKJADfvHs=", -298829812));
         Object var5 = var2.get(S.d("pOgMpgdhks0=", 1615366676));
         if (j.showStar() && var4 != null && !var4.toString().isEmpty()) {
            var3.append(' ').append(var4);
         }

         if (j.showFkdr() && var5 != null && !var5.toString().isEmpty()) {
            var3.append(' ').append(var5);
         }

         if (j.showTags()) {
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
      FontRenderer var1 = Minecraft.func_71410_x().field_71466_p;

      for (r.ColumnDef var3 : r.COLUMNS) {
         float var4 = var1 != null ? var1.func_78256_a(var3.header) : var3.header.length() * 6;
         this.columns.add(new Recovered_34(var3.display, var3.header, var3.key, var4));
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
         Recovered_2t.print(
            S.d(
               "VamAyHyi0tzNm0u7Y6M6+iCk0ZixZLd4GfPmLfR2oxuHl64i+lVVIMt4RWGawed3nwZ/IAs0DXQBYSeF7oaEkHM0ZXu7jhY4p5cQZWTOhviFEsA7tUhZIH/5TotjqJ8Ox65RMkwvug9ldL7WKZM=",
               -349169167
            )
         );
      }

      if ((this.hypixelKey == null || this.hypixelKey.isEmpty()) && !this.config.isKeylessMode()) {
         Recovered_2t.print(
            S.d(
               "4nHvhMFBBiOVCRQaDD75o9N34LDfr6kEbbelyTy3jalatgI4n5j5THoDXRmVyo+dx4AKJmd8zto59hErTjuZOQVIPMP5EP87O94HjMxobl3WJ2S3z7SPkuf7EFqLp1Rvyy72fAy0buuBVp2mqbUwyfL1QSxFIODmKq8u0pM+FVteDIgVUjOz9VFLaulx1j/E8iX3yypwr+jdMmEkgiX1mQomAKASbYRG6leqlPjYbjCFTNyyxDwxMJ9XMfgO6duQpqU=",
               -834273848
            )
         );
      }

      if (this.seraphKey == null || this.seraphKey.isEmpty()) {
         Recovered_2t.print(
            S.d(
               "dYdlSbRR9HATQrbBzrFwQSU7PxU6K5OLjl6bNE2Z8U4FQtnuKXZcPVHWSbHiEbEVppgmmsKQec+8XGvi3FRheHdBwabODAgJ38jczJnxPNpvkMo3PXpYXI/GffGMguo0GbmEqAsVhn1JL++Nb7E=",
               -2000483121
            )
         );
      }

      if (this.auroraKey == null || this.auroraKey.isEmpty()) {
         Recovered_2t.print(
            S.d(
               "I5C9bJJILybnJsYUSWK++v4mzExwO9Lm+Ke0SIcrTPo1wGhLvQC94yVK62dlxdGg5+sCQxi339tZhsxHcVCkAODvHbN1omlgNlbb/DZ9eATVF+Yt1ekceslEC4fq0uhpEe0TP5VfWY49kZBD478=",
               1026624491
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
      this.showHeads = this.config.isColumnEnabled(S.d("FbvOR/5wkZBZ37jJxai318TIo+h8yS3v", -1611892422));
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
      FontRenderer var3 = Minecraft.func_71410_x().field_71466_p;
      int var4 = var3 != null ? var3.field_78288_b : 9;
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
      Recovered_2v.handleRecentGames(this.hypixelKey, var1, var2, this);
      Map var3 = this.overlayPlayers.get(var1);
      String var4 = var3 != null ? String.valueOf(var3.get(S.d("GgZtSxVUFRB9TWessTaCgQ==", -1285351597))) : "";
      Recovered_1s.handleUrchin(this.urchinKey, var1, var4, var2, this);
      Recovered_1s.handleUrchinMonthly(this.urchinKey, var1, var4, var2, this);
      Recovered_1s.handleUrchinDaily(this.urchinKey, var1, var4, var2, this);
      this.handleClient(var1);
      Recovered_31.handleSeraph(this.seraphKey, var1, var2, this);
      i.handleAurora(this.auroraKey, var1, var2, this);
   }

   public void onManualPlayerAdd(String var1) {
      this.statsCache.remove(var1);
      this.onPlayerAdd(var1);
   }

   private void handlePlayerStats(String var1, int var2) {
      Recovered_2v.handlePlayerStats(this.hypixelKey, var1, var2, this);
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
         Recovered_2t.print(
            S.d(
               "0Ji5hNp77xISx7tzTcDlX4T1SbJ9D4sO4quyv1iK0GZRveuZFXvaiX33ZMReTErS1JYLnUwtkJCv/Y393UzlLVlwYaHFSgvoI5Wx44vJiVXS3iwledYBgT0WBAeYIj3Uab3KVXhzq6Y8i9f4RgtuXmHpWEx7IdFjwWvH7Neu8bZpsEkH++/qoOJ99aCnY29fLgAtYT9unpnJ6k2T",
               264531748
            )
         );
      }
   }

   public static String withRealName(String var0, Map<String, Object> var1) {
      Object var2 = var1.get(S.d("dyjV02ARCJEfXnQqDKVfsg==", -1969377088));
      return var2 == null ? var0 : var0 + '§' + S.d("rSnhSqsS", -262998536) + var2 + '§' + S.d("tcZ59A==", 961014411);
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
         Minecraft.func_71410_x().func_152344_a(this.config::save);
         if (this.isOverlayVisible()) {
            Recovered_2t.print(
               S.d(
                  "Gr0mDrJjVph2x2J0qiZOREKAWMUqxu9cS9VlQXAe3q1zPoYlKEZndruMAduW67made4nbH6PpO5aTqm2vOia1wBSiY6yyyZHF/9BBsNxCD2EK4edEPNxlPUd1JwbUZd7hhWbM04SE9eXL3uHFl7q8w0hjP78rdh1snhIPWERhwU5NYcgT9s8QdRbMZ6h/Oct4UGOegM8iam4uDXVmkZifONUMNtgkCgcsuICbxQrDdawevLA9Qsm6MbtkIWPQLkBsMbll/mNkCzXAIq+V2bjg4LJt8/iNxel49oLihLjBRhCfR9JySuHI67cKmMdJOT5WSB6em9XGQP9zvnPRpOm+TbUeqi+jcGFOBxVD2/s5p1whTRqjCSx32BoNE6iN8vD",
                  522231414
               )
            );
         }
      }
   }

   public Map<String, Map<String, Object>> getStatsCache() {
      return this.statsCache;
   }

   public List<Recovered_34> getColumns() {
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
         var3.remove(S.d("+WxqTMS6ufuBjEza65nK5g==", 296122450));
         var3.put(S.d("q2rGUuxwPZEsT/GI", 1309752659), true);
         Object var4 = var3.get(S.d("33Fyx/mRPUZAyE46QcpKpQ==", 331963239));
         if (var4 != null) {
            var3.put(S.d("Pd/EO+klG2FQ8jrZ", -1046441035), Recovered_3w.color(S.d("ZkJbZg==", -783286773) + var4));
         }

         var3.put(
            S.d("bgf80To9BMs5roQYQIkDrjyxaa4=", 972313342),
            S.d(
               "ypuSZ8eBiT3AwwUZLJrrOsJh92OclcgF2Dy6kxmaebVMXBQuWjnpIRpbgVdi80pAb0BwQue4qu62R5+wwTJcWrl4jVcSl+xo8Ixo5E6S247Ro/tjU65J17KArv+ZwR7JvvoGQO5Naju5wKghMpDvMgXvGQMWsb8GNl3cyyomy5O+600kMxhk1u/7bGm9XV8QrOlZT+eGtz+m2RRruQH7JTQS",
               -1286290746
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
         Recovered_2v.handleRecentGames(this.hypixelKey, var1, var4, this);
         Recovered_1s.handleUrchin(this.urchinKey, var1, var2, var4, this);
         Recovered_1s.handleUrchinMonthly(this.urchinKey, var1, var2, var4, this);
         Recovered_1s.handleUrchinDaily(this.urchinKey, var1, var2, var4, this);
         this.handleClient(var1);
         Recovered_31.handleSeraph(this.seraphKey, var1, var4, this);
         i.handleAurora(this.auroraKey, var1, var4, this);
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
      if (var1.contains(S.d("09gscQ==", 1382116221))) {
         return S.d("vCg=", 1492124241);
      } else if (var1.contains(S.d("66Zz0Q==", -2054651387))) {
         return S.d("DAI=", -720795158);
      } else if (var1.contains(S.d("1pBM7A==", -1068118408))) {
         return S.d("qtI=", -1103055589);
      } else if (var1.contains(S.d("xZZsZQ==", -2034166328))) {
         return S.d("ZqM=", 957122855);
      } else if (var1.contains(S.d("QW0Cew==", 2093677567))) {
         return S.d("+Kw=", -1161456186);
      } else if (var1.contains(S.d("0783HQ==", 1819549510))) {
         return S.d("hIA=", -1591337513);
      } else if (var1.contains(S.d("DN6tVg==", -1050584313))) {
         return S.d("oaY=", 318635048);
      } else {
         return var1.contains(S.d("8AxCzQ==", 1282853534)) ? S.d("NK0=", -1789449328) : "";
      }
   }

   private String getSelfTeam() {
      String var1 = Recovered_2t.getPlayerUuidNoDashes();

      for (NetworkPlayerInfo var3 : Recovered_29.getNetworkPlayers()) {
         if (Recovered_29.getUuid(var3).replace(S.d("uz4=", 1451406650), "").equals(var1)) {
            return this.parseTeamColor(Recovered_29.getDisplayName(var3));
         }
      }

      return "";
   }

   private String getTeamForUsername(String var1) {
      for (NetworkPlayerInfo var3 : Recovered_29.getNetworkPlayers()) {
         if (Recovered_29.getName(var3).equalsIgnoreCase(var1)) {
            return this.parseTeamColor(Recovered_29.getDisplayName(var3));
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
      String var2 = Recovered_29.getUuid(var1);
      if (Recovered_29.getPing(var1) < 0) {
         return true;
      } else if (Recovered_29.getName(var1).length() < 2) {
         return true;
      } else if (var2.charAt(14) != '4' && var2.charAt(14) != '1') {
         return true;
      } else {
         String var3 = Recovered_29.getDisplayName(var1);
         if (this.overlayTicks < 80 && var3.startsWith(S.d("WTrJug==", 219061989)) && !var3.contains(S.d("etQ=", -1511323437))) {
            return true;
         } else {
            return !this.showYourself && var2.equals(Minecraft.func_71410_x().field_71439_g.func_110124_au().toString())
               ? true
               : this.status == 3 && !var3.contains(S.d("9mk=", 505445528));
         }
      }
   }

   private void addPlaceholderStats(String var1, String var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      for (Recovered_34 var6 : this.columns) {
         if (var6.enabled) {
            String var7 = var6.key;
            if (!var7.equals(S.d("nntsIwh343g=", -2023849884))) {
               if (var7.equals(S.d("WZDQULlxsSEg4Yov", 1565305601))) {
                  if (var3) {
                     var4.put(var7, Recovered_3w.color(S.d("OoQ2GQ==", 605524431)) + var2);
                  }
               } else if (var7.equals(S.d("ZWAw8Q84OC05rlPZ5yogUEqLCPs=", 536556953))) {
                  if (this.showHeads) {
                     var4.put(
                        S.d("ZzQtaCH6tyWnbaXH96fEdM4fSKg=", 236378640),
                        S.d("YoRZcvpWj1KuxRPJG2NRwY5R6JJgitnqMV/D711mhwnvDyatI02ug+xKMqdpao3ysSSjw+d/1/8M5Q==", 1386889398)
                           + var1
                           + S.d("IUcDf8/HoagYfFe7G5w2NXCP/3iCPpn+Y1cn+KdH6ZR13GtFi12fOQ==", -332430678)
                     );
                  }
               } else if (var7.equals(S.d("9HE5mn+jmwSymBy0", -1338486640))) {
                  var4.put(var7, "");
               } else {
                  var4.put(var7, S.d("uWa2SpCF", -263251598));
               }
            }
         }
      }

      var4.put(S.d("EoJA88GPXU2zONp/BMvqD5YH", 212691336), (int)(Recovered_2t.time() / 1000L) * -1);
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
         Recovered_2t.log(S.d("M6Y45ckDZv9OXj07xx5SwwbnI+uWSoA1G8OopN0ypVRii65nzvetQHqHUQFXdA==", -1426121685) + var4);
         if (this.isOverlayVisible()) {
            Recovered_2t.print(
               S.d(
                  "RBcN/5vLExSUST5OWJStTGveofvgo87C+0y6nXLK3BP+lXXAoNLKrmUULBMKL3IbRwjSW4d3RL4yrdHCHtb/tCMpyUlXvCKUXxK6Dcx6VwOTDijgX9O/CGNnhpqp5L3W/4FKxJG8tMGuNjedxCND8dIEM7yjehupsAO9WWMawHyZkgqNtW7N4OWtX0Vcu0Le",
                  879252235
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
         boolean var5 = var3 != null && Boolean.TRUE.equals(var3.get(S.d("CRdslXehGYzS3g7h", 469179271)));
         boolean var6 = var4 != null && Boolean.TRUE.equals(var4.get(S.d("Zt2+yu7FeOO24vFC", 1301797781)));
         if (this.sortBy.equals(S.d("MgQwO06yzSWCAyrGdL+I9OEz", -1295555186))) {
            return this.compareByTeams(var3, var4, var5, var6);
         }

         if (!this.sortBy.equals(S.d("1C45LVSbWmAKM0oB20Q+c94k", 1909175187))) {
            if (var5 && !var6) {
               return this.ascending ? -1 : 1;
            }

            if (!var5 && var6) {
               return this.ascending ? 1 : -1;
            }
         }

         String var7 = var3 != null && var3.get(this.sortBy) != null ? var3.get(this.sortBy).toString() : S.d("eM8=", 339520891);
         String var8 = var4 != null && var4.get(this.sortBy) != null ? var4.get(this.sortBy).toString() : S.d("esU=", -822665679);
         var7 = var7.replaceAll(S.d("5UFT5w==", -1913997433), "");
         var8 = var8.replaceAll(S.d("FjpfTw==", -1520459162), "");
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
         Recovered_2t.log(
            S.d("TL9Jr5wL8GrHQBxZg13+qnSlX45qFXSxUb1NiFe8kPwkxfW5BmAKYoT43GEmdt2REE4Kqw==", -918636214) + var1 + S.d("YqmWtthxikI=", 1916396466) + var2
         );
         return this.ascending ? -1 : 1;
      }
   }

   private static String extractUsername(String var0) {
      String[] var1 = var0.split(S.d("XK4=", -2069335161));

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         String var3 = Recovered_3w.strip(var1[var2]);
         if (var3.length() == 1 && S.d("R4DiFeH9REnIfJHvQDBi2A==", 102902121).indexOf(var3.charAt(0)) != -1) {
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
         Object var5 = var1 != null ? var1.get(S.d("a1Q9Pxblfcz5l567TlVjTAD+", 1353980072)) : null;
         Object var6 = var2 != null ? var2.get(S.d("sZ8ejA0G+krfNOeIcR7QcP4b", -480203641)) : null;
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
         Recovered_2t.log(S.d("pIXuyvyr+RkccnfHQjr90Mcp7dUdqdYFKLA1VXuyNXK1asv0asbjzthHK4nw8E8Exs8=", 1128688445) + var22);
         return 0;
      }
   }

   private double getPlayerIndex(Map<String, Object> var1) {
      if (var1 == null) {
         return 0.0;
      }

      Object var2 = var1.get(S.d("T9VNCsitJeCGbrZZ0WwDsuBN6jI=", -1654401188));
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
            Object var6 = var5.get(S.d("Kc4MQ5HZXNdz0J78KmFyTz+W", 1282552357));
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
            Object var4 = var3.get(S.d("L+07QGPcKQXCDjzS3ja9rKG0", 1185744783));
            if (var4 != null && var4.equals(var1) && Boolean.TRUE.equals(var3.get(S.d("AElYL5H7fAsRTPZe", 1726659679)))) {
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
            return S.d("mnqZvdOqgcpxswStrFw=", -1951634865).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         }

         int var2 = var1.size();
         if (var2 < 7) {
            return -1;
         }

         if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("0VFgVpC61kKIPyiJ74eQjg==", 1809695884))) {
            return -1;
         }

         String var3 = Recovered_3w.strip((String)var1.get(1))
               .replaceAll(S.d("bTKxlpSUeOh9AwGTWY8ubKuegF3rlEPy", -460061784), "")
               .split(S.d("EVNtcg==", -1840175959))[1]
            .trim();
         if (var3.charAt(var3.length() - 1) == ']') {
            var3 = var3.split(S.d("Pbo=", -1357173420))[0];
         }

         this.parsedLobby = var3;
         if (var3.charAt(0) == 'L') {
            return 1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("PU8c70l1dpDe8DPp", 1360168076))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("kr5AwkH5zcUC7YQm4UU=", -563239291))) {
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
            return S.d("b5u8V8hSxHxv2SGrcVg=", 1689457189).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         } else if (var1.size() < 7) {
            return -1;
         } else if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("O7VvZmu7f2uNlPUP7YYmFQ==", 964885877))) {
            return -1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("hB2E3b7t7c9C3tOx", -801869670))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("lWGpsyj5IoVa/L4TOas=", 1134853316))) {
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
         String var3 = Recovered_3w.strip(var2).replaceAll(S.d("zZY3EumYBP3y17IDhVhoFHyiHtFbfdmJ", 1693053869), "").trim();
         if (var3.startsWith(S.d("CYWHTItK4vNVmOFdeSo=", 1410148840)) || var3.startsWith(S.d("v0uywIc9dSgW5khf+wJJjajolDE1nQ==", -1188561131))) {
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

            if (!var2.startsWith(S.d("zRKVI3ZWJi6E8xyRbkiTnmdruObUFUg6", 801478463))) {
               return 20;
            }

            String[] var3 = var2.split(S.d("YoU=", -1924690514));
            String var4 = var3[var3.length - 1];
            return !var4.endsWith(S.d("xlU=", 590193536)) ? -1 : Integer.parseInt(var4.substring(0, var4.length() - 1));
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
      FontRenderer var4 = Minecraft.func_71410_x().field_71466_p;

      for (Recovered_34 var6 : this.columns) {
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
                           if (var8.equals(S.d("C7xbzF/DO1g=", 1075612330))) {
                              StringBuilder var29 = new StringBuilder();

                              for (String var18 : this.tags) {
                                 Object var19 = var13.get(var18);
                                 if (var19 != null) {
                                    var29.append(var19);
                                 }
                              }

                              var26 = var29.toString();
                           } else if (!var8.equals(S.d("/XCJGEVX9tIGopXe", 1325566369))) {
                              var26 = var14.toString();
                           } else {
                              var26 = "";
                              if (this.showTeamColors && this.status == 3) {
                                 Object var28 = this.showTeamPrefix
                                    ? var13.get(S.d("PpYXn2ErHkS2wjEjA9ehonfkcyua8zk+TK4=", -1978116306))
                                    : var13.get(S.d("qdmHzcqfYbIm7p+Fq3UNLCzXpJ6xAmgq8PPBlCF2", -1150931097));
                                 if (var28 != null) {
                                    var26 = var28.toString();
                                 }
                              } else if (this.showRank) {
                                 Object var16 = var13.get(S.d("RX4BeVB50X6HH0Q0LULQP9yCc71VCGuQC3PGcZI9Eig=", 1780916473));
                                 if (var16 != null) {
                                    var26 = var16.toString();
                                 }
                              } else {
                                 Object var27 = var13.get(S.d("MfR9LXBY3/9VoPXRKg5/Mu9SFsW+mMlmn2V5wdz3fBfS49SgaAQQDgaX", 1975270972));
                                 if (var27 != null) {
                                    var26 = var27.toString();
                                 }
                              }

                              if (var26.isEmpty()) {
                                 var26 = var14.toString();
                              }

                              var26 = withRealName(var26, var13);
                           }

                           float var30 = (var4 != null ? var4.func_78256_a(var26) : var26.length() * 6) * this.textScale;
                           if (var8.equals(S.d("fOnmmEbFwmstCF45jS69PZk0iCc=", 427827983))) {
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
         long var1 = Recovered_2t.time();
         if (var1 - this.lastRequestTime >= 1000L) {
            Recovered_2t.async(this::requestUsernamesFromApi);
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
      String var3 = Recovered_2t.getPlayerUuidNoDashes();
      String var4 = this.hideTeammate ? this.getSelfTeam() : "";

      for (NetworkPlayerInfo var6 : Recovered_29.getNetworkPlayers()) {
         long var7 = Recovered_2t.time();
         String var9 = Recovered_29.getUuid(var6).replace(S.d("ZYM=", 889032970), "");
         String var10 = Recovered_29.getDisplayName(var6);
         if (!this.showYourself && var9.equals(var3)) {
            this.removeFromOverlay(var9);
         } else if (!this.hideTeammate || this.status != 2) {
            String var11 = this.parseTeamColor(var10);
            int var12 = TEAM_ORDER.getOrDefault(var11, 99);
            if (!var10.startsWith(S.d("CB30bg==", 1188960120))) {
               String var13 = Recovered_29.getName(var6);
               if (this.ignoredPlayers.containsKey(var13.toLowerCase())) {
                  this.removeFromOverlay(var9);
               } else if (this.hideTeammate && !var4.isEmpty() && var11.equals(var4) && !var9.equals(var3)) {
                  this.removeFromOverlay(var9);
               } else {
                  var1.put(var9, true);
                  if (!this.isBot(var6)) {
                     if (this.isInOverlay(var9)) {
                        if (this.status == 3 && !this.teams.containsKey(var9) && var10.contains(S.d("VZs=", 700887834))) {
                           this.teams.put(var9, var10);
                           HashMap var20 = new HashMap();
                           var20.put(S.d("zXYUq1u8UrR76yp3LaGApTLbGdNYDVGtqTw=", -6186604), var10);
                           var20.put(S.d("XBieCtM6EqKLtvhMAjAr7p8XJhbt8QdfaYGxZZmx", -1783963820), extractUsername(var10));
                           var20.put(S.d("xAlOl28kGDdbe3jzhwsvJiIm", 13503127), var12);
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
                        var16.put(S.d("ZGEX9DzjqnY=", -1367149487), var15);
                        var16.put(S.d("7hBS5UdBX295ttsLNyQpkBOL", 570770980), var14.size());
                        var16.put(S.d("zRFLZdiR4H1lVNCd", -1165723363), var10);
                        var16.put(S.d("xIuS+jZo9LYQa1MhzT+VpQ==", 448998181), var13);
                        if (var9.charAt(12) != '4') {
                           var16.put(S.d("o/QH+VciHH73tgC3I5W5OsVJ", -1997674597), (int)(Recovered_2t.time() / 1000L) * -1);
                           var16.put(S.d("X9kDLLH+bh3nSqaf", 289226062), true);
                           var16.put(S.d("oQ43+5sLx0FWQfK7", 2105887972), Recovered_3w.color(S.d("pK1OJg==", 1508310514) + var13));
                           var16.put(
                              S.d("jkeqZA6kujfn81mg+AmPC/LSLgY=", -1952989915),
                              S.d(
                                 "kz6R/H50loryh0lCJhsOGEAf9/mwTDt2nl8V2pR1/yHIAu0nuU4rm5uwq3tFvikYubVq2UZNuKhZOV+u0BB54iy/aeUfSzhLDETM67+jJExaV8AzkhoR0gSWR7kjcOH055EB+7sGhkExKu4Y6JacyfpQVHk9jU615HC09jgUDP8pArZDoPzKVY40QrtoHDWTaYodRR0nBMV/nFxChRNOBO8l",
                                 1276026637
                              )
                           );
                           this.overlayPlayers.put(var9, var16);
                           this.sortOverlay();
                           String[] var17 = Recovered_2l.fromProfile(var6.func_178845_a(), var13);
                           if (var17 != null && Recovered_2l.shared(var17[0], var17[1], var13, var9, this)) {
                              var17 = null;
                           }

                           if (var17 != null) {
                              Recovered_46.handleKnown(this.hypixelKey, var9, var13, var17, S.d("xy1glgZnEYQ=", -1477285956), this.getLobbyEpoch(), this);
                           } else {
                              Recovered_46.handleNick(this.config.getBedlifyKey(), this.hypixelKey, var9, var13, this.getLobbyEpoch(), this);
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
            if (!var1.containsKey(var19.getKey()) && !((Map)var19.getValue()).containsKey(S.d("MTMo8vGYot4AYE0U", -1705184844))) {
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

      for (NetworkPlayerInfo var2 : Recovered_29.getNetworkPlayers()) {
         if (Recovered_3w.strip(Recovered_29.getDisplayName(var2)).contains(S.d("UJf4ApALVzkWkWeF7K83mA==", 1700862375))) {
            this.replayLatched = true;
            return true;
         }
      }

      List var3 = Recovered_36.getScoreboardLines();
      if (var3 != null && !var3.isEmpty()) {
         String var4 = Recovered_3w.strip((String)var3.get(0)).replaceAll(S.d("g3Q8noz2ohM61jc/gRcz91tdC3mnUZlI", 473594188), "").trim();
         if (var4.toUpperCase().startsWith(S.d("dIMcObiFZqJxMegU", -1189740668))) {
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
      Minecraft var1 = Minecraft.func_71410_x();

      for (NetworkPlayerInfo var3 : Recovered_29.getNetworkPlayers()) {
         String var4 = Recovered_29.getName(var3);
         String var5 = Recovered_3w.strip(Recovered_29.getDisplayName(var3));
         if (var4 != null
            && var4.matches(S.d("0AagUxfqC+607byHe7nu2Q==", -134189266))
            && !var5.contains(S.d("YzD5jX/ZoZy52SFJAq/FDw==", -703050316))
            && (var1.field_71439_g == null || !var4.equalsIgnoreCase(var1.field_71439_g.func_70005_c_()))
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
      if (var2.contains(S.d("Al8YGo5n7Saw4n/mCW6nMY5iDAA=", 378785451))) {
         String var3 = var2.trim().replaceAll(S.d("TNwCiRqXXQFHE6kOGuqNl3kslCNMsYWpRKcZohRbH8c6zw==", 1852075099), "");
         int var4 = var3.indexOf(32);
         String var5 = (var4 > 0 ? var3.substring(0, var4) : var3).replaceAll(S.d("Ft2tjUMBR314lg==", -1926150258), "");
         if (var5.matches(S.d("3A0cazadAovTN48J6O0nUg==", 316812883))) {
            this.safelistVictim(var5);
         }
      }

      if (this.isOverlayVisible()) {
         String var7 = Recovered_3w.strip(var1);
         if (this.status == 2) {
            String var8 = S.d(
               "v+gMG4wtdc/1pUMmShHCpGbcra0YEjW6f7lcUVWX0jQCTPFIbtYhZdzNpRQEZFF73g+WdYnis57tZ7wbJvNjSNyg7+3HPK+AAuOOC8Y0HAWn2ZIa0byoit8ALxbaMYnnY+B5IiD7ZXidxbNirVEZdA==",
               245941635
            );
            String var9 = var7.replaceAll(S.d("IYu4qicgCRy/i75sZibYwhVZO+cao/nLUnDMsP7xTBE=", 1383253330), "").trim();
            if (var9.matches(var8)) {
               String var6 = var9.replaceAll(var8, S.d("7ig7gw==", 1888363798));
               if (!this.chatPlayerExists(var6)) {
                  this.addChatPlayer(var6);
               }
            }
         }

         if (var7.startsWith(S.d("Me9FXFx4ORw37d4kVRWzuw==", 1593795277)) && !this.processingNetworkPlayers) {
            this.handleOnlineList(var7);
         } else {
            if (this.sortBy.equals(S.d("Sco/SE/VjxsLwzLttIOj0e/N", -31374553))
               && this.dowho
               && (
                  var7.endsWith(S.d("rkA=", 1517163618)) && var7.contains(S.d("WmpIpv5THwSywmHGjv36mI+FogI=", 1448272383))
                     || var7.startsWith(S.d("ZigkBQvCnOpe59aQrF9zbmm8+8XDUDvKy37U7d6igMp3WfeNMZI=", 1429748680))
               )) {
               this.dowho = false;
               Recovered_2t.async(() -> {
                  try {
                     Thread.sleep(500L);
                  } catch (InterruptedException var2x) {
                     Thread.currentThread().interrupt();
                  }

                  if (this.status > 1 && this.timeUntilStart() > 5) {
                     Recovered_2t.chat(S.d("6FRo27+GGug=", -30095995));
                  }
               });
            }
         }
      }
   }

   private void removeChatQueuePlayers() {
      for (String var2 : new ArrayList<>(this.overlayPlayers.keySet())) {
         if (var2.startsWith(S.d("DmGLcErsn6a1dA1UlsqKXW6adiPtrLbOwpwCjFbfBDDawk4qSlYaseL2Dc4=", -917145747))) {
            this.removeFromOverlay(var2);
         }
      }

      this.doColumns(false);
   }

   private static File safelistFile() {
      return new File(
         new File(Minecraft.func_71410_x().field_71412_D, S.d("YCUb5eSFP5x9dA==", -247638625)),
         S.d("MmW6M4rPAdZq1uml2O4AjEVuYkK/LWbA3jMdQ89o4CQSuot3UnG/+A==", 889907609)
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
      Recovered_3x var1 = instance;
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
         Object var4 = var3.get(S.d("1aLgJrVRh+B8gsJi/NAqtw==", 273049492));
         if (var4 instanceof String && var4.equals(var1)) {
            return true;
         }

         Object var5 = var3.get(S.d("yFE+RGN9/YIdGDaX", -2117919636));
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
      String var2 = String.format(S.d("f2B9yqkbkI7Y0XxNR4DVp+KBb9jxXxw990xcD1lXJSnt2gU03rGknFeTqCcvDQOqFssXa1Gj", 1533523373), Math.abs(var1.hashCode()));
      ConcurrentHashMap var3 = new ConcurrentHashMap();
      var3.put(S.d("5Gh18m0ZoOM=", -710539338), Recovered_3w.getSeenColor(1));
      var3.put(S.d("0LZkZgNm0HJBATijLgEPB2JV", 506795972), 1);
      var3.put(S.d("ZynanSMNY6+3j7ld", 1680895622), Recovered_3w.color(S.d("d+Q2dA==", 1920713587) + var1));
      var3.put(S.d("JzJauckGLwJzUrB/IhT+DQ==", 1056983625), var1);
      var3.put(S.d("XvNwtr7aNux/KO2eAtBtm16/", -1725600768), (int)(Recovered_2t.time() / 1000L) * -1);
      var3.put(
         S.d("VOArwEIofRd+rj8QeKbZffUt/+E=", 800596136),
         S.d(
            "Uyh3FtAxDy+qJgVKVTQQlsa6l9tCvCcBQTCKabHhDQ8G4HPBE5fkwEKKHieXkf6fTHJXKQfwIcvRURBgS/WJxInasDvi5vVPSUjPNJwtfuE+2X1enYzNvFLW2xCEoTp7L6JQ0UDf+ixdyOxgvtk2DJT9pe0dAfOqKPue14BUb74skCYxvCn8tEk1ZNfh3hpOeowaw4AYXKshUzsKlbt1AOkV",
            -1723102962
         )
      );
      var3.put(S.d("sfxDW9NYWcfbgG2xXhODCw==", 1255397705), true);
      var3.put(S.d("8JQ10Rh7aCxYicEz", -1737607655), true);
      this.overlayPlayers.put(var2, var3);
      Recovered_2t.async(() -> {
         String[] var4 = Recovered_3u.convertPlayer(var1);
         String var5 = var4[0];
         if (var5 != null && !var5.isEmpty()) {
            this.overlayPlayers.remove(var2);
            String var6 = var5.replace(S.d("Me4=", 88214850), "");
            var3.put(S.d("IsTyeXgFdss=", 1073728810), var5);
            this.overlayPlayers.put(var6, var3);
            this.onPlayerAdd(var6);
         }
      });
      this.sortOverlay();
   }

   private void handleOnlineList(String var1) {
      String[] var2 = var1.substring(8).split(S.d("JgQ7+A==", -186003248));
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3.put(Recovered_3w.strip(var2[var4]), var2.length - 1 - var4);
      }

      this.overlayPlayers.forEach((var1x, var2x) -> {
         Object var3x = var2x.get(S.d("F7zWNXM9n6LdQ+Qf", 618618549));
         if (var3x instanceof String) {
            String var4x = extractUsername(Recovered_3w.strip((String)var3x));
            Integer var5 = (Integer)var3.get(var4x);
            if (var5 != null) {
               var2x.put(S.d("jiZjEwc2mcwbKu2YW2Vza7jD", 1833834401), var5);
            }
         }
      });

      for (String var7 : var2) {
         String var8 = Recovered_3w.strip(var7);
         if (!this.isHiddenTeammate(var8) && !this.onlineListPlayerExists(var8)) {
            String var9 = S.d("gD9Tsrx6CYkTccYQ8hHH+3ZbHsWbIPvFzWTYO5ha2Nxu9ezPItYI69wEf6tZhSLc", -149110775)
               + String.format(S.d("0UDq4qqRoSEqPw==", 1612048603), Math.abs(var7.hashCode()) % 1000000000000L);
            ConcurrentHashMap var10 = new ConcurrentHashMap();
            var10.put(S.d("lHH5hhDbdEI=", 2095803230), Recovered_3w.getSeenColor(1));
            var10.put(S.d("6vYseb6gixQNVlTtUld4etiI", 1155449039), 1);
            var10.put(S.d("JqQCcHhFbi9QYg4y", 1848349898), Recovered_3w.color(S.d("UOrpSQ==", -1423038033) + var7));
            var10.put(S.d("E2wM8yQ29rEuVu7OTa9Q0g==", 63100717), var7);
            var10.put(S.d("HKk6DP6F02i92ph3ojYgxyI8", -539306160), var3.get(var7));
            var10.put(
               S.d("Q9eV1xhKVF0Pe+poWuHHsTEoLUY=", 80850254),
               S.d(
                  "7mTWWadn/ek9e9voBaUWPr9MpUYmpUUWDNotbFqJGj/uQ/vlZUoHKgFhXJvxhJ3GUPgwxOfreHbJvkujrjiAKmviRvXIdXOQBS73pka+6ZCivZza76JyFH1MQwHJn3BQIAT1mhpJqDTlnh6vMADUXfnLOmg6V5fi/XltN2oK3OXJ3ipiGra6ebS1emJ7E/HIy2XwyKBsr9NYhuVV74WzItx9",
                  965368745
               )
            );
            var10.put(S.d("kmRFIzsvo4PFSk2ohiLK1WdGuMzxEitzCzWulw==", 19456716), true);
            this.overlayPlayers.put(var9, var10);
            Integer var11 = (Integer)var3.get(var8);
            Recovered_2t.async(() -> {
               String[] var5 = Recovered_3u.convertPlayer(var8);
               String var6 = var5[0];
               if (var6 != null && !var6.isEmpty()) {
                  String var7x = var6.replace(S.d("u/A=", -664056722), "");
                  if (this.overlayPlayers.containsKey(var7x)) {
                     this.overlayPlayers.remove(var9);
                     Map var8x = this.overlayPlayers.get(var7x);
                     if (var8x != null && var11 != null) {
                        var8x.put(S.d("Sw6JwmaTXYmk0SBW7iO0H2rJ", -2112611299), var11);
                     }
                  } else {
                     this.overlayPlayers.remove(var9);
                     var10.put(S.d("KndEuDkwGq0=", 378629199), var6);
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
         Object var4 = var3.get(S.d("4j4dCbGMlBG1akFV", 370027800));
         if (var4 instanceof String) {
            String var5 = extractUsername(Recovered_3w.strip((String)var4));
            if (var5.equals(var1)) {
               return true;
            }
         }

         Object var6 = var3.get(S.d("T2w1lEz3PPZiD8prJIRwjg==", 797599512));
         if (var6 instanceof String && var6.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void requestUsernamesFromApi() {
      try {
         Recovered_5.RawResult var1 = Recovered_5.getRaw(S.d("/bNoTbLloX3WCfjW38Bkt3YuO9HoBwLdkvjCdW8zvPFd/g47SZ+n8jxGrU/hlY5e+LNWiPTk", 33941188), 2000);
         if (var1.code != 200 || var1.body.isEmpty() || var1.body.equals(S.d("32Cr2A==", -1307998599))) {
            return;
         }

         if (!var1.body.contains(S.d("AlUpsq+Db/lrS8blZjwkWFlG", -343168370))) {
            return;
         }

         int var2 = var1.body.indexOf(S.d("9KAB4j7e+5ETFgRAr9v9cxklyJf33Q==", 1613267046));
         if (var2 == -1) {
            return;
         }

         int var3 = var1.body.indexOf(S.d("FvE=", 683122227), var2);
         int var4 = var1.body.indexOf(S.d("oxA=", -1792624705), var3);
         if (var3 == -1 || var4 == -1) {
            return;
         }

         String var5 = var1.body.substring(var3 + 1, var4);
         String[] var6 = var5.split(S.d("Bz0=", 1858959742));
         ArrayList var7 = new ArrayList();

         for (String var11 : var6) {
            var11 = var11.trim().replace(S.d("Jp8=", -1289707354), "");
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
            Object var5 = var4.get(S.d("HOSUIiXzS8ZvnzcU", 557191624));
            if (var5 instanceof String) {
               String var6 = extractUsername(Recovered_3w.strip((String)var5));
               if (var6.equals(var1)) {
                  var2 = true;
                  break;
               }
            }

            Object var10 = var4.get(S.d("WYC22AIiu9uVWH+gfsh7Xw==", 595519754));
            if (var10 instanceof String && var10.equals(var1)) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            String var8 = String.format(S.d("F2OuShZLZmti4sTJjDYvCQvojYJ+oo7jweYrg3IQnwuOkvpJAM0xyRpxl5rMlIvIJdzGJtdj", 1198018329), Math.abs(var1.hashCode()));
            ConcurrentHashMap var9 = new ConcurrentHashMap();
            var9.put(S.d("fEx1NXYlv5A=", 2047833128), Recovered_3w.getSeenColor(1));
            var9.put(S.d("IpW9DcY/I1aI5UV9Dv5k0zjw", -930803303), 1);
            var9.put(S.d("dq3J6b598kE1mX4o", -773624194), Recovered_3w.color(S.d("qe3Oqw==", 1293603392) + var1));
            var9.put(S.d("e4iwtjC8lxsc234ayXV3MQ==", -1579593965), var1);
            var9.put(S.d("FGWpA530Qc4Ryq1L6kJzzFu0", 501565408), (int)(Recovered_2t.time() / 1000L) * -1);
            var9.put(
               S.d("bZ+3+pWKA7cQPs7LX30JcpB0QhQ=", -607134717),
               S.d(
                  "hAPRRiRA5gACs8e++J82Nobz3As2r6SOnQpiRcA6aCkyuv6FVjLdNQJQ5lcLq+nFUU4V28NawnJvJCliJI8AlmA5UiuJ/47Ez1OxkY6nVAN1Zihzh3cV1OVorraxEpN7v68Im0tqCc4b5d+5g/L8FM3yFaC+dUiDskU+ZwbSF1XGt+JmVCHow91sV76ZaaWeASB7zCergkZzprtMI6isbd70",
                  1987486209
               )
            );
            var9.put(S.d("Ec1pbtpnJqkPVMIheFQ=", -1507030115), true);
            var9.put(S.d("ocZnUmLLVpp+ZDQa", 32050467), true);
            this.overlayPlayers.put(var8, var9);
            Recovered_2t.async(() -> {
               String[] var4x = Recovered_3u.convertPlayer(var1);
               String var5x = var4x[0];
               if (var5x != null && !var5x.isEmpty()) {
                  String var6x = var5x.replace(S.d("Mc8=", -686921786), "");
                  if (this.overlayPlayers.containsKey(var6x)) {
                     this.overlayPlayers.remove(var8);
                  } else {
                     this.overlayPlayers.remove(var8);
                     var9.put(S.d("u1IRRjC9m5E=", 733627646), var5x);
                     this.overlayPlayers.put(var6x, var9);
                     this.onPlayerAdd(var6x);
                  }
               }
            });
            this.sortOverlay();
         }
      } catch (Exception var7) {
         Recovered_2t.log(
            S.d("ITI1COmiGIABoEojsSrk3utwsSb1U0oCryVMfBQ3zb/LyPbvG4RozpjilOhF54ZQ", 521187492)
               + var1
               + S.d("PrdyPlTeECVjtdoCJiC58m82wSuNdmYRtPY=", -432750495)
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
            if (Boolean.TRUE.equals(var4.get(S.d("fVT/lZqZDFqFek/ajWA=", 2064586614)))) {
               Object var5 = var4.get(S.d("ekfZt4tUCDDdE3zpZYo/qg==", -742401388));
               if (var5 instanceof String && var5.equals(var1)) {
                  var2.remove();
                  break;
               }
            }
         }

         this.sortOverlay();
      } catch (Exception var6) {
         Recovered_2t.log(
            S.d("jCMl8dz01dmiPOesr1rcBBuWVoW1uogfN5N0hc1NmcnKulWjev7mhXwjfW5BVj8KBFmxSg==", 165208857)
               + var1
               + S.d("z+dDjj3waHnUooZHT01xU5CBZHcVGpzYClqL/6LT", -1759550117)
               + var6
         );
      }
   }

   public void ovManualAdd(String var1) {
      Recovered_2t.async(
         () -> {
            String[] var2 = Recovered_3u.convertPlayer(var1);
            String var3 = var2[0];
            String var4 = var2[1];
            if (var3 == null || var3.isEmpty()) {
               String[] var5 = Recovered_3u.convertPlayerPlayerdb(var1);
               var3 = var5[0];
               var4 = var5[1];
               if (var3 == null || var3.isEmpty()) {
                  Recovered_2t.print(
                     S.d(
                           "0nEVrk/1Kr6IPnkMXrkIjidNbnJZoB0MAyObSSYMb/kx75dx4PEgsM8UJOvNB1b3qvEESOUNs43irK5WmHIf+8hrTFJnkyxPqDp2EVulF06DSIiyphjigYkdipt/6+5X",
                           -252241753
                        )
                        + var1
                        + S.d("UQzF2yb/", -1754548631)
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
               var8.put(S.d("bnIlSwFe7qulC1ve", -1622695665), true);
               var8.put(S.d("WKIgAIFYBgLEeQ9eiB1a1Q==", -1282788882), var6);
               this.addToOverlay(var11, var8);
               this.onManualPlayerAdd(var11);
               Recovered_2t.print(
                  S.d("2uX2bkpgSXDZugaNGwQOP+/NFgs1ErS+bRc0d8xahM/WUKXevw1CXeAIe30M7T757KGLJp9AT2WwNF8Nmf+32MYnJ3BfBJHF", 78507433)
                     + var6
                     + S.d("iO7r0lg+rMe9nq3hu6bGNTEn1vI94Y7hsm5FEmiCCFtth41P", -1061854457)
               );
            }
         }
      );
   }

   public void ovHide(String var1) {
      this.ignoredPlayers.put(var1.toLowerCase(), "");
      Recovered_2t.print(
         S.d("Cx1GCLhITkspLHODBg+mNpjnQ77Iv6Ey5ebwoavGiwtEr03RQO+o/ziasWqCgTs1bMvd5DzT2mI=", -760028028)
            + var1
            + S.d("wrLjjbMBV+0vmlsyOAaGi9H7hwSToYPc8b8brs4vc+vkTQ==", 131858106)
      );
   }

   public void ovClearHidden() {
      int var1 = this.ignoredPlayers.size();
      this.ignoredPlayers.clear();
      Recovered_2t.print(
         S.d("JhaniX1GX2BzZCO8Xyaipcis2Ux34NSCMZ5W0NdOLSSzffj1arbixiIVPa7p99Betzj3jVWdDidzyndbl3V6pKaduESSBFGkUQHpJA==", 1590371234)
            + var1
            + S.d("t1c2o7dDTb/S06B5KYORQQ5o", -1399357911)
            + (var1 != 1 ? S.d("299Mmg==", -1588317994) : S.d("FbU=", -282298289))
      );
   }

   public void ovReload() {
      ConcurrentHashMap var1 = new ConcurrentHashMap<>(this.overlayPlayers);
      this.clearMaps();

      for (String var3 : var1.keySet()) {
         if (var3.charAt(12) != '4') {
            this.addToOverlay(var3, (Map<String, Object>)var1.get(var3));
         } else {
            this.addPlaceholderStats(var3, String.valueOf(((Map)var1.get(var3)).get(S.d("YLfxgiB5SZn5xTBy", -2055936235))), true);
            this.addToPlayers(var3);
            this.onPlayerAdd(var3);
            ConcurrentHashMap var4 = new ConcurrentHashMap();
            var4.put(S.d("zpVMNDyjphJ6/QEo33P/8A==", -782476095), String.valueOf(((Map)var1.get(var3)).get(S.d("xPmcwX3THDPhxcqmaBDkWQ==", 631232977))));
            this.addToOverlay(var3, var4);
         }
      }

      this.overlayTicks = 5;
      Recovered_2t.print(
         S.d("mCJQ7f1doBF8qGSWSML7B505y/pV5eORLRlajMrenHNy1qmW8RP4WH9JMyUJFgSlAFSLqP4Nl3GqGLYYJSeEKMCX8PJ+7qHjMcUbP2S3", 90119020)
            + var1.size()
            + S.d("JfH/gryC+8Y1i6u6v8I/CVbt", -1090089158)
            + (var1.size() != 1 ? S.d("6nM=", 597711778) : "")
            + S.d("K80=", -380686673)
      );
   }

   public void ovClear() {
      int var1 = this.overlayPlayers.size();
      this.clearMaps();
      this.overlayTicks = 5;
      Recovered_2t.print(
         S.d("5TmQNjJCD+llIy5Q/EWu78EVhU0niDZPNwLpIEeygt1aWM06Gp7s9iKQ0zd0WY42Kf3OHrYkk9yZqszNju67m7vnSrpB518CwCLkGQ==", -851614493)
            + var1
            + S.d("7SPA0KMjhDU07jaEq9rD+VzF", -134921130)
            + (var1 != 1 ? S.d("yk0=", -857900593) : "")
            + S.d("Txg=", -1232472534)
      );
   }

   public void ovSetKey(String var1, String var2) {
      switch (var1) {
         case S.d("j15ZpP7fxJpx+tfeEX9exLBH/0s=", -1233608725):
            String var5 = this.hypixelKey;
            this.hypixelKey = var2;
            this.config.setHypixelKey(var2);
            this.onHypixelKeyChanged(var5, var2);
            break;
         case S.d("NBGuIz/hg6RFLfXYI4JTNdAH", -186100731):
            this.urchinKey = var2;
            this.config.setUrchinKey(var2);
            break;
         case S.d("a4mvO1BYgfcphO4BqxKXJsg6", -1450626277):
            this.seraphKey = var2;
            this.config.setSeraphKey(var2);
            break;
         case S.d("JthZPNmDl8sm46lr7AHCnugx", -361325709):
            this.auroraKey = var2;
            this.config.setAuroraKey(var2);
            break;
         default:
            return;
      }

      Recovered_2t.print(
         S.d("ME3SFV2BYKiCHiFER6VIuTapY9Or3b0pNtKQ6EdtmIAW/rzzjo7hdXxEr83s2zpcIpHWhP8mbSc=", -698334718)
            + var1
            + S.d("4u/h3Uypuocvd48gqEJ2wflTp+apbSfgXMiI7zKVaJAu/KMg0VkvqGinfB4=", 1025321292)
      );
   }

   static {
      TEAM_ORDER.put(S.d("hzQ=", -748667955), 7);
      TEAM_ORDER.put(S.d("UYA=", -886632440), 6);
      TEAM_ORDER.put(S.d("umE=", -479561652), 5);
      TEAM_ORDER.put(S.d("uGc=", -2001343378), 4);
      TEAM_ORDER.put(S.d("O68=", 20743456), 3);
      TEAM_ORDER.put(S.d("kZg=", -2077046671), 2);
      TEAM_ORDER.put(S.d("2tU=", 631406734), 1);
      TEAM_ORDER.put(S.d("Z+g=", -2068797809), 0);
   }
}
