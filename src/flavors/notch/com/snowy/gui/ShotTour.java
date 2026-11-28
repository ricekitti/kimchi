package com.snowy.gui;

import com.mojang.authlib.GameProfile;
import com.snowy.Snowy;
import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.config.Profiles;
import com.snowy.config.Property;
import com.snowy.core.event.EventBus;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.module.Mods;
import com.snowy.rotation.RotationManager;
import com.snowy.script.Block;
import com.snowy.script.Packets;
import com.snowy.script.S22;
import com.snowy.script.S23;
import com.snowy.script.SPacket;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.InboundPackets;
import com.snowy.util.TickActions;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_1q;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_3g;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_41;
import com.snowy.z.c;
import com.snowy.z.f;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.s;
import com.snowy.z.t;
import com.sun.management.ThreadMXBean;
import in.a;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import javax.imageio.ImageIO;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ShotTour {
   private static final String[][] FEW_PAGES = new String[][]{
      {S.d("VLVZWHkdng8Zfwk4", -1937058702), S.d("dtpmpSorYLz0xtzeApzp8Zqx", 1354398752)},
      {S.d("7vd5OiYtPG558ztE", -1593389855), S.d("/YO3i2DePZFPnoHvyaVCpfoM+SqEYiGa8Pc=", -920996963)},
      {S.d("krzy7erA6u+o3pRI", 1176099151), S.d("9BfXYI+TvnhbTNzCs0JiTFlquBMjknDGwmY=", -1136478064)},
      {S.d("LaByyvjQqKNAzWqm", 1215323755), null},
      {S.d("SFbfzeNtmlTQE3UsgA/v2aAT", -540160633), S.d("bJTQEekQ", 930754091)},
      {S.d("bR5UMX8d0UvVH5+wChk=", -1210200396), S.d("wAcuBfBV2eZVB3C5FEDYkuevYT50VA==", 1857237210)},
      {S.d("FzmQEhSz", -1951179350), null}
   };
   private String[][] PAGES;
   private int ticks;
   private int page = -1;
   private boolean worldStarted;
   private int clutchX;
   private int nukerY;
   private int clutchZ;
   private final StringBuilder clutchLog = new StringBuilder();
   private final BatchTest batch = new BatchTest();
   private final StringBuilder profLog = new StringBuilder();
   private long profAlloc;
   private long profGcCount;
   private long profGcTime;
   private long profNanos;
   private long profCalls;
   private long profBytes;
   private static final int PROF_START = 60;
   private pk profTarget;
   private final StringBuilder b2Log = new StringBuilder();
   private final StringBuilder bwLog = new StringBuilder();
   private ModernGui bwGui;
   private final StringBuilder ckLog = new StringBuilder();
   private azc ckInv;
   private int ckLast = -1;
   private final StringBuilder ckTaken = new StringBuilder();
   private final StringBuilder vcLog = new StringBuilder();
   private final StringBuilder modeLog = new StringBuilder();
   private ModernGui modeGui;
   private final StringBuilder velLog = new StringBuilder();
   private InboundPackets.Hold velHold;
   private final StringBuilder wallLog = new StringBuilder();
   private bex wallEnemy;
   private final StringBuilder apLog = new StringBuilder();
   private String apLast = "";
   private boolean apWasOn;
   private final StringBuilder ddLog = new StringBuilder();
   private DropdownGui ddGui;
   private int ddInputPasses;
   private int ddFrames;
   private boolean ddCounting;
   private final StringBuilder cfgLog = new StringBuilder();
   private final StringBuilder toolLog = new StringBuilder();
   private final StringBuilder bedLog = new StringBuilder();
   private final StringBuilder timerLog = new StringBuilder();
   private int timerStep = -1;
   private long timerStepAt;
   private int timerFrozenTicks;
   private final StringBuilder bridgeLog = new StringBuilder();
   private cj judgeSpot;
   private Map<cj, Boolean> judgeSeen = new HashMap<>();
   private int judgeOk;
   private int judgeBad;
   private aui judgeEye;
   private int judgeNextBad;
   private int safeStops;
   private int wirePlaced;
   private int wireTurned;
   private int wireMisses;
   private int wireSame;
   private int wireRestored;
   private int judgeSame;
   private auh judgeHit;
   private double judgeMargin = 1.0;
   private int woolBefore;
   private final StringBuilder placersLog = new StringBuilder();
   private int[] placersWire = new int[5];
   private int placersSame;
   private int placersBack;
   private final StringBuilder fireballLog = new StringBuilder();
   private int fireballAttacks;
   private final StringBuilder fisherLog = new StringBuilder();
   private int fisherAttacks;
   private boolean demoShotA;
   private boolean demoShotB;

   private String[][] pages() {
      if (this.PAGES == null) {
         if (System.getProperty(S.d("gMKiShKPL3wnnpxUwBEf/iEhnI8uFL/eATyOKA==", 1340563720)) == null) {
            this.PAGES = FEW_PAGES;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = System.getProperty(S.d("2jS1I4+W5g/2DI9MflS0ifIpMLH4T9UBE6JM5LHW", -2051266311));
            List var3 = var2 == null ? null : Arrays.asList(var2.split(S.d("Uos=", -992362467)));

            for (Tab var5 : ClickGui.allTabs()) {
               if (!var5.aggregate) {
                  for (Tab.Module var7 : var5.modules) {
                     if (var3 == null || var3.contains(var7.name)) {
                        var1.add(new String[]{var5.title, var7.name, S.d("uoHESPi2", 460576055)});
                        var1.add(new String[]{var5.title, var7.name, S.d("DtpSSAmr", 858599798)});
                     }
                  }
               }
            }

            if (S.d("Yw3Sw75CvVKXeuOP", 545623193).equals(var2)) {
               var1.add(new String[]{S.d("jbIuw1QYgdJ4ETUtTY91u/hn", 779237603), null});
            }

            this.PAGES = var1.toArray(new String[0][]);
         }
      }

      return this.PAGES;
   }

   private static long allocBytes() {
      try {
         ThreadMXBean var0 = (ThreadMXBean)ManagementFactory.getThreadMXBean();
         return var0.getThreadAllocatedBytes(Thread.currentThread().getId());
      } catch (Throwable var1) {
         return 0L;
      }
   }

   private static long[] gcTotals() {
      long var0 = 0L;
      long var2 = 0L;

      for (GarbageCollectorMXBean var5 : ManagementFactory.getGarbageCollectorMXBeans()) {
         long var6 = var5.getCollectionCount();
         long var8 = var5.getCollectionTime();
         if (var6 > 0L) {
            var0 += var6;
         }

         if (var8 > 0L) {
            var2 += var8;
         }
      }

      return new long[]{var0, var2};
   }

   private void profTick(ave var1) {
      if (this.ticks == 1) {
         for (Tab var32 : ClickGui.allTabs()) {
            for (Tab.Module var44 : var32.modules) {
               for (Tab.Section var54 : var44.sections) {
                  for (Setting var60 : var54.settings) {
                     if (var60 instanceof Setting.Toggle && S.d("16/u1lQbEagxcxPhMoY=", 253366664).equals(((Setting.Toggle)var60).property().getName())) {
                        ((Setting.Toggle)var60).property().set(false);
                     }
                  }
               }
            }
         }

         var1.t.g = 260;
         var1.t.t = false;
         var1.t.z = false;

         for (Mod var33 : Mods.all()) {
            var33.enabledProp().set(false);
         }

         for (Tab.Module var34 : ClickGui.switchableModules()) {
            if (var34.setter != null) {
               var34.setter.set(false);
            }
         }

         String var28 = System.getProperty(S.d("8wOIoMkMDKBMwWaUlP/Sefvg+n02qJx7nK2/LpRT", -1650608497));
         if (var28 != null) {
            bew var35 = var1.h;
            var35.e(S.d("FEN9VquHAgerauDbE/qBqhWuLOGX5ztMPdfbLSTEOKzkMsQy3qXM6ILvfYr+8/uXLReJTV4EhLv4ng==", -2133577628));
            int var39 = Integer.parseInt(var28);

            for (int var45 = 0; var45 < var39; var45++) {
               double var51 = var45 % 12 - 6;
               double var58 = var45 / 12 - 4;
               var35.e(
                  String.format(
                     Locale.ENGLISH,
                     S.d(
                        "vFKmBY65/Ee4jXiSzrhf4+VYwTdA3WKMHa9CLnwcuIUZZz90ibNxH28V35mFcSA0Cu+mQJQTfxOzaMbgK5DtbPGNK3zf+WBom29qOR48fsbewNkt9+5Msp0Rk1dgNxbQrL9q6TAyk5r9atYdMngyey2BfPMZuBGcSgVbQfcllPCB8oxduVU=",
                        231833599
                     ),
                     var51,
                     var58,
                     var45
                  )
               );
            }
         }
      } else {
         String var2 = System.getProperty(S.d("yLDeadIgEkOBzWu3fRP6nl+ShR0fASnceBZYYBtTiMxroA==", -203823205));
         if (var2 != null && this.ticks == 30) {
            this.profCrowd(var1, S.d("FM1sCw==", 564721846).equals(var2));
         }

         if (System.getProperty(S.d("JtbZAB/MRbGoyOToh3EmhPGufLdox7yFbb7qWQ==", 88267377)) != null && this.ticks == 32) {
            String[] var3 = new String[]{
               S.d("AzMEPETQ4lDUBQ==", 1602636503),
               S.d("D23ZKtoVmNAWVaxtHw3S8Q==", -1705181941),
               S.d("hsLTJerF0OGnqAetDEGBY2om", 1027657023),
               S.d("UMt69vScpJ2/5x3/Z5mu8nESJ0LhTOJq", -798233404),
               S.d("UcmjqsrOKMRiYMv65JAQVw==", 391508966),
               S.d("SYJcY4TaBcunCH4K", -925686315),
               S.d("CZpAdaO/HpR/mYakGmnzgUoD", 938190986),
               S.d("o/ZNFW0NDJAr/9Re", 1109053391),
               S.d("esFm3n4I+rx3K/oOsrgKPBbZmn4=", -911643404),
               S.d("J1amLBlCnhhiNYR0", -1612694398),
               S.d("IU6dQo6OqLoQt86LKiDw0EXMWH4=", 1164574036),
               S.d("m1dOS31jm7UzOB55kVWtHqoY", 80412988),
               S.d("py0GLnqDpZHSe1FrN8W7Gp1nrUBjDA==", 647667847),
               S.d("T/AjHKRHiumW4gE1B9DLrmhCSDTmxQ==", 1942804619),
               S.d("IYbnKzebryAtGMn2", -1618887351),
               S.d("DZmSiO206KRQd23XGAQI4UZEe4kapynz1Zk=", -1086141719),
               S.d("5UYcGm+e/0SU6IuHwMtlhfy5aPM=", -923666791),
               S.d("02Z6Ny6qYmHxOI26SdYWA9Z3TTk2nQ==", 564233976),
               S.d("aGM6nUQl2/mGqic5xc4=", -1498886436),
               S.d("sWBW5619+k5DFBHH3iM=", -1703680461),
               S.d("fg1kmCis/9g8yQ==", -2077560694),
               S.d("hG4ONDFl9xicbx5Zw7MRwMknTR9t4A==", -936744631),
               S.d("PIODz9NwmlosXjsmuhgasMB8z9c=", 461409371),
               S.d("9qj+nD+zuHfAnQdOTZSHVjg0", 766283639),
               S.d("09a5yOvKrhv02WwUq0IJCErI", -2104356777),
               S.d("zTcal7kSJ4HejUwNo2G1D6Dd9fI=", -1269080422),
               S.d("HQxFCDf+yJ2aeX8gux0h5KJos/k=", -408838083),
               S.d("jGC9PTeyh6/Irfe8TKDpS7K6", 449301974),
               S.d("IvdeBQFEdiJMk1WbhQOC4+lq/m4=", 1191018252),
               S.d("qbCDj+m5C3Hk0D3W", 225123073),
               S.d("WC5ukSZG7YZ19P0USL0jBtEa", 72929982)
            };
            StringBuilder var4 = new StringBuilder();

            for (Tab var6 : ClickGui.allTabs()) {
               for (Tab.Module var8 : var6.modules) {
                  if (!skipped(var8.name, var3)) {
                     for (Tab.Section var10 : var8.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Toggle && S.d("ffvr2kCX/NgCQccuNY4=", -910953673).equals(((Setting.Toggle)var12).property().getName())) {
                              ((Setting.Toggle)var12).property().set(true);
                              var4.append(var8.name).append(S.d("yT0jpg==", -674945417));
                           }
                        }
                     }
                  }
               }
            }

            for (Mod var46 : Mods.all()) {
               if (!skipped(var46.name, var3)) {
                  var46.enabledProp().set(true);
                  var4.append(var46.name).append(S.d("ds0aGQ==", -780283590));
               }
            }

            this.profLog.append(S.d("RbLtKlzawtM=", -18178899)).append(var4).append(System.lineSeparator());
         }

         if (var2 != null) {
            var1.w = true;
            if (S.d("Avd3fw==", -1567450991).equals(var2) && this.ticks > 30 && this.ticks % 40 == 0 && this.profTarget != null) {
               Mods.onSend(new in(this.profTarget, a.b));
            }
         }

         if (this.ticks == 60) {
            EventBus.PROFILE = true;
            EventBus.DISPATCH_NANOS = 0L;
            EventBus.DISPATCH_CALLS = 0L;
            EventBus.DISPATCH_BYTES = 0L;
            EventBus.BY_EVENT.clear();
            EventBus.BY_HANDLER.clear();
            this.profAlloc = allocBytes();
            long[] var31 = gcTotals();
            this.profGcCount = var31[0];
            this.profGcTime = var31[1];
            this.profNanos = 0L;
            this.profCalls = 0L;
            this.profBytes = 0L;
            this.profLog
               .append(S.d("VK+F8ICAsMbf5YYvd2I=", -1045024227))
               .append(System.getProperty(S.d("KWEjeNrUA9J16WwEpLLDAYDRarpPwlih+SIqw2x2khEJYg==", 1444827782), S.d("+js=", -1661168764)))
               .append(' ');
            this.profLog
               .append(S.d("S64Jdx8qeDjxHQ==", -1071277462))
               .append(System.getProperty(S.d("LMIG9RuCRygwinXdibcZwQ3wbSxsRYOH/s8XGzaR", 1024011122), S.d("hKE=", 978241743)))
               .append(S.d("GjoKNet+uMe22VOvwcpveuOqaB+jotDED/67Xi85kko=", -970915143))
               .append(var1.f.f.size())
               .append(System.lineSeparator());
            this.profLog
               .append(
                  S.d(
                     "lIMeKIjtpRndM6Lz58TPCi2U56NZzf/+FwpBaeS9H7pkU0bCcp9iTNZUmQmJtbqPntH99mAGPpxrTe+WZiSArtLVp59er3r1igK0l44iPB2B3rsgFIW8R37tZycUFZCDfL5WvNxojMwswJe6cWrNXPwDguAoN8SPjrJzjXFi9QflBc+zJ1MgfMxkE+cfzQIvLi4=",
                     -42935910
                  )
               )
               .append(System.lineSeparator());
         } else {
            if (this.ticks > 60 && this.ticks % 20 == 0) {
               long var29 = allocBytes();
               long[] var41 = gcTotals();
               long var47 = EventBus.DISPATCH_NANOS;
               long var55 = EventBus.DISPATCH_CALLS;
               long var61 = EventBus.DISPATCH_BYTES;
               double var63 = (var47 - this.profNanos) / 1000000.0;
               long var14 = var55 - this.profCalls;
               double var16 = (var61 - this.profBytes) / 1048576.0;
               double var18 = (var29 - this.profAlloc) / 1048576.0;
               long var20 = var41[0] - this.profGcCount;
               long var22 = var41[1] - this.profGcTime;
               this.profLog
                  .append(
                     String.format(
                        S.d("TwDV1jxbbXseC3LT+3Xa66JvmN/dCPGt1Vbb7f/u9NNshKvxBeAqIMz06nWnp7XJcZy2/auydWJfZr2+QxI=", -81713853),
                        (this.ticks - 60) / 20,
                        ave.ai(),
                        var63,
                        var14,
                        var16,
                        var18,
                        var20,
                        var22
                     )
                  );
               this.profAlloc = var29;
               this.profGcCount = var41[0];
               this.profGcTime = var41[1];
               this.profNanos = var47;
               this.profCalls = var55;
               this.profBytes = var61;
            }

            if (this.ticks >= 380) {
               EventBus.PROFILE = false;
               this.profLog
                  .append(System.lineSeparator())
                  .append(S.d("h5zL1Hd6mNMOUQVmxcMfhAHXB6H6e0n5rjnRnqdQRs9u7rMDJZPEr/If1Mqq8xZp8tgLSHlcUohEpQ==", 1760063248))
                  .append(System.lineSeparator());
               this.profLog
                  .append(
                     S.d(
                        "5fWTeQ4xPysxM9/tbUk7KVboEHBZOlAHyWGF/OonCYJQNdnTkoFqM4en5cOeWGUa+hZJdOKdoz2BpRIPU1Qzxnrcs6n78Xl/ZGbXev0zH6PT5bsSeGiEyf3eZOPmAw==",
                        980567635
                     )
                  )
                  .append(System.lineSeparator());
               ArrayList var30 = new ArrayList<>(EventBus.BY_EVENT.entrySet());
               Collections.sort(var30, new Comparator<Entry<String, long[]>>() {
                  public int compare(Entry<String, long[]> var1, Entry<String, long[]> var2x) {
                     return Long.compare(((long[])var2x.getValue())[0], ((long[])var1.getValue())[0]);
                  }
               });

               for (Entry var42 : var30) {
                  long[] var48 = (long[])var42.getValue();
                  double var52 = var48[0] / 1000000.0;
                  double var59 = var48[2] == 0L ? 0.0 : var52 / var48[2] * 1000.0;
                  double var62 = var48[1] / 1048576.0;
                  this.profLog
                     .append(
                        String.format(
                           S.d("TjNXFD9iA4cRVfdAAsbU0kChMrXV/WanMLMrEbEbW7GsdFAJGha87I8qosA=", 565232724), var42.getKey(), var48[2], var52, var59, var62
                        )
                     );
               }

               this.profLog
                  .append(System.lineSeparator())
                  .append(
                     S.d("7j4WBXrZTfUSNPp9ixrXnC5UD9lmfU1g3TfOuHzb0RFUzC3tXQfjQf6knAm7q8GUJ1k2WAfbNPjPxMLyRYiHV1AkZ/PQxmJkyEmIVwxIcIzgdPj7W2eBAiMq", 625846902)
                  )
                  .append(System.lineSeparator());
               this.profLog
                  .append(S.d("8kWjSNKhOWn4RPsqc9HqKqdMReQ8zcjEC/57o86rQnp5A5gUriL9C/y2/Bbom/VAj7lYlFDv/aXq93Crcj4=", -208409613))
                  .append(System.lineSeparator());
               ArrayList var37 = new ArrayList<>(EventBus.BY_HANDLER.entrySet());
               Collections.sort(var37, new Comparator<Entry<String, long[]>>() {
                  public int compare(Entry<String, long[]> var1, Entry<String, long[]> var2) {
                     return Long.compare(((long[])var2.getValue())[1], ((long[])var1.getValue())[1]);
                  }
               });
               int var43 = 0;

               for (Entry var53 : var37) {
                  if (var43++ >= 20) {
                     break;
                  }

                  long[] var56 = (long[])var53.getValue();
                  this.profLog
                     .append(
                        String.format(
                           S.d("KcYb3hVbQh5yFE/miT4vPlBJ3ukv9p3JywC2SAyOXBMn1w==", -1225737537),
                           var53.getKey(),
                           var56[2],
                           var56[0] / 1000000.0,
                           var56[1] / 1048576.0
                        )
                     );
               }

               try {
                  Files.write(
                     new File(var1.v, S.d("nWoQTQpkvOxBytZBIyZoJw==", -1321079962)).toPath(),
                     this.profLog.toString().getBytes(S.d("n/SjV3d0qMS+vw==", -231709706))
                  );
               } catch (IOException var24) {
               }

               var1.m();
            }
         }
      }
   }

   private void profCrowd(ave var1, boolean var2) {
      bew var3 = var1.h;
      var3.e(S.d("7kFVJOPE7Ga/qKgQnZzAwikUGt7w8w==", -1759890757));
      var3.e(S.d("VCCzvnbtjVZFI1G7z5Ij+Dsbs1q6nY0wqVLoB99unxZblju7X09No73tSNyqKg==", 3102179));
      var3.bi.c = 0;
      bex var4 = null;

      try {
         Field var5 = bcy.class.getDeclaredField(S.d("fgwXmTn42xLwOUea0oNR/x5osfTum/zaAEs=", 18229183));
         var5.setAccessible(true);
         Map var6 = (Map)var5.get(var1.u());

         for (int var7 = 0; var7 < 16; var7++) {
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("XoWCp/eaDVrBRQ==", 1006807528) + var7);
            var6.put(var8.getId(), new bdc(var8));
            bex var9 = new bex(var1.f, var8);
            double var10 = var7 * Math.PI * 2.0 / 16.0;
            double var12 = 4.0 + var7 % 4 * 2.0;
            var9.a(var3.s + Math.cos(var10) * var12, var3.t, var3.u + Math.sin(var10) * var12, var7 * 22.5F, 0.0F);
            var9.c(0, new zx(zy.u));
            var9.c(1, new zx(zy.ab));
            var9.c(3, new zx(zy.Z));
            var9.c(4, new zx(zy.ac));
            var9.i(4.0F + var7);
            var1.f.a(-5000 - var7, var9);
            if (var4 == null) {
               var4 = var9;
               this.profTarget = var9;
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }

      zw[] var15 = new zw[]{zy.i, zy.bO, zy.k, zy.j, zy.y};

      for (int var16 = 0; var16 < 30; var16++) {
         uz var18 = new uz(
            var1.f, var3.s + var16 % 6 * 1.3 - 3.0, var3.t + 0.1, var3.u + var16 / 6 * 1.3 + 2.0, new zx(var15[var16 % var15.length], 1 + var16 % 5)
         );
         var18.r();
         var1.f.a(-5100 - var16, var18);
      }

      if (var2) {
         for (Mod var19 : Mods.all()) {
            String var20 = var19.name;
            if (S.d("wLf7QgwK", 728239715).equals(var20)
               || S.d("uwJApbiQgI8pyg==", 1074281843).equals(var20)
               || S.d("LXcGR0c2WHsr72ei7A6nhQ==", -921168846).equals(var20)
               || S.d("7f9yrDS5XH0c0a4Comqtx9zv", 1829139490).equals(var20)
               || S.d("iIdJ7eEgqgbYesZStq+rZAAQrgw=", 178043655).equals(var20)) {
               var19.enabledProp().set(true);
            }
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
         setOpt(S.d("MnOMPV9SDCc0yLkab+WlKJOu", 617868932), S.d("GBbzEiSnruVn/3qcWFReW+tf", -794435720), true);
         Snowy.instance.getNickHider().enabledProp().set(true);
         if (var4 != null) {
            Mods.onSend(new in(var4, a.b));
         }
      }
   }

   private static boolean skipped(String var0, String[] var1) {
      String var2 = var0.toLowerCase(Locale.ROOT);

      for (String var6 : var1) {
         if (var2.contains(var6)) {
            return true;
         }
      }

      return false;
   }

   private void clutchTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 == 20) {
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         this.clutchX = ns.c(var2.s);
         this.clutchZ = ns.c(var2.u);
         var2.e(S.d("6MOqDOgOkS867hPBVER3mOseQrMcgA==", 1546739164));
         var2.e(S.d("5rG8/Bqz72FPBD93efaIvMd5", 756953475));
         var2.e(S.d("giVfV9ZmX69Da8ngpmVcbsdX0L5hkYR1LwLYxtMVF1U=", 87214686));
         var2.e(
            String.format(
               S.d("dShrcFfRWfRi4mZfMV/B3lcoT8FugU/gY0EgydA9AeQbbfcJRPrPgQwc/+7ESSHzCvn2xysR", -346506629),
               this.clutchX - 8,
               this.clutchZ - 8,
               this.clutchX + 8,
               this.clutchZ + 8
            )
         );
         var2.e(
            String.format(
               S.d("csm9iSZwfcLmK2AYOTFmzVZQpScjII2ANpNeoPaqRCkhAZJm7jIXdX+LTjGBv5D0UXoRlfnUXAgiag==", -1177046872),
               this.clutchX,
               this.clutchZ - 5,
               this.clutchX,
               this.clutchZ + 5
            )
         );
      }

      boolean var4 = S.d("Kc3Rg7Cc6wIarZr/ijfmJw==", -885782183)
         .equals(System.getProperty(S.d("6tLSyc/n4b6NU3FYvkB1s6RxL/6lVoZ2t3ymUzicykeAmg==", -870179691)));
      boolean var5 = var4 || S.d("imzQWdv3NHA=", 1407084241).equals(System.getProperty(S.d("ac0Y8FYgafo+ga3DE53BUg3zEuUwVFaBzSqONtBV4j3vkQ==", 235448991)));
      if (var4 && var3 >= 60 && var3 < 100) {
         avb.a(var1.t.ac.i(), true);
      } else if (var4 && var3 == 100) {
         avb.a(var1.t.ac.i(), false);
      }

      if (var3 == 40) {
         var2.e(
            String.format(
               S.d("BBOzB28Swg2LyWqb4K1ROScngZAcWsjsfHwZ6aDksu+F1C0Q1lhWJFFQz/U=", 1632900312),
               this.clutchX,
               this.clutchZ,
               var5 ? S.d("lULJe2MCliwe7w==", -887951782) : S.d("3149fyWMYLl3KFzl", 1258203526)
            )
         );
         var2.bA.b = false;
         var2.e(S.d("C+k0LsaKy4a3CgewEqYGvCnx95UDjclqdY3jywstUDg=", 397177820));
      }

      if (var5) {
         if (var3 == 60) {
            var1.a(null);
            avb.a(var1.t.aa.i(), true);
         }

         if (var3 == 100) {
            avb.a(var1.t.aa.i(), false);
         }
      }

      boolean var6 = S.d("REM1bUKr", -111535239).equals(System.getProperty(S.d("+jlNVVFIFHCYkCZJ/B40nkQ5qec+Nn8agcscZlaSeIb0eg==", -2075510002)));
      String var7 = System.getProperty(S.d("RJaf+isvQTrxJLvckF1kydGfUMiBADFG2Mw=", -2109823458));
      if (var7 != null && var3 == 58) {
         double var8 = Double.parseDouble(var7.split(S.d("s3g=", 1468495662))[0]);
         var2.b(var8 < 0.0 ? this.clutchX - 0.29 : this.clutchX + 1.29, var2.t, var2.u);
      }

      if (var7 != null && var3 == 60) {
         String[] var15 = var7.split(S.d("lR0=", 982931083));
         var1.a(null);
         var2.v = Double.parseDouble(var15[0]);
         var2.w = Double.parseDouble(var15[1]);
         var2.x = 0.0;
         if (System.getProperty(S.d("iR9i7xNuakkRTn7M1PBCK9dW6SpO7GyYyngb/n77pGfc9OCBuHQ=", -1539876329)) == null) {
            var2.au = var2.av = 10;
         }

         this.clutchLog.append(S.d("R1oytisg1FlRsrajah5leuDdsys=", 1345349081)).append(var7).append(System.lineSeparator());
      }

      if (var7 != null) {
         var6 = false;
      }

      if (var3 >= 40 && var3 <= 60) {
         var2.bA.b = false;
      }

      if (var3 == 60 && var7 == null && !var5) {
         var1.a(null);
         avb.a(var1.t.Y.i(), true);
         if (var6) {
            var2.d(true);
         }
      }

      if (var7 == null && !var5 && var3 == (var6 ? 62 : 60)) {
         avb.a(var1.t.ac.i(), true);
      }

      if (var3 == (var6 ? 66 : 64)) {
         avb.a(var1.t.ac.i(), false);
      }

      if (var6 && var3 >= 60 && var3 < 80) {
         var2.d(true);
      }

      if (var3 == (var6 ? 80 : 68)) {
         avb.a(var1.t.Y.i(), false);
      }

      if (var3 >= 58 && var3 <= 110) {
         c var16 = Snowy.instance.getClutchAssist();

         String var9;
         try {
            Method var10 = var16.getClass().getDeclaredMethod(S.d("Ttw95QlaTyvbh+ShFLE6SA==", 1951273480), ave.class);
            var10.setAccessible(true);
            var9 = S.d("TZF9+ZvOX3GeIw==", -2093706221)
               + !Claims.blocked(var16, Claims.Resource.LOOK)
               + S.d("eT2VwHr6wh/7eSSD", 1575399927)
               + !Claims.blocked(var16, Claims.Resource.SLOT)
               + S.d("I0MfHkc8kbZ5+XBHKXh7mKv4zy8=", -2002972872)
               + var10.invoke(var16, var1)
               + S.d("mYQT0SQZkgS6qKzL6yaRwePL0HDVKQ==", -668020804)
               + field(var16, S.d("Uiwc1e/ULLhnDBl5FkNJz8Ri", -650632211));
         } catch (Exception var14) {
            var9 = var14.toString();
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "TOhEIujgkMrUap0sNsA5mxfE2ryKHo1uJPBKq5lS9KbcM0W2jUrN+cGMFeNa6r4C0grS9mF+/FLu2tCcfBbS6bXynADP3vgd1q3k0DI3FtvZ6IgPwc1c8eA/VmB5hkGe8VTtF4nWehoYNaNFmK7qNKvyTqDZrmZUokk4sVeBUTZ5pafy",
                     847513754
                  ),
                  var3,
                  var2.s,
                  var2.t,
                  var2.u,
                  var2.w,
                  var2.C,
                  var2.bA() == null ? S.d("hgA=", 1755091392) : var2.bA().q(),
                  c.placedThisTick(),
                  var9
               )
            );
      }

      if (var3 == 110) {
         StringBuilder var17 = new StringBuilder();

         for (int var18 = this.clutchX - 3; var18 <= this.clutchX + 3; var18++) {
            for (int var19 = 30; var19 <= 42; var19++) {
               for (int var11 = this.clutchZ - 6; var11 <= this.clutchZ + 6; var11++) {
                  afh var12 = var1.f.p(new cj(var18, var19, var11)).c();
                  if (var12 == afi.L) {
                     var17.append(var18).append(',').append(var19).append(',').append(var11).append(' ');
                  }
               }
            }
         }

         this.clutchLog
            .append(S.d("3G4Ar1D08Zw54dzwdWxyZGQFXkfUVcxTj0W22rg4n3I=", -873946136))
            .append(var17)
            .append(S.d("koppXw==", -429460682).replace(S.d("IRqosg==", 1732314350), System.lineSeparator()));
         this.clutchLog
            .append(
               String.format(
                  S.d("kscfszPvOo3kg/NUcpdwpDsQ0xkF52b8oJyb+MzWWpc9Duc/KwPNze7eghq8/KMzcFpz8viV18ayhIeGLamcqIXXHyNqwKoMbWb3P8vq", -1365915139), var2.t
               )
            );
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "WSv10auL6ZO6riSsdsQYvcJLj7XLkz9C16EY3tHhc87NqGMXz5KAzogU+dRY9qucIAO3LAIPj5gd1EmolkyZScS6YE5bzecNUwja9FXEesskNTpZpCL5Uyu2+OynycKLFzZUoPignbKeX+3NyskHb053nxMz0SJZoQsP5eakPwauQe0h/wZhjTsHC3ELJ/c801piSdv8B/P12vMJRrxEUgCQjVk1eZ0G3kIzWVWEtAM=",
                     2061883440
                  ),
                  s.placements(),
                  s.turnedAfterPlacement(),
                  s.serverMisses(),
                  s.sameLookAgain(),
                  s.restored()
               )
            );
         avj.a(var1.v, S.d("YKZdCY9/V8cR60YPM4q2HLkcl/BdfuCdxF4jK1Rvdu4=", 591428077), var1.d, var1.e, var1.b());

         try {
            Files.write(
               new File(var1.v, S.d("+PR+rrHe9sQPxJjL+HK2ZZO3pGQ=", 1965667769)).toPath(),
               this.clutchLog.toString().getBytes(S.d("VVxcq/PxOFi+Sg==", 1280205257))
            );
         } catch (IOException var13) {
         }

         if (System.getProperty(S.d("JLbJknLeahG8COeojpOIPKReuLtYGVDZRgyOgf/MarI=", -1104436947)) == null) {
            var1.m();
         }
      }
   }

   private void nukerTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = ns.c(var2.s);
         this.clutchZ = ns.c(var2.u);
         int var4 = ns.c(var2.t);
         this.nukerY = var4;
         var2.e(S.d("xaRJk6RVk+9UT12AL9yNOA6pgf3TIQ==", 1740857047));
         var2.e(S.d("DpEXS7bd8aOFBABSalrh3LIs", 213528998));
         var2.e(S.d("TkyaGJpyxyuWW9/T+GMn6Iq+UbPa9NjyIXAzGijyJmgH5JIgxhrNSdykUysIgCoVvn89sA==", 1172435149));
         var2.e(S.d("uPDOWe9jr26YBQpJ8KQ+1k9UNMIotHxT6WriiWO9Ie7PVw==", -2072408412));
         var2.e(
            String.format(
               S.d("3dIrLvm2Fyh9t/agpSn/GAzI8GOEelrG7iscULP8w4ABTJbO+220u2njzJekLar2NOImFFsWmiI=", 126809508),
               this.clutchX + 2,
               var4,
               this.clutchZ - 1,
               this.clutchX + 4,
               var4 + 1,
               this.clutchZ + 2
            )
         );
         var2.e(String.format(S.d("lGaURRvs+nicxaJGG2RFlFXW7CQKsIO7UJ0W5ZAnJkm6aZgEIW1VcNBwQujnKqhA", -1465539424), this.clutchX + 3, var4, this.clutchZ));
         var2.e(String.format(S.d("RVnib77lIxGS1lQsPvzIF6k4lzuXiqBfL2i0DG5blCxni/UUUVLw83cz3QHUM/fu", 669786440), this.clutchX + 3, var4, this.clutchZ + 1));
      }

      if (var3 == 40) {
         Snowy.instance.getBedNuker().enabledProp().set(true);
      }

      if (var3 >= 38 && var3 <= 160 && var3 % 2 == 0) {
         int var12 = this.nukerY;
         cj var5 = new cj(this.clutchX + 3, var12, this.clutchZ);
         int var6 = 0;

         for (int var7 = this.clutchX + 2; var7 <= this.clutchX + 4; var7++) {
            for (int var8 = var12; var8 <= var12 + 1; var8++) {
               for (int var9 = this.clutchZ - 1; var9 <= this.clutchZ + 2; var9++) {
                  if (var1.f.p(new cj(var7, var8, var9)).c() == afi.L) {
                     var6++;
                  }
               }
            }
         }

         String var13 = S.d("iTE=", -604812550);

         try {
            lf var15 = var1.G().ap().a(var2.aK());
            var13 = var15.bA() == null ? S.d("oEY=", -2011432113) : var15.bA().q();
         } catch (Exception var11) {
            var13 = S.d("nnl6PzLn70U=", -2123342238) + var11;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "qviMJJk8EHDSsp15nvk2xgfsxvfc2xhA4ktl3ZBoDefZjIyHqpAfJxwAsWC6OPPK2fDXUNu13cXcY5+3Wm+Cc2xCVD6E+zjnElkGV6gm2HVuabDgWYGkSi6kzlvhZvnOU/8pv36gS9LWTd39fgxs+VITHFNpAPCCNUJVid2cRM6cVptZSu80fw==",
                     -240526065
                  ),
                  var3,
                  var12,
                  var2.s,
                  var2.t,
                  var2.u,
                  var1.f.p(var5).c().f(),
                  var6,
                  var2.bA() == null ? S.d("xhA=", 1751277031) : var2.bA().q(),
                  var13
               )
            );
      }

      if (var3 == 200) {
         try {
            Files.write(
               new File(var1.v, S.d("4LDiRWf3RiZBEk4LQ4AJatYg", -1516620598)).toPath(), this.clutchLog.toString().getBytes(S.d("r0G8G4cY1lfDuw==", 864269902))
            );
         } catch (IOException var10) {
         }

         var1.m();
      }
   }

   private void bedplatesTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = ns.c(var2.s) + 7;
         var5 = this.clutchZ = ns.c(var2.u);
         var6 = this.nukerY = 60;
         var2.e(S.d("sOtXCeWUheJ8XFcUlAZI4A3VTECs2A==", -1986935084));
         var2.e(
            String.format(
               S.d("XwrH9a9/fm80bIhyZiB7P64B+/1O2OutZNU0lkwZNxBD4H2Y+TCJY6ek6VwmNcaT4qM1W+hM", -943397270),
               var4 - 6,
               var6,
               var5 - 4,
               var4 + 4,
               var6 + 5,
               var5 + 4
            )
         );
         var2.e(
            String.format(
               S.d("AmMnDJriSCRxQU+UZ/ulwVkh/+/tQKcISyFhAgKcqZINXysS/XA61faoAzubnXyVhok5qUQUZXOsKA==", 1672926169),
               var4 - 6,
               var6 - 1,
               var5 - 4,
               var4 + 4,
               var6 - 1,
               var5 + 4
            )
         );
         var2.e(String.format(S.d("fwtjD0kFjbzNLdwe/z4j79dE0NkuJ2+e7UGYswTQHGTDZl8J4IFutXREUgCcifmB", -595863426), var4, var6, var5));
         var2.e(String.format(S.d("bj6AiW3ku9vVN6/FaA2FHRwY3vCWJFW9TAHMJL7bBKM9JzFrQ0O5kNnDmQVvrbFv", -2077981782), var4, var6, var5 + 1));
         var2.e(String.format(S.d("9Lw3wR0zdnCzLEnyZDpJj4KrDrZFbaTRWtox++mwzpTybYRbVikV7LXclBTd+H3NQHQNyA==", -1732673540), var4, var6 + 1, var5));
         var2.e(String.format(S.d("7Wpe/rKJCrRBa0e9LbHbBcZcbZseexw8IYf/rs+v8hQqNUPaige9ejCvbkrZP/y1VXC0nA==", 493471293), var4, var6 + 1, var5 + 1));
         var2.e(String.format(S.d("e4s8oZRCSQQ5i1368gnDiYzpE718B5kTkRWcBhV1ROBFAkCa2xRw1S1CMxESDmwsWjL69myNFvE=", 2010959897), var4 - 1, var6, var5, 0));
         var2.e(String.format(S.d("ncMhqkC3iuXtgUUPzdclRmhJsywU0wmLp7ydLpQ+yb13Z6pkUWnqvXnFs70V3qiPsl/4YJVGzLk=", -1581672248), var4 + 1, var6, var5, 0));
         var2.e(String.format(S.d("HCaa8z8R5jHgF61uQFse1HdRv8gYM6Uf3CRU2p3Kfn2b+XSVHcyrVOxMt0fYGbplGjPgFKNx3vg=", -2102933752), var4 - 1, var6, var5 + 1));
         var2.e(String.format(S.d("WOumt8LY+cbg3KimlofSxNqqH/7EaRfAvQzZ479ukCppbGsij60wX0+vibCuRgXZlbsCo/puv8E=", 405164821), var4 - 2, var6, var5, 0));
         var2.e(String.format(S.d("boUa1il0+L/PF3q9at5SlZvO0n3PNYP1d623MVic5QVURccv6iod6vguSd62t8TAh4ovy1IA", 140337895), var4 + 1, var6, var5 + 1));
         var2.e(String.format(S.d("x80nEfPb7RiOkZOrSlZey5R18zFEPFeE2B+UrYS/bOwNATluFmq3I2GtGhH1ygdVewFrZA==", 1763041676), var4 - 5, var6, var5));
      }

      if (var3 == 44) {
         t var7 = Snowy.instance.getBedESP();
         var7.enabledProp().set(true);
         var7.gapsProp().set(true);
         var7.bedOutlineProp().set(true);
         var7.bedFillProp().set(true);
         var7.obsidianProp().set(true);
         var7.panelProp().set(true);
         var7.allLayersProp().set(true);
      }

      if (var3 == 80) {
         avj.a(var1.v, S.d("mTR8TV7rVK+mfctsWInerFoIvfKwdPPoDO4UW2+5nkE7xAPosUU=", 2038968473), var1.d, var1.e, var1.b());
         var1.m();
      }
   }

   private void visualsTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      var1.t.z = false;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = ns.c(var2.s);
         var5 = this.clutchZ = ns.c(var2.u);
         var6 = this.nukerY = 60;
         var2.e(S.d("Mni77BEOo7fvJEoluPnjXWPm4tVv3A==", -575821183));
         var2.e(S.d("Gb+zhya2LhIFpc9m1r22fJPd", -1496608218));
         var2.e(S.d("Jhy+aH4i14MNCRSAlubDIUrPiKie9Pum9pzFbOh9NcqP24mJeNLTWwhe6vCyDA==", 1709498819));
         var2.e(S.d("rT6RMKvkNJAv/WcJpl6lT4OTyFBn6O06ygbMujW19psMF3MRkVU=", 639969621));
         var2.e(S.d("4wv1g51405xnKB08GW80I3QAyNraaVy8mavMfbgji6+XxI23tg7Bs0zkAos=", 1116228488));
         var2.e(
            String.format(
               S.d("uY4/hsoUAERqjBQ6O2i7BwZmuSaVuA07OGzjycKMBVKgjhU0fbkAAnvsq25WzFEhEVlG7YZC", -76032867),
               var4 - 3,
               var6,
               var5 - 6,
               var4 + 12,
               var6 + 5,
               var5 + 6
            )
         );
         var2.e(
            String.format(
               S.d("Kumog0xPFdJzCxyXjot7MYMZlmjhJ03qaB7q8o9lWQPjUguBzgGUczVNNtVJBNB8GT11PS6WXKkj4g==", 335444007),
               var4 - 3,
               var6 - 1,
               var5 - 6,
               var4 + 12,
               var6 - 1,
               var5 + 6
            )
         );
         var2.e(
            String.format(
               S.d("ULAJPKjm7424cEG9Jzwm1pLDCITEhpiYiIVAXiXHw3EgsJvhMw7Nf3fazqiwgMjHUkKfE4hIFJpfXg==", -1160073303),
               var4 + 6,
               var6,
               var5 + 1,
               var4 + 6,
               var6 + 2,
               var5 + 4
            )
         );
         var2.e(String.format(S.d("fLwuQ1kfZgOMFJQYV/3TdF9UAwG49LBvE4WTt9bMwiyDO0dK+7kCKB93dP2wLAcm8a4=", 1612014651), var4, var6, var5));
      }

      if (var3 == 40) {
         for (Mod var8 : Mods.all()) {
            String var9 = var8.name;
            if (S.d("YyDJJ46c", 1615945202).equals(var9)
               || S.d("N5b5ljbn9fLdPA==", 1727444264).equals(var9)
               || S.d("lIU5vhwC5w9FLatE8P4jlg==", -612836027).equals(var9)
               || S.d("vJq/yI5W0XrA4dpXu2VFJnTE", 644714522).equals(var9)
               || S.d("OTOOy3BoiyXFzsh0ZPNzM1hG8wk=", -240187592).equals(var9)
               || S.d("26aYsyj0bduu3mRFiomaiA==", 822991343).equals(var9)) {
               var8.enabledProp().set(true);
            }
         }

         var2.bi.c = 0;
         GameProfile[] var17 = new GameProfile[]{
            new GameProfile(UUID.randomUUID(), S.d("jpsR0Vk5rW7aWr1pYg5rFEEYGR/LgdeX1wg/FahRmdk=", -1606347829)),
            new GameProfile(UUID.randomUUID(), S.d("wZ6ZJF8IyhxlR16Z", 1716033717))
         };
         double[][] var19 = new double[][]{{var4 + 4.5, var5 + 0.5}, {var4 + 8.5, var5 + 2.5}};

         try {
            Field var21 = bcy.class.getDeclaredField(S.d("TecijEeL1Np39+Rdl+KCa5FRuqMnj9LZNb0=", -10113844));
            var21.setAccessible(true);
            Map var10 = (Map)var21.get(var1.u());

            for (int var11 = 0; var11 < var17.length; var11++) {
               var10.put(var17[var11].getId(), new bdc(var17[var11]));
               bex var12 = new bex(var1.f, var17[var11]);
               var12.a(var19[var11][0], var6, var19[var11][1], 90.0F, 0.0F);
               var12.aK = 90.0F;
               zx var13 = new zx(zy.u);
               var13.a(aci.l, 1);
               zx var14 = new zx(zy.Z);
               var14.a(aci.c, 1);
               var12.c(0, var13);
               var12.c(3, var14);
               var12.i(var11 == 0 ? 13.0F : 20.0F);
               if (var11 == 1) {
                  var12.m(6.0F);
               }

               var1.f.a(-4000 - var11, var12);
               if (var11 == 0) {
                  Mods.onSend(new in(var12, a.b));
               }
            }
         } catch (Exception var16) {
            var16.printStackTrace();
         }

         zw[] var22 = new zw[]{zy.j, zy.bO, zy.k, zy.i, zy.ao, zy.bL, zy.bu, zw.a(afi.e)};

         for (int var23 = 0; var23 < var22.length; var23++) {
            double var24 = var23 < 4 ? 3.5 + var23 * 0.04 : 5.5;
            double var25 = var23 < 4 ? -1.5 + var23 * 0.04 : -2.0 - (var23 - 4) * 0.9;
            uz var15 = new uz(var1.f, var4 + var24, var6 + 0.1, var5 + var25, new zx(var22[var23], 2));
            var15.v = var15.w = var15.x = 0.0;
            var1.f.a(-4100 - var23, var15);
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
      }

      if (var3 == 45) {
         setOpt(S.d("NX7XuP5P", -1183661153), S.d("jSHoTkvYn0w=", 389857474), S.d("nahuuw==", 334240918));
         setOpt(S.d("Xug+bH7p", -2004478624), S.d("OvSPo6kT+Ef0USGhvVSqerfzbjA=", 1747601117), S.d("/RAmhA/b0E/42Q==", 665316560));
         setOpt(S.d("Vw9or8pdmXNj/kN2Y/6N2ahF", -199016354), S.d("rRSOW8evaJqecPy+Ttq4lPPB5aKZMqwrwYtEyA==", -282479016), true);
         setOpt(S.d("DEdwKghIa/vu3g==", 571621266), S.d("63aFO1z6Qpt+1OYBnbk=", 1641000), 45);
         setOpt(S.d("KiTqkkPTPUjiuwiP/dzLskKXHT8=", 832425517), S.d("ja5YgBMqqdpbkw==", -1336481452), S.d("GIUEhCObEMxJ82vcROc=", 1503615215));
         setOpt(S.d("G/sORE8cZJ8fyKFifEaj8Q==", -1800227264), S.d("kchBYdi+kOW1oW5+0zTfj6sk9CizjjEHtUHcRg==", 1981245255), true);
         setOpt(S.d("Sd99CLzMROrK9Je42NPIvA==", 1266312973), S.d("DwlVHuUK36I6DdeCYY/vtRFqT0M1b3/yhEY=", -715075151), true);
         setOpt(S.d("v7VE5fR1Z14oLmQKW2CA8Q==", 1849909959), S.d("fRPWbPiNDoT1NhDpeFUOrvYn", -443700237), true);
         setOpt(S.d("RZSqIvYIFsD3j7t0kz43vw==", 1585257316), S.d("Vb3Ojk8JS78Fv5kh", 474333349), true);
         setOpt(
            S.d("qO4sBlzPWaEx9sk0Kb24O7Zv", -1593697834),
            S.d("nGgpcHYIsIwKkPv1AdUM0SjSe1VOa+Qa+JjPeNeuasI=", -1126793818),
            S.d("EYJWHogw6lqODrYP697LlKIj", 1549444792)
         );
      }

      if (var3 == 90) {
         avj.a(var1.v, S.d("dKwHKrS97Pl5MpGzYRSDvhiX/rXklEWElXLkXNl6IeoLAw==", 2102631790), var1.d, var1.e, var1.b());
         setOpt(S.d("1nnBaUI+", 550949221), S.d("FTOgXS7c2w4=", -1235894431), S.d("E4ZTZ+mKOao=", -846323593));
         setOpt(S.d("2zLgIpNK", -315223674), S.d("GjpUSlzyF9i8a7YepHlThi4Ir6o=", 1963983360), S.d("Cm16rZwrA+4=", -1180420009));
         setOpt(S.d("8mzgYkR25OoLAXqL6j5yia2l", 821030647), S.d("PQeXQzNu5MBjHltlQvuGuxPwBEz3dzmv0S286Q==", -468953726), false);
         setOpt(S.d("pluoO2/3", -1655802695), S.d("L/lgw4gFq7Y=", -1544586031), false);
         setOpt(S.d("P94ifxKZn+YZoA==", -503789434), S.d("nh4f3azozfFFO5vQJBw=", -245850471), 0);
         setOpt(
            S.d("IJXnS7tx7RxU7pyRVBqpyTnk", -1735689120), S.d("t5zpqizZ1rVB/YboRgO93xRQiLb6E8NGu1YB6ynl6ok=", 821363030), S.d("qx6gfuRd+yTOTg==", -1140117057)
         );
         setOpt(S.d("hndglqDcNYYCxzXVtYhgnjCF", -1757781914), S.d("+o5Woj90GtN2kRmegQrYhY1k", -1397944847), S.d("nKhlk3n1gDcMkq0nidA=", -1510425594));
         setOpt(S.d("TNAqdKeVSMbNFDB5XIv4MSBN", -89780961), S.d("B0hPgE4A/1s=", -513513748), S.d("dd5FYSPnN1tZ8DEWHgo=", 1012821069));
         setOpt(S.d("cn2eJwN5c0J/Qzh4NEukofkNyeg=", -348522426), S.d("8x1DLRDdiZZ2IA==", 1501040599), S.d("/tTiUWQip9HY7kku", 332139739));
         setOpt(S.d("0CwuCiGhwg+7kheI8k3OVgC3l3Y=", -1860478163), S.d("naApCtkCgW9RR325K10lOyLDBHy9s9EmXN4TFP2zPUOtOPDV", 862929057), 40);
         setOpt(S.d("uOL1sGlQmWjSXQhfVn8N5g==", 242560995), S.d("1psFV7myFRI=", 958337553), false);

         for (Mod var20 : Mods.all()) {
            if (S.d("CERl8IQS6a5F7svs3sVe5w==", -1681453741).equals(var20.name)) {
               var20.enabledProp().set(false);
            }
         }

         var2.bi.c = 0;
      }

      if (var3 == 110) {
         avj.a(var1.v, S.d("kZPihjTV7dyuylkWqYJn+aPwbKjn1CC1Gahl1ozNzspGa5En", 1174176493), var1.d, var1.e, var1.b());
         setOpt(S.d("Ieg4YVF3Ql0L266xErTYp/MP4BI=", -1869848741), S.d("SzsIiPQibEExJA==", -1914579357), S.d("0P28wZf5HpTuRtOS", -569949695));
         setOpt(S.d("IU4sNZapeO7NnHDDYLIIJTrjReQ=", 1982124716), S.d("GFrzf2O/FD2Obn1hCmGxJHVORcxdyQ8UJmIGX5HWD+DWIEHE", 2024614152), 100);
         setOpt(S.d("Atz3cqghhiHHbw==", 183499932), S.d("mMguWySbWDs=", -1255193170), S.d("XIDl20xyDTYTBoN6COpFIg==", 1772842421));
         setOpt(S.d("aS+jQPb/", 1035076153), S.d("7lSialblBYc=", 892713413), S.d("hW4Hi3Lm", 1410189815));
         setOpt(S.d("iMlRQniT", 309192468), S.d("9/5tuXwAf5uOv3yqWJuWV6bpz+I=", 1069376983), S.d("3FE+AKwM7nQyCA==", -384281434));
         setOpt(S.d("iG0JlENl", 1185663187), S.d("mtnsG1emy6I=", -759456723), true);
         var1.h.y = -60.0F;
         var2.bi.c = 2;
      }

      if (var3 == 130) {
         avj.a(var1.v, S.d("dL+ceQrK1YcQ+Y7ZCaiguXUz/fpcuk7seSPWakcn2jV6cxPH", 166005943), var1.d, var1.e, var1.b());
         var1.m();
      }
   }

   private void shot(ave var1, String var2) {
      avj.a(var1.v, var2, var1.d, var1.e, var1.b());
   }

   private void batch2Test(ave var1) {
      Snowy var2 = Snowy.instance;
      bew var3 = var1.h;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.t.z = false;
            var4 = this.clutchX = ns.c(var3.s);
            var5 = this.clutchZ = ns.c(var3.u);
            var6 = this.nukerY = 60;
            var3.e(S.d("LV95o/uRp5UYM3tnswcW3Mjy2PEsuA==", -362243699));
            var3.e(S.d("MzUXRq/TcIolEXz7EwUOSzBx", 1094313739));
            var3.e(S.d("bLT4810Rw21QQ1+ZvWWhG6ZhbrwOhnMUwtduxXVWG4vUm4sulJP1njNWBPs=", 969725991));
            var3.e(
               String.format(
                  S.d("xc6G4Cfr72HDeGVmnx3icRC/Xwxzng8Rmj408G4gDZwGN/mom/7mrTN616CebhbJAMYS4p/W", -219687121),
                  var4 - 3,
                  var6,
                  var5 - 3,
                  var4 + 6,
                  var6 + 30,
                  var5 + 3
               )
            );
            var3.e(
               String.format(
                  S.d("77/wYkaghppOcBVsAgve3PQ47s3RuAO1+1g0vwu2hwtPaJgHlxUlo5FmZiEsmHHBKFsGHbD6+nblfw==", 1847739981),
                  var4 - 3,
                  var6 - 1,
                  var5 - 3,
                  var4 + 6,
                  var6 - 1,
                  var5 + 3
               )
            );
            var3.e(
               String.format(
                  S.d("dt6swKnjhrDCKFuzn0hZTaMpwgUf9l1dyxKBBYl0D0Yo+vEfVNodgAv5sF7H3ckkivHEZmC+AJE5su9+WD6hbCm0", -850589208), var4 + 3, var6 + 1, var5
               )
            );
            var3.e(String.format(S.d("5oX/Y+wVGJjIBft+EQR10lj6m54TAmPBgKPBOfqkyBplqAxqafsB9NJaonglAAGZYZE=", 1325287814), var4, var6, var5));
         }

         if (this.ticks == 28) {
            var3.bi.c = 0;
            GameProfile var7 = new GameProfile(UUID.randomUUID(), S.d("XxCqfdcsEEqWu2gS33A=", 1012939755));
            Field var8 = bcy.class.getDeclaredField(S.d("7nmUw4241tk5bsXrWs1LMhVSLL0rZx4GlOI=", -1243106679));
            var8.setAccessible(true);
            Map var9 = (Map)var8.get(var1.u());
            var9.put(var7.getId(), new bdc(var7));
            bex var10 = new bex(var1.f, var7);
            var10.a(var4 + 1.9, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f.a(-4300, var10);
            var2.getGhostHand().enabledProp().set(true);
            var2.getAutoBlock().holdingLeftProp().set(false);
            var2.getAutoBlock().modeProp().set(S.d("96xPTlk2vvYkMUdOQzoip6Ef", -1386081235));
            var2.getAutoBlock().forceAnimationProp().set(true);
         }

         if (this.ticks == 36) {
            var3.y = var3.A = -90.0F;
            var3.z = var3.B = 0.0F;
         }

         if (this.ticks == 40) {
            this.b2Log
               .append(S.d("MS8iAGvzxzUNf+2l+JiPt7TL8JaLnOGR", 362524186))
               .append(var1.s == null ? S.d("iBHeTBE8OOo=", 1957580800) : var1.s.a)
               .append(
                  S.d(
                     "1MBM5Ybz92eTHxWoo25ZORH9wooUBaFRbMGlfSaCcReew+ciLIeXgAAYjDCvSm4Pd0ANbonVnbEHbRFyKuDkTqvl9MtkUJPc2Jj4oYLgTLF2Yfnd/W+tRjLCzwA=", -833013710
                  )
               )
               .append('\n');
            if (var1.s != null && var1.s.a() != null) {
               this.b2Log
                  .append(S.d("P73VMMS5CFOZZOWNFrBJqA==", 1101790791))
                  .append(var1.s.a())
                  .append(S.d("0dzAGfgVLs7xFnXECBJaCSaTrhw=", 172939543))
                  .append(new cj(var4 + 3, var6 + 1, var5))
                  .append('\n');
            }

            this.b2Log.append(S.d("PsavTtqACeE3iIkKGbaraPbekLE/+kSTdPV2cMsufqt4ZA==", 2146548801)).append(var3.bS()).append('\n');
            this.shot(var1, S.d("FJyBKUzAa9s9zNBuEn17bMAlEO3/8Lxq1T8HyMvPjYz7lJoU", -178511795));
            var2.getGhostHand().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(true);
            var2.getAutoBlock().enabledProp().set(true);
         }

         if (this.ticks == 48) {
            this.b2Log.append(S.d("dpxhoy99FFuf34mRmKnyE5HkF0OUsME5Y6VW1tm8/+o+yAugTdbjiYEv+EI=", 162446787)).append(var3.bS()).append('\n');
            this.shot(var1, S.d("126HVFIwhR+bpXsGECsNIkdc0k7HlZiLa6QYYUyu1SDlfA==", 1962309509));
         }

         if (this.ticks == 50) {
            var2.getAutoBlock().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(false);
            setOpt(S.d("JL9I71kkP3IhAoWJjndSEpPK", 689779665), S.d("FySFyWCo1vt8KrrmI5ECVMxH7XM7Y9T+9XQ=", -2074273799), true);

            for (Mod var17 : Mods.all()) {
               if (S.d("2N2OK7UTTY3JL+33jRzXgRz5", 1868345343).equals(var17.name)) {
                  var17.enabledProp().set(true);
               }
            }

            var3.a(var4 + 0.5, var6 + 25, var5 + 0.5);
         }

         if (this.ticks == 58) {
            this.b2Log
               .append(S.d("C4U/All81r5LokSGWM69iKX04DB1C0LR3wLlsyH1GE6pfcuQK8/Qxw+Xuiw=", -939903270))
               .append(var3.O)
               .append(S.d("QZUD5HHn", 716324858))
               .append((int)var3.t)
               .append('\n');
            this.shot(var1, S.d("gPdqpvX75E1TJerRemGtfDm3f53bDgSwA+5VMVsCtAhoqw==", 550924720));
         }

         if (this.ticks == 75) {
            Conditions.message(S.d("C3vAJKBMkrY=", 831749156), S.d("bhJd0ZR3JoOuVMVOfyP57I2QxINZKAXkPnA2UAsf5iqudToUKoznFg==", 258486756));
            Profiles var13 = var2.getProfiles();
            var13.delete(S.d("RbRFa0cTtxK88w==", 139294012));
            var13.create(S.d("A4B6UIWpezL8AQ==", -1692223796));

            for (Mod var21 : Mods.all()) {
               if (S.d("ssB+0HFEoWjqgynqHQ3hAOfPOaU=", 271622227).equals(var21.name) || S.d("YKcsieHzUq5rVFx4QUxgeQ==", -259930132).equals(var21.name)) {
                  var21.enabledProp().set(!var21.enabledProp().getBoolean());
               }
            }
         }

         if (this.ticks == 78) {
            Field var14 = ModuleHud.class.getDeclaredField(S.d("2si7TIyVPV3uTtU5dVs=", -199727705));
            var14.setAccessible(true);
            ((List)var14.get(var2.getModuleHud())).clear();
            this.b2Log.append(S.d("W/9krA8ftxb8LTY/", 1026051405)).append(var2.getProfiles().load(S.d("rR6/nAqZNPq9sQ==", 1254432285))).append('\n');
         }

         if (this.ticks == 82) {
            Field var15 = ModuleHud.class.getDeclaredField(S.d("a63jVrIAj9FESdTEQg0=", -1675869672));
            var15.setAccessible(true);

            for (Object var22 : (List)var15.get(var2.getModuleHud())) {
               Field var23 = var22.getClass().getDeclaredField(S.d("m/aafqh7kO8=", 112714860));
               var23.setAccessible(true);
               this.b2Log.append(S.d("OurjJQLlkXKbKxbt", 1341339097)).append(var23.get(var22)).append('\n');
            }

            this.shot(var1, S.d("Q0XR9JtGa5gOYJSbjzwe4Ms2e8ld57ryXRniH7/sHz+07t0UnHU=", 1198717497));
         }

         if (this.ticks == 84) {
            ModernGui.showPage(S.d("qUFh77G6vumSUYPY", -1382290671), S.d("nqPidgazgkWSWSCCUFgXe1gkw7g=", -895324495));
            var1.a(new ModernGui());
            Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
         }

         if (this.ticks == 100) {
            this.shot(var1, S.d("0iPCDYLD+BDdsAY7u+6WKwqPgrAajmQeIdztYi1KxRa6oakdNuBceNII", -1927404029));
            ModernGui.showPage(S.d("Kk63WA7v5hLem50q", 2029421424), S.d("ubCKY/18F/E+YemBXih/37TYZho=", 1939242212));
            var1.a(new ModernGui());
         }

         if (this.ticks == 116) {
            this.shot(var1, S.d("ZgJ3QYYg74tD5v6l5iBCoCE+SuRS7PEMRQ93braG44B6oKQFcKMLWQJX58E=", 506711461));
            ModernGui.showPage(S.d("CHMVHnXOXR9pYiNFuDQ=", -952335665), S.d("8xN+DV+JpS1KAUeSJfgY+w==", -1266117413));
            var1.a(new ModernGui());
         }

         if (this.ticks == 132) {
            this.shot(var1, S.d("cfvZNy5zGVeMOL5I+gwv+uP6bUNX5UxL9N4noja5SVuIHeWphUuBK6yMAPM37Q==", -392951507));
            var1.a(null);
            var2.getProfiles().delete(S.d("z1IQ5tbsDLALpQ==", -1483717163));

            for (Mod var20 : Mods.all()) {
               if (S.d("gps7MaqLFU8N50SqYmc1bNaA", -678756491).equals(var20.name)) {
                  var20.enabledProp().set(false);
               }
            }

            Files.write(
               new File(var1.v, S.d("BdBrxqUe80H70PmncNgGIkwjIUw=", 1768310609)).toPath(), this.b2Log.toString().getBytes(S.d("/V+JRpfL3JPcyQ==", 1882439538))
            );
            var1.m();
         }
      } catch (Exception var11) {
         var11.printStackTrace();
         var1.m();
      }
   }

   private void guiClick(ModernGui var1, float var2, float var3) throws Exception {
      float var4 = (Float)field(var1, S.d("V5mAbMqXYVTYGnZPaxU=", 62580669));
      Method var5 = ModernGui.class.getDeclaredMethod(S.d("Migk7gvIfctXAqxdqUswUos/yop5uWCH", 1464132709), int.class, int.class, int.class);
      var5.setAccessible(true);
      var5.invoke(var1, Math.round(var2 * var4), Math.round(var3 * var4), 0);
   }

   private int[] headOf(ModernGui var1, String var2) throws Exception {
      for (Entry var4 : ((Map)field(var1, S.d("ZbJMWvfbyVLUMw==", 396215834))).entrySet()) {
         if (var2.equals(((Tab.Section)var4.getKey()).title)) {
            return (int[])var4.getValue();
         }
      }

      return null;
   }

   private void licenceTest(ave var1) {
      StringBuilder var2 = new StringBuilder();

      try {
         if (this.ticks == 5) {
            boolean var3 = Licensing.ok();
            var2.append(S.d("duuL6WWJivBxBko6PFdLWswMEuJtaB+n5WW1Qok19RtQF0mTPlc=", -1586743860))
               .append(var3)
               .append(S.d("cZCHtg==", -731392608))
               .append(Licensing.status())
               .append(S.d("q3d3mA==", -1537719669));
            var2.append(S.d("z7P/U0or+W1BUfIspBy+tvcAkE5E3mv5s27ml9S6nsSrl3wRGg3q9va7Lp1D4U3hYRFcCL9y", 1904687847))
               .append(ClickGui.create() != null)
               .append('\n');
            Mod var4 = null;

            for (Mod var6 : Mods.all()) {
               if (S.d("1+zvtI05", 1207244747).equals(var6.name)) {
                  var4 = var6;
               }
            }

            var4.enabledProp().set(true);
            var2.append(S.d("ToDepoK54cIbLFrXtvqGvMZ+Ld2oKvhTJawvgKSjgpKgYzED3ivLgz7ACLrtrAQqvQplu06jwbnkBhjCVG5b8LV+WFM=", 1061982875))
               .append(var4.on())
               .append('\n');
            Field var8 = Licensing.class.getDeclaredField(S.d("/lq5e7bRPSUXrqtfsM3uxw==", 2081658580));
            var8.setAccessible(true);
            var8.set(null, Boolean.FALSE);
            var2.append(S.d("GzZjjOxS7/uwdlMLq5Ke6LZa9QNDvvztKVruHaZr/jVWR16tWUt24w2u2zB9lB8uitw=", 1850475782))
               .append(ClickGui.create() != null)
               .append(S.d("6TAYE6XVrhgn/L8iD21v5JCyLmwsVbCjY3g/cQ==", -1084072037));
            var2.append(S.d("bE47S7j+bCD+vaUzjPctRns41gPHA10Gx46Xr0po7pqptUdCmyKBMt0AzDQpVZhbl707NH5+L697gnMqIzxVfYXVttuS58mVk/gCmLsSkiY=", 322809591))
               .append(var4.on())
               .append(S.d("l2LhenwxsfGEoehoubutM23/Wb5wJLPJGKU2/Q==", 655073775));
            var8.set(null, var3);
            var4.enabledProp().set(false);
            Files.write(
               new File(var1.v, S.d("uJZq0RlTQysKIvcPqBbIwlNyxeE5EA==", 1531817937)).toPath(), var2.toString().getBytes(S.d("UAPz8KwqJw/pOA==", -1470661278))
            );
            var1.m();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
         var1.m();
      }
   }

   private void bedWarsGuiTest(ave var1) {
      try {
         if (this.ticks == 5) {
            var1.t.z = false;
            ModernGui.showPage(S.d("ZpnBuWpVuazLt6UfpyU=", -326474305), S.d("AjKK/ZJ/rHoxkgy1BCXySA==", -534742952));
            this.bwGui = new ModernGui();
            var1.a(this.bwGui);
            Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
         }

         if (this.ticks == 25) {
            this.shot(var1, S.d("5N1kYsr/AXccM5XwzqkxvN0CrcFG9BSP77/ueW6G9ocr2Zn7T9g=", -2124325785));

            for (String var5 : new String[]{
               S.d("NXFMx9xwg7SKD76Gr1dOOt08+Er17Q==", 767234284),
               S.d("E6k+EE9HduXwV5tzWPABy7OtAZs3qLz+SJOCzmyP", 2147221394),
               S.d("WPvdzA/7OySUCh4OIG/bOyz+aBLtOoUx", 695537297),
               S.d("rmqF+pzxUl6+Zx4HquYgigjHmPo=", 15438494),
               S.d("xc2yrNkDDeSx1VrgXers/cPFZBJPa1q8rcAfyFF8TgI=", -214296182),
               S.d("xRzTBWq30jBQ7pewp+jyWGrw5WgBfHxDo7xQDKoW1c0=", -471331142),
               S.d("A9dJes7Gg+505HxoqJQobbTkd6NZulO1KnM=", 94160306)
            }) {
               int[] var6 = this.headOf(this.bwGui, var5);
               this.bwLog
                  .append(var5)
                  .append(S.d("SXUPZXC1z9+AacwY", 406039863))
                  .append(var6 == null ? S.d("TrNuHNATBxm3a1g/Yh4=", -772554698) : var6[1] + S.d("AfXptw==", -836642692) + var6[3])
                  .append('\n');
            }

            int[] var11 = this.headOf(this.bwGui, S.d("uI73UnKpK0OGc0/JjjWv0dldoEgcMw==", 762756132));
            this.guiClick(this.bwGui, var11[0] + 70, var11[1] + var11[3] / 2.0F);
            int[] var13 = this.headOf(this.bwGui, S.d("c9K5NCJuLNpsvNqH/9nx1zzwLkajojCNQ7oQ/BiQ", -1996139181));
            this.guiClick(this.bwGui, var13[0] + 70, var13[1] + var13[3] / 2.0F);
         }

         if (this.ticks == 45) {
            this.shot(var1, S.d("XLtNYbyrTLfdbp7QkcjVcmjzW+rrfg7zxdQ6EIt+Q7FvsA==", -1709891589));
            int[] var12 = this.headOf(this.bwGui, S.d("QT3vevv/Si0oEhQf07JI4aZr4uZEfZn3vy2ULGSi", 1837662129));
            this.bwLog
               .append(S.d("USXqGHa0b2veOtixNkPgzCftDuw0FKsIrWVWkrikQg6YQ+Qw8p616Gyz1zKmTOPa", 73852585))
               .append(var12 == null ? S.d("N6TBd5wS10fe5QNK", 1764344102) : String.valueOf(var12[1]))
               .append('\n');
            Mod var14 = null;

            for (Mod var17 : Mods.all()) {
               if (S.d("A4oUb+RpfsCvkWhhrymU8XDpza/qcA==", -1430343533).equals(var17.name)) {
                  var14 = var17;
               }
            }

            boolean var16 = var14.enabledProp().getBoolean();
            Map var18 = (Map)field(this.bwGui, S.d("wzv9erEJBow=", -1145781099));
            int[] var19 = this.headOf(this.bwGui, S.d("7n7uUghkGwJV41wkVjf+S82PFx9XPw==", 689517982));

            for (Entry var8 : var18.entrySet()) {
               int[] var9 = (int[])var8.getValue();
               if (S.d("g4pGuS4AX04fgqYRE+A=", 1806281194).equals(((Setting)var8.getKey()).label) && var9[1] >= var19[1] && var9[1] < var19[1] + var19[3]) {
                  this.guiClick(this.bwGui, var9[0] + var9[2] / 2.0F, var9[1] + var9[3] / 2.0F);
               }
            }

            Tab.Section var20 = null;

            for (Entry var22 : ((Map)field(this.bwGui, S.d("zfoGJLv/uSDXRg==", -1157417135))).entrySet()) {
               if (S.d("pfWwBGqYOVLQ59NcyNCfD93oxp7kvg==", -400396834).equals(((Tab.Section)var22.getKey()).title)) {
                  var20 = (Tab.Section)var22.getKey();
               }
            }

            this.bwLog
               .append(S.d("3c8iRl5p8U2RETn/M4ikzw==", -2131015036))
               .append(var16)
               .append(S.d("fWizJROSdBY=", -362533611))
               .append(var14.enabledProp().getBoolean())
               .append(S.d("RLyIOfo7gbgDAOPkDZpN7QXyX3vVFGXlOWw=", 829055553))
               .append(var20.open)
               .append('\n');
            var14.enabledProp().set(var16);
         }

         if (this.ticks == 50) {
            Files.write(
               new File(var1.v, S.d("WEgjtCu/IX9aqQV3dTcDy5SI", 794734352)).toPath(), this.bwLog.toString().getBytes(S.d("FOAqlZWf7eX4oA==", -1268940356))
            );
            var1.m();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.m();
      }
   }

   private static Object call(Object var0, Class<?> var1, String var2, Class<?>[] var3, Object... var4) throws Exception {
      Method var5 = var1.getDeclaredMethod(var2, var3);
      var5.setAccessible(true);
      return var5.invoke(var0, var4);
   }

   private static void setField(Object var0, Class<?> var1, String var2, Object var3) throws Exception {
      Field var4 = var1.getDeclaredField(var2);
      var4.setAccessible(true);
      var4.set(var0, var3);
   }

   private static Object getField(Object var0, Class<?> var1, String var2) throws Exception {
      Field var3 = var1.getDeclaredField(var2);
      var3.setAccessible(true);
      return var3.get(var0);
   }

   private void clickTest(ave var1) {
      Snowy var2 = Snowy.instance;
      bew var3 = var1.h;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      Recovered_1q var7 = Mods.get(Recovered_1q.class);
      Recovered_3v var8 = Mods.get(Recovered_3v.class);

      try {
         if (this.ticks == 20) {
            var1.t.z = false;
            var4 = this.clutchX = ns.c(var3.s);
            var5 = this.clutchZ = ns.c(var3.u);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);
            var2.getAutoClicker().enabledProp().set(false);

            for (Mod var10 : Mods.all()) {
               if (S.d("DDf8DahBMOk2KCCQ10RSVQ==", 1737886925).equals(var10.name)
                  || S.d("qvJxzqCNfVF+k0klgSDN9hl9GqF2lv2Egvg=", -782274163).equals(var10.name)
                  || S.d("23JY/+eVIirsEbwLpxvZOXt2Zms=", -7987185).equals(var10.name)) {
                  var10.enabledProp().set(false);
               }
            }

            var3.e(S.d("ZQQSH/Qv7f4M4lYSy81Vpa1MIggx7Q==", 2029278353));
            var3.e(S.d("hbC7nD7fk/SUIDUdnlkwIzIi", 1487930267));
            String[] var24 = new String[]{
               S.d("JeYqf3wQmPqPSw==", -376007902),
               S.d("DppyX/Zz3Ik=", 2096241141),
               S.d("7cTeBVJz/twBNzyRXD62mVInDy+v2g==", 1014978428),
               S.d("o2sFcqoL4EP4wxFZ", 915545951),
               S.d("OI2zwbGwf9c=", 33150098),
               S.d("IK3WZ9iYIeF/4Gw/", 664702245),
               S.d("LVZh/+48qc6Tng==", -1041540958),
               S.d("Lp9cC81snkE=", -1506977917),
               S.d("PaPariVC", -447164613)
            };

            for (String var13 : var24) {
               var3.e(S.d("6e6hdsfeOmo2cyEqesqa/3tK", -1194416992) + var13 + S.d("q4YOKvmp", -728145247));
            }

            var3.e(
               String.format(
                  S.d("H6APRNa3f2DyScyX5CxE48luqDTjBN44zrydSLw8uA8giMp94so0yBxni9NaMWoPphXvF4Nv", 518771315),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 8,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.e(
               String.format(
                  S.d("N2HzobjmjhHrgm4NnZJeRdlf37CfORvXl78aKiYFwKGE40Mc0gcfyZ8SSSzYEUGUYmaUY6Iu3VUDGw==", -920358231),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.e(String.format(S.d("rDaxs/9WCpuaqmGoPGMZD9LR3W3L2LTpmAJ5zovogBFiP1OAMbsMiylMLT9SZn+JQ5M=", 302500503), var4, var6, var5));
         }

         if (this.ticks == 32) {
            Field var25 = ModuleHud.class.getDeclaredField(S.d("CvEAYeIR/QYrYURsBaOPAyxFOec=", 533505931));
            var25.setAccessible(true);
            Property var33 = (Property)var25.get(var2.getModuleHud());
            boolean var39 = var33.getBoolean();
            var33.set(true);
            this.ckLog
               .append(S.d("jOkBsmFPhLrcfqzKUR0jk9W6WFjVXEWE5hwm5szVcEipIf421Upddjv4", -2058121652))
               .append(
                  call(
                     var2.getModuleHud(),
                     ModuleHud.class,
                     S.d("mJbKCBN66blwlrLlZMWlYjtH3VkaKinp9lsX+w==", -432893640),
                     new Class[]{String.class},
                     S.d("d03cG1YZw2VtVjwFUKOp39H2PQH029ri", -673193408)
                  )
               )
               .append('\n');
            var33.set(var39);
            var2.getAutoClicker().enabledProp().set(true);
            var2.getAutoClicker().clickInInventoryProp().set(true);
            var2.getAutoClicker().randomizeProp().set(false);
            this.ckInv = new azc(var3);
            var1.a(this.ckInv);
         }

         if (this.ticks >= 36 && this.ticks <= 46) {
            Recovered_41 var26 = var2.getAutoClicker();
            int var34 = Math.min(44, this.ticks);
            if (this.ticks > 36) {
               setField(var26, var26.getClass(), S.d("PiFkKgtSdNLiFFHgdKkGsHXxXv4h605VlCb1SJnwI2I3Q8jP0wU=", -2015520718), true);
               setField(var26, var26.getClass(), S.d("G+I4uu16rH/UJZMAj/jNROuxfMjptNkEC2y46cQX4zDbxg==", 2002673875), this.ckLast);
            }

            Recovered_41.inventoryStep(this.ckInv, var3.bj.a(var34), true, true);
            this.ckLast = (Integer)getField(var26, var26.getClass(), S.d("7VLdOil+qhw9ZWz78TrmZAifI+RvIn5Dnk3VkiGiFWd9Cw==", -1759833346));
            this.ckTaken.append(this.ckLast).append(' ');
            if (this.ticks == 46) {
               this.ckLog
                  .append(S.d("jevJLX3IihDBF8w1x5PEccEpKgqeRp+cAhY=", -1114322196))
                  .append(var1.m == this.ckInv)
                  .append(S.d("lYlZnAmOmKiqz6o9CkN2F9rFZOAmM642ERr+wg==", -1477399643))
                  .append(this.ckTaken)
                  .append('\n');
            }
         }

         if (this.ticks == 52) {
            StringBuilder var27 = new StringBuilder();
            byte var35 = 0;

            for (int var40 = 36; var40 <= 44; var40++) {
               boolean var46 = var3.bj.a(var40).e();
               var27.append((char)(var46 ? '#' : '.'));
            }

            for (int var41 = 9; var41 <= 35; var41++) {
               var35 += var3.bj.a(var41).e() ? 1 : 0;
            }

            this.ckLog
               .append(S.d("a9OsXBFatnvBr8D0viqgc6JezuSYKFLvv2DmZscJLePkJZlsp/M=", 1883079336))
               .append(var27)
               .append(S.d("kAx9RSx81uWobYKE15nnM/ijrDcCjpN/VY3HdAyigNhzbFYpBXnjDZ4M7kp5OaxeOyijf25z81YvDf2QwANFC11DCVoAu3adnPZ/6pvQ+m4ym3GiPvU=", -1384451353))
               .append(var35)
               .append(S.d("atpI6isuzVHcu+hJmmS6EO+1", -1758429095))
               .append('\n');

            for (int var42 = 36; var42 <= 44; var42++) {
               zx var47 = var3.bj.a(var42).d();
               if (var47 != null) {
                  this.ckLog
                     .append(S.d("8EndN1HRfcnhiAglwa0=", -1512858885))
                     .append(var42)
                     .append(S.d("WWxAbSAyL+iGvbbydjm+SA==", -772924998))
                     .append(var47.q())
                     .append('\n');
               }
            }

            var1.a(null);
            var2.getAutoClicker().enabledProp().set(false);
            GameProfile var43 = new GameProfile(UUID.randomUUID(), S.d("/DHnL2w2MPKsTg==", 898066976));
            Field var48 = bcy.class.getDeclaredField(S.d("g8dGbPLoFtQEQcIa+Kbwq10K15V/jeqSuy0=", -1872860092));
            var48.setAccessible(true);
            Map var50 = (Map)var48.get(var1.u());
            var50.put(var43.getId(), new bdc(var43));
            bex var14 = new bex(var1.f, var43);
            var14.a(var4 + 3.0, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f.a(-4500, var14);
            var7.enabledProp().set(true);
            setOpt(S.d("6QrPyBDJUihFROWbBCcQFvRBJHM=", -1098115762), S.d("qhOG60GOrkg=", 1600616189), S.d("iwJGyhjWA10XRA==", 18738616));
            setOpt(S.d("WL4Ad+ERd7R8T86spoAu4TA7fEM=", -884228797), S.d("1vFxeqC7gIbAjLou5xqM4ZmphKtkK0EEBeqq3w==", 1565470730), 400);
            setOpt(S.d("z07ZxlQj5AH+ZM+KxM6sz88NJu4=", -914162854), S.d("02FCWKp10qnCFWSxUvmEtEGrrbfgGQ==", -1490820475), 100);
            setOpt(S.d("xsI+8rRsPMjs9wSiG2Vp7FeVuko=", -1506421040), S.d("jLCePj/zzjHeevsRbkAB4Oc8nEQQsCJkbmbFWrzJ", 1548293991), 0);
            setOpt(S.d("1lXVI1hl0H4Y7nZw9gcDsLAPz5I=", -565651481), S.d("9SZrol/lOhZiIQptHnk7XiUppYiiD3psHVIYhQ==", -472700092), false);
            setOpt(S.d("h7/BcXFOPcDrB0fgTxfszg3T+OU=", -991482200), S.d("C3AM3+sGrlIKW4ZqvjprOg5cA9fmjX5LIt26cWt3", 521192243), false);
         }

         if (this.ticks == 56) {
            pk var28 = var1.f.a(-4500);
            call(var7, Recovered_1q.class, S.d("fQxr4Az1W4dsHoac", 1565269336), new Class[]{ff.class}, new in(var28, a.b));
            this.ckLog
               .append(
                  S.d(
                     "R+Z7Lamp0M//CcBiTgXWP/2aWRSEXu9zu7Mf7vadXI9e9zsvczL+RwoGOBxb5RDhkk+ildhhjrUMUBNx+3TH0bVBhNO93JcC4YKKzaChdKTppqpEdECEvP7d68WdwpV0qadQJEGEJFesPtWi02SEibYWyCJRDOyiLllq4WRhN2j6+3xJjpCmRg==",
                     -1866533629
                  )
               );
         }

         if (this.ticks >= 57 && this.ticks <= 68) {
            pk var29 = var1.f.a(-4500);
            var1.s = new auh(var29);
            boolean var36 = (Boolean)call(var7, Recovered_1q.class, S.d("FyEcCqk+oV1/BfKQwjK5kvsI6ugkVhbraRY=", 513026902), new Class[]{ave.class}, var1);
            this.ckLog
               .append(getField(var7, Recovered_1q.class, S.d("pqAg+1EJ/+qvSJ1fZNnKkw==", 1914418132)))
               .append(var36 ? S.d("fRoaew==", -814494028) : S.d("kguszA==", -2110888509));
            if (this.ticks == 68) {
               this.ckLog.append(S.d("JL7GyEK4sSKw8Sgl7VzCfE/5v4skjD1NrFOJhEfSTTem2foJHJRW0ZUMdG/azuRXY9t/AvSAaEs=", -309405686));
            }
         }

         if (this.ticks == 70) {
            setOpt(S.d("r1BhzNCgs8Pr7gnKblyv4n1C6qY=", -1388184691), S.d("0JLFSFeCWBo=", 1547037515), S.d("SRKgqkSfBs6Fa/5KSTbb9Oj6", 555815256));
            pk var30 = var1.f.a(-4500);
            var1.s = new auh(var30);
            var3.C = false;
            var3.w = 0.3;
            var3.O = 0.0F;
            setField(var7, Recovered_1q.class, S.d("eo59aCBunXbw0oRd2K8=", -1100906066), false);
            boolean var37 = (Boolean)call(var7, Recovered_1q.class, S.d("O67d7OOhspYJw4n5Z3f0mLMCvMEFD9Z4+ws=", 832772096), new Class[]{ave.class}, var1);
            var3.w = -0.2;
            var3.O = 0.6F;
            setField(var7, Recovered_1q.class, S.d("qO5s0tkoUqyd3YOuk2k=", -47930394), false);
            boolean var44 = (Boolean)call(var7, Recovered_1q.class, S.d("dGkUUxF/F4xR7kGFP0OMWJ0pFRkP4cZxkPo=", 1613453460), new Class[]{ave.class}, var1);
            this.ckLog
               .append(S.d("VunZsYL+4BAqVndlJHss4ZLBrZl0d8IaFbnvlZfK7MyRyM5/aZ7pfjSjq9uUAw==", -1672638150))
               .append(var37)
               .append(S.d("vRMNi69qK05nLERwHdXo3eGJ6BdogZ0kDz/yiBJHV91dHGKjgJtgvQhwKQLW4je8njcB/kiV", 1900044275))
               .append(var44)
               .append(S.d("b42yQNyPpL59FnNmaua5KwEvzlz3fpUq60yM+Q==", -1577242816));
            var7.enabledProp().set(false);
            setOpt(S.d("a+J0op1w/2UgLqaAWvYvmFxO194=", -610855260), S.d("MK0JMPd20to=", -1423100089), S.d("Gk6eWI7R5XDnfA==", -1196816042));
            var1.f.e(-4500);
            var3.e(
               String.format(
                  S.d("QiQ4R62Tm2/ePMyyvCAoIRAnBqumbM3jEZmnmlk25SrkpXIqJh3e35evwwj7VgnFtTS9iqGw", -2039811659),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.e(
               String.format(
                  S.d("bReFvoJMrnjQO43wVSFf8kAPrKDC6u54HenCqIbXf+4oNFgyX94dwZl2QyUgbfIvgcuY6TOoOhr8frdotdc=", 1696022713),
                  var4 - 6,
                  var6 - 30,
                  var5 - 6,
                  var4 + 8,
                  var6 - 30,
                  var5 + 6
               )
            );
            var3.e(String.format(S.d("KFj1PHmB0v+MgyrbQNE2+HC+ZFRvuIaOT/MNVuWoyJROsZCb2yPm5YsaIYchSBoJ", 1737211106), var4, var6 - 1, var5));
            var3.e(S.d("FvHr9P0bR44pwWocSb+8vmKVjqoUKA==", -1385690236));
            var3.bi.c = 0;
            var8.enabledProp().set(true);
            setOpt(S.d("/IcRtldgUivJcHEz1xrzzFic6wBQc65GxYQ=", -827790279), S.d("TpFLlexQl11o9QzTqkzrAjDoSu0Rq9WSmRP8DUC41hPz75JY", -1625072662), true);
            setOpt(S.d("KXT0uW/YLp+fML5w2EoV0k3Lb/ORb8SWTZc=", 1588694435), S.d("RSrqcFhk5k6wgnrFh0ynOaXR9gMuapaEfOv1+w==", 513302985), true);
            setOpt(S.d("Idvr9+nWt/kA+LWYm5gegyg9oZWEv+e1Hlg=", 1414964875), S.d("2b7TtGcLvNTeUdlT476t9hq5Sr2Xu9wq", 2113531224), true);
            setOpt(S.d("ZFUqaz7SB8qX4mefhGiZulKBz7irkZY7Amc=", -425832707), S.d("upDgFC/zcllT9bdYmPy79CGpfsSp9anTCo0=", 1691382308), false);
         }

         if (this.ticks == 74) {
            var3.a(var4 + 1.2, var6, var5 + 0.5);
            var3.y = var3.A = 90.0F;
            var3.z = var3.B = 80.0F;
            var3.v = var3.x = 0.0;
         }

         if (this.ticks == 80) {
            this.ckLog
               .append(S.d("cG0OzPQoLIWUUFEd8avsW1iIbdDR9mkh3rEy93LTUHzbSck+3MmuLURKJMLs6v8tah3y4coHWOfx6xup1hzlGElsFs/1I6Nc", -1334507351))
               .append(var1.t.ad.d())
               .append(S.d("774GpuxhMIb/i3U2", -1030272877))
               .append(getField(var8, Recovered_3v.class, S.d("3PrygfTys7lgXgPOgtdTn3GP", 851220694)))
               .append(S.d("wXC8rLI7wEDfSgUkoOHiLtikq4U=", 719821901))
               .append(var3.C)
               .append('\n');
            Class<Recovered_3v> var31 = Recovered_3v.class;
            cj var38 = new cj(var4, var6 - 1, var5);
            int var45 = var1.t.aa.i();
            int var49 = var1.t.Y.i();
            double var51 = var3.s;
            double var15 = var3.u;
            String[] var17 = new String[]{
               S.d("/gQ6YEdfT+iooPbvkOzpC9gD1VhR+WKBN7/HocAlwzRCCCPzFP/g0bAiKFL+oOUnTBm0gjy55iIm8Q==", 97703814),
               S.d("hlYimSkceXgLf7NsPpvwtNc4cCtT1QArgZtbWuFMK7SBgRGW/n9KS0zyB/yET4w6bwY2eA+ZBpZQt/AAiTs=", -1327472581),
               S.d("DIn2b34WC2brIM2dKgU9GE++FtRUdQOjBk7e9f9CM+hRTa44t7iqcoS1IHVBhnWoL6k/KhYZ580/cA==", -356506791),
               S.d("i5pLYP3A4H9AvbwBzqO91oakkT/BUEGqBTlfVhEXwzn4KAVXeas4qVVruFt8NaVt+TYu++WiiWW5O7luMskVDA==", 1596798201),
               S.d("nKGLOPSy1y/UrW8N8rjnWzLu285JuUpjvn8s0GkYVsscs2YPPPA=", -814233350)
            };
            boolean[] var18 = new boolean[]{true, false, false, true, false};

            for (int var19 = 0; var19 < var17.length; var19++) {
               avb.a(var45, var19 != 3);
               avb.a(var49, var19 == 3 || var19 == 4);
               var3.y = var19 == 2 ? 90.0F : 135.0F;
               var3.C = true;
               double var20 = var19 == 1 ? 0.95 : 0.5;
               var1.s = new auh(new aui(var4 + 1.0, var6 - 0.5, var5 + var20), cq.f, var38);
               boolean var22 = (Boolean)call(null, var31, S.d("EEtVKM2koNqGjqBapo/kmxMJDLjdgQ==", 605519082), new Class[]{ave.class}, var1);
               this.ckLog
                  .append(S.d("22WK3Q==", 249069067))
                  .append(var17[var19])
                  .append(S.d("IgfRaKdQS1ZMVR+XnH4=", 200044891))
                  .append(var22)
                  .append(S.d("uezg8xrM5sQDv74zYNY=", 739795705))
                  .append(var18[var19])
                  .append(S.d("fTXAFQ==", -1515520431));
            }

            avb.a(var49, false);
            avb.a(var45, true);
            var3.y = 135.0F;
            setField(var8, var31, S.d("3rEFphYVYUemV1j+qrNKav0Q", -1267751908), true);
            setField(var8, var31, S.d("7lj23Mjw+MfiStXvisKMDx9LLPRuqUwSwueEHrvg5nFmeg==", -2092628242), 0);
            var1.s = new auh(new aui(var4 + 1.0, var6 - 0.5, var5 + 0.5), cq.f, var38);
            this.ckLog
               .append(S.d("NNydIkfjVMzWk32EJSMXO6lspi1/Qjq4SbL4i8qV5dBtv7FRErqwfQoy/ZXwnUiZlr6SN9YHZG1DJ/I3y9yf7rj0YPd6tb9FxaY=", 1770789383))
               .append(Mods.holdsUseClick())
               .append(S.d("gI2C74wdw2dkDsdG+xLgpK5aDoS8VZrHv4k=", -1731425632));
            avb.a(var45, false);
            var8.enabledProp().set(false);
            setOpt(S.d("YCt2urrO31FE/QVo4LGDcrywpTMpw6q3Qzs=", -766705153), S.d("JoWDHabV1ecSn8/dlFOEE9s98WR3XMaYlm42MnVxMS7J0yFF", 1032291185), false);
         }

         if (this.ticks == 84) {
            var3.e(S.d("Cr19cYTVERVEyae73MMTv9IEdrJA2Q==", 1155687147));
            Files.write(
               new File(var1.v, S.d("VbD5leEV5ofEPNeZ9MFf8Cjrr0ZFakg2Mrc=", -616476629)).toPath(),
               this.ckLog.toString().getBytes(S.d("uJwOjdh2fJ5fEA==", -1888829380))
            );
            var1.m();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.m();
      }
   }

   private void viewClipTest(ave var1) {
      Snowy var2 = Snowy.instance;
      bew var3 = var1.h;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.t.z = false;
            var4 = this.clutchX = ns.c(var3.s);
            var5 = this.clutchZ = ns.c(var3.u);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);

            for (Mod var8 : Mods.all()) {
               if (S.d("AyuNGfVhkQ2C8x9BMWHMrA==", -558849741).equals(var8.name) || S.d("hL1BRd3p04WHTOzuDl1Sgf6j", -1270174814).equals(var8.name)) {
                  var8.enabledProp().set(false);
               }
            }

            var3.e(S.d("sVzV+ZNjg5adOmqGvq1K99w0w0osTQ==", 1069694282));
            var3.e(S.d("YkW0w0Sw2jU9tfhjTtlZciAM", 240412548));
            var3.e(S.d("UlaUdpa8rpa88JF++9RdC/nUzj/RwyfuG07Okbk8WklWmluyLfZtwSPoU1uZ+Q==", 1871649680));
            var3.e(
               String.format(
                  S.d("feA0CnFixEevJ5267Ir+JTfM8wDiqgsiwW9RuBbDT8qijIAYxZinNprRWhbhC+z3flY2Y3C0", -1697747050),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 10,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.e(
               String.format(
                  S.d("40tutqv33LpiOK+tZmXbUspUutgg2cS/pi+qjHQfjXpPgwsCdHEUdIaPQxgFob0+4BYaFENMMrkpag==", -95595904),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 10,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.e(
               String.format(
                  S.d("Z2lqj4AN/huacFi+v4UFEEjkcHRdhtlWgf8yKvQLVTMZNGeUySVZMYeDUpde+uDDa2vTpbP+ew13dA==", -1933364731),
                  var4 - 4,
                  var6,
                  var5 - 4,
                  var4 - 1,
                  var6 + 6,
                  var5 + 4
               )
            );
            var3.e(
               String.format(
                  S.d("e/NsODi3gVoF3ZOfSIVvtZLn1bjiXo7ikr9ogF+PAh0OilZH3WNHE4mFKtowAXphUm8vgnGuLxs1EZJhJirQHv0uRg4=", 366200763),
                  var4 + 7,
                  var6,
                  var5 - 1,
                  var4 + 7,
                  var6 + 2,
                  var5 + 1
               )
            );
            var3.e(String.format(S.d("ZQOSHdC5Hz4wDZqxymkvJDt4fv0iMi25S18Hdph1iTACFXXwcMDYemDXIfyDPNtHLr87jw==", 1780210447), var4, var6, var5));
         }

         if (this.ticks == 30) {
            GameProfile var22 = new GameProfile(UUID.randomUUID(), S.d("aviQn3oz", -650677538));
            GameProfile var26 = new GameProfile(UUID.randomUUID(), S.d("4L84toXvMaQ=", -2053267968));
            Field var9 = bcy.class.getDeclaredField(S.d("wkEz1FpytCWY4vKLRI4UnpAaBqx46dkTq7g=", -1543244355));
            var9.setAccessible(true);
            Map var10 = (Map)var9.get(var1.u());
            var10.put(var26.getId(), new bdc(var26));
            bex var11 = new bex(var1.f, var22);
            var11.a(var4 + 2.5, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f.a(-4400, var11);
            bex var12 = new bex(var1.f, var26);
            var12.a(var4 + 3.5, var6, var5 + 1.5, 90.0F, 0.0F);
            var1.f.a(-4401, var12);
         }

         if (this.ticks == 34) {
            var3.y = var3.A = -90.0F;
            var3.z = var3.B = 10.0F;
            wn var23 = (wn)var1.f.a(-4400);
            wn var27 = (wn)var1.f.a(-4401);
            this.vcLog
               .append(S.d("3f48yhDgtYabBTmvRysom7WN0Ks=", 395489769))
               .append(Bots.isBot(var1, var23))
               .append(S.d("mIpmoUZ8FVqncnaW", -119515479))
               .append(Bots.isBot(var1, var27))
               .append(S.d("lWJlGA+6Mk8bnkuA", -943385193))
               .append(Bots.isBot(var1, var3))
               .append('\n');
            Method var30 = Recovered_20.class.getDeclaredMethod(S.d("UHY83Qeqmye+zuEKxknOipPrHgvuirzu", -1555931716), ave.class, bew.class, double.class);
            var30.setAccessible(true);
            Object var31 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("FQVoQSAHgq6f3sDnVOVxmKneOruefRHGBKBd5sB/5EKD3Nrm", 2125229447))
               .append(var31 == null ? S.d("7Vt3xzeBh6k=", 1776321594) : ((wn)var31).e_())
               .append(S.d("bt4BUX2nnWb55P8FWghCodCc5l2z8vAl", -1351237653))
               .append('\n');
            var1.f.e(-4401);
            Object var32 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("cYb2kRDsmIwbXH/MlVOIn3MafP9E5A==", -312271488))
               .append(var32 == null ? S.d("0ltZrSlGrUM=", 519292423) : ((wn)var32).e_())
               .append(S.d("16OMxy4pJ3LDkR7RPg0h8br3DkcSDtKV", 212038437))
               .append('\n');
            var1.f.e(-4400);
            var3.bi.c = 0;
            o var33 = var2.getTrajectories();
            var33.enabledProp().set(true);
            Method var13 = var33.getClass().getDeclaredMethod(S.d("30oPBamkJA4iafhSnbOXGw==", -1079390362), ave.class, float.class);
            var13.setAccessible(true);
            Object var14 = var13.invoke(var33, var1, 1.0F);
            var3.y = var3.A = -80.0F;
            Object var15 = var13.invoke(var33, var1, 1.0F);
            Field var16 = var15 == null ? null : var15.getClass().getDeclaredField(S.d("LL2gJpP+eFF9EuzS", 1107528243));
            String var17 = S.d("yanZn3nj530=", 1448024758);
            if (var16 != null) {
               var16.setAccessible(true);
               List var18 = (List)var16.get(var15);
               aui var19 = (aui)var18.get(0);
               aui var20 = (aui)var18.get(1);
               var17 = String.format(S.d("WCX1wD+Mlfs=", 534658461), Math.toDegrees(Math.atan2(-(var20.a - var19.a), var20.c - var19.c)));
            }

            this.vcLog
               .append(S.d("iV3CYe6zuyuAsiMf+ML7BUib1LC+TXvQ55V/X666sqKh8g==", 775086420))
               .append(var14 != null)
               .append(S.d("ugRVjkjJV0WF5QShWXwM4sH7cuvgDqK5g0E=", 765909607))
               .append(var14 != var15)
               .append(S.d("uP6QSTffB7SQ6e0KXLmMNENB", -1130074682))
               .append(var17)
               .append(S.d("cveJIoqxNRDNjjKkPxjmeGd8Y47Bu5QO6Oc=", -1149926378))
               .append('\n');
            var3.y = var3.A = -90.0F;
            var3.bi.c = 8;
            var1.t.aB = 1;
         }

         if (this.ticks == 44) {
            this.shot(var1, S.d("D9YrRbdVaDM5Ha/sMn2JpqHztNkVdxDxg/Ykh3ZzkNQ=", -716094792));

            for (Mod var28 : Mods.all()) {
               if (S.d("3SWXoqitCL19+FniHWvHgZDg", 442821725).equals(var28.name)) {
                  var28.enabledProp().set(true);
               }
            }
         }

         if (this.ticks == 70) {
            this.shot(var1, S.d("CikR2NMPMwSAk24jcTpIDtTyDFnZaORg/NB0ncIo", 51701566));

            for (Mod var29 : Mods.all()) {
               if (S.d("OfXNNQAnLJ4H60MDPh47B2GV", -1519687892).equals(var29.name)) {
                  var29.enabledProp().set(false);
               }
            }
         }

         if (this.ticks == 90) {
            this.shot(var1, S.d("EIxv4xCHRjeHUDixWQuNuvTa7+xOyj0RJpBxZk1hpDmoqw==", -1044763043));
            var1.t.aB = 0;
            var3.e(S.d("YJs0YkGFzIor1PfvrIH22HJfVW1z0A==", -154620796));
            Files.write(
               new File(var1.v, S.d("19U9Lbd0b7P5ii8qDE4ikvtjcNTo5Yia", -898034895)).toPath(),
               this.vcLog.toString().getBytes(S.d("2vPiUc7HYMoigg==", -1265058877))
            );
            var1.m();
         }
      } catch (Exception var21) {
         var21.printStackTrace();
         var1.m();
      }
   }

   private static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private void mouseAt(ave var1, float var2, float var3) throws Exception {
      float var4 = new avr(var1).e() * (Float)field(this.modeGui, S.d("9FNiM7h3Ndd640J/iSs=", -377792469));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.e - 1 - Math.round(var3 * var4));
   }

   private void modeTipTest(ave var1) {
      try {
         if (this.ticks == 5) {
            var1.t.z = false;
            ModernGui.showPage(S.d("Rl7XjeHu3Efnc5EC", -850403265), S.d("rhdj+qoBmjijOh1ekoWrqDaGL5A=", -643412174));
            this.modeGui = new ModernGui();
            var1.a(this.modeGui);
            Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
         }

         if (this.ticks == 20) {
            Map var2 = (Map)field(this.modeGui, S.d("jvtqTnS9mEc=", -880616082));

            for (Entry var4 : var2.entrySet()) {
               if (var4.getKey() instanceof Setting.Mode && S.d("Dcq1gXK4b/0=", -1069852229).equals(((Setting)var4.getKey()).label)) {
                  int[] var5 = (int[])var4.getValue();
                  this.mouseAt(var1, var5[0] + 12, var5[1] + var5[3] / 2.0F);
                  this.modeLog.append(S.d("nOLm7Ki+g/kq1sHcHaWcM1ElvIGfz9FtMB0=", 903239915)).append(((Setting)var4.getKey()).tooltip()).append('\n');
               }
            }
         }

         if (this.ticks == 40) {
            avj.a(var1.v, S.d("7605TgA3pFW+A6GmuNIenGkgrGo7Fjtw0DvaTZyy9cCOFbsdZV8=", 932780807), var1.d, var1.e, var1.b());
            ModernGui.menuToOpen = S.d("TxoPVaN0gC8=", 2127676180);
         }

         if (this.ticks == 48) {
            float[] var7 = (float[])field(this.modeGui, S.d("eABCLry34wyllPE4gfofWw==", 1832637484));
            float[] var8 = (float[])field(this.modeGui, S.d("pCPfI87iEDVttA6hByXi+4zF8pdQCA==", 1179833120));
            if (var7 != null && var8 != null) {
               this.mouseAt(var1, var7[0] + var7[2] / 2.0F, var8[0] + 27.0F - var8[2]);
            } else {
               this.modeLog.append(S.d("wE0D24SBw+wDQl3ARX24NbX/AjbRDmyQvCYdkg==", 656883867));
            }
         }

         if (this.ticks == 66) {
            avj.a(var1.v, S.d("GECZXhDeXhr31B4IsEJ34yCSUmPeAAe6vclpNdGfQ0mpIbr4KGA=", -1124058671), var1.d, var1.e, var1.b());
            this.modeLog.append(S.d("BDN2Hjb2Lpb8DGeJwwjhXGPm8WMI/Q==", -2005181641)).append(Setting.hoverHint).append('\n');
         }

         if (this.ticks == 68) {
            var1.a(null);
            Files.write(
               new File(var1.v, S.d("Oh9mCYHMq6SHA+cy3JbDwHv8O7AJEw==", -1578367434)).toPath(),
               this.modeLog.toString().getBytes(S.d("fAzf/UeGl0zPfg==", 1150814009))
            );
            var1.m();
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         var1.m();
      }
   }

   private void velocityHoldTest(ave var1) {
      bew var2 = var1.h;

      try {
         var1.t.z = false;
         Object var3 = Snowy.instance.getClass().getMethod(S.d("Xk6fNXwp7ULssXWGgCDWHusKtEVVQg==", 1914333721)).invoke(Snowy.instance);
         Field var4 = var3.getClass().getDeclaredField(S.d("acq7IQHbBgFV3NBRvc/kGA==", -207454848));
         var4.setAccessible(true);
         Field var5 = var3.getClass().getDeclaredField(S.d("rqyTYet/Ng4aRf6kjIHFrg==", 1355851786));
         var5.setAccessible(true);
         if (this.ticks == 10) {
            for (String var9 : new String[]{
               S.d("XNcAhq+pQCdqkHvKhrUuWK1zkaNj8Q==", -256907785),
               S.d("o2ZZCLdr1B+PfSp8E7MWU8mIMAIFRcVd+/3DoT/GNOY=", -1191376093),
               S.d("q3Bo3Qi63vmxg2TydHrOimBNcM80GRIEOKU+whN668x10g==", -1303871953),
               S.d("jaLYT/mbK2rKo12eb8gFl34odgohqpYKNSQzKHBJl3LqgeII", 10840321),
               S.d("SkVfE7hLvoLfPUJbIe5bWjBFsCFS9pihRg3FGXWpAa7ePSh/Ce4y8Q==", 1537239407)
            }) {
               ((Property)var3.getClass().getMethod(var9).invoke(var3)).set(S.d("ekStdWX+2JvvuvANtB5BjdoK5BXCNA==", -439752572).equals(var9));
            }

            ((Property)var3.getClass().getMethod(S.d("PUvWuuEvoSG0B2LNkGUhlg==", 2027000767)).invoke(var3)).set(S.d("1TSE/y7Z8ChKBg==", 1225272396));
         }

         if (this.ticks == 20) {
            this.velHold = InboundPackets.holdAllButConnection(S.d("nzZZOnX/XbQ=", 1814315189));
            hm var11 = new hm(var2.F(), 0.3, 0.4, 0.0);
            boolean var13 = InboundPackets.intercept(var11);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "kkE5T4BzVr0DUInvk+f8MeHGFo2XnGxbNg/L3NSdK7G+LBWtf8aT2DMSymsYThn8oHf0cBui/XZAC2k54NgpjT/3fNNNFewXaK5cYDVJjTT5D8vv3TNe6HWdh34meXzinU66TS4WDiJO/yxElOtuAOcGVNYXz6HtJxEjtdwtmxEmsnBtvmhIqw==",
                        -1452499431
                     ),
                     var13,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
         }

         if (this.ticks == 25) {
            this.velHold.release();
         }

         if (this.ticks == 30) {
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "TzmQxa1GoFZCqRsXMl7xtL+/2edzbmbce98wKQZeIkVCSaNrKTg5Xc/+frv34wGGXzoyGWXTtAkCmMNEkCWRp6qXTeP3X6IT3tPwc0r3WQu7ZdmwZSrjv4zVEndlDAp7iM9fkm5pNfSJI0JviIlltedqQTq5FS/e9hz3RKwO2UuQURkY2m49SN1Vhm8UvNjkS9nKg5HV",
                        -84819947
                     ),
                     var2.w,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
            var5.set(var3, false);
            hm var12 = new hm(var2.F(), 0.3, 0.4, 0.0);
            boolean var14 = InboundPackets.intercept(var12);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "972it7kwXMccRvV+5+aEVKI21z1DCvo3f45l0vg/ELcQLZw3CmutUrPX28vekx81sy5rX4U1n7yH/DvD2VVg8UmHdaJnBPfzh8ckmh72ezrdBIUCoW0+U3rbm5FOrDm/jdzmBulFLBcy/aPRP/n7xmZNYTuf7w==",
                        836239469
                     ),
                     var14,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
         }

         if (this.ticks == 40) {
            Files.write(
               new File(var1.v, S.d("PN34DOgZi49QKAjzn9vayT0jAngC0Q==", 656057732)).toPath(),
               this.velLog.toString().getBytes(S.d("KDp00kJ3Js/jtg==", -162222550))
            );
            var1.m();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.m();
      }
   }

   private void againstWallTest(ave var1) {
      bew var2 = var1.h;

      try {
         var1.t.z = false;
         int var3 = this.clutchX;
         int var4 = this.nukerY;
         int var5 = this.clutchZ;
         if (this.ticks == 20) {
            this.clutchX = var3 = ns.c(var2.s);
            this.nukerY = var4 = ns.c(var2.t);
            this.clutchZ = var5 = ns.c(var2.u);
            var2.e(S.d("KLbMfuq0egbD7cQ/5bWYlOhusX3Y1A==", 536647124));
            var2.e(
               String.format(
                  S.d("kZetjlOXWJdmZ+lI7NVCGO90tO/1lPptFfIleqDS9Gxs2ANHjfzkXVwpMb3RJ8NS4x3Ag3W4", -437937158),
                  var3 - 3,
                  var4,
                  var5 - 3,
                  var3 + 3,
                  var4 + 3,
                  var5 + 6
               )
            );
            var2.e(
               String.format(
                  S.d("ejNWRVwB0AFLXuey/ZNV3ksXppCxDTayjkZqsf/5qx/QHAXX7W8lsTM/BNXww15gJ70R7EklV/mzvw==", 1366594490),
                  var3 - 1,
                  var4,
                  var5 - 1,
                  var3 + 1,
                  var4 + 2,
                  var5 - 1
               )
            );
            var2.e(String.format(S.d("t6ZepDHetl3GZXmDe9RSREum8GIVypls6ksH9IQviViIg3b4V9Di5RLknmooWw==", -919054901), var3, var4, var5));
         }

         if (this.ticks == 30) {
            Field var6 = bcy.class.getDeclaredField(S.d("HKOXL4+hBoLVlndQS2BNK40gd9L4aX8a5Ws=", 215711471));
            var6.setAccessible(true);
            Map var7 = (Map)var6.get(var1.u());
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("gUUjT6z/d+HeNA==", -1666686303));
            var7.put(var8.getId(), new bdc(var8));
            this.wallEnemy = new bex(var1.f, var8);
            this.wallEnemy.i(20.0F);
            var1.f.a(-5300, this.wallEnemy);
         }

         Recovered_2t var15 = Snowy.instance.getAutoBlock();
         Method var16 = var15.getClass().getDeclaredMethod(S.d("6IRGNEfzMwDqP5wqagtmlyw9Xol9DA==", -1401322490), ave.class, bew.class);
         var16.setAccessible(true);
         double[][] var17 = new double[][]{{40.0, 2.5, 1.0, 1.0}, {50.0, 3.5, 1.0, 0.0}, {60.0, -2.5, 1.0, 0.0}, {70.0, 2.5, 0.0, 0.0}};

         for (double[] var12 : var17) {
            if (this.ticks == (int)var12[0]) {
               if (var12[2] == 0.0) {
                  var2.e(
                     String.format(
                        S.d("8G/RL0HARAhz+R7GbY/hitmABkJW31SBClm9if56oSSMbsrZtczSzEdCtKw1kR8s2d8lT/fe", -939146363),
                        var3 - 1,
                        var4,
                        var5 - 1,
                        var3 + 1,
                        var4 + 2,
                        var5 - 1
                     )
                  );
               }

               var2.y = 0.0F;
               this.wallEnemy.a(var2.s, var2.t, var2.u + var12[1], 180.0F, 0.0F);
            }

            if (this.ticks == (int)var12[0] + 5) {
               boolean var13 = (Boolean)var16.invoke(var15, var1, var2);
               this.wallLog
                  .append(
                     String.format(
                        S.d(
                           "jAWysrJfjRIdNSdWY4FQqFzdiEcR+5Sr1TyEHjBvEpYEJU+h4pdxsEjzb4wuEsw3jimBFmi0FdUuoX543+kdq1yKlNmKQJWWXyvCBCo15BRSRRL1Hr+1VqwXd5Pprnkzb2uLfvu4uu5AYvxzaaj4Ag==",
                           520706175
                        ),
                        var12[1],
                        var12[2] == 1.0 ? S.d("bTDVpdw15f0hUn9C", 80754283) : S.d("tIQN6wyu6TQ=", 982556127),
                        var13,
                        var12[3] == 1.0,
                        var13 == (var12[3] == 1.0) ? S.d("4EpqYA==", -211905482) : S.d("62Lm/EGVFPbU+Q==", 1250654165)
                     )
                  );
            }
         }

         if (this.ticks == 80) {
            Files.write(
               new File(var1.v, S.d("hsVnwq3syBtRQT4QJCiVFQ==", 139237700)).toPath(), this.wallLog.toString().getBytes(S.d("TDXmO8f8pWXG1Q==", 2081854647))
            );
            var1.m();
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         var1.m();
      }
   }

   private void antiPearlTest(ave var1) {
      bew var2 = var1.h;

      try {
         var1.t.z = false;
         Recovered_2o var3 = (Recovered_2o)field(Snowy.instance, S.d("s+dkrgMT7S6O4BuRPhJ2uc1R81mOT1OxKkZfYzEr", -1236026827));
         Recovered_13 var4 = (Recovered_13)field(Snowy.instance, S.d("rGql/K9jldQVWKTzZy/n3nRL7DfKANSut4fxUOD6C70=", -338858797));
         auo var5 = var1.f.Z();
         if (this.ticks == 5) {
            this.apWasOn = var3.enabled();
            var3.setEnabled(true);
            var2.e(S.d("KxKbGb0Lu/zizv6jsaHBb3V1", -1796873542));
            var2.e(S.d("TUX7f17OQkTYHBA4RZygUXwYoND/mbTKacqldMcDSJEe0ORWXwQyf9utSss+Kw==", 127378544));
            var2.e(S.d("vFqvxJPxGBv91o/z2oDGQUQxMDr6n2u1EurqyuHe0FBMQZJVqwgrYH1ay/bWxkuw/EvJMjYVTrIw5lr0dgc=", 584463033));
            auk var6 = var5.b(S.d("mL4aUUuiWjE0TcpiXxk=", -1228532361));
            if (var6 == null) {
               var6 = var5.a(S.d("a8xITUErWSDUmSMCuPA=", 588090885), auu.b);
            }

            var6.a(S.d("oREzg1gx2wkjIo4y79vHGg==", 2051563790));
            var5.a(1, var6);
            var5.c(S.d("hzQ1i5OB/pNZ04bGh1G/jYGnvVQT4P/U", 1907567994), var6).c(2);
            var5.c(S.d("MUshw0sJwFkHiEZwfpMKRN8n", -2078157128), var6).c(1);
         }

         if (this.ticks == 30) {
            var2.y = 0.0F;
            var2.z = -20.0F;
            this.apLog
               .append(
                  String.format(
                     S.d("QgT6/U4/hGETERBAW0gzWy728uMxpccrlCyc9Q0EElJ37CQ79anKfKHeWxwBm2vXUwxoaEWmxIhpKjtmRfw=", 995550279),
                     var2.s,
                     var2.t,
                     var2.u,
                     var4.inBedWarsGame()
                  )
               );
         }

         if (this.ticks == 40) {
            this.apLog
               .append(
                  S.d(
                     "TTBOkQ3igJKyjh9h5kIgHt5KgspazIEeLwSBK7Gt3ZgmTA6t4fZruM0Iu4BSmjwqXi/Zi9bkSfiv0mgYHbEVgGtU0wZXC15SLjiz5m9riWp6oYma1dV8yxI4d0UXH/3Z05oGOztol5PrsjzhJfqZCV5Ksjp3At9foxM=",
                     -1542500946
                  )
               );
            var2.e(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "oaN8w2s2Bx6/x/Zp4UE8iLRW3JSNhfzdV/Bf5ehLr6k0RL/OXXtY1t1h2fHMpqF0W3AOROqtc25C/lWI9a+RKWHdV3/yZIEg99Mv/1CkE9GZytnCVoiCGnsegAxilZLduGt37ptTIBQeEJHlezTbP9NW1V6f11MTcgPcr7+z",
                     557353624
                  ),
                  var2.s + 30.0,
                  var2.t + 14.0,
                  var2.u - 20.0
               )
            );
         }

         if (this.ticks == 110) {
            float var24 = (float)Math.toRadians(var2.y);
            float var7 = (float)Math.toRadians(var2.z);
            double var8 = var2.s - Math.cos(var24) * 0.16;
            double var10 = var2.t + var2.aS() - 0.1;
            double var12 = var2.u - Math.sin(var24) * 0.16;
            double var14 = -Math.sin(var24) * Math.cos(var7);
            double var16 = Math.cos(var24) * Math.cos(var7);
            double var18 = -Math.sin(var7);
            double var20 = Math.sqrt(var14 * var14 + var18 * var18 + var16 * var16);
            var14 = var14 / var20 * 1.5;
            var18 = var18 / var20 * 1.5;
            var16 = var16 / var20 * 1.5;

            for (int var22 = 0; var22 < 25; var22++) {
               var8 += var14;
               var10 += var18;
               var12 += var16;
               var14 *= 0.99;
               var16 *= 0.99;
               var18 = var18 * 0.99 - 0.03;
            }

            this.apLog
               .append(
                  S.d(
                     "cqfD35RSMSH8zO14a/Qi9xr7UYjoFn3VKkPSQrvVz8X8WwAh5kzZyYxYuzuY+gVAXJbLcJBg0QPyvGh1wAW3cLUrcgF2zX+rlpX0vTPQzoYrR7ZU6qgvurFIjEie8u9/+cgqTbCJ5A+wRx7lhpMbUA==",
                     -325644651
                  )
               );
            var2.e(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "qT+MwoNMZpo3z3gJyAKzmXE3K1Fu1VTP11EfVkmQsGqFbtz9+HOWYbiRr9RHFI5a9YZPlQ/H58O3k7u9ix1qpcARbgmJCluSUW+otBiV3ScsP5g3fpKIvxZv7QTDh8DAtdG8DzxdZFGeCMYJjdnoQikZFk0b4kW13MKiBkLskWoc8Q==",
                     -94796012
                  ),
                  var8,
                  var10,
                  var12,
                  var14,
                  var18,
                  var16
               )
            );
         }

         if (this.ticks > 40 && this.ticks < 190) {
            Recovered_3g var25 = var4.getPearlTracker();
            String var27 = S.d("OUxiNjAMIu3+7nq2KeM=", 1629253303)
               + var25.getPearlsSeen()
               + S.d("eOjxMeTo5x3yjECRr9oYqg==", -1475816772)
               + var25.getTargetId()
               + (
                  var25.getTargetId() == -1
                     ? S.d("71ZdVoeZUrRCGRGkyITusw==", -683207830) + var25.getLastReject()
                     : S.d("iw73ftpSiM0a5lLlFGDKcRlv", 248749875) + var25.getTargetThrower() + S.d("qOHMKVGFU3HIqmrs", -1725215922) + var4.getGate()
               );
            String var28 = var27.replaceAll(S.d("vG4PT3FFKuxHmHodbtEaWA==", 1618218364), S.d("Lt4=", -614509436));
            if (!var28.equals(this.apLast)) {
               this.apLast = var28;
               this.apLog.append(S.d("TnI=", 1861858214)).append(this.ticks).append(S.d("c2+6Xw==", -580972017)).append(var27).append('\n');
            }
         }

         if (this.ticks == 190) {
            Files.write(
               new File(var1.v, S.d("6BQvqIzrSxcb340uJB4UoYT5g628g76oYqk=", 1981618692)).toPath(),
               this.apLog.toString().getBytes(S.d("E7MRaFrbrGRz7A==", -330076168))
            );
            var3.setEnabled(this.apWasOn);
            auk var26 = var5.b(S.d("hSzfpcC78RHZsUmQ63g=", -734106393));
            if (var26 != null) {
               var5.k(var26);
            }

            var1.m();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.m();
      }
   }

   @SubscribeEvent
   public void onDropdownFrame(TickEvent.RenderTickEvent var1) {
      if (this.ddCounting && var1.phase == TickEvent.Phase.END) {
         this.ddFrames++;
      }
   }

   private void ddMouseAt(ave var1, float var2, float var3) throws Exception {
      float var4 = new avr(var1).e() * (Float)field(this.ddGui, S.d("n50ZEd795jwaVDDGCMs=", -1871719175));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.e - 1 - Math.round(var3 * var4));
   }

   private Tab.Module ddModule(String var1) {
      for (Tab var3 : ClickGui.allTabs()) {
         for (Tab.Module var5 : var3.modules) {
            if (var5.name.equals(var1)) {
               return var5;
            }
         }
      }

      this.ddLog.append(S.d("Y3MA0vO/HMbyf2mfWs9uM/QPruI=", -2113311247)).append(var1).append('\n');
      return null;
   }

   private void ddShot(ave var1, String var2) {
      avj.a(var1.v, var2, var1.d, var1.e, var1.b());
   }

   private static Object ddStatic(String var0) throws Exception {
      Field var1 = DropdownGui.class.getDeclaredField(var0);
      var1.setAccessible(true);
      return var1.get(null);
   }

   private List<Object[]> ddRows() throws Exception {
      ArrayList var1 = new ArrayList();

      for (Object var3 : (List)field(this.ddGui, S.d("/PkwmqgN9nY=", -1539157584))) {
         var1.add(
            new Object[]{
               var3,
               field(var3, S.d("K61xNjfiajIyLq0S", 1086113908)),
               field(var3, S.d("cbxsl2ms2WElYpJKlb4=", 349900969)),
               field(var3, S.d("Py8JvX87EjQ=", -1967956352))
            }
         );
      }

      return var1;
   }

   private void dropdownTest(ave var1) {
      try {
         Profiles var2 = Snowy.instance.getProfiles();
         GuiConfig var3 = Snowy.instance.getGuiConfig();
         if (this.ticks == 5) {
            var1.t.z = false;
            this.ddInputPasses = 0;
            this.ddFrames = 0;
            this.ddCounting = true;
            var1.a(new axu() {
               public void p() throws IOException {
                  ShotTour.this.ddInputPasses++;
                  super.p();
               }

               public void a(int var1, int var2x, float var3x) {
                  this.c();
               }
            });
         }

         if (this.ticks == 45) {
            this.ddCounting = false;
            this.ddLog
               .append(
                  String.format(
                     S.d(
                        "nmdSX6sWnTTTbesfTZ63To1HQKiYPYzNNsq8whl53+s9Sd+DKcb/AV7tlc5T06F29GV/mC6R6VNFeoRAZS8/vYu+leXBrsy7i/pamiunwP40Go3z2N7ODMJgcnw+P5TRXGL2EQm6J0a/fxkzHq83EDNkB0zyrIlyVXuXy3tU8zW4ehZc0HGasUAHR8amhsAqlDrOuDkEErxbvU+Zv41FuiaNm+CJjlZBjDaqGsWpIBlBxPBTBvsMRjRln8E=",
                        1587916742
                     ),
                     this.ddInputPasses,
                     this.ddFrames
                  )
               );
            var3.styleProp().set(S.d("xhwE6qoJhwJKohlnlt+cew==", 2064875661));
            var2.delete(S.d("2OLXTLsP9xxx3IlXBvSuq/yXdiLwdbSV6Ug5HJiQgU7/xZB3", 1228468938));
            this.ddLog
               .append(S.d("0JOYTWvZitn7PN2Sqct8sg==", 479549415))
               .append(var2.create(S.d("a2UnlmMXFiS40GcBPq3DAURybspt81kNFnZzc2Cp86O+VtRx", -2020837356)))
               .append('\n');
            this.ddLog
               .append(S.d("2riuGVz42zRfIihz", -1524061124))
               .append(var2.load(S.d("oTADnTXnkNBnJ81UPe2Y27q1HILFJohMbwsaJmONcETmjaf3", 1996166091)))
               .append('\n');
            this.ddLog
               .append(S.d("El7AlWj73isuBht7lYVHctXnmEm2waB9ouN+QAGtGyqTrx+D", -1775851774))
               .append(var3.style())
               .append(S.d("ixo+YyXo/JW4cMDrzlblIFziI70EhjBH", 781583115));
            if (!ClickGui.isFavorite(S.d("coULaqg5JdFXWTKuNfEXL43CntM=", 876141461))) {
               ClickGui.toggleFavorite(S.d("k/oGxg12MfHdy/18LkH368UfqNE=", -1963943981));
            }

            Method var4 = ClickGui.class.getDeclaredMethod(S.d("fKO/QBfO1iSr4v/o81JYg76waXSaBJQapX7Wmd9z+e2Wow==", -425150158));
            var4.setAccessible(true);
            var4.invoke(null);
            this.ddGui = (DropdownGui)var1.m;
            ((Map)ddStatic(S.d("TirbArw2uQc=", 1240276931))).put(S.d("o/OPWihFZ04MBk4J", 2097493055), 330);
            ((Map)ddStatic(S.d("H+odMQDamV8=", -197727503))).put(S.d("9ZH07Asmp/AhOw3e", 1538127490), 150);
            List var5 = (List)ddStatic(S.d("G/u4eRpzCCeadw==", -1310765740));
            var5.remove(S.d("6R6wwmxWGVm6fFUF", 1646809650));
            var5.add(S.d("vtZ5aGUx3Wxopq9o", 1291685016));
            Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
         }

         if (this.ticks == 65) {
            this.ddShot(var1, S.d("wJ8MYnyk6LVYKcVYKnTq9VPvXir6YrFNw9KYdaSVc8fc+ql2szgDi5oDcKY=", -1942906358));
            this.ddLog.append(S.d("q0u4tA8GcvXS2EfBiddFmQ==", -627198621)).append(field(this.ddGui, S.d("NmiBScDYZUe1CNYV6aA=", 617738433))).append('\n');
            Set var13 = (Set)ddStatic(S.d("yh7gf5F+n0rO+pNl", 469147209));

            for (String var8 : new String[]{
               S.d("66TzQh/PnSWZOuyRSPk9tRFZBgnygB2wE7VxGKEK6G6tsA==", 2074750104),
               S.d("rUEoPu1LKcxKExiP0Or35uq78UNE855sysb0LDYDNTc=", -1535460353),
               S.d("aa4VFoXVcHzartuFAUxw3kFNvjhSQ55blOIOfg==", -844783653),
               S.d("ZKCjozD6HvoLf1/D/m+CAhdoKnaEqn5PT9k6qASb", -1531631214),
               S.d("KzQSzE7WSbJPpa1qFeXvStexmVs=", 435586444)
            }) {
               var13.add(var8);
            }

            Setting var18 = this.ddModule(S.d("CV7+eHnxKztlKwvZiY8=", 1288714413)).sections.get(0).settings.get(0);
            Field var24 = var18.getClass().getDeclaredField(S.d("y4EeI8MIVngvmh2QGPUu+w==", -1938224755));
            var24.setAccessible(true);
            var24.set(var18, true);
            Field var30 = var18.getClass().getDeclaredField(S.d("ra254yuSw3m0krqg", 735400246));
            var30.setAccessible(true);
            var30.set(var18, S.d("rVr2YfhOLBHkKdJmEzBZF0bpOrm4/Ma/vWeqOw==", -660638205));
            Tab.Module var33 = this.ddModule(S.d("LWqcY/YxlE2IspIh98LY9Q==", -135811903));
            int var9 = 0;

            for (Tab.Section var11 : var33.sections) {
               var11.open = var11.sub == null && var9++ < 2;
            }
         }

         if (this.ticks == 85) {
            this.ddShot(var1, S.d("qx7lJz8wurXDcmtHdHa2GMBYecD3GnSpEp9U4iQzGWt3ztZuqeVv/ocT99ckQg==", -26047542));
            Object[] var14 = null;

            for (Object[] var25 : this.ddRows()) {
               if (var25[2] instanceof Setting.Mode && S.d("5WNVpmZAcSqQM2By6JHrBA==", 148496813).equals(((Setting)var25[2]).label)) {
                  var14 = var25;
               }
            }

            if (var14 == null) {
               for (Object[] var26 : this.ddRows()) {
                  if (var26[2] instanceof Setting.Mode && S.d("KoFGAPPtlvg=", 417759798).equals(((Setting)var26[2]).label) && var14 == null) {
                     var14 = var26;
                  }
               }
            }

            if (var14 != null) {
               Setting.Mode var21 = (Setting.Mode)var14[2];
               int var27 = (Integer)field(var14[0], S.d("k0o=", 1744767727));
               int var31 = (Integer)field(var14[0], S.d("xCE=", -1160697234));
               int var34 = var27 + 6 + Math.round((var21.box[0] + var21.box[2] / 2.0F) * 0.62F);
               int var35 = var31 + Math.round((var21.box[1] + var21.box[3] / 2.0F) * 0.62F);
               Method var36 = DropdownGui.class
                  .getDeclaredMethod(S.d("KrOMN3hnwiYj3TnKdYpuqKUZbH4B8/yl", -831654706), var14[0].getClass(), int.class, int.class, int.class);
               var36.setAccessible(true);
               var36.invoke(this.ddGui, var14[0], var34, var35, 0);
               this.ddLog
                  .append(S.d("Gc7G2aphUtqV4jTZr7k5+KwnxMnmyLymGE2KIyUV", 1253854500))
                  .append(var21.label)
                  .append(S.d("OZd15w==", 68805665))
                  .append(var21.options().length)
                  .append(S.d("d320fynVP/m4LYtCktxg2dTzsqwax/kT54e+w6XYJAU=", 1404247424))
                  .append(field(this.ddGui, S.d("sW1rIzLrqjs+9fDDmJa2Og==", 561028298)) != null)
                  .append('\n');
               float[] var37 = (float[])field(this.ddGui, S.d("C2DrfGKIXFLe6ev8oIw=", 692034159));
               this.ddMouseAt(var1, var37[0] + 10.0F, var37[1] + var37[3] + 12.0F);
            }
         }

         if (this.ticks == 100) {
            this.ddShot(var1, S.d("mwkC5+8P5qKuN2OdY5VdBZ9zxXcDO/WHgDWqqU2e3EKR3YwlrRE00Mc7ZkUP6DMa", 737676682));
            Field var15 = DropdownGui.class.getDeclaredField(S.d("URjHjx2PMPFiIDWjMJ28uQ==", 566263735));
            var15.setAccessible(true);
            var15.set(this.ddGui, null);

            for (Object[] var28 : this.ddRows()) {
               if (var28[1] instanceof Tab.Module && S.d("Cq3z0jdwUstEeSfKneu1Xg==", 589023836).equals(((Tab.Module)var28[1]).name)) {
                  this.ddMouseAt(var1, (Integer)field(var28[0], S.d("Ans=", 806357635)) + 30, (Integer)field(var28[0], S.d("80M=", 713561082)) + 7);
                  this.ddLog.append(S.d("HJDeNBy2VkQkKxfLGSunA+setSF5KnTFYQlX/saIWZe40N4Vr6Ryfw==", 2079580479));
               }
            }
         }

         if (this.ticks == 115) {
            this.ddShot(var1, S.d("oY1eL7m1SxOLnePkVll4FI3sia+vKiUPWvFmJoCN/m1BKyNmOLXYTmqNs0U=", -1443438018));
            Map var16 = (Map)ddStatic(S.d("nv5X2YH0me7eugsK", 734917885));
            Map var23 = (Map)field(this.ddGui, S.d("RwOy9CMoAJH4dGwF/ZWpiz36", -1497558925));

            for (Entry var32 : var23.entrySet()) {
               this.ddLog
                  .append(S.d("ViamtxUU/2DvRs4v51PbEsy4ZN8=", 806535868))
                  .append((String)var32.getKey())
                  .append(' ')
                  .append(var32.getValue())
                  .append('\n');
               if ((Float)var32.getValue() > 0.0F) {
                  var16.put(var32.getKey(), (Float)var32.getValue() / 2.0F);
               }
            }

            Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
         }

         if (this.ticks == 125) {
            this.ddShot(var1, S.d("YHbsxPhEc66vzk7a+GRZRHta9DZGnxcI0xi8mXpUaSENZSXcuxcV0DzzdJRtgw==", -1420249634));
            var1.a(null);
            this.ddLog.append(S.d("atL+mj3GeNGM5Ys6DeK2npLwalGpOzFAJOSKbw==", 1238566217)).append(var3.dropdownLayoutProp().getString()).append('\n');
            ((Map)ddStatic(S.d("zu6kXMe5Ue8gpbn7", -787172867))).clear();
            ((Map)ddStatic(S.d("OMg2PMfN3QU=", 956578959))).clear();
            ((Map)ddStatic(S.d("2uZFG0ILiA8=", -482094255))).clear();
            ((List)ddStatic(S.d("X3BkfEZW0+VqGA==", -842695283))).clear();
            var3.dropdownLayoutProp().set("");
            ClickGui.toggleFavorite(S.d("8JYDCJHkuQkE2tko+jwjZONtt+o=", 1670615222));
            var2.delete(S.d("o9ia8iOwuBC3NLxmj+VBGffjLUQZ7+eGygHsupFySnHb1uM2", 1582585431));
            var3.styleProp().set(S.d("I5pm8QmqadRyHmBg", -442277753));
            ((Set)ddStatic(S.d("chl1qWjkWDNi3R9z", 1096958917))).clear();
            ClickGui.markDirty();
            ClickGui.persist();
            Files.write(
               new File(var1.v, S.d("iMwbqzCRbdVF/Tdmry7zrTR11Jz+rc6h", -674554324)).toPath(),
               this.ddLog.toString().getBytes(S.d("c1kmBP2qASnWWQ==", -266939718))
            );
            var1.m();
         }
      } catch (Exception var12) {
         var12.printStackTrace();
         var1.m();
      }
   }

   private void configTest(ave var1) {
      Snowy var2 = Snowy.instance;
      Profiles var3 = var2.getProfiles();
      Recovered_3y var4 = var2.getOverlayManager();
      Property var5 = var2.getEntityDistanceConfig().getEnabledProp();
      bew var6 = var1.h;
      if (this.ticks == 3) {
         var1.t.z = false;
         if (var4.isOverlayVisible()) {
            var4.toggleOverlayVisible();
         }

         var5.set(false);
         var2.getEntityDistanceConfig().sync();
         var3.delete(S.d("AMyb8CvVJfk=", -1315048000));
         this.cfgLog.append(S.d("hxKDKC6jU8uFZYLUDkUqmw==", -1711792850)).append(var3.create(S.d("XxHYw1NcK/w=", -1948399889))).append('\n');
         var4.toggleOverlayVisible();
         var5.set(true);
         var2.getEntityDistanceConfig().sync();
         this.cfgLog
            .append(S.d("xuxPv5sTwZ44edNemty3zWmF+uStJjgyv+edoXXxJqH63k6mV8wXDR2M", -1941671068))
            .append(var4.isOverlayVisible())
            .append(S.d("G118SR2jepG2uWa3D6O1l8MF+cg=", -1323881665))
            .append(n.enabled)
            .append('\n');
         this.cfgLog.append(S.d("DZfbJINWfzDgI9dQ", 567327720)).append(var3.load(S.d("ewruPlRxHls=", 1370167648))).append('\n');
         this.cfgLog
            .append(S.d("/d2VjD0udg682D7DEi+PFjGiTYvKRV908oOsSAkGzjHGY0nZ1VhhQw==", 1658452303))
            .append(var4.isOverlayVisible())
            .append(S.d("FAYJbh0ZbVuuSb0llS5tPvPVRbI=", -892350916))
            .append(n.enabled)
            .append(S.d("bdHLsIsc9HsrnbFdZXyAUjzQS6kbKMbOzs/Mgg==", -2006285610));
         var6.e(S.d("7YzdLAYP32WUcd73EacPsC1w", -1953036849));
         var6.e(S.d("yMHBFI93h1SewUn96pXiHlVeoMfKSa2Dop64Vm8D+vo4OzYd8LBuEiP4bko=", -458201787));
         var6.e(S.d("r3RcBj7cBWo6uucpI63zYOSR3/jWruTvQBjVf9/NrWw=", 270528798));
      }

      if (this.ticks == 8) {
         var6.bi.c = 0;
         var2.getRankBegger().enabledProp().set(true);
      }

      if (this.ticks == 11) {
         this.cfgLog
            .append(S.d("EuWFceebnNBs6J/kbP2caP56no6Lf+sa6GRnJZVfnQrZPB++", 221258696))
            .append(var6.bi.c)
            .append(S.d("mHIk/tbExLsGybr2fvsf2fO3", 1442614213))
            .append(var6.bi.h())
            .append(S.d("IqrH1rXmckheo1yGaNly29RwtDpgiNXDyRpIq1mONVI4Ko3d5WE=", 310000802));
         var2.getRankBegger().enabledProp().set(false);

         try {
            Method var7 = ClickGui.class.getDeclaredMethod(S.d("uzMZcYFHdhVcH9W9YDsv9JmzqX54piMjNVlW1e1eXRhdAw==", 1195723497));
            var7.setAccessible(true);
            var7.invoke(null);
         } catch (Exception var18) {
            this.cfgLog.append(S.d("dzmRaihrOlTMnwjkb8vmOewkPY5no+OK7D0IAdCHzDM=", 1669954524)).append(var18).append('\n');
         }

         ModernGui.showPage(S.d("vnWfvSQAUSqVkEL+", -1400018787), S.d("3DuhueJfbxn0fAARKys=", -1513499042));
         var1.a(new ModernGui());
         Mouse.setCursorPosition(var1.d - 4, var1.e - 4);
      }

      if (this.ticks == 35) {
         File var20 = new File(
            new File(var1.v, S.d("/CV1L44uNi4YReD3kgcyqjVhPZDn3g==", -2081187339)), S.d("S9WX5M9wM0Zwz3aM8raIYkjkEwUQeK+eA2291ZCO", 1995657760)
         );
         var20.delete();
         avj.a(var1.v, S.d("QR27C5itkA/gqStnRY/cFD7lIOTr8PsLDidQHeTK", 887462745), var1.d, var1.e, var1.b());

         try {
            BufferedImage var8 = ImageIO.read(var20);
            int var9 = -1;
            int var10 = -1;

            for (int var11 = 0; var11 < var8.getHeight(); var11++) {
               for (int var12 = var8.getWidth() / 2; var12 < var8.getWidth(); var12++) {
                  int var13 = var8.getRGB(var12, var11);
                  int var14 = var13 >> 16 & 0xFF;
                  int var15 = var13 >> 8 & 0xFF;
                  int var16 = var13 & 0xFF;
                  if (var14 > 230 && var15 > 60 && var15 < 110 && var16 > 60 && var16 < 110) {
                     var9 = var12;
                     var10 = var11;
                  }
               }
            }

            this.cfgLog.append(S.d("Ib/Yx4pu3nE2b4TjCncpeSLAROI4Jo1J4WSo0P72", 968946763)).append(var9).append(',').append(var10).append('\n');
            if (var9 >= 0) {
               Mouse.setCursorPosition(var9, var1.e - 1 - var10);
            }
         } catch (Exception var19) {
            this.cfgLog.append(S.d("TlgUizE0lppmGOmpGx8zqY6gRVaOydrXeCw=", -2139357728)).append(var19).append('\n');
         }
      }

      if (this.ticks == 60) {
         avj.a(var1.v, S.d("WHxTu7wwahdTvamfTTHNDT7Qivf3hOAGpvvkfu9J", 1082252412), var1.d, var1.e, var1.b());
         this.cfgLog.append(S.d("IFiPpItX4xiVTp8T", -1531784782)).append(Setting.hoverHint).append('\n');
      }

      if (this.ticks == 62) {
         var1.a(null);
         this.cfgLog.append(S.d("vCyn8FH5vab+k7uUNMkkUQ==", 474623130)).append(var3.delete(S.d("zWOvSAJaCRA=", 96173253))).append('\n');

         try {
            Files.write(new File(var1.v, S.d("L1/tXq1ZFosacdsyr9I=", 923545295)).toPath(), this.cfgLog.toString().getBytes(S.d("8mYOJxuFFaxtBQ==", 926749296)));
         } catch (IOException var17) {
            var17.printStackTrace();
         }

         var1.m();
      }
   }

   private void autoToolTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.clutchX;
      int var4 = this.clutchZ;
      int var5 = this.nukerY;
      Mod var6 = null;

      for (Mod var8 : Mods.all()) {
         if (S.d("bZJPNgQosgStZ/2tG3TDn7sS", -4135005).equals(var8.name)) {
            var6 = var8;
         }
      }

      Property var11 = null;

      for (Mod.Option var9 : var6.options()) {
         if (S.d("T5cSpaABAUvhx6mTHkSdQw==", 1716529069).equals(var9.prop.getName())) {
            var11 = var9.prop;
         }
      }

      if (this.ticks == 20) {
         var1.t.z = false;
         var3 = this.clutchX = ns.c(var2.s);
         var4 = this.clutchZ = ns.c(var2.u);
         var5 = this.nukerY = 60;
         var2.e(S.d("02FCs3uvzqr+EJoFede8QP+1GdNzVg==", -1233323945));
         var2.e(S.d("tQ3QR+l1zviwenuTMjEF12lF", -2061551364));
         var2.e(S.d("HC1KbFfHyltfE+5JoGDYlvsaojP3r0lhBxY1fonMRvrqT4d7GIe6z1FJlVQ=", -671812124));
         var2.e(S.d("nHNyOggs8HdTWiXocWP1UzJ+QuRUmq9ROM4uAgzHln7JxkmH/5bBCrPAy67z9Pv7", -1785228731));
         var2.e(S.d("bvxQWjoYcBiqoDXnYmMpZKz6AtEsWYjaGSeesxGY", -609799339));
         var2.e(
            String.format(
               S.d("LPi/fXRq+oD0NjXNB86Y+L14cpHAhRvZ2vNua4ZTYFqsu3IfJFrOglI3N4B8Ojl5AOGwaKO6", 1456674355),
               var3 - 2,
               var5,
               var4 - 2,
               var3 + 4,
               var5 + 3,
               var4 + 2
            )
         );
         var2.e(
            String.format(
               S.d("fejyyvrOzfkO1dyxV3Yw4GcvbUsNAn8iKMokmT1eSYPM5GjyHnHwRv0yk0TPPk/N06TPGBQ/hOiFfA==", -2134703542),
               var3 - 2,
               var5 - 1,
               var4 - 2,
               var3 + 4,
               var5 - 1,
               var4 + 2
            )
         );
         var2.e(String.format(S.d("KEN5GShdte7Msj+vg88p++oGokAKUcFbXby6QG4eF6WL2FEoMKG8ePw3zwuy1Otczn+OTp6T", 1542492625), var3 + 2, var5 + 1, var4));
         var2.e(String.format(S.d("yhbtWIFyvntmxTU2T4BEeYTCk4us3Sle8yUjw+0TC/oZiqAYGx68+prYE/vhwsz22GE=", 1992534768), var3, var5, var4));
      }

      if (this.ticks == 30) {
         var6.enabledProp().set(true);
         var11.set(true);
         var2.bi.c = 0;
      }

      if (this.ticks >= 32 && this.ticks < 60) {
         var1.w = true;
         avb.a(var1.t.ai.i(), true);
      }

      if (this.ticks == 42) {
         this.toolLog
            .append(S.d("3f4DE2cOA/JMVu+tneJa5SrMl03lUZANXTBBGMveMQor1AJJutcBgZ4CiDkgyw==", -794932612))
            .append(var2.bi.c)
            .append(S.d("OOuCIPtvEUqHJnIyFKQwXMkXXRlNp8ES24d5nmC5AFc=", -1605671761));
         var2.e(String.format(S.d("Gicd2OwYOxfTWCDmCOr7O0e0ncRvgU+GE01sabc5jc8fLejVIHVRVc+coRc3Bg==", 1927640928), var3 + 2, var5 + 1, var4));
      }

      if (this.ticks == 47) {
         this.toolLog
            .append(S.d("HVQHCwy5cbHuTjl2ydLjpi5f1H7+ocj5kRnU07avWKlbc651jVZ2+VqzuZQ0OQ==", -1180271783))
            .append(var2.bi.c)
            .append(S.d("yeMTxbWLURgL36xoVR55mf8j8f3zc+AMSvmZsA==", 162147612));
         var11.set(false);
      }

      if (this.ticks == 50) {
         this.toolLog
            .append(S.d("ITXr8qxnBtfjiwMrESi1zH5gFQhZmLts3yeYJb+QUl3DLBqK3kySsJcT+7oJm3iMdxbL7s3A", -1889199964))
            .append(var2.bi.c)
            .append(S.d("EZsALhnVnK0nZiGciPAW+Mo9mshJlk+s+mefVU+Yqjo=", 1015232833));
         avb.a(var1.t.ai.i(), false);
         var6.enabledProp().set(false);

         try {
            Files.write(
               new File(var1.v, S.d("huhUnU7z1Jf9ABHxR7Kq9Xxtgz9ICbTT", 1711927343)).toPath(),
               this.toolLog.toString().getBytes(S.d("9SKOiXE6V1i+OA==", -1042131768))
            );
         } catch (IOException var10) {
            var10.printStackTrace();
         }

         var1.m();
      }
   }

   private void bedBreakTest(ave var1) {
      bew var2 = var1.h;
      int var3 = ns.c(var2.s) + 2;
      int var4 = ns.c(var2.t);
      int var5 = ns.c(var2.u);
      if (this.ticks == 30) {
         var1.t.z = false;
         var2.e(S.d("q2Sdw2aqrYIC22LkLuyDs15np7YbPg==", -125641617));
         var2.e(String.format(S.d("M9k+ybrWqhEdXl5kKgiV9UK5rgolbfE2T9SNlhbp6HdCwjAmY5mGQWgv2K5AOG5H", 1416970165), var3, var4, var5));
         var2.e(String.format(S.d("xnl/H2ICYvU1gaMDKYk7ulBKAWjxeTHju+t10sOnL7JUv1zSyaxK3WQ7kB604PR5", 1581147429), var3, var4, var5 + 1));
         InboundPackets.watch(new InboundPackets.Watcher() {
            @Override
            public void seen(ff<?> var1) {
               SPacket var2x = Packets.received(var1);
               if (var2x instanceof S23) {
                  ShotTour.this.bedLog.append(S.d("RycxwYvu+gQ=", -481177666)).append(((S23)var2x).block).append('\n');
               } else if (var2x instanceof S22) {
                  ShotTour.this.bedLog.append(S.d("Mee2QzLUaT0=", 612288026)).append(((S22)var2x).blocks).append('\n');
               }
            }
         });
      }

      if (this.ticks == 50) {
         this.bedLog
            .append(S.d("0ROpcR2of/0UwSk+Qm0ikA==", 1339725179))
            .append(new Block(var3, var4, var5))
            .append(S.d("M19/K/cP", -1675838377))
            .append(new Block(var3, var4, var5 + 1))
            .append('\n');
         var1.c.b(new cj(var3, var4, var5), cq.b);
         this.bedLog.append(S.d("8uVvt+nZTU4RkuJQRdbVtRIVqcLjB62uHzoy+dWj35jfh+/ul0ZS/Q==", 1589954789)).append(new Block(var3, var4, var5)).append('\n');
      }

      if (this.ticks == 70) {
         try {
            Files.write(
               new File(var1.v, S.d("ZtW/lS55nkjrVzlJAm4CYSFKRUFqPx/E", 1566903522)).toPath(),
               this.bedLog.toString().getBytes(S.d("ATU77YuziCuOaQ==", -222918775))
            );
         } catch (IOException var7) {
            var7.printStackTrace();
         }

         var1.m();
      }
   }

   private void timerTick(ave var1) {
      if (this.ticks == 30) {
         var1.t.z = false;
         var1.h.e(S.d("Td5CyKH2BxZWsecQzt2OI44UHGQAWQ==", 303074846));
      }

      if (this.ticks == 40) {
         for (Mod var3 : Mods.all()) {
            if (S.d("0HhSHDBthzP83w==", 1654003734).equals(var3.name)) {
               setOpt(S.d("CvIs301oUlTFaQ==", 777372200), S.d("UDozsK2wydNDsA==", -1323701260), S.d("6iXGyXCn", 93331662));
               var3.enabledProp().set(true);
            }
         }

         this.timerFrozenTicks = this.ticks;
         this.timerStep = 0;
         this.timerStepAt = System.currentTimeMillis() + 1500L;
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.timerStep >= 0 && System.currentTimeMillis() >= this.timerStepAt) {
         ave var2 = ave.A();
         String var3 = var2.m == null ? S.d("qZYCOAf8Gy4=", 1311564826) : var2.m.getClass().getSimpleName();
         this.timerLog
            .append(S.d("dJej91YVmgdtLg==", 1202603831))
            .append(this.timerStep)
            .append(S.d("wnWoeL3bNOk2oXeC2zdQtg==", -1496677890))
            .append(this.ticks)
            .append(S.d("YBLa3VA6oIiRMjJ14+VyZh84iTmdKbFJ", -446946120))
            .append(this.timerFrozenTicks)
            .append(S.d("xu2V7Xdw09Kdyh+q1qG5LaCt", 1210366217))
            .append(var3)
            .append('\n');
         switch (this.timerStep) {
            case 0:
               typeKey(18, 'e');
               break;
            case 1:
               typeKey(1, '\u0000');
               break;
            case 2:
               typeKey(20, 't');
               break;
            case 3:
               typeKey(35, 'h');
               typeKey(23, 'i');
               typeKey(28, '\r');
               break;
            default:
               this.timerLog.append(S.d("M2rh3wzIB7haYNKg", 848009075)).append(var2.q.d().c()).append('\n');

               try {
                  Files.write(
                     new File(var2.v, S.d("jOEGlXNxzOMJWlLCtsgDohY5", -1138679297)).toPath(),
                     this.timerLog.toString().getBytes(S.d("VKBti0ev509xZA==", 813109177))
                  );
               } catch (IOException var6) {
                  var6.printStackTrace();
               }

               this.timerStep = -1;

               for (Mod var5 : Mods.all()) {
                  if (S.d("vY2/pSsaqGwuFg==", 2002862385).equals(var5.name)) {
                     var5.enabledProp().set(false);
                     setOpt(S.d("0Ipgbdc0t5LbjQ==", 1716793156), S.d("o/gzK9oei/cJyw==", -168742536), S.d("8NcCZBF9", -932478529));
                  }
               }

               var2.m();
               return;
         }

         this.timerStep++;
         this.timerStepAt = System.currentTimeMillis() + 600L;
      }
   }

   private static void typeKey(int var0, char var1) {
      try {
         Field var2 = Keyboard.class.getDeclaredField(S.d("8vQ/q9E7AO4mH9d2ho4YCxPAIzY=", 1795533130));
         var2.setAccessible(true);
         ByteBuffer var3 = (ByteBuffer)var2.get(null);
         int var4 = var3.position();
         int var5 = var3.limit();
         ((Buffer)var3).limit(var3.capacity());
         ((Buffer)var3).position(var5);

         for (int var6 = 1; var6 >= 0; var6--) {
            var3.putInt(var0).put((byte)var6).putInt(var6 == 1 ? var1 : '\u0000').putLong(System.nanoTime()).put((byte)0);
         }

         int var8 = var3.position();
         ((Buffer)var3).position(var4);
         ((Buffer)var3).limit(var8);
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   private void judge(ave var1, bew var2) {
      HashMap var3 = new HashMap();
      int var4 = ns.c(var2.s);
      int var5 = ns.c(var2.t);
      int var6 = ns.c(var2.u);

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -5; var8 <= 2; var8++) {
            for (int var9 = -6; var9 <= 6; var9++) {
               cj var10 = new cj(var4 + var7, var5 + var8, var6 + var9);
               boolean var11 = var1.f.p(var10).c() == afi.L;
               var3.put(var10, var11);
               Boolean var12 = this.judgeSeen.get(var10);
               if (!var11 && var12 != null && var12) {
                  this.bridgeLog
                     .append(
                        String.format(S.d("cG33XzYPxBD/3bDyypAxHujhgFYFVSS34t7WszVWI5f73n7i4NA2Qu4THT/jZ8Ccsq8E3l+pmwMbUQ==", 1225027133), this.ticks, var10)
                     );
               }

               if (var11 && var12 != null && !var12) {
                  if (var10.equals(this.judgeSpot)) {
                     this.judgeOk++;
                     double var13 = edgeMargin(this.judgeHit);
                     this.judgeMargin = Math.min(this.judgeMargin, var13);
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("+3rviG/XMYODb8s7DgAiC9003KqZckhnVfDbCbJHei/lxlPIQ0YEy9BnSzBEBYtJBB+crVbaSXB5F2+CZAoOKMpRA32Hu0yotlM=", -412433305),
                              this.ticks,
                              var10,
                              var13
                           )
                        );
                  } else {
                     this.judgeBad++;
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("3Y7WYmG4S+edGj018gZ723Qr+8dLv9MTFBicwfmjdAQ06zm8yDhUiMeOdYmPjKk8W1/emc6IrR3E+xHpAWT3uqFGiElf+jHr", 703982987),
                              this.ticks,
                              var10,
                              this.judgeSpot
                           )
                        );
                  }

                  auh var21 = this.judgeEye == null
                     ? null
                     : look(var1, this.judgeEye, RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch());
                  if (var21 == null || var21.a != auh.a.b || !var10.equals(var21.a())) {
                     this.judgeNextBad++;
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("VhXvJ+Rs3uHQ3OI4PqNfDo9352nmsqt5G/Uoj7wPE9xLuRohV+/Df98D2RHUdmNmoVXtK7SLyYry3yYTok0=", 889295853), this.ticks, var10
                           )
                        );
                  }
               }
            }
         }
      }

      this.judgeSeen = var3;
      int var15 = s.sameLookAgain();
      if (var15 != this.judgeSame) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("gyB8tMe4PmhCMOu3dcfEAlGQxd66dWi5bJ0ln/aJDApWzJO0WsQc/TLiuSH/7Oa5tr4/mnszaBAgcK/TXjU=", 651982720), this.ticks, var15 - this.judgeSame
               )
            );
         this.judgeSame = var15;
      }

      RotationManager var16 = RotationManager.get();
      float var17 = var16.getSentYaw();
      float var18 = var16.getSentPitch();
      aui var19 = var2.e(1.0F);
      this.judgeEye = var19;
      auh var20 = look(var1, var19, var17, var18);
      this.judgeHit = var20;
      this.judgeSpot = var20 != null && var20.a == auh.a.b ? var20.a().a(var20.b) : null;
   }

   private static auh look(ave var0, aui var1, float var2, float var3) {
      float var4 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -ns.b(-var3 * (float) (Math.PI / 180.0));
      float var7 = ns.a(-var3 * (float) (Math.PI / 180.0));
      return var0.f.a(var1, var1.b(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5));
   }

   private static double edgeMargin(auh var0) {
      if (var0 != null && var0.a() != null) {
         double var1 = var0.c.a - var0.a().n();
         double var3 = var0.c.b - var0.a().o();
         double var5 = var0.c.c - var0.a().p();
         double var7;
         double var9;
         switch (var0.b.k()) {
            case a:
               var7 = var3;
               var9 = var5;
               break;
            case b:
               var7 = var1;
               var9 = var5;
               break;
            default:
               var7 = var1;
               var9 = var3;
         }

         return Math.min(Math.min(var7, 1.0 - var7), Math.min(var9, 1.0 - var9));
      } else {
         return 0.0;
      }
   }

   private void judgeReport(String var1) {
      this.bridgeLog
         .append(
            String.format(
               S.d(
                  "nMk8uw/SXaYpmzkmEyAXDl/NaB/dF3VIInKi20oNrNy5cgPUTiJEzBAs/Ru+9T32B0/9DwMuDiILluIr84D9noEnqr3S+1JzrVcGyJHED9i7GVwTIOGMRpTj3ih3Jap9t9a59xGL",
                  -219349028
               ),
               var1,
               this.judgeOk,
               this.judgeBad,
               this.judgeNextBad,
               this.judgeMargin
            )
         );
      int var2 = s.placements();
      int var3 = s.turnedAfterPlacement();
      int var4 = s.serverMisses();
      int var5 = s.sameLookAgain();
      int var6 = s.restored();
      this.bridgeLog
         .append(
            String.format(
               S.d(
                  "5ZNY6V4iaTRBUfFMNynvCLXA61ElWJFTj9tBaIjyFXNfnrF3K3TMqJCxJ6LUkx3W1UwLl90Av1/DOsDTsgxbQXzHhP9ZyArOBFXQXh/eEz4Du2MHaE5yQfK/ofrou+1es25LtG7XxkcxhTpoK3Wve81BNIeM1PPtLxJTetCN8Y/9j+wCDd6jsx1DKThU98FD4idVLPUqj4wtznGUwCl6LqqSLz+C1B14SljYDIlZtXb5rPZO1hA=",
                  1134135735
               ),
               var1,
               var2 - this.wirePlaced,
               var3 - this.wireTurned,
               var4 - this.wireMisses,
               var5 - this.wireSame,
               var6 - this.wireRestored
            )
         );
      this.wireSame = var5;
      this.wireRestored = var6;
      this.wirePlaced = var2;
      this.wireTurned = var3;
      this.wireMisses = var4;
      this.judgeMargin = 1.0;
      this.judgeOk = 0;
      this.judgeBad = 0;
      this.judgeNextBad = 0;
      this.judgeEye = null;
      this.judgeSeen.clear();
      this.judgeSpot = null;
   }

   private static int wool(bew var0) {
      int var1 = 0;

      for (zx var5 : var0.bi.a) {
         if (var5 != null && var5.b() instanceof yo) {
            var1 += var5.b;
         }
      }

      return var1;
   }

   private static void setOpt(String var0, String var1, Object var2) {
      for (Mod var4 : Mods.all()) {
         for (Mod.Option var6 : var4.options()) {
            if (var0.equals(var4.name) && var1.equals(var6.prop.getName())) {
               if (var2 instanceof Boolean) {
                  var6.prop.set((Boolean)var2);
               } else if (var2 instanceof Integer) {
                  var6.prop.set((Integer)var2);
               } else {
                  var6.prop.set(String.valueOf(var2));
               }
            }
         }
      }
   }

   private static void setMod(String var0, boolean var1) {
      for (Mod var3 : Mods.all()) {
         if (var0.equals(var3.name)) {
            var3.enabledProp().set(var1);
         }
      }
   }

   private void bridgingTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      avh var4 = var1.t;
      var4.z = false;
      var1.w = true;
      boolean var5 = var3 > 40 && var3 < 110 || var3 > 140 && var3 < 190 || var3 > 345 && var3 < 405;
      boolean var6 = var3 > 250 && var3 < 330 || var3 > 415 && var3 < 475;
      if (var5 || var6 || var3 > 210 && var3 < 230) {
         avb.a(var4.aa.i(), var5);
         avb.a(var4.Y.i(), var6);
         avb.a(var4.ae.i(), var3 > 250 && var3 < 330);
         avb.a(var4.ag.i(), var3 > 210 && var3 < 230);
      }

      int var7 = this.clutchX;
      int var8 = this.clutchZ;
      int var9 = this.nukerY;
      if (var3 == 20) {
         var7 = this.clutchX = ns.c(var2.s);
         var8 = this.clutchZ = ns.c(var2.u);
         var9 = this.nukerY = 70;
         var2.e(S.d("xZPAWDEgXNovYspwo7QOHcBJbfmeXw==", 1068847175));
         var2.e(S.d("MoYdoZva+DLhD54FnIhkTIvy", 945894495));
         var2.e(S.d("nvzrEudhvyI8sooXdJBMpYDn/SmFv2V6K0eEVzpBYw2LhxeXSX8=", 1745064396));
         var2.e(S.d("vDmVO+RW3/oPakxB4YWAx7oyW94ZtWUI6enipNkAl+96SVdc8RU=", 1134874107));
         var2.e(
            String.format(
               S.d("7H8nD67TyxWPVwGJdbrCFKnnwY6bxXCLo4uzEqlAEApfAh7TC9AtOUV82hgDe0NOfQhCk5Ip", -2129246199),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 + 3,
               var9 + 4,
               var8 + 3
            )
         );
         var2.e(
            String.format(
               S.d("gA8vBAXEOpR8WxTdNifLCRvuZA4LAhZx6irPKwW5pJarMrk1yOWqfKyiuTwBwY9gtt2n5XGfL5diSQ==", 412638534),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.e(String.format(S.d("gWI926wXJywPoLvDFW1sGDBcAldvxAxUNVzZsL4peHtjubr+9F9YNhw8mVJx76r3i2tCLw==", -1255976412), var7, var9, var8));
      }

      if (var3 == 40) {
         this.woolBefore = wool(var2);
         setOpt(S.d("JEUbHhFFGwC72joU/joEOQ==", 346685611), S.d("Iw3rEZQeh3M=", -1227368286), S.d("V1SGO15YzsCdgSFm4dHbNi4o", 1770106073));
         setOpt(S.d("ti4d5lOFY6H/U543beuNDQ==", -1335402207), S.d("PwhLGfVCvxiEbhWn", 213162115), false);
         setOpt(S.d("2HoLIIDDQ6eZ+Yx388scag==", 246156208), S.d("NniX1REO/u0uCw==", 1078829401), false);
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         setMod(S.d("fsfSY+VQdT0cF9nBFArtJg==", -590260514), true);
         avb.a(var4.aa.i(), true);
      }

      if (var3 >= 40 && var3 <= 110 || var3 >= 250 && var3 <= 330 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) {
         this.judge(var1, var2);
      }

      if ((var3 >= 40 && var3 <= 110 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) && var2.D) {
         this.safeStops++;
         this.bridgeLog
            .append(
               String.format(
                  S.d("0RHuN1J1hr+3pyi9Lvp31Mim2aTN0m1wt07B981oDpsSgqHQIn5QZeXnfeTVFdh9TxP0HHePrbx4Qx7lMjqZCh50vg1MDA==", 1221359271), var3, var2.s, var2.u
               )
            );
      }

      if (var3 == 110 || var3 == 405 || var3 == 475) {
         this.bridgeLog.append(String.format(S.d("tvAtaospJHgYqVMd23gQReaUg3qoj5l19qzwIbcxAOUMQoE7dEM=", -151854413), this.safeStops));
         this.safeStops = 0;
      }

      if (var3 == 110 || var3 == 330 || var3 == 405 || var3 == 475) {
         this.judgeReport(
            var3 == 110
               ? S.d("rLlqCa1q6j46DbXjGuyRMZxT", 1609855051)
               : (
                  var3 == 330
                     ? S.d("cM03XwgDi4tQxg==", -828090322)
                     : (var3 == 405 ? S.d("+cy9p5MFQQww5jV6w+HQNbdEi26LFg==", 1206140132) : S.d("+XIzji6sXOqIVXa1UGIWYXCeNVfga+KsiY60Jg==", -1234818557))
               )
         );
      }

      if (var3 > 40 && var3 <= 110) {
         RotationManager var10 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "uW6QDhyFncQ7HLmb5gV7+1xfUZhCzwurE39g42vHeurZACOT2ZgOYid8iI6rvHLyCLAVNqUy+mYXc/8VoMzw6DfQ4ug5SuozxXfuiny0kqqgA5LsFroLiRiLqPTcsF/uZrNp0yKz/xQ=",
                     1037439067
                  ),
                  var3,
                  var2.s,
                  var2.t,
                  var10.getSentYaw(),
                  var10.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 110) {
         avb.a(var4.aa.i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("1C1qV+NSW9IFU54RVaO2UK13NwlFzk96fhjwq0//nRkaSIfFya+kk6MZ+wloUPP+PTMD3VqfmjI=", -1029954389),
                  this.woolBefore - wool(var2),
                  var2.t < var9 - 0.5
               )
            );
         avj.a(var1.v, S.d("N6hc9vPpp1xxsZ4LlkVPGuIgxAlMVvovdh0Vd9thVujf2N/9", 375407675), var1.d, var1.e, var1.b());
         setMod(S.d("qq6fVZit9z2rvZOA0PNXow==", -272955644), false);
      }

      if (var3 == 130) {
         var2.e(
            String.format(
               S.d("ZZcqLWUUzfcCbmzgMImRh2a07D7OwePI0NJFOrSm7E6/AFcvP7gefOpIP2YNijvRvu3WDr6i", 1664515453),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 - 2,
               var9 + 4,
               var8 + 3
            )
         );
         var2.e(String.format(S.d("Z6zFgK7zSGCLJNu0ExzwyaLclGQEAfqGE+z9k0QxfHhQaUBwh+3APmZHREPm938LmrCHsw==", -834768370), var7, var9, var8));
      }

      if (var3 == 140) {
         setMod(S.d("nQPEFAuQuf625nnqumuZkoCpCoxpSG7nsvY=", 37222304), true);
         avb.a(var4.aa.i(), true);
      }

      if (var3 > 140 && var3 <= 190) {
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "hfPzRPMBkZldoBGXmJ6APr3FiSUCYgOs0uZZwGsjOyG0QFfRFmGZcot4xHqtE8BORmkgjHBEx6sSkTfeBGQrr/TRO48F580tQLk3GvLR7JgVSIiPxx2ymZ50whfmxbeF6x3VmVwU",
                     -267274857
                  ),
                  var3,
                  var2.s,
                  var2.t,
                  var4.ad.d(),
                  var2.av()
               )
            );
      }

      if (var3 == 190) {
         avb.a(var4.aa.i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("0COh6Rj3z5VfcZURa/1B8zKUAGUah3h18mGoB4gpCrLoYbazqGJcblHX8/9vS3BgrvvbudR6Hv02ukPkz+tUvw==", 1979161428),
                  var2.t < var9 - 0.5,
                  var7 - 1,
                  var2.s
               )
            );
         setMod(S.d("Y1y0LFnJxd4G5flYS+0WgP7GNAVJqC7aRG4=", 76949697), false);
      }

      if (var3 == 200) {
         var2.e(
            String.format(
               S.d("Ijk5JyRZE+QUrhR7QkZ9ClqU31P7Ev89RAywU/ZONlg7B7TVZjPSqWQKd3JaLTkWbLoDnzlx", -1484024066),
               var7 - 5,
               var9,
               var8 - 5,
               var7 + 5,
               var9 + 4,
               var8 + 5
            )
         );
         var2.e(
            String.format(
               S.d("KRXhtVgtIPQyYMboQcfNrG5Fu9vEIvJQqGrbfrZORmRbi9Reoh1QpQJZ7Zg5oXadPeK5j/h5qRWRRQ==", -677435181),
               var7 - 5,
               var9 - 1,
               var8 - 5,
               var7 + 5,
               var9 - 1,
               var8 + 5
            )
         );
         var2.e(String.format(S.d("OQJz48y4blWiYoYM7uOt/ULk6EcUrdQtrEfQxAJRyeXCFZDn7hxXqBYsSLrMN+1TFL3QkQ==", 757357015), var7, var9, var8));
         setMod(S.d("g/KV8gGtRo6QsCxpKNIt8IiXBDY=", -1752345166), true);

         for (Mod var11 : Mods.all()) {
            for (Mod.Option var13 : var11.options()) {
               if (S.d("s9T3/rpEFDtGM5MzR9PIzgl83f0=", -1163614593).equals(var11.name) && S.d("WPbUiJJiM+DUSA==", -1971092748).equals(var13.prop.getName())) {
                  var13.prop.set(1);
               }

               if (S.d("pHrS53p+72mcgbII5F+DtqfBVW0=", -1191772110).equals(var11.name)
                  && S.d("sQ7uNpXG0+Bi6fjIzgZlKxmH0SX53w+z87sKPw==", -1944853142).equals(var13.prop.getName())) {
                  var13.prop.set(true);
               }
            }
         }
      }

      if (var3 == 210) {
         this.woolBefore = wool(var2);
         avb.a(var4.ag.i(), true);
      }

      if (var3 >= 210 && var3 < 230) {
         var2.y += 15.0F;
      }

      if (var3 > 210 && var3 <= 230) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("F7mb8CUVKIWbBXblnfElB1lnKvZ49x0WZhgwBPSy/U91fN5oxKnoScoot1wLlURYBJUBfuE4Ta4SZyVmbKrYkH5l", 1459064329),
                  var3,
                  GameAccess.rightClickDelay(var1),
                  wool(var2)
               )
            );
      }

      if (var3 == 230) {
         avb.a(var4.ag.i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("Y7sjOMHztq0cCyxYLrufrcgoSR6BvhKu8DFHbwKKAO5YiwoVm+h53BZaabFor2lhtzo4le9popXOpwIsqByRWV6F", 1333500051), this.woolBefore - wool(var2)
               )
            );
         setMod(S.d("JUmfY/L6IsYbFz0M9KLI9m4LMnE=", -599866903), false);
      }

      if (var3 == 240) {
         var2.e(
            String.format(
               S.d("MC/Fz09KlYMeeZn/ltr1to+qxDXszYTTlC9h76UAk5J9HemoxKABTiE4MRVjCN98n2NdoaHr", -2087814051),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 5,
               var9 + 4,
               var8 + 3
            )
         );
         var2.e(
            String.format(
               S.d("nTg/dUTBFjvTDZ8jVVxyfBSIMPXE2Qwb6xnEE3NflMHt9X8S3odABvKgPvzJqfs3M4vOnHI0HgKrWA==", -1625215733),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.e(String.format(S.d("y/5PPmUPTt6WZipsWq1sl+Ch+oMykduBG67lNHm5vHLcGIb/MfRggqGLoNQ8VinQHuc=", -229969129), var7, var9, var8));
      }

      if (var3 == 250) {
         this.woolBefore = wool(var2);
         setOpt(S.d("ZIx9MIIY3TVHXuREobVnlA==", -1398341053), S.d("gHdTjbhhzt8=", 2028601475), S.d("9lzkESXfmbQT1xugt1c=", -129800584));
         setOpt(S.d("iotw7mtLxFLCdMod8ybfWA==", -1147206037), S.d("R1HzIowyezJ42uif", -626726427), true);
         setOpt(S.d("wg5xerut4epDkCZiMUoEgw==", 6662183), S.d("8qiMPTfDdqAsF03NI3p4VQ787ByupsLWcyP8F48nI/fxQGcnIF7WMzf3", 1070590227), false);
         setOpt(S.d("igzU9lcIFm3pt71ei7o1/g==", 520326640), S.d("6rtHt5EEMJb9Rc8W", -1762250052), true);
         setMod(S.d("eLEGe3JZoNPrlq0mpCHDNw==", -1745968642), true);
         avb.a(var4.Y.i(), true);
         avb.a(var4.ae.i(), true);
      }

      if (var3 > 250 && var3 <= 330) {
         RotationManager var16 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "rTSCQRTXAm8fYoQh9ZYnzpKVdfu42A9h16BLBNyJuCY7iIhkXdTnUEESyR/gDom0B2CBllySdN7jZJnQYitdlhnBcR+H+LGVKvLcm9juqK0DKaxx1P7coJKVQncuTA5d/zXlDmWThRpSK4of0mj7kIqo3zhu1oo4sS0WrENTXujgwMuJ",
                     -1509902355
                  ),
                  var3,
                  var2.s,
                  var2.t,
                  var2.u,
                  var2.C,
                  var16.getSentYaw(),
                  var16.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 330) {
         avb.a(var4.Y.i(), false);
         avb.a(var4.ae.i(), false);
         int var17 = 0;
         int var19 = 0;
         int var20 = ns.c(var2.u);

         for (int var21 = 2; var21 <= 40; var21++) {
            if (!var1.f.d(new cj(var7 - var21, var9 - 1, var20))) {
               var17++;
            }

            if (!var1.f.d(new cj(var7 - var21, var9, var20))) {
               var19++;
            }
         }

         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "68LikZEW5fW1G6P7N9qXMV3YVfF2r3HFPP2BR4alyD1JrqVuAxGxLws0Suht8K2FMQhBDBOB1cAXOYOkH+t7CT3m9sVCKL/vAXAF8eY/lmL5oOZYgA7mBiX5NDpxdtWP0+t8/Oxwk6I=",
                     1552630965
                  ),
                  this.woolBefore - wool(var2),
                  var17,
                  var19,
                  var2.t < var9 - 0.5,
                  var2.s
               )
            );
         setMod(S.d("LY5ZddhifqI3FpZ3bnFWdQ==", -454668768), false);
         setOpt(S.d("MOumggbs1SOT1ehRuitmdA==", 805677690), S.d("7LOuwl8GexZX5ly2", -1120782549), false);
         setOpt(S.d("JQ9YqjvXEawW2WNv6oqrpw==", -1370526491), S.d("VzLFDrYsZspjBeEJ", 71125301), false);
      }

      if (var3 == 340 || var3 == 410) {
         var2.e(
            String.format(
               S.d("dAhBDlRhIa97WV/ZEpLOwimMKXAYu/VtMgQK4LLhffRlew24LkVykMe4Y1OtjrFVXv+OMeIA", 735584864),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.e(
            String.format(
               S.d("5HQy2BFse0Gs15AZBjmTa1RtRLYRuq9SIBUcSVCuf5MjnZHpqwPAx/+MhwmKK4BbWoVtbHdTk8OtGw==", 927645965),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.e(String.format(S.d("zgtL7ag91anElGVe72Un+SxVko0B6JVVcDmONzZWWQ1t54v8C5i/jvfSP4cDTI38OEw=", -719594880), var7, var9, var8));
      }

      if (var3 == 345 || var3 == 415) {
         this.woolBefore = wool(var2);
         setMod(S.d("kyCXINezF+eNqL/ueiaHKw==", -569502827), true);
         avb.a((var3 == 345 ? var4.aa : var4.Y).i(), true);
      }

      if (var3 > 345 && var3 <= 405 || var3 > 415 && var3 <= 475) {
         RotationManager var18 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "Zbpe/5q+QJ2ppEUHYw4DmaYUkW+kf4PWLb2NGqRj7uQhDqUh+eHSE/MVYfwIbIkZZJ9NGHDYpj0Edu6Y5Y2qvKRmEg4oo4uXpXmyW+566zTKLUB0Aa5bUfRXuWQ+pDtLNDgGzhP5wXvjnLGhRQsBhuq5eo8oqvNYXi00x7+bUUWxeMZBO0srYceet6hTjwhGLlMXAzaS",
                     1606122136
                  ),
                  var3 < 410 ? S.d("0jLAYW2wdtc=", 1654130475) : S.d("goDEF19W", -893094578),
                  var3,
                  var2.s,
                  var2.u,
                  var2.t,
                  var18.getSentYaw(),
                  var18.getSentPitch(),
                  var2.b.b,
                  var2.b.a,
                  wool(var2)
               )
            );
      }

      if (var3 == 405 || var3 == 475) {
         avb.a(var4.aa.i(), false);
         avb.a(var4.Y.i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("nrY0qOJ7xxWK0jqfKygy/fOwN8ERNmQsBFx8ykVRVHJyd+jfzb26onKgI59cH1+rpZTfoGPmTRTS4LfX", 718277675),
                  var3 == 405 ? S.d("7Ei3GwvrUbo=", -657258173) : S.d("Cna0wEnjrZmz3QpEuQk=", -280312832),
                  this.woolBefore - wool(var2),
                  var2.t < var9 - 0.5
               )
            );
         setMod(S.d("LkFq6qRi84Y6faTmWh1jqw==", 385639951), false);
      }

      if (var3 == 480) {
         setOpt(S.d("2r8fkB1XkazXZyuQzSjjcQ==", -1467352991), S.d("s2SspI9uqRI=", -1802134510), S.d("hJG+nWkUieirj3j+1+MX83wk", -767721300));

         try {
            Files.write(
               new File(var1.v, S.d("36HtDWxbkNg5qcXY8qGf3qz9idW3Kk6C", 1012294391)).toPath(),
               this.bridgeLog.toString().getBytes(S.d("fqaC50SYBMEZew==", -611137155))
            );
         } catch (IOException var14) {
         }

         var1.m();
      }
   }

   private void placersWire(String var1, int var2) {
      int[] var3 = new int[]{s.placements(), s.sameLookAgain(), s.restored(), s.serverMisses(), s.turnedAfterPlacement()};
      this.placersLog
         .append(
            String.format(
               S.d(
                  "uDIKCj9GbbQXDjGX5F7zAs3ZdxB+C+DbeVDRnfUBjNxpcZhzXZRkH7fvvZOJR+ySqCupWEQpr3+5pybCbxAO08yu6Hk2NhdeGyKLyG/UR6oVRnS5WB09NVAUocHVv2abzT+YAOllwi8CXDu6dr4BOkhUjyDUsACYXPQpoBrZ47F2Gzj5NiDHChBcI/Nwd53V/4jATjfRrKrUYLKcJ5bpIwVqCZu3gp9poyFX+WepxjaVYg1mnZtM/3lX32LCIrUXO3rcTKty7aD49A==",
                  1953061845
               ),
               var1,
               var2,
               var3[0] - this.placersWire[0],
               var3[1] - this.placersWire[1],
               var3[2] - this.placersWire[2],
               var3[3] - this.placersWire[3],
               var3[4] - this.placersWire[4]
            )
         );
      this.placersWire = var3;
   }

   private static int built(ave var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = 0;

      for (int var8 = var1; var8 <= var4; var8++) {
         for (int var9 = var2; var9 <= var5; var9++) {
            for (int var10 = var3; var10 <= var6; var10++) {
               afh var11 = var0.f.p(new cj(var8, var9, var10)).c();
               if (var11 == afi.bH || var11 == afi.L) {
                  var7++;
               }
            }
         }
      }

      return var7;
   }

   private void placersTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      var1.t.z = false;
      var1.w = true;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      Snowy var4 = Snowy.instance;
      int var5 = s.sameLookAgain();
      int var6 = s.restored();
      if (var3 > 20 && (var5 != this.placersSame || var6 != this.placersBack)) {
         this.placersLog
            .append(
               String.format(
                  S.d("xUqbHvGfzZ9bejK/e1D68Vlb6E3f+AqseXBd9F1LorwbFtFtKKXMvrBb+dpGYvxnJ3Hwu+xzCa414ixhnUNPMq/N0W+v3Taig1Gzc1NpaVwJ5rGwbrHF/A==", 825979637),
                  var3,
                  var5 - this.placersSame,
                  var6 - this.placersBack
               )
            );
      }

      this.placersSame = var5;
      this.placersBack = var6;
      int var7 = this.clutchX;
      int var8 = this.clutchZ;
      byte var9 = 70;
      if (var3 == 20) {
         var7 = this.clutchX = ns.c(var2.s);
         var8 = this.clutchZ = ns.c(var2.u);
         var4.getClutchAssist().enabledProp().set(false);
         var4.getBedDefender().enabledProp().set(false);
         var4.getBlockIn().enabledProp().set(false);
         var4.getBedNuker().enabledProp().set(false);
         setMod(S.d("K53puAjx135SLqudnUkFgQ==", 563662680), false);
         var2.e(S.d("EhElUb83/zro2DBWVjmM+UhOIJML1w==", -842083256));
         var2.e(S.d("cmc/Geg74cwsEiUtj5XXoGcM", 769774930));
         var2.e(
            String.format(
               S.d("tpPJFMZJYgLr699o6k6ch1pQyACj4aEO5FwuAUYRmeKKkEZhH6GLvvuJeEfyKpd8awTXQtWk", 1690875790),
               var7 - 8,
               Integer.valueOf(var9),
               var8 - 8,
               var7 + 48,
               var9 + 6,
               var8 + 8
            )
         );
         var2.e(
            String.format(
               S.d("wdmL9IoDAqD/ofsgrzXh7j73iYMQFmIoDMU6fmWq/jPfjvmBXUog1le+cyakijPVdEUwNNR2XUgJEg==", 1728553633),
               var7 - 8,
               var9 - 1,
               var8 - 8,
               var7 + 48,
               var9 - 1,
               var8 + 8
            )
         );
         var2.e(String.format(S.d("Uue7wcKkNes71dnmTRev+EZC0a96hiKFTOd8s4wqgenIqnJeuu5/OuUDU+5YmsOV", 1167482608), var7, Integer.valueOf(var9), var8));
         var2.e(String.format(S.d("8uXcghIwZLpt/pKNDBHg8ZWD9ona2/iHqD45NAIAUYhPzMDWiePOxGfspH0K591w", 1419066200), var7, Integer.valueOf(var9), var8 + 1));
         var2.e(String.format(S.d("6Vc7ZerjNajM3F5/XqWQBx6VIeQGHjTkUxO1d/1bmMzZeIR7WutXdY6IAa72iNmAa1vbEw==", 62745756), var7, Integer.valueOf(var9), var8 + 1));
      }

      if (var3 == 25) {
         var2.e(
            S.d(
               "A9ZBLwEbyb1Xx+MojNxFPTEkvXjYODChFLsLjgnwx0/2akXGvgnVgs+/hhaIDWgyxPgQi/rmlSxDXpLYof49te7xIWD7tRBNTNejiEy/LZReaYdjFrR0HEwSFwk/XoG6htU=",
               -1695462778
            )
         );
         var2.e(S.d("xa1pm6UqxbrOFNkdUHSC9QwWOXajUaaCG/oLfb8CC3c7XWN4gRQ5ltQuopu7zbtL1poEL8q6tDHzCYpuFdNCcp7+4f8bWuP/yLuGaeY+w3NZ0f/XTDDqKg==", 1490856239));
         var4.getBedDefender().modeProp().set(S.d("WVSLYdItvg0tkqIjq3Q=", -868534765));
      }

      if (var3 == 29) {
         this.placersWire(S.d("xY+nULfk3nZRIA==", 572092533), 0);
      }

      if (var3 == 30) {
         var4.getBedDefender().enabledProp().set(true);
         t.get().enabledProp().set(true);
      }

      if (var3 == 50) {
         try {
            Field var10 = t.class.getDeclaredField(S.d("nnuak5SC7tRxP3ySsqIcfQ==", 199949440));
            var10.setAccessible(true);
            this.placersLog
               .append(
                  String.format(
                     S.d(
                        "dRLofqW0G9dt3RXlqoL8o1wKoRnm8suUWCVVoKL0P1qmhZ7bb3xerSQ3GwpNbjO8sKqWbOYt+vz4miKvQ6aTVs1A8hyItrnshJ5dawC8x2lLBuNZwl1M7uQQB3VMNwDbu/Xloe6JmRDC/q61aNUO0GxbewR4txrB",
                        -788737365
                     ),
                     var10.get(t.get()),
                     var7,
                     Integer.valueOf(var9),
                     var8 + 1
                  )
               );
         } catch (Exception var13) {
            this.placersLog.append(S.d("OjGXF5gcest1/1cvahcKI/Fz2paF6b8DLQ/YCVKrNQA6zJXBvDlwa1tt", 2048447392)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 == 60) {
         this.placersLog.append(String.format(S.d("QnybrM8IgL25cOWdEtu3HIx8NZTlFRLDe+QJeNjLWTJwAg==", -158414678)));
         var2.e(String.format(S.d("YjAykBFsTOisDuWYsk1nz9wGD2PbVqo5wKnmgr4GIggQ292t/j1upPaADQZrNtapGXnDYQ==", 217852536), var7, var9 + 1, var8 + 2));
      }

      if (var3 == 80) {
         this.placersLog.append(String.format(S.d("Z4/v0mE3QO/t7slBgPECCAj+FJ/+86ezHsDFxbWXf6Ty7w==", -368819296)));
         var2.e(String.format(S.d("0BHtNlaJklX6Ac7PefLXhmYaSB4qnBbKOJVNbJl6iCmLcprVLXsx1+Tg3cKwRe1V4vkk2A==", 1088581091), var7, var9 + 1, var8 + 3));
      }

      if (var3 == 110) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("BDc5tMlG8XQ8Rh6ocsCuUQYEsLQd3YHksZH4xHZsr5EIXq35TjhTrw==", -979569337), built(var1, var7 - 4, var9, var8 - 4, var7 + 4, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 115) {
         int var14 = var7 + 20;
         var2.e(String.format(S.d("TYDVi4Eto8KVcD40Jipy8ewZ/Dyz7B8P8cYi1Kh94Er487Sh/p9eq6xXTX/Yd5Em", 1472204478), var14, Integer.valueOf(var9), var8));
         var2.e(String.format(S.d("9MJfrwRrwyKtFJZHlMdbP3zIS5fkbpcLVYLylm+R0hQ9gPC+Lm6MtHMnW3FFD0Sp", -609715269), var14, Integer.valueOf(var9), var8 + 1));
         var2.e(
            String.format(S.d("0K3LMPtDDiCLJngixJHdA6CDZg/3J5ODpCWV5jCI3XY5hOKzf3eJyA1VpAgv832Z/eU=", -1686791784), var14 + 3, Integer.valueOf(var9), var8 + 1)
         );
         var2.e(
            S.d(
               "4xrhtx2q5dRVwEEgr14m8sfy9nWWLGP5JgxI75eF6E8rl5tDj6dE9xTly1FqVyFB8anD8SHXDCl4NKwynssrLSOBGGRfHfzggjRlkmu7AckIgwYXxTb95ekZ/LMuRHdqNF0=",
               -1913146279
            )
         );
         var2.e(S.d("7pFQFy9CmIWz6M9O8kXtkHhY3ycm6Qtw1eGCSR9w5DoP4Qk4+hI067P2RbbllUHPKke05i5q8rsA0yyU66gZmOqEf92tbmf6vq+HadTY/OaSefKPx/Q85w==", 2105508671));
         var4.getBedDefender().modeProp().set(S.d("+fRu2FCS2k2wAw==", -1265603767));
      }

      if (var3 == 124) {
         this.placersWire(S.d("64hV9W9uES7UYQ2HBcc=", 1180332712), 0);
      }

      if (var3 == 125) {
         var4.getBedDefender().enabledProp().set(true);
      }

      if (var3 == 245) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("EkSS2AegFWKhwh8erekvIDhSKKHTg76IxcIC4R24EMOrxcIw", -1801979473), built(var1, var7 + 16, var9, var8 - 4, var7 + 24, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 250) {
         int var15 = var7 + 38;
         var2.e(S.d("mtzgDUqK/Bpa2ASQnfcxeMgV", 699701239));
         var2.e(
            String.format(
               S.d("ASqpzk8eX4pvVyHERoOyzi5+RXSEnO8TsfQp2WWsoE9a6sORp+Ns/x4yGU9CCA/OOyJRGy59kN6L5w==", 813152912),
               var15 + 2,
               Integer.valueOf(var9),
               var8,
               var15 + 2,
               var9 + 3,
               var8
            )
         );
         var2.e(
            String.format(S.d("Y1ifJPkzQ0waF/a9Els96P6jksE0SHDlzJV1zeEqyyDh6jonxjedgTMNxBFW5L2F", -1491281475), var15 + 0.8, Integer.valueOf(var9), var8 + 0.25)
         );
         var2.e(S.d("8DNVmzaNQVjPf5poPLmMdUCsNtP1st+rT4cqcRMbA5bX+Al3DZP0AZT1JmDX1jljTnI7iHy0GMJafAifT/SuuKTcOHD8AbGODtoHZNdjXRhbCIIgpznIhQ==", -1350689051));
      }

      if (var3 == 259) {
         this.placersWire(S.d("C4bO70j35/DFmRT9eZ0=", 697080996), 0);
      }

      if (var3 == 260) {
         var4.getBlockIn().enabledProp().set(true);
      }

      if (var3 == 320) {
         var4.getBlockIn().enabledProp().set(false);
         this.placersWire(S.d("l/Js2oJLW8VzP9I5HmqyxA==", -919297155), built(var1, var7 + 36, var9, var8 - 2, var7 + 40, var9 + 3, var8 + 2));
         int var16 = var7 + 60;
         var2.e(S.d("DWsSJKwNDLVTTTsMyMMKXVusulQjMw==", 679704344));
         var2.e(S.d("seMHun0kE2d7d3RUZghmyCBN", 1763217310));
         var2.e(
            String.format(
               S.d("J7GP8FuXNMp6zHc3PVbyPVjoZMciPVpBjsXfDUIRaDUndRNm2y6xUfCTNZr6FOZ+h3odqSt3", -2079026757),
               var16 - 2,
               var9 - 1,
               var8 - 3,
               var16 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.e(
            String.format(
               S.d("+DvMLopiGQu8q2HcgWafpVviakV5LvOA6FKSS4hnSzJoRVRQ9Lx+gTLCYHkBMPCu7zI6SshLx74CLg==", -1475395201),
               var16 - 1,
               var9 - 1,
               var8 - 1,
               var16 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.e(String.format(S.d("tEmfd8DmgbhNymrOUabu/uZMcAXIxN8mE4qZhO4ZUSqoLtaB3CkwrLfq3B5PcAwCGAzEeg==", -860645727), var16, Integer.valueOf(var9), var8));
         var2.e(S.d("HIjuj9NlSlhlv2kB8h/af5cmh6VgsywTIawHHoTtOpOk+s7Ea3TMkBNTl75tgxoP2YQGUWQmIyQerE3kHKC75tKo0B7g4ZHk6/u4QUsdtWHrZJULiz3Reg==", -1414367728));
         c var11 = var4.getClutchAssist();
         var11.damagedProp().set(false);
         var11.holdingRightClickProp().set(false);
         var11.inAirProp().set(false);
         var11.holdingBlocksProp().set(true);
         var11.swapSlotProp().set(false);
         var11.maxRotationSpeedProp().set(180);
         var11.minimumFallProp().set(4);
         var11.fovProp().set(360);
      }

      if (var3 == 324) {
         var2.bi.c = 0;
      }

      if (var3 == 329) {
         this.placersWire(S.d("Wk7Daqx2f7lV0ecgtkY=", 1762079903), 0);
      }

      if (var3 == 330) {
         var4.getClutchAssist().enabledProp().set(true);
      }

      if (var3 > 330 && var3 < 430) {
         avb.a(var1.t.Y.i(), true);
      }

      if (var3 == 430) {
         avb.a(var1.t.Y.i(), false);
         var4.getClutchAssist().enabledProp().set(false);
         int var17 = var7 + 60;
         this.placersWire(
            String.format(
               S.d(
                  "V65heeBKgwE2LHRl+rE6WQhsVjkiLtcgm5UZe1VO7rG5RgCq2WZn5Q7nkUkCFdZftZki5U3unLYg4jyuPvjKNKRSF5EuPlht+QAya2gd5nq+ZvdsStIhWzmFkwPiwhRGjIOemb58K3igZaRc",
                  -899449935
               ),
               var2.s - var17,
               var2.t
            ),
            built(var1, var17 - 2, var9 - 3, var8 - 3, var17 + 40, var9 + 1, var8 + 3)
         );

         try {
            Files.write(
               new File(var1.v, S.d("QdRvsj20aOwvSMWoh1Xv6AUSLUnwpA==", 1336815935)).toPath(),
               this.placersLog.toString().getBytes(S.d("27jIZwHcZnaCGQ==", 948054980))
            );
         } catch (IOException var12) {
         }

         var1.m();
      }
   }

   private void fireballTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      var1.t.z = false;
      var1.w = true;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      Mod var4 = null;

      for (Mod var6 : Mods.all()) {
         if (S.d("zdfgAFcCe6jucL68sf5dabo/bUp2TGJ9nn8=", -940369136).equals(var6.name)) {
            var4 = var6;
         }
      }

      if (var4 != null) {
         if (var3 == 30) {
            for (Mod var23 : Mods.all()) {
               var23.enabledProp().set(false);
            }

            var2.e(S.d("VamvTFvLKmlGfhz6uGEKlwQwUR6Acg==", -2139820738));
            var2.e(S.d("+v8MOa56StuyFzrK", 2122561386));
            var2.e(S.d("FL5P3HiI7LKDWtUaberd0FFo3j426BJEVPTWcyPZ7GqhuLeZMddMUZqz8Og0+C6edQ0=", 1764192926));
            var2.e(S.d("bYRf+5ieQJ+3jITvbqMzO9CON9iM/QuQjW5kY6g21/+pZE6QY9SCTOfyIXsBfDcm+9/230+r", 568496609));
            var2.e(S.d("uaGSt4+AB27WV9JkAgRrhsPMVsaF1sceePY=", -370249728));
         }

         if (var3 == 40 || var3 == 120) {
            setField(var4, S.d("A28wn7Bz0iU=", -681479939), var3 == 120);
            var4.enabledProp().set(true);
            var2.y = 0.0F;
            var2.z = 0.0F;
            var2.e(S.d("4zBvXkPtW7Z4UYHHIageEG2hjxAbjKaaqqK3thYP84vhz8vjhA/zAaZtWotz/A==", -1998210533));
            this.fireballLog
               .append(
                  String.format(
                     S.d("zJ9UioKvfTgcVu/g4EaM40ibz4ir2mA7lm8rhfZkKHEswTYLBjG1R16r", -1273613587),
                     var3 == 120 ? S.d("7jmBoA==", -1627574934) : S.d("N0boH/wr", 628393552)
                  )
               );
            this.fireballAttacks = TickActions.attacksSent();
         }

         if (var3 == 50 || var3 == 130) {
            var2.e(
               S.d(
                  "F3/sHBcJ9Fu8sAvp7jb9JlBzZpp7u2KXD8eoc5GsEH1FPv5nj1en+ac3WmrzGkdt3JJCMZx2AL41Zf0mpwdbcJ9NWzC2xNihZ818/QEIzdRFtqGAJy5jdpng1jgRbTq10xZheXRgfL7j+g==",
                  -454626086
               )
            );
         }

         if (var3 > 50 && var3 < 115 || var3 > 130 && var3 < 195) {
            le var22 = var1.G() == null ? null : var1.G().a(0);
            StringBuilder var24 = new StringBuilder();

            for (pk var8 : var1.f.f) {
               if (var8 instanceof ws) {
                  float var9 = var8.ao();
                  aug var10 = var8.aR().b(var9, var9, var9);
                  aui var11 = var2.e(1.0F);
                  double var12 = Math.max(var10.a, Math.min(var11.a, var10.d)) - var11.a;
                  double var14 = Math.max(var10.b, Math.min(var11.b, var10.e)) - var11.b;
                  double var16 = Math.max(var10.c, Math.min(var11.c, var10.f)) - var11.c;
                  pk var18 = var22 == null ? null : var22.a(var8.F());
                  boolean var19 = var18 instanceof ws && ((ws)var18).a != null;
                  var24.append(
                     String.format(
                        S.d("vdfyCE6Ompj+PBkpxvYdg+AcDJCaPYCUgyHByMp3+jpw58/m2aPUBMiEEnQSplNiyFc=", -1107401141),
                        var8.F(),
                        Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16),
                        var8.u - var2.u,
                        var19 ? S.d("RTPspSUcJsmQzfFQzPjTj7CjG8Q=", -644785752) : ""
                     )
                  );
               }
            }

            int var25 = TickActions.attacksSent() - this.fireballAttacks;
            Object var26 = getField(var4, S.d("RCO2xRK0F+7otTe2", -154401146));
            RotationManager var27 = RotationManager.get();
            this.fireballLog
               .append(
                  String.format(
                     S.d(
                        "buoRXja3fKiYM1hybsDNZtwXFteUL+AL2y46AX+fVKi5RtjBhVgV7GxZk7cSUTkAzmFPTqDeKW0Uph816eQjZSdS73xwzrPCy/sUBqgPsTxj1nqfStLt5A==", -1130904995
                     ),
                     var3,
                     var25,
                     var26 == null ? S.d("3Ak=", 514802368) : S.d("Zws=", 508361988) + ((pk)var26).F(),
                     var27.getSentYaw(),
                     var27.getSentPitch(),
                     var24
                  )
               );
         }

         if (var3 == 200) {
            var4.enabledProp().set(false);

            try {
               Files.write(
                  new File(var1.v, S.d("L4VqH0FxHgBcClYJogdMUTsow+Zud+uQ", 1931771682)).toPath(),
                  this.fireballLog.toString().getBytes(S.d("xU1hX1qbZnl21g==", -1258950384))
               );
            } catch (IOException var20) {
            }

            var1.m();
         }
      }
   }

   private void fisherTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      var1.t.z = false;
      var1.w = true;
      if (var3 >= 30 && var1.m != null) {
         var1.a(null);
      }

      Snowy var4 = Snowy.instance;
      f var5 = var4.getDisplace();
      Recovered_22 var6 = var4.getFisherMan();
      if (var3 == 30) {
         for (Mod var8 : Mods.all()) {
            var8.enabledProp().set(false);
         }

         for (String var10 : new String[]{
            S.d("yeeIknZzneFEUUQDDUHzF+wXOzHBSEXN", 1238204789),
            S.d("KLE366m/5gZH7Ulm4QIxehyFjYkrn9HFMF4UjQ==", 709586827),
            S.d("CNJKejxis2O30OdZIlTBwC4T3ujYJiLd", 102562016),
            S.d("GccKyxKprb0kpTQSJ3tuNg9qbAujsg==", -675898231)
         }) {
            try {
               Object var11 = var4.getClass().getMethod(var10).invoke(var4);
               ((Property)var11.getClass().getMethod(S.d("cy6WGg4BuxFSD4y1N8MyO5IRrHdnTg==", 145389801)).invoke(var11)).set(false);
            } catch (Exception var14) {
            }
         }

         var2.e(S.d("pZkmAjavgWaAu8xl2t1NXUEGlf4wmg==", 1081240304));
         setField(var5, S.d("EoCY9Ei0bT0KDrWq23Y=", 1459514818), true);
         setText(var5, S.d("MRnrnH685AM=", 2042194960), S.d("/cgdELhDQyY=", 1026577192));
         setField(var5, S.d("LVILXfUWsfy8Y2aF/g49d2bZynNCVRMR", 1890047663), true);
         setField(var5, S.d("lHENE/wBo/y/VA==", 1497107560), true);
         setField(var5, S.d("iEchVoIH6lpLlwG+IbD0nG9HU1dRPLcs", 1737667938), false);
         setText(var5, S.d("ayqgnE0Og4C8a1ucYJPD5SDpGBv6pikeKpzcvA==", -123800771), S.d("VQu1kQ==", 458601077));
         setText(var5, S.d("gtity/tn+5BzaA==", -1671177052), S.d("r7w=", 860784562));
         setField(var6, S.d("7wsR0ACpN7KINz/kkQg=", 1932344804), true);
         setField(var6, S.d("6GQlXvqKoThbWs1c0xItsmbBj7o=", 1717027518), false);
         setField(var6, S.d("kYbD+McnEuNdTN581YLxw7/bLBUeoQ==", -40068787), false);
         setField(var6, S.d("1YC11FwrNkd7M7ytRb0mY+sMpDM6tlcZ", -2144673040), false);
         setField(var6, S.d("rdzkQbHGvdteyyRhb6VhDUSTct+zDq3XbpZJaDt9", -2102806140), false);
      }

      if (var3 == 35) {
         var2.bi.c = 8;
         var2.bi.a[8] = null;

         try {
            Field var17 = bcy.class.getDeclaredField(S.d("7ti3DAZRRdAgRDjl4jUuoG8fu8Z1J02JrOk=", 470082496));
            var17.setAccessible(true);
            Map var21 = (Map)var17.get(var1.u());
            GameProfile var24 = new GameProfile(UUID.randomUUID(), S.d("3vHAc4PPybk=", 558289747));
            var21.put(var24.getId(), new bdc(var24));
            bex var26 = new bex(var1.f, var24);
            var26.a(var2.s, var2.t, var2.u + 2.5, 0.0F, 0.0F);
            var1.f.a(-6000, var26);
         } catch (Exception var13) {
            this.fisherLog.append(S.d("wdu6BA/sRC1l53WTnfys5W1ntM51X1mLuOJXkg==", 1076338508)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 >= 36) {
         var2.y = 0.0F;
         var2.z = 15.0F;
      }

      if (var3 == 45) {
         this.fisherAttacks = TickActions.attacksSent();
         avb.a(var1.t.ai.i());
         this.fisherLog
            .append(
               String.format(
                  S.d("/WPxMXtqVmqgszOTTvTglUaeXZUoBB2g8dpk5NWOehElGJAbxVAa2WoEAcwzW5sFOaPcuh6bnFEJnA==", 7387483),
                  var1.s == null ? S.d("GsPO3EGnxr7VaUmJ6kg=", 734013063) : var1.s.a + (var1.s.d != null ? S.d("tWk=", -1507544556) + var1.s.d.e_() : "")
               )
            );
      }

      if (var3 >= 45 && var3 <= 52) {
         RotationManager var18 = RotationManager.get();
         Float var22 = s.lastForcedYaw();
         this.fisherLog
            .append(
               String.format(
                  S.d(
                     "myJO8AjbXtZFUOOCcUMrBzO7w/SvKM8vDU7syQk8fSQ4zDJRQfnH0vXOgsIIrYDxNAFNnnMA8GNY74UfTfNXGE9pVr2vAtM9jkGmLLnc365hErDR4oK4CA1Th8hzGp7ksMQ0xlkVjlo=",
                     1479461117
                  ),
                  var3,
                  getField(var5, S.d("KfPMyouHe7fPGw==", -2118285318)),
                  TickActions.attacksSent() - this.fisherAttacks,
                  var18.getSentYaw(),
                  var22 == null ? S.d("fHI=", -878961568) : String.format(S.d("RhqEJeMXojI=", 1707926765), var22)
               )
            );
      }

      if (var3 == 60) {
         try {
            Field var19 = avt.class.getDeclaredField(S.d("/LzWeQqzzyiPKp+/BaAMdMPr", 1652585533));
            var19.setAccessible(true);
            List var23 = (List)var19.get(var1.q.d());
            this.fisherLog.append(S.d("u5hCVmq8ThNj5A==", -339786508)).append(System.lineSeparator());

            for (int var25 = Math.min(var23.size(), 8) - 1; var25 >= 0; var25--) {
               this.fisherLog
                  .append(S.d("QA9LPQ==", -1101204357))
                  .append(((ava)var23.get(var25)).a().c().replaceAll(S.d("+kvlww==", -1251829230), ""))
                  .append(System.lineSeparator());
            }
         } catch (Exception var15) {
            this.fisherLog.append(S.d("MqHXnxHGmwgkYtzfTU0w7QN2H3AXgKAcETgo6JMo2mFv2APS", -398897768)).append(var15).append(System.lineSeparator());
         }

         setField(var5, S.d("tHrbdWWKkDmApg==", -835622446), false);

         try {
            Files.write(
               new File(var1.v, S.d("p6PItF2lwxtqP7AOpDNCztLX1f0=", 382488523)).toPath(),
               this.fisherLog.toString().getBytes(S.d("eAPbyecNMqz2wA==", -287994206))
            );
         } catch (IOException var12) {
         }

         var1.m();
      }
   }

   private static void setText(Object var0, String var1, String var2) {
      Object var3 = getField(var0, var1);
      if (var3 instanceof Property) {
         ((Property)var3).set(var2);
      }
   }

   private static void setField(Object var0, String var1, boolean var2) {
      Object var3 = getField(var0, var1);
      if (var3 instanceof Property) {
         ((Property)var3).set(var2);
      }
   }

   private static Object getField(Object var0, String var1) {
      try {
         Field var2 = var0.getClass().getDeclaredField(var1);
         var2.setAccessible(true);
         return var2.get(var0);
      } catch (Exception var3) {
         return null;
      }
   }

   private void swapTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = ns.c(var2.s);
         this.clutchZ = ns.c(var2.u);
         this.nukerY = ns.c(var2.t);
         var2.e(S.d("i3JPe6YOk+CyeT2wn89Tswd7OqD95A==", -1971623322));
         var2.e(S.d("7LN5Tf8eOn5eEiAqWSC1DirQ", 1187195465));
         var2.e(S.d("D/yi7LmYkK9BCvNyg3nCOVV64IxXWZLAZ2aGi8gyJOas2p8n+/vp/8u5msQLXeR5", -1290014927));
         var2.e(S.d("B3bMZtdzZSzbcfKCc0mgVxT9ixuYmMvBWJ1iO0fb9pMkCUHsnKdnE5M+/nH8g3ZdmCFYHw==", 1670024181));
         var2.e(
            String.format(
               S.d("V+lGz9fUtFnN9mkWBVSO4nPqqp/lUZmxrIXt19o6pn+hbOC1hd6G4eiuwOId9Oo9ROGh0e8TYPO/dnsE80oP5gXh", 372579734),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.e(String.format(S.d("v/BeNE4Oir8cq40sEZRTcuoixvUlxUKR3uwdo0Q3LuDeQ+GgoOFCimg9NLxg/E1Z", 748168110), this.clutchX + 3, this.nukerY, this.clutchZ));
         var2.e(
            String.format(S.d("usJ5+lxg3HbDfubqcKI9tud1tzYpDdnA73NvjUSgQOW+9TLf3Hx1440S3rHAvKCv", -1220370472), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 38) {
         var2.bi.c = 0;
         Recovered_10 var4 = Snowy.instance.getBedNuker();
         var4.modeProp().set(S.d("wJwR5BPZTks=", -1770133960));
         var4.bluetoothNukeProp().set(false);
         var4.surroundingsProp().set(true);
         var4.toolCheckProp().set(false);
         var4.speedProp().set(3.0);
         var4.enabledProp().set(true);
      }

      if (var3 >= 40 && var3 <= 240 && var3 % 2 == 0) {
         cj var11 = new cj(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var5 = 0;

         for (int var6 = this.clutchX + 2; var6 <= this.clutchX + 4; var6++) {
            for (int var7 = this.nukerY; var7 <= this.nukerY + 1; var7++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.f.p(new cj(var6, var7, var8)).c() == afi.bH) {
                     var5++;
                  }
               }
            }
         }

         String var12 = S.d("mow=", 1257886892);

         try {
            lf var14 = var1.G().ap().a(var2.aK());
            var12 = var14.bA() == null ? S.d("XLg=", -924840023) : var14.bA().q();
         } catch (Exception var10) {
            var12 = S.d("ktJd+j1WpZU=", 1175521762) + var10;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "5m60W3MplpgBHKbIGL9ptI1XyvshaH5PewJ9BSl9+8WVsE9EnkJgrwy/FrUdyshmTzIQv2+0mQ8nYQnmS5b1h8woA/6S/OsUG3dxj8kKK/2wM9Oldhz+mJ0nXlFazOb5",
                     1928777788
                  ),
                  var3,
                  var1.f.p(var11).c().f(),
                  var5,
                  var2.bA() == null ? S.d("bDE=", 1646084364) : var2.bA().q(),
                  var12
               )
            );
      }

      if (var3 == 236) {
         avj.a(var1.v, S.d("Gp0IFLAAk1LXBHMBlNeTZuXnSeCPiRz8JXJW1A==", -953520599), var1.d, var1.e, var1.b());

         try {
            Files.write(
               new File(var1.v, S.d("OeVcgdggCvt6ZrL3M1N4sw==", 1148339523)).toPath(), this.clutchLog.toString().getBytes(S.d("SctHxOadqJ5iwg==", 1861982346))
            );
         } catch (IOException var9) {
         }
      }

      if (var3 == 320) {
         var1.m();
      }
   }

   private void demoTest(ave var1) {
      bew var2 = var1.h;
      int var3 = this.ticks;
      if (var3 == 15) {
         this.clutchX = ns.c(var2.s);
         this.clutchZ = ns.c(var2.u);
         var2.e(S.d("yQlkSKWeEjvBcJNno5NmLc/j/I88+Q==", -813608584));
         var2.e(S.d("oriS5rm/DDBvzhIlnsVTrSa8", -654943593));
         var2.e(S.d("QeiB3f62tVvIdOQbVaFBeSkyes9w+HnG7IZr/yd+apg=", -618243859));
         var2.e(
            String.format(
               S.d("c7b2P6PCO22S2SdzjbbHKtr5rpW/X5I1POkm1PP9KmD09aUK75c4ju17dUK3d7A0l71LsKZXt/w=", -1021041734),
               this.clutchX,
               this.clutchZ - 2,
               this.clutchX,
               this.clutchZ + 2
            )
         );
      }

      if (var3 == 45) {
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         Snowy.instance.getClutchAssist().inAirProp().set(true);
         var2.e(S.d("NnLhtsS+wgYWpoCajKgGI5FLFGebdh/u5XjNAWhq59g=", -1114914858));
         var2.e(String.format(S.d("5tEW/ELIjAy7qBVZU5NEXUDjC4cTpfOf1dbsr2/yFVpSEemVw6OOpugf3gFGCvVya2E=", -1018298291), this.clutchX + 1, this.clutchZ));
      }

      if (var3 >= 48 && var3 <= 95) {
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "CfTR1rcwc7AYvwIvdhRI1V/bGtX3DDIPXpbru4FIn7pwm1x1n2297ESkJZOXHAOOdeme1drPWU17kQYed+Xj5LI2QvvjkALygKOgExd7mnA9GWZrmkHOJrDCMAhWcg7s/y2SQM29Jk83BH3heGfaac+OPIo=",
                     -545060819
                  ),
                  var3,
                  var2.t,
                  var2.w,
                  var2.C,
                  var2.bA() == null ? S.d("GIA=", 1298741252) : var2.bA().q(),
                  c.placedThisTick()
               )
            );
      }

      if (var3 == 96 && !this.demoShotA) {
         this.demoShotA = true;
         int var4 = 0;

         for (int var5 = this.clutchX; var5 <= this.clutchX + 3; var5++) {
            for (int var6 = 5; var6 <= 48; var6++) {
               for (int var7 = this.clutchZ - 3; var7 <= this.clutchZ + 3; var7++) {
                  if (var1.f.p(new cj(var5, var6, var7)).c() == afi.L) {
                     var4++;
                  }
               }
            }
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "uDOdydXodcISA4mOZX9tsYwgsZ+whnrfYEles5yQioCOaO1Us779yALPkC7FO2fHDRgGHjH0yPrlM7FT5bDFvMB80LIKq9G3lstNy3YHw26vaVwrZ3BO4FLUnSnuARgsTEj6FAVpbopawirEJboTz4oLcQj+AA==",
                     -507496650
                  ),
                  var4,
                  var2.t,
                  var2.C
               )
            );
         avj.a(var1.v, S.d("1uq/fljYcyXJVTWMERo0ECIVXZwOx9FsPfF3si/Cn+8=", -431988151), var1.d, var1.e, var1.b());
      }

      if (var3 == 110) {
         Snowy.instance.getClutchAssist().enabledProp().set(false);
         this.clutchX += 40;
         var2.e(S.d("/2jIMSLGzq9nm8HmUpaT5y13", 497652308));
         var2.e(S.d("lidN6XkVcLtjeDaIv4OZX2/g5g1LLY3boYWMcL6F7qhchCkMFfI84VYcHnRrq1ab", 1466199575));
         var2.e(S.d("AzuWg0BM/241ArAAqFqJB1AWeV2o5qkjdU6tDAtcs71SdUFqGKA0bfRabZWyjDC7WKqfvQ==", 868767252));
         var2.e(String.format(S.d("aAHeoTm80Z4AmA/uPNJNLw91hbAQdP74XmOnYYYcA3jMwO3gMeR82q1FK9LsAw==", 1812163101), this.clutchX, this.clutchZ));
         var2.e(String.format(S.d("xWLcLabMPXXR+xv95RnNq58ipfREHG7Jo8E7wfgwWWNyHLo6/unesBDph7RjXFtf", 1684424857), this.clutchX, this.clutchZ));
      }

      if (var3 == 130) {
         this.nukerY = 5;
         var2.e(
            String.format(
               S.d("npJrnRogtUnd1q4DXkmTo8D5WOyFzbAOp9/0C+nfdRCSBy0GsqgYLQCCnoxrPx7sfqBYfJX+AmRVBG/VM6x8UfMC", 1801313065),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.e(String.format(S.d("MRaNzMOCCOkGR5awY6wagouDbhNtrAjiKlsHUItaco6ebdaghD6SO+w81NDi6mpK", 226693337), this.clutchX + 3, this.nukerY, this.clutchZ));
         var2.e(
            String.format(S.d("wGxnbf7Xq/k13RBm4bh73pP1j3O3PLdC9htYdBNnoUDNBXqMw3pvvgx2c+RJqctW", 196309546), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 145) {
         var2.bi.c = 0;
         Recovered_10 var11 = Snowy.instance.getBedNuker();
         var11.modeProp().set(S.d("dP6tNRVfSh0=", 114892350));
         var11.bluetoothNukeProp().set(false);
         var11.surroundingsProp().set(true);
         var11.toolCheckProp().set(false);
         var11.speedProp().set(2.0);
         var11.enabledProp().set(true);
      }

      if (var3 >= 146 && var3 <= 290 && var3 % 2 == 0) {
         cj var12 = new cj(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var13 = 0;

         for (int var14 = this.clutchX + 2; var14 <= this.clutchX + 4; var14++) {
            for (int var17 = this.nukerY; var17 <= this.nukerY + 1; var17++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.f.p(new cj(var14, var17, var8)).c() == afi.bH) {
                     var13++;
                  }
               }
            }
         }

         String var15 = S.d("K7Q=", 331466831);

         try {
            lf var18 = var1.G().ap().a(var2.aK());
            var15 = var18.bA() == null ? S.d("UVk=", 1279867047) : var18.bA().q();
         } catch (Exception var10) {
            var15 = S.d("HZaQDECi", -112935155);
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "deaLKXGiqJniPFi84ThnO+cVMXR99zt33AW3oJSnbBWAoTBss43ixlwUN8BF+3Sjb17OpqzcYhSLoHjc9HrusmfiqkumE8VtCXcfDCGsu00gD2wpQRoeThn5ErnE7vJdBufSci6/pSC9zw==",
                     -2007722256
                  ),
                  var3,
                  var1.f.p(var12).c().f(),
                  var13,
                  var2.bA() == null ? S.d("iqA=", -815133938) : var2.bA().q(),
                  var15
               )
            );
      }

      if (var3 == 292 && !this.demoShotB) {
         this.demoShotB = true;
         avj.a(var1.v, S.d("z5EmckKJe4+F/drUpo+boY+gTGJoojT9tEG9sg==", 976038486), var1.d, var1.e, var1.b());

         try {
            Files.write(
               new File(var1.v, S.d("TNMC/3PZXiYMhYwwbxhFxw==", 1015979096)).toPath(), this.clutchLog.toString().getBytes(S.d("Z6oShk6qDnCU0A==", 903001971))
            );
         } catch (IOException var9) {
         }
      }
   }

   public static boolean wanted() {
      return System.getProperty(S.d("jhvXB9sUqALg7lSUcqmIVK4i++U=", -2016685263)) != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         ave var2 = ave.A();
         this.ticks++;
         if (var2.h != null && var2.h.bn() <= 0.0F) {
            var2.h.cb();
            var2.a(null);
         }

         if (System.getProperty(S.d("hrYeoA41TkOG0gBghFOwjAfbeGQd2eoZ3PwxMB5e", -1646794312)) != null && this.ticks == 60) {
            StringBuilder var26 = new StringBuilder();

            for (Tab var31 : ClickGui.allTabs()) {
               if (!var31.aggregate) {
                  for (Tab.Module var37 : var31.modules) {
                     var26.append(var31.title).append(S.d("Do42LEn9", 866062468)).append(var37.name).append('\n');
                     boolean var39 = false;

                     for (Tab.Section var43 : var37.sections) {
                        var39 |= var43.title != null;
                     }

                     HashSet var42 = new HashSet();

                     for (Tab.Section var45 : var37.sections) {
                        boolean var46 = var39 && var45.title == null && !var45.settings.isEmpty();
                        boolean var13 = var45.title != null && !var42.add(var45.title);
                        var26.append(
                           var46
                              ? S.d("uaPTfKB2FvIOLCRhMfiZ6mDGe/hOvTq2sByVU7Ca", 1412815998)
                              : (
                                 var13
                                    ? S.d("rpotw2STLJYNGk/JcuVsKXSk", 1439957468) + var45.title + S.d("7ECvLQ==", 554052900)
                                    : S.d("Rxzc+ktS", -1543414746) + var45.title + S.d("H5mCeQ==", 763730915)
                              )
                        );

                        for (Setting var15 : var45.settings) {
                           var26.append(S.d("hVV93vxJ8i0=", -1672913440)).append(var15.label);
                           if (var15 instanceof Setting.Mode) {
                              Setting.Mode var16 = (Setting.Mode)var15;
                              var26.append(S.d("lOU0APj5", -590602958)).append(String.join(S.d("5Q8POrCf", 311474273), var16.options())).append('}');
                              StringBuilder var17 = new StringBuilder();
                              int var18 = 0;

                              for (String var22 : var16.options()) {
                                 if (var16.optionTip(var22) == null) {
                                    var17.append(var22).append(';');
                                 } else {
                                    var18++;
                                 }
                              }

                              var26.append(S.d("WRW+RWTAtKD+vbklcq0=", -139062285))
                                 .append(var18)
                                 .append(S.d("nVAk397V1YEVWFBENkIc1dwN", 1143814481))
                                 .append(var17)
                                 .append(S.d("ybEiRnJgVek4qw==", -537998142))
                                 .append(var16.tooltip());
                           }

                           var26.append('\n');
                        }
                     }
                  }
               }
            }

            try {
               Files.write(
                  new File(var2.v, S.d("JWFodjdId1I2d42etYVF6Vi3OM75YA==", 1964247195)).toPath(),
                  var26.toString().getBytes(S.d("By2UlhSbyF54SQ==", 1066028319))
               );
            } catch (IOException var23) {
            }

            var2.m();
         } else if (!this.worldStarted) {
            if (var2.m instanceof aya && this.ticks > 40) {
               this.worldStarted = true;
               adp var25 = new adp(0L, adp.a.c, false, false, adr.c);
               var25.b();
               var2.a(S.d("tIrZFgKzTxGE/JD7A4zffJzK2Rk=", -569877418), S.d("3fexXAPiD7gUr2w0FkdVs+9PQ6c=", -888230589), var25);
               this.ticks = 0;
            }
         } else if (var2.h == null) {
            this.ticks = 0;
         } else if (System.getProperty(S.d("LxF2mdhrVwJNrc1XSvAKEhhfcMY=", -76123277)) != null) {
            this.profTick(var2);
         } else if (System.getProperty(S.d("Xa5IZYn9cdMW7F0Fj7dJjSrXZ32aWN0+Su93OdJaotqievE1YtgJiAER", 134779362)) != null) {
            if (this.ticks == 20) {
               var2.a(new RenderTest());
            } else if (this.ticks >= 30) {
               avj.a(var2.v, S.d("J3ONDkrTaolKkQwY4j2pUIqZCatwEusl8NXxKLTU7C6GP170PJOtBg==", 1268468031), var2.d, var2.e, var2.b());
               var2.m();
            }
         } else if (System.getProperty(S.d("rV4iYAmcbyRXex4yM3FTDnXwzZlTijGriqvhGvhpXJM=", -2008120527)) != null) {
            if (this.ticks <= 110) {
               this.clutchTest(var2);
            } else if (this.batch.tick(var2, this.ticks - 110)) {
               this.batch.write(var2);
               var2.m();
            }
         } else if (System.getProperty(S.d("clQkzqjrMm/uX/HY1tTYUXWUM+Z0s+Rrov25KLoiPpTFog==", 591140594)) != null) {
            this.clutchTest(var2);
         } else if (System.getProperty(S.d("tO5g+rCDVzAPLi9NN8RvSh5JzY7HQ+i0hA4J1Kau8DI=", 620880094)) != null) {
            this.nukerTest(var2);
         } else if (System.getProperty(S.d("+ZOWGjozlGaIOSN1/tNDe6+i/7DO4IBBIGgKDr+zyoguFxv+Frq+wg==", 1833315804)) != null) {
            this.bedplatesTest(var2);
         } else if (System.getProperty(S.d("XsMJ8BxWRTvgbHbCBgD1PK29Qjnvr9mAt20DXCM7EhY=", -724132129)) != null) {
            this.timerTick(var2);
         } else if (System.getProperty(S.d("MvC0tJiEcgkEkBMyOQYRLWSuCQJ3C65i8166Kg05W7N1IVdr3Fs=", 1980845056)) != null) {
            this.bedBreakTest(var2);
         } else if (System.getProperty(S.d("FzlXJg553jVxCML/dhN0c7LNe0cyjcGnxLqRr172sPF2bwQQVAU=", -610542267)) != null) {
            this.autoToolTest(var2);
         } else if (System.getProperty(S.d("5s5v4DetrdkmFVfEY80WWEO1ueQNecrhXg/qQ6Xxtg3PNQ==", -1091693044)) != null) {
            this.configTest(var2);
         } else if (System.getProperty(S.d("xApSB3fXedAhJLyEFN35lbiNvI1w8f+PuN7iFAfDmyop9rIQ", -229876362)) != null) {
            this.modeTipTest(var2);
         } else if (System.getProperty(S.d("QxMWzLiSzLFsQvaaoa8xuqOoiVUOgOnJ3aFGNsHZ8R+75C5s/AY=", -549049064)) != null) {
            this.dropdownTest(var2);
         } else if (System.getProperty(S.d("zuG+p41sj1lTB34mTSz9hpMPkmcFr3/dsUYJqf+fTtTuAJ5cnpwjMA==", -1998659206)) != null) {
            this.antiPearlTest(var2);
         } else if (System.getProperty(S.d("n8+2bVGVyMOrJ2z1UNQCvykad+9CPeVcilDqACgs", 1315582868)) != null) {
            this.againstWallTest(var2);
         } else if (System.getProperty(S.d("XT984qdZNnJJUaOhwuvyDOUQdqRa+pAktrBv2yDAegZ83lIY", -783141315)) != null) {
            this.velocityHoldTest(var2);
         } else if (System.getProperty(S.d("tjKgk9AE5Ag2SGIBbGX4gQJGhBW9KQrcWGD6bPFNE28lSg==", 49239103)) != null) {
            this.batch2Test(var2);
         } else if (System.getProperty(S.d("c6NMQKOtflNIgzn5a/oDSVjbRgjYkTS6DKI2u40Le28=", -633333769)) != null) {
            this.viewClipTest(var2);
         } else if (System.getProperty(S.d("jP3djfjGOalGn8eUO2J3p5VboxTaF67Vy48xmQ==", -1965207759)) != null) {
            this.licenceTest(var2);
         } else if (System.getProperty(S.d("DCZA+sk+23O4SNslz6T418EFTpPPjlqTNWq1J5nzBuk=", 1285871642)) != null) {
            this.bedWarsGuiTest(var2);
         } else if (System.getProperty(S.d("almccbAkPv4rR8cZHB4A/djM6rQgM+T84M+CXzy2mWuBwA==", 1065354289)) != null) {
            this.clickTest(var2);
         } else if (System.getProperty(S.d("Un1q49mx+X6s/RLb01obaMJpCsfXeGUdBROk6Xxy7Bu8PEiJ", 288996976)) != null) {
            this.visualsTest(var2);
         } else if (System.getProperty(S.d("RVY2WLoRX0Th8oiT3yv41H3eWB8AfHsUXIjXt3H2Blgw7a6B9K4=", -166938897)) != null) {
            this.bridgingTest(var2);
         } else if (System.getProperty(S.d("zRnliheE1f/YavOMzds2c8u9CM5Bi0QLDIJIxQfq4/pPf3hs", 1387141976)) != null) {
            this.placersTest(var2);
         } else if (System.getProperty(S.d("a6CaLyXW5zIxH0pzCJ6qc4BkVLhUIp3Os/gRct5b8x4xhw3a8EI=", 1061236958)) != null) {
            this.fireballTest(var2);
         } else if (System.getProperty(S.d("4VS59fjESdVTdZEm+KgfMFE3voxGUoS9m7lOeEXwYcxaSA==", 1199699768)) != null) {
            this.fisherTest(var2);
         } else if (System.getProperty(S.d("C+DJyMVsIcFkr71GVz4dGRoggf4ixFnB59yfIy7r", 805780923)) != null) {
            this.swapTest(var2);
         } else if (System.getProperty(S.d("VbM9iFp66ywP4W9csr+uS7iaC+BUt3P7zWVC1Ti8", -642856022)) != null) {
            this.demoTest(var2);
         } else if (this.page == -1 && this.ticks < 80) {
            String var24 = System.getProperty(S.d("rCoZCxXS32JcBoT96/MWsSw/gP43ncLESDcYRXMK", 759962388));
            if (var24 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().guiFontProp().set(var24);
               Snowy.instance.getGuiConfig().listFontProp().set(var24);
               Snowy.instance.getGuiConfig().noticeFontProp().set(var24);
            }

            String var27 = System.getProperty(S.d("Yt7JQt03MF8Mv1WmoJkzjQxQJSptIcLxq6/5gA==", -946680604));
            if (var27 != null && this.ticks == 1) {
               for (Tab var33 : ClickGui.allTabs()) {
                  for (Tab.Module var38 : var33.modules) {
                     for (Tab.Section var10 : var38.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Mode
                              && S.d("SUAqR6oj1V6gglOo+jvuJfW9XfxZ4rvI", 1870929975).equals(((Setting.Mode)var12).property().getName())) {
                              ((Setting.Mode)var12).choose(var27);
                           }
                        }
                     }
                  }
               }
            }

            String var30 = System.getProperty(S.d("PqVMB3WCJwqSyrpRq0HRtOky74V/qDTSim6oo/wgrgQ=", 757894767));
            if (var30 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().themeProp().set(var30);
            }

            if (System.getProperty(S.d("/FtdO4xRxaD3+r1/r9eYHnIsFJwebp2ThjN1Mjmr+Yw5Ug==", -1461292164)) != null && this.ticks == 1) {
               t var34 = Snowy.instance.getBedESP();
               var34.panelProp().set(true);
               var34.themeColourProp().set(false);
               var34.bedFillProp().set(true);
               var34.bedOutlineProp().set(true);
            }
         } else {
            String[][] var3 = this.pages();
            int var4 = Integer.getInteger(S.d("iGo1YsXj/EWbraoDrGhBlHowrgpnJlnbp2FpQ5Zk/xhK5w==", 1128025133), 0);
            boolean var5 = var4 > 0 && this.page >= 0 && var3[this.page].length > 2 && S.d("QPeN6xx6", -1752505651).equals(var3[this.page][2]);
            if (var5 && this.ticks >= 10 && (this.ticks - 10) % 3 == 0 && (this.ticks - 10) / 3 < var4) {
               avj.a(var2.v, String.format(S.d("Ppwd6P3+LFRqQCxlatgafkJojPCiXCaByFax+w==", 174156086), (this.ticks - 10) / 3), var2.d, var2.e, var2.b());
            }

            if (this.page >= 0 && this.ticks == 25) {
               String var6 = var3[this.page].length > 2
                  ? String.format(
                     S.d("e7ZJqe/DFPjTqDyUYvjZtknXoPbrh8+6s/G7CGog0uszugxT", -1920386870),
                     this.page,
                     var3[this.page][1].replaceAll(S.d("28EaiDB2evShuHpGMvc/WoN0QqF7bm3W", 438556698), ""),
                     var3[this.page][2]
                  )
                  : S.d("5oNLqlQi73AijmkZ7fdegvGvn4I=", 1785888006) + this.page + S.d("skwe7lShigA=", 1631497349);
               avj.a(var2.v, var6, var2.d, var2.e, var2.b());
            }

            if (this.page == -1 || this.ticks >= (var5 ? 12 + var4 * 3 : 30)) {
               this.page++;
               this.ticks = 0;
               if (this.page >= var3.length) {
                  var2.m();
                  return;
               }

               if (S.d("+Y8PLwP0mwQzWg==", 616219952).equals(var3[this.page][0])) {
                  var2.a(new axu() {
                     public void a(int var1, int var2x, float var3x) {
                        a(0, 0, this.l, this.m, -15330768);
                        avn var4x = Snowy.instance.getGuiConfig().guiFont();
                        String[] var5x = Draw.iconModules();
                        byte var6 = 6;
                        int var7 = this.l / var6;
                        byte var8 = 34;

                        for (int var9 = 0; var9 < var5x.length; var9++) {
                           int var10 = var9 % var6 * var7 + 10;
                           int var11 = var9 / var6 * var8 + 8;
                           Draw.icon(Draw.moduleIcon(var5x[var9]), var10, var11, 18.0F, -34120);
                           var4x.a(var5x[var9], var10 + 24, var11 + 5, -1);
                        }
                     }
                  });
                  return;
               }

               if (S.d("xahig8fnyrn+S1AQrtzo1ihf", 2057444446).equals(var3[this.page][0])) {
                  var2.a(new BedPanelEditor(null));
                  return;
               }

               if (S.d("CNplKZqk", 475489820).equals(var3[this.page][0])) {
                  var2.a(null);

                  for (Tab var7 : ClickGui.allTabs()) {
                     for (Tab.Module var9 : var7.modules) {
                        if (S.d("UpA7/nzjRctxYgRy0V9xm6pfrK3c6YgO", -1335015722).equals(var9.name) && var9.setter != null) {
                           var9.setter.set(!var9.getter.get());
                        }
                     }
                  }

                  Snowy.instance.getAnticheat().samplePopup();
                  return;
               }

               ModernGui.showPage(var3[this.page][0], var3[this.page][1]);
               if (var3[this.page].length > 2) {
                  if (S.d("mX72hfgG", -1669873901).equals(var3[this.page][2])) {
                     ModernGui.scrollToEnd(var3[this.page][1]);
                  } else {
                     ModernGui.scrollToTop(var3[this.page][1]);
                  }
               }

               if (S.d("1qAd7cUF", 312689150).equals(var3[this.page][1])
                  && System.getProperty(S.d("N2WW2cYEPtgdETqazJTMbRStSSEFReO6bsDx0rLWL6Irgg==", -787654963)) == null) {
                  ModernGui.scrollToEnd(S.d("PZE/tGB6", 1624359905));
               }

               if (S.d("XuOiKoK35rMr/STT4CUBRSiWxfWEGg==", -529669888).equals(var3[this.page][1])) {
                  ModernGui.menuToOpen = S.d("MxzWVwnwUsb+ilEo", 1245923895);
               }

               var2.a(new ModernGui());
               Mouse.setCursorPosition(var2.d - 4, var2.e - 4);
            }
         }
      }
   }
}
