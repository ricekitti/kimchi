package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.AboveNametag;
import com.snowy.util.Conditions;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_06774341;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_32974152;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_56964626;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_70193960;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_2p {
   public static final String CAT = S.d("G5B4COxylqgyiL7mQOCG0sv+sv3Sd2o39+YpDFGA", -1201288870);
   private static final String NAME = S.d("UXio17avTXz7SV5MZfmHb4o3", -1348362289);
   private static final int CHAT_ID_BASE = 1390739456;
   private static final double SHOP_RANGE = 3.5;
   private static Recovered_2p instance;
   private final Property enabled;
   private final Property diamonds;
   private final Property emeralds;
   private final Property ignoreTeammates;
   private final Property timeout;
   private final Property popupCard;
   private final Map<String, Recovered_2p.Tally> tallies = new HashMap<>();
   private volatile boolean inGame;
   private int nextChatId;
   private final Property showCarried;
   private final Property nametagPos;
   private static final String POS_INLINE = S.d("lPjIq1UbUc5YK28w", -1908087357);
   private static final String POS_ABOVE = S.d("Hs902wyFIRFEng==", 608625172);
   private final Map<String, int[]> carrying = new HashMap<>();
   private static final double STASH_RANGE = 3.5;
   private final Map<Integer, double[]> freshItems = new HashMap<>();
   private final Set<Integer> judgedItems = new HashSet<>();
   private int ticks;

   public Recovered_2p(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("O5WBjLtf9jvTgDG+5fn06jXWSjtHTo/hbDJOOGy5", -1880511954),
         S.d("h8w3pFO58XZ1ipzHaOk=", -1235307744),
         true,
         S.d("4KoYC6npEBbld4FBykUQGmKxDZ6bGS9/M30wGnhlgqJns+4ssOHMl3Jo5FDWNe0NfA1SThnr3BCLZCOYtTVU/oKaP1wXTFk5eSQ6AcOZuw/yEOkPRBjvgBw7FwPifwDM", -1530455826)
      );
      this.diamonds = var1.get(
         S.d("6t6L4TvuMZP1jgd01rM+5m5bYLKP/c6M6PBJQRZq", 1679421261),
         S.d("+RTxrDwdeKq8uP/Usv/7sg==", -444220331),
         true,
         S.d("G4RwCsffIZ69/NkVUBkkfJ9brHUDKFCzEV6jaWOiuhQ=", -634848497)
      );
      this.emeralds = var1.get(
         S.d("u6iO2P2c0E+R7rkj0X0VM7WO1zXHB89SLF3EdGUZ", 1191082566),
         S.d("UlaZZfYxxH9Txq+0/zt16g==", -8606550),
         true,
         S.d("4J7uI8fsLhZ/xl1OMqyxh/J/c5cRddijEObdlfZCV5c=", -1744674759)
      );
      this.ignoreTeammates = var1.get(
         S.d("kC9Vc1yAjuZd2/uw/rVDiQS1J64pGsc0HGtIIP31", -1909139024),
         S.d("ZeR5hGkzHlNakT94BxfkmHf15F/9SY1pjEKOvR9f7e8=", 437263398),
         false,
         S.d("Lx8lBG/D78Fn+mR54UhvYPt/Xc0hjINdV1t+dAcx9H8Ch14FUoe7DOo03qEKpAohQ2il0w==", -1781765288)
      );
      this.timeout = var1.get(
         S.d("z54GlhqlDWnrBgfC5nAuyvjgiRfCgeETXMdbnbYh", 1842847682),
         S.d("uKjrDc4ka1GGrtshkhFDI7/3xAe6qQR0VzcjbYI9QY//GQ==", 505770186),
         30,
         S.d("sQar7TPbDeOjTmd1KD7WYUJqJ7k0jiqAc6pNwFmbQEhbgOzDc7VBRBSwn2Y3WKW+3RFUpVip0GdoDxfQ8VBFLD1iPJMC5XqTtxL2WvaN", 1649712197),
         5,
         120
      );
      this.popupCard = var1.get(
         S.d("zsmluTPUvi8nc3J/Mww2DirqczQpok2MqrluDhHW", 1077888583),
         S.d("gH4A0OUbIrSl2A19aZ7+Ir3M6q4=", 2090652944),
         false,
         S.d("yBCFWMC3Y+CFTcgnNe2oACalHBEiQlaotIZPbe11hR5d20QZ7hrfSupSr2QifQ==", -1553951849)
      );
      this.showCarried = var1.get(
         S.d("ooDkv2hdGerE7OCHAo0EeVWjhSm5PJAHM3VLFE2r", -1288261140),
         S.d("caIz/BK74PC/du5g8bpI/SdQpfjFTqpg8asoVOZZkpg=", -1408458456),
         true,
         S.d("n0bI8vJbL2T7TK4zb9Yg6csnDZ6Hd2eIlpq4IJbhFUwgAKfZR9B8zV6FGneN+6N38pMQWyebNquv24WUv63RwwOUManKSsgWoMOnhA==", 1764593086)
      );
      this.nametagPos = var1.get(
         S.d("SwQh0djBJPeHxAfIeOi1Hbm68rbYKVFk2Q/M58Tq", -207445321),
         S.d("yiHS/NnjHdeR1/Sv+z+z/NjU4akLN99zNf6UdIfbz54=", -1196094244),
         S.d("TfiVx08OeGugxN6+", -953555065),
         S.d(
            "qghAkGF5q0J2YPryuUrzIMgRnX6f6+vIOynZg3qXnAb5rzdG+vwaKspt95akTKRTbru64WIQCATguemb8glZc0ekPA8h21wB50N/RWQ3BbdbmaEb2Qc7YEaxN4TJSExcEFiO+QTF7i4tMx1RX5Umv9OEZamW1hwNrQz/9Vhmrp/wOIY+BXeFWenQRsLnfQ==",
            102948458
         ),
         new String[]{S.d("VDn6bUvib8qbvstU", -1855999128), S.d("ND4gm83wewuVgQ==", 367574638)}
      );
   }

   public static boolean inNametags() {
      Recovered_2p var0 = instance;
      return var0 != null && var0.inGame && var0.active() && var0.showCarried.getBoolean() && !var0.carrying.isEmpty();
   }

   public static boolean showInline() {
      return inNametags() && !S.d("K9dC7K2sURzpWw==", 1730914591).equals(instance.nametagPos.getString());
   }

   public static boolean showAbove() {
      return inNametags() && S.d("Tc0z0PYsLPOa8Q==", -1768953227).equals(instance.nametagPos.getString());
   }

   public static void aboveNametag(C_40996800 var0, List<AboveNametag.Part> var1) {
      Recovered_2p var2 = instance;
      if (var2 != null && var2.active() && var2.showCarried.getBoolean() && var2.inGame) {
         int[] var3 = var2.carrying.get(var0.m_98997855());
         if (var3 != null) {
            if (var3[0] > 0) {
               var1.add(new AboveNametag.Part(C_97448347.f_74174800, S.d("kHZ11w==", -1733069324) + var3[0]));
            }

            if (var3[1] > 0) {
               var1.add(new AboveNametag.Part(C_97448347.f_23360342, S.d("HsWTkQ==", -618229508) + var3[1]));
            }
         }
      }
   }

   public Property showCarriedProp() {
      return this.showCarried;
   }

   public Property nametagPosProp() {
      return this.nametagPos;
   }

   private boolean active() {
      return this.enabled.getBoolean() && Recovered_1i.on();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property timeoutProp() {
      return this.timeout;
   }

   public Property popupCardProp() {
      return this.popupCard;
   }

   public static void onCollect(C_70193960 var0) {
      Recovered_2p var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var1.active() && var1.inGame && var2.f_26407825 != null && var2.f_28396371 != null) {
         C_42232651 var3 = var2.f_26407825.m_99124674(var0.m_31339429());
         C_42232651 var4 = var2.f_26407825.m_99124674(var0.m_19638776());
         if (var3 instanceof C_06774341 && var4 instanceof C_40996800) {
            C_88708284 var5 = var3.m_82885919().m_10893402(10);
            if (var5 != null && var5.f_60602012 > 0) {
               C_98888256 var6 = var5.m_23235460();
               if (var6 == C_97448347.f_74174800 && var1.diamonds.getBoolean() || var6 == C_97448347.f_23360342 && var1.emeralds.getBoolean()) {
                  C_40996800 var7 = (C_40996800)var4;
                  if (!var1.ignoreTeammates.getBoolean() || var7 != var2.f_28396371 && !Teams.isTeammate(var2, var7)) {
                     var1.add(var2, var7, var6, var5.f_60602012);
                  }
               }
            }
         }
      }
   }

   private void add(Minecraft var1, C_40996800 var2, C_98888256 var3, int var4) {
      long var5 = System.currentTimeMillis();
      String var7 = var2.m_98997855() + S.d("SGU=", -768891031) + C_98888256.m_18004261(var3);
      Recovered_2p.Tally var8 = this.tallies.get(var7);
      if (var8 == null || var8.closed || var5 - var8.lastAt > this.timeout.getInt(30) * 1000L) {
         var8 = new Recovered_2p.Tally(var2.m_98997855(), var3, 1390739456 + (this.nextChatId++ & 65535));
         this.tallies.put(var7, var8);
      }

      var8.count += var4;
      var8.lastAt = var5;
      print(var1, var2, var8);
      if (this.popupCard.getBoolean()) {
         boolean var9 = var3 == C_97448347.f_74174800;
         String var10 = var8.count
            + S.d("CXs=", -1533500409)
            + (var9 ? S.d("a4t7DX6uGgwXz1tcwRc=", 163876714) : S.d("6VErJcaJL/Wabvv37hY=", 1054077311))
            + (var8.count == 1 ? "" : S.d("4n0=", 1451862134));
         boolean var11 = var2 == var1.f_28396371 || Teams.isTeammate(var1, var2);
         Snowy.instance.getModuleHud().pushCard(var2.m_98997855(), var10, var11);
      }

      int[] var12 = this.carrying.get(var2.m_98997855());
      if (var12 == null) {
         var12 = new int[5];
         this.carrying.put(var2.m_98997855(), var12);
      }

      var12[var3 == C_97448347.f_74174800 ? 0 : 1] = var12[var3 == C_97448347.f_74174800 ? 0 : 1] + var4;
      var12[2] = 0;
      var12[3] = var2.m_27036738();
      var12[4] = (int)(var5 / 1000L);
   }

   private static void print(Minecraft var0, C_40996800 var1, Recovered_2p.Tally var2) {
      String var3 = Teams.colourOf(var0, var1);
      String var4 = var3 == null ? S.d("NHA=", 258345045) : var3;
      String var5 = teamName(var3);
      boolean var6 = var2.item == C_97448347.f_74174800;
      String var7 = (var6 ? S.d("Fp9IoA==", -1365812592) : S.d("qU/lCg==", 1248743289))
         + var2.count
         + S.d("TDE=", -1251597570)
         + (var6 ? S.d("2ZkjPFcrUSg7X4Ig0DQ=", -1838457818) : S.d("0Ukfr/Re7JYwEkDwnWc=", 697779223))
         + (var2.count == 1 ? "" : S.d("e5Q=", -1949427947));
      String var8 = Conditions.prefix(S.d("L/WgjXcx0LTxIhlRnRCWx6iV", -1710024776))
         + (var5 == null ? "" : S.d("0i8=", 891563154) + var4 + var5 + S.d("xfQ=", -354601456))
         + S.d("MN8=", 1872537995)
         + var4
         + var2.player
         + S.d("0zqHjTX2tE8qy2oxZtFT862UsnFHvJVsZvc=", -811029525)
         + var7;
      var0.f_28235293.m_20387035().m_21304075(new C_69136080(var8), var2.chatId);
   }

   private static String teamName(String var0) {
      if (var0 == null) {
         return null;
      }

      switch (var0.charAt(0)) {
         case '8':
            return S.d("rAY=", -927807766);
         case '9':
            return S.d("sHw=", -5454177);
         case 'a':
            return S.d("HXQ=", 931592137);
         case 'b':
            return S.d("dTI=", -1878678621);
         case 'c':
            return S.d("5rQ=", 1990924300);
         case 'd':
            return S.d("Wv4=", -349396145);
         case 'e':
            return S.d("CvM=", 1387288900);
         case 'f':
            return S.d("If8=", 17374701);
         default:
            return null;
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END) {
         this.inGame = var2.f_26407825 != null && Recovered_8.ownBedAlive() != null;
         if (this.inGame && this.active()) {
            int var3 = (int)(System.currentTimeMillis() / 1000L);
            Iterator var4 = this.carrying.entrySet().iterator();

            while (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               int[] var6 = (int[])var5.getValue();
               if (var3 - var6[4] > this.timeout.getInt(30)) {
                  var4.remove();
               } else {
                  C_40996800 var7 = var2.f_26407825.m_78930415((String)var5.getKey());
                  if (var7 != null) {
                     boolean var8 = var7.f_42219270 || var7.m_09697920() <= 0.0F || var7.m_27036738() != var6[3];
                     if (var8 || nearStash(var2, var7)) {
                        var4.remove();
                     }
                  }
               }
            }

            this.watchDrops(var2);
            long var11 = System.currentTimeMillis();
            long var12 = this.timeout.getInt(30) * 1000L;
            Iterator var13 = this.tallies.values().iterator();

            while (var13.hasNext()) {
               Recovered_2p.Tally var9 = (Recovered_2p.Tally)var13.next();
               if (!var9.closed && var11 - var9.lastAt <= var12) {
                  C_40996800 var10 = var2.f_26407825.m_78930415(var9.player);
                  if (var10 != null) {
                     if (var10.f_42219270 || var10.m_09697920() <= 0.0F) {
                        var9.closed = true;
                     } else if (nearStash(var2, var10)) {
                        var9.closed = true;
                     }
                  }
               } else {
                  var13.remove();
               }
            }
         } else {
            this.tallies.clear();
            this.carrying.clear();
            this.freshItems.clear();
            this.judgedItems.clear();
         }
      }
   }

   private static boolean nearStash(Minecraft var0, C_40996800 var1) {
      if (atShopkeeper(var0, var1)) {
         return true;
      }

      int var2 = (int)Math.ceil(3.5);
      double var3 = 12.25;
      C_32594356 var5 = new C_32594356(var1.f_78826675, var1.f_31030949, var1.f_97691941);

      for (int var6 = -var2; var6 <= var2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            for (int var8 = -var2; var8 <= var2; var8++) {
               C_32594356 var9 = var5.m_78204897(var6, var7, var8);
               C_81592558 var10 = var0.f_26407825.m_77852500(var9).m_41958956();
               if (var10 == C_53524147.f_00206270 || var10 == C_53524147.f_11987800) {
                  double var11 = var9.m_32364273() + 0.5 - var1.f_78826675;
                  double var13 = var9.m_23514936() + 0.5 - var1.f_97691941;
                  if (var11 * var11 + var13 * var13 <= var3) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private void watchDrops(Minecraft var1) {
      this.ticks++;

      for (C_42232651 var3 : var1.f_26407825.f_97717459) {
         if (var3 instanceof C_06774341
            && var3.f_41909716 <= 2
            && !this.judgedItems.contains(var3.m_27036738())
            && !this.freshItems.containsKey(var3.m_27036738())) {
            this.freshItems.put(var3.m_27036738(), new double[]{var3.f_78826675, var3.f_31030949, var3.f_97691941, this.ticks});
         }
      }

      Iterator var11 = this.freshItems.entrySet().iterator();

      while (var11.hasNext()) {
         Entry var12 = (Entry)var11.next();
         double[] var4 = (double[])var12.getValue();
         C_42232651 var5 = var1.f_26407825.m_99124674((Integer)var12.getKey());
         if (var5 != null && !(this.ticks - var4[3] > 10.0)) {
            C_88708284 var6 = var5.m_82885919().m_10893402(10);
            if (var6 != null) {
               var11.remove();
               this.judgedItems.add((Integer)var12.getKey());
               C_98888256 var7 = var6.m_23235460();
               if (var7 == C_97448347.f_74174800 || var7 == C_97448347.f_23360342) {
                  String var8 = this.throwerAt(var1, var4);
                  int[] var9 = var8 == null ? null : this.carrying.get(var8);
                  if (var9 != null) {
                     int var10 = var7 == C_97448347.f_74174800 ? 0 : 1;
                     var9[var10] = Math.max(0, var9[var10] - var6.f_60602012);
                     if (var9[0] == 0 && var9[1] == 0) {
                        this.carrying.remove(var8);
                     }
                  }
               }
            }
         } else {
            var11.remove();
         }
      }

      if (this.judgedItems.size() > 4096) {
         this.judgedItems.clear();
      }
   }

   private String throwerAt(Minecraft var1, double[] var2) {
      String var3 = null;
      double var4 = 1.44;

      for (String var7 : this.carrying.keySet()) {
         C_40996800 var8 = var1.f_26407825.m_78930415(var7);
         if (var8 != null) {
            double var9 = var2[0] - var8.f_78826675;
            double var11 = var2[2] - var8.f_97691941;
            double var13 = var2[1] - var8.f_31030949;
            double var15 = var9 * var9 + var11 * var11;
            if (var13 > 0.9 && var13 < 1.9 && var15 < var4) {
               var4 = var15;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private static boolean atShopkeeper(Minecraft var0, C_40996800 var1) {
      double var2 = 12.25;

      for (C_42232651 var5 : var0.f_26407825.f_97717459) {
         if (var5 != var1) {
            double var6 = var5.f_78826675 - var1.f_78826675;
            double var8 = var5.f_97691941 - var1.f_97691941;
            if (!(var6 * var6 + var8 * var8 > var2) && !(Math.abs(var5.f_31030949 - var1.f_31030949) > 4.0)) {
               if (var5 instanceof C_56964626) {
                  return true;
               }

               if (var5 instanceof C_32974152 && var5.m_48744697()) {
                  String var10 = C_49122968.m_43649046(var5.m_76362430()).toUpperCase();
                  if (var10.contains(S.d("jSJ8K1hoXZ8n9CPUmsQhNd9b", 1124180100)) || var10.contains(S.d("y73isJuc4fObR8pjYIKtIA==", 517850978))) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static final class Tally {
      final String player;
      final C_98888256 item;
      final int chatId;
      int count;
      long lastAt;
      boolean closed;

      Tally(String var1, C_98888256 var2, int var3) {
         this.player = var1;
         this.item = var2;
         this.chatId = var3;
      }
   }
}
