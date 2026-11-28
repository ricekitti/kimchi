package com.snowy.gui;

import com.mojang.authlib.GameProfile;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Profiles;
import com.snowy.config.Property;
import com.snowy.module.utility.statustracker.StatusTracker;
import com.snowy.rotation.RotationManager;
import com.snowy.util.GameAccess;
import com.snowy.util.InputLock;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_2c;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3y;
import com.snowy.z.c;
import com.snowy.z.l;
import com.snowy.z.p;
import com.snowy.z.s;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

final class BatchTest {
   private final StringBuilder log = new StringBuilder();
   private final Recovered_2c breaks = new Recovered_2c();
   private int flags;
   private double stasisX;
   private int chatBefore;
   private int blockX;
   private int ladderX;
   private int placementsBefore;
   private int missesBefore;
   private int snaps;
   private float lastSent;
   private int bedX;
   private int bedZ;
   private bdc testInfo;
   private bdc otherInfo;
   private boolean blockInShot;
   private int nukeX;
   private int nukeZ;
   private boolean nukeAway;
   private boolean nukeBrokeAway;
   private int[] wireSeen = new int[5];

   private static int blockCount(ave var0, int var1, int var2) {
      int var3 = 0;

      for (int var4 = var1 - 1; var4 <= var1 + 1; var4++) {
         for (int var5 = 4; var5 <= 6; var5++) {
            for (int var6 = var2 - 1; var6 <= var2 + 1; var6++) {
               if (var0.f.p(new cj(var4, var5, var6)).c() == afi.L) {
                  var3++;
               }
            }
         }
      }

      return var3;
   }

   private static String name(zx var0) {
      return var0 == null ? S.d("Zh4=", -1617207729) : var0.q();
   }

   private int defenceCount(ave var1) {
      int var2 = 0;

      for (int var3 = this.bedX - 4; var3 <= this.bedX + 4; var3++) {
         for (int var4 = 4; var4 <= 7; var4++) {
            for (int var5 = this.bedZ - 4; var5 <= this.bedZ + 5; var5++) {
               afh var6 = var1.f.p(new cj(var3, var4, var5)).c();
               if (var6 == afi.bH || var6 == afi.L) {
                  var2++;
               }
            }
         }
      }

      return var2;
   }

   private void line(String var1) {
      this.log.append(var1).append(System.lineSeparator());
   }

   private void wire(String var1) {
      int[] var2 = new int[]{s.placements(), s.sameLookAgain(), s.restored(), s.serverMisses(), s.turnedAfterPlacement()};
      this.line(
         String.format(
            S.d(
               "AdxC8q87bVbEhF6BrLUdOlG5Yldh0O9WBFkNJoG1ssnTjVvpMxXoIa1iKkijrqXQVuyF428Ghvm7OX7ymdctY8H5jf7lX6ZXDFRoSJ6Viq3pBnUbGX1HBBdskBZF0ucKQN8H72lug2EJ1GZWudyqFF36RXjhjgvgNHRgiaoF14Px92Kb9ylaBj9lvGcLNDd0Pi7XIWfKK3rw8n4DjtiumMTVmAE8WsEvNL5uiC8jGBXbRXXJ",
               -321783708
            ),
            var1,
            var2[0] - this.wireSeen[0],
            var2[1] - this.wireSeen[1],
            var2[2] - this.wireSeen[2],
            var2[3] - this.wireSeen[3],
            var2[4] - this.wireSeen[4]
         )
      );
      this.wireSeen = var2;
   }

   boolean tick(ave var1, int var2) {
      bew var3 = var1.h;
      Snowy var4 = Snowy.instance;

      try {
         int var5 = Integer.getInteger(S.d("DAlkey4W8GQaw1kJE1056P5QiadlS9e9eNMu1NnU", 1997087628), 0);
         if (var5 > 0 && var2 > 1 && var2 < var5) {
            if (var2 == var5 - 1) {
               var3.e(S.d("Ez3ORno0k2S55RGj2BarwKE2uSRv/w==", -1722182760));
               this.ladderX = (int)Math.floor(var3.s) + 10;
               this.bedZ = (int)Math.floor(var3.u);
            }

            return false;
         } else {
            if (var2 == 1) {
               var1.t.z = false;
               var3.e(S.d("HVmif5D+XiRanq7HIOld6IecrcuB5+OfTqs=", -1107010521));
               var3.e(S.d("f8TnLsBbJz13DVD/oRsjUaVXrmzoaTU7SZeeqBeZEy66xgb1jJv+qHjuMCARlnYEa/hEzk+Nu3hT05SALQ0=", 1414003856));
               var3.e(S.d("ydi2Tz42aBO7OXzn0Li7fyz6/Ir3AQHjorItpQ==", -2144361455));
               var3.e(S.d("DkvGttPEW05+CDWo2hTiMm0oSC6Stw==", 312072799));
               var3.e(String.format(S.d("zLpew/5pYK9jy1AO0twm7hFf5nMmEaZM4wcnKQ==", -1085715152), (int)var3.s, (int)var3.u));
            }

            if (var2 == 10) {
               var4.getStasis().modeProp().set(S.d("aUD5GGhDJ7nusA==", -1285516744));
               var4.getStasis().pulseProp().set(20);
               var4.getStasis().enabledProp().set(true);
               avb.a(var1.t.Y.i(), true);
               this.stasisX = var3.s;
            }

            if (var2 == 25) {
               avj.a(var1.v, S.d("J5l+V6y0scJ8hvQSkCRX6JGl+RVAgZpVUlr/3Iz3T1owhNrfqrI5ms3z", -529898937), var1.d, var1.e, var1.b());
            }

            if (var2 >= 10 && var2 <= 40 && var2 % 3 == 1) {
               this.line(
                  String.format(
                     S.d("YuGkVa6UGsZFDCx7u1XRQ1vagDIuEDDBIrxRHnTEMaBFUNgN/QVdbMw+IpXJjoRz7A8Ov/pZqe9Cjw==", 211833074),
                     var2 - 10,
                     var3.s - this.stasisX,
                     Recovered_2g.isFrozen()
                  )
               );
            }

            if (var2 == 41) {
               avb.a(var1.t.Y.i(), false);
               var4.getStasis().enabledProp().set(false);
               var4.getStasis().modeProp().set(S.d("2rg9SrlcmBs1MWeObBOj0HH3h9vKlUCw", 2073546592));
            }

            if (var2 == 45) {
               Profiles var32 = var4.getProfiles();
               int var54 = var4.getClutchAssist().minimumFallProp().getInt();
               this.line(
                  S.d("i7zmgdXTZm1LkhVDjrsE1qg1UyAg2ZDmV7s=", 187508200)
                     + var32.create(S.d("W1oZaywi3LfKDwuuOB05zjTd", 467421554))
                     + S.d("PRdoxAdUOzj7SBy4", -676099157)
                     + var32.list()
               );
               var4.getClutchAssist().minimumFallProp().set(7);
               this.line(
                  S.d("eB88O/9ftG4jJDtK2yUDOdwlRa0KctCRih8=", 626035474)
                     + var32.load(S.d("H9GZNrRGwQ5AblkgOt2D45fz", 1673241183))
                     + S.d("Syfhi8kRq+TWHOk6vL8=", 379023988)
                     + var54
                     + S.d("Uh7hl//Q5rEeBa87JlyYS8LD", 156219590)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               this.line(
                  S.d("D4npgdCvj/yvR1Jko+DVq9Rx009r0CtMhXM9RYuz", 920841)
                     + var32.delete(S.d("FYSGmfSOWjOV0xUt5vOm4yW5", 1435556925))
                     + S.d("I1L4HzSAodHq3pnq", -59721869)
                     + var32.list()
               );
            }

            if (var2 == 50) {
               var4.getNickHider().nameProp().set(S.d("ztNRAjcAuAME9uO5vY+Urg==", -1693330122));
               var4.getNickHider().enabledProp().set(true);
               var4.getNickHider().shownLevelProp().set(250);
               var4.getNickHider().shownFillProp().set(40);
               var3.e(S.d("mG8fUrEHQkLfnN/wm4W4A+QqqDXIkw==", 1739635892));
               var3.e(S.d("onT/fxc8QvInrCkGGnpvpSLCwCU=", -944667398));
               auo var33 = var1.f.Z();
               auk var55 = var33.a(S.d("svXLS6QUt4Ix2GOV", -972661319), auu.b);
               var55.a(S.d("Sw4il+kwgn7Lo/sqQ71jnfnJX/D1XIZK", -513746250));
               var33.c(S.d("bJXFDI4pKi04WTyLIS/lW2fla0yFCTG6kZgi3el5c/KtcpgTS9BZ8Q==", -1472367949), var55).c(3);
               var33.c(S.d("g95YQ4E8MXLI5AVuflwcxg==", 240310554), var55).c(2);
               var33.a(1, var55);
            }

            if (var2 == 53) {
               String var34 = var3.e_();

               for (String var10 : new String[]{
                  var34 + S.d("5/8KZtf0MNU=", -1234372132),
                  S.d("qF24VvFTPNHfHe0zVnLFSvrWdBVzUA==", -332186851) + var34 + S.d("TCdbhZvvwy/H3er3", 674263961),
                  S.d("NmSz1ES3UhLbcIuClNTVCyHnSGiCKY+Wu8JXijo2gi6sKyVJcZU=", -1574208098),
                  S.d("MLOspFz3gt+L9mAniQaNJ2RIlYIEFK79rpx2MclGxTS3Ytr6+Yh4fA==", -830213602),
                  S.d("WvU918Hy9ck2zA==", 2069904630),
                  S.d("EAb41zcpDW4LkY0JAiI=", 952029939),
                  S.d("HgjCdXrU/W/escP3o7dYJNuAz9n+B/Fgz6k=", 1257259197),
                  S.d("jWynUL8lceMV6y9nvsdN4G0KvFFBf8loHMyWJwoiHJc=", -1222294762),
                  var34 + S.d("lYA=", 517082447)
               }) {
                  this.line(
                     S.d("EPczIoxeKKpfsIufzgg=", 245138057)
                        + var10
                        + S.d("ezxZWOGxtDEaabaS", 135246291)
                        + Recovered_1i.transform(var10)
                        + S.d("6f4=", 276458127)
                  );
               }

               var3.a(
                  new fa(S.d("7vh+D/kFyJ4kB4wt5Ct4p6qO1s9LVQ==", -1964598575) + var34 + S.d("pA9g5HzzyAlIOpUYsKrVqZpEShEak8tTCRsf0BuHywFg6O/z9Jw=", 41783779))
               );
               Field var57 = Recovered_1i.class.getDeclaredField(S.d("dyBCDEXMRsOtoPzJ8vJbAQ==", -1401240422));
               var57.setAccessible(true);
               Object var74 = var57.get(var4.getNickHider());
               var57.set(var4.getNickHider(), S.d("fkaFcQ/KPwzdqv3VmqPW+drX", -1795515217));
               this.line(
                  S.d(
                        "ZL2pbXGj1BlLuVowmWsXWGfHWY25J4zudQlaqz7ffSaNJpnZVMHHMjzw0L6ljG773aj1UOuK02FVwgT2c9BOzgULUNnlkVSN7l43E+prGhGZZWEqU8qKjm65MqP0zv+ZnRwT4hm0FDBhag==",
                        396004880
                     )
                     + Recovered_1i.transform(S.d("RQYkC91mtWXMt50EdjNcYJsLosLfeLYbBM9NNmyKheKFcshW/INQ3zICib/cOMdaVtuOrUAZeM8=", 384655886))
                     + S.d("fT4=", -461900905)
               );
               var57.set(var4.getNickHider(), var74);
               this.line(S.d("s3vKsT654q3RBgMj05hREVBi", -1607162021) + var3.bB + S.d("FvVT4bgvdxGxgtS6slYzDdOd", -553979100) + Recovered_1i.hidesLevel());
            }

            if (var2 == 56) {
               avj.a(var1.v, S.d("uWCJa1oqcWxNOGEgB/Y3kYAebPf/SoR4pnavsf+E36Myt4sI54moAA==", -1182871136), var1.d, var1.e, var1.b());
               var4.getNickHider().enabledProp().set(false);
               var1.f.Z().a(1, null);
               this.line(
                  S.d("Q0q/MIcEjqSob0kxbN8SXnEFDcfBjD6ii44UiXmRkSe4J6rUReXKQEZfA+Svk8Ge", -899574314)
                     + var3.bB
                     + S.d("Jyjcz1lZqcAgfRVBDlh/KWZF8AYRpbvF5Xo=", -1630984230)
               );
            }

            if (var2 == 60) {
               auo var35 = var1.f.Z();
               auk var58 = var35.b(S.d("dFcW5xZCJW6CFd3m", -502306696));
               if (var58 == null) {
                  var58 = var35.a(S.d("9PioFhfnEIsVV9gi", -469457672), auu.b);
               }

               var58.a(S.d("DsY8O7J22nZXmhi1Ybw=", -804824104));
               var35.c(S.d("i+Y9TA58khTHrjMtvkxkh4ANV3T7Gx3dxGw+VYD8", -870320456), var58).c(1);
               var35.a(1, var58);
               var4.getAutoLeave().enabledProp().set(true);
               this.chatBefore = chat(var1).size();
               var3.i(4.0F);
            }

            if (var2 == 63) {
               this.line(S.d("02Wvr/ptBAujyPH4/7ehO5ANlQskIbW2", -63445279) + newChat(var1, this.chatBefore));
               var4.getAutoLeave().enabledProp().set(false);
               var1.f.Z().a(1, null);
               var3.i(20.0F);
            }

            if (var2 == 65) {
               bex var36 = new bex(var1.f, new GameProfile(UUID.randomUUID(), S.d("xR8eKuswaUFIrQ==", -944656694)));
               var36.b(var3.s + 2.0, var3.t, var3.u);
               var1.f.a(-4242, var36);
               int var59 = afh.f(afi.b.Q());

               for (int var75 = 0; var75 < 4; var75++) {
                  cj var90 = new cj(var3.s + 2.0, 3.0, var3.u + var75);
                  this.breaks.onPacket(new fs(-4242, var90, 0));
                  this.breaks.onPacket(new gq(2001, var90, var59, false));
               }

               this.breaks
                  .process(
                     var1,
                     true,
                     true,
                     new Recovered_2c.Flagger() {
                        @Override
                        public void flag(wn var1, String var2x, int var3x) {
                           BatchTest.this.flags++;
                           BatchTest.this.line(
                              S.d("qqjm5DZrsNRe8uYbkzrNIKsRzDUdTfckiioyEsGDYP4=", -1541677276)
                                 + var1.e_()
                                 + S.d("6Ug=", -628142982)
                                 + var2x
                                 + S.d("jaa08p2ynQ0YskV47IxYmhcb", -524057737)
                                 + var3x
                                 + S.d("Dxo=", 1398678095)
                           );
                        }
                     }
                  );
               this.line(S.d("JpAQKLfcNDSEmoYLYJGPAVYVANJupHucfrNwHqOanEJUag==", 1366697932) + this.flags);
               var1.f.e(-4242);
            }

            if (var2 == 150) {
               this.chatBefore = chat(var1).size();
               var4.getStatusTracker().enabledProp().set(true);
            }

            if (var2 == 155) {
               this.line(S.d("iI7aSxjq48lvH8R/KZBJykPvS4pm4Kw4LUjEDfUMhzI=", -1515328020) + newChat(var1, this.chatBefore));
               StatusTracker var37 = var4.getStatusTracker();
               var37.targetsProp()
                  .set(new String[]{S.d("yson96uhVnA1ZsqA", -1995016462), S.d("MJi5DY0aIPwQoFQW", 1811184858), S.d("66rSkD8lnqU=", -764889859)});
               Class var60 = Class.forName(
                  S.d(
                     "Im9ol8XBStvYvCNibpP6fpDj8BiR69u8ZZ+KVtgTz+7DyPIGp0DGqAMbAPGTeiXNyoHPoZaZMbXClV3sId299Lw3pfJ5I2ZfS0W/GR+yCZBGEVMZLGjlkCZ8xdg3+Sjy7C5vcohx0Fxi/JvJjk1n+aer4zcmsQ==",
                     1095658812
                  )
               );
               Constructor var76 = var60.getDeclaredConstructor(boolean.class, String.class, String.class, String.class);
               var76.setAccessible(true);
               Field var91 = var37.getClass().getDeclaredField(S.d("5o2rQdp4nFMcUHqOZhe36w==", 1506699150));
               var91.setAccessible(true);
               Map var100 = (Map)var91.get(var37);
               var100.put(
                  S.d("NS73pC3mgF3/A/Uj", -1915056889),
                  var76.newInstance(
                     true,
                     S.d("RWE+wk42q/iSYaG9ONA=", -1797864820),
                     S.d("cw9c/yVkXjfHlvHx4m32zu9UJYADJ9E3401xTjNHViocyg==", 2122727648),
                     S.d("b7uMGN2P5Ru9NeZHtdWpvWaArx8=", -1595418179)
                  )
               );
               var100.put(
                  S.d("b9nuvocdPbIUBVoZ", 1057181322),
                  var76.newInstance(true, S.d("eS+gtmFkrdM/jgA9dfQ=", -1136675490), S.d("SY70WycTSDsOzg==", -4469147), null)
               );
               var100.put(S.d("sfPS6VVlvBk=", -1581271613), var76.newInstance(false, null, null, null));
               Field var11 = var37.getClass().getDeclaredField(S.d("loENyb0w", 1961587583));
               var11.setAccessible(true);
               var11.set(
                  var37,
                  var76.newInstance(
                     true,
                     S.d("OBBWeZQX+Z3l4C/pQdI=", -1716984489),
                     S.d("E9AyFRm7Q8SmELBf8nHKPYwjkDThoOupKinr4b8J8deiGQ==", 1120578516),
                     S.d("JDi9lGaRWh5biYipclNw5aDculM=", 1314479470)
                  )
               );
               Field var12 = var37.getClass().getDeclaredField(S.d("O9OodJI6ac1rSkjqclsYRKTH", -555919707));
               var12.setAccessible(true);
               var12.set(var37, System.currentTimeMillis() - 7000L);
               var37.showHudProp().set(true);
               var37.hudScaleProp().set(150);
               var37.intervalProp().set(300);
            }

            if (var2 == 160) {
               avj.a(var1.v, S.d("hDEw3IWo584AZMkfcec2TJFG6mGkm/S0wQ+P8DcZTMih3tm5AUc7u10K2zQ=", -2028533305), var1.d, var1.e, var1.b());
               var4.getStatusTracker().enabledProp().set(false);
               var4.getStatusTracker().targetsProp().set(new String[0]);
               var4.getStatusTracker().hudScaleProp().set(100);
            }

            if (var2 == 165) {
               Profiles var38 = var4.getProfiles();
               this.line(
                  S.d("Ic1D1pYQE1Y3HpAwV5dV+fLzwTRUKCyPJHsigaDN2nE=", -1105787629)
                     + var38.create(S.d("TeeOP9MwruWbDnLNdha2KA==", 1172877232))
                     + S.d("8JAdpx2csTVbcpVi", -363103903)
                     + var38.list()
               );
               this.line(
                  S.d("RT9u2FxHQFIMMyl5ozCBlkKfw5El2bpZx30o5Hhmtak=", 432896292)
                     + var38.rename(S.d("BKCr5T9j192he00+JYBEKw==", -358124662), S.d("a7M3Pr/eKw1PDcHHalThE9XU", 1556099436))
                     + S.d("nWX3qB62JKgPrkwO", 396779016)
                     + var38.list()
               );
               var38.setDefault(S.d("woinwuW4eDZyNTI1agwCZzfZ", -1877659654), true);
               this.line(S.d("ctGKuPmPNDB1Vaq54IX8lw6/ZCdi381cTM2QsGuQ8PRRVQ==", -753783799) + var38.isDefault(S.d("0xMQ8wDzXxRLZH17oOyeknXU", -1799852140)));
               var38.keyProp(S.d("xXzEUMpI5qCLE0bKb6CWzq3W", 1649361501)).set(66);
               var4.getClutchAssist().minimumFallProp().set(6);
               this.line(
                  S.d("WAZFFJE9ZtNGDIk7IlMdbPlj3FaDZUpzO18zN6ze8w6Vb0SPjU0mfw==", -1795632354)
                     + var38.onKey(66)
                     + S.d("nQ5oSKTf9aQbjGLAUInZ3S8Ksr3Keci73dhDbFSs", 1953801960)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               StringBuilder var61 = new StringBuilder();
               StringBuilder var77 = new StringBuilder();

               for (Tab var101 : ClickGui.allTabs()) {
                  var77.append(var101.title).append(' ');

                  for (Tab.Module var113 : var101.modules) {
                     if (var113.config || S.d("9wVppO/9ZM0goODeUpRCuKfOzIThq+BNydlNil180bM=", 551743091).equals(var113.name)) {
                        var61.append(var101.title)
                           .append('/')
                           .append(var113.name)
                           .append(var113.getter != null && var113.getter.get() ? S.d("55zdV73lQCT6ucQN4ZUwrv6M4H0=", 282951256) : "")
                           .append(var113.bind != null ? S.d("eULvdoRksq71fSFVyrs=", -1853742807) : "")
                           .append(S.d("jzP1jA==", -1199888785));
                     }
                  }
               }

               this.line(
                  S.d("qFwp8aeepq2tl06A", 967588423)
                     + var77
                     + S.d("JFgWEvdSjuu/6e8WswbYM8ulJxo3w0mIwbZHTCnwWr7B2FbgcqNEP4I5ijminTnvO77rL1YJFOTGmIY1ZAd6v09dwQKB9P4K", 1118079785)
                     + var61
               );
               this.line(
                  S.d("dZwUH9u+6tsjkx4WNw5zjSf7ts6bQ1NDj769h+OSd8Y=", 1255704356)
                     + var38.delete(S.d("Avplv3z4WHurOqGJLghSasas", 1877983096))
                     + S.d("5u1wK1UUR4DYeGbE", 2092297490)
                     + var38.list()
                     + S.d("7cykQ3bQMur9vtE1dwMXYHxzPzOLUlZ7SMN2Bwg4", -666569092)
                     + var38.isDefault(S.d("7tpwJdtwUwZG8XcBEA1PkRAB", -160969600))
               );
            }

            if (var2 == 170) {
               var3.e(S.d("i2SrOz/5uRa7q4FDy9VvT8HCdohb3A==", -1029781421));
               var4.getInvManager().enabledProp().set(true);
               var4.getInvManager().allowManualProp().set(false);
               var4.getInvManager().sortHotbarProp().set(true);

               for (int var39 = 0; var39 < 9; var39++) {
                  var4.getInvManager().slotProp(var39).set(S.d("aviBzjRf6Kc=", -1091912271));
               }

               var4.getInvManager().slotProp(2).set(S.d("+Jf2mBI1CCDsiw==", 707970557));
               var4.getInvManager().slotProp(4).set(S.d("xjQgmOEFC5Hotb0P", -466548152));
               var3.bi.l();
               var3.e(S.d("8t/v2RuGNPKJNW86IeSTv00k", 1842926057));
            }

            if (var2 == 175) {
               var3.e(
                  S.d("HejAqrCfOS7fyOvKPI4UM9avSJrAsfh004jlywOquKbFOdgb7LrFlatmcj90FZw94ntWzRMVKlDt6XoDCYv1vB7/RorDjfpe351F0DuIPqDC7pmtR+aRBA==", 1423698989)
               );
               var3.e(
                  S.d(
                     "0bSulYZr0XMjCDhhTjTnQ/zu/aN9GjG48e1CcFx5bE1fcToiJsI7w4/RHTlMINWKCrkEOIFHr0lCGeuHoelTAD0eHT8OzXqQN2ADX8Ke/5HTZlUNk3UwUKhMsdnbpgCbnlJZOQ==",
                     2101350173
                  )
               );
            }

            if (var2 == 180) {
               var1.a(new azc(var3));
            }

            if (var2 == 200) {
               this.line(
                  S.d("W5Y5G3n8IIHh+D9q5BcSdQdUXqSd9uxL0+ktUCrnZLDevIrgbI9gcNcTYzXSp6yUeUq7egWxCwtangph89mBhWZzs4FSJRovB/Sgiaxsq06dyE+6Qgw=", -2099813991)
                     + name(var3.bi.a(2))
                     + S.d("doihwYz8UDRXuaxmQgY=", -1262973149)
                     + name(var3.bi.a(4))
               );
               var1.a(null);
               var3.e(S.d("TiVXgP57LfKN7WQIZsBr5dyc", 915971920));
            }

            if (var2 == 205) {
               var3.e(
                  S.d("plpvkPodvRvyJwe1AIIfAtPtq3EC1bL3woUfqvifW4UMBKaPJST3SagotPU2jK+o+h3aFWpKgSsTZ8bkSiMefUUH6yRq1WNE8LXO1FoaDQJdTU74LITN0Q==", 1607649046)
               );
            }

            if (var2 == 210) {
               var1.a(new azc(var3));
            }

            if (var2 == 230) {
               this.line(
                  S.d("aqPr3to5Vouhbuis88PlNC3rn2klvseJ2eOMfla6ifVU+bhZYDHnKyohGtg5ElQrZnL6Cbu+vEiaXLDk2klWTcRIOAFigmapuQQieRorK7RsYw==", -1541593775)
                     + name(var3.bi.a(2))
                     + S.d("V/U19xJufcLFU6kSRro=", -2032841076)
                     + name(var3.bi.a(4))
               );
               var1.a(null);
               var4.getInvManager().enabledProp().set(false);
            }

            if (var2 == 235 || var2 == 404 || var2 == 521 || var2 == 534 || var2 == 621 || var2 == 761) {
               this.wire(
                  var2 == 235
                     ? S.d("xDz2gqAG5gji1A==", 774178683)
                     : (
                        var2 == 404
                           ? S.d("tfUWqrLqlKEuC8f5Xyw+10PHL+AvwMy20+p3nGJcT36OP2JUAoX4Iw==", 1868107565)
                           : (
                              var2 == 521
                                 ? S.d("ZdUkImi8Jr/9703fiAeZhm3qAr95decbt6bftrVqzmkley8x", 1386048261)
                                 : (
                                    var2 == 534
                                       ? S.d("ZzY3Xwqu8gxKeNK7LGo=", 1903225396)
                                       : (
                                          var2 == 621
                                             ? S.d("TM1kYcCW+UwkHvaPeuZomA==", -1413457225)
                                             : S.d("wsUN6mgmcpQrKvuQOrbERdhqnP+aviji0GC3M/Lser/uOl1vMczoTlg4Gi3iTG5RR3EA4x6uEMrflJcGw4bOdw==", 1426030902)
                                       )
                                 )
                           )
                     )
               );
            }

            if (var2 == 235) {
               var3.e(S.d("1C9/YE8LhFRPx9C+gP4JD9v30oDWww==", 903427897));
               var3.e(S.d("Gw/PIc5eQ/JQtELxMTm7e04q", -423996969));
               this.bedX = (int)Math.floor(var3.s) + 40;
               this.bedZ = (int)Math.floor(var3.u);
               var3.e(
                  String.format(
                     S.d("jWnV3VwA/8j8mhcaq0jG6SfkHA/cBLMP1YT7rfQT2767GouPIEJx2489NvpTrU+Q7+A=", 1988492809),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.e(String.format(S.d("79E9wBCxjHVMfhDzRdwMp61+EsFal46Hufe0gQv36CCii/WpPnS/8KoTXnTOGg==", -1226751907), this.bedX, this.bedZ));
               var3.e(String.format(S.d("+xvQe5RAvWfsZtdvKbHMLEsCdHklkyLjqA4qBhRVtqnBkQ5UmkqRK88Qy+f+Ng==", -546391862), this.bedX, this.bedZ + 1));
               var3.e(String.format(S.d("WomjyhnxYteFvISBjnFpeuotUbrt4xC+jsxz413hcBx+ZsIpVivIrVc+uceY0Q==", 615256895), this.bedX + 0.5, this.bedZ + 4.5));
            }

            if (var2 == 245) {
               var3.e(
                  S.d(
                     "YGnIhRL+zNPeeMpdL1rKTS8QMnp2/nobECqFPKh30SZUStvkPtpkSVNeRFd8LG1qg4MOAC007J4dPMEz7w+d2VZeW3uOXjvFVU6Y0My23W1R2HsLjF5OPCc+kt89rlxt7YI=",
                     1541894153
                  )
               );
               var3.e(
                  S.d("lI27S3czrvdcM2/9Rms27q5YY+jnXs2vKnDA5h2r9hJnru+HkjirmsyPq1EIi8m8w8FvqB1wSpNaC7CfGuxy9sAPVorx1TBTcBM8Xlips2MLb5yOXHukTg==", 270651938)
               );
               var4.getBedDefender().modeProp().set(S.d("jPVijpYxtnjh9EKTuvM=", -1899739217));
               var4.getBedDefender().styleProp().set(S.d("5ubVacloc/3E1m64VVdNXg3De7P0ZTkIOQ4=", 195069158));
            }

            if (var2 == 250) {
               var1.t.aB = 1;
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 262) {
               this.line(
                  S.d(
                        "Grt0QcCUgmDqY3XZMPlXQxQcfa2sNbVCjl5dN55tqw10O1XW8oK9soORWUvhoO2dLkZkBPXWQCHvwGNnxuqzSt1jAoWBrIZO8KsLNrKFyMf6on30UbbgIrXcTqJWCDix3FToD/nUBaauJnS5wijQcs9mqsq4cYjle8IFiIDXQRSFUVfUh/agd/t8",
                        843172021
                     )
                     + this.defenceCount(var1)
                     + S.d("zB1eD+ksEmNp432Y8Gd5viv48UQ1wBTu/EI7GynTWWL3hOQdJtsBRAlm", -891485275)
               );
               var3.e(String.format(S.d("ro0eJHePML/TMzKz7MC5ixlTAxBUwu6LI2Rx6FK4DLPyWsIwSx3b++cMjPdlASZWk/k=", 383261408), this.bedX + 0.5, this.bedZ + 1.5));
            }

            if (var2 == 268) {
               this.line(
                  S.d(
                        "pzJncnah8kbDlJPqMoZZfHH25ovp/qJKnqLDoXCj0hgq8vviLCbEh77Y9CFVtaGtGRtmxUOQU4ELd2cZjcPUOtLv1aMxrJaOs9WyT/rzPRDA7VfhOWHKL2FW7ymKU25Iur3ip9ZMeFOZXUuwtr+eWil5ydY7Hjya",
                        -366250274
                     )
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ - 3)).c().f()
                     + S.d("OtGLIv6fwXGJug==", 61530754)
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ - 2)).c().f()
                     + S.d("gxUFkw7FH53DK8eQBClKmScr0QbgzC7BRCWVxzWbX9o=", 47800099)
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ + 3)).c().f()
               );
            }

            if (var2 == 400 || var2 == 585 || var2 == 701 || var2 == 760) {
               this.line(
                  S.d("2FO9QN026MRWdpKJ", -410981995)
                     + s.placements()
                     + S.d("eaqZrBjRxDhbexVrO/hrOuZRzfo0/zT8gYk=", 845385205)
                     + s.turnedAfterPlacement()
                     + S.d(
                        "N8J1yLMQ5qR5z5osRYallwU5CJv/FomSFEdsZi6DY+rqaO7bzYl5oh9Fb0lyTVqUrCnpAwFstYDo73VbYRHaxAjTuvbulnPIfcNOf+DK9NL2Kv4G95tYslM1v1qxfb0aPlgFrC+rlgcdciQ6rIH3Wa5o29bFBVBjveXlEPkOx2K2Zy4wmX4=",
                        1665106100
                     )
                     + s.serverMisses()
                     + S.d(
                        "AXBEPjIxTIMtJR0pfXpEZKvPe79qxwL0wyFC2EWMdvZ9azpI717MY8xrLrKjayziD0X132RvUzWdBRtf9lBCPEwIVcU8qjecQ8qByr1qkKxm6XLrVKAO3aw0fB+D+w==",
                        1001256384
                     )
               );
            }

            if (var2 == 330 || var2 == 400) {
               this.line(
                  S.d("eFQq9s0W1Y0q6QZJnOezPmh5mUSKZOSqskBYXWArGK64qonjXLxpbBu11Dfi4g==", -2021987405)
                     + var2
                     + S.d("YcaBHw==", 583249172)
                     + this.defenceCount(var1)
                     + S.d("of+0nYGCJRuYooZGdHZ23ik71QHhm18iKC0B00sW", -1174599954)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("EHQ=", 1221886342)
               );
            }

            if (var2 == 290) {
            }

            if (var2 == 288 || var2 == 308 || var2 == 368) {
               avj.a(
                  var1.v, S.d("DcUkr280kcHZ/VMcMu/KTDGEtSp9tpC2VIx6J+ONBwI=", -2107642493) + var2 + S.d("spbyH0NVAf0=", 1013911783), var1.d, var1.e, var1.b()
               );
               this.line(
                  String.format(
                     S.d(
                        "d5WtiH4egv5xBrlaN36abBjL5J/qCBEHdLWlxtNT6sooeA4WkKihJnT9lB0uC1zb+gIPJ9HfOXe7dDOvaz59bIWd0qawOnow6VOocSGfKcZdIYpAoxlVamxkTh4=",
                        -2050583028
                     ),
                     var2,
                     var3.s - this.bedX,
                     var3.t,
                     var3.u - this.bedZ,
                     this.defenceCount(var1)
                  )
               );
            }

            if (var2 == 310) {
               var3.e(String.format(S.d("xRhTVn/3U67OE+rz6uojv1bzItgP7AlFZwmwYrNHP/YDceew9kOK327LFw5MzG2iWzk=", 640492461), this.bedX + 0.5, this.bedZ + 2.5));
            }

            if (var2 == 330) {
               var3.e(String.format(S.d("bsrcJCXZc/pTPBzpJr7iJD0p3T78aGEg9HrfNayTrexbW9bgaExwYs+RdQTwoiMHOd4=", 1415604900), this.bedX + 0.5, this.bedZ + 3.5));
            }

            if (var2 == 350) {
               var3.e(String.format(S.d("ANael0wuTiIF2g/B3Le/knk/X/nnIYCspWky8xciQJokYj1a2x9/5E9uQNJnRUEXzO8=", 1613300162), this.bedX + 0.5, this.bedZ + 4.5));
            }

            if (var2 == 289) {
               this.line(
                  S.d(
                        "bAH7Yxwi33khWf843r/1y8qbbzDUpIG4Aidy4VBt8JwP8bnAlJSJK6YjWO06Kv+IciJQOWLZbhjbtNPChuZ6ar/Pwadhivz2nGZSpJeBAkMmPAzQuUIgahfNN5k3xNaQ7UDpBY2P+/BvnEu3RKdrW6NFGXczIuRrAmnUIq54hb3NLyfVqKXEJ25OyW98nsjoTHYZu+WU",
                        -287399376
                     )
                     + var1.f.d(new cj(this.bedX, 5, this.bedZ + 2))
                     + S.d("t9a8KdtLv4o=", -1945550052)
                     + var1.f.d(new cj(this.bedX, 6, this.bedZ + 2))
                     + S.d("evhKQlOQBv0kHoh3qd++r8N6Sr2KT1+gwGUpdt91D8DZfJAVMAOM+80/vnM7ZjAWvzphkvjS0gpW4yQ+06FU6YY/hfBxs7pcELJCRw==", -796990398)
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ - 3)).c().f()
               );
            }

            if (var2 == 290 || var2 == 360) {
               this.line(
                  S.d("EdmGaW5aA7TtL/6/fuixRqs63iDNi3Y0plInKZ/47xwDTTUAz0m+WqcDufnYvA==", 888881090)
                     + var2
                     + S.d("xTHTaQ==", -350530022)
                     + this.defenceCount(var1)
                     + S.d("KJxk35r3RI4=", 1730629423)
                     + String.format(
                        S.d("BqEVMH+Skh+roM4JlkhJq7SKcwlNAZgHgBy/XPGo6T8ESNuST/u5aV6ogFCq+Lq/bMKnsMB3ePo=", -328341880),
                        var3.s,
                        var3.t,
                        var3.u,
                        this.bedX,
                        this.bedZ
                     )
               );
            }

            if (var2 == 401) {
               this.line(
                  S.d(
                        "QPC798lApI/aMFt3aB4OKsHbHByXFEd/mo1x9xHWdLOPR/vDMG1qg5bdYJV11+9/Nqso8oBNadDB4C0BLbQq6RSX8MVVBosTAgb0T7TqVJaAT4kvm525E/BdVOg9L5ttXIe0CTLr/DmA3xqJl87xkzwS+UV2Hj2D",
                        227839283
                     )
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ - 3)).c().f()
                     + S.d("vm0eHH3X6YkLkVYw14lh0pBkTrqsUPMNt3w2o2+Bt/EBC8vu8M0KBw==", 598562749)
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ + 4)).c().f()
                     + S.d("DJa5+3JMVye5W03D", -748590405)
                     + var1.f.p(new cj(this.bedX, 4, this.bedZ + 3)).c().f()
                     + S.d("njM=", -1975226029)
               );
               avj.a(var1.v, S.d("LeisbmgjK+8S5D9a++vy1hVs7T3nx5gIfW+g9m4MLz6xhJFvkpE=", 2115697457), var1.d, var1.e, var1.b());
            }

            if (var2 == 404) {
               var1.t.aB = 0;
            }

            if (var2 == 405) {
               var4.getBedDefender().enabledProp().set(false);
               this.bedX += 20;
               var3.e(
                  String.format(
                     S.d("vEnFAozoaKPUhcVMeYI7y39tYZRhOtN6xP5xAS1L6VTjY5XD/Gs2uN36HDeRb+P+u0s=", -1883913714),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.e(String.format(S.d("/mh1xhiTtod0nYyhcFZYwD1P07uW7gmtOSjLROOjScvNMs3pMvImWghVep82JQ==", -747814066), this.bedX, this.bedZ));
               var3.e(String.format(S.d("naAzdm1m5Dq7N1cpJeqYck1U81S3e3MGsYINF+zKqskG7pPrPGfa9EpjnxspIg==", 2068035623), this.bedX, this.bedZ + 1));
               var3.e(String.format(S.d("TpxrjEiAWzXWt6L/aV+hZhkw+DCuSr/fdFu3H9KfpoDVKBNZFZ5js1SiTWhZ5ssJTow=", -1044128623), this.bedX + 0.5, this.bedZ + 0.5));
               var4.getBedDefender().modeProp().set(S.d("luNSzZOUdYaVNg==", -597596130));
            }

            if (var2 == 415) {
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 430) {
               Field var40 = var4.getBedDefender().getClass().getDeclaredField(S.d("gzDUYMOjJL48wA3eLSX3V28Vwhs=", 1361811642));
               var40.setAccessible(true);
               Field var62 = var4.getBedDefender().getClass().getDeclaredField(S.d("nJCPw7KAphg6yIYyaeY=", 2065984870));
               var62.setAccessible(true);
               Object[][] var78 = (Object[][])var62.get(var4.getBedDefender());
               StringBuilder var93 = new StringBuilder();

               for (Object var108 : (List)var40.get(var4.getBedDefender())) {
                  Object[] var114 = var78[(Integer)var108];
                  var93.append(((String)var114[0]).charAt(0))
                     .append('(')
                     .append(var114[1])
                     .append(',')
                     .append(var114[2])
                     .append(',')
                     .append(var114[3])
                     .append(S.d("jOMW2A==", -1740799231));
               }

               this.line(S.d("LiNCSxj1ySUAq/HHEFDZcwzNHWTW9t3oBwkjl0Yx+ZfLvov7ZngvmZIfLFkgN0Acu/Xww9HUM+EII9mA8m0Q8041MpFi1ZTkq/rlLA==", 1208792427) + var93);
               this.line(
                  String.format(
                        S.d(
                           "SHjC+hX84b/bV/yiLyLOGXFKKbzjBPd5vGqorlQ8790DTvsC7vdUCemyKQZQGbZJUwfKjk4RfYaZRQDCHIsNMBMGd6lpRnn/PFT/6gs7JD18jARKwpknONbA4K0dAYqt",
                           1290418388
                        ),
                        var3.s,
                        var3.t,
                        var3.u,
                        var3.t + var3.aS(),
                        var3.y
                     )
                     + S.d("NrM=", -1475277634)
               );
            }

            if (var2 == 520) {
               this.line(
                  S.d("9N1N3cQcvp1aDiP+bEgfIs7muPDlKK1il+tXac7k50EshCxKdFt6ig==", 1964321389)
                     + this.defenceCount(var1)
                     + S.d("tu8iIW4WeA7LE9NFt+yh7c7Mb4FyCJhKtLUEt4dU", 441761650)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("Qi0=", -555519111)
               );
               var4.getBedDefender().enabledProp().set(false);
            }

            if (var2 == 522) {
               Method var41 = l.class.getDeclaredMethod(S.d("pZ8/hecOfzu9vA137rsfTw==", 332781795), List.class, List.class);
               var41.setAccessible(true);
               ArrayList var63 = new ArrayList();
               ArrayList var79 = new ArrayList();

               for (int var94 = 0; var94 < 21; var94++) {
                  var63.add(S.d("iCUU44Z6wDU=", 1761982116) + var94);
                  var79.add(var94 % 3 == 0 ? S.d("JFcBfVfZzRFjFA==", -1003529080) + var94 : S.d("YolwvCYyKRU=", 1769097937) + (20 - var94));
               }

               var79.set(5, "");
               this.line(S.d("Eya3qZ+h7WEns1wTgrtpkh5pHfbF/mkR", 2116452478) + var41.invoke(null, var63, var79));
            }

            if (var2 == 526) {
               Field var42 = var4.getBuildLimit().getClass().getDeclaredField(S.d("I4o1o9EWr7QZIUDg", -1396562117));
               var42.setAccessible(true);
               var42.set(var4.getBuildLimit(), null);
               this.line(S.d("kUkya/IQ8WQbhcGhWfxk/lwPeiqtLSlk7ZOutSiK3/PP6qimpqmtbml5EYi8ZRuOTX0M3Exu", 1785549801) + var4.getBuildLimit().hudLines(false));
            }

            if (var2 == 528) {
               auo var43 = var1.f.Z();
               auk var64 = var43.a(S.d("e9U26F1OP48u4C1y", 874701783), auu.b);
               var64.a(S.d("ICWYr2apWCI61miuOwbXELV170s=", 1365548644));
               var43.c(S.d("cNPqNtAhaZNk3UYDd3oXkPYtpFHx2CocGy2Hg/BNYMk=", -526850639), var64).c(5);
               var43.c(S.d("v4hSNdZ1S/Rjd2sLv38/xf+sKWVCZtP9", -140051695), var64).c(4);
               var43.a(1, var64);
               Method var80 = Recovered_3y.class.getDeclaredMethod(S.d("KZkO8LW8BeFkpv4HnPAQdw==", -2076509416));
               var80.setAccessible(true);
               this.line(S.d("QU/BuhLCOaOnfvT5lLJmaBnfHlp4fxYShxHO7V/+i9JmkZlA5w3JaV2v", 1246857483) + var80.invoke(null));
               var43.a(1, null);
            }

            if (var2 == 530) {
               Recovered_1c var44 = var4.getVelocity();
               Field var65 = var44.getClass().getDeclaredField(S.d("EHPrhAPvsOSZXK2Kx3hT84uXwngkCjBMucfDtA==", 175854035));
               var65.setAccessible(true);
               Property var81 = (Property)var65.get(var44);
               boolean var95 = var81.getBoolean();
               var81.set(true);
               Method var103 = var44.getClass().getDeclaredMethod(S.d("eVeVpuNfCWtwVGTl", 834982986), ave.class, bew.class);
               var103.setAccessible(true);
               String var109 = (String)var103.invoke(var44, var1, var3);
               wq var115 = new wq(var1.f, var3.s + 2.0, var3.t + 1.0, var3.u);
               var115.v = -1.0;
               var1.f.a(-4343, var115);
               String var13 = (String)var103.invoke(var44, var1, var3);
               var1.f.e(-4343);
               var81.set(var95);
               this.line(
                  S.d("XGFHK3reNPIs5JBZ0IoqQIEqICRg+WNgeqehqzo7evkwWjfghpzh68XboQQAcacZ1m3vuB55XaZH4OHMla/1Mw==", 248406458)
                     + var109
                     + S.d("rV/H6FohG7hvkf1r5hcONHCXT+NfiurYY4VTY/Yn8EOsI0SX", 717825337)
                     + var13
               );
            }

            if (var2 == 535) {
               var4.getBedDefender().enabledProp().set(false);
               var3.e(S.d("8vfXvhQXIVTQPUQw3oMdFIrC", -557371295));
               this.blockX = (int)Math.floor(var3.s) + 30;
               var3.e(
                  String.format(
                     S.d("qaoVCudcNQhY/r9we3JZqn1oOx0zdbjpYNn8Os/63jFdB3yqd9NUObVjI4+m0eRmSIQ=", -396688762),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.e(String.format(S.d("drZ7Zo5lTQl9HmWYO7Rpa/scBaqkQHd/GrmqDH8/l7iKTfN2noMK5xZAFulFYg==", 2133837504), this.blockX + 0.8, this.bedZ + 0.25));
               var3.e(
                  String.format(
                     S.d("reQe5KZkTNlh/AwdTDFjV7DFjvfki1K/RrRGjh8m6OijSAospuLqfojVhpjZ2rA1Mfm9ZjaV", -817188867),
                     this.blockX + 2,
                     this.bedZ,
                     this.blockX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 540) {
               var3.e(
                  S.d("FYhkd6aUT7qvozUlAPg4xc66MQUMiN+1k/L/4Xhn4E8DlTrGISHzgSSm9lgK7+u2YfzcnO58Mybna71JHsX8HM6NOIcLz2DwCY31gvgWxFtPLUZGbaW/0Q==", -1780097038)
               );
            }

            if (var2 == 545) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 565) {
               this.line(
                  String.format(
                     S.d(
                        "ZXuogSNlGsZSk3/doMjfno4V7wN/ny3K0NaJtf7pSwC2XMJ09xi60u4emIngjDgbzVgPNV1HB3FXXtb5zaeW1eljAlyhh3R7qHugeqmI2cSSGdNzgv832jcRd9DKMfm4eWF21iNRVETxEYWEFaEVAA==",
                        1831315054
                     ),
                     var1.f.p(new cj(this.blockX, 6, this.bedZ)).c().f(),
                     var1.f.p(new cj(this.blockX + 1, 6, this.bedZ)).c().f(),
                     var4.getBlockIn().enabledProp().getBoolean()
                  )
               );
            }

            if (var2 > 545 && var2 <= 560) {
               this.line(
                  String.format(
                     S.d(
                        "caLflBAdcrDAEtTA2LftYl1hYgM59t6T29FLCet+5c4TAUt0YZC3bF3QPvcDl+bHkymC5jQp7yDQ1ZZ5K8X/35U/ct8x8xASL2nTJtKMV572QgqFH/aBYNmAj+bu/mCCC7e6e6e+T9o=",
                        1926123659
                     ),
                     var2 - 545,
                     var3.s - Math.floor(var3.s),
                     var3.u - Math.floor(var3.u),
                     var3.b.b,
                     var3.b.a,
                     blockCount(var1, this.blockX, this.bedZ)
                  )
               );
            }

            if (var2 == 585) {
               this.line(
                  String.format(
                     S.d(
                        "52lQKCEr+GJZU5sHVWmltwPqaHcfhivBdQ1DaUbNJMfbb97cEE9ij+jxZzNiLVQgyWYyGBTZk8/CT1zXoCA1y4odEc7Lfuc3TC7zrGBhAOYpRZT8eT12yWI57HVHtg95aWQoHNHZATUIB3BBptU011lrHX2mMkesf8lI03E/Te8zH52OKvIJAoLu3A/+uiFmblG8S2qIDErppH3SsuKodhDS47gyr9KAs9iU7drZsr4dHIU04DHNFcXN8esDwulK1yK7Fg==",
                        -2114997278
                     ),
                     blockCount(var1, this.blockX, this.bedZ),
                     var1.f.p(new cj(this.blockX, 6, this.bedZ)).c().f(),
                     var4.getBlockIn().enabledProp().getBoolean(),
                     var3.s - Math.floor(var3.s),
                     var3.u - Math.floor(var3.u)
                  )
               );
               avj.a(var1.v, S.d("vmljLI+uNTGdnAHoqJ6QZwKM8WF65EBZ9AC/bQGCOYb/V8V/ogdTziqQB9X8vg==", 1135573012), var1.d, var1.e, var1.b());
               var4.getBlockIn().enabledProp().set(false);
               this.blockX += 10;
               var3.e(
                  String.format(
                     S.d("WMDIFxSlGQmzmoRaZOWhA6DeYcXhKpHjeyeoyP0Qf/187ObRkANeLndmoM6J48AXfe4=", -999196486),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.e(String.format(S.d("EI9ViKBpfkDaJKcJthXZNAHOfjk1WmWg8lNHfHNxvEyvndGQd6OSUiLXSGBGAQ==", 764725923), this.blockX + 0.5, this.bedZ + 0.5));
            }

            if (var2 == 595) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 598) {
               var4.getBlockIn().enabledProp().set(false);
            }

            if (var2 == 601) {
               this.chatBefore = chat(var1).size();
               var3.e(
                  String.format(
                     S.d("TUXc0lq6jyK8MXrtkBEw2gytt++UN1YW3QtEdo9EW05np+AM7O/jJgmhenW0uTxvmAU=", 1925225826),
                     this.blockX - 1,
                     this.bedZ - 1,
                     this.blockX + 1,
                     this.bedZ + 1
                  )
               );
            }

            if (var2 == 620) {
               this.line(
                  S.d("pOuNw85c8u4dALld4XL90CpGnK9lmW4Hg5ALN3/YhIEoB6u2O4z+Kt5s29Z8AXP4ZNfZR74UwEIB9jR0XZc=", -2084686153)
                     + blockCount(var1, this.blockX, this.bedZ)
                     + S.d("wXkjELkemz0a+hkKTy1V/smx6IsPPsECTOri+Gli5HhRQw6g86DQrQEUZ30JmHyWG08=", -1996147262)
               );
               this.line(
                  S.d("zUvvS/9hMB3IfdWTbQqM4HURRqur7w9JkZcBh1JQWbwEnGDUyk+Qx2XmMxHO+0WlBd2kzUn3bRMllBye8MgnWHHr8+XBdICL2IM1Gryt8Q62IQ==", -538481737)
                     + newChat(var1, this.chatBefore)
               );
            }

            if (var2 == 625) {
               var4.getBlockIn().enabledProp().set(false);
               var3.e(S.d("fFBi+F63qkcP7ETwqWvBOhcV4+J+0g==", -2007391591));
               var3.e(S.d("8fLstpevsA1T5T01W5qhLsbd", 700506058));
               this.ladderX = (int)Math.floor(var3.s) + 20;
               var3.e(
                  String.format(
                     S.d("VnQvQSydWSOQzFs4YFKHg8ZUfXqeNbCZry3/6VLa2xcl1oNDH5itKFAtqddVRlK8TopQkw==", 1684385365),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.e(
                  String.format(
                     S.d("eHQyYnhVHfHZwQiQ5nQwtmCHOlD/HERaBZN603dpjqNaQEIo00NkM0k/LA0A2N6tuZM3aqPg/b4=", 1571387362),
                     this.ladderX + 1,
                     this.bedZ,
                     this.ladderX + 1,
                     this.bedZ
                  )
               );
            }

            if (var2 == 630) {
               var3.e(
                  S.d("Ki+hAJPdg1jV7n7qIUI+bF83cVOwyBLF7B2XYwxvcXbufljPeAYaf0OgPAuf/0QY4K4tCRqX60AnQefO7uVEylknCkfKga1oF/jTPX2CZCzW+ozmJ8a1Hw==", -339086790)
               );
               var3.e(
                  S.d("qoPtHySSjRGxwegcM9FWdh6rmKipXTLu+D+MuXNMQZ4YfCC85d4QSJIa/krrb3HPCwPRm3GVryuT5577AwpCXVoGRm9QkCBIw95Jnb0gLCJBPTvnAaq1l7wWQlc=", 882963238)
               );
               var4.getClutchAssist().ladderProp().set(true);
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 635) {
               var3.e(
                  String.format(S.d("vPxlSeSmQhuZgsrgLklIGg5g/qjylsvKE+3lHYCVB9AZ+FPvd4k/zJQCGOlg2UBqzxI=", 1353421257), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.i(20.0F);
            }

            if (var2 == 638) {
               var3.w = -2.0;
            }

            if (var2 >= 636 && var2 <= 700 && (var2 % 5 == 1 || var2 >= 638 && var2 <= 650)) {
               this.line(
                  String.format(
                     S.d(
                        "qLpq9tACOnfhbzPQqH/eyinKBwzzHk4cMeMFRFLaJnZ7Uc1r3uHVUq5G2QhtSap4bemxjndZ0/xO11uVUHyOoBKofEZGQ0Rw8bLWpglkmJGerpxKj9+NRo/DEfjV31+EdayIn5YD3LMZnD5fLrbl2OsVLyhVvQDcBS/KV61SgnZEfkwotYxsbv7uk/5++Nu13JlEvhys2kdaWsTwy/J/F3LrGIg92wkrgr4HBw==",
                        -595311825
                     ),
                     var2,
                     var3.t,
                     var3.w,
                     var3.k_(),
                     var3.av(),
                     var3.bn(),
                     name(var3.bA()),
                     var1.m == null ? S.d("oYE=", -1564320314) : var1.m.getClass().getSimpleName()
                  )
               );
            }

            if (var2 == 701) {
               StringBuilder var45 = new StringBuilder();

               for (int var66 = 4; var66 <= 34; var66++) {
                  for (int var82 = -1; var82 <= 1; var82++) {
                     afh var96 = var1.f.p(new cj(this.ladderX + var82, var66, this.bedZ)).c();
                     if (var96 == afi.au || var96 == afi.L) {
                        var45.append(var96 == afi.au ? S.d("Jx0/CuJM6/tBETL8", 1631313067) : S.d("/1TncH9LxsM=", 198133075))
                           .append('@')
                           .append(var82)
                           .append(',')
                           .append(var66)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("OxfXekWgfmnDYWbAQis80IAH1dL5fBODxN/YfKtHFXio/ZskCFAdqcDX88M=", -1153607585)
                     + var45
                     + String.format(S.d("Kpr0uByci8qtGBbqTH4LKA1CKPxsVlJALnxd2/zihJ2fyAMQmZdQ9dUaL4jkHMQj", -1966607622), var3.t, var3.bn())
               );
               avj.a(var1.v, S.d("7Ce59ZlY9EOeGiRCCu67g2+NjGlBCtyVWcL8kCNaNql8oJ98gb5nxzbc8hI=", -1547926872), var1.d, var1.e, var1.b());
            }

            if (var2 == 705) {
               this.ladderX += 12;
               var3.e(
                  String.format(
                     S.d("ABvp/cO22FaZMmX67ioxZKcCXIMbKssX4qnXT0HhwsKxrZvpMI1TQkDoT7qR6Umrwi3wvw==", 887643288),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.e(
                  String.format(
                     S.d("4iguzcn8jUjVeEDoHdwGIa6sz1xTWTibWGniuSkldczm7Je5VL03yVPrypA5Q2NtaOlhiDvZ6WU=", 2088880105),
                     this.ladderX + 2,
                     this.bedZ,
                     this.ladderX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 710) {
               var3.e(
                  String.format(S.d("fzeFFE6yeoA2tyQ4pJ7U2VS+tLvL3ZwSWdiSDCvdnslGhnyqQ4DJW2vPv+8y6QgDtOc=", 443693192), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.i(20.0F);
            }

            if (var2 == 760) {
               StringBuilder var46 = new StringBuilder();

               for (int var67 = 4; var67 <= 34; var67++) {
                  for (int var83 = -1; var83 <= 1; var83++) {
                     afh var97 = var1.f.p(new cj(this.ladderX + var83, var67, this.bedZ)).c();
                     if (var97 == afi.au || var97 == afi.L) {
                        var46.append(var97 == afi.au ? S.d("D7UkUSPb0aryBYPG", 1737807488) : S.d("m6x8IxZsvFw=", 1351845763))
                           .append('@')
                           .append(var83)
                           .append(',')
                           .append(var67)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("vbNUSJdBc90fvLqiMDeP5b7VMSoYmx7hvxQlw7KoSS3St0i+O3Y8pBVEvzH40t5Rq6BuaOVW", 1365828417)
                     + var46
                     + String.format(S.d("Fcp9Iw0HxM3WC8aJz9JnotXjOg+VrYyOFsJn4KPbgaQJ8E8ftKkfXjI6MWTg6cpB", 1778647562), var3.t, var3.bn())
               );
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 762 && (var3.I || var3.bn() <= 0.0F)) {
               var3.cb();
               var1.a(null);
            }

            if (var2 == 765) {
               this.ladderX += 12;
               var3.e(
                  String.format(
                     S.d("AX86XRp7cL0gtiYJDIn3jHxKPfdbCiSMJYMqKCLV+xTOpP4AMrVOzSbbg6dUV6ZCassc5Q==", -2081600631),
                     this.ladderX - 2,
                     this.bedZ - 4,
                     this.ladderX + 20,
                     this.bedZ + 4
                  )
               );
               var3.e(
                  String.format(
                     S.d("1Gp/YntPPofemnf0ZQPaOKepbOZXjca0YqmW4pXmA14m9DdaoJBeqwZmKYW9SiOdTzeoyIGjUNg8qw==", 1399392601),
                     this.ladderX - 2,
                     this.bedZ,
                     this.ladderX,
                     this.bedZ
                  )
               );
               var3.e(
                  S.d("q+c4yPvZz7iipHH5c2XcCu1tkTH1oBNZJFFjLxoEUgJGwXFrM6dkA5vv/vWcbLIR/ZqGT20tkuDIJlTZa5jkVdwo/mza4gZYuzGF8a3A+8+hVexodVnw2g==", -1689196452)
               );
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 770) {
               var3.e(
                  String.format(
                     S.d("hmB6pg+fGaXBCdERN+967cuNoREdeYH1KRTs40ke8ZI9HMKvXZ9ZQzyrUAzdgHGiPCL3qg==", 1445531443), this.ladderX - 1.5, this.bedZ + 0.5
                  )
               );
               var3.i(20.0F);
            }

            if (var2 == 775) {
               avb.a(var1.t.Y.i(), true);
               avb.a(var1.t.ae.i(), true);
               var3.d(true);
            }

            if (var2 == 778) {
               avb.a(var1.t.ac.i(), true);
            }

            if (var2 == 780) {
            }

            if (var2 >= 776 && var2 <= 805) {
               Field var47 = ave.class.getDeclaredField(S.d("aGVRgSCn2Bj+nKXUhplkWrwsHQG2FvN0RIuwxDLKhZssTROWnZcSAA==", 1062885431));
               var47.setAccessible(true);
               var47.setInt(var1, 0);
               GameAccess.rightClickMouse(var1);
               boolean var68 = var47.getInt(var1) == 4;
               this.line(
                  String.format(
                     S.d(
                        "T7TPIF9c2Z450TaUfQy63eeThW6Kysi9j80giOEiAQbaF0uaPF9yncE4eyeFUIYYUl9tIqPofjUE9fW/lNXbkO3FOMqXJp3aR3oeaDoOXgkn20QV3T1iFkGZjBDEbSrPkUuSuyz8gbqZsEh/+ahK2qGqJNS8PtF5ctYrxCVOOwCBxg==",
                        -1921315575
                     ),
                     var2,
                     var68 ? S.d("BFXitH2NTy/94819VUk+yHWDYeULEa+Z", 1172070772) : S.d("lMgEbOCRDy8=", -1248728505),
                     c.isRotating(),
                     InputLock.locked()
                  )
               );
               RotationManager var84 = RotationManager.get();
               if (var2 > 776 && Math.abs(ns.g(var84.getSentYaw() - this.lastSent)) > 30.0F) {
                  this.snaps++;
               }

               this.lastSent = var84.getSentYaw();
               this.line(
                  String.format(
                     S.d(
                        "ywDUUi7A1P0K5xuB3xlhoQmJ9GL+kLiB8V01yV+vzEm+p6/9n/+6hpn26vjZr8aaCIY2yHPA5htRLRhQTc8vB22BawOUEjTXFYai1ei8pWZr2adU+Px3lN3rlxThLOu9WLsp9RAw2qNtcwEsz3yJm4+/4Up22VQL1D6fc0oKF9j62+AUzywHyNSWvROMS+yEQScHKRvcXrs1oZGkcIS1hH/YCT2Itq5NyoiYbCmPZ74iXcWJU8n20a2DZEsClEaklGXz3PCpluQzCitG1/6QhFi1STiKH+IIrIyMjTDEx+NG85Vb/8htOBmyE1s1mhfLvgcY5sT4qJTK4wCsZZKeQ8prYCM=",
                        -670669447
                     ),
                     var2,
                     var3.s - this.ladderX,
                     var3.t,
                     var3.w,
                     var3.v,
                     var3.x,
                     var3.y,
                     var84.getSentYaw(),
                     var3.b.b,
                     var3.b.a,
                     var3.b.c,
                     var3.aw(),
                     s.serverSprinting(),
                     var3.C
                  )
               );
            }

            if (var2 == 806) {
               avb.a(var1.t.ac.i(), false);
               this.line(
                  S.d(
                        "WsV4VSIqQSU+NdedD3ijPRa/VCnJHiif41w0OFvkGoP62PILNpwpblOaP/PacUwW/0cm+ov8MOnzvmJE/wM+9Hj2igGJg57SLFG70PmNIAlT9MdM+POeCLqrYOc21jthaLJXtvPyAsBurgW4+K3bpmCncNwaXrDN9dBV5NFOgP7OFSQ6",
                        -1183552824
                     )
                     + this.snaps
                     + S.d("0ss6oFC9tzEcvdu9", 1493122312)
               );
               this.line(
                  S.d("eZvDfuGmz9OCBqTlcX5YAHkC3OBOKlYHK0QFQjpZMoKuwHQxRwuEfeSRgjBzp0Axe/dxsON+AmM=", -406144564)
                     + s.placements()
                     + S.d("dxgKGXL+HABsKyDXtxyHRRl+CvR/jzV3t1A=", -1082077086)
                     + s.serverMisses()
                     + S.d(
                        "wm7Q+g9v1WlZlcMdJ6Taj+4HOR35QK9RZRvN/5troCS4rx4wypizmBhpkaYZq39MNdbQfiM4AoN+ICvW/WKR0A9taLCCDdXyDnA+JSLlxfovY1e5QmSr7/ySLkFdJg==",
                        711307997
                     )
               );
               StringBuilder var48 = new StringBuilder();

               for (int var69 = this.ladderX - 2; var69 <= this.ladderX + 10; var69++) {
                  for (int var85 = 30; var85 <= 40; var85++) {
                     if (var1.f.p(new cj(var69, var85, this.bedZ)).c() == afi.L) {
                        var48.append(var69 - this.ladderX).append(',').append(var85).append(' ');
                     }
                  }
               }

               this.line(S.d("x+DJYjbHKghsmCXX5URGFaFhNVakP58fa6972ojGggASS9Caok8TuvIjNd1EDg==", -2072583642) + var48);
               avb.a(var1.t.Y.i(), false);
               avb.a(var1.t.ae.i(), false);
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 900) {
               var3.e(S.d("PMuy62jh70Sz2kMwYRSAJI/XnjRuWw==", -1069483647));
               Recovered_2k var49 = var4.getAutoChest();
               Method var70 = null;

               for (Method var110 : var49.getClass().getDeclaredMethods()) {
                  if (var110.getName().equals(S.d("vlE2O8l4Je/w6ZAv", -381099508))) {
                     var70 = var110;
                  }
               }

               var70.setAccessible(true);
               Class var87 = var70.getParameterTypes()[1];
               zw[] var99 = new zw[]{zy.m, zy.s, zy.w, zy.E, zy.c, zy.be, zy.aQ, zy.q, zy.bO, zw.a(afi.L)};

               for (Object var118 : var87.getEnumConstants()) {
                  StringBuilder var14 = new StringBuilder(S.d("16iEyIz/KdghzTlIkT6NQVj3GpDJbw==", 1440190905) + var118 + S.d("iAg=", 167298284));

                  for (zw var18 : var99) {
                     var14.append(' ')
                        .append(var18.a().replace(S.d("u12dRl2TcvOI3g==", 2000113295), "").replace(S.d("mQ6tUWuwRsTtnA==", 724951480), ""))
                        .append('=')
                        .append(var70.invoke(var49, new zx(var18), var118));
                  }

                  this.line(var14.toString());
               }

               p var106 = var4.getPartyDodge();
               var106.mapsProp()
                  .set(
                     new String[]{
                        S.d("Iq7CceqRnhE=", 1368842570),
                        S.d("hPBv+uz8xYXGVwMmKPELSYx4JVc=", 1981235019),
                        S.d("nE+rScEsx9fAftSQnUjwvw==", -895096066),
                        S.d("phEIhJRWfOSLd1+j2pN/xqGuNMI=", 491496762),
                        ""
                     }
                  );
               Method var112 = var106.getClass().getDeclaredMethod(S.d("fu5CHFjGBIY=", -283116656));
               var112.setAccessible(true);
               this.line(S.d("MhJHGguSgbrFMMzE859sBW/KmybLXyGcasSuLOnrkdLxX7Rt", 831828494) + var112.invoke(var106));
               Field var117 = var106.getClass().getDeclaredField(S.d("1VRqynoPLl4gfCEnJXLfDGiR8xycKxbf+npMDA==", 1979266154));
               var117.setAccessible(true);
               Object var119 = var117.get(var106);
               oq var120 = new oq(S.d("dg3SEQtXhXbGXJapjBSSHv5761oW3aPla576Laao1ow=", 631063443), true, 54);
               var120.a(10, new zx(zy.aK).c(S.d("tKEc+GwLN+nY94legfDpog==", 1590960751)));
               var120.a(11, new zx(zy.aK).c(S.d("mSJYByc8KXTenSL0oD3Msl4CShsy9hMj", -1982254566)));
               var120.a(12, new zx(zy.aK).c(S.d("27HZFTsJ2gBUFz7HLdpR3hGw", 948412917)));
               var120.a(50, new zx(zy.g).c(S.d("RWbfLAlB5+z3UNfwqQa/Z2JroJDRSA==", 1389743583)));
               xo var121 = new xo(var3.bi, var120, var3);
               Method var122 = var119.getClass().getDeclaredMethod(S.d("r5zPlGah/u66fPrA9TFqwGIgXZSEMQ==", 1014829255), xo.class, List.class);
               var122.setAccessible(true);
               List var123 = (List)var112.invoke(var106);
               this.line(
                  S.d("Cvx6rExn0MtbcBzOatL4ikqWAu+aNgBk/0dlrAPcx0+o1KJY7Kc=", 1337935351)
                     + var122.invoke(var119, var121, var123)
                     + S.d("poFUm9y5WoyP19tY", -1833761409)
                     + var122.invoke(var119, var121, var123)
                     + S.d("IizpwO5ngbIlNOFS", 1595486833)
                     + var122.invoke(var119, var121, var123)
                     + S.d("kd5vwRKIP/4Q9mSkIKl/0KXj/u2LU7rbMy6mC8Zrs/7G7AuAEAsNati9/TbS5ihXTFqEug==", 1917847745)
               );
               this.line(
                  S.d("doqiLpaPcRy+2QjqeLJOxWwu93jFMCzqMMoRsWUg+PXmgx38HylrjaFmie/NSkOv0ZmKmp0TupE=", 1278244751)
                     + var122.invoke(var119, var121, Arrays.asList(S.d("aBuUFQfBP8A=", 1882764308)))
               );
               Method var124 = var119.getClass().getDeclaredMethod(S.d("sMFO8QDHZfleEC+DHcnrvLeP", 460172860), xo.class, String.class);
               var124.setAccessible(true);
               this.line(
                  S.d("6omZywQHXQnZZUmhhlobuA9/vdlHpkkZJyS+KA/9VKCC7raMYRDP7iyr5wgGKXrr/mCdfg==", -253562004)
                     + var124.invoke(null, var121, S.d("C8yJjEfRKr669jfeEIP7xyF+", 1112718900))
               );
               var106.mapsProp().set(new String[0]);
               Recovered_3j var19 = var4.getTimerWaterBeacon();
               Method var20 = var19.getClass().getDeclaredMethod(S.d("z7fw4jn5afc=", 376914342));
               var20.setAccessible(true);
               Method var21 = var19.getClass().getDeclaredMethod(S.d("2LwbG+7mZVAJhEIWGUqYToqD8lo=", -1409257356), wn.class);
               var21.setAccessible(true);
               boolean var22 = (Boolean)var21.invoke(null, var3);
               var3.bA.c = true;
               boolean var23 = (Boolean)var21.invoke(null, var3);
               var3.bA.c = false;
               this.line(
                  S.d("saySqGXgJuZamni+wEcDl3NRW2w50x0ui6H4Vlwc7bt8CJvA", 379282823)
                     + var20.invoke(var19)
                     + S.d("rvqG43j0TceG/C+vnFmI9YgZy0gVTcP/fGYTJ4+RuhbV1uTxNQ4cD16Wfk4=", 60032231)
                     + var4.getTimerWaterBeacon().maxYProp().getInt()
                     + S.d("02BsuOeUCtOAm5eukT0ICmzJzY4MDs2rCFduSFKu", -962083845)
                     + var1.f.U()
                     + S.d("C06ZsgK/rq8IWxWqT59rF6TQYg6L814OWBgSgwpAxmp8t2X/sXSx+ff4", 1570657396)
                     + var22
                     + S.d("N/EWAwJXB8ht9v2QkMXEoFFm", 558407072)
                     + var23
               );
               var4.getNickHider().originalSkinProp().set(true);
               var4.getNickHider().enabledProp().set(true);
               this.testInfo = new bdc(new GameProfile(UUID.randomUUID(), S.d("7NCxKNyws5DB1rxyz+kgeA==", -1158590250)));
               this.otherInfo = new bdc(new GameProfile(UUID.randomUUID(), S.d("DR9Eo83Elh/tIZnU", -1317809944)));
               this.chatBefore = chat(var1).size();
               var4.getProfiles().create(S.d("SVVQFm7VdYA+MZGgQWj6PA==", -1897671198));
               ClickGui.rebuildForTest();
               StringBuilder var24 = new StringBuilder();

               for (Tab var26 : ClickGui.allTabs()) {
                  if (S.d("lm+4hqYRjZphqZxC", -703148195).equals(var26.title)) {
                     for (Tab.Module var28 : var26.modules) {
                        var24.append(var28.name);
                        if (var28.config) {
                           var24.append(S.d("tOM/cWWXA8oI51fVitfMaA==", 1319848998));

                           for (Tab.Section var30 : var28.sections) {
                              var24.append(' ').append(var30.title).append('(').append(var30.settings.size()).append(')');
                           }

                           var24.append(']');
                        }

                        var24.append(S.d("ZOKHrQ==", -1439650881));
                     }
                  }
               }

               this.line(S.d("NwVzq+ujV97rlpu1/xfU3GM8oaZG1jmE", -1439325424) + var24);
               ModernGui.showPage(S.d("JKh98Sem8jZcEiy6", -266645479), S.d("KFY6kDlnpWZDudpUpcc=", -764266253));
               var1.a(new ModernGui());
            }

            if (var2 >= 901 && var2 <= 960 && var2 % 5 == 1) {
               this.line(
                  String.format(
                     S.d(
                        "66eGQoS7N5qZqW37Sgps/Bjy/Ph7f2vKtzcVIilCKXEFikQkKoWhzbWwKRupvXtKYCQrladHOXMgR2OuvYvOGNAS37yI5FYLkPkoBzEaYG4VI7bDXkxK/+Ba", -1080338939
                     ),
                     var2,
                     this.testInfo.g(),
                     this.testInfo.f(),
                     this.otherInfo.g(),
                     var3.i()
                  )
               );
            }

            if (var2 == 912) {
               avj.a(var1.v, S.d("yaHN2SdV5OuSWvYwPIUiJx0z2VH9oFK83e/KBiU8RKFrSvqO+JZWHhiB1j+LLg==", -1564118619), var1.d, var1.e, var1.b());
               var1.a(null);
               var4.getProfiles().delete(S.d("SDH/sJmkWjAH2wQB/lw2Fw==", -241272654));
               this.blockX = (int)Math.floor(var3.s) + 30;
               var3.e(
                  String.format(
                     S.d("/+7NzhJ4BSFyhKSysL82cJn0IG6kliuE9a7fNBB5dUIGgebMFUNEvVeug+qis3IU34E=", 204443796),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.e(
                  S.d("Dd5Sbm7JKao+USiBbswI8eAiDXwPEij/QkryZ+dsMTkiPUGb51fFj/4n/hfg23YtTxBAsutQifRhdHsP4ViaSI3x2xO2DVXZ9Xc2HEwmXDcZIDXR/iduSg==", -1250396312)
               );
            }

            if (var2 == 915) {
               var3.e(String.format(S.d("MoWNTvPMwh6R7MWU7tXCksu/SYrBpfo5tsxXFnIY8za3b670mYpFObbndLkopA==", -721618564), this.blockX + 0.8, this.bedZ + 0.3));
            }

            if (var2 == 920) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 >= 920 && var2 <= 950) {
               Method var50 = var4.getBlockIn().getClass().getDeclaredMethod(S.d("h+Jue8AP52f98tgn+TedFA==", -784248672), ave.class);
               var50.setAccessible(true);
               int[] var71 = (int[])var50.invoke(var4.getBlockIn(), var1);
               if (var2 % 2 == 0) {
                  this.line(
                     String.format(
                        S.d("G6zyQY0YUmHuNK07kacyvUp9qYVdPFxnrEx3NcO0DPnB6ulQEds5ebagwLvo1sSjBkKA7eUA/XbavEbSCUA=", 322163491),
                        var2,
                        var4.getBlockIn().enabledProp().getBoolean(),
                        var71 == null ? S.d("5uE=", -1187622673) : var71[0] + S.d("T4w=", -1142736437) + var71[1]
                     )
                  );
               }

               if (var71 != null && var71[0] >= 3 && !this.blockInShot) {
                  this.blockInShot = true;
                  avj.a(var1.v, S.d("t+kJYOCvo3cP965gYSNdObyOpVyk3r9WilCgzJquBBuI+SOO28RbIFHRceG6bg==", 661280330), var1.d, var1.e, var1.b());
               }
            }

            if (var2 == 951) {
               var4.getBlockIn().enabledProp().set(false);
               this.line(
                  S.d("W07iEabj5l2Wy/GPC0FQ1ZsYweQ5/7Q5f3EYyFMoqvI5XsutcEWS1z0EFYC3+7hkhZHT6+IZfJsZS9R8JchRkw==", -386708677)
                     + blockCount(var1, this.blockX, this.bedZ)
               );
            }

            if (var2 == 960) {
               this.line(S.d("H4NWZPduAHwtGYWrNQEkptUloa4s5bYLy+3MR58e41MprA==", 1927163763) + newChat(var1, this.chatBefore));
               var4.getNickHider().enabledProp().set(false);
               var4.getNickHider().originalSkinProp().set(false);
            }

            if (var2 == 970) {
               var3.e(S.d("g3PCsM3KyCdLfXLHpxBTfvoPwua6jw==", 799960199));
               var3.e(S.d("qcmXAaSg+j7O3lGzuuEV6jI4kJOzrr6SUmw=", 189134996));
               this.nukeX = (int)Math.floor(var3.s) + 20;
               this.nukeZ = (int)Math.floor(var3.u);
               var3.e(
                  String.format(
                     S.d("HH3fUzuQAe9Oy1nSPANjVd9oHak0EEQ44vtxSJDI+iuyny5YAMCSu2vQKJdVNzTLRfE=", 1810156035),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.e(
                  String.format(
                     S.d("8UHojlCQlDd5Gau2cu4civC+nvbM+tu7k+3LCFQ87474OauljPC/A2Pes3VXDScWmvtZyvMr", 1451626829),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.e(String.format(S.d("6DZTwdN5vo5fD8N7hNVtreWatSbsP8HPWyDJ6cgpRliRfLo9cGhr2FjRvLu39A==", 133647367), this.nukeX, this.nukeZ));
               var3.e(
                  S.d(
                     "qydH8jhxfVco/3kxqj6P69ct2x9GmDlazQsH2z6LguB1fdZUSQSYjKw5JXy9hyHAhQX1XNLelL/DVm9O9GZz+GMs2ffivN5YDAdHPSTQiD8DNmATpod0URSUyU85WY51rVsDMcCx9oziAi9E",
                     -1638099524
                  )
               );
               Recovered_10 var51 = var4.getBedNuker();
               var51.surroundingsProp().set(false);
               var51.whitelistProp().set(false);
               var51.toolCheckProp().set(false);
               var51.rangeProp().set(4.5);
               var51.modeProp().set(S.d("YriraKDmfd8qy4imXKX3KRII", 1287757675));
               var51.showProgressProp().set(true);
               var51.enabledProp().set(false);
               this.nukeAway = false;
               this.nukeBrokeAway = false;
            }

            if (var2 == 973) {
               var3.e(String.format(S.d("Rrhmj75vH1y8D/8IaXzG6CRLxVCo2/RYuHgVvzqUDF4TOlDTrnEUcALRdHEf0g==", 1615491920), this.nukeX + 0.5, this.nukeZ - 2.5));
               var3.i(20.0F);
            }

            if (var2 == 976) {
               var3.bi.c = 0;
               var4.getBedNuker().enabledProp().set(true);
            }

            if (var2 >= 977 && var2 <= 1010) {
               String var52 = Recovered_10.bluetoothState();
               boolean var72 = var1.f.d(new cj(this.nukeX, 4, this.nukeZ));
               double var88 = Math.sqrt(var3.e(this.nukeX + 0.5, 4.3, this.nukeZ + 0.5));
               if (var52.startsWith(S.d("2eDi6n5kn02Pbn5Q", 472420071)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.e(
                     String.format(S.d("hAOeq6cQ1UxN9yxwHR7Mo1X6f79OcUJNSBaz5KrTB2050tH6S4rYO0VJN3SWag==", 1401492326), this.nukeX + 40.5, this.nukeZ + 0.5)
                  );
                  this.line(
                     S.d(
                        "qI3iY3XxcwoXJ/MTXxkeBecT9+q+HNpmyznEPRRgt4G6T3/PQYmpXIKhNHLg5NIBNh7MN99DEUOiVit3T/GLzLIRvlNCxP2eY774J+MkNTvp03XxT2wt+AfLCFQlkfBp72SrjZ78qz3KL1tZ",
                        1553355445
                     )
                  );
               }

               if (this.nukeAway && var72 && !this.nukeBrokeAway) {
                  this.nukeBrokeAway = true;
                  this.line(
                     String.format(
                        S.d(
                           "fRxL+I1DLXtIj2pio6E/z5HueJoJVy20mgqwsPaJn7aqKiJk+TwWLDM5KEDpox82iIQMAG1LU4JBgm9Mblc9JjFpRXUzWuavcQVMoWzunUD2Sy0XmnIc02fo3bIN7VD6/63oTZrlYH/P2oYcUMK+zS5SmfIjQKnv1myFKP00",
                           -387745543
                        ),
                        var2,
                        var88
                     )
                  );
               }

               if (var2 % 2 == 1 || this.nukeBrokeAway) {
                  this.line(
                     String.format(
                        S.d("k67Y+WrqmYAGmL7vONwFKk6YzQ5AqrhGzevjP/OofWG5oI/NxJ1fnrocQp7UQfl2VNKqgFCloRZ8xGHZoL5rl3X1E5UZgPze", -250626514),
                        var2,
                        var88,
                        var72,
                        var52
                     )
                  );
               }
            }

            if (var2 == 1011) {
               this.line(
                  S.d("gpLXBDXXcuMrUk5faPXV95WNSI6IEEFUAWM3BBZMEXWSXQ==", -1757912076)
                     + var1.f.d(new cj(this.nukeX, 4, this.nukeZ))
                     + S.d("zbzDMMAcJk88bGYt57shVSFMw8dTS72OcNwukJsMbfM=", 50847543)
                     + this.nukeBrokeAway
                     + S.d("/UHOZKTI", 845669349)
                     + Recovered_10.bluetoothState()
               );
            }

            if (var2 == 1015) {
               var3.e(String.format(S.d("ebMWf0V4KUTILFpB42q9uWPmAGxjzK24zFnRRCcjnayWFqtF2Tz+giXBhuZaMQ==", -1994208845), this.nukeX, this.nukeZ));
               var3.e(String.format(S.d("ELv1GfaWUSw/ViOJA8XSCx4OCuXKLQFGReJ8NXq96RkcW2XD8GHrgJNuw8YAlw==", -2071229157), this.nukeX + 40.5, this.nukeZ + 0.5));
               var3.i(20.0F);
            }

            if (var2 >= 1020 && var2 <= 1035 && var2 % 3 == 0) {
               this.line(
                  String.format(
                     S.d("oxnFfsIR+xSRCE44XPaSdDUkvVtCXtQnfC1+uVok4JqR4wMh8mKnqHkHfytIZNLlq9FGFkkK0w59Lkfqm4ZhQrLxRwvWE8JgbkP2YFQlfakYMA==", 1479113054),
                     var2,
                     var1.f.d(new cj(this.nukeX, 4, this.nukeZ)),
                     Recovered_10.bluetoothState()
                  )
               );
            }

            if (var2 == 1036) {
               this.line(
                  S.d(
                        "Cw6LsW/RFxw/+or5Duk2vUQQ+DcS3UIGsE0t3g9ftfytd3vVDwoS/LkZzq5RB34IdmOIEA0CfY+Uz4E4Hf6HGWQu6CkWiwEa3F/DIy5qG3vrUZuCPGTVLkCbvOsabFi04H3kF6q6MPAQtqmIFc+Z+Tuu",
                        -1895592318
                     )
                     + !var1.f.d(new cj(this.nukeX, 4, this.nukeZ))
               );
            }

            if (var2 == 1040) {
               var3.e(String.format(S.d("XPgzs5kLt6Ymh0NLGsq9+xKxecDdDlrUZbK/5qvbCUqmHOmz8b7bQD9uQX36uw==", 140508860), this.nukeX + 0.5, this.nukeZ - 2.5));
               var3.i(20.0F);
               this.nukeAway = false;
            }

            if (var2 >= 1044 && var2 <= 1060) {
               String var53 = Recovered_10.bluetoothState();
               if (var53.startsWith(S.d("XDergIidzPBKSCm6", 2054882227)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.e(String.format(S.d("7V5nbIVsxeCh4sOegLF6WExBCrJPlRJhQL06OcfPcIMhU1WvoBgXWfNk", -394584074), this.nukeX, this.nukeZ));
                  this.line(
                     S.d(
                        "BQaEmE8/put70m5I3Bbi3vowDiZnTrLYt9kucYhdbTg8Qt9ecjFUYXdZcq55lbVsnDxBAoTPT7QbX7nXybfOELgI210zLfjVAIo9Q2IWchxJY6jS1fjS84j19gXN2YjuCYXH6c7k90i4CXIE",
                        1838046729
                     )
                  );
               }

               if (var2 % 2 == 0) {
                  this.line(S.d("xBK+8J7iCGAn9hiqs0WfxHHl", 1390691559) + var2 + S.d("dlbFx+nQ", 1991471309) + var53);
               }
            }

            if (var2 == 1061) {
               this.line(
                  S.d("IuXvrbCToVGy7bjfSNmrsk0j2AiswyLv2tzgDEogzRbH3xqnXhwVkbc+2zJBerqGvL9Vroa3HMQ0PRt8ZBRL+Nl6g7c=", -999719513)
                     + Recovered_10.bluetoothState()
               );
               var4.getBedNuker().enabledProp().set(false);
               var4.getBedNuker().modeProp().set(S.d("0pEyBaiYu7r5kw==", 894164907));
               avj.a(var1.v, S.d("LhoyE3LqWXy52NRZYWtU82HCHIt+vDgheG+uH5qTuN3YhrrZNuJxSA==", -928135859), var1.d, var1.e, var1.b());
            }

            return var2 >= 1063;
         }
      } catch (Throwable var31) {
         this.line(S.d("ajlipITzrdwTZR35jrOjjQSagSislA==", 919680010) + var2 + S.d("DBQLog==", 455859906) + var31);

         for (StackTraceElement var9 : var31.getStackTrace()) {
            this.line(S.d("XZDI0hGLHVU=", 703268106) + var9);
         }

         return true;
      }
   }

   void write(ave var1) {
      try {
         Files.write(new File(var1.v, S.d("l1fqDqona0ENCVXc+goW0POA", 1874812899)).toPath(), this.log.toString().getBytes(S.d("w8hAj2EROJvD1A==", -182372566)));
      } catch (IOException var3) {
      }
   }

   private static List<ava> chat(ave var0) {
      try {
         Field var1 = avt.class.getDeclaredField(S.d("JlPA99b/ySTzapmT7Xo0YUxW", 996491069));
         var1.setAccessible(true);
         return (List<ava>)var1.get(var0.q.d());
      } catch (Exception var2) {
         return Collections.emptyList();
      }
   }

   private static String newChat(ave var0, int var1) {
      List var2 = chat(var0);
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2.size() - var1; var4++) {
         var3.append(S.d("hJiXjVnf", -966741014)).append(((ava)var2.get(var4)).a().c());
      }

      return var3.length() == 0 ? S.d("f7sMrtEE3bomr8AoI3WuznnR", -1841589468) : var3.toString();
   }
}
