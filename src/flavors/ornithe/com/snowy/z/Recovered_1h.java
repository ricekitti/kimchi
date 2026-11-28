package com.snowy.z;

import com.mojang.authlib.GameProfile;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_87604186;
import net.minecraft.unmapped.C_97147141;

public final class Recovered_1h {
   public static final String CAT = S.d("X5U8mU4GmJknhnO8Tqp6jGAI", 670503438);
   private static final Pattern GAME_ID = Pattern.compile(
      S.d("tEOd2Ycs26S3rSwar1SLR6xo9Y7bDpi/n+dT3cwMqOWZBC9gWwO69O3g55jvV9n83pMtR4AxNj2GKpZoGHeL3OIhHdsrnKZFH6pbRDUJ4PYqaA==", 735478920)
   );
   private static Recovered_1h instance;
   private final Property enabled;
   private final Property hideGameId;
   private final Property hideLevel;
   private final Property shownLevel;
   private final Property shownFill;
   private final Property customName;
   private final Property name;
   private final Property originalSkin;
   private final Property skinName;
   private volatile String realName;
   private volatile String gameName;
   private volatile String shownName = "";
   private volatile String gameId;
   private final Map<String, String> cache = new HashMap<>();
   private static C_87604186 ownSession;
   private static UUID ownId;
   public static volatile boolean previewing;
   private boolean swapped;
   private int realLevel;
   private float realFill;

   public Recovered_1h(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("Y4WGQoOJp1On6ILgnmZ6cuY6", 1110768704),
         S.d("wiNrJ+yVbINCjx5lypQ=", -1218601963),
         false,
         S.d(
            "xSOysAbThV5gfkyix+dCf/msCZ0KrJ6hb7FgmU7J4opyDbcgALAFaDI3d2Cv7BJMsK7PWzCQrfShR352H1I0J26V8j9lnu325iuJRCWHSyDU4qidmVMXp1Sn/f4jggneLmfcvg==",
            -1836518961
         )
      );
      this.hideGameId = var1.get(
         S.d("V4D24qbskjKL0xVUP1mpAcIY", -456374461),
         S.d("ikaZLcltSM7QaXAvtHxLw/srqtrMX1fF", -1988248985),
         true,
         S.d("CYnbY4Y/19yHewks5fXcU9qSQprIGX2g7Kpj54UbF/E8TWlN/BAAv6TFrYmiADSYlhf2xcy0PNEN1nRYjsazlisZ", -896333630)
      );
      var1.getCategory(S.d("ULlASnCzltdzgdKAS6mYfz2o", -801788876)).remove(S.d("16gmyMLOtdVbd4zzbvLYh1Ku", 158012394));
      var1.getCategory(S.d("IhRIPVnyW5qWICVLEL8T8z8C", 1023785311)).remove(S.d("F6qY77YkBtykZ7Ub7qSPRREKRVE=", -1709234062));
      this.hideLevel = var1.get(
         S.d("wjlb0ZScQ85hlPNGy81cNKRj", -247054846),
         S.d("UMIVAEFxMayy4hKr2nU0s312F0DtgexZ", 1507042530),
         true,
         S.d("QM+vrOmOLcaUsdtuFSSkU4FgFulFslWLHWTpWaHli98RUMcpXI7WE/LCQ4+QxHQYj8l0mLh7FP4DTcdJp474TuP/m2pwaMgaH3JN8fFs1XyXqBch", 1138687318)
      );
      this.shownLevel = var1.get(
         S.d("fuqtLtc1hhxkdk0q71qcanOd", -453318051),
         S.d("V24/Nrdhx1dXYEzo0sMjyJaCVk2eog==", -1110329533),
         0,
         S.d("cghozQwqvjzbIn1EZfydasnEaAABkFzlZwbGVHAVmD+E0rzyRai4Br93G8+IBg3d", 1879295909),
         0,
         9999
      );
      this.shownFill = var1.get(
         S.d("zQqGbQvcYocPgXDjyuiVqerf", -1031469138),
         S.d("f+pEb728Snk2HwElQ32ENpectn8=", -696392506),
         0,
         S.d("+CAQkoW7/NJ9FKIsVthFEnyWJAPgYmVxp7fWXKKT1X7vLTjEDI/1BA==", 741303116),
         0,
         100
      );
      this.customName = var1.get(
         S.d("MG4OzifZCRuBwUYkaCbsXUWE", -1735770676),
         S.d("xMy3CW8Tdrl24FdoTX0vv1QbO/zghw==", -923496007),
         true,
         S.d("IGJRUIc4glDViZetPatMX7VwjfUWjn53ncUbMh66P31mGf29tUncOU4Fbo3MWx/92YQt67NXH/vnP0zSl0zKRg==", -1661668752)
      );
      this.name = var1.get(
         S.d("fy9ucXBo3w71m/ShKASsIt6Z", -1887565023),
         S.d("lW25X6W0l0E=", 334748065),
         S.d("fZRQ3HuzwERJEg==", -432164924),
         S.d("+PLbIZIew5TxKv1fj/2kacwM2Lu56+Vzoo8is4Sm3kfT6Zl4Yb8YFSPoa3NSeWeKtdp9vBtO7d5iWzJWzb6YEuj2QOOtNisB1RE=", 1241559889)
      );
      this.originalSkin = var1.get(
         S.d("6KUm9sx45f3kBCB8e7thMe22", -982353385),
         S.d("Agptf8MAjtK5JfzkicTFXbJqyU0AUJoUDOs=", -1575661582),
         false,
         S.d("vFgwuNWBY/sSniNmyrhmtxtRtrRdG689PTaCrP5H3Egzmb3zYkR4SJuRtZYZ2Ja2Yf5XnyzUex0neGLg5YZ+USrl", 283549782)
      );
      this.skinName = var1.get(
         S.d("PI49MT7eZfcmMJBUw46DAjXa", -1785797499),
         S.d("XxhQktzz5wIhEsWVn16/Ura9", -327735109),
         "",
         S.d("N+GmRuTDNK6a9L3mGeyGKdaDsLfwwOUuuYj3ueu/C0W2R0ok7ko0URGViXlWNynK/oeIUYyBKEu3URwGNMJedz8UE9IGNLsRhY05Bf23SdTf8lv2sT4HwAyJDJKcfgsR", -1019227352)
      );
      var1.getCategory(S.d("5fXaF4+U6u0d/i8zNSfXljYZ", -65680455)).remove(S.d("S8zNEYOLXtv01fkR0UpajpDTgsU=", -503528571));
   }

   public Property originalSkinProp() {
      return this.originalSkin;
   }

   public Property skinNameProp() {
      return this.skinName;
   }

   public static C_22168528 skin(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_0.location(var1);
   }

   public static String skinModel(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_0.model(var1);
   }

   private static boolean isOwn(GameProfile var0) {
      C_87604186 var1 = Minecraft.m_20213497().m_69521290();
      if (var0.getId() != null && var1 != null) {
         if (var1 != ownSession) {
            GameProfile var2 = var1.m_57854410();
            ownId = var2 == null ? null : var2.getId();
            ownSession = var1;
         }

         return var0.getId().equals(ownId);
      } else {
         return false;
      }
   }

   private static String skinAccount(GameProfile var0) {
      Recovered_1h var1 = instance;
      if (var1 == null || var0 == null || !var1.enabled.getBoolean()) {
         return null;
      }

      if (isOwn(var0)) {
         String var2 = var1.skinName.getString().trim();
         if (!var2.isEmpty()) {
            return var2;
         } else if (var1.originalSkin.getBoolean()) {
            Minecraft var3 = Minecraft.m_20213497();
            return var3.m_69521290() == null ? null : var3.m_69521290().m_46001946();
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property hideGameIdProp() {
      return this.hideGameId;
   }

   public Property hideLevelProp() {
      return this.hideLevel;
   }

   public Property shownLevelProp() {
      return this.shownLevel;
   }

   public Property shownFillProp() {
      return this.shownFill;
   }

   public static boolean hidesLevel() {
      Recovered_1h var0 = instance;
      return var0 != null && var0.enabled.getBoolean() && var0.hideLevel.getBoolean();
   }

   public static int level(int var0) {
      return hidesLevel() ? instance.shownLevel.getInt(0) : var0;
   }

   public static float fill(float var0) {
      return hidesLevel() ? instance.shownFill.getInt(0) / 100.0F : var0;
   }

   public Property customNameProp() {
      return this.customName;
   }

   public Property nameProp() {
      return this.name;
   }

   public void drawPreview(Minecraft var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var1.f_28396371 != null) {
         int var8 = var2 + var4 / 2;
         int var9 = var3 + var5 - 8;
         int var10 = Math.max(12, (var5 - 30) / 2);
         int var11 = var9 - var10 * 2;
         C_85589673.m_99423889(var8, var9, var10, var8 - var6, var11 - var7, var1.f_28396371);
         String var12 = this.name.getString().replace('&', '§');
         if (var12.trim().isEmpty()) {
            var12 = var1.f_28396371.m_98997855();
         }

         C_23014920 var13 = var1.f_21497584;
         int var14 = var13.m_09235706(var12);
         int var15 = var11 - 12;
         C_29058632.m_57734177(var8 - var14 / 2 - 2, var15 - 2, var8 + var14 / 2 + 2, var15 + 9, 1342177280);
         var13.m_27673420(var12, var8 - var14 / 2.0F, var15, -1);
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         endHud();
      } else {
         Minecraft var2 = Minecraft.m_20213497();
         String var3 = var2.m_69521290() == null ? null : var2.m_69521290().m_46001946();
         String var4 = nick(var2);
         String var5 = this.name.getString().replace('&', '§');
         String var6 = readGameId();
         if (!eq(var3, this.realName) || !eq(var4, this.gameName) || !var5.equals(this.shownName) || !eq(var6, this.gameId)) {
            this.realName = var3;
            this.gameName = var4;
            this.shownName = var5;
            this.gameId = var6;
            synchronized (this.cache) {
               this.cache.clear();
            }
         }
      }
   }

   private static String readGameId() {
      List var0;
      try {
         var0 = Recovered_36.getScoreboardLines();
      } catch (RuntimeException var8) {
         return null;
      }

      if (var0 == null) {
         return null;
      }

      for (String var2 : var0) {
         Matcher var3 = GAME_ID.matcher(var2);
         if (var3.matches()) {
            StringBuilder var4 = new StringBuilder();
            String var5 = var3.group(2);

            for (int var6 = 0; var6 < var5.length(); var6++) {
               char var7 = var5.charAt(var6);
               if (var7 == 167) {
                  var6++;
               } else if (Character.isLetterOrDigit(var7) && var7 < 128) {
                  var4.append(var7);
               }
            }

            return var4.length() >= 3 ? var4.toString() : null;
         }
      }

      return null;
   }

   private static String nick(Minecraft var0) {
      if (var0.f_28396371 == null) {
         return null;
      }

      if (var0.m_55181026() != null) {
         C_97147141 var1 = var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
         if (var1 != null && var1.m_15269411() != null && var1.m_15269411().getName() != null && !var1.m_15269411().getName().isEmpty()) {
            return var1.m_15269411().getName();
         }
      }

      return var0.f_28396371.m_98997855();
   }

   public static String transform(String var0) {
      Recovered_1h var1 = instance;
      return var1 != null && var0 != null && !var0.isEmpty() && (var1.enabled.getBoolean() || previewing) ? var1.apply(var0) : var0;
   }

   private String apply(String var1) {
      String var2 = this.realName;
      String var3 = this.gameName;
      boolean var4 = var2 != null && var1.contains(var2) || var3 != null && var1.contains(var3);
      String var5 = this.gameId;
      boolean var6 = this.hideGameId.getBoolean() && (var1.indexOf(47) >= 0 || var5 != null && var1.contains(var5));
      if (!var4 && !var6) {
         return var1;
      }

      String var7 = (this.hideGameId.getBoolean() ? S.d("rSU=", -1755237902) : S.d("9ZQ=", -2051290217))
         + (this.customName.getBoolean() ? S.d("4Cw=", -1679968327) : S.d("mU8=", 2116022424))
         + var1;
      synchronized (this.cache) {
         String var9 = this.cache.get(var7);
         if (var9 != null) {
            return var9;
         }
      }

      String var14 = var1;
      if (var6) {
         Matcher var15 = GAME_ID.matcher(var14);
         if (var15.matches() && hasId(var15.group(2))) {
            var14 = var15.group(1);
         }

         if (var5 != null && var14.contains(var5)) {
            var14 = var14.replace(var5, "");
         }
      }

      if (var4 && this.customName.getBoolean()) {
         var14 = this.replaceName(var14, var2);
         if (var3 != null && !var3.equals(var2)) {
            var14 = this.replaceName(var14, var3);
         }
      }

      synchronized (this.cache) {
         if (this.cache.size() > 1024) {
            this.cache.clear();
         }

         this.cache.put(var7, var14);
         return var14;
      }
   }

   private String replaceName(String var1, String var2) {
      if (var2 != null && !var2.isEmpty()) {
         String var3 = this.shownName;
         StringBuilder var4 = new StringBuilder();
         int var5 = 0;

         int var6;
         while ((var6 = var1.indexOf(var2, var5)) >= 0) {
            int var7 = var6 + var2.length();
            boolean var8 = (var6 == 0 || !word(var1.charAt(var6 - 1)) || var6 >= 2 && var1.charAt(var6 - 2) == 167)
               && (var7 >= var1.length() || !word(var1.charAt(var7)));
            var4.append(var1, var5, var6);
            if (var8) {
               var4.append(var3);
               if (var3.indexOf(167) >= 0) {
                  var4.append(formatBefore(var1, var6));
               }
            } else {
               var4.append(var2);
            }

            var5 = var7;
         }

         var4.append(var1.substring(var5));
         return var4.toString();
      } else {
         return var1;
      }
   }

   private static boolean word(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '_';
   }

   private static String formatBefore(String var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 + 1 < var1; var3++) {
         if (var0.charAt(var3) == 167) {
            char var4 = Character.toLowerCase(var0.charAt(var3 + 1));
            if (S.d("TXx1Es+3O+FAJwkyVS45qJ2GhcPzpd6YwGt6XjFOS5HTCw==", 1100805729).indexOf(var4) >= 0) {
               var2.setLength(0);
               var2.append('§').append(var4);
            } else if (S.d("KCVpRik9TBJLqw==", 1875263766).indexOf(var4) >= 0) {
               var2.append('§').append(var4);
            }

            var3++;
         }
      }

      return var2.length() == 0 ? S.d("/aKutQ==", 527299499) : var2.toString();
   }

   private static boolean hasId(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if (var2 == 167) {
            var1++;
         } else if (Character.isLetterOrDigit(var2)) {
            return true;
         }
      }

      return false;
   }

   public static void beginHud() {
      Recovered_1h var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && !var0.swapped && var1.f_28396371 != null && hidesLevel()) {
         var0.realLevel = var1.f_28396371.f_48390255;
         var0.realFill = var1.f_28396371.f_61630801;
         var1.f_28396371.f_48390255 = var0.shownLevel.getInt(0);
         var1.f_28396371.f_61630801 = var0.shownFill.getInt(0) / 100.0F;
         var0.swapped = true;
      }
   }

   public static void endHud() {
      Recovered_1h var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var0.swapped) {
         var0.swapped = false;
         if (var1.f_28396371 != null) {
            var1.f_28396371.f_48390255 = var0.realLevel;
            var1.f_28396371.f_61630801 = var0.realFill;
         }
      }
   }

   private static boolean eq(String var0, String var1) {
      return var0 == null ? var1 == null : var0.equals(var1);
   }
}
