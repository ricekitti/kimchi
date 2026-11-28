package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.RenderWorldOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.Theme;
import com.snowy.util.WorldDraw;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;

public final class t {
   public static final String CAT = S.d("j1P0sPY8QnHZCMIxhnTAaCMa", -838308826);
   private static final cq[] SIDES = new cq[]{cq.b, cq.c, cq.d, cq.f, cq.e};
   private static final long SCAN_INTERVAL = 350L;
   private static final long BUILD_INTERVAL = 50L;
   private static final int MAX_LAYERS = 6;
   private static t instance;
   private final Property enabled;
   private final Property gaps;
   private final Property bedOutline;
   private final Property bedFill;
   private final Property fillOpacity;
   private final Property obsidian;
   private final Property panel;
   private final Property allLayers;
   private final Property showCount;
   private final Property panelScale;
   private final Property panelOffset;
   private final Property panelBackground;
   private final Property onlyTools;
   private final Property themeColour;
   private final Property gapColour;
   private final Property bedColour;
   private final Property obsidianColour;
   private volatile List<cj> bedHeads = new ArrayList<>();
   private volatile List<t.Bed> beds = new ArrayList<>();
   private long lastScan;
   private long lastBuild;
   private final FloatBuffer modelview = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer projection = BufferUtils.createFloatBuffer(16);
   private final IntBuffer viewport = BufferUtils.createIntBuffer(16);
   private final FloatBuffer screen = BufferUtils.createFloatBuffer(4);
   private final float[] mv = new float[16];
   private List<t.Panel> panels = new ArrayList<>();
   private Object pass;
   private final Set<alz> iconFine = new HashSet<>();
   private final Set<alz> iconBroken = new HashSet<>();

   public t(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("0wNT5ROZyGpIz6uuTO0V1BZG", 267603076),
         S.d("FkW+k7ihRoxR6qYwIkc=", -1119662107),
         false,
         S.d("5Df+X7uqdhvpXdNxuRPoSyvVe+vuXKg/2Boh4suWQm9SOQhfcrv6IZ46J2Qp1eXdD5yhgcwUQyENQ0gnt+mNZix7byGB2udQMAFFCbeN+nAH5SDZiu2iP+UMtcY=", 2138005085)
      );
      this.gaps = var1.get(
         S.d("LwdwynPC4y/q1Awzel9n7SJK", -1583165626),
         S.d("4wUVPQMZB/w=", 2096992060),
         true,
         S.d("K/8W2T2B3E6L2ydByBzxTMLl7/JWjLfdb5gK8OYpO0W8C8MQirsLyHq8FTM+i3VLnAd2QIj6BXpWdR8spsth/Rhb0OxJdwCBEkmVr8hL3qc=", 1802866198)
      );
      this.bedOutline = var1.get(
         S.d("8Pi+c2RE5pHYa47USRXi5zdN", -438337384),
         S.d("0XLplHbXmoJDJyXGVb//zOJem3pw/A==", -1047965690),
         false,
         S.d("S/o/HnBLbBRk+hJLOa+ZyQuHM8meZMaJ1RCnL4o5vPMUwcW+TCIeCozQbXUP6zBxbMV9zhvf1uA=", -446776341)
      );
      this.bedFill = var1.get(
         S.d("r1zGuNWSSSeOOV1MBl0SDq3h", -1246343233),
         S.d("3MmVQs9PFnFsOEFiRs+Hrw==", -1840074913),
         false,
         S.d("UBfFVZUjjloQVNL/lF5IukKL/uF9lJzRSOIQYhqjy9zF3ZUx0oHpDxTPYpFHL0wix+Y=", -791768489)
      );
      this.fillOpacity = var1.get(
         S.d("2aAu7Mp4RrUtnM9JWALr07ub", 1405078315),
         S.d("6Om+EcvwpbD0iqwEkLCDwuJcXSj9Rwsp", -1947862713),
         20,
         S.d("s2aqVWl5kCKlOYwbW8goS4M0RJlN4S9LuLqJVP9PUUs2CA==", 351039101),
         0,
         100
      );
      this.obsidian = var1.get(
         S.d("sHXAk84bBnIig0sLGb6M+Jio", -1680790015),
         S.d("vR7ot/NGycqaYKHhGUxExg2SenAmhbBrTx2O8WlE", -2134694928),
         false,
         S.d("5Qug7cmfuysjhqbDtgDFlZiWfTsXdBifPWKgB+IeFCMu7kBeYEWArSEfGJVYAps5TafGHQDmZ/bzZxFo", 1778653840)
      );
      this.panel = var1.get(
         S.d("EBnYwmMxGhdDBTmKo85qiTmx", 971374805),
         S.d("2O/+cl3QR9KmxXVYm+xx6Stt4q3J0CVXVos=", 478385382),
         false,
         S.d("h9ubT31+jnpB6yBWHx+WIlIdZBLTCR1P2RlfoUqRHxS9854IpVVZ/L4YT/UQtXNGgOdNV+fiNcxN0cdtkGAlGvvDTo+Wfwrh9aCCzljfOmNvpQ==", 1990565852)
      );
      this.allLayers = var1.get(
         S.d("sLfZ1D1dJj0yF9XBHiKf+oor", -2095989052),
         S.d("USrWZMGclt8vxwZLhNEH0+kXOUg=", 541357787),
         false,
         S.d("tKvQCYvGgTNRubgsKjaMsSpMssnDBuAgykN0IAl8Ii0IjWFADlmE8ekAU5h1xTggGhDgwpb3+cd8/ejs0nvFCB1e5G2lzAmA9g+aVlwa", -1579388313)
      );
      this.showCount = var1.get(
         S.d("AY/Bp4HODiXPhfUl7e1pxIYx", -100990768),
         S.d("e50L7hmNh6sOaAm1sm3TEnUUK0g=", 1734505557),
         true,
         S.d("Hf9pjyUN33mVk/Z8/7J1g+d7Wwx/iA7P7zDQvmoet3AsSJEjAnVcUqjr4BAgtFvSZ+fgYUfsbK1QV+wn0VRbpw==", -1287868346)
      );
      this.panelScale = var1.get(
         S.d("DFbfGYmOy70ej/OYlhqo1HgR", 48438534),
         S.d("4ITXvfl/OaPmqfl/RcalWLiPFS1RVg==", 1866705862),
         1.0,
         S.d("Li/wAi5gRhj8qeLu9+zp2QH3vBB6Pg==", 1588023614),
         0.5,
         2.0
      );
      this.panelOffset = var1.get(
         S.d("zqXCR2YbXou9VjlqGWkDyyLF", -848739069),
         S.d("zoU1gYp5ZP9kiHsfPa2OwOlahD1HbyY4", 1692335691),
         0,
         S.d("hYx1/9Fuvs+Aryoioe+hlGw1Qj3905zPEBE45AO6lQjTEg7W0NprHojYDdMooKda4y4eck/7", 1386396893),
         -30,
         120
      );
      this.panelBackground = var1.get(
         S.d("UpL9lWj7Kz8JfDMIpzP8e/3t", -789612658),
         S.d("O4d+kM/CeZrwhH3ZTuNew0PYH8Cd9A0BbwQJqRuBsAo=", 113346924),
         true,
         S.d("IwdZkFAmRlfWnLTFyyHMbFfhk44OnZwseUY2G9N/O9l/nnlKZEVjR6ymBewSxvGS9IdUFh5mfE2Xw8gUOWmaYPLlRrbgUg==", -751102740)
      );
      this.onlyTools = var1.get(
         S.d("PsgQ5p1Iar/2uy2KCMY1242z", 2077804725),
         S.d("fE1lzvCBSfni26jZMfPsQ0H5CITuIzLGEmqJg2Tzufg=", -1819419098),
         false,
         S.d(
            "36QZ0aPWb7g9zRuZNISmJzGHhRfGdNBInOFiWDtY7orKPJ1Pb8LoH7ql12HVKTACJkGX7sdTDjUSsa/x0Nrmnoa5bpKXK5M4+uyI0vn5AJMPxrgfYN+w/b/inxYBpzTvkgmWcrMnMdcWbWTVLugwB2G3tuuKYiNYxkKOLdo4dC3W6s7gLbDxwg==",
            -243260999
         )
      );
      this.themeColour = var1.get(
         S.d("ltmEoHzMYvhjPu+Iq3sbqn34", -585304793),
         S.d("7xD93H/eQP/Hvmr7emFmL2w6SOMf3Pqa", -166142212),
         true,
         S.d("+R35kUrW1FUeoq7NWnoFejaUa/J6IpAd+weodGZT8fUiw7fRV9bppr/Xf/CmUG+9hwOVvvV8tIkZVQGYkyWab3TU9sthcIH+9wPqNDCv7CzSVw==", -410230336)
      );
      this.gapColour = var1.get(
         S.d("KSgUh4aYJbEiJ1kywJwVc5/r", -98903882),
         S.d("Ofvw8OrPHhN3QiICKnd4q538Rdg=", -1564415118),
         S.d("xD7u6wusRstnn0qauHQ=", -1634557367),
         S.d("aXL/4H1HCWzu+QP/tHPHx8Z+Hq+dSw==", -615488972)
      );
      this.bedColour = var1.get(
         S.d("ErgMxXrNWRwF34/W4/5U4ruw", -766202442),
         S.d("ekSxvV5hrwqQySq1BiMSyZfy0m0=", 430122327),
         S.d("icjiUmL9lIP4iUeM1mU=", -1897559768),
         S.d("kPhHs5x2J4hI4X+j9XFxe40PYE4luNcgIR0NTByl", -2137690122)
      );
      this.obsidianColour = var1.get(
         S.d("KypIuMBOwDQjx/05JMjl5Mjn", 311315911),
         S.d("lc4Egaddu4i45aj+hw1vrx1iLJdOxDK5cAD2+yXR", -594017128),
         S.d("IAFY00zHi37LL/L8apA=", 1868471413),
         S.d("9eKsMdjKrUSOlWELTs+dhIixwCiNElRl/MH5A6B+lkEvDUs4SB1N2A7I6WYvBtpX", -1222193693)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property gapsProp() {
      return this.gaps;
   }

   public Property bedOutlineProp() {
      return this.bedOutline;
   }

   public Property bedFillProp() {
      return this.bedFill;
   }

   public Property fillOpacityProp() {
      return this.fillOpacity;
   }

   public Property obsidianProp() {
      return this.obsidian;
   }

   public Property panelProp() {
      return this.panel;
   }

   public Property allLayersProp() {
      return this.allLayers;
   }

   public Property showCountProp() {
      return this.showCount;
   }

   public Property panelScaleProp() {
      return this.panelScale;
   }

   public Property panelOffsetProp() {
      return this.panelOffset;
   }

   public Property panelBackgroundProp() {
      return this.panelBackground;
   }

   public Property onlyToolsProp() {
      return this.onlyTools;
   }

   public static t get() {
      return instance;
   }

   private boolean panelShown() {
      if (!this.panel.getBoolean()) {
         return false;
      } else if (!this.onlyTools.getBoolean()) {
         return true;
      } else {
         bew var1 = ave.A().h;
         if (var1 != null && var1.bA() != null) {
            zw var2 = var1.bA().b();
            return var2 instanceof aag || var2 instanceof yl || var2 instanceof aap;
         } else {
            return false;
         }
      }
   }

   public Property themeColourProp() {
      return this.themeColour;
   }

   public Property gapColourProp() {
      return this.gapColour;
   }

   public Property bedColourProp() {
      return this.bedColour;
   }

   public Property obsidianColourProp() {
      return this.obsidianColour;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      this.pass = var1;
      this.panels = new ArrayList<>();
      if (this.enabled.getBoolean()) {
         ave var2 = ave.A();
         if (var2.f != null && var2.h != null) {
            long var3 = System.currentTimeMillis();
            if (var3 - this.lastScan >= 350L) {
               this.lastScan = var3;
               this.bedHeads = this.scanHeads(var2);
            }

            if (var3 - this.lastBuild >= 50L) {
               this.lastBuild = var3;
               boolean var5 = this.allLayers.getBoolean();
               ArrayList var6 = new ArrayList();

               for (cj var8 : this.bedHeads) {
                  t.Bed var9 = this.buildBed(var2, var8, var5);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               this.beds = var6;
            }

            List var12 = this.beds;
            if (!var12.isEmpty()) {
               double var13 = var2.af().h;
               double var14 = var2.af().i;
               double var10 = var2.af().j;
               if (this.gaps.getBoolean() || this.bedOutline.getBoolean() || this.bedFill.getBoolean() || this.obsidian.getBoolean()) {
                  this.drawOutlines(
                     var2,
                     var12,
                     var13,
                     var14,
                     var10,
                     this.gaps.getBoolean(),
                     this.bedOutline.getBoolean(),
                     this.bedFill.getBoolean(),
                     this.obsidian.getBoolean()
                  );
               }

               if (this.panelShown()) {
                  this.project(var2, var12, var13, var14, var10);
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderWorldOverlayEvent var1) {
      if (this.enabled.getBoolean() && this.panelShown()) {
         List var2 = this.panels;
         if (!var2.isEmpty()) {
            ave var3 = ave.A();

            for (t.Panel var5 : var2) {
               this.drawPanel(var3, var5);
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private void drawOutlines(ave var1, List<t.Bed> var2, double var3, double var5, double var7, boolean var9, boolean var10, boolean var11, boolean var12) {
      bfl.E();
      bfl.x();
      bfl.f();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.i();
      bfl.a(false);
      bfl.p();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glShadeModel(7425);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      int[] var13 = Theme.stops();
      int var14 = var13.length > 0 ? var13[0] | 0xFF000000 : -36904;
      int var15 = var13.length > 0 ? var13[var13.length - 1] | 0xFF000000 : -9447169;
      boolean var16 = this.themeColour.getBoolean();
      int var17 = colour(this.bedColour.getString(), -11688193);
      int var18 = var16 ? var14 : lighten(var17, 0.4F);
      int var19 = var16 ? var15 : var17;
      int var20 = colour(this.gapColour.getString(), -9958);
      int var21 = colour(this.obsidianColour.getString(), -6606593);
      int var22 = ns.a(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);

      for (t.Bed var24 : var2) {
         if (var10 || var11) {
            int var25 = Math.min(var24.head.n(), var24.foot.n());
            int var26 = Math.min(var24.head.p(), var24.foot.p());
            int var27 = Math.max(var24.head.n(), var24.foot.n());
            int var28 = Math.max(var24.head.p(), var24.foot.p());
            aug var29 = new aug(var25 - var3, var24.head.o() - var5, var26 - var7, var27 + 1 - var3, var24.head.o() + 0.5625 - var5, var28 + 1 - var7);
            if (var11) {
               gradientFill(var29, withAlpha(var18, var22), withAlpha(var19, Math.round(var22 * 0.55F)));
            }

            if (var10) {
               float var30 = widthScale(var29);
               outlineBox(var29, withAlpha(var18, 66), withAlpha(var19, 66), 5.0F * var30);
               outlineBox(var29, withAlpha(var18, 242), withAlpha(var19, 242), 1.6F * var30);
            }
         }

         if (var12) {
            for (cj var33 : var24.obsidian) {
               glowBox(cube(var33, var3, var5, var7), var21);
            }
         }

         if (var9) {
            for (cj var34 : var24.openGaps) {
               glowBox(cube(var34, var3, var5, var7), var20);
            }
         }
      }

      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      bfl.o();
      GL11.glLineWidth(1.0F);
      bfl.a(true);
      bfl.j();
      bfl.k();
      bfl.w();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
   }

   private static aug cube(cj var0, double var1, double var3, double var5) {
      return new aug(var0.n() - var1, var0.o() - var3, var0.p() - var5, var0.n() + 1 - var1, var0.o() + 1 - var3, var0.p() + 1 - var5);
   }

   private static void glowBox(aug var0, int var1) {
      int var2 = lighten(var1, 0.35F);
      float var3 = widthScale(var0);
      outlineBox(var0, withAlpha(var2, 58), withAlpha(var1, 58), 5.0F * var3);
      outlineBox(var0, withAlpha(var2, 242), withAlpha(var1, 242), 1.6F * var3);
   }

   private static float widthScale(aug var0) {
      double var1 = (var0.a + var0.d) / 2.0;
      double var3 = (var0.b + var0.e) / 2.0;
      double var5 = (var0.c + var0.f) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return ns.a((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   private static void outlineBox(aug var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      bfx var4 = bfx.a();
      bfd var5 = var4.c();
      var5.a(1, bms.f);
      edge(var5, var0.a, var0.b, var0.c, var0.d, var0.b, var0.c, var2, var2);
      edge(var5, var0.d, var0.b, var0.c, var0.d, var0.b, var0.f, var2, var2);
      edge(var5, var0.d, var0.b, var0.f, var0.a, var0.b, var0.f, var2, var2);
      edge(var5, var0.a, var0.b, var0.f, var0.a, var0.b, var0.c, var2, var2);
      edge(var5, var0.a, var0.e, var0.c, var0.d, var0.e, var0.c, var1, var1);
      edge(var5, var0.d, var0.e, var0.c, var0.d, var0.e, var0.f, var1, var1);
      edge(var5, var0.d, var0.e, var0.f, var0.a, var0.e, var0.f, var1, var1);
      edge(var5, var0.a, var0.e, var0.f, var0.a, var0.e, var0.c, var1, var1);
      edge(var5, var0.a, var0.b, var0.c, var0.a, var0.e, var0.c, var2, var1);
      edge(var5, var0.d, var0.b, var0.c, var0.d, var0.e, var0.c, var2, var1);
      edge(var5, var0.d, var0.b, var0.f, var0.d, var0.e, var0.f, var2, var1);
      edge(var5, var0.a, var0.b, var0.f, var0.a, var0.e, var0.f, var2, var1);
      var4.b();
   }

   private static void gradientFill(aug var0, int var1, int var2) {
      bfx var3 = bfx.a();
      bfd var4 = var3.c();
      var4.a(7, bms.f);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.d, var0.b, var0.f, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.d, var0.b, var0.f, var2);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.a, var0.b, var0.c, var2);
      col(var4, var0.a, var0.b, var0.f, var2);
      col(var4, var0.a, var0.e, var0.f, var1);
      col(var4, var0.a, var0.e, var0.c, var1);
      col(var4, var0.d, var0.b, var0.c, var2);
      col(var4, var0.d, var0.e, var0.c, var1);
      col(var4, var0.d, var0.e, var0.f, var1);
      col(var4, var0.d, var0.b, var0.f, var2);
      var3.b();
   }

   private static void edge(bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   private static void col(bfd var0, double var1, double var3, double var5, int var7) {
      var0.b(var1, var3, var5).b(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).d();
   }

   private static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | ns.a(var1, 0, 255) << 24;
   }

   private static int lighten(int var0, float var1) {
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      var2 = Math.round(var2 + (255 - var2) * var1);
      var3 = Math.round(var3 + (255 - var3) * var1);
      var4 = Math.round(var4 + (255 - var4) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private void project(ave var1, List<t.Bed> var2, double var3, double var5, double var7) {
      ((Buffer)this.modelview).clear();
      ((Buffer)this.projection).clear();
      ((Buffer)this.viewport).clear();
      WorldDraw.matricesInto(this.pass, this.modelview, this.projection, this.viewport);
      this.modelview.get(this.mv);
      ((Buffer)this.modelview).rewind();
      avr var9 = new avr(var1);
      int var10 = var9.e();
      int var11 = var9.b();
      ArrayList var12 = new ArrayList();

      for (t.Bed var14 : var2) {
         if (!var14.defence.isEmpty()) {
            float var15 = (float)((var14.head.n() + var14.foot.n()) / 2.0 + 0.5 - var3);
            float var16 = (float)(var14.head.o() + 1.15 - var5);
            float var17 = (float)((var14.head.p() + var14.foot.p()) / 2.0 + 0.5 - var7);
            double var18 = this.mv[2] * var15 + this.mv[6] * var16 + this.mv[10] * var17 + this.mv[14];
            if (!(var18 >= -0.1)) {
               ((Buffer)this.screen).clear();
               if (Project.gluProject(var15, var16, var17, this.modelview, this.projection, this.viewport, this.screen)) {
                  double var20 = Math.sqrt((double)var15 * var15 + (double)var16 * var16 + (double)var17 * var17);
                  float var22 = ns.a((float)(8.0 / Math.max(var20, 0.001)), 0.45F, 1.0F);
                  var12.add(new t.Panel(this.screen.get(0) / var10, var11 - this.screen.get(1) / var10, var22, var14));
               }
            }
         }
      }

      this.panels = var12;
   }

   private float[] drawPanel(ave var1, t.Panel var2) {
      int var3 = var2.bed.defence.size();
      byte var4 = 18;
      byte var5 = 4;
      int var6 = var3 * var4 + var5 * 2;
      int var7 = var4 + var5 * 2;
      float var8 = var2.scale * (float)this.panelScale.getDouble(1.0);
      int var9 = -var6 / 2;
      int var10 = -var7 - 6 - this.panelOffset.getInt(0);
      bfl.E();

      try {
         bfl.b(var2.x, var2.y, 0.0F);
         bfl.a(var8, var8, 1.0F);
         if (this.panelBackground.getBoolean()) {
            int[] var11 = Theme.stops();
            Draw.glow(var9, var10, var6, var7, 5.0F, 8.0F, 1879048192, null);
            Draw.round(var9, var10, var6, var7, 5.0F, Theme.window() & 16777215 | -436207616);
            Draw.roundGradient(var9, var10, var6, var7, 5.0F, var11, 24);
            Draw.roundVertical(var9, var10, var6, var7, 5.0F, 318767103, 16777215);
            Draw.roundOutline(var9, var10, var6, var7, 5.0F, 1.0F, 1023410175, var11);
         }

         bjh var22 = var1.ag();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.j();
         avc.c();
         int var12 = var9 + var5;
         int var13 = var10 + var5;
         ArrayList var14 = new ArrayList();

         for (Entry var16 : var2.bed.defence.entrySet()) {
            this.drawIcon(var22, (alz)var16.getKey(), var12, var13);
            var14.add(new int[]{var12, var13, (Integer)var16.getValue()});
            var12 += var4;
         }

         avc.a();
         bfl.i();
         if (this.showCount.getBoolean()) {
            avn var23 = var1.k;

            for (int[] var17 : var14) {
               String var18 = Integer.toString(var17[2]);
               var23.a(var18, var17[0] + 16 - var23.a(var18), var17[1] + 9, -1);
            }
         }
      } finally {
         bfl.F();
      }

      return new float[]{var2.x + var9 * var8, var2.y + var10 * var8, var2.x + (var9 + var6) * var8, var2.y + (var10 + var7) * var8};
   }

   private void drawIcon(bjh var1, alz var2, int var3, int var4) {
      if (!this.iconBroken.contains(var2)) {
         zx var5 = stackFor(var2);
         if (var5 == null || var5.b() == null) {
            this.iconBroken.add(var2);
         } else if (this.iconFine.contains(var2)) {
            var1.a(var5, var3, var4);
         } else {
            int var6 = GL11.glGetInteger(2979);

            try {
               var1.a(var5, var3, var4);
               this.iconFine.add(var2);
            } catch (Throwable var9) {
               this.iconBroken.add(var2);

               for (int var8 = GL11.glGetInteger(2979); var8 > var6; var8--) {
                  bfl.F();
               }
            }
         }
      }
   }

   public float[] drawPreviewPanel(ave var1, float var2, float var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(afi.L.Q(), 14);
      var4.put(afi.bH.Q(), 5);
      var4.put(afi.Z.Q(), 2);
      t.Bed var5 = new t.Bed(cj.a, cj.a, Collections.emptyList(), Collections.emptyList(), var4);
      return this.drawPanel(var1, new t.Panel(var2, var3, 1.0F, var5));
   }

   public void drawSampleBox() {
      if (this.bedFill.getBoolean() || this.bedOutline.getBoolean()) {
         bfl.x();
         bfl.f();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.i();
         bfl.a(false);
         bfl.p();
         GL11.glShadeModel(7425);
         GL11.glEnable(2848);
         int[] var1 = Theme.stops();
         boolean var2 = this.themeColour.getBoolean();
         int var3 = colour(this.bedColour.getString(), -11688193);
         int var4 = var2 ? (var1.length > 0 ? var1[0] | 0xFF000000 : -36904) : lighten(var3, 0.4F);
         int var5 = var2 ? (var1.length > 0 ? var1[var1.length - 1] | 0xFF000000 : -9447169) : var3;
         int var6 = ns.a(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);
         aug var7 = new aug(0.0, 0.0, 0.0, 2.0, 0.5625, 1.0);
         if (this.bedFill.getBoolean()) {
            gradientFill(var7, withAlpha(var4, var6), withAlpha(var5, Math.round(var6 * 0.55F)));
         }

         if (this.bedOutline.getBoolean()) {
            outlineBox(var7, withAlpha(var4, 66), withAlpha(var5, 66), 5.0F);
            outlineBox(var7, withAlpha(var4, 242), withAlpha(var5, 242), 1.6F);
         }

         GL11.glDisable(2848);
         GL11.glShadeModel(7424);
         GL11.glLineWidth(1.0F);
         bfl.o();
         bfl.a(true);
         bfl.j();
         bfl.w();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static alz asItem(alz var0) {
      afh var1 = var0.c();

      try {
         return var1.a(var1.a(var0));
      } catch (Exception var3) {
         return var0;
      }
   }

   private static zx stackFor(alz var0) {
      afh var1 = var0.c();

      try {
         return new zx(var1, 1, var1.a(var0));
      } catch (Exception var3) {
         return new zx(var1);
      }
   }

   private static int colour(String var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0, 230);
      return var2 == null ? var1 : var2;
   }

   private List<cj> scanHeads(ave var1) {
      ArrayList var2 = new ArrayList();
      bew var3 = var1.h;
      int var4 = ns.c(var3.s) >> 4;
      int var5 = ns.c(var3.u) >> 4;
      int var6 = var1.t.c;
      int var7 = afh.a(afi.C);

      for (int var8 = var4 - var6; var8 <= var4 + var6; var8++) {
         for (int var9 = var5 - var6; var9 <= var5 + var6; var9++) {
            amy var10 = var1.f.a(var8, var9);
            if (var10 != null && var10.o()) {
               int var11 = var8 << 4;
               int var12 = var9 << 4;

               for (amz var16 : var10.h()) {
                  if (var16 != null && !var16.a()) {
                     int var17 = var16.d();
                     char[] var18 = var16.g();

                     for (int var19 = 0; var19 < var18.length; var19++) {
                        char var20 = var18[var19];
                        if (var20 >> 4 == var7 && (var20 & '\b') != 0) {
                           var2.add(new cj(var11 + (var19 & 15), var17 + (var19 >> 8), var12 + (var19 >> 4 & 15)));
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private t.Bed buildBed(ave var1, cj var2, boolean var3) {
      alz var4 = var1.f.p(var2);
      if (var4.c() instanceof afg && var4.b(afg.a) == afg.a.a) {
         cq var5 = (cq)var4.b(afg.O);
         cj var6 = var2.a(var5.d());
         return new t.Bed(var2, var6, openGaps(var1, var2, var6), obsidianIn(var1, var2, var6), defence(var1, var2, var6, var3));
      } else {
         return null;
      }
   }

   private static List<cj> openGaps(ave var0, cj var1, cj var2) {
      ArrayList var3 = new ArrayList();
      boolean var4 = false;

      for (cj var6 : wall(var1, var2)) {
         if (covered(var0, var6)) {
            var4 = true;
         } else {
            var3.add(var6);
         }
      }

      return var4 ? var3 : new ArrayList<>();
   }

   private static List<cj> obsidianIn(ave var0, cj var1, cj var2) {
      ArrayList var3 = new ArrayList();

      for (cj var5 : wall(var1, var2)) {
         if (var0.f.p(var5).c() == afi.Z) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static List<cj> wall(cj var0, cj var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (cj var6 : new cj[]{var0, var1}) {
         for (cq var10 : SIDES) {
            cj var11 = var6.a(var10);
            if (!var11.equals(var0) && !var11.equals(var1)) {
               var2.add(var11);
            }
         }
      }

      return new ArrayList<>(var2);
   }

   private static Map<alz, Integer> defence(ave var0, cj var1, cj var2, boolean var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      final HashMap var5 = new HashMap();
      LinkedHashSet var6 = new LinkedHashSet();
      int var7 = var3 ? 6 : 1;

      for (cj var11 : new cj[]{var1, var2}) {
         for (cq var15 : SIDES) {
            cj var16 = var11.a(var15);

            for (int var17 = 0; var17 < var7 && !var16.equals(var1) && !var16.equals(var2); var17++) {
               alz var18 = var0.f.p(var16);
               if (!solid(var18)) {
                  break;
               }

               if (var6.add(var16)) {
                  alz var19 = asItem(var18);
                  Integer var20 = (Integer)var4.get(var19);
                  var4.put(var19, var20 == null ? 1 : var20 + 1);
                  Integer var21 = (Integer)var5.get(var19);
                  if (var21 == null || var17 < var21) {
                     var5.put(var19, var17);
                  }
               }

               var16 = var16.a(var15);
            }
         }
      }

      ArrayList var22 = new ArrayList(var4.entrySet());
      Collections.sort(var22, new Comparator<Entry<alz, Integer>>() {
         public int compare(Entry<alz, Integer> var1, Entry<alz, Integer> var2x) {
            return Integer.compare((Integer)var5.get(var1.getKey()), (Integer)var5.get(var2x.getKey()));
         }
      });
      LinkedHashMap var23 = new LinkedHashMap();

      for (Entry var25 : var22) {
         var23.put(var25.getKey(), var25.getValue());
      }

      return var23;
   }

   private static boolean covered(ave var0, cj var1) {
      return solid(var0.f.p(var1)) || var0.f.p(var1).c() instanceof afg;
   }

   private static boolean solid(alz var0) {
      afh var1 = var0.c();
      return var1.t() != arm.a && var1.t().c() && !(var1 instanceof afg);
   }

   private static final class Bed {
      final cj head;
      final cj foot;
      final List<cj> openGaps;
      final List<cj> obsidian;
      final Map<alz, Integer> defence;

      Bed(cj var1, cj var2, List<cj> var3, List<cj> var4, Map<alz, Integer> var5) {
         this.head = var1;
         this.foot = var2;
         this.openGaps = var3;
         this.obsidian = var4;
         this.defence = var5;
      }
   }

   private static final class Panel {
      final float x;
      final float y;
      final float scale;
      final t.Bed bed;

      Panel(float var1, float var2, float var3, t.Bed var4) {
         this.x = var1;
         this.y = var2;
         this.scale = var3;
         this.bed = var4;
      }
   }
}
