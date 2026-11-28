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
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_3i;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_41;
import com.snowy.z.c;
import com.snowy.z.e;
import com.snowy.z.l;
import com.snowy.z.o;
import com.snowy.z.s;
import com.snowy.z.u;
import com.snowy.z.z;
import com.sun.management.ThreadMXBean;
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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_06007608;
import net.minecraft.unmapped.C_06774341;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_34253829;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_46155730;
import net.minecraft.unmapped.C_49202226;
import net.minecraft.unmapped.C_51094326;
import net.minecraft.unmapped.C_51413985;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_54810664;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_61837504;
import net.minecraft.unmapped.C_66561723;
import net.minecraft.unmapped.C_70668269;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_85740840;
import net.minecraft.unmapped.C_88014908;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_95462098;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_06007608.C_36868821;
import net.minecraft.unmapped.C_24654288.C_25850426;
import net.minecraft.unmapped.C_94816707.C_11587539;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ShotTour {
   private static final String[][] FEW_PAGES = new String[][]{
      {S.d("zBLz0axckY/vsrJL", -797259653), S.d("ug0yucUvQ7pyxZGgoxiKQGq4", -1616410803)},
      {S.d("qOeVyUYA9dz43oeL", -111243308), S.d("ZocmiN4a0diqYjwc3XSetxeLL70OnLCn8qk=", 1150309023)},
      {S.d("KXnTmn7+QsAqM+xk", 1656618038), S.d("NGDsTJgQazngE6UzCgcLu6iIhnqPRBe/yXM=", -1549802210)},
      {S.d("u6uVTOMQqy+hUsi8", 399148131), null},
      {S.d("tmbY1S9uIjlbANFUOHKIHD/r", -1067431409), S.d("D0NrNO0r", -587830993)},
      {S.d("n2N0R+PimvSgwC0pm2E=", -1055194428), S.d("x05KbCafjv8d82EP1h0NlY2/OjCtjw==", -1853031482)},
      {S.d("q5VOzlk2", -1799290878), null}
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
   private C_42232651 profTarget;
   private final StringBuilder b2Log = new StringBuilder();
   private final StringBuilder bwLog = new StringBuilder();
   private ModernGui bwGui;
   private final StringBuilder ckLog = new StringBuilder();
   private C_85589673 ckInv;
   private int ckLast = -1;
   private final StringBuilder ckTaken = new StringBuilder();
   private final StringBuilder vcLog = new StringBuilder();
   private final StringBuilder modeLog = new StringBuilder();
   private ModernGui modeGui;
   private final StringBuilder velLog = new StringBuilder();
   private InboundPackets.Hold velHold;
   private final StringBuilder wallLog = new StringBuilder();
   private C_54810664 wallEnemy;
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
   private C_32594356 judgeSpot;
   private Map<C_32594356, Boolean> judgeSeen = new HashMap<>();
   private int judgeOk;
   private int judgeBad;
   private C_94584382 judgeEye;
   private int judgeNextBad;
   private int safeStops;
   private int wirePlaced;
   private int wireTurned;
   private int wireMisses;
   private int wireSame;
   private int wireRestored;
   private int judgeSame;
   private C_24654288 judgeHit;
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
         if (System.getProperty(S.d("gSyPkfWswZIkZFgJ8XA/pEAOjlCr64nhczM/hQ==", -565644955)) == null) {
            this.PAGES = FEW_PAGES;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = System.getProperty(S.d("nyi6859J5JqDxGEmHpKF+3WDNbrLjVTBb62x0p54", -495034502));
            List var3 = var2 == null ? null : Arrays.asList(var2.split(S.d("prY=", 1049104641)));

            for (Tab var5 : ClickGui.allTabs()) {
               if (!var5.aggregate) {
                  for (Tab.Module var7 : var5.modules) {
                     if (var3 == null || var3.contains(var7.name)) {
                        var1.add(new String[]{var5.title, var7.name, S.d("825izJF2", 23797414)});
                        var1.add(new String[]{var5.title, var7.name, S.d("AHd/xQLw", -1641165260)});
                     }
                  }
               }
            }

            if (S.d("XezGZcWCF7t2sfcy", 2040295984).equals(var2)) {
               var1.add(new String[]{S.d("9xqMZ/s5Wf8Ry5fnYd5ZsY1L", -2007772733), null});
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

   private void profTick(Minecraft var1) {
      if (this.ticks == 1) {
         for (Tab var32 : ClickGui.allTabs()) {
            for (Tab.Module var44 : var32.modules) {
               for (Tab.Section var54 : var44.sections) {
                  for (Setting var60 : var54.settings) {
                     if (var60 instanceof Setting.Toggle && S.d("MNDM0w4tt5zqhEzHLcI=", -449262747).equals(((Setting.Toggle)var60).property().getName())) {
                        ((Setting.Toggle)var60).property().set(false);
                     }
                  }
               }
            }
         }

         var1.f_58088711.f_35709851 = 260;
         var1.f_58088711.f_70387569 = false;
         var1.f_58088711.f_30564865 = false;

         for (Mod var33 : Mods.all()) {
            var33.enabledProp().set(false);
         }

         for (Tab.Module var34 : ClickGui.switchableModules()) {
            if (var34.setter != null) {
               var34.setter.set(false);
            }
         }

         String var28 = System.getProperty(S.d("ZTTxCZbqwbuxsYeoEoYCGgqw6ddY6PcoAWIOFQfq", -823793179));
         if (var28 != null) {
            C_57778754 var35 = var1.f_28396371;
            var35.m_83442988(S.d("StPifiC2de1Trgx9rf+j6L8Wp8jKVWMR6g08SFfo+Mdf8bIVKK6Xjbziljvw9sRR/3XEGn8q6lZiig==", -1564422980));
            int var39 = Integer.parseInt(var28);

            for (int var45 = 0; var45 < var39; var45++) {
               double var51 = var45 % 12 - 6;
               double var58 = var45 / 12 - 4;
               var35.m_83442988(
                  String.format(
                     Locale.ENGLISH,
                     S.d(
                        "Lot3aNQszJUGke5uh2ZdYwwRQZsD6ykwsCFBIOOYQHjI1DpO8i0yTmcIAoOEoVIqxj3flu1yBDrEHHOiWQUfyuHeD3x/DrS58aKbOFNHboN7C7ZiGhT7LbthEOQ5tJt/3xZEei/312aHts5BqnrAdiI5FfAgGQLJSIw2kad4JvyS5QKas60=",
                        478233023
                     ),
                     var51,
                     var58,
                     var45
                  )
               );
            }
         }
      } else {
         String var2 = System.getProperty(S.d("WXnFE6IUDPstH+/qI+2J/9IYp4HEvcQcfhYpPL6FiqbAfQ==", -139822274));
         if (var2 != null && this.ticks == 30) {
            this.profCrowd(var1, S.d("aq8nNA==", 1007220571).equals(var2));
         }

         if (System.getProperty(S.d("/hBzfUvmdmvQz9w4gJWqY4svYrqOdU8Ky1erKw==", -1985847449)) != null && this.ticks == 32) {
            String[] var3 = new String[]{
               S.d("C1KtRmC0sn4JjA==", 2125409083),
               S.d("YPvRG70UAMmGvnFYFIH17Q==", 857150883),
               S.d("Kbr6YdgrdMYhPMGJIMz/djdW", -52151045),
               S.d("BvJ7j8wBMlaBlUgJwhdKQYDIkkSHP0ly", 713564564),
               S.d("Pb3bprmmRVsXg8vsRwVZGw==", -724510053),
               S.d("i8NNOuRQTl2uvx5a", -1872266057),
               S.d("17r1edaa2raerD+WXQPR1i6g", 1230726253),
               S.d("NPos/mSU5lAzBIXF", 1901830198),
               S.d("+81l9k2g0I1xbR+G4w02h5HOxZ4=", -1191117378),
               S.d("W6xR2tdBwCHG+kqp", 2059633372),
               S.d("rlr3Mzgp/2wv+rKuYVhx7iPvQYI=", -610270556),
               S.d("KqtNiL1sMnT3qg2qwSYAIYIQ", -1800306811),
               S.d("ssWpJ8o5GbpstAmsNFUnPzWkpqV5hQ==", 1251513767),
               S.d("hJ4Cl7NcbIa+HsdlWgLNFqucBneiww==", -1365236342),
               S.d("TIVXyz2NQYikPuMp", -980739044),
               S.d("IaZEf8H3aZScGT9SlbwgESjW8yedIsbmZg8=", 1080812527),
               S.d("ikRuz11IwgNlHuKWtQ4DsxdOAbo=", -1735336352),
               S.d("6KB9EQiZ9iRyAwcQuSJD0QQSF489XA==", -101310110),
               S.d("WL7nk53/DhHOyyB0SBo=", 726935906),
               S.d("PPvSzWKssHtz6GNlKA0=", 627439180),
               S.d("izE0EIyxxmLLSA==", -566144742),
               S.d("IC2PW2BSyBCFCrh6qvZadAp99E1dwg==", 4535170),
               S.d("h2maox0bTl+3qwM8gvJCXDAdEAo=", -1223335975),
               S.d("CNavEzrWuIZ9o9d7JoKfLbTX", 248969046),
               S.d("ksaRRBp7CsjpwLKQLai72kW5", 687416473),
               S.d("AmMcACw2k5WB1YgqWCjcS8/of74=", -1166435302),
               S.d("wNBmTusHe5jesG0X75ecoO4xh9k=", -112901446),
               S.d("LO8NaQdobr8RJpZvK13zU+7U", 1443796568),
               S.d("qdNNGuKShct0nVxrJuzuO0tOzc0=", -620367922),
               S.d("t5q+jgU0uT2UrscB", 1578022463),
               S.d("gnyMM6ghqJPY2weEN3hFZxaz", -1236680612)
            };
            StringBuilder var4 = new StringBuilder();

            for (Tab var6 : ClickGui.allTabs()) {
               for (Tab.Module var8 : var6.modules) {
                  if (!skipped(var8.name, var3)) {
                     for (Tab.Section var10 : var8.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Toggle && S.d("8aDgrdYIj+0rr+c4nsM=", 152272676).equals(((Setting.Toggle)var12).property().getName())) {
                              ((Setting.Toggle)var12).property().set(true);
                              var4.append(var8.name).append(S.d("msAevA==", 95376069));
                           }
                        }
                     }
                  }
               }
            }

            for (Mod var46 : Mods.all()) {
               if (!skipped(var46.name, var3)) {
                  var46.enabledProp().set(true);
                  var4.append(var46.name).append(S.d("vNvNxA==", 824359167));
               }
            }

            this.profLog.append(S.d("CCOzYjpyvL4=", 1221156789)).append(var4).append(System.lineSeparator());
         }

         if (var2 != null) {
            var1.f_92501186 = true;
            if (S.d("Q7/OGA==", 600331081).equals(var2) && this.ticks > 30 && this.ticks % 40 == 0 && this.profTarget != null) {
               Mods.onSend(new C_94816707(this.profTarget, C_11587539.f_13181237));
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
               .append(S.d("XGVNYjxTsnMA0RiFrM8=", -909522495))
               .append(System.getProperty(S.d("3EUwDRzDokFuq0GkoaFRpaPveBnFZVcoKGxPkEtnwiiUKQ==", 1876751796), S.d("RPY=", 2007188000)))
               .append(' ');
            this.profLog
               .append(S.d("vSkpITaUKVEBFw==", 348816005))
               .append(System.getProperty(S.d("YWR5z8zeqkiz+G4/ibpTzORQCDdVPqd+DSbd9m7n", 1140919972), S.d("0i8=", 1003038621)))
               .append(S.d("K7jF43Rw13PS5ej9rZHa+YapaqFFSbZSJ/y157xKqPo=", 499055968))
               .append(var1.f_26407825.f_97717459.size())
               .append(System.lineSeparator());
            this.profLog
               .append(
                  S.d(
                     "LhPOV/lwvzoRXqpjpoSziLx6+Pg/WBk+kjXet44xaX4ZtTeDdBwMLA4QdU1rfTatRQ/Nqr4rm95JTEMc2EN2QJ/BypTDiVhjxz1QvXiFOyTdldBx/iO3iB7hbXCVsOlHrF/0r7JBS0d+4DsUPb8vPdSc+ZY7PC03wpfcknTNnrElywknBNmH22+d8T3+bWvmNdE=",
                     1652668024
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
                        S.d("XU567EVImDEgw1NYU8VnltcgXfo+XYzctHrnZ+wTzm5v7UZwLqv0EF6CrY7nwh7qgyMoL6zbbbG9fHKhlA8=", 287091860),
                        (this.ticks - 60) / 20,
                        Minecraft.m_10005242(),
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
                  .append(S.d("z/WI19DMGKzoaFAFBPfKjyGh8JeHcPBreoxXkedNWeNWb3N41d71OJkWdZA5l62a57gW3yL2zmhp9A==", -589322070))
                  .append(System.lineSeparator());
               this.profLog
                  .append(
                     S.d(
                        "A+/xWCKj1hlNMuIvoRMJEN4KwGRfWQ9tgDz9IeF45axXbfT0JMRm67521ZvTi91l6Tvd9jTjxtNCvIxsxvy2jggFEkmYo8JFhZbnwW7PKSgOMaio8m5O8mxpeFwsKQ==",
                        -982412828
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
                           S.d("4W88DKHhMY1sUt6pgasS/ErOpmZmwO8EaPMkoGER8MJeMv7vhOH9ueqJlrc=", -1995586150), var42.getKey(), var48[2], var52, var59, var62
                        )
                     );
               }

               this.profLog
                  .append(System.lineSeparator())
                  .append(
                     S.d("x2MTh72TdcrRMDtjRqdzuTtsReu/xz8blxR02GBUWbBNXqjsma3s0VGbuu2sPGRCkY14/3IgAxadgF08IsPzDJi840Nj+OJMOFySoNwTHCFEeRd5mOp/N7fV", 629647835)
                  )
                  .append(System.lineSeparator());
               this.profLog
                  .append(S.d("15MCh+rMBe0nhccieeGDfVmNrYyeH6R467BIj6WtCq0ZSYPD9OnhymKHxFhQHN5kCq8+RSbp5lpaoYvP+eM=", -1088708714))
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
                           S.d("UK3UiHarTR3xM/sw3PEYJKHlQhgUFIy8WclPb+9GV2wPWA==", 1631912268),
                           var53.getKey(),
                           var56[2],
                           var56[0] / 1000000.0,
                           var56[1] / 1048576.0
                        )
                     );
               }

               try {
                  Files.write(
                     new File(var1.f_25803373, S.d("ajthz0VMV14qmUa5iiGDVg==", 841769327)).toPath(),
                     this.profLog.toString().getBytes(S.d("aGNthpNzUxPurA==", -1534170097))
                  );
               } catch (IOException var24) {
               }

               var1.m_12353564();
            }
         }
      }
   }

   private void profCrowd(Minecraft var1, boolean var2) {
      C_57778754 var3 = var1.f_28396371;
      var3.m_83442988(S.d("WrfNvI5/SC2BvCB7NAa5l+YqMCiOJA==", 1006467899));
      var3.m_83442988(S.d("571hj2F/KGYO373GUlRpNw7jS0opO2KmRUISL7UZedBqvF72ooG06rr+EEsR6A==", -591115989));
      var3.f_29439708.f_13682807 = 0;
      C_54810664 var4 = null;

      try {
         Field var5 = C_88014908.class.getDeclaredField(S.d("DiqWdwkggw8SEI0QDYaKhqM8Kmaujia0I/A=", 1141830648));
         var5.setAccessible(true);
         Map var6 = (Map)var5.get(var1.m_55181026());

         for (int var7 = 0; var7 < 16; var7++) {
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("eXOXbpgRLioVWA==", 357841522) + var7);
            var6.put(var8.getId(), new C_97147141(var8));
            C_54810664 var9 = new C_54810664(var1.f_26407825, var8);
            double var10 = var7 * Math.PI * 2.0 / 16.0;
            double var12 = 4.0 + var7 % 4 * 2.0;
            var9.m_03000503(var3.f_78826675 + Math.cos(var10) * var12, var3.f_31030949, var3.f_97691941 + Math.sin(var10) * var12, var7 * 22.5F, 0.0F);
            var9.m_37260269(0, new C_88708284(C_97448347.f_77207181));
            var9.m_37260269(1, new C_88708284(C_97448347.f_01813703));
            var9.m_37260269(3, new C_88708284(C_97448347.f_58688586));
            var9.m_37260269(4, new C_88708284(C_97448347.f_79843933));
            var9.m_40441167(4.0F + var7);
            var1.f_26407825.m_34714727(-5000 - var7, var9);
            if (var4 == null) {
               var4 = var9;
               this.profTarget = var9;
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }

      C_98888256[] var15 = new C_98888256[]{C_97448347.f_74174800, C_97448347.f_23360342, C_97448347.f_38743102, C_97448347.f_80605201, C_97448347.f_62555155};

      for (int var16 = 0; var16 < 30; var16++) {
         C_06774341 var18 = new C_06774341(
            var1.f_26407825,
            var3.f_78826675 + var16 % 6 * 1.3 - 3.0,
            var3.f_31030949 + 0.1,
            var3.f_97691941 + var16 / 6 * 1.3 + 2.0,
            new C_88708284(var15[var16 % var15.length], 1 + var16 % 5)
         );
         var18.m_86927822();
         var1.f_26407825.m_34714727(-5100 - var16, var18);
      }

      if (var2) {
         for (Mod var19 : Mods.all()) {
            String var20 = var19.name;
            if (S.d("7I/1Bgpq", -1503047903).equals(var20)
               || S.d("AhpHHIwdvBTQTA==", -1580874226).equals(var20)
               || S.d("ucMMHFSbhQv8fmxImALYaA==", 917266540).equals(var20)
               || S.d("rkwGUSMaPVAYscJ9ra14DX2/", -407633253).equals(var20)
               || S.d("2s0L2vXh27IsTHQmIpcbS/ODnxk=", 1312154967).equals(var20)) {
               var19.enabledProp().set(true);
            }
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
         setOpt(S.d("hX3I8+epVTcRWmRWbin+f5PA", -305511747), S.d("TdcHKJyra6yoz8IJbT2D7fQ6", -543057112), true);
         Snowy.instance.getNickHider().enabledProp().set(true);
         if (var4 != null) {
            Mods.onSend(new C_94816707(var4, C_11587539.f_13181237));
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

   private void clutchTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 == 20) {
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var2.m_83442988(S.d("2bkEyDXopsjAHp8RfFf2v+6mDztStw==", -1202306219));
         var2.m_83442988(S.d("uaPKed9AwKFyiM0r3cGRTgQX", 1891277190));
         var2.m_83442988(S.d("U6x+E4KcL6/xHQy42ZyxGNBwvXU/+azH9fNYTY73Fo0=", -5818432));
         var2.m_83442988(
            String.format(
               S.d("qhqh0q8yxupBEzGkZJJWWjwGRnO6p9NRjCELJi5wlaPpGVVGhiq9KG9qDWcilCRlq9paTAgw", -563131165),
               this.clutchX - 8,
               this.clutchZ - 8,
               this.clutchX + 8,
               this.clutchZ + 8
            )
         );
         var2.m_83442988(
            String.format(
               S.d("vLS5D25G4AtDm1gNNsrFGSl7Jr+47KKhlCAcGgh/NpK5hYgDAbxwGwqk5oxaujK/0T60EEVmF1x2Vg==", 1400914374),
               this.clutchX,
               this.clutchZ - 5,
               this.clutchX,
               this.clutchZ + 5
            )
         );
      }

      boolean var4 = S.d("bf9LyULygRVdag7aIMDNug==", -906538686)
         .equals(System.getProperty(S.d("WVtGIa5NmPhmkQ50ZL7VLYLl3gw4t5jBOeaOvNDuwqu06A==", -1810432220)));
      boolean var5 = var4 || S.d("H31KbFAsXuw=", -451807963).equals(System.getProperty(S.d("ax4GogZZpy0h4pPVvVNNZBffAARbDMT13uCk+VjGGA2KAg==", -1480659757)));
      if (var4 && var3 >= 60 && var3 < 100) {
         C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), true);
      } else if (var4 && var3 == 100) {
         C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), false);
      }

      if (var3 == 40) {
         var2.m_83442988(
            String.format(
               S.d("aJoGjeKeIx320WS3puArkJ9gpmRSX8z9+7ijUtaDTqsQKQiDEwz2Ta8kcDs=", -942463581),
               this.clutchX,
               this.clutchZ,
               var5 ? S.d("WguhbjMglZXBRQ==", -1338900354) : S.d("LQw002XruvCmmz52", -690667527)
            )
         );
         var2.f_77844715.f_86452611 = false;
         var2.m_83442988(S.d("WiJC12pPk4z2bMC4lC+EIgBdn4nY7GGeNqBVZc9Drf8=", -556657981));
      }

      if (var5) {
         if (var3 == 60) {
            var1.m_52715402(null);
            C_23708450.m_57566831(var1.f_58088711.f_46759128.m_31350030(), true);
         }

         if (var3 == 100) {
            C_23708450.m_57566831(var1.f_58088711.f_46759128.m_31350030(), false);
         }
      }

      boolean var6 = S.d("/COoMbhD", 597922324).equals(System.getProperty(S.d("h2NY283l/3QeYbPlMQWDzYhT1gW2GaniCIZ7f9Py5/ceVw==", 2004883760)));
      String var7 = System.getProperty(S.d("WMRjwj3/uXLvjDIeN4+qQh7Eo4+os3VsneY=", -1474657567));
      if (var7 != null && var3 == 58) {
         double var8 = Double.parseDouble(var7.split(S.d("3Ns=", -1033712350))[0]);
         var2.m_70517412(var8 < 0.0 ? this.clutchX - 0.29 : this.clutchX + 1.29, var2.f_31030949, var2.f_97691941);
      }

      if (var7 != null && var3 == 60) {
         String[] var15 = var7.split(S.d("NQ8=", -688440214));
         var1.m_52715402(null);
         var2.f_24826402 = Double.parseDouble(var15[0]);
         var2.f_35148123 = Double.parseDouble(var15[1]);
         var2.f_21201587 = 0.0;
         if (System.getProperty(S.d("32/3SUhKRnf+9rJEm8Tf5e8p2BYUS3W3A05UBjtx8asMhsXBHYw=", 1619117290)) == null) {
            var2.f_51635995 = var2.f_08273840 = 10;
         }

         this.clutchLog.append(S.d("VlMfjOuf54BARh/TNj2/gatoiQY=", -925526774)).append(var7).append(System.lineSeparator());
      }

      if (var7 != null) {
         var6 = false;
      }

      if (var3 >= 40 && var3 <= 60) {
         var2.f_77844715.f_86452611 = false;
      }

      if (var3 == 60 && var7 == null && !var5) {
         var1.m_52715402(null);
         C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), true);
         if (var6) {
            var2.m_48388745(true);
         }
      }

      if (var7 == null && !var5 && var3 == (var6 ? 62 : 60)) {
         C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), true);
      }

      if (var3 == (var6 ? 66 : 64)) {
         C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), false);
      }

      if (var6 && var3 >= 60 && var3 < 80) {
         var2.m_48388745(true);
      }

      if (var3 == (var6 ? 80 : 68)) {
         C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), false);
      }

      if (var3 >= 58 && var3 <= 110) {
         c var16 = Snowy.instance.getClutchAssist();

         String var9;
         try {
            Method var10 = var16.getClass().getDeclaredMethod(S.d("yHEl3yM2Zz1G6DzlSrQL4Q==", -1520810265), Minecraft.class);
            var10.setAccessible(true);
            var9 = S.d("7sEsn/66IpzkvQ==", 1287432760)
               + !Claims.blocked(var16, Claims.Resource.LOOK)
               + S.d("QbVHf/orcGrrl1nV", -360396173)
               + !Claims.blocked(var16, Claims.Resource.SLOT)
               + S.d("eeKpcj45fGp7B6pnjToX04zn9zw=", -536709440)
               + var10.invoke(var16, var1)
               + S.d("yPE9rImD3ciPedjlPMmJdO+EHilY5w==", -530825000)
               + field(var16, S.d("RjJREpQLDaiojnoPPfuYIBwY", 948860769));
         } catch (Exception var14) {
            var9 = var14.toString();
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "qY2eUhsgvAw7i8XCgn7fqhsw8o9zPuiZzlOFNkpjpDsjSJOg0EI0HAWBP1WFOn9GE7SqZvs07Y3fF3Akp8dSB00UWcimxf6epPGACT3idCZQhz3bDk2Jf/1RJptnxGrIrpQkWYpVP/nuF97tPxbajo1blHNx/q7zbHyJlFZJ83TxNxZv",
                     1787850921
                  ),
                  var3,
                  var2.f_78826675,
                  var2.f_31030949,
                  var2.f_97691941,
                  var2.f_35148123,
                  var2.f_47825615,
                  var2.m_68650840() == null ? S.d("WWM=", -1685488605) : var2.m_68650840().m_33380262(),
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
                  C_81592558 var12 = var1.f_26407825.m_77852500(new C_32594356(var18, var19, var11)).m_41958956();
                  if (var12 == C_53524147.f_06064716) {
                     var17.append(var18).append(',').append(var19).append(',').append(var11).append(' ');
                  }
               }
            }
         }

         this.clutchLog
            .append(S.d("bsFLvWsrRNYXix++8wmMAoG4B01mhQsVLaN5xoacg1Q=", -902105043))
            .append(var17)
            .append(S.d("eEmDXw==", 1483989485).replace(S.d("6tE4wQ==", 1198620614), System.lineSeparator()));
         this.clutchLog
            .append(
               String.format(
                  S.d("3biXhgGf3U0y76TqNV2RoE8uEhKTY/Fo0ng+GfyQorCxzmLivthIb7NDm4EKsuMwJz521sqay1vD3OR3z1NmZWNbBnuwyEgdo7Mxu3jb", 758050586), var2.f_31030949
               )
            );
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "2NzG3fEhTHNQ8avwWoMBtk6BAefxmyVW2Fr3ah/KK3DgLPTbgd7fEyE7Ft0wyL/MCxHQHBWNBQrSSMkfnHvQFN9AbyIcZYHApCx1Jmn+fs3c06etuUlAydjzfEZ3GovayAsfDmNlFWvEG2rWtYIoVgu+Qx28o6OSWh9Q8Xe0Nvqmv5dVRqFBwtbBE+sjc2fViZD8jaOHSWgzPM3Kg6tlfdeEeWtb6QkjKhlVhr9nHv8=",
                     443569011
                  ),
                  u.placements(),
                  u.turnedAfterPlacement(),
                  u.serverMisses(),
                  u.sameLookAgain(),
                  u.restored()
               )
            );
         C_51413985.m_82944719(
            var1.f_25803373, S.d("WEO8s04wNw9dgwJJy17qOT82lwZCery1K4OFJKXLWlI=", 1526578976), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );

         try {
            Files.write(
               new File(var1.f_25803373, S.d("RNVqgCEXmFR0KAmZhTV6ElxSrDM=", 1051628260)).toPath(),
               this.clutchLog.toString().getBytes(S.d("UUxo2eU/i6snwA==", -981050232))
            );
         } catch (IOException var13) {
         }

         if (System.getProperty(S.d("fkSnwbHeB1gTqCT6tRUVMHXEQz7dNGjpb9Ofk3mOjjo=", 503478707)) == null) {
            var1.m_12353564();
         }
      }
   }

   private void nukerTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         int var4 = C_45510667.m_80489169(var2.f_31030949);
         this.nukerY = var4;
         var2.m_83442988(S.d("bhOrETDtlf+zGIBTeXEjUv+G0dZ6Ow==", 1368731080));
         var2.m_83442988(S.d("AwxUA3pP+Yy2uNRisI/taKHE", 28409282));
         var2.m_83442988(S.d("378214VElVRQABdoi2SnEW+ASDhj4K5SFlcKizHRRRjj8WxCbohIsClajEH6x0/y7w6rpA==", 2024865982));
         var2.m_83442988(S.d("7HFs0ybUjjFuuSHwLzS4eIjq/h9eyQ7g4HpOvgA+7EOxLA==", -990365741));
         var2.m_83442988(
            String.format(
               S.d("sOgmY1ZdoZ7pGOp0zQxnxoWAtd/HUSYGOsVQn9VHbwfi/fh5EvkXT1b1zEkJhVRCPuCNQR+OM1k=", 777165270),
               this.clutchX + 2,
               var4,
               this.clutchZ - 1,
               this.clutchX + 4,
               var4 + 1,
               this.clutchZ + 2
            )
         );
         var2.m_83442988(
            String.format(S.d("RnYKKcev753HT2QF/quftXDZd51lI2re/L7toY6ar3xDcZYgWeM9Ft6bge7svJSk", -1678062904), this.clutchX + 3, var4, this.clutchZ)
         );
         var2.m_83442988(
            String.format(S.d("EVNftNPhqygHughCbE2m0P0ExgmjC41XLi+LU0xh2gizyPeSDiRsSvx3K+KaC+Tz", -1456339152), this.clutchX + 3, var4, this.clutchZ + 1)
         );
      }

      if (var3 == 40) {
         Snowy.instance.getBedNuker().enabledProp().set(true);
      }

      if (var3 >= 38 && var3 <= 160 && var3 % 2 == 0) {
         int var12 = this.nukerY;
         C_32594356 var5 = new C_32594356(this.clutchX + 3, var12, this.clutchZ);
         int var6 = 0;

         for (int var7 = this.clutchX + 2; var7 <= this.clutchX + 4; var7++) {
            for (int var8 = var12; var8 <= var12 + 1; var8++) {
               for (int var9 = this.clutchZ - 1; var9 <= this.clutchZ + 2; var9++) {
                  if (var1.f_26407825.m_77852500(new C_32594356(var7, var8, var9)).m_41958956() == C_53524147.f_06064716) {
                     var6++;
                  }
               }
            }
         }

         String var13 = S.d("Fog=", -1578903493);

         try {
            C_49202226 var15 = var1.m_37046522().m_49852985().m_26937057(var2.m_90846921());
            var13 = var15.m_68650840() == null ? S.d("BPo=", 1393091888) : var15.m_68650840().m_33380262();
         } catch (Exception var11) {
            var13 = S.d("dDnUck47afc=", -587164344) + var11;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "GEzGtIWEv418xLoGP5t0gDrb7Vr58rRS54wTmVsl4TvXiQ+z761n22p1y6wQgGiMREn44I3LuEwLtG8+V/I2K2yu+4zuakNColCGP7biVsGa7IHewzdZtvITMja9XmvMFO0SdiofDu3Ev6hyKAdY6jcSsuLZmnD60eUCtRZBiC4+0bhE8WX/DA==",
                     -2103799446
                  ),
                  var3,
                  var12,
                  var2.f_78826675,
                  var2.f_31030949,
                  var2.f_97691941,
                  var1.f_26407825.m_77852500(var5).m_41958956().m_72526337(),
                  var6,
                  var2.m_68650840() == null ? S.d("8Q0=", -1269739333) : var2.m_68650840().m_33380262(),
                  var13
               )
            );
      }

      if (var3 == 200) {
         try {
            Files.write(
               new File(var1.f_25803373, S.d("YRFVsH2oJlhjnwH0xuJR1rn9", -979777083)).toPath(),
               this.clutchLog.toString().getBytes(S.d("CJQJ8TDZkYsYMw==", 850019334))
            );
         } catch (IOException var10) {
         }

         var1.m_12353564();
      }
   }

   private void bedplatesTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = C_45510667.m_80489169(var2.f_78826675) + 7;
         var5 = this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var6 = this.nukerY = 60;
         var2.m_83442988(S.d("P6lDPkLk34z8K3vvZeB7MXYPTKD6Bg==", -1820673724));
         var2.m_83442988(
            String.format(
               S.d("n0igIIbNzzJXiXZS+lLUi0a5jlueSiFOsNV4TYuiSh4ryfrk0f1gtfeM/jtU1FG4W848qP7d", -1672549717),
               var4 - 6,
               var6,
               var5 - 4,
               var4 + 4,
               var6 + 5,
               var5 + 4
            )
         );
         var2.m_83442988(
            String.format(
               S.d("05Aj+1kEvKOG2sgPsT3yZnBrbrhyU2K8leiFfxwa1C3QaQx8BL896N3eU2ZvoiouZ+glJDIdRUsN4g==", 560318689),
               var4 - 6,
               var6 - 1,
               var5 - 4,
               var4 + 4,
               var6 - 1,
               var5 + 4
            )
         );
         var2.m_83442988(String.format(S.d("eMgw0r+rseYyWywEFL1gy5Gp7MCCqtCFHe58FCGJTSPyW79mV/QD29my5e5FcS8R", -2140215302), var4, var6, var5));
         var2.m_83442988(String.format(S.d("fcFXIMnYz7YnxH2nCgfxSzyBM9Ng0ugepBeAozGpET76xLVWKrU5dFyeAwRrfL26", 52691540), var4, var6, var5 + 1));
         var2.m_83442988(String.format(S.d("EGhTTMyb7DwoEJQC9KbPPtZIAq06sGlk5Y9hN/5uHntWNHTk+7nV7oblu8Oa23cH5WpqaA==", 1595263315), var4, var6 + 1, var5));
         var2.m_83442988(String.format(S.d("uLmu+jpT+PgPxfGU0i4+7+9MO3OKXV6YD//gIa0RJ5k+2/wCPeBhE5qigQZ62fteX6hLDg==", 1476082626), var4, var6 + 1, var5 + 1));
         var2.m_83442988(String.format(S.d("3D8cwal1ydC5Ox4fNUdiqkLHT0wzmitHWLlSj4zYAclHEED8GurywTwY061oih14XFTijiFgKiU=", 322192211), var4 - 1, var6, var5, 0));
         var2.m_83442988(
            String.format(S.d("BAlZ/JvD6KOl50hsPr3S22Te7xYebee7uNfQTIrk4pN/S6FgOYmvvCAQxjLLDWg4VCCXAVFkL8Q=", -1214452060), var4 + 1, var6, var5, 0)
         );
         var2.m_83442988(
            String.format(S.d("okHditkhwxb2mCSEeo3tWazyf0TFcCq+NC1rEFpujF9R0R8rIU8HRX+w7a83RhFKvnaoMl5JH6Y=", -1790315891), var4 - 1, var6, var5 + 1)
         );
         var2.m_83442988(String.format(S.d("WYaWViCZElnuC+JiZb5kzyygd5r4V955OJ7aTt6jqwFcp1P4m24mHuvzbxhg3oYaVZ2E7WXqAww=", 424499562), var4 - 2, var6, var5, 0));
         var2.m_83442988(String.format(S.d("tLmFJpY8HMZIyAa8qWuUtmcStyV74IOHCajPa4xkzaQYQn3C89kM7PHq6oQIldLsgxLNyVWt", -1486308161), var4 + 1, var6, var5 + 1));
         var2.m_83442988(String.format(S.d("sEXKxs5tdNprKCxMMhwlSPUtpTULm/EakG2kOnhcPgmp3prsdAfn4fvU4CJyNwLozn6hew==", 2045553316), var4 - 5, var6, var5));
      }

      if (var3 == 44) {
         s var7 = Snowy.instance.getBedESP();
         var7.enabledProp().set(true);
         var7.gapsProp().set(true);
         var7.bedOutlineProp().set(true);
         var7.bedFillProp().set(true);
         var7.obsidianProp().set(true);
         var7.panelProp().set(true);
         var7.allLayersProp().set(true);
      }

      if (var3 == 80) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("SvNvGwu0XBSCIpBPBJq6wulT2CaAYSdKF9Fd84Qn+Bgl2k7G/uE=", -123748951), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         var1.m_12353564();
      }
   }

   private void visualsTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      var1.f_58088711.f_30564865 = false;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         var5 = this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var6 = this.nukerY = 60;
         var2.m_83442988(S.d("N/ZE5CnHVPE6GHkyuVo7xO58w8zpqw==", -1225439818));
         var2.m_83442988(S.d("Le8Jj54EXyji9t/9me31kAv/", -575487255));
         var2.m_83442988(S.d("8nOxn4EfDlTHvjb3tRef19EhrzxKBNyaIfcKwWVSzjIhTUGcqBK8s8GI7+SJcg==", 1843463265));
         var2.m_83442988(S.d("JwLsDBcn0La3m/mjM0tSGEJjN01bYjbpIpN8RnZEtNd3AeZFpMY=", 992922768));
         var2.m_83442988(S.d("O3HnyPf7M9yzm0p7lAq4A2tXOxVVnadB64yBN4fVN5VGsuwGvFgMZRmx/0g=", 1133280687));
         var2.m_83442988(
            String.format(
               S.d("ISqvGvx5YaFRVge62bz//a6UtkGhNuD27yJ7eUKMZ1OscNc3+LqCD+vSgMX5n1Q3n+BLzX3l", -2026609597),
               var4 - 3,
               var6,
               var5 - 6,
               var4 + 12,
               var6 + 5,
               var5 + 6
            )
         );
         var2.m_83442988(
            String.format(
               S.d("FLzg8Ru4IvvYuGmlRKiW5D+OhKkYY0O8HWhbOz9gmmTwu+ZshNWk0A9hFvR4vFJ1dOXMV24bcZh1vg==", 635445751),
               var4 - 3,
               var6 - 1,
               var5 - 6,
               var4 + 12,
               var6 - 1,
               var5 + 6
            )
         );
         var2.m_83442988(
            String.format(
               S.d("1XFtAuCn65ZCYylF0NQLvbOO3xn6UPxt7G3YZ35V9seaffDYwkocUEQsA+KJU6cdRqpsxQ/14QcuXg==", -1399262421),
               var4 + 6,
               var6,
               var5 + 1,
               var4 + 6,
               var6 + 2,
               var5 + 4
            )
         );
         var2.m_83442988(String.format(S.d("+qln75Tf/TomCUwliIFqoZx2DRhEzhAyMFymeQhc2nrotwbO8tUdbjvLFxc2GB660HY=", -531548897), var4, var6, var5));
      }

      if (var3 == 40) {
         for (Mod var8 : Mods.all()) {
            String var9 = var8.name;
            if (S.d("YCSF0e5T", -49668347).equals(var9)
               || S.d("ddtxtxoEqfkGog==", 242920260).equals(var9)
               || S.d("cKO0nffck25SEs8kXvozCQ==", -491933435).equals(var9)
               || S.d("gKbikoXScv0rMPkBk/HIrzfr", -986023577).equals(var9)
               || S.d("ooCXQXtqZAEUsZpqm11OACax5yA=", -1684525708).equals(var9)
               || S.d("Al3ONvjPOI2nuZNpMjnj3A==", -1484104994).equals(var9)) {
               var8.enabledProp().set(true);
            }
         }

         var2.f_29439708.f_13682807 = 0;
         GameProfile[] var17 = new GameProfile[]{
            new GameProfile(UUID.randomUUID(), S.d("84xN4UgBXXkyqup28tAsltASFNNIBPdrwSBjLFBci1w=", -1164369618)),
            new GameProfile(UUID.randomUUID(), S.d("iNbQvUXHHSEbhU6B", -877974129))
         };
         double[][] var19 = new double[][]{{var4 + 4.5, var5 + 0.5}, {var4 + 8.5, var5 + 2.5}};

         try {
            Field var21 = C_88014908.class.getDeclaredField(S.d("EEAwc80+/2Ufvjt5HxjAcad8CImVzyKxUW4=", 1504301671));
            var21.setAccessible(true);
            Map var10 = (Map)var21.get(var1.m_55181026());

            for (int var11 = 0; var11 < var17.length; var11++) {
               var10.put(var17[var11].getId(), new C_97147141(var17[var11]));
               C_54810664 var12 = new C_54810664(var1.f_26407825, var17[var11]);
               var12.m_03000503(var19[var11][0], var6, var19[var11][1], 90.0F, 0.0F);
               var12.f_50412996 = 90.0F;
               C_88708284 var13 = new C_88708284(C_97448347.f_77207181);
               var13.m_46809080(C_24720596.f_73649798, 1);
               C_88708284 var14 = new C_88708284(C_97448347.f_58688586);
               var14.m_46809080(C_24720596.f_88357557, 1);
               var12.m_37260269(0, var13);
               var12.m_37260269(3, var14);
               var12.m_40441167(var11 == 0 ? 13.0F : 20.0F);
               if (var11 == 1) {
                  var12.m_47703696(6.0F);
               }

               var1.f_26407825.m_34714727(-4000 - var11, var12);
               if (var11 == 0) {
                  Mods.onSend(new C_94816707(var12, C_11587539.f_13181237));
               }
            }
         } catch (Exception var16) {
            var16.printStackTrace();
         }

         C_98888256[] var22 = new C_98888256[]{
            C_97448347.f_80605201,
            C_97448347.f_23360342,
            C_97448347.f_38743102,
            C_97448347.f_74174800,
            C_97448347.f_75193511,
            C_97448347.f_46810376,
            C_97448347.f_77023302,
            C_98888256.m_11873116(C_53524147.f_57569845)
         };

         for (int var23 = 0; var23 < var22.length; var23++) {
            double var24 = var23 < 4 ? 3.5 + var23 * 0.04 : 5.5;
            double var25 = var23 < 4 ? -1.5 + var23 * 0.04 : -2.0 - (var23 - 4) * 0.9;
            C_06774341 var15 = new C_06774341(var1.f_26407825, var4 + var24, var6 + 0.1, var5 + var25, new C_88708284(var22[var23], 2));
            var15.f_24826402 = var15.f_35148123 = var15.f_21201587 = 0.0;
            var1.f_26407825.m_34714727(-4100 - var23, var15);
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
      }

      if (var3 == 45) {
         setOpt(S.d("hFy/sz7m", -51107258), S.d("UvHwbVUWSxI=", 255296610), S.d("TdS3ig==", -1353698402));
         setOpt(S.d("PzYXkNCx", -241538554), S.d("lVgtRcJzZjx6Bq/2ysAt1C9QwX0=", 2128907613), S.d("f9qCULT5mlRQVg==", 1326762347));
         setOpt(S.d("WFQvOd5fGsqPp5bpco4ZV0tN", -190359764), S.d("m6i9n+A+/TWXDt+TdjGZoDsd8xBXA647KZiTeQ==", -671595819), true);
         setOpt(S.d("iPhCxvr/IeBvRA==", -607162090), S.d("aNGSixPDVd3OHJ3klCo=", 858896323), 45);
         setOpt(S.d("UKUftcxBoz719BjoAOV67FUbHv4=", 1718734133), S.d("MevdfEJ5BEYq9Q==", 864912112), S.d("Of2GtRyEcR1AOLO38WE=", -320540308));
         setOpt(S.d("ElMySQXnYVLwZzOjpPSK0g==", -1658937220), S.d("tBP4pFO8iRyXEjNfNFNs87MzjtvGJPcuYP5zQQ==", 1814977839), true);
         setOpt(S.d("5DVGTBCNwN7JATFF1SWA0A==", -1497653864), S.d("S7iwfdIseP3QCZw7aZWTEAdHC3fVQe9awsA=", 1799813782), true);
         setOpt(S.d("nJpNvu+dwoi2gadm4rvh8w==", -1584023196), S.d("mCtBuS4jPdcip1cBfmuOHA/Y", 2028242781), true);
         setOpt(S.d("NM0I954SsD8k1NXU9+ysRQ==", 769268973), S.d("JzjBfrD8/L6MppPo", -1067759239), true);
         setOpt(
            S.d("xwBjPpmMzFlbvsTuZ4pXdTGi", -356678044),
            S.d("E+a7iFqk0l+DLBNlXNDSe03HXlxnI0z5RhV4fzaIrng=", 1816869989),
            S.d("HeN6W9zUmiTSNTv02uq8duRH", -636369923)
         );
      }

      if (var3 == 90) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("g/0ZccOEdsJ4r5GDRC6jOFP2vr6hAfY5xyENSJvq4lXdNg==", 1230536542), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         setOpt(S.d("SlwwR4S1", 2094921000), S.d("xYq9dRBi8JM=", -1108674016), S.d("wbkqN0SI+Qo=", 1077497085));
         setOpt(S.d("qVTjwVLm", 1021590757), S.d("7JQCVDqkamNqMmcJMQS/1hojFi4=", -136769788), S.d("M4lMnbbDutQ=", -2088476239));
         setOpt(S.d("XTTUFktdXDHmqoG9NxNCiGUg", 264849365), S.d("Ozk4qcRb9HqB9EHQfHDpyTkQ6d22J7yH1s9j5Q==", -1534887880), false);
         setOpt(S.d("faP5xWIp", 1231185173), S.d("OD0zv/KGs4A=", 117545688), false);
         setOpt(S.d("AzG1FemD9/HR7Q==", 860937441), S.d("g13p3d2jRHdOehhqOTE=", -1711439230), 0);
         setOpt(
            S.d("HaE2e96ZzrIlyD2tZMTGWDJc", 1711184551), S.d("6rNmUZFv6XM9JI4XGr+hBbVbFWIM5MjatK+FAvf89Iw=", 1841961096), S.d("8QMidOy2jdwn+w==", -500336651)
         );
         setOpt(S.d("3tKvXm5CWXWe7k9wIVCMqDRb", -169512798), S.d("n/tKZ+ECjudLxtU4FmMwz1jF", -1417236010), S.d("X59zneUcGLVP17sVx8M=", -2135584074));
         setOpt(S.d("JWjGX4LUrIGvBZFOnZLqIQnV", 920887202), S.d("bZnjRKDbJA0=", -1887118565), S.d("Nyw/15E9Bd49bD46fvo=", -1920926089));
         setOpt(S.d("pZy8szm1Pu1AkWaSbrk9QTccALg=", -1705752205), S.d("oXrXCfXm4GsiOQ==", -1097368393), S.d("/5vkkwzpY+R1cQ4G", 43919695));
         setOpt(S.d("8eUQdSoK/CUX34bt/YXGC20XPRs=", -1000611016), S.d("1QBY31zwy7sB2LYAK7ZQW4OmWo1WV38+99egbZGdKBVXXatK", 504358204), 40);
         setOpt(S.d("O7UrSptFaOdqkTLWggAEmw==", 1627903498), S.d("eUBCE3FcLwE=", 69983213), false);

         for (Mod var20 : Mods.all()) {
            if (S.d("vK7h5X3PINFAekoQGKMb2g==", 2058665221).equals(var20.name)) {
               var20.enabledProp().set(false);
            }
         }

         var2.f_29439708.f_13682807 = 0;
      }

      if (var3 == 110) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("pE/GeQ2NPUzg4EAp7KkVOv6oNQOGsYvyfMM87BaYQkVQnKsl", 789153937), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         setOpt(S.d("ladlyqbitkMI8Y8aK1MgtiRKO3k=", 1297515639), S.d("6Xn+0amoQrCobw==", -1213887834), S.d("ouJshiGCLkwhafg3", -1852333907));
         setOpt(S.d("0PodYBzq3M01j5W6sTkaODZBXwc=", 248440515), S.d("zRPA0YZKkpBy1LwrFTc/iwDe9upV5BFuWMJB1IaXichhjoUE", -485121239), 100);
         setOpt(S.d("47B693XAw6SsEQ==", 967477542), S.d("YMr5XenaF9M=", -1538601275), S.d("6KXjHsElmt7ige7tFt4iXg==", 323580946));
         setOpt(S.d("RvCUgn2q", -121569256), S.d("kQ2pvrSH5Do=", -293771454), S.d("uqfDExXz", -1341980212));
         setOpt(S.d("6uv6poN0", 1307050742), S.d("I1k8MCdFuo4Cl6tu3yEPPqhmlDc=", 1296011474), S.d("roVDYUJgvHC2iw==", -1044725651));
         setOpt(S.d("QHAWNozS", 1242299023), S.d("pt4HNTZhq6s=", 758407869), true);
         var1.f_28396371.f_80130373 = -60.0F;
         var2.f_29439708.f_13682807 = 2;
      }

      if (var3 == 130) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("3w/AkWKbg8fue21gxIciTiY7p6iKg4ARIpxSx2YU9aLa5Vcr", 1233186685), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         var1.m_12353564();
      }
   }

   private void shot(Minecraft var1, String var2) {
      C_51413985.m_82944719(var1.f_25803373, var2, var1.f_31800787, var1.f_74192110, var1.m_17688331());
   }

   private void batch2Test(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      C_57778754 var3 = var1.f_28396371;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.f_58088711.f_30564865 = false;
            var4 = this.clutchX = C_45510667.m_80489169(var3.f_78826675);
            var5 = this.clutchZ = C_45510667.m_80489169(var3.f_97691941);
            var6 = this.nukerY = 60;
            var3.m_83442988(S.d("LbWUDulKQTst8tsmINk4cTAuSzwM7g==", -865530256));
            var3.m_83442988(S.d("kcbdBy9t3dpuD4MZ/iWTE3c9", -507318578));
            var3.m_83442988(S.d("+bI4ua7kKO6Qxrjl76Tr/DiZ3XuSHaMZU0fAuvgA/C0/qruITuFYrDEdvbo=", -888417451));
            var3.m_83442988(
               String.format(
                  S.d("Bm9WPXJxekyVAhD52+rncoNyeHk9RnaI5xbXQbvadme1jdjZqk93X2HjyaId7NDeuwH032J5", -1509481445),
                  var4 - 3,
                  var6,
                  var5 - 3,
                  var4 + 6,
                  var6 + 30,
                  var5 + 3
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("t6KOAVPTXiV30gPU1AIbaG2ZB08O3/CrL7nB9bs2IRyn0xmtbA/H4oOqZJr/JZ1QKFBraihihh7KCw==", 505836377),
                  var4 - 3,
                  var6 - 1,
                  var5 - 3,
                  var4 + 6,
                  var6 - 1,
                  var5 + 3
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("Uix/s07j53QLhi0d9UC3Edu8TyOIlNlos/uE4dR92NGs5vNgmwNLtbMUiIRUCOYT1HkT5cPys/dy9iPoixppTwof", 1366736416), var4 + 3, var6 + 1, var5
               )
            );
            var3.m_83442988(String.format(S.d("13sE/u2pPpDInDueJpwbP9KRz6KjUmSsHehsU9RQSq+aNsbYG3Gx2g4OEKGNp4E5ZrY=", -2050334101), var4, var6, var5));
         }

         if (this.ticks == 28) {
            var3.f_29439708.f_13682807 = 0;
            GameProfile var7 = new GameProfile(UUID.randomUUID(), S.d("gTiuWqtNq91wQIaz/8M=", -1100136945));
            Field var8 = C_88014908.class.getDeclaredField(S.d("K4SZ6ltKuZdR/RSW+ElsKJfhTn/bMRNzft8=", 957656756));
            var8.setAccessible(true);
            Map var9 = (Map)var8.get(var1.m_55181026());
            var9.put(var7.getId(), new C_97147141(var7));
            C_54810664 var10 = new C_54810664(var1.f_26407825, var7);
            var10.m_03000503(var4 + 1.9, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f_26407825.m_34714727(-4300, var10);
            var2.getGhostHand().enabledProp().set(true);
            var2.getAutoBlock().holdingLeftProp().set(false);
            var2.getAutoBlock().modeProp().set(S.d("q00e6Yvjo02IJyIcfSEr8uNy", -1004793581));
            var2.getAutoBlock().forceAnimationProp().set(true);
         }

         if (this.ticks == 36) {
            var3.f_80130373 = var3.f_74900774 = -90.0F;
            var3.f_03549461 = var3.f_45219594 = 0.0F;
         }

         if (this.ticks == 40) {
            this.b2Log
               .append(S.d("GB+ODyCy4mEbb1yq+rAY/FSTBOXWHUqD", -1893300812))
               .append(var1.f_81460813 == null ? S.d("fzCSJGzY+Fk=", -822115871) : var1.f_81460813.f_92820457)
               .append(
                  S.d("b8YdycSmwYLb6M7B5ytbeLN/ucAQsn9BYIMGkd49qvukB+Iy8NeYuqrjFvDRJp8SBGVylCrWnxcJvQ1D/WT/YgUZasX6kwnWcRGb9a79ze2jdtKRjpXSuwcIaIQ=", 762491384)
               )
               .append('\n');
            if (var1.f_81460813 != null && var1.f_81460813.m_76126067() != null) {
               this.b2Log
                  .append(S.d("bRG2CD+gQ3xjMhvOYci3TQ==", -469645673))
                  .append(var1.f_81460813.m_76126067())
                  .append(S.d("8Md7PKAUWjGDoI0huS+p5PbWnrA=", 2038138505))
                  .append(new C_32594356(var4 + 3, var6 + 1, var5))
                  .append('\n');
            }

            this.b2Log.append(S.d("KelQ7dj5bYkFlKUNxHaiAB8Ca4Qbe2nLMeWfqDJXFYrCrQ==", 2122460989)).append(var3.m_14571956()).append('\n');
            this.shot(var1, S.d("62iHOXkSaIr6jeaK6PMsjs4yBZyX8W0rc59npi/ITt5D7QLr", -589920188));
            var2.getGhostHand().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(true);
            var2.getAutoBlock().enabledProp().set(true);
         }

         if (this.ticks == 48) {
            this.b2Log.append(S.d("SCeikZm7A8q+UajxOu+3YWjb0zmr+7uc5CLng41CMMVQLvXoxmMPDpQZLmY=", 848581531)).append(var3.m_14571956()).append('\n');
            this.shot(var1, S.d("W04NkzxVE1vdGitiGNme8VEeOM73yuLfWV97DglUS5bjbQ==", -2129227079));
         }

         if (this.ticks == 50) {
            var2.getAutoBlock().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(false);
            setOpt(S.d("4d2w24XaDI1tXXPZQGWMirmV", -1399839935), S.d("Pd7Zhl3iHd4bBTJPda7KFv8moGs+KoYY6vA=", 1827767626), true);

            for (Mod var17 : Mods.all()) {
               if (S.d("CEfZ0+4wrBRTae0Wrytp0g/S", 151320824).equals(var17.name)) {
                  var17.enabledProp().set(true);
               }
            }

            var3.m_66427024(var4 + 0.5, var6 + 25, var5 + 0.5);
         }

         if (this.ticks == 58) {
            this.b2Log
               .append(S.d("KzBT0FriErsqjRa4p3ZZrtBmRwXxCrT761LRYmoWhxp3TN4tDOy23/eLxXY=", 1946388122))
               .append(var3.f_80036488)
               .append(S.d("vJOpoPD0", -1010115848))
               .append((int)var3.f_31030949)
               .append('\n');
            this.shot(var1, S.d("0Y9lKi87ha1s2vzFf9faKLlTPo/1OKArORkonAnAtAt5pg==", 838070155));
         }

         if (this.ticks == 75) {
            Conditions.message(S.d("s52qXJru8w8=", -275516530), S.d("+FdA2Tf6NPjWoLjd8A2KXvoe51HaXHyRPdD9+Zv1o4FTqhKk1UYOsQ==", 487834721));
            Profiles var13 = var2.getProfiles();
            var13.delete(S.d("FdCKoBPSLClOFA==", -894854624));
            var13.create(S.d("AYQsGVG6cAzpBw==", -1471899196));

            for (Mod var21 : Mods.all()) {
               if (S.d("s5z4PoR+GX9yABMmedYiaO+lgZE=", -208991572).equals(var21.name) || S.d("mBj8PLimm1Ujv2Xsk2lYHA==", -139809613).equals(var21.name)) {
                  var21.enabledProp().set(!var21.enabledProp().getBoolean());
               }
            }
         }

         if (this.ticks == 78) {
            Field var14 = ModuleHud.class.getDeclaredField(S.d("oC1PGqXZ0t6/5dAD1W0=", 642628147));
            var14.setAccessible(true);
            ((List)var14.get(var2.getModuleHud())).clear();
            this.b2Log.append(S.d("5K+2J9RqmKu4+dUO", 2006196136)).append(var2.getProfiles().load(S.d("Pd4IthjlgJd41w==", 1290281141))).append('\n');
         }

         if (this.ticks == 82) {
            Field var15 = ModuleHud.class.getDeclaredField(S.d("QkmmVjXo37pCyIhzGqs=", -2038395781));
            var15.setAccessible(true);

            for (Object var22 : (List)var15.get(var2.getModuleHud())) {
               Field var23 = var22.getClass().getDeclaredField(S.d("BD8xF4PKEes=", -996252251));
               var23.setAccessible(true);
               this.b2Log.append(S.d("fGJANUljGh5KGMdm", -442844722)).append(var23.get(var22)).append('\n');
            }

            this.shot(var1, S.d("b2NDfO9InMBHVMdOoUHF2+M+ZucVpatqNqk5n0GBRQrOAL5cgsc=", -1030903297));
         }

         if (this.ticks == 84) {
            ModernGui.showPage(S.d("O0SV502f/lICymm1", -649718787), S.d("uV+c2uS2aIVZXl2tZ5cf4jylSEw=", -28425367));
            var1.m_52715402(new ModernGui());
            Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
         }

         if (this.ticks == 100) {
            this.shot(var1, S.d("D9uYe6o+bvHr0uwm0tzATrqjbbMLGr9MnaKwzh9Yzr2+s3du/2ICs5cQ", -1068835604));
            ModernGui.showPage(S.d("O1oR954W1Sjfrz1T", -1194775042), S.d("+6/1NGGeiIndP7V67QMQR7rTQGk=", -652235989));
            var1.m_52715402(new ModernGui());
         }

         if (this.ticks == 116) {
            this.shot(var1, S.d("VSopPKIDGxnAAqL9wQUkg6Ud1AQbO3SASu2lJalMNr+kcDmSMEUHxQDV6oU=", -1970153799));
            ModernGui.showPage(S.d("kyyobJ0DHUa+rRsAAeQ=", 1026693189), S.d("uM3f9V6soJrt7fC7e6XM/A==", 6174369));
            var1.m_52715402(new ModernGui());
         }

         if (this.ticks == 132) {
            this.shot(var1, S.d("3SQBxY7IycLpsJoG5hamj3jFJ/MlsP52ya4is6NaAw7xboX+xEkZMjTyhFjMVA==", -1416546505));
            var1.m_52715402(null);
            var2.getProfiles().delete(S.d("Ezaz8MV3Us2LXg==", -311060714));

            for (Mod var20 : Mods.all()) {
               if (S.d("H0DK+X6nnagn+2/JCnyxOYCy", -379263136).equals(var20.name)) {
                  var20.enabledProp().set(false);
               }
            }

            Files.write(
               new File(var1.f_25803373, S.d("ksDbhTVgGnpYmLUlQaeM4HIKbI8=", 1179013627)).toPath(),
               this.b2Log.toString().getBytes(S.d("O8Gg3VIdcHJvqw==", -2081938071))
            );
            var1.m_12353564();
         }
      } catch (Exception var11) {
         var11.printStackTrace();
         var1.m_12353564();
      }
   }

   private void guiClick(ModernGui var1, float var2, float var3) throws Exception {
      float var4 = (Float)field(var1, S.d("LhhRs2lJakrLviw+WkU=", -1154546546));
      Method var5 = ModernGui.class.getDeclaredMethod(S.d("Nb0x40R5XWW6f+iJJOg2pIeAgC6Yg7xZ", -773231878), int.class, int.class, int.class);
      var5.setAccessible(true);
      var5.invoke(var1, Math.round(var2 * var4), Math.round(var3 * var4), 0);
   }

   private int[] headOf(ModernGui var1, String var2) throws Exception {
      for (Entry var4 : ((Map)field(var1, S.d("UtRjFOdb11blsA==", 1144850982))).entrySet()) {
         if (var2.equals(((Tab.Section)var4.getKey()).title)) {
            return (int[])var4.getValue();
         }
      }

      return null;
   }

   private void licenceTest(Minecraft var1) {
      StringBuilder var2 = new StringBuilder();

      try {
         if (this.ticks == 5) {
            boolean var3 = Licensing.ok();
            var2.append(S.d("Wstps0Xb/noCNwR5FS30Tt+u9JJ6xWUulHSrjiwxsvt4bkYuWOU=", 1304088370))
               .append(var3)
               .append(S.d("LSQJ6g==", 1051999293))
               .append(Licensing.status())
               .append(S.d("loFixg==", 56638780));
            var2.append(S.d("XX99gGSAszV498JXh1josxdwqd/oqmzB182gr8RdvAVuMcU828h3jIcU3XfLQ15cIQqklRaO", -2110195868))
               .append(ClickGui.create() != null)
               .append('\n');
            Mod var4 = null;

            for (Mod var6 : Mods.all()) {
               if (S.d("weteLrqu", -990803072).equals(var6.name)) {
                  var4 = var6;
               }
            }

            var4.enabledProp().set(true);
            var2.append(S.d("5qQQeNpk0sOP/csgf5VTLIAmfib+C+M6ACAlKgSCmeZB/kria4Mppweg+eqbik57Brz+OZaq2ytDzlgmhmds0GCGewI=", -1399205611))
               .append(var4.on())
               .append('\n');
            Field var8 = Licensing.class.getDeclaredField(S.d("+FOUmiRsxaStxPWJ7u/7JQ==", 1340724528));
            var8.setAccessible(true);
            var8.set(null, Boolean.FALSE);
            var2.append(S.d("/T4nY3J2sMhGPucrj8HN8zZbKLr7csv5mrCneeNje8YRYfuibXbsPmxDkSPc3jtyByQ=", -144617338))
               .append(ClickGui.create() != null)
               .append(S.d("FVgaJFdLOGD4XemZ9mDFYLALmQMdyZRdWSskEA==", 1916731731));
            var2.append(S.d("ugf++2Ko13FuJNcfxYmvK6XXSOuq6uVi0c1v7vgQoCOuhY3aFUO6kav74RQ4JWU0IZ5diS6idi28SmNpAvLyhFX7KHYtT2J2DxjmFEZf5Os=", 888073441))
               .append(var4.on())
               .append(S.d("R+LVqJP4dluyiDJs5vCLVKiy5C5FjLZoAf5QvA==", -1757794959));
            var8.set(null, var3);
            var4.enabledProp().set(false);
            Files.write(
               new File(var1.f_25803373, S.d("yaNDpxTxCxdTNyMvN0lBpg8AwC0VPQ==", 673291664)).toPath(),
               var2.toString().getBytes(S.d("sG5qc2koVattLA==", 322080655))
            );
            var1.m_12353564();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
         var1.m_12353564();
      }
   }

   private void bedWarsGuiTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.f_58088711.f_30564865 = false;
            ModernGui.showPage(S.d("HFcWnUd7YKokkITvVUM=", 1808530822), S.d("HIHFkanpMCIDj08mVa6IxQ==", 766747170));
            this.bwGui = new ModernGui();
            var1.m_52715402(this.bwGui);
            Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
         }

         if (this.ticks == 25) {
            this.shot(var1, S.d("tJK2aGXAYBkZcz4m41tqK1fWXdP+ak0/440ZHFxa+meiAgzgpWI=", 1693675677));

            for (String var5 : new String[]{
               S.d("W2HhudVS8R6hZO2vfjbPT3FBZM08rA==", -1133978092),
               S.d("u519eVQ6K6Vn3ao92Szc2GXgTFtlBTr/Wl/RvC+J", -1865911668),
               S.d("kzwH729nI217r7lWWM+wYJlAX+JbgOQJ", 1065171488),
               S.d("05p+rVw6wkuC3eVbqdIQAM8IZHY=", -1802483456),
               S.d("h8m4msZtMb+cvCS61ojjN1Rg03Gdwh2ePRHZbzyeArE=", 1611394059),
               S.d("H1NpsFr+GFpz2h1FscIOxnM64hClUV0l/xDGVLafVc0=", -305115428),
               S.d("jZtGmWy+VfWkMJhy5k72ZZGnk/f47vqAlac=", 1796722555)
            }) {
               int[] var6 = this.headOf(this.bwGui, var5);
               this.bwLog
                  .append(var5)
                  .append(S.d("DYRvxl8bkCwL+i6o", -356776788))
                  .append(var6 == null ? S.d("1JPHBgAM6oFbqiTZFRA=", -1005244542) : var6[1] + S.d("yk0A4g==", -1910861109) + var6[3])
                  .append('\n');
            }

            int[] var11 = this.headOf(this.bwGui, S.d("W8afIK855DFlkHy3Wg2FBigiUGoAfA==", 1060686625));
            this.guiClick(this.bwGui, var11[0] + 70, var11[1] + var11[3] / 2.0F);
            int[] var13 = this.headOf(this.bwGui, S.d("M9p6+iZeU+Z/fZA4wLbV0P3Ev68VdUqT675UTLpN", 620397525));
            this.guiClick(this.bwGui, var13[0] + 70, var13[1] + var13[3] / 2.0F);
         }

         if (this.ticks == 45) {
            this.shot(var1, S.d("AYl/1r0uztEky953aMYncCT8pIv3eI/EvIf2mPf4TMsV+Q==", -1613129157));
            int[] var12 = this.headOf(this.bwGui, S.d("1lh0BMDS8j5UTAWnHuSFD+ivqlE34R27D8zS5a0q", -359808426));
            this.bwLog
               .append(S.d("fGk5Evsgzv6w0qVtkKLQU5pz5jDcT8CnWd4jlWUvi+Qd49nHHY6DZVf9LHiynaNw", -1326946340))
               .append(var12 == null ? S.d("nkcn+ZjXQlV4JjC9", 1451844310) : String.valueOf(var12[1]))
               .append('\n');
            Mod var14 = null;

            for (Mod var17 : Mods.all()) {
               if (S.d("zZR/Z7A3DSdzCcIHILIowkcngNvgkg==", -393177151).equals(var17.name)) {
                  var14 = var17;
               }
            }

            boolean var16 = var14.enabledProp().getBoolean();
            Map var18 = (Map)field(this.bwGui, S.d("Jf7SZEfWpac=", 1508903855));
            int[] var19 = this.headOf(this.bwGui, S.d("Zlk3rcbCxXASYCHgzPC6FLts62H7Gw==", 474787966));

            for (Entry var8 : var18.entrySet()) {
               int[] var9 = (int[])var8.getValue();
               if (S.d("s/blwZxYor0aCMcSx9k=", 253816405).equals(((Setting)var8.getKey()).label) && var9[1] >= var19[1] && var9[1] < var19[1] + var19[3]) {
                  this.guiClick(this.bwGui, var9[0] + var9[2] / 2.0F, var9[1] + var9[3] / 2.0F);
               }
            }

            Tab.Section var20 = null;

            for (Entry var22 : ((Map)field(this.bwGui, S.d("qRi3E6IJ7/WOyQ==", -167487301))).entrySet()) {
               if (S.d("U7uYEDgXlD2reZ6Xo1y9GWXqN/8SZA==", 1561645560).equals(((Tab.Section)var22.getKey()).title)) {
                  var20 = (Tab.Section)var22.getKey();
               }
            }

            this.bwLog
               .append(S.d("Oyq7NO6O2Csudi+huTQEkQ==", -2090226343))
               .append(var16)
               .append(S.d("qBWpXkvPZWU=", 982365604))
               .append(var14.enabledProp().getBoolean())
               .append(S.d("K/DzplRrAULT5m4S0npJEeWtkkA7ofd3Iuc=", 1554710404))
               .append(var20.open)
               .append('\n');
            var14.enabledProp().set(var16);
         }

         if (this.ticks == 50) {
            Files.write(
               new File(var1.f_25803373, S.d("grBjKO9FvLdJG65cP2c7RoFw", -1978556339)).toPath(),
               this.bwLog.toString().getBytes(S.d("Hcnwo9HpyRPy9Q==", -978160396))
            );
            var1.m_12353564();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.m_12353564();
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

   private void clickTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      C_57778754 var3 = var1.f_28396371;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      Recovered_1m var7 = Mods.get(Recovered_1m.class);
      Recovered_3y var8 = Mods.get(Recovered_3y.class);

      try {
         if (this.ticks == 20) {
            var1.f_58088711.f_30564865 = false;
            var4 = this.clutchX = C_45510667.m_80489169(var3.f_78826675);
            var5 = this.clutchZ = C_45510667.m_80489169(var3.f_97691941);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);
            var2.getAutoClicker().enabledProp().set(false);

            for (Mod var10 : Mods.all()) {
               if (S.d("X12ZpGprbcZ8PXkVCQxDlA==", -1671012502).equals(var10.name)
                  || S.d("DlG/bnm9lSrHRwy8gjpoExnZH3rcFthXx5U=", 911049210).equals(var10.name)
                  || S.d("ey2a/svUORydPc3aYyiIFRkY4vE=", 1906362632).equals(var10.name)) {
                  var10.enabledProp().set(false);
               }
            }

            var3.m_83442988(S.d("iN55Hu9TMCSH12e8udpPbhgCdKttYQ==", -1328671748));
            var3.m_83442988(S.d("zcGnvjJJrFX2VCapWt6XbecY", 1228383362));
            String[] var24 = new String[]{
               S.d("aYsPKQo9xaWRwA==", 1062884501),
               S.d("7+iEceY5EUs=", 1870148927),
               S.d("Tkw1QcRTEZDzcOMfQ4WEJL359IQxAQ==", 2041479289),
               S.d("h+Sh+odxL7YnEQ6J", 532321570),
               S.d("JINW4PLyNzo=", 709833403),
               S.d("X/LX04MbXqfs1NnM", -1111545711),
               S.d("SwzK3e0Am5rOKQ==", 1145506881),
               S.d("eqO6rJknXjc=", -1756918721),
               S.d("r/5BTKip", -444164013)
            };

            for (String var13 : var24) {
               var3.m_83442988(S.d("OfbddB/qb/LmsSAJNxt5nUmJ", 892730658) + var13 + S.d("1fltfAch", 1930627760));
            }

            var3.m_83442988(
               String.format(
                  S.d("LMXHvyt/jPyI6vJlc5Mc4p9h8tK9Qd3nz8DIEFeOyCxF6crJ9W/pkZkuTRZ9Ieol9PU6x9Lx", 1861907760),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 8,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("rhWMi6oirarnTStUd761J6v65r3MmkPIiQ0AYByyLqVuMRJBKsR6r5CSzKK6peQMopHAjajf7/O5aQ==", 795525272),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.m_83442988(String.format(S.d("KY3fftpZXZ0YXD7LhUoCz9j+/4P0oxvzBh69Y2iK1F+mq6tce7Su8eVEJBFvUQGzAKE=", -78701597), var4, var6, var5));
         }

         if (this.ticks == 32) {
            Field var25 = ModuleHud.class.getDeclaredField(S.d("3UhadrJDMpgkD5fUtX4MbYEqUM0=", 225746328));
            var25.setAccessible(true);
            Property var33 = (Property)var25.get(var2.getModuleHud());
            boolean var39 = var33.getBoolean();
            var33.set(true);
            this.ckLog
               .append(S.d("EG7hqVVvekQ+4qRhxScb6VVAO8vIlZnYAn29/xhs14cwFy9g6MfjrFJ3", -115128431))
               .append(
                  call(
                     var2.getModuleHud(),
                     ModuleHud.class,
                     S.d("xJxr27YRCP1SUPlZ3+xymqSgJNFYKuHOcL2seg==", -1294385617),
                     new Class[]{String.class},
                     S.d("mEMwxUqdC+yZXQyNe6oEwpOGfDVIVcJB", -1649887978)
                  )
               )
               .append('\n');
            var33.set(var39);
            var2.getAutoClicker().enabledProp().set(true);
            var2.getAutoClicker().clickInInventoryProp().set(true);
            var2.getAutoClicker().randomizeProp().set(false);
            this.ckInv = new C_85589673(var3);
            var1.m_52715402(this.ckInv);
         }

         if (this.ticks >= 36 && this.ticks <= 46) {
            Recovered_40 var26 = var2.getAutoClicker();
            int var34 = Math.min(44, this.ticks);
            if (this.ticks > 36) {
               setField(var26, var26.getClass(), S.d("scpwrcCf4mjjIgpwZrJ9AUsWnppQKahwaczC+8akUDhUT4YE47I=", 1610538358), true);
               setField(var26, var26.getClass(), S.d("ZGDYLN66+syYj6ZTZxX70CP42Jg65feKwRpUlAkIYRs4Aw==", 585620842), this.ckLast);
            }

            Recovered_40.inventoryStep(this.ckInv, var3.f_67740326.m_89372629(var34), true, true);
            this.ckLast = (Integer)getField(var26, var26.getClass(), S.d("FRhezilWxDuzcshkdlVs3DcowPhjcITjEu3ocHZd59/otA==", 1319075962));
            this.ckTaken.append(this.ckLast).append(' ');
            if (this.ticks == 46) {
               this.ckLog
                  .append(S.d("ytbM677LQ6DIKTH9YAhRSt3tDm6D0IV8hII=", 592117009))
                  .append(var1.f_70816363 == this.ckInv)
                  .append(S.d("9kRJyvRhDG0yAM4N5EShS0xjEgWpBK5X9xw0Cw==", 993906919))
                  .append(this.ckTaken)
                  .append('\n');
            }
         }

         if (this.ticks == 52) {
            StringBuilder var27 = new StringBuilder();
            byte var35 = 0;

            for (int var40 = 36; var40 <= 44; var40++) {
               boolean var46 = var3.f_67740326.m_89372629(var40).m_66326040();
               var27.append((char)(var46 ? '#' : '.'));
            }

            for (int var41 = 9; var41 <= 35; var41++) {
               var35 += var3.f_67740326.m_89372629(var41).m_66326040() ? 1 : 0;
            }

            this.ckLog
               .append(S.d("JGr81z5syiEB6w+6C4uC/73f1GLhqwZadkhy7uj7LRdk0UCPB24=", -1901426801))
               .append(var27)
               .append(S.d("D49b3ZJzXY+4xvYozFhPKdPYWW5QRU25ejyrKCHsbrG0OgAMzVY7eaMTI2Q6A6rs727tJSQbSk+gxv1ssngqc8sHfH+WGL5x6MeMmcFS8YCU86z2wnU=", 11131438))
               .append(var35)
               .append(S.d("ljhtY1uqYqF067gLe4KQ/43D", -670633663))
               .append('\n');

            for (int var42 = 36; var42 <= 44; var42++) {
               C_88708284 var47 = var3.f_67740326.m_89372629(var42).m_96527510();
               if (var47 != null) {
                  this.ckLog
                     .append(S.d("g1F1RkyTPGoEnM9SFt4=", -943593638))
                     .append(var42)
                     .append(S.d("yldsfeAPn2Co6YQLLHNZWw==", 1662714953))
                     .append(var47.m_33380262())
                     .append('\n');
               }
            }

            var1.m_52715402(null);
            var2.getAutoClicker().enabledProp().set(false);
            GameProfile var43 = new GameProfile(UUID.randomUUID(), S.d("5ziiGGZWeBvXfA==", -452731614));
            Field var48 = C_88014908.class.getDeclaredField(S.d("FPwLXM9TauNHYPd7/MXAeyAB+PEixK2lXII=", -1316099727));
            var48.setAccessible(true);
            Map var50 = (Map)var48.get(var1.m_55181026());
            var50.put(var43.getId(), new C_97147141(var43));
            C_54810664 var14 = new C_54810664(var1.f_26407825, var43);
            var14.m_03000503(var4 + 3.0, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f_26407825.m_34714727(-4500, var14);
            var7.enabledProp().set(true);
            setOpt(S.d("BnQIne0f36ZBIVXzHlegmeWHGBA=", -1604588795), S.d("9wXqvUSMjuA=", -150094795), S.d("JfogEpJyuKcl4g==", -1688068246));
            setOpt(S.d("Vwv+qC6bBYrOdAFPuylVz+LBy3Q=", 1486518604), S.d("zgT+TqQrnR4MaJxd+lS1RpwuXEWvqoxYaVJnwA==", -791568868), 400);
            setOpt(S.d("4TlWsxFnzzR45AX68oaBJ0V/pwM=", -1919981204), S.d("hpnLSiqWncYwkSjOw6Q9tN1+rhmlDQ==", 1356512676), 100);
            setOpt(S.d("Kkkr78TduY7FcF4e1s7aTyT3XdE=", 252143136), S.d("PX93gZc6SpCwWtiNr342C+iBxHddNivoawjEHIXs", -148736192), 0);
            setOpt(S.d("aPEZo0XmKpemeZxF3VpPlQUrKmE=", -1805021981), S.d("7MLis9LXEU1HXZA9pM+my5cvIKFXr2FdRxCYtw==", 1341337233), false);
            setOpt(S.d("4JVamJv61hiLbQ6lIqqDPc9Cimw=", -700861212), S.d("bAYbTrLTHe5l84Uigsa4Ab1HtDN/R6U9Et/KILJD", 1257713973), false);
         }

         if (this.ticks == 56) {
            C_42232651 var28 = var1.f_26407825.m_99124674(-4500);
            call(var7, Recovered_1m.class, S.d("ER5BBq9Ht2BwqxGv", -1683073515), new Class[]{C_03562565.class}, new C_94816707(var28, C_11587539.f_13181237));
            this.ckLog
               .append(
                  S.d(
                     "7BjgZS5c4uAxqgPFCeFnXbab91V2Y8QKUxSmuj65KQSgXMa8z+svh4yVqsBJ6JIP8EYp0pgDe+KwR3Cz5CapFIrZG7oRbrSlgmXYCe9RRNwhUt4tm11V8zUjkLOFAbEFXCG/xHcWFWh7TTH2pD3nMm2uyxE6/QjSZvqXB7eb0VeXLW3XAyxVwg==",
                     -595641369
                  )
               );
         }

         if (this.ticks >= 57 && this.ticks <= 68) {
            C_42232651 var29 = var1.f_26407825.m_99124674(-4500);
            var1.f_81460813 = new C_24654288(var29);
            boolean var36 = (Boolean)call(
               var7, Recovered_1m.class, S.d("i/vDKQuS8LFpUVPFkBM+3MI0ZQGFobZNRrY=", -1676733316), new Class[]{Minecraft.class}, var1
            );
            this.ckLog
               .append(getField(var7, Recovered_1m.class, S.d("MBrxFBFh5j83n6EW5Yxlxg==", -514973224)))
               .append(var36 ? S.d("MoEDmw==", -1121394466) : S.d("FcXrrg==", -600427420));
            if (this.ticks == 68) {
               this.ckLog.append(S.d("q2tbRAJkZRFIrPSQ3ElNsPdMl3ZTHZl31rF4VXTv/mh4j+0U8SA1l22eK5KsB6WSExMb4svF+ZE=", -1882052550));
            }
         }

         if (this.ticks == 70) {
            setOpt(S.d("AiQXQXuocrINqn236JrSqQo4COs=", 2099350607), S.d("/3kV+H6x4W0=", -1057428054), S.d("hNWmTJg+vR0oOnfXnGWx1S8L", 1302375206));
            C_42232651 var30 = var1.f_26407825.m_99124674(-4500);
            var1.f_81460813 = new C_24654288(var30);
            var3.f_47825615 = false;
            var3.f_35148123 = 0.3;
            var3.f_80036488 = 0.0F;
            setField(var7, Recovered_1m.class, S.d("UHOu9EX5j1wOpEvQhGM=", -1731561816), false);
            boolean var37 = (Boolean)call(var7, Recovered_1m.class, S.d("jJI1zi4MHLJH1jCGeVgF7/df0YYjiEMLdx4=", 1877238402), new Class[]{Minecraft.class}, var1);
            var3.f_35148123 = -0.2;
            var3.f_80036488 = 0.6F;
            setField(var7, Recovered_1m.class, S.d("CDcDN1lfoGkaCiBjG28=", -1217431602), false);
            boolean var44 = (Boolean)call(var7, Recovered_1m.class, S.d("KxlL3IOoPjr/HQXpoiLwL8YQ4b6AKJTx8+E=", 1448237113), new Class[]{Minecraft.class}, var1);
            this.ckLog
               .append(S.d("EAC4AgchNGKoix3TmF3dHAsGMwwFWDxNYUQjgjbblmcXutBgNnUWiX9pbMJJJg==", -988413820))
               .append(var37)
               .append(S.d("YhmDMYIoAdhM6Fg4lU9Hvor0yy87XUhmYYZqNIhs7zygUAQdHWevf4MHNMTpikl/7NIsxdWQ", -108713527))
               .append(var44)
               .append(S.d("Y8XP3AwdHKHbAV4MOp/wHeUs1v7TJjQIdhXztA==", 1639173685));
            var7.enabledProp().set(false);
            setOpt(S.d("wxOLrvkA50l08y8/dXHQ+0NQQ2I=", 344518257), S.d("0U6Q3Db5TDo=", 903267339), S.d("U0f3Hv+PVssxtA==", -1234307355));
            var1.f_26407825.m_89704395(-4500);
            var3.m_83442988(
               String.format(
                  S.d("BqjwRIoPxFfYeghe7FE+o00MHO5Y4+pHZ5RI6dZQAryKDpBaYR3CTHQzM317nvYwcKR8jpTV", -519105985),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("06LOG+75i0Jsq/2ZyBXWsO+BnA336RM3reSrA+s1ZsbOfpMyAnkx2UKFq/Mhc5hkyd3uJlCNxpBx/+36mYY=", -931005830),
                  var4 - 6,
                  var6 - 30,
                  var5 - 6,
                  var4 + 8,
                  var6 - 30,
                  var5 + 6
               )
            );
            var3.m_83442988(String.format(S.d("T9/xVYvqNAPxlZqT7O1qQtaG9w1TkI9mkyrSiPzyLXMlpt1tzjQetGkCImurMZts", -576802694), var4, var6 - 1, var5));
            var3.m_83442988(S.d("8H8K7nss3cMv72i4oz7hK/AbXIxCTQ==", -1510755020));
            var3.f_29439708.f_13682807 = 0;
            var8.enabledProp().set(true);
            setOpt(S.d("OFki+jXW3h7mmRj6hbD9WZJyb9Ty7+lmUIU=", 708198629), S.d("sAHX8n6CXlOp9ywws/dlbwoSy4VDGO/fuAlMmR6I+Sv5eK56", 342302509), true);
            setOpt(S.d("CogbaSo8B/IrQm3Te9694Rhk3JBt4LPUccQ=", 1806224849), S.d("5LuMJQpRAMSmye2Nm+Ld0jvYyIumLizkCNYWOQ==", 1276521760), true);
            setOpt(S.d("9ug+dkkAnW7QPulr8OjBCOMYi7zTrfV3WYY=", 1959340576), S.d("/CCXI9HPhEVpCEIv7ZvnvnDnq1y493hg", 1339114276), true);
            setOpt(S.d("KansULgkts6U5gRq/kXhSvo27OQz0SaVwlE=", 303471833), S.d("7qgET3soC/qe0hbP00Hs5w33VpJBOt/IqiI=", 966098392), false);
         }

         if (this.ticks == 74) {
            var3.m_66427024(var4 + 1.2, var6, var5 + 0.5);
            var3.f_80130373 = var3.f_74900774 = 90.0F;
            var3.f_03549461 = var3.f_45219594 = 80.0F;
            var3.f_24826402 = var3.f_21201587 = 0.0;
         }

         if (this.ticks == 80) {
            this.ckLog
               .append(S.d("tahiuuCETiX081SzTtrvLaQThpRYsCuENFD6IahZfnFBbqg+xMp8fjxcTlRopiPTCHjCJn+5eX+sEwXojCK64Y+076Ms6rpN", -1044448629))
               .append(var1.f_58088711.f_89071996.m_70603120())
               .append(S.d("WCmSN/+M4uB2S4+V", 1658356624))
               .append(getField(var8, Recovered_3y.class, S.d("KQlbrJVmPps+1/S0NBv8I5en", -749407384)))
               .append(S.d("Ajpb9MryUYhSC9YTYiIVb6GGG5Y=", -1535574462))
               .append(var3.f_47825615)
               .append('\n');
            Class<Recovered_3y> var31 = Recovered_3y.class;
            C_32594356 var38 = new C_32594356(var4, var6 - 1, var5);
            int var45 = var1.f_58088711.f_46759128.m_31350030();
            int var49 = var1.f_58088711.f_15607202.m_31350030();
            double var51 = var3.f_78826675;
            double var15 = var3.f_97691941;
            String[] var17 = new String[]{
               S.d("y00h/H6oaR9oqaHqSD48GfN6L9wNzRhRnCzNnc/wteVrjSAUxOQwHBWJUy+JsbJXHC/1r/5bXb0anA==", -203474106),
               S.d("foOcHRg1/+rLf3UJZatlrtUIMeyV/+ijXaOO5Qr8tQFS6z3eFEvF+A/ojnH66KPpl7Tqqwclbtn3yzscTc8=", -2052063159),
               S.d("9fI8CEOOgJ5k6R5kxNWJwyFDbZItBXuZpGiS64kI5eKTNdoL8S8I0Fx7rTk50m2uhZNi2gPh43GLBw==", -1959012125),
               S.d("GSAYEJl006/m2ZqBO9vj8yN1ZgznmSSjCstgTyoKBFBu1hCTeNuj5IS3UIuUSEN6RIYixswIcxi2tqrslSAb8A==", -1402029776),
               S.d("01rULwYBli/b7zK2oRu/zHEPjonkeY3TxK1aK+lEeapS9s69HSU=", 1307601950)
            };
            boolean[] var18 = new boolean[]{true, false, false, true, false};

            for (int var19 = 0; var19 < var17.length; var19++) {
               C_23708450.m_57566831(var45, var19 != 3);
               C_23708450.m_57566831(var49, var19 == 3 || var19 == 4);
               var3.f_80130373 = var19 == 2 ? 90.0F : 135.0F;
               var3.f_47825615 = true;
               double var20 = var19 == 1 ? 0.95 : 0.5;
               var1.f_81460813 = new C_24654288(new C_94584382(var4 + 1.0, var6 - 0.5, var5 + var20), C_28786548.f_13837784, var38);
               boolean var22 = (Boolean)call(null, var31, S.d("AGEs1KOItsGYiCYY1jX8QhhFD9pfCg==", 707384614), new Class[]{Minecraft.class}, var1);
               this.ckLog
                  .append(S.d("04cwIA==", -1615780091))
                  .append(var17[var19])
                  .append(S.d("68Hsy61vcLXQNJ2Q0Rk=", -651560751))
                  .append(var22)
                  .append(S.d("DgwaYuT/MaKZf4HyBuU=", 1496554474))
                  .append(var18[var19])
                  .append(S.d("6tpyUA==", 1567675534));
            }

            C_23708450.m_57566831(var49, false);
            C_23708450.m_57566831(var45, true);
            var3.f_80130373 = 135.0F;
            setField(var8, var31, S.d("+eoee76XfjZBlsBe4y4VMsVS", -758254882), true);
            setField(var8, var31, S.d("ClsyfUyvy3yz8V1wFtBwvpYDj/L+6f9DRTGX+zD2JWX3lA==", 2019202409), 0);
            var1.f_81460813 = new C_24654288(new C_94584382(var4 + 1.0, var6 - 0.5, var5 + 0.5), C_28786548.f_13837784, var38);
            this.ckLog
               .append(S.d("xDDJQ+aP399EV3btHtFypFgDWHxvR3M47EAInXpOD4CpTRZS93nwh839cv1LBtuligNl1KnPiSDt+PSBd3+3NM5n/yjhs4rwBXg=", -1101618377))
               .append(Mods.holdsUseClick())
               .append(S.d("yUSakdVSbFZNaWfv8Hfvz5bRbesl+0p8S3g=", 252368719));
            C_23708450.m_57566831(var45, false);
            var8.enabledProp().set(false);
            setOpt(S.d("IbqxytUT1ww+7mTiFPcZvge0oHGDPAeRUHs=", 33751581), S.d("0ys/uGiAmk1JpOblz5c8KbCM5NikSpOoD+1ZnnDx87J30goR", -734135484), false);
         }

         if (this.ticks == 84) {
            var3.m_83442988(S.d("ocleai/Xfs12XMRJsLshJOlFQ03t8g==", -511908569));
            Files.write(
               new File(var1.f_25803373, S.d("VTBojl1XKMyZeG2JaLvd3BmNCdcwUbjQo0Q=", -401623634)).toPath(),
               this.ckLog.toString().getBytes(S.d("gvej2jH9Wl4Tsg==", 582537361))
            );
            var1.m_12353564();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.m_12353564();
      }
   }

   private void viewClipTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      C_57778754 var3 = var1.f_28396371;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.f_58088711.f_30564865 = false;
            var4 = this.clutchX = C_45510667.m_80489169(var3.f_78826675);
            var5 = this.clutchZ = C_45510667.m_80489169(var3.f_97691941);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);

            for (Mod var8 : Mods.all()) {
               if (S.d("E+jXvAqBpfMJVTYCsYWLWQ==", 375790568).equals(var8.name) || S.d("8G8gj1AxzvdRZxF1KCpjTQxR", -1583826283).equals(var8.name)) {
                  var8.enabledProp().set(false);
               }
            }

            var3.m_83442988(S.d("uR18e2UXOmdoX+9uetc9s+GAiRYW9A==", 397295038));
            var3.m_83442988(S.d("SLUo9QVz+bDODpzAGVjxrsnR", -1179915796));
            var3.m_83442988(S.d("ti6K7HvatB7aLMW7D7yRGuEcekgmW5oxjSMnM97DaTRhKP89Kl9Kfd1/mw6VxQ==", -882786679));
            var3.m_83442988(
               String.format(
                  S.d("dgtJBwavQ8WDSNiyueSiDZZKVUqBs+CROB97cO2jUY1S18Gbxeamb/ADlWQ3F3MsoyR8E+R+", 1649273725),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 10,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("O2XrD9bSmygIpTH0HF+fowjB2wkRWNkkQcUwO5htLnBHlDdA1K5ETje6TKzuKL9JMKhZqhTMqcQD1g==", -1579566347),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 10,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("33rmAWD5TUOOWICtuvZ1kXmCkNAMcaUI5lmDVqq6yzPZDeJoToIgRz0rfjpbgf2cILeIN8uwVNI0VQ==", -1760650294),
                  var4 - 4,
                  var6,
                  var5 - 4,
                  var4 - 1,
                  var6 + 6,
                  var5 + 4
               )
            );
            var3.m_83442988(
               String.format(
                  S.d("d2mhOy8K/arpLzqB3NpdZZbUEG4FtT2cJxg0wm8ve1aDBxniRiBKadwLkYMoOV5OHibUoD/1COaGvuPa5ngmOJC5+qg=", -692788287),
                  var4 + 7,
                  var6,
                  var5 - 1,
                  var4 + 7,
                  var6 + 2,
                  var5 + 1
               )
            );
            var3.m_83442988(String.format(S.d("LSrvVYBXtITSx4NrzGRPA1p+lPyPOX6m2BUlV4MUq9odaURxM9XYOx7QG1rV/qTESYd7jg==", 406313627), var4, var6, var5));
         }

         if (this.ticks == 30) {
            GameProfile var22 = new GameProfile(UUID.randomUUID(), S.d("BhYwdRsE", 395305723));
            GameProfile var26 = new GameProfile(UUID.randomUUID(), S.d("Ek8q/IcSrsc=", 1250247665));
            Field var9 = C_88014908.class.getDeclaredField(S.d("tOP2SZELYLm7jFmkYo5rQUV1Z7rkm3sGPAg=", -1572392832));
            var9.setAccessible(true);
            Map var10 = (Map)var9.get(var1.m_55181026());
            var10.put(var26.getId(), new C_97147141(var26));
            C_54810664 var11 = new C_54810664(var1.f_26407825, var22);
            var11.m_03000503(var4 + 2.5, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.f_26407825.m_34714727(-4400, var11);
            C_54810664 var12 = new C_54810664(var1.f_26407825, var26);
            var12.m_03000503(var4 + 3.5, var6, var5 + 1.5, 90.0F, 0.0F);
            var1.f_26407825.m_34714727(-4401, var12);
         }

         if (this.ticks == 34) {
            var3.f_80130373 = var3.f_74900774 = -90.0F;
            var3.f_03549461 = var3.f_45219594 = 10.0F;
            C_40996800 var23 = (C_40996800)var1.f_26407825.m_99124674(-4400);
            C_40996800 var27 = (C_40996800)var1.f_26407825.m_99124674(-4401);
            this.vcLog
               .append(S.d("DuaQJeEjSvGWPoD31OBzNdxhYR4=", -537639087))
               .append(Bots.isBot(var1, var23))
               .append(S.d("tU8ZTpOptBcfurn/", 114310085))
               .append(Bots.isBot(var1, var27))
               .append(S.d("lFR7AddZU2RlCjyX", -2019377446))
               .append(Bots.isBot(var1, var3))
               .append('\n');
            Method var30 = Recovered_22.class
               .getDeclaredMethod(S.d("8VOSS0AeAbG4raS6rGzmOAdiKcyn+0Pd", 207197248), Minecraft.class, C_57778754.class, double.class);
            var30.setAccessible(true);
            Object var31 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("3TIrFxpWoe+Qv/cnk9GWsY0NWX5WM471mA+WL3ipLjfFmfzU", 1392363981))
               .append(var31 == null ? S.d("FIe+Wcmok4k=", 274419426) : ((C_40996800)var31).m_98997855())
               .append(S.d("q8BGvHmB7Gfy5dXuYeq/dNbGgcv00yKj", 1507768944))
               .append('\n');
            var1.f_26407825.m_89704395(-4401);
            Object var32 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("ED0uhdNNltDYkqPzfgfYT1EE5vYAcw==", 443784829))
               .append(var32 == null ? S.d("DT9le8yC8NQ=", 1349479787) : ((C_40996800)var32).m_98997855())
               .append(S.d("ku8H3/TvzDnVcClhsWq/y6S26nEmXg6K", 736181780))
               .append('\n');
            var1.f_26407825.m_89704395(-4400);
            var3.f_29439708.f_13682807 = 0;
            o var33 = var2.getTrajectories();
            var33.enabledProp().set(true);
            Method var13 = var33.getClass().getDeclaredMethod(S.d("HsfPaGXHLh4Ij9TLAj57Qg==", 1448603926), Minecraft.class, float.class);
            var13.setAccessible(true);
            Object var14 = var13.invoke(var33, var1, 1.0F);
            var3.f_80130373 = var3.f_74900774 = -80.0F;
            Object var15 = var13.invoke(var33, var1, 1.0F);
            Field var16 = var15 == null ? null : var15.getClass().getDeclaredField(S.d("c4KxSrV66zR/eD4I", -1983105180));
            String var17 = S.d("v1xIhAVBIW4=", -310571689);
            if (var16 != null) {
               var16.setAccessible(true);
               List var18 = (List)var16.get(var15);
               C_94584382 var19 = (C_94584382)var18.get(0);
               C_94584382 var20 = (C_94584382)var18.get(1);
               var17 = String.format(
                  S.d("UflqStN9VZ8=", -844329694), Math.toDegrees(Math.atan2(-(var20.f_96140729 - var19.f_96140729), var20.f_88390642 - var19.f_88390642))
               );
            }

            this.vcLog
               .append(S.d("92UyrAKfKPBijINLmFJWQczqVDfndMUCXg9Ij1tYtB/nnw==", -28274449))
               .append(var14 != null)
               .append(S.d("Da+Q2VOEmTOJUMwZHw/6IOZxWSu8L3tp3f0=", -1380405302))
               .append(var14 != var15)
               .append(S.d("lnmipC+/9NniFbUBpI+Kalms", 1073895286))
               .append(var17)
               .append(S.d("i8H4NYAyBggoNjzQxxaUqz+eiiPVvP8T+a4=", 72299756))
               .append('\n');
            var3.f_80130373 = var3.f_74900774 = -90.0F;
            var3.f_29439708.f_13682807 = 8;
            var1.f_58088711.f_33865429 = 1;
         }

         if (this.ticks == 44) {
            this.shot(var1, S.d("mLTU4bw3YYMGWtWaM2lUUY8yZJuRjtobHx9IhamyauE=", -814525608));

            for (Mod var28 : Mods.all()) {
               if (S.d("j6Y7Ys2+Y4EGHG952unLlRJs", -1779934113).equals(var28.name)) {
                  var28.enabledProp().set(true);
               }
            }
         }

         if (this.ticks == 70) {
            this.shot(var1, S.d("+xlG9EAdVb3xpmg/5lr5CVx5WE2FuhQaDMICzr9y", 1598331270));

            for (Mod var29 : Mods.all()) {
               if (S.d("Ns26lLgL50EY6eJugVvFYdjT", 1051022272).equals(var29.name)) {
                  var29.enabledProp().set(false);
               }
            }
         }

         if (this.ticks == 90) {
            this.shot(var1, S.d("R/wCTaLc0CYhhJ7UBZL8lVsJ1KrTD8i+OLZLazNsOrV5Eg==", 1658063033));
            var1.f_58088711.f_33865429 = 0;
            var3.m_83442988(S.d("q+BtkXJmDA6XJeYvzgkWdeL8lLFtrA==", -1881001949));
            Files.write(
               new File(var1.f_25803373, S.d("61v4YfPyVM7jOLNlyzsmnLzRL+lPIAP3", 1512160387)).toPath(),
               this.vcLog.toString().getBytes(S.d("I3djeSQ7W+k8Qg==", -874377493))
            );
            var1.m_12353564();
         }
      } catch (Exception var21) {
         var21.printStackTrace();
         var1.m_12353564();
      }
   }

   private static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private void mouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new C_43718703(var1).m_51467571() * (Float)field(this.modeGui, S.d("kOf9U5CA6KV14t63E5M=", -779707267));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.f_74192110 - 1 - Math.round(var3 * var4));
   }

   private void modeTipTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.f_58088711.f_30564865 = false;
            ModernGui.showPage(S.d("cxLEXX8ifRtENJZA", -727905769), S.d("/XfJ8XQA8lCy5tMlrCiL3Eel1+M=", -1331097012));
            this.modeGui = new ModernGui();
            var1.m_52715402(this.modeGui);
            Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
         }

         if (this.ticks == 20) {
            Map var2 = (Map)field(this.modeGui, S.d("76THrDFnUZM=", -1248822895));

            for (Entry var4 : var2.entrySet()) {
               if (var4.getKey() instanceof Setting.Mode && S.d("yrdVuKqC9GU=", -103557794).equals(((Setting)var4.getKey()).label)) {
                  int[] var5 = (int[])var4.getValue();
                  this.mouseAt(var1, var5[0] + 12, var5[1] + var5[3] / 2.0F);
                  this.modeLog.append(S.d("ROocwnsx2/EHW/rylkqbzQ5PtvFVieIQHno=", -1688032712)).append(((Setting)var4.getKey()).tooltip()).append('\n');
               }
            }
         }

         if (this.ticks == 40) {
            C_51413985.m_82944719(
               var1.f_25803373, S.d("iO0a1R/jZjuoeOxTp/V2wSd6RD8UTHDA67sJtgmHRc3/rdqtV3Y=", -1346315898), var1.f_31800787, var1.f_74192110, var1.m_17688331()
            );
            ModernGui.menuToOpen = S.d("k0AnfuSeT+M=", -944007999);
         }

         if (this.ticks == 48) {
            float[] var7 = (float[])field(this.modeGui, S.d("z+/PG6mwoP4kV8M+FuuGpw==", 1388533221));
            float[] var8 = (float[])field(this.modeGui, S.d("MZFHSjayuCoOgztv2dtK1wFZJtJe0Q==", 431522216));
            if (var7 != null && var8 != null) {
               this.mouseAt(var1, var7[0] + var7[2] / 2.0F, var8[0] + 27.0F - var8[2]);
            } else {
               this.modeLog.append(S.d("f2ujXeL+RuQunPVuAf3a5u03hjbnXeBmnGeq4Q==", -1706714176));
            }
         }

         if (this.ticks == 66) {
            C_51413985.m_82944719(
               var1.f_25803373, S.d("dC55bxP5+lMXfDOsJoqImaTmatCpgkazVKhie4oBivTS+meNZN4=", 1124973763), var1.f_31800787, var1.f_74192110, var1.m_17688331()
            );
            this.modeLog.append(S.d("wKZezKgmKcUfueoGuGctqIpPa14S2A==", -1591303887)).append(Setting.hoverHint).append('\n');
         }

         if (this.ticks == 68) {
            var1.m_52715402(null);
            Files.write(
               new File(var1.f_25803373, S.d("bM5Q4SnwYeIZ9LVmpDesQBTKrhr0fw==", -603401682)).toPath(),
               this.modeLog.toString().getBytes(S.d("GxRqwBHAC/yrtw==", -230766120))
            );
            var1.m_12353564();
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         var1.m_12353564();
      }
   }

   private void velocityHoldTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;

      try {
         var1.f_58088711.f_30564865 = false;
         Object var3 = Snowy.instance.getClass().getMethod(S.d("LkMX93K5qIED8CYdU+BF3hslVYOLig==", 820582324)).invoke(Snowy.instance);
         Field var4 = var3.getClass().getDeclaredField(S.d("g0PnLSj4ZppGinBSp2mcdQ==", 29960182));
         var4.setAccessible(true);
         Field var5 = var3.getClass().getDeclaredField(S.d("6wHMNEvfNoAf5oTN08cSTw==", -1082535712));
         var5.setAccessible(true);
         if (this.ticks == 10) {
            for (String var9 : new String[]{
               S.d("E84ZsitedComtKkWjbNkp6XB45JZfw==", 949369500),
               S.d("OM2RTzNls7aqINRDnWGQKBZYg1MhG1PQmJW9Tdfhnd8=", -679487148),
               S.d("4Yr6GZEeQwmhOU+IE5Bk6Ev7nC20i1zeBQDm3w/IZblw4w==", -2077908536),
               S.d("PySXE999ReuKDhYPLBxXcfCqRC9Nl4QmVEzQa/r+hcg8a4pU", 34062366),
               S.d("PoCVu51lYW8NAzcHrHSnzy5/7I+KjhQ1RaPtvF87M2i/DNhQ12JwZw==", -1065979981)
            }) {
               ((Property)var3.getClass().getMethod(var9).invoke(var3)).set(S.d("KgNcl8Zqlyj4UYytVWVSfxUBxw6qhg==", -1525911522).equals(var9));
            }

            ((Property)var3.getClass().getMethod(S.d("Pk1TmdA+ZrK0HDH0GhQ8hQ==", -1337903463)).invoke(var3)).set(S.d("sS9nFKUmgsjTQQ==", -439208766));
         }

         if (this.ticks == 20) {
            this.velHold = InboundPackets.holdAllButConnection(S.d("+nheBlaGxus=", -2024946498));
            C_27971442 var11 = new C_27971442(var2.m_27036738(), 0.3, 0.4, 0.0);
            boolean var13 = InboundPackets.intercept(var11);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "+hZxJiBkyw5DyJeukUAa+0f35tPWDwO0g4WiFKmQpSXKKtkwDhSMfG4ykpSvBgA0Yp0kC2dj8LomCQruigyAVx0UPQP534S0uvAHedSAFDCEtuBIYGwrso8efDwJjQU6zsK7b/W9+dSGQPC53I5tSwgfQ8lBi7sjjIBoaO8s7q+OmhEApi7lDw==",
                        -1296633959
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
                        "+Q54+4KSktGo6SFuVVrKzjZgUKYOFzDyL1yhwx5kLVU4QPOOd/jvfTM8CKis9HEKQe5tHu8ed6JiqOzpE4oZbqmzueYpKcx3tsAyUoiMGAcufj/fGM/j3Wr+DfK3ynOJFAfllL9qsuZI9CfyfuOzbuEwU0QNV1gEL00onRzftgSehiyAD4HANww7X4CiphZAO5BqDjcc",
                        1028734080
                     ),
                     var2.f_35148123,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
            var5.set(var3, false);
            C_27971442 var12 = new C_27971442(var2.m_27036738(), 0.3, 0.4, 0.0);
            boolean var14 = InboundPackets.intercept(var12);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "rolmvLfbOoDvsEwXPlvpStUfED11fegp1/2gGIiNVnJexIGrR3W1tu0YVQ8N/DLID8OmpiBZ2NSP7Vvz6kfyJLxWYMNWTKgtg+RsVJzGxQKM8Q/Dw80cwtiAJr4LY+3MRMfdkK1s80bm5g8kZ+8gaI4PM9Tmjw==",
                        1188821653
                     ),
                     var14,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
         }

         if (this.ticks == 40) {
            Files.write(
               new File(var1.f_25803373, S.d("QwI2MKeOegcOBiIvlM2xT2A+T9KX7w==", -1850544967)).toPath(),
               this.velLog.toString().getBytes(S.d("vVi1JMGM7k6YwA==", -357151762))
            );
            var1.m_12353564();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.m_12353564();
      }
   }

   private void againstWallTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;

      try {
         var1.f_58088711.f_30564865 = false;
         int var3 = this.clutchX;
         int var4 = this.nukerY;
         int var5 = this.clutchZ;
         if (this.ticks == 20) {
            this.clutchX = var3 = C_45510667.m_80489169(var2.f_78826675);
            this.nukerY = var4 = C_45510667.m_80489169(var2.f_31030949);
            this.clutchZ = var5 = C_45510667.m_80489169(var2.f_97691941);
            var2.m_83442988(S.d("2MpGKz8cHUZDkyk4uoiCCaCZ4pgdMw==", 1842908603));
            var2.m_83442988(
               String.format(
                  S.d("p3QIOZfCwo4pnyxFFnWZoLInwEQGU83XejN7r0FBU6AiGHvBvPEViHkuKUDcBLWGOXKHlndi", -226472956),
                  var3 - 3,
                  var4,
                  var5 - 3,
                  var3 + 3,
                  var4 + 3,
                  var5 + 6
               )
            );
            var2.m_83442988(
               String.format(
                  S.d("s5qQTAmsLze1KgCJOxBo34qYH7VNd6DJyucBbNoUIJcH8UHk1JoAAiXDrs/niTF1FDXMSYfzT/b5yA==", -364289625),
                  var3 - 1,
                  var4,
                  var5 - 1,
                  var3 + 1,
                  var4 + 2,
                  var5 - 1
               )
            );
            var2.m_83442988(String.format(S.d("qSWwvsYq32A2TkeCOpkqAHV8Lrcww3ZXIfEBel/4sciSqe6URtnBZkUZsn3+GA==", -284083527), var3, var4, var5));
         }

         if (this.ticks == 30) {
            Field var6 = C_88014908.class.getDeclaredField(S.d("pLfGf0hrv10I2OKJfhCN2YOGybvKELKh0Zo=", -1254769929));
            var6.setAccessible(true);
            Map var7 = (Map)var6.get(var1.m_55181026());
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("Ms9YeQo+SBh0EA==", 886526227));
            var7.put(var8.getId(), new C_97147141(var8));
            this.wallEnemy = new C_54810664(var1.f_26407825, var8);
            this.wallEnemy.m_40441167(20.0F);
            var1.f_26407825.m_34714727(-5300, this.wallEnemy);
         }

         Recovered_2t var15 = Snowy.instance.getAutoBlock();
         Method var16 = var15.getClass().getDeclaredMethod(S.d("zGT2dOm27MTczdZw/f/DyUZVPimpHA==", -1064654226), Minecraft.class, C_57778754.class);
         var16.setAccessible(true);
         double[][] var17 = new double[][]{{40.0, 2.5, 1.0, 1.0}, {50.0, 3.5, 1.0, 0.0}, {60.0, -2.5, 1.0, 0.0}, {70.0, 2.5, 0.0, 0.0}};

         for (double[] var12 : var17) {
            if (this.ticks == (int)var12[0]) {
               if (var12[2] == 0.0) {
                  var2.m_83442988(
                     String.format(
                        S.d("UtK6UZtles97pqAc4NLXo2ou/MTysuaKWn2EgVt0/WwfdIbNXvVAoiw+UjyNZKRMy9eBDf/I", 810274083),
                        var3 - 1,
                        var4,
                        var5 - 1,
                        var3 + 1,
                        var4 + 2,
                        var5 - 1
                     )
                  );
               }

               var2.f_80130373 = 0.0F;
               this.wallEnemy.m_03000503(var2.f_78826675, var2.f_31030949, var2.f_97691941 + var12[1], 180.0F, 0.0F);
            }

            if (this.ticks == (int)var12[0] + 5) {
               boolean var13 = (Boolean)var16.invoke(var15, var1, var2);
               this.wallLog
                  .append(
                     String.format(
                        S.d(
                           "ZZDkshSRi0pj9F8+m3abWXNDd7IoLRLd4nSbk7Hn/pIEYWmJlWum8M/y0fKG3Dk0EaTAMSSKstAFxJfPMsNzvldIDoMoNJNoBhu/iKIbxW9O2STBfTlepLd/pdI9aJmQI8ZJ2Yz0GylWwI8+Pyhmtw==",
                           -1167352370
                        ),
                        var12[1],
                        var12[2] == 1.0 ? S.d("XvwapKbYj6vTx74b", -982574704) : S.d("+5r4hLdoygk=", 608410367),
                        var13,
                        var12[3] == 1.0,
                        var13 == (var12[3] == 1.0) ? S.d("pm1+bA==", -1567877328) : S.d("o8z/ivepL/JCrA==", -2138959984)
                     )
                  );
            }
         }

         if (this.ticks == 80) {
            Files.write(
               new File(var1.f_25803373, S.d("uI59k68k83anexBkTcxfdg==", 1365083788)).toPath(),
               this.wallLog.toString().getBytes(S.d("JjJ/pXupKB7gwg==", -1243417927))
            );
            var1.m_12353564();
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         var1.m_12353564();
      }
   }

   private void antiPearlTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;

      try {
         var1.f_58088711.f_30564865 = false;
         Recovered_2o var3 = (Recovered_2o)field(Snowy.instance, S.d("GI2qaaHFt88qJ9rCmOc/i8bQCkCF+kDxRbILLVBE", 764508245));
         Recovered_12 var4 = (Recovered_12)field(Snowy.instance, S.d("MuhfAiPlht/kUfdZYo0TaNWt2MzSTDLyu+2yYp7GD1M=", 2121582661));
         C_73166169 var5 = var1.f_26407825.m_63054104();
         if (this.ticks == 5) {
            this.apWasOn = var3.enabled();
            var3.setEnabled(true);
            var2.m_83442988(S.d("oPf966iqYijChZPH/KZpe/gx", 1476581127));
            var2.m_83442988(S.d("n2Axp/+BlQK6aLhHmFCbbCVGgDKtsK1l1tgOBQCGSDJlfuY3Ukyb2T4Bh3wFIQ==", 1034485007));
            var2.m_83442988(S.d("68rE7L20+ImSl8+B8tj21e1FyfotJC2D+IrtH7pVi/gCNA4f+ywrpEnhiST3xe09uE/dyoxnOJVJPJL6zCY=", 629102925));
            C_30593188 var6 = var5.m_51070338(S.d("KIkk39bYpdP4s+1PduQ=", 193112562));
            if (var6 == null) {
               var6 = var5.m_33408372(S.d("Os2tWToJASGXdvw1fmo=", -518272022), C_66561723.f_36934639);
            }

            var6.m_54775007(S.d("/orE7xrv+1D1J3s8yO94Wg==", 983439463));
            var5.m_17466462(1, var6);
            var5.m_82461954(S.d("XAtkPp4g5vlHW2D7nenFGFGfEVE3JEp5", -1187679444), var6).m_75787907(2);
            var5.m_82461954(S.d("a3RwqF5RH7FC61YX045gzx0P", -1995441125), var6).m_75787907(1);
         }

         if (this.ticks == 30) {
            var2.f_80130373 = 0.0F;
            var2.f_03549461 = -20.0F;
            this.apLog
               .append(
                  String.format(
                     S.d("U6DwbuhgVZYH8dxNDT31oT8RdaJkisaA3hCwESqecxiygOJeLnTL34+0579uKXM7SR1A7nMnI5gWYzZnQLw=", -381839559),
                     var2.f_78826675,
                     var2.f_31030949,
                     var2.f_97691941,
                     var4.inBedWarsGame()
                  )
               );
         }

         if (this.ticks == 40) {
            this.apLog
               .append(
                  S.d(
                     "KaqRcYFB0ooF4jjasOlF+DIgIOroFGGyn2HUBbNpHPKmcbUv4TKfSR8t/42Vbh285WzTceI20EMxLGshQNYzPAhO7zlhDiEblaZzkpCcP0YbWW2sRR4FRPUMUgf2+gBSjmQEQXm48dVDlvJFgTA4/kzSvdJqJRUfjmM=",
                     137381701
                  )
               );
            var2.m_83442988(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "JTzaUVMMmlaVD+n0qyhCnECLl6pl+T/zY5K832ZX7v3Vn6MUGV0/roKsfpEoCLAzC3VjHMDb4ka5RL4EKb8By4wzZ49wxUTlDWG0arqrfrgTY86BPQT7Mpbb4NF7whUM58raXfozNNnw4FuZihO7Nzv9oJ6Xj5FyUp5DmZob",
                     -1946356812
                  ),
                  var2.f_78826675 + 30.0,
                  var2.f_31030949 + 14.0,
                  var2.f_97691941 - 20.0
               )
            );
         }

         if (this.ticks == 110) {
            float var24 = (float)Math.toRadians(var2.f_80130373);
            float var7 = (float)Math.toRadians(var2.f_03549461);
            double var8 = var2.f_78826675 - Math.cos(var24) * 0.16;
            double var10 = var2.f_31030949 + var2.m_75246573() - 0.1;
            double var12 = var2.f_97691941 - Math.sin(var24) * 0.16;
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
                     "NkDAdK9VUJL+0odmKndDvcFeqvBhvLPuaXgJRcwXDDQ0LWi68YWXCvAqo1qyosne7Lr1UVTCGgBm1SnnWx+KSPuEZ4YS/HUuVZRkvzurt2VqBa4frcF3oZmzKLJTAWy91wgd6EB4Nw1753knfu8Bxg==",
                     -1250796663
                  )
               );
            var2.m_83442988(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "OKC/dzuVgldzv5Bs37SV/dmK1tgX0UQE0nMEO+YvtZ0pMVxOvhtoFey09TCHU2tYVQw3bwgRyReq6ZqR1JaGQ2C1YAaAzHl8/MEjTUkpiZ5fflAwtsGQ2+4ZtpQ8Ku1aseB7qYkJmuyDgjvILo6N7vLvaH1cO3VktDA8ICs3vcP/yg==",
                     -591066488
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
            Recovered_3i var25 = var4.getPearlTracker();
            String var27 = S.d("3O/wbMHKJJt4HFI8s/M=", -2068435032)
               + var25.getPearlsSeen()
               + S.d("Qo40dpzeeangxcwgQQe0Mg==", 1962087142)
               + var25.getTargetId()
               + (
                  var25.getTargetId() == -1
                     ? S.d("9PWhg7VfRVdnjUTCjk+rVQ==", 723870285) + var25.getLastReject()
                     : S.d("ibl4XLPA2D+LirFCha833b8f", 1810217134) + var25.getTargetThrower() + S.d("6FuPsI1WvFLGJ1KC", 504900788) + var4.getGate()
               );
            String var28 = var27.replaceAll(S.d("hdpfYqdtLa0UoLhS37QO4w==", 1141829084), S.d("4+s=", 441666564));
            if (!var28.equals(this.apLast)) {
               this.apLast = var28;
               this.apLog.append(S.d("C0s=", -1273168200)).append(this.ticks).append(S.d("GZsY7w==", -1429842288)).append(var27).append('\n');
            }
         }

         if (this.ticks == 190) {
            Files.write(
               new File(var1.f_25803373, S.d("gxlV4uy1v8U/Fvc81QnvSpTOnnkGg03h1+k=", 740932309)).toPath(),
               this.apLog.toString().getBytes(S.d("gOSOv4g7XncOEA==", 663558747))
            );
            var3.setEnabled(this.apWasOn);
            C_30593188 var26 = var5.m_51070338(S.d("38Kdfvqgt0WMuNvuFTg=", -1491589088));
            if (var26 != null) {
               var5.m_03546530(var26);
            }

            var1.m_12353564();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.m_12353564();
      }
   }

   @SubscribeEvent
   public void onDropdownFrame(TickEvent.RenderTickEvent var1) {
      if (this.ddCounting && var1.phase == TickEvent.Phase.END) {
         this.ddFrames++;
      }
   }

   private void ddMouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new C_43718703(var1).m_51467571() * (Float)field(this.ddGui, S.d("JVO0DuH4gkFeLyx8DRs=", 1982637201));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.f_74192110 - 1 - Math.round(var3 * var4));
   }

   private Tab.Module ddModule(String var1) {
      for (Tab var3 : ClickGui.allTabs()) {
         for (Tab.Module var5 : var3.modules) {
            if (var5.name.equals(var1)) {
               return var5;
            }
         }
      }

      this.ddLog.append(S.d("77u53i7Db1dTFNSDCSENyvXn0No=", 407743121)).append(var1).append('\n');
      return null;
   }

   private void ddShot(Minecraft var1, String var2) {
      C_51413985.m_82944719(var1.f_25803373, var2, var1.f_31800787, var1.f_74192110, var1.m_17688331());
   }

   private static Object ddStatic(String var0) throws Exception {
      Field var1 = DropdownGui.class.getDeclaredField(var0);
      var1.setAccessible(true);
      return var1.get(null);
   }

   private List<Object[]> ddRows() throws Exception {
      ArrayList var1 = new ArrayList();

      for (Object var3 : (List)field(this.ddGui, S.d("J3LKOyeL10s=", 776076757))) {
         var1.add(
            new Object[]{
               var3,
               field(var3, S.d("qRh0aOuibH9uR2Aa", -1403248065)),
               field(var3, S.d("UY/ImuDCY950lP5r2jU=", -951808617)),
               field(var3, S.d("RBYNBaPkNRs=", 1644235487))
            }
         );
      }

      return var1;
   }

   private void dropdownTest(Minecraft var1) {
      try {
         Profiles var2 = Snowy.instance.getProfiles();
         GuiConfig var3 = Snowy.instance.getGuiConfig();
         if (this.ticks == 5) {
            var1.f_58088711.f_30564865 = false;
            this.ddInputPasses = 0;
            this.ddFrames = 0;
            this.ddCounting = true;
            var1.m_52715402(new C_85740840() {
               public void m_28042391() throws IOException {
                  ShotTour.this.ddInputPasses++;
                  super.m_28042391();
               }

               public void m_93956703(int var1, int var2x, float var3x) {
                  this.m_34695786();
               }
            });
         }

         if (this.ticks == 45) {
            this.ddCounting = false;
            this.ddLog
               .append(
                  String.format(
                     S.d(
                        "x9MViLb7eLeX9IbRWOV7HsWoF1A0XkWr2zUBOo7gNijEtD2E34/Q8xFOHqLOt/6oriJVjAknRGGU0AQ6rpYLWYlwxTOldtpAjmgYnf1wNymaHrzA2Xl38aMRR3QCEUL1T8i+T4t0OikNRwq7OO5haBb8Xl29ls7jOa+v0hVv7TJQ6XA56YOm2OOUYzpFmD80tohHJUjwvPChhprWRIytKOEzUn6ErXr4bC9hzCNxj+cg099Q6UwqLzrfQ50=",
                        -1740765493
                     ),
                     this.ddInputPasses,
                     this.ddFrames
                  )
               );
            var3.styleProp().set(S.d("00ETm9axe2dqXyvSa3pXSA==", 1559261951));
            var2.delete(S.d("fr8gDw6Mfu+spfkG2LnT6lo72luzhUcuflj/QcEMbPssAa99", -403322185));
            this.ddLog
               .append(S.d("7nQiBggn5itbpALvmJMl+w==", -1953989005))
               .append(var2.create(S.d("ljkleivmfNYulWxas+ArHPwYDRbb6BifnjaietTpOk7GWaZo", 2037670580)))
               .append('\n');
            this.ddLog
               .append(S.d("12zQqxHrLatRic2X", 2117494484))
               .append(var2.load(S.d("1rQS8M+lDjGYQu1grhRB/EE+pCsWVbLJSxeH/Da4BNvhpxMg", 988684314)))
               .append('\n');
            this.ddLog
               .append(S.d("oOo+jc1nuxAcViC0nd8C/WS0GYgwjScY86oUoZQuli9ribwA", 1433689597))
               .append(var3.style())
               .append(S.d("XHQPo8QPbXgwrH94MKZtsW2Nfj/L52E6", -1730565722));
            if (!ClickGui.isFavorite(S.d("eROBkOa57dJZkviPCzBtt1oPtLE=", -701453844))) {
               ClickGui.toggleFavorite(S.d("mFPHBZqrNKvo5m989ecw91Ox618=", 1169313828));
            }

            Method var4 = ClickGui.class.getDeclaredMethod(S.d("FAYauHb3Q9f4m9fDdrlJVnXUOcvyihdEtyNAGMkDTrs4tg==", -1619356042));
            var4.setAccessible(true);
            var4.invoke(null);
            this.ddGui = (DropdownGui)var1.f_70816363;
            ((Map)ddStatic(S.d("wJMdguP4Ykc=", -1202257891))).put(S.d("5FpQ7tFIqGUb5LCn", 1460584612), 330);
            ((Map)ddStatic(S.d("xMD8wW9honA=", 740859096))).put(S.d("ACt0vBOjDKcTmya1", 1927256252), 150);
            List var5 = (List)ddStatic(S.d("Nb1d9SPcocTHxA==", 2133266682));
            var5.remove(S.d("oZOf2UR7e7pB9DNc", 1695748926));
            var5.add(S.d("w2Bs/trsH4EP/B7Q", 67074938));
            Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
         }

         if (this.ticks == 65) {
            this.ddShot(var1, S.d("9q2sw5RadQLan5bcw2syQnSrrPU0iJJbt1wT0TI14wiwhnU+Ehss8EUGWRs=", -1647956383));
            this.ddLog.append(S.d("Zbro62TetlsRN8pPSfd2UQ==", 1601840077)).append(field(this.ddGui, S.d("v3G+1SCcD9WUh8rWwRg=", -2011070255))).append('\n');
            Set var13 = (Set)ddStatic(S.d("iEm4VX64HObc0U2r", -1755750795));

            for (String var8 : new String[]{
               S.d("3nW4VSxNY05WISPPvV4QY4ZFxqIMTBdyFG3+Q1fi7nnAQA==", -1008252993),
               S.d("aFns4Ie5iZGLK395Zf+PNRm4d6HmJg3Rr8LcnqGeFdo=", 709808982),
               S.d("1h75Tbg3LnWblL6OCybbYVLr2akeAppEvYY1kw==", -860902016),
               S.d("FYG8zNtL5nu3z9oHfD9LMahN/62Ju1g5JG/uBcgp", -1051674241),
               S.d("3zEd2qEnNAJZj+9ynVU++7i5YTg=", 1739593551)
            }) {
               var13.add(var8);
            }

            Setting var18 = this.ddModule(S.d("hVeo3C8j972bFqTSSCk=", 121710664)).sections.get(0).settings.get(0);
            Field var24 = var18.getClass().getDeclaredField(S.d("+S4hXUv8QZdMpx1T/6PQ3g==", -38830098));
            var24.setAccessible(true);
            var24.set(var18, true);
            Field var30 = var18.getClass().getDeclaredField(S.d("TgcWqdrLqWJYOuKB", 41264122));
            var30.setAccessible(true);
            var30.set(var18, S.d("t98v1LVB1vMqpZPf890YCOmqei49bNKD9DU4WQ==", 1876299322));
            Tab.Module var33 = this.ddModule(S.d("5nIej82n5a3rcQnbT2kphw==", 2045385809));
            int var9 = 0;

            for (Tab.Section var11 : var33.sections) {
               var11.open = var11.sub == null && var9++ < 2;
            }
         }

         if (this.ticks == 85) {
            this.ddShot(var1, S.d("diG5EYLXNLRXcMR5Tumw7mZscHapGg4aWFkR2mBmAGe1HU5nnVzdvg5e6191Tw==", -39878159));
            Object[] var14 = null;

            for (Object[] var25 : this.ddRows()) {
               if (var25[2] instanceof Setting.Mode && S.d("gWqyGo/5Iwjy4ITPs10R5A==", 1637399965).equals(((Setting)var25[2]).label)) {
                  var14 = var25;
               }
            }

            if (var14 == null) {
               for (Object[] var26 : this.ddRows()) {
                  if (var26[2] instanceof Setting.Mode && S.d("nHsWzgqL2ik=", 643141168).equals(((Setting)var26[2]).label) && var14 == null) {
                     var14 = var26;
                  }
               }
            }

            if (var14 != null) {
               Setting.Mode var21 = (Setting.Mode)var14[2];
               int var27 = (Integer)field(var14[0], S.d("vQE=", -1887057578));
               int var31 = (Integer)field(var14[0], S.d("Myo=", 259266693));
               int var34 = var27 + 6 + Math.round((var21.box[0] + var21.box[2] / 2.0F) * 0.62F);
               int var35 = var31 + Math.round((var21.box[1] + var21.box[3] / 2.0F) * 0.62F);
               Method var36 = DropdownGui.class
                  .getDeclaredMethod(S.d("XnMtR0PqVJFG7gC3GOBTKfMY8lXr3tMd", 743258451), var14[0].getClass(), int.class, int.class, int.class);
               var36.setAccessible(true);
               var36.invoke(this.ddGui, var14[0], var34, var35, 0);
               this.ddLog
                  .append(S.d("6mS+otaKmYoIAW8QDseY7Hy10NjcMlrpS76vIG/3", -943102855))
                  .append(var21.label)
                  .append(S.d("uefkUQ==", 1312213251))
                  .append(var21.options().length)
                  .append(S.d("Rp2zSocVqBjr8MZVNwhJ0YhXsEvMS8OKHBwSGRz9T4Q=", 1137166082))
                  .append(field(this.ddGui, S.d("ItsIbhIuYXEVE/8BTHD/HA==", -590990750)) != null)
                  .append('\n');
               float[] var37 = (float[])field(this.ddGui, S.d("U6Y4Mf9vzkjkNGZDlrQ=", -229219767));
               this.ddMouseAt(var1, var37[0] + 10.0F, var37[1] + var37[3] + 12.0F);
            }
         }

         if (this.ticks == 100) {
            this.ddShot(var1, S.d("dEEWyUBflfoMz5tLJ8/4e5B5dOOBIlNhIOwcrgHE9p8BKxZJCdTOKzrZN85iOmZc", -543061886));
            Field var15 = DropdownGui.class.getDeclaredField(S.d("HbuzBCMh06pRWbpszLiAyA==", 1525674385));
            var15.setAccessible(true);
            var15.set(this.ddGui, null);

            for (Object[] var28 : this.ddRows()) {
               if (var28[1] instanceof Tab.Module && S.d("1fKaz2pD3of5uX05Y1w8ig==", -565071920).equals(((Tab.Module)var28[1]).name)) {
                  this.ddMouseAt(var1, (Integer)field(var28[0], S.d("iPk=", -1421367721)) + 30, (Integer)field(var28[0], S.d("2z4=", -1962765175)) + 7);
                  this.ddLog.append(S.d("t8OkE2a/uHzGSYB8stKolX9Qmg2rnwTbRBsoKfmYEUPiVqa6pt5CMw==", -730410276));
               }
            }
         }

         if (this.ticks == 115) {
            this.ddShot(var1, S.d("51ajOoqdX/qHxzYL0mIfKrJ2Li/L/pqQTFZeWccPU7d46s3T/w11gv/Ptbs=", 1358297601));
            Map var16 = (Map)ddStatic(S.d("eFd3RakwdDaNSkan", 791505840));
            Map var23 = (Map)field(this.ddGui, S.d("9Y1Bp+lE+3NFHyYfHoorDZno", -2087771750));

            for (Entry var32 : var23.entrySet()) {
               this.ddLog
                  .append(S.d("YE4XAqJ07A1LUbpptipZReXIsYc=", 525506820))
                  .append((String)var32.getKey())
                  .append(' ')
                  .append(var32.getValue())
                  .append('\n');
               if ((Float)var32.getValue() > 0.0F) {
                  var16.put(var32.getKey(), (Float)var32.getValue() / 2.0F);
               }
            }

            Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
         }

         if (this.ticks == 125) {
            this.ddShot(var1, S.d("GTQozhMx6QoKoQxX34pdCfrAJguUCS40zRSt1+IC+NXKVA5JxWC+jfSutM/pmA==", 1574708900));
            var1.m_52715402(null);
            this.ddLog.append(S.d("1sOUzIq1YpmZxCTb7EQJ7KCMbJ4rjOdBnF5/Ew==", 1259958727)).append(var3.dropdownLayoutProp().getString()).append('\n');
            ((Map)ddStatic(S.d("bUa99Uz1K65qRPZN", 1998541958))).clear();
            ((Map)ddStatic(S.d("UAD+5DyJc7s=", -1489183273))).clear();
            ((Map)ddStatic(S.d("DhJmQTrmPKM=", 1669136080))).clear();
            ((List)ddStatic(S.d("7UCqCAbdKNuthw==", -474918447))).clear();
            var3.dropdownLayoutProp().set("");
            ClickGui.toggleFavorite(S.d("GipUA8gbCjQDXxG1kL0Q4YyIUXY=", 185995058));
            var2.delete(S.d("DMJBA8XS0I1jV+hyxeZ+FQjFNQslI9VTaEoQObmQeYD/WH04", 34401858));
            var3.styleProp().set(S.d("xqBfssDW1OdVq1e0", -667704471));
            ((Set)ddStatic(S.d("RSV4bfClRzeL4lvx", 1904235855))).clear();
            ClickGui.markDirty();
            ClickGui.persist();
            Files.write(
               new File(var1.f_25803373, S.d("rWYEXt8/hIrZBxNPGwrNsvfs/f5yzp4e", 2054309277)).toPath(),
               this.ddLog.toString().getBytes(S.d("Sdr133mA60GNHQ==", -1490381564))
            );
            var1.m_12353564();
         }
      } catch (Exception var12) {
         var12.printStackTrace();
         var1.m_12353564();
      }
   }

   private void configTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      Profiles var3 = var2.getProfiles();
      Recovered_41 var4 = var2.getOverlayManager();
      Property var5 = var2.getEntityDistanceConfig().getEnabledProp();
      C_57778754 var6 = var1.f_28396371;
      if (this.ticks == 3) {
         var1.f_58088711.f_30564865 = false;
         if (var4.isOverlayVisible()) {
            var4.toggleOverlayVisible();
         }

         var5.set(false);
         var2.getEntityDistanceConfig().sync();
         var3.delete(S.d("yYYa6XG4Peg=", 2116785096));
         this.cfgLog.append(S.d("3TFcC+NbBUuMD78AYui+Tg==", 1316463084)).append(var3.create(S.d("wJflD2KpRAM=", -63824095))).append('\n');
         var4.toggleOverlayVisible();
         var5.set(true);
         var2.getEntityDistanceConfig().sync();
         this.cfgLog
            .append(S.d("7E0iWJu4EcGpH4wX+uCYG6kb39R6FiKaMjBmWcUm+v1ag6ANAAIZN2Db", 978738340))
            .append(var4.isOverlayVisible())
            .append(S.d("BN9DWm1KjnKln4JOUQQVpU0JOJA=", -1965688166))
            .append(l.enabled)
            .append('\n');
         this.cfgLog.append(S.d("cwvyM8qkjrz6J7SR", -2145071480)).append(var3.load(S.d("3gPi8qh5zmo=", -1393530888))).append('\n');
         this.cfgLog
            .append(S.d("jJEDDlOO8jaIbk7Y/N/MDFC1K1DRLQgxy3E75ehXw516rek7Hq1TCQ==", -1788904283))
            .append(var4.isOverlayVisible())
            .append(S.d("jhC26B5cjWun5DZBOANVWxhXzEE=", 7103752))
            .append(l.enabled)
            .append(S.d("gNzlMkljqhmsKRKqIH5bjAMQ9NLxM7FuiDlMNA==", 1377056148));
         var6.m_83442988(S.d("60vHRtLOcUbjoY1JL6ugNA+S", 1579751169));
         var6.m_83442988(S.d("ESD1VQvXDEUiaJNE6PHnt4c5sSq/EBi1Sn1bAMu8WOElvX/RWlD9hdyWOIU=", -517020169));
         var6.m_83442988(S.d("/nt0TY+Q0WW2cTpeocgNN6rRbtP1i72SutisbLRw+bE=", 1472546840));
      }

      if (this.ticks == 8) {
         var6.f_29439708.f_13682807 = 0;
         var2.getRankBegger().enabledProp().set(true);
      }

      if (this.ticks == 11) {
         this.cfgLog
            .append(S.d("Rj+5+rhqoJE3Ts7p5wzkbuAb/qXG8rhzMPufVlTncqKApxeG", 1163237536))
            .append(var6.f_29439708.f_13682807)
            .append(S.d("0213/i4OXo7zr5/1jlYfpBiK", -518394940))
            .append(var6.f_29439708.m_27760697())
            .append(S.d("f8CBDPry78XKoR9oCkRb9rggbpE7TIMaHazbEL5wiu2UZCVD74s=", 1762796207));
         var2.getRankBegger().enabledProp().set(false);

         try {
            Method var7 = ClickGui.class.getDeclaredMethod(S.d("y9FoWng3uiUp7HTHwMz9pKkt32X2/a4w3zPtnn/JSQKFjg==", 237041746));
            var7.setAccessible(true);
            var7.invoke(null);
         } catch (Exception var18) {
            this.cfgLog.append(S.d("ZdBXyUXMFcS8A09Wudqv3vVfrCRPZuDkyNL7lzbkOZE=", 443476273)).append(var18).append('\n');
         }

         ModernGui.showPage(S.d("Kgai5LzN5PHdDVc9", 1593862323), S.d("oSXYq+ZUt+VaAiwzY2c=", -1968702214));
         var1.m_52715402(new ModernGui());
         Mouse.setCursorPosition(var1.f_31800787 - 4, var1.f_74192110 - 4);
      }

      if (this.ticks == 35) {
         File var20 = new File(
            new File(var1.f_25803373, S.d("ajtb4ppUyK8s5GxvCKEQECHtwoc6Hg==", -337905754)), S.d("xA3520ilUE9kf5omU4DsFc0aL14bQ8hcPmABMy5M", -1552790825)
         );
         var20.delete();
         C_51413985.m_82944719(
            var1.f_25803373, S.d("saQOLDPvFLAdSl7DH4S8FaI6moCeSS2dTW/zrl4y", -725176910), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );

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

            this.cfgLog.append(S.d("CAcm9GDM1skYeyyBD+BTlPjML/bkMiHQwarqF0Uw", -1803804337)).append(var9).append(',').append(var10).append('\n');
            if (var9 >= 0) {
               Mouse.setCursorPosition(var9, var1.f_74192110 - 1 - var10);
            }
         } catch (Exception var19) {
            this.cfgLog.append(S.d("QmHHOGeGht+eam8KEpldB1FEyC+05nnWRDk=", 1079885197)).append(var19).append('\n');
         }
      }

      if (this.ticks == 60) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("kCK29nloz/3ZpTyuwXGAekN8JM4t9+zg7GBJfH4S", -1985371521), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         this.cfgLog.append(S.d("Yma9ER/moMA4aiyH", 1497691865)).append(Setting.hoverHint).append('\n');
      }

      if (this.ticks == 62) {
         var1.m_52715402(null);
         this.cfgLog.append(S.d("EONMXaUcOLc1h9Xulm8lHA==", 1551773667)).append(var3.delete(S.d("Ct316uUKps8=", -1687593619))).append('\n');

         try {
            Files.write(
               new File(var1.f_25803373, S.d("frw/UHXfpMZZ1m7AJfw=", -962902267)).toPath(), this.cfgLog.toString().getBytes(S.d("20iv81rH5nnrtw==", -78265480))
            );
         } catch (IOException var17) {
            var17.printStackTrace();
         }

         var1.m_12353564();
      }
   }

   private void autoToolTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.clutchX;
      int var4 = this.clutchZ;
      int var5 = this.nukerY;
      Mod var6 = null;

      for (Mod var8 : Mods.all()) {
         if (S.d("dkh3ntUDwsT6xY5SzW0GCUpi", 1498673506).equals(var8.name)) {
            var6 = var8;
         }
      }

      Property var11 = null;

      for (Mod.Option var9 : var6.options()) {
         if (S.d("nnER4EpTrg9FWacZNdPfHQ==", 510111553).equals(var9.prop.getName())) {
            var11 = var9.prop;
         }
      }

      if (this.ticks == 20) {
         var1.f_58088711.f_30564865 = false;
         var3 = this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         var4 = this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var5 = this.nukerY = 60;
         var2.m_83442988(S.d("eStlFHO7A56nCyeCS4e9ly1sMYTAlw==", -1873762547));
         var2.m_83442988(S.d("9VzRfC44R6tTBxoF7exYphH0", -1940461221));
         var2.m_83442988(S.d("76QDAB42Tun4vqLgU3+UGFQM/KDe5Rjkcnwj7xcjG3BlMv1hoMRWOIpZnqI=", -1924291877));
         var2.m_83442988(S.d("9MnPl9K5V2p1y0xJqX0YiDPJgcRK0gj7AZnqmby3/vkn2cgleYtA749Yg0rCUq+V", -1617371527));
         var2.m_83442988(S.d("T6MsIQ31qZrlqScr/9lbhl+h1exrLFV/FR4Z1vPl", 1308686355));
         var2.m_83442988(
            String.format(
               S.d("M5XGOw2tIOqXn1qH6tBHhQy3SZvXoI0cNwFWTV1xeKn5/2H3l5S9y4hNoqlLdXHP662MgAgG", -460187570),
               var3 - 2,
               var5,
               var4 - 2,
               var3 + 4,
               var5 + 3,
               var4 + 2
            )
         );
         var2.m_83442988(
            String.format(
               S.d("hBqUGlm8WzYAxokkDr4Aj5mB4VXZh9gW6VlIMv8vibvzXx8QJzOfm09n8JJyCzJeW/TBUqP/v8t7ag==", 1119784187),
               var3 - 2,
               var5 - 1,
               var4 - 2,
               var3 + 4,
               var5 - 1,
               var4 + 2
            )
         );
         var2.m_83442988(String.format(S.d("REtEm2MGETv6dow27lcmAUCOKWYrdSDue0kF68aIGYXBBy+iOzg4QgCfB/KR+V7lAM4WQ5ma", -275414242), var3 + 2, var5 + 1, var4));
         var2.m_83442988(String.format(S.d("59Ie1/edn1pQxzbQ7UgS9zgxTMfZkunSgl3HHC2lMy2zQQ8Dd7ifyI3MnfUSjoocLrU=", -1848687937), var3, var5, var4));
      }

      if (this.ticks == 30) {
         var6.enabledProp().set(true);
         var11.set(true);
         var2.f_29439708.f_13682807 = 0;
      }

      if (this.ticks >= 32 && this.ticks < 60) {
         var1.f_92501186 = true;
         C_23708450.m_57566831(var1.f_58088711.f_16700522.m_31350030(), true);
      }

      if (this.ticks == 42) {
         this.toolLog
            .append(S.d("S9CmzU6qirQnS6QYhK9k5v/UaPrNL0o5FuFy+eCqJ681DJxkC+9PUygGz7p+Ew==", 766218723))
            .append(var2.f_29439708.f_13682807)
            .append(S.d("wL/+p3bj03f179yBG0OKm7+kln3WhOR6X71hiqyjrg8=", -1762960771));
         var2.m_83442988(String.format(S.d("eQ1zTVWjjcokbA5jcpElzzEXWelkW9m1QHx0eT0xFDuexxryunDOWl44mlCARQ==", 1835379001), var3 + 2, var5 + 1, var4));
      }

      if (this.ticks == 47) {
         this.toolLog
            .append(S.d("n7U/P/KuV821Gs1AnPMzUxr593MJ5wweul9w0OY7f0HumZ900VSCiiGHhlDGpw==", 1600938109))
            .append(var2.f_29439708.f_13682807)
            .append(S.d("EF+IkjjLP9A8C+NuBhn9tVr/Hbogl1ebDH+j5Q==", -1679943310));
         var11.set(false);
      }

      if (this.ticks == 50) {
         this.toolLog
            .append(S.d("2EIv7QibwVbUiQhty2GQJc61hQ4nnnRrr9/h2txYK1BgKX64nZlxm/iUud/721q1Ls/0Oyq0", -303898143))
            .append(var2.f_29439708.f_13682807)
            .append(S.d("45TWZKEtGxCQXGIYwh1pheBZO+sU3zYGhM2XJDt24RE=", 687237749));
         C_23708450.m_57566831(var1.f_58088711.f_16700522.m_31350030(), false);
         var6.enabledProp().set(false);

         try {
            Files.write(
               new File(var1.f_25803373, S.d("ySW15s83Nr+QRBOJ/8lhpgbgkuFc0Qm+", 1533197901)).toPath(),
               this.toolLog.toString().getBytes(S.d("BEK17WRT0m4XXA==", 364339296))
            );
         } catch (IOException var10) {
            var10.printStackTrace();
         }

         var1.m_12353564();
      }
   }

   private void bedBreakTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = C_45510667.m_80489169(var2.f_78826675) + 2;
      int var4 = C_45510667.m_80489169(var2.f_31030949);
      int var5 = C_45510667.m_80489169(var2.f_97691941);
      if (this.ticks == 30) {
         var1.f_58088711.f_30564865 = false;
         var2.m_83442988(S.d("HSAZAR8hOukTNmcSiTZZAGlrflqs4g==", 1840076379));
         var2.m_83442988(String.format(S.d("ahzt7p71AAi/iPmgndR0PMtz37akz5uszrhOYZncmuFO4F55oCaVMsxgNouBDAOp", 1964834307), var3, var4, var5));
         var2.m_83442988(String.format(S.d("ojW3ZzfKhCL+UXSPDj+ECr9iSLw/Qk7VPhC9bfp003+iFfKRux74oUIonlQxJEch", 349894871), var3, var4, var5 + 1));
         InboundPackets.watch(new InboundPackets.Watcher() {
            @Override
            public void seen(C_03562565<?> var1) {
               SPacket var2x = Packets.received(var1);
               if (var2x instanceof S23) {
                  ShotTour.this.bedLog.append(S.d("lPMRa1DJd30=", -891002595)).append(((S23)var2x).block).append('\n');
               } else if (var2x instanceof S22) {
                  ShotTour.this.bedLog.append(S.d("f8X2eT+jNcg=", 1810602223)).append(((S22)var2x).blocks).append('\n');
               }
            }
         });
      }

      if (this.ticks == 50) {
         this.bedLog
            .append(S.d("tiZBXNjYEzVxEOXIs97WOw==", 2071491236))
            .append(new Block(var3, var4, var5))
            .append(S.d("H1Ko5fMt", -2054614002))
            .append(new Block(var3, var4, var5 + 1))
            .append('\n');
         var1.f_17639899.m_60676490(new C_32594356(var3, var4, var5), C_28786548.f_59813843);
         this.bedLog.append(S.d("EtPn7XN60cvM7Az2xzYYW8UjAdyKqodLvocpUGL0av1fnJz4Zw/YsA==", 1944085181)).append(new Block(var3, var4, var5)).append('\n');
      }

      if (this.ticks == 70) {
         try {
            Files.write(
               new File(var1.f_25803373, S.d("oS731Zrmk8vMuYBZoHC43MQaFftkrLhU", 17147329)).toPath(),
               this.bedLog.toString().getBytes(S.d("nJuqW3Oo5kiOag==", 795993991))
            );
         } catch (IOException var7) {
            var7.printStackTrace();
         }

         var1.m_12353564();
      }
   }

   private void timerTick(Minecraft var1) {
      if (this.ticks == 30) {
         var1.f_58088711.f_30564865 = false;
         var1.f_28396371.m_83442988(S.d("izw/58gD0MJC/jP98AoecusSdgVSeA==", -1112835207));
      }

      if (this.ticks == 40) {
         for (Mod var3 : Mods.all()) {
            if (S.d("Ltr4NkA6X4FVLQ==", -1213134963).equals(var3.name)) {
               setOpt(S.d("INKE3+oA8q3pBA==", 357031493), S.d("RgixmRUmXvICoA==", -672408918), S.d("pVpj5v+/", -1200648143));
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
         Minecraft var2 = Minecraft.m_20213497();
         String var3 = var2.f_70816363 == null ? S.d("I2o6XQv37cs=", 214439440) : var2.f_70816363.getClass().getSimpleName();
         this.timerLog
            .append(S.d("baVXrPHE8Jumfw==", 688742141))
            .append(this.timerStep)
            .append(S.d("kilfMBQfQ1CX345QJGHkRA==", -39456435))
            .append(this.ticks)
            .append(S.d("oB0eKiKdkWmiYr0UWfDZ3swKsddJvh0W", -2042409264))
            .append(this.timerFrozenTicks)
            .append(S.d("oGxKwBcS0T5mPM0quHpDw8Lh", 1163805557))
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
               this.timerLog.append(S.d("+EW1m8q37s0zpOu3", 1929138433)).append(var2.f_28235293.m_20387035().m_89936002()).append('\n');

               try {
                  Files.write(
                     new File(var2.f_25803373, S.d("t7092aOO6ECc7YKxuG6zyxlO", -1745096755)).toPath(),
                     this.timerLog.toString().getBytes(S.d("FJnFJ7A7gQ8YGw==", 2101341741))
                  );
               } catch (IOException var6) {
                  var6.printStackTrace();
               }

               this.timerStep = -1;

               for (Mod var5 : Mods.all()) {
                  if (S.d("3tM4LT+268pqZA==", 67390379).equals(var5.name)) {
                     var5.enabledProp().set(false);
                     setOpt(S.d("O/0XOmwYvUx1nQ==", -327937997), S.d("TkYcBWmbTpfu4g==", -41966738), S.d("2enk2PWp", 1802010572));
                  }
               }

               var2.m_12353564();
               return;
         }

         this.timerStep++;
         this.timerStepAt = System.currentTimeMillis() + 600L;
      }
   }

   private static void typeKey(int var0, char var1) {
      try {
         Field var2 = Keyboard.class.getDeclaredField(S.d("8N0WeRl+K9lyZGcHCIutz2EQSqM=", -412779845));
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

   private void judge(Minecraft var1, C_57778754 var2) {
      HashMap var3 = new HashMap();
      int var4 = C_45510667.m_80489169(var2.f_78826675);
      int var5 = C_45510667.m_80489169(var2.f_31030949);
      int var6 = C_45510667.m_80489169(var2.f_97691941);

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -5; var8 <= 2; var8++) {
            for (int var9 = -6; var9 <= 6; var9++) {
               C_32594356 var10 = new C_32594356(var4 + var7, var5 + var8, var6 + var9);
               boolean var11 = var1.f_26407825.m_77852500(var10).m_41958956() == C_53524147.f_06064716;
               var3.put(var10, var11);
               Boolean var12 = this.judgeSeen.get(var10);
               if (!var11 && var12 != null && var12) {
                  this.bridgeLog
                     .append(
                        String.format(S.d("vOcx5+YW1iC/kkya5ssZlta1oSR1OJ0fstQ7zUAaiVj1JnFRe+i6L0MtNRABCaUPaygcgEDazbL1VA==", 453083864), this.ticks, var10)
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
                              S.d("HezwkrgNQJpTYXGgHpA2U960ylLSFbpP0rvShQU0hqN3YcwJbrSURxHzFSBRZ1fvKMwZ9BlRW+//W4fOXaxVAvAFAOGuquM56iU=", 1168188507),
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
                              S.d("D/rsEhkIBX5SYhj88uBLZUPRrATDZMGvGkqaNSs4C6fB6r9CNp8yphWAIOlnUGtuBha77953dHBlfjTSEvheZYRrnkKU027V", -1437752424),
                              this.ticks,
                              var10,
                              this.judgeSpot
                           )
                        );
                  }

                  C_24654288 var21 = this.judgeEye == null
                     ? null
                     : look(var1, this.judgeEye, RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch());
                  if (var21 == null || var21.f_92820457 != C_25850426.f_13890456 || !var10.equals(var21.m_76126067())) {
                     this.judgeNextBad++;
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("95Xn/CktkzdKvBlWVUZuaBdPNds8dPOASl9RWabVXE/32J1Pww7qineBlZ1dM+dYVz8NwSs+EgrKpTiq9Uc=", -1134630799), this.ticks, var10
                           )
                        );
                  }
               }
            }
         }
      }

      this.judgeSeen = var3;
      int var15 = u.sameLookAgain();
      if (var15 != this.judgeSame) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("51DkSDbKOAGL8epbPJW0svaK8TUTSVncgn3MXF7xsES5BaQwsqGAqzt7rSvimBEAMBpA0H/ZBC3rLLdZtvg=", 1997067883), this.ticks, var15 - this.judgeSame
               )
            );
         this.judgeSame = var15;
      }

      RotationManager var16 = RotationManager.get();
      float var17 = var16.getSentYaw();
      float var18 = var16.getSentPitch();
      C_94584382 var19 = var2.m_53162711(1.0F);
      this.judgeEye = var19;
      C_24654288 var20 = look(var1, var19, var17, var18);
      this.judgeHit = var20;
      this.judgeSpot = var20 != null && var20.f_92820457 == C_25850426.f_13890456 ? var20.m_76126067().m_39481470(var20.f_72698539) : null;
   }

   private static C_24654288 look(Minecraft var0, C_94584382 var1, float var2, float var3) {
      float var4 = C_45510667.m_64246150(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = C_45510667.m_61414107(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -C_45510667.m_64246150(-var3 * (float) (Math.PI / 180.0));
      float var7 = C_45510667.m_61414107(-var3 * (float) (Math.PI / 180.0));
      return var0.f_26407825.m_82559274(var1, var1.m_88858529(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5));
   }

   private static double edgeMargin(C_24654288 var0) {
      if (var0 != null && var0.m_76126067() != null) {
         double var1 = var0.f_94083482.f_96140729 - var0.m_76126067().m_32364273();
         double var3 = var0.f_94083482.f_95060918 - var0.m_76126067().m_62825721();
         double var5 = var0.f_94083482.f_88390642 - var0.m_76126067().m_23514936();
         double var7;
         double var9;
         switch (var0.f_72698539.m_25426570()) {
            case f_01109032:
               var7 = var3;
               var9 = var5;
               break;
            case f_23042298:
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
                  "HkGg/xy1Q4CbGO3JQfyIWnr1KTTnk0NLYM8muOx6z9bfp0j73JXmUc05UoWDyeReq/jRcMQYSz7v+djkdAyW9dCJHnoMwFlyTGMfphEqm7uIDPfIdE1wlkB2D6+8m/AexZbemWuZ",
                  1779086314
               ),
               var1,
               this.judgeOk,
               this.judgeBad,
               this.judgeNextBad,
               this.judgeMargin
            )
         );
      int var2 = u.placements();
      int var3 = u.turnedAfterPlacement();
      int var4 = u.serverMisses();
      int var5 = u.sameLookAgain();
      int var6 = u.restored();
      this.bridgeLog
         .append(
            String.format(
               S.d(
                  "+4Y8Zc+tqpxvjPJzL7+Q6+rSaIaTLBhBbOqJdymjAVV1vc5uV2B91hXScnrXTOMxWlziQxRKZuntZ7PzrD4G6xc3AZ2BiHFFQuOz+qgn8Lq9bjSWgbLnWwSxarCwEEbCGnMnlaNiPUr4eeS8dA9hLBEkdLWIk9QH4MPiW1+bO0RPCQ4+lLVIp98v5jWJdKLD0fuJjv8Jkh+QvJ/rqVYe64UXCgz9qUYLc7ubiy4OXzk8k0f/1TQ=",
                  -1148435761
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

   private static int wool(C_57778754 var0) {
      int var1 = 0;

      for (C_88708284 var5 : var0.f_29439708.f_35249023) {
         if (var5 != null && var5.m_23235460() instanceof C_71827890) {
            var1 += var5.f_60602012;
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

   private void bridgingTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      C_76792751 var4 = var1.f_58088711;
      var4.f_30564865 = false;
      var1.f_92501186 = true;
      boolean var5 = var3 > 40 && var3 < 110 || var3 > 140 && var3 < 190 || var3 > 345 && var3 < 405;
      boolean var6 = var3 > 250 && var3 < 330 || var3 > 415 && var3 < 475;
      if (var5 || var6 || var3 > 210 && var3 < 230) {
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), var5);
         C_23708450.m_57566831(var4.f_15607202.m_31350030(), var6);
         C_23708450.m_57566831(var4.f_50204069.m_31350030(), var3 > 250 && var3 < 330);
         C_23708450.m_57566831(var4.f_49149367.m_31350030(), var3 > 210 && var3 < 230);
      }

      int var7 = this.clutchX;
      int var8 = this.clutchZ;
      int var9 = this.nukerY;
      if (var3 == 20) {
         var7 = this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         var8 = this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var9 = this.nukerY = 70;
         var2.m_83442988(S.d("enlkD9cZXF7D4exH9xmJAovAbMvdtQ==", -321107390));
         var2.m_83442988(S.d("oOxkyJML7JLTGK1ZIlIgRqlq", 982365613));
         var2.m_83442988(S.d("lCUffd/Y3bILEwBPsoW0lGnrFhNlaPLDgEhy43G0bXynpjdVYuQ=", 1692777251));
         var2.m_83442988(S.d("e87c7wIo0r90B1onp6/LZyTHW5WI99aLMniYzueJpqYIJ/wkdLw=", 1116243517));
         var2.m_83442988(
            String.format(
               S.d("L+rBgR7a7ZPoEXps3HQzs9W7LF4dkUNUclais3oicD4d2d4ZjRYj4juWEQe88dIXyY7x/wNa", -577405079),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 + 3,
               var9 + 4,
               var8 + 3
            )
         );
         var2.m_83442988(
            String.format(
               S.d("862EPK7bmVP7WjC0av1WGdV3YDZVz0MKObnEi27mjBErLzK6tiE9GE707N1hlBmUO9isq9hz4NTVHA==", 19456),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.m_83442988(String.format(S.d("ujWHTmgkFfNR8PsprSGXEkRnxCKBqS2pCnFGanYJXiqq0Zi8RaeNIMYOkjMCuHMFaXsYiQ==", -393040510), var7, var9, var8));
      }

      if (var3 == 40) {
         this.woolBefore = wool(var2);
         setOpt(S.d("iP7ErUhNh3GHl5G9ozllTQ==", 2015722412), S.d("RYe1Nflm8As=", 1356217170), S.d("yRqC8RfHZSPz61jssHUDtIlm", 8825333));
         setOpt(S.d("pu5jNfDVvFjwkiTiqi0f7Q==", -441068548), S.d("ofYgQhibnv0fp22i", 1548557978), false);
         setOpt(S.d("2OvuurXx+4H3i2C1UJwkdw==", -752127428), S.d("+CUHCkmwTBKiTg==", -2002821341), false);
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         setMod(S.d("VOcz589tUTt6zxRx1bUMNA==", -233356225), true);
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), true);
      }

      if (var3 >= 40 && var3 <= 110 || var3 >= 250 && var3 <= 330 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) {
         this.judge(var1, var2);
      }

      if ((var3 >= 40 && var3 <= 110 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) && var2.f_76585361) {
         this.safeStops++;
         this.bridgeLog
            .append(
               String.format(
                  S.d("7l0NxDpu5gi6onMeP/sY3YiMyNY7hqloMoUTr0TPvErwIctm8f4DFNeUedFxppxVVsJx7t8jH5phKQhsY1JP1kMRa9J6AA==", -1507608532),
                  var3,
                  var2.f_78826675,
                  var2.f_97691941
               )
            );
      }

      if (var3 == 110 || var3 == 405 || var3 == 475) {
         this.bridgeLog.append(String.format(S.d("LJWfwnaIRcfo5G8+QEJLAxBpdYk3cBN6N9cWO6/WAQ/yXkJiVGU=", 912813081), this.safeStops));
         this.safeStops = 0;
      }

      if (var3 == 110 || var3 == 330 || var3 == 405 || var3 == 475) {
         this.judgeReport(
            var3 == 110
               ? S.d("lh5zYgaOrgfvWK1IMFnxSS8z", 175332666)
               : (
                  var3 == 330
                     ? S.d("zsod0pDwqRViyg==", 1442089022)
                     : (var3 == 405 ? S.d("8QzXYuxSU69gbtiKxwa+kVbqe0+JzQ==", -1308833181) : S.d("x8yhH1ybKtYNBVb3VvwwEBZ+JTe60e6HCOyVTw==", -634412616))
               )
         );
      }

      if (var3 > 40 && var3 <= 110) {
         RotationManager var10 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "E/GsQmCHSolGklMVDnUv+yvL4g+r0XsX8Wxnd2ZQ1kAjPScItKhRGEYBmnOSFNvl6Wl0swFm/5s7sDS8eXmlMwNed21A8Fj0OwmKHzVqkQu/FDPLspiAeWaROWL2XQBR6pRTSwFjlLA=",
                     200964183
                  ),
                  var3,
                  var2.f_78826675,
                  var2.f_31030949,
                  var10.getSentYaw(),
                  var10.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 110) {
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("Cxa5m2D2HkwKqLm4PYYtXBRLcX6aMAUss6x1arnsCS5EQQ3MdhJHCjZ2T0savagZhRfD4JJoJ/M=", 1648802284),
                  this.woolBefore - wool(var2),
                  var2.f_31030949 < var9 - 0.5
               )
            );
         C_51413985.m_82944719(
            var1.f_25803373, S.d("cf2BgzJjzugaaQthVhCDejaX+XgouAHRtcLIDobx/VIPl1+P", -891880819), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
         setMod(S.d("Vsk5XKnO+9wpjl/77nTbtg==", 88721445), false);
      }

      if (var3 == 130) {
         var2.m_83442988(
            String.format(
               S.d("H+gW5X8wkT+5184Temkcs3T47HlF7fPn11xRm1NdeR4DDXBfE2gxxvOFN8SnhAnCMs85sMrs", -1653139303),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 - 2,
               var9 + 4,
               var8 + 3
            )
         );
         var2.m_83442988(String.format(S.d("s70Ia0sCIClPy3tDcZ+g8GTpcyWo33i8Ku/fngs2ywhrpr1ARkpAu5A+t/Bbkp6zJEO2YA==", 292034375), var7, var9, var8));
      }

      if (var3 == 140) {
         setMod(S.d("6DCapOUkM/MKTm6YfcUq7tsQYvQx5beH16Q=", 1065856765), true);
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), true);
      }

      if (var3 > 140 && var3 <= 190) {
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "eBI6oUpL5cQv97bpHJOaHQ4THmUQrEvZhxGi7IKQmCS7YnwJ8BmCJ9Kb71nfP4rG2d+yjuSp70K0D2q6FPfsT0twJ2J1rEojzg++aGRe5dGgdgWAs3Kga4tM1JQDUe7X8MDqNaHs",
                     -1831358897
                  ),
                  var3,
                  var2.f_78826675,
                  var2.f_31030949,
                  var4.f_89071996.m_70603120(),
                  var2.m_40164672()
               )
            );
      }

      if (var3 == 190) {
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("Fptlk7/K6LIzbEfchu2HgY6UeaiWINu0jMyTjHGMBCHHF1sVsEZdZodQIIMM9u3dDQWbZG8qHdb3ZGsj5VoyWw==", 1879240947),
                  var2.f_31030949 < var9 - 0.5,
                  var7 - 1,
                  var2.f_78826675
               )
            );
         setMod(S.d("J9VoFXbdaPIhIxgHazFZ8RBHw8MQpU1biE8=", 1890603671), false);
      }

      if (var3 == 200) {
         var2.m_83442988(
            String.format(
               S.d("mzBz86H/PS9EGBJxmwopiojDWEMbFFw3UUfwBQ2T77MTunixnVFO5NXr9bkQ2zItTryYa4a7", -1055501315),
               var7 - 5,
               var9,
               var8 - 5,
               var7 + 5,
               var9 + 4,
               var8 + 5
            )
         );
         var2.m_83442988(
            String.format(
               S.d("CfwspoCV+9Gq+kQKi26mJkHyeucV0sbzLJCTNMvlLE38vqJVhSXZWqlIEkfR+ltZb/2dXVPlKNGIww==", 1209127147),
               var7 - 5,
               var9 - 1,
               var8 - 5,
               var7 + 5,
               var9 - 1,
               var8 + 5
            )
         );
         var2.m_83442988(String.format(S.d("VEBI6KqOBNYsYaUU4KZnAaL85F1rqgtLiGq0jAvlxdCKKLgtefqRE6h6Adb9TKgxVxdFcw==", -2060464317), var7, var9, var8));
         setMod(S.d("eManEAG2mXYG0QnSBWGc046ZMu0=", 223290103), true);

         for (Mod var11 : Mods.all()) {
            for (Mod.Option var13 : var11.options()) {
               if (S.d("h+WbuV2x61v/GLwoBJW9NayL37w=", -883786749).equals(var11.name) && S.d("krz1NfS+/MAPHg==", 85117080).equals(var13.prop.getName())) {
                  var13.prop.set(1);
               }

               if (S.d("V5DQCaNF/rvJ3BPflhSt/MPQrbQ=", -1789077085).equals(var11.name)
                  && S.d("0A6frc7XmEmdM2jzRdV0gjX9pNv58vr+SNuqoQ==", 2099304724).equals(var13.prop.getName())) {
                  var13.prop.set(true);
               }
            }
         }
      }

      if (var3 == 210) {
         this.woolBefore = wool(var2);
         C_23708450.m_57566831(var4.f_49149367.m_31350030(), true);
      }

      if (var3 >= 210 && var3 < 230) {
         var2.f_80130373 += 15.0F;
      }

      if (var3 > 210 && var3 <= 230) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("CKFd5cKcyWMeB3VlPXdCXWqSzGyATE2Lf+XdrxU6ikmVN2dSiX6Axf2Wo/g3xHO4nweAAELSLmrESAcfrDCqNTSM", 28266275),
                  var3,
                  GameAccess.rightClickDelay(var1),
                  wool(var2)
               )
            );
      }

      if (var3 == 230) {
         C_23708450.m_57566831(var4.f_49149367.m_31350030(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("InMzqxW6j/5nx0KbgtDtVcy6iuETYMBPuPMcgnMZJtAhbtHHIfEVbRYt/in36hywDNgnN7Gbj76Q9GKNHfQnOL5U", -883427772), this.woolBefore - wool(var2)
               )
            );
         setMod(S.d("OA1YXttZDTcsC1cX06JiNcvPumg=", 328322303), false);
      }

      if (var3 == 240) {
         var2.m_83442988(
            String.format(
               S.d("+V98YuGRvt802pz29WD9PgqLqiPsURjzO0EZ9qe5t6Gg0SqXrK0GQpjLoQK2+h/nIjmAG896", 95484980),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 5,
               var9 + 4,
               var8 + 3
            )
         );
         var2.m_83442988(
            String.format(
               S.d("O3mhnZbwYBmiwvilHNov4vS4VTOvuWbJTKIJ5V10tg/36l6V6OyRtgOTBQ6YWOmlUcoziCsA2mUXxQ==", -601752123),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.m_83442988(String.format(S.d("kpKOeUqTIj4I/TDzdMHIJReWwFFmb4w+mY5qx8NqVbf1kmF2Gsy4EdrYflja2IVxk/A=", 158732749), var7, var9, var8));
      }

      if (var3 == 250) {
         this.woolBefore = wool(var2);
         setOpt(S.d("JzTNj2FRqmO06Y4pug26Lg==", 1488392424), S.d("sguzLrKPJZw=", -2074397830), S.d("37YAhqndi4C73eTPMLY=", 292039319));
         setOpt(S.d("f3iZDRjdi8mEo/rHSOFhNA==", 1664450283), S.d("RbA+E0aA+nRdWF4A", 1176155302), true);
         setOpt(S.d("o1AhgyL+BQoH8P1XTGXzOw==", -1027932313), S.d("h89PQnaXwf5MOhceydZJd9K07h2yx/t4nuTzQa2zO+hpRHasjtYxyRsO", 1760985028), false);
         setOpt(S.d("mm9kWjoBCGOCcHv84SMO0w==", 304385100), S.d("xT4mxv/TRdWJTQeQ", 899656083), true);
         setMod(S.d("mhmDec/+p1XyDC3GhQrGbQ==", -962656348), true);
         C_23708450.m_57566831(var4.f_15607202.m_31350030(), true);
         C_23708450.m_57566831(var4.f_50204069.m_31350030(), true);
      }

      if (var3 > 250 && var3 <= 330) {
         RotationManager var16 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "RGjr0J8Tu/GFjvpHKMc2f4JKCdSVKeScbSz+LzpLYbrAtPvUwvENhHEgZJe6nMTfqJdEyK7UuXo5dyxZ1p5PUfJGutW7hJLzni/THq4iyglwe+87HrMPGFf+wuNFUCOJhsxrj9UVmt46uYDIqP1wp3LhfNg6NMuHFKXvItfjdylYWzxm",
                     102687589
                  ),
                  var3,
                  var2.f_78826675,
                  var2.f_31030949,
                  var2.f_97691941,
                  var2.f_47825615,
                  var16.getSentYaw(),
                  var16.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 330) {
         C_23708450.m_57566831(var4.f_15607202.m_31350030(), false);
         C_23708450.m_57566831(var4.f_50204069.m_31350030(), false);
         int var17 = 0;
         int var19 = 0;
         int var20 = C_45510667.m_80489169(var2.f_97691941);

         for (int var21 = 2; var21 <= 40; var21++) {
            if (!var1.f_26407825.m_64558657(new C_32594356(var7 - var21, var9 - 1, var20))) {
               var17++;
            }

            if (!var1.f_26407825.m_64558657(new C_32594356(var7 - var21, var9, var20))) {
               var19++;
            }
         }

         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "VfkyOduC1+MiW8u77b6upQ4yU06nringwztnCfDrlyl1kmizhrOKEnAnRUd6a94RbdooUsrwhnVIQnpsVtvXbBUmGWjsCmgcJF7WydX7ikArudb1aEHRhJaCN9JbRtEUSNCqKERQqjQ=",
                     720109824
                  ),
                  this.woolBefore - wool(var2),
                  var17,
                  var19,
                  var2.f_31030949 < var9 - 0.5,
                  var2.f_78826675
               )
            );
         setMod(S.d("mTJTywyF8JBO3bNORuk1/A==", -2047488346), false);
         setOpt(S.d("GSIEI/GvltTSqlspd6uVew==", -457375490), S.d("4xV2mYMVD3hNFBEO", -2097086664), false);
         setOpt(S.d("JX25prK6wdkVmFvket98KA==", 1637129239), S.d("5cVMPN9Wqq7Wpp2Q", -2146524850), false);
      }

      if (var3 == 340 || var3 == 410) {
         var2.m_83442988(
            String.format(
               S.d("q92dlty+O5RE0kHF6H86ik1HeCEI0Tobn7FS3brEMDgtZew8NK8ZUPrTE2a8H6qLKeA9/XSW", 632254384),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.m_83442988(
            String.format(
               S.d("42Z9cYbrNYcspnEEAYmoo/bDCCg/NZyNiwK8pSFm8QGijUJ82zjUSFht4POtaie6mceJd7cTuwAZWQ==", -70316145),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.m_83442988(String.format(S.d("RCPy/QvXNQ8bcl9aQ+OYWyWPvR4aNERvpW0suGpPgBqwY5IBqY+SOg8jev5rWOZQd+Q=", 145910408), var7, var9, var8));
      }

      if (var3 == 345 || var3 == 415) {
         this.woolBefore = wool(var2);
         setMod(S.d("K/HAsVxcnlHFk81VECWzHQ==", -773085312), true);
         C_23708450.m_57566831((var3 == 345 ? var4.f_46759128 : var4.f_15607202).m_31350030(), true);
      }

      if (var3 > 345 && var3 <= 405 || var3 > 415 && var3 <= 475) {
         RotationManager var18 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "rZMmgkFuitUR1uvB/qnCgi8HUSI5fFuQxdVwEitiGIdwK6Oq6w/TLNecQsFVVGf2xat/fhx0dZo2/M6bujt3J86FL474PlL6xfZ1Q93uKOBWg8lVMnpRgzyrts+OScerUVvrVtGyfUt8tlMKzvU8ZI6EWNzuO/6CKYek1fLe/PH5QrgACAxM+QJ36vEon6LAPb7bzOsq",
                     630639080
                  ),
                  var3 < 410 ? S.d("20NabhAldLI=", 1427910026) : S.d("OsXmtjCu", -682289324),
                  var3,
                  var2.f_78826675,
                  var2.f_97691941,
                  var2.f_31030949,
                  var18.getSentYaw(),
                  var18.getSentPitch(),
                  var2.f_92990329.f_81168741,
                  var2.f_92990329.f_54482307,
                  wool(var2)
               )
            );
      }

      if (var3 == 405 || var3 == 475) {
         C_23708450.m_57566831(var4.f_46759128.m_31350030(), false);
         C_23708450.m_57566831(var4.f_15607202.m_31350030(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("v6UXaUU8xaYKnV+nsb34K8CQo2FsGaj4nKEdjIjhZnpOmyBMVSrDom36/q2eHMJdmfDMyeFv6cZFmFjR", -685709549),
                  var3 == 405 ? S.d("rTonb/gWh0g=", 72072836) : S.d("3sPHQMPBGsgaaVaOZgg=", -511145848),
                  this.woolBefore - wool(var2),
                  var2.f_31030949 < var9 - 0.5
               )
            );
         setMod(S.d("oFjWas0FlkoUt2Z6O8rOBQ==", -1108698646), false);
      }

      if (var3 == 480) {
         setOpt(S.d("L7CCu33o4NxItsUi5ChNfQ==", 1647771211), S.d("ErHYB6gs3YQ=", 1185457180), S.d("O3cT1YHVDMGhyHy+/vc1HSdl", 393429722));

         try {
            Files.write(
               new File(var1.f_25803373, S.d("Dm5CePnPPgeER2XlZ9CWTZxnw5ezsJbN", -1657542963)).toPath(),
               this.bridgeLog.toString().getBytes(S.d("6FRQVsgTOoMSGg==", -2000834126))
            );
         } catch (IOException var14) {
         }

         var1.m_12353564();
      }
   }

   private void placersWire(String var1, int var2) {
      int[] var3 = new int[]{u.placements(), u.sameLookAgain(), u.restored(), u.serverMisses(), u.turnedAfterPlacement()};
      this.placersLog
         .append(
            String.format(
               S.d(
                  "geO7kF8BYGTpep+0LKePR82bUUYqSfpk3qencaxmDivPYqtfhkoAQyd/1AZzXkPJ++qO2Vqzqf/CSw5UNbTdvyACWnWLsUaXx6cYRw0i13cVow+UM1RT67LGsMpN6dD7u9NGDyCsd0BMNPbU5ujt+smg1sboq0i/a8zOOgyiFDG0MBVM8zWMbJbl+xD5p+gq/BpAIEaX/cwwB7yhl/5dqPIm0PgfvMYVKE3JWTjN/MtiKyCBGzEsb6y6qnJTf8L78D/gqJtRiLUCPA==",
                  -45329340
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

   private static int built(Minecraft var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = 0;

      for (int var8 = var1; var8 <= var4; var8++) {
         for (int var9 = var2; var9 <= var5; var9++) {
            for (int var10 = var3; var10 <= var6; var10++) {
               C_81592558 var11 = var0.f_26407825.m_77852500(new C_32594356(var8, var9, var10)).m_41958956();
               if (var11 == C_53524147.f_97447241 || var11 == C_53524147.f_06064716) {
                  var7++;
               }
            }
         }
      }

      return var7;
   }

   private void placersTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      var1.f_58088711.f_30564865 = false;
      var1.f_92501186 = true;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      Snowy var4 = Snowy.instance;
      int var5 = u.sameLookAgain();
      int var6 = u.restored();
      if (var3 > 20 && (var5 != this.placersSame || var6 != this.placersBack)) {
         this.placersLog
            .append(
               String.format(
                  S.d("+dYE5rMD6gKIq1tNbUoiaJgo50J6BAlYbLoSALFbsBBCItXNgLCVwkQ2+uUccAZdG16bUWXruRP2j6q2oWOMGyl+7vQeAIIz9UGTMgpKg/N5gXLM+zbxLw==", 1033954745),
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
         var7 = this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         var8 = this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var4.getClutchAssist().enabledProp().set(false);
         var4.getBedDefender().enabledProp().set(false);
         var4.getBlockIn().enabledProp().set(false);
         var4.getBedNuker().enabledProp().set(false);
         setMod(S.d("xhpm841HBX/7PqBfZCEEzw==", -767457677), false);
         var2.m_83442988(S.d("VqxHO2wMnotu5N5Y9g58TV7bjkAjEg==", -6749394));
         var2.m_83442988(S.d("JCctAWlIFTXTrkjvOvLTt5qV", -224856302));
         var2.m_83442988(
            String.format(
               S.d("IXkle2LWYlje0ZgfNRz6WKyCsFwiCR810EFBIv92IHG4NhUQi1bJ2UtNS1RXTQ3QzqR2Jd3k", 21012602),
               var7 - 8,
               Integer.valueOf(var9),
               var8 - 8,
               var7 + 48,
               var9 + 6,
               var8 + 8
            )
         );
         var2.m_83442988(
            String.format(
               S.d("900n2DX8PMG5K3UIJCuXm1nNnk8xtr91ioxLNMQt3BaFSy9cHYWuxDcmkzETkwbUNEc8ARMQlIL9cw==", 694695536),
               var7 - 8,
               var9 - 1,
               var8 - 8,
               var7 + 48,
               var9 - 1,
               var8 + 8
            )
         );
         var2.m_83442988(String.format(S.d("hiuOGenKqRuxaqo04yi9JGGZcviRd/Npyt7C+220AhC4bTfzRtArnkTRlocwuzAj", 455091792), var7, Integer.valueOf(var9), var8));
         var2.m_83442988(
            String.format(S.d("BrqtvOJdakBhBYRDbIz4g5DdhAAcaGe1Ee0p6ewUFyhuzvBVRXZckobwNVJmEdQW", -1663728931), var7, Integer.valueOf(var9), var8 + 1)
         );
         var2.m_83442988(
            String.format(S.d("3RhZWyGpYK6NAczTx+lAecF4fpGXhl7NVjiweIU7C6tEy2mlTWSCingTBvdY9bfyeYdkng==", 1739179775), var7, Integer.valueOf(var9), var8 + 1)
         );
      }

      if (var3 == 25) {
         var2.m_83442988(
            S.d(
               "Sm9R04KrynNMZs6MKuqJsWPOk+0/NehhyAgpprPuWL1UN1YOsQkLT6spuJcPeKnIqiaLlprOrYhTALscaVm4AVZjJqWTUNmtEDTaZwduA3JvroX/euL/OUTM1bblBT3KZFQ=",
               914094291
            )
         );
         var2.m_83442988(
            S.d("17XN7/c5IVKoT/8tv/Tp1TZllYw7dO/S3pRS1SZa+tMMwKfW8gtL8+LjIV2lUs5mqzgdVhw8wxGpQb9fZ4oWdTGdaByc5gB+YUCha8hv3Wd67xhFPWEmlQ==", 1481041385)
         );
         var4.getBedDefender().modeProp().set(S.d("FwAuvydMCROXBhnKKzk=", -1300171704));
      }

      if (var3 == 29) {
         this.placersWire(S.d("VATxd9n94KsFzg==", -707902608), 0);
      }

      if (var3 == 30) {
         var4.getBedDefender().enabledProp().set(true);
         s.get().enabledProp().set(true);
      }

      if (var3 == 50) {
         try {
            Field var10 = s.class.getDeclaredField(S.d("vixA4R6jLr+mkOgp+FxTYg==", 1017263568));
            var10.setAccessible(true);
            this.placersLog
               .append(
                  String.format(
                     S.d(
                        "sE+Lg5pMsf5knJsT1LrLpz3KtakaajzgHdk90K0k1z9vYW3RjZo1I+TCbe+28zYl8HB0OzCGWCNxuDKKGI0QNIKzfhOa9eEHU+VDfXKw/+k8NG8bvr936znz3LcTotlX3YcKYBeH6/rjWiA2MlpmAJZfHJ3MS/i/",
                        377442019
                     ),
                     var10.get(s.get()),
                     var7,
                     Integer.valueOf(var9),
                     var8 + 1
                  )
               );
         } catch (Exception var13) {
            this.placersLog.append(S.d("ap6fOLYSAdhmOhR2z2t6u2asbVVaBFrbOPtI28r1sRJGgBQk7A6WaVfc", 1649574526)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 == 60) {
         this.placersLog.append(String.format(S.d("UIoIndQZ6Tl11NVhNMtFtaYoLuG3N6yNOaZ7/72chZUWKA==", 1039527723)));
         var2.m_83442988(String.format(S.d("GANLt3OtubKHIyrGtJRMukzd8eJ39OCkQiTKG9MyMnRLYISqoUyJPMORVUz4vYG3pTsqdw==", -1846422626), var7, var9 + 1, var8 + 2));
      }

      if (var3 == 80) {
         this.placersLog.append(String.format(S.d("Bx/7/dseF27sVBkUP//3JBw1JY6WPeoyeF10bWhbxTBPlQ==", -1769294771)));
         var2.m_83442988(String.format(S.d("6fLqeerdMmtjqI0waUUKT3V9ICDjbrQBBdf6N7M+CaF6ux3REX9ymz4fpWzitgFIWTxGrA==", -1236118594), var7, var9 + 1, var8 + 3));
      }

      if (var3 == 110) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("wWeTW3OYuUg53HSNTfKidkjFI0DTl/Xd6NYNtvJO0HWKdWmaaYhhgw==", 1696728824), built(var1, var7 - 4, var9, var8 - 4, var7 + 4, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 115) {
         int var14 = var7 + 20;
         var2.m_83442988(
            String.format(S.d("xzbNhzNxUlHkSMRNNaS4Td29cO5nE1wuufNYkzW4D9pk9U14SC3wfuhpyAadWbFa", -1121818462), var14, Integer.valueOf(var9), var8)
         );
         var2.m_83442988(
            String.format(S.d("ZMbfvx+5wLc8TKmMj29F26sndYDT8czmpkPTAHVJIW9YLycHsni3dOxzPyh97MPa", 1984848055), var14, Integer.valueOf(var9), var8 + 1)
         );
         var2.m_83442988(
            String.format(S.d("W/8YuD0nToRaF9gjiOEs/PyADfUioq7d9Nly3KIKm8TnrlNA51OQixW/8eQiKCf/8+g=", -1238731239), var14 + 3, Integer.valueOf(var9), var8 + 1)
         );
         var2.m_83442988(
            S.d(
               "vBF8ar+VtBgiazWErJOBRh1cLxXwyMjc8d+ZLAVObebPFqdgwfkJH15QVX9CW9Ip6ttW24vjr4TeTmWbOfMPYWk9UEt13kwG3b1usY+Akuc+3YPUl9DUA4oNuotGP0MFPa4=",
               -1950929279
            )
         );
         var2.m_83442988(
            S.d("reJRV4uBr4K6HNwEpnmAim3r9fH+Kc0A9vUZFuB3BLwVdqrUcsO7NYdLaWDQmBur2BmxLoNhKwNnrm/xbzMTD+ikRRQCj19mhQqceeYBJTD2lLJ6W92Rhg==", -872813619)
         );
         var4.getBedDefender().modeProp().set(S.d("JbhJA7cUTVtF8w==", 1580304575));
      }

      if (var3 == 124) {
         this.placersWire(S.d("RrqOiRxzYT8K3qzeLK0=", -1735909254), 0);
      }

      if (var3 == 125) {
         var4.getBedDefender().enabledProp().set(true);
      }

      if (var3 == 245) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("kN7LweVyIuJ67c8KrNvCX3ydyOpTyjUj6p1IWcno7DxdSi1d", 1006614272), built(var1, var7 + 16, var9, var8 - 4, var7 + 24, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 250) {
         int var15 = var7 + 38;
         var2.m_83442988(S.d("jA4nutFSZfvSqP4URH44cvjm", -1841658047));
         var2.m_83442988(
            String.format(
               S.d("vG3jrKCn60EGRb4LW5XVyZF3oyHIZ9q/Y/mXcG3kRioZuymtESeo35la37aEZ4Fef6NlgiwurGAdXg==", -556838165),
               var15 + 2,
               Integer.valueOf(var9),
               var8,
               var15 + 2,
               var9 + 3,
               var8
            )
         );
         var2.m_83442988(
            String.format(S.d("2fYJPbNA58BY+96ZwX4+p+rYqtFWtn6GKG0Lz2wtTDbtHK91/uopOgj+FvZd6SQ6", 711032807), var15 + 0.8, Integer.valueOf(var9), var8 + 0.25)
         );
         var2.m_83442988(
            S.d("2n1Are9EBvzc4xjS0YGuXqlfc3Oj/J4Jp6vy5IkIulUWZS+t4fknoJQ/6fY5MA/1HIt9A9Nl7PT5bRdNK7jHBggwSiDfe6TT80Ny2Y4iEIHH9anfTyGikg==", 738139450)
         );
      }

      if (var3 == 259) {
         this.placersWire(S.d("0qBSXtaXXrJOn6EvV+4=", -2000129734), 0);
      }

      if (var3 == 260) {
         var4.getBlockIn().enabledProp().set(true);
      }

      if (var3 == 320) {
         var4.getBlockIn().enabledProp().set(false);
         this.placersWire(S.d("No4yZdjH3WalJHWna0BWdA==", 522258618), built(var1, var7 + 36, var9, var8 - 2, var7 + 40, var9 + 3, var8 + 2));
         int var16 = var7 + 60;
         var2.m_83442988(S.d("NJ3VhNrNxhjoNsC6HZUQTEJEECcSfg==", 1970574597));
         var2.m_83442988(S.d("SUoIvS71v8RLOss1JEHoZA2I", -903155029));
         var2.m_83442988(
            String.format(
               S.d("78c+qyRXTkZrhSuByXkQxBd6zIPvw0FWVybM7YKb7uCqKZVM6XqsCLPFH0bfCj1UFQlunLha", -304484565),
               var16 - 2,
               var9 - 1,
               var8 - 3,
               var16 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.m_83442988(
            String.format(
               S.d("yIBaNBb2osLzyDyVp/kX9SXergyZIKgPsGfUSJXcyezKCJnbE6p29rJNH3u5JC8hGStteuKxFergNA==", -789461771),
               var16 - 1,
               var9 - 1,
               var8 - 1,
               var16 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.m_83442988(
            String.format(S.d("4EL7CzKusdg7pNsqtu96JIQkxX9aBf1ID6AOoJSDvAt5yhutFdeb3BotOW+zxS61hIA2CA==", 1368909281), var16, Integer.valueOf(var9), var8)
         );
         var2.m_83442988(
            S.d("bEb7ppdILjwQQAbHDqkSkhpT9rVsy32ypG5eR1e5ij2J5gZI/cpW7KJyUCN5CHxE3jy5zopTc3kLngzSeGN71Ij5tz5F6LbHJoLu32KaQQCYKnvUmsVFmg==", 1965860354)
         );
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
         var2.f_29439708.f_13682807 = 0;
      }

      if (var3 == 329) {
         this.placersWire(S.d("4MPfljIjvPvjHoxt2/U=", -8263897), 0);
      }

      if (var3 == 330) {
         var4.getClutchAssist().enabledProp().set(true);
      }

      if (var3 > 330 && var3 < 430) {
         C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), true);
      }

      if (var3 == 430) {
         C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), false);
         var4.getClutchAssist().enabledProp().set(false);
         int var17 = var7 + 60;
         this.placersWire(
            String.format(
               S.d(
                  "RMIEQZpKJYXH5fBwbbmYEfcxLEMu2oxRb0PlMt3eMzJzJogQs1421SmtxGWGUd3a+lk0E/9lE7bLGqmBMpXxFzSjENxsOLfemV1/VZGEcBy2vNnJ0Fv3ugHCLwnIwdYnSvt5n6iWU+kKEYfU",
                  1554920266
               ),
               var2.f_78826675 - var17,
               var2.f_31030949
            ),
            built(var1, var17 - 2, var9 - 3, var8 - 3, var17 + 40, var9 + 1, var8 + 3)
         );

         try {
            Files.write(
               new File(var1.f_25803373, S.d("SnCniQJ82jVo6V1t+9m6+Lp66jYQhQ==", -1497495571)).toPath(),
               this.placersLog.toString().getBytes(S.d("6HjDDvDeyknSpg==", 2031279823))
            );
         } catch (IOException var12) {
         }

         var1.m_12353564();
      }
   }

   private void fireballTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      var1.f_58088711.f_30564865 = false;
      var1.f_92501186 = true;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      Mod var4 = null;

      for (Mod var6 : Mods.all()) {
         if (S.d("cuw9GjanFcReq9N7iaPCGBMw4K882ovoT1Q=", -1006132350).equals(var6.name)) {
            var4 = var6;
         }
      }

      if (var4 != null) {
         if (var3 == 30) {
            for (Mod var23 : Mods.all()) {
               var23.enabledProp().set(false);
            }

            var2.m_83442988(S.d("wyv35MdvGXi7GeNVyxZ1U/h7NEwl1A==", -1682426598));
            var2.m_83442988(S.d("oa5dwUM28o5HenF8", -1273412024));
            var2.m_83442988(S.d("/JhYtiTGz4W0NSL4NMIcjW7u8jzJXeZKDEEzxR2tfMyY1KgZZBL8GPMkD8+tTxPHDKk=", -1617928070));
            var2.m_83442988(S.d("NyHMVUfWF1CQXn9T7bbagZ9JvcKU+wTFeOOnIH+Hf6L1XAMDNoV53KcB7uAWQjqtjnjHXyvT", -981160776));
            var2.m_83442988(S.d("PJ8hH3nNFE5tBA0k0Ckyi9sJJFieyKkTPKw=", 579829649));
         }

         if (var3 == 40 || var3 == 120) {
            setField(var4, S.d("woxkR2uz3SI=", 870115393), var3 == 120);
            var4.enabledProp().set(true);
            var2.f_80130373 = 0.0F;
            var2.f_03549461 = 0.0F;
            var2.m_83442988(S.d("H6IYv24fZGQ51Apd2qJMFblpLydnUabY965dCpPasqymQgVVLX/Z7gkS6I8EEQ==", -2007914378));
            this.fireballLog
               .append(
                  String.format(
                     S.d("tZIKYM2lpvk++JuOO3QQUVabWVIOhnl4onMf6cO9WtUmWWBRmad8OjNm", -1972642420),
                     var3 == 120 ? S.d("M2ns0w==", -1214413065) : S.d("P0jxuTuH", -286401507)
                  )
               );
            this.fireballAttacks = TickActions.attacksSent();
         }

         if (var3 == 50 || var3 == 130) {
            var2.m_83442988(
               S.d(
                  "dNS+gx7Eev1IIGDr7yMUFOt110oMW3rZOr2Yn/F22Hv9QgjWRK5/79rTcUKHNtEON3aYNYAsibhYrQGN00/gvsPStWbQI4CoEAprDg/j2TE8mrHApgdvUrE7USRMH8okxIvE/f30KNccAA==",
                  -1454261321
               )
            );
         }

         if (var3 > 50 && var3 < 115 || var3 > 130 && var3 < 195) {
            C_70668269 var22 = var1.m_37046522() == null ? null : var1.m_37046522().m_54705229(0);
            StringBuilder var24 = new StringBuilder();

            for (C_42232651 var8 : var1.f_26407825.f_97717459) {
               if (var8 instanceof C_34253829) {
                  float var9 = var8.m_27118460();
                  C_82690114 var10 = var8.m_41837471().m_76425512(var9, var9, var9);
                  C_94584382 var11 = var2.m_53162711(1.0F);
                  double var12 = Math.max(var10.f_87518512, Math.min(var11.f_96140729, var10.f_89130367)) - var11.f_96140729;
                  double var14 = Math.max(var10.f_80314167, Math.min(var11.f_95060918, var10.f_98553650)) - var11.f_95060918;
                  double var16 = Math.max(var10.f_85940458, Math.min(var11.f_88390642, var10.f_24562106)) - var11.f_88390642;
                  C_42232651 var18 = var22 == null ? null : var22.m_99124674(var8.m_27036738());
                  boolean var19 = var18 instanceof C_34253829 && ((C_34253829)var18).f_01790831 != null;
                  var24.append(
                     String.format(
                        S.d("8pz161XYu60gEFPiBT30GqKodjIUQ8apxZql3JYuqZsRn5USX+DJcVw0tuyoddr273E=", -383052428),
                        var8.m_27036738(),
                        Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16),
                        var8.f_97691941 - var2.f_97691941,
                        var19 ? S.d("nxGogpmJYpzJUvJFK4CyMeHgzWM=", 1636059973) : ""
                     )
                  );
               }
            }

            int var25 = TickActions.attacksSent() - this.fireballAttacks;
            Object var26 = getField(var4, S.d("roKaSSQajJhGewEN", -1867724264));
            RotationManager var27 = RotationManager.get();
            this.fireballLog
               .append(
                  String.format(
                     S.d("yyYQcsrryg287eBFa0QGfwC19WytcThFHSpqInIEoJYUHp1xaJSukI8xHomSlS6abdAqq4t+G7BT8BREMJnKwML+uekaaALpZqUwGCmOm3dM6kKbX7stFg==", 145348449),
                     var3,
                     var25,
                     var26 == null ? S.d("06Q=", -1135923916) : S.d("eyk=", -1917527557) + ((C_42232651)var26).m_27036738(),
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
                  new File(var1.f_25803373, S.d("Bu9NaiGvc1on20rrBbfN6wpLh/7Ydnkx", -719334487)).toPath(),
                  this.fireballLog.toString().getBytes(S.d("05LBDOobF2WCaA==", -1327564607))
               );
            } catch (IOException var20) {
            }

            var1.m_12353564();
         }
      }
   }

   private void fisherTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      var1.f_58088711.f_30564865 = false;
      var1.f_92501186 = true;
      if (var3 >= 30 && var1.f_70816363 != null) {
         var1.m_52715402(null);
      }

      Snowy var4 = Snowy.instance;
      e var5 = var4.getDisplace();
      Recovered_20 var6 = var4.getFisherMan();
      if (var3 == 30) {
         for (Mod var8 : Mods.all()) {
            var8.enabledProp().set(false);
         }

         for (String var10 : new String[]{
            S.d("gwn8ZXbjiwxwHeU6G/qYXSa1FuRuqlR1", -58191416),
            S.d("MXjwsH14DTTx517uxlMPvOHiG3VFbpH+NvO3pQ==", 1460377904),
            S.d("dbyo/7Ke5+yWowkbtBrkZkkh1O5fwnEu", -1822260470),
            S.d("2USdaJSFtZHT0dqGnx7iuMZGHuYZLw==", -110399360)
         }) {
            try {
               Object var11 = var4.getClass().getMethod(var10).invoke(var4);
               ((Property)var11.getClass().getMethod(S.d("OCs39a+ezbqezCeJd86tWueHPXjObg==", 160770438)).invoke(var11)).set(false);
            } catch (Exception var14) {
            }
         }

         var2.m_83442988(S.d("uFucrnpR/9ctgy+Rxzca1MRDTC88tg==", 1769844714));
         setField(var5, S.d("OOReNcGIZiVRnyLAc2I=", 2141630199), true);
         setText(var5, S.d("xWoUk4FOZWQ=", -562957035), S.d("aQsV6UVjM0c=", 2128635780));
         setField(var5, S.d("r6TinoNWC/lbYy4XaIM2iewjWXe+qy7c", 1959010223), true);
         setField(var5, S.d("2Tvx+RTNw92klA==", -1552329035), true);
         setField(var5, S.d("d/q/sekXhcotMzBWc1v6jSq8aQwTk2d+", 1600841851), false);
         setText(var5, S.d("aAP4sCjkNFgORUveQNW1GFY2Fj/cg+SIT9Rk5A==", -1981238986), S.d("XReOAQ==", 2040947547));
         setText(var5, S.d("s2hF1rc33BMr9A==", -1800750507), S.d("xxs=", -1133263580));
         setField(var6, S.d("F5PoSPgh8x1fLU4IDwY=", 1776450140), true);
         setField(var6, S.d("1aD1gu1xy51TVNw8SHq25B4YiDo=", 1968154420), false);
         setField(var6, S.d("iL2TUirbCQ6FSaQD2nNHYiSuwI7X5Q==", 57226041), false);
         setField(var6, S.d("iJkajiSRv1t5b5Oc2XE4uuP7MBVJteFi", 670295596), false);
         setField(var6, S.d("Vmqwep0hL4v9l6AwAAn5ExCI5LFp9zWcxAIytMWh", -961561830), false);
      }

      if (var3 == 35) {
         var2.f_29439708.f_13682807 = 8;
         var2.f_29439708.f_35249023[8] = null;

         try {
            Field var17 = C_88014908.class.getDeclaredField(S.d("sEt/HXn6M2UToBKBcXUxhME8d/D8cN93Uw8=", 1362554427));
            var17.setAccessible(true);
            Map var21 = (Map)var17.get(var1.m_55181026());
            GameProfile var24 = new GameProfile(UUID.randomUUID(), S.d("Wnpdbgggreo=", -1290628905));
            var21.put(var24.getId(), new C_97147141(var24));
            C_54810664 var26 = new C_54810664(var1.f_26407825, var24);
            var26.m_03000503(var2.f_78826675, var2.f_31030949, var2.f_97691941 + 2.5, 0.0F, 0.0F);
            var1.f_26407825.m_34714727(-6000, var26);
         } catch (Exception var13) {
            this.fisherLog.append(S.d("gnajBK37WZ8IpcSFQ7s2Dd2sNpIMQD6bpomTfw==", 1305026258)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 >= 36) {
         var2.f_80130373 = 0.0F;
         var2.f_03549461 = 15.0F;
      }

      if (var3 == 45) {
         this.fisherAttacks = TickActions.attacksSent();
         C_23708450.m_48437315(var1.f_58088711.f_16700522.m_31350030());
         this.fisherLog
            .append(
               String.format(
                  S.d("bpPn0XiKvRVPB8EBla3p14K5rpjyU4A8JfsyjMAAUvU3Qs6u894dge6r+2dNrBRbEE8137G0xBwPKw==", -2049006488),
                  var1.f_81460813 == null
                     ? S.d("6KX8ObidlESLGByJd3E=", 1842591940)
                     : var1.f_81460813.f_92820457
                        + (var1.f_81460813.f_38514196 != null ? S.d("2kA=", -1086849603) + var1.f_81460813.f_38514196.m_98997855() : "")
               )
            );
      }

      if (var3 >= 45 && var3 <= 52) {
         RotationManager var18 = RotationManager.get();
         Float var22 = u.lastForcedYaw();
         this.fisherLog
            .append(
               String.format(
                  S.d(
                     "CMD2yftN+sRkZroxcp/QRqMyJXTYm4X6ZVrnI+Usaf1Bqru8zg6R/6ilMa73Us8a4A43GpET4l2Iv6U1Eq4tkJwLPz4AsRFJnBTtTPAV41myaqxyIUiitWTYnB2zNvJFfV5jW65MrGU=",
                     -849226461
                  ),
                  var3,
                  getField(var5, S.d("ICe/6Wz5KgXiJw==", -239814996)),
                  TickActions.attacksSent() - this.fisherAttacks,
                  var18.getSentYaw(),
                  var22 == null ? S.d("14g=", 1339949129) : String.format(S.d("5ZZKq2J7U6o=", -611536684), var22)
               )
            );
      }

      if (var3 == 60) {
         try {
            Field var19 = C_51094326.class.getDeclaredField(S.d("k7cPPYuo6vpWwllgilNCuott", 1213305847));
            var19.setAccessible(true);
            List var23 = (List)var19.get(var1.f_28235293.m_20387035());
            this.fisherLog.append(S.d("L1PpPmqdhvsUnw==", -1904075100)).append(System.lineSeparator());

            for (int var25 = Math.min(var23.size(), 8) - 1; var25 >= 0; var25--) {
               this.fisherLog
                  .append(S.d("LX1gVQ==", -1267622790))
                  .append(((C_46155730)var23.get(var25)).m_15183391().m_30058393().replaceAll(S.d("/teomg==", 976744168), ""))
                  .append(System.lineSeparator());
            }
         } catch (Exception var15) {
            this.fisherLog.append(S.d("WA36d9QvvMaUNibXTW4bOfuCNf9gl/KZwdTcPGy4RoxlffGN", -28817375)).append(var15).append(System.lineSeparator());
         }

         setField(var5, S.d("uGGOjWUxS1PwfA==", 668171401), false);

         try {
            Files.write(
               new File(var1.f_25803373, S.d("xZQW/0PqMzdemf5OJjlPbHHNqd8=", -1252366953)).toPath(),
               this.fisherLog.toString().getBytes(S.d("TCdbMDE0Y3fBYg==", -460906393))
            );
         } catch (IOException var12) {
         }

         var1.m_12353564();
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

   private void swapTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         this.nukerY = C_45510667.m_80489169(var2.f_31030949);
         var2.m_83442988(S.d("BSuM2AHQqSPobQxtRtr3W4863lpNiA==", -1725719327));
         var2.m_83442988(S.d("GQFrJdhhoNhv/6muAAaBD8L6", 534149489));
         var2.m_83442988(S.d("yzAS0UWc6gazO8WDR3PWeZLNGS46H/qVW6M6eGt7yuNfi4fwojPTn74uJr3lMD21", 1699719170));
         var2.m_83442988(S.d("/TppD4YqfXwusAUjBA+EKD9VzKdhi9mgs7PMsyWoncPehFAXEGjenl0qI34vhP+8PtD/oA==", -1903886488));
         var2.m_83442988(
            String.format(
               S.d("agR1AVcWTMNiUBBUZgBp0BYLhW8GBsUfN/j9+EWigONXG/AcECdEt5cHM4p9qnxU8rqJbfBq/3Wsyy09OdcspJqH", -78304355),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.m_83442988(
            String.format(S.d("8h59PFrhYprhhJzx1xC7++e6H1VoVMb+QSCuwpc/H5bP1ndWo/lGaaIQ/jClOvQ2", 833081076), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.m_83442988(
            String.format(S.d("vLV0JkxUdi2UpWcJZOYQLAp1ditNdervxFOrpDEOMwFwMV9l/fuJbMwi9uSSnBiz", -382026481), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 38) {
         var2.f_29439708.f_13682807 = 0;
         z var4 = Snowy.instance.getBedNuker();
         var4.modeProp().set(S.d("Mee3adCdpP0=", -2100878865));
         var4.bluetoothNukeProp().set(false);
         var4.surroundingsProp().set(true);
         var4.toolCheckProp().set(false);
         var4.speedProp().set(3.0);
         var4.enabledProp().set(true);
      }

      if (var3 >= 40 && var3 <= 240 && var3 % 2 == 0) {
         C_32594356 var11 = new C_32594356(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var5 = 0;

         for (int var6 = this.clutchX + 2; var6 <= this.clutchX + 4; var6++) {
            for (int var7 = this.nukerY; var7 <= this.nukerY + 1; var7++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.f_26407825.m_77852500(new C_32594356(var6, var7, var8)).m_41958956() == C_53524147.f_97447241) {
                     var5++;
                  }
               }
            }
         }

         String var12 = S.d("H7U=", -1085312304);

         try {
            C_49202226 var14 = var1.m_37046522().m_49852985().m_26937057(var2.m_90846921());
            var12 = var14.m_68650840() == null ? S.d("1N0=", -645421806) : var14.m_68650840().m_33380262();
         } catch (Exception var10) {
            var12 = S.d("uWdP0jnGTCw=", 688774431) + var10;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "2Rv+prXFaG9t7uVmPang1vk4gtH+tEdTOOM+1ktXSauK0IuXgmzU2IeDob/+UnKz93sLaL7opkJabWb2erjGjgLccx77EXURrYpBvntOeyUsnGaqsBuSw8P3Bs2u5FS3",
                     -250387345
                  ),
                  var3,
                  var1.f_26407825.m_77852500(var11).m_41958956().m_72526337(),
                  var5,
                  var2.m_68650840() == null ? S.d("vzg=", -78198718) : var2.m_68650840().m_33380262(),
                  var12
               )
            );
      }

      if (var3 == 236) {
         C_51413985.m_82944719(
            var1.f_25803373, S.d("bgxZfqrkB8dd4dRw32ySAemO7DsK7YG8+Z5/ag==", -832869805), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );

         try {
            Files.write(
               new File(var1.f_25803373, S.d("W10eHNIBQgWKl44tFJ8+iA==", -1385333012)).toPath(),
               this.clutchLog.toString().getBytes(S.d("VvmkSxkXgKEPQg==", 882047119))
            );
         } catch (IOException var9) {
         }
      }

      if (var3 == 320) {
         var1.m_12353564();
      }
   }

   private void demoTest(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      int var3 = this.ticks;
      if (var3 == 15) {
         this.clutchX = C_45510667.m_80489169(var2.f_78826675);
         this.clutchZ = C_45510667.m_80489169(var2.f_97691941);
         var2.m_83442988(S.d("TZ+FTWa4yVxGhrqbxJJZJKhcpUwPTg==", -1724728711));
         var2.m_83442988(S.d("yf7C8TW1x5f1ozsT83YUPSuy", 615680560));
         var2.m_83442988(S.d("b84lX+oN+yLYnJmE0xWJWkF6lLhL1xHpHouhVkwTpVQ=", -1598040027));
         var2.m_83442988(
            String.format(
               S.d("K31UZmZOcpwHv8wt6dYFpr7av6pG19bTnyQW/DAchZ6tvrTglmdyW6m9KDqHfOlTe1nu77eJqD0=", 358685744),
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
         var2.m_83442988(S.d("6507tlrDbjgIImDQJ4AaI4iFjAYhUrLw+Rrc/qUn0WQ=", -1475373713));
         var2.m_83442988(String.format(S.d("vraxh2VI38GAR4QiXnNZPXsNdKoTruqLXljNiz8RkzH6uH6sAj9iQiDXEIWn6Q6OCQA=", 922068401), this.clutchX + 1, this.clutchZ));
      }

      if (var3 >= 48 && var3 <= 95) {
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "4Bc7SThqY9wvRklxK/EAA4wt9Z0PY8nGEQi9DCQe5XCAR/T/quB2fbcRLDxMqjW9AiximtQMcE4VdGschlCgR1yJfh5j4gLbLbwrrTcQrVgKJfWPSrBJUleejCvxcAV6HIWdSLBIOz2xOUm4Ymk8kKvgJig=",
                     -2024058051
                  ),
                  var3,
                  var2.f_31030949,
                  var2.f_35148123,
                  var2.f_47825615,
                  var2.m_68650840() == null ? S.d("mb8=", 1772076207) : var2.m_68650840().m_33380262(),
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
                  if (var1.f_26407825.m_77852500(new C_32594356(var5, var6, var7)).m_41958956() == C_53524147.f_06064716) {
                     var4++;
                  }
               }
            }
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "mtPbv9PGqxhCspNt5Qv3rOpIlivpeaMcm3IjgtIsob4eiXJ/12W8rPPDcGhj3MKvQDBcsd9RO+TXH6XOHcSAq8+HBnhkBIeBjp3ih3eqE3l774M3LEJ+N1IAfDcaOHEbm3hhi8kgxatHqqn2nnFsni0/BIHxqQ==",
                     -140050812
                  ),
                  var4,
                  var2.f_31030949,
                  var2.f_47825615
               )
            );
         C_51413985.m_82944719(
            var1.f_25803373, S.d("ts1xfW0HGUNURlfNKh7MxlKBctjZlQgm9O7dNAVJij0=", -1900137897), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );
      }

      if (var3 == 110) {
         Snowy.instance.getClutchAssist().enabledProp().set(false);
         this.clutchX += 40;
         var2.m_83442988(S.d("H7qevuD5nQlN1k18Mjh/dhxL", -2067394945));
         var2.m_83442988(S.d("tVYRSZKXg16ygmApT5+JqFsL/tK9mkIY3aTzVDb5YOKoV4YYF+gwzX9oJDHnON3s", 471632487));
         var2.m_83442988(S.d("abnuVUL7AZXZyMp19BxOTR+V+77ywpIlIisw0vWuShGpGLRiZOJMbzB+EkQTIwMf9cqacQ==", -1312695371));
         var2.m_83442988(String.format(S.d("3FrGWK6a/XokgNiU0RRwutbCjMqs/ntVxgCT5iJ8484ghNEPU85Rczc5pFm39g==", 852403003), this.clutchX, this.clutchZ));
         var2.m_83442988(String.format(S.d("RMBUb3xMuZC2UlU5G6KvKWJEkr9g5SIe2A4Cv3Ye58uhxt7m86YCfXrFdqo4dfSo", -1467631515), this.clutchX, this.clutchZ));
      }

      if (var3 == 130) {
         this.nukerY = 5;
         var2.m_83442988(
            String.format(
               S.d("RQNWBm8MMd1IOdIJMp0HyGhYuvSfaNtxFXf4q1oK+tbTwzHg0nPUlOqJHLVeFemL4XUR/OhAvFpoBqsV5AXNVNIE", -1774894983),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.m_83442988(
            String.format(S.d("sm3DlYoZarAcO6r0uqWpxaOFfW2MjaBQ+i+xnYyqmLxdaHrrYlMeJUEMEJXKksM0", -1449854450), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.m_83442988(
            String.format(S.d("Aaq4CD350z/2G/ir6Xfz0Mjq56AXZu4F74CPqzg6ZJjN7wfXAA1DaruET2dcawli", -1174306698), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 145) {
         var2.f_29439708.f_13682807 = 0;
         z var11 = Snowy.instance.getBedNuker();
         var11.modeProp().set(S.d("55xJ3Naimd8=", 354442538));
         var11.bluetoothNukeProp().set(false);
         var11.surroundingsProp().set(true);
         var11.toolCheckProp().set(false);
         var11.speedProp().set(2.0);
         var11.enabledProp().set(true);
      }

      if (var3 >= 146 && var3 <= 290 && var3 % 2 == 0) {
         C_32594356 var12 = new C_32594356(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var13 = 0;

         for (int var14 = this.clutchX + 2; var14 <= this.clutchX + 4; var14++) {
            for (int var17 = this.nukerY; var17 <= this.nukerY + 1; var17++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.f_26407825.m_77852500(new C_32594356(var14, var17, var8)).m_41958956() == C_53524147.f_97447241) {
                     var13++;
                  }
               }
            }
         }

         String var15 = S.d("XhY=", -263052082);

         try {
            C_49202226 var18 = var1.m_37046522().m_49852985().m_26937057(var2.m_90846921());
            var15 = var18.m_68650840() == null ? S.d("sII=", -1969412259) : var18.m_68650840().m_33380262();
         } catch (Exception var10) {
            var15 = S.d("TkCeYasr", -938995517);
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "B59pKc6n0B0ucCPv3174fVa+vIXFSiv5HNJNuwDgnBixFmZ2zmJNXJw3ofpUnU2j733uI4R+oWYpVtjvhSmJDP5KhOGctOHob0wrC4BEETKQoKL5V4FPSaezcnV62iTcDowwzK84S2F0YQ==",
                     82049438
                  ),
                  var3,
                  var1.f_26407825.m_77852500(var12).m_41958956().m_72526337(),
                  var13,
                  var2.m_68650840() == null ? S.d("HRc=", 2084176989) : var2.m_68650840().m_33380262(),
                  var15
               )
            );
      }

      if (var3 == 292 && !this.demoShotB) {
         this.demoShotB = true;
         C_51413985.m_82944719(
            var1.f_25803373, S.d("NbJ5bi6sqYmfmvQ5yxlH16cgDbfnRcA79/Fg1w==", -1179208920), var1.f_31800787, var1.f_74192110, var1.m_17688331()
         );

         try {
            Files.write(
               new File(var1.f_25803373, S.d("gIKcLUTzJLRD8otzV5XatA==", 2067233123)).toPath(),
               this.clutchLog.toString().getBytes(S.d("9/Oh1BUi14qYjQ==", -216799432))
            );
         } catch (IOException var9) {
         }
      }
   }

   public static boolean wanted() {
      return System.getProperty(S.d("HWuDhRVe8wCgBTOmpC0vz40V/4U=", 385036201)) != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         this.ticks++;
         if (var2.f_28396371 != null && var2.f_28396371.m_09697920() <= 0.0F) {
            var2.f_28396371.m_74340941();
            var2.m_52715402(null);
         }

         if (System.getProperty(S.d("gDnCniT1kryJbqMGjNrT2aZD7k62EExZSlMJLb9e", -1770550560)) != null && this.ticks == 60) {
            StringBuilder var26 = new StringBuilder();

            for (Tab var31 : ClickGui.allTabs()) {
               if (!var31.aggregate) {
                  for (Tab.Module var37 : var31.modules) {
                     var26.append(var31.title).append(S.d("Lxhl2Nw3", 1294825536)).append(var37.name).append('\n');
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
                              ? S.d("SLIjmZ+1vIC4U5jvkz80/0btX3Xt4gH3WrEGgc27", 309884273)
                              : (
                                 var13
                                    ? S.d("PXAFiY6E7J8wpy1lcpcgWj0P", -652657779) + var45.title + S.d("PRqOdw==", 1200776533)
                                    : S.d("6XkNKCL6", -654042027) + var45.title + S.d("FkszHA==", -583121841)
                              )
                        );

                        for (Setting var15 : var45.settings) {
                           var26.append(S.d("8HUnwlBswP8=", -590902725)).append(var15.label);
                           if (var15 instanceof Setting.Mode) {
                              Setting.Mode var16 = (Setting.Mode)var15;
                              var26.append(S.d("ZZkKlraU", 2122101101)).append(String.join(S.d("0tRjIdvt", 1667113036), var16.options())).append('}');
                              StringBuilder var17 = new StringBuilder();
                              int var18 = 0;

                              for (String var22 : var16.options()) {
                                 if (var16.optionTip(var22) == null) {
                                    var17.append(var22).append(';');
                                 } else {
                                    var18++;
                                 }
                              }

                              var26.append(S.d("ljEn60Ue/Z4KIJ3c1U4=", -489147329))
                                 .append(var18)
                                 .append(S.d("Seecx3CKkKroegbPS4aav2Bq", -743120767))
                                 .append(var17)
                                 .append(S.d("ci49LAoiVSrtMA==", -1141359600))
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
                  new File(var2.f_25803373, S.d("5uBvGPq6gAU+xDQnxOvYkOcrBD2few==", 1225509736)).toPath(),
                  var26.toString().getBytes(S.d("xo6kJMryD0SzRw==", 275775271))
               );
            } catch (IOException var23) {
            }

            var2.m_12353564();
         } else if (!this.worldStarted) {
            if (var2.f_70816363 instanceof C_95462098 && this.ticks > 40) {
               this.worldStarted = true;
               C_06007608 var25 = new C_06007608(0L, C_36868821.f_11202516, false, false, C_61837504.f_74160535);
               var25.m_53339308();
               var2.m_16362034(S.d("9k8b5HVDwtBCw7PDee5PGE69SbM=", 2132577102), S.d("Lj4DxFxhgc+Hq9zhDKKbprxPLbo=", -474168986), var25);
               this.ticks = 0;
            }
         } else if (var2.f_28396371 == null) {
            this.ticks = 0;
         } else if (System.getProperty(S.d("bAK4cd01N+3t0VoiopYaAyfE94Q=", 715291813)) != null) {
            this.profTick(var2);
         } else if (System.getProperty(S.d("zQVve/Hm7a4676rvjhrIcCriKcr6jgmQxQnHzEbxvdHSsvt4HBs05vQw", -459354436)) != null) {
            if (this.ticks == 20) {
               var2.m_52715402(new RenderTest());
            } else if (this.ticks >= 30) {
               C_51413985.m_82944719(
                  var2.f_25803373,
                  S.d("fpc1WTXZHRcnRKAf8p8b7Msu31oV++fRJCQT93KpmvgLiGoNAfdhYg==", -103425675),
                  var2.f_31800787,
                  var2.f_74192110,
                  var2.m_17688331()
               );
               var2.m_12353564();
            }
         } else if (System.getProperty(S.d("RkHWunYEtWDL3XkidL3repo9pJeDo+/wBc/ybdsjrt8=", 411884868)) != null) {
            if (this.ticks <= 110) {
               this.clutchTest(var2);
            } else if (this.batch.tick(var2, this.ticks - 110)) {
               this.batch.write(var2);
               var2.m_12353564();
            }
         } else if (System.getProperty(S.d("pa4OoAlHK+gkdBU34ii0IwjsSg/4Bs2F7Gu+POd0+sCWZg==", -1268825060)) != null) {
            this.clutchTest(var2);
         } else if (System.getProperty(S.d("cKWlUf+r2A5P/Wq2WI5nnjbxM5MqSP5QoS3KwwLgG04=", 1088971792)) != null) {
            this.nukerTest(var2);
         } else if (System.getProperty(S.d("PdlcsqYVeLAQTQal4KSDUZ+zbueOJ2saxydel4F5b7kiE2I93SzwaA==", 1673719216)) != null) {
            this.bedplatesTest(var2);
         } else if (System.getProperty(S.d("vaF1cOsyJzDq804ZBBuEwbG3Alec7hMMrTlB/A2sRIc=", 1589972707)) != null) {
            this.timerTick(var2);
         } else if (System.getProperty(S.d("un9vfICW3+jyR0am8/+9I66mLu9CF6WGCQQgksXY4gKMKOFbgcc=", -733008212)) != null) {
            this.bedBreakTest(var2);
         } else if (System.getProperty(S.d("FyiERFJ4UMw8N0gxLdziEuw7GQZTTWC+uyefR0gsbfFdHxrU6DE=", -1610046354)) != null) {
            this.autoToolTest(var2);
         } else if (System.getProperty(S.d("1EFg8uphJERadvLW4Iu46h2Yy9iWHw8evl2ZgbfIU9MPQw==", 1489775846)) != null) {
            this.configTest(var2);
         } else if (System.getProperty(S.d("hFqHJdu1IRRBIkq2JQ2WviYIucjMetN9BFtBSk1n+XKgoxJQ", -919944238)) != null) {
            this.modeTipTest(var2);
         } else if (System.getProperty(S.d("n8+87L6YxFy7c+QfiLtga2lgl9ifYo+UplSz/MMqd6tmXdhE+Pc=", -2093078569)) != null) {
            this.dropdownTest(var2);
         } else if (System.getProperty(S.d("qMy62pSmCvPgEO6fQC63V6d3eLPsaYJCw4z4vTP5lVq97H3Yxf3UEw==", 952934249)) != null) {
            this.antiPearlTest(var2);
         } else if (System.getProperty(S.d("6SUYtxnKdare+6AebY5ja9JnPiDjqrNEW4NBZlue", -1255289680)) != null) {
            this.againstWallTest(var2);
         } else if (System.getProperty(S.d("V9xwvCtGVfmBsHlBIrIJja9zdltaWLzS28usNt7xsznZR7X6", -1783849427)) != null) {
            this.velocityHoldTest(var2);
         } else if (System.getProperty(S.d("zRz6221AegE4+dOwxsD5ndc/xOV61nVU4pL16p/Dbam2pQ==", -1852336663)) != null) {
            this.batch2Test(var2);
         } else if (System.getProperty(S.d("YyOcoZmiROjMPN65Uf5jY/wN3iN1apfybxaEohA73O4=", 791503410)) != null) {
            this.viewClipTest(var2);
         } else if (System.getProperty(S.d("NZ/4MFAcmeXLzrEDcAi/x7MhSv22B4w+xUWOMA==", 1093748249)) != null) {
            this.licenceTest(var2);
         } else if (System.getProperty(S.d("71Elg4Ljfr5Eu1XwaIpI7Ot5xBuhgSeYyNq/myUUEsg=", -1390122481)) != null) {
            this.bedWarsGuiTest(var2);
         } else if (System.getProperty(S.d("FdW+FNOAtt/w8cqcNfGwtV7Fp6E09LDJE4BvAO0rRv4ceg==", 779228254)) != null) {
            this.clickTest(var2);
         } else if (System.getProperty(S.d("OefJkhF9trh/1oXiH4/GGb+SehOjR4tc5sfTElF0irx5i8aV", 703867946)) != null) {
            this.visualsTest(var2);
         } else if (System.getProperty(S.d("7pMyt+yDPG+DZZLI1I2TdXn2+Zlaz1EuI/WX5HXiJKJikz/J2xk=", -1077628763)) != null) {
            this.bridgingTest(var2);
         } else if (System.getProperty(S.d("vBJxgiSokxpp4MJ1fLIRkKFV0X6ZMwnDfWTYwELcKWlK0uWM", 893285956)) != null) {
            this.placersTest(var2);
         } else if (System.getProperty(S.d("3x+z5uTm87Wsvk/6J9y5u88OQ2FI5ZW4Fu10dQYV86ig0pGzuLk=", -1095634811)) != null) {
            this.fireballTest(var2);
         } else if (System.getProperty(S.d("7UgrlqOqZ/6dows0s9GWQpj+QeHRtWGIMlWxeQ/pyiP2JA==", 127195320)) != null) {
            this.fisherTest(var2);
         } else if (System.getProperty(S.d("U37v6pngSlOMEcUmchCpIFRdMBmV3sHvvJXYQeJ9", -1845605996)) != null) {
            this.swapTest(var2);
         } else if (System.getProperty(S.d("kVURT0y2Pc95iIzrOunad3UPyFYv1sXM0q9qn38f", 95503427)) != null) {
            this.demoTest(var2);
         } else if (this.page == -1 && this.ticks < 80) {
            String var24 = System.getProperty(S.d("F0GbIHyaYr0h7fUcWZDqsJ96DBRT+T1xQ15kFn0e", -1698411424));
            if (var24 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().guiFontProp().set(var24);
               Snowy.instance.getGuiConfig().listFontProp().set(var24);
               Snowy.instance.getGuiConfig().noticeFontProp().set(var24);
            }

            String var27 = System.getProperty(S.d("Tncim/Aw8tjACTUbmElTZNyeVWXdwXOiQjLumw==", -1436249509));
            if (var27 != null && this.ticks == 1) {
               for (Tab var33 : ClickGui.allTabs()) {
                  for (Tab.Module var38 : var33.modules) {
                     for (Tab.Section var10 : var38.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Mode
                              && S.d("FlxTKt3z0DdUAKkcjFiQg0P+3SFo1zTS", 1035643751).equals(((Setting.Mode)var12).property().getName())) {
                              ((Setting.Mode)var12).choose(var27);
                           }
                        }
                     }
                  }
               }
            }

            String var30 = System.getProperty(S.d("RQNFpqEsalvkXfa7EoabV1mHz1TXgoKJmSEeLoUC2cQ=", -986987686));
            if (var30 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().themeProp().set(var30);
            }

            if (System.getProperty(S.d("0tt0lAEBRj3Ni9OMHc5E8wKAshLJQVMcg1ABb/Rgxp1hDw==", 355404750)) != null && this.ticks == 1) {
               s var34 = Snowy.instance.getBedESP();
               var34.panelProp().set(true);
               var34.themeColourProp().set(false);
               var34.bedFillProp().set(true);
               var34.bedOutlineProp().set(true);
            }
         } else {
            String[][] var3 = this.pages();
            int var4 = Integer.getInteger(S.d("UBn9CuT+SPr7kawc5UdT7Rcum8HeS+tz/e6bytN6IC0MMg==", -400547070), 0);
            boolean var5 = var4 > 0 && this.page >= 0 && var3[this.page].length > 2 && S.d("cgJ/STq8", -77039197).equals(var3[this.page][2]);
            if (var5 && this.ticks >= 10 && (this.ticks - 10) % 3 == 0 && (this.ticks - 10) / 3 < var4) {
               C_51413985.m_82944719(
                  var2.f_25803373,
                  String.format(S.d("Tgk5UOnhqTzP+FXOf998zmh9iJA+mA3N/yFegA==", -1777366229), (this.ticks - 10) / 3),
                  var2.f_31800787,
                  var2.f_74192110,
                  var2.m_17688331()
               );
            }

            if (this.page >= 0 && this.ticks == 25) {
               String var6 = var3[this.page].length > 2
                  ? String.format(
                     S.d("t9SiOht1vV06weqqopvmQon3doNyzoQ+oibcjLrLiG19VKDD", -783290389),
                     this.page,
                     var3[this.page][1].replaceAll(S.d("e1HeZuaD8Jy81AQw7hsWbKGZCXeIFxUe", 605451675), ""),
                     var3[this.page][2]
                  )
                  : S.d("okLA8V4fYJVhiMyTampLTEjAFeg=", 1459389652) + this.page + S.d("AvH/om+v1qs=", -1569732266);
               C_51413985.m_82944719(var2.f_25803373, var6, var2.f_31800787, var2.f_74192110, var2.m_17688331());
            }

            if (this.page == -1 || this.ticks >= (var5 ? 12 + var4 * 3 : 30)) {
               this.page++;
               this.ticks = 0;
               if (this.page >= var3.length) {
                  var2.m_12353564();
                  return;
               }

               if (S.d("L3GsA2xkkbBFcg==", -1570274121).equals(var3[this.page][0])) {
                  var2.m_52715402(new C_85740840() {
                     public void m_93956703(int var1, int var2x, float var3x) {
                        m_57734177(0, 0, this.f_05230747, this.f_07021018, -15330768);
                        C_23014920 var4x = Snowy.instance.getGuiConfig().guiFont();
                        String[] var5x = Draw.iconModules();
                        byte var6 = 6;
                        int var7 = this.f_05230747 / var6;
                        byte var8 = 34;

                        for (int var9 = 0; var9 < var5x.length; var9++) {
                           int var10 = var9 % var6 * var7 + 10;
                           int var11 = var9 / var6 * var8 + 8;
                           Draw.icon(Draw.moduleIcon(var5x[var9]), var10, var11, 18.0F, -34120);
                           var4x.m_72964882(var5x[var9], var10 + 24, var11 + 5, -1);
                        }
                     }
                  });
                  return;
               }

               if (S.d("q6pBJ0oAmitIlehXaFAZfIIP", 1669405929).equals(var3[this.page][0])) {
                  var2.m_52715402(new BedPanelEditor(null));
                  return;
               }

               if (S.d("7j3MGgDv", -2043303212).equals(var3[this.page][0])) {
                  var2.m_52715402(null);

                  for (Tab var7 : ClickGui.allTabs()) {
                     for (Tab.Module var9 : var7.modules) {
                        if (S.d("2tpSXGyS6rVpRFDhLqdPbuV3HPgX9FTJ", -1994074505).equals(var9.name) && var9.setter != null) {
                           var9.setter.set(!var9.getter.get());
                        }
                     }
                  }

                  Snowy.instance.getAnticheat().samplePopup();
                  return;
               }

               ModernGui.showPage(var3[this.page][0], var3[this.page][1]);
               if (var3[this.page].length > 2) {
                  if (S.d("L+MFeWfq", 2108867829).equals(var3[this.page][2])) {
                     ModernGui.scrollToEnd(var3[this.page][1]);
                  } else {
                     ModernGui.scrollToTop(var3[this.page][1]);
                  }
               }

               if (S.d("rM/MjfRz", 970847130).equals(var3[this.page][1])
                  && System.getProperty(S.d("AIFRSOLhRBYeAc4uNezk3UseSXhl+/lz+8F9h93ziw6Ybg==", 2064119629)) == null) {
                  ModernGui.scrollToEnd(S.d("BU3RWYKj", -430987694));
               }

               if (S.d("FS+vVye4fiCij8mouu0Ov/s78C1ANg==", 958437461).equals(var3[this.page][1])) {
                  ModernGui.menuToOpen = S.d("BFYdSJk6NnGmF2go", -1933956712);
               }

               var2.m_52715402(new ModernGui());
               Mouse.setCursorPosition(var2.f_31800787 - 4, var2.f_74192110 - 4);
            }
         }
      }
   }
}
