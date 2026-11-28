package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.font.Fonts;
import com.snowy.z.Recovered_3j;
import java.util.ArrayList;
import net.minecraft.client.gui.FontRenderer;

public final class GuiConfig {
   public static final String CAT = S.d("iorwGERvDjSpjMvGZCkU3A==", 756563871);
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
   private static final String HUD_FONTS_MOVED = S.d("1kZCu4mMScDDpOmAFno0jw2tZZikbdPP8nx34w2e", -1699795993);

   public GuiConfig(Configuration var1) {
      this.scale = var1.get(
         S.d("5szH76JCoJE9i1kfe2Y5AA==", -2073698351),
         S.d("6iXhlM9S64IYoQ==", 186589518),
         80,
         S.d("F+ZbOsGydmpU1ZgXpNutm7wUJiMjU05Dl0FHdKu8WTllW0m0rMO08xcxII8sWFWhZYa/Yvdhvkn9PJGLScUN2QVZ1w9TBf9Wd/V0PMFU5aC+Yn8j", 413116149),
         50,
         200
      );
      Property var2 = var1.getCategory(S.d("qFb8lZBz5oTnKxbQJfQeXw==", 534319609)).get(S.d("0FFjzEAdvPKXCQ==", 1669306548));
      if (var2 != null && S.d("qDHw3V8J2ZyzefbV5LE=", -964448489).equals(var2.getString())) {
         var2.set(S.d("54b2kTxPP5sBAByzmeWLHg==", -1441593873));
      }

      this.style = var1.get(
         S.d("wTBSn81ZXO01QxqFdRl0zA==", 1910193638),
         S.d("gTdUW2O3lMQNjg==", -345976294),
         S.d("INjxVkFhHkZcjqQI", -189938413),
         S.d(
            "7T8d5fX+KtXThaJnXV6zSLDxhD6JXSU0JlB1bmQnuGDycDPUBgN/Yqykf6c/QJTxPGeUXAVl1GKBm4qYolx5nhswPhPgI+X0dwZJ0CdHTF8WgWnhFHscadhJet2pKPgKNqGlnwXXh6H6n3TEZCl53btuo7Um25OgJxWa45HiIKczXgqTl/+zbNqm96vlrWsYSHdzwlRYT9+mqJRu5GgA34Rn2kxR/spXmLgnetYZTmcAlmbxFRBGWOVdsOA1ME63/WqZJL9YamTsIw==",
            1059082073
         ),
         new String[]{S.d("MJ5dWtHdFxHpzT6+", -1577354101), S.d("Yx5E8uPlOT8VSFuDCamUjw==", -122785687)}
      );
      this.scale.global = true;
      this.style.global = true;
      this.dropdownLayout = var1.get(
         S.d("gmEABmdt5RSvk8RcpDeaTQ==", 1322172590),
         S.d("LB7N/7neRQ4OHsh5uo1eFRqiFjReoKjSWTSWp5Gy", 2085530265),
         "",
         S.d(
            "cMYbsJz/+giTmA1LwBJ2bxYiMkxoox9yCWrTwABXGfBXxK0rDvS3OtBvstpO8Iz1YpF07VsUuIK+isdmEpRhpQoPS4SZiFRDoZ2bfqiIvsKYJbUhJ1xP9hTPke8raTqULysdAkyJgYNynWyQMzC4RmdASegnAazLlXZJyKJtl4zo7FdL152E8IFi2YVM0eisfgEiIQE5cgtc2qVdZArMANHKSB9wLitL",
            1566235630
         )
      );
      this.dropdownLayout.global = true;
      this.theme = var1.get(
         S.d("32R8Wfg4BKuDOn97ok6O5A==", -558427618),
         S.d("dxYKQhSdt3YDOg==", 1734935849),
         S.d("GJ8auM+7rs0=", 689931654),
         S.d(
            "Yq3RN7b6ROsNfG5TrPEzeModTu9cfJwIKRVHpK4FyQCNiTZwhGlPtre4oAPlQ9oYt434noIvItNQdQK53JfTJko0Pz6JuE+5nZwd98f127/mk5HSsOXycOIa4jyB+C/FpqGwzOIKbZl99dtMnXTF4s0pwQ23HKC3S3heQImpJFyAUNIRZCvnqvrJLw6mC4Kai3gv4wrZlitRbJdS5rFDX5RkeJpZOt2sesrvfyQvAjDIZlz1tk6qH9XI41/m76dzJA5zXhIjnD/dp29AsSNffHw+Nq59QgKQn0qswMVstW+tKIgv81z/WEqQJrjcoi0ji+CVSr4fk0KMoyOSoiaM8hmTjXwiEMVJg8shUVb5JZ3yWyDD4jNxj2BcMdatrCC/BxCdYHFzBGQcFVbBvmS3k//7BGoVE95r0a0rIUE8xbfKD8SoVhGGNOYD2aHJK4jFbH/l8m6x7EnC9BVq9IYldo55+z/z6Q9oh8WB5mQ7DvJ6+Hnx9qdE78d1TyFMASNYRkuApcsNJox8gth4CiCEs8i+gKqI9jSQgzTO9XdAIUxTJp8jVvWucTOuXHtxDtz/1xmpBbM5jOAfRwjbN4xyh7izxGB81KfHU1ht4kyKj3EWLsADTOKqZ/ijV0Ut3qetSKdc/1inhflO6P2hb7GBazNaSx1t11MuX6ovP1bGiQrBRbnI2IUFEgMZqLJDCD0CaaAkfEQF7tcKcXB2XNTzaU/xyqJHd6zDvG4sQUAbH20aThEj+KobU79BmcR7EwHVP0hCClSeJw0YHfZX",
            1439174199
         ),
         Theme.NAMES
      );
      this.hue = var1.get(
         S.d("VP5Ls2j9zH2DSZCaK5Slog==", -804736747),
         S.d("F/EBTvf1", 1134083465),
         210,
         S.d("pFGPgyc1VQ9eKTsMYhxEEx2AJrQXy0f6A6vohE+0b80LW7iSGKGAdYjIhZtTnLWI97k8q/FDBcG/2+p+npx52w==", 926572879),
         0,
         360
      );
      this.customColours = var1.get(
         S.d("+Qkh4zLSoc5L7Q2XITQXzQ==", 1135247048),
         S.d("9GA/2syB8M21/mzu6qM5e74O/JgTmZ3A2RvG9A==", -1427598329),
         new String[]{S.d("+TGhNXHeh49EtvgtBVQ=", 1255295442), S.d("Ozn9sHrN57KEl22ZZ0o=", -1332868709), S.d("7fzRfKcYa60kHcNplec=", 786506897)},
         S.d(
            "+UEDmSSdsvLS5X8LtJvEy1EQSFgxl+em8bIaMFOsd/YdaS+ljejdQ7Qpci6GKCBIFLXyhxy8KCcpdusBIWRtw/X1JrfYRVtGoYsDdkCYUII9UglsB8usLKcNx7+hnXQG9pKz6mxwHeEqZLyG3KVj0w==",
            -291875758
         )
      );
      this.snow = var1.get(
         S.d("ZlmrRyGngmijvUeitDf/kg==", -839005323),
         S.d("3SPNsP28cjg=", 288070129),
         true,
         S.d("ITrtaTLEYl+Pe6go/Mla2Q1mI0Iipc/sBb4biA1Vww1OboCYtIRKUSWVGam9GLjEW+4G5azihZUu3H3XOH6RV54X", 671851937)
      );
      this.blur = var1.get(
         S.d("9399pcomH6iNztpLGJqolg==", 2045443072),
         S.d("7S3UzStGnhY=", 1230669062),
         true,
         S.d("DFX4HDfIn8Rg2qpdoA0c9IRmHVBriaennU47B491np+q/1+kOkraFudlMahSsYJBtIADkPuaki+A5vO5zQl6v7MPsfeAJ2U7", -285084326)
      );
      this.petals = var1.get(
         S.d("PQaW4gA9bEx9Iix+FPfSIw==", -1542873089),
         S.d("wohm/P4p/g6WjMDI", -683573247),
         false,
         S.d("ZF1gGkgDrA2xsatjuVfXeHqUNhh8JKtPu9ZdNegg5y4mAMJEvMo7BswIlsp/bJh+s72mBo5iTQv0PU02trJRQRZICDqKtyqo", 1141637425)
      );
      this.glow = var1.get(
         S.d("hNBPsg1r9MIKRZT9wrGTyg==", 2061931589),
         S.d("fXGroWRi6tY=", -605738054),
         true,
         S.d(
            "coJ06UOR9JUolLhaoHBlnvPSLg7gRWW1dNBTIypnj7/gQV8EbwqkVNV3R8Xim8TM/bvlYPPy2ZbI3J3X/wYBk9gCCu50mh6q2rACu8pC8NmfIFR4IPumXfW0H/KvlwzPMbeavon2qIVOfT9kT1BlCwe3",
            113646267
         )
      );
      String var3 = S.d(
         "HG97Pjy+xEGZFT/dhxiLeTcKwGLfPvNEIvZEerLLT4elk3HDpk87wuPrKFXUshpTX9PksfMu0QnonI1PuYRcziIO/KZ9LPe/CegbKj9obhw2ktM6wLYHv2Ld89uleLw++DOycZEm3cDr7fHum7SLq1e83Q9Y3Evou56kyF5CSWwdMA==",
         -1478609682
      );
      this.guiFont = var1.get(
         S.d("mPEd1O3ohPKA0bgL3J1SEA==", -1245524822),
         S.d("I2g4N3LH4IhYK/Lk4hK2dA==", -652547522),
         S.d("/EPa1a+wKof/XfQ2EIA=", 1883654852),
         S.d("SA1hZ6Dh2/xaEc12YbA3X9sh46rDEX1JA9+ClKZOPHG50mduCS6CxA==", 1793921267) + var3,
         Fonts.NAMES
      );
      boolean var4 = var1.hasKey(S.d("mLjbgt3TKXV3/93IF4eu/A==", -393545616), S.d("/gIhC6R6vOD/YSEihwYQGKnCbbfAlq2OL5lstQSG", -1300023576));
      this.listFont = var1.get(
         S.d("a5clkdZaWp27jzH4q9BPSg==", 1955822062),
         S.d("pdfWrQa1EGyh7FM1cwtrBXha8NUIFNqzMiOFRw==", -290507158),
         S.d("DPRWRIilh/Xa9yewB9JO5HFr", 1746345491),
         S.d("Rv27moH6Qe/OJzl8tLZrnoTW86jpSzPU41lfCn3iyhQ1YKm9TSGBpJUQ", 1178946781) + var3,
         Fonts.NAMES
      );
      this.noticeFont = var1.get(
         S.d("dKVk8xiO3RjwXK/ZElYVwg==", -982085501),
         S.d("dabEQrRjrdsXAaJgegwLAVj/xN0nthvhz+tZKMh7iCYD+Q==", 61522660),
         S.d("j7hWPlDd8CBvZMbL/VTRq7Yu", 894107521),
         S.d("gcUZe1GUM1WN4U7oiXsSSjCSe0VmIQHV+QarTiDWowL83TeGBXdIbqAqkqJjFTWOUNweABOi86B9BeKpuhWavcACqeaH5Y7ltR1fhzfz", -629770729) + var3,
         Fonts.NAMES
      );
      if (!var4) {
         for (Property var8 : new Property[]{this.listFont, this.noticeFont}) {
            if (S.d("MRJ+u/x5Q4EmwKwpmeg=", -1942816559).equals(var8.getString())) {
               var8.set(S.d("aQv3wMBWEAkGasWiziwkuXxP", -1172936820));
            }
         }

         var1.get(
            S.d("xx7WGBRRFpRrLIe5aPXUXA==", 141931333),
            S.d("P26ypsrx4jBlCLYfUbjBthGP7izDoV8LvdSBZlqE", 1033148352),
            true,
            S.d("TSKx/ybU8jjBTJF1PY/O/du+Rq0DCyJUhzwA1FMCvbX9WG0pMIzaKrKrZSH8FjlEbpobPYlilKSDxv8/MBbm8bpMi62LCABzGFJ50on2P9HWGchdTfdVoOra6nXbLQ==", -1925720344)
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
            Integer var6 = Recovered_3j.parseColour(var5.trim(), 255);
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
