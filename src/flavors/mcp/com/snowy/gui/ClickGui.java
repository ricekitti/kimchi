package com.snowy.gui;

import com.snowy.Binds;
import com.snowy.Snowy;
import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.chat.ChatScreen;
import com.snowy.chat.ChatSettings;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Profiles;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.module.utility.statustracker.StatusTracker;
import com.snowy.script.Script;
import com.snowy.script.ScriptManager;
import com.snowy.util.Conditions;
import com.snowy.util.Gradient;
import com.snowy.util.Uninject;
import com.snowy.util.Weapons;
import com.snowy.z.Recovered_0;
import com.snowy.z.Recovered_1;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_17;
import com.snowy.z.Recovered_1a;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1j;
import com.snowy.z.Recovered_1k;
import com.snowy.z.Recovered_1l;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1x;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2a;
import com.snowy.z.Recovered_2b;
import com.snowy.z.Recovered_2c;
import com.snowy.z.Recovered_2e;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3p;
import com.snowy.z.Recovered_3t;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_43;
import com.snowy.z.Recovered_44;
import com.snowy.z.Recovered_45;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_6;
import com.snowy.z.c;
import com.snowy.z.d;
import com.snowy.z.f;
import com.snowy.z.g;
import com.snowy.z.h;
import com.snowy.z.i;
import com.snowy.z.n;
import com.snowy.z.p;
import com.snowy.z.s;
import com.snowy.z.v;
import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class ClickGui extends GuiScreen {
   private static final int BASE_WIDTH = 400;
   private static final int BASE_HEIGHT = 260;
   private static final int MARGIN = 10;
   private static final double SCREEN_FILL = 0.85;
   private static final int TAB_BAR = 22;
   private static final int TAB_PAD = 12;
   private static final int PAGE_PAD = 8;
   private static final int SCROLL_STEP = 24;
   private static final float TITLE_SCALE = 1.5F;
   private static final int TITLE_H = 15;
   private static List<Tab> tabs;
   private static List<Tab.Module> switchable;
   private static Tab favoritesTab;
   private static final Set<String> favorites = new LinkedHashSet<>();
   private static Property favListProp;
   private static boolean favLoaded;
   private static final Snowfall SNOWFALL = new Snowfall();
   private static int selected;
   private static boolean dirty;
   private static Tab overlayTab;
   private static Tab.Module overlayModule;
   private static Tab.Section overlayAppearance;
   private Setting active;
   private int activeX;
   private int activeW;
   private float dragScale = 1.0F;
   private float uiScale = 1.0F;
   private int uiW;
   private int uiH;
   private int winX;
   private int winY;
   private int winW;
   private int winH;
   private int pageX;
   private int pageY;
   private int pageW;
   private int pageH;
   private float scissorPx = 1.0F;
   private final Tab.Clipper pageClipper = new Tab.Clipper() {
      @Override
      public void clip(int var1, int var2, int var3, int var4) {
         int var5 = Math.max(var2, ClickGui.this.pageY);
         int var6 = Math.min(var2 + var4, ClickGui.this.pageY + ClickGui.this.pageH);
         ClickGui.this.scissor(var1, var5, var3, Math.max(0, var6 - var5));
      }

      @Override
      public void restore() {
         ClickGui.this.scissor(ClickGui.this.pageX, ClickGui.this.pageY, ClickGui.this.pageW + 6, ClickGui.this.pageH);
      }
   };
   private static final Setting.Colour.Edited MOD_COLOUR = new Setting.Colour.Edited() {
      @Override
      public void edited(Property var1, String var2) {
         String var3 = Recovered_3j.normaliseColour(var1.getString());
         var1.set(var3 != null ? var3 : var2);
      }
   };
   private static final int CFG_ICON = 17;
   private static final int CFG_GAP = 6;
   private static final int CFG_NARROW = 260;
   private static final int CFG_DELETE = -43691;
   private static final Map<String, String> SHORT_LABELS = new HashMap<>();
   private static final Set<String> PROPER;

   static void markDirty() {
      dirty = true;
   }

   public static boolean isClickGui(GuiScreen var0) {
      return var0 instanceof ModernGui || var0 instanceof DropdownGui;
   }

   public static boolean typing(GuiScreen var0) {
      if ((!(var0 instanceof ModernGui) || !((ModernGui)var0).typing()) && ColorPicker.active() == null) {
         if (tabs != null) {
            for (Tab var2 : tabs) {
               for (Setting var4 : var2.allSettings()) {
                  if (var4.isFocused()) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   static List<Tab> allTabs() {
      if (tabs == null) {
         tabs = build();
      }

      return tabs;
   }

   static void persist() {
      save();
   }

   static Tab.Module overlay() {
      return overlayModule;
   }

   public static GuiScreen create() {
      if (!Licensing.ok()) {
         Conditions.message(S.d("04a+sljQaPXJd/Bl", -1297378864), S.d("j7SHjsGioF5oYzAd8l4qGwr+X4lbbQ==", 2012890699) + Licensing.status());
         return null;
      } else {
         return (GuiScreen)(S.d("1MgNY7UbzE2NHqsAKmSh4w==", -150884727).equals(Snowy.instance.getGuiConfig().style()) ? new DropdownGui() : new ModernGui());
      }
   }

   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      if (tabs == null) {
         tabs = build();
      }

      this.layout();
   }

   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.releaseDrag();

      for (Tab var2 : tabs) {
         for (Setting var4 : var2.allSettings()) {
            var4.unfocus();
         }
      }

      dirty = false;
      Snowy.instance.getConfiguration().save();
   }

   public boolean doesGuiPauseGame() {
      return false;
   }

   private void layout() {
      int var1 = new ScaledResolution(this.mc).getScaleFactor();
      double var2 = Math.min(this.width * 0.85 / 400.0, this.height * 0.85 / 275.0);
      float var4 = Math.max(1.0F, (float)Math.floor(var2 * var1 + 1.0E-4) / var1);
      this.uiScale = Math.max(0.25F, var4 * guiConfig().scalePercent() / 100.0F);
      this.uiW = (int)(this.width / this.uiScale);
      this.uiH = (int)(this.height / this.uiScale);
      this.winW = Math.min(400, this.uiW - 20);
      this.winH = Math.min(260, this.uiH - 20 - 15);
      this.winX = (this.uiW - this.winW) / 2;
      this.winY = (this.uiH - this.winH + 15) / 2;
      this.pageX = this.winX + 8;
      this.pageY = this.winY + 22 + 8;
      this.pageW = this.winW - 16 - 6;
      this.pageH = this.winH - 22 - 16;
   }

   private static GuiConfig guiConfig() {
      return Snowy.instance.getGuiConfig();
   }

   private Tab current() {
      return tabs.get(selected);
   }

   private int maxScroll(Tab var1) {
      return Math.max(0, var1.contentHeight() - this.pageH);
   }

   private void scissor(int var1, int var2, int var3, int var4) {
      GL11.glScissor(
         Math.round(var1 * this.scissorPx),
         Math.round(this.mc.displayHeight - (var2 + var4) * this.scissorPx),
         Math.max(0, Math.round(var3 * this.scissorPx)),
         Math.max(0, Math.round(var4 * this.scissorPx))
      );
   }

   private int ui(int var1) {
      return (int)(var1 / this.uiScale);
   }

   private boolean inPage(int var1, int var2) {
      return Setting.inside(var1, var2, this.pageX, this.pageY, this.pageW, this.pageH);
   }

   private static List<Tab> build() {
      Snowy var0 = Snowy.instance;
      ArrayList var1 = new ArrayList();
      Configuration var2 = var0.getConfiguration();
      final Binds var3 = var0.getBinds();
      Tab var4 = new Tab(S.d("AFaZvwgWGNXRGxdc", -210830780));
      Tab.Module var5 = var4.module(
         S.d("/TqSphdHgL2XBiipCI5xFQ==", 84521425),
         S.d("7NFNHzgUCX3ckCDnG+4rrT8CSEV0XSbOP5kAOL91L0NgMT31M8D7D3sKDL1n+ynHJIoPMJTnlEKOxSrVBZ1ItmKfmooiMqd8HFmW8N9+XcuXhQ==", -370798565),
         null,
         null
      );
      var5.bind = new Setting.Bind(S.d("+vsFdGeV5Eg/+NC00zTT0Q==", 1402226779), var3.clickGui());
      final GuiConfig var6 = var0.getGuiConfig();
      Tab.Section var7 = var5.section(null, true);
      var7.settings.add(new Setting.Slider(var6.scaleProp(), null));
      var7.settings.add(new Setting.Mode(var6.styleProp(), null));
      var7.settings.add(new Setting.Mode(var6.themeProp(), null));
      var7.settings.add(new Setting.Slider(var6.hueProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("aoj+be/MQSA=", -118130256).equals(var6.theme());
         }
      }));
      var7.settings.add(new Setting.ColourList(var6.customColoursProp(), new Runnable() {
         @Override
         public void run() {
            Theme.refresh();
         }
      }).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("7YVsNHIh/tD1Qmxf", 480072135).equals(var6.theme());
         }
      }));
      var7.settings.add(Setting.Toggle.of(var6.snowProp(), null));
      var7.settings.add(Setting.Toggle.of(var6.blurProp(), null));
      var7.settings.add(Setting.Toggle.of(var6.petalsProp(), null));
      var7.settings.add(Setting.Toggle.of(var6.glowProp(), null));
      var7.settings.add(new Setting.Mode(var6.guiFontProp(), null));
      var7.settings.add(new Setting.Mode(var6.listFontProp(), null));
      var7.settings.add(new Setting.Mode(var6.noticeFontProp(), null));
      var7.settings.add(Setting.Toggle.of(var3.toggleSoundProp(), null));
      var7.settings.add(new Setting.Mode(var3.toggleSoundTypeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var3.toggleSoundProp().getBoolean();
         }
      }));
      final Recovered_4 var8 = var0.getAntiPearlConfig();
      final Recovered_6 var9 = var0.getAntiPearlHandler();
      Tab var10 = new Tab(S.d("4Ncc0D3Hx9lIoC2X", 511821032));
      Tab var11 = new Tab(S.d("XKJKLJeCrfiTeasj", 1394082419));
      Tab.Module var12 = var10.module(
         S.d("nu2AUcAfHlkHskt5pJaota7y", 314249067),
         S.d("euhDnRhpmmaHj5NmWwxKHl8GkrIV27ZVXpmA/7ldSm/XCTNFDRNis72X5+x87VZhInCpA8WRHfiUIRbmy2ZW3hyiyFo3dtXuPHO7a56tBMsCVg6AsV4a2Q==", 1478566019),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var8.enabled();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               ClickGui.cfg()
                  .getCategory(S.d("10UJ/u93plysOy4XuMxVPUUMnCxygjIFPcSmHife1MvABQ==", 164866020))
                  .get(S.d("PmqiW/sZ7JLpRxghEWQ=", -1547520698))
                  .set(var1);
               if (!var1) {
                  var9.restoreSlot();
                  var9.reset();
               }
            }
         }
      );
      Tab.Section var13 = var12.section(null, true);
      var12.bind = new Setting.Bind(S.d("ZIkl5Zi6BlnwHpcZ9MVyNQM2", -22078344), var3.antiPearl());
      addCategory(
         var13, var2.getCategory(S.d("LHGoHfiX4GCkM9UrtiOJ4iQ2QMqSFVdkTMDsGAwU7waw6g==", 1547039186)), false, null, S.d("S34UJL8Dp10OhItnc/Q=", -1679853947)
      );
      addCategory(var13, var2.getCategory(S.d("MdLvsvnognDVcGFo1/1iqs+2vFC5RhTB1vxrJdszsC8=", -1222579793)), false, null);
      final h var14 = var0.getDisplace();
      Tab.Module var15 = var10.module(
         S.d("sYajbCJ401d+h2MYe2wVAw==", -1089864943),
         S.d("iy1oPfzG12/I6Bc7alcOklh2v2Fe1bY4rGRxBiaUDNIDqB3yFRryol2Rtt9WipkbG4F0ZFBFYMof1WOcSRIZ3r89Nh59D+2fCDW1BFqDPu8B2w==", 1660099741),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var14.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var14.enabledProp().set(var1);
            }
         }
      );
      var15.bind = new Setting.Bind(S.d("L5P0GBuzMox6nVjSAt0BjA==", -215063362), var3.displace());
      Setting.BoolGetter var16 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("kIRg+EEdJcPXe+OPxvovekoZ", 579574810).equals(var14.directionProp().getString());
         }
      };
      Setting.BoolGetter var17 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("7jHm95Gweik=", 526972243).equals(var14.modeProp().getString());
         }
      };
      final Setting.BoolGetter var18 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("pfnTF2JijmI=", -970128453).equals(var14.modeProp().getString());
         }
      };
      Tab.Section var19 = var15.section(null, true);
      var19.settings.add(new Setting.Mode(var14.modeProp(), null));
      var19.settings.add(new Setting.Slider(var14.blatantDelayProp(), null).shownWhen(var17));
      var19.settings.add(new Setting.Mode(var14.directionProp(), null));
      var19.settings.add(new Setting.Slider(var14.yawOffsetProp(), null).shownWhen(var16));
      var19.settings.add(new Setting.Slider(var14.maxTurnProp(), null));
      var19.settings.add(new Setting.Slider(var14.randomOffsetProp(), null).unit(S.d("IQM=", 1016677956)));
      var19.settings.add(new Setting.Slider(var14.delayProp(), null).shownWhen(var18));
      var19.settings.add(Setting.Toggle.of(var14.autoSprintProp(), null));
      var19.settings.add(Setting.Toggle.of(var14.autoHurtTimeProp(), null).shownWhen(var18));
      var19.settings.add(new Setting.Slider(var14.targetHurtTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var18.get() && !var14.autoHurtTimeProp().getBoolean();
         }
      }));
      var19.settings.add(Setting.Toggle.of(var14.ignoreTeammatesProp(), null));
      var19.settings.add(Setting.Toggle.of(var14.hasKnockbackProp(), null));
      var19.settings.add(Setting.Toggle.of(var14.showDirectionProp(), null));
      final i var20 = var0.getFisherMan();
      Tab.Module var21 = var10.module(
         S.d("7+g8Hjb2HyXlT5/+nJEW8FfR", 829755218),
         S.d("A7vm3bEvqu/oDbzIqFYVGz9VTeGbXJgG9MOQoj7g1nSBO/cd8tQc33L9xYG8YecXVEioiChD7/MJhXmCAzr6QwSpymfWGQ==", 1673697837),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var20.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var20.enabledProp().set(var1);
            }
         }
      );
      var21.bind = new Setting.Bind(S.d("/XjfYEQ1oh9R0DqMusph7X4H", 639189755), var3.fisherMan());
      Tab.Section var22 = var21.section(null, true);
      var22.settings.add(Setting.Toggle.of(var20.facingAwayProp(), null));
      var22.settings.add(new Setting.Slider(var20.facingAngleProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var20.facingAwayProp().getBoolean();
         }
      }));
      var22.settings.add(Setting.Toggle.of(var20.runningAwayProp(), null));
      var22.settings.add(new Setting.Slider(var20.runningSpeedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var20.runningAwayProp().getBoolean();
         }
      }));
      Tab.Section var23 = var21.section(S.d("A3W2FhYnHaM/WpWGQ5w=", -702561131), true);
      var23.settings.add(Setting.Toggle.of(var20.ignoreTeammatesProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.hasKnockbackProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.voidProp(), null));
      final f var24 = var0.getAutoBuffer();
      Tab.Module var25 = var10.module(
         S.d("koo3hVjjEiyG0WmkiLIegJLsn4Edzg==", 2121193095),
         S.d("vVN8sNtpeOc9t9rE7BvupI9Gqh/5XcS5uknDFMsZQNxEHawsV6uIfuuBmMtv2j3kuy5GsK16POTV2KIkgg1WPpPpuryDqYxtYSc2mdOeWN9p+pC6V2w=", -1618053670),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var24.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var24.enabledProp().set(var1);
            }
         }
      );
      var25.bind = new Setting.Bind(S.d("oaIQBKA7cYqeC217iGLx39/USJH+bA==", 316925045), var3.autoBuffer());
      Setting.BoolGetter var26 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var24.risingBufferProp().getBoolean();
         }
      };
      Tab.Section var27 = var25.section(S.d("+8BGuAw1DkaAGSdxO/z1BqNjkRpYoA==", -1147934126), true);
      var27.settings.add(Setting.Toggle.of(var24.risingBufferProp(), null));
      var27.settings.add(new Setting.Slider(var24.risingSpeedProp(), null).shownWhen(var26));
      var27.settings.add(new Setting.Slider(var24.voidDistanceProp(), null).shownWhen(var26));
      Tab.Section var28 = var25.section(S.d("dtKKCD6lFdCtntdJBOg=", -914180856), true);
      var28.settings.add(Setting.Toggle.of(var24.landingCounterProp(), null));
      var28.settings.add(new Setting.Slider(var24.maxTicksProp(), null));
      var28.settings.add(Setting.Toggle.of(var24.releaseOnInteractProp(), null));
      Tab.Section var29 = var25.section(S.d("5XP8lB3dCkGoWLzJ/jo=", 1878583690), false);
      var29.settings.add(Setting.Toggle.of(var24.showProgressProp(), null));
      var29.settings.add(Setting.Toggle.of(var24.showDirectionProp(), null));
      final Recovered_1 var30 = var0.getAimbot();
      Tab.Module var31 = var10.module(
         S.d("bwSVkqEU5sTRxYnY", -1149538368),
         S.d("5NaDy5M0JdEaSNlRKI8vx5IWzEPWiuOyAywNhJvU5C6kfV0RJhyZud1IfNJ40loNZUus86YVayZNvg6meTkyCly8lXp3URyR", 296354622),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var30.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var30.enabledProp().set(var1);
            }
         }
      );
      var31.bind = new Setting.Bind(S.d("3ZmmNBk1GxmUmUoe", -1039617821), var3.aimbot());
      Tab.Section var32 = var31.section(null, true);
      var32.settings.add(new Setting.Slider(var30.fovProp(), null));
      var32.settings.add(new Setting.Slider(var30.rangeProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.adaptiveDrawProp(), null));
      var32.settings.add(new Setting.Slider(var30.turnSpeedProp(), null));
      var32.settings.add(new Setting.Slider(var30.minimumConfidenceProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.ignoreTeammatesProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.requireLeftClickProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.visualiseProp(), null));
      final p var33 = var0.getRodAimbot();
      Tab.Module var34 = var10.module(
         S.d("q49h34zcaGHU7StRDStCBZQhTxA=", 1910386058),
         S.d(
            "0DzIgyhoi2IyNvF7PXcJeB+oH+289618tcL4kBkfMGrE/Ans96z1UJZZHMu/gRqCOyqreRBA5JIKmZAvGbaSn5exUB/7ouBgXH3MYU4lILCFNUi2lAZroDMOYJiL2GcOa4dDkHqrwOW50isO2pRAI/1YH5MBwvS/13veWRiofFbcLElD1E+DfA==",
            1860457480
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var33.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var33.enabledProp().set(var1);
            }
         }
      );
      var34.bind = new Setting.Bind(S.d("aDqpYJv3LpCEuXmrqwzuJ0Sxzxg=", 1791469348), var3.rodAimbot());
      Setting.BoolGetter var35 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("J9rjJXxniaYODzShY/wL6KTb", -1136707183).equals(var33.modeProp().getString());
         }
      };
      Tab.Section var36 = var34.section(null, true);
      var36.settings.add(new Setting.Mode(var33.modeProp(), null));
      var36.settings.add(new Setting.Slider(var33.fovProp(), null));
      var36.settings.add(new Setting.Slider(var33.maxRangeProp(), null));
      var36.settings.add(new Setting.Slider(var33.minRangeProp(), null).shownWhen(var35));
      var36.settings.add(new Setting.Slider(var33.turnSpeedProp(), null));
      var36.settings.add(new Setting.Slider(var33.cooldownProp(), null).shownWhen(var35));
      var36.settings.add(Setting.Toggle.of(var33.autoSwitchProp(), null).shownWhen(var35));
      var36.settings.add(Setting.Toggle.of(var33.notWhileLeftProp(), null).shownWhen(var35));
      var36.settings.add(Setting.Toggle.of(var33.opponentLookingProp(), null).shownWhen(var35));
      var36.settings.add(Setting.Toggle.of(var33.ignoreTeammatesProp(), null));
      final Recovered_0 var37 = var0.getAimAssist();
      Tab.Module var38 = var10.module(
         S.d("o5Q09RZAPHWcZWXR4f9rcsgInKU=", -1236028744),
         S.d("bfu0DuFFWoH4vtkWBdXdC1xPA3SGlrdbGCStiaT6NovTi2R+xQjKhdhxDH3UNM3E2A85DJI8V9cweOzlKNBKjql+1xBY/A/1", -930942560),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var37.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var37.enabledProp().set(var1);
            }
         }
      );
      var38.bind = new Setting.Bind(S.d("DOC5T4mRgKSowfeWnH1/kaYx8wU=", 456904350), var3.aimAssist());
      Tab.Section var39 = var38.section(null, true);
      var39.settings.add(new Setting.Mode(var37.modeProp(), null));
      var39.settings.add(new Setting.Slider(var37.predictionProp(), null));
      var39.settings.add(new Setting.Slider(var37.rangeProp(), null));
      var39.settings.add(new Setting.Slider(var37.fovProp(), null));
      var39.settings.add(new Setting.Slider(var37.speedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("3RCXJguBDFSLhOlS", 491792204).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(Setting.Toggle.of(var37.lockOnVerticalProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("BmgfbzfdlIC6A28l", -2042792672).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.randomizationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("ol6w5dVJLwywP0Ca", -390508227).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Mode(var37.sortProp(), null));
      var39.settings.add(new Setting.Mode(var37.switchModeProp(), null));
      var39.settings.add(new Setting.Slider(var37.switchDelayProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("m5BX3XB8NsM6Fg==", -603015239).equals(var37.switchModeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.multipointHProp(), null));
      var39.settings.add(new Setting.Slider(var37.multipointVProp(), null));
      Tab.Section var40 = var38.section(S.d("bL+w6UKX8DUGU7rZsUdUQadXCV8=", -1655821557), true);
      var40.settings.add(Setting.Toggle.of(var37.holdingWeaponProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireLeftClickProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireMouseMovedProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.disableOnBlockBreakProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ignoreTeammatesProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.silverfishProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ironGolemProp(), null));
      var40.settings.add(new Setting.Mode(var37.behindWallProp(), null));
      final d var41 = var0.getAutoClicker();
      Tab.Module var42 = var10.module(
         S.d("+lpongP3ZE7rNR+1P7cwW9ygrUiRnU46", 654864612),
         S.d("PHaWa5NkC3Dd/uVINfbwPM5UK1I6TrZ6Se4/oUnNXccpn3ieV/fnt5RN+tgjRJ8E2YzB2NTYMwMdjxLSRUwo3GS6cgaO8xZXQPYcIp8OgjKugQ==", -301411488),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var41.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var41.enabledProp().set(var1);
            }
         }
      );
      var42.bind = new Setting.Bind(S.d("rX4dSKg89vyCgZnHZF0btp/HNUXz7l/a", -1626487630), var3.autoClicker());
      Tab.Section var43 = var42.section(null, true);
      var43.settings.add(new Setting.Slider(var41.cpsProp(), null));
      var43.settings.add(new Setting.Mode(var41.patternProp(), null));
      var43.settings.add(new Setting.Slider(var41.aimDelayProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.randomizeProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.exhaustProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.whilstTargetingProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.noHitDelayProp(), null));
      Tab.Section var44 = var42.section(S.d("J4bgnh3NDHla35s/TF1E+JJOemM=", 1065251240), true);
      var44.settings.add(Setting.Toggle.of(var41.breakBlocksProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.holdingLeftProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.notUsingItemProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.clickInInventoryProp(), null));
      final c var45 = var0.getAutoBlock();
      Tab.Module var46 = var10.module(
         S.d("TJlOVUqQ9lsPWqLW43q5tU1C8Ak=", -145397534),
         S.d("LaAMYjuk19REoUigGnsjLzKEQ8e9Zsx6lIgH33mEy6dP/llLmb1gaETG7peHX/Ccv6s7uCO4/rE=", 629368254),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var45.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var45.enabledProp().set(var1);
            }
         }
      );
      var46.bind = new Setting.Bind(S.d("gEJY3dRKup8isaoXP9sdjHnimTM=", -1786251934), var3.autoBlock());
      Tab.Section var47 = var46.section(null, true);
      var47.settings.add(new Setting.Mode(var45.modeProp(), null));
      var47.settings.add(new Setting.Slider(var45.rangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("FBxNg/O7+x4=", 2071923840).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.maxHurtTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("8bVYKV36zDMO+jOKXuGSGVMf", 293784540).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.durationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("GW9ym8f+OvQ=", -1975820835).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.wallHoldProp(), null).unit(S.d("9Y4idQ==", 736415507)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("ebKPNNX/cH8=", -1603076077).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.blockTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("CCEW5b6fCR0=", 1111850462).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.releaseTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("DWFuHX+8eEs=", -2000549984).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.spamRangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("q/Zapr1VWLA=", 1147411748).equals(var45.modeProp().getString());
         }
      }));
      Tab.Section var48 = var46.section(S.d("rzBZELxmBlHDz7RIHjrd9h0v9K4=", -1083798803), true);
      var48.settings.add(Setting.Toggle.of(var45.holdingLeftProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.holdingRightProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.damagedProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.ignoreTeammatesProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notChasingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.onlyWhenTargetingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhenKbProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhileBreakingProp(), null));
      var47.settings.add(Setting.Toggle.of(var45.forceAnimationProp(), null));
      var47.settings.add(new Setting.Slider(var45.randomHoldProp(), null).unit(S.d("B2HYiw==", -174219804)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("+89+Ky2ag+0=", -2144315738).equals(var45.modeProp().getString());
         }
      }));
      final g var49 = var0.getClutchAssist();
      Tab.Module var50 = var10.module(
         S.d("Nf9ZaDkULjM9R3rajAD11pCa4T0nzVMeAoc=", 1512032243),
         S.d("xUdePiw+TDg9o96gOqfizGHzosAq1gIKI/kVxBk3fF2tepuyzl3ouoAWzJdZTpmBQXL04mc3yurBoh4g7+dE/nfseOZmZqBS0vPVUBrA", 619901885),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var49.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var49.enabledProp().set(var1);
            }
         }
      );
      var50.bind = new Setting.Bind(S.d("XNAzXrfamLMx3Fhcpj9F2vISc8Uhc4suulw=", -285901848), var3.clutchAssist());
      Tab.Section var51 = var50.section(null, true);
      var51.settings.add(new Setting.Slider(var49.fovProp(), null).unit(S.d("ofg=", -244795066)));
      var51.settings.add(new Setting.Slider(var49.maxRotationSpeedProp(), null).unit(S.d("Vtw=", -573556131)));
      var51.settings.add(new Setting.Slider(var49.minimumFallProp(), null).unit(S.d("oP8A7ySCSG9eyRT2cNU=", -1638329695)));
      var51.settings.add(Setting.Toggle.of(var49.simulateFutureProp(), null));
      var51.settings.add(Setting.Toggle.of(var49.ladderProp(), null));
      var51.settings.add(Setting.Toggle.of(var49.swapSlotProp(), null));
      var51.settings.add(Setting.Toggle.of(var49.holdingBlocksProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !var49.swapSlotProp().getBoolean();
         }
      }));
      var51.settings.add(Setting.Toggle.of(var49.damagedProp(), null));
      var51.settings.add(Setting.Toggle.of(var49.inAirProp(), null));
      var51.settings.add(Setting.Toggle.of(var49.holdingRightClickProp(), null));
      final s var52 = var0.getVeloBuffer();
      Tab.Module var53 = var10.module(
         S.d("d/LjHBEtnngpqtE0c+TbGmL8h7Kh7g==", -259944062),
         S.d("ERomuZ1S0qV6CWsipyWxom44vlSTeRNaSJ6Sv3hNYzJMNtQoyvzXZIIiP0dvyjiPH9WsEKpCMSxQu96wjo6Q4gs0ASToDHeO", -1393889038),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var52.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var52.enabledProp().set(var1);
            }
         }
      );
      var53.bind = new Setting.Bind(S.d("HWTYi/6zSI6mBX0TeKip249CL23XiQ==", 644461580), var3.veloBuffer());
      Tab.Section var54 = var53.section(null, true);
      var54.settings.add(Setting.Toggle.of(var52.disableOnInteractProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.counterOnReleaseProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showProgressProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showDirectionProp(), null));
      final Recovered_1h var55 = var0.getStasis();
      Tab.Module var56 = var11.module(
         S.d("5CxOjkWNNGTVDMGF", -301025606),
         S.d("nrYv3kvJrTS2yeaupSqesM9j3mopATKYiGvRcCnagz5vf23ggDd6TMOYqLoRIjMKFH7Dhb60Tn6pbkyfjTx+CwyKXoz7cLhiS/E=", 1489562773),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var55.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var55.enabledProp().set(var1);
            }
         }
      );
      var56.bind = new Setting.Bind(S.d("0hQtQ5qqN2GCn9H8", -845836756), var3.stasis());
      Tab.Section var57 = var56.section(null, true);
      var57.settings.add(new Setting.Mode(var55.modeProp(), null));
      var57.settings.add(new Setting.Slider(var55.pulseProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("eqG9Jlh8to/y4w==", 1641539999).equals(var55.modeProp().getString());
         }
      }));
      final v var58 = var0.getVelocity();
      Tab.Module var59 = var10.module(
         S.d("ejPTQzkMJyRb41efMCS7FQ==", -1211776795),
         S.d("BgXdXyMviG5P/gAE9/gh74ZVNvkJIlYvHSdwfk2YSWoq0oyKO9RsrD53ee7RNI6SmkJ8ytJ81xKB3RDj", 1896807348),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var58.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var58.enabledProp().set(var1);
            }
         }
      );
      var59.bind = new Setting.Bind(S.d("5i0hOhf/rtnkjkWHCz+uHg==", 63854031), var3.velocity());
      Setting.BoolGetter var60 = velocityMode(var58, S.d("VKBq3rkfSkwqnQ==", 1227830329));
      Setting.BoolGetter var61 = velocityMode(var58, S.d("YeVGqLWbJIdRofJzjgE=", -1018365818));
      Setting.BoolGetter var62 = velocityMode(var58, S.d("czcls67RtnZDlW1h", 1070800358));
      Tab.Section var63 = var59.section(null, true);
      var63.settings.add(new Setting.Mode(var58.modeProp(), null));
      var63.settings.add(new Setting.Mode(var58.intaveModeProp(), null).shownWhen(var62));
      var63.settings.add(Setting.Toggle.of(var58.reduceProp(), null).shownWhen(var60));
      var63.settings.add(Setting.Toggle.of(var58.jumpResetProp(), null).shownWhen(var60));
      var63.settings.add(Setting.Toggle.of(var58.forceReduceProp(), null).shownWhen(var61));
      var63.settings.add(new Setting.Slider(var58.reduceTicksProp(), null).shownWhen(var61));
      var63.settings.add(Setting.Toggle.of(var58.hitWhileBlockingProp(), null).shownWhen(var61));
      var63.settings.add(Setting.Toggle.of(var58.hardResetProp(), null).shownWhen(var61));
      var63.settings.add(Setting.Toggle.of(var58.autoSprintProp(), null).shownWhen(var61));
      var63.settings.add(new Setting.Slider(var58.chanceProp(), null).unit(S.d("3YA=", 1464713363)));
      Tab.Section var64 = var59.section(S.d("Z3VxttqrrpR5M5CAzNgRhfisreg=", -1053265029), false);
      var64.settings.add(Setting.Toggle.of(var58.requireRangeProp(), null));
      var64.settings.add(new Setting.Slider(var58.rangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var58.requireRangeProp().getBoolean();
         }
      }));
      var64.settings.add(Setting.Toggle.of(var58.requireWeaponProp(), null));
      var64.settings.add(Setting.Toggle.of(var58.requireForwardProp(), null));
      var64.settings.add(Setting.Toggle.of(var58.requireLeftClickProp(), null).shownWhen(var61));
      final Recovered_1a var65 = var0.getGhostHand();
      Tab.Module var66 = var11.module(
         S.d("8u3L3pOiUjS6p60Z4tBTh0dP4zw=", 1549637074),
         S.d(
            "lzfWJvZv9YkMSHITjmt3XS1mmlI+wWoiWSDnS8AKVZZjSryjWToDHeEkVf2XGHQKTCxVfgUSpnsJezdISrIJB4L19ctbX5fJSLgxgFMl/WSsZ+H8r3YGRKUBbli+0qeNOSZY2E7bvQnldA==",
            -808348290
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var65.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var65.enabledProp().set(var1);
            }
         }
      );
      var66.bind = new Setting.Bind(S.d("9eOQlAJMubJIkepBvTTtCbDfsws=", 1681627169), var3.extraKey(S.d("DkL6M5KRgljFefxu+qgtTusyyQk=", 2057173438)));
      Tab.Section var67 = var66.section(null, true);
      var67.settings.add(Setting.Toggle.of(var65.requireUseProp(), null));
      var67.settings
         .add(
            new Setting.Grid(
               S.d("pE4JyKl73JN11MBMDuo=", 1812300460),
               S.d("3kyCgj4wB0K6Cm0afZydauADPuoqNmhNkQRuzoIJMFX6xBsg/TJGoNDVqF9fb+3zk9G9HAtPXuBU7pWwWJhZCm+r7hFXXmsTAB/y6Nht35DVwnDTfnE9t/KF", -1325977347),
               new String[]{
                  S.d("VjoTwtKPn6k=", 1544108787), S.d("YbP7tcI1q2k=", 1257042896), S.d("cZoHL/+3ic10EQ==", 208329729), S.d("9hBxMUxlBwwe6A==", -1955405082)
               },
               Recovered_1a.CATS,
               Recovered_1a.ITEMS,
               var65.gates(),
               null
            )
         );
      Tab.Module var68 = var10.module(
         S.d("bKqFkXkwTaNCKgvP0m8=", 1965770858),
         S.d(
            "8rVkoUxfUYgGTMRs47MJT48SuOzeuBK+kEPGJt/H4IfUWfS42svtF69UHpX+D+Uo+shWZDQiBjrcj1UbFy3dkgs0qe45HHrHLl2k0ZOtOo4Q6OMY7NMozef9FtfCGb2SOPJgU/CJthbWWSsjCYaeud28pIiKTFM5NLDZjquVgaE=",
            1517515862
         ),
         null,
         null
      );
      Tab.Section var69 = var68.section(null, true);
      var69.settings.add(Setting.Toggle.of(Weapons.fistProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.swordsProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.axesProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.sticksProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.knockbackProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.pickaxesProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.shovelsProp(), null));
      var69.settings.add(Setting.Toggle.of(Weapons.rodsProp(), null));
      var69.settings.add(new Setting.TextList(Weapons.othersProp(), new Runnable() {
         @Override
         public void run() {
            Weapons.listChanged();
         }
      }).noun(S.d("ZVR106hSi4526kCt", -261475828)).unique());
      order(
         var10,
         S.d("cjZ/Ef+TkIMu7RP8+ysTog==", -1568393551),
         S.d("Ro2yBbjqo1T4jMPyXYdS3DbO", -2096847702),
         S.d("o05SrMx9ARKQVTvR", 1191179229),
         S.d("LhBlu6anWbWY13sVQs6x594Vsag=", -1499330348),
         S.d("rBdr7ib4s/YWqMbpEbaW3nkKE2E=", -1484283642),
         S.d("ywtM4qKkLW+hudXJnzKuDoqcBLrYQZEq", -366782783),
         S.d("Pn6CSbCOiTjL41TUB9IpQ34/k1M=", -762298833),
         S.d("8Ozu+0dZ0flI/WYaxLqWmA==", -996713223),
         S.d("5ke3T05YG6sN+6dRegyQaid9", 1148919591),
         S.d("SFBYSqydYcGSdMR7Ffv7INBBe5BaIw==", 1491772686),
         S.d("biJBchDA+nKkKx97WMZAFZF7PZIwng==", 1030840551),
         S.d("sRmFc0zmdtIxMzP5upQ+/CbMNvdAJKosPfI=", 1058484400),
         S.d("JcAWaRiTk8tcf3EZvJw=", -639051347)
      );
      var1.add(var10);
      var1.add(var11);
      final Recovered_1p var70 = var0.getEntityDistanceConfig();
      final Runnable var71 = new Runnable() {
         @Override
         public void run() {
            var70.sync();
         }
      };
      Tab var72 = new Tab(S.d("fzUqKuy8SOqCs9tY", -2003299360));
      final Recovered_1j var73 = var0.getAntiInvis();
      Tab.Module var74 = var72.module(
         S.d("aFdcISsST+w+AbocuIIVCRqyFHU=", -380145849),
         S.d("JE6OVcyAw2V6gZGWGoD0rAQBkS4UPR8EjXZWPiA6fksKwfAQUK6nxAGum+6qq6pw", -1800051444),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var73.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var73.enabledProp().set(var1);
            }
         }
      );
      var74.bind = new Setting.Bind(S.d("9L4L1DX1B5XFj5M4Brxp4R7N77w=", -791888266), var3.antiInvis());
      final Recovered_1z var75 = var0.getNickHider();
      Tab.Module var76 = var72.module(
         S.d("28qb+IYUh4doFRQzaYDAYeN7mo8=", -381212067),
         S.d(
            "UuEZpHdYxAkOc4OHTS3XvbEoyobuOijP7J6UuzbA5nyqpM1/0wji1FFVMfg7SG8KXhy+lNqDdcUO9KWzqWbBwJYy2rBjyusha+r86oipdkvF2vndSrdFZuQeP3Z7MnfeFbAFOw==",
            873279305
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var75.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var75.enabledProp().set(var1);
            }
         }
      );
      var76.bind = new Setting.Bind(S.d("Ubo+korfaE4ZW738/tkRtbydWaE=", -1500945538), var3.nickHider());
      Tab.Section var77 = var76.section(null, true);
      var77.settings.add(Setting.Toggle.of(var75.hideGameIdProp(), null));
      var77.settings.add(Setting.Toggle.of(var75.hideLevelProp(), null));
      var77.settings.add(new Setting.Slider(var75.shownLevelProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.hideLevelProp().getBoolean();
         }
      }));
      var77.settings.add(new Setting.Slider(var75.shownFillProp(), null).unit(S.d("psc=", 551896541)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.hideLevelProp().getBoolean();
         }
      }));
      var77.settings.add(Setting.Toggle.of(var75.customNameProp(), null));
      var77.settings.add(new Setting.Text(var75.nameProp(), false, null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.customNameProp().getBoolean();
         }
      }));
      var77.settings.add(Setting.Toggle.of(var75.originalSkinProp(), null));
      var77.settings.add(new Setting.Text(var75.skinNameProp(), false, null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !var75.originalSkinProp().getBoolean();
         }
      }));
      final Recovered_1x var78 = var0.getPacketLossDetect();
      Tab.Module var79 = var72.module(
         S.d("2yz6rQ1K0RKPrwFzZh7PMkSK02Fz0q3yAuOTmU1wlVuqYv1W", 1198662052),
         S.d("L67SulXmKz+dEEY+zkSCDw+HIKxSpRIqjTlSko05joJq+nLNLg1iT5cVU8YBMS2TZm/UIZ/zuQktNvVMI1B32lTGtPcWNcJa5q8g6A0bHqziRmqgSw5FTg==", 969475059),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var78.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var78.enabledProp().set(var1);
            }
         }
      );
      var79.bind = new Setting.Bind(S.d("SNHxRs/vweVJZjVOdIgq1vVt73LZSfN+TAssFy5Tb5zz3dSP", -1639097441), var3.packetLossDetect());
      Tab.Section var80 = var79.section(null, true);
      var80.settings.add(new Setting.Slider(var78.highLatencyProp(), null));
      var80.settings.add(Setting.Toggle.of(var78.ignoreLimboProp(), null));
      var80.settings
         .add(
            new Setting.Button(
               S.d("6+Zl4+u19tcp26nx0ZTJOUEAZPrhMdE5", 1177474860),
               S.d("rxflLUVeHhgkvWoPaBdmQoqslkrvQI8rUGv9kQKoiHwtIh9Yy4hi0LILjbdNRD/F8MAAYRUcHdcWwHurs0+D1g==", 1621877302),
               S.d("XaeiHuOXmaw=", -1841977105),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var78, S.d("d9RcIywu7fYhZMUqNN2eR0jYT6hlqg6pOir+uC9rK4FM81mi", -1619249561)));
                  }
               }
            )
         );
      final Recovered_1m var81 = var0.getBuildLimit();
      Tab.Module var82 = var72.module(
         S.d("bGilSd7d2gqry/ZlHh5boS6yr4+q5Q==", -2012407508),
         S.d(
            "guhkrxuaAoVQhQMX85WbdqNtMx2Zsd8PaPnWtQro0BiW4kt1wjYbHvTzQfpc041usZixrFrvAnzhj99huge6XIBuCQmHX39G9dPjhp1LsdcFnmvcKrM4Xs/s8iEwrFab6TmTIA==",
            -2008252338
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var81.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var81.enabledProp().set(var1);
            }
         }
      );
      var82.bind = new Setting.Bind(S.d("p4mgipczq3D1lbmmXK9aj+OEWmOCsg==", -768478319), var3.buildLimit());
      Tab.Section var83 = var82.section(null, true);
      var83.settings.add(Setting.Toggle.of(var81.effectProp(), null));
      var83.settings.add(Setting.Toggle.of(var81.hudProp(), null));
      var83.settings
         .add(
            new Setting.Button(
                  S.d("nHE09jSGZnQ/bnLbv1gYxkp7m/ncaCSJ", 621974362),
                  S.d("8HT6EFZi/B3rcjvTKBEItt262oX20UQgRi3oqzmGU0MXvdW/KrBkYresIM1dYYjBcJwWj1mBA+2sYbej/gfwz3UASHpZQ1Uf", 215856720),
                  S.d("3Vjf7f/rEuo=", -745016120),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.getMinecraft();
                        var1.displayGuiScreen(new HudEditor(var1.currentScreen, var81, S.d("2ZZcAzTrW3UhSHuJZ3ohlZ7yt/rAQw==", -557752911)));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var81.hudProp().getBoolean();
                  }
               })
         );
      final Recovered_24 var84 = var0.getTrajectories();
      Tab.Module var85 = var72.module(
         S.d("GppsnKoy3JWmYXgiBbZUrjyEg6f0+ocP", -2068102627),
         S.d("1qgNqNIMZQwb1+yhmrMxBzszBDE0UoWWL61+OYwE9liJbbYLpNR4pX3OtPh1g+jK/93jJ0s9z50VU/VaX0a+VJAvapuuiYH2AQDtMS9FcZIa7vqFFeZWbZ8lRQCOEQ==", -46593060),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var84.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var84.enabledProp().set(var1);
            }
         }
      );
      var85.bind = new Setting.Bind(S.d("6r9yyvXNxHsWO+EZRovGCyyp/GuJadB6", 1139256873), var3.trajectories());
      Tab.Section var86 = var85.section(S.d("RcfQ/V0jo6Tz8Q==", 1354631146), true);
      var86.settings.add(Setting.Toggle.of(var84.heldItemProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.fireballsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.pearlsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.arrowsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.eggsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.snowballsProp(), null));
      Tab.Section var87 = var85.section(S.d("qORlrS4tILGTfP9LmiY=", -1882005684), false);
      var87.settings.add(new Setting.Slider(var84.thicknessProp(), null));
      var87.settings.add(new Setting.Slider(var84.pathOpacityProp(), null));
      var87.settings.add(Setting.Toggle.of(var84.explosionProp(), null));
      Setting.BoolGetter var88 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var84.explosionProp().getBoolean();
         }
      };
      var87.settings.add(new Setting.Slider(var84.explosionSizeProp(), null).shownWhen(var88));
      var87.settings.add(new Setting.Slider(var84.explosionOpacityProp(), null).shownWhen(var88));
      var87.settings.add(Setting.Toggle.of(var84.landingPointProp(), null));
      var87.settings.add(Setting.Toggle.of(var84.collisionTimerProp(), null));
      Setting.Colour.Edited var89 = new Setting.Colour.Edited() {
         @Override
         public void edited(Property var1, String var2x) {
            String var3x = Recovered_3j.normaliseColour(var1.getString());
            var1.set(var3x != null ? var3x : var2x);
         }
      };
      var87.settings.add(new Setting.Colour(var84.entityLandingProp(), var89));
      var87.settings.add(new Setting.Colour(var84.wallLandingProp(), var89));
      var87.settings.add(new Setting.Colour(var84.groundLandingProp(), var89));
      Tab.Module var90 = var72.module(
         S.d("PeyO0viv5QkddB7IMPGWsqdCcobNPgVnB3Q0YQw4W68MjZGbhHwaQELQYwc=", -133147144),
         S.d("NPk56f6TiwgMju3MGTbdcxI8CEJRYbl0j00M0QNc8MoyUJlmhiPB8x3o4kz+NDq9UXqVIXcW7eJvAmVpxj05MHSrJ52wma9k", -610200699),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var70.getEnabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var70.getEnabledProp().set(var1);
               var71.run();
            }
         }
      );
      Tab.Section var91 = var90.section(null, true);
      var90.bind = new Setting.Bind(S.d("0A4ldHayIywO4lLI2FcdpqfrwvU7fTDIlBVHPvAYWT2RzuF0PYns21cpS7o=", -1267984831), var3.renderDistance());
      var91.settings.add(new Setting.Slider(var70.getRenderDistanceProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPlayersProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getResourcesProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getFireballsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPearlsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getOthersProp(), var71));
      final Recovered_1k var92 = var0.getTimerWaterBeacon();
      Tab.Module var93 = var72.module(
         S.d("fa0y/7OuXBOOJe7lgrDrMnP6qvWsK7XnvGn/ymQwJBLvJ5ui", -1034149893),
         S.d(
            "6bEwY/vwWM/hIg7JYTRPdHqfKpz21HetJnSUOKqjcvGTd9V4CgyUfuerPmGvc6IY1swAiXhMXCHKJK0RPaJ6uY0rsU+BGTvOIXKl2qSpDyAalIvhRbkrBbBGiWJ9vCZXpeBObSvX",
            1431074980
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var92.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var92.enabledProp().set(var1);
            }
         }
      );
      Tab.Section var94 = var93.section(null, true);
      var93.bind = new Setting.Bind(S.d("Z9eJpqRYP0AixJ0XfVHo4ahc2F8Vcv7nRppyMOm1DnF1bkle", -156373013), var3.timerWaterBeacon());
      var94.settings.add(new Setting.Slider(var92.maxYProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.inVoidCheckProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.useBuildLimitProp(), null));
      final ModuleHud var95 = var0.getModuleHud();
      Tab.Module var96 = var72.module(
         S.d("Yfczd97LTlUYKWK3vT7PzqAl", -270134705),
         S.d("A1Cl1E7/3ROYGCs+Z4ogE8eHwdlxu5FIOfe72L0obWqncB/8S/O14KNMlVORFvIq3ZbSX0CZ8Q6tqPSvbQyKALz9QXSWTlEB", 1875885342),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var95.listEnabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var95.listEnabledProp().set(var1);
            }
         }
      );
      var96.bind = new Setting.Bind(S.d("idLW6zgAEQYOqbVZ3pYY26iv", 1417182236), var3.extraKey(S.d("MXaMTfB+J79L1ntFMrfBcv0m", 1253641954)));
      Tab.Section var97 = var96.section(null, true);
      var97.settings.add(new Setting.Mode(var95.listColourProp(), null));
      var97.settings.add(new Setting.ColourList(var95.listCustomColoursProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("ZcZHAUp8b5rHX/wQ", -700315209).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listSpeedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("CNt2Eqnpir43kA==", -687018598).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listScaleProp(), null));
      var97.settings.add(new Setting.Slider(var95.listBgOpacityProp(), null).unit(S.d("j5k=", 1956915325)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            String var1 = var95.listStyleProp().getString();
            return S.d("O7I/ESB+1ERbEQ==", 1448993439).equals(var1) || S.d("R88ONWxlrzop2w==", 632434561).equals(var1);
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listSpacingProp(), null));
      var97.settings.add(Setting.Toggle.of(var95.listGlowProp(), null));
      var97.settings.add(new Setting.Mode(var95.listStyleProp(), null));
      var97.settings.add(Setting.Toggle.of(var95.listSuffixProp(), null));
      var97.settings.add(Setting.Toggle.of(var95.lowercaseProp(), null));
      var97.settings.add(Setting.Toggle.of(var95.listRoundedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            String var1 = var95.listStyleProp().getString();
            return S.d("84h2g/srI3i1rQ==", -587848179).equals(var1) || S.d("I6lZCpw4jxfL7g==", -502852796).equals(var1);
         }
      }));
      var97.settings
         .add(
            new Setting.Slider(var95.listRoundingProp(), null)
               .unit(S.d("SN8=", -1734878563))
               .shownWhen(
                  new Setting.BoolGetter() {
                     @Override
                     public boolean get() {
                        String var1 = var95.listStyleProp().getString();
                        return var95.listRoundedProp().getBoolean()
                           && (S.d("lwyIH4KK7+66ZA==", -1272793570).equals(var1) || S.d("xBTsqntt8kAm4w==", -2103219726).equals(var1));
                     }
                  }
               )
         );
      var97.settings
         .add(
            new Setting.Button(
               S.d("xHWZ7Ubi7LsbP1rV3HFB6SRHZkbi97+l", 612774130),
               S.d("pHYYQT8jakvhs6rdVh0exbRJr9uwzKdAR1C4zRs64LIvDchljCmjD7PxKfzF+gvBJrs=", 737655149),
               S.d("QuifC1XwP5E=", -879612336),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var95.LIST, S.d("v9UF6LeurgovhiXEiRV0rOOk", 799294085)));
                  }
               }
            )
         );
      Tab.Module var98 = var72.module(
         S.d("oSRkZgvRfPNwb1m6xsCY5qIhXrzL8IsGt5s=", -370468744),
         S.d("Y+3uZw+M8YRSNGxboujhV0Ub2XyL5LIaiX0eDdi9vKm6Km81AEdMi/g5Ho9bbJTYL/GH+wwVl/RRaN5uuMc1Z8/U", -1431645079),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var95.noticesEnabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var95.noticesEnabledProp().set(var1);
            }
         }
      );
      var98.bind = new Setting.Bind(
         S.d("J9PxOrhMDYV8Ixty17Q5S8C6jF9nHdAhq/c=", -902879788), var3.extraKey(S.d("UXFnWFZX1fNKP+K7GfhvPeAmu5sRc02ikiA=", 1937395931))
      );
      Tab.Section var99 = var98.section(null, true);
      var99.settings.add(new Setting.Mode(var95.noticesStyleProp(), null));
      var99.settings.add(new Setting.Slider(var95.noticesScaleProp(), null));
      var99.settings.add(Setting.Toggle.of(var95.noticesBackgroundProp(), null));
      var99.settings.add(new Setting.Slider(var95.noticesDurationProp(), null));
      var99.settings.add(Setting.Toggle.of(var95.noticesFollowListProp(), null));
      var99.settings.add(Setting.Toggle.of(var95.toggleChatProp(), null));
      var99.settings.add(new Setting.Mode(var95.chatPrefixProp(), null));
      var99.settings
         .add(
            new Setting.Button(
               S.d("jJHUp3k7iAlp7BLNBn2wsWE/JVpEUj4c", -1260056016),
               S.d("L64Y0eD9l44U3tFjmOnV8AG+YXtwOdx5PXEB5ZKEzd7THkIR7vbFsIgTPfl769kF1n2FW1qToSOfmkPW1yd5key4TEQ=", -495901180),
               S.d("XS9wDM8z7eM=", -1808097367),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var95.NOTICES, S.d("csZb6VQPrHUy/57RuA2gX5amdJ1npN0I61g=", 1287679790)));
                  }
               }
            )
         );
      Tab.Module adjustTarget = var72.module("Target HUD", "Show the OpenAdjust style target panel.", new Setting.BoolGetter() {
         @Override public boolean get() { return var95.targetHudProp().getBoolean(); }
      }, new Setting.BoolSetter() {
         @Override public void set(boolean enabled) { var95.targetHudProp().set(enabled); }
      });
      final Recovered_1l var100 = var0.getBedESP();
      Tab.Module var101 = var72.module(
         S.d("tWOMPFYBTa3aBZMG", 617068148),
         S.d("aSGaZHCrPeIDCcZnDv+nVjeSOU2vA59pgMcUNLM4HavJ6XV0J7s890uA1Q1seuCvLYfFXl15YJYZxC6TVY8YhPVavgS7p0GQpgybRLshScq0LyTazeI5dae5SAE=", -811798423),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var100.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var100.enabledProp().set(var1);
            }
         }
      );
      var101.bind = new Setting.Bind(S.d("vk0gX6HPmRf9+tVZ", 1985921625), var3.extraKey(S.d("rS8QYG2RUAJ5ICbg", 1501408265)));
      Tab.Section var102 = var101.section(null, true);
      Setting.BoolGetter var103 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var100.bedOutlineProp().getBoolean() || var100.bedFillProp().getBoolean();
         }
      };
      Setting.BoolGetter var104 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var100.bedFillProp().getBoolean();
         }
      };
      Setting.BoolGetter var105 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var100.obsidianProp().getBoolean();
         }
      };
      Setting.BoolGetter var106 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return (var100.bedOutlineProp().getBoolean() || var100.bedFillProp().getBoolean()) && !var100.themeColourProp().getBoolean();
         }
      };
      Setting.BoolGetter var107 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var100.panelProp().getBoolean();
         }
      };
      var102.settings.add(Setting.Toggle.of(var100.gapsProp(), null));
      var102.settings.add(Setting.Toggle.of(var100.bedOutlineProp(), null));
      var102.settings.add(Setting.Toggle.of(var100.bedFillProp(), null));
      var102.settings.add(new Setting.Slider(var100.fillOpacityProp(), null).shownWhen(var104));
      var102.settings.add(Setting.Toggle.of(var100.themeColourProp(), null).shownWhen(var103));
      var102.settings.add(Setting.Toggle.of(var100.obsidianProp(), null));
      Setting.Colour.Edited var108 = new Setting.Colour.Edited() {
         @Override
         public void edited(Property var1, String var2) {
            String var3 = Recovered_3j.normaliseColour(var1.getString());
            var1.set(var3 != null ? var3 : var2);
         }
      };
      var102.settings.add(new Setting.Colour(var100.gapColourProp(), var108));
      var102.settings.add(new Setting.Colour(var100.bedColourProp(), var108).shownWhen(var106));
      var102.settings.add(new Setting.Colour(var100.obsidianColourProp(), var108).shownWhen(var105));
      Tab.Section var109 = var101.section(S.d("iNcT3FsYeGf/vQ==", 40175530), true);
      var109.settings.add(Setting.Toggle.of(var100.panelProp(), null));
      var109.settings.add(Setting.Toggle.of(var100.allLayersProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.showCountProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.panelBackgroundProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.onlyToolsProp(), null).shownWhen(var107));
      var109.settings
         .add(
            new Setting.Button(
                  S.d("KdwvPZm43BDg5Nrf7iZUYR4x2Ls=", 736161995),
                  S.d("Dc1pZbuLPX3wwbYDcg7df1xIWmQFFyGWRpdIX1kFPa/2VHNBVYz+6UiucnY3agkeRvs/6x8XHWA0YkxquEE5CZnLI3pVOHHF6ryKnYUSCJVqQ1rjx4RvgA==", 1746130730),
                  S.d("+0azEEf1FIk=", -1247957470),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.getMinecraft();
                        var1.displayGuiScreen(new BedPanelEditor(var1.currentScreen));
                     }
                  }
               )
               .shownWhen(var107)
         );
      final Recovered_21 var110 = var0.getPotionHud();
      Tab.Module var111 = var72.module(
         S.d("9k+xFNtJQYhLKbY0fBhxpwBeuhY=", 1665536886),
         S.d("So8FH573C2yUgiCE/7umFW5vc6xQ4IG+i4gSGDuT2m0QHNflyTPfhoJbAcb151p3j+Hwlhl5gu+AicqMkz8oekjWPavr/E0vjyCDfA==", -934803414),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var110.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var110.enabledProp().set(var1);
            }
         }
      );
      var111.bind = new Setting.Bind(S.d("KFBO37QPGtsGbSre1VYUvA/M4vM=", 1034519733), var3.extraKey(S.d("j+t6CF3d64ka51w5Y4Yk9rstf60=", -1097674762)));
      Tab.Section var112 = var111.section(S.d("GfF41na4/Yg=", -1385495889), true);
      var112.settings.add(Setting.Toggle.of(S.d("nykPypg72As=", -675740954), var110.showIconProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("h+y3lDKLpbk=", -779845558), var110.showNameProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("vDziG0NTf+GP9w==", -136826018), var110.showLevelProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("zu7IcLi2C2A=", -719401277), var110.showTimeProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("DrzLjEzP2bMLW3KDFY4TObnaGnM=", -1818703981), var110.backgroundProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("b1RPzschAAk6iaGP3waYXRTIVqywTQ==", 118934558), var110.nameInColourProp(), null));
      var112.settings.add(new Setting.Slider(S.d("KcwRveVvPD35iA==", -1551913136), var110.scaleProp(), null));
      var112.settings
         .add(
            new Setting.Button(
               S.d("VNJPw7SHIhtfT00P8i5hug==", 286912419),
               S.d("faXYdDQXaaAul2vf59ZBHoofnaQTntakcZ2FUuhQIP9w5g4jJWmF3Zik1/YiuLuic2tDZB+3gjhuQhRFH4fdjQ==", 197631963),
               S.d("OV2fdfzJ4f0=", -748382113),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var110, S.d("40turC2F5pa7oXpXkEKMES+zjck=", -455068471)));
                  }
               }
            )
         );
      var112.settings.add(Setting.Toggle.of(S.d("UVfdk0Ae/excmQ==", -1687315100), var110.listSpeedProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("ZltSfm1RQ3U=", 21853439), var110.listJumpProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("beWNxJpj5oYLzA==", 2008001443), var110.listRegenProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("Vg9e6nlByMR0VevbWZM=", 416129416), var110.listFatigueProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("WxXA0azr7NdEwQ==", -1639613549), var110.listInvisProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("ex9RL5jnSHc=", 564788915), var110.listMilkProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("yG8CGnQaGtIVow==", 2066014828), var110.listOtherProp(), null));
      Tab.Section var113 = var111.section(S.d("cDRSYIVJgWNNk9wJOrJI7v5E", 1004380149), false);
      var113.settings.add(Setting.Toggle.of(S.d("LDcfrPglFhBw0+Y33x5+NCdM", 618161730), var110.crosshairProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("FITkHwPPZPOp9CMNohY=", -545699712), var110.crColorsProp(), null));
      var113.settings.add(new Setting.Slider(S.d("AcBCZQQsXa/Mclzz", -1829157125), var110.crBelowProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("O1VywuW48C9PDQ==", 1476107450), var110.crSpeedProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("R9CP7Ekh0rA=", 1651682942), var110.crJumpProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("hJPjISMMG95w3Q==", -300401410), var110.crRegenProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("lYUys8zxcSF42FE2aLU=", 1714303292), var110.crFatigueProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("aTJumPCAwlIaJg==", -268877905), var110.crInvisProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("9+wovF1+dDc=", -2072637303), var110.crMilkProp(), null));
      order(
         var72,
         S.d("l+SmqNhtSFG1kOiQ9bKlAX9TXQ9noFw9", -1572158511),
         S.d("T3RlRK8GNziGwIudX3iIh7kxw9E=", 601215587),
         S.d("Q3VoPEThnwRe4Tb3/1VBNA1kpXFv2g==", -1929352497),
         S.d("81dAu6T2ONR29xBx", -528331115),
         S.d("15EJ/1Lc2K+/3Exk4d9ifb/90Zo=", -1186873573),
         S.d("b7KgJGYDw1xvQFy0mqIVCIdP", -515483820),
         S.d("6Y9mUyJzxc2GERsghN4Xo7hxOYZIpJjhunM=", 930002626),
         S.d("Sg0xu2c1xxUG01S7ckcI0zCt2lg=", -867814449),
         S.d("QgWJX7so0mkJMPk7+OhBR975SVsOWj1VFLLtlm1fBOxYgPiW", 1157557297),
         S.d("BSM49BYWpzULfYE2M7Mios0s3lyiigozfkCssejBDybc0yML", 980569413),
         S.d("hEsskewXoMZ+Iu1kPAZjCjSdJFeXIV8TcMsWnNY1Ls8eLV3YXCSs450jsWk=", 638821559)
      );
      var1.add(var72);
      final Recovered_3b var114 = var0.getOverlayManager();
      Runnable var115 = new Runnable() {
         @Override
         public void run() {
            var114.reloadKeysFromConfig();
         }
      };
      Tab var116 = new Tab(S.d("GaoWc6xrZAq7iVomXpI=", -483441762));
      Tab.Module var117 = var116.module(
         S.d("axPLde+EP2G868SZY5s=", -1169581168),
         S.d("Pmle+Ifx9G6SolJsb70o6eziypmN+yZijHC6d/t7AmRVrV2eNhjPuXtHYLvInA==", 1297099936),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var114.isOverlayVisible();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               if (var1 != var114.isOverlayVisible()) {
                  var114.toggleOverlayVisible();
               }
            }
         }
      );
      var117.bind = new Setting.Bind(S.d("GsVOggykc4OxMIO51Mw=", -1841325705), var3.overlay());
      addCategory(
         var117.section(S.d("cwmOrl3tyx2m7/3YFoPoVw==", -1798399700), false),
         var2.getCategory(S.d("o0AkErlDa9nueB+8eblae8bmh4+rdkZ3", -1205701615)),
         true,
         var115
      );
      Tab.Section var118 = var117.section(S.d("9ImSyDLQA9OlRsPT5x8=", -1284166099), true);
      addProperty(
         var118,
         var2.getCategory(S.d("vQrSeDDGmbQIa2M6wka3v5FUan2AVfEuuZ5vRzIk", -815860297)).get(S.d("KBYsmYOhiCuzyV8rYU9KE0Mo8A04PNWI", -819086555)),
         false,
         var115
      );
      addCategory(
         var118,
         var2.getCategory(S.d("hBvvrWOf71xTSGomLsqpbmpJA+RP+TY5m05qkwr5", -187452068)),
         false,
         var115,
         S.d("gzUnOv52s5JOnPsoJoL19J64ZsAtDwDo", -391786896)
      );
      addCategory(
         var117.section(S.d("IJ4e7pZUavl9PIMaiBQ=", -1531060307), false),
         var2.getCategory(S.d("mFh0HWl8hKSQlrSQxjBYw05r5hi6upFwWjUi7Jdx", 1253468093)),
         false,
         var115
      );
      final Recovered_35 var119 = var114.getConfig();
      Tab.Section var120 = var117.section(S.d("AU1bD6azSJYq2Hz096IYyOqbnoI=", 1553903002), false);
      var120.settings.add(new Setting.Mode(var119.themeProp(), new Runnable() {
         @Override
         public void run() {
            var119.applyTheme();
         }
      }));
      Setting.Colour.Edited var121 = new Setting.Colour.Edited() {
         @Override
         public void edited(Property var1, String var2) {
            var119.colourEdited(var1, var2);
         }
      };
      ConfigCategory var122 = var2.getCategory(S.d("WbQgvDNmd730yXg2Pjy22mo36gPz8Rc7MdssOcDX/0zo7Ijn", -866081969));
      var120.settings.add(new Setting.Colour(var119.backgroundColourProp(), var121));
      var120.settings.add(new Setting.Slider(var122.get(S.d("MnYQedkvkj83yF1Y8WqDFEVgsAoIneMupw87dG5SytNxJ0Nf", 1556517349)), new Runnable() {
         @Override
         public void run() {
            var119.colourEdited(null, null);
         }
      }));
      var120.settings.add(new Setting.Colour(var119.headerColourProp(), var121));
      var120.settings.add(new Setting.Colour(var119.borderColourProp(), var121));

      for (String var126 : new String[]{
         S.d("LOvVW1+6juffk4khv0a1/bgog4iCSnl8", -2047042312),
         S.d("8CdmQJFeSSuULU7PUZHEIsxgM22G1unvDxk=", 1625183854),
         S.d("6p1CTo1c0tDu0CW5Jt+G0N2Y", -1248958472)
      }) {
         addProperty(var120, var122.get(var126), false, var115);
      }

      var120.settings
         .add(
            new Setting.Button(
               S.d("BSa9DjIJB1/YMbLqKkfZSQ==", -2800812),
               S.d("ThtLqCbR083SPGF12mu00S707gnH6v8F7YuNTHDoYL36i2Ju729mIR3yDONiwfsU+MbTCOTgsIs=", 2129289509),
               S.d("9Ia2IGYBw9k=", 2005028133),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new OverlayEditor(var1.currentScreen, var119));
                  }
               }
            )
         );
      overlayTab = var116;
      overlayModule = var117;
      overlayAppearance = var120;
      final Recovered_44 var210 = var0.getTabStats();
      Tab.Module var211 = var116.module(
         S.d("fHoOt8GBmGtPIpzT7P9BR4X9", 483156737),
         S.d("rAZj9ASka/MJiUD/ftFDiC2pfUBXwEO7aGefMtibvp2mHiqSMIkU1vQzLwtyVy2ZfI11b+Lbz8dTA7hCg0SS8qU60y+TJJaAwz9fFcItR7zgzewgIkPX+g==", 249167021),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var210.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var210.enabledProp().set(var1);
            }
         }
      );
      var211.bind = new Setting.Bind(S.d("PQw29mRdOjFHOjyR7WgZlQot", 281087914), var3.extraKey(S.d("Pv+VtCnEGi8Bid06IDygqCwM", 155490859)));
      Tab.Section var212 = var211.section(null, true);
      var212.settings.add(Setting.Toggle.of(var210.starProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.fkdrProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.tagsProp(), null));
      final Recovered_41 var213 = var0.getRejoin();
      Tab.Module var127 = var116.module(
         S.d("DoTK1P0Xnxia43fL", -780891440),
         S.d("m4N8YJ6aendI5pEUG8HhpEvH5vgwFJ467Ipvz6urr0UQtbSWzJ1hpDP9Wb2glUKdA8u5ZCzepwUnwmdvPDo+Wu7emGl14VasxpyYdiPOp88+/w==", -1397625101),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var213.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var213.enabledProp().set(var1);
            }
         }
      );
      Tab.Section var128 = var127.section(null, true);
      var127.bind = new Setting.Bind(S.d("ojm/WuWFXuebZBoM", -77844985), var3.rejoin());
      var128.settings.add(Setting.Toggle.of(var213.bedAliveProp(), null));
      var128.settings.add(Setting.Toggle.of(var213.aboveVoidProp(), null));
      final Recovered_27 var129 = var0.getAnticheat();
      Tab.Module var130 = var116.module(
         S.d("/3EnRpE0DpjjyIFznOWyNHaQ", 1815083968),
         S.d("/Ttji1r0r8x3U29DmngOygsYrU/iJvgZmDThew2iiCavy0u/X8hjN6NhGXE5B5z3oS2IwD9M3JDRfTzsBLJlO/EFtl2+zzG/egGnvA==", 1104743484),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var129.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var129.enabledProp().set(var1);
            }
         }
      );
      var130.bind = new Setting.Bind(S.d("Br/cZ7LD4kmov2YX92VhJjjv", 833036110), var3.anticheat());
      Tab.Section var131 = var130.section(null, true);
      var131.settings.add(new Setting.Slider(var129.flagIntervalProp(), null).unit(S.d("RBs=", -1537340140)));
      var131.settings.add(Setting.Toggle.of(var129.ignoreTeammatesProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.shouldPingProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.tabIconProp(), null));
      var131.settings.add(new Setting.Slider(var129.thresholdProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.popupProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.nametagMarkProp(), null));
      var131.settings
         .add(
            new Setting.Button(
               S.d("q6zYe+Cbyl1MyVmcBKNiwjxrw/q8jOUYKWlEVA==", -550262804),
               S.d("E2+iCvzh9iCqTVdw0RIe49Yz8osDEeYeEoU6AY4SfeOKtYF8udjoMAktPqeOhEWujDtWYM6Aq31MB4XuncNaDMtD5kM=", -1101064332),
               S.d("neRNbfDQGEY=", 1813937186),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var129, S.d("cz95EQExHYSWN0LUzOmzCXF7w7z6ua/KbGbZpxm4", -1443207865)));
                  }
               }
            )
         );
      Tab.Section var132 = var130.section(S.d("tRZnwWimuqmWYpUn", -827409779), true);
      var132.settings.add(Setting.Toggle.of(var129.autoblockProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.scaffoldProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.bridgeAssistProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.stasisProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.fastMineProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.noBreakDelayProp(), null));
      final Recovered_10 var133 = var0.getAutoChest();
      final Recovered_17 var134 = var0.getFastMine();
      Tab.Module var135 = var11.module(
         S.d("W/12MApaYZbgrUl/pEsMeI0V", -706954832),
         S.d("pBD0Iug4RalIPx883auhv5d4wnHfIfpri2LLWb9NF40r0tvsmnjWEJF80geZ0fstvT4eGSwxggSsrw==", 327096095),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var134.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var134.enabledProp().set(var1);
            }
         }
      );
      var135.bind = new Setting.Bind(S.d("Hl806EHZSBmE4hKXqrHQZweJ", 1902751582), var3.fastMine());
      Tab.Section var136 = var135.section(null, true);
      var136.settings.add(new Setting.Slider(var134.speedProp(), null));
      var136.settings.add(new Setting.Slider(var134.breakDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.decrementDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.itemUseFixProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.groundSpoofProp(), null));
      final n var137 = var0.getIgnoreFatigue();
      var136.settings.add(new Setting.Mode(var137.modeProp(), null));
      var136.settings.add(new Setting.Slider(var137.speedProp(), null).unit(S.d("20A=", -1002830128)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("GEPR5Tm/KW75KRS0nmAZ5A==", 1562457227).equals(var137.modeProp().getString());
         }
      }));
      final Recovered_14 var138 = var0.getBedNuker();
      Tab.Module var139 = var11.module(
         S.d("Ym6ZMHQAoDa797CeCNo8Zy98", -1071858307),
         S.d("aPH/8R56l32xG0tdxI26oRgSoxWy4Nbck36LxfRs6Ji2nhyczxlGtgttIN9BGPSwmKXZTHR98If3ioZ7ClgXdPx1BH6EA6wRIMYt+ixecL44mmog9G4=", 242136516),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var138.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var138.enabledProp().set(var1);
            }
         }
      );
      var139.bind = new Setting.Bind(S.d("vN9dOhEOVXESl4wwZJGsmdAa", -1959575023), var3.bedNuker());
      Tab.Section var140 = var139.section(null, true);
      var140.settings.add(new Setting.Mode(var138.modeProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.bluetoothNukeProp(), null));
      var140.settings.add(new Setting.Slider(var138.rangeProp(), null));
      var140.settings.add(new Setting.Slider(var138.speedProp(), null));
      var140.settings.add(new Setting.Mode(var138.ignoreVelocityProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.surroundingsProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.toolCheckProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.whitelistProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.blockZapperProp(), null));
      var140.settings.add(new Setting.Mode(var138.moveFixProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.showTargetProp(), null));
      var140.settings.add(Setting.Toggle.of(var138.showProgressProp(), null));
      final Recovered_1b var141 = var0.getInvManager();
      Tab.Module var142 = var11.module(
         S.d("/CRV8YBxq9ojRpYWNqEcRvt1qODRtQ==", -1184783644),
         S.d("F2xdCN6lT3ZUh5q9TmtOLBZoy4TtgRoS5cKhYqcuoEDUSrqOHecID6KqsLqwXXzdJbzsBtefMZMstURO8OcwMKPekavCvjMRZey4w4j406Dmy/LDkD4pIjldD90=", 210243817),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var141.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var141.enabledProp().set(var1);
            }
         }
      );
      var142.bind = new Setting.Bind(S.d("gjyzfXHCDBMu1tQVeY20rZVqqM+U5Q==", -845458068), var3.invManager());
      Tab.Section var143 = var142.section(null, true);
      var143.settings.add(new Setting.Slider(var141.openDelayProp(), null));
      var143.settings.add(new Setting.Slider(var141.minDelayProp(), null));
      var143.settings.add(new Setting.Slider(var141.maxDelayProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.closeWhenDoneProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.allowManualProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.equipArmorProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.dropWorseArmorProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var141.equipArmorProp().getBoolean();
         }
      }));
      var143.settings.add(Setting.Toggle.of(var141.sortHotbarProp(), null));
      final Setting.BoolGetter var144 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var141.sortHotbarProp().getBoolean();
         }
      };
      var143.settings.add(Setting.Toggle.of(var141.fallbackProp(), null).shownWhen(var144));

      for (byte var145 = 0; var145 < 9; var145 += 1) {
         final byte var146 = var145;
         var143.settings.add(new Setting.Mode(var141.slotProp(var145), null).shownWhen(var144));

         for (byte var147 = 0; var147 < 2; var147 += 1) {
            final byte var148 = var147;
            var143.settings.add(new Setting.Mode(var141.slotBackupProp(var146, var148), null).shownWhen(new Setting.BoolGetter() {
               @Override
               public boolean get() {
                  if (!var144.get()) {
                     return false;
                  }

                  String var1 = var148 == 0 ? var141.slotProp(var146).getString() : var141.slotBackupProp(var146, var148 - 1).getString();
                  return !S.d("efaDk02hcfk=", -2047769213).equals(var1);
               }
            }));
         }
      }

      var143.settings.add(Setting.Toggle.of(var141.mergeStacksProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.dropWorseProp(), null));
      final Recovered_2r var214 = var0.getOpsec();
      Tab.Module var215 = var116.module(
         S.d("eEaNZe3gsabZ9g==", 105964866),
         S.d(
            "cc6kcG4+Rwf9FoXOUK1XMEb8EngOFQHhTTO7v+jgLqpEvMmuL5ojCvKL1ZYzY2/xtc3lt/LwEhMM3dFl1KOsQJIug+IQ4VY6XnfvtkEodQ8qBhzIFTixvUJ9ja8vGI+c6ZV3VpDgYteH1uJjvUY=",
            -983262531
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var214.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var214.enabledProp().set(var1);
            }
         }
      );
      var215.bind = new Setting.Bind(S.d("+jsa4ir43cNAog==", -1829893728), var3.extraKey(S.d("PmRmKWqH7cwpdg==", 1466031494)));
      Tab.Section var216 = var215.section(null, true);
      var216.settings.add(Setting.Toggle.of(var214.antiQuickBuyProp(), null));
      var216.settings.add(Setting.Toggle.of(var214.antiPingProp(), null));
      var216.settings.add(new Setting.Slider(var214.pingBoostProp(), null).unit(S.d("XfpQjpxi", 137425920)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var214.antiPingProp().getBoolean();
         }
      }));
      var216.settings
         .add(
            new Setting.Button(
               S.d("aLe4bNNpyH08Hk2+", 1733144509),
               S.d(
                  "RsYf4TU3bvwsvCspZ6bsl6bP4TI1jG/A7Ha1cxCXhCaTOHJgV2tAPjQD48zCoz+pVetI62r80wCGY8EIg2UiWl54CPSOY3Zw1h8fHRS7jGUjPXbHM4c+D1UeO6fF/aT6qUzAD7oxsNF4iBAHL1zsMeA7yms1bWV+j6LmTJWlkQ8+pOCM",
                  1020794776
               ),
               S.d("epbUtyePvgJWMWMG", 819659529),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.getMinecraft().displayGuiScreen(null);
                     var214.setUp();
                  }
               }
            )
         );
      var216.settings.add(new Setting.Text(var214.copyNameProp(), false, null));
      var216.settings
         .add(
            new Setting.Button(
               S.d("gKV1WxNZpb1bVA==", 97878711),
               S.d(
                  "5MwmcKbnImcH05TTBe8IrRINFWv43QFktXEBRhh3R3lNriBwCHhhoSKodIRxwDq8N6VXYt9FoInmaSB3UL6wsMrH0UfW59geZc45noUNC0l15qJADYtQlKEa6plMHseN75Bf1xzHxq2cClyVCWPJzKgDGGM6wvdWKE376w==",
                  -1207019650
               ),
               S.d("Hw0PH1XGMNp0dQ==", 1889293960),
               new Runnable() {
                  @Override
                  public void run() {
                     var214.fetchCopy();
                  }
               }
            )
         );
      var216.settings
         .add(
            new Setting.Button(
               S.d("uoy5bWk+TSCnSZbRIKk6cE7nmGpMppxWhK9u7A==", 1382117087),
               S.d(
                  "/egTCKcP4PWzXIg9S8ryuX32UUwGNEGMumqt9Q5kGkUQUL4tXXXXTjqb71Nrq668W6sZufCsV7/xo+0UxkAQkwmaGiwN683eHqf7ga3ccQTiicI3mh/r2wo6HFThPuBhW7aWyFNrEribs3brJdlrEtVfgT5qxNddIQNac+gxObzSCbyPooZe/yRyRFYxwA==",
                  -2086629435
               ),
               S.d("xsZpZFgNvnX+Tzqu", -1467718962),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.getMinecraft().displayGuiScreen(null);
                     var214.setUpAsCopy();
                  }
               }
            )
         );
      var216.settings
         .add(
            new Setting.Button(
               S.d("K9LkgoOq8N6nCfONXw4=", -41729382),
               S.d("qKO9tTW9qxpURGOxMuFkIR17pJssrgAXjDXfcopUMHk4BH/BT2eMP1cw7Q+11YBf2utTblfna4bQnu5Y4gEb3DcpaUpIjxmfnhM8QUNYll9gtw==", 1105815169),
               S.d("9Q1QSMfOGQaIcJF6Fhw=", -1118164660),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.getMinecraft().displayGuiScreen(null);
                     var214.restore();
                  }
               }
            )
         );
      final Recovered_2a var217 = var0.getAutoLeave();
      Tab.Module var149 = var116.module(
         S.d("67OaPIJW9Kgc/s5h7HBZnSVwAhk=", -914059014),
         S.d("zi/i/HNIT/5pbYlUj3m/umunR+CXrgjiAzJAk50Ld+kRVUmT8hJBsgNW0wG9BMJdEjaN9y6n8atuPlFC", -2092465057),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var217.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var217.enabledProp().set(var1);
            }
         }
      );
      var149.bind = new Setting.Bind(S.d("sE9UdZX9JcjfPGAZHKeiBFpRhGg=", -1835541794), var3.autoLeave());
      Tab.Section var150 = var149.section(null, true);
      var150.settings.add(new Setting.Slider(var217.healthProp(), null).unit(S.d("0z7VDXiu", 588422217)));
      var150.settings.add(Setting.Toggle.of(var217.inVoidProp(), null));
      var150.settings.add(new Setting.Slider(var217.voidFallProp(), null).unit(S.d("NUeoJNFwg/isvN656Hs=", 1826919247)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var217.inVoidProp().getBoolean();
         }
      }));
      var150.settings.add(new Setting.Bind(S.d("yJZCgIz8ssbR3jmn5OJXA7uDdjs5hZCqx+NxmA==", 942802946), var217.leaveKeyProp()));
      final StatusTracker var151 = var0.getStatusTracker();
      Tab.Module var152 = var116.module(
         S.d("bX5zwjDCJXTkrhF2N3ZElQJnzQDbF9jMMBxHVA==", -142540415),
         S.d(
            "X0sNvHORVlMPmfIQXLEdDOAp8jKFzE1EU3CmHh98T4vlCHeIdmhDoB17wC0zW5noFR1BypyU7d6vZqUeJ0QbAaDndjbnVeLlBqZNH0b/l7LfQFeI0KAGKSB9OvbgSPxA/TUPtfqV",
            -149946139
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var151.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var151.enabledProp().set(var1);
            }
         }
      );
      var152.bind = new Setting.Bind(S.d("iKqmNUAJx6thhronr9UrpLoaDNCf4ea4y5vXiw==", -2061286179), var3.statusTracker());
      Tab.Section var153 = var152.section(null, true);
      var153.settings.add(new Setting.TextList(var151.targetsProp(), null));
      var153.settings.add(new Setting.Slider(var151.intervalProp(), null).unit(S.d("kBLFxw==", -1501310016)));
      var153.settings.add(Setting.Toggle.of(var151.offlineAlertsProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.soundProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.showHudProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.onlyOnlineProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var151.showHudProp().getBoolean();
         }
      }));
      var153.settings.add(new Setting.Slider(var151.hudScaleProp(), null).unit(S.d("T2A=", 1263852530)));
      var153.settings
         .add(
            new Setting.Button(
               S.d("obM/k8koTJ740rhLHlPDrbTdk0Ub2T/j", 471316491),
               S.d("AILrWb6AB/ZLAYPHwI0xsU+G9CAnq3DXT40Luh1gjYrL3Dgmu+t9VRkAr3RRjMYbDhIiPCmmSpyLBeog2CQ=", -1644815746),
               S.d("fxzDIE1Yowc=", 1325552023),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var151, S.d("zZIApHppLqu71c8YHk0q11VZQHqZV/KQUYhz7g==", -1839007799)));
                  }
               }
            )
         );
      var153.settings
         .add(
            new Setting.Button(
               S.d("edF9Hr3MFczrQTvSwD8SgQ==", -633188005),
               S.d("SVnZhVqPQZe/BrvqooYwLb83gvVdhR/R/5mEdBy6swkmKLo2+OAuYTkJ4d9/uPQrke48fioFCMZ1Ye04fDZTMnOicmYHQW1hzL1Tm8X/sFaL8uGrE9lLWpaT", 1868148282),
               S.d("MNCUV9sNnLE=", -152105194),
               new Runnable() {
                  @Override
                  public void run() {
                     var151.showNow();
                  }
               }
            )
         );
      final Recovered_13 var154 = var0.getBedDefender();
      Tab.Module var155 = var11.module(
         S.d("UCBgZW4bltUcZ2yk/k1LRbKXNy1InQC7", -627965891),
         S.d("uXPLmhlXVoAqjr+hYd1BZW/HSXaTetJTrM6v/2eryJDGXWy3ausZ3VA256kXkOnKUKXzzJ9HUYVqUg==", 884981358),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var154.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var154.enabledProp().set(var1);
            }
         }
      );
      var155.bind = new Setting.Bind(S.d("J3lVcxrky3749VvxygDYSH7whcQ414o5", 390887323), var3.bedDefender());
      Tab.Section var156 = var155.section(null, true);
      var156.settings.add(new Setting.Mode(var154.styleProp(), null));
      var156.settings.add(new Setting.Mode(var154.modeProp(), null));
      Setting.BoolGetter var157 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("b7LTLZZgzt3iqQ==", -550326390).equals(var154.modeProp().getString());
         }
      };
      var156.settings.add(new Setting.Slider(var154.swapSpeedProp(), null).unit(S.d("YMo=", 316575771)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.aimSpeedProp(), null).unit(S.d("/UU=", -1558790317)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.sneakSpeedProp(), null).unit(S.d("Y5A=", 1399988102)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.fovProp(), null).unit(S.d("1+I=", -1910073003)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.blatantDelayProp(), null).unit(S.d("aBqJgg==", -1765200297)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("voosB4mFNJQqgeW52sQ=", 328131356).equals(var154.modeProp().getString());
         }
      }));
      final Recovered_42 var158 = var0.getReplayRat();
      Tab.Module var159 = var116.module(
         S.d("rwsscwhw4OLAsSeXqyhy2cbemTs=", 1267739354),
         S.d(
            "PkESYgYyzLJPAB9ZuaUF9FCqb2yx3wj95ufSIeZG72bYY5XJ+gwJE2LnUpN1rKfU+7wVO7ZVYoeE0GNHaw3902tcPGDUvt35EIKRyzsUdFNwfGWu70ZfectXNy0oXaczLEnBIztZLsQTPgnp4oSO57kQYeUq666uJ3Y68g==",
            -1134937844
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var158.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var158.enabledProp().set(var1);
            }
         }
      );
      var159.bind = new Setting.Bind(S.d("Cb+qbOe5bp4/KcNMaP00EUaTKpM=", -57502688), var3.replayRat());
      Tab.Section var160 = var159.section(null, true);
      var160.settings.add(new Setting.Slider(var158.repeatsProp(), null));
      var160.settings.add(new Setting.Slider(var158.delayProp(), null).unit(S.d("aFAfDWKd", -1031727380)));
      final Recovered_15 var161 = var0.getBlockIn();
      Tab.Module var162 = var11.module(
         S.d("PiKrlJ3SeO0Y31ydg0SqRw==", 64731621),
         S.d("ukHFGrwoi8VMx6GZXoNh8H4Y9md2LLi4DVZtkZZf+EYQquNg/egOdcVIgDdjEO8AKtyoAfErn3UIG7Qxa0MZtr23FEbC2+WNfyjWJgg7NpC4PB5obSfUmInpU3nEorzOqGc=", 704733723),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var161.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var161.enabledProp().set(var1);
            }
         }
      );
      var162.bind = new Setting.Bind(S.d("/wQgkYFr3/ag0lHssWwacg==", -1392475112), var3.blockIn());
      Tab.Section var163 = var162.section(null, true);
      var163.settings.add(new Setting.Slider(var161.speedProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.requireGroundProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.progressBarProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.strongestProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.saveObsidianProp(), null));
      Tab.Module var164 = var11.module(
         S.d("qTvHhPYZmdJobTm0xWdupgkE8r4=", 258971801),
         S.d(
            "qz3ADAaY35dVz3nd3hFMI5WrX+a/yovEMptKMsjuD3LZRogcyTTVFgUhYztRSejHCsI/aaQ282vwEue9a1ID0DWKwc13m+CtCsbzEkoarUnfPiBKjAJNeNUX0Lolfyxi5RvwOjQXw16IRM9aa5qkvg==",
            82678928
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var133.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var133.enabledProp().set(var1);
            }
         }
      );
      var164.bind = new Setting.Bind(S.d("/9KMmiSY3DrA+3I7aPE4bYWUx80=", 1423299943), var3.autoChest());
      Tab.Section var165 = var164.section(null, true);
      var165.settings.add(new Setting.Slider(var133.speedProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.closeWhenDoneProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.scrollWheelProp(), null));
      var165.settings.add(new Setting.Bind(S.d("jFlP4KVWCwWv1UdHZTH/s8VBzPRQ03o0QfoEchpd/FjSH+eW", 47278547), var133.depositKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("iry7QkimdzfxDpnID4WZBtk3OI4scAwKURU/TFGkj0c=", 136001851), var133.stealKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("UXiGzKl29eGMPpJMOCv+eWeqJnlvlMgKJBU/HW2ls0gWNfG+t5yv+vX1Hnk=", 434918704), var133.depositAllKeyProp()));
      var165.settings.add(Setting.Toggle.of(var133.allWithShiftProp(), null));
      Tab.Section var166 = var164.section(S.d("fg6Y3HNa/YG2iw==", 2004921434), false);
      var166.settings.add(Setting.Toggle.of(var133.blocksProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.fireballsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.swordsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.emeraldsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.diamondsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.ironProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.goldProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.otherProp(), null));
      final Recovered_46 var167 = var0.getVoidResources();
      Tab.Module var168 = var116.module(
         S.d("1Qh2SA9J8p0eNEF6xhBDV3eHYSv7Db6YXc5JHA==", -809144139),
         S.d("2dlx9B0O8P/tDNSK59FqPNhOi6RNtQ9ASuaznepd1FBIzzfCeyzzIDYBP9TdVIUQ5WO262WdaiJJVl+XXi+4axNiTx5UPVcR4UcvIXjNZlH/iEnp", 1757093781),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var167.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var167.enabledProp().set(var1);
            }
         }
      );
      Tab.Section var169 = var168.section(null, true);
      var168.bind = new Setting.Bind(S.d("acdhVCO5p3QhCoZG/PlI0aJ7dEe4mkJrmDmAOQ==", 1756047563), var3.voidResources());
      var169.settings.add(Setting.Toggle.of(var167.bedAliveProp(), null));
      var169.settings.add(Setting.Toggle.of(var167.aboveVoidProp(), null));
      final Recovered_2c var170 = var0.getBlockCheck();
      Tab.Module var171 = var116.module(
         S.d("UeFhy6AF6CITyu3kcwfFt5V778rctw==", -419567489),
         S.d(
            "xk4V6fyJdXuBsXlzJTLMaYnFhTuB6qQsKoXgozABsf2EFzJM6OfmwyFSvz6tNomryk0/paoxtkAo1KpOQx/C7P5NrAYRownoyg1yk9gE7egyb/jHNDTvXeW06cbnupFJsRZgcX6Vxlspyh7HaaQve7+iRdbPqCN8AP8ZeImdbJJIiwZSr2lg72eA9Ac9QYVCQUQvtvIR+lfzhSvdFRro7Cn9lx0=",
            249022082
         ),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var170.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var170.enabledProp().set(var1);
            }
         }
      );
      var171.bind = new Setting.Bind(S.d("pKMtWrSZ5yHlCKXyt03PI8DoYpjfNA==", 1190188371), var3.blockCheck());
      Tab.Section var172 = var171.section(null, true);
      var172.settings.add(new Setting.Text(var170.queueIgnProp(), false, null));
      var172.settings.add(Setting.Toggle.of(var170.redirectProp(), null));
      var172.settings.add(Setting.Toggle.of(var170.debugProp(), null));
      final Recovered_3t var173 = var0.getPartyDodge();
      Tab.Module var174 = var116.module(
         S.d("vt1OvP8C/3r+kSdYU/dKcgtroPaOCg==", -1816067382),
         S.d("sK0CW2MIz3wAl/tgRzACcR04+kMSVz5/F1f8VkNXmnvanwnaqgK5nZINzV7WtCHlb+FZza4AMATxFTE15tteoZJI1AVQ5kspuhejHXh9", 820064035),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var173.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var173.enabledProp().set(var1);
            }
         }
      );
      var174.bind = new Setting.Bind(S.d("x+Z+H2YExP1Ah+aql7X7nNxNHcKF7w==", -1152919500), var3.partyDodge());
      Tab.Section var175 = var174.section(null, true);
      var175.settings.add(new Setting.Slider(var173.thresholdProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.twoPartiesProp(), null));
      var175.settings.add(new Setting.Mode(var173.modeProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.emptyLobbyProp(), null));
      var175.settings.add(new Setting.TextList(var173.mapsProp(), null).noun(S.d("MVHekHZU", -657611445)).unique());
      final Recovered_3z var176 = var0.getRankBegger();
      Tab.Module var177 = var116.module(
         S.d("A48JfT++QnBmUB2DccsIaj8xAIT0dw==", 691197933),
         S.d("jKvPYk1qRR66kAXhuzqCa4aYpTwZ/+UxeKJCG5rFrFNz/ZV9M37qP7MeaFBVPbD1SeFotM0Pr6/qhufJyo9XNMbOUEHS+4MAtrAVqm36BTo9CyeRLc8=", 465050425),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var176.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var176.enabledProp().set(var1);
            }
         }
      );
      var177.bind = new Setting.Bind(S.d("h0kcK1HB33RwiGuWSPuZ5NrweSECGw==", -2043082738), var3.rankBegger());
      Tab.Section var178 = var177.section(null, true);
      var178.settings.add(new Setting.Slider(var176.lobbyProp(), null));
      Tab.Section var179 = var177.section(S.d("5bPK8RLlQnp96vdl", 2044271110), false);
      var179.settings.add(Setting.Toggle.of(var176.takeBreaksProp(), null));
      var179.settings.add(new Setting.Mode(var176.breakModeProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakEveryProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakLengthProp(), null));
      Tab.Section var180 = var177.section(S.d("EDcfFNTyaohZRw==", -1248717698), true);
      var180.settings.add(Setting.Toggle.of(var176.autoAcceptProp(), null));
      var180.settings.add(new Setting.TextList(var176.thankMessagesProp(), null));
      var180.settings.add(Setting.Toggle.of(var176.begOnGiftsProp(), null));
      var180.settings.add(new Setting.TextList(var176.begMessagesProp(), null));
      Tab.Section var181 = var177.section(S.d("jNSeaTNttRg=", 958744958), false);
      var181.settings.add(Setting.Toggle.of(var176.replyMentionsProp(), null));
      var181.settings.add(new Setting.TextList(var176.mentionRepliesProp(), null));
      Tab.Module var182 = switchModule(
         var116,
         S.d("caBio5xBz67ob5BqdPJ8GQ==", -1034997520),
         S.d("uIz6mk0S48sr/uOsc7f3uEIvW/tpfh3vizCAM4ijVjc8K6NnJJVvoExnlj/DUoJd4P2B/PoFLCWKkP1fNJEe7g==", -2078121857),
         Recovered_2b.master(var0.getConfiguration())
      );
      var182.bind = new Setting.Bind(S.d("taGy7ha1tRG+xiEzyR9nig==", -741359159), var3.bedWars());
      var182.stacked = true;

      for (Mod var184 : Mods.all()) {
         if (var184.isPart()) {
            addPart(var182, var184);
         }
      }

      final Recovered_2j var218 = var0.getGenTimers();
      Tab.Section var219 = var182.section(S.d("ZNOMDIgIdAo9g7fRbnoifkI+DKTz6Lh34d9KLrkkoi0=", 1969062621), false);
      var219.settings.add(Setting.Toggle.of(S.d("KAOgMZSK6N7apAs6N4c=", -1136686355), var218.enabledProp(), null));
      var219.settings.add(new Setting.Mode(var218.displayProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showGameTimeProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showByItemsProp(), null));
      var219.settings
         .add(
            new Setting.Button(
                  S.d("4kMBy2q3MzvX5pIUB1X6ogN3c4KeDkH6", 1136562986),
                  S.d("8aXdXWxeBuTKQh2O/bd8CYgQQARQvuM2hwMnQ/zc+Lh8GoQQMUkv2aYVddePI8Sz", -250081590),
                  S.d("QTPSsOwUx8U=", -698177260),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.getMinecraft();
                        var1.displayGuiScreen(new HudEditor(var1.currentScreen, var218, S.d("QU22+IEzE+Cj5TMIAIo41qe4a3sN3qIc4LxWQEa/tyo=", -625806247)));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return S.d("tFz5Pt5Q", 1984703050).equals(var218.displayProp().getString());
                  }
               })
         );
      final Recovered_43 var185 = var0.getResourceTracker();
      Tab.Section var186 = var182.section(S.d("J7FH7QozZAj4RsAFp3ctwAAcOo4rHe84SAP8cJ6Tu30=", 1991427354), false);
      var186.settings.add(Setting.Toggle.of(S.d("s6b3ae5Zgk8KsIwtsec=", -1062063817), var185.enabledProp(), null));
      var186.settings.add(Setting.Toggle.of(var185.diamondsProp(), null));
      var186.settings.add(Setting.Toggle.of(var185.emeraldsProp(), null));
      var186.settings.add(Setting.Toggle.of(var185.ignoreTeammatesProp(), null));
      var186.settings.add(new Setting.Slider(var185.timeoutProp(), null));
      var186.settings.add(Setting.Toggle.of(var185.popupCardProp(), null));
      var186.settings.add(Setting.Toggle.of(var185.showCarriedProp(), null));
      var186.settings.add(new Setting.Mode(var185.nametagPosProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var185.showCarriedProp().getBoolean();
         }
      }));
      var186.settings
         .add(
            new Setting.Button(
                  S.d("ZY1LWBBWMhk///8sVBKHZO2phxw2PM9y", -250531800),
                  S.d("DOZsq8EAKcJlpKacJb5vfYSG7BIpfmYtIbgIF916mxO3XCdaN1p76n3Z8KLufuXvS9v8M1p1VP2kne9zBlDfbbY5iVar0tDu2kkOFX1VGAQPLg0izuQ=", -185710186),
                  S.d("Bus2CkY7gto=", 139356328),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.getMinecraft();
                        var1.displayGuiScreen(new NametagEditor(var1.currentScreen));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var185.showCarriedProp().getBoolean() && S.d("qNdFDrjX0Z+97A==", 974329910).equals(var185.nametagPosProp().getString());
                  }
               })
         );
      final Recovered_45 var187 = var0.getTeamUpgrades();
      Tab.Section var188 = var182.section(S.d("nsy85nS9qm2sqmSJ2qGCOB1G3lgK9sZZF+w=", -429636073), false);
      var188.settings.add(Setting.Toggle.of(S.d("hLgoutUNjpqsdt0OKNY=", 1427360610), var187.enabledProp(), null));
      var188.settings.add(Setting.Toggle.of(var187.chatAlertsProp(), null));
      var188.settings.add(Setting.Toggle.of(var187.popupCardProp(), null));
      var188.settings.add(new Setting.Mode(var187.styleProp(), null));
      var188.settings.add(Setting.Toggle.of(var187.inNametagsProp(), null));
      var188.settings.add(new Setting.Mode(var187.nametagPosProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var187.inNametagsProp().getBoolean();
         }
      }));
      var188.settings
         .add(
            new Setting.Button(
                  S.d("XoeTIN7a7AcU7CStePDux+iJ585KrcEa", 1270348467),
                  S.d("LOYTSjmmjLvHAGbq6OBFswSsyIztGu1oOEzS8OZ9xvAHRwYWPEjHNUHxtsIq/JVjVrL2SFf/9O8/hd/OQCq2ruhJJzNAqS7fNxvHgpuPVia7MROybuU=", -1450649291),
                  S.d("ZhOaTQKKVAY=", 77464894),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.getMinecraft();
                        var1.displayGuiScreen(new NametagEditor(var1.currentScreen));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var187.inNametagsProp().getBoolean() && S.d("1hybV4HTNSqfHw==", -1024721643).equals(var187.nametagPosProp().getString());
                  }
               })
         );
      var188.settings
         .add(
            new Setting.Button(
               S.d("rp585bfncymhDgP8Y+8cV2uJhcedbfb6", 1604477255),
               S.d("2n6NS74gcThlByeEGVPFGvgQEy8W9SmpKABT4I3vN5cE3i0WNu+UsdHrAc1l2n9s", 1440868085),
               S.d("TQVjVlLi3Ag=", 1716291166),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new HudEditor(var1.currentScreen, var187, S.d("gcNq/0ir3u4uL3/tDmmXU1W6Q0h8lFvKThE=", 705088716)));
                  }
               }
            )
         );
      final Recovered_2p var189 = var0.getLunarSpoofer();
      Tab.Module var190 = var116.module(
         S.d("Xrj4ELpZbJ4D5SOxbnMZWniz9XsXBe8Eu78=", 486661675),
         S.d("sW1pjcKM+UMrHYoVN66pndW/BJsg4kYAT8FSJEHBZx2aJvKGqHs9AljuIUxHEhThAT6y9XKwQ/4u+zLK2YWAbBxn", -137860181),
         new Setting.BoolGetter() {
            @Override
            public boolean get() {
               return var189.enabledProp().getBoolean();
            }
         },
         new Setting.BoolSetter() {
            @Override
            public void set(boolean var1) {
               var189.enabledProp().set(var1);
            }
         }
      );
      var190.bind = new Setting.Bind(
         S.d("uphO61MDlII2pz595F3zqdJOw4gpshFbQpg=", 1293429453), var3.extraKey(S.d("F3xFu1Gu8VY8fArA0t7pbXRQoDuZl1f4Pes=", -895212904))
      );
      Tab.Section var191 = var190.section(null, true);
      var191.settings.add(Setting.Toggle.of(var189.showLunarPlayersProp(), null));
      order(
         var116,
         S.d("TqEzd9+dJhznAnn1Gzc=", -2062463835),
         S.d("/YXDdZ0BnOkon5xAfuXEWadR", -715054505),
         S.d("N7k/vMWeFKXhzzXMsfWM9bBL", -1047140241),
         S.d("AcabMwXeAgdQPA==", 989000512),
         S.d("mRuBFpUXW7UbnjSE5ViPKw==", 948496710),
         S.d("Let+Wtt5vBAUHls0STzgDT4rdFokn017+peNPA==", -86959295),
         S.d("uMv1nNR0lyJ5szZKckIdD6D2LWdrNw==", -66243079),
         S.d("3ud0bsWhOuJjh6hF9D0cJM8FzATDVQ==", -992375313),
         S.d("zJ/R2CGdnOWQqxEJDYEAE3XTXDU=", -1370587587),
         S.d("1rSrEfTDDvnQeKiP", 1639791100),
         S.d("K8LGCJOrRSWp/iSfdsd3jZQ89ALf8p0EvW0Daw==", 966609370),
         S.d("CAT+aNbZ2kXDJDbSxmj+nRR/Tig=", 1998100243),
         S.d("z2BCSAMeFaczdp5BJqs8gYFbRULyCg==", 61154382),
         S.d("FSUvmlxfc3/zM1CY78NU7p7dC1Ot9LocTQI=", 1778164337)
      );
      var1.add(var116);
      order(
         var11,
         S.d("8mJpeUbs9yK9Lf4Mdk5cpWpZ", 517245297),
         S.d("skT1RhQs5zTVr4xZe7MpwXmT", -372746821),
         S.d("IVGUIqAnKdnYQZZ4vdhCaA==", 169323549),
         S.d("Lg9uPZAF8/6bo7U/44WlO1BbHBU=", 1672127183),
         S.d("daY0999imRMNI9NI9LlxGkM2G7hFw/FB", -562930188),
         S.d("1kGY4kz9V6Ip2xw5w722rS1RlE98YQ==", -564842319),
         S.d("Ax9hRzfZiDMDi70U9Q3NXm65CXGb6Nbys1Oi6jYEYdBPzw==", -456534100),
         S.d("G+SKCxocxu+JU4DoC0OShXrqgFM=", 35178687),
         S.d("UYawS09jVYMkD/UZ", 1299641235)
      );
      final Recovered_2e var192 = var0.getCosmetics();
      Tab var193 = new Tab(S.d("GwSBdwNFXXa9AnHlGEVwh8Ty", 1562273997));
      Tab.Module var194 = switchModule(
         var193,
         S.d("aipCks0RIw8=", -572184542),
         S.d("0wp+0TiJuXi9wWFVtDEeWQ5RMkO54H8jtU4PCYlsMRhD9wZvproRL2KbTt+L0kD4hYuHA7y0VXLTSaDpeQ95sPCro9jQce0ME8LMZUEm6ds=", -1531931172),
         var192.haloProp()
      );
      var194.bind = new Setting.Bind(S.d("NtDvMnrQNLA=", -1504885028), var3.extraKey(S.d("TPrlkVDVkXA=", -1500142456)));
      var194.section(null, true).settings.add(new Setting.Cards(var192.haloColourProp(), null).art(colourArt(S.d("MuHUju6d/YQ=", 1826505678))));
      Tab.Module var195 = switchModule(
         var193,
         S.d("0iFaWNrpFtmuwmCPkotmRhd+s8HSBg==", -539523230),
         S.d("UT3Vj4B8xoZVkQsA1tr9zQqCfxqMpvb1IysaOtrCUQ1cff11LZv5ucn4lxDNtongiKddSt869c/FZjoPs/izJQIwRGfhRVPm3wJJzmjuPteoIcopUUSnKA==", -490855327),
         var192.wingsProp()
      );
      var195.bind = new Setting.Bind(S.d("DQz8ggp+Jd/CZKbHb/atKBGuc9eg9Q==", -1265426225), var3.extraKey(S.d("kfAoDmE7t7zRV/BkaZtHrYGrWh979Q==", -962840470)));
      Tab.Section var196 = var195.section(null, true);
      var196.settings.add(new Setting.Cards(var192.wingColourProp(), null).art(colourArt(S.d("uhq004tY/ag=", 836724004))));
      var196.settings.add(Setting.Toggle.of(var192.flapProp(), null));
      Tab.Module var197 = switchModule(
         var193,
         S.d("0LiVOhh6ECV18JxkU9rdvA==", 237043351),
         S.d("1sx/hmYzphj4v9005nFmquz/BDQhV60VZxkyC4Gwhfpi6yxlL/d0AWKMC4Bf3yb3djPHYABU5QgZKMJSwoHRW3zaRyl4fsDzIsYoSCfRTdmuPg==", -8676583),
         var192.earsProp()
      );
      var197.bind = new Setting.Bind(S.d("tdPnFKqd0Ywj9NK21ChUwQ==", 22748579), var3.extraKey(S.d("w8BlT7aqDu8XL/qiy7NfBg==", 842533827)));
      var197.section(null, true).settings.add(new Setting.Cards(var192.earColourProp(), null).art(colourArt(S.d("DHMmGQmy", -1725317632))));
      Tab.Module var198 = switchModule(
         var193,
         S.d("E8x2Ofxe", 789727419),
         S.d("5gvxSQliwjCdJmrtKUUdyKgQ2eGpFbfJ2RAwW3dhhfkYNSLk+1Nleh6sgtV9quwwmW2j86BBrFVKq9q4MV7+mSz+kJ3A9cF+33ZF/62ufyk=", -608707624),
         var192.petProp()
      );
      var198.bind = new Setting.Bind(S.d("k+WfXPXz", 448210460), var3.extraKey(S.d("AQEBcvkm", -855576692)));
      Tab.Section var199 = var198.section(null, true);
      Setting.BoolGetter var200 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("NT4UC+Rs0JD7Iw==", 1166572945).equals(var192.petTypeProp().getString());
         }
      };
      var199.settings.add(new Setting.PetCards(var192));
      var199.settings.add(new Setting.Mode(var192.bunnyEarsProp(), null).shownWhen(var200));
      var199.settings.add(new Setting.Mode(var192.shoulderProp(), null));
      var199.settings.add(new Setting.Slider(var192.followDistanceProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("Zuh+/C7j6oiQDKim", 376782043).equals(var192.shoulderProp().getString());
         }
      }));
      Tab.Module var201 = switchModule(
         var193,
         S.d("m+5uSFYEoII=", 1369599866),
         S.d(
            "1a6nO28gpJZ0mzTCv9qXBsjMnvNskmId3Gc1UtPga1eaqAPM4OBMGFlb2QqsZR6DIp9rruSr9IiYCA4oVAYxEv6uiK4or3LyVOVqNy9uuxC5+b6smz6WdxP6wM7FmcoFxVVeRHPa0B38mc1eSp3Ra6szmvHVcwDy64/w36Ugu0mtMCwytjeKMtckhm4fstIKK18hX/6BSkhV4Q/8539DQw==",
            -1729422558
         ),
         var192.capeProp()
      );
      var201.bind = new Setting.Bind(S.d("iQluB1PQMpA=", 1327335938), var3.extraKey(S.d("s5KpycYbmY8=", -565840580)));
      Tab.Section var202 = var201.section(null, true);
      var202.settings.add(new Setting.Cards(var192.capePickProp(), new Runnable() {
         @Override
         public void run() {
            var192.applyCapePreset();
         }
      }).art(capeArt(var192)));
      var202.settings.add(new Setting.Text(var192.capeSourceProp(), false, null));
      var1.add(var193);
      var1.add(scriptsTab());
      Tab.Module var203 = switchModule(
         var4,
         S.d("MtSW1piaKb7n7PHMFNAPjiaWuHXaHGPmoslhbMbq", -86936735),
         var0.getServerRotation().enabledProp().comment,
         var0.getServerRotation().enabledProp()
      );
      var203.bind = new Setting.Bind(
         S.d("EwWnPYAO6tSVlMlPLteDHG3CvzYi62zcPieZqvd2", 1880465044), var3.extraKey(S.d("ShuWKQYI/14eOlqBjT61dG3UT2pxye8lvvWDj8mn", 1967729709))
      );
      Tab.Module var204 = var4.module(
         S.d("0zn6qtoVEl6c1t63zS/Dx5Mp9oZ8FQ==", -1737417463),
         S.d(
            "XXfyTll40Y2xCbLe1WUZrR9OISSj0aCI7az5IDGUKmeKrlVUW54t0g8i8FirXlaWFwq4kMJbA/t4iD2fieO2TAlUCBBBucMLlnZqG8ccbvlRPw+juLpoPyKk2u1Obe3e/2Vvk2+6UVJepFOImQjtc6trCtoc3MYZrP5YvkDZjfO7EemoBuNhEYjocSePKozuOKfN4LmaNlBl7kDrxapCNqaM/889WiysLZdGgb8UiT4=",
            790851029
         ),
         null,
         null
      );
      Tab.Section var205 = var204.section(null, true);
      var205.settings
         .add(
            new Setting.Button(
               S.d("WHBVmf/tEkssmcE+3DgIcJNX", -1847554109),
               S.d("Gx5PkpuMXgrHlaIAOJ1yda+wXp7tgQ92YHmlawjM", -201465999),
               S.d("RfX+o42vrFM=", 285590019),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.getMinecraft();
                     var1.displayGuiScreen(new ChatScreen(var1.currentScreen));
                  }
               }
            )
         );
      var205.settings.add(new Setting.Mode(ChatSettings.get().popupsProp(), null));
      var4.modules.addAll(configModules());
      if (Uninject.available()) {
         Tab.Module var206 = var4.module(
            S.d("nySvwszTZ2yJ8FFr+4Y9Mg==", 2135532006),
            S.d(
               "wDHY9JCBlXn/3xjCedfB7QwNEE6Oh5t8i6Ys4sKDL2BxzmxbsRORgqWo3p/k20lnVtJqokkr1oV+4K8avDQPNr1x4FULMm7Bssk/rKA5uPNb6LDWOsqkyBxX6ebwraLwqriaDaINnShJchvx/MB0wxdxJsr76u1j7ulpWepjlBfN2X2xWUByrPtKaGTLyINYdkPexAduKPsS2T9DQ6QXb9yOI9pzYWU5N81eV2LlswbllTiCtTWuVFEn3JMDyA==",
               1524137608
            ),
            null,
            null
         );
         var206.section(null, true)
            .settings
            .add(
               new Setting.Button(
                  S.d("mWPJmmAnMR9T4V/IA2g2SQ==", -434220238),
                  S.d(
                     "WF129M7HfhLb99VPGlUtxVPCVTtnuvZQ6QrTo7tUsHJHDlu/VtyihL/dxbTdGmbES7N/yhrBFqC9b21+JkgO39nFKb5IBvK29FD3jiLe8LKf/se/CCVy0vnngP6aLXP1NYUWiiJm+A8lMojjGyEZNnYXU3lC/g4+aSKH/+YxgKPIQTPOhtEEBUbnut6Ci6K75dgOWIzaRWMYPJN/tLNALnIh+T+FsJ628GlAf8e9A6KjOgsxjCC0/X5qEMP0tRo42dlk2ksdvu9uIaAhDYcWsoApl2WfEaZhvbtWndtJMviZhLmiyLyPdmOSvKCv2rGLnEQMq+9f/rxjzK/nznJAJzkYqE6gVJteJs0EUqrzfgK2AcEmiHYPg9tCStDzf5HZGbh3a9NhSLVu2VC8kj0bAEqjpKc7plsEpxg=",
                     -1771906116
                  ),
                  S.d("6byADhfZVFYbQwihwrPzrg==", -826905),
                  new Runnable() {
                     @Override
                     public void run() {
                        Uninject.start();
                     }
                  }
               )
            );
      }

      var1.add(var4);
      addMods(var1, var3);

      for (Tab var207 : (List<Tab>)var1) {
         for (Tab.Module var209 : var207.modules) {
            if (var209.getter != null && !var209.config && !S.d("nFS5oIoWAttxZHLN", -2112743164).equals(var207.title)) {
               var209.listed = var95.shownProp(var209.name);
            }
         }
      }

      regroup(var1, var6);
      favoritesTab = new Tab(S.d("LrNkabUInLiD/wWtPVRjBfHF", 265422103));
      favoritesTab.aggregate = true;
      byte var221 = -1;

      for (byte var222 = 0; var222 < var1.size(); var222 += 1) {
         if (S.d("EtUwGxKJ8XYahlayONg=", 302161894).equals(((Tab)var1.get(var222)).title)) {
            var221 = var222;
            break;
         }
      }

      var1.add(var221 < 0 ? var1.size() : var221, favoritesTab);

      for (Tab var224 : (List<Tab>)var1) {
         if (var224 != favoritesTab) {
            sortModules(var224.modules);
         }
      }

      refreshFavorites(var1);
      return var1;
   }

   private static Setting.CardArt colourArt(final String var0) {
      return new Setting.CardArt() {
         @Override
         public void draw(String var1, float var2, float var3, float var4, float var5, float var6) {
            if (S.d("xsJcexdM+WM=", -283635194).equals(var0) && S.d("QD3UwDw83+rSwVRStNA=", 1009494107).equals(var1)) {
               byte var10 = 16;

               for (int var8 = 0; var8 < var10; var8++) {
                  int var9 = Color.HSBtoRGB((float)var8 / var10, 0.55F, 1.0F) | 0xFF000000;
                  Draw.round(var2 + var4 * var8 / var10, var3, var4 / var10 + 1.0F, var5, 0.0F, var9);
               }
            } else {
               int var7 = Recovered_2e.swatchColour(var0, var1) | 0xFF000000;
               Draw.round(var2, var3, var4, var5, 4.0F, var7);
            }

            Draw.roundOutline(var2, var3, var4, var5, 4.0F, 1.0F, 1342177280, null);
         }
      };
   }

   private static Setting.CardArt capeArt(final Recovered_2e var0) {
      return new Setting.CardArt() {
         @Override
         public void draw(String var1, float var2, float var3, float var4, float var5, float var6) {
            ResourceLocation var7 = var0.capeCardTexture(var0.capeUrl(var1));
            if (var7 != null) {
               float var8 = 0.625F;
               float var9 = var5;
               float var10 = var9 * var8;
               if (var10 > var4) {
                  var10 = var4;
                  var9 = var10 / var8;
               }

               float var11 = var2 + (var4 - var10) / 2.0F;
               float var12 = var3 + (var5 - var9) / 2.0F;
               Draw.picture(var7, var11, var12, var10, var9, 2.0F, 0.015625F, 0.03125F, 0.171875F, 0.53125F, -1);
            }
         }
      };
   }

   private static void order(Tab var0, String... var1) {
      final List var2 = Arrays.asList(var1);
      Collections.sort(var0.modules, new Comparator<Tab.Module>() {
         public int compare(Tab.Module var1, Tab.Module var2x) {
            int var3 = var2.indexOf(var1.name);
            int var4 = var2.indexOf(var2x.name);
            return Integer.compare(var3 < 0 ? var2.size() : var3, var4 < 0 ? var2.size() : var4);
         }
      });
   }

   private static void addMods(List<Tab> var0, Binds var1) {
      for (final Mod var3 : Mods.all()) {
         if (!var3.isPart()) {
            Tab var4 = null;
            int var5 = -1;

            for (int var6 = 0; var6 < var0.size(); var6++) {
               if (((Tab)var0.get(var6)).title.equals(var3.category)) {
                  var4 = (Tab)var0.get(var6);
               }

               if (S.d("/5BHU6+qejLcrTgD", -2058405312).equals(((Tab)var0.get(var6)).title)) {
                  var5 = var6;
               }
            }

            if (var4 == null) {
               var4 = new Tab(var3.category);
               var0.add(var5 < 0 ? var0.size() : var5 + 1, var4);
            }

            Tab.Module var11 = switchModule(var4, var3.name, var3.description, var3.enabledProp());
            var11.bind = new Setting.Bind(var3.name, var1.keyOf(var3));
            LinkedHashMap var7 = new LinkedHashMap();

            for (Mod.Option var9 : var3.options()) {
               Tab.Section var10 = (Tab.Section)var7.get(var9.card);
               if (var10 == null) {
                  var10 = var11.section(var9.card, true);
                  var7.put(var9.card, var10);
               }

               var10.settings.add(modSetting(var9));
            }

            if (var3 instanceof HudMovable) {
               final HudMovable var12 = (HudMovable)var3;
               var11.section(S.d("mlLP8iC0GHhoYp2NSJhP4w==", -820781084), true)
                  .settings
                  .add(
                     new Setting.Button(
                        S.d("gmrtihviCvIBFc0uenHoyfydkDeIDkgH", 1907104253),
                        S.d("ASVqXD/wAooki/BRBpT4+P4GOpKvJZ4shHnJRq76ghc9kEplIj8GyEHMJshQkztn8xv4a2v8dZ3o07soJ/k=", 803215930),
                        S.d("Vm051WZWT2Q=", 1844671873),
                        new Runnable() {
                           @Override
                           public void run() {
                              Minecraft var1x = Minecraft.getMinecraft();
                              var1x.displayGuiScreen(new HudEditor(var1x.currentScreen, var12, var3.name));
                           }
                        }
                     )
                  );
            }
         }
      }
   }

   private static Setting modSetting(final Mod.Option var0) {
      Setting var1;
      switch (var0.kind) {
         case SLIDER:
            var1 = new Setting.Slider(var0.prop, null).unit(var0.unit);
            break;
         case MODE:
            var1 = new Setting.Mode(var0.prop, null);
            break;
         case COLOUR:
            var1 = new Setting.Colour(var0.prop, MOD_COLOUR);
            break;
         case KEY:
            var1 = new Setting.Bind(var0.prop.getName(), var0.prop);
            break;
         default:
            var1 = Setting.Toggle.of(var0.prop, null);
      }

      return var1.shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var0.shown();
         }
      });
   }

   private static void addPart(Tab.Module var0, final Mod var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      Tab.Section var3 = var0.section(var1.name, false);
      var3.settings.add(Setting.Toggle.of(S.d("cjdAQwEj2H+VlUym4Lc=", 2146458341), var1.enabledProp(), null));

      for (Mod.Option var5 : var1.options()) {
         Tab.Section var6 = (Tab.Section)var2.get(var5.card);
         if (var6 == null) {
            if (var2.isEmpty()) {
               var6 = var3;
            } else {
               var6 = var0.section(var1.name + S.d("SzxdUIlN", 783438382) + var5.card, false);
               var6.sub = var5.card;
            }

            var2.put(var5.card, var6);
         }

         var6.settings.add(modSetting(var5));
      }

      if (var1 instanceof HudMovable) {
         final HudMovable var7 = (HudMovable)var1;
         var3.settings
            .add(
               new Setting.Button(
                  S.d("8/uzCLsq+ELFTvDbmIGvKo97+TvCvv0Y", -960242021),
                  S.d("MSdGapCl9Cdl7xT+Ercv9k+pLDYyZlkn1/vAyympN7w=", 1690455483),
                  S.d("Be8pPcS7QbU=", 758157722),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1x = Minecraft.getMinecraft();
                        var1x.displayGuiScreen(new HudEditor(var1x.currentScreen, var7, var1.name));
                     }
                  }
               )
            );
      }
   }

   private static Tab.Module switchModule(Tab var0, String var1, String var2, final Property var3) {
      return var0.module(var1, var2, new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var3.getBoolean();
         }
      }, new Setting.BoolSetter() {
         @Override
         public void set(boolean var1) {
            var3.set(var1);
         }
      });
   }

   private static void rebuildConfigsTab() {
      if (tabs != null) {
         for (Tab var1 : tabs) {
            ArrayList var2 = new ArrayList();

            for (Tab.Module var4 : var1.modules) {
               if (var4.config) {
                  var2.add(var4);
               }
            }

            if (!var2.isEmpty()) {
               int var9 = var1.modules.indexOf(var2.get(0));
               var1.modules.removeAll(var2);
               List var10 = configModules();

               for (Tab.Module var6 : (List<Tab.Module>)var10) {
                  for (Tab.Module var8 : (List<Tab.Module>)var2) {
                     if (var8.name.equals(var6.name)) {
                        var6.copyFold(var8);
                     }
                  }
               }

               var1.modules.addAll(var9, var10);
            }
         }

         Minecraft.getMinecraft().displayGuiScreen(create());
      }
   }

   static void rebuildForTest() {
      rebuildConfigsTab();
   }

   private static void configResult(String var0, String var1, boolean var2) {
      Conditions.message(S.d("Dcuv5yIDFOIP5QQvYUI=", -1939698478), var1 == null ? S.d("cL+rKA==", -1784202885) + var0 : S.d("NBhlQw==", 1976524555) + var1);
      if (var1 == null && var2) {
         rebuildConfigsTab();
      }
   }

   private static List<Tab.Module> configModules() {
      Profiles var0 = Snowy.instance.getProfiles();
      Tab var1 = new Tab(S.d("Za8Vq+11fdv2HMg+ZJU=", -857289620));
      Tab.Module var2 = var1.module(
         S.d("Ce/nFQktTHOAOceA1QE=", -2100785500),
         S.d(
            "aGdICSyqKo1lEP+O59lX2XMD1tdM3FZr947weyuEjc18txzwm3LW764mDDkJ2yDOl8/QUBYjBitn23D8/QZ8XXBVinuuNXIUl3bobMfcvtrcy6IpS6hStbriDxcGYrs1BuqSPAhWC9M7Mpzj",
            1936687741
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(S.d("sTzrHN2MkjVh7zZWMHs=", 345059190), true);
      var3.settings.add(new ClickGui.ConfigToolbar(var0));

      for (String var5 : var0.list()) {
         var3.settings.add(new ClickGui.ConfigRow(var0, var5));
      }

      for (Tab.Module var7 : var1.modules) {
         var7.config = true;
      }

      return var1.modules;
   }

   private static void reloadConfigs() {
      Profiles var0 = Snowy.instance.getProfiles();
      rebuildConfigsTab();
      Conditions.message(
         S.d("o61vmCfIidBS1vU5Xi0=", -448929310),
         S.d("39dLHNKb9q4YbzGPJG1SWkR7JfwMjQ==", 899481577)
            + var0.list().size()
            + S.d("QNglEaV7Rt9k8VqxscM5Qk5y+ma0X2ZnHXwkzU+R/d+Ox97oi+GlaxOPepx1JfS/eN1chijI", 1849259356)
      );
   }

   private static void openConfigFolder() {
      File var0 = Snowy.instance.getProfiles().dir();
      var0.mkdirs();

      try {
         Desktop.getDesktop().open(var0);
      } catch (Exception var2) {
         Conditions.message(S.d("rLg9D8tciJ52t1nSsl4=", -889004036), S.d("9Rwkpv+8ArNDM4OFR7RBtniwzylBVA3r3L45YvxVxB/fKg==", -111569885) + var0);
      }
   }

   private static boolean iconButton(String var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var6 = Setting.inside(var3, var4, var1, var2, 17, 17);
      Draw.round(var1, var2, 17.0F, 17.0F, 5.0F, var6 ? 889192447 : 570425344);
      if (var6) {
         Draw.roundOutline(var1, var2, 17.0F, 17.0F, 5.0F, 1.0F, 1090519039, null);
      }

      int var7 = var5 == -43691 ? -32640 : -1;
      Draw.icon(var0, var1 + 3.0F, var2 + 3.0F, 11.0F, var6 ? var7 : var5);
      return var6;
   }

   private static void rebuildScriptsTab() {
      if (tabs != null) {
         for (int var0 = 0; var0 < tabs.size(); var0++) {
            Tab var1 = tabs.get(var0);
            if (S.d("rqyAfpgx8glpNtTLVYQ=", -1853762146).equals(var1.title)) {
               Tab var2 = scriptsTab();

               for (Tab.Module var4 : var2.modules) {
                  for (Tab.Module var6 : var1.modules) {
                     if (var6.name.equals(var4.name)) {
                        var4.copyFold(var6);
                     }
                  }
               }

               var2.scroll = var1.scroll;
               tabs.set(var0, var2);
            }
         }

         switchable = null;
      }
   }

   private static Tab scriptsTab() {
      final ScriptManager var0 = ScriptManager.get();
      Tab var1 = new Tab(S.d("HQ5/nK3JOV8vZMe3Xrs=", 411481354));
      Tab.Module var2 = var1.module(
         S.d("EkvBAPtrY0BA8FtzK1cjhYyp5k0fQdAGoQIjCw==", 386357991),
         S.d(
            "+Q+aTmW0GaR+KHtQCPkvyllPuCj7A/BciZjE7GvhfMpy/RcW7samdIilgrf0Lv2XRyTeXVqNm4zr3CrGB1cIJNr5LfdsTzhy9dXilyYmeM3w9UeMxQanDUHHp6Jd/evzeUN2ErBtif/ucqiaGnrzUg==",
            1973469880
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(null, true);
      var3.settings
         .add(
            new Setting.Button(
               S.d("i2D6pJRRgFRgf1yB+W4ot1ENiJNEa/e7prBzyA==", 1761581552),
               S.d("mx038gNhFhwhp/+BG5wfDEOcoAEJ7SiSojAum7fAW8xrqhsJA3oqg/lSR26LtYFE4VSJSa4q", -753017572),
               S.d("yImmCQGnME5/wIH1", -291466397),
               new Runnable() {
                  @Override
                  public void run() {
                     int[] var1x = var0.reload();
                     ClickGui.rebuildScriptsTab();
                     Conditions.message(
                        S.d("lRkgvZSc42i9MZOc740=", 1502955756),
                        S.d("fbrcLg==", 1719580029)
                           + var1x[0]
                           + S.d("lvw7jsuB9+zrf4sTPfQ=", 152914412)
                           + (
                              var1x[1] > 0
                                 ? S.d("3/2M9lQvSro=", 1233774111)
                                    + var1x[1]
                                    + S.d("GA+r2avlapfEV/+fvko9BsaU/xuxnz+vmI4BdmFju20AF1QPHQVsC80MiBjkJgcR", 1139432858)
                                 : ""
                           )
                     );
                     Minecraft.getMinecraft().displayGuiScreen(ClickGui.create());
                  }
               }
            )
         );
      var3.settings
         .add(
            new Setting.Button(
               S.d("NO6x1oFqDmm2n34DntRUe1LBMW49nDgT568/Aw==", -1831701355),
               S.d("jYd7zLn/99rh/gFhVx493LDMiTYD0WgvDrOoqpSTGJHnKbPKcASqvSI32d3bERl/5CGXpZ+n/Qf7fhEAYj+7Z9l2xg+H16k+", -1087748111),
               S.d("n6jf08kwTd0=", 1418708324),
               new Runnable() {
                  @Override
                  public void run() {
                     File var1 = var0.folder();
                     var1.mkdirs();

                     try {
                        Desktop.getDesktop().open(var1);
                     } catch (Throwable var3) {
                        Sys.openURL(var1.toURI().toString());
                     }
                  }
               }
            )
         );

      for (final Script var5 : var0.scripts()) {
         StringBuilder var6 = new StringBuilder();

         for (String var8 : var5.getDescription()) {
            var6.append(var6.length() == 0 ? "" : S.d("zSM=", -1046304173)).append(var8);
         }

         if (var5.isBroken()) {
            var6.insert(
               0,
               S.d("f+K/sIzBTcblcTw2yIQ=", -841810343)
                  + (var5.getError() == null ? S.d("mmuOzH8zPN8l+CHT5pOt4A==", 1493937800) : var5.getError())
                  + S.d("h5mxO5HOF6OPomkxi9RDIpYruHohb7coOgP5rUC5FiRQQNZt6Z3AMOtctj2PMd+b", -111485985)
            );
         }

         Tab.Module var11 = var1.module(
            var5.name, var6.length() == 0 ? S.d("Yes0HZHrYjuNZroI7oVS6Sh/", -239858591) : var6.toString(), new Setting.BoolGetter() {
               @Override
               public boolean get() {
                  return var5.isEnabled();
               }
            }, new Setting.BoolSetter() {
               @Override
               public void set(boolean var1) {
                  var0.setEnabled(var5, var1);
               }
            }
         );
         var11.bind = new Setting.Bind(var5.name, var5.bindProp());
         Tab.Section var12 = null;

         for (Script.Setting var10 : var5.getSettings()) {
            if (var10.kind == Script.Kind.GROUP) {
               var12 = var11.section(var10.name, true);
            } else {
               if (var12 == null) {
                  var12 = var11.section(null, true);
               }

               switch (var10.kind) {
                  case BUTTON:
                     var12.settings.add(Setting.Toggle.of(var10.prop, null));
                     break;
                  case SLIDER:
                     var12.settings.add(new Setting.Slider(var10.prop, null));
                     break;
                  case OPTIONS:
                     var12.settings.add(new Setting.Mode(var10.prop, null));
                     break;
                  case KEY:
                     var12.settings.add(new Setting.Bind(var5.name + S.d("vIk=", 758040788) + var10.name, var10.prop));
                     break;
                  case COLOR:
                     var12.settings.add(new Setting.Colour(var10.prop, null));
               }
            }
         }
      }

      return var1;
   }

   private static void regroup(List<Tab> var0, GuiConfig var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      var2.put(
         S.d("hL6EIc5RRGLe+FvIP+6VnA==", 1314688680),
         new String[]{
            S.d(
               "PeZ5jMlE6uS6aqGQVpNJBDiiKgycM+KSPARcldoguxOwbwkgoUDuMGs7wFGZa8xQCoK+xN7WJ7ojXU4CNtpANpYP+b28m7oWnrTt3NpcVfnQn8nskrB01X/a6k+WBX76+y71q/eDn9JkYVfpH7SXnFiat9M=",
               -1546667823
            ),
            S.d(
               "HfsXb28J1nN95/0J1ClAcuEzI3sFDQ3JcvrM4jOVFD+ZfIHWEZhNUlBy71gvLg1N/ZW8GCk9apxsWwh0Za0CkualC/LGSJwKxrj8n/TEH5TeT/g1WTaPYbLFC90h2I/6wlxKVLFpSfO1ai7Os6Y4MC40I9HBZbHMN65DzQXIfskbvO9D6nX5eKTlJo1QNEbLeciSgy/L",
               1290329431
            )
         }
      );
      var2.put(
         S.d("nhiDtVYRquP1q/Y6FAbe7MdQ", -517702710),
         new String[]{
            S.d("p2jNuc2/5bzwxjTbhwkD587sneCxAEDwXDU0+gP+cVvKBnJtkSbz5P6gGfO2z6477ipLpzJXCfiBVojnitrYeNVveYhLHwZaj2rrqkh0HQCUo22sYYUoSX9skXgpJQ==", -1259018045),
            S.d("WAM7M+syO983JjWPH7GDGd2kcBioPU7S6CkBqFMkdX/EC3OWqXSJ9jkIdpqvVMO/dXlDfJWcfL8PeA==", -1620553426),
            S.d("tlwTfESzKhbsGu2xUegqQ9Dw0+1J0hFb3KAT4Si7pqVHbpIH2O8=", 1566131373)
         }
      );
      var2.put(
         S.d("Kmk+lMnYb4ww4ABWaycqXksLqKA=", 534810870),
         new String[]{
            S.d(
               "RaxZ4KMkJjMFfG+mKOJnS2S2Uc4vFYiOY5Z1UeWnqdYmmtmoGhwwFye+JpkNPQDd38sNKpFr16nI9LqQ7GMDJn8WoaMYsmO5p349YroJtP99lMyf5nqygSisV2lU21Qq27k=",
               -336646783
            ),
            S.d(
               "YX8ScyNuLXBG5V67dpOFb+zeIsZTP2HEoFD7g8NQEJ+nG8FKEeGGLNYR3zzQ1rjvTb1ncFUYnEjf2z/3JpLq3IKfWUifQPvYpBDC6iVCNa/wPmKuAbmfwk0500MPaojJ0qgGGr6eth8J2RurGgQE4cSnYGOJ5CFjVNo=",
               980773692
            )
         }
      );
      var2.put(
         S.d("c7h14jFxpQRE8W6lO9GCO7Xd+EE=", 1844932450),
         new String[]{
            S.d(
               "3HcnIzUEOhZ8gmI7CnBCnX9oLO0GPsE30ntsqhmcH6aj5QGYrbpp5gB7ABYBCBZHM90tuGOLFHBG+jAxg0tyf7gjihOOPWd1Z1nXVCdjP9wZCJ1xmOwvLEf7/KW7JnR9hiDTchrDQsebustG6J51+7vI+eLYZU/2DaVBpecJXz5YkxN+zX/cl2fIj5f0hTya38+7cX+AsDGTrUtl+7ZxaKP7WGnXeF/jy97GH9Gl9LjMdM7MEMnm8qQtsZlrojnZxpQizUuqRy0KpSBj47xuS7Q7Hnl0bg7ppnSUHQ==",
               28349265
            ),
            S.d("gsvPugXWLDZwtp3EQfL9ijsCx0H8y0t4Hizzf+YY0d97W4GG2wLXf7HflpmYx/yAEY20hQ==", -1291762259)
         }
      );
      var2.put(
         S.d("dx89VT2jBeM2bQO3AnXbZw==", -1591985803),
         new String[]{
            S.d(
               "4O9di4NRoC8UsskS01M6uD/0MsvrL78891qutkEOhbNDD94SoRPNyHEehkfWi+cY/qZzKGI1ibnccX3hZn2aOu+TKwtMtucLwqyOSQfRAC93CP0l7weSrEklzfwo3q3iuXGQKfWsQkuM+8EK3RPbm1+3IW8xAzjfpWRxFEIY9izcFg==",
               602102543
            ),
            S.d("4s7rE6rrKfyahCRwjg+BjQquLnVGTW7ArnMGtc4x1asJy4gTQwtaBP+AAJhazOsqcTI=", -1600876909)
         }
      );
      var2.put(
         S.d("r7CXPfQCI4T6IsnZsbjr2F0/jJ9oVq0i", -1958107793),
         new String[]{
            S.d(
               "5Lfx/jdQgLSH2iUrbCetqZ+tJl2WO8krLqtn2r3svG0EqTEKCHvcyw3RhqVag1laUfq6rpoez/1TDOT9n596VGd6A9W/YSnIly2ZOS2IF0kwCQSiXW5x4oWZ5fLSRpvmtdWon8EKGYtPGgP8HtKQq5eB6YvMRQg5TjqgY7IRDkysr5k0g9z+rxAzX9sq068s/ZN/iwZ/eTTg2hT2",
               534265777
            )
         }
      );
      var2.put(
         S.d("z/TDBhkPiNmvJuES", -121127368),
         new String[]{
            S.d(
               "GvgHLZJql48B5YFjYQX9By/IyJyntlA1k5aTENGHMHr159NV8cbwIiI8ppsRaCl1LSSVL8A/0nrPe9yrnFbBZ27GkUgDus23aIn3WCqUTEC2cJdY9Y1dcg2rpjkr5jl/yqnhZKxg/Q30tOPiw5jU9MGL",
               -1342606599
            ),
            S.d("YI6BCxKwY3mfrDMvxC6WdchXANeCH6XdgZdaxMx9hNJTpUHSXOmWVbOf8cNvdYtYa6sUByPgVZXhzh/BZrJERWZgqJN9Be5SSVgaxzrvaVcD0EwMabE2I79Wi5U=", -1208099136),
            S.d("HHhxoVko5OJb1tAkkJMm/KOK+GJwp7/hB9UUNUJgowF1og==", -531372412)
         }
      );
      var2.put(
         S.d("bBbIl55+ggPKRJHbzjT2Rw==", -810769947),
         new String[]{
            S.d(
               "0qJW52jM6ivZV79CL42bp6ZTMb4imdNhoVLmUJZMJZvcmNcuKT08zIGPBbReQRMGGAffY4moekKT7/uWd0QV2c+lMtRnHN9/KauClpgSTX1MEPFWXT4eY306pS+wFhyTlpBXVV2YRjha+xDQKYdXfowWAP6LeiNk8Dnm/YWqh6Q=",
               -53513911
            ),
            S.d(
               "Rtz+dNxaeCKsFxlMM74sN7xBLrz+kc17N99/9/9Zk3MyB3Fka27F94oUorAxXh2YJ26i5TlowxvfVnkNJTNC/CfwPVajlJwGJ+8Nw2HTxT5fok87KwX8DPm53llzCh6/ARqc4TFctypU+cJ+SwUZMCG1PtzGEe4W7/OzPvM1ChMdYr/quxIbLa6gwU3CeNZPly0=",
               709584665
            ),
            S.d("zbf60s0vjG789Q82+ax9CeY6UCYVzQaNb93Vcw/3B6VD4rKvWHhIraRfWX4GgyUOlDt852qqWpBENKRAJPXNJ0YSuqaC/C/POSLY4g==", -1548984092),
            S.d("K4Uj7qIyx4tSRI5rhFQt4retU9Qx1hMCF4yjxBBonamm5bZr4iZvdrqh8AE=", 794919024)
         }
      );
      var2.put(
         S.d("Nk3PssIIA2D+CcBHr3vgvgba", -405040365),
         new String[]{
            S.d(
               "zJhWyoMa9jELDLV5W27dORs5k7PbBH4IvUpGALxmh3y68so4BubfjMU1rYyVGWiv5/0CZDYFmJgSEAd4M+NdAr0BcG+60NBkqlQ6pYOoHrtKRqKw/yUxCE38Xoq7kQjnUxETB2+Ebif1RebWU/MeIkrbDm9u8PhM+sV4jti4xHGu7BuW8gMUZ6W/BLKX4fx1nqLwo2eQi0Tiks+4K4CJKB+am+vmy07KGQmTz39lzHELAu3aq2mWzQ==",
               999457901
            )
         }
      );
      var2.put(
         S.d("bHsp8A6KMRgI4vR7FCUE8lR9WXnjlA==", 123455503),
         new String[]{
            S.d("vwk1bIXCpmwqz7QcVFRpHxxqRTcsyx9dBBEQk8jlQQ6O1jG5v7bxRKAVrp269oajVA4zS8SJ5NWyBSzCExlg/0u9bUMNsudtVAbgM3eB0rJmK/0gkOm6O1G6", 1567227297),
            S.d(
               "T5RjtOBUqnbbhZmJ1UbfiGv5d6YB0pspl/fXGyVUEzb2BIWl/mMYNmS0PhsXTnJigvJy+v9XyxFaJiPI7pm1UEftbYXDuItXk+Paf8HYmb1+hG1dBe9VCpSslFo2x5yy6IAvzg==",
               -1806429384
            )
         }
      );
      var2.put(
         S.d("PKauuUPSsb/swvw597l6wZ2z++se0hTdKus=", 254711130),
         new String[]{
            S.d(
               "6JRyiV5RgscWdiGam5f3YiosvRg73T/MkVzjWSjfMbEiSBt9eaiwMPfAgjUQ+itc1KGfjjwl0ZfKENWKLkk0YZjTPfZIOKXuDBhG2jW4Cjpv0ErVwy5OhO3T/SEUEzLo5ccnAEe8lH8EFy0LIbds6w==",
               -1068592725
            ),
            S.d(
               "39sgcf3JvdpcVWs6kKNyZL05O4j9l3fokKwJ/2NpQXKFffZt25nJBmd9cm8wPE9qQ/6xZ8X5jBfVgkDWq29P436leZjVw54rdrTW9TUEE1XKQbW6/T/27rBmYh2P92ZjQrIwGxPo2+WnECOn/qyiywJ2yfD5SfdiOw8M/fq31BsAdGgk",
               -277509129
            ),
            S.d(
               "4WIfCEXCWak0ClKaHCrG1xaK49aXJ5VUPS8v2NeCYB1DZ5xECAWHlPaNie1tbCEFmOK7Ic0ufrpugbJbkHjuyYfsUusvASn7OP4e2JPZUfac8K89+PbAJT/94RHcnzuZHv7VT7KM7AOuSZ9TuaMChVYAzfpGgjBl",
               -1748288848
            )
         }
      );
      var2.put(S.d("9HWgfGYlN5HkSsE2", -125949798), new String[]{S.d("VbOI8jRwXGyeSAI+CfNrgyzAtEWDGFbBQSibZbFi7ChA5hOys9khpp4Acwt1pA==", -2007514066)});
      var2.put(
         S.d("c8LxkbENEwraXpLkVbPJbFAfHvo=", 1360761672),
         new String[]{S.d("iIN+GKmee8iwFumHvDuPe4AkMDQhu1Id3lTRcHsqRfHAkytYer04Q3s7Fmtsw77nUIieXOWgC1biOvrW1B5tebiUA6mERGFh/NPXcA==", -563821177)}
      );
      var2.put(
         S.d("pPW02WtVlJs1GmUX3uliTrvQ", 907057087),
         new String[]{
            S.d(
               "KmbaQ0n0adguMnCCb7dL1R6tDOlHgOVus9iozoPJhS2lIZj0xIKdWW2251jYi+g9Sq7uYvbFeJcXGz7/rGG8gXD4JkImsKz4HUdSlG/5QZcQVm2Q2oFFh3AB2iQAB9ChAv/ROeZ+PJTkEg==",
               2139721087
            ),
            S.d("gb8809ZpOivcZd6zg+/R8iLi0BQosdwN4zZMnmljjeG1XCtaJwpXkpOyMPINkUByWf/vXh1eG6GtV36FJQvKQj9ZZK7uduhMURiCN8nE3WJ4/g==", -451220340),
            S.d("ykzUYMOTNLujypm/CKFBENzfEckavtw4ELwr6+Qq7vn94BFzPWqzwScHFZ0HU+rJwDWIR2RrgoVrOlzIlSl273SB", -611445720),
            S.d("Amj9I4SwV+q8ufm6r3IAngqIfg37BR7Nayvoh49YaN/b9BUxShK9VtqdHZaQEsqNst+fIpH5gc5YRbLVfwb5wUQL", -1895425761)
         }
      );
      var2.put(
         S.d("0lk40wocTwB44Q8QPfaAVOKR", -1557258275),
         new String[]{
            S.d(
               "KeB8FYejEMe2bAXjGVZ792QGABRBn6z4OaJwwFUkb9cp0M0lesDm15b6Wevi7aO2RaSl55KEIem1K1uqVQTKVNBeDUfDCNJNwS+doi4PMbHdpsaaFtKu36rX3GZ/cAZ9vkkTIsOLbnvImsYV8T/lYokakd9Qt892MOs=",
               -1644902668
            ),
            S.d("Fhp3DsUlSKIzzlClEL0BIZi8gm3fuPIF1Wo8HC+skS1Od9kM+moTBQG90/mNCpjqpGVvv0gcWSCQMkOUhJuRew==", 875670749)
         }
      );
      var2.put(
         S.d("vNx6hHrsuWKng/9WzLKZiKs9Co//UVVM", -284525300),
         new String[]{
            S.d(
               "SifuhkMuKFmTL16YN+2DBcCvT8/bImOKGh2VMdNgdFbypwZ0Qxz2o8YXaZZlMgi/d/CvOiGIWIYwDLxLp7rSCeHCb+3dO7YZ5NMQhZXO+tn4jmhI70FtfR1Fh6Pp/92m0ZM+kbnk2gQz8AFdEf5H+qL9HyE4uDjCvj4=",
               24574208
            ),
            S.d(
               "xAX61XJQVoCJHb9jz6IgTssFHg/hz+CERJXcXsoRWH/AW9BOnR17CXkxt95bJmITTYN2DcPC9jm8IuGN7ZSYYATCydprpHDoLkRmV7suXpUyxkLZwTGpVUp3sZZsXLoJfRa3LFGdfqD+3M3HEqM5Eax+zwgJCA==",
               1185434177
            ),
            S.d(
               "KpPRweQtMjEqR9a5a/yg77Bd07i7FyHwxYwRx5d7rPo4Gkr05qYgZ4FiTDriBM9HtNRvXtsqWSPs4H91+WoAQJiLEbFqAJAbx54Ab4u4i9lv4t2zHafxnfE2lCJ4/TTdVMp4AGIbqeZbx6VXCfOjdN7tEhrpwdv2uXkAERhv1ClXk/Wg1DzvdjogdK/6YzKvTnlvFXxkjz+XBQ==",
               -941436523
            )
         }
      );
      var2.put(
         S.d("u5sM0In8jFvG349jNNi/36RX6idTGw==", 2132937288),
         new String[]{
            S.d("bai9KFL4w9OouwNzQec0taw7AZiAnDdWrWZ5OHkpEpk0BPdmRc8MTmfWbe6+TIDt5MapS+nP1Ue0YWQXd2hxS25G1WXCNjTV4CGkiINira2I8/4Q", 699856765),
            S.d("FU52WgoUbdsfF4eQRP3A5i9496fUe7yuJ8AxfLvfFM3Ruw61WdBAvdNF", -355104172)
         }
      );
      var2.put(
         S.d("nK69gQp2TK5eKqjw", 1392913896),
         new String[]{
            S.d(
               "iGcFsuVKwNmcw4ozRRgi+DKirb1lYJz/DT8IbGqG0HGrCerYAUnS+el6mOUtQJpXD8JkHsgovg9qAycJMpwmxVLQC6dhqgQbUReLqjtGBo3ZxV5TEmnZM/JRNs2sHCiE9lKAOFQq5zDUVYKc8lqcp/VaTiHmNJPFwPY=",
               553856439
            ),
            S.d(
               "m2NQVwvJ2vITr3YDVNckKxnPIYmHzhLb/AX4syE0xzNnxTHS2gufqTsOCS9e8ZzzOomDY6+uqFm9F4d/tXGXxNzDOhE6mEpyebim/RC1FQqqIcvKzdhFhvJvxl60LEZGqfbAjvEa2vE=",
               1465770606
            )
         }
      );
      var2.put(
         S.d("TKRHJYCcvjoehYNQjeyEaMX/mWk=", 1659084800),
         new String[]{
            S.d(
               "rziPBdsjFzDNr6WdmuxjjUqTnuSM+98M0Rs4R0DUHbK9SbOewUg5akSHYsA4LEqKJWre+4sizo0z6v6uEXu0qriBbwYGPmxd/ocC6bikeBEaAB33C2xs0wqwURY6fSDb/maa6dOj51xAPUOeNV1rnKRwEOuZZjO6YFEI73II",
               281600344
            ),
            S.d("cqnlGdBY0kd2QUoISWdi7QIgRIZtFoqtSbnFxbyVz64NhrqV285urs42/XipnQ/KayooHf6DqLGNu2BkD8RbT+Ejg7Q=", -953224874),
            S.d(
               "NM2Dgv9GdgL9P9v6tDMFFJFE1A6+yLGK1FrYnzm0lPY/iFTADDzr32NWKk+lW+ohcULyBN3p7IBl6+GjMpsIWfmRCAlHY2bzE/ZxMO4k+eAZ5wEXsfIofTT5AwWepT/SX1c9uPTJOWOm4BX3",
               808601425
            ),
            S.d(
               "g1t7DCl0/aWH1XCu71Oeg4JbfUE1og7TE4HTB3ZblTsr8aEmXqpVORvZe/HSugn4KMLURb9MzurmIV0RwH3WPUeVTzw+PcDqDsoOJXxTwOZKxWOyAR4Ei2H+tfmbZxc5trY5efmoKFzFxw==",
               -1775305945
            )
         }
      );
      var2.put(
         S.d("iCbiSgzQE+fjYJK7QezdmJwQ", -1996002854),
         new String[]{
            S.d(
               "9CABQPp3itHxx/BwPaEaGddMpXlppSv0QKYj3zj7BMqCluxL5SsHwTDS6pOmf2QvMAt3mBOcisByfVSksv0aR9WCbc+vKHK8qzw372SKx8ieQO5wrrbBbHlVOXD8WvBkq9qzm4AKxuiGnvoqo+3ZOT+Le79tf43UA1lPUI/0D5XJoKCc7YcqBPVNH4GAOg==",
               1084583531
            ),
            S.d("MbAPTwSb4pOoSLR8VA5YLDpMp+jf7Gtd", -21966288)
               + var1.listFontProp().getName()
               + S.d("zJLsektzRZiSZM7fIRAWznLwIYil2DQNg8zxjIY7lVijbDFCPatzJXwa084o9Xl1B8fZqqk1zuf4HgwWyf2tpOTawS4EQL/PEx/xR407", 2013413892),
            S.d("Awu8QK9Jy73m5CJkMStLvBDi3eaCuqvPkaYUxaoD+yEUY2ypHZQwT10Q", -1738919276)
         }
      );
      var2.put(
         S.d("O1G9ND964vt10n6rUf9chaZKnUN7N49fzXA=", -2093830402),
         new String[]{
            S.d("77Qz2MJRAV5lAPbUJKEBuNErcvCo+gmztleMMQxtTLDgM7rMXAFldjjps+6xwTY9qzTfpxArZ+UvrHTp4iQheUq4DsaHklqTaN/kQB6d1hiKMpwApQlIRXAVnzU=", -700021758),
            S.d("gOcHo9AkxWcsR2FsihTy9KT/WMvDYGKy", -1653780028) + var1.noticeFontProp().getName() + S.d("uHvISgGxyzCDfnOQdKqVm4M5UQ9yYlDU", 1200999142),
            S.d("SZWAzBUieVbwZLBCK2xaK5i7x2AoaM3ZYgX3a4YUoyGO/dilnCOPTlantury0WrWwc5Uq9w11tNUfyAMOb2Z+jmgvaR5PIhpL1tMXed3gTN/DHVrL2kl7g==", -836521337),
            S.d("/1tYdq+MHpyhb5rKK2NgVyafYY8tBq3jXoXSghpyaYERvtv7LCNP0ioR", 1787652945)
         }
      );
      var2.put(
         S.d("GqEGudHawMKI6Of53mbAvlJeXqU0OWD0u1AHyUiY6XyDD/gX", -550292388),
         new String[]{
            S.d("wbiVzTvYo0PvyUTGN4o+sv5Jq9g9YiwyABnVOowmcyESjWVv3J47AckPJkveUdFm0W3OvM8B88ngtM4sOV3pd5SoQA0Dow==", 6883758),
            S.d("OVurQhtkXhItv+n/xD3zrzwzq2kWPYxW7nnQN4lXl36XkBewE+vopQgA", -1610970648)
         }
      );
      var2.put(
         S.d("D8UbE+mjBBEuwvCHGKzjMasv0DTlXG7n19ogc9R9vIh7Vvca", -620117220),
         new String[]{S.d("4pofVmEcUML0mfuUWyZe4C3eA0yW9YIMy6VABWmqjuDaSVknmJ3nMrbWhuQAbMHOlTqM8spRVH96Lg/7S0X5SWz0GmnXjYqGi5ecNqOtAcBn2/3w", 893460374)}
      );
      var2.put(
         S.d("M2c2rTTi43MMRkZ8oTSkaRwAkx+nE5gtwjdCWLfzYADYdg5XNnjYDRhf/5Y=", 1721999560),
         new String[]{
            S.d("53v7VfoVWdt9ODmglE4l0jfORB1B69chF5gbDFLJD1NwsdhuEPIUurJz/a4UMxXq", 397655709),
            S.d(
               "xLYto2wbZGwksbVbfdGz27W+AWpXIN7oXuC0TLB3HXI8otKaeqcep4a8cT9rMPdtv/vDLLnBDQXkraNLL9m95+Or5vV64FEQNVDy8IbXIZaiR/1g0pFx61MVgy260PLRWMa4Xw==",
               -1268802562
            )
         }
      );
      var2.put(
         S.d("hP9Il7t9rhbl6+ymOKS2Dv6g", -1783770773),
         new String[]{
            S.d(
               "//Gm4ODG+tyXckKnYcf2++QUl3ZFQp5B4X3YlOhkWPxjQFMS3AKUHiwPd2zOZbTHBymdNVK4+NfKF9fgcxZXja4LXwqQVtrGyK91QSomJfzrcIc2P/mGOsev6B/pU28SWJlqr5PHcryOr5qEdg62pSN1sX5602Yaf4sSgwkWnEYyrXXVkTJKsg==",
               -1387010861
            ),
            S.d("XZwcUaYNvNEzWhwmSoqByNFIjkA4J0BWzI20xtqsILniDWHLpZJJj9KCEU8btvRQwgRwpFos8kiMbvha9RQq+Tv03l0A3BcPYIG1x2rqN7kBSFGhgcA=", 345930033),
            S.d("e7XMgNpPZ3S5hxvOXjh9C258T4eWUngyhCWHV8l6viJBKsOeUuxMPK6uAq3ysQ==", -1126730865)
         }
      );
      var2.put(
         S.d("Uyy7MgizvNlmk1ROM0Jwts3DCMU=", 1902239128),
         new String[]{
            S.d(
               "F44MKHO3Ib3HWMA2pGwDSybzHKd5yhJ/Z2dsCsUEEv+jNiGuRUSuk9yojDdgDFvc4qubfBKdrO8IicMHx7RKzMS2hcjzX0d6UF1tnJR4syLUyw+3fBSbOdldIwJuABeoMMMaV+a/CznNBIguqD2tTdhcFAZ7Gw==",
               -1131229894
            ),
            S.d(
               "Px8U+GqR3Y+W+EZ8zLnsIhFZpU/06tRylZYI1+ZWTd+l+cemQLeNeHxUZzTcrqh6v4Irbm+iA+zR9dULNzITqJ6WOT9qPwpAH94QtGLr7GziISrawl3CxNDKxs+h9DSg6sV3OJxL7CrJgyt7oiYMLnb0jPuHTT9SFGY+k2Zz",
               300686067
            )
         }
      );
      var2.put(S.d("N84IyABL91o3cIl9Hvg+0VHL61FKUQ==", 1049255433), new String[]{S.d("cooIMk5oQTBzGTfc99dhN7DwKXcjmqS9ZUs/d4fB", -1853964181)});
      var2.put(
         S.d("YL0NwBstUNal+4G3Pk/cz1Otq7Xj7A==", 1153527922),
         new String[]{
            S.d(
               "rGWwM/nHSNwimD31tNc8Z9nYg8ElKl4iv3difxDPI7yCBqvkVl9ZlUqrMpR8kER61EQhGpbHzPSliwRXQDJW6SHxngXbhoo+HMto26tTmkTCJAOHb+TP/b0+azVMdtu7GAZdSQ==",
               473120489
            ),
            S.d("M3mXZSdrGSywTMvY1PHWRSG2", -1141594578)
         }
      );
      var2.put(
         S.d("anYYSFqqFxA6/bA2", -744240419),
         new String[]{S.d("4rNQ0vEfjmdX1YsTRMlSLntpT0FillDzVDpehiH9cPwhtgcFriagW9ddig6efSmIEub+SovO/6oGPlsd3jU=", -831815552)}
      );
      var2.put(
         S.d("1qhIW2/fh5utGSvik+E2wOs+MaunZr/Xd0j6lQ==", 1382897157),
         new String[]{S.d("UfltqprZxe04mL2WGSjt3tIHEQxB/9Y7g/J356rIR07RqLhlcG7quRAJ8otz8EXDYSYQAoYzWTK/Fe3oM8E=", -835188887)}
      );
      var2.put(S.d("sZDPWkcIFGf68Z4ruik2VfAB6UwPFg==", 495795173), new String[]{S.d("eBv2dKXG9QE40HDpxej8Qr7OlpQ49A==", -1758032962)});
      var2.put(
         S.d("nI2vJO0KTSqlQLzrugb7v2vXS4ba1th4IOQ=", -1732947306),
         new String[]{S.d("9Tr9ENCyjiMhVroUO8NU1nmkqk7oZw+vUAmcbuiys6s8VUT2qtUy06tO4qIH/BEDYmtxvA==", 893707827)}
      );
      var2.put(
         S.d("AZZTmqfJizKhLa3oqP8CBat4WgTx8zkjJ8QdnzmxB07d9A==", -75818230),
         new String[]{S.d("2Nj36aSEtlqyZ4m8MUH6Us6GRMMHigRIPD/LOElrZktKiXtgSA87IxXQ", 1149109725)}
      );
      var2.put(
         S.d("FmTc8srDKUMBJwOl6nJgSat2s+s+7A==", -1669261567),
         new String[]{
            S.d(
               "hHRQ3ZKt9HV4uSEyJVvVhIvJg9rRs6EcBZpH4az3IE/1hWkCHtvyKTplFiRr6mR5Go6Yf/u+lkSU+KlOhx6dc4zBZWmqJdkHqZYuLH1uOUlvJ9mXFC5Lrn2NkDpuENtTuC+LbraJx8ah4rxHrc3iEg6cuglIzVtp/lwjhF+2zMhAbD8v",
               1672751800
            ),
            S.d("oYQKz3PxfWBpJ1QvTpQ3fyCw9Mnk4b8sd0Bg9qBjp2KKfK1/Rgi9tu/0dMIa44Y+bZXNm0Km9IDeb8mDWlOnw6aXU/8jbQ==", -1382897606),
            S.d(
               "61k4WazqTMVYXDpliHYT/ZdhftlNAR6VmHErL7SUVQOD60kx7VUfa12cdItSnkeR+qZHWofCkUrC2siYXlzbdBc/uQ+EbmJQnLt8XU5CylrNuHdD2Fa4oZG0a7j7eLsM2OEsEP+BcKylTH0p3As3J+grG1gOvi06Fmzv2Wg3DFYtPtMImNopmaY5NpeJGWW3TDCDrmGkef96tfiMNIj5Z1jBAb1ChMm7rKefN4ML3oNcuiNl5w1Jbs7ovSpjJ02x3AnNrPwI+OAZPqjU0q8XfmLDhBsGDiYzN0TR/T1pEaSXPrmARM7XyUAZ8qyRt+aX18AI2KWxPE8yUEe5zrIca7mYGaDrtkPEiYombBtawzGLQKq7L8zlL73VX8Psgf0kNrdRGNOOY9stZtvNNUtHpShCBTIf+59Li6GtytJ8rXnRszy45tkO3J4y2ogl7fKW4uhw34BIccbIJ4XgEgyvgLfbTJIDDgFaMweIuCFybKC62q252WdQKcSvObIFLsOVYGBD86nmeDP982dJhaFMhiDp1ilqXNdnXK/mxJHwvHnkCalMR/mj4Lo40WmhgWXpgXUP+WcQzE9W/3NnYFqTL8nY94+w97/CK57VEpuKtHT8EPXZPr/OjzqZz41eK9aoDNbVLFe81e6om4xQwgD6RhkrEGXGqg31+ag6UPsnxAfMHtJl//xnx5km5/yPYGvi99Qv/3ZnhMLv0TXMqtB9+An4DaY259kE5IEnfSqRd0GJl5eKiDVekYZdti9zc/rWmS+bo1TOer3EGpcOYXQxDio3N0+DB2luyxxJG36eJzsV3GZsizR83mOwZ3FYIKnyEgCw33JTUl/kFp51fqznOQ9YPNV2EJpCN7kN453yHm4CF95nYt8rWqpiAiTsXrC4esZyad9AKiOV28UXSj+xIUc0dZn8HnXtNpURT+cZYxVmfP5Jc7cZlPZZoA9UQzz1",
               263740717
            ),
            S.d("PHOwF+NGbRf6BiT4hylc0jVlBiFZ0UiQy3BMBcPoEfLR7b6xHTa5VwustBi/cw2ogTWVBOn6qFHrZT8NLlzY3SFXB0a267+qWBw=", 527866800)
         }
      );
      var2.put(
         S.d("kAd7tjKeNNYW9UEdbzdkmNYg0sw=", 1888592313),
         new String[]{
            S.d("NJ6rFEeMqEO8jZhL5NsbVD4PKPG6Yhw0JYq4Y+W07tZUgst6i8V/tA2NvwsStaR7RyWvQxee0ypoDHBq8aCQDAR30yIORm1OLyFnAm+SE53/yxsQAStc3M+u", -129600294)
         }
      );
      var2.put(
         S.d("NcE66fCbC+v6+vKPWOU5ptTBrcN+pVmgmAnrDA==", 2143395867),
         new String[]{
            S.d("/B2s/xxH1EO5mLPD7/T2XXum9t3KX/tSifhH7qVDsF5qaq/JuSO1lQblk4HcX6ab", -90636215),
            S.d("fPRKZ9BUntM/dX/luwsMW+ZtPTyRxihKHECqxsarz36L/Tp7enlYDMfuxUY+6XcA7VYukcLXqCi7lboZCoHNM5kj5ZQU/AmL0zU=", -487520333),
            S.d(
               "EEzP4z2ZhoTISRvrrs18M9nuLPdZueULzq5O/KSOuLf3VVUIfWukKbJWLjmZdUrtV2qIize564UXUWSweGaPtE/qjblcIllECkYC/R+v/JbniRzz5BhoTvLpUhJtuKfDMQsrzVA5",
               939424286
            )
         }
      );
      var2.put(
         S.d("q0gdPRtNODl5rxC95UTwMY6FMJ0=", 955021051),
         new String[]{
            S.d("QfSPs+h6xKC3sMZW0JmTwdmAk3JR5PmKEeyEjPT88GKxq0S0sgCYiI1mrw1JzLzy96XGMWla9p8z/zPqubOxqfYWR4o=", 781777955),
            S.d("YSWfzd6P0tWjnG+UOxv/68TZFVtZ7s0swGAJhlEEuWfCHiiAycvqU/PTJ0Y69zXYy1sehTUguP0i/rpCI7S1gWondHSXrkl/R9FK4b2UnnCpeg==", 740696641),
            S.d("4FSMU+AHo5KUCnHkJNhOyJkSkEquCT0wIBTzs2YVIHy/m02Mo5wOQ8gsmMUhJc/H3iZK/2gkept0aTPZBnfQ/e7D2UZyrHk54szFErIcw4c=", -235224935)
         }
      );
      var2.put(
         S.d("66P3xvtfv0m4jkh3BRmdYVN8WmCBO42y", 612529672),
         new String[]{
            S.d("9MhtmhKuijdDhGUPVH3mu/PK8oPIW+VzE3AzJoTgPBJOwyTJ", 316105205),
            S.d(
               "HpXQoNfqSXzwPbkDQ8w2BQzKl3mUz563aSQjU9PvkD/we7K4PkWkETHgoP043R/3hWOs741fEgLlcsrW+raVlNbELYRAdft4fP94+Lqb+BhFk/C8vsViUvUCquj1PImQGeg3hdE0xY4YomL/h0rVfwaVZU8=",
               1880787902
            )
         }
      );
      var2.put(
         S.d("ug7LwdZf0INoZA==", 687893783),
         new String[]{
            S.d("39+kRVqv/f7ivym6isTU2CJbol5YNrmWkScw7vTrFR8bKSZpDVnLmCDl0y+XBhket7Or94YDCyMmUoNNm5hF73xAuAXAEZ9INqQkXawLskhL04okWJ27pdm68Z51MwBl", -1553396824),
            S.d("yqcP1Nzq1MzAovzI1c+zD+UjsAqsGxYe64huZ6QDOmxe0mmhmzNLEvGnHUwAITn2HKVPvejfqXoGt5AD2bKHvQsf0ch4pFdQEBA=", -1302353200),
            S.d("Ii+9lU19nqCKtqQDXV8OO3UT8wIVlsVLngSqwe2dp/A4Q5lVgWDMPp1ayIQ4Vcknq31Fa4o+EEII3C4MGj/e9+9VG3Q=", -440265426)
         }
      );
      var2.put(S.d("h1bf9/Hf5/o=", -183875926), new String[]{S.d("5Zu5x1hpy1JRW9eBp3DdYB0JZg6/m1kUXCRrXa5SNcM3JR++hOC0ptksn34=", -1355772173)});
      var2.put(
         S.d("DyAnslUCv+I37bWI04hMd7JB9c2sZQ==", 1074510926),
         new String[]{S.d("7geZOI8jOwMt04kevI084OOo0yBCZSGIuq8ryl9enIS8o37FppA+bqzrysY=", 1046012510), S.d("df9cIUXNOt5HYD4KpKPUxBxpIDjJUA==", 1865615874)}
      );
      var2.put(S.d("ibHPC0KPHtt7DDdeuQALaA==", 2099720822), new String[]{S.d("csjasbmfrfLtbuE0CHD8tinayxk7bXv4160Twe56J4/aVKaX6TyvDLDY", 1348558347)});
      var2.put(
         S.d("NzykvL/z", 522495049),
         new String[]{
            S.d("CiZezLxDM0jNyxMUo/3gRUR9jHn2zlwyLQL/ZBAHCw3ANCQLOuTOGeP278FKu0RVcWarkhPzo1sIlrqTXmwTiOc6ZyJ2L92/KNjzTrLFFHkuPDE8xCTjbWwipcXptw==", -1348395518)
         }
      );
      var2.put(
         S.d("/ioZVSR3FMKbA1dUI6jN4LXrg6qkUN6jEGyi7Q==", 811720499),
         new String[]{S.d("JkRWNSqRWLt0FabRa0oCaS36M17QulSN5JgU/o8TawaapM3UQB8iMXOxkTf0EtUVcdD+PTjYCHdff3P4PKlXhG5GcwK/pTQZtgM=", -70446508)}
      );
      var2.put(
         S.d("pMl30JQ4QH7+tnNrnByB2g==", 1898223036),
         new String[]{
            S.d("9id2w4LlovUUsYRhlwDNd2e8uIXcXnrc+oyj+Tp8EhB880ST", -140477041),
            S.d(
               "OQWHjVTs2iGM4zC0BPqR+nkEmI1pTJDvWBcGmvdrrunB76MyMI1PnMVe2pJVL2TE1Ic+bdzhuMiBnEwHWGD1fQDxa6O+DUU7y1QNPfNHNk1SBFmKQA4DMoFihdzhkCSy9Sbj27ng91dNLE8SamtCxvFe",
               1984510956
            ),
            S.d(
               "1EA223FzzgmQb2iuKBFHjUYt1nrrDuEtmN7fdJP3v2y9LoMZPejvdouIque6CJdJnAOBfwFlcUJWXm7tZ5kqy8KcDmsgJ8hXKiTaBi5KHMb7WeaP4dvQtC6l5AURhNI+PYfz7HdwHLfuCQ==",
               -437959138
            ),
            S.d("Mf+rHtKlbNBXxb7bou6zPQQHpiW70vIlKcTN4a3Bv1OQo18TRQmLwREz8EnNxaM+oAloZGeMLY0QFD8m3OG3ICzBexlBTHsHuTCr7TZFEa91vf8Hbag=", -1565385155)
         }
      );

      for (Tab var4 : var0) {
         for (Tab.Module var6 : var4.modules) {
            if (S.d("Ru/oHJIptZh+m6uQhAC74+/h", -678368598).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.listFontProp(), null));
            } else if (S.d("4h5LXb2LxsgPXFwNFYa8OXqkh1j3f/5bpJo=", 492397728).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.noticeFontProp(), null));
            }

            String[] var7 = (String[])var2.get(var6.name);
            if (var7 != null) {
               var6.regroup(var7);
            }

            for (Tab.Section var9 : var6.sections) {
               for (Setting var11 : var9.settings) {
                  if ((!S.d("1Bwhd/Ylng03ZuOER5d+xkCN", 1369181242).equals(var6.name) || !var11.label.equals(var1.listFontProp().getName()))
                     && (!S.d("lVitkg3Nwjv5TA6Ajwa8PSLyHqAnJXBNY0g=", -1697759447).equals(var6.name) || !var11.label.equals(var1.noticeFontProp().getName()))) {
                     String var12 = SHORT_LABELS.get(var11.label);
                     if (var12 != null) {
                        var11.label = var12;
                     } else if (var11.label.endsWith(S.d("ZJk0pIvfc523ror3VoXPew==", 598152789))) {
                        var11.label = var11.label.substring(0, var11.label.length() - S.d("NNAv5xGWBOn9GseM5xv1Gw==", 1173673925).length());
                     }

                     var11.label = sentenceCase(var11.label);
                     var11.label = withoutPrefix(withoutPrefix(var11.label, var6.name), var9.title);
                  } else {
                     var11.label = S.d("K+x3eoHHejw=", 740015808);
                  }
               }
            }
         }
      }
   }

   private static String sentenceCase(String var0) {
      String[] var1 = var0.split(S.d("u10=", 452341532));

      for (int var2 = 1; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.length() > 1
            && Character.isUpperCase(var3.charAt(0))
            && !PROPER.contains(var3)
            && var3.substring(1).equals(var3.substring(1).toLowerCase(Locale.ROOT))) {
            var1[var2] = var3.toLowerCase(Locale.ROOT);
         }
      }

      return String.join(S.d("dcA=", -1048187840), var1);
   }

   private static String withoutPrefix(String var0, String var1) {
      if (var1 != null && var0.length() > var1.length() + 1 && var0.regionMatches(true, 0, var1 + S.d("FOY=", -1163570408), 0, var1.length() + 1)) {
         String var2 = var0.substring(var1.length() + 1);
         return Character.toUpperCase(var2.charAt(0)) + var2.substring(1);
      } else {
         return var0;
      }
   }

   static List<Tab.Module> switchableModules() {
      if (switchable == null) {
         if (tabs == null) {
            tabs = build();
         }

         ArrayList var0 = new ArrayList();

         for (Tab var2 : tabs) {
            if (!S.d("rX7mzkZkOZoPHFqv", 1714874852).equals(var2.title) && !var2.aggregate) {
               for (Tab.Module var4 : var2.modules) {
                  if (var4.getter != null && !var4.config) {
                     var0.add(var4);
                  }
               }
            }
         }

         switchable = var0;
      }

      return switchable;
   }

   private static Configuration cfg() {
      return Snowy.instance.getConfiguration();
   }

   private static void loadFavorites() {
      if (!favLoaded) {
         favLoaded = true;
         favListProp = cfg()
            .get(
               S.d("FoYJwsTIrWMnftWALFQ3mlt4", 1427883924),
               S.d("0yJ12w4TDH7BtOfw0HU=", -1406663314),
               "",
               S.d("XfQtCMitBUwrY+Gl3vilJad6JogIDmUaSfuJow+KksWn4rxYXMRNL7GaCp6faEtUag4UtXXFyYpY7GW9AglTCEO/+lekB/kDRNRzRZD8zF+5xy5a", -338509246)
            );
         favorites.clear();

         for (String var3 : favListProp.getString().split(S.d("jiQs9g==", -1964218703))) {
            if (!var3.trim().isEmpty()) {
               favorites.add(var3.trim());
            }
         }
      }
   }

   static boolean isFavorite(String var0) {
      loadFavorites();
      return favorites.contains(var0);
   }

   static void toggleFavorite(String var0) {
      loadFavorites();
      if (!favorites.remove(var0)) {
         favorites.add(var0);
      }

      StringBuilder var1 = new StringBuilder();

      for (String var3 : favorites) {
         if (var1.length() > 0) {
            var1.append('|');
         }

         var1.append(var3);
      }

      favListProp.set(var1.toString());
      resort();
      save();
   }

   static void resort() {
      if (tabs != null) {
         for (Tab var1 : tabs) {
            if (var1 != favoritesTab) {
               sortModules(var1.modules);
            }
         }

         refreshFavorites();
      }
   }

   private static void sortModules(List<Tab.Module> var0) {
      Collections.sort(var0, new Comparator<Tab.Module>() {
         public int compare(Tab.Module var1, Tab.Module var2) {
            boolean var3 = ClickGui.isFavorite(var1.name);
            boolean var4 = ClickGui.isFavorite(var2.name);
            if (var3 != var4) {
               return var3 ? -1 : 1;
            } else {
               boolean var5 = S.d("ancXd24uv9hOW5cElvi65cI549Zqz0l7KPo6vg==", 1503994672).equals(var1.name);
               boolean var6 = S.d("J268oZUys87Ph+lP4S1WCHISCCgJkLru40uAnQ==", -887514073).equals(var2.name);
               if (var5 != var6) {
                  return var5 ? -1 : 1;
               } else {
                  return var1.name.compareToIgnoreCase(var2.name);
               }
            }
         }
      });
   }

   private static void refreshFavorites() {
      refreshFavorites(tabs);
   }

   private static void refreshFavorites(List<Tab> var0) {
      if (favoritesTab != null && var0 != null) {
         ArrayList var1 = new ArrayList();

         for (Tab var3 : var0) {
            if (var3 != favoritesTab) {
               for (Tab.Module var5 : var3.modules) {
                  if (!var5.config && isFavorite(var5.name)) {
                     var1.add(var5);
                  }
               }
            }
         }

         Collections.sort(var1, new Comparator<Tab.Module>() {
            public int compare(Tab.Module var1, Tab.Module var2) {
               return var1.name.compareToIgnoreCase(var2.name);
            }
         });
         favoritesTab.modules.clear();
         favoritesTab.modules.addAll(var1);
      }
   }

   private static void addCategory(Tab.Section var0, ConfigCategory var1, boolean var2, Runnable var3, String... var4) {
      label24:
      for (Property var6 : var1.getOrderedValues()) {
         for (String var10 : var4) {
            if (var10.equals(var6.getName())) {
               continue label24;
            }
         }

         addProperty(var0, var6, var2, var3);
      }
   }

   private static void addProperty(Tab.Section var0, Property var1, boolean var2, Runnable var3) {
      if (var1 != null && !var1.isList()) {
         if (var1.getType() == Property.Type.BOOLEAN) {
            var0.settings.add(Setting.Toggle.of(var1, var3));
         } else if (Setting.Slider.supports(var1)) {
            var0.settings.add(new Setting.Slider(var1, var3));
         } else if (Setting.Mode.supports(var1)) {
            var0.settings.add(new Setting.Mode(var1, var3));
         } else if (Setting.Text.supports(var1)) {
            var0.settings.add(new Setting.Text(var1, var2, var3));
         }
      }
   }

   public void drawScreen(int var1, int var2, float var3) {
      this.fontRendererObj = guiConfig().guiFont();
      this.layout();
      Tab var4 = this.current();
      var4.scroll = Math.max(0, Math.min(var4.scroll, this.maxScroll(var4)));
      Theme.apply(guiConfig());
      drawRect(0, 0, this.width, this.height, Theme.SCREEN_TINT);
      if (guiConfig().snow()) {
         SNOWFALL.draw(this.fontRendererObj, this.width, this.height);
      }

      int var5 = this.ui(var1);
      int var6 = this.ui(var2);
      GlStateManager.pushMatrix();
      GlStateManager.scale(this.uiScale, this.uiScale, 1.0F);
      Theme.span(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH);
      Gradient.frame(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, 1.0F, Theme.stops(), 255);
      drawRect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.WINDOW);
      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 28);
      this.drawTitle();
      this.drawTabBar(var5, var6);
      boolean var7 = this.inPage(var5, var6);
      ScaledResolution var8 = new ScaledResolution(this.mc);
      this.scissorPx = var8.getScaleFactor() * this.uiScale;
      GL11.glEnable(3089);
      this.scissor(this.pageX, this.pageY, this.pageW + 6, this.pageH);
      var4.draw(this.fontRendererObj, this.pageX, this.pageY - var4.scroll, this.pageW, var5, var6, var7, this.pageClipper);
      GL11.glDisable(3089);
      this.drawScrollbar(var4);
      this.drawOverlayPreview(var4);
      String var9 = null;
      if (var7) {
         Tab.Hit var10 = var4.hitTest(this.fontRendererObj, var5, var6, this.pageX, this.pageY - var4.scroll, this.pageW);
         if (var10 != null) {
            if (var10.onBind) {
               var9 = var10.module.bind.tooltip();
            } else if (var10.onListed) {
               var9 = var10.module.listed.getBoolean()
                  ? S.d(
                     "dqXGRhzkeXhFuReHpfa/I7PLIY01KGzA3iEwVpEj8IvgZbJOtP+hr/UnMJJIOAjr8AFCZ+fMvv0O/PXcCTOP3nF2Qe6Ns15IT/R83w9vz5vRqXZKBRDbciZko+Q/RMmJ8enfK0XxPOH6Sa+W",
                     637839576
                  )
                  : S.d("DQMNHfrRbRLqlQ+7iu64amn5mpqYVrcZn7IrrgQL6R8snJikMAsbbEhPzQ9IiN0gFfePZV0cG0j//MMVsTd2UT75JVzZBMV2A0O8RG64KC+K2w==", 1801411702);
            } else {
               var9 = var10.module != null ? var10.module.description : (var10.setting != null ? var10.setting.description : null);
            }
         }
      }

      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 20);
      if (var9 != null && !var9.isEmpty()) {
         this.drawTooltip(var9, var5, var6);
      }

      GlStateManager.popMatrix();
      super.drawScreen(var1, var2, var3);
   }

   private void drawOverlayPreview(Tab var1) {
      if (var1 == overlayTab && overlayModule != null && overlayModule.expanded && overlayAppearance.open) {
         GlStateManager.pushMatrix();
         GlStateManager.scale(1.0F / this.uiScale, 1.0F / this.uiScale, 1.0F);
         Recovered_3p.renderPreview(Snowy.instance.getOverlayManager().getConfig());
         GlStateManager.popMatrix();
      }
   }

   private int[] tabEdges() {
      int[] var1 = new int[tabs.size() + 1];
      int var2 = this.winX + 8;

      for (int var3 = 0; var3 < tabs.size(); var3++) {
         var1[var3] = var2;
         var2 += this.fontRendererObj.getStringWidth(tabs.get(var3).title) + 24 + 2;
      }

      var1[tabs.size()] = var2;
      return var1;
   }

   private void drawTabBar(int var1, int var2) {
      int var3 = this.winY;
      drawRect(this.winX, var3, this.winX + this.winW, var3 + 22, Theme.TAB_BAR);
      int[] var4 = this.tabEdges();

      for (int var5 = 0; var5 < tabs.size(); var5++) {
         int var6 = var4[var5];
         int var7 = var4[var5 + 1] - 2;
         int var8 = var3 + 4;
         boolean var9 = var5 == selected;
         boolean var10 = !var9 && Setting.inside(var1, var2, var6, var8, var7 - var6, 18);
         int var11 = var9 ? Theme.WINDOW : (var10 ? Theme.TAB_HOVER : Theme.TAB);
         drawRect(var6 + 2, var8, var7 - 2, var8 + 1, var11);
         drawRect(var6 + 1, var8 + 1, var7 - 1, var8 + 2, var11);
         drawRect(var6, var8 + 2, var7, var3 + 22, var11);
         if (var9) {
            Theme.fill(var6 + 2, var8, var7 - 2, var8 + 1);
         }

         String var12 = tabs.get(var5).title;
         int var13 = var6 + (var7 - var6 - this.fontRendererObj.getStringWidth(var12)) / 2;
         this.fontRendererObj.drawStringWithShadow(var12, var13, var8 + 6, var9 ? Theme.TEXT : Theme.TEXT_DIM);
      }

      int var14 = this.winX + this.winW - 16;
      boolean var15 = Setting.inside(var1, var2, var14 - 2, var3 + 4, 14, 14);
      this.fontRendererObj.drawStringWithShadow(S.d("gVE=", 111563004), var14 + 2, var3 + 7, var15 ? Theme.TEXT : Theme.TEXT_DIM);
   }

   private void drawTitle() {
      String var1 = S.d("AYRKaQ==", -1719057040);
      int var2 = this.fontRendererObj.getStringWidth(var1);
      int var3 = this.fontRendererObj.getStringWidth(S.d("yUriuz6THaM=", 1797077014));
      GlStateManager.pushMatrix();
      GlStateManager.translate(this.winX + 1, this.winY - 15, 0.0F);
      GlStateManager.scale(1.5F, 1.5F, 1.0F);
      this.fontRendererObj.drawStringWithShadow(var1, 0.0F, 0.0F, Theme.ACCENT);
      this.fontRendererObj.drawStringWithShadow(S.d("E5UyHApiaYg=", -2048356156), var2, 0.0F, Theme.TITLE);
      this.fontRendererObj.drawStringWithShadow(S.d("K+wnjCwj", -1350117628), var2 + var3, 0.0F, Theme.ACCENT);
      GlStateManager.popMatrix();
      int var4 = Math.round((var2 + var3 + this.fontRendererObj.getStringWidth(S.d("Ts9Ov9az", 1049923589))) * 1.5F);
      this.fontRendererObj
         .drawStringWithShadow(
            S.d("iO0H5eF3ZA/ag1wzDIzopQ==", 1811602379),
            this.winX + 1 + var4 + 4,
            this.winY - 15 + Math.round(this.fontRendererObj.FONT_HEIGHT * 1.5F) - this.fontRendererObj.FONT_HEIGHT,
            Theme.TEXT_DIM
         );
   }

   private void drawScrollbar(Tab var1) {
      int var2 = this.maxScroll(var1);
      if (var2 > 0) {
         int var3 = this.pageX + this.pageW + 3;
         drawRect(var3, this.pageY, var3 + 2, this.pageY + this.pageH, Theme.OFF);
         int var4 = Math.max(16, this.pageH * this.pageH / (this.pageH + var2));
         int var5 = this.pageY + (this.pageH - var4) * var1.scroll / var2;
         Theme.fill(var3, var5, var3 + 2, var5 + var4);
      }
   }

   private void drawTooltip(String var1, int var2, int var3) {
      List var4 = this.fontRendererObj.listFormattedStringToWidth(var1, 220);
      int var5 = 0;

      for (String var7 : (List<String>)var4) {
         var5 = Math.max(var5, this.fontRendererObj.getStringWidth(var7));
      }

      int var10 = var4.size() * 10;
      int var11 = var2 + 12;
      int var8 = var3 + 8;
      if (var11 + var5 + 6 > this.uiW) {
         var11 = var2 - var5 - 12;
      }

      if (var8 + var10 + 6 > this.uiH) {
         var8 = this.uiH - var10 - 6;
      }

      Gui.drawRect(var11 - 3, var8 - 3, var11 + var5 + 3, var8 + var10 + 1, Theme.TOOLTIP_BG);
      Theme.fill(var11 - 3, var8 - 3, var11 + var5 + 3, var8 - 2);

      for (int var9 = 0; var9 < var4.size(); var9++) {
         this.fontRendererObj.drawStringWithShadow((String)var4.get(var9), var11, var8 + var9 * 10, Theme.TEXT);
      }
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      for (Tab var5 : tabs) {
         for (Setting var7 : var5.allSettings()) {
            if (var7 instanceof Setting.Bind && ((Setting.Bind)var7).mousePressed(var3)) {
               return;
            }
         }
      }

      if (var3 >= 2 && Snowy.instance.getBinds().clickGui().getInt() == var3 - 100) {
         this.mc.displayGuiScreen(null);
      } else {
         for (Tab var10 : tabs) {
            for (Setting var15 : var10.allSettings()) {
               var15.unfocus();
            }
         }

         this.layout();
         int var9 = this.ui(var1);
         int var11 = this.ui(var2);
         if (Setting.inside(var9, var11, this.winX, this.winY, this.winW, 22)) {
            if (var3 == 0 && Setting.inside(var9, var11, this.winX + this.winW - 18, this.winY + 4, 14, 14)) {
               this.mc.displayGuiScreen(null);
            } else {
               int[] var14 = this.tabEdges();

               for (int var17 = 0; var17 < tabs.size(); var17++) {
                  if (var9 >= var14[var17] && var9 < var14[var17 + 1] - 2 && var11 >= this.winY + 4) {
                     selected = var17;
                     break;
                  }
               }
            }
         } else if (this.inPage(var9, var11)) {
            Tab var13 = this.current();
            Tab.Hit var16 = var13.hitTest(this.fontRendererObj, var9, var11, this.pageX, this.pageY - var13.scroll, this.pageW);
            if (var16 != null) {
               if (var16.module != null) {
                  if (var16.onBind) {
                     var16.module.bind.mouseClicked(0, 0, 0, var9, var11, var3);
                  } else if (var16.onListed && var3 == 0) {
                     var16.module.listed.set(!var16.module.listed.getBoolean());
                     markDirty();
                  } else if (var16.onSwitch && var3 == 0) {
                     var16.module.setter.set(!var16.module.getter.get());
                     markDirty();
                     save();
                  } else if ((var3 == 0 || var3 == 1) && var16.module.hasSettings()) {
                     var16.module.expanded = !var16.module.expanded;
                  }
               } else if (var16.section != null) {
                  var16.section.open = !var16.section.open;
               } else if (var16.setting != null && var16.setting.mouseClicked(var16.rowX, var16.rowY, var16.rowW, var9, var11, var3)) {
                  this.active = var16.setting;
                  this.activeX = var16.rowX;
                  this.activeW = var16.rowW;
                  this.dragScale = this.uiScale;
               }
            }
         }
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      if (this.active != null) {
         this.active.mouseDragged(this.activeX, this.activeW, (int)(var1 / this.dragScale));
      }
   }

   protected void mouseReleased(int var1, int var2, int var3) {
      this.releaseDrag();
      save();
      super.mouseReleased(var1, var2, var3);
   }

   private void releaseDrag() {
      if (this.active != null) {
         this.active.mouseReleased();
         this.active = null;
      }
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         Tab var2 = this.current();
         var2.scroll += var1 > 0 ? -24 : 24;
         var2.scroll = Math.max(0, Math.min(var2.scroll, this.maxScroll(var2)));
      }
   }

   protected void keyTyped(char var1, int var2) throws IOException {
      for (Setting var4 : this.current().allSettings()) {
         if (var4.isFocused() && var4.keyTyped(var1, var2)) {
            return;
         }
      }

      int var5 = Snowy.instance.getBinds().clickGui().getInt();
      if (var2 != 0 && var2 == var5) {
         Binds.swallowNextGuiKey();
         this.mc.displayGuiScreen(null);
      } else {
         super.keyTyped(var1, var2);
      }
   }

   private static void save() {
      if (dirty) {
         dirty = false;
         Snowy.instance.getConfiguration().save();
      }
   }

   private static Setting.BoolGetter velocityMode(final v var0, final String var1) {
      return new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var1.equals(var0.modeProp().getString());
         }
      };
   }

   static {
      String[][] var0 = new String[][]{
         {S.d("W8yXSZuzsIu51qRFKLBa6Zt6oAS+4ZUYIo/HKxHv2M+fDx1lua71vjtRQVyBrw==", -591061614), S.d("54wc6b1xOBSinGR2IiACpuVTtbNvEAd6", 840025008)},
         {S.d("lRYIBO8Nl/p33dc3ygWfxY3B+sJ69ot/RH2HPdjB7ARlSvcoPk5BXO+j", 1826727338), S.d("/flb7TFRmpklbb/9aDWpIcWlUTYaEv6NKXHBUA==", 228268647)},
         {S.d("OlkNz4NMKBw0JRQVWH81rZK/0z09yhOvw6LZuKWqP+WVrXhiKqU=", -1445806654), S.d("yduufo6Bd/jBg2tBv5QOtaTeEuIsIhMXT+B5yA==", -894363853)},
         {S.d("5pIoA9hgQ1aME6GyrGYg35ayx/LytwnAVOygUt69CIuUwDJ0HDsKv09oTFzK2Z/RaeU=", 856585436), S.d("AozwgHiQ8Cd53rctjUgTSYK1IDkp/Wt1", 639860528)},
         {
               S.d("E6rpLAwwaxDHpenwWIAtrNFpLPbn3ylcDR7NwZlQGLOW/kxRzI6haBKRbHH89RJ8V0rRWhVo+Pw3ghHbZpHxT6KGz0E=", 1247066349),
               S.d("+kEhwWskDx31nfk+jnOWrPw3xzzmNg==", -1530844130)
         },
         {S.d("3Y0FZLx4UQJCq0dXnKJgQqV3aZUnWhL+3QRDVthk15s+9b2Z", 576118934), S.d("7zSxUPuwsXexjkUXhmfZIA==", -1782552219)},
         {S.d("Vbjt1H2PGyoznOnvygqDEZbWSNuaQkstGdMRtDSofcC2jb+O", 823946683), S.d("UpRrtE48tb6W7go8WcHeg42QLun5Y+CPsr2QCQ==", -1081404118)},
         {S.d("kph08vQUWFDWKtzG3nvpZvTh00rrmgPF4kPK/+jpsnhOpQ==", 639419585), S.d("Lqn0BqS1YsP68EqH5LTohog9TfbQpdcR/Cw=", -226547289)},
         {S.d("dyH6BKoNTtgWUGS2/6XZWhQXRHeTD5PIGC9oL2W1GPV1a6Ie/BZXjE6RG2Kx7937", -654332556), S.d("P6Edzzw9C7s/9IpEuRs1NHGhbdx76xut", 1163957044)},
         {S.d("tXFyVAa6rUfq2y+TX8QxgDZbKR8h0smx9USIvcdL5TZGXGRQxXte+ZHP", -41464342), S.d("M580ZFIgguRCObHmcVqib7DrjnOYZw==", 1809977748)},
         {S.d("uffBLp9NA0AKEVLvDlN4NcrCA8O6VOipnJEREWdogarjyQ==", 1411431639), S.d("D9dDlQckrkOiTWETM0YwgBXaGF0=", -646781048)},
         {S.d("ISqHvgb6a1LyHWwdVd2ENcO2Mp2seHpgvFD3ybOHV1yOBfFEfrj9ALZCJ8Y=", 798201909), S.d("gfR+F+qiOlS0tg4jDXkGz1VCQyrbzLRI", -978101835)},
         {S.d("eE1zoX2euJ5+w8oCDPudOpNSU3+aDE3Cr2/08O2SYgcuPzT8", 947195434), S.d("iNX/yGN8V6b/cnBLBbfrdz+SZxE=", 986580577)},
         {S.d("cBKOUjCrZbEhy6qzt7S9b3VdmKR8XvlbKVlXPyZyvj3WS0Ho", 689686929), S.d("LNb2bOGq0uDssCpYv5AL5e7g4ok20EoEkIMxKA==", -1031405159)},
         {S.d("Lp4/Chpia26xzRPx+oh7X6QeKmn+MCyUbxXvyADAScivqWylem1Z6A4D41w=", -1691023214), S.d("sqTfxbMEsDZ/8aSJQjdP0ArCaGx8VA==", 1500900784)},
         {S.d("GOW3+nj9t4euuU6qtyKUW2lwKxgQWkmKc9SLIaKYGgqBIDGc", -1963386068), S.d("L59bD7zObbTHZNmTFVM=", 1268911681)},
         {S.d("Z8rGmf+9ROxsROaNrDzdFkG/BPbvFGy8V504TyZVwn8=", -1934593884), S.d("G4Av0yLunPyvrg==", -1506008036)},
         {S.d("CeiUY/YRLBpgnslrMhD4zsOhoViHNHunjGr5wvy0TjENk7N7+Idc9hn72Ks=", -2017950167), S.d("eslovrbanxbs2I4PSDPjI8kDy3vAm7oSc6k1TM00gsM=", -133444930)},
         {S.d("ps6b275vp5g6yiXOR7hpMbrw2W9wZGlK+afU8UPOHJsY0g==", -374847941), S.d("I/+NCLAifRvjdvlrl0Q=", 1254073418)},
         {S.d("WpQawy+dIm0Kgy7KXoH5SxF/+TLQ/kitd13veYbBCM0yHw==", -2086598768), S.d("OQnFHnYkVPLVqb/miCtinLGnYci5XQ==", 220983065)},
         {S.d("HPSRwIHU82rrJN9pifn53cUUkdAmKqsAhKRjkxSwkIp6Dva2", 1208494987), S.d("JFRYJezX8J59mSYGvk7nEwV/WA5vF3mJ", -446056355)},
         {S.d("KRbxoz/cwMLfdiDHjA7LAT3lxWU8QUrLK5bSgah7HBH9HQV8rMdbCQ==", 574992262), S.d("QryLy2sDepUy/pUzZlxac8p94XyIbN22Haab9x/m", -1684483726)},
         {S.d("GSnHnYFEwcc7P9QWRp3dFyCDz9ds/2eG54tB0vIQUvY7hPYCFzyv7A==", 2145823094), S.d("uHnL0ZziX0fswtdBHtqI0aCroAY2qpSP", -245462592)},
         {S.d("C5KIpeyPg9oNOSKUMct1YoiklwnlAiZVg3vAW0q9KxZAV3Xg", 701296573), S.d("I7V3UcR0KuklqXsO", 1071580523)},
         {S.d("SbsAK4rfElZjoYg5rcJpywaGGbcjWkHPCMDzEQew", -1470831330), S.d("3WG9wWR2", -998217438)},
         {S.d("9WpoTuPvAs3wH4DWUgj0Hy9ccZ+v/Os1DgMtkPqKYXbNwg==", 2025446701), S.d("SQLa+ZJvXpgNMG8a32GP2uJYpdpFvZHS", 1143606726)},
         {S.d("ulXz1gV95QZHvRJsLXeUM9MwIah1XWDjIKbFNjEII0l/cmcCeOw=", -151283014), S.d("FA1f6aLjz2FW3aH/NFYuScf9bb0ULQcsxasVJg==", -502197566)},
         {S.d("yY+yc30aCYFZPJ80HtD86oWn4H/x528kY8RFEQXyxS8DXCadTUI=", -23373565), S.d("vUYp/+3X15Td7vhnj4l1W4agXP4=", 982778956)},
         {S.d("41TyemaawPQJoStEhCTxUru0bZqtoWwpRaRYVYTNM5drrw==", -2096336467), S.d("urzNROO2SOwMspqis5E5IoeBS6K34A==", -1486064916)},
         {S.d("9xzyq2vnjze5ZgSZ40mldMg7msLbgU6y3NRsXZMyAxKbHWqw", -1244637991), S.d("T+XHqNya7dC9+aYr5g8pXNi/vic=", -1561502736)},
         {S.d("1VkXiF/mD79BSiD5li1GZo+Wf+CyIr0MjYFKqg4DzJZz2Q==", -2064908844), S.d("2ueQvjg59MBgmlQ1/w5hbmXO", 906800834)},
         {S.d("moHP4m7Epc64nPWjL5+pbZzfOxRkiTi5JfOQvXset8feItW5Hju2XH+BiYvEErBsuyQ=", -204495320), S.d("d2CMetNOq73hu82RQviQAE/jQm42d9JIpKlEfg==", 675029300)},
         {S.d("GyOd+Ne+5fM6LhaTY7Zc32QwzpYv5Q==", -311819745), S.d("3TnI7VrOfCk1b37CxP58E2Ie6QQ=", 448755007)},
         {S.d("9dEJyr7AWo+BHTLqni20TnJOaKr/O15SzcxarcR8t/E7C8XAU8HMPqXJJS255w==", -1454039814), S.d("95NsIu2aXMtKwDp48PPeiKMaiVkHm/P1AtZ9sw==", 2084854988)},
         {S.d("jKo2bzUTQiqQWw9pTsE9g4s72Ju7641W6tksXf6Opl3rBjVw", -1901934493), S.d("XPeAf+xByfg3OyN4t2d5IH7g", -101655431)},
         {S.d("gwFYtFoTv5OlmXGA2SdBcIZnySQ3E8qhd3rEew==", -205729309), S.d("hY3SZLI/nlY=", -1201570688)},
         {S.d("afbGmHSpnEBKGsRA5Sec4g6SmUvQOjFoS1eM9KuhRS0=", 385720941), S.d("oOkPRubx8OJ40HgbusvAezds", 1819299621)},
         {S.d("ne7azUq8/ray8ByuIIUiZMaQLXQHyBQm9R5l6F0NUbi2odYvkuc=", 2012274481), S.d("DKK58BXBv8cQQ5ldKRW5/zvTWv3eGytR", 2098390614)},
         {S.d("Sn4Tcwqoo6q1fiayhWQuj3vcf4hYdh7KEB0=", -1452677031), S.d("R+ffqfvLQfslxu7/", -346534304)},
         {S.d("NuiU+MUaMST6UMSC3QUlbzsYZxLgiA==", -1529022110), S.d("pTZVYGFOqy4=", 991697391)},
         {S.d("lKmZ2ozWl8qPL/aHAkMn0+XSbiMigDE2H3bkFSs/sOg=", 1581058085), S.d("NY+FoKujL32MnRg6cTo5x6tU", -452326484)}
      };

      for (String[] var4 : var0) {
         SHORT_LABELS.put(var4[0], var4[1]);
      }

      PROPER = new HashSet<>(
         Arrays.asList(
            S.d("tAi472KpZ6inqA==", 580819670),
            S.d("7ybH6iE4B/0eKh+rljk=", 876282929),
            S.d("+uATlHKX/4v/+w==", -1289127296),
            S.d("i03gnPi+", -725999816),
            S.d("g06NuKzaVr9EuZu9", 1138734789),
            S.d("6kv/9UeWVLe72Q==", -864196314),
            S.d("/eJPrCCsEH3UQmDq", 1072673000),
            S.d("mttVVnHe7VLJBUvPAko=", -98836893),
            S.d("lrgny+AEDYZJjzyz", 1664427890),
            S.d("Tel+35RW7g/+qOFt", -764901341),
            S.d("XyWwWZuX", -1780002573),
            S.d("iPcEd2digP8=", 1535972995)
         )
      );
   }

   private static final class ConfigRow extends Setting {
      private static final int KEY_W = 46;
      private final Profiles profiles;
      private final String config;
      private final Property keyProp;
      private boolean renaming;
      private boolean listening;
      private String buffer = "";

      ConfigRow(Profiles var1, String var2) {
         super(var2, "", null);
         this.profiles = var1;
         this.config = var2;
         this.keyProp = var1.keyProp(var2);
      }

      @Override
      int modernHeight() {
         return 24;
      }

      @Override
      int modernHeight(int var1) {
         return var1 < 260 ? 44 : this.modernHeight();
      }

      @Override
      int height() {
         return this.modernHeight();
      }

      @Override
      void draw(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawModern(var1, var2, var3, var4, var5, var6);
      }

      private int[] layout(int var1, int var2, int var3) {
         int var4 = var1 + var3 - 86;
         if (var3 < 260) {
            return new int[]{22, var1 + var3, var1 + 22, var4, var2 + 22 + 2};
         }

         int var5 = var4 - 8 - 46;
         return new int[]{this.modernHeight(), var5 - 6, var5, var4, var2 + (this.modernHeight() - 17) / 2};
      }

      @Override
      void drawModern(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         int[] var7 = this.layout(var2, var3, var4);
         int var8 = var7[0];
         int var9 = var7[2];
         int var10 = var7[3];
         int var11 = var7[4];
         boolean var12 = this.profiles.isDefault(this.config);
         boolean var13 = inside(var5, var6, var2, var3, 18, var8);
         if (var13) {
            hoverHint = var12
               ? S.d("AUQlUXnjwRabaYOlTOU4mRdotxJkZyjnEwbQWiryBHjMgMuLO6kR+jMROHAW+raR5lKpnAcv5dckdA94oiJcSK17T7taKq5tlLE=", -217800045)
               : S.d("+a2aZIEYLWCODVQUxFPkPdCZjlXaFIuHUAuC/7o68Tu4QwKmQc9Ivo6nd50gWPOcxuNjkvlnE60=", -1573390435);
         }

         Draw.icon(S.d("vQz/PyTPSOJvVQ==", -1316817250), var2 + 2, var3 + var8 / 2.0F - 6.0F, 12.0F, var12 ? Theme.ACCENT : (var13 ? Theme.TEXT : 1728053247));
         int var14 = var2 + 22;
         int var15 = Math.max(24, var7[1] - var14);
         if (this.renaming) {
            modernField(var14, var3 + (var8 - 18) / 2, var15, 18.0F, true, false);
            String var16 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("chw=", -2143528420) : S.d("umk=", 866826402));
            var1.drawStringWithShadow(fit(var1, var16, var15 - 12), var14 + 6, var3 + (var8 - 18) / 2 + 4, Theme.TEXT);
         } else {
            modernLabel(var1, this.config, var14, var3 + (var8 - 22) / 2, Math.max(20, var15 - 2), Theme.TEXT);
         }

         boolean var18 = inside(var5, var6, var9, var11, 46, 17);
         if (var18) {
            hoverHint = S.d(
               "jSWmC13eKjJiSJjgE6atFgpbtcjOrDcYvZ2E4Ne2CS/2lyFosKb+6Oe11iyPmVskV4LyvkYSGUPn4YqSIV3uonofcDKXZ5L9j0HPGy/PfBF3ePqfsPw5xVZMraakmU12ug88XzHz9pxsqnV0lCfGKjzi",
               -1069729956
            );
         }

         modernField(var9, var11, 46.0F, 17.0F, this.listening, var18);
         String var17 = this.listening ? S.d("SbKoZB0j", 1056742879) : Setting.Bind.keyName(this.keyProp.getInt(0));
         if (var17.length() > 6) {
            var17 = var17.substring(0, 6);
         }

         var1.drawStringWithShadow(
            var17,
            var9 + (46 - var1.getStringWidth(var17)) / 2.0F,
            var11 + 4.5F,
            this.listening ? Theme.ACCENT_TEXT : (this.keyProp.getInt(0) == 0 ? 1728053247 : Theme.TEXT)
         );
         if (ClickGui.iconButton(S.d("ey8Wd6UPwEg=", 1843436514), var10, var11, var5, var6, -922746881)) {
            hoverHint = S.d("euU/offtSso=", 383153200);
         }

         if (ClickGui.iconButton(S.d("jfqG3UInsPM=", 7013323), var10 + 23, var11, var5, var6, -922746881)) {
            hoverHint = S.d("1579OChjc9TFWXfcFcH2z5u6vPHxd9BBEk86EDBYxVEnpIUDNS1XZWRtahOCfu7lWKRCajvGF64RjhEd", -97734866);
         }

         if (ClickGui.iconButton(S.d("HbmiMxithAqJLDoH", -78895139), var10 + 46, var11, var5, var6, -922746881)) {
            hoverHint = S.d("N3OZUMlwMGWXbQDD", -2059101384);
         }

         if (ClickGui.iconButton(S.d("g20+qyYdwci5PjNW", 953009360), var10 + 69, var11, var5, var6, -43691)) {
            hoverHint = S.d("q+3wDmRWYL0AJfgo", -1450330351);
         }
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.clickModern(var1, var2, var3, var4, var5, var6);
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0 && var6 != 1) {
            return false;
         }

         int[] var7 = this.layout(var1, var2, var3);
         int var8 = var7[0];
         int var9 = var7[2];
         int var10 = var7[3];
         int var11 = var7[4];
         if (this.renaming) {
            return inside(var4, var5, var1 + 22, var2 + (var8 - 18) / 2, Math.max(24, var7[1] - (var1 + 22)), 18);
         }

         if (inside(var4, var5, var1, var2, 18, var8)) {
            this.profiles.setDefault(this.config, !this.profiles.isDefault(this.config));
            return true;
         }

         if (inside(var4, var5, var9, var11, 46, 17)) {
            if (var6 == 1) {
               this.keyProp.set(0);
               this.changed();
            } else {
               this.listening = true;
            }

            return true;
         } else if (var6 != 0) {
            return false;
         } else if (inside(var4, var5, var10, var11, 17, 17)) {
            ClickGui.configResult(S.d("e1cm6oSFSJQ17+CVgfY=", 1750602828) + this.config + S.d("5to=", -635205389), this.profiles.load(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 23, var11, 17, 17)) {
            ClickGui.configResult(S.d("Bjhygi/P36YZ3Y1S", 418221687) + this.config + S.d("ggw=", -946023867), this.profiles.save(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 46, var11, 17, 17)) {
            this.renaming = true;
            this.buffer = this.config;
            return true;
         } else if (inside(var4, var5, var10 + 69, var11, 17, 17)) {
            ClickGui.configResult(S.d("cWOdLapkdonIsOm19w/Cxg==", 621321222) + this.config + S.d("8ik=", -1733763750), this.profiles.delete(this.config), true);
            return true;
         } else {
            return false;
         }
      }

      @Override
      boolean isFocused() {
         return this.renaming || this.listening;
      }

      @Override
      void unfocus() {
         this.listening = false;
         this.renaming = false;
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (this.listening) {
            if (var2 == 1 || var2 == 211) {
               this.keyProp.set(0);
            } else if (var2 != 0) {
               this.keyProp.set(var2);
            }

            this.listening = false;
            this.changed();
            return true;
         } else {
            if (!this.renaming) {
               return false;
            }

            if (var2 == 1) {
               this.renaming = false;
            } else if (var2 == 28 || var2 == 156) {
               String var3 = this.buffer.trim();
               this.renaming = false;
               ClickGui.configResult(
                  S.d("5ORD/y80xvv4BgNcjGhSuA==", 1005220905) + this.config + S.d("ORnk9XbXLdg=", 2006569696) + var3 + S.d("kj0=", 501958352),
                  this.profiles.rename(this.config, var3),
                  true
               );
            } else if (var2 == 14) {
               this.buffer = this.buffer.isEmpty() ? "" : this.buffer.substring(0, this.buffer.length() - 1);
            } else if (this.buffer.length() < 32 && (Character.isLetterOrDigit(var1) || var1 == ' ' || var1 == '_' || var1 == '.' || var1 == '-')) {
               this.buffer = this.buffer + var1;
            }

            return true;
         }
      }
   }

   private static final class ConfigToolbar extends Setting {
      private final Profiles profiles;
      private boolean creating;
      private String buffer = "";

      ConfigToolbar(Profiles var1) {
         super(S.d("BwSqHCK5aqHxnQ2V434=", -1840811761), "", null);
         this.profiles = var1;
      }

      @Override
      int modernHeight() {
         return this.creating ? 58 : 30;
      }

      @Override
      int modernHeight(int var1) {
         return this.creating && var1 < 260 ? 80 : this.modernHeight();
      }

      @Override
      int height() {
         return this.modernHeight();
      }

      @Override
      void draw(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         this.drawModern(var1, var2, var3, var4, var5, var6);
      }

      @Override
      boolean mouseClicked(int var1, int var2, int var3, int var4, int var5, int var6) {
         return this.clickModern(var1, var2, var3, var4, var5, var6);
      }

      private int btnW(int var1) {
         return (var1 - 12) / 3;
      }

      private int[] createBoxes(int var1, int var2, int var3) {
         int var4 = var2 + 32;
         if (var3 < 260) {
            int var9 = var4 + 24;
            int var10 = (var3 - 6) / 2;
            return new int[]{var1, var4, var3, var1, var9, var10, var1 + var10 + 6, var9, var3 - var10 - 6};
         } else {
            byte var5 = 64;
            byte var6 = 56;
            int var7 = Math.max(40, var3 - var5 - var6 - 12);
            int var8 = var1 + var7 + 6;
            return new int[]{var1, var4, var7, var8, var4, var5, var8 + var5 + 6, var4, var6};
         }
      }

      private void toolButton(FontRenderer var1, String var2, String var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
         boolean var10 = inside(var7, var8, var4, var5, var6, 22);
         if (var10) {
            hoverHint = var2;
         }

         if (var10 && var9) {
            Draw.glow(var4, var5, var6, 22.0F, 6.0F, 4.0F, 1358954495, Theme.guiStops());
            Draw.roundGradient(var4, var5, var6, 22.0F, 6.0F, Theme.guiStops(), 204);
         } else if (var10) {
            Draw.round(var4, var5, var6, 22.0F, 6.0F, 989855743);
            Draw.roundOutline(var4, var5, var6, 22.0F, 6.0F, 1.0F, 1442840575, null);
         } else {
            Draw.round(var4, var5, var6, 22.0F, 6.0F, 855638016);
            Draw.roundOutline(var4, var5, var6, 22.0F, 6.0F, 1.0F, var9 ? -1862270977 : 687865855, var9 ? Theme.guiStops() : null);
         }

         float var11 = 11.0F;
         Draw.icon(var3, var4 + (var6 - var11) / 2.0F, var5 + (22.0F - var11) / 2.0F, var11, -1);
      }

      @Override
      void drawModern(FontRenderer var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.btnW(var4);
         int var8 = var3 + 4;
         this.toolButton(var1, S.d("Cq2P+70uTHU6QHPbgBRgcAIS5J8=", 1444025038), S.d("2QSj21NVNu82sNL0Ask=", -358337696), var2, var8, var7, var5, var6, true);
         this.toolButton(
            var1,
            S.d("4g++edAEOoYXN3mhPgF1EbwrMgQEhEvvw1g7KMtIjRTKDqBph/uIYRLUSugXhKCLzei3lI8BTEbT4wcb/So=", -520631902),
            S.d("PbXuNqF+Fcd9Ca6IXYE=", -752267851),
            var2 + var7 + 6,
            var8,
            var7,
            var5,
            var6,
            false
         );
         this.toolButton(
            var1,
            S.d("wNZHxMZ9Ep1RqI+I3fs8vM7U7+AwlPC3cOL7YVVnQUZlZO4zVTOVL/Yc84qh1Q==", 943483535),
            S.d("d+dIuc3E", 2045959227),
            var2 + 2 * (var7 + 6),
            var8,
            var4 - 2 * (var7 + 6),
            var5,
            var6,
            false
         );
         if (this.creating) {
            int[] var9 = this.createBoxes(var2, var3, var4);
            modernField(var9[0], var9[1], var9[2], 18.0F, true, false);
            boolean var10 = this.buffer.isEmpty();
            String var11 = var10
               ? S.d("8PpCGxBSBCbcsMDwARFCNQlNtyLTF6yEJGW9cc5Y", -1180460455)
               : this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("Y6U=", 549507146) : S.d("AXo=", 822909022));
            var1.drawStringWithShadow(fit(var1, var11, var9[2] - 12), var9[0] + 6, var9[1] + 5, var10 ? Theme.TEXT_DIM : Theme.TEXT);
            boolean var12 = inside(var5, var6, var9[3], var9[4], var9[5], 18);
            if (var12) {
               Draw.roundGradient(var9[3], var9[4], var9[5], 18.0F, 5.0F, Theme.guiStops(), 204);
            } else {
               Draw.round(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1073741824);
               Draw.roundOutline(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1.0F, -1862270977, Theme.guiStops());
            }

            var1.drawStringWithShadow(
               S.d("LbROnQrLwWeBQSYN", 1429264362), var9[3] + (var9[5] - var1.getStringWidth(S.d("WFRdndOtaFO8ZsNx", -185307937))) / 2.0F, var9[4] + 5, -1
            );
            boolean var13 = inside(var5, var6, var9[6], var9[7], var9[8], 18);
            Draw.round(var9[6], var9[7], var9[8], 18.0F, 5.0F, var13 ? 989855743 : 855638016);
            Draw.roundOutline(var9[6], var9[7], var9[8], 18.0F, 5.0F, 1.0F, 687865855, null);
            var1.drawStringWithShadow(
               S.d("KNDqyoRGGsmIAK0/", 706040480),
               var9[6] + (var9[8] - var1.getStringWidth(S.d("THIcEXQpAMtdnIWl", -1622806762))) / 2.0F,
               var9[7] + 5,
               Theme.TEXT_DIM
            );
         }
      }

      @Override
      boolean clickModern(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (var6 != 0) {
            return false;
         }

         int var7 = this.btnW(var3);
         int var8 = var2 + 4;
         if (inside(var4, var5, var1, var8, var7, 22)) {
            this.creating = !this.creating;
            this.buffer = "";
            return true;
         }

         if (inside(var4, var5, var1 + var7 + 6, var8, var7, 22)) {
            ClickGui.reloadConfigs();
            return true;
         }

         if (inside(var4, var5, var1 + 2 * (var7 + 6), var8, var3 - 2 * (var7 + 6), 22)) {
            ClickGui.openConfigFolder();
            return true;
         }

         if (this.creating) {
            int[] var9 = this.createBoxes(var1, var2, var3);
            if (inside(var4, var5, var9[3], var9[4], var9[5], 18)) {
               this.create();
               return true;
            }

            if (inside(var4, var5, var9[6], var9[7], var9[8], 18)) {
               this.creating = false;
               this.buffer = "";
               return true;
            }

            if (inside(var4, var5, var9[0], var9[1], var9[2], 18)) {
               return true;
            }
         }

         return false;
      }

      private void create() {
         String var1 = this.buffer.trim();
         String var2 = this.profiles.create(var1);
         if (var2 == null) {
            this.creating = false;
            this.buffer = "";
         }

         ClickGui.configResult(var2 == null ? S.d("4UxZ4N0pMaLZWw==", 689683658) + var1 + S.d("oIc=", 736437952) : null, var2, var2 == null);
      }

      @Override
      boolean isFocused() {
         return this.creating;
      }

      @Override
      void unfocus() {
      }

      @Override
      boolean keyTyped(char var1, int var2) {
         if (!this.creating) {
            return false;
         }

         if (var2 == 1) {
            this.creating = false;
            this.buffer = "";
         } else if (var2 == 28 || var2 == 156) {
            this.create();
         } else if (var2 == 14) {
            this.buffer = this.buffer.isEmpty() ? "" : this.buffer.substring(0, this.buffer.length() - 1);
         } else if (this.buffer.length() < 32 && (Character.isLetterOrDigit(var1) || var1 == ' ' || var1 == '_' || var1 == '.' || var1 == '-')) {
            this.buffer = this.buffer + var1;
         }

         return true;
      }
   }
}
