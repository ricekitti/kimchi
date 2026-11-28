package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_1w {
   public static final String CAT_KEYS = S.d("57Tvne+goknYV6VGKpYFgKzmbeoz5C/w", -303021458);
   public static final String CAT_COLUMNS = S.d("CfpbNkPd1lxKvd8MsOy/Qyo1XJTLcJX5WUleLY44", 1645721033);
   public static final String CAT_GENERAL = S.d("bU3B7v7HnIqFNhsrUkcQEgM7n4k3lgUAj59Y6NYq", -40128427);
   public static final String CAT_APPEARANCE = S.d("xbPoWkoBcZ9TSQsyVXnkuE3gyXTkNjuH3RR80IQlclX3lxQd", 1032066732);
   public static final String CAT_STATE = S.d("yJepEwgwOfqNMXwDmZa1IsT2w7DauC91yQM=", 605723274);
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
   public static final String CUSTOM = S.d("oB8zGh2YvKtlC7bf", 1067042696);
   public static final String DEFAULT_THEME = S.d("NJN+Ix/6Ywg=", -993548639);
   private static final String COLOUR_HELP = S.d(
      "MMoTe0QtQnFf/lbo/rK1awzo+XEiUmP13+ALomKcdLDwfZVTuiV9FWyvOA09HvF9L+F4SFuqoy6ePaFpCrkXodGX5X/nogHCSWSnrnH/TJvsCaDVlBd2Xlv/E+QEhfzRQAwBk4xNWutAWsqO79rOocUIPxRwMUzYFcb1AAEbotmYJW1HP4irpcsHNa3MgesMItfk3iD5+TAOp9gGL+PvxoXJM4MpdZRN",
      92235929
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
            S.d("FaSHebpzQlPTaERC3YVI6523WkgJ12TK", -627640441),
            S.d("Qu5lPD2qjgTPMpYD8vQfBdqeauW613MDUb3OdzkS", -2112373159),
            "",
            S.d("J6Ry0csmLwAjwCoHEzxlemyMzaZ0v6KcdOHWUKIWDxU65d2Hra/HleZlMcCVOTBrrzREOR4q5MenHt51", -156945917)
         );
      this.urchinKeyProp = this.configuration
         .get(
            S.d("Fgn9llepue5AGpiw6JEbZcbIYfYIHG4g", 315207081),
            S.d("VUrmEQDzowrr11EIa1wjOtjeW4mkH3R2+fF3Lw==", 1630997270),
            "",
            S.d("TSN+1sAs7TjuhkD4fo84ehBoLMGth0+QZ1K3h5ik+eKzMKrD", 1386755562)
         );
      this.seraphKeyProp = this.configuration
         .get(
            S.d("FUqIqACMbyfpS2CNnMJGVqTsibtlYvmH", 146868299),
            S.d("psUX4llvq8LWB6LIedFw4DrSMMKXdhYTRe8SpA==", 141024450),
            "",
            S.d("yrxgxCU0SIG2a7lzpoi5WthtoMBZlDSa0Vsm2Gm1fnrZm5DZ", 1619481748)
         );
      this.auroraKeyProp = this.configuration
         .get(
            S.d("Jq1b/tZsoAPqQQd7HBG6HsOU3XXNQddP", -1828772485),
            S.d("vhtU0pCJbQw5+qaEfv/knqOq0dEwCq9UZL2kbQ==", -543657858),
            "",
            S.d("+/+nPReY0M+klCgzrK/raLBgAFxpfrmzKZnqVjpRTuzGqjI12Wc=", -1995867972)
         );
      this.bedlifyKeyProp = this.configuration
         .get(
            S.d("NTSI1413qmLhkQ1bq3mOMx1DG382/al8", 1079868314),
            S.d("Pz34vMK/PRrKCHXMbwE6q82H8cOHDT3rLsL1MoEc", 1846640523),
            "",
            S.d(
               "vozbHpNsn6R8qpHhM5GYgCk8FzYynJICs1iKHIM2YWjVw4L+Dje2CAt6H9nTBLMhMVHsWscq5xCDVhsGlDacL+6PfdOHGAW/k+xlUSuN9ItJ8v0IiNMRait0KZV97d9/E8Se0ztmYqzgAW7YLNHLprOThCH/9ezPoTEsyYqVZSCEyEqbvfJ4oeZyykW2157RzQ35dDlHKH+dMxslv5fadgq4pyufkeEZt+KbxLFSgFaSxSbx04nMA1DK6tb+u9FvsvaR/og+e6ku5lbHyeETEHizKCIqHgdhbQM=",
               518164558
            )
         );

      for (r.ColumnDef var2 : r.COLUMNS) {
         this.columnProps
            .put(
               var2.display,
               this.configuration
                  .get(
                     S.d("2G0T6q7FtgN3NI9Oa0rjabNRnl4rCNeZh0LkbLAG", 740980633),
                     var2.display,
                     !S.d("JAwS61MXgPNM8zU1cbl2FFqQPOgciDQO", -1179225235).equals(var2.display),
                     S.d("sFL+sJr/colk7KHxM+0bWE/HJTU=", -930428378) + var2.display + S.d("dGOmxJNKoRwlo0l94Un6WQ==", -1954448582)
                  )
            );
      }

      this.showRanksProp = this.configuration
         .get(
            S.d("UBBhGPUUt3WcmtQDsest3jpITpmWSSB29fP+80hd", 337953788),
            S.d("+qVZoGe2YfWI4l5jMeCDoXld6UU=", 776773067),
            true,
            S.d(
               "8neIC6qJkHxSr0mlkggW+VmpGno4WQM/bVA5cA5yOAlsA/+hOKF2iowBWfVLK/ZK8UOoTJEcS41uVmsD5MMjTvATtbSR3VH8qN5ddFRrdiqGq01fgpGg2g8UwvuCUZQy9x4=",
               1940259926
            )
         );
      this.configuration
         .getCategory(S.d("vDU11rng0qvFU6v++cI6tYuTY00Q8yXIGdmRkcDi", -1359864597))
         .remove(S.d("quGNFT21tirnKuhY6stvtiow49IIA5aMoa4=", -576921164));
      this.teamsProp = this.configuration
         .get(
            S.d("4qqV3GuqzQBMPujg1aV93CvwDOVFnpCJrjG8LNTG", 1176950246),
            S.d("8WoNaOX0jEnHMw==", 1722478298),
            true,
            S.d("KBDjCZhCuKMpFDoWkibgXtbNk52sRHilcW10d+zyHb6gumEsDFKzr1kxnaqAVsDAxJNpTRuxAxP0iJ6gWO4=", -18487839)
         );
      this.teamPrefixProp = this.configuration
         .get(
            S.d("spJr1y6NT/whBdXZo8Zhtze5I/CnUfUZFSpiVwnA", -331626599),
            S.d("gdhQaQxtMxwCeyEtb0hV7XomFR9xXA==", 1004447664),
            false,
            S.d("Aa7rHqWsGxj0H6AydnuvIf+lq0DMzs+j0LpabZ4xzzNkltnBPlPIJUJUvo/iCwDBwopIr8dqQlq07snwzTqnW78DZlmEyw==", 959097877)
         );
      this.showYourselfProp = this.configuration
         .get(
            S.d("WI3teKGEI/gZI4i+VHU36XtUROPAcP+qXtoeWHCA", 1840782926),
            S.d("6gWdybSfvHphLbazTuAblDgE16ELCUmgzSk=", 2001470107),
            false,
            S.d("C1waM5JNKg9Tg0gzEHo5IXYXjS8GZZ770uvC6lXjGm/tCTki+rbKMQOjWmW7vovZxcs3+E8yydZQ/w==", 394016601)
         );
      this.hideTeammateProp = this.configuration
         .get(
            S.d("tpkHozlxFDP8cT9hPPLtm9XfTIpx4SFTIRwcv2/V", -1437471927),
            S.d("e5qPoCk8d7o/c/R9T7Bd6HKOwTz2EJli+CI=", -953482430),
            true,
            S.d(
               "XhACrrqfwUjGWw9ZI9iQS2ijqplGffrizMGOUHuXSij6Xd6pCfFsUq2kcMnLOv/2gzFGgbp2aPj1hEY0Im8xJdKbglzs1g0Z66ax+UiCmdnni7eyfs1yWibF+yBPP0wDFrXKakLu",
               60651031
            )
         );
      this.keylessModeProp = this.configuration
         .get(
            S.d("u7HEhezsTHr+L5xujqO67mDTBH9tLE5R2UG2kG+/", 1487576341),
            S.d("oVvhNlh7WBBMvxkcuAWCLtM7P2KulyGP", -1269427452),
            false,
            S.d(
               "xp3UCsbQiBLKkJvEV7OJAiiR99ALMiRw7PQqjuZJlxkeEdPOouw40fkA25DcvF4pEt2l7VTokdKReLCq68WAyOp01z3Lis43/k6JUhi4NA1dVW9hK5h+sGVrE5XXRjXrG/b1W7OOzA46cDUGzSriNRFba+mWqt+miZWXhwfmaB85XkgoSzfSaKHjMK4yKlhKifNnpuYzf5c9HBSCyth4Gxdh",
               -990440953
            )
         );
      this.winstreakModeProp = this.configuration
         .get(
            S.d("Kq6tP/JxqGJV6oeQBNIkCcILNPHA4jTz9FyodfPF", 443829612),
            S.d("qbFPFlQ9h0gGk+C5hhXodSs/k2HmGAgR96H5XA==", -1813006046),
            S.d("d8wfdaYfwMymMBuaBe4=", -1855578406),
            S.d(
               "9RssIflxSMxqImcDvlqrvJWryuSaY0krjNhcDWBTKq7ntlt+iiqDhmGR+6QY3MaJRn8zqGDSJLrA9p1fWnMijxoHyjqHieGqd0tTeZQsVIWjVa/yDIL/9EvsaHPMLK3RiQMhdHX3ooPgkSGBT2gIE5BZ3bVgDuB5hWQfYTSbKTB3C90BUCMU4jzP96yRYf0wGcFylo67RF03JCRTmiL5IEiDhrrjp+ATJbdn+bLx06PlLVOdeB+wmfiO0l7mRvHaTF3DRHuazs7rk1SUkpk=",
               175711694
            ),
            toArray(r.WINSTREAK_MODES)
         );
      this.encountersTimeoutProp = this.configuration
         .get(
            S.d("SXqzsnAKBlESWkdRqx8TA4++/MkCIBcfBxtwF+Gw", 1820127950),
            S.d("0jkXjp7Kz9FA7dGtr9rDSrWVzk8HuOauRSZMzq84mOl+T6mJzJl2BicqaEGdhUGnIwE=", -406928375),
            30,
            S.d("+HAnc2m/E7n67iKpaTs7H5G5N86sMjCj6fWhZWXKcyrKKSFpLyrTHTaEFfn8eBWPjuk+Yp5S5wXH8ZL15xapl0eBp3Aoj+8xUawq5ldH8DU=", 954147923),
            1,
            60
         );
      this.sortByProp = this.configuration
         .get(
            S.d("9n9N2jbuuEFUnXThNFSv93wr9ADQ9x6mtlnnSMKq", -864924790),
            S.d("kQ0g4QmBDZj0A0Onz1Y=", -1526194343),
            S.d("EJJsc3H9s5Pw8Q==", 233643811),
            S.d("+89tWeDw0JS3vMeqZZpPFRMGzC5KHqq1D/lEvH5H6MVcRdUCsUOfJPF4zTyjw3bqQvRuSKLJWiyrxW4FXwtz42wjJkQ=", 1930408743),
            toArray(r.SORT_OPTIONS.keySet())
         );
      this.sortModeProp = this.configuration
         .get(
            S.d("xaIja+d8EbkTlNV0CN9n1qbf9pTge2GhTd2lm0gB", -1953075173),
            S.d("rhA7vy2hPJDuN2wFHQ6C+f2E", -898672535),
            S.d("ACR9rdlVmj5bqvQV65yz9UiD", 277162334),
            S.d(
               "56U4Wgjp2EvH7nZuYVTRqNgQvFOhcpS1qCQ+b6xfwNXo+PqLWmB7K46ySPVlX5bTibBbGafnPvgTwiO2gVBj+L12MCjGaslyDC+wMF1TNDMETAV2k6s4u5AdscVCBY/EDpfpL23alQs0vOzQR3MlGiHZWWacN0qW5ANOgA==",
               1590985896
            ),
            toArray(r.SORT_MODES)
         );
      ConfigCategory var7 = this.configuration.getCategory(S.d("H8/+/YeoUgD+Y3AYllhMYCL+Nv2CjGyaew8EOihyvsEGLpKF", 349523119));
      Property var8 = var7.remove(S.d("9R+JNitylsEdEhA5S5jLXi+MrqgaJu3doMGFoNdbgZ8=", -2051838424));
      Property var3 = var7.remove(S.d("JHmeI474BMy6EFTSm+ylSDQSau4jHHVT", 912989249));
      Property var4 = var7.remove(S.d("8OG2Kfu7HxGGhvX0gF/dvCCQKliZLtWj", -1978913153));
      boolean var5 = var8 != null || var3 != null || var4 != null;
      String[] var6 = THEMES.get(S.d("Nesj9KOxOuI=", -1290062491));
      this.themeProp = this.configuration
         .get(
            S.d("8JSX5HImo/zXBIkhON+AnBzgaSHblUmgVGTkdpQO0ROXSFwQ", 1114361704),
            S.d("PIBzTXY3GABxYA==", -1056688851),
            var5 ? S.d("8irtlbGAz7gtowli", -477705062) : S.d("EmXBP8KnMDg=", -906121678),
            S.d(
               "3MxDjbwGn1M/CoYoBmdt+GurJHX00elrrH+NIBpF+4GZtUVg4Tkn6d8PzLm0zfjPnapHODTHn8UfX5USxLGgloJRAphEiHirbo79Xu90DQi/zCTgM3AM65Keivm0NXUTJ5Nw0A==",
               305579698
            ),
            THEME_NAMES
         );
      this.bgOpacityProp = this.configuration
         .get(
            S.d("jRi1em1DbvtlAaVVE1PxBMugJcXjj6iuisUBJ33k5nhprSXx", 1079029476),
            S.d("XoTeFoji0hPRc40xxNXuYVhPSy03ljPPQL35ScBG0TjqWqvL", 1576130149),
            Integer.parseInt(var6[1]),
            S.d("ORM+1nw+Nzik2QVqYczUFCOx4yisnbh71n5Kf1I/ca70TpQ+uwtoeSq3FqiPTmvlNTA9YxZGyJ9F5vfqsWRtaRMN0S+hzDHIGoMSpT+WB2g=", -1180571128),
            0,
            255
         );
      this.bgColorProp = this.configuration
         .get(
            S.d("pAo8FsOiaj0ip7K6kuIHmSUTIbsk9+UyNTEZmj5o3piVtuwP", 961016990),
            S.d("7ThcxpJ1r94GIM6nGGi7QpiN8vKEpp+ZBkpEGPXEBMOflQ==", 183324495),
            var8 != null ? Recovered_3w.hueToColour(var8.getInt(0)) : var6[0],
            S.d(
               "mKMa4zhi7Z0KuM/KaROXq5TGMyKQakmniQmRFUjae8M4/KMJxgVFkqbDqYHb7z+uus7U1kmmHhrF+NCpZa6CouzLnMXvN6KijrJaNODEGpIlwp5R9ab+o4S1X3aGHFjXDeCdquxx+9W8Ul1Ix9d5wNj+UJWEPFLQrVdHy/0VdV580Ujjw4fD2MEKEU809cWNrEQo7kFsDpAYGzeJaWRfX4FdNZVvBjNM",
               378508087
            )
         );
      this.headerColorProp = this.configuration
         .get(
            S.d("/Bc7FzYTgbqvM9U/YkqSi/myH8WMcaQrRwvV64SCffkTWTDo", 543791156),
            S.d("mszno3rEt3hEH7GBbnRPYRkMgIKikQVQqo8=", 1974704996),
            var3 != null ? Recovered_3w.hueToColour(var3.getInt(185)) : var6[2],
            S.d(
               "TAfacEXOSvnWRuaJsdKjq1mh16fsc3uolNgtTRQpVaZbeu0z5c2HGSzbNO8PGh49UrmhNjU9a0G4bnQE/Pl3K33ttPEflAvn3lQ4k2fxvLdSdm+hjB8MW6KY8/PN/EkVIPVrJuT0QcnLfEQZzzZ4cQtaaRInEXuh5c/7X1LjaH4D5Y0f9xmH2DaQzZS2ID9cJq8uzORFkvG+E51YwWW20bH2Ps2f0Fo/",
               1132039547
            )
         );
      this.borderColorProp = this.configuration
         .get(
            S.d("eUuf70/DsGK+tjXv9IlJ8O/n/nmMnwtXfmWcQkkTuxBz5a/o", -343088626),
            S.d("nfA9hqw0hIQe+VitaP4jQQklFGwmSfNUGuo=", 550806535),
            var4 != null ? Recovered_3w.hueToColour(var4.getInt(360)) : var6[3],
            S.d(
               "v5ryAxUjwtoYFIXwh+BHmnq63WQqA59waFfrlgW/tc+DmEju4tum3Mpq7WfqUkgnSi0HX2PwU9RkftVCizo+kf4Is3orwRlIOHJZlX/ZM3irdGGIfVbuf7TM5ZC2wnjN4D9LVH+jsTpvs8zxNC5CJH9oVEC3aOydq82wQqKlAY8vY35IqB1Us3Wlij8zFpdU41YAfjVkgT5+UqofhGRkVuDNM0dLCnWE",
               1978306483
            )
         );
      this.borderWidthProp = this.configuration
         .get(
            S.d("JG9vMMJXxjvqUTviIA/pPbpZDU6mJ1nTa41ZvnYLOgyjPEBl", -2127850524),
            S.d("f6adYihSIu6HFT1+2KGb4i66EzYl9DOr", 1270827135),
            1.0,
            S.d("53N7jM3TU2MkxHT+T/bd2yNl9gFMufJPZSJ7ak8rni4O13SFKAo39JntM5G0jw==", -137573704),
            0.0,
            3.0
         );
      this.cornerRadiusProp = this.configuration
         .get(
            S.d("1SLBQA4co+TJa4A+lLyGI0OmAERho1xJugRQtyL7Rx3qSYjB", -1513889087),
            S.d("gMtyYfkEmk3jPQSRdL8Bved1W1Dpat9q/Bk=", -299130122),
            5.0,
            S.d("ZKkvtAh9yMoyIYl3P5x3xjKwkzpRhGc+1LAopMPrHPVtJnaCBISmQ0mS0tK4fpUQoHj1fo+0ebQu/5NVBW9dRW5iGc8IJvamd5n1/g==", -2017428249),
            0.5,
            8.0
         );
      this.fontSizeProp = this.configuration
         .get(
            S.d("Towkf29EV3fw6N18sMf8yayS17Tm9qdeS5JcHFfmWcMLBB01", -1015403640),
            S.d("IgiQGHpX1EHm7DvBcVu+3B1V", -374433374),
            9.0,
            S.d("NLiiyinwFKPgBrFfcovEfMR0I1Ir22eeQnwIO3qevNRjWjIfuPHfHJ2jG1Nuc3hl", 2145687504),
            4.5,
            18.0
         );
      this.xPosProp = this.configuration
         .get(
            S.d("hg2OLoaSsGCPRDY7v/0IXiluMlHQwS3vx/wA8YauvOUuGNd4", 1509679078),
            S.d("VLd++2W0f9kP2BoJ0bga8+PfDqGslgtHnAuwHu7yjugY29YL", 453916199),
            12,
            "",
            0,
            1920
         );
      this.yPosProp = this.configuration
         .get(
            S.d("WS3LsnwAI8rK6o+ZB1/yqIyIMP9bGXsUeptCDfSIRitcFlI+", 242681309),
            S.d("NWFvx8aBDIDSPHOUEDyJy5MMojznqrOS9jXquFRV69zpkyq+", -602956982),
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
            S.d("EKb5m635T7bvxLwm4/bV46GQoF3UHaIpcng=", -1147823858),
            S.d("EDfSJHH4vicUrxSlFOk=", -421225642),
            false,
            S.d("LVrPMnlMdrIrX/0O1esfxVuCQOYyGEGqwZic0zFaAEtLzD8rKV4/tP61BDVEdMGLs8eRV5Vg6yk7NJpNAWEF5g==", 1991283516)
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
      return S.d("DxZQaH5OMWV8xwEO1kCAk1ty", -719504071).equals(this.sortModeProp.getString());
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
         this.themeProp.set(S.d("rPgZLnCvd/HNcXMh", 1717193430));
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
      return colour(this.bgColorProp, S.d("5QWQo0JPceQ/d2iI0vA=", -1943002163), this.getBackgroundOpacity());
   }

   public int getHeaderColor() {
      return colour(this.headerColorProp, S.d("WTFaEEFo36fWZvHp7eo=", -829546780), 255);
   }

   public int getBorderColor() {
      return colour(this.borderColorProp, S.d("ba8r6v7Avrr42qtQRTs=", -100761615), 255);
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
         S.d("/pnwXALXL00=", -1017015852),
         new String[]{
            S.d("VozHtRav8jeqJlklWco=", -496791202),
            S.d("4Hp91Zxd", -1996477532),
            S.d("P8uLN4uiqVw4tHqc+fI=", 343185419),
            S.d("ewccmZVN7KIkS+HR7NA=", 435995435)
         }
      );
      THEMES.put(
         S.d("8ejfqQlqmfnkFg/Km8w=", -656085415),
         new String[]{
            S.d("OrOiGRSZHG4SpAzXmeo=", 1855031185),
            S.d("4PYIu4Pk", 909534311),
            S.d("gUKw70F8w3kRXQEURDk=", -298934719),
            S.d("fyYjMYneowFO8BxqkZI=", 597421874)
         }
      );
      THEMES.put(
         S.d("yTwqiwIpxKucImjog09jRg==", 1022375634),
         new String[]{
            S.d("tzEPyv9QxO/GidIVIa0=", -56171916),
            S.d("QPAM930g", -394271307),
            S.d("EwVEbeXO9VU9BlSF2YM=", -1965929887),
            S.d("+hwN1/6e6leJyLE/yLE=", -157698121)
         }
      );
      THEMES.put(
         S.d("y4CFDfsQrDTfR8uw", 1556619950),
         new String[]{
            S.d("WGZM2NG0ySo88SSAu08=", -707783792),
            S.d("ean+cWVr", -1863898487),
            S.d("eWf9jbQE28N0K5Gu6pc=", 436139024),
            S.d("6lygy8MMEWwQCHdzqmo=", -1177910936)
         }
      );
      THEMES.put(
         S.d("iTGncCiBSZU=", 1006673081),
         new String[]{S.d("8YtwDvuYbNufnqah33c=", 1690640092), S.d("n8y/xMaf", 669348796), S.d("aRldtjHkmQ8=", 1750083531), S.d("YidGMFdnCS0=", 1263302574)}
      );
      THEMES.put(
         S.d("5CSSJ3CaKQ3lJpvX", -1927533123),
         new String[]{
            S.d("s2t3w3AQKMaxqcTsqvQ=", 521184383), S.d("Xx7gK4li", 2071533854), S.d("8almh+faMm+YMz+n", 855956081), S.d("Zh89MkC7+6EAmXSc", 1146613158)
         }
      );
      THEMES.put(
         S.d("ztJetUzfRsY=", 1754745625),
         new String[]{
            S.d("uiE6RTW3Ghu8Gu26Y+E=", -1085517753),
            S.d("byYteP8+", -561552449),
            S.d("yUwpgZbxaJO6JO4Yj5M=", 711182411),
            S.d("FtpCDhAmeifHE9d4soI=", -101289581)
         }
      );
      THEMES.put(
         S.d("zJrWQZ7+fyV0RQ==", -900288112),
         new String[]{
            S.d("msvQ3pe3xJXuRoqaGlM=", 466690951), S.d("LerCggdm", 768461823), S.d("TIlhMz/RBkU3Lw==", -1590401317), S.d("PwqRB/dNTCUblQ==", -828320594)
         }
      );
      THEMES.put(
         S.d("9kYhi15LuzeBmg==", 458569370),
         new String[]{
            S.d("rNMSb1x5j1Fxg/Aga1c=", 1811590999), S.d("5pYp2dgJ", -914644077), S.d("yiv85R45RC3gSQ==", 1151920895), S.d("jYRMfhci3cNjOg==", -726626)
         }
      );
      THEMES.put(
         S.d("0ozDSI4/FxN5ZPswoNyjwQ==", 1042541324),
         new String[]{
            S.d("NvPmmstGKRy+KMlUzms=", -457267163),
            S.d("PFb6tr2n", 840844819),
            S.d("303Hc6QEJUpWNe0raMOIcA==", -245196984),
            S.d("L+hOhKqs3ba+k7yG7zbppw==", -788328923)
         }
      );
      int var0 = 0;

      for (String var2 : THEMES.keySet()) {
         THEME_NAMES[var0++] = var2;
      }

      THEME_NAMES[var0] = S.d("BDytQ0b6WvQ2BbYR", -1233967078);
   }
}
