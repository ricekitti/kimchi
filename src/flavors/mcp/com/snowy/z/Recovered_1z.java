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
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;

public final class Recovered_1z {
   public static final String CAT = S.d("6v+/BVqGBxO+hQcChMv1cTN1", -1447805015);
   private static final Pattern GAME_ID = Pattern.compile(
      S.d("6+0yy89A+DipGgZjdb9AJF0vNYcHtJCZxsENJl6g5C0Qa1z+KKWE/chF0UBdUWGvh3gw+9T/xF4ZORn4PSlLZPs5F/orOAHQDHOW5+l4moy/8g==", 1538818775)
   );
   private static Recovered_1z instance;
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
   private static Session ownSession;
   private static UUID ownId;
   public static volatile boolean previewing;
   private boolean swapped;
   private int realLevel;
   private float realFill;

   public Recovered_1z(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("7hgdTSXKSoWhMGH8Fnt1i1Kx", 1802753851),
         S.d("MYhJiclc1pw5e59A4Yk=", -516135583),
         false,
         S.d(
            "s37IsJ1zOKbL39ltKWr4QBRtgL6gBvFIu+mciBWoHNQ0i9nANXLk/E5qFQUKMhzphswQm1536IRK8vaLOA4JfqOB83/iNJqMEhEWBV9i00byY4+uUJgzFVcjVaLWPcGwAKY5FA==",
            -528315639
         )
      );
      this.hideGameId = var1.get(
         S.d("xcfAWjxqfSa8eM14l3GidiRd", 408793069),
         S.d("8BxArXWHjmQSJEuMh4Y8xhQqi/J2l1sl", -1377185827),
         true,
         S.d("RvCp8lBQvI8DV4siEV53GqatR70ZnCH+xuS7xbMc/tkUjUaIEaNqXYjLfFHNcMMHRKW0hfAMAfcHehpYUmjLRciB", -1284895414)
      );
      var1.getCategory(S.d("2atMIs2C/3IHZ9Ylra4J3+mo", -798374337)).remove(S.d("Ct4nkn81bUGf+KB5ZH+6Cm7m", -333703476));
      var1.getCategory(S.d("XlXLulYOcLWUFTmjPv+Tpeuw", 77919774)).remove(S.d("ipo7NCGTIdd1vUFFr9N/mgg68I4=", -656209329));
      this.hideLevel = var1.get(
         S.d("L8SqIEfn2MwRf2ONjn3BeQ40", -318898721),
         S.d("sZKb+Ew6no1vBDgZ/Wh7E8vFmGrsllcj", -816928193),
         true,
         S.d("uIWx2Z2LgLMiGHYxp24v/HcZnc1pedFZPZKLqBIHv5gqb4iJD9us0hEbRylzZEofoTppQPsWE5yY6aFv/sjYaU8U8AeZS/CKJV/fvI9xkuGspj2p", 1102489785)
      );
      this.shownLevel = var1.get(
         S.d("Jtz/YUpYA5eqFPFyVyqj9F/o", 1530532984),
         S.d("/SgrQtWr08SEt2gjfOQFS1I1d/eEQQ==", 424403606),
         0,
         S.d("O1DDTuIEK2dNxe2saZsfQU6VYxYOlxKgbDzDRLnCk9RdDhf2RXe7/QQVs3EAnQ7Q", 1204735768),
         0,
         9999
      );
      this.shownFill = var1.get(
         S.d("J9Sk8rQWkv5u6UKDpzpbNj4/", 1188007905),
         S.d("Mr70pG13nbPRdEQlXIOdeuB3Gdc=", 1227961732),
         0,
         S.d("iMTNmMqBbERpquRhdXtKrXMJLSUZNVd8Iml0idi5z+GIS2Uu3rGgKw==", -206833184),
         0,
         100
      );
      this.customName = var1.get(
         S.d("n3YoS9pKa/Hmt3JuQosNJD+o", -2126025426),
         S.d("KU1sym6hfZdzCc75JVrgW0tu32AGWg==", 1642255496),
         true,
         S.d("h2jSKXMr02zXpLKNVVhaYfJ9o80fvNScNOzui2XJcNwJB2vDhIBMe8OkiYK1vka0KLvO3l2MukeXc+/QFY5DUg==", -1232115495)
      );
      this.name = var1.get(
         S.d("58yhulpLSX6dWnRn/6iFyMVg", -1101205261),
         S.d("0fjYQJd5+/k=", 529732209),
         S.d("2PL9xrNiSV4BHg==", 556730334),
         S.d("It6S8RYbG5d+pzmHiX3S+7T9jIfij/mVm50lMMu7Z8g70HUHYU9qIIwExKFDBdZNL8sUGz1zqYhS8uK0c0m78t7RCQjVq8hhQBY=", -375667019)
      );
      this.originalSkin = var1.get(
         S.d("+/L+uPl9eWovE/ljhZ4jpyF2", 1370864091),
         S.d("GbbiZDcEgclGr1il/lX26vxQbhvWAXeSB1M=", 2037429054),
         false,
         S.d("rU/sLQ4uWDvHhnP6co8KGzpPHHZjKQqNCOS1697laU1eWOsv9ZRDpJ9Fj4e+iw6u/feSWIUiyXQwHms23vuZvtTS", -596672745)
      );
      this.skinName = var1.get(
         S.d("+VJVOBuPmjW+TGJTAYl0GKQy", -1371296086),
         S.d("zlZkAXpesu+xnbWThdif2Gg1", -2005281051),
         "",
         S.d("iCyZr8AqmvTMVofgMn178y+Axt/lBBe5B7ZHdkbJWbQlMn7+jpIlaQaZx0/3Ugs+octQq/mu7GsXDN+cOxj9nJq2PeJ5oH90Srtm8e92QWFk6YrNk8kxG+r6lEsggJWW", -1403806732)
      );
      var1.getCategory(S.d("63bEmR63nQXYvdnG4bdx3kEc", 65087345)).remove(S.d("XCfEC3K31pcZ4SjfwMxfTblNo2s=", 1028957512));
   }

   public Property originalSkinProp() {
      return this.originalSkin;
   }

   public Property skinNameProp() {
      return this.skinName;
   }

   public static ResourceLocation skin(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_20.location(var1);
   }

   public static String skinModel(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_20.model(var1);
   }

   private static boolean isOwn(GameProfile var0) {
      Session var1 = Minecraft.getMinecraft().getSession();
      if (var0.getId() != null && var1 != null) {
         if (var1 != ownSession) {
            GameProfile var2 = var1.getProfile();
            ownId = var2 == null ? null : var2.getId();
            ownSession = var1;
         }

         return var0.getId().equals(ownId);
      } else {
         return false;
      }
   }

   private static String skinAccount(GameProfile var0) {
      Recovered_1z var1 = instance;
      if (var1 == null || var0 == null || !var1.enabled.getBoolean()) {
         return null;
      }

      if (isOwn(var0)) {
         String var2 = var1.skinName.getString().trim();
         if (!var2.isEmpty()) {
            return var2;
         } else if (var1.originalSkin.getBoolean()) {
            Minecraft var3 = Minecraft.getMinecraft();
            return var3.getSession() == null ? null : var3.getSession().getUsername();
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
      Recovered_1z var0 = instance;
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
      if (var1.thePlayer != null) {
         int var8 = var2 + var4 / 2;
         int var9 = var3 + var5 - 8;
         int var10 = Math.max(12, (var5 - 30) / 2);
         int var11 = var9 - var10 * 2;
         GuiInventory.drawEntityOnScreen(var8, var9, var10, var8 - var6, var11 - var7, var1.thePlayer);
         String var12 = this.name.getString().replace('&', '§');
         if (var12.trim().isEmpty()) {
            var12 = var1.thePlayer.getName();
         }

         FontRenderer var13 = var1.fontRendererObj;
         int var14 = var13.getStringWidth(var12);
         int var15 = var11 - 12;
         Gui.drawRect(var8 - var14 / 2 - 2, var15 - 2, var8 + var14 / 2 + 2, var15 + 9, 1342177280);
         var13.drawStringWithShadow(var12, var8 - var14 / 2.0F, var15, -1);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         endHud();
      } else {
         Minecraft var2 = Minecraft.getMinecraft();
         String var3 = var2.getSession() == null ? null : var2.getSession().getUsername();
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
         var0 = Recovered_3r.getScoreboardLines();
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
      if (var0.thePlayer == null) {
         return null;
      }

      if (var0.getNetHandler() != null) {
         NetworkPlayerInfo var1 = var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
         if (var1 != null && var1.getGameProfile() != null && var1.getGameProfile().getName() != null && !var1.getGameProfile().getName().isEmpty()) {
            return var1.getGameProfile().getName();
         }
      }

      return var0.thePlayer.getName();
   }

   public static String transform(String var0) {
      Recovered_1z var1 = instance;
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

      String var7 = (this.hideGameId.getBoolean() ? S.d("D+E=", 714897473) : S.d("Dy8=", 1766352839))
         + (this.customName.getBoolean() ? S.d("fTw=", 1995576949) : S.d("vbk=", -678831845))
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
            if (S.d("nMwLfvqrsDPQxC1deG0+PCWqLezrJQU27aRgBjdnNsPw7A==", 1080381410).indexOf(var4) >= 0) {
               var2.setLength(0);
               var2.append('§').append(var4);
            } else if (S.d("JjCkMFVoupSg+Q==", -2144202541).indexOf(var4) >= 0) {
               var2.append('§').append(var4);
            }

            var3++;
         }
      }

      return var2.length() == 0 ? S.d("hDAs1w==", -735880580) : var2.toString();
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
      Recovered_1z var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && !var0.swapped && var1.thePlayer != null && hidesLevel()) {
         var0.realLevel = var1.thePlayer.experienceLevel;
         var0.realFill = var1.thePlayer.experience;
         var1.thePlayer.experienceLevel = var0.shownLevel.getInt(0);
         var1.thePlayer.experience = var0.shownFill.getInt(0) / 100.0F;
         var0.swapped = true;
      }
   }

   public static void endHud() {
      Recovered_1z var0 = instance;
      Minecraft var1 = Minecraft.getMinecraft();
      if (var0 != null && var0.swapped) {
         var0.swapped = false;
         if (var1.thePlayer != null) {
            var1.thePlayer.experienceLevel = var0.realLevel;
            var1.thePlayer.experience = var0.realFill;
         }
      }
   }

   private static boolean eq(String var0, String var1) {
      return var0 == null ? var1 == null : var0.equals(var1);
   }
}
