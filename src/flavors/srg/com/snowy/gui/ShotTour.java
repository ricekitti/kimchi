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
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_21;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_2o;
import com.snowy.z.Recovered_2s;
import com.snowy.z.Recovered_3i;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_41;
import com.snowy.z.b;
import com.snowy.z.f;
import com.snowy.z.n;
import com.snowy.z.o;
import com.snowy.z.s;
import com.snowy.z.t;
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
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ScreenShotHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.WorldSettings.GameType;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ShotTour {
   private static final String[][] FEW_PAGES = new String[][]{
      {S.d("xbHt743UNpWM1Oe7", -1796126922), S.d("+fj/tgh7/f0eCjcsTyC/Ik9T", -533173094)},
      {S.d("UHSClJ4+106O4cWR", 970835972), S.d("IeyJ6XHuO+ut2//wdghNscq8MfkAcrEDVI8=", -1669529415)},
      {S.d("5zSUnxjEtcaS6/J6", 532923125), S.d("uuRPrDTwkRb6LhP/wLmxNXpLBGku6LlQM5Q=", 1444132830)},
      {S.d("7K3b5LuWtgvaBMhf", -949191555), null},
      {S.d("uP8XibwPoyVZgLBQJ0Pvc975", -243029675), S.d("dGD6OyYM", 1822463593)},
      {S.d("2Wp+70Q2rbDIIfZJ9Oc=", -174422002), S.d("DwHZK622MgGUQxjAosxnftB3RME+zQ==", -1493376671)},
      {S.d("9Dtt2kcO", -427570032), null}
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
   private Entity profTarget;
   private final StringBuilder b2Log = new StringBuilder();
   private final StringBuilder bwLog = new StringBuilder();
   private ModernGui bwGui;
   private final StringBuilder ckLog = new StringBuilder();
   private GuiInventory ckInv;
   private int ckLast = -1;
   private final StringBuilder ckTaken = new StringBuilder();
   private final StringBuilder vcLog = new StringBuilder();
   private final StringBuilder modeLog = new StringBuilder();
   private ModernGui modeGui;
   private final StringBuilder velLog = new StringBuilder();
   private InboundPackets.Hold velHold;
   private final StringBuilder wallLog = new StringBuilder();
   private EntityOtherPlayerMP wallEnemy;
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
   private BlockPos judgeSpot;
   private Map<BlockPos, Boolean> judgeSeen = new HashMap<>();
   private int judgeOk;
   private int judgeBad;
   private Vec3 judgeEye;
   private int judgeNextBad;
   private int safeStops;
   private int wirePlaced;
   private int wireTurned;
   private int wireMisses;
   private int wireSame;
   private int wireRestored;
   private int judgeSame;
   private MovingObjectPosition judgeHit;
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
         if (System.getProperty(S.d("QTUYclbUelM8PXCQHUnjc2a78fcn59TZc3ybOg==", -1630472665)) == null) {
            this.PAGES = FEW_PAGES;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = System.getProperty(S.d("LBE9gT/yQNLp7atCN34NA6CILuHb4waobAb6ZRuK", 990746520));
            List var3 = var2 == null ? null : Arrays.asList(var2.split(S.d("JFE=", -1071975565)));

            for (Tab var5 : ClickGui.allTabs()) {
               if (!var5.aggregate) {
                  for (Tab.Module var7 : var5.modules) {
                     if (var3 == null || var3.contains(var7.name)) {
                        var1.add(new String[]{var5.title, var7.name, S.d("+aN7m0U4", -1412520579)});
                        var1.add(new String[]{var5.title, var7.name, S.d("fWnU6wLH", 2113398852)});
                     }
                  }
               }
            }

            if (S.d("S5ZKCrCNs4/pJKFh", 828946913).equals(var2)) {
               var1.add(new String[]{S.d("AoOSaqNY8zcx58zIw0McUNcK", -1586786381), null});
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
                     if (var60 instanceof Setting.Toggle && S.d("gvfLVfb+o4VOURo61JM=", 1578840228).equals(((Setting.Toggle)var60).property().getName())) {
                        ((Setting.Toggle)var60).property().set(false);
                     }
                  }
               }
            }
         }

         var1.field_71474_y.field_74350_i = 260;
         var1.field_71474_y.field_74352_v = false;
         var1.field_71474_y.field_82881_y = false;

         for (Mod var33 : Mods.all()) {
            var33.enabledProp().set(false);
         }

         for (Tab.Module var34 : ClickGui.switchableModules()) {
            if (var34.setter != null) {
               var34.setter.set(false);
            }
         }

         String var28 = System.getProperty(S.d("eHP1fxaiECT9YpPASRPH2auCFdUyro3QpxAerJpd", -997947143));
         if (var28 != null) {
            EntityPlayerSP var35 = var1.field_71439_g;
            var35.func_71165_d(S.d("QWV56HP9E395/tsXxpXiNjCPKUEbqeTfetTTdw17a220xLEMJq5/hRajhAxJ0e24Kj8UaYRSXbQ1rQ==", 451585969));
            int var39 = Integer.parseInt(var28);

            for (int var45 = 0; var45 < var39; var45++) {
               double var51 = var45 % 12 - 6;
               double var58 = var45 / 12 - 4;
               var35.func_71165_d(
                  String.format(
                     Locale.ENGLISH,
                     S.d(
                        "qJ0RxZGoQVmxokI4Wy/UuHecSS3W7lnNYTqn3uezyl9gy3jWemK6pc7wkVoU5h9bGlnIQWIaGG5GLBc7S5h+cnRyayiHBkSjuW5DTvy8Jl3UOCsvSTpn2iHFiHkz/yz5+of+tnALWHrPHVSJ3MDgXxNMJSeMXRFeB45PtxTBiCflOdsDSGM=",
                        -1043608473
                     ),
                     var51,
                     var58,
                     var45
                  )
               );
            }
         }
      } else {
         String var2 = System.getProperty(S.d("vgxp7jgkdP8hu2zERoo8N8YDoQPVffQ26YQK5bS/L4fIvA==", -298596816));
         if (var2 != null && this.ticks == 30) {
            this.profCrowd(var1, S.d("MV52/w==", -1125560009).equals(var2));
         }

         if (System.getProperty(S.d("92oZiZnUBIwp9yR+ykK8ZcuZ8DazXD9SCkL4IA==", 2110965267)) != null && this.ticks == 32) {
            String[] var3 = new String[]{
               S.d("ojkckedtrn0e7w==", -77449633),
               S.d("Z0cfBqrgGOXQYGVWW2NpqQ==", 986098465),
               S.d("Csj7mu/hOGWYc0ME4EOPY+4e", -347361079),
               S.d("8HKZmF7Ej0M/lLxYGHFxqUNBGNhZW+X+", -1842029150),
               S.d("ymeOCSD6fcmNl5CAGAMWeg==", 1853426592),
               S.d("Hd03WNoCjMQH3Ojl", 1052425307),
               S.d("63C3UrSlx2FAbT/Bcmsfh9Zq", -986137708),
               S.d("oKnS97qWTDFA+K7y", -2143160191),
               S.d("vLsS5gCV3zl/W2DTqe5GXUVNPHQ=", -1294076861),
               S.d("O+6hOiqG+e4eCn0F", 1094582206),
               S.d("TeSWayOf9eRBSmFgYMjkzo4T3Xk=", 1419831072),
               S.d("ZA/08ddq9ktIEUnHOVl/pCUP", 527215501),
               S.d("JeE/yhMepfBt45wkXef5p/vUlW1smA==", 1745479068),
               S.d("NMzyoUCTp5lw6MNmWUMj5M0MPw1MgA==", -1442598285),
               S.d("kAkF0bf0afac1zFk", 1687395414),
               S.d("DFP4hOdBkSpRSmgk2HqwYsuoErrp/FaUHhk=", -538165546),
               S.d("WWmde1Nh/e66OAeDezW69caoPYM=", 1531024285),
               S.d("B+b0T5LCMUr/LHEp/xPQDuu2vIOoKQ==", -1557895032),
               S.d("KHw9N6ApUD9agKSn0wE=", 1048289675),
               S.d("KLv56RH1aBhFybdz7bg=", -664442550),
               S.d("0tmpKGjWCHWvLw==", 318837884),
               S.d("O9w+EzCr4hqadB+zwtzcmX5Co6bxIQ==", 1042813375),
               S.d("5dtsFDla6CpCXLESmFIU7At1d90=", -1154899779),
               S.d("zJlxQHrh6n+Vx/kMrUeP6f5B", 985043890),
               S.d("r1eHGHY+zpC0BHUUzCBtVuou", 1594595988),
               S.d("Dcyoc0QETYs6tzV/9juhV2zBiB0=", 32176034),
               S.d("sfkmgiu7N1Qm8NBQgu0Bo4X5Riw=", -66433509),
               S.d("NSbPlJikPvaxwLg96gVDA7FM", -800008478),
               S.d("c1ifB2wWfEkadk5gGFxq2+lerJo=", -1365088120),
               S.d("t6QtWgUJAYSNbH8Y", 1217136859),
               S.d("rxa6f5EabMlROj/lUXdh0Cpu", -893783350)
            };
            StringBuilder var4 = new StringBuilder();

            for (Tab var6 : ClickGui.allTabs()) {
               for (Tab.Module var8 : var6.modules) {
                  if (!skipped(var8.name, var3)) {
                     for (Tab.Section var10 : var8.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Toggle && S.d("L6DB/nH1JO1IALMqAhE=", 526788908).equals(((Setting.Toggle)var12).property().getName())) {
                              ((Setting.Toggle)var12).property().set(true);
                              var4.append(var8.name).append(S.d("3Gdpvg==", -520854611));
                           }
                        }
                     }
                  }
               }
            }

            for (Mod var46 : Mods.all()) {
               if (!skipped(var46.name, var3)) {
                  var46.enabledProp().set(true);
                  var4.append(var46.name).append(S.d("jI37iQ==", -391903807));
               }
            }

            this.profLog.append(S.d("UYQeDjAvopE=", -1476435994)).append(var4).append(System.lineSeparator());
         }

         if (var2 != null) {
            var1.field_71415_G = true;
            if (S.d("w7EpJw==", -1043828971).equals(var2) && this.ticks > 30 && this.ticks % 40 == 0 && this.profTarget != null) {
               Mods.onSend(new C02PacketUseEntity(this.profTarget, Action.ATTACK));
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
               .append(S.d("TXAVT3i4FUvnhustvMc=", 688515241))
               .append(System.getProperty(S.d("pnzPECUGx1y2i0SWwaNIYVQjwvHklYXwxw4vS2gHyhq8xA==", 1625973302), S.d("1t8=", -1957392954)))
               .append(' ');
            this.profLog
               .append(S.d("FLCJ80xHDT6HtQ==", 2078040907))
               .append(System.getProperty(S.d("BSGGmLusfRlmYaW+dEGxX9oll3A7IHokbt9uyClp", 2089207383), S.d("l10=", 1248194735)))
               .append(S.d("psIvxKSWy7GmPezpztv9wPvhg+Dmgh5XbGKhcz5chKM=", 1237543812))
               .append(var1.field_71441_e.field_72996_f.size())
               .append(System.lineSeparator());
            this.profLog
               .append(
                  S.d(
                     "I7jAxK515mvvKZVvjuK218sL6U7Ocg4kp0PfWzhnGOY4hDcAP0+Q8BiCxA8HFIdfF1Y1ufp5UJnkmnz4vKpYVOPNiiMSpGJaET7OIqWB3OrXPNsuIeAnTSVzqNL0QesNEsqpFmGmtd6OXQ13ClExa7kZGv2DKrNUn2G/FznR8Xd8qbmZVUZ6/MtlqMqVUOCZZCo=",
                     817793493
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
                        S.d("MQuYoN6k7FeBsfNsQUnmKnC+QLD/8xGYdcTStv8bWjbCoSU5X8FwzMYymApX3Jajt594s3XP8tI5Lj25aug=", 97944302),
                        (this.ticks - 60) / 20,
                        Minecraft.func_175610_ah(),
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
                  .append(S.d("VzVfz9wcI6VdkSIni8Sf1ABsVfON8BgAtGuSnDLTF1VdQR7lD/dOtSMgogWwF4Psytxr5EIsQXbnKA==", -1332434285))
                  .append(System.lineSeparator());
               this.profLog
                  .append(
                     S.d(
                        "KBCObAlEr5dSAA1fym7rqyA2cRVGQ+wi5/lnh8943T95XSd/gPDyigG06lUfW/TFY/F74g7eBlQA7yJemrJLF+4l1V33FtvUtrUEwYdGfz9q+jQ4XnVd7oUctBkVBA==",
                        1648468667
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
                           S.d("NM0TIHxwWrRlfidGm3qfx+pXmkg8D+GZnbMjyad6be9Cq4BI3ZDqkomm18k=", -941120884), var42.getKey(), var48[2], var52, var59, var62
                        )
                     );
               }

               this.profLog
                  .append(System.lineSeparator())
                  .append(
                     S.d("ZlJYk3MmSaj8heOAt0xr25lU/EgsAvl1+GKqxKrIesAnrWO520Ke8Mox23rkU2PMt8eWhNKibfc+cjoXA0ZNKjCHE1vKs9g/npFCljDreiDh4Y9PfQGslw+m", -990556319)
                  )
                  .append(System.lineSeparator());
               this.profLog
                  .append(S.d("M9Eca5JcAOF+1ocAFDRTeRHWbNWoUdk+chKUJyef5ZazmR1lY1ol9NZ8pC3Nk6IuYMb8Q9OPUlJjC3HbhjU=", 701966793))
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
                           S.d("Mvy+scUMNOJq7RevIe0QoY+yhLORm0MNBSMMVMHwu4WK4Q==", 1595822994),
                           var53.getKey(),
                           var56[2],
                           var56[0] / 1000000.0,
                           var56[1] / 1048576.0
                        )
                     );
               }

               try {
                  Files.write(
                     new File(var1.field_71412_D, S.d("UyGDr6Sv97dOss05HmwI3g==", 193023689)).toPath(),
                     this.profLog.toString().getBytes(S.d("Unt1RlBdxVG8Ew==", 541740295))
                  );
               } catch (IOException var24) {
               }

               var1.func_71400_g();
            }
         }
      }
   }

   private void profCrowd(Minecraft var1, boolean var2) {
      EntityPlayerSP var3 = var1.field_71439_g;
      var3.func_71165_d(S.d("GZRhFyYpStw22V/UYIfbHpJfhcEoBA==", 169977740));
      var3.func_71165_d(S.d("U1R+7AsRL0nMR2YIUPcV9WoMcIchaI78FuaARwHygIthIZ4kM45fFokkqIPYfg==", 868289785));
      var3.field_71071_by.field_70461_c = 0;
      EntityOtherPlayerMP var4 = null;

      try {
         Field var5 = NetHandlerPlayClient.class.getDeclaredField(S.d("KIqlysQRweZCxU5cbezzGJD/tKmArlf6rxQ=", -59580833));
         var5.setAccessible(true);
         Map var6 = (Map)var5.get(var1.func_147114_u());

         for (int var7 = 0; var7 < 16; var7++) {
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("fr6L0cQtu/n1Qg==", -1221719682) + var7);
            var6.put(var8.getId(), new NetworkPlayerInfo(var8));
            EntityOtherPlayerMP var9 = new EntityOtherPlayerMP(var1.field_71441_e, var8);
            double var10 = var7 * Math.PI * 2.0 / 16.0;
            double var12 = 4.0 + var7 % 4 * 2.0;
            var9.func_70080_a(
               var3.field_70165_t + Math.cos(var10) * var12, var3.field_70163_u, var3.field_70161_v + Math.sin(var10) * var12, var7 * 22.5F, 0.0F
            );
            var9.func_70062_b(0, new ItemStack(Items.field_151048_u));
            var9.func_70062_b(1, new ItemStack(Items.field_151167_ab));
            var9.func_70062_b(3, new ItemStack(Items.field_151030_Z));
            var9.func_70062_b(4, new ItemStack(Items.field_151161_ac));
            var9.func_70606_j(4.0F + var7);
            var1.field_71441_e.func_73027_a(-5000 - var7, var9);
            if (var4 == null) {
               var4 = var9;
               this.profTarget = var9;
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }

      Item[] var15 = new Item[]{Items.field_151045_i, Items.field_151166_bC, Items.field_151043_k, Items.field_151042_j, Items.field_151055_y};

      for (int var16 = 0; var16 < 30; var16++) {
         EntityItem var18 = new EntityItem(
            var1.field_71441_e,
            var3.field_70165_t + var16 % 6 * 1.3 - 3.0,
            var3.field_70163_u + 0.1,
            var3.field_70161_v + var16 / 6 * 1.3 + 2.0,
            new ItemStack(var15[var16 % var15.length], 1 + var16 % 5)
         );
         var18.func_174871_r();
         var1.field_71441_e.func_73027_a(-5100 - var16, var18);
      }

      if (var2) {
         for (Mod var19 : Mods.all()) {
            String var20 = var19.name;
            if (S.d("6RP+TL+q", -943876991).equals(var20)
               || S.d("KbyE3z7JZUgQOA==", -1675000526).equals(var20)
               || S.d("KDAvbpGSP0C0Y7/BZBeDuw==", -851871797).equals(var20)
               || S.d("iRUTSxMNLS8fqnCzEbo2sgMF", -1946004275).equals(var20)
               || S.d("74YZSUMXZuRzeZEnI2UC8IVe9mg=", -217833974).equals(var20)) {
               var19.enabledProp().set(true);
            }
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
         setOpt(S.d("sTxmVXW40Jg1sNRa0ybnS3bU", -325855597), S.d("O4RYobXLEAae6PMFB1kGFf6F", -702672982), true);
         Snowy.instance.getNickHider().enabledProp().set(true);
         if (var4 != null) {
            Mods.onSend(new C02PacketUseEntity(var4, Action.ATTACK));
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
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 == 20) {
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var2.func_71165_d(S.d("zxRBkyLbXm0xtW7zOWRwgfT4PwqLrA==", 846124488));
         var2.func_71165_d(S.d("7NkLQav48kk3lQ2bBmtGZLjA", -676645668));
         var2.func_71165_d(S.d("TuWPmq16+jD+QFCXTowaCIWsG2+h73rVvThvHROVF3Y=", 1537033353));
         var2.func_71165_d(
            String.format(
               S.d("Wh+N+qAYv+dnHSMpRX25yZwfzSg3VtWhYv1ZbSIQNEcffYK0NSAvDKAkeWbwPEBctXan/QKV", 1200546667),
               this.clutchX - 8,
               this.clutchZ - 8,
               this.clutchX + 8,
               this.clutchZ + 8
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("elDg/0K+rEdg4oVfjeAu3BHKh1O6+h0ltrXD9Eyq4lod/66gNNZVmajfCV9NJ5vmTsFXGbVy6puLPQ==", 1504182456),
               this.clutchX,
               this.clutchZ - 5,
               this.clutchX,
               this.clutchZ + 5
            )
         );
      }

      boolean var4 = S.d("+C+WTNVYV+opxykybSonBA==", -1245452082)
         .equals(System.getProperty(S.d("dMqHOdKxVnbZpNOgnFW6nE4VbWNMgCiOffRS/wTgEhtcmg==", 1283575008)));
      boolean var5 = var4 || S.d("24TJ6HrFfRM=", -108434620).equals(System.getProperty(S.d("zR8BBY5FHMW8hSdNQoUurRfMvgCKPLoiCxQmEiUpzEtXJg==", -253995974)));
      if (var4 && var3 >= 60 && var3 < 100) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), true);
      } else if (var4 && var3 == 100) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), false);
      }

      if (var3 == 40) {
         var2.func_71165_d(
            String.format(
               S.d("1V3xsoB4/GsQl0dbD9BRvIrxQDcN8xkjyVvZ/k63RBmLpPDZ9lVwEgukTkM=", 1126313460),
               this.clutchX,
               this.clutchZ,
               var5 ? S.d("fQGKNfOqzGXzdA==", -1446311616) : S.d("XOjSrz2nQiiPdxHD", -2074282135)
            )
         );
         var2.field_71075_bZ.field_75100_b = false;
         var2.func_71165_d(S.d("62mQh2Xn0CUwQrvxlw8jhKZsR22Yx6gA20F8WKAERuI=", -1891762073));
      }

      if (var5) {
         if (var3 == 60) {
            var1.func_147108_a(null);
            KeyBinding.func_74510_a(var1.field_71474_y.field_74368_y.func_151463_i(), true);
         }

         if (var3 == 100) {
            KeyBinding.func_74510_a(var1.field_71474_y.field_74368_y.func_151463_i(), false);
         }
      }

      boolean var6 = S.d("UBIht+3W", -254583060).equals(System.getProperty(S.d("rjt2IB156LwTU7GJ3foN6ilZw/jKOwTGSUi89MobwMPeYg==", -280156934)));
      String var7 = System.getProperty(S.d("D3+dtPELoSyK7pdtOV5hHpkAGJIwxAaIYUk=", 1323134075));
      if (var7 != null && var3 == 58) {
         double var8 = Double.parseDouble(var7.split(S.d("N90=", 1742560309))[0]);
         var2.func_70107_b(var8 < 0.0 ? this.clutchX - 0.29 : this.clutchX + 1.29, var2.field_70163_u, var2.field_70161_v);
      }

      if (var7 != null && var3 == 60) {
         String[] var15 = var7.split(S.d("21c=", -188084105));
         var1.func_147108_a(null);
         var2.field_70159_w = Double.parseDouble(var15[0]);
         var2.field_70181_x = Double.parseDouble(var15[1]);
         var2.field_70179_y = 0.0;
         if (System.getProperty(S.d("DDkIaUo2Gi9tbnIuyhbOxcUJzPxNLhLfnM5dBgw5MCNo/FEyXNE=", 215411460)) == null) {
            var2.field_70737_aN = var2.field_70738_aO = 10;
         }

         this.clutchLog.append(S.d("wY+2WmMaO0ys7xDObqY3ufHqacU=", -1549741250)).append(var7).append(System.lineSeparator());
      }

      if (var7 != null) {
         var6 = false;
      }

      if (var3 >= 40 && var3 <= 60) {
         var2.field_71075_bZ.field_75100_b = false;
      }

      if (var3 == 60 && var7 == null && !var5) {
         var1.func_147108_a(null);
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), true);
         if (var6) {
            var2.func_70031_b(true);
         }
      }

      if (var7 == null && !var5 && var3 == (var6 ? 62 : 60)) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), true);
      }

      if (var3 == (var6 ? 66 : 64)) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), false);
      }

      if (var6 && var3 >= 60 && var3 < 80) {
         var2.func_70031_b(true);
      }

      if (var3 == (var6 ? 80 : 68)) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), false);
      }

      if (var3 >= 58 && var3 <= 110) {
         b var16 = Snowy.instance.getClutchAssist();

         String var9;
         try {
            Method var10 = var16.getClass().getDeclaredMethod(S.d("pm4r0K6aKIgGwpKgYNT8oQ==", 904580380), Minecraft.class);
            var10.setAccessible(true);
            var9 = S.d("5e6jAKn9GdxyrA==", -616887733)
               + !Claims.blocked(var16, Claims.Resource.LOOK)
               + S.d("XGGkcrLg8CnIYsVK", 231092290)
               + !Claims.blocked(var16, Claims.Resource.SLOT)
               + S.d("CGm+f7+bxeomNA3gFkcYTKuuWZ8=", 1364832143)
               + var10.invoke(var16, var1)
               + S.d("8JqLGf9p++bg5fin7sV+fVxQs9Cyxw==", 1849492732)
               + field(var16, S.d("AqkcpkqG2P8ZiqVBsDBauFx1", -24086234));
         } catch (Exception var14) {
            var9 = var14.toString();
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "uPZl9znWc4ehQfTgbGG5QcuNCvffhFThi/XdaIRcH4+1izLp75DjQRUUAYhsWZNIHWHQTq5BjUHiiJ4zKj6iPrjNtVZ3yuD8pEtLrhZ4UTt1y6cvzmGaOkaAx/DsQp00LKvcJ/bgWaKV8KExZXR/uR2IqjNXNmK4Y+zx+0lpaMaoji5h",
                     755113479
                  ),
                  var3,
                  var2.field_70165_t,
                  var2.field_70163_u,
                  var2.field_70161_v,
                  var2.field_70181_x,
                  var2.field_70122_E,
                  var2.func_70694_bm() == null ? S.d("oqs=", 889934484) : var2.func_70694_bm().func_82833_r(),
                  b.placedThisTick(),
                  var9
               )
            );
      }

      if (var3 == 110) {
         StringBuilder var17 = new StringBuilder();

         for (int var18 = this.clutchX - 3; var18 <= this.clutchX + 3; var18++) {
            for (int var19 = 30; var19 <= 42; var19++) {
               for (int var11 = this.clutchZ - 6; var11 <= this.clutchZ + 6; var11++) {
                  Block var12 = var1.field_71441_e.func_180495_p(new BlockPos(var18, var19, var11)).func_177230_c();
                  if (var12 == Blocks.field_150325_L) {
                     var17.append(var18).append(',').append(var19).append(',').append(var11).append(' ');
                  }
               }
            }
         }

         this.clutchLog
            .append(S.d("Ba73AGNyt4NJecGWOm08pA96vUVJMxKPr6t4krN1b5g=", -110970307))
            .append(var17)
            .append(S.d("wTDyLA==", -1516917210).replace(S.d("ypfM5g==", 888217818), System.lineSeparator()));
         this.clutchLog
            .append(
               String.format(
                  S.d("JEFIkDVATJR0XvkXnU7B4F5lb5noRDBFDjY5p2rfDISSif6Ije7pPSzUrX1CJo0FqPPEVDmYqdcxnSbSY/+umD7Miy15VFZAS34L39Fe", 519347252),
                  var2.field_70163_u
               )
            );
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "BCYnz15nkzuZ74nEsKfiGevKb5XGhkD2+HD/BWpNwIURA2Svt9eJacc5gWLK3+NePEYOrWNw1NMHPKDuVVCgcnq5tEzHfASZGsYQbmmjjgu0M3quMMx7NZXN9VWwrJsAcmLjKs5WQ1d6wp/Tz/CxM5KRsV3UZTwr35oABpg2ygUh//XlqCqloHbKPvrZwggJNKgoWrUzFZ8rjRGz4S1EGUG/fSgaAQTaJrBu7uHGewk=",
                     -2074788296
                  ),
                  t.placements(),
                  t.turnedAfterPlacement(),
                  t.serverMisses(),
                  t.sameLookAgain(),
                  t.restored()
               )
            );
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("U/QO0PTnHsZ5E9mi5U0Lrn7Yu7YG1BOicihpIMGYRmg=", 785317719), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
         );

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("DoKXeylMjn2aTBCGfc7DbpIU4d0=", 1209565052)).toPath(),
               this.clutchLog.toString().getBytes(S.d("sZTLU9gLcIqEQQ==", 1340137417))
            );
         } catch (IOException var13) {
         }

         if (System.getProperty(S.d("o/sSB8Y0zs7ZPtEJ14FtbHh6/w/CdDOJ29iqhwOVeds=", 2001966549)) == null) {
            var1.func_71400_g();
         }
      }
   }

   private void nukerTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         int var4 = MathHelper.func_76128_c(var2.field_70163_u);
         this.nukerY = var4;
         var2.func_71165_d(S.d("fcavDQEQkLtq5JXtKFwZHMFG/+ogUA==", -216621683));
         var2.func_71165_d(S.d("7bbfkN750yhVFYZloy7QoeG9", 1030741545));
         var2.func_71165_d(S.d("lP4yMOnbrLHFg8oHCxbZKM42g/Tits9rfaFQsWlY3GNjXwAMAQI1BIeJmowwla1sbB8buQ==", -883564524));
         var2.func_71165_d(S.d("vDn2ENpty3uGhMycMZeLfQB1StA4FNpAyverTIe4lBjBqg==", 549714036));
         var2.func_71165_d(
            String.format(
               S.d("V3cqSCyHETRGIBZupzx+mVG60BSJ1SHnSAwkIOfBddKlN42bXiYVz2GkgJ6r3k19u1CYIPz4D+Q=", -774868108),
               this.clutchX + 2,
               var4,
               this.clutchZ - 1,
               this.clutchX + 4,
               var4 + 1,
               this.clutchZ + 2
            )
         );
         var2.func_71165_d(
            String.format(S.d("eAMA4C8f05X+xxT5NVtyzVSwU5WGt5usoEVZ1P00YU+RhRTKXL7JZDfDNWnbxXJN", -346869218), this.clutchX + 3, var4, this.clutchZ)
         );
         var2.func_71165_d(
            String.format(S.d("8ZuRkOPvIHICuAVBZhcaenxTPxp25elBxIkiQ1kXUt/bBaKgThOPD4G9PZ5oHtpV", -1760487823), this.clutchX + 3, var4, this.clutchZ + 1)
         );
      }

      if (var3 == 40) {
         Snowy.instance.getBedNuker().enabledProp().set(true);
      }

      if (var3 >= 38 && var3 <= 160 && var3 % 2 == 0) {
         int var12 = this.nukerY;
         BlockPos var5 = new BlockPos(this.clutchX + 3, var12, this.clutchZ);
         int var6 = 0;

         for (int var7 = this.clutchX + 2; var7 <= this.clutchX + 4; var7++) {
            for (int var8 = var12; var8 <= var12 + 1; var8++) {
               for (int var9 = this.clutchZ - 1; var9 <= this.clutchZ + 2; var9++) {
                  if (var1.field_71441_e.func_180495_p(new BlockPos(var7, var8, var9)).func_177230_c() == Blocks.field_150325_L) {
                     var6++;
                  }
               }
            }
         }

         String var13 = S.d("t/o=", 125032720);

         try {
            EntityPlayerMP var15 = var1.func_71401_C().func_71203_ab().func_177451_a(var2.func_110124_au());
            var13 = var15.func_70694_bm() == null ? S.d("mXQ=", 1670668773) : var15.func_70694_bm().func_82833_r();
         } catch (Exception var11) {
            var13 = S.d("PYUDNPCq5Iw=", 564259163) + var11;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "eqOL1HqUYyQ7ebLvgz0pizjxQKw6flF99fCI6/G9zS2YHY/YjU4MDk6Y0eaC0ahrK9EhSyWcdXduHfZNzh6++xyevQmk7/O3me7XbXncL1ftw+joZIp3+oHpVFvtqllmsYHaz77sZ2uhije7BwehOllqqqjw6+/4ecXVRX7Aebun+pHuKNEIeg==",
                     -659179189
                  ),
                  var3,
                  var12,
                  var2.field_70165_t,
                  var2.field_70163_u,
                  var2.field_70161_v,
                  var1.field_71441_e.func_180495_p(var5).func_177230_c().func_149732_F(),
                  var6,
                  var2.func_70694_bm() == null ? S.d("sZE=", 1919737249) : var2.func_70694_bm().func_82833_r(),
                  var13
               )
            );
      }

      if (var3 == 200) {
         try {
            Files.write(
               new File(var1.field_71412_D, S.d("z4O4LePvD3HkunEGtoKfkfk1", -296784518)).toPath(),
               this.clutchLog.toString().getBytes(S.d("2rkaI6MoRFf+AQ==", -951956822))
            );
         } catch (IOException var10) {
         }

         var1.func_71400_g();
      }
   }

   private void bedplatesTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = MathHelper.func_76128_c(var2.field_70165_t) + 7;
         var5 = this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var6 = this.nukerY = 60;
         var2.func_71165_d(S.d("IlNrXy9KO3m26YkP39c49OaHaQGXRw==", 1789933009));
         var2.func_71165_d(
            String.format(
               S.d("3m1+k1xbX/dniiM29xF7N03ByLJPN+t0Z9Mc2BhE4wWzOo6dm1OnuLL6TZHenIdQ8wA6cuj6", 1998022850),
               var4 - 6,
               var6,
               var5 - 4,
               var4 + 4,
               var6 + 5,
               var5 + 4
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("a4hEc8IOD+NJ5z0jDTTRs5tmMSTX2vpCjg4Y57VHtr8bSAPyBm1W5p0HVU/GukaYdC4XZpNZu3urjg==", -1932414620),
               var4 - 6,
               var6 - 1,
               var5 - 4,
               var4 + 4,
               var6 - 1,
               var5 + 4
            )
         );
         var2.func_71165_d(String.format(S.d("rvwK/KST6Lr2JEdUdlYBsAAYFjcLOeeMLF8Si/lHsRj0czKJgWHzn+zla1cHtojD", -315862561), var4, var6, var5));
         var2.func_71165_d(String.format(S.d("oGW9b4mHguFG/LPLuRATvjeqEZ61DzLhTrfjsI0QnTtv0mt5WKPFBJWLhwmFqduY", -1066725143), var4, var6, var5 + 1));
         var2.func_71165_d(String.format(S.d("bje2OuMXEx0MEsh+A96nM8X1BpAkHP2zVdB4keBDSLIgW3dFlVRPMlaS9w80xdgXAoIuuw==", -1630955116), var4, var6 + 1, var5));
         var2.func_71165_d(String.format(S.d("hLMcunAUshb6lN+Pl46tlgy3BhSv+EjrjAn1njgLmkEXTG/IlPyTIwet6lfJb+LlZ+kzWQ==", -993514629), var4, var6 + 1, var5 + 1));
         var2.func_71165_d(
            String.format(S.d("dwc3VK20JWtyZT3XcZPhLCcNlf06gKpOGLF+Ysg85P9uImOsW+YjkrH0hyMgLodjv/MH39IlLu4=", -1852863392), var4 - 1, var6, var5, 0)
         );
         var2.func_71165_d(
            String.format(S.d("EZTfWVhzhhWaBW3kvC8nYXAfatPCG5NDywhqGZ15T6aJmhXTRAMe0lJIQVsqykQ0aDqXTPkuAMk=", -1019452571), var4 + 1, var6, var5, 0)
         );
         var2.func_71165_d(
            String.format(S.d("7C12281jQoedJrm/8kDEI787HF86C77WIUrCF6Lp2NTMf3qHA29Tyoy5l91HF9xbFRrz1hRc37U=", -311695903), var4 - 1, var6, var5 + 1)
         );
         var2.func_71165_d(
            String.format(S.d("5Gm4GMFwntyqbDoMk3N+osHL4cKdR91efZ8SVi1JtUMh3FkuZXbasWNnC27kpLuJyjZRV+SY+AI=", -1904298602), var4 - 2, var6, var5, 0)
         );
         var2.func_71165_d(String.format(S.d("TBsxDFVGhjdYhYvVmCcvYkPbUBACVRZPrRDkoTNcr+zg6Szx4xoxjmwV0/09NAKGXWr8qjST", -455362073), var4 + 1, var6, var5 + 1));
         var2.func_71165_d(String.format(S.d("ixgNF5JChbgnhKefjLaLlQmsgrox+aa+NWb5Vfx6W9nR4hSj1lqsYlstSNTM2qARgSsoDA==", 607282548), var4 - 5, var6, var5));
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
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D,
            S.d("42so9a5jVuFkeF9RTTBo8+JvD6ubt7cFqCP7swmIFkAVH57jYk0=", -1580551549),
            var1.field_71443_c,
            var1.field_71440_d,
            var1.func_147110_a()
         );
         var1.func_71400_g();
      }
   }

   private void visualsTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      var1.field_71474_y.field_82881_y = false;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         var5 = this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var6 = this.nukerY = 60;
         var2.func_71165_d(S.d("/kF4jEoL78MkhdWClp/NLPcxEr9bwQ==", -1162362852));
         var2.func_71165_d(S.d("Sxo8ayht7J0/kgdvrMITOgU4", -794020474));
         var2.func_71165_d(S.d("ZdlYuKrwI7IM/PWswTZg7Gob6zkwORTVFo3WXaktLfowhbejuoU7TsQIgDj8tQ==", -1772569254));
         var2.func_71165_d(S.d("k79lcQzotu0YOmmNF7bUJSQnIEIPKCgYTfgDIKUPFA8e/thNHGY=", -272724473));
         var2.func_71165_d(S.d("d9pAiRVJMhnKo123zI8Fn5i2LjAEBT7jVdwZCtdxay5eK4XPHUusZ7oiRo4=", -1582521893));
         var2.func_71165_d(
            String.format(
               S.d("VeLLeoS78myYGYvdQARf8T6iBrwWUE0svz4TTnXAmfY1pZE/i05eKH9kHQmfeNfUX6ENVPzn", 840067819),
               var4 - 3,
               var6,
               var5 - 6,
               var4 + 12,
               var6 + 5,
               var5 + 6
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("ilPaf0kLx+RQDOlgu4id924CRa+8PE2uQo2V/bhvjTNgLLhslV5LTos9Fpk5pEIrz5B66DBdzoH0xg==", -1736997533),
               var4 - 3,
               var6 - 1,
               var5 - 6,
               var4 + 12,
               var6 - 1,
               var5 + 6
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("cFAxnKAe8Xgku30rfLNFn27IK3VJyd5mcDBJ9sFIyOfaKDCUVhY9MFzNcxTmm+9MS4k3W+lgf3A/0A==", -1697975924),
               var4 + 6,
               var6,
               var5 + 1,
               var4 + 6,
               var6 + 2,
               var5 + 4
            )
         );
         var2.func_71165_d(String.format(S.d("7Az1ZzyPZUTPRtxtye8tjZck9BMyGhJPQd+G7CD5hxHKZVqRye5JBcpzVbuXW1l+dqc=", 606245144), var4, var6, var5));
      }

      if (var3 == 40) {
         for (Mod var8 : Mods.all()) {
            String var9 = var8.name;
            if (S.d("HlmL7YaM", 498850789).equals(var9)
               || S.d("QyiiGvkQ+F0EwA==", 803749140).equals(var9)
               || S.d("pk4zpU3uuLc4A96en06rnw==", 1198369777).equals(var9)
               || S.d("UFQUAJv+OLmIYBIWxcWC2qc4", -1582458394).equals(var9)
               || S.d("N6l0SdoJ0S3X6thdLcs0MKiEVnQ=", -785090010).equals(var9)
               || S.d("RDJQyRScKIo/23aTd6gq0A==", -148104796).equals(var9)) {
               var8.enabledProp().set(true);
            }
         }

         var2.field_71071_by.field_70461_c = 0;
         GameProfile[] var17 = new GameProfile[]{
            new GameProfile(UUID.randomUUID(), S.d("ly5dCPZfozWTmostr568f9NC9K76nB5wG4L2hxFQ5r8=", -2141758673)),
            new GameProfile(UUID.randomUUID(), S.d("2EIsnG0Cq0o9+RaR", -1896077893))
         };
         double[][] var19 = new double[][]{{var4 + 4.5, var5 + 0.5}, {var4 + 8.5, var5 + 2.5}};

         try {
            Field var21 = NetHandlerPlayClient.class.getDeclaredField(S.d("9YKp6LosapxJVqg3KXY8xdnCF5cuV1pbizo=", -514959030));
            var21.setAccessible(true);
            Map var10 = (Map)var21.get(var1.func_147114_u());

            for (int var11 = 0; var11 < var17.length; var11++) {
               var10.put(var17[var11].getId(), new NetworkPlayerInfo(var17[var11]));
               EntityOtherPlayerMP var12 = new EntityOtherPlayerMP(var1.field_71441_e, var17[var11]);
               var12.func_70080_a(var19[var11][0], var6, var19[var11][1], 90.0F, 0.0F);
               var12.field_70759_as = 90.0F;
               ItemStack var13 = new ItemStack(Items.field_151048_u);
               var13.func_77966_a(Enchantment.field_180314_l, 1);
               ItemStack var14 = new ItemStack(Items.field_151030_Z);
               var14.func_77966_a(Enchantment.field_180310_c, 1);
               var12.func_70062_b(0, var13);
               var12.func_70062_b(3, var14);
               var12.func_70606_j(var11 == 0 ? 13.0F : 20.0F);
               if (var11 == 1) {
                  var12.func_110149_m(6.0F);
               }

               var1.field_71441_e.func_73027_a(-4000 - var11, var12);
               if (var11 == 0) {
                  Mods.onSend(new C02PacketUseEntity(var12, Action.ATTACK));
               }
            }
         } catch (Exception var16) {
            var16.printStackTrace();
         }

         Item[] var22 = new Item[]{
            Items.field_151042_j,
            Items.field_151166_bC,
            Items.field_151043_k,
            Items.field_151045_i,
            Items.field_151153_ao,
            Items.field_151059_bz,
            Items.field_151079_bi,
            Item.func_150898_a(Blocks.field_150347_e)
         };

         for (int var23 = 0; var23 < var22.length; var23++) {
            double var24 = var23 < 4 ? 3.5 + var23 * 0.04 : 5.5;
            double var25 = var23 < 4 ? -1.5 + var23 * 0.04 : -2.0 - (var23 - 4) * 0.9;
            EntityItem var15 = new EntityItem(var1.field_71441_e, var4 + var24, var6 + 0.1, var5 + var25, new ItemStack(var22[var23], 2));
            var15.field_70159_w = var15.field_70181_x = var15.field_70179_y = 0.0;
            var1.field_71441_e.func_73027_a(-4100 - var23, var15);
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
      }

      if (var3 == 45) {
         setOpt(S.d("ChfwT7mt", -1649251926), S.d("GII3fEh9L+s=", 1567070210), S.d("7L4r2A==", -1852118977));
         setOpt(S.d("qW4ZtYSu", 1053031703), S.d("BLF8BKK+VHQrC/uMXZWRGArdJhM=", -772472809), S.d("EiN42GhjZM5zhQ==", -355616818));
         setOpt(S.d("8cNkqs7fPIw/nJu8dHjQk1uZ", 1296713063), S.d("7JLMRsEwfP47QhTI32TQduNXbiG3ftu7WCLSAg==", -809842682), true);
         setOpt(S.d("6TcS1lgymo4UKA==", 654039653), S.d("XvoEtE+qmLWFDAT58Bc=", 2035894465), 45);
         setOpt(S.d("rlBJIOGb/MUF476XojU+6Lr4aD0=", -1896119102), S.d("JKfZgge4EB2LGg==", 1662995970), S.d("VsytVifq98zfOs+t8t0=", -373787120));
         setOpt(S.d("+g4+O+e9FEcJJopQsZ4+nA==", -468472780), S.d("bJ8YbvcxbFHH/ztI3sFPcKJhS9rFZKliDaECzA==", -65182190), true);
         setOpt(S.d("0vtQgEUqP8/LqsuE2Wf8mA==", 1915588463), S.d("7MSj5GgOz83YCVdsWywQEPp5xsN88Rob2jg=", -860059323), true);
         setOpt(S.d("Rba5n+P/EkQv1ykl0YUTdg==", 888042326), S.d("5JuXwK+5FxUOSaoGq+Db7Ozt", 2001005342), true);
         setOpt(S.d("Mc8HobEnQ28hvsNJrqg2Jg==", -1995218835), S.d("thklPB9OsB41i8yG", -1999170855), true);
         setOpt(
            S.d("iHJchnRjWF6TzXQcSayTM3vl", 1894277643),
            S.d("0NfnDlzzqXE2ykMkXDC2t4zxu0P2386c7gdCzt2M2rk=", -1363645754),
            S.d("DTJS1LbxrXBnyYjyzM24lgyM", -642023331)
         );
      }

      if (var3 == 90) {
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D,
            S.d("CWujX+iJEVctotdyjESmUqfcaOUf7MsYimBu++GADiZK7g==", -94505604),
            var1.field_71443_c,
            var1.field_71440_d,
            var1.func_147110_a()
         );
         setOpt(S.d("QVoONXDY", 1573207057), S.d("W1tmvZfy1NI=", -1020247721), S.d("+2DhgR9qjic=", -1078712925));
         setOpt(S.d("hfI3gGv3", 1016697389), S.d("ITvWKbXdwZcgeES5pbAVomFYjXc=", -695025564), S.d("p/pfYhilyns=", 914469408));
         setOpt(S.d("0/pbAczqbGH2aldUPQ4EJblu", 839647661), S.d("5OvjvrceaQOXKGxdZW1CDp8lfLWUMh4+2ac4GA==", -500492816), false);
         setOpt(S.d("bGifNmHZ", 1928820452), S.d("HgaoVfRmM2Q=", -1071788475), false);
         setOpt(S.d("7Jmk2tP2xnakDQ==", -466812620), S.d("MPE7OubgdMQoa6mKaMI=", -1315082561), 0);
         setOpt(
            S.d("MLsxuYU4RtU5vBhd7rL+0+Lx", 1978545204), S.d("xK0lGYyqB5whh3TFM/cbzKXHMs5s4MrppX+vmHOBWfw=", -1181256494), S.d("yHPlOyzrtNujug==", 1231834306)
         );
         setOpt(S.d("jSq2sSz9I+mDk40mx5+ZyCNi", 2078022589), S.d("Dpzl5JpNVp6qfweClF3FvKt8", -446990364), S.d("XFNqUJ2TtVSvkBMD/is=", 1560330259));
         setOpt(S.d("a06AC8+ASLt6Zoa3TDso0ofS", -1266987661), S.d("Jsb0fRYy0qQ=", 1716145329), S.d("yzYhhpJAgXx4j0lhHRY=", 1930954961));
         setOpt(S.d("XrFvP05yh+KHKgfHB0HIhHNuBeQ=", 1797354530), S.d("VV/i7ewPG8Obtw==", 1281210879), S.d("sq2smJm6lJRBbQ==", -1092090703));
         setOpt(S.d("5MhtnB3rSg7CMxkPXdLV7w9M6U0=", 1138652107), S.d("zq9bGCfjlBA26GWIeRZolqE1J+C0slDNVwAEsQZTMcZCkpeJ", 898450112), 40);
         setOpt(S.d("emwgeoKPMNz5SR3XGCThDg==", -1203441673), S.d("lmTZ9NAts88=", 2107257885), false);

         for (Mod var20 : Mods.all()) {
            if (S.d("S2m5te3LWweiJL8AG1O8ZQ==", 1195331705).equals(var20.name)) {
               var20.enabledProp().set(false);
            }
         }

         var2.field_71071_by.field_70461_c = 0;
      }

      if (var3 == 110) {
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D,
            S.d("f/G9k18kKIkXwIpguleT7hrquHdgW4aASPAyejbXVtr7vs0k", -1044776856),
            var1.field_71443_c,
            var1.field_71440_d,
            var1.func_147110_a()
         );
         setOpt(S.d("eqyTypOuRs6VJxwJlCFDr2LT2ZM=", -487514802), S.d("/gm95P7xpf5mpw==", 2105933263), S.d("/stVhSeEkAX4lw==", -2019921799));
         setOpt(S.d("pm4IJZQlqggunTYDQRAIUxVX230=", 1671620257), S.d("LYAVTmlX+4hM/Rj/S/s6O+GxMhu65LEwpN23X12z8pd1W21y", -2126709222), 100);
         setOpt(S.d("KiHnFGhcDECHqw==", 1002347408), S.d("uDuwxcZAuoU=", -933667637), S.d("DMW6RQPWqCPptC5/cN9Y+Q==", -108519532));
         setOpt(S.d("swC9ZBrR", -1769917796), S.d("2OnsihdTa5c=", 948475341), S.d("M5agCu4Q", -980826770));
         setOpt(S.d("YB9ZFTCV", -466790691), S.d("WzD94LCZLn7SsiuUD+qR1U4rQ+A=", -1060605571), S.d("VPjzhceB2MPGAQ==", -1653849463));
         setOpt(S.d("fSJss/7t", 683460427), S.d("t65VOEcg4+M=", 149257125), true);
         var1.field_71439_g.field_70177_z = -60.0F;
         var2.field_71071_by.field_70461_c = 2;
      }

      if (var3 == 130) {
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D,
            S.d("3HloBOJ6iMQ4p6vBONFadRybeEOeOcaac0/vALgIwUd190dy", -425846182),
            var1.field_71443_c,
            var1.field_71440_d,
            var1.func_147110_a()
         );
         var1.func_71400_g();
      }
   }

   private void shot(Minecraft var1, String var2) {
      ScreenShotHelper.func_148259_a(var1.field_71412_D, var2, var1.field_71443_c, var1.field_71440_d, var1.func_147110_a());
   }

   private void batch2Test(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      EntityPlayerSP var3 = var1.field_71439_g;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.field_71474_y.field_82881_y = false;
            var4 = this.clutchX = MathHelper.func_76128_c(var3.field_70165_t);
            var5 = this.clutchZ = MathHelper.func_76128_c(var3.field_70161_v);
            var6 = this.nukerY = 60;
            var3.func_71165_d(S.d("nvydfZOrJhP5nRUQnFXl/SkqSZUioQ==", 1602011029));
            var3.func_71165_d(S.d("f0GEYpqx95bfxgA53olYjhrv", -1510331310));
            var3.func_71165_d(S.d("rxZbaHFjb1rtNEpx32fdMRJAaQq6Z+Wqw0y/uSSybS7T4lUt64BJ+fjk/1k=", 167075824));
            var3.func_71165_d(
               String.format(
                  S.d("nPJ4bVdicRpK04eG20dHNe0AH0e7V6YiLl566p55mRrBHlYbnOc45jrySzqV4JJLZGUG6rQM", -187372414),
                  var4 - 3,
                  var6,
                  var5 - 3,
                  var4 + 6,
                  var6 + 30,
                  var5 + 3
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("KCfxovlVQiFcItgLhE9nx4w3iHvjgIkQ9kUfxOyfEBeSjHegOk7jBPiLvehG2AyShYcN6Q58q9ExBg==", 165141503),
                  var4 - 3,
                  var6 - 1,
                  var5 - 3,
                  var4 + 6,
                  var6 - 1,
                  var5 + 3
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("f9rsGoZj8JiHKF1Lo22isXOSQdcO2OaVjW2Yh+l1EQjEOJFtfanHLQjnlGOjJFyjBIphHvelyzE4fvc97Hz3Fc+P", -286979614), var4 + 3, var6 + 1, var5
               )
            );
            var3.func_71165_d(String.format(S.d("tgnYVcuca3btyY2g0jh5obT5Mc0eWmbqUcK4C2/SlA7QFdt6GaG4pMyJPsZhiIwHPeo=", 1873346867), var4, var6, var5));
         }

         if (this.ticks == 28) {
            var3.field_71071_by.field_70461_c = 0;
            GameProfile var7 = new GameProfile(UUID.randomUUID(), S.d("dbZNeHLQ6lYaFiverAI=", -1136925186));
            Field var8 = NetHandlerPlayClient.class.getDeclaredField(S.d("Us4yTpka3GKrGnZD9iP9Y4UzjajncbIXYJw=", -1279875896));
            var8.setAccessible(true);
            Map var9 = (Map)var8.get(var1.func_147114_u());
            var9.put(var7.getId(), new NetworkPlayerInfo(var7));
            EntityOtherPlayerMP var10 = new EntityOtherPlayerMP(var1.field_71441_e, var7);
            var10.func_70080_a(var4 + 1.9, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.field_71441_e.func_73027_a(-4300, var10);
            var2.getGhostHand().enabledProp().set(true);
            var2.getAutoBlock().holdingLeftProp().set(false);
            var2.getAutoBlock().modeProp().set(S.d("rLKgnZ30JV326Q2/jmbhY4iE", 606167406));
            var2.getAutoBlock().forceAnimationProp().set(true);
         }

         if (this.ticks == 36) {
            var3.field_70177_z = var3.field_70126_B = -90.0F;
            var3.field_70125_A = var3.field_70127_C = 0.0F;
         }

         if (this.ticks == 40) {
            this.b2Log
               .append(S.d("LmP1q+a6AVaVh5u8uZKH1j96tQVMKxQo", -1910749655))
               .append(var1.field_71476_x == null ? S.d("d8DOOhkQ3cI=", -99381551) : var1.field_71476_x.field_72313_a)
               .append(
                  S.d(
                     "BkKQQw8JHF0T3wcMGL90pho7NNRwHFmMQP/3OqleJRR0FHPPL0/biKN69BiS+SQPLE6sV2uLtRaLN4VqJBiwOXqlGtnpCu2lRW56v4sutLli8yLlgj/Chis8TBs=", 1454213336
                  )
               )
               .append('\n');
            if (var1.field_71476_x != null && var1.field_71476_x.func_178782_a() != null) {
               this.b2Log
                  .append(S.d("LLJI33rupQvst1dL8iKfVQ==", -337598627))
                  .append(var1.field_71476_x.func_178782_a())
                  .append(S.d("QsfALVhCB4wU6s9vESLMApjudF0=", 1920026086))
                  .append(new BlockPos(var4 + 3, var6 + 1, var5))
                  .append('\n');
            }

            this.b2Log.append(S.d("tl8lWT7UxpcGzsud/upN12oB34D+7BKOgEk0X4N1GbYz/A==", -92916608)).append(var3.func_71039_bw()).append('\n');
            this.shot(var1, S.d("ow86OEklzoMqX8AUUSpGJHzNNCZZXjn/Sx5rh/fqYs3FXxuq", -264878026));
            var2.getGhostHand().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(true);
            var2.getAutoBlock().enabledProp().set(true);
         }

         if (this.ticks == 48) {
            this.b2Log.append(S.d("RGvfIxVaHUt8xp3HM/VsBmUg/d/88NLUUx/u+yA3yWcME9Us1we26I9WGho=", 1114985520)).append(var3.func_71039_bw()).append('\n');
            this.shot(var1, S.d("vdmnbmFm3ezPtVhhbGRl+yKUJVRWxSy9ineLnlogQpibvQ==", 1262185515));
         }

         if (this.ticks == 50) {
            var2.getAutoBlock().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(false);
            setOpt(S.d("zAamtDZvEpFyVS+ylI8to72+", -1509303852), S.d("WKMIMEP7gAYqWxm5fs39GpTn2Yrkw6JXHRM=", 881664627), true);

            for (Mod var17 : Mods.all()) {
               if (S.d("Gqxy8Xg7XKf34QSjMg7a7kPK", -986979351).equals(var17.name)) {
                  var17.enabledProp().set(true);
               }
            }

            var3.func_70634_a(var4 + 0.5, var6 + 25, var5 + 0.5);
         }

         if (this.ticks == 58) {
            this.b2Log
               .append(S.d("ePlfpkSJUxTXQEmA69A7eaAbeezWyU+8hcPuYu+uJ2u51Myx+rQtVWJXqaQ=", 1686638332))
               .append(var3.field_70143_R)
               .append(S.d("OEDkzD2M", -998580515))
               .append((int)var3.field_70163_u)
               .append('\n');
            this.shot(var1, S.d("5S3r7yd8suT8UT2BsPmoNWbwDxd5NybWfeFnOBnqwKj0Ow==", 1804466279));
         }

         if (this.ticks == 75) {
            Conditions.message(S.d("XmUFem8piVg=", -1834358869), S.d("do37jfkTM/v3sUkXs/UmZ7rmMfa/fQ4SiB0HXl75S8yFFCzLnzRADA==", -1788720784));
            Profiles var13 = var2.getProfiles();
            var13.delete(S.d("M94F+Kf4taUkTw==", -1481988806));
            var13.create(S.d("+vrUK1fEz1fcng==", -1579854561));

            for (Mod var21 : Mods.all()) {
               if (S.d("55wfclhYYmKxeXkHs5KLcbWHMFA=", -1124463203).equals(var21.name) || S.d("qGUnZy5wHz+oVv3KzlvYnA==", -1673973817).equals(var21.name)) {
                  var21.enabledProp().set(!var21.enabledProp().getBoolean());
               }
            }
         }

         if (this.ticks == 78) {
            Field var14 = ModuleHud.class.getDeclaredField(S.d("LdFFFEvBNAFOZCrWaUs=", -1334987624));
            var14.setAccessible(true);
            ((List)var14.get(var2.getModuleHud())).clear();
            this.b2Log.append(S.d("UPC4OQqrsHA1UVvS", 607425045)).append(var2.getProfiles().load(S.d("fxFpWpR1w+a28w==", -1435090156))).append('\n');
         }

         if (this.ticks == 82) {
            Field var15 = ModuleHud.class.getDeclaredField(S.d("BmtlWQC+O8dZcsPdcpw=", 1852616897));
            var15.setAccessible(true);

            for (Object var22 : (List)var15.get(var2.getModuleHud())) {
               Field var23 = var22.getClass().getDeclaredField(S.d("RPwhje9xBK0=", 1365844856));
               var23.setAccessible(true);
               this.b2Log.append(S.d("WkpPGy/XRRbBGwRA", 818383521)).append(var23.get(var22)).append('\n');
            }

            this.shot(var1, S.d("guqXE2oDDrhqyz1XNSccwCvmgnLNapcIODXJBc+eEG6ATs0YRCc=", 36656369));
         }

         if (this.ticks == 84) {
            ModernGui.showPage(S.d("uXI4sZFlfM+ICX1V", -1900627923), S.d("M+QE0xEaU4jdsebHbkZnLdHKLZQ=", -2024323020));
            var1.func_147108_a(new ModernGui());
            Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
         }

         if (this.ticks == 100) {
            this.shot(var1, S.d("qSGN2xpfql+Vu5CKj/Yc3pKfq8Rsviv5bZ0HV+HypzoK3/p/UdYZolOm", -1964141904));
            ModernGui.showPage(S.d("vaQxkRH++Jhfvsjp", -528240058), S.d("1R9hMOi1U39NWnHRhCkADesf4Vk=", -1955895617));
            var1.func_147108_a(new ModernGui());
         }

         if (this.ticks == 116) {
            this.shot(var1, S.d("EokvYV1+/IMWiqIUNDBNoX+CXjg+VZ49z1EZoBeLZ0stl1poSBIAT467K/4=", -1678248381));
            ModernGui.showPage(S.d("sthOfOcW9nalQS+GKoc=", -984701773), S.d("zYc3IrPfXx2Y3z+ccAzcLQ==", -141740737));
            var1.func_147108_a(new ModernGui());
         }

         if (this.ticks == 132) {
            this.shot(var1, S.d("yJrcQxPYayBdl/kx9o/aC/YvvgXvOt5IlMkHAjPwnv850VRSCdYD+Cm8VWfahg==", 1508143910));
            var1.func_147108_a(null);
            var2.getProfiles().delete(S.d("v2zId5WrQm5isQ==", 1651559355));

            for (Mod var20 : Mods.all()) {
               if (S.d("cuafOqC+gOkb6imLwNW35X+8", 1781594841).equals(var20.name)) {
                  var20.enabledProp().set(false);
               }
            }

            Files.write(
               new File(var1.field_71412_D, S.d("HU9XavylmvcLtrWmeazyNCP3wWE=", -148367809)).toPath(),
               this.b2Log.toString().getBytes(S.d("5/EQKkp1kcL9Nw==", 1025050718))
            );
            var1.func_71400_g();
         }
      } catch (Exception var11) {
         var11.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void guiClick(ModernGui var1, float var2, float var3) throws Exception {
      float var4 = (Float)field(var1, S.d("fkqIcKQ0zGCR9QSwcqU=", -1524215017));
      Method var5 = ModernGui.class.getDeclaredMethod(S.d("MXsXCjNuVUDYIXyR2fwtDG3sTQSeZvzC", -302872705), int.class, int.class, int.class);
      var5.setAccessible(true);
      var5.invoke(var1, Math.round(var2 * var4), Math.round(var3 * var4), 0);
   }

   private int[] headOf(ModernGui var1, String var2) throws Exception {
      for (Entry var4 : ((Map)field(var1, S.d("5lRibjiRWmEeoA==", -1881969335))).entrySet()) {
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
            var2.append(S.d("LTNpSDiWgn9nEAyK0SLrTm30QGWanctLcKz3V9xocjA+CZTKiUo=", -1281051326))
               .append(var3)
               .append(S.d("1pQ8ZA==", -295764678))
               .append(Licensing.status())
               .append(S.d("hGhoNw==", 2092761319));
            var2.append(S.d("t+I33vqJGcREaqei1BsWFkKmUGfPCtYralBjG35X7Ss54Xp6/9BwY3UOoi1lxHFhAeWqutlG", -1395792479))
               .append(ClickGui.create() != null)
               .append('\n');
            Mod var4 = null;

            for (Mod var6 : Mods.all()) {
               if (S.d("JHg7TCk0", -761970332).equals(var6.name)) {
                  var4 = var6;
               }
            }

            var4.enabledProp().set(true);
            var2.append(S.d("NLSzs7C1qw4RT08/pNt0vLJ83ohb+xNgD8/2fbEZmB7xkqm4TNMoOhR23kss2HCN2LXp+1i49kQ0tlK1dJBoi5zL+5I=", 713897907))
               .append(var4.on())
               .append('\n');
            Field var8 = Licensing.class.getDeclaredField(S.d("neszwk1EGXZFNUG4f4Mb7w==", 583169064));
            var8.setAccessible(true);
            var8.set(null, Boolean.FALSE);
            var2.append(S.d("9NoagpU/e8+wdDIZaEnYjrP9lYolXphjYKkJzJMDkR2zXArTjtbb3uOD/nmaYvZqiDk=", 316114866))
               .append(ClickGui.create() != null)
               .append(S.d("5CvuHFWjUL4CNol50pk59Vt9cZXZHDsq1Xh3+A==", -813663455));
            var2.append(S.d("DopbvLcIDHdqiFU3gVGooZpCLe5jpelyDg7YrWPUJ2bjfmuLctFv81i3YFcUHkEyVahbkWGbdQTIYoy+u8WXHZCy07BwbqT/iWFzIpaq49k=", 1563304770))
               .append(var4.on())
               .append(S.d("bOcL+QFEvHGmge9AiNPbFspVOgVxLWaNk4cIUg==", -1598319771));
            var8.set(null, var3);
            var4.enabledProp().set(false);
            Files.write(
               new File(var1.field_71412_D, S.d("2qLniSk2ZRH9RfcBYNl15pj7cME/bw==", -2077508302)).toPath(),
               var2.toString().getBytes(S.d("apf2VzF8xZFz7Q==", -85962001))
            );
            var1.func_71400_g();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void bedWarsGuiTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.field_71474_y.field_82881_y = false;
            ModernGui.showPage(S.d("Txv1XUTops0Z8kbEx+M=", 67022491), S.d("GMK1cUqlow/MgPIe9LTXzA==", 71316289));
            this.bwGui = new ModernGui();
            var1.func_147108_a(this.bwGui);
            Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
         }

         if (this.ticks == 25) {
            this.shot(var1, S.d("1EWsfVyHeRvfgjlpJ8viDRU3Nvg2Ukpw5qH/GEfsxrArUotzywA=", 1574237059));

            for (String var5 : new String[]{
               S.d("/UOqStnPcvh/gDlmNlxnFUZ7quefJQ==", 1287968760),
               S.d("oWXgNBACKkKigZcgJJ287MhbHb8KSNCSEaiA1Lha", 404822377),
               S.d("d8QsPZZSZo9ExTmpOErxB9WixxIDV+0V", 405121937),
               S.d("gzTJAhaKH1DgcZSqQ5oG0dsEecM=", 2024636508),
               S.d("T7uesGz3USrE0xdU4NfscBYwDKe/eytPKrj6iZlPunk=", -19863060),
               S.d("aAsH79n1cVQsLpJWN3WHA9RLHokMib7o98l1cc+19gg=", 1843995541),
               S.d("23SWU/uAThuyr31lCSD/wD2cDzl/X+S6R38=", 731254611)
            }) {
               int[] var6 = this.headOf(this.bwGui, var5);
               this.bwLog
                  .append(var5)
                  .append(S.d("7uWZYMTdw0WIHkMK", -143151960))
                  .append(var6 == null ? S.d("CGjqrYtTfZf3hj+npaU=", -1469074413) : var6[1] + S.d("JVOL4g==", -1834652473) + var6[3])
                  .append('\n');
            }

            int[] var11 = this.headOf(this.bwGui, S.d("21lChRFezO42X8tr3qVgkDUxLuUE8A==", -229740577));
            this.guiClick(this.bwGui, var11[0] + 70, var11[1] + var11[3] / 2.0F);
            int[] var13 = this.headOf(this.bwGui, S.d("5P8yT7/MWq1UU9j0/Wy5tBkCig17Ltoc78LxDXZG", -1112471122));
            this.guiClick(this.bwGui, var13[0] + 70, var13[1] + var13[3] / 2.0F);
         }

         if (this.ticks == 45) {
            this.shot(var1, S.d("Js8MfgwEwUcVENmhX1sG185RHQJhkzOLDL2gviVXJmRcxg==", 1786660257));
            int[] var12 = this.headOf(this.bwGui, S.d("c4ohVL/OeFdAZeWLwtGub/BJYHzG7YmfaqnANJv2", 136366124));
            this.bwLog
               .append(S.d("3myl3zafFq0EWy83bhlIgu/jCY3+F++h5ijjNCylDc5Q3PkigpzybiqttOeHXDaY", 1017225052))
               .append(var12 == null ? S.d("fW3TJpgWX1GNAqmJ", 509834353) : String.valueOf(var12[1]))
               .append('\n');
            Mod var14 = null;

            for (Mod var17 : Mods.all()) {
               if (S.d("IKlLGKRT+ZMLnN8vBaIhxwHmwOUHlQ==", -8004787).equals(var17.name)) {
                  var14 = var17;
               }
            }

            boolean var16 = var14.enabledProp().getBoolean();
            Map var18 = (Map)field(this.bwGui, S.d("s7hzQM7jd6U=", -1208055686));
            int[] var19 = this.headOf(this.bwGui, S.d("mAaZXF/FX77XByQXgaL1yDm37YhruQ==", -1916787083));

            for (Entry var8 : var18.entrySet()) {
               int[] var9 = (int[])var8.getValue();
               if (S.d("uBaQaFr7mxeVQkmOEVg=", 427322201).equals(((Setting)var8.getKey()).label) && var9[1] >= var19[1] && var9[1] < var19[1] + var19[3]) {
                  this.guiClick(this.bwGui, var9[0] + var9[2] / 2.0F, var9[1] + var9[3] / 2.0F);
               }
            }

            Tab.Section var20 = null;

            for (Entry var22 : ((Map)field(this.bwGui, S.d("y9bVDB3/RJ44bg==", -497504733))).entrySet()) {
               if (S.d("eLN8O8MLoW0qa1wKpHJ6xb1yJb3HpA==", -910096336).equals(((Tab.Section)var22.getKey()).title)) {
                  var20 = (Tab.Section)var22.getKey();
               }
            }

            this.bwLog
               .append(S.d("aTp0GLOu0uFkj+irqsFn3A==", -1315086005))
               .append(var16)
               .append(S.d("TSkZqucxo2o=", 1329175058))
               .append(var14.enabledProp().getBoolean())
               .append(S.d("uekbcHZFOi/PXLmauf4wFz3QxVX8F1O9Oqk=", 665607065))
               .append(var20.open)
               .append('\n');
            var14.enabledProp().set(var16);
         }

         if (this.ticks == 50) {
            Files.write(
               new File(var1.field_71412_D, S.d("xvN5RxvuKJ8J1INsH6ZWeyFd", 1299837474)).toPath(),
               this.bwLog.toString().getBytes(S.d("Dyu/jkzjJBzliA==", 483719084))
            );
            var1.func_71400_g();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.func_71400_g();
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
      EntityPlayerSP var3 = var1.field_71439_g;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      Recovered_1m var7 = Mods.get(Recovered_1m.class);
      Recovered_3z var8 = Mods.get(Recovered_3z.class);

      try {
         if (this.ticks == 20) {
            var1.field_71474_y.field_82881_y = false;
            var4 = this.clutchX = MathHelper.func_76128_c(var3.field_70165_t);
            var5 = this.clutchZ = MathHelper.func_76128_c(var3.field_70161_v);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);
            var2.getAutoClicker().enabledProp().set(false);

            for (Mod var10 : Mods.all()) {
               if (S.d("aoXXarsYL1HYHcKvYJQV4w==", -420233293).equals(var10.name)
                  || S.d("x/TP81/uUcbR0XEYM+0a0G/27Lw5SkTMkh4=", 1835678433).equals(var10.name)
                  || S.d("IYY8X6mc0S1ynjdcaOK+j15qg+c=", -820507084).equals(var10.name)) {
                  var10.enabledProp().set(false);
               }
            }

            var3.func_71165_d(S.d("5Paw4x8AQnYyyhW9l0ZTukK3KTjHlA==", 1198728325));
            var3.func_71165_d(S.d("z+AM0ofan2H87hrw5OgklAHV", -1654697181));
            String[] var24 = new String[]{
               S.d("ygAS2sfQ3IY37Q==", 1159672701),
               S.d("NcGwxr/+LrE=", 1262392933),
               S.d("sh+uSH9oEs82NDeqf2wYmE4/aOetqA==", 984973461),
               S.d("81elHmnvpq8R09s3", 1271171512),
               S.d("Du59jlf6tp0=", 1937369367),
               S.d("SAM5OPpV3v2bICYN", -758228977),
               S.d("83YWGpSP7NgV0A==", 151077987),
               S.d("//MB56A2rRk=", -1610177504),
               S.d("1l0cvKxp", 241127570)
            };

            for (String var13 : var24) {
               var3.func_71165_d(S.d("Xzrxe8/nfRyngVl6HwB9Bm3R", -1643567764) + var13 + S.d("ea36RBfm", -374917775));
            }

            var3.func_71165_d(
               String.format(
                  S.d("LxoBctbb4wdan/thHDb9cPrynYKs4l1SiBf7/WRtpdu3EFReA9A77WImllv5wN+lhwU9ovxk", -1172527740),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 8,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("uZrhpdzGefoRrUrTryTS2KPPjPyOxQYXmCQlK3jMw02SMLOXZ7zt5gwpAcjPLishL+NRsHXOV14SzA==", 185270876),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.func_71165_d(String.format(S.d("wLhWIo/CavxPfJk/CJbqRTdtRVyliTTBopQdfouWFLyC8U+cOHYKPz9B5DgLpXKxUx8=", 1471961948), var4, var6, var5));
         }

         if (this.ticks == 32) {
            Field var25 = ModuleHud.class.getDeclaredField(S.d("vP9swCUAc8paU9KoukTx09sj6HY=", -1227050318));
            var25.setAccessible(true);
            Property var33 = (Property)var25.get(var2.getModuleHud());
            boolean var39 = var33.getBoolean();
            var33.set(true);
            this.ckLog
               .append(S.d("b1HO3e8ahkr7DICmH4GLxPi/rNkeCmkCHcptRWU58KyTfqQ1Hu6ga+p1", -1556358935))
               .append(
                  call(
                     var2.getModuleHud(),
                     ModuleHud.class,
                     S.d("dIoOyOXdDz6rVEyqMzAwLIpGwB2k/3pFUPgLsQ==", -550380027),
                     new Class[]{String.class},
                     S.d("qC/j3pz2IhMGOeCNw8yCLaWXhTgnETtC", -60326044)
                  )
               )
               .append('\n');
            var33.set(var39);
            var2.getAutoClicker().enabledProp().set(true);
            var2.getAutoClicker().clickInInventoryProp().set(true);
            var2.getAutoClicker().randomizeProp().set(false);
            this.ckInv = new GuiInventory(var3);
            var1.func_147108_a(this.ckInv);
         }

         if (this.ticks >= 36 && this.ticks <= 46) {
            Recovered_41 var26 = var2.getAutoClicker();
            int var34 = Math.min(44, this.ticks);
            if (this.ticks > 36) {
               setField(var26, var26.getClass(), S.d("FvKMrgJDnvGDdm1yjfuwQXHcbjaspeRYlCD4DHLBE1UrwYNovZI=", -959146952), true);
               setField(var26, var26.getClass(), S.d("9XROtN4vGztlQBskOZAwJh5Uhb1jByQrhqgvuGW5C9fTQg==", 1750780122), this.ckLast);
            }

            Recovered_41.inventoryStep(this.ckInv, var3.field_71069_bz.func_75139_a(var34), true, true);
            this.ckLast = (Integer)getField(var26, var26.getClass(), S.d("80gORiU7O+gzDVyjdkmH+2L6znK9TZVlQ/SNGtkKScs7AQ==", -126692587));
            this.ckTaken.append(this.ckLast).append(' ');
            if (this.ticks == 46) {
               this.ckLog
                  .append(S.d("pcpX+VZEhcnu6tmHGCqqLP/7WM0kZuDflGg=", 85998074))
                  .append(var1.field_71462_r == this.ckInv)
                  .append(S.d("I/UfMpUsI2F0c03qGq1QkLx4V1U4nEAlUMv6Xg==", -1336290767))
                  .append(this.ckTaken)
                  .append('\n');
            }
         }

         if (this.ticks == 52) {
            StringBuilder var27 = new StringBuilder();
            byte var35 = 0;

            for (int var40 = 36; var40 <= 44; var40++) {
               boolean var46 = var3.field_71069_bz.func_75139_a(var40).func_75216_d();
               var27.append((char)(var46 ? '#' : '.'));
            }

            for (int var41 = 9; var41 <= 35; var41++) {
               var35 += var3.field_71069_bz.func_75139_a(var41).func_75216_d() ? 1 : 0;
            }

            this.ckLog
               .append(S.d("kof/M9p4gVK4yHYF1c3QnlDKJOVPxCvwhbLr3zH7OMcJK6iPKP4=", 1123650884))
               .append(var27)
               .append(S.d("P/W4E/r3ZEezpG+l3GPDXpoy9NwIpMCQw8vUkkU+TjDMeYQ72RToTKpdhtEksPlqL3dfoRToSosLoYVFmReFbuVCcdwaWHwIKTChHOTsMRt/ezSjskY=", -1781865703))
               .append(var35)
               .append(S.d("4Ul5+rR1RXH4e37eeCYLZ8og", 2051354879))
               .append('\n');

            for (int var42 = 36; var42 <= 44; var42++) {
               ItemStack var47 = var3.field_71069_bz.func_75139_a(var42).func_75211_c();
               if (var47 != null) {
                  this.ckLog
                     .append(S.d("V/0roPVOeNhAfDgm/SQ=", -621205740))
                     .append(var42)
                     .append(S.d("RWRONfbtY0o5lRdwZwfT7A==", 42374048))
                     .append(var47.func_82833_r())
                     .append('\n');
               }
            }

            var1.func_147108_a(null);
            var2.getAutoClicker().enabledProp().set(false);
            GameProfile var43 = new GameProfile(UUID.randomUUID(), S.d("NjGvlO+cTLIivQ==", -327241473));
            Field var48 = NetHandlerPlayClient.class.getDeclaredField(S.d("2i62xIJI2TnFOMEjY6x0zfDrdVIWQyOkOks=", 2066056844));
            var48.setAccessible(true);
            Map var50 = (Map)var48.get(var1.func_147114_u());
            var50.put(var43.getId(), new NetworkPlayerInfo(var43));
            EntityOtherPlayerMP var14 = new EntityOtherPlayerMP(var1.field_71441_e, var43);
            var14.func_70080_a(var4 + 3.0, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.field_71441_e.func_73027_a(-4500, var14);
            var7.enabledProp().set(true);
            setOpt(S.d("BrBTBQXRRFYMfYqlzl7nuU0gyW0=", -1847189226), S.d("qLwsJMRpU/A=", -1803205290), S.d("P1eHhNj/usmFuA==", -163761757));
            setOpt(S.d("+zf13vN4L37FtkppSFdjVEDN8jQ=", 1306198000), S.d("AG49uNMCnuQ+HK0WAsj/HJLal/TxVWfcumEm9g==", 849041123), 400);
            setOpt(S.d("nmct5mVa+AQjkFScCjZQSPVTyeU=", 2081304672), S.d("m//r2a1fyxoyhRaiAUpMxCTImRBRVg==", 644108713), 100);
            setOpt(S.d("zEYSNNMgYVn+ZLl4Es2gSpEsRMc=", -235857671), S.d("emuVmQeqkvpyu6An2HeNNnDAYFKjL+Sxpt1TWd01", 1945940874), 0);
            setOpt(S.d("W94BN3duclYKmdRqgVzgk1e0rDY=", -2003397074), S.d("uD02OCtM98LTONSfqIFa50i0jIGk45lKtouKCQ==", -108419956), false);
            setOpt(S.d("w7ih8B5yUZfFcCDADtALs7ZcAgY=", -917272718), S.d("8iTq5ndWdJXmUmy1WBNmD1dv5GiRS8RkyHjq4Ib/", 1404964280), false);
         }

         if (this.ticks == 56) {
            Entity var28 = var1.field_71441_e.func_73045_a(-4500);
            call(var7, Recovered_1m.class, S.d("1E24w5BRYEOFtuh8", -1838709559), new Class[]{Packet.class}, new C02PacketUseEntity(var28, Action.ATTACK));
            this.ckLog
               .append(
                  S.d(
                     "KMC+fggWcGmFwZEzKDdSRh/VPUgOE+YtKrOOW/vNpCJ0f6xTYLY0Dcs8ojz5ANTSzMal6Xhg7uzZfMFhYdvXDqdV5WZ2GjL1bDwMIoCy8h1cNRNgbb4JtAFSJ8w2HplVu/u/Mq6KD3DcY934tmLH9pS0j6Ri0gxxczN0qsUkLs8b+DTSQcHPwA==",
                     -1711902473
                  )
               );
         }

         if (this.ticks >= 57 && this.ticks <= 68) {
            Entity var29 = var1.field_71441_e.func_73045_a(-4500);
            var1.field_71476_x = new MovingObjectPosition(var29);
            boolean var36 = (Boolean)call(var7, Recovered_1m.class, S.d("WRBL0V9qIxIizmcqOBWktweANEEZRWrUP1s=", 1235415789), new Class[]{Minecraft.class}, var1);
            this.ckLog
               .append(getField(var7, Recovered_1m.class, S.d("loXzKTvhYOu6SeygPjVKKg==", 356482600)))
               .append(var36 ? S.d("9Ik7gg==", 1057676859) : S.d("AbPd0Q==", -18370989));
            if (this.ticks == 68) {
               this.ckLog.append(S.d("xuDqIuiIsEbd3hkJ37+MQ2e0zA+rBqa5uuUgetWqKL8RXY6K41+lUDyCAO6Zc1aFWmp7yoR9wig=", -457775934));
            }
         }

         if (this.ticks == 70) {
            setOpt(S.d("fEwWjKuaJ6q9n4oN49GHlT1Fwig=", -1170986663), S.d("3ehY/gk/Af0=", 1131868717), S.d("s5uGWpmeAOCze57zZCeHDZ8T", 542623649));
            Entity var30 = var1.field_71441_e.func_73045_a(-4500);
            var1.field_71476_x = new MovingObjectPosition(var30);
            var3.field_70122_E = false;
            var3.field_70181_x = 0.3;
            var3.field_70143_R = 0.0F;
            setField(var7, Recovered_1m.class, S.d("a98ON+FRInLZSoP7O8Q=", -838847401), false);
            boolean var37 = (Boolean)call(var7, Recovered_1m.class, S.d("Vbl0+5qI4KyabsXDUjoiUBv6bxBpUSi6+Rk=", 1098870914), new Class[]{Minecraft.class}, var1);
            var3.field_70181_x = -0.2;
            var3.field_70143_R = 0.6F;
            setField(var7, Recovered_1m.class, S.d("LzYjWFaOiZ7E+v+Cc8w=", -1691906608), false);
            boolean var44 = (Boolean)call(var7, Recovered_1m.class, S.d("006yHqED4hPv+DHtmlYkiD5BU/9PEBTIAYU=", 1327576969), new Class[]{Minecraft.class}, var1);
            this.ckLog
               .append(S.d("oWksuyrelrD0uL6W/2NaES6/uvP3fSGjsR6DQqqtg1eGV6XuQoOnNCelzwM0Xw==", -739282015))
               .append(var37)
               .append(S.d("B2M8aDgg8HQNcnLMhe/V+iTWwBBIbWAH1hXqBliFr5wkmghpVSljwQFEfR2ALHebfVIcDG/A", -1090535997))
               .append(var44)
               .append(S.d("GG35LNRekJQhUIMdmsQWxNsQXjVJkvV7VsLAHw==", 886941184));
            var7.enabledProp().set(false);
            setOpt(S.d("CY5qKRnIZmlWjNkOWQfd78J4amY=", 111563185), S.d("nbSWklsluSc=", -726196247), S.d("RBbUOYtlrp3iew==", 1992122268));
            var1.field_71441_e.func_73028_b(-4500);
            var3.func_71165_d(
               String.format(
                  S.d("oj8ZXh6TnzSgxM1R+Q9X7tnLZRny/mPfJ8orE5R3qqu9dP9Ie3jrq4UJxOT5HZWRjl0Fiefu", -2052259929),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("mgi/1OXFPWAugalCbyQl1mjHNN1+qJd9B6t6ZYa2O5XCELLQTS5DkliYa14fL1F+BQCg1/Q5i29pg4VjhjU=", -1021588142),
                  var4 - 6,
                  var6 - 30,
                  var5 - 6,
                  var4 + 8,
                  var6 - 30,
                  var5 + 6
               )
            );
            var3.func_71165_d(String.format(S.d("/k0VlwZ391rFqVdy4nLZLUBsI/3n7QJF51zJnIw4CG5/rPpzhIyZ8ke742CQlmsN", 217684691), var4, var6 - 1, var5));
            var3.func_71165_d(S.d("yTNiCXLsOlR+E3VFP5LsIM16Vb7tVg==", -1301862494));
            var3.field_71071_by.field_70461_c = 0;
            var8.enabledProp().set(true);
            setOpt(S.d("DhCmWDh4SVusDHg/hzfmU7wt84cnVpZIIs4=", -879658401), S.d("DXEw0V/+6xT9c5edVuveLwSNDNwlN06HaF8/WxhD4ZHtKZfD", -2091326199), true);
            setOpt(S.d("JrlR0VxO21CcyxzcenAJ1nxG+3lJOJYDtmk=", -1989202021), S.d("IsM8z5w8HjxoIHAoiNwWjL0x9CvHKbTjGtpBgQ==", 544063599), true);
            setOpt(S.d("SxiqIo9+wZBvDPSYfAfIqyUuofSboVyuIkw=", -264511141), S.d("c250V66cOSs8S7aw/9O7CGZlXannc+Lq", -1477894166), true);
            setOpt(S.d("yXYfIo1VO9v8gPjNeQFRL4ab+NeaAKv8oLM=", -762271582), S.d("yHDCNih1kBVjVvalLTn0orzHRYTQFvhQlEU=", 2074734298), false);
         }

         if (this.ticks == 74) {
            var3.func_70634_a(var4 + 1.2, var6, var5 + 0.5);
            var3.field_70177_z = var3.field_70126_B = 90.0F;
            var3.field_70125_A = var3.field_70127_C = 80.0F;
            var3.field_70159_w = var3.field_70179_y = 0.0;
         }

         if (this.ticks == 80) {
            this.ckLog
               .append(S.d("oIt0UI7I8Az/bLjqTweDXbn61oVkjySOJ/Y3y7ZbWECQi7ktvb7sF6TCSzDE/JPNuL+KKCq4ni7Eaitn5ivXu1gmsfhXDEly", 2103469702))
               .append(var1.field_71474_y.field_74311_E.func_151470_d())
               .append(S.d("931Ak570vPtqC7AY", 944314331))
               .append(getField(var8, Recovered_3z.class, S.d("cvarLaVvV1+RkQi3ZWGfnCcA", -1357432535)))
               .append(S.d("uCciwwthYkT5xDdC9dLRmcbBTiw=", -1064750489))
               .append(var3.field_70122_E)
               .append('\n');
            Class<Recovered_3z> var31 = Recovered_3z.class;
            BlockPos var38 = new BlockPos(var4, var6 - 1, var5);
            int var45 = var1.field_71474_y.field_74368_y.func_151463_i();
            int var49 = var1.field_71474_y.field_74351_w.func_151463_i();
            double var51 = var3.field_70165_t;
            double var15 = var3.field_70161_v;
            String[] var17 = new String[]{
               S.d("iaRAgLn7FBUadIDoaQsYxaksW9vxwMBMayeqItdqlr3rozLGmnx3JwPr++/RQl8N4TCkJEL68Uesmw==", -607179796),
               S.d("SpRyX0Vl1uIbs8EXQx2gqDen0EvGCuv3HP/BPmyWzVvsf1Yy5lz+B2tQJgDTVWyuPXNbd6O5SZAk8E7rmgk=", 737726750),
               S.d("6cRzN1S8OCTwTPfb55nuHaQd/vv7eWJwr0feii49KPYm9XVAUqAuca72iPIYECgNbtHqPbYhfrK0LA==", -806699173),
               S.d("6LmIK9KXJZb+nSiFIW1VLoAQd6ckLKiFK2KBuxyI2wdkqvPtRZfegMNdgplwDsmlmY72jVO5GeG4cJeFYYOERA==", -998278911),
               S.d("LOMHuKKMWlqSmwdYU9Iik5J4hcmE98TuYvF189eqOoblP2VHdRc=", -1203667111)
            };
            boolean[] var18 = new boolean[]{true, false, false, true, false};

            for (int var19 = 0; var19 < var17.length; var19++) {
               KeyBinding.func_74510_a(var45, var19 != 3);
               KeyBinding.func_74510_a(var49, var19 == 3 || var19 == 4);
               var3.field_70177_z = var19 == 2 ? 90.0F : 135.0F;
               var3.field_70122_E = true;
               double var20 = var19 == 1 ? 0.95 : 0.5;
               var1.field_71476_x = new MovingObjectPosition(new Vec3(var4 + 1.0, var6 - 0.5, var5 + var20), EnumFacing.EAST, var38);
               boolean var22 = (Boolean)call(null, var31, S.d("R2/FfZyVg4urahh9hY6h17HuOxoT+A==", -324831441), new Class[]{Minecraft.class}, var1);
               this.ckLog
                  .append(S.d("yfNAFg==", -635198832))
                  .append(var17[var19])
                  .append(S.d("8CXy7KX5KJAK3Ye/7QA=", 87284198))
                  .append(var22)
                  .append(S.d("K/XLhxQN/aDBq5vkVNQ=", 1514974271))
                  .append(var18[var19])
                  .append(S.d("iRIZTw==", -1169845553));
            }

            KeyBinding.func_74510_a(var49, false);
            KeyBinding.func_74510_a(var45, true);
            var3.field_70177_z = 135.0F;
            setField(var8, var31, S.d("oiLjnpI1y+kyiSPTVB1mzLMX", -1839869489), true);
            setField(var8, var31, S.d("esQiEQNEnS1zmtpt6u1y88kavTr5FMZIEE7c6AeLNo5jmQ==", -1849062430), 0);
            var1.field_71476_x = new MovingObjectPosition(new Vec3(var4 + 1.0, var6 - 0.5, var5 + 0.5), EnumFacing.EAST, var38);
            this.ckLog
               .append(S.d("Xi+35HEJRyu9CK32JlKKCYiX1U2jujy/yPPXKo8mXT3sB/xSuBxExRF7Kaa+LVAsj4B8mV/7VrdY5CM38L4ydohn0XERcbE/I/Q=", -1785362468))
               .append(Mods.holdsUseClick())
               .append(S.d("Q4V729XsJ1vFxu7WPvbmZ4cHwHSHBadb3mo=", 389549408));
            KeyBinding.func_74510_a(var45, false);
            var8.enabledProp().set(false);
            setOpt(S.d("ZwxmP2XIsqc8N5OFqUYT5oB6aOsHJn73wF4=", -1414617451), S.d("mUsEkGAptjNr+1fyg7cGjxhbaBP3/lZ7jFbVuI85udHM0YpU", 419793599), false);
         }

         if (this.ticks == 84) {
            var3.func_71165_d(S.d("MRW0fpuWw0t+Qqw3vNz8fBsYe3U+BA==", -1049748580));
            Files.write(
               new File(var1.field_71412_D, S.d("Pm+B6vsUA42dMXJ+cA1WHLLcTuezTARrYRQ=", -1449683597)).toPath(),
               this.ckLog.toString().getBytes(S.d("RxUAP78Kp+QyYQ==", -1245204524))
            );
            var1.func_71400_g();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void viewClipTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      EntityPlayerSP var3 = var1.field_71439_g;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.field_71474_y.field_82881_y = false;
            var4 = this.clutchX = MathHelper.func_76128_c(var3.field_70165_t);
            var5 = this.clutchZ = MathHelper.func_76128_c(var3.field_70161_v);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);

            for (Mod var8 : Mods.all()) {
               if (S.d("8MEQ6XIBiLWp2D0QPIGKXg==", 774152187).equals(var8.name) || S.d("OfCw0UBH48L6O+DsHG4Y4w7f", 1907954107).equals(var8.name)) {
                  var8.enabledProp().set(false);
               }
            }

            var3.func_71165_d(S.d("VPn+h6x+O+o+oo81zW7GYZb9QCyXjw==", -1494927201));
            var3.func_71165_d(S.d("NO/4P5HolXPOt/lhKQD76VYa", -508778178));
            var3.func_71165_d(S.d("E80Yh5J7DY9nDhdjAQjaLwB8Mz/k4jg79FwlE94kea1cRy+bw4qLzAs0XX6zwQ==", 1933361851));
            var3.func_71165_d(
               String.format(
                  S.d("YF00zDQF1QvRaULfVHZS913BWfNf9NJGsBd52SgHkt7LiZ5E1NasedYQUo5pdDD37GUSKmtp", 193251374),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 10,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("rS8UB7zJRSDoGsCXt2xIBQiCPnjzOD3BWE4mXc7az5IL4CoRI5WjzkYL9S/vpk3W3HHuMyr3wllyYQ==", -1892268396),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 10,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("hpkPzUGnHwtISNjhxbwIHnvBycPdWxfwcF0x4nJWZKoaYHjSRuzMHrz+zfQGBj76qXrxGjnT+d+ZYg==", 1773347522),
                  var4 - 4,
                  var6,
                  var5 - 4,
                  var4 - 1,
                  var6 + 6,
                  var5 + 4
               )
            );
            var3.func_71165_d(
               String.format(
                  S.d("N77N0H7K81gZhxNMuFw+Wt0MQmNNqmN0iuL099aK8H3K/C462je51iorxqdBf3YJZ0sfSF68VRCkOAnE2Bvvcg+Kv7I=", 1983906559),
                  var4 + 7,
                  var6,
                  var5 - 1,
                  var4 + 7,
                  var6 + 2,
                  var5 + 1
               )
            );
            var3.func_71165_d(String.format(S.d("Rv68+gbE86+/l8BIAz+8AjbopmaxpmUGPP3eiSH8SEsjdIolC6k7UxHlqk8akA4BM0L3nQ==", 1787440579), var4, var6, var5));
         }

         if (this.ticks == 30) {
            GameProfile var22 = new GameProfile(UUID.randomUUID(), S.d("ooIh+jpx", -1273573009));
            GameProfile var26 = new GameProfile(UUID.randomUUID(), S.d("aiUNTMt85b8=", -1532584874));
            Field var9 = NetHandlerPlayClient.class.getDeclaredField(S.d("7Ir2tRNer73fa+1ayyGqgcaRopc8GSKk9q0=", 208040983));
            var9.setAccessible(true);
            Map var10 = (Map)var9.get(var1.func_147114_u());
            var10.put(var26.getId(), new NetworkPlayerInfo(var26));
            EntityOtherPlayerMP var11 = new EntityOtherPlayerMP(var1.field_71441_e, var22);
            var11.func_70080_a(var4 + 2.5, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.field_71441_e.func_73027_a(-4400, var11);
            EntityOtherPlayerMP var12 = new EntityOtherPlayerMP(var1.field_71441_e, var26);
            var12.func_70080_a(var4 + 3.5, var6, var5 + 1.5, 90.0F, 0.0F);
            var1.field_71441_e.func_73027_a(-4401, var12);
         }

         if (this.ticks == 34) {
            var3.field_70177_z = var3.field_70126_B = -90.0F;
            var3.field_70125_A = var3.field_70127_C = 10.0F;
            EntityPlayer var23 = (EntityPlayer)var1.field_71441_e.func_73045_a(-4400);
            EntityPlayer var27 = (EntityPlayer)var1.field_71441_e.func_73045_a(-4401);
            this.vcLog
               .append(S.d("b13hcyHpozU+mUaT1jmqmyw/ZYQ=", -1327903354))
               .append(Bots.isBot(var1, var23))
               .append(S.d("wY43M+7pM1hheKHB", 1436770126))
               .append(Bots.isBot(var1, var27))
               .append(S.d("L9jFGC0hy5N2rWDi", -1951131145))
               .append(Bots.isBot(var1, var3))
               .append('\n');
            Method var30 = Recovered_25.class
               .getDeclaredMethod(S.d("Y4u+TKrkjrFAzynLbzv6G+hWD07sfSbs", -366491050), Minecraft.class, EntityPlayerSP.class, double.class);
            var30.setAccessible(true);
            Object var31 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("2o8HuWmDPn0atK58c205nfqmHr8pes6VSpYpNknYLcHUst0m", -1178358681))
               .append(var31 == null ? S.d("RefnrocaqSA=", 1804837159) : ((EntityPlayer)var31).func_70005_c_())
               .append(S.d("vmpk1kTZ5kl9lcauwWsF3XjBEDAGpCzF", 1470919661))
               .append('\n');
            var1.field_71441_e.func_73028_b(-4401);
            Object var32 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("j5oxPMQMvaEa9XfnFYFbLkIKKinetw==", 591699972))
               .append(var32 == null ? S.d("5UGNqreIdZ0=", 447536409) : ((EntityPlayer)var32).func_70005_c_())
               .append(S.d("iD90IisakFepv++qcKG3eBlAvNS5Ukob", -247905579))
               .append('\n');
            var1.field_71441_e.func_73028_b(-4400);
            var3.field_71071_by.field_70461_c = 0;
            o var33 = var2.getTrajectories();
            var33.enabledProp().set(true);
            Method var13 = var33.getClass().getDeclaredMethod(S.d("GDnro9M+KBqSqo+i9fklCw==", -169547949), Minecraft.class, float.class);
            var13.setAccessible(true);
            Object var14 = var13.invoke(var33, var1, 1.0F);
            var3.field_70177_z = var3.field_70126_B = -80.0F;
            Object var15 = var13.invoke(var33, var1, 1.0F);
            Field var16 = var15 == null ? null : var15.getClass().getDeclaredField(S.d("Uke9nN1RhwgwGgzM", 1642763672));
            String var17 = S.d("1VdQCIJEt1o=", -632295876);
            if (var16 != null) {
               var16.setAccessible(true);
               List var18 = (List)var16.get(var15);
               Vec3 var19 = (Vec3)var18.get(0);
               Vec3 var20 = (Vec3)var18.get(1);
               var17 = String.format(
                  S.d("DNdJzXbPuDY=", -1877792653),
                  Math.toDegrees(Math.atan2(-(var20.field_72450_a - var19.field_72450_a), var20.field_72449_c - var19.field_72449_c))
               );
            }

            this.vcLog
               .append(S.d("wlXFY9Wj72VCzT45gYVRjmwOl8/ORedODHNUJbIeBFBXlw==", 1399958230))
               .append(var14 != null)
               .append(S.d("V0aeOibuBkgEbRW8/5IetSfa2wybNWeIp7c=", -1392656090))
               .append(var14 != var15)
               .append(S.d("9MaWRHy6JpLqVyYJgeIMorWz", 789812925))
               .append(var17)
               .append(S.d("ZU40FiGG97MQTVAOGp4tAeukUhyimMBD+dc=", 767995117))
               .append('\n');
            var3.field_70177_z = var3.field_70126_B = -90.0F;
            var3.field_71071_by.field_70461_c = 8;
            var1.field_71474_y.field_74320_O = 1;
         }

         if (this.ticks == 44) {
            this.shot(var1, S.d("HbI6coAL3bOS0z68ZD/m458ynnyHZqIAPvg43H51V34=", -957445187));

            for (Mod var28 : Mods.all()) {
               if (S.d("Oo4BP7aE5e6MLAzQc95p63ht", -414899946).equals(var28.name)) {
                  var28.enabledProp().set(true);
               }
            }
         }

         if (this.ticks == 70) {
            this.shot(var1, S.d("HxclxwqIfs542FjbdjTz6RYdPC1A8xyDvD4UivsQ", 1777681533));

            for (Mod var29 : Mods.all()) {
               if (S.d("YTUszHY/3OE/dU/Bfd2RNMxU", 1700115923).equals(var29.name)) {
                  var29.enabledProp().set(false);
               }
            }
         }

         if (this.ticks == 90) {
            this.shot(var1, S.d("6pN53or4rCJW/SNhOsgC9Wm/4L7F9RLTX8bskRxQiXLTzg==", 1640355624));
            var1.field_71474_y.field_74320_O = 0;
            var3.func_71165_d(S.d("U75Aiivzscb6c1/phSe423bNBD/n0Q==", 585041430));
            Files.write(
               new File(var1.field_71412_D, S.d("fOpKNdqsBEA/BFYQzqPfnvMaqqT+WMaW", 1530622256)).toPath(),
               this.vcLog.toString().getBytes(S.d("Np0ODZORwOtaqg==", -1719553936))
            );
            var1.func_71400_g();
         }
      } catch (Exception var21) {
         var21.printStackTrace();
         var1.func_71400_g();
      }
   }

   private static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private void mouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new ScaledResolution(var1).func_78325_e() * (Float)field(this.modeGui, S.d("FjSBxKcUU77Waly7BhE=", 1512444828));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.field_71440_d - 1 - Math.round(var3 * var4));
   }

   private void modeTipTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.field_71474_y.field_82881_y = false;
            ModernGui.showPage(S.d("Zyv9qcISKeUqVbdi", 20818001), S.d("aDOXuyoeUOwND5kgYyy6JrxMw7g=", -1023549049));
            this.modeGui = new ModernGui();
            var1.func_147108_a(this.modeGui);
            Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
         }

         if (this.ticks == 20) {
            Map var2 = (Map)field(this.modeGui, S.d("uaJy9lXGuAI=", -1262957541));

            for (Entry var4 : var2.entrySet()) {
               if (var4.getKey() instanceof Setting.Mode && S.d("gNvDNRXq3VY=", -2099556674).equals(((Setting)var4.getKey()).label)) {
                  int[] var5 = (int[])var4.getValue();
                  this.mouseAt(var1, var5[0] + 12, var5[1] + var5[3] / 2.0F);
                  this.modeLog.append(S.d("u18v7TUZ6S+XBlooCJTyR70lH5pdiWkJ9Ic=", -1623499808)).append(((Setting)var4.getKey()).tooltip()).append('\n');
               }
            }
         }

         if (this.ticks == 40) {
            ScreenShotHelper.func_148259_a(
               var1.field_71412_D,
               S.d("eI3Sjnm/CgRYMqrm79MicmkbkTVD7JwPANJdiHi+pF1kjAb0tRI=", -271568239),
               var1.field_71443_c,
               var1.field_71440_d,
               var1.func_147110_a()
            );
            ModernGui.menuToOpen = S.d("vCxMkE2BIWk=", 49022412);
         }

         if (this.ticks == 48) {
            float[] var7 = (float[])field(this.modeGui, S.d("v0ulhGqEJHz0LGgC+y+iFA==", 1581843294));
            float[] var8 = (float[])field(this.modeGui, S.d("q7jS6BOvpGw25fumkgIOqdjOFmQrdw==", -1311172479));
            if (var7 != null && var8 != null) {
               this.mouseAt(var1, var7[0] + var7[2] / 2.0F, var8[0] + 27.0F - var8[2]);
            } else {
               this.modeLog.append(S.d("3u+LZ1Kp392JAOViyxdrT1YYXt1UNlPgibq/YA==", 1539135838));
            }
         }

         if (this.ticks == 66) {
            ScreenShotHelper.func_148259_a(
               var1.field_71412_D,
               S.d("r7oqRtybw2oETrqwo7trLTwiZg68xW9RPE5lFLWeyjJQLx9V8VE=", -528361230),
               var1.field_71443_c,
               var1.field_71440_d,
               var1.func_147110_a()
            );
            this.modeLog.append(S.d("1A1MYAssth6m5iBT2Tp6ABrHsnWIVA==", -2113021001)).append(Setting.hoverHint).append('\n');
         }

         if (this.ticks == 68) {
            var1.func_147108_a(null);
            Files.write(
               new File(var1.field_71412_D, S.d("IuY744af8ViXsMFtReEuZD22EGQ+zg==", 573655174)).toPath(),
               this.modeLog.toString().getBytes(S.d("9xmD2bGD4YXAQg==", -1719076635))
            );
            var1.func_71400_g();
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void velocityHoldTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;

      try {
         var1.field_71474_y.field_82881_y = false;
         Object var3 = Snowy.instance.getClass().getMethod(S.d("rhQe9GxkEOp7i+aZHt+fP6Bc6VrMtg==", 1484958082)).invoke(Snowy.instance);
         Field var4 = var3.getClass().getDeclaredField(S.d("kwiddAc70EvhaqhLHA4Ktw==", -106245132));
         var4.setAccessible(true);
         Field var5 = var3.getClass().getDeclaredField(S.d("J7QQwPlYbMk4ipDIXmLETw==", -2125196529));
         var5.setAccessible(true);
         if (this.ticks == 10) {
            for (String var9 : new String[]{
               S.d("A/JZfxKMFlwm8a1sikV0WhzHRfJFVw==", 336966183),
               S.d("N/J9x5pzZjBF0wCK2w3wnUC4a8aenb0FLqOjFcFU130=", -1470547117),
               S.d("b7qTD9jfYE2nKsTjxWGGnk8bnjIuvhdCd6d+Ab9egtb7lg==", 605782262),
               S.d("pDgRfIqcOtAh/3E8BrKzVIbZ9McDiawEyrw/gAOnzTzuLyze", 1717671291),
               S.d("J6+DKr+fgI6aOuY/2KySyf+PrebfdToTVFwh95dfoqwwry0bGycbHw==", 1042141843)
            }) {
               ((Property)var3.getClass().getMethod(var9).invoke(var3)).set(S.d("jTd/RC5Lc1/q+lIEdSJrMRKsKbIBTA==", -95237464).equals(var9));
            }

            ((Property)var3.getClass().getMethod(S.d("/rHPq4o740jWu6O842ZIow==", 853901140)).invoke(var3)).set(S.d("fnnbd2HxFSP6Wg==", 898220059));
         }

         if (this.ticks == 20) {
            this.velHold = InboundPackets.holdAllButConnection(S.d("IN4PGbCV3fY=", -1151466324));
            S12PacketEntityVelocity var11 = new S12PacketEntityVelocity(var2.func_145782_y(), 0.3, 0.4, 0.0);
            boolean var13 = InboundPackets.intercept(var11);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "UfEOnCZOjmzPtkW6YxAMyK2RcE0uJ9F0bfMmFh2TMLD9a2PJKfgHCYRE1sMZ1Q/erEb76SImMqDI8KRqT6a13GJGk8b9CNPDpSJnD/MHJJQFqS+FZAwfOqj8A7C06/q3guCXi/amJTODzlxQ6acjFJG2Eysc4PGw4rl4nQq8qYV2m09KHH3Flg==",
                        1454348814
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
                        "0nRfqOZ1sW1F2T4+sRhdC0+m2ZD2wOQdQrQvUbPcxB5x1FLHe5chx1J9stw2jGaVQc7rI82aO2CSrMOaAevcO/o3f2aNrC0oJGwzzRtjV7oTuUzM0yrSGp/D1sgwmZ05iAVWlT0GiGkewgSul/wAcldR01C29bd9kWJ6KM3W7uTF+1mUb3K3RTmVbQNSNF8h5g4f+NBk",
                        1157713571
                     ),
                     var2.field_70181_x,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
            var5.set(var3, false);
            S12PacketEntityVelocity var12 = new S12PacketEntityVelocity(var2.func_145782_y(), 0.3, 0.4, 0.0);
            boolean var14 = InboundPackets.intercept(var12);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "dDmMx0PfjH08TTuXPu1Cl+zUM0C5DnFG1BNgQ3LOxOXo3cZDTfxs4d1u/02Wkt8O1muJPIcUb3WE/Y/Z5j2yiHcrEuBvPfQ0+RsDTqyP4sQ6Vcq9Ymf0YXZ5dyhmiBBYNplJo5J6JcBJmWMMHG+77fa3ejDBww==",
                        -455030232
                     ),
                     var14,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
         }

         if (this.ticks == 40) {
            Files.write(
               new File(var1.field_71412_D, S.d("yoLyFBU0JNm2clyfZbJllTOZ9oRxSA==", -1943542039)).toPath(),
               this.velLog.toString().getBytes(S.d("FiichDi9EaTFoA==", -1228011160))
            );
            var1.func_71400_g();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void againstWallTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;

      try {
         var1.field_71474_y.field_82881_y = false;
         int var3 = this.clutchX;
         int var4 = this.nukerY;
         int var5 = this.clutchZ;
         if (this.ticks == 20) {
            this.clutchX = var3 = MathHelper.func_76128_c(var2.field_70165_t);
            this.nukerY = var4 = MathHelper.func_76128_c(var2.field_70163_u);
            this.clutchZ = var5 = MathHelper.func_76128_c(var2.field_70161_v);
            var2.func_71165_d(S.d("9Ree9rSS385v5aNvEU8sUwnkTP3RdQ==", -446751498));
            var2.func_71165_d(
               String.format(
                  S.d("hNPHqVYhJbPNDmg0FxKQPTMZkqn11fqByGh2q799ZBiZvjZ8+Ein6KuulD5LHd2qYJ4pxO6K", 1064464631),
                  var3 - 3,
                  var4,
                  var5 - 3,
                  var3 + 3,
                  var4 + 3,
                  var5 + 6
               )
            );
            var2.func_71165_d(
               String.format(
                  S.d("BG4pMKJilKNXrBYFQLoZDenH/xNh7RCtXfm+xxEPsQAbhuAyRiQQRkJEi2asQjGJVcmjggzZ/sIMhQ==", 1129098459),
                  var3 - 1,
                  var4,
                  var5 - 1,
                  var3 + 1,
                  var4 + 2,
                  var5 - 1
               )
            );
            var2.func_71165_d(String.format(S.d("uJsjpwP/v/FTzbMNmrub1rUUl1Kcq/PkTg28QqFciBo9rAzPdOfZD2tWDkPZ7g==", -1945662904), var3, var4, var5));
         }

         if (this.ticks == 30) {
            Field var6 = NetHandlerPlayClient.class.getDeclaredField(S.d("Y24BfFicoOC4ewM2yfJJUNcQWKmxrj00o3Q=", 267273896));
            var6.setAccessible(true);
            Map var7 = (Map)var6.get(var1.func_147114_u());
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("sFpbXUjDMwJUTg==", -2031258006));
            var7.put(var8.getId(), new NetworkPlayerInfo(var8));
            this.wallEnemy = new EntityOtherPlayerMP(var1.field_71441_e, var8);
            this.wallEnemy.func_70606_j(20.0F);
            var1.field_71441_e.func_73027_a(-5300, this.wallEnemy);
         }

         Recovered_2s var15 = Snowy.instance.getAutoBlock();
         Method var16 = var15.getClass().getDeclaredMethod(S.d("1kuCUFaIFZsWYkKLiky0bnUbeD1rIQ==", 447622805), Minecraft.class, EntityPlayerSP.class);
         var16.setAccessible(true);
         double[][] var17 = new double[][]{{40.0, 2.5, 1.0, 1.0}, {50.0, 3.5, 1.0, 0.0}, {60.0, -2.5, 1.0, 0.0}, {70.0, 2.5, 0.0, 0.0}};

         for (double[] var12 : var17) {
            if (this.ticks == (int)var12[0]) {
               if (var12[2] == 0.0) {
                  var2.func_71165_d(
                     String.format(
                        S.d("pmIHmbJLtFa4MX1y/nrTPQlMRqOp5axWD9m3AxPX4UC6Rz6XuixB4/7ZA8FQNlgll/dhgxd9", -1116207745),
                        var3 - 1,
                        var4,
                        var5 - 1,
                        var3 + 1,
                        var4 + 2,
                        var5 - 1
                     )
                  );
               }

               var2.field_70177_z = 0.0F;
               this.wallEnemy.func_70080_a(var2.field_70165_t, var2.field_70163_u, var2.field_70161_v + var12[1], 180.0F, 0.0F);
            }

            if (this.ticks == (int)var12[0] + 5) {
               boolean var13 = (Boolean)var16.invoke(var15, var1, var2);
               this.wallLog
                  .append(
                     String.format(
                        S.d(
                           "wnoAPjctM8XpAhwdny00QhUIiHzLfEyVYnJoHoRgELDkjDBxIAm33dfsrK1AO0+Jy85DDR/6pO6wBjUQoT2Gz0APH+svKXCM/X2NLVVdQ+PPrd7iscWWeU4eDGUzl/qFQ0cxlVv3i07U6W9PgcGOBg==",
                           1630965336
                        ),
                        var12[1],
                        var12[2] == 1.0 ? S.d("fbQnl1zvXayFuPKY", 2078544553) : S.d("yyXlgg3X3rQ=", 1187449415),
                        var13,
                        var12[3] == 1.0,
                        var13 == (var12[3] == 1.0) ? S.d("fuGcAg==", -1034058249) : S.d("H8FPVheNNT/VpA==", -1744940748)
                     )
                  );
            }
         }

         if (this.ticks == 80) {
            Files.write(
               new File(var1.field_71412_D, S.d("dO8B2aqSvsuyfyihqB0mTA==", 188042514)).toPath(),
               this.wallLog.toString().getBytes(S.d("SwZD6Ip12lTXFQ==", 190889004))
            );
            var1.func_71400_g();
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void antiPearlTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;

      try {
         var1.field_71474_y.field_82881_y = false;
         Recovered_2o var3 = (Recovered_2o)field(Snowy.instance, S.d("E5v7+JTjWuLhWz1b62bHcpKY1cS5iW4cVHlhiOE5", -884523841));
         z var4 = (z)field(Snowy.instance, S.d("8Eh8fhFNNRIXk+UNCv5gEp6e9+I/wF5EUu/zng5hgSk=", 1986607994));
         Scoreboard var5 = var1.field_71441_e.func_96441_U();
         if (this.ticks == 5) {
            this.apWasOn = var3.enabled();
            var3.setEnabled(true);
            var2.func_71165_d(S.d("6bwb+vTmAJJJHx4chtrRjvvQ", -1610715027));
            var2.func_71165_d(S.d("Vl+wZIAQjobn/dVnUZBb0pP7hozbIc+zf7iY3Metlu/P0pjycur5lC2XQ0DqQg==", -977743706));
            var2.func_71165_d(S.d("EkdUA+f67LGRZmdlxhEmor3c+g2tVYzZofq0CXj1KtqjyDsmfVqtFzH/fA6O9SWgWWODMl2zKYmMM7I5dmQ=", -265801113));
            ScoreObjective var6 = var5.func_96518_b(S.d("+zrflsZPIYJ5vvhW4mI=", 2091860284));
            if (var6 == null) {
               var6 = var5.func_96535_a(S.d("PyKg+GqJBDaX+og/g5M=", 1404243556), IScoreObjectiveCriteria.field_96641_b);
            }

            var6.func_96681_a(S.d("r/Ew28H7hzvJoWWGbIIhdg==", -1060858714));
            var5.func_96530_a(1, var6);
            var5.func_96529_a(S.d("Mt11x6acRBTKbtkRYf0UXvi10U+SYjAw", -1244448371), var6).func_96647_c(2);
            var5.func_96529_a(S.d("uiBcoAYwEwq0WvvDck23IRfm", 323215203), var6).func_96647_c(1);
         }

         if (this.ticks == 30) {
            var2.field_70177_z = 0.0F;
            var2.field_70125_A = -20.0F;
            this.apLog
               .append(
                  String.format(
                     S.d("rCXDVyj2q7BbC+gl9UMJZyBj2FdQY6Y03TY7tgpiOitlH62PGpFQC/cAZ2nsD9KpPQMLS23VvHq9HMgK3tI=", -1930607055),
                     var2.field_70165_t,
                     var2.field_70163_u,
                     var2.field_70161_v,
                     var4.inBedWarsGame()
                  )
               );
         }

         if (this.ticks == 40) {
            this.apLog
               .append(
                  S.d(
                     "t7VqMyhv9zPdn2gRce3iEBKMWMcJ1HcPyhJFux7TJBbJUE9YoJU6ynpN9fruQIxZKo/hplaFepKx/TFFWxC87Qd98FE3JfJAkFSyi+6V1dPuW7Cp6EMrf5w1b0itgXC7BjvcIQ6T46QX9+cfZT5xytgmIQZFQc2st6k=",
                     961865809
                  )
               );
            var2.func_71165_d(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "QhlIkbSv4L7CVM9Yn50Lw8hcFXsHbW28eFEmF0IZKKX5r4ihYcj+jiQ8+tAT+7tPdqjBbCEWfE+3RhDDUj72BPXX2yq7GuzQSDFFXyBENT2zuKhwUbR+87xe/8EWb5rFLuB8LTr+OtrYEeHeob8rwjf3QI660EqejExuRaZo",
                     1739257527
                  ),
                  var2.field_70165_t + 30.0,
                  var2.field_70163_u + 14.0,
                  var2.field_70161_v - 20.0
               )
            );
         }

         if (this.ticks == 110) {
            float var24 = (float)Math.toRadians(var2.field_70177_z);
            float var7 = (float)Math.toRadians(var2.field_70125_A);
            double var8 = var2.field_70165_t - Math.cos(var24) * 0.16;
            double var10 = var2.field_70163_u + var2.func_70047_e() - 0.1;
            double var12 = var2.field_70161_v - Math.sin(var24) * 0.16;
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
                     "9UOKNS4pUSxQgvXUHpGX3XulWtaEZ/QzhzJAkzfor87Ih/vOapc6bnnsdSDba82ibUwRMIAP5wk+amZmAGLh1lkdyvNfDiB0pqcsppXmlYW+teBWMCVG6uGtxyqGRlYYvDZkhbeIrIAwGUzKmPMxRQ==",
                     -247338763
                  )
               );
            var2.func_71165_d(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "66BJVBQPLxA8lXplKdTdk+Oqjubj1vNf0wZqnlGDELzDqK6Phz4SF+7OlW4QU79Mid9rQAcQDwRtVdPCcPaXEDJ3IAye4emJvxQOEJ4+XhvRN6ZWY8WRYT77UgWgh6Pgthmg49Bb8UNKu0rOE6Dwg9r7gEVk0t+GQCumWZoeahKSQQ==",
                     -1469103464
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
            String var27 = S.d("Tui9IJynQ5wJWh3Jv/4=", 1607604192)
               + var25.getPearlsSeen()
               + S.d("bFVCRSfTIaOagD1Y9F+edQ==", 1135219043)
               + var25.getTargetId()
               + (
                  var25.getTargetId() == -1
                     ? S.d("LtlTesTR0o53VvjPJsAF8g==", -831495014) + var25.getLastReject()
                     : S.d("YTHUjAgDYhWyLMr2hOOoLOcS", -773184744) + var25.getTargetThrower() + S.d("2gLDyHvrSBPFRAiG", 1851907783) + var4.getGate()
               );
            String var28 = var27.replaceAll(S.d("Y8fv68GxCu7GRkgfWMn5lA==", 747954781), S.d("8nM=", 1920548443));
            if (!var28.equals(this.apLast)) {
               this.apLast = var28;
               this.apLog.append(S.d("cRA=", 2058208349)).append(this.ticks).append(S.d("XguLxA==", -2100823783)).append(var27).append('\n');
            }
         }

         if (this.ticks == 190) {
            Files.write(
               new File(var1.field_71412_D, S.d("XG+uLfKiWAnNzmwJnPVTpamXhxfy+ggYpS0=", -244894897)).toPath(),
               this.apLog.toString().getBytes(S.d("6hYNfkWyZHCHww==", -1389178451))
            );
            var3.setEnabled(this.apWasOn);
            ScoreObjective var26 = var5.func_96518_b(S.d("o6oUMEQ/HR6ABlOG8eI=", -693625864));
            if (var26 != null) {
               var5.func_96519_k(var26);
            }

            var1.func_71400_g();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.func_71400_g();
      }
   }

   @SubscribeEvent
   public void onDropdownFrame(TickEvent.RenderTickEvent var1) {
      if (this.ddCounting && var1.phase == TickEvent.Phase.END) {
         this.ddFrames++;
      }
   }

   private void ddMouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new ScaledResolution(var1).func_78325_e() * (Float)field(this.ddGui, S.d("q/jL5CjPN/fBoleMLwk=", -445389014));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.field_71440_d - 1 - Math.round(var3 * var4));
   }

   private Tab.Module ddModule(String var1) {
      for (Tab var3 : ClickGui.allTabs()) {
         for (Tab.Module var5 : var3.modules) {
            if (var5.name.equals(var1)) {
               return var5;
            }
         }
      }

      this.ddLog.append(S.d("JctzeIZJ/WYjRm/WqLVefuPMX4A=", 2133189534)).append(var1).append('\n');
      return null;
   }

   private void ddShot(Minecraft var1, String var2) {
      ScreenShotHelper.func_148259_a(var1.field_71412_D, var2, var1.field_71443_c, var1.field_71440_d, var1.func_147110_a());
   }

   private static Object ddStatic(String var0) throws Exception {
      Field var1 = DropdownGui.class.getDeclaredField(var0);
      var1.setAccessible(true);
      return var1.get(null);
   }

   private List<Object[]> ddRows() throws Exception {
      ArrayList var1 = new ArrayList();

      for (Object var3 : (List)field(this.ddGui, S.d("kC/CjG/byLg=", -1301704786))) {
         var1.add(
            new Object[]{
               var3,
               field(var3, S.d("w79p6PdqjhvyHn6X", 1532107601)),
               field(var3, S.d("TroXVammlQBi7xs0eoc=", -1187723403)),
               field(var3, S.d("QmZiG68lgAA=", -597326221))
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
            var1.field_71474_y.field_82881_y = false;
            this.ddInputPasses = 0;
            this.ddFrames = 0;
            this.ddCounting = true;
            var1.func_147108_a(new GuiScreen() {
               public void func_146269_k() throws IOException {
                  ShotTour.this.ddInputPasses++;
                  super.func_146269_k();
               }

               public void func_73863_a(int var1, int var2x, float var3x) {
                  this.func_146276_q_();
               }
            });
         }

         if (this.ticks == 45) {
            this.ddCounting = false;
            this.ddLog
               .append(
                  String.format(
                     S.d(
                        "qVrE2aeoF8tSP3xvn4rIOjdSCf5A1bJOK3Cp5gQtflgxRfR8RCqsDJmt0F21H98DrR+YBfJGOx1yz+MXcMywbmZoaTdDRCpvuDaO6xSDp2XHUPWFgSrheWogGxf6mdU399k+M8yC/OyUDJzHDqpPy6b1hUg+yLguMeki45zwUom5PdCBQDhkKiPXZySZlxrbSPpaXeUd/SCsyWMEARLjvhgdgUsLoLYgQ0E36idMwMQBLGQVUS+q3p1DSP0=",
                        916932013
                     ),
                     this.ddInputPasses,
                     this.ddFrames
                  )
               );
            var3.styleProp().set(S.d("pZziNOSxklViI7Mnb8TMYA==", -2087498277));
            var2.delete(S.d("M4Lq/WLQMEkOJnvrzbuEqCdyjdkL9YPgbGpY8mNba1JkLuls", -751408448));
            this.ddLog
               .append(S.d("CS7mQglWfqFmpPi3qg+TNg==", 1230261783))
               .append(var2.create(S.d("4kjtdEuEZwbMGeSQeGvDfC8B+zY3/VCqd4UagKMIvps65Iaf", -968243216)))
               .append('\n');
            this.ddLog
               .append(S.d("0uwrx8YawZ0iqXp9", -1501256054))
               .append(var2.load(S.d("rKdvgs9xQVANbw5I0e5nLKk+nLWbw1SvCKrOt5TfP7meXON2", 796460669)))
               .append('\n');
            this.ddLog
               .append(S.d("w0QmW93BG2jY8qpXwnLNe12ATJYa4mdRyvTK2dIaWvL6tV2Y", -1926834045))
               .append(var3.style())
               .append(S.d("NmmQVvu1RCehV4sDtBxSzhrEGPhCMToP", 1829962928));
            if (!ClickGui.isFavorite(S.d("28oN2w5rrBQp6WTC89MjgLqoixw=", -1064423294))) {
               ClickGui.toggleFavorite(S.d("mcU8fempON6JNVc0c68zFG1X4os=", 1025976691));
            }

            Method var4 = ClickGui.class.getDeclaredMethod(S.d("05Kgba3AYyFFpA9Szni/lbEtIlvXAGr1st2Qmgu1vJWUsg==", 1873588535));
            var4.setAccessible(true);
            var4.invoke(null);
            this.ddGui = (DropdownGui)var1.field_71462_r;
            ((Map)ddStatic(S.d("3cTZDx5pSU8=", 1853408104))).put(S.d("d2raLgah2QOYdXys", -572352752), 330);
            ((Map)ddStatic(S.d("cUefCfgW/d4=", 507762333))).put(S.d("o1ybHrndCs622fi5", -993354678), 150);
            List var5 = (List)ddStatic(S.d("UM5Un2eVKhXHfg==", -1768254386));
            var5.remove(S.d("dOTiIbWjOfO4Tqmo", -837371683));
            var5.add(S.d("9dDOLkWCmSaCbZTR", 426043986));
            Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
         }

         if (this.ticks == 65) {
            this.ddShot(var1, S.d("Elh1Io5Hn0rm3NqlO/DeGtqv3jkhJIGEWVHAzqFkwi8MeW/+LmDMIT5BcVk=", -991559998));
            this.ddLog.append(S.d("OEWcKKEkel3eQvME1oEqlg==", 1697166369)).append(field(this.ddGui, S.d("6nj4vqGcYxz7fCGeFog=", -909985184))).append('\n');
            Set var13 = (Set)ddStatic(S.d("LZQl23RKnutvKzPr", 1892429221));

            for (String var8 : new String[]{
               S.d("kqH6o0QQA6/nhwINkeEptLjjH19Lvhn3PQl1+2ukZYlK/Q==", -1037174747),
               S.d("Ibpxc1QttHDtuTYb3Aj3k6UUxCUwR3WVuaP4KX2HBwk=", -688986075),
               S.d("2SyOWeAPFy6XaL2TsIfwblXiPCC4y7e5xs/SPQ==", 1342000020),
               S.d("gV5du216CRUGwJx95YBoA8NmJX71qOx+a+kZdVfV", -898384882),
               S.d("ocSx07M5psa9XOkkaNUkpD3hVSo=", -2073820849)
            }) {
               var13.add(var8);
            }

            Setting var18 = this.ddModule(S.d("LVJMy3K6cxQQGzegVSQ=", -60647829)).sections.get(0).settings.get(0);
            Field var24 = var18.getClass().getDeclaredField(S.d("EaAqcQi6oOR0zl6ALMXesQ==", 1096357099));
            var24.setAccessible(true);
            var24.set(var18, true);
            Field var30 = var18.getClass().getDeclaredField(S.d("fnV6O5qQuOgrqgiW", 1724424009));
            var30.setAccessible(true);
            var30.set(var18, S.d("8OIUDfI88V/0RkdNYtjj+pnEezGCeDruB75egA==", -1399905146));
            Tab.Module var33 = this.ddModule(S.d("qd/5eKMYT9B4PqOlKy6OWA==", 2076417622));
            int var9 = 0;

            for (Tab.Section var11 : var33.sections) {
               var11.open = var11.sub == null && var9++ < 2;
            }
         }

         if (this.ticks == 85) {
            this.ddShot(var1, S.d("dljsKvABvgnohfkcuvoZB+U6eNSn82qdaaAKV1MXo3KbT0LAiag7Cb3azmMrFw==", -602439807));
            Object[] var14 = null;

            for (Object[] var25 : this.ddRows()) {
               if (var25[2] instanceof Setting.Mode && S.d("O727TaNwcNtglMVaB8nBIg==", -904346242).equals(((Setting)var25[2]).label)) {
                  var14 = var25;
               }
            }

            if (var14 == null) {
               for (Object[] var26 : this.ddRows()) {
                  if (var26[2] instanceof Setting.Mode && S.d("foTi7o2l1xc=", -987618613).equals(((Setting)var26[2]).label) && var14 == null) {
                     var14 = var26;
                  }
               }
            }

            if (var14 != null) {
               Setting.Mode var21 = (Setting.Mode)var14[2];
               int var27 = (Integer)field(var14[0], S.d("PJQ=", -128731815));
               int var31 = (Integer)field(var14[0], S.d("HEs=", -389854060));
               int var34 = var27 + 6 + Math.round((var21.box[0] + var21.box[2] / 2.0F) * 0.62F);
               int var35 = var31 + Math.round((var21.box[1] + var21.box[3] / 2.0F) * 0.62F);
               Method var36 = DropdownGui.class
                  .getDeclaredMethod(S.d("CizGps2zgjILb3sIbO0mrOdh5dLCR8yq", -714623583), var14[0].getClass(), int.class, int.class, int.class);
               var36.setAccessible(true);
               var36.invoke(this.ddGui, var14[0], var34, var35, 0);
               this.ddLog
                  .append(S.d("hRdzWBDecg/acGVcA2VUIrJpe2wLWeFayDtbeVWB", -221373838))
                  .append(var21.label)
                  .append(S.d("2r1VBQ==", -2044703739))
                  .append(var21.options().length)
                  .append(S.d("+Mg5eSRin/0omfWjuJZg9n6PSquJDEeDVzRpq0bdvaM=", 43561012))
                  .append(field(this.ddGui, S.d("SmXck9xrELy/T/3UfrQXhQ==", -659577317)) != null)
                  .append('\n');
               float[] var37 = (float[])field(this.ddGui, S.d("mmmc35/vRKBKuE/n5Zk=", 1270907637));
               this.ddMouseAt(var1, var37[0] + 10.0F, var37[1] + var37[3] + 12.0F);
            }
         }

         if (this.ticks == 100) {
            this.ddShot(var1, S.d("jDog+/WJpSLj6C11mWO4UsvRdBTii2/8WYHvJk5e9m2pJDdtk/p1GcwbjZEFxXGM", 2132229954));
            Field var15 = DropdownGui.class.getDeclaredField(S.d("Z5GmhkRD9Z9UAU7IGaoFPw==", 1263002422));
            var15.setAccessible(true);
            var15.set(this.ddGui, null);

            for (Object[] var28 : this.ddRows()) {
               if (var28[1] instanceof Tab.Module && S.d("dqb1k9nP/e5dlmuUoRxskA==", 281729449).equals(((Tab.Module)var28[1]).name)) {
                  this.ddMouseAt(var1, (Integer)field(var28[0], S.d("6YI=", 2007273988)) + 30, (Integer)field(var28[0], S.d("LFw=", 1792989660)) + 7);
                  this.ddLog.append(S.d("L4COM+n6WNR2c/gBcPKG6KyBJjsa3DpMslOXu3RvL1stN1vacPHtdw==", 284844142));
               }
            }
         }

         if (this.ticks == 115) {
            this.ddShot(var1, S.d("LJjARNlfn4eOdQldZTB8gUf5zmdlP8Gqynxvh5Q62ox6AOemFCQWEN19wZk=", -1868863868));
            Map var16 = (Map)ddStatic(S.d("JrBJKvxWPQGu/yTT", 2142068191));
            Map var23 = (Map)field(this.ddGui, S.d("9LqLDlnQqk3E3wpkp7S6eX2W", 728623681));

            for (Entry var32 : var23.entrySet()) {
               this.ddLog
                  .append(S.d("T3T11lifXiJCyp+QAPkfCh/Rvbc=", 2001879324))
                  .append((String)var32.getKey())
                  .append(' ')
                  .append(var32.getValue())
                  .append('\n');
               if ((Float)var32.getValue() > 0.0F) {
                  var16.put(var32.getKey(), (Float)var32.getValue() / 2.0F);
               }
            }

            Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
         }

         if (this.ticks == 125) {
            this.ddShot(var1, S.d("uvCAIsvP5uduXljsW/E2d4IfncZLnsdRnnJ7moRV29XmbTBqiGcLlDAdlRw/pw==", 1975897026));
            var1.func_147108_a(null);
            this.ddLog.append(S.d("atdFaNiKAZFnRfjfkBA0H5p8E/6aNK4WFaSYEw==", 1416581352)).append(var3.dropdownLayoutProp().getString()).append('\n');
            ((Map)ddStatic(S.d("6iQAoV2JhlxX+CRu", 1021898888))).clear();
            ((Map)ddStatic(S.d("sfLfIUdsjNI=", 1134455974))).clear();
            ((Map)ddStatic(S.d("lgPseEo4TIM=", -810223365))).clear();
            ((List)ddStatic(S.d("CloZc3qFq7AZcg==", 212124275))).clear();
            var3.dropdownLayoutProp().set("");
            ClickGui.toggleFavorite(S.d("/jpz9w/848oJrS2fmOG/2NFZWIk=", -870995787));
            var2.delete(S.d("zfEQP8yHtFd1YeIZdEd/k5VW3nQ9aUSezjw4ueunX/jciAWv", -1460301945));
            var3.styleProp().set(S.d("KnVzd3WS9Nmgut7f", 31763503));
            ((Set)ddStatic(S.d("lG1xuYS8xicNDDZS", -714946336))).clear();
            ClickGui.markDirty();
            ClickGui.persist();
            Files.write(
               new File(var1.field_71412_D, S.d("N7lEfxz9luy2xISftFbsnPXTMFXZ5BUK", 1946580283)).toPath(),
               this.ddLog.toString().getBytes(S.d("AAabzwp0Uw2mJg==", -1248522873))
            );
            var1.func_71400_g();
         }
      } catch (Exception var12) {
         var12.printStackTrace();
         var1.func_71400_g();
      }
   }

   private void configTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      Profiles var3 = var2.getProfiles();
      Recovered_3x var4 = var2.getOverlayManager();
      Property var5 = var2.getEntityDistanceConfig().getEnabledProp();
      EntityPlayerSP var6 = var1.field_71439_g;
      if (this.ticks == 3) {
         var1.field_71474_y.field_82881_y = false;
         if (var4.isOverlayVisible()) {
            var4.toggleOverlayVisible();
         }

         var5.set(false);
         var2.getEntityDistanceConfig().sync();
         var3.delete(S.d("B2FEz2YtFu4=", 47794663));
         this.cfgLog.append(S.d("GQ7SAPnbHtEvISLtmpXcqA==", -419391252)).append(var3.create(S.d("Iwjjv9SK1e0=", 498298305))).append('\n');
         var4.toggleOverlayVisible();
         var5.set(true);
         var2.getEntityDistanceConfig().sync();
         this.cfgLog
            .append(S.d("s6li5fcFN9UPAv2xdwidS5v5Z/5MpVu4TKcpZ+B0bUzZjVdwjdWFe0TP", -1627364564))
            .append(var4.isOverlayVisible())
            .append(S.d("KHtmLODBDHH/VSt5lB5zHoQS9Nc=", 1710920601))
            .append(n.enabled)
            .append('\n');
         this.cfgLog.append(S.d("W3FpKaIESNvjw0Wc", 323290691)).append(var3.load(S.d("YzXZVxa8G+Y=", 1263474217))).append('\n');
         this.cfgLog
            .append(S.d("O1Kz66EfJ/OMrL2zWEYXdqIimFbgufaxRqkOgGa5lBXY+M2xm5fOyA==", 556837488))
            .append(var4.isOverlayVisible())
            .append(S.d("dcC7jxi8rLt+wqDv1XhAs6P27ZY=", 33087568))
            .append(n.enabled)
            .append(S.d("7SNCZ18kPKMY9yALR0MzTQXSperUWB+mlVF5Tg==", -23922343));
         var6.func_71165_d(S.d("CkHHReL/VLc4lNH2XJSVISm4", -645856819));
         var6.func_71165_d(S.d("0qBCS8QycY9X6bo6N6mJy2IYGZnByU2Pujd2wyk/uQKPk78agvyQ61OeJDw=", -303352141));
         var6.func_71165_d(S.d("kxeqdj0NgbRBFk0VmZ08DVQB7zeRoRpoQSLbHg//ATU=", -2051359860));
      }

      if (this.ticks == 8) {
         var6.field_71071_by.field_70461_c = 0;
         var2.getRankBegger().enabledProp().set(true);
      }

      if (this.ticks == 11) {
         this.cfgLog
            .append(S.d("1pPmQWLoySmOwJna//xRKojjFYjVAzhz42DSc6d9CEGUTRzY", 939978361))
            .append(var6.field_71071_by.field_70461_c)
            .append(S.d("pI88h17XFuDJ7TlAb3Rvf8Lr", 1116792587))
            .append(var6.field_71071_by.func_70448_g())
            .append(S.d("nKE743xSZNbzCMunqzCaAjnjma3+WrD7BGrM1qD9IaT60zp2HHs=", 1867611122));
         var2.getRankBegger().enabledProp().set(false);

         try {
            Method var7 = ClickGui.class.getDeclaredMethod(S.d("3EHk/Dd2F9nZlmOEKjheJTTxW8vRYyBhQ10ISsN4yKxNbQ==", -716501402));
            var7.setAccessible(true);
            var7.invoke(null);
         } catch (Exception var18) {
            this.cfgLog.append(S.d("EvvlWFFpXLgSHJHM6Yd3lukhnsKny4sI3KwC1iLfUGE=", -385560035)).append(var18).append('\n');
         }

         ModernGui.showPage(S.d("Bm8ovh0PgLVGwsiK", -953096445), S.d("T4xMSf8uZa0m+MuUoD8=", 53196089));
         var1.func_147108_a(new ModernGui());
         Mouse.setCursorPosition(var1.field_71443_c - 4, var1.field_71440_d - 4);
      }

      if (this.ticks == 35) {
         File var20 = new File(
            new File(var1.field_71412_D, S.d("39vWJKa7Nt1A0NcvOn5NCgZhXaDRgw==", 1696478968)), S.d("12PSk7hVRvmFryAip5FvHpemPVVoqav15feEibVB", 215404160)
         );
         var20.delete();
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("216obOxRClPkRjWZjMSULJwVK4FsGxgti28bovcd", -1505882721), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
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

            this.cfgLog.append(S.d("pqGE4+0JR1LInBbbasLGJSKteJVzN9wOj1fbRpFh", 647167574)).append(var9).append(',').append(var10).append('\n');
            if (var9 >= 0) {
               Mouse.setCursorPosition(var9, var1.field_71440_d - 1 - var10);
            }
         } catch (Exception var19) {
            this.cfgLog.append(S.d("uQygnhcxwLraWCdtALQa2hi/wmGWJ7chhy0=", 1854321147)).append(var19).append('\n');
         }
      }

      if (this.ticks == 60) {
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("01wnyhD/lHZw4uaeWqbv/gh+CVloiYV5h3aNdbfy", 838000241), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
         );
         this.cfgLog.append(S.d("Tc29Pf6ydAL22ebs", 481971667)).append(Setting.hoverHint).append('\n');
      }

      if (this.ticks == 62) {
         var1.func_147108_a(null);
         this.cfgLog.append(S.d("kdBkT/epHdUCGucRv14ovQ==", -1833511729)).append(var3.delete(S.d("XteK2cQsIp0=", 446184112))).append('\n');

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("4Yj3WFtlUTfQT5aK0ec=", -377079446)).toPath(),
               this.cfgLog.toString().getBytes(S.d("ZDzCX6QRM1/gXg==", 565411365))
            );
         } catch (IOException var17) {
            var17.printStackTrace();
         }

         var1.func_71400_g();
      }
   }

   private void autoToolTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.clutchX;
      int var4 = this.clutchZ;
      int var5 = this.nukerY;
      Mod var6 = null;

      for (Mod var8 : Mods.all()) {
         if (S.d("1Qw0Pio4P6IYRy9WcQsIMcRh", 113587221).equals(var8.name)) {
            var6 = var8;
         }
      }

      Property var11 = null;

      for (Mod.Option var9 : var6.options()) {
         if (S.d("aT9u1GIdeEMrBZVGv6Q/Xw==", 457344260).equals(var9.prop.getName())) {
            var11 = var9.prop;
         }
      }

      if (this.ticks == 20) {
         var1.field_71474_y.field_82881_y = false;
         var3 = this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         var4 = this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var5 = this.nukerY = 60;
         var2.func_71165_d(S.d("CuRN/zPGJ0ooOUotmrDwJFgpJeEezQ==", -868029215));
         var2.func_71165_d(S.d("IVk7Pimj3ul1XOg4inuoznXD", 1526667631));
         var2.func_71165_d(S.d("Jyy2AEH4qb0YQfhhWikPYBLzgvDu1sWbVhyDnka6mpcjOeiry5747u05qNE=", -675561224));
         var2.func_71165_d(S.d("JD6hKJQFu00yFviRXYC5f4TO46ZjfBjByglheqWkX7JlqzXBPWFVGFEpmVj1nAXu", 2069558766));
         var2.func_71165_d(S.d("4BbfV+5L0JJEo7NjrBcdH1xe7+gzsbtKlw+gGbhZ", 2120038109));
         var2.func_71165_d(
            String.format(
               S.d("DCpFzqkDhAhZaKSQ6/UqxFRPTk1Dr9Q6TXqXaGTiWFkfKUx/ciGI5PGHB43dIHnqJXDeclWy", 1206568931),
               var3 - 2,
               var5,
               var4 - 2,
               var3 + 4,
               var5 + 3,
               var4 + 2
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("hqEG89SmcX2hB3f9b9Vb6/mKLGwKJAjlp0WIaF3B2nNJjqjh/8+AZOgvQestThtWq4SJ4JOlmQAkvA==", -2141472675),
               var3 - 2,
               var5 - 1,
               var4 - 2,
               var3 + 4,
               var5 - 1,
               var4 + 2
            )
         );
         var2.func_71165_d(String.format(S.d("KMZeHfYNvykKlkITeW8HCvLMWim3iOHvZn3ckQQWwFl51Hn95xn0ieQKM+b9ISfwUQRxUqyl", 937360923), var3 + 2, var5 + 1, var4));
         var2.func_71165_d(String.format(S.d("kUigzpprdDwGADp0nqYL8+d2bN+qoGZAahv0oiqA6wpuosbPtJj8ivAFxaj/egX77rg=", 1433105867), var3, var5, var4));
      }

      if (this.ticks == 30) {
         var6.enabledProp().set(true);
         var11.set(true);
         var2.field_71071_by.field_70461_c = 0;
      }

      if (this.ticks >= 32 && this.ticks < 60) {
         var1.field_71415_G = true;
         KeyBinding.func_74510_a(var1.field_71474_y.field_74312_F.func_151463_i(), true);
      }

      if (this.ticks == 42) {
         this.toolLog
            .append(S.d("XCQ7ZuyrHiS+0/b4aDK8HTqCR+bzpCurxpZh2be+2ldccSGc+N78J+mhpuIOmw==", 41808976))
            .append(var2.field_71071_by.field_70461_c)
            .append(S.d("7/HySYBMIYvxqhCORRjf3X0TuE0DeuPT6yLtcFBwYxE=", 1759614255));
         var2.func_71165_d(String.format(S.d("Rv7mFzFRvZjBqcoypD4KlrNZtzqP3yUo4ctoDbMcO8hoETqIZ2K2m8NLhMd3nQ==", -584123699), var3 + 2, var5 + 1, var4));
      }

      if (this.ticks == 47) {
         this.toolLog
            .append(S.d("UfbAZFd1nia6jFXkQivsfgE77lJnBaYjo5JncgZ5p0NAuZF25+GSKeFLp8IqQA==", 984924561))
            .append(var2.field_71071_by.field_70461_c)
            .append(S.d("C9NTLT3N5/ivOJsgwzt34bKKRJFDYfEum4x8aQ==", -1360465501));
         var11.set(false);
      }

      if (this.ticks == 50) {
         this.toolLog
            .append(S.d("dFG+fwvKFv+Onxumcuo7fQg5/48o7SZcqu5zL1fQWuL+ykmk68Iqo4NHUQhK/dY/aXpP8ex7", 1119658387))
            .append(var2.field_71071_by.field_70461_c)
            .append(S.d("qRtfv6SThPJe8xBzD9ngGrVYXJ3dxk/7U5fmtGPl7/k=", 1956364544));
         KeyBinding.func_74510_a(var1.field_71474_y.field_74312_F.func_151463_i(), false);
         var6.enabledProp().set(false);

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("N+csJ90v3uyUqfoZQaifyJPqn2lmIPne", 2024243683)).toPath(),
               this.toolLog.toString().getBytes(S.d("mTPIdiuXBuf6cQ==", -276663121))
            );
         } catch (IOException var10) {
            var10.printStackTrace();
         }

         var1.func_71400_g();
      }
   }

   private void bedBreakTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = MathHelper.func_76128_c(var2.field_70165_t) + 2;
      int var4 = MathHelper.func_76128_c(var2.field_70163_u);
      int var5 = MathHelper.func_76128_c(var2.field_70161_v);
      if (this.ticks == 30) {
         var1.field_71474_y.field_82881_y = false;
         var2.func_71165_d(S.d("iX6dJB3DverBajT8ehJrXyrQJ1xSIQ==", 1603397471));
         var2.func_71165_d(String.format(S.d("GL+Zzr9PUrmOr5RnAXKGMxaGb21j9DvzB8vlxEg6jSSZdxdmzv3GLbYTo7fboUPJ", 2006922958), var3, var4, var5));
         var2.func_71165_d(String.format(S.d("fi2EfVxLRmBbChacUvDt534Y34pwTm2C4num/hvkeYtmj2Ty5gezitToOValgIqa", 1139971542), var3, var4, var5 + 1));
         InboundPackets.watch(new InboundPackets.Watcher() {
            @Override
            public void seen(Packet<?> var1) {
               SPacket var2x = Packets.received(var1);
               if (var2x instanceof S23) {
                  ShotTour.this.bedLog.append(S.d("m+cqx9bTAmE=", -411108282)).append(((S23)var2x).block).append('\n');
               } else if (var2x instanceof S22) {
                  ShotTour.this.bedLog.append(S.d("HlHA6c9LhBk=", -1903060004)).append(((S22)var2x).blocks).append('\n');
               }
            }
         });
      }

      if (this.ticks == 50) {
         this.bedLog
            .append(S.d("uIJSklwOZeSu6KuhMArsNw==", -1300470224))
            .append(new com.snowy.script.Block(var3, var4, var5))
            .append(S.d("qr+kjq/r", -812043316))
            .append(new com.snowy.script.Block(var3, var4, var5 + 1))
            .append('\n');
         var1.field_71442_b.func_180511_b(new BlockPos(var3, var4, var5), EnumFacing.UP);
         this.bedLog
            .append(S.d("X7RZLScZGZS9pVyYRc+jOjhR9JBILKSaIeoFK6Jq22vgXLi+YaGCGQ==", -793075948))
            .append(new com.snowy.script.Block(var3, var4, var5))
            .append('\n');
      }

      if (this.ticks == 70) {
         try {
            Files.write(
               new File(var1.field_71412_D, S.d("+knRXXvT40mLiawliq/Q790RKagmm6l1", -984555342)).toPath(),
               this.bedLog.toString().getBytes(S.d("Nb5cUKz10u8QsA==", -377138931))
            );
         } catch (IOException var7) {
            var7.printStackTrace();
         }

         var1.func_71400_g();
      }
   }

   private void timerTick(Minecraft var1) {
      if (this.ticks == 30) {
         var1.field_71474_y.field_82881_y = false;
         var1.field_71439_g.func_71165_d(S.d("hX54P+KoSYdvMV1nBKkegmLbOgxiig==", 958014057));
      }

      if (this.ticks == 40) {
         for (Mod var3 : Mods.all()) {
            if (S.d("QhGmcED50u34eA==", -1535411372).equals(var3.name)) {
               setOpt(S.d("hKmbt/lJptLN2Q==", 163598347), S.d("/5Fd068lIrrsLA==", 857469149), S.d("oui/AIvJ", -591764654));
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
         Minecraft var2 = Minecraft.func_71410_x();
         String var3 = var2.field_71462_r == null ? S.d("OiGEzPq9Sqo=", 1238509532) : var2.field_71462_r.getClass().getSimpleName();
         this.timerLog
            .append(S.d("mie6dG1mhKRVdw==", -1193627886))
            .append(this.timerStep)
            .append(S.d("+SER36qgDED7TU5CekFsiA==", -173103957))
            .append(this.ticks)
            .append(S.d("m5+ym+rTlzjCQPciYrqgTXO+mCiA2oss", 665694370))
            .append(this.timerFrozenTicks)
            .append(S.d("/LAC3+LRHeB650ykMfkaK30b", 2113115688))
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
               this.timerLog.append(S.d("wyFAZgI8nHeIrmVo", -2053645528)).append(var2.field_71456_v.func_146158_b().func_146238_c()).append('\n');

               try {
                  Files.write(
                     new File(var2.field_71412_D, S.d("uWcdWeiuG5E2c/pmFmGkwVFh", -1376204291)).toPath(),
                     this.timerLog.toString().getBytes(S.d("VXEquhlj69v7ZA==", 1357588261))
                  );
               } catch (IOException var6) {
                  var6.printStackTrace();
               }

               this.timerStep = -1;

               for (Mod var5 : Mods.all()) {
                  if (S.d("3AWywJXJnIm3SQ==", 531745156).equals(var5.name)) {
                     var5.enabledProp().set(false);
                     setOpt(S.d("LiZMxlQmlFPk1A==", -1842991692), S.d("11fmdf1LLTwQDw==", 1219249171), S.d("lfAAV6F6", -2137852334));
                  }
               }

               var2.func_71400_g();
               return;
         }

         this.timerStep++;
         this.timerStepAt = System.currentTimeMillis() + 600L;
      }
   }

   private static void typeKey(int var0, char var1) {
      try {
         Field var2 = Keyboard.class.getDeclaredField(S.d("5Wmsm2fdCxtKX65ifXZS/KSt+2s=", 516749813));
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

   private void judge(Minecraft var1, EntityPlayerSP var2) {
      HashMap var3 = new HashMap();
      int var4 = MathHelper.func_76128_c(var2.field_70165_t);
      int var5 = MathHelper.func_76128_c(var2.field_70163_u);
      int var6 = MathHelper.func_76128_c(var2.field_70161_v);

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -5; var8 <= 2; var8++) {
            for (int var9 = -6; var9 <= 6; var9++) {
               BlockPos var10 = new BlockPos(var4 + var7, var5 + var8, var6 + var9);
               boolean var11 = var1.field_71441_e.func_180495_p(var10).func_177230_c() == Blocks.field_150325_L;
               var3.put(var10, var11);
               Boolean var12 = this.judgeSeen.get(var10);
               if (!var11 && var12 != null && var12) {
                  this.bridgeLog
                     .append(
                        String.format(S.d("Iu8nua9xMUj5SewLAGIqijiMn+3wloIT2wZ5m7RO4TuSQ/aKtDiVw0vAO5G+mcowY6GXKYb8hrE5gw==", 486485813), this.ticks, var10)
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
                              S.d("wkrjKtIz/xJqbWpTzWNZFFdqTo2TxewVI56M1BLxNNKmyloa/uPM6zCj5KgsXjPTk498CNSQrN9CLbDed0WUMt8gGn2UHZxOCG8=", -610946196),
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
                              S.d("GzZ7juBkOBTdTpOwoQ8D1mPJzgsMKzkTTFiSM3eSJh0jVIDgK6O8pEPwXFltLENjq5hNv4ds4ASCi8YZpRKQ4HDnZvse9B+E", -739599497),
                              this.ticks,
                              var10,
                              this.judgeSpot
                           )
                        );
                  }

                  MovingObjectPosition var21 = this.judgeEye == null
                     ? null
                     : look(var1, this.judgeEye, RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch());
                  if (var21 == null || var21.field_72313_a != MovingObjectType.BLOCK || !var10.equals(var21.func_178782_a())) {
                     this.judgeNextBad++;
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("/Xvep2KYMYXYLt7ZqKnyhTBjc0ObfrKfSLR/jpqiFZ4o9nAdEPzHUtkkpWPwMQZO6dD1umZ1cRQAr2s9iD0=", 2004451673), this.ticks, var10
                           )
                        );
                  }
               }
            }
         }
      }

      this.judgeSeen = var3;
      int var15 = t.sameLookAgain();
      if (var15 != this.judgeSame) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("WH2rOFDfUBD27nk4U5/PaH6/t7pbz9DxHvBP45m2lbwOCy3BCwnxvYiu2Y3CQiKYBz3E5tPqpAExwPNSgMA=", -1054087270), this.ticks, var15 - this.judgeSame
               )
            );
         this.judgeSame = var15;
      }

      RotationManager var16 = RotationManager.get();
      float var17 = var16.getSentYaw();
      float var18 = var16.getSentPitch();
      Vec3 var19 = var2.func_174824_e(1.0F);
      this.judgeEye = var19;
      MovingObjectPosition var20 = look(var1, var19, var17, var18);
      this.judgeHit = var20;
      this.judgeSpot = var20 != null && var20.field_72313_a == MovingObjectType.BLOCK ? var20.func_178782_a().func_177972_a(var20.field_178784_b) : null;
   }

   private static MovingObjectPosition look(Minecraft var0, Vec3 var1, float var2, float var3) {
      float var4 = MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.func_76134_b(-var3 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.func_76126_a(-var3 * (float) (Math.PI / 180.0));
      return var0.field_71441_e.func_72933_a(var1, var1.func_72441_c(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5));
   }

   private static double edgeMargin(MovingObjectPosition var0) {
      if (var0 != null && var0.func_178782_a() != null) {
         double var1 = var0.field_72307_f.field_72450_a - var0.func_178782_a().func_177958_n();
         double var3 = var0.field_72307_f.field_72448_b - var0.func_178782_a().func_177956_o();
         double var5 = var0.field_72307_f.field_72449_c - var0.func_178782_a().func_177952_p();
         double var7;
         double var9;
         switch (var0.field_178784_b.func_176740_k()) {
            case X:
               var7 = var3;
               var9 = var5;
               break;
            case Y:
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
                  "/hTPEh2wdl438zjy7SeSqXICMhhVsHtITUlZeA1PUBxpLzS9A/oZRNRBzghXm2rEr/M/zWrylXQy2pHj4vdfqr9fuYKChnLv6RuD6oPC5v4Mupe7HgPGo7Ul60V0ILYESIIqQu2i",
                  1213079949
               ),
               var1,
               this.judgeOk,
               this.judgeBad,
               this.judgeNextBad,
               this.judgeMargin
            )
         );
      int var2 = t.placements();
      int var3 = t.turnedAfterPlacement();
      int var4 = t.serverMisses();
      int var5 = t.sameLookAgain();
      int var6 = t.restored();
      this.bridgeLog
         .append(
            String.format(
               S.d(
                  "x/Sa+GzIXMuwzhzC37NeosMPfeysiJMx4xke5oljV2n/eKPfT7BGiGoyp1MvIFLxT7rJLqJbGhoRY47uXSQ5NRhHFR7PRNHxyzZcz+bJJvPEGZgkNQWHqhgUCkSmkHftnY4aimlGbQhfhNAROeMY8eD/xL7l4UBHYT6lBnGLJrHg51hoWX3kG32WJkYjX39U58KVIeSSedxeMExS+FPTYvUTxRrq25DxfstbqwRhYNsLxad9vLQ=",
                  -1811604427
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

   private static int wool(EntityPlayerSP var0) {
      int var1 = 0;

      for (ItemStack var5 : var0.field_71071_by.field_70462_a) {
         if (var5 != null && var5.func_77973_b() instanceof ItemBlock) {
            var1 += var5.field_77994_a;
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
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      GameSettings var4 = var1.field_71474_y;
      var4.field_82881_y = false;
      var1.field_71415_G = true;
      boolean var5 = var3 > 40 && var3 < 110 || var3 > 140 && var3 < 190 || var3 > 345 && var3 < 405;
      boolean var6 = var3 > 250 && var3 < 330 || var3 > 415 && var3 < 475;
      if (var5 || var6 || var3 > 210 && var3 < 230) {
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), var5);
         KeyBinding.func_74510_a(var4.field_74351_w.func_151463_i(), var6);
         KeyBinding.func_74510_a(var4.field_151444_V.func_151463_i(), var3 > 250 && var3 < 330);
         KeyBinding.func_74510_a(var4.field_74313_G.func_151463_i(), var3 > 210 && var3 < 230);
      }

      int var7 = this.clutchX;
      int var8 = this.clutchZ;
      int var9 = this.nukerY;
      if (var3 == 20) {
         var7 = this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         var8 = this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var9 = this.nukerY = 70;
         var2.func_71165_d(S.d("rtjI1utLJAtQmovkUmx1fgrEzPkzZw==", 393541325));
         var2.func_71165_d(S.d("jn4R6doJTToUK4udJu5cn6Sf", -284336175));
         var2.func_71165_d(S.d("d7KjT6IIeLDQR1Z/T0WDlXOKrBGkvXBDLZgyxhz1rZ+PO/q4ZK0=", -1703598844));
         var2.func_71165_d(S.d("z23qKfxNmptaGdbeah6HjcBk+JbtKMfIkdRsaH1yo0JRVSaGqAU=", 1016067119));
         var2.func_71165_d(
            String.format(
               S.d("GEEohkwMZyXXydT5ttanAq7gw6Pil2hir3+paFTD4HjO8Jp5R1INc26An9KB/1Ep5rnr0xyV", 449256526),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 + 3,
               var9 + 4,
               var8 + 3
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("jgv3R61OEk3VCjmcSwUtD7UAx2SeTUuSlJep65mk5+3hPWrqwjBat3qCOu4UtUBIN5hl2b/8Tdv6ww==", 1798514845),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.func_71165_d(String.format(S.d("hQZZ5/pECxBGCxvaWl/QmmsP+sCst1hvfQW07KG4PWlOtwenr2gaC7LUY5FPTQQwT1oKtA==", -375733845), var7, var9, var8));
      }

      if (var3 == 40) {
         this.woolBefore = wool(var2);
         setOpt(S.d("HJe1jiV3dZWC1cMF6Yqw+A==", -2104186370), S.d("VtDxOnuhUIE=", -2131656030), S.d("kmRDj1moLT486rEx/aLFt6PK", 252902060));
         setOpt(S.d("UZWk99CvoHQLm4sBZsVDBw==", 1269860649), S.d("aU3KqwSzsmS1DRja", -1551220889), false);
         setOpt(S.d("Olk3MO4vxZGT6HHdB4agqQ==", 169543544), S.d("atTd4BjgY8rMBg==", -1995324440), false);
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         setMod(S.d("YQf9+JaIrxRRkO3kBgUo4A==", -598884418), true);
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), true);
      }

      if (var3 >= 40 && var3 <= 110 || var3 >= 250 && var3 <= 330 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) {
         this.judge(var1, var2);
      }

      if ((var3 >= 40 && var3 <= 110 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) && var2.field_70123_F) {
         this.safeStops++;
         this.bridgeLog
            .append(
               String.format(
                  S.d("I85vZtJzeiWOBJkle4YaZPu3CIjj3bwkgcc/Mpjcvvz3t7D5kfFslIvWGTyBKsXRInf28VM1MMn+S+XlMoqQKUSPqAJd7A==", -1827606320),
                  var3,
                  var2.field_70165_t,
                  var2.field_70161_v
               )
            );
      }

      if (var3 == 110 || var3 == 405 || var3 == 475) {
         this.bridgeLog.append(String.format(S.d("QZ3RCRwz1Und+A+8qu6WGmhsvWJfqwPJ/yvLA7an7A3VXYHbSvM=", 1962054094), this.safeStops));
         this.safeStops = 0;
      }

      if (var3 == 110 || var3 == 330 || var3 == 405 || var3 == 475) {
         this.judgeReport(
            var3 == 110
               ? S.d("nJ51DBs2NQm83vePi359PZQ7", -813713908)
               : (
                  var3 == 330
                     ? S.d("zE2A3Nrxm8BhKg==", -276133570)
                     : (var3 == 405 ? S.d("MwfcJes3fE9RZxb/nRNo0Z9qq9UPQA==", -2073692178) : S.d("6VVkUgOfqhBBD7XKaUV2RMBk3f/HADNQU0yOEQ==", -1680428910))
               )
         );
      }

      if (var3 > 40 && var3 <= 110) {
         RotationManager var10 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "YwcVkwlfbNQgdLzB6AGt6bRuJm7SWysM3QIUnWExbadv1eapZtZPJuzr0yntofldVpL6vQvJHD/coDn5nVYjkqgrNidTASB8hxLaVy0YDaaPbL/tye+kzeh2BDuAFvf8SCFWewlsyxw=",
                     -1708250501
                  ),
                  var3,
                  var2.field_70165_t,
                  var2.field_70163_u,
                  var10.getSentYaw(),
                  var10.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 110) {
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("oAboDCdilCs69yjWIExu/nmt3vWbC/iwmyrRcgEG2hKcGChcT5w+FXaoCGGdS8zcBpM2YDIvnEE=", 1626497629),
                  this.woolBefore - wool(var2),
                  var2.field_70163_u < var9 - 0.5
               )
            );
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D,
            S.d("d4OBT6hd/uBG7hizzOmZtbW+zWBDEfBtvYaI7wDQUdXyBZSy", 591676867),
            var1.field_71443_c,
            var1.field_71440_d,
            var1.func_147110_a()
         );
         setMod(S.d("+qzNm8VbhkRCmBm1AAniIA==", -1736048756), false);
      }

      if (var3 == 130) {
         var2.func_71165_d(
            String.format(
               S.d("08MP0vv2RgJaodH7ZNqWGjZF/w+znUy2wXVWZmjqmgCBX26mMaXRWjnl+VvrqP8miWO0qia8", -916492468),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 - 2,
               var9 + 4,
               var8 + 3
            )
         );
         var2.func_71165_d(String.format(S.d("bugB9Rug+360mJkvGG7knfh76B4tA1eZ7K0dhviiL2zWsYIbJlJv3YpB6EAnrm2aeH4FYQ==", 1078880814), var7, var9, var8));
      }

      if (var3 == 140) {
         setMod(S.d("nRSKfhVYqAT7xlF/9objKWl1srROD7vMLwc=", 566388679), true);
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), true);
      }

      if (var3 > 140 && var3 <= 190) {
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "nJjMM9pmpCChBWxm36LBEbujVX5hjDoXt3F8JPTN45PMbhwy+kD7bAGRMDcBv4pScwD0JzSKFJiktT6qegVjum4Fa+JiYVpdLg0oak4UcQHUT0TSCof+gNg/UQW6VmT9b94RNzFv",
                     -344557958
                  ),
                  var3,
                  var2.field_70165_t,
                  var2.field_70163_u,
                  var4.field_74311_E.func_151470_d(),
                  var2.func_70093_af()
               )
            );
      }

      if (var3 == 190) {
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("aQMU9Zx7Iy/B6fQdmOeJKSMb0a7kLhox5/2Auc52bmwCyzlkQLra1Ri0aHTyl4DtRmxW/7D13NZuVfX4cvIblw==", -1002581591),
                  var2.field_70163_u < var9 - 0.5,
                  var7 - 1,
                  var2.field_70165_t
               )
            );
         setMod(S.d("/hPGYRa+hHL5gAdcyT2U3/0pWRZIikGPwFo=", 1527529445), false);
      }

      if (var3 == 200) {
         var2.func_71165_d(
            String.format(
               S.d("7r48xB5WXBaUI/ZE0kmiTNHL1MygBgjp6wuresZa5DTlYrjuszNvH7kKY/LfRhNDpr7ik48U", -1928524699),
               var7 - 5,
               var9,
               var8 - 5,
               var7 + 5,
               var9 + 4,
               var8 + 5
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("3EXsLz7S5AnXanDfAUog2T2LW/ZzrJ2bIlauwC8HtquDBvGL3r+tpUuVKp/ySyLuelNN6Bn2QiQEKw==", -718272900),
               var7 - 5,
               var9 - 1,
               var8 - 5,
               var7 + 5,
               var9 - 1,
               var8 + 5
            )
         );
         var2.func_71165_d(String.format(S.d("UgDB4LPCiYMWxo07FJCUQG+h5x1b/BHUvHsJ8lERbxY4UdSPRnBQSv0E/xdoVGrYyE26Wg==", -1106740903), var7, var9, var8));
         setMod(S.d("p9hXFBHgimqoPR18hvQV2RXJQAY=", -1039238940), true);

         for (Mod var11 : Mods.all()) {
            for (Mod.Option var13 : var11.options()) {
               if (S.d("Cnb6K4BVby6NFJTPsfW7qeMpJpw=", 1424022184).equals(var11.name) && S.d("JLigkoTWvlwGtQ==", 1860774322).equals(var13.prop.getName())) {
                  var13.prop.set(1);
               }

               if (S.d("f0+golFf0baZ5hyGcHnwN1ns4Vw=", 2096753050).equals(var11.name)
                  && S.d("fySEkCf095qlFg7FEGiEUMx3wkZhtxGQIVfh4A==", 754971380).equals(var13.prop.getName())) {
                  var13.prop.set(true);
               }
            }
         }
      }

      if (var3 == 210) {
         this.woolBefore = wool(var2);
         KeyBinding.func_74510_a(var4.field_74313_G.func_151463_i(), true);
      }

      if (var3 >= 210 && var3 < 230) {
         var2.field_70177_z += 15.0F;
      }

      if (var3 > 210 && var3 <= 230) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("4eBqachdyDmlQ6mlwAv+2N9k5vEP+pDSsECJl83TpqDlI+m8ykgNBgovyyfSRDJK4lyo9zIXJo8DzSetXVrZpRcu", 1084068150),
                  var3,
                  GameAccess.rightClickDelay(var1),
                  wool(var2)
               )
            );
      }

      if (var3 == 230) {
         KeyBinding.func_74510_a(var4.field_74313_G.func_151463_i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("lLz8mSaK9YroucPmp4tiHLiz13Mf9XBjr7yc3BRGv6kpT4xk1nXdhEdE7vTVOB3VDo4llV7wwz2su+9hPTOvxfPV", 1382697251), this.woolBefore - wool(var2)
               )
            );
         setMod(S.d("btZ+5HsfMnR4yJ42ED8GZI6meFs=", -908772556), false);
      }

      if (var3 == 240) {
         var2.func_71165_d(
            String.format(
               S.d("zyyADglm80I7VmUtsySgp3nRWJNduSNSQdx2zMqCEBj9XTkxrNiO9DND2lFH2D9HsdbPmsWx", 1041467090),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 5,
               var9 + 4,
               var8 + 3
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("3by84i9q6YH7CKSABZkGluPB4mUhHkWHlboOEurlIhlXIALh0VjDrLZ6IpmjOo23syFw/ZEhpXys7g==", 200777852),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.func_71165_d(String.format(S.d("wY0FflqVIY9Eh5ENaHTc1RYVgPebEouPqxU9rh0pwD2ijgKeZL4l8RNn7doFP/luts0=", -1574495008), var7, var9, var8));
      }

      if (var3 == 250) {
         this.woolBefore = wool(var2);
         setOpt(S.d("7xXhh3ot2TWJK7xoyFA/Iw==", -2008783926), S.d("rLHEmK2Dtck=", 799923950), S.d("3XGVVDft4HxruoOZv5A=", -471026646));
         setOpt(S.d("BjqoMHpNkjYmlVN2FI5chw==", 1070295656), S.d("zCQQeauymSzNtMFq", -1610408334), true);
         setOpt(S.d("s/nAw7gJGDmmdMtF/noC3Q==", 1762621038), S.d("FxdYl0FrPZrbp4z4iRDP1NLTG7VrwOYhcpxKMhBk16NE2rnqESyZukv7", -34414622), false);
         setOpt(S.d("BSCm6U29Fa0KiAGZf32yXQ==", -613759666), S.d("ZtaTWBf2ZAjXV8Ok", 712460680), true);
         setMod(S.d("dr7hZCCbCyD5rBBdbyBS9A==", 602997880), true);
         KeyBinding.func_74510_a(var4.field_74351_w.func_151463_i(), true);
         KeyBinding.func_74510_a(var4.field_151444_V.func_151463_i(), true);
      }

      if (var3 > 250 && var3 <= 330) {
         RotationManager var16 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "ZuHB0PMkSZ6xGUO8rif1jgiedSflPihHIyfHfmTvgxTwHkXtbUJXccnAXF5cHYARhykl/Q2j8ss4Tn7fkqvdM8aXn3jX9biadaqjS7OwQATR3qccoc90YYsZMmRGYf5l/8dsury4hUJvzvvwBxj0IcJeZvy1bcgY9vQ0b4EU5bdGPX59",
                     2124505899
                  ),
                  var3,
                  var2.field_70165_t,
                  var2.field_70163_u,
                  var2.field_70161_v,
                  var2.field_70122_E,
                  var16.getSentYaw(),
                  var16.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 330) {
         KeyBinding.func_74510_a(var4.field_74351_w.func_151463_i(), false);
         KeyBinding.func_74510_a(var4.field_151444_V.func_151463_i(), false);
         int var17 = 0;
         int var19 = 0;
         int var20 = MathHelper.func_76128_c(var2.field_70161_v);

         for (int var21 = 2; var21 <= 40; var21++) {
            if (!var1.field_71441_e.func_175623_d(new BlockPos(var7 - var21, var9 - 1, var20))) {
               var17++;
            }

            if (!var1.field_71441_e.func_175623_d(new BlockPos(var7 - var21, var9, var20))) {
               var19++;
            }
         }

         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "gKNWOI43FLWH+SMkJLdufELN/VbZsS4uzMz66fxuum63dHR7Ob9kLiQkpJXblUaqCDlpwI1FRkwQPPpynCff3UQgj+DWru8NuFsMmu0d7ueqFPCOUANMgflFxE6XWK9fHehVqLfhN8Q=",
                     106509849
                  ),
                  this.woolBefore - wool(var2),
                  var17,
                  var19,
                  var2.field_70163_u < var9 - 0.5,
                  var2.field_70165_t
               )
            );
         setMod(S.d("dMOj0gFXMBBC4AWCW8+Qbg==", -1324298817), false);
         setOpt(S.d("aJlXoYvbM9YSsmStacWvVA==", -2090543183), S.d("vcXCdivA8zuRsHW5", -2054342485), false);
         setOpt(S.d("sJZlfBIjl757jiVSDOcSmQ==", -2069042326), S.d("tVEjZtODYHKyYCG9", -338140552), false);
      }

      if (var3 == 340 || var3 == 410) {
         var2.func_71165_d(
            String.format(
               S.d("6W5k+7mdHZSxgU5ruRcIJJJ7lxpV4IU7MGNTJ/4487CDkqFWZGC5ZgI/fX99p1R60oguixi+", -797710848),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("a5+JRRWvD9HDhc1Da0dU+VGthZa7aUdQMuFDyNZCyrSjxZSih4WzpSU4MrP7NR3+8Be+js7dt1RD6Q==", -1727863659),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.func_71165_d(String.format(S.d("OlSRo1Cqs1eRBdxxQRxoIeG+Qn8491ffScCAXDVZH89Oxe5ySDL5x3+fIlcTlhCei+o=", 96950628), var7, var9, var8));
      }

      if (var3 == 345 || var3 == 415) {
         this.woolBefore = wool(var2);
         setMod(S.d("NBpTblbQ1RcwuHjgFZh+bQ==", 775275350), true);
         KeyBinding.func_74510_a((var3 == 345 ? var4.field_74368_y : var4.field_74351_w).func_151463_i(), true);
      }

      if (var3 > 345 && var3 <= 405 || var3 > 415 && var3 <= 475) {
         RotationManager var18 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "iPm/bNiN4xYYLlMUI6VphHEBYF+UIH5f9URUaPSrD0HswggHlywloli1bkxQzsTFYyxHeSegycXvtypqtejnXRz+dMfgmAo9fEv+0HdESrYSso4nfMFhn0S9UcteVDqgBklyjXlIncXP//iGSIpFYElQ5LztiM1yXifBdPegidzhn3r/q2B3nxoAaf3NRQnk/4EVEf3h",
                     -1693084522
                  ),
                  var3 < 410 ? S.d("97CXWcVUWR0=", 686437983) : S.d("CfDLpkvK", 692480839),
                  var3,
                  var2.field_70165_t,
                  var2.field_70161_v,
                  var2.field_70163_u,
                  var18.getSentYaw(),
                  var18.getSentPitch(),
                  var2.field_71158_b.field_78900_b,
                  var2.field_71158_b.field_78902_a,
                  wool(var2)
               )
            );
      }

      if (var3 == 405 || var3 == 475) {
         KeyBinding.func_74510_a(var4.field_74368_y.func_151463_i(), false);
         KeyBinding.func_74510_a(var4.field_74351_w.func_151463_i(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("yzlYQpDB4dWDKaiJA23POVeAboIyRVceljT/Ib4RTkNaYgEgm3ukq5+dnPCRvWXkzo0pmKvGjmaSMbW4", 795552529),
                  var3 == 405 ? S.d("kkZ+aeZNho4=", 445479986) : S.d("yhvEBnyDvbPTDhYpfu4=", -1145572936),
                  this.woolBefore - wool(var2),
                  var2.field_70163_u < var9 - 0.5
               )
            );
         setMod(S.d("y2dLT2xpKUbXvW1oo1WIHg==", 413444958), false);
      }

      if (var3 == 480) {
         setOpt(S.d("ytqwqHhmFBtPs3JljW0cQQ==", -707975285), S.d("TPUKozbu9nI=", -1221939807), S.d("dLdhAiiFKoX3o1aqA3LMSXq0", 236753593));

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("cIxY39uFXa0AHT9+DYeTSMh5IUVp+M+O", 14255387)).toPath(),
               this.bridgeLog.toString().getBytes(S.d("RFnzvTbCD69Ckw==", 748362528))
            );
         } catch (IOException var14) {
         }

         var1.func_71400_g();
      }
   }

   private void placersWire(String var1, int var2) {
      int[] var3 = new int[]{t.placements(), t.sameLookAgain(), t.restored(), t.serverMisses(), t.turnedAfterPlacement()};
      this.placersLog
         .append(
            String.format(
               S.d(
                  "feeCLKdd0S2YoEcOpX+1AvspNOiN+aOPEOM4fALk+e7xz5KmcDnnLf+S1rzwE3PaZQrAebR9z9ae9+HZkD1t9m2JZxpxqDPg8tyRs16QKFBWcTFW5RgAjReHhiGQwztVsOAdBFOSVTGs1dnhQa4DXwqcTrJoLjQLAI9LRPOauzItFNO6xuACQjLPIj03h4ZUl8JvinfTeTNayXsytyCvPRYM4ifb18viOFmrSQy++wZ/wjy0SVj8t06H9KXs0z76+wpykNfctbZinQ==",
                  1293433476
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
               Block var11 = var0.field_71441_e.func_180495_p(new BlockPos(var8, var9, var10)).func_177230_c();
               if (var11 == Blocks.field_150377_bs || var11 == Blocks.field_150325_L) {
                  var7++;
               }
            }
         }
      }

      return var7;
   }

   private void placersTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      var1.field_71474_y.field_82881_y = false;
      var1.field_71415_G = true;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      Snowy var4 = Snowy.instance;
      int var5 = t.sameLookAgain();
      int var6 = t.restored();
      if (var3 > 20 && (var5 != this.placersSame || var6 != this.placersBack)) {
         this.placersLog
            .append(
               String.format(
                  S.d("JQxcbEhlZ27PKyjWNCtycOdmiXJnXRCBsYKTYWeT/qvGjHN8LQJGnTgHD4AKScNokJHw+8EI+EWhV+ItcnhRZ4UboJGM+/6VajtdsPwDtbaaVnNnbDvMEg==", -312565414),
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
         var7 = this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         var8 = this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var4.getClutchAssist().enabledProp().set(false);
         var4.getBedDefender().enabledProp().set(false);
         var4.getBlockIn().enabledProp().set(false);
         var4.getBedNuker().enabledProp().set(false);
         setMod(S.d("rQHweP+jOzETCm/WBk/2sg==", -1195833985), false);
         var2.func_71165_d(S.d("ooz/mMOt9nvDtR74VseIyLAe6tmwkQ==", 1439563585));
         var2.func_71165_d(S.d("mTGSeKmNyKjaTFSv/Zf33bEx", -1666775467));
         var2.func_71165_d(
            String.format(
               S.d("V6EHYIF03hQ9DQqlVjE2kSPWxtbjcb8qfqmm0wVvaZbP5MahyNEFGOrPiGc4qKDkAR7LrNg3", -2143139801),
               var7 - 8,
               Integer.valueOf(var9),
               var8 - 8,
               var7 + 48,
               var9 + 6,
               var8 + 8
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("8R7Rc4LdXV/WSvXUZzDlDstPpRVfUsQfp6WzAYR8y6I3eDfysXJZ5pcKrqiasQk9/Un3KVomTczM3Q==", -488325697),
               var7 - 8,
               var9 - 1,
               var8 - 8,
               var7 + 48,
               var9 - 1,
               var8 + 8
            )
         );
         var2.func_71165_d(
            String.format(S.d("pXkF/hn2Nob7iNVDgtLUNxd2t+uraO8Nw4ncXnuqKQAvy3UaGSrlZ1sINcWdQmPu", -1871168445), var7, Integer.valueOf(var9), var8)
         );
         var2.func_71165_d(
            String.format(S.d("EuvfiObMeQ7dPMZgKbyyQAdhJDxYPFWegN8QWDZbPVekEK1DuC5UZ0j4SteLtVjW", -327867477), var7, Integer.valueOf(var9), var8 + 1)
         );
         var2.func_71165_d(
            String.format(S.d("IS2Kz9uV1wjJIKQmY8Z3KkjwrulabFAvsFUP4F9/ARNPp2WcxEl1o+Kt0Wwb9J6MQXpE9Q==", -1572396494), var7, Integer.valueOf(var9), var8 + 1)
         );
      }

      if (var3 == 25) {
         var2.func_71165_d(
            S.d(
               "BH9bof51H9AwBGctLAJg4DxG6SURgSXBDws7j27p5Yt3pTzDNqO67/xnNVgYZNzS05UrT5yUgI+HsAmhuPA9QItSlO+DYNaReaFg8W+IpSZkZu7zh2GyjiMnII5Pm38ynwk=",
               -1021989852
            )
         );
         var2.func_71165_d(
            S.d("qDVCEgGnjv0iIKs0ML8LaNRB6dUsnhanEHomrtJ6zFQWH/jITIjhH5aeHiu+R5ey9bLsw5Mte5v27bW6aowRDRix8vxiZKuoEdxdQyjYfN/BStyLZag7Gg==", -626349452)
         );
         var4.getBedDefender().modeProp().set(S.d("DwxqLlmnuNUv78SVl68=", 223822269));
      }

      if (var3 == 29) {
         this.placersWire(S.d("6nibJdxybfmvLg==", -1272941493), 0);
      }

      if (var3 == 30) {
         var4.getBedDefender().enabledProp().set(true);
         s.get().enabledProp().set(true);
      }

      if (var3 == 50) {
         try {
            Field var10 = s.class.getDeclaredField(S.d("+ialAENrh/GzK6gs8aATsA==", -660517070));
            var10.setAccessible(true);
            this.placersLog
               .append(
                  String.format(
                     S.d(
                        "pTZQy1GQfYwnBdAxlYUe+uRkRJ6Umly0eFjITGwa/1UjBntVfK8FnOHbUWz0Q3AZLno2rnNwQPLL4webAL3Xgu+VEISA4TJs2X/cTjt7rrrS6guu2qqkXEdlkQwpL/Rt1ogwNBxY1IzbVvMCUMUXcrkiCU6K5OBw",
                        679481455
                     ),
                     var10.get(s.get()),
                     var7,
                     Integer.valueOf(var9),
                     var8 + 1
                  )
               );
         } catch (Exception var13) {
            this.placersLog.append(S.d("23nG+rDBKrw946GfL+Q6eQJg92zhe7dR7UdCDBCfaPQgbElsCDizAiHP", 1798106660)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 == 60) {
         this.placersLog.append(String.format(S.d("k7OEedFpAbDzCFWBB0lUn1rUkuauv8yvOKEZAbejULeP3A==", 299582830)));
         var2.func_71165_d(
            String.format(S.d("/cg6pbVbHlA7a5qRB+rNS5Co5CdKKSpkqitwWOsOcIijAO9WNAcAxFEQOct6Kj6VanrsDA==", -1986377972), var7, var9 + 1, var8 + 2)
         );
      }

      if (var3 == 80) {
         this.placersLog.append(String.format(S.d("m6nkJlsczzem0VEPglijJ0eKA0z80nxoypnrnXBCOfPehA==", 305246897)));
         var2.func_71165_d(String.format(S.d("0MX+Z+5T7kfvXh0ACCIT5zhbU6fGfMbDBINcJDUaSJs9Wv2fbgA9DdaQTOqISzmTYavnqA==", 1494265572), var7, var9 + 1, var8 + 3));
      }

      if (var3 == 110) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("TFHP5PD7RKBnt8ISdQ9vdY1RRn4UvrYicsyn1f4nVNmgnZpPAqoQUg==", 778635900), built(var1, var7 - 4, var9, var8 - 4, var7 + 4, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 115) {
         int var14 = var7 + 20;
         var2.func_71165_d(
            String.format(S.d("15o3bbv/iv1wPjzdoY0bf8EUX5BLV4Mu//Lcjj6ltjEGwcsNZrFt0UzRXIoF6Slk", -720426730), var14, Integer.valueOf(var9), var8)
         );
         var2.func_71165_d(
            String.format(S.d("g/r10slwONCX/8P6sfcZzL0i61mpfQHr31E1mh2BCvudCX5y3f2e3JZ4Eyu+Nfkg", 2116864107), var14, Integer.valueOf(var9), var8 + 1)
         );
         var2.func_71165_d(
            String.format(S.d("rGDSuCGyFe1Evfv4qIuqCQRFYAth6exPuvg2O+XJgICYdAJJzz65+TmYUHerOaU/1VM=", 1323382956), var14 + 3, Integer.valueOf(var9), var8 + 1)
         );
         var2.func_71165_d(
            S.d(
               "TWtc5IKTvkKU/J0KQt63OFATzKHiqUPI7BB4aygIBK3VV4SQPfvnzqnPRKFr4rjlRMOw/tomGOtY5KSTCmRMWNcgl8TdVtaZWOcZsui2FtU2dKz9k99eSlNqu4tbV6nhmGg=",
               209508654
            )
         );
         var2.func_71165_d(
            S.d("2pEK1cVYm51ojFES1vhV0vE/HxCGOr945YR95xz3c3JDcW8w++s0Al33Jc55YqA9KrmJVPMxttMosAi3uXr4K0GN9mWgoWTl0xWp0CID54dLAg92mEcqVg==", 368077276)
         );
         var4.getBedDefender().modeProp().set(S.d("fh79mTJzJ5bCuA==", -2092308071));
      }

      if (var3 == 124) {
         this.placersWire(S.d("U4IzErvKLEdenzz8t3U=", -634305187), 0);
      }

      if (var3 == 125) {
         var4.getBedDefender().enabledProp().set(true);
      }

      if (var3 == 245) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("JzvivvBZ+RERajYHFYz71AQ4RMkGmOz/TIEmIjEdd2j/AChv", -1995155898), built(var1, var7 + 16, var9, var8 - 4, var7 + 24, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 250) {
         int var15 = var7 + 38;
         var2.func_71165_d(S.d("BhIVQIOXxoi5G9DxMV2t7Sqk", 1968210226));
         var2.func_71165_d(
            String.format(
               S.d("6UBaQH2IqbEN5SYryQYG9GtGT+ZOMjB7aIbC0ubr7DdhnILSsulhtcjIX1vnnGRiBU6EtdaOzFTFuQ==", 935643731),
               var15 + 2,
               Integer.valueOf(var9),
               var8,
               var15 + 2,
               var9 + 3,
               var8
            )
         );
         var2.func_71165_d(
            String.format(S.d("qWLyqxxuwFCy/muJkE/s0y17FHclNPHDf0VuSrcjPBzg6LpYM4+aMMNWMG9eBfSC", -645935416), var15 + 0.8, Integer.valueOf(var9), var8 + 0.25)
         );
         var2.func_71165_d(
            S.d("1nEM8m7rbZecWZ+xH/x6n7smCCdg22ol/6s8KpieCfUkaMxVoBgnniUswlsbE2Qm3L+qAG5CjftCasLiTXgCS3hYWuEvq8nwUQ+4ZXJdCyV9E2E1RzxAkw==", 1004851974)
         );
      }

      if (var3 == 259) {
         this.placersWire(S.d("JsoKXDOyAz2bjwzZeDc=", 1077914779), 0);
      }

      if (var3 == 260) {
         var4.getBlockIn().enabledProp().set(true);
      }

      if (var3 == 320) {
         var4.getBlockIn().enabledProp().set(false);
         this.placersWire(S.d("yRsY9KKdcpyxd8H7vLEWcg==", -1666984094), built(var1, var7 + 36, var9, var8 - 2, var7 + 40, var9 + 3, var8 + 2));
         int var16 = var7 + 60;
         var2.func_71165_d(S.d("Y7xFSb301eBhm9wUahjfRsZY8EpP3w==", 2121445820));
         var2.func_71165_d(S.d("Du71cjlXe4J/8N5VCouuQFwq", -663204378));
         var2.func_71165_d(
            String.format(
               S.d("Sm0WdA7unF12lWD552nqIK8k7ZXOq5fVbdnveppk3CIANhYXchgw8AdMXbDtQF8HBYrBMD1R", 230093806),
               var16 - 2,
               var9 - 1,
               var8 - 3,
               var16 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.func_71165_d(
            String.format(
               S.d("wBq9A4Im3grdghv6Ld6KlhuHmrsX0y21dQJO468X4IUWWDaiT2nEwAnPrpNAX/UpOgZpa4YsTFcStQ==", 1747224597),
               var16 - 1,
               var9 - 1,
               var8 - 1,
               var16 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.func_71165_d(
            String.format(S.d("fxn7aIhUgzTWt1DW5yEhF9xmDulUTVjY1ZI4dsf/ZaqcXiA6WFC+x/2YXJGNn3FNUv7YAA==", 384433471), var16, Integer.valueOf(var9), var8)
         );
         var2.func_71165_d(
            S.d("/RC2ROMWHjoS7vHVxoNHep0PLQnREdm27GLt/RRDeUtiXXomPkrws5l1dKvxCwdK0eKpqV2vENFCVURNXM5HxV9Jc+FSVF6Jptj1nlKMmKwb7z1qyA0ycA==", 793594496)
         );
         b var11 = var4.getClutchAssist();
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
         var2.field_71071_by.field_70461_c = 0;
      }

      if (var3 == 329) {
         this.placersWire(S.d("qFb9jY/e8BQFtPbB1us=", -2112072650), 0);
      }

      if (var3 == 330) {
         var4.getClutchAssist().enabledProp().set(true);
      }

      if (var3 > 330 && var3 < 430) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), true);
      }

      if (var3 == 430) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), false);
         var4.getClutchAssist().enabledProp().set(false);
         int var17 = var7 + 60;
         this.placersWire(
            String.format(
               S.d(
                  "YvBB7Uh3IhFXJaklGxDkp2uUbJQ6G4MZTSl9tZWTVds0h3dhDa6SExADBMye8GrC3OIWP0eIP2s+MGenD3YOB9parLfEEbV22N/rexegCSO7VenytXcJFMKpoGDq4pKX0DHy6XICeXe4fdQM",
                  1169848661
               ),
               var2.field_70165_t - var17,
               var2.field_70163_u
            ),
            built(var1, var17 - 2, var9 - 3, var8 - 3, var17 + 40, var9 + 1, var8 + 3)
         );

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("grdaFzwXCopkUwrkGUo0UGK6mwR0HA==", -849186278)).toPath(),
               this.placersLog.toString().getBytes(S.d("baJTASR05bNvaA==", -1677216561))
            );
         } catch (IOException var12) {
         }

         var1.func_71400_g();
      }
   }

   private void fireballTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      var1.field_71474_y.field_82881_y = false;
      var1.field_71415_G = true;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      Mod var4 = null;

      for (Mod var6 : Mods.all()) {
         if (S.d("BzeqMVR8Sx2WlzOtThZVE2bDo4qjnjgkRDc=", -1306250022).equals(var6.name)) {
            var4 = var6;
         }
      }

      if (var4 != null) {
         if (var3 == 30) {
            for (Mod var23 : Mods.all()) {
               var23.enabledProp().set(false);
            }

            var2.func_71165_d(S.d("ZhURrpHYEoDo+0vPa7xHTa4LMsjHTA==", -1266899465));
            var2.func_71165_d(S.d("5QuxtrNabGCbSqK2", 1132590746));
            var2.func_71165_d(S.d("cDIsNhCizaare+TKFtAQevd8kiIEGH6XEomrAHKkNZ1UStJx1F2Nvmtl61e4mZK02dY=", -1276099688));
            var2.func_71165_d(S.d("BaIoUH9lR+jY/jUvb9nQxwc2EVicJeu4bHBTqIZxGObOhRrpIRWb99rf2y4imuydTiYKzaLH", 1014139645));
            var2.func_71165_d(S.d("jqeqgjqUiGH9/gfTxf1XIdKqdlKqzRMuYqw=", 247287889));
         }

         if (var3 == 40 || var3 == 120) {
            setField(var4, S.d("dChe0YSmnXU=", -166657387), var3 == 120);
            var4.enabledProp().set(true);
            var2.field_70177_z = 0.0F;
            var2.field_70125_A = 0.0F;
            var2.func_71165_d(S.d("i+wjC2+eZ2jTBV8rPXaPxPPMBC020CAOBoZs+fLR1/YEJPaB1tcCQ4D4QhXk5g==", -102560217));
            this.fireballLog
               .append(
                  String.format(
                     S.d("sVjVUR/d+OoX+T4dqh0ul2HPpgdGJu4P+bDKE37jbVR0bSrdHmGnJmqt", 1520455463),
                     var3 == 120 ? S.d("sSVpOQ==", 1547596047) : S.d("rSlc0sHc", -598718549)
                  )
               );
            this.fireballAttacks = TickActions.attacksSent();
         }

         if (var3 == 50 || var3 == 130) {
            var2.func_71165_d(
               S.d(
                  "hYBJiGO4eiinHlQbuX/xWTMBNfZtf4I5Zm6R+Ik9Gu82mGZ96zPkjQ8lxuFYuQdzL3JQXCQNdFz/JFjSHob7G9lW0A07U2cdX5Gq5oZC/Hly5mvGK8odzLQJlJNj8xKxhfYBheB1J/a1FQ==",
                  -1046132418
               )
            );
         }

         if (var3 > 50 && var3 < 115 || var3 > 130 && var3 < 195) {
            WorldServer var22 = var1.func_71401_C() == null ? null : var1.func_71401_C().func_71218_a(0);
            StringBuilder var24 = new StringBuilder();

            for (Entity var8 : var1.field_71441_e.field_72996_f) {
               if (var8 instanceof EntityFireball) {
                  float var9 = var8.func_70111_Y();
                  AxisAlignedBB var10 = var8.func_174813_aQ().func_72314_b(var9, var9, var9);
                  Vec3 var11 = var2.func_174824_e(1.0F);
                  double var12 = Math.max(var10.field_72340_a, Math.min(var11.field_72450_a, var10.field_72336_d)) - var11.field_72450_a;
                  double var14 = Math.max(var10.field_72338_b, Math.min(var11.field_72448_b, var10.field_72337_e)) - var11.field_72448_b;
                  double var16 = Math.max(var10.field_72339_c, Math.min(var11.field_72449_c, var10.field_72334_f)) - var11.field_72449_c;
                  Entity var18 = var22 == null ? null : var22.func_73045_a(var8.func_145782_y());
                  boolean var19 = var18 instanceof EntityFireball && ((EntityFireball)var18).field_70235_a != null;
                  var24.append(
                     String.format(
                        S.d("GJS5O0O/+YOtyDXIakNhAT7fZfDFFk0Zoeaws08GZSzVhlhPZTOg9FUk6j96JXKaZSY=", 2104502564),
                        var8.func_145782_y(),
                        Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16),
                        var8.field_70161_v - var2.field_70161_v,
                        var19 ? S.d("UCw5hyGZPmLwSr3194a8q42qYUE=", 1430110023) : ""
                     )
                  );
               }
            }

            int var25 = TickActions.attacksSent() - this.fireballAttacks;
            Object var26 = getField(var4, S.d("UttVEubFUiKVwQc6", 1305090509));
            RotationManager var27 = RotationManager.get();
            this.fireballLog
               .append(
                  String.format(
                     S.d("VLXw1jBHn11d+gnO0CiG5DUYzFeFWXX8DsvHrERWwc/NmoHvFl7akMxA/zT+ejPgaxrQocOS+naCRWw+FK9BLVAjz2Lm/WAK3exUq4zslvIP4PADTXWVfQ==", -5939382),
                     var3,
                     var25,
                     var26 == null ? S.d("e7o=", -1085835732) : S.d("gww=", -1129273910) + ((Entity)var26).func_145782_y(),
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
                  new File(var1.field_71412_D, S.d("TRMHQWtt3g2zjgZfz+ooGc/gMNw3TZHk", 1303600131)).toPath(),
                  this.fireballLog.toString().getBytes(S.d("CA3snR03jVFOEA==", -1297623080))
               );
            } catch (IOException var20) {
            }

            var1.func_71400_g();
         }
      }
   }

   private void fisherTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      var1.field_71474_y.field_82881_y = false;
      var1.field_71415_G = true;
      if (var3 >= 30 && var1.field_71462_r != null) {
         var1.func_147108_a(null);
      }

      Snowy var4 = Snowy.instance;
      f var5 = var4.getDisplace();
      Recovered_21 var6 = var4.getFisherMan();
      if (var3 == 30) {
         for (Mod var8 : Mods.all()) {
            var8.enabledProp().set(false);
         }

         for (String var10 : new String[]{
            S.d("WkMueWgZDFLiHvfbOOnlycGMX8/LGHea", 833555779),
            S.d("LWFrqO85auhk4HvlIrJ8JjRwCSlQMLdJj5APIg==", -726025796),
            S.d("1k8KgvfPlnDkxc0X88T6QkZcrCFlHZ2x", 1374156137),
            S.d("y1vljEn6p4puCASFEgTVXG5hG5tqpA==", -971587002)
         }) {
            try {
               Object var11 = var4.getClass().getMethod(var10).invoke(var4);
               ((Property)var11.getClass().getMethod(S.d("a5ZyDyUD07yF13SQaVRuzlhFz0Fj+A==", 150037986)).invoke(var11)).set(false);
            } catch (Exception var14) {
            }
         }

         var2.func_71165_d(S.d("MCvAjVxXVDmT7JJsV20SQbpVeznwQQ==", -555317658));
         setField(var5, S.d("xFCURgmcnYCbrFwqwm0=", 566956666), true);
         setText(var5, S.d("lwUMxHPGovI=", -1798268995), S.d("D57dXGSVdpU=", 304219351));
         setField(var5, S.d("Td3zpKyN2ahFlpD0XsVU1XQY8KyZbMnh", 593347146), true);
         setField(var5, S.d("Pqjy3j+vo5zH1A==", -1357662576), true);
         setField(var5, S.d("O358how85gJeEBl4JQgcsO5KwOVwPxwe", -1599158178), false);
         setText(var5, S.d("KMzlCeyNFAVz0EjW9qn6VhTk6t3fxMb1fzXkPw==", -30125207), S.d("lNuEnw==", -65846921));
         setText(var5, S.d("H+D9IsU3ZV1Uug==", -1005428309), S.d("lqY=", 566978491));
         setField(var6, S.d("MROSobJs3n6nc3bmRkQ=", -1903803201), true);
         setField(var6, S.d("F0uTW0iUlZms6Na8bQ5cx8PBHB8=", -1936180962), false);
         setField(var6, S.d("l0MFIXGhd2/S5ddh9oPiEj2N59NhSA==", 142921328), false);
         setField(var6, S.d("lHD2FhXFVUOeeIOv+oDfINZbOcyYmQDH", -183456632), false);
         setField(var6, S.d("E45QEvEXOQMDbq70y37XChWJpo5KoFQjIdNJNZEL", -425366143), false);
      }

      if (var3 == 35) {
         var2.field_71071_by.field_70461_c = 8;
         var2.field_71071_by.field_70462_a[8] = null;

         try {
            Field var17 = NetHandlerPlayClient.class.getDeclaredField(S.d("ZrJ/PlTP/BLf2xXISFEQjwMLhSsAYJ33/B0=", -1452038042));
            var17.setAccessible(true);
            Map var21 = (Map)var17.get(var1.func_147114_u());
            GameProfile var24 = new GameProfile(UUID.randomUUID(), S.d("3eyC/7ZT1lI=", 1809386613));
            var21.put(var24.getId(), new NetworkPlayerInfo(var24));
            EntityOtherPlayerMP var26 = new EntityOtherPlayerMP(var1.field_71441_e, var24);
            var26.func_70080_a(var2.field_70165_t, var2.field_70163_u, var2.field_70161_v + 2.5, 0.0F, 0.0F);
            var1.field_71441_e.func_73027_a(-6000, var26);
         } catch (Exception var13) {
            this.fisherLog.append(S.d("hNVljesCkspHB6iXa249qKKn+RtmiJnb84ZACA==", 1393833873)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 >= 36) {
         var2.field_70177_z = 0.0F;
         var2.field_70125_A = 15.0F;
      }

      if (var3 == 45) {
         this.fisherAttacks = TickActions.attacksSent();
         KeyBinding.func_74507_a(var1.field_71474_y.field_74312_F.func_151463_i());
         this.fisherLog
            .append(
               String.format(
                  S.d("3ZKNL8EaU1YYIX6TkC/hUPuMEeXxYr35N3zjOfZ2sjBVADK7ebYUtnK2A1OjdO4SKYO9eneIbZR1Zw==", 1784377791),
                  var1.field_71476_x == null
                     ? S.d("Iqhw69POoQpQHa4NuAY=", -1806173572)
                     : var1.field_71476_x.field_72313_a
                        + (var1.field_71476_x.field_72308_g != null ? S.d("ZZU=", 974224059) + var1.field_71476_x.field_72308_g.func_70005_c_() : "")
               )
            );
      }

      if (var3 >= 45 && var3 <= 52) {
         RotationManager var18 = RotationManager.get();
         Float var22 = t.lastForcedYaw();
         this.fisherLog
            .append(
               String.format(
                  S.d(
                     "zw4f6SAVMtcPeYnK7dRZKTWXIUFCZVwgyr0bfDCZ7hntG0Ze4PEo3aaLb9rRvzAwlSdCf4JtHLhgwYW+Pn00MBcupzDlP7zeM9SlAge2hxVN4MQl4Ip84AzESAuju32Pth+e5XJ4tOE=",
                     -236235281
                  ),
                  var3,
                  getField(var5, S.d("Icv5qUXu/as5MA==", -126292718)),
                  TickActions.attacksSent() - this.fisherAttacks,
                  var18.getSentYaw(),
                  var22 == null ? S.d("x0g=", -1974979091) : String.format(S.d("BPUSW9Pd6rI=", -2087754117), var22)
               )
            );
      }

      if (var3 == 60) {
         try {
            Field var19 = GuiNewChat.class.getDeclaredField(S.d("bQoQHoBrMpouC36lZcZwizqu", -1782271370));
            var19.setAccessible(true);
            List var23 = (List)var19.get(var1.field_71456_v.func_146158_b());
            this.fisherLog.append(S.d("PAl6q0FCIYuWPA==", -1062979328)).append(System.lineSeparator());

            for (int var25 = Math.min(var23.size(), 8) - 1; var25 >= 0; var25--) {
               this.fisherLog
                  .append(S.d("qR/2cg==", 789597495))
                  .append(((ChatLine)var23.get(var25)).func_151461_a().func_150260_c().replaceAll(S.d("bT6KAQ==", -1742581211), ""))
                  .append(System.lineSeparator());
            }
         } catch (Exception var15) {
            this.fisherLog.append(S.d("6yAgqPF9/9s3CcWwju2oT51MX4ZC0EpbsSkqyq9fhhFi9+fX", 535243377)).append(var15).append(System.lineSeparator());
         }

         setField(var5, S.d("eZKlnHlLtU1YoQ==", -958155356), false);

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("Rh1XkVzlpOVzcaYhFkiGPSxF9Aw=", -73833316)).toPath(),
               this.fisherLog.toString().getBytes(S.d("r3g6S6xJ5ysRSA==", -283760475))
            );
         } catch (IOException var12) {
         }

         var1.func_71400_g();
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
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         this.nukerY = MathHelper.func_76128_c(var2.field_70163_u);
         var2.func_71165_d(S.d("ExmqYVOyvAPTgsRXT96gVduvdcgrsw==", 1501346192));
         var2.func_71165_d(S.d("wATAIuDrMObGyIViY2GvwQlS", -1460569970));
         var2.func_71165_d(S.d("VblMimcJbAH5QYu+O3lpvD5QaGuzN4biSnh+QmmvqoH+S1my0O+R1toonyCSBmTz", 1675370809));
         var2.func_71165_d(S.d("nEBLyncZ0iSbCwCzLXVYj5qSp/dDZuiYVAntkgvo6Ux8n4emUuzXpLNaXHqFYa1V3tJnoQ==", 1088086247));
         var2.func_71165_d(
            String.format(
               S.d("xokytaJDOjUxuxGaMMbGqPHpAGeKJmaTxAySMXJ7nd+2Vx+Qwz6nDoB75p+UoTLFs1ItSRxxNxkh2n3/UOT5Ak8d", -1299467999),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.func_71165_d(
            String.format(S.d("WICZB+TxhHo3qFNboPW6Y9e/w1U0F5j6iiAMQm9SXQ9RuTwChnjeUEpTr2BrwQiv", -773814809), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.func_71165_d(
            String.format(S.d("S1l2mXeLDYHOSe5Eu2vBLODICqldIGnuB+0gUm9GSv9JcdealnIUw0iPUW4ayfdp", 717247831), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 38) {
         var2.field_71071_by.field_70461_c = 0;
         Recovered_10 var4 = Snowy.instance.getBedNuker();
         var4.modeProp().set(S.d("04exu9EjIO8=", -410757731));
         var4.bluetoothNukeProp().set(false);
         var4.surroundingsProp().set(true);
         var4.toolCheckProp().set(false);
         var4.speedProp().set(3.0);
         var4.enabledProp().set(true);
      }

      if (var3 >= 40 && var3 <= 240 && var3 % 2 == 0) {
         BlockPos var11 = new BlockPos(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var5 = 0;

         for (int var6 = this.clutchX + 2; var6 <= this.clutchX + 4; var6++) {
            for (int var7 = this.nukerY; var7 <= this.nukerY + 1; var7++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.field_71441_e.func_180495_p(new BlockPos(var6, var7, var8)).func_177230_c() == Blocks.field_150377_bs) {
                     var5++;
                  }
               }
            }
         }

         String var12 = S.d("Rbk=", 351252094);

         try {
            EntityPlayerMP var14 = var1.func_71401_C().func_71203_ab().func_177451_a(var2.func_110124_au());
            var12 = var14.func_70694_bm() == null ? S.d("1A0=", -965085223) : var14.func_70694_bm().func_82833_r();
         } catch (Exception var10) {
            var12 = S.d("KY1sjrq6iqU=", -1621451263) + var10;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "cXmiIAwoYp5vdunvWdWXfi8uux2GF25zeVtoWCYXWyvOC5hPgNMu8aM7hLOzFrCo0dndC9Q281m/I0s8CW3Fk8Cii9WfJQVZYW6FiwFUMNgGiL8Y5e91PbYE0KAm90dj",
                     -368487105
                  ),
                  var3,
                  var1.field_71441_e.func_180495_p(var11).func_177230_c().func_149732_F(),
                  var5,
                  var2.func_70694_bm() == null ? S.d("ZqE=", -1840839482) : var2.func_70694_bm().func_82833_r(),
                  var12
               )
            );
      }

      if (var3 == 236) {
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("REt9IkG5blNzlHulu/BTPklQXps+wjFaKAEd/w==", 171620397), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
         );

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("2s03iYRbbwBS3OLkGkWgYg==", 1827522006)).toPath(),
               this.clutchLog.toString().getBytes(S.d("pfwui06TYY1dPw==", -1089130925))
            );
         } catch (IOException var9) {
         }
      }

      if (var3 == 320) {
         var1.func_71400_g();
      }
   }

   private void demoTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      int var3 = this.ticks;
      if (var3 == 15) {
         this.clutchX = MathHelper.func_76128_c(var2.field_70165_t);
         this.clutchZ = MathHelper.func_76128_c(var2.field_70161_v);
         var2.func_71165_d(S.d("dkWvxOkJKTbiluSGxlrCA0Vy9eHtdw==", -505377329));
         var2.func_71165_d(S.d("t0Y/b38o13UcU+pXU1ixbL/Y", -1606373323));
         var2.func_71165_d(S.d("cYfqI+ozsT1+JcJKkxOTeV74iGeQ2MSvd8NvGntLlWU=", 1998520608));
         var2.func_71165_d(
            String.format(
               S.d("s8WxCqXuS0bNQa9lim0/RfFb3+8Se3dHHkqnurCopEK/ib6OEzpss8xay4ctrYK34AQ3TNNMb3k=", -1213252626),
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
         var2.func_71165_d(S.d("giXYT9jg8PwALU/lb2uAow/mQcW7aIuV+RRFnth51mo=", 1409357403));
         var2.func_71165_d(
            String.format(S.d("FFPFT2H0Bx+C12OMUCsIJoiv73WXGyDzXDSIAN8318EdIhD+AKKpYL6kq/SH55TvLcM=", -687828245), this.clutchX + 1, this.clutchZ)
         );
      }

      if (var3 >= 48 && var3 <= 95) {
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "d2a0NmO0yH5VaXNr5nFCYLMOprykflkaXHcjDZUzvClJ0AvjBJ1s0iUqXsCNo98GKZaTHjm55GmbPUQtcN7npjeSLCLV0s1BY3veEY2PtsaZr3wrxTzFRLSKVmufReiy+rJMpYhciz1EupHORF+j8i8dI7Q=",
                     2066306852
                  ),
                  var3,
                  var2.field_70163_u,
                  var2.field_70181_x,
                  var2.field_70122_E,
                  var2.func_70694_bm() == null ? S.d("uu8=", -1003473286) : var2.func_70694_bm().func_82833_r(),
                  b.placedThisTick()
               )
            );
      }

      if (var3 == 96 && !this.demoShotA) {
         this.demoShotA = true;
         int var4 = 0;

         for (int var5 = this.clutchX; var5 <= this.clutchX + 3; var5++) {
            for (int var6 = 5; var6 <= 48; var6++) {
               for (int var7 = this.clutchZ - 3; var7 <= this.clutchZ + 3; var7++) {
                  if (var1.field_71441_e.func_180495_p(new BlockPos(var5, var6, var7)).func_177230_c() == Blocks.field_150325_L) {
                     var4++;
                  }
               }
            }
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "pgMcWcBZa1z9ZRmlrMHW8HU7Zep0QoAREXtPEXcjyJtt0m1Ug61b6u5x+qG56LLRbkcn3As8kQ7XMCB0ApXMN19WcnL3MlaIQVzZ2cBAQJcNS0V4vBn1x1g9xfwMnzcIlQBVcwXxLx7Q6zHHqS9efSNCfQegRA==",
                     -2120820343
                  ),
                  var4,
                  var2.field_70163_u,
                  var2.field_70122_E
               )
            );
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("JYULqE4/HUAXqcl2dJ2xzHan7paFq4dCf1XZmX+V8XY=", -1081367206), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
         );
      }

      if (var3 == 110) {
         Snowy.instance.getClutchAssist().enabledProp().set(false);
         this.clutchX += 40;
         var2.func_71165_d(S.d("XCwCwaIizHhXItYySwk0pyYy", -20067141));
         var2.func_71165_d(S.d("/faen7e+xC2HSS0gieEvf59/x+tdiH0Bv2/JvX/Lw5wUhuLRUsmvPUN6orSEZ55T", -1892332360));
         var2.func_71165_d(S.d("TuFuqseKYdSA8mLncMafqNlmhVGs7MthFIHqCajaBY4oY8MZMg+IbOJ6Tk4aj/h9qxQXfw==", -1243299955));
         var2.func_71165_d(String.format(S.d("3MjLSyFE01UW3KIMQ9SSd2qLpqhovlGE6iUqo17ov1Iku609YLN5SiGLRJNcKA==", -339793604), this.clutchX, this.clutchZ));
         var2.func_71165_d(String.format(S.d("wfE2URH37t7XbDPmItBMynCmkioLzU04Rq55Np1QNcrrfuKE8QfU2etaUyUqgpNr", 1803756577), this.clutchX, this.clutchZ));
      }

      if (var3 == 130) {
         this.nukerY = 5;
         var2.func_71165_d(
            String.format(
               S.d("ZFE2pa5YwukbBJljWxxiXbkrGV7M+Bt2Vs5etAXmGiWEIaKfjDaZJxbvHh8AHUL5Yh5QyKwmQvuFUVnBjovPly6b", -1497544440),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.func_71165_d(
            String.format(S.d("MlHiD9PVqQfOxswn+9zDlHN+oAYct8V1UJjSGwuIrC6CfvXVMRNZVog7dwBZ2uRk", -233417821), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.func_71165_d(
            String.format(S.d("V+fjJDCIJfP9jHcD2pxKiPEW0AlxIz6lNewCz7qiSV9GY47aGuEzRWNzGiP6JjHq", 942493156), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 145) {
         var2.field_71071_by.field_70461_c = 0;
         Recovered_10 var11 = Snowy.instance.getBedNuker();
         var11.modeProp().set(S.d("sWogQUIeFMo=", 423708172));
         var11.bluetoothNukeProp().set(false);
         var11.surroundingsProp().set(true);
         var11.toolCheckProp().set(false);
         var11.speedProp().set(2.0);
         var11.enabledProp().set(true);
      }

      if (var3 >= 146 && var3 <= 290 && var3 % 2 == 0) {
         BlockPos var12 = new BlockPos(this.clutchX + 3, this.nukerY, this.clutchZ);
         int var13 = 0;

         for (int var14 = this.clutchX + 2; var14 <= this.clutchX + 4; var14++) {
            for (int var17 = this.nukerY; var17 <= this.nukerY + 1; var17++) {
               for (int var8 = this.clutchZ - 1; var8 <= this.clutchZ + 2; var8++) {
                  if (var1.field_71441_e.func_180495_p(new BlockPos(var14, var17, var8)).func_177230_c() == Blocks.field_150377_bs) {
                     var13++;
                  }
               }
            }
         }

         String var15 = S.d("OPM=", 194791144);

         try {
            EntityPlayerMP var18 = var1.func_71401_C().func_71203_ab().func_177451_a(var2.func_110124_au());
            var15 = var18.func_70694_bm() == null ? S.d("qlM=", -1001872064) : var18.func_70694_bm().func_82833_r();
         } catch (Exception var10) {
            var15 = S.d("xpfkzOXq", 153733982);
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "RkW1nBDgQvQXgzmII/ivPOiq+nQVuJGox6giquPKVK8C+7N05WY+gaWuLYIT1GJIKzKyGeGWmlGCokEAMsBw9AmiDWg8DXmixaNHL787ewZi1dyiBLGzXNoa5yny/EkJ4Ssw4iRrOJVdvQ==",
                     -579753984
                  ),
                  var3,
                  var1.field_71441_e.func_180495_p(var12).func_177230_c().func_149732_F(),
                  var13,
                  var2.func_70694_bm() == null ? S.d("St8=", 926334138) : var2.func_70694_bm().func_82833_r(),
                  var15
               )
            );
      }

      if (var3 == 292 && !this.demoShotB) {
         this.demoShotB = true;
         ScreenShotHelper.func_148259_a(
            var1.field_71412_D, S.d("gfU5ho2eqgOlLXZu963MOZertgexnLkzgOpIXw==", -1146910582), var1.field_71443_c, var1.field_71440_d, var1.func_147110_a()
         );

         try {
            Files.write(
               new File(var1.field_71412_D, S.d("bX4pXJPOatF873LmiO34jg==", 1818397651)).toPath(),
               this.clutchLog.toString().getBytes(S.d("i4Fu4kUEUXCKBQ==", 1632584673))
            );
         } catch (IOException var9) {
         }
      }
   }

   public static boolean wanted() {
      return System.getProperty(S.d("DXGmPnnDplA1pptA+FDyCeE1O4M=", -1354965559)) != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.func_71410_x();
         this.ticks++;
         if (var2.field_71439_g != null && var2.field_71439_g.func_110143_aJ() <= 0.0F) {
            var2.field_71439_g.func_71004_bE();
            var2.func_147108_a(null);
         }

         if (System.getProperty(S.d("/bqhOwcDaLw6xgXe6zaCpaQbT18lmiFVgiuPYX5S", 2095180298)) != null && this.ticks == 60) {
            StringBuilder var26 = new StringBuilder();

            for (Tab var31 : ClickGui.allTabs()) {
               if (!var31.aggregate) {
                  for (Tab.Module var37 : var31.modules) {
                     var26.append(var31.title).append(S.d("UH8EiI9+", -1810954446)).append(var37.name).append('\n');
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
                              ? S.d("sQ0UNoKPAynlp+dHJqLims0yMiYAiFa+TV1fPd4Q", -728369975)
                              : (
                                 var13
                                    ? S.d("QDhQn2QYYHkjcd++8UHUIiiB", 321624205) + var45.title + S.d("5hiDEQ==", -983619168)
                                    : S.d("yFWT6At6", -1807272691) + var45.title + S.d("CY/k6g==", 1594510620)
                              )
                        );

                        for (Setting var15 : var45.settings) {
                           var26.append(S.d("A5WbkhLa7no=", 803779886)).append(var15.label);
                           if (var15 instanceof Setting.Mode) {
                              Setting.Mode var16 = (Setting.Mode)var15;
                              var26.append(S.d("CQ/uM7EI", -1582649162)).append(String.join(S.d("qdzR/7zb", -927123264), var16.options())).append('}');
                              StringBuilder var17 = new StringBuilder();
                              int var18 = 0;

                              for (String var22 : var16.options()) {
                                 if (var16.optionTip(var22) == null) {
                                    var17.append(var22).append(';');
                                 } else {
                                    var18++;
                                 }
                              }

                              var26.append(S.d("IlgCTEamEYMdKQlh/9g=", 710949336))
                                 .append(var18)
                                 .append(S.d("ITb/TiYkDdOo0RVm3xifuwjR", -685516730))
                                 .append(var17)
                                 .append(S.d("7Ha6ZkAwdwt/Cg==", -821938248))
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
                  new File(var2.field_71412_D, S.d("fDljP8i4RhqYEz+4T2nj78LyBzaTyA==", -819778600)).toPath(),
                  var26.toString().getBytes(S.d("UKKYkPPn1yN7Dw==", -1080555727))
               );
            } catch (IOException var23) {
            }

            var2.func_71400_g();
         } else if (!this.worldStarted) {
            if (var2.field_71462_r instanceof GuiMainMenu && this.ticks > 40) {
               this.worldStarted = true;
               WorldSettings var25 = new WorldSettings(0L, GameType.CREATIVE, false, false, WorldType.field_77138_c);
               var25.func_77166_b();
               var2.func_71371_a(S.d("Bp16NeROLsU2DvXi/zb+mzjGvyA=", -1031901717), S.d("AdmeMzm34679HM9yQYvVui5dtsM=", 1881566915), var25);
               this.ticks = 0;
            }
         } else if (var2.field_71439_g == null) {
            this.ticks = 0;
         } else if (System.getProperty(S.d("ltIrybUSlGT9oWTuExgFrvnCQ3Y=", 859351729)) != null) {
            this.profTick(var2);
         } else if (System.getProperty(S.d("JABT/6pJJV7UVw9a8ZcSz+FsSh8U+mn6KncPQ2tl8rbchb2dVnoM5e68", 1414437468)) != null) {
            if (this.ticks == 20) {
               var2.func_147108_a(new RenderTest());
            } else if (this.ticks >= 30) {
               ScreenShotHelper.func_148259_a(
                  var2.field_71412_D,
                  S.d("ajl7p4HMs9NxNoqPTHeSIL0Qry7TFmDHWWygSiG47Wv4SzXqvU8nUQ==", -1172782869),
                  var2.field_71443_c,
                  var2.field_71440_d,
                  var2.func_147110_a()
               );
               var2.func_71400_g();
            }
         } else if (System.getProperty(S.d("j2qVhoy3gfdNuaFuLsRwez1xJRBY56AessKAkbmRR4w=", -1526399588)) != null) {
            if (this.ticks <= 110) {
               this.clutchTest(var2);
            } else if (this.batch.tick(var2, this.ticks - 110)) {
               this.batch.write(var2);
               var2.func_71400_g();
            }
         } else if (System.getProperty(S.d("UXmew9cYHvDuZE/kT7dFFuszkYv1kxHE81McRCP2ByBqrg==", 1259472736)) != null) {
            this.clutchTest(var2);
         } else if (System.getProperty(S.d("8h7/NgJOUOKZAEmEdGnT9ghWIKU7hL0kwWiPX06aqdg=", 787936427)) != null) {
            this.nukerTest(var2);
         } else if (System.getProperty(S.d("URGtg/saOWcUPNhipy/4axXhYakLL6TwC9eLIk1GRjfOARfkRkUv7A==", 457359961)) != null) {
            this.bedplatesTest(var2);
         } else if (System.getProperty(S.d("OYqc2qUmvi1HMu1cuiI3slHa/UYz8/RM/HFzzODAcK0=", 485363427)) != null) {
            this.timerTick(var2);
         } else if (System.getProperty(S.d("0tLnlqPcGx0S5RWv8KAS2slel1DGo953jX7kbtWx3LucovAjrcs=", -18528557)) != null) {
            this.bedBreakTest(var2);
         } else if (System.getProperty(S.d("rnfdKhRcAitN76SjNgPu46gDM/8HYRwFOpLJN8pLVH3bFXdKR5k=", 2042647513)) != null) {
            this.autoToolTest(var2);
         } else if (System.getProperty(S.d("9ITl10Nw4IKdgd8BrJvQ4ZepDVVWOQS/ehsuHRzUvpYlLQ==", 183715144)) != null) {
            this.configTest(var2);
         } else if (System.getProperty(S.d("svTxsl5+SFGb55p+OdvWrnMbN+Mv1x3AF1yNQiBv+RmtydDa", -1011164537)) != null) {
            this.modeTipTest(var2);
         } else if (System.getProperty(S.d("EACt9WFHm/vZ7583Gr060mNEMFXu/r/yiX/N5yWxn5w4aobQBMo=", 1573342263)) != null) {
            this.dropdownTest(var2);
         } else if (System.getProperty(S.d("zuH4/iYLWAirP8KxfHquNV5tGrGmSuKBVH8bxU6od/PC6W/lAVS2KA==", 1145930663)) != null) {
            this.antiPearlTest(var2);
         } else if (System.getProperty(S.d("JS3mdALyiEkxwxGrDRfCOUOohSIKeZPwgzvxqTO+", 1888531158)) != null) {
            this.againstWallTest(var2);
         } else if (System.getProperty(S.d("dNit3BVuMPVm8yuNHQ1mZru6qltAzgau0dhtXj3hW0fWbMYc", 1185801084)) != null) {
            this.velocityHoldTest(var2);
         } else if (System.getProperty(S.d("ZiGGHZjNwOeASyDZ7iT1OVbi00EJhKaK668nunFuEKrglw==", -1568287079)) != null) {
            this.batch2Test(var2);
         } else if (System.getProperty(S.d("b558ShKBUB9vByWsM5Sc3RvnBkObNj8L/e8zpqnN9Ms=", 2039952551)) != null) {
            this.viewClipTest(var2);
         } else if (System.getProperty(S.d("DhQRiWzIOJwa7bvPPelAQTAdD2dDmqqP3oDsBQ==", -457016724)) != null) {
            this.licenceTest(var2);
         } else if (System.getProperty(S.d("tdNzKJEQFrcpo38tEUtn4orJGjY+FaFhYVcbIsjbAN4=", 1697438892)) != null) {
            this.bedWarsGuiTest(var2);
         } else if (System.getProperty(S.d("26vJCuhh0zsMWene1zFxEGYstuRy/myaIEFI4eTaT6qFcg==", 1064383695)) != null) {
            this.clickTest(var2);
         } else if (System.getProperty(S.d("k6zUjAM4bs32Q9dD6cM7ZBt+RGhCZFjN3+qB/D1PO9ZfAnAR", -1432589226)) != null) {
            this.visualsTest(var2);
         } else if (System.getProperty(S.d("4s0SK10j6YXvfA3nMBK1IcQVOEGTH7y4W2YES3H0BsiR1SYiOyw=", 766689859)) != null) {
            this.bridgingTest(var2);
         } else if (System.getProperty(S.d("SiSrvk+3xCjWKr+u+0N/m0534hkypZ0Gw9ks7mOMLy6j3xwM", 251619626)) != null) {
            this.placersTest(var2);
         } else if (System.getProperty(S.d("IU/4vn9SURv/st5TTcYFCjh7caok8+/AIwctAv9Ym1bXZ5FjInQ=", 1739772824)) != null) {
            this.fireballTest(var2);
         } else if (System.getProperty(S.d("Jx47Y3gdli4z8sxIgyJS29Ky8wBfM7LDXV9GrH8TC5eyUQ==", -1927191952)) != null) {
            this.fisherTest(var2);
         } else if (System.getProperty(S.d("8KybPr6GNOdcWbMvKbF2+uim4t1HWjinILSmIdyf", -1835262935)) != null) {
            this.swapTest(var2);
         } else if (System.getProperty(S.d("q+da0tq+HcUdWUqLIM2zjuxZ9+2+VkMVNwhcAhMb", -457364563)) != null) {
            this.demoTest(var2);
         } else if (this.page == -1 && this.ticks < 80) {
            String var24 = System.getProperty(S.d("plsK1WXN9UIzkAx5nrWvZtcyJRWhr6HVCJK7tD+o", 1996229122));
            if (var24 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().guiFontProp().set(var24);
               Snowy.instance.getGuiConfig().listFontProp().set(var24);
               Snowy.instance.getGuiConfig().noticeFontProp().set(var24);
            }

            String var27 = System.getProperty(S.d("NcHLOyBapVhOzK2zKGlnrUuiCFer2shH8ENlWw==", 1357799296));
            if (var27 != null && this.ticks == 1) {
               for (Tab var33 : ClickGui.allTabs()) {
                  for (Tab.Module var38 : var33.modules) {
                     for (Tab.Section var10 : var38.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Mode
                              && S.d("LUWd0IT/L4Omb3bQTJ7Win4/bsf3Ov0j", 737624708).equals(((Setting.Mode)var12).property().getName())) {
                              ((Setting.Mode)var12).choose(var27);
                           }
                        }
                     }
                  }
               }
            }

            String var30 = System.getProperty(S.d("jlwSKGjIJBmoHQw83dc8AEZQhxu0KhAqWJP4r01kjOs=", 717805883));
            if (var30 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().themeProp().set(var30);
            }

            if (System.getProperty(S.d("2qK9wmy15lKiiBo19CcVcKCxmlAzoGmnoyBHfr2rNVKDdA==", 1328203788)) != null && this.ticks == 1) {
               s var34 = Snowy.instance.getBedESP();
               var34.panelProp().set(true);
               var34.themeColourProp().set(false);
               var34.bedFillProp().set(true);
               var34.bedOutlineProp().set(true);
            }
         } else {
            String[][] var3 = this.pages();
            int var4 = Integer.getInteger(S.d("8xsggqlaGRnO6f8KYj2xcE+QRVpsqFP70wsuky2vxxSk5g==", -1425706826), 0);
            boolean var5 = var4 > 0 && this.page >= 0 && var3[this.page].length > 2 && S.d("h2D0tVw1", -2007424617).equals(var3[this.page][2]);
            if (var5 && this.ticks >= 10 && (this.ticks - 10) % 3 == 0 && (this.ticks - 10) / 3 < var4) {
               ScreenShotHelper.func_148259_a(
                  var2.field_71412_D,
                  String.format(S.d("Yqb2zslhRtb9k4/eaRtWcg2KK11/EBF6h51IGg==", -86162652), (this.ticks - 10) / 3),
                  var2.field_71443_c,
                  var2.field_71440_d,
                  var2.func_147110_a()
               );
            }

            if (this.page >= 0 && this.ticks == 25) {
               String var6 = var3[this.page].length > 2
                  ? String.format(
                     S.d("+c/cosJ1devkqu1mCmStsE7R7Ua/kPunRVjcmZwFzYZ/ftLD", -315094133),
                     this.page,
                     var3[this.page][1].replaceAll(S.d("gjMYohZVq7XM0pRhNiysEKBwxAuW1AXL", -161544964), ""),
                     var3[this.page][2]
                  )
                  : S.d("cdT3POeYVO1YzDOF2zYqn1vto94=", 944877827) + this.page + S.d("g0BnVITfceM=", 118262833);
               ScreenShotHelper.func_148259_a(var2.field_71412_D, var6, var2.field_71443_c, var2.field_71440_d, var2.func_147110_a());
            }

            if (this.page == -1 || this.ticks >= (var5 ? 12 + var4 * 3 : 30)) {
               this.page++;
               this.ticks = 0;
               if (this.page >= var3.length) {
                  var2.func_71400_g();
                  return;
               }

               if (S.d("db9PF5ZkeuM8aw==", -576831663).equals(var3[this.page][0])) {
                  var2.func_147108_a(new GuiScreen() {
                     public void func_73863_a(int var1, int var2x, float var3x) {
                        func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, -15330768);
                        FontRenderer var4x = Snowy.instance.getGuiConfig().guiFont();
                        String[] var5x = Draw.iconModules();
                        byte var6 = 6;
                        int var7 = this.field_146294_l / var6;
                        byte var8 = 34;

                        for (int var9 = 0; var9 < var5x.length; var9++) {
                           int var10 = var9 % var6 * var7 + 10;
                           int var11 = var9 / var6 * var8 + 8;
                           Draw.icon(Draw.moduleIcon(var5x[var9]), var10, var11, 18.0F, -34120);
                           var4x.func_78276_b(var5x[var9], var10 + 24, var11 + 5, -1);
                        }
                     }
                  });
                  return;
               }

               if (S.d("8gyMLbOGHmM4ahw6S/mjEvYr", -1440037046).equals(var3[this.page][0])) {
                  var2.func_147108_a(new BedPanelEditor(null));
                  return;
               }

               if (S.d("Gzt/bLc8", -1985977967).equals(var3[this.page][0])) {
                  var2.func_147108_a(null);

                  for (Tab var7 : ClickGui.allTabs()) {
                     for (Tab.Module var9 : var7.modules) {
                        if (S.d("NZIIbK6QsmcjGwUgZAN8rzuCYoKFWlOl", -1839137507).equals(var9.name) && var9.setter != null) {
                           var9.setter.set(!var9.getter.get());
                        }
                     }
                  }

                  Snowy.instance.getAnticheat().samplePopup();
                  return;
               }

               ModernGui.showPage(var3[this.page][0], var3[this.page][1]);
               if (var3[this.page].length > 2) {
                  if (S.d("gS8Kssk1", 178514059).equals(var3[this.page][2])) {
                     ModernGui.scrollToEnd(var3[this.page][1]);
                  } else {
                     ModernGui.scrollToTop(var3[this.page][1]);
                  }
               }

               if (S.d("fn2s/MSe", -678213063).equals(var3[this.page][1])
                  && System.getProperty(S.d("DW6y9hk/j9/TcXBT4xKvILvpSq9X6z4P7sw/H2A+7QCTTA==", 1679500078)) == null) {
                  ModernGui.scrollToEnd(S.d("8iKK3tN1", 307375172));
               }

               if (S.d("7R6BbrnbuyI+A4Tejwjn3+F1JiOk0g==", 1859733098).equals(var3[this.page][1])) {
                  ModernGui.menuToOpen = S.d("Lze8wDrU983osTH2", 1775786198);
               }

               var2.func_147108_a(new ModernGui());
               Mouse.setCursorPosition(var2.field_71443_c - 4, var2.field_71440_d - 4);
            }
         }
      }
   }
}
