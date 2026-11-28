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

public final class Recovered_21 extends avp implements HudMovable {
   public static final String CAT = S.d("L8fieV5zZSBZdjYut8l11Hi6", 1936802504);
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
   private static final jy INVENTORY = new jy(
      S.d("dkJ1+jGf/wWLAyht/OGbHSeZSqCQvtU+JX7mJ/70ecD2QbLEwWCtlEOvAEBOYT8CXD5RBBs6PINyUeWEG7EOTiXffs09RYLd", -1695077555)
   );
   private static final int ICON = 18;
   private static final int ROW = 20;
   private static final int PAD = 4;
   private static final int MILK_COLOUR = 16776691;

   public Recovered_21(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("y3x+ixdozv4j+yXsPuSjlrnV", 127875307),
         S.d("qnDrNJ++KeYirY/PdnI=", -394486473),
         false,
         S.d("146D13ldzzBSACqgoo7kU3HxwAX4/KRMy2Nzb0ABN6Puvq1nKreEWXjy7rc2qDXFvzL8WcZ9j2l5awYTe04sGRlMWCijsr89wBOgFw==", 72451342)
      );
      this.showIcon = var1.get(
         S.d("H/xGayyThO3yVv7Kn0A2lyJf", 646793009),
         S.d("zg4kiLavt2Q57h5CpknGA5za", -1699296730),
         true,
         S.d("rJIevW5AGLHb/FMdX8hcpummn+K8zNeJ4j/ig8QPTbWY5i+hF4k=", 2140285)
      );
      this.showName = var1.get(
         S.d("+bKUv0ZI1CUEWHM2GG4HnXMc", -89053650),
         S.d("Fi4l+7V91wfdE9MIRwRa397+", 47843109),
         true,
         S.d("IOu7aV+guErPNz6emdDEa2gGKDcAs33Vm8SI0cjXOWJ6yAw2CtE=", -178158935)
      );
      this.showLevel = var1.get(
         S.d("SAGMJtWIe2eyEGBbn/E8QpAB", -764299819),
         S.d("KqmMZBz3P4e209jEf9HqPFn4+vc=", -296794085),
         true,
         S.d("faCJEObMgld/w4z1THnnJZQJuCF4+xBmHvjxHo/83O/C4pL21+a0cA==", -1756098304)
      );
      this.showTime = var1.get(
         S.d("sgBNKLmeIyf2xBd5gwqtQ7H6", -2133891103),
         S.d("RcZomQQx9myEN07GNCewv8lR", -895050576),
         true,
         S.d("yzEZvYsxAatNuF+DxCi1B78xSQXgVjV19Rb7ObeIfcI=", -937037539)
      );
      this.background = var1.get(
         S.d("2tIYs7iKgU4UYC+TJDyc/Q7T", -698900835),
         S.d("tL5Pk/rzoebQqMDgprf5Kgn59gU=", -906405478),
         true,
         S.d("yZdX6DJyop0YzrK/tzUTsI62+8eRSf1jhgMaJ2USc02HB3s1xORPq2f79btC/xB7Uqh9iW/AtBsWhbFJ", -1858793660)
      );
      this.nameInColour = var1.get(
         S.d("YffVrowSEchon2kbeqkI1R0O", -1229958703),
         S.d("u47m3mkwTF68syuHvBSKuBWoy5ujOevQXyOA47WGRfM59KAds3MxOheJ", 1766616589),
         false,
         S.d("mw+S+znPHDwE7YzoG5iPn0jiDmaRfHct1EUIj0ZWSbJzdOU6z7GEOc3m8XRk95I7EFr1kcdEuaNB8oguAV0=", 1892807548)
      );
      this.scale = var1.get(
         S.d("YxrrSQfj5U11k3c9N+WMEOVn", 737032131),
         S.d("byyKa5FC/x6qYA==", -1824101296),
         100,
         S.d("EaT4PWGuMhXol6Iw2ksX2bLnrHZGNenEocwg1A==", 2114339823),
         50,
         200
      );
      this.hudX = var1.get(
         S.d("UFkN6a0K1UO7FEtPApLCV1Sk", 1290044120),
         S.d("hSYXHFeOlEFZ1PD852igzbIfc5beJnV6Ek7s1A==", -282364721),
         0.5,
         S.d("748YRaSnULSi5rpvnyfRGCGgvNjPqI8NDaSux6K4qpmxIAuJlz0ybXKyaZUQOGN4axBvsqQQ6hi5SPnJZJ2dVyBlf84Yw/D7DY9nnQ==", 376015248),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("VGmjL4IK+5agrCoS4+6OX7kW", -1392853245),
         S.d("IFJK87JpL1m5S7/3DhYHysjVwLjHAZKpEDBIaA==", 851907748),
         0.08,
         S.d("c0ieEoY/YOIHOoqTPM91WuCrxhlP5Eiyrahnk9mKxWPh0ulOng6xBeP17DR6//evUl50zYLkkFH4K4komLsw84iiJ3bF9n00", 1806035244),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
      this.listSpeed = var1.get(
         S.d("n8HdMERmut2C/w4z7yy2EQvl", 1503142153),
         S.d("VIfAZBi04AtIkJupQueB769XmAs=", 1707626753),
         true,
         S.d("DzkHye66De5qJOQStm0qFDiEnyLRh+bX", -1466900540)
      );
      this.listJump = var1.get(
         S.d("a74VtSs0La5TXPDtQ9zM7kZl", -1760898377),
         S.d("ZZZwpZmY8lWFpAXutDDaRyBvPPRQ1wuu8mSkwHTy", 629544603),
         true,
         S.d("zrtFZkNEs4rE20lNkqfJ2PYikmnlDBUyJoUfY0IE3tBPXg==", -1963757401)
      );
      this.listRegen = var1.get(
         S.d("TNK5a3eCZJ6q8Rb3ysJOqKUL", -1294561397),
         S.d("Y/HHTbXFSd/znTmjI89ilcvL2VXDcIEGE+pwZC06Bs93yA==", -402006890),
         true,
         S.d("bSIRF0zTNljAo3AZS3O29Lqghfmh03e8U+Z5miqY8R+I08JFH6A=", -1577028946)
      );
      this.listFatigue = var1.get(
         S.d("IyGmi6hFuxKEjwnkE/bi+BmI", -428058352),
         S.d("2HqiXKWO1p45/ZhXGBV6JSabpVgCz9be9dp2z2SFnn993GpyfRo=", 1002582656),
         true,
         S.d("vz4IZH2aClXv88adESbQIKN1DrVJAuedOQAinzmqm18sJytQe/u7kOWL", -793124688)
      );
      this.listInvis = var1.get(
         S.d("997XYxaND/lzgHHdwzPB+dUD", -409864037),
         S.d("EwUhkFgWqGkgIKanMuou0Jdcmlo9+IpQeUqRKS6fUSfQKw==", 1749084748),
         true,
         S.d("4P6kTx8yaiYVOxlgH3b2kORpXn5zmmhOyxsmlLFKV8rxgahvPPU=", -218836636)
      );
      this.listMilk = var1.get(
         S.d("MBO+6OCjkenI99JZ3BxjpO1I", 1862519903),
         S.d("arFZuXlJl45SDsO/oDrMObpW", 342900554),
         true,
         S.d("KgXyscJq5lp0hE1RX3YdaYe3oi9WfjlhrdsM8ne5Z/s7Fz//D3Cg7togwSDiasjmzHFfxQJbSrxK8wBi+2oXXB2DOAUUPK/AFDBuWvRDXTMGvrEps6LCmA==", 37977900)
      );
      this.listOther = var1.get(
         S.d("Tau0zs1N6AIyJ2lhIUry/Koy", -1287916941),
         S.d("UYP76iZzZVPaj8A+CGXxW6E2Ut5WvVs3mahHaoUskbiyboBv", -376791964),
         true,
         S.d("NLgJIVpx1ANdwVJMz8EzLOR9Lvc5Shiv0tfiMpLg3eeqn1sbFBgiPP01MWV2y6BRm1E=", 613363739)
      );
      this.crosshair = var1.get(
         S.d("yk6HVV7axxJV+mJTaTk6A79W", -550974371),
         S.d("a7cc3BYvWB5X3XBBCzDX6dvzCE9zWGZkmh5NyYatS8xks1QeZNA=", -888828694),
         false,
         S.d("JhXuZZBGnNfX2IAE187c4D8J2OX5Sh6AzGYfkiLJuaTwVRnzNQvEJ5RHHD93HDZRY/lclGPulWb1UG+L8TGZ57fzb+wmQtt5", 1803723803)
      );
      this.crBelow = var1.get(
         S.d("ByW89X3aDEhyY1WN5waEVeGh", 1379078153),
         S.d("ghTYbY+r+KtaTDcQMidnAI/33L2QO9bUT0LtHsIAhFk=", 1506548919),
         8,
         S.d("udoZfTyWRZVo5HB6VJoT7lX6h6tLi3pfjFcq6HYpCslKOujzID5IBiErHjIjhUbjXMOS7/qaH6q1TFDRblntkOpGvRw=", 169947337),
         0,
         40
      );
      this.crSpeed = var1.get(
         S.d("P2fYKskF6J3qD25hJ5U9dd6K", 710513647),
         S.d("LYHnjgVDx5Pa1ojgcDaQJnmPg+HryY3BbDWyCTAG", -13142259),
         true,
         S.d("Hk3BR8A5xx8EBWvFmID2eigQxh+7+x0hXDrcCTMrdVN7i2MoUU0/W1V9+wvFNq9+EcMyRg==", -622166313)
      );
      this.crJump = var1.get(
         S.d("l6JokSkbRQMYFbUStGgH9CDO", 1258645210),
         S.d("UQztJ+l5oyEr2/loe6MyCBXYkrnigJ+noFpOHKRT97wb3a4JYBY6eA==", 674493199),
         true,
         S.d("IHsssFddAe7/ThaAIHnOos/F9Z4bKilB3foXkXsqij7EiqGqbqtqED7Ji2hnTPlZEJFiMtibyxhwDTGQ2DM=", -1983653441)
      );
      this.crRegen = var1.get(
         S.d("erYsYKl7lPg9MsHLpO2SqHWn", -1193625622),
         S.d("bbk1wAQpLHkkKPhur8IgOYz3KDm2xe29Xc3MWITqNxG1iJr0V1/syb3uQCY=", -1413706511),
         true,
         S.d("tJDbrMmUxQf09aMV+LahfbNuX2RCbZfr73GyNWN9PcdroZm8zBME5fzPLW+7FhqFhZ0YbsKnqLLzc25wepE9/EMu", 1163657313)
      );
      this.crFatigue = var1.get(
         S.d("pyYdjalRF1JZXQ4Xl83j+w35", 1334610243),
         S.d("Hd2IQXPm806N8fQ6Yjxk/tzKaWPbJrNcXLM0fTnNGxBr8z5/ugiWE3e9UG4uvLmO", -1638854709),
         true,
         S.d("D3vwG/QYe6f8aL0q2Hgsftm7j3cHPCaKzpyRNKH22eAeXQUQwF2udc4O1/hfVomShaCbEjn/4+4OtwnNjyC6usQdijZcsA==", -1291013516)
      );
      this.crInvis = var1.get(
         S.d("tNXOnrtNEOVCx/bfXXO4VS9x", -1542902090),
         S.d("p9FFKG+u5w2ED4p9iRildY+fI+duueJPoKDalFsQ9I0uX381u18avxcBmJc=", -79082142),
         true,
         S.d("uiRuwm5TfmHK38hKVK885fSdb5u7qnw3ZqQP41zh9mHiifnmjOmMvbafuv0VBpxe5p/zi2atEOeM6n7uJm/aL4sJ", 1703627344)
      );
      this.crMilk = var1.get(
         S.d("aTwBzpGccTAUvxzLaoIxLkGm", -710788835),
         S.d("bN03wdjPQOqhmbef96tr0jFd/FkYKkwfXclRHg==", -727273409),
         true,
         S.d("3gku7scPeXmlBlhAZFNSCcyUSn/lAF2J1jzbPY5xGDYRfU+pg4mh/LBZBUTYWRRVpmQ=", -419889929)
      );
      this.crColors = var1.get(
         S.d("leovm1tuONwIWQXkUqExBfux", -567123487),
         S.d("SNI4qozVV1gTAF5B/wGGAHAXp4o7RMDdJXnnLEOxC7XtZw==", -583188994),
         true,
         S.d("LrHSqCSkF7rJY7/BSG/m283zbKLV51T/yHg0sEiwi/aRbU9NRRd6UWoS0NsYY8UifsZ/u8AvN/CbypwOolvS172Wx/JJ9+pCw0h9UWhIp+RP3XgYUhQUnw==", -667761344)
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
      ave var3 = ave.A();
      if (!var1 || var3.h != null && !var3.h.bl().isEmpty()) {
         if (var3.h == null) {
            return var2;
         }

         for (pf var5 : Recovered_3m.withHidden(var3.h.bl())) {
            pe var6 = pe.a[var5.a()];
            if (var6 != null && this.showInList(var6)) {
               String var7 = bnq.a(var6.a(), new Object[0]);
               if (this.showLevel.getBoolean() && var5.c() > 0) {
                  var7 = var7 + S.d("RX4=", -1511182527) + roman(var5.c() + 1);
               }

               var2.add(new Recovered_21.Row(var6.f(), var7, duration(var5), var6.k()));
            }
         }

         long var8 = this.milkLeft();
         if (var8 > 0L && this.listMilk.getBoolean()) {
            var2.add(new Recovered_21.Row(-1, S.d("21wo1V67cdw=", -629473266), milkListTime(var8), 16776691));
         }

         this.sortByWidth(var2);
         return var2;
      } else {
         var2.add(new Recovered_21.Row(pe.c.f(), S.d("Z6muyn/4ifh3mkdTMOPooQ==", 1696315532), S.d("xuRGTNIl5uw=", -1828399287), pe.c.k()));
         var2.add(new Recovered_21.Row(pe.j.f(), S.d("2e3ZhR9yoTlgJ5OHCV+U+9/c1Xw=", -2057433403), S.d("R/BMU0brnPU=", -642268669), pe.j.k()));
         var2.add(new Recovered_21.Row(pe.l.f(), S.d("HIUd3tQBqeVIz2c399xRGmiRin/EurQT", -1987859645), S.d("usg2iliwYKI=", 1647684304), pe.l.k()));
         this.sortByWidth(var2);
         return var2;
      }
   }

   private void sortByWidth(List<Recovered_21.Row> var1) {
      final avn var2 = ave.A().k;
      Collections.sort(var1, new Comparator<Recovered_21.Row>() {
         public int compare(Recovered_21.Row var1, Recovered_21.Row var2x) {
            return Integer.compare(Recovered_21.this.rowWidth(var2, var2x), Recovered_21.this.rowWidth(var2, var1));
         }
      });
   }

   private int rowWidth(avn var1, Recovered_21.Row var2) {
      int var3 = 0;
      if (this.showName.getBoolean()) {
         var3 = Math.max(var3, var1.a(var2.name));
      }

      if (this.showTime.getBoolean()) {
         var3 = Math.max(var3, var1.a(var2.time));
      }

      return var3;
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("a8A=", 435582458);
         case 2:
            return S.d("KunnMw==", -174501239);
         case 3:
            return S.d("++SM6UEW", -1323322588);
         case 4:
            return S.d("bHglgw==", 764227223);
         case 5:
            return S.d("8fg=", -1781028694);
         default:
            return String.valueOf(var0);
      }
   }

   private boolean showInList(pe var1) {
      if (var1 == pe.c) {
         return this.listSpeed.getBoolean();
      } else if (var1 == pe.j) {
         return this.listJump.getBoolean();
      } else if (var1 == pe.l) {
         return this.listRegen.getBoolean();
      } else if (var1 == pe.f) {
         return this.listFatigue.getBoolean();
      } else {
         return var1 == pe.p ? this.listInvis.getBoolean() : this.listOther.getBoolean();
      }
   }

   private long milkLeft() {
      long var1 = this.milkEndAt - System.currentTimeMillis();
      return var1 > 0L ? var1 : 0L;
   }

   private static String milkListTime(long var0) {
      int var2 = (int)((var0 + 999L) / 1000L);
      return var2 / 60 + S.d("RRg=", -814005785) + (var2 % 60 < 10 ? S.d("1K0=", 1453387786) : "") + var2 % 60;
   }

   private static String milkCrosshairTime(long var0) {
      double var2 = var0 / 1000.0;
      return var2 < 10.0 ? String.format(S.d("OR65CSP17yb3NA==", -97864137), var2) : (int)Math.ceil(var2) + S.d("EaM=", 1421274639);
   }

   private static String duration(pf var0) {
      if (!var0.h() && var0.b() < 32767) {
         int var1 = var0.b() / 20;
         return var1 / 60 + S.d("OLE=", 1192676282) + (var1 % 60 < 10 ? S.d("McQ=", 2014454750) : "") + var1 % 60;
      } else {
         return S.d("KlQ2g41ch2beRw==", 2072762006);
      }
   }

   private float scaleFactor() {
      return Math.max(0.5F, Math.min(2.0F, this.scale.getInt(100) / 100.0F));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         bew var2 = ave.A().h;
         boolean var3 = var2 != null && var2.bS() && var2.bQ() != null && var2.bQ().b() == zy.aG;
         if (var3) {
            this.milkUseLeft = var2.bR();
         } else if (this.wasDrinkingMilk && this.milkUseLeft <= 1) {
            this.milkEndAt = System.currentTimeMillis() + 30000L;
         }

         this.wasDrinkingMilk = var3;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.enabled.getBoolean() && var2.h != null && !var2.t.aC && !(var2.m instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            avn var4 = var2.k;
            int[] var5 = this.contentSize(var4, var3);
            float var6 = this.scaleFactor();
            int[] var7 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            bfl.E();
            bfl.b(var7[0], var7[1], 0.0F);
            bfl.a(var6, var6, 1.0F);
            this.drawList(var4, var3, var5[0], var5[1]);
            bfl.F();
         }

         if (this.crosshair.getBoolean()) {
            this.drawCrosshair(var2, var1.resolution);
         }
      }
   }

   private int[] contentSize(avn var1, List<Recovered_21.Row> var2) {
      int var3 = this.showIcon.getBoolean() ? 18 : 0;
      int var4 = 0;

      for (Recovered_21.Row var6 : var2) {
         int var7 = 0;
         if (this.showName.getBoolean()) {
            var7 = Math.max(var7, var1.a(var6.name));
         }

         if (this.showTime.getBoolean()) {
            var7 = Math.max(var7, var1.a(var6.time));
         }

         var4 = Math.max(var4, var7);
      }

      int var8 = var3 + (var3 > 0 && var4 > 0 ? 3 : 0) + var4 + 8;
      int var9 = var2.size() * 20 + 4;
      return new int[]{var8, var9};
   }

   private void drawList(avn var1, List<Recovered_21.Row> var2, int var3, int var4) {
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
            var1.a(var9.name, var6, var7 + (var10 ? 1 : (18 - var1.a) / 2 + 1), var11);
         }

         if (this.showTime.getBoolean()) {
            int var12 = var10 ? var7 + 10 : var7 + (18 - var1.a) / 2 + 1;
            var1.a(var9.time, var6, var12, Theme.textDim());
         }

         var7 += 20;
      }
   }

   private void drawIcon(int var1, int var2, int var3) {
      ave.A().P().a(INVENTORY);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b(var2, var3, var1 % 8 * 18, 198 + var1 / 8 * 18, 18, 18);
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
         avp.a(var0, var1, var0 + var2, var1 + var3, Theme.window() & 16777215 | -939524096);
         Gradient.rect(var0, var1, var0 + var2, var1 + var3, var4, 32);
      }
   }

   private void drawCrosshair(ave var1, avr var2) {
      if (var1.m == null) {
         ArrayList var3 = new ArrayList();
         if (this.crSpeed.getBoolean()) {
            var3.add(pe.c);
         }

         if (this.crJump.getBoolean()) {
            var3.add(pe.j);
         }

         if (this.crRegen.getBoolean()) {
            var3.add(pe.l);
         }

         if (this.crFatigue.getBoolean()) {
            var3.add(pe.f);
         }

         if (this.crInvis.getBoolean()) {
            var3.add(pe.p);
         }

         long var4 = this.crMilk.getBoolean() ? this.milkLeft() : 0L;
         if (!var3.isEmpty() || var4 > 0L) {
            avn var6 = var1.k;
            int var7 = var2.a() / 2;
            int var8 = var2.b() / 2 + this.crBelow.getInt(8);

            for (pe var10 : var3) {
               pf var11 = Recovered_3m.effect(var1.h, var10);
               if (var11 != null) {
                  String var12 = crosshairTime(var11);
                  int var13 = this.crColors.getBoolean() ? 0xFF000000 | crosshairColour(var10) & 16777215 : -1;
                  var6.a(var12, var7 - var6.a(var12) / 2.0F, var8, var13);
                  var8 += var6.a + 1;
               }
            }

            if (var4 > 0L) {
               String var14 = milkCrosshairTime(var4);
               int var15 = this.crColors.getBoolean() ? -525 : -1;
               var6.a(var14, var7 - var6.a(var14) / 2.0F, var8, var15);
            }
         }
      }
   }

   private static int crosshairColour(pe var0) {
      if (var0 == pe.c) {
         return 9425919;
      } else if (var0 == pe.j) {
         return 10217612;
      } else if (var0 == pe.f) {
         return 13619151;
      } else if (var0 == pe.l) {
         return 16756695;
      } else {
         return var0 == pe.p ? 13224416 : var0.k();
      }
   }

   private static String crosshairTime(pf var0) {
      if (!var0.h() && var0.b() < 32767) {
         double var1 = var0.b() / 20.0;
         if (var1 < 10.0) {
            return String.format(S.d("XeL5t+Zqce+rpQ==", 1509932680), var1);
         }

         if (var1 < 60.0) {
            return (int)Math.ceil(var1) + S.d("bX8=", 1487284906);
         }

         int var3 = (int)Math.ceil(var1);
         return var3 / 60 + S.d("WMY=", -790507769) + (var3 % 60 < 10 ? S.d("8Xs=", 936060754) : "") + var3 % 60;
      } else {
         return S.d("k70=", 203607438);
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
   public int[] previewSize(avn var1) {
      int[] var2 = this.contentSize(var1, this.rows(true));
      float var3 = this.scaleFactor();
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      List var4 = this.rows(true);
      int[] var5 = this.contentSize(var1, var4);
      float var6 = this.scaleFactor();
      bfl.E();
      bfl.b(var2, var3, 0.0F);
      bfl.a(var6, var6, 1.0F);
      this.drawList(var1, var4, var5[0], var5[1]);
      bfl.F();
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
