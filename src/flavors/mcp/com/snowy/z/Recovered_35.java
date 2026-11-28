package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_35 {
   public static final String CAT_KEYS = S.d("9fxnFkHQfT2gb7WJi7zD4UJOiyEaaNuP", -715093438);
   public static final String CAT_COLUMNS = S.d("4uTcIY+bskT24va48GZl9i3PqlqxGg0yVxKBaOfO", 747945029);
   public static final String CAT_GENERAL = S.d("WVLcMOhyypLfsh5O5TEWBW49Qw/UN4ZQWs/zh8Uu", 1366160878);
   public static final String CAT_APPEARANCE = S.d("4yB6EGmxHq7HPU5L6RTGppOPeYs13fv589nW7WADMa5s2t7k", 1409357829);
   public static final String CAT_STATE = S.d("TDgLeqASbJXu2TOEjiVgniMKNDZRIjv4tYI=", -47472273);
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
   public static final String CUSTOM = S.d("hU6WnSkvn9gePZLd", -499823047);
   public static final String DEFAULT_THEME = S.d("h5P6IhcMxak=", 870770480);
   private static final String COLOUR_HELP = S.d(
      "U1BYV3q0gtF86w+AD2Hyaxb6J/M8/ZCsSkz/vq3lbqOwmmuf8zA7Q7RIMDi1scQ93nXF7sV/lCDPHx90ceupiy+YjOe/aeciOtZeq+gariwlNLah4n3t7ZZRhhgLcovCelIYxA4NZhEfsVCubwJ2ZvPmIAoYeX9E0dvwdqGQUHQ5zDhRplREmmdhS3lJhz4dYw3S1QdPww5xBF1nVfWmq/JzYoVKaFKI",
      474550037
   );
   private static final Map<String, String[]> THEMES = new LinkedHashMap<>();
   private static final String[] THEME_NAMES = new String[THEMES.size() + 1];

   public Recovered_35(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   public Configuration getConfiguration() {
      return this.configuration;
   }

   private void load() {
      this.hypixelKeyProp = this.configuration
         .get(
            S.d("nxL1sJ9b3PjiLVxWGjTHb2AhX2SnJnXM", 1494887065),
            S.d("jJPQUaFig73KKhY21aVp44nVRjGPaI9+klhsPH6Q", -655166103),
            "",
            S.d("E9BsvmSZ/q/7uSq/OdFRqBKEjq/AxmgRB6IsvYT/J8aMAX4H+IMGYXco1SJBxTfvfJ23ye81cImtt3Ub", 1180850235)
         );
      this.urchinKeyProp = this.configuration
         .get(
            S.d("m0Z6t4HRYX0TKO+1CIBb2ue6wS4MCck6", -563714480),
            S.d("u0GzC4sAJCeqrNITitW1zM+Juz2Zm0qv3mUxpA==", -283350069),
            "",
            S.d("iJwXAugaHWbwWEWLnI1Uwv4mUn0oxNh2x2RS8AfSCEhyDwWQ", 1053227571)
         );
      this.seraphKeyProp = this.configuration
         .get(
            S.d("CfKyMlwlKFwXmUM/aiUx4cTNHIwKhwRf", -1108128723),
            S.d("rLS2loEQ+6VSdr8F3ZfqJbZ4diPo3+M34rf7vQ==", -1937393360),
            "",
            S.d("RUaGd/0VAKL5w0kdWZ1irfOwrI4T95dRvcXzX3CB0wLjzhVu", -1723432598)
         );
      this.auroraKeyProp = this.configuration
         .get(
            S.d("cOVdDCSDZ0P+wYFfXxfdxC2ZmHb49ZGa", 1627609544),
            S.d("dhSWCtvKNH6IS6hjvwjQIOBiILBWs3Cea4cpwA==", 151038694),
            "",
            S.d("XxVdkQuqlZPV0x63WEUcjOAee24nn2zk6KuZFydbgTASdGsfVd4=", 57308828)
         );
      this.bedlifyKeyProp = this.configuration
         .get(
            S.d("uVFikijSpue/edTRCdjwobEXS7iZqDZK", -1140326709),
            S.d("MUN/dKy755eRdKTqI9V5CMcUShTKtwpbXAdHlBAc", 385148777),
            "",
            S.d(
               "PIdbqA5IAveSrOr0+sDkVNEOgyrn/YR9TbIDKFXWR3xofUFy2Gvl0+LPDVxjRWsNhDHh/eNMZxqZwAOOCG8qWNnGe7UnvJR0xkkrbsaR6OxpC29G4/w9znBKgLD+jIbBK+hyCJ2J+V1rrKHykCu1DWXRiVxIU6vghddlo9s/ZNTzasjRUDNlO+uO4+ZoCD+htTyjuR1uDDtcwjLqGu13PjikvXCGRRiYqO5iCDzlJeyySHLkUsjs6r4DpPrv7Rgz1og3eIDlD6Ls/afbWRpDBR3X9LX/0KCJzpQ=",
               -778515496
            )
         );

      for (Recovered_3c.ColumnDef var2 : Recovered_3c.COLUMNS) {
         this.columnProps
            .put(
               var2.display,
               this.configuration
                  .get(
                     S.d("cCGyHbDFs8W1L5cPzBIFHrj/X+xFYJt+gJYbwMv0", 1097024345),
                     var2.display,
                     !S.d("/jlaZU6bgvuTP3bxTivwC33uAu/AzbRZ", -1173176586).equals(var2.display),
                     S.d("Elp58ZJ8NrLA4KC8Le8z17YqkLI=", 881087969) + var2.display + S.d("BVsQu8bsF4vOjTZOixeEAA==", 1893617729)
                  )
            );
      }

      this.showRanksProp = this.configuration
         .get(
            S.d("35uasJCZEtXPbYSlkFXfCCo18g1oo04VJ1cPbtpV", -1264524090),
            S.d("W2F98lMXUmlJ7PXoARcXr9Gcv8s=", 1898235751),
            true,
            S.d(
               "m+9lwP/hVTmOwPqn1/gJh4VLXTjw9St+Vd58/FTVcfOa+osg/UL/mUWJAVOdgJfovvfYp62m+wJgMUROLzKJw0p55ZaSsXOlUICStf4lPRdlthvmnAhggdaHdxoRqALU+1M=",
               311942395
            )
         );
      this.configuration
         .getCategory(S.d("iLQfXGu9tKtaD1KJbskO+6t01cgdMBw95TJ56Drl", -634270323))
         .remove(S.d("M45cypmaFkbhx9clEtAQzMbzTE1e7A1/a6Y=", -1757829771));
      this.teamsProp = this.configuration
         .get(
            S.d("oro4JubDQ5MK4hHrFjq+FmiNAn5viETVlWqTjMvN", -2075716845),
            S.d("NjD+JrUwwsUGig==", 904217139),
            true,
            S.d("s5x5H0k23z7DqlS9DMr72P//5Cq9+fCsBa2Y4fYl/Pr4xjRNxUvDT4u5hwyusf0mPkkpoMDdU9i+llpy62o=", 1952528888)
         );
      this.teamPrefixProp = this.configuration
         .get(
            S.d("AWYwTRbH49NC5znvN2ATHXjDUw1O9Am99H7IDasA", 1663430397),
            S.d("qTpNBBYw9y6GI1uRxjCxpwLGhUrSiA==", 1476364712),
            false,
            S.d("cq6vzoLVhZO0Vf8Q8XJaufmDrvfFeGvplx09E1dmrvwxN+NMc+tSnoNu0QDG9URAg2uR9Sbm+iPxVFn9kl7tiB7yaXF+mg==", 2131703983)
         );
      this.showYourselfProp = this.configuration
         .get(
            S.d("HyNGqau11wYb/ZRVzXKnvMyoxo1bIwrIsvlZXyea", 122617719),
            S.d("bzTSICC1S+bsBshICZ+JoJNXn6OJRDUAlg0=", 1066151181),
            false,
            S.d("5n47b+Y71//6Xu8dMhMglVXzVxveN/Q6w66Pml3YvubKVewLyeOHFk1YMJpqSQiWDLs69lJOYrwHgw==", 2014619417)
         );
      this.hideTeammateProp = this.configuration
         .get(
            S.d("L6g/MRdl1JGAc3dvB5FK8SaT1yCHAVp6xLbIYa1Z", 757353583),
            S.d("VIBH3twaVu6lfkhfNxkMPW3OWOKSG2JhBBk=", -1086531368),
            true,
            S.d(
               "uSWZAQ0uWfs/TlOhFYz4qXnJMhYYTr28Xdc0FmfGxfd9P4FjC0NqK1Vy1dK96rkNtv+LJnmw2fWKlu1mGgAwMAcPh8q28Q9QQNjPcxkSqFlHtABrriE2GczCsA3R8YLug9I5LMlB",
               -1082176060
            )
         );
      this.keylessModeProp = this.configuration
         .get(
            S.d("9xVtB9m4bTpzraOULVV/CVU76uO9dE9JdU67cL8c", 459642713),
            S.d("ur/RbuKHzUS/P0VYMR946Tu+qv1kIvCb", -1169896253),
            false,
            S.d(
               "JiXtUyaCzC+QWdM01i7r+5dKyEUf4N6QlWKk9y2OO8kSbJLT8Ar4nWBSiQvM+DqzDN7qoVe+E5lpUCTWw77BbvGM3AUWDbFwa5loKL3dP9BfMdU42CIwYttxuJj0pzrIRVtl3rNagi8sJLUdWZWCIMfVgRjtU5+8iExWUb/3ubCvlWWsTuY/Yw0OWYBDfsu9glvjBG6F6x1H1LXAyf3Sc9YI",
               -352002777
            )
         );
      this.winstreakModeProp = this.configuration
         .get(
            S.d("7udG+kl+wH9vhNjj7i4eE+6Ek0vGvtOiMK0GWda0", 1488220992),
            S.d("q3HAIMmlfzu7CxyHi7icLgbKMeVKE53xZLAqiA==", -113128858),
            S.d("KmotjmQEeTLX5+1ZfBs=", 1285057021),
            S.d(
               "AAUFrVsw1tD299DEdQAxgzHDUCZPbH1tV+jSL0lFJob6Rnep612V/lvY+wKtvZRuS3kdwYvA1NQtLgCBRJpI2RIMNP7Oa680k905Od8GQWlWxgXFaqtPekWpo36RlF5klynxRA8/ehPNlnOwIm/dhB1fq24b00JBOKIS8D2Sokwr7NbprwkklxyZII9NwBLZDjK57reUNiytazDFQTrIqDcfVsgCzPtSObOoCJhpvFJcoQZ5d1U2903NiPYI666cBiNCAk/yKfV84HeXsr8=",
               978148691
            ),
            toArray(Recovered_3c.WINSTREAK_MODES)
         );
      this.encountersTimeoutProp = this.configuration
         .get(
            S.d("6l+TuMZOgy5rLDiV3fBPH/Sx09irT/6S+g3pEff/", 65645173),
            S.d("0cUOJzakXDzanGgf9wGH5lSQ3ijXsWgIqX6M74ZOPTTUy0Ez7ll4k5e9c6ufxUuTj1Y=", 1087849608),
            30,
            S.d("WRk1thy/BQafh4SZdeaLSjtsuUq6qtNkWy0JWsquF1gELZ4dNU9clXLxCHSB/ydCXO6+/6zK5YlvWVHOesOEyEGITMwSyOZDCxuNSe5PEPU=", 588479080),
            1,
            60
         );
      this.sortByProp = this.configuration
         .get(
            S.d("AAipc082gLtTRSLGmMGstlPip50aiUitbCJoabqr", 1919580178),
            S.d("YG/w8daok4s+2imlEpI=", -100615361),
            S.d("ZtBYHZNdi+K7xg==", 1593781978),
            S.d("VJNaO8VlhfXon6sg8y39VrhD6hmazM5k29PN+Vu2y3XXXhggZOHPxayeV6mPj9tUC2dkEMNCFIwjbz12A6eYdfO1UY0=", 1226250872),
            toArray(Recovered_3c.SORT_OPTIONS.keySet())
         );
      this.sortModeProp = this.configuration
         .get(
            S.d("5kuqe2EnV867plaKtXsxCttK2wdSaClX8kYQUWXx", -1905620991),
            S.d("xaZIX8FzG3HLLUvJPr/lmbwi", 1164862905),
            S.d("ppEmfX9Tr3XgwK6TplS206EW", 1025797129),
            S.d(
               "d6hiGxFoHnHXxCzRIre7PMzNEyK6+plYbceYInuihTa/Nbzl6T9dveFKKcU2VRWw0bjeJo0BlnWhQlbKawbk0KzqoZToPdKaX1VcgDTdB9R8DjMr5PhfUZi6vtc3a7tjGYFcSDGZWlJc+BBjaCblnDghNLyJWv/lW5c3QA==",
               -1527342014
            ),
            toArray(Recovered_3c.SORT_MODES)
         );
      ConfigCategory var7 = this.configuration.getCategory(S.d("37zHLh1AHCne+Qd+lrIRLB1ITMgqdodWZbcHQcpY5kmAS7Of", 653840398));
      Property var8 = var7.remove(S.d("pueroEPsEnwoTJzEgVT0cyO8ZkTqdYrK6P6hObGHIO4=", 1221566671));
      Property var3 = var7.remove(S.d("cMt+Ji/S5SRL7DIh4ZCimFsNUmEDASu2", -1384630949));
      Property var4 = var7.remove(S.d("fhjyZkYWb73kBnQ8zGh7AYKAH9V1o5BM", -2027947474));
      boolean var5 = var8 != null || var3 != null || var4 != null;
      String[] var6 = THEMES.get(S.d("U7tUIhepylY=", -1819014631));
      this.themeProp = this.configuration
         .get(
            S.d("pILq1g+VmYaGV2ydYKdrDNcNu99b2BWTl6B+1WnYiCJ8Iio0", -1636061679),
            S.d("vSlO+hSW8qexhQ==", -110820365),
            var5 ? S.d("epRcmDtSElUajfZs", -1857273622) : S.d("RlfCYbrCQMc=", 508345305),
            S.d(
               "ytu3hCZNYyolpxfJbxIenEq6Hitj3s/oqUPn02p4lQOPl0FGrZi83428ScKechmDdl8JLWbsfIoN9u2KXO6zqqhC1VsAxx8VXgp4Z8tcle0AlklcivYhsmFvIeWYTTohl5ASdw==",
               453187274
            ),
            THEME_NAMES
         );
      this.bgOpacityProp = this.configuration
         .get(
            S.d("UYlJmZB0N1gEhUkm1Bj3JxUc/n9odCA+10ec1CCH8FVPACIT", -1351595438),
            S.d("DPHqiXmh80osDbMm3n7sVyChUC6KVZMh9h8ASsfohP1rxfeJ", -1443355487),
            Integer.parseInt(var6[1]),
            S.d("ngeLk/HDF3bClLcgvu7Sb82FWufeqH/GB6ZYb33gP1Lxj1+tywnmZQq5bIsXN75hcxW52DQVjp+Cxfxhk940bffRx+b+JxfYLwn1azJWyyU=", -1474726404),
            0,
            255
         );
      this.bgColorProp = this.configuration
         .get(
            S.d("+SLNeQ04uYy6ehhEgIGY8j5Pcj6YUoI245KtqPElYtFoF4xY", -487004591),
            S.d("zIcC/6JZ0PwHcPafQoincZTX34LoRBitcjuumSOm0KycgQ==", 1371521569),
            var8 != null ? Recovered_3j.hueToColour(var8.getInt(0)) : var6[0],
            S.d(
               "fhfu1J9mG+XiHPHlG71csKkoXmQZ1I5N3/qd2O8tvlrwZrhjjvBxhW+JKS8IBqO7LHa7BgHVc4uYfSpW1kMBdbueBq7eXb9txK1YQkQs/JH7rmOFKoq+Q7QGfG+pFiTElX5e67Z1FC6ziDy7gPD8d7M2ulSMw8ulzsM8zJDbq97HQvDOiX4njNv0seO9gEqxPA6akYb0Ml77JkPI44RvlKuVlD0pmmYh",
               -1212926612
            )
         );
      this.headerColorProp = this.configuration
         .get(
            S.d("i9nmc32dCmdhmULIGQwvkM8Qv3e1yf5i4zHGN517ldPnazcz", 1812816274),
            S.d("lhc+6p3pYuyS7xL11uhGIPIj5ioz+ngMRpo=", -1671121506),
            var3 != null ? Recovered_3j.hueToColour(var3.getInt(185)) : var6[2],
            S.d(
               "oacppyfQCJ6M1v0DaALtqRteGvP6hEjYwMlFDkCy8HgNdudp31IRIYDdyHks1PGhPM3us9u3Qxx0edZnMNtNURDfrl3LTXDibexU/AKYaufCj69STSFLBigTJxjkK7zwaStzA7tWb5dT5CjisRzxG8n5vq0GO1Y3RYueMI/T6HxbRi4Mjzf/ztLnuYIQgBbqjEq5hsh+io+FAZFja2m0cvTXOd8Kwyrm",
               -562081235
            )
         );
      this.borderColorProp = this.configuration
         .get(
            S.d("C5OBhVoVS6AE2Q6IgzT3da7uGDZZRr39LKg84H9fVdx1IB3i", -991992056),
            S.d("48nDIOQHDzM7PrV+FnxqmkwH3py/gPH7+Oc=", -39862357),
            var4 != null ? Recovered_3j.hueToColour(var4.getInt(360)) : var6[3],
            S.d(
               "HcbtCPek0rG89kyrmYzi1O58SLZvm6rMu5hPNxqcmD79jvHeOjW/RYVlq7/wJ6vnEdT22gWVk6DsauAGxQ7NFLaMmT3baNNAfHSCZPz5FJjuxlZupUqElPUhSXfVuIGNhBBlub+UDwq29Q8VJQvS5wJ0bwksdPcAVeuIv5YGUunyKk8rFvcT2B/0LJ0kLPAF6CLPGf3wj4acGHH+YbDc9OELsJWrwxnq",
               -753837025
            )
         );
      this.borderWidthProp = this.configuration
         .get(
            S.d("5cce1a595ipwtE5aa7Y5f+cVVTSVpg6A2l0Ippi1Q66hvd9g", 330354866),
            S.d("7JzsnVTiXTsP4rt23hFpddZAmBCECiTM", -1772757047),
            1.0,
            S.d("oosoI3xFlN9uWxnCd4tlW1IJ6rXoXoK5qBliC7mWpeXqgYqF9Dzc1TpgilQVVg==", -537313474),
            0.0,
            3.0
         );
      this.cornerRadiusProp = this.configuration
         .get(
            S.d("0HoZuD57YupveWlITeLc/vhDwL36oc2lg9fntzG9Bs4jzoF1", -975873588),
            S.d("jzqlNerzZ7vXImjXsAauOxadXKc45NRxKY8=", 146744795),
            5.0,
            S.d("AYogBCm8cvUgiAquiyrdv3dmUouGvO8zXuq6/mCX+gOcacHBSRUWUt8ewhbxcb+D3JgRqCTHZo2wb23/WPnhrI4z6l7ZRATnscvbZw==", -1983298865),
            0.5,
            8.0
         );
      this.fontSizeProp = this.configuration
         .get(
            S.d("etR15IGRYjU3814FQzzSw2uDjKa7kS/JHPaFQKC5JjQgmR2y", 69619020),
            S.d("remD+NvFB8PuoXDHkXSP2Udj", 1865371257),
            9.0,
            S.d("VHO1JQ2rAsDxBPSNXomkimkbTzxiqBADRRV93TnA63JybcEJsHOaFNmTOWIO75DU", 1170379401),
            4.5,
            18.0
         );
      this.xPosProp = this.configuration
         .get(
            S.d("bfF6/nbyq06ETLdevcZzMlbg1u2PsZDhYt382sE4FyHij/Sa", 169273718),
            S.d("N8rwFPD987sBnJ8Vphme6J4szlUBzN01c1jvK+MCxeIwzx4Q", 1482408772),
            12,
            "",
            0,
            1920
         );
      this.yPosProp = this.configuration
         .get(
            S.d("S0QTAnt7oqQQFKRtiBmMIlzU280sNEKTCi3+vdPPqv6hSoVC", -1235086742),
            S.d("MkKrIsov8sqqK/zsgQb2Qkh0N03y9bSMGKYUwKGjj/jQo36A", -352575661),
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
            S.d("igEVmMpm9L73c/iQrWTbclCs1r/5VpXK2DM=", 339984402),
            S.d("ohkNRlVBg+I8G6koKfU=", 1030592425),
            false,
            S.d("L4TwLYDktZMNuOUzNvomv0yrGG3jKv16rs61Z1z/VgCxS/gVujC6+nTC1wNIWIJL0AWbRN2Fo1WomrQEzcG+Xw==", 618742828)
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
      return Recovered_3c.WINSTREAK_MODES.indexOf(this.winstreakModeProp.getString());
   }

   public int getEncountersTimeoutMinutes() {
      return this.encountersTimeoutProp.getInt(30);
   }

   public String getSortByKey() {
      String var1 = this.sortByProp.getString();
      return Recovered_3c.SORT_OPTIONS.getOrDefault(var1, Recovered_3c.SORT_OPTIONS.values().iterator().next());
   }

   public boolean isSortAscending() {
      return S.d("MmSJADWC/XWW0crru78030KL", 250247117).equals(this.sortModeProp.getString());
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
         String var3 = Recovered_3j.normaliseColour(var1.getString());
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
         this.themeProp.set(S.d("sxO+elgUt8FZCTas", 504150492));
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
      return colour(this.bgColorProp, S.d("JynSrNAXiJrOLA3YZmw=", -143821583), this.getBackgroundOpacity());
   }

   public int getHeaderColor() {
      return colour(this.headerColorProp, S.d("/jPaHbiLABB5h5yaie4=", 664297378), 255);
   }

   public int getBorderColor() {
      return colour(this.borderColorProp, S.d("yvRdDywkC5f87CT4Q8g=", 112899597), 255);
   }

   public int[] getHeaderStops() {
      return Recovered_3j.gradient(this.headerColorProp.getString());
   }

   public int[] getBorderStops() {
      return Recovered_3j.gradient(this.borderColorProp.getString());
   }

   public float getBorderWidth() {
      return (float)this.borderWidthProp.getDouble(1.0);
   }

   private static int colour(Property var0, String var1, int var2) {
      Integer var3 = Recovered_3j.parseColour(var0.getString(), var2);
      return var3 != null ? var3 : Recovered_3j.parseColour(var1, var2);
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
         S.d("4d3ciFXCJ+4=", 1517686822),
         new String[]{
            S.d("yRJoDkH3wF20lq8NSkw=", -312386896),
            S.d("4X6itml3", 161722973),
            S.d("tmu2oUwE4Zp5sLrOQwI=", 1744560746),
            S.d("ViSIew98aCWz9LAOhy0=", 2024980694)
         }
      );
      THEMES.put(
         S.d("y7JPayPTyJSCzy0nRu4=", 408988917),
         new String[]{
            S.d("RIlxiugkJNcOL3KVAqE=", 1202962737),
            S.d("uoFjfItb", -744215673),
            S.d("xx8v0rlKwKriYRkz85A=", -513736687),
            S.d("0Fb7tUGidoWs0mdrE0g=", 1315460596)
         }
      );
      THEMES.put(
         S.d("g9zUh6JdbLR/BF7MLgphEw==", 1036579588),
         new String[]{
            S.d("58DT6pVGflnt/diG/og=", -572319089),
            S.d("JezcSv3D", 1823445302),
            S.d("/hXBC2WamZTevCqrUIg=", -149103132),
            S.d("2QeIhlm+xkELW8fMgbg=", 1031705833)
         }
      );
      THEMES.put(
         S.d("Iwp9EBV2uTZzN6KU", 204228545),
         new String[]{
            S.d("yEQDx/0DH471GADCgf0=", 214645517), S.d("jmCqZUQG", 716938538), S.d("H5xhpxuviWyIyWzdD6I=", -554071188), S.d("cFEP3kxHmJkqSWgDYy0=", 261772079)
         }
      );
      THEMES.put(
         S.d("T7rEh6fb4tk=", -499987649),
         new String[]{S.d("vZRcBr3IyZxCZ3sK/xE=", -1679135561), S.d("VTBH2dUP", 2063615279), S.d("TnD6TY40PQk=", 1031939521), S.d("mc4/wZNQu44=", 1183014153)}
      );
      THEMES.put(
         S.d("4xI4J89UWnDhtXJn", -30967635),
         new String[]{
            S.d("3qtvtRLWoEbP1JBx8IM=", -1492729163), S.d("qC+EzzRO", 1057668736), S.d("AiTdMYJ5deD0lCKH", 624285484), S.d("6hoJgiPz/VrTjbue", -1030678200)
         }
      );
      THEMES.put(
         S.d("dplyKr7hfKE=", -850212995),
         new String[]{
            S.d("9WB36MEvSB/DFu3exss=", -216133615),
            S.d("q33mDmrn", 1138873640),
            S.d("6TPY61yVrCzNbJAZiBM=", 232248827),
            S.d("z608j9Wu8lRYLHnz+LA=", 1896450130)
         }
      );
      THEMES.put(
         S.d("HUXT46ioZ5KiAQ==", 1078702718),
         new String[]{
            S.d("T0VleCjG+cKca2GmUDI=", 606695336), S.d("Zpek2abF", 581629657), S.d("Ut93TFl9i4NZ9g==", -918983967), S.d("rbUT0jzgbhsstQ==", -830575300)
         }
      );
      THEMES.put(
         S.d("2tdrU5A0KInJrw==", -474703809),
         new String[]{
            S.d("8xWk8o0dPTfsx5xWPgE=", 907167798), S.d("dZPYGmv2", 1678224012), S.d("oYBJEY8YWjCeFQ==", 1324473705), S.d("Gn+qVMKxGBMdsQ==", -774243243)
         }
      );
      THEMES.put(
         S.d("IXlx228iULXANXHl6nj5Og==", -1255279474),
         new String[]{
            S.d("UaQvElKtXgx5QMTj2A8=", -850200963),
            S.d("QO9basT4", -1679442860),
            S.d("k0sXclmFv0YoD3MVWT6/kA==", 2046731099),
            S.d("g9Ivo2/nJs11xOa0SHxhug==", -2013292379)
         }
      );
      int var0 = 0;

      for (String var2 : THEMES.keySet()) {
         THEME_NAMES[var0++] = var2;
      }

      THEME_NAMES[var0] = S.d("CS4ZUXzUmfKf9uRY", 1872321788);
   }
}
