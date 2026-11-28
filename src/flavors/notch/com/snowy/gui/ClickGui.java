package com.snowy.gui;

import net.minecraft.obf.*;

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
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1k;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2w;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_33;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_38;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3w;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_6;
import com.snowy.z.a;
import com.snowy.z.c;
import com.snowy.z.f;
import com.snowy.z.i;
import com.snowy.z.j;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.p;
import com.snowy.z.t;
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
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class ClickGui extends axu {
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

   public static boolean isClickGui(axu var0) {
      return var0 instanceof ModernGui || var0 instanceof DropdownGui;
   }

   public static boolean typing(axu var0) {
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

   public static axu create() {
      if (!Licensing.ok()) {
         Conditions.message(S.d("lKOL8nSHgbc/5Xwb", -734197685), S.d("Dm/XcW5mFn02k0GeMWNqLUHMTunJsg==", -122355437) + Licensing.status());
         return null;
      } else {
         return (axu)(S.d("G6K/HBOKXbigj1PLZ0RJgQ==", 1964846814).equals(Snowy.instance.getGuiConfig().style()) ? new DropdownGui() : new ModernGui());
      }
   }

   public void b() {
      Keyboard.enableRepeatEvents(true);
      if (tabs == null) {
         tabs = build();
      }

      this.layout();
   }

   public void m() {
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

   public boolean d() {
      return false;
   }

   private void layout() {
      int var1 = new avr(this.j).e();
      double var2 = Math.min(this.l * 0.85 / 400.0, this.m * 0.85 / 275.0);
      float var4 = Math.max(1.0F, (float)Math.floor(var2 * var1 + 1.0E-4) / var1);
      this.uiScale = Math.max(0.25F, var4 * guiConfig().scalePercent() / 100.0F);
      this.uiW = (int)(this.l / this.uiScale);
      this.uiH = (int)(this.m / this.uiScale);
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
         Math.round(this.j.e - (var2 + var4) * this.scissorPx),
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
      Tab var4 = new Tab(S.d("S79vpXTbAJN/4gxa", 1242725244));
      Tab.Module var5 = var4.module(
         S.d("DW9+zODbifIz/cnFLrInJA==", -2006209577),
         S.d("Kpx3xenpmhdR91uExjiaWG5CUdeT/jLnQzqW5wY8U0B+hmyT+5UQ4SSoJ3GpR7Z6D9CE1SFqPvF7jZfeh6oH33ycHBNxjJcsNceGSgIPnEirrw==", 165512319),
         null,
         null
      );
      var5.bind = new Setting.Bind(S.d("8+iFrqRWDqG2mEJQwCUeew==", -2056933168), var3.clickGui());
      final GuiConfig var6 = var0.getGuiConfig();
      Tab.Section var7 = var5.section(null, true);
      var7.settings.add(new Setting.Slider(var6.scaleProp(), null));
      var7.settings.add(new Setting.Mode(var6.styleProp(), null));
      var7.settings.add(new Setting.Mode(var6.themeProp(), null));
      var7.settings.add(new Setting.Slider(var6.hueProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("cDAlOjdTFxI=", 1638032767).equals(var6.theme());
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
            return S.d("KIha8ddqXfreri/v", 641141437).equals(var6.theme());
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
      final Recovered_13 var9 = var0.getAntiPearlHandler();
      Tab var10 = new Tab(S.d("Ly/SJjoWgH5vev4v", -2026280011));
      Tab var11 = new Tab(S.d("x6PLTOX4zzxLBHk3", -653688424));
      Tab.Module var12 = var10.module(
         S.d("T6geu8neOcqesZwXlxQIfBLU", -257423847),
         S.d("c58gWs06m/4DEN/t9fT1Plwu3MuUWMDMmQhuJ29QWy3sUUnnz69/DFaXYsZkwTmm8j2UwyYqPJ5RVOyEwpqm3JWqChGGMqdli0B1SZc/8kjLRN2W/XJuEg==", 1008562456),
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
                  .getCategory(S.d("b0swnajSKgaHVYcUT18NokRR6+ZuTRMC9WCoYBsmmkrwyg==", -458343350))
                  .get(S.d("IXbrM10QGCGOfbuZ2ZU=", -151775546))
                  .set(var1);
               if (!var1) {
                  var9.restoreSlot();
                  var9.reset();
               }
            }
         }
      );
      Tab.Section var13 = var12.section(null, true);
      var12.bind = new Setting.Bind(S.d("9N1SDhybj2ILRN9+pfLC/Qo9", -1599526515), var3.antiPearl());
      addCategory(
         var13, var2.getCategory(S.d("yWxAghBj9YcgiBtQUNZO1SeK/5p1BBDjSpGkA65F63q8tA==", -1937075260)), false, null, S.d("er1Rb6KlyVPbG6RnrK8=", -1302099535)
      );
      addCategory(var13, var2.getCategory(S.d("t32TqIF1BIOiXCkJ9NkwSSzqsQ3JUgStoWCbwZmBLRE=", 813973817)), false, null);
      final f var14 = var0.getDisplace();
      Tab.Module var15 = var10.module(
         S.d("I+eJ9RnenHFbEIbuLXPQwA==", -1009528161),
         S.d("QkR4NM49rza+2WZVclPtyWN4rIqQKcIbSPn+8gQljYRsSY8Bcizmf4JNO7MB7sS4qjZM6XN746uZqN7/bKR3I4tuR1fp2R9IArzwpOsmGMbvww==", 623409911),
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
      var15.bind = new Setting.Bind(S.d("nQEk93uTaRxpXnIN5NckMQ==", 961922371), var3.displace());
      Setting.BoolGetter var16 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("i1BmZaFGqD5Jq5/kWkFrrWGr", -208759825).equals(var14.directionProp().getString());
         }
      };
      Setting.BoolGetter var17 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("P4ejhaWDrEw=", -1456768832).equals(var14.modeProp().getString());
         }
      };
      final Setting.BoolGetter var18 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("gfWQIPr30cg=", -1367122268).equals(var14.modeProp().getString());
         }
      };
      Tab.Section var19 = var15.section(null, true);
      var19.settings.add(new Setting.Mode(var14.modeProp(), null));
      var19.settings.add(new Setting.Slider(var14.blatantDelayProp(), null).shownWhen(var17));
      var19.settings.add(new Setting.Mode(var14.directionProp(), null));
      var19.settings.add(new Setting.Slider(var14.yawOffsetProp(), null).shownWhen(var16));
      var19.settings.add(new Setting.Slider(var14.maxTurnProp(), null));
      var19.settings.add(new Setting.Slider(var14.randomOffsetProp(), null).unit(S.d("IG8=", -1744223146)));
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
      final Recovered_22 var20 = var0.getFisherMan();
      Tab.Module var21 = var10.module(
         S.d("t691NRmz2p/pA6c/gacnd1nC", -1257737625),
         S.d("1mneuhvz6LKtX8PUSPGt3/u+DOPO9GdZXdhfvEcI/DlbMXo8VPv5tvglOhGUy4+ZMdjNCUgn+Hv2FT7juDkKOpeadQblDw==", -1072859086),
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
      var21.bind = new Setting.Bind(S.d("aAh5f1LxO7WM4xCiMCQm2/Mq", -2027631440), var3.fisherMan());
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
      Tab.Section var23 = var21.section(S.d("z2e1D2z9ap6gsg8aYs8=", 259834580), true);
      var23.settings.add(Setting.Toggle.of(var20.ignoreTeammatesProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.hasKnockbackProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.voidProp(), null));
      final Recovered_35 var24 = var0.getAutoBuffer();
      Tab.Module var25 = var10.module(
         S.d("nCtAN6gqXhbAZPc5GDVk8i3/gJpwEg==", -1862306023),
         S.d("MtYzpurWtfstZCvO36sxcs0iaQlCM612QeFUPqHVl1ErGcA/BgxXc7y9qX9JpVy0hDKZ+DmffTaJ+Bh01nRfspUKlbK2XP+Dg3I0PJ3HLV/NoQ7HkZs=", 982035237),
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
      var25.bind = new Setting.Bind(S.d("lW5WLzRZa9vjwzvGNIMMbOLxuMVTng==", 1937982641), var3.autoBuffer());
      Setting.BoolGetter var26 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var24.risingBufferProp().getBoolean();
         }
      };
      Tab.Section var27 = var25.section(S.d("FLbDZPsBzko+gKke4v3nggFeMMhl0g==", 286856252), true);
      var27.settings.add(Setting.Toggle.of(var24.risingBufferProp(), null));
      var27.settings.add(new Setting.Slider(var24.risingSpeedProp(), null).shownWhen(var26));
      var27.settings.add(new Setting.Slider(var24.voidDistanceProp(), null).shownWhen(var26));
      Tab.Section var28 = var25.section(S.d("m69SlysXJ7lYV0aajpA=", 1727602605), true);
      var28.settings.add(Setting.Toggle.of(var24.landingCounterProp(), null));
      var28.settings.add(new Setting.Slider(var24.maxTicksProp(), null));
      var28.settings.add(Setting.Toggle.of(var24.releaseOnInteractProp(), null));
      Tab.Section var29 = var25.section(S.d("/MhCuP2LOznyIET6Ngw=", -94836560), false);
      var29.settings.add(Setting.Toggle.of(var24.showProgressProp(), null));
      var29.settings.add(Setting.Toggle.of(var24.showDirectionProp(), null));
      final Recovered_3 var30 = var0.getAimbot();
      Tab.Module var31 = var10.module(
         S.d("hCBqM9BrTd9tyoQn", 1786269960),
         S.d("JKiBSdk1KzCe4u/aUWjcaWcawcj1H5zvVro4s96C9b7kUaRrj9R8M09kt2WR6TpfhvzAAhnxPqkSuOnIIKWfN02X61g954Uw", 1226163045),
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
      var31.bind = new Setting.Bind(S.d("qw2bKcesuVh3MN+M", -150194370), var3.aimbot());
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
         S.d("5qSdHmhNCf5ACk88i7jmb8FZbL8=", 988804519),
         S.d(
            "KxQAPu4wsb8ptVNZDcS3FIM+7FdB9zvvCI7qgE1BHQeNPKy6i9e2SeX8HNuig9P2JAg63CZnRS9NopDKPtBu+U47G952EzBMCEyPZOQ+obbrttPCmtgepuWKPkCLtSpCj9PqnOckjABVTmu1G9tBBNTrwwfAQQwNUQo281dhu4TzKzGsOFp1Lw==",
            -579096073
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
      var34.bind = new Setting.Bind(S.d("Zv7bS7JmsOdoSkpVy3Tmx23G3Z4=", -1073327919), var3.rodAimbot());
      Setting.BoolGetter var35 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("KbhuDw3E+JNXKtLi5Uub6SCI", -1453590763).equals(var33.modeProp().getString());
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
      final Recovered_20 var37 = var0.getAimAssist();
      Tab.Module var38 = var10.module(
         S.d("P6Dp3VuGfgYJLYiLIOvQCmlcdvE=", -883641964),
         S.d("LBhP4+WCxA0ZqTSyXklkAlrcK6Fu5N43mbWIvMXr2ECJiYMOxvqrYlYr4IV6LEgRdulKl2iTfadYHzypTeZ01pVDfG+eL5et", 1466444245),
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
      var38.bind = new Setting.Bind(S.d("zh5TlfrOS5oCQLFlxdYeMOlJiSM=", 825345270), var3.aimAssist());
      Tab.Section var39 = var38.section(null, true);
      var39.settings.add(new Setting.Mode(var37.modeProp(), null));
      var39.settings.add(new Setting.Slider(var37.predictionProp(), null));
      var39.settings.add(new Setting.Slider(var37.rangeProp(), null));
      var39.settings.add(new Setting.Slider(var37.fovProp(), null));
      var39.settings.add(new Setting.Slider(var37.speedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("uf9C610aWTHCniyt", 87751076).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(Setting.Toggle.of(var37.lockOnVerticalProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("I6b9cNdYpFZpIj7D", -1630411418).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.randomizationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("pqIXG/ViA/qF3YXP", 684533930).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Mode(var37.sortProp(), null));
      var39.settings.add(new Setting.Mode(var37.switchModeProp(), null));
      var39.settings.add(new Setting.Slider(var37.switchDelayProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("PAhi6q1QCMUhGA==", -795868370).equals(var37.switchModeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.multipointHProp(), null));
      var39.settings.add(new Setting.Slider(var37.multipointVProp(), null));
      Tab.Section var40 = var38.section(S.d("speymSS+u3vcL3/Lx8UOQo6ofbo=", -1166526633), true);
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
         S.d("kMR5PfNFPisQZN7/WJMDCfcsfBTM93cs", -443089665),
         S.d("pR8EKZWkL9shJs5lw9jbhENOp7O420gEOpXq/qlOSg1wDYxttdJr6HzNZ3gN+iTcN3+MU4StCmexR1Fmxj6wUOyrVzfbNFfTsUIH1Es0FwzhCg==", -1140670653),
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
      var42.bind = new Setting.Bind(S.d("ARb4Q63r50VJXqHpnrs7wJCZVFkrOmFp", 370826399), var3.autoClicker());
      Tab.Section var43 = var42.section(null, true);
      var43.settings.add(new Setting.Slider(var41.cpsProp(), null));
      var43.settings.add(new Setting.Mode(var41.patternProp(), null));
      var43.settings.add(new Setting.Slider(var41.aimDelayProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.randomizeProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.exhaustProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.whilstTargetingProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.noHitDelayProp(), null));
      Tab.Section var44 = var42.section(S.d("i7nknfVuVcevI6Ji7trHDe/pRqo=", 1046091522), true);
      var44.settings.add(Setting.Toggle.of(var41.breakBlocksProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.holdingLeftProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.notUsingItemProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.clickInInventoryProp(), null));
      final Recovered_2t var45 = var0.getAutoBlock();
      Tab.Module var46 = var10.module(
         S.d("9z9AONE8IsVmXKGLHDY+V7gFAqY=", 2129010022),
         S.d("1MxP74YD7Mxg7j7PhprbXQ+YPkF0RFANVvWsdCmOOcyoqEVPJW+AofNzSUn2PTjoQG8oTTCpo8g=", 178606522),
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
      var46.bind = new Setting.Bind(S.d("NyZ9aYmg7ya7pmb/IGrqLasG9oo=", -666852372), var3.autoBlock());
      Tab.Section var47 = var46.section(null, true);
      var47.settings.add(new Setting.Mode(var45.modeProp(), null));
      var47.settings.add(new Setting.Slider(var45.rangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("T8MzADRA+Gc=", -508166330).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.maxHurtTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("4igqlgpMR2Gcbmlz+gf/OenR", 93411696).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.durationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("ccjBqFdS3uo=", -495161112).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.wallHoldProp(), null).unit(S.d("2uSbLA==", -1829754311)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("9W/7o3eYft0=", 1446928543).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.blockTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("KGXcRGK/1Ks=", 1189302318).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.releaseTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("KMz82jC03YM=", 2043197141).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.spamRangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("QZOxuYkcY2Y=", 1022029653).equals(var45.modeProp().getString());
         }
      }));
      Tab.Section var48 = var46.section(S.d("46EljU2J2lWy6C51R4btx1QHoBA=", 1495786654), true);
      var48.settings.add(Setting.Toggle.of(var45.holdingLeftProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.holdingRightProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.damagedProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.ignoreTeammatesProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notChasingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.onlyWhenTargetingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhenKbProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhileBreakingProp(), null));
      var47.settings.add(Setting.Toggle.of(var45.forceAnimationProp(), null));
      var47.settings.add(new Setting.Slider(var45.randomHoldProp(), null).unit(S.d("nwNiBg==", 1613845125)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("BdHja36FGo4=", -735957467).equals(var45.modeProp().getString());
         }
      }));
      final c var49 = var0.getClutchAssist();
      Tab.Module var50 = var10.module(
         S.d("ZTD1Ue47Z7zTLES3Gg2KSIJdcd21LTANFfs=", 673808549),
         S.d("2p3NgStHkV50FV1YZpJhSMkUgcTewsRIVYhEXHvVD0mQzXe3F2zfj95vwrtfzcECAJETOpPnaOXgXNvO8m8q9sXRqloRDHzC/REaUmC4", 1438148895),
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
      var50.bind = new Setting.Bind(S.d("t7P0xV4uGlkoQdCwG8uq0KjpYYFWyOjHQg4=", -197927936), var3.clutchAssist());
      Tab.Section var51 = var50.section(null, true);
      var51.settings.add(new Setting.Slider(var49.fovProp(), null).unit(S.d("9Go=", 1694004346)));
      var51.settings.add(new Setting.Slider(var49.maxRotationSpeedProp(), null).unit(S.d("6Ro=", -1054791405)));
      var51.settings.add(new Setting.Slider(var49.minimumFallProp(), null).unit(S.d("AKfkT/sODzmB27RyU5U=", 400752444)));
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
         S.d("tc2lHw6OO9FQ5B52IyEqmNr14ifwjA==", 2130621237),
         S.d("jX9qhvy/JixmpbcJ7UKVRJ0+1k6Otpzrdg348TUCxVy15akn3r8BhK2OylypZA5vBwvwfn9oO2Apdj4LSzGjV0km6ETehXmD", 87905339),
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
      var53.bind = new Setting.Bind(S.d("FjLzoEx9X3cJq67myw7vnvxfTLLy7Q==", -1512054535), var3.veloBuffer());
      Tab.Section var54 = var53.section(null, true);
      var54.settings.add(Setting.Toggle.of(var52.disableOnInteractProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.counterOnReleaseProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showProgressProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showDirectionProp(), null));
      final Recovered_2g var55 = var0.getStasis();
      Tab.Module var56 = var11.module(
         S.d("8deKfdgcSBKSx+6u", -81135780),
         S.d("taJEaXGQoC+AySotPCL0lr7YmUP4/LtCdWpJWRnuvEe8KxO7zBx+bsqAxUyWQNF3UU1Jd9XszOG8qU8csEoj+gCjywhjfCj/iqI=", -1844623277),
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
      var56.bind = new Setting.Bind(S.d("WENNV0aH/d/IzEw7", -136322887), var3.stasis());
      Tab.Section var57 = var56.section(null, true);
      var57.settings.add(new Setting.Mode(var55.modeProp(), null));
      var57.settings.add(new Setting.Slider(var55.pulseProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("TWL/TwuiwQkepg==", -693319165).equals(var55.modeProp().getString());
         }
      }));
      final Recovered_1c var58 = var0.getVelocity();
      Tab.Module var59 = var10.module(
         S.d("nV3lM0/zF9WtaIQs7o22CA==", 797512132),
         S.d("s9L8m7wviPVl81fJIrDEif9NqRxhju/cwfyuGHeKKna/yMo+UPlBZgBhBUhFFVynABZgn/qMBRMJmwA4", -1407368777),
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
      var59.bind = new Setting.Bind(S.d("Paraiedl38kZSTY1IVYNuw==", -259547859), var3.velocity());
      Setting.BoolGetter var60 = velocityMode(var58, S.d("r/ZWFR6oidwcqQ==", -45529095));
      Setting.BoolGetter var61 = velocityMode(var58, S.d("xVgglt+GQhgyoXkXiSo=", 193409537));
      Setting.BoolGetter var62 = velocityMode(var58, S.d("lLTF2I2lRYbzeLuN", 27686994));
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
      var63.settings.add(new Setting.Slider(var58.chanceProp(), null).unit(S.d("1Ho=", -1711976986)));
      Tab.Section var64 = var59.section(S.d("Mz+/ytHF2hI6Nab2M9mm7U4dg/Q=", 1738763290), false);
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
         S.d("s3p4PtcMY2oVVfLwZaSKxeorZp4=", 1710895118),
         S.d(
            "zzp9Dpm2pNz5G4Ug1CzPYqwb/BK7DJKINJp84ENifkNBBFQNkfc9+Qi8ztiHrhn2AiZGmiEODjjzZLG206KLM/O7OVj6UDb7V+apS+FocJ7qvdL2WZSicn0p8QLjZsfIJuy7Pdg/ye4N1w==",
            -1210448476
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
      var66.bind = new Setting.Bind(S.d("vP3KAzjDw015wTtoYcBKvUDAvbs=", 355622087), var3.extraKey(S.d("oL6yzIs6xYF3N7wPSZFtqDCAbb0=", -1281088362)));
      Tab.Section var67 = var66.section(null, true);
      var67.settings.add(Setting.Toggle.of(var65.requireUseProp(), null));
      var67.settings
         .add(
            new Setting.Grid(
               S.d("vWAXUTtChI/9nPuIjSA=", -1214950380),
               S.d("C2AGmHjPC5eT45fj2P5oFcjJuZVCzp7P2MnS/ovePdwY8JYC5q7rSpe8X+Ee6J6piknqVYLnKET9U5a+D9B0qEfVu/bt1Qbz/y7awtpHQuB41uefgbzM/UOq", 1432457595),
               new String[]{
                  S.d("IIXfptFbTsQ=", -691771566), S.d("VNRxvtkk7CI=", -285945912), S.d("4LvQ9GBhBQf5JQ==", 170183988), S.d("JFM5UlQGY+e9Vg==", -1725573088)
               },
               Recovered_3e.CATS,
               Recovered_3e.ITEMS,
               var65.gates(),
               null
            )
         );
      Tab.Module var68 = var10.module(
         S.d("NfReCzlqbjbzLasJA2s=", 379951255),
         S.d(
            "5CfdktCn2gC1nlVMgaBFwCu3v95zm8k8S2jxtQVB5fBR+AYWGhwrl/1jMJ6I2hH/+Xwt/gxMmd9ZVB/xKYe0VcTTQj8kghckkQKtOQcdWpypKDvaG4BWyO00EHL85qtJeiZVrPxAG3PErfvMhKPKTwKrAfRimZkqIVjmXa/D4/w=",
            1388509357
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
      }).noun(S.d("0FEw6bzi4s/P6AJO", -2050859520)).unique());
      order(
         var10,
         S.d("pziULgnx/1hU7q7qDShpXw==", 2140950457),
         S.d("WQuYAjD/Ok9WSKqzfvRyeuM+", 85716165),
         S.d("wdZG/E+4egPv6/u0", -829483794),
         S.d("XzINOCg+lD4RSVY/63W4qByQd2A=", -314319828),
         S.d("tluMPsnEh3khXiHNjHR2RsZqI3o=", 1451180014),
         S.d("wguhByEbZJaq1WhiybMdWlLSKoiHBvIJ", -1735878141),
         S.d("ixppzOP85E1FUAVXC2IbtZU6EZ8=", 2098896669),
         S.d("43xH33VhmpiGfQRE6XjHxg==", -2115668092),
         S.d("Tb7s4V8sFk1x/hZ3j3KaAFIT", -1459802161),
         S.d("bPMlSLd0zwctNTTqZV8PmqL3puh8KQ==", -1065045376),
         S.d("W+qrENJVsrNO3jEJ3gKi9Oi4jmY5KA==", -475590337),
         S.d("EX51HTwcUI4+WXuOcbA+kJatiESmn7A4O+o=", -270730208),
         S.d("cLP+YOItJFyo3SemUnA=", 1742130677)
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
      Tab var72 = new Tab(S.d("4MQICpFEy339LtoL", -1839377464));
      final Recovered_27 var73 = var0.getAntiInvis();
      Tab.Module var74 = var72.module(
         S.d("xCbpXxQhETdw5363bCYnFmHtSds=", -288652406),
         S.d("aQe6p0gnmSw+SVR83Cs9OnhMDLETr3hkU3S2B8y01BZOQI9SPRfFJQOSxIDqaWHL", 916620247),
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
      var74.bind = new Setting.Bind(S.d("n6PWE0N18oDhuOCLPLM2eJZ0LUM=", 1320204006), var3.antiInvis());
      final Recovered_1i var75 = var0.getNickHider();
      Tab.Module var76 = var72.module(
         S.d("M9R2kkbe0lA9iMMYohGKHbQxTG0=", -2125269159),
         S.d(
            "yntn8dD1C/6PAOVMW6kDcPMdCGlazmV43Wb47QcPH4y8YulGtXkwNHIjduCsnoPH0VKNsxIqyYiVyklMj7wPYrLPILHWszP1dPbNFYicd96yFjfrmu418vmAs8ZbCnH6pIEl3Q==",
            1748956015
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
      var76.bind = new Setting.Bind(S.d("y+wo45/KS8PmsvjawYr6vBH9T9U=", 2072922865), var3.nickHider());
      Tab.Section var77 = var76.section(null, true);
      var77.settings.add(Setting.Toggle.of(var75.hideGameIdProp(), null));
      var77.settings.add(Setting.Toggle.of(var75.hideLevelProp(), null));
      var77.settings.add(new Setting.Slider(var75.shownLevelProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.hideLevelProp().getBoolean();
         }
      }));
      var77.settings.add(new Setting.Slider(var75.shownFillProp(), null).unit(S.d("b8o=", -1940865602)).shownWhen(new Setting.BoolGetter() {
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
         S.d("wqLKNiLgWtLpdxusMcP8bhvAoXna78qhMe4IvQI8lr2PO0kM", 1059371126),
         S.d("JcXeEJzo1iF9fTPmVO5qnZtodRziBFJ49nGvBfOPsKiB+/GGj3Thz9o9kEUUfLukww0s2MmlGWfaUWqbzBoueXfP6vUBp3IzVSVnl97kEeBS79DacVvUCw==", -363759910),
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
      var79.bind = new Setting.Bind(S.d("9rHVzf4Gtlhrc4SjqRYYEao6QpXGtA7qGKTIMYa+s872sIn/", -751657953), var3.packetLossDetect());
      Tab.Section var80 = var79.section(null, true);
      var80.settings.add(new Setting.Slider(var78.highLatencyProp(), null));
      var80.settings.add(Setting.Toggle.of(var78.ignoreLimboProp(), null));
      var80.settings
         .add(
            new Setting.Button(
               S.d("BJxWKIUzSuU803YAoxzogxQGQkAnpvQx", 1691654922),
               S.d("3F1FVa6SqalN77Mr7+POGP8HwPxLFpB6R57ej3DdAgL/6ulXuCBMEHhYUG2yzuxxjY2p/y+LO9fviPsy7o6l5g==", -525753542),
               S.d("/QqrsgWnEqo=", 1890508727),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var78, S.d("LKrbIwULaWJY+tqU3Fb4EldD05oH/B0YhGnX5TH8cR9EM47a", -2102823597)));
                  }
               }
            )
         );
      final Recovered_33 var81 = var0.getBuildLimit();
      Tab.Module var82 = var72.module(
         S.d("mLpF/eyOW1DQ7daxg7cbfQAR2ymMqg==", -120322129),
         S.d(
            "qjDM1xZXLXWprTlcvRxssWdmscBYnRtKVM7Qxr/38WVq6NPz2AWVTDXNvNDotE0Udfh4Ro3cfrfnnCNOpLrGXfOmvOU+HgJxToE8GYzkeOUd7fzMqtUiVt9xSiguivFZ7Yw65Q==",
            1298802167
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
      var82.bind = new Setting.Bind(S.d("vnbfAvpfzmBRGAdFzEi96VKMVc8G8g==", 331833583), var3.buildLimit());
      Tab.Section var83 = var82.section(null, true);
      var83.settings.add(Setting.Toggle.of(var81.effectProp(), null));
      var83.settings.add(Setting.Toggle.of(var81.hudProp(), null));
      var83.settings
         .add(
            new Setting.Button(
                  S.d("eTDkYfrbwhKtPB7NDUQ/gnB5FWJA4sFh", -1498836040),
                  S.d("0gxI+n6p0DPUc8lqWxBa4paeC4dBatO84zJLmnb/DWV8ZCq2mm+1GdF4N+kkWZxdpQ/OAwXygMVQJ+KHrpA+/bIGnZh3iAq3", -1026467333),
                  S.d("fZL1/vwS76E=", -1360036949),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1 = ave.A();
                        var1.a(new HudEditor(var1.m, var81, S.d("hcC3oa3qrnwuh9Ay4t3oefv/iCWa9A==", 226107131)));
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
         S.d("WRcH27DGnPvEOxVlF0nksNs+RUut4Xj0", -382282336),
         S.d("5JL7utp3FTWeou9UDDCAD3XrXA95t7HtGbYB9GwoWx72DXXLGoMMtTR7T0P4xoLv5IQYd6tmi5cyxV5XnkOCYv/4NWIlX2uXA47JLlDdxy7yvXrJJFr5O89/JdUTNg==", 301243477),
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
      var85.bind = new Setting.Bind(S.d("GBb5pO1VzJoJJzsBNgTNXxIami6IMfPP", -1175452382), var3.trajectories());
      Tab.Section var86 = var85.section(S.d("YzTzbQ7sU/Sd3A==", -2107393806), true);
      var86.settings.add(Setting.Toggle.of(var84.heldItemProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.fireballsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.pearlsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.arrowsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.eggsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.snowballsProp(), null));
      Tab.Section var87 = var85.section(S.d("EwAAFs9iGMuXHYLzbD0=", 310149868), false);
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
         S.d("8ZxiSOKEkyvr47OrdBhH1u3Ive30DMrKSubPMeHlKhcT/Ze1/sk5YS9dNqw=", -1851772140),
         S.d("3CStucSHcqKCmg5ifPWZIWTL8UAoi5nmUoJJBD1tMxS5uTywYeI2t5PX+j2Vw8u3vuKT/0CkDVpcRSPpdRBdaC2hR0f1KCdP", 1469641210),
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
      var90.bind = new Setting.Bind(S.d("V3ISbg4vF7I/FNiwTkwP1K3Taj0TX/rXVdq5odj5OGi4N3rPS7npiUBSynk=", -1384699363), var3.renderDistance());
      var91.settings.add(new Setting.Slider(var70.getRenderDistanceProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPlayersProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getResourcesProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getFireballsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPearlsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getOthersProp(), var71));
      final Recovered_3j var92 = var0.getTimerWaterBeacon();
      Tab.Module var93 = var72.module(
         S.d("GFNHt9bMBBHzAGgfX/wp7O7mvQU+k7ZHkad1D9JBphIlmnl2", -1266432996),
         S.d(
            "lcLTBV3xpGKL6tqvb7bf3gGgMzZNCz94DNnC6vM8rfyp7WTQ7P1xVQxKtvXf3sTOzDnGwUkq8u8mPR22boRmRdVMn+t+alAmKdNasDjZ926n0tUZvIFQ7ygzH+IfQCyq5lj/F+5m",
            1016876554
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
      var93.bind = new Setting.Bind(S.d("pcy3yBtkniTRI5PFG9mph4m8r0+6hh9AGNGfhFgACTUmvLC6", 257748037), var3.timerWaterBeacon());
      var94.settings.add(new Setting.Slider(var92.maxYProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.inVoidCheckProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.useBuildLimitProp(), null));
      final ModuleHud var95 = var0.getModuleHud();
      Tab.Module var96 = var72.module(
         S.d("gdlm51c06gsCKYw/MG0kU5yG", -518777562),
         S.d("+U+ut43m/XbJsF6Qho8qelRFZOSti0jSR5fLDuo0epV69uqrxK81823LNq4ffgHYTxakllTHUq+WsRwwDck05OSiEWjgQv90", -1633077384),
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
      var96.bind = new Setting.Bind(S.d("0K69i0KsKFMyqpObOF/vZiEv", 490270880), var3.extraKey(S.d("whhViL1HyfO/EVGnLwTZb09a", -640213470)));
      Tab.Section var97 = var96.section(null, true);
      var97.settings.add(new Setting.Mode(var95.listColourProp(), null));
      var97.settings.add(new Setting.ColourList(var95.listCustomColoursProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("8Fn1RivIoraS0TK1", 316796200).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listSpeedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("bGOTILGO1RJJ6Q==", 169926815).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listScaleProp(), null));
      var97.settings.add(new Setting.Slider(var95.listBgOpacityProp(), null).unit(S.d("0vw=", -1649966568)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            String var1 = var95.listStyleProp().getString();
            return S.d("V3ccu+MtAaIsWA==", -525126801).equals(var1) || S.d("egC3vv4pob+JwQ==", -504138856).equals(var1);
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
            return S.d("0KRyAAy71hlNpQ==", 471315554).equals(var1) || S.d("J9+s3VBEMUg3Dw==", 2036084615).equals(var1);
         }
      }));
      var97.settings
         .add(
            new Setting.Slider(var95.listRoundingProp(), null)
               .unit(S.d("sPs=", -168695595))
               .shownWhen(
                  new Setting.BoolGetter() {
                     @Override
                     public boolean get() {
                        String var1 = var95.listStyleProp().getString();
                        return var95.listRoundedProp().getBoolean()
                           && (S.d("Gj+LU9Y34dSVbA==", -1113978988).equals(var1) || S.d("1cBaxKel4BIARw==", -1249071951).equals(var1));
                     }
                  }
               )
         );
      var97.settings
         .add(
            new Setting.Button(
               S.d("G8heO62brfwDirwH05vdbj8QtBBYl/Wv", 1079264410),
               S.d("E5/CsbQw/CaBLTjxf+UeXEw1IZ+6kMSrQk6fbAffJ9XtBQ360a7LJoTlaDzkvLMLIHI=", -1653125435),
               S.d("hArri0yCYXo=", 1803789741),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var95.LIST, S.d("WChmD4w0yKxA2OgVfODHwERc", 415672601)));
                  }
               }
            )
         );
      Tab.Module var98 = var72.module(
         S.d("DQz7KRQz4XRfVCnni1VH+2DUGXqCIa0Da6E=", 703730034),
         S.d("l7G+pV2xz3JdzXZzWz2Z7mHLHf66zy95v93ZRfb3/q2CCbu87Xj0rFkAO1Elf2anzRtTo0SijuJyccHYxxNTDdDY", -77414571),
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
         S.d("2RXi9al/TFZ1Q+eYhDb8PzN4yIwxZ2pME9A=", -1541089174), var3.extraKey(S.d("QusSq5COZ/+EYIWx79ypMokqZu9EDN+Wd3o=", -1356082632))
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
               S.d("ikn4i2uAbPuLwWpYFAR6gsiY/QPRnWwu", 1572831493),
               S.d("NQF6IwKhwRxp3VI7LP9TEuaGJIB8m9fzBsD+GHpvUPfCFEyxYas68iHtrVIzZkaFgNCcUXkAnMm+eLy6OV6tpV+LA8s=", -1669474481),
               S.d("QyxzV/hlWO4=", -1773762170),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var95.NOTICES, S.d("c2nUsrgtSFyFPJ7PJ84q+1knLLLPOt7uzxM=", 751729124)));
                  }
               }
            )
         );
      Tab.Module adjustTarget = var72.module("Target HUD", "Show the OpenAdjust style target panel.", new Setting.BoolGetter() {
         @Override public boolean get() { return var95.targetHudProp().getBoolean(); }
      }, new Setting.BoolSetter() {
         @Override public void set(boolean enabled) { var95.targetHudProp().set(enabled); }
      });
      final t var100 = var0.getBedESP();
      Tab.Module var101 = var72.module(
         S.d("O15TRwJJLqQeWPVt", 1408504517),
         S.d("WZ3dzrV4pbkNqw9Kcen0/ZSg/zMM0O6bIOwEe2UFT95QYftJV3FdST7lRUTISVOlbKlmlPf6ttNxJRYRNXPKt1MIOY+WhtBKS0ESn7Dw56mYhB2b0UnMbjdputQ=", -1334246384),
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
      var101.bind = new Setting.Bind(S.d("t539F9mp8JBRR4lc", 527044076), var3.extraKey(S.d("9c9KOgBHOZPFNxJZ", -204806849)));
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
      Tab.Section var109 = var101.section(S.d("FmcHxZqzi9hoow==", -1050880898), true);
      var109.settings.add(Setting.Toggle.of(var100.panelProp(), null));
      var109.settings.add(Setting.Toggle.of(var100.allLayersProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.showCountProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.panelBackgroundProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.onlyToolsProp(), null).shownWhen(var107));
      var109.settings
         .add(
            new Setting.Button(
                  S.d("Ii7j5QSkpbDYqr+6bqigGI8Legw=", -273851528),
                  S.d("rHAt3Iw1D5LkCYFgAs9jJIlCYOd/vNM/RZ1vE3NAp4JiwykjbXnvW4aCYpQidePYyiImLYAATrQ/J67hSbAlEdy+zhfziq9Q3K2PEm91Ad6Kv1ZE+O8OQA==", 978145655),
                  S.d("fmjtxtjnNDk=", 764376862),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1 = ave.A();
                        var1.a(new BedPanelEditor(var1.m));
                     }
                  }
               )
               .shownWhen(var107)
         );
      final Recovered_21 var110 = var0.getPotionHud();
      Tab.Module var111 = var72.module(
         S.d("FShdPbQzk6NSFUIUMvJL8KeGe2I=", -1019919793),
         S.d("pZ9wK73ntYe/LMv3CVqSaOUfCSAoL1c2PwL7QtPdDNa8I537PEneBpxsPiz9CdaYWTxtEVFdwZGkayjsl0yfp030wtZsUR8AjP9QzQ==", -8283817),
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
      var111.bind = new Setting.Bind(S.d("xXnO8xrmN3LrGEAPFdSHPvVB7Vs=", -1730479258), var3.extraKey(S.d("iBTIB1MEwpcpVVTOmLAXvUdBx0U=", -1136841213)));
      Tab.Section var112 = var111.section(S.d("/zZtAtSrdGY=", -1340786995), true);
      var112.settings.add(Setting.Toggle.of(S.d("nkalHTFS3Qc=", -2111834352), var110.showIconProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("rdaPPTb6ids=", 1833627361), var110.showNameProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("ViUub2rrhXqoKQ==", 2023420504), var110.showLevelProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("0xk7tTThn2A=", -949360557), var110.showTimeProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("eL1wxAApzGHDXHamrYub1zSSRrg=", 787839140), var110.backgroundProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("J1XDieuFOqfl8s4HekEWcPfZJmMc1A==", 1606785925), var110.nameInColourProp(), null));
      var112.settings.add(new Setting.Slider(S.d("WCxfOLMa2LU8zg==", 464972681), var110.scaleProp(), null));
      var112.settings
         .add(
            new Setting.Button(
               S.d("X62jGgjkl15284jiA8QHgA==", 1985917806),
               S.d("hfSnLNFaZ5DPJT+9F5GW4a8SiJpGECeUQwusFs2MnSvKEBAjnb0cak8Cec8Bmd7E+I88K7qIyCjA+8X9LUxHWA==", -1680477885),
               S.d("Dah2w7VEg+g=", 524740708),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var110, S.d("BF9i4/HKyh5NOJz2daXGcsMca7c=", -437207391)));
                  }
               }
            )
         );
      var112.settings.add(Setting.Toggle.of(S.d("UgSSCbzMQ/qM8g==", -296081229), var110.listSpeedProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("A4EbMZxokM8=", -1818384518), var110.listJumpProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("oqm7qrpHi0gW8Q==", -1954333402), var110.listRegenProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("k2WmZHtZnZ92oKLxRLQ=", 1989561168), var110.listFatigueProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("QO7IIMEP4K/0vg==", 104964251), var110.listInvisProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("4AkUbtgHE/8=", 863615372), var110.listMilkProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("oGjLlY4M/CvUJA==", -812792677), var110.listOtherProp(), null));
      Tab.Section var113 = var111.section(S.d("SKYoI3fWQNWuBM0yvAUaP4XO", 1561497689), false);
      var113.settings.add(Setting.Toggle.of(S.d("4nB92pJfk8ejg9bEP6s+nAo5", -405619487), var110.crosshairProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("bZV2yJna4BoK8AUZPg8=", 583975314), var110.crColorsProp(), null));
      var113.settings.add(new Setting.Slider(S.d("p7h9L0rrhzTk3rGQ", 1817287777), var110.crBelowProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("D0kv1InEWNTn3w==", 1509168531), var110.crSpeedProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("raF3Z4gcJJE=", 1538319476), var110.crJumpProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("W+cWQyFNmCvGJg==", 1828824505), var110.crRegenProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("TjWduDGwlzbNSP0j7oY=", -2043357387), var110.crFatigueProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("ho9zXt8j7MObRA==", 294682396), var110.crInvisProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("eARrpqeftNU=", -738412216), var110.crMilkProp(), null));
      order(
         var72,
         S.d("+iOHnrKgXKDNZWCtRSOkRwyh1mvyb4gD", 1129142286),
         S.d("6wmrylTkKIdnodxHFFhpgk8FebE=", 343989420),
         S.d("CIRNzjxay9/WVPBzQWwyJZwW3sY22A==", -1823004836),
         S.d("EDfVQ7TU8zJNyyU4", -463667898),
         S.d("SpAbCYLjNJNADoJ7bDaAUh/whNY=", -1087403417),
         S.d("mDksOyggnVV6siniP9pz1QEs", -512108221),
         S.d("vlmYQcuHNbTdiKHwZjAVYAvIVeRNaC29jec=", 485347214),
         S.d("/REg3vlymI5wc29pDJoceiS4IAg=", 1299993220),
         S.d("JU5U/6BYfahiwJdHYu1JXzUET5zHuaLaZcgi5Madm2c8ZEOY", 160578692),
         S.d("6mK17hfIFr8bBYNeEIFf0N3fD9ygBW3+sgSjLWO/AXMbk6gb", -839607372),
         S.d("74CtqSlqkfUX7q7k92nfszbXT+NLdpeoVhEdXb2KZn3IkbToJs0LeUk1CeE=", 1732859007)
      );
      var1.add(var72);
      final Recovered_3y var114 = var0.getOverlayManager();
      Runnable var115 = new Runnable() {
         @Override
         public void run() {
            var114.reloadKeysFromConfig();
         }
      };
      Tab var116 = new Tab(S.d("yamA0nRvpfJLoIM2fOU=", -1616491850));
      Tab.Module var117 = var116.module(
         S.d("qCEhuCf8ObDhzhyvDw4=", -1971484560),
         S.d("bmNS6x2Oe8M0QCAz62/xsjGc5drQFX9j1AsqtnRfuVVpu4z4skgdeR3ZXyFheg==", 31224714),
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
      var117.bind = new Setting.Bind(S.d("1/pU9bonxuVv2pH/Tq8=", 504785814), var3.overlay());
      addCategory(
         var117.section(S.d("1ZGyKfDnYlu2XovRq9KHYA==", -471762461), false),
         var2.getCategory(S.d("Bc/mwp5Yn4eRtEy9il1a68mlpNp5PHo5", -1410379475)),
         true,
         var115
      );
      Tab.Section var118 = var117.section(S.d("fQu9a8lD9uYQse9xSvM=", -534780681), true);
      addProperty(
         var118,
         var2.getCategory(S.d("vIgVB07gVUWfzJN4efFFCnVmxyR9gwJY7tFM3vxm", 75672596)).get(S.d("ipoTzT9PW4cANsjHW3PMlI9TzIJpyZhZ", 1720418395)),
         false,
         var115
      );
      addCategory(
         var118,
         var2.getCategory(S.d("tjCqjSBLYcu6iNb/WQTUbLsZzKYQaahvWWY/+zo8", 338474895)),
         false,
         var115,
         S.d("hofChEHZBH6nUb5+wmaW/lHRxj6t5aao", -2070657563)
      );
      addCategory(
         var117.section(S.d("omWAK/Fqza2ePlUH3xE=", 884369563), false),
         var2.getCategory(S.d("qoGqlL6qtXFSZmM+1NaSr07gL4wxnWVcwqXnkKLO", 894910439)),
         false,
         var115
      );
      final Recovered_1w var119 = var114.getConfig();
      Tab.Section var120 = var117.section(S.d("4gEcGyk2OGKuCI7agDPo+BQhJpU=", -759465624), false);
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
      ConfigCategory var122 = var2.getCategory(S.d("rc0U3OlQElIFN7P27+3oST1AE3OrByCGTyParfXxtV6ZEtEX", -489842614));
      var120.settings.add(new Setting.Colour(var119.backgroundColourProp(), var121));
      var120.settings.add(new Setting.Slider(var122.get(S.d("BBgrT28iAnHQqa2CsZXmZ/BCG/0RueRz1XhNED7glHZUBLy3", 1297358068)), new Runnable() {
         @Override
         public void run() {
            var119.colourEdited(null, null);
         }
      }));
      var120.settings.add(new Setting.Colour(var119.headerColourProp(), var121));
      var120.settings.add(new Setting.Colour(var119.borderColourProp(), var121));

      for (String var126 : new String[]{
         S.d("vPb/c0mmbTZRHz9S5IkdojZEFKBq6r1l", 601665602),
         S.d("yBMEx2zo0Yu11/Fa3Qrj29Rums3IInrG/zE=", -43016475),
         S.d("VU+esjMFIk6RyUzagcT8IdUX", 2129212864)
      }) {
         addProperty(var120, var122.get(var126), false, var115);
      }

      var120.settings
         .add(
            new Setting.Button(
               S.d("bJuq4iC8jSY2Cqmnn8vaKA==", -1168477172),
               S.d("e8CXPzo5AY+FFePnl9dCw5gbiX8Dq2DEJ7xnsAaDCGc7anvOqrizm8JFHaA9XRamzEdq57/udGE=", -387119416),
               S.d("AcIrVSkaZj8=", 2061244983),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new OverlayEditor(var1.m, var119));
                  }
               }
            )
         );
      overlayTab = var116;
      overlayModule = var117;
      overlayAppearance = var120;
      final i var210 = var0.getTabStats();
      Tab.Module var211 = var116.module(
         S.d("LUHYSoiJveiunCawKP3Jq30A", 840900692),
         S.d("miqWogH8k0VJMB8eaXopBlgHXvk1Zs+pp03U+wKWVNBbZVd5SmhkTi8j1lfpxj7PkXWLMfHlw9aZsoz8YMfBbbNyvsV/8yjbpRMOjzpUrWGzywTFBuxkYA==", 1360144959),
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
      var211.bind = new Setting.Bind(S.d("nzgIVwReFop9OUMXKpfoCkl0", -892000915), var3.extraKey(S.d("580nH/hv5pSQAXnl8CwXdq4A", -348439179)));
      Tab.Section var212 = var211.section(null, true);
      var212.settings.add(Setting.Toggle.of(var210.starProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.fkdrProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.tagsProp(), null));
      final a var213 = var0.getRejoin();
      Tab.Module var127 = var116.module(
         S.d("uRiJejioXxr0oVWH", -1781068643),
         S.d("7SOQekLpck8eGudJsUTq9PVhIdNmgmTt3L9hUcCc0mxM0ktGsftu3rUTVr81KLzVZpM9T9BXgAgAeT49MPCCAreBqW8oqvyzccFFNDuRz2JHqQ==", 1904299992),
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
      var127.bind = new Setting.Bind(S.d("r7bU4/SGRPmFInss", 887325936), var3.rejoin());
      var128.settings.add(Setting.Toggle.of(var213.bedAliveProp(), null));
      var128.settings.add(Setting.Toggle.of(var213.aboveVoidProp(), null));
      final Recovered_0 var129 = var0.getAnticheat();
      Tab.Module var130 = var116.module(
         S.d("ApJHNFEUuxTZMrDVejkCledf", -1563546944),
         S.d("WZRMAapNeNmoeAbSuOoLQXUH/FXfqlM6yMiin3aUZIKFD+Pe8BCJoVBLrpodQW5fWk6NddHSTp/5dvLKy3qrP8S+Mgdp7s6znD4egw==", -163874544),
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
      var130.bind = new Setting.Bind(S.d("VmA38U5orLYWsjtGbqh1tYkq", -814633000), var3.anticheat());
      Tab.Section var131 = var130.section(null, true);
      var131.settings.add(new Setting.Slider(var129.flagIntervalProp(), null).unit(S.d("t1o=", -1004138929)));
      var131.settings.add(Setting.Toggle.of(var129.ignoreTeammatesProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.shouldPingProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.tabIconProp(), null));
      var131.settings.add(new Setting.Slider(var129.thresholdProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.popupProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.nametagMarkProp(), null));
      var131.settings
         .add(
            new Setting.Button(
               S.d("oxZ4tcaNW1UCsPRx8Ap06ZcT8S9PbtSH4krO7g==", -1224695129),
               S.d("ZTZ0aKSQqtU/lGPRzKXjWEMU84oDNQ/9pQ8Rs/6KeNinQ9JlEhk4niBwDfYZt28SzTD9MD+ns5H0ayXOb0Xn6CPG/sE=", 303457939),
               S.d("X+x7b+/NUfY=", -240099594),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var129, S.d("sYc99D775tksbLL383UIx2u5QKygBIj+3qGZmniF", 2045905560)));
                  }
               }
            )
         );
      Tab.Section var132 = var130.section(S.d("1o/GtUTTSpDqH2jm", -542664835), true);
      var132.settings.add(Setting.Toggle.of(var129.autoblockProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.scaffoldProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.bridgeAssistProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.stasisProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.fastMineProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.noBreakDelayProp(), null));
      final Recovered_2k var133 = var0.getAutoChest();
      final Recovered_37 var134 = var0.getFastMine();
      Tab.Module var135 = var11.module(
         S.d("19729TLN6KVdDbr88bZKQcik", 479253709),
         S.d("lphm5o6p2S80cUqslXIAMY9p9dBm2/Z2WY0YTS9/RF6/tYP63kzv4Zi4u44OCGmkD15yw/129Sw3tQ==", 1181255247),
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
      var135.bind = new Setting.Bind(S.d("54v7KiQ6w+MKc+MU81rBcvNB", -1408715033), var3.fastMine());
      Tab.Section var136 = var135.section(null, true);
      var136.settings.add(new Setting.Slider(var134.speedProp(), null));
      var136.settings.add(new Setting.Slider(var134.breakDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.decrementDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.itemUseFixProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.groundSpoofProp(), null));
      final Recovered_14 var137 = var0.getIgnoreFatigue();
      var136.settings.add(new Setting.Mode(var137.modeProp(), null));
      var136.settings.add(new Setting.Slider(var137.speedProp(), null).unit(S.d("Xjs=", -1061423278)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("AVF8a5aEWhsWVy5wwtl2qw==", 1757696798).equals(var137.modeProp().getString());
         }
      }));
      final Recovered_10 var138 = var0.getBedNuker();
      Tab.Module var139 = var11.module(
         S.d("akPI9mMWq08MWocciCEstHrS", -2033117495),
         S.d("ZvBCScpE33LuJgUIw4mraUZOyDVQYkRzREkzToZK3ubEdc1UFZsVPs6yXnl0zebi+qYm0wPXR31sKNxvLtjgbhOS1mtyuZThhuVje8tueAa1yVuD+RQ=", -102436663),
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
      var139.bind = new Setting.Bind(S.d("hG3sMalAueJ/vMfwZVqt6jZG", 668811743), var3.bedNuker());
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
      final Recovered_38 var141 = var0.getInvManager();
      Tab.Module var142 = var11.module(
         S.d("lBwembX5ZhOiVCpzRU5GCeLPH4QeVQ==", 358933698),
         S.d("lBiFsvK4rxG2WQ2l+VIZnexGlHaJQJ6Jmc8GuzZCxL50j5WhLZzTHVAjb8bDZpj50wliYOdAMSZ5U0+ow66BRVTZszpFABdhZ0L2oeHyHnZGjEKZ46ilEuz3LKc=", 152282445),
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
      var142.bind = new Setting.Bind(S.d("EyfagFiP4Vz70oeaQvlHR64rSC0Bcg==", 1820899892), var3.invManager());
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
                  return !S.d("x6i2fwwbrzA=", 1049992454).equals(var1);
               }
            }));
         }
      }

      var143.settings.add(Setting.Toggle.of(var141.mergeStacksProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.dropWorseProp(), null));
      final l var214 = var0.getOpsec();
      Tab.Module var215 = var116.module(
         S.d("JUxr23fRHgLRHQ==", 207968854),
         S.d(
            "beQAOFEikEeP8i3DTr/C0FsL/97N3aPl4xqwUgRyWLeDqoDox/eNeE1JMZiNq0WgDGefsqqEvciFjp+6kmQBd1aE1eJWtzMvTbYunJoQMSWniVPPfzb/W9t86+Ujk34BG1iy/uIrPfz+IWzH88s=",
            -1060563631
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
      var215.bind = new Setting.Bind(S.d("1KIFCwGqwKkItQ==", -1179724919), var3.extraKey(S.d("+DY+9R/+YvJjrg==", 1260845056)));
      Tab.Section var216 = var215.section(null, true);
      var216.settings.add(Setting.Toggle.of(var214.antiQuickBuyProp(), null));
      var216.settings.add(Setting.Toggle.of(var214.antiPingProp(), null));
      var216.settings.add(new Setting.Slider(var214.pingBoostProp(), null).unit(S.d("JeHpGIlp", -1698790641)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var214.antiPingProp().getBoolean();
         }
      }));
      var216.settings
         .add(
            new Setting.Button(
               S.d("g4994EB7DRDx7Q4F", -10858810),
               S.d(
                  "wrMHpNq4BIydJ8fU7K+frsE26/NGaOGb8+o3oEWp1Paj8r6P2LPzZSb8dkmdyCWGoUFsyU5zNeYj/h38eYiFQkZXyhZ4dQnaStzYPxAFnvSJT7oppL7oP9GyR1CkVR8qBaKRrk+rRMxScdnMvj32qKNRsHSBVEHLNOHjXx2hovfigER3",
                  -1274393391
               ),
               S.d("daiVk6Tk6LJSp/Hr", 859245494),
               new Runnable() {
                  @Override
                  public void run() {
                     ave.A().a((axu)null);
                     var214.setUp();
                  }
               }
            )
         );
      var216.settings.add(new Setting.Text(var214.copyNameProp(), false, null));
      var216.settings
         .add(
            new Setting.Button(
               S.d("RitV6bAciDvIQQ==", -143869099),
               S.d(
                  "V0z/QwQd+7Tt3SIhB4XhtYO/EA5Lhbss1iHA6V99+h77cv10DvwWDjk5RxKFFEpbtCpp9Wwo/2jxvPwLy2+WrEXw9DFFf1M2C0rZXgoDGk/AFtSbdW4PaRxrtOnuCM7QyWaQPllkxyayueMMDLyDlKf+s1oWaxYafP2p5w==",
                  -1528930274
               ),
               S.d("Vq/F+Sxeeg0Jgw==", -1425257348),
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
               S.d("Va/0NKOV6F05XedhBO1X4ZDmixypSnbDdgDu5g==", 1773946631),
               S.d(
                  "8eDkeTrXsV603tdz2ROnsO0+I9B8JdVrjDstj0F7or+h6tLL3DBlIJ+aNGJ5MLFj7YqEE1BtTJNnV3y9dK3W30f8xsbbInR1g0CttYRVthUq7JvqDuMSGBhT7wzsyXx1AqYvDq1my7A9Bh0yjNRg2fabuRMk4v3Us94wul7nEuUbLeJ2/JWVBwUz1EJ8fQ==",
                  -1026206841
               ),
               S.d("GhPPM691CnZk+is+", -983943741),
               new Runnable() {
                  @Override
                  public void run() {
                     ave.A().a((axu)null);
                     var214.setUpAsCopy();
                  }
               }
            )
         );
      var216.settings
         .add(
            new Setting.Button(
               S.d("ynSdEeGI6ZmEvOI40U0=", -1052250097),
               S.d("J8kcBjHdtPCPI3K7F61QRJgq6aTLAOKMOV6ZFERVzfGeE4s/59b6kS5wnwewPM7kIs3J+TFmqh0KBKR30+aQ/Bhev/vESVvuQCpYugSH+FLe/A==", 1979399457),
               S.d("Zno69wiY4EgJqIOKmiM=", -1326185001),
               new Runnable() {
                  @Override
                  public void run() {
                     ave.A().a((axu)null);
                     var214.restore();
                  }
               }
            )
         );
      final Recovered_3x var217 = var0.getAutoLeave();
      Tab.Module var149 = var116.module(
         S.d("J0C4GX8/HzNoHZnwEkxclD7A/eI=", -836928259),
         S.d("ZkgX/T66e5dlHrUN4C6GZ1RIQgGlnTzidtu0pYF0476bDuvMtLZhY0Ljt/O4497uKTpmIHm3wBkAAg20", -289667173),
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
      var149.bind = new Setting.Bind(S.d("ueHLHOCbzP9y7L8NWfDBXuAuCyU=", -1222486716), var3.autoLeave());
      Tab.Section var150 = var149.section(null, true);
      var150.settings.add(new Setting.Slider(var217.healthProp(), null).unit(S.d("RKBG6Qat", 776099662)));
      var150.settings.add(Setting.Toggle.of(var217.inVoidProp(), null));
      var150.settings.add(new Setting.Slider(var217.voidFallProp(), null).unit(S.d("D37M3M4Nig8RUjxI7wU=", -2061464920)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var217.inVoidProp().getBoolean();
         }
      }));
      var150.settings.add(new Setting.Bind(S.d("1AuXWH1AoeX3jzF1uZjQkCnRo6t2aVNrLacNeg==", -553383837), var217.leaveKeyProp()));
      final StatusTracker var151 = var0.getStatusTracker();
      Tab.Module var152 = var116.module(
         S.d("zeC/na4csfXNWvTL+Bxj6ViZ8kjzHeysPustDg==", -531598699),
         S.d(
            "a+l9kfcLp0rqhFsZWiFkI4ebq+wtg8w8oBrftCjdfffiOd25rKUvKtU15Qof2aTZRDv32T38vQPO1lOIr+hkNfDJXmRsh78PmSUyvWbQLhFAjIqA+efNUqKBmVBCfudw7Dc41j26",
            -1195014894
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
      var152.bind = new Setting.Bind(S.d("fFn5JDGt3FU0+bzLzZR8sVuVklv7WwycDLPeBA==", 701331751), var3.statusTracker());
      Tab.Section var153 = var152.section(null, true);
      var153.settings.add(new Setting.TextList(var151.targetsProp(), null));
      var153.settings.add(new Setting.Slider(var151.intervalProp(), null).unit(S.d("knYlag==", -858585663)));
      var153.settings.add(Setting.Toggle.of(var151.offlineAlertsProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.soundProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.showHudProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.onlyOnlineProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var151.showHudProp().getBoolean();
         }
      }));
      var153.settings.add(new Setting.Slider(var151.hudScaleProp(), null).unit(S.d("BQk=", 297649458)));
      var153.settings
         .add(
            new Setting.Button(
               S.d("gihTTwDKSDC2qlTVL/3usorfiGHJoOni", 1488421355),
               S.d("Ft1Qg9hbi5H+XsS1pC+zTJ9JlUDCN12HXOVPxZaGAcu4W1GnDC1+SIuuKxcaPM6l3G8fXBD3bNSeZk0qsJM=", -697781864),
               S.d("6ZxNDPoh56Y=", 2058015817),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var151, S.d("TOvPu6MqzMPG8N25qn8ZgB9dd4OY9WS69OtqkQ==", 1639496477)));
                  }
               }
            )
         );
      var153.settings
         .add(
            new Setting.Button(
               S.d("g8oav296SnVMkGmL4R3zhQ==", -445114235),
               S.d("N1Z3t7FZUpf7noOEbfYI+mlrZILToAYiKlZbSixaOQMcbsAjrk2V2FOAFIUzzbFvI6ONLW2nFpHzlmCCNpxHXEyObNCbqXodjTmAv7m71FrfiDXVTLoFGyMl", 1216595971),
               S.d("Y29ZYnhkjUk=", -2082712503),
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
         S.d("zBrDOzZfMhKHlW0qViOd5KOM3aif5zxL", 1933556526),
         S.d("HIEuv3kv/GPOxkuMzLjxk89aLcjendk0kCC7hU+yUdsqw12edGZRrk5AyidfgX2Sx5LzP8riv2nurw==", -1419431203),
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
      var155.bind = new Setting.Bind(S.d("De790n4m+xKH2qp4qvwLziivfZWoHlrA", 404292333), var3.bedDefender());
      Tab.Section var156 = var155.section(null, true);
      var156.settings.add(new Setting.Mode(var154.styleProp(), null));
      var156.settings.add(new Setting.Mode(var154.modeProp(), null));
      Setting.BoolGetter var157 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("cD4/D9HF88KUTQ==", -1487422657).equals(var154.modeProp().getString());
         }
      };
      var156.settings.add(new Setting.Slider(var154.swapSpeedProp(), null).unit(S.d("Lxg=", -1511181207)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.aimSpeedProp(), null).unit(S.d("QjU=", 1209751524)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.sneakSpeedProp(), null).unit(S.d("GWY=", -2142037446)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.fovProp(), null).unit(S.d("B/4=", 1746720232)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.blatantDelayProp(), null).unit(S.d("QVyxiQ==", 588733186)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("zM0Xnf3cSGpNc6rteYs=", 2078936669).equals(var154.modeProp().getString());
         }
      }));
      final Recovered_1y var158 = var0.getReplayRat();
      Tab.Module var159 = var116.module(
         S.d("+svTHreHnLK6Z0PQbLD6eFD00Lo=", -1994942457),
         S.d(
            "9hQvIUsXq14LjBvKnRj+zH2x66zugeAWs7cA2i1aBi5pGZ+S2kfkwkMMe3L4O7/Th1qPq/HDCF/rkSPtNrCZD45bD6Mm9hP24OzvIQK5t6RDIjsAV2j0Aa0eR6iLKK7tD6vbSscjClLo+jsqSYvbZ15BtC3erLxfjNg97w==",
            1074221672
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
      var159.bind = new Setting.Bind(S.d("/X18VxIe8I26VsVVV6NdybGNXLk=", 1050624611), var3.replayRat());
      Tab.Section var160 = var159.section(null, true);
      var160.settings.add(new Setting.Slider(var158.repeatsProp(), null));
      var160.settings.add(new Setting.Slider(var158.delayProp(), null).unit(S.d("pVBCsjGz", -1933884122)));
      final Recovered_2x var161 = var0.getBlockIn();
      Tab.Module var162 = var11.module(
         S.d("jCKWfLURuwsTTZ4kMT6qvg==", -982192773),
         S.d("q0JoveFic406+WMMimVxIFC30pcqxo8fwhyrvdWgIt8BS2I+hoiMSBe6VSPn6O7BPSUu8X/cv2EfC8ZWPtRuv3bLFgru45JBW2lbxgXZzPCesvDq53S21dyuN+Wz7Oj6eDQ=", 935028814),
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
      var162.bind = new Setting.Bind(S.d("RZNH/AFkHyqbK33JC3c9zQ==", 884961988), var3.blockIn());
      Tab.Section var163 = var162.section(null, true);
      var163.settings.add(new Setting.Slider(var161.speedProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.requireGroundProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.progressBarProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.strongestProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.saveObsidianProp(), null));
      Tab.Module var164 = var11.module(
         S.d("4R4M7iD6acjCPvzUfwPC48cbYC0=", -2128326296),
         S.d(
            "QdSizK5g7bbEQEdjKxW6OjvIbmaCR7+pGCf2v7i+MVtHr7tmcZOymjJPAlUvuyqnXufXzRq4Z/6EKTfKnPtmzWZpx9nNZQMdATzsnhOqn3UK6PQxA7K/IqXmyW8NSEJz/jokzB0CI+NYKSiURWZVmA==",
            -1914887981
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
      var164.bind = new Setting.Bind(S.d("cWKVknb6mL2N+BxKPHk3zoGhnRo=", 914775687), var3.autoChest());
      Tab.Section var165 = var164.section(null, true);
      var165.settings.add(new Setting.Slider(var133.speedProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.closeWhenDoneProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.scrollWheelProp(), null));
      var165.settings.add(new Setting.Bind(S.d("bSEQYix8359ksHz8X3+m+C8k8atFDV96RNYEfLtBNRUGwjxX", -1685328540), var133.depositKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("mBCKyyEjnpOpzRr96TpmyCxjg9JcKhniKDmpQGHJJVw=", 1283723406), var133.stealKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("x3TOJa2gdc3XyDEsnaaqtAzdXHW5I+gy3X7MBjxCrWaKYiY3TFlrHLSJ3YI=", 1205233142), var133.depositAllKeyProp()));
      var165.settings.add(Setting.Toggle.of(var133.allWithShiftProp(), null));
      Tab.Section var166 = var164.section(S.d("QUsJqs6HmaWs0A==", 957861681), false);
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
         S.d("CvrVu5ET2AeYr8x8MyzvQ05qQCg1KgYhr0D7fA==", -1031506978),
         S.d("6ekXeMoBWPvPAZoUt/1gLpuswTqG6idtFLgki8RE5igH1RqPtvYNwRNYvtosTb8/YK7OS8N+PZZ2srUjY49ReDQf8T1NCWjmxQ0k37kJQT+jWGkI", 1736797572),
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
      var168.bind = new Setting.Bind(S.d("ZXAJdK7j9AplnviwsPV5krtuctzpZLAMBqs/DA==", -1254058241), var3.voidResources());
      var169.settings.add(Setting.Toggle.of(var167.bedAliveProp(), null));
      var169.settings.add(Setting.Toggle.of(var167.aboveVoidProp(), null));
      final Recovered_2w var170 = var0.getBlockCheck();
      Tab.Module var171 = var116.module(
         S.d("Zah8TwKj54BMFSjwPNHTPTrFDHoFgw==", -1625106683),
         S.d(
            "aI4u4H7PV8W7Y6pZE+s0mjUSTxqQFwNujdWlOj3bM1NTABFtGz+tHNLid9Zx97KyXhX5jNV4epTyMao5sxkk1SD1oyR+vqcmV66Ly4+NPQA+Q4yeXmoEzm/rfP82ncBygO2A8Nwa5jieLsfGfVEdBqO5851EQQOMR32UNdFRvEPfgfNKrXwUs2jxuox9I1N409Wf2e7iR9GDfSPurPgsCJCYgUU=",
            -742124919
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
      var171.bind = new Setting.Bind(S.d("ye6l3S3d3ag0Zu2hkbKjZA9UGYQJ1g==", -992616302), var3.blockCheck());
      Tab.Section var172 = var171.section(null, true);
      var172.settings.add(new Setting.Text(var170.queueIgnProp(), false, null));
      var172.settings.add(Setting.Toggle.of(var170.redirectProp(), null));
      var172.settings.add(Setting.Toggle.of(var170.debugProp(), null));
      final p var173 = var0.getPartyDodge();
      Tab.Module var174 = var116.module(
         S.d("Eh+H+rkaO8yTjv8OwxkYbJT7zgnDnw==", -2018461339),
         S.d("znIY0ILBUB0aN156k0tWeVAQu3V05HcFNTAYy8dr2U0UjYFV5S8FRV4yaj4VYnUd7pVrNOFeZBtUZ3qVNzgArAbIi65KbIcyi5fspF07", 405020072),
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
      var174.bind = new Setting.Bind(S.d("YlLXBAKaGUeAAb9/JMs654T7pzKsow==", 356394050), var3.partyDodge());
      Tab.Section var175 = var174.section(null, true);
      var175.settings.add(new Setting.Slider(var173.thresholdProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.twoPartiesProp(), null));
      var175.settings.add(new Setting.Mode(var173.modeProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.emptyLobbyProp(), null));
      var175.settings.add(new Setting.TextList(var173.mapsProp(), null).noun(S.d("A11T8Osd", -634248751)).unique());
      final Recovered_6 var176 = var0.getRankBegger();
      Tab.Module var177 = var116.module(
         S.d("5UoZxQvl1xvET19aDurj0NPBxK2mgA==", -1105383077),
         S.d("kqLzk4pzDemwCMAdQjaOuC9t8IYSE1xyLc/ZaSyOhFU847xTF0LQOPf69c89zlB1yKs9IE4/tGNFked+35oIl+xVMuDM5ZSbTSq2yHJKpIe2BRB3nNg=", 1410305856),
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
      var177.bind = new Setting.Bind(S.d("gA2uw/3WWgSYL5Ns6gbmEzUJ8QeleA==", -1545515410), var3.rankBegger());
      Tab.Section var178 = var177.section(null, true);
      var178.settings.add(new Setting.Slider(var176.lobbyProp(), null));
      Tab.Section var179 = var177.section(S.d("i925I6d9Trb+2ZHh", -2006511910), false);
      var179.settings.add(Setting.Toggle.of(var176.takeBreaksProp(), null));
      var179.settings.add(new Setting.Mode(var176.breakModeProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakEveryProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakLengthProp(), null));
      Tab.Section var180 = var177.section(S.d("OS7K5OcB37pmOQ==", 361711481), true);
      var180.settings.add(Setting.Toggle.of(var176.autoAcceptProp(), null));
      var180.settings.add(new Setting.TextList(var176.thankMessagesProp(), null));
      var180.settings.add(Setting.Toggle.of(var176.begOnGiftsProp(), null));
      var180.settings.add(new Setting.TextList(var176.begMessagesProp(), null));
      Tab.Section var181 = var177.section(S.d("RedSDNzes3I=", -400057527), false);
      var181.settings.add(Setting.Toggle.of(var176.replyMentionsProp(), null));
      var181.settings.add(new Setting.TextList(var176.mentionRepliesProp(), null));
      Tab.Module var182 = switchModule(
         var116,
         S.d("Fne/VqBe+z+J7mcBf6T0lA==", 153073982),
         S.d("t6JwwX4j8jkju89RU+dRCL8HvYEB4Lqs+hY9B6LipwwU4mw76SbHZ/r8XBYz4CiriBrJI3ZufiO4ZrxVRJSBGQ==", -7424063),
         Recovered_1k.master(var0.getConfiguration())
      );
      var182.bind = new Setting.Bind(S.d("wBktBeONWka3PMN55hsIJQ==", -1716198244), var3.bedWars());
      var182.stacked = true;

      for (Mod var184 : Mods.all()) {
         if (var184.isPart()) {
            addPart(var182, var184);
         }
      }

      final Recovered_46 var218 = var0.getGenTimers();
      Tab.Section var219 = var182.section(S.d("01KTm2c5R67X3tWRg9qfD2JB+9UXsIuYXEeelNhRvyY=", -1173812056), false);
      var219.settings.add(Setting.Toggle.of(S.d("9xyrAUCh78jaUVuAwKc=", -41154507), var218.enabledProp(), null));
      var219.settings.add(new Setting.Mode(var218.displayProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showGameTimeProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showByItemsProp(), null));
      var219.settings
         .add(
            new Setting.Button(
                  S.d("5tTrrPtXfaAc0Y7YQAcFSlLl3u8i1yp/", 886884161),
                  S.d("me+t8QCoSIy/tpmXBPD8BtEvWDP717/CNrmZZnhVMuCXrPzkjUa2eap4/nrWBh0s", -1703434231),
                  S.d("zbnOJko2sWs=", -267137281),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1 = ave.A();
                        var1.a(new HudEditor(var1.m, var218, S.d("NPbzWIskyu0uOM/Tf2nooMn2dqZ2Mw1OWJE+34NcSjk=", 1401911837)));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return S.d("87sg8ur5", -469283685).equals(var218.displayProp().getString());
                  }
               })
         );
      final Recovered_2p var185 = var0.getResourceTracker();
      Tab.Section var186 = var182.section(S.d("ng8PULy6Ck+pPmV5jsu8BYOiABEAbPSwXT39oeGints=", -1473325337), false);
      var186.settings.add(Setting.Toggle.of(S.d("AePQPW47C222h73bvmw=", -1530086856), var185.enabledProp(), null));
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
                  S.d("LmhRDMkRpT7g5TNKt8YnbhZUFiwzObza", -1771258920),
                  S.d("JxfvAo+oKc64A1K1+4xstssbNnSOGTcP3tInoJiAud5B12CrfHrvukYmGzB5LqjqRf647aHozQoB8Qoa9puO/6GA5/GA+mQrB0zv7ohv/Ckh5omu6Ps=", -1073072829),
                  S.d("PDuSIP3KY3c=", 439401986),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1 = ave.A();
                        var1.a(new NametagEditor(var1.m));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var185.showCarriedProp().getBoolean() && S.d("v9AuofDTUWaJCg==", -1034845077).equals(var185.nametagPosProp().getString());
                  }
               })
         );
      final Recovered_1d var187 = var0.getTeamUpgrades();
      Tab.Section var188 = var182.section(S.d("D6JsNgXaRKfB7pQfdY+dex5BOS++E2EKiKw=", -759719339), false);
      var188.settings.add(Setting.Toggle.of(S.d("iFr6Yxpzdghy7ptZb98=", 1229130639), var187.enabledProp(), null));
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
                  S.d("ACWatPe9u/IkORujis5AcInYbu2t7yqy", 809866636),
                  S.d("zFQvyPMBane9XjLRitepMVYnv0uAHK5qULIa8Syu/vlcpJST1F3gIjbjzbRsjf+UlNzmzyQ502H5c4qg87OpcKFlnvKr9hWAumA6jc3zlxyxbcCfBt0=", 1437672594),
                  S.d("9wpev5OFZgo=", 352202767),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1 = ave.A();
                        var1.a(new NametagEditor(var1.m));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var187.inNametagsProp().getBoolean() && S.d("uBlE6WS8fcLt3A==", -2105408660).equals(var187.nametagPosProp().getString());
                  }
               })
         );
      var188.settings
         .add(
            new Setting.Button(
               S.d("muZBluuqXuC6aakwjQHG0wNUqMejlwEQ", 663470349),
               S.d("wlSBlvEn8EW9vvVaHO5Ws4oXt0qertNUqn5loXRP6JxGZG3UByg3gVOkKtkGO6ne", -965194196),
               S.d("1EKWuW69iNs=", 224551296),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new HudEditor(var1.m, var187, S.d("KWcTliOIzL8C6DEqic7Cnd/Xk6pvX5lD230=", -1315621589)));
                  }
               }
            )
         );
      final v var189 = var0.getLunarSpoofer();
      Tab.Module var190 = var116.module(
         S.d("ldXjJmLnvABT8ES12aelCTBOXymsnpaMhlk=", -833626152),
         S.d("2W6I/tS5U9d9tx5yL0K3teC08gJJvwTN3t+mTaIH7QuE1KAFIWuRtEbYx12hWhN3u8dRGHumO9czRxVmPx7d5p2w", 1888693161),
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
         S.d("cOeC51ZOqhIWwQJrpNqvrTAOIlGnkkMZqpE=", 1306691586), var3.extraKey(S.d("wgHSjmuOtVCiuws3tf9vkKgvjU2xaMpVOlk=", 1829237083))
      );
      Tab.Section var191 = var190.section(null, true);
      var191.settings.add(Setting.Toggle.of(var189.showLunarPlayersProp(), null));
      order(
         var116,
         S.d("e9KcXmUiT/+hVJQuNVg=", -1201297774),
         S.d("sLGQZ/n8iSwPdeZbBXiYwUuX", 1371436442),
         S.d("n/QCbqHzRc3acQZmUK0GOtQo", 123750927),
         S.d("yLKU4UBI+p9GWw==", -1719942054),
         S.d("IHg/fc32NhHeeT3yrvf32A==", -1911822014),
         S.d("1rX9z1VwU6fxJdN6tzseGUe+5CVQUusSF3/Mmg==", -1354445928),
         S.d("5PKv58zcrGSHd4IxD2qlYZBnIWFdIw==", 1024242249),
         S.d("b8gV4M1Ddu/zFWbxrQ2oSCX2i9Mzeg==", 1839982753),
         S.d("YXOgKxxgEgjK0hC2m6dKzmRhdlI=", 1489832962),
         S.d("P8wjeuzoDF3Ex9rz", 979425987),
         S.d("uP9RH1uc48MauQi0uJG6d6vQUR4u8mybbZIKlw==", -224434257),
         S.d("T8eKDcwcqeeVscxq5pm8IaAla0k=", 156374211),
         S.d("0gGemrmNhR05lcaK6ognoTI50GRlZg==", 1161430076),
         S.d("OWDWSvyRVkEgfCv8CeMm5SvR3/cElsKCk/M=", -410924860)
      );
      var1.add(var116);
      order(
         var11,
         S.d("quGYsOYcdCX7KqN6o4zYuviV", 812030365),
         S.d("qL1pR/0kr1xBGYYHUye6Dt0L", -1841637752),
         S.d("zjBpyY5e9Mr06PP9nv9ydg==", -152217068),
         S.d("6tnr4QLx7v+3k+TfOYdUMY68SeQ=", 1439762993),
         S.d("eyvoXuxP/BuzYL19uFXWxcCt+6klp8wo", -1307500447),
         S.d("pSBitAsTqzybtouQnmMCLkEEX5Kctg==", -1710593553),
         S.d("ul45e9ltZ29hBVV69fzTLBH0k/0ONzJaOxA2NFZwYRus7Q==", 1714965798),
         S.d("bLM8GvNxPXG6jSewDH7ylp5rWjI=", -1361790155),
         S.d("bViANRGWR48pSuyA", -375287027)
      );
      final Recovered_1b var192 = var0.getCosmetics();
      Tab var193 = new Tab(S.d("CFVgtvYbz/O2KJod75hkjJXG", -1127646091));
      Tab.Module var194 = switchModule(
         var193,
         S.d("W0FTJsjkgs4=", -734982031),
         S.d("SHCZqNf3hGPxOhUN0o9Z0zRS7id871/MSkFNLQrG/C4KCRUQiMQ2N0CTq60gvqHWolvAsqasAFZLSRiFQWuxcUMKEO0tmPon44N44DPpLbU=", 927751792),
         var192.haloProp()
      );
      var194.bind = new Setting.Bind(S.d("oJl0/uHcPRE=", -1289984370), var3.extraKey(S.d("DYb0NIyzku0=", -1872469865)));
      var194.section(null, true).settings.add(new Setting.Cards(var192.haloColourProp(), null).art(colourArt(S.d("7I4YmpJJd1M=", 30691730))));
      Tab.Module var195 = switchModule(
         var193,
         S.d("2jxPACKmmsU6S/YM+C5wesW/1Kki9g==", -1545591268),
         S.d("knMan7MwRdfDtyCAHE3Tt7KDfv9Q0bVs+NNifLEgZBrq5gbhk4zAcAVVZKcWil4+cFq2166U4Jn84q42Hq7H3Ct24BlmZenlglVAI8wJZynQfL0/LKKZDw==", -2079299075),
         var192.wingsProp()
      );
      var195.bind = new Setting.Bind(S.d("sY8ulU2NoMdg2EiUh2edEPYBtKU0rQ==", -152341098), var3.extraKey(S.d("dHFDGeKeJDYKPSwy6h/QbT4ErfoOVg==", -1285849292)));
      Tab.Section var196 = var195.section(null, true);
      var196.settings.add(new Setting.Cards(var192.wingColourProp(), null).art(colourArt(S.d("6I1770y0D7E=", 320416624))));
      var196.settings.add(Setting.Toggle.of(var192.flapProp(), null));
      Tab.Module var197 = switchModule(
         var193,
         S.d("CZ+HjG0zTWwIxdtTnD1yrA==", -1539689419),
         S.d("Fk+mcWYkMjdIx2NOsb1WSlcjo9vL+v0pkbJgBMTkVnmNEnwfCu+14Evt9IsVMrEM3YKUnJqf/82N2gZCjskUFULqIYBq4Apo4WHS8EGC5Oh1IA==", 1829488505),
         var192.earsProp()
      );
      var197.bind = new Setting.Bind(S.d("+b/BCx9rGOC0N2bye1sZMQ==", 1963754182), var3.extraKey(S.d("pO3PLoT2j+VQEA9Ud8U9Jw==", -996460472)));
      var197.section(null, true).settings.add(new Setting.Cards(var192.earColourProp(), null).art(colourArt(S.d("KoOywKMg", 930633381))));
      Tab.Module var198 = switchModule(
         var193,
         S.d("VxdLLfjM", 1612917592),
         S.d("4uj8MsyBaQmPzATNQQjdM+D4MpCI8OwKKihQp5e6w/KL0XRLmbsfRm1jpaGuI13t5KDslZPqgFPTZUog4HvpA4zcEL7uHqBmMZ6kJ4BkpXM=", 1507778927),
         var192.petProp()
      );
      var198.bind = new Setting.Bind(S.d("Y4wtBRPh", -1711339771), var3.extraKey(S.d("ia7kiM4+", -833656474)));
      Tab.Section var199 = var198.section(null, true);
      Setting.BoolGetter var200 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("/2CZDAiv6tUMvw==", -1342362317).equals(var192.petTypeProp().getString());
         }
      };
      var199.settings.add(new Setting.PetCards(var192));
      var199.settings.add(new Setting.Mode(var192.bunnyEarsProp(), null).shownWhen(var200));
      var199.settings.add(new Setting.Mode(var192.shoulderProp(), null));
      var199.settings.add(new Setting.Slider(var192.followDistanceProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("kkrxaWiGBkXK5bAM", -202083856).equals(var192.shoulderProp().getString());
         }
      }));
      Tab.Module var201 = switchModule(
         var193,
         S.d("4pLQzayRVFc=", -742171690),
         S.d(
            "QodUoYmg9MlLeh2Da4dPdLfe9ZNn4EPUVDF12DAn9TqJhAXvNYyEqssy6safawmyQTzzBQt2IWtJknkw9M8adAmVWqrgqxw7n0B3Pwi6UEImghuCpBhPivckeQSJZ+X8VUBpxzCgJcKeGeQsX0Yjv9TuAUeewaYMZrvSJI6eklyObRsCapK/4xeG29nb3Hs44dQ7cZD4JMZR3k47FxM+Hg==",
            27097150
         ),
         var192.capeProp()
      );
      var201.bind = new Setting.Bind(S.d("HRaT8naFbTI=", -1707729742), var3.extraKey(S.d("gTXJ+1+8uBU=", 1587168399)));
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
         S.d("1sScsHdeJslOUHPNCrC+5O/V2waQAe3M4zTc06Fs", 1235999215),
         var0.getServerRotation().enabledProp().comment,
         var0.getServerRotation().enabledProp()
      );
      var203.bind = new Setting.Bind(
         S.d("o0EImkDzqjXERbW4Oei1pcefsgKuTTsHj1SKrZj/", 183191462), var3.extraKey(S.d("hh2yppa/AyErQ40jgct/vF8PmnWcBeD/CjdrI6uy", -212885145))
      );
      Tab.Module var204 = var4.module(
         S.d("y5haehKpQIABwaGBN5ThtKHz/5TsRQ==", 317979336),
         S.d(
            "G8JRR3iOtvQMpN/FCVrcrIRCIUaARxgHsTuAb7SGops6sUWCbkNPtHI/VxmysBbijEA9vk7fxOUdufAhZpdvBH1ncfoxV+uiWcvBOuAxAvicBAD83ZI0p0Q6KSXWeDTWalPPoEhJ+Wk1dw4XG90w/IoGObhBEUpZvdNgMs1iHoxKahFw14Nj0wbUu4XSxRr6lHpMFNUapTOcHCnvBQc9DiS4rk0e0CBnVapew2OT7rc=",
            -1585801741
         ),
         null,
         null
      );
      Tab.Section var205 = var204.section(null, true);
      var205.settings
         .add(
            new Setting.Button(
               S.d("pltgjuaBmV7q2Y/O2i+pC0jL", 1359282729),
               S.d("xETVBtMm90dvfr9WGJyMNsnnAIhoc64tiX8MXbhm", -771237134),
               S.d("u2jvq26u4k0=", 1110337821),
               new Runnable() {
                  @Override
                  public void run() {
                     ave var1 = ave.A();
                     var1.a(new ChatScreen(var1.m));
                  }
               }
            )
         );
      var205.settings.add(new Setting.Mode(ChatSettings.get().popupsProp(), null));
      var4.modules.addAll(configModules());
      if (Uninject.available()) {
         Tab.Module var206 = var4.module(
            S.d("Jr9CgKd5EYAyyFQ7HOnKsA==", 1791993041),
            S.d(
               "JtR2ALPyogZA69SoK+NMnn9Ji9EiJSGfJLGnGwOVDVJMwxoQMLxqtyijBHHOEf87TE0EhbWsCr/EBpmAo7w6aDpiKro2BldUB04k+NRMEWja3HHLIl993QoFxRWvuFrge67nCMZMQs4wCfwxTUVKdcd9riZm69BNg0s9dJNAcpSUO/KGub94RAu6WbG0SULrlN0tAXn5mIUN548E5DeoAyJyfZi7MP3VYgfbyelL0g5E8zSluz/QfeluxtLkJQ==",
               209736274
            ),
            null,
            null
         );
         var206.section(null, true)
            .settings
            .add(
               new Setting.Button(
                  S.d("6buuCuAD5S7+kp/10JU9FA==", 1090661811),
                  S.d(
                     "HUk1ChdjG3wuAlXSgdK7tMrgbN28VVVKoL7BIvguNnNe0IfiObJUM888L6EHxDwluaUz0xwFuHbA9BXL8mQe893G2TifaRfJbY7A9N3f3Dlv8/MnoBqlVvoHY2PXu0kRyLftcZSO1YB2q8LKANyKrh/OO3HgPJ5Xv7agIl+eegGaqpj6bFZVoaClVgb2oIDyDV9UHR/tk89oCr/wggCeth2njmku6kVRNZExR3JL3KSfiYYWTLgyPv1YlecGcG1cv1ip8b7T9KDTPDOB9hdIahBNXI3W0YsG41+3bJbHhnCjXZocRZPfu+52tERrxWALMFGf6sYAHjNQhEPPN4td9Ak9+gzQdvyGv+6uW2AnIAR9ETUQ+KvQIS89pyPxBrRCFwpJ1gtn27UALJIt7oPzKHuCfa6k7spYc+s=",
                     570519572
                  ),
                  S.d("WPSkcpvx1RZu/a+/Ya41lA==", 1570801048),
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
            if (var209.getter != null && !var209.config && !S.d("B4rjZEtjmrToZV6T", 1826950119).equals(var207.title)) {
               var209.listed = var95.shownProp(var209.name);
            }
         }
      }

      regroup(var1, var6);
      favoritesTab = new Tab(S.d("/1m27pJXsM/nPs57NxQFS3gC", -1524119610));
      favoritesTab.aggregate = true;
      byte var221 = -1;

      for (byte var222 = 0; var222 < var1.size(); var222 += 1) {
         if (S.d("L/fikvR3Uvp8E9nXmMc=", -968087040).equals(((Tab)var1.get(var222)).title)) {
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
            if (S.d("vm+0WnCx5jc=", -1821931826).equals(var0) && S.d("jjCnACu6OIG2c7owOZw=", 1837902941).equals(var1)) {
               byte var10 = 16;

               for (int var8 = 0; var8 < var10; var8++) {
                  int var9 = Color.HSBtoRGB((float)var8 / var10, 0.55F, 1.0F) | 0xFF000000;
                  Draw.round(var2 + var4 * var8 / var10, var3, var4 / var10 + 1.0F, var5, 0.0F, var9);
               }
            } else {
               int var7 = Recovered_1b.swatchColour(var0, var1) | 0xFF000000;
               Draw.round(var2, var3, var4, var5, 4.0F, var7);
            }

            Draw.roundOutline(var2, var3, var4, var5, 4.0F, 1.0F, 1342177280, null);
         }
      };
   }

   private static Setting.CardArt capeArt(final Recovered_1b var0) {
      return new Setting.CardArt() {
         @Override
         public void draw(String var1, float var2, float var3, float var4, float var5, float var6) {
            jy var7 = var0.capeCardTexture(var0.capeUrl(var1));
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

               if (S.d("608h0c5F6Gcb8l+R", -1925465285).equals(((Tab)var0.get(var6)).title)) {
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
               var11.section(S.d("I5tHwnKl2Hw3IMUb7g0SOg==", 1175174239), true)
                  .settings
                  .add(
                     new Setting.Button(
                        S.d("EsYNduqli61HyioXI8OE1Ys9mftLWoXP", 1201887847),
                        S.d("3KXsEvERS237riSdRmzVg7AA5BWyP8proT1gd32UvXFMien5xyPkQ7Y0NgPHQIUfa26oDzPttq8eh6o26+g=", -1442663785),
                        S.d("CW4NA28hLPA=", -1421492588),
                        new Runnable() {
                           @Override
                           public void run() {
                              ave var1x = ave.A();
                              var1x.a(new HudEditor(var1x.m, var12, var3.name));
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
      var3.settings.add(Setting.Toggle.of(S.d("RQW8j7etVSIxOWKgT3c=", 1794133649), var1.enabledProp(), null));

      for (Mod.Option var5 : var1.options()) {
         Tab.Section var6 = (Tab.Section)var2.get(var5.card);
         if (var6 == null) {
            if (var2.isEmpty()) {
               var6 = var3;
            } else {
               var6 = var0.section(var1.name + S.d("JPYj4xkt", 1117029778) + var5.card, false);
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
                  S.d("K5bHjHppXfQAVxbiUwQv+EM/rxWOuMD6", 494425026),
                  S.d("JspPZ4QiXAN2PTFlbiVhIDfFJUt+H3wtg7HEicboDxM=", -855339861),
                  S.d("JNZNIWIArI0=", -1352747602),
                  new Runnable() {
                     @Override
                     public void run() {
                        ave var1x = ave.A();
                        var1x.a(new HudEditor(var1x.m, var7, var1.name));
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

         ave.A().a(create());
      }
   }

   static void rebuildForTest() {
      rebuildConfigsTab();
   }

   private static void configResult(String var0, String var1, boolean var2) {
      Conditions.message(S.d("TJkZ7XsIA4aGgvTn+Nc=", -1977886230), var1 == null ? S.d("RD793Q==", 1616849844) + var0 : S.d("I97slA==", -1629530825) + var1);
      if (var1 == null && var2) {
         rebuildConfigsTab();
      }
   }

   private static List<Tab.Module> configModules() {
      Profiles var0 = Snowy.instance.getProfiles();
      Tab var1 = new Tab(S.d("A49XUMUM7osIAkAG9K0=", -439692431));
      Tab.Module var2 = var1.module(
         S.d("fpGJtU8wDFau6LC9ytI=", 1242207451),
         S.d(
            "XDneocfYbXHDWg6x57Irke6WD39cdwEFUP19BsAfxlyzh1G43x1hTgzphP+vQPuClgyh4AMbuuT1ZLGlDi6FCrx0R0LOIoMZ1EfKtQoHP/jh3rBlYF7Ima7O9xnflP61FQsUZHPfRcbNe64O",
            299081790
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(S.d("EGSNmerCiBhfUl/gQ78=", -1941172892), true);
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
         S.d("ozGWfuKHIKrFfCdexSo=", -1778119276),
         S.d("lZowdZt+zaccFZ30rPdbBnSQf1S8Jg==", 1737456386)
            + var0.list().size()
            + S.d("RiRiAysV5r7o3+k2MwPoMGsBL4xZVMXSn9YWS4ezlsaKzCZN/A+9T3x/gX5jIJrHonRkJhEa", -1084542112)
      );
   }

   private static void openConfigFolder() {
      File var0 = Snowy.instance.getProfiles().dir();
      var0.mkdirs();

      try {
         Desktop.getDesktop().open(var0);
      } catch (Exception var2) {
         Conditions.message(S.d("bMpjlyz639K+vyw47ho=", -440603946), S.d("hJcrJQFA3auAir8CP82MDUN4SU138B/uPES2tOv1QyuQwg==", 1602766469) + var0);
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
            if (S.d("FUbYmHF4SyuOOth9Uwk=", 1206678731).equals(var1.title)) {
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
      Tab var1 = new Tab(S.d("2DFLZC2xHnNPm7QXtvs=", 1243843874));
      Tab.Module var2 = var1.module(
         S.d("ge0u6SG/H4VG10TxEkuGcMtLw8E1WFrI/nUlMg==", -2034496787),
         S.d(
            "qU6pg9XMCuSI1tTxjIp1ah4Vl0jgZYNKCbojU0gqFy4epnPNaElheWM5tBMfNrXU5jc22+8zfMn0AfNvkw5ti3ft24ohsdMgj0BTPtQCb5dBK39CCvR5L6Me9gLEnHpmArTeZTLs7U2/Yv3D0wbGYw==",
            -1237242535
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(null, true);
      var3.settings
         .add(
            new Setting.Button(
               S.d("vFoX4KFPy4zEjcVuW3YOq96L7yY8oiTiKHTSsw==", -1881747109),
               S.d("7+mnc81xUfyhb1cc980OyRamMyb1AdIidosDFF8OquVNWGeHmLQ0J1hlQVE7+7dDLVG6Qjqe", 1095224996),
               S.d("q5SnWTUns21DBaxD", 2089011786),
               new Runnable() {
                  @Override
                  public void run() {
                     int[] var1x = var0.reload();
                     ClickGui.rebuildScriptsTab();
                     Conditions.message(
                        S.d("LLdWGMY7m6Naf+LmDVA=", 1173158137),
                        S.d("nj7NcQ==", -1801144486)
                           + var1x[0]
                           + S.d("FZZMrjVVeWUbS/DW8Zc=", 253938145)
                           + (
                              var1x[1] > 0
                                 ? S.d("RaLVL4/F2hA=", -637021749)
                                    + var1x[1]
                                    + S.d("v3DlhSQ9oEbbYvEav0oUkGSofvUKR2vB+kG9P2ctpRGvOACdEyCvp1lnHMY5dbJ8", -1867328723)
                                 : ""
                           )
                     );
                     ave.A().a(ClickGui.create());
                  }
               }
            )
         );
      var3.settings
         .add(
            new Setting.Button(
               S.d("np9mIq0LS6cI7xiLqYk/nJxYy28lYP79Y+zeCg==", -709748479),
               S.d("aTqW/w5S/3qHnIy/9Q2V2ZhC0kwTx7Gc5YtBKJegi933HtBhWcBbLR1Irh8AZrfciDDPL9qQd0SpW5+drABx0Jp3Qh3TZphg", 215897009),
               S.d("OXQVmzZ3rgQ=", 766476916),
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
            var6.append(var6.length() == 0 ? "" : S.d("4Iw=", 88510610)).append(var8);
         }

         if (var5.isBroken()) {
            var6.insert(
               0,
               S.d("W+poFW/btdSGH1g4DQ0=", -1001659718)
                  + (var5.getError() == null ? S.d("dPlx3kVUfecMbM2sCUwg+g==", 1901424135) : var5.getError())
                  + S.d("IpuYYNRVr+DzkIk/seTPh3xXrMv5lAHkv2HdwAFHOQjiqF5fN4PK96LORWzt2023", -1317290465)
            );
         }

         Tab.Module var11 = var1.module(
            var5.name, var6.length() == 0 ? S.d("dtgvEpD9zBG7HP/yguXj64XI", 1245779057) : var6.toString(), new Setting.BoolGetter() {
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
                     var12.settings.add(new Setting.Bind(var5.name + S.d("xXk=", 570389450) + var10.name, var10.prop));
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
         S.d("RhCWX1dq9NJrnnN1Raquig==", -1376301187),
         new String[]{
            S.d(
               "jyzLGsGgPuzbqCa32WrnjUQzHv2rt9ZnlHWduxDM53dPIqsgdNu6J7RtSAvMJhY1V+dqeqxEPbbnsNBotE0HJQSB1y2BX0gwD07Eg6qGEL9Zf+Xht6RgDDqlojy+/gzc5L++Gd4172zy8H04XahElfezxfE=",
               -1356052214
            ),
            S.d(
               "Zl4S+U35khOjB0gMk0PtVCsnp1wiaKp/3rmXdD0p2e8YOnjOVyabU0pXFaG5CMMgEUou+dfmD/5JM2bswvoCIZpQq9AQwGm8CRntZSUtM1WYpcKMt0hJAkulI+GVxo7fn0CcUAnHXsrGymITyRusBXBNvSvz8DoMZCPjdGhFCXBdsOSZxDXHwnZnal65IMiZVl+WZ1N9",
               249453537
            )
         }
      );
      var2.put(
         S.d("C1N6WeUQrHXBB6B1KnUaZ2Ac", 1233058408),
         new String[]{
            S.d("xyHfl0/7NeURDpkpAPvDp0CBb0ucuZHiBCvXBdhUhEs+OVw4iVsoe0BqHFG0+eNpDzsnwzlDmeu2fjLzm7ULfCfMijZ5sivF+qVD/m4Ou8MsFwBR26FUX6VbAksftg==", 422488057),
            S.d("/bL5pcz1DpFz6l77FLTFTjPmD3g7fGwbkok6+t/wCsw5DHADb2yiQStSQX9xWoQC0g2MR52jYgVVTQ==", -454042494),
            S.d("sJq1uXuhOoqCmR2259zV7SO1F36GAss+Pu+OygWlcMtaoxYFdXQ=", 1441070252)
         }
      );
      var2.put(
         S.d("/TXke9uhfGDZkyMXnpjws9wZYHk=", 1042872827),
         new String[]{
            S.d(
               "jm3Tedw7ccrNFr0YCL/2M+QnScDfThP9ZhOB8dQspcjTdtMJjI2t/z4xxmATeR6gtr1+EinL28l1ihse/rVSew0LEzwyL9PwDUqbWL7H2WA3sbiCkMU7wpJHG7DpGmVZPXE=",
               -190167480
            ),
            S.d(
               "lSYVb36150o74q+DJ8rlby/TfHbEoQYIBfKnMfNBj1Y9MfF7aorLcMbDndP34RnRq8eHiqtbR+kw3vXgZR1hCSEffq1667VNQbUqEEKscSFB8C6hrR1WAlISYNFUesZbCw/mCjtAAmVh2Qe0z737CFYh/RPuxY6G3SQ=",
               1412419856
            )
         }
      );
      var2.put(
         S.d("pIMpmQoAO6GGb/kHdyQypqbE4pg=", -1759944401),
         new String[]{
            S.d(
               "KS5+wDlGStNUA+nmC3byBmYqUQhf2ilaQ00HSQHRjIGdYnOmufiqU6p8Y4DYW9VKLM2FlGsuJ/+eBL9itjdt17AqxHYT7OM1kf3qx1xxB3DxAWzjUwbNNSYpctZO786Dd5jbR9PvYle2XLiCHrnROr5Wrwvx2lIjz9lxq0NZjX9LpyvDasayg+PyH6rhWoqnxS0nEBFwUIgJOvbaHw/FeQuhjIV76E3y9mbSZhyZbr9Ik5YI4tY00rktF4VS5LyMAPDD6NMcIZffjvq/ni65RNFrMx5dkUylSbedvg==",
               -1466455417
            ),
            S.d("9ZEUCSuhlVqSbuVKbvcvaxT0rx+9dx28I4aaeY5Y7vm6kxsfhSh6y2UP+U3YIxmYoeB8CA==", 1562047625)
         }
      );
      var2.put(
         S.d("VSsCyOChNfyIAIOz35kJpg==", -845624047),
         new String[]{
            S.d(
               "H81zjkioryQxq5a7+PtuQ0CSX0ZNVBzyWdUoyV3c4jOBvzHlkkRDpufTjM2kSMfL47bUKvjQYotHMbuNOUDeXEQxECjDkN/MbwlXjbO/zDNh+SrdSSs+quMKV5IKYEtXtr9aRKQQ1GU4L7wkbrWN4oGuH9GaEblHwVgjt1fBo9UFdA==",
               1949898080
            ),
            S.d("7Cbxz15mkmW5RQIlXHGriov7K+SRaw0GgGv7YPAJfM030RyqTIE0R59+FtBpx1oFGQA=", 612522852)
         }
      );
      var2.put(
         S.d("km8XCDeUesXqCCLljYFljE51dP0PzU7M", 130561738),
         new String[]{
            S.d(
               "9uowFrWSickRoNhwUkqnJ6JFB9r8oTls6To5VUgAKFcEBp1nbM8d3p5mAKxCCUxMmN5yuLj8l9gke4i50etJHle4TjyaRxTztVq0Vw+q3088Zs2NuG+DwtmfBOqb7GeOVpC/rYpYI/z3NQn6ETpnmSjivC5TixFTcl6Aza9TsUkZfrWU8Y/qagzDlWW6VUPlXoWEfwh/JDggpHR0",
               1139230854
            )
         }
      );
      var2.put(
         S.d("TBFblap78pJR9P9y", 401563665),
         new String[]{
            S.d(
               "m3GgAhLaje0okc2GvewcA8jr0rcl+N8aM1bfdS7jjxVAuoQX5JGDSZ0WfoBe8hcpodl+m6IOo4WKFXRRK8Tv8TvAr9HNCktpm+C/UDhTHyH5s6TsbV/LOGMwYdZRw8zMzeXucPO4XMC3FAPXNEfQh3lD",
               -1287271120
            ),
            S.d("eVzJQahtBMvMkLS2M+jUUJYQPtUvp/RNaMKUft7QHtYobqJz7TFib6oef1cZFJG4MjQHJOjNQmgRwJPfDTYuu7TWgvqJIDE0vZ0CUYGjDtwb2wmOacT7W1DYouE=", 207605747),
            S.d("7vg6pwsoF5q44RFHgRcScRZN8bh1YkVh8IYRA4CySfQXqw==", 1691875881)
         }
      );
      var2.put(
         S.d("IfWiUmOoIXmK2BphPd72pA==", 1017359477),
         new String[]{
            S.d(
               "Y8Wioku64YKHnwptraLfoSc8QVk0BgjghK/XBQD99ZMnmbwLg+T3R2GN2ylc/1SXv+q7Ka0y+TxIolc2evKRknLQPoVMa/+OKQ7LXiEan9nd1aiJPApKccrB1RkKOZNP0zGj/JJUFgPNazR1lfA8UMPW58mgZTHBhLVOnkGts/s=",
               -767314170
            ),
            S.d(
               "nezBHBX0EQ7uS3viv1PXVdH5QyKrp2yI0YHbHZbYfVFOAgdbD8ktjDCeYY1IAKJwgwkQJn/T5FALzwt8royNxCEh0WTccAVjYF/JMY6nTOjn6VB+eKI4/fSvlJd4WDzMKkVt1Wc9M96UOmWi3sVA2EWiOeVeFFBk2HvBP+bb00PaP3PjGz0xPB3oyzmhmJ0He50=",
               557723874
            ),
            S.d("1DSnmVWvyxSu45kfrW7P9d2o72EDGg4oCGA4M52yZyqtjtpuhWi+EmZMjE71nkcdFYsrFuQVplg47RAZ7h3EghE+HdM9w/ioDQ/SmA==", 84509120),
            S.d("ZMCIjSdl6WOUuLSpGrRxhWXdRaTJwNGBXKi8WEbEH3twc0Y45XJAJtdTmPs=", -1207531549)
         }
      );
      var2.put(
         S.d("bPz30fDC6FG8+/FhWYulDHhH", 2056841967),
         new String[]{
            S.d(
               "NeemO4LbQIguZS55qEJJgBLiPSd1K7MmiKj5mbLD9Ez7yI+v68qIDmOv/39eEALulBxslEsG3dkBynPnehiUl3camg7uKVVFFo/iqEmWtbv6X2mb3O/URR3T76MFmfGZJ/abL+BdbclmFxF38RmxAHLOVx5zshuSEQpQisy472AeHgK9g1Q/xdTQcjIt0prmDFc8UtZT/YJUPZKqXGbZvuC8rRNoruYMBvyqpa/ldGzcbTI+XqJZcA==",
               1403794903
            )
         }
      );
      var2.put(
         S.d("DFf0l0uoDFUums3JdWeANnWHThrt6Q==", 1520296884),
         new String[]{
            S.d("V6uUILDn1xPVIyl576InNs6+6BRMe0+lebcghp9ZrzY1KAqBcevgNqEOl+GJ6sI9jKc9S9TgdH4E2xoWsysrgeWxhoIwkQbmlH8LczH+qG3A8KvXsfan5qST", -884328486),
            S.d(
               "vAeH5InwdATuIyJUBo2BHdzbdjVHP6HlRZxEbCh4rp+gdyZef/lYZKV4mMifxdjQulZmeammjdkx/UYSWPuO0ldD8+C1vpqVLW+5lUPEme0M7qIUEoDEvkfnYBlogCXKkeVyuA==",
               -475214440
            )
         }
      );
      var2.put(
         S.d("Jrgmd4WP3M1hBxvWBD2Yp9qPyIXUHhIjnBc=", 913364498),
         new String[]{
            S.d(
               "hOMRjDE3wX2NTwEC7+eAxIScze0mH2XYkPhlnpwI2A1lCFfapzkHZR8+C3uztaUErgO9fwfjypHFScY011/GUiQnLHW8clZc3Z7cs+7alx2iD3KqVfFepAIeg/Xj9RgpXbnYfLTTAPwAJbUhW+BhLA==",
               -666916380
            ),
            S.d(
               "TN8N9+9ZzW2l7Xl1PJdhSeSJMOP10Y7Om2DbaMWZ410tZ/zPvDwvVPyHqJ/4hTh4ON54rg1dBUGNe8EcAo0YZwqYeMDpoFPTo2LLWi6zPvw1EpUGIE4dN/rNA/fbMzsaiII9LRMyZ+fuFsE5w4VMuXvw46DlRueszaiCrGEr/GW6EODw",
               457190468
            ),
            S.d(
               "lazQ25jDsX09VVlR6E0OW/uiHE+Hi3bXNQtUjzt9xFEL06vtQaGModVb+56TZiUzLFn/kT93VTbTP7kO3N/aK/DY/s7nOzcwaF4bULKH0EO9Wt1kUUIkkzs0GZfC9y+GDzJh4a7Bw0QG7z08RqbGbjqBJxLSbhjw",
               -351005371
            )
         }
      );
      var2.put(S.d("AnM6kHS53V7sXWcM", 1977330106), new String[]{S.d("7Z38HqaKGaODvfHrIrng7nsXRuSHbJHJO08KRQ8YZOPAtB1y1423nDKNuccf4g==", -803750474)});
      var2.put(
         S.d("HWymFAzrw0zumxYX+6P8pl5mUhQ=", 1466225150),
         new String[]{S.d("Gotsh9fKDd443ozWgOC0unqClRCP6kNT2C0x6i7xKrITL1Rqtq3Q2oJwyq+e0RzmFvE+RaGpVQ3svpNNstoMhF3FFVOFyAQ3PPNBUQ==", 1567360005)}
      );
      var2.put(
         S.d("q6TA+b/BSMU+njJe8WBHpTla", -1822987775),
         new String[]{
            S.d(
               "gEtvjx2Kq0OWjkWUrD8e6bcYqfynfjPDp5vxKAaGmzaCZWVuxdkMLMFbCpZa0aOh/xIYPIlhMiYN8BmHPnuzR+WCVksuz5dnPi3n9kzjnHUItNLmv1OI2nPweOmKXXpMpniscAaiWsaG6w==",
               1233014639
            ),
            S.d("zPVC5dq3Z87XP/2s/3PB3m06Ru995Q/qIHhaWR8617MUaHFOZ7QM46NWqd4o3D9kxCRVtbCeTBG5LJ109tlKr4m9w+jIXjltaBoIX+mOZAa5RA==", 1064798616),
            S.d("QseFMogPcmHelpBqWpffi2ufqXdYxEXjIXgO2F2ZG+NKhmCYsS4QEB+FqP+60MlXhjGb6wrflzTbahXUm87cOwwu", 1416794407),
            S.d("ul2RYnn8hQ+r2dd6SgIcR3c0eONPjWNVrOl+xa8pQj6s0PG/Vx59Ld3UGCcDTwc8pMOhjPS5ajGI2y7KNfcxrzYS", 2044841860)
         }
      );
      var2.put(
         S.d("9Bn4tcUYNFwCdcspwCVwYLHS", -1509794108),
         new String[]{
            S.d(
               "nSsFDA+SVJ9ylBt5XGqdN5Y27xw3IiM/mIBOhK2bMwoz2xXZSYtfUourFXu0XqqZjX7vLwu5ov3mqSycsog637HK8Qpw0CdCl3HmFmT0oEBn8Uv3mDcMF65FcyyslzV04ofn6bQzedT7xl60+4xfMW3y8ZX514E5PH8=",
               -321599911
            ),
            S.d("+Bl2w2Rz65POWh8hupcZb5x4VsTIUFlJIbXz5GgSMwyAZz4Mb6AUop1jixEuXfcFlkCQ9SccCRDO1B5LvwoL1Q==", 2045982188)
         }
      );
      var2.put(
         S.d("m6LFRCxNBwq55AGOw99FXhHmDxUAG7WH", -1967623433),
         new String[]{
            S.d(
               "sJymMgbNhPDGzy7YTw0j3rZA5sUF+S9Ne83ZDR3BczZzw2GTWwLtd76zZoVjNTHWCBM5SwylAbhfK1W1VNsbD/CJHNQoaaDUc3fEX+1QKLFkVMCrKEsMXs6MXeTvmfboFwQsk1MxmunRsiDanrSwZTZLqQN5vMBH+Gk=",
               -1475823439
            ),
            S.d(
               "1c3hcMfCA4BDyirXYFVhkW/uit4OnS7UoDKIM6vZEm3vwvzhZxH80t+L2FUIEFOaEFyX8vo8Ng/MzswF3ZYQxAvgRfNHjrowe4RQvkIBxiiFdvmVba7u6aNbi4Vr0BDPTUoiegleQwi9NvSK2LI+oSw+EjIJUg==",
               1403296133
            ),
            S.d(
               "X684ZXBh6pAy18tG+AUPBEKL94ohkO3feHGTMAou659kzBWgaS0s+PMVYc21o9ha3lOSeGvqQJXGiVEHru3nql0OtnuvzkZdJCa4yW/tjUIb6t1MrVuKlihEiKN9JNNirIhGq/vJL+da0fqACaaxVzPcTkzb+i5zxn+XS2NGrtwBdP/PbIuqzsI4eQeD6nGrmAU5kfnDsVFzYA==",
               879186301
            )
         }
      );
      var2.put(
         S.d("iRIMCyrIOBNzsPaHIU0UNDDcYgxlzg==", 1952486401),
         new String[]{
            S.d("XCncEXYrx2VjToc+IF/TsQPLb29Aca8jkWOsM36qjd4c+vgTkpYSfGcIxBgmwC6NSgkDhPSQzJMN3ztz0DPs3XRKGZ+kY7vpdO69kSrDvWpViiOK", 268205704),
            S.d("v7l05oTJspfiHMKnyzx3knl8NevwDugH0knKvsObanQfnCUOB1WoE9lO", -1471140383)
         }
      );
      var2.put(
         S.d("ZC3yYCDo6LNNy9IL", -1130080225),
         new String[]{
            S.d(
               "MgqpISZB4gyLzYdAVayj6Lt3tf4WAsm1DZbPbOodLJ2YqeqxQE0ESE9+yFw0GbdSZi4WMYEtOjp3gV4gH8g2qfCl7GQsky0V6p/jM+Myfkd3W3nH5i3UIZDwKmAm/wpGZZ/+GjmeLNOUnJ008bMyPbjh3YpX+7TMEHg=",
               -2010518940
            ),
            S.d(
               "f2Kf5B+3ZL5vletfPEBjEruRBfEHccSeS0aRN6IgB2oslZQWiclGJME0TUJniw8mrMlMhIk7FKBA8ZTEEUowBuAJCQlM2MhSNdEPfQzw/llz9PhVt2OlgV+SaEswd0CbWvA4thqLsfI=",
               -1843885492
            )
         }
      );
      var2.put(
         S.d("X5fmrQJqOe5qI0cz/0/rXRTPs5o=", 1272248182),
         new String[]{
            S.d(
               "jj8iyy6oKgeM8qkhV/G7tm7jaDv/3s70tp/aP+RiKSGN2Ujo89F66RC4u2EAcuRN1JgHtLjtvFPRuyWo3wKlONpoMR69DJ1KaotpNylBSjLVRhVlCR1rhQpE8kf9jqzvbJoFHUObj3zT3VzMRGZG5OF5OsZgb9sO2H+RXGrA",
               2061582756
            ),
            S.d("ldv4PRG3iNZgihis/JHjZ9Xo1lKi79EkgJ47XVkPR6R2pQ81hVFoFj2PN1hP42O1O6Puw6olbcUU6GwZaKHOSmUfH0w=", -1582635680),
            S.d(
               "lL0HKvvAhQ45TVZoTlnWi0Pu9VP4ZnCLPrM0xt033rGkGTUw9ierDdbQGfv3N/pOwwjYUGW0sqcO/kmgcGg/KHhvkmZqCG+LVB/8mB9S0B+t2BXbHATfqpmW0OyDHVZjkpy2e3rJBFWTUX0M",
               796017727
            ),
            S.d(
               "6p5AqjQxVh3EIRbTre1cSSEGklhLZRu0UW9ClStO9TN5GTNx/gxf33ecA9BOCAWsZcXojlY+BGDfN5n6q9RtmI72QINsvFDtu9NII/GA/CjiScP78M7mkVZfoYJ50h4Nm4ZdA60nJhnGsA==",
               -1380672619
            )
         }
      );
      var2.put(
         S.d("kjE13ma8FDT9EVwqntjG2wEf", 536865572),
         new String[]{
            S.d(
               "4huuohPtzOri41CS+8/FlhK2r226uzWWFcyy3neCeMaHPNU6kapJUWlZ1E3OFMGaDdow4NIEiTxBa7HG6uNRKKyhL55pv/C64hTD0EV/xy49sqhHoZwVBsXIcqnAthjWCatgF2gPLxb2seCDpp1LshCUJkxZMaCPqG3ulLStPa1ubw0SEa+1sTntl1G/Xg==",
               45546841
            ),
            S.d("EtAyDlqRqwFnW8DYFCl0qQaKMP9kyDNa", -1503412807)
               + var1.listFontProp().getName()
               + S.d("lq1tArxP5m5mEK2pJEYu6h1g4YbV996ht82S/bT0JzlyjOidphjFo389ZFV0ObaJtCG88cOI3KBE5En+mR4Q97EIkDNl37IC4tNIXLeA", 279762203),
            S.d("6h24bKDs9Cr3fwwfxxAkg8RadOfVoJZ18tqXsqcQAwYbSeXPNnPj4aJ1", 94265325)
         }
      );
      var2.put(
         S.d("6ZtaPVwDhGNsQbgexF9Fgn0TK8zIAFH+co8=", -1690960969),
         new String[]{
            S.d("tbtXAl7PAxQZb1HZTVhz+ZhEf8xcqUWXWN8LptUEG0EvezZZVyxxdNIb3z8V1KNCRa/sOCxhApbF1ox/EfLT/fBxf/TEM2Bc2Q2aqezcE8jMCyHT0MxYmEVUaIM=", 1912350010),
            S.d("08xy4Fzc8bLOj4Oc1sabuJudDINi82we", -1336747786) + var1.noticeFontProp().getName() + S.d("cgEWPxdZxTN8dui+spp+kY2qs0XGoId5", -281068105),
            S.d("LPOHZvZMtTsdKI4tzqRktTjEVTWeXFLDhGnjJw+tpldDtaEtdz5989t3EumUd5CttTpeB3JPKsNrDAUD+c7J507coymQAxnv4LSFpJO9JlC/RonHSuBg4Q==", 156065037),
            S.d("vELLfS3YlClAzCXZvLTJULP+SMaXf/cdF5EshcFHQ9GgptrDubQkBVMi", -1157961790)
         }
      );
      var2.put(
         S.d("ryjnYGTdm0V+BM/A1N4GNN5CriULKqLKSLZBdRMdQDK4KgXC", -1922957593),
         new String[]{
            S.d("aEJJxc6b1C1STR1W1zT1/o3yrlcVziOku8gwV7wbbrpNw3x6GihpaHBnuzUtCAlELS9f2nSA6rARoG3nfx3TVMaeB9xpGw==", 1075292187),
            S.d("OgKS6ON4G07s4QmK4HaSgyOXBuXnKIOQDzTUKo4Vh5K+j+eGFCY+I8L3", -1850003076)
         }
      );
      var2.put(
         S.d("zTAWmE0I+oy1atEXxZIdwKYQz7leUndTmDS/TcmHsqJRT35u", 1347097440),
         new String[]{S.d("4NzjMmA840O9u2ov54VbkTBfI5UFqDCaxsqTOagB9Sy5zAHM0oSjyi7VIL/Qz2IuuMn0/OBzmgN/wKefFtD37kZNlJIg6eisDI0GokKoK2q+I39j", 1296413321)}
      );
      var2.put(
         S.d("sz3i30HhCA7PQtwZ0aHzAF1Jn1/MjXjP2Q9gc2ekONqjihVpr6sqbr7AAJQ=", -1090224314),
         new String[]{
            S.d("BOJuBJiua7vJ/KLEbjRAQkXBu4T64NJbCUkYVp+YPeq8CBsPMHFuwdQAqydSOX2R", 1683234649),
            S.d(
               "1px5JhJDe4Pkg4ha1X56XhPHKLnDqkkZd/tchn7J4BIFWWxJMxjDQTmKYidFjdFHJeaofeeLCPGjZ8UqLBtrGN3CcOlcOGjYQSL/tqMFdEdNRSDzMb4+cVaf3MFt9g+6C6DwJQ==",
               -1371943159
            )
         }
      );
      var2.put(
         S.d("MoOhuGXuY/EcQ38su2/wiK1U", -1956450159),
         new String[]{
            S.d(
               "s5VkYD47Cg8lk/PAyPQJad7gTWfSbIf51c/Y82pRxhDARHAOWy086nVABsuGohd855qAei1WTC/vLr6ZXfhM60CUP7Kr0Cfx/jk83yf07BDUvIx5raHG41cObiO05CU9plJ2SYzoC9q6CDpPHrn/kupvRIihGZWT16/h89YBL9D3Qu900HXVZg==",
               -1408250391
            ),
            S.d("LkiXDQN6IWWzQJo7XrnlvTVM3E0eixESxRT7CA8tyXlCrL9o7eECnSRv/+p/dtQnBdggKT2eqVH94NBLdN5BrHi1ko08rHZEtmbyZ5okxtP6q0zqUIM=", -1685296115),
            S.d("BOv8jNpx1NOOhPoFvGwNE820PghEOOtQfZXAWwNsDOo3fDr/jq50sR97Nh5S5w==", -738460757)
         }
      );
      var2.put(
         S.d("gIj2ThTB5Tx+ioydD0i2/M+NNuk=", -1473915818),
         new String[]{
            S.d(
               "vM/WjYy/GzcqsrZSKr4P1UbQ1HxQ97fB9iyz2Jh/tM24+iWgPhu1H15ELFS4jHAAOSGVI0n6LnSBbFTZUvBeX1lLqVN33khqbNXXgpFCSDq7Nl3GCpKTGDLV5Udbc9kwFD1PiXr8P4n+A+q6sjIqpGF50fx4sA==",
               67805811
            ),
            S.d(
               "ArXmSUM3fVp4QH1ZotXuyrFPy/kgDbRZgxkD+N26rpVi9JccBZKsf2tfCA1D9JFa1ZmJBVMWTFkGU1VF98qR71+Pk2iU6IccMWriSBoBHTFOTx4/H72idF5BFYBIwNpJ22cAINrohWpx7eyqnNFj/wSyP4kT3Jmi7+sadrTJ",
               -1844564163
            )
         }
      );
      var2.put(S.d("ptqiNifFcaWAURR/MgsJTUnOscYUTQ==", 63197824), new String[]{S.d("0amXmlEmOeJDX2t44wZlLL2y9f40X1xr+HBQ7q7s", 1058797972)});
      var2.put(
         S.d("u1gBwj8OOmQBfBfh7twYzSRvTie+Ow==", -1773222014),
         new String[]{
            S.d(
               "ksfHdN71a0JXveSXDHofeAhzE0aZshj4yLgvYROTn7xRr1TU/LbWJdYK8aCwGkWs6KtCS0CN/+JbEIhjzuQvU1JgLQKpzOxMD3ILjLEBB3Uij7oBJGfmWtJW99dZb4ATk03zkw==",
               -723708886
            ),
            S.d("iZzO8NQ7hlH1LZcyK5wpJRE9", -68381529)
         }
      );
      var2.put(
         S.d("+RGxqTXK+RRdMu0c", -1297303956),
         new String[]{S.d("RYUmixmQL2+xVuT57Xl0SDRSHfZHIZ0Vlb/5aXaE5IblOmwweXsXPiL1fhGWLyb73cgS6mzBvxNxP+Oi+QM=", -100724842)}
      );
      var2.put(
         S.d("8j5Ou9So72+TM9tkR/N211QvU9IYr2XHrcdcrA==", 900353369),
         new String[]{S.d("4/73Ga/G3qeCrfI/HPk8rLgnFcg44gLlGQmHfS/Ni6MTw1ptaaOiBJRfwRAG/ynYHHk0dSQqb8lpojo1qHo=", 80322543)}
      );
      var2.put(S.d("J5nBz4pZhojolqCf5iQrgioNT/r1JA==", -1517522514), new String[]{S.d("Snkhcgtr7kriekHGGbxSHvpPi+hxUg==", 1649682439)});
      var2.put(
         S.d("r2cVQPlXAee+loFGHRHX69DJrfMRS6B9bvY=", 1174511222),
         new String[]{S.d("rof+6ZuszhLQnlEtGL22cCnQLFAuJK+B8DrUaKVSaNFAfWUX93GZE+1VWgGUNjMyUZgsgA==", -1343521546)}
      );
      var2.put(
         S.d("jp0l+StfRM1L8x4GnTIINkVkf6h2W9Vg8mOQG4sBlgljJQ==", 1209571675),
         new String[]{S.d("U2rtEck0QbFcD0SfzQ2fI8uPOiOiv6oYkW7Gb1cDNgtNEdTyP30yZDCT", -403757255)}
      );
      var2.put(
         S.d("SSqqB0aWtvEsRYTsz9HboCNht3ZCEg==", -350052236),
         new String[]{
            S.d(
               "kFLmebfPa1oy1qY0tvFOBVbmsuqXvgqa7gOiFs+cXKNWakOL2MSImiyWUVeFt3B4IxxHIse+m/jzRVBy0oHbfecotNAAXTjJOb8EZQ2BIIDY1oN5/i0e4xVclxrY3x0j1qiGYr2RkWV0rel866nytYSm26KAxyRMVZ2LpxUkSMr3B/Az",
               134724210
            ),
            S.d("EoFfokLByiSXpoQuTWkrVqyQc1zv8XCCLJhprJDWyxFsZAaOP3tKVWo506Mtx8Vw3EZgNLbKLyUYLkMseurXNj0+IDQURg==", 1453194596),
            S.d(
               "4KFf9O3EJwrDxRAZMhLCwKbThJTrLFzH6fbJHbtznh+0jGod/z3oWlnKoI4rZ0ZpvVcp7is9C8Lyvtb3i+olxrer5mIwje+bbS17MiLg55OCc3FV1gkMDCdr8jZTYd/cooVTevY3j4ud1r7SiiZ+F5zBxAIQNVhU35jGQCnUo03SvvLphHLWbyuONY58kju+kj6xt8GIO6pc0aX8HWKxAr2nkCAO88zqGM/QDwDgODbuoifgXRoloSvxX+N+D8At4ZGGW7N2EFL7XPTT5/JNmjT4BO9/4GOAoByIjogBQgRyhFiAgBDNtuwfkdJcsDHYWhu/tTqWbIrLEdv/4BI3BIy8nzyhXVAEbeKO6owCcG3Z9UJ5ZlCO9Ftfb4t7TAU5iqRagZvamxSum0jbNnMUu2xH5sB8ntVcqeohTfB2fPxamGs/hRcAjM+3qIBGprgmY9ZiEKd0ApI3nOVHjFkKqlgSQg3VrJswScU0CBWQiaGDWXeWQDCPwGhc7xAzBORr0kRmB97Z600tMCoY6lOQm9G89zGXp/uqKYI6j5bAo7gHMPWrC5mM4fUMMRjDtUgW8/BcmilXF9f+k/p3kS4Px1IuBbk41IM05+5ege8DhMpwC2pFS/k00WcwpiuT7hPcsC3L21i0RilIR1RbhqJmCR0V4DdYX8mp0w1TqNYYgifkTW5Ko2W9udM2B3axtNH4517kzVxQNzJnZLn0jcHW0hrEAm0fHOV2f5oqFlCEGCqt3rqfseVex5Kqua2hOdOX9pdRw9zdrIUSC3nxCobR7BoG9iCEa47BJqhUKks3qrIrO+p+ZhbrhG3mIu22urMRMQb+ie4gOsDlEdM3KETlkNKvnVRwKBtnDrFVYH1enrKsJrvITh2Kwutw6C6LRr+Vyg7xsbzQLYblYyJxiuYnEFV5q1X7OOnKeBrWt01Tstel7hxcMgxVl94VSiRxhGSL",
               -1492497907
            ),
            S.d("G4eSWcSpgVjhpun1OU/HpnSfjlpqsSdgRHjr8UHBftADXITEkN9JQi68R0mt8Zk9IxIYkhKa3lEgvKHmdOnFWCFeikfHClKxxaM=", 1105699833)
         }
      );
      var2.put(
         S.d("/20TUIA4fbyyYwN3VbCVhWWSABc=", 1977461198),
         new String[]{
            S.d("U1xori/jML9oMIvPEnei8jYLL0aeej21tPBnO6/N3TfsvNTQSmq4ZNwtFNCqabkFUQQm1jgdQmNwFVGzZ003Qeu2HdGwCLOZtMkKGU237v6ruAhYg128Z3qm", -849112392)
         }
      );
      var2.put(
         S.d("dMhSoPB+70g8uqS1otAKqPIXaE4O/Q2xgNHnsQ==", 1391695002),
         new String[]{
            S.d("QLgSksID5GrHCTKACRj2bWqGQEWKiKvhhz74PtcEWTllx/mUtPplNngcQbtfD3+r", -733096455),
            S.d("Oqk68QCQv0Z8BoxdW2qJCniEEcdYDRlHCwylJsI7Vnqud8pvQawPv3AwX35PX9y3sJDE4jFnNt7SqKvGiMVMAWhbr3nDJfNAitA=", -615952136),
            S.d(
               "mHgz/TNsFzcybSOfZMd6uTSUVwSXMhBag/ITQRyUBQJX9pAjzqq724X3RXEcHd1xLkx5jRgX/nUKLkUEZa87b04sg+AG5Vh7TwW2KXuI3JSz3h1vPoSSf041nDCNi/RgtQvFx6uS",
               1013965437
            )
         }
      );
      var2.put(
         S.d("y+3bvz8y9a8MZAg+/rNpquyppdg=", -842773988),
         new String[]{
            S.d("XXrefxzwskQSH5e6I18WhXZlOFAn4tNXqX3ghyEmTjgijsDxSpqz2mn77gEaOk7PfqyNf/D7v35+gPmA1xIILoNq91g=", 893946528),
            S.d("y5nbJ63FGjaWRZ3Wg6WFNf20Of0LU0gJv7Pzmt2hJFij+e9sODcezamGkumXaDQrKPed3aJ/B6yckEadASj8DxgEItoh53OpHv5GhrpFCfBTVQ==", -2085411463),
            S.d("XJy2jzxy2Ahxn/9DY0X8mssj/MsDvJioiRe+dEwZima/6J6Sm/TN5BCm0GhKY2l6Y+h7GqUnUzi026mAjbMyYU/kjrThrdq2htCBM0HxY64=", 1470081436)
         }
      );
      var2.put(
         S.d("PHl6tqRifS+rwBr4jYX22jMXzfq0WyfS", 1526951980),
         new String[]{
            S.d("rozEpfWCfq3lfTejhUwPcJHcf5vSX8XvAApSh9z6EI978iRc", -1648110987),
            S.d(
               "oIi5FrrGE0ZMcpTbSc9xP7+Ltop5/wc1uVDwdh2gdeCx9kYHNRgA8C13mLtANgYOhrzkXnwKceqKeGz8ApJR8wAOz3x18uze5eH3iNtOJC8iZGSHuWSxp1CWoEmWEnpVlGHI6vdFrC2YNo1k0ESPzkS+5Vg=",
               89646277
            )
         }
      );
      var2.put(
         S.d("RYsmyKuZKhT9cA==", -1274516349),
         new String[]{
            S.d("vmB7adQI0fUl5Hc3yPqFAfFynvXo/4jMnWBXV5D9ByXj3X2wqmzObS33lLky5nxzsPyloJYRML13wTDRdgREVh63NyILTvTQCgRg7+ndgHZQCVh7CzfkD3S7ArgUyIIy", 68210993),
            S.d("sqGIp2Z4y4lH9XRor+7TRiZfykFp4RRfy+jiCCqyDgdfXn+fTRYC323JWgR3FYZgxcv85AfyseEKLsn0oy9qRu4rVIpwXLrVjoc=", -1386693188),
            S.d("Esdt364J2Q1ZDRxek+/S6+ooa6iJ6S11CvVmA3r58FAr/NjgIYUjdaltxETkWmf2aCQMMs9cpL+6seDWPaaI7qdvnFM=", 449125844)
         }
      );
      var2.put(S.d("vGK6Igb5OUs=", 1913258789), new String[]{S.d("hKP50AfSGwXqihTGV9+MYfUAaJzLdKuSudP1nglTWzgCDZHUg5aw34LwQJs=", 1360605718)});
      var2.put(
         S.d("b6K9aTc+3m1M5+GFEqAMcQI1/iz0YQ==", 746058267),
         new String[]{S.d("Flnozb8oMDNbjidtOaonMNbgse6XvnFj0rn0kwaS/rZyWyo6gWAf3O6kAYU=", -1130610704), S.d("NqrYoHBrwG4K8NPNWDfDAF3u0TtUjw==", -132226747)}
      );
      var2.put(S.d("NQvUSanJfscvf8QRER7uVw==", 405516092), new String[]{S.d("2+K0e30vKMEwxuUC6WhzOUMoXBNlwHTCKJqSYzQBJPeW41usy0Z1miws", -1292536193)});
      var2.put(
         S.d("rFrzBOfk", 1383547600),
         new String[]{
            S.d("D/Fl9ygZk+RDSMEsJFdPXaLxnzRldid3Fly+abNpoPDsiZL/t0PGB/D32WPrUmZYmB3Bt8q+SLWrxEbnCuv+1vEvnAU4l4sTzOsKhFRx4kSc7iYD2Kmqpy36kXi4wQ==", 2108104436)
         }
      );
      var2.put(
         S.d("mOVc0JCeiE/um432ZXlZQXGnqMIy/kLUT7uWEA==", -1860995918),
         new String[]{S.d("FyiY2apRajifbBH8maaj0co/7q6sk4d/bpCXGaOi+A3K95U530mPHLW1MVqcfeeJDuD8xzWBTWamy57MeTgRCvDQ1uzJfNf9vYs=", -1624581824)}
      );
      var2.put(
         S.d("R/kGh1qNbNGW/1c5SIA6sQ==", -68731930),
         new String[]{
            S.d("Pu4gcYTKbEN3NWNhdam0RxjQmjr18QqM4PafRF4zDK7UWfjp", 1525450072),
            S.d(
               "r+d04flx28y5yvBWeO0KoYBCv12hzdk7mggNQzINs4H2sG3eyUYLya0EqL5xNbu13SoVSfiLKFHG7b56aKCgk2imAh1FPLzBRSZUyVbkA5LHXOUvGJOrlWoKlEjNKKn7V2myBsnXTZ3IZH6CEHXBX+2l",
               1192773027
            ),
            S.d(
               "eVLUO8QmRpktKG9QpqS6gZAnXHHnvrCdTGN9MSagLW7jUX/3q37kJXsJBB46P3dK5UdwlIoqQeanwO6RsONdI05CWS/9jCBV6acxBGN52+BCDBZeJ3UeXbLKwBXiLXqTIkE+yTlc8CziWA==",
               1972573314
            ),
            S.d("ks59LpNrd0us/hFdeqUnNa9KtSQsrY9HVmaDnkDSjNc0WRoEQxAh5Df4GXHNinZGSstIjfn28T7DbRSF7hNaoXXfu8kZb50q1yQ/mymg4o4vO41HuhI=", -1724484363)
         }
      );

      for (Tab var4 : var0) {
         for (Tab.Module var6 : var4.modules) {
            if (S.d("qFWrGlL130pjz1eSe/QEAd5a", 1283072942).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.listFontProp(), null));
            } else if (S.d("AJyNkCWPx/VhAVnKmtTGZKFh404jrv6t8EE=", -855931121).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.noticeFontProp(), null));
            }

            String[] var7 = (String[])var2.get(var6.name);
            if (var7 != null) {
               var6.regroup(var7);
            }

            for (Tab.Section var9 : var6.sections) {
               for (Setting var11 : var9.settings) {
                  if ((!S.d("2WiYuBNZZuBNBl2sA9aRemMz", -787098402).equals(var6.name) || !var11.label.equals(var1.listFontProp().getName()))
                     && (!S.d("xMYUA1UtPDfpiJpPbojMxym90WNdFWhTx/M=", 337434597).equals(var6.name) || !var11.label.equals(var1.noticeFontProp().getName()))) {
                     String var12 = SHORT_LABELS.get(var11.label);
                     if (var12 != null) {
                        var11.label = var12;
                     } else if (var11.label.endsWith(S.d("1iQIYyjfFYxrx1NvQawzeQ==", 447660478))) {
                        var11.label = var11.label.substring(0, var11.label.length() - S.d("c+GWcU8yLt+ktglT1trkUQ==", -1485961662).length());
                     }

                     var11.label = sentenceCase(var11.label);
                     var11.label = withoutPrefix(withoutPrefix(var11.label, var6.name), var9.title);
                  } else {
                     var11.label = S.d("utLAhF8y8g4=", -1069469551);
                  }
               }
            }
         }
      }
   }

   private static String sentenceCase(String var0) {
      String[] var1 = var0.split(S.d("BOg=", 1009697754));

      for (int var2 = 1; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.length() > 1
            && Character.isUpperCase(var3.charAt(0))
            && !PROPER.contains(var3)
            && var3.substring(1).equals(var3.substring(1).toLowerCase(Locale.ROOT))) {
            var1[var2] = var3.toLowerCase(Locale.ROOT);
         }
      }

      return String.join(S.d("zB0=", 178862972), var1);
   }

   private static String withoutPrefix(String var0, String var1) {
      if (var1 != null && var0.length() > var1.length() + 1 && var0.regionMatches(true, 0, var1 + S.d("HDk=", 1117507440), 0, var1.length() + 1)) {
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
            if (!S.d("ptt6HdPxi45zLRln", 359779093).equals(var2.title) && !var2.aggregate) {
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
               S.d("mvXoDGTEGWTzZJNI+ZbQc/N2", 1992007554),
               S.d("tN9L9r1ykMj7qHQzmJ4=", -46402932),
               "",
               S.d("eRCI83GRkXGUB9zP0NZaS9pj+xM60pC0ySDkNNgbqqN0YlnqfYDb7lj0yZZjIJ69lrVmR8ERp6gJDfw5Ye0HpJELXdgrkPZ5QEdtEXZcQbCXyVKu", 891692889)
            );
         favorites.clear();

         for (String var3 : favListProp.getString().split(S.d("/zUxiw==", -624934498))) {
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
               boolean var5 = S.d("TBR7LE/cnmm+rbSgz1UDQCLbWYJwAxX78/tnmQ==", 1389733787).equals(var1.name);
               boolean var6 = S.d("BIMWLyaCkxTATDcReePwOv7v7WKTSkttRA9OIw==", 439124493).equals(var2.name);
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

   public void a(int var1, int var2, float var3) {
      this.q = guiConfig().guiFont();
      this.layout();
      Tab var4 = this.current();
      var4.scroll = Math.max(0, Math.min(var4.scroll, this.maxScroll(var4)));
      Theme.apply(guiConfig());
      a(0, 0, this.l, this.m, Theme.SCREEN_TINT);
      if (guiConfig().snow()) {
         SNOWFALL.draw(this.q, this.l, this.m);
      }

      int var5 = this.ui(var1);
      int var6 = this.ui(var2);
      bfl.E();
      bfl.a(this.uiScale, this.uiScale, 1.0F);
      Theme.span(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH);
      Gradient.frame(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, 1.0F, Theme.stops(), 255);
      a(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.WINDOW);
      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 28);
      this.drawTitle();
      this.drawTabBar(var5, var6);
      boolean var7 = this.inPage(var5, var6);
      avr var8 = new avr(this.j);
      this.scissorPx = var8.e() * this.uiScale;
      GL11.glEnable(3089);
      this.scissor(this.pageX, this.pageY, this.pageW + 6, this.pageH);
      var4.draw(this.q, this.pageX, this.pageY - var4.scroll, this.pageW, var5, var6, var7, this.pageClipper);
      GL11.glDisable(3089);
      this.drawScrollbar(var4);
      this.drawOverlayPreview(var4);
      String var9 = null;
      if (var7) {
         Tab.Hit var10 = var4.hitTest(this.q, var5, var6, this.pageX, this.pageY - var4.scroll, this.pageW);
         if (var10 != null) {
            if (var10.onBind) {
               var9 = var10.module.bind.tooltip();
            } else if (var10.onListed) {
               var9 = var10.module.listed.getBoolean()
                  ? S.d(
                     "F8TeUGRkt5uP6gMbzMcH9VMOMjqIa2nGVS2SRuHGlHCfl83qDGRB6Ub449694jbRYMNhs4HedAEsWTYKzir8bmBWWmtTI7UjF6mwME+KT/s3hUTvpNFqi7zQrTndufVta9IvhWRQVf8C5hnO",
                     928169134
                  )
                  : S.d("vYl5ZzEHz7g5OxSO1Vs6d35W8pNxSFGOeTY+UaVIabmuZVsur5fBBx8xNHhIAT388ca+EWguPESLJVtK1mAyv30cl6PlahI9S1zjuZobSA81RA==", -1071578998);
            } else {
               var9 = var10.module != null ? var10.module.description : (var10.setting != null ? var10.setting.description : null);
            }
         }
      }

      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 20);
      if (var9 != null && !var9.isEmpty()) {
         this.drawTooltip(var9, var5, var6);
      }

      bfl.F();
      super.a(var1, var2, var3);
   }

   private void drawOverlayPreview(Tab var1) {
      if (var1 == overlayTab && overlayModule != null && overlayModule.expanded && overlayAppearance.open) {
         bfl.E();
         bfl.a(1.0F / this.uiScale, 1.0F / this.uiScale, 1.0F);
         com.snowy.z.j.renderPreview(Snowy.instance.getOverlayManager().getConfig());
         bfl.F();
      }
   }

   private int[] tabEdges() {
      int[] var1 = new int[tabs.size() + 1];
      int var2 = this.winX + 8;

      for (int var3 = 0; var3 < tabs.size(); var3++) {
         var1[var3] = var2;
         var2 += this.q.a(tabs.get(var3).title) + 24 + 2;
      }

      var1[tabs.size()] = var2;
      return var1;
   }

   private void drawTabBar(int var1, int var2) {
      int var3 = this.winY;
      a(this.winX, var3, this.winX + this.winW, var3 + 22, Theme.TAB_BAR);
      int[] var4 = this.tabEdges();

      for (int var5 = 0; var5 < tabs.size(); var5++) {
         int var6 = var4[var5];
         int var7 = var4[var5 + 1] - 2;
         int var8 = var3 + 4;
         boolean var9 = var5 == selected;
         boolean var10 = !var9 && Setting.inside(var1, var2, var6, var8, var7 - var6, 18);
         int var11 = var9 ? Theme.WINDOW : (var10 ? Theme.TAB_HOVER : Theme.TAB);
         a(var6 + 2, var8, var7 - 2, var8 + 1, var11);
         a(var6 + 1, var8 + 1, var7 - 1, var8 + 2, var11);
         a(var6, var8 + 2, var7, var3 + 22, var11);
         if (var9) {
            Theme.fill(var6 + 2, var8, var7 - 2, var8 + 1);
         }

         String var12 = tabs.get(var5).title;
         int var13 = var6 + (var7 - var6 - this.q.a(var12)) / 2;
         this.q.a(var12, var13, var8 + 6, var9 ? Theme.TEXT : Theme.TEXT_DIM);
      }

      int var14 = this.winX + this.winW - 16;
      boolean var15 = Setting.inside(var1, var2, var14 - 2, var3 + 4, 14, 14);
      this.q.a(S.d("o1g=", -946864693), var14 + 2, var3 + 7, var15 ? Theme.TEXT : Theme.TEXT_DIM);
   }

   private void drawTitle() {
      String var1 = S.d("jlK3zw==", 1975237542);
      int var2 = this.q.a(var1);
      int var3 = this.q.a(S.d("iYNsy8lFLvI=", 981098788));
      bfl.E();
      bfl.b(this.winX + 1, this.winY - 15, 0.0F);
      bfl.a(1.5F, 1.5F, 1.0F);
      this.q.a(var1, 0.0F, 0.0F, Theme.ACCENT);
      this.q.a(S.d("1OO764DHNjg=", 1063995177), var2, 0.0F, Theme.TITLE);
      this.q.a(S.d("0kf6Xod9", 1323641653), var2 + var3, 0.0F, Theme.ACCENT);
      bfl.F();
      int var4 = Math.round((var2 + var3 + this.q.a(S.d("O3vJkuSW", -1510126501))) * 1.5F);
      this.q.a(S.d("nush5zyehin1wovkUwDmLA==", 1754138802), this.winX + 1 + var4 + 4, this.winY - 15 + Math.round(this.q.a * 1.5F) - this.q.a, Theme.TEXT_DIM);
   }

   private void drawScrollbar(Tab var1) {
      int var2 = this.maxScroll(var1);
      if (var2 > 0) {
         int var3 = this.pageX + this.pageW + 3;
         a(var3, this.pageY, var3 + 2, this.pageY + this.pageH, Theme.OFF);
         int var4 = Math.max(16, this.pageH * this.pageH / (this.pageH + var2));
         int var5 = this.pageY + (this.pageH - var4) * var1.scroll / var2;
         Theme.fill(var3, var5, var3 + 2, var5 + var4);
      }
   }

   private void drawTooltip(String var1, int var2, int var3) {
      List var4 = this.q.c(var1, 220);
      int var5 = 0;

      for (String var7 : (List<String>)var4) {
         var5 = Math.max(var5, this.q.a(var7));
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

      avp.a(var11 - 3, var8 - 3, var11 + var5 + 3, var8 + var10 + 1, Theme.TOOLTIP_BG);
      Theme.fill(var11 - 3, var8 - 3, var11 + var5 + 3, var8 - 2);

      for (int var9 = 0; var9 < var4.size(); var9++) {
         this.q.a((String)var4.get(var9), var11, var8 + var9 * 10, Theme.TEXT);
      }
   }

   protected void a(int var1, int var2, int var3) {
      for (Tab var5 : tabs) {
         for (Setting var7 : var5.allSettings()) {
            if (var7 instanceof Setting.Bind && ((Setting.Bind)var7).mousePressed(var3)) {
               return;
            }
         }
      }

      if (var3 >= 2 && Snowy.instance.getBinds().clickGui().getInt() == var3 - 100) {
         this.j.a((axu)null);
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
               this.j.a((axu)null);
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
            Tab.Hit var16 = var13.hitTest(this.q, var9, var11, this.pageX, this.pageY - var13.scroll, this.pageW);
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

   protected void a(int var1, int var2, int var3, long var4) {
      if (this.active != null) {
         this.active.mouseDragged(this.activeX, this.activeW, (int)(var1 / this.dragScale));
      }
   }

   protected void b(int var1, int var2, int var3) {
      this.releaseDrag();
      save();
      super.b(var1, var2, var3);
   }

   private void releaseDrag() {
      if (this.active != null) {
         this.active.mouseReleased();
         this.active = null;
      }
   }

   public void k() {
      super.k();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         Tab var2 = this.current();
         var2.scroll += var1 > 0 ? -24 : 24;
         var2.scroll = Math.max(0, Math.min(var2.scroll, this.maxScroll(var2)));
      }
   }

   protected void a(char var1, int var2) {
      for (Setting var4 : this.current().allSettings()) {
         if (var4.isFocused() && var4.keyTyped(var1, var2)) {
            return;
         }
      }

      int var5 = Snowy.instance.getBinds().clickGui().getInt();
      if (var2 != 0 && var2 == var5) {
         Binds.swallowNextGuiKey();
         this.j.a((axu)null);
      } else {
         super.a(var1, var2);
      }
   }

   private static void save() {
      if (dirty) {
         dirty = false;
         Snowy.instance.getConfiguration().save();
      }
   }

   private static Setting.BoolGetter velocityMode(final Recovered_1c var0, final String var1) {
      return new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var1.equals(var0.modeProp().getString());
         }
      };
   }

   static {
      String[][] var0 = new String[][]{
         {S.d("QrFaPqNTJuXQiBkmWjPVaf78Q6RxoLEO2Ov4PxoCaro6nkIx4GRkFROAkW8+Wg==", -1249314421), S.d("0w1E8Ienql1vGtc6MP/V87ZQA9h8iDIa", 859377227)},
         {S.d("TN3WwBYxW9yC+1Lw9hl8w+CpEULHxP6UPdS4r9guKpm90JJLay87o4wg", 1457049718), S.d("iUgCWewB7Yv6KMb3sW2H+4ZoxdkXXcv41/6/xw==", 141964422)},
         {S.d("fCQGsxYOQn2iCXCEVSWS0MhyVAudV79/1mcxx8b8cpfW/5J3RuM=", 1631345417), S.d("bzCk2AmLR5TrSlc9TBSkYjnYHJMbgvdHnq7jMw==", -1163666042)},
         {S.d("lIi6cLuTEie/yvlJiKFlTwbaVk7JtWPVlt6W6Tiat4pcnkMwThzCxg0jwHFmk/9uuog=", 1398199456), S.d("T3Yf6+1KIlUATPKavKcd8JPLSagtZu86", 37575613)},
         {
               S.d("zU5+paagAKMZJsEdOOxsxg8AFtyJysvbv8b3YcA/9E3bWUXCko+41zYwXiyqpeUEJs2eVj47AcMuHOidJIGJjesrx3I=", -811915725),
               S.d("D2BoCq9UE+ucZutVkQCxGbfQnv2zzA==", 1899961295)
         },
         {S.d("JXqR5o7DfsolQhr5q8aZLp0At/PFP/tPNQ5eoDLXUoN99mBw", 192675345), S.d("NiU4xt9Gg4OnigMhRnUWnA==", -1247096519)},
         {S.d("Nhb19o6sRFroD/pjLdxwFO1zW6oL9+Meb2UQbWHOEfL0mpej", 502194197), S.d("/19TznY0TavmReXJBVZKukd9GxjJp9Bke+2+Nw==", 2066228342)},
         {S.d("+s9qYofOyxaDMXsaj0sO6rBTSY2WPyfr0T9rDClEPmGRxg==", 1712052602), S.d("x2MSTnj37rMFGkf1vxXJUXNM7xr2qDB6yLY=", -1035619657)},
         {S.d("IdzgikpFlCAK1CzNKG2f1o7nHPjR5ZLa2Bu7pRBkwUHz5NRgubgGh3D4EHdNnzkN", -2077189188), S.d("CAXj30m0sVAjj+OM+jy+YmiThe1eVE9u", 1921712744)},
         {S.d("lw4iWnGFEecXbPSCQNg9OZXZnWkMDEZn/6mEqO8Aguneqm3OuSrddSTy", -2073086939), S.d("HJPp6gSjOtm1s8w0CXN/r5FldMrmxA==", -911264481)},
         {S.d("snFQ2gq3Agi3mh+zLy99ZNNohYFtt4uEa8v+qXgLFCuteQ==", 1803481592), S.d("WI+k4901JndtLeAxWKtbHnoTysg=", 1428620961)},
         {S.d("1LUNBvTXhpyL9cT2QQ5/NQUyTLmDtfoobPkDUIj1IVhPyAG3kkAlBB4A7qQ=", 1313104729), S.d("lKIVbwMggx1wFvwV8VhWKYd1VHipMh8O", 73720350)},
         {S.d("2+aLOb8gXqfILJJQYbN1tR3HM0jpphXrziIGLdsBJc+692nr", 1687499106), S.d("9YIm2gfPKiWCHvFMdLbGKRrJvk0=", 1172427231)},
         {S.d("pKUQyi0d152AVDxMtWq7zndHVb/fLIGmnocBJgebCKrUARq0", 27401730), S.d("+PG/fKaooF78FChN2Tuu4BR2STLn9lPvFKn3NA==", -1729062159)},
         {S.d("9GsUDKpzFq0gcssXM5VfoDd/HtHPeg67QFeiq8bsjqW3gtVgiI/i4ah0duw=", -583595360), S.d("pg72oDTNpJ12fHArkFM6VLDr7XzCrA==", 1326761367)},
         {S.d("bhQz5bxHGjJ7FVcdGsR8px8vQK14GC8HRha8TCrOaTTeAACA", 981191825), S.d("5TSg7v1bV5KFW4Fubas=", 1066759300)},
         {S.d("vQY6KEf7vS/1ht4+yIX1WIS8inv1Ui/DIO4I4UBxnss=", 1492401383), S.d("GN6ICUvLPdcbVg==", -594800596)},
         {S.d("b9fVIYopuo/LHx4752w0edWuwGFks+O+xG+bAiw0bu+395qoXeHI6JSkvto=", 1629516577), S.d("LsDA0d9J6YsGTQiPibLcekiMfla6Xk9DV899SxcUYyA=", 1709555899)},
         {S.d("5qCPsXhOmQZ8uK4zKR/lSbWJ2aMHauQJF5+Im3ubYme54g==", -707000639), S.d("AVd1IPNy1HhXKCbib5A=", -1074935714)},
         {S.d("4V3MLOMrYhslJmTgXWXlhzEYvHiYHc3bXvIZPEES35tCSg==", 331061723), S.d("suDpEhCzqSB3epu7FO1P0G2E0JQIoA==", -543172338)},
         {S.d("02jUkeUDtJoauve56eU/8GRLbWTRImfAtVWIsXIIwW0yY7rE", -1863295216), S.d("YQZUJifzG6Evj43BX7gLKqyJtvexbA5o", 1655884800)},
         {S.d("N0xvX4bQNUlv9+LOvvmOs79r5c7oUALnpst/0dTj3dWumvfv0oqrGg==", 1800525722), S.d("l01GrEifF7D41epAT3xyZzrsMb6rB+YcgeW4Opm0", 838106715)},
         {S.d("T93Q0tTZN2ZPSiYVcoZ6gz0G1W/EFdVrEWOnFv5dGSg7ORYglLuZIg==", 2091203154), S.d("ry/nmL6jGjZYVR94uh7a2YGiGf0WO+aU", 1698846190)},
         {S.d("oMuCTFT1AAYzQ4JyxjIbAvezklh3uV+YHrTbjoJJJr6hejj4", 1479074513), S.d("xRpYGAUzhFV00QR2", -1254956553)},
         {S.d("43kf1usEw7YF757OQt0woiGHS0nuOYMvZb+DjfdO", -575119323), S.d("bNlNNH3j", -1638105284)},
         {S.d("teWBs0xZLQqXH2DzQL4e7WAnFSWSK29shJMKDK/5Xi6F7Q==", 1176849580), S.d("8rjwBm/A8ygoW47gnAb0RES0rLkeH8Bb", -2080134139)},
         {S.d("cb0kBRahBhU7BOLuY13SBghp50DfqeBqck6rcCJuGSHtsnlABAc=", -596470515), S.d("8QxJ6S/en2gvF2Lonnflp+Rap7hd1Zo39g7txQ==", -133226574)},
         {S.d("Bq34kpxkRMmYn/ycLVXBkkvhCGNlbh3XlCzv7zt3M0AKcIrz7Y4=", -1247393163), S.d("6Rl5l1m3eb0ag01ws1cFOogbu7k=", 1746768651)},
         {S.d("+ax5PqQPGN02Gzy9ZRANWN1z/j4vSi8BC+40XUJCAKgxhg==", -1574232971), S.d("c4gZJjBDG+rhARhlAkEMfKINFrrbNw==", 2066989432)},
         {S.d("qGoSBtNtIOC0gnpa1h3Ng+zFzhuDx6jitQMP9U9KYBmjceMh", 185217337), S.d("NAzSSpg93JnHVOu21ileZFt9jGs=", 1878218945)},
         {S.d("z6IGVtvAS6xravWWhuAmtyxC/bfhYpx2i05KqLYicArPTQ==", 1358092019), S.d("KBQn8cvCDrROi7OaRsNU6+J5", 1596759053)},
         {S.d("cPwlVrzCCfRk3HppiYzX9w77avhoLxtnRfRIOxSM/oTkGTbFoGZS7jfOi9AYKQCyrys=", -57899094), S.d("ZFDUpQPwV4UPLuHmttGC0FYDmw7CG5F2S/ObNA==", 1887715372)},
         {S.d("GQ2/RE1O62JNv8yVj1SIblKUXYb7CQ==", -975404848), S.d("QTRSAtnyIUU6eBuSwAJky9vsaQM=", -998126979)},
         {S.d("4GOLHebOXdaHCDiTLg59XUp6bpGlox6eKu7h6Tq6oTfpneBvyPiQgrll8XoW/A==", 1440272967), S.d("9u64RRbi3uPXi0XfG0+Q8ecxADzkb4jcoXOxhw==", -1753919252)},
         {S.d("a+WawfW3Fm2KR9AscKgwssgk5t+mDBY1Ar6oTicNUBn+Bc7Y", 1772868806), S.d("cvMZp+QW04YxpIQXQss6ibKb", -312528685)},
         {S.d("wWMBx1jGw/Pvg9Z8KblrqzKk6ymMR5MU82UwSQ==", 1086029241), S.d("HqxJGiXqOA8=", 489356241)},
         {S.d("xmBgoHd5yvwNNnvr3V3dN+jIXEq7AySrdrqdBluZJX4=", 537761547), S.d("L/jE3e/KUwIwk5ldBxS4NxLI", 302433483)},
         {S.d("SG/S8vsLyWRnY7knO+rpxBtq4plPjin5TQoNP7kJDeie2SzW48A=", -2062775424), S.d("9BhcvfKhGfs6kHVuxXOJdliWowdbNR9u", -1308625741)},
         {S.d("Ic6k42dg1hNJKlDhpChgOa7b8tpBZ70EX4Q=", -1223242610), S.d("1WnfUrSjz5FdomBy", 273821132)},
         {S.d("iFXQ2l4aZ4Cu6Oh6EBor9cPbOBOKxQ==", -981080882), S.d("lTr4SBW/sK8=", 372200834)},
         {S.d("xV5WZezOmanZJHjOB0quIjK6UPSUDfCBfRtJI2lyGdA=", -1612078464), S.d("6Lnz7aJAH2pNoFKtJ8FnHLic", 395964436)}
      };

      for (String[] var4 : var0) {
         SHORT_LABELS.put(var4[0], var4[1]);
      }

      PROPER = new HashSet<>(
         Arrays.asList(
            S.d("RU2ectXObsOdYA==", 1307670451),
            S.d("a0QYRDEu8zGrd8ujtKA=", 1725259419),
            S.d("gv17CaVPmcXFdA==", -1975334379),
            S.d("UETxTwjV", 1963431732),
            S.d("Skj9p0jOAGx5ydsn", -1623620999),
            S.d("6vdmC/jsC4rkyw==", -1664391075),
            S.d("p8lOvOndBg/DUuaR", 261770379),
            S.d("qOFJL9y85X3HNlhzoms=", -625241153),
            S.d("ViBOZBhSw08HNPF6", 967291217),
            S.d("7uoFcdPPpGJ7H9Xg", -380052996),
            S.d("0qfu8gLa", -1951458453),
            S.d("8ty6jYQ7/Og=", -309936066)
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
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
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
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int[] var7 = this.layout(var2, var3, var4);
         int var8 = var7[0];
         int var9 = var7[2];
         int var10 = var7[3];
         int var11 = var7[4];
         boolean var12 = this.profiles.isDefault(this.config);
         boolean var13 = inside(var5, var6, var2, var3, 18, var8);
         if (var13) {
            hoverHint = var12
               ? S.d("3dGpAOuzqg+Gl+8Y3qE88MmekPSaG5kqXLbXDzYqURMthsWGhpYRlnMj6ijpBZV/7F5FbDaKK5sL9Mlz7JVUf6eSTjhsX1imGxA=", 96595388)
               : S.d("8XzQkm4hkONabQoMyOmwrO08NMe0OKyMpqezRd2f7WXbQf8rhBrSY3J3ouV/IZ0Lavb1iL/aVYk=", -1734766298);
         }

         Draw.icon(S.d("DrUQrGoY9ybFTQ==", 40300118), var2 + 2, var3 + var8 / 2.0F - 6.0F, 12.0F, var12 ? Theme.ACCENT : (var13 ? Theme.TEXT : 1728053247));
         int var14 = var2 + 22;
         int var15 = Math.max(24, var7[1] - var14);
         if (this.renaming) {
            modernField(var14, var3 + (var8 - 18) / 2, var15, 18.0F, true, false);
            String var16 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("9io=", -960652923) : S.d("Fjw=", 724584375));
            var1.a(fit(var1, var16, var15 - 12), var14 + 6, var3 + (var8 - 18) / 2 + 4, Theme.TEXT);
         } else {
            modernLabel(var1, this.config, var14, var3 + (var8 - 22) / 2, Math.max(20, var15 - 2), Theme.TEXT);
         }

         boolean var18 = inside(var5, var6, var9, var11, 46, 17);
         if (var18) {
            hoverHint = S.d(
               "Uxuy2aN2mL9kdOvwyiv50F3XxPOx0dyU24/wuQ6mpH+sVaDd7VelHinN/tWVk0IoToDlA/VGKw4/eoXQrUKxccLZbfhfQ3eMz5gT59HUKIDqVmbQNWfQ/XNJRiyD5P6sePaZFQRxzUcS9s70+sqtLIaJ",
               1422556156
            );
         }

         modernField(var9, var11, 46.0F, 17.0F, this.listening, var18);
         String var17 = this.listening ? S.d("s8u2RTmO", 1076636460) : Setting.Bind.keyName(this.keyProp.getInt(0));
         if (var17.length() > 6) {
            var17 = var17.substring(0, 6);
         }

         var1.a(
            var17,
            var9 + (46 - var1.a(var17)) / 2.0F,
            var11 + 4.5F,
            this.listening ? Theme.ACCENT_TEXT : (this.keyProp.getInt(0) == 0 ? 1728053247 : Theme.TEXT)
         );
         if (ClickGui.iconButton(S.d("LHzzjytTdI0=", -307205386), var10, var11, var5, var6, -922746881)) {
            hoverHint = S.d("LNdDj4Y+LGM=", 1776859720);
         }

         if (ClickGui.iconButton(S.d("eB9rOaZs7Xw=", -676830030), var10 + 23, var11, var5, var6, -922746881)) {
            hoverHint = S.d("btGV0a3xxR4Aq7A5xm1+QXou473ryTaC3ZCuBA++GrTmUwPiN1U8eeWI4nZJUybuPmm4/DI4AxyETugo", 910289382);
         }

         if (ClickGui.iconButton(S.d("8zFZT14+9/HIwKE3", 1611714738), var10 + 46, var11, var5, var6, -922746881)) {
            hoverHint = S.d("WETmCNBflCDDghTs", -1731351018);
         }

         if (ClickGui.iconButton(S.d("ExoNJL2vsbB5+/g/", 1274838633), var10 + 69, var11, var5, var6, -43691)) {
            hoverHint = S.d("TEgZpXds5Igq9TCk", -1049811051);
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
            ClickGui.configResult(S.d("d68Q/ZvNfESL3jRZiZQ=", -443050860) + this.config + S.d("MtI=", -998563898), this.profiles.load(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 23, var11, 17, 17)) {
            ClickGui.configResult(S.d("kgWTDcskpQfKG83i", -476864470) + this.config + S.d("smQ=", -487559614), this.profiles.save(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 46, var11, 17, 17)) {
            this.renaming = true;
            this.buffer = this.config;
            return true;
         } else if (inside(var4, var5, var10 + 69, var11, 17, 17)) {
            ClickGui.configResult(S.d("c3xsHnfR4VlicougCj0lpw==", 1520091854) + this.config + S.d("D5w=", -639272069), this.profiles.delete(this.config), true);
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
                  S.d("ic0jU0V5NsMX8NLlfMUCeQ==", 197809177) + this.config + S.d("F9KapPWu/Ds=", 298255885) + var3 + S.d("J0w=", -107483581),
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
         super(S.d("76u3hujU7gZThF9WwoU=", 532671965), "", null);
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
      void draw(avn var1, int var2, int var3, int var4, int var5, int var6) {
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

      private void toolButton(avn var1, String var2, String var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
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
      void drawModern(avn var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.btnW(var4);
         int var8 = var3 + 4;
         this.toolButton(var1, S.d("+4nb+1ZIHXfZPOmkq+roT2J2xxI=", -38202958), S.d("NvU+AuLWHeHv2QJxxMQ=", 1373986959), var2, var8, var7, var5, var6, true);
         this.toolButton(
            var1,
            S.d("HQ4ftAkLTEFiLBqeQ4av+Z+BIPVTAiWGvctewozqZiuPWaIGXLuv8npDVDgLdqsXDLP7EZXoiCwE7wHMgRc=", -658973891),
            S.d("PBYDk7wsVKVNuyf1jPY=", -134674318),
            var2 + var7 + 6,
            var8,
            var7,
            var5,
            var6,
            false
         );
         this.toolButton(
            var1,
            S.d("Ck3lXel4QvhKjRLP/wPteGQlv7nRDRA6lxnil3uhnLasEde/Fn8b/HqUE737rg==", -750843391),
            S.d("YNKCVYS9", 1206993362),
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
               ? S.d("0iAXov+qmutrRXL86pcaASNCOnop4eDQVbwIm5ja", 1533284195)
               : this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("YeE=", -2021143872) : S.d("k5k=", 223122864));
            var1.a(fit(var1, var11, var9[2] - 12), var9[0] + 6, var9[1] + 5, var10 ? Theme.TEXT_DIM : Theme.TEXT);
            boolean var12 = inside(var5, var6, var9[3], var9[4], var9[5], 18);
            if (var12) {
               Draw.roundGradient(var9[3], var9[4], var9[5], 18.0F, 5.0F, Theme.guiStops(), 204);
            } else {
               Draw.round(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1073741824);
               Draw.roundOutline(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1.0F, -1862270977, Theme.guiStops());
            }

            var1.a(S.d("trjb9V5iX309LeC8", 2054993838), var9[3] + (var9[5] - var1.a(S.d("0LP3PjMIbE36QxCH", -1546835129))) / 2.0F, var9[4] + 5, -1);
            boolean var13 = inside(var5, var6, var9[6], var9[7], var9[8], 18);
            Draw.round(var9[6], var9[7], var9[8], 18.0F, 5.0F, var13 ? 989855743 : 855638016);
            Draw.roundOutline(var9[6], var9[7], var9[8], 18.0F, 5.0F, 1.0F, 687865855, null);
            var1.a(S.d("tq0wIL+7zTKOA/Qk", -139016531), var9[6] + (var9[8] - var1.a(S.d("YNrYbTUw6bUk4KFv", 707203508))) / 2.0F, var9[7] + 5, Theme.TEXT_DIM);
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

         ClickGui.configResult(var2 == null ? S.d("BkdGhD54Lae0Sw==", 1749164041) + var1 + S.d("oFM=", -1671668146) : null, var2, var2 == null);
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
