package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_1w {
   public static final String CAT_KEYS = S.d("E4J62OjIZf0nTOZZy8lGBuSVIFCie4l3", -1465669308);
   public static final String CAT_COLUMNS = S.d("b6yyOgP3EUiauWR21SRgLHD48AAJgMoJfmbv3haa", -1573087243);
   public static final String CAT_GENERAL = S.d("LRUTLL1OYb7Y8N9Qx+pstmADjqPrH3tIcsiTzpBl", 175639924);
   public static final String CAT_APPEARANCE = S.d("T7uwTxG0DZ5LGyHi0T9+C/WCb4Xc/JFr0s4F+6hd8/zyWvmL", 1384146904);
   public static final String CAT_STATE = S.d("nuVjezR7D4I4EHbmHFjqleIJhVcbOYqyMn4=", -1396274356);
   private final Configuration configuration;
   private final Map<String, Property> columnProps = new LinkedHashMap<>();
   private Property hypixelKeyProp;
   private Property urchinKeyProp;
   private Property seraphKeyProp;
   private Property auroraKeyProp;
   private Property bedlifyKeyProp;
   private Property showRanksProp;
   private Property teamsProp;
   private Property teamPrefixProp;
   private Property showYourselfProp;
   private Property hideTeammateProp;
   private Property keylessModeProp;
   private Property winstreakModeProp;
   private Property encountersTimeoutProp;
   private Property sortByProp;
   private Property sortModeProp;
   private Property themeProp;
   private Property bgOpacityProp;
   private Property bgColorProp;
   private Property headerColorProp;
   private Property borderColorProp;
   private Property borderWidthProp;
   private Property cornerRadiusProp;
   private Property fontSizeProp;
   private Property xPosProp;
   private Property yPosProp;
   public static final String CUSTOM = S.d("E/qqFOpqaicJ/p8+", 1879964470);
   public static final String DEFAULT_THEME = S.d("vvf0uf8dV7o=", -2039352536);
   private static final String COLOUR_HELP = S.d(
      "Z97KlmAA5t6+xN7+m3cV1H89S1AJsuWFmL1VTotcLFlGyZmZOB9sm3scAz6cL7RIVfKL7uePpsRZMXJbmBxLsDQ3srl3FahPwDIFSms3KPZVBHYpyL0kiJ3Q47JUQvYyZYny0yvg7CdcOdZF5RkS0K1CS03FtJQxrkwvKhqeZMqm8lYpu8GeFyjSpNG5mnG7XskDkdkPNLUkLJxLBU2A5BPJJsRJwUnN",
      861515342
   );
   private static final Map<String, String[]> THEMES = new LinkedHashMap<>();
   private static final String[] THEME_NAMES = new String[THEMES.size() + 1];

   public Recovered_1w(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   public Configuration getConfiguration() {
      return this.configuration;
   }

   private void load() {
      this.hypixelKeyProp = this.configuration
         .get(
            S.d("VM6VCh7+T3X2MqjK8pF9r3Oa0kz7GAK1", 1054267651),
            S.d("f8vTgjx8rReQJmlOUKwN0Posx4UXpzuelJNnVqnV", -1833797799),
            "",
            S.d("F1Fdy7GG64J/iTf90vbqdGpuEQgh6ARpwYbzpKM3UVFI+NC+qJPGHrk36sXdsi5nftHyLwu4hUGzaYkp", -562141148)
         );
      this.urchinKeyProp = this.configuration
         .get(
            S.d("fgFM+yjBUhAs3Cu0Gz/Dbu6gAse/ihNv", 518664407),
            S.d("Ye8r11fXYyHCn7ubhzl1MafqKmgDZdluLC3tGQ==", 745317125),
            "",
            S.d("GcawvQ7FRzkqhrG5I7CwCooQz27mu36Vn7LaPnLc9WujYb/e", -556250944)
         );
      this.seraphKeyProp = this.configuration
         .get(
            S.d("8/1qOTKZ6LKCu2gge2Jc/3sLi8/e/L9b", 875416165),
            S.d("WlwzUpowzTRtXgN7AU26kcwv7RpwVr12aCTDmA==", 860882585),
            "",
            S.d("Ab+OZcp8IVtsh6Lh18xy7ZOsOhNCjL7A14UzJ8AFBXguw6JW", 600817037)
         );
      this.auroraKeyProp = this.configuration
         .get(
            S.d("AeVw0DMwe7KQ8SdzhWcrLhWLjMUyVzfI", 1885219019),
            S.d("GdoD1BEeW0GVCRNjKQuF2j7DTMMHjGkQgSLhsQ==", -1206552575),
            "",
            S.d("lIfXysbbhzjy+R0gMzCsvgziatBMIeAwCIE0RGE/V/WB9K7eo1k=", -2057208132)
         );
      this.bedlifyKeyProp = this.configuration
         .get(
            S.d("nY/W3tzfe9jw9Ce+z/oQFzCLihraNh9z", -1680201863),
            S.d("RLT+5mfbzKshCaoN3qCSx0oPIpZNRbSzPdSv+sw/", -1823254823),
            "",
            S.d(
               "OvnzsVU907LNnwEENnYm3ynPy0tAvOpmldEeY7woVal5yI/4ik2it2nZZeMFsSmvizWOYcvwox4gv4cpxE+iJ2i2hZjuVBbncaeH5MUm2hFjmnRYhSxmwhaRM96XJnwWHxnwSChGkKxAk59/vCR5EMNXdm1vT1LoDXVMj8An/Xwi5+MgOr/zJmvV9TgMT32YDW9Rzj+75Rg8KNhKW7AyWI+Flo1KDgv++z8wKnWTGgAaOHoq3E8KlODrzxtER3XUh9CKaI04ikIqfyXVIrDiQ4pMf0HWVueX26M=",
               390936679
            )
         );

      for (r.ColumnDef var2 : r.COLUMNS) {
         this.columnProps
            .put(
               var2.display,
               this.configuration
                  .get(
                     S.d("Kk81e6D9/VzSFzWoXiIEMtmidxcOgZImoLexIv4b", -1932212348),
                     var2.display,
                     !S.d("WuVXfyyNaJW/EbmYhTgWCCxDr7nIXb01", 489457505).equals(var2.display),
                     S.d("WmdvZ+jTiod9Yxw5jCk8MRqp9lw=", 1164379451) + var2.display + S.d("H+b168rz+VaNxMIhzT3xCQ==", 2114768922)
                  )
            );
      }

      this.showRanksProp = this.configuration
         .get(
            S.d("lkNGIwmMTeJN1uS0m6Jc7IKLr0eEUwouJDm9XAks", -5229189),
            S.d("3L1ka2mxfmD/+uQb9iJvH0mdmAM=", 1346438873),
            true,
            S.d(
               "EnmjmR35u8DPRjVl9QsYbZES+2zhaD1CNvdBSgcJ14NU28dyzVm/J5P55iJsofvaRWeWCZECNnMbqx6fbrOKFORfoTQfVsAVD2AkDqNySAaft6BSuDOv9NiU4nnLd2XbxvE=",
               1067371818
            )
         );
      this.configuration.getCategory(S.d("h9W+fRyox3w9yofhH5zdtOgwv8empWfhBn8D4Hw3", 595105680)).remove(S.d("8tUiruZ0+mX+1ISa7yhR3f7p5ALkhmUxmN4=", -98084217));
      this.teamsProp = this.configuration
         .get(
            S.d("XfsSUD51fX0+gI1jM73s70v/ALJkjqgiGjAzbc82", 934944247),
            S.d("dDEk2ZN8bugPJw==", -1435767301),
            true,
            S.d("nClJuLsTWP+pAdKD+aolahPxo+QG1DhTl6/5UVBOy4oCaaml7Q+30/EOzBASN9Ar5vxGRkYJ96wSNR3UaLY=", 1768299613)
         );
      this.teamPrefixProp = this.configuration
         .get(
            S.d("3t3JE7revV2Rwu1PAt2LQyfMGXn6nsC+3scnuH6J", -213255623),
            S.d("4RPKGy7dwrWPFgSR005TnBQosIbZ1g==", -1546382574),
            false,
            S.d("foze7lvltS9HTaFheqc91g8Ahhu0Evi0Naq/4gk/ZpCTpO+82W7r3g7PKsKwTudmOT9xb8NxbluGuvEVr7p0vvCpoLkwhQ==", -25638000)
         );
      this.showYourselfProp = this.configuration
         .get(
            S.d("q1+dH5f5IJb0b/o2D/rHfXPATjKhvblr+IPDHQih", 1583820944),
            S.d("H/ckk6U8glD3wiObYotEuLWLS+HHLpj5I80=", -205688990),
            false,
            S.d("OLS/XVuRza38czAfdkHoE+xY49dg4Dl/BHILIV2ZQPIPNJ7jjttuRlkO3x2qL09Sk0x7DYy5ycd7Bg==", 218641101)
         );
      this.hideTeammateProp = this.configuration
         .get(
            S.d("2QkkmNrRrjTK39NILcySvNkDsxXilRfkVtgeDasy", -601137135),
            S.d("TkVGENSOCI5zbaMVUdbqR0LFpZ8pgRI4oiM=", -1670640547),
            true,
            S.d(
               "Mp5RIkhcH2tpSH4r5w1ZJMvrd3JtJh6STrw8cYhaS2+Y2vQ5DyTtcbKlSp8f7NlbDtsnqf1WGES/aOyUYzMmhi5EtaG3KqpYBYdV1uQctWQxSAPPr3YZrzBWbitEIeBqEaOiCS1t",
               1177442028
            )
         );
      this.keylessModeProp = this.configuration
         .get(
            S.d("F45Y7KFpUSOPfYJCBo1YPE3/joDHAKkEM4HS4OrM", 660407379),
            S.d("/6hUzn7HpgjgPVTRXpDGAdP8G3GIqDrX", -93285156),
            false,
            S.d(
               "FFo90DXXbUrHcV7tojaKPa36praTtHwNn3NciIHF0B225ECTpXz33xpCMoWljIpUHmOvHwnne5+3RNvkBSKUO35AqeiwF8ZYwZtKNb4GnjDeKHbfgOcjFnQ2yAqchD0q7g5WdKh8PFvR7F3YMrkjEzRN+AhUqhQ147o8F7Aksm8Qu6TXkamGNRiaNQPUie3GkBePW+GkRUul960TEJP8aFLR",
               1077110267
            )
         );
      this.winstreakModeProp = this.configuration
         .get(
            S.d("naJzhrjNynp4cAFX9AuV1hZVX1+MC+SHMzlUwbRr", 1169265638),
            S.d("aoIhZ1cleHL3vQm8Fpikfnukq9XvgjuMJ3pMWw==", 97451491),
            S.d("dhZw1ZCBbHixNOh+RKI=", 774878905),
            S.d(
               "ZMSZwm09ECqwQeu81iw9txwMsc9AqVWwbQkzSe8asChhfxsDighHjtII276GzwC5xChXAZxFGZSgInLEfCyF5rydVteIO5MkuG/NeG6nYhuyZVRADSP+P5KOmAb6sQMeGBjVKQ4lUv75+u8benYlF7qHVWNs/p+526HpGD/7DOOtdiBbzAoK/pp1vdxSMHlqFbQPvhZvGXb3RGmYhxvINyJ9v2HRxwxbj1yDiwtB1Uqu/qyEGdPdXh/97AbwEr21RC6MOHZDGdyBsSLvvs4=",
               130655183
            ),
            toArray(r.WINSTREAK_MODES)
         );
      this.encountersTimeoutProp = this.configuration
         .get(
            S.d("4Idk001d6BPU+XdbjNrv3fyRaLDeItdAsFxiclxy", 304677088),
            S.d("PatbcUbcb8d/dbvyoLQZ2zPR52lyvscNymU/iNzz6h1dh6fnqFiWU3oubATc2ABCd7o=", -1309573746),
            30,
            S.d("tHCSsu49/yqhf8vVmpZYjaMjRXafm+LZAV792mbB77Glw6rYcvPhO4oz2mCWj3Mf7JAmVLo2KRxE1Y5APLmQj+cZesWlikRUH+QR4NpXoEg=", -435914414),
            1,
            60
         );
      this.sortByProp = this.configuration
         .get(
            S.d("CleoZ2sYUTDOG6/SoDnwNJcahc7HqTWTooDnpTeM", -423195446),
            S.d("V0jDxnrPfSBZ/zHiA/o=", 1865507448),
            S.d("41YjqKYX8fhKGA==", -677377473),
            S.d("6NxIvWw1XIXTzh3rFG3Q35K/qasLGSkI6LsIbPzhnJR32XxzDAk1xtz+2HhoLCXvCPvaaVujbK9xA9tFz2maQ1Wk2gk=", -321831455),
            toArray(r.SORT_OPTIONS.keySet())
         );
      this.sortModeProp = this.configuration
         .get(
            S.d("ZLE+yY/wqD6u1iXuyflGYRbUXz+vgphCY2UCJuEB", -1878320370),
            S.d("jwdJY6d4+NySlI20xCD2MetN", 1550085940),
            S.d("EPG3Fv+6mnnn3/MiSqxDxt+M", -74178308),
            S.d(
               "/m+DbQ3pe5kuHnDdj3dwPXHoYmcqMBtV6mYBrh0zvqJfAD38tX/EenZONDj308b3Aouocy00Bt14w8ZCSDcsKgb+3E5Tn2xb+KLcIsUwEfXZqc/5HlRjpmk1G4C2mohZ+MC+I/7TkniYCFYZ/P9RLdhmcfCJWHuxuqxcMw==",
               1889702187
            ),
            toArray(r.SORT_MODES)
         );
      ConfigCategory var7 = this.configuration.getCategory(S.d("eNC1j+7beJotn6U4GAUR93uxs7ycx6C4QTAGn3CKxyWIYDDt", 2092389591));
      Property var8 = var7.remove(S.d("uWlRh5Q721vizvkfn5rpRnmVZG3guW6OIV014Ks2zxM=", -1760362349));
      Property var3 = var7.remove(S.d("VdwhLNDwDWkf7CF+DYpDD+Qzg8JJfxuD", -1774972310));
      Property var4 = var7.remove(S.d("33i08HoP79Q9HuH59Z+0Ut3phaWtNdX1", -176679764));
      boolean var5 = var8 != null || var3 != null || var4 != null;
      String[] var6 = THEMES.get(S.d("5dYvw0zd6mk=", -517320808));
      this.themeProp = this.configuration
         .get(
            S.d("3CfC4NVnT1G1suAMWUZsynyVy5WLYi5LoUzgcYIYg75pKvPU", 189317470),
            S.d("QtoBVyElnwL5Gw==", 238269590),
            var5 ? S.d("LuCZB00usM8u1MQY", 1142310675) : S.d("tjE+44TsXgU=", 962380132),
            S.d(
               "fMR1se9wo5018cVLjhhEJkecNSXVIdSOBphn/uj0w+mvORcYPEkoTr2dDKmRG/Xyaa9tZ3jaiKvOPEqcCH7Js3/+GS3yF8AssvXhapeXhG7uD4MA/uo3ckIHLR/SaVwgvAe4gA==",
               -1255412413
            ),
            THEME_NAMES
         );
      this.bgOpacityProp = this.configuration
         .get(
            S.d("XqjFeElKEpFl76PvpA08dX/0a36/xYov3qivZd19PSexn8/r", -1461195534),
            S.d("yxF1/5fKFWBSOJMGJyQgn6nIQRDa3oO1pu4HqkVuzZeT3Iki", 2135416816),
            Integer.parseInt(var6[1]),
            S.d("xdQ5aHz9o8Zzu2++p9CQayVLoVGlPOwwZQly1vNyYMn7m2HBhqdsrPZHb2toOcZushcyXn2tR2/jpKv0P4SXyjA7oPwTe7XHtEjWFptZPgY=", -1341602673),
            0,
            255
         );
      this.bgColorProp = this.configuration
         .get(
            S.d("QipxY40sKBIvajkRY+r4TG2741/mqDohL0BkDAfuUcu3tHK9", -639568477),
            S.d("hcfDJkMfIG2KtT6xOqJ9+nwpVpN6EYXvsOEwg8imyiDa7g==", 347756189),
            var8 != null ? Recovered_3w.hueToColour(var8.getInt(0)) : var6[0],
            S.d(
               "4sn+JQ6533HV09I9AIFWdnyoj9l7OZt8Op9/2xzJEwlzYHwUTuUrgDW+LcdRaDv62dCeMh6s+9kB2LGVBOggujtxFO2Y/HsUb+35tAXbfDf0UiMsHZxqcjR5YM1C+zgMqCiAjq18vDoH/rcF1U+/ixpnB+dTDguFy3Ay0l9yjC3MzX64ve4xp0QhN38dDnyG8rDTLkD7oq6m/M7v4DvdrrCB3FlcSwGf",
               1026339499
            )
         );
      this.headerColorProp = this.configuration
         .get(
            S.d("ueubQlh9g8nWtspwh1G3lELRRFFpvvBaPrapPq/8Ecnraj08", -1776832107),
            S.d("cOVcqi8rXNbX+y3s8DfUFZpJDDpwjC8mp74=", 692264874),
            var3 != null ? Recovered_3w.hueToColour(var3.getInt(185)) : var6[2],
            S.d(
               "BAHG0U4hupVHy1ZmhS2Ukd+6Natr7Zj3BZOBvanpFV5AWODwu8FLhdZqLp34YRCPnvf+esto/AGy45BtGfN1mXXhHxOwqzhBR3o645vNEscG60k+sl1qLe04X9lOxS2ZwVZAc/jOUn6kmbHDyHgShBUxHGZtB6JL4RdkTcknYNbgGixjESuemuY65jbYevix5mko47LpHJarYPAJbRoT1d8kCSD05Whk",
               -1254455066
            )
         );
      this.borderColorProp = this.configuration
         .get(
            S.d("IjI8kr2A0ELW4fxNNWJ8GPeZz1S/SxEH/+N1n4hLU95YlYxS", -375436105),
            S.d("nZX8S6HgWhWCvaxsWKmpURaXLDMpt+HvRho=", -2080820423),
            var4 != null ? Recovered_3w.hueToColour(var4.getInt(360)) : var6[3],
            S.d(
               "vSiL5uz4Z5ZXVdVtKpRkk8D5NGUu9faydqmd657sGP/W2XnuiNlEx1GPQfbtLUNME2dHQNDeZ52E3V02Hb7rjlrkd4ilK6WDg3gyTiwNuciGsynUYg7Hf5wwlwFxkSwMhrZC7O0RttcdVBKEFR/yWDHepdDvGqx7NDz6QnP3/C6qR8pM+uN4jS6LL5RmT8GiGe/Nuwi5Z+e7z4VhSg56mOp9rHTu2b2b",
               -180326496
            )
         );
      this.borderWidthProp = this.configuration
         .get(
            S.d("IRlFUwIu2FjqUMwo6lLduY6R9VWFxzViDSFRw7UyFKCB/1wp", -1809923566),
            S.d("TgKtsx2t0hw9Yk7oClLlIr4G1gQ5ZJHQ", 1637466888),
            1.0,
            S.d("ppZKKb2aBu3KLhSH0sl4V2qfyrtkZVGZwZ8BA5LDhnTLuzaIDvpvZK9wRUoNdw==", 320141553),
            0.0,
            3.0
         );
      this.cornerRadiusProp = this.configuration
         .get(
            S.d("qCtUonY3FgdESz/aXeqClKvjJREDXMst0ELguFgNwiBRs4to", 2042131838),
            S.d("5XFJWb0iULlcbKN/QW7rp7i3MfVyl3GM0+E=", 392034909),
            5.0,
            S.d("T225eymP/Soz9GzmbIODN7vc/bnhvsmBZU5sjMvvNpykHG19QInXJFwVbAJ6Qr5L1BF6hw4kYCf9coc89GPPCbpH5BxEffZMtSfxCA==", -384474430),
            0.5,
            8.0
         );
      this.fontSizeProp = this.configuration
         .get(
            S.d("fwc8ev0IDdleRE6ABkUOypyb1zvAoen960JVbBfIyHGbtQ7m", -2068141183),
            S.d("pE3X6DzdMwL7PQ0Ze50z5cBk", 1168297668),
            9.0,
            S.d("GIH0OmLYMRmWf4XbFkujc1UCtstNZsXTAEkHw9fee/RIz1iSMOuV7VNds+RZCqwi", -425090242),
            4.5,
            18.0
         );
      this.xPosProp = this.configuration
         .get(
            S.d("2QZ7CStxYbkDL+786I4F9j+YHRZmhXqN8Lul/VEuXj/mm+vT", -1939326670),
            S.d("n0ALeULwzq7SBsVoq9eAPPa8Kqna9tkJd6818uTAbQ6whph+", 738854885),
            12,
            "",
            0,
            1920
         );
      this.yPosProp = this.configuration
         .get(
            S.d("7qg48xZUkjKPRS/2vX8bfjLihW6ZhVHkVEGLjBLYYTSgXAhI", 1564176777),
            S.d("y5XBbgN1CBxGafEL80ordcaDRTBhUdt/mKPEcGOgeQVkNW5y", -768764177),
            12,
            "",
            0,
            1080
         );
      this.applyTheme();
      if (this.configuration.hasChanged()) {
         this.configuration.save();
      }
   }

   private static String[] toArray(Collection<String> var0) {
      return var0.toArray(new String[0]);
   }

   public void save() {
      this.configuration.save();
   }

   public Property shownProp() {
      return this.configuration
         .get(
            S.d("mqpYF7un5z24P/8X0zz6NAJXXRgDW1IEC6I=", 383690497),
            S.d("0C+RWJwbRyL+3R34XtE=", 864502899),
            false,
            S.d("gLVk7ZjBIRodVnf8rf7xNGhq67/2JDT0QIpT1se47/c+xP4bP6SBSwAFqQOsMv6tCYXX9oCWbpFswq8jJSb9Kw==", 574624979)
         );
   }

   public String getHypixelKey() {
      return this.hypixelKeyProp.getString();
   }

   public void setHypixelKey(String var1) {
      this.hypixelKeyProp.set(var1);
      this.save();
   }

   public String getUrchinKey() {
      return this.urchinKeyProp.getString();
   }

   public void setUrchinKey(String var1) {
      this.urchinKeyProp.set(var1);
      this.save();
   }

   public String getSeraphKey() {
      return this.seraphKeyProp.getString();
   }

   public void setSeraphKey(String var1) {
      this.seraphKeyProp.set(var1);
      this.save();
   }

   public String getAuroraKey() {
      return this.auroraKeyProp.getString();
   }

   public String getBedlifyKey() {
      return this.bedlifyKeyProp.getString();
   }

   public void setAuroraKey(String var1) {
      this.auroraKeyProp.set(var1);
      this.save();
   }

   public boolean isColumnEnabled(String var1) {
      Property var2 = this.columnProps.get(var1);
      return var2 != null && var2.getBoolean(true);
   }

   public boolean isShowRanks() {
      return this.showRanksProp.getBoolean(true);
   }

   public boolean isTeams() {
      return this.teamsProp.getBoolean(true);
   }

   public boolean isTeamPrefix() {
      return this.teamPrefixProp.getBoolean(false);
   }

   public boolean isShowYourself() {
      return this.showYourselfProp.getBoolean(false);
   }

   public boolean isKeylessMode() {
      return this.keylessModeProp.getBoolean(false);
   }

   public void setKeylessMode(boolean var1) {
      this.keylessModeProp.set(var1);
   }

   public boolean isHideTeammate() {
      return this.hideTeammateProp.getBoolean(true);
   }

   public int getWinstreakModeIndex() {
      return r.WINSTREAK_MODES.indexOf(this.winstreakModeProp.getString());
   }

   public int getEncountersTimeoutMinutes() {
      return this.encountersTimeoutProp.getInt(30);
   }

   public String getSortByKey() {
      String var1 = this.sortByProp.getString();
      return r.SORT_OPTIONS.getOrDefault(var1, r.SORT_OPTIONS.values().iterator().next());
   }

   public boolean isSortAscending() {
      return S.d("BFKxuePW48b1ccTCVYChqfzw", -438240212).equals(this.sortModeProp.getString());
   }

   public int getBackgroundOpacity() {
      return this.bgOpacityProp.getInt(170);
   }

   public void applyTheme() {
      String[] var1 = THEMES.get(this.themeProp.getString());
      if (var1 != null) {
         this.bgColorProp.set(var1[0]);
         this.bgOpacityProp.set(Integer.parseInt(var1[1]));
         this.headerColorProp.set(var1[2]);
         this.borderColorProp.set(var1[3]);
      }
   }

   public void colourEdited(Property var1, String var2) {
      if (var1 != null) {
         String var3 = Recovered_3w.normaliseColour(var1.getString());
         var1.set(var3 != null ? var3 : var2);
      }

      String[] var4 = THEMES.get(this.themeProp.getString());
      if (var4 != null
         && (
            !var4[0].equalsIgnoreCase(this.bgColorProp.getString())
               || !var4[1].equals(this.bgOpacityProp.getString())
               || !var4[2].equalsIgnoreCase(this.headerColorProp.getString())
               || !var4[3].equalsIgnoreCase(this.borderColorProp.getString())
         )) {
         this.themeProp.set(S.d("7UNzVrK24GOyQCKZ", -377589082));
      }
   }

   public Property themeProp() {
      return this.themeProp;
   }

   public Property backgroundColourProp() {
      return this.bgColorProp;
   }

   public Property headerColourProp() {
      return this.headerColorProp;
   }

   public Property borderColourProp() {
      return this.borderColorProp;
   }

   public int getBackgroundColor() {
      return colour(this.bgColorProp, S.d("+NiQldQR/yfQ1pFa74E=", -340908991), this.getBackgroundOpacity());
   }

   public int getHeaderColor() {
      return colour(this.headerColorProp, S.d("EWuZO5k2z3qHm01pjjE=", -2077537752), 255);
   }

   public int getBorderColor() {
      return colour(this.borderColorProp, S.d("IG7C0ebKirwTUD3DB/U=", -132439494), 255);
   }

   public int[] getHeaderStops() {
      return Recovered_3w.gradient(this.headerColorProp.getString());
   }

   public int[] getBorderStops() {
      return Recovered_3w.gradient(this.borderColorProp.getString());
   }

   public float getBorderWidth() {
      return (float)this.borderWidthProp.getDouble(1.0);
   }

   private static int colour(Property var0, String var1, int var2) {
      Integer var3 = Recovered_3w.parseColour(var0.getString(), var2);
      return var3 != null ? var3 : Recovered_3w.parseColour(var1, var2);
   }

   public float getCornerRadius() {
      return (float)this.cornerRadiusProp.getDouble(5.0);
   }

   public float getFontSize() {
      return (float)this.fontSizeProp.getDouble(9.0);
   }

   public int getOverlayX() {
      return this.xPosProp.getInt(12);
   }

   public void setOverlayPosition(int var1, int var2) {
      this.xPosProp.set(Math.max(0, Math.min(1920, var1)));
      this.yPosProp.set(Math.max(0, Math.min(1080, var2)));
   }

   public int getOverlayY() {
      return this.yPosProp.getInt(12);
   }

   static {
      THEMES.put(
         S.d("oV45ZHzqZ7A=", -1178333668),
         new String[]{
            S.d("X7tvZNOG7XZjcZ4uMsw=", 1746427075),
            S.d("oRBkxdnF", 1410276452),
            S.d("OiLWJSvMstbuumXTdb8=", 197892394),
            S.d("BOj3ZTYbW1M3bO7tEjI=", 537002965)
         }
      );
      THEMES.put(
         S.d("UET8FJ3n6RwqVQ9HnNc=", -487444039),
         new String[]{
            S.d("RFhZWSKsDi2hPFMdqng=", -814069811),
            S.d("bc4pQDrk", 1860504158),
            S.d("wRiWqRFTWn6/l8Z4JTc=", -1693073683),
            S.d("ncUu4yeSyXjhnlr5l0g=", 1690463047)
         }
      );
      THEMES.put(
         S.d("KNIX/cKZpLSJoe6qDwBZFQ==", -655335580),
         new String[]{
            S.d("tYhqb/peZfHQooRuzJc=", -125921972),
            S.d("J51RluLW", 2057577123),
            S.d("b8vqxf1Fnh4eCcWYfM4=", 658049637),
            S.d("1wsIQ5diiutbja+f9dE=", -1003588739)
         }
      );
      THEMES.put(
         S.d("/javq2t3rSh0OKmW", -1742228350),
         new String[]{
            S.d("RDxrPko0Bc3UbVZWwnI=", -582769404),
            S.d("wrK+l8uH", 1460297593),
            S.d("o1zCCsAWDOroFzp9whY=", -839185006),
            S.d("R7AAnqBI+ul6vT3v7iQ=", 891743977)
         }
      );
      THEMES.put(
         S.d("AEqBcZY9lEo=", 1948311784),
         new String[]{S.d("EvpBwRXLIFIihLSSihU=", 1628596033), S.d("ELyVHJOy", 333026643), S.d("IO1KgHH/1Tw=", -652486323), S.d("2AVOU08PrOA=", 352703266)}
      );
      THEMES.put(
         S.d("+8rd10htjO19B1ca", 609653238),
         new String[]{
            S.d("fduUPFUAbP1k6b8WgbU=", 1155953408), S.d("ltsSmOIi", 1107373084), S.d("ogZK4FHg/bXp41vi", -847563022), S.d("Lnxm3GYy4ddVEkS2", -482715474)
         }
      );
      THEMES.put(
         S.d("TQCHyz5mfmg=", 60982011),
         new String[]{
            S.d("pD19fSAuA73EbTnhxro=", 873722221),
            S.d("9FY3fOnT", 1497281982),
            S.d("Q13ZMjYtxfnDaQSJ4Ps=", -191019775),
            S.d("gek65Ta/c0KywWO7jmA=", -1916162408)
         }
      );
      THEMES.put(
         S.d("hT57SvlyQeqItA==", 2029064004),
         new String[]{
            S.d("AdFy07DgePgqNJnNcGE=", -1161830911), S.d("AZU0xsuE", 937381615), S.d("F+aITLN01L74tA==", 1421459000), S.d("v2FtOISngDjxHw==", 646623764)
         }
      );
      THEMES.put(
         S.d("KslAnFI/O7MFcg==", -1727982205),
         new String[]{
            S.d("8unE8nCbZCvUe1+fVBs=", -2026720000), S.d("xtduLCnT", -1414809451), S.d("0D8B28SJS8E7Fg==", 313219972), S.d("C+4pEaH8ss1pfg==", -1034356022)
         }
      );
      THEMES.put(
         S.d("/1hcCawCrp7OEjyPjEK9Lw==", -1871662419),
         new String[]{
            S.d("j2U6x9FQXVY95vEdzec=", 307454814),
            S.d("lxbzXuhT", -959145611),
            S.d("vnIQDFo1f/yKMaOcB+GR0Q==", 1248061904),
            S.d("CS6iQQlAfr/yZi40/vLzgw==", 1620222)
         }
      );
      int var0 = 0;

      for (String var2 : THEMES.keySet()) {
         THEME_NAMES[var0++] = var2;
      }

      THEME_NAMES[var0] = S.d("Gy/vNpMzE6MYuo7F", 1067301126);
   }
}
