package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class Recovered_24 extends Mod {
   private static final long COOLDOWN_MS = 10000L;
   private static final String PING_NONE = S.d("U5AKx1wdk+M=", 1061002304);
   private static final String PING_IMPORTANT = S.d("sloCylbkfzkcR+PZyPDNtU79", 1496584394);
   private static final String PING_ALL = S.d("4a1nU7Zl", 1588817902);
   private final Property ping;
   private final Property popup;
   private final Property chainmail;
   private final Property iron;
   private final Property diamond;
   private final List<Recovered_24.Rule> rules = new ArrayList<>();
   private final Map<String, String> lastHeld = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private final Map<String, Integer> armour = new HashMap<>();

   public Recovered_24(Configuration var1) {
      super(
         var1,
         S.d("zVEPzbiRWHMNWy7qsBc5X1XoC14ZbA==", 1334064804),
         S.d("1vV6TuawvnoyZTyiCz4=", -1082427731),
         S.d("U2qBKyp6ZMppSXa/YoZ+9QmW+mLOF1Oau6TS/65Rd1OjMI136zp+NL6+0/udxXK23Fx9+FWWQ5FJNNgxd1wpQ5cC", 468857691)
      );
      this.partOf(Recovered_1k.master(var1));
      this.ping = this.mode(
         S.d("hyznE/ipNAkT9w==", 2067271734),
         S.d("6Hh4Ngjmo9U=", 1075092896),
         S.d("hvkcCbrR", -1265982632),
         new String[]{S.d("1TNF24uA9zA=", -1157246494), S.d("uSEjqkPfutGu9g9+gwl/sITd", -73977244), S.d("wdKnpcB+", -736034546)},
         S.d(
            "5AvDsYXOPBxwYZTf5UgScmLvGsecLWH4JP8WjtSNEbuHGz0+FGspreTRHdca8ixukJ5s4t3h9ji4sUbhllVruP6xjVCaJw6Ay0Kybg56XMgTSQ/l5q3w+PMaJ+6+iqBljs4OKKXWiIXb3ZdOnNPRGKEic48p6RHQSLSShSBG/4GJI6mT26MhJSlyewi4pKj57IXGIIlmlTBqJ5jy6uoiXOb0f3L9O3DCw4ip2f2wg3oupMRCvLCkFu2T8qCATpFhFzkSlmoJQIZmvAYw3sI9T6+5pyQ=",
            26609496
         )
      );
      this.popup = this.bool(
         S.d("3hPwJbxbt1lAZA==", 2081880659),
         S.d("Sxh1JZhfXTzlT/HBIiJl/Ttkn80=", -1557065458),
         false,
         S.d("qAaAiGAQ7+jJ8HOzGHlI4ZJ16OwAPiOvgDJk9rBy5VPYBv6rQOjx8InuNp6yTc9vWFYQoXGFWOb9UKO9wgcFj1DHwuvZiaSWKFpbQ3aTbBA=", -1150125108)
      );
      Property var2 = this.bool(
         S.d("PqJkyIS87H5GMg==", 1264519078),
         S.d("AGofqIWP+kSfT7QF9iqiV9Q9x0U=", 1786770105),
         true,
         S.d("DqOxw9f1i6Ff0De5at3JAKqAg1yIrXsNnwEdD9SkgAY9zmjQBzVuqAavc1xxZpnL", -2088937561)
      );
      Property var3 = this.bool(
         S.d("SLQKrTW997rNmQ==", -1346787273),
         S.d("OfLPibEsbkFG8lT26OHc4cgcO8NUSV5CH1g=", -255003995),
         true,
         S.d("ACAhQy0w6rG/KIiOu/3Cbr0YKjdGkSnKB/oaKFnaWtDILQfBxlEqVjKUwFQAP1GR2ZHmrQ==", -668916332)
      );
      Property var4 = this.bool(
         S.d("o1RFduitNegvsg==", -1571392134),
         S.d("GVZbrn0GLE4xyFp4TPPFDQ==", 1718662060),
         true,
         S.d("0MhNGYur+u+V3osdTvQkxdclLC8+2JmFf2A7xRuD/5sKn1WQ0LZ3Z9o2", -1687689393)
      );
      Property var5 = this.bool(
         S.d("RvLaDBgbh1O0+w==", -1990309123),
         S.d("awURp06XMyZ3RyPG1sjdnELiDBnFVDyzoxzrRDdT", 1290435073),
         true,
         S.d("wLEQsq7odJ6jy6R7VGNAS47J3lEH0/JuwpGKDG6SYg1Jrd5moUm+Lmr2/m7wDsXc8HWwUaDMGwA=", 1020044876)
      );
      Property var6 = this.bool(
         S.d("k+OdV8e8CDgKdQ==", 1547598769),
         S.d("axUtSh9o", 1633845262),
         true,
         S.d("z5t1vHKkKOBJsn6Pl8qwl15pAQbZbPkcPHpQrzMjb4HV0YaKPnh5mIViRAuv68S69MClwYkc3U5COPilLMPavCmBqLQiqVecuvWJG4M73+M=", -437460361)
      );
      Property var7 = this.bool(
         S.d("ZHgirG7HLMkmRQ==", -1642798338), S.d("R5eeV+uM", 1473959577), true, S.d("mBJFokSpZtd7Qt5AkTc/U/4HVMZID8Pfvrnmmw==", -1736183680)
      );
      Property var8 = this.bool(
         S.d("YhiGXiNOpDsCZg==", 866069676),
         S.d("tzrcDr8EFShGthIpJujrXA==", 614736825),
         true,
         S.d("t+sergVuorKrGOaEJ0XFkqH7AVqhO+ji/rrimc0+7fU1aE0vJZM=", 1023619212)
      );
      Property var9 = this.bool(
         S.d("jc/I04hV0H19rw==", -1190791532),
         S.d("IzN39zXSqCLI4s8FiFvQVc/Yt7R8WA==", -2058403049),
         true,
         S.d("gL8JNQr56FT+RrlGPm2B5KYwrECICaxkjbvTEpEWXsjjgB2FEBvehahxjsrc40c583c=", 541488643)
      );
      Property var10 = this.bool(
         S.d("BhhQza5V5D/Arw==", 760016893),
         S.d("+fbCbdy1fA1z6c2SsByu/YaWeFY=", -385690313),
         true,
         S.d("lr1oJ92Lr62Od8M2ryLNW+Ughm7bAO6oPj5q+JtsDOPpSQXdx+uaDpV3FUDu7Q==", -95939023)
      );
      Property var11 = this.bool(
         S.d("JdM+eFLO1Sk8pw==", 635173812),
         S.d("Ouw2tUypMDnU8196qwI=", -884419396),
         true,
         S.d(
            "J5lnhUVIUjXnT9Lb2Ueox2Ufzc9Vbl4pV25cPe3Tq3GSXssZRfL6rCg6wPajAHMMC03bait5/OXHdYMowqacF7QY2d9zA3Y+3YMN9z42mD6xG+P3o4xp75Xq/rCZfBLJttm2c1Gas8nHu9h4lQD2wjEV",
            1228173408
         )
      );
      Property var12 = this.bool(
         S.d("NGa5p4fgLvGlrA==", -417204480),
         S.d("VPDJhPBty313WRPQrhJIvj7PWXOAHEMN", 1012954111),
         true,
         S.d("wRfgcCRYXXniN81xD8VJkg8cmJOry2C/kjIwHNH9nN5S6I37fr7Uam+8R/kjYrGaJMk=", -209590612)
      );
      Property var13 = this.bool(
         S.d("ihE183cd8Da84Q==", -370825284),
         S.d("el45LgkGBG7KNAnGZ7u4z4b4OTvsrRr3", -1088059663),
         true,
         S.d("dlp8pHWAWvWf6y0zwWxp3al8zDrgTxwRdsKZ+RvIbQjgoLPM0DT3JIDHf+cLMZeRApI=", 250859698)
      );
      Property var14 = this.bool(
         S.d("A6sWnQcPYIomUw==", 1391467449),
         S.d("CmMw+qFWPeaKNxLu0XS+xUDWX+b91dUY", 1875654541),
         true,
         S.d("Q+PY0Zzo2K0avBCt4oX8WMhs1l30vJkK2J9f2gTLRzVx1bjXGWi+SEoH/SlSxXgRm4g=", 256725227)
      );
      Property var15 = this.bool(
         S.d("Cjsn4vrzcBuKVw==", -1300210756),
         S.d("omHI1IkwL1Zh+EE/pLgxt8ic4ct5RwAMFr58w6GV", -501552888),
         true,
         S.d("kpKU9bpCk9FYxwkm1om2Z9SLrHfyfX9sNnuZrUcMOmRDZs5dM0jlK7o6lNJxIQdp70s6Z2uYYRQ=", -2077932593)
      );
      Property var16 = this.bool(
         S.d("H24cisy/rkUOlA==", 1553948576),
         S.d("nIJefIVWFExH+W2suGTAlEAVcCmL++1/mCYxMg==", 1012871408),
         true,
         S.d("yk3B7Ep/ZRgNxL3vCefKsYv3bV8NuWJT8eLkyaJ7b4ZzYlPm0eZOWLz481q6JE6zTAs5Qd9M", 121058159)
      );
      Property var17 = this.bool(
         S.d("MhrwBv55RJMnCQ==", -2073235044),
         S.d("b2tlSZA80ijwIVZj", 156853541),
         true,
         S.d("BafprLdCb3xP/EiK2OnfDm+Etd+Ef+IV3gZI4KqiOK3oyJ53vLY=", -702279673)
      );
      Property var18 = this.bool(
         S.d("GbvnUi14ter4qA==", 911168294),
         S.d("6i8v3QMTVj7MZwVw+LZOlgGti3YUNytl", 682341072),
         true,
         S.d("SgE6KVe7GmO9zZw9Vn97X4qnXUUlx8nv5Ys6PsQPshYvfkubFjVng10jjb0TaoFVaXM=", -1996535868)
      );
      Property var19 = this.bool(
         S.d("1UVJc19oG4Aizg==", -1513764117),
         S.d("HvlnsG9m7E5u4lQC/mztqX0dRaNXzU6bsW9D4A==", -1136976193),
         true,
         S.d(
            "qHc2hKtvFA1x3ogDHigYlEwgcF1juxog/v6WP194lL4xvdFni+0AQUFKuhX9iahXNRrk3OSZGIKpE6psqcxKXJv7VVm2it9NFO6urY8rWJ+vm6PS+yZgBUsj0oYPYzDI4lSStrmG",
            2044340208
         )
      );
      this.chainmail = this.bool(
         S.d("wmH4OIjcDgDIFg==", -66770927),
         S.d("IMNWThUBjuT1io6jjlUQ/c7v/TB35nsNDNHP+SqL", -924265422),
         true,
         S.d("/7EVjmzbkKMlTVmPKDdeh0wsXy0o/NmfioPdVH/JJhmCGtVp0HwUisI+4MXjpSBX5kD2XpPE1BzhPGpmYAOL0lS+yul3jWrOZyz9sdHMOO2eu+kt", -1827065517)
      );
      this.iron = this.bool(
         S.d("u7NqAhlf0YVOWA==", 243711047),
         S.d("W/m/cRF7hxAoRRXGJ9N5J/uz57w=", -171232198),
         true,
         S.d("Elq2h/zxba9v/FQFBwBVmb8uqi9R1lDweSzvuI0INk4B0Rj58fRHrZW9qg7/vsFwi3c8eaQJl5MFl6l3ZWTxUKsn/NfBJzwUs1M=", -1973046808)
      );
      this.diamond = this.bool(
         S.d("tQtS9TtAOANA+g==", -1134960643),
         S.d("TThjpSi1SW7f/+9biJ7CU8wxCLco6kNDU08=", 418799698),
         true,
         S.d("VQhXkXmWRbqlvP0AspUPAZ7UZSep8xjljP7p2gSjvL+KA0Z/s++4ysTlvxAoG+YHlneoFHM4fccTNrMhInUzh+s17ad6KAFA2ptdhRJfmNk=", 1949490339)
      );
      this.named(
         S.d("tcWg5gMLAaFcHslFoeZ4/wff86SdSgTR", -1434625903),
         S.d("gUmOrdOvaSP7GFrl5Hm97AxgyOFM7YBiegZwqA==", 1753191052),
         true,
         var18,
         S.d("GMNbz7N/Vu8nW/26h67/gOzJFZrphNQ2", 28051037)
      );
      this.named(
         S.d("bCrntfMjWYdU8OHWgbvbVVrknMbKCKrsBILwMg==", -2072363598),
         S.d("X7S6dqp5NVBAkSCLOiS+y2gKbaeKO8GK3Vq5yJXwTG8=", 415871597),
         true,
         var16,
         S.d("Luq+egQyBFYI/VZYtoA3P80PstqaJL2CSTA7tA==", -423660685)
      );
      this.named(
         S.d("LQx1Jw449gk3Vow9xSEhcAs1E/lqx8GW4xExNe1P", -1713846931),
         S.d("eTjdqaxEszRwoYCYhgY53tzieBgqwlv/gkWZBBucP/Kchw==", 1585697510),
         false,
         var19,
         S.d("0dB85SzJBV3Gm5PLJaY/ZOpVSjXjAYpNNXjlqH9s", 1796790013)
      );
      this.named(
         S.d("WrGvdtMsV2pR+shsMDz8fY7v6PTJFuyawu3ivKRo0g2Umbq+z00=", -639063292),
         S.d("ySmiJei6wRCtO3mq+fD9qZrDQEv0lgLhV6g6/UQuhMXWsvoAAhGfvmM0", 217106016),
         false,
         var19,
         S.d("fl9kxwblbzoL3/0SQoI=", -478296274)
      );
      this.named(
         S.d("Si/f0hEVQ6y1UBbjNvBzriece18=", 38123206),
         S.d("l74dGHOARTWH8ELP5UUiEiJj1R0WEj5/", -475555363),
         false,
         var19,
         S.d("LkrRFJQZqyrudYiouz5fvsqmFn8=", -1379967149)
      );
      this.named(
         S.d("XZVyWULPE+rWiIcxtHUev5+IDwgVI8Dae4E=", -130189704),
         S.d("U0g4wp1ko+u5gYlytlvUHtDFTVstYpTsf425fHS1", -2046214316),
         false,
         var19,
         S.d("vMLYv2R4w8LNe5UBYLA0hj9KgpTzLFTsEPU=", -291649886)
      );
      this.named(
         S.d("OLQ9T/G/VLTxseNtfBSpiIiZ96fNJKk5ZAlktw==", 1008140611),
         S.d("uJqvaN7ups2Zbtabdpt3kQKdqhFq5o8CLBniwqtpaBo=", -1948715897),
         false,
         var19,
         S.d("GadSztjLoHRYJ/twUBBypUNpJrw=", -957662335)
      );
      this.named(
         S.d("L6+7o8o6Mg559ueF+ue7BJqHyfVNlu1kw59PYglFyBv0YikQa5/NpA==", -2111933716),
         S.d("K0qwi8BXoc+IQW4ZuqIv8Zca9KBUlkL8i6b0ZWT/XlHI2pR3qtXwDkiHJRw=", -488645642),
         false,
         var19,
         S.d("RUc7mpLPxjyMqIeFxFQ=", -1185829623)
      );
      this.named(
         S.d("0pw4ldq4cEm4Z3MZrPNl+7iEp04Ke/XWwxQ=", 1244296182),
         S.d("0AKMvjXiib5+3pQcZM3CmS7AaZCzW1B1TxO+mK/R", 1391135616),
         false,
         var19,
         S.d("dRp60xDDy9W6tWSVmryIoVyBAmtwNAlKsus=", -1391305701)
      );
      this.named(
         S.d("2z39s2s1VswflFfZ8zn0xw==", 616591592),
         S.d("8z1Dl5Ks1agXAc8n7InwRTH3FNU=", -1427647502),
         false,
         var19,
         S.d("JtNQkI7gFbkA+YhzHNKw6Q==", 1112139715)
      );
      this.named(
         S.d("aOVjdV4jb8r4Gs62xPsHvybfvsCaMJYTn0LA0A==", -1453791312),
         S.d("BjRL37LxT9Ja3hprvOV//t5H9a4u+CgAnCBPXYaE5hM=", -626752288),
         false,
         var19,
         S.d("6TbaPmxqwkhiaL/yYnHtT2p4hn3W2ZX76XbZFQ==", 2119734858)
      );
      this.named(
         S.d("FPIsuuLroZ0R4qR/0d6lw+vkDGKQ8BlHO1qQiqV2TfY6Qwc/9EVMPArBJLrEWTZzTwg7GixvNiQ4DA==", -1819997075),
         S.d("wE1aHRYf5T1rnd3t0GiZsFq1Zvpsgofc2jAptyphGgIPIPmrYEtJ/wW0Psair/jqOv0T65Pzg3SPUA7r+tM=", 702971043),
         false,
         var19,
         S.d("TloTzFVXsntwbvL63qvU0Rtm7OQLm6P1bhRGc9+0gTtgo/3ZNC5v2u8uLZRhM6++crlOqMOk/YxGmA==", -939752111)
      );
      this.named(S.d("2+Mlo4NHQNggyqudTUQ=", -1300250960), S.d("MdJm+qW78sN3uH75tIl4KILE", -1501174403), false, var19, S.d("rXVciBrSnEhRkj9N9Hg=", 650515900));
      this.named(
         S.d("ULDVqaA1Wx3hIqnT+1D7IQ==", -1528220843),
         S.d("7J91e2pzWeEAWLGMso6WdJMoghAS6PqJq2cQpvBoBo4=", 539976503),
         false,
         var19,
         S.d("RGVDTibHwWIrleCstqTUJw==", -2011288724)
      );
      this.named(
         S.d("FBWLhyeks/qirC4I7+sjBMHag5xV3Q==", -1899955783),
         S.d("nrJrj3ovNbBrR1253LjnvkeOABrDVGZ7tNg=", 2131197717),
         false,
         var19,
         S.d("qbY9BXh/4jbj4a3r0A3y+dhgR800FQ==", -1240036842)
      );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("NX5+kdjxDfsOOxFE4eDAlJNVS76tkR6tD3vvqfSojYaKYQ==", 618489765),
               S.d("iaEKXx8iKExy47NZW0JqGXaSrjOJwhUgape6pIvEaOuCVZ02M8c=", 1949849786),
               true,
               var11,
               null,
               S.d("pQOmpi1/vz0=", 632316760),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("Gp3aaxKJG+NGE48xEi1pGg4+6y8/yUYs", -1280794709),
               S.d("p9FzAC+1nSa9qsfdUAZX8w3S3E+Rvfb5Ce9k2w==", -1789539277),
               true,
               var11,
               null,
               S.d("BpIfYAToA5VsSw==", 1378933727),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("OxCrgP8ycVSBABWZiYISMleLdBHH4rO/AVyyuZwlyWGg8U7vwAM=", -1776130468),
               S.d("2fwnHO1EHcgPrat4zjCgVwxzU461osUBblNwWGHrx/9GgGX3PO1Hxqv8", -1678260029),
               true,
               var11,
               null,
               S.d("aNV+S4g0LQ43WxLgBS4JyzT8pP3ws7AW", 2041205435),
               true
            )
         );
      this.item(S.d("C/MkPB0SQ3t0XzdXRYxE5ZRxnYg=", -661320913), S.d("1qeWNxpgDxoY0eyc4qQAptoOLohI8uit", 1099027433), false, var2, zy.l);
      this.item(S.d("ncxXB3W+wc79xTq4SEAkLisVtCjxOoYQras=", 443258136), S.d("xt+kUg5/4fm08SZBVLwfmvzhRKBrhM1sdtHMI29d", -1989454163), true, var3, zy.u);
      this.item(S.d("vMXa2zTpahmRAQ8Bair7XA==", -1617056325), S.d("vLyUVp9d/LGrFMqJ2PBKcmlDDNQ=", 265946274), false, var4, zy.bL);
      this.item(
         S.d("ctIDTZ29DN166Hhuere6z40CQenUEUcXvqlDKl1e", 164746778), S.d("FfbBrLoHsr5onezUIbPyqO6cwlOjLIsKIA+Hxw7a/m4q3A==", -1419370826), false, var5, zy.y
      );
      this.item(S.d("G2r32L36", 261982210), S.d("Ztz6sLgnmp0dtw==", 1528514205), false, var6, zy.f);
      this.item(S.d("Al9SXThV", 836738546), S.d("cqTWqpIgg1jS+WZnbu30XauD", 442435960), false, var7, zw.a(afi.W));
      this.item(S.d("JlvaiM7a9eyAeYBQI7ow5Ycf92G58MP4", -1772086121), S.d("XiF+X9BBvRYet5SczfghBO2KkHCWQiDSSSCDhA==", -1732887754), false, var12, zy.ao);
      this.item(S.d("93vu5yQBU/5WeOhCRCmsJuR9YqNQsDt0", 1813293763), S.d("IpZ5hJMW1djpDilCBMopllEJZMuezwuwLTlpqA==", 1190482301), false, var13, zy.ax);
      this.item(S.d("D8gt9gKNeebzMvobuAK1s9+SFPNEbMFY", -1272884480), S.d("7asH5F3OywMr2ufeu2AWzJw8H7rQ+ALag9itGA==", -248594912), false, var14, zy.D);
      this.item(
         S.d("qG3rm27UFpIzIo2jho51r8Tbr/jtJSeAgnaVQeRj", -2024553934), S.d("L+9AlVfF7w9myn3JOt+EjXLEcdDa0zH9prc4FgyHACwptQ==", 2003475560), false, var15, zy.w
      );
      this.item(S.d("uHiR4uOE+J/or4PS", 1780361441), S.d("zoSxB3vvpOMJiOPVdxuYzg==", -670193220), false, var17, zy.aD);
      this.item(S.d("eZrOOX/g2KA=", 94814504), S.d("kQB5maR+kjUR+vqy", 989317485), false, var11, zy.aG);
      this.item(S.d("UNVdpI8FjjzKj8VbpSG6A7H/+6zo5Q==", 1914491226), S.d("GxqOiY2NDCNVbUbmmLV5MMYV7heDzCan6FE=", -1522922323), true, var9, zy.bu);
      this.item(S.d("6DdZ3S9haumd1cgzeOvY3+wFR6Q=", 1238197206), S.d("NI34paarknSAkgjht/7CVt1ZdN0TbPEJ", -218385662), true, var10, zy.aP);
      this.item(S.d("AghIJx8rhDNCIEwGmx1jtw==", 1397548716), S.d("QRy5qGAB6pN6v26I1A+PY4xwBK0=", -533224276), true, var8, zw.a(afi.Z));
   }

   private void named(String var1, String var2, boolean var3, Property var4, String var5) {
      this.rules.add(new Recovered_24.Rule(var1, var2, var3, var4, null, var5, false));
   }

   private void item(String var1, String var2, boolean var3, Property var4, zw var5) {
      this.rules.add(new Recovered_24.Rule(var1, var2, var3, var4, var5, null, false));
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.lastHeld.clear();
      this.toldAt.clear();
      this.armour.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f != null && var2.h != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            for (wn var4 : var2.f.j) {
               if (var4 != var2.h && !var4.I && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  String var5 = var4.e_();
                  zx var6 = var4.bA();
                  Recovered_24.Rule var7 = var6 == null ? null : this.ruleFor(var6);
                  String var8 = this.lastHeld.put(var5, var7 == null ? null : var7.name);
                  if (var7 != null && !var7.name.equals(var8) && var7.toggle.getBoolean()) {
                     Long var9 = this.toldAt.get(var5 + '\u0000' + var7.name);
                     long var10 = System.currentTimeMillis();
                     if (var9 == null || var10 - var9 >= 10000L) {
                        this.toldAt.put(var5 + '\u0000' + var7.name, var10);
                        this.tell(var2, var4, itemText(var7, var6), var7.important);
                     }
                  }

                  int var12 = armourTier(var4.q(1));
                  Integer var13 = this.armour.get(var5);
                  if (var13 == null || var12 > var13) {
                     this.armour.put(var5, var12);
                     if (var12 > (var13 == null ? 0 : var13) && this.armourOn(var12)) {
                        this.tell(
                           var2,
                           var4,
                           var12 == 3
                              ? S.d("oR0iJeXD1E65JYvKOHJAqInemAL/xjW7SAf5xEx9", -694023687)
                              : (
                                 var12 == 2
                                    ? S.d("U1k0ZhTud/cnh5SFXC9BB9fbVGSXSXvy", 1072158678)
                                    : S.d("FBKpKf7IkcLWbuemkrW+S/lgrIP0YFsNCnszP05kRtwfCQ==", -1144614366)
                              ),
                           var12 == 3
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private Recovered_24.Rule ruleFor(zx var1) {
      String var2 = a.a(var1.q()).toLowerCase(Locale.ROOT);
      boolean var3 = var1.b() instanceof aai;

      for (Recovered_24.Rule var5 : this.rules) {
         if (var5.nameHas != null && (var3 || !var5.potion) && var2.contains(var5.nameHas)) {
            return var5;
         }
      }

      for (Recovered_24.Rule var7 : this.rules) {
         if (var7.item != null && var7.item == var1.b()) {
            return var7;
         }
      }

      return null;
   }

   private static String itemText(Recovered_24.Rule var0, zx var1) {
      if (var1.b() == zy.f && var1.w()) {
         int var2 = var1.p() == null ? 0 : var1.p().c();
         if (var2 == 1) {
            return S.d("PQoVu4pOirIIQIAdbnCHNDK0cELu2g==", 391230104);
         }

         if (var2 >= 2) {
            return S.d("hlLrtCTvxT4CrZrCSOhADuo/ugFpfQ==", 1095760734);
         }
      }

      return var0.shown;
   }

   private static int armourTier(zx var0) {
      if (var0 != null && var0.b() instanceof yj) {
         yj.a var1 = ((yj)var0.b()).x_();
         return var1 == yj.a.e ? 3 : (var1 == yj.a.c ? 2 : (var1 == yj.a.b ? 1 : 0));
      } else {
         return 0;
      }
   }

   private boolean armourOn(int var1) {
      return var1 == 3 ? this.diamond.getBoolean() : (var1 == 2 ? this.iron.getBoolean() : var1 == 1 && this.chainmail.getBoolean());
   }

   private void tell(ave var1, wn var2, String var3, boolean var4) {
      int var5 = Math.round(var2.g(var1.h));
      String var6 = HudStyle.displayName(var2);
      var1.h
         .a(
            new fa(
               S.d("aetcbNyGbrfb9NUvoUgwDQ==", -2053497086)
                  + var6
                  + S.d("1g6XZmORRheOKVOr8S0=", 2029637166)
                  + var3
                  + S.d("vKLowDMNPpLXU9XF", -845775920)
                  + var5
                  + S.d("hiVUIujjvEs=", -1928662872)
            )
         );
      if (this.popup.getBoolean() && Snowy.instance.getModuleHud() != null) {
         Snowy.instance.getModuleHud().pushCard(a.a(var6), var3 + S.d("16SI7UwmHsk=", -367907970) + var5 + S.d("bTAmsA==", 1523394257), false);
      }

      String var7 = this.ping.getString();
      if (S.d("cMkdmvmB", -470217531).equals(var7) || S.d("ZMTIDK7u7uHiRlSvuYYIYgMF", -72358831).equals(var7) && var4) {
         var1.W().a(bpf.a(new jy(S.d("LlzgiZMZWcGWmqeM3CD28RxR3No=", -849087787)), 1.0F));
      }
   }

   private static final class Rule {
      final String name;
      final String shown;
      final boolean important;
      final Property toggle;
      final zw item;
      final String nameHas;
      final boolean potion;

      Rule(String var1, String var2, boolean var3, Property var4, zw var5, String var6, boolean var7) {
         this.name = var1;
         this.shown = var2;
         this.important = var3;
         this.toggle = var4;
         this.item = var5;
         this.nameHas = var6;
         this.potion = var7;
      }
   }
}
