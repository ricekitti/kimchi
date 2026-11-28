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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24384787;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_28786548.C_08529626;
import net.minecraft.unmapped.C_75957563.C_68309369;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public final class Recovered_26 {
   public static final String CAT = S.d("nkpCbUY9zlkGPgWXlT52rsEcxs4jIg==", 419031116);
   public static final String LEGIT = S.d("ho/HIC9zIk9Lxw==", -229419327);
   public static final String BLATANT = S.d("M4dbKDQbIRpOMFayesM=", -1843614511);
   private static final double REACH = 4.5;
   private static final int BED_RANGE = 8;
   public static final String END_WOOL_LONG = S.d("5LvQFMPDEJdA8QQ+nG6MAO4mNS1IUSY7HL8=", 1371848562);
   public static final String WOOD_WOOL = S.d("ed7NHWYDg1wfkNbvhXHNzGaF", -610113026);
   public static final String END_GLASS = S.d("cwa9AUqY2SDm/z9zp88RTQij", -659112043);
   public static final String WOOL = S.d("sz2yz0J/mDU=", 1270033414);
   public static final String DYNAMIC = S.d("MdP+4qK5rAV/7utKscI=", -1001980576);
   private static final Object[][] PAT_END_WOOL_LONG = new Object[][]{
      {S.d("nIKQ8jYyi97DYYlnS1Uq2r/a", 1327186331), 0, 0, -1},
      {S.d("ByQxzmV3JzkqF0Pkd1YSgZTS", -459528414), -1, 0, 2},
      {S.d("olajuAr4OMbQz3rCCgyMh60m", 1684107626), -1, 0, 1},
      {S.d("HDbHM17PtshrgOUUHxnI2h3K", 1459112384), -1, 0, 0},
      {S.d("/IqE92f/0i1h0liU+9US0Yv7", 1235494699), 0, 0, 3},
      {S.d("dfOG3dKJBN/gQiOLFCoXDdJR", -154631608), 0, 0, 2},
      {S.d("2iz/lT3cRNGQIF0wVjlsBETu", 934611604), 0, 1, 2},
      {S.d("Xuwb/iSwBQyjmBHyJ9SaDZgr", -1743813615), 0, 1, 1},
      {S.d("wsflwS9XxUxj0CoAeWoeO933", -1290358074), 0, 1, 0},
      {S.d("lFCvdnmMEl9xLJjyAK557HpY", -1652538412), 1, 0, 2},
      {S.d("ioDSb2LbG5ac9O6hSNOLL+gR", 1320656998), 1, 0, 1},
      {S.d("14oyer1DTtTTHEobwEltyed/", 988795866), 1, 0, 0},
      {S.d("iLpSTJiMKWw=", 791916012), -2, 0, 2},
      {S.d("tRR3d+H74o4=", 1702782489), -2, 0, 1},
      {S.d("kIGTcVYOn+Q=", 12214528), -2, 0, 0},
      {S.d("c4RgFu1JK3g=", 2092604290), -1, 1, 2},
      {S.d("wWZ3ntugT4Y=", 1228912856), -1, 1, 1},
      {S.d("RrqB1b1HIsU=", -1177436215), -1, 1, 0},
      {S.d("wtcWuYW58gM=", -2030253829), 0, 2, 2},
      {S.d("I/769NMocmI=", 1655333737), 0, 2, 1},
      {S.d("QHBGIh4blUQ=", -1652132655), 0, 2, 0},
      {S.d("Pe+A+UOgTi4=", 1177387450), 2, 0, 2},
      {S.d("1WIVGGFIOY8=", 312494050), 2, 0, 1},
      {S.d("qt1jz0KElaY=", 729814861), 2, 0, 0},
      {S.d("Gc9meCnSDmU=", -1707769921), 1, 1, 2},
      {S.d("PH+KQe1inLc=", 379407596), 1, 1, 1},
      {S.d("A+8MRYOW2ao=", -607307808), 1, 1, 0},
      {S.d("UoQbu1yaI8Q=", 1790719472), -1, 0, -1},
      {S.d("MpSSE0oytD0=", -1699539712), 0, 1, -1},
      {S.d("AnIsHKxBvf8=", 727065803), 1, 0, -1},
      {S.d("YpNmIz+ZEuk=", 436411579), 0, 0, -2},
      {S.d("u/RbG9PJVK0=", 2085148407), -1, 0, 3},
      {S.d("HGEdC7Em2Mc=", 243099516), 0, 0, 4},
      {S.d("5gZ5YuC685A=", 321765808), 0, 1, 3},
      {S.d("l3yd1++BtuY=", -2034672128), 1, 0, 3}
   };
   private static final Object[][] PAT_WOOD_WOOL = new Object[][]{
      {S.d("5mNyBb+1sl6tLyes", 1243851541), -1, 0, -1},
      {S.d("+6K6a+4vu0kOTsdn", -1210251018), -1, 0, 0},
      {S.d("3WP6cigWUlx2d1yW", -2750547), -1, 0, 1},
      {S.d("tNEwo7V5Ojs8jmxP", -602607488), -1, 0, 2},
      {S.d("/9I1ZsxX1kSGKsw9", 1155881576), 1, 0, -1},
      {S.d("RVpSOzF39izDgxKw", -662310235), 1, 0, 0},
      {S.d("HR+wH+qKLc7JNjKp", -1265457783), 1, 0, 1},
      {S.d("m3ZqTKl/J5pwCbqU", -1261788422), 1, 0, 2},
      {S.d("Epg+PvBZ9hWFVfii", -705305310), 0, 0, 2},
      {S.d("tigk5rI92tIHaV/t", 803734275), 0, 0, 3},
      {S.d("jlD/qrUSmeCs3vby", -151314423), 0, 0, -2},
      {S.d("sOjAEZLl62pk6tbT", 1066205721), 0, 0, -1},
      {S.d("m+eCruNMOZSzTwwN", 1024715372), 0, 1, -1},
      {S.d("PSoCBerdJv6TctCQ", -374799132), 0, 1, 0},
      {S.d("RrJCURhQGlfpw6he", -1715745423), 0, 1, 1},
      {S.d("wIrgZyI+oa+BMxmo", -1965029472), 0, 1, 2},
      {S.d("y2IEousUYdI=", -1529939578), -2, 0, 0},
      {S.d("FwdJIJ41dto=", 1070568393), -2, 0, 1},
      {S.d("9Ci3v4xxvQM=", 1735165257), -1, 1, 0},
      {S.d("q1K/Qca0rO0=", 1696336099), -1, 1, 1},
      {S.d("ug6ct1Cu9rc=", -1863102158), 0, 2, 0},
      {S.d("zNeafCm6pOE=", 1959227765), 0, 2, 1},
      {S.d("CICq9g9wooI=", -1212413852), 1, 1, 0},
      {S.d("3+NUNFNoLc0=", 990681208), 1, 1, 1},
      {S.d("mlQQXCATG+o=", -1863863982), 2, 0, 0},
      {S.d("uwyzVew/pAk=", -1965219647), 2, 0, 1}
   };
   private static final Object[][] PAT_END_GLASS = new Object[][]{
      {S.d("ZOTb7gxNQ2rrp5Wmdnis6O/Q", 798713118), 0, 0, 2},
      {S.d("TwL/U7eRVECeZOjMJ+sfWuzQ", 1294946095), 0, 0, -1},
      {S.d("JA3voDOSx1z7sGkdsaypM6Kr", 753148624), -2, 0, 0},
      {S.d("mfx651PlmAdaLwis6LaQKJUf", 2052577708), -2, 0, 1},
      {S.d("rL41vYPlQfTmKPKiiFG+YjGk", 1980029924), -1, 0, 0},
      {S.d("6DAoY9DPlK18wtfYn35+D65u", 2069999678), -1, 0, 1},
      {S.d("tojUfZOdArAhGgenVi6ASydp", 1374869949), 2, 0, 0},
      {S.d("uGfOZzCpvS9RUevgg9lm8I+9", -1439290698), 2, 0, 1},
      {S.d("3NgxZdyvsvsn++u/d8qpfsel", -1498544136), 1, 0, 0},
      {S.d("9p3HC75RPT6RkRrL/9GBfCPq", -1207132992), 1, 0, 1},
      {S.d("SaAnvaaXdzvRZAQGh0J857O2", 1813681596), 0, 1, 0},
      {S.d("DET6CQ0WpkOjAr1NO6R5rSPc", -1157440659), 0, 1, 1},
      {S.d("/8nBVbz/u65RB4WRekX/q/9wQWz5EdRovdI=", 716001397), 0, 0, 3},
      {S.d("ih6/Dkv1G68NIFF5TWWUEcrkxam+17tiyrk=", -1848702368), -1, 0, -1},
      {S.d("ds/e9tmlNQX8NrUxRxV2rjjmauT51sFqq7Y=", -366730079), 0, 0, -2},
      {S.d("VodKWLbGFq+RJtxiDr2To50RcemHlVC/Bwk=", -1132665785), 1, 0, -1},
      {S.d("dG/ByL1rraocEULkVjyoIhI9vooR9FRdQ9Q=", -921246319), -1, 1, 0},
      {S.d("aBe7BYr4C0uaq3eWydOzr1RPdUdqeRc3Hv8=", -997133999), -1, 1, 1},
      {S.d("5RhiBpvHVze1xkCu3AlMevoi3Ch5rvzyUbs=", -110957740), -1, 0, 2},
      {S.d("7rfYnsMiWkrYJQcsWc35ru6uDKNqQF5ZqmY=", 925274034), 0, 1, -1},
      {S.d("R0I9lGYsRcL5xbrPHFaHsyp+PBiQj5KsmtA=", 655740450), 1, 1, 0},
      {S.d("IwRsOs+v+2VyiesiKg5FeNz8dMDfHAB9jKQ=", 872588673), 1, 1, 1},
      {S.d("LxToAqkmTXnyUy8QDyJasuBNIVwuWm7stm8=", -335374085), 1, 0, 2},
      {S.d("b3Kx3bzWi/c4bMD2p975+6AZ/ROcsNLyhHQ=", -411232151), 0, 2, 0},
      {S.d("xOnIIxAU/lqYqUdhoD+lGnL8bWfqlB0tHhw=", 1145686371), 0, 2, 1},
      {S.d("OMtXfbN3KWBhu4mBloKrdwSoSIQdWXQWttg=", 1360793357), 0, 1, 2}
   };
   private static final Object[][] PAT_WOOL = new Object[][]{
      {S.d("umJKkQ8Ab/A=", 1608149080), 0, 0, -1},
      {S.d("R4uPny+qLZU=", 316365065), -1, 0, 0},
      {S.d("ItDuvJjLEXM=", 2105215223), -1, 0, 1},
      {S.d("fReDnxDnaB0=", -1385007626), 1, 0, 0},
      {S.d("XFjtR+LOG64=", -253193362), 1, 0, 1},
      {S.d("OG5v7O7CKxA=", 1126129891), 0, 0, 2},
      {S.d("YotfagfKH7U=", 1094780717), 0, 1, 0},
      {S.d("x+CL36aDU/c=", 1232262421), 0, 1, 1}
   };
   private static final String[] STRONGEST_FIRST = new String[]{
      S.d("rJZ1cLI7lrAx/rVVUH0AWQC/", -6365846), S.d("tAYRADCdAusDQ9Z0DyZ2CmcEmKQBAQZGNwg=", 1330905619), S.d("j6hj2txxOMwg2Pbpn4plkSAR", 1749679492)
   };
   private Object[][] pattern = PAT_END_WOOL_LONG;
   private String outer = S.d("iY+4zMYYoJ4=", 836463387);
   private String laying = S.d("PIsbWWUZV4IK0jZwrEi4s2aMYBYdQmxjE3Y=", -2106534857);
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
   private C_32594356 origin;
   private C_28786548 advance;
   private C_28786548 row;
   private C_32594356 head;
   private C_32594356 foot;
   private boolean[] done;
   private int active = -1;
   private C_32594356 clickPos;
   private C_28786548 clickFace;
   private C_94584382 clickVec;
   private boolean pending;
   private C_32594356 shown;
   private int swapWait;
   private int aimWait;
   private int sneakWait;
   private boolean sneaking;
   private boolean warned;

   private static Object[][] patternFor(String var0) {
      if (S.d("o35A+i2u+FJpi+LCVyglolqY", -22417046).equals(var0)) {
         return PAT_WOOD_WOOL;
      } else if (S.d("w2U0pR2JL0HgKjVxWyrUq9ot", 1821455745).equals(var0)) {
         return PAT_END_GLASS;
      } else {
         return S.d("BTVavTZc53E=", -113771858).equals(var0) ? PAT_WOOL : PAT_END_WOOL_LONG;
      }
   }

   private String styleFor(C_57778754 var1) {
      String var2 = this.style.getString();
      return S.d("IHTWsAZWoA2EjX4Z/Go=", -2092067032).equals(var2) ? dynamicStyle(var1) : var2;
   }

   static String dynamicStyle(C_57778754 var0) {
      return dynamicStyle(var0, null);
   }

   private String dynamicStyleAtBed(C_57778754 var1) {
      return dynamicStyle(var1, this);
   }

   private static String dynamicStyle(C_57778754 var0, Recovered_26 var1) {
      if (var0 == null) {
         return S.d("tjI9+Xjn0v4=", 1231087060);
      }

      Minecraft var2 = Minecraft.m_20213497();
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

      return var3 != null ? var3 : S.d("mpFtYmMlTTM=", 1931529366);
   }

   private static int hotbarBlocks(C_57778754 var0, String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         C_88708284 var4 = var0.f_29439708.m_87969967(var3);
         if (var4 != null
            && var4.f_60602012 > 0
            && var4.m_23235460() instanceof C_71827890
            && matchesMaterial(((C_71827890)var4.m_23235460()).m_96251309(), var1)) {
            var2 += var4.f_60602012;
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
      return this.styleFor(Minecraft.m_20213497().f_28396371);
   }

   private static String outerFor(String var0) {
      return S.d("tBuf17tkvHhUzXUhuh7CR/Yb", 599564018).equals(var0) ? S.d("1Re9LzifUEG4xabYE7kD2wpJXqNI8g1kpII=", 426001874) : S.d("f+xzK8yFDto=", 528141072);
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
         S.d("97VQnnIdSJ7Z1b3+W5l5/fiswXYqLg==", -528083420),
         S.d("sLtpamMJwXqpzAcuVWY=", -361657105),
         false,
         S.d(
            "n350RyFz3aOoEeaOcixszGQ/CxPPDikVlKE/DW5H5FkdMUW6phRn+ZKhtZoFi03Xaq44P51CRmA7n+gyQd0Zw7SCWX4tFoPHfY2ilrsXnv5t2r67hrffj2CWKEYIbR3VfKusG6pQ7TaAvmthYdo=",
            -1264789229
         )
      );
      this.style = var1.get(
         S.d("usKmAkyXwTYWbb/nNpJ8UDWrS0bIZg==", -1256323127),
         S.d("3gX60doZ7HV0Tw==", 1738258091),
         S.d("UrrsSZtZzCaIf2OsxnVpcbR750T5+kOjzGU=", -1110084639),
         S.d(
            "Bg5cetPAxRnpmoqho6w7FO7jfRmRODysL16keNP9xXqrhq1fzhclTvu2lG/xYUqTGfmHXAQWuJ1IFSE37Qy1GT8tXUyjHAogOg4WnycYZyC4Ym8dXte0n0Gq2lFAR9f3fwb5snXS3GbUHXFY78/3zSlehYrfs69XLQjLykd/0UNSvQu3/2tU0x4aFpe+wONny0LboGFJPkeQte5vIIZOfRD7zGi0w0TLicEpx6wUuXOiVlrXsVkqUG3pfaj3GnuR9czUdj3U8uMWwYHJ5WsInRL8DFrf45tFVsXiKXCvmvMHeAXhIDkk4GUUjOAHzEtDh5D5Hb/jXjxOxLX9YywMxyX/e1Nj8ly4fg+nqBnYE5mmqe0CRF8RGdRXNTmvuXGv1P04s9VCh06QKeIGrftUqWmFSCqIlWTQWco+3QJw87RHgG8OqVDn60D8Uk95Ug0So5kNO39OHxRqLvV3mmS4ZBdBgMjBKsl1lR/kD4UM",
            -1450856823
         ),
         new String[]{
            S.d("DfpiAD1aSDqFFw2p8E2Yz+fCYrJl/B2cfv0=", -1779450487),
            S.d("ym6xBHLRewH3XykE5XiXDbVx", -1751158421),
            S.d("68RLxaj4b7HTMUjNMq5kDzgO", -1851004300),
            S.d("3AYPUJou80U=", -293993275),
            S.d("oLxjOzP1fsI05qDxI7E=", -1081492715)
         }
      );
      this.mode = var1.get(
         S.d("941hRzoWdO1koNeeLLIlr7N0LYbMpg==", -1291853255),
         S.d("IdcVIMVhRVg=", -1665755366),
         S.d("apqnRSA7SWptvA==", -1690466630),
         S.d(
            "laM6EINRrqHppA89KxRvBXRIdV9VWOjui3p4i0XkapMO7YSRx4po8tnX+6U/RJQz0QTitTFyFKgnxajwcvVSRr4hNIrQx11SLrXxt3uqFMscz0ucXTMt9ztHFa3w28a1gzoJhoMLrvh7NoLSm7b2VZ33Tj5/c9MeDcD6Tpl/RAX2Apyp12RbTK024TICIirB7qCM9rptj/9LHrYatTfz640YaGCcAJE4KyWQ1mZXKVjIxuaq6llR6BDXLp1F2PGLYzU3jtFcY9tdkYskVUFhMzYX",
            -726449883
         ),
         new String[]{S.d("HfM3llbVvdK2ZQ==", 1330069066), S.d("OjmhuJNo3DPZ0ZDDXAI=", 1064029743)}
      );
      this.swapSpeed = var1.get(
         S.d("wNjrOFYHdcogQbLRSrau2D07nezXcw==", -681863999),
         S.d("lJSOxqKtZKnEXzeJC3DN0bDQ4Vk=", 640808760),
         100,
         S.d("xdmIGpi/i/t/zli/2RgqAgphXC44FsJnK4/xdY7e/ePPea1KL52Pyj3uOBxAgf4DIgY0EssE6gP2td9p81C5K3PGAgdzuj73", 372703494),
         0,
         100
      );
      this.aimSpeed = var1.get(
         S.d("W5up/AaFt1zBweSe3FFzGQ1p2MomtQ==", 1165336633),
         S.d("qsxCVeHyWxZJuqqql6rL9afc", 46231436),
         100,
         S.d("GFg9KLN5hmdVh60cIq9onyI0yMHDLj6K95L45ei/FmKfkutuCS78zX+ibDR/yn5VYT4WIV2wGU1cEyILynlnDIzzm2TYpJD9NKi+4NqEhRgE8M29Dcs=", -1342870161),
         0,
         100
      );
      this.sneakSpeed = var1.get(
         S.d("pR+SIUvnnIsKFS77BDlK8bgFLhYU5g==", 506532386),
         S.d("FVRSLgGoCPtO1/HiXbFejMpmvzWFUQ==", 1964836976),
         100,
         S.d("rOYp0E61lrYtjjGNVp7yBorcwJA2oWdURR+Ga3e378FBTNgaw36ESRDKyISzWi/64UebtjQyZP75kMdM6GimzaBRWrhbliAlLe2xpw==", 1809555028),
         0,
         100
      );
      this.blatantDelay = var1.get(
         S.d("HoNgq3xZygc1U0xUhaw89iBTVVaYMQ==", 1566464183),
         S.d("vtbxQJHiveQeypYMiO/2dq57xfawh7jVDaw=", -1513834259),
         0,
         S.d("cRazqrJGSrn2BMOHj+On0jNgkMZcR74x26gb1dFsfQnNB2XS5+iwmd2iDxN9JvgmqeM=", 911933313),
         0,
         1000
      );
      this.fov = var1.get(
         S.d("qPfHvcfQ1QEIkhncan54Rewo4B47JQ==", 224855125),
         S.d("mTC2IJz4", 326823214),
         360,
         S.d(
            "TAHje79Ir5jLFTNguvJBBknDqOcRMHeEQYQo+PfLG9vBJH//4bBMDLo9wcPe5xfd9O/MM9t5JLXx+dYAch9IUGyaeJZJnQglRbaxlBLqAGNEXGGU5XWI4IJnzgDaFtBHWYzmXAYpWALKYvE7Vxk2LthvbBeDfVTio6t7oWDbhe1R9hquBRhInSU8DNdILbN1i+62JXrHaXw=",
            -1262030615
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
      return S.d("4g2Ob3VmmO/mbQeN8sc=", 1453422222).equals(this.mode.getString());
   }

   public static boolean working() {
      Recovered_26 var0 = instance;
      return var0 != null && var0.enabled.getBoolean() && var0.started;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && var2.f_26407825 != null) {
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasOn) {
            this.wasOn = var3;
            this.reset(var2);
         }

         if (var3) {
            if (var2.f_70816363 == null) {
               this.pending = false;
               float[] var4 = this.plan(var2);
               if (var4 != null && !Float.isNaN(var4[0]) && RotationManager.get().aim(this, 90, var4[0], var4[1], true)) {
                  u.ensurePlaced();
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

   private void reset(Minecraft var1) {
      this.releaseSneak();
      this.started = false;
      this.origin = null;
      this.blatantBegun = false;
      this.head = null;
      this.lay(this.styleFor(var1.f_28396371));
      this.active = -1;
      this.pending = false;
      this.shown = null;
      this.swapWait = 0;
      this.aimWait = 0;
      this.sneakWait = 0;
      this.warned = false;
   }

   private boolean place(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      C_88708284 var3 = var2.m_68650840();
      if (var3 != null && this.clickPos != null) {
         C_24654288 var4 = trace(var1, RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (var4 != null && var4.f_92820457 == C_25850426.f_13890456 && var4.m_76126067().equals(this.clickPos) && var4.f_72698539 == this.clickFace) {
            this.clickVec = var4.f_94083482;
            if (var1.f_17639899.m_10759796(var2, var1.f_26407825, var3, this.clickPos, this.clickFace, this.clickVec)) {
               PlaceWatch.placed(S.d("ZiWT4vEwhLvcx0IuhracLztvRWGAa21o", -909903169), this.clickPos.m_39481470(this.clickFace));
               var2.m_68509015();
               this.active = -1;
               this.releaseSneak();
               if (this.complete()) {
                  this.finish(S.d("bceRTfaiY+PjCDR3FjCeAsUM/3CDazAEBdFs/w==", 734196636));
               }

               return true;
            } else {
               return false;
            }
         } else {
            PlaceWatch.missed(S.d("BjhWAxGTskCyozBY0MDSjzLEYnWLh6Ug", 1547262331));
            return false;
         }
      } else {
         return false;
      }
   }

   private float[] plan(Minecraft var1) {
      if (!this.started) {
         if (!this.findBed(var1)) {
            this.shown = null;
            if (!this.warned) {
               this.warned = true;
               Conditions.message(
                  S.d("6TwAscQMw7wLs5cHdTMT0FYB2a54Y6fk", -1626702215),
                  S.d("dDP+mrmuSycs37k8XDi9GPd98DwnfQZDP4FQhUMkdfD/b9uV42Sb3jpvAorekn4CLPM=", -1051985315)
               );
            }

            return null;
         }

         this.started = true;
         if (S.d("Ehqc+LQ1FmnYA4OYR1o=", -2072203250).equals(this.style.getString())) {
            this.lay(this.dynamicStyleAtBed(var1.f_28396371));
            Conditions.message(S.d("R7whLeOPGBD9kXTFs4vxl5/tD6R8Czx5", -905376856), S.d("BIdYjPqLG8dGBnhfsfqI9H/dLyC2cgv3Ysg=", -1464066206) + this.laying);
         }

         this.legitOrder = this.legitOrder(var1.f_28396371);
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
         this.finish(S.d("gdxXXoIa/rvu+bb6QvWnHuGXKZRqdu/YW6qd8w==", -510704790));
         return null;
      }

      boolean var4 = false;

      for (int var3 = 0; var3 < this.pattern.length && !var4; var3++) {
         var4 = !this.done[var3] && materialSlot(var1.f_28396371, (String)this.pattern[var3][0]) >= 0;
      }

      if (!var4) {
         this.finish(
            S.d("biW9858DdpNeBILVbnzevtR1bNI1pGnpB+/iZh/p94uBEw==", -107927653)
               + this.placedCount()
               + S.d("sQU=", -1469119207)
               + this.pattern.length
               + S.d("cx11Ju/UkhKR4m1fwo0ieQ==", 1798546541)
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

   private float[] aimAt(Minecraft var1, Recovered_26.Candidate var2) {
      boolean var3 = !this.blatant();
      C_57778754 var4 = var1.f_28396371;
      if (var2.layer != this.active) {
         this.releaseSneak();
         this.active = var2.layer;
         this.aimWait = var3 ? delay(this.aimSpeed) : 0;
         this.sneakWait = 0;
      }

      if (var4.f_29439708.f_13682807 != var2.slot) {
         var4.f_29439708.f_13682807 = var2.slot;
         GameAccess.syncHeldItem(var1.f_17639899);
         this.swapWait = var3 ? delay(this.swapSpeed) : 0;
      }

      if (this.swapWait > 0) {
         this.swapWait--;
         return new float[]{Float.NaN, Float.NaN};
      }

      C_24654288 var5 = trace(var1, var2.yaw, var2.pitch);
      if (var5 != null
         && var5.f_92820457 == C_25850426.f_13890456
         && var5.m_76126067().m_39481470(var5.f_72698539).equals(var2.spot)
         && canPlace(var1, var4.m_68650840(), var5.m_76126067(), var5.f_72698539)) {
         if (var1.f_26407825.m_77852500(var5.m_76126067()).m_41958956() instanceof C_75957563) {
            if (!this.sneaking) {
               C_23708450.m_57566831(var1.f_58088711.f_89071996.m_31350030(), true);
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
            this.clickPos = var5.m_76126067();
            this.clickFace = var5.f_72698539;
            this.clickVec = var5.f_94083482;
            this.pending = true;
            return new float[]{var2.yaw, var2.pitch};
         }
      } else {
         return null;
      }
   }

   private Recovered_26.Candidate choose(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      boolean var3 = !this.blatant();
      float var4 = var3 ? this.fov.getInt(360) : 360.0F;
      float var5 = wrap(var2.f_80130373);
      float var6 = var2.f_03549461;
      float var7 = wrap(RotationManager.get().getSentYaw());
      float var8 = RotationManager.get().getSentPitch();
      C_94584382 var9 = var2.m_53162711(1.0F);
      ArrayList var10 = var3 ? new ArrayList<>(this.legitOrder) : new ArrayList();

      for (int var11 = 0; var11 < this.pattern.length && !var3; var11++) {
         var10.add(var11);
      }

      if (!var3) {
         final C_94584382 var22 = var9;
         Collections.sort(var10, new Comparator<Integer>() {
            public int compare(Integer var1, Integer var2x) {
               int var3x = Integer.compare((Integer)Recovered_26.this.pattern[var2x][3], (Integer)Recovered_26.this.pattern[var1][3]);
               if (var3x != 0) {
                  return var3x;
               }

               double var4x = Recovered_26.centre(Recovered_26.this.target(var1)).m_07468360(var22);
               double var6x = Recovered_26.centre(Recovered_26.this.target(var2x)).m_07468360(var22);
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

            if (var23 < 0 || centre(this.target(var23)).m_07468360(var9) > 20.25) {
               return null;
            }

            this.blatantBegun = true;
            break;
         }
      }

      for (int var25 : var10) {
         if (!this.done[var25]) {
            C_32594356 var26 = this.target(var25);
            if ((var3 || !(centre(var26).m_07468360(var9) > 30.25)) && (var3 || !this.keptForWayOut(var2, var25)) && (var3 || !this.openBelow(var25))) {
               int var14 = materialSlot(var2, (String)this.pattern[var25][0]);
               if (var14 >= 0) {
                  if (var2.m_41837471().m_39770760(new C_82690114(var26, var26.m_78204897(1, 1, 1)))) {
                     if (var3) {
                        return null;
                     }
                  } else {
                     C_88708284 var15 = var2.f_29439708.m_87969967(var14);
                     ArrayList var16 = new ArrayList();

                     for (C_28786548 var20 : C_28786548.values()) {
                        C_32594356 var21 = var26.m_39481470(var20.m_12506097());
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
                        C_24654288 var29 = trace(var1, var28.yaw, var28.pitch);
                        if (var29 != null && var29.f_92820457 == C_25850426.f_13890456 && var29.m_76126067().m_39481470(var29.f_72698539).equals(var26)) {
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
      Minecraft var1,
      List<Recovered_26.Candidate> var2,
      int var3,
      C_32594356 var4,
      C_32594356 var5,
      C_28786548 var6,
      int var7,
      C_94584382 var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      C_82690114 var14 = var1.f_26407825.m_77852500(var5).m_41958956().m_25332652(var1.f_26407825, var5);
      if (var14 == null) {
         var14 = new C_82690114(var5, var5.m_78204897(1, 1, 1));
      }

      for (double var15 = 0.1; var15 <= 0.9; var15 += 0.2) {
         for (double var17 = 0.1; var17 <= 0.9; var17 += 0.2) {
            double var19;
            double var21;
            double var23;
            if (var6.m_25426570() == C_08529626.f_23042298) {
               var19 = var14.f_87518512 + (var14.f_89130367 - var14.f_87518512) * var15;
               var23 = var14.f_85940458 + (var14.f_24562106 - var14.f_85940458) * var17;
               var21 = var6 == C_28786548.f_59813843 ? var14.f_98553650 - 0.001 : var14.f_80314167 + 0.001;
            } else if (var6.m_25426570() == C_08529626.f_96017453) {
               var19 = var14.f_87518512 + (var14.f_89130367 - var14.f_87518512) * var15;
               var21 = var14.f_80314167 + (var14.f_98553650 - var14.f_80314167) * var17;
               var23 = var6 == C_28786548.f_69435489 ? var14.f_24562106 - 0.001 : var14.f_85940458 + 0.001;
            } else {
               var23 = var14.f_85940458 + (var14.f_24562106 - var14.f_85940458) * var15;
               var21 = var14.f_80314167 + (var14.f_98553650 - var14.f_80314167) * var17;
               var19 = var6 == C_28786548.f_13837784 ? var14.f_89130367 - 0.001 : var14.f_87518512 + 0.001;
            }

            if (!(var8.m_07468360(new C_94584382(var19, var21, var23)) > 20.25)) {
               double var25 = var19 - var8.f_96140729;
               double var27 = var21 - var8.f_95060918;
               double var29 = var23 - var8.f_88390642;
               float var31 = wrap((float)Math.toDegrees(Math.atan2(var29, var25)) - 90.0F);
               float var32 = (float)Math.toDegrees(-Math.atan2(var27, Math.sqrt(var25 * var25 + var29 * var29)));
               if (AngleUtils.inFov(var13, var31, var32, var9, var10)) {
                  double var33 = Math.abs(delta(var11, var31)) + Math.abs(var32 - var12) + var3 * 0.05;
                  if (var3 == this.active) {
                     var33 -= 4.0;
                  }

                  if (var6 == C_28786548.f_59813843) {
                     var33 -= 0.25;
                  }

                  if (var1.f_26407825.m_77852500(var5).m_41958956() instanceof C_75957563) {
                     var33 += 1000.0;
                  }

                  float var35 = RotationManager.get().getSentYaw() + delta(RotationManager.get().getSentYaw(), var31);
                  var2.add(new Recovered_26.Candidate(var3, var4, var7, var35, var32, var33));
               }
            }
         }
      }
   }

   private boolean findBed(Minecraft var1) {
      C_32594356 var2 = new C_32594356(var1.f_28396371);

      for (int var3 = -8; var3 <= 8; var3++) {
         for (int var4 = -8; var4 <= 8; var4++) {
            for (int var5 = -8; var5 <= 8; var5++) {
               C_32594356[] var6 = bedParts(var1, var2.m_78204897(var3, var4, var5));
               if (var6 != null) {
                  C_32594356 var7 = var6[0];
                  C_32594356 var8 = var6[1];
                  C_94584382 var9 = var1.f_28396371.m_22446477();
                  boolean var10 = centre(var7).m_07468360(var9) <= centre(var8).m_07468360(var9);
                  C_32594356 var11 = var10 ? var7 : var8;
                  C_32594356 var12 = var10 ? var8 : var7;
                  this.origin = var11;
                  this.advance = C_28786548.m_49310800(var12.m_32364273() - var11.m_32364273(), 0.0F, var12.m_23514936() - var11.m_23514936());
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

   private static C_32594356[] bedParts(Minecraft var0, C_32594356 var1) {
      C_15815210 var2 = var0.f_26407825.m_77852500(var1);
      if (!(var2.m_41958956() instanceof C_75957563)) {
         return null;
      } else {
         C_28786548 var3 = (C_28786548)var2.m_55588988(C_75957563.f_68133861);
         C_32594356 var4 = var2.m_55588988(C_75957563.f_65057992) == C_68309369.f_03685706 ? var1 : var1.m_39481470(var3.m_12506097());
         C_15815210 var5 = var0.f_26407825.m_77852500(var4);
         if (var5.m_41958956() instanceof C_75957563 && var5.m_55588988(C_75957563.f_65057992) == C_68309369.f_03685706) {
            C_28786548 var6 = (C_28786548)var5.m_55588988(C_75957563.f_68133861);
            C_32594356 var7 = var4.m_39481470(var6);
            C_15815210 var8 = var0.f_26407825.m_77852500(var7);
            return var8.m_41958956() instanceof C_75957563 && var8.m_55588988(C_75957563.f_65057992) == C_68309369.f_16643053
               ? new C_32594356[]{var4, var7}
               : null;
         } else {
            return null;
         }
      }
   }

   private static C_28786548 rowOf(C_28786548 var0) {
      switch (var0) {
         case f_85894169:
            return C_28786548.f_22873477;
         case f_13837784:
            return C_28786548.f_85894169;
         case f_69435489:
            return C_28786548.f_13837784;
         case f_22873477:
            return C_28786548.f_69435489;
         default:
            return C_28786548.f_13837784;
      }
   }

   private int along(C_32594356 var1) {
      return (var1.m_32364273() - this.origin.m_32364273()) * this.advance.m_48689500()
         + (var1.m_23514936() - this.origin.m_23514936()) * this.advance.m_22521050();
   }

   private int across(C_32594356 var1) {
      return (var1.m_32364273() - this.origin.m_32364273()) * this.row.m_48689500() + (var1.m_23514936() - this.origin.m_23514936()) * this.row.m_22521050();
   }

   private boolean keptForWayOut(C_57778754 var1, int var2) {
      int var3 = (Integer)this.pattern[var2][2];
      int var4 = (Integer)this.pattern[var2][1];
      if (var3 >= 1 && var4 == 0) {
         C_32594356 var5 = new C_32594356(var1.f_78826675, var1.f_31030949, var1.f_97691941);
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

   private List<Integer> legitOrder(C_57778754 var1) {
      double var2 = (var1.f_78826675 - (this.origin.m_32364273() + 0.5)) * this.row.m_48689500()
         + (var1.f_97691941 - (this.origin.m_23514936() + 0.5)) * this.row.m_22521050();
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
      if (S.d("RBlB0Sva6ZM=", -1430525087).equals(var2)) {
         return innerRound(var0, "", var6);
      }

      ArrayList var7 = new ArrayList();
      if (!S.d("Y0Bi6WVu3gjE4xtsTp9v79TC", 401482529).equals(var2) && !S.d("gsSbgUWSoVk/bsdUg7V67FJuGP3Qiw6nJVY=", 607571710).equals(var2)) {
         for (int var8 = 0; var8 < var0.length; var8++) {
            if (!var1.equals(var0[var8][0])) {
               var7.add(var8);
            }
         }
      } else {
         var7.addAll(innerRound(var0, var1, var6));
      }

      if (S.d("UWrJoaOEQbCvj5ddpqydhTLM", -1038917688).equals(var2)) {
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
      C_32594356 var2 = this.target(var1).m_23145905();

      for (int var3 = 0; var3 < this.pattern.length; var3++) {
         if (!this.done[var3] && var3 != var1 && this.target(var3).equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private static C_94584382 centre(C_32594356 var0) {
      return new C_94584382(var0.m_32364273() + 0.5, var0.m_62825721() + 0.5, var0.m_23514936() + 0.5);
   }

   private C_32594356 target(int var1) {
      return this.spotOf(this.pattern[var1]);
   }

   private C_32594356 spotOf(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[3];
      return this.origin
         .m_78204897(this.advance.m_48689500() * var4 + this.row.m_48689500() * var2, var3, this.advance.m_22521050() * var4 + this.row.m_22521050() * var2);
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
      Conditions.message(S.d("8nfBEmaAALZ4zflrPAuq96xDPEkhbndm", 1438322950), var1);
   }

   private static boolean replaceable(Minecraft var0, C_32594356 var1) {
      return var0.f_26407825.m_77852500(var1).m_41958956().m_46234029(var0.f_26407825, var1);
   }

   private static boolean canPlace(Minecraft var0, C_88708284 var1, C_32594356 var2, C_28786548 var3) {
      return var1 != null
         && var1.m_23235460() instanceof C_71827890
         && ((C_71827890)var1.m_23235460()).m_65420170(var0.f_26407825, var2, var3, var0.f_28396371, var1);
   }

   private static int materialSlot(C_57778754 var0, String var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         C_88708284 var3 = var0.f_29439708.m_87969967(var2);
         if (var3 != null
            && var3.f_60602012 > 0
            && var3.m_23235460() instanceof C_71827890
            && matchesMaterial(((C_71827890)var3.m_23235460()).m_96251309(), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean matchesMaterial(C_81592558 var0, String var1) {
      if (S.d("J7eXoF5VMJw=", 1141807423).equals(var1)) {
         return var0 == C_53524147.f_06064716;
      } else if (S.d("G6+t8zYSxp/izxxm", -1614470598).equals(var1)) {
         return var0 == C_53524147.f_63873065 || var0 == C_53524147.f_20454299 || var0 == C_53524147.f_50366577;
      } else {
         return !S.d("UipVlQQ14nBq+FVCcmsB4P1dSnbl2gHEMxs=", 943336172).equals(var1)
            ? var0 == C_53524147.f_97447241
            : var0 == C_53524147.f_21511884 || var0 == C_53524147.f_75048302;
      }
   }

   private static C_24654288 trace(Minecraft var0, float var1, float var2) {
      float var3 = C_45510667.m_64246150(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = C_45510667.m_61414107(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0));
      float var6 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0));
      C_94584382 var7 = var0.f_28396371.m_53162711(1.0F);
      C_94584382 var8 = var7.m_88858529(var4 * var5 * 4.5, var6 * 4.5, var3 * var5 * 4.5);
      return var0.f_26407825.m_39818017(var7, var8, false, false, false);
   }

   private void releaseSneak() {
      if (this.sneaking) {
         Minecraft var1 = Minecraft.m_20213497();
         C_23708450.m_57566831(var1.f_58088711.f_89071996.m_31350030(), Keyboard.isKeyDown(var1.f_58088711.f_89071996.m_31350030()));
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
      return C_45510667.m_83449261(var1 - var0);
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.started
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && this.done != null) {
         int var3 = 0;

         for (boolean var7 : this.done) {
            if (var7) {
               var3++;
            }
         }

         ProgressBar.draw(
            var1.resolution,
            S.d("PyTPbnXCq0TmVKsKPC+r1eiond32lso4fNU=", 865398802) + var3 + S.d("3/4=", 2032269658) + this.done.length,
            (float)var3 / this.done.length
         );
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_32594356 var3 = this.shown;
      if (this.enabled.getBoolean() && var3 != null && var2.f_26407825 != null) {
         Theme.refresh();
         int var4 = Theme.accent();
         double var5 = var2.m_64046137().f_38088493;
         double var7 = var2.m_64046137().f_85335818;
         double var9 = var2.m_64046137().f_51446732;
         C_82690114 var11 = new C_82690114(
            var3.m_32364273() - var5,
            var3.m_62825721() - var7,
            var3.m_23514936() - var9,
            var3.m_32364273() + 1 - var5,
            var3.m_62825721() + 1 - var7,
            var3.m_23514936() + 1 - var9
         );
         C_37925375.m_55305366();
         C_37925375.m_52015173();
         C_37925375.m_04437956();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_21251773();
         C_37925375.m_94091499(false);
         C_37925375.m_64365553((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 0.9F);
         GL11.glLineWidth(1.5F);
         C_24384787.m_15065293(var11);
         GL11.glLineWidth(1.0F);
         C_37925375.m_94091499(true);
         C_37925375.m_62426402();
         C_37925375.m_72824863();
         C_37925375.m_33736929();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         C_37925375.m_23590488();
      }
   }

   private static final class Candidate {
      final int layer;
      final C_32594356 spot;
      final int slot;
      final float yaw;
      final float pitch;
      final double cost;

      Candidate(int var1, C_32594356 var2, int var3, float var4, float var5, double var6) {
         this.layer = var1;
         this.spot = var2;
         this.slot = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.cost = var6;
      }
   }
}
