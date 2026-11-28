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
import com.snowy.z.Recovered_0;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_16;
import com.snowy.z.Recovered_1l;
import com.snowy.z.Recovered_1p;
import com.snowy.z.Recovered_24;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_6;
import com.snowy.z.b;
import com.snowy.z.c;
import com.snowy.z.d;
import com.snowy.z.g;
import com.snowy.z.h;
import com.snowy.z.i;
import com.snowy.z.j;
import com.snowy.z.k;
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
      {S.d("fynpPeNzd7pooWpH", -1836225016), S.d("1/pfNdPyEeGE9IPhbNn03rnV", -1904846146)},
      {S.d("1hcLC+oawhLGBoUm", -828069956), S.d("B9AdT8lv+6z/Soleef1/euHaBJMRlhRC0yU=", -1197831813)},
      {S.d("8KlZ7I8nz0NMKPut", 170987792), S.d("DeUsVNWoVB6Q3/m3GWaFGQbxcFtLBaVcpt4=", 810614454)},
      {S.d("rjaF28A2D2TzWeHe", 263035865), null},
      {S.d("A4SdZWhU6Cw3Gffu9CKaOymi", -1149838044), S.d("mHW76gte", 867217110)},
      {S.d("Gy2h1qiXj3A8kkMh1nw=", 10400254), S.d("0NwhLURZa0IJI1m+/22uMEgyt6mdOA==", -2108266456)},
      {S.d("wkpKKEkx", 1048597794), null}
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
         if (System.getProperty(S.d("x0GMmH234NFMaTb8rok/3Apv/daq44HqReWaNA==", -1613999884)) == null) {
            this.PAGES = FEW_PAGES;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = System.getProperty(S.d("NdMU6kU0bsyIBGqLMR/C5FjHWxWENu6k+Vk9jjXz", -1159444217));
            List var3 = var2 == null ? null : Arrays.asList(var2.split(S.d("rK0=", 740539053)));

            for (Tab var5 : ClickGui.allTabs()) {
               if (!var5.aggregate) {
                  for (Tab.Module var7 : var5.modules) {
                     if (var3 == null || var3.contains(var7.name)) {
                        var1.add(new String[]{var5.title, var7.name, S.d("rKxwYDHK", 1580199330)});
                        var1.add(new String[]{var5.title, var7.name, S.d("WBiQpt4T", -1497625571)});
                     }
                  }
               }
            }

            if (S.d("n3bQCDgN8dwuRTyJ", -1690166988).equals(var2)) {
               var1.add(new String[]{S.d("OqUuVFbrqEuvOzLjTbQSWDKY", 1777172285), null});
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
                     if (var60 instanceof Setting.Toggle && S.d("9X3+MIhq/biYt1o26xk=", 1274019899).equals(((Setting.Toggle)var60).property().getName())) {
                        ((Setting.Toggle)var60).property().set(false);
                     }
                  }
               }
            }
         }

         var1.gameSettings.limitFramerate = 260;
         var1.gameSettings.enableVsync = false;
         var1.gameSettings.pauseOnLostFocus = false;

         for (Mod var33 : Mods.all()) {
            var33.enabledProp().set(false);
         }

         for (Tab.Module var34 : ClickGui.switchableModules()) {
            if (var34.setter != null) {
               var34.setter.set(false);
            }
         }

         String var28 = System.getProperty(S.d("lJKvYbcJYsxI12+HHa+8QH0RjP17CLKcyIFh+HKY", 1208717151));
         if (var28 != null) {
            EntityPlayerSP var35 = var1.thePlayer;
            var35.sendChatMessage(S.d("HIJv5mflY1A0+hhTJlMejnfK3NxLZaXta8Bij85vdgophTOBNxX3UO6g7VtJvn2AUghvIBC4j5xSrw==", 1790070080));
            int var39 = Integer.parseInt(var28);

            for (int var45 = 0; var45 < var39; var45++) {
               double var51 = var45 % 12 - 6;
               double var58 = var45 / 12 - 4;
               var35.sendChatMessage(
                  String.format(
                     Locale.ENGLISH,
                     S.d(
                        "j/kApvG8rHHw+scQqBGLCDIMDyl84ecSUGPTeGeHm/Wm66oo/A6iL+oEQGhWrcPGnkSbJKRmcpGgUUX5bWEaXc6BPVdNOeuhtcJAmJg+KbDXRNS6/ojN+ED3t2o1goxsM49JDGCPpeLfJG4mksESVVLUonNSVuvpOoV5R85QB+3MfC4De+w=",
                        475949073
                     ),
                     var51,
                     var58,
                     var45
                  )
               );
            }
         }
      } else {
         String var2 = System.getProperty(S.d("S0wDDT56t5DHb8JDa0kHxgIpcsJD536J6+QBorL3966i9w==", 549778227));
         if (var2 != null && this.ticks == 30) {
            this.profCrowd(var1, S.d("D7Mx9A==", 1931636321).equals(var2));
         }

         if (System.getProperty(S.d("WtYgE52koG3v++ZklsBeB4UMAB3H5fv8imRNQQ==", -1785188943)) != null && this.ticks == 32) {
            String[] var3 = new String[]{
               S.d("/20PrcDuDbCVTw==", 1433408159),
               S.d("6p2pWDCt+GmNaxY2xfGI5g==", 1849181750),
               S.d("oHBBT/W+RUcjO5AhTHJGTrEj", -962696956),
               S.d("9J19iobSiK9jqyU/lOk/JlkA/T7GpVLn", -1719836544),
               S.d("7NJeAuoO06zGwk1YD1BdWg==", 1143370226),
               S.d("CphRUrpBaW4pdCRG", 1651396023),
               S.d("KPGW5cu5kqlSKbDXSwf/h2aU", 495586981),
               S.d("omxZ+gXpa52AcOvn", -1229683440),
               S.d("m1x9UWWZvz98YJ0jDEauz5HqUh0=", 1272540554),
               S.d("m9O2Ba/RbsoLysjs", 158315012),
               S.d("/60IK7xap7eR6TN8ja3RRDyUITY=", -498871905),
               S.d("lc5xi40qtF+T3sgk9vTGweCI", 1307908955),
               S.d("aY4H4BJ85BZSM4ziG+0FZrHFiFBawA==", 759106176),
               S.d("k9MlD2/5QVJ3qs7bhMfuAsGr+rlQbg==", 212028308),
               S.d("86ALJDHfhAtnzBwT", 113528595),
               S.d("5RFauvHW0PXXt7waixz7vHe1hHD6zYQarbg=", -613275026),
               S.d("uu/mF+EtdCskz3qF4TwPewXWYos=", 1401717485),
               S.d("+wv3agEi6MVW2n+v1sSAzLw/1FH8Dw==", -1927745373),
               S.d("iV9HyVpm4rqwPg4tgX0=", 127586026),
               S.d("7dpZ600plKGP3pPmWoY=", -1827644905),
               S.d("lGAHFJdiZFfrsw==", -1132007540),
               S.d("j9OKc7Y6m8cWOdUxEmN10FdU+sZGLA==", -2042951680),
               S.d("P9JIjbAToB3EXOVJA9bcSiO7mAE=", -1360838629),
               S.d("j5OG4hgC+csRKgVKBnRekcSm", -361270309),
               S.d("kw9T0D5vQYakj90GykL+CC8t", -188586082),
               S.d("P5g481GbFAYyyx7oKyCc7Kthuw8=", 159773989),
               S.d("bBES/g68z0heRWE+Ap0wOOiizhk=", 1189688617),
               S.d("RGTKX7Xtf5ksVmQNXbwCjatB", -653885651),
               S.d("QARydhBzXWDwUjkeLKGR4sJbcNk=", -1143424243),
               S.d("/U8Lt7gMfEmrcjxT", 641839496),
               S.d("HNt4NTZNzr67penJXMFLZk2G", 895460591)
            };
            StringBuilder var4 = new StringBuilder();

            for (Tab var6 : ClickGui.allTabs()) {
               for (Tab.Module var8 : var6.modules) {
                  if (!skipped(var8.name, var3)) {
                     for (Tab.Section var10 : var8.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Toggle && S.d("NQFzqwT1lG2bYksgruc=", -1301222179).equals(((Setting.Toggle)var12).property().getName())
                              )
                            {
                              ((Setting.Toggle)var12).property().set(true);
                              var4.append(var8.name).append(S.d("DJdthw==", -179361068));
                           }
                        }
                     }
                  }
               }
            }

            for (Mod var46 : Mods.all()) {
               if (!skipped(var46.name, var3)) {
                  var46.enabledProp().set(true);
                  var4.append(var46.name).append(S.d("94ZFCw==", -1825888464));
               }
            }

            this.profLog.append(S.d("7X1swYtuXg0=", 944599967)).append(var4).append(System.lineSeparator());
         }

         if (var2 != null) {
            var1.inGameHasFocus = true;
            if (S.d("Ax/Dag==", 1648264654).equals(var2) && this.ticks > 30 && this.ticks % 40 == 0 && this.profTarget != null) {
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
               .append(S.d("YY3qzRu6kGgCgoS6Gk4=", 343196573))
               .append(System.getProperty(S.d("utL/kWIoCmPFWcXjEBHBOw8gPUW0GQTB3Aodez5S98HlOA==", 683679882), S.d("Ky0=", -1588918264)))
               .append(' ');
            this.profLog
               .append(S.d("aAjLRgEYFDYScw==", -1949363988))
               .append(System.getProperty(S.d("u5rXJZdbqcoCGnAxRieyeKipw6tIn/epYI8vD5Zb", -1711718741), S.d("6UI=", -222699140)))
               .append(S.d("5aComVYZAadp8OJifR+cuChvbkLbpo3jhP+Pfiaz1OU=", 1655533846))
               .append(var1.theWorld.loadedEntityList.size())
               .append(System.lineSeparator());
            this.profLog
               .append(
                  S.d(
                     "IERajZfdGMjl+PTgm4Y/G0gN9IdnVExtKUdO2YTkUVFgL+jjc5lljsaoo74rsl0kb1j0eIyHJiLFX1oPoVZycfQivfEXp+G8PPTjzVm+at3lXEs/tCsI3nKc7yrTLnAcDGtpPEDmFVX19tqFtzZnTXXU+qxcRO5gSOcca/Qznqr/W2v4dI8BA/zM6WuANtCIbxc=",
                     -149035940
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
                        S.d("RDPg/Vkf0QSxWo7yFjGjpnT1Z0exLUeW35migCmT4S+upXgCY+u8knQFRcDZhlEIhFcqhQcBYdOCakUvm6o=", 194415866),
                        (this.ticks - 60) / 20,
                        Minecraft.getDebugFPS(),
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
                  .append(S.d("bcizUxP8whorFn9xUI1jHNGrkPjsN7omlejJWNWf7VSzrO72rqMCyqS5KkLQ0WkE649Nj5sR3XBKGQ==", 1936702906))
                  .append(System.lineSeparator());
               this.profLog
                  .append(
                     S.d(
                        "WuBkCO6ds0j+ln15CcEQwz50m3zOYo7Y5e7dgd2l8jObw95QXxWF3A/AsIAPBaLan0MJbZ41bji5aXLUUZeOErZmUxijc5+kWNEa6MJMgLRtP3LKm6nECjD2UEtMgw==",
                        -1056972897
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
                           S.d("sjKqSbWrDVm7LCpPi6R6jwqX4AcGF2C4mo7jGYz5Fmr9GAYwH9T5pK7f1GA=", 2106643956), var42.getKey(), var48[2], var52, var59, var62
                        )
                     );
               }

               this.profLog
                  .append(System.lineSeparator())
                  .append(
                     S.d("pPBAXdvEi7vLpdOtDYmDAq8YszxoyKg49fRJ3MW4+2H2fveIMvMiaDhMhbjO9bqRutJfRqMn1oaZ0/2inKNT9ckSjABSxofh7c7VytvGFYJgP6lZCtTOCG0+", -148541276)
                  )
                  .append(System.lineSeparator());
               this.profLog
                  .append(S.d("VQEU78qz3Luldongjocq7JyEAPsWzWnjHZTbltWr0G1vBSyALN3fIdK/n+VLWYz8p1OgphbwCFS5Kx6z1Ys=", -1784922024))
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
                           S.d("dpidtJC2OqndPGm/s2Jc70i/wht0Kk7qGFjGqcvWIPnyxw==", 972322908),
                           var53.getKey(),
                           var56[2],
                           var56[0] / 1000000.0,
                           var56[1] / 1048576.0
                        )
                     );
               }

               try {
                  Files.write(
                     new File(var1.mcDataDir, S.d("jxSpswzj8z9zi5vyYASm/w==", -824099092)).toPath(),
                     this.profLog.toString().getBytes(S.d("8yyHFREMUrAjxw==", -1525167995))
                  );
               } catch (IOException var24) {
               }

               var1.shutdown();
            }
         }
      }
   }

   private void profCrowd(Minecraft var1, boolean var2) {
      EntityPlayerSP var3 = var1.thePlayer;
      var3.sendChatMessage(S.d("GqI+kg9QAP3VEY4cZFhFyBWosKBaDA==", 2106898593));
      var3.sendChatMessage(S.d("6nmsFTE+12Rga6rXc1wSUAGWf250wfrOsrib72DxmLA5vKrfQjeg5Ize5bJ5bA==", 755089972));
      var3.inventory.currentItem = 0;
      EntityOtherPlayerMP var4 = null;

      try {
         Field var5 = NetHandlerPlayClient.class.getDeclaredField(S.d("vTaVX6c6kh+4HQ9XSiBq4RzUhsC3BgT8T88=", 1273300694));
         var5.setAccessible(true);
         Map var6 = (Map)var5.get(var1.getNetHandler());

         for (int var7 = 0; var7 < 16; var7++) {
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("KxniEClPkauFtA==", -1864797662) + var7);
            var6.put(var8.getId(), new NetworkPlayerInfo(var8));
            EntityOtherPlayerMP var9 = new EntityOtherPlayerMP(var1.theWorld, var8);
            double var10 = var7 * Math.PI * 2.0 / 16.0;
            double var12 = 4.0 + var7 % 4 * 2.0;
            var9.setPositionAndRotation(var3.posX + Math.cos(var10) * var12, var3.posY, var3.posZ + Math.sin(var10) * var12, var7 * 22.5F, 0.0F);
            var9.setCurrentItemOrArmor(0, new ItemStack(Items.diamond_sword));
            var9.setCurrentItemOrArmor(1, new ItemStack(Items.iron_boots));
            var9.setCurrentItemOrArmor(3, new ItemStack(Items.iron_chestplate));
            var9.setCurrentItemOrArmor(4, new ItemStack(Items.diamond_helmet));
            var9.setHealth(4.0F + var7);
            var1.theWorld.addEntityToWorld(-5000 - var7, var9);
            if (var4 == null) {
               var4 = var9;
               this.profTarget = var9;
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }

      Item[] var15 = new Item[]{Items.diamond, Items.emerald, Items.gold_ingot, Items.iron_ingot, Items.stick};

      for (int var16 = 0; var16 < 30; var16++) {
         EntityItem var18 = new EntityItem(
            var1.theWorld,
            var3.posX + var16 % 6 * 1.3 - 3.0,
            var3.posY + 0.1,
            var3.posZ + var16 / 6 * 1.3 + 2.0,
            new ItemStack(var15[var16 % var15.length], 1 + var16 % 5)
         );
         var18.setInfinitePickupDelay();
         var1.theWorld.addEntityToWorld(-5100 - var16, var18);
      }

      if (var2) {
         for (Mod var19 : Mods.all()) {
            String var20 = var19.name;
            if (S.d("hmFVpSNh", -877903834).equals(var20)
               || S.d("T6LOV2MphUaNHg==", 158479552).equals(var20)
               || S.d("lLVlqpcfKJUWQdfCWcYjrw==", 1994975691).equals(var20)
               || S.d("ndi6aeDNSsrfLnjxPigNeCzW", 709027270).equals(var20)
               || S.d("6zQS2MkTjuARGlbd8LQcjKN4sno=", 460885529).equals(var20)) {
               var19.enabledProp().set(true);
            }
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
         setOpt(S.d("aEdxg57211kNiMhzFviInuxq", -33576181), S.d("ILHXceVH647VnFZRD1vN7UaW", 648834534), true);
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
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 == 20) {
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         this.clutchX = MathHelper.floor_double(var2.posX);
         this.clutchZ = MathHelper.floor_double(var2.posZ);
         var2.sendChatMessage(S.d("j3gXDXna8uERAcHnkJgM/SeCO/XsYw==", -933826323));
         var2.sendChatMessage(S.d("wqSnk9Lm79FknpGJFrVuOGXd", 1614818267));
         var2.sendChatMessage(S.d("COWQX0eMap4O93kGMvqS5LWxPPAqKVlkdDsp2df0QiY=", 661438105));
         var2.sendChatMessage(
            String.format(
               S.d("4fxJ+A4EVBVamDQr2+vOWgIAxciC5H31YveNEbLZdzMubS0pBMz8p3PkI+6h6u+an/g6a72j", -2061288458),
               this.clutchX - 8,
               this.clutchZ - 8,
               this.clutchX + 8,
               this.clutchZ + 8
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("SBs/wuQxFbWQdqsc68Dqgel23iowCbtVflqZBQ1GQcc7HssFEeHNqueCS6hdBvUfpTf00qk8w3T57Q==", -1254673690),
               this.clutchX,
               this.clutchZ - 5,
               this.clutchX,
               this.clutchZ + 5
            )
         );
      }

      boolean var4 = S.d("j1+lyRNl2fYMeI670bwA3A==", -1019289902)
         .equals(System.getProperty(S.d("+T0AJAOfyKM1BtMJn/+/eDOrSS316u6FmExsq0vlCs61Mg==", 304762538)));
      boolean var5 = var4 || S.d("/kIyY9HGcSE=", -1524183186).equals(System.getProperty(S.d("JGEoJU6vyTAlJtCsH+j7RSU0oviIV8PSfiurL1qceX+9jA==", 1540439987)));
      if (var4 && var3 >= 60 && var3 < 100) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), true);
      } else if (var4 && var3 == 100) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), false);
      }

      if (var3 == 40) {
         var2.sendChatMessage(
            String.format(
               S.d("EuuVXGF+hbQPrPEM89h4o2yRiJPWZ/YfJGceL5PjOclpm4sEjQ3TO7ymDvE=", -2048500864),
               this.clutchX,
               this.clutchZ,
               var5 ? S.d("tgIYnj+tNPfcCQ==", -1623738433) : S.d("LYrQMl/2daRx4c4U", 226406816)
            )
         );
         var2.capabilities.isFlying = false;
         var2.sendChatMessage(S.d("U6d7AwBCLfJzS/wBZpRi3tnnMD6OB8pLM8okc5IOtz0=", -1954509517));
      }

      if (var5) {
         if (var3 == 60) {
            var1.displayGuiScreen(null);
            KeyBinding.setKeyBindState(var1.gameSettings.keyBindBack.getKeyCode(), true);
         }

         if (var3 == 100) {
            KeyBinding.setKeyBindState(var1.gameSettings.keyBindBack.getKeyCode(), false);
         }
      }

      boolean var6 = S.d("v8rqR0a5", 504272337).equals(System.getProperty(S.d("i5V1w+1CQdl92OO7oeETsE5cC8evmr+ltoLgt4vomXk3VQ==", 1381007197)));
      String var7 = System.getProperty(S.d("HNKVr+OK3n+p4UJUtqB+1wGqOi22fZ6/UGA=", 1532277802));
      if (var7 != null && var3 == 58) {
         double var8 = Double.parseDouble(var7.split(S.d("aFE=", -1962963326))[0]);
         var2.setPosition(var8 < 0.0 ? this.clutchX - 0.29 : this.clutchX + 1.29, var2.posY, var2.posZ);
      }

      if (var7 != null && var3 == 60) {
         String[] var15 = var7.split(S.d("B5g=", -580238669));
         var1.displayGuiScreen(null);
         var2.motionX = Double.parseDouble(var15[0]);
         var2.motionY = Double.parseDouble(var15[1]);
         var2.motionZ = 0.0;
         if (System.getProperty(S.d("ZJKhSHWUWt9ZDX7ywQYvY0D9y1SgQ9Eu7/7yncwqEozLvAmAECs=", 392329232)) == null) {
            var2.hurtTime = var2.maxHurtTime = 10;
         }

         this.clutchLog.append(S.d("BoqGJXqPkE11qo4OVKxmVmxCwlk=", 630054576)).append(var7).append(System.lineSeparator());
      }

      if (var7 != null) {
         var6 = false;
      }

      if (var3 >= 40 && var3 <= 60) {
         var2.capabilities.isFlying = false;
      }

      if (var3 == 60 && var7 == null && !var5) {
         var1.displayGuiScreen(null);
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), true);
         if (var6) {
            var2.setSprinting(true);
         }
      }

      if (var7 == null && !var5 && var3 == (var6 ? 62 : 60)) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), true);
      }

      if (var3 == (var6 ? 66 : 64)) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), false);
      }

      if (var6 && var3 >= 60 && var3 < 80) {
         var2.setSprinting(true);
      }

      if (var3 == (var6 ? 80 : 68)) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), false);
      }

      if (var3 >= 58 && var3 <= 110) {
         g var16 = Snowy.instance.getClutchAssist();

         String var9;
         try {
            Method var10 = var16.getClass().getDeclaredMethod(S.d("Dtd+vOQEThwQZWgL0nXnQg==", 79995296), Minecraft.class);
            var10.setAccessible(true);
            var9 = S.d("1pve0SATRhGxew==", 1573478124)
               + !Claims.blocked(var16, Claims.Resource.LOOK)
               + S.d("EqQLUIzYtBBwKO36", 1131651506)
               + !Claims.blocked(var16, Claims.Resource.SLOT)
               + S.d("syLiAWJ+KiHL7Au0B6r9CENq4e8=", -1663564853)
               + var10.invoke(var16, var1)
               + S.d("10X4RcDfQcw4Of/iEd4drlsev75Ndw==", 1234023248)
               + field(var16, S.d("ycgDgyHSivu2xoVVf5NBvIWS", 435998503));
         } catch (Exception var14) {
            var9 = var14.toString();
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "d9uQllUFO0VP2RcOiIFr8eVp9LoZkXkBP7uTC6lciyXRpPGvnNPTClg+0DC1IdOsOqlMyeYoJhIDAlNJy4z1jS0TVAXVqabDgz+/LBbl6a1U2y/Hfd63h0GJFJBejHWxeU/0DaLOJOcQ9oWYxH5KULlPIbYmoGItsPXbcqPY8q+Fo/xm",
                     433015277
                  ),
                  var3,
                  var2.posX,
                  var2.posY,
                  var2.posZ,
                  var2.motionY,
                  var2.onGround,
                  var2.getHeldItem() == null ? S.d("Grk=", 1019687232) : var2.getHeldItem().getDisplayName(),
                  g.placedThisTick(),
                  var9
               )
            );
      }

      if (var3 == 110) {
         StringBuilder var17 = new StringBuilder();

         for (int var18 = this.clutchX - 3; var18 <= this.clutchX + 3; var18++) {
            for (int var19 = 30; var19 <= 42; var19++) {
               for (int var11 = this.clutchZ - 6; var11 <= this.clutchZ + 6; var11++) {
                  Block var12 = var1.theWorld.getBlockState(new BlockPos(var18, var19, var11)).getBlock();
                  if (var12 == Blocks.wool) {
                     var17.append(var18).append(',').append(var19).append(',').append(var11).append(' ');
                  }
               }
            }
         }

         this.clutchLog
            .append(S.d("pSx/6QQisplO0O1Up8Qb2HI634qFMMGlThw+wmYx35c=", -1264075454))
            .append(var17)
            .append(S.d("JVNvHQ==", -590647985).replace(S.d("vHXI6A==", 1439052029), System.lineSeparator()));
         this.clutchLog
            .append(
               String.format(
                  S.d("XG/udCVE2XPej0LpTdoiJgke8rCQRVMcDq45TZ8Ux/sNcywNTDZALUrSSXXVNXXwY4LBpq6wJdvatZGnvH8tvtrsSpLwpBdiBOTtGrzj", -262312076), var2.posY
               )
            );
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "1/lVzFlC7OjLYMLMuVz4bvcyxj6TRTAkIIh6P/kIIcs61Z8EyQ2S2X9Jy+yyocj28tbvkM8PQ6CvRDbyHUXNcRf+aV+stYVCrU8AO5//p+LqIWfifp7gdkXcefE1v70R+b9/ZabSIc67GEul88lRkn1wSvGdTHxvRGLdyvhy2dQbRduuCSd/8QV/OIO5jyDLnRH/0cYiQ7GbfEdqcDcIReQb4jwY185c5Om412xk058=",
                     1185776243
                  ),
                  j.placements(),
                  j.turnedAfterPlacement(),
                  j.serverMisses(),
                  j.sameLookAgain(),
                  j.restored()
               )
            );
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("iqq+i/+hkEy5a/6BrBws2efaqLHaZubaJtOEsXYeqoo=", 1704597279), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("FX7k0hJL6gyr/0H1GAsg8eQJbEY=", 197506746)).toPath(),
               this.clutchLog.toString().getBytes(S.d("NqsD1K9DOTwqzQ==", -1291156449))
            );
         } catch (IOException var13) {
         }

         if (System.getProperty(S.d("l+arW2Gayrg5CuO2u2cji1It1fFleZTszaW8HUPwt78=", -1857344044)) == null) {
            var1.shutdown();
         }
      }
   }

   private void nukerTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = MathHelper.floor_double(var2.posX);
         this.clutchZ = MathHelper.floor_double(var2.posZ);
         int var4 = MathHelper.floor_double(var2.posY);
         this.nukerY = var4;
         var2.sendChatMessage(S.d("JsZ2jw1itAL6+1ukYKlPOZseU/HJwA==", 40735225));
         var2.sendChatMessage(S.d("uLODtiDp5+S1WOW6P2Vmmz4g", -834251819));
         var2.sendChatMessage(S.d("aQiZVTRE0UUnUArFCYwQpsJN/c1wuHs9P7jSbLeoA9zlXnSDxUGUSd9Oad9YFrnzfywDrw==", 1306045504));
         var2.sendChatMessage(S.d("sQHJB2DxzrOqq2XmikghjZw82lLWGKuMqcvVxg+U7alUJg==", 2001385257));
         var2.sendChatMessage(
            String.format(
               S.d("96/BgYWHxc61O1VF1wRDj+8qpOdjfKSpRDOcFSOk3IGEvSgDj+Jmklg9RwfwJ5tlEOFix+MijGA=", 839276535),
               this.clutchX + 2,
               var4,
               this.clutchZ - 1,
               this.clutchX + 4,
               var4 + 1,
               this.clutchZ + 2
            )
         );
         var2.sendChatMessage(
            String.format(S.d("eex01lkPhkqw5bpGaUTFs4Wbj1qHqVRYFUlg+ejFQRzEUlXuvjO7+B+c7j43u8qw", 340910945), this.clutchX + 3, var4, this.clutchZ)
         );
         var2.sendChatMessage(
            String.format(S.d("kW5FnJ3lK6HX76mQ+o1NQMsbw9CO1+u62dJN4ydVZXTYLTKF0r8GCkSaJO8vZkYR", -497647280), this.clutchX + 3, var4, this.clutchZ + 1)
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
                  if (var1.theWorld.getBlockState(new BlockPos(var7, var8, var9)).getBlock() == Blocks.wool) {
                     var6++;
                  }
               }
            }
         }

         String var13 = S.d("XFg=", -637062604);

         try {
            EntityPlayerMP var15 = var1.getIntegratedServer().getConfigurationManager().getPlayerByUUID(var2.getUniqueID());
            var13 = var15.getHeldItem() == null ? S.d("0Fc=", 1145283135) : var15.getHeldItem().getDisplayName();
         } catch (Exception var11) {
            var13 = S.d("TmEOExXKgxI=", -597262187) + var11;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "hdbK179t0ePOXqqC5Voz6j6H7uEB79oTdzD2R1R3Ocxu0MLF5w3GB2LFOYv7eaE3oWtB0ce4h7Odss9szLcDmwno1Z6vNsl+D1p6xqSF8z6dN6VxWGzF5IEEr5MfUTzm3sfR/IGzplV7zM3a62F7iMrVcPPumLMEHEWkZEGXzOA9Iv9Sf709fg==",
                     -2128773702
                  ),
                  var3,
                  var12,
                  var2.posX,
                  var2.posY,
                  var2.posZ,
                  var1.theWorld.getBlockState(var5).getBlock().getLocalizedName(),
                  var6,
                  var2.getHeldItem() == null ? S.d("Kjk=", 1050897426) : var2.getHeldItem().getDisplayName(),
                  var13
               )
            );
      }

      if (var3 == 200) {
         try {
            Files.write(
               new File(var1.mcDataDir, S.d("qbWvBIsv9J3V3G4H5xRKjPTq", -1812183909)).toPath(),
               this.clutchLog.toString().getBytes(S.d("ziuwuhy0M0bQRQ==", -410846000))
            );
         } catch (IOException var10) {
         }

         var1.shutdown();
      }
   }

   private void bedplatesTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = MathHelper.floor_double(var2.posX) + 7;
         var5 = this.clutchZ = MathHelper.floor_double(var2.posZ);
         var6 = this.nukerY = 60;
         var2.sendChatMessage(S.d("GQMcsKf7liyPE4cuo7VcNJ4QSBfJYA==", -1009265527));
         var2.sendChatMessage(
            String.format(
               S.d("Ugu/AtvuKK2hh6LhHu8IO74DetsZNJ9DhHMNNs3Vs216pIvPmR+TxJuTHUnMDR/IXpe9+4ns", -1807582492),
               var4 - 6,
               var6,
               var5 - 4,
               var4 + 4,
               var6 + 5,
               var5 + 4
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("1a8AbVPB83tHDhGZSIsOoDTpb2mHX2zOtieoD1EeGwnBrZ3aXU8dFKFgv7PvSKFKkUsiJHaQMrArPw==", 1632710217),
               var4 - 6,
               var6 - 1,
               var5 - 4,
               var4 + 4,
               var6 - 1,
               var5 + 4
            )
         );
         var2.sendChatMessage(String.format(S.d("LDB5jt7+6oHRU9z+bDlM/ufwHaywz5x4yRUbTqrKH0fUaSrAQQbBrqu4wUzV1wq1", 1769353692), var4, var6, var5));
         var2.sendChatMessage(String.format(S.d("X6acrr9MDcxVa62gW16U+CmEo0P6n+KymFBA2bMQcmNtnIZR74/xWiO5Vwj7HaAS", -241201053), var4, var6, var5 + 1));
         var2.sendChatMessage(String.format(S.d("1gMYoN6iUsJEzY1DR/xogPDArfAu8Ga6+NwP0tsWiLETJJvCSqsuK41jzfY4ax4sTCY2Og==", 1195844528), var4, var6 + 1, var5));
         var2.sendChatMessage(
            String.format(S.d("drREwQ0Mge3FtDv14t3nPy130q1XXg/fXsCA9t3wfdaaUrihglhcz6wq/edrCYfabjij6g==", -1620663282), var4, var6 + 1, var5 + 1)
         );
         var2.sendChatMessage(
            String.format(S.d("Xo5kaoYtRuVOjA8OxupG/k+sDsum7+1N9M0hEVArVoyOcdgjvW3743coi7HOjpUc4cPInyVEzls=", -312822666), var4 - 1, var6, var5, 0)
         );
         var2.sendChatMessage(
            String.format(S.d("US17sriCkRdgmw++jSvYd/1jHYgZKq1dj69O/8EC4tLMeCk748p55zEXrk+tsGv+AzGfrIjVMZk=", 1941712309), var4 + 1, var6, var5, 0)
         );
         var2.sendChatMessage(
            String.format(S.d("SdQ5TEioiOYYhJcDqAeSeI0AngodxHA7EgxnAKKiyF68P98WlseHEVsNt6TLvED60KrbPy+z4Ng=", -1903609206), var4 - 1, var6, var5 + 1)
         );
         var2.sendChatMessage(
            String.format(S.d("QSeQF9CJNi3kcDUJKfRNaMLDrH+mGGOwxfAJR/4qGcvgRaXUtRUtKyN7CTRgAumIInuN4bp9OrU=", -1582397551), var4 - 2, var6, var5, 0)
         );
         var2.sendChatMessage(
            String.format(S.d("H693KLBBF2SBlOQtCCkogENzinPOFr40J8gZVLAm5kzIDcW0cntUfQeNwRNZvcCAFNV0ELOM", 1941744398), var4 + 1, var6, var5 + 1)
         );
         var2.sendChatMessage(String.format(S.d("/CLqlTdLH7TIx9ugZhlzPvaSHBuNa0l8U/wL4qHWiir/kvXi1/On6L+f//57LaK+eCYevw==", -1620892625), var4 - 5, var6, var5));
      }

      if (var3 == 44) {
         Recovered_1l var7 = Snowy.instance.getBedESP();
         var7.enabledProp().set(true);
         var7.gapsProp().set(true);
         var7.bedOutlineProp().set(true);
         var7.bedFillProp().set(true);
         var7.obsidianProp().set(true);
         var7.panelProp().set(true);
         var7.allLayersProp().set(true);
      }

      if (var3 == 80) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir,
            S.d("XbOWmW9RovK5oiKpYgj/hafwtl+RiWZHiu3aQi2IigneW9o8Eh4=", -1665244946),
            var1.displayWidth,
            var1.displayHeight,
            var1.getFramebuffer()
         );
         var1.shutdown();
      }
   }

   private void visualsTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      var1.gameSettings.pauseOnLostFocus = false;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      if (var3 == 20) {
         var4 = this.clutchX = MathHelper.floor_double(var2.posX);
         var5 = this.clutchZ = MathHelper.floor_double(var2.posZ);
         var6 = this.nukerY = 60;
         var2.sendChatMessage(S.d("17cAviH8gEUhX7gvnB/RbTTJYFC1gg==", 2092908517));
         var2.sendChatMessage(S.d("mwLzCvjiaaoDT/JA0It9s1qs", -2088776502));
         var2.sendChatMessage(S.d("bX/EUQs70mGkwRkDmZ6N4vZxmlCUvTLqGAzistZYDD3d+o6KGmmm/u+qZbBUUA==", 443749234));
         var2.sendChatMessage(S.d("JqV0sYJRXFmKB7e7zcO6R98T0VYJRGMiA7M6HXhuIKs9VYWFTaQ=", -62536080));
         var2.sendChatMessage(S.d("TG8Z2y4BrD+Q0+qLv+EmIBMGTMlrpQ/SBcuiv2eRZkamGvV0lQTUbhbKooc=", -94890137));
         var2.sendChatMessage(
            String.format(
               S.d("e9w/rYIvb5Bx6sdWtJgpM2xLd9y2cgMciE9b6efmy0yYvUev3UCueNyvUCsgO2SF5PNdMpAp", 1400360144),
               var4 - 3,
               var6,
               var5 - 6,
               var4 + 12,
               var6 + 5,
               var5 + 6
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("cqIrXRvSLFko37aK6Wo0DG0wAKON+Ztsvhk8Ix1x1xdbnv8cWVsHLJUQSvT5G8bxv+EKpLGyDNKbUQ==", 1550354184),
               var4 - 3,
               var6 - 1,
               var5 - 6,
               var4 + 12,
               var6 - 1,
               var5 + 6
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("vB7Kq09yavR26DSxmmwdO49avaB0OU5XZjPI2eDcKVESZlqZ8PlWpUbUYtjo7zOi+Zsk7A52uLQBxg==", -1671639146),
               var4 + 6,
               var6,
               var5 + 1,
               var4 + 6,
               var6 + 2,
               var5 + 4
            )
         );
         var2.sendChatMessage(String.format(S.d("MGwP3CRo1L+myervEwqMQQqyOqmnfeKYcYKCdgkjSAvt8onfSPi+chPt0+EK9IIl0fU=", 418194121), var4, var6, var5));
      }

      if (var3 == 40) {
         for (Mod var8 : Mods.all()) {
            String var9 = var8.name;
            if (S.d("Mg/h8Xp9", 688240068).equals(var9)
               || S.d("YSh9myLrpG1HTA==", 759596436).equals(var9)
               || S.d("4n6p/HQA/pOGn4ACMg3ehg==", -423835900).equals(var9)
               || S.d("ukZhbQJJPqSZKuuKa7Iw3Apb", 1914832239).equals(var9)
               || S.d("CICX5w4CD4yelC++pK+yStQKOh8=", 472971663).equals(var9)
               || S.d("ySoHmU4RNT6MQO1sb4q9dQ==", 689725258).equals(var9)) {
               var8.enabledProp().set(true);
            }
         }

         var2.inventory.currentItem = 0;
         GameProfile[] var17 = new GameProfile[]{
            new GameProfile(UUID.randomUUID(), S.d("KTfrx3ab0K47I3t9dPYaK+Ny0PN9X7RZj8Jdfcmn8i4=", -503317286)),
            new GameProfile(UUID.randomUUID(), S.d("6EhOaXg9/HHdNO4N", 1648109305))
         };
         double[][] var19 = new double[][]{{var4 + 4.5, var5 + 0.5}, {var4 + 8.5, var5 + 2.5}};

         try {
            Field var21 = NetHandlerPlayClient.class.getDeclaredField(S.d("WYZHvjbXPbI7m0zhZ7OTwSaqHw3yb/j/JSc=", 1004222818));
            var21.setAccessible(true);
            Map var10 = (Map)var21.get(var1.getNetHandler());

            for (int var11 = 0; var11 < var17.length; var11++) {
               var10.put(var17[var11].getId(), new NetworkPlayerInfo(var17[var11]));
               EntityOtherPlayerMP var12 = new EntityOtherPlayerMP(var1.theWorld, var17[var11]);
               var12.setPositionAndRotation(var19[var11][0], var6, var19[var11][1], 90.0F, 0.0F);
               var12.rotationYawHead = 90.0F;
               ItemStack var13 = new ItemStack(Items.diamond_sword);
               var13.addEnchantment(Enchantment.sharpness, 1);
               ItemStack var14 = new ItemStack(Items.iron_chestplate);
               var14.addEnchantment(Enchantment.protection, 1);
               var12.setCurrentItemOrArmor(0, var13);
               var12.setCurrentItemOrArmor(3, var14);
               var12.setHealth(var11 == 0 ? 13.0F : 20.0F);
               if (var11 == 1) {
                  var12.setAbsorptionAmount(6.0F);
               }

               var1.theWorld.addEntityToWorld(-4000 - var11, var12);
               if (var11 == 0) {
                  Mods.onSend(new C02PacketUseEntity(var12, Action.ATTACK));
               }
            }
         } catch (Exception var16) {
            var16.printStackTrace();
         }

         Item[] var22 = new Item[]{
            Items.iron_ingot,
            Items.emerald,
            Items.gold_ingot,
            Items.diamond,
            Items.golden_apple,
            Items.fire_charge,
            Items.ender_pearl,
            Item.getItemFromBlock(Blocks.cobblestone)
         };

         for (int var23 = 0; var23 < var22.length; var23++) {
            double var24 = var23 < 4 ? 3.5 + var23 * 0.04 : 5.5;
            double var25 = var23 < 4 ? -1.5 + var23 * 0.04 : -2.0 - (var23 - 4) * 0.9;
            EntityItem var15 = new EntityItem(var1.theWorld, var4 + var24, var6 + 0.1, var5 + var25, new ItemStack(var22[var23], 2));
            var15.motionX = var15.motionY = var15.motionZ = 0.0;
            var1.theWorld.addEntityToWorld(-4100 - var23, var15);
         }

         Snowy.instance.getTrajectories().enabledProp().set(true);
      }

      if (var3 == 45) {
         setOpt(S.d("glDzSmu1", -1955237984), S.d("WTJz5lNyKdU=", -500238247), S.d("A8EIFQ==", 168439328));
         setOpt(S.d("y50URRPe", 1763314170), S.d("H5lkhIMR9xgsbwYt0KaNSu+CFPM=", 563529285), S.d("Wybaxo96zB7Zkg==", 1807523788));
         setOpt(S.d("Fz9cEpJSamWH/hGFwpQxMwRU", -28846907), S.d("EEbldUGJsBg0wWOJAbk5VAr5H7BhiNdfiVcouQ==", -1884145627), true);
         setOpt(S.d("LsgemfhExlpBIA==", -1204163758), S.d("fSQ+EbQUJXSgnR60xsY=", -1337820507), 45);
         setOpt(S.d("F3+4D1lO/lynX7xOXjLr6BcTjFQ=", -1201510073), S.d("2WjBJGSCgSxkkQ==", 1197756804), S.d("+42GBTKZ6fLFp+t5uj8=", -1733086529));
         setOpt(S.d("C9U38Ym6VVVWgpLa/sd0AQ==", -843288091), S.d("noaey1sGLHoD2/JfycmUNCNtWr0slTtRMtioUA==", 1173590292), true);
         setOpt(S.d("Kwo4SlFWlAF4MI+1uwwbWg==", -1905101423), S.d("5Q+gEFs3q6TImg4syEL1fIIwDBgyh1fhEjk=", 1432703767), true);
         setOpt(S.d("uo7iXVXpuJkBv6lDPGbp3g==", -1156205887), S.d("CXn4KDq39Sb2TFn/edVAMHu+", -1148379006), true);
         setOpt(S.d("Y0K5UKaab9/Usn+iZXTXcw==", -1648119069), S.d("W7IVlY3COPbDi/df", -716491921), true);
         setOpt(
            S.d("10WG6FEOdvqEnhIqeBnANT1h", 1976473474),
            S.d("h//F7XiL+AMYdce164KlCPigM0nXMQiGySXVxBJOHnc=", 499784671),
            S.d("0YGRl6ZEncK3WkhEr8Ff1NWW", -1031179088)
         );
      }

      if (var3 == 90) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("7NDzFyAFkbhJdMX38rLK+zfF9cZVBgYAfvkMcRcslkhA+A==", 226239636), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
         setOpt(S.d("1d7KbUkl", -1633830228), S.d("gYAInU4AvXM=", -1505348154), S.d("FZO1USvb0AE=", 1687143572));
         setOpt(S.d("6qw2rNS1", 1696463235), S.d("PygeAkSD6ANw/9Ro23JHakDjZ2A=", -1402169246), S.d("HJzrQm37oFA=", -228696396));
         setOpt(S.d("EqFM1Pub4IQvIJlC+1omBKhs", -1549179760), S.d("S/2DHHBtsHkDidStroUcQUBxr3Jobm24yv621A==", 1333506845), false);
         setOpt(S.d("+I0/+V3r", 1211261448), S.d("ZNIWJHRkb3I=", 213006810), false);
         setOpt(S.d("kuwpgcIDo3fkyw==", 1043662164), S.d("155gHTwmECxad8GA9zY=", 539931419), 0);
         setOpt(
            S.d("dQAsk9/qQ2XC/AaSaaeSQ8am", 926279722), S.d("E6mrailOQ9PbQvNAJJc0ROqK7cYC+wmQZXGGEvaZIYg=", -1182299340), S.d("9iOL0PNDcj53Tg==", 1053367488)
         );
         setOpt(S.d("ICkY1n/i4OT17UXNNnV+aukO", -1716278721), S.d("yY+4cN+invA0R9sRTgzqcUhz", -1905672549), S.d("+yJ5ctCWN+4qKFqdPYA=", -1498549543));
         setOpt(S.d("JzlqqvVVEntzWQNJtl6wTH9g", -2081939288), S.d("G21t8BFn0eY=", -962349621), S.d("wMuChHRhpxpUxqNIS/4=", 1059323617));
         setOpt(S.d("/sz7SGWvMMMkeWJ3Pgf9l+2tPcE=", 1519552917), S.d("3/znP7+eYIgO9A==", -629724713), S.d("q6p7geIHruSiFCR7", -1805819850));
         setOpt(S.d("8wLYwxqLdXvu4iaRDP9MsRnGi7s=", -2052764464), S.d("MDnBytisUP7V9pkzjQ6gUrMrKxv8jU2hdpttSEp8BzL3A8PQ", 286798516), 40);
         setOpt(S.d("omV/bPhQHj1U1wW2SGoo6Q==", -1496497322), S.d("sVqeJk/njPk=", -1703904995), false);

         for (Mod var20 : Mods.all()) {
            if (S.d("kQ2YLwzRP6zHdXoZwNq0Hw==", 1660486004).equals(var20.name)) {
               var20.enabledProp().set(false);
            }
         }

         var2.inventory.currentItem = 0;
      }

      if (var3 == 110) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("eTObRQQyH7yX/fmoLyJoIZDDH00SdFEnohhQAC9nKTaKXqOF", 1220720416), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
         setOpt(S.d("2SNYNyt2+Bf4TGCV+6IiMGNDc00=", 147974638), S.d("ozhBWm7Cl2Vwog==", -405079945), S.d("KPwk07QHzaatTjRR", 1072865332));
         setOpt(S.d("nbO4jZdv5Vhd9vAvJX6jnAFDBjk=", 353369518), S.d("7bhnWQBwvA8eMDKGMFVhdpyf4GAHgMaCaYG55JGLHKppiGHG", -637173782), 100);
         setOpt(S.d("wAuUjXH9SttjOw==", 1968464141), S.d("YzDpTWLbrWg=", -1398080973), S.d("P7ocA/0dqhJxO/Mv/q6o9A==", 1824257204));
         setOpt(S.d("LE1AF7wW", -1330202336), S.d("zbx5j8BtQH8=", -1916250584), S.d("5PWTiIEy", 421635065));
         setOpt(S.d("jzJKZnSW", -2124349218), S.d("IFrJJLC7odE2WgF9mxUT2hUMElE=", 1448362802), S.d("VpAZNF+kSN3Jbw==", -1560782709));
         setOpt(S.d("CQ4XVse0", 1993187666), S.d("Fg8VeQAsIZM=", -1297087167), true);
         var1.thePlayer.rotationYaw = -60.0F;
         var2.inventory.currentItem = 2;
      }

      if (var3 == 130) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("aBuno3obZzl+nBkwo7xEBdgpgjIUPdchAuYuAAlpMs/PkeRp", 2012884497), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
         var1.shutdown();
      }
   }

   private void shot(Minecraft var1, String var2) {
      ScreenShotHelper.saveScreenshot(var1.mcDataDir, var2, var1.displayWidth, var1.displayHeight, var1.getFramebuffer());
   }

   private void batch2Test(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      EntityPlayerSP var3 = var1.thePlayer;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.gameSettings.pauseOnLostFocus = false;
            var4 = this.clutchX = MathHelper.floor_double(var3.posX);
            var5 = this.clutchZ = MathHelper.floor_double(var3.posZ);
            var6 = this.nukerY = 60;
            var3.sendChatMessage(S.d("cFs5rZBkak25QL8qtNJ8ABCu+7uYVQ==", 1464327843));
            var3.sendChatMessage(S.d("+h3BhVWjs7MwEen2vd+vRYMw", 707947382));
            var3.sendChatMessage(S.d("TkZdMNIW+PlDaedMhshepn9NsDXJnnQA7bbPtvInfituUpnTzj0UEjrBqqI=", 798513328));
            var3.sendChatMessage(
               String.format(
                  S.d("4GOxK0sNTuWBC0qkmChPoFWjY1224jCUby8KwoRtji/8jUt9dxZMQkaHl5poVaPoTrEUZvF1", 743364802),
                  var4 - 3,
                  var6,
                  var5 - 3,
                  var4 + 6,
                  var6 + 30,
                  var5 + 3
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("ooqrbLYgoGsP3sqn2mAaPCdggPcTdlLJS9oQ9CMCQpLPZ080GBb1yDo/spFhFELOHqb1ybL+7lBoUw==", 909458428),
                  var4 - 3,
                  var6 - 1,
                  var5 - 3,
                  var4 + 6,
                  var6 - 1,
                  var5 + 3
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("hLM0ul8aTGI5pbkatjOb8uFa7PdkZ4n4B/3uDZu+vcY7cmpMfbAsGg7XLMrzTRN+NsrTsJJahFFOPuusUBK0OMlz", 758953321), var4 + 3, var6 + 1, var5
               )
            );
            var3.sendChatMessage(String.format(S.d("k+eEztK5HkGTG20dvCAxuUhU04RGt8h0ymHQUZe2F7vsQD8m/8bJNRWAledwOo40KEs=", -1268171698), var4, var6, var5));
         }

         if (this.ticks == 28) {
            var3.inventory.currentItem = 0;
            GameProfile var7 = new GameProfile(UUID.randomUUID(), S.d("4G75Lwv30coHcskXpYQ=", -1598331292));
            Field var8 = NetHandlerPlayClient.class.getDeclaredField(S.d("8lHVgTihZB/X0weuXeYr4yEZNnsNpSfaQzs=", -2043343881));
            var8.setAccessible(true);
            Map var9 = (Map)var8.get(var1.getNetHandler());
            var9.put(var7.getId(), new NetworkPlayerInfo(var7));
            EntityOtherPlayerMP var10 = new EntityOtherPlayerMP(var1.theWorld, var7);
            var10.setPositionAndRotation(var4 + 1.9, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.theWorld.addEntityToWorld(-4300, var10);
            var2.getGhostHand().enabledProp().set(true);
            var2.getAutoBlock().holdingLeftProp().set(false);
            var2.getAutoBlock().modeProp().set(S.d("DqPsFaUl1wgFTQRrMobQpVaM", 24941220));
            var2.getAutoBlock().forceAnimationProp().set(true);
         }

         if (this.ticks == 36) {
            var3.rotationYaw = var3.prevRotationYaw = -90.0F;
            var3.rotationPitch = var3.prevRotationPitch = 0.0F;
         }

         if (this.ticks == 40) {
            this.b2Log
               .append(S.d("9QYPGseV7YM5+S6k136mZR3dOeLCXk6n", -1015306396))
               .append(var1.objectMouseOver == null ? S.d("4jO+vk/zG/o=", -2042101903) : var1.objectMouseOver.typeOfHit)
               .append(
                  S.d(
                     "zlXHgzChg9Nx1JyAvzwT6ijnoLEurBFyonHs/e2vYDIyN+nvx/h1OU7UZEt/MYzAxPU8w4cnN54AgiJKeuw78PjwzcNKoSs9VacFMC4xmTwk7IlkQLsgBT2I2uw=",
                     -1479732294
                  )
               )
               .append('\n');
            if (var1.objectMouseOver != null && var1.objectMouseOver.getBlockPos() != null) {
               this.b2Log
                  .append(S.d("4+shweEXv13YS98Im/U+hQ==", 982049781))
                  .append(var1.objectMouseOver.getBlockPos())
                  .append(S.d("d06BjZdWAQxfPbXrIuHdqPEBkmE=", -7570316))
                  .append(new BlockPos(var4 + 3, var6 + 1, var5))
                  .append('\n');
            }

            this.b2Log.append(S.d("OaYPnKH3zj1Z7geyqBTMso28GQuZYZ/P3NExDE6pQ3KQ2w==", -601595068)).append(var3.isUsingItem()).append('\n');
            this.shot(var1, S.d("v4H/gX+M6Ql74zMTuLlqZ14U3NjEZRQrBeMaZRj4yqaWiKZW", -1574514841));
            var2.getGhostHand().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(true);
            var2.getAutoBlock().enabledProp().set(true);
         }

         if (this.ticks == 48) {
            this.b2Log.append(S.d("oQqXjoqI2cnFR2lX7t+zIkzFJqXsFXu/ekPNdAvF5Q6OGRtP7rL2l908uuY=", 1194471075)).append(var3.isUsingItem()).append('\n');
            this.shot(var1, S.d("5cWGZZV0pkqwg3iz3vYYm3NQSosy3tyZlIVOt0ntxnYN7Q==", 282885006));
         }

         if (this.ticks == 50) {
            var2.getAutoBlock().enabledProp().set(false);
            var2.getAutoBlock().damagedProp().set(false);
            setOpt(S.d("HJhztsND1K0EqRxa9MsabKPY", 1869188570), S.d("uvEg9AbKGDAlpjubbC/XQb0xl9wnw+KkCXE=", 1277238927), true);

            for (Mod var17 : Mods.all()) {
               if (S.d("iPYGAxxVSbcXAp/Zlkl7szYB", 1642676692).equals(var17.name)) {
                  var17.enabledProp().set(true);
               }
            }

            var3.setPositionAndUpdate(var4 + 0.5, var6 + 25, var5 + 0.5);
         }

         if (this.ticks == 58) {
            this.b2Log
               .append(S.d("TN7SabL2VfN77vNfF/ZGmhkNL5VuEGJ0sGJdiJka5tTvcY4urLy4nEpyi0w=", 1772914145))
               .append(var3.fallDistance)
               .append(S.d("szwSnYDG", -852920868))
               .append((int)var3.posY)
               .append('\n');
            this.shot(var1, S.d("1PqyYkUV67Zu/85HuelQNuK5nOj0mbFH5MDyhasB5YXAJg==", 627819497));
         }

         if (this.ticks == 75) {
            Conditions.message(S.d("OWqgNfdusFA=", -2011148749), S.d("IYl2rWTepTSCiWBjPP8++MWyTDAY21TCXEOJx41HrE5Kig085Lj8Zw==", -654178668));
            Profiles var13 = var2.getProfiles();
            var13.delete(S.d("FIewblj28595KQ==", -1313986852));
            var13.create(S.d("xAtH9oCefTViyw==", -1800491970));

            for (Mod var21 : Mods.all()) {
               if (S.d("/7qwN80kE25FnB1BtOM48uC8+z0=", 1001608141).equals(var21.name) || S.d("74H4IaMbs4OwC/OvAmFWyQ==", -1123511082).equals(var21.name)) {
                  var21.enabledProp().set(!var21.enabledProp().getBoolean());
               }
            }
         }

         if (this.ticks == 78) {
            Field var14 = ModuleHud.class.getDeclaredField(S.d("KffZfV4cnQCjRJRDfZE=", -166085665));
            var14.setAccessible(true);
            ((List)var14.get(var2.getModuleHud())).clear();
            this.b2Log.append(S.d("wQqbs1Q9PwgWj8T3", 963260583)).append(var2.getProfiles().load(S.d("hrYZbIHxh3FVAw==", -87094725))).append('\n');
         }

         if (this.ticks == 82) {
            Field var15 = ModuleHud.class.getDeclaredField(S.d("O95YZ94sLVCZLK6E+i4=", -1104993484));
            var15.setAccessible(true);

            for (Object var22 : (List)var15.get(var2.getModuleHud())) {
               Field var23 = var22.getClass().getDeclaredField(S.d("tcNrMyG5lmg=", 548208155));
               var23.setAccessible(true);
               this.b2Log.append(S.d("3G+nGS+0VDdTuvCL", 559728634)).append(var23.get(var22)).append('\n');
            }

            this.shot(var1, S.d("c15WGSJyLA/GqvuDRD6AozMMvytjWcfFCUVjkg1Z8Y510L5rYpY=", -2003065082));
         }

         if (this.ticks == 84) {
            ModernGui.showPage(S.d("8CmK18nbNKbSKBOd", -904900567), S.d("S45NCo25zDDDoZ15kFJ/kYLr+44=", -1810715647));
            var1.displayGuiScreen(new ModernGui());
            Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
         }

         if (this.ticks == 100) {
            this.shot(var1, S.d("y0qqW5VmnifZSO0vJnj4manB6m3D71/SqPWl0DtumSaeuBW3uquC2iBW", 2098060161));
            ModernGui.showPage(S.d("IIccUbshUHLJsLH+", -1251793338), S.d("xu5Oxo3JGShQc0MAr94wUzftSWM=", -525685765));
            var1.displayGuiScreen(new ModernGui());
         }

         if (this.ticks == 116) {
            this.shot(var1, S.d("z60AQpRqRYZfk44eOmtEcXBJ8eaeqgNKeLlVTd0dOL/spsqg0fZMFw1ZWf0=", -1284920195));
            ModernGui.showPage(S.d("yggR2kQtqhULjYJfS50=", 1558491885), S.d("IGUVvf55amVdxIVLdurlPA==", -1774126708));
            var1.displayGuiScreen(new ModernGui());
         }

         if (this.ticks == 132) {
            this.shot(var1, S.d("NdyIu56HXa9LawIcpMJlKbS2VCz8cawdD579AAkiAKyMs8mJ8EAf/TesWYA2Mw==", -1828255804));
            var1.displayGuiScreen(null);
            var2.getProfiles().delete(S.d("mPsfuoG2yG9v+A==", 2074653307));

            for (Mod var20 : Mods.all()) {
               if (S.d("VKiY8R9ZkbF1LV/PPb/mZklp", -1154634870).equals(var20.name)) {
                  var20.enabledProp().set(false);
               }
            }

            Files.write(
               new File(var1.mcDataDir, S.d("iw2cW3Hl733SNz88ITm5KUxZSf8=", 1961050369)).toPath(),
               this.b2Log.toString().getBytes(S.d("kH2d7fzWBoxm2g==", -1757404722))
            );
            var1.shutdown();
         }
      } catch (Exception var11) {
         var11.printStackTrace();
         var1.shutdown();
      }
   }

   private void guiClick(ModernGui var1, float var2, float var3) throws Exception {
      float var4 = (Float)field(var1, S.d("/9PMMBq7x7cRoS31Rn4=", 597300397));
      Method var5 = ModernGui.class.getDeclaredMethod(S.d("mx89gnxvMuRZUzVxsL6yphCHtZsSx5pE", -1092669773), int.class, int.class, int.class);
      var5.setAccessible(true);
      var5.invoke(var1, Math.round(var2 * var4), Math.round(var3 * var4), 0);
   }

   private int[] headOf(ModernGui var1, String var2) throws Exception {
      for (Entry var4 : ((Map)field(var1, S.d("0NZWYHWQAB7InQ==", -37489969))).entrySet()) {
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
            var2.append(S.d("tyoNJ3x7vmLXsEh4U7U94F4dnOUcYliHiaLi/tTzFWFLAeJQpXk=", -664779996))
               .append(var3)
               .append(S.d("QXLDqw==", 1649859979))
               .append(Licensing.status())
               .append(S.d("2Q8a4g==", -1978459257));
            var2.append(S.d("etlgCY6pRVZSBkZm5daQ2cTiHcj32/u9lQnkCqVx0AIqrsOdrqvuh+3IP4XpU5En1bKm90Sr", -926772033))
               .append(ClickGui.create() != null)
               .append('\n');
            Mod var4 = null;

            for (Mod var6 : Mods.all()) {
               if (S.d("udmlXt8w", 399417957).equals(var6.name)) {
                  var4 = var6;
               }
            }

            var4.enabledProp().set(true);
            var2.append(S.d("PaoJBNuDbERMWj5+bda/K9Qu7L2Ddv0rFrErb1lhxf42d07uFeEfsI5poTH771GvV6A7H6rIIP0E2VdrOSHAPLBl+S0=", 1695831963))
               .append(var4.on())
               .append('\n');
            Field var8 = Licensing.class.getDeclaredField(S.d("s0rDSEySz4ayTxxQdQftnA==", -717187108));
            var8.setAccessible(true);
            var8.set(null, Boolean.FALSE);
            var2.append(S.d("jxPqbQG+kVO2Oj/775Xo8GPEGBxAB6hbs/CL8K1vW9sPBi/BladrCXM77l+Ve+TdJFc=", -1687327710))
               .append(ClickGui.create() != null)
               .append(S.d("Itmu3OBiy2yJbpqRf89nRLb/1lM29klUlGAt0g==", -978346021));
            var2.append(S.d("1Nkw7oaKmqfXWPG4mwbstD0vzrLdpTNUY64xzNTJqQe6LGO7LJw4brq6hqx8qlhSG0hKafluygGDouNWMj0ePQsZvnNqbHwQwKdAgvAVOq0=", 545757682))
               .append(var4.on())
               .append(S.d("zuyV/fNwH5pRhkivQ0yvueJK3tsvg2BrVpHh/g==", 143490163));
            var8.set(null, var3);
            var4.enabledProp().set(false);
            Files.write(
               new File(var1.mcDataDir, S.d("lZXgy61tPWFYg8zQlwCPplsr9gwrRw==", 802375669)).toPath(),
               var2.toString().getBytes(S.d("ZDWrGQA6rz+fnA==", -1258017077))
            );
            var1.shutdown();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
         var1.shutdown();
      }
   }

   private void bedWarsGuiTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.gameSettings.pauseOnLostFocus = false;
            ModernGui.showPage(S.d("rbOHlJR4VbBxk4avOQ0=", 743889145), S.d("JeNkTpZ7f0uHSF95sANx+w==", -431107987));
            this.bwGui = new ModernGui();
            var1.displayGuiScreen(this.bwGui);
            Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
         }

         if (this.ticks == 25) {
            this.shot(var1, S.d("IXrfq9X0RaUjM3bmZ3SQFDqHDCa2u/gPmmbnkEixpiuNGd5el5U=", -1130018497));

            for (String var5 : new String[]{
               S.d("xBiGVVmw97pK0lF6J95pyLhMLhvKIQ==", -532283378),
               S.d("46tjXl3Wkr4yxzmqwFgbNaKTVsBVinYpoRYy1RMa", 1615363956),
               S.d("tKz2hchLCqWjUh9XHp/fiaCBlkYezRr5", 1346045950),
               S.d("aUAEHOwZvuynG+zUIOheBOJXCWY=", 1979862462),
               S.d("t+QoCdNaK+2dSXqk8tgBIw2juze35d2k1pMsdlI9x6c=", -1996275232),
               S.d("VyuxUCKqRAh0SVe4Phkk5hIgISsI7XUxYCvd5n9gEZk=", -413379648),
               S.d("LT568KBW/or4lneaUWL3C0OR5fexJ7zHMMg=", 1398012512)
            }) {
               int[] var6 = this.headOf(this.bwGui, var5);
               this.bwLog
                  .append(var5)
                  .append(S.d("XUhDKadWQJpIjOMT", 666624194))
                  .append(var6 == null ? S.d("zrnHP62bNq4PBM76sAo=", -1579808521) : var6[1] + S.d("B886BA==", -587518629) + var6[3])
                  .append('\n');
            }

            int[] var11 = this.headOf(this.bwGui, S.d("FEF6z1FXLNl5VY1kccP6orOAB+jDSw==", -1074674935));
            this.guiClick(this.bwGui, var11[0] + 70, var11[1] + var11[3] / 2.0F);
            int[] var13 = this.headOf(this.bwGui, S.d("HnT6YOXzpRJGFEnCWEjDAQBXidXXrz6ne5YwBgGM", 1820251735));
            this.guiClick(this.bwGui, var13[0] + 70, var13[1] + var13[3] / 2.0F);
         }

         if (this.ticks == 45) {
            this.shot(var1, S.d("W2QPr0s2QOUMgpQKL0x2x0YoGXJUOwoiYrIAFe5nKSbtVQ==", 54572759));
            int[] var12 = this.headOf(this.bwGui, S.d("867v5SvdaOvnB8PjNZCm9Hd37DsXqXwg/WWQTJI5", 3014313));
            this.bwLog
               .append(S.d("4r7ah+jJtxMe6P/8/BGBY43HRTvsfs+/fvWXrZEDnyeFZbpH9fO/s/X2CE0RF9Ql", -475200993))
               .append(var12 == null ? S.d("xLYnRry5pl13Bhjn", -817367895) : String.valueOf(var12[1]))
               .append('\n');
            Mod var14 = null;

            for (Mod var17 : Mods.all()) {
               if (S.d("G6G/sRzgPaBkkHJVU3W1l9pFLdChpw==", 1522135396).equals(var17.name)) {
                  var14 = var17;
               }
            }

            boolean var16 = var14.enabledProp().getBoolean();
            Map var18 = (Map)field(this.bwGui, S.d("No4fhw2Jc+w=", -795527435));
            int[] var19 = this.headOf(this.bwGui, S.d("u6w9wf3yRMqfL+fZvbd/XU2eBVs+zQ==", -193843157));

            for (Entry var8 : var18.entrySet()) {
               int[] var9 = (int[])var8.getValue();
               if (S.d("sILLWEtSpSiHDJvGMOI=", -399552604).equals(((Setting)var8.getKey()).label) && var9[1] >= var19[1] && var9[1] < var19[1] + var19[3]) {
                  this.guiClick(this.bwGui, var9[0] + var9[2] / 2.0F, var9[1] + var9[3] / 2.0F);
               }
            }

            Tab.Section var20 = null;

            for (Entry var22 : ((Map)field(this.bwGui, S.d("mqeYZyBfPpZt9w==", -725090376))).entrySet()) {
               if (S.d("FW86N9bN8yK5pZZ3zWaAJhNrTXOxFA==", -52051787).equals(((Tab.Section)var22.getKey()).title)) {
                  var20 = (Tab.Section)var22.getKey();
               }
            }

            this.bwLog
               .append(S.d("g7WRUNV3+v3zMYdP8vv4LA==", -958727923))
               .append(var16)
               .append(S.d("jT5ujV4bKjo=", -1189397798))
               .append(var14.enabledProp().getBoolean())
               .append(S.d("eM0JNE0R2ejrdQT8y3jOSsznphGAH3YzeVM=", 280272950))
               .append(var20.open)
               .append('\n');
            var14.enabledProp().set(var16);
         }

         if (this.ticks == 50) {
            Files.write(
               new File(var1.mcDataDir, S.d("Q/79GIEWrf3H831OsVewVYXu", 1799430161)).toPath(),
               this.bwLog.toString().getBytes(S.d("QuErYeq2yXOXSg==", 550359599))
            );
            var1.shutdown();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.shutdown();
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
      EntityPlayerSP var3 = var1.thePlayer;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;
      k var7 = Mods.get(k.class);
      Recovered_16 var8 = Mods.get(Recovered_16.class);

      try {
         if (this.ticks == 20) {
            var1.gameSettings.pauseOnLostFocus = false;
            var4 = this.clutchX = MathHelper.floor_double(var3.posX);
            var5 = this.clutchZ = MathHelper.floor_double(var3.posZ);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);
            var2.getAutoClicker().enabledProp().set(false);

            for (Mod var10 : Mods.all()) {
               if (S.d("f2VVCRrmf9N9qNMEfd8E/Q==", -862587478).equals(var10.name)
                  || S.d("NXZoQTkLfrUpwR9w8dM9LpTSOy15/q2d5Q4=", 593472479).equals(var10.name)
                  || S.d("rUsOJmefXIWlQ6BLPpB1fQub+LQ=", 353531302).equals(var10.name)) {
                  var10.enabledProp().set(false);
               }
            }

            var3.sendChatMessage(S.d("KLVehxJeomL30UwvDDOwmBbT1vgObw==", 1808023549));
            var3.sendChatMessage(S.d("BGoSIWF9F6vuSXvrSdPUv6yj", -552634979));
            String[] var24 = new String[]{
               S.d("ppejjKaT0nVWQA==", 273160932),
               S.d("7KXElmvAQHg=", 980576646),
               S.d("4pyMh4dhmxhZ9iy+Y/7KYMcySGZDSw==", 2066448020),
               S.d("coNIOkOWmOjFVZJc", -880348397),
               S.d("r9AovR124WA=", -1052230021),
               S.d("HZ46sRlouMXC2pFq", 548422275),
               S.d("eEw85+hIish6Hw==", 1113227705),
               S.d("hoWRGWcZMiU=", -1775363042),
               S.d("7KBBQYF6", -805616651)
            };

            for (String var13 : var24) {
               var3.sendChatMessage(S.d("5ut44jIx9Tu2S/55NAunhbD7", 884911533) + var13 + S.d("1hi7EbWB", -1647083508));
            }

            var3.sendChatMessage(
               String.format(
                  S.d("hn9jIGCOWcOLtfLADCobuoEumcu3AhSBhKsiGdqNz/NbWM4EpC4rBoN2nfOXZdeCbBt9FYcO", 1817317805),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 8,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("AExIMUobHeMiZP57NZECADLo0T8TCA7jV4AJg/tDuioJOMZq/pK32nUfN+uQ/c1ImDv4odhQFGd76g==", 1687115024),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.sendChatMessage(String.format(S.d("4aMLySH30ryZ5z8tm45BkzmAWEzQz+FZF8lH75nLHANRsP9rXjx8GJFEBN8CQIyXfhw=", 1495726616), var4, var6, var5));
         }

         if (this.ticks == 32) {
            Field var25 = ModuleHud.class.getDeclaredField(S.d("OGX98ECogDrk4nfFrd2+bwvHfIU=", 473333116));
            var25.setAccessible(true);
            Property var33 = (Property)var25.get(var2.getModuleHud());
            boolean var39 = var33.getBoolean();
            var33.set(true);
            this.ckLog
               .append(S.d("MwpfIetqp5Rkz66Q9zvyq0wAm090URuVrZhUEb9vUZ4i353txwhWGAaI", 1458868972))
               .append(
                  call(
                     var2.getModuleHud(),
                     ModuleHud.class,
                     S.d("Y/WsRTD+0uJNq+dCHDpInVgCm9MoVzbEA0y5Hg==", -1775703671),
                     new Class[]{String.class},
                     S.d("TYp2FXVTu2YGZp1Td/k/rfx2Nh6vgje0", -1207055134)
                  )
               )
               .append('\n');
            var33.set(var39);
            var2.getAutoClicker().enabledProp().set(true);
            var2.getAutoClicker().clickInInventoryProp().set(true);
            var2.getAutoClicker().randomizeProp().set(false);
            this.ckInv = new GuiInventory(var3);
            var1.displayGuiScreen(this.ckInv);
         }

         if (this.ticks >= 36 && this.ticks <= 46) {
            d var26 = var2.getAutoClicker();
            int var34 = Math.min(44, this.ticks);
            if (this.ticks > 36) {
               setField(var26, var26.getClass(), S.d("bnRTmyqJy791cjGm44wKbO5rfNHVNyPuv125sZCUMKaInDwnSPw=", 263031037), true);
               setField(var26, var26.getClass(), S.d("KshrgTqrPhMlqJWXchpZSkYr7sz+8hNtR1kQg1OytvaPcw==", -549324053), this.ckLast);
            }

            d.inventoryStep(this.ckInv, var3.inventoryContainer.getSlot(var34), true, true);
            this.ckLast = (Integer)getField(var26, var26.getClass(), S.d("KWy9ubqGQQSgHqlWAWi+1G3XPPNhDefjQDl0j2C2MQRTPw==", 2117148149));
            this.ckTaken.append(this.ckLast).append(' ');
            if (this.ticks == 46) {
               this.ckLog
                  .append(S.d("SwneYMexNiOjVOFf0lTXwYQZpYqyzLOth8Q=", 1090556275))
                  .append(var1.currentScreen == this.ckInv)
                  .append(S.d("o65/sEIAGYY+HNvyAu490Fmm+jG0BaYoBGOJEA==", 670212472))
                  .append(this.ckTaken)
                  .append('\n');
            }
         }

         if (this.ticks == 52) {
            StringBuilder var27 = new StringBuilder();
            byte var35 = 0;

            for (int var40 = 36; var40 <= 44; var40++) {
               boolean var46 = var3.inventoryContainer.getSlot(var40).getHasStack();
               var27.append((char)(var46 ? '#' : '.'));
            }

            for (int var41 = 9; var41 <= 35; var41++) {
               var35 += var3.inventoryContainer.getSlot(var41).getHasStack() ? 1 : 0;
            }

            this.ckLog
               .append(S.d("XzjnhzvCD/eNst8gayJEoTTsYtptz4bvUCbF/APiXOC5FbgjCjA=", -1749617539))
               .append(var27)
               .append(S.d("MkPALGhdiy/Jn7BfkuLNNzcTbbzw5kooOGOPLDLCHBm4v1SQNLmw9w31n+1lAHqR/z7aToAnN5rVMSTYyyQgz8Kjp+G/v6bsI62LF/n9z/+CQzqqPA4=", 187835345))
               .append(var35)
               .append(S.d("iVcU6wlzHDaJfVDBpOJFLgFX", 670247430))
               .append('\n');

            for (int var42 = 36; var42 <= 44; var42++) {
               ItemStack var47 = var3.inventoryContainer.getSlot(var42).getStack();
               if (var47 != null) {
                  this.ckLog
                     .append(S.d("BV4lEnJO7cjz2NCsg4o=", -1566935549))
                     .append(var42)
                     .append(S.d("ist5p1DUU56PdFx0RyOaYA==", 479397986))
                     .append(var47.getDisplayName())
                     .append('\n');
               }
            }

            var1.displayGuiScreen(null);
            var2.getAutoClicker().enabledProp().set(false);
            GameProfile var43 = new GameProfile(UUID.randomUUID(), S.d("DqOi1lMF+79C2A==", 1585585879));
            Field var48 = NetHandlerPlayClient.class.getDeclaredField(S.d("0mrvsBmfTk5k5MDgVf7ZJEZN7qSuU1fecw0=", 726246505));
            var48.setAccessible(true);
            Map var50 = (Map)var48.get(var1.getNetHandler());
            var50.put(var43.getId(), new NetworkPlayerInfo(var43));
            EntityOtherPlayerMP var14 = new EntityOtherPlayerMP(var1.theWorld, var43);
            var14.setPositionAndRotation(var4 + 3.0, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.theWorld.addEntityToWorld(-4500, var14);
            var7.enabledProp().set(true);
            setOpt(S.d("rixMbMe5A347+BvMBViXO2DmVpU=", 1917744466), S.d("IgRDQBcmJzA=", -933008984), S.d("dMQFZJNRlAC3Rw==", -2094136429));
            setOpt(S.d("jUzwv/utP2X1XLiq7DfrSFcLAEc=", 37877504), S.d("iisUsDd8TUwctdEoprlYLnDciYGgOit0oX8DRw==", -111943572), 400);
            setOpt(S.d("lgGdy7lZTljtffsLRv5CqwUk880=", -800873395), S.d("frpQlHpe578DOqRBHMsvCjL6RAEtiA==", -912569548), 100);
            setOpt(S.d("9i2qq/OS/mDugX0rOMm6PoA/gS0=", 1204685327), S.d("Bg0VkV8LvIhZIVHpPzbynv07jnNyA42jo3jZSPc8", 1868879009), 0);
            setOpt(S.d("qNEwDzJJCuF22wYIbRgh7kLv9kA=", 1697124905), S.d("JJAJaSv2BhsbW0Xu2u+70GIZFlL/nGcUUt2Xwg==", 1399885991), false);
            setOpt(S.d("N5eKzbX2y+iBMHCfbXeuwUdH/mY=", 808358199), S.d("F5YZ7FeBcYaCUnBferNLead0DbLQGHv1WpIv8POX", 1371242682), false);
         }

         if (this.ticks == 56) {
            Entity var28 = var1.theWorld.getEntityByID(-4500);
            call(var7, k.class, S.d("3cQOt315bCb9p7k5", -1637860854), new Class[]{Packet.class}, new C02PacketUseEntity(var28, Action.ATTACK));
            this.ckLog
               .append(
                  S.d(
                     "tsx/xtHQAvWRd0U9RCPsHdHgVPrqXABFlRpCXNZgCAkG5GmtWRxjuRlcLojIM0KGJIGDJXOKY+9v1rHjyIGUsNBDg/+5OptPCG+d9jv1wvNCdDztQGxgmHlnIYPzTClpz/a+D1yU1+Nj05iy3tCocCdbONUeLul3QvcoHi3t71pBV96SBA6zoA==",
                     -71144735
                  )
               );
         }

         if (this.ticks >= 57 && this.ticks <= 68) {
            Entity var29 = var1.theWorld.getEntityByID(-4500);
            var1.objectMouseOver = new MovingObjectPosition(var29);
            boolean var36 = (Boolean)call(var7, k.class, S.d("0BMZZuxnOxKdz9eyqF1JGaE76jF3/LpCCsk=", -844924607), new Class[]{Minecraft.class}, var1);
            this.ckLog
               .append(getField(var7, k.class, S.d("dkfvJlq+1xUBhT01snZGBQ==", 1300167026)))
               .append(var36 ? S.d("K0M4kw==", -2084733664) : S.d("FLocNA==", -108849028));
            if (this.ticks == 68) {
               this.ckLog.append(S.d("9SOoXB/rCdrkO/eLBZrZi/bRntz0wqnSSpu3vOwJNscghMo+Io0mBNxJd77TwnzvSABV8fecf2c=", 311356954));
            }
         }

         if (this.ticks == 70) {
            setOpt(S.d("Aekz8GgOlizfIDOq3tOhyRsaFa0=", -1547411163), S.d("VF1Fl+KRjqI=", 1571600027), S.d("R4XrOLdKIfWD0M4Ssnm+jpxK", 1661522053));
            Entity var30 = var1.theWorld.getEntityByID(-4500);
            var1.objectMouseOver = new MovingObjectPosition(var30);
            var3.onGround = false;
            var3.motionY = 0.3;
            var3.fallDistance = 0.0F;
            setField(var7, k.class, S.d("IUA94r1Gf+3Idegcyjc=", -642499298), false);
            boolean var37 = (Boolean)call(var7, k.class, S.d("7m8WwYd5Imsqi+o14dd68LI3MRKCIla8HpA=", -1169271097), new Class[]{Minecraft.class}, var1);
            var3.motionY = -0.2;
            var3.fallDistance = 0.6F;
            setField(var7, k.class, S.d("7VCAMRcP7qLn105Qink=", 894939538), false);
            boolean var44 = (Boolean)call(var7, k.class, S.d("pSLUjgZ56Cfiv68DgFxKyQ43EMo46asUbMk=", 845663379), new Class[]{Minecraft.class}, var1);
            this.ckLog
               .append(S.d("jV4y/CGTW9AC6RdbP9ovn0MyFJxVwuxi/Ylt9qLc3tyApWXUlda6hbX1/e5L+Q==", 1208752024))
               .append(var37)
               .append(S.d("y2OzHNhYlZRgk9QjzOb+PRGTzFj/9GK5lxQ4R49ZFUAjd/nTbLZSb+mbAKBsooBDe8kvCD7N", 1080025110))
               .append(var44)
               .append(S.d("rnMsmU3cKvD0MAv+ukFFZrc3s3OUpLgm4Zl0HQ==", 13474086));
            var7.enabledProp().set(false);
            setOpt(S.d("w4VJIPfCVV4trjejNQbw83rnNI8=", 10117148), S.d("RYeEXj4SZcI=", -616826487), S.d("GzuauXHaV00nRQ==", 1385644819));
            var1.theWorld.removeEntityFromWorld(-4500);
            var3.sendChatMessage(
               String.format(
                  S.d("QVZSgaD7NameitITTVd2oqXssKgBhg9LkdpkoYh7pBmdZK4nK6jwIlz/k1HOpGSnJ2BJj1iy", -1786788121),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 8,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("xeq86UUVDIIXw/vzKbGm5bmIlIzvbBuv2dueNHgST61EzcP2X52+MKDEqWiv7wzFtTWs0btTUZpAFVgPfiU=", 1648537859),
                  var4 - 6,
                  var6 - 30,
                  var5 - 6,
                  var4 + 8,
                  var6 - 30,
                  var5 + 6
               )
            );
            var3.sendChatMessage(String.format(S.d("vk8dyHD8iSHXWASOYrRdxgM+qFE4tsToamT++AVjaIiXzSeuzLLTl2d0dgqw8pzs", 1951840424), var4, var6 - 1, var5));
            var3.sendChatMessage(S.d("MfwX5zKj4OD5u5KELJJOcu3LlIWdmA==", 1595441838));
            var3.inventory.currentItem = 0;
            var8.enabledProp().set(true);
            setOpt(S.d("/tGZ5PQrV1DKC9BOFJnLReZq3bjtaUh1bFM=", 139629430), S.d("h/OgMaaoc2Pg1iiaAi7Y+4ZYIlbXNP6Mw9TcXot/HGmdJBZ8", 2037835124), true);
            setOpt(S.d("BBDUtYh2o9m/mRw5ilTP75c9MyjgtJOrxa4=", -194478166), S.d("ojRwLYGYZh+W8ST41HNZD4f8SMSb/Ocrus6XFA==", 731280063), true);
            setOpt(S.d("pNqsWj17vBeqQSQbgfkTEJTOpD6U5APnKk8=", 1683492202), S.d("e06QGYvGxRct3zHtgIOt7MLQXLh2lhgD", -708715788), true);
            setOpt(S.d("ng7M+G0l3Iy51Iqv6hxq3kARfB3dFjHT3YY=", 1605417411), S.d("N1J16AgTdoSBtUg7HfqjrAgzw8CE9rzWHiw=", 1950652221), false);
         }

         if (this.ticks == 74) {
            var3.setPositionAndUpdate(var4 + 1.2, var6, var5 + 0.5);
            var3.rotationYaw = var3.prevRotationYaw = 90.0F;
            var3.rotationPitch = var3.prevRotationPitch = 80.0F;
            var3.motionX = var3.motionZ = 0.0;
         }

         if (this.ticks == 80) {
            this.ckLog
               .append(S.d("M7oS/hvv2o1qqVLU3hzIc8gF2tiCRhfsA0OutW/sZ25nmVJuVvtSiYaPopLG6EHoLzkjl8tCMJCA6k4UXmlsBMn+wMhjerUw", -2109425033))
               .append(var1.gameSettings.keyBindSneak.isKeyDown())
               .append(S.d("ABX5zYie57G8t67l", 1536146099))
               .append(getField(var8, Recovered_16.class, S.d("eAN+rzD2WIUsNCs8ryA9U2Rl", -1987005845)))
               .append(S.d("fN9MG7asxHodEsRfwcQaHLkQoyw=", -995409239))
               .append(var3.onGround)
               .append('\n');
            Class<Recovered_16> var31 = Recovered_16.class;
            BlockPos var38 = new BlockPos(var4, var6 - 1, var5);
            int var45 = var1.gameSettings.keyBindBack.getKeyCode();
            int var49 = var1.gameSettings.keyBindForward.getKeyCode();
            double var51 = var3.posX;
            double var15 = var3.posZ;
            String[] var17 = new String[]{
               S.d("e1fR+DVJf6Vmq3qI0tYhrTU+7QpZ4kFTCkBFmNk2AQi56rWk3iGlL02wQ9mv3l3Cujso/rVkAQzHgw==", -1727215923),
               S.d("4d6AWQNVfUi+X8UVZmtXaISCt08djclHZZ1vExeDXg/nhowAjCuGhhCvpXQ+sSkzRnYud7DBRtzxGx4W6Dw=", 2011103012),
               S.d("qw78IB9oXOLp35cqd9aAaAQStv70Sx8MMMwrRhRGh2HH70TRj9So0aTZjo1aY+Swt601iBDQKbXwRQ==", -1638011547),
               S.d("lvOMEBEgUl88HbuWhvvgHPtWFPQeQvl6793JvHgtL1GrxRSz0IjmN3L/Wq4wNArgsyQak8LVPbzANOLRKYDJgA==", -1124423733),
               S.d("JAioW7/Lx1qxwxmLZFbm4xUQT9EP0wnIjbp7EBax6t3YBGyqs4g=", -837138755)
            };
            boolean[] var18 = new boolean[]{true, false, false, true, false};

            for (int var19 = 0; var19 < var17.length; var19++) {
               KeyBinding.setKeyBindState(var45, var19 != 3);
               KeyBinding.setKeyBindState(var49, var19 == 3 || var19 == 4);
               var3.rotationYaw = var19 == 2 ? 90.0F : 135.0F;
               var3.onGround = true;
               double var20 = var19 == 1 ? 0.95 : 0.5;
               var1.objectMouseOver = new MovingObjectPosition(new Vec3(var4 + 1.0, var6 - 0.5, var5 + var20), EnumFacing.EAST, var38);
               boolean var22 = (Boolean)call(null, var31, S.d("4xkxvpXTLVHmc6ZlOWfZ3yxiEyb76Q==", 25411279), new Class[]{Minecraft.class}, var1);
               this.ckLog
                  .append(S.d("+cBJzQ==", 1437825788))
                  .append(var17[var19])
                  .append(S.d("IZxxv/49ZoI7rgto5QA=", 923849376))
                  .append(var22)
                  .append(S.d("OTutCEOyDcMCc93Brj4=", 1869835938))
                  .append(var18[var19])
                  .append(S.d("H1B1gA==", -1881911195));
            }

            KeyBinding.setKeyBindState(var49, false);
            KeyBinding.setKeyBindState(var45, true);
            var3.rotationYaw = 135.0F;
            setField(var8, var31, S.d("+bmcOZd+m+3eI3WlkF84ohuY", -1882338161), true);
            setField(var8, var31, S.d("1ZzColv9jke2kUK2Z1JyQ7AnApeygnCErJYVglb+lpatZg==", 691125394), 0);
            var1.objectMouseOver = new MovingObjectPosition(new Vec3(var4 + 1.0, var6 - 0.5, var5 + 0.5), EnumFacing.EAST, var38);
            this.ckLog
               .append(S.d("BDBEt4uPz7cEaO1HYvKU7gBDcto56eZ12/Th4bKQ9XDllx0kN1A+uXnbEqrv91uCGdPzAdckFk+v88XzzN0GYVVv2uKLnGKHf5k=", -1775115010))
               .append(Mods.holdsUseClick())
               .append(S.d("dedRJcPAuKjapklr+QIUcrrVPiGbNGHB+D4=", -864838636));
            KeyBinding.setKeyBindState(var45, false);
            var8.enabledProp().set(false);
            setOpt(S.d("xQFpuPuxZO2lo63WAKW74dP+tjjkicuivzg=", -1087320752), S.d("uWEcxoXVvfibveaqYWyEC4KI9AddMIsPv5DplvE26lF5ZdND", -1464864791), false);
         }

         if (this.ticks == 84) {
            var3.sendChatMessage(S.d("R1Fl7t2XZhoN6eJ37gv6HyD6v2EzpQ==", 303731427));
            Files.write(
               new File(var1.mcDataDir, S.d("QepIKlB0KVsRw1WQJOrO/LO9l4RkjRDSZHE=", -60903908)).toPath(),
               this.ckLog.toString().getBytes(S.d("iW8ibdCCBaYhTA==", -309312696))
            );
            var1.shutdown();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.shutdown();
      }
   }

   private void viewClipTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      EntityPlayerSP var3 = var1.thePlayer;
      int var4 = this.clutchX;
      int var5 = this.clutchZ;
      int var6 = this.nukerY;

      try {
         if (this.ticks == 20) {
            var1.gameSettings.pauseOnLostFocus = false;
            var4 = this.clutchX = MathHelper.floor_double(var3.posX);
            var5 = this.clutchZ = MathHelper.floor_double(var3.posZ);
            var6 = this.nukerY = 60;
            var2.getAimAssist().enabledProp().set(false);
            var2.getAimbot().enabledProp().set(false);

            for (Mod var8 : Mods.all()) {
               if (S.d("pXKFS+aMO3m/lz7bZHgtkA==", -1346933119).equals(var8.name) || S.d("En5E8FulUMmlWxBhp2oo+PhN", -1304979821).equals(var8.name)) {
                  var8.enabledProp().set(false);
               }
            }

            var3.sendChatMessage(S.d("fucHo+UYjyNouWL14sOB5JkCTv/Jyg==", 547905186));
            var3.sendChatMessage(S.d("FbLN6vKePJ26foMGCbfYomUE", -739328866));
            var3.sendChatMessage(S.d("pKVvA0gNvKmzpwJvp9mumE9A52ISrtUzCsC6QOps0vpR0REdo7rd9KyIoR5QZQ==", -564932675));
            var3.sendChatMessage(
               String.format(
                  S.d("J+1e7sHzJ7GPvfeLUknISiEZwiLpdO0BizcWXFfQIQUkd6lQWz5zsBHWAksAwfQvfOZdz0Oa", 676084842),
                  var4 - 6,
                  var6,
                  var5 - 6,
                  var4 + 10,
                  var6 + 20,
                  var5 + 6
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("2uzRKAuLhiBUXdbVpdoOhCauvZa8GxDQU/yaTAaLUPQzpyYK7meSDzlFePdzR628KGTmllM5s8L+TQ==", 715596484),
                  var4 - 6,
                  var6 - 1,
                  var5 - 6,
                  var4 + 10,
                  var6 - 1,
                  var5 + 6
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("HMwIxLNPj6ClSHE2U8eHy9L5JXdVz0uGrqUosXxpb6d2olwqA6stn2TrFRl4LPFKJaHlP26UyQJzHw==", 1382518039),
                  var4 - 4,
                  var6,
                  var5 - 4,
                  var4 - 1,
                  var6 + 6,
                  var5 + 4
               )
            );
            var3.sendChatMessage(
               String.format(
                  S.d("yCeYZNt+ptttfUQpE3YgD0l5S/RMWIVVhT2YQF0aOWIP1dAay0rxSucTpEmqxjSHV2QoZ0UjlzoMEVkswqK0j9PC1m4=", 585484731),
                  var4 + 7,
                  var6,
                  var5 - 1,
                  var4 + 7,
                  var6 + 2,
                  var5 + 1
               )
            );
            var3.sendChatMessage(String.format(S.d("zoR/bgjtWo/dWL+ipYjBoCuR9vS/8aaJ71MM1h/TsVBFJKUKy/UJ2fin9gH99Nclrude3A==", -267050500), var4, var6, var5));
         }

         if (this.ticks == 30) {
            GameProfile var22 = new GameProfile(UUID.randomUUID(), S.d("GWkXXS1W", -1358538003));
            GameProfile var26 = new GameProfile(UUID.randomUUID(), S.d("DcQ5uLsIog0=", 1214029792));
            Field var9 = NetHandlerPlayClient.class.getDeclaredField(S.d("h209EBvjBQ/dBU5GTsGe62Fve6HDNmqRmUk=", 1221302728));
            var9.setAccessible(true);
            Map var10 = (Map)var9.get(var1.getNetHandler());
            var10.put(var26.getId(), new NetworkPlayerInfo(var26));
            EntityOtherPlayerMP var11 = new EntityOtherPlayerMP(var1.theWorld, var22);
            var11.setPositionAndRotation(var4 + 2.5, var6, var5 + 0.5, 90.0F, 0.0F);
            var1.theWorld.addEntityToWorld(-4400, var11);
            EntityOtherPlayerMP var12 = new EntityOtherPlayerMP(var1.theWorld, var26);
            var12.setPositionAndRotation(var4 + 3.5, var6, var5 + 1.5, 90.0F, 0.0F);
            var1.theWorld.addEntityToWorld(-4401, var12);
         }

         if (this.ticks == 34) {
            var3.rotationYaw = var3.prevRotationYaw = -90.0F;
            var3.rotationPitch = var3.prevRotationPitch = 10.0F;
            EntityPlayer var23 = (EntityPlayer)var1.theWorld.getEntityByID(-4400);
            EntityPlayer var27 = (EntityPlayer)var1.theWorld.getEntityByID(-4401);
            this.vcLog
               .append(S.d("XhiutP+O07Vr9bRt+OJfYDwQoi0=", 1036314490))
               .append(Bots.isBot(var1, var23))
               .append(S.d("uF7fGU5spkDxRCcR", -1200770455))
               .append(Bots.isBot(var1, var27))
               .append(S.d("Xo2GRmavWyf8mnPG", 436806027))
               .append(Bots.isBot(var1, var3))
               .append('\n');
            Method var30 = Recovered_0.class
               .getDeclaredMethod(S.d("1KP/Izar5+4IyOl1sZqo7fU+bcVpFLGe", -800915434), Minecraft.class, EntityPlayerSP.class, double.class);
            var30.setAccessible(true);
            Object var31 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("T+ZUuavyWRmqfWhBMzSlJPKj2KUhi9SgGm4DT2mr6/z1kE1t", 324014937))
               .append(var31 == null ? S.d("IDbCSQNec/A=", 445015099) : ((EntityPlayer)var31).getName())
               .append(S.d("yCfea5mNWdwG96cFAfknDpJMML7qLFwr", 285623895))
               .append('\n');
            var1.theWorld.removeEntityFromWorld(-4401);
            Object var32 = var30.invoke(var2.getAimAssist(), var1, var3, 6.0);
            this.vcLog
               .append(S.d("zxHQMs9l9XldIb8NoPtNR+1MMiiKpg==", 264422060))
               .append(var32 == null ? S.d("tpaI8+Tngzs=", 807472180) : ((EntityPlayer)var32).getName())
               .append(S.d("+btfk9/aCtehsQ7hD7jhFOwn/ozFxuLO", 1246722350))
               .append('\n');
            var1.theWorld.removeEntityFromWorld(-4400);
            var3.inventory.currentItem = 0;
            Recovered_24 var33 = var2.getTrajectories();
            var33.enabledProp().set(true);
            Method var13 = var33.getClass().getDeclaredMethod(S.d("B2/n7IrqW/rZ5la0nAGXQQ==", -1168133964), Minecraft.class, float.class);
            var13.setAccessible(true);
            Object var14 = var13.invoke(var33, var1, 1.0F);
            var3.rotationYaw = var3.prevRotationYaw = -80.0F;
            Object var15 = var13.invoke(var33, var1, 1.0F);
            Field var16 = var15 == null ? null : var15.getClass().getDeclaredField(S.d("yIJKEON5AgO3oWSs", -1871385699));
            String var17 = S.d("zG2RdTVfqd0=", -1258861327);
            if (var16 != null) {
               var16.setAccessible(true);
               List var18 = (List)var16.get(var15);
               Vec3 var19 = (Vec3)var18.get(0);
               Vec3 var20 = (Vec3)var18.get(1);
               var17 = String.format(S.d("Cy1ZTPBAp6Y=", -164670679), Math.toDegrees(Math.atan2(-(var20.xCoord - var19.xCoord), var20.zCoord - var19.zCoord)));
            }

            this.vcLog
               .append(S.d("WDjyrRf9pUMKGXE73f4Czz7BYixxYz3oSs/hZYOaLcr/tg==", -1297531899))
               .append(var14 != null)
               .append(S.d("hTzSGanbpZ7kfDgoQ1Gr7krO/Rq62x5PZrM=", 1817851516))
               .append(var14 != var15)
               .append(S.d("GJ7B4hYd7iS1p0CZanX9cMAw", -1941752029))
               .append(var17)
               .append(S.d("KOp+iEYQ/LfJDxzX9DP/d6JqOBGf5zbjpAk=", -1606280761))
               .append('\n');
            var3.rotationYaw = var3.prevRotationYaw = -90.0F;
            var3.inventory.currentItem = 8;
            var1.gameSettings.thirdPersonView = 1;
         }

         if (this.ticks == 44) {
            this.shot(var1, S.d("CzZz531FFf1CP/5odZO55ftOQTwgbcfCkXMVI3ZD5Vk=", 1063268263));

            for (Mod var28 : Mods.all()) {
               if (S.d("ImsKfSVVD8kESnHiP/UMzBeI", 1882349838).equals(var28.name)) {
                  var28.enabledProp().set(true);
               }
            }
         }

         if (this.ticks == 70) {
            this.shot(var1, S.d("LRN+hAEzT8+OwtdqrsafWNsi8taamQ/G0L7AqKzv", 276965295));

            for (Mod var29 : Mods.all()) {
               if (S.d("X8LOMKSct1/Ad2WGfJ6lCELg", 1833557031).equals(var29.name)) {
                  var29.enabledProp().set(false);
               }
            }
         }

         if (this.ticks == 90) {
            this.shot(var1, S.d("sUH4aVd9v5Xtu299QycDzNzCcm1dFMg2DTQYm4y81776kA==", 821960241));
            var1.gameSettings.thirdPersonView = 0;
            var3.sendChatMessage(S.d("vfAsgabjlxdPx+Nc78w2SXcTgxy7gQ==", 483152705));
            Files.write(
               new File(var1.mcDataDir, S.d("UJlEO5x0G2N2ptSHN2ehW0lpHgipDTGu", 204779953)).toPath(),
               this.vcLog.toString().getBytes(S.d("VE2pOGPJCXEy2A==", 1537113088))
            );
            var1.shutdown();
         }
      } catch (Exception var21) {
         var21.printStackTrace();
         var1.shutdown();
      }
   }

   private static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private void mouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new ScaledResolution(var1).getScaleFactor() * (Float)field(this.modeGui, S.d("qaqdi5T6K2oKomwkf5w=", -490474243));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.displayHeight - 1 - Math.round(var3 * var4));
   }

   private void modeTipTest(Minecraft var1) {
      try {
         if (this.ticks == 5) {
            var1.gameSettings.pauseOnLostFocus = false;
            ModernGui.showPage(S.d("BrDD2aMLZQIzdZmF", -971222435), S.d("PUD2qzsXc014mVkKjZq7ewo4Ajs=", 876815264));
            this.modeGui = new ModernGui();
            var1.displayGuiScreen(this.modeGui);
            Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
         }

         if (this.ticks == 20) {
            Map var2 = (Map)field(this.modeGui, S.d("YE7bdE7uNds=", -1530350089));

            for (Entry var4 : var2.entrySet()) {
               if (var4.getKey() instanceof Setting.Mode && S.d("RK/+Td8iuhY=", -1733820441).equals(((Setting)var4.getKey()).label)) {
                  int[] var5 = (int[])var4.getValue();
                  this.mouseAt(var1, var5[0] + 12, var5[1] + var5[3] / 2.0F);
                  this.modeLog.append(S.d("DBaJWgE5UOJI7mhoxux/LPs9APSniUKHcZk=", -643452039)).append(((Setting)var4.getKey()).tooltip()).append('\n');
               }
            }
         }

         if (this.ticks == 40) {
            ScreenShotHelper.saveScreenshot(
               var1.mcDataDir,
               S.d("MosFq8c0mOPdCHgdxIB8MU96x3IjmR8EUgSxLy8L3ebVfrU4jHs=", 876788399),
               var1.displayWidth,
               var1.displayHeight,
               var1.getFramebuffer()
            );
            ModernGui.menuToOpen = S.d("jfmaP/X3u1A=", 995416884);
         }

         if (this.ticks == 48) {
            float[] var7 = (float[])field(this.modeGui, S.d("ufz5WzfZ7Er9kP2vP3F0Vw==", -784734892));
            float[] var8 = (float[])field(this.modeGui, S.d("v9QrLurNp8AAg0JejTiUFgdru7blAg==", 1554563375));
            if (var7 != null && var8 != null) {
               this.mouseAt(var1, var7[0] + var7[2] / 2.0F, var8[0] + 27.0F - var8[2]);
            } else {
               this.modeLog.append(S.d("YYXfAYsh7rPpv7LVJzFisYq9dv9F/LYKRPSYSw==", 2119182454));
            }
         }

         if (this.ticks == 66) {
            ScreenShotHelper.saveScreenshot(
               var1.mcDataDir,
               S.d("AjNfD+hYJX+BkeCb2X2f0KNDHwCkUgVzY1gUQswoceYw85wrUE4=", 169807922),
               var1.displayWidth,
               var1.displayHeight,
               var1.getFramebuffer()
            );
            this.modeLog.append(S.d("/XX2e+71dQbERA3Qe3yaDwUdnF1dpQ==", 2096881269)).append(Setting.hoverHint).append('\n');
         }

         if (this.ticks == 68) {
            var1.displayGuiScreen(null);
            Files.write(
               new File(var1.mcDataDir, S.d("jk1gCVgj5r61WLVWviqL3ZDiPBPKFQ==", 2086455443)).toPath(),
               this.modeLog.toString().getBytes(S.d("MNskeNN3Y8DFAg==", 1683640017))
            );
            var1.shutdown();
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         var1.shutdown();
      }
   }

   private void velocityHoldTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;

      try {
         var1.gameSettings.pauseOnLostFocus = false;
         Object var3 = Snowy.instance.getClass().getMethod(S.d("0KOo4ND0bNW5nXoosQZILQ2c1leVZw==", -870046506)).invoke(Snowy.instance);
         Field var4 = var3.getClass().getDeclaredField(S.d("KiDVLBwWw2uittO04qXWqg==", 249606093));
         var4.setAccessible(true);
         Field var5 = var3.getClass().getDeclaredField(S.d("UB5hEqBK3lnAAa+ootyyhw==", 1384743264));
         var5.setAccessible(true);
         if (this.ticks == 10) {
            for (String var9 : new String[]{
               S.d("5/PbL5cSkYoszf+RjB3mZ0gvNNPfNQ==", -922593784),
               S.d("0UT+BB70T3ELTYcNIOLkQTftmuQS/f05UaqNpHUpjeI=", 1358911939),
               S.d("GeBHk36J+0U1BenoRnq0+qMUJDryTcAtJHFuLC6R13nnoA==", 1720854000),
               S.d("PwKPR43EdAulk7Q/VlC3KDJDSUXdI0t0BkJls+LuRTEyuOHY", -162380428),
               S.d("dHdx5aolnjnOuuZOSL49WcVH9zi8mpp2ufbQRuHTfVCmv4yUw+DpGg==", -1864072913)
            }) {
               ((Property)var3.getClass().getMethod(var9).invoke(var3)).set(S.d("Q1mI/hfkSdvoZB3i7W1IWChe1BDWxw==", -1410423060).equals(var9));
            }

            ((Property)var3.getClass().getMethod(S.d("t/5q9ufSZd1qDQpJv4/IXw==", 354163340)).invoke(var3)).set(S.d("Ck3U9lv383kTuw==", 2000210814));
         }

         if (this.ticks == 20) {
            this.velHold = InboundPackets.holdAllButConnection(S.d("DsxXWG5H9kw=", 745497808));
            S12PacketEntityVelocity var11 = new S12PacketEntityVelocity(var2.getEntityId(), 0.3, 0.4, 0.0);
            boolean var13 = InboundPackets.intercept(var11);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "fwZ6pmoPC4evL6KBGSh+ElFpEoVw/s1WhjUfPpaadnWU8ae29dpUXz2I8WyzaxGmnv4lomEeg7k4dF7fybc5taIkniGnrtir5pa1576s9tGmsncLYZvqGh4972JKvn8H7GAKAN6zR/RTcdBaAwm0N8UkvokUvnFqEbaJaWs8MkhJts937ksm7Q==",
                        -692299927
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
                        "jfbi6LNqn4nmnwBPIAXQD1H4HbMk8rPFgiXWDPbUdERUcW0vvVWUZDaQ5/WpHekJqz6LfIDuuudRcPUoK9xs1YF4/Npj0TFLxI+rLDaTyFmY+B+Ew8z8q+OBv7ibnMbiG4fADOr0CyNIPz7gxGzPx4wG6B7jNS84vxiZE87lFcW9/lUBrC2UzcqJoEIr2X7+2wHZsVYQ",
                        466896301
                     ),
                     var2.motionY,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
            var5.set(var3, false);
            S12PacketEntityVelocity var12 = new S12PacketEntityVelocity(var2.getEntityId(), 0.3, 0.4, 0.0);
            boolean var14 = InboundPackets.intercept(var12);
            this.velLog
               .append(
                  String.format(
                     S.d(
                        "zCNoDcHnk6RdF2uVazg5SiS5sEabkkHSDqS7sreWPRO2h/FryEWVlK/RmsLYQtWOcGNVsxR9SsJNVm8nppJAYN3AavTqB3+p+oZfGHnT6XyO/8cIerDS4MaynuiFYwzIXAV6p/B9Hk02rTEjHJdQhL7oEA8glg==",
                        1317296373
                     ),
                     var14,
                     ((Set)var4.get(var3)).size(),
                     var5.get(var3)
                  )
               );
         }

         if (this.ticks == 40) {
            Files.write(
               new File(var1.mcDataDir, S.d("F6JJm27shO+N1t8IEuHTTznC2EdViw==", 1017471942)).toPath(),
               this.velLog.toString().getBytes(S.d("Xwi4AF4n3qTphg==", -2004480370))
            );
            var1.shutdown();
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         var1.shutdown();
      }
   }

   private void againstWallTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;

      try {
         var1.gameSettings.pauseOnLostFocus = false;
         int var3 = this.clutchX;
         int var4 = this.nukerY;
         int var5 = this.clutchZ;
         if (this.ticks == 20) {
            this.clutchX = var3 = MathHelper.floor_double(var2.posX);
            this.nukerY = var4 = MathHelper.floor_double(var2.posY);
            this.clutchZ = var5 = MathHelper.floor_double(var2.posZ);
            var2.sendChatMessage(S.d("hwAH7V/IlsWM8EvQPV/BsjuqJvk+aw==", 873946940));
            var2.sendChatMessage(
               String.format(
                  S.d("SwwHes6c9d2Us2QWDRUQEqSjBWfelnMZZooDPuMzYP0DJ9vvCkIEbN77TWZi90e/tuRS6r0r", 882220875),
                  var3 - 3,
                  var4,
                  var5 - 3,
                  var3 + 3,
                  var4 + 3,
                  var5 + 6
               )
            );
            var2.sendChatMessage(
               String.format(
                  S.d("lRiso9/VX8+glbIJtMzS+S6amdxp131+LyfdqtTjYkMhdwK7DnTwoOz8Ta+3DufMCLavKSqNUWue1g==", -998336917),
                  var3 - 1,
                  var4,
                  var5 - 1,
                  var3 + 1,
                  var4 + 2,
                  var5 - 1
               )
            );
            var2.sendChatMessage(String.format(S.d("KPgqgba5mGbLD0y33nXCc9/Oy0RZrkZNf0xPbKHl/UNMCKcA2A40a1F+7fHg3w==", 2135329338), var3, var4, var5));
         }

         if (this.ticks == 30) {
            Field var6 = NetHandlerPlayClient.class.getDeclaredField(S.d("mYX5RLxMEVfp2tC81QyD7NZ27tXMikqAz6E=", -520596280));
            var6.setAccessible(true);
            Map var7 = (Map)var6.get(var1.getNetHandler());
            GameProfile var8 = new GameProfile(UUID.randomUUID(), S.d("MfnoMy43pyIIEg==", -1686194078));
            var7.put(var8.getId(), new NetworkPlayerInfo(var8));
            this.wallEnemy = new EntityOtherPlayerMP(var1.theWorld, var8);
            this.wallEnemy.setHealth(20.0F);
            var1.theWorld.addEntityToWorld(-5300, this.wallEnemy);
         }

         c var15 = Snowy.instance.getAutoBlock();
         Method var16 = var15.getClass().getDeclaredMethod(S.d("7OK4M7tbuTRugjgbnfPXBPf6vfnEiw==", 996114421), Minecraft.class, EntityPlayerSP.class);
         var16.setAccessible(true);
         double[][] var17 = new double[][]{{40.0, 2.5, 1.0, 1.0}, {50.0, 3.5, 1.0, 0.0}, {60.0, -2.5, 1.0, 0.0}, {70.0, 2.5, 0.0, 0.0}};

         for (double[] var12 : var17) {
            if (this.ticks == (int)var12[0]) {
               if (var12[2] == 0.0) {
                  var2.sendChatMessage(
                     String.format(
                        S.d("W+n4nyUm7Jf07nejen9pMeV3DZ8692LychN51i0hNVOVQHLGmwArO+/asrkWBgnVyYMQk57w", -209144212),
                        var3 - 1,
                        var4,
                        var5 - 1,
                        var3 + 1,
                        var4 + 2,
                        var5 - 1
                     )
                  );
               }

               var2.rotationYaw = 0.0F;
               this.wallEnemy.setPositionAndRotation(var2.posX, var2.posY, var2.posZ + var12[1], 180.0F, 0.0F);
            }

            if (this.ticks == (int)var12[0] + 5) {
               boolean var13 = (Boolean)var16.invoke(var15, var1, var2);
               this.wallLog
                  .append(
                     String.format(
                        S.d(
                           "KNy/Z8NqyZialrJZ2XJTG/bmdZg1Ugb+C87ryIgJrB72TfpndTukEfu9RUk47lQXJVp4+VkW+LoPRWNonsFms1ddyYOZwCcbgOHqNe6plvm9yrXQV3txhgr5BuE2xG7vsU6qydrU5vQ98tm83d5H5Q==",
                           -91842680
                        ),
                        var12[1],
                        var12[2] == 1.0 ? S.d("iR6PoO1F0yG8r7/d", -1984301506) : S.d("wFrV9yMPym8=", 2105226781),
                        var13,
                        var12[3] == 1.0,
                        var13 == (var12[3] == 1.0) ? S.d("V6WCNw==", -452991461) : S.d("CUU6BaPi3EsEWA==", 1226622624)
                     )
                  );
            }
         }

         if (this.ticks == 80) {
            Files.write(
               new File(var1.mcDataDir, S.d("X24448bU4974z3leC/2/kA==", 1448180220)).toPath(),
               this.wallLog.toString().getBytes(S.d("5hklUBJrURTTqw==", 993910529))
            );
            var1.shutdown();
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         var1.shutdown();
      }
   }

   private void antiPearlTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;

      try {
         var1.gameSettings.pauseOnLostFocus = false;
         Recovered_4 var3 = (Recovered_4)field(Snowy.instance, S.d("o+tQ+2O0+WPIEIxsyphIHvfbvsmpSjXlYuJN/I7g", -30784186));
         Recovered_6 var4 = (Recovered_6)field(Snowy.instance, S.d("W0+pmzXb6b0uss2WVNfS7DSIffj0SkMozk3z6hXO9IU=", -428263005));
         Scoreboard var5 = var1.theWorld.getScoreboard();
         if (this.ticks == 5) {
            this.apWasOn = var3.enabled();
            var3.setEnabled(true);
            var2.sendChatMessage(S.d("rsEV4rXXlyJdpyHx17LoRQt7", 913622531));
            var2.sendChatMessage(S.d("/j8gl24hNRItqm2Ah6y+hUh+luKwbDzgbf1fHb403+kc41RTCb/SXR1j9+EkbA==", -2092521142));
            var2.sendChatMessage(S.d("xWIfoCq470Mr0SAzBcBN9L5lrjye2QvWLX/9AzGIgXEgwv/UH/M3XiM2pM5Mh07grGGKZ75HjqKycV83SI0=", -505423800));
            ScoreObjective var6 = var5.getObjective(S.d("1/zCzv3x8rYdksfc4jA=", -160026791));
            if (var6 == null) {
               var6 = var5.addScoreObjective(S.d("ALL86GUSajMAX9DzADM=", 1922613112), IScoreObjectiveCriteria.DUMMY);
            }

            var6.setDisplayName(S.d("hFb/G2yUgd5DS+Nab9bp4A==", 289841809));
            var5.setObjectiveInDisplaySlot(1, var6);
            var5.getValueFromObjective(S.d("/1q2F9J/z9gKVj5ukRxef+u7EJCaRnlJ", 1359060081), var6).setScorePoints(2);
            var5.getValueFromObjective(S.d("wNMWov1EPJlSJsWuNAMKfZSb", 1783604417), var6).setScorePoints(1);
         }

         if (this.ticks == 30) {
            var2.rotationYaw = 0.0F;
            var2.rotationPitch = -20.0F;
            this.apLog
               .append(
                  String.format(
                     S.d("apjOSdwCRGdy+M+PB62YY7xcd/rpS44s9KQSe2zbQQqcEi3NrqRuwj4aPiXHIpIDkL9Zlk19h+4gbBkIwI4=", -99495177),
                     var2.posX,
                     var2.posY,
                     var2.posZ,
                     var4.inBedWarsGame()
                  )
               );
         }

         if (this.ticks == 40) {
            this.apLog
               .append(
                  S.d(
                     "muPvdjWMtuPw+dVHdcf1zBB+hYNOEWRKLMyetk8uasRase/jzv/ANIdMxk5b92goZfKkC2QtMD8LBa6fP+c7yO9wuojlvktd93cZ3hPgQHrJFEn+QqiHwukOqXa+SXd+BU5SNeGWGBZostLIJHnDaxQ1ZT6XoNq7Nng=",
                     -1853091842
                  )
               );
            var2.sendChatMessage(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "33+nSubsiVW9gsUYqWME+aWIZnGqOs1Gayr9E0v50gUZI45uzTKfOI6adZUdc/MOAo1AhFNIID8a0+gIs3nGAg72z90ZFh+3tO9BR4018CdGFeDewhtt7VQNpFeXATEk6QlNe/k1NHAsEWnHr4qngELhS/1gffK2yZUCXxNm",
                     228695507
                  ),
                  var2.posX + 30.0,
                  var2.posY + 14.0,
                  var2.posZ - 20.0
               )
            );
         }

         if (this.ticks == 110) {
            float var24 = (float)Math.toRadians(var2.rotationYaw);
            float var7 = (float)Math.toRadians(var2.rotationPitch);
            double var8 = var2.posX - Math.cos(var24) * 0.16;
            double var10 = var2.posY + var2.getEyeHeight() - 0.1;
            double var12 = var2.posZ - Math.sin(var24) * 0.16;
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
                     "UKMboHQbUBYOKIVas7KfBPtWVJ3b4qtgXHqF4oqQoLGK0pg969b+5zRHFJDocZaHT/c+DAURVvvNKKda0mj2SJdxkwVjnFmzwAwFgXSKbik88aOGIiCiRNKHtP9ZboigcNbUozhcG637ODIf6xkXlw==",
                     -1279190952
                  )
               );
            var2.sendChatMessage(
               String.format(
                  Locale.ROOT,
                  S.d(
                     "2R47yuqZkZpX0Qg4vHE52RMkb2OYoXOD+c1s/ea+IeoiWaroUhuQguxB0/AlkEy2dnfo/3H/BxcQcbPAbnEFoOonvrs7uD/+MMQ6+CKQ5wqnhX/96+hw6lt3W1KOI4qQT3nVk5VlNRN1G3U7nwLEZ1q/jIuBh8OlEX8kSaKCqHoLSg==",
                     1591685247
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
            b var25 = var4.getPearlTracker();
            String var27 = S.d("tajYynJs1VReX5vRSt0=", 1264069938)
               + var25.getPearlsSeen()
               + S.d("fpDqo3OBySiGbPdWBnxVDw==", 490083929)
               + var25.getTargetId()
               + (
                  var25.getTargetId() == -1
                     ? S.d("AMmQwhJrAIod7OYIhipRww==", -517620325) + var25.getLastReject()
                     : S.d("lUAtxxLMSPm+d8N95UGEKntq", -1285991763) + var25.getTargetThrower() + S.d("k94kDUKfJCLOGzvY", 228029798) + var4.getGate()
               );
            String var28 = var27.replaceAll(S.d("XTXGNGM7QX43WXa8rEjQrA==", -906565092), S.d("VyU=", -1519786805));
            if (!var28.equals(this.apLast)) {
               this.apLast = var28;
               this.apLog.append(S.d("QQw=", 1877296428)).append(this.ticks).append(S.d("qbTyJg==", -1737303340)).append(var27).append('\n');
            }
         }

         if (this.ticks == 190) {
            Files.write(
               new File(var1.mcDataDir, S.d("5+AaDRIpF/a6/SYFln8qmLgV+hRoNavdGFo=", -710535943)).toPath(),
               this.apLog.toString().getBytes(S.d("/NFKGQSDUcElHQ==", 1715772144))
            );
            var3.setEnabled(this.apWasOn);
            ScoreObjective var26 = var5.getObjective(S.d("iiqX6pEU9kwLePg2tRc=", 1123114603));
            if (var26 != null) {
               var5.removeObjective(var26);
            }

            var1.shutdown();
         }
      } catch (Exception var23) {
         var23.printStackTrace();
         var1.shutdown();
      }
   }

   @SubscribeEvent
   public void onDropdownFrame(TickEvent.RenderTickEvent var1) {
      if (this.ddCounting && var1.phase == TickEvent.Phase.END) {
         this.ddFrames++;
      }
   }

   private void ddMouseAt(Minecraft var1, float var2, float var3) throws Exception {
      float var4 = new ScaledResolution(var1).getScaleFactor() * (Float)field(this.ddGui, S.d("en50cwpbREaxSLjMqXE=", -2068672427));
      Mouse.setCursorPosition(Math.round(var2 * var4), var1.displayHeight - 1 - Math.round(var3 * var4));
   }

   private Tab.Module ddModule(String var1) {
      for (Tab var3 : ClickGui.allTabs()) {
         for (Tab.Module var5 : var3.modules) {
            if (var5.name.equals(var1)) {
               return var5;
            }
         }
      }

      this.ddLog.append(S.d("75EXnrfICsfv4FJIa8etB/XpOzE=", -621224610)).append(var1).append('\n');
      return null;
   }

   private void ddShot(Minecraft var1, String var2) {
      ScreenShotHelper.saveScreenshot(var1.mcDataDir, var2, var1.displayWidth, var1.displayHeight, var1.getFramebuffer());
   }

   private static Object ddStatic(String var0) throws Exception {
      Field var1 = DropdownGui.class.getDeclaredField(var0);
      var1.setAccessible(true);
      return var1.get(null);
   }

   private List<Object[]> ddRows() throws Exception {
      ArrayList var1 = new ArrayList();

      for (Object var3 : (List)field(this.ddGui, S.d("26PamL4bb94=", -316881377))) {
         var1.add(
            new Object[]{
               var3,
               field(var3, S.d("B/mIcEHCxNBuVyoR", 1083662481)),
               field(var3, S.d("WZlY7ptplrjgvs+qy38=", 777079115)),
               field(var3, S.d("+2G8JAEb2e4=", 400613476))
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
            var1.gameSettings.pauseOnLostFocus = false;
            this.ddInputPasses = 0;
            this.ddFrames = 0;
            this.ddCounting = true;
            var1.displayGuiScreen(new GuiScreen() {
               public void handleInput() throws IOException {
                  ShotTour.this.ddInputPasses++;
                  super.handleInput();
               }

               public void drawScreen(int var1, int var2x, float var3x) {
                  this.drawDefaultBackground();
               }
            });
         }

         if (this.ticks == 45) {
            this.ddCounting = false;
            this.ddLog
               .append(
                  String.format(
                     S.d(
                        "wYYUxvDPpd6xeWTIZalQYzxi15EFFSlsUVHFkV2hKTOTIfFGP9YS+xWCneUo7k5lkW6cXliUXWH9o9+mWxwwZQKZmPxMkZcTBtaRuPfh5Pl+8j+CVZKmUG7/Ew1oyW/C2KleCkgveDZDmFetcbHSZVl4dEgV3ASLxJXo7cIv1Sp+G8c2vA7BHePdt7AejXuwm3TDHoSqnx6kVtiKWMuBwkYFntTJWHkKAeEg/Za8aVYFoE+g3Zv+l3A2xck=",
                        -1553120770
                     ),
                     this.ddInputPasses,
                     this.ddFrames
                  )
               );
            var3.styleProp().set(S.d("IrF5GZjaZFvAZmaQfLoj8Q==", 1284191661));
            var2.delete(S.d("f2rylx1YfACmuzRKSj2gZV7r5q1c2HZes9eGGJ4dluYkGdtV", -467070016));
            this.ddLog
               .append(S.d("8ZGv2PvooAVnsMPZs20uzQ==", 1464945443))
               .append(var2.create(S.d("uhtRSkoVeodbQa4xYUvmMuiGzGFtQ5FhOKfUr3QT3id9X6ci", -22036344)))
               .append('\n');
            this.ddLog
               .append(S.d("7dLbNEq5e59d7WGi", 1069333298))
               .append(var2.load(S.d("MaqzkyLeF6c6qEzB8dWtZ5UvgMfxHq/mVe6BpG38EgwhYSQ3", 1905340623)))
               .append('\n');
            this.ddLog
               .append(S.d("1izk9xjAKWl9l19S+kNCTtfFsq9SMtcyk893F3SOqgSvwJxX", -1911696064))
               .append(var3.style())
               .append(S.d("E8XcDzlDjrzvUoyHdq/zzgIGVWzZeds5", -1844546803));
            if (!ClickGui.isFavorite(S.d("T4TX6cFQN5npOdZsYdalMQAxgck=", 1451643041))) {
               ClickGui.toggleFavorite(S.d("Sr4xFlt9ooZp6I00z4rihn7aidM=", -2108256446));
            }

            Method var4 = ClickGui.class.getDeclaredMethod(S.d("yX+WTE2JgVhUCZWXCxXYLpE4upcVcXVrEZX5Yg6JVfAFww==", -254390070));
            var4.setAccessible(true);
            var4.invoke(null);
            this.ddGui = (DropdownGui)var1.currentScreen;
            ((Map)ddStatic(S.d("TXZ2Sp+UpJ0=", 295223164))).put(S.d("G5UvY4PmWvI5OVHg", -72802937), 330);
            ((Map)ddStatic(S.d("nRtl92TJV30=", -873542532))).put(S.d("shvQ03fDDBBSRxFK", -602217658), 150);
            List var5 = (List)ddStatic(S.d("0ejI40EfORCeqQ==", -608729628));
            var5.remove(S.d("w4VNfM8JzCLQaArN", 1391674026));
            var5.add(S.d("BfkFvlFLop6oyvef", -631251047));
            Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
         }

         if (this.ticks == 65) {
            this.ddShot(var1, S.d("o1boEY4c0dhmG4mPCJhE2W+SbLgsmNQVcblSaZhhfOAPZYBcq8Rk6+qXUwE=", 865221640));
            this.ddLog.append(S.d("2r3uJ/v/vlfUCb5ELJW0Tw==", -1906197960)).append(field(this.ddGui, S.d("Qyp/Tx2G+xBdMOocOYg=", -1149539713))).append('\n');
            Set var13 = (Set)ddStatic(S.d("1BHzOu1WCDfQDM2S", -900410669));

            for (String var8 : new String[]{
               S.d("jVagw1lsRcn3YXV/lKjtV+OJ29/KuYTHPnnP7/Z9geGFug==", -607364156),
               S.d("EQYa+W/RQ/N0ZdGCae3C7RzV0HLNNNPKx2qctPpJbek=", -27634094),
               S.d("c7RLq2zQk4FruYp0mUaMHn2XqQuqz9m3+4S6Ng==", 1344302302),
               S.d("YyKWRR749sUy5QjoUPCthxAhjdKzh3Tur6+IOSRm", -1367724249),
               S.d("DjE/q27vrbL9QTHL5lkPp6u4Q94=", 1584513379)
            }) {
               var13.add(var8);
            }

            Setting var18 = this.ddModule(S.d("VFinqmPxXiOb4GXOMpg=", 332195898)).sections.get(0).settings.get(0);
            Field var24 = var18.getClass().getDeclaredField(S.d("/1zbKNNZU5jX5DNR2cCXDA==", -1665992200));
            var24.setAccessible(true);
            var24.set(var18, true);
            Field var30 = var18.getClass().getDeclaredField(S.d("so5qX+PfsG1Ycfz7", 1388510775));
            var30.setAccessible(true);
            var30.set(var18, S.d("Y2BbfUUAD+5+ktIUlrGS9OqUepQ76UWPgZ8RDA==", -2071457766));
            Tab.Module var33 = this.ddModule(S.d("LGORT1jkBPPaZx9fj4CoEA==", -1725022041));
            int var9 = 0;

            for (Tab.Section var11 : var33.sections) {
               var11.open = var11.sub == null && var9++ < 2;
            }
         }

         if (this.ticks == 85) {
            this.ddShot(var1, S.d("a3kA44WWefbPe/ZMB1bGU7llN35uNRxWuVVrznxYiljSXYcK+qhMHXDkV2vKug==", -367361912));
            Object[] var14 = null;

            for (Object[] var25 : this.ddRows()) {
               if (var25[2] instanceof Setting.Mode && S.d("SDG9lt78GrnmskLyANIR4A==", 518096498).equals(((Setting)var25[2]).label)) {
                  var14 = var25;
               }
            }

            if (var14 == null) {
               for (Object[] var26 : this.ddRows()) {
                  if (var26[2] instanceof Setting.Mode && S.d("sOme3TaKVaQ=", -434994503).equals(((Setting)var26[2]).label) && var14 == null) {
                     var14 = var26;
                  }
               }
            }

            if (var14 != null) {
               Setting.Mode var21 = (Setting.Mode)var14[2];
               int var27 = (Integer)field(var14[0], S.d("yX8=", -1281686075));
               int var31 = (Integer)field(var14[0], S.d("5Mg=", -1155153080));
               int var34 = var27 + 6 + Math.round((var21.box[0] + var21.box[2] / 2.0F) * 0.62F);
               int var35 = var31 + Math.round((var21.box[1] + var21.box[3] / 2.0F) * 0.62F);
               Method var36 = DropdownGui.class
                  .getDeclaredMethod(S.d("9UVIMnHh4Zl3il3vT2W8AjhdSRFQ6+Xo", 5055857), var14[0].getClass(), int.class, int.class, int.class);
               var36.setAccessible(true);
               var36.invoke(this.ddGui, var14[0], var34, var35, 0);
               this.ddLog
                  .append(S.d("LIdW86Xd0zS7QhqL2RzeN/aU/2yEMi+a8WJfr//J", -587874240))
                  .append(var21.label)
                  .append(S.d("R38Phg==", 1329999416))
                  .append(var21.options().length)
                  .append(S.d("fa2WyJ2YKtlg0u2ezCh6CfOMR1SjKHEO05cDwQrRDo8=", 432722342))
                  .append(field(this.ddGui, S.d("riGzQd+d0As2lWKZ+ox+wg==", 635497636)) != null)
                  .append('\n');
               float[] var37 = (float[])field(this.ddGui, S.d("QWbY0GcaFztAgpYr60Y=", -2022971976));
               this.ddMouseAt(var1, var37[0] + 10.0F, var37[1] + var37[3] + 12.0F);
            }
         }

         if (this.ticks == 100) {
            this.ddShot(var1, S.d("2SyPoLDboDUIujWx75WDZMGZjj9gzvLTERuRXhi4Xk69/988o8nnkWXfXwSDDDsK", 1394976864));
            Field var15 = DropdownGui.class.getDeclaredField(S.d("zvvNR685Z1Mlp/sJ1rYBLg==", -526297161));
            var15.setAccessible(true);
            var15.set(this.ddGui, null);

            for (Object[] var28 : this.ddRows()) {
               if (var28[1] instanceof Tab.Module && S.d("jd5b5p5P3J9rnmtWmbcIWA==", 2041898029).equals(((Tab.Module)var28[1]).name)) {
                  this.ddMouseAt(var1, (Integer)field(var28[0], S.d("x/s=", 1036966207)) + 30, (Integer)field(var28[0], S.d("4Z4=", 2100015582)) + 7);
                  this.ddLog.append(S.d("gwf73FE+fVMuU7fsOVSno43WREMsBp5S56zxAq2mXI2hRis+2iLYkA==", 698186091));
               }
            }
         }

         if (this.ticks == 115) {
            this.ddShot(var1, S.d("w+7+RI9ntiJJHJd1gi0mSvM/2wsKobHxDbQ6/+y0HdtvuVM8RWl7Wkrk4Ng=", -745662453));
            Map var16 = (Map)ddStatic(S.d("IkJYbHlvOsy65vil", 223099491));
            Map var23 = (Map)field(this.ddGui, S.d("1QioWh1KjPW6yzEL8cWfRnkH", -1338006697));

            for (Entry var32 : var23.entrySet()) {
               this.ddLog
                  .append(S.d("QnJBZel63gPWam+QUVz1nbbzk5A=", -658461438))
                  .append((String)var32.getKey())
                  .append(' ')
                  .append(var32.getValue())
                  .append('\n');
               if ((Float)var32.getValue() > 0.0F) {
                  var16.put(var32.getKey(), (Float)var32.getValue() / 2.0F);
               }
            }

            Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
         }

         if (this.ticks == 125) {
            this.ddShot(var1, S.d("HjDtsej3EwIU7WFowYJBT9PX+uTLMsnkxSFTXmTBYnvtLd4jzQgKwCcFboEFXw==", -446704773));
            var1.displayGuiScreen(null);
            this.ddLog.append(S.d("IlErVGDF8Q3fKe/Xv/RB77wZf1da6TlXFSrGrg==", -25721933)).append(var3.dropdownLayoutProp().getString()).append('\n');
            ((Map)ddStatic(S.d("9bNMjRgsT1UGFYKt", -1760480137))).clear();
            ((Map)ddStatic(S.d("tBKPLxL+4uY=", -354858818))).clear();
            ((Map)ddStatic(S.d("boVvIIKFoYs=", -1776636262))).clear();
            ((List)ddStatic(S.d("vWJ6Z5a1kNlCbQ==", -1864093293))).clear();
            var3.dropdownLayoutProp().set("");
            ClickGui.toggleFavorite(S.d("EW05NuN5Ntx6KYfvZWVk03+7s9A=", 1728937016));
            var2.delete(S.d("9Uqt1UytK2AN/n+EbJDZ7eqEXw2cQcROT+z3OKceeBy67Wms", -859785254));
            var3.styleProp().set(S.d("oHGPX/YUWG84lr77", 1940673102));
            ((Set)ddStatic(S.d("fIOMnEJUmXZM8Cgy", 1564148304))).clear();
            ClickGui.markDirty();
            ClickGui.persist();
            Files.write(
               new File(var1.mcDataDir, S.d("6XcdXtFflaNEU/CfeDn58eWAECJP7kyf", 1701654884)).toPath(),
               this.ddLog.toString().getBytes(S.d("GeyVqRfv+psNCw==", -1038906694))
            );
            var1.shutdown();
         }
      } catch (Exception var12) {
         var12.printStackTrace();
         var1.shutdown();
      }
   }

   private void configTest(Minecraft var1) {
      Snowy var2 = Snowy.instance;
      Profiles var3 = var2.getProfiles();
      Recovered_3b var4 = var2.getOverlayManager();
      Property var5 = var2.getEntityDistanceConfig().getEnabledProp();
      EntityPlayerSP var6 = var1.thePlayer;
      if (this.ticks == 3) {
         var1.gameSettings.pauseOnLostFocus = false;
         if (var4.isOverlayVisible()) {
            var4.toggleOverlayVisible();
         }

         var5.set(false);
         var2.getEntityDistanceConfig().sync();
         var3.delete(S.d("zRdZ3Dfu0WY=", -706931097));
         this.cfgLog.append(S.d("rs7vKbQ6ypKlTClI5olr0g==", 182100852)).append(var3.create(S.d("sm3rmjTrJE0=", 2043146072))).append('\n');
         var4.toggleOverlayVisible();
         var5.set(true);
         var2.getEntityDistanceConfig().sync();
         this.cfgLog
            .append(S.d("hPE+27kELW+uqsmqxf/Y4KYEH73VsnE7Dd8qO6ES4YWwx36z/8O6GHdg", -94513565))
            .append(var4.isOverlayVisible())
            .append(S.d("9Xvia8o3JSq+vhiiVT6EWyc7N4Y=", 1457970688))
            .append(Recovered_1p.enabled)
            .append('\n');
         this.cfgLog.append(S.d("72803dKOw35KI2Oz", 373645402)).append(var3.load(S.d("+/Vgl9ape58=", 2115011338))).append('\n');
         this.cfgLog
            .append(S.d("viFQvbFN3Hj46zSTBMYjBdv1L9fow6ZkyTuKCKcR+KAUjRSYBCHkRw==", -999712980))
            .append(var4.isOverlayVisible())
            .append(S.d("Oa0oyU8ntN/7vh9i/1x47Fweemo=", 779277867))
            .append(Recovered_1p.enabled)
            .append(S.d("67wJzuLlu8vZgFKolsVm8h2AXOLaZaQrbST3Ow==", 2141365764));
         var6.sendChatMessage(S.d("9vsKEEkl6PJD8uUCNmjA/WvQ", 1201308748));
         var6.sendChatMessage(S.d("8C546HzUqvTZyaLWVJd3WEf0BgIszF4q5JY/iSsdQW646L9BeIy6MyzrRjY=", -1341912394));
         var6.sendChatMessage(S.d("tWhCf3z412WZhPIY29qfILzwl3QuWlqGISY+R9SBCFs=", 1717697228));
      }

      if (this.ticks == 8) {
         var6.inventory.currentItem = 0;
         var2.getRankBegger().enabledProp().set(true);
      }

      if (this.ticks == 11) {
         this.cfgLog
            .append(S.d("jwI8QM3ffbEWfSIO0WOufYeEQbj+mc8I9twRSCwcu/3wYufy", -1514901461))
            .append(var6.inventory.currentItem)
            .append(S.d("oK4u46rKTRqIyn9cmOAUNw7m", 1208598353))
            .append(var6.inventory.getCurrentItem())
            .append(S.d("OQvk7GEiaQ+0735AbrPMMK1mAabjp13QcMej1oxte8ajWX4AW/g=", -362138344));
         var2.getRankBegger().enabledProp().set(false);

         try {
            Method var7 = ClickGui.class.getDeclaredMethod(S.d("KXuOV7vQ/5BCjnyqescKe0unSR00VmT7oOy9npEQhuGXSA==", -1734441531));
            var7.setAccessible(true);
            var7.invoke(null);
         } catch (Exception var18) {
            this.cfgLog.append(S.d("Me9uVxOyAwMA0e6Nkh+HMPBb+fvRWCQFUnOTJGrEA5g=", -284298345)).append(var18).append('\n');
         }

         ModernGui.showPage(S.d("a0Q+CASssyqn9vyJ", -1810877840), S.d("7ZWi4ssU/ExcW+P0odg=", -1210317473));
         var1.displayGuiScreen(new ModernGui());
         Mouse.setCursorPosition(var1.displayWidth - 4, var1.displayHeight - 4);
      }

      if (this.ticks == 35) {
         File var20 = new File(
            new File(var1.mcDataDir, S.d("xMZC5lGHUM2FdXyvaHtAiPCAMopYHA==", 410168403)), S.d("doRbfCsPGFFEWE0mdqDEgGVGThNi/sTQakFnAZAo", -1571153487)
         );
         var20.delete();
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("QBksdOuw9xuN9pBg1+wtXBTbEqbr5xHmkvYdoDUp", -1863867352), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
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

            this.cfgLog.append(S.d("GFnXkWdGvCG3p27PXLlmmuI+R13SHzVFwV2DUYqr", 1356385589)).append(var9).append(',').append(var10).append('\n');
            if (var9 >= 0) {
               Mouse.setCursorPosition(var9, var1.displayHeight - 1 - var10);
            }
         } catch (Exception var19) {
            this.cfgLog.append(S.d("VJvwKtIqxcIMVwaVKjISUvYrkG3zXXikOdw=", -356299081)).append(var19).append('\n');
         }
      }

      if (this.ticks == 60) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("0sX4ijJU5HgXV5lbd2NU8F7mOr/pQ7WTTb7J+w9r", 1951768917), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
         this.cfgLog.append(S.d("K+tvVgc7vbMF+j2i", 1019221347)).append(Setting.hoverHint).append('\n');
      }

      if (this.ticks == 62) {
         var1.displayGuiScreen(null);
         this.cfgLog.append(S.d("L32V9l+CzuxXDlSs48ZB/g==", 1115619295)).append(var3.delete(S.d("x1OuukmGdns=", 1968406040))).append('\n');

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("ns/vFqBrs3SrwZ8Bt74=", -133564179)).toPath(), this.cfgLog.toString().getBytes(S.d("hqdc2/Q9gtn9gg==", 975999999))
            );
         } catch (IOException var17) {
            var17.printStackTrace();
         }

         var1.shutdown();
      }
   }

   private void autoToolTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.clutchX;
      int var4 = this.clutchZ;
      int var5 = this.nukerY;
      Mod var6 = null;

      for (Mod var8 : Mods.all()) {
         if (S.d("TQv57FGPAtjCUoMl9o6np+Gk", -1699451796).equals(var8.name)) {
            var6 = var8;
         }
      }

      Property var11 = null;

      for (Mod.Option var9 : var6.options()) {
         if (S.d("HX1v9gpE8PjABVjiJf4RNw==", 807402663).equals(var9.prop.getName())) {
            var11 = var9.prop;
         }
      }

      if (this.ticks == 20) {
         var1.gameSettings.pauseOnLostFocus = false;
         var3 = this.clutchX = MathHelper.floor_double(var2.posX);
         var4 = this.clutchZ = MathHelper.floor_double(var2.posZ);
         var5 = this.nukerY = 60;
         var2.sendChatMessage(S.d("VWsHPO3x1SM2fGKt/cBMTpxwSMbckg==", -1324145222));
         var2.sendChatMessage(S.d("mXFV+03gQpmVbjUFI2+dBhDO", 2133602697));
         var2.sendChatMessage(S.d("3KOby3Ug25wcBAY0qI455Gw4Ty9+4Ix5sqmdf6FJLWmJ48QCv7Njp8CnpME=", -245668053));
         var2.sendChatMessage(S.d("pjQECDH2w20py2DTT5UfaJ1f21pq6Tm3R9d7l4jkEUURF5acG6Sltb+PTzrcWr2W", 590355460));
         var2.sendChatMessage(S.d("ME+PywYBPlO3ORyhBFeIOXADKHsc77ZPgSeRb1Nz", 160189557));
         var2.sendChatMessage(
            String.format(
               S.d("tjsidGAD4junkDo/OLj7yKK4F/VCgQ7qYFGNYvkWmr5i0VO02/xgspwmwwXyleoyHfU3C9+8", -838524341),
               var3 - 2,
               var5,
               var4 - 2,
               var3 + 4,
               var5 + 3,
               var4 + 2
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("BTSXCP/lwZZQVibDhBjsYZWAGc04JOKr/JT+9Yu70FF0QivHCYjw16XznsOSqlWfdmw/avJ+7gjUKw==", -886270371),
               var3 - 2,
               var5 - 1,
               var4 - 2,
               var3 + 4,
               var5 - 1,
               var4 + 2
            )
         );
         var2.sendChatMessage(
            String.format(S.d("excMtTYIV/vobYY4xWFYTWlqtOtBAhtwsbj3hbqGDT20OhLl+4p6J2hXBew8PBzFEjIva2hR", 2032901600), var3 + 2, var5 + 1, var4)
         );
         var2.sendChatMessage(String.format(S.d("R/AEDQhy1BnnfJF7eDZwbaTvHOlBjCQL3X3hE+saQKn0fUMPjflU7AFJyB3wqgt7U/Q=", -1293701354), var3, var5, var4));
      }

      if (this.ticks == 30) {
         var6.enabledProp().set(true);
         var11.set(true);
         var2.inventory.currentItem = 0;
      }

      if (this.ticks >= 32 && this.ticks < 60) {
         var1.inGameHasFocus = true;
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindAttack.getKeyCode(), true);
      }

      if (this.ticks == 42) {
         this.toolLog
            .append(S.d("0BOEDcuGqhkHcB/zXUHb+MMUDH7M9joyzFIU/PWhhFN56Be1j6IZEXaFLKBM6g==", 1023690888))
            .append(var2.inventory.currentItem)
            .append(S.d("7wLQr6LkBLnCixUaFbOtDQXW6b1GmDXqHwpr0Lkq2Rk=", -669755861));
         var2.sendChatMessage(String.format(S.d("5ahBMWilFH1hS9o0LlMdQ6DDcZvTpXLL0qcW3WnGPuYzbTA8KDARIGsqIan4zQ==", -1311016222), var3 + 2, var5 + 1, var4));
      }

      if (this.ticks == 47) {
         this.toolLog
            .append(S.d("YjC64IXwb3gd0PL8+uLx1pFb+9jcu8dxnbDXYmwGrN5wVZamBV/nICAuzQ3QhA==", -342871054))
            .append(var2.inventory.currentItem)
            .append(S.d("eOtkQ7PuRA5wI94iwCBx+2D+166l2hWDtJC5eA==", -627855355));
         var11.set(false);
      }

      if (this.ticks == 50) {
         this.toolLog
            .append(S.d("vNDrDOSXLxIsNnA78n0hjz3GX8xTnjQjOQ08/Fhm9zNzdIlp+dDwrdQvIrCbP0mXLGpknZRX", 1500375001))
            .append(var2.inventory.currentItem)
            .append(S.d("UsFEwEqZAEiOolTm4qOTIb/XWdqPr14Btt/pXwIpcWI=", -239750194));
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindAttack.getKeyCode(), false);
         var6.enabledProp().set(false);

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("QE+H19JaCf+g6FJ89d8/NTUFsBaCpqY7", 11520523)).toPath(),
               this.toolLog.toString().getBytes(S.d("ggEKbwMItTFeZQ==", -2126594613))
            );
         } catch (IOException var10) {
            var10.printStackTrace();
         }

         var1.shutdown();
      }
   }

   private void bedBreakTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = MathHelper.floor_double(var2.posX) + 2;
      int var4 = MathHelper.floor_double(var2.posY);
      int var5 = MathHelper.floor_double(var2.posZ);
      if (this.ticks == 30) {
         var1.gameSettings.pauseOnLostFocus = false;
         var2.sendChatMessage(S.d("QuqmujZu0MtqhCF6iHFbJyoQxjt9sw==", 728096828));
         var2.sendChatMessage(String.format(S.d("ty2flh8opFrB4knp2TQaTuF4+5o9NGko4lYpLmFCEJ0Ps00jFP8JATXOeVRROAlK", -621637404), var3, var4, var5));
         var2.sendChatMessage(String.format(S.d("M3Iw5zpMpVGrK8OnqVH6dYPlBrLXfjprhaZteHRMFW49xZRrCV8ZZ4MSdorA5Dl0", -80265565), var3, var4, var5 + 1));
         InboundPackets.watch(new InboundPackets.Watcher() {
            @Override
            public void seen(Packet<?> var1) {
               SPacket var2x = Packets.received(var1);
               if (var2x instanceof S23) {
                  ShotTour.this.bedLog.append(S.d("XQlJTcQJfN4=", -248560653)).append(((S23)var2x).block).append('\n');
               } else if (var2x instanceof S22) {
                  ShotTour.this.bedLog.append(S.d("Gsw1a71qNmA=", -825619725)).append(((S22)var2x).blocks).append('\n');
               }
            }
         });
      }

      if (this.ticks == 50) {
         this.bedLog
            .append(S.d("bSDdi3NCZ4hUlT1vvcK3vA==", -882698197))
            .append(new com.snowy.script.Block(var3, var4, var5))
            .append(S.d("kaCk51Ze", -747599511))
            .append(new com.snowy.script.Block(var3, var4, var5 + 1))
            .append('\n');
         var1.playerController.clickBlock(new BlockPos(var3, var4, var5), EnumFacing.UP);
         this.bedLog
            .append(S.d("b3+/7N/KEzlzhAn/oz/SNUweFRwgAkkAv2U1NLGR0SXssvqcwoZZ3g==", 1001124741))
            .append(new com.snowy.script.Block(var3, var4, var5))
            .append('\n');
      }

      if (this.ticks == 70) {
         try {
            Files.write(
               new File(var1.mcDataDir, S.d("G/YGxCVUbvAo3HJuJSgB3urDqCkAjATM", 1641109522)).toPath(),
               this.bedLog.toString().getBytes(S.d("twqyjv5eVzcnXQ==", -1531344126))
            );
         } catch (IOException var7) {
            var7.printStackTrace();
         }

         var1.shutdown();
      }
   }

   private void timerTick(Minecraft var1) {
      if (this.ticks == 30) {
         var1.gameSettings.pauseOnLostFocus = false;
         var1.thePlayer.sendChatMessage(S.d("7M424E7jiC5ZGnvv5vFZkGgqb5pV1Q==", -614978642));
      }

      if (this.ticks == 40) {
         for (Mod var3 : Mods.all()) {
            if (S.d("AzzTPoxyFr1Yzw==", -2123522532).equals(var3.name)) {
               setOpt(S.d("nftMO0wvvfztjQ==", 202656217), S.d("a6bnVM0fwsjPVA==", -1731040194), S.d("cXLN1bxp", 540176838));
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
         Minecraft var2 = Minecraft.getMinecraft();
         String var3 = var2.currentScreen == null ? S.d("XMLmqmUPIZ4=", 1202165307) : var2.currentScreen.getClass().getSimpleName();
         this.timerLog
            .append(S.d("XqxePMuEghw3fQ==", 1049744886))
            .append(this.timerStep)
            .append(S.d("MnULCJlID+58++5UPcSeWA==", -715832160))
            .append(this.ticks)
            .append(S.d("yeexYlzp65+f6S2xIBR7cU39K32YYPhJ", -2050270137))
            .append(this.timerFrozenTicks)
            .append(S.d("l6fdwsQo/vKkX5uoEeAnepnz", -639499004))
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
               this.timerLog.append(S.d("rLpLw8Qrh07brO1j", 1253551993)).append(var2.ingameGUI.getChatGUI().getSentMessages()).append('\n');

               try {
                  Files.write(
                     new File(var2.mcDataDir, S.d("EkJMcHwyU00P90vuxzdt4zyV", 227262659)).toPath(),
                     this.timerLog.toString().getBytes(S.d("qXyxB6mkoLS9Ow==", 1426552927))
                  );
               } catch (IOException var6) {
                  var6.printStackTrace();
               }

               this.timerStep = -1;

               for (Mod var5 : Mods.all()) {
                  if (S.d("G16oGsDmd/b6Yg==", 648296906).equals(var5.name)) {
                     var5.enabledProp().set(false);
                     setOpt(S.d("3H3jOKNwLTbjHg==", 784003670), S.d("19iTkRr5P4TFWQ==", 1857826396), S.d("KTfaJRrI", 94784959));
                  }
               }

               var2.shutdown();
               return;
         }

         this.timerStep++;
         this.timerStepAt = System.currentTimeMillis() + 600L;
      }
   }

   private static void typeKey(int var0, char var1) {
      try {
         Field var2 = Keyboard.class.getDeclaredField(S.d("I9U6jzclnB25/fjtRQFWaJ+8a0o=", 1257681655));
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
      int var4 = MathHelper.floor_double(var2.posX);
      int var5 = MathHelper.floor_double(var2.posY);
      int var6 = MathHelper.floor_double(var2.posZ);

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -5; var8 <= 2; var8++) {
            for (int var9 = -6; var9 <= 6; var9++) {
               BlockPos var10 = new BlockPos(var4 + var7, var5 + var8, var6 + var9);
               boolean var11 = var1.theWorld.getBlockState(var10).getBlock() == Blocks.wool;
               var3.put(var10, var11);
               Boolean var12 = this.judgeSeen.get(var10);
               if (!var11 && var12 != null && var12) {
                  this.bridgeLog
                     .append(
                        String.format(S.d("hIuYdtqrzzp1SgtOoGCCe2R4JcVTJs1UkcssJjiJoAVPNAMakWwhRX/L8SfCnEhqyRoVp+j9kGPiAw==", -1172126595), this.ticks, var10)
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
                              S.d("3MhiF6I1ZEaMfq5QkI8buxUv06zS/c8M1Pk9tTIzndnD9JK2SUeuoZDNmxnFeDKMP94lyssBWF3HSS/tK8hgO4lu6VvDNVDDE9Q=", -1839724094),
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
                              S.d("IKHNQfFBRlXlhwzG0H7rPqHKZBefPg9C+Zq/AebUXMtJ5fzEu2iRnPL6zY3oIM1sTk0Vhb5C+iOw+BbFAny6hjcwtaPGBWQ6", 485046230),
                              this.ticks,
                              var10,
                              this.judgeSpot
                           )
                        );
                  }

                  MovingObjectPosition var21 = this.judgeEye == null
                     ? null
                     : look(var1, this.judgeEye, RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch());
                  if (var21 == null || var21.typeOfHit != MovingObjectType.BLOCK || !var10.equals(var21.getBlockPos())) {
                     this.judgeNextBad++;
                     this.bridgeLog
                        .append(
                           String.format(
                              S.d("9YDXu89j5PLIjjooYMmhTtVNW9kEPBYsewFvjqgNKzr3JJe+aMNPhWNV9S0CCvrBlQRP7AG7eIOlUpD0+Eo=", -1702735569), this.ticks, var10
                           )
                        );
                  }
               }
            }
         }
      }

      this.judgeSeen = var3;
      int var15 = j.sameLookAgain();
      if (var15 != this.judgeSame) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("mIjVfXPzHaY+JqG6MutnlTPEvL+cKohaedq2jPCgAsctPs6b6s4SHZlTVtemaciF7/9O1TvCoDWZdn8jnv4=", 1748202536), this.ticks, var15 - this.judgeSame
               )
            );
         this.judgeSame = var15;
      }

      RotationManager var16 = RotationManager.get();
      float var17 = var16.getSentYaw();
      float var18 = var16.getSentPitch();
      Vec3 var19 = var2.getPositionEyes(1.0F);
      this.judgeEye = var19;
      MovingObjectPosition var20 = look(var1, var19, var17, var18);
      this.judgeHit = var20;
      this.judgeSpot = var20 != null && var20.typeOfHit == MovingObjectType.BLOCK ? var20.getBlockPos().offset(var20.sideHit) : null;
   }

   private static MovingObjectPosition look(Minecraft var0, Vec3 var1, float var2, float var3) {
      float var4 = MathHelper.cos(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.cos(-var3 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.sin(-var3 * (float) (Math.PI / 180.0));
      return var0.theWorld.rayTraceBlocks(var1, var1.addVector(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5));
   }

   private static double edgeMargin(MovingObjectPosition var0) {
      if (var0 != null && var0.getBlockPos() != null) {
         double var1 = var0.hitVec.xCoord - var0.getBlockPos().getX();
         double var3 = var0.hitVec.yCoord - var0.getBlockPos().getY();
         double var5 = var0.hitVec.zCoord - var0.getBlockPos().getZ();
         double var7;
         double var9;
         switch (var0.sideHit.getAxis()) {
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
                  "AKVaDunc3YcSiqWon/iE0achqnSV9x4mtf8z3P9ra3aAuicSeuhBUa1HS2meYoMALQfrEwmO4VqlV0Yo9Vy6kjciFkhx6B7D8wWfvn6nkC0paypqtJ+yqRfkWCo4tuaucHz21n1V",
                  -2008588367
               ),
               var1,
               this.judgeOk,
               this.judgeBad,
               this.judgeNextBad,
               this.judgeMargin
            )
         );
      int var2 = j.placements();
      int var3 = j.turnedAfterPlacement();
      int var4 = j.serverMisses();
      int var5 = j.sameLookAgain();
      int var6 = j.restored();
      this.bridgeLog
         .append(
            String.format(
               S.d(
                  "7DdQlBmahB4Qq719ak14oWVHqeu/eARmkkuM7LdVDKo/RGKGjTBx/4yXXsbcu2jnV/2vGv34sfehigFFPFIig4AOR8mfSzI0PORXEY04OrZPxMiHsHwBetjaAjJl11dKx8XrqbYRQR4u3351W7LGVpgmW/7OKBjwoCUgJdJ1vy1FnTXqXcBjVwuxyM+aFr4Hm/SPSfkrwtDIMkFzj2LAWLn7Tqm6UujclsxAkcK4Ia3pNUQqfAk=",
                  1647451714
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

      for (ItemStack var5 : var0.inventory.mainInventory) {
         if (var5 != null && var5.getItem() instanceof ItemBlock) {
            var1 += var5.stackSize;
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
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      GameSettings var4 = var1.gameSettings;
      var4.pauseOnLostFocus = false;
      var1.inGameHasFocus = true;
      boolean var5 = var3 > 40 && var3 < 110 || var3 > 140 && var3 < 190 || var3 > 345 && var3 < 405;
      boolean var6 = var3 > 250 && var3 < 330 || var3 > 415 && var3 < 475;
      if (var5 || var6 || var3 > 210 && var3 < 230) {
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), var5);
         KeyBinding.setKeyBindState(var4.keyBindForward.getKeyCode(), var6);
         KeyBinding.setKeyBindState(var4.keyBindSprint.getKeyCode(), var3 > 250 && var3 < 330);
         KeyBinding.setKeyBindState(var4.keyBindUseItem.getKeyCode(), var3 > 210 && var3 < 230);
      }

      int var7 = this.clutchX;
      int var8 = this.clutchZ;
      int var9 = this.nukerY;
      if (var3 == 20) {
         var7 = this.clutchX = MathHelper.floor_double(var2.posX);
         var8 = this.clutchZ = MathHelper.floor_double(var2.posZ);
         var9 = this.nukerY = 70;
         var2.sendChatMessage(S.d("paqGq99eGJW1mPEBJ/oG+7P11Esc7Q==", 1137514677));
         var2.sendChatMessage(S.d("pfycmsA4AAWDD1h/vT8D7kMZ", -474175629));
         var2.sendChatMessage(S.d("fJzbHgjeXmVmAh/zDa8VwbOhbWPwgbRIsi2XUc4LOih8nlje6oA=", 1759643466));
         var2.sendChatMessage(S.d("SR0/PNuEtASzCT7bf8TGYoLyMCQjUzZGuy4UQvcPtyXRDJxXDpg=", -470761341));
         var2.sendChatMessage(
            String.format(
               S.d("WespeXUwaqtevtnpxUU1avjvD12e7i/7zTdvDQgW2ytE6DZVVHZ84wgnduVV41dy0u+nc3yY", 2100765966),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 + 3,
               var9 + 4,
               var8 + 3
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("St3hhAPx8AJwTZYknUyEEaBXfAGEvtSLy2xInV9DiEEKa9PAvJRftnk6h08RHUXigF3RPou6dUsq6g==", 1155690801),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.sendChatMessage(String.format(S.d("7MA31/1WWSh8LOVp8sN+3JNoIE8womdRn4D7OOzi01cZZePhjj2wjuIfwvsmolg4pSCRxA==", 1471412317), var7, var9, var8));
      }

      if (var3 == 40) {
         this.woolBefore = wool(var2);
         setOpt(S.d("z+NSkBB7DG3+HDzAcH9ifA==", 158107889), S.d("95vRCh7/HZ4=", 2086712035), S.d("W1aHiFtJjKtpNhdnjMIzT3ZZ", -358457604));
         setOpt(S.d("ndCwFB9E++HWXnzeVz9jEQ==", -29736469), S.d("yz/Vk66xYv4q37js", 1415846639), false);
         setOpt(S.d("QzsAYMdOmepoKMRwrp0X4w==", 1892443179), S.d("xZSljf2bNHG4eQ==", 72537229), false);
         Snowy.instance.getClutchAssist().enabledProp().set(true);
         setMod(S.d("rIfhndZI6Fm5Du6pALcbJg==", -1936038682), true);
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), true);
      }

      if (var3 >= 40 && var3 <= 110 || var3 >= 250 && var3 <= 330 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) {
         this.judge(var1, var2);
      }

      if ((var3 >= 40 && var3 <= 110 || var3 >= 345 && var3 <= 405 || var3 >= 415 && var3 <= 475) && var2.isCollidedHorizontally) {
         this.safeStops++;
         this.bridgeLog
            .append(
               String.format(
                  S.d("mp1PTH2r5uiLlPjkm4zyKygbvB1HufyD0F3H/LjFRBDgeVel1ISe2X8i0/ABVhr1Pa0Ed1IdY+NFHLdZ828qMYaPLxNz/g==", 257626209),
                  var3,
                  var2.posX,
                  var2.posZ
               )
            );
      }

      if (var3 == 110 || var3 == 405 || var3 == 475) {
         this.bridgeLog.append(String.format(S.d("AUHvA+l6CcGk/LJb7fPklzCPvOLYANlNh7UXu6b5eBdXj37uxP0=", -769711479), this.safeStops));
         this.safeStops = 0;
      }

      if (var3 == 110 || var3 == 330 || var3 == 405 || var3 == 475) {
         this.judgeReport(
            var3 == 110
               ? S.d("6NwKDvr416uZngXFMw2wfyaT", -1267972018)
               : (
                  var3 == 330
                     ? S.d("U/5wLJOgvbz+FA==", -2043799750)
                     : (var3 == 405 ? S.d("/chnm8biu1pyejtcFBFv4wWoSz+bzQ==", 906074715) : S.d("tlUO8lMCukqdM3H7tb1L6a3aF+7ELexqn+1pVA==", -1399766030))
               )
         );
      }

      if (var3 > 40 && var3 <= 110) {
         RotationManager var10 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "7WWNmj8p8ZJJPKGyPZL7GCVcPHhMm9rpNMhljTqjd/of3zUf58aHwik0GQZXTB7NfOu/m9NOd/KgBFP8s9UzhKo/r08U5ObfhOKvmWr0o9aAbkRI0lSVaDlkBS5ldT5ImDvXhdyfPhU=",
                     1121006893
                  ),
                  var3,
                  var2.posX,
                  var2.posY,
                  var10.getSentYaw(),
                  var10.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 110) {
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("tnxP62g3p+XPBlxAlj1Ic71kLagEWjvNQuIKn0PJIQ5ynZs/o9SlkMOACgRKK+sV5lf2XtBjZu4=", -1797672176),
                  this.woolBefore - wool(var2),
                  var2.posY < var9 - 0.5
               )
            );
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("99irOZ3JCQJQnNw3IA4gGMBrM8GpSU/VffozXGQd6sopWSYO", -1549207270), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
         setMod(S.d("lI0uaIKCYkKDKMv4NGfNNw==", 960157074), false);
      }

      if (var3 == 130) {
         var2.sendChatMessage(
            String.format(
               S.d("ZwcCpJrwVwdLrXnMijgxqJa+2O3UaYMJKIXdm9UVu+ZbgEvjTza87Yq9RSBs4LsLtvhWXOUP", 1120064947),
               var7 - 30,
               var9 - 1,
               var8 - 3,
               var7 - 2,
               var9 + 4,
               var8 + 3
            )
         );
         var2.sendChatMessage(String.format(S.d("qAAiofTcrbU0U2zFtqGDcQMLiyYXhPKQTLM6D2A/tHTaaaXgttx8a5HH4QGAtFzsonxt/w==", 1623447120), var7, var9, var8));
      }

      if (var3 == 140) {
         setMod(S.d("ElCMFLRQ0k5kRtZ9QLxWACfqdP1j3DUIRp8=", 1802698551), true);
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), true);
      }

      if (var3 > 140 && var3 <= 190) {
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "GMcwNZUDfeGNJN6eqsDBpML8asBsrm5JNWqceHnOOH3v3AmhAGbs0+stlc6HwejOpNBLLRqbqdai48pI907H5joVrVbozOyKh7dTbSgOJAHcz+dmRui+udwNa0KMk83a82udcbKd",
                     639578352
                  ),
                  var3,
                  var2.posX,
                  var2.posY,
                  var4.keyBindSneak.isKeyDown(),
                  var2.isSneaking()
               )
            );
      }

      if (var3 == 190) {
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("osTd96SBeev4n+hVMlSm1C7Pfhu9xCbY2iUqwFNikfh7vZzVBu68TsFzAm4nVXnWrO55Nd5gy/hX4Xzy9uj8uQ==", 1560149076),
                  var2.posY < var9 - 0.5,
                  var7 - 1,
                  var2.posX
               )
            );
         setMod(S.d("58FQkSJ/AVRKJTOcYfehbQaaUuZfBOEiZ0I=", -831981976), false);
      }

      if (var3 == 200) {
         var2.sendChatMessage(
            String.format(
               S.d("mv6nma/e36mVbXpJAcNZ/Exj4fVibv2vDuNT4+LyIdRZ0SdtOZIPT6hJKcdZnm++225RH0H0", 236590105),
               var7 - 5,
               var9,
               var8 - 5,
               var7 + 5,
               var9 + 4,
               var8 + 5
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("XwL0/uZU3gc7cAhIybcwORqASatj+a9lWnr1Xtmszfoi01DsWVZ5ncNL/oO5OCLOXDzdVExQ3UFgog==", 159006543),
               var7 - 5,
               var9 - 1,
               var8 - 5,
               var7 + 5,
               var9 - 1,
               var8 + 5
            )
         );
         var2.sendChatMessage(String.format(S.d("6oi/Gjj9WV21ouBahrvaVdeiHsxHBJXszjMdGYpEt39LbW0JIMItqqCvGxEPSEpVh1twSw==", -1436771064), var7, var9, var8));
         setMod(S.d("gblWV1TYa0bFnMUChLhJ6xi84mc=", -479335348), true);

         for (Mod var11 : Mods.all()) {
            for (Mod.Option var13 : var11.options()) {
               if (S.d("cI2qd4CNzOr6X8nm6BzAvPByPgQ=", -1659737685).equals(var11.name) && S.d("sGCk/dqY1pCv8w==", -954986665).equals(var13.prop.getName())) {
                  var13.prop.set(1);
               }

               if (S.d("C4G3NPFnJ94/4KKESOXLRmKNDjs=", 470670362).equals(var11.name)
                  && S.d("FvOtOQGX2+lzIKF/bBO8jLQ8m7c2nq7wOi9pAQ==", 121683133).equals(var13.prop.getName())) {
                  var13.prop.set(true);
               }
            }
         }
      }

      if (var3 == 210) {
         this.woolBefore = wool(var2);
         KeyBinding.setKeyBindState(var4.keyBindUseItem.getKeyCode(), true);
      }

      if (var3 >= 210 && var3 < 230) {
         var2.rotationYaw += 15.0F;
      }

      if (var3 > 210 && var3 <= 230) {
         this.bridgeLog
            .append(
               String.format(
                  S.d("EWZwHAJjglf9p+DFr/PT0Eo2BylSb2rs2UA2z238S76pVn03rcHLh1+wYY6EgZggrBK5nZZIdAYiC+7nDyA9u4pE", 1234983246),
                  var3,
                  GameAccess.rightClickDelay(var1),
                  wool(var2)
               )
            );
      }

      if (var3 == 230) {
         KeyBinding.setKeyBindState(var4.keyBindUseItem.getKeyCode(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("zGNV681SvNfV1K1XQsjj+3eZ2d7bPNub5Y4CYpAG2qPc/aqzz/KNWUKNj0/lfWbNAwCQxIvWg+39qFvjq4lAzuB7", 1132830964), this.woolBefore - wool(var2)
               )
            );
         setMod(S.d("PyC85lIgynM8/9lFiZMWAko+3R0=", 1296021055), false);
      }

      if (var3 == 240) {
         var2.sendChatMessage(
            String.format(
               S.d("uIFawR8pDyWHSCeCOFujIfCzEVCnw/3mObjqE9qYETM9ZHlST1crrQ/9ytfo/RwwyW0jnb1t", -3727156),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 5,
               var9 + 4,
               var8 + 3
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("17JhuOCChcX9jqh70UrJtrxnMmBmAjcGESjLg0JrYMq64BurONDIt5hcevHVMSwMxlyhXcCCtLxgQA==", 460004369),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.sendChatMessage(String.format(S.d("4hTrACWfgrlMdWHg9qYTP5W65PWCisBOeC0G/AaKYMGNvLEvj6erq7uob+Wq/SQskm0=", -626783362), var7, var9, var8));
      }

      if (var3 == 250) {
         this.woolBefore = wool(var2);
         setOpt(S.d("xQtG1nKsh22mXQODH99E/w==", -1808624151), S.d("eOpOQ7INYgQ=", 1347326625), S.d("lil5ledLP0iU6/4UDIA=", -989703649));
         setOpt(S.d("doGKI1BiiOsvTq9ku7ESHg==", 1240818202), S.d("AOUBy+JPY2GQ4uSD", 526412253), true);
         setOpt(S.d("Hc1e8N3CuuhJpgtcEIVNfQ==", -370548104), S.d("4AbzfVmjbyeRBRt/PjyJ4+3ioNnNl5WX/35JSArEtURT2pAEp9xsGpy/", -1491071624), false);
         setOpt(S.d("6F2+dB5PNVIqUHVD1OIGxg==", 1617230431), S.d("l+bguoOCP57pYZTP", 333844739), true);
         setMod(S.d("KcRou3HEtu7aQtB5c8BvXw==", 346331116), true);
         KeyBinding.setKeyBindState(var4.keyBindForward.getKeyCode(), true);
         KeyBinding.setKeyBindState(var4.keyBindSprint.getKeyCode(), true);
      }

      if (var3 > 250 && var3 <= 330) {
         RotationManager var16 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "P0mmxcwep1UwSjtaQbU9diFvuo5KefjVPJYMDNrHa09GF2XyZuF93V3cJxw/wqvspQsAKutyOl/YTSxoPbrva6axVPjRaDHY0lrBE+dDOg4TDz9hHXd/CMW6al6HUzHiecRS7HDfRv7Dht1AROY0oPrFkyhCu9I4sXeE6P0nlwESo30Y",
                     -407874589
                  ),
                  var3,
                  var2.posX,
                  var2.posY,
                  var2.posZ,
                  var2.onGround,
                  var16.getSentYaw(),
                  var16.getSentPitch(),
                  wool(var2)
               )
            );
      }

      if (var3 == 330) {
         KeyBinding.setKeyBindState(var4.keyBindForward.getKeyCode(), false);
         KeyBinding.setKeyBindState(var4.keyBindSprint.getKeyCode(), false);
         int var17 = 0;
         int var19 = 0;
         int var20 = MathHelper.floor_double(var2.posZ);

         for (int var21 = 2; var21 <= 40; var21++) {
            if (!var1.theWorld.isAirBlock(new BlockPos(var7 - var21, var9 - 1, var20))) {
               var17++;
            }

            if (!var1.theWorld.isAirBlock(new BlockPos(var7 - var21, var9, var20))) {
               var19++;
            }
         }

         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "vCTLeGmKcKODyfbggbwVIcHaz9qKGosFIH6MlquQsVdmNF9zvHJcM0/qu237DrdXiT8waOdyHt5Zmj5cMgwtav5SBHSWGE+t5sBRBt1vc8w1b4W32UIBWSmnzvR2OBOq7m+fU6ldI0g=",
                     -274532036
                  ),
                  this.woolBefore - wool(var2),
                  var17,
                  var19,
                  var2.posY < var9 - 0.5,
                  var2.posX
               )
            );
         setMod(S.d("FZu9dZQ6Wn3e5fH4pIBbFQ==", -973656196), false);
         setOpt(S.d("WjB3c2ajFpF+Cjyt7dqH6Q==", 1354015608), S.d("5RgSi8khmOSI5nuh", 388123683), false);
         setOpt(S.d("nT0QgaTh0MnKmU5MrebvEA==", 2079672856), S.d("5/Idjh2wrLlzWv0c", 1611776249), false);
      }

      if (var3 == 340 || var3 == 410) {
         var2.sendChatMessage(
            String.format(
               S.d("x8/JGqCxuGshDlIYnpGZyKhNfJ7disP82R67Ewy/nqaqNrZ5pPtOBkRQ7izssQpOexXq23Fc", -1705565127),
               var7 - 40,
               var9 - 1,
               var8 - 3,
               var7 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("J4IawkPe9lyR5l0IpkNuSvo7LQ36iOonktLfslaUd6Q1gf3b4DPppMBda88efp33CcETQAYDQ1+Flg==", -1211725208),
               var7 - 1,
               var9 - 1,
               var8 - 1,
               var7 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.sendChatMessage(String.format(S.d("qMX42Fp5/73jvPQvhJpYS/d2qFTWocRi1gptNtr4yMYasjotv06Fy5eaDEWrvRo3YBQ=", -1426168774), var7, var9, var8));
      }

      if (var3 == 345 || var3 == 415) {
         this.woolBefore = wool(var2);
         setMod(S.d("W35AnzMvszkHx5CB5l257Q==", 1395129418), true);
         KeyBinding.setKeyBindState((var3 == 345 ? var4.keyBindBack : var4.keyBindForward).getKeyCode(), true);
      }

      if (var3 > 345 && var3 <= 405 || var3 > 415 && var3 <= 475) {
         RotationManager var18 = RotationManager.get();
         this.bridgeLog
            .append(
               String.format(
                  S.d(
                     "IwVUtuk00AnbOWddNVw/Z5kNtWGddWO2F4lVOrOCEfKD6f2Fve82C667qmg70q7qY2/jWwZR+t6/smIdJQgj8vaMLuKWR54GjNSH6jqbCPGA+tP6PJt4zqtMG6PbCJiUZyB0bvRaC/40XFsU8Bxe9F2BMGPZUU9aJlWUcU/tVEfFxdT7QMpbtOC3RIHtmwNBu3fZsFWJ",
                     -225622536
                  ),
                  var3 < 410 ? S.d("iH1KWUhKD/k=", 1231106056) : S.d("uT6NJQHa", -882867606),
                  var3,
                  var2.posX,
                  var2.posZ,
                  var2.posY,
                  var18.getSentYaw(),
                  var18.getSentPitch(),
                  var2.movementInput.moveForward,
                  var2.movementInput.moveStrafe,
                  wool(var2)
               )
            );
      }

      if (var3 == 405 || var3 == 475) {
         KeyBinding.setKeyBindState(var4.keyBindBack.getKeyCode(), false);
         KeyBinding.setKeyBindState(var4.keyBindForward.getKeyCode(), false);
         this.bridgeLog
            .append(
               String.format(
                  S.d("F2YWf4iv4S+tZrsaOkz0xGMcKdxc734eh6dfsVNtOCj0NwYVyaw6n3FolGqRvKa8UaKegTAa2HhrFbvB", 1045191733),
                  var3 == 405 ? S.d("POa4KznGXtE=", -1900381336) : S.d("nlV7flj4UbHYggQoUT0=", 1720832622),
                  this.woolBefore - wool(var2),
                  var2.posY < var9 - 0.5
               )
            );
         setMod(S.d("9D1cBqjCmzhkW/7pcWS6OA==", 879374552), false);
      }

      if (var3 == 480) {
         setOpt(S.d("YLX4tRB4q/rJY6Q8YUUu/g==", 953475465), S.d("8UK3a27xWfc=", 1500879019), S.d("b/eqSR2njxj3OQzbjDqu63Y+", 1700683090));

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("fpmrO1zY/0Zuzpb0b0HzXf5SJS6f8haA", 140727613)).toPath(),
               this.bridgeLog.toString().getBytes(S.d("NneFeW3PyXj+MA==", 2074600049))
            );
         } catch (IOException var14) {
         }

         var1.shutdown();
      }
   }

   private void placersWire(String var1, int var2) {
      int[] var3 = new int[]{j.placements(), j.sameLookAgain(), j.restored(), j.serverMisses(), j.turnedAfterPlacement()};
      this.placersLog
         .append(
            String.format(
               S.d(
                  "23HSvonnU6KdPnzyHEVz+W11vCrh4MxNk2lz42702ragmWCGH7qfsue9OTSNpQJyXdyEMn6n647fF1QsxdyVdH7RrxqISrTyNQO+esB4QznfSufIwa4a7v26d9/KUFQIwJn1+xMUCHHqh7fJiCY1kZ/DD1/rD4FPJOGMk5RhSnY5UhmcdjZM2WXss/o8/qsHXGUa4JLPCD9fyvZ5Tq7/ehZ9Znw5bhYVFDBnAaOAp3jlFIhPlZR9+7PcBhLCuG24/5/nYb+e7CSPMA==",
                  66228762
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
               Block var11 = var0.theWorld.getBlockState(new BlockPos(var8, var9, var10)).getBlock();
               if (var11 == Blocks.end_stone || var11 == Blocks.wool) {
                  var7++;
               }
            }
         }
      }

      return var7;
   }

   private void placersTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      var1.gameSettings.pauseOnLostFocus = false;
      var1.inGameHasFocus = true;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      Snowy var4 = Snowy.instance;
      int var5 = j.sameLookAgain();
      int var6 = j.restored();
      if (var3 > 20 && (var5 != this.placersSame || var6 != this.placersBack)) {
         this.placersLog
            .append(
               String.format(
                  S.d("YLiB9yJo5FVbN/FPfpgfh43/FKQG8oZKgxXwBqsHx44yfQ/tThQyFCnWQnkPHtwARqEw57p0qXbUsvX1DSYbC120jzyzXd9Y5RTkfWEVrk9TvxraMXQu4A==", -1756535766),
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
         var7 = this.clutchX = MathHelper.floor_double(var2.posX);
         var8 = this.clutchZ = MathHelper.floor_double(var2.posZ);
         var4.getClutchAssist().enabledProp().set(false);
         var4.getBedDefender().enabledProp().set(false);
         var4.getBlockIn().enabledProp().set(false);
         var4.getBedNuker().enabledProp().set(false);
         setMod(S.d("g6tJ2DTO+cjGTtcU0nuJNA==", -740289216), false);
         var2.sendChatMessage(S.d("fc15QaJ959Jb6cLq1lgx9VXwFOCo/w==", -826934515));
         var2.sendChatMessage(S.d("SU2wa6CwmazJ90c1QUO6AaCe", 1367532357));
         var2.sendChatMessage(
            String.format(
               S.d("ghYH7cSC+nvgKzEKT0+azYqH/wpphYs4nmKjHfKIRK6FGNhZ3TOQCETGNmFm+mETxkp67ZZV", 995071712),
               var7 - 8,
               Integer.valueOf(var9),
               var8 - 8,
               var7 + 48,
               var9 + 6,
               var8 + 8
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("CbNH37Fd1i5Lrq3Op3PqB4/IbqhJu011vpfaIKl62bK4yBaw+br7gNrw2tMwCEv2Kjbu/YFD+od0BQ==", -84852966),
               var7 - 8,
               var9 - 1,
               var8 - 8,
               var7 + 48,
               var9 - 1,
               var8 + 8
            )
         );
         var2.sendChatMessage(
            String.format(S.d("dtjGDUIQrmCQn8Ycq/xRTV9MZC6vp6jLrsX3oQXjkFEp/prXglnkK0kgpF08C9+7", 868873022), var7, Integer.valueOf(var9), var8)
         );
         var2.sendChatMessage(
            String.format(S.d("FQQQzYk3BWct2IGH4qHwFGIUZLen22yHiUQFkwsbR0el4XCceOAvDxdtFYjU2SV+", 1376182840), var7, Integer.valueOf(var9), var8 + 1)
         );
         var2.sendChatMessage(
            String.format(S.d("7KC/7IWb39kMHt2Ww0m+3mVK7GF/p22pn9qFy4ortEffPd2vG2X9xExl9agAad4UMx81dw==", -343978556), var7, Integer.valueOf(var9), var8 + 1)
         );
      }

      if (var3 == 25) {
         var2.sendChatMessage(
            S.d(
               "5tux+vcVu20QLTyEySMJtET6eEg21CUXlCSdwwd8U2k60WDa6xAXqWoea5qDJRTTc5mHSymOZtrE+cIAueIdELiKFEMJX2jfF9GhsLmQI8jj+42/K8GDCGK2ThafiCNwVJA=",
               677386364
            )
         );
         var2.sendChatMessage(
            S.d("mBuY3AFxgBdEODkb/BeHoMVLE07UzrzinFS69GQQ6weaSXkjQq908YOMLT4ildaop2jWlw/Hfuv5mu9ylN3RVcc9kQOed4LvVib+I2ph/CtxI/Ng8pzfOA==", 1896918465)
         );
         var4.getBedDefender().modeProp().set(S.d("c6yNxwC6EWXB9OKNs7Y=", 1024099072));
      }

      if (var3 == 29) {
         this.placersWire(S.d("btc0ggz9LI0aKA==", 1975017667), 0);
      }

      if (var3 == 30) {
         var4.getBedDefender().enabledProp().set(true);
         Recovered_1l.get().enabledProp().set(true);
      }

      if (var3 == 50) {
         try {
            Field var10 = Recovered_1l.class.getDeclaredField(S.d("Q8mSmB/KH+3rdTyq/+H5sw==", 1839052719));
            var10.setAccessible(true);
            this.placersLog
               .append(
                  String.format(
                     S.d(
                        "K1j4nbw0glv/+ST4MCvoIA6xqIYSpwSWkJyznOYEZb/O1JrRzNOZeNmISxYbA6KY/io0N01UBmlVxabYHUa7ROMTK4OIe1LD3QlqZY0wvK99ToowgYUMljScO3Mudx4tn1ZGfKnrdrM+yQi6/JFNgBt6fLoo7c9C",
                        424178815
                     ),
                     var10.get(Recovered_1l.get()),
                     var7,
                     Integer.valueOf(var9),
                     var8 + 1
                  )
               );
         } catch (Exception var13) {
            this.placersLog.append(S.d("Sq0Rt+VesUvT1BR4lcdT2+JNRDPt1La4xMMFC2z/F0K+9gLlLSQVkSD4", -1578348691)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 == 60) {
         this.placersLog.append(String.format(S.d("/HW1mu8PwxjEYAVOIGgYljZgcQWT8NmhVD0zlDXcxRvX7A==", -1082540583)));
         var2.sendChatMessage(
            String.format(S.d("TgRele7rOV6W5faDYwShpFT0v/gj07AXXijDhfme9MfvG8qIcWVpMws2/DYOFgE+mYrtlQ==", 1106004733), var7, var9 + 1, var8 + 2)
         );
      }

      if (var3 == 80) {
         this.placersLog.append(String.format(S.d("zD/jMlnbEJhq3oqKh9jRXtlJQkpRdft+gVG+ZyzT+fICnQ==", -827836894)));
         var2.sendChatMessage(
            String.format(S.d("K/GNebuLZxCbppN62fwUGtkovqaiyJ/I6p91IItYccUwcqOuV4H4RTmM9y2WU0SmGnncug==", -1038772456), var7, var9 + 1, var8 + 3)
         );
      }

      if (var3 == 110) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("nJrYj8HfeQ+pSl7/OJ8FtSikpCs7YY7slOl+hNHA1Z4Llp78YQyK4Q==", 1722118852), built(var1, var7 - 4, var9, var8 - 4, var7 + 4, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 115) {
         int var14 = var7 + 20;
         var2.sendChatMessage(
            String.format(S.d("QXWzp7ueU3FtCr3wARwtsVNh0kSNsM1yq5T6X7xw4xdeDkZy+i+stC2nN5neluTw", -2033520049), var14, Integer.valueOf(var9), var8)
         );
         var2.sendChatMessage(
            String.format(S.d("bPOWp1ct9KOSVjDsWtHNuNTBt7sL4eVXTd6YNPzn0jVn7QReU026QNcJDXn6H6PL", -444299029), var14, Integer.valueOf(var9), var8 + 1)
         );
         var2.sendChatMessage(
            String.format(S.d("Lad29r3MQZQqBAAz9uZHy8P0u5ATZh5vkBtBaceFwerIxX8THIFqoYB7hx+6A0IgLqA=", -2059986009), var14 + 3, Integer.valueOf(var9), var8 + 1)
         );
         var2.sendChatMessage(
            S.d(
               "h/b5JWT0SY0IopcQuWVTiN6qAKsP446sC2Hdwd2bOvNf7M+Oy8VFudZgq+TWPwz4VRnE8ScJsfbi+1oVoH8bWuMlR+szIXRLQFfWPir+DYMHX2b97DEn3j3ojwjpbPbZ/po=",
               147529209
            )
         );
         var2.sendChatMessage(
            S.d("WP2qgm73RnES0Te9sp2ZHn6zAppCoPoDirH58myEuqFtP2ppAZl0DmFLDzShXPVd39m8S5cbA09UmEsWWFrZCrjjhDeYNuxN4nT0mLgfdfYC4+RkD/8cSg==", 2098401047)
         );
         var4.getBedDefender().modeProp().set(S.d("lm8fV76v3ZGHKg==", 1975617218));
      }

      if (var3 == 124) {
         this.placersWire(S.d("AXLF+ojAXuEFjuFmcvk=", 1827519823), 0);
      }

      if (var3 == 125) {
         var4.getBedDefender().enabledProp().set(true);
      }

      if (var3 == 245) {
         var4.getBedDefender().enabledProp().set(false);
         this.placersWire(
            S.d("mkSuksDZ8e1MUpe7PPUsCuAmgfVI2q0gNZH37tLeHsDKWZo4", 1962146523), built(var1, var7 + 16, var9, var8 - 4, var7 + 24, var9 + 3, var8 + 5)
         );
      }

      if (var3 == 250) {
         int var15 = var7 + 38;
         var2.sendChatMessage(S.d("bfT0MkIgO5XEnQU/tZ1IWcCj", -1547686289));
         var2.sendChatMessage(
            String.format(
               S.d("LdUOaFI4b+xfmOEcBgTwMYFMXiD7H3yJHHHD7sUSXZOi0XxadiqPo4n7gXRKrnK1NWVjJZHPSqi28g==", -478292338),
               var15 + 2,
               Integer.valueOf(var9),
               var8,
               var15 + 2,
               var9 + 3,
               var8
            )
         );
         var2.sendChatMessage(
            String.format(S.d("SGvGQUVY4cmBHvSkyICGwpVGuZs2aYW//DJPf3tDCaZY6bMQtxR0pYd4vxx92qJw", -513348710), var15 + 0.8, Integer.valueOf(var9), var8 + 0.25)
         );
         var2.sendChatMessage(
            S.d("A4u9EYvB6l9ukT74aabmkeZb8iw2NE5VctF3fPbs+fXISZM/QPFIswo+PO0lPl3csOA0Gu8CTXIsbRe1aig5aCMOJN+xf5O/bfriVQwDENbRvxvsQqjwfw==", -140051158)
         );
      }

      if (var3 == 259) {
         this.placersWire(S.d("5MHb5tDjVts+JUY2Y9k=", -1387662974), 0);
      }

      if (var3 == 260) {
         var4.getBlockIn().enabledProp().set(true);
      }

      if (var3 == 320) {
         var4.getBlockIn().enabledProp().set(false);
         this.placersWire(S.d("GOn2LPSKIUfaOAewvAEDfQ==", 290748102), built(var1, var7 + 36, var9, var8 - 2, var7 + 40, var9 + 3, var8 + 2));
         int var16 = var7 + 60;
         var2.sendChatMessage(S.d("iXC6DNHDYEAwRhObrhCsk8NiX95UHA==", -875241878));
         var2.sendChatMessage(S.d("PYfBuoxJkVZvObxodiFOyYaN", -1857114183));
         var2.sendChatMessage(
            String.format(
               S.d("Uv/q5dfq+Y65sLxOsIDHTwFbo+MAXVkQxaPTltGdZIE3k5a0v8AZkpq+AJKPXhVjyo8IsTPA", -1794533333),
               var16 - 2,
               var9 - 1,
               var8 - 3,
               var16 + 40,
               var9 + 4,
               var8 + 3
            )
         );
         var2.sendChatMessage(
            String.format(
               S.d("d9FN3cBTBYuDvSKI1HrYBbDSUPaeSfcYF8GUv49NX1lFSo7ZWNB/KLqcUuSwjDyXL00JcTGnbENeMw==", -1101521592),
               var16 - 1,
               var9 - 1,
               var8 - 1,
               var16 + 1,
               var9 - 1,
               var8 + 1
            )
         );
         var2.sendChatMessage(
            String.format(S.d("5uc2suLLFmmy0EsjBU84QPW71NuzUXT7kQtj6w+Uj9NV/VfH+ETYtl1bBt6e0+Z15N04KQ==", -1577133251), var16, Integer.valueOf(var9), var8)
         );
         var2.sendChatMessage(
            S.d("BlvycNtuG6qorpWLB7etCWKI42j31BzX8L+AVpSOtlgYSpD+PjO/EfVyRLjv571Ne3sqUTl0KVI1nROB0Rfov6Hoa5cvKnIIwNPJYa8BCM5MzPt0wMjBdQ==", 1402063459)
         );
         g var11 = var4.getClutchAssist();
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
         var2.inventory.currentItem = 0;
      }

      if (var3 == 329) {
         this.placersWire(S.d("iUlJ1HBfqXdAGkgKwmk=", -912584229), 0);
      }

      if (var3 == 330) {
         var4.getClutchAssist().enabledProp().set(true);
      }

      if (var3 > 330 && var3 < 430) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), true);
      }

      if (var3 == 430) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), false);
         var4.getClutchAssist().enabledProp().set(false);
         int var17 = var7 + 60;
         this.placersWire(
            String.format(
               S.d(
                  "IuVU0Hy4etRepKnZW6YiHVXXMdcf8k1Er+iHBz0buz7973mKqCOnIpA+/zxidQbly916vmwgEHOItVNynIf1x9gzEIPsNjWyAn7rXs8HQFo9qg9FAajtBb6TvA80PYG9h5t9mND/aWuc8TCN",
                  281297001
               ),
               var2.posX - var17,
               var2.posY
            ),
            built(var1, var17 - 2, var9 - 3, var8 - 3, var17 + 40, var9 + 1, var8 + 3)
         );

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("0goTm6NeKCOQhBUhA18RUXAb6okXxg==", 943327921)).toPath(),
               this.placersLog.toString().getBytes(S.d("eEId4tgwlGizEg==", -1513442497))
            );
         } catch (IOException var12) {
         }

         var1.shutdown();
      }
   }

   private void fireballTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      var1.gameSettings.pauseOnLostFocus = false;
      var1.inGameHasFocus = true;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      Mod var4 = null;

      for (Mod var6 : Mods.all()) {
         if (S.d("pX828wD7KWXR8VJ5TW4Tv4BU7RZH4SmUKRc=", -440158018).equals(var6.name)) {
            var4 = var6;
         }
      }

      if (var4 != null) {
         if (var3 == 30) {
            for (Mod var23 : Mods.all()) {
               var23.enabledProp().set(false);
            }

            var2.sendChatMessage(S.d("aLpTMlxq1qXDeOBmri8AT7+4wRtw4g==", 1502420300));
            var2.sendChatMessage(S.d("UHQZsOX1OANvEv+V", 417047114));
            var2.sendChatMessage(S.d("NaUn+OX5AfaPimYQkUpMd4VyX8XrayiLzy9EMT2Ek1rZuMg3m/BHe8civp0MIcQ/dU4=", -1965465838));
            var2.sendChatMessage(S.d("KD5oeiYhgGB79UkuA1KZkmbKQ9nJHf3wgkdJ7+Kt15fbGYkIIpO1G1rSHb0zVxQ+bcxKFFpk", 2103909152));
            var2.sendChatMessage(S.d("JIFUJf6Jn+u+BsJK5awodZ1yKQjWctMulz0=", -1514582153));
         }

         if (var3 == 40 || var3 == 120) {
            setField(var4, S.d("b2whCflF3OE=", -100833677), var3 == 120);
            var4.enabledProp().set(true);
            var2.rotationYaw = 0.0F;
            var2.rotationPitch = 0.0F;
            var2.sendChatMessage(S.d("2kUqi9vOejI8HBL/o9MsvzxjtvEm+0ljgDYuXoGxZhR7sONiZuecKxJbvrFFKw==", -1504819963));
            this.fireballLog
               .append(
                  String.format(
                     S.d("YUUIwF+sb9j9NH4OMW3MPWGw13VUZSfm9HyMzruehQJ/ztvQM1lmSvbK", -1447790835),
                     var3 == 120 ? S.d("P/rwzg==", 2114244003) : S.d("hyL0pX2P", -1334196030)
                  )
               );
            this.fireballAttacks = TickActions.attacksSent();
         }

         if (var3 == 50 || var3 == 130) {
            var2.sendChatMessage(
               S.d(
                  "SobJq+E2wfrVICiwhCFhYHO44Q2v72hD+XZSbE35M5s82sL7FYPqrXhPZYpZJpLCiXeOSPt0M5OVcPyIwi1vAYeOkauxkyOeTmfl/fj8tx+m8D25UCm25lfHSk+wLT2F4FzwJsO9CFQ3+w==",
                  329537943
               )
            );
         }

         if (var3 > 50 && var3 < 115 || var3 > 130 && var3 < 195) {
            WorldServer var22 = var1.getIntegratedServer() == null ? null : var1.getIntegratedServer().worldServerForDimension(0);
            StringBuilder var24 = new StringBuilder();

            for (Entity var8 : var1.theWorld.loadedEntityList) {
               if (var8 instanceof EntityFireball) {
                  float var9 = var8.getCollisionBorderSize();
                  AxisAlignedBB var10 = var8.getEntityBoundingBox().expand(var9, var9, var9);
                  Vec3 var11 = var2.getPositionEyes(1.0F);
                  double var12 = Math.max(var10.minX, Math.min(var11.xCoord, var10.maxX)) - var11.xCoord;
                  double var14 = Math.max(var10.minY, Math.min(var11.yCoord, var10.maxY)) - var11.yCoord;
                  double var16 = Math.max(var10.minZ, Math.min(var11.zCoord, var10.maxZ)) - var11.zCoord;
                  Entity var18 = var22 == null ? null : var22.getEntityByID(var8.getEntityId());
                  boolean var19 = var18 instanceof EntityFireball && ((EntityFireball)var18).shootingEntity != null;
                  var24.append(
                     String.format(
                        S.d("CHwUMVbBB7iytaWFp/vrLE+RdHqWELq1ghK5vPnSjqf7vGYhI5OAk4wTTd3pUTG3MS4=", -1254241224),
                        var8.getEntityId(),
                        Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16),
                        var8.posZ - var2.posZ,
                        var19 ? S.d("wNkVnfc6PcOHwg3ANNzzQYErO/c=", 485908435) : ""
                     )
                  );
               }
            }

            int var25 = TickActions.attacksSent() - this.fireballAttacks;
            Object var26 = getField(var4, S.d("6grhRYLP84OyU0GW", -1315625344));
            RotationManager var27 = RotationManager.get();
            this.fireballLog
               .append(
                  String.format(
                     S.d(
                        "nST3q2tqtisjUXKWCj/gm5z2GCjYU8wqtNjqnWVdurSGgnZBO43oJS0eZbPsp+o1BpXGCpxuAREclkPXsi5Tx7wSYaPnvtuOpWdLxyK8vWl5oNX0wmq3qQ==", -1020574508
                     ),
                     var3,
                     var25,
                     var26 == null ? S.d("Ekw=", 676571165) : S.d("qxk=", -1802640729) + ((Entity)var26).getEntityId(),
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
                  new File(var1.mcDataDir, S.d("JX0oULDVgtO+uCxtW9M2+gnLRpVZ58rO", -1742869657)).toPath(),
                  this.fireballLog.toString().getBytes(S.d("qV0/Q4Q7q0DTJw==", 211961799))
               );
            } catch (IOException var20) {
            }

            var1.shutdown();
         }
      }
   }

   private void fisherTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      var1.gameSettings.pauseOnLostFocus = false;
      var1.inGameHasFocus = true;
      if (var3 >= 30 && var1.currentScreen != null) {
         var1.displayGuiScreen(null);
      }

      Snowy var4 = Snowy.instance;
      h var5 = var4.getDisplace();
      i var6 = var4.getFisherMan();
      if (var3 == 30) {
         for (Mod var8 : Mods.all()) {
            var8.enabledProp().set(false);
         }

         for (String var10 : new String[]{
            S.d("9MhbZrWRkYmXNXQawgpiYk8uSz+HmNQk", 2114916457),
            S.d("LH6N89glkAqHWaH4n41XW/nj78bxJqQTi6eVJQ==", -1740444687),
            S.d("yiD4tWEL3zJXHYiMf1rXTx4NWovtBxLr", -31089491),
            S.d("ocXATLHiXA6tFwXo6LY/FjKL53ULwA==", 1117226284)
         }) {
            try {
               Object var11 = var4.getClass().getMethod(var10).invoke(var4);
               ((Property)var11.getClass().getMethod(S.d("y28NGsO6fXE6Xp6pvZHiYJnD2PUM1g==", -1658507367)).invoke(var11)).set(false);
            } catch (Exception var14) {
            }
         }

         var2.sendChatMessage(S.d("Sy8z61o3J2i00LYyOVxKvwrmMTYv4Q==", 2070979720));
         setField(var5, S.d("uLa/++vv0wxw6pDPpak=", 1578176577), true);
         setText(var5, S.d("KvvlLX3+Ozw=", 44474729), S.d("VI/FG4/sD4c=", 1396090848));
         setField(var5, S.d("5El+EsccOP59wVV7nyapp9/ksJ86/L/r", 415558492), true);
         setField(var5, S.d("U8QEJpf0ZsH5Zw==", 618550356), true);
         setField(var5, S.d("aXpwr+R8D+RVR2Nf15q/+7wnQT/kOZvP", -1326649921), false);
         setText(var5, S.d("uJn/iXT/B07TA3No6m3kQrGm9PeCP/wmpXn8Rg==", 805744717), S.d("rTf66g==", -1038740022));
         setText(var5, S.d("FfRXmyW7bSPaqA==", 6490906), S.d("ak0=", 1605931708));
         setField(var6, S.d("LV70ifmO2cyOJKFcCG8=", 1176789037), true);
         setField(var6, S.d("OL54pE+i78d7ze0DipMehWxOHcY=", -1704730319), false);
         setField(var6, S.d("MpNxpsfLNYo2N1SbXJBydGjixn3ljw==", 388906705), false);
         setField(var6, S.d("weX1OiRI5equCe+Kpg3AnbRercG0kzJ2", 1792765428), false);
         setField(var6, S.d("MpCHBUgla5ACIH+uBgI5ZeCg4fo9uNc0kxaSznPV", 978504877), false);
      }

      if (var3 == 35) {
         var2.inventory.currentItem = 8;
         var2.inventory.mainInventory[8] = null;

         try {
            Field var17 = NetHandlerPlayClient.class.getDeclaredField(S.d("MuULqK3vDiVUm1E9WnY2+0gdSHGfsZoKDU8=", 989686213));
            var17.setAccessible(true);
            Map var21 = (Map)var17.get(var1.getNetHandler());
            GameProfile var24 = new GameProfile(UUID.randomUUID(), S.d("jnp2qrWLj3E=", -656084478));
            var21.put(var24.getId(), new NetworkPlayerInfo(var24));
            EntityOtherPlayerMP var26 = new EntityOtherPlayerMP(var1.theWorld, var24);
            var26.setPositionAndRotation(var2.posX, var2.posY, var2.posZ + 2.5, 0.0F, 0.0F);
            var1.theWorld.addEntityToWorld(-6000, var26);
         } catch (Exception var13) {
            this.fisherLog.append(S.d("LS+9j2Yxw3VSZAzOEh0+E4aPXTL/Fk9UIp7NSQ==", 1331795696)).append(var13).append(System.lineSeparator());
         }
      }

      if (var3 >= 36) {
         var2.rotationYaw = 0.0F;
         var2.rotationPitch = 15.0F;
      }

      if (var3 == 45) {
         this.fisherAttacks = TickActions.attacksSent();
         KeyBinding.onTick(var1.gameSettings.keyBindAttack.getKeyCode());
         this.fisherLog
            .append(
               String.format(
                  S.d("1qFIZEXTptCoQ1G3Y5jy0uhc5wVuIm8otYBDEoLDQqn8e3MU9D4KpqmnjPfFfBsgD1+conQhP/pXiQ==", 1084415172),
                  var1.objectMouseOver == null
                     ? S.d("McFvcpx9JZoBJ9XoD+g=", -1173407069)
                     : var1.objectMouseOver.typeOfHit
                        + (var1.objectMouseOver.entityHit != null ? S.d("z3s=", -1784614906) + var1.objectMouseOver.entityHit.getName() : "")
               )
            );
      }

      if (var3 >= 45 && var3 <= 52) {
         RotationManager var18 = RotationManager.get();
         Float var22 = j.lastForcedYaw();
         this.fisherLog
            .append(
               String.format(
                  S.d(
                     "tG6ckgCF6fw3T9gRDkX3XRJqeBTihceVkZYJLXm7G+QCkS9k9TiwqDS8rads1JOM31eRv8PxdgKBU9s5rmy+HuNNvvgiRzQLm4FrwFce7F9kNvoxa+5kNo+gGiYG+2njQ2iTBJcmIrU=",
                     -606363
                  ),
                  var3,
                  getField(var5, S.d("d8H0W4kY/8n7Rg==", -402917553)),
                  TickActions.attacksSent() - this.fisherAttacks,
                  var18.getSentYaw(),
                  var22 == null ? S.d("lBo=", -512111836) : String.format(S.d("/g8JfbLnngg=", -313679413), var22)
               )
            );
      }

      if (var3 == 60) {
         try {
            Field var19 = GuiNewChat.class.getDeclaredField(S.d("4eukLWHwvUDhDrXN1jG2zFd0", -750460248));
            var19.setAccessible(true);
            List var23 = (List)var19.get(var1.ingameGUI.getChatGUI());
            this.fisherLog.append(S.d("E2/FAFjKTfV31w==", 16707453)).append(System.lineSeparator());

            for (int var25 = Math.min(var23.size(), 8) - 1; var25 >= 0; var25--) {
               this.fisherLog
                  .append(S.d("mRh+5Q==", 33684853))
                  .append(((ChatLine)var23.get(var25)).getChatComponent().getUnformattedText().replaceAll(S.d("NDI05Q==", 1433856727), ""))
                  .append(System.lineSeparator());
            }
         } catch (Exception var15) {
            this.fisherLog.append(S.d("UOHGEKqrZp+jWbNejS+dtd61bpIgK6wl41ZaPLKlATR38e98", -1890977695)).append(var15).append(System.lineSeparator());
         }

         setField(var5, S.d("pSQs8dPR7n36mw==", 1174459244), false);

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("HxLbqeLVBi4Z8FgbqzzFxPqKGRA=", -2047708569)).toPath(),
               this.fisherLog.toString().getBytes(S.d("vocGTnYj8qPPvg==", -1732619635))
            );
         } catch (IOException var12) {
         }

         var1.shutdown();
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
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 == 20) {
         this.clutchX = MathHelper.floor_double(var2.posX);
         this.clutchZ = MathHelper.floor_double(var2.posZ);
         this.nukerY = MathHelper.floor_double(var2.posY);
         var2.sendChatMessage(S.d("A2hm42h/rdfPmGP/sHSOg2pP2HUq7A==", 1514774142));
         var2.sendChatMessage(S.d("OULR903nI+e/sQaUJKMH8mHU", 1435599124));
         var2.sendChatMessage(S.d("6xsocv1USdavJLy6M1cGoD3wrMRr5ha5FoUDC7alnMkxFeKDFz5w964BMIfZhQaF", -2141337981));
         var2.sendChatMessage(S.d("QeJoPQh4pkL93aDQrkiIw23I7CWKdwuRP0k4zIvN5HKnLUFjSsFrOnCVIyWa1VuddOR2fQ==", -11862609));
         var2.sendChatMessage(
            String.format(
               S.d("ENNUWwD6domzckt27hKDG+PNv/6tA9ObxCsVhQjDeksyWdS+ib26Lo+k/vFA59KL25FMfkhZK434nq2JmjhVhF20", 182120043),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.sendChatMessage(
            String.format(S.d("cXxc5d5NGCZSwlL4RltaPtLzX0rU8BjrIFnVbZBKyHWz6SJRlrAYxbyu/GE89N6L", -639883933), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.sendChatMessage(
            String.format(S.d("jVgao6ecF21CL2T48Y95n8X1jb1/K4+i/GHYUKwo40yz1ZaMHF8Qa3UIuWjITg+S", -1868624799), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 38) {
         var2.inventory.currentItem = 0;
         Recovered_14 var4 = Snowy.instance.getBedNuker();
         var4.modeProp().set(S.d("CqBFItZeNXs=", 939342884));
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
                  if (var1.theWorld.getBlockState(new BlockPos(var6, var7, var8)).getBlock() == Blocks.end_stone) {
                     var5++;
                  }
               }
            }
         }

         String var12 = S.d("QB8=", 1809969535);

         try {
            EntityPlayerMP var14 = var1.getIntegratedServer().getConfigurationManager().getPlayerByUUID(var2.getUniqueID());
            var12 = var14.getHeldItem() == null ? S.d("FAM=", -1955722838) : var14.getHeldItem().getDisplayName();
         } catch (Exception var10) {
            var12 = S.d("EIPEA7vRVyY=", -1112074183) + var10;
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "rtq8cbFhgloxXxIMOgSanBBtZ/N90iqZHqTsUqBrg7TprJDqPtX9zpcKTxlfzt6xUhhECjJ2+S+AODeNZxk6q7g/uDt0dco8kUBA7UFRfh2tABvrtIJdQaQ6qnN0ikBC",
                     -1789481222
                  ),
                  var3,
                  var1.theWorld.getBlockState(var11).getBlock().getLocalizedName(),
                  var5,
                  var2.getHeldItem() == null ? S.d("+Q0=", 1111976121) : var2.getHeldItem().getDisplayName(),
                  var12
               )
            );
      }

      if (var3 == 236) {
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("AtaR8IaH0QM01tXICkwePL830+/O16DjCGi06w==", -271428809), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("TCIhq+v72S6e76PTAguBKw==", 1878683834)).toPath(),
               this.clutchLog.toString().getBytes(S.d("UKR+VS61xoKJyA==", 2121026221))
            );
         } catch (IOException var9) {
         }
      }

      if (var3 == 320) {
         var1.shutdown();
      }
   }

   private void demoTest(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      int var3 = this.ticks;
      if (var3 == 15) {
         this.clutchX = MathHelper.floor_double(var2.posX);
         this.clutchZ = MathHelper.floor_double(var2.posZ);
         var2.sendChatMessage(S.d("5VJpqwejgsG80AI6B7R+g8uLGJfplg==", -533144661));
         var2.sendChatMessage(S.d("XBZTw4lV7HZk249Ck90CTyGJ", -97019582));
         var2.sendChatMessage(S.d("ftb2QjjjVjlBHxSsErGQiVFhL4DqGqKtAFfXy3gb6T0=", -2106787558));
         var2.sendChatMessage(
            String.format(
               S.d("gQ5md8ak2duddUaHyLn+r+bzPA8g3a6+URZQa40sZwXZLE5BkX62RJ2uwSpP3n79kWDp1LHUUzU=", 1344780713),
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
         var2.sendChatMessage(S.d("vXSLdtV/z3HLGzIOvl20i46AMmsGeYzMqZ2KXHnZjyc=", -1343872331));
         var2.sendChatMessage(
            String.format(S.d("teIo6o4YMbBw6sjqPpL7cnONiYRViarHIbfr7CNb3wyb3cFrTW0aVbHqWlTvg+GOX1s=", -398559988), this.clutchX + 1, this.clutchZ)
         );
      }

      if (var3 >= 48 && var3 <= 95) {
         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "HmeYBYCwwNYVS0mJZXODmostHTkvXCLBG9T6WbmogjvOzzb7jdYohzkL6XW8llk6YDII4vKfvi2zaQgWzxOvUTml9u1/daMWHL58ohiIIpo1trJOfFiPLfiwJu9G07r0uy+Qddnx3aL3dpQQt3dULz5Pdiw=",
                     -177887123
                  ),
                  var3,
                  var2.posY,
                  var2.motionY,
                  var2.onGround,
                  var2.getHeldItem() == null ? S.d("FME=", 1562501901) : var2.getHeldItem().getDisplayName(),
                  g.placedThisTick()
               )
            );
      }

      if (var3 == 96 && !this.demoShotA) {
         this.demoShotA = true;
         int var4 = 0;

         for (int var5 = this.clutchX; var5 <= this.clutchX + 3; var5++) {
            for (int var6 = 5; var6 <= 48; var6++) {
               for (int var7 = this.clutchZ - 3; var7 <= this.clutchZ + 3; var7++) {
                  if (var1.theWorld.getBlockState(new BlockPos(var5, var6, var7)).getBlock() == Blocks.wool) {
                     var4++;
                  }
               }
            }
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "E9ewZiur0jqUpqeKsNiw7PGa8DRKIh6didzWE/h9WxjzQctim36R2FPENjbrwik9lTuO7ADg1QQ701vbF7rTYJIBTgC88aqiyWRrCllmWMlsew0eHV82lpWOAAGX3svufQtEUIqbvtNC/HyEdrsTqUD42KoYJA==",
                     -1387208586
                  ),
                  var4,
                  var2.posY,
                  var2.onGround
               )
            );
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("zmYdUixkK8ZXXLrEOIiWML+HNEE3E6mS0GBMp5Yy8oE=", 358510661), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );
      }

      if (var3 == 110) {
         Snowy.instance.getClutchAssist().enabledProp().set(false);
         this.clutchX += 40;
         var2.sendChatMessage(S.d("SpERKQfp/QbzN6Yhk2/YFB4H", 451273274));
         var2.sendChatMessage(S.d("hvSa0TuVGG6I67Q1GHFNDzdTsbVLVDWPWh3sYC+NwFdRRvN9D31DreyOBl2+XIjU", 1222154673));
         var2.sendChatMessage(S.d("46kRJ+Fe9kq6QEdUrdcO9AlWwo+g/R6uLL3mUVjS31MNefCEMqoC/HqKO9J/ibfUnDiv1g==", 1192599168));
         var2.sendChatMessage(String.format(S.d("L9V2JZq0HS+hzMvp2zgC8wDhk8u7I59XmTVU1DntBdm3eQQR5ZfWkgthvVwg0A==", -297732691), this.clutchX, this.clutchZ));
         var2.sendChatMessage(String.format(S.d("3T7n0eGrWXZIRJmD2W4kLR/U9H3+V4MH1CNett7WZwcaR9PNvHoBMgQsjx7MEBGH", -139115445), this.clutchX, this.clutchZ));
      }

      if (var3 == 130) {
         this.nukerY = 5;
         var2.sendChatMessage(
            String.format(
               S.d("yHTOQ3rza0hrlDp4kdVYHDF+7JScAMpKEPJWYBG5xMSsZfOrMMSjdgmtE/6LuhrtJ0BTy8GcB4E2Ch7HuODTKUvd", -220088470),
               this.clutchX + 2,
               this.nukerY,
               this.clutchZ - 1,
               this.clutchX + 4,
               this.nukerY + 1,
               this.clutchZ + 2
            )
         );
         var2.sendChatMessage(
            String.format(S.d("D/7UGpaY/jmzHSU1YKKM0SVKYgZTficSyTkQfmcLoA0Ku39pqeDxLZ4KzM99xmss", -2007137974), this.clutchX + 3, this.nukerY, this.clutchZ)
         );
         var2.sendChatMessage(
            String.format(S.d("8SfnUZLxl7Pw4zZu0zrjqQuMdoHs8emR6f9UWARKHY8rWEY3zCLlCDZ4p6YGccUw", 1900554238), this.clutchX + 3, this.nukerY, this.clutchZ + 1)
         );
      }

      if (var3 == 145) {
         var2.inventory.currentItem = 0;
         Recovered_14 var11 = Snowy.instance.getBedNuker();
         var11.modeProp().set(S.d("1k2IcCmH8Gw=", -200540731));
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
                  if (var1.theWorld.getBlockState(new BlockPos(var14, var17, var8)).getBlock() == Blocks.end_stone) {
                     var13++;
                  }
               }
            }
         }

         String var15 = S.d("Gc0=", 1478371468);

         try {
            EntityPlayerMP var18 = var1.getIntegratedServer().getConfigurationManager().getPlayerByUUID(var2.getUniqueID());
            var15 = var18.getHeldItem() == null ? S.d("tDY=", -308099222) : var18.getHeldItem().getDisplayName();
         } catch (Exception var10) {
            var15 = S.d("655zdeV2", -1401830647);
         }

         this.clutchLog
            .append(
               String.format(
                  S.d(
                     "z66u3ROG3bB5QFDvqfGrQqk1CukN3dwTwHXgFaz28oc3UdfQY/d6Dh/7Dhh4OPLO4rF/wrWDdkeH73mdtjEeI8c+zDluk+X+79uUYqtTtkM0rfPoC3QXzOJmxL6l5+KTi7qUEXlqJLeISg==",
                     279118711
                  ),
                  var3,
                  var1.theWorld.getBlockState(var12).getBlock().getLocalizedName(),
                  var13,
                  var2.getHeldItem() == null ? S.d("D+A=", -820794449) : var2.getHeldItem().getDisplayName(),
                  var15
               )
            );
      }

      if (var3 == 292 && !this.demoShotB) {
         this.demoShotB = true;
         ScreenShotHelper.saveScreenshot(
            var1.mcDataDir, S.d("6qYDkx1+I90Lvt+KUG/Pkv2ddINyFPXCvYReJA==", 2044823555), var1.displayWidth, var1.displayHeight, var1.getFramebuffer()
         );

         try {
            Files.write(
               new File(var1.mcDataDir, S.d("GSadC8BcR1UWaMuso2XZqg==", -1188795617)).toPath(),
               this.clutchLog.toString().getBytes(S.d("dfDIidkAnUW0mQ==", 2057483638))
            );
         } catch (IOException var9) {
         }
      }
   }

   public static boolean wanted() {
      return System.getProperty(S.d("m0Q9KU1n9KS53G61N/y850C5PH4=", 1773947318)) != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.getMinecraft();
         this.ticks++;
         if (var2.thePlayer != null && var2.thePlayer.getHealth() <= 0.0F) {
            var2.thePlayer.respawnPlayer();
            var2.displayGuiScreen(null);
         }

         if (System.getProperty(S.d("ubsDzXVnxK1U28ASPAjM/yU7yPlj65JrzHf2wulS", -579771269)) != null && this.ticks == 60) {
            StringBuilder var26 = new StringBuilder();

            for (Tab var31 : ClickGui.allTabs()) {
               if (!var31.aggregate) {
                  for (Tab.Module var37 : var31.modules) {
                     var26.append(var31.title).append(S.d("Z/XgHEm7", -965210446)).append(var37.name).append('\n');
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
                              ? S.d("mn8aCKDmfTONvGRQCOD0TnZ5tBVhTiTRETXp4V62", 794675689)
                              : (
                                 var13
                                    ? S.d("l23dGnRFkQphAsvuWQMwmRws", -293156340) + var45.title + S.d("8kDaUw==", 173810033)
                                    : S.d("nBswOQzk", -1469039045) + var45.title + S.d("ghkc3Q==", 558862624)
                              )
                        );

                        for (Setting var15 : var45.settings) {
                           var26.append(S.d("7Ya8Y1emOI8=", 607364913)).append(var15.label);
                           if (var15 instanceof Setting.Mode) {
                              Setting.Mode var16 = (Setting.Mode)var15;
                              var26.append(S.d("q3vzCSuG", -422552850)).append(String.join(S.d("ztBvNTpe", 413769309), var16.options())).append('}');
                              StringBuilder var17 = new StringBuilder();
                              int var18 = 0;

                              for (String var22 : var16.options()) {
                                 if (var16.optionTip(var22) == null) {
                                    var17.append(var22).append(';');
                                 } else {
                                    var18++;
                                 }
                              }

                              var26.append(S.d("mGpyr+ohQoeBC02vGDw=", 129099499))
                                 .append(var18)
                                 .append(S.d("E2hsJhP7Y7pNTi3G4PDVrGf8", 1022248820))
                                 .append(var17)
                                 .append(S.d("cP+V0N29CXzU/g==", -594622502))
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
                  new File(var2.mcDataDir, S.d("xao8sawx+4hq1YL+AfruB6pN3pMIiw==", -1184245687)).toPath(),
                  var26.toString().getBytes(S.d("g8SvWIF/LRMHrQ==", 1383097641))
               );
            } catch (IOException var23) {
            }

            var2.shutdown();
         } else if (!this.worldStarted) {
            if (var2.currentScreen instanceof GuiMainMenu && this.ticks > 40) {
               this.worldStarted = true;
               WorldSettings var25 = new WorldSettings(0L, GameType.CREATIVE, false, false, WorldType.FLAT);
               var25.enableCommands();
               var2.launchIntegratedServer(S.d("tmvtxnrrwL3O+htB+1XL6CyNAYM=", 750419457), S.d("OUD6r6rGOcDmCFamRaLiSgXwMp8=", 1864614064), var25);
               this.ticks = 0;
            }
         } else if (var2.thePlayer == null) {
            this.ticks = 0;
         } else if (System.getProperty(S.d("XLtQ8cVXd4KfD+0FZtqQE0/IeFs=", 18066532)) != null) {
            this.profTick(var2);
         } else if (System.getProperty(S.d("zzpArCfsLNvWZAZ0Tch9EujDCRZqL20FEc5ONZ9ZaGOzVfp6jFqQbpOR", 444836767)) != null) {
            if (this.ticks == 20) {
               var2.displayGuiScreen(new RenderTest());
            } else if (this.ticks >= 30) {
               ScreenShotHelper.saveScreenshot(
                  var2.mcDataDir,
                  S.d("fgJ48lIvCsBIKxObjmfotOWhm26fZG6cMbL+nHMsW1WaG8Y5zuwveA==", 306878494),
                  var2.displayWidth,
                  var2.displayHeight,
                  var2.getFramebuffer()
               );
               var2.shutdown();
            }
         } else if (System.getProperty(S.d("O/UTTBPKhSgmurkyWm+VEZ0jaerJDqlNUOeiTrA/+kk=", 1638268277)) != null) {
            if (this.ticks <= 110) {
               this.clutchTest(var2);
            } else if (this.batch.tick(var2, this.ticks - 110)) {
               this.batch.write(var2);
               var2.shutdown();
            }
         } else if (System.getProperty(S.d("VbYnmmjIeueGbeHG6uCoNB2qifqU4GsgKlaUssToICjgHw==", 1610025767)) != null) {
            this.clutchTest(var2);
         } else if (System.getProperty(S.d("58mPw8HDsVgqHaJHuWGWfm6Z4mhyEWsDBKOSXc9Pdkw=", -602353398)) != null) {
            this.nukerTest(var2);
         } else if (System.getProperty(S.d("3daYpoJwJZkfcV0CBiTDgWrj7n+lDGC/lbYeKuh7JkREzjnCiLSFtQ==", 2144500401)) != null) {
            this.bedplatesTest(var2);
         } else if (System.getProperty(S.d("8uk+Sn6DiGvY3wyyIarDNQrnUFhzu2/e8IFrb+A+Pzc=", 315539173)) != null) {
            this.timerTick(var2);
         } else if (System.getProperty(S.d("4Oq5eOPkuzafyDcBL32EZltSZ44+FJLcH5tlXaXJxjuWc2Xeseg=", 1066358855)) != null) {
            this.bedBreakTest(var2);
         } else if (System.getProperty(S.d("SdWmeBA9hCK+RFm19pOBoCyMJCpEx0nlXkj++L7+w3L/iq5ChE0=", 831934838)) != null) {
            this.autoToolTest(var2);
         } else if (System.getProperty(S.d("lF6LW+Znr+c4XKtW9i9fxoF5KdWFvYBfCd9f9lFnXYR5hg==", 397448197)) != null) {
            this.configTest(var2);
         } else if (System.getProperty(S.d("7L+3melGxExCGPyr9GJ1KdXGDJZ7YJDcXL2PbOJymvVYTytQ", -758196497)) != null) {
            this.modeTipTest(var2);
         } else if (System.getProperty(S.d("rp2Z3FtqFbtCv0FqtIvpo35pBlFt9Sw+zvONFG6ZN+WGfWd3pfc=", 1455438869)) != null) {
            this.dropdownTest(var2);
         } else if (System.getProperty(S.d("vkmog/VF0BquLYPw89ETp8R/Vk5x1UE8Zzioid/uFdUAZZmcFZWcHg==", 366022096)) != null) {
            this.antiPearlTest(var2);
         } else if (System.getProperty(S.d("c7hTp7918EqDnX6JXKcKcpsB/4jD+h/XIaFJpypr", 1326294477)) != null) {
            this.againstWallTest(var2);
         } else if (System.getProperty(S.d("4SfpynAky5A9dp9NWnTE4VcvAcVaAzBw4o1o94fcZPaNzhdU", 75973732)) != null) {
            this.velocityHoldTest(var2);
         } else if (System.getProperty(S.d("oK3TDPIKWuNU/knQ/CYzhvPu3vuCC/4fmNFlYX8M9yG3ZA==", 1287890726)) != null) {
            this.batch2Test(var2);
         } else if (System.getProperty(S.d("MoAOMd2/KfSdxloyQofENWAk91VHIkPSQqA5NB7V9Xc=", -1378275142)) != null) {
            this.viewClipTest(var2);
         } else if (System.getProperty(S.d("xzATZ4iqIfqhxK4RRPzNgEQKsruGi1eh+FZUeg==", 991996776)) != null) {
            this.licenceTest(var2);
         } else if (System.getProperty(S.d("VRP4METViZnyW5yGZqcCrLg+SMEw67xB1Gu9onxv1nY=", -1023191574)) != null) {
            this.bedWarsGuiTest(var2);
         } else if (System.getProperty(S.d("Lee+rbQO2S6W6DMEYxOXNs+/X+WDCEd5K8I4XsNlMNmqPg==", -1165890506)) != null) {
            this.clickTest(var2);
         } else if (System.getProperty(S.d("3YD1DfkyR8T2j74TELslvHgXZkvz9GVLU8Zs+lYg8ug+yFAb", -1729098594)) != null) {
            this.visualsTest(var2);
         } else if (System.getProperty(S.d("0nBoQfqPyW4c3xw5m31F0mdwrfuSyOcHi+m2s2BfCGb66H+hpJE=", -1798021018)) != null) {
            this.bridgingTest(var2);
         } else if (System.getProperty(S.d("1b3u1TQNhCqPhXitcpumv1BugWrI4b6pmTEsbZ4ihpscmkAS", -1619163082)) != null) {
            this.placersTest(var2);
         } else if (System.getProperty(S.d("saboPafTYRcWmKiuccOUn0LMR67odcCfEPew+gvLDAlRVgouuNA=", 1647776841)) != null) {
            this.fireballTest(var2);
         } else if (System.getProperty(S.d("VRpn68jWY8kXNmhyfQHIJJ0Mx2400tF1gruv0aY1DuKhbg==", -189446395)) != null) {
            this.fisherTest(var2);
         } else if (System.getProperty(S.d("yU/7VrIvGrgVaI6zetoFPPizEBNSj8xN0+UhNfNV", -564122806)) != null) {
            this.swapTest(var2);
         } else if (System.getProperty(S.d("hDiGVAWn/w6lVyQ7CAb21nUHvk4i5o5Kmc1qy4Rj", 1796707193)) != null) {
            this.demoTest(var2);
         } else if (this.page == -1 && this.ticks < 80) {
            String var24 = System.getProperty(S.d("cULYYG5CpXRP8TjKz7AhTuVVu53zzXTE0MsryZOG", 1842794770));
            if (var24 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().guiFontProp().set(var24);
               Snowy.instance.getGuiConfig().listFontProp().set(var24);
               Snowy.instance.getGuiConfig().noticeFontProp().set(var24);
            }

            String var27 = System.getProperty(S.d("JGEg3klfpKJ84N4cujZWjksrIwtBX0CcxcZwXQ==", -441785047));
            if (var27 != null && this.ticks == 1) {
               for (Tab var33 : ClickGui.allTabs()) {
                  for (Tab.Module var38 : var33.modules) {
                     for (Tab.Section var10 : var38.sections) {
                        for (Setting var12 : var10.settings) {
                           if (var12 instanceof Setting.Mode
                              && S.d("4N7tNAHRX0F6vx6ogHMkzx9T9kdpxsuM", 389968017).equals(((Setting.Mode)var12).property().getName())) {
                              ((Setting.Mode)var12).choose(var27);
                           }
                        }
                     }
                  }
               }
            }

            String var30 = System.getProperty(S.d("XuyifeeAdrJTKoSDRtDEvszEbClSqtczk/cN0XkcZw4=", 620846107));
            if (var30 != null && this.ticks == 1) {
               Snowy.instance.getGuiConfig().themeProp().set(var30);
            }

            if (System.getProperty(S.d("31r4rXyLUvuoxgZBLzM6EfgAAWm9o9Yhj8HEXe6/jpqajg==", -808275559)) != null && this.ticks == 1) {
               Recovered_1l var34 = Snowy.instance.getBedESP();
               var34.panelProp().set(true);
               var34.themeColourProp().set(false);
               var34.bedFillProp().set(true);
               var34.bedOutlineProp().set(true);
            }
         } else {
            String[][] var3 = this.pages();
            int var4 = Integer.getInteger(S.d("HEg9h6Je73KYWe9JgaFRyh8KyW/Fy8gUbgPXFfijhMFJQw==", -1642787384), 0);
            boolean var5 = var4 > 0 && this.page >= 0 && var3[this.page].length > 2 && S.d("Ugc2zG/s", 956731891).equals(var3[this.page][2]);
            if (var5 && this.ticks >= 10 && (this.ticks - 10) % 3 == 0 && (this.ticks - 10) / 3 < var4) {
               ScreenShotHelper.saveScreenshot(
                  var2.mcDataDir,
                  String.format(S.d("vfZhe5V2HH24DLtAkyrw7zScCvt/Pu9NxN69yA==", 1230092966), (this.ticks - 10) / 3),
                  var2.displayWidth,
                  var2.displayHeight,
                  var2.getFramebuffer()
               );
            }

            if (this.page >= 0 && this.ticks == 25) {
               String var6 = var3[this.page].length > 2
                  ? String.format(
                     S.d("B6f3x8a10yH8CURMXaEHWODqmMohd/0W72E3AFeKm1MkAPmy", -2047050473),
                     this.page,
                     var3[this.page][1].replaceAll(S.d("b8JLZWRKJwUy+APKiiX6YMjqF/zsq1vO", -1204579270), ""),
                     var3[this.page][2]
                  )
                  : S.d("G/QpcszVQqbdD9y3iGj2YsZAXJ8=", -481223192) + this.page + S.d("C5r06kRJ67Q=", 1234128644);
               ScreenShotHelper.saveScreenshot(var2.mcDataDir, var6, var2.displayWidth, var2.displayHeight, var2.getFramebuffer());
            }

            if (this.page == -1 || this.ticks >= (var5 ? 12 + var4 * 3 : 30)) {
               this.page++;
               this.ticks = 0;
               if (this.page >= var3.length) {
                  var2.shutdown();
                  return;
               }

               if (S.d("LduOT1vhLfs5rw==", -1518807004).equals(var3[this.page][0])) {
                  var2.displayGuiScreen(new GuiScreen() {
                     public void drawScreen(int var1, int var2x, float var3x) {
                        drawRect(0, 0, this.width, this.height, -15330768);
                        FontRenderer var4x = Snowy.instance.getGuiConfig().guiFont();
                        String[] var5x = Draw.iconModules();
                        byte var6 = 6;
                        int var7 = this.width / var6;
                        byte var8 = 34;

                        for (int var9 = 0; var9 < var5x.length; var9++) {
                           int var10 = var9 % var6 * var7 + 10;
                           int var11 = var9 / var6 * var8 + 8;
                           Draw.icon(Draw.moduleIcon(var5x[var9]), var10, var11, 18.0F, -34120);
                           var4x.drawString(var5x[var9], var10 + 24, var11 + 5, -1);
                        }
                     }
                  });
                  return;
               }

               if (S.d("5mKp95ryju6Hc8s4yCPNW4wW", -1038049082).equals(var3[this.page][0])) {
                  var2.displayGuiScreen(new BedPanelEditor(null));
                  return;
               }

               if (S.d("RgKXTjSc", -97455251).equals(var3[this.page][0])) {
                  var2.displayGuiScreen(null);

                  for (Tab var7 : ClickGui.allTabs()) {
                     for (Tab.Module var9 : var7.modules) {
                        if (S.d("WCOHGloZNMwEid3yuAhPCRoE65wpEj3R", -854142227).equals(var9.name) && var9.setter != null) {
                           var9.setter.set(!var9.getter.get());
                        }
                     }
                  }

                  Snowy.instance.getAnticheat().samplePopup();
                  return;
               }

               ModernGui.showPage(var3[this.page][0], var3[this.page][1]);
               if (var3[this.page].length > 2) {
                  if (S.d("WpSmArGp", 1330944019).equals(var3[this.page][2])) {
                     ModernGui.scrollToEnd(var3[this.page][1]);
                  } else {
                     ModernGui.scrollToTop(var3[this.page][1]);
                  }
               }

               if (S.d("/zkxkIAb", 578882096).equals(var3[this.page][1])
                  && System.getProperty(S.d("11ZGogPiPpnHhSm/RLEzJm2xCEIbjVEWkPTbCj5gcpVClg==", 1647599111)) == null) {
                  ModernGui.scrollToEnd(S.d("hujAgDLH", 141533082));
               }

               if (S.d("eKj9V9ZU4w6sPaklLyd0SYI2aaQZ5Q==", 697395356).equals(var3[this.page][1])) {
                  ModernGui.menuToOpen = S.d("VIfLXyL9xn7Xo2hZ", -353880938);
               }

               var2.displayGuiScreen(new ModernGui());
               Mouse.setCursorPosition(var2.displayWidth - 4, var2.displayHeight - 4);
            }
         }
      }
   }
}
