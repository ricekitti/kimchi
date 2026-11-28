package com.snowy.inject;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;

final class HookTable {
   private static final String MINECRAFT = S.d("nGWjagXTpzKXupY/qrzRX/a6livqy4txcJh5BRtlRieu9nSeo/WP6+w7Vbc4iM97JlsLFpEacflAoHvS", -558592990);
   private static final String ENTITY = S.d("sD9hwLl/FYksiQM8g6U4/b9VqYQuqk0mGihZmFzfjv6I/j5Fm+aOnqYB/ATuvNd8+ecF3xLH", 960378975);
   private static final String ENTITY_PLAYER = S.d(
      "gF1mh5NXrPfoEaXyHZ+w+XDKQgORM8IqH2mGsytjM2/GapE+ETqpLAyqoOi3DGePjzx78rvT2rAwHDoujTemNq5ZWXdCyVuX97vFP+roVas=", 522291179
   );
   private static final String ENTITY_LIVING = S.d(
      "EjaEo2Lvm6+Rxgp+vDCC+d/f2cnxjvKNWhzRHU/hXqyewUfezLMqDMJ9OkQIolSpg+o29cOk+mjHFuih7SlbgTTptVLLs41VN8g=", 442768774
   );
   private static final String PLAYER_SP = S.d(
      "WT/Le4OIHojpYmL306yWeD/9LTIaSE4+aCFpGVfCTW2KnlhT0KB0dkk4xkzm9/2oP9d1gDfAVC5MXpfihBVy3xq0LRj9ai5+3JCgVgqrYxBvEpii", -2140423890
   );
   private static final String PLAYER_CTRL = S.d(
      "EyYHgjmRzfyujkJFUUqXVnnVZnTNtWm1HCXvIDdrmJzcx0XA2HnoO3EPkR2sfUuSbtsr/ad2okO7LNiuM8AHLeccZgNH3vc3vUutqynHxbRe3Ee7pe2AI6XEaXZbQra1OifuCN26", 149938707
   );
   private static final String ENTITY_RENDERER = S.d(
      "dfG8vW0o8IiV6Krw0h6ev6ff4Aa4BotnOhvM8zUBggG4kRasKAaTnXMa5lDYnTOzPdbCrged53IEVbxMmeBchO+BOLUr3ztqMjKUw7ldIEkq7JNE/eiI+w==", 1900715440
   );
   private static final String RENDER_GLOBAL = S.d(
      "U3hIbnNJkQFP/UkxQqtUqVdchkl/n5FHRDvokW/dd7ACuMLUF8N5jAl3cyYSu/g7hFjBWfSMRNHNnk2eAzWqkHVDTFAGnN/ugW3cSyyUCp2l01Tl", -1700845216
   );
   private static final String RENDERER_LIVING = S.d(
      "f98Zto5IHerqqCGdFN3Nn5rgujInVgCYLZ+fWQ0cdUOxFxrOWPd1yOvlnudLLN+ReEH8R7iHNqB9NnTeeepWD1TL8gMT1VBUiosaHqAtGWFE/0/DgZXhuMoAO1rl+BGRuElPEItv/xQ1k2OE/7qTGQQX",
      867449622
   );
   private static final String GUI_INGAME = S.d("dAOb4TUDLyyEuNovdPpRX4gmvDtcgeNDfFObfBO6pCBwGS9NS/azS6jzMNti05JBOH3mdw8Fhza1sSFvZeozPnQevGQ=", 362514011);
   private static final String GUI = S.d("uwt8W37vlASlxjSRv258cZJl20a1Y6IKN8vzXr5IOv6KNF/wDUMYm1AFy0s+kJDZF2zZPNYx3lA=", -1704817944);
   private static final String GUI_SCREEN = S.d("CKFc5ygB+WamktqfsW9bzeWaBfhpn5lTPsR0lB4/KJWPAqcfiI9EhPK143/hSE2ZeJE/4/XKxFI/JCvm7ogJrOMmS2M=", 185131301);
   private static final String GUI_TAB = S.d(
      "v2oEeGkrGIPNEczzHsPYotIw1F/Yk5g8XhoLUsVNohzfbXa3wRWtam/Ff81kaPeR0swjg5ZE37ML9mcwMgzAUmOdt7IndygFat0Du0WyuXvvZKsspIOO8A==", -99558227
   );
   private static final String GUI_CONTAINER = S.d(
      "QoJbPjEHjhzd2mb1sjdrOJCnVoMIMbo6z6IPC7j7F8u7+i8piQLm4WPnY0pzUy15Dbst5vbvmNp3Md1H7bnUkqk+aFzUVnYTCT5NLdDr0QlIahyrxMo9Fe8+lKSTSA==", 1187099928
   );
   private static final String ITEM_RENDERER = S.d(
      "oYJ7338YH8FhLur5kRQofqlGzZCjAHXLQXMNy9KF53CO6pFVmhF6ZgnFF94gomYBcllRfyn1nn96V8gPwrYZktN2JecrZByS1eUeOa4NI0S8eWtr", 799689715
   );
   private static final String FONT_RENDERER = S.d(
      "SKBiZCwOFvjZO3b4bxBeUlSSk2KkLby4h74J3/5ptL3ZD1l1u6s6WjpWkQ8nBZveT1kJxOFK1f2CloQARSPVNEgWgUos5HtDmaA=", 783582533
   );
   private static final String NETWORK_PLAYER_INFO = S.d(
      "ANmse3+S5NLHkZwZK6syRypkxsrfna8Qqo3M9Jyg2JzWjUxlLnNbdaeHQOBTbVLyaVJL4KZwYVyp42mLUILS2/Ik8LbQyBcBAyOnrzDIjk2icdrfPFVYCUSY9ac=", 570446138
   );
   private static final String NET_HANDLER = S.d(
      "hwswqj60a50ZzHL6kEpi2MYU9YPd4O/M7KQi20n4NE5njloIJrtESMcskVVEMWwglt3bTkn9yq+Bg1sXEv0ec1WC8eLBPMfRlQiCweyPnubkgdFd4UnXqhHDjlCSIGn4ivU=", 1541518817
   );
   private static final String NETWORK_MANAGER = S.d(
      "cdAujiztU5+6xvfFNJPxNFMZKIq1GPXa4W+RmPZy3MeC2FqLcmKuzpm733ApcYpHNLJ4hE8k9G8rclEoGznSrVIjAqLE2aTN", -62808030
   );
   private static final String MOVEMENT_INPUT = S.d(
      "+MwN/L6Rt1VFbAnIDC3Jk5e7r0GR0HYJwLTAzRtQVQkPDMzz4lrAToqAaj2tpTeS8GthjvZAwdnZakdZvmonP2YISbpf64wKYbItfeFcTvu1TbcvW6I=", -982260928
   );
   private static final String WORLD = S.d("fMGJqOvmR4xqT7AJfG1qroErdpYrWeh4z3bkes/zm9eacY4jiS1/v61bEKv+PaVVz6E=", -365641145);
   private static final String FORGE_HOOKS = S.d(
      "Mo/ICwixD56NYO2eksATnGuItkwwwwV8NOXrE9IVWbTu58t4y/L8Y9MqKSI/TOCAJVrD29s7O+pT7zP4LzPtm0p++r2yuKrNKfI52Rj1033Htaxb", -335715510
   );
   private static final int[] NONE = new int[0];
   private static final int[] THIS = new int[]{0};
   private static final int[] ARG1 = new int[]{1};
   private static final int[] ARG2 = new int[]{2};
   private static final int[] THIS_ARG1 = new int[]{0, 1};
   private static final int[] THIS_ARG2 = new int[]{0, 2};
   private static final int[] ARG1_ARG2 = new int[]{1, 2};
   private static final String F = S.d("4hg=", 1576697262);
   private static final String PACKET = S.d("jXlC/5ZcyTsFwfAXVMp0YJLJY+gJGW9IDaILy9wDOraMv1vnPS1Qwb83k8Kb6k1P2YIJXC+EmEjdJxUpA2opHY96", -1996690288);

   private HookTable() {
   }

   static List<Hook> hooks(Names var0) {
      ArrayList var1 = new ArrayList();
      var1.add(
         Hook.at(
            S.d("MJZ0FGXQsLoe2BnhpTE1OnilADpGbMm3RfiHRrt5c1zVRGaENNAsKCA/4L6DyJYfXURTzVOlj/150Ohr", 290590251),
            S.d("LdAmCVWvLBHQtg54wFt6zCox", 1382556986),
            S.d("Rh8g7Kpb", -537177122),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("gXEFiSn8ij/iKQ==", -1618781246)
         )
      );
      var1.add(
         Hook.at(
            S.d("8WGlAlAqvsbr6wrtikW38KLSKOCismNBSUoQD8RmzNRqGhUEmM5Wv/PytxTmr127wV6GWgHxAaBzd06A", -411407524),
            S.d("ddA+RWMIj/wmfVmdLs0=", 839893089),
            S.d("0kzu35iC", -1310411310),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("hx2yTXpEgKQKUp5T6cYxD0ApNG6HHHNTytBa4V+1", -1342307762)
         )
      );
      var1.add(
         Hook.at(
            S.d("sD0BJC1YPkbsbFORJwppuRIKlh+Q3q2YonltCHfz0FX1wpg0NOeq+cyjTDwOQ72JtfcV2zds9yvEtznu", 1617739068),
            S.d("7Y5EBKUo08Op9LACLec=", 443625893),
            S.d("UHaPhtJa", 133977812),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("JvcivUINxdshj1rYHrfqYb7QzBnTjXThbhY=", -576009109)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("eoiiCQN4nsrDpMT6+yitF8rB+1RVI2FLM/Ko2q6H058ar5DNHhCi5ox+B/MguNqcEDOVvGTpkH4qTvrt", -375306040),
            S.d("jHwZg3Jm4DMZIPykdcs=", 34201804),
            S.d("wuaQLFjp", 1456602175),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("cRkYbvQ3ZziPXYDSiMQEkWHQUfvrRNxMHbRgvi8OvI3GXHjMwpkIWA3medLBDCJ4zlaivXW5/5qDhBZA", 714250918),
            S.d("Uxqez0GiKzG37tOT54rzw9uG5YRkcTj04HCBXKAPSXbtO+7S", 1512770866),
            S.d("p1Dp8eRe", -1787112021),
            S.d("8v3KpaCDSVF+DgXtkTA57Q==", 768191414)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("kWgy0dKz9umt5Sb/ZFD/2Pw/+dmFHRrro1zg6jybbJWJ8M42Wad5NtlXNk7nwJTXh5mlJlPWrxaATgyh", -1630313819),
            S.d("0lKiUKZX72UdjxRuL+o=", 629558940),
            S.d("K0QkM+gq", 1322640788),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("zbhnqltaaEpUeVTbHJtU06bPOFwV9mKC0/D5KVt5/cOtCEjOyKMJjZ7++EmKrK1SAsZahOJIp3jLNNdI", -121750129),
            S.d("eaiUQoeQmx3bjluxXeL2BPLFJDR1d7cN", 1989041091),
            S.d("2wCuGHgy", 1451133218),
            S.d("V74OyRb1/tOwOd/e+fqMCA==", 1636549644)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("lTTfUIsuw6CU5qTk058daOd4MuB0khkN5QjoSi68KMDBuLhtvu71NGMwd1dmotAT8zAS59zgaCwcInVG", -716164755),
            S.d("tQMum/YZ3w/ci6APwUgogarGMQvmwg==", 112451806),
            S.d("1jhnFSku", 777130014),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("Z2HUI6PjcfPtAF3EkcNa3Qf/DbPTW/Kp7YfFYI5lpCTb7HdDdhQwkCOXVlXMlj8AUcIuCr93sjo+kPOSdTWa+H7FBk3iT3J7c7pIDHzMAISAX4FDuWxgVQ==", 1214114497),
            S.d("/4NnjZd3C6sgZ+gRBl2rhxbRRS91dMj/cLgxG1v4AkeJBgN+ZijleQ30", -969234130),
            S.d("xfVa0AUj6ey9MA==", -204792977),
            S.d("joySqfVqGhumx7ME0jmLxGq7XS+Z5oXqdDv62gvZ", -371597914)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("5YZNAQqhHcpw77Vmcd0vuVAKE/UIGcEmPGn1wPrKg6dKmxBWxk2QP4RGp/xDL/CP09JSn1RQWW5R3E8n", 1098026170),
            S.d("3W0IuEw5XRcJRpO0F5MDh+WP5DFsiA==", -1069371896),
            S.d("HdBZPfLj", -1591686182),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("ASjV8l0NLr3ZQr2fTOjX0zUSnupULdIhlAjaamfFxZCRjhd8OsKHFyu/cXUeEgQ1xoFQkPGhFZRn4JhhWZJdzk7ivebLZG0K8daGWN/0SxwivdIoMvcW9A==", -1512024487),
            S.d("wmGvNDsvfyfOkVN3jIbwhP+Nq+6DJCWNNKSSq06j7iPayd3PqzFcHT7n", -338163504),
            S.d("14B1EIa9ho3b3A==", -286055442),
            S.d("bnRRRaYmtoVurPcWPb5IcbBIi3/wzsPvA2k=", 1772733190)
         )
      );
      var1.add(
         Hook.at(
               S.d("tHip+pvweQVOM1XhVc5Ypcx6GsWJDcdlFTixG4OYlGtbUrO6eU9VeAJWNKJtAVbOAMcqIF+Sm13OPdwZv15PK5Nz7Apsc+Evgl/8PYZcY/T0/c01xfBglQ==", 2100954459),
               S.d("4QCfGRvVYEXVDBwDGE0aM0Eq9wdmk5FQwsFRO+oY57dF6qhUvitnE29Q", 480808796),
               S.d("3UFmSMOOkJrVyg==", 1436159800),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("7hU7qLAhoNH5pWU0TTLc/yrYF0Fo8jxY1zjKCj/5TDBF38C6Tb77eDFz", 597352752)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("UQDgxvHBhFJoEuLMDvLAYRy8dvZq27KI41TO51mWSj6QwXAikCThmi4N1KdqL7OUdfXtIMSIu1vM5Nnh3qpy7kaOeuCvtq/UE5f5tyjXJ7IXrVcmKu8gmQ==", -488663907),
               S.d("dODfITRMdGBhO/FechMRPOR5PPrFYz96zgBLHAfRRJ2V9rwxmHW036wW", 1742073649),
               S.d("qWQ9AnvX12xVDA==", -1323167614),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("rqmmRsIWdIYb8Emp769qWuVLMeRZpzbK3JRyRA+NAJtaMBfWoR8=", -1652445700)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Zi1t9HIe/HVHrvyGx3oGKQkFm410Y5T9AguieApKiu98NbAAIscR54UNIm35eNllT7gIgDstDN4GsLcm4vB9tOotB8MXvroP/ntQDzCcwt0vrlwrOHoV+w==", -2005367455),
            S.d("wv1oC2RBkNhHT/aRd0JqM/oKXY1nP1tJA0tq+KVx", 2091957708),
            S.d("PE6EVEcKbU7rwJ7l", 1940732627),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("pzZe9jJv0CqSI3PBxzh9QNBYT3tdlaBTZlVFP4wu7zqfvcgSU2sK3oLgJwftsqnDrkEw09mez76KWXm3KQS4e0UMR7y1CcVLGGkQhXkVMdg2bG9w7Na1gw==", 2093342157),
            S.d("Hng9dGghFdCNo0lDKCFFavr4Jws=", 985296125),
            S.d("9zGs0scJI/R3Zg==", -2017636662),
            S.d("Rl9nEdwSE6Q7WPME/h/SHwmKnN7zDW8wwaV0HPf2", 2038736897)
         )
      );
      var1.add(
         Hook.aroundOptional(
               S.d("QVvjxRJiFEWagpMxhexraVzG2TVW2WJlh0pytuffEp1UHBBhkpjwgnfrrZjslzTpCq/eLwSU08RjKHFZ7mir61OB9kEQvnv/t4jdmZvNqm3EvDIifpZW7A==", 187521109),
               S.d("uVKepIQqaYf/5ApyJ9DwRXXokncVMSrDkypFlW8A", 1761130974),
               S.d("iPP11bizQHt83YDz", 765210265),
               Hook.Kind.BEFORE_INVOKE,
               NONE,
               S.d("lETNPx3UGzLvo9DFOvLpxRJRwGFt4dN+TV4XvzGYaHyts1/XcUlzp6DaA3Ejx9c9kbrAbPAcDrzmebA7nHs=", -230527148),
               S.d("j8WPxtvHlPaW4n5GMFwwxD3uJ7NfJ/C6GUWUXgCl", -931031953),
               S.d("v6wxaJKPMi+j/SmDX0vHuDLe315v0Y0XX/kbPiKBQbsQFFe6HoeKkbxc", 947733711),
               S.d("p/TqtwlgBaOvQmSyUm9DcmusfnQD2NQ8f98pCF3S8v0q1QY+h3dGHg==", 1022563442)
            )
            .withLdc(S.d("LygdkGw/l9c=", 257024618))
      );
      var1.add(
         Hook.at(
               S.d("mQefvEAx5dIGO3S6o+cv7AeJDO8s4ea8Gz3BU200AshMeUIDQWsk1nEX2znQQOphUb7Ep9K3MSgiH12gv8Ky/2VawnpPnovvfkvBiVuEVjhkaKdHgGbSQA==", -938582741),
               S.d("TAs85/0WsgsJWAIH4oFOnoBYlVClMUfS3KJlJ4/E", 1057108603),
               S.d("h6lAuoPERBHA+LXW", -224493690),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("QHvRudZIVRVyOcHZLUZAbGb5wwnir/BHkCgrk4Xe3DhduGX85dTxug==", -1539558311)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("1ZtrfQyw1Pqir+7YcnjvqC6fVewYWISF/gpCMQYw6c5x4buin/O7ageJaIDFAKt3I5ZDgcKN36/5X1XNf5HPGz3YLGgWo/oLXFwC4cLXRL20C9Psmvmzzg==", 480203818),
               S.d("LhOPFT+wPRvfKIzSZJB9SSGsgTvaP7nR9aQeU+sb", 1042934064),
               S.d("IBd0STyR4GV5B1aQ", 457405303),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("r+GNKSWG7bS/VJEkp1Suefor7n2VxzFmtCf6jVCaizEdxOaG3IHc6QOP", -1275728102)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("BuWDL9p8CIQyKzewIun1WP1/2OUvY9gDD7Toj4gcrwYJ4l1d9/J0YG/EPZPvzfYgb5pm8xQ/FVkFaGcQ2UeF5DjNByU3j1lAyBg8LxVjtRsipu9Y", -1977432788),
               S.d("xB9uuOSBdTgpEDcbTrw1XUderVPFY9wp3C7VQlRoZI+h3rfJ", 1952063205),
               S.d(
                  "bTTBetHfRNwZyt6MNQ+Oed37lWxnVVnQbfYznTz5jLR3GX77AWEqavdAOq4HY/BWDYRdaIJb/R4CaumZhbqJhK4+wgWqTsG4BkU3rVvrKKUtl6dg+7kGwJ2Smyn7nUtb",
                  -1294202871
               ),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("BIWntRaK8ZJc7VCr9AeruImGn0x3IMbdypH1ciTUXg61BL3BWtfhSg==", 985914148)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("q+M7bT4osSkwUUNO6IgSJ2cTFnUji6g2Hkz0t0ErW/QU4DIU6UrApI3w9xskw8RBZpkPYvOjrCWivKHaHf3WTzmGoQ5Gos9bSBZOFBTfH2Mav0/P7vy6Gw==", -412246297),
               S.d("8RmbP4397cEixG0qtElziWdu4us=", -1976876162),
               S.d("0vv9bztF+Bk4pg==", 89178137),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("8wI19ET9e5qnpqK6uSiHm4uNVR9gkztOzmVlUJX48HrzFIwhZkM=", -1802224297)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("hEKrTkFNPqG/T0OoiGaZqB7RVbRUYuV/Eqn8fV5nPjIRN6Fi0N6dbYFPztQzwzB3NhCAwGJENKSk5k5tWed+PFqepkTLspFajyRGyjD0N72md3OD", -1509579494),
               S.d("sghqeBeLloNybqUixPZU6ytjQSuLn1x3IkmMjw==", -1897018547),
               S.d(
                  "CxPfGzIPqiO+wkvtWgKlauUPKaRDQr6Rj1wk8CPU2cai8uIqBCQtHKEmgjoT34ocYcMkM/87BqjYe2s9daY60blwOpoI8F5xzTuFSUoGxdI282ZI/IS2qTf5fI2vLox4s6Kdwlyk3kvbeOMUwFKSHmPAYacdCJkuc4yPa5qrogXiXhjeDlOSEbWCXlQ2xzNCx/zINQRugfa+NtSUmA9xqg==",
                  500947917
               ),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("c9kZaadOEP4+WnCCgY975kJYYIHa1X5XfGxfhJRPjI8MFlA+qjDMSiv9HJkMpQ==", 101945115)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("eO/ZOrMk+cSuIy5mK1jxod7IYMmoLk2RiLHwKE+wB+8/Sry5mmrCrx6sayNRxhVRaUw/hnLNpC8NXqrP", -963366944),
            S.d("Jx/3yE0b3sx/u+NeCUvZbVd3", 1591418332),
            S.d(
               "wQSDIfV3+3kLX748PNh++h6B2QLPAVNxc68BUkTp6hM28HEEd4e0wUYpfl65A7er6Pydd37f6rU1bYpppNWrf4FMiJ6f0jincnX8ipS31F/+ykk3/oSUnjOEKmB5a/vGKjP8GneOkmgOfyqauG7UbosTQ79KthUNHjKXfdpVJCSoYFNuWng=",
               1427315212
            ),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("7atLHaxkBZSR++Cq6JC1H+In", -376302391)
         )
      );
      var1.add(
         Hook.at(
            S.d("6/qB6mwavo24GZC4QOHXG1EbliCFnYPuxpk2XmESlH+lp7yTXvLp/W05DcKHWnCYijd+VE/rxyaqTTVBlNG80fewbwmY3f2S3ITS8+RpAt0=", -1745548215),
            S.d("jNTmMchTRT2iahs8H+VU4Q==", -1163907863),
            S.d("cchju8s8", -1975018192),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("ZXTblVuPf5hVNI1hkkniKP6Rd++sLnjpNyoUyhP4", 843183689)
         )
      );
      var1.add(
         Hook.at(
            S.d("o2Vz3I28ZBK1HiZb8WDROBaiGeIKwzaPfSa7oodtUhRzaVcpZFf8hojOhhIs+f5ZW9AufBJeP25X8iGon37t7zDpqczfkMLTdnVo21h0CJE=", 1375359526),
            S.d("YhhRn/THZi6PefiqluJ9vg==", 374077361),
            S.d("tXEwI6Sm", -2085427462),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("A+rT4LeKEupBQAa5CtoAJHq8dlcZyedL/yg=", -1498694149)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("tXzC7BAgE+J/XN5v9JuNKD3Vwp5Ic6LJQPRuLqrQwu79iiTtoqcoBhjAAgVyhYKUiwp23pR/AToawSzHtNrNIF7CMfuxqnAjkcr0TyCb2pbNya6Y", 1429685027),
            S.d("Kuq4dbdQD7nIalLhxv4cNt/eH2JCvegTidP/69lE", 93093489),
            S.d("nENqhfda3D47OEdbZ2xsnkIfjvXtrhNlxgdkfkolab4q6qP2T6Yv9dU5", -1125965882),
            ARG1,
            S.d("53fFgpLr/VyN2G21Fy8=", -927899174)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("ZgFp603onP4wT0EOdMi5BqTZE5Pnlg4LphviIqSNsLCFdeTr32a7YidDhzYM4N12WqX2t6k41KafdHNAzSUCwd3JC6tTny/mlzik7ML/VWEEcH/57NUHkQ==", 1404143387),
            S.d("qspkWRYpiRWMDNDlXKE819LKh2CMpVKJXu43BGxbZWmkedpkpqq6APP7", 1086908969),
            S.d("QOoxStlKeCJH7Q==", -1287119617),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("zd8OtXvBEHQXFXT7m6srFu3MIovi9KV/Tls8uUA/cvWemha+343yoCNx1HYSD7lbYxx4BmGM8eZqhnGrUY/3DyMBVf0rmgv/A/EVpmU0qcMpOYFg", -1403634977),
            S.d("lFIgjKvpy7EAFL7v2W+TfceR0iE=", 880368039),
            S.d("xwbbHtpIek/eoOtjDqoIeTtyVZxgf5dtvAObJ5UouNOJsYA7l1eTAhHd4JQCHSCT9tRouYGSv+zZ2wyQlGnUOiDReZSaeFSOgXOo3d9e9gZ+NTYf", -1571820382),
            S.d("GDeh0/7Kk9fjysFyTksTAMb2qhu/9w==", 1491458772)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("rkxhv+VWmzyRWaq7u4cHcuOAQQY5Nps8bLvExX1dblP8pAWGQKRiXL9lqFLVC2gFt/IseTattspue/hIY/G/e2J/wO/ITRYieeeTzY/w/HVxN+7vZvMhTA==", 1896124067),
            S.d("i963WS7Q0VYx1DaJceTBc0mRimmKXwHs8I+gUlLbdb6iYc6NcckcCHSE", 1260289272),
            S.d("Nw5lgv+3Orhybw==", -2000839502),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("xKOSXiVpA7PKT9IkRduaq3WYxvcniJ4OfvmYATfKvFvXWG4RFsRmm1xgekLftd7JzfW0SxCwtASGOVPHBLFWyvzzNxU=", -2075632341),
            S.d("bGvij5sSRdWzZ+gBH82nIntthOA=", 24088391),
            S.d("V5RdZPCgAg5CisY+", -1258224154),
            S.d("htT2jXj4dOsL9VhRZB6KQvATqswU7g==", -1540599105)
         )
      );
      var1.add(
         Hook.at(
            S.d("fWk0qYhDBQxTBpRlsIH2Tlx7+iK5Fft3dn7OwNczaitfYJf8oCYSlejQn67LOUIGLO6cPSWNfs9hA6As0+NippDSE5Y=", -165663786),
            S.d("GI0ZEoymhCPPh6KuY5VDcuUUTTG3F5wr7d65Gt0816S8ag==", -1497696873),
            S.d("nB0gU3oC5vA=", -421898936),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("OyctzPoG3QslBjjtZ6tcR/nloUtzcuVH", -84391551)
         )
      );
      var1.add(
         Hook.at(
            S.d("Ef1Mi6NGM8TGZZe3JVA8xYsmn+WKyHYHmvkEeUBh+ZRsa9Hp0p05PW5F8Ckng4VKbjvDzqTP4VFws19QsjVBA4akaHQ=", 1336794628),
            S.d("L6KWSktCEn63hmb0l+Wkw/5nxH3p/BlvM2TRA280cLGdAA==", -1166042771),
            S.d("UHVqMJUaWs0=", -842280314),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("YJOQUnDsZsqzLChdUZU=", -1860827381)
         )
      );
      var1.add(
         Hook.at(
               S.d("L4vuHZ8ebGJCfiY32rAOxQwNc87brqeyXduD3/I0nyWx/vrtnrXMxj5bSjtafKqfnzVmo27CzPgVi9f5YKxy5BV5aKrV85/91l8PDMFMfas=", 1016490233),
               S.d("cugfFQ3+YLA7Mcjb3Mc+BPtCIIlvQtAKmuloNB/oEZK58g==", -623465389),
               S.d("W8+B7ZGT3O4=", 1443249003),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("KTj9i15u/cNI/Ss+UdigLnFsVbGa2nKC", 2121781771)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("x8Mrqv/cM/qlDES8IT4ySNxgBAfOwZKFO/MYXZ/JHqRgofpog3AGydPHV9gJvgBH0Ark0JhomGhw6SqE+EoX8zEWhZ8RnZFtRt86yYa7vV0=", 908142081),
               S.d("b2QozhCArtBpVrqIKSb+ZV+J2H7AQhMricfKJUlASfWvRQ==", -636781972),
               S.d("Eq2GltXNhkI=", -1225417409),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("lXDD3ihygzCMaTrOrxQ=", -704727216)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("ASl0JyU6i6mRJTxqfpG3nP5hQ8/2zu8p6Z8yALytLexMY1PSVQHua7R9ZSZRBh/nbFM=", -260324447),
            S.d("EI9+K5A8+pRVxv4JnEouWYzxUV0zCOZjAdI7GmRehA69k3gi", -1020406381),
            S.d("ZO14UEwdYUnqng2BMzmQpCZ5bGOWwXWO6Ik0AEvCRH8aLJIXWhE9byqW+KnAqU26mQ/FAVU4Y0t0UHnt5VMr0Q==", -284472556),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("p0KJw2mXjvFiKJJ7UxgmKw6eBx4=", -1153965172)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("/ntRfdYF3tbZOMRsrwIiOnUXA9B3rCzedQ67oTDjZYi7mP4SfusHeL23WzNbJvcevwlY9NQ+kCo6tKV7", 1940887056),
            S.d("JE2qoWlIVBAi2O1vNx1S2sEaiG8=", -1547858236),
            S.d("+rPJVVrN", 1358980448),
            NONE,
            S.d("H6wO1JDwkuV4nLg8JfDlqjeQUVs=", -1578150565)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("1zgoUqMDwKPpqfIzuN+1ZtEC0dlbAX35xoTjdaaSqeNC7HYsyqGDf2SM9e2r+JuvlOgxtAFQJqqv1Cyf", -1934165275),
            S.d("YN3/PMBw+wdbHfhK4nlSYdkdWGdJpHDEdnZo5xe8", -347496006),
            S.d("84nklS27", -1358903604),
            NONE,
            S.d("PcOa6m2iO5iwrkhYaQHy8ZMmTxXvvs8AY7NRh4ic", 1806510979)
         )
      );
      var1.add(
         Hook.at(
            S.d("4P+FV8g3X0Z5nCayOUzqvyIcUvK/UYOFTzdEmMplEtEW2m1BMcrmlnUG8wXJjcfu+ZnAKIHQxvWbtcNG", 249086993),
            S.d("USE7qSfvphrEK1aG8eA876e9WQSW+yHdJNdaGzfy", -1838942502),
            S.d("PYMITL6I", 1725393482),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("V1yUlLRnU2WSEV6oX8W8A8Pg3qA+rRmXN7IQGTmt", -322759811)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("BRRgP87mRbqjcqcmY2iI2qLWr9n5Z71WbnJAxe5BRGdu8H4p/W5GXotqtX0mkhr8WM+PGzREJg8yVF31", -447029746),
            S.d("jrzcsl2i2C7lu47FBACmr5tgtEKYdTQoEH3PLBZA143r/TtOWAvXA/nFjXEliN2asKkjew==", 1962205007),
            S.d("QhMKZH0vNLE=", -2110611859),
            NONE,
            S.d("lqfraImQKzP9v88OOiJyfaoopLw=", 417569844)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("YXoazG9dU6sz3Y6lp00rzRJYlJQtKxXYje8eHNh4RXZgGDbrgWhnUhRol4e1h8IHcAZTJ6Bi7vx/mkQX", 1224516952),
            S.d("Z0gM0A1/Nt0bxu3Gd1w=", 1594339189),
            S.d("E2dX4klE", 145201652),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("uFKEw1fGUfMqE2rtpTH/iYf+rQOX1lf3XXOqIWrRbNRPAn2PjVvcSC3AnN8f3uUv0PFnea/QO4ENYNX3xxjsKqHwO8i8drEv1JpDOXr7sl5+gaYQJmztkg==", 1989505291),
            S.d("K3tIeFUSECNp7I9d2C2UrzOiEEhI/S9a", 1320984348),
            S.d("ClttwuyTjsI=", -656663686),
            S.d("J9Y0UxFjHQV2Vq1g7PLHQGU+6MBxHN345sMQpQ==", 461522343)
         )
      );
      var1.add(
         Hook.at(
            S.d("t17f/COcar6OPxhQ+gCGhjZWiA5+n05GYNwPG1iPFy/5csYqnFfpSKt8j9KjcqWCsv903TKdAR5Q17qFUFZ/Jj12K4nZ0e7W780Qd+ybz3BrxtD8d/eWaQ==", -1921990363),
            S.d("QT13+uX5OFfKQec6GeI3ggxjfO83DCZ4", 762612015),
            S.d("H/xdXUel2FU=", 1302215234),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("ZHP4E038i+gmpo981fG1PR7VGCWes69tusOn8XrJ", 652693350)
         )
      );
      var1.add(
         Hook.at(
            S.d("AUY/lEAahu0w6q+fTvtiD1r6mWuLjfHdCFTUUL03+fqtauFTqtUa9inu+fEtwYqJVjo7r9HW+9RsNAx+Y8gWMveMK08aLkJ3hhRFP29tYLAq7Hs31IVvrA==", 1563776735),
            S.d("KYqFbJc/AD4qLkeXhiQ3oVod/7IGXIJd", -250481343),
            S.d("tmpPHDc7N7w=", 1642156683),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("LTa6XfRlPJyLLyefXx3JSYHl3v9tpCMb4AFNzUehcQ4=", 1570495102)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("DaLfz+KAzgSCRgwyq3XRV3C5Hs9jvGWj6yq3NWXz4vuMt/0QAktZfD4k1uj6kdJPvpurMEVKk24WDhCY", -542366815),
            S.d("ZCrjuPZlQTemaj9KwZg=", 1004594001),
            S.d("OIJDMxB3", 1108858450),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("qgY6UGAgJ0uHVM45MJT2ZEP1h2S3FMbUqlWJp4qd8o/0gmVtxP+yumrc70uGL2B0Zdge32sFEjpgjue+", 1713856830),
            S.d("r7UZaX2wgNm0k7YyfQJv1JQ1SAfy8HQTg9tw+CekePeuo8UK0hCv8ZsIWLSwDiE7o7jr8Q==", 2100249558),
            S.d("il1PKCeEBTw=", 1136725859),
            S.d("t7yWaYyi2GI6lS52JLPviZmhIhr0jDsvKT52q2kwzdihvKK/CJ0FNywVP+uySlsm", 268775540)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Ex/TIP0EZ2Tuk6qKXrZds/WVUMZkDwEsLrxZFEO9iN2AWXZXJEF9imG1R/Y6ppquxkJfwOZhmNDiyepT", -29778998),
            S.d("5oo8K/SHTtpR/4n6Izo=", -807420104),
            S.d("jJK+9X72", 1903552113),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("7ZP/nItlm+NgLA+C8XGbDlVr5/hJYnBq3iO/+VY/ex4ER05lwf1FOWwEidf4f1S6ijqST1UFKh4ISEth", -154384233),
            S.d("apGjRddLabRNiDnZNx4fYuhJ9fwhmyUqE64FN+qMitJHdo0+NIoOon3ciji9pGcuczU6Rw==", -578322386),
            S.d("rRTCMDIQ2jA=", 876644688),
            S.d("Dx+YqM84Gfx1MX9C/zX3T9gpxEYKnz/X6CxDg5OCKcaXyGcnXf1F3AYag7wFcw==", 650925726)
         )
      );
      var1.add(
         Hook.around(
               S.d("n8PtnSZ9stsM5gBTSXO2dtYnyVRsaOTkwFFdy4oUJ/QtjH293oEtiOugj5C2OxMADAaoBE3d5fmfSbM+", -1979195062),
               S.d("6fpqa9q9rGVn6Ppj/KVX1dFoFJ4tykaN", 418361269),
               S.d("Sjd33JYq", 1533183549),
               Hook.Kind.BEFORE_INVOKE,
               THIS,
               S.d("DflExiroA1qwxm7grWba/hSwtGOzyzmfun/RDbpRahNu2Ba+VyhElotlPdOIr8XyzBxzgDq6cqKFtPvD", -464458063),
               S.d("i6zjcnwGPmi/R7t9yhQuDvr6eL7L3UGam2N2Giu0ChlfDAGyzoIMBwdJgafH5LN/5CMrng==", 193475690),
               S.d("OhUU+q7+dH0=", 317187451),
               S.d("XnXaxqz1cgsjt70TvCSoCwRwv1rcJVoYyaDxeFnrtiY4FAfXzhD3QZS39S7SKAvk", 1128634291)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.around(
               S.d("wuVI9keF6fpZb1yIm8UZdZrHdNpz1tstINyg9sw913BQo4AdQjbXURmOABzjEzJylKwp7LdKo+urMqSZ", -1274806080),
               S.d("5r+SGNk72kFwhak/k3ZdEyenDj2/wciJ", -953978425),
               S.d("pzf1zdOT", -600163775),
               Hook.Kind.AFTER_INVOKE,
               THIS,
               S.d("Ga5HW3QRcqVvLHard+7qmAjrs4JiAFJZEAbTGS+1cLbwlKgsawyllq+2VLLDuu/8q5M7sYSsNDGe1IoG", -774965690),
               S.d("V0FMi8wbA5IqDd/YsohJND9hZKKbTXZvu7A8qN/ojUQW8yY4JH5Gn76ChvTtmsDcwLhMWw==", -1155482581),
               S.d("jCOcNA3Zodw=", -1967324152),
               S.d("vfR+BtLIt+ieZ1ieLvLsZViFccHcw1bKfv5y6GbNip+YMGUkDeGIY14lj5RMWg==", 288510336)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("MfQjZcmPD2O7HYvsZYU3AbwEQxsx49r0lO63a1WlfqCn/dXrB7VvMr5rQ+VJ1e/4qpEXMi9s57lnO2GKokKh2Sq5pqxnHEC3NU/GQqR+yHpe+US7", 2113231592),
            S.d("TePxHXr/wo4QtC/HVjg/6A==", -1394117940),
            S.d("sSdLtwP5", 612483019),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("X4rBzLG49vaVrwpy17lB+pvIGR8Gm+UBut8mrCNZ8l6ZkA==", 1489486784)
         )
      );
      var1.add(
         Hook.at(
            S.d("NEiCQ2TKei9kvVQcs6WN1JUUssvUySodadmiw7QwaicPfzlR4IFBszAm7DxzqjEpwb2mSlw032iXRzcZAuyouHGUOFEvp3fGLweMtq+WLyiKnhKm", 1841806512),
            S.d("1S6cAXgmnH3CnsdO2Kp3A+hqPHah69ZI0GZ7ZUTM/5SwsIQ5rjGXnMKuFw3HqA==", -1968538260),
            S.d("66vzHX0Q", -258645744),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("OhnUDZA3us+e5aBpFg+ale9YDhN7Lzje5mzREsnRayQGNumc3JhlcxvTRHK9aQ==", -430679511)
         )
      );
      var1.add(
         Hook.at(
               S.d("gcppY8LrwmxYY8vOUW6iF+/HxXFyCa+hc7V491IgAJ7GfyPTbn7uGtfpWc67chlJHPWvx2l5Ui7tke/sTz9vgBJvy+o6O75p9+G/nug6TpVzvqjh", -1359239459),
               S.d("vB+XOfLdGhUpnrhDSNGgs2zVdP9/BLsikKDf+uj69LC8S558EkxvXMYG", 1566602104),
               S.d("sF9bXyyi", -1404044585),
               Hook.Kind.VOID_HEAD,
               THIS,
               S.d("SyibxG37GWlNMU48F7QFelKEotps61YeGzfpb2zdFLdAAi+3Ho2lcg==", -1069944998)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.at(
               S.d("CC/gEsS/7Qv7DIMPAF0YwgKHHoQNkSCh7jDPrCtzWNKFntCiL7ZQtqVQIar8RNZVEwexdHSS266hx13lOlRmlKS0dNj47z+JSnl849bCNYTL+04w", 1862036249),
               S.d("cnlPuBl3FA1rK24ViUSHVuHXIExdxNh56/biqLETX8yDVG9p80XSLqF9", 167094771),
               S.d("NMl12ikQ", -1242546938),
               Hook.Kind.VOID_RETURN,
               THIS,
               S.d("wSkd6JcyBGIQ42sJRdSVSVbbsfeF9hN9S2XMcUSLITjVxPH9", 801442169)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("ghPb4d+lx8l9eiAnCBvJCZ99a0PL/Y/zjv3hdycq0ks0tU6PJT77prVw/Xq4OBUN0ArNoR02vdhvRxIPi4ZJ/pUumL/HUuH7vLHh2n9rhWhcH0GU", -1757105151),
               S.d("e38GIg7cOtDWrRWYExLI+CNfM0jm61OZ0AkcNSu3NbTSQ8joCU9wn4ib", -423481938),
               S.d("YZgK/naH", 1855042704),
               S.d("8hujjJw7mfkfuML6Faq+qFcjAV3nXLYDaOxoj27+VCDkzvy37Rcp50ikokDy5HfibYDTMxYSqIPujPTukc4loiipRaErWfZ+oC04SOGFm00bvCPB", 232161674),
               S.d("W2fRb1YaW6PcaC8/c01pyuAUxVW5wA==", -144688156),
               S.d("xQE=", -1658278729),
               S.d("F7/dE3JA7x36/zDSnJ2Yvw==", -544970284)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("pVxVsbSoRxR9Qr2ios8Bt4TqjlBYEarAdM9WHH3BMEfsCCjZgwhV/ZdF15GoeYUqqPSI2BiZSGoLrhr5Nb6Oy4RPlP1wniCu5wsj48btUarVwOfz", -1649423356),
               S.d("odo5enD8YsuuwWUT9TzRBABkyZZvzTbyXE6rTWf6gTFJpsvFwKJjvOJE", 931900362),
               S.d("T/sIGvD6", 699794190),
               S.d("NMDvreqLUbzMGTHutgopKudFtTUL9omQnaF2vZPA2aH3hZqTkEom7ACA1rG8UfwWsTIX3qXdDsq9BfEqUEmhT5teEkWHdzGoNMzwZeILoviR2hEs", -300580542),
               S.d("hvn05yx/MXInw7+obSRExmd9pf1pFpGIR0U=", 685946529),
               S.d("LWc=", 2042947256),
               S.d("pgkshMTay0oWAfgx9E4qS+Fg/e4=", 1851809438)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("2rX7JUjw09Fye0cSqsF/lh06Ra3jluqOMzUakFnsj/IG0QhWtw+oVG7p7BRGrrAHBgfwiFX2", 397328964),
            S.d("7feHmkdic/PFX1x9mQ+J/CUpYdk=", 2115940213),
            S.d("Ywmnb/bp8C1lA10U", -1552005838),
            S.d("+lFm+6DbLPb5/4wBLmoT1BaFu+42rFjfvUqUXsyLFp4X0H18LmUNlSjZMVzG+a0y1Fwr+haO", -251646357),
            S.d("XbdiNlDsAEDVZtsDXP0A+qsDu8WlKQ==", -835901350),
            S.d("fgA=", 228780354),
            S.d("yuBJsh9IJhLO386adDLy5Cjg4ZFO/xdH14M=", 1548453121)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("/7/Uj0dLm6iwkqqCBv7B7Qg4Lr4uc/NkW7Ez5KuKCi1eUDcBTIyTkz8jluSS3ivbwmy9GXR3MTe4TLFrLJyvaQX6OFnIDsGB4M4=", -1425256185),
            S.d("ZCA0NDCAxOU=", 1739383431),
            S.d("yYznULJo", 1925050634),
            S.d("506dh7O49eulMPOOu7yOsGUUptb/+L/sb+L/QONTDbXCpOAskTlVra4Ez/ggm0BIOAIAb3t4gdK16eIKaMKvjKc5jSEK/T6ar9w=", 1980199222),
            S.d("+md8V5hD5/mkLOa7J2MIZJ6dHJtd4g==", -1840892342),
            S.d("Kzc=", 537617643),
            S.d("ru3EeWJaLtKlXBUemzY=", 1865976036)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("7+LWDKcrSKDK/3SCSDWAMVJFAQj/363ERn77oG8y2eJ0JHtij6X033sob2gd9wbWtlkounMBl5K6ZV5OUyUeFGi2GzEoCdJImkI=", -1923250578),
            S.d("BphYjyNBbypIVLr6LE+6VtUU+FteZzTUfrBT7g==", 60418113),
            S.d("ysZCyUP4", -1153011535),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("ggrJZ9naSsoekw+Jr8RdGKaldzCwo+MHtJpwlWM27BM6dVB4iI/Iah3PcEhTM7KfFE8uevLa4Xntfd9pBS/0rD/uzm3P/1prUBU=", 1829952531),
            S.d("riio3uBom4g=", -1634527402),
            S.d("4jHkvzXW", -180277402),
            S.d("IX2z0ZX+NUsxDwnst33O1C7SnY8=", -387369430)
         )
      );
      var1.add(
         Hook.at(
            S.d("q8CAbGtFewjz7JfmK5pG955yakXkHLnvOy2mCz8lCSLwyZcyPbWNdDCoU3c5Ytb7Ty4mllOEHQn4d3sEpvNbp7+D+TXIibowJ40=", -1848090540),
            S.d("lajlmYKi5fs=", 773830001),
            S.d("3/ZcAaHU", -1166522863),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("nFjcs5AbtFM9/1MX5RXbSPwYtFCzNhmPCjOWS9voYf8=", -131664582)
         )
      );
      var1.add(
         Hook.at(
            S.d("vWheFU7hwhrnUSoUaTKpfUXpEZVO/pj8FrgSPUk7lDQu6JoW6tl22W6vuHR2Z32G9u+CAFTZXusKkMW3KhInyF97VHA6Lc/nozw=", -297797514),
            S.d("YY2PsdR45+O7jeISPtJIqV9DLCQyoxFRH7jGl6EK6pOuyP4rRkVKcJnD", -1487085031),
            S.d("KoCw8ImMVh9dsw==", -721039569),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("mxMRzox0k/lXurYuD4EfBMLaTXTX5254jwo=", -1135296526)
         )
      );
      var1.add(
         Hook.at(
            S.d("eeh6TKM67n5dg8HroLfK/PGZ4de5m4r6Oikgy/9VUeR5SSOlGWkn8ukztk0HKZxwXuuUPOlyqtihres1TBQev9oJfrBFV/NL3HM=", -770495440),
            S.d("hKeWxlbyEFApekbWhQeKJVN49s6ZLp40o6cPLgX7lTqKK9cQ1jo7s+ae", 563170242),
            S.d("TplXWwtKftnwzA==", 1723794480),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("6V8u7AtGIyi9M0wjt/OhbcPQ/Nt0S1TF3XpWqg==", -1737866370)
         )
      );
      var1.add(
         Hook.at(
            S.d("a4irgTx37XbbPCxr8KAJw6Zn2uUpnW+KtzgQ+hqqgcrrazCr8/lF7sudSjN6C/rSpSgdeuwl+/fhg1fUWCg1yq5I4TyPs0zXdIUBwPcbDExBcVDO6Yo=", 1353746734),
            S.d("g98vGUqnD0xOtKcmyeo7F84eGDeWSgwFpufIrRDM01BD3TaKl+liotKG", -988013690),
            S.d("mWkSRuSb", 441208389),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("nJny2pJlA1RONcPZl3UrqxgqOUGh857AKmCxe665", -1874085055)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "HPBYqI0Ojvw4bIG5tBWB56Txe/smqZpKdCr3RMo+KulbM0/j9LG9DS0kOnvxET4V/WytixSGqlbO9CU/Q1dKv8Y9iPf+0MkTI2v+FCjjDrh2/SQfcRa7CHiFP3WRZ2afV28=",
               1797947756
            ),
            S.d("c3E6pNoeq1c2sp0Xf2qR5u5TFzACIy+O3CAWNw==", 1137252061),
            S.d("MImVlTtCVc7hrvyMdMXJS4dbGFIXNbbFHQmvuOi7HY43klFkJlRCuq/PTY2srb5ECelOFPjJL4bLNT2z6Ous08Mw", 234995403),
            ARG1,
            S.d("uy3VtZxOd3iYo/8AIMb8I6BdVMT4sRekoGTfJQ==", 1713205822)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "M+iw6HMpezu1enS8X6kG75JcHfsDb9aacFdMLsKYQtkIfRy+rbnuCeBwL0tBrUgiWDTgiflmKe0lj6oGe4rNWrLkqRiyPNaNGPgv37OPpP0LqR7X4MLWqfGy8Jif6OCxOjI=",
               -1824171321
            ),
            S.d("7hPA7TB2y0aPjlNCvgAgNaaWpn90gJn2ZA3h8N1TouDygwueSg/JQQ==", -123823701),
            S.d(
               "u5quDbelPzxtTMjP8fgVWda+oHOXuFocpdvTVbbo/qPAMuNQjFoykZCgqNQpEn9Suabej5E2nMavyPxWRcMsjRRqocDMsCODIwXE41xxumnF8jzMBNdL4Fn92hMfCLUmbI+ZUO9yjRoD8Fz/gEr1Stw479z8VOaCpUPeOg==",
               1625430786
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("LN/1ycO40s3tOmrpKymNwMlBNbu8OmiZA6fvxQeh", 1124300473)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "d+ZgtMnlNleXDgpx5mFfJxnREaI5AHa3jaJeED0M7c/pt4jzhWtzvT/Oxw7LsmcNyyGNeRLVcJiTT8/GJKqpyOStfsU0BarGVypMIjeed77Wch/7Ngzdivpk1C9Jt8h3/kg=",
               -1817443375
            ),
            S.d("aiPPgJbpo8AiFtmUJsoi7D3J+A3qGPofcCv59F8Y8+vd2g==", 1224911999),
            S.d(
               "OSx0xevmid0UQI89h8cGbC3+on7UgN3FkpajUXUnClk4ZwG0ox8A5Jmj5aTewonxKvfCQKyGociCiTmjhG10WY7ZLZuoaQsFSWc5HvmVNOj/3xIkbzP+md6QC54mmw0n9U5TUfjTKNYGWdX5rGHRDs3yOQz3yQ==",
               1612345090
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("LxXd3HYSlD61JDDIB5qS/iLm", 733373469)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "F7uzNqX7rZKwmzcZfQFH1IrTAkmRcamMMetAT71U/qNsZYkKbliXJEGhZKqIX3emxOzCBXG1VEgC93kOxkGCkFJMUNkgRspT8JXIEeTQoEQBGQXCYYDpjC0gfP7+d54pMVY=",
               -1227038236
            ),
            S.d("CMjSDIXrqSv8Qzo6VbI3HL+FdbVmi9IZyRp9o7yNhEqTQoBYkvfLe0Xt", 1260698393),
            S.d(
               "37lKQA58I6Q6IVxKbvcOLyRcnIqSLIKdKUzu1n4DyexzaG8AF88iQEXXFW5TJEZ4WVpF1n5244did5bJld3f8UOOVNi1lAGoPkCjWUYnpYp44K2oSUg9nlVMZaN/8dFzx8tjBb8ggpAvfxPFuatUSbrloj05/j4hL2mAQRP2",
               363813870
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("WkTG+PcmET1N/quROgSBvzKN", -1535088864)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "Om5j6Hm6+3dr/6V8Xs9Z7CIH60MC9pD8rtMjxCgTmE0vUSaTJwnUWhMH2Qh/PMF1yDZgJEWoy8EF1azKhj5a4KZj69KUnQ0br9qxtVqtVAkOqHlHe4QCHcKr37PS1yMOBgg=",
               -187896711
            ),
            S.d("A+HmhT/eGRqaKxpxgMn1z8YLmI0ByURZaKEdRHKvvYHbblx9VsOso/Dtxi0CD1i0", -932335827),
            S.d(
               "p4prr76nTxRHrLWhFDjL3UgfIv47zvE/C2F2I2QnsovrQYAmiJK2iwRvHCUCxpObONSkrlavPNXJe3VuFXUcXOUAqWhvN4FM602NFkq8Y/YsDprA2+cnRiSwxQZaIqDynnQKIOgZh+8w5GJtzPA4BLECAIyWZLn5vLpvHOsd5VQtkWBS",
               -1359702679
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("QR4qMVHP5BngJHwYdPijDR07/xDcOFzLjfmjxA==", -339484635)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "+Pd1B6Uyk0tJuESdsLKwZhci7Lhq7BAJNgP7csp0nN5AKXfRS2Vhorl98Jhb5jpLshp6MCR7rGDvNh6AbGT7FIR7k9KBsdLaj5XS1waF+9tUEQIXWKk4xefrSGa+iLFl8Lc=",
               1079028154
            ),
            S.d("iYSx/m+lLQDuWtDY3HG2nMtWFqMZCnnfzVNk4a89gZwUbssSO+g=", -1232047258),
            S.d(
               "HSt88oDlY1mZZIPUu/pk59Zv3nJguvPSSa/mpuWSISkIRlH4OwozrGcNk/YDTn7SS0fjDrypVHcK6ZteiZlvYzeimTpPhNtyUUkuDeTBkPydwOGR+Nqxc3casbFCziboNVRU0LEg1RLlViVRFFadJZWfnTBmDKpxN2E=",
               502940232
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("GBtvscBE0fPxCvpleqWJeN0I8gnlhLKE+b4oGQ==", 945768416)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "0/69GJOuSu4BPRTD4tE55cHLzsaf+v2Up9LMoaaGnlcOH5dLbSBG5w58rV1ABRYfmDcUUOvYUpkgcY0qaUmm+HlF/xHDAu86DshlpsR0iSoQno12T0skup7YPElHhjf13uI=",
               -700456875
            ),
            S.d("yN3BmvzWXEDzxll/uiyfXix3Z84Oh8siSyhAepOwRMFJZA==", -1024384339),
            S.d(
               "p7LHMUPX7qvvtdkQxYgtPCo9rnUcpbbkJnjIU/pGO/Oh3gyNUb93GwxlZ5d7OxWPqUg/rljql4VSY7neDossmZ3TzOFCGcYd16jSgIGdVWHpzYL90OznU6XIyqGu1jqAfzPYsJmuzoSguxLomLvL9FzBpl1gKQ==",
               -1281149815
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("MGcaOWrKu1MyBd2uMJlwfR/jdT5dxw==", 2019047999)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "b1ZY1DjxF74VZasN6UWDoC/zwl/iZ/Os7f026bHKxV7m8ul2a1pM4ezQWHycD5WbYYmeQzoE5Cw3weXLmc7oLN6WVSAGd/3yc+JeY5I9lO4ENJ/BpAPE2BvTZQfaDNcLNRQ=",
               -633204078
            ),
            S.d("YP9PNEvIoaW5h449tjmuErCsmAThBAy4TNRKPCnjHV5Tadb+f13akVwTpv4=", -1699125334),
            S.d(
               "yIhz2N3Yfhq4gjs3UvLM3DfxKxgdJ54vSesfiaZfPV9NHGw+yPE3V76ubKnhuIC0AH9/LMsqSGBeiW7vmarsO78zNQI1x3LlkXpjtVWgKBV4muyIN+8th+3qkEC4IRr6vH5r+R2FdukdKNk+5oHTHIiY+ZtRVhSZhMMeQuCcuLU=",
               -1546507132
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("1K/6hHf1zMzG01Wo+NyT/1QYN2xySg==", 1316080520)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("mC9QPcXu28AiE0l9l0xh4pj/ybPVkx6JnypRc11PNb1SwdGmxocsspJelBjOG+OLkSxOkF3YFR5kELHzvNx/JgerSTFoZr9y", 360650407),
            S.d("CIERYKoPDbygjjMYh/r64172LjTZ1j+2", 173330570),
            S.d(
               "71dp3bgE7AHOuquh8w7nLoAn7d4kV/+VzeydyCvd7PiVUVytQ7UwcIlvIzyYt+FOKYphRbRDzZIS1FR3q+JpDl77OmTofQrfPXVqLJvgESLdG18ulc0M7ULgJUDqn6Yok1bjxKVPQOGY8eOU0jZqFViH7KQ9d2B899WpYuUjyoZZAO8FbH7ujwhKt80d4koflRw=",
               1363909472
            ),
            THIS_ARG2,
            S.d("nURLWkn0h/FiFBZhG24=", 284199870)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "8NO1qHbQ6G0xRKl53lyoxcKF8RLZqmpPcmH5+Q0iczqDWkb6IARXhTrj/VLfa23RbCw0AWLiajG1C9jGp8Ao2AsWPCqRDiE9mtG061SXcujNuaGAibDu+rS1IOP20cdF3ss=",
               1666211914
            ),
            S.d("RAS1+nZ3A+PSTY99tbRy3LedYkc=", -1183311102),
            S.d(
               "Sv7Cu+KIF/f1RW7RETUFC4r+ROE9nGbkJ10pt5XfatdlvAmSVtORuctPQiGKP/lVTmytWfIO/kgRNQ9MHOjW+TJLMC55TNix5pV8NrUTZNTeKDWfJmtNEwW30RI4JDEEcdI4ql36QJM=",
               1993119943
            ),
            ARG1,
            S.d("aDllBYzeCxc=", -2096047031)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "Y4Gq1BX1ZHWuRZzfPE8WHBtWTubb42ZVit6/4oEDqUKJ0VkZx3EsfT7r53TvdLS+GL48kf5mrnR34IYVAGD1jogS8ZPbs6WY5DplXYy4CPF3tqliqcAQCJ6qFZCA5DhYyeI=",
               616877960
            ),
            S.d("wisKgKlAeQlsNE4Jr+/5OhVDvJJfl8cy", 1233304724),
            S.d("qN6EHNJHwwbwoDSdjPiwddy7ikQPAjcoYWlA9ghBhXggCYXCgzsdMxNQojupplCxrPgBTaKJUrwOV2P1uQuDxSG2bDP9CdDZXcvsdA==", 1303314397),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("qmwtOdCCpu66eauX6A5dmkPY/N4=", 64650197)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "3iXXVIsBICtNbKjISJiGcodRU5K4Kx5D/gbjCO8TDb8Hsh8lRXS3gUh1hebV7pmcLYCP2yYTnrvqEDcy7XqfFvMxUODA+OxCMsmgYjzLpVhdrgnqOnbh8mTAeOTICWT3bZ83DZWs",
               -292415275
            ),
            S.d("BxuqrnAzPgE26DPKEF7oRgL9RPNrSh7B", -1824904431),
            S.d(
               "sQxCa65e431mPJu6JgXW1EKvGu9KZenG7RbKv7j6oVRj8JPZWB12f7JCrxwA6zi9I8RerQ3d5LpCQAFtndwNMJjMjWQFS/0Q4G0wYP0ao+WEh526+If0bYdZF4Jbl0nIafeNEJOkVZDvxowzfFTlBVjEc7PWZRBIJY/ZUYTlPFDV3vB1cH3SF1Wwun/QAPEF1Mw0Vg==",
               1803413357
            ),
            ARG1_ARG2,
            S.d("wiF6QCdXeYqcyjGF", 843476089)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "gTjbYtezupWz7s7Q6wTJ0HCoYxKgRnbIy4gCkD9L3jfOYGovZLq6sHffhqmTz/RhIPyuew1jryPBjxxz7S1w9uh7g12XiJ+Om42nAJWps1L4eRV/wQNwoVnFSW0NhN1IYHHbc6u/",
               -617866653
            ),
            S.d("I/JA6J7t7ptqEeTGThwCTqQrJEg=", 315795806),
            S.d(
               "TPleje9c6Y6sR+WoL3hKJghOr0LmbQjxkOc7X6YVCJXZhQbTlP+czhGpnxrYFOWlCkSPQIw3rXkLJWsNwdSYDFPSbu7Pk/R/2JJiRNGP/l/0oW42uY8w2EkmxuEjZ62E27QIbKfACZ6JzWiPIDjylnDRCFSFNDzsPORE+YsN",
               1717365093
            ),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("MxOoUkjoLaLCxt0jVLeAOw==", 777689116)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "GwEkL5defFjYRbR4AzeoQJmML8lzodCx17FWVzrnh9cY488GWsNbo6yM4TJwRmjma+rxiqACkrqExHQYdF7dp+Xfkg2mvzuL7NodG1M9fWsgoRbvw3nF/EQYhojCq15eVKtjKcEx",
               1567339190
            ),
            S.d("50EeIBSb2L+Pgtc91+iEbHZ2HojrzrPohkNLhjOkmurcTFrhgg9qlQ==", -1506698118),
            S.d(
               "6oWw6EGKizureLkSTMJqSkG3LC/4uMBFyzERFwPQYmS9iQUhzA3w+hOf+7FF2MQ6T55C0xW08xBH2daNxGgHCo7RrPwy2xVWktxvoy6ZvrCr4XrlS9ZcXOBgM33roALz2KhTsbEXHSZywmFLwp1Lvrb267xLW3AtzyZAnk9I",
               1196944772
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("FtXgxw2Qd8KZaWY1", -349120748)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "AKC5TKF3/ifLiynhRm8SfsYsXzS8MmojBdckBjYcZAQQIopEBVQa8CWJX/s6OJ11zu81BjgqzN9nXdGx+PWmnwh1hXTd1TiMiDQ5QBk9IoRyDNusI9Cyf+kWXiFo5h1rfsxO3nDr+DCtgeKQ0KdkJdEK",
               -726406024
            ),
            S.d("YVvhhVnT/xY8Kl/BDDQHVQ==", 1167174847),
            S.d("lPje2JG3jO53+R+GjvPZkCM+Vq9BWMbrzROilQRxNYwm1DStn13GuHRk+IiCUNTz2/Ol/48u7yFByaGR8hUKG2n7/MIin+3mNFC92AHhbhVSWib+P0/H0+uDKgNQAg==", 1087925073),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("NmZURrwj3WB4IhphlxaQxiM03L17BEEh", -1659552497)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "xUsf2qz4hrnemtze54prj2+zJbc+pvt6HI/H5TNFsQS8IPDknA7ZeQItIdZHIE7JXwvCv3fUNw5gItJ/JGAYMVFkqD50N2zCZhSWQdIv0nCe7blv3pn8g3EhPx40jme42hSwo0aNFShHEmoEHH4BL6Nd",
               1126011785
            ),
            S.d("HMWd7H4AXcdDz+jWVSlHhg==", -2106509465),
            S.d("wvStLO8MYYG3+fAt7eeM5QkQ4lv+DLBAWxP1oKYX5kVZnHQDqP+NLfKg0mkZeH7yJhY0NMC/MzOTJUILVDkQfI5DzL51ti3betfpUkNpOEIuAynmX7huIBqAgkDilQ==", 299390798),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("YFR6Ja8m5R2PsQBN7pHAskAklfiJ0A==", 2067910710)
         )
      );
      String[][] var2 = new String[][]{
         {S.d("0LTRHkE9FlyWlqHDXoEBkdtfqnaCa2vIMUg=", 2115929946), S.d("jT3q5+7OOPcipjoR3jQ=", 1345836113)},
         {S.d("n1/MNTNmQxCqZpOCW4fzZm6/l6v9l0RMoLncPgu/29DStg==", 1933193070), S.d("OPan7WPuS2E9EcPfUkCtGIytGWPRoQ==", 2088504975)},
         {S.d("ndbdHNznvaikg3QJjpyMCzXBt5pSaAA2eVNhRH1v", -1281139077), S.d("KS67ffyOboS30Uh+ORJtGHna", -578292731)},
         {S.d("0qtaUQ1HIiEGJV7fUvpaI0Ce/Vvh4EdV5rf5xsb5uoAtsZ2t0Pg=", 389077699), S.d("g3KYRqbNI1FGvgQ7jPF+h/kBEJM6rPDwIkg=", -1153768030)},
         {S.d("7Cqk5P/WVBghPeVuvSlccbWt9DGTuKK6GpVw33h4", -1377357967), S.d("yc4+NJlfQX3dWH0Veqpz1xxx", 1358813685)},
         {S.d("GgCO0tCbDBtduwCWY+/cegZNfbSOyQDNkki7t2kQNVADXxi/Wsg=", 1243172987), S.d("8XIbE4At5VbJOVs5ztwkimaXSRhBERuB7O0=", -12451745)}
      };

      for (String[] var6 : var2) {
         var1.add(
            Hook.fieldRedirect(
               S.d(
                  "7nO0P0ZAo5GuF9BOaOXqZd8qRtOJbx1WQzOJVy1dA7DiV9M4asYJM2IKGrtRDDxEeMYq7E59wbHwvRxLY+SCu3TRVU3kYYAfambJFMVeQakvEWJPidezbP7rcEslH9JBTO0fl6ZuoIxqMGkQsoyKlN1l",
                  2025755341
               ),
               S.d("5j5rl63Hnq+fDXLS7I0OJg==", -798132475),
               S.d(
                  "Ne04lF82GuERg4+8E+9R6V+CZVFZB06lkeZdEt1VQk/31ieGytWzk0Iz/TOjVTz4hCisEnzUQJwNnJu416HfrJSzpZezIGxFv2xtPnPr6siklgX9Y2CTipyP4bwgcw==",
                  -2083309043
               ),
               S.d("SWvpBCsAzhu4/MaaTKUmsu8kTLRkiq+ZIgsIYnjFWFlCDcjGzSQaU92SQ93xSoR32dj6TBO6l0T0vbIBt4wbXbPYGS92qEW6wmM=", -502689986),
               var6[0],
               S.d("NCU=", -657968519),
               var6[1]
            )
         );
      }

      var1.add(
         Hook.cancel(
            S.d(
               "AWxbZ6i+wSav5HOwDt1SkLLKZh5paR29kRtLE7XqjhA8Xw9I7Rl9fADaemzTfMGDXKWaMiWPPbnGALAm7WuoEzjXlxJtyBC4uczQ+hyZFzUX6+8yK+n2np0MRX293ngDZBN2ERa+yUO4sYnI+hPuE78p",
               -624629683
            ),
            S.d("qhyPsTmPetTOCI9vyK+2K8rxwKg=", -3865426),
            S.d("obTrDeCdRfSJPcQRFtR1MAn1j5uO+5dz51EEDYkUVhbuymQ545RXCB4/ychsHqnAoe5hpl/xTsUiY9ryJWiLVXoc2zgItUi7F1DXryuoZvxhMB38OzVU2zHU", -552079704),
            ARG1,
            S.d("D8swwphFwc8XDGdYavNzRg==", -381257131)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("zB1jy4uVXgLPV71Jh9xTtuN1elsdTojwtpPF2EPQDPSyVBsHmSUfOPSMqaE+0L4MlfnWgESO53CAUtVNlrmkR59U64poT2JBgqodeeUzJqUhG8yT+yxIng==", 852598301),
            S.d("654q9KhMTy7GGIDuSkzUkoD/2h2G/0pbvKVEJZkgScU=", 1133188618),
            S.d("5U61d/AXZl8=", -1008414827),
            NONE,
            S.d("kxSpBlb0SObLx1gfdRk=", -2054472191)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("wPareX/8Zk0dMoKla2isrwHzKPqI8ibHGHxRnbTSGGX8r5+aXEdHFq4afVmYOQdtAoElxTapXN6l0v+pVJpQ6xs084zULS3PMfZGTLskCJVbpMR7jDNLuw==", 813854529),
            S.d("/lNA9PUecakF/+zk1vxRe58EemRJ/rM2", -803661776),
            S.d("Np4DxFx0P9c=", -1573665163),
            S.d("53mWcWHWFQPJrE+173Ge89GW/79w5PUYPJ8OOD3Yb7YDus2vjqVck5icADZfn0GjEV5ktySY2nvArsV9kEfBYFYtpomPZPyLLzLFzG3/", 1209493500),
            S.d("3hlF2p3duyUB0lJe", -1759437691),
            S.d("JdMy5rjn5GxP9zEGJYMKbzm+6aSu1naJeMP3w38pqgCooCIPTWBp3H80zU5S+nmi6vU=", -1173385011),
            S.d("mDePG/uTpyMePdUh7cG7IMkp", 240018515)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("/h8/2y/G1g6nJD6tS44KF/2MMHlRgXlQ7q9S5Km6Xw9KeWF1MdVpJO6AVvq50Himit0JunN2tGBEHhAiuYHKwWHc3dsqV6wPl87qhrZ/tvqBJVyrHf5jrw==", -1591867923),
            S.d("eAlfR/j8Zl+W6YnJhkvqy3AruyY9WcLLwyU=", 497158267),
            S.d("/klcWPJBUmdu42qfZZuHC2qELKNVKB/YcHZjbFVLAa2SMICJvYyh4gR2T4lwrmIz6FQkqNzfIng+c1X1iRDALw==", -1284032612),
            NONE,
            S.d("WY6p4HkTfNjHYGBtcFnZqzyP", -563855816)
         )
      );
      var1.add(
         Hook.at(
            S.d("qFDA3TUISvbOLhjKUdp8prFDcHt+kP4T62+vyncOUgIJV198z94SFr7uiwqxdaJB2ezGw2T0fktdhQpjQNIvR5W1ZqBM1BWDS1Iam2EDlSm36YG9", 557532737),
            S.d("vQ4nC26xAdMIZkJIo1wB2JlCxadd6LxDIV0in/ZWLYl9J9y+GqZ7Fq/94UdIPg==", -1026480261),
            S.d("5OS3N+JeiKY=", -29966308),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("qonNjKMLHOZJBhrzIsCGYC0v828pI1svpORGauhev0E=", 1138329293)
         )
      );
      var1.add(
         Hook.at(
            S.d("EBiZpfQTDRwRziHP3yLzna3E5i2Rd72XQnNBTeVs/T5BfDcSRvfvUWw72eDuWlXkYj6rouETgFiJPIeG2vS/7C0r9bwjxaohprEcMuuQY7EbDZCt", -1188742411),
            S.d("IDap+yCZCK3sjuvnkEFrsahBvwOoW8EUGx5xWr4yOFDvnddJ7Dm/UqaYQm7+TQ==", 772762602),
            S.d("LQGjV0KsOwE=", -1834022268),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("aZuyUya8LTF/nHnk16GtQ6C0oW2xmDotiMuaWA==", 1219698243)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("EXsfozNgZGgSpzaCkcVRFL6FC1Yj9V0Sx1yfiWlRZxyUz8JWYG/NJtQfMGeHQa1hUjTNqUY/iUlTHqZjAvTOv9ry+jovciaPLYnA5ug8zJS2jU45OTJjtZU5IpFwgg==", -1792707148),
            S.d("nCnLYQUjqzUeU+beRG+kjaqRrsal1OnZFY8heGAjKTg=", -1631309121),
            S.d("U9/djJP0vJByl8aFxNFbAxi01tnu24Zv2dD5o1qbbekOWu4Qr56gCFCYLKPs0aZPQehWq6tVrwwWToOBPMenZUyXbs/YW9gB", 2083844084),
            new int[]{0, 1, 2, 3, 4},
            S.d("4SODGHVJWt/iMFGlI8eVL5ZGRmNyLuCCXS9ahQ==", -187089801)
         )
      );
      var1.add(
         Hook.at(
            S.d("MY2qNm48Ybh3Q63LlaADDBY4/KPihaM/JDC3qdRs73T5lCHTBk6WqfN9UtkEUjUMCSDNeT6WTa3qI3yB187SzsUsxnQy9cXa9Gq9tL9Vkm70jIOwzykRksA8ove2Sg==", -259534556),
            S.d("7Jwv1pgbBL8t0UeTapYiPNrgEcSmNOq1oopgCFUkC+E=", -321227709),
            S.d("1OMqT5qqxSl1PrE+qb3QCcKeT6M+tyXdfaIReM0NZbP2RV4q3Mw5j+5M3BkhxnvmF4v5AKIexIbWpY2sOX4hfxdqcqtHPzWt", 1960779244),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("L+xiwF9NzBQVlSCFGhZ/zmkKuJe9LX+2xjzu4bxuRhI=", 2128091472)
         )
      );
      var1.add(
         Hook.at(
            S.d("NxR40D3yMCr+PSlaJoip8Y5W6S7Qf/DmHTOOiDuZK6m/J/ftC+wg39Nhj8ADZU789cJrYG/s0BaKUc1P6uQcl/iQB8zVwD3Hm7MG1WJT3SaXuWEWW5lKb3Z0W2p2Wg==", -484705412),
            S.d("lT/WXd3hviPijS0x48ojoibeAaY=", -2082882281),
            S.d("GsTLP6o8PT4Z4sS3", 1183954177),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("V2VRrRiKySiFtVQjFaztK4qx37yuDJC7toLUo/+IO5mhzw==", 1951938411)
         )
      );
      var1.add(
         Hook.at(
            S.d("4FCuNh6docUGMdnQ9F8PevIGemPsrYcePyhTHcVhQJy5Zd71xdR8NJlMmE4M3rFje+mwgm4slIQJom4kXHnCU5cAJ0Y=", -1230203303),
            S.d("SwXVDGeRgqdZKNjY8MpFQFWHIXmsnrghi8qVyl/yM68=", -56151173),
            S.d("SwJp6fEB", 2140708557),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("v2N0i2XPBjfcmxWWgrbSXJUxNQuQiVexiexYZMJ7a4Q=", 503198970)
         )
      );
      var1.add(
         Hook.at(
            S.d("an/e3G+I+dwkGafjokNN8g613988/nXCEIqvXwDICkS0m0ZBETJxQRc/0Ic6ydj37ww/zrs4r0fm0oURtg6fyt0cdWg=", -853016622),
            S.d("bRDm3HwQiybEbuXYxEr8B/KO+n7nBEF/Jft27eLHt3kC8F2wDcY=", 2012949709),
            S.d("ykGX4218", -390279385),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("8YfCYQ5TUNtnmgAcfFu1ViKTVGLCNfUx3apXeXUd5u2kDOb6jqw=", 318523113)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("TvlZ8hxaBj5tfmmxjF18SfaT+eyV6pD1pFipgnl/fqPtTiKV3llTprBza2E1qIPPoAg1GmzEn6TfKmMmK+3m5iqqiWzRxZQY0II=", -412870455),
            S.d("4UWEEzCsP2/n8xFO+KNckeL7lyDciBv+J+RS7bS1OQx1yA==", 1364989774),
            S.d("4UwwJ4C6hph1zdCkENme4RDcQqWP3+e8K6PuSgIYD7gg9lVAbAAWAoFA0g4=", -1596988269),
            1,
            S.d("xakcVbgWWlQPyutLDItKaYVVF9xpd2tTUCju6HiMGCdaeJOa", -392314303),
            S.d("mWo819OyX2V/qfLz7mZ5Fw==", -1591239548)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("rKftizUe5N03826Qptp0r78dYiClloAv+g2h45QsVB/PU2MH8nurLs6jUUU7AOxFeGNvvGkItwrNSX8OXGJWwp3+Ntbu46qrgBY=", 1748483116),
            S.d("t8tS5vDLl8xBHbUb28gbXoPk1/LcjMyop8WICQ==", 1097653244),
            S.d("l5amjROwcb494S0P7kkaYr1K/rVUkg5x2C9Pw/2PmiP0oaN7fjpUczhv", -1145612335),
            1,
            S.d("dxmpIdq0kqRmwkyrk/0KOZvUFsyloIyyyeFu3Bhlwx0UNR9R", -21439109),
            S.d("/Zvuk3A8bNIShIkVjW1gJA==", -1900012100)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("3VTXZa4k+msf30OOpPGs55by2CsJ1uY63RBQOzOs2teaCMqjbQmqAknkMKtr/55yoLrGOTElEXNU1zVC9J3c8KFcEl4=", 1633930144),
            S.d("ttMsXmBecLeB1m27CXNxFmyMeqVlZBnr", 1936516618),
            S.d("bgtsB+zoNa0CfiEJ9Rqa70YfCfvkE5YX9zKdCwhye5twQ21ilyp7pEV1KBvXQdffhCkX56AV6dXdCeD7PzazQ61EWFMZtb2mdRXg+9qFDtRAgDnnQUp8/LV2arK2pw==", -874841229),
            S.d("dEPu0SU+ni/YX7upco6z0UM1gOkE+L8PvS1B5Xyhc/CbKGLnIDd38W39kbAg3uSTWDQKhYpGv1f2v5vCZCssJ6PlR2+VqkCWErv7vM/Z/wOcgMKK", -1396607482),
            S.d("LGBKGks0F87wu9aZdYFOHIKJlRrE3bzzJkfou4O6", -969811637),
            S.d("vF0=", -1469577941),
            S.d("HIn4+rpfwLvZGk7+cZa3UA==", 2032133835)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("OihoZAh8aBMCoFalS55U5wxBC5u3IFFZPNvwzmqH9/jk5sb3lzcmkkgOPX9Evn9M0NeWJV6QNEoJGwnTcL1bZR9kpRo=", -1812260474),
            S.d("4IOumEeNUCJk/cmkDZ6uglpDWKtCxUBn", -1371152441),
            S.d("poUuAtIKnqndW3bGowEtNx0vlkcemt2aj9QA8P5znWFZHrbj6unqpmALRx+In4z8q3zNoNqr1o3DwrrhRkTmSvIw5J3JbPYdApp//XVCHP54EksmSxwrvJb/Br3W2w==", 262713757),
            S.d("8xntjy7L/VmrXDHfVmaLG+4HZEsM0bZoXRNTIe5DZ4xbcuM6LAEcICkdEFLXq0gONw6LHh4lt071BBUV0m99hyqbEzitHQbjpEfvZ8bGXUZP4L5C", -603536107),
            S.d("/vR0P5PsaUk9TP+oMvDl4M4sXcc=", 735920689),
            S.d("Pjg=", -1796900974),
            S.d("dv6e+L9LF413UlNddaM=", -959727457)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("r4mIyi5BkSpDTYH3VSjYHylUeowV+r5daXP49MsznHCiIDbN3Ex7DHa32Z1KrpuVgPTmSodtxnxOJ38Fi9Enc2W3HADG0RwqPrR1Lcj7pjc=", 1304660711),
            S.d("MikfEZUjK6DgZld9wvxtKjCLMY4sgtpT5ZHaKA==", -2010511691),
            S.d("X9EbVAm+xzfsYmHSr8kxS6P4+G5wEbJ7MU1MGTLRGqCdxhxzh9Ng3nPAdxKVPxi6NG8ptGi9HRenuwlmpVyn1L0oh97uT774qKY=", 1569543889),
            THIS,
            S.d("uUyTxsXNqXaPMJXR6iGe3NRB909gA8SPAia71YxIpYd42v+6yVTorG0TeXA+zMuRAU2xe4WZuvaGF5QoYG0YAcNT", 1865992997),
            S.d("qq4RMejj3r2dIYUKRJZXgJaiPF8t/A==", -989470989)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("um/GLiMwDnjiNLsWWKsh0u6yREKFsYrynQQveWnp20SadeIuXxRPM5pclzq6qlK07xHOkOhaNtKnqeF2+JQ01Dr23+FMRbnjcI3JyvnF+EXsebIr0tV34Q==", 1092092421),
            S.d("4VEZoXqquZLXx0YW6bO6SRj6c9FI7zC1i3A=", -488424316),
            S.d(
               "3Xa0+/5QQ8lW6DvuZx+xp1Iy0XhAzUzWEQDlKnTy9lXw8uPbJQ2OqcEBIirDCxpfpqLnstTwRhHu5oMB2Dam6IdQR3UTs8c4FIfyBuyVpo59nlhImdRinysI0xpJ1ESIzwPY2HEMby8OHc+i1SRSbO9aTyLVG7TiZ8eKRCHyqcTa8HrJ6ICAqA==",
               1348754173
            ),
            ARG1,
            S.d("hgNemcpJ0UVxpTDztoyPcYicSa5OdIlt62lyi1GHOFo=", -1377658283),
            S.d("QlUzMbjitFfyE5daeXMM4BfxLPA=", 1350135572)
         )
      );
      var1.add(
         Hook.at(
            S.d("Rl0ngvSQdOBBXx9CuM7AzBXr+9H6cdcun8k2RRW9wc/15nPWmpb31KM7d98OO8kLJ1ZErJ7PaUiDNpD9T+b8XMrCl02hKW+ATjmEuHW4x5XvbPl4QvfimQ==", -738272517),
            S.d("/H0UP6bQnS5nCD6rKZhE0uFOO6LKSwsiCpYmP6ae/60=", -848320972),
            S.d(
               "SHsVoIp4/nxgQgWkrYZxJyBtXPxFcnyxIiKyQzaCIUMuB3pUJIndBVd1pLpiL0pR0WrCrSn4V2C7MVXxG05gYZDOsYYTxGDr34BOkFkujG0v1K/7c07MdrIvP9cnDIAZFOb7FSqTWEi6FSD8mnai7Bp8O8N4FGWSUFiWJa440PmeF0+fB8WeZB7Ada4BhogVDcV6XcDoi9rXYgdEID3BD+q6pU8=",
               23362092
            ),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("3i6ZTM2m6A/g6vczSfkOjA==", 642956512)
         )
      );
      var1.add(
         Hook.at(
            S.d("s6grVaYjIf6am1ZbkkRqK/ptj/9l9FmrtVIuG8098d/+BHSE4SSeqgN8lTP+84uNr8gvTGnDFIayAKlZ2LiEKPg+MRVeUCz39xt8sOH+TAqM1wOj2V3RRg==", -1389202039),
            S.d("mJYDEuu+mCksX8zoWXbRcGz/iysyO7Jmej5qc1dc1F8=", 171152567),
            S.d(
               "dLyP6iHxIcVuvEVtdUhgQJ6K8yuNc9vxtQEv9iMcBXs3oVau7Lvra2D1KbVNhUYP43nQMOrdZotlRC9Ls4eSqPkvEi9O1uKVrrr6Vhv/Pf+NVKcMiAJ1w9rANPNFaVuviFzq11ptyQMnZiSAQZetuKY6aXmgf8HzRBYsT6jfsKcIGeJTtGPYwi/3Qyj7Fl+i8Ao5RZE8/JLTcJss+bTuBLso34g=",
               -646064533
            ),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("43cd6qZ7xX36Kiai", 880271025)
         )
      );
      var1.add(
         Hook.atTyped(
            S.d("CZSo4XWZjlM7LeTODdp+Oi0pP2f6J5JE6JCmP/DMY7v94jZOeMR+MywE/jtN+DoO1tvRPsb86/S4PsvPXVabRMcIXoQfntW7SmI=", 1993549174),
            S.d("JQMaNvLYu4JIqSBBFOuAPgWK1/0Jmf26FVPvuRrXU1qQbUXKIKjdWw==", 1030310972),
            S.d("IHRxvETPqxd9sgqedusmjRDQhE8GZBLGqds0yAnztPJopix85xQmMeHAokxs5uYw", -279023119),
            Hook.Kind.VOID_HEAD,
            new int[]{1, 2, 3},
            S.d("d8kSovUhlyDhDNVnrAM=", -59253598)
         )
      );
      var1.add(
         Hook.at(
            S.d("64OmgLc7SbBTVIBZ3HW4GVmgsEGg01mFiqJMEe9lbC23GoWd5808nSuqksRs2aEaNrIrGcZmH1HLvr6RHlfPeNei1zc=", 135002681),
            S.d("0CbcHYqm8eftny6wE3tnyjRDyPkxmtLw8FRVe4u+OfI=", -1687314846),
            S.d(
               "gCmd0bwoumDD4li9yop8t0UU61qtdCB/2rixvdap8JZPTLpouRRJ6j0WtK3N7atygkzI/UqG6/k/eL8+uZ5ZDoLqSEv2H4PRJqEqdSTMAQFjGWqJnm5RA85PVUzm8zPUlIXeWxVVT7PsL924z7RXxEuklMGRSHX23Kp/rZmuizAXdV5dpQYb0XIAibvheuByKh6d0tR+ZaB18DCmAoJYcRygjIBeoIhmpxJjQkzJ",
               -422725674
            ),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("IemH95iGpaCvlNykTWR9aeZoV89tboaX", -1718458272)
         )
      );
      var1.add(
         Hook.atTypedStatic(
            S.d("XXYzzCXcy3zvpRY+mMgjU34LneBOMDtqIfWy0heoNtYsLuT8V4YSfI2HAQPmPa7VxashWCIIvVY=", -2067371802),
            S.d("BzUsE9N7bUaJXxF4FaF9vA==", 491435286),
            S.d("tsGh/6LFLjz4RMghPKOh1Q==", 1650129415),
            Hook.Kind.VOID_HEAD,
            new int[]{0, 1, 2, 3},
            S.d("SYL6rB+N2+PGBcptssmyX8bmJ8tfyQ==", -1175750095)
         )
      );
      var1.add(
         Hook.at(
            S.d("nrf1V9V/zCQKoIJgz5jejTwoQ9lIO5ioL/LfxhU6JFyxc/Kdw6Wpw/4b2oqtZltbhC6q7n/5HiE2JWbaSS6rgPaOa/o=", 258326245),
            S.d("9xdXVvPHO001S7OZH7tWftH+WamALi986tx84FKhYDY=", 1820696889),
            S.d(
               "Suab0wiYJ9/JrFb7lwhxqwO/rjK7rtDiwEnw6XgNP9Ud3sr47EWPXL9gghYMrVLHyo8EL2srWEKn/atf3Q2pb2BAi2Q6rq/EBuc4pw4olvc1dupznbKeosxiCGisPdXvAUTZsEJ9y/5M5CgKg+fFSWBIPfeLYmgz4i1KZmA8i4ed6Z8Kp0W4htfh7cEQvDloLJPKk3vn+PwzIRe0sABUvNTql2HGKNMd++og5Jca",
               -818248428
            ),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("CnVDwnOZ8/OugA6PKBKcUQ5htjDvtg==", 720190008)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("gP1AodiKf9LIwG4IbXjm4RM14NpDWHTRVwsT0+XK0Ak4y37j5o9+/p0RyCYmH+fnqwG7UwZx+/WH9tUSSRtAK9oRvjbSbwOCCMHxUGyj7pNHZF2Y5XdQECnoCBA=", -2001040412),
            S.d("gQU32xhNaZIEGa+ppGpRsVoSVUDqaZYTy97Tcv3B", -1813794945),
            S.d("u20Asdlwswg+moumVPpxlb8Al2y9c0iXmSY1LKUgr/FK9ZdmB5yqIVMe2a3AeT2zj/+ClFD4J9SDaF0vD3A+voXls2+4B8UrBG3yldUN", -306209464),
            THIS,
            S.d("w3+Hom1jk9KcxMh3TaM9mrrXkNwuMUNNkXQ31QCX7hV3hh2Sik+YUIMZ0ksH+HDes72WEmRoYAopXfZqeUCVPZledksgrQ==", 889764342),
            S.d("BEmQionyOvg=", 1164850958)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("0bNmc3FY6wJsz4owCMiZko+3yjUYWkb679zGiQLsFoWUeNfCKNF6Y7OndxN1d9jnsqLYP5bQf6sYzQI+mCR/DnyZdpcb5DKkXbdrI6GVxOlMkHnQQZK9zpsCEpI=", -1976195174),
            S.d("yrv8GJQ/QPWxts0eyWEN+ypc5NEwaw==", -237979399),
            S.d("ovEXhmAdSkbyda/TGITwzjHHDh5tpqYwEJ+XXY9Df+pqn4Jba7BTiQ==", 1997160980),
            THIS,
            S.d("/mSjoXCtFHpwlNFJVbeskQpOpaFExynnKs70xKzKF8o=", -680119428),
            S.d("shbNThn4lZ0gxJ/yVP2chn5J", 1819629974)
         )
      );
      return var1;
   }
}
