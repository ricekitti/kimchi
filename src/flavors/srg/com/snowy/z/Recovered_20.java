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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

public final class Recovered_20 extends Gui implements HudMovable {
   public static final String CAT = S.d("is+NM/HAKK2kCfYktlK6PfoI", -1732597715);
   private static Recovered_20 instance;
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
   private static final ResourceLocation INVENTORY = new ResourceLocation(
      S.d("T4GFZe6oXfQFZhnr/yeoC9AUcXzYtFOiZXwDCttd2Atma83hq430rIMo5/R60/tx1eg51FjNhqLaXZygc/8DZ3mlFlKPeL+J", 529593578)
   );
   private static final int ICON = 18;
   private static final int ROW = 20;
   private static final int PAD = 4;
   private static final int MILK_COLOUR = 16776691;

   public Recovered_20(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("lZo4J7UhvjTra0sAh94H5zTY", -1416377952),
         S.d("4utmBS9BeeIhya2vu78=", -921849133),
         false,
         S.d("EBGZUsZID3QNLvY+hgrABLhEMbPFcLGKu3/ll1g3qr7civmxtkJhBqfVU3ZPEMRnkBEAK6A0UvF9C9lG6tVx2c3y5hc7m5AgGoe0XQ==", 1355259003)
      );
      this.showIcon = var1.get(
         S.d("JNjO8IqUFp+OAz5b+AUw+88q", 1739711395),
         S.d("ccFzTnd2do+DluHreMOPETEx", -1137663678),
         true,
         S.d("x/usnEqUNeN9qWH2w9LagkZCby7SjI6aEJVSjKF/+wX0nXKAfps=", -839216667)
      );
      this.showName = var1.get(
         S.d("1WRR7G+wp7q6z28g5SwjVx0G", 213840187),
         S.d("C86hlVimzb5SK96qOmD0rc08", 1552224217),
         true,
         S.d("2C5cI1Sr0qqc3epEMb7ktKUTr0Ph/PuYGGQ/qkt+zN+Eakx0mfU=", -1996320344)
      );
      this.showLevel = var1.get(
         S.d("fW0XlpuZkxY5JMajz948tkQ1", 474790106),
         S.d("DwNQ0LG9NHHTOxV3kxV9TuLASJU=", -2099466363),
         true,
         S.d("Ej1rQsR8vBX4htDK5UuHM5cJAL6HGw8Yd1hCMpIBGZzSH11lTZQLfw==", -1872937255)
      );
      this.showTime = var1.get(
         S.d("33XKKA9dDdps3VrIoFHoC07T", 1663207567),
         S.d("OO5vku7fwFrvBIy0ln9XmXL5", -1201187336),
         true,
         S.d("ja34iII1410EVLKg6P51167ge6RdRuT4Ww+xM9aHtDg=", -679132868)
      );
      this.background = var1.get(
         S.d("oUcnbieDApTwASrIhecS/n4V", 62572721),
         S.d("KehzyWI21kOD1h9kWG8n7h2kiVU=", 241193866),
         true,
         S.d("5Xjw+GYQZPO6P35uOR5tWnQb9eclgk37TGg3OhRwxEfQAw/tENsI1bdFtP31dMl9cEuUiB3xY4KSJ4uK", 1926141546)
      );
      this.nameInColour = var1.get(
         S.d("kJzZOi/fbVvLvyBA42msraaG", -1921701678),
         S.d("c93r7whAUtFOp8FfuAbdug3WjUVpq0Khgxedck5fW/N9MwhmIhf3P88l", 1196640127),
         false,
         S.d("4BGYT7ohBPJzsiAIIH/bASNmLxYqMSvxerH5WYqsI9kqsH8okS+dy+MVgZ0/C4aHNDEsMKxwJnxvsQq2RdU=", -1409588989)
      );
      this.scale = var1.get(
         S.d("H1i5m6MZDzzUjDYi9lUNW6Y4", 1038839019),
         S.d("8XQPeobH2TXeSQ==", 882004971),
         100,
         S.d("Bp+WC33xqeGlDiLBeRNO+8cSqIoHuCRsJ1h9Gg==", 1654726472),
         50,
         200
      );
      this.hudX = var1.get(
         S.d("uRBWyn0vEjjhtM9rpCmX2Spw", -382202497),
         S.d("lFDdotKsiMKapDtj5S5Hn42xKwP88bOrkNXo7Q==", 1505267646),
         0.5,
         S.d("DcWbwaZ0+K1Q0hYeCyjxq2mE1yExp3FzrfkylSYLXekw1rEGPmSUelbzf4jv2eMZkkv235tKqmggXmTRoNY5neKC4xLC5InfSEKeXA==", 598570047),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("8LCsLbC0Hc/YU3yaTbUSX/kr", 1262694156),
         S.d("7BQv5tQMQ9VamAcW7LwaRsvICgnv9T4aJT5vaQ==", 1655046437),
         0.08,
         S.d("bsKhZVfZ4KODKezFZgeJ1jQ5kXwrDkY3B9g+XcAoVyk0dyxpdMQFWu0fEvAw/Sa4dgnvBY1DAF38tNVEBZTAkJ3AmMVP4zTM", 2121064929),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
      this.listSpeed = var1.get(
         S.d("eUy9BQYU1AtbLFhKP/HNEOmR", -779779388), S.d("QWtoLpqYuQzDSrey4CjieUWalI8=", 276692757), true, S.d("KvFdhTpc2El0EJjGbpyjCMBtYK/DFxS3", -953130624)
      );
      this.listJump = var1.get(
         S.d("ekMfj/p0/1SThf+3taDd0mLX", 801553281),
         S.d("wWRwi/lRPfHhuoxqxbXGLqMU44b0Ua3QrIQD46N6", 1373491467),
         true,
         S.d("f3Z6SIUzPabaZjHFu7y2zguaHG8gqgD/T47MoVEO7QimXQ==", -1317994353)
      );
      this.listRegen = var1.get(
         S.d("l/j+RI9niTlhlNZ3xzaEEaz+", -665265277),
         S.d("jYkzsUrnO/hob7tLa4IMu8l3dZdBTtusspMcelmZIvymiQ==", -1797339728),
         true,
         S.d("YEjsBvna3fsNBM/igwIDv3SWweCKZrsb4LSaZ+ovlN48WdI3y54=", 1301892330)
      );
      this.listFatigue = var1.get(
         S.d("IupRSLsp2YXrnjotA7rljz0Y", -760761763),
         S.d("8EIwTx5uLiq2TjnQdHFi0+hvhkayfVY/ykQ1OSlUvO7vbZn7lzI=", -343225907),
         true,
         S.d("QcAsUbh/8HoDNMaKlP02DH6wotHGtTJqSaOsbE5/aHffS2gsDx9FKlqu", 2074107220)
      );
      this.listInvis = var1.get(
         S.d("xyC76G8h3V2eu7yhCTftA73i", 1993595482),
         S.d("CoSu0w6JkUmRbZyQhViDL9Fo8GIFPRInov3NgcIpqbaTHw==", -1982349527),
         true,
         S.d("HztbOKVFgSsfrsyTot9kG6NdbAsebLjV8okDx9vpqvtUAySdeMk=", -1954284753)
      );
      this.listMilk = var1.get(
         S.d("bz7nPqmfEY4t6UyFFpvJ9u2M", -1368346269),
         S.d("ERj2vtexEDzhx4voPsyAnyY8", 370993059),
         true,
         S.d("gYqOGgwn7L7WSU6tUMcy4NjNU4e6uJi5ed26+Vcj+MaR1j3IWZ0PTrcYARL1CfKe+NAqBrwoU9M6D/3lp6ioAhCKfrYqcbKtjiFzbOY2pd2fQQBgaNDwDw==", -367368003)
      );
      this.listOther = var1.get(
         S.d("N3q6g585GmnHBnrMmmwo1BQI", -1935352470),
         S.d("xZk85ObS6C0UJKPmb2lHPwABS3nQDowmAMac8Y1uDXuSwoPj", 91033676),
         true,
         S.d("JGD40y0WWUvagBYkmctYvh2RsJ/9RvwboqTs6+vaXcHkZH7PDQ3nuZO/13wIk6QAM+o=", 1518641078)
      );
      this.crosshair = var1.get(
         S.d("Vu4m9NNDfne35x9aDpSXPVpM", 553702545),
         S.d("YkDqtACncisTBGwJ/fWsHzkAvpx2mftwjWEEG6+cd7snGFngyqs=", -1680732100),
         false,
         S.d("JhdPcZh5wUSvJ94T8mEBpbZsO6HL0AYyKeBUIzGOnRMMg/yxWEiwQ4NDPzUlFqioa9gFqsMsdFTVXh4IO3ne71qEbh+e9CrC", -432269128)
      );
      this.crBelow = var1.get(
         S.d("MaB5bdqvngLtiAVcLg8WdSQN", -1252040999),
         S.d("LPSykl4G7ifY8DzPYaxnI9bbGIOFpaya30Av2wHiutk=", -490205788),
         8,
         S.d("tlukjjrG3vVuwhcT4fisXwTHg14SVTgwWgD+MBa2Bym/Bqlu15FsUYDjS8cq7OgaPMYThtCLvK+HOeQHOQrwsTH/A0U=", -1850891107),
         0,
         40
      );
      this.crSpeed = var1.get(
         S.d("fdERIoV6qCEqZBrTHNJ+fkeF", 1827979634),
         S.d("FJfwhSlae5wuFgv0vrSe8tGdXF/bTqo7rPMd9KL9", -1028043383),
         true,
         S.d("BUvo4F4b2z4HJUstRe+UmB+JtvqKTTTAXtyQTlOFGZkD2atvp5uqPye8NwW7TPIITp7c9A==", -1024798834)
      );
      this.crJump = var1.get(
         S.d("uYNHXqzD6jCZbsVbu8wDy6E3", -1282503610),
         S.d("iuLIHPi85cuJh4KLO1+4rh5zugMy/WCaC+x8XdCIl7atFqsZlZexjQ==", -1453757278),
         true,
         S.d("LEInpWGSaKz7apIoWof8RzrpKyoiNdtgiEfn/fKE/6q4zjPnebKolDamTGSQcbhxdH4scIHLwIg0j2biGW0=", 984499611)
      );
      this.crRegen = var1.get(
         S.d("jzd848g3pxeOu061+D7pZn/X", 1671196374),
         S.d("6Ea0/shMK3vftBDp4f4N11U+YaZ/Y+ceqOg4vvh9Q5fOzQOfEgRgGX8NfVw=", 1560345970),
         true,
         S.d("a010rw3DopP+qUQUehvyS5mxcGgWXJtGwdSmyF4mceUQpebBnepTde+WOHYOtuO5IVqp2nr/AvGDVOpQWN2Mrbwm", 349469249)
      );
      this.crFatigue = var1.get(
         S.d("M34aLUwDBr8vNMSWphLIe3bF", -1267178077),
         S.d("LMbNvrfqwnc+9oJ/FRyu8BaM1P1OWHSdYqvF0zCLaZ31ic0ruSHTC1ChevFSmlfH", 865694336),
         true,
         S.d("n/OhrstFyeoThgok1Kg7/0BrA2118RCrrvl5JcsCNTxGnKWHtxCPTQoV0kNWmqiwGSaxESN48Pi/hEg57V1OvgG4dGO/eQ==", 671272679)
      );
      this.crInvis = var1.get(
         S.d("UsjOKLbde7Po3hlWZQ09BkmY", 981929416),
         S.d("W//Su/QhqMsvMNtfb9GHxY40QbDVvGDQV4fSAWxLq1G3A3eVBMQM99/ACHE=", -733350246),
         true,
         S.d("zlMuhNb1qs1r5kxdYhcWlEUWHgTyNv5PyFBm0AZDtLnc6TgRwPZcBdmstuI6s4z5HOB1PyfcXsI+opPp2mHIqQbB", -1552960790)
      );
      this.crMilk = var1.get(
         S.d("9/DOgrVckbsI8oCGr4zl/WBt", -1411706825),
         S.d("cKS47tM8A4NxMEfpRSQ67PBs/otjSy7NnrOoLg==", 43121450),
         true,
         S.d("H7lvdilaC0B+ATmnXYMCL96q26YQeuZ8sit2Zz9dxbnYOfhvIB76WMDjjF4TWx152kg=", -416446534)
      );
      this.crColors = var1.get(
         S.d("DboR8WZmollWya8/qF505J2i", 1260982744),
         S.d("tXisGszxpcF/wL2ghbNEzzlw38AIrGJak5KoxPXh+8k5Zw==", -224632253),
         true,
         S.d("86T1O4bZWsZm7mrzFk6R2Dolbjsvws5Z2AH6Vx3WxmNSOetezyL8rxu/tMBGyPofjWxxDa6VCQKJxgTs+YkXfzPTOgX3GHaKcQGfAYbEN5T38GEI2eGlYg==", -406057212)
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

   private List<Recovered_20.Row> rows(boolean var1) {
      ArrayList var2 = new ArrayList();
      Minecraft var3 = Minecraft.func_71410_x();
      if (!var1 || var3.field_71439_g != null && !var3.field_71439_g.func_70651_bq().isEmpty()) {
         if (var3.field_71439_g == null) {
            return var2;
         }

         for (PotionEffect var5 : Recovered_3m.withHidden(var3.field_71439_g.func_70651_bq())) {
            Potion var6 = Potion.field_76425_a[var5.func_76456_a()];
            if (var6 != null && this.showInList(var6)) {
               String var7 = I18n.func_135052_a(var6.func_76393_a(), new Object[0]);
               if (this.showLevel.getBoolean() && var5.func_76458_c() > 0) {
                  var7 = var7 + S.d("jPk=", -856799363) + roman(var5.func_76458_c() + 1);
               }

               var2.add(new Recovered_20.Row(var6.func_76392_e(), var7, duration(var5), var6.func_76401_j()));
            }
         }

         long var8 = this.milkLeft();
         if (var8 > 0L && this.listMilk.getBoolean()) {
            var2.add(new Recovered_20.Row(-1, S.d("Nnd1g55bAls=", -1480538138), milkListTime(var8), 16776691));
         }

         this.sortByWidth(var2);
         return var2;
      } else {
         var2.add(
            new Recovered_20.Row(
               Potion.field_76424_c.func_76392_e(),
               S.d("fG+YqGXQcVnBmW9O980VDQ==", 779183276),
               S.d("aSsfHNm1VUM=", -1268703283),
               Potion.field_76424_c.func_76401_j()
            )
         );
         var2.add(
            new Recovered_20.Row(
               Potion.field_76430_j.func_76392_e(),
               S.d("uERHhIyse2xaSCD9lSqW51HyGIY=", 945148928),
               S.d("G2rUUTTvKws=", -1030216173),
               Potion.field_76430_j.func_76401_j()
            )
         );
         var2.add(
            new Recovered_20.Row(
               Potion.field_76428_l.func_76392_e(),
               S.d("orhD0mzha071nCafRiiJawaumTRg9kDS", -858666523),
               S.d("Uvs3n2z1Hlo=", 1149190812),
               Potion.field_76428_l.func_76401_j()
            )
         );
         this.sortByWidth(var2);
         return var2;
      }
   }

   private void sortByWidth(List<Recovered_20.Row> var1) {
      final FontRenderer var2 = Minecraft.func_71410_x().field_71466_p;
      Collections.sort(var1, new Comparator<Recovered_20.Row>() {
         public int compare(Recovered_20.Row var1, Recovered_20.Row var2x) {
            return Integer.compare(Recovered_20.this.rowWidth(var2, var2x), Recovered_20.this.rowWidth(var2, var1));
         }
      });
   }

   private int rowWidth(FontRenderer var1, Recovered_20.Row var2) {
      int var3 = 0;
      if (this.showName.getBoolean()) {
         var3 = Math.max(var3, var1.func_78256_a(var2.name));
      }

      if (this.showTime.getBoolean()) {
         var3 = Math.max(var3, var1.func_78256_a(var2.time));
      }

      return var3;
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("yq0=", -1394115763);
         case 2:
            return S.d("t0HuTQ==", -866897603);
         case 3:
            return S.d("2DLT9xvB", -1226661084);
         case 4:
            return S.d("/l6qdw==", 1986410708);
         case 5:
            return S.d("ZtU=", -124346079);
         default:
            return String.valueOf(var0);
      }
   }

   private boolean showInList(Potion var1) {
      if (var1 == Potion.field_76424_c) {
         return this.listSpeed.getBoolean();
      } else if (var1 == Potion.field_76430_j) {
         return this.listJump.getBoolean();
      } else if (var1 == Potion.field_76428_l) {
         return this.listRegen.getBoolean();
      } else if (var1 == Potion.field_76419_f) {
         return this.listFatigue.getBoolean();
      } else {
         return var1 == Potion.field_76441_p ? this.listInvis.getBoolean() : this.listOther.getBoolean();
      }
   }

   private long milkLeft() {
      long var1 = this.milkEndAt - System.currentTimeMillis();
      return var1 > 0L ? var1 : 0L;
   }

   private static String milkListTime(long var0) {
      int var2 = (int)((var0 + 999L) / 1000L);
      return var2 / 60 + S.d("008=", 1458755812) + (var2 % 60 < 10 ? S.d("/74=", 702501695) : "") + var2 % 60;
   }

   private static String milkCrosshairTime(long var0) {
      double var2 = var0 / 1000.0;
      return var2 < 10.0 ? String.format(S.d("L7/XqnbPgIiD4w==", 526858031), var2) : (int)Math.ceil(var2) + S.d("GpA=", 513019673);
   }

   private static String duration(PotionEffect var0) {
      if (!var0.func_100011_g() && var0.func_76459_b() < 32767) {
         int var1 = var0.func_76459_b() / 20;
         return var1 / 60 + S.d("83k=", -55451714) + (var1 % 60 < 10 ? S.d("ukc=", -226764871) : "") + var1 % 60;
      } else {
         return S.d("erHtCR9TsugDZA==", 243924815);
      }
   }

   private float scaleFactor() {
      return Math.max(0.5F, Math.min(2.0F, this.scale.getInt(100) / 100.0F));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
         boolean var3 = var2 != null && var2.func_71039_bw() && var2.func_71011_bu() != null && var2.func_71011_bu().func_77973_b() == Items.field_151117_aB;
         if (var3) {
            this.milkUseLeft = var2.func_71052_bv();
         } else if (this.wasDrinkingMilk && this.milkUseLeft <= 1) {
            this.milkEndAt = System.currentTimeMillis() + 30000L;
         }

         this.wasDrinkingMilk = var3;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !(var2.field_71462_r instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            FontRenderer var4 = var2.field_71466_p;
            int[] var5 = this.contentSize(var4, var3);
            float var6 = this.scaleFactor();
            int[] var7 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var7[0], var7[1], 0.0F);
            GlStateManager.func_179152_a(var6, var6, 1.0F);
            this.drawList(var4, var3, var5[0], var5[1]);
            GlStateManager.func_179121_F();
         }

         if (this.crosshair.getBoolean()) {
            this.drawCrosshair(var2, var1.resolution);
         }
      }
   }

   private int[] contentSize(FontRenderer var1, List<Recovered_20.Row> var2) {
      int var3 = this.showIcon.getBoolean() ? 18 : 0;
      int var4 = 0;

      for (Recovered_20.Row var6 : var2) {
         int var7 = 0;
         if (this.showName.getBoolean()) {
            var7 = Math.max(var7, var1.func_78256_a(var6.name));
         }

         if (this.showTime.getBoolean()) {
            var7 = Math.max(var7, var1.func_78256_a(var6.time));
         }

         var4 = Math.max(var4, var7);
      }

      int var8 = var3 + (var3 > 0 && var4 > 0 ? 3 : 0) + var4 + 8;
      int var9 = var2.size() * 20 + 4;
      return new int[]{var8, var9};
   }

   private void drawList(FontRenderer var1, List<Recovered_20.Row> var2, int var3, int var4) {
      if (this.background.getBoolean()) {
         drawCard(0, 0, var3, var4);
      }

      int var5 = this.showIcon.getBoolean() ? 18 : 0;
      int var6 = 4 + var5 + (var5 > 0 ? 3 : 0);
      byte var7 = 4;

      for (Recovered_20.Row var9 : var2) {
         if (this.showIcon.getBoolean() && var9.iconIndex >= 0) {
            this.drawIcon(var9.iconIndex, 4, var7);
         }

         boolean var10 = this.showName.getBoolean() && this.showTime.getBoolean();
         if (this.showName.getBoolean()) {
            int var11 = this.nameInColour.getBoolean() ? 0xFF000000 | var9.colour & 16777215 : Theme.text();
            var1.func_175063_a(var9.name, var6, var7 + (var10 ? 1 : (18 - var1.field_78288_b) / 2 + 1), var11);
         }

         if (this.showTime.getBoolean()) {
            int var12 = var10 ? var7 + 10 : var7 + (18 - var1.field_78288_b) / 2 + 1;
            var1.func_175063_a(var9.time, var6, var12, Theme.textDim());
         }

         var7 += 20;
      }
   }

   private void drawIcon(int var1, int var2, int var3) {
      Minecraft.func_71410_x().func_110434_K().func_110577_a(INVENTORY);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      this.func_73729_b(var2, var3, var1 % 8 * 18, 198 + var1 / 8 * 18, 18, 18);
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
         Gui.func_73734_a(var0, var1, var0 + var2, var1 + var3, Theme.window() & 16777215 | -939524096);
         Gradient.rect(var0, var1, var0 + var2, var1 + var3, var4, 32);
      }
   }

   private void drawCrosshair(Minecraft var1, ScaledResolution var2) {
      if (var1.field_71462_r == null) {
         ArrayList var3 = new ArrayList();
         if (this.crSpeed.getBoolean()) {
            var3.add(Potion.field_76424_c);
         }

         if (this.crJump.getBoolean()) {
            var3.add(Potion.field_76430_j);
         }

         if (this.crRegen.getBoolean()) {
            var3.add(Potion.field_76428_l);
         }

         if (this.crFatigue.getBoolean()) {
            var3.add(Potion.field_76419_f);
         }

         if (this.crInvis.getBoolean()) {
            var3.add(Potion.field_76441_p);
         }

         long var4 = this.crMilk.getBoolean() ? this.milkLeft() : 0L;
         if (!var3.isEmpty() || var4 > 0L) {
            FontRenderer var6 = var1.field_71466_p;
            int var7 = var2.func_78326_a() / 2;
            int var8 = var2.func_78328_b() / 2 + this.crBelow.getInt(8);

            for (Potion var10 : var3) {
               PotionEffect var11 = Recovered_3m.effect(var1.field_71439_g, var10);
               if (var11 != null) {
                  String var12 = crosshairTime(var11);
                  int var13 = this.crColors.getBoolean() ? 0xFF000000 | crosshairColour(var10) & 16777215 : -1;
                  var6.func_175063_a(var12, var7 - var6.func_78256_a(var12) / 2.0F, var8, var13);
                  var8 += var6.field_78288_b + 1;
               }
            }

            if (var4 > 0L) {
               String var14 = milkCrosshairTime(var4);
               int var15 = this.crColors.getBoolean() ? -525 : -1;
               var6.func_175063_a(var14, var7 - var6.func_78256_a(var14) / 2.0F, var8, var15);
            }
         }
      }
   }

   private static int crosshairColour(Potion var0) {
      if (var0 == Potion.field_76424_c) {
         return 9425919;
      } else if (var0 == Potion.field_76430_j) {
         return 10217612;
      } else if (var0 == Potion.field_76419_f) {
         return 13619151;
      } else if (var0 == Potion.field_76428_l) {
         return 16756695;
      } else {
         return var0 == Potion.field_76441_p ? 13224416 : var0.func_76401_j();
      }
   }

   private static String crosshairTime(PotionEffect var0) {
      if (!var0.func_100011_g() && var0.func_76459_b() < 32767) {
         double var1 = var0.func_76459_b() / 20.0;
         if (var1 < 10.0) {
            return String.format(S.d("JiX0CPnNabmndQ==", 612709983), var1);
         }

         if (var1 < 60.0) {
            return (int)Math.ceil(var1) + S.d("qJc=", -23619017);
         }

         int var3 = (int)Math.ceil(var1);
         return var3 / 60 + S.d("uZk=", -2067974826) + (var3 % 60 < 10 ? S.d("zcM=", 488791635) : "") + var3 % 60;
      } else {
         return S.d("S9c=", -1680516660);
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
   public int[] previewSize(FontRenderer var1) {
      int[] var2 = this.contentSize(var1, this.rows(true));
      float var3 = this.scaleFactor();
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      List var4 = this.rows(true);
      int[] var5 = this.contentSize(var1, var4);
      float var6 = this.scaleFactor();
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var2, var3, 0.0F);
      GlStateManager.func_179152_a(var6, var6, 1.0F);
      this.drawList(var1, var4, var5[0], var5[1]);
      GlStateManager.func_179121_F();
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
