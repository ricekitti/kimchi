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

public final class Recovered_0 implements HudMovable {
   public static final String CAT = S.d("HFhJ9LP8BVkovebW0t6c/LcZ", 1054788574);
   private static final String NAME = S.d("jsKhQkVm7RWKjmlu5wZdu5Ax", 1179318697);
   private static final String AUTOBLOCK = S.d("HaBYFnNoTECQ6aTcuRUWl0Hq", 382073073);
   private static final String SCAFFOLD = S.d("3Ky5k3nEuzyeNVFqk4Mqwg==", 1423739047);
   private static final String BRIDGE_ASSIST = S.d("foMfI1w9Qwr6JHO8AtQgwMlBLVbLjx5Vh0w=", 2051458693);
   private static final String STASIS = S.d("dKmzTVnwdJxtJPFT", 1934789358);
   private static final long POPUP_MS = 5000L;
   private static Recovered_0 instance;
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
   private final Recovered_2c breaks = new Recovered_2c();
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Map<UUID, Recovered_0.PlayerData> players = new HashMap<>();
   private final Map<UUID, Recovered_0.Cheater> cheaters = new LinkedHashMap<>();
   private boolean loaded;
   private final Set<UUID> announced = new HashSet<>();
   private long lastPing;
   private String popupName;
   private String popupFlags;
   private long popupAt;
   private final Queue<Recovered_0.Placed> placeEvents = new ConcurrentLinkedQueue<>();
   private static final int SCAFFOLD_VL = 10;
   private static final long SCAFFOLD_COOLDOWN_MS = 1000L;
   private static final int SCAFFOLD_WINDOW = 20;
   private static final double PLACE_REACH = 6.0;
   private static final int STASIS_WINDOW = 4;
   private static final double STASIS_EPS = 0.05;
   private static final int STASIS_FLAG_EVERY = 10;
   private static final long TAP_MS = 80L;
   private final Map<Integer, long[]> sneakTimes = new ConcurrentHashMap<>();

   public Recovered_0(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("IVOlXAiqdiXAmpK+f9W5/loe", -1228266355),
         S.d("+w61lwa0+boz6ryUkb0=", 747868297),
         false,
         S.d("scbugL3J2KUlMR4DR4X3qe8WwsKKRxuoQoQ0eBVKJrFypH+cLVk6aRODaecM4w9hTyThar4YCedbFtKxUt8/F7f9vGoZF1yhmesr+g==", -609439453)
      );
      Property var2 = var1.getCategory(S.d("ljXNf3hUvPEm+fJ9JqPElrAk", 962759805))
         .remove(S.d("ChSdn2FvddFOVGriBW1KxWBWN4oFfFoigd0wI/akwqq9qR1iIqP6Bk7i", -879617549));
      this.flagInterval = var1.get(
         S.d("/ojFYDdGa38rggNuoXkYZubc", 1276598140),
         S.d("rZjat8mX0pnjW4pyQQ1WbvE9IOIcBhPByzU=", -717640584),
         20,
         S.d(
            "YH7wlujjUOELr7yenE0OZ6/otJG//07lzpaN8FqNBQEFttx8h9+021uoXvET0R/dS9XBRdXqPYOeeaeFgSAoY7rderFZ32voJWov5JPQB1zukNXkCyxKXt5RHeQKkIHLxh1zO08h",
            -670607888
         ),
         0,
         60
      );
      if (var2 != null) {
         this.flagInterval.set(Math.max(0, Math.min(60, var2.getInt(400) / 20)));
      }

      this.ignoreTeammates = var1.get(
         S.d("IlCJTdXM3SYU7RzQUa4i+JPY", -130945974),
         S.d("RLLLO6pMnl3oILuBk++1euLK3ieUQpiu93UIEHfwUYg=", -1308945958),
         false,
         S.d("tU3YMNejczMetlA4z5yLo1An6Xt4eEQX7xaMJqxZuUCXrhkboQcrtMWB", 291848368)
      );
      this.shouldPing = var1.get(
         S.d("r9YyKCimtFNwjLFbc3N0JxXQ", 1532026334),
         S.d("C7GTpJy2hOcVmMXkHu6oqBw8lFbHSA==", 1227926513),
         true,
         S.d("LDc6oCqkbSkeR4BWXJUQvwRf8z5X5ib3Bf0wmFWFkpqYz+TP4JdbTzHei9IyWr6MQG75dRLx", -1929627418)
      );
      this.tabIcon = var1.get(
         S.d("dxP7jFhdN2yuPnaOg2vIbDnj", -958767072),
         S.d("e3zF9nZ4sZYgCgnbUll70Q==", -1888091936),
         true,
         S.d("Ldoh2I1zvHTF+w+YxkSV/5Dx0OJgo6m/hJAyStdEF8cEGFG0j607LKh78USZc+yypIVVoeydAwdC8xjyHBI=", 358650171)
      );
      this.threshold = var1.get(
         S.d("K/0ehtQ9zIiQQsnSkCBM4WlS", 409516643),
         S.d("0k30CQKVWNzB3pSKg8GdcWQnzHH0J4iUyou2lZOojCq6bg==", 1295968972),
         5,
         S.d("+/k/qf8mB9GLHjVXdlAnU1y+GiZNGYrP8Yd+EXf8Ku/Mo4A6f9tqAtnpkI1guOtzhW/5xjISy6Df2Bbj+E8WXM0RUUFVo/pKXijakQjo/H7okJ8Q", 892492864),
         1,
         20
      );
      this.popup = var1.get(
         S.d("HfgPhUYV1NuyHVMThOdBA8w5", -1373626507),
         S.d("6tni/ktr9w6UpKMY/coprWn/2jZj5WbFQaE=", -318736057),
         true,
         S.d("wEsdM6SnCMM0vbXqd4VVLIyq3tjPGRNMDfoYe98Kpn1Q8KG7RD64cwzkvM1aYCftrd1u7KKomxnurqj2oCUhg/LCJVnsJv8zFyNIE7smLC4xTnP0ZirxOw==", -456576246)
      );
      this.nametagMark = var1.get(
         S.d("l0LIPTl8mMHQB8hyiWp3O0ci", -791994420),
         S.d("OLUlEKtEFOY5R+7vBOMCi6RI/S3CpbR+", 542897190),
         true,
         S.d("4uqDMtg9QFmq69FBpgeErOCT+uDoqwIopixHniuTpaQvY6CmvdMju4jATVlnx7FXXBPIrxWPPnOtvfaPn0zxopsn", -643717714)
      );
      this.blacklistWarn = var1.get(
         S.d("HgHEFtQU3Jx54KGQjB3HNqJG", 2073471076),
         S.d("YIbzJzlg7YcHZxH82UvFNv54Pg2j9sTmKWDGv/GIo3W78Q==", -810637076),
         true,
         S.d("p34gZR89vifkGpT9JJ8klSR3yx3pEV8bvemepAX9PkybZ7gMFUADOYjp/Ijut1kxxj++/8WBQyagKFI927yB9NYlvIfKCL1Do4AtQAQdIGNcAqX+9agJ11C8S7o=", -314063208)
      );
      this.autoblock = var1.get(
         S.d("lHX2j4udXyhItHAwmyJ8oSv9", -984735727),
         S.d("QbCBD5CEyxrlL9lHDqNkc4OZ", 1292356802),
         true,
         S.d("10bvmcoP7so57ZSnLZxn+Tcq2nG3Jj3ppR75Z6iz0ZMxdvRsUqixuhKjZxpQ5A==", 906640119)
      );
      Property var3 = var1.getCategory(S.d("e+uiL1c7nFuOP8cXOybCVa8Y", 1009343383)).remove(S.d("0/Q99cl1BhQJ/Fdu", -364422217));
      var1.getCategory(S.d("uNQjotMjBM8MEXFaJlahm7vS", 1963186120)).remove(S.d("1RLtcpXoPKHzzA==", 1871866049));
      this.scaffold = var1.get(
         S.d("5EtswtXWIbfoFK7ORYuH0vYG", 2063102328),
         S.d("YUoAI1DsoF32+3xq/72qGA==", -203328406),
         var3 == null || var3.getBoolean(true),
         S.d(
            "bkUKBRo6vYfjtb8yI0Ljmx0WHLsVu+x0y7GFPYL/RvqpQWc1WtX3rxrtF3gLzKs7yqkj2WqUpfDytDTO7HBRNMvgaEfKRjcgVv/4xevKKeUQsJe7OY7MlxqYz604JGeDNAoJP0bmgH8=",
            1648929917
         )
      );
      this.bridgeAssist = var1.get(
         S.d("UNYk1na2T75RTL8zrhpwpRLh", 2104492920),
         S.d("m9Pj9ZjkInMRnc+0zGTIUYXAYgTL/VA+QoM=", -834475940),
         true,
         S.d("BHs/ajI35WZs8I54hHsdQzQ9SLJk6qhjgrAyh/AqCguxNquWjStVJfL9iKEHigIwuNRBndY/Sc1l214IVfn6JV0DP700uzgjOkWZphTLsMzcr6Cdfxg=", -1249547410)
      );
      this.stasis = var1.get(
         S.d("VrVRd2RItE4mZT0EjmivHaGN", -1911421652),
         S.d("kZsliBFQ3g4K9Rq2", -2012437840),
         true,
         S.d(
            "j9CS7dZ2WBgRvmWdKzDTgoyBPbROs8lc1A+z2Ztu1b9Kl5GCMt7DKreLLilAuyhwtqc/867ZUhJVeyqiSAETXqK+nb4+lQqGXJxRv5CoWo7+UoRoN0jbKKOdKOQ0lOhgaw5DB7vKeuk=",
            -1309365578
         )
      );
      this.fastMine = var1.get(
         S.d("JYjDnmWIINtqePy4Tye1URXz", 207994799),
         S.d("WdIRrMfbDv9N0tsZayYvMuBh", 1051523470),
         true,
         S.d("i5rC2VjIuNgtyX1a1k9r+XvMkb2lAGfE7GPa4OEN0uoSB57Z/4UNS6fqoWuDzEH6568i+EgE6cnrlo493h8RV+UCubapxaRIgzkUnGHySgsMKGflN4NZHUsbMhI=", 597105083)
      );
      this.noBreakDelay = var1.get(
         S.d("uK6f1zFN450o/02h+145Ve7Y", 680991242),
         S.d("0LwS4q8g0+gcOp705pp83WNSNVEHsk1b/H8gOg==", 904385848),
         true,
         S.d("9LWQ6JZTR2hj4gP4DixEY4+1IUqplCRf/5TmdUBCM1terbvoHPP8E0HjB5zrBi3/l57/EB2b5oiosCoTc3yusvt2", -63225047)
      );
      this.scale = var1.get(
         S.d("MlU0mkSFjgNQWQTVfhIVR1Oe", 986279486),
         S.d("L6MCEK5vk5hXmh6nVFXi8qgHDhPSLA==", 898892790),
         100,
         S.d("Oa3x5kXPwi9L83bf5OY3Z2wVD+nD1pdMb6C09iRW", 1576525804),
         50,
         200
      );
      this.hudX = var1.get(S.d("i+QzcifLaVj16o8axTtx8tBE", 87811058), S.d("2SAKBUhK+wiQHpMG1gE=", 1241457664), 0.5, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("YCBlA/nd233hnmrfa+PsLmhI", -851156106), S.d("vwKTxraih7YkZyJED+Q=", 967066991), 0.12, "", 0.0, 1.0);
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            if (Recovered_0.this.enabled.getBoolean() && Recovered_0.this.bridgeAssist.getBoolean() && var1 instanceof hk) {
               Recovered_0.this.noteSneak((hk)var1);
            }

            if (Recovered_0.this.enabled.getBoolean() && (Recovered_0.this.fastMine.getBoolean() || Recovered_0.this.noBreakDelay.getBoolean())) {
               Recovered_0.this.breaks.onPacket(var1);
            }

            if (Recovered_0.this.enabled.getBoolean() && Recovered_0.this.stasis.getBoolean()) {
               if (var1 instanceof fv) {
                  fv var2x = (fv)var1;
                  Recovered_0.this.noteBlock(var2x.b(), var2x.a());
               } else if (var1 instanceof fz) {
                  for (fz.a var5 : ((fz)var1).a()) {
                     Recovered_0.this.noteBlock(var5.a(), var5.c());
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

   public static boolean marksNametag(wn var0) {
      Recovered_0 var1 = instance;
      return var1 != null && var1.enabled.getBoolean() && var1.nametagMark.getBoolean() && var0 != null && var1.isCheater(var0.aK(), var0.e_());
   }

   public static String decorateTab(bdc var0, String var1) {
      Recovered_0 var2 = instance;
      return var2 != null
            && var2.enabled.getBoolean()
            && var2.tabIcon.getBoolean()
            && var0 != null
            && var1 != null
            && var2.isCheater(var0.a().getId(), var0.a().getName())
         ? S.d("m8ESnY0nY7SDgcwo", -1583017159) + var1
         : var1;
   }

   private boolean isCheater(UUID var1, String var2) {
      return this.cheaterFor(var1, var2) != null;
   }

   public static boolean isCheater(String var0) {
      Recovered_0 var1 = instance;
      return var1 != null && var0 != null && var1.cheaterFor(null, var0) != null;
   }

   public static boolean blacklist(String var0, String var1) {
      Recovered_0 var2 = instance;
      if (var2 != null && var0 != null && !var0.trim().isEmpty()) {
         var0 = var0.trim();
         var2.load();
         Recovered_0.Cheater var3 = var2.cheaterFor(null, var0);
         if (var3 == null) {
            UUID var4 = UUID.nameUUIDFromBytes(
               (S.d("TI3UuyXL9/0WGz6ztJ72NEo09lqFXcRQS7Y=", 641987077) + var0.toLowerCase()).getBytes(Charset.forName(S.d("HwlTyyys1gBYjQ==", 324235874)))
            );
            var3 = new Recovered_0.Cheater(var4, var0);
            var2.cheaters.put(var4, var3);
         }

         var3.name = var0;
         var3.reason = var1 != null && !var1.trim().isEmpty() ? var1.trim() : S.d("G/cur5MT0N1IOWWKQszMAg==", 918071908);
         var2.save();
         return true;
      } else {
         return false;
      }
   }

   public static boolean unblacklist(String var0) {
      Recovered_0 var1 = instance;
      if (var1 != null && var0 != null) {
         var1.load();
         Iterator var2 = var1.cheaters.values().iterator();
         boolean var3 = false;

         while (var2.hasNext()) {
            if (var0.equalsIgnoreCase(((Recovered_0.Cheater)var2.next()).name)) {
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

   private Recovered_0.Cheater cheaterFor(UUID var1, String var2) {
      this.load();
      if (var1 != null) {
         Recovered_0.Cheater var3 = this.cheaters.get(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (var2 != null && !var2.isEmpty()) {
         for (Recovered_0.Cheater var4 : this.cheaters.values()) {
            if (var2.equalsIgnoreCase(var4.name)) {
               return var4;
            }
         }
      }

      return null;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == ave.A().h) {
         this.players.clear();
         this.announced.clear();
         this.breaks.clear();
         this.sneakTimes.clear();
      } else {
         if (this.enabled.getBoolean() && var1.entity instanceof wn) {
            wn var2 = (wn)var1.entity;
            if (!this.announced.contains(var2.aK())) {
               Recovered_0.Cheater var3 = this.cheaterFor(var2.aK(), var2.e_());
               if (var3 != null) {
                  this.announced.add(var2.aK());
                  Conditions.message(
                     S.d("ZuDffHW0Iu5+SEPfH3fq9fDp", -105540411),
                     S.d("Tvm+5A==", 368063707)
                        + var2.e_()
                        + S.d("b32yfKYvXCfuRdXt5l3Uu7BVm/KuwjN17mZcd+JeipRXLudcMlAlAF4D", -1585262788)
                        + var3.describe()
                        + S.d("YBc=", -1612701987)
                  );
                  if (this.popup.getBoolean()) {
                     this.popupName = var2.e_();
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
         ave var2 = ave.A();
         boolean var3 = var2.F() && var2.f != null && var2.f.j.size() <= 1;
         if (this.enabled.getBoolean() && var2.h != null && var2.f != null && !var3) {
            this.load();
            this.attributePlacements(var2);
            HashSet var4 = new HashSet();

            for (wn var6 : new ArrayList(var2.f.j)) {
               if (var6 != null && var6 != var2.h && !ignored(var2, var6)) {
                  UUID var7 = var6.aK();
                  var4.add(var7);
                  this.announcePrevious(var2, var6);
                  Recovered_0.PlayerData var8 = this.players.get(var7);
                  if (var8 == null) {
                     var8 = new Recovered_0.PlayerData();
                     this.players.put(var7, var8);
                  }

                  this.record(var6, var8);
                  if (this.autoblock.getBoolean() && var8.autoblockTicks >= 10) {
                     this.flag(var2, var6, S.d("E47t41doz5/3c75AQk09Jyva", -1084105154), 1);
                     var8.autoblockTicks = 0;
                  }

                  if (this.bridgeAssist.getBoolean() && this.bridgeAssist(var6, var8)) {
                     this.flag(var2, var6, S.d("Kqaye+79bkYOgrRZEdK0qjnxBj9EYf2LwEY=", 870953523), 3);
                  }

                  if (this.scaffold.getBoolean() && this.scaffold(var6, var8)) {
                     this.flag(var2, var6, S.d("eOqUfs6viN8H9C+/WDT3KQ==", -1637565656), 1);
                  }

                  if (this.stasis.getBoolean() && this.inStasis(var6, var8)) {
                     if (++var8.stasisTicks % 10 == 0) {
                        this.flag(var2, var6, S.d("trKQgazJjNb/vQ7C", 1096359439), 1);
                     }
                  } else {
                     var8.stasisTicks = 0;
                  }
               }
            }

            this.players.keySet().retainAll(var4);
            final ave var9 = var2;
            this.breaks.process(var2, this.fastMine.getBoolean(), this.noBreakDelay.getBoolean(), new Recovered_2c.Flagger() {
               @Override
               public void flag(wn var1, String var2x, int var3x) {
                  if (!Recovered_0.ignored(var9, var1)) {
                     Recovered_0.this.flag(var9, var1, var2x, var3x);
                  }
               }
            });
         }
      }
   }

   private static boolean ignored(ave var0, wn var1) {
      return Bots.isBot(var0, var1);
   }

   private void record(wn var1, Recovered_0.PlayerData var2) {
      boolean var3 = var1.bA() != null && var1.bA().b() instanceof yo;
      boolean var4 = var3 && var1.ar && var1.as == 1;
      var2.samples.addLast(new double[]{var1.s, var1.t, var1.u, var1.C ? 1.0 : 0.0, var1.y, var1.z, var3 ? 1.0 : 0.0, var4 ? 1.0 : 0.0});

      while (var2.samples.size() > 40) {
         var2.samples.removeFirst();
      }

      var2.autoblockTicks = var1.ar && var1.bW() ? var2.autoblockTicks + 1 : 0;
      int var5 = var1.W;
      int var6 = var1.as;
      if (var2.lastSwingProgress == 0 && var6 == 1) {
         var2.lastSwingTick = var5;
         var2.lastSwingItem = var1.bA();
      }

      var2.lastSwingProgress = var6;
      boolean var7 = var1.av();
      if (var7 && !var2.lastCrouching) {
         var2.lastCrouchedTick = var5;
      }

      if (!var7 && var2.lastCrouching) {
         var2.lastStopCrouchingTick = var5;
      }

      var2.lastCrouching = var7;
   }

   private boolean scaffold(wn var1, Recovered_0.PlayerData var2) {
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

   private static boolean scaffoldGate(wn var0, Recovered_0.PlayerData var1, boolean var2) {
      int var3 = var0.W;
      boolean var4 = var0.z >= 70.0F;
      boolean var5 = var1.lastSwingItem != null && var1.lastSwingItem.b() instanceof yo;
      return var4
            && var5
            && var3 - var1.lastSwingTick <= 10
            && var1.lastStopCrouchingTick >= var1.lastCrouchedTick
            && var3 - var1.lastStopCrouchingTick > 30
            && var1.samples.size() >= 20
         ? !var2 || Math.abs(moveYaw(var0.s - var0.P, var0.u - var0.R, var0.y)) >= 90.0F
         : false;
   }

   private static boolean scaffoldShape(wn var0, Recovered_0.PlayerData var1, double[][] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var2.length - 1; var5++) {
         var3 += Math.max(Math.abs(var2[var5][0] - var2[var5 + 1][0]), Math.abs(var2[var5][2] - var2[var5 + 1][2]));
      }

      double var19 = var3 / (var2.length - 1);
      double var7 = var0.P;
      double var9 = var0.R;
      double var11 = Math.toRadians(Math.toDegrees(Math.atan2(var0.u - var9, var0.s - var7)) - 90.0);
      int var13 = baseY(var7, var0.t, var9);
      double var14 = distance(var2[var2.length - 1], var2[0]);
      boolean var16 = air(var0.s + 2.0 * Math.cos(var11), var13, var0.u + 2.0 * Math.sin(var11));
      boolean var17 = standsOn(var1.lastSwingItem, var7, var13, var9);
      boolean var18 = true;
      if (var0.C) {
         var18 = air(var7, var13 - 1, var9) && air(var7, var13 - 2, var9);
      }

      return var19 >= 0.14 && var14 > 3.4 && var16 && var17 && var18;
   }

   private static double[][] window(Recovered_0.PlayerData var0) {
      double[][] var1 = var0.samples.toArray(new double[0][]);
      double[][] var2 = new double[20][];

      for (int var3 = 0; var3 < 20; var3++) {
         var2[var3] = var1[var1.length - 1 - var3];
      }

      return var2;
   }

   private static int baseY(double var0, double var2, double var4) {
      int var6 = ns.c(var2);

      for (int var7 = 0; var7 < 3; var7++) {
         if (!air(var0, var6 - var7, var4)) {
            return var6 - var7;
         }
      }

      return var6;
   }

   private static boolean standsOn(zx var0, double var1, int var3, double var4) {
      ave var6 = ave.A();
      if (var6.f != null && var0 != null && var0.b() instanceof yo) {
         afh var7 = var6.f.p(new cj(ns.c(var1), var3, ns.c(var4))).c();
         return var7 == ((yo)var0.b()).d();
      } else {
         return false;
      }
   }

   private static boolean air(double var0, int var2, double var3) {
      ave var5 = ave.A();
      return var5.f != null && var5.f.d(new cj(ns.c(var0), var2, ns.c(var3)));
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

   private void noteBlock(cj var1, alz var2) {
      afh var3 = var2.c();
      if (var3.t() != arm.a && var3.t().c() && var3.d()) {
         this.placeEvents.add(new Recovered_0.Placed(var1, var3));
      }
   }

   private void attributePlacements(ave var1) {
      if (var1.f != null) {
         Recovered_0.Placed var2;
         while ((var2 = this.placeEvents.poll()) != null) {
            wn var3 = null;
            double var4 = 36.0;
            double var6 = var2.pos.n() + 0.5;
            double var8 = var2.pos.o() + 0.5;
            double var10 = var2.pos.p() + 0.5;

            for (wn var13 : var1.f.j) {
               Recovered_0.PlayerData var14 = var13 == var1.h ? null : this.players.get(var13.aK());
               zx var15 = var13.bA();
               if (var14 != null
                  && var15 != null
                  && var15.b() instanceof yo
                  && ((yo)var15.b()).d() == var2.block
                  && (var13.ar || var13.W - var14.lastSwingTick <= 3)) {
                  double var16 = var13.s - var6;
                  double var18 = var13.t + var13.aS() - var8;
                  double var20 = var13.u - var10;
                  double var22 = var16 * var16 + var18 * var18 + var20 * var20;
                  if (var22 < var4) {
                     var4 = var22;
                     var3 = var13;
                  }
               }
            }

            if (var3 != null) {
               Recovered_0.PlayerData var24 = this.players.get(var3.aK());
               var24.placeTicks.addLast(var3.W);

               while (var24.placeTicks.size() > 40) {
                  var24.placeTicks.removeFirst();
               }
            }
         }
      }
   }

   private boolean inStasis(wn var1, Recovered_0.PlayerData var2) {
      if (var1.au() || var1.bA() == null || !(var1.bA().b() instanceof yo)) {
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
         if (!var1.ar && var1.W - var2.lastSwingTick > 4) {
            return false;
         }

         for (int var12 : var2.placeTicks) {
            int var13 = var1.W - var12;
            if (var13 >= 0 && var13 <= 10) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean hasSupportBelow(wn var0) {
      ave var1 = ave.A();
      if (var1.f == null) {
         return true;
      }

      aug var2 = var0.aR();
      int var3 = ns.c(var2.b - 0.1);
      int var4 = ns.c(var2.a);
      int var5 = ns.c(var2.d);
      int var6 = ns.c(var2.c);
      int var7 = ns.c(var2.f);

      for (int var8 = var4; var8 <= var5; var8++) {
         for (int var9 = var6; var9 <= var7; var9++) {
            if (!var1.f.d(new cj(var8, var3, var9))) {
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

   private void noteSneak(hk var1) {
      List var2 = var1.a();
      if (var2 != null) {
         for (Object var4 : var2) {
            pz.a var5 = (pz.a)var4;
            if (var5.a() == 0 && var5.b() instanceof Byte) {
               boolean var6 = ((Byte)var5.b() & 2) != 0;
               long var7 = System.currentTimeMillis();
               long[] var9 = this.sneakTimes.get(var1.b());
               if (var9 == null) {
                  if (!var6) {
                     continue;
                  }

                  if (this.sneakTimes.size() > 256) {
                     this.pruneSneaks(var7);
                  }

                  var9 = new long[]{0L, 0L, -1L, 0L};
                  this.sneakTimes.put(var1.b(), var9);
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

   private long lastTapMs(wn var1) {
      long[] var2 = this.sneakTimes.get(var1.F());
      return var2 != null && var2[2] >= 0L && System.currentTimeMillis() - var2[1] <= 400L ? var2[2] : -1L;
   }

   private boolean bridgeAssist(wn var1, Recovered_0.PlayerData var2) {
      int var3 = var1.W;
      int var4 = var2.lastStopCrouchingTick;
      if (!var1.av() && var4 > 0 && var4 != var2.lastCountedUnsneak && var3 - var4 <= 2) {
         int var5 = var4 - var2.lastCrouchedTick;
         boolean var6 = var1.bA() != null && var1.bA().b() instanceof yo;
         boolean var7 = var2.lastSwingTick >= var4 - 1 && var2.lastSwingTick <= var4 + 2;
         long var8 = this.lastTapMs(var1);
         boolean var10 = var5 >= 1 && (var8 >= 0L ? var8 <= 80L : var5 * 50L <= 80L);
         if (var10 && var6 && var1.z >= 70.0F && var7) {
            var2.lastCountedUnsneak = var4;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void flag(ave var1, wn var2, String var3, int var4) {
      if (!this.ignoreTeammates.getBoolean() || !Teams.isTeammate(var1, var2)) {
         Recovered_0.PlayerData var5 = this.players.get(var2.aK());
         if (var5 == null) {
            var5 = new Recovered_0.PlayerData();
            this.players.put(var2.aK(), var5);
         }

         int var6 = var5.flags.containsKey(var3) ? var5.flags.get(var3) + 1 : 1;
         var5.flags.put(var3, var6);
         if (var6 >= var4) {
            long var7 = System.currentTimeMillis();
            int var9 = 0;

            for (int var11 : var5.flags.values()) {
               var9 += var11;
            }

            boolean var14 = this.isCheater(var2.aK(), var2.e_());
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
                  S.d("P1y+ocjAlDkQm9rfP6bTBGvO", -660361525),
                  teamName(var1, var2) + S.d("ao5dlfO5vHBzmdavMHkTf+Ua0huK34h4ZyU=", 2029289906) + var3 + S.d("mBiKC6hKB2u/f8fR", -512904133) + var6,
                  flagLineId(var2, var3)
               );
               if (this.shouldPing.getBoolean() && var7 - this.lastPing >= 1500L) {
                  this.lastPing = var7;
                  var1.h.a(S.d("gjcdm9j3/rw2uBlt5Jlps/5f/3A=", -1011002043), 1.0F, 1.0F);
               }
            }
         }
      }
   }

   private static int flagLineId(wn var0, String var1) {
      int var2 = 31 * var0.aK().hashCode() + var1.hashCode();
      return var2 == 0 ? 1 : var2;
   }

   private static String teamName(ave var0, wn var1) {
      if (var0.f == null) {
         return var1.e_();
      }

      aul var2 = var0.f.Z().h(var1.e_());
      return aul.a(var2, var1.e_());
   }

   private void markCheater(ave var1, wn var2, Recovered_0.PlayerData var3) {
      Recovered_0.Cheater var4 = this.remember(var2, var3);
      this.announced.add(var2.aK());
      Conditions.message(
         S.d("Uti+wlzPrSLP7zpQ/Wdyhbe5", -2076640005),
         S.d("oju2OA==", -253153527)
            + teamName(var1, var2)
            + S.d("nKUXQefy7r9EkVhAH2ioUc8wqJ18tUlsO/0xErb0hGjmOldZ", 978935)
            + var4.describe()
            + S.d("K68=", 1946838551)
      );
      if (this.popup.getBoolean()) {
         this.popupName = var2.e_();
         this.popupFlags = var4.describe();
         this.popupAt = System.currentTimeMillis();
      }

      var1.h.a(S.d("ebkujhHknY+8YbJ/eSfiPslBIiI=", -2083954968), 1.0F, 0.5F);
   }

   private Recovered_0.Cheater remember(wn var1, Recovered_0.PlayerData var2) {
      Recovered_0.Cheater var3 = this.cheaters.get(var1.aK());
      if (var3 == null) {
         var3 = new Recovered_0.Cheater(var1.aK(), var1.e_());
         this.cheaters.put(var1.aK(), var3);
      }

      var3.name = var1.e_();

      for (Entry var5 : var2.flags.entrySet()) {
         Integer var6 = var3.flags.get(var5.getKey());
         var3.flags.put((String)var5.getKey(), Math.max(var6 == null ? 0 : var6, (Integer)var5.getValue()));
      }

      this.save();
      return var3;
   }

   private void announcePrevious(ave var1, wn var2) {
      UUID var3 = var2.aK();
      if (!this.announced.contains(var3)) {
         Recovered_0.Cheater var4 = this.cheaterFor(var3, var2.e_());
         if (var4 != null) {
            this.announced.add(var3);
            Conditions.message(
               S.d("LR4K9Nz0HiWyrfHiIVELbxVH", -2124256958),
               S.d("lricwwOCk+oJcoJi", 1788836374)
                  + var2.e_()
                  + S.d(
                     "mjNAHglOW+ztfdWydiBOMkXBpOjbwheKHuXNJ3a3ULMljzZeqH4+Y7ve2YZ4hE/0/WTUwr0cRT/k5XCEuslwxqYt7Jzu4difAf9A5oK+SfgRPYPrXsy6eE6sw1EmNKAq+kcG3A==",
                     1496848347
                  )
                  + var4.describe()
            );
            if (this.blacklistWarn.getBoolean() && this.shouldPing.getBoolean() && System.currentTimeMillis() - this.lastPing >= 1500L) {
               this.lastPing = System.currentTimeMillis();
               var1.h.a(S.d("2ySVFueizfVJz606V7Z1fTglrzg=", 1815564441), 1.0F, 0.5F);
            }
         }
      }
   }

   private static File file() {
      return new File(
         new File(ave.A().v, S.d("3G3gq3j6uLsLuA==", -1111108771)), S.d("N0BHlSM/gKzg+SZc1X7Wfm6vYZ7e8lxOsVlCel+JRoCbcyHsIWltoOl4TrR5iSiE", 1072823174)
      );
   }

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         File var1 = file();
         if (var1.exists()) {
            try (FileReader var2 = new FileReader(var1)) {
               JsonObject var4 = new JsonParser().parse(var2).getAsJsonObject();

               for (JsonElement var7 : var4.has(S.d("L42dUoyFXKnFSriVqtQ=", -881087398)) && var4.get(S.d("VJjZdrDU3++9209Q2QA=", -1185612632)).isJsonArray()
                  ? var4.getAsJsonArray(S.d("AXRrE1mkc5+7Al+UDNg=", -424621541))
                  : new JsonArray()) {
                  JsonObject var8 = var7.getAsJsonObject();
                  UUID var9 = UUID.fromString(var8.get(S.d("xHqZL78qzmw=", -3052107)).getAsString());
                  Recovered_0.Cheater var10 = new Recovered_0.Cheater(
                     var9, var8.has(S.d("BdQNTUKi0rE=", -1222685754)) ? var8.get(S.d("fU1bDYKnQ18=", -343250140)).getAsString() : ""
                  );
                  if (var8.has(S.d("Cdet1aXboGWwm+2C", -905235688))) {
                     var10.reason = var8.get(S.d("5VFrcQlxIy1s8vjJ", 394214926)).getAsString();
                  }

                  if (var8.has(S.d("kgsZWObzl3VHtA==", -137380885)) && var8.get(S.d("7jtUcucV4K47vw==", 913652408)).isJsonObject()) {
                     for (Entry var12 : var8.getAsJsonObject(S.d("ZB/iCVv/sVgZ2A==", -2104514273)).entrySet()) {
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

         for (Recovered_0.Cheater var6 : this.cheaters.values()) {
            JsonObject var7 = new JsonObject();
            var7.addProperty(S.d("563rv+PQX/4=", 2079434178), var6.uuid.toString());
            var7.addProperty(S.d("wh0B+CMVzVk=", -390998363), var6.name);
            if (var6.reason != null) {
               var7.addProperty(S.d("G0arBrkyXiScGKc3", -311932916), var6.reason);
            }

            JsonObject var8 = new JsonObject();

            for (Entry var10 : var6.flags.entrySet()) {
               var8.addProperty((String)var10.getKey(), (Number)var10.getValue());
            }

            var7.add(S.d("BapGSYcTfPkw8g==", 1656330681), var8);
            var4.add(var7);
         }

         var3.add(S.d("Be/Oex57nl8o/6Og3tQ=", 1010383307), var4);

         try (FileWriter var22 = new FileWriter(var1)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(var3, var22);
         } catch (Exception var21) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.popupName != null && !var2.t.aC && !(var2.m instanceof HudEditor)) {
         long var3 = System.currentTimeMillis() - this.popupAt;
         if (var3 > 5000L) {
            this.popupName = null;
         } else {
            avn var5 = font();
            int[] var6 = size(var5, this.popupName, this.popupFlags);
            float var7 = this.hudScale();
            int var8 = Math.round(var6[0] * var7);
            int var9 = Math.round(var6[1] * var7);
            int[] var10 = this.placeBox(var1.resolution.a(), var1.resolution.b(), var8, var9);
            float var11 = var3 < 300L ? (float)var3 / 300.0F : (var3 > 4700L ? (float)(5000L - var3) / 300.0F : 1.0F);
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
            int var13 = Math.round(-var9 + (var10[1] + var9) * var12);
            bfl.E();
            bfl.b(var10[0], var13, 0.0F);
            bfl.a(var7, var7, 1.0F);
            drawPopup(var5, 0, 0, var6[0], var6[1], this.popupName, this.popupFlags, 1.0F);
            bfl.F();
         }
      }
   }

   private static avn font() {
      return Snowy.instance.getGuiConfig().noticeFont();
   }

   private static int[] size(avn var0, String var1, String var2) {
      String var3 = S.d("pINsXKfR5GPQsq842RUtusgQ7t1wwlhFOWO5+HCRZS9ZFekKBkpamw==", 884241297);
      int var4 = Math.max(var0.a(var3), Math.max(var0.a(var1), var0.a(var2)));
      return new int[]{var4 + 16, 38};
   }

   private static void drawPopup(avn var0, int var1, int var2, int var3, int var4, String var5, String var6, float var7) {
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
               .drawGlow(S.d("YouBY2htaxGf5OkjCJTamXSfGEwD2WWp9eWvGAIKuKGdAIXbnvhkbQ==", 1479796587), var1 + 9, var2 + 4, -1275068416 | var8 & 16777215);
         }

         var0.a(S.d("XvyrbbP4uKqP45Al1OzolKNww+3A4/JCAHls3yTgufwqSAxPzao16Q==", -855693305), var1 + 9, var2 + 4, var8);
         var0.a(var5, var1 + 9, var2 + 15, Theme.text());
         var0.a(var6, var1 + 9, var2 + 26, Theme.textDim());
      } else {
         avp.a(var1, var2, var1 + var3, var2 + var4, Theme.window());
         Gradient.rect(var1, var2, var1 + var3, var2 + var4, var9, 34);
         Gradient.rect(var1, var2, var1 + 2, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         Gradient.rect(var1 + 2, var2 + var4 - 1, var1 + var3, var2 + var4, var1, var2, var1 + var3, var2 + var4, var9, 255);
         var0.a(S.d("pqmZc5Ik09nh79DaQeFvXg5x47pVMBFSxpgRcojTa8P4V+KSJCK+Sw==", -2023688403), var1 + 7, var2 + 4, var8);
         var0.a(var5, var1 + 7, var2 + 15, Theme.text());
         var0.a(var6, var1 + 7, var2 + 26, Theme.textDim());
      }
   }

   public void samplePopup() {
      this.popupName = S.d("EhzzVpuU7BY31g==", -391464697);
      this.popupFlags = S.d("aDfd0W9T7/TDpJrBJoYgkre8PShslCSD31KJySuyEqT9SAAp7HHsMTndEeTDeq2AD5U=", 1174770853);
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
   public int[] previewSize(avn var1) {
      return size(font(), S.d("dTY+37pMk4UpQg==", -1824134959), S.d("k2oMmiYbkXnGyvjKI7uSpBbuBjbXd7pjFA0+5t8+8mWKorQvxUQAzPBIgVMQtD0YVLc=", -326348930));
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      int[] var4 = this.previewSize(var1);
      drawPopup(
         font(),
         var2,
         var3,
         var4[0],
         var4[1],
         S.d("Af/175v3tjz8sA==", -1056569273),
         S.d("myP8W0WCzURxs6t3x+Lt/rTwCoW/G3Ue8m/a6szgbDUyErXPYIIhixmd1Nn7LZ/xf44=", 129514806),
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
            var1.append(var1.length() == 0 ? "" : S.d("7JcQvw==", -999489743))
               .append((String)var3.getKey())
               .append(S.d("uCz5HA==", 869689352))
               .append(var3.getValue());
         }

         return var1.toString();
      }
   }

   private static final class Placed {
      final cj pos;
      final afh block;

      Placed(cj var1, afh var2) {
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
      zx lastSwingItem;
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
