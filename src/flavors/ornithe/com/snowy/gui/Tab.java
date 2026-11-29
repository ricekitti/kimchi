package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Property;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;

final class Tab {
   static final int MODULE_HEADER = 18;
   static final int SECTION_HEADER = 13;
   static final int CARD_GAP = 6;
   static final int CARD_PAD = 3;
   static final int INSET = 4;
   static final int SWITCH_W = 20;
   static final float ANIM_SECONDS = 0.18F;
   static final int COL_GAP = 6;
   final String title;
   final List<Tab.Module> modules = new ArrayList<>();
   boolean aggregate;
   int scroll;
   static final int EYE_W = 9;
   static final int EYE_H = 7;

   static int sectionHeight(Tab.Section var0) {
      int var1 = var0.title != null ? 13 : 0;
      if (var0.open) {
         for (Setting var3 : var0.settings) {
            if (var3.shown()) {
               var1 += var3.height();
            }
         }
      }

      return var1;
   }

   Tab(String var1) {
      this.title = var1;
   }

   Tab.Module module(String var1, String var2, Setting.BoolGetter var3, Setting.BoolSetter var4) {
      Tab.Module var5 = new Tab.Module(var1, var2, var3, var4);
      this.modules.add(var5);
      return var5;
   }

   int contentHeight() {
      int var1 = 0;

      for (Tab.Module var3 : this.modules) {
         var1 += var3.height() + 6;
      }

      return Math.max(0, var1 - 6);
   }

   private static int switchX(Tab.Module var0, int var1, int var2) {
      return var0.getter != null ? var1 + var2 - 20 - 6 : var1 + var2;
   }

   private static int[] bindBox(C_23014920 var0, Tab.Module var1, int var2, int var3) {
      int var4 = var0.m_09235706(var1.bind.headerText());
      int var5 = switchX(var1, var2, var3) - 6;
      return new int[]{var5 - var4, var4};
   }

   private static int eyeX(C_23014920 var0, Tab.Module var1, int var2, int var3) {
      int var4 = switchX(var1, var2, var3) - 6;
      return var4 - 9;
   }

   Tab.Hit hitTest(C_23014920 var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = var5;

      for (Tab.Module var9 : this.modules) {
         if (Setting.inside(var2, var3, var4, var7, var6, 18)) {
            Tab.Hit var20 = new Tab.Hit();
            var20.module = var9;
            var20.onSwitch = var9.getter != null && var2 >= switchX(var9, var4, var6);
            if (false && var9.bind != null) {
               int[] var21 = bindBox(var1, var9, var4, var6);
               var20.onBind = var2 >= var21[0] - 3 && var2 < var21[0] + var21[1] + 3;
            }

            if (var9.listed != null) {
               int var22 = eyeX(var1, var9, var4, var6);
               var20.onListed = var2 >= var22 - 2 && var2 < var22 + 9 + 2;
            }

            return var20;
         }

         if (var9.openness >= 1.0F && var9.hasSettings()) {
            for (Tab.Placed var11 : var9.layout(var4 + 4, var7 + 18, var6 - 8)) {
               Tab.Section var12 = var11.section;
               int var13 = var11.x;
               int var14 = var11.w;
               int var15 = var11.y;
               if (var12.title != null) {
                  if (Setting.inside(var2, var3, var13, var15, var14, 13)) {
                     Tab.Hit var23 = new Tab.Hit();
                     var23.section = var12;
                     return var23;
                  }

                  var15 += 13;
               }

               if (var12.open) {
                  for (Setting var17 : var12.settings) {
                     if (var17.shown()) {
                        int var18 = var17.height();
                        if (Setting.inside(var2, var3, var13, var15, var14, var18)) {
                           Tab.Hit var19 = new Tab.Hit();
                           var19.setting = var17;
                           var19.rowX = var13;
                           var19.rowY = var15;
                           var19.rowW = var14;
                           return var19;
                        }

                        var15 += var18;
                     }
                  }
               }
            }
         }

         var7 += var9.height() + 6;
      }

      return null;
   }

   void draw(C_23014920 var1, int var2, int var3, int var4, int var5, int var6, boolean var7, Tab.Clipper var8) {
      for (Tab.Module var10 : this.modules) {
         var10.animate();
      }

      int var26 = var3;

      for (Tab.Module var11 : this.modules) {
         int var12 = var11.height();
         boolean var13 = var11.getter == null || var11.getter.get();
         C_29058632.m_57734177(var2, var26, var2 + var4, var26 + var12, Theme.CARD);
         C_29058632.m_57734177(var2, var26, var2 + var4, var26 + 18, Theme.CARD_HEADER);
         if (var11.getter != null && var13) {
            Theme.fill(var2, var26, var2 + 2, var26 + 18);
         }

         if (var7 && Setting.inside(var5, var6, var2, var26, var4, 18)) {
            C_29058632.m_57734177(var2, var26, var2 + var4, var26 + 18, Theme.HOVER);
         }

         boolean var14 = var11.hasSettings();
         if (var14) {
            var1.m_27673420(var11.expanded ? S.d("9Qs=", 1382668666) : S.d("M4w=", -746797708), var2 + 6, var26 + 5, Theme.TEXT_DIM);
         }

         var1.m_27673420(var11.name, var2 + 16, var26 + 5, -1);
         if (false && var11.bind != null) {
            int[] var15 = bindBox(var1, var11, var2, var4);
            boolean var16 = var7 && Setting.inside(var5, var6, var15[0] - 3, var26, var15[1] + 6, 18);
            int var17 = var11.bind.isFocused() ? Theme.ACCENT : (!var11.bind.clashes().isEmpty() ? -10166 : (var16 ? Theme.TEXT : Theme.ACCENT_TEXT));
            var1.m_27673420(var11.bind.headerText(), var15[0], var26 + 5, var17);
         }

         if (var11.listed != null) {
            int var28 = eyeX(var1, var11, var2, var4);
            boolean var31 = var7 && Setting.inside(var5, var6, var28 - 2, var26, 13, 18);
            drawEye(var28, var26 + 5, var11.listed.getBoolean(), var31);
         }

         if (var11.getter != null) {
            int var29 = switchX(var11, var2, var4);
            int var32 = var26 + 5;
            if (var13) {
               Theme.fill(var29, var32, var29 + 20, var32 + 8);
            } else {
               C_29058632.m_57734177(var29, var32, var29 + 20, var32 + 8, Theme.OFF);
            }

            int var34 = var13 ? var29 + 20 - 7 : var29 + 1;
            C_29058632.m_57734177(var34, var32 + 1, var34 + 6, var32 + 7, Theme.KNOB);
         }

         if (var11.openness > 0.0F && var14) {
            boolean var30 = var11.animating();
            if (var30) {
               var8.clip(var2, var26 + 18, var4, var12 - 18);
            }

            boolean var33 = var7 && !var30;

            for (Tab.Placed var18 : var11.layout(var2 + 4, var26 + 18, var4 - 8)) {
               Tab.Section var19 = var18.section;
               int var20 = var18.x;
               int var21 = var18.w;
               int var22 = var18.y;
               if (var19.title != null) {
                  C_29058632.m_57734177(var20, var22 + 1, var20 + var21, var22 + 13 - 1, Theme.SECTION);
                  var1.m_27673420(var19.title, var20 + 4, var22 + 3, Theme.SECTION_TEXT);
                  String var23 = var19.open ? S.d("7bM=", -1467920226) : S.d("6TU=", -1021582532);
                  var1.m_27673420(var23, var20 + var21 - 4 - var1.m_09235706(var23), var22 + 3, Theme.SECTION_TEXT);
                  var22 += 13;
               }

               if (var19.open) {
                  for (Setting var24 : var19.settings) {
                     if (var24.shown()) {
                        int var25 = var24.height();
                        if (var33 && Setting.inside(var5, var6, var20, var22, var21, var25)) {
                           C_29058632.m_57734177(var20, var22, var20 + var21, var22 + var25, Theme.HOVER);
                        }

                        var24.draw(var1, var20, var22, var21, var5, var6);
                        var22 += var25;
                     }
                  }
               }
            }

            if (var30) {
               var8.restore();
            }
         }

         var26 += var12 + 6;
      }
   }

   private static void drawEye(int var0, int var1, boolean var2, boolean var3) {
      int var4 = var3 ? Theme.TEXT : (var2 ? Theme.ACCENT_TEXT : Theme.TEXT_DIM);
      C_29058632.m_57734177(var0 + 2, var1, var0 + 7, var1 + 1, var4);
      C_29058632.m_57734177(var0 + 1, var1 + 1, var0 + 2, var1 + 2, var4);
      C_29058632.m_57734177(var0 + 7, var1 + 1, var0 + 8, var1 + 2, var4);
      C_29058632.m_57734177(var0, var1 + 2, var0 + 1, var1 + 5, var4);
      C_29058632.m_57734177(var0 + 8, var1 + 2, var0 + 9, var1 + 5, var4);
      C_29058632.m_57734177(var0 + 1, var1 + 5, var0 + 2, var1 + 6, var4);
      C_29058632.m_57734177(var0 + 7, var1 + 5, var0 + 8, var1 + 6, var4);
      C_29058632.m_57734177(var0 + 2, var1 + 6, var0 + 7, var1 + 7, var4);
      C_29058632.m_57734177(var0 + 3, var1 + 2, var0 + 6, var1 + 5, var4);
      if (!var2) {
         for (int var5 = 0; var5 < 9; var5++) {
            int var6 = var1 + Math.round(var5 * 6 / 8.0F);
            C_29058632.m_57734177(var0 + var5, var6, var0 + var5 + 1, var6 + 1, Theme.KNOB);
         }
      }
   }

   List<Setting> allSettings() {
      ArrayList var1 = new ArrayList();

      for (Tab.Module var3 : this.modules) {
         if (var3.bind != null) {
            var1.add(var3.bind);
         }

         for (Tab.Section var5 : var3.sections) {
            var1.addAll(var5.settings);
         }
      }

      return var1;
   }

   interface Clipper {
      void clip(int var1, int var2, int var3, int var4);

      void restore();
   }

   static final class Hit {
      Tab.Module module;
      boolean onSwitch;
      boolean onBind;
      boolean onListed;
      Tab.Section section;
      Setting setting;
      int rowX;
      int rowY;
      int rowW;
   }

   static final class Module {
      final String name;
      final String description;
      final Setting.BoolGetter getter;
      final Setting.BoolSetter setter;
      final List<Tab.Section> sections = new ArrayList<>();
      boolean config;
      boolean stacked;
      Property bedGroup;
      Property bedItem;
      Tab.Section bedBrowse;
      Setting.Bind bind;
      Property listed;
      boolean expanded = false;
      float openness = 0.0F;
      private float animFrom = 0.0F;
      private float animTo = 0.0F;
      private float animProgress = 1.0F;
      private long animNanos;

      void regroup(String... var1) {
         ArrayList var2 = new ArrayList();
         HashSet var3 = new HashSet();
         byte var4 = -1;

         for (String var8 : var1) {
            int var9 = var8.indexOf(61);
            Tab.Section var10 = new Tab.Section(var8.substring(0, var9), true);

            for (String var14 : var8.substring(var9 + 1).split(S.d("zRwajA==", 930948753))) {
               for (int var15 = 0; var15 < this.sections.size(); var15++) {
                  Setting var16 = null;

                  for (Setting var18 : this.sections.get(var15).settings) {
                     if (var18.label.equals(var14) && !var3.contains(var18)) {
                        var16 = var18;
                        break;
                     }
                  }

                  if (var16 != null) {
                     var3.add(var16);
                     var10.settings.add(var16);
                     var4 = (byte)(var4 < 0 ? var15 : Math.min(var4, var15));
                     break;
                  }
               }
            }

            if (!var10.settings.isEmpty()) {
               var2.add(var10);
            }
         }

         if (!var2.isEmpty()) {
            ArrayList var19 = new ArrayList();

            for (int var20 = 0; var20 < this.sections.size(); var20++) {
               if (var20 == var4) {
                  var19.addAll(var2);
               }

               Tab.Section var21 = this.sections.get(var20);
               var21.settings.removeAll(var3);
               if (!var21.settings.isEmpty()) {
                  var19.add(var21);
               }
            }

            this.sections.clear();
            this.sections.addAll(var19);
         }
      }

      void copyFold(Tab.Module var1) {
         this.expanded = var1.expanded;
         this.openness = this.expanded ? 1.0F : 0.0F;
         this.animFrom = this.openness;
         this.animTo = this.openness;
         this.animProgress = 1.0F;

         for (int var2 = 0; var2 < this.sections.size() && var2 < var1.sections.size(); var2++) {
            Tab.Section var3 = this.sections.get(var2);
            Tab.Section var4 = var1.sections.get(var2);
            if (var3.title == null ? var4.title == null : var3.title.equals(var4.title)) {
               var3.open = var4.open;
            }
         }
      }

      Module(String var1, String var2, Setting.BoolGetter var3, Setting.BoolSetter var4) {
         this.name = var1;
         this.description = var2;
         this.getter = var3;
         this.setter = var4;
      }

      Tab.Section section(String var1, boolean var2) {
         Tab.Section var3 = new Tab.Section(var1, var2);
         this.sections.add(var3);
         return var3;
      }

      boolean hasSettings() {
         for (Tab.Section var2 : this.sections) {
            if (var2.title != null || !var2.settings.isEmpty()) {
               return true;
            }
         }

         return false;
      }

      void animate() {
         long var1 = System.nanoTime();
         float var3 = this.animNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - this.animNanos) / 1.0E9F);
         this.animNanos = var1;
         float var4 = this.expanded ? 1.0F : 0.0F;
         if (var4 != this.animTo) {
            this.animFrom = this.openness;
            this.animTo = var4;
            this.animProgress = 0.0F;
         }

         this.animProgress = Math.min(1.0F, this.animProgress + var3 / 0.18F);
         float var5 = 1.0F - this.animProgress;
         float var6 = 1.0F - var5 * var5 * var5;
         this.openness = this.animProgress >= 1.0F ? this.animTo : this.animFrom + (this.animTo - this.animFrom) * var6;
      }

      boolean animating() {
         return this.openness > 0.0F && this.openness < 1.0F;
      }

      int height() {
         return this.hasSettings() && !(this.openness <= 0.0F) ? 18 + Math.round(this.bodyHeight() * this.openness) : 18;
      }

      int bodyHeight() {
         int var1 = 0;

         for (Tab.Placed var3 : this.layout(0, 0, 1000)) {
            var1 = Math.max(var1, var3.y + Tab.sectionHeight(var3.section));
         }

         return var1 + 3;
      }

      private boolean showBedSection(Tab.Section section) {
         if (this.bedGroup == null || section == this.bedBrowse) return true;
         String name = section.title == null ? "" : section.title;
         String group = this.bedGroup.getString();
         if (group.equals("Quick Buy"))
            return name.startsWith("Quick Buy -") && this.bedItem != null && name.equals(this.bedItem.getString());
         if (name.startsWith("Quick Buy -")) return false;
         if (group.equals("Alerts")) return name.contains("Alert");
         if (group.equals("HUD")) return name.contains("HUD");
         if (group.equals("Overview")) return name.isEmpty() || name.equals("Quick Buy") || name.equals("Quick Shop");
         return !name.isEmpty() && !name.contains("Alert") && !name.contains("HUD")
            && !name.equals("Quick Buy") && !name.equals("Quick Shop");
      }

      List<Tab.Placed> layout(int var1, int var2, int var3) {
         ArrayList var4 = new ArrayList();
         if (this.bedGroup != null) {
            int y = var2;
            for (Tab.Section section : this.sections) if (showBedSection(section)) {
               var4.add(new Tab.Placed(section, var1, y, var3));
               y += Tab.sectionHeight(section);
            }
            return var4;
         }
         if (this.sections.size() > 2) {
            int var11 = (var3 - 6) / 2;
            int[] var12 = new int[]{var1, var1 + var11 + 6};
            int[] var13 = new int[]{var2, var2};

            for (Tab.Section var9 : this.sections) {
               int var10 = var13[0] <= var13[1] ? 0 : 1;
               var4.add(new Tab.Placed(var9, var12[var10], var13[var10], var11));
               var13[var10] += Tab.sectionHeight(var9);
            }

            return var4;
         } else {
            int var5 = var2;

            for (Tab.Section var7 : this.sections) {
               var4.add(new Tab.Placed(var7, var1, var5, var3));
               var5 += Tab.sectionHeight(var7);
            }

            return var4;
         }
      }
   }

   static final class Placed {
      final Tab.Section section;
      final int x;
      final int y;
      final int w;

      Placed(Tab.Section var1, int var2, int var3, int var4) {
         this.section = var1;
         this.x = var2;
         this.y = var3;
         this.w = var4;
      }
   }

   static final class Section {
      final String title;
      final List<Setting> settings = new ArrayList<>();
      boolean open;
      String sub;
      float openness;

      Section(String var1, boolean var2) {
         this.title = var1;
         this.open = var2 || var1 == null;
      }
   }
}
