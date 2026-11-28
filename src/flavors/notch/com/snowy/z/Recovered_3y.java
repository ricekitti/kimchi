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

public final class Recovered_3y {
   private static final Map<String, Integer> TEAM_ORDER = new HashMap<>();
   private final Recovered_1w config;
   private final Map<String, Map<String, Object>> overlayPlayers = new ConcurrentHashMap<>();
   private final Map<String, Map<String, Object>> statsCache = new ConcurrentHashMap<>();
   private final Map<String, String> ignoredPlayers = new HashMap<>();
   private final Set<String> safelist = ConcurrentHashMap.newKeySet();
   private final List<String> currentPlayers = new ArrayList<>();
   private final List<Recovered_32> columns = new ArrayList<>();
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
   private String sortBy = S.d("GlZAq2acmz+UsMg4ruRo3L9m", 425031829);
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
   private static final String LOCAL_QUEUE_URL = S.d("PakdPL5G3nqayWV80GRnTm7sI8aSrhb/GC67r5hWotzr60aM3jYBrOowEa8uA33K2mfbsy4H", 1071916953);
   private final Comparator<String> comparator = this::compareUuids;
   private static Recovered_3y instance;
   private boolean firstEnable = false;
   private boolean announcedKeys = false;
   private boolean keysLoaded;
   private final Map<String, String> realToRow = new ConcurrentHashMap<>();
   private static final String TEAM_LETTERS = S.d("uiV5LP47id6SP0FxCOPZyg==", 649121383);
   private String parsedLobby = "";
   private String pendingLobby = "";
   private int pendingLobbyTicks;
   private int statusMisses;
   private static final int SETTLE_TICKS = 20;
   private boolean replayLatched;

   public Recovered_3y(Recovered_1w var1) {
      instance = this;
      this.config = var1;
      this.shown = var1.shownProp();
      this.initColumns();
      this.reloadKeysFromConfig();
      this.loadSafelist();
   }

   public static String tabStats(UUID var0) {
      Recovered_3y var1 = instance;
      if (var1 != null && var0 != null && i.active()) {
         Map var2 = var1.overlayPlayers.get(var0.toString().replace(S.d("ZFc=", 1300755354), ""));
         if (var2 == null) {
            return null;
         }

         StringBuilder var3 = new StringBuilder();
         Object var4 = var2.get(S.d("oiIQEIpDfls=", 134990493));
         Object var5 = var2.get(S.d("k+0QTSyNzhc=", -1928534724));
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
      avn var1 = ave.A().k;

      for (r.ColumnDef var3 : r.COLUMNS) {
         float var4 = var1 != null ? var1.a(var3.header) : var3.header.length() * 6;
         this.columns.add(new Recovered_32(var3.display, var3.header, var3.key, var4));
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
               "U1tgG6DA14Uataq17+Dd50X15QWTM2lGV7LLtsxsgDI9bP9tl97G87xCsDkFSK8XNKmSIDKC/RVe/5INFbvz2mGC2+IY4H1wKRL2fHtNDFLmaJppESiPMeb2wFKCr0HFbLuPfn24yiBJBI1Xr7Y=",
               816158658
            )
         );
      }

      if ((this.hypixelKey == null || this.hypixelKey.isEmpty()) && !this.config.isKeylessMode()) {
         Recovered_2s.print(
            S.d(
               "AaFjKt8RybyTgrDD9YmX6GthT+2CBrqKzeEv1H+8W+gjt4APOKb12aPUHMNlOBRcGivuFMOFC3M+h+3XwzBOa80KpC+3tHQ+vqp1wo9D5eYoLeUr3q87JnPIK88+ABuZtscSv2t7R6iY+ypfbag5Y8NINPTddIPfnMuAPnInXwWOab4D73FEyuyruy0Xp94I5W4tvx4mlPCrPHgbyljD7OB2cb5NoTMv5psdQ5jV1Z2WS4as/bYR29HwGJUfJps2Gfo=",
               -2070949524
            )
         );
      }

      if (this.seraphKey == null || this.seraphKey.isEmpty()) {
         Recovered_2s.print(
            S.d(
               "mCbTtiq05bXEXBfvSH0OWMvgGfLQAwMFao9fxOtIjX6P1gU2OFMQpJsrnv2Too7ZYwkiNc2+gb/ey4pe2Acf9mF56Zbpw0HR7Au+MJtdBSjWWo7Mhtpjd3i++nV4GvDWzcltF83MwQw79pvGSsE=",
               756891271
            )
         );
      }

      if (this.auroraKey == null || this.auroraKey.isEmpty()) {
         Recovered_2s.print(
            S.d(
               "JgNNGdkM3ddpwlG7Py+G8CnLwe9DrJDtgh0vSjhfi2BYkYH7qbIWydQeZO4BKwaBjh5RyrUrvzD5ekWWz58wSTqx5Qu8kwfX7glT3n6Re0TSvRQWmuuTq2CSKlfOAJPaB33cD+RdLG/1wdFR7+Y=",
               1922868723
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
      this.showHeads = this.config.isColumnEnabled(S.d("ZanOXBGiBVcT1TXeLcPpKtbMqqRnot3y", 1461403377));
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
      avn var3 = ave.A().k;
      int var4 = var3 != null ? var3.a : 9;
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
      Recovered_2u.handleRecentGames(this.hypixelKey, var1, var2, this);
      Map var3 = this.overlayPlayers.get(var1);
      String var4 = var3 != null ? String.valueOf(var3.get(S.d("GD8lH9pmckMqCjx6v8IyHg==", 2015014862))) : "";
      Recovered_1s.handleUrchin(this.urchinKey, var1, var4, var2, this);
      Recovered_1s.handleUrchinMonthly(this.urchinKey, var1, var4, var2, this);
      Recovered_1s.handleUrchinDaily(this.urchinKey, var1, var4, var2, this);
      this.handleClient(var1);
      Recovered_30.handleSeraph(this.seraphKey, var1, var2, this);
      g.handleAurora(this.auroraKey, var1, var2, this);
   }

   public void onManualPlayerAdd(String var1) {
      this.statsCache.remove(var1);
      this.onPlayerAdd(var1);
   }

   private void handlePlayerStats(String var1, int var2) {
      Recovered_2u.handlePlayerStats(this.hypixelKey, var1, var2, this);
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
               "wblkmpezpkc9x+EpbAc2d/YKIEJn3PoKciQI6zttnLlz+txAwXXOHZs/yL3WcVhSn8HRYlCe4hmVYwsU+9BoHwe4QlGMs8jZUOwehbWZ5yfcQNHzJFZHBGbRAwEmctg4ff1umAxpA7rLj1pJSR+2bao6edU/FERWsQHA7oZegjWg5fbtmrvW3toAZT9Nk6cdvnDVeOzKdGIrENaY",
               1671069945
            )
         );
      }
   }

   public static String withRealName(String var0, Map<String, Object> var1) {
      Object var2 = var1.get(S.d("zaPRD2tAjesVZ+G2rLbvpQ==", 1067767211));
      return var2 == null ? var0 : var0 + '§' + S.d("ZUtxN5Qk", -459957814) + var2 + '§' + S.d("b2phKw==", 1453227444);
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
         ave.A().a(this.config::save);
         if (this.isOverlayVisible()) {
            Recovered_2s.print(
               S.d(
                  "31fOgSQ279ACprRx8eKdHcfS0p3CtO00VmU8JEvhfudXs8rfzwuz35ueyAy+WQM114UIhcv4wavCG45TaZkXOhkA9w/HCIJvBpJQjEtMXK3jq6uIfIOSD1Om4jBRGcpJ95Eou9ZLPioI7qgkcvCreknApQD1GJdCTu5Cah94R5PxXjrjBnPAMf9XvNO7aE+tOJ/0/WTHAhh0s8k8gwCrjW6D0l6VJw27r9F492lMSn3mOHOMubj7lXDYc1SY0cqxFkObIGNnFNspTZ5MNAUZ1Yyin+qvycz9ANNB6J+zo0B9cYpbRWLyKcupkGVBF8FP2B8GwiEnJSbHBzXkKQUQCEBpcPN6Db1mSolSLD7e43dba8PVPUlqEQaRz5+XYmMh",
                  792237330
               )
            );
         }
      }
   }

   public Map<String, Map<String, Object>> getStatsCache() {
      return this.statsCache;
   }

   public List<Recovered_32> getColumns() {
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
         var3.remove(S.d("j8zpI0wuWsL6dkpccwK/kA==", 1522241089));
         var3.put(S.d("kaRGjWksrfBjCSZ4", -176833293), true);
         Object var4 = var3.get(S.d("yGi+SIkMz3Ab6ZlgC7Z7JQ==", 1479271786));
         if (var4 != null) {
            var3.put(S.d("jA8UNgT3xCS3STjK", 805761621), Recovered_3w.color(S.d("qm2FFg==", -1562965604) + var4));
         }

         var3.put(
            S.d("mevyQyh4/1noAUBijVUmGx0qzzQ=", 1819947174),
            S.d(
               "yRIg7dOjQu8exUjHF5dnF7rMCVg91n9TekdkzzB78ZtS9g93QlMhV+a6j2qBGUQfqOyAAQuAyvjubPSBmUE4sIoupXCT1S3vF4itORtpE99eBMCE72h6jjf9VgSwUr4YokEKPUnn20ZbIlVmIu76FU4Gv+9wxPNM/KucKzel2Ckd8m6qFwTIIezdJZZlks2GmT/y8+wClXacttMlDpvMs/LV",
               -539409007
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
         Recovered_2u.handleRecentGames(this.hypixelKey, var1, var4, this);
         Recovered_1s.handleUrchin(this.urchinKey, var1, var2, var4, this);
         Recovered_1s.handleUrchinMonthly(this.urchinKey, var1, var2, var4, this);
         Recovered_1s.handleUrchinDaily(this.urchinKey, var1, var2, var4, this);
         this.handleClient(var1);
         Recovered_30.handleSeraph(this.seraphKey, var1, var4, this);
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
      if (var1.contains(S.d("hIdcLA==", -2140855469))) {
         return S.d("tXQ=", -2090341287);
      } else if (var1.contains(S.d("TRMOlw==", 674238589))) {
         return S.d("Ijs=", 250984038);
      } else if (var1.contains(S.d("NSFJ9w==", 187112362))) {
         return S.d("F/0=", 469440170);
      } else if (var1.contains(S.d("TcjqZA==", -1900686192))) {
         return S.d("bz0=", -32465078);
      } else if (var1.contains(S.d("d2cHBw==", -237733587))) {
         return S.d("5ro=", -777183365);
      } else if (var1.contains(S.d("NcK8RA==", -105310271))) {
         return S.d("W3A=", 1705418877);
      } else if (var1.contains(S.d("HTI3kA==", 821961828))) {
         return S.d("KLo=", -1195909674);
      } else {
         return var1.contains(S.d("r5co5Q==", 827977557)) ? S.d("rkY=", 1175246125) : "";
      }
   }

   private String getSelfTeam() {
      String var1 = Recovered_2s.getPlayerUuidNoDashes();

      for (bdc var3 : Recovered_2a.getNetworkPlayers()) {
         if (Recovered_2a.getUuid(var3).replace(S.d("HMQ=", -798424010), "").equals(var1)) {
            return this.parseTeamColor(Recovered_2a.getDisplayName(var3));
         }
      }

      return "";
   }

   private String getTeamForUsername(String var1) {
      for (bdc var3 : Recovered_2a.getNetworkPlayers()) {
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

   private boolean isBot(bdc var1) {
      String var2 = Recovered_2a.getUuid(var1);
      if (Recovered_2a.getPing(var1) < 0) {
         return true;
      } else if (Recovered_2a.getName(var1).length() < 2) {
         return true;
      } else if (var2.charAt(14) != '4' && var2.charAt(14) != '1') {
         return true;
      } else {
         String var3 = Recovered_2a.getDisplayName(var1);
         if (this.overlayTicks < 80 && var3.startsWith(S.d("3PTSpg==", 906273927)) && !var3.contains(S.d("5nQ=", -869029945))) {
            return true;
         } else {
            return !this.showYourself && var2.equals(ave.A().h.aK().toString()) ? true : this.status == 3 && !var3.contains(S.d("e7Y=", -1874873937));
         }
      }
   }

   private void addPlaceholderStats(String var1, String var2, boolean var3) {
      ConcurrentHashMap var4 = new ConcurrentHashMap();

      for (Recovered_32 var6 : this.columns) {
         if (var6.enabled) {
            String var7 = var6.key;
            if (!var7.equals(S.d("FiSnBrp7fxM=", 2105784548))) {
               if (var7.equals(S.d("5wFz1xWsu7Ygj1VO", 2050233346))) {
                  if (var3) {
                     var4.put(var7, Recovered_3w.color(S.d("1n/vCQ==", -831259944)) + var2);
                  }
               } else if (var7.equals(S.d("IKiEjfooitr8G/Ikh8zmZAWTN3U=", -271908341))) {
                  if (this.showHeads) {
                     var4.put(
                        S.d("jghAfTCPA9Uvg2mVrYxd5BJbC8o=", 193499705),
                        S.d("XWnSvDAcc1NEUuu2x31ZBW+99IxHOyGGGR9WQNIvpmBhXdEDISiaG1MnxSX7C7Ty6JwFsDb1xm5zjg==", -1556699515)
                           + var1
                           + S.d("EjZ2wBXrBIBpJ+YHa4FJqCpMhprJVi+YktZMGrL4pFWmsJYRzb+7DA==", 1860637418)
                     );
                  }
               } else if (var7.equals(S.d("jq8GOI9twt7Qv51s", 1700056254))) {
                  var4.put(var7, "");
               } else {
                  var4.put(var7, S.d("YKR0X0JO", 218903807));
               }
            }
         }
      }

      var4.put(S.d("9IJQbhwT0nf+LGmqG/FjOvZ0", 1704942201), (int)(Recovered_2s.time() / 1000L) * -1);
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
         Recovered_2s.log(S.d("2ZsezJguVPS1mV+PSSyLTjRYovHZZKG+uDxU7puICBUtafF0wSivkM2RBsb0lQ==", 1081077646) + var4);
         if (this.isOverlayVisible()) {
            Recovered_2s.print(
               S.d(
                  "Yn4QrShpFmPqBFFv7b7FFGo/CNx4ta/rC6+1Pe4cHEI80+5XFx2wuaHynA6iyJ60B6yg4g7VJdEWmG0Za1XUQe2jYwSEOR0i+nMZxlc2n5ZdBpuXeqF/qIk2aTfpJHN/gb9q3eOT99bAsYTQPy8y2fOKJOJA/Og78hm5b/CEt5qizX1bF4gWxd6gd9U9FJEn",
                  699211194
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
         boolean var5 = var3 != null && Boolean.TRUE.equals(var3.get(S.d("poERkdlThi3fGxMK", 1372365749)));
         boolean var6 = var4 != null && Boolean.TRUE.equals(var4.get(S.d("yxH0/d+MvEeOV5/R", -1114890467)));
         if (this.sortBy.equals(S.d("660W8nXYSDifjsYJ+QnoBipL", -1245053093))) {
            return this.compareByTeams(var3, var4, var5, var6);
         }

         if (!this.sortBy.equals(S.d("rPdLP9od+80sEygBy4fkAL8k", 1591803313))) {
            if (var5 && !var6) {
               return this.ascending ? -1 : 1;
            }

            if (!var5 && var6) {
               return this.ascending ? 1 : -1;
            }
         }

         String var7 = var3 != null && var3.get(this.sortBy) != null ? var3.get(this.sortBy).toString() : S.d("3ps=", 1083940478);
         String var8 = var4 != null && var4.get(this.sortBy) != null ? var4.get(this.sortBy).toString() : S.d("DSQ=", -694818971);
         var7 = var7.replaceAll(S.d("7DJ+eA==", -1242955007), "");
         var8 = var8.replaceAll(S.d("TR7XPQ==", -135325294), "");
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
            S.d("n37OTJPjtiOb6a2m81j6J4PxqGGiWybN+LclRLjeY33eGpswaavxCAlhwDQ4f8kAIR8AEw==", -1283813797) + var1 + S.d("OMbEW8SkclA=", -990607585) + var2
         );
         return this.ascending ? -1 : 1;
      }
   }

   private static String extractUsername(String var0) {
      String[] var1 = var0.split(S.d("uq4=", -1105097315));

      for (int var2 = 0; var2 < var1.length - 1; var2++) {
         String var3 = Recovered_3w.strip(var1[var2]);
         if (var3.length() == 1 && S.d("RJucJfLmMOfQ8QHdvrbYtA==", 1285611091).indexOf(var3.charAt(0)) != -1) {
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
         Object var5 = var1 != null ? var1.get(S.d("Nv9C0Gfay3WGvyqijkHd1/qV", -1968345188)) : null;
         Object var6 = var2 != null ? var2.get(S.d("aacfvv9zRJeS1PMUIYER6UKh", -568279464)) : null;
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
         Recovered_2s.log(S.d("s36T7CtfrwKHcouSSnIs+mbXjWjnB4wtrQUkKf6X3xC9bacG57OPKUMNu8PC4QbSfl8=", 1837741646) + var22);
         return 0;
      }
   }

   private double getPlayerIndex(Map<String, Object> var1) {
      if (var1 == null) {
         return 0.0;
      }

      Object var2 = var1.get(S.d("QHifk37z5+cbP5aWRgomEZdoqRY=", 1576209649));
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
            Object var6 = var5.get(S.d("k1OnBmgsKOtHT422KIIgdBYf", -1376948333));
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
            Object var4 = var3.get(S.d("ZIGMtyIh5xK/XqPRKv+2iS6c", 788600573));
            if (var4 != null && var4.equals(var1) && Boolean.TRUE.equals(var3.get(S.d("cavaOOSDg4+r9YTV", -1334915321)))) {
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
            return S.d("tmG/J3aO52hMbZRXPRE=", 2091190964).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         }

         int var2 = var1.size();
         if (var2 < 7) {
            return -1;
         }

         if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("mSLG+5C9Uf99xTd2zCJNKQ==", -1338297973))) {
            return -1;
         }

         String var3 = Recovered_3w.strip((String)var1.get(1))
               .replaceAll(S.d("P/ynz/tz2Dej1Bg1nhU3pY5EJH+Xld4y", 1330936004), "")
               .split(S.d("uq6x7g==", -1816120154))[1]
            .trim();
         if (var3.charAt(var3.length() - 1) == ']') {
            var3 = var3.split(S.d("9C4=", -281644617))[0];
         }

         this.parsedLobby = var3;
         if (var3.charAt(0) == 'L') {
            return 1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("GDsDooX6rioLZPN5", -27529480))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("HfHGbe6rGbiBvLvGhwc=", 1607964492))) {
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
            return S.d("9X4DadJ8Ej4YWMxkaPw=", -584807355).equals(Recovered_36.getDimensionName()) ? 0 : -1;
         } else if (var1.size() < 7) {
            return -1;
         } else if (!Recovered_3w.strip((String)var1.get(0)).startsWith(S.d("HmYRP//f8fcetAupXtFk4w==", 1125033383))) {
            return -1;
         } else if (Recovered_3w.strip((String)var1.get(5)).startsWith(S.d("/RSb0KZSSjTZzsvt", 420210415))
            && Recovered_3w.strip((String)var1.get(6)).startsWith(S.d("kjJuNwMbJlIA1/f0H2o=", 2026937987))) {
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
         String var3 = Recovered_3w.strip(var2).replaceAll(S.d("enRHHZCAEXnfExoVrCf4854hHov1zinK", 1032061392), "").trim();
         if (var3.startsWith(S.d("yfWbciXjcEbNRV2J/wA=", 235040970)) || var3.startsWith(S.d("VK3l/65Ce4aMbjiuqWDK/UziC+pL0Q==", 1034146007))) {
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

            if (!var2.startsWith(S.d("mu11HYaqW8IPf71HOC5TiH/Lt0+A0e6X", -209796793))) {
               return 20;
            }

            String[] var3 = var2.split(S.d("3Cs=", -2032182312));
            String var4 = var3[var3.length - 1];
            return !var4.endsWith(S.d("KMk=", 908586307)) ? -1 : Integer.parseInt(var4.substring(0, var4.length() - 1));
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
      avn var4 = ave.A().k;

      for (Recovered_32 var6 : this.columns) {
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
                           if (var8.equals(S.d("NiN+Lk7AZxg=", 1637238369))) {
                              StringBuilder var29 = new StringBuilder();

                              for (String var18 : this.tags) {
                                 Object var19 = var13.get(var18);
                                 if (var19 != null) {
                                    var29.append(var19);
                                 }
                              }

                              var26 = var29.toString();
                           } else if (!var8.equals(S.d("kFRpQJgZPRk5L4me", 1889635919))) {
                              var26 = var14.toString();
                           } else {
                              var26 = "";
                              if (this.showTeamColors && this.status == 3) {
                                 Object var28 = this.showTeamPrefix
                                    ? var13.get(S.d("uAwzzsQaa9DW5k4fSxQ55mfRHJ5ux/hiwew=", 73660581))
                                    : var13.get(S.d("GGmhBdvWLFhSd1tGP6t5QX43mRebjJjj57Ji8euL", 237584019));
                                 if (var28 != null) {
                                    var26 = var28.toString();
                                 }
                              } else if (this.showRank) {
                                 Object var16 = var13.get(S.d("bJnUwXhV7inP5+VAY2AmygUlif4TiJFpazOfRbTG9pA=", 302340277));
                                 if (var16 != null) {
                                    var26 = var16.toString();
                                 }
                              } else {
                                 Object var27 = var13.get(S.d("9xsN/yYCss9Gly7bRoCh1yHZfZf+GpW159kETri2cRE4mUouo6sNBp14", 321269580));
                                 if (var27 != null) {
                                    var26 = var27.toString();
                                 }
                              }

                              if (var26.isEmpty()) {
                                 var26 = var14.toString();
                              }

                              var26 = withRealName(var26, var13);
                           }

                           float var30 = (var4 != null ? var4.a(var26) : var26.length() * 6) * this.textScale;
                           if (var8.equals(S.d("k3d/mkOR0eRdsIP3iEiLmP26SOc=", -1978005359))) {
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

      for (bdc var6 : Recovered_2a.getNetworkPlayers()) {
         long var7 = Recovered_2s.time();
         String var9 = Recovered_2a.getUuid(var6).replace(S.d("MOQ=", 675995491), "");
         String var10 = Recovered_2a.getDisplayName(var6);
         if (!this.showYourself && var9.equals(var3)) {
            this.removeFromOverlay(var9);
         } else if (!this.hideTeammate || this.status != 2) {
            String var11 = this.parseTeamColor(var10);
            int var12 = TEAM_ORDER.getOrDefault(var11, 99);
            if (!var10.startsWith(S.d("tHWtcQ==", -1610627859))) {
               String var13 = Recovered_2a.getName(var6);
               if (this.ignoredPlayers.containsKey(var13.toLowerCase())) {
                  this.removeFromOverlay(var9);
               } else if (this.hideTeammate && !var4.isEmpty() && var11.equals(var4) && !var9.equals(var3)) {
                  this.removeFromOverlay(var9);
               } else {
                  var1.put(var9, true);
                  if (!this.isBot(var6)) {
                     if (this.isInOverlay(var9)) {
                        if (this.status == 3 && !this.teams.containsKey(var9) && var10.contains(S.d("8zs=", 1179055691))) {
                           this.teams.put(var9, var10);
                           HashMap var20 = new HashMap();
                           var20.put(S.d("cf6h1iwzIBoF5r5/IOS1//Bqdl9PuG130iA=", 965450131), var10);
                           var20.put(S.d("7vwLE9DtvHKbhqIREDV4fWS1GP+/9IGHCv1M/1dI", 711100288), extractUsername(var10));
                           var20.put(S.d("WyI+fZpcjz0Cw6SlG2TglPgX", -1225229370), var12);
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
                        var16.put(S.d("MPpPSaUVpSc=", 1682693468), var15);
                        var16.put(S.d("mSPXlwjJQTdVEb4J5579c97g", 1469597722), var14.size());
                        var16.put(S.d("/cQnEWhufmQPaMX/", -448270810), var10);
                        var16.put(S.d("wsWAemvnp6qccs/2PSSlzQ==", -1258131308), var13);
                        if (var9.charAt(12) != '4') {
                           var16.put(S.d("47NNqFE9PsnzPFcqCIlDv7V0", 1692458104), (int)(Recovered_2s.time() / 1000L) * -1);
                           var16.put(S.d("3hN+xZg0Mv/fkEVF", -23942885), true);
                           var16.put(S.d("b7fqQtWxO3a8X3u7", -1155994496), Recovered_3w.color(S.d("rzgsiw==", -1232739466) + var13));
                           var16.put(
                              S.d("RKIz6c+rKxOQDDy0b5T13Tb4BBE=", 971061663),
                              S.d(
                                 "Abh+LQR+N2x8/rYg/fgYFC9w0RMIqrKTbzNyTwPmJFNJOlBAoL0K6ezpu4yAJ7SWkVFxN4I7WPVqONs06XnDEHqDnDozl7RXrLGPApVnRUjV5k3YGAu558N+hPsBS8iqDlUJCk5QFP7PpWIu+aF2+d/BSbxPhF2TWf9aSIacLpsyaNOjRzXFQ46PepePlruQHC1fljNM0UE2me9zQ2+cgXtM",
                                 1677836653
                              )
                           );
                           this.overlayPlayers.put(var9, var16);
                           this.sortOverlay();
                           String[] var17 = Recovered_2m.fromProfile(var6.a(), var13);
                           if (var17 != null && Recovered_2m.shared(var17[0], var17[1], var13, var9, this)) {
                              var17 = null;
                           }

                           if (var17 != null) {
                              Recovered_45.handleKnown(this.hypixelKey, var9, var13, var17, S.d("9yQIWl7pt28=", -46218129), this.getLobbyEpoch(), this);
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
            if (!var1.containsKey(var19.getKey()) && !((Map)var19.getValue()).containsKey(S.d("Ma0UPK90Y6fm6zu3", -1866229045))) {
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

      for (bdc var2 : Recovered_2a.getNetworkPlayers()) {
         if (Recovered_3w.strip(Recovered_2a.getDisplayName(var2)).contains(S.d("aD+rvw4kLZBwubwWlh9zxA==", -305842367))) {
            this.replayLatched = true;
            return true;
         }
      }

      List var3 = Recovered_36.getScoreboardLines();
      if (var3 != null && !var3.isEmpty()) {
         String var4 = Recovered_3w.strip((String)var3.get(0)).replaceAll(S.d("rBUuGdcMO1u6IC3np6eY20x91I2Hl6xN", -734912940), "").trim();
         if (var4.toUpperCase().startsWith(S.d("v8ApvY/HnsnvO8Wz", 1706725258))) {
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
      ave var1 = ave.A();

      for (bdc var3 : Recovered_2a.getNetworkPlayers()) {
         String var4 = Recovered_2a.getName(var3);
         String var5 = Recovered_3w.strip(Recovered_2a.getDisplayName(var3));
         if (var4 != null
            && var4.matches(S.d("YKWyHeKQLdsXsuj5Wnm57w==", -221397020))
            && !var5.contains(S.d("/QAp+BkFIF/aZStI76mO6g==", -774781730))
            && (var1.h == null || !var4.equalsIgnoreCase(var1.h.e_()))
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
      if (var2.contains(S.d("3s3xz+n73SrPn+HuTO7lYzApl8Q=", 1147626330))) {
         String var3 = var2.trim().replaceAll(S.d("dX7HktMc1j/pxkcPAnnjD3/vO65EVg97BvFpBS/OeWzvEQ==", 1931156069), "");
         int var4 = var3.indexOf(32);
         String var5 = (var4 > 0 ? var3.substring(0, var4) : var3).replaceAll(S.d("oKfvstErtParFA==", -1964682502), "");
         if (var5.matches(S.d("dN1UlwaOxUpHP76RlbodEg==", -637528592))) {
            this.safelistVictim(var5);
         }
      }

      if (this.isOverlayVisible()) {
         String var7 = Recovered_3w.strip(var1);
         if (this.status == 2) {
            String var8 = S.d(
               "ouiDyo2oe3DPdjwexx3qTXpxd07H1JjJhhcJ+Gpyb8NECvztTLE58tpSNY2K8WVsq5Q0WJXSXTcj79tl712JYq5kR3DBMS/x/myQyz5/eTUj6vnNKNfcDKmwQju9L/+UBauUahF/niQwkMbKq9Ktdg==",
               1480089957
            );
            String var9 = var7.replaceAll(S.d("9ocObw2KWa35cf6ajVB/XUXw1UN9Gps9pn3h7MMwL60=", 199143446), "").trim();
            if (var9.matches(var8)) {
               String var6 = var9.replaceAll(var8, S.d("BMmozQ==", -1985582494));
               if (!this.chatPlayerExists(var6)) {
                  this.addChatPlayer(var6);
               }
            }
         }

         if (var7.startsWith(S.d("0uP8GX+bfqsfoGdBQY5R1Q==", -1819458808)) && !this.processingNetworkPlayers) {
            this.handleOnlineList(var7);
         } else {
            if (this.sortBy.equals(S.d("hyuPwZuBwCorXptfPZwN8j59", 749538054))
               && this.dowho
               && (
                  var7.endsWith(S.d("CBs=", -114845196)) && var7.contains(S.d("jkKcBf+fKc87Sh2h+M3ZPKxnUQM=", -866340609))
                     || var7.startsWith(S.d("/RDUyGrog0dVXSmRNnInAFP6LRj2CnkEqkX1uT2yosloLdgOZGQ=", 1065376054))
               )) {
               this.dowho = false;
               Recovered_2s.async(() -> {
                  try {
                     Thread.sleep(500L);
                  } catch (InterruptedException var2x) {
                     Thread.currentThread().interrupt();
                  }

                  if (this.status > 1 && this.timeUntilStart() > 5) {
                     Recovered_2s.chat(S.d("0bg3DeJ5d2g=", -80501989));
                  }
               });
            }
         }
      }
   }

   private void removeChatQueuePlayers() {
      for (String var2 : new ArrayList<>(this.overlayPlayers.keySet())) {
         if (var2.startsWith(S.d("7tazXHm1oVhp7C14Z5dOdwRAK5Sfq5tu7j5rQB4aLA7KWrtz6qhorOFbM5I=", -44639730))) {
            this.removeFromOverlay(var2);
         }
      }

      this.doColumns(false);
   }

   private static File safelistFile() {
      return new File(new File(ave.A().v, S.d("68KrSsv3J7RBMQ==", 433215394)), S.d("qvwv6c8lHgYtIDPdHCGN9W9qC9DvIesjsyRw/YY83F/yC9SteRCi0A==", -1350772745));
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
      Recovered_3y var1 = instance;
      if (var1 != null && var0 != null) {
         String var2 = var0.toLowerCase();
         if (!var1.safelist.contains(var2)) {
            return false;
         } else if (Recovered_0.isCheater(var0)) {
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
      if (var1 != null && !var1.isEmpty() && !Recovered_0.isCheater(var1)) {
         if (this.safelist.add(var1.toLowerCase())) {
            this.saveSafelist();
         }
      }
   }

   public boolean addToSafelist(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         var1 = var1.trim();
         if (Recovered_0.isCheater(var1)) {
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
         Object var4 = var3.get(S.d("mHLbONbikW3yJhyEP5O2lA==", 1987541933));
         if (var4 instanceof String && var4.equals(var1)) {
            return true;
         }

         Object var5 = var3.get(S.d("AiPhX4SCC6TQO/za", 1779530343));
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
      String var2 = String.format(S.d("shQ5TJ/Fxdab90Y04vkTnxpwdnqMHo6xH/eVfMC9WS8JwvfTvuBo9tmRJTrQgNj+gC/nYXzQ", -2107059381), Math.abs(var1.hashCode()));
      ConcurrentHashMap var3 = new ConcurrentHashMap();
      var3.put(S.d("hCkbV0fhaJQ=", 1356263336), Recovered_3w.getSeenColor(1));
      var3.put(S.d("PA1mHlqUkEO0UuS1ZdkyDubS", 754121639), 1);
      var3.put(S.d("yn5FsHh/qobLk8a9", -2136814048), Recovered_3w.color(S.d("kBgClQ==", 1952323118) + var1));
      var3.put(S.d("3K5d3qCoh5z+e15Tcy3YrQ==", 1507908573), var1);
      var3.put(S.d("wTpCNrpzb9W7XtRnblQy1Khx", -245396858), (int)(Recovered_2s.time() / 1000L) * -1);
      var3.put(
         S.d("jsHjvo0/gUogIFf6q0ibYvdN9RI=", -1051812151),
         S.d(
            "Sw6bgoa7Gw5EjNWTB+UC+UKlTJ252OTwKgdoI/RWFXqHtfkASoKEVECH2sy2ag9lZe4aRJWeX8GsCkwvpR+PclTYsS43t6xfxYWg7V72vR3Bo43cnCdHuLdSz4IZMnGya5855dnfDEvHu2FMU4DhbFaIyLpTQKn8clqGF2QtqbQds5fiKb6AwTRkmSbiimmmzeurg9Qx9yWHqQ5xirki0c3F",
            1404191069
         )
      );
      var3.put(S.d("uroXaMdSxGwiW5rtdnVpRg==", 884430652), true);
      var3.put(S.d("JwFnwJuaXLlZa8VU", 764340795), true);
      this.overlayPlayers.put(var2, var3);
      Recovered_2s.async(() -> {
         String[] var4 = Recovered_3u.convertPlayer(var1);
         String var5 = var4[0];
         if (var5 != null && !var5.isEmpty()) {
            this.overlayPlayers.remove(var2);
            String var6 = var5.replace(S.d("rDs=", -1344062074), "");
            var3.put(S.d("75fAHYiit8E=", -974763959), var5);
            this.overlayPlayers.put(var6, var3);
            this.onPlayerAdd(var6);
         }
      });
      this.sortOverlay();
   }

   private void handleOnlineList(String var1) {
      String[] var2 = var1.substring(8).split(S.d("kId8+Q==", -1042051072));
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3.put(Recovered_3w.strip(var2[var4]), var2.length - 1 - var4);
      }

      this.overlayPlayers.forEach((var1x, var2x) -> {
         Object var3x = var2x.get(S.d("x1G+euFryXp8kgKg", -1786327575));
         if (var3x instanceof String) {
            String var4x = extractUsername(Recovered_3w.strip((String)var3x));
            Integer var5 = (Integer)var3.get(var4x);
            if (var5 != null) {
               var2x.put(S.d("bHGYKbuBP4P2riqQ3KPZonEW", -190430347), var5);
            }
         }
      });

      for (String var7 : var2) {
         String var8 = Recovered_3w.strip(var7);
         if (!this.isHiddenTeammate(var8) && !this.onlineListPlayerExists(var8)) {
            String var9 = S.d("eSDpWiZVPAcMntNhDI5u1GdFPKxS/Ms3kLpanc20ezBEQjAy1qgFeWLaP4k8dEFq", -1378431296)
               + String.format(S.d("bXuhrg4HczjWTQ==", 1969699331), Math.abs(var7.hashCode()) % 1000000000000L);
            ConcurrentHashMap var10 = new ConcurrentHashMap();
            var10.put(S.d("uMXhTmc+sug=", 375439339), Recovered_3w.getSeenColor(1));
            var10.put(S.d("JExnpi0KN3wulyCxzb8uxAFk", 1292642123), 1);
            var10.put(S.d("4leLocEsUFGJMwp4", 1806130784), Recovered_3w.color(S.d("VVTRWA==", -604506125) + var7));
            var10.put(S.d("Xh/pcnqa9xwebF88E1Rvaw==", -1403818801), var7);
            var10.put(S.d("vV8s71RK9u0hcjEZtFW5e3f4", 1829240104), var3.get(var7));
            var10.put(
               S.d("tW/8QKtBiuAD6fuxIthV36YP9DI=", 1523291106),
               S.d(
                  "e6BuDgc755pDhH9SDFLQW5LvfHuuU/66BcHrhzRHvhwxM0WGu+hwZB1Me14NEE0crN+UfC1xTDnfH327MH7qW3ZCBV8Pf1QPqmmpXh0SFsPDmGOGTDkTmXeSdCdl5Otrb1FxOQWApoFNBq3P91SAChONu/xfhQ4+PSbpILGcawRVQlSIXNbSPEy42zgtUqKOMgJZDA17U6TznaBuiX9yh7Vm",
                  1842055563
               )
            );
            var10.put(S.d("SIgb1UF3nVsK0ov+HRHQQAjhVbKUpXFbnei9GQ==", -925953701), true);
            this.overlayPlayers.put(var9, var10);
            Integer var11 = (Integer)var3.get(var8);
            Recovered_2s.async(() -> {
               String[] var5 = Recovered_3u.convertPlayer(var8);
               String var6 = var5[0];
               if (var6 != null && !var6.isEmpty()) {
                  String var7x = var6.replace(S.d("Mk0=", 1450455385), "");
                  if (this.overlayPlayers.containsKey(var7x)) {
                     this.overlayPlayers.remove(var9);
                     Map var8x = this.overlayPlayers.get(var7x);
                     if (var8x != null && var11 != null) {
                        var8x.put(S.d("tu1uaUMt8CnpNBFObHeLWbaB", -927539852), var11);
                     }
                  } else {
                     this.overlayPlayers.remove(var9);
                     var10.put(S.d("oIBYP8HG/kM=", 528616689), var6);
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
         Object var4 = var3.get(S.d("iKJ0IbEZC5hBRXm1", -1768002717));
         if (var4 instanceof String) {
            String var5 = extractUsername(Recovered_3w.strip((String)var4));
            if (var5.equals(var1)) {
               return true;
            }
         }

         Object var6 = var3.get(S.d("EmbyYCSKWnYGDXihilf3Xw==", 219859024));
         if (var6 instanceof String && var6.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void requestUsernamesFromApi() {
      try {
         Recovered_7.RawResult var1 = Recovered_7.getRaw(S.d("VVH7TU/Q+g1mOrrobJYHWWJGYmiKi7I7SxO4X01KE9y93LyZoJtTmwFRvZfb2l850MED+jBX", -42519431), 2000);
         if (var1.code != 200 || var1.body.isEmpty() || var1.body.equals(S.d("w4c1Hw==", 477830818))) {
            return;
         }

         if (!var1.body.contains(S.d("ocdpFIv0PKUc6gMz/y/sRVyW", -1805824858))) {
            return;
         }

         int var2 = var1.body.indexOf(S.d("Fw1mBOE0MYLY0YKON77T2VjaU5Kmlg==", 1457689631));
         if (var2 == -1) {
            return;
         }

         int var3 = var1.body.indexOf(S.d("K4U=", 41674573), var2);
         int var4 = var1.body.indexOf(S.d("YV4=", 1292966392), var3);
         if (var3 == -1 || var4 == -1) {
            return;
         }

         String var5 = var1.body.substring(var3 + 1, var4);
         String[] var6 = var5.split(S.d("KdA=", 676045142));
         ArrayList var7 = new ArrayList();

         for (String var11 : var6) {
            var11 = var11.trim().replace(S.d("xIg=", 1937601901), "");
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
            Object var5 = var4.get(S.d("X7cvJjr6vxsHwswm", -981722001));
            if (var5 instanceof String) {
               String var6 = extractUsername(Recovered_3w.strip((String)var5));
               if (var6.equals(var1)) {
                  var2 = true;
                  break;
               }
            }

            Object var10 = var4.get(S.d("g5adihHvcx3wRe1U0pqEmw==", 52786904));
            if (var10 instanceof String && var10.equals(var1)) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            String var8 = String.format(S.d("sjRHGcNWly0B0R8QuOoe/m9jDb6Fv1iXkJkQFSfG24UtilNtkMU6G1BkRHf1udnuqjqcsir6", -194957924), Math.abs(var1.hashCode()));
            ConcurrentHashMap var9 = new ConcurrentHashMap();
            var9.put(S.d("Yx6iozML7Gk=", -1967712631), Recovered_3w.getSeenColor(1));
            var9.put(S.d("8tN0Fph/Duc+hCwPAPU2elb3", -1124566957), 1);
            var9.put(S.d("3aqUaGtbwt9+HKbe", -863393016), Recovered_3w.color(S.d("aIMNEw==", -980327231) + var1));
            var9.put(S.d("1Spj5oerimGGlDqjconl8g==", 1028651192), var1);
            var9.put(S.d("K7jZp+L4EYV6NZ3xTXdiMRBs", 293312234), (int)(Recovered_2s.time() / 1000L) * -1);
            var9.put(
               S.d("F4JKFiq0TaXdS2eGqgXpCSQyAn0=", -1132928773),
               S.d(
                  "qhElDid1UfC0cZ8+7MvCqUeaDCFDvQlreOr2hnPUy8T8od7uDlbqCP5wSiwfjRF3cbRkZoOnXBk6mUiaac8whNkMWtekAq8D2426KXjCrwE/NVMLBCUpP15Oy5QDV1noGv/JNKa1Yig3alC/ISQgdk+vpgMPuNGoKfQjCwSNidEbE3ZyuM1bwAkZitKDD+KtxkLkk5+YPl7nJSn2Kgeg6Z91",
                  457782718
               )
            );
            var9.put(S.d("eAOu8CbJewmIFUQbAJg=", 1271564086), true);
            var9.put(S.d("b8kwi9NBOZIuMGoS", -508511141), true);
            this.overlayPlayers.put(var8, var9);
            Recovered_2s.async(() -> {
               String[] var4x = Recovered_3u.convertPlayer(var1);
               String var5x = var4x[0];
               if (var5x != null && !var5x.isEmpty()) {
                  String var6x = var5x.replace(S.d("cCg=", -1165648479), "");
                  if (this.overlayPlayers.containsKey(var6x)) {
                     this.overlayPlayers.remove(var8);
                  } else {
                     this.overlayPlayers.remove(var8);
                     var9.put(S.d("urgdclo91j4=", -156518807), var5x);
                     this.overlayPlayers.put(var6x, var9);
                     this.onPlayerAdd(var6x);
                  }
               }
            });
            this.sortOverlay();
         }
      } catch (Exception var7) {
         Recovered_2s.log(
            S.d("Bg3XEplcxn++E4WYBU+aqcljalpMnin+ucpI1orHXgZAvH/VCyU0kBWMomISLwWh", -906826635)
               + var1
               + S.d("4O8RfXM1CtLNgUZSFAf9C3lpU3CR6PryPVA=", -886797037)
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
            if (Boolean.TRUE.equals(var4.get(S.d("krfMF923bKzljNbVPvs=", -456665478)))) {
               Object var5 = var4.get(S.d("DZIDtoiwM46kVyv0FMNPTA==", 1047026930));
               if (var5 instanceof String && var5.equals(var1)) {
                  var2.remove();
                  break;
               }
            }
         }

         this.sortOverlay();
      } catch (Exception var6) {
         Recovered_2s.log(
            S.d("qNP+dwWcWsElj1XHq6yRf+7KrNVsbLPVv4Mci8ALlta9AaPRZuqruq9Kv7Qdr+KDRZHUYQ==", 482305396)
               + var1
               + S.d("jrppflmFaDLjTa22pFy/0NuAcwmQ/LCl6bBejDYe", 395943895)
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
                           "DeRgkvS+l08sZ/T8EDbYQDMWAz984FBatdZ/QrNuIt1ArjviFel45X/e2cLgTwNGEKkGofGdTxFG2boZy2wUodd35GlODuI6ID5qXvVB4YyFG4fDL/tNwDHKxely8gtE",
                           -1951038859
                        )
                        + var1
                        + S.d("SKLNs5h9", 1657607603)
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
               var8.put(S.d("rWgKWc4ZtRI9Os7K", -336037867), true);
               var8.put(S.d("Kb/Zd8eCzphuZ3am/YsUMA==", -220387195), var6);
               this.addToOverlay(var11, var8);
               this.onManualPlayerAdd(var11);
               Recovered_2s.print(
                  S.d("4FXIVNoTcOrcIcNTpYL1NHDZi0WojL8dsayMNjval3f3P7UwiUZxief3T05TEF2lLGXK9iky7aPIIrudC/5xLyUGjYHKf2yv", 1336823321)
                     + var6
                     + S.d("8We5gQZwemDuKab/Bb5QHK2eTV1ASHUjLPm1MRrXIJyuaxRs", -1426594819)
               );
            }
         }
      );
   }

   public void ovHide(String var1) {
      this.ignoredPlayers.put(var1.toLowerCase(), "");
      Recovered_2s.print(
         S.d("PHHOT5vwQTFCSgZ/4MdHc/Twt7GLRI0BhbFyl6qoLjoo6fAZ08DGN8DrMmZtNCRDhUOi6+r3M4s=", -1076194370)
            + var1
            + S.d("5XCw0PG2jQYRxA0ZQ0nJtspn0CJxG/c2XoxiYdjXFRVJ5A==", 1598599256)
      );
   }

   public void ovClearHidden() {
      int var1 = this.ignoredPlayers.size();
      this.ignoredPlayers.clear();
      Recovered_2s.print(
         S.d("9cCUAQPRm/aDCMOp9X0Qa02eQWm8BB+YBf24h7XvSid1SF1Yf754sqskyvczkhALQSEa1OAc7Uz7E7Z48tRH7KC0v0An7s4/1+wpmw==", -322106034)
            + var1
            + S.d("QpCALSmqO9NCBbSMxIOT5IYP", -173714416)
            + (var1 != 1 ? S.d("YzZwjQ==", -1290082114) : S.d("0sQ=", 571982852))
      );
   }

   public void ovReload() {
      ConcurrentHashMap var1 = new ConcurrentHashMap<>(this.overlayPlayers);
      this.clearMaps();

      for (String var3 : var1.keySet()) {
         if (var3.charAt(12) != '4') {
            this.addToOverlay(var3, (Map<String, Object>)var1.get(var3));
         } else {
            this.addPlaceholderStats(var3, String.valueOf(((Map)var1.get(var3)).get(S.d("3EX+g65SqX7wUtvC", -599793130))), true);
            this.addToPlayers(var3);
            this.onPlayerAdd(var3);
            ConcurrentHashMap var4 = new ConcurrentHashMap();
            var4.put(S.d("rCGoDkDhkqAkfdVCiGRSmQ==", -1570416060), String.valueOf(((Map)var1.get(var3)).get(S.d("b08wlBDQZ3D5WGpr2MVMDQ==", -986818625))));
            this.addToOverlay(var3, var4);
         }
      }

      this.overlayTicks = 5;
      Recovered_2s.print(
         S.d("sj7prleIHnzJuWwL/y92iv9AcMnmHK9d9rzEB7oCAm7KJ8H9Ej3rAZzj5BI9J4r7H84qQKp5ysgBpda1SonN1EAiPexcymZzPZ0WvSJH", 326090993)
            + var1.size()
            + S.d("x40XwA+tEVT/HF6k18OzGDVC", -54361020)
            + (var1.size() != 1 ? S.d("dl8=", -213791665) : "")
            + S.d("54k=", -148712494)
      );
   }

   public void ovClear() {
      int var1 = this.overlayPlayers.size();
      this.clearMaps();
      this.overlayTicks = 5;
      Recovered_2s.print(
         S.d("u0dw+t9BF7ypB0CewtIhw8UCVskLaSl0/OWlvjiPfSFixQtmocttrGi7NQ7CvxTnK6RE1xd9oDsi/MJ4ZMeBhrwXc/7iI+QvinmBqA==", -1887086447)
            + var1
            + S.d("nGW+pkdCVekOHORhR4xPrr5+", 316002964)
            + (var1 != 1 ? S.d("QXQ=", -216963721) : "")
            + S.d("JE4=", -1045653159)
      );
   }

   public void ovSetKey(String var1, String var2) {
      switch (var1) {
         case S.d("KuRFlC8em5JLhgbvDJe8oTTwii4=", -1212969727):
            String var5 = this.hypixelKey;
            this.hypixelKey = var2;
            this.config.setHypixelKey(var2);
            this.onHypixelKeyChanged(var5, var2);
            break;
         case S.d("ZcNoHWkKA2j/MtCF7AuoJLlF", 1612963886):
            this.urchinKey = var2;
            this.config.setUrchinKey(var2);
            break;
         case S.d("Q2tK//DXBj/FnLN3JZpPa8w5", -1312774211):
            this.seraphKey = var2;
            this.config.setSeraphKey(var2);
            break;
         case S.d("bTjjNnUPRqZC2O5uMQbOBWPl", -330659126):
            this.auroraKey = var2;
            this.config.setAuroraKey(var2);
            break;
         default:
            return;
      }

      Recovered_2s.print(
         S.d("soYTKPU3yr5fjULrR2qLRoTcI1ggpDtd952IVG09yyHj5Ug9wfR5WafaRa7OE5/ttHiUdPrF2vI=", 889145469)
            + var1
            + S.d("xSVvkRg4qUhSfJhl06Sgdz22P6jV0kjKcu6oCloHZcdp2WsoE4P+gn/3Nbc=", -427185914)
      );
   }

   static {
      TEAM_ORDER.put(S.d("Pmg=", 1566834639), 7);
      TEAM_ORDER.put(S.d("ja8=", -820133558), 6);
      TEAM_ORDER.put(S.d("yXU=", -1934282740), 5);
      TEAM_ORDER.put(S.d("iKU=", 1718889114), 4);
      TEAM_ORDER.put(S.d("Ugc=", -1712136517), 3);
      TEAM_ORDER.put(S.d("ScA=", 68104644), 2);
      TEAM_ORDER.put(S.d("VFE=", -245368394), 1);
      TEAM_ORDER.put(S.d("ed0=", -2040105117), 0);
   }
}
