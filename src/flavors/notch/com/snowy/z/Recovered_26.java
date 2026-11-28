package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public final class Recovered_26 {
   public static final String CAT = S.d("CyUvoGt1+h5ycWKCMlkPdKJR59Uj3w==", -299341431);
   public static final String LEGIT = S.d("axRhKmMD7QMGJg==", -291035507);
   public static final String BLATANT = S.d("5NA5FG6JakFt0Gglddw=", 901822474);
   private static final double REACH = 4.5;
   private static final int BED_RANGE = 8;
   public static final String END_WOOL_LONG = S.d("J3FRDX0Wep0Dv4T7HSPMft59uycbdXV6vtk=", -1269507799);
   public static final String WOOD_WOOL = S.d("bQc5lDCGldSBi52iorWsrMrT", 1766097601);
   public static final String END_GLASS = S.d("bHtStf/Kcdx3h3ZRXehK+o90", 521546603);
   public static final String WOOL = S.d("/XJhf6m2A78=", -1698724666);
   public static final String DYNAMIC = S.d("BDAk5Po80iK9TpMz21k=", 1151091139);
   private static final Object[][] PAT_END_WOOL_LONG = new Object[][]{
      {S.d("D/6mR6OxSqaNs+HuS/jRe0AO", 1195367015), 0, 0, -1},
      {S.d("5p+soSDvi+iayuw1wHIx5a85", -955745158), -1, 0, 2},
      {S.d("PU0GResoy4ROUG7S1/M3QkgZ", -1198262566), -1, 0, 1},
      {S.d("X7gs3HIgRt3ASKTjdwsYkjMh", -1090049372), -1, 0, 0},
      {S.d("mkhkpDCOWORZyE6j/FOgSdob", -1202184245), 0, 0, 3},
      {S.d("lG4heeqSy7dE5+L6YoKV0Tr2", 1855506497), 0, 0, 2},
      {S.d("qFUd8O6V1mMclpOinE8NQrLl", -452998955), 0, 1, 2},
      {S.d("JpZSniExzEey8PiIX/Xj8OrQ", -2014779818), 0, 1, 1},
      {S.d("Z4gclAyXxO58GY1t8HL/cw/v", -1698033001), 0, 1, 0},
      {S.d("B9BWHVaiQzZoevQONnmn653A", -976538557), 1, 0, 2},
      {S.d("w1xENZ+H3KX+rs1tqv/GLNCZ", 1365888196), 1, 0, 1},
      {S.d("mlUp1D6S7lPFtIzWXXjIj4yw", -989281368), 1, 0, 0},
      {S.d("wEkWYY1oEI4=", -519125416), -2, 0, 2},
      {S.d("UPCa0jiWYws=", -439090310), -2, 0, 1},
      {S.d("YHT9f+I1djQ=", 1883631687), -2, 0, 0},
      {S.d("BMho3PLbwWc=", -1952090908), -1, 1, 2},
      {S.d("nocfJC3AcU8=", 906912811), -1, 1, 1},
      {S.d("B6EW5HSIwC8=", -810630934), -1, 1, 0},
      {S.d("EPl+YTpAb2E=", -1184378958), 0, 2, 2},
      {S.d("yPQoN11iMXo=", 1814213597), 0, 2, 1},
      {S.d("V02NYAMsj48=", -1820662053), 0, 2, 0},
      {S.d("Ur+570Z83QU=", -1339405271), 2, 0, 2},
      {S.d("YPN+mrvlJgU=", 2014487112), 2, 0, 1},
      {S.d("vbpR0XlR4QQ=", 1425509388), 2, 0, 0},
      {S.d("sPAINN50Pkg=", -1995307986), 1, 1, 2},
      {S.d("rigyOFOIDuY=", 1611311649), 1, 1, 1},
      {S.d("mkDIzUUXT0c=", 664745385), 1, 1, 0},
      {S.d("KFgGUuRKm+Q=", -1942707461), -1, 0, -1},
      {S.d("DmXoTOO3PZQ=", -1811687557), 0, 1, -1},
      {S.d("toq4tSI169Q=", 1886428693), 1, 0, -1},
      {S.d("YXAwowK6044=", 1455533192), 0, 0, -2},
      {S.d("1yc+P6MLLvs=", 58467045), -1, 0, 3},
      {S.d("04VeBi19Ybo=", 595665280), 0, 0, 4},
      {S.d("+CjoN94v7/g=", -1741467935), 0, 1, 3},
      {S.d("CC073kPX7O8=", 333444256), 1, 0, 3}
   };
   private static final Object[][] PAT_WOOD_WOOL = new Object[][]{
      {S.d("d2PCqWpnpTA0GFz7", 2075863966), -1, 0, -1},
      {S.d("rHXAcYIooHDZ2zs6", 877474162), -1, 0, 0},
      {S.d("GV5FKL1Z9+RICLZ+", 1054375045), -1, 0, 1},
      {S.d("oZ27SOGL08RSO29v", -427481112), -1, 0, 2},
      {S.d("F4WUT95rMfXX9Ump", 412020144), 1, 0, -1},
      {S.d("0ZoLkQW3d1GCfJ6h", 643615572), 1, 0, 0},
      {S.d("cHpG3jhDDzuPJjC7", 1637616099), 1, 0, 1},
      {S.d("8rNKSkMBmygWyFDY", 302861573), 1, 0, 2},
      {S.d("oIcixBzoqn+Wyy0v", 356373447), 0, 0, 2},
      {S.d("bj0mnFCtnNA/JGLv", -2041798772), 0, 0, 3},
      {S.d("LwwILjVIXN+BI/7q", 1589632711), 0, 0, -2},
      {S.d("+DVrH2kkIbT8PNUH", -1083692289), 0, 0, -1},
      {S.d("AeYwxNQYIVTKOKMr", -657498546), 0, 1, -1},
      {S.d("faY35T0k2Ylt33+q", -1106303054), 0, 1, 0},
      {S.d("uVYg94FLTHlR/4qI", -815176152), 0, 1, 1},
      {S.d("Sepgb5Hj1xsBQrGI", 512304183), 0, 1, 2},
      {S.d("dN6SQNkeFp4=", 575903065), -2, 0, 0},
      {S.d("aHmvDJnPRaM=", -707068757), -2, 0, 1},
      {S.d("Wk2c2B1Z/sk=", -2132661075), -1, 1, 0},
      {S.d("NxR665jsbBo=", 788876440), -1, 1, 1},
      {S.d("Q71aw28pcXE=", 202716357), 0, 2, 0},
      {S.d("yyG7UH/pREU=", -849348106), 0, 2, 1},
      {S.d("ZY5vmEB/O7M=", -1754963086), 1, 1, 0},
      {S.d("6aJ+wn8lwZs=", -1178587380), 1, 1, 1},
      {S.d("PH8K9qFCWx0=", 847247005), 2, 0, 0},
      {S.d("A+LHCE15Os4=", 1591394885), 2, 0, 1}
   };
   private static final Object[][] PAT_END_GLASS = new Object[][]{
      {S.d("fU5vIz7RAmGbdnby6SBOgOy+", -1224979701), 0, 0, 2},
      {S.d("zhL6AdsOCEpLqxNJ8xOc8UU7", -560269774), 0, 0, -1},
      {S.d("U8HT8H5NuP4VC9aqKoLRg4lB", 70688703), -2, 0, 0},
      {S.d("ESudwW5TeJ0T/tyUIumDBvBW", -956073649), -2, 0, 1},
      {S.d("HD/8HIjl7iQEO2AiSzz2EL/X", -964179256), -1, 0, 0},
      {S.d("204U/MqVyBClRTsdt1+CYKwu", 673246285), -1, 0, 1},
      {S.d("djPSxYvoMd65ezYNbEKN4C8Y", -1435848002), 2, 0, 0},
      {S.d("jNqiq3GKz+62GyIKudvShYPS", 525190884), 2, 0, 1},
      {S.d("DT/TEFV+1+b+l0h7yK5sy0XV", 238401594), 1, 0, 0},
      {S.d("SSq3fjiRpn+tMaHrI1hAlZ3b", 1197966975), 1, 0, 1},
      {S.d("Wo0mEmhKV6C7q3WkVRF9l6Fo", -1119752950), 0, 1, 0},
      {S.d("tqxfQsjs2A8PAMPLNxJjOwJD", -256018623), 0, 1, 1},
      {S.d("aIa795yiZk16DEijxLtp/6rfbgNjJZKu1VU=", 1770296054), 0, 0, 3},
      {S.d("1uJ8p0dVs4QiRpxw1jReUWFC8hB3955IMNg=", -888705226), -1, 0, -1},
      {S.d("ZGKB8kGwX6uHeeTM/T8eoyiLdDypuArdMGU=", 640938574), 0, 0, -2},
      {S.d("y7g+KrsxGSJDKMDYcABecqYoBzxjVwZUf5U=", 1978944677), 1, 0, -1},
      {S.d("tPzSHnSXn9EP32vTAk8JKjjX34noGUiWLQE=", 1575008408), -1, 1, 0},
      {S.d("E5VljI8vnhrWMFg4GIvAADEZqk+26kCf+bc=", 1752646629), -1, 1, 1},
      {S.d("ef/s76Nv3SFwNgUIp88INeFz2GEuSwP3QcA=", -603141607), -1, 0, 2},
      {S.d("juWkg5eiu6V1o4kuNuRvI0dPRZnwPtqsyNk=", -263006684), 0, 1, -1},
      {S.d("Da/L9frmIXl0V4TC1/VPs33UuxWuJcvKX7g=", -1106094838), 1, 1, 0},
      {S.d("SXphdb8buP6+qx1ZY6r2hrAJE9Bgu0JMo1A=", -832046601), 1, 1, 1},
      {S.d("lnUVctqDHRkylkebL1AzGze+ErqX2/BoxKE=", 535237567), 1, 0, 2},
      {S.d("Oqnf3AMJ/DsYlX2kI6hQkBPv2IS92NVSfw8=", -145793094), 0, 2, 0},
      {S.d("3396Dqx7GOcepr/Ruk0ioGJZDF1Gq87TQ7U=", 946049798), 0, 2, 1},
      {S.d("cu8RqtVu9M54ct6pFhsYD28ys7D5g4s9Qug=", -1404166400), 0, 1, 2}
   };
   private static final Object[][] PAT_WOOL = new Object[][]{
      {S.d("EbpvmaoJ7aU=", 1245385857), 0, 0, -1},
      {S.d("radPIFxKbzg=", -1883025502), -1, 0, 0},
      {S.d("JhgZnYaApfM=", -1512386343), -1, 0, 1},
      {S.d("Yrv3W0iXq/o=", 1447192629), 1, 0, 0},
      {S.d("dDD6ybNrTGs=", 692978667), 1, 0, 1},
      {S.d("dxnM4tpb+D0=", -2078243608), 0, 0, 2},
      {S.d("1G/IIWvEGgQ=", 341630312), 0, 1, 0},
      {S.d("f4XigIehIPM=", -1877523170), 0, 1, 1}
   };
   private static final String[] STRONGEST_FIRST = new String[]{
      S.d("+Ai0AqIbs+4yKJxd1Epen/Y1", 824130173), S.d("R0Xez2lqeID0Uruy4Kc4eXqI6Ungj0yFo5c=", 461736765), S.d("Vj1LJJuQ4zxLWN0IZwRsTVQQ", -2142797448)
   };
   private Object[][] pattern = PAT_END_WOOL_LONG;
   private String outer = S.d("7wJ6yi9SeL0=", 278172826);
   private String laying = S.d("Lw3yqKbXeR2qVkyLbz6hBs86tv95/SYvh1A=", 379541376);
   private static Recovered_26 instance;
   private boolean blatantBegun;
   private long lastPlaceMs;
   private List<Integer> legitOrder = new ArrayList<>();
   private final Property enabled;
   private final Property style;
   private final Property mode;
   private final Property swapSpeed;
   private final Property aimSpeed;
   private final Property sneakSpeed;
   private final Property blatantDelay;
   private final Property fov;
   private boolean wasOn;
   private boolean started;
   private cj origin;
   private cq advance;
   private cq row;
   private cj head;
   private cj foot;
   private boolean[] done;
   private int active = -1;
   private cj clickPos;
   private cq clickFace;
   private aui clickVec;
   private boolean pending;
   private cj shown;
   private int swapWait;
   private int aimWait;
   private int sneakWait;
   private boolean sneaking;
   private boolean warned;

   private static Object[][] patternFor(String var0) {
      if (S.d("ZA2sgGZE0lX2lIIEBAr54nUM", -264533044).equals(var0)) {
         return PAT_WOOD_WOOL;
      } else if (S.d("KyB3u1LS04nJqWfbu/NUcM1N", 1280976772).equals(var0)) {
         return PAT_END_GLASS;
      } else {
         return S.d("8wePWzFGsDo=", -900200596).equals(var0) ? PAT_WOOL : PAT_END_WOOL_LONG;
      }
   }

   private String styleFor(bew var1) {
      String var2 = this.style.getString();
      return S.d("aADV1ZBp5syPkKbRsMk=", -337249096).equals(var2) ? dynamicStyle(var1) : var2;
   }

   static String dynamicStyle(bew var0) {
      return dynamicStyle(var0, null);
   }

   private String dynamicStyleAtBed(bew var1) {
      return dynamicStyle(var1, this);
   }

   private static String dynamicStyle(bew var0, Recovered_26 var1) {
      if (var0 == null) {
         return S.d("tE4S6ClUofM=", 1383129867);
      }

      ave var2 = ave.A();
      String var3 = null;
      int var4 = -1;

      for (String var8 : STRONGEST_FIRST) {
         Object[][] var9 = patternFor(var8);
         String var10 = (String)var9[0][0];
         String var11 = null;
         int var12 = 0;
         int var13 = 0;

         for (Object[] var17 : var9) {
            if (var1 == null || replaceable(var2, var1.spotOf(var17))) {
               if (var10.equals(var17[0])) {
                  var12++;
               } else {
                  var11 = (String)var17[0];
                  var13++;
               }
            }
         }

         if (hotbarBlocks(var0, var10) >= var12) {
            int var18 = var11 == null ? 0 : Math.min(var13, hotbarBlocks(var0, var11));
            if (var18 >= var13) {
               return var8;
            }

            if (var18 > var4) {
               var3 = var8;
               var4 = var18;
            }
         }
      }

      return var3 != null ? var3 : S.d("/gV2uePkiU0=", 275480161);
   }

   private static int hotbarBlocks(bew var0, String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         zx var4 = var0.bi.a(var3);
         if (var4 != null && var4.b > 0 && var4.b() instanceof yo && matchesMaterial(((yo)var4.b()).d(), var1)) {
            var2 += var4.b;
         }
      }

      return var2;
   }

   private void lay(String var1) {
      this.laying = var1;
      this.pattern = patternFor(var1);
      this.outer = outerFor(var1);
      this.done = new boolean[this.pattern.length];
   }

   private String previewStyle() {
      return this.styleFor(ave.A().h);
   }

   private static String outerFor(String var0) {
      return S.d("2CHNqLtxjmv+qN5d/SKk5VZV", 1523946756).equals(var0)
         ? S.d("JlOvlDhP4Ek+rNBvttmIaOx6G+3FSVAgUwo=", -1917612993)
         : S.d("q0kut2qQlac=", 415830763);
   }

   public Recovered_26(Configuration var1) {
      instance = this;
      Claims.register(this, 90, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_26.this.enabled.getBoolean() && Recovered_26.this.started;
         }
      });
      this.enabled = var1.get(
         S.d("fdLEAWydW+Z2JRYruNfEPTkHt2IN4Q==", 562128143),
         S.d("xEi8/hve9tALQJrG3WY=", 1601220152),
         false,
         S.d(
            "IJ1hyaTC6sPBp8GFIVcvvGK4GxD+UbA6EL/KoVFkAtK+2ZI6c9pMJlnzMP3D4l5n8Y9V9kHcwIw/ZkDiWGpGKoi6A/IpyBff7UbMOTKW5j6KnETZ/XnJdTCRTqEG6AGSA7xU+tJg/cMveNTnlpo=",
            309367670
         )
      );
      this.style = var1.get(
         S.d("E/aQ0NXSaB8LFWRW8akyW0Z02Vd6rw==", -799865724),
         S.d("JkuR2ZuXD8xb/Q==", -68435969),
         S.d("9/sWeaKkp+otTiR2nRGZu0EA08GCuQMeUwY=", -433774265),
         S.d(
            "j4W1rs1ZyPOAcvm1jE8VayemwL7oGKU493jroNf7axilTqQeh7NLDEAkXSNEEGNBQQLHu46up5ZVjIT9MR9CI34KX81KR72e13N9S/D272e3qeaWWY+KCcvjk8wgpUP4MEtlrRp42WgFzDr22j6brkVfmZfxA1Ld/gz6GqtVWNY4BUzwBtyWmaZjI1AYXCf9K6yOqUdijM7nWoVopLo1IIv3r+5bC6JCQLmKFE+FlpF540c4qb8se9Z5fI5aBjNgXDopIYODTRak9KLXiEIn1HiCZYFYypPi3soma3G/MahwJRfKU1DMWf9/Dd7BK3sdbmATSsvn7XLEAEq08zOpzz7yBoL81DB07eFlsLp1Hn0cVFKMq9wA3SWrqHRJVSuCKvpzfc6WtLIuljJRLdRmSfoqEFMXO74ZVZQqUdOFFwR1VDUtUGIvvbD1s9t2uL88tYCq3092uznYl3OTc2+A4c6rRxi+O9ogetPvVs7D",
            -1798132544
         ),
         new String[]{
            S.d("yQg5eytqGn2Q8FpAy90fWv6QylEJTaZUXLc=", 2039405847),
            S.d("wJ6RaNKhfgn/jDCbRjJZGrPk", 337081404),
            S.d("8iFE9f3UNlQYbHYqEnEQQ6tY", -2094605767),
            S.d("slf3LfDF/IM=", 1740527545),
            S.d("0G690sqeVFM/rV8IQwA=", -1487480444)
         }
      );
      this.mode = var1.get(
         S.d("EzB4UViwlN2qrsL0lxsZK5oB64LFkw==", 1986297690),
         S.d("dj8UTSREu48=", 703541633),
         S.d("ty2FdmHj6LJXwQ==", -932058800),
         S.d(
            "7HRnblXOib9k7ztkv2F7GbVUnXFpIynKSb4X8Ay2/uTY3hofX6zwt+aZ23MwigVjanxP8rP9EXMbs4TwmYT1gJd7+82cJzQqPCjDMUzK0/i1FHXSfGlmlXc0cwyouTw69Nf245nhUw+4V93DKp4VP5YNmHZiU555BSyVUc2ze5qL6b5IuKkuNbP56HoAh77OWOtu79VmEYBn++rWlDqYT3KZBKKO4ovCqFbu1oVX1UEtRHlEQQM8BXPedq0O2zIPgiZXpNki9gcX9keNW4Iakno9",
            1866870660
         ),
         new String[]{S.d("iLJ4/96UDpdMBg==", -768050517), S.d("uHkT8sIrkSqTEzgC3qQ=", 826136226)}
      );
      this.swapSpeed = var1.get(
         S.d("TERJPjZoexqR5kFHRyucc+TWNUU6pQ==", -2121925744),
         S.d("qOGO+xmscdoFtRERjhV/obtfINM=", 1120966300),
         100,
         S.d("SMpK4taEYtDPwYhE7EK28O/GLJ2aEmkUCm0EAV0t1rVdtFSSjOwMia8gTLmfD2xjj9gSHRRAx+9w02kvAdXgcADGa5//sFF9", 1013617108),
         0,
         100
      );
      this.aimSpeed = var1.get(
         S.d("oh8u/MY1Crn2wGx+9kyfhkqdn1naUQ==", -1022769859),
         S.d("jgtwgWpaKIqakgJ83wSAcYrB", 1750554713),
         100,
         S.d("vPhS2zs0CcOYCv6ULRNLzyNilWMqr/T5J9k/9QXzgax5vQz9r+67TzaqbPPvrcatijlmPwLr2dFhb/qLKUUfD2cmwi+IlK+i4NQhI60XUvq/ZWKOyug=", -198644028),
         0,
         100
      );
      this.sneakSpeed = var1.get(
         S.d("WY4tatjAC0HDTQfFUDyhfw7lL69Tdg==", 1449119389),
         S.d("fl/Ae8OwhHz7n8U1vY/Ay+vL9tXbBA==", -1356986806),
         100,
         S.d("hHJ5YpV9KpkOoQSqUwS0zSO7NPt+0cd2EpqjorqtLJB+58qcCL1lRa5YrPU7wL7F5+3uX4S+YvA9+l+6wU18qMeZvx31FpH95Kfs2w==", 35150674),
         0,
         100
      );
      this.blatantDelay = var1.get(
         S.d("g3FXQ6VHYuOpgdm4Zw/ZnGZCX+vYtA==", -2120667831),
         S.d("A9kVaS1jzepA6fIxDKYiz6fU2iofa8XvGZo=", -75510265),
         0,
         S.d("aOjGA26IyuG5mwEYo3uiROZoNMSGiWCFsDgER2/X8mAphfJjhwz5HEL4MYeZYVx0rUg=", 1726661029),
         0,
         1000
      );
      this.fov = var1.get(
         S.d("2LfPW9mEiAgCW4sxZnwvp1mKj1E4lA==", 792854302),
         S.d("5Asl1ffw", -361647117),
         360,
         S.d(
            "AH7QgNAKqXC6uI9DL2pKW9DSocKg++ziom10O5ol30r70nk8nIws/LaFkw+xigQwFqX2WxCdnatcC8NQfcRJrDioF1UaDD6RfDQmioSnctDEnOuUmnZT9jTrMe7hAgq7o9fbOcwpYoLTyHfC6ewwThavsJL3Cvor+QnEFQOce4xHH9vFSElyuWZ31XOE+W/FdkmdctmTagg=",
            -2137574749
         ),
         0,
         360
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property styleProp() {
      return this.style;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property swapSpeedProp() {
      return this.swapSpeed;
   }

   public Property aimSpeedProp() {
      return this.aimSpeed;
   }

   public Property sneakSpeedProp() {
      return this.sneakSpeed;
   }

   public Property blatantDelayProp() {
      return this.blatantDelay;
   }

   public Property fovProp() {
      return this.fov;
   }

   public int placedCount() {
      if (this.started && this.done != null) {
         int var1 = 0;

         for (boolean var5 : this.done) {
            if (var5) {
               var1++;
            }
         }

         return var1;
      } else {
         return 0;
      }
   }

   public Object[][] previewPattern() {
      return patternFor(this.previewStyle());
   }

   public List<Integer> previewOrder() {
      String var1 = this.previewStyle();
      Object[][] var2 = patternFor(var1);
      if (!this.blatant()) {
         return legitOrder(var2, outerFor(var1), var1, -2.5);
      }

      final Object[][] var3 = var2;
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3.length; var5++) {
         var4.add(var5);
      }

      Collections.sort(var4, new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = Integer.compare((Integer)var3[var2x][3], (Integer)var3[var1][3]);
            return var3x != 0 ? var3x : Double.compare(Recovered_26.fromBed(var3[var2x]), Recovered_26.fromBed(var3[var1]));
         }
      });
      ArrayList var10 = new ArrayList();
      boolean[] var6 = new boolean[var3.length];

      while (var10.size() < var3.length) {
         int var7 = -1;

         for (int var9 : var4) {
            if (!var6[var9] && !openUnder(var3, var6, var9)) {
               var7 = var9;
               break;
            }
         }

         if (var7 < 0) {
            break;
         }

         var6[var7] = true;
         var10.add(var7);
      }

      return var10;
   }

   private static double fromBed(Object[] var0) {
      double var1 = ((Integer)var0[1]).intValue();
      double var3 = ((Integer)var0[2]).intValue() + 0.5 - 1.62;
      double var5 = (Integer)var0[3] - 1;
      return var1 * var1 + var3 * var3 + var5 * var5;
   }

   private static boolean openUnder(Object[][] var0, boolean[] var1, int var2) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         if (!var1[var3] && var0[var3][1].equals(var0[var2][1]) && var0[var3][3].equals(var0[var2][3]) && (Integer)var0[var3][2] == (Integer)var0[var2][2] - 1) {
            return true;
         }
      }

      return false;
   }

   private boolean blatant() {
      return S.d("kzoH9MFkCsYz+SMqW7c=", -1432919092).equals(this.mode.getString());
   }

   public static boolean working() {
      Recovered_26 var0 = instance;
      return var0 != null && var0.enabled.getBoolean() && var0.started;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && var2.f != null) {
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasOn) {
            this.wasOn = var3;
            this.reset(var2);
         }

         if (var3) {
            if (var2.m == null) {
               this.pending = false;
               float[] var4 = this.plan(var2);
               if (var4 != null && !Float.isNaN(var4[0]) && RotationManager.get().aim(this, 90, var4[0], var4[1], true)) {
                  s.ensurePlaced();
                  if (this.pending) {
                     this.pending = false;
                     if (!this.blatant() || System.currentTimeMillis() - this.lastPlaceMs >= this.blatantDelay.getInt(0)) {
                        RotationManager.get().notePlacing();
                        if (this.place(var2)) {
                           this.lastPlaceMs = System.currentTimeMillis();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void reset(ave var1) {
      this.releaseSneak();
      this.started = false;
      this.origin = null;
      this.blatantBegun = false;
      this.head = null;
      this.lay(this.styleFor(var1.h));
      this.active = -1;
      this.pending = false;
      this.shown = null;
      this.swapWait = 0;
      this.aimWait = 0;
      this.sneakWait = 0;
      this.warned = false;
   }

   private boolean place(ave var1) {
      bew var2 = var1.h;
      zx var3 = var2.bA();
      if (var3 != null && this.clickPos != null) {
         auh var4 = trace(var1, RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (var4 != null && var4.a == auh.a.b && var4.a().equals(this.clickPos) && var4.b == this.clickFace) {
            this.clickVec = var4.c;
            if (var1.c.a(var2, var1.f, var3, this.clickPos, this.clickFace, this.clickVec)) {
               PlaceWatch.placed(S.d("gpqtF1y2v9iillaX7CWkw6qkv/Gfm0Y1", -629901718), this.clickPos.a(this.clickFace));
               var2.bw();
               this.active = -1;
               this.releaseSneak();
               if (this.complete()) {
                  this.finish(S.d("jfrKMMj/lAcFPBJDDZrb5oLLbsIzpfM1eTLnjA==", 608069665));
               }

               return true;
            } else {
               return false;
            }
         } else {
            PlaceWatch.missed(S.d("1ngzUAJpGfKyA7v05Vul0C0dJUdP5pm1", -219412019));
            return false;
         }
      } else {
         return false;
      }
   }

   private float[] plan(ave var1) {
      if (!this.started) {
         if (!this.findBed(var1)) {
            this.shown = null;
            if (!this.warned) {
               this.warned = true;
               Conditions.message(
                  S.d("F6Q1YMRhJNSMkez68FiBhZuviDvYOyoa", 1558895591), S.d("FowF0F40PPePGney9FGXJ2iBdqMDKGuTdUYckgCvVWNVWOOx2Hldt7z1UR+69GLcrt4=", -132707180)
               );
            }

            return null;
         }

         this.started = true;
         if (S.d("ecswu3BSUCO92VH34aM=", -1207791147).equals(this.style.getString())) {
            this.lay(this.dynamicStyleAtBed(var1.h));
            Conditions.message(S.d("pQRyYI4figJAyeHujRqnXLwW8oIOjqs4", 296782887), S.d("fThA22hyHu+6SwtrYC2iquRlYj7arWxHQUA=", 1231762952) + this.laying);
         }

         this.legitOrder = this.legitOrder(var1.h);
      }

      for (int var2 = 0; var2 < this.pattern.length; var2++) {
         if (!this.done[var2] && !replaceable(var1, this.target(var2))) {
            this.done[var2] = true;
         }
      }

      if (this.active >= 0 && this.done[this.active]) {
         this.active = -1;
         this.releaseSneak();
      }

      if (this.complete()) {
         this.finish(S.d("xu+LfUbyC9oMz4N5NEoJfzuu9fuNb6V5dAvvrQ==", -2140525888));
         return null;
      }

      boolean var4 = false;

      for (int var3 = 0; var3 < this.pattern.length && !var4; var3++) {
         var4 = !this.done[var3] && materialSlot(var1.h, (String)this.pattern[var3][0]) >= 0;
      }

      if (!var4) {
         this.finish(
            S.d("h5CIv5OEeFvsAZxlTXOLRitsMYs2iOVfH0thCxozYTbEMQ==", -862373181)
               + this.placedCount()
               + S.d("npw=", -504917917)
               + this.pattern.length
               + S.d("1Dviqz+B6nNYwvm2UYKPYw==", 644224434)
         );
         return null;
      }

      Recovered_26.Candidate var5 = this.choose(var1);
      if (var5 == null) {
         if (this.active >= 0) {
            this.releaseSneak();
         }

         this.active = -1;
         return null;
      } else {
         this.shown = var5.spot;
         return this.aimAt(var1, var5);
      }
   }

   private float[] aimAt(ave var1, Recovered_26.Candidate var2) {
      boolean var3 = !this.blatant();
      bew var4 = var1.h;
      if (var2.layer != this.active) {
         this.releaseSneak();
         this.active = var2.layer;
         this.aimWait = var3 ? delay(this.aimSpeed) : 0;
         this.sneakWait = 0;
      }

      if (var4.bi.c != var2.slot) {
         var4.bi.c = var2.slot;
         GameAccess.syncHeldItem(var1.c);
         this.swapWait = var3 ? delay(this.swapSpeed) : 0;
      }

      if (this.swapWait > 0) {
         this.swapWait--;
         return new float[]{Float.NaN, Float.NaN};
      }

      auh var5 = trace(var1, var2.yaw, var2.pitch);
      if (var5 != null && var5.a == auh.a.b && var5.a().a(var5.b).equals(var2.spot) && canPlace(var1, var4.bA(), var5.a(), var5.b)) {
         if (var1.f.p(var5.a()).c() instanceof afg) {
            if (!this.sneaking) {
               avb.a(var1.t.ad.i(), true);
               this.sneaking = true;
               this.sneakWait = Math.max(1, var3 ? delay(this.sneakSpeed) : 1);
            }

            if (this.sneakWait > 0) {
               this.sneakWait--;
               return new float[]{var2.yaw, var2.pitch};
            }
         }

         float var6 = RotationManager.get().getSentYaw();
         float var7 = RotationManager.get().getSentPitch();
         boolean var8 = Math.abs(var2.yaw - var6) <= 25.0F && Math.abs(var2.pitch - var7) <= 25.0F;
         if (!this.blatant() && (this.aimWait > 0 || !var8)) {
            if (this.aimWait > 0) {
               this.aimWait--;
            }

            return new float[]{var2.yaw, var2.pitch};
         } else {
            this.clickPos = var5.a();
            this.clickFace = var5.b;
            this.clickVec = var5.c;
            this.pending = true;
            return new float[]{var2.yaw, var2.pitch};
         }
      } else {
         return null;
      }
   }

   private Recovered_26.Candidate choose(ave var1) {
      bew var2 = var1.h;
      boolean var3 = !this.blatant();
      float var4 = var3 ? this.fov.getInt(360) : 360.0F;
      float var5 = wrap(var2.y);
      float var6 = var2.z;
      float var7 = wrap(RotationManager.get().getSentYaw());
      float var8 = RotationManager.get().getSentPitch();
      aui var9 = var2.e(1.0F);
      ArrayList var10 = var3 ? new ArrayList<>(this.legitOrder) : new ArrayList();

      for (int var11 = 0; var11 < this.pattern.length && !var3; var11++) {
         var10.add(var11);
      }

      if (!var3) {
         final aui var22 = var9;
         Collections.sort(var10, new Comparator<Integer>() {
            public int compare(Integer var1, Integer var2x) {
               int var3x = Integer.compare((Integer)Recovered_26.this.pattern[var2x][3], (Integer)Recovered_26.this.pattern[var1][3]);
               if (var3x != 0) {
                  return var3x;
               }

               double var4x = Recovered_26.centre(Recovered_26.this.target(var1)).g(var22);
               double var6x = Recovered_26.centre(Recovered_26.this.target(var2x)).g(var22);
               return Double.compare(var6x, var4x);
            }
         });
      }

      if (!var3 && !this.blatantBegun) {
         int var23 = -1;
         Iterator var12 = var10.iterator();

         while (true) {
            if (var12.hasNext()) {
               int var13 = (Integer)var12.next();
               if (this.done[var13]) {
                  continue;
               }

               var23 = var13;
            }

            if (var23 < 0 || centre(this.target(var23)).g(var9) > 20.25) {
               return null;
            }

            this.blatantBegun = true;
            break;
         }
      }

      for (int var25 : var10) {
         if (!this.done[var25]) {
            cj var26 = this.target(var25);
            if ((var3 || !(centre(var26).g(var9) > 30.25)) && (var3 || !this.keptForWayOut(var2, var25)) && (var3 || !this.openBelow(var25))) {
               int var14 = materialSlot(var2, (String)this.pattern[var25][0]);
               if (var14 >= 0) {
                  if (var2.aR().b(new aug(var26, var26.a(1, 1, 1)))) {
                     if (var3) {
                        return null;
                     }
                  } else {
                     zx var15 = var2.bi.a(var14);
                     ArrayList var16 = new ArrayList();

                     for (cq var20 : cq.values()) {
                        cj var21 = var26.a(var20.d());
                        if (!replaceable(var1, var21) && canPlace(var1, var15, var21, var20)) {
                           this.faceCandidates(var1, var16, var25, var26, var21, var20, var14, var9, var5, var6, var7, var8, var4);
                        }
                     }

                     Collections.sort(var16, new Comparator<Recovered_26.Candidate>() {
                        public int compare(Recovered_26.Candidate var1, Recovered_26.Candidate var2x) {
                           return Double.compare(var1.cost, var2x.cost);
                        }
                     });

                     for (Recovered_26.Candidate var28 : var16) {
                        auh var29 = trace(var1, var28.yaw, var28.pitch);
                        if (var29 != null && var29.a == auh.a.b && var29.a().a(var29.b).equals(var26)) {
                           return var28;
                        }
                     }

                     if (var3) {
                        return null;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private void faceCandidates(
      ave var1,
      List<Recovered_26.Candidate> var2,
      int var3,
      cj var4,
      cj var5,
      cq var6,
      int var7,
      aui var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      aug var14 = var1.f.p(var5).c().b(var1.f, var5);
      if (var14 == null) {
         var14 = new aug(var5, var5.a(1, 1, 1));
      }

      for (double var15 = 0.1; var15 <= 0.9; var15 += 0.2) {
         for (double var17 = 0.1; var17 <= 0.9; var17 += 0.2) {
            double var19;
            double var21;
            double var23;
            if (var6.k() == cq.a.b) {
               var19 = var14.a + (var14.d - var14.a) * var15;
               var23 = var14.c + (var14.f - var14.c) * var17;
               var21 = var6 == cq.b ? var14.e - 0.001 : var14.b + 0.001;
            } else if (var6.k() == cq.a.c) {
               var19 = var14.a + (var14.d - var14.a) * var15;
               var21 = var14.b + (var14.e - var14.b) * var17;
               var23 = var6 == cq.d ? var14.f - 0.001 : var14.c + 0.001;
            } else {
               var23 = var14.c + (var14.f - var14.c) * var15;
               var21 = var14.b + (var14.e - var14.b) * var17;
               var19 = var6 == cq.f ? var14.d - 0.001 : var14.a + 0.001;
            }

            if (!(var8.g(new aui(var19, var21, var23)) > 20.25)) {
               double var25 = var19 - var8.a;
               double var27 = var21 - var8.b;
               double var29 = var23 - var8.c;
               float var31 = wrap((float)Math.toDegrees(Math.atan2(var29, var25)) - 90.0F);
               float var32 = (float)Math.toDegrees(-Math.atan2(var27, Math.sqrt(var25 * var25 + var29 * var29)));
               if (AngleUtils.inFov(var13, var31, var32, var9, var10)) {
                  double var33 = Math.abs(delta(var11, var31)) + Math.abs(var32 - var12) + var3 * 0.05;
                  if (var3 == this.active) {
                     var33 -= 4.0;
                  }

                  if (var6 == cq.b) {
                     var33 -= 0.25;
                  }

                  if (var1.f.p(var5).c() instanceof afg) {
                     var33 += 1000.0;
                  }

                  float var35 = RotationManager.get().getSentYaw() + delta(RotationManager.get().getSentYaw(), var31);
                  var2.add(new Recovered_26.Candidate(var3, var4, var7, var35, var32, var33));
               }
            }
         }
      }
   }

   private boolean findBed(ave var1) {
      cj var2 = new cj(var1.h);

      for (int var3 = -8; var3 <= 8; var3++) {
         for (int var4 = -8; var4 <= 8; var4++) {
            for (int var5 = -8; var5 <= 8; var5++) {
               cj[] var6 = bedParts(var1, var2.a(var3, var4, var5));
               if (var6 != null) {
                  cj var7 = var6[0];
                  cj var8 = var6[1];
                  aui var9 = var1.h.d();
                  boolean var10 = centre(var7).g(var9) <= centre(var8).g(var9);
                  cj var11 = var10 ? var7 : var8;
                  cj var12 = var10 ? var8 : var7;
                  this.origin = var11;
                  this.advance = cq.a(var12.n() - var11.n(), 0.0F, var12.p() - var11.p());
                  this.row = rowOf(this.advance);
                  this.head = var8;
                  this.foot = var7;
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static cj[] bedParts(ave var0, cj var1) {
      alz var2 = var0.f.p(var1);
      if (!(var2.c() instanceof afg)) {
         return null;
      } else {
         cq var3 = (cq)var2.b(afg.O);
         cj var4 = var2.b(afg.a) == afg.a.b ? var1 : var1.a(var3.d());
         alz var5 = var0.f.p(var4);
         if (var5.c() instanceof afg && var5.b(afg.a) == afg.a.b) {
            cq var6 = (cq)var5.b(afg.O);
            cj var7 = var4.a(var6);
            alz var8 = var0.f.p(var7);
            return var8.c() instanceof afg && var8.b(afg.a) == afg.a.a ? new cj[]{var4, var7} : null;
         } else {
            return null;
         }
      }
   }

   private static cq rowOf(cq var0) {
      switch (var0) {
         case c:
            return cq.e;
         case f:
            return cq.c;
         case d:
            return cq.f;
         case e:
            return cq.d;
         default:
            return cq.f;
      }
   }

   private int along(cj var1) {
      return (var1.n() - this.origin.n()) * this.advance.g() + (var1.p() - this.origin.p()) * this.advance.i();
   }

   private int across(cj var1) {
      return (var1.n() - this.origin.n()) * this.row.g() + (var1.p() - this.origin.p()) * this.row.i();
   }

   private boolean keptForWayOut(bew var1, int var2) {
      int var3 = (Integer)this.pattern[var2][2];
      int var4 = (Integer)this.pattern[var2][1];
      if (var3 >= 1 && var4 == 0) {
         cj var5 = new cj(var1.s, var1.t, var1.u);
         if (this.across(var5) != 0) {
            return false;
         }

         byte var6 = -1;
         int var7 = (Integer)this.pattern[var2][3];
         return (var7 - this.along(var5)) * var6 >= 1;
      } else {
         return false;
      }
   }

   private List<Integer> legitOrder(bew var1) {
      double var2 = (var1.s - (this.origin.n() + 0.5)) * this.row.g() + (var1.u - (this.origin.p() + 0.5)) * this.row.i();
      return legitOrder(this.pattern, this.outer, this.laying, var2);
   }

   static List<Integer> legitOrder(final Object[][] var0, String var1, String var2, double var3) {
      final int var5 = var3 < 0.0 ? 1 : -1;
      Comparator var6 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = Integer.compare((Integer)var0[var1][1] * var5, (Integer)var0[var2x][1] * var5);
            return var3x != 0 ? var3x : Integer.compare((Integer)var0[var2x][3], (Integer)var0[var1][3]);
         }
      };
      if (S.d("GJxErDjEZ60=", 1234295784).equals(var2)) {
         return innerRound(var0, "", var6);
      }

      ArrayList var7 = new ArrayList();
      if (!S.d("H89hoFFpB7YyJCUZT29NtsFX", 815080782).equals(var2) && !S.d("CAlH6UfgJPKqFkrP13A/FGpLpcJkOsoNMwo=", -963647005).equals(var2)) {
         for (int var8 = 0; var8 < var0.length; var8++) {
            if (!var1.equals(var0[var8][0])) {
               var7.add(var8);
            }
         }
      } else {
         var7.addAll(innerRound(var0, var1, var6));
      }

      if (S.d("gnGZlsIUianZLj2yACZdn/5m", 1202181279).equals(var2)) {
         ArrayList var14 = new ArrayList();

         for (int var15 = 0; var15 < var0.length; var15++) {
            if (var1.equals(var0[var15][0])) {
               var14.add(var15);
            }
         }

         Collections.sort(var14, var6);
         var7.addAll(var14);
         return var7;
      } else {
         ArrayList var13 = new ArrayList();
         ArrayList var9 = new ArrayList();
         ArrayList var10 = new ArrayList();

         for (int var11 = 0; var11 < var0.length; var11++) {
            if (!var1.equals(var0[var11][0])) {
               var7.add(var11);
            } else {
               int var12 = (Integer)var0[var11][3];
               if (var12 >= 3) {
                  var13.add(var11);
               } else if (var12 < 0) {
                  var9.add(var11);
               } else {
                  var10.add(var11);
               }
            }
         }

         Collections.sort(var10, var6);
         var7.addAll(var13);
         var7.addAll(var10);
         var7.addAll(var9);
         return var7;
      }
   }

   private static List<Integer> innerRound(final Object[][] var0, String var1, Comparator<Integer> var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (int var8 = 0; var8 < var0.length; var8++) {
         if (!var1.equals(var0[var8][0])) {
            int var9 = (Integer)var0[var8][1];
            int var10 = (Integer)var0[var8][2];
            int var11 = (Integer)var0[var8][3];
            if (var10 > 0 && var9 == 0) {
               var6.add(var8);
            } else if (var10 == 0 && var9 != 0) {
               var4.add(var8);
            } else if (var10 == 0 && var11 < 0) {
               var3.add(var8);
            } else if (var10 == 0 && var11 > 1) {
               var5.add(var8);
            } else {
               var7.add(var8);
            }
         }
      }

      Comparator var12 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = var0[var1][3] < 0 ? -(Integer)var0[var1][3] : (Integer)var0[var1][3] - 1;
            int var4x = var0[var2x][3] < 0 ? -(Integer)var0[var2x][3] : (Integer)var0[var2x][3] - 1;
            return Integer.compare(var3x, var4x);
         }
      };
      Comparator var13 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2) {
            return Integer.compare((Integer)var0[var2][3], (Integer)var0[var1][3]);
         }
      };
      Collections.sort(var3, var12);
      Collections.sort(var4, var2);
      Collections.sort(var5, Collections.reverseOrder(var12));
      Collections.sort(var6, var13);
      ArrayList var14 = new ArrayList();
      var14.addAll(var3);
      var14.addAll(var4);
      var14.addAll(var5);
      var14.addAll(var6);
      var14.addAll(var7);
      return var14;
   }

   private boolean openBelow(int var1) {
      cj var2 = this.target(var1).b();

      for (int var3 = 0; var3 < this.pattern.length; var3++) {
         if (!this.done[var3] && var3 != var1 && this.target(var3).equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private static aui centre(cj var0) {
      return new aui(var0.n() + 0.5, var0.o() + 0.5, var0.p() + 0.5);
   }

   private cj target(int var1) {
      return this.spotOf(this.pattern[var1]);
   }

   private cj spotOf(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[3];
      return this.origin.a(this.advance.g() * var4 + this.row.g() * var2, var3, this.advance.i() * var4 + this.row.i() * var2);
   }

   private boolean complete() {
      for (boolean var4 : this.done) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   private void finish(String var1) {
      this.releaseSneak();
      this.enabled.set(false);
      Conditions.message(S.d("cshnwXPhrDHvFATxhHDdzchpfZu0ZJ8M", 2139888994), var1);
   }

   private static boolean replaceable(ave var0, cj var1) {
      return var0.f.p(var1).c().a(var0.f, var1);
   }

   private static boolean canPlace(ave var0, zx var1, cj var2, cq var3) {
      return var1 != null && var1.b() instanceof yo && ((yo)var1.b()).a(var0.f, var2, var3, var0.h, var1);
   }

   private static int materialSlot(bew var0, String var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         zx var3 = var0.bi.a(var2);
         if (var3 != null && var3.b > 0 && var3.b() instanceof yo && matchesMaterial(((yo)var3.b()).d(), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean matchesMaterial(afh var0, String var1) {
      if (S.d("A78WoesP6J8=", -1727935619).equals(var1)) {
         return var0 == afi.L;
      } else if (S.d("kCNusjF0ojJrIX4P", 12018083).equals(var1)) {
         return var0 == afi.f || var0 == afi.r || var0 == afi.s;
      } else {
         return !S.d("kMR+oLIb7DI9ueGpgjpPKpfM767BAkcjEjU=", -692106819).equals(var1) ? var0 == afi.bH : var0 == afi.cG || var0 == afi.w;
      }
   }

   private static auh trace(ave var0, float var1, float var2) {
      float var3 = ns.b(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = ns.a(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -ns.b(-var2 * (float) (Math.PI / 180.0));
      float var6 = ns.a(-var2 * (float) (Math.PI / 180.0));
      aui var7 = var0.h.e(1.0F);
      aui var8 = var7.b(var4 * var5 * 4.5, var6 * 4.5, var3 * var5 * 4.5);
      return var0.f.a(var7, var8, false, false, false);
   }

   private void releaseSneak() {
      if (this.sneaking) {
         ave var1 = ave.A();
         avb.a(var1.t.ad.i(), Keyboard.isKeyDown(var1.t.ad.i()));
         this.sneaking = false;
         this.sneakWait = 0;
      }
   }

   private static int delay(Property var0) {
      int var1 = Math.max(0, Math.min(100, var0.getInt(100)));
      return Math.round((100 - var1) / 10.0F);
   }

   private static float wrap(float var0) {
      var0 = (var0 % 360.0F + 360.0F) % 360.0F;
      return var0 > 180.0F ? var0 - 360.0F : var0;
   }

   private static float delta(float var0, float var1) {
      return ns.g(var1 - var0);
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.enabled.getBoolean() && this.started && var2.h != null && !var2.t.aC && this.done != null
         )
       {
         int var3 = 0;

         for (boolean var7 : this.done) {
            if (var7) {
               var3++;
            }
         }

         ProgressBar.draw(
            var1.resolution,
            S.d("NLpEnhY32kP6jSBVU0M9sLDH0+f06jYqA3w=", -2046703881) + var3 + S.d("3I4=", -2102643222) + this.done.length,
            (float)var3 / this.done.length
         );
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      cj var3 = this.shown;
      if (this.enabled.getBoolean() && var3 != null && var2.f != null) {
         Theme.refresh();
         int var4 = Theme.accent();
         double var5 = var2.af().h;
         double var7 = var2.af().i;
         double var9 = var2.af().j;
         aug var11 = new aug(var3.n() - var5, var3.o() - var7, var3.p() - var9, var3.n() + 1 - var5, var3.o() + 1 - var7, var3.p() + 1 - var9);
         bfl.E();
         bfl.x();
         bfl.f();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.i();
         bfl.a(false);
         bfl.c((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 0.9F);
         GL11.glLineWidth(1.5F);
         bfr.a(var11);
         GL11.glLineWidth(1.0F);
         bfl.a(true);
         bfl.j();
         bfl.k();
         bfl.w();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }

   private static final class Candidate {
      final int layer;
      final cj spot;
      final int slot;
      final float yaw;
      final float pitch;
      final double cost;

      Candidate(int var1, cj var2, int var3, float var4, float var5, double var6) {
         this.layer = var1;
         this.spot = var2;
         this.slot = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.cost = var6;
      }
   }
}
