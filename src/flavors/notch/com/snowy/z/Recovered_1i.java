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

public final class Recovered_1i {
   public static final String CAT = S.d("xrxYp/5+rR8AWeAHI9nFiGpv", 1036711484);
   private static final Pattern GAME_ID = Pattern.compile(
      S.d("RcTf6pd3GOUnPcQ38QsYf3URBnM+WMiMWyqrgIOfKSi8XYk/NTE67jpM15nndojlbvsaroDJhtmEWvB4Lu/NeBFBJ9dLv+pkOl6ndAbEeN1vTg==", -1553010645)
   );
   private static Recovered_1i instance;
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
   private static avm ownSession;
   private static UUID ownId;
   public static volatile boolean previewing;
   private boolean swapped;
   private int realLevel;
   private float realFill;

   public Recovered_1i(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("UKHGO5DyElIxb1KLBTzlOTmw", -349001563),
         S.d("YdjKa5PoggcZdG8l+Wo=", -1593572643),
         false,
         S.d(
            "gL+9qdQV+StBC+lxUxsKAbTG7esrgBgllfsX0CRQpTsOAGdozSRyL+evI1JNrcobokS73ElXmY/awHjW5naQf+Gdz6DkwEj/IjJUD57Egj7VhMuonvbjXQW6Gt2CvfDWUhDeNg==",
            1487504702
         )
      );
      this.hideGameId = var1.get(
         S.d("zqojgg83vvcITl9Cjsopnreg", 694474613),
         S.d("BIehWio07Zyh1flizio5mqFtE2B316t8", 695919336),
         true,
         S.d("mbJkRQoPLONm7bwlYqwjozd4nftkeglR6HILlI8AcaiApUV7vENTp91ndaF+ZZuy1Ef7n7einJ+WU0B5SVBBB8KE", 779327691)
      );
      var1.getCategory(S.d("hi0dtchp6NiwOKnIgPk3HPZA", -1489244186)).remove(S.d("GIjmTUmwiqjBTHLJomeTkzYv", 1979697716));
      var1.getCategory(S.d("WMvvKL9zdLxKTuF/zK+taQ13", 1491920107)).remove(S.d("b/8zJCV4wJZCDzsMVMF03zdZ238=", -1558207806));
      this.hideLevel = var1.get(
         S.d("ikKLrqINu+SUMIiGpPgnUfHL", 1047343211),
         S.d("JRQYiNWwgFdx5yOpHXf6jqE5fPjCDthy", -1391998988),
         true,
         S.d("k3urKSiyUlq/o4U3Nqf6ioj81Yi7dZdn5FOn2nbkHZy+imSXwfpjnwrFqrS6aOXz0BvvWGMGnoEtmWETVZaymFTLK/8ZzzKGkLLylgbLF+kgpFvM", -1172410222)
      );
      this.shownLevel = var1.get(
         S.d("Byh6aMLY8tXusWKB9lkYNCue", 741216076),
         S.d("MO3RT1PTv9pJbXUDywVQVM2TCE0kqQ==", -1632875123),
         0,
         S.d("2HMGofvjtjnRX/WqrjVBdMA2gf/rQGKl93bCylGabHZ6dDBX/in0HSeK8hWqAijU", -1613330210),
         0,
         9999
      );
      this.shownFill = var1.get(
         S.d("uVhTeVIWqEsEbgtQov+br6MQ", -1432858795),
         S.d("fWVdOWpLHJ5YxI9/pphW4EwQ848=", -764246709),
         0,
         S.d("2MgsgGupHnRHfn8uhkZzX8zW4wDgWPaIeTpXOdr6JP0d4O7yOaSSTg==", -1646652129),
         0,
         100
      );
      this.customName = var1.get(
         S.d("THr4r0gTOdQLkumhcbMnXcZS", 827446221),
         S.d("QhNUmQeDl+l61VkvHCs/+NQhxtJyMg==", 898413074),
         true,
         S.d("QR2wTmUlzg4sD3x/SWhNmF1b5AZ7BXcfmzSTRptGzejLV4WgO8djOY/lktbiwidSAsra+ed2zp8yIAhKGLiBsg==", 563980605)
      );
      this.name = var1.get(
         S.d("WIRvNUijIgi54wrCdRYl+1Rg", -514543107),
         S.d("cv26bVr7IK8=", -1971089612),
         S.d("ikIxj3BNNa8ccw==", 1643330078),
         S.d("TDAuTArGe+oTmQA1dIxHIaXH7mARPjVLAb5b8iSMagYqyZU5ccHTVkfXkaCiFLIHIANAMmyq2sR9Xc51whX3HWu5sE8f8ScZO6s=", 1355084480)
      );
      this.originalSkin = var1.get(
         S.d("wAEuti9yMcdhxUJzAO18hjFq", 2001874235),
         S.d("uotsrYx0e7x1Y2wsnBYbbFTfF9Pwh1qYbnQ=", -366511041),
         false,
         S.d("Ojaj1E4xZYXLXuDzScx5JUM+IFPI6l1mDGRMgEtpz5uKYjSfDbFCd6r9agv+1bvt2h//XoegnAizA9UvXPCJYUU2", -1523318884)
      );
      this.skinName = var1.get(
         S.d("/XXhuD12voi3hZVQltXv95c3", 1783879256),
         S.d("kNR8TcRFx6OBQwLsmmdWsk1p", -54178143),
         "",
         S.d("fNf1wnv4x+dU+jLIbFE7TjxDkYUne4lzCYGJGCpZrfU0WXw0WrnZc9eJo59qUpN3JLot7QlcrwxlP/DnrUqlAqZ0T6CEljJW3OcUo2C82LnG1xRYODdfj01R8lXLGEEx", -340328392)
      );
      var1.getCategory(S.d("HLsDaj1CxfOoV36BWtsDSaJP", 441198866)).remove(S.d("IQU7+HGDPYjQYMJhYoxfpWm/au4=", -1153480848));
   }

   public Property originalSkinProp() {
      return this.originalSkin;
   }

   public Property skinNameProp() {
      return this.skinName;
   }

   public static jy skin(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_1.location(var1);
   }

   public static String skinModel(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_1.model(var1);
   }

   private static boolean isOwn(GameProfile var0) {
      avm var1 = ave.A().L();
      if (var0.getId() != null && var1 != null) {
         if (var1 != ownSession) {
            GameProfile var2 = var1.e();
            ownId = var2 == null ? null : var2.getId();
            ownSession = var1;
         }

         return var0.getId().equals(ownId);
      } else {
         return false;
      }
   }

   private static String skinAccount(GameProfile var0) {
      Recovered_1i var1 = instance;
      if (var1 == null || var0 == null || !var1.enabled.getBoolean()) {
         return null;
      }

      if (isOwn(var0)) {
         String var2 = var1.skinName.getString().trim();
         if (!var2.isEmpty()) {
            return var2;
         } else if (var1.originalSkin.getBoolean()) {
            ave var3 = ave.A();
            return var3.L() == null ? null : var3.L().c();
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
      Recovered_1i var0 = instance;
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

   public void drawPreview(ave var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var1.h != null) {
         int var8 = var2 + var4 / 2;
         int var9 = var3 + var5 - 8;
         int var10 = Math.max(12, (var5 - 30) / 2);
         int var11 = var9 - var10 * 2;
         azc.a(var8, var9, var10, var8 - var6, var11 - var7, var1.h);
         String var12 = this.name.getString().replace('&', '§');
         if (var12.trim().isEmpty()) {
            var12 = var1.h.e_();
         }

         avn var13 = var1.k;
         int var14 = var13.a(var12);
         int var15 = var11 - 12;
         avp.a(var8 - var14 / 2 - 2, var15 - 2, var8 + var14 / 2 + 2, var15 + 9, 1342177280);
         var13.a(var12, var8 - var14 / 2.0F, var15, -1);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         endHud();
      } else {
         ave var2 = ave.A();
         String var3 = var2.L() == null ? null : var2.L().c();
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

   private static String nick(ave var0) {
      if (var0.h == null) {
         return null;
      }

      if (var0.u() != null) {
         bdc var1 = var0.u().a(var0.h.aK());
         if (var1 != null && var1.a() != null && var1.a().getName() != null && !var1.a().getName().isEmpty()) {
            return var1.a().getName();
         }
      }

      return var0.h.e_();
   }

   public static String transform(String var0) {
      Recovered_1i var1 = instance;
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

      String var7 = (this.hideGameId.getBoolean() ? S.d("l0Q=", -1865707433) : S.d("pkw=", -1206018004))
         + (this.customName.getBoolean() ? S.d("dMw=", -1729370056) : S.d("r2A=", -2023696738))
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
            if (S.d("OvB34UstQWZH9CO74Jh1e5Sc5k24Qb+ULTSaEODbViNlkQ==", 1532631516).indexOf(var4) >= 0) {
               var2.setLength(0);
               var2.append('§').append(var4);
            } else if (S.d("/mxAth5dVbIhTQ==", -1211690291).indexOf(var4) >= 0) {
               var2.append('§').append(var4);
            }

            var3++;
         }
      }

      return var2.length() == 0 ? S.d("TFqXxQ==", 1605824531) : var2.toString();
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
      Recovered_1i var0 = instance;
      ave var1 = ave.A();
      if (var0 != null && !var0.swapped && var1.h != null && hidesLevel()) {
         var0.realLevel = var1.h.bB;
         var0.realFill = var1.h.bD;
         var1.h.bB = var0.shownLevel.getInt(0);
         var1.h.bD = var0.shownFill.getInt(0) / 100.0F;
         var0.swapped = true;
      }
   }

   public static void endHud() {
      Recovered_1i var0 = instance;
      ave var1 = ave.A();
      if (var0 != null && var0.swapped) {
         var0.swapped = false;
         if (var1.h != null) {
            var1.h.bB = var0.realLevel;
            var1.h.bD = var0.realFill;
         }
      }
   }

   private static boolean eq(String var0, String var1) {
      return var0 == null ? var1 == null : var0.equals(var1);
   }
}
