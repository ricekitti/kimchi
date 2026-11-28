package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.font.Fonts;
import com.snowy.z.Recovered_3w;
import java.util.ArrayList;

public final class GuiConfig {
   public static final String CAT = S.d("Rl3/tMkEeqtLroEbA4G6YQ==", -1931065038);
   private final Property scale;
   private final Property theme;
   private final Property style;
   private final Property hue;
   private final Property customColours;
   private final Property snow;
   private final Property blur;
   private final Property glow;
   private final Property petals;
   private final Property guiFont;
   private final Property listFont;
   private final Property noticeFont;
   private final Property dropdownLayout;
   private static final String HUD_FONTS_MOVED = S.d("6GOO3g16HLGwOT7yLKcIllENEXTKr6zK8t5DVXap", 930897374);

   public GuiConfig(Configuration var1) {
      this.scale = var1.get(
         S.d("+6KG9ALLBYo49z7fMXaxQQ==", -1669835114),
         S.d("qbO4567Ts2Upww==", -1076495971),
         80,
         S.d("Hi34jR0+UFNFbjOgx4jFm/9Qus+N4kYQImhdtk+95/XQXibgmOuKkgQlNNY2EgRC0PXggfo3JuZgNngGdXHY/XcW/W8NjByhK669BlXzOVzetbPx", 1351603710),
         50,
         200
      );
      Property var2 = var1.getCategory(S.d("E/ITHN+EMm6V9RkJm2BEUg==", -2063067410)).get(S.d("saZWXeURyb354g==", -877827922));
      if (var2 != null && S.d("cFNOnCvArkcqBUs7onU=", 1745058835).equals(var2.getString())) {
         var2.set(S.d("ZpStZPcHaUb7wGPd/CLNnQ==", -740323208));
      }

      this.style = var1.get(
         S.d("Hs8UkIdEsDTOZibOkyjNXg==", 917225189),
         S.d("CnS64Q0deugFNQ==", -681137975),
         S.d("2epzRRd1JXz4xx/t", 552335425),
         S.d(
            "0jIVNUhNRomXmYeTsSvO7JRC3mL56kuIYD/ophR/bm7WO/1x8iNBS5zIX2x2XPDj9510BWHXDplD51gLDyvk/KXpAI3DPHhiveSFQegV+LzvnrgN/oYNtOIN1Ui1/x6oL8emDzLnsDeRlV5/BU1RLKLh6OfTYJmYgzPbg+YLxKeloRwqiwlQbfkXOdzCASDJGt5uSiaQP4iFH3eg5KxLO0WZ1I/AA6wpzu7c/acsjq3hFdncxNNwtp+V3Ufhs+YKXPueXBBgr8uqNA==",
            13035061
         ),
         new String[]{S.d("577kM4FDaAj3XskU", 2073409381), S.d("P7d9o4w7dNp8HfF4cOoN9Q==", -1103002075)}
      );
      this.scale.global = true;
      this.style.global = true;
      this.dropdownLayout = var1.get(
         S.d("hTlNlcYcUDNs1B8FPZBxxQ==", 1329614010),
         S.d("ptcu6xUtDUUd+vll99nRK2zQLaCQeflLA6ZmMFIb", -1981654686),
         "",
         S.d(
            "DQNDLMhwWvvrJKFj4gGYFmotjfNaDbRcTAFQ3vcxRm6KsmCjbUYeI1tXJ0LXNmrB6PtE95y/lc9Hu/A8GGb5OW5qm7/KOzsggdVnYJ6mUVG882p6Z3IkcuGE8n5nqbrMFhRLQLyUotRSqtvvK93tT8lZ09O/cmBp785fBVJz4B7W4tOAnVl+P7b+yb3fHdJmEYCPFGxRjuSjw8tj8+A9mqcwZkpizNv+",
            -1500084830
         )
      );
      this.dropdownLayout.global = true;
      this.theme = var1.get(
         S.d("8xbN8kXc/b94jJNDz4yvFA==", -61687733),
         S.d("z2Xnbv2haquAlQ==", -197484025),
         S.d("j+vzUXGnS0E=", -98169355),
         S.d(
            "s1d+AyWfcVflS57AkrEzccpIW4kdoVf6p/l/ffTYXPSbjRCNIYqRmAeAPV1DFh10EF3Uobmvk39lGG0KUgs6V8KMK5zPfwA3Hq2QzNA+nJSYhKGBwEB/tNm87V4gyj1/pirIl/QLtvhvtXwUmjUPQdbuKq+Ms7d7p397Qse66+Uyz3fisnz7yIRh0lRwo74mYWHAfAESMbXryR7aEpfJhVU8VEdkyuKPUbrqbc1ePd34E1LO0or4jKdnAx365pjpqowzXcq2C0yMN9mwD2PNHyoa8PZov4S1nLp2SCyFc8YZY/X2BGsYGPZNab9ltsF4JEhA8FA5yhnziqq1DiVE4IbKmvkgJGUJtij12Wnr+OGSlUD16CEn/5iIwdA6P0ZlgYBaN3NznyOjdgmQ8sVOVPMU/soUq8in39+B+93yIE3A+wbJnwLpula8ueGrof/4h08q6f/lr2OSHL8CSbEvwcqD1KwLiQvWlBMY71fbJn0QaQnoUocFlB0sT7seFNhIbg2/AOQ+7D5L6ueUAnlRwjB5L+EjOWjJO/AMRHq5vTd2Ae9auE9TBtIu6953V07HtXfGqXkzzFgns3ccgS59DD4VgxRmFyVkf+fMFow+6loZBjRz9bwPI0P3fobiSL8Ps3ANebRDuDoSVA3GokaRiP0dDUR1knZzRyAPbTkSsm36xllbTZxf1KEEF+D6nV2Xv2H31FyVSRlF2IGL9WeHAGamy/u7tijCBvktKNhA5IWSLnmUK6ACGef3B0ICtIS3F12G6ky0Dj+6XDxS",
            829009336
         ),
         Theme.NAMES
      );
      this.hue = var1.get(
         S.d("VlZO9tx2M8+J1f5zNFmJNA==", 1162481556),
         S.d("A80kaGWc", -840643875),
         210,
         S.d("hfABVVxrXMRRiXXiLeCI31qnEUJDUOf/3RZKJ1Hf+WpSZswytGeGeL1j11BHnHuZYUVu0dHRPHdUIOvanuT6PQ==", 1966307278),
         0,
         360
      );
      this.customColours = var1.get(
         S.d("GIepNlanKYO7eWnszXe3tA==", 1557475331),
         S.d("q502rWnpRUF0EGa7gQgpQPP+07o8Fy6pA5pT4g==", 1575242222),
         new String[]{S.d("S1ZVgcU9ICpueJCQRVw=", 1315435409), S.d("eBnI57dhikDjx68XzBU=", -220641512), S.d("bDv6BKPDbr0VeNVNPFU=", 414386093)},
         S.d(
            "OZ//rnLnO+3xNKs1aF2YeEjDbaOA7b6caHnGxbatb1UI3ZTJjrfoa4hS/y7x8Lp8xVBwQtdLMLyhDGImEYzW6N8K5GjGoYfNGMvaDDU4BvugsPdXCXxJH8O/1v7n/VYLbyqqWBSkqSbhFkk6D6Jxcw==",
            2015293408
         )
      );
      this.snow = var1.get(
         S.d("DhF9T/crGHVA4fUVgzDUBg==", -1369221941),
         S.d("aIecINjZ7FQ=", -931449099),
         true,
         S.d("g+dESW+GK/aT5b5xW501DKicYmKArQwGazNsc0CMQNlCsPjim4ZMce4juGDFJtHbZKKr6jSvXtveE8CUNOAxmNdy", 2147188359)
      );
      this.blur = var1.get(
         S.d("Z1CuJhE90wAZTWn33+Frxw==", 1784577483),
         S.d("h3G7Qwp/YkA=", -1276191367),
         true,
         S.d("lo4BDhgQjzegjrlLyDNZp+YtkFeZX0v51QvWi4yqlqo3JF7wQc+d0M4Z5icav4288O7I7i+GnSSbUKDbXClsBZgvHTY9etBr", 248881754)
      );
      this.petals = var1.get(
         S.d("XAHEgplC7yhds+xo6viRCQ==", -553620964),
         S.d("i0fU/1siUtEXoYnW", 905403761),
         false,
         S.d("IA2aI95ESjUdTID4IQ13s/tBqs3M3VlW8XCP7YJoUA/JVm6Xg27uy6xwoD81X/3hK46j7s306i3ohIJmhpdKOfTXY4tF1rlb", -2000025593)
      );
      this.glow = var1.get(
         S.d("710duQ8hOQqPFGkPfpRf7w==", -1955921098),
         S.d("/LHS2/UX78o=", -461986301),
         true,
         S.d(
            "5EZkbsGNEVJJLZSqT3Q2JlQltNWo+gcVWrdyNTjQ243VOYnqDsbtr+ZhAsDWWNBtMOnScyCgJMgagCw0vhXoaIu3h64CqaTxODVPS2iV7Dm88GrL0iHLpGNPukWg5d//JPbYToItaMBTVF+YD4J6Fk6H",
            160330683
         )
      );
      String var3 = S.d(
         "h6sa3P2kom3fRYpnRii/rIR8Wt8MZa/U1NChO0Kvc2CHlwi1zz2Ga4oQJfGg5G4EJFgZqwxRIerymXp/lt3DhIc6IIX8Y6kFOILMufH1iWByzA8L0hMStvH2JVcRjQpLKzF9mjHA5mvoGT4RUz7FS5WmVEnGg4VQcRzLb/bak5Dj8g==",
         629558988
      );
      this.guiFont = var1.get(
         S.d("Aut9Nn5yKskOgGZ4ByB3pA==", 1764212697),
         S.d("sgYdb8igfLonkYxr57eIPw==", 2045534069),
         S.d("XPC07+os5GF4cmwnWI0=", -1211218250),
         S.d("NM95idlPnwvrh+UOoAR04n6L3W9dh4IwtmecRPvceByo9YohGV5EeQ==", 545256391) + var3,
         Fonts.NAMES
      );
      boolean var4 = var1.hasKey(S.d("C4cpwu5N2c9H4BME+jM9Sw==", 229304979), S.d("lsT/G2BMJs34ds2yzn9KcPV9vUMarryat733ReL1", -752876002));
      this.listFont = var1.get(
         S.d("Rf6rPpra9qs/LaI8UTUt5A==", 926547934),
         S.d("f5jN6S0XuSUotMOEBASAEAJEBBqtfw3AKxxCKw==", -1116794998),
         S.d("SwqmTMqxYeLpjCc9mAL9Mlf4", 1852364700),
         S.d("/b+Lk8bbCGSyQzeQRw48R7G60omoX9d7p6RleYp93GLLgIBCEzuhjy4M", -1500187081) + var3,
         Fonts.NAMES
      );
      this.noticeFont = var1.get(
         S.d("vlgNo6xV4ToA6XF4ZoZ6pA==", 1823985311),
         S.d("NqHqEi4txl+wZn1RN+rA2V2/J8eyGk8iECpDablyWjVF2A==", -930735243),
         S.d("GvxIqCFL9m7v9mVu3Vn0HzL2", 1288088883),
         S.d("YPSMTC+RJ0LJdCtGt0Y7Xy9TRYjnA/svLnyRpKt39x9I8xJF5V2qgNhXg5lmW8nAEPhobKFBCpJe+f3wEMpNsOej3MHH7nnPeUTJ4Myc", -1577046060) + var3,
         Fonts.NAMES
      );
      if (!var4) {
         for (Property var8 : new Property[]{this.listFont, this.noticeFont}) {
            if (S.d("VciINWqIaL72D7JWFT4=", 1140879128).equals(var8.getString())) {
               var8.set(S.d("Xb0Ba/sv/+JE4+mKbDIoP+KU", 1706191655));
            }
         }

         var1.get(
            S.d("8rfHO/t41pYJie14WQ5f+A==", -258190840),
            S.d("0eaxlAevwhvReTWxsAidD3beMWhP2apVMBrOL5lv", 200847226),
            true,
            S.d("njxZFT3zie5qzbG69x77gPNi+UPczwAG3JmELDrCZyjqzhGywlNx/ZoCOCY+bjbFLGIZUsuR9C3uBYcOPoNf+IdL2rd/7/66yP2Z3pkhFsal0cGFIGjBhSa+p9n3gw==", -138815199)
         );
      }
   }

   Property scaleProp() {
      return this.scale;
   }

   Property styleProp() {
      return this.style;
   }

   String style() {
      return this.style.getString();
   }

   Property dropdownLayoutProp() {
      return this.dropdownLayout;
   }

   Property themeProp() {
      return this.theme;
   }

   String theme() {
      return this.theme.getString();
   }

   Property hueProp() {
      return this.hue;
   }

   Property customColoursProp() {
      return this.customColours;
   }

   int[] customColours() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.customColours.getStringList()) {
         if (var5 != null && !var5.trim().isEmpty()) {
            Integer var6 = Recovered_3w.parseColour(var5.trim(), 255);
            if (var6 != null) {
               var1.add(var6 | 0xFF000000);
            }
         }
      }

      if (var1.isEmpty()) {
         return new int[]{-10701825, -7353345, -36975};
      }

      int[] var7 = new int[var1.size()];

      for (int var8 = 0; var8 < var7.length; var8++) {
         var7[var8] = (Integer)var1.get(var8);
      }

      return var7;
   }

   Property snowProp() {
      return this.snow;
   }

   Property guiFontProp() {
      return this.guiFont;
   }

   Property listFontProp() {
      return this.listFont;
   }

   Property noticeFontProp() {
      return this.noticeFont;
   }

   Property petalsProp() {
      return this.petals;
   }

   boolean petals() {
      return this.petals.getBoolean();
   }

   Property glowProp() {
      return this.glow;
   }

   public boolean glow() {
      return this.glow.getBoolean();
   }

   Property blurProp() {
      return this.blur;
   }

   boolean blur() {
      return this.blur.getBoolean();
   }

   avn headingFont() {
      return Fonts.heading(this.guiFont.getString());
   }

   avn guiFont() {
      return Fonts.get(this.guiFont.getString());
   }

   avn listFont() {
      return Fonts.get(this.listFont.getString());
   }

   public avn noticeFont() {
      return Fonts.get(this.noticeFont.getString());
   }

   int scalePercent() {
      return this.scale.getInt(80);
   }

   int hue() {
      return this.hue.getInt(210);
   }

   boolean snow() {
      return this.snow.getBoolean(true);
   }
}
