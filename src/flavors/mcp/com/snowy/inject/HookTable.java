package com.snowy.inject;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;

final class HookTable {
   private static final String MINECRAFT = S.d("JZoVFjTuocwIaMlaEVL4epMkVhEjvSRWHLyrqlrD1HiEpoosF3AWsrBTcMAi5NWjjeJNPTLhkylMSnHU", -342376973);
   private static final String ENTITY = S.d("oGdKK73pdp8aY36+Blh45r7JbdixiuuAQtmiqe3KSRbYzOPaCoHeKA7FUDpC/FveFwqOQRSV", 646787656);
   private static final String ENTITY_PLAYER = S.d(
      "BW/4rb1vHYkWIzY1UK/sv4E2KExvLrTaGF4bJOss6gYgPpwv5aMcEcBqeRi+PcU3MYZkThfdu6TCag0socZwqMOhjdR+Kx/dIk8hhL6rj+A=", 1139313878
   );
   private static final String ENTITY_LIVING = S.d(
      "JShxXVyx9YL8M5kIa4hI95EiTpGLGSeMaCqBJQLRTECsydCIJ7bg1YVTcbkARH2ZUfu3arOLAAV9Mw0LeqjgQIRA/R8XZDdIazM=", -1086363080
   );
   private static final String PLAYER_SP = S.d(
      "AvW15+KsdUjEjQtYM+JAj392vd9jSqbRL2CWcJ8HgsN5X415gGBamSZlEAzI6j+n0bXkwPJruG733OayreLnCwLaJubf4+R7BQY2L+80hQx+dtl0", -1389792360
   );
   private static final String PLAYER_CTRL = S.d(
      "RK3NhWbtZ9dSqac7UfGy6VjZzuMKn1L6+nz733Ca/2Dq4zfeFh0ILOKtX63tALrH+r4t573NBX8y63Iply9sj+7TuWTK1+xH6+x9dIj/bZnnmF+QV6R7pNI+LHKlu23zZ7+rDHiS", -1149398216
   );
   private static final String ENTITY_RENDERER = S.d(
      "uQmjDvlXjMupL/YiDHdB4Y/Uh34yqOvV0zWjtcmbwmNtSimWikJC9yLyJeRxMuH3kbK1bR/Jf9WOQ8lt08KuTtJW+SZT3OFZ2Tv+bDWiLad8dQBQEGzz+A==", -593771845
   );
   private static final String RENDER_GLOBAL = S.d(
      "9Q8pzYPtznqXegKOSc+ZWrk+mPfUPj6QIzChKKYqV1UQu6Yi6Xq3ULRijZlQBgWViNFulGoxrx7h+XfYGOHCkfejS7GMsWl+ZoWujlWXiKUvnmuS", 1773806508
   );
   private static final String RENDERER_LIVING = S.d(
      "dugSMvqGuxM5ESet12uDqLLYt5QMUhrtkMc/hYKstDmaXlr3Yt+j1phRIdEozzStws8jeHg3V9W1yXkxJa1hX/dPz5Y1GLXsD2w4qFgK5rSBgLDrbBZEtw3lzLb2FnIcETaAQpsF7FzGT0ACZH84220F",
      1908932839
   );
   private static final String GUI_INGAME = S.d("TW0Ti7QoNGS+/VqfWTwgFAT102T7QL6YcEW/e0fL/RbJD/7IwgmxoqoSPjX/IATpGvAINejIzRv92nPbnFJCRKiIp0I=", -42185174);
   private static final String GUI = S.d("3y74nxtk7zHUgx6irFUcNkATgI+UcpxgCGpY5kTkK9j2lhk4RquJ+mqhvTa551rnG3bYMRTS/1k=", -1203836309);
   private static final String GUI_SCREEN = S.d("WUecJDQ3gE08WMrV+UPF6hf4+QXPfshOAaDEG9q6ZGm7+gSb3e7zdw/T7juchy+Vb7X5KPpvpUzjZp5jv62HizadQpU=", -1452418307);
   private static final String GUI_TAB = S.d(
      "Enpdjq0r9hBxmhBRo5joDQoPv8M11Y2bpIOaKz3P7DJCpmpWU+LISJ914agmf6AKvZLLismTSpt+90a5dO3Mdkwp6z8s9GoLx/IgpQi7M+nXwD7vrBDKew==", -361151681
   );
   private static final String GUI_CONTAINER = S.d(
      "tjfdx5DpfHXS+wbRuvxOLE9A7EBl1vdU6jzvce9abpIzhBt5UgrnaoGXjZjaE5DeYdQZxlCxsRyREu4QtZ15zChj0tpCM4/45vzRJJddjiicgNCc5BcQfojJXxEwfA==", 1368688789
   );
   private static final String ITEM_RENDERER = S.d(
      "k5Ztdvdqm1fDKoFClfbF4yCtwdboPSpCFGWPbRmMsJR9jzEoBVeQMz7U630neQffGUcDebpIbn+ylCLwkPzPJUXWBu92/lSwyIoHFRy4cQ/G+Kmb", 1123355118
   );
   private static final String FONT_RENDERER = S.d(
      "xL5/+EzrH26qBVMzQT7+A2Uqrr7nNSJsb0Lf6JliH3xxqGaHTpBhrYH5fPDMP5shENr/tIOa7zJec7008mleybjF9DjHclyOICU=", -1752496850
   );
   private static final String NETWORK_PLAYER_INFO = S.d(
      "cM5+kX7MIVvI59eft7EdUpAhQTDmWBAp/GMSdOe08vR+42A+oya3GbpWBj0b+bBtbF+KraXUPwj049BybHyLS9b+3X8ZICyBN+WypjInNyGvcgFlBPftVs7W330=", 900236307
   );
   private static final String NET_HANDLER = S.d(
      "ipszO3ZF5QeYYyUTxELVwLOX6o6lG4r4hNbjVizzXIuIDI3+AHlkejTBmx5eZiXndD5QJ7TDJUbECJsxxELmVjjzmoWHwUk8CJm9XWGjFGXfPVNZD+3/BscPS+gOTguoTT8=", -2073308877
   );
   private static final String NETWORK_MANAGER = S.d(
      "AAckJLwDTgGAa48mEApnt/w/BVExrrZzHOpnZF7apNFIt0Gu6eRTIe4SiCS2Cg26KzFKwnCoSOp4y9NKFXES6jNs7g7z7jS+", 428552521
   );
   private static final String MOVEMENT_INPUT = S.d(
      "2i+wjB6JMPvuPXPnvMdNVzWu8dSWi5bzjbIks5sRDfRRfHenn3yIDF7xCGoo0Cno8zu6ERB5NJ03GC64/lqox/aBrqEmNdufEcwIV27wFH72samn75w=", -22283993
   );
   private static final String WORLD = S.d("Fj5V+d/zQuC585px288YLnHfS4KvsAAkUphqQNfrHBnSCAS86jscjmTo1RoOOkwQfzs=", 662372297);
   private static final String FORGE_HOOKS = S.d(
      "fPoVXhNdZIguGL9npyMRYXD65bjMLwHhRrm+gsAT/UfXtCsr9HSwUNsmhbjd7KFqzr0U2wWjTlEz8Y0GbbahHARZ1BjagMOuUuOMgB2Hu1RnfHGw", -1717541096
   );
   private static final int[] NONE = new int[0];
   private static final int[] THIS = new int[]{0};
   private static final int[] ARG1 = new int[]{1};
   private static final int[] ARG2 = new int[]{2};
   private static final int[] THIS_ARG1 = new int[]{0, 1};
   private static final int[] THIS_ARG2 = new int[]{0, 2};
   private static final int[] ARG1_ARG2 = new int[]{1, 2};
   private static final String F = S.d("mHY=", -420956672);
   private static final String PACKET = S.d("Qo4WLp1Ahi37xfvJTe3jD1HkLke9uZJ5VRoKtZTcmr0JUMD6M7sF6UI2b0sm5XpgZLd7iqCkg+FEdAlBUnefy/WL", -825827604);

   private HookTable() {
   }

   static List<Hook> hooks(Names var0) {
      ArrayList var1 = new ArrayList();
      var1.add(
         Hook.at(
            S.d("J0BIP0XwmXffbclUKpSQUwtpADrJmoD4cCdVe1hLgh1d3n97OJu5WeS6uemVux5TUuKA7XMRbEbyZpon", -877228617),
            S.d("WjmXD50/f1W4th+wp5GTKnq3", 592158051),
            S.d("SjjjXIzq", -312609985),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("goBchWWxASJYkg==", 2117278162)
         )
      );
      var1.add(
         Hook.at(
            S.d("P/LiWUeyOWEzS/IhyvoUlbyua5DuVbNpgUHUstmPMUhMX4dX/0g40WxmhxLnkODcyKiqbhXUPgCNpzlP", 1873650021),
            S.d("QkC4dQqfFO6c3ynsRiQ=", 1667849712),
            S.d("DfQ49GVm", 647855464),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("blDXLSZesA7YEfSyvYkadDv40C9hEnxrc8lWmnFo", 1603793088)
         )
      );
      var1.add(
         Hook.at(
            S.d("5leDAxjDOVwnhTBSnrbGh6tFEa+P1LS5VmkvDmafWhnBZQBw8vnOTOgOdFtTCodDa26m30A1Q+TcBXNE", 1263377048),
            S.d("Jib8ZqUvo56j7z3YrBc=", 815677091),
            S.d("8jyuSQej", 1954369568),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("/Z2SntrQT4yhrY5yI4pXCCQnnXPkieMcw4I=", -693241627)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("mRBOFuoVloadAomncYSH/8hlRBKMqji8xbd9KcIJ6RRvtIc0i5jrVskJFV5ruCowUel7nrtFE12zg+tt", 1690871307),
            S.d("wuQzpqDAuOUVXyz0P3k=", 507891480),
            S.d("4cUj00EO", 663261930),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("hk4JzmtF+YVtFXlC3Inaae2PUMx+TklwQBgrP/KQ+T0MHKarPD4WsYl7rtvZBMLn6L3C6JzGWaNK3c/W", 1816188375),
            S.d("BWcMACAp71uVP+LZSOSlf7FayqHc/J3+5EbD6y+hd/42JdKN", -964650859),
            S.d("CS8hoA7K", -242779418),
            S.d("u49D2v6jB4TE9GtfhBHc0w==", -1067481654)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("NBq8841vVwgMeP3iRCcC1Ei6xADHOezv6z2qX9pxuXuVKpv/bYzn9Kk0biCzzNwBQjEWCAHiXJ1l9uUw", 1156115672),
            S.d("8gX74iqWrlQI9YUy8vY=", -1356117055),
            S.d("4MWzOi4y", 2087644311),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("5rM79SLK8mcWzkdd3PkMOoFKpLWwpFf7wKfE3Me9MG0frK9WYkRJq4lnaE3ygnIPcOEzFvK3V+Ox33bJ", -507559436),
            S.d("fu0X+8mse3WiVqaG1GnUL1o7CmJ8D6oT", -479581825),
            S.d("xRX0jf7y", -133714019),
            S.d("FHT0JbWd7+95woawju84fg==", 402201844)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("lL3EHyn782TW3WmYsSMUBHZw3sQDHd5FDiKGRGEtG//6P7PfjJqsvefYO6rzNKtph9U2+jUJyi5iOVK4", 242766277),
            S.d("anx/FUJ2OlJCbU/0FUJCMj4wbUW5ZQ==", 1143466135),
            S.d("aa8jy9jf", 745645522),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("R8+Df3xCBaHxTR6B6EKddspWsYQoIMEpo98fCRuYgLLOnPvLdzU4mt0aRV5rvr3zQBjHRCZFX8OxP9dxnENo35QUyZAItZQQM9Z4Gbh6f8wxdkTv/o2j9A==", -749956475),
            S.d("nU0yyAhBhUlwfawzBweRQpOXokMl7wKAbej+rZcsU6vrxHoZ0ky/Gbch", 1394758646),
            S.d("et9ldz+HVoKZ7A==", 254946630),
            S.d("Zi9Zt3AAKvBTvH/Jo2bFkSy9E8GXlfiarYOtpoGK", -328205835)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("qovNdYnQ/TsrPn3luabypF5SXCaLvvbyqIQIXXioO8B3DvRCxGrsuFHaM1kymJR4DQhcS/viUuNomSWL", -1128819369),
            S.d("ZFAYfUCMbV3iWneqOhcNAk5H1owgyQ==", 1837768206),
            S.d("LFj3uQfo", -1341225871),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("PRxnKzylOvOnE0O17lVkhq7Z3uvCoVDsQJMOOO9mYj4HgB8CkGWFROgNv1IQaXywcaPPW1jp588O4JM87UpLeV5hbONVQAJ/RoHObjWge1mGw33OhMUbTw==", -507966693),
            S.d("NSBBiC+fH1LIohE0JM6v5QN8M5+lbogjCfhflTVmlZFb451+bLDPv+iO", 293034751),
            S.d("YHXm29qVtnMuog==", 565907992),
            S.d("mACyE1DCcOctQY59HKjs7I+uUNIq/ys1sVE=", 128006751)
         )
      );
      var1.add(
         Hook.at(
               S.d("e6EA1nkQJln2zB/LGjGk6uyXBxTWl22Pd7GoTzMZEGkw0s6i4KWrI/+hu5vmxGhXMtDAQXtoLTeq9aEcRGNlHu8QGOI6aCyNKP8PZST4/0urfuLqkYIdHg==", -1319109966),
               S.d("0hZRa/f4OLJOIY0NL3KEA+S4ev276CamHSX6RMjoxOG34drxZqwCWCEq", -1074303265),
               S.d("IKHlDbGtzGr+uA==", -1118069866),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("ZESXweiYyPIH6uxuULO6ZfPJoJE5csnWFd0xPL9n4MRLjcqVp4V8WZsj", 1002555036)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("ySPfTlsiyCjlLPydfHkggOYiwP7vzCqT7qSetYm5Fg9RpvwGIxmbMNC84+fPm6O3HjysVnFDtg/akuHaqCG8mTlFP961pIHTVtuKJlD6c6gP171fZQFCBA==", -450530162),
               S.d("T+KVa01TD12tgIu7yHiyiCzglMXz2gtUOHihizrzCrNNofz5/ceXyZrC", 493410983),
               S.d("YFfBfhBzhxAHvA==", 153094069),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("LUrSV7FOsQWsE2jQ5vZfh7ccLxa9rCUHsywy3sORvevNIszRKnw=", 458199583)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.aroundOptional(
            S.d("AfM+hrGy4llZGtrG243Br6uSLSS2ZvOn8msr8kGjTjcwowdOJwYSPzAFjSxfOADAsWPkAinj/nSP1vZABOZHwkGWliq2Wo7Hkxh3uKiMRJVAftFqJoE1qw==", 327443522),
            S.d("EJqbr6doylxHp4/ri/twIETYw5K9M08XU/la6Eks", 1602540318),
            S.d("yfgr1phUILHXt3Il", 1150692545),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("Uvd/5SlDsW+NKRgrAoSA03zMFiB11PLtBwbAfQuwxViESiGNv98PzyomhzbCu1exo44vY8e3owlxWmmNj1ZGdTZ33vXho6E4vUVnpkiuLPJmZdfTmj0WBg==", 1128954798),
            S.d("aN7dZGRmLOrSyUOfDtAIE5v8+z4=", 1984179121),
            S.d("6zO7SOwLpRNS4w==", -1102648030),
            S.d("CSx1WpX5EbuxttWEjkliST5PTQa5K9w0TQI01/mC", 633312474)
         )
      );
      var1.add(
         Hook.aroundOptional(
               S.d("RBp957D9AuIHMdpSEFlq9AVALyRo8VktNHjsasTnuBrvnWtPFWuy73ualZkIsEUrp5PfMARSxiMvPt0icOblBur6TWs/r83SPFZ1+vA6PtGkCnW4SRYwow==", -339427711),
               S.d("+4ioxdcZDcKHmFVhOFrnupSCRc+cpgL/lO9sbWRW", 1507798756),
               S.d("D1tZNpB/1TuUhc5t", -1012457747),
               Hook.Kind.BEFORE_INVOKE,
               NONE,
               S.d("5vzXlYjfr3VUGJL+oHZ9cr7JBoR76LF3idhR0FtIZ+H4xMHVPGOQlGXHx96bvcfkDVkhfKF7ABFKR/wPvao=", 186064872),
               S.d("1dLDhaS2NRFOx/Ao/d3TLfleNePxDE+PkTblGCrJ", 683286309),
               S.d("yqxb12etdjf8iAh1R6xTClP23xhN/wEZG5mkSrviQBk89WGoAd/KS+Ft", 631621916),
               S.d("9LwRrgYJA2aV3Zm612x5Jm0BAo27H2eHiVC0BSTQughpp/MVWwcY7Q==", 1897664921)
            )
            .withLdc(S.d("1dSCC4aKJQw=", -1493544756))
      );
      var1.add(
         Hook.at(
               S.d("KXmGZbEd+jgoPMk+LVyYeU+BCvlIJltHLb/DwUY5MCSp/R3nPOqe1gW3ck8IYDieHYb9e56YJqWa14D1icCX8wICwiT0ygTh/LewAF4XIlLr3BNt28rnBg==", -986545501),
               S.d("e3Xs9sfuovZHNNIh7VBU6fLJ6wl2MpXesbdbzdoE", 1249050411),
               S.d("cru46lV3dHw8Iwlv", 2016577253),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("Cf3gyJMqfQzCP0gfwmMJ8wm6hhLOdlWFc84VWD/htQKh72mqC757Fg==", -432162345)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("p2UOF+TNlNhhbeVhuWGUiBAtklNZ+IpxCBiAV01jfKKQU2ZMsodE1LWokwT4Z7Y3hAvcbmjI5hqNtf7/pIVZCb4BSB6HFZY95FHsfOToIWSroro6a6TtLw==", 1557418977),
               S.d("F2RfmijnQEEC2SUM/D9J25Aj8O1hQOD7R3gj/LPy", -582384897),
               S.d("OSQnA+Xe1fEa7JSZ", -988883143),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("VGha+uQUO3Mm4zJUjbHrAPyjjwVklwzPG0flO2bNupY7pG5kVwiosY3M", -466142081)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("e7U6DjVGlkxUSGmagUr8S01wLHIFiK364Hs6+Mcfaf/+ropP9+yY1ASkJQYDSz2BVur2xT15h40+aye0w+iEFAkW5C1ScPWjEaFmv6T60TSp2VCw", 1265457991),
               S.d("XQ2WJxZcnLfjEGFVCvfImOAjQsW26rGzTvZopniDhlTuxj8q", -1987781505),
               S.d(
                  "TzjpcMNcn7QbnG2usnFtriwvGYfs8Bk2LTTvzB4PEnOuGkxi0WQzOtYzp033HKVhgahKR1FEqR5/wQWAAcBCLm+Dobfwz/iEnf1kbHRE+D1S/Gmd3V4Gdt8RkBUw9f0n",
                  1132055527
               ),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("eAUDgibmsSSrpGCBU7ogNN0PaG9Dl6GNLyI2i2VefFGuHUueE1jh7A==", -1946152881)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("7KG8KRTpsXwf0wcHsYqGm32FfMPOXfeejnuZuoCHkVamHXLzuda2awJbeS2i5bs4G3dI8m5QH6heGYvm30HpdBNwC9WGR23NvcJfqnc+riH6cGUa+DiGSQ==", -1455493979),
               S.d("RE++SRi0rozFpLCY87iOn03YBM8=", 1957940121),
               S.d("cRGR8C5KjThDEA==", -647341645),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("80IVWUADUWErexjsqU3Ko6QoTTaXy0GJlfdOW9HzxJhFUdR6zh8=", 1817953567)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("+8XSUWThf3SdidK2o/etEUosKJMdVgVLYYNOPmagNddyTgv8EOWQfY6+IHP90Ue6ZqCX9bnw/JR8ZWGci4SlNZ40WhdRd9wxLCoggDWWxKiVfKs3", 809799507),
               S.d("XgO1RHo1hTI9f9F+OCI3f3QRpkhwr21bapKz/Q==", -1846659173),
               S.d(
                  "HO7VbBoFgDw12XF+rBDjZM0vDsSCaz4b7HLKbaTjaTYPedB+ZFy9gIYboK+CC+P3a9TvHw6P+7hKWG2U75Kot9O/5wSsmv9COJDfnV3U1l9HVt5RsJyJ207GrjBiu1Fnb2Peh4Ulp8UeHy5CvRqkkxqhrWNsBpCefvMbof8BEpUXUUlv3On7Y/I2gCDGdRbmYyjCiGdzzWM8mlzPrbDeEw==",
                  -1861091435
               ),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("RFlav48OTzinaLTXeOhi05X6FPs3VG/Y2NIeYbTvNBVZngfaXIoOsFRRCEBvNw==", 282113157)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("juQs8xsNJgVb965Qzsv6evjzgJJK93dzRGdITA+QvDQy/HouUYhc1Ccgu67rZ2QNgWmx08b3EOyE2yD+", 1350206617),
            S.d("94KUAjiCKkmbh1l5nAvg+TDn", 1019887554),
            S.d(
               "dOgAFDjcZPccCa1HvuA/DLvPP7yjoOnF5fY6BpGNksGw/HqPYs36/8tvl5KPXi0VdYLGoqsiIHw7eEgtMLyqTur5XzKSWOr/mQL5i1EZVrRNnLJjOuh6jOqq69HvS2KQ/inagqLSMuN6IU2xUTahHKbNodfea+9o5GPwr5ZjqWOKyhqFxbQ=",
               1619643836
            ),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("2evsTCWzm0joOE6vBgBAHi6m", 1783731851)
         )
      );
      var1.add(
         Hook.at(
            S.d("b0ySgPwX8mXKsPnQPw/vjyxI9FGtlwwGDcVdIFXco+/zUSRuEEZGMphS3Nu1WtsW6GfZ+KEjJaEf/xTnwoslOjVMpm2NN/vdLY6pRx+wNRM=", 1234948177),
            S.d("KKpDBWHa0d936QnTTge03w==", 439959824),
            S.d("OpD3F+uP", -1298507562),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("OFS7MC7XTdtTO1XcBSDKtbE7VwMcu3NWmvdVEwCi", -341889631)
         )
      );
      var1.add(
         Hook.at(
            S.d("UkfJN47yF6ocC30hPZ7HpJOcMcbzJOzKEJ5Xj3RQRmIvCAXPoSOU0SaFvwi+geBpnVfogfQEbLeL8sm+11lLHlSEfSzHndQebn+FqL/a5b8=", 505784267),
            S.d("/o9eL8hAIbzDx376KFIDwg==", -1731271326),
            S.d("+d6OrJA1", 452533646),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("kkW/ORZlJqLvhmnTCmjfYaSBGfrPep0ade0=", -1534837291)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("jvo8rH66CVfy22rrCFt3GFjzErDGtRcrRo6B82e4jMRKjJ8FCvghEBoUB/2Cj5v9XCS/Ia07ykvGnZzBiqz0zkJQ2nWDoXhDP8ZvZ5/KxOkQnxfx", 132672240),
            S.d("MvAb03l95QhpIZeTyE5IWxm/FRA0p5tPQ7Ve6qtn", -1216245823),
            S.d("U29dX1EyS4cA7/SD4XpO0yuo3RRaLyDvzJPMbZBWmJ7sq+vok1yyQdma", -1929766826),
            ARG1,
            S.d("OeScHYIqGaNCuj4UdYU=", -92454079)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("uRePRLC4Zw/dAAzSqCrcQNb9m8ZGTK2OnIi/9W7gbpyz4LfTGg2x+Ng+aBv1LaO0SPzlLPRzj2IolIEOb7stiFoMfXgWRzIkYS0CL9X0ns4EujsnR4Mf4Q==", -1874031703),
            S.d("UCCPSSLlF8OHM2ILUom3CpcCZ5ZmViMR50DGnyIOtaDsmSZBNzQ9/LFt", 1259649527),
            S.d("G1hz3h1HcjIC+g==", 375166310),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("04lBaKwkFW/LtqhXeF4Ztk30JwzaazG0S3D8vLJyKXb2ZiPkHS6EgnejGm83/kci0adx7IwiZ5bLIJpRxPIl1J3K4FoIVU69np+Lo8piKoGszmek", 1887476675),
            S.d("aOKropnfCAdd6tZyZv+Ztu5ampM=", -784511),
            S.d("XOMaWmu4u3p0+ov29ijU1xhAXTJzj8Il+TNnZKrUK6iqc5IBAbyt+ig5+a7IlA/r9ABgDdjK95r9Yx/CBXnaKpLPXC5n9vECccye9zb4oYI9/XNy", -195881115),
            S.d("1+Ng8V4VhbTFlF7X/Q788g3bQwecLA==", -456753917)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("rwlHSEOrVuK+7GmLug44xX7Er9u1oF3YNQ8Rl/ho8An2lttIDXBBQhoCZ19w6ZpzC1tx/N4FCx4n4EvIWykkjRnRtZ2VWF+N7NYVkjUgIY2N9opA3YvIMg==", 162732019),
            S.d("8SEuA7NYZGWrjLUEjBwlMtyqvMpBE+NCOqGbV326uDzdbBAtMKnJkP+e", -658024568),
            S.d("t666AYJFKZtlCA==", -1790471916),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("J5Ob2BRHi5mMqkmP5o/zFoZ4kSEA8vo/gLILyvRLrBlHdHm79cPs6eVSwZOG8MnIeWsV2DwgBzIIttdkJep4XRSpyzE=", 468819972),
            S.d("Z61B++Uzw5CkriFC+5vVbSeG5Lk=", 790636369),
            S.d("hdTTRrs2p+MYyBKx", -184092038),
            S.d("Mdh7Q8GHk66XYgj89nnEzOfPGD8VOw==", -553554167)
         )
      );
      var1.add(
         Hook.at(
            S.d("Az6y2nypnDKfwB0zDblPUiiYg36SR1G8Gm7ZqlTqyHan1DwYXqqk2+F0/Biqdt7jDCr6OkErVTTtgRYu3UkHwtD7y+4=", 1623378065),
            S.d("DNaZoEOdxJr85lrjDm1w/K5pt8m4J4BZ3VqZKLV5wvs6ig==", 239866814),
            S.d("cYtRxJa0O84=", -1813447391),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("GXMmKuzWynrmjNLkOIDUlYWFPXtasGsc", -1386134820)
         )
      );
      var1.add(
         Hook.at(
            S.d("5lWjP4vSWbirAY1P7TGz8zgfNwlUv9Bdrzqvs38A6cDJzI2JNoTTlFo4I4spRVVEMOZEGenessPK3KZ9mlEfu3q/fTc=", -1564830930),
            S.d("ObuylIyHco3ynaynNrt/r6+6aArzOrS7+9KTIK3/o9NpAQ==", 1223295021),
            S.d("T2OVGmSb7Bc=", -1831066377),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("Dfs1dTrjCLqxZZGRzUM=", 1211197323)
         )
      );
      var1.add(
         Hook.at(
               S.d("FouP2KKkjk7OItVxorOmFbG63BTuWt50L5jPoJufAdAHdYIMTZRavEylA/Wd2quTTLxmRzDUANfGk2+Dy8mBoMrw9TW1tI0zVOWVI8Wm9nQ=", -2052303881),
               S.d("JSAyWlgvCRaEAIVRqHRjVtNOuQHroVOqZZuMqgB0cX5/fQ==", -1670996326),
               S.d("tZ99gGnrBhY=", -1207918322),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("DFYhSYnvYrAGQ1nX4SmoG7nBd7gphnNM", 1369844363)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("Ih6Dm0CaFlO0MmzteqsOIjm0RKaKViUB8DfB6J6WByThgXbCYVlqvtHNFVbN+3cIRRdKvQeWXfG0IModQ4xEgYnmsI59kC7/ukUa96CEewA=", 1235717165),
               S.d("09fHM9dGw73KSBCeBzW/LakIbRtELb56yZmIi8nNADVv1A==", 764662074),
               S.d("1nyO4RnqM7M=", -788503244),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("Vlb/crYchDGyyfsYY1A=", -2020675040)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("7IUofkwv9K+JSzRqe8p9Hm5bBKrjf3uQKBjUU28fk1sXRmjMvAca1KpDOgkoQOimsKM=", 1657058288),
            S.d("p5Li4U/A29g/2Nn7iDYkom02EzTuNHqjzqd20YTh9v6azucK", 550546163),
            S.d("uQR++6e1MAoYIoUxVLnTVjVNIWhsEjLzCSXFWxFFN+LeNHYCVkqzA+OA6gK4bEXh4I4Qd4aTaD52c2JWZUO48w==", 1869583185),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("xxClpXAn5eZ1DTFepz+wOaZgf84=", 2000876782)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("FFcPS7Gg1lQCLx1gpQYSK7wtipjVTFRKjFrX7UG/HC6JiwIZhe+rq1LbDljPLe74eKm6I8d+tqVONm6H", 1447976013),
            S.d("G7HFCWmuT22pokE28eyMIENOtO0=", -1932754162),
            S.d("wjBaAvih", -880830700),
            NONE,
            S.d("eTOgtA+qM9JJ4z+2ULKfLhtWdaU=", -1578543410)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("y889URNHdNz9FrFsAN4GJ4S7hFVCXEU8gzRZd1IQTEkAJBihKLCm6uLeMCkPdnuzgsuTUY2HuRUbxhva", 1657531771),
            S.d("+Bpmp/lYQqVoBn6dS1P+5uhaxUnkZ481HeBwNOVQ", 213585962),
            S.d("lzJJTzIH", 1163253710),
            NONE,
            S.d("wX3aA+nTY/7jJOL644fWcQNZxy1XFdPW8zhAwFmD", 677756645)
         )
      );
      var1.add(
         Hook.at(
            S.d("5A8r6RBH2K/LCS4NLEx6yGCvL8Xpu0qbCX995ZyVI9dzPwyJ/ZLTZeBto9tCGM8oqVth9XepRipUEcXg", -184318622),
            S.d("aWM4xxkfBZX/il3mq9z+LNHpLiVwuUx3C0bK+vpM", -642072973),
            S.d("cosSkDxh", -1224661859),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("OhHTF4iLHBaeCNMspwsgNBpOAFCCp9qyCVIQ6wV6", 422558451)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("lLa0J/hvrSztV+WQIaLvPeipODMRbT/r0uZBX6sv7LUzxULh+AgFqhV5hp6TiSMQFZM0F1sIObtwjP3E", -1185105316),
            S.d("L2E4opXG8QqFfQDfritjk02EoTozzzb+PeHEb1T6oY8RYcK63RvAVFW5L5uqDgtczb1yug==", 1905112340),
            S.d("2EfFGfjuadM=", 1259814605),
            NONE,
            S.d("5obe2msI3fdAHW++PVL/xvZSrBM=", -1477671960)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Nye4+z+UGkyormnU2kX+uAWTh+UaCGQnamYxwdVFjIfVV+WhcFlF0ia6u8mTdvjtLaCOXJfJ6JfVxdAm", -10074562),
            S.d("FJ5OZkxXf8eKAOlyPEw=", 769212137),
            S.d("ANP1HxTp", 2025203322),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("ZRclwxsvuSxJtN8X8Jub1UKGywwktEdIAcF+bGQSFYRR0OJUtYUdgvrjckhyDIKpwhF2mV0dtCoXImeRB2BgY+E9z/CTvZsgx3k3sdKxX6Sa8UBtvtOj1g==", -2079852612),
            S.d("kluafMgcASR+7gdYd/rOnZMeIKHKTZqS", 819781017),
            S.d("QTFhQyJglbs=", -2111403399),
            S.d("RvGkUjmUCNt3bHjbbghcJjf6iKhB5Qr0M/J0gw==", -1556411015)
         )
      );
      var1.add(
         Hook.at(
            S.d("9ezRjbIBQnbP6tpnogt3M1b0bjjauHgvB93mayws+0+s1lILTNNaZhmYdC/cAcQiD4aMcdGtpehVhrobycBzud0U8Cb52dWxhMfnow8o9PUC5T1n9C56NQ==", -637346689),
            S.d("VSnnmENJnUxSgQUok431RSg3BvEnDKbX", -558778564),
            S.d("UdS3LCTAMoY=", -887425757),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("o1frFeOe+pm5MisRFG6uvP8D2A83gEdKAEAeL2K/", 1421546616)
         )
      );
      var1.add(
         Hook.at(
            S.d("SeAmrwapGch0I0ijukW+h4qV8LIV4LXRuKeJ51sBp66bk/o9qJKPBIwE9HshAXNyTVuxVgacJ67ZeZOKs0Dl6v8XX5VI0XMganBblVYtCGanTWa+6uTTZg==", 1207550127),
            S.d("TqgSfLBYaHA4nNEolK5xAEjNTHEJsFFQ", -1317828611),
            S.d("df2fuKTsEoI=", 235754902),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("jAAmWnl+eKAH59QpE4Gv837J4leCsSCiOHmvu02lw8M=", 745027171)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("kVKXM1cgDoQrMbWAgK/zazheMSdKTlno1CZE+1z06N7HdO3z5GES5cBhzU1/YG1b0KWzzPvU+gTNe3M0", -1035399991),
            S.d("S1Rla3q5X60tNsy9BMs=", -1218120008),
            S.d("RSmlB/Ah", -796853882),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("Ji313j3PbJwEXxgX8VVISMxnKG2b5vnpIWyxrKOUHvRkyzVvIN6hSFoiq8begBXK3ZOidG3vuQTJbo+J", 399443465),
            S.d("ncftkSZzutGp5Rds7TcTA9qQoBmGjBQiUgmAYNoNiJvaNg7PBhlMe0gi1E465XrS/+kAkw==", 1986533922),
            S.d("oYAtFWNSqaE=", -1246245736),
            S.d("uYt7lagyjbMw/VbpYEq1s6A1j/FQ0YZJ1vmGaw3jBStToccLq6jioXzpIQ/wVECi", 1382435483)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("KcNxq348hPO2pCVswh4ulMcuKpZiJl4ZJHkH+Alp2HTceMO/X6psHZWLO9U/WzjSgoAugd0gkoqezmJC", -578805249),
            S.d("EPAQ7UwEYm//2NkLT/o=", -1587649802),
            S.d("eCITrOG9", 1813276052),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("kXgToxbi8vYX5lX4OlKvixJKEael4+k2qRfM9ijh5x54FxeAnyPMHt8oG8EMN84rMD4TYVNKIC46MNML", 797724333),
            S.d("G4KsIjwx1IrMonaZnb72mwtqY58sGrFDurOI2bKAsLmIqBu+6sYw+W7HKvYGAy1C5TqBLA==", 461537988),
            S.d("hDcW1m9K5M4=", -640475199),
            S.d("68obPiMh67hGZWSUCH3asbehSpPBGkV5KRaBCxB3bp+D6Z/50ZIl3kbXfxX1ZA==", 101262652)
         )
      );
      var1.add(
         Hook.around(
               S.d("ty5On3Ng+0ACQJR5LseYKX7aavZVXJoxgmqLzEtyy/VdnDtSh1nMwlaVJXWVzJN2acYWdBaH+/qrvY3e", 1806530350),
               S.d("c4F2ahWM6g6hStCwyqGvYGMvJE1HyZzk", -1038481627),
               S.d("+PKVwuKu", -588716595),
               Hook.Kind.BEFORE_INVOKE,
               THIS,
               S.d("uMEOdCxAgWLnX8k0LsGWFCZQwW0jtdu4TCFGMlL58MSHfET5PwR08UckJQDGZVVZIrn458gIiCpEMxeu", 762704821),
               S.d("G4JFb1cxyZZ743Y7QYinzPhnYJi4gltGoBz59ruEJkNN5eYcWkCMPzsNTqTDTsZJSRcGgA==", -1808436249),
               S.d("Hsq/OiaH9vk=", -2042633502),
               S.d("Vv1SttlvHmmJSY4je+iGQL/k+VLqaoYxO+dHNtA7k3gPaDa3+C2KSLnK2cOUIAxN", -1239672052)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.around(
               S.d("180n/Zzj0ab8YvCJbR6fuTteL5hhgV8LA1z9QhuxIkPBXRBQ6Zv4JqdPZRe5S8U7tY60cRTnJ37yLPeu", 2143553282),
               S.d("WFPodQ5MnHglQpQ2fbG0XoSHwml8Rh4Z", 1250229479),
               S.d("HfkBMGBR", 1826673554),
               Hook.Kind.AFTER_INVOKE,
               THIS,
               S.d("kMF8tqNSzS9iAn55QXctBx2gfEUzKej/54/9tCIuhPj/vmuj9Cvt6WRYgwlcKLuYghMDDwFNNokpug0R", 1718899495),
               S.d("WtiQqB7B5kOk1NWYuetPhcAYHfLuqHJZ72f4l2BQ9N3q9I0M0AXDnu9jfVvJKFQMWHn9qg==", 1039826052),
               S.d("zGC6Mx1NVu4=", -1135360073),
               S.d("v83wfaS/riDyYhJYoC2Pll0YqAjzC/cQysiJsmyriGLEKTdXX/msLYl6hhksQg==", 852443075)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("TAyqJyUI9uQsafx0kC//MozQt/IpOVZ7pLmwHcAECY1HiWGkT2JQzThOVbqe46VM3EAhYpoTRvGlpa93BHUQgtai7bk/Y0HQpw4QmFk+QOQYqQ7S", -1681528362),
            S.d("5Av0//AhNa+Yjzv/kSdG5A==", 1640269507),
            S.d("39mEZYct", 1293949906),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("WtYu6Oc8d3SbGRLCvXADakN67GYpEugPLOv9ZDvZRkTCnA==", 597009509)
         )
      );
      var1.add(
         Hook.at(
            S.d("We2WzWcJsjPYOwxgBuM6VTCNv/LGbrRYGrzOIOhA8H7+sMuzQmbwkXatjKjzweXy8FXmxuv5sJwRE+nOUUMXp0uPXopZn97ASdkLUeCo8QblqvtQ", -960336270),
            S.d("2xaCFbzV8nLmAeadrodVEfvJRfDp/DqaSYr5d2ofrZKz9/yoEflpM+Ww13ZBSg==", 1199977326),
            S.d("dpTSwgvG", -1365329325),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("++xuYPf7K/I5Trs/j8EoDU6mAbtAooRHoIfcBsne49YpUOjihB+vycmTKMLGoA==", -1120406425)
         )
      );
      var1.add(
         Hook.at(
               S.d("CTuNycbJn45QYC0/ZtodAU1sUhH5GcCL8ss8ArQQWB0QI4feeco6FLbz0zEu6tBhYSmJ0g3eyfzN4u5D44rFWc2evbZrxct5g6dfglT7EgCB0n4B", -211045177),
               S.d("ZHNXRCihDnrpEX0JaLvdXUS4HtK5tFLCxSyz5Y1jxKUnwUJ0LxLqGvu0", -1813443168),
               S.d("2VGq4eQR", -2045440784),
               Hook.Kind.VOID_HEAD,
               THIS,
               S.d("RrkhiCDpvVtM0Lr7HDqhlz+c9YedWaOLrSbWVvQWhb8FykiGXAb9aQ==", -21442910)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.at(
               S.d("3hVZTWUBA0ecD99OiiYhiYovhIvG3JtazYUyMbGx4CV9KPK8KXI5cdQsmyybIDvKkww8HOXtMK67SVKaaDRkLxxUKvzdYxgYs2qG8Gmhg1XfVmL0", 1281793838),
               S.d("PwT5x3sradtTEe2SgGFBbGHXiGH3VxxOVg1Vi+hWUBFW2taR/n6Yvd0E", 572137572),
               S.d("sDPYU8AT", 1555222566),
               Hook.Kind.VOID_RETURN,
               THIS,
               S.d("xiHOvJFJfbzlhL1+X6o/B2Bc79mOIJpiRZgpNj6ZuiUJJU7W", 1294052854)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("d+tICVzDaaUQAFCcj7A07ZLwMlFK8WPv0+FKdD5YGsIa9VNgxhigNgI/Ptt9yOonvTEo69N3AhYkCRQLXeBxVNjcTgFiVSlnFmLvPaBMibaovn9q", -1813514789),
               S.d("8klsbuuduqY/MEIIzx8WHdA2bywl38PxwcmmYVFcrOaNDw5spK8OVwut", -1551426181),
               S.d("ch8N8P3w", 1218423990),
               S.d("vvYgPncl2NE1TF0XPrbnLf5clg8Fr8rZZfrvdASMtiIiXb096lAG/nYruPX9bkrVER1+M13mmpyQvNYG+WD5PisbxGnKtzw3gMI4rqrhXNHsjzF7", -1256491086),
               S.d("2Xz6gt/9dFX84x0pQlJOz+uMWhILZw==", 499572595),
               S.d("zms=", 847293532),
               S.d("Ynp2HqD5j1HmqJ01r4q8kg==", 2126804047)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("eCZ+SRMbfiHYLQRdRDSL0o6RrOLtTzPmW2RWG3vzq1imYe2YJXuya/uhAy8VAI3c/TGDQ/RCDyAecMLKQeDG1BV/kyA6tyUIJ6eK4WCZEGudWVks", -669578183),
               S.d("40H0f11AHV00PP/6uxJgkA/em0mhdZkNicv+hXSsW5861cxm+BRnFn5s", -890908958),
               S.d("9HzPWXDL", -1157356165),
               S.d("mepaMIxMnQx/HkY5RwF9BdfvG14c92IcTld4WdwEiub464EVKNRws40ERC4zFRwTWgsfaQrFxAu/a2d9OA2U0T70V7/ngLOJxMLNgMtJfBP1ddIu", -912329332),
               S.d("soSV1PZ5IUInnFAidLb4ruL77FOfa0GOWKc=", -774128159),
               S.d("Exk=", 400292458),
               S.d("NTDdOT1MHcKSvHjdkBYm0qhoyZg=", -1739637298)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("mEHy31Xs8p+gOWwEjf5SaCpockA5GQ4vp8QtCmSlDgEAPFEF3G0oCJpdVXTKW6Azzh4udPbP", -487941344),
            S.d("G7oSMqjbdhRy19dmkpQbBbLt68U=", -1068772834),
            S.d("Umpi8c2sPtXRKuIM", -1126780930),
            S.d("I3rOyguIYXUwA3/7iB6A+OHhn2l/XPmU6N9FzXdpvLQM9wl0oIVqGJoemEns5hL2BEKKWcV1", -1358666100),
            S.d("HWhX3bX4RdUDGE1ZcDok2H7M7XZAqg==", -2083042737),
            S.d("gn4=", -1584566049),
            S.d("u6cAwIUARjCxJOW8ttrJJbgkMOiKMp6XXjw=", 1951079120)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("Hkdk3n9iPSaLLENBiB5j0Eo7nmG9uVfCapt6NEEWszjjmta9x71y9pCdfJUOELsC2ZNJBMsd+SHu4mv1vn5nvI96EHwOe7z41VE=", 986637623),
            S.d("UN5rch1Pfog=", -47500129),
            S.d("ZnsATWft", -423057865),
            S.d("8u7S0IN108a3e1f6JG6zcVrcKdo2EZIa8t07nf+Y5dL7R97RrYm2WcR/l+mgIpusyvGVSFuRbtUmRXEVJ/6ItL7HO6UkZ00eV0s=", -427405785),
            S.d("a1HxLlV3FAm5EojGdJYhKUQc10I5RQ==", 1474422749),
            S.d("hb8=", -1790734129),
            S.d("eGyfb98jXsnafRbK5cU=", 965827136)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Ei9+guJxdAsfpnvcAD3o5C9ukLal9+XETOTATfi8jvf7d+B8FieBQCoTFcyy/Z82JaCrwkdEwLk+l1q3gTJs/aYicZu/IGjAJm8=", 716351862),
            S.d("bvzkLXTUXKkAdof9FLRmPKUCB+fc43OSFORdzQ==", 1688082842),
            S.d("fDwwUpWq", 1085501192),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("K5ng4OFLW7yaOEHP/PWi3fHikJ7AeebP8ZXONZLUMKJOV+QOEKab85IgVJE8+KfU08n8nDa56m8i/fdMomfzqLr7jMRls82uIuE=", -2111937733),
            S.d("ccl+lae1rx0=", -674829910),
            S.d("N/n+56nX", -765625504),
            S.d("iE0IEt/NO4TcGgOVy6+HsI9dzc4=", 2055150674)
         )
      );
      var1.add(
         Hook.at(
            S.d("kMHNrdjLUFnf95+TL5EGTwfwrd+SGluAVi3he5yCakLTsaP0AoWaajS3enD/8M8b+XXox6WJQ1gtyPfTA/8qzfUPff5HM9oPyS8=", -1696786948),
            S.d("DQ1c2+IOdhI=", -498828349),
            S.d("gd5+bn9q", 102597882),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("tnV284Jn8B66PY2usTydqgPasstwLfdax7HWKh+P1ho=", -1377449656)
         )
      );
      var1.add(
         Hook.at(
            S.d("aSobuPwK99rzRQpSXOTpIIW/2Z9hvTPX7WQTMaVnwYtUdgLlFcXqevl/EiCOag0rkAPOWwJIXtzKSoNAQevYojbDCfCPE6VAuis=", 1292040324),
            S.d("ob6jFUIluTgXxbmf5kqIA2E+2DftXjpwtiwUSgVDQwUSXp3nZyib9R1q", -202382170),
            S.d("jNr/Xrkq/s1HIQ==", -289680819),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("Ls9WdK4Fw/ZlqbbBiQ//NArY+iX3sVc+eT4=", 1687316495)
         )
      );
      var1.add(
         Hook.at(
            S.d("X/N8ythmHfFOjFaTwqhfEKlhpoEAi4Fb6nbjjC495vSv7TP6GO8QGE03IRRBQrEm5DSF4qQRyWCZfsVvWEMGEelGMMwGWb4Hz9A=", 397769455),
            S.d("i2RBHnhWFB4qaomNd3SzN30VevM3bpBV6lSMEPtF4ikBI4aEYk5ZWHEU", 302469680),
            S.d("nNr2q3jxu5Fr2w==", -419831584),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("2iRdsGOYAiZRsTmo+Y8nNm6rL79FlzI6/JGrDg==", 203945348)
         )
      );
      var1.add(
         Hook.at(
            S.d("UzsRTk2XTtTjp4XhV4K6tqNqXDXihLDhPZrNtRZ9pQgl1i9YUxGw8nUS3AXTWBUwRQPeXiHcrkUVZQRGAJGvaiYslbXG2kp7OmtjLUyDmkZtF86/UaQ=", -361112944),
            S.d("5hK9Ee6ifdUtAua77+6TJUUNwTQ9dJ9ne6u/zZXNCSV6Hv0uTuPy7rpn", 573090190),
            S.d("0Uh+YvfQ", 163619231),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("Q+uJM14jtj7hM9v2qe09MeAWei6mx51xFO/ryI8X", -458448460)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "4eklJMsffIHkOssPPXxxdr+s6+5CkGAElV8pGXJ5h0LvfLdHL8M2N527HbvVxyaJOlJ0ntmyWl00AqwuHjROP8q4O+ab6B8XZkxVTut8zE+kxWGYOYDqJ/cO6mT1rxLUnD8=",
               -769813670
            ),
            S.d("g5E6zSZeVnnRCReJ+X3KW5NbymGiCPnzRt+j9w==", -1621514549),
            S.d("4hdA66YZfZPM5IA7QeHGHlc3f4r5Wm0QQ4LuM4TnhyQj/aaY8N8qfELfgCR4U3cJ9E9ZCsRDR9LrwVOW+qua6PNQ", 124052187),
            ARG1,
            S.d("ibaeypkawrthm50y58RIWZgXB3vV4AcFh3TN7Q==", 2040171408)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "3TI1p+jLoldF9Dbk218cD05REl3+18JQw8K4opfPgJXP9b1mPZVXZydQw8Gcm4DhnpxkUmSLtyf2RR+uXlk+s8kz0pmbb/yHChsPJhnwHIDQhRfSYfg6/ax11H6PeFMCo+M=",
               -1352006783
            ),
            S.d("YZADyOpbJCHxsETzGCLD0tH3TtLqIRK5N+NdIc9A6kA6OOL/TvBAjg==", -591797846),
            S.d(
               "QWilae18Rg2nUBKd0IlfAAItPnZKwDIOwR/IhvSYzesox6VlhLPRy0j1INhK4rHc5fwO7frlcXHkmvQjpbgeJNfbaOzVitu1kywmHjG3n1QNC7sFIIDRbyr0A7AMVcGG+/4HEX7KjFsLTkmfU5GkVgfQfa22rXQC5x97Yg==",
               -952510827
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("o2BOtnp7lsiblXVMgDRzDQ+RA8TwJ9yFBRtuhQRn", -795606047)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "chJqhkyU7JpnVX7Pa5il5hrFrSi0Wj42SsVx6gSSf5fqERHmwbkyI+P09HCRDF71cy/D9kQNCdwHjGW5Q56bUfLO6O84PTrenl/pE/f5zo+8hm0RAMTA9pTZ7id0NsyNnDI=",
               1593582944
            ),
            S.d("3wMwRFDTHR94IAuNo+NDTcFJ082L4aFJYiv+d6gr3DY0vQ==", -477115467),
            S.d(
               "sMW+ZLh3vklarZHt0B/M9Uj10Avqncry9j4LeKNrah4k6CM1kyhzHs7OmFIe7noe8odHsBbmMJMx6r9JRz5BNxJy4AOBgDp+BWU419hnnOdLPltgEHiHSKnI8gzSgzFtsGiH3JLBOt4jByL0H7J98HjVjwPc3A==",
               835664124
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("qgzSbiGEBxw2G8N0VgHctlRt", 1445235577)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "D/bbIYog+GbxWqO36V6JbodETp2Ic46BsxSJnLMCM3g6QC1b20LSdD6UbWpmN3Ovr9LNOCS8ojbBEJwpTo+bHyEcVbkvGE6cyvQ36PmdGVGqo7e1g0dWlcOkLdUBL38t9pg=",
               1539539869
            ),
            S.d("5SyqpfpOxurSSXyQU+vhnJRFe3UKJSHDfgePHPnwRiO3HI15f0lQymOV", -69272683),
            S.d(
               "+sRAAL2lpAq89EauqpWYDktRwVnYAN7VP2KJGRUofMSso1JnsLVsbjhOW5vAl5STIEkYhxVDUcHDvvjmdyUfBg1/T5GT+r/ePQ8ZEJTmUvWd9CjnrWLBxPbBRAY9LtkgHk2VJOxSzc+I6cPx0nqDj+Q7JU4ttCFGY9r4e4WE",
               -1441998029
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("h/Q/OpC+yk6G3FQuaU75+mfl", 299303083)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "YzLYTxjUgM+PuY8pZmm4kSZ51gaVJGdAIuM3HKg0mkYUMEepgxYAGJUe5gcCGGWw5wfWY5M6NxyRUKA5aS4PWv3Yv34OpFOTabFJwOFv84kmLRDOrjO/V+jG+6mWZjrJYUs=",
               1480182666
            ),
            S.d("9mKDToHgMpR4uzhz5UnIrFYhMJ7yg6hagdIPg0EId3Ukjwl77zstbLuVDXxN01OO", -2100864604),
            S.d(
               "zlrD9FazpKRYV6Ui7sQJCwoLhX4OskL79cimUqTzVlfEOtHOLJr6y04vRDDlL1yS9ocGjFdF4gFGJAXngfrOv3+eTEkC8NHGYqZQPSCmAnvG/uO8sQ2/iQDZuBQrLv3CplxkEELIMozsHaOGSiCUOUSLdpASTjBmQiYv+zXqLPQax9DF",
               1177917014
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("9FL+4SOnLgf4QMOmabyzJ0EnWQeHUDwt0/KjMA==", 310161404)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "8eSxRCpA8R/iofJpug/RTKwWUWrp96Xbr8h7bwvUJ3LtMwENxSPlM9f9gj1NKKVlIwPzP3HZhz4fZmk68rbuvErN2VzVechy50eTvB7mwF+5qw5mHRR1rSLhOQ2cOeob1qc=",
               -1349082674
            ),
            S.d("e4fRrWcHp9+oJMPwoOLWZIeNp/t9sp+vFzoSK9dCho6YRtKurs8=", -305004096),
            S.d(
               "K3TZ7lVVhT25kXgBESc/FxaMFiRJ4Z1Vg4V7I1alCupu9riazj7yXPKD0oPCCAvvTzm44vYqXNQD8tsOPCQ3CwgKyewaKO8Rl+HyPEFU6xOn3gvWX4avZ4QFcu7orQJAf9f9sZJEPTggYiLHojfBdBrmUOiMIFodWmA=",
               1375201982
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("ZCz6oT4z/INicaIH9YpnthDxVJBquLIbkmUAPg==", -1995949030)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "WvLpNjOfA4vP1PjPku/JL2gTASFF0vqQBEZisrHW8nfkydbUYQlq7/ex0rLpLwBunP2xoMeYY2MD2olQBly7rH3suZDL9A04eKlGPm/7QF8RhOh2DvtavBIbfOpAhYSdcrM=",
               -296116924
            ),
            S.d("tDl5/MCKI4D8keZpyA1cx9xEk8w3Y/Ro6bZvdaNkKnurdA==", -414585246),
            S.d(
               "Qc+RYcu2JVbtqP+nhG58ksxABbRcY6ktpXuGi0lkH8DcE6fK9SHCF3lI52n56rx+pmWcuaVbkT5bmtsABs2m+zcx6tOQO40WZk6WJYQoFoZ6+WpvSLUh9iwzdP1YC/FuDYoRWluGLQs5w63l07DSpV90AhXWNA==",
               408080260
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("Vplvr9CDrQ+E4XnYcOTNZApJrnNGMQ==", 387617036)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "+RiC2CRjjoXxjP+k0+MTzoCXEv369isq9xfSBvplouBUR6at6tZRM5e8Pk2uhhm/GGa4xN3IfUi8R+dq2VNjHhcnMYmpb7+8o+jMPjRQSm0SCsmM3765Em+731dvpPmYpks=",
               851348514
            ),
            S.d("pA6MCLiFyIkS78KPf0IDaJJ1fiyIh+KDjUo0Kj0ztxaqjXmbxW9rjtZlLVg=", -888422162),
            S.d(
               "ullLRzMZ6eVha9kwsP8luKL+lsYBg5lCxXBn3XiItUpfYwc1k3QmmHA8UDHjrn0ypLwrg39wY58WII71wgyDFS0KZdekUhioLpueWdnX9YfBTLuWpJVmeyu4w+7P+OIcH1j2NlMfIcOZzYWXTJ6imtkr6by04/8OultFntqY1+M=",
               997815876
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("JqAVm29BPFb9NivCjhyyxzADl80OLw==", 1301239466)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("ErOUy8vwJYhW+27IVdIin552Hv/J0RtPRlN3oFKQpQuX1CXVNvussV6aZUgYX2PcLMMvftJVGIclO9vVLcbClbHr0KbXkrqY", 1481533277),
            S.d("onHZhCQFpD0GD0xe8iIOJNXsGmoFRWak", -2045166773),
            S.d(
               "2cQoFi1JNAbUqVdIV9o4h1tSY+Cwra96/o20NDKLePOVrEOjDhfgXa85SI30I7p/Z/gbvD2hg+ktY/j6X2EZamn8RgHVbkbw2+uVC/alyzvjbUhKGAJU3WYSugokT5V0rF+J3w4eGkl4Kkw+0oFX0WJYM4evvVT+euTMxxl/jSMIlL9s5Fwe0+o4cuoxjgL2jVU=",
               -766965981
            ),
            THIS_ARG2,
            S.d("3N7LGERqnL0cF6VCpC4=", -902195632)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "ylIF1dAHCk4A1b0MX23QF1R9LtY1nbxE/T0PsCVm/GhX9E0tsP3AWEbv7m/zzZ+oy+X6DtZ3xzKU5S0650JyaQ9JcgBl0yUZXctI6MhNO8Tj7Ww3jHHqW7v5l4z+NwW0GT8=",
               -134113204
            ),
            S.d("Nn7pmPm9VEoZhjVJGhDfmXV4pQY=", -621658442),
            S.d(
               "0m3I2Du9Te6TQK+VKmcWZ1MI+mqRCJTxYUgOvazW7MBICs1DDnsXMsF0SAMQoP1MStSdfRF5FoknNXXGR3TWpSe/sg6ks0+8UQaF9HY50qL1cg+w9vzhuH9T6O8Ys0W+h4SpWqv1Q4M=",
               982489362
            ),
            ARG1,
            S.d("SHgvU7DaCuo=", 1507362766)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "7N1WQDx5n5fBjtULwnZ46mMjWTTiR3tkSJciOI4R59q1elcSUzUatJH5t0dnePsfxSQOwtrznKhdMyZDQSpAXeD0xHaa3cm61LS+vL3wdDXSgVaqSCwvFNqAmpHOrpi6ahA=",
               1452176523
            ),
            S.d("vPZiUAzRkqxE01+UzS44eAx+z0XwxTd5", 1249797075),
            S.d("PAkxuCAPSKtG/12PBEI2VOlL36jR7xypFtvsXjXM4FKPhEXKD0GdrayGcDyf6MsfvfISlEZ5X15h6tE/u59BZT7CC5xcmYMrPwSVwg==", -1382815149),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("OREJ0MSahgMYS1Q/yDEF6sykO+k=", -1218987614)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "wlwAlNBE6eU5z2hmr0b36lE/R+AbuGLx/Vl84bmGbOliMDTvV8xRYkJ7MrEEEWA5dmG7J264xqcVf1+t5bwZpebav1+28BdNcqRs3d8iBAJCklZCeNJSNDIfQUKcOjXxM/tnWGmL",
               -1630989279
            ),
            S.d("CD6Lpts9JVOYAgIgfTTx+4FgVzYWXZRi", -1435533307),
            S.d(
               "2wf0QOOMxI5NjqqQK59YB2N+sOWwnUbyUz/eFtCc6klUIrTq9Ls07GmTwZ5IQ6RL39CDmByOaqErzArrWlfVJFAcL98Zd50Q4FmTexWe32xkfXFLL0JPpmdgZmqXOciF1CKDiqL6KvMuPUNfdVjow1h8TJUDWGeJ2stMI4KqTich4o67g28NPsYUOQfPOasv2AbSKg==",
               -1925079748
            ),
            ARG1_ARG2,
            S.d("9IUSsH4V4PEMD/Nq", 585959528)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "P9acEgQAY8MZUoWJCe0WCtCJRqzI7hLnqaDE+FfaSwOb5LQjGUsw+HHwwImXJFNDHK/A9i9m/Eexiz9UoAlhjy0bsJZRf9/hfEDLPF4zGIRJ7aq5Y3SVSh5cUYlX/U6qER5c8Ck2",
               -592976411
            ),
            S.d("1ApRsQFp3rQaUkgzyRKg9vdeLXk=", -1481200642),
            S.d(
               "pPd7ZSKyRnomTWluciPDm0wPUFZCD1HstX6QODtItQAx1Y+EM280GtSWwc5sTOlxpHsVJV4m6bkq5b6dGY5DPFba0zfNbk2IRpKDXd5V3ove1FCtC9KD0HNv9MO//GmfvgN/K2yva3xL5lczcvNHKomXoGK0+w3IVyBHJpDq",
               2086010170
            ),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("WZJNGP5Xrwrp3SJG7/SQfQ==", -36038255)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "Qm/GVEpQn3il9JBwnOi0g52L3k8CD9XhFmQEnJmn9wCJGakCCw4KUIyPu5AEnWWlltaBiiJIUDPLQJuCaKTMbFcp/8SQ7X0zn+SXIp+yW1Xt44j5Mgud0hTfJVuGMkWh4YSzf7SJ",
               1490200093
            ),
            S.d("eqTqfhTtn2DyBlNs7k5MF1I3YLppOwG+5yoq2NDhKV6gnNIAguTmBw==", -886399079),
            S.d(
               "ymMKIwiyaFit4Xepzn0Y8kjR5ocfNt7fTwnqr3P0aFbKCi4TYrYUmWAQhPSCKaWQnXG7qKyuJbj5tCNuy6xr1DQAm++MhlA55MtjZifIy9QKq3aLkEdi64dkKggMe58KVuIlZohRlVLhsg3CLhHOKfyURp1Zwtd6dNIlOW7m",
               1327861784
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("LxL7fUATnh8IQ9PH", -1312928429)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "lihVpKzHyyR499fyhpfFnm4kkfwJ0TkAiqzApn+W83RY7gSv8bjcFnURmhyJVtF3JbJQXJdbdvCzEEpWcrFj4mX2s42GGU8bhQCy+UHJFMDqUSNXYolSnj7mt2Bv0bm7ZvDnKkQQ1EFd/ZEKmMbQoAuc",
               1524079463
            ),
            S.d("hgnSvCo6nbFmqx0YIZpzQw==", -652773658),
            S.d("Rilg4NrPh+JzJKc8Ibv6glBzPliFR3jSB7MS3apWk5UgaoNob0QgN+65BLCgBkI8/lF7UlqjSsO+E3LGkZiHpL5MDTw8n0lEW1khQAShvlmBXQWdObBkQ8nAOriEog==", -313329791),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("1X7uyKsnF2xD0MCZYv/nr2AFN79OI4i0", 2009160672)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "XHydJ00iZLxC666VU3u7jX8LRHws8x0/q218vgucCUQfAxszCarasqe9OMYo0Cm+BUKoZUMjr//FVWR1vd1uegzqNBDmtzVXG4Taef1aQiI5uYTigZ1nCVybNVBubKfnTqZPrPH5tPUg2QRtlJ9N/nKa",
               1132281308
            ),
            S.d("93Ls3/GcuZuc7qZZohtsNg==", -1352846202),
            S.d("Ee6OJ8unBHWAnSZjU2HnG8tnlwRc0g1LJoB0iIjbYJbBcKfHnigD9qSNr16P06xtZE551Te2GwNHoePihN1paZG4RWSs20lrhvB/swf2cGyI3DhbuDuY+Nkwfv3cKA==", 1263789763),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("S2CYGWgoQeV6ub5ih+UfzynLlpWsmw==", -1817308710)
         )
      );
      String[][] var2 = new String[][]{
         {S.d("MXOK5hszeT0rehgO39NA9RlAm8EV1fRuacc=", 258255985), S.d("Kf+OVfAssnqfUYQV2bc=", -901540551)},
         {S.d("5ESCWJEUIhen1qWdAf+Uz4EOKHmlU+OY7kNzodnRfuyyrw==", -1389809451), S.d("I93xltcQ96rzVpudhdy5ZpAH+iiYHA==", 2090328069)},
         {S.d("aaUu5eXefGdwi50O6N58D2t6E+I9Xuqo//peJJ75", -158100319), S.d("YlDx6542R4Gqb5wtfx5/5lhW", -612431691)},
         {S.d("yuXVr95oXfvH4KeGW4b6r1mi/0hWOtNiQoKOv/miu1AYcaK1BFY=", -1501875558), S.d("a5LCVh29TPaX12Ho3wtjbzhnfZknvNGCRdw=", 1595748925)},
         {S.d("cphCOhV0BjcCQOs/i7JXAJdfEqK/Y4e9DK3Pqh25", 1036152904), S.d("4EBUbGqP7IfdwL2HmfQB53KQ", -95689799)},
         {S.d("h6NABaUCJBDAr77f3d1vuf+budty9u4xjFUUtzX8YyJHlHx3YkE=", -2019811993), S.d("bb317bb6jjFF4553jeIMVkZyOVZ6Ms/RLLs=", -1073495637)}
      };

      for (String[] var6 : var2) {
         var1.add(
            Hook.fieldRedirect(
               S.d(
                  "OHvO1v7C9vtf1t5+KPo36vWxDs+o00GWntuENrf2XSBIOkCaEHdJPw+xpynztLGho8cAaGY39WYvFWAlP72r35MAeVY0rENyeKdDihDra0RYgYcZ7bWPTK3ElF7LzXmD6FB0CgfYyjGfLetZYirf10ZN",
                  -994689582
               ),
               S.d("G6XDlvigo96jIJaHdNWMJA==", -733864096),
               S.d(
                  "JoArXpFMNYZoVSunGJu7GfDhXXPfbuXPVicsU1QkxUadzBQWiIM76K0v/Uvw8VkamSPcjHA7fbY0r1CDRvxH3MFShaydZ6HqTU2w8en4GGh9udN6ZCM2TBViwjA4Xg==",
                  -1627003454
               ),
               S.d("W4YqKWPOZUK9v7g8Y20CHaUadrqj7XZzCynT/1SByyk8kBWLsVAe1jidSKEbsiHhcp9zUTvQQt2a1KT3JpL11HW1hvA7morxj4Y=", -1744087501),
               var6[0],
               S.d("CB0=", 666572436),
               var6[1]
            )
         );
      }

      var1.add(
         Hook.cancel(
            S.d(
               "5Vb5uVm5dcRqHuqBQ49RfpXLaajcaTYxMyrHQZjwOov/lR6FJcdznsbAt5N03xHZhYhB+8Ux5M+/3QlkFoHiLncBSCTR6YRPwPXnDpjAeGp8l4/4HR5GZMgxD96Qblb4Jz1h5d496oQYnEmQ/QBKDH+d",
               1842690490
            ),
            S.d("b9aOhd9SJWzpIEarWkjX/iFHqmE=", 1946278509),
            S.d("xfbp72Hub7QD6CeRxS1wUocApJGIKsnmki56uy3QXsNbuuo7lRbNi/860L2Vk09BKPKSKXz3+OSUIHv+mwSvvJMm5OMr7Feo3tFQvU5w7mrZ/7a5BJgohJfH", -1901679824),
            ARG1,
            S.d("CC1tFrU6EjKAcaxvUw3zOg==", -876132487)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("4ec/yj6Cqm0X+YzcVL8zvgiSC9I3xNQtaLmHciHxXCGxRmJPTJGleNyh1sm9WNMRz/Lg2fRHySIhHDxRTKvHjsraGU/yGI7IepUn/CYLQiHlQYaJCKWZ0g==", -996602984),
            S.d("q9VQqiCKWdQMxEun5KLtLAfgv1Lw7zJ+vbfZKMAr/hk=", -1383848030),
            S.d("C2+Nga0VNnk=", 2014407523),
            NONE,
            S.d("9mbCTfsNw2RqwFHbxjA=", 723832801)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("07ajCuhdfwa7GwYwRFHbNpPuoPI/RNg7SPIQyv6QElisJSJkiupsj7BtV5zse/82HJYV5DPds4BnFqXkQmhxNGqQN5WYWJxMIwdtjaB5p+ARYOb+BBxCYA==", 1839048615),
            S.d("AjW4nrUUjYQmcLdtvBmR5AQbaIqsv40s", 136694431),
            S.d("F++GEM31q+M=", -1758103513),
            S.d("rIY5I0wOr4Ru5WhOcL9gfLJZ3+w7QWcY1kwvJqxftlBtTeraqvron1VZLx+m6JHPQLnYS8YLs9OmjwdvBE4TE2iv70CK8cP9c5vF2Vd9", -1644598587),
            S.d("/OPflKa3P0ZRO18a", -725510465),
            S.d("R78404qhaPNr3ID4+hggmk2BwZ9p2lA/FmNVkD9T70gJN/Kmsfr637InF9I0XMnYuBI=", -1546929820),
            S.d("RGyHN2nEozX2stftAywkcHNK", 2084630506)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("LIi/8oym+UyecNLTWlyN2Z5RNKJnThxryHiv+1NUaxhzYjnJlTK3r1clf/qSapHYYX2fmqn3n49Y2fymnMQ33YMmMu4Idgi5NtnbyfkV1ZdEYgYDizC/DA==", 1961068062),
            S.d("dckjfjY9JgjqAtgv5tPenyhH/dbBuLBabyk=", 1610286461),
            S.d("8PAJn9cS2hbC1LXufNqyufyJRzvs6KXGgbkTu5yn6cIKADGyIviMr2pKdNN4vGXJ03vgtegcn2mnHmpKwCsRQQ==", 624050874),
            NONE,
            S.d("VkUWR5XIKOi8FKbhFhl2eHPt", -2131646504)
         )
      );
      var1.add(
         Hook.at(
            S.d("nFYyxk5bgOTsxZ4pMCDJd80k/PT+ukRMSFdteql72t5lSuomGAQBIBrwkVd7ePOAw+McDhCzHKufQxohhlYU3A/4qXPYa7c3hzvS4rTibYp1exwj", -26948473),
            S.d("q30DyIv5bxD3WCcohz9yQhiqKp2v09VC2TFSNgHh/5D/SdpbLqCIEm4soe2JKg==", -1869760754),
            S.d("ipMpSMx/TIs=", 92269175),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("ZvlofwuMXYqW/Iw3YQnhXoOkn8JkTU/Jxk7ZiSQBFPc=", -1565389608)
         )
      );
      var1.add(
         Hook.at(
            S.d("oJM8jwlHhcG+hm5CQXxTn+xUkHeHSW8iGCFgyv/u2rwrL9emHNOK1pcpGMb0reddx+o160Ar0T/R0PoRRVaeK6WXzM3PCmschLLaxreTEX3T1kC7", 1345922336),
            S.d("ACEkUkLknKAHsuFyyA8lr/lH8l2++8Ll6aeAdiKt19aOUKCT1y2dwhJcjYFYYg==", -2060660403),
            S.d("cRJ3V7nlIUg=", -764197376),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("Vwv8hTV9u9EttENBYG1+GqL4Jn7eQqavE+/FnQ==", -873553989)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("RFwoHLKl1FKpQMpzWDZIuEDlMiZDOXfeJufvQFuAsQYdYU3ixBEuQ/VseV3zx9lPE3aHbO5B3Dl57MKZqDme5ocD7wI3BMUF79AOmpAtr/Q4qjwQF0E1QJ/wKhHz9w==", -431796810),
            S.d("EJFYuVgIdqfttTxTMxABF8PRR7GGSHkHf0WErEDmlG0=", -2006657520),
            S.d("ZYlPb/ftdkg4nhJ3ayIFhD16l3rYpR8FRDY5jXd4GH4cTUNznemDh39nGXmT4OT3qmGbRhlRn/qpBAPzkIQN3PDHu9UJLc5R", -1191994097),
            new int[]{0, 1, 2, 3, 4},
            S.d("oizfKnjHtMRghLEeLfbm/qeMwt+XK/QQJRTkTg==", -255164238)
         )
      );
      var1.add(
         Hook.at(
            S.d("F6kqBaRrEv2S1nhES2Z8YaGfMUCQeeDVhiD37Q1Zf37c4s+u5imatDRW6j5jRY+q0K6i1ey8oD0I0/U/p3IK6GOHXGV6OUrVR/LHUMaVngeYOmWw3SG5aXhQWiBm/g==", 933655328),
            S.d("+WP9IUy6vC5hWxYv3D/eKzOubbeD37jeE5E8reQIf80=", -1080336961),
            S.d("zi9P9B74uRu3kCaBYo3GO7wvE2UnR+MOwFiFMOwYExWLEsm+nvyQ8JSHQ7huetXJAmIPCn6O46w+0A9VrfwBM6CkkWKqZgbX", 570708662),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("B7ddujxH0YwPFxi0sLVnHjn3YOHChQ4HF2XRSJCRQCs=", -624116223)
         )
      );
      var1.add(
         Hook.at(
            S.d("d9awAtfNKwgbOI+4wKmAAZ5lH98b1gupxTf2y5CuYOqr8Zhqjj/LxYcMJAn1D47PdO+jvFK618/K3w9vE2GYMuyCW3kneS/vu5na0iV6ng8aNRPUUAjhZmmfGQarDg==", -902403093),
            S.d("omBm+INlACHGYvMDeMMW8ExORyc=", -1917360347),
            S.d("fLkyrsK9iADYEZ+j", 1536645796),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("pIsla1AaSKFkfJGj0DGtjjwGIIM382H3o5o4v3XsN+ioCg==", 847731186)
         )
      );
      var1.add(
         Hook.at(
            S.d("Szl4/mhX2SmRIoXAZ9j+m609XvmlSwVhhKwZbkhI/eAJMfHXXwydlkvY0S9WkdnZNUnmva2cm/bLZ4XIwECTmk5hSI8=", 1927182649),
            S.d("ooAAXKnP/G8u1dzQlD+r4V7KQZNrt3TDpYK55a2WFlA=", -631353206),
            S.d("YZOKHSyR", -1413792091),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("3RJoeqOXrzq9b9JvxFSSfrRhSY6s2s8J1LIdzqJMafw=", -1865139189)
         )
      );
      var1.add(
         Hook.at(
            S.d("Dy1kMF/T3pNdbe/Ng2Eoh4PqkIdGubixMGU8+xcJoSP2eyO3ZOFhV6/Z/0wLZqklFksNFJpHFeR+lQFJiQYTUkkmM2w=", -516378139),
            S.d("Kp1q0GiUQpF2OiyCs4KIQD5c4WsNGUEBB8+U82yVkyUYwK4HM5U=", -1998664192),
            S.d("acxKhEMC", -110790545),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("farlR4E+uoCCUpTr3CEn593cKVHZmY4gs/6x7lnvzFEV7PJmDd0=", -497843838)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("rdZ5qd7wAgqGGwapYhymurraXiam9PfAa+G821D4QJlc5k+bPehM4aBBBxM7k0mBowFC5Gi69Ch++HL5xO/pkPbIBHiwWSvRmnI=", 999193579),
            S.d("QckrBMvj/p6015hC5nRqeZylyekV4F/0twBk5nNHEeVpKQ==", -240881411),
            S.d("S/qKylTERJlkD4aoB9JHE897266n3/ub/v04jJoaxleDsTTHayFHqHXO1iY=", -1562238054),
            1,
            S.d("QwHhCxYkQFiU2g1IEMHoCXEtnih3JuoRYMogK9U4M2qvQla3", -1566973712),
            S.d("31bZfmFpD3oneYDnkLNPyA==", 18659335)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("HTFM/7AU6+IpFkfOs/dDMgiAclNlhZ9CANBcyoaE6/RhvFuKSLHo1HbK2+OOCV6+9wXMGTEBEmwNNEUw22urfJJ2U+mLmvtSc0s=", -341600982),
            S.d("AkVKR6s+3bIcNK3wTUZmWNOHNcwep1wFQ2icdw==", -1560392720),
            S.d("r8I1PxI6fjZkVzxcv3CbHu8R3c4hTqme5TOH7EG6X3zMnlxPu8AA55IH", -801827515),
            1,
            S.d("xhGLkEJwEJSfmbl01r99VOMqGhSZ5B/vYJt3xN++0TDS02Mb", 419201947),
            S.d("fbrX99hVfjB1e652X3Uwrw==", -1177106823)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("kI4MtoH0Rodnq2G1xSMJeYXvdVr34HWX6tb9UhrqYFRQgXIHL7flVd62R8TQTxX3Pp5KYp2rZthRT5PIqv1JqwDKn9Q=", -879600665),
            S.d("0F67I+Xu2QCRFobz0I3skUwCmLIWeGc5", -1835564036),
            S.d("6WBwrik6f524ibwkww+Rsx2JjyHT9MYSdviNNOyVXmeOmQ9EjryFj1vI+QJIKhvUSkPULMog8yZIjTUBswmnn+zBJidcaT3rxxLTMuVy0KiqZgx0c8fnNmbgZ5lAQw==", 2126230741),
            S.d("DL5FpHmNAsc3fc3l34rbhlrLuCJ6JVajoUTD+3S7RwjQ4nDj0qHgJWXH/0EPmfuVf1t+4l8BQYLykCGbPlX462bIjM/lrDUwZT4tZ593f63hwiY4", 820245629),
            S.d("Hge+C+sXuo1rq37PgQisS628YWTvt+Sexn9vvsfy", 1650880363),
            S.d("dXo=", 1851495055),
            S.d("9pjq8oUHcVesxuL0wWkJsQ==", 1623094544)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("TbLDi6dCjc/02Nb704/zqMJG7bGkL9vYUVlfuNxe5SHPID20eqQfDkUIp8L352/i0eGDGgQMQoX5ZmCeDwCJuERwAlE=", 1670448885),
            S.d("T0FVHK2VvfnIXdDwDcGBvtwq/AbNsVUF", -1664971041),
            S.d("3Pytg7tpIGB+aoD1SF9ZT9ESJKCBE04FixjEDS7lx0a0opE8g2xEgPsoW0KB6FD97D+lFjxL/mt8l6nvvX6wUBiLyHQdfwqlVKM05YLBroXz7FCgg2L+CMA1qV1R8g==", 1449287467),
            S.d("GYuJdFLqA/l0qRbb8JoZGovI+z1oWmQEu8ltLHKCuAMyQ8br6AV/uOMmyMWxB8HWBuAGKH6fhEg8gty9C2X6B716XDY+k9PB9QFVLScAs47drZq9", 1647680891),
            S.d("IUwpz827FzbUf7jIobilwINlQYc=", -1357600855),
            S.d("7rI=", 1519982181),
            S.d("cPem7MaLeU68UB0OrME=", -1604792153)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("SoZU1XDgRftpYL5Y6uZhIcTnDVEVra16uDgwWwbhT72qFrfiEx6bESVRv8YoLryop+PHKw15vjEGnI3mnKcRA+BaA6YSg7eruSttUESo5tU=", -1861502472),
            S.d("Z6fA/5cqsRp+MEVxAKIiJCrkdfa1bzDghhsTfg==", -1010215559),
            S.d("edL2uLmJTN9701Yamn3NKQv8ZILYyKbweJkl4XL6CNFY/qpW29fMGwnBLpNCju3Dyg2necsP56I2ipPmgmR5vfV4ZgmQ8xgpix8=", -1403400867),
            THIS,
            S.d("9prdK0yY7yeloxkVbT0R1QgaCELmQQHEL9gyo9+EVMDcNuYuhfrsHabzez79dfUSA+Sn3pBukYREQ7fy4qiCqWoU", -865521230),
            S.d("HPzy7VTL3XW3mNAYuBNEZiUTfOFOxw==", 702862918)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("au3GJ3zFsX7GQIepNGdRbC+komtr6Skq5t4Xe0f9W6h12GMC2X0NkXoNSU7ZX/wd/x/BHmVF8FTjak9CWjiTznrawJxVnxXkQl+J6t+p/mOjZ097Z5qPeA==", 1083577522),
            S.d("GQdL0o8a/FZgGzyFiEtjCLbE5RIFdjlYRXE=", 1918923308),
            S.d(
               "Pb2J9cMh+lSwmpGbbyu9Fk72usPU2aTFbS5T+xi1ToV0ivnlkG1K1HbZ5ZbaC9pY2HqQQiHykZ7j3B/r89yqaD6SsrbIbbOTSkbN6nRDHolLbhvsEMPSIL4TIgIvFI02Cd6LpzhzGBS6VIZwNiBqGYJc/kcXTkWXkGBcOSusVaNQH7FsW8Tj6w==",
               -1987130548
            ),
            ARG1,
            S.d("WQe4DOPPx+x7SAoFAbQ01rL3mCp5tb0A2YxJfuKLmHQ=", -2022999711),
            S.d("FLONIDQVv3XQ44cfzUlbAEs90rw=", 952193187)
         )
      );
      var1.add(
         Hook.at(
            S.d("jsQJwdamy86sUBkr90MqtAN6lt0Uq1hXFHcIxxbYSa41aPWLQoc9dLPV/mqvjXwxuX31ePRsTrtTmFUVSmS9q+CIoCznPbq+L3jfwJCXHtdtrL3tOZ0ydw==", 450477630),
            S.d("JfifA4s/6h6rMWNQHfOxPgQ+L5xKctJPdlSW4I5v7jE=", 2103718519),
            S.d(
               "Uprq7hCPwS7hGzSZsw0jNtQjdBALIWAhGZIwL26Fuo+zub83YxvUHAuowuo1mCuKcOgDnjUhaQKRRg520Ccsg/9E7mRHn14G3eU1QBCvZN/Qn1bgEjw4bVVhZH+0aPU2KVT2pjcvPv5RzRUziRXhOXmkeaUdH54dzesAPChDy8ds30Mn0Cbhs7sAuoHc392qa6ZEGiqIjCxiQQCt6vUfzc1TORo=",
               1223127848
            ),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("j1HVDfmJzLCwPvfIWr7W9A==", -367541648)
         )
      );
      var1.add(
         Hook.at(
            S.d("Hu3j0Yv6AW9dS7gGV7BRAcA0WeJtg/Kb34EVkiQ+hVLTHVJ1Nk3KI26JDqJycvrPvHnBE2Zk4dinpkF0tStVaswVo1aY2iv979uILpGNd4c4hsuwDc+uuQ==", -953801139),
            S.d("QbzLS/sgjACPJrLCMaXOB67JUD3i35haz+PZrLXbPBA=", 513555757),
            S.d(
               "pG675IWhVEvf2tm1i/y3ukIRFOOmcefr1kOrGCXZBaUkPxyjbuxvjIFZnnj07inEzXUG6BJds6/aXmdCeypjsNmDVy75/paHA6mI3hlX8c1tu77j5dMaWzSBKsmW/gTijQ6f57ujqcGz3hOYxK/OKQzS6WZQdXv827eGsZaLuthQVdzpyS81I1MX3rczWXQfCPhr1fUk/7M9xmM5o8KO5pOBPrg=",
               1824612416
            ),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("steZxK5qYSG5kIwg", 2107273509)
         )
      );
      var1.add(
         Hook.atTyped(
            S.d("nLkFKj1uT4TicqeBshxyQZrrmSfKszVhV0D9yFcTDh7GHitKrYhLrQdn7fRGbs+ggYrmJlPnCc/UXI6r8Is59l29L2r8CfeYS6A=", 343005922),
            S.d("rxJXjAqSlsQ6Msacxm04UIpzWFn0JuJDV1cT/SZ1TrD+5PcaZ9SWSg==", -1612655980),
            S.d("a35ySNItjsl+VNeRxWNO8T/xKLbVbSMzQvq+qi2Y1yqUuG++AY8moqr+Ek4lqYte", -2006972360),
            Hook.Kind.VOID_HEAD,
            new int[]{1, 2, 3},
            S.d("9E6O8rkjLtLLu931PAM=", -1266409715)
         )
      );
      var1.add(
         Hook.at(
            S.d("+TqBKsBm/l1Z2OEyFo2S7GTqTd7ad+TRQl9XKk9wVuol6n0Q78bC5EcdYSVpisoD74qlDeIx6u6aTI0v+tYneyc8JY0=", 1219349788),
            S.d("JU2MTZZKLqXbjI0BVSrO2lX2H/Uzw6S5EKWc5q27fX8=", 751962736),
            S.d(
               "SjdRdvUWhJrJaOCCUuGXWXYQlSCqW5U1cSZ4wgt/DRZ9rz12RzKA5xMgmRExzLQC3l4orRyBuo70SlhkE1Flq4Tt5XVMrK/4LrpnW3wSF8rrifzC83zlzW3QcyjccNBCQQZnZxl3wzoHUxrvv0rf/FHu4FLq1Bos2+ESw6VWlptHC61t/M4+wcDjuli4Q6erEKfma9TsEKqGhVJTUcYQ87LnRKC6HJqjmTOc58qk",
               -1912931859
            ),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("KiZbIt8M2I5IUSPjdynjD0qcz9VAYw8s", 1067956292)
         )
      );
      var1.add(
         Hook.atTypedStatic(
            S.d("b48V3j4DfHUiK1oh5+2zf17Qm2AJrhJ8KU2KwYsqTp8e/9QNzV1sgJ3+duNDwi2Ur9GbcufR6Dw=", -1517438033),
            S.d("W+KSZ7oyoY/bVuGgjhRq+g==", -141340712),
            S.d("N83pi8UYEwkzhtUs+zJtFw==", 1959791152),
            Hook.Kind.VOID_HEAD,
            new int[]{0, 1, 2, 3},
            S.d("h+B3Om9/iApFy2yfB0oIsIGd064ltg==", 1697552011)
         )
      );
      var1.add(
         Hook.at(
            S.d("xDcwl9y9RKgNSgEjfd2CNrgcHLjCVNQV1zxZHInRxDX2m1/srgAz76zSaAsc38Jh6lomLcTZ4t0u8Tu8LW9iIKhM1h4=", 1256950831),
            S.d("zuLvUfV7f/+CdUyvvwn5X5j5Ya2+RXqowXXmgEYHcG0=", 570129196),
            S.d(
               "oh9Yg8koim7OaoVi3dpVxOdyNuPHOVhv4gMbbisuhfxKTn4U0fXJ9bpohUEsbMGq5sQX7zAhp3mOn3wzPlk7LhuGhyoFvzJsDpcXWfulyHEwxmADrJgPIN8Hj5mDsBJ6utNRmOWiMu28YwAFO4Sz+AQMnVM9cbfFl3j51HwoZ2gRTIA6an8IssK2DyO5/aDg7Z5EaPzIDTMMR/Qjt1vWW4ZP0yWb2iobZeK3tFP7",
               1054840997
            ),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("n4k7Ka3VPccyri9dNPT0xJEtbh+auw==", -774459813)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("A076BdQqTf6kXyMSoJWqMSXYLGNCElejtz5u8wVGYQbeZIlT4rHiwpw8Y8j2wseRdXq0fbHW5gzk09Nazuq/64RfUALczOtgIJa1oOuMXzfocoza7mQvwcLxA7k=", 288388238),
            S.d("EFq6aLWQKNOinSYwz3iYWWrKILpQf8VAlIROWwyh", -178776251),
            S.d("ND0PYeFCihnMaMYs/0Wh9kX4N8R92OnuRcgrcCYRF8NiH8wO97Sdis+xLw0xltxSavXb5C/5LEzn4HKxRxQvV7mmqHFeh/6DzgvtltOL", 187547373),
            THIS,
            S.d("ImqLaOFAgadLXfckaWHiXr8v6Ier0vPAlKj+b7Xsm3FaxaEozgaMlIwqAuzp2bT7hUZGwlpR3SzfaAiboIPqgv4OANgJ1w==", -1673660100),
            S.d("6pKgQnw6uRA=", -1888962333)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("24zXdfeptnHhPBodJYQpX/IxyT7nret57Ve4lM7DQKnkxTYDNG8j8vlaOa77Jn2PwvHGTPqdDBfCn5GduwYedukTHAPGlg1ROJBLW/YxVXDYGKdnKeL9zYXOeHE=", 503530990),
            S.d("JZlTWq9CO/cYGs5StVALL9ydG+jMbQ==", 1388629511),
            S.d("rWRDXX6TgWluNua0+VqoLW7bvNK8NGinD7c1g6u9RZVd5+6h5QuQPw==", -875974314),
            THIS,
            S.d("iMRleEfPYzRpCEgSAhvXpGu5Noa3V6jAGcTrZHWztFg=", -1884356244),
            S.d("dP/9BlPeiycq6L/4dct+sc9j", 1880029075)
         )
      );
      return var1;
   }
}
