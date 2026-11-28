package com.snowy.inject;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;

final class HookTable {
   private static final String MINECRAFT = S.d("+EaGN+NT55wHNEOS7EduNlU1GeGQy+pRX0UwUBggEzjh9sB34BcVXtF2eOYAEIzqF5C56a5YEuEb/II+", -1551968110);
   private static final String ENTITY = S.d("Ivfsk5LMZUl2P0oRyA6gUN7wA3itEmoE5sb9dIMOGnyuxhPeTjo/+Q01lSRHkHTceQH8Ey8D", -2142645398);
   private static final String ENTITY_PLAYER = S.d(
      "LTxCEnwEIcMr+tXb9H4NFojjb8sR4N5/21qm5mMlmhM/BMrlv+Mlg/POW1R8jIkijQbc+oNrDMOyby1FImBnAJIOyNgaGr5KkrlmVEHUSYk=", 732330619
   );
   private static final String ENTITY_LIVING = S.d(
      "lVG68reIF5JfZ4i/kJc6y0h2xPnaZdC2vgNNFGw1zECP2jG/xIOSn1dSFxrtVNv+RRQysaunfL2orsgMLfk2SxQ6iejovqhsrH8=", 869882973
   );
   private static final String PLAYER_SP = S.d(
      "l3Pf60r4Bfd3rdd7/DBJ3vM+PtFSfIDW5ImHikA/Dl6UaPlSTzhP0e/YlWq8AweSUUkQpv9kmN6EjHAvgthXXa/zaPr+MOXzWxZp/ly3FNznt4un", -1795012004
   );
   private static final String PLAYER_CTRL = S.d(
      "dTUq3SK9I6vFg5n0cEUh9o3RZxiMd/efAcRe5TB9nVA/DvcG59r4o4uYKnEZOIDi61UE336FFk8r8ZAPiCaGUXAasRXVUCQj9GEUPGlfN5lv3MUIk3zVjh+FlNLcrIHEEAuXHiMy", 890610411
   );
   private static final String ENTITY_RENDERER = S.d(
      "ExDvsKVnVBw2PFRg/m8pkAh60k5JPGRhU0myIn7iZ5WgL83O9V3ffGuJGjVEIwfaDz1IEvjqsMpvlkkFP0Y5sb1iaLxI7CvbN55zXe5RIz0MDJQQ8Tp8yQ==", -388325947
   );
   private static final String RENDER_GLOBAL = S.d(
      "dRtm9cpAhkYFMjVChWjGp4IbghVs7YhHWIIlXxdRjXO7/wN3ttGeFZwFrjpOvIQ2B3WDndFy3PfDcxvgfs7/yARcXgzCgemLr2WFY5mXHpUqwJpN", 518129712
   );
   private static final String RENDERER_LIVING = S.d(
      "pYeuw0M8RK0wB4HAEwStr+x1mgpoEuGSyl/sW+rde8IlTwnhGtzHkKq1i1Ig7oYtr187tBMm4qpy9pbAScQFEHkJlMoT+gHCOLVhmn1qhBpTz/6Whnw+Fq8ctixvOZU0ZZZcz7T+n2HYgzcEG/dOVq96",
      -628700901
   );
   private static final String GUI_INGAME = S.d("NCG30Pu9qwZTRUpOs4mk45UTCspXHHDafJidJMVwIr4jLqiCQzmvQi7k+MbmdXxpwnagNJwWoq4sgfsA5OOe3ENZH8w=", 293303416);
   private static final String GUI = S.d("0uNxcoq6aHbEASqJkH0GEmP7uOiwER4FyW3Y7swoWu0RyqSuhV3yk5pD/LdxewZpcViuCBb2pZw=", -859792030);
   private static final String GUI_SCREEN = S.d("8ObE+rsRV2rasZjx5MTWuK7HaA4xsTjVm4F8o29wiLamIYpZy4wNqYnDdrBednnONrKIk0rZ0w0cw7FQxQruKftpqqk=", -1634690943);
   private static final String GUI_TAB = S.d(
      "wDxV8okFScfV7SXLvf6YputkVUMUPXNBrV5ZvuM4IlK/EG7s/o2GviuiHbZHaGzFms1TayTI3MpFSOlecgiRWRO1EEUYrxdOkJOFyB82EmgGSXwcon2arQ==", 1406707436
   );
   private static final String GUI_CONTAINER = S.d(
      "R7O2K7OIzKOc++Z3Q6vjPQk525MJdPsrD/UmrmT86hi4fpRzWHjWwzgJRr7SkbBXhejczOJf8okHd3OXqea5JPML75oTg0k+uUFAJtYsyF912H7jS7TsH9IcfD1+SQ==", 786252193
   );
   private static final String ITEM_RENDERER = S.d(
      "gpUENJwYhZtdEjT4AhW+ztTMj8tDrTa+YXllOOzgWbLre8C0K00kKVwE6dBkpz34NEQanCSFOSgDm/5+grrBHMiHGBOxcJHsDE1UT0Mqa3YBRyY+", -1266495682
   );
   private static final String FONT_RENDERER = S.d(
      "pow6jPpT01GIX1iI8YT2ebhofcs1XamyOqoaTYeYAiE/FdcgCnN4HrsNFyCMC9DjiFy2j3AtpHcw6Ny/fZ9SnuPNyS3CvIw99vE=", 1218808201
   );
   private static final String NETWORK_PLAYER_INFO = S.d(
      "8dZWWiUIrrbRFR46HVJ+1QbAvKRpomNgw9Hey2kV26vvk6incDFBHdwqOqyAOds5lp0dykrP3qDgWjMLMlnDy0G8mlHE1op7wYibe37UFIWfKB6XUSqPdWFyK0A=", 1759756724
   );
   private static final String NET_HANDLER = S.d(
      "L3HXsUcrZ6spGX7Oyyf7luqFYxmIeWHcVjy8jU5wi/OIvGixKg2v9+rDuUym/DMTcquiDXP5c4LXfP8F/FfHEk+E2dX1oHk9IfN47I7xEgfjJJqp+kNnUHD58FxapJRoVzs=", 452312690
   );
   private static final String NETWORK_MANAGER = S.d(
      "It6BLnfV3t930TQz6cJgmaKqEJgk66WbFSVcQyMzFF7MbE4GBjo18+LkqjGsO66QmGQ6xp4q0hNK3NAwBKs5JXR458/G4LPl", -1465282136
   );
   private static final String MOVEMENT_INPUT = S.d(
      "BVZmSiyCLUKqK1wpApzLcvHXaRAJJ20CXgirJ6zvlDt0+4NGyy8QORppaMWfaLjzhfoSFgatJx4EFbJ1Hbe5OIRb935GSlXxYxo3j213Rc5Q7HwjW4M=", 774287097
   );
   private static final String WORLD = S.d("B5oafp4kmmkwP52fri4KeFtI2O/kDFBCXtFrtyPbUxmFtA5xTobUVGbj5gxGXMz8gmQ=", -1221496276);
   private static final String FORGE_HOOKS = S.d(
      "Q6JnrZa9pbqvkt+AilQT5KKbF4TZ2oU3IgMBh3bMXpSbtKZUeQknqGJmMXahKkCLFUuI2uBqzEWCjKVNxQ+L5q86bBkRZF2SYJnnBwbMjNmJ4NBB", -1716314888
   );
   private static final int[] NONE = new int[0];
   private static final int[] THIS = new int[]{0};
   private static final int[] ARG1 = new int[]{1};
   private static final int[] ARG2 = new int[]{2};
   private static final int[] THIS_ARG1 = new int[]{0, 1};
   private static final int[] THIS_ARG2 = new int[]{0, 2};
   private static final int[] ARG1_ARG2 = new int[]{1, 2};
   private static final String F = S.d("EaA=", -1466359154);
   private static final String PACKET = S.d("eF3WDklh3VW1XoGmqy9JV72BK1IexkfzC2ivC4CqTtl/vOShV6hncqSCCqVQ4qeazB8hb9kyhJMwcZ8BogOM6wsj", 188517658);

   private HookTable() {
   }

   static List<Hook> hooks(Names var0) {
      ArrayList var1 = new ArrayList();
      var1.add(
         Hook.at(
            S.d("E2h5fs/VrlHCQNN30yxGe3c9HaBgfFLFrA/vTJeHYGRi5TbC9fKpqitQUFn1wgjdEVAFSSsJWVu2T4qw", -152121937),
            S.d("5jN3qxEmnQhPmXvz1z7VVOPm", 2137976543),
            S.d("71UQAEed", 1344739538),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("8l/1qm9UD9JiqA==", -601386997)
         )
      );
      var1.add(
         Hook.at(
            S.d("ojvv/yo21yrDkPEVjMwbIeAIp1FNzXJb8t1eRU/QfpFEoVOPUEmdE5w+Vyze5fMTkV8UPIh7KDGDI19z", -1336368007),
            S.d("k+v3QgmuvzkbrQD5KS8=", -2132882287),
            S.d("DAz+xm63", 479355259),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("b5n6oZgABG0mwIlv6h4HZcVR8dijiLTSjWPCPrTz", 1297360245)
         )
      );
      var1.add(
         Hook.at(
            S.d("hAlmHNVDKX5Js5DwRQ9Ra5k2RyNJ4EOpUKj4Rfh/L2/tst5az86FNF7jHkQ2CTe80oXMGgw8iajrsLk1", 508458647),
            S.d("oppRS2eAxK5eGA0pYT4=", 5495161),
            S.d("YPCjMBCu", -1973639361),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("n4aHCzcAk969O+R5NBrCmAbbugr0IXN+RMw=", -1204754326)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("sqkOD7ofFX9m3mTHP8V64Ty+6D7actz75rQJRcC+0aR4dZz+1JLV7WrmgGRE9fpIcRA5JemcBPjLoQpU", 1621526065),
            S.d("Nxw2jUpI7n2NytgVGII=", -530747134),
            S.d("2VRbJtfI", 513677181),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("yTg6ptEfluVmjhBsUFjnQDMfv2L7fcpCszlYkuVX9TFRSQJHdIoYGmO6tLBx9SXUrmWm6yY7V1l8UrI8", -874510360),
            S.d("Npva7S61+ZiSNDWDA4Gf1dYjBXkuXWhfyH/WyfcQpGXRNJlf", 5149156),
            S.d("Kfx3OEpG", -1492755051),
            S.d("4LhGXMoReT9Kl84X8Lotvw==", -863668802)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("PcB72by/L+N7TzA+puza3HswwUUc7oHFfWjzSIICQoRBJT1g9Bq6pyHr6Np5dehQ+DfVtBEKpy8IY1/+", 808596003),
            S.d("09ty6YSmmJHxhv+qTDk=", 1705885634),
            S.d("bysPjFFM", -27557550),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("gFau8G7YpjQsZxXw5HCQZhxL3jklqaOeDd2r8H7D0rQS+v4V/ax/QktT5eNAhJ61qF1Oy5km6tRNSXqU", 1211082850),
            S.d("GCvziW9/fLHRjyAP25tqs7m9aAlAodFj", 1392037456),
            S.d("AOijVekW", 1275835549),
            S.d("buNNHiUJh+Zt3zhIoL9UwQ==", -521677315)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("pg+qisuG0BxS99QjAUceaRVwOYpWCq8bDhRVDFZTvB8l4Yk8DRoclYj8bFhvNjepBgGTOZqupUprwS42", -329716869),
            S.d("Kze9o9nHV4ZLgu5rnUFIVlTaIwfDTA==", 174161857),
            S.d("ZGV6eaiq", 1220238213),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("5S2AXhgmQvnjppsSpm+iejvmsRoMA23shNbDTgWuiXxg/N2MFhPBNOmWwcGSjjw1zkw8qdbmvsrFNUj7iJg9vSfJ4nRsEG2dJkxbbdO0IUKzDmyUetD5cg==", -69470154),
            S.d("oPrYhRASe0UHCZtGrvjG8wEx6RYiFxY9UwIpjVdGHe0ifKOdDO64Ckp6", 2016660984),
            S.d("14NnpX8YIZD1CQ==", 639518257),
            S.d("HtzAU9hmyPF769yNYBYNDXQq2a77UovtZENXBCjc", 1269571982)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("vZ8pla2XfsT68KV7ju5lBFPDhATTQ2r2aFUCUvSL2+04NSl34eUb0K+XVzGB7oBRkrLeVGzpb3+3FiW7", -112807443),
            S.d("25DhW9bU3oDZhLqwQ2ZVZpby6+3Siw==", -1328521979),
            S.d("z6EZ/nqA", -1853960351),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("H3tZKOZ/hdBrWCXM0hycQ4SvxK+W+ghjq3Yvw5aS/HEsIrk52Pptk8Trb/M+qRw1UDpVOVdDYqt4AEtBQXjzvnNSGSC4HQyZQjvWw3hwVOGLnkPVWSHcxw==", 1877780950),
            S.d("97Mly7UgugYNibR5O7TedFJnB63I3OVngQMuE6t/rtFRc2nmVO/bsO+j", 556218387),
            S.d("KxgLt17QmLo6Bw==", 1396711858),
            S.d("uxgWJxMunEzaS+qfBMGyuw9EdPJMXM/hEf0=", -841691677)
         )
      );
      var1.add(
         Hook.at(
               S.d("FuDs1lsolbIfphmr01SZSlOq3Bpj6JteIMceLTbBJRaC1Hca/MsQAJOdZAsVdwjjg5G5wX4MWu835IP2HM1vy72crKWmVUuG00JtGOQfwxbKvVkAOnOQzQ==", 567688645),
               S.d("voy32SkDwSII0YMj+HHrEt0KpQFiVP6SqreSAeuoLOuEK+QXg7k47Ijg", 393809813),
               S.d("p0qJdkv5MllPwA==", 1481233618),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("xSv0h+aGMM8tIPziC7GX+FMXKtcgqVDwQP6Zlv/0nj6iSBlVk3BTqqwP", -943298251)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("k/Nyaw91vSBmJm4/B9idla0CDZHT0eF/Kf3p/5CVKmpk8LhZCQBZrhgch8EKhEAq9RNNW7h0svEsXBxB/BVR4kOYOO14V+v+2teEj8HHHJOrXhU2wIbVyg==", -1370980970),
               S.d("M5QNTgWiFC+Dgb+yhxm5ix/3KvVheMNYDpDv/fe8Q5nyOVp/mk0ME/00", -1427845755),
               S.d("S+mn8B7xSZDeFw==", 172616997),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("07QC020zPUAe6jVXPHBo47HxHmKNfhAsZWqxvtLw+HaYAe/+qBw=", 684661520)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.aroundOptional(
            S.d("nfbGEbvixtcoU4/s/oPDkP4H4aRQmpAfRpJVgw8eVB80Xk3x6T6unTD22VmyHOI5HqWyCSZ5Kzo0T8AB4LGYoifZJcUBme8zxG/QUdWZzYzQ4UkTMWOw7w==", -1630464746),
            S.d("q9WLjwIv8GNouFk9FCs2vUq6gYQ73mNmhAp+/Pk5", 1522542234),
            S.d("jhkbnaCNCEFqbCKD", -133469255),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("ZKSDlxMUwX/JGbqcwIUERob9PpIxSVDs8cenXAO2V98sqD2YtEdy4CcwRjFpSrE5UqNAZK45/jDWVwS7cIFYvfbf1uH9h7mksz9l0zjHqVoq7m3tp5gLlg==", -1453289982),
            S.d("oC7m6i5bfHNP0YNrotAO5xvm/UU=", -1038911316),
            S.d("daohp1wDCX7rng==", -692387366),
            S.d("ZOz97cJkEkKvhido4w7vIxtTqWKapP6ClzTIAh7s", 641108620)
         )
      );
      var1.add(
         Hook.aroundOptional(
               S.d("OfRY0nniqTaR7rfuSJmRYlvBJLI8yR7rmeyegMf11FNV73y4+TXRa0Uh6bgxSjZuwx2ObWOdmiIIBZyGBDI6YaItDOJKAUvJe9qCcfA9VzbEX12UkhqgUg==", -988131014),
               S.d("HKOIvJ4VJRxh5Mape2gGxPIjY3KB2t6g1Uj+UVyx", -1837044072),
               S.d("HH6EZxWpTyfV7ANQ", -1774288235),
               Hook.Kind.BEFORE_INVOKE,
               NONE,
               S.d("FIJ8JXNQG6SAExvuXN/UrOJA4UrxzZt/v0UbtlTaXjAAKREvA25oFigkaVTeK8QeFrlidq5+HaXRAo7U9+w=", -1431752330),
               S.d("qQoDbJu8buJ8jo4koJMdx8KU43dQ+Ap5VaZz4ayg", -760711774),
               S.d("Ydzv1uNLH/MDimPcdyQBB7G8FoQwSDrL2je58VEBZxaSrUlm7FabPI5L", -2018416513),
               S.d("vKC2QLZa+s3jOmXu9TfzdTlkZ8CtGo6DWzF6uGsSXYCBey2pPkYBxQ==", 1281244565)
            )
            .withLdc(S.d("mCgEZqwXDHc=", -471378619))
      );
      var1.add(
         Hook.at(
               S.d("w6xC3UXsgICDHlk164ca84m41AGcad2KGFn36CpgVpKACitwxG5ZPXpsP+5RWhj/uihL9EA3iMIHqf7WsOVjOtIolE4fCJaJoPlYoBE23Ap1HK2TSErxVg==", -2126092237),
               S.d("1bu03U8Nh7NneZ/4zQ8tE8W/0xd9xvo8E3pHdOMn", 884076838),
               S.d("mol7gDutaHK0YjWM", 1854606738),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("yjtfwkdVspr2tAg5EZlDxMPgfHpS4BOViONjwhGimbLStGJVxz7Paw==", -250632919)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("Ao7dUj904ACRbViy7usj30i/UtB8vbW1cEwzjonwivQx6EwHnQYHK2BhyDxrtjWZJS3gq0q5QnCDAaGUyUAxByaPxu2gMs/r4ntR7a7NvfAb1QkESI4srA==", 1340382595),
               S.d("TFNYMtG7sRmjKplEwBygeo0dheR66x4o9y+F+OzR", 1604694654),
               S.d("tCJNX7bok3KtQ/Yv", -214287637),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("duiminUR+VE11uLG/pI8p1Oo6WLvclbrVrlRfC8xRtNCYww+NXUaH8R8", -1096603054)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("KeKeoRFsvpNjMoAHH1ehQzSfkCrrp1fv5FBOGZ5EgvMagX+MYAHWnNYJicRbyJ/3r38ojb8WzNqL9pcxgerK0JBcGvW32UmC2hmff5jfyR0pDHN0", -1161502046),
               S.d("WHpRFxuaFheoyM+1eH4tle3+7T9xhV98DARVvB+C3j3sGbiE", 962779104),
               S.d(
                  "d5GZwmkNCYMaaeFMKnHNhnkrcjhaoiF6RB5MFrp+dYntLgv+CEX5/z+Q7Af57Wa3krPM91a1jrzVgu3t17r8TibnzVV6nKiTQdYnHSjSNme4v4gSWPoeOjmydTXXlzbY",
                  -2119505261
               ),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("2nzfANdRJKO+KoaufC8kV+Cg4cpsNgrQXs1aLuqxAcJY+NeEYIJBYA==", -1607156265)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("OQdRbIViA43TY791C00el0GojvxPlyuzSJ4PAsK/5OZrMCrYsy+9v6lmWQTzviEbZITQwdvnPjuPlStsRLskHstV8AtupTpGOxcEFH4G7M22G9XIKJ+bBg==", -1253415129),
               S.d("SsHWs4RnE6SJcbN4LI8vnF/wQaQ=", -964374376),
               S.d("9gof8j0LUzijqg==", 1612646473),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("Ll5zVJO/kWze/9zO7Xnzl3PW8wbxFDSxj7rZmIvYILACcKsH5eg=", -520128295)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("jnMOQZWahdcxitFj7I36bigKpTwyGk5s3n/tpwitJBDQc4tOTHSQqhDSo43Vl23do9emiLaiwU8TMCKjPLGcA8FEacf9b6Ih54LLcDEl6dC48qcf", -67644283),
               S.d("ieKwYodyRx8qJb1YnIxQgA4NrtXSuWptYnBbaw==", 1795274407),
               S.d(
                  "M0ofiU2/FtwXfv3C0gsqT46d7PspRoeHfxXP2XKqSt8QzMZ08ouvr+uPJduAjzb0GD7pNAZ9LenSfBYeQeW4BNg45EI12BIMAZcJatwa1lwg+zr5raZchOabp4ugHd1OeL1WGlaZSoZBIJga8LfnZylhflvXl/6piCe3k+n5k1cZKU4Zqeqyg7Je2YwhgLIafI7Z36Vlx3KpmkEZ8xqDJg==",
                  -780394485
               ),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("If/+im8cKZZQH0kLNMwvxAHOOGMruOAyLTZ3GmaEE/Tbmsf57EFs40OT6WMEUQ==", 867271400)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("f1wbSLUVP7HfD7ZzZe2Fp2BqTsYSrIRdWypYWImqHtVpeLPMbzaYon8WoCIVJ4OV93KXutDBZYCJf1Cn", -546896222),
            S.d("mzck2GbAqnOxRA8girYgtMZc", 1709759940),
            S.d(
               "PIXMYVhHAJZN4ibYY2rbjvaySBB3qnG8yghokF+m7d9ENfHpPZxI+aZ4FUH+Qru6B6TDWnUneYSBokBU0NspqBr0jF+GmaSyplyFpL6jYkhHey3ncAIRhxu1h7UJwKqru5BDOOd5zIKEzFzugMYr4YkmtMRHW39pJ7eosCbbZ67unNYap2I=",
               1234950860
            ),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("2Labc6XchqJkBH8rnYBV/aAM", 1454039716)
         )
      );
      var1.add(
         Hook.at(
            S.d("c8QXXAfM7w/b9HhsFW4L1ST3pzRt0mmL7GnEfXS0hVVcC7+8rj31owr3Rt0lmW2D1HuLbJ5YCvTrcNjiUulJ6bLtZ1sJ+MhuX+39Hr0E6JE=", 833305002),
            S.d("Van7Js3AuZP0nZ3k7Ek7Hw==", 818728612),
            S.d("1btXhnIg", -539291036),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("rNs28lv101uYioUUyQLHH2PtGTA/Uyn2iOEWiTYu", 1673933991)
         )
      );
      var1.add(
         Hook.at(
            S.d("ofsSnwLtckbT0d/ZHyRnh2bg/LGGbAUbRk+3vU1VQD4JpaHXGkvXW5r3w8bf12muxk/nBJwfZYacXURzZxx9A5XdTe1Uz3I3qN3Z0cnaNZE=", -448282337),
            S.d("KIV3h7jSMZyGBHov9IYM1g==", -172281221),
            S.d("jV4okoqd", -588140345),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("AkCMilei9y3Nn8xzyNOofOtaoCdUwiXIQyQ=", 62614690)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("MnbEN9Ha78hDQstlIM079ZTbV4r29hTmjZRtQMahKywOgYsfU7HT9yaxVyzb6qZT3XAlm8MFEMQSo76gdUOEyU9VuWq+2ESR8vFmjW71Tj9QpslV", -319644620),
            S.d("lJlifi3sKI+wWwb56315Dp0J7ILiIj1EqsksNG9F", 1003057857),
            S.d("HOH5xV8rpBB0pZlI3mXiLB/tIY+Z8gkxmBFZWXodF0SivuYT2F3/YoJ4", -888353159),
            ARG1,
            S.d("1xwf9WYUgjnXUeXwqV8=", 1804272838)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("aSDKfhCdceuJjOTdLUcGDcHzYMPuHeMv9YtIWNWa2UnjjumHa+gge6c2qJNmOrpUlJvnSzxTf5VEVzHPClJREZAhQhiuqXHm/55TDI7VkxcRk+tUWeIa5Q==", -688161957),
            S.d("og8yUv4ewdFBJQiquZiYD7fH5VbLwMcU8gzBdNN3MycTtaWGbtssNhUk", 493162809),
            S.d("NgAO181Hd1fPEQ==", 1623704641),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("2vevU9P7WB86gncdiNugdYXY70COLKr7aYZZ50ph5pcP09hj8q2Uniq+TVl8/xZePgvjKyc/zgXeC8XQY17lEQWobTPvAjyIZZDYprTpfoCFOeSf", -1738391708),
            S.d("/Hwnk+pM7eClcVtQQJ5q2/l24xA=", 463801116),
            S.d("PUz/tVtyJUP/ThbwhDl5kVICl6nWJiJbXEa9twZk7K9V9Ln8QA2LM4wix4QXdIF6wBAmBfOVWiDpvdHTCzmngix+Lh8lQsu+UzNq47vw/IgVnEJA", -1325204434),
            S.d("YdWsokofOLHfnrKT7ETX9fbQOjIpdg==", 1077421084)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("3L+VRW2RbdzVwsY1nTsNH0YYtg+TWtXfqKh/amAanJg+6xFe1xv1HnWAlTTle98NpYhuyKgo02YVb169AgEnGGhqRFJG1/9UpLz7yrYVfIWtet4YrfDHPA==", -2108727593),
            S.d("8m7RJVIs1LIda8xRdHO25mOzfs7lvwfLu43vsdRS8FLvEzxDXMQLTqvB", -599287768),
            S.d("cH22FK2JXIZxsA==", 616129279),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("AeeJMjMVqA60cmarYUV6s3Dunt3J3LjcBHantXhFQBwwfi12kjtwl11200zw1DNRanDSSZ+7SDihI/6MzwYzTT2FEPQ=", 1309396340),
            S.d("oo4e0pdk8Dm4LGwdB4lVQ9A6Bio=", -232327263),
            S.d("FmfynIhE7yi5KHWG", -286170962),
            S.d("tYxq9g/+UbCqSnZcCrYyvybMumQkVQ==", -1945907490)
         )
      );
      var1.add(
         Hook.at(
            S.d("BLE7MEeSH7xCMvQ0Ne3cZy05hdQlsi7bhlGfWTba2uI61nAuX0Nm+x7f8qvPnTBkCjGG57Pl2bFFAFte4MoFPRR41HY=", 1224183953),
            S.d("Z4NpVpgvE1uYm78U1yJRY0/muos3PvCUkDFzQfNFJkAfpw==", -1452687149),
            S.d("MRBy4SwNeDA=", 682239724),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("FdloO+pzbZTnAlPC49tq1OZPCPeG3jrn", -1398176812)
         )
      );
      var1.add(
         Hook.at(
            S.d("RcVdxXJGhruSr9/yg84xSUVdJEUxKNlFlBf9BzwHnNAc5Ufd16ixaDd9gVrrbDg89vkVV8Zsk4IFlgS0nFIztOXC0bg=", -358083249),
            S.d("M7Fnr/BOZo7qaV8YJ0jcMCu+XC1xuEgUZd41Xw/g1y0mrw==", -1643346254),
            S.d("rHeOp0TvBz8=", 1556404488),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("uAFB759J/sk+99WVNis=", -1598394873)
         )
      );
      var1.add(
         Hook.at(
               S.d("j8++Q6jMji2oVxRXxyZc2kuv+hgr9qNjW0GzHXr323XqvgHmUx3S9+APSsuiVIBIqobTQrEGHvw7R04s8aUPePVVEc/GkVSoJBWa/Xky0I4=", -800196335),
               S.d("GLvPWCJeSetmV37Y2j5uaBAiJ5TbGTUex96I8EmjvP9ZtQ==", 368714647),
               S.d("Dt6H8FXvfmE=", 50553375),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("LY4RxlupNp7cDbzwkdOVXnwJtgnh09WT", -669573313)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("8jiwp1uU+z83qAwybOEa5LQ6mSt4ZQLGcGBIonf8V6DrGTuBbwhPePauikwEAAMCVG1Sf8nfhZNEEtTUOuR9xO84GmDnG+eWGasIu52jXWQ=", 2096715765),
               S.d("nS7Z4YauT+CrKxieYIeHGBvHid8l8DRc4DRrm9JPkdBUuQ==", 2034344726),
               S.d("N1eAE3i1xXU=", -973211490),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("L+PKLm+6K1jkjeuNfDg=", -1740857178)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("wlEdZtzqPT4hGNipkv9sPkHoaUl3OI0hV7jbq3Gbxte37Pn2TmKkhkmeB+h3t9IAhsk=", 982005065),
            S.d("FLbsMk5G/r7dyKkDd00lSKA3oGVF/3Xg0A8am/wsE7M3f02f", 744551266),
            S.d("aG1OQk6txUYt/2S6l2OohXCKOUINdhi2oG3u4BagnZDepk6ipe8W2jsOWlE1/PW/qCXhvUA+sCllBawug3yJDg==", -796885551),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("39nydhUd7lQer56LFrPk+uu+Xr4=", 1163205839)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("h+ij/TfvOXLVskt4Kh/lDPIpKXZE9kEoT4SYPo9hdbN4o37HSgYmZ1oXd7QSu3ZBt/kvnDCY/Zqd42fy", 1647212348),
            S.d("ZuUjRqGCI7LD6ol9KExAbfqZTBM=", -1069627152),
            S.d("uagp4YYR", -794443079),
            NONE,
            S.d("/pQ8Eo8sxOtic+MjRUkxtMe6F9k=", -2145737223)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("Nk7WtRGwy/rO6sDGtxZgPmsByWLFEme0y/RQAPXY7LpgWV36M4JBHn6jncJJmafldGh07s0m2xhsz82A", -1831507496),
            S.d("dlxkvpRi8gG4yj7vHDj3GYduR+dcR6PgwFIthuzI", 963418201),
            S.d("yKTgF7cx", -1415461343),
            NONE,
            S.d("1NNdhf66+K+2FYuAGKVkF4hqjNg5u6LhkFzc17Bb", -114713453)
         )
      );
      var1.add(
         Hook.at(
            S.d("joDBnFx25pECh/V5TcyN1pxj2UPtohE6FmMOfe2bUDa3uUQ4PAYeA2fXOVnKBspb3G9J+UqtSjzBUUo0", -1392771793),
            S.d("2SV/T8K0ArPNjuuTSdC7uc2ZYpWz2nIFPVjozn48", 913558148),
            S.d("NvNki0I0", 1923694579),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("R7UwJdjr4YK2y9d9l+U4P39B6lcZ28HTGLVhpR0u", 137656835)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("Be3o73glOBkz2+BgcVwYaPxRMhBPNGQ20AwAI715QVQRLsTizkaaCKwW3Xr8uYxcr/HrbmD+D22gcP3N", -1600113964),
            S.d("M5GSHOEQFy15s/dKAwwwDAqhFJl2TJuDsP1p0Q89434NaeAC8X5T3uSWzaZXoIEkwHt7hg==", -746615036),
            S.d("y9be6D9hpWE=", -1854534201),
            NONE,
            S.d("Q7zqJmTSY+vpsw5CuUuS1AXLffU=", -463273054)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("WrjDeCV6pKfTAs41+rVLb2BWMidRN32hmWJnqa1ZmhxLiPsZ+GSLPsE0RvlYMrTD2d4/WLPJkksRE+2d", 1968008845),
            S.d("FX1uYG7XVd6dh64g39U=", 1927737534),
            S.d("bLnDDMTF", 2127385788),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("8RzTPRRVwOHpUgegoFa3+FEHMLsnH86Rys0TXJomf1q9Rw09ZJmK4TLH4M4DMxI7wQ3Ksw5s7KoWJyLXXmk+3Zv+h/UclN+YjNWQcoLDlw4KUdHS/VhMKQ==", 1464019467),
            S.d("IHKpC/DQXRXzN3hRW/CFgQc4I/J7tdOL", -1376608698),
            S.d("Eh8SnVG7SEA=", 338759886),
            S.d("+mCsYhAj1p6jr9XyrR25sIsaSzkjP4pGxlaGcw==", -1738183541)
         )
      );
      var1.add(
         Hook.at(
            S.d("rZ1RBXW+o9kzEx5ixq421LufTthjwga6SkBA1CkPHobfAYnfCHlveIoVNA+PiSoSpNZL01baPtPf1b1zjRCcUR6KsHq8wRZy6HdqQ2OjI2X/Bt/wQdhmkA==", -44951403),
            S.d("TdPSqORbdv8btnmr/4EwrDbTdO1lkS72", -1394709177),
            S.d("vubpCv+h4Gg=", -932729942),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("L0xEEc6bkqDsHnChDcYXT1W25h7eT9M2pAgHHswD", -1026103336)
         )
      );
      var1.add(
         Hook.at(
            S.d("9FpCkxfZpwLE/UlFF/gMs+lp2VB5SMTy6wqIjyhd/iFHsPk5ai6gpE8txxmtv020ohtoyxbWAX2CQ1SkEW+V7sMWO3dK0TghasH0W8E08PIYH6+VFQuDfQ==", 1921530141),
            S.d("x5JCsiL3B+nTQ0MtE9GZ09r2xAVsMWO+", -412158295),
            S.d("LdkuHn25Q/0=", -1456845688),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("/k7bDSy2Hn1rvxPGAhjI1gg774bR7LX0H6E7QATDkLQ=", -182104629)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("iSCldwpalRpHoGnZKUH3pEafmUjD6g014utzlvSCHu+DsNIy7X8Lw2KDGEcwdQiNThRPYz43OxE1UdFe", -21286904),
            S.d("7sCaauVXnJWltqG5EdU=", 535145222),
            S.d("9uuvhwY9", -1305029891),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("onPJi+M+6IcZW28fV9T+O5F2VcH+v3EjwA7SpSHf3TNiAN1dE0bt7O3hEtTCiKvLEYCP9fydw8Vf1xCg", -350136097),
            S.d("Hz79x9W7WxIhPfHHD/wqX/Stwb/10Qn3hokpk6cVV4Cm/p9d63m2C1CSGxx+NxQJl4By/A==", -1856695161),
            S.d("Z3ZFeP7dGKA=", 94854511),
            S.d("7z3WrJxaqgaQMK838/X8T7Ej842rklIvuIpkzwrE3apUUC8Pp2IWGVmoFgAvA18v", 289550054)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("hcjyu50HtlGSOZDU6PvIHRklyLNumbTdIGYWvYej2ot50qnQ5An0iz5hWYs1TlSO9/+d1eiZbtqlsgC0", -877670663),
            S.d("a/HkGg7q/Z3CiftOfZM=", -1106220771),
            S.d("RcB/W2Xf", 1144761250),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("uLOCIXMRFcUONRCxwaWDAq0xb7TNM32xyE3K21k770II+cIoUUSB5+fZF5DStu6wa4nNIxT8yt4+BUvq", 675706507),
            S.d("rX1TKaKLu1VwpAM1BpLrr+dArvHIlXVdlI36FfwFb0xGQOOh0yVEhvCz5IOnP6KqXVITBA==", -316848452),
            S.d("bThJbeCNgHQ=", 1499240542),
            S.d("8c97jcFWLwJLQvK+tywpceQ6lEq1AIKK9SGiYsLy7LFEVNi+0xWoiRZifp7sIQ==", 1591620988)
         )
      );
      var1.add(
         Hook.around(
               S.d("IsVDXTqeBD2HY4lDXgxFWaRfYTralVM2e7O/2nqsakm5oXiM7rTiacmCv0T8/cK9h9ocYFDiXLOk/Zms", 957987584),
               S.d("YJiLLKxrUQflWWSsa7zOy9Dd2J5CiNW+", -346526181),
               S.d("c+UMM3CC", -1291388424),
               Hook.Kind.BEFORE_INVOKE,
               THIS,
               S.d("29XeK70o7DWFPdajYNtOlNBbvpXkX11QjBxfSm6QdpcOSUZA51QjaKjmxyi2g0A8NFKv52vNtQzo5gEH", -1666754644),
               S.d("SllVMiu+0ULkXTa/pTDHhyYIfM7sYkOZm/ANQTpQd9SHUVQBV8ZwF5SGGjzGQjHD06LY9A==", -1066189106),
               S.d("aZkEUNWvVOw=", -1351506385),
               S.d("rJwa+R7zYD7lnXQFdobl5iqnhN9gYBJusEc83cSxJ46cbB4fMNrRwBbjpaVswfYD", -318725129)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.around(
               S.d("TorELHbu5lj0fHjnZngE2Teh0HbRQHjdbqeVS4wEi/2nkQ5kHFrkmMruyPKX+9499nELwSQA08UKDkGg", -1753653847),
               S.d("GJTx/m23cgaTxSaI0t4/mlYQaSvJN0TZ", 280687315),
               S.d("MHvaJoRd", -1638397878),
               Hook.Kind.AFTER_INVOKE,
               THIS,
               S.d("gm/s0k+XUlHBE+qz1eyAtXlsLAKc6xezdnkUQGhP6KCGvcHv0F7qCrGGG92mTMQ8snT9fUOoV6OZ1R+g", -1160147900),
               S.d("DgH8u5zuudhpc/2En779TB5FRXvdVvZhUy3wnvySQXTMJicbt7Hh44Hu3E94Nr8xr6G17Q==", -1053139227),
               S.d("to8EG0F4VYc=", 207183206),
               S.d("aEh6TvE9Rk65l7iQo1OoSg4cPFavlH2a14LmRYSA0UO9kqD8wxjh768v5uNnqw==", 62466123)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("Gdt7GoBPjMKYisTq26dfnB5z9BPHElJ7Xxg4c5j3ZNGMVzbawu5/0gQ3a2ljhoMp/CvR07w5EI5bl7Y4RWhaFfTM9IaIT2JxM+q/RhCv58TFxeIf", -384975250),
            S.d("hNRfSUbBvmor+GG/rS7UEQ==", -424527038),
            S.d("eeOm17ru", -1577300034),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("58OyDaUtVkjus1RYbrTcr5fL8tji05MsWDniDl/6h4I7oQ==", -1502992333)
         )
      );
      var1.add(
         Hook.at(
            S.d("W+Jop6brC3kMz1HQ19ChsPKFDszzvfSj8VExjUa1+k6tmp97OPA6sDx7kjYuH3PJww4is+bSyjYJFz/ILNDm0dKs3vtO8eUXrg9HO+vj1MJZcEih", 1506388396),
            S.d("SbZkhw/72CVN4Vtsjz+pRozcuiBJ1B78T0FAQv4krM0zZr/Fi0wNtfg9Q0CM3A==", -1863882043),
            S.d("yAWeU82v", 900140436),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("2+CQffzoUzCBgs4FcJVLTeHm+jyW28yeshxK1MHyT8gjQJ0GmsdTsM2s4weSgA==", -887754504)
         )
      );
      var1.add(
         Hook.at(
               S.d("bfa8kLQBIFC3RDlqO9Q6iUnoAKRyTVycF2VLVtwXvgb5Aj4x7NaHvx+BlWl7l6iDVe5mfQK0wDGhPyFU/xvwOyz4+a52/rCvd88luN+Hna+jpol7", -342439134),
               S.d("RZgvYfI+t5/7Mal+mS8xR3bC4il/7AwB4Kzqqy85wHX0cuzYtvYh9JMI", 1280087177),
               S.d("RnvLBU9d", -1515533563),
               Hook.Kind.VOID_HEAD,
               THIS,
               S.d("ZomK8emT06C3UVOOD84Srx2G6UOUnejGIkGdF63w7lQzEM46W8SwMw==", 1498784921)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.at(
               S.d("W6R+AX2jOd4A2MZDBjrVtc82ms2bfZWEZHZzfAIveUxjdWXmnWbTcCoEnxoO9jX4MuzH5THrokxFnw/k0i3g5WmG6PwYzAqdpXbCpDQzm25DQP2+", -1112393629),
               S.d("Dxnao+5ozmpfHMF+kFrDa46xVMQZcPypSRBCNM9XCKG2xLt0n8X52hwV", -1413734155),
               S.d("GS/+rXbx", 1963893949),
               Hook.Kind.VOID_RETURN,
               THIS,
               S.d("Vj1PhQfLyb7PrSttMojzmz+uqO8EpHpHuA9z4A+Vl7IlDVU6", 1276484978)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("N6RnzzvzKEPvVNidlZHqv5bSTEf2Rnm2ZkYITjdjI8H1KTQfK/OmVrUSb3RPH4XXKLAxhaQIwhejHfGjqLBzIBdXQLE8X2b3kciwgVtp4crG5O8k", 31641142),
               S.d("9VpNfJ2Jk78hq9X/Qihy1MIgUtyE58ai1B7snlwPjLthBJks7jlrhM+f", 593378097),
               S.d("FrFhfxWc", -1816365486),
               S.d("lV91GoIhFKLUZ0jQw6yRRXvjXX2EfoxX97iaaIjP1KEKc/I0oxtptY/uqbipR6ORI4DZ0GbULq26L3BSOsbagaCIv7AE9aDyOUpb8YhLPGNrYfKS", -1854239023),
               S.d("gYvbPto3G8wr/yPdZAj3Lsh+Kkjzjg==", -1933768803),
               S.d("g1Q=", 409531861),
               S.d("0VTrqVTmLsp0qyXGYeEdrA==", -1573244179)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("xhzkqoOjsDqNSXD/zYxQVTbSrIGYRpLvv0aH/BexmNPVedUfwWp18fIACWVPD3dfP99BfM/GOAoe7EI/zZmdVjZpJGhFBr4tjkjZrJ5NKxZofgnu", 1436523208),
               S.d("6szhlD/olFcEDDk3S9cQ1ZVBSCbxs28AWPtnjk7gmqcvJjB5yTMRzyDn", 1738457362),
               S.d("uqO8ciqd", 896632547),
               S.d("V04dEKgYHQ9cMDYXNtHwlwoFwMQxPe+UR0bw20h3Z3qCQBivHOD0lONV6G/Ym0ywk2y0bp4Zppyjd98wvIKdhVZyQsg6MJcwDnPWnnh3mp6CzQJz", -1324506065),
               S.d("ZzgzqsnWE35NeF1uSZ+hLEIZjPxZo8I0mTo=", -809537212),
               S.d("zVU=", 462253075),
               S.d("gy56/snLP/6bz6112ZoJ4EVPKLM=", -486486281)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("TrvnMTi7uN+PSiM4WDOsm6m9eGPdAlyyhjUd7hjr5SQXn/sntApTZTShZLRt2wGuMT6LGOOb", -983387311),
            S.d("yY6eCXysNxsjViwGtJIMAAh7SoQ=", -941110178),
            S.d("Qc1UGDlQJWY6M93+", 1439004385),
            S.d("qeV+zZ4ujsw71TH3fAFcAWRAArNEHIwosWeLJFNcTxOMI3f6Hz+WM1d0rkBAw2AZrW2Yt516", -796090436),
            S.d("rO4hg9oABYWA3Lnj9xGSqspBdl9c/A==", -1419075443),
            S.d("hSo=", 2105007600),
            S.d("5eZ8+kAXfUHBguJgNJ8pHCXO2KwcFfJ+UOY=", -26088317)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("JwLJFUNoayp0v9pLNQHgIXRNn6x1ZmzNmfDKvkeoIlvt4S4tN3G0dbsYWOTYB7G/EtY5rYOWq2ULCociebt+hyCPWPXGBfAuml0=", -1776650846),
            S.d("Z277Bs1J8iU=", 1164758204),
            S.d("laogvlMg", -2120252821),
            S.d("emT2wXYS0W4k0fZ5yoCQeGgfaAhJwrYF9brdNjdZbUy6eX4huIR9Q+83JWAIja51w/clWJAvaHB7j3a8fhh0KSKJT4TBSawbT+4=", 1005555985),
            S.d("FYNRzWl3Q26SeyXMztuzarP4hsRyOw==", 1776785613),
            S.d("kJ4=", -353896128),
            S.d("QFs79g7H9ijKJcHdNr0=", -1239528216)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("/D+4izcpKhTRNlBPW+3ZhLJnMAK9vgoRneLNf0WMnb5pEHZYEgcOayi4xWNtHhAcdw/ESgfIXrV1XWmcUkx4ydKBVMGgW6bZIpg=", 158268974),
            S.d("v3bM2EdIu7rBQEfZTMjfHR5bqoQJlYiH6HZ+Kw==", -1430398640),
            S.d("IZDqdD3q", 128786979),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("z1UsIPhDukfSWtIPiYMzkuIGWCGAiwjnr5A7G+W3o2uD5fu07473ehOPfW54pIlutIxO/hFtnUfE4r3YjRyqMx0mIXIdG3k8B4g=", 2094973052),
            S.d("vpWMorr29sM=", -1560443947),
            S.d("HUTKiscs", 106650266),
            S.d("WGzUgPHO4Q4DBMjuDdGy+uGCFrk=", -573876608)
         )
      );
      var1.add(
         Hook.at(
            S.d("QwWCr0oV1jFZ21G4TGwwbRKW3gC3qDFk2XBrHRubbDJ1yQm1rCZ4hf9oxpvgXepTdbdO/o0Ax7djU0E0l8IaV1fniL9b31+h+QI=", 1643858639),
            S.d("N6HCiorbRv8=", -1154166439),
            S.d("Ct2lHW/R", 1858544176),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("IgN1mxetFCsOVCU87WSDAb1oMF9TIN0vzFlH6YVyVls=", -1732889823)
         )
      );
      var1.add(
         Hook.at(
            S.d("lEhaHyf8t8/16wBLONG1HVPlBNO4N/nvcDntrDJxrq4AjfgsR/6zy69OQKYWsShdJf6kOzTVRg/YGWyWEqed/OY2JxXDRRPoBLc=", 478139375),
            S.d("62DcotZpmsjHUwO7bgekjF5ofanMuBDk3M9eEur4p6ltjtB6tGy8vVp4", 609069734),
            S.d("Te1iJyQpqv+19w==", -120365668),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("zcEXueVYe1zM55Lpb9I/yWVLNKc/TWrIva4=", 713483113)
         )
      );
      var1.add(
         Hook.at(
            S.d("1YGMLANLkj8A3pFDAEn7hdemOm9BD1hj2aLBo8L0K+YMLC388FlJmqB470Hv/HjeKYYSyfWfN1ZNaIV//3IkalnilHhg0lu1r2U=", -1273759903),
            S.d("rNJcg7RhK4mdiOAtHtMNWgbot+onIn206FLojIubU3uJidnD30X11OGM", -1085133364),
            S.d("op08+A1SaneW7w==", 1823052708),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("BgG4ThURi+NUbFDPmhBF2u5r/mYZrZ1BCyFfuw==", 1070713972)
         )
      );
      var1.add(
         Hook.at(
            S.d("Fudq88Hr4uZ/WFomXWNpSEzo18Df17U0u4J9XCczFZX/2s1soQzX0akV7uE3TSHMrfZBE/Tdyi3jlrLcTCanub8srVuKLX3IYRFgX1Fe0BI+E40n+bE=", 1206336121),
            S.d("nPOesdO+298dlKezz6SSLqmFWg83xIE3fd2aTGJsfE9oRkA1o7ssFPz1", 1425042622),
            S.d("TYvzuE/G", -2041826113),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("n7GR4cy7L/0sqtOX7vD5FObKP6P5hw1ncosMLgzI", -511097220)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "t4leA5+QUp5nNGi4kTS5TydXWzHYuxrneJe3ynTZDoYjqmL3s7C09Ev200zhE75hFK/vcO8MrlXqmDTI7ENsIA7rf/9GA2jI+zLKuQH6emIjUad6YUvJIIXZ8VhauhDe34Y=",
               1324995563
            ),
            S.d("Cj5yPuqdUG+J35MJTPtQp5IdAVCK3d+SA4tGFw==", -1405722794),
            S.d("tHrT++R5TN+nMPCIxMQxyHF1BX53EZ3xSrJGc8GOVIycadDBtzhBFll8LwL2PNL3UXCcy+LTbLDq5MA8TAMpGlnu", 314326724),
            ARG1,
            S.d("pMnKYul6i5rpRUbCaDfoJGPUZiof/GX/oIwZ8g==", -1324873602)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "3UC80i9QWiquqgZtv6qjE0CbhgNoVyCP8pfNNc1bSWl8YvRqr0354B1sMl7jIUn4KOBubJ6DbrLqP5PQpdIPpvzhRnF/PayekYST6iyP1xUMooAV4La48unFNAbEWIsO1i0=",
               -126756703
            ),
            S.d("Kj/hfbmcwiGb8ggYHiU//L3rrFePJBcz0Uv/ocGtWTGGMSqK0t1MtA==", 1082945947),
            S.d(
               "aKVO9At5qm8W2AXOC+UQ/GWkf/fZDmTdzgN2ayNg2y+bkfokgTtQXePHcAhn6MDlhlaLohZV1/U60LH47WsHK9VTIjRpOpNg7lod2TUEhEa0UxM0Ho5HcpSfW5xN2OvPViSUEjJvmmaa6y85enrvSHTuIFchrJ2UckSxEg==",
               -1507268636
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("fj4AZAMMyVD+Zd8rYtIGVl7/5maxqWpodaoyBnw+", 2128882204)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "wIin18DCPukt+1u4sqwb61J97qPNPQE7hfSWAOY707fvmk5f9whC+pXULJqcshx8f7QTs15G3uCt8ivZ6CVI6tl+8abvcNKuCmgKyyk+mLnPQ2vyd6pgYSkMuU2rNMGOToo=",
               1834344910
            ),
            S.d("KfiEfcvCz0zdv15mdUr7odoFtic5w2mdw7Pj1YmhOUg+HA==", 1641296454),
            S.d(
               "aHkMHZ1TCtqn4v9+rsGmPotOKGhsS+VL3mZDJkK6YvG8oCsRbAv311Ly++2WkCW86++YZMK0p63ZQMPc2wG8UuJR41RORfCJXR4ZjDRy45JzGjhclI2Svn/LG1KU1mEDpy/l3fH1zMGYU81PAOBW2O1u9Lop5Q==",
               863667418
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("DJQhRLWxuk6JfxQMgGcTHgwa", -338305084)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "TeAmvBcveTlW7lWBeLG2m9S75rRSoXNFRbtAT9do/zvOHTF6CerxtWaHI3lo2ceiGgMxRYiRSai2EZLyIJF9fkVAhUr7wMVSa7xQHChCXyUvxhl1xUjOsC6wwCsSMg+HxO4=",
               1224966210
            ),
            S.d("TBrdTRGfyY7rnqLA5r/IpDjD0knro0Gen6ix3ROE9tfcAXaZ9PYnWh1I", 333768067),
            S.d(
               "YcZhdFefmq9ZUgX+56xOzDHP2WSFR9gf9tfvY96diNTzkyhCYXmxZGM4CxIfGt//+ZqVfcAlCObHJpgXQbYIfxpn5JZm2TnRfy7bZaW1AjAfplglZkVpsXrv01fhcsJpSZabmb6Loljjambbsl7+Dmjp/Bme9JC9g/4htXX7",
               1692999264
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("pznEnmyOipV6N9OVpqJLhv7A", -905226990)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "AzyV5BnzCgRbRhUHAn9z3WK8F6AqwNRKwjlA5M4Y01LGkaj7zL09dtq688ogJucrdo35D7IV5kizp4RIL04325nrt1O7YoD7pXxjp4W7TwaAtaSwZEf2GwSQ8755VvwLOzc=",
               1816727808
            ),
            S.d("zQBnyKIkp7P48ZzEbrGh/Oy197daGqLeskfe5Z24S2f7JoHgmnEkEpB3WA/6MX28", 1979187188),
            S.d(
               "GDqoxzx1i9CEZnibOFPyreWRkh6Hn39PuDDPOffVtOhRe+rXi1k0Wz6ooE4aOEcCRUzCoFRKtP8kNHww19cDIKDswMJzsbAM3FZxm1ckuV/LJ8AmAe2F90Lrs0UgWibgKvhz930ZQgn73mKmRbmyIa1djwcyMVpmoGNwaGY6bLVLLwvp",
               -77436444
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("RB9tBXCwIVgImWP+T/3mXRjqIC/cIIaH2/jP0Q==", -1225438861)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "yitJ9G6pWact5S5brw0IGEQ9QeVNqh0c/D3jKAjDqXKwcvbi0ieC3zaLsQAGgkriUPKBh/Te0wo3RG6FJIWRIHJ+rwsZpGvXoqpTPqabor464h/OC0eVGQC2sib9No4gDQY=",
               -311441651
            ),
            S.d("2QS5MeFN3+K0M/Vsdm9UADPxxSeER9O7t8HexJgYd+q9G1BNE/8=", -483144198),
            S.d(
               "A7CcUZ6mELMIstSGdDTlT4HMhTOSbFFC/fTB65aBJ4zggRJTzUUnBHiSqh3Q0++KCZ9Hxj2vEs/ImRAK6pHTBwqr/FSqEFMZJLv/HQ+Lsc/vKcQ36QcNjP3K07xHHWArb/xPhSXbMH4ZrL8myNoAn8GcbJYB4JsTKro=",
               1720326523
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("Nrc6Y5vr0jJIVJYUbKs4gmYvWCQ+BVWI7KzpWg==", 1747866378)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "08mLyqLgIoRWV+oZGV9o4gJOJhMRQsMbCVB7ClEDMCpw9aiEdzINRuCxUzBs1lA4yO/b4ncphv1OWov+DeYNiK/lDelOYIdfCyfbuYWgMDtJkcLkHq+dy5vrnIInIDjWZng=",
               -17039734
            ),
            S.d("iWcuaqTgeOSFLhtadMgQnD461dRxknqYJRtEWVGcxSkBUg==", -341652682),
            S.d(
               "Sp/Txzu+3k/JlI83d+eLm4XmayzNw2g+gpoFT5MrI/pdFE2a+p77cHgdt8ptQnWEWXc5nQXyGeKQFCon2gbV7UlZlE4yFfG6cpFQQvOs7m2hOsRRQ4Ej20UB4WYbBLtyk3zpsixJO+2fcaUlI2C2ketIv4nakA==",
               609924886
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("GxjDUvjcmK6jSQUXC1uNqsB6HcbxmQ==", 332983254)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "PzAFR56Xp1hhZ91ZECK44lFsBOpUO1Cp3zmQXofEHuyWd4FlM2JQSnnytPiaqp/HkWpPWc+d6qj98TMHNgVbT3g3caEtHm+UkmDhkDj/Yn0DxOiBg8/oMj1S93OWCwQBs/s=",
               884419845
            ),
            S.d("UnoHSHFZ9Ikwlnf3cG1p48ZZV68FQPRsOzoFdH8GSUPJV1idm6Ip11e6770=", 214593101),
            S.d(
               "14dk4qe1EAdSSWPzT4lHTI5uxxk0f54NMs5yRHHtYWyieedsco20+vvRCVYAJ1n3MFOqO+oPwTZATfmwdOgUoQ9UXHukuecHHWI+F23p9QBUsLIOvJTthCHJtVDtL25pn5D7D4dxu5BP+PLDe/0CyD13huTR9i6ynY1RfYbPqCQ=",
               -1524859149
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("0IBMZ55PHdXZeUZDeamF9+FSoau5ow==", 1139715347)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("aHj1+K+wXTboXU/Mt75pTx8liYPZdv6gGArRcALFN8bnYoIumjyqsopsM1sxXZz/NmP7gYnjheHD1YTyphaeM71Gl0y+LRHE", 603456267),
            S.d("FnynQil/Zc8Fd4ePoCdKJno6U/f4SOvO", 184315115),
            S.d(
               "V6U3+SZKdMeHG4o4kIF7PuljeFT86k+2P+E65stp6tjlo6AbPiyuWcZM+vaRVbNqJQ/CU2DS+fZqjpaHY6hIkaUtbr+rbl+oe5TU85ISa2oQkUybpYvzECZ9bd2G4QQBl76qQECeL+zqaygaStfP5Cadmagl+3pm+KTBul9hic2NhCrDeIRHcp+9e1UAje0tKqI=",
               -2117407403
            ),
            THIS_ARG2,
            S.d("yBH6dHv5dPm6XKh72V8=", -155362079)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "qx9XQJkCmdXB2zHq4GluaulaNzpQa395lVACg0LAeDwttqH0t/qSn/+C58fvoiuylh+2Pvi7KMoK6JBhO1XCOrxPzKNOAiofcBMweGs6Dp29lYfV+12vyoNZoLSkdcasfFg=",
               1582469889
            ),
            S.d("q9bqXvqal68oDgqBrimMaWrIQAM=", -1800815606),
            S.d(
               "V8jO37gigU9/ZC1AYrQSlz06Fb1vNsVm+OMIfnlWoLBCnVnTzFEhPbzaS3DW67pSwn37nupa6+QcHVsAn68SA9HvQQ4JwSiVKhRBEIreGknhIhu0vj/XNmf+Gri7AvdbCP2JpbExAE8=",
               -816254090
            ),
            ARG1,
            S.d("BsdoE1UGQqU=", -1015762397)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "669udLFpxW9RoxyW3FCR2+AWw4Bg6Nq4nXcZcpWrOOkeUZcxIu1L9qKm8yw2GSE+GNOWZp+MGdMPeUBZp9h5YE2EZproRZ4Z6WWaPMn7uNPz8Ukh92ay+xnUCqbqBdhFM4o=",
               -1373400781
            ),
            S.d("7cR3qSYSWWV4djIhOGzYFQoATsawcW6x", -1884368780),
            S.d("zWs8D7xuqJQ3HyJK7oVDFIw6ktHo89zVXD5NxgZsrb6eL0nIqbaZsoMgWKvP2B+gz20GNZhdpysjmPaDiF1soys+JBJXdEq+fwIkEQ==", 2077165500),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("Ky0+q9mhL10zRIUoAePCNSdHJAo=", -1972243799)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "9aFUwrPsjfgn+dYsPIs5Nf2n6en6TD+U8tKAM5ON/5sKEO8gEvPZncbOf684Gs5jeIe+4fa2eLDXcuUt9EleMRQno61U4i//VexfrHBgvsuiTLbmsRG2CZYrWkAmsY/4ZL98RS1A",
               403112237
            ),
            S.d("Ja65RqIT/uYWYl8eyGtrTUBl0WO/7NFw", -100342906),
            S.d(
               "+YkVkV+mI0W2BvMvnHMDkELnuiz0vGlFwhPw0xIFUqmUbDMM7jAxDIQTFB8TtetcElo1zmcsQ89gUVF4sP5bfm7B+edXygepoaHjz02nHwQB4WiASQ5w6AGKsbUrExRr5gt8kFTbAtYbUMAKizH1eL5I9BFYCjnW57r0VHSqmYzYE4rM2U+qBAYXHzkSUnY8/lMYOQ==",
               -1707244245
            ),
            ARG1_ARG2,
            S.d("T/odpb4C3sPyOxJh", 606392209)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "JEF2AO+XqzrGvXz7SacCVfuEoDTdMrrvqjg6VdI32U5qn8kvqBB9JpueuYmGUPjbzLjDyOKqrF/ALw8b1faD2o7l9EIoWaf0kU58U+IckPoSnrNjbZHyi5Nh5oFU86yYYn72PBNf",
               -730078135
            ),
            S.d("niYxYDhFGieLbizNjwIekp+GT0Y=", -1950597066),
            S.d(
               "cXNDMncweQCgmi4mQlS2s4aKHF4KLtkVc4HGqrUcocrLthXxiMQd25dpTKifXMYgn1My588s6dLTu1bYTUKBSk7RoSRVkxIN4JcDPP1RP3jhSb40PWiQzrRxuhGPn0paMETGQyOYeHhcjeA1EP6r3O/aCL5tHB1lbElxKY9G",
               -1288630757
            ),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("lPH8oQUpkeilZ71wRYaObw==", 1228612586)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "mrQpZGQMunQzVOA5uOIE4tvcQVvSd9SW4LQxMreLQhWvhXWyC6TL2zEnUPoXAX9IkB5I2oU+Crxa8KwzB5QW0FU0WwznKoj9SBBa3mLz6l4wIvJiO5etaRYoNh2/piTsGw3rGqkH",
               1861991817
            ),
            S.d("MwoV0VSFDKHxB3IOlNsB1jA2CphRvBpQSTcpf/fSHjbspx/jB+xwMw==", 1944050774),
            S.d(
               "HjFhJ4A+BqUK/ePMu3F9Dt6KouUz/un7LmKQz7GmdbcgvSNn6argbGhkridH/ZhW1iV7dd0FzbQxnaMnrTxNHczYHD2XLjm9VtjdgobMAjUFHSmYqpZS+MEzqf2mR51guOvoj9h9RqOSNyAQQyTWDVEyngdE38zb2hNYTjLa",
               -268573142
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("+qlwnysEVhnfTiJE", 964131225)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "yxxa4bbeVEMyRnrMltWbhDMbQ0Tld73/rYBEvIaeKeR0sggKoNcJiMSwdGOvVaoiyaNjPDJxve0x9V/B+OFqRGG3A6DZrtc9uPPN4sV6VGuNwbIU/5ojDQav4X/pDOwZkCvwML2BQpGOfu8oyuQUz3S7",
               -991560026
            ),
            S.d("HwFgTj8oc2iC/C8IHH8GlA==", 1294123545),
            S.d("408DBv/HJps+UXCo2/CsABcHDFw9o5QLt8w9ese0hzZJVntZYEOrxlBAzf936ehxoV6SzPJkhYYUYh+zDWq2U5JlpxC6FWjd+2Dv/kL0zp5fy3b6H6hug65ZvngQxg==", -753764493),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("OlCGJdSLTpJqSrw3cvNarQ+JHC5F9euS", 1047558272)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "pZx5Ludl9/wQHKEB3S4fs6qtVerhrZ/IWpc1s/r5ShLEFvwXO36EzzgbQceQ1geTVNEQ28nY104zkdhiPXN8RAG+FZIgabJNLGMYWcHK+Wzb5hOiutDn1V/mRo2YgcD2Lo4rOkugLENMLa2pSr4k5rLR",
               1544335976
            ),
            S.d("wNAys7YdsupXZsIQ5RU30A==", 909905366),
            S.d("zdAbbSvgJQZuyFGA/CLHlxUkm2TcJMOHXCdFG11NBwAG9NTDpCbTXKCr2mfBBPTZ/AyT2MVzV4GMCNqALrA1hhITmsAYl8gMkkhvbYDzUvHjtKcBxUk7m6SYz1oXuA==", 634418943),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("9/tKId6cj2/qSU6TFjccAVtdjLJCZQ==", 984982492)
         )
      );
      String[][] var2 = new String[][]{
         {S.d("bKBeC30d4r18/d36X9ev4dyNuDshrAG4GXk=", -1481574344), S.d("mbejx7HizSMG+zBn0OA=", 1289651212)},
         {S.d("XJMX645zUKKEAo2o7RyXRd0OcMTjw9JRtwQ4Fx7RHS0Pkw==", -2005967749), S.d("vWV5CTs/dJwocPPYlvJvWc5bTamjXQ==", -692581906)},
         {S.d("DJ7eCVwI3aQ+XhIzW1BJYezUoqemu7Ud2hqazBEY", 1486038259), S.d("G50K6aTIBe6IKHBlCjtTUi8B", 1568998309)},
         {S.d("2459xhUeDd2TyyizgXM/ZClbqgZjVb6wMROtBzGxc8r2bgksPDg=", 1231167787), S.d("JwxoB5pl0qWkRVVL5qm+8R7MJ2Oh62TxiMY=", 1100728797)},
         {S.d("lY936ZlG6niNwHWlsRYN3xneY6iZ7t9jURu6xXaw", -626811648), S.d("cEmNYpiSc7EVUx2c6ZZs5jIy", -1373808514)},
         {S.d("Uq1owU2OlZuw7z1g65Fibhy0OKqOe3/WgM1/GCciyeND8IuBwYE=", -1293583842), S.d("SS9Nhwt+pCm+Wuc5LmPh4sOri31k+3IR4Uc=", -1090415654)}
      };

      for (String[] var6 : var2) {
         var1.add(
            Hook.fieldRedirect(
               S.d(
                  "lcDG663HF6hB7+sv00DjGOJMMaEyK5HYNBF8CXcyOeCKIlGIDHxoVcsUvL/yVg7VuYpxAiGDXfqVW5oQ6/7B1VwlF0wutkMQ3+jt1ykCPWrRaIyPwZmWqvdewJWkcmA4OdQBHN1FXnjJ13GHygcar7kG",
                  371112868
               ),
               S.d("+ntC5W1KP6WHn2rdYQIFxw==", 1647260199),
               S.d(
                  "sRVeqSuUO9PE2V1I0+HXlTrmmp18Ydx8qXVBdSyZ1+L+AEgU6i77leWJ4i9jSJQRe7s0tws5D/I6V+2Xp+MRyO5L4vCE4AsEz2uThvhPPEVsq5OaMnGHgp1TtcHaBw==", 637206947
               ),
               S.d("BS4/04rWbthziOT4Ss41QWPW5yaPeFy+fz7yqiWQT7bO39IC7W1Sxu+MCHdjf/IcVR0owt9l4OC2oTkmkNRy83qVZrzwkXUnQrc=", -1708816507),
               var6[0],
               S.d("yiY=", 1806654356),
               var6[1]
            )
         );
      }

      var1.add(
         Hook.cancel(
            S.d(
               "l6rVMd0QQBFcSh/3OTpA6SGwba1M4m+SbbBpAXZIG/cRxMoN5M/ZmIhX0VteE0Qo+VQhSVGsOR66002gRrv8v5T/H8iLi4ApORKYpzz+CJpltPlCTrcLKjUs3LPQqQYe8YBBeBEeLmlbwQTI/Fp34Tiv",
               481641191
            ),
            S.d("MGFdqeVT5J4TNHHKR3XCgbQ2Mfs=", 627639291),
            S.d("BS/hKT6/KndZNZA5Q0GM7fFxBrkaW/ItEmUSlE84lJ47A90BXuayzs3xjaVmW3REnLrJnmRlbh1qy+wIRIDyB+67WjSGJJ7/AQoT+dASJhTduIzB/E08mw7y", 1956844686),
            ARG1,
            S.d("emevqKc+qF82VTzoYuECeg==", -1999055669)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("i/unir8QwKJBsgRiFnwxjeJnA9kEK8zj1c87UScjPozuZHXAd72Lpc5H8GflGEM3wQe9O39tofnWF6Im30kb5i4G9uAI8gBMN4+f7zZmBsAuHOr7XYiy8Q==", -2101687550),
            S.d("S/4XTiMYm4ZdG8z0rJ0F/LOVw7ybsTpOpQsTERJ0u7M=", -660741297),
            S.d("FFxUE1tTTzU=", 168018335),
            NONE,
            S.d("pZykIO0g5dt4ak/g4sQ=", 77759390)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("g2pBSj90FNEJCkWIUYjhlWJHYCpL4TcTey5N08fAtgb9dbNfARUHV4hOdGMFGxWsRC2o+ZlpIbi6Y6hMcf+PSDSNTRlFuZCfxNb4/FwKXzu/lPeFpQH6Mw==", -365947843),
            S.d("P07r8VcnhU3ivH1u0sRO8TiW4B73Fe8E", -1194244380),
            S.d("UyWPLHyu6gQ=", 1396243833),
            S.d("YKGDLRpn04wNQDXuZnrTdePsJ2ZIHwZArOll24WslowUXOL7MI0HZDV3T+hHBrs+tz5p1tNI73YheT/jNx9KrGZiKEzL0ROfl+aek2g6", -242471668),
            S.d("P1u7Wk8DkvE+8hVH", 1720492449),
            S.d("bsUEmNpsPHV8+l+yLEOISMh69Se82ld6++zmZ9oyIS4qzdLZ4CLILEvVsqCLFCOnpNo=", -1448310388),
            S.d("ywDSXT2Wh1jozXKr/8sRIoIt", -998285731)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("Y63fv9k8k93p2Jo1H+9Dtdc09vQMYx/zk1IGCP8UHDoii9AsVu8x6mI+WmcmVnSFOeZaRcY/bruU3Iqs7k6TkoUjG+X+4YcS63XSbvt0pRWoyvMkcHswng==", -1972120486),
            S.d("6rXBMLoZx6AtAXmzWfqZRbrqSOdpGmEirzQ=", 553523071),
            S.d("rM4ULEfDLeciXWjQA8fkdmsMFsqLBRn/7wVNt/bPFwEyfnWEyBButZzc521lyUmRrx3PbVAL+xLMEJv14WzXmg==", 90643295),
            NONE,
            S.d("vJ1X9BYFjZUZK+HgkpDIh5sG", 522974124)
         )
      );
      var1.add(
         Hook.at(
            S.d("XdKCYjYHmEv84j4C5A4Ao6Wca1dW7GDJ6ym4IL01MVNh0wEsqVtAWf/Z3TLZ/3v+FWbJX4+o32ZUJJ/vU8iKX4WDSRyMpk/8xATlLCvFs8dS6gsZ", 2039141855),
            S.d("r9vkHcSLlYNmU4m1vnH2NOo6zl2LAhj79Vk0kAy9PeLLW0NgQl3JgH/U+G3p9Q==", 1481580468),
            S.d("VqMtYJlL0o0=", 1775946411),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("14tN5R+Whkmd10pAbTYuXv35hEmCXf3PPmeeQRl3Uts=", -708145711)
         )
      );
      var1.add(
         Hook.at(
            S.d("nJqmnoRDXHlxn2cSrpKWKdie9gYH+Y9DxgkLLWw9DvaClWG3sM9rNp0j4sqX/s163STsUubxqvViNMXcjYtZ8LMypTcuXakn58mtpQgnvhqjBKv7", -1409197284),
            S.d("fC3ophTzHCmWwgto8OJ8xPNR7pBz7x/bA4XCxLk1u0J4N4fTDyQMBe9ZJPRNLA==", -442380754),
            S.d("KxRFRs+TmwE=", -740349912),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("dmSrJDzh3vIf6d6ArF+ub19VLzQaqcbCrf2cUw==", 1174282334)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("Jm1K2M/1xgNRta90hPYcgUltJZuKWkmtHM6uueWhqMThwlggo9vPWvHNifReyHVJYwiQcUDfJBCjvaZ1uHezcvTUyI86tF2fnwCsaN29Ynj8vv88BmxRmaLSFtBh6A==", 1072462863),
            S.d("fLDUcccwzoDEdP7/BF0AS3BhVOW1dEwqdyelKfN6mhY=", -624080466),
            S.d("7sIl3q/5u9WriCxWd8adpv+P9u1jQkqbleDxh3Haqxy6/K+SQ939Dl4qubf2gzFAwINOXORQD2RDuXI2Ubl5OkHkZDRn8cBz", -1082492304),
            new int[]{0, 1, 2, 3, 4},
            S.d("85o5Q4nFl0plLC94A/48qrBisYj3SI9q2FHkQA==", 1862443637)
         )
      );
      var1.add(
         Hook.at(
            S.d("3hBMnA5Da/tCdoBW4r7ahLlqxHu1qsvK/mzvrRiBVP1oZp7onlO9JumXOw0Tp5sLRT+vrb2bX7jUF+LwwTxUyWjBSHcBP+ahS1URj/zmp/pA5fItMk6VE84iX0ljMw==", 2103222728),
            S.d("ZvPlGpq8f8ezfSkpQ9Y5U0HNT4t0zIL1XUfHjbj2gic=", -437863217),
            S.d("7mDwDZD61ZEPET3ljk5VSGRNcomEAZkuisiEn9t6wGbE+N54EnFTqRXZ1/0nCCN1Z0FG25EPHUE+8r+dsQC+BP0oqEOyZ+uz", 963245229),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("lCHZIcN/Be+El3EeS+QdGkIiF4c5vLpdSgnO8pKngt0=", 1338118505)
         )
      );
      var1.add(
         Hook.at(
            S.d("HiMvzBoihhAp7FH/uziQMR4btCjPieqJzJ8KiA1ST6ExBT0O0Fo1bsV99N5txEglph57bAue8VyicuG9xJInBxhDUFGmLtMXV02L8otNciHywRPVKMV2lC49dUxgQQ==", 1826553404),
            S.d("NfOz8y+Px/STrnUHQ+1pKB21fog=", 125424454),
            S.d("xeLsJ7CLLKt4xswg", -1469438829),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("ObheI0N5mOomGJ7YvO2jCSqg7vJjbx62Zwqr4gjuQhMJbw==", -1570473564)
         )
      );
      var1.add(
         Hook.at(
            S.d("7z3q09wwHOaA66EARawvfCwch3ZuJhqkGaBz2FWzX6wx6CdStd9SE8d2mO3IUTr7xnvaSsOGw3qxU1mAqVObptbgHKs=", 100543832),
            S.d("Co1TQgN20Gn9mmplAHCQdX0qGRB5JSACJadZaVo/DzU=", -965392534),
            S.d("RxmBlIE6", 1573112721),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("fbdQmrlQTdOGzzXZZNkO4E2yan8F/qFa3LlOWhlknag=", 1197287882)
         )
      );
      var1.add(
         Hook.at(
            S.d("N9bUJ0r2Znzv51AdjYmjaFv1VZ8nPa17HYutrfJF3CYwLCUaanSDa/grb5uee9R29momiewE9KmJaJUwCafHrnID824=", -50113703),
            S.d("iCambXYcoQJh2uNRDa3NxxPi0dBQD3H335RDlKWrx89QuWlMsFk=", 437535734),
            S.d("qU1WFInf", -198142142),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("2aBuVB+bsMt0+/crP2d8LjGCUNJrfa29r4J7oGjQkHGRRavWUiY=", -847940578)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("szEQ6mU+1iFSPV5V4w6k3h/lR+93vRXBeYM6fpmMrGAzV8ajObueKMVgZV8hyFGrPrRHmIzpaeeb06EFMErhnMcmL8zmsJQEfUY=", 1501187162),
            S.d("O0bD0aKN1ana4TWjY6+DNdp8CSZgsprGRk/Ewe4foI7byw==", 2002099726),
            S.d("5Aeg/CoqEmOUtXpnEgCaozFaxxOYdXpRJmj8Wr66/mNOvF/wHKy4DgQD+SI=", 493776169),
            1,
            S.d("fo6O3djzdP7gKjBS310186c0GwBaY+iQMVFREYL4IUYHUdAn", 829923876),
            S.d("Cet4OpA3D4aYc7zoqzyX9g==", 2081472814)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("ah1JQGaIdCECiMa19xw7jNROUEFNE3g5b6QuvJU1EIO0I3HHcK0bFE9b3+xlXp/AyTzQHriW+/AtdAUdkQljydh2z67QUkHDhr8=", -920769665),
            S.d("gF/yOF/ngNT14cvWYNRtdiSvO9UCIUk5mlUXjg==", -1592836707),
            S.d("+VEUAl8LeqIe79PtqztyXfNNH0S3vwtB6oHtQ2mtkXyvEYB7xgbhsR9z", 623050376),
            1,
            S.d("pLbnGlYtSJyTbDM9m5+FsYwbhmpNK939Dkt8RV+ks/zCKkMf", 1804678511),
            S.d("+g9jM7au5r9heYAHGunhsw==", 406042955)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("AVExq4cMWBU99aEI+U2e52W/y1tfLh+/luJ5sbTuPaJ9zA2FiiQrEeDVwA3X5jbuFIpVM6Nfw/2ySNzrqVCRP1JHm9k=", 360616450),
            S.d("IrKisr76p11YZsLm+Wtv/nGtp6mDNE2w", 71047486),
            S.d("hVUhh4MwtJTPIqVVRRFfcWbjhSrqH4gIMIulyb6ObdwDVWori2lx9v/mFpW/SMx291pyht9k8hkfTRbYyaf2NDuExtekNL5E5XmIAC1YoxxrpWpHusP29f7UqybkJQ==", -751279401),
            S.d("Let7EaIEo3XhMrfsLaOEFfpmkrm/ojkqZBXG/XtPGabDBt9yrDETsvznLNo46U71RgNRCEFu1Cv97SVT1Stmk+cUlugpBmU2Q6QEC/2Qupfwi/2l", -1894619549),
            S.d("zOkn0xi6l6acjsbaqv3Fwwhakc1URpg7xDIvLtBf", -703247815),
            S.d("1Lk=", -1776637463),
            S.d("8klBooYnwGmLVBAa43Rbuw==", 1370781134)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("vZdH7Q26w5gd/6ocapkAvf5ZyRNPfJcviBwaAZbeD2m+LrAUZKsKLpRTA2mHd4DLPlKxbURtZl3CAONOzcQbaqAMcac=", -1653184842),
            S.d("F5vorwlT6cUnlEJke4ePiEYo6U3Ip6bN", 698826073),
            S.d("oQdqdLoDylhgRExpG812nSvklFALnKI6yyZijNMZeMliiNSkN03qQtaeO2Hk8SX9Tp08Um/HGDyEWmQMBe3SuAdpAwu7HobQrqMpMzWZ5ZHcOF7OigXMioImbVqGPQ==", -196561791),
            S.d("rTRffPW/SO2CkMQsG+bJ7NxcvMGYnL1JuSfSdkWAHzntorR4CZNhpGmYK2PHHsFOef9DHrDW5aJe/YEvMWrJ864ajUnFlHQS1uzkGJARSqqHW8Ga", -1526530237),
            S.d("5Iq/fzvl5P5Oc+roJg4zCDQu/oo=", -728731030),
            S.d("Qs4=", -1417825890),
            S.d("Nl0X5Xs7Sw+KeInFA7U=", 1910297647)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("o9LINj0W+eC1/8YlYrqviV+gP5zX0cc40Afzc4PlpHGldWyQHwVFqgji8Y7mxOPUtv3w5lZnbXQQICTxRSnvB2sMyPyUXj/hxFMruRNsOmI=", 224112574),
            S.d("IO5rqvWPGFqqIq5Ge1A4psJ863s06H1eRcazBg==", -1216649880),
            S.d("91bMYSNEG41iTly9p+sridfHwvpWj7RksZeeCiTVebxX8AJK898LPR+ml3ViU+0EOMsgCBAXNaLlnkLbU1yN3QJFfP0BCDTYNoQ=", 1080876961),
            THIS,
            S.d("TtzH+YdC83V6D/VqR7+we6WsQXdjHlz/15qfBWszJtRIJHMiEda90M5QhFtGMIGusPLbMj8rGnnT7dOFlPrfmdm7", 1433653371),
            S.d("BmgUWUPLdKIVPCca0I/HS2rKsr31XQ==", 1839411126)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("DS5dAcANEttd9MTHRpSMCuSgl3MEE9D2J87Hsparqzf8BE3qN/uef41uG5b2kwAEaIqaS+I/W+N+JD4qy8zJARf0kR8pb3RYaNaAYg0q7sG/Dnfj28M9hA==", -1191138),
            S.d("a8LRaQN7WW3Z7EkvomHLEapoYrlVipmX7q4=", 300020937),
            S.d(
               "hyWCfEeeca5GqA49aTCqoP/u4M9IsOfSFLtnZZTLJr6UeAQPrGbpz3BkbwPT2iG3uyu44F+p8NzQTXwFl3zuxU6+zcpcxzSnpWZwsxoXLSIoU4064hnSuE2VFinIr1pZWGHC2JGBJd55Hdrg6BcKZ94JsPwrcBcF/OJ2eIH2fCPYybRqxVDuDQ==",
               793501864
            ),
            ARG1,
            S.d("aw2coiKp4iDa/GpdUqTMxVnLMrlnJCauwrWCbqUh1DE=", 1271048479),
            S.d("W1TRv+iOT8aAAIxojikMkJZUGe4=", -1786080641)
         )
      );
      var1.add(
         Hook.at(
            S.d("yQHgfERUlJ9eWIbzrTopSgk7+GgUC1uMa1Q/2Ox2UbJmov06geamcXpPx/azXB+DpEeHdCqOcLvtJtqp4cbOT1j7zB6QX96GDZhBNhbKYi/f6ArJnr4tLg==", -995473151),
            S.d("dx3YxC7VqXsrMpy8OFcotnwv4VAZHWomfQyb5cRrmWQ=", -1069137570),
            S.d(
               "7GyPQUN8/lzoAsbCzcmYaErYgn5sXxaCwv/gzfIMFly1QZyOSzDI+cRNb6GZdR4qo2/XYs4taBGx+2+2rZYAAXT80RvXq51ZWcS3Ym/neb5+a1vNmPWY/FuKFCxtCldja5vvLSKL+S/Yr6oqC/lTbG2tttzXf6Ddy/WRRU+ZKeDtf8LEv2qcowVS16O6DgodVnwamur6OQdPTKbPo9Zp6fBW8d0=",
               -1007299001
            ),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("ZMZC3Fr9RtIiIHOkXi9hZg==", -891320754)
         )
      );
      var1.add(
         Hook.at(
            S.d("6op7ydLTOv5HXETD2v9nlWGI1jbjUPm6f5iZQUzBBXsefH4haoiehDfAMdeeodj2XB4DNlqRtN0C3yzZpeqpWfr5G8sJ0+SffPUX9qb4IyLgAf7zzadNNw==", -267666517),
            S.d("LxZGjbYlGQZXseGnj9vjWJteKPVziVUyUdtBpozcQgg=", -608567159),
            S.d(
               "mZOxqWPMXoDfn9Le6OLViQ0QlCaYRYinYtejG3V5CLsC+ndRpOk+GLDD/l5jMZRqYEYj/B+IcvszHLJfxAMn1iLoXuxQpxaOTfKf4J4L0tF+Bj0H+8RhRQeqFRXU5eQ589bTZSPi9Lxp3j3g9zmMcYTdt2ULHOGqafXKWzQxeeYuRhkSII59HYe2VJ1/WGteF2SjtfSyq8WHnVmiJSUuaef6PP0=",
               -1058362910
            ),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("UIjH5uN+jY4N5jHY", -28170852)
         )
      );
      var1.add(
         Hook.atTyped(
            S.d("324GfUQjFz3ZGN6huipvBP6nzutDEwvGxilC+sXQVoT2PCuoimdblWk93qJDM4b3HKMzcUebeaXyT4v52JqNsGUkBxXAQ5S4jJo=", 1993436115),
            S.d("n7UpVljwlyLyeEahrvjDqqXQciuNKyumJhlmELtl+9IDs+EayNF0JA==", -1488116863),
            S.d("VM2VhaetxhIZS+Ql/qfxHGN7Sz6ujCPGBMU+k7DqfTZ4FiUHGwFW24gfSvf7aLvs", -1532304285),
            Hook.Kind.VOID_HEAD,
            new int[]{1, 2, 3},
            S.d("parEfjlAZi87D45c0Q4=", -483555185)
         )
      );
      var1.add(
         Hook.at(
            S.d("Mw+vlAT7JJ5NOWICICfNVEo82AQqOZXJ0UC13G7d8m+m6t9u7oDn5RGcdHAM/pdr78dfY8QszaZ7lo5hn3BLniQQ00Q=", -26263641),
            S.d("kCabZ1xTBFfTO4XdtZh5fyuBQ5Umm/OIyP0G55RrTgE=", -1212707989),
            S.d(
               "qC1Ga0IyPYq6vH2KfKC94rJjAA6jk7Y8IuDOq1jGtuPfaJipjRaI+wms6L1Z/FyJUVwQiaAqTQlz4aCtL+OV0ROpAm9Ge25a/KdRT7aMRJy/NGeX9HVorqbPspdGmouJzvpL56otsaXXN3h0yC4tTEEcMQ5e8ovHoUGiHZhAZ8Cz5LwiNOP5Si9mwmLyrK5S+AOcz/G1ac9GHXgXB2kiYWPSawbYe1ST8w8inb+d",
               -453432692
            ),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("Z5XdiIRK5i96csYjlEc66Hv6Ghe8B2QL", -537002652)
         )
      );
      var1.add(
         Hook.atTypedStatic(
            S.d("AY9wPhmQaXgxzjyCHyQ4YhxVwg4u50Kb8feJIvPxiFWPn6iJgxDxF8dWdaiFgiq6dXRZeSRQjwQ=", 999419687),
            S.d("tOcV5ux0KYV9YPhYaT5Y4Q==", 161823710),
            S.d("r21HbxY7wuZ5ZyRy98WZ3w==", -1504677560),
            Hook.Kind.VOID_HEAD,
            new int[]{0, 1, 2, 3},
            S.d("/vnkKlfK0nmPSgNb96AzEID+tYwv3w==", -945657418)
         )
      );
      var1.add(
         Hook.at(
            S.d("QEvSpm/EqVP9tMzM8dd8dq0aE7QFayWFnMAEw2B0NETclQmCbmgI6kCVP5ZoJf3A+tXlPXpXGbWrePMeOKB9SywxRuQ=", -23558632),
            S.d("svU/C2vwO4Y+XAh/3Zz+5gILUbU4RdqcXF2FpBg3Apg=", -517740600),
            S.d(
               "1Q2hO1/Jmk9l8t1Ul/sKJRH/uHNs+ZWC29UQBROYA7NOdQ9w5CcwRRyFBkQS4IMsCqcISBf5wfUDI9WWeMvEQkYQASZAGpAmhquEjGLh1WCym1LW81ByOusg3Ee3BelX4NDfl/9ck6FNy8KUVr7BifynEwRADiGUZ5j2ILM9ZsIb+0Q4xWbhGdS9RoZdwbtcNN/cI3ppOnCHU3PD876cOmtL3Ucj2UtYWoGznpdv",
               -464661832
            ),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("Fos6Zoqre/eu2XoqFQR7PMqSX30Nzg==", -365167617)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("EjYiVnOtgIZSeT6kRcVFljA7mMQemohSYiXpBA9P3joZy2zUjNyxywofc34K8ctaGyGKh4EWyPMw7CbZAJi1M4wXoVlyiSAiI6VIUuvqlA1dWk6mzukNvrbnsZ0=", -523267779),
            S.d("HSnt41sYJYfvbT0KN58qcuq6O7BrL5O+JSQcLyZC", 2053236883),
            S.d("w2BfME9tCl8uxz0LqqNJ0/ZYWyxhZPwi84s0CLvqJTn5McP31eiDyOnXGSMAiu0ZyBwG4rzNIn61ui7h8lcVunkoOqLEWj+VF9YC1CFy", 1379541131),
            THIS,
            S.d("7ZxT7onHLeJQI2yjdkm33m/zEs2IAAYUWhG7EbnuCZiQ0xV0m/n8nba6BVoDn6+P3gK+WWTDi8AKvYlJw5ucqbKsIF0WyQ==", 111735135),
            S.d("zWoSTIqpeRw=", -1407882551)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("z+/yRPa3jxxgmXX5FKpr3Kizi4tNZZIzxTjBtNq4LN6tVvCiL49p8NA9rng5fqe0b468zB0fadyruQ5uV5N7tjF8JkJeHvCQiAGpEP9lyil8XPhNG0FU7wQCS3M=", -633142397),
            S.d("R+qJMhj7eVlTyFxBPF7YKW8p76Lx8A==", -2081831022),
            S.d("BjILoqGEEVZHASOt+B5puqMMZLv4WuFWzmJmL+O29KWpjkrSz5iVxA==", -54561892),
            THIS,
            S.d("5IgRhS94NWzfRPcYJH09JHzJUoJKCv/IhqWGLIog6wM=", 1158830607),
            S.d("6xiCR6gec7ZrrJ26S0Gwlmq/", 1186046305)
         )
      );
      return var1;
   }
}
