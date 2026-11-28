package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Recovered_1w {
   public static final String CAT_KEYS = S.d("0Ui2b+irtTAci83C5ecKsryfmuOMy8R0", 136877340);
   public static final String CAT_COLUMNS = S.d("lgBfvJ+dIUPhsr57APdNjXOUVXQSNvK1SlUh6GOd", -1513930003);
   public static final String CAT_GENERAL = S.d("MFVKFTXxznKwfb9zatPzdm8x7L56irFEUXz1YDzQ", -1395952344);
   public static final String CAT_APPEARANCE = S.d("ldfrQVBR6Zl/33jVdR+bvKIPI9g3MMYZqO/eq5ecf9q2r4HE", 190244569);
   public static final String CAT_STATE = S.d("dkGGw48QxsfAFwGpC/6ipDYovqNUHuOK44o=", -289608403);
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
   public static final String CUSTOM = S.d("xQRq/ZVkRO83A0+J", 1007098143);
   public static final String DEFAULT_THEME = S.d("ZrO/r+6MHLE=", 653574596);
   private static final String COLOUR_HELP = S.d(
      "P6FEQEDf3x8+FCLkTdnycHID1FT2MrCBnScdSfvTLfr+7KU1LwMCMAVUksgKr7iNkF8Pb8wYKVsclNDwtKf5tDcMnkxTa+P+KcfTcs0SKilXFSgz70fC3X+tWlY1AdP1NfuPdPjWxRxytW5tI0WzPS4ZQU6DeoRleKfsxVRcYhibEjSUISzTzgDxKM0wp4BCHpzRbCgjtIhlIqIFSbOSFmOEtj+LhGp5",
      1215813728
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
            S.d("ERqjv0edEy012Rrz9rY+VReEx6gWOoX3", -24978829),
            S.d("qkFyEFl3ciVI7t1rDwtQtiEkTfwosC1KKTqUyRF/", 621974669),
            "",
            S.d("nfzol2V/YyIhom6C/ah69LIR5xsL0L3adh6u+bjZHAFCkhPYJBB8FQ4ELr32VeOiOS/NJNJ55bOil9hz", -2064416282)
         );
      this.urchinKeyProp = this.configuration
         .get(
            S.d("kRHrADaT2EEUGQ6da7Mizofleymaq8CE", 1102267672),
            S.d("D+ou5oph/z1MJ80fILtmbJ4q7q78ZEAy5gihHA==", 1945007429),
            "",
            S.d("cO/oyNeEHf+cokuoSlh/vvFakTPOrEKZQXdFU3A9lnsIJ18V", 674792647)
         );
      this.seraphKeyProp = this.configuration
         .get(
            S.d("X3fC2SuF8R63kHqsa8OHCdtSuu9TBeSe", 1623538460),
            S.d("Pl9jZliDa5oovlb9+9lAFdBKp6n9rUUrWrk4mg==", 798565549),
            "",
            S.d("kxoPlUprEuCNFjSqKmpQnh5EAJdSMD1DljZ8wgF5yBTh1AuA", -1385337210)
         );
      this.auroraKeyProp = this.configuration
         .get(
            S.d("oqlbw0JC08MNUacqSc+14Eq/pg1IPqHR", -238500785),
            S.d("3L72jgjgMD4DnXcB3A4it2sGZ5H9hIl+tumWTQ==", -152034710),
            "",
            S.d("TcQGiEKiHaNQgnx//4g0whmjebA65z2ST+6BbPEkONUmlreKH4I=", 800570750)
         );
      this.bedlifyKeyProp = this.configuration
         .get(
            S.d("PT2MgGTv6j06IOafg8X017CTrGW0Y/a+", -1353313579),
            S.d("EKylPwK/N0xOyS4Ue12RBMPl1+3oviCIPLOYkqLf", 128796371),
            "",
            S.d(
               "xWOTO/YVd8byQetjmMlWEIWISm3Pq34HMkBAQBw/hlTwFzwPfFszDMt7tmHIhGH7UusYWX2OZTjjZwvbMhf0I/ES8ZCS2htz8xJAxYCWSk0XdsMCcNbK9gWM0mrr/XypQv5LtcdT4s5rEhrEerV8QUSe1mZ9adK9jPPzhcMpWqashJQQVCITeHq2+PeKsSHx61Fbwku8+1m+ow63R79VDh7ROqPQQgyFSz0crlhKWP628X06myB/sDMk2sqKWHZYPPOQDeTe/cuQyW8nHiWL8thP5eTAQty0q9Y=",
               1261525141
            )
         );

      for (r.ColumnDef var2 : r.COLUMNS) {
         this.columnProps
            .put(
               var2.display,
               this.configuration
                  .get(
                     S.d("HcjB+Bvy+NQbl25xQA7H7cbaC3/zNGjD84QcR5s9", -89886246),
                     var2.display,
                     !S.d("qMUHjXZbspK2tnz4S+XEhpfXLrBVLJH7", -1372056710).equals(var2.display),
                     S.d("IOR7rmesc5utvi2OFNfv3oZ3gUo=", -79035093) + var2.display + S.d("epjYPyf46ykaTs9YUgkJIw==", 1926683111)
                  )
            );
      }

      this.showRanksProp = this.configuration
         .get(
            S.d("wVLkUtIpIRCbVwxIL7/Hs5MaHROatg135Qze3Mmb", 2020352008),
            S.d("4qMyDoaRUKipuepetCr7w9CVRb4=", -1585954649),
            true,
            S.d(
               "5dtSNmf3QPacCuuS/VBKmtygOr0JkiTHXDLkXaLZeUvQy5s/asYSCBQzVUvf9Hli9s/PMzS1rXSMAA5a52uYuSW3wuZXgyFxyyvoIwU9RJPw4aJ5RZEk3wDudwbvSu3+2Xk=",
               1842635840
            )
         );
      this.configuration
         .getCategory(S.d("hm41iOxcj48fSJ7zBGOSCnpNTvFI81otgX2FoYSG", 1969589263))
         .remove(S.d("rMP6VSrKDW8YKON9nBYf6QhyHLGZZB54hxI=", 502391895));
      this.teamsProp = this.configuration
         .get(
            S.d("Srd4vsFysDqQRsFgSz/WQG3ezH5D2jGQgGppHXrA", 1769415679),
            S.d("lOENk+fSwsiyIw==", -414869684),
            true,
            S.d("SZcFT159du+q2T+2fPKSVB02KwdRhdfQGduEFS24N1F/oAHwhcmbdcJeaRMmR3sA1f1J+3L6HzCZ9b6JMwE=", 905430597)
         );
      this.teamPrefixProp = this.configuration
         .get(
            S.d("smXHKqtEvJ59N2wH7JpC9Uau61tPQBLmuwIAqMmF", -240162700),
            S.d("/fer9/i4MUgeov8Oz3+1n8623Vpc8Q==", -1775747236),
            false,
            S.d("gA5qCrIqusZF62VimRQMP2E5U1y8qFQoRD2Fn8NH7qfqn/5ZHdbiPuMGdE/Z483UI0RhJjMd3hhZvZoaDaNpHxbARgDMcA==", 466907459)
         );
      this.showYourselfProp = this.configuration
         .get(
            S.d("3Ec1ddJhFnL9u+3XuiEqeF1u1HDuCm8QIzz1PisR", 691648433),
            S.d("FGOBsLbdJUeJXGK4lSYRl+Gvidgi0z9Yf88=", -396733445),
            false,
            S.d("C6Ed0Ow9ztCNF5BXvin9MBx09dBix73mMlOvOL6b5zTyOr2/3SH/utyDDKugTfBTGD/T1aNwxqQV9A==", -1659374643)
         );
      this.hideTeammateProp = this.configuration
         .get(
            S.d("rZZLGZiyfdGPngOb6waClyq/AiCTkaB3jRZ76jE9", -1447667312),
            S.d("23mQ1kpcJ1RCWy4ErrmJsb5lApOF6D+AUow=", 710627341),
            true,
            S.d(
               "qFO2kU/EKxRMPB2xxng72cK8dxBBxBREP86Ii0jxiqCeYx71iPju38s9sJoTNhcsxe+A7lCR4/0UJE0a/fu61awJw9k/ObrxX73NwsaIBHz+dYyEMAE6lhoouv7zCT2fOsa7iC2L",
               -1776831921
            )
         );
      this.keylessModeProp = this.configuration
         .get(
            S.d("ssVdghLX6q7OEEM+eJzo5IjiHoNbKkNzXs6DaYcy", 825906397),
            S.d("510l+dLNEV3A6WQmoYIqnDT4MDcKoxqx", 145643524),
            false,
            S.d(
               "ZGdNyY/PBeQK8hO9hsb/zRpD0dulbV2NFgqjslytKZuTp4798y5iJTXaAJkSXvyf0HuDDCliO+x5Yo0dK6MTI31/tnFwmEDQCidNsrFqTGC3gTMoy9ewoeg1i4hs6VJmV6RBLpH8vkFywASnB6t1IuZS6J73WY2R20GvDFIzlBpExC+7KtpaTJloIQJb+823yRixwMrEWx+TnXPHvXSxCObl",
               -1666871672
            )
         );
      this.winstreakModeProp = this.configuration
         .get(
            S.d("UE0QFpGDsUFPpRPh0XANwClNdeW5Iw2td/vfYHmx", 304046510),
            S.d("OmKu5ViZZMjXOA5eLeCBgM6jLF74h7+Pgy7g9A==", -1010996198),
            S.d("SYgeUE3chk+PJ2431g8=", 32271371),
            S.d(
               "taFd0pMHaK9gt4gPEDLor5FCS5Mm9XlOGjIzFZV/5feaXJgAqyEvivY5KDchYmy5JLlK+mLENe9yP4IDv0uDLKH+NhWJzqWvl65dhJQEH4+TInaVTm3CS8Te/tJjphnqAmABQYqZ3yDYKku5dphSEwcYNzyBehjFuCOADi66KIf1F1a00XkMFu3KwITW929M7Qsjl+Q+8rUsDW8rTgmHiE9+Q1tLU8o/xOSNtHBO5HNnFUbXYDIQE3eHAurkq3k81eAK8O5FIneu61ZcA1g=",
               -1713677587
            ),
            toArray(r.WINSTREAK_MODES)
         );
      this.encountersTimeoutProp = this.configuration
         .get(
            S.d("Jj13KsNwVqubRqBnqzdc/M6DeuY00v+ug7/xw96I", 507436927),
            S.d("Vwe+Z8AQaPZAd1bLEzIKX5P2t2WS2Lla30y8ulVykHOq8R//xKgxRoDcCMnpQ3aeCxc=", 264089813),
            30,
            S.d("CsVbnSbm//zxW7maWJc9mKN7crBD/Q6VAdhctzypUyiO5cEBg6ZMuGmxmppcILiN2uaC5YYsTaTgxe+5kpuFzsmFcN/kMluXFHJgy3MUGjA=", -1339120864),
            1,
            60
         );
      this.sortByProp = this.configuration
         .get(
            S.d("ifJvK9U/Mapj23hZtNPy+sMmJoM9hd4NWC/tBEr/", 90983684),
            S.d("uu2NRAh6KaU/HKc7GqA=", 2060191214),
            S.d("bE3fvtDyfsvpJw==", 191084581),
            S.d("sY1X0X7y45QXsOP6CN99iVzPBJhYuxKUeOOi8A/ekGrle1I3ryudpREWGMcSoZ1RsvFuJSV/KiK4Q8CqsDfMEclFw2w=", -1858559358),
            toArray(r.SORT_OPTIONS.keySet())
         );
      this.sortModeProp = this.configuration
         .get(
            S.d("4vYpAn9XCIzv7XNmta0VO+Uqpcw9nVuZuzH8PgsO", 1812071992),
            S.d("MwUeBMYc0KHG2fgEJEE6IOmN", -275935558),
            S.d("EemUHfst8JHXnYJpArYltOFT", 199123250),
            S.d(
               "CXgIgRX7DWtaUZq3Oxo9TRGZ1MKwXWz5+FpSiAxjZt721M1TwBaMJ0inMsvFjfcaOyix2o7Zliy/vOl9wrLSlcdqnKWBXLF1naFb/JbG/kXxTLaC8jkJT46Dqe8k2C4wxc9Th0vZN+LFNPisD5QUQ+BNZjvIR0aQ+k0TnA==",
               1640863783
            ),
            toArray(r.SORT_MODES)
         );
      ConfigCategory var7 = this.configuration.getCategory(S.d("3wNeX7udSkkjhBGXxfEWWlKKY1fhoCSPFwIDvcoQwW78HuoL", -195624583));
      Property var8 = var7.remove(S.d("RT0kr/3+r+NL8l2PB4sAlPP8nfAdoJY8fBRdwqeXhpQ=", 875065165));
      Property var3 = var7.remove(S.d("nQrBP5n096SZXPyGqM+7WoCB3vAEwl01", 924647855));
      Property var4 = var7.remove(S.d("pBLpl2GPDJv0C1u+Kot0CALfXzhtrvoy", 1336133361));
      boolean var5 = var8 != null || var3 != null || var4 != null;
      String[] var6 = THEMES.get(S.d("w/fQthcVfQw=", -875561628));
      this.themeProp = this.configuration
         .get(
            S.d("2J+Ag+MxWJckx4EbYdAxTXX51Cwj8iLlhcgA7T4Pnhm5gfpb", 335438348),
            S.d("1xAwhBvsDGX3BA==", 711022248),
            var5 ? S.d("RoTLNVKSIF/iZIX5", -259513825) : S.d("MCDHF/oIwwU=", 1161782432),
            S.d(
               "ksIyrDuL2xPvUV0yFdxhgSPnFIAjyp305obVSa8mdkFurqoSpPan6meylVyosbR2bFfHAxNyyA67ikTPz5i9oIVOLXcSxoZjTgpJVRpFtMRqAVIoZSHgLaACcUDipggbJAcLuA==",
               190525680
            ),
            THEME_NAMES
         );
      this.bgOpacityProp = this.configuration
         .get(
            S.d("nQ8Ow9fr7GaMOhnZxZatx510jOOc9iwauzE0s12/vaAsVdzJ", -1342620291),
            S.d("y7l+366yxdPQN2jC4vrV60P2b9kDWrtDH+RTHYF/DOBUWwXt", -2040812539),
            Integer.parseInt(var6[1]),
            S.d("9EZu3KMTkQRWyfOjkzh/qcbPnZgkNK8zUF14JYocpspdH55fx2Lh3KD+JXC4Buexh6z19QAJYm1IqrKajqOuUOslfZgKnQpq1+t3j6R+S4U=", -724805494),
            0,
            255
         );
      this.bgColorProp = this.configuration
         .get(
            S.d("+K/9BQEcpdM9HpGpy1i11WbW9xWIoposfWYAtNhXKOCQStU3", 596874581),
            S.d("BK0AE0dEas9x8xostDc6iZ1f0EqSxGyfCZ4XZwdlcbxg1Q==", 1693219117),
            var8 != null ? Recovered_3w.hueToColour(var8.getInt(0)) : var6[0],
            S.d(
               "0MTMlKgYoL6Mcd4i/+3401F8hAZ9GnQww6MlBsAR1ONcCWsDrC/2rqOSrzYwX4gr/lgyl6pQ6cJvOCH08rS+cNFGS4FiV3AYVTaeTt+Ebw/xV+9l18X3aGVlnSsfN5ThoSLz+bogHI/u7Y5VIpqdlQV+iPDv2e+ktamFnKWAIGHys+Ge1WJxd08G/TH4aoGPgVy6gqqCywLFIXyEeQLS71EWZlNGpbeH",
               2080082943
            )
         );
      this.headerColorProp = this.configuration
         .get(
            S.d("UxlkQO/4rknsA926PENZOhypbF+VEvtteUM1ZRHhF8wzIUjF", -1754447341),
            S.d("A3s3jJB4mpdDiZzZCft76nzGiUFZqYzRoZE=", 177324306),
            var3 != null ? Recovered_3w.hueToColour(var3.getInt(185)) : var6[2],
            S.d(
               "L187ea+CmVGhZlw3X3llC/IkwoT51Da/Hg2J4UnU3WPsqZfOQMXkU1xwIOLEwkLVssOsxc5FFA0rsTvYY/nQIw2JegjJS+4T/pVnA2Jue0vl+7ZLmFs2gUfkk6hScfzxrH7ra1lpttt/KtH2HqhGGk9dw6rWBTsBTaJmyayouiDQzpiVGrAa9vfl6mzYngMGzHOEQQqGjQQApo++1Q8Q/ZgfBOVQLwbm",
               -1184167976
            )
         );
      this.borderColorProp = this.configuration
         .get(
            S.d("miQfsvd9SMalzin1R8GkM8Nmc6pKAsdJd2dRgnE2N0Zy8z17", 46141347),
            S.d("RBl0Au1az40xDD4MJNVXWSlyoeVINeRs4is=", -1325396759),
            var4 != null ? Recovered_3w.hueToColour(var4.getInt(360)) : var6[3],
            S.d(
               "gft8hxSfKHzkNfenPpAR1POXDBRKDh58kchg5lsp47dwSkg+GxPjpf9HpIM4QmbcZx0oXCiQwe4xKeKl7Z0ksbHRKkfQh74klV4o4rn2hXvwwJa67QIHOlgyQuwXyoCc55oOwZX1EDU+CJ9VrIdLy7/wU1AGBx2sGqQBkcpuVbC28SPi19ygxpk4qKO4nkxr/Flb5PB1YXXh80+vTXFECpGICcNER28l",
               -1518803767
            )
         );
      this.borderWidthProp = this.configuration
         .get(
            S.d("q5bngCWYSe2TQskHfYpskVcFDtu/GN8g1ZY+8CS4am7kChX+", -124990338),
            S.d("uqfQUxOOKg/7YeJfVr3TSA8BUp11CGYw", 172886837),
            1.0,
            S.d("wspIc2HD1hkNmumDc/2akRuOFB1fePgSgqAwuQ5ILtqlt0JLzq99L3AtNfWC2g==", 1879601364),
            0.0,
            3.0
         );
      this.cornerRadiusProp = this.configuration
         .get(
            S.d("K7uq1ek+GBnPUN8ijQpKXNpQqyw7tbs9eZ03yhR3RN1bpN6z", -1630910593),
            S.d("j6fHT57N8MJ20gSrFTkPcJw/vi+N6456zjo=", 901484812),
            5.0,
            S.d("3eL5QxSQ5fMLuCBDEJzjX5n6zonB3QdEpZKqkQ6z01oUjXrz9rOB6irpIlWo9JdlCLsPzWU8Shn9i7FoLbICmNuQqgiATIewmHQWpQ==", -398897825),
            0.5,
            8.0
         );
      this.fontSizeProp = this.configuration
         .get(
            S.d("S72dor0x7H7LzIb1NvY7vmLk1wZNbt5evfltWH5S0toHSN/H", 1673456994),
            S.d("m2Whl8pvpJ7M/pTKho6f9pmf", 1946927982),
            9.0,
            S.d("ftGkIbvlgGHTv/wVGHiDR+qiw1rAKAYT6cdmUPp8BTyx7HWOOJWk15RFHWV+DHnr", -1674795879),
            4.5,
            18.0
         );
      this.xPosProp = this.configuration
         .get(
            S.d("fjzh0dfB7tOcWzRxFEbmqgP88J4tNopGfDPd/qz7S3wy9tDu", 1370364449),
            S.d("NmxwIcuDQ0aiyaH9SSInAjbnk/Gx03YsEuaOz5sQK353IasZ", -559850553),
            12,
            "",
            0,
            1920
         );
      this.yPosProp = this.configuration
         .get(
            S.d("uIefE2MnFucTNZybYCtjV9N3e47XFbyDA3t9EIap6Df8qD4y", 647543833),
            S.d("nsmY9VOuanBXQ8vEF3ATnye0l5jMLQ5AlmLw54RZzJzpHKUf", -1486906900),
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
            S.d("0oVcwZpu9WJe8G6be2iUfJNS4OlW2YDTJAc=", 1648550150),
            S.d("w98Uxzwx0odceiu/ECg=", 1465924349),
            false,
            S.d("qyue4PHIkfzOYT2zojEp2cuCyzRpKI8S1L1aJZm9XEVPMBjVRSFyEZ5LmxoPe0Venw317tA5R2/ot/dDfB9HMQ==", 474210721)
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
      return S.d("TsmUQcpsM7WtfJaxXW1bfEh1", 116124225).equals(this.sortModeProp.getString());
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
         this.themeProp.set(S.d("lumnuPjx42O81UGE", 1601348248));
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
      return colour(this.bgColorProp, S.d("h+qP9LI1eIrxlAS8K9U=", -1173218765), this.getBackgroundOpacity());
   }

   public int getHeaderColor() {
      return colour(this.headerColorProp, S.d("ZX/6dK7y/+ujfsFR0ks=", -1342089897), 255);
   }

   public int getBorderColor() {
      return colour(this.borderColorProp, S.d("Kj3gRbNQRpZiCo7RCuQ=", 608141388), 255);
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
         S.d("4fxbpTWWMtc=", 2069084437),
         new String[]{
            S.d("upNiMz7voqLZdTJle/Y=", -1505180316),
            S.d("+RCo7YVS", 104203153),
            S.d("MzDnVsE26lqO8Br/Wqs=", 2056023934),
            S.d("jUQrArnqvcD4qfCDVcs=", -1037698975)
         }
      );
      THEMES.put(
         S.d("/trWuiNTYj25rckA1WQ=", 1379539013),
         new String[]{
            S.d("YM5TMVk7nTcKURHt6Gw=", -1799207231),
            S.d("cLuRaDAv", -1069261946),
            S.d("JhOS4RLrPq8ivJN8PRY=", -2003936961),
            S.d("j32feky9/kR+cmk0GxI=", 32021347)
         }
      );
      THEMES.put(
         S.d("YFgeoA3qZL1Gr0l4gmBSBQ==", 1907042243),
         new String[]{
            S.d("AUJoIgNMdnjiR3R/VO4=", -1704700902),
            S.d("7Jf0tBPO", 2063967163),
            S.d("kC25Kh2UHtPGJPVfsQo=", -1051308148),
            S.d("Wu+EM1+ogr5aerlxo4k=", 1973866357)
         }
      );
      THEMES.put(
         S.d("UA5KoF/1R2uni3BJ", -1933825802),
         new String[]{
            S.d("zOMYCCFUuvL9m2x//tc=", -312292118),
            S.d("PTUk6mB/", 210652014),
            S.d("0D+mDmp/6r5gvvmMiCM=", -150602356),
            S.d("Wqu/Nplu//2t1dBl4BM=", -1282901468)
         }
      );
      THEMES.put(
         S.d("qr/uXilgCJY=", 1119943638),
         new String[]{S.d("zLwMhdm12LaU0GrZd7k=", -570945666), S.d("aXOIktgJ", -826435419), S.d("OGj9uF1a0kk=", -1436088194), S.d("oQQjJMRbWZE=", 1972136370)}
      );
      THEMES.put(
         S.d("ymml25IOVYL46Ez8", -181292005),
         new String[]{
            S.d("65NSrREdbnF6L8CKBJs=", 1240509338), S.d("ZvWneUhx", -1088353679), S.d("55WIOGBndRtq/uIB", -1669295787), S.d("EPXcbtxEjj9QEIfS", 752637426)
         }
      );
      THEMES.put(
         S.d("+JK+T60BoFU=", -7576553),
         new String[]{
            S.d("2ckwjGqjKAujTnyWQ1E=", 339708163), S.d("D2Qm/zhv", 655712741), S.d("3/19sYQU3olPkSYzOEs=", 647521443), S.d("jV6seUVsXXP/pdhHAuM=", 1888282220)
         }
      );
      THEMES.put(
         S.d("k9Qb/3yZY4CYkA==", -736491242),
         new String[]{
            S.d("JFIMesGiGNorcHXesX0=", -914331438), S.d("FK0q+5lj", 405125028), S.d("anVPfapb0XWqug==", 731581091), S.d("xugRmSZnARFBaQ==", -1185938195)
         }
      );
      THEMES.put(
         S.d("36szKDycu3TkfQ==", 961160966),
         new String[]{
            S.d("Wh5Vyl1fnKaxA0Pz41c=", -445280922), S.d("0k3af0hP", 2132825813), S.d("tK2CWN66MZViGw==", 1906440687), S.d("nPB3L1JG46uoJw==", -288946854)
         }
      );
      THEMES.put(
         S.d("vaG5O6x8OTQJriJ5Md0TFw==", 532338869),
         new String[]{
            S.d("ZxtPwnAovRbhcJmwX9M=", -923809095),
            S.d("Q+vLA0qk", 874974891),
            S.d("rK8TbtBvWfFop/SumYhz4A==", -792290229),
            S.d("xCYAGTVoYro2gGBG/xWmoQ==", -882409372)
         }
      );
      int var0 = 0;

      for (String var2 : THEMES.keySet()) {
         THEME_NAMES[var0++] = var2;
      }

      THEME_NAMES[var0] = S.d("6YNUPFewhXHCKkQG", 762794109);
   }
}
