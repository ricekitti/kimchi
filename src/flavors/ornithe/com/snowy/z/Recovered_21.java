package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.Theme;
import com.snowy.util.Gradient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_38554624;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_97448347;

public final class Recovered_21 extends C_29058632 implements HudMovable {
   public static final String CAT = S.d("BEZZzmkwre47U2uVwNRBUngK", 522820123);
   private static Recovered_21 instance;
   private final Property enabled;
   private final Property showIcon;
   private final Property showName;
   private final Property showLevel;
   private final Property showTime;
   private final Property background;
   private final Property nameInColour;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Property listSpeed;
   private final Property listJump;
   private final Property listRegen;
   private final Property listFatigue;
   private final Property listInvis;
   private final Property listMilk;
   private final Property listOther;
   private final Property crosshair;
   private final Property crBelow;
   private final Property crSpeed;
   private final Property crJump;
   private final Property crRegen;
   private final Property crFatigue;
   private final Property crInvis;
   private final Property crMilk;
   private final Property crColors;
   private static final long MILK_MS = 30000L;
   private long milkEndAt;
   private boolean wasDrinkingMilk;
   private int milkUseLeft;
   private static final int MILK_ICON = -1;
   private static final C_22168528 INVENTORY = new C_22168528(
      S.d("fycwcjdk0Y//KkWgJbl0EMZwsmcLlCHCNOGVh6khoUsR+dV2FAC9FWsgIr6kp6XI3joUni+3CgWt3hnYnTE2iphlL6G2yFII", 196146318)
   );
   private static final int ICON = 18;
   private static final int ROW = 20;
   private static final int PAD = 4;
   private static final int MILK_COLOUR = 16776691;

   public Recovered_21(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("7XrZQmpz5N2opUCYwMMzo8CE", -271368527),
         S.d("rgcvv0zF3UR35J37Yw8=", -802574487),
         false,
         S.d("Bqej10Qdue26CJuA3DPIl1zEVFpiUN1+Gv/OHOWD9LMjcNHLm7dJoh77Wd4bQk6DHFsO8t3NymX8kmQhFEchoilYZJzV6kyysJGu1A==", -1123916481)
      );
      this.showIcon = var1.get(
         S.d("BaJY3uxWUAbtbJnBG1+K2248", 2007287866),
         S.d("P4YDJQxgF/eabLo6T7p98GQD", -735268377),
         true,
         S.d("+4G88CsQoWjTUuPwHFJk5iS8IuByWPWSPB3Zi/5HCgO77bzwEVA=", -500133283)
      );
      this.showName = var1.get(
         S.d("y++cqsVxjKDXsdiMNyJBKpSL", 1737643413),
         S.d("OshnrVQ2QPZPBLTvAm5fIwmH", 1995620808),
         true,
         S.d("EheRS4HwMENVkp9Jeni04vAD8wGkiI/iZMrLBF4x3PQLpd4twsA=", -1764845945)
      );
      this.showLevel = var1.get(
         S.d("uo0XYW6cH0pAyokXw3ylGiz1", 940115021),
         S.d("CiuHdyvfK4pCpgO2T5sr9yKzJCM=", -1539895004),
         true,
         S.d("AwOsGayty0YTIRHugS5PxLnahsF5IttussY7MI8A1pe/GzaUa8+3+g==", 1871999189)
      );
      this.showTime = var1.get(
         S.d("oBs4BblWIu9HsAZkeRZfdUaP", 1347544659),
         S.d("y2yKxok7IHl34rYvORd6Cy8K", 124700974),
         true,
         S.d("uO0ACrE0Ztjf8iC6q355vP6W/K8dfNS2eTHYYTkimZ0=", -614856080)
      );
      this.background = var1.get(
         S.d("fBrmvONW2OZ+nR9GCLdBdnl9", -123713953),
         S.d("WtFdO6WOJ0Z8EoQ6t8zWNXzzhMY=", 540360779),
         true,
         S.d("Agv1KDZ8Joks1NAv4Vmoub6zWFiAJWrqFFr7UwVSvPY+d7jAs6lCCD0qbP++0j863WfIbeNweqgVaOx4", 387431120)
      );
      this.nameInColour = var1.get(
         S.d("DYYRiuAzYxTPzjfZqD9LKUsA", 1730280918),
         S.d("7BBT8glKdqzCCCwJg1CO4U9LYLUucrwDZFG5+xI9alKPiESODsH94r0D", 1070742228),
         false,
         S.d("AKs1Hc9G96ZO1MRkxrwl5w/pkTZHpx8eaaKT9UbqtEyh1IKIZEGBWxKqc672k14c85LTMCTVtxbtaQRolEw=", -665512845)
      );
      this.scale = var1.get(
         S.d("Gq+DM9it+gq4M7vhIxzAfszD", 148931411),
         S.d("B/Wj4BERyKnWVg==", -755856140),
         100,
         S.d("wp6VhC+8CR+VtVGzf5MWyWnt2e+nUp3Hnx+S1g==", -1330851933),
         50,
         200
      );
      this.hudX = var1.get(
         S.d("pCYj3jI7EVooerTWzsDK/HZE", -1714141224),
         S.d("2fAMoRTtIhMAZKzClMmy2Vm0mrV2uRfAFQV+Gw==", -672789799),
         0.5,
         S.d("l+7Mivk2Lfv86ucQcbax2ubLVhXm19N5NaEShIxv9MHVTJ/FWsEOdAxcr75CUHv/h+8QV/3LcnF5ok0jn2NvqjusiZRXNx7hWk1xoQ==", -1631605688),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("T3nLvG5RbwcFquVFpWtYni7H", 1588598288),
         S.d("oF604FVvbBJK2l6x5XG/qTudT9DsQ0/TTHGHCw==", -1575185195),
         0.08,
         S.d("Dl7UffOGI3rgnSrUl+VQsrOOxc2ndRwbuJUXnEOT7biuHc2+tvqcUGsf2WW0jZuUWjhQqbmiX1mSYmxAarVbJmkTQcCK6ocH", 786140284),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
      this.listSpeed = var1.get(
         S.d("QF/8CZ2NMdlkhY/nzeXZ1uN3", 1098368791), S.d("bau7XfaEViYsVsjAz3eKIwgq8S8=", 922341191), true, S.d("wbrSRGxG10xhz8kX0wBybIy7/tTAGpwW", 860760978)
      );
      this.listJump = var1.get(
         S.d("yn/AU26IZoiB/fLwYl5fIYVH", 460883586),
         S.d("iQK6M2At5AuR8An5F26vdgJD1aRPDYkIxR4EkuRv", -594428529),
         true,
         S.d("iM2c2ScnAPwPnYI0kcfyw8oagdbzNtgmW+IlrOpX9IZa9A==", -2025915980)
      );
      this.listRegen = var1.get(
         S.d("Qj4VEXqw9qj5NvTPD2X6zPFj", 1659524813),
         S.d("WHnP/MfV8IkI1kvRC5JHNklCtkqUvc88aaYy5qySw+CUaw==", 970521039),
         true,
         S.d("MBneCEFhd/dtUNZ+UZ+Ic/t4jL6a/iNuG6WP//PVRxDBbWZvFuQ=", 1140465967)
      );
      this.listFatigue = var1.get(
         S.d("IzkuKX0nCR8j5AIXW3RcE/6j", -431988847),
         S.d("7GiUW2ZejWT/7158cOA6Crb3vS8LZMytaTN8kE91mjw1ZAmngRs=", -1812125476),
         true,
         S.d("Mgjjx/Kv0FyaN9B5nRaBj3CGIC1KEAUYHhegCaarzZt23kLuqAp1qELo", 559787162)
      );
      this.listInvis = var1.get(
         S.d("nwwB917vijVnhN5u/vmVekpK", 1802326886),
         S.d("HeK858EaH1jba2MSocKDHtI5JA9Q8uaLYh8QncXRZm/x9Q==", 836827840),
         true,
         S.d("ZYlky6/Dxlg7HcOiU4qtfqukTNjK9UFtYnKIVwbZ0AzVP8r3aQI=", -1547275022)
      );
      this.listMilk = var1.get(
         S.d("cI9HBUIpDObatQvKq8LnpLOa", -79600541),
         S.d("csVS9jDDBqlhKkeYQ1yAerqg", -1694340486),
         true,
         S.d("4yYrUI6Z4SihpFq1gLIxFzPADjmF/5xxzTeMAjE2LY58MSIaKYDn7pHBfpK/vVvJ37L/AAFhDwgp+vZIJK9rctTfPsdEezctsmM1AMpsMxD15MuCDd+TmA==", 1914585562)
      );
      this.listOther = var1.get(
         S.d("PL+57t99MNjTX0n8lEsnA1i9", 153262240),
         S.d("m/1ifpbW7iXKS3fWO9HPZ4QpSf9Y7CtQAI9pMKTsJDNgcuOi", 1156795172),
         true,
         S.d("fcIJnsmxJFIXB92FvVut+Q5j5gfe6X0i7TIOdfCm1QtPRMNqXit1mGo63klaqWQqnVM=", -897253205)
      );
      this.crosshair = var1.get(
         S.d("seo4h6+807+yW8gnB3OMo6M+", -1684557177),
         S.d("ZX4Z4zbDpHCfF/lU42AQhInPm4njvdYReCtkULn5oa6k833hM9s=", -872949345),
         false,
         S.d("mXA4FtrhXVdmoU47Livt23h3aaya7jmaPzGguWLAnJgsUV4CWRyNXmPNJd5JswedMyGbbNxhNRyeWZsCEoMfcTxd/pnRDbD3", -728370234)
      );
      this.crBelow = var1.get(
         S.d("WfmkBBauw1pYyeHU3iDBYi38", 1551520152),
         S.d("pGx1UASqapiliEakTpx4rN7XKcQr2VDqRcp0+y+4W3o=", -1722536689),
         8,
         S.d("nMH0SGpuwmIXuaK/zzY1/FEk5lWlK+XhuYm15mXQ/4++URnorOlwHTaWI3XfWWerG2Y4vjPTn3lY1MTmCa8u9nf16E4=", -1024107572),
         0,
         40
      );
      this.crSpeed = var1.get(
         S.d("6x8tIMa7y81qTgBUj1ZyCOUW", -133844522),
         S.d("ZUYxuGjJ8l974+pQ2qUTMcxY0Bq2vb200aW0sLQT", -124761632),
         true,
         S.d("ULK/SYKCG5/q1LLrLKMOWAaRvLkV/2Qqn+RuoCl7OgzPI4+1rQB6GVt019zC0WvZYPkEIg==", -1186400975)
      );
      this.crJump = var1.get(
         S.d("S8raQGepKcwDWm8BG3t0faOv", -1354960013),
         S.d("Sv1NvvXqdjTY3JGGArg9No2fzpXqSBxfmEwTWBah1NkWB4X+9bDY/A==", -1648347016),
         true,
         S.d("VUtP56/BRn/PFzSJ+/XvMFW731XVP7Np4TPmXAdT055H4bkp7nCkDZri7/zaNzSd1vdXiEorz6tm8YMpmRY=", 805006603)
      );
      this.crRegen = var1.get(
         S.d("GttBlgC0Wj+0oR19zqnSArbY", -1425052621),
         S.d("boq0DZBSdzXWV0l9aqKHEHz12CeIOgu7Rm9qz5EfDiFR5XH4ff6wqvMDK0s=", -681486385),
         true,
         S.d("0+S1pVlREbAkTHqizWClSZCNRDkKqrzLBLgFFtYokbaXBq2sIZQzWuYyWeyQ3ia0vn6kKMQiupVVQTCgdd1hKp5E", -1103973221)
      );
      this.crFatigue = var1.get(
         S.d("kqajqJzzgwsmReIvJy5A77CA", -1087195733),
         S.d("gsemb+5xSsKk3IilBDWdmOsY/f/i/tFIjHrJJgHlo1tDYEmsLDWibblYW31HofID", 561240122),
         true,
         S.d("t3kqPMQ4qCuWYwz/TTeqEG2nQztSqQYNTkjPZFxxZfDCblh94sbFiZj3T4fkjX7R9CC4YrhnqsSFA/TZ84Nz8ZdPgjyuLQ==", -1313441327)
      );
      this.crInvis = var1.get(
         S.d("/Qv+s2H4IZUsIReQGsB3JxaO", 43177582),
         S.d("x2Yf/5CKbBLIp9DZXmgmu9GShVjL0kdU4Kr5FXCDTktYzA4fWF6vHfJYD3c=", -439954498),
         true,
         S.d("VQbvq1rFcqK+lCZ/3K2KtK65GEWIcSkk3OV0trgfhZjweI28qfNUpwAbR6MirqJjt0bTL+GlIPARP4HB17g/DDYR", -682046245)
      );
      this.crMilk = var1.get(
         S.d("ntwKEbpfeNWJotji5YnIXafn", 160039712),
         S.d("FrHzDotkw0RLphaOFR9PBRLFjlRPwem0L5VOHQ==", -272990703),
         true,
         S.d("Z8kfJQQsou9qK23guem/MupiQiJ/p8U60dC4G5kdHt+hm1f+wq+gyOhoeH3HSrNSQmo=", 1359244630)
      );
      this.crColors = var1.get(
         S.d("4hS7qJioiRFpgHuA7WwnkOjC", 202377457),
         S.d("2yeU7fHXBzTAmDrQz40nsYv/Gp8tlxEIQPMAY/WPZ1X/jg==", 532037985),
         true,
         S.d("QlX2Mmr965T4v5zzcnwNON0OAV4lB1faH/WOAJzIVVNLRkfJexOmH8weDHSsOqveQm/sY1HbjA9f2YpFPdErwk4iWD4IUYeqInW1oByo+hZFLrGV20plgA==", -1631256688)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property showIconProp() {
      return this.showIcon;
   }

   public Property showNameProp() {
      return this.showName;
   }

   public Property showLevelProp() {
      return this.showLevel;
   }

   public Property showTimeProp() {
      return this.showTime;
   }

   public Property backgroundProp() {
      return this.background;
   }

   public Property nameInColourProp() {
      return this.nameInColour;
   }

   public Property scaleProp() {
      return this.scale;
   }

   public Property listSpeedProp() {
      return this.listSpeed;
   }

   public Property listJumpProp() {
      return this.listJump;
   }

   public Property listRegenProp() {
      return this.listRegen;
   }

   public Property listFatigueProp() {
      return this.listFatigue;
   }

   public Property listInvisProp() {
      return this.listInvis;
   }

   public Property listMilkProp() {
      return this.listMilk;
   }

   public Property listOtherProp() {
      return this.listOther;
   }

   public Property crosshairProp() {
      return this.crosshair;
   }

   public Property crColorsProp() {
      return this.crColors;
   }

   public Property crBelowProp() {
      return this.crBelow;
   }

   public Property crSpeedProp() {
      return this.crSpeed;
   }

   public Property crJumpProp() {
      return this.crJump;
   }

   public Property crRegenProp() {
      return this.crRegen;
   }

   public Property crFatigueProp() {
      return this.crFatigue;
   }

   public Property crInvisProp() {
      return this.crInvis;
   }

   public Property crMilkProp() {
      return this.crMilk;
   }

   private List<Recovered_21.Row> rows(boolean var1) {
      ArrayList var2 = new ArrayList();
      Minecraft var3 = Minecraft.m_20213497();
      if (!var1 || var3.f_28396371 != null && !var3.f_28396371.m_90679760().isEmpty()) {
         if (var3.f_28396371 == null) {
            return var2;
         }

         for (C_30281404 var5 : Recovered_3m.withHidden(var3.f_28396371.m_90679760())) {
            C_26934808 var6 = C_26934808.f_21633586[var5.m_18765928()];
            if (var6 != null && this.showInList(var6)) {
               String var7 = C_38554624.m_54126296(var6.m_14916878(), new Object[0]);
               if (this.showLevel.getBoolean() && var5.m_93377630() > 0) {
                  var7 = var7 + S.d("kE4=", 736370829) + roman(var5.m_93377630() + 1);
               }

               var2.add(new Recovered_21.Row(var6.m_23607442(), var7, duration(var5), var6.m_22264555()));
            }
         }

         long var8 = this.milkLeft();
         if (var8 > 0L && this.listMilk.getBoolean()) {
            var2.add(new Recovered_21.Row(-1, S.d("WbfNVW6IN7I=", -17646022), milkListTime(var8), 16776691));
         }

         this.sortByWidth(var2);
         return var2;
      } else {
         var2.add(
            new Recovered_21.Row(
               C_26934808.f_83121517.m_23607442(),
               S.d("F+a6F0SIPaDCuzaAuerpyw==", 1055343995),
               S.d("uG7LofZE1W4=", 1812127152),
               C_26934808.f_83121517.m_22264555()
            )
         );
         var2.add(
            new Recovered_21.Row(
               C_26934808.f_92758341.m_23607442(),
               S.d("dSuYpsCgKnr7hVKQG3Ys7xn3Zus=", 1700921784),
               S.d("WEx4A/7lSgc=", 1973957132),
               C_26934808.f_92758341.m_22264555()
            )
         );
         var2.add(
            new Recovered_21.Row(
               C_26934808.f_20427533.m_23607442(),
               S.d("5FtawUHR8dCq5sEQa7ih60lckXJH8JPj", -1226937008),
               S.d("CvT5PrFhJOI=", 93418234),
               C_26934808.f_20427533.m_22264555()
            )
         );
         this.sortByWidth(var2);
         return var2;
      }
   }

   private void sortByWidth(List<Recovered_21.Row> var1) {
      final C_23014920 var2 = Minecraft.m_20213497().f_21497584;
      Collections.sort(var1, new Comparator<Recovered_21.Row>() {
         public int compare(Recovered_21.Row var1, Recovered_21.Row var2x) {
            return Integer.compare(Recovered_21.this.rowWidth(var2, var2x), Recovered_21.this.rowWidth(var2, var1));
         }
      });
   }

   private int rowWidth(C_23014920 var1, Recovered_21.Row var2) {
      int var3 = 0;
      if (this.showName.getBoolean()) {
         var3 = Math.max(var3, var1.m_09235706(var2.name));
      }

      if (this.showTime.getBoolean()) {
         var3 = Math.max(var3, var1.m_09235706(var2.time));
      }

      return var3;
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("K+g=", 1262478195);
         case 2:
            return S.d("DRbTcg==", 816938225);
         case 3:
            return S.d("uol6/WR/", -1763061358);
         case 4:
            return S.d("pbr3kQ==", 1149001745);
         case 5:
            return S.d("F8E=", -1152629335);
         default:
            return String.valueOf(var0);
      }
   }

   private boolean showInList(C_26934808 var1) {
      if (var1 == C_26934808.f_83121517) {
         return this.listSpeed.getBoolean();
      } else if (var1 == C_26934808.f_92758341) {
         return this.listJump.getBoolean();
      } else if (var1 == C_26934808.f_20427533) {
         return this.listRegen.getBoolean();
      } else if (var1 == C_26934808.f_69062312) {
         return this.listFatigue.getBoolean();
      } else {
         return var1 == C_26934808.f_78859641 ? this.listInvis.getBoolean() : this.listOther.getBoolean();
      }
   }

   private long milkLeft() {
      long var1 = this.milkEndAt - System.currentTimeMillis();
      return var1 > 0L ? var1 : 0L;
   }

   private static String milkListTime(long var0) {
      int var2 = (int)((var0 + 999L) / 1000L);
      return var2 / 60 + S.d("3CE=", -683002164) + (var2 % 60 < 10 ? S.d("4Jk=", 577430533) : "") + var2 % 60;
   }

   private static String milkCrosshairTime(long var0) {
      double var2 = var0 / 1000.0;
      return var2 < 10.0 ? String.format(S.d("mPcaeWDqNGJa5w==", 879497151), var2) : (int)Math.ceil(var2) + S.d("6iU=", -662079301);
   }

   private static String duration(C_30281404 var0) {
      if (!var0.m_60545402() && var0.m_58936292() < 32767) {
         int var1 = var0.m_58936292() / 20;
         return var1 / 60 + S.d("r2o=", -2065201358) + (var1 % 60 < 10 ? S.d("eOo=", 365118940) : "") + var1 % 60;
      } else {
         return S.d("3ipuQ1GG+lO8pQ==", 232044270);
      }
   }

   private float scaleFactor() {
      return Math.max(0.5F, Math.min(2.0F, this.scale.getInt(100) / 100.0F));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         C_57778754 var2 = Minecraft.m_20213497().f_28396371;
         boolean var3 = var2 != null && var2.m_14571956() && var2.m_60923905() != null && var2.m_60923905().m_23235460() == C_97448347.f_10015274;
         if (var3) {
            this.milkUseLeft = var2.m_91163182();
         } else if (this.wasDrinkingMilk && this.milkUseLeft <= 1) {
            this.milkEndAt = System.currentTimeMillis() + 30000L;
         }

         this.wasDrinkingMilk = var3;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            C_23014920 var4 = var2.f_21497584;
            int[] var5 = this.contentSize(var4, var3);
            float var6 = this.scaleFactor();
            int[] var7 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            C_37925375.m_55305366();
            C_37925375.m_36201038(var7[0], var7[1], 0.0F);
            C_37925375.m_77345436(var6, var6, 1.0F);
            this.drawList(var4, var3, var5[0], var5[1]);
            C_37925375.m_23590488();
         }

         if (this.crosshair.getBoolean()) {
            this.drawCrosshair(var2, var1.resolution);
         }
      }
   }

   private int[] contentSize(C_23014920 var1, List<Recovered_21.Row> var2) {
      int var3 = this.showIcon.getBoolean() ? 18 : 0;
      int var4 = 0;

      for (Recovered_21.Row var6 : var2) {
         int var7 = 0;
         if (this.showName.getBoolean()) {
            var7 = Math.max(var7, var1.m_09235706(var6.name));
         }

         if (this.showTime.getBoolean()) {
            var7 = Math.max(var7, var1.m_09235706(var6.time));
         }

         var4 = Math.max(var4, var7);
      }

      int var8 = var3 + (var3 > 0 && var4 > 0 ? 3 : 0) + var4 + 8;
      int var9 = var2.size() * 20 + 4;
      return new int[]{var8, var9};
   }

   private void drawList(C_23014920 var1, List<Recovered_21.Row> var2, int var3, int var4) {
      if (this.background.getBoolean()) {
         drawCard(0, 0, var3, var4);
      }

      int var5 = this.showIcon.getBoolean() ? 18 : 0;
      int var6 = 4 + var5 + (var5 > 0 ? 3 : 0);
      byte var7 = 4;

      for (Recovered_21.Row var9 : var2) {
         if (this.showIcon.getBoolean() && var9.iconIndex >= 0) {
            this.drawIcon(var9.iconIndex, 4, var7);
         }

         boolean var10 = this.showName.getBoolean() && this.showTime.getBoolean();
         if (this.showName.getBoolean()) {
            int var11 = this.nameInColour.getBoolean() ? 0xFF000000 | var9.colour & 16777215 : Theme.text();
            var1.m_27673420(var9.name, var6, var7 + (var10 ? 1 : (18 - var1.f_30706543) / 2 + 1), var11);
         }

         if (this.showTime.getBoolean()) {
            int var12 = var10 ? var7 + 10 : var7 + (18 - var1.f_30706543) / 2 + 1;
            var1.m_27673420(var9.time, var6, var12, Theme.textDim());
         }

         var7 += 20;
      }
   }

   private void drawIcon(int var1, int var2, int var3) {
      Minecraft.m_20213497().m_65924382().m_69671809(INVENTORY);
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      this.m_66359748(var2, var3, var1 % 8 * 18, 198 + var1 / 8 * 18, 18, 18);
   }

   private static void drawCard(int var0, int var1, int var2, int var3) {
      Theme.refresh();
      int[] var4 = Theme.stops();
      if (Snowy.instance.getGuiConfig().glow()) {
         Draw.glow(var0, var1, var2, var3, 4.0F, 6.0F, 1610612736, null);
         Draw.round(var0, var1, var2, var3, 4.0F, Theme.window() & 16777215 | -603979776);
         Draw.roundGradient(var0, var1, var2, var3, 4.0F, var4, 28);
         Draw.roundOutline(var0, var1, var2, var3, 4.0F, 1.0F, -1862270977, var4);
      } else {
         C_29058632.m_57734177(var0, var1, var0 + var2, var1 + var3, Theme.window() & 16777215 | -939524096);
         Gradient.rect(var0, var1, var0 + var2, var1 + var3, var4, 32);
      }
   }

   private void drawCrosshair(Minecraft var1, C_43718703 var2) {
      if (var1.f_70816363 == null) {
         ArrayList var3 = new ArrayList();
         if (this.crSpeed.getBoolean()) {
            var3.add(C_26934808.f_83121517);
         }

         if (this.crJump.getBoolean()) {
            var3.add(C_26934808.f_92758341);
         }

         if (this.crRegen.getBoolean()) {
            var3.add(C_26934808.f_20427533);
         }

         if (this.crFatigue.getBoolean()) {
            var3.add(C_26934808.f_69062312);
         }

         if (this.crInvis.getBoolean()) {
            var3.add(C_26934808.f_78859641);
         }

         long var4 = this.crMilk.getBoolean() ? this.milkLeft() : 0L;
         if (!var3.isEmpty() || var4 > 0L) {
            C_23014920 var6 = var1.f_21497584;
            int var7 = var2.m_39119333() / 2;
            int var8 = var2.m_16103615() / 2 + this.crBelow.getInt(8);

            for (C_26934808 var10 : var3) {
               C_30281404 var11 = Recovered_3m.effect(var1.f_28396371, var10);
               if (var11 != null) {
                  String var12 = crosshairTime(var11);
                  int var13 = this.crColors.getBoolean() ? 0xFF000000 | crosshairColour(var10) & 16777215 : -1;
                  var6.m_27673420(var12, var7 - var6.m_09235706(var12) / 2.0F, var8, var13);
                  var8 += var6.f_30706543 + 1;
               }
            }

            if (var4 > 0L) {
               String var14 = milkCrosshairTime(var4);
               int var15 = this.crColors.getBoolean() ? -525 : -1;
               var6.m_27673420(var14, var7 - var6.m_09235706(var14) / 2.0F, var8, var15);
            }
         }
      }
   }

   private static int crosshairColour(C_26934808 var0) {
      if (var0 == C_26934808.f_83121517) {
         return 9425919;
      } else if (var0 == C_26934808.f_92758341) {
         return 10217612;
      } else if (var0 == C_26934808.f_69062312) {
         return 13619151;
      } else if (var0 == C_26934808.f_20427533) {
         return 16756695;
      } else {
         return var0 == C_26934808.f_78859641 ? 13224416 : var0.m_22264555();
      }
   }

   private static String crosshairTime(C_30281404 var0) {
      if (!var0.m_60545402() && var0.m_58936292() < 32767) {
         double var1 = var0.m_58936292() / 20.0;
         if (var1 < 10.0) {
            return String.format(S.d("RiX5JCFuwjAhpQ==", 1956966452), var1);
         }

         if (var1 < 60.0) {
            return (int)Math.ceil(var1) + S.d("4qk=", -1004580037);
         }

         int var3 = (int)Math.ceil(var1);
         return var3 / 60 + S.d("qzw=", -656617759) + (var3 % 60 < 10 ? S.d("I/s=", 192959177) : "") + var3 % 60;
      } else {
         return S.d("ChI=", 1027959450);
      }
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.08);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(C_23014920 var1) {
      int[] var2 = this.contentSize(var1, this.rows(true));
      float var3 = this.scaleFactor();
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      List var4 = this.rows(true);
      int[] var5 = this.contentSize(var1, var4);
      float var6 = this.scaleFactor();
      C_37925375.m_55305366();
      C_37925375.m_36201038(var2, var3, 0.0F);
      C_37925375.m_77345436(var6, var6, 1.0F);
      this.drawList(var1, var4, var5[0], var5[1]);
      C_37925375.m_23590488();
   }

   private static final class Row {
      final int iconIndex;
      final String name;
      final String time;
      final int colour;

      Row(int var1, String var2, String var3, int var4) {
         this.iconIndex = var1;
         this.name = var2;
         this.time = var3;
         this.colour = var4;
      }
   }
}
