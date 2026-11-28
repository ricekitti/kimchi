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
import com.snowy.z.Recovered_1;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2s;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3w;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_45;
import com.snowy.z.Recovered_6;
import com.snowy.z.a;
import com.snowy.z.b;
import com.snowy.z.f;
import com.snowy.z.g;
import com.snowy.z.j;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.q;
import com.snowy.z.s;
import com.snowy.z.u;
import com.snowy.z.z;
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
         String var3 = Recovered_3w.normaliseColour(var1.getString());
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
         Conditions.message(S.d("fZG4GVpV8pWWl4b+", 702720237), S.d("FRUpuruVeDaiScyj67AXfF6YNRf/RQ==", 44658469) + Licensing.status());
         return null;
      } else {
         return (GuiScreen)(S.d("QSj6vcnHU5qRXUVBIqeeXg==", 639437749).equals(Snowy.instance.getGuiConfig().style()) ? new DropdownGui() : new ModernGui());
      }
   }

   public void func_73866_w_() {
      Keyboard.enableRepeatEvents(true);
      if (tabs == null) {
         tabs = build();
      }

      this.layout();
   }

   public void func_146281_b() {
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

   public boolean func_73868_f() {
      return false;
   }

   private void layout() {
      int var1 = new ScaledResolution(this.field_146297_k).func_78325_e();
      double var2 = Math.min(this.field_146294_l * 0.85 / 400.0, this.field_146295_m * 0.85 / 275.0);
      float var4 = Math.max(1.0F, (float)Math.floor(var2 * var1 + 1.0E-4) / var1);
      this.uiScale = Math.max(0.25F, var4 * guiConfig().scalePercent() / 100.0F);
      this.uiW = (int)(this.field_146294_l / this.uiScale);
      this.uiH = (int)(this.field_146295_m / this.uiScale);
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
         Math.round(this.field_146297_k.field_71440_d - (var2 + var4) * this.scissorPx),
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
      Tab var4 = new Tab(S.d("8pCod4J2GGRLNLXN", -387544506));
      Tab.Module var5 = var4.module(
         S.d("amxrOnTuR2rCslqvFuuiPw==", -1133292030),
         S.d("kO0iY5yTQQpDCgmtdAtU6aOaVQJjkkJvf0YEcQFbBvTgIOsK8WpVpYKKj9x/VRC9zzKGyN9cYjkKz1GKX9x7aO8CbkUXqKKC0qCt+K57o58B6A==", 1192910865),
         null,
         null
      );
      var5.bind = new Setting.Bind(S.d("RtcnZpUgl3iJdte2n4CDAQ==", 1576170756), var3.clickGui());
      final GuiConfig var6 = var0.getGuiConfig();
      Tab.Section var7 = var5.section(null, true);
      var7.settings.add(new Setting.Slider(var6.scaleProp(), null));
      var7.settings.add(new Setting.Mode(var6.styleProp(), null));
      var7.settings.add(new Setting.Mode(var6.themeProp(), null));
      var7.settings.add(new Setting.Slider(var6.hueProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("AqPRYnBP6ZU=", 1071144480).equals(var6.theme());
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
            return S.d("jxAf22hwCWw7za8j", 1198321525).equals(var6.theme());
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
      final Recovered_2o var8 = var0.getAntiPearlConfig();
      final z var9 = var0.getAntiPearlHandler();
      Tab var10 = new Tab(S.d("sg0FzyQ0Hpnvnpng", -1184111248));
      Tab var11 = new Tab(S.d("SqIVWeHrvsjXVnht", 1426689756));
      Tab.Module var12 = var10.module(
         S.d("/QL5TAFpe9TQlforwVvcdvJx", -142216118),
         S.d("er9SnsNAHZVeo/fYPWnoTsRTwakPA2zQePTtbhKwNyGj+U1wdA7rz5NPY6L7VqZBC5MrMrvmlYjukgCo9lek/Z8TyZHlA7z6G+GHywpZj5lLGjgJq4R52A==", 20184182),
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
                  .getCategory(S.d("VVEYMV2DkA44rEyMWQp2eC3TF0nO+Kd4GST2tU4ZoXnZ9g==", 1963606851))
                  .get(S.d("i08BeMdq/MhdnOMebz4=", -1040953152))
                  .set(var1);
               if (!var1) {
                  var9.restoreSlot();
                  var9.reset();
               }
            }
         }
      );
      Tab.Section var13 = var12.section(null, true);
      var12.bind = new Setting.Bind(S.d("j9/4AlutbNPWeOOwQqb0IzNJ", -576094277), var3.antiPearl());
      addCategory(
         var13, var2.getCategory(S.d("NPj8WW4liOGUxaE+ksVFe0kfN0g8d0pX2uD1HBnp8e/IoQ==", 307189979)), false, null, S.d("x/cZxw4r6Gv74DOPLrI=", -1495555354)
      );
      addCategory(var13, var2.getCategory(S.d("HRThlkNuSi5vCVXMEdGLTaqW7xgAKZNMFELSnV18wFc=", 2075990318)), false, null);
      final f var14 = var0.getDisplace();
      Tab.Module var15 = var10.module(
         S.d("6n7SxSbZE4w+06mjMogWNA==", -672562619),
         S.d("dlBp18FMfGc9TrQMl5z8xlaTUXHTChbbqrGV8HcuYsFtu73JRHr35IOvSCFPnyyGk6hJ84ATHR8IHzKPa91rm15r2n17zoSzWTJuCiZisdxG/w==", 766867617),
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
      var15.bind = new Setting.Bind(S.d("+npGAm7Nx0QvAaQVni+SlQ==", 624495317), var3.displace());
      Setting.BoolGetter var16 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("N6Khflp27ATnGoRzaUAdVbjI", 899749381).equals(var14.directionProp().getString());
         }
      };
      Setting.BoolGetter var17 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("sdI+oRZngnA=", 1664814766).equals(var14.modeProp().getString());
         }
      };
      final Setting.BoolGetter var18 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("Ay2qJQzx7AE=", -1244798828).equals(var14.modeProp().getString());
         }
      };
      Tab.Section var19 = var15.section(null, true);
      var19.settings.add(new Setting.Mode(var14.modeProp(), null));
      var19.settings.add(new Setting.Slider(var14.blatantDelayProp(), null).shownWhen(var17));
      var19.settings.add(new Setting.Mode(var14.directionProp(), null));
      var19.settings.add(new Setting.Slider(var14.yawOffsetProp(), null).shownWhen(var16));
      var19.settings.add(new Setting.Slider(var14.maxTurnProp(), null));
      var19.settings.add(new Setting.Slider(var14.randomOffsetProp(), null).unit(S.d("TMk=", -578931157)));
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
      final Recovered_21 var20 = var0.getFisherMan();
      Tab.Module var21 = var10.module(
         S.d("z5AwthfVIjTdegtKbMeHH4ud", 724238236),
         S.d("NYZYgx0UYynBZo7/P0DYKZFESty0XOByYzUcjaq6zYFesKW/V/KLMHUmyRKBpOpEVNhzeY5/Ks0vdVGPd4NnS8UKMY+SIA==", -442286640),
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
      var21.bind = new Setting.Bind(S.d("t3f871ZL7Kt4HGCMw2FwKPi5", -133837481), var3.fisherMan());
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
      Tab.Section var23 = var21.section(S.d("CPxYq9RH0kQ0pOF9DVo=", -7541334), true);
      var23.settings.add(Setting.Toggle.of(var20.ignoreTeammatesProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.hasKnockbackProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.voidProp(), null));
      final Recovered_35 var24 = var0.getAutoBuffer();
      Tab.Module var25 = var10.module(
         S.d("KUZ4fUGSmy8LC89SGWEUy/yagvC1ug==", 815207760),
         S.d("ZiDcNQ8Y/L8MwcY8w2eV3OboRgBWDEst+jYV6CwaaFyWo4PwdBlq3ynBeAUoJz+Ofpm7RO0/Tfo4BvWubg9YQA0MzjaxQeESvPku3q88IHZnYx337Dk=", -386873576),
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
      var25.bind = new Setting.Bind(S.d("c2EnurNFzv9gMhyNy3CAf3j7PPKNXA==", 567155630), var3.autoBuffer());
      Setting.BoolGetter var26 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var24.risingBufferProp().getBoolean();
         }
      };
      Tab.Section var27 = var25.section(S.d("tsCaqH5JrxyhCKo8Vu2vYRiGeVbDEw==", -1317923128), true);
      var27.settings.add(Setting.Toggle.of(var24.risingBufferProp(), null));
      var27.settings.add(new Setting.Slider(var24.risingSpeedProp(), null).shownWhen(var26));
      var27.settings.add(new Setting.Slider(var24.voidDistanceProp(), null).shownWhen(var26));
      Tab.Section var28 = var25.section(S.d("mO2gy1hrpnlFmLEQDM0=", 1294865090), true);
      var28.settings.add(Setting.Toggle.of(var24.landingCounterProp(), null));
      var28.settings.add(new Setting.Slider(var24.maxTicksProp(), null));
      var28.settings.add(Setting.Toggle.of(var24.releaseOnInteractProp(), null));
      Tab.Section var29 = var25.section(S.d("SnURLx4vU+yfMenvWVY=", 1710424688), false);
      var29.settings.add(Setting.Toggle.of(var24.showProgressProp(), null));
      var29.settings.add(Setting.Toggle.of(var24.showDirectionProp(), null));
      final Recovered_4 var30 = var0.getAimbot();
      Tab.Module var31 = var10.module(
         S.d("F02IgdLoTYmOfFc4", -1991513067),
         S.d("G/QP7Infi2SNxNjWPbX+KwNuqBf4QrxZVcpPktO4S6wVJUhnuOUq6EiIxmMjXKKGChHoaxdZqV42ilTXDKQIfu7q76ARWChz", 1184401771),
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
      var31.bind = new Setting.Bind(S.d("jSmmxBBPaX2kz2np", -65029822), var3.aimbot());
      Tab.Section var32 = var31.section(null, true);
      var32.settings.add(new Setting.Slider(var30.fovProp(), null));
      var32.settings.add(new Setting.Slider(var30.rangeProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.adaptiveDrawProp(), null));
      var32.settings.add(new Setting.Slider(var30.turnSpeedProp(), null));
      var32.settings.add(new Setting.Slider(var30.minimumConfidenceProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.ignoreTeammatesProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.requireLeftClickProp(), null));
      var32.settings.add(Setting.Toggle.of(var30.visualiseProp(), null));
      final Recovered_2r var33 = var0.getRodAimbot();
      Tab.Module var34 = var10.module(
         S.d("RpYdvT8Sla6UewUc2i34Dyoybos=", 638643618),
         S.d(
            "tlXxnBv2xg3R7oV+2v2Or/Xj1/06hsowyQUK9hAQoqtoiXrzeBUG/Jgr+3aF+A9wDFZdQj2CCBPMEryGQmYymmDlXDmv2LN2J9WJvYxLw5VkeD52RgtIZvJgHO43XoGghGu5E5X3NOl83G4kKdcWGO6qdPMzS28eY6PV+8QVAcUpwKX3ZAuDew==",
            -1046869520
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
      var34.bind = new Setting.Bind(S.d("anBVaRV89scgjAIhrw0BRyGoI7I=", -1131824029), var3.rodAimbot());
      Setting.BoolGetter var35 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("S1jxU6Odd0dmp2YzgCd2Ae7b", -736104233).equals(var33.modeProp().getString());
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
      final Recovered_25 var37 = var0.getAimAssist();
      Tab.Module var38 = var10.module(
         S.d("QcvWEZSR+5lmJIilHTz2El18N4E=", -1914771111),
         S.d("RlNm2JLcBAJV+eppAgZrJXszu2j/snAxbQcf/efoXX7ns4/vVcIjk1ChGunRQK65cN90vfLmAeB8BBDnbQ4zYKli7oGQTXbp", 944626445),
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
      var38.bind = new Setting.Bind(S.d("YRluGLMbspWzmMMH7HvjKg9pxa8=", 1032549700), var3.aimAssist());
      Tab.Section var39 = var38.section(null, true);
      var39.settings.add(new Setting.Mode(var37.modeProp(), null));
      var39.settings.add(new Setting.Slider(var37.predictionProp(), null));
      var39.settings.add(new Setting.Slider(var37.rangeProp(), null));
      var39.settings.add(new Setting.Slider(var37.fovProp(), null));
      var39.settings.add(new Setting.Slider(var37.speedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("v/c//et1JfW4fnQ1", -1109770837).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(Setting.Toggle.of(var37.lockOnVerticalProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("/+RcKV+eW2fxLMPF", 508993888).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.randomizationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("3a5Iypzjk4rk+Dw7", -302111120).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Mode(var37.sortProp(), null));
      var39.settings.add(new Setting.Mode(var37.switchModeProp(), null));
      var39.settings.add(new Setting.Slider(var37.switchDelayProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("92iScG4C8wzfJw==", -397619502).equals(var37.switchModeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.multipointHProp(), null));
      var39.settings.add(new Setting.Slider(var37.multipointVProp(), null));
      Tab.Section var40 = var38.section(S.d("mPBcXJim8++DPXVOsezm6HKlSjs=", -1378639413), true);
      var40.settings.add(Setting.Toggle.of(var37.holdingWeaponProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireLeftClickProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireMouseMovedProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.disableOnBlockBreakProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ignoreTeammatesProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.silverfishProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ironGolemProp(), null));
      var40.settings.add(new Setting.Mode(var37.behindWallProp(), null));
      final Recovered_41 var41 = var0.getAutoClicker();
      Tab.Module var42 = var10.module(
         S.d("lj1to1iN0vlslRS+6D70z/1JfLJnBa5q", -63811230),
         S.d("wuWpe6vkkF3QBOa8iM0KHaPFbiHm1i+MTFhbkNFN1hMwBtUCxoEcrkSYaK94PpY0sB2mPtFI0qH6wigGGdDcuE8Qx/hOYzHtqYnyv1t/dICg3g==", -2119385434),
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
      var42.bind = new Setting.Bind(S.d("6vm4TUlv8wj5n/RCESAziyx4thFlVyHp", 2027210088), var3.autoClicker());
      Tab.Section var43 = var42.section(null, true);
      var43.settings.add(new Setting.Slider(var41.cpsProp(), null));
      var43.settings.add(new Setting.Mode(var41.patternProp(), null));
      var43.settings.add(new Setting.Slider(var41.aimDelayProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.randomizeProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.exhaustProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.whilstTargetingProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.noHitDelayProp(), null));
      Tab.Section var44 = var42.section(S.d("lZpgSF33GwC0fhOTDE7dhHcE7bc=", 491087285), true);
      var44.settings.add(Setting.Toggle.of(var41.breakBlocksProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.holdingLeftProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.notUsingItemProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.clickInInventoryProp(), null));
      final Recovered_2s var45 = var0.getAutoBlock();
      Tab.Module var46 = var10.module(
         S.d("1Jo0TWYtAqAuKymxPpNPPpk/cjo=", -41356961),
         S.d("qbFc9QpJhqV/iqQ9ky98KFFTEw0SaWi5VWymnzj4Ug0yUqik9iKKa0jBgLikE9ryW1UZXLzjHiM=", 1175242559),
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
      var46.bind = new Setting.Bind(S.d("/vF3xybmURBYWpIHETX0N12hbu0=", -1302560004), var3.autoBlock());
      Tab.Section var47 = var46.section(null, true);
      var47.settings.add(new Setting.Mode(var45.modeProp(), null));
      var47.settings.add(new Setting.Slider(var45.rangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("OoFBYphnDVo=", -56031572).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.maxHurtTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("Ocgnc3xdJttGv2gCgaNNG2Zr", -220610534).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.durationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("VrXdzggWjZw=", -1417077093).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.wallHoldProp(), null).unit(S.d("mRekzA==", 2145841925)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("7E5IBWJBoJE=", 1049253026).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.blockTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("cfxFQwFW9a8=", 1520715911).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.releaseTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("fx8bXxraEmA=", 2021471809).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.spamRangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("5GE8iqrwQHQ=", -1308143552).equals(var45.modeProp().getString());
         }
      }));
      Tab.Section var48 = var46.section(S.d("NZU+A9roPjTb2gxV52ZB19S+BIY=", -554530807), true);
      var48.settings.add(Setting.Toggle.of(var45.holdingLeftProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.holdingRightProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.damagedProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.ignoreTeammatesProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notChasingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.onlyWhenTargetingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhenKbProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhileBreakingProp(), null));
      var47.settings.add(Setting.Toggle.of(var45.forceAnimationProp(), null));
      var47.settings.add(new Setting.Slider(var45.randomHoldProp(), null).unit(S.d("BlAacA==", 257935372)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("4fhsrl8urnA=", 183274808).equals(var45.modeProp().getString());
         }
      }));
      final b var49 = var0.getClutchAssist();
      Tab.Module var50 = var10.module(
         S.d("+KWPRO53xhS6Tvi89N1kHMLO8/cVgz8JRDQ=", -18698982),
         S.d("ScMqyZ3kFUMcQnMGXq/9465SOgt7fbY13JIC1AsweD/tbhp/mjMzby5QHL/F2CblFGItu95SBCsxsSJYVKrKqsEdcS6Gl57mAoa3YWE1", 334062237),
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
      var50.bind = new Setting.Bind(S.d("yb4v3hDVIKHDkatgn851Mc8W7wl5yGIg+T4=", 965295400), var3.clutchAssist());
      Tab.Section var51 = var50.section(null, true);
      var51.settings.add(new Setting.Slider(var49.fovProp(), null).unit(S.d("TTA=", -1205914014)));
      var51.settings.add(new Setting.Slider(var49.maxRotationSpeedProp(), null).unit(S.d("sL8=", -1048650293)));
      var51.settings.add(new Setting.Slider(var49.minimumFallProp(), null).unit(S.d("KhJAs4i5CvRGtk2+Njo=", -1240680262)));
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
      final Recovered_1r var52 = var0.getVeloBuffer();
      Tab.Module var53 = var10.module(
         S.d("390TV/CyLG9hp7o/8cNU6pBCSOz5ww==", -2028266203),
         S.d("ktftGmjO9AIOzJO/RutlfRsOVS9Rs6Qs8CoWuo7ZmPnWBZpihCwFsqZNFXviRlvpD0OiXn5BNz0s4dJPv6IkmrQfYBG8qPRN", 1089257408),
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
      var53.bind = new Setting.Bind(S.d("17bzx0Sn72EJUEL6yaN+l4SMjyZ9XQ==", -1418214980), var3.veloBuffer());
      Tab.Section var54 = var53.section(null, true);
      var54.settings.add(Setting.Toggle.of(var52.disableOnInteractProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.counterOnReleaseProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showProgressProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showDirectionProp(), null));
      final Recovered_2g var55 = var0.getStasis();
      Tab.Module var56 = var11.module(
         S.d("LIrcdGL8Zy09w+AU", -673606499),
         S.d("EOjItN7OHVW31dL0P9PldQCrPJmPVxzZnx/O30zUrH7JBq2EkqW5zDimDRVFMdPRHy66MUNJ7BOy3e9Kyhtg+c48+qGfW9P6KBA=", -273204771),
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
      var56.bind = new Setting.Bind(S.d("67dfsKVE1/2nG89f", 1016577043), var3.stasis());
      Tab.Section var57 = var56.section(null, true);
      var57.settings.add(new Setting.Mode(var55.modeProp(), null));
      var57.settings.add(new Setting.Slider(var55.pulseProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("Ohwaa5lTGdwFtQ==", -1630163571).equals(var55.modeProp().getString());
         }
      }));
      final Recovered_1b var58 = var0.getVelocity();
      Tab.Module var59 = var10.module(
         S.d("/kbGhnCl2nN1fGngIyQlqA==", -303179983),
         S.d("YYoXkXP+86jDAqn5S3Ae1EAGR/luBraRC38qNyflKuo4pAb0ajvsFVsAhlsZT0GFLyP3dPfOMQroteqx", -1378634131),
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
      var59.bind = new Setting.Bind(S.d("01c1qIyTbUeekV6Dr8B3ig==", 2141947063), var3.velocity());
      Setting.BoolGetter var60 = velocityMode(var58, S.d("XF5eC0uGoVy0fg==", 1100021813));
      Setting.BoolGetter var61 = velocityMode(var58, S.d("F3OM1ZU4mzHehVciRHI=", 553560122));
      Setting.BoolGetter var62 = velocityMode(var58, S.d("FFooNIEzFlqHZLtY", -4948133));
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
      var63.settings.add(new Setting.Slider(var58.chanceProp(), null).unit(S.d("fhg=", -1195526664)));
      Tab.Section var64 = var59.section(S.d("VtEP4q2IMsi7bYjQVrw/rSjLm9M=", -127216458), false);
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
      final Recovered_3e var65 = var0.getGhostHand();
      Tab.Module var66 = var11.module(
         S.d("W8Njfh7IzrEwr/upVsD4ZGdIFxk=", -593169373),
         S.d(
            "bN8FBPBYXxC3WZ1LJfI/LSd5aym1mSzZnWsVirWq3CFk9hp3ZH3Grk82HXLAKyCzkmKh5fOIB2ptDbf8zXGoRinT3N1/kOF6fY1vbSsQs/qqcx3bZrgSVomvDIVomDNYy3Bo+7Mxb7FE6g==",
            1946865671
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
      var66.bind = new Setting.Bind(S.d("0oYVNmQ/aeviJP7CJzfVp46VB0o=", 591058261), var3.extraKey(S.d("GQWi8j7DlnK1qkJE2GRm4pzxReE=", 345707743)));
      Tab.Section var67 = var66.section(null, true);
      var67.settings.add(Setting.Toggle.of(var65.requireUseProp(), null));
      var67.settings
         .add(
            new Setting.Grid(
               S.d("kKBKbnuMyAiULtE6Chs=", 451771440),
               S.d("3vW6/7vIsRDbemcTAley7wkKwQ1elbDvvk9paSVRq/GvXy4pDRftKzHOT9T0deDLNv4L7uSDOIzTDFOiiDsZYfI+lOWIlRJ+HxuUkjEsSei7UBMRI0lpXfrw", -1634735839),
               new String[]{
                  S.d("uxitU7dUR0I=", -115460151), S.d("75ivHEZJRBs=", 328317427), S.d("UbGl2kIG5tMlYA==", 811558793), S.d("hrYjKeY8L4La6A==", 1264005715)
               },
               Recovered_3e.CATS,
               Recovered_3e.ITEMS,
               var65.gates(),
               null
            )
         );
      Tab.Module var68 = var10.module(
         S.d("Jl3tKg7x/H1rtNvevWA=", 675940008),
         S.d(
            "fBXF3rn9hC4JqoxJWIqjVO5w663Mov9mb01tkNLebm4JrpvMXisTWEPloq1xDB9bA1Zt3JH1f9HF8B6cE3HzwY8VPzLAoZQdrOh7cVBzPhbuNK8gSyAp/COrVWkKD2NcXGBxBssiGtI+r7TuJeRmWK3ZlqAjkU3JmvAcY+HbMq8=",
            -694790472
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
      }).noun(S.d("mfiV2XAOjoD77uCL", -1577946509)).unique());
      order(
         var10,
         S.d("KODDgUk/t4fQroG7pXvEAA==", 1660488542),
         S.d("XPd0mS1CSk8mB59Qdkn+mD0u", -170351628),
         S.d("PxR3wGMshqNzmc1B", -1576843467),
         S.d("Ux+97XuMc/KYgLMTIlGMYzRaUHI=", -19112767),
         S.d("2qUlzP6fVo/4hKYeszxwwVdnFF8=", -1556673661),
         S.d("8O/FLGg9VX7PstPCyJORT+i7NxqoFrsD", 1429176303),
         S.d("fSCc94WSOyaPrRbsldpJIk6LIsQ=", 1486723260),
         S.d("SyOTRPkzji9H0YWVqDJxPQ==", 2065845129),
         S.d("5rscNQqnervCeWE1aONhXKaO", 916083491),
         S.d("xovQn57bRgZqyOLEVdv/6dOXYPymZw==", 787559409),
         S.d("nb2Al8L4uqKHXiRb9YfGZQLMrrxpVA==", -936055254),
         S.d("DW/fzBGt7pLFCi03XNBJIMTh+KoQLHuoM1M=", -1653468647),
         S.d("TXJdAg42a/oR7KmzWpI=", -898444375)
      );
      var1.add(var10);
      var1.add(var11);
      final n var70 = var0.getEntityDistanceConfig();
      final Runnable var71 = new Runnable() {
         @Override
         public void run() {
            var70.sync();
         }
      };
      Tab var72 = new Tab(S.d("bfWfyPe3BgzC33fA", 393606779));
      final Recovered_27 var73 = var0.getAntiInvis();
      Tab.Module var74 = var72.module(
         S.d("O+qaf9gCbLZEgjQpVtDW5E5/EkE=", -307829651),
         S.d("1VDcCxYgAWtTFit0cSBlVo1IKvAm1OD1M0OWJpJ/OX+kFVtsc0/nfKVbA2PgtFBk", 1653773867),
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
      var74.bind = new Setting.Bind(S.d("SQVjPktQQEb1FT6XmObbnqTkid4=", 396931495), var3.antiInvis());
      final Recovered_1n var75 = var0.getNickHider();
      Tab.Module var76 = var72.module(
         S.d("4yAr+1AfO4+GwN5zgLHZp9yHcAU=", 1598995595),
         S.d(
            "vKQJZV5n7Kj9JAWr8w3XVd9tn30uHOATreidOC1GaeX34vhfOfKfeiRNfYi2XKSWqA22MF/7rl4OdmQ1szvG1aSGeNDvCApEGyKq2RQxEVVdj2dy8XoV7slrpnQCLfDZ0JYHNg==",
            1578482502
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
      var76.bind = new Setting.Bind(S.d("aOrUoeXQ86f3TXCpcXqpRHCEpr0=", -1309031592), var3.nickHider());
      Tab.Section var77 = var76.section(null, true);
      var77.settings.add(Setting.Toggle.of(var75.hideGameIdProp(), null));
      var77.settings.add(Setting.Toggle.of(var75.hideLevelProp(), null));
      var77.settings.add(new Setting.Slider(var75.shownLevelProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.hideLevelProp().getBoolean();
         }
      }));
      var77.settings.add(new Setting.Slider(var75.shownFillProp(), null).unit(S.d("mYI=", 1178543423)).shownWhen(new Setting.BoolGetter() {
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
      final Recovered_1p var78 = var0.getPacketLossDetect();
      Tab.Module var79 = var72.module(
         S.d("BMwul304kRi2RPt7apFz/82ZcxuzNeNIUjEoqXuN1NXwEXCn", -1681351631),
         S.d("KMmDv7qiNWA43EMqIU223OLcCD9ISQIBmZze20dSdyzHqDh1uHkpK0DkUDicutkt6F2UwJq3N/HDhvJvG3BOP6lBCMSfOqO5FIcM2mJtdz0+irfYaVo5Vw==", -1445312945),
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
      var79.bind = new Setting.Bind(S.d("pHDPR4xUUAVSkcCZ0yG3322Xd/XKoxsytv5wPLzQQKwrsHIB", -2062958134), var3.packetLossDetect());
      Tab.Section var80 = var79.section(null, true);
      var80.settings.add(new Setting.Slider(var78.highLatencyProp(), null));
      var80.settings.add(Setting.Toggle.of(var78.ignoreLimboProp(), null));
      var80.settings
         .add(
            new Setting.Button(
               S.d("cOxQgYkVM6l85M2/lKWKy/Y7EnKEsTZa", 662338756),
               S.d("00Vkba3fElJeLbDmazwLwMazMTWzEI7Fk1AwA8YOqwBD1/OcsBbsIIbLpQdrCoe0ecozCJgL76jX4KNgEj4b6w==", 917193826),
               S.d("96BhV4sAMPc=", -4888001),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var78, S.d("kM+DrFu/e9yZp2DURZLev+/9o6yGZqxZAYTUBU/0UuRxEod0", 308431095)));
                  }
               }
            )
         );
      final Recovered_33 var81 = var0.getBuildLimit();
      Tab.Module var82 = var72.module(
         S.d("z/7VDG6/LUXBfJ/F3q0g/EqM4ovvGw==", 1281254454),
         S.d(
            "rnaym8SO8eSa8+NVlC44eTrQ32RVhBiCaMSCj3Ot4Ce4OngKfGtndYKrfzmKxTahqYf/2Yaw1u2LsrZ16fa6ivjb3uJsAG9JdgHdoq1YbkAzPbzy8ftNQhfYc1fIaB0XmsowEg==",
            -577690208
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
      var82.bind = new Setting.Bind(S.d("0VAug3ao3hjZ9oqHvZPfboMmIBBtyQ==", -859398645), var3.buildLimit());
      Tab.Section var83 = var82.section(null, true);
      var83.settings.add(Setting.Toggle.of(var81.effectProp(), null));
      var83.settings.add(Setting.Toggle.of(var81.hudProp(), null));
      var83.settings
         .add(
            new Setting.Button(
                  S.d("ruwHt5l1xjuguKyhY+a7NWawWw10/Y0t", -2075809171),
                  S.d("M0Or0yheU1Z4Htpyxwi/EcVNsDsKNbhzu388s9wI6hJL/eo4dkiTWBDqv/fTnTkk3QGijtRqxkLD38cIQqTkMV7RCrP6i6Nl", -1213267704),
                  S.d("VSGSK4oBljc=", 870965111),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.func_71410_x();
                        var1.func_147108_a(new HudEditor(var1.field_71462_r, var81, S.d("IS821fZvM+puDcRWgwML364hL2RpCA==", 1794919988)));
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
      final o var84 = var0.getTrajectories();
      Tab.Module var85 = var72.module(
         S.d("bSvxMy0K+EUNpdDm1bTW3Y7NCmzkuP/8", -7280023),
         S.d("Va+u3NDXVQou+f+W+WVZX9UMS2HHz/WOcSOcdsabCj7W1aLKGnTPo+xN3PvoJa62KDtd62h6Dz65Ahsc2TOjP+whwhxSpZTbu1pW+Qdw/bVrvc7put26y7r1nhG5bw==", 1862896274),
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
      var85.bind = new Setting.Bind(S.d("d0CJ/kECM95JHPapqRM9RrwZCDepU7eq", 1280846559), var3.trajectories());
      Tab.Section var86 = var85.section(S.d("RquneLN/czEexg==", 375881100), true);
      var86.settings.add(Setting.Toggle.of(var84.heldItemProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.fireballsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.pearlsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.arrowsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.eggsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.snowballsProp(), null));
      Tab.Section var87 = var85.section(S.d("40U6ESTyTMEJ4VBnUVY=", 1347941015), false);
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
            String var3x = Recovered_3w.normaliseColour(var1.getString());
            var1.set(var3x != null ? var3x : var2x);
         }
      };
      var87.settings.add(new Setting.Colour(var84.entityLandingProp(), var89));
      var87.settings.add(new Setting.Colour(var84.wallLandingProp(), var89));
      var87.settings.add(new Setting.Colour(var84.groundLandingProp(), var89));
      Tab.Module var90 = var72.module(
         S.d("W6qfOGqE6Eh5KVx1CSDTPQ+tdg5u/Nr5QQmn0y1d4MRSa5dYUkrNwslv+vY=", -1015035694),
         S.d("CezJX6RipfEzSX7/F0OTBHZB/vwX7FibDG4pyOIF/b9g6wiSyD10iZM1sWreFnTVNt68vmQuYeCMs+y1D0JpTj+bBqI3XyN3", 535034939),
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
      var90.bind = new Setting.Bind(S.d("i1DUwdIcrgMmi3AX0fe6LQAshHN+ZQljhCiKKYddIp3BG+WywkcbSa1ahb0=", 1399118435), var3.renderDistance());
      var91.settings.add(new Setting.Slider(var70.getRenderDistanceProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPlayersProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getResourcesProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getFireballsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPearlsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getOthersProp(), var71));
      final Recovered_3j var92 = var0.getTimerWaterBeacon();
      Tab.Module var93 = var72.module(
         S.d("9/sdefu+NclZ+M6slR5mbxbqYrTODarThWZmlBiNhXHNuNAq", -392356760),
         S.d(
            "1Aj8EhaUhd5gXmq+l7x0/m8qG0ySUxS5SHFgcVZ8grD6XEqG7pps9DQuw4REOo4p+ryf5jUsoX/DgsKVRpoBgzYc6CnHt8Soa+LVq4sCZnBmk9f3VllbaHiUTho3dQrmkPGgFOEA",
            1719841789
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
      var93.bind = new Setting.Bind(S.d("tJ1+8J6lkaMk4y4LTQCvcgyIcbNgjW6Xyl2QMwKpS37qOtd3", 2115955316), var3.timerWaterBeacon());
      var94.settings.add(new Setting.Slider(var92.maxYProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.inVoidCheckProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.useBuildLimitProp(), null));
      final ModuleHud var95 = var0.getModuleHud();
      Tab.Module var96 = var72.module(
         S.d("huEKnKvptzdLyABvop9KYiNI", 420077992),
         S.d("fg+JDLsKPKI3u7lDFq/KbaUpWxmzSIZQd3jbUM/sLjRvDDHhbwQz7P9w/BqfMj1shVPsFMuUd1gGq7+jvfWnkKQdntD0Oxyl", 878540918),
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
      var96.bind = new Setting.Bind(S.d("+98bCYZ+up2zzBu8HYVDVCv1", -569630191), var3.extraKey(S.d("nbi74vKpCHscFGlIRJlsiFQX", 1488081901)));
      Tab.Section var97 = var96.section(null, true);
      var97.settings.add(new Setting.Mode(var95.listColourProp(), null));
      var97.settings.add(new Setting.ColourList(var95.listCustomColoursProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("qYrgZqBzVXXdZ/PG", -791167719).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listSpeedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("P6Mq1biS2CJwjQ==", -478498918).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listScaleProp(), null));
      var97.settings.add(new Setting.Slider(var95.listBgOpacityProp(), null).unit(S.d("k7g=", -2050173873)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            String var1 = var95.listStyleProp().getString();
            return S.d("ZUt8vY1c93rnFA==", -602221765).equals(var1) || S.d("TBLD62fSR/ZIHg==", 1308611724).equals(var1);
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
            return S.d("9yUPvZgIvI6X8g==", 1720561592).equals(var1) || S.d("A+1LRXRAPlJU5Q==", -777508250).equals(var1);
         }
      }));
      var97.settings
         .add(
            new Setting.Slider(var95.listRoundingProp(), null)
               .unit(S.d("BjM=", -1786503813))
               .shownWhen(
                  new Setting.BoolGetter() {
                     @Override
                     public boolean get() {
                        String var1 = var95.listStyleProp().getString();
                        return var95.listRoundedProp().getBoolean()
                           && (S.d("SLoKSRsp3T+30A==", 1329061945).equals(var1) || S.d("0eVQaQ7E1vxiNA==", 1548985033).equals(var1));
                     }
                  }
               )
         );
      var97.settings
         .add(
            new Setting.Button(
               S.d("SckGfwxSgQP8RUx+iYyQytD7CQo+M4dF", -2140943613),
               S.d("NP668TZq7nwHQ9VKGN3bWv40tphzw1AOFN404vw9u6xbZFNSfA23Ji8Y5KKcaGcCG9w=", -1474478711),
               S.d("hVq/fQlzEVA=", -1417598212),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var95.LIST, S.d("G4k5SXEqfkgeZ5L3r/1h0XEW", -1584275902)));
                  }
               }
            )
         );
      Tab.Module var98 = var72.module(
         S.d("+6oidZ7cppKPXtFjW/zzNoltn6Ry47I0wU0=", 2094425310),
         S.d("BPL6Sb+lK2UvkwuJPIsU5IlxJ1/DPTsMkWZf57eUSqu0DAt3VyMnqH67PCxObxAOHXe1CdfklJqaClOQA6BTCmEK", 2140277694),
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
         S.d("/SVYjh+5kpmgxWnKqisq/+ggQhfAeLh5P5M=", -1502153890), var3.extraKey(S.d("sazsh4KXYrTHvevMe0sz4mIG98VfAU8St48=", -1366836572))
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
               S.d("W+I5LZ+JadLB/zeHPf06mdOhhqEEnHNA", -242295663),
               S.d("D7dSn3hrXYM7cyGrGtuTJ3eHS0y5iUu0+j3CoK48iIug1ZWwU0Ubgdy4ecoby5mTPwIKRHQ/ebi2XvRseut3sCUlEIw=", -1559407253),
               S.d("KnPf0tmLSsw=", 988709032),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var95.NOTICES, S.d("k+LKnRYeV+kLNbNCQ1MKBUIA8mNlZtk1gDw=", 1766916882)));
                  }
               }
            )
         );
      Tab.Module adjustTarget = var72.module("Target HUD", "Show the OpenAdjust style target panel.", new Setting.BoolGetter() {
         @Override public boolean get() { return var95.targetHudProp().getBoolean(); }
      }, new Setting.BoolSetter() {
         @Override public void set(boolean enabled) { var95.targetHudProp().set(enabled); }
      });
      final s var100 = var0.getBedESP();
      Tab.Module var101 = var72.module(
         S.d("f7IDaxVr35QRPbh7", 1036648307),
         S.d("yjq6eOz+miOFux6hXuxKUK26R21GQFp08ZvTTL6E65VoAW1eRhT9J4ONKKx7qwfJvOqO3ARlEErwinsP98bYSgsQHmV/BMtGI9qd8+rEc3tt4OJn2NTTPSCh2qo=", 785711641),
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
      var101.bind = new Setting.Bind(S.d("BWTCyBn5wWeAkCwn", -1271345933), var3.extraKey(S.d("WQYdwjMbj/gYCjyw", 1958032128)));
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
            String var3 = Recovered_3w.normaliseColour(var1.getString());
            var1.set(var3 != null ? var3 : var2);
         }
      };
      var102.settings.add(new Setting.Colour(var100.gapColourProp(), var108));
      var102.settings.add(new Setting.Colour(var100.bedColourProp(), var108).shownWhen(var106));
      var102.settings.add(new Setting.Colour(var100.obsidianColourProp(), var108).shownWhen(var105));
      Tab.Section var109 = var101.section(S.d("I1zDbcfNiQ/rJw==", -1503350288), true);
      var109.settings.add(Setting.Toggle.of(var100.panelProp(), null));
      var109.settings.add(Setting.Toggle.of(var100.allLayersProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.showCountProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.panelBackgroundProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.onlyToolsProp(), null).shownWhen(var107));
      var109.settings
         .add(
            new Setting.Button(
                  S.d("2gav/akGmvwHe7KWfVnPO97eLAc=", -91415827),
                  S.d("ZOxltFUdj7zrTzZMigY980LFj/z9/n9rcHunCsmQFlIRZay+OB1WA7wlKaYLUP9evmpsRpCQ07vjccBi3sScXV52FW7kQEkQ1zGebTk6hcpGHofyxALavQ==", 1991171777),
                  S.d("QFj2MBR1xlw=", 1949408461),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.func_71410_x();
                        var1.func_147108_a(new BedPanelEditor(var1.field_71462_r));
                     }
                  }
               )
               .shownWhen(var107)
         );
      final Recovered_20 var110 = var0.getPotionHud();
      Tab.Module var111 = var72.module(
         S.d("acZ06OYzhUZnv7RlK3fP8g/VlVU=", -846984610),
         S.d("RriyV9JaqmM15/uRVPci7/cRvyYXL/sYWAw9HVBQ8FvjfbPg0frAxmhygP6TnLW25PGhdD+vw+55q6ZmmdnaToF6kXkAAQzQXJ0OrQ==", -992166396),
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
      var111.bind = new Setting.Bind(S.d("p02Zgr996GjY+ZjPLb1sucs50Lw=", 1404750540), var3.extraKey(S.d("AL3bbdxXD4hos7Uw+MzSte9LKxU=", 758893306)));
      Tab.Section var112 = var111.section(S.d("GPnB7stOR3g=", -1774823835), true);
      var112.settings.add(Setting.Toggle.of(S.d("2Lv1Nf4XWs0=", 1618338473), var110.showIconProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("tk5fQxZ0QaQ=", -988779308), var110.showNameProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("99j/KW3v/RQFQQ==", -1946508823), var110.showLevelProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("lxXHGk13yic=", -1105214223), var110.showTimeProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("dfa4gQfIpskI733D8Ffc0BqaiAg=", 847480977), var110.backgroundProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("XMMeh/dwPyIfulpQAJg3KnE6+2jzEA==", -1509833493), var110.nameInColourProp(), null));
      var112.settings.add(new Setting.Slider(S.d("jPt2k+GYN5Mdkw==", 1929745831), var110.scaleProp(), null));
      var112.settings
         .add(
            new Setting.Button(
               S.d("BQ2sOY02D3Ad53c72R2Ekg==", 1162120282),
               S.d("NC4/hY5dsY3OidGkgLqOnJe+9DJocDZzy/j6T1EeAmYPXirWgIfgFkYb9LJP2SQxa688WmC4VN1jgOkjUniZag==", 1664109870),
               S.d("YYdT1AQHjUY=", 1214645302),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var110, S.d("UWs83iPOcsXLtGcsXODVzGgycWU=", -1168037674)));
                  }
               }
            )
         );
      var112.settings.add(Setting.Toggle.of(S.d("2yntRsq44QZUqw==", -202559136), var110.listSpeedProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("BPoYTZWMl6U=", -1597190459), var110.listJumpProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("F5g9J4I+0iykig==", -1099922875), var110.listRegenProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("LPyoXZUqbqq0ov/bQaI=", -480370188), var110.listFatigueProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("qj/t2CTWXUHNdQ==", -293592556), var110.listInvisProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("0D+o3o9qR7w=", -1997020983), var110.listMilkProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("4JoLyOCr9Ci80A==", 1295948222), var110.listOtherProp(), null));
      Tab.Section var113 = var111.section(S.d("+kAZXjiKSfQzjavo4gmF8wP0", 1516190912), false);
      var113.settings.add(Setting.Toggle.of(S.d("FllGae0p/kWutWJ42AWpp+Zz", -968247158), var110.crosshairProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("HTVZfHo1Ia3+KiNzHIc=", 1303041621), var110.crColorsProp(), null));
      var113.settings.add(new Setting.Slider(S.d("xpFrE+BVa2QjPQpo", 51509946), var110.crBelowProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("1EivpILOWsXcVw==", -1565832174), var110.crSpeedProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("TfOV+vIHBtY=", 606213765), var110.crJumpProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("L3X/mwNblRMoHw==", -1923057200), var110.crRegenProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("Iib1QFgungoYTHP8jbU=", 1195742187), var110.crFatigueProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("Wp6ryeOAGpuYJg==", 686089739), var110.crInvisProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("LTCZ2MD1UBM=", 1115126581), var110.crMilkProp(), null));
      order(
         var72,
         S.d("6NEUobYSJ1V8HfxS82NaMrtp1F5t39lY", -1644228223),
         S.d("Mte/ZYwO52l9JX1/QfcBr2m63Wc=", 1470414623),
         S.d("MPffaOo5bP7jE+On/L6kMx4RjXf4Tg==", 2146639217),
         S.d("XcJH8yC+/Fkx/edF", 1098605296),
         S.d("MBs5AVmUfNWo3bEE8UPkP6q2Y2M=", 1081775920),
         S.d("MPy717//tNAMvEOwRK+KeZFv", 95046172),
         S.d("znTFjpn054k+kvC9YImovEhTr0GfiEWUzxw=", -1841906697),
         S.d("FByCAni2TwgKJga3Ost/vbG+hK8=", -1680511455),
         S.d("vOEFvGE55Fpo7vYPvyRV+YwPPo+EVJJIzPViJb3yW8fiK1lb", -1922021875),
         S.d("iVFIS++DdmaqfxvHfFRau7OxcGK3KcNywcO0xfBThUqFUcgl", -1134118733),
         S.d("MWR0VzQGghBRtY3VKzwQtZwRCBc9Q20mR1x3uJaA4ub/MbMmFG33BKn6fDc=", 1180851394)
      );
      var1.add(var72);
      final Recovered_3x var114 = var0.getOverlayManager();
      Runnable var115 = new Runnable() {
         @Override
         public void run() {
            var114.reloadKeysFromConfig();
         }
      };
      Tab var116 = new Tab(S.d("E8bWo9vlriaB9WxD9zk=", 1747534720));
      Tab.Module var117 = var116.module(
         S.d("v+lufQVRwJDz5MSg694=", -1001217327),
         S.d("/rYD+PzShWt+9gPp8GRbLy4vrROEK1YgKhOtbWQ4QieTB1hDE0nJ7C0bujw1mw==", -20966385),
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
      var117.bind = new Setting.Bind(S.d("juzx3YFIr1lTj+fItQ4=", -1906627800), var3.overlay());
      addCategory(
         var117.section(S.d("JeOB1AwBtZNjMh+J/k0R9A==", 1859903875), false),
         var2.getCategory(S.d("STjP0vdjLZpgxP/v2J/AtR6MHpUmbDS7", -2037685725)),
         true,
         var115
      );
      Tab.Section var118 = var117.section(S.d("hb6rOlgQ7X3T+Lak9tc=", 638507853), true);
      addProperty(
         var118,
         var2.getCategory(S.d("LqUazRZevEfKcATiF/h/MgU1oUp53BZX2TMmbzZj", -1331672646)).get(S.d("vZ1eTnhc9nRwh84BNA+8DpHVTc29icdv", -1051192557)),
         false,
         var115
      );
      addCategory(
         var118,
         var2.getCategory(S.d("h7Z9G8cAxH8TEf+bb5Gj2JSHUvJQ2R6lDtvvScMV", 1852494140)),
         false,
         var115,
         S.d("9I3pYUZofL0aS3IrUyziSGrEwRqWuUKL", 1832970577)
      );
      addCategory(
         var117.section(S.d("5/jvt7Nl3m2IQrCtLKw=", 403907972), false),
         var2.getCategory(S.d("NsI+o1q0gIh9pNS1U2KMIn6J9nO/L6FlNG5IRnL5", -405210237)),
         false,
         var115
      );
      final Recovered_1w var119 = var114.getConfig();
      Tab.Section var120 = var117.section(S.d("RLnyFc6zOTg/J9RnQJti/qIKamY=", 621978829), false);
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
      ConfigCategory var122 = var2.getCategory(S.d("MXUIC+K/+iBWGS8Xi6uq7Hw24g1/+DdZxqLUyUNSkKCVGtF/", -1377541161));
      var120.settings.add(new Setting.Colour(var119.backgroundColourProp(), var121));
      var120.settings.add(new Setting.Slider(var122.get(S.d("v2D6ncnbq+JPmvPe+8WrJEqpHtpmRJL8a2p9y2uxvSrYSQfI", 1658534290)), new Runnable() {
         @Override
         public void run() {
            var119.colourEdited(null, null);
         }
      }));
      var120.settings.add(new Setting.Colour(var119.headerColourProp(), var121));
      var120.settings.add(new Setting.Colour(var119.borderColourProp(), var121));

      for (String var126 : new String[]{
         S.d("VqQJz0nEFXBm57/FKWifLho0cAF54+ZA", -1883443779),
         S.d("90+PxsCHBC9GMsKd9rpyNDcYrSu4AUR7y80=", -2063314401),
         S.d("1f+eCFAmQWOOEdT4tq3rPhHO", 1611270088)
      }) {
         addProperty(var120, var122.get(var126), false, var115);
      }

      var120.settings
         .add(
            new Setting.Button(
               S.d("7TFWqRfz2eUxkIEfpitZeQ==", -607910218),
               S.d("6jnIFPbWiiFaqPae8363L1iOqqaY8+sivpa3KcnlfTBu5frnZD/uLD+vS736+1plxJYiqyezppc=", 97649342),
               S.d("em06fnVk2aE=", -958835076),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new OverlayEditor(var1.field_71462_r, var119));
                  }
               }
            )
         );
      overlayTab = var116;
      overlayModule = var117;
      overlayAppearance = var120;
      final j var210 = var0.getTabStats();
      Tab.Module var211 = var116.module(
         S.d("uVzbdP25NzQFlh2cbrWXNssm", -1123064114),
         S.d("eF6EtCwcJbHPfqPxH7HRmFyou6v9wnSSnBB3AxEV3rjAQrtX1zg0vTbqubRYKn2L8XLBCgLqy91p+qMpWMlS/Pe37rFBya+y9FNt1CUyG4rfae6AA6gHyA==", 438059912),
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
      var211.bind = new Setting.Bind(S.d("20T0UPBW3en0HYfLFhMka0sz", -1993268413), var3.extraKey(S.d("OTk1w3hzPdiFtgnqxJ5eVLax", -1657925427)));
      Tab.Section var212 = var211.section(null, true);
      var212.settings.add(Setting.Toggle.of(var210.starProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.fkdrProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.tagsProp(), null));
      final a var213 = var0.getRejoin();
      Tab.Module var127 = var116.module(
         S.d("cyTnoYxlueuv0B3l", 2102848042),
         S.d("JW4LmHX86p4ZJRbVIQWSkfhG1HFcZ5aZrSvog+7YEPeICAqwYIsOov1EOxGiViDW+YnyrIzR8OjWAXBn/6Tym9KZbQOB2FHF7nINzsq6A7DjTQ==", -1895200594),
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
      var127.bind = new Setting.Bind(S.d("aVlOX9tvHjDN5Gdb", 1800632516), var3.rejoin());
      var128.settings.add(Setting.Toggle.of(var213.bedAliveProp(), null));
      var128.settings.add(Setting.Toggle.of(var213.aboveVoidProp(), null));
      final Recovered_1 var129 = var0.getAnticheat();
      Tab.Module var130 = var116.module(
         S.d("SzhWe+J8/3mLYP2uwP0u19JO", -634515068),
         S.d("jloiQWnmX4bgKlzOspvNm8BmNQ7S6fm0caOH9vdHbxp3vBsKPm/4Ww1grxWhIIVgd1lGhHV2vqe8zBUdnletSfco4bu6YBCU0nDA5Q==", -1023627580),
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
      var130.bind = new Setting.Bind(S.d("7Ddgkg3OJ5BchPbyLGcyfbRP", 749993309), var3.anticheat());
      Tab.Section var131 = var130.section(null, true);
      var131.settings.add(new Setting.Slider(var129.flagIntervalProp(), null).unit(S.d("7uc=", -61245023)));
      var131.settings.add(Setting.Toggle.of(var129.ignoreTeammatesProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.shouldPingProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.tabIconProp(), null));
      var131.settings.add(new Setting.Slider(var129.thresholdProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.popupProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.nametagMarkProp(), null));
      var131.settings
         .add(
            new Setting.Button(
               S.d("4aH8e9Rag+e/Q6CNjIYzLQWvr7cJZ0gMBApHug==", 918226107),
               S.d("uW6v7b4eH3f9KOKAvF5uUsMwjVN9PCOAIWpNeMA3cR846josoTVYK8WfX+K0UV2zluWrBFsXVFZ7rEVGq929DqQlVuw=", -319517053),
               S.d("uXFHH0pko14=", -1209939937),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var129, S.d("MLuFPLW7ceWH159qEobwUVnHSni9jSPlXmtzn4Qf", -582555895)));
                  }
               }
            )
         );
      Tab.Section var132 = var130.section(S.d("XlarzhXhiW6HwUTd", -566623077), true);
      var132.settings.add(Setting.Toggle.of(var129.autoblockProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.scaffoldProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.bridgeAssistProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.stasisProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.fastMineProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.noBreakDelayProp(), null));
      final Recovered_2j var133 = var0.getAutoChest();
      final Recovered_37 var134 = var0.getFastMine();
      Tab.Module var135 = var11.module(
         S.d("6ypxKRFJqcaVRheypB82Yn7r", -149579107),
         S.d("u9m4dJIPxtTLIWQ0FZMAHtuo7KV+ssR6qKGSSrxyfC33UoLuCU0HuZ+D9xz92YmOHhMC7bNfMHl8+g==", 1743710943),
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
      var135.bind = new Setting.Bind(S.d("2GjwO8bm6jLvQzxnF8Ykmw8+", 1607616470), var3.fastMine());
      Tab.Section var136 = var135.section(null, true);
      var136.settings.add(new Setting.Slider(var134.speedProp(), null));
      var136.settings.add(new Setting.Slider(var134.breakDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.decrementDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.itemUseFixProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.groundSpoofProp(), null));
      final Recovered_14 var137 = var0.getIgnoreFatigue();
      var136.settings.add(new Setting.Mode(var137.modeProp(), null));
      var136.settings.add(new Setting.Slider(var137.speedProp(), null).unit(S.d("Ark=", -1442627707)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("n+b9izSwqyTAGxFAmibJFA==", -942686834).equals(var137.modeProp().getString());
         }
      }));
      final Recovered_10 var138 = var0.getBedNuker();
      Tab.Module var139 = var11.module(
         S.d("0SqlDZYaKeR822GMEh1Wx7ai", -176025084),
         S.d("CE71RQ+/0nRbw/EZZ1HJJQVZukvNpw5NqlI0DJFqDv0zj2OnHNPVBsXl5neZNGyo5oj/nalJ+rlfNFOYNt08lOOK0ij04MS48/1YRZ6gLWy/J+RtZC4=", 304549043),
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
      var139.bind = new Setting.Bind(S.d("EZrbraDVbe1cx+/GGJOEbO0e", -693806848), var3.bedNuker());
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
      final Recovered_3a var141 = var0.getInvManager();
      Tab.Module var142 = var11.module(
         S.d("rtq5Yb+yQJQGIp7CNSqYX/yyk0ydmA==", -289526470),
         S.d("R99BbtxFlxjzbtoHP4BCz/6yRQnpw64dAoph+duCRb4elZmZ6Di2MXeapR4f547PKP9A9mpSPUEi0xmIqJds9i73s4hlBfVYtn3efturKCFZoK/CNBgO9SvJFXk=", 1993886052),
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
      var142.bind = new Setting.Bind(S.d("1Qlc3p1YKjp9PxlhJ+WjYgiFnPB/Hw==", 1981230423), var3.invManager());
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
                  return !S.d("v4XQCwnuDGU=", -2040192618).equals(var1);
               }
            }));
         }
      }

      var143.settings.add(Setting.Toggle.of(var141.mergeStacksProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.dropWorseProp(), null));
      final l var214 = var0.getOpsec();
      Tab.Module var215 = var116.module(
         S.d("RIV+WvrxrMT/3Q==", -962909380),
         S.d(
            "IQiWxbZbaXjFuA2mZanONI8HxOMCLY9htELDVQB1zE6439oreL1x3IVgw+D3uWVNkeOE7f3jhuk2b8g9qUVuueJGhWMFpBasrBRUaIuuecpG/hGQo4UPaodB8r0o45rkChKNa40DmVF4AtmhBoc=",
            -987681071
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
      var215.bind = new Setting.Bind(S.d("rdkXU27FmVelCg==", -1584825882), var3.extraKey(S.d("LTDnGH9Kyjy5uQ==", 1530625262)));
      Tab.Section var216 = var215.section(null, true);
      var216.settings.add(Setting.Toggle.of(var214.antiQuickBuyProp(), null));
      var216.settings.add(Setting.Toggle.of(var214.antiPingProp(), null));
      var216.settings.add(new Setting.Slider(var214.pingBoostProp(), null).unit(S.d("/FC/bjGa", 1513974540)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var214.antiPingProp().getBoolean();
         }
      }));
      var216.settings
         .add(
            new Setting.Button(
               S.d("KWgZ6p6ZP2jl7WvA", 1028449295),
               S.d(
                  "WQ9d1MPM58ETWVoByV5KzvATQU6383n7eEJaB4zME1S3ow/xoKdqUXJ8SYUc9Zp6THuuSppPpkbNpxHwspOmTv+s+rypJG7X0d7mO0aSQr5B7LW7wyBGD1oi16YrNQzSHoFMvOuTNW4pQlk0MosyCdjgVNXWWvM4dAopnHYG9kCUyeEI",
                  1805910231
               ),
               S.d("qFvXuqHlmywekpTG", -456214021),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.func_71410_x().func_147108_a(null);
                     var214.setUp();
                  }
               }
            )
         );
      var216.settings.add(new Setting.Text(var214.copyNameProp(), false, null));
      var216.settings
         .add(
            new Setting.Button(
               S.d("7d66TeDFnRL6jQ==", -682966053),
               S.d(
                  "OcvaTcmeTqFTc8CWiarzXUbxwWpw6moJb4/9rIOEhPKUMoo0A9Gj3amowaS0wmQAHe2xd2qLWlc83HsYsPC+UZFFxd5gRPs36Hj4GRvKIRImJXzgDxH/n3n+Bl9Yk8zQA5923ST9/8+hSp/oBftxoFlhNTvzIJy+knpoiQ==",
                  1066540828
               ),
               S.d("8AQ+1MKTKSDXwg==", -369108157),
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
               S.d("nCwKA8o/YGogiG4TsJv8XnNX0AjsbLOdayF4cg==", 1912614458),
               S.d(
                  "WYcFJC2zFGZBYqfCdvON5AXd+9uEO8IdCsAiqtA/ulXhPicIOUHYygbKelAgl0ZQ+ow2ASvp/U4laCCLGamJM5q9E4jtfWytVlvnQ6jLuVjLRuyEkTs9F78j7cnJnjIsaLWkC4AJAxthuReb9wso7C5Z6R/fGtUTzDQJ6ZaCHcjHNTWPw3sgnv6dPaQ3gQ==",
                  -2109079998
               ),
               S.d("6ndKco2o80msqlUm", 2113331066),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.func_71410_x().func_147108_a(null);
                     var214.setUpAsCopy();
                  }
               }
            )
         );
      var216.settings
         .add(
            new Setting.Button(
               S.d("CT5mYRW+hG4w3fJ1QQ4=", -1874544675),
               S.d("tDdk3GT68Ipi/BkItDqCWqrt+deJK7IsLGv9C5szE0G0dDQxo5ksamBmJfuP9Y3SuvqNXyUs+PE4PX0i3BWLF2OwSo+astG21Z7EFAmzVFvjDQ==", -1966332755),
               S.d("WXnhjXJtYw/HuY+llEM=", 591019654),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.func_71410_x().func_147108_a(null);
                     var214.restore();
                  }
               }
            )
         );
      final Recovered_3v var217 = var0.getAutoLeave();
      Tab.Module var149 = var116.module(
         S.d("XLouxUOHUhjSFJeVDJZi3KOR/n0=", 1696303154),
         S.d("yE1xnF4vuXfMYfcLcGSfzRV1jWy3V/ZPFWx46e56HNVf4QjgNeiSMwnHSH8jQIZWe9ueT77F9gSziCow", -1054555359),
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
      var149.bind = new Setting.Bind(S.d("hq4wpAzmrV78st7h7+3h5+Fr9Wg=", -2053296908), var3.autoLeave());
      Tab.Section var150 = var149.section(null, true);
      var150.settings.add(new Setting.Slider(var217.healthProp(), null).unit(S.d("LopZ6U0J", 1462380389)));
      var150.settings.add(Setting.Toggle.of(var217.inVoidProp(), null));
      var150.settings.add(new Setting.Slider(var217.voidFallProp(), null).unit(S.d("TXfjvTOjd+EWpRJFlts=", -1484733105)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var217.inVoidProp().getBoolean();
         }
      }));
      var150.settings.add(new Setting.Bind(S.d("4zYeoDnlPOKY46XKE9ZBEe+wcK9CpbHMvgrt0g==", 104174012), var217.leaveKeyProp()));
      final StatusTracker var151 = var0.getStatusTracker();
      Tab.Module var152 = var116.module(
         S.d("cmlM/HzU/oJMYaUySZMLpIDC2LGCGQtPIqcXRA==", -43139103),
         S.d(
            "K/lSRCiXbgjfdDABTNBsEVcPqOGCk7v40epe6WH1XRQPe/i4G+pMvtVc3utBm9MOTbMJWml12Bqzr4tok+tJSBz7kglQ9wv1Zfft8z2ae/hmID0mEU1Hmy+fgAWHvvn2jys+RGZF",
            651683089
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
      var152.bind = new Setting.Bind(S.d("DB6m7q69B/Xe/kele/NT9hcNw/bQwrTNTPsR/g==", -918432624), var3.statusTracker());
      Tab.Section var153 = var152.section(null, true);
      var153.settings.add(new Setting.TextList(var151.targetsProp(), null));
      var153.settings.add(new Setting.Slider(var151.intervalProp(), null).unit(S.d("HJ3KpQ==", 159567147)));
      var153.settings.add(Setting.Toggle.of(var151.offlineAlertsProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.soundProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.showHudProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.onlyOnlineProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var151.showHudProp().getBoolean();
         }
      }));
      var153.settings.add(new Setting.Slider(var151.hudScaleProp(), null).unit(S.d("gQw=", 998709579)));
      var153.settings
         .add(
            new Setting.Button(
               S.d("f68EKhqj0NtRqzSNOqzOUoL0TWO3/yNY", 739796092),
               S.d("PHp68W/NOgW0CudlizlKlL51dFmEttoK30FUxU/571jrSNlxXzTDtdIT6y1lATlkfmwzO1LGYn5rKGn5PWA=", -1285675688),
               S.d("FKOn8HojRGU=", 2123138721),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var151, S.d("6wfcmKJgxYWkaJ+5Yp0sXl0kaCFiBKK68PZDLw==", 1206494417)));
                  }
               }
            )
         );
      var153.settings
         .add(
            new Setting.Button(
               S.d("/ykL9ceBu4Mx/glKk9+qcA==", 208886562),
               S.d("T64u2jTvDDQ8i0XFQOJ7UMRVmZmiJJQIGr5Mryf55R/uZQi9My0zE/ENfnOD4xupCHcQnE/aY8/mo/jPO1qbutnVFtuSYk41/1ct3HTTmGv4zu7Jb+TpjpXi", 1994668758),
               S.d("7X5bnQ6KTLE=", -1209498647),
               new Runnable() {
                  @Override
                  public void run() {
                     var151.showNow();
                  }
               }
            )
         );
      final Recovered_26 var154 = var0.getBedDefender();
      Tab.Module var155 = var11.module(
         S.d("NGkXgqj4BBW3HwwscGdqjUFGWsJ83PaW", 924668973),
         S.d("+mEWC1TxBGRTdTMF3YclRok31FVAvHiFnjIR74vZdT9juiDdPOg9Ci2gMpTx1FaiILElsTxYxnBOkQ==", 310791620),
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
      var155.bind = new Setting.Bind(S.d("FVnKzuV6FmviTSR4583zjUxASv9V4zQj", -1278410413), var3.bedDefender());
      Tab.Section var156 = var155.section(null, true);
      var156.settings.add(new Setting.Mode(var154.styleProp(), null));
      var156.settings.add(new Setting.Mode(var154.modeProp(), null));
      Setting.BoolGetter var157 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("ZYn+ifPKf6AgWw==", 792315380).equals(var154.modeProp().getString());
         }
      };
      var156.settings.add(new Setting.Slider(var154.swapSpeedProp(), null).unit(S.d("wh0=", -215923759)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.aimSpeedProp(), null).unit(S.d("hIY=", -1199399908)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.sneakSpeedProp(), null).unit(S.d("wUo=", 448876942)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.fovProp(), null).unit(S.d("A7o=", 679881009)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.blatantDelayProp(), null).unit(S.d("mTScSA==", -1411113565)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("UInuJ1/bv2skohGLZDM=", -1934469011).equals(var154.modeProp().getString());
         }
      }));
      final Recovered_1y var158 = var0.getReplayRat();
      Tab.Module var159 = var116.module(
         S.d("NoIyaizTgn7ZBPLyE2uB/9pD18E=", 2037625499),
         S.d(
            "mmhDKnmALZ4otWoj2GQZiB+s+R7M4sLXDj+iJXEJOEawzcq1CkpDx7NQ/qN9Dz5HfxPATnHaGctCsJCn5UHg9GogNvGVSYb962DhuR4OXhUUY1nY2DuFYcPnHeNFpF12hcAvjfIDT2EoSAYgXi+63Sj3IKXP0KOL5ewqbg==",
            -1475586636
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
      var159.bind = new Setting.Bind(S.d("3/7LmzUyMBvGEnTcabSA3sp2U1I=", -1940354055), var3.replayRat());
      Tab.Section var160 = var159.section(null, true);
      var160.settings.add(new Setting.Slider(var158.repeatsProp(), null));
      var160.settings.add(new Setting.Slider(var158.delayProp(), null).unit(S.d("j6jd4lYU", 1193915370)));
      final Recovered_2u var161 = var0.getBlockIn();
      Tab.Module var162 = var11.module(
         S.d("w30ge1CwWeXIduklksGpsQ==", 379235745),
         S.d("I1pcPmqn5sAUu/C5BjbNFPRsmW8R5YjST6o6PcZwW/QdN5iNCD3g3iB5FTgcKQNRaqYhCj/6kjd+1EyZuRs1ZGVsKlz99mG+YpZH0Q42bHpxwteZGwk93VwB1YkANfcK19o=", 1309075541),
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
      var162.bind = new Setting.Bind(S.d("9R8Aq4H9mZ9s9vtQY9VBPg==", -1308083196), var3.blockIn());
      Tab.Section var163 = var162.section(null, true);
      var163.settings.add(new Setting.Slider(var161.speedProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.requireGroundProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.progressBarProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.strongestProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.saveObsidianProp(), null));
      Tab.Module var164 = var11.module(
         S.d("ZevorBoWAWssG31cW9VPxoR/PLQ=", -907545765),
         S.d(
            "gKXyJgNSpycFQlmt5+NuQDMq59vZmLCS4qTiE075D0zcmCb/Mgc6iXkstAThqZ2lbIdrSg29zTtD2Spn0f0Wtc92MoEDx151JkyDxKgqhdYZ1toYMIOlQFZCa0VxuItwxq2nFyBhWfH0ZeBju5VRIg==",
            -42200309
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
      var164.bind = new Setting.Bind(S.d("pX0CUwRp8Y9NilpkxxTgr/n3eyM=", 1565635529), var3.autoChest());
      Tab.Section var165 = var164.section(null, true);
      var165.settings.add(new Setting.Slider(var133.speedProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.closeWhenDoneProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.scrollWheelProp(), null));
      var165.settings.add(new Setting.Bind(S.d("1S4mf3siAIGqpFb2u/s+19o5tbEhgeDOE3pBKSQeNRVuiKtl", 1260935488), var133.depositKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("k2HAxd7on/uWGi9RjRUlNeLmalr1FNr4MLYmeH0UqOA=", 1906033225), var133.stealKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("jCJa8wAL5eVAnknRYEH2uQtII5yA/1u3raHUKViMVpnl88BFRb685fmiD30=", 1772668167), var133.depositAllKeyProp()));
      var165.settings.add(Setting.Toggle.of(var133.allWithShiftProp(), null));
      Tab.Section var166 = var164.section(S.d("rmGyUhdFnP2cqA==", 811728189), false);
      var166.settings.add(Setting.Toggle.of(var133.blocksProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.fireballsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.swordsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.emeraldsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.diamondsProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.ironProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.goldProp(), null));
      var166.settings.add(Setting.Toggle.of(var133.otherProp(), null));
      final Recovered_15 var167 = var0.getVoidResources();
      Tab.Module var168 = var116.module(
         S.d("7NVSzTb7VlSsvjS2PBtxgNpgTMQ0BZDo6VFd2g==", -1437536716),
         S.d("MTkvNHytVOCBgbI9095Hb1JBp5NMTL8gXX/m2RECsoNgPGm+UZWfs3OpXxk9WckCDTCQ+gjqTiBdUY7v1ziK7OVww9kcFsi8j1RocI0rkIkoDbJr", 24752989),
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
      var168.bind = new Setting.Bind(S.d("zmlTyTQrV965/ZHuQg6V+5WWgz22eKxeYMkl2Q==", -654847818), var3.voidResources());
      var169.settings.add(Setting.Toggle.of(var167.bedAliveProp(), null));
      var169.settings.add(Setting.Toggle.of(var167.aboveVoidProp(), null));
      final Recovered_2x var170 = var0.getBlockCheck();
      Tab.Module var171 = var116.module(
         S.d("y2lgiocmuTvg4v6JPkQnYMPPoH7MCw==", 1324742786),
         S.d(
            "8VBJo5UlwQshXtmF1zCbcYKed34YkPXs0dEKVjhsYV/oRrvLnff0XnTxit4NX+1KTpsp0MY8frg2FvWS6x78ULIrwwvpuqzIrjirf6fiUj5SYo3zSTkUmzIMcNqP3P429LsiwR5UZLFv+VcJ+bXT4gezhqXCuaQ4DsFrtVF8MaxI67D+aFcUHUDghgrTGy00znXx8IqNjPAou67u41wvrIKmsvQ=",
            2120685889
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
      var171.bind = new Setting.Bind(S.d("m3V3k7Stre5bZPW3Sccux528G+HqDQ==", 1474998149), var3.blockCheck());
      Tab.Section var172 = var171.section(null, true);
      var172.settings.add(new Setting.Text(var170.queueIgnProp(), false, null));
      var172.settings.add(Setting.Toggle.of(var170.redirectProp(), null));
      var172.settings.add(Setting.Toggle.of(var170.debugProp(), null));
      final q var173 = var0.getPartyDodge();
      Tab.Module var174 = var116.module(
         S.d("BGUyMK4NKBpcpzTPED6tGIzmSte9rw==", -147062003),
         S.d("Yt2OQWSFXP8fKyqA5Gnr2rFjG11SqTeGMdrfcMES+cZxd8CxzavrkM4O9N0yPsHqN4Q43f/B4i8CPidADMfm0M4TzM03BGgWefzIT32B", -396753631),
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
      var174.bind = new Setting.Bind(S.d("4rRZIuJBdd8GCrSRvJCJAQprd51liQ==", -1117256150), var3.partyDodge());
      Tab.Section var175 = var174.section(null, true);
      var175.settings.add(new Setting.Slider(var173.thresholdProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.twoPartiesProp(), null));
      var175.settings.add(new Setting.Mode(var173.modeProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.emptyLobbyProp(), null));
      var175.settings.add(new Setting.TextList(var173.mapsProp(), null).noun(S.d("ecOKaXsz", 1087687468)).unique());
      final Recovered_6 var176 = var0.getRankBegger();
      Tab.Module var177 = var116.module(
         S.d("T/IClwd64Imn9WCGnYXZAkTI3g1yCw==", 985884667),
         S.d("3dG1c3IbMBetJu+EV2jn4NDs/0ue/YIW4UOyKyH3PB+NqwoKM8whKRDYKXhWAX99cAOigRS/7SX8FaAYRf21Er7DdxNzdAzdj+yb/brzBkjlBB2j5FA=", 1864116402),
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
      var177.bind = new Setting.Bind(S.d("H/g1MnAOt70Dco7Laj6WnJN1I1Racg==", -852788267), var3.rankBegger());
      Tab.Section var178 = var177.section(null, true);
      var178.settings.add(new Setting.Slider(var176.lobbyProp(), null));
      Tab.Section var179 = var177.section(S.d("hLLxvIzmfg9Op7bA", 1149221548), false);
      var179.settings.add(Setting.Toggle.of(var176.takeBreaksProp(), null));
      var179.settings.add(new Setting.Mode(var176.breakModeProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakEveryProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakLengthProp(), null));
      Tab.Section var180 = var177.section(S.d("zxBZbwU3aHAR7g==", 791484368), true);
      var180.settings.add(Setting.Toggle.of(var176.autoAcceptProp(), null));
      var180.settings.add(new Setting.TextList(var176.thankMessagesProp(), null));
      var180.settings.add(Setting.Toggle.of(var176.begOnGiftsProp(), null));
      var180.settings.add(new Setting.TextList(var176.begMessagesProp(), null));
      Tab.Section var181 = var177.section(S.d("lq3EU9B/OlI=", -1664329107), false);
      var181.settings.add(Setting.Toggle.of(var176.replyMentionsProp(), null));
      var181.settings.add(new Setting.TextList(var176.mentionRepliesProp(), null));
      Tab.Module var182 = switchModule(
         var116,
         S.d("ANajwNXaDpABNix7yMEINA==", -459603374),
         S.d("PNVLi/Z7co85LR5PVXLdeAZsUaOiE7IHZ/jKrfOI7ycMHCgw7LmEQ9DTBH85HTIi3LxvhrMWlA6u+wFkhfP7Rw==", 468163072),
         Recovered_1i.master(var0.getConfiguration())
      );
      var182.bind = new Setting.Bind(S.d("DKj0IgBQ1yoQbRIDEFTb6Q==", -1912342819), var3.bedWars());
      var182.stacked = true;

      for (Mod var184 : Mods.all()) {
         if (var184.isPart()) {
            addPart(var182, var184);
         }
      }

      final Recovered_45 var218 = var0.getGenTimers();
      Tab.Section var219 = var182.section(S.d("Yq58zlly5SQoBNl0ZTU1BJrWlCS6YbH2leaG7LBtDas=", -683838463), false);
      var219.settings.add(Setting.Toggle.of(S.d("WsV3ItOpuCy89TEnCxU=", 1546052892), var218.enabledProp(), null));
      var219.settings.add(new Setting.Mode(var218.displayProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showGameTimeProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showByItemsProp(), null));
      var219.settings
         .add(
            new Setting.Button(
                  S.d("LXezkJZoksDITTj8yzx29a7Ian4XBH4I", 558365630),
                  S.d("PVj1Q23UYRUyV9dtW5b2YbEubal9K2gqvVvXCG6lLwABURkn/HtrezHyz+YLE3QG", 2052279127),
                  S.d("srNTDjfyk/Y=", -207365212),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.func_71410_x();
                        var1.func_147108_a(new HudEditor(var1.field_71462_r, var218, S.d("27BvhhjYthOY4nk2WDq5TigzrF+3UnGnoMprJGGJjHs=", 1387375116)));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return S.d("mjhHSi5f", -588845340).equals(var218.displayProp().getString());
                  }
               })
         );
      final Recovered_2p var185 = var0.getResourceTracker();
      Tab.Section var186 = var182.section(S.d("HjQaci4E4ynCzVclZwjMvOA486PSa2btHkURZzqY730=", 1897043359), false);
      var186.settings.add(Setting.Toggle.of(S.d("BjF/fu38jx/F53aWHeU=", 1641313091), var185.enabledProp(), null));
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
                  S.d("/6ARcaPb49k+k+/sIMNwdDo6BI4sVqhY", 1481919872),
                  S.d("jc6wZ5VsJdp2cGgp99dAQ935yMGlfr+rH1nhA8yP2vJGFXc1xLmOXLnsUW1STF6KAjIDHlXy7AHo6Nbd0PMjKHOYRt+RXnGwScDinLfwt49+1L1Ywtk=", 338443115),
                  S.d("pQPBuBnLwYU=", -523881990),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.func_71410_x();
                        var1.func_147108_a(new NametagEditor(var1.field_71462_r));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var185.showCarriedProp().getBoolean() && S.d("Cxmne5lYg/AWcA==", -1910308830).equals(var185.nametagPosProp().getString());
                  }
               })
         );
      final Recovered_1d var187 = var0.getTeamUpgrades();
      Tab.Section var188 = var182.section(S.d("q32g3QYMJ0BVSbLYXUf81iGwm++SHp+WUc0=", 858983983), false);
      var188.settings.add(Setting.Toggle.of(S.d("cTBdH2OjHfrzFJs55T0=", 178394632), var187.enabledProp(), null));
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
                  S.d("MqVNaUngMa+B2rkxTw+0MTCjH/Tq/Mbp", -613033509),
                  S.d("osKqODNhIlBwXmjuo9o3d/BfiITHVLrCLChzKWq1TrI/fYRNc4Za/RaP71gOTxXit06ssiC7CwsyEVAp+XeHiQIpPBLPNyaxyyR4pYbTIdQ1iWr7DDk=", -1075104763),
                  S.d("ObBWDwDAhY4=", 1604350227),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.func_71410_x();
                        var1.func_147108_a(new NametagEditor(var1.field_71462_r));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var187.inNametagsProp().getBoolean() && S.d("Cfjw8sB9vdsvDA==", -844327736).equals(var187.nametagPosProp().getString());
                  }
               })
         );
      var188.settings
         .add(
            new Setting.Button(
               S.d("lf69k0u+ZqJs0XDsUQXpXFYUXt9q/mAh", -1118597457),
               S.d("MK+3CPU8Ymcfw9NjsDebQJkEUscsxq3SXswo6iy1kwo7fbGaQc++GxLyxMiQaJS/", 1140942783),
               S.d("2x9aTrPx9dk=", 1492552853),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new HudEditor(var1.field_71462_r, var187, S.d("/fANmkfyRRYfLAUn42gRA3xKCGoj8zEpj0w=", 1861319771)));
                  }
               }
            )
         );
      final u var189 = var0.getLunarSpoofer();
      Tab.Module var190 = var116.module(
         S.d("RXGwRGJjPq/u1FtUQgy+EHoWqC+EGt1rIAs=", 367823721),
         S.d("60ODNivfMV2CgNTI5XZmDEzcOFW5LDvKfe+zjwid6i1sJess365kbt3djmim3XEH8olufwtZ6TQQSwsgF+cqMSiK", -1691268817),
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
         S.d("ECcC949tVFM+GCuKHLdDY2endmPUJwZpkDM=", -111257797), var3.extraKey(S.d("kdpwKNtjwLvugRttTTgZHNjgZrfKjOVcS8Q=", 2132979454))
      );
      Tab.Section var191 = var190.section(null, true);
      var191.settings.add(Setting.Toggle.of(var189.showLunarPlayersProp(), null));
      order(
         var116,
         S.d("5QHfmXcgQ6uBCbTDG+M=", -101050684),
         S.d("py6E19q/5wqmjExq2fxaBtdW", -1137221543),
         S.d("2W82nzc/djr9Lfx7zgxXwuUY", 1525551137),
         S.d("9si+p+TtQJoHcQ==", 838881497),
         S.d("GP6gUoi+zd6kOiiIbbEw8A==", -1772464824),
         S.d("EksrD1OL+dMLXuurkK1Nx/N16Jypt6+YxVh00w==", -1661876354),
         S.d("b3u/kQLpkZSirc5p3dWSLKGmTZdaOA==", 632657282),
         S.d("AYiDYXwIGumlUMxCggRfltyhbW5HqQ==", 1122820614),
         S.d("zpef+GB9kLmj1oaCHEy+2Uc1Ym4=", 1531036507),
         S.d("/CM0cOv1GOaT+NYr", 1849928720),
         S.d("7hUGeK+YRF6E0rORTmE6VEGgdQXiqwDKN9yQCg==", -919900024),
         S.d("sU5cxyZO4VMVb17k/uheQURZVzE=", -987102988),
         S.d("4XLe8dI4pJmhy14B6dyMHCkg3RHQ4Q==", -1851150180),
         S.d("RWyxdmkMf5mSpWvyJoeL2RYfjIycWQbqtGE=", 1662045575)
      );
      var1.add(var116);
      order(
         var11,
         S.d("3KRB4Qq3gpAQT+rZ7aO/rUIk", 1534653571),
         S.d("tkt+OmmLgkTbAFHdeLXTPNRy", -884904161),
         S.d("Rir8wLEy0Ds7cZJDeR1CeA==", -1371671533),
         S.d("Qt6i4NsNoEcQI1OqiM5QPJAntNA=", -951455863),
         S.d("J29XllJE2JMmCYBc5wt6QQT3nb3r0Clr", 159592512),
         S.d("uuE24trqkS1aw7+dh3BlR3HpeAzEsw==", 1964329434),
         S.d("owLy8GZLE8yhV3xtSZOvoyhutw1SjvVpFaVomSxpFXHA2w==", 771043242),
         S.d("soAlbW547VmwC7LzEYzkA7W46qM=", -2142516668),
         S.d("AlWC0IfEQjOLgDNv", 1602298017)
      );
      final Recovered_1c var192 = var0.getCosmetics();
      Tab var193 = new Tab(S.d("XAw8ekAqKJalesw5Cu3BCiry", -1045132466));
      Tab.Module var194 = switchModule(
         var193,
         S.d("3ZNBLA0p7Nw=", 1092966108),
         S.d("r5fbILwmCryEpu92/h1mqesuhjkCP0FQBpDGLCKorCXBuILKNySglInt22zUZeKSciouC458xNlfoFOA23yp+2Lru36LK2EHpHqttWZ+Mq8=", -1684923106),
         var192.haloProp()
      );
      var194.bind = new Setting.Bind(S.d("EQ8KVKwNc98=", 1428813930), var3.extraKey(S.d("JoZ3Qfou5Z8=", 1661474754)));
      var194.section(null, true).settings.add(new Setting.Cards(var192.haloColourProp(), null).art(colourArt(S.d("gYRBPQJDa9E=", -1731367765))));
      Tab.Module var195 = switchModule(
         var193,
         S.d("XP8mzG91obfjRoL4jOr0Hz6ja5rFfg==", -1397307504),
         S.d("Ob4rnsOgmJseqqpBOJyFeV7Id6Zeh7DwliNoiAhVUB7t+kgya90q1CptxzOHUbJieKQBXJIO5Z/dIpGoRtLCo6C+2Rs6aUZOI2jxsDkh+VJK/zKsC3EyOw==", 769626456),
         var192.wingsProp()
      );
      var195.bind = new Setting.Bind(S.d("7xgfY5GmgNEulhJKgppy9oTOwb+OXQ==", -403907812), var3.extraKey(S.d("SBDKFLPSkR7zgK9Hb/XB1TBYJ/5ZSw==", 2011737303)));
      Tab.Section var196 = var195.section(null, true);
      var196.settings.add(new Setting.Cards(var192.wingColourProp(), null).art(colourArt(S.d("KNrHHb8u+vA=", -120648625))));
      var196.settings.add(Setting.Toggle.of(var192.flapProp(), null));
      Tab.Module var197 = switchModule(
         var193,
         S.d("UrbH+ftpiqCp+IbNdk1u7A==", -689546633),
         S.d("HhAzwlWvth8O9NoPNW9udfq1mooiIV8m96coLa1Zs+wjpt00O0IzDN4r1aCyhPqlUQzSiQ1xqh0yisyWc+c6A6CqaPtJZwrdqP9r5O2ynRR3ig==", -1483490650),
         var192.earsProp()
      );
      var197.bind = new Setting.Bind(S.d("qZFwEuIjnBhH1vlaLLDcCw==", -147942324), var3.extraKey(S.d("k0lG4orq7Do68gIHhQA9VA==", 968319660)));
      var197.section(null, true).settings.add(new Setting.Cards(var192.earColourProp(), null).art(colourArt(S.d("Ygbz2Y3/", -318941259))));
      Tab.Module var198 = switchModule(
         var193,
         S.d("2ARXm6va", -1488429291),
         S.d("Z9saEf+9RsbLFI4MoYdCzXuTFqs5bRvgYRre66jfRhqMeaZD0aC24+0ey10jvWPoAtD3cB++8MqrlWKl/vzOzl3d6bYuspVfUawxO8jQuGs=", 669416667),
         var192.petProp()
      );
      var198.bind = new Setting.Bind(S.d("ZGvvSoNi", 838892092), var3.extraKey(S.d("u2I6iAdX", 1019086513)));
      Tab.Section var199 = var198.section(null, true);
      Setting.BoolGetter var200 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("XbiBvmeRXhJBdg==", 1395392706).equals(var192.petTypeProp().getString());
         }
      };
      var199.settings.add(new Setting.PetCards(var192));
      var199.settings.add(new Setting.Mode(var192.bunnyEarsProp(), null).shownWhen(var200));
      var199.settings.add(new Setting.Mode(var192.shoulderProp(), null));
      var199.settings.add(new Setting.Slider(var192.followDistanceProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("0kyufXzL2H/fjeqW", 2092395777).equals(var192.shoulderProp().getString());
         }
      }));
      Tab.Module var201 = switchModule(
         var193,
         S.d("eL1O/OcmbvY=", 910957255),
         S.d(
            "7ee28bEh+HXLYg33zPe4oo3lVj3cHOW8Ck74st3OPQNoR4SLDN9ys6Xle8L7xWXaLcmNF4EyWWYoClGCq39unPbvmmIhk7N8RUpBw6Ok4iPDxbusxfPnOS1NK4YzJAqpvFd8Qx3orsdm5He3LcZ+XDoaFlAJBPVUHBARhO+ZQJKijka29Oe6DYO7phdYCC5IncU/6Mr9ecnh+CtLM0Apdw==",
            1504493613
         ),
         var192.capeProp()
      );
      var201.bind = new Setting.Bind(S.d("2GXeLbuVFaU=", 1345737915), var3.extraKey(S.d("gQELpD4GeKQ=", -1084932904)));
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
         S.d("JNyZbfvKwJ12fZbGVeLzp5fJKHdXnVKvxNlhLgZK", -1300074420),
         var0.getServerRotation().enabledProp().comment,
         var0.getServerRotation().enabledProp()
      );
      var203.bind = new Setting.Bind(
         S.d("VyE3sPjUx9sOmtQEH645ydEYsBkAL+5IFbdwhsev", 1383241204), var3.extraKey(S.d("Jrofv3sCOUXiJwCRQu8lLvmXo0mg9f2fMcE7MiOZ", 1482988077))
      );
      Tab.Module var204 = var4.module(
         S.d("t8EyN12MESvQikGImKgJIMNuDA/pww==", 1956860595),
         S.d(
            "ESqkWGbh7lbdXehEuKNFKPgTEBPyH9uTE61Ca/l8MUdBvex1BHZR/z8Rz53dB5Z6iVrCOVUu7bHSBgDXH+EkqJWBYeXw7Tnkc7KKnfhoacpSOO6IZiHoHK9DgGUhVUtcIREIrE9Ye5siUBz+c944b3MU9jGK6F5Eb21IM8TfiEsJh4R+nfewPZs+1QjtB8mc+UYNCDGf/U87A0VPb9U+RhR344I8TYFwJCBaK7m4pmc=",
            411106600
         ),
         null,
         null
      );
      Tab.Section var205 = var204.section(null, true);
      var205.settings
         .add(
            new Setting.Button(
               S.d("HpzI2rYMIjARBKb91O6K52Ma", 1457594722),
               S.d("hWYyHO+uX36cLXXctdVjBWS3Q9nkPPb0ukPiznra", -213284027),
               S.d("XrO5um0WwiU=", 1306734713),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.func_71410_x();
                     var1.func_147108_a(new ChatScreen(var1.field_71462_r));
                  }
               }
            )
         );
      var205.settings.add(new Setting.Mode(ChatSettings.get().popupsProp(), null));
      var4.modules.addAll(configModules());
      if (Uninject.available()) {
         Tab.Module var206 = var4.module(
            S.d("SaLWM1qCYFfroZHlhaE4TA==", -227750698),
            S.d(
               "jaEqmqJUmgHC4V675Tpm5I8YaDHNO1XWShtgym1RWVZURCsU7p5CN2b+JA51lSbr8zd+r97bAU2UyIEYSa6V4p75vDzIpL0Uh370o5FDbPBy3YH3oCLACFE7JNxzPG/OK+7tyGYWILXtR8Y8vOjn4V581AJPndYeWgGpcX2vH+1t+igNpxXcMdU4iSEFssNbRgpNkvLgDao7v/zIznwwZ24ORMo7c3lItvupNDI+1cuf3TdevU6E6mia3OdopQ==",
               -1227136546
            ),
            null,
            null
         );
         var206.section(null, true)
            .settings
            .add(
               new Setting.Button(
                  S.d("ORcVBJPsBMrecoDoQ1yr7g==", 1037776395),
                  S.d(
                     "BR0HDQCipIVkjlVBD4F7xepA6yeR6jTirNVoojz2TtbjNLKThVmJ7L3LhLTzuVZb3sItXpJf/VhbeykNaI/fj3IgDZFeIk9PwnreZV5gKJHEq1ifmrbLC2eGxaJKqLDhGctbCWqvaChw+OD5y04LJXQgbM3XkCQb0p3bvQ6R/I6KuIaO5BoBKx8XSDooiZTEqWleuOkom4BvLcr640ybbvtq4V0MSDfg7CYpiI515AeQrfKp4/8lJwy2QhuaOhcSrgsxIK+TETbtE6rIfMGD3EnvS22hrpwHuiUgLogxWmA1KRfHJHNKzxL+zKDNRTtKr+1TbD3PMNC5tqHEiiMuVR3fgS3c5VQjRNiYnrAMa0gEHr4LS4o9K2oSllfrhoWZyUYHBWl6Vo/eA5tLTwOBlYZjbcsw46E2EPI=",
                     -1243803669
                  ),
                  S.d("/ieuzsyMZGooEVtSv4fFEA==", 1999329294),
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
            if (var209.getter != null && !var209.config && !S.d("VbzOFlI8piX/1hEV", 1700920053).equals(var207.title)) {
               var209.listed = var95.shownProp(var209.name);
            }
         }
      }

      regroup(var1, var6);
      favoritesTab = new Tab(S.d("/hPmMYP9eTjEzNfPhheJgXW0", 131649720));
      favoritesTab.aggregate = true;
      byte var221 = -1;

      for (byte var222 = 0; var222 < var1.size(); var222 += 1) {
         if (S.d("if5D9norc13h9lhk2tA=", 1319307105).equals(((Tab)var1.get(var222)).title)) {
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
            if (S.d("1CZOGvMN6jE=", -11761299).equals(var0) && S.d("Q+fERlm5vf7CzaWdX2c=", 722294803).equals(var1)) {
               byte var10 = 16;

               for (int var8 = 0; var8 < var10; var8++) {
                  int var9 = Color.HSBtoRGB((float)var8 / var10, 0.55F, 1.0F) | 0xFF000000;
                  Draw.round(var2 + var4 * var8 / var10, var3, var4 / var10 + 1.0F, var5, 0.0F, var9);
               }
            } else {
               int var7 = Recovered_1c.swatchColour(var0, var1) | 0xFF000000;
               Draw.round(var2, var3, var4, var5, 4.0F, var7);
            }

            Draw.roundOutline(var2, var3, var4, var5, 4.0F, 1.0F, 1342177280, null);
         }
      };
   }

   private static Setting.CardArt capeArt(final Recovered_1c var0) {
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

               if (S.d("tpM4+rKGPPxt5qWD", 1192080458).equals(((Tab)var0.get(var6)).title)) {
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
               var11.section(S.d("rveEhoB6IiBI7UnJ+U/FeQ==", 1607927694), true)
                  .settings
                  .add(
                     new Setting.Button(
                        S.d("nUJm/Jc06gyeoqiSnT2GDSmiMLTGEhL4", -2023989532),
                        S.d("wxApVElxx7QKg9Ywjrar9N194oW3hIUDMVIKDr15eKqCXLvr/PRWmNU+8N9GZ1u9kQTG6XguV47Up6USa10=", -1239240161),
                        S.d("9axhyQ5KLM0=", 8435590),
                        new Runnable() {
                           @Override
                           public void run() {
                              Minecraft var1x = Minecraft.func_71410_x();
                              var1x.func_147108_a(new HudEditor(var1x.field_71462_r, var12, var3.name));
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
      var3.settings.add(Setting.Toggle.of(S.d("6ioa/dt53QZrt+20RrU=", 768568417), var1.enabledProp(), null));

      for (Mod.Option var5 : var1.options()) {
         Tab.Section var6 = (Tab.Section)var2.get(var5.card);
         if (var6 == null) {
            if (var2.isEmpty()) {
               var6 = var3;
            } else {
               var6 = var0.section(var1.name + S.d("QzqEPvd0", 1878983906) + var5.card, false);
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
                  S.d("nh4+gwW8JJ4VRy78UOnyJA5k4gbXWVqx", -1682404884),
                  S.d("62vtGT9+4XBLhPfVGOq2yY9xPxHfS21K509uHq4Bjuo=", -1095429048),
                  S.d("jFLsSBzNp7k=", 595746218),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1x = Minecraft.func_71410_x();
                        var1x.func_147108_a(new HudEditor(var1x.field_71462_r, var7, var1.name));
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

         Minecraft.func_71410_x().func_147108_a(create());
      }
   }

   static void rebuildForTest() {
      rebuildConfigsTab();
   }

   private static void configResult(String var0, String var1, boolean var2) {
      Conditions.message(S.d("/9dlKJO24OnHJN0yct4=", -932926102), var1 == null ? S.d("E2PROA==", 245810661) + var0 : S.d("Ha+SBA==", -1847676449) + var1);
      if (var1 == null && var2) {
         rebuildConfigsTab();
      }
   }

   private static List<Tab.Module> configModules() {
      Profiles var0 = Snowy.instance.getProfiles();
      Tab var1 = new Tab(S.d("3vTeaZpfyDCYaoOMDEE=", -725677031));
      Tab.Module var2 = var1.module(
         S.d("QShb1GPxCTnf/nUss0c=", -1624644231),
         S.d(
            "9xmAHxKZBIxR5qpwZ4leCvzuiAnKPdWbhtO7+afZYjn1GQA+WlmO6Sp9e0Svr/hsh54gK19dfmp8nL3BJPeTkwwZh4BIScge1CHvAYyCYSAf/XzyQkczjUp4Ts19i1j8KJUcdSHchixZZI/c",
            -1457859954
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(S.d("Yy5atPOte57nTqBDV50=", -992295698), true);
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
         S.d("Ltg3WTAe2NyIo6uD+y4=", 140225804),
         S.d("2l+4aDfemXu6y3UR4tahSeWR0mxHPQ==", 444142196)
            + var0.list().size()
            + S.d("QdvyJ6/PVQjW6trF7X7WRoJ1SPtMfEK6d+eBZcdfWSusLqVsLlq467TgWa7WRHiQjy0YALKA", 1653192489)
      );
   }

   private static void openConfigFolder() {
      File var0 = Snowy.instance.getProfiles().dir();
      var0.mkdirs();

      try {
         Desktop.getDesktop().open(var0);
      } catch (Exception var2) {
         Conditions.message(S.d("Z0Krc9juKDlrd+r77b8=", -1291817940), S.d("j11R24XceJPxao+eIR1KXrAcyZ23OdI/ZZQ4UgNPFFgBnQ==", -1416605185) + var0);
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
            if (S.d("DbpJQ1lbaAhF7Fn+hfQ=", -365271405).equals(var1.title)) {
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
      Tab var1 = new Tab(S.d("R37zdr3hw7HHtkmPpSw=", 1205664842));
      Tab.Module var2 = var1.module(
         S.d("qeA9XhpbkmZ9dtZ53KBiPSzxJQv/4OOHxfUR3w==", 1926747492),
         S.d(
            "v2zMv3e3U9xPs+BCo1jqD9Xzloycdb1R40ueTwPaE/BnGAoYavmvRHwqwU3fZ10qlVspKb08F4pju9axXO+uVU+k/2rLiNfpuHxSMqJkOiYZFuggEwlanHKgSQ+EvlGs+xRiQTEkM+DW0m4633MGjw==",
            -1528609982
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(null, true);
      var3.settings
         .add(
            new Setting.Button(
               S.d("YlOw6IJ7xBVpNOBnruOMxQj/1ybzf5xqgjxVfw==", 639907708),
               S.d("+fwYSql47Qo5Bc88mIkpaZV5XwE5PHEHNcVYAjNy26hUNAJTElc1oY7qi+yTh8esOzQ8mnu6", -848369749),
               S.d("rRFczaNJE7fGv/Vf", 1538272963),
               new Runnable() {
                  @Override
                  public void run() {
                     int[] var1x = var0.reload();
                     ClickGui.rebuildScriptsTab();
                     Conditions.message(
                        S.d("MvjT/FmeNUxXDZmakyM=", -1167026114),
                        S.d("xGlrXA==", -48422714)
                           + var1x[0]
                           + S.d("0ROX4f+GUFCPXDZmQxw=", -2030362736)
                           + (
                              var1x[1] > 0
                                 ? S.d("CbTTvUg3IB4=", 2014876747)
                                    + var1x[1]
                                    + S.d("XHnxcMUZNWnRtEHkgTYjcxGDBdPO6ZQ+5PnqvHjpM5pyU9GJPQuLKDQ2fhgngNxu", -1868630962)
                                 : ""
                           )
                     );
                     Minecraft.func_71410_x().func_147108_a(ClickGui.create());
                  }
               }
            )
         );
      var3.settings
         .add(
            new Setting.Button(
               S.d("YygGPfRHxOsEHaMDAIVMrqino9funOWRHJOBgg==", -831270419),
               S.d("Ekf+QqOQFY+4hzJwvslJD38y2BEZPV8QdfKvF4sNP8MSn51b39mZVVJeXsLUnZkKfyY8M4wYhAS+v8k19GQ87xrejYkMN/cB", 1026005806),
               S.d("eqDQNNF8t+8=", -1351737028),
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
            var6.append(var6.length() == 0 ? "" : S.d("zvg=", -1664292782)).append(var8);
         }

         if (var5.isBroken()) {
            var6.insert(
               0,
               S.d("5i8wd0/zcI9jDHjC298=", -624175855)
                  + (var5.getError() == null ? S.d("O0tSET0nhCoTOT8pG3NWpg==", 487550752) : var5.getError())
                  + S.d("AsNWchR1zQuIGuaIMXX8JDbAJkunAbRm+PJjFGqL/5jPNaulvf3yYeW6qnHfUqwG", 2116949374)
            );
         }

         Tab.Module var11 = var1.module(
            var5.name, var6.length() == 0 ? S.d("PdH4O59M7UtgwBpjNjz+jGfm", -1318647360) : var6.toString(), new Setting.BoolGetter() {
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
                     var12.settings.add(new Setting.Bind(var5.name + S.d("Ve8=", -181451216) + var10.name, var10.prop));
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
         S.d("zS1y2PxzBDD7iBp81D0HHg==", -840553047),
         new String[]{
            S.d(
               "63q8NowIgppS4stGK8FW9MJWYMnKUwt6PlpkrX5334nJhH1AJabTvIj9IXzaMqaALiw2PUE3G/7kG5N+01wb2efyBJ8gaZQHsn1mCF8eU0+bddH/z2yoMlpdPe4fc70S+yqenucTsQSrZcUkqQZJGCX9WAk=",
               -1234523887
            ),
            S.d(
               "moLG7qd14tZmXN3RAcuDqTmcdyCnnU6N0RufagEE4+Oy+O4yCB8q+jMUZV8Jr0uMyZfI8PsKZNn1atyCGvOJsXurWFNkechxG72MrWDGmbfdVvjjQQKapqKAmsYFoztls/Vyheq17Dcx0CmumzplYwohg30Z4xZ4Er6TbbpeGPxAAOx1Q8tmk+yAD44+uQkpw/YrdZLm",
               1833410661
            )
         }
      );
      var2.put(
         S.d("Fl0ZTEYU8XPqxetGoysS9KEv", -1041977106),
         new String[]{
            S.d("JCFNueTQIurzT2W89Ph8MDvnwYUhXebmuWdrrqe3J/kM7g4mcyJSzIXdToLbqpurq912wpgvYgYRPSN5v3B9hKziuvAZkbh8GJQtVbf1ST8kRbVXCKasky2uNdJYOQ==", -1223084638),
            S.d("yjEnBqkEyWZo1Ubk8ybAYCh3rO69LWsRmPehyedVRYej31k2DNDPq+qacM2Js1mtW3M4WZOG2soGRA==", 651891083),
            S.d("nhSF0JcTc5U4PE4a1IZg8wM8lt4xab4cLkHafKT+o9DiMJKB8+s=", -426997373)
         }
      );
      var2.put(
         S.d("H5nger/xg2h6fhNqtoq7g3JBF4w=", 594045447),
         new String[]{
            S.d(
               "8d/cLcysVzcuaWzaN622XOI7m4yoH3khvIVoK4FWT8ewHOAjNFZgzTHsM7mmnQtHxN2MTj6vkVm36ygwWie49jGppFR4rFrgalqT2oGMg2wwoYPuuAruNd+ahteYI4kQaRI=",
               -627677111
            ),
            S.d(
               "a3XtfAbM3AYUtoTX8D+coR5tl26iFLBDLsLERhQM8+29JXgOYZX1tZpL8bHyMoks+YesEbAWh4QNTQwpaT4Wa1jp69q6arKrkJWJjtGUD/XzRI33BA4FJ5dFBkhoIXiOfM+FmCj5v348RIgVo096OWYHkELN5XRZcvY=",
               -36116598
            )
         }
      );
      var2.put(
         S.d("9tR0/9cVP9iuQaH1JTWtebw6EaE=", 1652104398),
         new String[]{
            S.d(
               "9ZW1s7WaoDCyup6Cwvrdvj2oA1ncCUt/5qccCtXJ8iXn8U8IT+i7kRgQoF6u88Y+gLl0hKS9W69laFkEDX10yxQcC79iz/k+1LuJhRa3E90vNV8lBIa0x9M3lY4xEwVKH46Y+lscJ7Rz8VcCSgQCfk+DbXgIPCY68U+EjqMO+fklJXLNz+F2rv++8MVZY+HA3mEkLyDBXr8InP2sxX4M0V90LDiZzFg9756xhEUOCBY6cmNRs2RwrAi1XD5KOlyCBmy3AS+vBMf6kPxQ5FhGDeMCf9w53TZgKrSblQ==",
               841466243
            ),
            S.d("5M8itaxthWsoAkmmAdwz2dkL0DZomoCWaTjq+Mf7KNA4ZOW75wGe/T1xqr5ugM0lu5kVsg==", -561299096)
         }
      );
      var2.put(
         S.d("ZigWXzLfSf7VOAdgKwAlHQ==", 412993036),
         new String[]{
            S.d(
               "EqHIHxf1ePPaMbu4pZ8JOycIuowNvO8dZT+gu/BJ3W2Ottp34z9bDykPAmCUnLwFPQzTuCv8/QlrPyPNKZBP/O+ikr00LsYR6SkpvgY8zq1Sq14Ep+f3hWoGACZkHxDgj7mGEka4QRVjNhQLYSi1Hv1oaLJ68d34eIbu7fIiIpP3zg==",
               692615981
            ),
            S.d("tYI6hE5KMwzr+x90l4osnGLXiwZ5bM9a/MaoyQ23cyAblWMki5Nl4me1jia3rzwjuOI=", -192895960)
         }
      );
      var2.put(
         S.d("9ZMO8iK3SWzX9bO1kPx4bN2ZPGPuU4XG", 2134560182),
         new String[]{
            S.d(
               "W2WF6fmDWRcfOfmKmbWfDFmVaWX2gl4G7cGFGv/sH2a2CAt6Xfagn7srIeXhcg0eqamUnH+qw6T0lQ7QPKLSp13ov5lYHnF+xsJU+rsKPeAI4N1wIkmgSwiT44HelbRLQ6GRxamAz+Kemzw3Euu+3I8oQ1WDaXBQGi8T2ixTbcNNvfyoyBuJLMrHpjUCV9vbzpkw8xsbC8ayW8nm",
               -1830089987
            )
         }
      );
      var2.put(
         S.d("FYA8URp3gEhpUmKv", 1208976834),
         new String[]{
            S.d(
               "M19KWm0emSQQsjrr8bX9VQ3VO2PBr1mvtGpSjogaNcW+WP3x8LDLuumJk7kBgejs2IVxnqRISroS72/JQDeJZ4k6VXoEs2c+uvKDrWvdnZvZLUSP0sSSWAchmQ+e0ZF2tW7wRiZyo8tHorIWY6PFQOgo",
               529883184
            ),
            S.d("sKlgKizjssX+NRveTurDdqOj5ebIW8mgGd6vpkZsW5obLXD9rVZoxq2/oByudSVzr+d0YwaHDqYfrogLAQ90tFZD6HtvbY6OCaHsWEmfQaYxjUt890i7d1Cx0qU=", 1506943868),
            S.d("0CaVQzwbX6T5qFpy0PZFq6cm4a+5O6bJ1L/1WUQ+6S0JbA==", 1997835537)
         }
      );
      var2.put(
         S.d("E34W2CSwP0SZqZAmY8WQDA==", -1676099288),
         new String[]{
            S.d(
               "5vWdssqKFFvqv8w7uXWJv74dGbqsE6YlH56Q0jUKUOiUnTOLsgHt+ua9hnFxEbMDGMAk9vkwRRdu+yA7BCtcn5U71Gw2oHuJ97t6OkJ7dPQ5Ekh3N21Qe5zIJS502Ul4BMpQMXYMWS38lkzvXuzyhikwUC9Y7UiARfLHXQ+xQU4=",
               -162823876
            ),
            S.d(
               "1OQMR+CsVLS75FIP8A3TvZgxG3DRCc8xfL+CqgfSx3fhhqw1m+EZTtnJSRcZ1jHWelInRCvZnY28B2vhwPGKKsS/OfDHkftW3wkLMVcCmaxdRg9QKGpjq1uZpyQbQ86krg+fjsa1yNFhNO/uZOMQbVUQOFgAMx5O06X1e6y4lzw+kRRgw7/qPLgLxxxN2NunOBg=",
               897139067
            ),
            S.d("ARVQWuvCVNdG5VbYTjcj3/fFPGQTTAzlcb2e+B82cOIVmkmoiv2faaCwaHHbN4cw8VESiQEtBff7JkdPMjKitjIj63TxZBCQjF8y5w==", 882924244),
            S.d("Vf9UFfnBp+wJEDSzVG1sE1x/xqKZdo/JwvQeGK3nccypH7lbPsjA/tVKEco=", 1493477627)
         }
      );
      var2.put(
         S.d("kwzZqLs94DGd1Oh5BZMURF5g", -439879800),
         new String[]{
            S.d(
               "qhwt2NDxMLKbWLSqV5XpceIClGgBV0vYKrP399Ha2XucT/xozkhJtpMrXZRfnaIItD5onZXT/MO6+NUFI1u/YTv8I8MMhdIjcHeahlPpfVhZCX2boHd7eL4hz5U3sahaMRYZXxp1a6jsdEcBtffQFrN3LHG4QrmJ+htr3oYFHCfLUQAf1JMntDVXidT8gLlYh+Wr/hMo2i9VV6Kd8JXp+QEoUF+nkYZWlmlzL2xmJfH0+jiEQpPe1g==",
               1800960012
            )
         }
      );
      var2.put(
         S.d("DM/19supa/AO/IVjUharhoFTDEsMoQ==", -331688194),
         new String[]{
            S.d("h+WhY9SwQZjBiJL02M4PyumPT+Lhp+6YRcb1jDEzK20SwI86ruTMoy6kBsXe9nBI6nJg9KwmaIC/zxIWRY5TU3iP9c3/NjChHhZsMbGt+izRKO8uinmFpDch", -1499646052),
            S.d(
               "pf8swwWWRPk9prZxLOOxIlGHQX3O/AjDfcp4vWimyCBD21UdzcGnaK0efc7Kt2g7SKrraa2UErAusdetvYN2gIy7Bmsg93c0wLAKbdwX40WlX5XibjpNQ9QqGidwbIHqM/W2Vg==",
               -450232737
            )
         }
      );
      var2.put(
         S.d("yppZSWzcj50YxHui2TD5yDwQf2r2lb5C8Tg=", -1624719223),
         new String[]{
            S.d(
               "oAMUHK/qsVPsM6MC/tF9ouf784h15GByKc8H2oOirwSi0x1fPc0tuFYruEhV7LNCUE7wUMHNT6zPbpdhEjErBqPL02HtHnpci1JzUlieGIHph3nQvWmOe4rYFIiRbBG6YrO4IMgvY9JQlpX7QqRRww==",
               -69220853
            ),
            S.d(
               "WzQGv/Uw8U7CiiLyrQfK9KiBx+iozLjx1AzSM90UORboMY2O5kyOd8WfObKpLUOtaNNgQEHDkk/37beI06e//kE7VDxExg+8NQU3Wpt2jGiwlt/47HjwUGU1QGTKMIGJ8HIX75noXWamjQTQrvM0ch9jtTnLDZxM6HYKWRHXWr9HdQf/",
               217294389
            ),
            S.d(
               "Iy+hspaUWOhYUgEl7KJXSlWraVERN+1FIE/7iaSf+0zDYTORvRMaeFBfRbcV6jo78Thd2eXfaBPhu45BJszh8/zMgesAqD9UoPXnaECH+oKp/PZa6KH6L0+hQi3DkYRsSN6iqIYRleNaxYumWNvWYS/6KiSSSZ0K",
               -1268156976
            )
         }
      );
      var2.put(S.d("y/F25is8qqmNrTKp", 308782827), new String[]{S.d("3/iotzP3+YgYizocdxBwZ5uaVvjbOxlrTEVAzn7yjej+Abo+4BQMfrO7uUISXw==", -1425137397)});
      var2.put(
         S.d("HCFUYJxnnGKVXrQgHPWmfemfmko=", -1991530246),
         new String[]{S.d("zPntGQEqC8SgHZydSsl7H0m44ZBTJOKjVEueS39P5C4lEK53bC7JzntIpl+YHWOls1iBxUy6xU7pQ+ZS9XCjjoGapXdpsuwG2XqZJA==", -1554734175)}
      );
      var2.put(
         S.d("PnU9/il3DNi7yCFvyYIEFHq5", -760370764),
         new String[]{
            S.d(
               "kGzG52a+pIEtOZS3Q+izA2kRad5KcY3ypfPT6PtA5Cy9He5ESnPRqRdKXO2wcdhHabu9Sz3nN3TyJPZrGg2DMmXXtFqD3D/fcs+arfUr8lGLIiDprH4KAChdXFf9Q1lDR8Q0Vi5Qm6j7kw==",
               -1645887050
            ),
            S.d("57rqpZZ8gNQZObbbSgv/M5FseVB+JNddPUWzR44aG+1muzHryhU9ACJNl9QsnIqvGej6u1ql8lghsslavQHOha+UFd2sS9M83Ddy8kiCsoGvnw==", 885500850),
            S.d("PHXk9fpFa3+WXMstUVLZE4cnWcgDYu3NtpNWaAVEbn4OmjuLw/54xRwAEOikWtjlUE+TKrhfsNW19XyHTQTrKy2P", -1997238397),
            S.d("AuMlWW1mEfpbT0qSjtbTng2cXOh/Ne4muzHuYvIfZ7rLeB7Xe14fI0GabN2zAIrmfNRw8vac2e3/GjDia4N5bAhR", 1378890767)
         }
      );
      var2.put(
         S.d("ZgLQsZj3N3ghmorSae7XYl1b", 1550531523),
         new String[]{
            S.d(
               "S5s/5WTNjhmMuFNF8pBD3kioZzI23tAzen9x94va1GyrkJ9xVh1tAxgQW9wQWoHgmw2SM+ANHHivUBsrE5B9tnZqeNbdReiJmMM7/1PRLl06is6P9lxp8ZwiOzRRZ9TVFWo3c3LODsG5d5Tw17hohzrl3srBYdc6sx8=",
               50188917
            ),
            S.d("BDYrWnVxm+ICilh5UYgNKW5nvpJFRsma7Q+/X8/4C8H7VfJaBFT+2tsTSa9aCIc4w+5mOGp0w6MxluO5RAgUbg==", 1952345735)
         }
      );
      var2.put(
         S.d("39aQhRTi0zavGSMY6Qv1Svrj31OTpp2C", 2120652340),
         new String[]{
            S.d(
               "VfSqE4ptFXwFjduxdg4tyqzCsdwGfzvtt5PAo+xHUECL7Kc4LaD/4GM45K47IO9XBpHrsFkMA+5ecQEZ/0rTSRMXWH6RVDhu6DafhHoCDydc+sMTad3O6y4T7uLqUrH9Yr16Osx6Q4QFISLDQYdoD7SbqY5kRSHQKEA=",
               -501254279
            ),
            S.d(
               "XTD45PG0Ac8vAm7pSFvshoSeDRurw9Bjuwa9DBTfPV0zgYF1/ewFdTotjE7+HiB1ssO2Afs6VVCY1gihDiTHVtnq8nDToxeHFiJ/6o8rY7X+7yIi7uPLxMdSUR+7ly8G1GsTkrhNwNkhxGmWdeiH9TN4b36PTQ==",
               -220872009
            ),
            S.d(
               "2ThyTeMlQinuK40ScONDEV3xn/NQvSfoZ0YlsTFiu+CPQnIhmjnqcGSa4iibkHG5W05mLvxfPKMNnLNIfMifUhTZvtcGD2S0/kbZubDa2K1HlRRtTTkqEPNcw4+hxz1V3nfYatWXW9XqhZ6wwWOg8rdRLxwOVMIzeEAzYwc5vY6jRBPlfSf34wfszGYnOchZgy4nNtVBagbRAA==",
               -2056531504
            )
         }
      );
      var2.put(
         S.d("p5EJiWehnIB+zT7zOg36ZgKBjefLoA==", -1503944687),
         new String[]{
            S.d("oDbftnWuzQcvpZ1HZX/05yfWFR4Yyp31DeidSh9d9WhcIgS++6f7PWI8hTtdggG6rD1hA3hzTx0ciuLAU16J4sfaznt2baMPUILAkktkpNx+Znr1", -958537339),
            S.d("jPYoOY+uyoUlFsTQizrOvIb/aitDoBQivCFcXlZGyHHoCx1TLKVkYQjl", 59472004)
         }
      );
      var2.put(
         S.d("kkAIcomp39ihFKQs", 1564118154),
         new String[]{
            S.d(
               "tFIYHp/917fvpCwXjiq5DVUkIXNvCirMlWeJBqr8zHuKqsA+osCiiMHv/9KQZg23kqEaoBswszA0gEOcJfeG8VdhfLrM9VBtv9Ttb/8bTQs1Dx8aWnX7m8nQNvSIS6+47ZHc6VPsub2ehbihdravzhcz9YC1GyvBfcQ=",
               -559168986
            ),
            S.d(
               "4Ire7FTxn1q5zVP5lZ8HlUFRtwlZczcSQwxXMQFPy05+GgIeKDysYk/xevsQTZropCXLZuf9jNOVAIpVYYKzlaZZ15hOSmzOV29xpBByxhkUY9Ecf1p0EJx8YLBBxztlJVOeg5j1z8s=",
               768427022
            )
         }
      );
      var2.put(
         S.d("hlgQags9Gy7aSTV8LEPSTBwKitU=", -894194675),
         new String[]{
            S.d(
               "C7EmV/OvzKWX3WHSw5/oO/vElpUhtLHz6a4lzY02d/CTkaN3Eeyf/1v4GNJG5FjYpe4ZUO5NK8EjvxxfaGHrIZLw40Nx+TlJYY8EKp/OVh8Z7IzaEQt9/qOM1IXUeaGMmJWSv1/LAhXUoe4+gh+Pgamv13/jiu07Wnw2blVi",
               -17791718
            ),
            S.d("zgiJxUHN03yoEsEPPZVVoMqVZaKGT2Idy6ZWnlCirLXuz4TZ85/7yo1l3e4mkLU3BWPoa25o1T7fFRG+JRnBCHtwkWU=", -1765156688),
            S.d(
               "TzwrWgGQGbZ4dtXjrVbmvuEPdOU0kAfOoKk4SYQA3fr+f0iT0olPNRXl7OeB6JRiofgnFD6knLthv66GEr2ksoxG2112pKWPL/FaLgmySJDXyTVHy0RYjji6Y+/diULoJOHuEcspFozt2018",
               -1621320442
            ),
            S.d(
               "+TYBi+02NBwVhmQRsDLNtCvzgY9AvsrcP+h2LhQY+VnMw1YIZgOlLnMxxLVAqJc9KvY80CGgZtoGs5ZMi1+jzMNFPZarVls8uwvSoHhq0YNyaBLY8HyvufXQ6SeOYVgkEjMZmMvtnSvvTQ==",
               -622687390
            )
         }
      );
      var2.put(
         S.d("9PlZhg3UTW3oOT7RAS+pNdFs", -2008095338),
         new String[]{
            S.d(
               "Kye1jvm+OMMfLuZgyVBJev/O87us0kK3JO36V8GqQwV1BhTuP6VJH3rKQlIrzMDyDM50m7Gr43S1sgd7qGnEWYceKklTZyCxbufhy294cCngWT24wQ6FeWQKJAehhJ23JmGOKj6D/O5UEyiAXOE1HIucYaJIjQX1oBtgZbVa6p4hEYkaGman74zTszMWvA==",
               -1339882231
            ),
            S.d("bMwY18hi5UiAt60f7ZK1mDTkS78ozB68", 956728771)
               + var1.listFontProp().getName()
               + S.d("R5QoUEN8XQhuZMTYKHzwBkoJvhpJc0MdukUBEbQMXce2rXwkw5CpxPc3IqB8exMvEJpZkijcb/tVcJ/AA4QKdJnDQ2FFLfMvONfGKMnM", 2103299200),
            S.d("f9i7trLUTbm7Z4JNS3DapYdTY8dyW0douaAC997V9a9GWf9TT3gLBCnH", 1382244215)
         }
      );
      var2.put(
         S.d("YIgEFIswZJoH6mGWoS9vXxNzF9gr6UiNgks=", 777795918),
         new String[]{
            S.d("OE7rMt3xSwP5bVJZXVPaf5afJ9EgnvCXC5d1Xy0fwiihab49mrCj2do2ls/Zw0gsdwXZqur+DA0gNGDujKZyXxg9VzVbKrZRt4UpaTQGNBIqaLCAFYXYek/DGM4=", -164954163),
            S.d("T30ERdZnMDN31Efvo0Lkg1zF1/3+EGOd", 273636238) + var1.noticeFontProp().getName() + S.d("1Slmg1jqlLTJMtY/sQwi29xT8jcm1M8S", 878540429),
            S.d("UARXRQDkVrtik953fdrOjXepYEOXjaX5jUXZ/A989TTGIiVuk2nY3oUBuopIv3WVxdgIy6B0IC0lxkkIf/WgDZMMZ4rWp4tjsYvj6BLzH3wN6mxh6L+gwA==", -26584510),
            S.d("LnkfCaGTxLmnKZ4L8Sz5khrv069h9DP7M9LQ1RsgEitDzJhOTN/l8paF", 435731193)
         }
      );
      var2.put(
         S.d("1kfV1T1neg83sIh5+35WK6l7PB/eYoK8NIqyGs68lRRM0gyV", -1501681309),
         new String[]{
            S.d("gQpkk7x4RpE9amvv8hLbboF94pOj0uG2qqSEtWUT2IfQ2LfRvsylmD4z5z33x7BLIW8QnIRq89eTRHJinEBzutEbNc+jkg==", 1752762162),
            S.d("MB9imMI6UuroGLEM2Jk7b+v3yf1Qd1guBEi98aVeNIprH3L0UgXaPrPp", -219145359)
         }
      );
      var2.put(
         S.d("HA4abh1L30agnQ836SyusZfd5C0xGxeKo3QCw1QOR3ec01CH", 542910646),
         new String[]{S.d("cVYP+hFdWV0v60Qhwi9gg6K7dHLNgB7gDINZ3jtFgiJlIZ6sIRkjm+HPCaXFpLFKuwObSEXo/+Sk1DxZBa3uINDHBz7HF2dC/aC+bPjpbgO3Tdh4", 300342860)}
      );
      var2.put(
         S.d("fZpilEjXjKz5Rxa1RSI6ZGenwYU7rFfnnuooRM4zuCUsX/k1mTYbZ1UlNWY=", 72252354),
         new String[]{
            S.d("aDFcmc7+6JNBDk1+B1js1pWpj/N2+t5jJo98L4nfTmDkhtdjrra8nwYnQ1TNubbw", -312804968),
            S.d(
               "nJTPadO3aatMINEzPDyCs9FkRWKVVpKeovLvA+eOGaNtVmibut+cYQ631+VOWQCPRYVrflj+SbqOPFsaWS4CZqV5p2ai9TYk5be4sm7uy0zUa/LHIySFJBcE4jFLykKsTOXPkw==",
               -730074970
            )
         }
      );
      var2.put(
         S.d("wDhnGRzsXuoMqgy59eRcioB2", 400979211),
         new String[]{
            S.d(
               "jOS3YlCNq6WFR+jtiO64vlKJkNkz5kuJRm8rgE7YqlF/UR2uTdI5QowkP7lr+y0EJGqKtf/s+Aayb2tP4iF6YHlQfARkr1dcAtk49GhvCt6J390BEM5g0RZZFDHNMa8UVzBxeYQgB/EVSwNS+K9KtuXlPHaLa1M7GGclAZ+cXx69dUJEK/OZLA==",
               -705927862
            ),
            S.d("QkU9MJ1N3bEbmsUqAkfsoWjahI4cXgcFtoYsXgy06SlCXlNTAAqUvDssQMYGEXvvde1egOCRrtj2/ah8F2dc8x9AtUHJVZFsfgHp0PaCowix/lX/12U=", -555026621),
            S.d("6rMI6YkqgP+tAZhgykyiEPEIOjHC7bJkEtJ+DQN4eH9gpt/PWTis5HyAt8MGCA==", -743466384)
         }
      );
      var2.put(
         S.d("JVlFu8XUlLvOSubsIZpUQAOd8Lk=", 944046625),
         new String[]{
            S.d(
               "IyJcEog+GIAe+owCqeYQk5bwf3RveOgZ4YJVArmDUJrZFGIB8/hqflad/FC+1q3fpQXbtqhFTAc6BIsGHfJYzil7+DEuh1EGVLgweGi49vvnCFt3vdkAuvU6YE55zWvxKVvToT7oY8S1XOUAnqzg7Aw+mOiANQ==",
               2099604351
            ),
            S.d(
               "pK4+hbsAb4xJcsxhFr98RIsGDKWmxDV7/xD/gwnxX6mohjVf6S6pNdcSkF12vdPF8dQgAK9VBlOhPR2h5gW2uJdRZjKP98gt8WtPzFd+m+LABIxZgc9PvU3xHCen6ydiEQsRtiWOxWzpee9gRHwkVEl08Ah1fBA8GxThzY4u",
               1634140088
            )
         }
      );
      var2.put(S.d("2i30ZboZ1r/1u5uSTb+EFK4xVcLiYw==", -2057928492), new String[]{S.d("+YhMIFQqqWAJjrwOUXEtTzarJJ6zGWZ+noisVUcw", -1064359089)});
      var2.put(
         S.d("sESuPCz17drlHms/an7ac1BsZVD7fQ==", -1346844688),
         new String[]{
            S.d(
               "r2K4ALf4AqB0fpdapVlVNRBCfWBMtxkCJzHtzP4PDSCf3OKbwqRcqLgVECJj+B3PSGY6OSTcVjxrCY/UCKsT6r88xxeUlDB/R0Bc9vpe18Sey/F2cAylpeiArH0KimZodP71bw==",
               -956689389
            ),
            S.d("0ALjTPcJ0C2HjMpM18yoUsGy", 1740792319)
         }
      );
      var2.put(
         S.d("PTqYhB//Dtuw20zs", 789648218),
         new String[]{S.d("zixgGzhD2mo8nUKas6ZOrcHZo9UlvKaeHEDlN7VojstiUvz99B/9GuW82DUv+UkoaF4kzhsfW58ljLjtFB4=", 514506879)}
      );
      var2.put(
         S.d("SsKOkPL10Vct9fneUPWCV7sfwaMp0M8psNBJbw==", -1177311566),
         new String[]{S.d("c+0nIhaQffuJRCq+A2wJ7Ef/27S2+iO1BkT84oPI6C54Fvd1iQQ0em1A/xuVes+3YUDh2aW9eYsP0tIZM/0=", 298459424)}
      );
      var2.put(S.d("THsHuwqHpP4/tktatdXS469dRzWwWQ==", -2068988401), new String[]{S.d("12mn4y+rDETDwHmtgX3ygJXHURyxdw==", 2122700045)});
      var2.put(
         S.d("BPTHKpHEUYV+NgPtj3QRT2s0Gd4LNdM4vug=", -1998075694),
         new String[]{S.d("bGq8julVTLKwYNxC8tYXKS9Hf2QXtZYGlvJuMo7GouTOOAMwiUob3h63rPabRKAJ/p7NkA==", -724660934)}
      );
      var2.put(
         S.d("3BFQm341SIX7y8N8IXILUnvw3+sVVDFawCiYoD4FhAZoPw==", -1359335290),
         new String[]{S.d("FFkSZEzDZy/reABDRyAOMZ3FaAQhNCUcM86rECAZjMFXmIeOdyh6wpso", -896232332)}
      );
      var2.put(
         S.d("6jk0KiQ+O9Jauxeov+D0YEv5HjBvCA==", -1512960390),
         new String[]{
            S.d(
               "Kx3zVEGTB+uNjtIE1s2QprKqoIVi4JsVPdM2Sm8au2OxIFrBt3TSnutuXNpXJlryz0lPotVW8YXBHiH8oK4UCPbxfwSMqo5LwVS3dY601XMWKVSGid5w6T3LKJp/twsOYf/kmm/t183ws+khtO84q3xOPgf66O3bfmcpEGYQH0geVCIo",
               -45858501
            ),
            S.d("38g7vAkEISY9qGrv1S6yW/JL65shWn886bDFhxgEwE69G7KpI2k07C9d9u9FJfvNOQJfD1ZrxLxxIYs7KAYtcZlJ9vXD2g==", -860630614),
            S.d(
               "YGEj65+utjaKRXXCeioOUbhAdaUD30+dN7v1Kn8V5rZ+A4l+hy+ul2GWdRV1nJMbqahcjcdy2JtiK4+Q/ke8BDxaGAxev+J76pcviJLu50DAg1WDfvi6LBMg2LTYlan228TLb82eFlsTsa5bkmWHguh6CHW/qdl5f8DrUp/q+SHAVnFxC8PO1YXQdUdjDI6ZuK45bb8jimmLSQHpYm8wMOD+oex5BEHJl9ox80Eq4MES3cnQJSdsY/A0l8+AdNk+whXwtptBCfQLLeqWJP1lgquZNThvEvqB1iLP2rz19EVADn8sb/Q2kSiJUhzNeEItGghbqahR/gFyk8mcAJauFeVIEkVIK8wZDxofvmrPHOdXgigOsIiGIhLeTRB7Jcz8UdWveFB/Ki/aSpzF/sHIGDWHDYzevhyzlgYAqqkeDDJVXMAGMYBXy/vlsUtFoQkqHft3Kkb1TDHc0fqFZqgbsbwFEBg2eYQw8WbvBNzwo7Oheqar+fV1Ak3yt+G+lu8+UcQiCg9xXl4eEJGTtJNG2xoxVKbUhKc4HI+ZtinQnDBWTo5IhI2NNupMjIK+THedxExsmv7tIS/FFvL8J4O/Z9p/osLpLMP//K6i7X10ddN3C+Tn1cfNFe4MLyoQW1/YR1nIDXAMyQ2kWhAtEwWUIIJXUkX/zNBj/q62UVH6/9mvHH92OSVHlhiiqzVHjijdZ/87cWL7joiDuQ5iEUtrp00pcc2cEsznNzSfxm25W009Qsox5IyYk9InY31GGYmBlDTn/ztUefRdwoYyCviQ0hHAufIlrMpGOx7CYaf5Rdja11YC8PACiqFDvRhabs2fsl4w224gG6qcHznz1y7d7upbneBhO8O9Pp8RKAgcePT9lw/0YDS+ZJbR60iTg4TVepHBl7GXnHmrLYmBq3N4ks9CpdqGYGVNqgOC8GkkAEmP4U3jBoj2LUM8Ue2fLD/p",
               934235322
            ),
            S.d("/jf72UkmG+i6XcmYD5TihYSZMiinoegkA89axBtuMcBrJDdDdLpGwtjBhzAzfncGcbN7e62OyPm7WvqSlEGextaUgtdh5dj87qM=", 1520979095)
         }
      );
      var2.put(
         S.d("eOqI56c0cdw1ltVuBE8dfKpZj4s=", 359854414),
         new String[]{
            S.d("hCAVW0xVOtltUe7DtG/oaXuMVy+6cDJ43KaotTOQACAuu6+x4A/kWE0WaWvOPLuIUV6d1AvH6CJNh5BAqfZ2bmS4tM7ieg8iZvgM1joAsljCRwAQHwy3io1H", -1709322504)
         }
      );
      var2.put(
         S.d("YAUy1h6LhlyrRs732HVlOxwu9tNcj69P+LXiGg==", 490211970),
         new String[]{
            S.d("6eB1UTeexyV87cH9hx8krEDmQAg7qFmmVRkxV+6viL7P6ehwryTcUrU7tTJu2AuD", 2075694440),
            S.d("1+/T9CVsdP5Csm9WQDj8q8g0KZv43Yg42ZjciSjo04/TJxzFHj2hAB6FStSSl1//J5AUdC2wCt08kpn7OklEyIhLxTrHwIKgtvw=", -1471432339),
            S.d(
               "YqPJjbOQUVGaeGjp/bXZheDE4uzksl/2NaQs9msxs3obruRsAcdJwMvaJkSAoiaWhpObxDULTVVsAl7eA8kjYRwYqEXo/u41gIuirtQAcfs59K/X1el7To7oTiDbGqxaTpVx4uCe",
               -1186363002
            )
         }
      );
      var2.put(
         S.d("VrtODttkYms+4ZZpKk3fTxafwj0=", -980247611),
         new String[]{
            S.d("n2frxOxLrnGPSKKL/2jsxLXGqBtR2DY1MLfNDCJDzKYpHSmjmjKibV4FJbwU1dHAWMOLXPwEFiw5fzVHjFuzhV1nCHM=", -1828710628),
            S.d("G//XYZbsWie4iS4rkOil6oGJY7f+LI+CWXQvgGAoA0CaTAjPh+UOZ7flpDA6HBSZ1oqWI4i8siq1ZfYk56hrS4rmOKL+KF+y7zE2fFu86dCPwQ==", 104677689),
            S.d("tlSatQOZtAWkBcmDvKM585RI0LE+oFy7V4Ko+M8asFa3PLhwGPcAy9cn31q9cpddoN1F+i7YgwrBkrQ9iIQXC3eYW9A8NhKz4VJx7wQH6EA=", -133542074)
         }
      );
      var2.put(
         S.d("dkIXLinpeLwvqX1KBPErKn/BsLR1M8EK", -233993790),
         new String[]{
            S.d("iScSnmLYttNr1KkpUvLrvpnVc/l/gwkEtpyLMQaIbfHJ1W7f", 1608433848),
            S.d(
               "EOF1bKQtQnhJF2gmmzdQoYLkprN/YHCSD+kQlAWE0ATThfrOlOTIIGXEtQqSJIM85hwpACZAOA2eXn9hsUM/x9A0VR03//0dBzrGz3P2CCD+F2EbWOm8jfXxOxzNMt7EbKfN068YrWJmlXBV/4XiGwWgXyo=",
               -989476595
            )
         }
      );
      var2.put(
         S.d("n+hUT4IxmMYMNg==", -627776373),
         new String[]{
            S.d("dYy0JCMW/QOxJthbakZ/v5cWzDpLNT60i7QoAMg/PPLK3ZGu1G6MyivXjo1o5aXqIp2GxO9Qdpbsaj74mHO57AFfN3rt/klDo4m0Hiyv8qx7qD+r3nV/Ln69kJJNMAcl", 1946959411),
            S.d("yqnzjwTof1Kiu1doEaTaoiP9R+wKEN5RqQWmvW+A6DwamUJY6OJS7sj40LLsIUEq2VQ9IlNJ8Wb8l3EFMax2Go7r82f8oGl8lBw=", 1332072766),
            S.d("4zcngsXObgNmTM1wAFo/UySV6bDHmUj5T9HOSq9KqdQNxO7ZHjVR9cPuDUIia1TcVmpXWRTxxecX9RIkYU5Y/o3LrIo=", -1158646704)
         }
      );
      var2.put(S.d("xnSmg9gd6yg=", 47161804), new String[]{S.d("E8RwSTNXGK92jh2jEPGQhkv0WIQKMS05ZBmaiUbD0kErFX1+DHlC9uIm/u0=", -1919825984)});
      var2.put(
         S.d("2+lfB1afwmdCas+cbcWE1p8vAQfApg==", -153242357),
         new String[]{S.d("esW0uZYE9Hlo21flZsVGhYmZZ7gddVOghLiFR6rd9n/EWxITNGa77t8xwSc=", 1055679754), S.d("e7PKv/xMR0jHopWi7sUbXNpAakJwSQ==", 23079336)}
      );
      var2.put(S.d("a7kblrkOP++HXdcdx4Eohw==", -1991315016), new String[]{S.d("Mbyik0WHA0YDFFSuv8gLOigCmca0B/kM+XddIVPk3SIKf1sk0PmcD9qo", 1828836736)});
      var2.put(
         S.d("d9cySw7Y", -2034139975),
         new String[]{
            S.d("TIp1ePHJpKUnLNpJBEuF6+yApsrazCaq8XCXft34KL1YmpkFs8/KVMqUDshVnegRiwu+HYkABx1DuDvQM1BSyyL1Larq77jEemeckCUWfrRAFvh32H8c2Hxz/SJHNg==", 1926232874)
         }
      );
      var2.put(
         S.d("BdnuIIOVW3yHgMa3NIbzydIH1RQ9U3ZVe1ME1g==", -850550018),
         new String[]{S.d("BtWrMu9zpxp0mgATm+5NKHKbosC8pu573UUnJpQE3KQibRA23fYaL/BbWtFBkOjikGx5GigL4zpG8+Q9VuyFK/bGEslu/SSEO5I=", 1429683940)}
      );
      var2.put(
         S.d("akTGwhPK6/3PzD1INCysQQ==", 747624037),
         new String[]{
            S.d("/YnLkfqvsdcil944DD53dFwN/EUv2L1HuhfNu2BD4MaOdokd", 1089561677),
            S.d(
               "Lko4jY49RKQlj4cFZMzUIRHnpih6t6qKXAQ4luN4JRZSiYkO2DCXcWuP+MkhVSncMtbYtcaxeIKaijaCFwrMG2T7Z9Y7Klh0AFuSk9AAPfV81PTMHCFtCKgX6WkrAqq9CXL1JE0jEivvZ0Q9bjkmzpTY",
               1853798465
            ),
            S.d(
               "xJz6N2bQmoNeugNoHxjIofIobVj7nCGgMjXeQ2epo6cB3T865nd6C1hQe2ytcmU/Qz9Q56tVzKMCT2ug7OwBbzMXVM2H6sUtFR/z2u3O4v1fNEgfFWY3FQh8F9lRDHyzYIvmE3wUj8/nSA==",
               1693270153
            ),
            S.d("qeg6ipCO1DdXw9VZqZixvRDMJr0bz9l1xMrSDGbnJpWbfEsvQpnYS2biYwQGbYALUkAQSJLY4tWyCOpXQLn6UNKtSY7bNByDqpCRSPuPBYsT6Ud/cpg=", -1576776206)
         }
      );

      for (Tab var4 : var0) {
         for (Tab.Module var6 : var4.modules) {
            if (S.d("jI69Iv5Im2Vt2yX5Ctel2ZsD", 2067962050).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.listFontProp(), null));
            } else if (S.d("VG85EBu104Bn+uuUQuqyWjD0OK1YOK3IX44=", 1309592943).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.noticeFontProp(), null));
            }

            String[] var7 = (String[])var2.get(var6.name);
            if (var7 != null) {
               var6.regroup(var7);
            }

            for (Tab.Section var9 : var6.sections) {
               for (Setting var11 : var9.settings) {
                  if ((!S.d("OEzTcWdTTS91npjoxrtS4EyG", 1554344748).equals(var6.name) || !var11.label.equals(var1.listFontProp().getName()))
                     && (!S.d("KOrtFXWPQjy87TJ9NB62xpnh/QIMR2MH5T0=", -1552045900).equals(var6.name) || !var11.label.equals(var1.noticeFontProp().getName()))) {
                     String var12 = SHORT_LABELS.get(var11.label);
                     if (var12 != null) {
                        var11.label = var12;
                     } else if (var11.label.endsWith(S.d("7Xu+okJeV8dotBlE49c1og==", 247048810))) {
                        var11.label = var11.label.substring(0, var11.label.length() - S.d("qYyzkdObetX/P8uf/4pO0g==", -1106079327).length());
                     }

                     var11.label = sentenceCase(var11.label);
                     var11.label = withoutPrefix(withoutPrefix(var11.label, var6.name), var9.title);
                  } else {
                     var11.label = S.d("6REWctVrde0=", -2136674064);
                  }
               }
            }
         }
      }
   }

   private static String sentenceCase(String var0) {
      String[] var1 = var0.split(S.d("WoI=", 1828926280));

      for (int var2 = 1; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.length() > 1
            && Character.isUpperCase(var3.charAt(0))
            && !PROPER.contains(var3)
            && var3.substring(1).equals(var3.substring(1).toLowerCase(Locale.ROOT))) {
            var1[var2] = var3.toLowerCase(Locale.ROOT);
         }
      }

      return String.join(S.d("LbE=", 1973065019), var1);
   }

   private static String withoutPrefix(String var0, String var1) {
      if (var1 != null && var0.length() > var1.length() + 1 && var0.regionMatches(true, 0, var1 + S.d("xJA=", -1348778244), 0, var1.length() + 1)) {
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
            if (!S.d("oKqZI8A3nlPsgv93", -1114329169).equals(var2.title) && !var2.aggregate) {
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
               S.d("uTKy4UalOho1ONZkImuhgL5w", 1873209505),
               S.d("rc+AR9XKg1a2eogafTQ=", 211622280),
               "",
               S.d("+Ri9Mjy+iNj6oXy3NnnPnN2TS1Q1OZ2moPIpG7Mr7bpxWGdzxNljONKeHLRgfz3HTJJpdqCTFgH6Xw1ZlCx9ohp3Wa8k8NsWLavpo34kVdGRs64N", 2121832968)
            );
         favorites.clear();

         for (String var3 : favListProp.getString().split(S.d("+q0dzw==", -246293704))) {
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
               boolean var5 = S.d("HpxEO5hNZ6/up+vzSR5HKXTMTg1EkH75sXTYog==", -70325727).equals(var1.name);
               boolean var6 = S.d("uZDKS89OE9uXTXbCvnjnAYFa+k4Q0jhg5MPm8A==", -1177801909).equals(var2.name);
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

   public void func_73863_a(int var1, int var2, float var3) {
      this.field_146289_q = guiConfig().guiFont();
      this.layout();
      Tab var4 = this.current();
      var4.scroll = Math.max(0, Math.min(var4.scroll, this.maxScroll(var4)));
      Theme.apply(guiConfig());
      func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, Theme.SCREEN_TINT);
      if (guiConfig().snow()) {
         SNOWFALL.draw(this.field_146289_q, this.field_146294_l, this.field_146295_m);
      }

      int var5 = this.ui(var1);
      int var6 = this.ui(var2);
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(this.uiScale, this.uiScale, 1.0F);
      Theme.span(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH);
      Gradient.frame(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, 1.0F, Theme.stops(), 255);
      func_73734_a(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.WINDOW);
      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 28);
      this.drawTitle();
      this.drawTabBar(var5, var6);
      boolean var7 = this.inPage(var5, var6);
      ScaledResolution var8 = new ScaledResolution(this.field_146297_k);
      this.scissorPx = var8.func_78325_e() * this.uiScale;
      GL11.glEnable(3089);
      this.scissor(this.pageX, this.pageY, this.pageW + 6, this.pageH);
      var4.draw(this.field_146289_q, this.pageX, this.pageY - var4.scroll, this.pageW, var5, var6, var7, this.pageClipper);
      GL11.glDisable(3089);
      this.drawScrollbar(var4);
      this.drawOverlayPreview(var4);
      String var9 = null;
      if (var7) {
         Tab.Hit var10 = var4.hitTest(this.field_146289_q, var5, var6, this.pageX, this.pageY - var4.scroll, this.pageW);
         if (var10 != null) {
            if (var10.onBind) {
               var9 = var10.module.bind.tooltip();
            } else if (var10.onListed) {
               var9 = var10.module.listed.getBoolean()
                  ? S.d(
                     "TzWgSGXGUJJOYFY6Nb2zr9P192jJYVpRH+TgaLxNwqLXaJldr7SnNVznTOu5oJTzBbjVWwAUgeT6s2q91EDi4FQJ13oTJzeRa4t97AWgcptJzAlUanAQ8pqfmCXlEuxgkfSgpBAAluyqFi2O",
                     -856000927
                  )
                  : S.d("Vq4+3LuzT6BIo1rKnJuoFSIDwF19fj2sV4EfcHOxIlxhn3mSYFt/BLwqToIWjvKO60vFmUJiFziUv+5H12VIoz9VVS9ROryF5/rFeUXhDSrKGQ==", 239324417);
            } else {
               var9 = var10.module != null ? var10.module.description : (var10.setting != null ? var10.setting.description : null);
            }
         }
      }

      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 20);
      if (var9 != null && !var9.isEmpty()) {
         this.drawTooltip(var9, var5, var6);
      }

      GlStateManager.func_179121_F();
      super.func_73863_a(var1, var2, var3);
   }

   private void drawOverlayPreview(Tab var1) {
      if (var1 == overlayTab && overlayModule != null && overlayModule.expanded && overlayAppearance.open) {
         GlStateManager.func_179094_E();
         GlStateManager.func_179152_a(1.0F / this.uiScale, 1.0F / this.uiScale, 1.0F);
         g.renderPreview(Snowy.instance.getOverlayManager().getConfig());
         GlStateManager.func_179121_F();
      }
   }

   private int[] tabEdges() {
      int[] var1 = new int[tabs.size() + 1];
      int var2 = this.winX + 8;

      for (int var3 = 0; var3 < tabs.size(); var3++) {
         var1[var3] = var2;
         var2 += this.field_146289_q.func_78256_a(tabs.get(var3).title) + 24 + 2;
      }

      var1[tabs.size()] = var2;
      return var1;
   }

   private void drawTabBar(int var1, int var2) {
      int var3 = this.winY;
      func_73734_a(this.winX, var3, this.winX + this.winW, var3 + 22, Theme.TAB_BAR);
      int[] var4 = this.tabEdges();

      for (int var5 = 0; var5 < tabs.size(); var5++) {
         int var6 = var4[var5];
         int var7 = var4[var5 + 1] - 2;
         int var8 = var3 + 4;
         boolean var9 = var5 == selected;
         boolean var10 = !var9 && Setting.inside(var1, var2, var6, var8, var7 - var6, 18);
         int var11 = var9 ? Theme.WINDOW : (var10 ? Theme.TAB_HOVER : Theme.TAB);
         func_73734_a(var6 + 2, var8, var7 - 2, var8 + 1, var11);
         func_73734_a(var6 + 1, var8 + 1, var7 - 1, var8 + 2, var11);
         func_73734_a(var6, var8 + 2, var7, var3 + 22, var11);
         if (var9) {
            Theme.fill(var6 + 2, var8, var7 - 2, var8 + 1);
         }

         String var12 = tabs.get(var5).title;
         int var13 = var6 + (var7 - var6 - this.field_146289_q.func_78256_a(var12)) / 2;
         this.field_146289_q.func_175063_a(var12, var13, var8 + 6, var9 ? Theme.TEXT : Theme.TEXT_DIM);
      }

      int var14 = this.winX + this.winW - 16;
      boolean var15 = Setting.inside(var1, var2, var14 - 2, var3 + 4, 14, 14);
      this.field_146289_q.func_175063_a(S.d("orE=", -60184573), var14 + 2, var3 + 7, var15 ? Theme.TEXT : Theme.TEXT_DIM);
   }

   private void drawTitle() {
      String var1 = S.d("+btW/A==", 1636475805);
      int var2 = this.field_146289_q.func_78256_a(var1);
      int var3 = this.field_146289_q.func_78256_a(S.d("qOwrTbSumHA=", -1059081623));
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(this.winX + 1, this.winY - 15, 0.0F);
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.0F);
      this.field_146289_q.func_175063_a(var1, 0.0F, 0.0F, Theme.ACCENT);
      this.field_146289_q.func_175063_a(S.d("ErJsoOEH528=", 1830339093), var2, 0.0F, Theme.TITLE);
      this.field_146289_q.func_175063_a(S.d("4ygurohy", -1871608671), var2 + var3, 0.0F, Theme.ACCENT);
      GlStateManager.func_179121_F();
      int var4 = Math.round((var2 + var3 + this.field_146289_q.func_78256_a(S.d("ppyNWfPE", -825588896))) * 1.5F);
      this.field_146289_q
         .func_175063_a(
            S.d("7cLMTBABF6jChb3nYV0rdw==", 91379123),
            this.winX + 1 + var4 + 4,
            this.winY - 15 + Math.round(this.field_146289_q.field_78288_b * 1.5F) - this.field_146289_q.field_78288_b,
            Theme.TEXT_DIM
         );
   }

   private void drawScrollbar(Tab var1) {
      int var2 = this.maxScroll(var1);
      if (var2 > 0) {
         int var3 = this.pageX + this.pageW + 3;
         func_73734_a(var3, this.pageY, var3 + 2, this.pageY + this.pageH, Theme.OFF);
         int var4 = Math.max(16, this.pageH * this.pageH / (this.pageH + var2));
         int var5 = this.pageY + (this.pageH - var4) * var1.scroll / var2;
         Theme.fill(var3, var5, var3 + 2, var5 + var4);
      }
   }

   private void drawTooltip(String var1, int var2, int var3) {
      List var4 = this.field_146289_q.func_78271_c(var1, 220);
      int var5 = 0;

      for (String var7 : (List<String>)var4) {
         var5 = Math.max(var5, this.field_146289_q.func_78256_a(var7));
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

      Gui.func_73734_a(var11 - 3, var8 - 3, var11 + var5 + 3, var8 + var10 + 1, Theme.TOOLTIP_BG);
      Theme.fill(var11 - 3, var8 - 3, var11 + var5 + 3, var8 - 2);

      for (int var9 = 0; var9 < var4.size(); var9++) {
         this.field_146289_q.func_175063_a((String)var4.get(var9), var11, var8 + var9 * 10, Theme.TEXT);
      }
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      for (Tab var5 : tabs) {
         for (Setting var7 : var5.allSettings()) {
            if (var7 instanceof Setting.Bind && ((Setting.Bind)var7).mousePressed(var3)) {
               return;
            }
         }
      }

      if (var3 >= 2 && Snowy.instance.getBinds().clickGui().getInt() == var3 - 100) {
         this.field_146297_k.func_147108_a(null);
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
               this.field_146297_k.func_147108_a(null);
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
            Tab.Hit var16 = var13.hitTest(this.field_146289_q, var9, var11, this.pageX, this.pageY - var13.scroll, this.pageW);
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

   protected void func_146273_a(int var1, int var2, int var3, long var4) {
      if (this.active != null) {
         this.active.mouseDragged(this.activeX, this.activeW, (int)(var1 / this.dragScale));
      }
   }

   protected void func_146286_b(int var1, int var2, int var3) {
      this.releaseDrag();
      save();
      super.func_146286_b(var1, var2, var3);
   }

   private void releaseDrag() {
      if (this.active != null) {
         this.active.mouseReleased();
         this.active = null;
      }
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         Tab var2 = this.current();
         var2.scroll += var1 > 0 ? -24 : 24;
         var2.scroll = Math.max(0, Math.min(var2.scroll, this.maxScroll(var2)));
      }
   }

   protected void func_73869_a(char var1, int var2) throws IOException {
      for (Setting var4 : this.current().allSettings()) {
         if (var4.isFocused() && var4.keyTyped(var1, var2)) {
            return;
         }
      }

      int var5 = Snowy.instance.getBinds().clickGui().getInt();
      if (var2 != 0 && var2 == var5) {
         Binds.swallowNextGuiKey();
         this.field_146297_k.func_147108_a(null);
      } else {
         super.func_73869_a(var1, var2);
      }
   }

   private static void save() {
      if (dirty) {
         dirty = false;
         Snowy.instance.getConfiguration().save();
      }
   }

   private static Setting.BoolGetter velocityMode(final Recovered_1b var0, final String var1) {
      return new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var1.equals(var0.modeProp().getString());
         }
      };
   }

   static {
      String[][] var0 = new String[][]{
         {S.d("bXHKW86vU6zZ6LIxRh2qF2S+7rreWiGQj/6AGvt/fCm2UcRz099ixxVtM/DHZw==", -513289534), S.d("hy4xxWyrJ+yV+rhKbQFQXn2SXRTjjwgk", -1020773422)},
         {S.d("+tB7UnQTKkw14wZ/YMiIJ6ZtgWyQQYhlcAjEzkUSNfNkntfjD3s5O28A", 427509770), S.d("oxT2iX6JDwk0injCF+dlJgN31epPTOZVKmItgA==", -632156066)},
         {S.d("gpqnX2V+oSbNdLeOw2Gt9p9casPr8S6P6Lp0Io3h8clAPJNSw1Q=", 1816339734), S.d("Ys9NiOlwhQB/QM83jxiyZsWdZW7rthkP5XPggw==", -1201285649)},
         {S.d("ysSICwi+D1lQ74bZ9Vg0FX1Jbiw2dQvDYL60bx1mEC8OGjnbc5i8ZB92aRnX0nanlbk=", -1385393074), S.d("IPI87gj76pWs3epZQl5iI9JBH4m+dfcI", -1116648694)},
         {
               S.d("qYZJOOIaqcQ4NYjmJmFSrEYzUgneJ+w0oPi4DJE7ULHMoAe4JSI+xMZWcxBTkSOVs0HIlylnaXinKdafUPOghnd49KU=", -626199566),
               S.d("3CCb3ggbfl40IyGuKosUV3pCIAEEvw==", -1625494736)
         },
         {S.d("vEj/InhtCwF1BwAVXTARDFuqNFbtsGtH1keNlJJZVRJKPgJ/", 156164206), S.d("jnagY7neZe4Po2wxLpWGew==", -1325520538)},
         {S.d("tPtvyUz1ZlP5mrA6Sc+2wchSASQsX5Yczb7d1BmYuS7HuN13", -1701928943), S.d("5rDn0fjvHi7bsMFy3tk0DXnd1364oMyczJF8yw==", 2139519586)},
         {S.d("YbTPQlL4HVXmeGd1adkJa89Uc/PcdbLoeJiE+ELYXZXB/g==", -265052963), S.d("3CNGyR0jDFJnXrNNoW8YcHwVlifhmEEiYdc=", -1790926330)},
         {S.d("poHKdUeEVizWmX+SSqd8sLQO6Sp8hjTHfImv8znrehyE2u+kq/geePpham7hia2R", 1461800264), S.d("azqJRmgHAgKllezqSlRe2O7cPx/EM9IT", -1012402475)},
         {S.d("kleOorwsOvucjze21M/PeXrAeVWPgEbneZDZyPc9CAXSeRd9S3ZYdyo4", 1880775461), S.d("pDRGeGr3RQ0tA1hYm/DXRO10IFUSkw==", 799129465)},
         {S.d("9+Fcajm24ZNa6gXCZsNR6Fk50T6aVAxGpeug5DKozJFKvw==", -773025777), S.d("AuOATQoZZ8idwb1k9C40ADkygmg=", -648560230)},
         {S.d("kybKXDs40g5LAGZN1qT7+MXVLXz9W51TVbg1xao8Ba633bO964UTipObIjE=", -1230167798), S.d("gQ2DFfJsLdiycbRCw1l2b0Eo4NdAi26X", -826450278)},
         {S.d("xvzxlAyA3a9oxKOR5AqrfimXdalYBIZXNYI36lLaDSft2ocW", -54268097), S.d("IEjv/t7urTEC+baMLM0O9p5tyzM=", -1636597266)},
         {S.d("tKliF5aFmaTs24fneowdS6aLqAOPUUFRCw8i7ATPBVHF4iOw", 449595887), S.d("H7FIr30GF8qJnkLX5RoDNYFsw3hL0uA1EPiT/A==", -2019492314)},
         {S.d("QekwK/5K757X9w5ThetWuGpBmTVqTQHEByB71cDdfX0e/zzmLAF6LEe7CK4=", 812924444), S.d("P7Py+AexR7jn4Y7JiHjmcwE72s4KTQ==", -616623888)},
         {S.d("cLuqZhgeK9HBSuWnHJ/7iAeGOtafTJ41AJojR30KO8Lx5dc8", -525559175), S.d("m+XAgb43rGhlqgqvOSk=", 258962319)},
         {S.d("AmpuHHkQ/seBfIrGVeBmiqxCufZb/zq/QWHz3QKQLP4=", 2002653846), S.d("WlB6BZAAFR8Gjg==", -887493478)},
         {S.d("Mbl8+ZcjUskWx6uimaEsH8FEmDGXiotlped0hWx4qxAHr+Aq0um2JbbI3XU=", 89156210), S.d("3FFbFJEYgMeJ9Sg/fNy3LpakW43OJrmZ1rzI+uNU8YU=", -1882547953)},
         {S.d("RkTv6b6dxExp4IXJFNbYayzk0ixVsWqaPiPgTi0xQu03UA==", -1018504245), S.d("bCfGYJX1jmdfDrkJQTg=", -1272683026)},
         {S.d("neC9ydlxjVbZvQ6XY9IVB4SxgtXwBarMuEscg3jscoHkdA==", -414250769), S.d("jQXtW24qI/qERK/j4b89MKwE2oCerw==", 820070655)},
         {S.d("m9nfw3BB51QDHsfGraTOVui868kdHR94T9vvPVMZpywlCWe8", -828482352), S.d("AzpLionJmZLVq8C+tyM5qDQsiGgZe04Z", 1649213039)},
         {S.d("muIZe90Pmr3Ol82X6f0gve25/feiFOKPDhCcSnhb9/H/p6+kVfn79g==", 1819000499), S.d("mPHEDl9LykXFZde6v0lnc7cMo32NokQbSXY1yib5", -1290716568)},
         {S.d("iGoIXMWf1fdpHSUZ0xwYjzwqULjgTcjkjveGrsFs1KIYNrP4G+LpQg==", -1562472527), S.d("pzB1S+Lj1e7IqixDy7Otsi3aAQVKma2V", 1154590930)},
         {S.d("Zvs1ldtAtDe21LMZ582BXpJI+rmx04ceA3Z01+y7lA1eMxua", 1873810133), S.d("EO+T+A/OzDNv5nAM", 1760662234)},
         {S.d("Xg1q22cVlbgdXBudIhhPl2cOku46suGBkXru0EhQ", -710396747), S.d("Gi7N0gKv", 633856245)},
         {S.d("kC4iwT3bqt7BVeBYIJOLPhD7FTaGPgiA+rAb0kXwDaJIiw==", -657246815), S.d("y8nLJdH5V2Uycn2GETArQquEdm2RA/FD", 1519665532)},
         {S.d("otWOU91me/OrI+PKtO1SLVUZKxAnDrb/Bn7BT/E9N+XUW6jmhVo=", -1849257498), S.d("7kRBFhE7xw5IDaIqF4D9ADgwa7uTJo8Bw5DDfQ==", 1694093072)},
         {S.d("asTlV4I8+wUipfUU+WeX+aPV0CM9FWD83VgmYS+zQovJ1oYk6uM=", -437078596), S.d("8PYqKfQOuGYueoLCyf2hV1/Gtqs=", -786860188)},
         {S.d("RQeGXiyHDZVnhLbLqTABR9ZuZhjHcdmZO6bgDbU333ZAvA==", 1216947919), S.d("BwWd0QKjuOPAFERuXBF1mPrPSErBpg==", 697690665)},
         {S.d("sLE7VxtYeTeShn1I2TA2ulM7EedTeRIHPQmSx4duuh2kMCET", 2050941834), S.d("Kq+KixB5/UeSJXIC7KAohqIWoh4=", 261214504)},
         {S.d("UwGHL9467lIG8inqus4Kx7z95aOPPuwOEWPptogr9iAR1Q==", 1205491847), S.d("vrexkYrcHwZch6S++CA2VE4K", -1273901619)},
         {S.d("jfJaaK3gy0S/d99ak0lcmBqiFXHfn/pDYdofDV+5X98fuewxvfTY9NQOnThSEnEqVt0=", -511736109), S.d("qoiH1o7LJruszQIEHiY+eeJA0XE8Dj00uHDMDg==", 2028012981)},
         {S.d("sfD2F8+T4KShrcsKadRbLJ4dO0h7Rw==", -2008655378), S.d("NKI5txRCnvA0kfDrsmQFxB0c08w=", 1652045564)},
         {S.d("ONszsQ2PTzoKi4ZhNZZ3ahthhNYEDWR3HFtC+D2mjCsiMevBu8uP2Lu5RrK6Ow==", 2138819236), S.d("Bi2yejLwtkp1dpJyszAyyHeZ0tKXqxkDDt62wg==", -887345570)},
         {S.d("7BN8Yw5S8ARqGpiCwG5CYdXa+2ylQ2A5I41HEw44rm0P2aCP", 1934742582), S.d("+swQ9FQAvHFiosVYrjUbcf+B", -798663580)},
         {S.d("7x7IN39j4ZPeRRx1HjIV4ijUlG7WpCqYLbcFUQ==", -1919253645), S.d("uJ2TLFFm0fQ=", -1124336585)},
         {S.d("MtIGPq7bMNG+BgZQZFVJ5yP4SFJ02wSR0exjiqReOGc=", -1972104283), S.d("53wlxXXFmrg+N9fQEMXd83yS", -260827694)},
         {S.d("qrRS8AiXlI1mplZeWVw3+yezeS19w7M2Jb78sbqoCIdbjGwHX2w=", -155307130), S.d("OpekxMUcF009CwBZ9XKzJkOr1c9o91h1", 179072676)},
         {S.d("c/JNgvTU7ls7U4gGvcJ29eOD38r9eQSMxG4=", 570473624), S.d("rhxOjVvIPqdoom0R", -233732379)},
         {S.d("bnTEHikJFx+ryhrKBozDbVs1QZduHg==", -743280236), S.d("mWMpQSCiHAw=", -1849106644)},
         {S.d("EqVzdzOkjMExubFTqQUNLFfG26a+CAE0LkNyCXSQ0Kw=", 2106150090), S.d("6k/T+W2qjWLsDRuFO0s64anB", 332677380)}
      };

      for (String[] var4 : var0) {
         SHORT_LABELS.put(var4[0], var4[1]);
      }

      PROPER = new HashSet<>(
         Arrays.asList(
            S.d("c7pyfkRCjOqEeQ==", 666277292),
            S.d("y41PFvsRwWMr8INb3Z0=", 1240233618),
            S.d("20ivYKQ69EwFkA==", -1258361642),
            S.d("KevNgA6E", 852430993),
            S.d("DWk3qQA5vrxnkKpn", -1895051179),
            S.d("BnHIRcGyS0CPug==", -852730074),
            S.d("ZjljT7V5rwX1CyjE", -681486854),
            S.d("5Qsl35hHfIPPU8PyNv0=", 2049370462),
            S.d("706Vs3aNNdwSXoMd", 1194004470),
            S.d("b0WYkpLXokGN2iMR", 1934772312),
            S.d("KyVUYut3", -1185951715),
            S.d("fFTKLVGM+WI=", 1052157536)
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
               ? S.d("nzeof8W0ufGxh2bzbXSo09Yw/6uZvm6Nr//K0DuUCYatSCfbo+v73rRwt/Kxv0zsBKzz2vye+wAbwY0qoRWpnDkw0KQToFGVBt8=", 691517495)
               : S.d("mIIlq0qrrGKP5cfI8KrFJ+mKLhR6VU4hfTuJstmUuLJoHq7vx0fW9Q1d+tffx1yfuol7SqQD2Cg=", 2121130080);
         }

         Draw.icon(S.d("zOImoUfb4yCx+Q==", -924893656), var2 + 2, var3 + var8 / 2.0F - 6.0F, 12.0F, var12 ? Theme.ACCENT : (var13 ? Theme.TEXT : 1728053247));
         int var14 = var2 + 22;
         int var15 = Math.max(24, var7[1] - var14);
         if (this.renaming) {
            modernField(var14, var3 + (var8 - 18) / 2, var15, 18.0F, true, false);
            String var16 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("Hko=", -906782657) : S.d("8uA=", 592093671));
            var1.func_175063_a(fit(var1, var16, var15 - 12), var14 + 6, var3 + (var8 - 18) / 2 + 4, Theme.TEXT);
         } else {
            modernLabel(var1, this.config, var14, var3 + (var8 - 22) / 2, Math.max(20, var15 - 2), Theme.TEXT);
         }

         boolean var18 = inside(var5, var6, var9, var11, 46, 17);
         if (var18) {
            hoverHint = S.d(
               "qmu1RQ5/nRBX6Kv5GXRunAQ3nhZ+VBo64kJut+kCQnTds0T7iDYWTmnwoyWWs1qbRCDKo9U1xQqmI2/Pg7sxEFocjvJlspR+tdGFK3PVsEfC4T+4qXlpOBIrFchtr4abLRHf1mu7MPcq4S1H4ENgtOrX",
               -166089788
            );
         }

         modernField(var9, var11, 46.0F, 17.0F, this.listening, var18);
         String var17 = this.listening ? S.d("SqbDS9FO", -1803429698) : Setting.Bind.keyName(this.keyProp.getInt(0));
         if (var17.length() > 6) {
            var17 = var17.substring(0, 6);
         }

         var1.func_175063_a(
            var17,
            var9 + (46 - var1.func_78256_a(var17)) / 2.0F,
            var11 + 4.5F,
            this.listening ? Theme.ACCENT_TEXT : (this.keyProp.getInt(0) == 0 ? 1728053247 : Theme.TEXT)
         );
         if (ClickGui.iconButton(S.d("aEwC3Oo/d7k=", -106435858), var10, var11, var5, var6, -922746881)) {
            hoverHint = S.d("MXs0rkARXME=", 1015571547);
         }

         if (ClickGui.iconButton(S.d("6YpvYRbvxa0=", -40182214), var10 + 23, var11, var5, var6, -922746881)) {
            hoverHint = S.d("RqXitbqG+Tpzg01oOwIqwa3RQvA8dZtFRPvOQU+MixmzRbR8caEvh3MIJNk+yOUBvRpHwpLAh8u1UCGn", 400267761);
         }

         if (ClickGui.iconButton(S.d("tfOOpwGpaQz3+Q/s", 301398292), var10 + 46, var11, var5, var6, -922746881)) {
            hoverHint = S.d("LdzI4BDkydKakrgm", -299797869);
         }

         if (ClickGui.iconButton(S.d("4S1MOYPAsbB+PsQk", -1337128758), var10 + 69, var11, var5, var6, -43691)) {
            hoverHint = S.d("wqd4ipns7sR/W7IO", 1132148563);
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
            ClickGui.configResult(S.d("4sw3C7YeaaMZ7mnai8I=", 2016215415) + this.config + S.d("Hsg=", 671318046), this.profiles.load(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 23, var11, 17, 17)) {
            ClickGui.configResult(S.d("5vfHNegeVv4bUKk7", 552155569) + this.config + S.d("ivM=", -240362883), this.profiles.save(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 46, var11, 17, 17)) {
            this.renaming = true;
            this.buffer = this.config;
            return true;
         } else if (inside(var4, var5, var10 + 69, var11, 17, 17)) {
            ClickGui.configResult(S.d("CyClIKgyW9tZ/Ch61X/0Xg==", 2072692489) + this.config + S.d("9nI=", 24941976), this.profiles.delete(this.config), true);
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
                  S.d("x0Hk/Kvb0wGRkZuNEc23Aw==", 1964265626) + this.config + S.d("kRn76BWR9Ak=", 967324466) + var3 + S.d("/0o=", 1433412153),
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
         super(S.d("L8vh5HhejinGgoGGAS4=", -1206724194), "", null);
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
         this.toolButton(var1, S.d("Rio2EjOIL+l7vsXg+2tlJExUBU0=", -2128624633), S.d("1RFxPykLo8n+B2b6uEU=", 2105672827), var2, var8, var7, var5, var6, true);
         this.toolButton(
            var1,
            S.d("sB5Zd4NZ3ke5pXBHKTuCUylz8Sba5wJHyh2/TaoqKfx35ur7oL02YRJvJ9rkR9RN50eazztkkaO8eGMDMLg=", -1254120190),
            S.d("gLZva2Il6xlLClYA1qk=", -1829231347),
            var2 + var7 + 6,
            var8,
            var7,
            var5,
            var6,
            false
         );
         this.toolButton(
            var1,
            S.d("wPCyaA2my1I4quzPQ8BAHynlIhfm8VzPcWmcRLTBt0RbU7oWz3mDdha8nD1xHg==", 1609746463),
            S.d("83IGpLBC", -1646094384),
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
               ? S.d("XJTDLIJhVxG31wLDWD7j3vOoE/uIFh4/pHRmBIu7", -1193831017)
               : this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("Ekk=", -897250742) : S.d("ibw=", -1402062403));
            var1.func_175063_a(fit(var1, var11, var9[2] - 12), var9[0] + 6, var9[1] + 5, var10 ? Theme.TEXT_DIM : Theme.TEXT);
            boolean var12 = inside(var5, var6, var9[3], var9[4], var9[5], 18);
            if (var12) {
               Draw.roundGradient(var9[3], var9[4], var9[5], 18.0F, 5.0F, Theme.guiStops(), 204);
            } else {
               Draw.round(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1073741824);
               Draw.roundOutline(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1.0F, -1862270977, Theme.guiStops());
            }

            var1.func_175063_a(
               S.d("974RoGSqt8Jdnf2V", 476994941), var9[3] + (var9[5] - var1.func_78256_a(S.d("8fdEhghkB7oLoGGt", -856369082))) / 2.0F, var9[4] + 5, -1
            );
            boolean var13 = inside(var5, var6, var9[6], var9[7], var9[8], 18);
            Draw.round(var9[6], var9[7], var9[8], 18.0F, 5.0F, var13 ? 989855743 : 855638016);
            Draw.roundOutline(var9[6], var9[7], var9[8], 18.0F, 5.0F, 1.0F, 687865855, null);
            var1.func_175063_a(
               S.d("xvI86Yv35mou52W7", 1704845808),
               var9[6] + (var9[8] - var1.func_78256_a(S.d("faVS8LI/7i8GNeQ7", -203072586))) / 2.0F,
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

         ClickGui.configResult(var2 == null ? S.d("BpvBn8RfzizxHA==", -1394782857) + var1 + S.d("1Z0=", 934658551) : null, var2, var2 == null);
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
