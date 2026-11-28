package com.snowy.inject;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;

final class HookTable {
   private static final String MINECRAFT = S.d("WR0xv8hvuFdy3n0j8B5Nd4xBVw4AJNBR02nGD16Tspgcq9EZJDBXyNYmBYShh73a2Q9Fq3L4ILTBRxPw", -1803136630);
   private static final String ENTITY = S.d("nGTePkpTrZ7Ey0yzHUB2g4H38FPF65JVGoxh0hFuDiWT176vUkJdrovpKkNY8SZk0s+vk8CL", -1783741185);
   private static final String ENTITY_PLAYER = S.d(
      "VyyO7GpfGHVZYseZFDvm/ZVxPvhs2VERU1vJ88tbc/4ykoEFzAMfsuHJZQYMn8tKG4faDnWZnzRbTkrU9cbL/UINoAnKgcHd7ZwALu/cn78=", -1839637985
   );
   private static final String ENTITY_LIVING = S.d(
      "xIe1y1EiKInIuGwALZT027uJ8N/VBJO0RdqmhCCfF2df/VTfCS9z+dswpPsOPOIrPXywNNNBhWp9EiFf7SktSj/0VpqO09hM0uk=", -2058055486
   );
   private static final String PLAYER_SP = S.d(
      "s8nhSxaWF1loIh4PbjftnCPNVCPuH9gBYbo7ppZ49CO4b0LQzChN54ODYY5+nQL0b400zraFJhninPoVi6SHLtoGraTsS7luRIqPnPKwFQAnrNkv", -309538477
   );
   private static final String PLAYER_CTRL = S.d(
      "Ezp65BZlUoQp/RBQfIBB4UdnF82YqJB8Gpkk38DFIekikfMgght5l+OOoTW4a5/kWcAt/jYaUFnKGOyWjHpKJy6CZwRIF8NrI6+wBUkWXm+OtjwYcMeMO9I69KPiMj68LDvnK16t", 1063864290
   );
   private static final String ENTITY_RENDERER = S.d(
      "wNWcHZi07qAGsXQm9LIjdjtSUAIvjwejENReM9ohizdgENz4I/hiStW++ipBr/kIxDtCkFM18imUH7remJldA672+SfW0agrXODb7q+XeqEuX1YPG1xHCg==", 1085891993
   );
   private static final String RENDER_GLOBAL = S.d(
      "t/GM4fNQWhrFPnyPGfySHEIp/n5pR1yUPe9loM03Cz13pMrdRoG6JmSHRc9PoFziGcDrZptWLUhn9Ae0FjcB1LJvSC9VVWqSqynA3PozzEQGE/It", -1804655263
   );
   private static final String RENDERER_LIVING = S.d(
      "w7EBA5nlVkwE95Ws23hP73wGUwqnQeiSMPbUTzDR6Re2H4smI0fCblbnptGb4cusm1DbXwaA8XIgLRKdbolpPxTo3OsflVSdtaNIrPxQg1ZFjThsngYLk1ioXg9HJp1U6y3PetKCTOEyaN/A5ZwFohM7",
      222088968
   );
   private static final String GUI_INGAME = S.d("2UVycO3eeD7BPWwNVoehC1KvVz7/tD3CK0nOjYZ9/Hr+xzWyVXeTGTUoZMuN86hUCXaIh8qSKydAV8J5qayCa3+ICbA=", 1671880588);
   private static final String GUI = S.d("Jf/IgdiIH0VHlMEf/XZIq/lMnvK7u1MKguSb8qV9RU7k9QqOXUSmsbtEQlJLAt9NXQXZsAWk+IE=", 1058388539);
   private static final String GUI_SCREEN = S.d("uRyqu91YJNxmga3yI/fZBaNU1YZqkER0hLstFngSlg4bHJmpSgyU1IoLc13nCyY8bEnXGs5SByeA73LM2zJg0SjQPkA=", -1652056170);
   private static final String GUI_TAB = S.d(
      "MNWRHJgKRn5wenh0hPKkuRgL9kZ1hvdu+gjqOV+CqYzKowQBwlrKUHGJ1gJkvg+TQRoYvCnD8E65LBUvfTzwTYCMrU/n4JtJ5KgzzHRjX0P8Ore4y4wsTg==", 1234149635
   );
   private static final String GUI_CONTAINER = S.d(
      "ZnPvzkOvraMn2ddd4LJ4TkaZ1689IOT8aWVhWxdJYkzvlUfRmcRePnd6Iu3hAlBSplSIZHAkAiVlQ2E3h6nG0Zui+VeCyWjbl78fffnP8kuXsC5//0r1qiRlNu04pQ==", 338710104
   );
   private static final String ITEM_RENDERER = S.d(
      "71QGosP/kEBxauj0pvz83VKEv4Ydzbngne7c8vCdRwOgvaW8xJHZDDsrgNH5KdBG8NlnM3nlXlaSbyX4YM2A2w3TGwoEP91HvyriUd6uCNo0VmSo", -1486760764
   );
   private static final String FONT_RENDERER = S.d(
      "pf7xG1rQ6FzcdgP02eGEWey0B6PRCIcfHZFMDB+YVN/JDPI+pLJGNhIR+m+aJ/7rD+9ta6LEq7/cNS7/zKQC0dquLIkIb5ZfjC8=", -56933821
   );
   private static final String NETWORK_PLAYER_INFO = S.d(
      "GQUooirbbbgu248x5GD+lvwXCkS/dJCy/MbyYm5D/TdK/0CGqe4i7vYT2uFkxEugVX7gP8Hb690PHjVwm6WyEduyTG0PAXMioV9JrQp6V+54dtRPE5Wh6CFDjnM=", 1188976512
   );
   private static final String NET_HANDLER = S.d(
      "/Zv0QP/5wv5Wxno3tsys294/0wQf2jqUZFwPwyWhz7pBMsi+a2RHFDSXmwp4NdSE5CR2QFPkvTDjOXxSxCx0vMQBaiahEJu/9XjjNgTL9vrw9MbJeRyY0NEODljE07W/rEM=", -1279763703
   );
   private static final String NETWORK_MANAGER = S.d(
      "EN+i2u5OHH9F19/F74JQuNH3bK42Hz6OAuNK3SMOyFJTDTdkjAg5TbCynRacgVnzFvpgX7VrU3yBWRlRxZTEnWkRGxubTGXn", -1953547308
   );
   private static final String MOVEMENT_INPUT = S.d(
      "rY1bv26pZVC6jluqLs1M6GTsjk4H9FOTEPiPGd+iE2uV9Ln1fAz/OG9DVb4mUPlEhAI7SOhLzFvR4+DczhF4OgMc80WllrQGIPu+ptFQOsWa6bRwT0s=", 1353888140
   );
   private static final String WORLD = S.d("/6+B6nAbq5Tjuqp0AfTOfPgX9uWGZw6CTN7dGMWkLOrIw8SMerAewfJFflFevs2NVlo=", -884018830);
   private static final String FORGE_HOOKS = S.d(
      "W4kFhiWRs4DjFg/8iPUl7ZMWIK07kKUVvbSf6RWIzJADvvQhIZfCkttkbFpJBbL0o+Hcq0SuK5c3+loCnLVWLmpGwygMkFJ0ixoUk9eY5NuGByAv", -1539225842
   );
   private static final int[] NONE = new int[0];
   private static final int[] THIS = new int[]{0};
   private static final int[] ARG1 = new int[]{1};
   private static final int[] ARG2 = new int[]{2};
   private static final int[] THIS_ARG1 = new int[]{0, 1};
   private static final int[] THIS_ARG2 = new int[]{0, 2};
   private static final int[] ARG1_ARG2 = new int[]{1, 2};
   private static final String F = S.d("u44=", -790072605);
   private static final String PACKET = S.d("lDwyDfVePc5f4+4PkydR3EOk4fh4T8UBXFjcTLyNXhQLwmClS6pnXDyLxRLPEZXiWDA6uaf5avcPDH9uJfc7UkWh", 684891324);

   private HookTable() {
   }

   static List<Hook> hooks(Names var0) {
      ArrayList var1 = new ArrayList();
      var1.add(
         Hook.at(
            S.d("iG23Ytuce6MWy84+8Uol/+65OpzuKwcsMGm81iVqF0mS/4W1n7bVcuMUgV8wiB2/hUkkRuZ01+tkEzbD", 1421120610),
            S.d("9OuPvUs9osdTYBDKQE2U9YST", 939829177),
            S.d("OalPh0bj", -1999942544),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("Ex9XPGT5Y0i9Kg==", 762606425)
         )
      );
      var1.add(
         Hook.at(
            S.d("3PsSoR9Uq20a6ELv6Bva320ywfqJ1NQ/eLVz1HXgZBNJEOKdELmyRujAbAElrZLw05vMfUyn5QXUKm2C", -1194809111),
            S.d("PZmRmD/JcjdnmUhJWEg=", -701005112),
            S.d("NSbG8EC8", 1464130),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("eTdM4zgWFeh+W/ZXx02eAOsJ9m/plQcBxdP1tDIt", 1528494465)
         )
      );
      var1.add(
         Hook.at(
            S.d("U5lBm1/83oBagzSd3alDIyQKVmofann4lQIlIEEoO/B27ipEIEmwL1O2rH/sXTlIprN+LOaUFHWot+T6", 1061749787),
            S.d("WX9Rwxj+YLUerHiylzo=", -797154646),
            S.d("FRZ/2EKh", 383328422),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("qmJcga4bIvmih19txbSdfCtorwIZDqNWEu4=", 1816916387)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("RHcqDLjYx/pANfKkEDVOByQwVttCxbThWmHt/weMXVtf0aUKF6ObmafE4cY+WTNUIUwPlqrg8FPiam9g", -1451356143),
            S.d("jJa51B4fOV9cuFToIyM=", 1831517605),
            S.d("+BGgRGPH", -1449806839),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("AOMNw6DX45rBocU79kbEv5/K21ItJXYeWyRZacaqowDpjDi/XSu5/bbuP6xN51p1Nsn5MbVPjPRns1O+", 1672553570),
            S.d("XREOcFfNBr1FraCgmgZhV/wtpMa87jh7xhYNSyQgpBx6DB5/", -1967765561),
            S.d("E4pZx3CK", 412332798),
            S.d("gRgq8jsWU1ReHiPaY+pa7w==", -150221996)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("zOp7b9iztXZS1M3OXAWnxnLCFl8XDIr49JG3/WUf+O6SeM/X+OiY9LEQCSxwF9SOHPD3mRjIAw2HrikS", -1624475157),
            S.d("dU77NoehXnXMx9sB+I0=", -1925874469),
            S.d("u0Wnjaoa", 4249443),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("7tOFUqwTG3pY0WDz4ELOyYjd/vzP3HtY/5jnQZ0mfE/5GDPJBoefBIGqDzY5ddChP6K+ZtngGWJdE2n2", 949359692),
            S.d("auqOYtazPKDxXOsJUSqMlWgBDBe6Rm7g", 873880977),
            S.d("Md+xTWOg", -357812843),
            S.d("Sl3aXQJLYXBqQhvXEHMQog==", -1074867028)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("dhsuAjUQI1Qno/Ni90ypOwf2WvwkrXaf/PC6/4Zy+QtGcYV5Mh5Fv40Z67lKUFKeWXjJFzKx91XaVm8a", -968103877),
            S.d("OgejOmk2+S/hbCc6U1JxwgIzhe2MVg==", 533087896),
            S.d("Z/kDwnp3", -1128765657),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("BOUlEoZWrau3PddX+AU5eSH25oPyOhcn41b6rZB8s7XI67LYGlzbQayvGlqmfzPYyi4ceOuM2VMgypbjVQUrY+J0KoDtuFxIK4jKbWO35rRfGYh7EOaSrg==", -26881854),
            S.d("MMd645jr1rSZs5YNSL4F7zHSIUh8QxznaNILS92nzyG/etC6GjLRfvFU", -862692912),
            S.d("qxYKvcZvdJ2LgQ==", 1004173904),
            S.d("Bw8AkktnFFRakL/1YOj88p4SW6YEhU08zOuldfnG", -1170141131)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Gu0cWHsvS5RAFJ4vdnVbnxAXIMMPByFIwr5/T6WW39Pt9maojqemGInr7TtIGrC/Kj+CzNIx3gbqB9sU", 1140641759),
            S.d("rALI7yB2odSpI8AeX9B9bUFhdkHU1A==", 1279376707),
            S.d("OBf8uc3M", -1083090075),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("kcqtdx3K3p5cGPXFlZJ4InNw7QWkBEO9SVF4kQ6ZIBc1FXNMvFXQT7o+tI7OWW0AxM5OoaAWmrv7J5u+n62F6G0uKzuqPYkFqkbZNULh2rTtD9IhTLVFCA==", -1282246762),
            S.d("9QPjNCsqmXJKcy25e7W1MnjZwg9Q8hzABhGaCromv63E6FF80LvlEkLU", 129271287),
            S.d("sMTur+6sGi22ig==", 1981484732),
            S.d("cWNkWTO3kB6y8rKXM8YmbHFF+QGNbnOY1nM=", -958932363)
         )
      );
      var1.add(
         Hook.at(
               S.d("5lda9AA5xpMDqoojoSl31oRj1okmTsm2i6b08F/V0W51DnAXwQTcC2DQgo4cTU+uotHAvhUIJ6XQ029H/hJUdbScQRFx1C65+mRaJh0AO5Woegtkp92Qdw==", 825824092),
               S.d("PCpJRTWgqI1wf8yF2LBx/Y3dfHrPb176ABDE6sqHSMGkuhpBsYmyuwHr", 1839811445),
               S.d("GTZz+sZSL9xLhQ==", -785720587),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("K0IB5e+lOTPqIB8nicREti8UpJi/hpv5FERydWUhE4bkZJVXXqD4Wtl/", 928373731)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("X3FBVUiJfHXc01haHR9pXSK7EqrSSzOlrbcSOhXfxwqg/bBa3zXGaPj0HlFVyLSxElXzWribG8k4h0rRcgw33Abt/30tuNE/M8SpvHu6cKQiSXxWob3RMQ==", -856335343),
               S.d("JQhmkQO3GuzpQ5wE2fvAm6AkbQ+F9LGE6Msp2sWVHw7vifZZsTKMbNl/", -245159638),
               S.d("tXQYwfFVQ/Fzgw==", 1182895645),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("fBIJGK812eJLfwiGJcvLnTqitMTfYBYZvd68YbHiCy4vS+4pmCo=", -973429014)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Ro1WbS5gftUnHetwMi7uTcW4HKB9xC7arV3uGdqR2YJP885c2Voz7W2j1GhrNKKjqT7Aq7TzR0qz3Kmpje2QrSgeeXAEgKMUGkh+3uWWRl01S7bzBVfRBg==", -2130505660),
            S.d("Hs4y/i976G8JOgcpNb3wqwW8VOVzdRk90fTKUIBD", -477745278),
            S.d("CfEmszA7KjHonQYB", -1886171905),
            Hook.Kind.BEFORE_INVOKE,
            NONE,
            S.d("Lz60QPnvmnMe2bNjeCghguKAab70yDT/Z2wOGEMGuWiZe93WFGvNDPbnU1sY+ldmelur/H05llcn/f/KJYeqS0HmxlpSrfHFNC4yZR1Su1c0NM+U+qkOgg==", -1411862028),
            S.d("nY0qp/HbFoarR2YUmC2fJ1ieARM=", 1418898499),
            S.d("GyzopDZ/kcQJ9A==", 1540656376),
            S.d("Cw27lU8OhUM0yCAOsgYiyYZOSiFYUQlq5uSD50lj", 1815592035)
         )
      );
      var1.add(
         Hook.aroundOptional(
               S.d("JbF8dm08wm++cZv6DjlyWK8CpSQ4t03yO6RlkuqFQ4AMY7kRZpQQ1R3sV3O7H20d2MKbx5OjDt3L5UDM0s6nFEr+ie8AumM0DSWVxw1IgcsMhDIprLmATA==", -113156052),
               S.d("XHdoSYqqLyqxvQOkyBkdC+FztVMfafrwDZHe+iR5", -1795417559),
               S.d("fi6ECNRSZkWnQfYt", -644409397),
               Hook.Kind.BEFORE_INVOKE,
               NONE,
               S.d("uHPL5ktbmsDp/udbf+2RFOcVz4aL+LDKRfiDh2CzC3Gb+Z14Ie1khEyBmHWznZt7dmBU8ce6BZ0tU7F00dw=", -455845196),
               S.d("dbnEota1ohtK3YeG68O7doCTZn8s26mlpGIlIdlP", -1450802094),
               S.d("Te4eHpCbCc9WjoehyvzYF5yrwTmGAN58lB5X8XMLbIELqL9e8ysyFNCn", -1910645222),
               S.d("Mva5p5C5dR05u2yygTDftFZ+ltx2qBCj6J1PVNk9fEfuiBtPVO9E9A==", 211304177)
            )
            .withLdc(S.d("mkaacmXCLps=", 178278370))
      );
      var1.add(
         Hook.at(
               S.d("i63qyLrsN+u9me+SjblfV+izI1xzSpTNS5dAgkFVvZlpkFP0WbFyh59HRsKSIxblSr035FXu26jOrOZH37zx+PJmBcs1oOoLYiJACHhvUgOg/WgF8o5ssA==", -892289843),
               S.d("FVX83I57VFWFhHgEveqo73JGfwwXzxsPpIyIqfvZ", 1372340941),
               S.d("qcL0bbxClzOPkXH6", 589862476),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("gbfoIqqh4XeNecQLOfSwcQd4S20iP8yhZQVzwvk7cIbbn1FypWblOA==", -1652893815)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("7sO6bITyNd6j/MXJTBxWFsNO/cGe033wgRFBe60bl/I6QZ3de/T91q2zb23GGaTVM/HVjfVoOgU0WN/7qv3IaspdYqjMMq3QKJGVrSGiPBXIX/MoJYwB5g==", -822674170),
               S.d("RYWYxguqlYdnnVsmhlG4sR4zSCuk3qAElFv1iL4A", 979913290),
               S.d("XRSk1wcec77qVG/L", -312249829),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("qBLKynef+b5fvEiJ814SoKGgDASxY5q+g+u+LuDTqVqJ1W85fZntHM73", -1698977454)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("GoemDca8xmMESQ8R5gaBfUOroq5csdQS5Fh1zjcCib3MV7/l7rM3e9pJhHCmZAhhsQHF/wo/MTr2MhOXk02FLpjjsVnwwoF09ScplQHxqWQuzIZv", -1942693901),
               S.d("gPjzOAcgVYqrkTZmjsQ3Y/+w7N29KVdr8Y9HHRawQ3qCBNcN", 401499892),
               S.d(
                  "TRoGBqECpgknCpS9aUP66QXCR/2Bb0RMX32lpdLZ/IwV8rNbP2XK06LcZ+o2RNQ+MwWACh555oQ26Km5OMnw7ymQWz8h0VZBEfx1v7dgnPCPsUQYuX5cViocInsyCMJ4",
                  1314735538
               ),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("HnnKoCGdU068+vU18z/ykoWw/u+EY06HhkEnaa1HiN/raNYrL1GO9w==", 2096563097)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("8Zq6/Q9AM1zVhzqjbX6kNGvJpWChjriXDZt1QXLmOQtIkmPHLGh+ag+tobxsN6NFOg2/4mmEkpnFu5b7LpqAC1dRM2L12QRhizusiOY73Ki2yLBZVkaC1w==", -1939709967),
               S.d("YD4b33tORx/U+NGhupg8OU0yZ+4=", 1296646346),
               S.d("GPaAkhygC9YIZw==", -397624979),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("B5IEZrO/eeF7TdXo1doRsoXTihi2txxHeiAJiqx0Qhqtwa8/0zs=", 1210399824)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("tS1Q20uz8jsiw6zIT9+G4KDUwFOMfipdG61MquHZNeJnUEHjBOKzQe0jdUGWXX3uk6ZE69EczEbX8x58pPnwpr6o9d35/rjn0rt3uTteSKyIU7V7", 271167446),
               S.d("0wFew+4gUoWVCNXaGqbl2qg3vwVQFhfzLBQKpA==", -38466839),
               S.d(
                  "JJzgYGmns1XshXW/3OISE92XoUk4vTqsuJIGbOZpzrEKU3k3iuVvNKg5L5wjxAPZQVu+ctksrQ0SAZVuobqtKsW5DKsU249L2nYzzAuzPKDF1CZ3FNdDkONXSy3EKxASDl58LPkJadX8CAuTMd0kpmjxHVx1bTJR/xX6Wcu2AZ4lOhDOazT9t9G8Zg7e1hbl8s6buZguKIjn2jKdvq+QVw==",
                  -61166622
               ),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("Abr+7dICyUsD/w71LHd1z66wi7WUGKpkFO7USirOuFe1i90H5nW3cvixpSnzhg==", -365429726)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("VfAGzvy6WumLEd3mpVkH4iwtcHJa1SEJ/RyonTBNA/OdZ1dTIL1fvnaSH5n9EkAAh6TowmVc24S5tNpB", -18648762),
            S.d("Ai3BzXi3XSa6jBTlkmKvpI12", -71029420),
            S.d(
               "dH/FSasKtcIE8wRtOZV7Cc7i6TMEO/9ymEL4ks07jz7bd+UnJA4x3s4q/gMSayluJiUx2LTHDbAaNOcQNQRuVQYh8wQgnkEsdl06rf5mVESTz+YwCtpUsD9M2tOog4RVyf8GiTB345YON5ehu9H9560skLt5NlOzFmJvPKibGZx/6fHxCFw=",
               -657157547
            ),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("QLTc1xQWj8M7+l3Oh7E0bz3Q", -333084709)
         )
      );
      var1.add(
         Hook.at(
            S.d("0riktGAxcyZ+sOHHV/Kk/GqoY5h5B3+uxRuE47zQOndxNwy6S1F9EK/jNVPGl7yRRhVp3gCVVdGdYy0q3q7FMN5rexDjsvNK0WGXP0FD4tk=", -863701947),
            S.d("wsxGHyB7l+dVkO38ZyFlRQ==", -1386330376),
            S.d("z7HNk2MW", 1547693168),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("DjyyTEgnjiytUne6C1N83ga3g9poEms6Z2MI/v/U", 2098510854)
         )
      );
      var1.add(
         Hook.at(
            S.d("8A7FCwps03raYBYSwqYXAY8Dy/63qA8gp1Q6RMQZZiWN+JhiGXOWpsZp8D8mFFVH+j7CMLhDbZ5fKPgoHA3Sd1OpMKvI7J76JTbZ99N1JKE=", -224416754),
            S.d("b02SVmlTFVEajzYLvfYtOw==", 102681577),
            S.d("AuecGHdx", 1887747891),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("WJhE19APP9O+sVdIVr9o3hWmqKNcsn4W1yI=", -19226921)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("sM+8XXsWrxPnUvnJAMYJMHLpVlXCU/4i02U5CEW+9OgHBFh7mzigPr3LpCkIADIwEeCQyDsk8MIPGsAD9gEZ20A6xlzizgfmyKjc1gvV01LTDe+N", -920967902),
            S.d("E7R/sWkcBv5gPPFWFbtCA7l6NBjlZa2RuqLxheSp", 336118769),
            S.d("epvHTnDxl2K52TFCWDrxPYl+Lr3/kbDU/Du3rEMibdXRbYqOuPogYJeM", -1974449367),
            ARG1,
            S.d("esogKhpWuI8O4KBPGNg=", 44346443)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("7q3jVWtwvfpvYaE1D9zn3UPOg1A24xdcdKzKK2HQok/CixqZTA7ZKefr16doXWKI8tXb7G7lwRJ2hIxkBmAaUUa+rvf5+F596e2nRaZ0RaUzcKrbRsoDKg==", -2075146077),
            S.d("GUoQAm3nJHYvRUCWDGt9vQga8H/hgJiTdjtkei/f0Ven/YdBvrjWKuTT", 635006284),
            S.d("52wQsj3QVpnRcg==", 1026585052),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("qIo+XAT3gphxCf51UMvO9bvvzbzgp2rVUcTA29guntejI5jUBAaP261VnA4qSX/Vo0BGSDtgPTGOgaaR04xx8k5dHhpkVMmz8eNM9bDL3MfC6w9w", 347685005),
            S.d("WFggEYXqe0tT/LWOs3zdfm0d2JI=", -1581645599),
            S.d("WhZzm4PuQ8e/CbXIP+jANcezKGt5iTH1srA2jL1fY7GG4qpdzeIdoPGOgkMK4eR5PPXk8hbTHtweQzi9VuBWJY1jfLi7OBdS3NGlxaiMcsC5esFi", 379307948),
            S.d("h7FOUtY8VuO/BhV6sxykkn6JC++yHA==", -1745125750)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("vA5VxrtdJOX7w1sMuhKphRUxex4uXORUVXIlAFGwR97bnejFj/nkXh3ZfzjA7UuCBvMqWE5U9+CYGH/mi5BdnQ+1kVvr7ge+NyohkDiDIOXB5zHdCCx4qw==", 1894368412),
            S.d("qPEWpIK3BgUlOkxU4UkL3QazLPT3KFhz0SrGKu4vtvoJOM6UYbZWyAbp", -1344105675),
            S.d("DSyhxFWOqde5Hw==", -742700158),
            Hook.Kind.AFTER_INVOKE,
            NONE,
            S.d("xQP7gnc/4wo0ti5Jw1h07QONFCcCaYCFIxfDIi4JCLQ2CP85Wk6G4kftgmPyZVNq0Woi/1GxLq0lrfD2RcfchnXDDKM=", -165722601),
            S.d("qZM9/oguBBsOOv+C0vAHnPeMa14=", 1156088105),
            S.d("gOvDq/b6vQ6QeNhI", -896384243),
            S.d("bqXknAHSksGnG2K+tx1G7ENNj8WMAQ==", 1374966143)
         )
      );
      var1.add(
         Hook.at(
            S.d("00eQBNUAVhLFZ1ufmiuRlU4uw6nviblwx12LB5t8bB53Mb5B/qx3gA0ifrY3G87zMXc2spqCMCiJFVaxUbeAuaZZM4s=", 749589062),
            S.d("Qz8q3XYMGEak5pFZQ6UtPnre2e4SFEYPCSGVoN0X5UD3FA==", 745421765),
            S.d("PtSGlxMaSCI=", 1463030344),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("4/qywSOiriHv9CqJJH4tSapQx4re3hIc", 778366552)
         )
      );
      var1.add(
         Hook.at(
            S.d("8IWrUhKku422AzioU3u31x5Wdr3UkRv+Dw2MTNpKAOa91/MxmPxqAjqyl+ml6gH/zOKPGym9KoX7gdwiKuPGut6xrtY=", -726856669),
            S.d("GOUQUttVWeOnZxGLTVoT3bGLnunGjldrjFM5zcdKfZ4+Pg==", 591004219),
            S.d("xGV9PAfRL58=", 397062852),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("2+hnSPX6Z/Z2B0OrPQU=", -2081863991)
         )
      );
      var1.add(
         Hook.at(
               S.d("yP4CkNlAsVQyIvko02f20l1iqS5egzN2FElGeeQyTe4eEnuTMK0rntrIqgyPxGKF2GGWHeZOdjlQ+p3b9H2OFlEVJGyszkyjknxsz64e6zA=", 43129283),
               S.d("F9vunfoXGDGNW618GKQSza7GFpeKv3cFwoxJFLnF+zf3aw==", -189282246),
               S.d("r6zVFRfWHrU=", -250413772),
               Hook.Kind.VOID_HEAD,
               NONE,
               S.d("XntBkMq7VK09q+4bXKQj1NEAnXujZq1Z", -1508204579)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
               S.d("u488k4GUmhBnYc9FbKttCRF/a2vXjpf8+iqczxNc3b5SNO/7bMZWaFWeMNXiN5iUqrv/dtkFWHMjooAITffP5FPCiVngXwqtYzVFWUoDrcY=", 69755696),
               S.d("dx0NIow7p2z+ypBV6ZsL9c8dPSaSDIsKUTH6Hv4AiGTHwQ==", -826229961),
               S.d("mpku66t6rlU=", 1094091062),
               Hook.Kind.VOID_RETURN,
               NONE,
               S.d("/foytKKlXARC0/PNQ5Q=", -1694978197)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("5TPg1GBW6vUxiw5TEVFhWfWQj31d4Qct8T1aPyay3hwEvH3M7pwsEtOliAfVbsk7oes=", -38833507),
            S.d("+t5BrZkEcoiuP+lpkQnIoZRc//6BCQvmaE7WGErrEgx5hWiX", -961384303),
            S.d("wwGgV07oKrxNosCkUWKNuLSnbd0iSfzQmQifQt3m7UHeYbr3cUgnVoFZOONxOKqyLdk2cAfyNWiuzX4DX/3GUA==", 504267428),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("cDVdCBvZPROhh1dhYA/Otj7E5MM=", 918089955)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("0tuFw+z2aQebthm7BPbyNt21pQ6ko8zhXxaG+UWNkePIJWzbuxDs66M/k9dIuRDDXcZYat48kIMmduKs", 603595745),
            S.d("P5asfmlHlHumGaxkEl3aQGHmCT8=", -196587019),
            S.d("TxjkL8Bg", -1075251159),
            NONE,
            S.d("JM1MMID0mmxd/yPIWlADoV8JTY8=", -1833958838)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("iEaauyrUZmYEDDuXF5cnabTTbsK4t9hli4R9zZQYRaJtkZOx35Q2ivVZTFKd+YFpWT0jrKLxsvDK7NiM", 1057806114),
            S.d("MpSPETMHKP2K/JgedHi/o4xwWR8d8L8jxm91axZe", 108325891),
            S.d("51SgMWZ/", -708419817),
            NONE,
            S.d("Ry4BjdeoXCVvUQkVJxr5mkAGgyZwTmZZv+E9eu4C", 1694846338)
         )
      );
      var1.add(
         Hook.at(
            S.d("p221eVXo/gHO9cCrPEAXTVc5npw8H10nXz+aSAli5sy112xBrIal1t6vSozJOqdjjJM2ZlT1RMgPuyW8", 1851759312),
            S.d("gKYamgreiegZ0tZhIMpQDFH4pchIySF5mP7cLNDk", -1976630479),
            S.d("+OMCY+k2", -442468232),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("/T4emSErNrsmFK2kVA92Rz8o0UC3H6eNZ8xuZuPK", 857833935)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("WOl1JBHJ68HhC42YcP2WiXDaSOjAaupGZ8MzNL6dls8AtqN108j6SAzOCAQtwf7ylfK9petExusLmCbx", 1623490773),
            S.d("AlayQjUthRyYQ9XIQDVTTUjC26HmzwlLpNkrxMyUjUFtUz4cfEELg6+AipBp8+g79H5tIw==", 1275106031),
            S.d("dJiWRXTD/Rg=", -1128840350),
            NONE,
            S.d("YIK2SadY4q8P/gNyTS0M+mvp9EE=", -389242474)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Bp826ZIFLCJ2WQ2OY3CLwF0xE1Fm6DD+MDog+HDcyqSCoLl2x3Rk1Pnm9LgRgJLt+eDJZcPyTOyWv9hQ", 1430360842),
            S.d("C20Bcj1JvUN9UsPVGmU=", 2036603660),
            S.d("fWaMtZxn", -2013083505),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("MLas09OJvfi/ZRy5OH4SrMAvQot+H8QkyWUwCYpW/w/024+9qi97xeAKV8l3axJNnsZtU10jxjBHPtDgOaPdDQUi4yhY1a9kIfS8/mKfajuNcK1aGGao8A==", -2114410394),
            S.d("MhGW2QABUrdmv59BboaWFc+yDyeaXdCT", -80667924),
            S.d("yzF2yfiVFOY=", 1088347992),
            S.d("ATBtBEr9BZPgv4y5nq+cT1Y7bbkeBcABKeGk0Q==", 2008910637)
         )
      );
      var1.add(
         Hook.at(
            S.d("lKNhFGwe1jTCUcnAFY+yhHU7fXCP3U+Gj40DiH3tAr4NX3p9jmMxgyNUGrM0ULHKKVcn0cu65ApxV/DPCcdaZa+jg6o4P3e3JVNKNlhiclOYQaWdfCAPVw==", -377352900),
            S.d("VqBPZYDo1ieh8vDquKFXiVlFucfP9rHS", 1307717775),
            S.d("+OZ67WHLArE=", 1569521033),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("Mtb2hYMQCE+9iO12eyJa734yE5Kr+opqAw8lrSvD", -337333519)
         )
      );
      var1.add(
         Hook.at(
            S.d("Q5VUp7Ke1DBk5udSCvHpNG3yHonfVdTtMUOgafJqfNCMPR9CA3i1P6YU/DzfnhsXaEBYywO87p4tHvYzXgMfQplq6PlhutsuYc/vPX5gaJCZsO9zXKQLsw==", 872391938),
            S.d("H0iShPN1IxnsxTOD/029RNjIICSVXN/W", -1365326638),
            S.d("AyfJySxiXaE=", 381582690),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("RGu6Pm1GTnDWY3xEum6L1jbeglGikFg45d+Mbmz5NNA=", 2143830897)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("D2f06SgEKsOgleAlm6l3D/R57rV0HaUUweNfuS+DTVhlnYAugU9LufwfDgs6sIcghYXyUdbXrLQ9BGGZ", -145774247),
            S.d("4B4hab0L+oAjinqknDk=", 333159123),
            S.d("ITJ+rDQr", 76726033),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("loWolmdipdG/M77EIj7SWXaa5raAvSDr09laTJE0QOlOXWZx6ZpkXVcuGr72OAcL7c8pCZACGzUF+YMe", -510200653),
            S.d("uB/8KWJp2/Z40zvnzRHOgU12kILjgICtxcB/7o5NIYFfksgH86ujvYi+8zRldRNzKfm5jw==", -1238898792),
            S.d("Etx2LXr8d90=", 808051877),
            S.d("2xz8uN4V2pGQRUtwfFaa9UWcrHlHFK7aOZ+2fpAN1Hx0ONlqFCO1Q5P5/HZqQ9aI", 1097984984)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("X9ABt4X6Mqi7claDV/IoC00rTZua5k4TdU8K7ZKXrSlNsPWcjSmkL3TRe6YhsSF8rZYL+vGqLS2ICm6P", 225870080),
            S.d("+zVniGRxTkCqDs6Qqrg=", 1993038867),
            S.d("k07In6/r", -513181888),
            Hook.Kind.AFTER_INVOKE,
            THIS,
            S.d("aztRSpcwW7IQoUB3Jo+ZxRhqM8v2p5QJgwHF/bQN0nRRyBUkWvNGBLAzFR/bOnklg4JuvITppKNmdSyZ", 1545227504),
            S.d("kwvJmB+tlcU9Oq22BJrJk5gTfnrSKTJqRw5v5JOb6N2cnZ9go7roQ8QRd/GXV8q3dQPzGA==", 728923134),
            S.d("ug/JqwrDHyI=", 1969733023),
            S.d("EYKreFSdw9f/VN+JNzNeIYj1Pl6p6lyIZyhukjFyNdVR0v5UMZlGTWOAmS24EQ==", 1135987129)
         )
      );
      var1.add(
         Hook.around(
               S.d("T//jJYpQVnXc/7f7iqktNM8YMlLpfSZwnJkSt5AND/TjhE8ygYl7znn9LKc4pSavuKa5m/5ZW4M0bE5P", 1223797929),
               S.d("xV92u0fAA21elmOFcdl9w1IV5jWbKvMB", 832112381),
               S.d("sSoOsUjt", 163691861),
               Hook.Kind.BEFORE_INVOKE,
               THIS,
               S.d("/Rq0162TTSYuldWQ5QQfpush9MClUVx1e6+3G6cz5nEpXJDlgyOO0Hq5vm1VBJFGYpUabgErPa1NbuH+", -38325326),
               S.d("C46Xrx+hwg27mJa1dxNEs0xYwXOZYDLT6Xa9v4/db0XMEJNAZcK6T6aDLGdFIFhPNEjdqQ==", 162080213),
               S.d("TBQ3CEC78q8=", 1497233040),
               S.d("w2xniWaRsenxkhvNNlXzCZO2J4T8sXAr8jIyH6O8EbRpB/LHANIL4v6Nd+CuFtYW", -453050730)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.around(
               S.d("EaCvUXKYhLmmOvxhNgNdpq5zn7SE8cSTvXZD7TOxABY5rXdroLwHG20DZsnI4GSQV3Y1+k7rLD1GOs9Q", 539303699),
               S.d("9WWBlqAAi2Umy6nN1V9COW++7CPfgl7C", -1169947289),
               S.d("ELonASF2", 349322592),
               Hook.Kind.AFTER_INVOKE,
               THIS,
               S.d("QV416YWlG5EPHuLs1vuCp2SKrS+Vcd0Bw2RTg51xvldXnuHm0aCfSR6lQN2760c8PKdq6V21K/I9zk1V", -1681323184),
               S.d("49oLzClLFzDGVP6zQxzMMaIJOrWQ2+VtdwryTuG9hItvzMtpRWRVZI4X5j0PMSNv0V+ZPQ==", -2066931463),
               S.d("zfg/qzSjjBM=", 7905878),
               S.d("UYSQA7KZ3sX03Gi/H9y2WR1C5X/uAcBSs6Xl56vEgadelAc7AIaSRVi0Xqvc4A==", 1011265596)
            )
            .asOptionalTarget()
      );
      var1.add(
         Hook.at(
            S.d("7RSGFTvbvwktv5svGEBCI9BQgfSH595U09d8uwWEDTKHbUBgB80oISc4vNgXNkvlA23BRpVIpfM2JHo5hYQCmWBQQSzsFeOU2amC9S4sPYja3ZLK", 1660209278),
            S.d("IKBWDE9C3c5yp9rmHzhlKg==", 1983786478),
            S.d("/f2ym1ib", 2020364230),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("kHx3QsGWKItYk8wrgvReYOvyjz9Wzo90kUSdJ1JN3i6A9w==", -1513195661)
         )
      );
      var1.add(
         Hook.at(
            S.d("AfxOkX6baaMmxHYJ4Xjn+KdloaIuJwf+ev+D+5CYsF5nkooOQ8YezuHIcBhqV8Vl6YHKKhVXKkVNvnBLSvtYrjXsbzOmLv/lgnng9vJfZOA2ICro", 495857397),
            S.d("+eIX+hmlVO/dzTjDKaZ/zRUF5a9atgb28iaanYdY8bAmTXkuCCaYtTpBHMPLNg==", 2138463579),
            S.d("2G0XE7fS", 104451434),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("HjXBwW7COWCmQIoly/YoflIT5hDjFRKmWpT5wmr86tEQuSddgdofR1NTPqCH7w==", -112803483)
         )
      );
      var1.add(
         Hook.at(
               S.d("MgXEIPfg1Ua6Jfhs0YVwDQyfh7rJejiW/MWiR+SPC3G1foFZ8HFF/gh24zm/XmEwrLjcQW8oPswkegL3fEYwZWxQlNoRQaKahVhubz96t4RHvRqe", -2099229604),
               S.d("tjrjAbq29fhXIZNgmDHTCxzLU0usRfFfZQ2PrVEP3OsxDOOV+GBC5nZI", 904196154),
               S.d("wzIVU/LR", -255600093),
               Hook.Kind.VOID_HEAD,
               THIS,
               S.d("eTNUM3/UQ8GBsT9mKnu4u283E6MV0/Ko0f4eI1Q7me8zBHRxllqD8A==", -1295087017)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.at(
               S.d("JaaZkNP14rADS34fEnYTvy1wyI7kiba6pzfoPFTNbBctTvQjFrTfGD3YAGTk6zDpyC649mq+TOqqY/tPFl+76Ciy8q1IOafMFKC2Rkl8t1lxjUoT", -1509044101),
               S.d("ZEZEFA1u96DKm0lB4iMrVbzf80u4R7xGcEDwRneEe8+Ep0Ey3WBfBokR", 922324751),
               S.d("eH87i7PX", 1045155053),
               Hook.Kind.VOID_RETURN,
               THIS,
               S.d("eGN5vSwIMVxhWIgmoowW7By+UF4DFw05oR0hl7EAsMhqedFG", -2039313017)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("U4Egwg3D+46tYtffHLmEhhT2+ABe5ponhyz7K7rtlYc6fyG1MeOmPG26riv0htLos3dE0J6uFqD9bkylWvmCBl+u/4a6ZHier9mJPvl8biAZndh6", 2001644217),
               S.d("jf2EoKS/kqMr3SxrXBSYl/Swdx05JHUPsWOb0t+Fj6GiA0AqAYnVMYgd", 949285656),
               S.d("pfWugu2R", 6182907),
               S.d("/pAJ23eE/jr+C0guBpMlJYjzr95fQt49cLiDY1TGJi6AVKa2CyMsNByzkynS5S+kUs50+ZDYfrYzFpBDtvLS5UMoeBh8QJk1V4/WEdCLqU0cKNhm", -2004962432),
               S.d("0xa86aHNqN4Yg+G8sqMhWklO3I/fcw==", -1523876897),
               S.d("kfY=", 809397954),
               S.d("uBuwxONGQH0IuxxRRZC+cQ==", -2128160225)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
               S.d("8v/6FbJIekgsLszRxEKJnhonSVSCWtBJL6b69oRhj/5eNLoleKQKDR/yNtIPR6Bhw9LypfE/hop46YlfJBeynjQ5pGd52ekoqlAmSLdr5IMkkvXE", 357011887),
               S.d("xwPLpPKj5E6frifZn64IhQ12bzDsKTEx9cp48YzWoyQIKAh08zLmUUHv", 1247272994),
               S.d("iiwRhrDF", 725944671),
               S.d("24UNL4qUnpTbpm69aYsiulJ3DfBW3xFKydA315afY0UgJ38OeBVbU/E7N//wjITXN6Ly3GuhhGPIOt+ro8lB5VtnFAbhcI5IisQ9ayFruErkWz6h", -1436818833),
               S.d("vH0jLQB2AWPlHeimXX4cXUb8s6RjHrugr38=", -1252798667),
               S.d("ibQ=", 257480031),
               S.d("ol6Jgi+2+HxfFlvxmgR/b98xjdk=", 1630151190)
            )
            .onSubclasses()
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("wgIhsCKH+c7e+cN6T7srv7MA+JrUPXyt5hxZJHgYt5l36qcQUJ5BmcI16s6ZRg3inULeRCtw", 2080229925),
            S.d("e+nT0jGPWbHDJY/lncF32nTDFGk=", -2131328259),
            S.d("HDIGr7U9B1w/W8aU", 1446298024),
            S.d("DdCujacp2xA6G7qMD0o4Mq81jrcWLz6ObH1+u4qc3fJj3JD2+kHRPebs6hKNykUqTQK1y6gj", 1830735386),
            S.d("tYz9PwViaWerQl7mRiGqd/9XhpVs3w==", 424315079),
            S.d("gCM=", 2112413457),
            S.d("V1AiKAEbU7nn3h5iU2Xwh239RxYiUoZ75to=", -297869826)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("dK3/mk8dtduSerZTTR9I6r2lxY1SRGKAvn0wi8SUCy/9mCRiiMdJrVfqlyAbdj172DbaL8inoWXslP8fxZ7vKfzIj/iWzHe2o5c=", 37512735),
            S.d("v+/zKlE2ESo=", 1389897351),
            S.d("P7H4VUWu", 1535294761),
            S.d("E2KI7LezDLa4uIOTOu+JoIC+CkCspq3x0yHZ7jEEIhDkdMCfNWUTth4fLGMgv0YA/VYnT96VQcrwM32D7icYKoWOewzUHHGOz70=", -152565408),
            S.d("kY7y6VPGXLTHOXzg/ndfc5IqOM+Rjw==", 464779016),
            S.d("2mg=", -939953941),
            S.d("Bz8K9RoUaIIVJ2w+De8=", -468262779)
         )
      );
      var1.add(
         Hook.aroundOptional(
            S.d("Qbu8nkVAVlilyeJeIOrbF0rZ/+djfuegEbg3a6O6gFT7B8nHTIIgHzmge5Sxk/WPZIJzphmesH5rExR2w0k98C8rW8/tJcTmGA4=", -1902426108),
            S.d("8zKJTq/+EHsCJhZSjf68CxHZMwPyaAT3JgOI4g==", -709391900),
            S.d("pDzs0TLI", -978922064),
            Hook.Kind.BEFORE_INVOKE,
            THIS,
            S.d("NwJwNWzIoWIsHl+w2mWUwbztrKRwBCCg8CteWyAEmUZkj7M7om/9FcoY76QBjdzSrx3dJMDvS20Y0MppudNwbvcP89g862C6zz4=", -1661927172),
            S.d("91J8LP1kExw=", -1102286109),
            S.d("Es6xjNXT", 815494939),
            S.d("yfl6ZAulu9ZIg3oEkcFDC9FtEXc=", 408913900)
         )
      );
      var1.add(
         Hook.at(
            S.d("xqNPU4m4yd8fkOwpejYRY8pK5PHGtbzHRy8c83KGDLE72PrfG/wM+eKgo4pOr0fUVk0wnisVf67bHN1YAyK1N9LivODuQbffC+g=", -541002925),
            S.d("7yyZxjWR2hs=", -1748771973),
            S.d("NdbFNkc7", -589481756),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("i9Ju3tBnYj/hd86MjzRVqBTAnBPpWv2FQfG9Wvl9o9I=", -1491774606)
         )
      );
      var1.add(
         Hook.at(
            S.d("uQFNUUALuqK+3RG15M9xrB6WPfMEqykEKW9MkKcDl2waMZnWrgz9il6ibm10LbANeUAZzoC5y0jfNW4pgdHLjRqgi3o14tO5/UE=", 1226801874),
            S.d("O7PTtUwpkqPja7Ve3DbYwJP6oR2HSGs+DqAa9HzTMnhwQSDcegIvQQMJ", -1944459312),
            S.d("evLY+p/NveXEiw==", 1738567929),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("xE1jHpD8Lr0Vt067oBbED0c5Xf9Rw+kBXHE=", 293061241)
         )
      );
      var1.add(
         Hook.at(
            S.d("8K9noHKZzXnXTyke26YXpFdVZIATYh6kX9UzIIrPynSa451RdzQ0Hx53uhcuRvBjaIHrAKf11MOekaw/zKtJxhGSf6lBm8o6mGs=", -1920020460),
            S.d("6v5EQTLrwipNrqFxFq0FBTqRMBKSmO3WXq8GMCQoUMERigFTNGUCXpAO", -1249776973),
            S.d("4K4oM4Qfnqbv0w==", 990516622),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("L3T4moVQJzqwoqN0aK9uPq7L9NEQhuMm1u8nWg==", -904300161)
         )
      );
      var1.add(
         Hook.at(
            S.d("vMa37Jp1uinDQV8ax/FloY6RsPGdFehn1Jd5GL/MccSI7C67p9nBldrzTwBG0HDc/eBKoGPK4V6TXQbcbEDWMAop0SkAiWQnK68o+JXtmKQnKM/Y2Kc=", -1709094625),
            S.d("suA2qbENRNyVQfpIugkst1FYo3tRJUnv+65W+ztWbxN200ydaLiA9BC2", -877413306),
            S.d("an6mMCvx", -1611859586),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("xXPxWDol2md4ESuY+snAjJKHqQe+qWk3ctp+pXW5", 1999957354)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "K/cN8nqc0cJgySLGppQ3TkxbGqk698BoltFJWKTyS2LoP7lpT1YNLqNW2P78UHW5TjHBs6sctC03vpol4eAxOLkvqg+mzQC1dVhmNTUd/YI0MatNi4n8RHls+uNx2iORy6k=",
               -1525707084
            ),
            S.d("FC4c8itp37BoV1HgJqpS2Xv37nDYNVBf08aE6A==", 557307582),
            S.d("24wADwyYlNkbmmQ4mfd2vldhJi8fYuiEOze+nU3pDt6k/EilB43r0EshnbKXF+37UE/1fpWcaLp7qWYBh74pK2OK", 1975133127),
            ARG1,
            S.d("u/fCbqYD4L1jKAwAgsliHNHgDTAAbwOU8m83/Q==", 1770248177)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "LqzIxbE2z8BiKx3ZkZroAj3GitSMxzXWyCJTUOGwag20zbLVqQBa3ex+RQhU0ak0Sz+5Pw7+2YZlMUuscckPciTWG6JVNlSrOdltmdxVnxSO5j4PrAyqpDUk9Mo7E4wwaWU=",
               1580653287
            ),
            S.d("09E3mfN7zkq544j6OhI/LXNXqFFdDfQbMKmtW+4q2UmC3VkENYKtug==", -1043203222),
            S.d(
               "dRSHIHfpPPHABME2/KP/t76cpLcV2ASGujIa+2sUD+MmBqND84U9/GZmjdx4bPm5VeFj29vvscBLetICgrejLlN9MH1IOonxn68LcnIWZv5p+43+PaUt/i6tMUELgi/h7wJ+VXQN/AJ6Y10b9nAjQLcTF1Lhq56SZNiiXg==",
               -1915049416
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("Af669w3Hlhy78Y5WTfWjibJ+sR3fiQBi2afH3iBL", -235991495)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "c8NkXtr8S+7ZOA8i/KJWqRLGhhJFIFmSUPBmBOCl0eUfu0UHfkzyNlYl1j5vRuo3n0n4bhYMtVZ5Dn0vnr7bcakXJVAhhGI/F5JqGrpOxgF6sfPb8gF4/8I0OIXfsQFJ3Oc=",
               2097069297
            ),
            S.d("2VcLBFH5GEYjmRxDIPMmI5cxZZNOUZZJbd90OZBv+dt9cQ==", 1132635125),
            S.d(
               "7t+zMoUmEhnrl5x8WL+IDkUOIq3FaXJFzFXnIakf8mwF1hsKn0Q37TulRIJCBB/RsXqxuJ2RhJncTGcV4soaaPEbUePIWegZk9MyOh9LakbjYuvAqhV+i+ng7PY7szESDA55vAyb3bRn+n1VuC5jTJLnWFjWuw==",
               1472201576
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("LxfRI17Ka5UXTmBYSrM10/lr", 1930599874)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "tg8MYL16gmy5Zc60ysbpRpoyXA1ETGN+UV8afgGPDK/TiQa8QDSTCGrFTFuiV+sCys9zGwh+JySia1bcpAzMQ5KtE+rBXjch73UUOHIJoqxW1Mg3F7L7vHZbwht3PBLSww8=",
               1102986819
            ),
            S.d("Fv+ZNGneW1jeXsSZqLeVskiq60VBmkWactNtecjZ1Quy24LQmdn1KCjo", 1146602471),
            S.d(
               "G97utEEU92JSLWzz8wm9916GGRDbdYJ3tkolSkWx2haubydt6A0aU0rsh1lc5AnTAltk6HSrTzG8o7KKTr+NV9N19XktOyCtdJ6KPK3kVOjFa3ZG6mksmCQaq9Y2OMkmgokKeChJWQLiHB8iTyxfUgwLX5JW/VLv8FJMGADr",
               -564984854
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("hsE/BOwRMz4eWcdaDdlmuRLT", -2064886908)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "THte+H3GGgDtz/zYJvuWZhq0OGZqE2npWyLCnwPt1pFAN0uEntNRxGxLdN+eS1QTOdOzdsuYpP5VmLQVx07DT/13KoKWDkQZsSzUd9H0T5MJ6nNNC0fcrXan7ml65Sa4Y4o=",
               1101382879
            ),
            S.d("ylSefsBM+1gdcBNYEgKBHDuohFFDRyvvrOfHbiTorUg+T+EIoMzI2PpFfmaVwxlK", -607543695),
            S.d(
               "CuV8opqDIiPBDZgLupzT7Wls/AjVRj9d8G8+KHYnuIQIpJDDJty8uHrFomCm8iZOxgRJWeMWoQtWfD0hzZSskx9yX7if/OSkAd+f8dMAEYo+ExFAXIlvpnBkOOBZbfIzGBik/Ynr7/4FV3Pu9qTwR8V9FFKvQ5BcZ08YmzU/ghFr9Fya",
               2100886206
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("mjtnlhvl2SuAJEEKsQAGvtKf+6lW4uBPq4vpew==", 231280981)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "R5NY1kH8VyadWGz/B+ipO0jXPXEzICj+fyoU0ImRK98Oq85pmAiJKgJEhRmvaQhOGj+cNfUdQj7cZQIaYXzA0IVkYUm6QyQ5rtOoSHw2IriM7BJQPExKUIp/nXiRhg5s2ns=",
               -1363917085
            ),
            S.d("4hFPQSC1OAyqTGIRNs7qiME/oOxUdG7rVTsah5nmWZaobiauhYw=", 1860744297),
            S.d(
               "zLJNuv1LTzapzoAxqWtLYF9XGx5S/tVewbsxI2zwQ2oLkQugIY26VVhqKUcW+PJ57/38nX1wHSEKTXi4dh9FUMOBCwiP9c/UUzqWYIYed7C8o88gG4StrmxzI+uaCYTfX3RkU7anrapcGmASBQiBdLpNRb3J8lWaqZ0=",
               1609146634
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("PEtdSFy1QFR4VXNEYNK97tqQGTyU5hfm5DkdOg==", 635934093)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "MryiVFC+yRlS5kjPV4JGHY7Mm3v+2uo7zMnVHTsiJajp6SGQH12KUEb5M+OrvS1VSbRm6pKjmtcIaq3+pLmYgGKnZYF06s49RgbG6hNQL6+PJl8rUvZ7o2g2SmcawOCJOkM=",
               -963402906
            ),
            S.d("ubbpzG8gGTtFj8sPhwr8DDlcDQIjN+mjuudTxetwrBCP6w==", -1754394990),
            S.d(
               "0VKLYtag9Y30Fcu5D750rFFNlJ1OtPdMyZEGFyEV7DYf8kPi13lOlHjohKYg7Ric4g/e0b959H2kTdbv4122NdTtbWOkHmnSSTmKjLbnzwtGtm3ooDSN4P3RcV+5FRLG1FyS3YFPhrs2VOYnGxLNTsn2UzJ68g==",
               -184037111
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("nZyteNjhN9f8cQaW5oAK00BQrHNHbw==", 697145580)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "3QCfE8weNk7+j6DRvERX6FOvw0P7hyxqqgnxlLoQdnm/dNsHPj/1+E9jeHEVTMs76s6Rvw5PzD74HB69NM5aMkvGJ03wpSlzAckZEMkYtFzhFTsYSkrKNuszkQeReqZXP9s=",
               -996068217
            ),
            S.d("6n+fzl5BkkkQ2bM97TjpZrsWh988UH3QZXkj+m6Vq9r1L9OFI5x+EnWWU9Q=", -418420703),
            S.d(
               "oQRYp/x/lXEMfw/ED+7femfEWwiA8zp9rhmLFlPKQUcACmGWODQC0SpG3TMCHH4ntyFG96rC5H3FVF+yzIK9Yn40PcVpQZ7SsiRuIVuPvcMj5BXdNO9taSUn97aVoUn2dSuKFFJ/8MIqOu+MRvfWryybjtd842X37X/GcLaI78Q=",
               1629108290
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("mXLKKvR107N6QYbxnxXGOoc5vL2Yhw==", -508139846)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("DSu2dHR2jalv8Ik7mahxTYr56eIaTKO7CBztnkrBIlr5njCsTD06ibcLkf7fcpiY2NbQC2L/oV1f/lxjsbK82teaM39I7i6k", -1977291070),
            S.d("vt5xVfUldF8Gld43LwV00LLbR5ez60B0", -963838596),
            S.d(
               "A/n/wNODcp7htrj3bmQYrZQ77DMcMRgAuxy/Tm+EvlBxeEyh2zh9jhltvf1StpKhZdNT9O5Yb9L4e4cUqDTiWNuU2kxq6hXbvY2riOAW73NDCfFztWVspz0cMy9gZE89Jd6/8tTzYnOcuh8EMIP4V0YiKJaHZm3NhZZi6U0F/qJbISSvh+3ktKZrhwe30orYlpE=",
               1944090877
            ),
            THIS_ARG2,
            S.d("JcdLrWANG3lcdyt1XaE=", -464497873)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "9cCJCOeVglrGJpu0HCifOby9YsOkbLEv3uk00OMLIMnO2yHZ0vk3l2VgQawgBojNbPX+UVdzrtAcuSh8eLZCYg+Gnybq19ZbT6EM9BuVPz8IlFFFB6PW0iowH9q1KiZeCnM=",
               -1391812219
            ),
            S.d("5pGbzBO/Kex/sSq27G0FBiZui9Q=", 185008964),
            S.d(
               "VvolkDwq1W6rQ1x0efITIfB+f1jeqAHg4SkACNmoYwrQ3+tJ29bUdc9QEQi4if+EwWJ9IvFUT7whuSWB086aO0JdinoyEkrS9v4g2hhSXICdUWq1h/0TFB9LtESFeSJd1YQ46G+yJ2o=",
               911503090
            ),
            ARG1,
            S.d("C3a7yEjdi3o=", -1670335467)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "7p0RDEpPhUnQ1q+JJtMnvZhiLiHD7EPDCN71WARyfNwYbFFBfoJKVdJtiTw7aY4y/GgvdhX467q82DHpkt7ENvmg8D5bD/+aaO4wQ/ymcjnWCxsp3lWlfn13eP4DTJWw50Y=",
               378940675
            ),
            S.d("/w+Pvu1gHFuOQoWDV2ABfd9asg0i6ZlH", -393934443),
            S.d("afckS2U9EJYIlHgvXd5UgO+N5xG+iQDFt+V1t53+Wuq9hqGHaXy7wbQuXX0mSA6Qh+P8sLPgJcTNE600eT2uRQ0rmZdpeHZXqPqDBQ==", 1278118723),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("+qMwkEJZ5eTnhcOnHbM/Hya6854=", 389824427)
         )
      );
      var1.add(
         Hook.cancel(
            S.d(
               "2sttqf4kEJkMSj4i0wmOdApf6lnGGD0nTNOJwxXVQVGlB1l3BSJ9unyExf0wNjopVSM21J/3eX36nPLdqmKwJ+rH6HPlZAvxibO2nuxMTK7jdr+fJRX+qnrMnIBDsWdpaEaETiW8",
               969195847
            ),
            S.d("v535F2Lut7aoF/0aMvQyhHeCjzs/jvvs", -159789172),
            S.d(
               "Rlyjv5WdSjgJFKqo5l1X4l3uITfEuSwuZqHJi+3LEhLbig4HoOrrOBqjutAb0n6lOFyrIXC3QhBPIo/sNhsZZrKhOnL/h5u3lc0Kh+Jhmw9ZQfwOi0i+V4d2JQsDoUKCuyPHTQ76bearSeCJ7eFyG2eaj22oTmQby0jS8+Eu4hAcq9K+RSatfpREzdfS+B6YN54Ftg==",
               -977306708
            ),
            ARG1_ARG2,
            S.d("kxY8+o3gAZD+uThr", 633075148)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "e5XGLYbUm5U3eO3FaNvfRr/ymttpyyj+z+B5cNBFHRhcCUp7qLtJMYKG30QHUaTf3jBWUYxHLbkWqHgFhlK/jwroy2hjPPX1V/nETnUoWmhHnXP5FBayJoeSsjW9CJIu0gwfNiX1",
               -375752053
            ),
            S.d("Ae29ysWWYtUUK1Z8vVPHeSKVIIM=", 515001097),
            S.d(
               "kh4hX/yYrKuYylOFodfdRMjdjw4cELGxc3+TJ5D9qWvEThnydy6Ckq10/AxQwa8iv4t04Tj77UWnGJh2D4Syx2cg/33b74pZ2wA0cm7BOZhWmFs8AABegHszEQwFZ1bQsyRRAarEgKdht+/1YpiF4EAzJiHHlaYYCvXpfIg0",
               -1117744903
            ),
            Hook.Kind.VOID_HEAD,
            THIS_ARG1,
            S.d("dqEKA3SzY0oenvZgkgCCPQ==", 1823799120)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "BTYpmuR8R1ETxbn3/EAC987UNK4jQOtOAZwTRlwsAL56VfXo5lpCZF/FClZ7NyUwT6AErWygdHAYvQXX9iYILtf0WjYCrMcKsjmYmi95U1zwxSacUGVWBBxUssEEsfQ+LpoRsE+q",
               1270673097
            ),
            S.d("4BbGudRmb65ncu5oShzMtNuzs89UiDGmZvWIw/90he89KpwjepdjNg==", -1597577035),
            S.d(
               "BqDN2K4pPpPL+S85U3CWcjQEd3uohqSxnf/3+k9sJ0ox6nAxtG9B7vtVu+X5LKLVoiO5spVoRiC8On8wnuQInrIt60AmfAsHaUue7XlRCR4mjr/lvVbC3D3GUBESGmgEGObY+j1W150pei6G+FpxWgSTBAyEdd+Vi7VTR2uA",
               165648567
            ),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("6FE82n2yA2UloYPy", 203157426)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "/WTsNUCsvy5UepsdcffNNhIizvUfH2CpgJEGes2HirFxz2VcOUeT7gApAeTQykZHRd9YU1seKnzLjbJmnQCk+4UHKuDdhj1k8oH3uQ1Sdl7kQvPUsl64DlV1IYlnsn9yRm5br+469FcsMTmTlSbIMnue",
               1890615442
            ),
            S.d("tZ++WxEZkISqriGmFSn/QA==", 806504518),
            S.d("WkFMkoZ5Li70USECSvSH9Jq8zqywW6ol12NuAfd/j6Zem6ljHkADrNY/IoR0zfa/t/n2rE4yV1huRLHsKNUiQxY91Av4Ojd87csAyLSdDZyzHvS4be+SWXDFDD6pRg==", 878845486),
            Hook.Kind.VOID_HEAD,
            ARG1,
            S.d("Yn3mzhUEClnr6oCYq9iPF7bXNvYL3B2Z", -165481229)
         )
      );
      var1.add(
         Hook.at(
            S.d(
               "PIVu3qxclvrXoha9M1qXZmpn0gtHsL5XisQNhq52Iyoi+ZFE1cNyQqFUMlM1g6++FaUrm9+M+0YtUiiqrE/lRw5+B/P9wdQFzv3zwZXsG0I9vvNPBV3kzQlmkt45tuX7YXk6WjIv6VnWaFQp7RXJEaC6",
               -99120353
            ),
            S.d("ZbC8i2sKgtgbYyQRdMbeTw==", 2023815425),
            S.d("GWVtZ06UyAJpJaIaFc614mj5zk/IDAmLDWSgDANvoWHsClx1RWNbagwYDIlVBEYjsTjPDXvlyM60fmRRwnF370THyrTokvsQTah7Xz/rqxdKZh3vBwmlwbsNIVss3A==", -1215871346),
            Hook.Kind.VOID_RETURN,
            ARG1,
            S.d("SFSTD8LCZh+O1wlcKE5i1l5xYetL+w==", 1416298941)
         )
      );
      String[][] var2 = new String[][]{
         {S.d("tfAQWtw8o+TpqrELLhRe/JK75IEUiB2pcOA=", 1974451109), S.d("UGw60O87uau4xaTjEKo=", -1396573568)},
         {S.d("foGiqTAzMsrOepCxsyDuJhwvX6X4+M7bLTnXE4eDOoLiIg==", -967918489), S.d("/Bdwyv4ka5pvCyxevLsi7nfhK7bUKA==", 1456500170)},
         {S.d("Ai11Vm+L2cNAUvbCq++bvy++ecGigjuNR9KOKC/9", -759485459), S.d("HK902h6NYHqOwvcoiF6kD/z0", -921172555)},
         {S.d("paVnAIAaSLJwiLJKQfQa4BoeaWQ1l7e/TkJ0PCenVs3rg+xo27A=", -1765908898), S.d("e7Rz6LSxMI8gPPAtdvM3Zmpo04C5OE7B73M=", -52688762)},
         {S.d("caHe+5u711weqrTnuJgxv3YnFPv+ktdrKgZ5b02A", -1941433821), S.d("cpFP5SAwm4QZYtXWnympqX+0", -326639058)},
         {S.d("61EZEXWGTpkek8izon8iZOMXcl0nQPi7V7ObUlRuEhvOgrOWgUU=", -2052610787), S.d("VNu+MVMGEhF1PCEhRcVOGieBfGZe5Nqk9rA=", 1062779379)}
      };

      for (String[] var6 : var2) {
         var1.add(
            Hook.fieldRedirect(
               S.d(
                  "veGjaYAZC/pXhrXvZRnHVX0X245cu3sDGZ3gQPwoASImcA6eDCR2Egf/pSMHKYKxrIyWdhaLaA3YVnp5svLiR9jHALyu2PFHVOYV63+pha3YSN23ufsag1m3zLndOTD2F5nyLullkio/GGdhB5uzWZTS",
                  -693954067
               ),
               S.d("U1Znq0cwfLk9B+eZghyvFA==", -463451238),
               S.d(
                  "takdiCuT18bmAcJEK0RdGTHuzNev07JqlYWulOU6+ceTaDUDSwrn8fCzll5hluMSt/wL+ctskAirv+gOTHd7caRRVLMMhJ7umjZExr72LmAoLXtRp2pQfLy9G/qzag==",
                  -1450642293
               ),
               S.d("vmP9slFZNyWdrpE2aoegsQmXxr51yOQbz9tOfMwrMELDG1oAhBniksvE2czgrjUokSvztFI8LkCxVjC5y4ZKvN6WX2ouwPdIbXQ=", -47723060),
               var6[0],
               S.d("v54=", -1368540481),
               var6[1]
            )
         );
      }

      var1.add(
         Hook.cancel(
            S.d(
               "xYyGXZ3Os4MqUpNRL46RjjsQIRg2uf5gJTAzB7jOh12evMWpadKcC1a6cdoDxbgnwF2U3NYpV96cZdHLEk5zmNmfigRE9HSXziYYjT88HI4C/K3O+rkyW1dmYBSb3mKHxsHKcRasPKrV/mVsCNC5Jhzx",
               400305035
            ),
            S.d("xvlgsq0Jy++gBGP/ib3FNdILJEM=", 1368804413),
            S.d("c2dVGsOXi02O4p2YCQMCpfAkHZJ4GNDscXyjhKtDuhIzpCR2JR6S3KwoiFO4RB41toS8qWeST0DYRhPjjbtzvIC0g1kP8UYn6demOcTopkNDEOeB9PtH7cb7", 594300141),
            ARG1,
            S.d("NdbxWJMvgiyjLEDXNrZnGw==", 93527917)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("javjsaBjnR9BxblGEdLULcctCB7KPYonoGFE0P4ib2/LAqPiwmdfu1m+p9uXKMtm14WWjD+++QERMxENYiCLXne90WvFElkulV5VRpYwKaeoIqEzV8yHOw==", -1998050435),
            S.d("D2P7NEdXYUjFTOfSAfOpabJRGKclxeve5S20we/sLws=", -289928405),
            S.d("et7WFkXeIxI=", 1204291825),
            NONE,
            S.d("jymPJ7R2MOhXc/Lb//A=", 988508929)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("X9xfLjaIEc1HhVEpn5fz8MwZK6G1nULBoQEncdng1bkRwP6fo1uBBf1Y5gKZoUfNndnq07tOyTExhSkudxM95d2peRcYMyB8/HDW/i79d2DnStF6KzIsuA==", 656466710),
            S.d("0N6nIZFw48Dwn+LOp1HXZS9Awdc1Zsgn", 1711651494),
            S.d("eIBAyJaGbpw=", -907330020),
            S.d("6/jy4J1kOP2HaTP81W9sKZ9it0oT0ZS1Hx+6ekTQkUErRbxx+xt2sOsgBjIuzeegm3vHOetZRxmQDytr06M1c6JFbW3QvXmkDFQ+crjh", 1711711950),
            S.d("nxEdEDwUGySWhQ/F", 898573999),
            S.d("6nXaxxMo+cfpy7b+nZjeNpjwsU+xY6hM0VLkKzIa/gTQm9+k5W8xBvuwpIDGagrPBAA=", 1781404809),
            S.d("DRudxwbeo5crhJGcO8bz0Uhj", 711061371)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("eAyX5NhUGUCRWOqYCvFWj87aqFh0cabZdnNDy2ftfBxdqm0GW1vICx+1kshIfzrFkJoq9ueig8cbq19ZXfmY0i9NeXDBGMSwktK1o/RP8YA5CEaswNrEXg==", -158005819),
            S.d("Zn5LpCuk0WeHhDYPnp9uCg2wC8iOe+swAsI=", -939771374),
            S.d("8ncL/RIaAIoGM8V/xILCjGhf8Tjwo722SLZwrLrU/K2dAGGE4Y1gckXzM8wjyoiDTZihPttJLmDeZj7QVHJ5Mg==", 1117567150),
            NONE,
            S.d("IhMbCIrNlC9Wj93amrEH7trt", -1785175735)
         )
      );
      var1.add(
         Hook.at(
            S.d("gDlu34OTq9wwfALAywx5TIaNTUDxPrGBbMgTyMSMAaiGtM+qy2LDaShgAghtlVwAHM7Tx0r6TREcd2NhZ2war/0jBejsxlLlg2cTP6/6tL6RDVEy", 2004166918),
            S.d("mjVRS3GcEuseLbGweIfmRkuQ/4wcF93sfKfn+F6qR1Vf6nTkjhGD2En2B3/BYQ==", 705686405),
            S.d("MQR48YAFZ3s=", 524371364),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("g90DR4PfozTe4CS0zLEOW2mpW9YUxnxGfddUYIKE4ZI=", 1304581524)
         )
      );
      var1.add(
         Hook.at(
            S.d("7e2g8vZYLIgePUjrnpQXCsoCJ+UX0kbKfLnJQLr3PJswW8J8gvmorjb94fNZ9M5Twotit+DWQ6ZQNHmvyVxBCs6+nQNuGb/grEJcGdJMLfhhkccP", -2049695302),
            S.d("BDx8Y8WEmosfSOVARCxR5B3bdHS/moQOp9tIT77lmpxFanTIrtUo3W2jJT6clw==", 1694948103),
            S.d("4Mxkncinsew=", 1977796766),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("eu7je20W0I/9pdtgWZ4YZ5jpacXVQAuPJZV3kw==", 719777568)
         )
      );
      var1.add(
         Hook.cancel(
            S.d("nW4GPIDs9W5bcrCVkJ3A+w16VeRieToJmiZR8eMq+zRsuZsUr3pNUvFGDiHAUyih54REg4qv6ZQPSNwaQxnJRwi3aqy+37O4NXPQI+9MH+jMYaQijaJkX3w7AujsTA==", -431625185),
            S.d("/dubCiqvB3bWcetxJCHtAbk8PsPOKNgzfpOi7vFsT9Y=", -1594920487),
            S.d("K5kxuSWNMgUJJwux5uVrgwa9X+Xp5k9Iizyk7+AFRyMQoaRfVCukyObgkVybdNOSicEdKkcrdCianPRIc8EQ5xvPdqQUoI0v", -718948179),
            new int[]{0, 1, 2, 3, 4},
            S.d("uhdDhZA6Gw6AzmLLl+DkPBaSZ9KSx1DnD6gcOg==", -2146607477)
         )
      );
      var1.add(
         Hook.at(
            S.d("G3NNsM1w0uez5ThXfzqlnW3TpSaGeHbGbmMFJLTn/y8uNsmtH/4tSVOxhz5HMDfoB9rG7IYQZgbtbq7CxfJTPaUgmsWemHj4oBXwoRnbplAANPTageg2nztkXTz5xg==", 294223843),
            S.d("DDvSClJ99TotbZ+Q+lqOntmGI33rGeF5KV6ttj5e5+M=", 541085247),
            S.d("E3ebc66LnaYbJx7fDWG2KrTbC3m7ZCjKvP5XTm8gPLYjBOg34ShxWxQSXh7+gpXYBjhJqQrnWKC4WJW2e9XgaAwkmTrIUxKy", 2031743281),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("P33zxZWAloDtzCz7X9myO5ZTCt876RVGm1cXU4Ernjk=", 1705295281)
         )
      );
      var1.add(
         Hook.at(
            S.d("kqVBTfcRdQBOVgk2Lhq44LNhqyhqaOzUd1EcBY/Vv8V3Q2YR//wLXgpFEBmlQ/IcZDA3mLuoSMjjgYCfcLiwq6zq6YJS5Arbj9e0LNs1t83DEJ6iW22ajlqAlcElIA==", 705499574),
            S.d("/AClljYZ0Jz/q0fGByLkpJpUj94=", 1753425799),
            S.d("C65CH9YJ1AWAwF3j", -796303475),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("uTKGwdiJ8Ek2RJxYomWK2FpkwK00lMTA7Xn9OyQzS5vkVQ==", 1711521105)
         )
      );
      var1.add(
         Hook.at(
            S.d("m6g4VNLkv6VjMcBrgFgxlrwmnHWMjdgouW1j1NB/KllY8c2YP1jXCpZqti1gwZfGNydzY+I+96AAi54NaZy2LFJhHdY=", 1870420506),
            S.d("8+6RzjZsSmZ+4CJ7VP6v20XAPXlUCzwY+10cBcr9O2s=", 1828417098),
            S.d("7efdOEvT", 278353945),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("bJNVTXH3l7Lqkw4C71j8LMwk3RXrk0vUUUORuyFZ45M=", 1736640752)
         )
      );
      var1.add(
         Hook.at(
            S.d("6nRhZqDPxFIvovDInlIDLNV72NNN82aYKBerJUSXYfj8awubn0/1EkD3r8k3X8X8Vc1OaDq1RnT2redOaTCR6MJkYds=", 1877734781),
            S.d("RY6GjiPJyjbzCQjoXDuV5WM4aj1FZ4Q0VrFhuU4WFGnTvoMeL50=", 1625304305),
            S.d("0CYRxzcp", 684443228),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("o7nXC/GXmNUIF8dMbC7YuNs1Gor49PLpBQBgzq7OkT4gVAxtWQc=", 713000189)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("G/qI0rLKCFJ1rYny+pS/+YuOA3WDYDVKozi+ZE5nIzeN3ao901GHdcBG350Wg35uoft5Zu4mwPT+6+MOhLXzTmCw1ROkQH2cwew=", 869413256),
            S.d("vU7ivJKmr2DxMNr67SG90rD84Bcp5UMzlqNUHL3oAfgzMA==", 439676026),
            S.d("23aVmlQIrAkAEFEg5ybo8OuxbIflXJQFxKnydG9eNuYQR7JmhxhkjcQVSRU=", -1817924486),
            1,
            S.d("VE5mPCfXgzxzX2owhkSC8Je3B7Li7D3Fxz6tP1Bst73U25VT", -423638219),
            S.d("yzRG7oljPndnBeE7LbKRdQ==", -735126599)
         )
      );
      var1.add(
         Hook.localWrap(
            S.d("rAiTBoHMhLnoMWInS+UenCkApH7Wd+QNjOfcciFFcxGe0NVP5qVZN5FLVviWcz44gQ2tpU5lCA+2GtJlPItvE4JCyOmY8twiGNo=", -1933205124),
            S.d("mlpUEaLF85vxqdO92wej/4nHqECc/qcFfhUvtQ==", 41657835),
            S.d("sSDhIiTND5uwaYVesxENLTwKjMdN16JVM6uhoIFnCzQRzL/dWITs7PGx", 1166707017),
            1,
            S.d("d/IhRqo240chJCAjWzOovpw409ZIcE5vjevh4PxKYNq2fh0P", -2042043089),
            S.d("YDXolendjxEY9Y4Dt0dGJA==", 176547176)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("eYjJyKbUswNVDbSqX02phz3lPf9hJsJf6mxSvvtY9LbDH23ncYFV3QbQ+aRgEGIq+L9i9qXwZgdPR7gxBPpden+eEpA=", 372531565),
            S.d("33xmeFwxqLe4vFdbHTOE7WHxpIArWx9E", -898521667),
            S.d("wFQToo7CgivCBDUfej0EQFPZ7PrPGqgE2B//KUYST+BiJlpNRkWrgMJg2+iQE3DCLc/Gw7JvtW+HtoOtTkhvMNMfP/CfQsDaHiI9XtPAF6fl5gv4TX/p1uC1zrUMmw==", 2005004228),
            S.d("70XLD544fFd0SFVfj0GN5QHhuGZqy+uZy0NemMit9n/jhxqtV8Jb8uQUNaZDhBezYFlQQYrswRLbWdAGbh+fc7xfy4FIGpGwiMRe/KY4+R65xICr", 1406402577),
            S.d("Dr8yBfOwQdEPnoecUAkprV4TPnlo7cnTjbr3DfI7", -1006352837),
            S.d("mmY=", 2125483794),
            S.d("BJEy6GtdzCHFFczX+87tiw==", 1932335200)
         )
      );
      var1.add(
         Hook.fieldRedirect(
            S.d("BHp61wbWsGQPob5IF3ZBhYq7Mu/cQOvAn0OHcRSdxicYQfbW5EZRM6m6gGbEyo0ZEmFvZ8/2iTbNbjTRA6FcDLa1J8Q=", -1960540819),
            S.d("m5BkZ7l7DYxi1sIdGcDH5L/tcMoL9lHw", -1376601985),
            S.d("BpOvRYZGW9qgFxF4owXw5EnOworl9gD7tofgieOuhQ/ExSR/+4DPQk12B585rSbyfW05EcaFr4VGfzowT83MtYG2qFWun+e00tAfoxJdgz2L0I5UTKTcpHKnjXvPMg==", -1875355353),
            S.d("/J4eXVFRCYaxdmTdIbDLWOIapY6G0QRfRYfzi3x033fX94SxPZ0WT8f/DmWeBVYAWehrtYKsIS5Ah+nRI2Zb2IXz518QV9tuspKPm8cn6QG3ycsU", 1834455692),
            S.d("jMCEVmDYDnNs/cz7lKLTxr6wlU4=", 1285786524),
            S.d("z0E=", 1286910212),
            S.d("3q84dCleG2BxeouvLsA=", 1617792219)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("PynUQGeOGyRgP1cywCftU588AfFoO1BZ08ZS+jjW8qe/oYh7ETdom4vi/xLtDvPrNkhzjnDH+fPv8zvwlLvXX4DZlhz1x1GrV7KwMoDsN8o=", -1253643963),
            S.d("/y61aD3nYpzKVVPafVtMahOedwiYlLGOglL8QA==", 933543210),
            S.d("FUNczsmTnnFB0gPYrYYG1Bh2uVeHSbm2fKHqnzRAuUBIWwS0nmtVHy3d2zu5dzWQIAlH37UsyVq06ZJ9xkSSDcT8R9b9YVKeWlM=", -209871825),
            THIS,
            S.d("W6vMoldW3jAwKQtaqFcqaYj/hUpjmhnA7g+awOpavt+zZaa3r+YSECtltCgfhMvCzg8T/LflxC1mMkLT8z0gicDE", -313274889),
            S.d("58f1yu4TNHXQRMyGhjT3zDpD9tE/RA==", -631637742)
         )
      );
      var1.add(
         Hook.returnModify(
            S.d("kuWKw7D47k1tOqQcFCzrScGqFTNiSFJQITGs91w3HHMf/nghatTH2Gbu2ylvN9sz/L63+pQJ1D5eu+53zz2qNY0GLxh29uYrl6HEMZlI/3+ib+QpG0nYoA==", 1703660433),
            S.d("eQ6ihfsVL4VS7+jaf+4YSEX+iXaAjVNm+64=", 1368044591),
            S.d(
               "DJlVmU03ZUzF96m3SapGc0z1H4mp5niGe+9E9Sjn8WTgbQ+d6bMkdDUc92rK8VLz+qGHuSLwidBSRc7WVpw25znfLeEdfL4MLWIz3T5f4LFf/RC2fgswbc3xdGvraIM6qF/HrjtFSjGBWF5p+tY+cKTzETEfEVTkIhlPhBChVFZ4BxlNzd4n2w==",
               1826569035
            ),
            ARG1,
            S.d("GVVaLs922q06kVwgAMJQLpqBhRjFJwda5027MAW9Cos=", -1556678824),
            S.d("gNokq3K+eMZK3FfxExPl/T9LJ58=", -1670707711)
         )
      );
      var1.add(
         Hook.at(
            S.d("WainWWONvmHW5Acv+kszgO8BnxBiCyt61yrQykAs4DcfRQ0dBkBbS79tNaTQ4S8OBKKLNpfTTswjMkECnt2+SeLq0g9AsvuJyzy+WXXpICFjaedup/m5dA==", 1875724915),
            S.d("V+2TB5MflLvjYdKHJYgZod0cGv5svH16dC53rVpqf8I=", -1687966442),
            S.d(
               "FkyE9UoEmBTbtVJj4+mwX0HKdyrN2F1kahzipYFmhlvpVdWugiNKUHRMz8aoQikwyThx1UVVAux2Lowhg6M7mNuj7U2RFPGzPCzT9mAFHbrd2SF/mYZh+3Ea+uWwmhAb4bU5CgxqSXAK/n2O8M5H3cNHEO9ydFbgHbtnOQjiNS5GWsnBko+7d1hEWEG2dy0T7KPl+VdspeVztGhOqf0h0eRwdU4=",
               -620619027
            ),
            Hook.Kind.VOID_HEAD,
            THIS,
            S.d("D16jb64H6RsNylL6Pv33oA==", -1959913374)
         )
      );
      var1.add(
         Hook.at(
            S.d("G8R4lca78rUH+IbInPXk1ZMOAgfQgYAKs7exVvudU2bQXZSidwOcNBU3Vxb5X5hkXrazzBTWrhcRNDO2tkCVB2pIRNVCH7ce+ovCsW1F/KEuDzvj2HaOEw==", 1181463644),
            S.d("uPRieEE5M6j004YHDJWdkm+ER3fD2O77D94cMQgNNRw=", -2045561430),
            S.d(
               "pBPkWv6liRcNCEcIgP2C/FmduvuwnkJR9ToIl6uH401POzHmLc5n3/rnLhDR+iWEA64PzlxBKVrLi3LxadSp7cy2KEIRgS1IHdFeeKmNSHmQoTi7zdZhd0SJGAn8SH6pibhfaRPv3qoaqid3G7fwvTZzg3oxEHPdjLy94YYnU64QXJ2ddbgJMSCtGKSqg9F6tSByJj7SI4JzsVqq3EkYkVTH5vU=",
               -149014
            ),
            Hook.Kind.VOID_RETURN,
            THIS,
            S.d("zZ+cr5Iz4I9KeaaE", 1443051161)
         )
      );
      var1.add(
         Hook.atTyped(
            S.d("LshXUvi0fNR8B6Gyuqfqi2V7DH+LsuEL3qPIYIVD9w4jRxWRurJvFynDLYcFXY4uYNdvLzJfBFT5foU5w8I/sRBlicRxVIlNoP4=", -585642188),
            S.d("PxzVykvA24iqRzSelbpNS9VCbwfE7/XZ2KQ9+C2mjzUKapLGTmbKCw==", 1196525648),
            S.d("bjmIndtsvT2NXfcBTsNYBsY05H6MMbY319Zanx4qo102a5OhhbBk3ExLe4nHFwNy", -206704444),
            Hook.Kind.VOID_HEAD,
            new int[]{1, 2, 3},
            S.d("5D7pNc1LDJky/U6iXes=", -65718262)
         )
      );
      var1.add(
         Hook.at(
            S.d("jHidHib4IdPnkYcgqkpcQCj1SiI2abpTiaj4ALUdWyvaBdE9OLNXPtdM0Hb4z6LJZ3gn9/yY6SThu1pOpp/t9K8MYPA=", -1514844323),
            S.d("BHmpWzJ7R4VAEGUMSagmL7kj2LGMHHR3WN283MVdayk=", 647785064),
            S.d(
               "iuSu3sD/djxuKeRJIFJw1l7h77+H8m3XXKafaMYfqo8OTGgrqNKdmj86zUxfrUVau9Lx9RWjNLDIniA6unK4fOZynFrFj5IulknZ5D0zphLo1/pzDjFSCfkBZ6Z7gpRZkbDX3jD6GBnLZPuC5ayEWKXX9Q27IO6WqZLoDfC0Fxez01v/+bFuxQGqakcEFVly8oDOV+SckPRTEMclU2KlNCHA7LT6w9VgBEx85gOl",
               -341367139
            ),
            Hook.Kind.VOID_HEAD,
            NONE,
            S.d("WDFpXeGGzgpVM78qjcwMVQLDZ9iZ7yAC", 1070425949)
         )
      );
      var1.add(
         Hook.atTypedStatic(
            S.d("VCOkReL7Q1wD5DkGlodmePs7KBpSuSQ8v4jKy+72euq3g7kQAGkcihPSMjwWBAc3wQgBTD2hebo=", 28921549),
            S.d("Ian3ZapRNdwgWv87hiIoXA==", 656904916),
            S.d("g85n5wPgU5DZpnc3LFDxGw==", -590347561),
            Hook.Kind.VOID_HEAD,
            new int[]{0, 1, 2, 3},
            S.d("f+CbjqyF3GhE6Rxl5aFym/z70oezAw==", 1358695045)
         )
      );
      var1.add(
         Hook.at(
            S.d("m4ZplBLlu1Z8SeiRePcf+khUWK3mE9O0uY45IfyEk6HaHqEKFh8zk2SnpufCp2UHdagJBMfKe79etmYZ3aD9loScHRs=", -78655815),
            S.d("xEDgOjzCsSxiHRMCOmnq+22/jJKuHtAXnHCkVM+hXc0=", 961321879),
            S.d(
               "yjCstTDhWUELliP0PR/WUd4/pDgqswNLZFPWV32RG2TGs3oVngC4sDVUbtsvy3F+Hs3VIg7sKEq86dVVgpBjjf7M+FePugC4myZEHrgKiJFwTxugY/26CRVb5V4Yh5Jjt3EvAPXLAS65+rEhUl++YUudY5ghwIysB/hL8+kF2gY6RK5AnyjbFvUWM9wlIgtGl6R1H9H1naH4yfeBJKBS568dq1qDR7+pxAc7hEjB",
               374646762
            ),
            Hook.Kind.VOID_RETURN,
            NONE,
            S.d("w20yf06wlNJUqAcXGUKFjvTsf/dGFw==", 1622337278)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("XqtsALORbkb0RbnjGM49h7dmA5qFwFauwT/Inlmm/Z/jBiWQQHmYlkxE8oyghL/MKWnmr5FRjShqFPjEOE3hK7AxQEskT1irzEhK1o6SxiXYE1oprnEK+fjh5zs=", 1928011920),
            S.d("mHcOUqDeXgFeFHObifMKpU7R+YsizPCzamTq/AVo", -774510152),
            S.d("H2uHamrjWX3L3AwDaC2c8FeJ8pdJwqWI2NdinPxqYS1Qubm2zUOCU6mW73Z/fzaA5PeJ7bohEejKuHrIMlO3MSMS/XRNmebgnXmq7s4q", 1997686647),
            THIS,
            S.d("nY/VY5NiA0vOYu/Dnrsx2c2UB00Z6Sj2sjhsdVSHVQeQ5wobNl9fvWJxmf7F6yBs2eH5ovlWDC62cu4e39XV5p+jy0MpqQ==", -510835115),
            S.d("MJBU5Gm5UCg=", -743675350)
         )
      );
      var1.add(
         Hook.headReturnOverride(
            S.d("4B55lZq0eHtW2YE7BSZpZHd70Y/x1uMtxmxug7lRnxRRVMCWi42twFmGh+uhzEXGv1RaacM4K5AFMhr3pOI8dnebaWdI608pnRwLIq2SLBwjKwWbbiFq7YDG06s=", -1724534932),
            S.d("0Ff73RbfIxoe7X0TJApiWYarAZd/Gw==", -1524669539),
            S.d("7TuqEumVeFfpnjxLns1gqveAR0Bf3yLZzx6ORYOpuJXN1q9ARHdpvA==", -1462419731),
            THIS,
            S.d("CQcWXNpCSsXwDR1RYd6BaqfKuf7/JxNgmZ3F7NhgfII=", -1135363775),
            S.d("q/NNQl4KtRQv3DdPV3iMKSoR", -1842844557)
         )
      );
      return var1;
   }
}
