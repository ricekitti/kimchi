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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_14917579;
import net.minecraft.unmapped.C_14999373;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_17309128;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_56057114;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_84615110;
import net.minecraft.unmapped.C_85721786;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_75957563.C_68309369;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;

public final class s {
   public static final String CAT = S.d("mBk+EeJ00+1NuKlyXApvfTEc", 1372592915);
   private static final C_28786548[] SIDES = new C_28786548[]{
      C_28786548.f_59813843, C_28786548.f_85894169, C_28786548.f_69435489, C_28786548.f_13837784, C_28786548.f_22873477
   };
   private static final long SCAN_INTERVAL = 350L;
   private static final long BUILD_INTERVAL = 50L;
   private static final int MAX_LAYERS = 6;
   private static s instance;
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
   private volatile List<C_32594356> bedHeads = new ArrayList<>();
   private volatile List<s.Bed> beds = new ArrayList<>();
   private long lastScan;
   private long lastBuild;
   private final FloatBuffer modelview = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer projection = BufferUtils.createFloatBuffer(16);
   private final IntBuffer viewport = BufferUtils.createIntBuffer(16);
   private final FloatBuffer screen = BufferUtils.createFloatBuffer(4);
   private final float[] mv = new float[16];
   private List<s.Panel> panels = new ArrayList<>();
   private Object pass;
   private final Set<C_15815210> iconFine = new HashSet<>();
   private final Set<C_15815210> iconBroken = new HashSet<>();

   public s(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("GscA7tdLPNnQDeYMIBDObQ7I", 2104299191),
         S.d("NbjpOPDXvQvdQ5C4VmQ=", 1991269603),
         false,
         S.d("FT6UNkfltunPRwGyhZWM4NOmw4SIWQbLgw43YkicaQEeKpT4xrYr67TMbfLwynzB8UbpQx2gpuBlEEmcj93W1QF93AdiOV0r/gT3HoIwGkm8u6ewJU65ehVcrKE=", 726549424)
      );
      this.gaps = var1.get(
         S.d("49ptm27q1lIAZYXe6wFRFmhW", 1279418279),
         S.d("p/QQsM1qrFI=", 775003401),
         true,
         S.d("DILvBOlVvv1h1WQ8xEq/Vxd/BRu5XAgADngBj4mq6VFyQ+m6dxPMIYL1XdCKo2nUH9DEFE/2+tl1EBPS+DaXDo4qC4Zuefpc/vYn5GDyNOw=", -761823882)
      );
      this.bedOutline = var1.get(
         S.d("MUq+PRPgW1znN3uYJCnIl4FD", 556212),
         S.d("HQXOUxW0cAnW7r+AtErPatEBVW/JIA==", 709771309),
         false,
         S.d("3GImiTmITlTjM4mT95cdXh3q+sztmqV+c7FVRJtEGyTfli9jfwIvWd3YGgVTsU/P/Wqtzy6DZhk=", 315254947)
      );
      this.bedFill = var1.get(
         S.d("XRKkh4vtPa+fYNLwJpFtP+Ma", -1739586018),
         S.d("HLyrEeNtNk1MpJHyme3CJA==", 1005404102),
         false,
         S.d("5Y4+l6j0Bd04HgMj/sJ1VlBbZ8SZR0GKl97KwrwT62YX8PV/c4E82pWK1UnsUevBNKs=", -1233693163)
      );
      this.fillOpacity = var1.get(
         S.d("slJ15eJtl+fgREECNdjtnvdC", -589253463),
         S.d("mRmGvy/6jbi7KQak/z+rHT/2zmfOZ3LQ", -721636773),
         20,
         S.d("t8DFTjIqaCQHxUR9LisPxErhELkfHw9jJ8b3bVQKGhqEtg==", -1510345622),
         0,
         100
      );
      this.obsidian = var1.get(
         S.d("kdJWcsYrESHuGuolEkv97M6o", -31256530),
         S.d("SMX37BePFHDR+6sZh2DNe5bpCQXnWFtGVza5dObi", -1518557976),
         false,
         S.d("ITmYgVpyEJZtQYqUNp912kCoySnlf23rwJ+fiJPDWzhg59iO809T1mNFcuC/d+NR6aYk4/nYgalGloF3", -1790203771)
      );
      this.panel = var1.get(
         S.d("Eec8zPC/TZg4V1Eu1yemRpgN", 2104812364),
         S.d("z+4OmRDgJM8dsTwg9YgQR+sreGe9syrN1sw=", -1161160682),
         false,
         S.d("MLxfM/nJ+x2Vf4K0UVlDk9cp94rqG2B4mTv9X/bLT+mUemdrZJlcEs3444VF6AI8OUQMWtATyYzo4e9HB0a2BIL13n9wtenYqTWEnYiEOUaVSQ==", 128857185)
      );
      this.allLayers = var1.get(
         S.d("IO53HMXFT78M8y6QYvEyXXjg", -963508225),
         S.d("6EvKsDte3iPSI27JClRb4vmRbVg=", 1146845792),
         false,
         S.d("CQGVym2pcfDcAm2tuAqhDLeH5E4b6Fe/6ND30xgzjdYF/FhaQvTfOI4zue+OPCv4HiZP+gVWQPhEt90h8JwD8qAzoZHLgGMM93OXQmfa", -1655460477)
      );
      this.showCount = var1.get(
         S.d("tfxsQaUiQi+5ZVSVDiTZ+V4i", 1408274440),
         S.d("JFoUwZvumUqfyI3nPdfVjgNs29A=", 5613228),
         true,
         S.d("YefMzW84RPFBr8EzQYpT6A54dG+vpFGgadK6u/BhRN9w6c7SnihnxH6vZTU8JTWXUI7orsvT8DYxJhCg6xw5lg==", -1909575863)
      );
      this.panelScale = var1.get(
         S.d("4So5VVSLiXpXiKe9GeGIPha4", -193273120),
         S.d("jeF32QFIpo7W+8l09tEVXdMw2Yw+9w==", -1910384183),
         1.0,
         S.d("JZaNils4PdyD2R4/tCNnBhNm8lWUPw==", 2142286242),
         0.5,
         2.0
      );
      this.panelOffset = var1.get(
         S.d("2tChq+BA+P+JbEBFwEiab1OK", -911367170),
         S.d("Iph79zcC0goUsPd09y+nwmeGxeLuQ8aR", -2139975909),
         0,
         S.d("zSclMYGw2MrGzpizHlVuxdREELuZ1ktseAt7gD72+JXATj4y01ohXnt9va3hyBHJ4Jwxax/n", -1660577845),
         -30,
         120
      );
      this.panelBackground = var1.get(
         S.d("iqDWpxDgFHOXsRp0FmBmB7J5", 478291230),
         S.d("bDSTg//kzs9oGLIHHxTG6J8bqUs2/Eco/Wj9c8WCdLI=", 1597174187),
         true,
         S.d("rwbUS7fWis/OjjGtahqmkVejOdMDlCSQIknCaF3mvSDEfzzGQNFeFd9VEcWB6XyLtUZmTss4jzkvXjMTCYKyDET3gY/reQ==", 1945503933)
      );
      this.onlyTools = var1.get(
         S.d("l8BpsgdkPVa8q19cUhwpO+4A", -1796713481),
         S.d("IpK/v/WasR5zxRbsEpuGyBksOXpYxNW8ccIA0Vq73Q0=", -1743171658),
         false,
         S.d(
            "NrG3I07oZsAsXlvP7epcWD2HQqp+Od4JZJNKnDsb0EVmBKDGxkJ49H+ZG3iaKA2bOlwON2paxj5bOti3houwyAVgLKxgMxo1VDTkHhWZBDrRgUNa2zEjjkUVLFqVF1VqsL7bdq1cdv6fepTMlKvTplbT7TTz65UZZZr4AUl6pAZCvxPxm6i9EQ==",
            1401372116
         )
      );
      this.themeColour = var1.get(
         S.d("ylncKSSRi4erb8I78kmjSDyA", 792854074),
         S.d("DyBgEOrCWi6DLJz3uMtJ06svQC00db1W", 727658427),
         true,
         S.d("XlxRP82rDr8IzKWHtZpZWFqVHfRlw+fkftv+LxTbld+Fbl+KNIbDWf8cTFWoaEufQWkh5kT5Tw/4GhZpmwEKti3r5hDt7Z1EoZoCKAGL7hHcnA==", 892982484)
      );
      this.gapColour = var1.get(
         S.d("9qyD0eBM3neCG4OVGsi6JJRO", 1992097216),
         S.d("P8AVMjQOFb+YRNmLjIicRo2eHSM=", 1028784010),
         S.d("/UGPU5rT0/g+sRxt2yk=", 8810506),
         S.d("08AmdsloPsAuSE6oAzsaQhiFyWDvJQ==", -1522998686)
      );
      this.bedColour = var1.get(
         S.d("WPlBmHrVVOKC8B61f1Ez19J6", 835685396),
         S.d("G8ISm7fijsX7VTsX/d4n+GMaR94=", 1819577591),
         S.d("gNRCoi/J02+XwWDof2c=", -1630648921),
         S.d("1dlRBWs9ZOxzdf6MhdqbERWKOcZ1lGs7n2gUHcjz", -2067034686)
      );
      this.obsidianColour = var1.get(
         S.d("ID+hGt+CPW2M7GnjOM9JFHLY", 1525937341),
         S.d("xIx7xW7+f229qUwMHFkfskQOl30M28+s1+IpZKvE", 2047917880),
         S.d("fMXdADX9GUea3usixsg=", 2106938787),
         S.d("GeRlfDbkPER43juJRbF4bM7qInoer1rlsnEWKCAITdEE9OCfBeqJE8lEHLBNCc9z", -1607889919)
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

   public static s get() {
      return instance;
   }

   private boolean panelShown() {
      if (!this.panel.getBoolean()) {
         return false;
      } else if (!this.onlyTools.getBoolean()) {
         return true;
      } else {
         C_57778754 var1 = Minecraft.m_20213497().f_28396371;
         if (var1 != null && var1.m_68650840() != null) {
            C_98888256 var2 = var1.m_68650840().m_23235460();
            return var2 instanceof C_50456764 || var2 instanceof C_85721786 || var2 instanceof C_17309128;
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
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_26407825 != null && var2.f_28396371 != null) {
            long var3 = System.currentTimeMillis();
            if (var3 - this.lastScan >= 350L) {
               this.lastScan = var3;
               this.bedHeads = this.scanHeads(var2);
            }

            if (var3 - this.lastBuild >= 50L) {
               this.lastBuild = var3;
               boolean var5 = this.allLayers.getBoolean();
               ArrayList var6 = new ArrayList();

               for (C_32594356 var8 : this.bedHeads) {
                  s.Bed var9 = this.buildBed(var2, var8, var5);
                  if (var9 != null) {
                     var6.add(var9);
                  }
               }

               this.beds = var6;
            }

            List var12 = this.beds;
            if (!var12.isEmpty()) {
               double var13 = var2.m_64046137().f_38088493;
               double var14 = var2.m_64046137().f_85335818;
               double var10 = var2.m_64046137().f_51446732;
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
            Minecraft var3 = Minecraft.m_20213497();

            for (s.Panel var5 : var2) {
               this.drawPanel(var3, var5);
            }

            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private void drawOutlines(Minecraft var1, List<s.Bed> var2, double var3, double var5, double var7, boolean var9, boolean var10, boolean var11, boolean var12) {
      C_37925375.m_55305366();
      C_37925375.m_52015173();
      C_37925375.m_04437956();
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_21251773();
      C_37925375.m_94091499(false);
      C_37925375.m_96682108();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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
      int var22 = C_45510667.m_42950628(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);

      for (s.Bed var24 : var2) {
         if (var10 || var11) {
            int var25 = Math.min(var24.head.m_32364273(), var24.foot.m_32364273());
            int var26 = Math.min(var24.head.m_23514936(), var24.foot.m_23514936());
            int var27 = Math.max(var24.head.m_32364273(), var24.foot.m_32364273());
            int var28 = Math.max(var24.head.m_23514936(), var24.foot.m_23514936());
            C_82690114 var29 = new C_82690114(
               var25 - var3, var24.head.m_62825721() - var5, var26 - var7, var27 + 1 - var3, var24.head.m_62825721() + 0.5625 - var5, var28 + 1 - var7
            );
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
            for (C_32594356 var33 : var24.obsidian) {
               glowBox(cube(var33, var3, var5, var7), var21);
            }
         }

         if (var9) {
            for (C_32594356 var34 : var24.openGaps) {
               glowBox(cube(var34, var3, var5, var7), var20);
            }
         }
      }

      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      C_37925375.m_15324905();
      GL11.glLineWidth(1.0F);
      C_37925375.m_94091499(true);
      C_37925375.m_62426402();
      C_37925375.m_72824863();
      C_37925375.m_33736929();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      C_37925375.m_23590488();
   }

   private static C_82690114 cube(C_32594356 var0, double var1, double var3, double var5) {
      return new C_82690114(
         var0.m_32364273() - var1,
         var0.m_62825721() - var3,
         var0.m_23514936() - var5,
         var0.m_32364273() + 1 - var1,
         var0.m_62825721() + 1 - var3,
         var0.m_23514936() + 1 - var5
      );
   }

   private static void glowBox(C_82690114 var0, int var1) {
      int var2 = lighten(var1, 0.35F);
      float var3 = widthScale(var0);
      outlineBox(var0, withAlpha(var2, 58), withAlpha(var1, 58), 5.0F * var3);
      outlineBox(var0, withAlpha(var2, 242), withAlpha(var1, 242), 1.6F * var3);
   }

   private static float widthScale(C_82690114 var0) {
      double var1 = (var0.f_87518512 + var0.f_89130367) / 2.0;
      double var3 = (var0.f_80314167 + var0.f_98553650) / 2.0;
      double var5 = (var0.f_85940458 + var0.f_24562106) / 2.0;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return C_45510667.m_08389758((float)(8.0 / Math.max(var7, 0.001)), 0.25F, 1.0F);
   }

   private static void outlineBox(C_82690114 var0, int var1, int var2, float var3) {
      GL11.glLineWidth(var3);
      C_96603444 var4 = C_96603444.m_23865043();
      C_93396801 var5 = var4.m_74061400();
      var5.m_90389466(1, C_90362304.f_58409821);
      edge(var5, var0.f_87518512, var0.f_80314167, var0.f_85940458, var0.f_89130367, var0.f_80314167, var0.f_85940458, var2, var2);
      edge(var5, var0.f_89130367, var0.f_80314167, var0.f_85940458, var0.f_89130367, var0.f_80314167, var0.f_24562106, var2, var2);
      edge(var5, var0.f_89130367, var0.f_80314167, var0.f_24562106, var0.f_87518512, var0.f_80314167, var0.f_24562106, var2, var2);
      edge(var5, var0.f_87518512, var0.f_80314167, var0.f_24562106, var0.f_87518512, var0.f_80314167, var0.f_85940458, var2, var2);
      edge(var5, var0.f_87518512, var0.f_98553650, var0.f_85940458, var0.f_89130367, var0.f_98553650, var0.f_85940458, var1, var1);
      edge(var5, var0.f_89130367, var0.f_98553650, var0.f_85940458, var0.f_89130367, var0.f_98553650, var0.f_24562106, var1, var1);
      edge(var5, var0.f_89130367, var0.f_98553650, var0.f_24562106, var0.f_87518512, var0.f_98553650, var0.f_24562106, var1, var1);
      edge(var5, var0.f_87518512, var0.f_98553650, var0.f_24562106, var0.f_87518512, var0.f_98553650, var0.f_85940458, var1, var1);
      edge(var5, var0.f_87518512, var0.f_80314167, var0.f_85940458, var0.f_87518512, var0.f_98553650, var0.f_85940458, var2, var1);
      edge(var5, var0.f_89130367, var0.f_80314167, var0.f_85940458, var0.f_89130367, var0.f_98553650, var0.f_85940458, var2, var1);
      edge(var5, var0.f_89130367, var0.f_80314167, var0.f_24562106, var0.f_89130367, var0.f_98553650, var0.f_24562106, var2, var1);
      edge(var5, var0.f_87518512, var0.f_80314167, var0.f_24562106, var0.f_87518512, var0.f_98553650, var0.f_24562106, var2, var1);
      var4.m_70070273();
   }

   private static void gradientFill(C_82690114 var0, int var1, int var2) {
      C_96603444 var3 = C_96603444.m_23865043();
      C_93396801 var4 = var3.m_74061400();
      var4.m_90389466(7, C_90362304.f_58409821);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_24562106, var2);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_24562106, var2);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_24562106, var2);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_24562106, var2);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_87518512, var0.f_80314167, var0.f_24562106, var2);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_87518512, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_85940458, var2);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_85940458, var1);
      col(var4, var0.f_89130367, var0.f_98553650, var0.f_24562106, var1);
      col(var4, var0.f_89130367, var0.f_80314167, var0.f_24562106, var2);
      var3.m_70070273();
   }

   private static void edge(C_93396801 var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      col(var0, var1, var3, var5, var13);
      col(var0, var7, var9, var11, var14);
   }

   private static void col(C_93396801 var0, double var1, double var3, double var5, int var7) {
      var0.m_07150154(var1, var3, var5).m_78017585(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, var7 >>> 24).m_27858740();
   }

   private static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | C_45510667.m_42950628(var1, 0, 255) << 24;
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

   private void project(Minecraft var1, List<s.Bed> var2, double var3, double var5, double var7) {
      ((Buffer)this.modelview).clear();
      ((Buffer)this.projection).clear();
      ((Buffer)this.viewport).clear();
      WorldDraw.matricesInto(this.pass, this.modelview, this.projection, this.viewport);
      this.modelview.get(this.mv);
      ((Buffer)this.modelview).rewind();
      C_43718703 var9 = new C_43718703(var1);
      int var10 = var9.m_51467571();
      int var11 = var9.m_16103615();
      ArrayList var12 = new ArrayList();

      for (s.Bed var14 : var2) {
         if (!var14.defence.isEmpty()) {
            float var15 = (float)((var14.head.m_32364273() + var14.foot.m_32364273()) / 2.0 + 0.5 - var3);
            float var16 = (float)(var14.head.m_62825721() + 1.15 - var5);
            float var17 = (float)((var14.head.m_23514936() + var14.foot.m_23514936()) / 2.0 + 0.5 - var7);
            double var18 = this.mv[2] * var15 + this.mv[6] * var16 + this.mv[10] * var17 + this.mv[14];
            if (!(var18 >= -0.1)) {
               ((Buffer)this.screen).clear();
               if (Project.gluProject(var15, var16, var17, this.modelview, this.projection, this.viewport, this.screen)) {
                  double var20 = Math.sqrt((double)var15 * var15 + (double)var16 * var16 + (double)var17 * var17);
                  float var22 = C_45510667.m_08389758((float)(8.0 / Math.max(var20, 0.001)), 0.45F, 1.0F);
                  var12.add(new s.Panel(this.screen.get(0) / var10, var11 - this.screen.get(1) / var10, var22, var14));
               }
            }
         }
      }

      this.panels = var12;
   }

   private float[] drawPanel(Minecraft var1, s.Panel var2) {
      int var3 = var2.bed.defence.size();
      byte var4 = 18;
      byte var5 = 4;
      int var6 = var3 * var4 + var5 * 2;
      int var7 = var4 + var5 * 2;
      float var8 = var2.scale * (float)this.panelScale.getDouble(1.0);
      int var9 = -var6 / 2;
      int var10 = -var7 - 6 - this.panelOffset.getInt(0);
      C_37925375.m_55305366();

      try {
         C_37925375.m_36201038(var2.x, var2.y, 0.0F);
         C_37925375.m_77345436(var8, var8, 1.0F);
         if (this.panelBackground.getBoolean()) {
            int[] var11 = Theme.stops();
            Draw.glow(var9, var10, var6, var7, 5.0F, 8.0F, 1879048192, null);
            Draw.round(var9, var10, var6, var7, 5.0F, Theme.window() & 16777215 | -436207616);
            Draw.roundGradient(var9, var10, var6, var7, 5.0F, var11, 24);
            Draw.roundVertical(var9, var10, var6, var7, 5.0F, 318767103, 16777215);
            Draw.roundOutline(var9, var10, var6, var7, 5.0F, 1.0F, 1023410175, var11);
         }

         C_84615110 var22 = var1.m_84598725();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         C_37925375.m_62426402();
         C_14999373.m_28358909();
         int var12 = var9 + var5;
         int var13 = var10 + var5;
         ArrayList var14 = new ArrayList();

         for (Entry var16 : var2.bed.defence.entrySet()) {
            this.drawIcon(var22, (C_15815210)var16.getKey(), var12, var13);
            var14.add(new int[]{var12, var13, (Integer)var16.getValue()});
            var12 += var4;
         }

         C_14999373.m_94129982();
         C_37925375.m_21251773();
         if (this.showCount.getBoolean()) {
            C_23014920 var23 = var1.f_21497584;

            for (int[] var17 : var14) {
               String var18 = Integer.toString(var17[2]);
               var23.m_27673420(var18, var17[0] + 16 - var23.m_09235706(var18), var17[1] + 9, -1);
            }
         }
      } finally {
         C_37925375.m_23590488();
      }

      return new float[]{var2.x + var9 * var8, var2.y + var10 * var8, var2.x + (var9 + var6) * var8, var2.y + (var10 + var7) * var8};
   }

   private void drawIcon(C_84615110 var1, C_15815210 var2, int var3, int var4) {
      if (!this.iconBroken.contains(var2)) {
         C_88708284 var5 = stackFor(var2);
         if (var5 == null || var5.m_23235460() == null) {
            this.iconBroken.add(var2);
         } else if (this.iconFine.contains(var2)) {
            var1.m_88764363(var5, var3, var4);
         } else {
            int var6 = GL11.glGetInteger(2979);

            try {
               var1.m_88764363(var5, var3, var4);
               this.iconFine.add(var2);
            } catch (Throwable var9) {
               this.iconBroken.add(var2);

               for (int var8 = GL11.glGetInteger(2979); var8 > var6; var8--) {
                  C_37925375.m_23590488();
               }
            }
         }
      }
   }

   public float[] drawPreviewPanel(Minecraft var1, float var2, float var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(C_53524147.f_06064716.m_52891069(), 14);
      var4.put(C_53524147.f_97447241.m_52891069(), 5);
      var4.put(C_53524147.f_17954586.m_52891069(), 2);
      s.Bed var5 = new s.Bed(C_32594356.f_39884733, C_32594356.f_39884733, Collections.emptyList(), Collections.emptyList(), var4);
      return this.drawPanel(var1, new s.Panel(var2, var3, 1.0F, var5));
   }

   public void drawSampleBox() {
      if (this.bedFill.getBoolean() || this.bedOutline.getBoolean()) {
         C_37925375.m_52015173();
         C_37925375.m_04437956();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_21251773();
         C_37925375.m_94091499(false);
         C_37925375.m_96682108();
         GL11.glShadeModel(7425);
         GL11.glEnable(2848);
         int[] var1 = Theme.stops();
         boolean var2 = this.themeColour.getBoolean();
         int var3 = colour(this.bedColour.getString(), -11688193);
         int var4 = var2 ? (var1.length > 0 ? var1[0] | 0xFF000000 : -36904) : lighten(var3, 0.4F);
         int var5 = var2 ? (var1.length > 0 ? var1[var1.length - 1] | 0xFF000000 : -9447169) : var3;
         int var6 = C_45510667.m_42950628(Math.round(this.fillOpacity.getInt(20) * 255 / 100.0F), 0, 255);
         C_82690114 var7 = new C_82690114(0.0, 0.0, 0.0, 2.0, 0.5625, 1.0);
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
         C_37925375.m_15324905();
         C_37925375.m_94091499(true);
         C_37925375.m_62426402();
         C_37925375.m_33736929();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static C_15815210 asItem(C_15815210 var0) {
      C_81592558 var1 = var0.m_41958956();

      try {
         return var1.m_28027445(var1.m_40479460(var0));
      } catch (Exception var3) {
         return var0;
      }
   }

   private static C_88708284 stackFor(C_15815210 var0) {
      C_81592558 var1 = var0.m_41958956();

      try {
         return new C_88708284(var1, 1, var1.m_40479460(var0));
      } catch (Exception var3) {
         return new C_88708284(var1);
      }
   }

   private static int colour(String var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0, 230);
      return var2 == null ? var1 : var2;
   }

   private List<C_32594356> scanHeads(Minecraft var1) {
      ArrayList var2 = new ArrayList();
      C_57778754 var3 = var1.f_28396371;
      int var4 = C_45510667.m_80489169(var3.f_78826675) >> 4;
      int var5 = C_45510667.m_80489169(var3.f_97691941) >> 4;
      int var6 = var1.f_58088711.f_97289845;
      int var7 = C_81592558.m_63461719(C_53524147.f_43394770);

      for (int var8 = var4 - var6; var8 <= var4 + var6; var8++) {
         for (int var9 = var5 - var6; var9 <= var5 + var6; var9++) {
            C_14917579 var10 = var1.f_26407825.m_27928573(var8, var9);
            if (var10 != null && var10.m_78175674()) {
               int var11 = var8 << 4;
               int var12 = var9 << 4;

               for (C_56057114 var16 : var10.m_38475086()) {
                  if (var16 != null && !var16.m_34742482()) {
                     int var17 = var16.m_14143953();
                     char[] var18 = var16.m_62107772();

                     for (int var19 = 0; var19 < var18.length; var19++) {
                        char var20 = var18[var19];
                        if (var20 >> 4 == var7 && (var20 & '\b') != 0) {
                           var2.add(new C_32594356(var11 + (var19 & 15), var17 + (var19 >> 8), var12 + (var19 >> 4 & 15)));
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private s.Bed buildBed(Minecraft var1, C_32594356 var2, boolean var3) {
      C_15815210 var4 = var1.f_26407825.m_77852500(var2);
      if (var4.m_41958956() instanceof C_75957563 && var4.m_55588988(C_75957563.f_65057992) == C_68309369.f_16643053) {
         C_28786548 var5 = (C_28786548)var4.m_55588988(C_75957563.f_68133861);
         C_32594356 var6 = var2.m_39481470(var5.m_12506097());
         return new s.Bed(var2, var6, openGaps(var1, var2, var6), obsidianIn(var1, var2, var6), defence(var1, var2, var6, var3));
      } else {
         return null;
      }
   }

   private static List<C_32594356> openGaps(Minecraft var0, C_32594356 var1, C_32594356 var2) {
      ArrayList var3 = new ArrayList();
      boolean var4 = false;

      for (C_32594356 var6 : wall(var1, var2)) {
         if (covered(var0, var6)) {
            var4 = true;
         } else {
            var3.add(var6);
         }
      }

      return var4 ? var3 : new ArrayList<>();
   }

   private static List<C_32594356> obsidianIn(Minecraft var0, C_32594356 var1, C_32594356 var2) {
      ArrayList var3 = new ArrayList();

      for (C_32594356 var5 : wall(var1, var2)) {
         if (var0.f_26407825.m_77852500(var5).m_41958956() == C_53524147.f_17954586) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static List<C_32594356> wall(C_32594356 var0, C_32594356 var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (C_32594356 var6 : new C_32594356[]{var0, var1}) {
         for (C_28786548 var10 : SIDES) {
            C_32594356 var11 = var6.m_39481470(var10);
            if (!var11.equals(var0) && !var11.equals(var1)) {
               var2.add(var11);
            }
         }
      }

      return new ArrayList<>(var2);
   }

   private static Map<C_15815210, Integer> defence(Minecraft var0, C_32594356 var1, C_32594356 var2, boolean var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      final HashMap var5 = new HashMap();
      LinkedHashSet var6 = new LinkedHashSet();
      int var7 = var3 ? 6 : 1;

      for (C_32594356 var11 : new C_32594356[]{var1, var2}) {
         for (C_28786548 var15 : SIDES) {
            C_32594356 var16 = var11.m_39481470(var15);

            for (int var17 = 0; var17 < var7 && !var16.equals(var1) && !var16.equals(var2); var17++) {
               C_15815210 var18 = var0.f_26407825.m_77852500(var16);
               if (!solid(var18)) {
                  break;
               }

               if (var6.add(var16)) {
                  C_15815210 var19 = asItem(var18);
                  Integer var20 = (Integer)var4.get(var19);
                  var4.put(var19, var20 == null ? 1 : var20 + 1);
                  Integer var21 = (Integer)var5.get(var19);
                  if (var21 == null || var17 < var21) {
                     var5.put(var19, var17);
                  }
               }

               var16 = var16.m_39481470(var15);
            }
         }
      }

      ArrayList var22 = new ArrayList(var4.entrySet());
      Collections.sort(var22, new Comparator<Entry<C_15815210, Integer>>() {
         public int compare(Entry<C_15815210, Integer> var1, Entry<C_15815210, Integer> var2x) {
            return Integer.compare((Integer)var5.get(var1.getKey()), (Integer)var5.get(var2x.getKey()));
         }
      });
      LinkedHashMap var23 = new LinkedHashMap();

      for (Entry var25 : var22) {
         var23.put(var25.getKey(), var25.getValue());
      }

      return var23;
   }

   private static boolean covered(Minecraft var0, C_32594356 var1) {
      return solid(var0.f_26407825.m_77852500(var1)) || var0.f_26407825.m_77852500(var1).m_41958956() instanceof C_75957563;
   }

   private static boolean solid(C_15815210 var0) {
      C_81592558 var1 = var0.m_41958956();
      return var1.m_80029306() != C_89604096.f_74758574 && var1.m_80029306().m_99009358() && !(var1 instanceof C_75957563);
   }

   private static final class Bed {
      final C_32594356 head;
      final C_32594356 foot;
      final List<C_32594356> openGaps;
      final List<C_32594356> obsidian;
      final Map<C_15815210, Integer> defence;

      Bed(C_32594356 var1, C_32594356 var2, List<C_32594356> var3, List<C_32594356> var4, Map<C_15815210, Integer> var5) {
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
      final s.Bed bed;

      Panel(float var1, float var2, float var3, s.Bed var4) {
         this.x = var1;
         this.y = var2;
         this.scale = var3;
         this.bed = var4;
      }
   }
}
