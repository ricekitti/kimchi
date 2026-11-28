package com.snowy.gui;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.util.Gradient;
import com.snowy.util.font.SmoothFont;
import com.snowy.z.Recovered_3w;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.lwjgl.input.Keyboard;

public final class ModuleHud {
   public static final String CAT_ARRAYLIST = S.d("G6+4TTn1VdTy1YGe+uSnXoyI", 946100650);
   public static final String CAT_SHOWN = S.d("803W+98fW7tTXa1nxDM5EB4SFiRg5XQuOhOcNZo1Q42nIA==", 96478067);
   public static final String CAT_NOTIFICATIONS = S.d("rDWJc4STjlHDde3kOkZ1Fk/VuZdymOD+VwY=", -1198410344);
   public static final String ARRAYLIST = S.d("afNuAVH1jgzMXc1mcmbqDEg+", -429962010);
   public static final String NOTIFICATIONS = S.d("+h2HvDWmVrb1aKyvZ7hoYaD20OxWEWZXxXc=", -428572379);
   public static volatile boolean injectWelcomePending;
   private static final int LINE = 11;
   private static final float SLIDE = 0.2F;
   private static final int NOTICE_W = 120;
   private static final int NOTICE_H = 26;
   private static final int SIMPLE_W = 80;
   private static final int SIMPLE_H = 14;
   private static final int NOTICE_GAP = 4;
   private static final int MAX_NOTICES = 5;
   private static final List<String> SAMPLE = Arrays.asList(
      S.d("kI877LEogy7b9mDlzRylGmdPfTx5bQ==", 770454238), S.d("Js13RDOTREH6AZiHPUaJTw==", 489150681), S.d("/Yh23+n4b6PX6erPmseXew==", 323685229)
   );
   private final Configuration configuration;
   private final Property listEnabled;
   private final Property listColour;
   private final Property listCustomColours;
   private final Property listRounded;
   private final Property listRounding;
   private final Property listStyle;
   private final Property listSuffix;
   private final Property listSpeed;
   private final Property listScale;
   private final Property listBgOpacity;
   private final Property listSpacing;
   private final Property listGlow;
   private final Property lowercase;
   private final Property listX;
   private final Property listY;
   private final Property noticesEnabled;
   private final Property noticesDuration;
   private final Property noticesStyle;
   private final Property noticesBackground;
   private final Property noticesScale;
   private final Property toggleChat;
   private final Property noticesFollowList;
   private final Property noticesX;
   private final Property noticesY;
   private final Map<String, Property> shown = new HashMap<>();
   private final Map<String, Boolean> lastState = new HashMap<>();
   private final Map<String, Float> slid = new LinkedHashMap<>();
   private final List<ModuleHud.Notice> notices = new ArrayList<>();
   private long lastFrame;
   private boolean quiet;
   private final Property chatPrefix;
   private static final Set<String> NO_MODE = new HashSet<>(
      Arrays.asList(
         S.d("6+biBH88SZq62OvPyDA=", 746667340), S.d("oP7cbcCJMOgPayL+xOId71F3V8lJNw==", 2076418702), S.d("Exp//YDzjDYanwukyzM0SwUt04o=", 1181026894)
      )
   );
   private float noticeEdgeL;
   private float noticeEdgeR;
   private final Map<String, String> suffixMemo = new HashMap<>();
   private final Map<String, Integer> widthMemo = new HashMap<>();
   private final List<String> listNames = new ArrayList<>();
   private final Map<String, Boolean> slideWanted = new HashMap<>();
   final HudMovable LIST = new HudMovable() {
      @Override
      public double hudX() {
         return ModuleHud.this.listX.getDouble(1.0);
      }

      @Override
      public double hudY() {
         return ModuleHud.this.listY.getDouble(0.0);
      }

      @Override
      public void setHud(double var1, double var3) {
         ModuleHud.this.listX.set(var1);
         ModuleHud.this.listY.set(var3);
      }

      @Override
      public int[] previewSize(avn var1) {
         int[] var2 = ModuleHud.this.listSize(var1, ModuleHud.this.previewNames(var1));
         float var3 = ModuleHud.this.listScale();
         return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
      }

      @Override
      public int[] placeBox(int var1, int var2, int var3, int var4) {
         double var5 = HudElement.clamp(this.hudX());
         double var7 = HudElement.clamp(this.hudY());
         int var9 = (int)Math.round(var5 * var1);
         int var10 = (int)Math.round(var7 * var2);
         int var11 = var5 > 0.5 ? var9 - var3 : var9;
         int var12 = var7 > 0.5 ? var10 - var4 : var10;
         return new int[]{Math.max(0, Math.min(var1 - var3, var11)), Math.max(0, Math.min(var2 - var4, var12))};
      }

      @Override
      public void moveBox(int var1, int var2, int var3, int var4, int var5, int var6) {
         boolean var7 = var1 + var3 / 2.0 > var5 / 2.0;
         boolean var8 = var2 + var4 / 2.0 > var6 / 2.0;
         this.setHud(
            HudElement.clamp((double)(var7 ? var1 + var3 : var1) / Math.max(1, var5)),
            HudElement.clamp((double)(var8 ? var2 + var4 : var2) / Math.max(1, var6))
         );
      }

      @Override
      public void drawPreview(avn var1, int var2, int var3) {
         ave var4 = ave.A();
         avr var5 = new avr(var4);
         Theme.apply(Snowy.instance.getGuiConfig());
         ModuleHud.this.drawList(var1, var5.a(), var5.b(), ModuleHud.this.previewNames(var1), null, var2, var3);
      }
   };
   final HudMovable NOTICES = new HudMovable() {
      @Override
      public double hudX() {
         return ModuleHud.this.noticesX.getDouble(1.0);
      }

      @Override
      public double hudY() {
         return ModuleHud.this.noticesY.getDouble(0.85);
      }

      @Override
      public void setHud(double var1, double var3) {
         ModuleHud.this.noticesX.set(var1);
         ModuleHud.this.noticesY.set(var3);
      }

      @Override
      public int[] previewSize(avn var1) {
         float var2 = ModuleHud.this.noticesScale();
         return new int[]{Math.round(ModuleHud.this.noticeW() * var2), Math.round(ModuleHud.this.noticeH() * var2)};
      }

      @Override
      public void drawPreview(avn var1, int var2, int var3) {
         Theme.apply(Snowy.instance.getGuiConfig());
         int var4 = new avr(ave.A()).a();
         float var5 = ModuleHud.this.noticesScale();
         bfl.E();
         bfl.b(var2, var3, 0.0F);
         bfl.a(var5, var5, 1.0F);
         ModuleHud.this.noticeEdgeL = -var2 / var5;
         ModuleHud.this.noticeEdgeR = (var4 - var2) / var5;
         ModuleHud.this.drawNotice(var1, var4, new ModuleHud.Notice(S.d("Uc/rLpNDcRgZisZDDb8fKw==", 105392417), true), 0, 0.0F, this.hudX() > 0.5, 1.0F, 0.6F);
         bfl.F();
      }
   };

   public void pushCard(String var1, String var2, boolean var3) {
      if (this.noticesEnabled.getBoolean()) {
         this.notices.add(new ModuleHud.Notice(var1, var3, var2));

         while (this.notices.size() > 5) {
            this.notices.remove(0);
         }
      }
   }

   private void showInjectWelcome() {
      int var1 = Snowy.instance.getBinds().clickGui().getInt();
      String var2 = var1 == 0 ? null : Keyboard.getKeyName(var1);
      String var3 = var2 == null
         ? S.d("Us6UfIk35xeGF+c/y/LTuYlJwCtgWb88B6Wmm6O0j/z5yw==", 1268177271)
         : S.d("lrRZbox9vAbx+bRCm95BynIpMEiFMx1j", 1108020680) + var2 + S.d("ee4=", 1889036297);
      this.notices.add(new ModuleHud.Notice(S.d("8apVwQgsWOkJvN/7yHTQmHRPSKIsqe3+nbMyxgrA", 1094285265), true, var3));

      while (this.notices.size() > 5) {
         this.notices.remove(0);
      }
   }

   public void quietly() {
      this.quiet = true;
   }

   public void configLoaded(String var1) {
      this.quiet = true;
      this.pushCard(S.d("SasyDDkU2cOguxxGUMu1vY4Q0qOSSKocgMk=", 1674947746), var1 == null ? "" : var1, true);
   }

   public ModuleHud(Configuration var1) {
      this.configuration = var1;
      this.listEnabled = var1.get(
         S.d("fYIECgv7WbGrE6pUEwi1vDIl", 1506370017),
         S.d("OWTxDk9ZUk3fKFaBfzo=", 782602788),
         true,
         S.d("ApDm+PJXtDnuca3bZhkPU5Uko2Ste4YWf4FYOjqzLVOb2HJ2x2jf+UXBu1uooUQ1FqNstg==", 1589678502)
      );
      this.listColour = var1.get(
         S.d("DvjZ7R+2zTZRFjzDKOmFvM3f", -553569362),
         S.d("OglbfbHImkDo4a0j", -1057156614),
         S.d("22K/Bt+dt2AEZyp5WQk=", 1779653160),
         S.d(
            "AABR9D4jUV3XwdVAyeAAbt3FJR8qkMMSD5CdhyMJYfGytVM/8FWeIZfhDcx4rEC+tYIJ3gaAV/52zmuZD/XKoPx+l7pTFj4tZ4LQLq8bPlK0l2wz7QLsdqhKeYo/QwmoKV2oJuTYXpDynKXHOFvPvvwrTI8MpbIQqqj+JKjLY/a4v/pN7ONfx1Y6o7+gutERLMNl0vZgW3y/PU4pzCy2qbBiF56ZqJ3YrWzgEEd5N4EoRAlV5zAGOCEeb/6tmzneMDuOE893+Wm+q6mXMH5f+NvTLSr8vd1dQdsrtDXiixk+SpeF7Lr3E5LHsQw4gXPEvLe1OesL6LqwUgfDCwF6+D9vybYhKw==",
            -493840101
         ),
         new String[]{
            S.d("JjB2rEek28bPxt0RkKY=", 1960210119),
            S.d("xCezjbcZ1tUjdA==", 518484702),
            S.d("azCtmofhGZbPVg==", -91086410),
            S.d("sf6A3SJ3imnsKrBi", -210713866)
         }
      );
      this.listCustomColours = var1.get(
         S.d("aEAgEJH3fF9aCfZcUdXT3Bqd", 1904426046),
         S.d("fObMwZFwNBjtfrqknloqOUyabDQUhhUAQmn3Bw==", -1281071470),
         new String[]{S.d("I1gVDZ1IcCXFMnn9rl4=", -69031893), S.d("WRPj4eoNmODBxbwunCw=", -1836547637), S.d("4IiUWso3AYRYQNCsKfs=", -898813373)},
         S.d(
            "g6A+rTYd7ckT5SVS6pbadF94Dqf4XDLsmpBpawRXzYdWA7ZzSPeLYgktDBchMtNMzb/ywd3Xp+fNYrdiR+wKULUb2TJbinpjZGeB45At/WAWJevgMgj5Qrv+TAYHhlo3fI27MjK23oCzBvP4SNIqxq3PoGQ8HVcmNXNYL6gVDE7x7Obw0lSl4niz",
            -1859441461
         )
      );
      var1.getCategory(S.d("ISIPDMptAsIgqBXLlFS2XtK04iU6c6qcF/4fHsFDqlHIug==", -1855519743)).remove(S.d("voeKbbtycwafTSy59zGpSYtMb+F+rgBe", -1067872882));
      var1.getCategory(S.d("10bx5IyGFLQt+kp07mQk4qBW+ns2jbZUrrQ7mSm7K2JF/g==", -739913484)).remove(S.d("S3oF6/6HhE3T6I6WbJ+WM7x/i9B7yw==", 1906788004));
      var1.getCategory(S.d("fSj6doP9z8Mtsc8yA5lHe5DgOj2pDfRX+MzwUTtWPMkqRg==", 142560885)).remove(S.d("aSpJqnZ4+psXYFF9fkI=", -744861590));

      for (String var5 : new String[]{S.d("0jj0p6c8OG6mAt4hNzsZfu3a4l0=", -1520349034), S.d("FPDBxvLV4dRZ9qF0", -1093705333)}) {
         if (var1.hasCategory(var5)) {
            var1.removeCategory(var1.getCategory(var5));
         }
      }

      Property var6 = var1.getCategory(S.d("iKNyYuXpAaJAW3Ai+J/LbhVp", 1083368810)).remove(S.d("Byh5a6QhmUJJ5onYmHmneZG2lsM=", -1937126192));
      Property var7 = var1.getCategory(S.d("mpMGdx1IBDxnMCGd7dFydaVS", 659918881)).remove(S.d("PyDeBudZBuLaiXL6eclhz7qRWibSmPxdV3OUDS3FhuYNBPiI", 499875196));
      this.listRounded = var1.get(
         S.d("G0KVza7wp87k6lETK9xFOfK/", 1381066637),
         S.d("oiKGa64mhN6IMvhJMcI=", 1465077970),
         var7 != null && var7.getBoolean(false),
         S.d("0+8YQ+6WY1hvyu3orlae5YZsRmNuBPGCqmD25xK1gYM=", 339404801)
      );
      this.listRounding = var1.get(
         S.d("AWwQlPwZCa1yeaAlkxC8TNe/", -560283022),
         S.d("J3D/agxZUODofsULozhYuw==", -624636232),
         55,
         S.d("SAdbClypTiWwZrr60yFikfCewRmNSv0i2+1t5iS/2cOVI6NRph0NNtchiWd18+mIlVelj4v632hmKdoAPpg1zPEuAh/PR8k0+gwFbw==", -1834382672),
         0,
         100
      );
      this.listStyle = var1.get(
         S.d("ZSNDRHzYydbAK6ruahqHfsbR", -1384061669),
         S.d("l1UiVpshI8Kosw==", -939738855),
         S.d("j55g65zvnDlQGg==", -1266660197),
         S.d(
            "S5cPzNbgqFAPW+FKrTB1f/CQNDUeAcNG7wndhyZSjWOs2fRjgle8XBJuhj14wolAKWQgi8phpNFL54ZCPluqvwDpz+RUY7L936KE/uXC8s/4ics/MeCl8MfMBoVeddFSDu3mcfWFu9OMojgYn4hOSgrexWC6AEtkQEQWLci/VXn96ZRV9twt4Br6qT+z891mA3UfJE/d7goJW82Va83wfRFd3VGXRJCYwAiAIMH9u0hTwJogeZ8DPmePoLU7AH8DCKRCmbHfj88tLR0pImGNq5RCIM+RkS4AKbdnc1iYtla7zDguwOLnxWwoMbouTJZ6g1dpZoS1vlG+ip8x2Gtntl9S6C7zn5ki",
            572904115
         ),
         new String[]{
            S.d("6gguEQvJDYqG8Q==", -1847250931), S.d("UDnGVDLW4g8=", -1729570105), S.d("ufKcirLFe2wimQ==", -808596071), S.d("zRv4f1eN6Z0Fxw==", -1083064775)
         }
      );
      if (var6 != null && !var6.getBoolean(true) && S.d("ODLvWEq+RKuIjw==", -1799674694).equals(this.listStyle.getString())) {
         this.listStyle.set(S.d("UfwS7iw7C50=", 702196909));
      }

      this.listSuffix = var1.get(
         S.d("1nrEsEVI+EcHOX/669cR4BNh", -327793169),
         S.d("4/EhhRqhTDDad1AZlTNWLyw1", 1594773521),
         true,
         S.d("aBeUeCSckMIFsIepg8EBtwGHvVUzkf+WqrgitxbKZg8EwX1ikwuB2YWZ0GmSzjyQa4m17ifvwMoIpzQFB5iwDebkv5uIm/i8w+I=", 26664453)
      );
      this.listSpeed = var1.get(
         S.d("lvM2z59NfXqw10RkoH698S1s", -1175987639),
         S.d("K0R9c8oOryue5tUqrpN/uBoz5bU=", 1121922331),
         100,
         S.d("oVDnUF0ac32ZIhahUIUzF8qidjrk4Prgi6q7eYVDLYvhfRv5BxCyVOPpw9MrvFmLip2PKKs5UCz0xZZZ", 653089288),
         10,
         400
      );
      this.listScale = var1.get(
         S.d("8dVVqs5vFfcdLp5BZFl9V5Ri", -1246316069),
         S.d("xwGMnZQ3bTsIyA==", -1191640289),
         100,
         S.d("fW4GOEQFtXX0CIFdizVY+LayOB01UeoGd5dlDA==", 1626983291),
         50,
         250
      );
      this.listBgOpacity = var1.get(
         S.d("h5aCYg1188PyFUl/byiSVf39", 1262937027),
         S.d("jxxO9gYhToNElCf78di7ghWXqL3uPH0QvrSB/N1zJG3GAzHj", -2068670089),
         100,
         S.d("+32JE4zZGgQytscPKR/qHN4u/JeDHq2ZILaPEI+W0wVLpp4WrO8QqEPnT+Poz92ydx5WYWDzEAFlDwo8qt/y8sJ/qooh2HI3x3WNUKRV", 1356148647),
         0,
         100
      );
      this.listSpacing = var1.get(
         S.d("pd1ui0VNO5fPQLeueE81lprD", 942095923),
         S.d("V8VMAApZdueZ7pYZDNr3htqK3LIQatXV", 576563919),
         0,
         S.d("FjE5zdJGempo/75cQf8kDJanaYpFil6Uzt/HKVaY6S7IgJXdFkXNIugvZNfCT3zNGSeOzC5XzTm/YOXG", -1733795360),
         0,
         10
      );
      this.listGlow = var1.get(
         S.d("10ncTGiatydYs2QG3lZ+oWpK", 1161503112),
         S.d("kOXlXCLtL6M=", 1308513620),
         true,
         S.d(
            "wFJTpvTBoeYKL2upqnxQzcK++d8m8cVyne8Css2HBw8+eJhKmPdRajcRH8YQFkJG6dgR+sGdEx7EJXmtYiEFYaNWkyTPnp9CXmYfHB16F8M+foq1Elcg4ukhxNFJU7mgTM8=", -1350365194
         )
      );
      this.lowercase = var1.get(
         S.d("oq8nj3uaOceQy07xm8+80zp/", -879656778),
         S.d("fjSTiz31l3MO21I6axGapO16", 792916743),
         false,
         S.d(
            "YUjntoC5R61Kv2CLx1LH7UrIuiFOANaZbaey5RjDypJZwp///RRpWKUTOU9Mww/AfqUY1PpFDOxSbkusghWC7f3AS6UvqDYYkvFNCyN9VYNF9kzkH6dG0SUKKz1+QdLIo3SYZ5NM+to=",
            1359917113
         )
      );
      double[] var8 = corner(var1.getCategory(S.d("OC1FlUUfXQo5sEPDg+6hAbV5", 702285268)).remove(S.d("WZXtZn7nwtCDvpcyii04MA==", 1072003375)), 1.0, 0.0, 1.0);
      this.listX = var1.get(
         S.d("B0/jJgFa5ncif893jHUDsYuD", -51004999),
         S.d("JFOcRHanYIkQY7WaAc5Tt9UOluTvwJ4PspBZKg==", -1097941964),
         var8[0],
         S.d("QXsbhoY4BRygMdD+h5vxkBsxA7afRyjWGLue0TzALXzetixU9YTwkusaZwRigkB1DMyQ5jDVdgCx9PLQuX0gYnE0q2njjQ/1pf0Fsw==", -781331287),
         0.0,
         1.0
      );
      this.listY = var1.get(
         S.d("c6JT4wQIrGsbRITDdp7uRVP/", -295060133),
         S.d("GWT++FPFBanWTWA7aHPM0FGgubk3u/xxajdpNg==", 1387274368),
         var8[1],
         S.d("TEALWh6EyYL44IsHgKnU8Rcek7wAhYZarkr5gS2LQ9xNBtkjk+KM8iIV5Gr+CCTMfCxkidJtW8VceoE1YpB614setpCk/nud", 1956149610),
         0.0,
         1.0
      );
      this.listX.global = true;
      this.listY.global = true;
      this.noticesEnabled = var1.get(
         S.d("1XM9Gq33rXkHFhHOyJPh2nI+m6KYet/Q6qk=", 101893999),
         S.d("LlDolcuDqYTJCvLjs0U=", 642733999),
         true,
         S.d("EqmxI3qLphMW5b4jvz7XCzLrnXKiDDCkSrhw8LGzKa9C4wQUtHxYT+EVzWysyd/h8LhJNq8FnJvAFdOocN4yBLsw", 2076191924)
      );
      this.noticesStyle = var1.get(
         S.d("b2PD5TDqr99CotxrlvkjSofCgjQxB2D87pw=", -931976709),
         S.d("wFUeZy43RNyGXA==", -1520167377),
         S.d("SKJQHZDfPKffUmY4", -1883035456),
         S.d(
            "JS2QQiSuJXZCNJNScyXUhZ5fN//3/8UzWSBTSLz/fW0kBh99483nwUPQj6MTA7khpf4+TRJaBMkFbziEC9neOh1Dtu6ztmMoCTuKDwvFFZCPaTEfc2D0+O8w/CbtIIUD8bO7Ryzk1q4R14eZgHYfwh4n6Lg4ucxfxD0d4yCgpKqWbMQSyNp9N5bBri4=",
            33399455
         ),
         new String[]{S.d("060wjhh+UGCUGC0I", 799428453), S.d("VustQt7YuYg=", 1739039120)}
      );
      this.noticesBackground = var1.get(
         S.d("Q4rMWh0/wlQRTi+2dLcKpfkANr3iWmR6Sy0=", -1742881458),
         S.d("lhNYHabjUQrCk6AOJJN60WFKBvg=", 2082454831),
         true,
         S.d("hrU3NuB+TRR04afDbuJkmfvb058effGbnpXmZ5OROFbaGoUlAVlSenTCt4pkf1s7jQC6zg3Dvvrryw==", -1888183767)
      );
      this.noticesScale = var1.get(
         S.d("gmWwFpfzcCeJ7x3yRoQUlKZcTfzuzeIkzLE=", 1302680496),
         S.d("/je5YJQ8KB3Ltw==", 103547012),
         100,
         S.d("wE4FXW5aQggxU+YQr0LG2QarAcAGk1/JneSXxAjpKNNEOS9b0xygg8bNsfE=", 1334455526),
         50,
         250
      );
      this.noticesDuration = var1.get(
         S.d("qCah+8eQRQugNj8xuCL7LPSIQhtkMEjgPOY=", -1893486673),
         S.d("JLAehK6ryoeM97meoZjEsOat4Rw9nu9opC0/bimzxrZBrBZr", 1261517366),
         2.0,
         S.d("4TYgJzk0XZ/44sRUEW04SBkBIsTHechvaa4UcLpxxhizHEGs9yfHvgOSgryYxxOb35lRGp73dv7Ctdnl", 215633533),
         0.5,
         6.0
      );
      this.noticesFollowList = var1.get(
         S.d("1nR8YB791tF6oXAhiVjvTOtaKZLGi3fCpzI=", -545877483),
         S.d("d1rfiL5a04m3J1U3SfUkAuthTITKZEY87Ub2HW+8rqOlFgFPs9ND4YjUXrXlJKBzeEKHe1PkvNoA+i9Q+k5boQUt+ms=", -1335891354),
         true,
         S.d("aEHYAt9986wHbmA/VCdIMjAKgavQjSoUns+OQHTZ2E2iO4G8/O9Z9NNCXCiMgwh7Ls45fXemmvkz532OrvtEDVdJ05DySM9FSyL6bxr1fgzSKZ2IF8YjoAr2tYutAA==", -1586188889)
      );
      double[] var9 = corner(
         var1.getCategory(S.d("SutrDWCcVpQ4lgOMrkdHMGfI5OCk9KwmWVw=", -1893750006)).remove(S.d("MmfhjQ4ZYQtFnAuRarLxkA==", 1073669704)), 1.0, 0.85, 0.85
      );
      this.noticesX = var1.get(
         S.d("kSHxy1hbW8QNctqNquwZ84ZabbwSUzhZNTc=", -1269204945),
         S.d("8Mi/Dzeghxi0sfErEEsVPZcUtWxn3ckZE4GCmw==", -774759943),
         var9[0],
         S.d("BiwRu6Ucrhb8PLCLVWx9V2IFIkjAv3VbDpBEj6KGDaBb3lWFJbC1xlB+i6lR3apAbJxs74kgYQK3QU0pwOIFvucZWaFz6GiphF46zg==", 1906254002),
         0.0,
         1.0
      );
      this.noticesY = var1.get(
         S.d("YIfmYqLo1T27TxzBFqP6P52PafGibGU4miQ=", 48269572),
         S.d("F0gmbqSV59rjoGqbDyQcLVJ1Qfcg0br20hJByw==", -701859077),
         var9[1],
         S.d("1IYOj5dIjMIHuvtAwxX42ROTGTuoRUeR2IfYhucqiZbmV9f8qyYkfxllHMBWJZRd7Byn7HL7Q/vP8qeiElP8t0ATP0Z8b27B", -1947976603),
         0.0,
         1.0
      );
      this.noticesX.global = true;
      this.noticesY.global = true;
      this.chatPrefix = var1.get(
         S.d("nuQB2NIuI1tnNaeWEuT940+R5WwyX5VrWoY=", 424774649),
         S.d("W9wXBkytw5/uHal63JtTsy37GAjjcQ==", 219603887),
         S.d("FOGyXcVGHIk=", 1777078194),
         S.d(
            "qmkoXXF4cWbiaXLVcN1t5ZyGIyQuV/+vyX5xMFQhz3vMKcXq2L6dMkv0wb/+uUsHfp6y/W7OfdBsYvXjS4tthgeJow2W9Z8oGS6zboI/DNC6VMt9PLs/SfoWfIiZmT60CA3F5z0Rzp88POGgdY546JKCd1lGw+hYtkWQVMt4N3qJptW6MJhX3QKIn6odLNt9ArNEGIP+yxeGTKCjAlUR3RhlCSgvC7oW",
            1607658113
         ),
         new String[]{S.d("c8KFYFBeL24=", 1659524837), S.d("3l8ZfEmM/1s/9g==", -1024993073), S.d("ehYd0RdYVbI=", 1708810070)}
      );
      chatPrefix = this.chatPrefix;
      this.toggleChat = var1.get(
         S.d("mnFytpoObfZtEIpnriSEnP5fNVFrSaE+8wI=", -1891322227),
         S.d("VaLC5OUI02jxOaDdV7gpO8vDip6NCw==", 147712189),
         true,
         S.d(
            "DgNLu623Yq7o6aq6FuObYdYeD9O1WDVN/eL/gLpwMtFRG5hYSegi1chL2mlpoI3gfsvTEZ92ukk4AUuZx+540FDWU8YYUhKIp/PQu/ZpnBFH0MCfZiWn9Bo23LU1NhkFAYOnvqgRok/rULTMrCL2WpVEqsRCQg==",
            -622103945
         )
      );
      toggleChat = this.toggleChat;
   }

   public Property chatPrefixProp() {
      return this.chatPrefix;
   }

   private static double[] corner(Property var0, double var1, double var3, double var5) {
      if (var0 == null) {
         return new double[]{var1, var3};
      }

      String var7 = var0.getString();
      return new double[]{var7.endsWith(S.d("HPX5Vlq7tTg=", -1908007320)) ? 0.0 : 1.0, var7.startsWith(S.d("hLg5kNASpjHDMENs", -472513268)) ? var5 : 0.0};
   }

   public Property listEnabledProp() {
      return this.listEnabled;
   }

   public Property noticesEnabledProp() {
      return this.noticesEnabled;
   }

   Property listColourProp() {
      return this.listColour;
   }

   Property listCustomColoursProp() {
      return this.listCustomColours;
   }

   Property listRoundedProp() {
      return this.listRounded;
   }

   Property listRoundingProp() {
      return this.listRounding;
   }

   Property listStyleProp() {
      return this.listStyle;
   }

   Property listSuffixProp() {
      return this.listSuffix;
   }

   Property listScaleProp() {
      return this.listScale;
   }

   Property listBgOpacityProp() {
      return this.listBgOpacity;
   }

   private int listBgAlpha(int var1) {
      return Math.round(var1 * Math.max(0, Math.min(100, this.listBgOpacity.getInt(100))) / 100.0F);
   }

   Property listSpacingProp() {
      return this.listSpacing;
   }

   Property listGlowProp() {
      return this.listGlow;
   }

   private int line() {
      return 11 + Math.max(0, Math.min(10, this.listSpacing.getInt(0)));
   }

   private float listScale() {
      return Math.max(0.5F, Math.min(2.5F, this.listScale.getInt(100) / 100.0F));
   }

   Property listSpeedProp() {
      return this.listSpeed;
   }

   private String suffix(String var1) {
      if (this.suffixMemo.containsKey(var1)) {
         return this.suffixMemo.get(var1);
      }

      String var2 = this.suffixUncached(var1);
      this.suffixMemo.put(var1, var2);
      return var2;
   }

   private String suffixUncached(String var1) {
      if (this.listSuffix.getBoolean() && !NO_MODE.contains(var1)) {
         Snowy var2 = Snowy.instance;
         if (var2 != null && S.d("izcJBd9FbHe091PXzcbSbO9W", 764988947).equals(var1)) {
            return speedText(var2.getFastMine().speedProp().getDouble(1.5));
         }

         if (var2 != null && S.d("8eikDzObl4Xn2r/9pReNE86lHwOM/jBM", 591102973).equals(var1)) {
            return var2.getAutoClicker().cpsProp().getInt(10) + S.d("w+yjU3EC6wg=", 1611931274);
         }

         if (var2 != null && S.d("r0AGigrFMKcIG6glRZWrjJNs", -1619826794).equals(var1)) {
            return var2.getBedNuker().modeProp().getString().toLowerCase(Locale.ENGLISH);
         }

         for (Mod var4 : Mods.all()) {
            if (var4.name.equals(var1) && var4.suffix() != null) {
               return var4.suffix();
            }
         }

         for (Tab.Module var11 : ClickGui.switchableModules()) {
            if (var11.name.equals(var1)) {
               for (Tab.Section var6 : var11.sections) {
                  for (Setting var8 : var6.settings) {
                     if (var8 instanceof Setting.Mode) {
                        String var9 = ((Setting.Mode)var8).value();
                        if (S.d("/t3BN4nzrCuJV311", 1940053253).equals(var1) && S.d("WgSKNEFtX4m69sNb9+LZpd1K7feIBppZ", -1114688784).equals(var9)) {
                           return S.d("8L6J2lI3zgs=", 1047647845);
                        }

                        return var9;
                     }
                  }
               }

               return null;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static String speedText(double var0) {
      String var2 = var0 == Math.floor(var0) ? String.valueOf((int)var0) : String.valueOf(var0);
      return var2 + S.d("mjo=", 578703596);
   }

   private int labelWidth(avn var1, String var2) {
      Integer var3 = this.widthMemo.get(var2);
      if (var3 != null) {
         return var3;
      }

      String var4 = this.suffix(var2);
      String var5 = this.display(var2);
      String var6 = this.display(var4);
      int var7 = var1.a(var6 == null ? var5 : var5 + S.d("tf0=", 249158078) + var6);
      this.widthMemo.put(var2, var7);
      return var7;
   }

   private String display(String var1) {
      return var1 != null && this.lowercase.getBoolean() ? var1.toLowerCase(Locale.ROOT) : var1;
   }

   Property lowercaseProp() {
      return this.lowercase;
   }

   Property noticesDurationProp() {
      return this.noticesDuration;
   }

   Property noticesStyleProp() {
      return this.noticesStyle;
   }

   Property noticesBackgroundProp() {
      return this.noticesBackground;
   }

   Property noticesScaleProp() {
      return this.noticesScale;
   }

   Property toggleChatProp() {
      return this.toggleChat;
   }

   private float noticesScale() {
      return Math.max(0.5F, Math.min(2.5F, this.noticesScale.getInt(100) / 100.0F));
   }

   private boolean simpleNotices() {
      return !S.d("5BdkR7Q+WUM=", 1255250760).equals(this.noticesStyle.getString());
   }

   private int noticeW() {
      return this.simpleNotices() ? 80 : 120;
   }

   private int noticeH() {
      return this.simpleNotices() ? 14 : 26;
   }

   Property noticesFollowListProp() {
      return this.noticesFollowList;
   }

   Property shownProp(String var1) {
      Property var2 = this.shown.get(var1);
      if (var2 == null) {
         boolean var3 = !S.d("GaL7mo7mjRs0+GzABnz86ksj", -781188148).equals(var1)
            && !S.d("+ZTj5wZMJlDMUS1cs1Z4+BViuXibhwxAE+4=", -763333044).equals(var1)
            && !Arrays.asList(
                  S.d("kpUAuHdhvgE=", -1174184125),
                  S.d("PcUGyT/tq4+s6BZZATqWLnKY8PJYWg==", 469893855),
                  S.d("8yyluK0D42SA8Ve03UbYWA==", 1252183073),
                  S.d("lTj4GdfC", -1012698617)
               )
               .contains(var1);
         var2 = this.configuration
            .get(
               S.d("xPvVi4lnNYZodsnrqb1Fegn3vqgL0OUqmifnWe/0xzGubw==", -1825697684),
               var1,
               var3,
               S.d("gEEhpiTPNYbhEw==", 1746882592)
                  + var1
                  + S.d("pi6CxnAaoN6/6VehMS9BJpj6F3KoiAeo/tOrSBgfW1U0zKsiDoWTFjWCO1RPgFLFnqgYMWDlOEB78J9t+vM0VA==", 1828257527)
            );
         this.shown.put(var1, var2);
      }

      return var2;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (injectWelcomePending && ave.A().h != null) {
            injectWelcomePending = false;
            this.showInjectWelcome();
         }

         for (Tab.Module var3 : ClickGui.switchableModules()) {
            boolean var4;
            try {
               var4 = var3.getter.get();
            } catch (Throwable var7) {
               continue;
            }

            Boolean var5 = this.lastState.put(var3.name, var4);
            boolean var6 = this.noticesFollowList.getBoolean() && !this.shownProp(var3.name).getBoolean();
            if (var5 != null
               && var5 != var4
               && this.noticesEnabled.getBoolean()
               && !this.quiet
               && !S.d("ed6txaoFW2CZzH2kXbcD5s7JsRxr8bc5B9U=", 476543824).equals(var3.name)
               && !var6) {
               this.notices.add(new ModuleHud.Notice(var3.name, var4));

               while (this.notices.size() > 5) {
                  this.notices.remove(0);
               }
            }
         }

         this.quiet = false;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && var2.h != null && !var2.t.aC && !(var2.m instanceof HudEditor)) {
         long var3 = System.nanoTime();
         float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
         this.lastFrame = var3;
         Theme.apply(Snowy.instance.getGuiConfig());
         avr var6 = var1.resolution;
         if (this.listEnabled.getBoolean()) {
            this.slide(var5);
            avn var7 = Snowy.instance.getGuiConfig().listFont();
            List var8 = this.listNames;
            var8.clear();
            var8.addAll(this.slid.keySet());
            this.drawList(var7, var6.a(), var6.b(), this.sorted(var7, var8), this.slid, -1, -1);
         } else {
            this.slid.clear();
         }

         if (!this.noticesEnabled.getBoolean() && this.notices.isEmpty()) {
            this.notices.clear();
         } else {
            this.drawNotices(Snowy.instance.getGuiConfig().noticeFont(), var6.a(), var6.b(), var3);
         }
      }
   }

   private void slide(float var1) {
      Map var2 = this.slideWanted;
      var2.clear();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         Boolean var5 = this.lastState.get(var4.name);
         var2.put(var4.name, var5 != null && var5 && this.shownProp(var4.name).getBoolean());
      }

      for (Entry var9 : var2.entrySet()) {
         if ((Boolean)var9.getValue() && !this.slid.containsKey(var9.getKey())) {
            this.slid.put((String)var9.getKey(), 0.0F);
         }
      }

      Iterator var8 = this.slid.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var10 = (Entry)var8.next();
         boolean var11 = Boolean.TRUE.equals(var2.get(var10.getKey()));
         float var6 = (Float)var10.getValue() + (var11 ? var1 : -var1) / 0.2F;
         if (var6 <= 0.0F && !var11) {
            var8.remove();
         } else {
            var10.setValue(Math.max(0.0F, Math.min(1.0F, var6)));
         }
      }
   }

   private List<String> sorted(final avn var1, List<String> var2) {
      this.suffixMemo.clear();
      this.widthMemo.clear();
      Collections.sort(var2, new Comparator<String>() {
         public int compare(String var1x, String var2x) {
            int var3 = ModuleHud.this.labelWidth(var1, var2x) - ModuleHud.this.labelWidth(var1, var1x);
            return var3 != 0 ? var3 : var1x.compareTo(var2x);
         }
      });
      return var2;
   }

   private int[] listSize(avn var1, List<String> var2) {
      int var3 = 0;

      for (String var5 : var2) {
         var3 = Math.max(var3, this.labelWidth(var1, var5) + 6);
      }

      return new int[]{var3, var2.size() * this.line()};
   }

   private void drawList(avn var1, int var2, int var3, List<String> var4, Map<String, Float> var5, int var6, int var7) {
      if (!var4.isEmpty()) {
         float var8 = this.listScale();
         int var9 = this.listSize(var1, var4)[0];
         float var10 = 0.0F;

         for (String var12 : var4) {
            var10 += this.line() * ease(var5 == null ? 1.0F : (Float)var5.get(var12));
         }

         int[] var43 = var6 >= 0 ? new int[]{var6, var7} : this.LIST.placeBox(var2, var3, Math.round(var9 * var8), Math.round(var10 * var8));
         bfl.E();
         bfl.b(var43[0], var43[1], 0.0F);
         bfl.a(var8, var8, 1.0F);
         float var44 = -var43[0] / var8;
         float var13 = (var2 - var43[0]) / var8;
         boolean var14 = this.listX.getDouble(1.0) > 0.5;
         boolean var15 = this.listY.getDouble(0.0) > 0.5;
         String var16 = this.listStyle.getString();
         boolean var17 = S.d("M5tq9rV2+I2Ojw==", 152458543).equals(var16);
         boolean var18 = S.d("IUrcBtIDOB4=", 1422374909).equals(var16);
         boolean var19 = S.d("LoHvQ3cYDba0XQ==", -1544397063).equals(var16);
         boolean var20 = var17;
         boolean var21 = Snowy.instance.getGuiConfig().glow() && this.listGlow.getBoolean();
         int var22 = this.line();
         float var23 = (var22 - 7) / 2.0F;
         SmoothFont var24 = var1 instanceof SmoothFont ? (SmoothFont)var1 : null;
         long var25 = Math.round(System.currentTimeMillis() * (this.listSpeed.getInt(100) / 100.0));
         float[] var27 = new float[var4.size()];
         int[] var28 = new int[var4.size()];
         float var29 = var15 ? var10 - this.line() : 0.0F;

         for (int var30 = 0; var30 < var4.size(); var30++) {
            String var31 = (String)var4.get(var30);
            float var32 = ease(var5 == null ? 1.0F : (Float)var5.get(var31));
            String var33 = this.suffix(var31);
            int var34 = this.labelWidth(var1, var31) + 6;
            var31 = this.display(var31);
            var33 = this.display(var33);
            int var35 = var14 ? var9 - var34 : 0;
            float var36 = var14 ? var13 - var35 : var44 - var34 - var35;
            float var37 = var35 + var36 * (1.0F - var32);
            float var38 = var29;
            int var39 = this.colour(var30, var25);
            var27[var30] = var38;
            var28[var30] = !S.d("HyPKmVnrnLxQxw==", -1486010539).equals(this.listColour.getString()) || !var17 && !var18 ? var39 : Theme.listEdge(var30, var25);
            float var40 = this.listRounded.getBoolean() ? this.listRounding.getInt(55) / 100.0F * (this.line() / 2.0F) : 0.0F;
            if (var20) {
               if (this.listBgAlpha(154) > 0) {
                  if (var21) {
                     int var41 = this.listBgAlpha(154) << 24;
                     int var42 = this.listBgAlpha(80) << 24;
                     Draw.roundHorizontal(var37, var38, var34, this.line(), var40, var14 ? var42 : var41, var14 ? var41 : var42);
                  } else {
                     Draw.round(var37, var38, var34, this.line(), var40, this.listBgAlpha(144) << 24);
                  }
               }
            } else if (var19 && this.listBgAlpha(85) > 0) {
               Draw.round(var37, var38, var34, this.line(), var40, this.listBgAlpha(85) << 24);
            }

            if (var21 && var24 != null) {
               var24.drawGlow(var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               if (var33 != null) {
                  var24.drawGlow(var33, var37 + 3.0F + var1.a(var31 + S.d("OJ4=", 616769572)), var38 + var23, 1157627903);
               }

               var24.a(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  var24.a(var33, var37 + 3.0F + var1.a(var31 + S.d("Tu4=", 475060006)), var38 + var23, -855310, false);
               }
            } else if (var21) {
               Draw.textGlow(var1, var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               var1.a(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  float var60 = var37 + 3.0F + var1.a(var31 + S.d("DQs=", 913773833));
                  Draw.textGlow(var1, var33, var60, var38 + var23, 1157627903);
                  var1.a(var33, var60, var38 + var23, -855310, false);
               }
            } else {
               var1.a(var31, var37 + 3.0F, var38 + var23, var39);
               if (var33 != null) {
                  var1.a(var33, var37 + 3.0F + var1.a(var31 + S.d("DKw=", 1741973395)), var38 + var23, -855310);
               }
            }

            var29 += (var15 ? -this.line() : this.line()) * var32;
         }

         if (var17 || var18) {
            int var45 = var4.size();
            Integer[] var47 = new Integer[var45];

            for (int var48 = 0; var48 < var45; var48++) {
               var47[var48] = var48;
            }

            final float[] var49 = var27;
            Arrays.sort(var47, new Comparator<Integer>() {
               public int compare(Integer var1, Integer var2x) {
                  return Float.compare(var49[var1], var49[var2x]);
               }
            });
            float var51 = var14 ? var9 - 1.5F : 0.0F;
            float var52 = var27[var47[0]];
            float var53 = var27[var47[var45 - 1]] + this.line();
            int[] var54 = new int[var45];

            for (int var55 = 0; var55 < var45; var55++) {
               var54[var55] = var28[var47[var55]] | 0xFF000000;
            }

            if (var21) {
               Draw.glow(var51, var52, 1.5F, var53 - var52, 0.75F, 5.0F, -1862270977, var45 > 1 ? var54 : new int[]{var54[0], var54[0]});
            }

            for (int var56 = 0; var56 < var45; var56++) {
               int var57 = var47[var56];
               int var58 = var28[var57] | 0xFF000000;
               int var59 = var56 + 1 < var45 ? var28[var47[var56 + 1]] | 0xFF000000 : var58;
               float var61 = var56 == 0 ? var52 : var27[var57];
               float var62 = var56 + 1 < var45 ? var27[var47[var56 + 1]] : var53;
               Draw.roundVertical(var51, var61, 1.5F, Math.max(0.0F, var62 - var61), 0.0F, var58, var59);
            }
         }

         bfl.F();
      }
   }

   private int colour(int var1, long var2) {
      String var4 = this.listColour.getString();
      if (S.d("Q+e2xE9+Qwkjvw==", 1273215044).equals(var4)) {
         return -1;
      }

      if (S.d("h7IHHA2/J6HSvw==", 128690807).equals(var4)) {
         return Theme.listText(var1, var2);
      }

      if (S.d("r1HQR/A1M6kvTMY8", 554742187).equals(var4)) {
         return this.customColour(var1, var2);
      }

      float var5 = ((float)(var2 % 6000L) / 6000.0F + var1 * 0.04F) % 1.0F;
      return Color.HSBtoRGB(var5, 0.55F, 1.0F) | 0xFF000000;
   }

   private int customColour(int var1, long var2) {
      String[] var4 = this.listCustomColours.getStringList();
      int[] var5 = new int[var4.length];
      int var6 = 0;

      for (String var10 : var4) {
         Integer var11 = Recovered_3w.parseColour(var10, 255);
         if (var11 != null) {
            var5[var6++] = var11;
         }
      }

      if (var6 == 0) {
         return -1;
      }

      if (var6 == 1) {
         return var5[0] | 0xFF000000;
      }

      float var12 = ((float)(var2 % 6000L) / 6000.0F + var1 * 0.04F) % 1.0F;
      float var13 = var12 * var6;
      int var14 = (int)var13 % var6;
      return mix(var5[var14], var5[(var14 + 1) % var6], var13 - (int)var13);
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      return 0xFF000000
         | Math.round(var3 + (var6 - var3) * var2) << 16
         | Math.round(var4 + (var7 - var4) * var2) << 8
         | Math.round(var5 + (var8 - var5) * var2);
   }

   private List<String> previewNames(avn var1) {
      ArrayList var2 = new ArrayList();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         if (Boolean.TRUE.equals(this.lastState.get(var4.name)) && this.shownProp(var4.name).getBoolean()) {
            var2.add(var4.name);
         }
      }

      return this.sorted(var1, var2.isEmpty() ? new ArrayList<>(SAMPLE) : var2);
   }

   private void drawNotices(avn var1, int var2, int var3, long var4) {
      float var6 = (float)this.noticesDuration.getDouble(2.0);
      float var7 = this.noticesScale();
      int[] var8 = HudElement.place(this.NOTICES, var2, var3, Math.round(this.noticeW() * var7), Math.round(this.noticeH() * var7));
      boolean var9 = this.noticesX.getDouble(1.0) > 0.5;
      boolean var10 = this.noticesY.getDouble(0.85) > 0.5;
      bfl.E();
      bfl.b(var8[0], var8[1], 0.0F);
      bfl.a(var7, var7, 1.0F);
      this.noticeEdgeL = -var8[0] / var7;
      this.noticeEdgeR = (var2 - var8[0]) / var7;
      float var11 = 0.0F;

      for (int var12 = this.notices.size() - 1; var12 >= 0; var12--) {
         ModuleHud.Notice var13 = this.notices.get(var12);
         float var14 = (float)(var4 - var13.born) / 1.0E9F;
         if (var14 > var6 + 0.2F) {
            this.notices.remove(var12);
         } else {
            float var15 = var14 < 0.2F ? ease(var14 / 0.2F) : (var14 > var6 ? 1.0F - ease((var14 - var6) / 0.2F) : 1.0F);
            this.drawNotice(var1, var2, var13, 0, var11, var9, var15, Math.max(0.0F, 1.0F - var14 / var6));
            var11 += (var10 ? -(this.noticeH() + 4) : this.noticeH() + 4) * var15;
         }
      }

      bfl.F();
   }

   private void drawNotice(avn var1, int var2, ModuleHud.Notice var3, int var4, float var5, boolean var6, float var7, float var8) {
      if (this.simpleNotices()) {
         this.drawSimpleNotice(var1, var2, var3, var4, var5, var6, var7);
      } else {
         String var9 = this.display(var3.name);
         boolean var10 = var3.on;
         String var11 = this.display(
            var3.customSub != null ? var3.customSub : (var10 ? S.d("4DvN2ZXBhD0WlJtlNZA=", -1158629018) : S.d("uuGqZM0pt9VXNdeVacXcsQ==", -776019212))
         );
         int var12 = Math.max(120, Math.max(var1.a(var9), var1.a(var11)) + 34);
         int var13 = var6 ? var4 + 120 - var12 : var4;
         float var14 = var6 ? this.noticeEdgeR - var13 : this.noticeEdgeL - (var13 + var12);
         int var15 = Math.round(var13 + var14 * (1.0F - var7));
         int var16 = Math.round(var5);
         int var17 = var10 ? -11141249 : -41121;
         if (Snowy.instance.getGuiConfig().glow()) {
            this.drawGlowNotice(var1, var9, var11, var10, var17, var15, var16, var12, var6, var8);
         } else {
            if (this.noticesBackground.getBoolean()) {
               avp.a(var15, var16, var15 + var12, var16 + 26, Theme.WINDOW);
            }

            avp.a(var6 ? var15 : var15 + var12 - 2, var16, var6 ? var15 + 2 : var15 + var12, var16 + 26, var17);
            var1.a(var9, var15 + 8, var16 + 4, Theme.TEXT);
            var1.a(var11, var15 + 8, var16 + 14, var17);
            float var18 = Math.max(0.0F, Math.min(1.0F, var8));
            Gradient.rect(
               var15 + 2, var16 + 26 - 1, var15 + 2 + Math.round((var12 - 4) * var18), var16 + 26, var15, var16, var15 + var12, var16 + 26, Theme.stops(), 255
            );
            if (this.noticesBackground.getBoolean()) {
               Gradient.rect(var15, var16, var15 + var12, var16 + 26, Theme.stops(), 24);
            }
         }
      }
   }

   private void drawGlowNotice(avn var1, String var2, String var3, boolean var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      int[] var11 = Theme.stops();
      byte var12 = 26;
      if (this.noticesBackground.getBoolean()) {
         Draw.glow(var6, var7, var8, var12, 5.0F, 8.0F, 1879048192, null);
         Draw.round(var6, var7, var8, var12, 5.0F, Theme.WINDOW & 16777215 | -436207616);
         Draw.roundGradient(var6, var7, var8, var12, 5.0F, var11, 24);
         Draw.roundVertical(var6, var7, var8, var12, 5.0F, 318767103, 16777215);
         Draw.roundOutline(var6, var7, var8, var12, 5.0F, 1.0F, 1023410175, var11);
      }

      float var13 = var9 ? var6 + 4 : var6 + var8 - 6;
      Draw.round(var13, var7 + 5, 2.0F, var12 - 10, 1.0F, var5);
      int var14 = var9 ? var6 + 11 : var6 + 8;
      var1.a(var2, var14, var7 + 4, Theme.TEXT);
      var1.a(var3, var14, var7 + 14, var5);
      float var15 = Math.max(0.0F, Math.min(1.0F, var10));
      if (var15 > 0.0F) {
         float var16 = (var8 - 16) * var15;
         Draw.roundGradient(var6 + 8, var7 + var12 - 3.5F, var16, 1.5F, 0.75F, var11, 255, var6 + 8, var7, var6 + var8 - 8, var7 + var12);
      }
   }

   private void drawSimpleNotice(avn var1, int var2, ModuleHud.Notice var3, int var4, float var5, boolean var6, float var7) {
      String var8 = this.display(var3.name);
      boolean var9 = var3.on;
      String var10 = this.display(var3.customSub != null ? var3.customSub : (var9 ? S.d("XtjzJw==", 1068178097) : S.d("lLI+z47P", 1952932004)));
      int var11 = var9 ? -11141291 : -43691;
      int var12 = var1.a(var8 + S.d("y5k=", -483476769) + var10);
      int var13 = Math.max(80, var12 + 10);
      int var14 = var6 ? var4 + 80 - var13 : var4;
      float var15 = var6 ? this.noticeEdgeR - var14 : this.noticeEdgeL - (var14 + var13);
      int var16 = Math.round(var14 + var15 * (1.0F - var7));
      int var17 = Math.round(var5);
      if (this.noticesBackground.getBoolean()) {
         if (Snowy.instance.getGuiConfig().glow()) {
            Draw.glow(var16, var17, var13, 14.0F, 3.0F, 5.0F, 1879048192, null);
            Draw.round(var16, var17, var13, 14.0F, 3.0F, -1610612736);
            Draw.roundVertical(var16, var17, var13, 14.0F, 3.0F, 318767103, 16777215);
            float var18 = var6 ? var16 + var13 - 2 : var16;
            Draw.round(var18, var17, 2.0F, 14.0F, 1.0F, var11);
         } else {
            avp.a(var16, var17, var16 + var13, var17 + 14, -1879048192);
            avp.a(var6 ? var16 + var13 - 2 : var16, var17, var6 ? var16 + var13 : var16 + 2, var17 + 14, var11);
         }
      }

      int var19 = var6 ? var16 + var13 - 5 - var12 : var16 + 5;
      var1.a(var8 + S.d("Npo=", 1242679874), var19, var17 + 3, -1);
      var1.a(var10, var19 + var1.a(var8 + S.d("pA4=", -1887760532)), var17 + 3, var11);
   }

   private static float ease(float var0) {
      float var1 = 1.0F - Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - var1 * var1 * var1;
   }

   private static final class Notice {
      final String name;
      final boolean on;
      final String customSub;
      final long born = System.nanoTime();

      Notice(String var1, boolean var2) {
         this(var1, var2, null);
      }

      Notice(String var1, boolean var2, String var3) {
         this.name = var1;
         this.on = var2;
         this.customSub = var3;
      }
   }
}
