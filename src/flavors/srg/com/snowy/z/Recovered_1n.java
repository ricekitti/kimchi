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

public final class Recovered_1n {
   public static final String CAT = S.d("LbMDfkDXX9Ct3mHz3btckGpl", -1150757803);
   private static final Pattern GAME_ID = Pattern.compile(
      S.d("Ave21RyFX1NaatdIrpsyDvQm14RYDb0GcsINkTcqn7Y+IgIl0UfL+h5SqP4CAE8iyyFtqngmE4+vgAy+0yptYnxdMyMca0R1JELlQOuYv7DwJA==", -275165859)
   );
   private static Recovered_1n instance;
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

   public Recovered_1n(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("hpE1+Rcl0Rbl6DT+0LPzt3OL", 1840322349),
         S.d("A2t1bv6AMKzL7jh2rtU=", 2109640714),
         false,
         S.d(
            "QHLv0QaNU/hXhhyGkkcpC5k9wOPusLBZsiIsxELNQ/iSZ4miZz3GGwNH4+O78o86MQEfeUkAD0+P3ucjABIM4BahWiDJ7+qmKifA/Sp71gnReMRwoAOym8GhjT3YqnzvtJH1qw==",
            -139705561
         )
      );
      this.hideGameId = var1.get(
         S.d("cMKdk5HP/N/GrwSELy4qJOuE", -1886495551),
         S.d("kyNC7hlNyjXi52L+aBVM0OqDj+sANE2w", -438575136),
         true,
         S.d("AfeaN7Bh/JzHczeNLv2MNereVHjQHLjT/RHkb5XGpbHjSONfczwFVSwfBcLIZ6roTF4c1z/2E48o/qP5g+LXIsVq", 626077830)
      );
      var1.getCategory(S.d("hXxZxySmVMsL0XM8IFeeXvtA", 1011809432)).remove(S.d("oU/neZbxjtRpz6Fry8lXhUuc", -1769172107));
      var1.getCategory(S.d("CMOSIckh7wGy06IK4KanDowa", -223982271)).remove(S.d("kq9xn4WU0B3HW2X3j8TjOhMKkFc=", -819029530));
      this.hideLevel = var1.get(
         S.d("+lIdIQVn01WnXC3AGn3TccEu", 1845468111),
         S.d("KSjvuDRJ/4WIB8yYnnDNs0yMzYtUiW5K", 691324554),
         true,
         S.d("YYQN1XTJTpd/yPHyPYh5WcykeaqyM/XqqHNmhWNk1OWy9/6BwjoWiL4RiSAvsodF+mmiYv0dfFNT2/ILPvxW2x0Y6JJdsDAavWEvNanLo1U7Pjhy", -183492700)
      );
      this.shownLevel = var1.get(
         S.d("LPycWTdAF4IN3iLiO7ZSpufX", -1428176396),
         S.d("0c/VHFx5J6EgVBGPqN4e56mVWXSA0g==", -1176971818),
         0,
         S.d("LdLu1seE80cGVj2SPjNSQN2TKs1FvfVraW80RdasP0DLqOWtBHg/9N2r7MfNByRX", 1390489898),
         0,
         9999
      );
      this.shownFill = var1.get(
         S.d("byVHa0ZN7WvJYaox3VRLu+HD", -2048042709),
         S.d("E1MgsVa+dxp9KL5cHfccWA7BeGc=", 1748378610),
         0,
         S.d("dRVz3/6kUIvL0na6zV446ibwiDLJ0FJHMNUODOJGBMJObsAarnqwRA==", -953264393),
         0,
         100
      );
      this.customName = var1.get(
         S.d("TyOpO8heaWmu3KAcQ8Wr73ZP", 2006545644),
         S.d("7Hu5i0SByja+IAHuHdp4xxl1Es/CIA==", -1200609722),
         true,
         S.d("pIdLABMvASxI2HCjXummYjngjurRCBm1w16kYFR5YX813MX3uQgwi70FJCN9fbFcEcvUxOHjugRkWvwn1T1haQ==", 1150965964)
      );
      this.name = var1.get(
         S.d("j7NMPZ678f80T8ktRjeOoiKT", 1722960108),
         S.d("7OBwOXIWKvc=", 2126581538),
         S.d("AI5cyMGAGjbBMQ==", 88754812),
         S.d("3CoWC6DZmnwX5rfaBUp7zI6ENwe3kaInKrgrN9J1kvs5TxhTtRQVKnuG/GJlX+Oef7fa0OgRZ2mHtZx0+3udJ5TQj+Q3kuFY1u4=", 1823440528)
      );
      this.originalSkin = var1.get(
         S.d("rFd+dHRMBR+dSrCd1xkKEiTa", -353724616),
         S.d("lJFvo1+fKG64ockv5fTJ3XDow11KZM04u38=", -1666756754),
         false,
         S.d("xGe5G72DDDNKAK3SFhTLaqiHzVh7I1G3Z/IODuX4PhsJ+rx5tl1FZMqKGzEXrtk/eqCbfF42KrH/JL7gr4uCYpNH", 485627242)
      );
      this.skinName = var1.get(
         S.d("1D/whyH9UxBfzswE77lorf/M", -813620451),
         S.d("URFfYbJO93owyqZE0n3mCBJj", -913599021),
         "",
         S.d("0Kw6MnuXYqcmk47frF8BGh254uquLVkMuz6STDclHZEse9BVB45QG5eJQe+PZIZvYhNcnWyhJcDK1v8PY0JyqV/s7goobQPM+Gze+exsbBZ56puO+zzu8N4+H7rUPtYI", 1325900699)
      );
      var1.getCategory(S.d("o+EfxKaVDMJSy157x88kZY3q", 1842553868)).remove(S.d("2UWX730EGee5VP6qrdvrLvncdQA=", 832087578));
   }

   public Property originalSkinProp() {
      return this.originalSkin;
   }

   public Property skinNameProp() {
      return this.skinName;
   }

   public static ResourceLocation skin(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_0.location(var1);
   }

   public static String skinModel(GameProfile var0) {
      String var1 = skinAccount(var0);
      return var1 == null ? null : Recovered_0.model(var1);
   }

   private static boolean isOwn(GameProfile var0) {
      Session var1 = Minecraft.func_71410_x().func_110432_I();
      if (var0.getId() != null && var1 != null) {
         if (var1 != ownSession) {
            GameProfile var2 = var1.func_148256_e();
            ownId = var2 == null ? null : var2.getId();
            ownSession = var1;
         }

         return var0.getId().equals(ownId);
      } else {
         return false;
      }
   }

   private static String skinAccount(GameProfile var0) {
      Recovered_1n var1 = instance;
      if (var1 == null || var0 == null || !var1.enabled.getBoolean()) {
         return null;
      }

      if (isOwn(var0)) {
         String var2 = var1.skinName.getString().trim();
         if (!var2.isEmpty()) {
            return var2;
         } else if (var1.originalSkin.getBoolean()) {
            Minecraft var3 = Minecraft.func_71410_x();
            return var3.func_110432_I() == null ? null : var3.func_110432_I().func_111285_a();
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
      Recovered_1n var0 = instance;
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
      if (var1.field_71439_g != null) {
         int var8 = var2 + var4 / 2;
         int var9 = var3 + var5 - 8;
         int var10 = Math.max(12, (var5 - 30) / 2);
         int var11 = var9 - var10 * 2;
         GuiInventory.func_147046_a(var8, var9, var10, var8 - var6, var11 - var7, var1.field_71439_g);
         String var12 = this.name.getString().replace('&', '§');
         if (var12.trim().isEmpty()) {
            var12 = var1.field_71439_g.func_70005_c_();
         }

         FontRenderer var13 = var1.field_71466_p;
         int var14 = var13.func_78256_a(var12);
         int var15 = var11 - 12;
         Gui.func_73734_a(var8 - var14 / 2 - 2, var15 - 2, var8 + var14 / 2 + 2, var15 + 9, 1342177280);
         var13.func_175063_a(var12, var8 - var14 / 2.0F, var15, -1);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         endHud();
      } else {
         Minecraft var2 = Minecraft.func_71410_x();
         String var3 = var2.func_110432_I() == null ? null : var2.func_110432_I().func_111285_a();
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
      if (var0.field_71439_g == null) {
         return null;
      }

      if (var0.func_147114_u() != null) {
         NetworkPlayerInfo var1 = var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
         if (var1 != null && var1.func_178845_a() != null && var1.func_178845_a().getName() != null && !var1.func_178845_a().getName().isEmpty()) {
            return var1.func_178845_a().getName();
         }
      }

      return var0.field_71439_g.func_70005_c_();
   }

   public static String transform(String var0) {
      Recovered_1n var1 = instance;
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

      String var7 = (this.hideGameId.getBoolean() ? S.d("hS4=", -695996916) : S.d("G0Q=", 1377979561))
         + (this.customName.getBoolean() ? S.d("Iu8=", -118263237) : S.d("UcM=", -1565374934))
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
            if (S.d("InI9Xkqsvjd5o3LWYyKe3wZ+EsTyQC18HD60pAvP60oizg==", 1340077483).indexOf(var4) >= 0) {
               var2.setLength(0);
               var2.append('§').append(var4);
            } else if (S.d("YutdzXyPlyoDOQ==", 2114113833).indexOf(var4) >= 0) {
               var2.append('§').append(var4);
            }

            var3++;
         }
      }

      return var2.length() == 0 ? S.d("WgwCdg==", 286883958) : var2.toString();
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
      Recovered_1n var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && !var0.swapped && var1.field_71439_g != null && hidesLevel()) {
         var0.realLevel = var1.field_71439_g.field_71068_ca;
         var0.realFill = var1.field_71439_g.field_71106_cc;
         var1.field_71439_g.field_71068_ca = var0.shownLevel.getInt(0);
         var1.field_71439_g.field_71106_cc = var0.shownFill.getInt(0) / 100.0F;
         var0.swapped = true;
      }
   }

   public static void endHud() {
      Recovered_1n var0 = instance;
      Minecraft var1 = Minecraft.func_71410_x();
      if (var0 != null && var0.swapped) {
         var0.swapped = false;
         if (var1.field_71439_g != null) {
            var1.field_71439_g.field_71068_ca = var0.realLevel;
            var1.field_71439_g.field_71106_cc = var0.realFill;
         }
      }
   }

   private static boolean eq(String var0, String var1) {
      return var0 == null ? var1 == null : var0.equals(var1);
   }
}
