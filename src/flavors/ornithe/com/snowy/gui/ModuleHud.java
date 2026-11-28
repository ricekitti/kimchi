package com.snowy.gui;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_14999373;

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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import org.lwjgl.input.Keyboard;

public final class ModuleHud {
   public Property targetHudProp() { return this.targetHudEnabled; }
   private static C_23014920 adjustNoticeFont;
   private static C_23014920 adjustNoticeFont() {
      if (adjustNoticeFont == null) adjustNoticeFont = new SmoothFont(SmoothFont.sized("Tahoma"));
      return adjustNoticeFont;
   }
   public static final String CAT_ARRAYLIST = S.d("KqsSYt/0odV/RcMBvY3EOiG9", 1485390622);
   public static final String CAT_SHOWN = S.d("EcpLqTRLlUrCV3fRrxz4Z6TgSPJo/MW+aWzSpG0XdJEVhw==", 304309244);
   public static final String CAT_NOTIFICATIONS = S.d("/KGj14LqxsAPTZ/yDcJDNmXNaBm9qmZMzXU=", 1290707525);
   public static final String ARRAYLIST = S.d("E5C/CJ13ikoNyjN3sIRi/5m9", -299648750);
   public static final String NOTIFICATIONS = S.d("X+wgM24g1Z6qSDId5OE6I3+GrKkJjoqY3RY=", 2070497846);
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
      S.d("rkMxN5sahKx40rsi2XeKWSmFKT7zYg==", 1354161874), S.d("z0Szltr/mOgDa31CB69Fmw==", 1900529634), S.d("5TJ4psGpJgK9Fih0tWo1Ow==", 2119611908)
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
   private final Property targetHudEnabled;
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
   private C_40996800 adjustTarget;
   private long adjustTargetSeen;
   private float adjustHealth;
   private final List<net.minecraft.unmapped.C_88708284> adjustItems = new ArrayList<>();
   private long lastFrame;
   private boolean quiet;
   private final Property chatPrefix;
   private static final Set<String> NO_MODE = new HashSet<>(
      Arrays.asList(
         S.d("3UPj4+DLRfEZUNpotu8=", -1605233365), S.d("1geKxsaJ7fbtQVBJ1qPLghXpzeN6ow==", -1802272827), S.d("yPCw1/KdgyCv1OqxXTLdylyBMC8=", 22371034)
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
      public int[] previewSize(C_23014920 var1) {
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
      public void drawPreview(C_23014920 var1, int var2, int var3) {
         Minecraft var4 = Minecraft.m_20213497();
         C_43718703 var5 = new C_43718703(var4);
         Theme.apply(Snowy.instance.getGuiConfig());
         ModuleHud.this.drawList(var1, var5.m_39119333(), var5.m_16103615(), ModuleHud.this.previewNames(var1), null, var2, var3);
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
      public int[] previewSize(C_23014920 var1) {
         float var2 = ModuleHud.this.noticesScale();
         return new int[]{Math.round(ModuleHud.this.noticeW() * var2), Math.round(ModuleHud.this.noticeH() * var2)};
      }

      @Override
      public void drawPreview(C_23014920 var1, int var2, int var3) {
         Theme.apply(Snowy.instance.getGuiConfig());
         int var4 = new C_43718703(Minecraft.m_20213497()).m_39119333();
         float var5 = ModuleHud.this.noticesScale();
         C_37925375.m_55305366();
         C_37925375.m_36201038(var2, var3, 0.0F);
         C_37925375.m_77345436(var5, var5, 1.0F);
         ModuleHud.this.noticeEdgeL = -var2 / var5;
         ModuleHud.this.noticeEdgeR = (var4 - var2) / var5;
         ModuleHud.this.drawNotice(var1, var4, new ModuleHud.Notice(S.d("kWWP51XJCVzfgM59QhKeFA==", -2036356895), true), 0, 0.0F, this.hudX() > 0.5, 1.0F, 0.6F);
         C_37925375.m_23590488();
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
         ? S.d("ay8tBf4eBbRj5SZZTLevDXQ6GwsCb4LbSvVmzxTd", 2134568618)
         : S.d("cfL3Wq7ybS5rQTS1pS/4NwRY/dc=", -65143630) + var2 + S.d("i10=", 1400234176);
      this.notices.add(new ModuleHud.Notice(S.d("o7zi59fUMmWasKu+N/RAhQij7a4M0nD5BYc=", 1953525878), true, var3));

      while (this.notices.size() > 5) {
         this.notices.remove(0);
      }
   }

   public void quietly() {
      this.quiet = true;
   }

   public void configLoaded(String var1) {
      this.quiet = true;
      this.pushCard(S.d("9Dq09ev6EDWZoCvlXdZrDYfXm3dqhyv51+4=", 2003311959), var1 == null ? "" : var1, true);
   }

   public ModuleHud(Configuration var1) {
      this.configuration = var1;
      this.targetHudEnabled = var1.get("HUD", "Target HUD", false, "Show the OpenAdjust target panel.");
      this.listEnabled = var1.get(
         S.d("YjkTFGlzTmNGQ91HAvliYYte", -1419029682),
         S.d("DQCO+5Y5YYnW7DOsBFo=", -271366121),
         true,
         S.d("xdzAFNW/9ZNhuJO+NWs+gpWK3HEXxusY7PiT93mjAlAKiOVvmYga1PRWXfhi6ACmVjPkKA==", -101371695)
      );
      this.listColour = var1.get(
         S.d("fXtdEYE7sL8o3b9b9n08nK/V", -1479081393),
         S.d("2PL664A8OEJzJr5N", 5067336),
         S.d("G6uk89xz5F6i5jaxwpE=", -1065747209),
         S.d(
            "EJ9JRwN8s/N3zl066m8ptQTERs0Hz3p+jQvU8NlVMIlpA7CLuTwz9AP4CE6O7tQ6ZEq4OH2s3jHwnKnEpwZUMK272hw4fQwR7HdmgVNI/T25GdcE9LL0MlivV5LMKWir2gctTN8MUf7I+/UMOJqZ2wkLh7irghxxCTFUyEPGvnTRFo0Xryn41FNtDRGklKjX9WU5Ytd7mHYtH82KNil333DZkHcxHms31DaFdE+DhtRiDy6nfEJgP3G9jzm+tnzKwRuBKg9cCJ2QZ5KBlJM3a/1opDqcXwo8hjrVDe6TPfFjgQomtmSHIh6A8ciDgaw6jXAXx2cfAXpCK+/1MCJII5yG0o0tRg==",
            -875208924
         ),
         new String[]{
            S.d("N/+HKoW/gk5NMIwmrhE=", 1873963931),
            S.d("AXEeOy1v1WS1Iw==", -336292191),
            S.d("tvlw5i0XaMa/Yw==", -539602733),
            S.d("BZa5K5K1FWu3ZfWL", 1347875370)
         }
      );
      this.listCustomColours = var1.get(
         S.d("mTPTiJC9N1K97Gs9UL3Uqi3X", -763121346),
         S.d("UQiezwZ6vfWz3FOzZGuYS1ubgkdpo9B0bk4mJA==", 2144739137),
         new String[]{S.d("VFldCz1WA5NCmgW7ANo=", -1609103342), S.d("xcycc4XZHXQR03yUI9c=", 626462967), S.d("73khWRpfPl5SXQnnxCo=", -1939148611)},
         S.d(
            "0QIWfZeOKQ3/P2lyHHH6vmXsAtSAYCbkWwUCvqE6vcsV1a+x9S47QMdC2NSBlce6xRxEQLUHptl18Ba7Z95ehUr0aAwK8sgDkNQDcQJ3/0jL+t9Ng00XYY85/HbpUQoOc+7VIDBLSHJtZ9TnQjycrQGQKucpotvRcdjLuk9hoiaDc0JJfkFjOVeT",
            1690647599
         )
      );
      var1.getCategory(S.d("Y9XRcbJxpqFEAeNdmWT55sfj0FSEEbDM/ZfXhLpwnxwPEA==", 705751861)).remove(S.d("9T7t1OtzPho5DPnlgv/nCf4WqyPlOsUC", 1086666572));
      var1.getCategory(S.d("fhIVFq+HFVz+4XOTDfrFyYor/NlrCJ6zukePilVITtoXsw==", -559874847)).remove(S.d("VWnpetYBUlWTM4EeGCpSEKQZD0/0Sw==", -1402946308));
      var1.getCategory(S.d("gR3f6k5bsou7b/OnC9hI5uLCfPFdXOF8h3flENw7nUeK0g==", 728221246)).remove(S.d("xpCdCOw0h+EMMvGXNmQ=", 364628781));

      for (String var5 : new String[]{S.d("XnDWgVDGxzATWtFZ1XotCEQIN3k=", -1379793478), S.d("8u4yFlGipOtwsDAl", 629150336)}) {
         if (var1.hasCategory(var5)) {
            var1.removeCategory(var1.getCategory(var5));
         }
      }

      Property var6 = var1.getCategory(S.d("PONfPk3rrBzS2tnZIIRybBvf", -12748208)).remove(S.d("ZfMScvZYJtn7IGrXuZ3LF5aT3BM=", -1407977551));
      Property var7 = var1.getCategory(S.d("KS4+JCPnE56nzwJA/ks1K48Q", -171164441)).remove(S.d("QDZtFTcRbztR2/K1KL0raMrPOWHJsn6IBn52fFxDntnQQj6p", -303802424));
      this.listRounded = var1.get(
         S.d("pxA8OKESizWQ+q5YGedA2imM", -1651636846),
         S.d("N9/LVHr46B87bNsPM8Y=", 937156888),
         var7 != null && var7.getBoolean(false),
         S.d("0JoldSxk5QbwfjQTwxqID89ca4yk4vDOzay7fO0Gm0w=", -726795755)
      );
      this.listRounding = var1.get(
         S.d("3JXa9kB12zH1C5U1LrjiG9Vk", -952338866),
         S.d("8FMMp/uariSXy4YmRchTxA==", -26630823),
         55,
         S.d("JR5v7wz1VBpCBkihmhmwKKCfh7qCfQBtqyngnLOoGOX5E2IRqbj2sq+kBjdTFg60v8fhQEmH1bHhbrxvMWWxmcKkU2IuT7L1agpawQ==", 1156810274),
         0,
         100
      );
      this.listStyle = var1.get(
         S.d("jH+3uux7Pb5/e8T9jK+I2ktI", -1611455547),
         S.d("yB4VnFeDSIzZ2A==", -1429546646),
         S.d("QoDhaJotZr+bqQ==", -575900026),
         S.d(
            "mEg/T1PZkkYjTW3tF1bQe8+C5VbyIsGWAx38schQ38hGOd/4frcYB/9JMS5qK4FjeawAATds8yw913+babhsipEgT7p65QR6iwhTEjqSO0sh6iiSvlR3Ht4NgxncVlIHRY+T72gVCUEj9cJOSO9ZhoJGrJv9BX6TBeq11T6ooPxWJ82bO46+3qpUikKkbebs65AJDnEhbHrPKShlksUpyKuiepw8Iznmhh+9Cg3oTSldcX01VY8XVT7xBwsTjMuUvZX609wT3BX2U1QpyUL3x1Jy9IGHPEcblnmiN8yLcltZxRn5Hw3/iDWXXxmcOCMniWELdgstrNY4VSXFGVxp38IC38/ElVRp",
            -1702501730
         ),
         new String[]{
            S.d("4f/RLGDkEh3JVg==", -858136495), S.d("mUAjdyga8MM=", -655465207), S.d("VeC1BnqL9yak0A==", -337299413), S.d("ztabFIG96QKMtw==", 123283264)
         }
      );
      if (var6 != null && !var6.getBoolean(true) && S.d("u/X4i7ngVqi9gA==", 1343410992).equals(this.listStyle.getString())) {
         this.listStyle.set(S.d("8ur9NI1U9tw=", -944266340));
      }

      this.listSuffix = var1.get(
         S.d("yF+Lfb3tQ9nipTKDEPAWW4yM", 1611863156),
         S.d("I51J7G9CBmLeoksf4mLN5h5n", -599123273),
         true,
         S.d("cPr8C5vaSNexdB6OrZB0c8Q7AzmUcIGeVaCc/VQAKFvonScrlbBWnrLCq+wkJMCBHccqYiMOCDwYxW1HaZFyweKZPPoeMKQd0fw=", 1945201272)
      );
      this.listSpeed = var1.get(
         S.d("bwteIgWI4IoHX9cNybglLkc2", -1462870190),
         S.d("SJrMKmAKC2/uLyVUaS1BWnVzgOM=", -1778609212),
         100,
         S.d("s+SGpwh1bHVIHyxu9BrUvV0JlgwqaOthicBtysFS9cg1be1Sau+6U9vOvQDF1wHr6OyPPuMeFvo3aitT", -755763201),
         10,
         400
      );
      this.listScale = var1.get(
         S.d("iPmbvFyjHLdXzz3MKb2s6+MD", -1391132508),
         S.d("xSnapkxDcyivZw==", 41622152),
         100,
         S.d("+aJI46uCwzxczHxww/ZFEvkXydK2kFHoz8uSkg==", 1549803038),
         50,
         250
      );
      this.listBgOpacity = var1.get(
         S.d("003v0vPk6VdED++CBRn5sazm", -322478605),
         S.d("HNILRmqUScZ4WisugXFLo0GNavKxd56Ue3CV1JPm8/06SkGs", 1725683351),
         100,
         S.d("p9IfLnHzUy0zzwt6yJqs/n0PwI2UTlAWlQOyWJNn2aw+9S/NwLn3+uakCYReSbg0FQcNXsh1/s7hYBu5w+SEnPTe01jdaND6TIdwTKjR", -51700864),
         0,
         100
      );
      this.listSpacing = var1.get(
         S.d("cAk7ugT/pOEo/pQ8Fj0MqQPp", -547311930),
         S.d("JRnHzffqTvycg6l5TexIIC4z9uwsrKJJ", -1075305435),
         0,
         S.d("VQ0KdS5xsEDI7eSG4WeRpiCg4m1Aag+zUiJs/V0MSSO5+DKwrqiY992oPC4nPZTyysp9YgWDdPYqmFGn", 377301472),
         0,
         10
      );
      this.listGlow = var1.get(
         S.d("Y5xAl8Ip5S0wia8qxNGNVJLu", 1929183057),
         S.d("G6tWGpI4i84=", -1399349721),
         true,
         S.d("LSD06wviXKIjOvmFFbL9du88Ofa5B8fp8hucOpnpl0AnaFayLomISF433sd7lxGUycr+m7IP7kkjMwaMKicRhznEVm8RzpWel/IoHgbSUfx/9pFnUwdKhy+pqVcwvKWbfMs=", 72558834)
      );
      this.lowercase = var1.get(
         S.d("srrdDF5COO8tyj0FdFJIg8Rb", -1648891073),
         S.d("cgG4GdS2pFsJzAngJOs62O07", -1471215586),
         false,
         S.d(
            "Ch8fPAAgTDvJYF7/Azb/94bIREA5ZtP1Py6eUcd+1I1Ch0pTd+/bJBLD/ZRCrqSGt3/h+CwhbzPxt0x0sequYEx/1Yan8HoCy7sYDcUJA4f2ydKfx6N5WfF1RkVYiPqirjgiiXqtOJg=",
            1096721911
         )
      );
      double[] var8 = corner(var1.getCategory(S.d("DOZ3XuV81uRx0nJWCvfGWaRj", -1303745328)).remove(S.d("NDhf74eUfR3gFKqOYqWoNQ==", 1758976360)), 1.0, 0.0, 1.0);
      this.listX = var1.get(
         S.d("mcrF2PpBw0WuJNb7ycDxyZFg", 1277663882),
         S.d("Vm1BHKjChmh2gMEiItHN3tiQQgs5+khJ01Jlcg==", 1735623576),
         var8[0],
         S.d("vMGBr+l5xFy2aKzNppgvG7OWx9/qVTW0xSfxn5FvR6dp76z9ToxjuT1Pl4M4HF/yV3Dotf7hoRrvzCgrCDGiW8wH8ZScJp+dmMIHvg==", -468250903),
         0.0,
         1.0
      );
      this.listY = var1.get(
         S.d("ziUtzYpTSJDhrJxSmvygxA9P", 128648198),
         S.d("RT+JjtXIrUaCalwgJ47naFcxVtKWIitf90TkIQ==", 1835245162),
         var8[1],
         S.d("Ppngwnd/0p8jjaUlbUJOLCF2CKNzvAPWpYHbCFnxqeA7iUzoLEUbHKfMAtyAJmStJiGwAyK815HwbRTb5aSEu50l0bSxEU/x", 2051595457),
         0.0,
         1.0
      );
      this.listX.global = true;
      this.listY.global = true;
      this.noticesEnabled = var1.get(
         S.d("PyYpdxRtJaMQZ8KqqdQd4SF6SlZyROWCAUg=", 102104813),
         S.d("fEdgKy2JMN1XKvuQJWk=", -769787134),
         true,
         S.d("Qu1gDqaHJxsd18EXK6fyY3t84Ae6rlSqAB9jag/YHVdJbIvnYfW+RqVaISj+9ofT8xvQAa5eXPuTLz+LmA7t+GW4", 1847441084)
      );
      this.noticesStyle = var1.get(
         S.d("WsuNUJuUSgQZiz/Ufu3Q27ueEPSlXQ6xIeo=", -1905374627),
         S.d("E3MN53QaSf/JQQ==", -637700060),
         S.d("C83sizMcyLvvIbU1", -2016072188),
         S.d(
            "LFxR5gPiKSa+DVurgUqKbWc8ic/6R4YIKpLvOFcXkWezYVR8vaif2vUXnFBsrAtBMy8DtUMR+/zV+GJPxiWD5FYLGyh61DHq2TjPqtUc3W1ZDa/r3N8hompbnY3Xn0BxkZwHU7TJbiVwWnzurACZkN2E8wcYu9XyerZXWrTdhISmCJ+z7adFLF5FHFg=",
            1232897240
         ),
         new String[]{S.d("2vbjJpEfsfWmCKmN", -2035044941), S.d("iMZZQfN+3W0=", -359228990)}
      );
      this.noticesBackground = var1.get(
         S.d("QMDhIDwOLL7olVdTlCIXHr2ya5qSIqmbxZc=", -1703002055),
         S.d("Ktrd5mPEQuhskezYx5d2ZjG40Gc=", 2051369701),
         true,
         S.d("L/FuJ0AiT9hxI6E80+dqdiUQCYHWRoomKsUr474tguXHpe1qLVFrK9j4tOSRMB15IuPgaoBfSQ3zkQ==", -162909242)
      );
      this.noticesScale = var1.get(
         S.d("H24d8qSza+8IjG0OtYRritbK5qWRb/89rKc=", 1426567294),
         S.d("2gR2mkUOpmwkGw==", -855878569),
         100,
         S.d("oAYp4Z9Z2jzgcfkWFwXFNGg3mcentiDck4o4K+GeqHy7402mt+2WY8lDSqo=", 414482830),
         50,
         250
      );
      this.noticesDuration = var1.get(
         S.d("0gmdhIMFAP0d+Lst4gyaOH+RKnUW6SSMF48=", 1986505470),
         S.d("ubdaA/CpnzC9fxsvyGZNJMQ1sQqBN7j4uoW1WDSB+lF1BYOF", 696321380),
         2.0,
         S.d("IEr4z8ORRg/3dcDLI7QsClWWH0GQWQIRzpGvIoE01pAXL+pxdjMjVqkPgPmbIhacOre90ARJ/UNisakZ", 574526685),
         0.5,
         6.0
      );
      this.noticesFollowList = var1.get(
         S.d("RKRFihW7SMA7UyzqEztaJ5EObgC3Sk+/5w0=", -521030412),
         S.d("8HtESsD6PuHudY95xXf/e2CU8ElOZr5UFskWCEVMu9mOJdqYbzGvEgKscYVD6V6OJnBWSvtd0F5R9rndpsyo73W11dI=", -417919225),
         true,
         S.d("UnTGniopMuMFKzWIPOvJ5Ebfr+mC/cAmL7P9F7foyC+p4Y4Mw8SX7Y9zCHUAwW4g6DcIZvHcRL9QWiPD8AS+e3zrR3PoG+6BxiliRioIclcEfcVSAK9YkEtZP6R/hw==", 266814954)
      );
      double[] var9 = corner(
         var1.getCategory(S.d("fHUNEKmD8dwOE3AcGpCKrR3BUBWtL6mWKuU=", 1572895903)).remove(S.d("2tpC4BuwnPNld6avBdW0Pw==", 2089172197)), 1.0, 0.85, 0.85
      );
      this.noticesX = var1.get(
         S.d("c9uVzHgFDXVs07yttz8QNtuX08dW1Cehh/4=", 673935096),
         S.d("mIKs9ain1WC0J8WJ/qmmqEDYX2if2cZBKur0sw==", -1556883134),
         var9[0],
         S.d("DCt4qOcCvXy17e05Gi7oZBlcqBMW9nRqvKh4MEQp4vDQPzJQuDqfUs77ZRZfe2JtTvGTR0vvWSTwezPndbPAKUejlwZibl6i3diE0A==", -106454143),
         0.0,
         1.0
      );
      this.noticesY = var1.get(
         S.d("wgk/TjkPaWWBeCU4ZXBed6iaeNbNhNUjZVY=", -810228658),
         S.d("4688yBOQLp4rM68PqIpcJsmO1uEWi2k8h730mQ==", -822570568),
         var9[1],
         S.d("lyKkATqAFJkKR6vvD6D4kq5yBbyFeI5lr+EIo8nQZGD6roq9aXEaJNSbkUd9nZEQTBMErvi4yT9qNrOsDFKQNuBLn1EBg9p8", -118180114),
         0.0,
         1.0
      );
      this.noticesX.global = true;
      this.noticesY.global = true;
      this.chatPrefix = var1.get(
         S.d("TIqbMopAvR9lHAXCBWBpGEafIzrc9oKDt9E=", -613739646),
         S.d("b1pBvMsVmnrxMyPLrOh4Wc8sLjrlOw==", 315282414),
         S.d("9fcM57ooa80=", 2043083933),
         S.d(
            "SfLrLu+kYwc9z9POXgR50mGRjNZ48sUjL3ir7SdkgliX+dUBj1apMCUMr6/ZWitWCDwvflJqgj/wm9dQJsgJgtQNscPconP2lOAAX9H/SWDSkqC2AQb5y9CDmBVnNvcZC5W8vWM9cnIh1e4WvxWMqag3DGSg27fjd7nNDF9TzdP6/fi2DA/EuMRCCC+jMiV4XE9UeyuCCJr9IRsqhnpdPGyxM+4=",
            -1092971880
         ),
         new String[]{S.d("7nDY9X6pb1Y=", -466851332), S.d("caiYnYPELD68ug==", -22686644), S.d("aHmfGxchMLw=", -919650219)}
      );
      this.toggleChat = var1.get(
         S.d("i6WTumZpWZEotzLZyQHpUkCdEAMc7yjAMqE=", 131952931),
         S.d("vonNbHcGYSQ429rVxPYA8mDqZ/6ZHg==", -307541719),
         true,
         S.d(
            "q2al5bnh8l8jdnDtjJA4f+A4pSsKBemeSpHhAf4f7drntrolZiSX2Szn2SSKTIPva/EgOXNRLyMgVQEZ24h/ziF7OztCq6xzdrnzUlx8fnNN1UdSWg2bVMHHznlySv9s8VB3Pu4cjSE+6koPhcoPHT47EGQGLQ==",
            1443379946
         )
      );
   }

   public Property chatPrefixProp() {
      return this.chatPrefix;
   }

   private static double[] corner(Property var0, double var1, double var3, double var5) {
      if (var0 == null) {
         return new double[]{var1, var3};
      }

      String var7 = var0.getString();
      return new double[]{var7.endsWith(S.d("+JDa8JdJleI=", 65187849)) ? 0.0 : 1.0, var7.startsWith(S.d("0HYIzui/COYX3LH1", 1785527037)) ? var5 : 0.0};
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
         if (var2 != null && S.d("pb6yWKqk/4h57HUupvuYvUpD", -868229655).equals(var1)) {
            return speedText(var2.getFastMine().speedProp().getDouble(1.5));
         }

         if (var2 != null && S.d("8ghofsKgWf0X8gLf1VaHLYBbDDfI6aT3", 438433467).equals(var1)) {
            return var2.getAutoClicker().cpsProp().getInt(10) + S.d("/3otp3Mc4V0=", -1457133890);
         }

         if (var2 != null && S.d("+R3cYiBLa7NcEzeEEHv9LvpS", 581115830).equals(var1)) {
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
                        if (S.d("2sR7Gn8YnYh7qY6n", -2116977215).equals(var1) && S.d("cgE7rZ3DSKvFt9WZzkORYoVc9RUdzJGc", -214339631).equals(var9)) {
                           return S.d("1eNwH7iqoKs=", 195280639);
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
      return var2 + S.d("mQM=", 197451478);
   }

   private int labelWidth(C_23014920 var1, String var2) {
      Integer var3 = this.widthMemo.get(var2);
      if (var3 != null) {
         return var3;
      }

      String var4 = this.suffix(var2);
      String var5 = this.display(var2);
      String var6 = this.display(var4);
      int var7 = var1.m_09235706(var6 == null ? var5 : var5 + S.d("9vw=", 696951079) + var6);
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
      return !S.d("vaaPDz02Y78=", -304730534).equals(this.noticesStyle.getString());
   }

   private int noticeW() {
      return 145;
   }

   private int noticeH() {
      return 24;
   }

   Property noticesFollowListProp() {
      return this.noticesFollowList;
   }

   Property shownProp(String var1) {
      Property var2 = this.shown.get(var1);
      if (var2 == null) {
         boolean var3 = !S.d("LC8uNNfCde3y5fIOel+xSaaQ", -1350197063).equals(var1)
            && !S.d("U3FDkl14ftBDFp9AoUypBQX21jipeok6obU=", 214321642).equals(var1)
            && !Arrays.asList(
                  S.d("6N0wO7nD/AE=", 140230140),
                  S.d("JLmWT2DM9k8+TcUxhiEfF87uuQhuJw==", -59081523),
                  S.d("Cc2RLb/6kWQZ74MBwceliQ==", -299349659),
                  S.d("g7m/dzHj", -247196704)
               )
               .contains(var1);
         var2 = this.configuration
            .get(
               S.d("6PLFyR68rHLyMKAjrM5AlFdeBk2xQZZ6Fa2iWlSc4awkRQ==", 527615577),
               var1,
               var3,
               S.d("Ntlr1FwXoyUfWQ==", -2061993633)
                  + var1
                  + S.d("YFFWnE/U4mwhrLxBrKJ5ooQT856PfXllh8O0rxxyl1uohtnyGZYNhnuuAA7r7loddVJuJeLHnyWmjVXkVzMiyA==", 227701355)
            );
         this.shown.put(var1, var2);
      }

      return var2;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (injectWelcomePending && Minecraft.m_20213497().f_28396371 != null) {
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
               && !S.d("oEtVOcaLGFqcP4sH90fE3TngtT/dsnb/qUk=", 481706388).equals(var3.name)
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor) && !(var2.f_70816363 instanceof DropdownGui)) {
         long var3 = System.nanoTime();
         float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
         this.lastFrame = var3;
         Theme.apply(Snowy.instance.getGuiConfig());
         C_43718703 var6 = var1.resolution;
         if (this.listEnabled.getBoolean()) {
            this.slide(var5);
            C_23014920 var7 = Snowy.instance.getGuiConfig().listFont();
            List var8 = this.listNames;
            var8.clear();
            var8.addAll(this.slid.keySet());
            this.drawList(var7, var6.m_39119333(), var6.m_16103615(), this.sorted(var7, var8), this.slid, -1, -1);
         } else {
            this.slid.clear();
         }

         if (!this.noticesEnabled.getBoolean() && this.notices.isEmpty()) {
            this.notices.clear();
         } else {
            this.drawNotices(Snowy.instance.getGuiConfig().noticeFont(), var6.m_39119333(), var6.m_16103615(), var3);
         }
         if (this.targetHudEnabled.getBoolean()) this.drawTargetHud(var2, var6.m_39119333(), var6.m_16103615());
      }
   }

   private void slide(float var1) {
      Map var2 = this.slideWanted;
      var2.clear();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         Boolean var5 = this.lastState.get(var4.name);
         var2.put(var4.name, var5 != null && var5 && this.shownProp(var4.name).getBoolean());
      }

      for (Entry var9 : (Set<Entry>)var2.entrySet()) {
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

   private List<String> sorted(final C_23014920 var1, List<String> var2) {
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

   private int[] listSize(C_23014920 var1, List<String> var2) {
      int var3 = 0;

      for (String var5 : var2) {
         var3 = Math.max(var3, this.labelWidth(var1, var5) + 6);
      }

      return new int[]{var3, var2.size() * this.line()};
   }

   private void drawList(C_23014920 var1, int var2, int var3, List<String> var4, Map<String, Float> var5, int var6, int var7) {
      if (!var4.isEmpty()) {
         float var8 = this.listScale();
         int var9 = this.listSize(var1, var4)[0];
         float var10 = 0.0F;

         for (String var12 : var4) {
            var10 += this.line() * ease(var5 == null ? 1.0F : (Float)var5.get(var12));
         }

         int[] var43 = var6 >= 0 ? new int[]{var6, var7} : this.LIST.placeBox(var2, var3, Math.round(var9 * var8), Math.round(var10 * var8));
         C_37925375.m_55305366();
         C_37925375.m_36201038(var43[0], var43[1], 0.0F);
         C_37925375.m_77345436(var8, var8, 1.0F);
         float var44 = -var43[0] / var8;
         float var13 = (var2 - var43[0]) / var8;
         boolean var14 = this.listX.getDouble(1.0) > 0.5;
         boolean var15 = this.listY.getDouble(0.0) > 0.5;
         String var16 = this.listStyle.getString();
         boolean var17 = S.d("ZfnrIc7etlVbBg==", 602230669).equals(var16);
         boolean var18 = S.d("bL8pkYIVxbs=", 591547068).equals(var16);
         boolean var19 = S.d("/xgKMWa6tmfV7g==", -331023931).equals(var16);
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
            var28[var30] = !S.d("PkTSASrW8yy9zg==", 1707397034).equals(this.listColour.getString()) || !var17 && !var18 ? var39 : Theme.listEdge(var30, var25);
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
                  var24.drawGlow(var33, var37 + 3.0F + var1.m_09235706(var31 + S.d("5ho=", -1507351194)), var38 + var23, 1157627903);
               }

               var24.m_11445413(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  var24.m_11445413(var33, var37 + 3.0F + var1.m_09235706(var31 + S.d("aU4=", 735865843)), var38 + var23, -855310, false);
               }
            } else if (var21) {
               Draw.textGlow(var1, var31, var37 + 3.0F, var38 + var23, -2013265920 | var39 & 16777215);
               var1.m_11445413(var31, var37 + 3.0F, var38 + var23, var39, false);
               if (var33 != null) {
                  float var60 = var37 + 3.0F + var1.m_09235706(var31 + S.d("818=", -514690845));
                  Draw.textGlow(var1, var33, var60, var38 + var23, 1157627903);
                  var1.m_11445413(var33, var60, var38 + var23, -855310, false);
               }
            } else {
               var1.m_27673420(var31, var37 + 3.0F, var38 + var23, var39);
               if (var33 != null) {
                  var1.m_27673420(var33, var37 + 3.0F + var1.m_09235706(var31 + S.d("G+o=", 484467101)), var38 + var23, -855310);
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

         C_37925375.m_23590488();
      }
   }

   private int colour(int var1, long var2) {
      String var4 = this.listColour.getString();
      if (S.d("6PcErp37yvNd3w==", -859091537).equals(var4)) {
         return -1;
      }

      if (S.d("LTsglYfi9x/YNg==", 269763505).equals(var4)) {
         return Theme.listText(var1, var2);
      }

      if (S.d("w22O+pYnX9m4ATgM", -416926258).equals(var4)) {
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

   private List<String> previewNames(C_23014920 var1) {
      ArrayList var2 = new ArrayList();

      for (Tab.Module var4 : ClickGui.switchableModules()) {
         if (Boolean.TRUE.equals(this.lastState.get(var4.name)) && this.shownProp(var4.name).getBoolean()) {
            var2.add(var4.name);
         }
      }

      return this.sorted(var1, var2.isEmpty() ? new ArrayList<>(SAMPLE) : var2);
   }

   private void drawNotices(C_23014920 var1, int var2, int var3, long var4) {
      float var6 = (float)this.noticesDuration.getDouble(2.0);
      float var7 = this.noticesScale();
      int[] var8 = HudElement.place(this.NOTICES, var2, var3, Math.round(this.noticeW() * var7), Math.round(this.noticeH() * var7));
      boolean var9 = this.noticesX.getDouble(1.0) > 0.5;
      boolean var10 = this.noticesY.getDouble(0.85) > 0.5;
      C_37925375.m_55305366();
      C_37925375.m_36201038(var8[0], var8[1], 0.0F);
      C_37925375.m_77345436(var7, var7, 1.0F);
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

      C_37925375.m_23590488();
   }

   private void drawNotice(C_23014920 var1, int var2, ModuleHud.Notice var3, int var4, float var5, boolean var6, float var7, float var8) {
      var1 = adjustNoticeFont();
      String title = this.display(var3.name);
      String detail = this.display(var3.customSub != null ? var3.customSub : (var3.on ? "Enabled" : "Disabled"));
      int width = Math.max(120, Math.max(var1.m_09235706(title), var1.m_09235706(detail)) + 12);
      int base = var6 ? var4 + 145 - width : var4;
      float slide = var6 ? this.noticeEdgeR - base : this.noticeEdgeL - (base + width);
      int left = Math.round(base + slide * (1.0F - var7));
      int top = Math.round(var5);
      int alpha = Math.max(0, Math.min(255, Math.round(var7 * 255.0F)));
      int accent = Theme.stops()[0] & 0x00FFFFFF | alpha << 24;
      int darkAccent = ((accent >> 16 & 255) * 7 / 10 << 16) | ((accent >> 8 & 255) * 7 / 10 << 8) | (accent & 255) * 7 / 10 | alpha << 24;
      Draw.round(left, top, width, 24, 0, (alpha * 130 / 255 << 24) | 0x19191C);
      Draw.roundOutline(left, top, width, 24, 0, 0.5F, (alpha * 190 / 255 << 24) | 0x19191C, null);
      Draw.roundHorizontal(left, top, width, 1.0F, 0, accent, darkAccent);
      var1.m_27673420("\u00a7l" + title, left + 3, top + 4, accent);
      var1.m_27673420(detail, left + 3, top + 13, (alpha << 24) | 0xE6E6EC);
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

   private void drawTargetHud(Minecraft mc, int screenWidth, int screenHeight) {
      C_40996800 selected = mc.f_81460813 != null && mc.f_81460813.f_38514196 instanceof C_40996800 ? (C_40996800)mc.f_81460813.f_38514196 : null;
      long now = System.currentTimeMillis();
      if (selected != null) { this.adjustTarget = selected; this.adjustTargetSeen = now; }
      if (this.adjustTarget == null || now - this.adjustTargetSeen > 1200L || this.adjustTarget.m_09697920() <= 0.0F) return;
      C_40996800 target = this.adjustTarget;
      C_23014920 font = adjustNoticeFont();
      String name = HudStyle.displayName(target);
      int width = Math.max(80, Math.min(165, font.m_09235706(name) + 24));
      int x = screenWidth / 2 + 18, y = screenHeight / 2 + 18;
      int accent = Theme.stops()[0] | 0xFF000000;
      Draw.round(x, y, width, 24, 0, 0xAA131313);
      float health = Math.max(0.0F, Math.min(1.0F, target.m_09697920() / Math.max(1.0F, target.m_42484344())));
      this.adjustHealth += (health - this.adjustHealth) * 0.2F;
      Draw.round(x + 2, y + 19, width - 4, 3, 0, 0x8027272A);
      Draw.round(x + 2, y + 19, (width - 4) * Math.max(0.0F, this.adjustHealth), 3, 0, (accent & 0xFFFFFF) | 0x88000000);
      Draw.round(x + 2, y + 19, (width - 4) * health, 3, 0, accent);
      this.drawTargetFace(mc, target, x + 3, y + 4);
      font.m_27673420(name, x + 20, y + 3, 0xFFE6E6EC);
      this.drawTargetItems(mc, target, x + 20, y + 10);
   }

   private static void drawTargetFace(Minecraft var0, C_40996800 var1, float var2, float var3) {
      C_97147141 var4 = var0.m_55181026().m_00890679(var1.m_90846921());
      if (var4 != null) {
         var0.m_65924382().m_69671809(var4.m_29959732());
         C_37925375.m_94088189();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         C_37925375.m_55305366();
         C_37925375.m_36201038(var2, var3, 0.0F);
         C_29058632.m_83816474(0, 0, 8.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         C_29058632.m_83816474(0, 0, 40.0F, 8.0F, 8, 8, 10, 10, 64.0F, 64.0F);
         C_37925375.m_23590488();
      }
   }

   private void drawTargetItems(Minecraft var1, C_40996800 var2, float x, float y) {
      List var4 = this.adjustItems;
      var4.clear();
      if (var2.m_68650840() != null) {
         var4.add(var2.m_68650840());
      }

      for (int var5 = 3; var5 >= 0; var5--) {
         C_88708284 var6 = var2.f_29439708.f_52412003[var5];
         if (var6 != null) {
            var4.add(var6);
         }
      }

      if (!var4.isEmpty()) {
         float var7 = x;
         C_37925375.m_55305366();
         C_37925375.m_36201038(var7, y, 0.0F);
         C_37925375.m_77345436(0.5F, 0.5F, 1.0F);
         HudStyle.beforeItems();
         C_14999373.m_28358909();

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var1.m_84598725().m_28591838((C_88708284)var4.get(var8), var8 * 16, 0);
            var1.m_84598725().m_87954625(var1.f_21497584, (C_88708284)var4.get(var8), var8 * 16, 0);
         }

         C_14999373.m_94129982();
         HudStyle.afterItems();
         C_37925375.m_94088189();
         C_37925375.m_23590488();
      }
   }
}
