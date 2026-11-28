package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.font.Fonts;
import com.snowy.z.Recovered_3w;
import java.util.ArrayList;
import net.minecraft.client.gui.FontRenderer;

public final class GuiConfig {
   public static final String CAT = S.d("cAdRlPC1c9UY2uLDfvRslQ==", 644636315);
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
   private static final String HUD_FONTS_MOVED = S.d("64t5tNx4jwot1BiNwiV9hQGVaoHCfIG9gNGhX14t", 522701147);

   public GuiConfig(Configuration var1) {
      this.scale = var1.get(
         S.d("9nI62QsLBYMKpWpZS4Prtw==", -953099405),
         S.d("T4HUIcdDjsr6ew==", 210200280),
         80,
         S.d("kluA7JhSViUzOSFi5TXkXKieGEW3f+VVO7q3PPAlfl+08FZscPznIWzv2bfb2tE/1gUOmWJzqxSXLBrkqr/C3gppi8rRNHZDtyW2yzHmmH8pt0Lo", 1957168451),
         50,
         200
      );
      Property var2 = var1.getCategory(S.d("rJoX2ezgO44nI1gWrxXcyw==", 2090306134)).get(S.d("1NU9xBjz4wtjfw==", -1638620457));
      if (var2 != null && S.d("MDO862CYLcHTqb5GmjA=", -1673283090).equals(var2.getString())) {
         var2.set(S.d("LNkWjTfXlOfDqThLCLWDEg==", -1859561879));
      }

      this.style = var1.get(
         S.d("idK6hl0d30l3PpZh6uqWQQ==", 736600220),
         S.d("xZ/luuen9X8J1w==", -58134588),
         S.d("1ehjlbCmr/uHG6W8", -2108983704),
         S.d(
            "e+zB3oHv24JwSFoUgpRd3B0lGa2wi6Jdy2hUObQjRxDG5lJZmLLH/yWwg6PCARjE5Q+jz/WbdgvORoQ4evOAvhp3qioeIDdlQAt8GiZ/Pu7hA7m3s2q+JqLJH093Fatd0B+ZuBPZXYhL7B21BLFfSOiU11dtFjNQ2WUNcTvRpNGoOXs5CfnVBi6rae29dqRK9EaoUJyenGy5I7msL/5yjlLE4ntkl7c0wIZT1TvlOPJRP7uSxk7FDZrCNspLhRrt/O0b7/4WMBgNEw==",
            -533074668
         ),
         new String[]{S.d("wMBOrBELI2slLL/f", -2036656662), S.d("Vngx7KNxJ2J08T8hBydBHg==", -1783971942)}
      );
      this.scale.global = true;
      this.style.global = true;
      this.dropdownLayout = var1.get(
         S.d("TFhBVYX/ubRR2L7gqViyLA==", -1782486198),
         S.d("VY8dXsH54GZvIxEHJhg0giRGmLfTcyMKg0GoaB7l", 979164767),
         "",
         S.d(
            "GAa0fVp/FBZRReMjlu02EVm12+kPuW/O4WFSUobanJTCAs6l2I7GPJdrJGBv0zDYu0ljros/w493TnrSNff2/d6kGC4/lrnGskvf5qxHL0agfY0E5/z/Q5fW8NcI7M4p64NS0dfDSp6c5siLX4BOElOe3tRhu7Ch88VF0a2Rrvjx7sJKN+CwNqq7NaNUJmGgPKQ7dKIgrqVs7wFkxB1rp1h2iS1v52LO",
            1766490010
         )
      );
      this.dropdownLayout.global = true;
      this.theme = var1.get(
         S.d("YHbaFB0cJyQcJaZ5LCvKmw==", 1806065998),
         S.d("ci4fT635gpy65Q==", 762834670),
         S.d("vv+jSTogbXQ=", -1146771108),
         S.d(
            "p44fNclnrrp+Mck8oZ44pCFfFy9Q0e7RtUPRVsHWXIpMHFyv5P27op0ezAfSCNLI8D91l8TP75nkUr7n8Tfb4vPw92xeFONgwjRGT3hGOr2ZQo1DiT7FfNF9M3MTc0pkPPoUTJb9S474+D7lEdMM3OGhwGju89+g//35iASBHQDCJ7xfRprJLwjfKn4SOQlFaYwZtau+QYsnp3x9qkU+a5LKkkIlA2O4s7dRiwy9c6DLFqjcGRsXAbuHF4EvAoPBnY+cZr49u6f3qcKtiqb/+nbBaLUI8qAneDOQIagPvDyAoFJ/eJXiFxqM/MVWJyImNxp+9M29d2GYJRr9JrOPOcII4f/TTeTY4oOxF/dnXJdoy9g7EZuqZrawgH+kVtYaaY+my2WuxqYgSDsuLd3fySi2n6hB8y3JAPQAWMCUaYkiAolAZTkA/CvvPOyVAvpillvCkHIw6IG9rQqoDSHFVx1c9jYVK7GVpnI3Fk3C+oEOTiGiccRfuhS06XnBk7a0otCgpftCSKG9AilrKuUcr8XLemGLxAbKtDmG2llz3bttot6eoQy7VmRqEcwkFAQ5uiRv4e+t1YaOttNkGaSwXTDwViKVW9bGAEWipC80C3TdkbGUgt/CNihl+fJ6Oj+cemmCSka5d5rcUc8YCWCSESBajvsRwQPrsW5Tn4mjH11WdupgU/XKaaHWMc6XA/jKtv0ptZaVNBB35wqNDX+pGhqAqoXP9/MRLeQiQ+294dJoEQ8s+HLC73qMHbaD3unlFw4+OpQ5vXCAu68P",
            856569006
         ),
         Theme.NAMES
      );
      this.hue = var1.get(
         S.d("jB285bVtXqkvD8q9NnBB1w==", -358674766),
         S.d("snBuJY8b", -214943503),
         210,
         S.d("yvGwNkSm2reRkPm8hXmKMImwkFik5fmPSX2kyDv0STNIJprRSlQ/o5qy62qckgdCMn48tvvN0DZq+4ss9MpQ2w==", 628276207),
         0,
         360
      );
      this.customColours = var1.get(
         S.d("XcMP6xKdNGDKUKClOQqbtg==", 796768991),
         S.d("5fpX5Z//Zki2daLoMnVkQwtcUAPJ4VuFY+NIVA==", 1830835705),
         new String[]{S.d("1FzjtPYDfiof9ztBp0I=", 1327556462), S.d("mXGHjJsXKzF/7L6vSJo=", 1716576762), S.d("12nCyFyL4OZEZKPgLEE=", 1972400374)},
         S.d(
            "mtbO+a5dUg4f+VpDUpNU0V8KFgxjqbvtqfbLqKqRqtQ4oOEa/Th/GaUHP8FEDn6WuHQuP9kC2SCYN0p3wOy4baV6fCc27TvesgXJEoV3aBiUtK0x9ljAmLMLi1GRimgxYIs/+5qZFMMRvzy/QR9cog==",
            -667019398
         )
      );
      this.snow = var1.get(
         S.d("dziq8j0TicS7mk3lCc8ozg==", -2008865938),
         S.d("pzyoow/Tbys=", -595328326),
         true,
         S.d("yrRNEgdVeMkWd4SriID+2+Iv4pTtqE9TeGjPXrg6l0FDcljHUARHYtzKKFtE+pnsoA4Az79gNRFr+gkJrhWHRRFj", 1714293337)
      );
      this.blur = var1.get(
         S.d("tZVOp2koj+5+y+xDP3RkMA==", -1836049484),
         S.d("b+XE3woEIfE=", -1175906146),
         true,
         S.d("qYTrf6OCgkNQ6s3Y6BIvM64aIhFmjBsBBHYwyif2ZHz5KkQf/T6kD611Xt8CwUBccUB+IMoBVif2IE0CcB2b/YtxyiIxIEF/", -2003578768)
      );
      this.petals = var1.get(
         S.d("0NxcITrOQGkyo24BfRSNow==", -1156403224),
         S.d("OfM0JgZazflA+QK3", -331184750),
         false,
         S.d("EwD/WmmeWmlAi/HDwcrxfr5FH98XxLfaX1T88Jmh7wtx7x7HmV+AbDfgAGe1obB9tpLFA0AVfU+mHgRwWJGXP4n9Uyjf+YI7", 941077570)
      );
      this.glow = var1.get(
         S.d("jWMsKcmqzKRMQoAgF+p5cQ==", 167857731),
         S.d("nAGQrNYzaUM=", 1553193481),
         true,
         S.d(
            "cJ5bYakc1Y7a7eYUaxf61eT3aDYmVld+1412cR0J1qtgKimZy3zf4LiJ+rVO2OOs8EyApbayj6b7hLAWsXFX9yhBk4uJNUCw4i3+K7CuCFXkYjSk3r6qvLMrmDs86wfrNvdSMW6Jy/1h5NQPoLTYGJhG",
            1648665839
         )
      );
      String var3 = S.d(
         "QTQsha8B6SyEBCzhVyEBi+cc1yV3ZkXTSE7wzGrDNCZo7JgtxeoVGeDqzzan3EYnaZhhBKJ2PJQ2au/mQ7Hlqvldxv/QURdTcOqJW0dMKddsfvPyPtlKwTIGd5lJkJmA3qsGHjXEx6xDRpqfzcMCTkKZj67fnf6SNOltnkFiTPVCnQ==",
         -985079958
      );
      this.guiFont = var1.get(
         S.d("Cai57vRZ7oxW/pW59KBylQ==", -1019981724),
         S.d("+uaQE0djuCLMkG8z4oDVMw==", 1745893377),
         S.d("oZ4ePrwr7rr6MiBGxUY=", -13374117),
         S.d("IGecUswvY4QwAAk4Rfy7KXBwOQhI8+qfUks/t8YwC/IVADFuWU+KDg==", 1692051554) + var3,
         Fonts.NAMES
      );
      boolean var4 = var1.hasKey(S.d("imFyxqLqlEEY31zX3/cD2g==", 553540211), S.d("R+Gn0wvSUHGo87O49UBNDbb2NbDV0OqfOQOck4H0", -223987579));
      this.listFont = var1.get(
         S.d("tJVJKLeerLVNnRahJCoDng==", -2110188257),
         S.d("hQYWEyHCZ514RGoJxZ4BuDSU3a2ytoyre66MSw==", -1597829266),
         S.d("jHBxuH5zInxokjWyD808j5Al", -1610448863),
         S.d("CyW7i4+AUexds5zvoAi4s8IpNNGXAC6R7yeLcCZ1lhzrOiGhMbHsMSZ3", -109967472) + var3,
         Fonts.NAMES
      );
      this.noticeFont = var1.get(
         S.d("3i/BukS9dJOMbiTXuNsZqA==", 854171774),
         S.d("WksUEvDXzQ/WKhyowNMAi2YJvSG2C9YpF0P3ijfqvZvDYw==", -1100518730),
         S.d("g3ZN1YC4bFJnrixo/UJkNsWA", -1926747115),
         S.d("l8WLd3s/zFVEaGweAePWAgOVi/Opsw5+l6ECHYFPLH6ep2rfGHxAbFigzr+LoeeGDHmXLGNJjfkdII2//k6dZP5P9lfYRJpikjAROAex", -2092100233) + var3,
         Fonts.NAMES
      );
      if (!var4) {
         for (Property var8 : new Property[]{this.listFont, this.noticeFont}) {
            if (S.d("/x7oAkE2GhLgl/F313M=", 832593213).equals(var8.getString())) {
               var8.set(S.d("W/WQGrNLpHJDKJ0HKg+zQTo0", -923691649));
            }
         }

         var1.get(
            S.d("BuGoO8IMhuANw5jP2IQ30Q==", -1875316461),
            S.d("IWHFSrCfviak5qnW3b2RukMGAOb7E2/z5afFs+lu", 1964407610),
            true,
            S.d("nlaA+9tzj6epgcNIghBxzFLuymkMJCmsqcrAYc96uZ4RmXSAT8PeXD6p8zHtStNJe5vD18l/GMqIsq158+pNQVX2h9FBAG7c5s99h/N4puzOS1ddsj5HBQw8HX9vXQ==", 971215461)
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

   FontRenderer headingFont() {
      return Fonts.heading(this.guiFont.getString());
   }

   FontRenderer guiFont() {
      return Fonts.get(this.guiFont.getString());
   }

   FontRenderer listFont() {
      return Fonts.get(this.listFont.getString());
   }

   public FontRenderer noticeFont() {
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
