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
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1w;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2i;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_2y;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_34;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3w;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_7;
import com.snowy.z.Recovered_9;
import com.snowy.z.c;
import com.snowy.z.e;
import com.snowy.z.h;
import com.snowy.z.i;
import com.snowy.z.l;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.q;
import com.snowy.z.s;
import com.snowy.z.v;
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
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class ClickGui extends C_85740840 {
   public void m_05721067(boolean done, int progress) {}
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

   public static boolean isClickGui(C_85740840 var0) {
      return var0 instanceof ModernGui || var0 instanceof DropdownGui;
   }

   public static boolean typing(C_85740840 var0) {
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

   public static C_85740840 create() {
      if (!Licensing.ok()) {
         Conditions.message(S.d("ghRN3OfoUK/XnXoN", 130963949), S.d("cD3TXAq6BffMPIEHGbkvEQKVaDuTOw==", -566103347) + Licensing.status());
         return null;
      } else {
         return (C_85740840)(S.d("Tbt2xEFuSx3wcsTAl1w3sw==", -1972816674).equals(Snowy.instance.getGuiConfig().style()) ? new DropdownGui() : new ModernGui());
      }
   }

   public void m_41805697() {
      Keyboard.enableRepeatEvents(true);
      if (tabs == null) {
         tabs = build();
      }

      this.layout();
   }

   public void m_47002234() {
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

   public boolean m_94022149() {
      return false;
   }

   private void layout() {
      int var1 = new C_43718703(this.f_78495264).m_51467571();
      double var2 = Math.min(this.f_05230747 * 0.85 / 400.0, this.f_07021018 * 0.85 / 275.0);
      float var4 = Math.max(1.0F, (float)Math.floor(var2 * var1 + 1.0E-4) / var1);
      this.uiScale = Math.max(0.25F, var4 * guiConfig().scalePercent() / 100.0F);
      this.uiW = (int)(this.f_05230747 / this.uiScale);
      this.uiH = (int)(this.f_07021018 / this.uiScale);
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
         Math.round(this.f_78495264.f_74192110 - (var2 + var4) * this.scissorPx),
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
      Tab var4 = new Tab(S.d("05gGZYF10r+aGDrm", 597976050));
      Tab.Module var5 = var4.module(
         S.d("j+F1LBoZ9UQm/1cpTLjtug==", 1522949559),
         S.d("Nssv+6jsrm159PWwhjDNjwapLrIBry4o5p3266/Gbv9DABKuIE6eRQiyjpqLIIFtYXtjZJ2rzGJVleXtAnPU8W8Uc5rdj6HRHbZLJGK3YMJMBA==", -2028848755),
         null,
         null
      );
      var5.bind = new Setting.Bind(S.d("Wr7qeO4ud03CgkuOM/uorA==", 1428281724), var3.clickGui());
      final GuiConfig var6 = var0.getGuiConfig();
      Tab.Section var7 = var5.section(null, true);
      var7.settings.add(new Setting.Slider(var6.scaleProp(), null));
      var7.settings.add(new Setting.Mode(var6.styleProp(), null));
      var7.settings.add(new Setting.Mode(var6.themeProp(), null));
      var7.settings.add(new Setting.Slider(var6.hueProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("c/vLjOyAe5g=", 1837839668).equals(var6.theme());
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
            return S.d("DX+m5c1irYLbx83e", 810527122).equals(var6.theme());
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
      final Recovered_12 var9 = var0.getAntiPearlHandler();
      Tab var10 = new Tab(S.d("qD1VAm3gHtO08fP9", 1962614469));
      Tab var11 = new Tab(S.d("LH54Yv7k/7efXQXJ", -1109423002));
      Tab.Module var12 = var10.module(
         S.d("UFAxcFBpIsSNaHSgh3S11yKz", 1037938357),
         S.d("ygvio3QKJfGThFBSJmJBdio4oq0zxS6bP1nBmhNn4mm+OVNA7q5j9Nminwz5wkd2ZY3ip0IOFm2NQwwiIdCGkaispNBVfpWPe6pXsDEY1SXFIsQ6DrxzFg==", 2035644319),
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
                  .getCategory(S.d("iQEWWEfWkLWqLa8lzPal5tRSu0uyHEgraDnwMvb+xpmyQA==", 194904776))
                  .get(S.d("OJZ5sI1jyHzZlTyDdOY=", 4067697))
                  .set(var1);
               if (!var1) {
                  var9.restoreSlot();
                  var9.reset();
               }
            }
         }
      );
      Tab.Section var13 = var12.section(null, true);
      var12.bind = new Setting.Bind(S.d("CUbnSnSVuc6c6NZMDg4WbzjZ", -169734364), var3.antiPearl());
      addCategory(
         var13, var2.getCategory(S.d("w0w1x3tBn3S1pr7bPrp2KvOq+BR4VoFu61JyeYI1urxa5g==", -1443595902)), false, null, S.d("Ggl7EAffswuRPe9t3NE=", -2060818323)
      );
      addCategory(var13, var2.getCategory(S.d("aIHe08P/FpspG/CZawao7OFtw0JgZpvj1/dviCxP390=", -819104489)), false, null);
      final e var14 = var0.getDisplace();
      Tab.Module var15 = var10.module(
         S.d("bwTiJ0B8mEwZn3tb626YAA==", -692104239),
         S.d("SHNLy9WCA2auFbLLKpmXfO+SBCC66kWV913ig1mXl88eqgd75qIsy7VKh8PLi9eSL30+dj05ZldGOpy5TbxppAV9xog3Lw0qa/KDKp9gvZ0Ybg==", 1267042016),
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
      var15.bind = new Setting.Bind(S.d("GvMz2O5D+Rm0G/S9NF5+Sw==", 1165238668), var3.displace());
      Setting.BoolGetter var16 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("7PwvNtp5Oii+y4rX9+wvdkd0", 1327516155).equals(var14.directionProp().getString());
         }
      };
      Setting.BoolGetter var17 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("hu2+j44pt7U=", -1558496216).equals(var14.modeProp().getString());
         }
      };
      final Setting.BoolGetter var18 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("NdxEXuHKHbE=", -432473655).equals(var14.modeProp().getString());
         }
      };
      Tab.Section var19 = var15.section(null, true);
      var19.settings.add(new Setting.Mode(var14.modeProp(), null));
      var19.settings.add(new Setting.Slider(var14.blatantDelayProp(), null).shownWhen(var17));
      var19.settings.add(new Setting.Mode(var14.directionProp(), null));
      var19.settings.add(new Setting.Slider(var14.yawOffsetProp(), null).shownWhen(var16));
      var19.settings.add(new Setting.Slider(var14.maxTurnProp(), null));
      var19.settings.add(new Setting.Slider(var14.randomOffsetProp(), null).unit(S.d("7Jc=", 878424126)));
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
      final Recovered_20 var20 = var0.getFisherMan();
      Tab.Module var21 = var10.module(
         S.d("vqFiwnjWNLfgeR5eP82MUyYd", 1631615579),
         S.d("j9rlGuiL0WjXfe1DbxnV1dTJwf+X9d0f89lVYYj6CNAfaRrhF0G0WRoQtLwNwtIFhMU2ZZ1afFd5a4cD1H/AWvUbJs8bcw==", -2047215633),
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
      var21.bind = new Setting.Bind(S.d("wqK2DOIeXip0Tx9aytICBm3v", 1353641054), var3.fisherMan());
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
      Tab.Section var23 = var21.section(S.d("MSEyu5sYkyaS9hLQBjI=", -1140017808), true);
      var23.settings.add(Setting.Toggle.of(var20.ignoreTeammatesProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.hasKnockbackProp(), null));
      var23.settings.add(Setting.Toggle.of(var20.voidProp(), null));
      final Recovered_35 var24 = var0.getAutoBuffer();
      Tab.Module var25 = var10.module(
         S.d("O5VasBbt/vOons22z3QYyh8p3iDBIA==", -579765893),
         S.d("tc4UnlUu2b3Bys/Aaz8GCkhlQ0AHLVhh2dKFwNu5DCpAuJmqAPF66uPDpwPREQPyoDaoXRH5aLbPqXY76BVG4/MzZXROg4ZnjpKu0rwaepE5m9exQUk=", -1349622191),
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
      var25.bind = new Setting.Bind(S.d("dg+0P3G1+GUVxQQjMUdp+L4OU67v4g==", 1945882023), var3.autoBuffer());
      Setting.BoolGetter var26 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var24.risingBufferProp().getBoolean();
         }
      };
      Tab.Section var27 = var25.section(S.d("LxrGq0of+/zcRdwL7Pz6pjjOAeyx+w==", -607955014), true);
      var27.settings.add(Setting.Toggle.of(var24.risingBufferProp(), null));
      var27.settings.add(new Setting.Slider(var24.risingSpeedProp(), null).shownWhen(var26));
      var27.settings.add(new Setting.Slider(var24.voidDistanceProp(), null).shownWhen(var26));
      Tab.Section var28 = var25.section(S.d("G5D8JyFgxNZlD8WhoPA=", -732009023), true);
      var28.settings.add(Setting.Toggle.of(var24.landingCounterProp(), null));
      var28.settings.add(new Setting.Slider(var24.maxTicksProp(), null));
      var28.settings.add(Setting.Toggle.of(var24.releaseOnInteractProp(), null));
      Tab.Section var29 = var25.section(S.d("0/tthF18H2h03g8Fp6A=", 1591569325), false);
      var29.settings.add(Setting.Toggle.of(var24.showProgressProp(), null));
      var29.settings.add(Setting.Toggle.of(var24.showDirectionProp(), null));
      final Recovered_3 var30 = var0.getAimbot();
      Tab.Module var31 = var10.module(
         S.d("XpNgY7qjlbcMhd8Q", 719160296),
         S.d("u8NNkNEFBnyqqWRZeC/PRBP36DcexAkIEtLVyGoUL0qRFqPJrGB3LOLV1wqLMnO+rUIJuZQ+Kqk9gEHeh/Mge8SV5CopN35w", -829906735),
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
      var31.bind = new Setting.Bind(S.d("3jNGVUYOlEMTydSq", 704773232), var3.aimbot());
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
         S.d("0HVhUyv3sRf5BiYSV9Kle/HTroo=", -2073520957),
         S.d(
            "i5hMoSsdUrXNkTAKJrLhsG10Oh2O0fq7qgd6+ESmaKix4kmVGuwTaDB2r7VkfMubFhJ2l6jsHpby+6YoEvda1E6SCnEnT4A32tnRQbD66PYc3X+0qlwkulHRZjTrR1KVy0qux+in8jNLqXq1xwB1kd15x+a2qqBVzioWCsadmkpMSGi7hPoswA==",
            -144965920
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
      var34.bind = new Setting.Bind(S.d("lB3eh/9RKjCKL1rTdXcq/RdiqMk=", -1625928635), var3.rodAimbot());
      Setting.BoolGetter var35 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("9JIRXFlweVphoKRlNmEMlWFD", 438667588).equals(var33.modeProp().getString());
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
      final Recovered_22 var37 = var0.getAimAssist();
      Tab.Module var38 = var10.module(
         S.d("X20S5w06oIwzimfkTHleY6+0AGw=", 1207730341),
         S.d("t8F1HjAoO0apL+yEKmvxoNiHRJBpMRkygwwuEhjZcuX+PKktqFj5sqWRmBJUyuUDeSxA1BtdntjkeT7RMx8k0iT0VjRYPru7", 39121344),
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
      var38.bind = new Setting.Bind(S.d("esfgERD292GEDmTXk9mZq2S0r6c=", 1281968981), var3.aimAssist());
      Tab.Section var39 = var38.section(null, true);
      var39.settings.add(new Setting.Mode(var37.modeProp(), null));
      var39.settings.add(new Setting.Slider(var37.predictionProp(), null));
      var39.settings.add(new Setting.Slider(var37.rangeProp(), null));
      var39.settings.add(new Setting.Slider(var37.fovProp(), null));
      var39.settings.add(new Setting.Slider(var37.speedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("aN9H6gOKlgMDUGPW", -205084011).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(Setting.Toggle.of(var37.lockOnVerticalProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("uZ283OBMpdR/HWmp", -1269459649).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.randomizationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("afqhrsl9Nu/0vR3V", 1996086445).equals(var37.modeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Mode(var37.sortProp(), null));
      var39.settings.add(new Setting.Mode(var37.switchModeProp(), null));
      var39.settings.add(new Setting.Slider(var37.switchDelayProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("2G3ZDTCTOV56bg==", 1874771739).equals(var37.switchModeProp().getString());
         }
      }));
      var39.settings.add(new Setting.Slider(var37.multipointHProp(), null));
      var39.settings.add(new Setting.Slider(var37.multipointVProp(), null));
      Tab.Section var40 = var38.section(S.d("bh9L24ZnQ5p3y3puMBbs6CLlJWo=", -246332939), true);
      var40.settings.add(Setting.Toggle.of(var37.holdingWeaponProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireLeftClickProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.requireMouseMovedProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.disableOnBlockBreakProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ignoreTeammatesProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.silverfishProp(), null));
      var40.settings.add(Setting.Toggle.of(var37.ironGolemProp(), null));
      var40.settings.add(new Setting.Mode(var37.behindWallProp(), null));
      final Recovered_40 var41 = var0.getAutoClicker();
      Tab.Module var42 = var10.module(
         S.d("tud0zKKkShToGxtklA3wNuY6RSHlOoJe", 1806591677),
         S.d("90ct/NBJLJy+xGys9tSqUm3yEf86nCyHkh9RAr42SfBETPxMqd4ElFA9ySMEVPhiSNthcwxXxTIVWZBEEZXvHDmRXhquOVKbxs3a7rYolYf67w==", -1812998189),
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
      var42.bind = new Setting.Bind(S.d("6/qrvQYWrQ0xz5RXaJspSl/mQTGZjRcP", 868415251), var3.autoClicker());
      Tab.Section var43 = var42.section(null, true);
      var43.settings.add(new Setting.Slider(var41.cpsProp(), null));
      var43.settings.add(new Setting.Mode(var41.patternProp(), null));
      var43.settings.add(new Setting.Slider(var41.aimDelayProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.randomizeProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.exhaustProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.whilstTargetingProp(), null));
      var43.settings.add(Setting.Toggle.of(var41.noHitDelayProp(), null));
      Tab.Section var44 = var42.section(S.d("J3ojELdbQy2TTBQV8Gs8QPentAw=", -825441339), true);
      var44.settings.add(Setting.Toggle.of(var41.breakBlocksProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.holdingLeftProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.notUsingItemProp(), null));
      var44.settings.add(Setting.Toggle.of(var41.clickInInventoryProp(), null));
      final Recovered_2t var45 = var0.getAutoBlock();
      Tab.Module var46 = var10.module(
         S.d("O1B9md/ipe+n3qtdz50O4p2Ul3k=", -820880904),
         S.d("624fToI1miPdRuF6bEp/Ce41OaXcv6/QxY0U3riqJr2xa7Aeu8L6O4/FKVC+kVFOc2Zm5uzVd7Q=", -2100975617),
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
      var46.bind = new Setting.Bind(S.d("kAKFghEd+pDGqQ0wOmH3Ex3rLz4=", 45560117), var3.autoBlock());
      Tab.Section var47 = var46.section(null, true);
      var47.settings.add(new Setting.Mode(var45.modeProp(), null));
      var47.settings.add(new Setting.Slider(var45.rangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("kMUo9X7M8GA=", -1922960810).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.maxHurtTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("bT5MNpK12RjlQ5T16UO2KoIo", -1077825309).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.durationProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("FMTBV9RIJGw=", -17917886).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.wallHoldProp(), null).unit(S.d("e/PJ6Q==", 1885749902)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("CQgs2jwAKWk=", -1376457116).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.blockTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("t3h/oX1clSw=", 1049811346).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.releaseTimeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("C9oWSyNoqM0=", 1279641535).equals(var45.modeProp().getString());
         }
      }));
      var47.settings.add(new Setting.Slider(var45.spamRangeProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("Os2OEYo1SfE=", -1835720088).equals(var45.modeProp().getString());
         }
      }));
      Tab.Section var48 = var46.section(S.d("FIs2LGjvLHnOnnkq7ywMa6F4LDs=", 1784293465), true);
      var48.settings.add(Setting.Toggle.of(var45.holdingLeftProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.holdingRightProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.damagedProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.ignoreTeammatesProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notChasingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.onlyWhenTargetingProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhenKbProp(), null));
      var48.settings.add(Setting.Toggle.of(var45.notWhileBreakingProp(), null));
      var47.settings.add(Setting.Toggle.of(var45.forceAnimationProp(), null));
      var47.settings.add(new Setting.Slider(var45.randomHoldProp(), null).unit(S.d("cWaM7g==", -648171725)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("QSlOHF+3ipw=", -594541844).equals(var45.modeProp().getString());
         }
      }));
      final c var49 = var0.getClutchAssist();
      Tab.Module var50 = var10.module(
         S.d("lKsxLARvk1NCtRWtUhxloibeYSSvEGeJlLA=", -1444599134),
         S.d("Yt5BGm9yEWav0WBSf/cazBUWr5l0gUwpKlZckeBjMU+2qqrxCo7hDFXCyb1RK3NvAljZa2nqieTXDflrYcBicVq4qTstMVgO1I5yx9mp", 2073366102),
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
      var50.bind = new Setting.Bind(S.d("xUOHkEOZdUbG7nUckXz1FtFildFosdrFJ7g=", 790331601), var3.clutchAssist());
      Tab.Section var51 = var50.section(null, true);
      var51.settings.add(new Setting.Slider(var49.fovProp(), null).unit(S.d("IO0=", 1229681559)));
      var51.settings.add(new Setting.Slider(var49.maxRotationSpeedProp(), null).unit(S.d("FEg=", 1468299994)));
      var51.settings.add(new Setting.Slider(var49.minimumFallProp(), null).unit(S.d("c6wYhGwHx672KLlYY6s=", 470308288)));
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
         S.d("ZwMWtZCvGv6oq+llKdF+PxoYCa1fLg==", -83365988),
         S.d("hOz3rs12rQ3gfROBp0rQTGimDmIdTOdr1B5MuJLOVGiqgqpWHmmjYBY5N5qSJ2cp6njJ8PfhTa9o11vHS7Nu1Qx8uHQneUdJ", 880214824),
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
      var53.bind = new Setting.Bind(S.d("LleeN4eiNSxi3MMv2FVGJ0eTSLsqXQ==", 708283634), var3.veloBuffer());
      Tab.Section var54 = var53.section(null, true);
      var54.settings.add(Setting.Toggle.of(var52.disableOnInteractProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.counterOnReleaseProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showProgressProp(), null));
      var54.settings.add(Setting.Toggle.of(var52.showDirectionProp(), null));
      final Recovered_2g var55 = var0.getStasis();
      Tab.Module var56 = var11.module(
         S.d("UhYbQXQojU61d3SF", 752953541),
         S.d("NOmH/s4nuJBEqiBH18qEh91CiiITVXCILjvIMgA8rgNMinFE98D/otDn31s8JyopQSV3cdEn//6K07JoKA1idm+pWkOwfhqNxho=", -637682455),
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
      var56.bind = new Setting.Bind(S.d("prM4YlsR7Y98+3/Q", 1837307782), var3.stasis());
      Tab.Section var57 = var56.section(null, true);
      var57.settings.add(new Setting.Mode(var55.modeProp(), null));
      var57.settings.add(new Setting.Slider(var55.pulseProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("q6VtEeZNvQvzSg==", -1599850676).equals(var55.modeProp().getString());
         }
      }));
      final Recovered_1c var58 = var0.getVelocity();
      Tab.Module var59 = var10.module(
         S.d("wWBfrGh3mjScLfZpbgePEQ==", -1071032099),
         S.d("ca5Pz82F3KY+FpB7Ye2gvaf4ncsRlutg5SsGTwYyXpf9PB7XDM0TOu0Cpo6TrKlLM3NowbbS09ERfos1", -1619168604),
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
      var59.bind = new Setting.Bind(S.d("kRpCZQ1wStD0M3CizVJqwA==", 737513920), var3.velocity());
      Setting.BoolGetter var60 = velocityMode(var58, S.d("1VyIFjH1vT1Zkg==", -1705958644));
      Setting.BoolGetter var61 = velocityMode(var58, S.d("oXObaX/MYDrIDRHnC48=", 863431916));
      Setting.BoolGetter var62 = velocityMode(var58, S.d("4PflcSGsLvOzVvRC", 61087511));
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
      var63.settings.add(new Setting.Slider(var58.chanceProp(), null).unit(S.d("EAA=", -1389689056)));
      Tab.Section var64 = var59.section(S.d("Nk/Aa29d99Jj8Vqg9BHtkCZUH+8=", 1259379489), false);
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
         S.d("IY9tehKGLAHrQHTMRKHhJ5K0TvU=", 99191703),
         S.d(
            "vlXiVii4gFxjOsbec2O9zk8OqiQgteEds5EpP4vyZcytKuxaZRcsab6e0P2gLPIXrnOGxJsQif6emy7gkO15eoCHYMFqMFBzRFw+FQinCKliVPWyLc/ktDXTM2oRFvHCk9dlf1S1A80zBw==",
            -2060329274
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
      var66.bind = new Setting.Bind(S.d("+kFp3PFWTBvD0DF0k7CVoK76NVE=", 1679590247), var3.extraKey(S.d("NF9gw2x9M8MVOeKIsGOnK8EPJQk=", 21500877)));
      Tab.Section var67 = var66.section(null, true);
      var67.settings.add(Setting.Toggle.of(var65.requireUseProp(), null));
      var67.settings
         .add(
            new Setting.Grid(
               S.d("aFQkxfeKizrFjNBpVQs=", 319709565),
               S.d("gYFMtvicMCoSlVq5sB9OaRVdiISIbx63xAHPMF+8VU39IMHttuPkoErkEu3NCQX7So1xaoxPLJrUZSRR283h1qcKOdPIhtp+OlEqMnpBaBSpLghIf+MvpzQR", -1855373568),
               new String[]{
                  S.d("3gYG5+u1guo=", -337573386), S.d("2JZW89AYdSo=", -1843658610), S.d("2an/1cxoq2dQUg==", -1794828375), S.d("cBJi3/0nsvNnEA==", 1224738984)
               },
               Recovered_3e.CATS,
               Recovered_3e.ITEMS,
               var65.gates(),
               null
            )
         );
      Tab.Module var68 = var10.module(
         S.d("L+4cyqABoVdq3n7ZMnU=", 672719124),
         S.d(
            "uCG/NXi7J+xUh2jvGl6DcMIFYF/SPVK4TN5x2S6VPQyIVV3NQSfPZwvryyQ1Ay51vFPHtzBvYyAvQVIBeAw0uQS5CCeA1iwA1Zyb5R6MroUiEGjkgQ8wnNTZpQ39O8yAnyJZ9S2MksaJ5yF5tW9TguijV+xw09QGrTabq9mDKhQ=",
            -1627378068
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
      }).noun(S.d("g9UN4TsotLv7Ew8H", -567359978)).unique());
      order(
         var10,
         S.d("+nHymSCNqnsXOWNA57M5xA==", -953214355),
         S.d("uI7PX3F3st8w/zTr761gkM1q", 78131730),
         S.d("mcRTsR6g64r314Tg", -1119990965),
         S.d("k95uvDpdYAqPF1jPQNY3lR8aLzY=", -1535440268),
         S.d("SMQqRxTI7IwuVYdOTIPKtkxMIN4=", 1755918909),
         S.d("N070pnJ3/yEpyJPBbfWjmywEv/6A5TM4", -1262942288),
         S.d("KR0m0EeqLQr34LgWS66+y3Qb+mI=", 1351421568),
         S.d("/KbAXLznacM9P5zbOwbzzw==", -1565964500),
         S.d("Ag10aXmUZimYP5Y974DdLSyH", -1565500933),
         S.d("zb4KFK4kea2eYvD04jR2Uz1T/IjjEA==", -730575169),
         S.d("2TffMTEHYRuydnhYJ1PKtz65MNRKDw==", -325527899),
         S.d("a5o7Uorv16MeEG02sfBJx93JcpFm6/AW8ZU=", 883969698),
         S.d("LVVFJ0Jo0JbGZ3rXtnk=", -1714885778)
      );
      var1.add(var10);
      var1.add(var11);
      final l var70 = var0.getEntityDistanceConfig();
      final Runnable var71 = new Runnable() {
         @Override
         public void run() {
            var70.sync();
         }
      };
      Tab var72 = new Tab(S.d("JuD0eHZvvdE+6R5t", -1514685177));
      final Recovered_28 var73 = var0.getAntiInvis();
      Tab.Module var74 = var72.module(
         S.d("TfvvMA39jxtveNF6Q0dbXkMTOP4=", 773312688),
         S.d("3hIuwGU+mORhC2lTzGyTFIGjwJMcFEOxHpsLbyLtP+Y9VrRW9peI0nBmBlTJHQh/", 1054801593),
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
      var74.bind = new Setting.Bind(S.d("EUS5cujStu/H89vvNX81ZKcWsjY=", -1408999555), var3.antiInvis());
      final Recovered_1h var75 = var0.getNickHider();
      Tab.Module var76 = var72.module(
         S.d("tb1dfjH0VthQ/J+V9w4PhgY6LOE=", 1141424746),
         S.d(
            "hQt+XeVyYrRKCGfK27NMhFXoO1gy+WHxZ+FizoFCvRViSy1Lo0Cfp3v1wb5N5DZGeIk92UYp8tTP9SuggHaW1sNoANZZOVjpvGsNOv6GUHM9SRwXKhKezp7yjFPyAXYC6JOKCw==",
            -1559167934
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
      var76.bind = new Setting.Bind(S.d("6UH+/PGBOmP0rUtwPQeQ4bBrD60=", -1217621861), var3.nickHider());
      Tab.Section var77 = var76.section(null, true);
      var77.settings.add(Setting.Toggle.of(var75.hideGameIdProp(), null));
      var77.settings.add(Setting.Toggle.of(var75.hideLevelProp(), null));
      var77.settings.add(new Setting.Slider(var75.shownLevelProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var75.hideLevelProp().getBoolean();
         }
      }));
      var77.settings.add(new Setting.Slider(var75.shownFillProp(), null).unit(S.d("dfk=", 734878873)).shownWhen(new Setting.BoolGetter() {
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
      final Recovered_1q var78 = var0.getPacketLossDetect();
      Tab.Module var79 = var72.module(
         S.d("jq7I69PndXItLpaRAo4LbXhtNUN2UhxehBT/kr8zHjEFMKEU", 1835198537),
         S.d("/GFn4vMA0oEou+NozAcK4wqtbak4N7qofsBQBWuD1wGnktn+n4T/3NdPPsyn+yw6829LStoSPRT/eBED1gA1vd2hCUGjNguqj7v5HJAPaSkJSFbiJMkpvA==", 1553899836),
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
      var79.bind = new Setting.Bind(S.d("QU08I7CbRuunpGSoIx9a5YW59YBXGZIkatvc7JGrTitHoItJ", 676831417), var3.packetLossDetect());
      Tab.Section var80 = var79.section(null, true);
      var80.settings.add(new Setting.Slider(var78.highLatencyProp(), null));
      var80.settings.add(Setting.Toggle.of(var78.ignoreLimboProp(), null));
      var80.settings
         .add(
            new Setting.Button(
               S.d("djfbtD5U1GpLcFPtqXyZP5JfhFOIcHJz", -389957511),
               S.d("ylNqbcucndHmn2DswvFl6vcZeASgB5i/nbnQicZVhrSOP692CMD6QigOY0Go+r2sFzMxEwKThW7aSN7GrfaduA==", 1317159717),
               S.d("HVUwYQqZ01U=", -940963176),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var78, S.d("xRljEtCtppN6eRVFwhwSEQxUwK8L+RMP0Uw2oFEMiuipxapI", 1693978173)));
                  }
               }
            )
         );
      final Recovered_34 var81 = var0.getBuildLimit();
      Tab.Module var82 = var72.module(
         S.d("Q5XgXzvXxn2yYsUVMSld7zJvvztlpQ==", 1340027665),
         S.d(
            "zVBpPU+Tj3sILqgEGu6SlLVJ+9EUB9ItO2ifv3tKxvvsK5fomkYY3Cr1lxtR1BVZGpfLKaPLrRTnZRqt9wSugqTqDN8/IYKXDATGxcJ4i7fRNZAdfIstjTFREFAgiMYG3xbTcA==",
            599679245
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
      var82.bind = new Setting.Bind(S.d("TM8/QyGtIEQyVhklVM6EDBdmH0WvVw==", 2016467593), var3.buildLimit());
      Tab.Section var83 = var82.section(null, true);
      var83.settings.add(Setting.Toggle.of(var81.effectProp(), null));
      var83.settings.add(Setting.Toggle.of(var81.hudProp(), null));
      var83.settings
         .add(
            new Setting.Button(
                  S.d("QDiPauLc7bgnHGIx9EqCbKTx0M/Fq1qj", 698849909),
                  S.d("yrjp1yNzmGqq7wCvhUh0tKAh8Qyw8ONdfyeeSI+46H23tev3X93rFPgEK3zfHdi+H8xiU6rwsCTDcxtWhRoqPiy3MQHWo9gr", 147929006),
                  S.d("MisOEpjk0YQ=", -1525915476),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.m_20213497();
                        var1.m_52715402(new HudEditor(var1.f_70816363, var81, S.d("vsldEcAbeFKnqd8qMHoTnl2/f08SwA==", -402359615)));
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
         S.d("VavqNpUHzshn7tZsb6hG7bo1re79x5vr", -1171772633),
         S.d("m3nZEzEKs1uZXX8Nb5zWL012TlFSpj//RyYMapoPKtf48W8+BfKb6FPHLeEvZ2RZVom+IoGCE6IkwZA85HDMTkcZddIhCry9Do2eZRH2BH672aVYHZ53hkihzj92nQ==", -1674081421),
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
      var85.bind = new Setting.Bind(S.d("Y7e1tWPQvHU9aHNx7ZnOxyUwoLnzixcY", -39955595), var3.trajectories());
      Tab.Section var86 = var85.section(S.d("9sexD6oAAPluZw==", -824348273), true);
      var86.settings.add(Setting.Toggle.of(var84.heldItemProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.fireballsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.pearlsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.arrowsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.eggsProp(), null));
      var86.settings.add(Setting.Toggle.of(var84.snowballsProp(), null));
      Tab.Section var87 = var85.section(S.d("W729+8nKQ8yUzwhu064=", 1971726145), false);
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
         S.d("HaC5uDivLvFaYPJMSANINAzm+amnlHT/ZE1uXZw9STb7dj13foGX73RE5uk=", 1577120577),
         S.d("yClL+0+bQH0KsIjpddeWg3t/VfK5dTMTiw8PFdYxKrrLUp0RK+vP+BcQWn3j11TKgQx5Co4nKASYinFMTi3wVb2sFRS9mA3y", -2116357859),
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
      var90.bind = new Setting.Bind(S.d("GwcZrBrsrjJCjpulgIHjKZlhq+9Kpi4JkSJjKnr0q/T5JkqRH8zsetjYT94=", 1446630530), var3.renderDistance());
      var91.settings.add(new Setting.Slider(var70.getRenderDistanceProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPlayersProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getResourcesProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getFireballsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getPearlsProp(), var71));
      var91.settings.add(Setting.Toggle.of(var70.getOthersProp(), var71));
      final Recovered_3j var92 = var0.getTimerWaterBeacon();
      Tab.Module var93 = var72.module(
         S.d("r/gWAO6JZZRkxCoGU6HKjuvIk2+mlz26gxMqDHNYU+BWzJoo", 250042698),
         S.d(
            "gjaChwfkkStk+SlQMNNuStPcQDxtd+5zaRZDZ44y4uzHi4sx0APoVVcJUIzVCBLms42s884zlELmvKogECpHYUTt+F8EOiEhjHZH3YTmQGMuRrr6l58HCsWfUXLP1YWi3diErGXU",
            149019251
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
      var93.bind = new Setting.Bind(S.d("olv3PyWamEu+7b33sucthaC236lzn7ufB9R/sYQf1cDnRhtw", -1311646081), var3.timerWaterBeacon());
      var94.settings.add(new Setting.Slider(var92.maxYProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.inVoidCheckProp(), null));
      var94.settings.add(Setting.Toggle.of(var92.useBuildLimitProp(), null));
      final ModuleHud var95 = var0.getModuleHud();
      Tab.Module var96 = var72.module(
         S.d("bjUy8fqx8h5lA1HeEqHQvMWS", 1617452759),
         S.d("rj6NQP2MDEhzCPodSg4uXmOFKJqBNEYcPWL/llayYOq7k2wDPsSxoSu5O6uEJ0G4UmxJ2YkmufNeGdyheTsAtpGTS1OpYyy2", 1697516748),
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
      var96.bind = new Setting.Bind(S.d("JHmvvJdQcZ7nhu7kdDXzeJVf", 2112388504), var3.extraKey(S.d("RdpT7mxgefToMA8Uzje+TbRZ", -1756562929)));
      Tab.Section var97 = var96.section(null, true);
      var97.settings.add(new Setting.Mode(var95.listColourProp(), null));
      var97.settings.add(new Setting.ColourList(var95.listCustomColoursProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("XHFNCoc1a7/F+dkr", 2103928763).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listSpeedProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return !S.d("fmxuUqO678PnYQ==", -2107497488).equals(var95.listColourProp().getString());
         }
      }));
      var97.settings.add(new Setting.Slider(var95.listScaleProp(), null));
      var97.settings.add(new Setting.Slider(var95.listBgOpacityProp(), null).unit(S.d("twE=", -436931682)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            String var1 = var95.listStyleProp().getString();
            return S.d("hB+5oImURIS1aQ==", -1014746929).equals(var1) || S.d("J6kjKIIETgHM9Q==", 742645760).equals(var1);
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
            return S.d("EP3ZFFW9t4Xhew==", -3192083).equals(var1) || S.d("sjGxeGnstVGPrg==", 228703541).equals(var1);
         }
      }));
      var97.settings
         .add(
            new Setting.Slider(var95.listRoundingProp(), null)
               .unit(S.d("X78=", -1608998516))
               .shownWhen(
                  new Setting.BoolGetter() {
                     @Override
                     public boolean get() {
                        String var1 = var95.listStyleProp().getString();
                        return var95.listRoundedProp().getBoolean()
                           && (S.d("xdPAzyJ+QXq0hw==", -1063627903).equals(var1) || S.d("T9ec51MdiXEE9A==", 1978613040).equals(var1));
                     }
                  }
               )
         );
      var97.settings
         .add(
            new Setting.Button(
               S.d("CzQeZmklYsNJRi5Ho0T76w7ROaLzPTCr", -952693877),
               S.d("evMhkinT31e+pcW4hnjPugPed0jX7xqbP1e6NTYRM0oF60JUnCZi6jOSlROzRp7heBg=", 1107080362),
               S.d("KvkjDtGWNFM=", -1375151084),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var95.LIST, S.d("/+w9QV3G11EMpYUmnExFCXTH", 522772795)));
                  }
               }
            )
         );
      Tab.Module var98 = var72.module(
         S.d("wWKN+LxRYKsMT8rEhQ6Be2wlqJDgx5IEHYw=", -1220055829),
         S.d("XTdmq03eWHIIi1leORiCHEUv8etzvu51OiUEskTkOU12+2igqaNK3PLpia1hR3cwzFXc6nVUrr+vuh3qeCNf15vf", 1580496137),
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
         S.d("/hFzSmkTqgLcdGbB20M3/2qKKfYFFVbN6UE=", 959409041), var3.extraKey(S.d("hNP2gVI+YtTwTOLKb0lgMVU7B0aKApxGbcA=", -401886376))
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
               S.d("1V/yLgjBAZAlQeknFwUoKWhlC5P7j95T", -780874354),
               S.d("eH1a6w8o1C9MKWjWlprGA0QlnfokAtErs5KDenZlWVfVhZ+56fnCXprm40FCo5LufTweMp35e4B51NvzHFyoBpiRUaY=", 1799496068),
               S.d("2XH/EsIhMHA=", 1746263733),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var95.NOTICES, S.d("ARvAIqM0u/a3YvBX9DVLVQpYvgGJfPTVU3c=", 66217408)));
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
         S.d("l6D1fm/Z3cm13ks7", 1169873252),
         S.d("gr0o+W1OvjpWsYVoGwDuR17G204Gv4ORp0xsicgoYc6LOjWbNtd/CCMWx7KUdifQxSGGwGhgM1+IdpBoCFF3hFeeAaGa8q6XVBK8X0gQuFIgnsjfZ98H/yLr4gQ=", 44586305),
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
      var101.bind = new Setting.Bind(S.d("JYiJzfmAMGeYi3eP", 257400118), var3.extraKey(S.d("Dsw4S2EgJRi5TBln", 635586356)));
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
      Tab.Section var109 = var101.section(S.d("kw3W72NPjSz8Ug==", -1739546310), true);
      var109.settings.add(Setting.Toggle.of(var100.panelProp(), null));
      var109.settings.add(Setting.Toggle.of(var100.allLayersProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.showCountProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.panelBackgroundProp(), null).shownWhen(var107));
      var109.settings.add(Setting.Toggle.of(var100.onlyToolsProp(), null).shownWhen(var107));
      var109.settings
         .add(
            new Setting.Button(
                  S.d("n4tKQz9kk8ods3fIASU5Lgtl0Jo=", 425209112),
                  S.d("i7G23ybetn7ABsGiBYnbO1CI9Jd8YgM630eFdLxNNmvFT73ykHdIsLo/6evVjnpnOouYKUmPwWoyuZfVBTAwdtEAp3bprNa+fSdOapSExv4T/glljqFRVQ==", 1147311224),
                  S.d("BEWJsijE4AI=", -2082221533),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.m_20213497();
                        var1.m_52715402(new BedPanelEditor(var1.f_70816363));
                     }
                  }
               )
               .shownWhen(var107)
         );
      final Recovered_21 var110 = var0.getPotionHud();
      Tab.Module var111 = var72.module(
         S.d("eBYPAZci5erXB+Calcml7hzmgFo=", -416043427),
         S.d("dcPgCnWBWNoaYrOHt6eKNSO2vEV+ngz7M8sLh6Wx+0ARjJKpOAc0dihOGMEvDIP+kLZ7DA+70IWRVKsNfURkjrG7l/Rfz1ByPDvWig==", -1812326441),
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
      var111.bind = new Setting.Bind(S.d("Z1VzxO1gmxcXR2jNrCTI8GokvkA=", -1604669357), var3.extraKey(S.d("UXy8f++I/kmnH52j6rLQaNCONc0=", -442989683)));
      Tab.Section var112 = var111.section(S.d("tTmPtNxx/3M=", 20592002), true);
      var112.settings.add(Setting.Toggle.of(S.d("pfXvbYhFYoA=", -1531464045), var110.showIconProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("DokvN+B+RT0=", 1574840407), var110.showNameProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("4EmluHUxChCCCQ==", -1647589956), var110.showLevelProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("a+na04Y5Sno=", -502000505), var110.showTimeProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("Nh7Fx++6l+RwFyznpaPegWiIXF8=", 1578103705), var110.backgroundProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("COpi62HTP3F25CCylJDxzvpvy36vnw==", -1524294229), var110.nameInColourProp(), null));
      var112.settings.add(new Setting.Slider(S.d("HPhdJnpq/kFDrQ==", -260560714), var110.scaleProp(), null));
      var112.settings
         .add(
            new Setting.Button(
               S.d("pcMBpV2/JPfYclB3m9uRzw==", 1462367652),
               S.d("hClXXcjYYFxual/XROZm31z5kLu5hlqlRN7Kfw/1WqEFVVPVT+HzPZdL3J98mwxm1q0U3zM8qOB6N/kId/m4WQ==", -345393267),
               S.d("V9RpBEJ2ZfI=", -1503194267),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var110, S.d("PcDVYzhtQAeuXJlSoce9DnPnf6M=", -1009716172)));
                  }
               }
            )
         );
      var112.settings.add(Setting.Toggle.of(S.d("w2Jq6QsUCcSxaQ==", 1065817610), var110.listSpeedProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("zx4cTa5jb+I=", -110169632), var110.listJumpProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("9V2am0Rr3EtzCQ==", -1573237546), var110.listRegenProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("DLPCdVpHlT0DdOv/13U=", -1129375717), var110.listFatigueProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("Dde4m5A58gtypg==", 686914764), var110.listInvisProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("9TgHhxyISpM=", 1736795845), var110.listMilkProp(), null));
      var112.settings.add(Setting.Toggle.of(S.d("24RufDDLYDKW9Q==", -173796039), var110.listOtherProp(), null));
      Tab.Section var113 = var111.section(S.d("AvTVgsA5gNDhIOl7Jll7q5kJ", 1792046266), false);
      var113.settings.add(Setting.Toggle.of(S.d("4AbLBXoF6nF5gIdcoN/o0fKj", 326154717), var110.crosshairProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("l8LDb1h7raCzpTPwM9c=", 879686486), var110.crColorsProp(), null));
      var113.settings.add(new Setting.Slider(S.d("0VMdtjb63eq0tovs", -40340028), var110.crBelowProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("W0raGpgZ5De7GQ==", -1929972587), var110.crSpeedProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("UJ6kHdst9SI=", -1273020305), var110.crJumpProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("0dTUYxPeUG73nw==", -167063487), var110.crRegenProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("ENmlkl9Z7fPHK+hBAN4=", -1915609876), var110.crFatigueProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("X0b93RqrhlJyPQ==", -580183359), var110.crInvisProp(), null));
      var113.settings.add(Setting.Toggle.of(S.d("13W+2zqqxgE=", -547567929), var110.crMilkProp(), null));
      order(
         var72,
         S.d("g/Ai72TgzTcx+MXzsSxC1L5NoVsNN9t9", 1931802448),
         S.d("739qDgaqMR1T3PJb79G5SmsOiEo=", 1722484473),
         S.d("qrwToIVZp7FSghXd8RvR6gdWSm0iRQ==", -875308897),
         S.d("vnDneE5oWJWn4sGz", -498992315),
         S.d("WUF4Hn+KzkD3lTHzUmt4n40LEhU=", 101436965),
         S.d("T8gcsk4HQEfUnDP+bbeVClSx", 472114337),
         S.d("TDyqcN1wyW7XuTUGs91gtPZabrRHAwLojeU=", 1489279417),
         S.d("ufrwFSm0iX7C52dbOH65sUbd4/4=", 1546388897),
         S.d("d39g3zEeNfpfbc2ONfY23tbadhVs3WxJvey7eBVzzk5u176m", -1245099994),
         S.d("m/jRjRZQJX1pVTb7zv/ygvqqY1ZutjS8+kH9istZ0evb1imH", 212387827),
         S.d("QZmiuLsa6USEmGLGJAJ8FpXzC0hxIEHILyH1JxUKI8Ruvo567tu6/4N8284=", -184567599)
      );
      var1.add(var72);
      final Recovered_41 var114 = var0.getOverlayManager();
      Runnable var115 = new Runnable() {
         @Override
         public void run() {
            var114.reloadKeysFromConfig();
         }
      };
      Tab var116 = new Tab(S.d("bJBjpqagreHqtPrZZQ8=", 1235769462));
      Tab.Module var117 = var116.module(
         S.d("ioEAHgfilkO/SzEqQ4I=", 1484239797),
         S.d("fKQqcToOLSVVI18iNmI+sQba563y6l9RZL8Ly65t4cgkVjXqK/oaAH5eYNiBrA==", 1937324918),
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
      var117.bind = new Setting.Bind(S.d("s/9XMCwA1RREhXXQ5yk=", 1774367287), var3.overlay());
      addCategory(
         var117.section(S.d("dQwt3wMHEKShjnNijC765Q==", -1618110716), false),
         var2.getCategory(S.d("E3jJqjSyImvSvzfUwi9NlYkhRB1Dtmju", -1007049052)),
         true,
         var115
      );
      Tab.Section var118 = var117.section(S.d("OylsKj48R7IM1JO2VOI=", -128440430), true);
      addProperty(
         var118,
         var2.getCategory(S.d("PyQHlhPRS9Zfaso11AU1clz/qfWnNU1F0rySwnoI", 1056089947)).get(S.d("O6mqnaqQWZPqHrTDCgeWjydMgg6ycn7z", 1855361841)),
         false,
         var115
      );
      addCategory(
         var118,
         var2.getCategory(S.d("jDP9mJSTNlUdtBd1q8dEKZZou+2aSaePhFkAUMr2", -622871064)),
         false,
         var115,
         S.d("xc33TJv6kaRbaVoSUh3cYivoD5f/HJae", 1770662445)
      );
      addCategory(
         var117.section(S.d("hte3WIuYNtw8YRi6jc0=", 1918175138), false),
         var2.getCategory(S.d("pP4bNDFpNGAgBoyLzBnK+qpOoyAClVRKcWqdqeen", 1235265489)),
         false,
         var115
      );
      final Recovered_1w var119 = var114.getConfig();
      Tab.Section var120 = var117.section(S.d("2VitPj6tk8L4yQ9iiW7iMnMdwcM=", 1220420747), false);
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
      ConfigCategory var122 = var2.getCategory(S.d("Etp3HaiicifkfPH7zzUt345sTNYDK3v1VaGMqYUZWwgw1icC", -999340904));
      var120.settings.add(new Setting.Colour(var119.backgroundColourProp(), var121));
      var120.settings.add(new Setting.Slider(var122.get(S.d("U5StonWA0y9SAFgAH1VAa/DlzEoFEk/WWXa059FZGIT3Wq90", 963211900)), new Runnable() {
         @Override
         public void run() {
            var119.colourEdited(null, null);
         }
      }));
      var120.settings.add(new Setting.Colour(var119.headerColourProp(), var121));
      var120.settings.add(new Setting.Colour(var119.borderColourProp(), var121));

      for (String var126 : new String[]{
         S.d("sofhjR3GNnAD2lBycePy+jXDbaCkl7pT", 1392440102),
         S.d("eTI6LhkpEUtirZUMuY1KFM+wmLXey8ivhHU=", 1591678439),
         S.d("ONYnxLYs/U6rwjVWnXpGnp80", -1368456276)
      }) {
         addProperty(var120, var122.get(var126), false, var115);
      }

      var120.settings
         .add(
            new Setting.Button(
               S.d("1WrG2juNviswmOY2IshTmQ==", -482924874),
               S.d("lSuCQcijlbBpXr41szC3Bq86ROO0b/0sZIOn+tZIIz9+lYo46oq0GxesE5TOEplFlwPMbd99NQM=", 1818768810),
               S.d("8aQjZ9m+96A=", -2023829744),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new OverlayEditor(var1.f_70816363, var119));
                  }
               }
            )
         );
      overlayTab = var116;
      overlayModule = var117;
      overlayAppearance = var120;
      final i var210 = var0.getTabStats();
      Tab.Module var211 = var116.module(
         S.d("dxu16zlnZWMg7S/KVaaAeiMQ", -1044609488),
         S.d("PJQfaJhI/Wy90PSB5/krHSkDVVbPTtO7ayXJbcS+07NMHwJMDCWkZtuuUK2BSYflHEK4gZXQC9v1rUVUkT6jCPpOQ6Qlc0snG9lzJBByHdvC4q364g/fAA==", 1102156556),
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
      var211.bind = new Setting.Bind(S.d("CzaoorqwP+0BGxD5i0D5bcPw", 287136011), var3.extraKey(S.d("0dFmRvkeDgFUY5f8Z6hgj+V/", -1265589358)));
      Tab.Section var212 = var211.section(null, true);
      var212.settings.add(Setting.Toggle.of(var210.starProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.fkdrProp(), null));
      var212.settings.add(Setting.Toggle.of(var210.tagsProp(), null));
      final Recovered_9 var213 = var0.getRejoin();
      Tab.Module var127 = var116.module(
         S.d("mXJI6ZdVn7XLV7jC", -102103683),
         S.d("b24hjOGbjg0BVCp3031cfZ9gnQSDhlDTZtUGUEtGq6cuRwSKrxTOzsjIKEIl5+3HL7sg0JqFQ5UQR7iJMZO2bW7j8/K9NM0KbIU2eMkA9l7YcQ==", -1602429950),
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
      var127.bind = new Setting.Bind(S.d("UKOpeR9cgZUrOSEs", 792912758), var3.rejoin());
      var128.settings.add(Setting.Toggle.of(var213.bedAliveProp(), null));
      var128.settings.add(Setting.Toggle.of(var213.aboveVoidProp(), null));
      final Recovered_1 var129 = var0.getAnticheat();
      Tab.Module var130 = var116.module(
         S.d("IyCrz+VSyir/DvIjGn+pRvwg", -2074859172),
         S.d("tCGhveFbl5hs9CUW02HT1o+6yxUiycSGyNDhaoFmpudWMHrujlQGdgEQeomfaJ8s2zg+8uqk80/9kS0xzVK3cpIEQpwxiHwek04Lgg==", 1637467236),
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
      var130.bind = new Setting.Bind(S.d("P7SP9VbrZBRtWCfhwjz2+Gtn", -1575720205), var3.anticheat());
      Tab.Section var131 = var130.section(null, true);
      var131.settings.add(new Setting.Slider(var129.flagIntervalProp(), null).unit(S.d("d2Y=", 877124376)));
      var131.settings.add(Setting.Toggle.of(var129.ignoreTeammatesProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.shouldPingProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.tabIconProp(), null));
      var131.settings.add(new Setting.Slider(var129.thresholdProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.popupProp(), null));
      var131.settings.add(Setting.Toggle.of(var129.nametagMarkProp(), null));
      var131.settings
         .add(
            new Setting.Button(
               S.d("aLt7eOq5zHFaawJhwcypVJNZNx8gvWgss+PxAQ==", 771534842),
               S.d("XVH1ldzF782uG6sUi4iorEL2yA0OlxpiCRKIM823eilM9X09r/+dcBx6vNZFHNegf1/gyoeuMRtLfBi4+LSa/DN8i60=", 1326745679),
               S.d("5G2uckoaO+E=", 568515178),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var129, S.d("MuVlCowCQqisua/eGHYLkTcSerI0Ydy1gxkT97An", 295065536)));
                  }
               }
            )
         );
      Tab.Section var132 = var130.section(S.d("McJgszKjDVr/qClx", -2066162207), true);
      var132.settings.add(Setting.Toggle.of(var129.autoblockProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.scaffoldProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.bridgeAssistProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.stasisProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.fastMineProp(), null));
      var132.settings.add(Setting.Toggle.of(var129.noBreakDelayProp(), null));
      final Recovered_2i var133 = var0.getAutoChest();
      final Recovered_37 var134 = var0.getFastMine();
      Tab.Module var135 = var11.module(
         S.d("5Mlpb4ccrohymgK6yZ/DKHYa", -589531382),
         S.d("EwTjVLq/PdBHarPC+7HsoXNo5RzDcr5I369/93KULIzKop06IFAQrFqzZ7oXj36QK64e3dvWo9zSSA==", -815005530),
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
      var135.bind = new Setting.Bind(S.d("A+WHPqtRo8eH/iNIQdoSEMhb", -1023683665), var3.fastMine());
      Tab.Section var136 = var135.section(null, true);
      var136.settings.add(new Setting.Slider(var134.speedProp(), null));
      var136.settings.add(new Setting.Slider(var134.breakDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.decrementDelayProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.itemUseFixProp(), null));
      var136.settings.add(Setting.Toggle.of(var134.groundSpoofProp(), null));
      final Recovered_14 var137 = var0.getIgnoreFatigue();
      var136.settings.add(new Setting.Mode(var137.modeProp(), null));
      var136.settings.add(new Setting.Slider(var137.speedProp(), null).unit(S.d("9Ow=", -611946102)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("R7hdFErQJzQ926MgzvBkgg==", 1950655755).equals(var137.modeProp().getString());
         }
      }));
      final z var138 = var0.getBedNuker();
      Tab.Module var139 = var11.module(
         S.d("0PNnHcZdcqPHxSgjPaDQRZ9D", -1532471320),
         S.d("NrJ1G/R+JUeq/Sq09p8p8vWh4s20BMPtznhYLJFuGxr81NxsyeGGbEE2iJMwwUEWaaUqhwva9L3pPCcTm4cUOMBzPMVMu4S+vcDusgFYk2x/GmXFlnA=", -917389197),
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
      var139.bind = new Setting.Bind(S.d("oq9d1cY1xo7fmxx+9ZJT+y5z", 1159573925), var3.bedNuker());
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
         S.d("0QJDWKy/V9igoj0N/OPjDKe12Ch6dw==", -432943143),
         S.d("ooPwj36OWZZFfHcFAnlxZR5S1Ms0SWywl4PW4Jf5xlthcAhjghqgztpKi6XbRkCKWx3OiUaJ/3WnLYfrG7yQBrPv/TDM1X0A5QgXqOt150vCFcTOxucl6NXgaL0=", -1895835989),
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
      var142.bind = new Setting.Bind(S.d("0rN+oZg+1+zpe6U6H/vnSCqQtlTBSA==", 942779976), var3.invManager());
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
                  return !S.d("S+q6IeOp4Io=", 987574690).equals(var1);
               }
            }));
         }
      }

      var143.settings.add(Setting.Toggle.of(var141.mergeStacksProp(), null));
      var143.settings.add(Setting.Toggle.of(var141.dropWorseProp(), null));
      final n var214 = var0.getOpsec();
      Tab.Module var215 = var116.module(
         S.d("btcLIUN8EUDw+Q==", 1302985939),
         S.d(
            "YxulBe2RI8H9HN22MC3VHZd7FEKjkEuackKXylqSqHPq91y2r8ENfQi8nR7iqhZr7eTGKBkeBSHvbfsLUkxK5bDYvu70i+J8ZHiDZbjHWr26dyf294fsISxKClWlCb5iH1pwe+TmX6S4q6iKSOs=",
            -775703773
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
      var215.bind = new Setting.Bind(S.d("xRFI+btbOafmcw==", 1437650517), var3.extraKey(S.d("/LhDk7o5VgKzYw==", 531172960)));
      Tab.Section var216 = var215.section(null, true);
      var216.settings.add(Setting.Toggle.of(var214.antiQuickBuyProp(), null));
      var216.settings.add(Setting.Toggle.of(var214.antiPingProp(), null));
      var216.settings.add(new Setting.Slider(var214.pingBoostProp(), null).unit(S.d("ddVUNQJn", -1784605505)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var214.antiPingProp().getBoolean();
         }
      }));
      var216.settings
         .add(
            new Setting.Button(
               S.d("5fJOCjNSrJb5Tl39", -370874606),
               S.d(
                  "h9u3Sb/IwfBRluqT9FDaXu7dLRpDUSX+QBZI61N0CC9SffgJP9Qp/t0+g9uXWTzftBI1rtmhbqeOxAZr05nVwEquFxpVGvbxXY64HnViPaCnHLp+QcsbuT7+SFbYLkAfiAdMIB5rvhWGTn4rUzmQQHrOwdlb1zMgUTyySjDPsy7R+jO+",
                  -1559417787
               ),
               S.d("ZMpyZOFdhpDI6dKa", 1566673667),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.m_20213497().m_52715402(null);
                     var214.setUp();
                  }
               }
            )
         );
      var216.settings.add(new Setting.Text(var214.copyNameProp(), false, null));
      var216.settings
         .add(
            new Setting.Button(
               S.d("GwSZiWXXexwO0Q==", -2120312190),
               S.d(
                  "d2GdWUqMou8QYDZH0VyPc56lvg3PJ0bgmBqLV4yrWXy77ESKuIAoFNYVW/CPH+I+CRkY4aQj6eA4FaViS5E6qYRz2+0yqaqagfePQbWFGBABQbJaNYXxj+zycR1KLmEIjNTHZ6mlxGBI36b6ehX/ZFbLX9YgE9p7/yRA6g==",
                  -1347903064
               ),
               S.d("OXGdFcHi/T3IaQ==", 1276931824),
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
               S.d("+jzSytvkwFPRJwd+fJC5MMputKO3DwYuk+WgSA==", -840310993),
               S.d(
                  "0iILuXpOuiptl/UsRQguvqcD3XKqoURHCJWoX324b8RittFbpzf5XuH3PTszoih387PXojueGn382CKM4gqM8eAs8Em7MTv/FhDxHUBRRulezN0zGgUHpPx1qZn8yqpk8NggAkgOlTogFjnxX01twcT9AqBMpRS1teMQoIdo0GgLWdSPCuWpC8YRScYH0w==",
                  43610265
               ),
               S.d("JZ4UVXij0+CmOtgE", -1164646269),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.m_20213497().m_52715402(null);
                     var214.setUpAsCopy();
                  }
               }
            )
         );
      var216.settings
         .add(
            new Setting.Button(
               S.d("V7G2DqSISqvU5iql9PQ=", -19276848),
               S.d("TbBVGQY/KIpevG/r5iIqTCbJKCXSWLZJ0mEkP2OCy8vd+7I3RBrK+SfTRmrWRUjsEH1xP6PItu+UOXPtiXQZ1YwEtU0z3RGvA32GttdSgjGiWw==", -1231288460),
               S.d("jJolKQiNs2itNGJIn2g=", 1191404536),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft.m_20213497().m_52715402(null);
                     var214.restore();
                  }
               }
            )
         );
      final Recovered_3v var217 = var0.getAutoLeave();
      Tab.Module var149 = var116.module(
         S.d("0+Wt0b7eTdRhi7hXDJohO1t62T4=", -881490334),
         S.d("iBzwE9SBCjfcEeNHUMpqPAx4pyIZbI2k2k2bRiCISYnnYl9wPIRoTim4zPr9WuELh5V0ypGOZnmk0SUQ", -1672765285),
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
      var149.bind = new Setting.Bind(S.d("W2cyurd6VoAimQfEmxIpQJtwoRY=", -1657070305), var3.autoLeave());
      Tab.Section var150 = var149.section(null, true);
      var150.settings.add(new Setting.Slider(var217.healthProp(), null).unit(S.d("w/IAOoPH", -1726885276)));
      var150.settings.add(Setting.Toggle.of(var217.inVoidProp(), null));
      var150.settings.add(new Setting.Slider(var217.voidFallProp(), null).unit(S.d("/XIY9hvbs7QXYMLiWu0=", -466987801)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var217.inVoidProp().getBoolean();
         }
      }));
      var150.settings.add(new Setting.Bind(S.d("quYtEI1p77rxjNxtFdLaAf7WvVI6TiM37AVTqw==", -1437707336), var217.leaveKeyProp()));
      final StatusTracker var151 = var0.getStatusTracker();
      Tab.Module var152 = var116.module(
         S.d("N78i6kgg3jSsoG96Om0vp9l0zOHc+Bau1SlTqw==", -1812906086),
         S.d(
            "rfIg8N5oVRSm5vAxN8d9EiIH1zcwVmxVEDLq9ne5me9Ery4BohkF2Neh2fqO+bWSJ8VSUR26UygFWD4aZ1unaa87VeOEe3NgUBdfgkxTfgwKo0iGriLuJ2WOkMyUXIo8ousGOOfQ",
            -1179000318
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
      var152.bind = new Setting.Bind(S.d("Pj5PU3i4E1lzC7243dNiciP/mdBUBtH+pWHP2A==", 862576286), var3.statusTracker());
      Tab.Section var153 = var152.section(null, true);
      var153.settings.add(new Setting.TextList(var151.targetsProp(), null));
      var153.settings.add(new Setting.Slider(var151.intervalProp(), null).unit(S.d("mnv7rg==", 1723041774)));
      var153.settings.add(Setting.Toggle.of(var151.offlineAlertsProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.soundProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.showHudProp(), null));
      var153.settings.add(Setting.Toggle.of(var151.onlyOnlineProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return var151.showHudProp().getBoolean();
         }
      }));
      var153.settings.add(new Setting.Slider(var151.hudScaleProp(), null).unit(S.d("DLs=", 402141202)));
      var153.settings
         .add(
            new Setting.Button(
               S.d("mBPYDlAmkiRmdf1/Bwn9P7ZkXkuG35LA", -578806230),
               S.d("ZTPbbZJFn1+VJEi92SI3Vu93PAzdj3KrOg6bJAAPuTpb1ltfjigM+6UjILgxzLja9vlKuzg5XkHsLMcHVCE=", -1417831107),
               S.d("RkfdEEsgpH4=", 1946773342),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var151, S.d("eqgLEw241Nj7+JdKyWuM5u5iQywWzp4zgPLLnw==", -403904512)));
                  }
               }
            )
         );
      var153.settings
         .add(
            new Setting.Button(
               S.d("3us7A2vgQlvKNrt+rmsNSA==", 1757250394),
               S.d("27zmsdK0nj+jHeen7HNQkCk65epOJ+DsO/sz5xpBY8omkg0FDAvYgRF0C1IqP/Ho/hlo6xyvZp1yTZstCxi2ZR5JEC0nXRDynXfX3apKc5wk41BFxtHshTeM", 31755648),
               S.d("6nf0Fqspzlo=", 797792301),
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
         S.d("tJkB2LlbDmVa7/tM6QrNeSQpsuI2uprD", 1934395827),
         S.d("R/OJ3QtBs40TROI4/MtTP4pffQ4kj8rmclyxu7P6MVBtclfqQ9RwM2tEWjD59GSBpOuf3UIHegLSYw==", 1325239823),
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
      var155.bind = new Setting.Bind(S.d("S0ZgI8jK3Rj8NrendPP91TZhgnYUljAW", -852388539), var3.bedDefender());
      Tab.Section var156 = var155.section(null, true);
      var156.settings.add(new Setting.Mode(var154.styleProp(), null));
      var156.settings.add(new Setting.Mode(var154.modeProp(), null));
      Setting.BoolGetter var157 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("djiC8l/3pxo/7A==", -1118655692).equals(var154.modeProp().getString());
         }
      };
      var156.settings.add(new Setting.Slider(var154.swapSpeedProp(), null).unit(S.d("MQ8=", 677603145)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.aimSpeedProp(), null).unit(S.d("L1A=", 874805655)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.sneakSpeedProp(), null).unit(S.d("+h4=", -1520537861)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.fovProp(), null).unit(S.d("6PU=", 1342520810)).shownWhen(var157));
      var156.settings.add(new Setting.Slider(var154.blatantDelayProp(), null).unit(S.d("6xjnAg==", -806625819)).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("SZRG55FUZYE4AZHnzGE=", -2059743259).equals(var154.modeProp().getString());
         }
      }));
      final Recovered_1y var158 = var0.getReplayRat();
      Tab.Module var159 = var116.module(
         S.d("jpCpMZV5quTzVVmPlyrLDUywVS8=", 979279208),
         S.d(
            "9SV4crxGqbBvP9mKGzM8kKGCQWVw0KkhQuTp+1zgknrqzkIsjQLFAg57lJDDIVX2g3Dfab03oD0sR4SfYv06BdrnNSebdKpQs1sYMql2V1MXCYtmCvOyM1FlWNe/TtQdFe93LsB5TD//Mw3gwLbU+0CwDZzC3/VQp2hKPA==",
            952556478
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
      var159.bind = new Setting.Bind(S.d("UA4Nlvmr5llCUfqzzWWLz60rlT0=", 1699851494), var3.replayRat());
      Tab.Section var160 = var159.section(null, true);
      var160.settings.add(new Setting.Slider(var158.repeatsProp(), null));
      var160.settings.add(new Setting.Slider(var158.delayProp(), null).unit(S.d("TVE3vpDk", -1504910831)));
      final Recovered_2u var161 = var0.getBlockIn();
      Tab.Module var162 = var11.module(
         S.d("JiQnNVBzFSjpRM1EzNAajg==", -496863445),
         S.d("zmkdd3Y1zLLhjqN2VV73lXFyWTGZ9J3AALz4ofs4v0/dnbHCLnYWiwxVfRj1LKyMuRMQbgk54gQ97DZn5h9zC4hoUdlpZWWOwwlh7RkpQVx11di+fa2bktuf16nlWYY9rJk=", 1279431595),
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
      var162.bind = new Setting.Bind(S.d("yJWACz38obs/roixBH8L3Q==", -1140135992), var3.blockIn());
      Tab.Section var163 = var162.section(null, true);
      var163.settings.add(new Setting.Slider(var161.speedProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.requireGroundProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.progressBarProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.strongestProp(), null));
      var163.settings.add(Setting.Toggle.of(var161.saveObsidianProp(), null));
      Tab.Module var164 = var11.module(
         S.d("Zo8LfMP8vD6S9HcHJH29DDvAGKM=", -594103267),
         S.d(
            "87wRSToVjWr9x8BkZwuCRw3787k3EVGEBPFFsJQRij4hWyzIpkcxBeqT4IhYy+pHxpbwwvXtIjM92/xLLU4/+Tgc+EHydNQhVnfg+WF6newlyrswt+f3ABRofZRod4LDy1s30NMMyMegyRdNyp0Iag==",
            1519742912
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
      var164.bind = new Setting.Bind(S.d("Vq1OH1ckXw2boa2yLPyX5hkwWlM=", -587162385), var3.autoChest());
      Tab.Section var165 = var164.section(null, true);
      var165.settings.add(new Setting.Slider(var133.speedProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.closeWhenDoneProp(), null));
      var165.settings.add(Setting.Toggle.of(var133.scrollWheelProp(), null));
      var165.settings.add(new Setting.Bind(S.d("WzdCTRMP+wHRjTtCLXJW451rJgRsFib4w0IkUWo3SLEghA4Q", -897239921), var133.depositKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("M3ebbBy9xUvHTw8XZfIrdoo+vJoafLzHyK0Fov8lbDM=", 1676552800), var133.stealKeyProp()));
      var165.settings.add(new Setting.Bind(S.d("NIrKN4eYPejnO5iRz5jozbuJptiFsEZ8AsStNAXLyYwTFCP1FLXi1vxQjLc=", 1414766935), var133.depositAllKeyProp()));
      var165.settings.add(Setting.Toggle.of(var133.allWithShiftProp(), null));
      Tab.Section var166 = var164.section(S.d("13UuJbYZ83StwQ==", -1122652168), false);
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
         S.d("hsFX0BGSUDoDcc0MBVGi000ooxBM4MDEaevT5w==", -1746359495),
         S.d("ktYYS5CTmgONNL+Ai8JLTAnuOmHVxL+Nv8W9OSexlbQOagMXYhy2qKSk0+RsRFNGDtoBN4sR5Lf6nCwJ3X94iyu7Pqam5T3vd8B3uYOQ29VAT+S9", 352101685),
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
      var168.bind = new Setting.Bind(S.d("ha4m0pHm02yzKONTFOdmJaFBFBfA2GXFpPaHMg==", -813279966), var3.voidResources());
      var169.settings.add(Setting.Toggle.of(var167.bedAliveProp(), null));
      var169.settings.add(Setting.Toggle.of(var167.aboveVoidProp(), null));
      final Recovered_2y var170 = var0.getBlockCheck();
      Tab.Module var171 = var116.module(
         S.d("O7510XNDqVUYrip9T+AnXGfX1ZbTHQ==", 1903129875),
         S.d(
            "q+S123hgHZiN87BpMgStL44eloliXEwLr2xqlMFp9pQuvJBWH1o4Cq5czl5zv6dPXPT4AQwnLQwxjSiyXGBwFQscp5iyhadx3CFz8zCowlbqj3fz0NIE/TNYvm10A9FlGK/I4JTRNmvEWsG6TuH3RjAIyQjFOk8I0hwbAC7Lg40MdqkDA24fZmLmDxCgd0eTemXhmfnYaVZ6U3OasJ/DS4IXvzo=",
            -783037287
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
      var171.bind = new Setting.Bind(S.d("74lkALjhQq/u+ogowCGEZWCqRBBrlw==", -1499676858), var3.blockCheck());
      Tab.Section var172 = var171.section(null, true);
      var172.settings.add(new Setting.Text(var170.queueIgnProp(), false, null));
      var172.settings.add(Setting.Toggle.of(var170.redirectProp(), null));
      var172.settings.add(Setting.Toggle.of(var170.debugProp(), null));
      final q var173 = var0.getPartyDodge();
      Tab.Module var174 = var116.module(
         S.d("2ELkRjUbqIxUAAtLYQlpsUpWP+F9bg==", -1086838708),
         S.d("NmMFaC2Kf3r5SOjynRlOZhv0UnHS0UgpnFwt9q8ttFFZjgoF+uOCgbD06C37qT0f/2Dv53wn/aX7BbQ+U0DhoHy0QEsAbAEPayVBjWOX", 118192215),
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
      var174.bind = new Setting.Bind(S.d("arosRVRi8ox/Y9E0vr10EzctPObN/w==", 2140156525), var3.partyDodge());
      Tab.Section var175 = var174.section(null, true);
      var175.settings.add(new Setting.Slider(var173.thresholdProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.twoPartiesProp(), null));
      var175.settings.add(new Setting.Mode(var173.modeProp(), null));
      var175.settings.add(Setting.Toggle.of(var173.emptyLobbyProp(), null));
      var175.settings.add(new Setting.TextList(var173.mapsProp(), null).noun(S.d("H3rSCk7s", 208354828)).unique());
      final Recovered_7 var176 = var0.getRankBegger();
      Tab.Module var177 = var116.module(
         S.d("Rw2O6W4wp4Hw1GPIup79B7yiN8MdQA==", -1223554007),
         S.d("ffCePptT9xderz956tPvMOP9oGOpF04dPfQjtDkyhg16AjvxHiLt5gsUzgZg+L+ae3TvJWhCFMIzSF8eeXttLXAXorGb3gP1iFQMo9eS4oFRGcKD62Q=", -2024867903),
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
      var177.bind = new Setting.Bind(S.d("Py01dCeLRvHEETmo5r9op7ncNlC50A==", -1260802897), var3.rankBegger());
      Tab.Section var178 = var177.section(null, true);
      var178.settings.add(new Setting.Slider(var176.lobbyProp(), null));
      Tab.Section var179 = var177.section(S.d("hwHGKMb1dd5oKo8G", 978847381), false);
      var179.settings.add(Setting.Toggle.of(var176.takeBreaksProp(), null));
      var179.settings.add(new Setting.Mode(var176.breakModeProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakEveryProp(), null));
      var179.settings.add(new Setting.Slider(var176.breakLengthProp(), null));
      Tab.Section var180 = var177.section(S.d("IrQ416F9FuUgOw==", 145462701), true);
      var180.settings.add(Setting.Toggle.of(var176.autoAcceptProp(), null));
      var180.settings.add(new Setting.TextList(var176.thankMessagesProp(), null));
      var180.settings.add(Setting.Toggle.of(var176.begOnGiftsProp(), null));
      var180.settings.add(new Setting.TextList(var176.begMessagesProp(), null));
      Tab.Section var181 = var177.section(S.d("+5Qfyjwff1s=", 1904930720), false);
      var181.settings.add(Setting.Toggle.of(var176.replyMentionsProp(), null));
      var181.settings.add(new Setting.TextList(var176.mentionRepliesProp(), null));
      Tab.Module var182 = switchModule(
         var116,
         S.d("bnCVxKD74Ux5TBjGsQX+bA==", 292118571),
         S.d("M+gSMCdifgFSziDgDNfTAD+lMAMNEtW3HejG8zGwNC0LouEixb6n/31QYRVHA3IO8PvZYfPF1Tcb39VWv5q5XQ==", 432741000),
         Recovered_1i.master(var0.getConfiguration())
      );
      var182.bind = new Setting.Bind(S.d("+mz4Pg+F+Z1uDGE7kE1mUw==", 390877218), var3.bedWars());
      var182.stacked = true;

      for (Mod var184 : Mods.all()) {
         if (var184.isPart()) {
            addPart(var182, var184);
         }
      }

      final Recovered_46 var218 = var0.getGenTimers();
      Tab.Section var219 = var182.section(S.d("RnMHUD1Lchx4tUvdpCEUAO/Q82d9Bvg0e0gPNTSqQ8g=", 1787431219), false);
      var219.settings.add(Setting.Toggle.of(S.d("usja7gzKQ5ugzKp9Jl8=", 1048296017), var218.enabledProp(), null));
      var219.settings.add(new Setting.Mode(var218.displayProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showGameTimeProp(), null));
      var219.settings.add(Setting.Toggle.of(var218.showByItemsProp(), null));
      var219.settings
         .add(
            new Setting.Button(
                  S.d("/j3S8enRbhAm6bhcNMlmyjvLQpDxnbDh", -475143834),
                  S.d("LEcq4ZJ+mBwFSLUNI2ob+k4DAsCXYe9zAwlVi+vhjZRWozeT3T/0mYvvgIdUjCPr", -2006776043),
                  S.d("xAMUiUrxA0s=", -792965233),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.m_20213497();
                        var1.m_52715402(new HudEditor(var1.f_70816363, var218, S.d("0oziWnktI/MhTs6X5MLdlDdQND0pbSLOAyyvm1retvE=", 115492021)));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return S.d("+KrUmTCL", 530707254).equals(var218.displayProp().getString());
                  }
               })
         );
      final Recovered_2p var185 = var0.getResourceTracker();
      Tab.Section var186 = var182.section(S.d("WtOWeLeCHIfBkK3rpXQOttR8G9ipwGEgWUEaw9Fipaw=", -1012838836), false);
      var186.settings.add(Setting.Toggle.of(S.d("6WfISdsO6b3VpBFgkVk=", -1058455022), var185.enabledProp(), null));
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
                  S.d("RUa5CvuD0RS7M2E3h4NuigjswNfIQqQi", -506250351),
                  S.d("4XihyLwWLgKplk+a/z7XAqNz11jxtNIpNNSQTgS+EUmjGolJR1mFzPDwV+HS3LDB2hWW9qf4dQ6vSJPa8AaSNlRkcJakSBrzDpD/gV079Iyioi+r2VA=", -563163450),
                  S.d("xcWN7Eefv20=", 2123886418),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.m_20213497();
                        var1.m_52715402(new NametagEditor(var1.f_70816363));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var185.showCarriedProp().getBoolean() && S.d("lPlNz0xg7Oirog==", 1859232826).equals(var185.nametagPosProp().getString());
                  }
               })
         );
      final Recovered_1e var187 = var0.getTeamUpgrades();
      Tab.Section var188 = var182.section(S.d("SWBMZ8Is+s79i4sRxUvUAmqGLJkd+iXsqFI=", -51556205), false);
      var188.settings.add(Setting.Toggle.of(S.d("xIEzwHeYJ2rDQoJSwV8=", 478689423), var187.enabledProp(), null));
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
                  S.d("v6KsJPPXT+i1BgaSYbkJp75+sSnT+ylV", -1447329467),
                  S.d("I2NJde442dxJJSuXSZ6JkgC9Uq7bNvfhUeiFtgHJ1+nLl8kGxzpVa8gBU1OPj6yZSP1IYeKR3WbbB8bjBW5xGHMQtqMMt8fkW/opgBHKMHAXYT/rY2Q=", -1142252482),
                  S.d("UMVE5Xtxplg=", -1277193193),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1 = Minecraft.m_20213497();
                        var1.m_52715402(new NametagEditor(var1.f_70816363));
                     }
                  }
               )
               .shownWhen(new Setting.BoolGetter() {
                  @Override
                  public boolean get() {
                     return var187.inNametagsProp().getBoolean() && S.d("QNtsCbPtdJIFxA==", -925224404).equals(var187.nametagPosProp().getString());
                  }
               })
         );
      var188.settings
         .add(
            new Setting.Button(
               S.d("tICidjk6CkjI7zStSJQffgP4EJXEj2zr", 1690335916),
               S.d("aCnE2XSAJyrbyr0a3d7AWAeWGZdT8XqDwPaeCeJcniDYQXx/lJfPCyV9yPHb1CjC", 1975529342),
               S.d("4CyTAXcGIFc=", 2070679643),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new HudEditor(var1.f_70816363, var187, S.d("Hl5+ZQ9IlVs9Im9PGB9o+Vn8mQxtQxrv4L4=", -1244050858)));
                  }
               }
            )
         );
      final v var189 = var0.getLunarSpoofer();
      Tab.Module var190 = var116.module(
         S.d("of6YN0Eh3IP9cSG6kkBILPUC2coYtIkNdrk=", 1952000314),
         S.d("jVhKx5KzTL0TuAvH0dZzVhyxTPshyi10hjA2fBzol7V3sPgy1RiZ9nzPwX08T/+niuDNQQ/ZdfnhTfCWMK8PeW5j", 1501257500),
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
         S.d("dlwEc/XDZlBPU2X/eICOIvA+K8boKo1e/fA=", 544286150), var3.extraKey(S.d("tRHwzfsPdegtn98Ms4hfQ2yjqaf1VhTdQRM=", -393671295))
      );
      Tab.Section var191 = var190.section(null, true);
      var191.settings.add(Setting.Toggle.of(var189.showLunarPlayersProp(), null));
      order(
         var116,
         S.d("fI6TnomWLEReg9Q4Rjs=", 191775880),
         S.d("vFfwtgcSnc/SccPjLk4eQOUH", 1956531678),
         S.d("IrdMbWW68HnHlhptdF2q4koP", -565779329),
         S.d("s2gwiai3jpv/6g==", -391335066),
         S.d("a6ljDA8KTDlDXYr4gN/xPg==", -1521690304),
         S.d("QPkFskw89rR1vrDCfreZKM01ZAuCF9qgz5i1gA==", 755356465),
         S.d("CfbFCMdLqZiTkybu2ndX1YZ0hCB7gw==", 659828345),
         S.d("H4wWl0hDYWgkOZhuxAlyMgkgOdv3sQ==", -624789459),
         S.d("6E3wCkF/ZVUv8hlg6matTVS0yXo=", -1655150501),
         S.d("GIU+Qm2OvUd0aRAW", -569746362),
         S.d("Ib9kuOokXxzEpYDR8DqswcTWieJk/i08WEIC7w==", -1706813035),
         S.d("g+EkwsVZAVb75P7gDOwX+t2Dlgo=", 260478531),
         S.d("VY1wt5RXDbptysRDWRB4zdWZe9YA+A==", 310721483),
         S.d("OsrEomm0h7EN5NZSdsfPUIzG7jR2Vddq5yw=", -2075686090)
      );
      var1.add(var116);
      order(
         var11,
         S.d("WkAfC6/l8qr2SH0uZ9zO89D/", 1872102827),
         S.d("bTuKrRzxfBMVCMx5lzcOUrjM", 202310507),
         S.d("xWXhJ45N5ROOVLRqUQEfpA==", 1746244103),
         S.d("EL+HmRhOH2aIJHuXkJ06asxo600=", 418403893),
         S.d("krLpzyGKBQUKzruy+zTfbZZ/MIKj9Dpk", -865624659),
         S.d("f6IvRmGL0ELa4/a3k2s67lCaAupoWg==", -1945877226),
         S.d("YS+I1taipqEWCS5tIxSuseg+SgJ/6JP7K+HfyAp/o8GUUw==", -604013113),
         S.d("JW0UtzTimxSPSmYRiNl1I+wG7ZM=", 1659463176),
         S.d("FaSS6rRGXdlMvqA1", 645613324)
      );
      final Recovered_1b var192 = var0.getCosmetics();
      Tab var193 = new Tab(S.d("dMPz+ie3FrF8yuWOhEOl6a/k", 1218622967));
      Tab.Module var194 = switchModule(
         var193,
         S.d("xHJio7CiXfI=", -479560180),
         S.d("6XLwW7Y6ysCAHOon5BwRYBJI1IiwgflGtI63fFjuojGpdZv+fN6jmuZ3s3aSnQZR+B5DVfmgefj9/i0rFOHI1CFMcK/jOlDw4PsX2LPF1Dk=", -897161292),
         var192.haloProp()
      );
      var194.bind = new Setting.Bind(S.d("6F2CD/MUamk=", -315907238), var3.extraKey(S.d("AQEJJG0tfdU=", 1779568855)));
      var194.section(null, true).settings.add(new Setting.Cards(var192.haloColourProp(), null).art(colourArt(S.d("SxB8BDyDr9M=", -417328541))));
      Tab.Module var195 = switchModule(
         var193,
         S.d("/s0g5WX70jCmHPG412Zjnq50VXLHJA==", 1633568119),
         S.d("9Wl9u16uRZ2frIPWQbNWEqqRmtNYd0+A3v2D3xDNGuJcv0j5HrpHViCubMDep53ngOcAaxEOYfxlb+29IqcaMnMr849/BvSefarqpa8DujTNjeof4K6bJQ==", -1562179536),
         var192.wingsProp()
      );
      var195.bind = new Setting.Bind(S.d("O2n48xKytH/WV9Be2xpkgrBDSOWRxw==", -215329627), var3.extraKey(S.d("2aMf80DaOYUeY7SElYoFFIZbebifxA==", -1514483863)));
      Tab.Section var196 = var195.section(null, true);
      var196.settings.add(new Setting.Cards(var192.wingColourProp(), null).art(colourArt(S.d("Q6i+C21iMGY=", 1584757499))));
      var196.settings.add(Setting.Toggle.of(var192.flapProp(), null));
      Tab.Module var197 = switchModule(
         var193,
         S.d("UxCKS8PmjgyrsYd3cVZNLg==", 2058883409),
         S.d("Wy8k3PEH35T/xsQ6prw0laMf0/dNFBWeSjSR5heWCTAsjvP3LC+N70YcgCQbYh/DbF8Jc5GSFzx+PlnlFa5GiqLGGUUeMB7yGEXNdYDS53XEGg==", 2040157649),
         var192.earsProp()
      );
      var197.bind = new Setting.Bind(S.d("h+CBHW43X2lajErW/zVbSA==", 336836497), var3.extraKey(S.d("oGB4dN9Js+aZZNAuiK5tMA==", -1220740919)));
      var197.section(null, true).settings.add(new Setting.Cards(var192.earColourProp(), null).art(colourArt(S.d("Fq4EyyPF", -1002524401))));
      Tab.Module var198 = switchModule(
         var193,
         S.d("GT+PpFXa", -1227517735),
         S.d("u9suMz7cla5PHOnlG49mjEab84vj98e8lTsjTLDNNrBAEqe1MGCjQ8s8tL4V5A7T7c7Qe0bHupMmA3VOCIXlmFJPTnlJxgvgJowki4vjkvo=", 908450852),
         var192.petProp()
      );
      var198.bind = new Setting.Bind(S.d("NC4BQf5J", -489207045), var3.extraKey(S.d("zHbGZmNF", -156278035)));
      Tab.Section var199 = var198.section(null, true);
      Setting.BoolGetter var200 = new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("JC2l4CTbAhxjGw==", 2005179332).equals(var192.petTypeProp().getString());
         }
      };
      var199.settings.add(new Setting.PetCards(var192));
      var199.settings.add(new Setting.Mode(var192.bunnyEarsProp(), null).shownWhen(var200));
      var199.settings.add(new Setting.Mode(var192.shoulderProp(), null));
      var199.settings.add(new Setting.Slider(var192.followDistanceProp(), null).shownWhen(new Setting.BoolGetter() {
         @Override
         public boolean get() {
            return S.d("gAXBoFUbYlcGKFip", -1556028676).equals(var192.shoulderProp().getString());
         }
      }));
      Tab.Module var201 = switchModule(
         var193,
         S.d("SzfrD6ZperM=", 1718882851),
         S.d(
            "PAjA9PPgJW5VfKFXmdJldlngC2QE1ryLfDLm4laQrInLujZwO1XwZwXXx0QDW4ea19rZM0MD7uQt3STwSrweClxp2tFy3GTnfFb5MbWgAe25DkQMlhhQF0GDeQU33UwAcMNxjb4gtuM/cNZnn27IXyzpyXAJiZwq9ivBn8mZIU/E76ehge9tC+35w6PKERQ9w3lNCAWyxUfUj/zUDy6ToA==",
            -2019784055
         ),
         var192.capeProp()
      );
      var201.bind = new Setting.Bind(S.d("PcbpBj6sLXc=", -839059659), var3.extraKey(S.d("QfkcdRHb0KA=", -360946555)));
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
         S.d("uzENWs+trlSW2S1NCBSb0D26WglMV3aYIxxi6ous", 101222157),
         var0.getServerRotation().enabledProp().comment,
         var0.getServerRotation().enabledProp()
      );
      var203.bind = new Setting.Bind(
         S.d("4pZHo9wlqsInMwg23i/3kIk6dx/zOvp5f03QSXBG", 331385286), var3.extraKey(S.d("47PiZGo8t3WCe4NyxOMA0iBFNf9BF2S+PWlXNlYe", 1576289750))
      );
      Tab.Module var204 = var4.module(
         S.d("HsFdg0f7JeDBaGnZYCO0VL67IwXaug==", -813229909),
         S.d(
            "+d0v2wwSOFbSe1iHMnsJRA8xQur2/w/88+Y9rEHctYLnRX43UbPAuzq+XBg+Py7HSdlEdA06wLp+4MLeSS4rWYsDhnYFRVZWVfAkNjH8M/nionUhMRPA2zsALgn7JhE3dm25/lomLvKjaN2mFY0i6b5zA7a/IyAToz6jZfelnP7o2HYU64hOY6+Pi8fANzbpV37joGOyOhBdRUvtCp+eCnHUVtQg71VTtaDSMNSKeLE=",
            1042140226
         ),
         null,
         null
      );
      Tab.Section var205 = var204.section(null, true);
      var205.settings
         .add(
            new Setting.Button(
               S.d("XnT9EmT4IkzmLwysc/29UBBb", 79506502),
               S.d("WHzfa/Pzv8WAHUeWO3ODxIiHhQbKu3ThkfugGh3O", -677385623),
               S.d("ui/ZA0oV4ZI=", 480639187),
               new Runnable() {
                  @Override
                  public void run() {
                     Minecraft var1 = Minecraft.m_20213497();
                     var1.m_52715402(new ChatScreen(var1.f_70816363));
                  }
               }
            )
         );
      var205.settings.add(new Setting.Mode(ChatSettings.get().popupsProp(), null));
      var4.modules.addAll(configModules());
      if (Uninject.available()) {
         Tab.Module var206 = var4.module(
            S.d("gtQRnvUP2Qzoc84hF4sZfA==", 1968082255),
            S.d(
               "89HfRxfT8cjpY+JKs+SBe9McG96TtDsgzCLxS/XDsccUr13EXHrAcv0dD03Kos5Lyc688SfA5JdcE+hB8Lvtevm1y1jilMP1bWe0fyNsl3br/4w7f68c+/08Q+LggbvylvJyv/72uxOpAKGLXdTJZanbdCODcuug2SsB7oT+OHR8XZeIgNlL2O4lJ1mM2Wuu+JQGVqy2RHJmkOEwiKDfIENdhj7hO++s4HRrUvaWfO2Mk+ibig/OcDOQI7JkOw==",
               -226608676
            ),
            null,
            null
         );
         var206.section(null, true)
            .settings
            .add(
               new Setting.Button(
                  S.d("D2NDqFjGTlVrA6T76aBLHw==", 132857697),
                  S.d(
                     "Q+OoHST9L4TLoMo0QomrUwvx1BZK10ngeNROK5IbC5ZpAjwYTe5AMoCksbNjBoiKnzyU/xMDU+KzHuC50BffMNqGVYcCfuFjKhQ46iw2qloLSywud6Le7fB4/IIsoA8xFttV3/p+OtbrZA5KycWcVkAZXD5hAip29F5k6UBlQKoUZoYbEPNXc0ouY6P0WiCI/gmLRmpddHFdXxqav6Lk64h1DkbYLnj9zkB0QEfEllaNAXFhY6sJgT60AT8tLaknG09lTm7Ek1rMmwzW44s8nGzM2IU0PTo9b1FP4LOK5+4FAYimtfR0f24EJrLy89lIUdUYyeV0dVJobLo1mB0TIbUdqe+1/bYHwZtOt/XazbezavK/ksdaWFcw1FBFFYQFfov3AJ4dTyk060wacCf+VNf06gCo/gXjNtY=",
                     625850543
                  ),
                  S.d("SV0aJCukPRm0dsS2H5TkMw==", -1837184651),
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
            if (var209.getter != null && !var209.config && !S.d("fl1zTBwh5SLMETIN", -1913391609).equals(var207.title)) {
               var209.listed = var95.shownProp(var209.name);
            }
         }
      }

      regroup(var1, var6);
      favoritesTab = new Tab(S.d("1suS7R0Kn5KWeZFgyB4Q5qDm", 202508549));
      favoritesTab.aggregate = true;
      byte var221 = -1;

      for (byte var222 = 0; var222 < var1.size(); var222 += 1) {
         if (S.d("yCHYhfanPFdpm0JOP+A=", 708214812).equals(((Tab)var1.get(var222)).title)) {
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
            if (S.d("dmZplQDhDoY=", -1830222262).equals(var0) && S.d("UC2EKGOquosuOrhdi5Y=", 954546936).equals(var1)) {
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
            C_22168528 var7 = var0.capeCardTexture(var0.capeUrl(var1));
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

               if (S.d("VEWhPOuewSBP3yse", -1687662144).equals(((Tab)var0.get(var6)).title)) {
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
               var11.section(S.d("QGrY1bO/v4lDdKhdNuPEuw==", -291846537), true)
                  .settings
                  .add(
                     new Setting.Button(
                        S.d("9Rlu+wBA95bEMZDKS37q7dymGjF1gjjI", 766309289),
                        S.d("RSqaF5TZ9hBDVfaUAWvOVExqpvl7X3ow3OI1H9kDIuAYJxxZOde7t6jF0ggvpwMUf/rEGVMmvKXwEYlluQg=", -1275044034),
                        S.d("fjdcAxQotyA=", 1445499992),
                        new Runnable() {
                           @Override
                           public void run() {
                              Minecraft var1x = Minecraft.m_20213497();
                              var1x.m_52715402(new HudEditor(var1x.f_70816363, var12, var3.name));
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
      var3.settings.add(Setting.Toggle.of(S.d("FTxxdkYZ6iNAQV5/5fg=", 167263696), var1.enabledProp(), null));

      for (Mod.Option var5 : var1.options()) {
         Tab.Section var6 = (Tab.Section)var2.get(var5.card);
         if (var6 == null) {
            if (var2.isEmpty()) {
               var6 = var3;
            } else {
               var6 = var0.section(var1.name + S.d("NLMazCIW", -11845346) + var5.card, false);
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
                  S.d("9xU2zTm2n2JhRLITWJp6eC27YqJtBF8p", 1365795049),
                  S.d("srZ8L/h9QKQjx1S0GLQ6CJ8HRW06nHdpYKnrmWpLPkw=", -1601222378),
                  S.d("/ulB7voW2Fs=", -6844755),
                  new Runnable() {
                     @Override
                     public void run() {
                        Minecraft var1x = Minecraft.m_20213497();
                        var1x.m_52715402(new HudEditor(var1x.f_70816363, var7, var1.name));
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

         Minecraft.m_20213497().m_52715402(create());
      }
   }

   static void rebuildForTest() {
      rebuildConfigsTab();
   }

   private static void configResult(String var0, String var1, boolean var2) {
      Conditions.message(S.d("H4RQCsy3USTZt8xM+y8=", 99965291), var1 == null ? S.d("veSP0Q==", -1882071230) + var0 : S.d("kbHm3Q==", -472722598) + var1);
      if (var1 == null && var2) {
         rebuildConfigsTab();
      }
   }

   private static List<Tab.Module> configModules() {
      Profiles var0 = Snowy.instance.getProfiles();
      Tab var1 = new Tab(S.d("sFbLCQX630QaJoY33fI=", 1949018855));
      Tab.Module var2 = var1.module(
         S.d("xthrC0giSMN89E2/PXQ=", -109366596),
         S.d(
            "6aPXXFtYzPKof76EIkEoOEkPCVvciPYRvPil+VAfT5PcbgdrycxP772gCUI3aH2XdIzlQaY6e4cc3VkGbtg1kuSLNpLJewAvuF78aGUBhWA/wTnNWAsoPu2jSO7yQZG95J56FRI7M3OzlGes",
            989724326
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(S.d("DJhpIqd1Ps66sWqT2AY=", 273181979), true);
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
         S.d("enoi0bZOKxAos/bGBHo=", 1142788886),
         S.d("YxcwRYyMP7lZVxnxJwWjzclXlEFGpA==", 1814873242)
            + var0.list().size()
            + S.d("0MBZ8mlnrgPCXpaI0oI+amFjJFFfQcl5ySrczLcs9FiqqnNu/Y2zQJUor6IOUv+hxXWEXc7K", -905612599)
      );
   }

   private static void openConfigFolder() {
      File var0 = Snowy.instance.getProfiles().dir();
      var0.mkdirs();

      try {
         Desktop.getDesktop().open(var0);
      } catch (Exception var2) {
         Conditions.message(S.d("Lby35qhQO64/4XiWM3I=", 1611362110), S.d("dthrhfPcSoVPhXeTjbC9HLxdG6ySvYXfYUBmn1/tzH+scg==", 892443223) + var0);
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
            if (S.d("199tfVsL688siPxsPnQ=", 1506409052).equals(var1.title)) {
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
      Tab var1 = new Tab(S.d("0lsR9BYsSlygtWjq7gc=", -364449246));
      Tab.Module var2 = var1.module(
         S.d("9vtH8+GV/NNaLyrkqItwwIV10KSmewHOtvQaIw==", -765441237),
         S.d(
            "2NmWLaL0l5MzziSn1FcLt1d24LmYYjSR+PuZuXKqEht/PtIqxkSpaUm5StLptZOqwLgiXW4T6WmtpEbz6wf27fGcL+qcF3S8RcX2VkAqB40gKnOUGKtDbOUEYRqYb+c0z3X3qsaoIZ48eouv8pBRnQ==",
            -665410993
         ),
         null,
         null
      );
      Tab.Section var3 = var2.section(null, true);
      var3.settings
         .add(
            new Setting.Button(
               S.d("QwQ1o5ot0ecrwkbl5tDAxmwgXxnVXLA6thTFbw==", 1213913308),
               S.d("xVHszyTqMK5x8FJWLRUzOMecOymk9tJSndawobbIsR5Tbl3cEcfCcpZyQEiauU9Fic0eQn6N", -2025915514),
               S.d("mmSjlaNkbgmzzeNB", -917173858),
               new Runnable() {
                  @Override
                  public void run() {
                     int[] var1x = var0.reload();
                     ClickGui.rebuildScriptsTab();
                     Conditions.message(
                        S.d("pQsVD9Mnci+x5hyXKUg=", -62577297),
                        S.d("jIWz/w==", 392413610)
                           + var1x[0]
                           + S.d("21MwXC+CcJLq0u53a9I=", -883512142)
                           + (
                              var1x[1] > 0
                                 ? S.d("5hpxEYivg8U=", -375384953)
                                    + var1x[1]
                                    + S.d("7p2oyZAdqWm/kH9rZAbVEX6c6go0/uTq1oHOFj2s4z3m1lVsMWEnPdGcGAwYJPYF", 446357280)
                                 : ""
                           )
                     );
                     Minecraft.m_20213497().m_52715402(ClickGui.create());
                  }
               }
            )
         );
      var3.settings
         .add(
            new Setting.Button(
               S.d("7uOTiHdAugjiL6L9LSZ6V5RCy6hbeDu6qvGpLg==", -1671523472),
               S.d("xixRfFmNRPP8s8GVRMsoo3Y5/Sh8AbE6lm/C7FHJ5xTuMV3yfo3/ghdf5HiNYw+FSm6UdOeYBDp7F0nEyYyHBU6AIlp8Iehh", -747123858),
               S.d("Ueoo8eL+xaw=", -1771843053),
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
            var6.append(var6.length() == 0 ? "" : S.d("OUc=", 1760191162)).append(var8);
         }

         if (var5.isBroken()) {
            var6.insert(
               0,
               S.d("inDjAotwmykVBJ7eFTQ=", -930114182)
                  + (var5.getError() == null ? S.d("WeQEe4fJAtLBVRDJu1mm2g==", 1721060366) : var5.getError())
                  + S.d("q+JhL5HMZnoysf/HV/LE3M0/ASjXtx9nxLaGt5l6/lU+vodOXFHnsRGSSAOT3B+7", -1972710577)
            );
         }

         Tab.Module var11 = var1.module(
            var5.name, var6.length() == 0 ? S.d("dvyPHqUg5eB4PNJbtlvH1dV5", -1741831325) : var6.toString(), new Setting.BoolGetter() {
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
                     var12.settings.add(new Setting.Bind(var5.name + S.d("qIE=", 384945221) + var10.name, var10.prop));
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
         S.d("qYGOmvTxHXC7LwecDtj63A==", -999990568),
         new String[]{
            S.d(
               "g+6QJa4HYZKuQYRBAftFbeBsvsHI5AuZNnJR/0xIYrdZj/KcyxidGeYrZ9H90QgXcPLprQ4vEQrkXSKKECkGEdvGlW6otfwnk5yGeaDUcvWtEr7z0xLYjVOYCoMQfDh0tWSBYbQLJgXstG+kiDrDEC2rPG4=",
               1074432912
            ),
            S.d(
               "0dIk9GTqTsdzNSHrDED6Rs+AnzzVYDPKkTYZV7oIfwrPMtzHT9PIQgD9scSJkzstIv5ukmE+BcvjXIXUjkFHYTVOXqsL7Vga5odzifCiDIgCN5QUkY62LJ2aMohKiSODiYoyWNTqbdVDyk0omkn09SxKkG7MQp1+I7LQmGFUr9C2Skd3RMZD8HHoMyJqPKRVxG6y3GMs",
               -1302473780
            )
         }
      );
      var2.put(
         S.d("wMSbzJ45f5jYP22DENTfa7V0", 1513462972),
         new String[]{
            S.d("8iYce+DEIkXvPGGr+NBubH1pWZyeJxJzzn2Ln6M2o1upfq+DS7Pbgb/GkiQ9Qd7w+TNpFxdsVllnbOefRMgn+r2tizs8HqDSfbgz98SWbaAp0LlSHAqqjqpzX7w8Wg==", -1550550852),
            S.d("5HwcLkwfqwGYF3Fhmz9QOjcT7TWtzrsVSSM1BQDoz2klNQ/yYdt8Sc6MeDuM/X/h6fL4gfLp94qvvg==", -1180750691),
            S.d("MO79QMRRvxp5IMjE88UUNgyBGY0vWBymmvZsDG1ugYUr5Ct2SNM=", -977775794)
         }
      );
      var2.put(
         S.d("QyujRc3IIiKdv7Iv4CACiQZviAc=", -1370833364),
         new String[]{
            S.d(
               "NOtX2CerpvduDMyHjNLsCsXaFxaC13POyuoDb62SoWnP7mphaxlgk+Zbdo8VIm0x2EmmdvwQcmNUg99OFV6I1dQtGJrcd7lzkj38oGllDPFEdJAR9VC6yRETqYCavPYmnZg=",
               -78702223
            ),
            S.d(
               "T5hjx+zzvxOfy7nrbbaC2f3j+SwIDoOrNbcLaOxdoMPlFUwe6bag3fWHxyOcRxqmagOkuCAvH2PGeUuJyALGfM8T0I3DDGvdaKKvrYSS7Be5uKM3WtZPISkveDy3ubzeaiCOaZBwbZu6uMWDyycwp2d0O5O8DdLtszg=",
               1028475541
            )
         }
      );
      var2.put(
         S.d("uw46WUeOjB/mi4XsPTspFhLZ+Xs=", 2015976827),
         new String[]{
            S.d(
               "3CUdgodJZCVB+ChgjQ2grpfZmSZThw/mVN2LV7wq89gkLRoAsMOY5orXuTndD14GeqBUdfF4IYrr6otpb7PX/lrf3OJ9AA/VTLBruvVhmt/8ZMvwsLt4CgJg4gKbSpXSWGxncVnnPgrDEupsjF6F857k/6SHV+uVdBe7ceg4+FQjtWbeqsqppKXbEFVJ52tHQoO3D7txgUe7yyVLs/9RhP8sBIvvmx6CUOjO5x+YpdjrcOhiVidYDcR74JzHooSF61MFuqV7MUXuQgLcvaelrrQPhprDmRgPrMj5HA==",
               1434491838
            ),
            S.d("4WP69KWSKQ7J7PUTvd8i/Ful97KQkIkGVpKSFtHpMPvrncEoBvMG87R6MCOQ0FIwMedryg==", -1621638999)
         }
      );
      var2.put(
         S.d("JCa92oFfUGqU7jz16Jnnjg==", -1399258353),
         new String[]{
            S.d(
               "+QyI7Er1h4F22YjVH5lrkED4rNvP/v2doIgVUZR8TQBMb4LWydp07zqdRCcPs5NogmDNxYqjqpdvIjzSvV28foBHqFEYydtBzGGQyrZGrAA22HDusQbAwsP1xyuThsd+uSkyB4mBbpoeBvBJGp52eOlGkB1E3L8oab+o/8aPG7eXVA==",
               1828809843
            ),
            S.d("5yjh4PfOhQ1XaX/0YH3Ugtvf9p2KVyMgLujd9Q5trY4VNMkHayH2atQvWkhcERwjmx0=", -1970484670)
         }
      );
      var2.put(
         S.d("/h8r4NQa3lMu3OAenYL+qHFy4KuRtMhX", 54869639),
         new String[]{
            S.d(
               "6jLGY8uvRax51xGbxurdaEaIitfP9WaxAtTqh05JBa3n7kY8pMdwKR+mUWVaNSg+Bh5PNqqVHYUIPGjnczHYvfljEbgeKRZBjGPugJczk+V9LhLr3MEe4Lwz2dW0PWWybCZ1WF1YHceqQiYq+RzlS8m6r2O3p7AD8IFOInVwBkaPbZQqblhxqX2DKseYt6v2QSHchE6EagVJwQkz",
               -484052350
            )
         }
      );
      var2.put(
         S.d("nqA2FbFy8X3DdV1l", 56142965),
         new String[]{
            S.d(
               "+QpWsi/gHFWWZumYEWaaWdwtFs/2rtMrzm9HkPxxex/rm0D0X3OHudpEsKYspaYx7rLaFxuHlh74FWcVs4El9bslHxLFBZPr1/omgHUpRW/HjHTO6/3xyrn7LXH7swtlczuCCIq2OU7VzO7GE+tPzGd8",
               844928557
            ),
            S.d("AoQu+6jEN1rd3GEtrNjtM/t4O8ZTNXkoSn/ert61Uvo7mDuf+R9ZXBHYO98yBsrYiL5qAHonQN0XxrGI7BSTMb9tmVpPypPfR7/qzi4f7jkRNn0sFEZ66kX3Y5o=", -1711030451),
            S.d("V7ecJCw/KC4q/CoF/zd7ReHprzlic8n5LzaY9Qh1t1VdVg==", -424240153)
         }
      );
      var2.put(
         S.d("h+2vnj37gsNmcGz8b5yOuw==", 1799352),
         new String[]{
            S.d(
               "rhlDVwy2SLaFYoI478BPR7EDh7nZ5n9Zgtb0RkU5RCaW8b0+E8+VTncrJ1Y73+QStar0g978e8dyj4OEAxzoKc8OgLJmUQU09DM2xwQnk5hE1+q/I5frH1EQ+hWa+U2Kg9y1OZIGpp5W01uB5hjGI7e/7jTwRLdqFy2VnNSrO3A=",
               -1285362203
            ),
            S.d(
               "lompdv0mrOFPJZRxL5KBYQnxA3Lpo7R5stvDmjsFYqLFH7iKIVb9c62IOQ/jZuv565+JPT0nEK3SxQIptVy3BVodKatc6sLaULIEj5D75hpTxt8QHm7tE4o+GJkXLfQgn85pYr3L6s+rrTM+J86load1cVGh/FjPW4EtXyV/MzPX90V56+z6FrVc1vQF2OBKTXk=",
               1898619482
            ),
            S.d("tfKlGO85dxvgOKOBz1qOFv8XVFIACD1gmkpalDY1fVi2ZsyXs6NvI9AotiqcfuU/9nSjYEpCZ6mSmpmvHMPoSzy2FkFAWQV01req2Q==", -355981668),
            S.d("KyKiTa5PCSlADx7LdjEZc6cAW9unS3gOpF8iDvlUzeYYFeDEDeZYR34Jl/8=", -903546500)
         }
      );
      var2.put(
         S.d("lcleYBcjWkXXuoRX+wRbwgij", 191114299),
         new String[]{
            S.d(
               "BQi/XcCQ4L08cpKcHm40tjGeCKb9dqPAqQj3Ztwj5AhqE0nbfB7LnJTq1s9Kprhhn+6Ar9qN0lj/uzFKbBxi4JP8/QlT+AJs1lHYBdbrX7IBfrIVubbU36hUqDMbyDTGGOBEY/h0SMy28fC1IWi20zFB6lOy8yBOSeM9e29tKE4cF6TveDbcC7MEknRH2Htw0yjj4ecv6Qc21++CMy/Ze61cNRssOPPikLZwe73JXlIpvpUs0toYvQ==",
               -1167831982
            )
         }
      );
      var2.put(
         S.d("YSIG6DEBTx62hqY/ZR7USQu4KW68Xg==", -124676469),
         new String[]{
            S.d("A49AffUFpbSQtpMA61xIApXNbaObj5H/oR0FLEwcU6Xx3NPilmdOs25sM14AAMb2O8N47Et5YSgxzbDeiG6wiX4e788qcz4gO/Fx4HhC0DwHzTaUPe/TsiQr", 931826523),
            S.d(
               "1CwtLqyvMnmIQGNQFOpPCXqF1XyQ/5HOTDl2Mn1nroPSchL6IsZwmZXLvT7m83ghSDuTTY5VVnohWbGRZtt98emMcGM4DvFHu/8+UqFyrtLVm8V6vNhwtcAjaPFbsrDEugwtaA==",
               215320376
            )
         }
      );
      var2.put(
         S.d("YFFFHezuywT0YZy4PMyr9zfLfEv3QK4jFhA=", -1086035810),
         new String[]{
            S.d(
               "tq1BOeikIOb7lv5PQPkCDKeOhZP67B2Uom+8ILK4v0LA2I8bWunrZcMchYIZTWSoxGW0eGSE8CB4QGuu5uYILSN4tQQIOCOZv5XkBh/FDUgbL81hs0FexAa/5zWgOztjydRy3u+r+vO5OWa/umwiGQ==",
               788259467
            ),
            S.d(
               "MSyvKr0G57kUBIUDmiJ8ghp6U97AYhfLKYR8llOi08QY6SbPieFUtWYk0r3AhV4mzWr71AdpLzj6rOBqt9moWVYBiXcqb8qR4CCYclBVFjQwznAainhJX+7VcOwxN0V7b0SzvY1W7uqfqXGow1lETX2Y9xHgK7W3nzpij1WBvKHI2Anj",
               176879588
            ),
            S.d(
               "y95vl0qKWMK0SKUTO3QZQsUOyPGV/zyg5zOX0DPQ+/Gbmm8P8NYP+Y4PE9EFmkQv4pLYiPPU0kKpTkPJyA75Qgzo27eUrVs8sYBURqt8gNIyQQ5ZIPncZo9HAgHXv6qPZDrLzPpU2h52GMEzcbiYJuUdpfttMW+q",
               33433371
            )
         }
      );
      var2.put(S.d("RzJd+NxoGFelmnNO", -1061401065), new String[]{S.d("lCjVmwjzs71WvH5uwmVxpxi3fFSuEX1L3JDaJmPbrnmPhVbv2Xcpruq2AvDV9Q==", 1738181893)});
      var2.put(
         S.d("D6M2PCC9bV1b7otAe/GUMs3CQxk=", 2008735593),
         new String[]{S.d("T3Lv9myMa5VmycqLmWiuicqVJ14Wx0UUkauu2EwLFMii8xu3Np6tfG8dNTV6KBjYVpmoj9alw+T1y/nveT27UU1Hm0/CCpZFlzfusg==", -1704711774)}
      );
      var2.put(
         S.d("62pVjTL1DkuAa5ront2F+W+0", -98272515),
         new String[]{
            S.d(
               "JJ+0zNUV7nUrw4NqN40tFDCuE13t3PKDyAXzDutehBSW4UivOBkNHob0fBkfSgezByROWb0ovt3kPFSA3VkkmV37PzYficILRZ6+J9fdMwjlOvpkPahj+G+C5BFGCvdewTNcy0C8tmW6Uw==",
               -469589286
            ),
            S.d("abHTYmSIvi6ejsqy8BsaNTHy9ssIFnTcrEmWVVEGQe3IbSxKyIIEVt571azNre+tOL0NMv6HSgnYE4kT2bl+v+PGtq9fRAWMepLUKo2HeNyF1Q==", -817884136),
            S.d("jtbTQug02DEmBLIkcMM0/pW91JPMrO0l1DMKtPP3zuMA9gyyP2owBWqSeKm8a9QrVqv7YL6Rz3akwtIqELSZfJD2", 1324357000),
            S.d("LuMUBNViEKtNJ3GPcPocpw9wU5qlu/B0qeTM071vX7N9PP1phYDEgI22rLfCy6ms/Dv3VMZh1iEHGVUfJwEr/AOc", 332225581)
         }
      );
      var2.put(
         S.d("YaVcpgunbQcDsXhduBD3BKOd", -463977340),
         new String[]{
            S.d(
               "t+kMnHBGpNjVqkhYqB2zWizomDPVGt5wOuJ7DMzWvjlEW8Ezl9jQn+tUlZBMxaUzfKkBaoNNpEOZ7X14Kps9V5l7VYPoo/UaszVr27YXOg2a3RVq+ffM9ttF1bFUGNWQyEy1Fb4/55V1GuyblqVASNS2ihTMkRmaEyc=",
               1702581832
            ),
            S.d("UJG+gnsWea0sl2X4f42ti1Q6HD+VcyFoKhYzmHNEVuW1tNNpMpDJSg5Yb1a94Trz/6sysZTmLMHTNxtSpwz66Q==", 1725268559)
         }
      );
      var2.put(
         S.d("MUQ53xj8EgoyXFtVsXNw4GR22ASmgerv", -512175213),
         new String[]{
            S.d(
               "fmtnXikYCmx6jXxSDGlXu27haw7JvAuLdrqt27CXjF8zdz2fHYdGxGaRK+g7gc7Xk9U7fmPY0YhpWzH/AyM8wMOnKlAVJ1ogsX3BmbtlF3z6hW91pK0foH0iditOsnEmaQSOv+Kb9xSqVjLOxO/TOhA9vlgM+H95D7s=",
               2060000635
            ),
            S.d(
               "BnlXM2TbeGsiIcuiimRKKOQnJ4YTG8V1V1TNHX8077AUw77ttSW1exwFqa+ORqpd7qIux9eASzvHWxk/ixVRERfyyElh+P+UMeLF5lkWV9d99iZViPBNe9SU8gSZIN1usCWJDHR+ATedAGOyqbe1uvfex5OafA==",
               1839268373
            ),
            S.d(
               "kZXkjQDy0NMbcwAu2Z4zIPVKmq4hUJS3KUN83zXU3LV2OxV3res3jjJ9lBkT2TP2979szGlP1DQ7obgidma6hlkJqYcaZkiVeGjaEI3KL/7o+H2tPNg8YwCQjjzmka9RUMpCxKtMI3iw3x585LEayRhtBcTgCCIk7D6HsIzKIIV2iHGQfyK+aWkWkHGwJvjmdvkgxscNqNHFMA==",
               -1829242817
            )
         }
      );
      var2.put(
         S.d("bx78w2numVP8W185fKNOanMDl5G3AA==", 692138460),
         new String[]{
            S.d("B47M77q140B1v4576rGCEttT88priD/6v91OC37APIQmyVvBXulP5xaok9ZgPrsOFkSOEJsotMCbdEFwN6rgJiavtqOMY9f8v1818sCwk5x/xBOo", 170683865),
            S.d("iT2FHx3qGFynVWOEt2c/FDKud7t42gO15v8KTIeqM/LJQUAExTw3txXu", -944340434)
         }
      );
      var2.put(
         S.d("W16B5nnPm9M0WXhr", 191843501),
         new String[]{
            S.d(
               "EvQqMJV30JR2jNF9xzSeWo+sLajuvfHX3BvvezcQOPf1WIlxAogHZs+d7P23Q/xjpP94TWZ/4KCqcT3xtUD5cRVXMSfzAfGcVwEbhHzQkeAsyE1vFsHGugci+UbNmETkPxMHHyLcsfA/vs6687eOBsetTIT4IhnWFKc=",
               646551408
            ),
            S.d(
               "W2VYBGN86Ha8v/0makLa9eZHOBufTH4NqOva5pk5BUJx+CikpVNKn27jvjDG47VS0cwgsP+6R6Rp4FAfytOiB8XV4gBh4dUf6t2d9g67OMzIkEzjKPaPfSztEDdxpbYdvVaUsx7nCR0=",
               -160986560
            )
         }
      );
      var2.put(
         S.d("IVaz69unvt9c+UAk1E0z+1oJ3T0=", 74685420),
         new String[]{
            S.d(
               "I9t9XB8Z0dqxrUfOBZ4HUvO1PpgCBK2Gqo9ohCBaJNPoZonB0+I/dYi2ApuZ7WzL5Vzb3hZFyhERZ83tCzJ/jx2L+gg78W6lYrk4j8CBhJAaQM6TFQbqY7Kc1rx1bYbNg2FRqRuwx0s3GRJymkiJTysYeB16m7Rb87F0HDHm",
               457113216
            ),
            S.d("e0YmyE82MraD3ul2P8Gk+8zWEIBLtnioXIIHPm2uhniIIBe04FbkE93b5r7zbU1vpJY+zwvjFQXzAmfkBz908PrDH7U=", -2048986977),
            S.d(
               "Cv6teE2M0vip31uKMDdp1WJjYQVMn5cYxd75u7T3/sPX4nvJ3aRzcnIjWnP+Af5fH7xkR/iwaVXtAFO+mRgjgGBPHU7QdtVUUODxFWM3o0nl4pcXQkiO/c557ExILd0yKswWJFxUXkESZQ1e",
               -1648364037
            ),
            S.d(
               "cchZAIBhu2KFUVxwIju5ll92wzGCu/6W4wSVml0XxJPvVrVfNYiIQz6QI4V49v0az1LauCU7T5WgUtw3p/f+Qy1s6BxMIenIJGaMe0h5hac4QHb43lCg7Ukx6YgtIT+FeqO+8ZviZNmUIQ==",
               -1578899289
            )
         }
      );
      var2.put(
         S.d("UdSxVKBqjj98PVsX+UiQq1ZM", -1249356047),
         new String[]{
            S.d(
               "Cf+bKPC8lCVxJWgQ9/Z8J1vuMbrAy3x3IOkj1fwn8v+SWSeNZI1+N4uwexRZkdRKq/p/qeCMoIIaoSMRUq7iudbX4IshhPDvNdbbrq62mw3EsTPvmRtk9PC0JdTJpKITD9RzInh838GZAwrQc/trgCev9Ck2ttZOJLMf2/ne/uF7BLzmZxL17qkHdjHSwA==",
               560988442
            ),
            S.d("hioBwPC3cBUPowfjJ4lMMGdP1AksQMNv", -1724744861)
               + var1.listFontProp().getName()
               + S.d("ALAWYeW4dkgAqQzum4YcpUejTfV6rQ64IkZp8YtqMnWxQqizDriG8YRi6HscAWgvzPeg+I6l/PnHMWbGqV39F1V8U035OvM0VQW/zl37", -459927483),
            S.d("RVhmZSYsagAZP+ba4rL4PhX5oOQ0eH6bS92iKl3bHenhqukCj/ihy5dL", -1246276975)
         }
      );
      var2.put(
         S.d("yBet4hr412ENC3ZiwXRyq1gPL8Qld9HD+yI=", -180997468),
         new String[]{
            S.d("zIRWxWTfiLUXHGJtU5Nwx4RWJPkWA2KnT2HxLyVvCTUW9nootdS2Gs/U+BlUi3lcojtfcDpbdpBnMRAEdZ1+eSRKC4OTIlZcalogJ0d7mQGoXzs0gOz3MhvTQdo=", 24700547),
            S.d("ntvvoTcyouW6kBqBdBZX/gjcVQfSVGfQ", -1477732077) + var1.noticeFontProp().getName() + S.d("McrhV7Wh+GHzL9GSGjoxOjlEEYU4z3Jz", -1247373680),
            S.d("SWgGBAE0xNA4ZO/fihnfQfFBpBD9QYLDX/J7uE063UojgZi6SgvN6pX1fdG2xIKAMqN2vvwKK4Lr4405LfhdopHyjwWQ9tdjrHc6rJWOV44ap0IKw6Vk+w==", -1387259128),
            S.d("HtfidvHF9PHKlfoNOTis4P/dqFw5jIkUBOxwvtfEnnMtIuLIayJYysGU", 1960723967)
         }
      );
      var2.put(
         S.d("QLufjZUT35bnzS12pmmEHiRY98Hi+gxrHYkYDEUAdeEJ63On", 368402647),
         new String[]{
            S.d("ZOxZY4INX8rbfWaFfDM07Wqgz9eWFUZVEk+zudv4CM156CjmNWiGcbofoOXSZC2AO7QD4VI2L+N7RwufwaLM8sqP4UAWNQ==", 1639380539),
            S.d("FKXPQWMMjKQfriUjvdSkSoVy0WvVEH3r7ndw2BA78MqixT150NoXf6yc", 598338893)
         }
      );
      var2.put(
         S.d("Z2BQYhER6o3LHDkOCiARI6cR8uyT9eEboTgshee1QNmKfx1x", 1637602865),
         new String[]{S.d("atU3O89DpRkkxJ60/y1P952M72Xev3gMdiuYolUpyd56H85FpYxaxEkMW5oMsnSfQ5SzBzsiZPx+69x8SR4cpETqOc1Aw1jzHuJcvCI24yhk3ABw", -915008731)}
      );
      var2.put(
         S.d("2luzTDdR80dTiqbGsuyOYy9qLAe4RVcZnbRsTJMdnasJuyf+fhqYLXYxG+k=", 396053702),
         new String[]{
            S.d("EdnPEzTHPWncuBVkatKkFiW0nEQJfiGLvzsXVIQ5MpDzOhc2zwj2jh8sLTiVBhwh", -618706392),
            S.d(
               "l2bf4ojOyJH1/bWdXWg32leakYDjwI3M98EGuKfuMJGc9oLmSZNJyNCbndq0C/3TbtiF/Imc9vMXAB8ElZ/E8G+rcZusjq803P78JOJPor/Qy0Av6odLpWPF/e5g6KMl8/rl3g==",
               -1753810284
            )
         }
      );
      var2.put(
         S.d("/lBasHrtRMB8bFvCBSASyhrO", 1550135537),
         new String[]{
            S.d(
               "2Od9GQ5wB5Jw9JM0tAY1g+IoaOP4jrWWKpAWbB6lyVdwcp1r6a7jviXTJydyvfE4AfUZKKPyxbJHuVovRpEsFh4VHhTMdbLjGXjHgJSRZWP1NEqGKlBG4QpB1yyo4td7lkQPA+cffa9pJU2ll4JrnxaLpiUeGkllXz+LOkRxjBA+PzmhwpCUMQ==",
               -1587433653
            ),
            S.d("GgKd84RFPv6sVUZoPshUMMjCdMagIFhg8n/XyjYaYUFxF7CBkH58FxYFiGJknDd/3MSdG7RI9pbnHLNdytU/G1Ch7fNowhtrBJzyqn62iD38eL/s86M=", 2030379953),
            S.d("zZu43ryruUW05ZjgPQK9PPME2DFM+WQS7rrvLiOsgsu20eQRCVlMXNef/y6GTg==", -335877787)
         }
      );
      var2.put(
         S.d("W9uGeN5RZNwB6+ivcPNMJUF1Jjc=", -1746764443),
         new String[]{
            S.d(
               "hOHx11tLuddcpv5gL+LP18xYT3+vxjfbDkvbutj3fkiJESgwX4pgxUNeKznSnQODFfOQnjI5kcv5u2weR4++17pRklSzAjWahWmLupfBma+TFC3Fu2uEFH9z3EL7G8w3Mb7/fnKvErk60/1sG0FXhngRGyJEmA==",
               2135898898
            ),
            S.d(
               "b8jEiRAH6ju6g3+gNUsJO5ynhJi78NGDbWK3GTiaiM/ag8ZgfYlk67yKvklT6Dn0TLM16a84aw6koNiQYAP3M6CLtIWnXcfstqAPg2J78m18OSBe/DH3jnkSCf8t1JWb297pwMqX0wdnexVLBBAUaR6thmtbb/NPRhKuNJpX",
               -775837607
            )
         }
      );
      var2.put(S.d("Ryou9OTWc/aqam2WmzyoSkPMFxqgxQ==", 1160703367), new String[]{S.d("IWv4oNqWTuRqBrTy8wsYGsLva4FfsYXDyO9R9VhG", 959636468)});
      var2.put(
         S.d("OcCmVZV2anwgpFPun/5BzzFFXNPz+w==", 1890845714),
         new String[]{
            S.d(
               "bp2SXS7MH7jKCImkhLu7DJb0BowaiDWlh/GzjqN/WoNjjO1zJQKe9GIDQVvbpeaahefpB7Ydikl29Ms4itMlrNHXOW2ofrjTJ+7fcfaAfWnH1ahT5Kzl84HdKHkWX9NmvNS2Mw==",
               -318543589
            ),
            S.d("VL6LgPFpqaf1EpVCANkeCaQN", 1096049318)
         }
      );
      var2.put(
         S.d("6CnMKqalg58EzNZe", -1218630737),
         new String[]{S.d("LVPiLHzrW/U1oG96tXdH1G/LbqfkdrmKhn3k43V/UmCBe+Gk4GlEuzKxfbBbknsqMUuwBXVvG0ZgqOqpWcY=", -1976506440)}
      );
      var2.put(
         S.d("ZpCpATTYeAeV5UGtLugRawat0h0UKj0Caf4icw==", -2121781518),
         new String[]{S.d("iYpsMCBb/lWxdD+dZ53piLbOZOMLeuaavvZkK5m8M7yEddKYyEZDKHNaG1d8Zd+4alYBEq4gaV2wjPs9YMc=", -314191969)}
      );
      var2.put(S.d("xK/POMWZz1xUusWchtscvPiQUa1kvg==", 1737362391), new String[]{S.d("v93y6Nij2MD1eH5uyIyBJQWWKP+zow==", -280934426)});
      var2.put(
         S.d("76P73MfR7BQIBOGUF4Q6FETbgE9myGqD8ME=", -1837681782),
         new String[]{S.d("qhy7ulOpmAALsre9aIdOOmTiXsadulXBuLHfxZsMt6cBmb2Tb7PD4u9Myh5wGYlQUwxVoA==", 818070303)}
      );
      var2.put(
         S.d("JFTuXBmgslcCP1VDvlkbKo1bkzlAsow7IkfCPMtfmIL2/Q==", 1624274354),
         new String[]{S.d("9rWpCfE65p4BescEKe8hIuv0/2L2/YLPiLlShQMY+mjQwY9+VNIzdvJ8", 1098314301)}
      );
      var2.put(
         S.d("KA/43SCOxAR/sCH6jP/rwiBWIh1K2A==", -933646023),
         new String[]{
            S.d(
               "ac+cwI/4LpNW6JJ0Up3aoPvnMozmc1zQ7wCfMG0E0FKXMoDqEsNg1r0AvhuoG/gYpwTo+uroLsY4PAbvWBzE08/BOaihy4OxYVf49+Zh1O6CIW8HIsjX1gCD+SwZ5aRdcu/teKIu/p6lAEy17eSbpO48zItmXSIGsOFRd5UUhyZN10gg",
               1317688970
            ),
            S.d("AzWm65R1X7xCMxCqHuly0QyzdJWyy1bAoxTYmJsY9h2EkaUs387dSph8DxARPc+d1dlD6VGlPnsDUp6Q57BZCceISu8lHA==", 991963042),
            S.d(
               "F2LsD1zFMXUmf5htyiUXNd2oYkGaiTZavq0yyYYhbswUtI6vGGyNz/3hBmCg224s3mpBafBs7nl8V+wXr1D7xSvHaOB6Ao63ATeNx1LLxNoqKkGf12AGTP9bprhe7Hy/MaNaqJ2ntn49GrpH7RV8TLl14e0pTzSZcURCdvrF79I26HxKN/BNpq8QXAswsREsTkbk6BpcsLrQVWwJJeo/y5HjuWVquRf/z0r78RrUZaNyrwwKK/NzkFZPiVgCJ3xMfCjNeG8kux4Reeyr2mEQd+NcpGVlIoInwznpwYu0oPdDsYO36VQIRDVbDMJDIutttmX2+iLl9wvBVkZikDvobfPc2rPvv4U/qdEwiqKjK2Nolj7jAcwI4VxFptJEKiy/RvGoATYEOc4WX4IpFvRH2rgvwDqWQhfcwwAQYYGjn8LrsSmQab/JF1c94j1/VIF4AJmnjMWse4RExz+VNpgjLrsrS9tm7UYO2a82aQebXengOgJ/5uO0+Bb1SpP8bzoODBky9nL2cUAKVLDNJ2RNaM/8g7acJkSxF1CQkwTbAFGRq6SkX+iFsZLxU1+GbBtQ22h9RH+OW9LeAEkE4FlgOln4+iiH4VGr9HIX2TRX5xYxRqLpo4edD6kP0LLLwPGBkMFtoAKZfNHprvH3mA2eicDVHI64FqhQwqCmnX9q01N15L7nzbTBLVQNqyQD8/bVlOjsCTtY3nJfjjoS+KRLJriWxElHOZiprSz/kuZ5fpBrh8ZcqQXKpH4cZ+Mpzw5Njj7j/EKvWuQDqaNujMvPN7pSKhYKUuuroHVMGXc/dN34G8XGfTbC46GuYZGnrg2fwSGBGHFjNn+cAc041eSr7PtJO76uW5o5u4gniukjLTzyFZu+2v1rXZB/Q2MuJsgtureU/QYmw9HHkZ53XOFgQupDEIcF565WY/c/D+3eT8UCG5TKYTThg6dkZnxAYlzd",
               -1711884385
            ),
            S.d("Tj1h4UAxAUG4akS26IaMmTPKJRXjEoO4Fqt+BHHfdcG96Hvu/FgQVEOPOkaUYW1FRFTFz8oQBiUVIosJExAaQ7ZAGkeiq4/xvhQ=", -1057489360)
         }
      );
      var2.put(
         S.d("dh1GAfR5Q6LXJ0QO6iTTqxyyXYE=", -1210025187),
         new String[]{
            S.d("551ueq4YL67hQsWweQXAqpyrQaPJt2ArTHj0wyfCX70COy1z2JsBQFJyKpBCF+LjiavlNQ4DgYR4vQrG9t3vKPSydne82YkmKze2g46aJmKRMynt7+7HhYN5", 933879154)
         }
      );
      var2.put(
         S.d("UeFs5gqoxDvnDNWj0Krbsq56bjq48GpnOA67Ww==", -1113032721),
         new String[]{
            S.d("HgLxzVXbIcHfG2DL3z4PQvOW8PqKY4tO398Nva3FjsNdYu0bs2FOxb0MUN3C6OW5", 1125164781),
            S.d("vafvT9dbb2ibqwiZNSe7r3d3d/PYpuIiDFe0gySi6S7cGjMVWCQCA6BnhzM2Dncvv2OqSCxNll1vPI+YsoZpltqmh/UekI5eJ/0=", -1908902570),
            S.d(
               "pP3XTvjQhmlipSG1ntaV+txbXyV2f9SjYA331XG4V5Flz3VwvkZQhaJkYB0GD/Id0zIQ6nz78xZrMC+6FnNq8kemugur//1fqAmELlN93im7uJPmKqn9NKhT0pwgvkdqYJ43U4kX",
               426619379
            )
         }
      );
      var2.put(
         S.d("ZI6pEDGEBdXQy8CmwePAv8e2fg4=", -1972001254),
         new String[]{
            S.d("AhBf6xSHE6xZQs9f6cM+T43kivGVN1ZHDmNiLjJwnyT0CHzVWMR1weZGTEyboN7N5yjVy3j2dLEgOYXFbHVeVHhaghY=", 406993908),
            S.d("vGBsv5lxkexsTSlkhegsW8ib/Jaq0X/5W7znExKx2W/K4qA4M6YSjq6YxAz2+CnHZbQ2qhTiXslNdeKeSgWQpkZX9REb1fP1HDGsiUjn5dfzzA==", 880880274),
            S.d("JEc/rFR+GzWf4TMLoOcoGlisNJtrWM1dCKkJqAJnt/sBKJpzBuUntsD5C9LLmxnYiLDzgk9WCM5uOa750rNMPyVkM+KVXBD8khURpCeoHaE=", 1538098631)
         }
      );
      var2.put(
         S.d("0wz4MJTyUPe5/oTKm0pI/EyddIjFtu9a", -132282277),
         new String[]{
            S.d("h1fG6is9q1WYNVb1lxeIZd2hObRLeBgcWmtGA6LzTZ2hj77P", 1339541181),
            S.d(
               "xm2WeKeZbSBK90P2boBtbp22JYvPTt7FF2DMVGx0kNDiISTdxKmfe9WugVGGlm4eaTSDWC38neqGSzfHhI1ghdGab+k68zTMfdBAPFg2uQp8n9ng/3orIJRRX7knLvL4fhv6kFWBMnKWSuIBkJDMQAY8Vh8=",
               -633985800
            )
         }
      );
      var2.put(
         S.d("CIJ3FiOrpwvUMw==", -2457732),
         new String[]{
            S.d("6AGkNvsU87jUsEAwak7E7J4Qxjjqb/fuVipKa7bMZTsX8CvRZM0FYdz3pDTpTUjjOmHXnCizFz9Qz9Ex7T+UMkF9IDb/ADIeD90tTtHMxJGTCWzT2FtFjdbWDnIsA/Cy", -1848198982),
            S.d("8+ujkPOLuGKWlmm0fvfqQGxWb13LkLNSXcvuyCj7ABuWVakBZQXTYQFJIjO/VpwgwCZcX/qCa2LM8WRLKneYANbbCPbUcEW5rAo=", 330504688),
            S.d("FnfvDmezM6khr2FPj21pDLSik+DMZkrF/aCGDs2J8+5yodIiVAI5zQhbOoO7vrMAmaE1ARQpf65Q/r+EYiwBEPJXbz0=", -1356697195)
         }
      );
      var2.put(S.d("MONJ2zmJ+Co=", -1403914020), new String[]{S.d("SuRH6P9lHREzZoPe0EQgJ5xQdqXr25xfQQ1TF/6dWwfSe0EUGGIMfm8tcCc=", -345396779)});
      var2.put(
         S.d("ZXuCkYWHXBq06xRVHIjOlFItGvndjw==", -1265667889),
         new String[]{S.d("yxIzVD2M0MKpSda5AbiMAUMU+OqUP1zNVGi3g7BZdbZGsRMgvrvZ7iLhegI=", -1913602872), S.d("kQzqubljpfjxAJm14GW3oje7eisqXw==", -1452577406)}
      );
      var2.put(S.d("9/61m1jE/S5JAC1UqMIwRA==", 753415138), new String[]{S.d("cqBzhbSEGxnlyy4Rzi8JzZXITErBEmVGXkI/TAjB5hntcxLFVbN3bppI", -2020994573)});
      var2.put(
         S.d("J4D+RAMJ", 662065376),
         new String[]{
            S.d("Zsn6tlheYCYokEDYCBJ3SD54ZO5LkOk9y4T+FzW0ryDsQ/1ggr9gMMyFReauqX0rAhtR86xQVquY+Bak7l5PQU7uub8E5vBtw5ICJGedjSUYGJMXYnpdqS99TJZw3A==", -1470218576)
         }
      );
      var2.put(
         S.d("FmoTS9Xa9naYO0AQnev+xNcl+2oeaGdj2CR1PA==", -1880986125),
         new String[]{S.d("60oMjmErzTMZEGqLU2dpnbhqXakoxMoFrZ7qS1rB3to8PvndPBNGu+1o1e+xZV6yj5xBBCjsFbnTexj5rnc5GeEV5OAYwAXHros=", -209327814)}
      );
      var2.put(
         S.d("mK6F9ECFSaBKmZNC7A02Lw==", -1218651389),
         new String[]{
            S.d("BHp2LEekibLI4d8QZQv6fHtq0IKd298oOROFTVvpMXtqscv1", 1889493088),
            S.d(
               "NLn4H9hunEchgc3SxJbvXBK6UkEwYt17fSUPqhgGnQdePwls/XS0/OdfIC3v76K7PzDh3p91kFlAq3VD72Z8wgNT+Nn8oeleHyGFF2eU3lw/WukuLzw7p94voW5eC9Ms6WaZ5LExj4ZTCYShWjue35sz",
               1077499772
            ),
            S.d(
               "YrbM5xtS6VrXaSzM+0/uh5v4zXMuICMXc45qIzpWR5rZ3jvtAtLHITiznxEPwnFNJyj328xMD7XhuG0Moh4Y/amqYNcXFh9ZLPgdHOVRvcKEq8G8bCQUwCB3agnqbF9jIo7wY5LBIwJFkQ==",
               752504063
            ),
            S.d("sE5o0TvV7pDjGjWvuwg66vtWmIS8ZDo1sVBh5AqzUiBcQL8yUP5CjTOiJUp9ZhsITAyXqhQ2OEp698I/E+FqMPkuk0Tz3wRC64I4lwSV8/7oEUhpRg4=", -693560751)
         }
      );

      for (Tab var4 : var0) {
         for (Tab.Module var6 : var4.modules) {
            if (S.d("KzpB0VHq4DpoE+MLLzp4mTaO", 834945944).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.listFontProp(), null));
            } else if (S.d("SqAJoqHHk1F6VVK9KO2p4ei/g54by1VpFRU=", -172747246).equals(var6.name) && !var6.sections.isEmpty()) {
               var6.sections.get(0).settings.add(new Setting.Mode(var1.noticeFontProp(), null));
            }

            String[] var7 = (String[])var2.get(var6.name);
            if (var7 != null) {
               var6.regroup(var7);
            }

            for (Tab.Section var9 : var6.sections) {
               for (Setting var11 : var9.settings) {
                  if ((!S.d("zFMfRUAG01AQquHAdM0HIA+R", -1744018804).equals(var6.name) || !var11.label.equals(var1.listFontProp().getName()))
                     && (!S.d("oUqGS1UE5JxrZZk9OSZp4w83kLHc3QZ9lPM=", 1205525832).equals(var6.name) || !var11.label.equals(var1.noticeFontProp().getName()))) {
                     String var12 = SHORT_LABELS.get(var11.label);
                     if (var12 != null) {
                        var11.label = var12;
                     } else if (var11.label.endsWith(S.d("JJ9G45VsVWiGVgJAfu0tnw==", 1115999093))) {
                        var11.label = var11.label.substring(0, var11.label.length() - S.d("dcdsxclkJIeMpBsb9fuQNw==", 1414911436).length());
                     }

                     var11.label = sentenceCase(var11.label);
                     var11.label = withoutPrefix(withoutPrefix(var11.label, var6.name), var9.title);
                  } else {
                     var11.label = S.d("Kh42MQz3EFY=", 2063176194);
                  }
               }
            }
         }
      }
   }

   private static String sentenceCase(String var0) {
      String[] var1 = var0.split(S.d("KTk=", 1833234793));

      for (int var2 = 1; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.length() > 1
            && Character.isUpperCase(var3.charAt(0))
            && !PROPER.contains(var3)
            && var3.substring(1).equals(var3.substring(1).toLowerCase(Locale.ROOT))) {
            var1[var2] = var3.toLowerCase(Locale.ROOT);
         }
      }

      return String.join(S.d("3XM=", -1024356677), var1);
   }

   private static String withoutPrefix(String var0, String var1) {
      if (var1 != null && var0.length() > var1.length() + 1 && var0.regionMatches(true, 0, var1 + S.d("5IQ=", -1170847792), 0, var1.length() + 1)) {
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
            if (!S.d("BpthUwu6Zs2PFdzQ", -1414342588).equals(var2.title) && !var2.aggregate) {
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
               S.d("P4QUC0r1951FjQUPhNNTU65g", 855763228),
               S.d("aQYFbiCf5CSkFR1Fz60=", 353841259),
               "",
               S.d("4ODDbmFAOWbEK8lrbdZCGX+pSv9bdn6JJZV4kCGtBn35cMLptdUWmRf65gKnyQE0o/R7RZQPNbGNn8/3fM3KdAu/fPcJZTUfqN68grvj309FRe/V", -62120898)
            );
         favorites.clear();

         for (String var3 : favListProp.getString().split(S.d("gMIZYA==", -212034748))) {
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
               boolean var5 = S.d("FXOzNoiUDs2b8akyCmXohR+BvuVQLPeb8l3/mQ==", -49497255).equals(var1.name);
               boolean var6 = S.d("+e4CWDJj6y41TqCV3cgGQSFy1QOWl+NrWpqANQ==", 1335564552).equals(var2.name);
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

   public void m_93956703(int var1, int var2, float var3) {
      this.f_11884601 = guiConfig().guiFont();
      this.layout();
      Tab var4 = this.current();
      var4.scroll = Math.max(0, Math.min(var4.scroll, this.maxScroll(var4)));
      Theme.apply(guiConfig());
      m_57734177(0, 0, this.f_05230747, this.f_07021018, Theme.SCREEN_TINT);
      if (guiConfig().snow()) {
         SNOWFALL.draw(this.f_11884601, this.f_05230747, this.f_07021018);
      }

      int var5 = this.ui(var1);
      int var6 = this.ui(var2);
      C_37925375.m_55305366();
      C_37925375.m_77345436(this.uiScale, this.uiScale, 1.0F);
      Theme.span(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH);
      Gradient.frame(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, 1.0F, Theme.stops(), 255);
      m_57734177(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.WINDOW);
      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 28);
      this.drawTitle();
      this.drawTabBar(var5, var6);
      boolean var7 = this.inPage(var5, var6);
      C_43718703 var8 = new C_43718703(this.f_78495264);
      this.scissorPx = var8.m_51467571() * this.uiScale;
      GL11.glEnable(3089);
      this.scissor(this.pageX, this.pageY, this.pageW + 6, this.pageH);
      var4.draw(this.f_11884601, this.pageX, this.pageY - var4.scroll, this.pageW, var5, var6, var7, this.pageClipper);
      GL11.glDisable(3089);
      this.drawScrollbar(var4);
      this.drawOverlayPreview(var4);
      String var9 = null;
      if (var7) {
         Tab.Hit var10 = var4.hitTest(this.f_11884601, var5, var6, this.pageX, this.pageY - var4.scroll, this.pageW);
         if (var10 != null) {
            if (var10.onBind) {
               var9 = var10.module.bind.tooltip();
            } else if (var10.onListed) {
               var9 = var10.module.listed.getBoolean()
                  ? S.d(
                     "xTXCGyh81BTtCuSzrj9n/jNcHMqCy/qnxp4ZjiKMQEnHCSfRqtUflSvu+XABZ8xYO+vmtE8k98UQ/ikt7s8KO+rqvzvMs4Uti4an5XomSK9CEt38wBZoKl9loygvV6H76bnqbv3zVNtT+edO",
                     1825889232
                  )
                  : S.d("J/k/Er974/RpL01pc1rWewcmXxHmolM+e+vfTjFbRM22doymp18+OVa6umi1mp8vrAaRKFaTq6sks48Ckj2QeAKL705BMLPdeDbrr01E2vcQjw==", 1343244437);
            } else {
               var9 = var10.module != null ? var10.module.description : (var10.setting != null ? var10.setting.description : null);
            }
         }
      }

      Gradient.rect(this.winX, this.winY, this.winX + this.winW, this.winY + this.winH, Theme.stops(), 20);
      if (var9 != null && !var9.isEmpty()) {
         this.drawTooltip(var9, var5, var6);
      }

      C_37925375.m_23590488();
      super.m_93956703(var1, var2, var3);
   }

   private void drawOverlayPreview(Tab var1) {
      if (var1 == overlayTab && overlayModule != null && overlayModule.expanded && overlayAppearance.open) {
         C_37925375.m_55305366();
         C_37925375.m_77345436(1.0F / this.uiScale, 1.0F / this.uiScale, 1.0F);
         h.renderPreview(Snowy.instance.getOverlayManager().getConfig());
         C_37925375.m_23590488();
      }
   }

   private int[] tabEdges() {
      int[] var1 = new int[tabs.size() + 1];
      int var2 = this.winX + 8;

      for (int var3 = 0; var3 < tabs.size(); var3++) {
         var1[var3] = var2;
         var2 += this.f_11884601.m_09235706(tabs.get(var3).title) + 24 + 2;
      }

      var1[tabs.size()] = var2;
      return var1;
   }

   private void drawTabBar(int var1, int var2) {
      int var3 = this.winY;
      m_57734177(this.winX, var3, this.winX + this.winW, var3 + 22, Theme.TAB_BAR);
      int[] var4 = this.tabEdges();

      for (int var5 = 0; var5 < tabs.size(); var5++) {
         int var6 = var4[var5];
         int var7 = var4[var5 + 1] - 2;
         int var8 = var3 + 4;
         boolean var9 = var5 == selected;
         boolean var10 = !var9 && Setting.inside(var1, var2, var6, var8, var7 - var6, 18);
         int var11 = var9 ? Theme.WINDOW : (var10 ? Theme.TAB_HOVER : Theme.TAB);
         m_57734177(var6 + 2, var8, var7 - 2, var8 + 1, var11);
         m_57734177(var6 + 1, var8 + 1, var7 - 1, var8 + 2, var11);
         m_57734177(var6, var8 + 2, var7, var3 + 22, var11);
         if (var9) {
            Theme.fill(var6 + 2, var8, var7 - 2, var8 + 1);
         }

         String var12 = tabs.get(var5).title;
         int var13 = var6 + (var7 - var6 - this.f_11884601.m_09235706(var12)) / 2;
         this.f_11884601.m_27673420(var12, var13, var8 + 6, var9 ? Theme.TEXT : Theme.TEXT_DIM);
      }

      int var14 = this.winX + this.winW - 16;
      boolean var15 = Setting.inside(var1, var2, var14 - 2, var3 + 4, 14, 14);
      this.f_11884601.m_27673420(S.d("kDU=", 1517474192), var14 + 2, var3 + 7, var15 ? Theme.TEXT : Theme.TEXT_DIM);
   }

   private void drawTitle() {
      String var1 = S.d("1fwiXw==", 338999641);
      int var2 = this.f_11884601.m_09235706(var1);
      int var3 = this.f_11884601.m_09235706(S.d("OBhh/sA4Wp4=", 999523430));
      C_37925375.m_55305366();
      C_37925375.m_36201038(this.winX + 1, this.winY - 15, 0.0F);
      C_37925375.m_77345436(1.5F, 1.5F, 1.0F);
      this.f_11884601.m_27673420(var1, 0.0F, 0.0F, Theme.ACCENT);
      this.f_11884601.m_27673420(S.d("BKAAUf78e0g=", 1735019567), var2, 0.0F, Theme.TITLE);
      this.f_11884601.m_27673420(S.d("8q7tiRxd", 1270237005), var2 + var3, 0.0F, Theme.ACCENT);
      C_37925375.m_23590488();
      int var4 = Math.round((var2 + var3 + this.f_11884601.m_09235706(S.d("EpaTsnLl", -2114370811))) * 1.5F);
      this.f_11884601
         .m_27673420(
            S.d("ubtGqiLzV9C7rw/DFrOjfg==", -542547505),
            this.winX + 1 + var4 + 4,
            this.winY - 15 + Math.round(this.f_11884601.f_30706543 * 1.5F) - this.f_11884601.f_30706543,
            Theme.TEXT_DIM
         );
   }

   private void drawScrollbar(Tab var1) {
      int var2 = this.maxScroll(var1);
      if (var2 > 0) {
         int var3 = this.pageX + this.pageW + 3;
         m_57734177(var3, this.pageY, var3 + 2, this.pageY + this.pageH, Theme.OFF);
         int var4 = Math.max(16, this.pageH * this.pageH / (this.pageH + var2));
         int var5 = this.pageY + (this.pageH - var4) * var1.scroll / var2;
         Theme.fill(var3, var5, var3 + 2, var5 + var4);
      }
   }

   private void drawTooltip(String var1, int var2, int var3) {
      List var4 = this.f_11884601.m_99776868(var1, 220);
      int var5 = 0;

      for (String var7 : (List<String>)var4) {
         var5 = Math.max(var5, this.f_11884601.m_09235706(var7));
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

      C_29058632.m_57734177(var11 - 3, var8 - 3, var11 + var5 + 3, var8 + var10 + 1, Theme.TOOLTIP_BG);
      Theme.fill(var11 - 3, var8 - 3, var11 + var5 + 3, var8 - 2);

      for (int var9 = 0; var9 < var4.size(); var9++) {
         this.f_11884601.m_27673420((String)var4.get(var9), var11, var8 + var9 * 10, Theme.TEXT);
      }
   }

   protected void m_23755539(int var1, int var2, int var3) {
      for (Tab var5 : tabs) {
         for (Setting var7 : var5.allSettings()) {
            if (var7 instanceof Setting.Bind && ((Setting.Bind)var7).mousePressed(var3)) {
               return;
            }
         }
      }

      if (var3 >= 2 && Snowy.instance.getBinds().clickGui().getInt() == var3 - 100) {
         this.f_78495264.m_52715402(null);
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
               this.f_78495264.m_52715402(null);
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
            Tab.Hit var16 = var13.hitTest(this.f_11884601, var9, var11, this.pageX, this.pageY - var13.scroll, this.pageW);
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

   protected void m_52921597(int var1, int var2, int var3, long var4) {
      if (this.active != null) {
         this.active.mouseDragged(this.activeX, this.activeW, (int)(var1 / this.dragScale));
      }
   }

   protected void m_47537840(int var1, int var2, int var3) {
      this.releaseDrag();
      save();
      super.m_47537840(var1, var2, var3);
   }

   private void releaseDrag() {
      if (this.active != null) {
         this.active.mouseReleased();
         this.active = null;
      }
   }

   public void m_29921564() {
      super.m_29921564();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         Tab var2 = this.current();
         var2.scroll += var1 > 0 ? -24 : 24;
         var2.scroll = Math.max(0, Math.min(var2.scroll, this.maxScroll(var2)));
      }
   }

   protected void m_29116903(char var1, int var2) {
      for (Setting var4 : this.current().allSettings()) {
         if (var4.isFocused() && var4.keyTyped(var1, var2)) {
            return;
         }
      }

      int var5 = Snowy.instance.getBinds().clickGui().getInt();
      if (var2 != 0 && var2 == var5) {
         Binds.swallowNextGuiKey();
         this.f_78495264.m_52715402(null);
      } else {
         super.m_29116903(var1, var2);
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
         {S.d("1edOydpLAvj9to3meXg30s9vXew7DzKhx8ToU60/3k/mmTcdPO1Qs21lhQJ+Gg==", 603099509), S.d("WeVThayd6CyEiUijWckN+BvW2/yZNEqd", 1896906489)},
         {S.d("UXFys1ZOMVh6xepZIF0rdKwPdvNHBL2pc3uqQowTldGwkOG7I2s2KQbq", -782212431), S.d("ggZ0oS/awYnNrzGtqudpQS2v3TU2RZTO/M4RUw==", 890879475)},
         {S.d("l9i33Yo72b5AR3VUhfBL0yVftuTO3yDRkWN3mvHCHktdAdTwHow=", -722200839), S.d("8CR4p2mUDZx+DjnjRI6sw2VEr9bjcfHypVCvuA==", 1812158362)},
         {S.d("czg15sxMIG7H7XD+Xzir62ucofmCGxeBa0Pvrfl9Quie1Am/TB+dvbPO/WOlfdKkzTw=", -1951020062), S.d("v9V+5uNXwlrD7OFCob2MDmDlkffJk+J4", -614416684)},
         {
               S.d("B+efA20GdWHVhPVeYey04Tpk6BXhm4MGBMyn9ouYzEQPAxP666lHd3JpNZxsQ/C2K0FJX1KCuJLb+NUy/2EPTZEkJnI=", -2052970498),
               S.d("aqA3ldq0zbiAKQjetq3YHaLsMOiJCw==", -1038877321)
         },
         {S.d("3UlQAtvlhnzVjryqfAytvvv8vpueekVEwQlcR7oE0o257k6c", -243045973), S.d("uEY8s19ksfUO7HwbZISPGg==", 250734067)},
         {S.d("mxxqp6YcuIohNXZBN+94hTl+Z9jVnDztFlxlJaFerJvtpHUS", 1721266695), S.d("x1nomsp5oUCiQZQH56pQ6CckfEMbtrTosBuoIw==", 405213730)},
         {S.d("DmyQApkVpUWxLpDM2ylk9oG9QQne6FWRxuGXBLluDa7CDg==", 1752301666), S.d("hrHED7CzoFalYNygsy2lqAoeanvi9+BV0Jc=", 1830068722)},
         {S.d("tNUGR9MVgWeUTsCgYtf4ZtC2StRl5uUFRJNpa5Q7ylKzkLRZwDlPdeJWLPi+KwFO", -657563734), S.d("5r9++IEBlkME5Rc3NOYCzKLWw0j8vEsY", 321441977)},
         {S.d("SGKSF3m384z1oAcuu9XhxlOCKRTluDJehVgqIic1lk09cEw2LjcY0Nx0", -1708804458), S.d("fOAdNXlaFbloDlbnZwN3f/P0sXlT1A==", 331732602)},
         {S.d("SXQPdcBLOPU1NLsLXlLn0CVYmljnrwdbfyhdlPpFfyVICw==", -1629172567), S.d("MHTbQOmu+CEw7Z7EphVzZM9vPBI=", -2141408664)},
         {S.d("d93QjOyN4tl+GaZ4nzprsZ9wOv+WZWPdZNsfypHF9C2DcPaD9rCB+susb3s=", 1302706495), S.d("GRfewi1/jM0UuUL5fKiUM2i4DX3xz+zL", -934314402)},
         {S.d("sJcuF/e3og/cpKStZR1YQRw6wo9qoJmQvZJNyIb3kP7mMCd1", 949118786), S.d("1lEQv6MUO323oCagjJJpX5KMEs0=", 862213937)},
         {S.d("t/K4WW2rbV8J3XPT7zN8U2IGEGl2+SyQMhL0SemJb0E9rRUM", -1306693833), S.d("I7/xQ6Qeti2PsGER2vfMf9HK3MSbAmOW7pi7/w==", 1723190272)},
         {S.d("OzVDn3efFplr8t4Us09+9xX64pKORO8ZkF74M89+z7bCPftCzGrgBZExb8U=", -211529019), S.d("OQ8sIycO4zAo9MOgBuIlup/HXpEVZA==", 1925560047)},
         {S.d("iubmiWdJ5fcquszFtceySOE/0xyzS80UVcZOg3SQSGCm23WW", -877072407), S.d("KrLEwetjnoigb9Gszoo=", -735351821)},
         {S.d("WG2oOQytpaSSz6FeT9aBgqnzDC+69HcBDj8kFcrCqKc=", 1095622503), S.d("AZlbpw8kod+hew==", 1102372503)},
         {S.d("J1mYfot4NQsyGYyRJRNfPolqr8XjTdgNx81OKRhi+/zwXDwhQrrnXvLGwVo=", -1857703609), S.d("Smuq7aByrYO4Mx4V6ebi4gvLoxK7GffJtRyi6y+KyKk=", -306917919)},
         {S.d("yTI6/X9lSV3znN2n3NEEyrUzOr+LL229CaT9xuZWlN+t+w==", -237278378), S.d("084qmk+5BcJ7r0IgJBc=", 1197850049)},
         {S.d("sD/FRMyGzVrNvZd4ixPBCvMTvUwDXmKz6Vtv+bt9IKghDg==", -698638079), S.d("2kJyHWPJlKHG48j8bPtYt51wEGbzqA==", 2084345775)},
         {S.d("3R7HU8lfMXfS/RlnazyyKvENsLTG9pDs28Jjb3tiMHmuVQNT", -611729139), S.d("n5croauD/PNT4b0Sp1xFWeVa0gts62sM", 896452711)},
         {S.d("n8nadik1FRRh2L030zbYs8KMeIV2O+VxAbV2Lq46eGuf3BpXeGaAyg==", -1721623309), S.d("nkMPZpOUKxXhuc5LQnW3LulpxLMa0jWRPwENijGL", -2032556322)},
         {S.d("ocl8BbNYSKf7Qc5bYieXKyGMR06VDR1oPU5Q82xw2+YF8mISP8SIDA==", -922450200), S.d("0JTjG5orrp9lrNZyYBnFfQ7VVFj7gJly", 403534059)},
         {S.d("LhXda7pHg5D8SGer+hmvWPSCqwJIy+YnqPedppLLI21SjGXV", -1442349346), S.d("eBSjNuqCco0a0mQR", 2099856436)},
         {S.d("uDWAbtxNxMsHZ54an+bN4+8RPQwLvrd9Zc38uB34", 1596167162), S.d("tCvLuuG+", -391528866)},
         {S.d("VRtJcfNpoZ20Yvt4oU/ROohdIOk20RmRUlDV7kb/8A2hkA==", -1023856806), S.d("Da8cVUg0nfjPYDEqBGx8MQc7+q23L7ky", -1666814565)},
         {S.d("PHtRYKPlCQ16NUuQCvZBNCDLYmNSimjqr2QAA7GuSyaBG1n+Q4Y=", -2052571618), S.d("3pUO1WlF4v9+7j2UThtPaIbc2N6+9pkaiKBZ5A==", -1928953090)},
         {S.d("XA49jovRdk0+8YR/hFWm9G9f++i+S/PDHePicvmKrwNiO2hjzu4=", 1008038923), S.d("1d8EsCWkZ0/viNiGDteQMqmczKQ=", -1089381816)},
         {S.d("k9L4/vkRWLHrUeJkIYUqbyv8xTS6xfFPf9NqCFrPc9RLFw==", 1396241740), S.d("p9DLwnj5xpGE7Wk+RMI6abiDR4qLow==", 1751119616)},
         {S.d("WzuDLV8FJtuJtO2lSSYhw4b91lB/qWjAwiTTAcxjfQvkT5Gl", -131109613), S.d("vfpDgAkrLFUhgRjhBXUbtNlxRHM=", -343368417)},
         {S.d("O9Duc4GU1tPzhSWHV6vBXf/+/ImSJw2UKCEwLJbwO8z82Q==", -701841363), S.d("VF/XFlNQ6FuKyRnCuUXsoilG", 261274512)},
         {S.d("o07s6IFOsd2W6r0gOKt5A+CjYkgTYL/jhNTi3aRCWOL5POcqfxTi+qWj7dxXw8AFfKI=", 1712387527), S.d("k0bEusccmyW7pjAeAz16OvNzEKGbzWxusLlzxA==", -1306031787)},
         {S.d("8tGmVsS6u22KmHfncuGdJgUC/6q1kQ==", 1686990320), S.d("jsKwYv5bR/MnGDQ2IQ1uuXVtprM=", 444697109)},
         {S.d("Ozyo6A6h9+dEZVqI/zAK27syU4i6TrIdcUBOHPAGPksTCOluOdZ7f+ln25YB4g==", -1897046876), S.d("uhmRrRiz0XXQl+kQcW6uzbome1/Ihtb/AlU61A==", -1860977321)},
         {S.d("MSOHMcOA9LQknEEwqbaNWcfQ8cdbTFr9ELekLkUyMASOZgus", -1880583842), S.d("TIhX+6/H7+cg1GGu9JKltTbO", -2087709767)},
         {S.d("98qJNT2L5Zs1jplvas54gbchg5OdtJXjinPQvw==", -1473042813), S.d("yUKyNMig16o=", -1944193047)},
         {S.d("JFwa2EgqOE+vHO51vDDLJWatpqF+VNOOAIQ24TOmeho=", -379283156), S.d("QFHGHI/aN0k2ZBICW3/csRk+", 1584256296)},
         {S.d("beB8QfYCbfs/35fYQCiTEOPQSwyUvxZJ51+FuRAj5nz1mx/Y2Lc=", 1390039308), S.d("sn9e9NMIf6+lXEaaoVKa2kwr4whXAEgo", 1270389650)},
         {S.d("vqavlXB/Mr/UGIhTdhHgRJr8kDPTAQkvMf4=", -2097374833), S.d("CmT2I4dBMDJUGoFn", -1043078505)},
         {S.d("dIhCO8tS2xN3cmpLFD4CDryA+t9FRA==", 841992296), S.d("9yWEoHXmShM=", -1219984329)},
         {S.d("1Qm/3JJQqZbxkNvgI/IJ8k2TRKngj1N8qElZEQusJTA=", 1862966037), S.d("YlOZsjMwieELmsN5pDL8f9Q4", -1467682809)}
      };

      for (String[] var4 : var0) {
         SHORT_LABELS.put(var4[0], var4[1]);
      }

      PROPER = new HashSet<>(
         Arrays.asList(
            S.d("O2E8WVzJYXxVZw==", 1458963514),
            S.d("Oo5D6H8+oXceyRopDvU=", 670765830),
            S.d("A+M1n3tHoD60Nw==", 1648984755),
            S.d("9V7mZNdH", -317777462),
            S.d("Ry/TmUHyCXZA9b9O", -591527985),
            S.d("+I4JYUpegDArUA==", 1050055829),
            S.d("qvWmmvE2Tc9xFmYb", 1518659354),
            S.d("aHQ38lxz1iS8+6A9j38=", -1111281338),
            S.d("lAyMhsTBd/Ui9ZOH", 903545235),
            S.d("D34Yha3sZO0E3O8a", -1234672310),
            S.d("T/I3WfIw", -1495242931),
            S.d("d6OQslVIVMw=", 1666028024)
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
      void draw(C_23014920 var1, int var2, int var3, int var4, int var5, int var6) {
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
      void drawModern(C_23014920 var1, int var2, int var3, int var4, int var5, int var6) {
         int[] var7 = this.layout(var2, var3, var4);
         int var8 = var7[0];
         int var9 = var7[2];
         int var10 = var7[3];
         int var11 = var7[4];
         boolean var12 = this.profiles.isDefault(this.config);
         boolean var13 = inside(var5, var6, var2, var3, 18, var8);
         if (var13) {
            hoverHint = var12
               ? S.d("mNnLTwe43FTJ9yS2kA5UhNxe5eO7qRuAnN92CM2IbW596krguRUXRjaaNH/ioeOPdsOOLx8F2DAu4xVw08GtYCu/4g1XX9Qg618=", -255557108)
               : S.d("EZ7C1aVDL8eTZJCchH99RH8TUxkJafviTCbie5sicCN70xQrko1zYYqH5faGzgavrvyNiFCFt+Y=", -469437065);
         }

         Draw.icon(S.d("AnrzIHmiD0In5g==", 2059494167), var2 + 2, var3 + var8 / 2.0F - 6.0F, 12.0F, var12 ? Theme.ACCENT : (var13 ? Theme.TEXT : 1728053247));
         int var14 = var2 + 22;
         int var15 = Math.max(24, var7[1] - var14);
         if (this.renaming) {
            modernField(var14, var3 + (var8 - 18) / 2, var15, 18.0F, true, false);
            String var16 = this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("SHA=", -1609449423) : S.d("dQs=", 1149148037));
            var1.m_27673420(fit(var1, var16, var15 - 12), var14 + 6, var3 + (var8 - 18) / 2 + 4, Theme.TEXT);
         } else {
            modernLabel(var1, this.config, var14, var3 + (var8 - 22) / 2, Math.max(20, var15 - 2), Theme.TEXT);
         }

         boolean var18 = inside(var5, var6, var9, var11, 46, 17);
         if (var18) {
            hoverHint = S.d(
               "CgYhOdYanu/mKOTdPgacZb88LQnWJQwTF0cwhaHqoHIahtKxthKf/qBHo7fzVupRARFEZFVhR1G40XSTKH7xs3KbJOdqBWW9IJvG1ugEvG4sjMxs6JGG67qcNcgLkHoSa7aeSEsacV0pycORsu7zNTnK",
               -1333493426
            );
         }

         modernField(var9, var11, 46.0F, 17.0F, this.listening, var18);
         String var17 = this.listening ? S.d("bjCaW74+", 1074558625) : Setting.Bind.keyName(this.keyProp.getInt(0));
         if (var17.length() > 6) {
            var17 = var17.substring(0, 6);
         }

         var1.m_27673420(
            var17,
            var9 + (46 - var1.m_09235706(var17)) / 2.0F,
            var11 + 4.5F,
            this.listening ? Theme.ACCENT_TEXT : (this.keyProp.getInt(0) == 0 ? 1728053247 : Theme.TEXT)
         );
         if (ClickGui.iconButton(S.d("4+XlVuou3WU=", -349180819), var10, var11, var5, var6, -922746881)) {
            hoverHint = S.d("ij2he8BtS/I=", 735757203);
         }

         if (ClickGui.iconButton(S.d("YQ5hoq5wh4g=", 313333099), var10 + 23, var11, var5, var6, -922746881)) {
            hoverHint = S.d("BFtWpb+7L+eER1sYixHWDqx0dJphhr6QzTmNRta55X4z4yoIQHqd5waKDGGmK9ZKODCXKObqE1DuZee/", 411464164);
         }

         if (ClickGui.iconButton(S.d("NAshoq6vOom3jTHS", -1823445024), var10 + 46, var11, var5, var6, -922746881)) {
            hoverHint = S.d("fEGLYSNqoiCJKwJr", 1638404450);
         }

         if (ClickGui.iconButton(S.d("hcHOKSOXLqlzw1MJ", -942829176), var10 + 69, var11, var5, var6, -43691)) {
            hoverHint = S.d("WsJEih29wBidxnka", -1337914499);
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
            ClickGui.configResult(S.d("vbM207ownANmvFxYrv0=", -771369331) + this.config + S.d("xlg=", 1726086294), this.profiles.load(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 23, var11, 17, 17)) {
            ClickGui.configResult(S.d("22wOfGinXu3oqF7y", 1126232595) + this.config + S.d("h94=", 1902001624), this.profiles.save(this.config), false);
            return true;
         } else if (inside(var4, var5, var10 + 46, var11, 17, 17)) {
            this.renaming = true;
            this.buffer = this.config;
            return true;
         } else if (inside(var4, var5, var10 + 69, var11, 17, 17)) {
            ClickGui.configResult(
               S.d("dqhsOgGXUSeD4wltZbf3Zg==", -2079231367) + this.config + S.d("JBk=", -1750203249), this.profiles.delete(this.config), true
            );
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
                  S.d("H7E4pAsRAIwc7JJHl4htZQ==", -1396334559) + this.config + S.d("8vfbhGfqROk=", -1843230182) + var3 + S.d("M/k=", -244142395),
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
         super(S.d("74/JruKWTKyeXdeK0lY=", -1699613800), "", null);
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
      void draw(C_23014920 var1, int var2, int var3, int var4, int var5, int var6) {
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

      private void toolButton(C_23014920 var1, String var2, String var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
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
      void drawModern(C_23014920 var1, int var2, int var3, int var4, int var5, int var6) {
         int var7 = this.btnW(var4);
         int var8 = var3 + 4;
         this.toolButton(var1, S.d("ljeGQzvKtwJq+mJLW7PIZ733nZA=", 1196088271), S.d("iOa8Bv4V5LJSbZR3LyU=", -107010867), var2, var8, var7, var5, var6, true);
         this.toolButton(
            var1,
            S.d("eltseszwsGigtNonyGGio7KUuNCZ4ZlPNiCmb0PKM6VgVzrk90TEeXTBLC2odPkXpMijGbsD5ywM9LQmc9U=", -1547468508),
            S.d("AqfhHYD9X/5kpeSRGHU=", -1396829363),
            var2 + var7 + 6,
            var8,
            var7,
            var5,
            var6,
            false
         );
         this.toolButton(
            var1,
            S.d("Bu2B9wl6tZDBirTWlrCboS0a6fDHfPmr69aw46zJobfwwHnxi0Cry4qF9soMYA==", -166020420),
            S.d("yui8eHJs", 420306160),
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
               ? S.d("tovWGyQXNz6UIfmwGZncYkddiocYOYWL+jZKLcuI", -1329957007)
               : this.buffer + (System.currentTimeMillis() / 500L % 2L == 0L ? S.d("Jzw=", -1904660731) : S.d("P1s=", 1750758136));
            var1.m_27673420(fit(var1, var11, var9[2] - 12), var9[0] + 6, var9[1] + 5, var10 ? Theme.TEXT_DIM : Theme.TEXT);
            boolean var12 = inside(var5, var6, var9[3], var9[4], var9[5], 18);
            if (var12) {
               Draw.roundGradient(var9[3], var9[4], var9[5], 18.0F, 5.0F, Theme.guiStops(), 204);
            } else {
               Draw.round(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1073741824);
               Draw.roundOutline(var9[3], var9[4], var9[5], 18.0F, 5.0F, 1.0F, -1862270977, Theme.guiStops());
            }

            var1.m_27673420(
               S.d("NAV0pt0NXMueZxYo", 1191815789), var9[3] + (var9[5] - var1.m_09235706(S.d("Fb0h1rzj9rP4og3i", -921740668))) / 2.0F, var9[4] + 5, -1
            );
            boolean var13 = inside(var5, var6, var9[6], var9[7], var9[8], 18);
            Draw.round(var9[6], var9[7], var9[8], 18.0F, 5.0F, var13 ? 989855743 : 855638016);
            Draw.roundOutline(var9[6], var9[7], var9[8], 18.0F, 5.0F, 1.0F, 687865855, null);
            var1.m_27673420(
               S.d("C0GWkaj8KwNIZiQI", 1861153368),
               var9[6] + (var9[8] - var1.m_09235706(S.d("NUjnbroaQkTD6JoC", 1524330855))) / 2.0F,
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

         ClickGui.configResult(var2 == null ? S.d("Zzru979C/MNg0g==", 1266865246) + var1 + S.d("YOY=", -1321450704) : null, var2, var2 == null);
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
