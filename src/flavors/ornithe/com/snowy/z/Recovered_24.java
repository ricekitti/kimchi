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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_70106630;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_92086655;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_97645581;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_97645581.C_40495590;

public final class Recovered_24 extends Mod {
   private static final long COOLDOWN_MS = 10000L;
   private static final String PING_NONE = S.d("9qJLzqVmK2A=", 399537690);
   private static final String PING_IMPORTANT = S.d("mluj1OVWpg+YGMgMbanEf6kb", 1692345962);
   private static final String PING_ALL = S.d("zQjz+uSk", 1311551212);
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
         S.d("MRvU7ZXcEag9G6ohDeRogGsCc4iNvw==", -1568553948),
         S.d("LeefWKC7p4Wc5yYbaM8=", 898654988),
         S.d("fqSMYVOtIO4/EPpbVGyga2xuzakQTryOOBMLufYxkWOB4w1SjPHKKX5PjySWfgESpxIJjz4EPH2tCn8ReLhBL/KI", -658529884)
      );
      this.partOf(Recovered_1i.master(var1));
      this.ping = this.mode(
         S.d("W1d68YNoZT2m2A==", -1993557289),
         S.d("R/1R4n5ovdo=", -1059053366),
         S.d("Cb56FJ+7", 1365070808),
         new String[]{S.d("epJsntmkeW8=", -606669213), S.d("/+7ACkeJTDmtoiTtqHV+E8rW", -1045844068), S.d("DRl2dlMp", -1918222371)},
         S.d(
            "T6dpveZ7wtozjkJSkSB3jX/yhxTCy9UoYDCDZ1+kGBVh1eqDKx4jeGfen3KafiOEjdd0bz9ABEVUZGL1gZdFPvjyOg2tRSrQJdnNEQh2qZ6BNaJgl4vdGEgV8rSZeUyvsYH8rPRGfeZaCF3Y6GOmMAgyeGMDiQfFqY8Ef+C9PWlOrYeD+Ts5AgiNSz8zYowHMXurDIi7Axr1VZZoUD6t7+Z4I7nzrtwLVOc75PbjJN7e+ilH4mxwkg/7QNdh1xNfrEgT3ZKQRJXUp60+GZ1Jr2wfMh0=",
            1052479351
         )
      );
      this.popup = this.bool(
         S.d("H3iYFZ7xc5WU0g==", 382000762),
         S.d("qG792A3nyO6/7iAkibazU0dJ7h8=", 1126843575),
         false,
         S.d("8dnBmzznC2/jiqVZ/Jql/G+z/YEWBOFV+qhK+72tkiPLDsibn+qhCusFGDlZMLv7xnqmx7ngkuMtrMbnLgLigD0609LDHR3k8oFyC1OevHU=", 1407821121)
      );
      Property var2 = this.bool(
         S.d("qiuV38huxU+sZw==", -211003808),
         S.d("TlUnOvAiryU6bhzAOFX7BLY7cio=", -1648831131),
         true,
         S.d("CzUl9qSB64Br8rrCqMeLoAojp4pz/IYY9lAagBW1m8CScu1xoaii+RqyUThaqzLT", -474344686)
      );
      Property var3 = this.bool(
         S.d("ZvvtZyJl2z+lhA==", 816328972),
         S.d("QFGGA4nZk+WZSM7ZvVK/GN1dvGTgHDweuLs=", -1311105847),
         true,
         S.d("wZFOAwarLY0vEamq3fiZ+nrvY9akBCW+FF9tH+eZ/rBS4/YB0jAEaQ0nXrd3p094V3BsBA==", -80072055)
      );
      Property var4 = this.bool(
         S.d("aSzggdeiv/E7SA==", 1736992140),
         S.d("Ru2nM4SfuTVdzranDBWFHQ==", 937969294),
         true,
         S.d("De9kUmhGNQ2i7P1h6GwsjsQvoZTfwgX0VrzJvHdCWn8/8CaW790fb+Eb", 696172379)
      );
      Property var5 = this.bool(
         S.d("V/wMEyb0xE4Bpg==", 2096517601),
         S.d("5O3kgMlYXvzVQX+zWNe4YFAEuoyWdaZUjkRF7npy", 476241608),
         true,
         S.d("PhDLlYoJJ3cpqjgnu47uN/wC7u4aAukDfWL0lbQyrebJblncINj656gctqxOOhbJrXSkDenvlFY=", -1874206827)
      );
      Property var6 = this.bool(
         S.d("NE7UWh1W59LeCw==", 1177276200),
         S.d("2UlyOPRl", 112599773),
         true,
         S.d("tUbm0wF3OrmTP4FZvrFfWJPpzQ6NI0K9UOZwLlKSR+NGYddNd65uRFByWiFonrugLRagvAzjY3G+3olL72nILfw+J9VUnrlM0cNhc3rvAGo=", -1126946750)
      );
      Property var7 = this.bool(
         S.d("8RWFOqFDixPc3g==", 1993805804), S.d("2tI8Oa4e", 1106716892), true, S.d("1F1RZBl1rlkRUaMul7voTuatRWlCc7x+ATTWQQ==", -1075625594)
      );
      Property var8 = this.bool(
         S.d("DXQzUxZEPG4SjA==", 1268121250),
         S.d("dKMXGHe7NM+A3cnZGac5cg==", 1528216869),
         true,
         S.d("PKTMZjikAqyCus+q6eYvCbMtDSU5ufmP8j6rboQxVpFqdJJTOqw=", -889369806)
      );
      Property var9 = this.bool(
         S.d("UQAh1vY+bN7h7A==", 199425509),
         S.d("yWkjCOpWRxycMwrfRWA+MRbXmhAkSQ==", 589770580),
         true,
         S.d("uQJ2SW0EB1ji/qg+fVFTs4AOinE4meT19yLbXRREGVkmh2HldTnUQmJkqBlf943VEcY=", 1613532824)
      );
      Property var10 = this.bool(
         S.d("7JwhAzENImQYIA==", 1800282282),
         S.d("wYt6hbIiINMefi3OMyqgCwqv5YI=", -1861225051),
         true,
         S.d("7FKQ4nbGdBpOrLBu1PEqQE5Wv+ybtfVdhxKPIMyDtNfoszdclrtYKZzjqRq2Ag==", 155933528)
      );
      Property var11 = this.bool(
         S.d("zsWnFOUiPS0/Gg==", -424060501),
         S.d("Ek5vxjkZmrUW4q2W0nE=", -1519374216),
         true,
         S.d(
            "prKNcpg//dl3b9GFWUagt4yWAJvvuXpB3qd1Pv12IH2SyLniXtTYcJwiLT2l29sZ2fuovSa4iXSfp/xdRE7l5DPpviTM0CK1wEGUtdbTC2eyuIIM5+ZNttu83LxUbkB0PifQ3HHM3yAEVJ+meIEonjdD",
            -209640457
         )
      );
      Property var12 = this.bool(
         S.d("K+aBwq9HQkzJiQ==", -331115690),
         S.d("I76PIuxbzQ61eC3JuSjPb5/frx+lR3rk", 882871890),
         true,
         S.d("P0Klx13Z15R9HL8tKGRZzv8/YJJypBPrblfyTPEheTHKR2SJpCxksxW0d5ywVdUUORk=", 1580296895)
      );
      Property var13 = this.bool(
         S.d("rYp3MLuiFU3m5w==", -766014539),
         S.d("Iu06NgaXNcG2w/OxymdA6W5nOmGIX0tE", -1796464395),
         true,
         S.d("sqmsS7MnJ4IapZutdX2L39Tjh8KegcNZU1lj0im/R0QmihQ/sJEyX/VU8eBcQ/O46II=", -2147260455)
      );
      Property var14 = this.bool(
         S.d("xzOp0GJJT2DzQQ==", -1539570690),
         S.d("+vzGSU+pSMOZmYBKoL2FwxylSfe5BDun", 1715068874),
         true,
         S.d("eTHjqN1UBboQsG2t7VxUNRAUmqZfhSpSgqsPpPgxwa8vVrFBAeumNE/aUlRd1hqtROg=", 786239852)
      );
      Property var15 = this.bool(
         S.d("Ucqwe0sCssU41Q==", 974579169),
         S.d("nS2YwifgOlkisJtHjHtaJ7wZ+goIM/Z7lF6zwIPz", -765914166),
         true,
         S.d("D+BDxcm0CUhpOEjr5IFRyTyWZt+Th8uMehMDymQ2jqgBirxyvLmrV+X1Z0fBRg7pbz3Q3kMU/r4=", 1480052176)
      );
      Property var16 = this.bool(
         S.d("M8dZvK4vCCY7qg==", 57693528),
         S.d("ANUc8K9gIcV+ORF5Q/2OA/ld5S+/l3JGmosCAA==", 1623052711),
         true,
         S.d("l6tlqw9cyf4V81EILYsqsSqhSpjavc9NDTP7OlyTKnMMGHXausQkL+cDdnWqBs8kD5MG/vWe", -2119046467)
      );
      Property var17 = this.bool(
         S.d("TCUsa6yz653idQ==", 1875169018), S.d("Pjc2xxfS9J7M/cNs", 795445712), true, S.d("iRDc4n8UyTEKJFsveuixb0HZZTnC1qI1qpx5Ju3wa45cGsRD1Dg=", 1276531596)
      );
      Property var18 = this.bool(
         S.d("PAEIkFbyRm0a5g==", 284971950),
         S.d("2MOg3w0q/lLDc1GIW44ZV8bOdq8SXAVs", 387228467),
         true,
         S.d("2UaVPUNfdW0OfYDDHaXwd9wKXjoERU+6sMqyxnhJsIrB8fUaR5dSnp5nAmfBEZrrQxs=", -769081674)
      );
      Property var19 = this.bool(
         S.d("b2aQz3kthitevw==", 313973969),
         S.d("whzAtzOe/PP/YybW2O0Dk93fd47y+ZjV2xTJkQ==", 1804416034),
         true,
         S.d(
            "17SKxvz857BOIN4zxrqYLUQDYwblYig3x+HHEUepfqXFuvSQV1xaKJgzjy5TUUDNfmI8etQqtF1mhFdL736Ch4Kr38uhslw+Ak6w3XftuMqILQoEQsiSA+izSX/IKuLMGzxGTW5x",
            1562499719
         )
      );
      this.chainmail = this.bool(
         S.d("TCEaU+gVhYHJoA==", 705875536),
         S.d("L8pJ8T1pOQnS7aWjzTXzCNn738SYW9CY4pgXlrMQ", 1966762401),
         true,
         S.d("78Wx23Ocff8Db5kmEO9TYyN/E0RKvGuWa6jtLo/f5d+d5A/CYuAnOqYzFvcpuoGIL0QT541CJYPehMjf7WlAxGdHffGAzqOcSkuZKrR48We1ayK0", -1424998399)
      );
      this.iron = this.bool(
         S.d("Qj1MMi/aJAVuSw==", -1639378750),
         S.d("Jg3FwqExE8lQ4nrMjzBtxjSgyrI=", 158276118),
         true,
         S.d("t70YncaTeDEYTvG96LfzlU2Um7TEOALfJ3zOql6aKdPpYtxdeSyGsLFG4WjdLl1vvpqNKAJl3IemdKUTBtOphImF5wKdf1UhwOA=", -1010802860)
      );
      this.diamond = this.bool(
         S.d("+Xr28hKt/mbFDA==", -1889880948),
         S.d("64grb3HVYxlBZn++KpMq/H2gAWrlPoLp8dY=", -840319146),
         true,
         S.d("nTZ1zwVwxyJWoH/za1Gx6sw66hG8csq2fYUy3iLzN2rdh74CD2P4+nuCLb4nVhW+8YaDmF9jEkIeAiuhDuX3wXWokRQ9rFCEbziTUamThaM=", -492584755)
      );
      this.named(
         S.d("C2wYZ8XwgwJIDdQ6MBe+pkg/Wm7W3tpC", 1586858737),
         S.d("gilMCv0poMOjYUiD4KPcTUBdlXiRnq9bL7TRaw==", 884625038),
         true,
         var18,
         S.d("cplArwspOXV9iftSu/DgnjkFwWYse1T3", 388483457)
      );
      this.named(
         S.d("vd8Avl6fP/Jg7N2bwgfJnF6X+k7xDkrxiIdO9g==", -2018074156),
         S.d("U50rTbe90cNh0aciO9O3l5pc8UYUpYk11yWfiEIwUo8=", 311428085),
         true,
         var16,
         S.d("QaQHHiGkAgRIbFVHJ21RMhZ92uJhJJY2GwqM9A==", -108990511)
      );
      this.named(
         S.d("1g1GSZLUtFlpaCKii/oOTauHtgYpuadwAGSVRcRL", 787949231),
         S.d("giIRLZm9kCtvx6ZBLo+scix8+hVrD6UQU3pprNFSfYyjRQ==", 1619706301),
         false,
         var19,
         S.d("ahXEGVwSLx5XPrzCXFq5nB0MY2Lr8rXWVSrgy8yI", 1778382674)
      );
      this.named(
         S.d("V5kJOG7Upd9zzkIPPtMU+T4/8S6QClOqwYjL2M/lJryS3H/6OAU=", -358570029),
         S.d("bl22O03+fUK8E3TBOPAoRXDIuWoGaPJNe9m7sQFRuFvY8eLjEgIA6RSJ", -531804388),
         false,
         var19,
         S.d("xh0B6UY5o2DM/GwvfkY=", -491330530)
      );
      this.named(
         S.d("QeLp+ZuKR1CzBCdFarz7SfHaZzI=", 682860218),
         S.d("WbcISEGSd6XsnEeRyQpOMlYRcN774iSV", 204673978),
         false,
         var19,
         S.d("ncVgT024FREGTljllj5fJBeuwfc=", -1695920451)
      );
      this.named(
         S.d("jcoZu2VEolChmsG9VZZvLCyrBwWAtkYKgnw=", 642477737),
         S.d("YYSmQCAkzUwJdEnnLigDC4GEhy0DtwVEO1cgB7x2", 481093660),
         false,
         var19,
         S.d("WnHFvEimjA3fyO8+WCJNhX3r3fM1dIuI/rg=", 1359104388)
      );
      this.named(
         S.d("2q+r1IZundeiPxZMLR/oQbyvoGfULC6/wLsPSQ==", -941252000),
         S.d("lCh2OYQqWKmaZ72Y4R7YZpJhZvYi3byGgm9onl8P8Dk=", -1985287814),
         false,
         var19,
         S.d("3NCe/S91Upj1UORN1CcnV6GY0po=", -1978953362)
      );
      this.named(
         S.d("CDf7N8XNJTNQbeHY0q44qg86l4Zi1VuaIdVR0t961T9dRr1AAQMdGA==", 1926808194),
         S.d("7eJ2MflN3XtRmhBqM/KKFZIT3d3AMyvQnivQy0cFBm5LQCFBg1Mye13FU6s=", 1799963409),
         false,
         var19,
         S.d("C25kCpnRraLrA/MTI+E=", 83472560)
      );
      this.named(
         S.d("7LS+fH+y5MJOd73EikXP11+vh7aalWmkOW0=", 395754669),
         S.d("iYBxz/ujtcSFW2gBs9/qRZk6VnCTyhmXj13FNEYz", 801175814),
         false,
         var19,
         S.d("3ZHpwASom9RLS6Y2T2H6nOOZhXf8zkbaaLw=", -641236032)
      );
      this.named(
         S.d("IDWzYPYCUKDxSoZoNlEb8Q==", 2027858750),
         S.d("UQf2Be622YMURhLJWhL93R/DdbU=", -562216927),
         false,
         var19,
         S.d("dBYv3yFVrLtN2rSF0r35+g==", -1112232613)
      );
      this.named(
         S.d("sY+MBiA0x42RaxNDENKo6apAT8PXMaIMsohnkg==", -1690393312),
         S.d("XP/DPAWybB5fk+Psp0EaJWuWl40GFGhqjbprbIgdlww=", 1704467202),
         false,
         var19,
         S.d("QXPr2mrd0zeSsZEpAmlPxVLs6cBrF6RX3EFjcg==", 999569125)
      );
      this.named(
         S.d("WFUB1rMOfRflRFNgntoPTcr6zGrsECEhZ8V/fDueN3DbTyTnJh5awjPtnz7H05d+e+TMBPlXrWX1jw==", -909703691),
         S.d("yiTIn6tjHA2c2Ap5z4kruQHr8AZAxz9HsudIV5GRyLU/qATCEO/tdB7LS4YnKVVJWbezXy85TBH0m9fkopU=", -1333312559),
         false,
         var19,
         S.d("XS1MUHSw2ZTj3YK17snHCuaTN/bimhiVS0rUMq6xKAn0b4TRvc4p9GH4LNgV9KuABIzaNJ4DO9pEgw==", -603661801)
      );
      this.named(S.d("YsG5XEpzo/oYXo0ol0U=", 516920742), S.d("WRI2HNaTop8SRnlDapmvrhmQ", -1059848471), false, var19, S.d("5xlOcFCgsdFtpO9V6ko=", 2067334336));
      this.named(
         S.d("1LLjrLVjBdyCZnTNKgaMcw==", -2089576089),
         S.d("bdgDs1Qh1Dfmg7NvCGhZj1AMqBr5DURP5Gh3U4RlaHE=", -1087846486),
         false,
         var19,
         S.d("eGfScv3h5MUnVbbemNoLKQ==", -781001570)
      );
      this.named(
         S.d("71N6m4n0MCiJ/V2moDGG3gxKp+3TPQ==", 987964366),
         S.d("P4FnEKfGOLut5ouyS71JW2GamO/Ec3X5RN8=", 1913582723),
         false,
         var19,
         S.d("k9KvNDzFIPAfPDTfwqqMmvDhZodx9g==", -102524908)
      );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("rBu8IocpnPjc3ghlxdq5AOIV9nw1W4zKnYSYhTCdkjSN2g==", 1754305988),
               S.d("vZUGJi40gjlDgRqmUcc+renfc6fC5D0ji53FihDZtnu8CnsLRdo=", 451725487),
               true,
               var11,
               null,
               S.d("gvAIh4ia7+A=", -1680445770),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("Uq8g0/NjWATD8OACITy3FVc13iHslIKh", -329127066),
               S.d("rJukj+EcfW0x3bp1fULyWNh+0pHt6CGV8u5h0Q==", 1727162501),
               true,
               var11,
               null,
               S.d("rIJoE2iyw0h52A==", -248822252),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("TFpXGu5HI/1nREZixB+W1cqrI4zM8o7T/xok8lV8ua5+iPewwqE=", 1652665686),
               S.d("5KnT1c9eTSuzdM2VX1blk7m1ih6Y17Tjj+vJ6o+xedPJxESo1233ilHy", -71627450),
               true,
               var11,
               null,
               S.d("aMvqgf9GR9rwgqnMpUMaUqPHpj1WNOZu", -181399813),
               true
            )
         );
      this.item(S.d("q4IsHXnqBkgz1JutfGKPgTvwzOc=", 1031448332), S.d("BrKabjWLynXkeTT5eJPy9yL74Dpv3cob", -2001960098), false, var2, C_97448347.f_14704983);
      this.item(
         S.d("KePzoi4YpC3uQhCNz64XAELEoHVEAypSTPY=", -179071356),
         S.d("gQ/imVoD7B+uVujJa+l9YPkDzHf22r8g8YPqKhje", 1622689505),
         true,
         var3,
         C_97448347.f_77207181
      );
      this.item(S.d("YY5Beufmwk9oBlTbJP06fA==", -2004406617), S.d("NMfYQKpQqrULoHqaymp8P+txND0=", 2038407737), false, var4, C_97448347.f_46810376);
      this.item(
         S.d("N3W6IEKtoYg8tSy93y0h1z8elnRpwTvT+rZYUA35", -67162277),
         S.d("HtJvNTUDFlxqdLnBhNja9dTwwdsknCKGxYJwzGaoD/Dwjw==", 1986633868),
         false,
         var5,
         C_97448347.f_62555155
      );
      this.item(S.d("AaF++ZzL", -1581470244), S.d("UJNy/AgUIBYV/Q==", -1796013088), false, var6, C_97448347.f_09748618);
      this.item(S.d("oQLKEkCf", -838487562), S.d("VJhHCLqqNuZzkWg2zEvjvtu9", 963954971), false, var7, C_98888256.m_11873116(C_53524147.f_21795054));
      this.item(
         S.d("dMOp7otHLUZwO26TxzzjjVSaj3183ocK", 1278923692), S.d("6wgbsTQk5oq73QMhnZDLHb+nNKG6Cq4a50Vlwg==", 1829003814), false, var12, C_97448347.f_75193511
      );
      this.item(
         S.d("8m2uGqfjvTrXrM0fdLVSKO0AI5kHCaw5", -1644596938), S.d("yY/FHEDvUOelfWccvVW1h8jnGZl25eO1tUBA6g==", -287521811), false, var13, C_97448347.f_13410684
      );
      this.item(
         S.d("9xKN+a9p6Cemps3aadFB0Vc+RcNPb9lF", -419701882), S.d("WaupDle2QlyzNPA6Vdvq06kPBEOTOdhhNzecsA==", -1693626542), false, var14, C_97448347.f_67164687
      );
      this.item(
         S.d("U5/4LzRJ4/3P7OEnLj0QspvePXfczlk2t1WNexLR", 1122281394),
         S.d("duZCW3GjRW79MNyD9YXgRMEkf5qnLDA1IgRR+VWbeT4skA==", 1111279443),
         false,
         var15,
         C_97448347.f_05572024
      );
      this.item(S.d("m4XbdDk08LiBcdXe", 1733115373), S.d("lBhu0ygj1EDjdPBxUngEOg==", -485899282), false, var17, C_97448347.f_82300519);
      this.item(S.d("3yWVqD416Oo=", 942691070), S.d("+z/c5VFcng1vxtOD", -1094537082), false, var11, C_97448347.f_10015274);
      this.item(
         S.d("Q4dwKCbKfKdl3FAB57koetJjaWSD2Q==", 1552959319), S.d("dnOeZBAznqhmqKfOmIHKTyFaAYcB4LAfnDI=", -1504102946), true, var9, C_97448347.f_77023302
      );
      this.item(S.d("fz1GGppNMLh8sGMgR4vwf6zFG/I=", -1828258000), S.d("YAU9m1tUC3TpT9Dn8dDdsjci0H0mDImj", 583549659), true, var10, C_97448347.f_06239349);
      this.item(
         S.d("dVZ1LHjOoy6anAhtJi8xnQ==", -1825392296),
         S.d("lDel4sFFDHzbGuw/XQQCIQP9aSQ=", 1838255283),
         true,
         var8,
         C_98888256.m_11873116(C_53524147.f_17954586)
      );
   }

   private void named(String var1, String var2, boolean var3, Property var4, String var5) {
      this.rules.add(new Recovered_24.Rule(var1, var2, var3, var4, null, var5, false));
   }

   private void item(String var1, String var2, boolean var3, Property var4, C_98888256 var5) {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f_26407825 != null && var2.f_28396371 != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            for (C_40996800 var4 : var2.f_26407825.f_51003174) {
               if (var4 != var2.f_28396371 && !var4.f_42219270 && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  String var5 = var4.m_98997855();
                  C_88708284 var6 = var4.m_68650840();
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

                  int var12 = armourTier(var4.m_37372558(1));
                  Integer var13 = this.armour.get(var5);
                  if (var13 == null || var12 > var13) {
                     this.armour.put(var5, var12);
                     if (var12 > (var13 == null ? 0 : var13) && this.armourOn(var12)) {
                        this.tell(
                           var2,
                           var4,
                           var12 == 3
                              ? S.d("k43IieNEllYwASuDW/RI2jveojWN8sgwf12eVg7K", 1310344864)
                              : (
                                 var12 == 2
                                    ? S.d("1NP4an8gJf84aIiV1XG/JxqR2Ci2pgS6", -731601356)
                                    : S.d("Y3JgiQ6VzG99xUCrRN370fRHYemdXVPZQfIGMdMNCFuDUA==", -1725048320)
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

   private Recovered_24.Rule ruleFor(C_88708284 var1) {
      String var2 = C_49122968.m_43649046(var1.m_33380262()).toLowerCase(Locale.ROOT);
      boolean var3 = var1.m_23235460() instanceof C_92086655;

      for (Recovered_24.Rule var5 : this.rules) {
         if (var5.nameHas != null && (var3 || !var5.potion) && var2.contains(var5.nameHas)) {
            return var5;
         }
      }

      for (Recovered_24.Rule var7 : this.rules) {
         if (var7.item != null && var7.item == var1.m_23235460()) {
            return var7;
         }
      }

      return null;
   }

   private static String itemText(Recovered_24.Rule var0, C_88708284 var1) {
      if (var1.m_23235460() == C_97448347.f_09748618 && var1.m_07959487()) {
         int var2 = var1.m_89329324() == null ? 0 : var1.m_89329324().m_89439680();
         if (var2 == 1) {
            return S.d("m5z2QCD2HhloMMmVsLiecv100Y34Gg==", 1654425409);
         }

         if (var2 >= 2) {
            return S.d("gZxCP6z/SZpID9D/yPGQaz1N5CPvPA==", -1378219538);
         }
      }

      return var0.shown;
   }

   private static int armourTier(C_88708284 var0) {
      if (var0 != null && var0.m_23235460() instanceof C_97645581) {
         C_40495590 var1 = ((C_97645581)var0.m_23235460()).m_71370362();
         return var1 == C_40495590.f_07920347 ? 3 : (var1 == C_40495590.f_82512133 ? 2 : (var1 == C_40495590.f_53761550 ? 1 : 0));
      } else {
         return 0;
      }
   }

   private boolean armourOn(int var1) {
      return var1 == 3 ? this.diamond.getBoolean() : (var1 == 2 ? this.iron.getBoolean() : var1 == 1 && this.chainmail.getBoolean());
   }

   private void tell(Minecraft var1, C_40996800 var2, String var3, boolean var4) {
      int var5 = Math.round(var2.m_22973163(var1.f_28396371));
      String var6 = HudStyle.displayName(var2);
      var1.f_28396371
         .m_28323918(
            new C_69136080(
               S.d("k8sbgnAMH2JFyoxeYV8I6A==", 1156765882)
                  + var6
                  + S.d("YLehmEL8Jftduqn/sfQ=", -765684352)
                  + var3
                  + S.d("yuhsbQEk9fKXpaj0", -1764923794)
                  + var5
                  + S.d("06bAU48jeO0=", -493312952)
            )
         );
      if (this.popup.getBoolean() && Snowy.instance.getModuleHud() != null) {
         Snowy.instance
            .getModuleHud()
            .pushCard(C_49122968.m_43649046(var6), var3 + S.d("c14I8VRutCU=", -1474230328) + var5 + S.d("FralZg==", -857762285), false);
      }

      String var7 = this.ping.getString();
      if (S.d("OlLoJB9y", -1658457780).equals(var7) || S.d("2pEc6RMMWX53gW2RttddRLKT", -737697812).equals(var7) && var4) {
         var1.m_08508000().m_76360080(C_70106630.m_45291123(new C_22168528(S.d("HRoWKyFyhHkQHo2r3yJy7EGo8q0=", -2081946582)), 1.0F));
      }
   }

   private static final class Rule {
      final String name;
      final String shown;
      final boolean important;
      final Property toggle;
      final C_98888256 item;
      final String nameHas;
      final boolean potion;

      Rule(String var1, String var2, boolean var3, Property var4, C_98888256 var5, String var6, boolean var7) {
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
