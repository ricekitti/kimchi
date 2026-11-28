package com.snowy.script;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.ClientDisconnectEvent;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.EventBus;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Conditions;
import com.snowy.util.GlSave;
import com.snowy.util.InboundPackets;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import org.apache.logging.log4j.LogManager;

public final class ScriptManager {
   public static final String CAT = S.d("LpxtEmHZB93BYnTu+7k=", 971020586);
   private static final String DATA_CAT = S.d("MNwqVZKoWj7TFVcwmGYrSojdalAT4w==", -1964192683);
   private static ScriptManager instance;
   private static final String IMPORTS = S.d(
      "i4q2zjq72VV/wuPSpqW80bri23udDXr2xm46hJHYTQsEKfgOaHb/1HyfiFhlVmuPtKKhYgIsyi05/xYKRL54jiFFoZegBJnh/IQAGkXqV2aNhDOkojazJ9uzbxLizZCGcNr8HB48eMuEPyCuEGtiFHYmQZDWlYKwbv9TND24DSLcGSIPO5gqf2hDm6hkZnvxbTuvyDFfrOoQVqIMYk9eD10OtM5va0az4ZUz2ioMULCTXbfYhdO5rvY8lLBDBt7l4Z7c2FRWPAbrgkgF8fe2n+fgbPeVNhku+D4UgvEVidM+DpdlWquUF58gD8OSfXqgPTOkw9v06gZV9A0EzNBPaJnbm1KfWHTM7RUl3PBjNxRBEWr5siuzO5qj++1f+6w2PZ+HYyUNQFbR8yl5G4umkQJ0/Gb8BYTe+lqqNtcwJkPmpvSITwNizMMkIrWTF6wk9+IRntLID9xw6RxcS1OcK1VP",
      1175194355
   );
   static boolean sendingNoEvent;
   private final Configuration configuration;
   private final LinkedHashMap<String, Script> scripts = new LinkedHashMap<>();
   private int classCounter;
   private final Map<String, Script> byExactName = new ConcurrentHashMap<>();
   private static final List<String> unseen = new ArrayList<>();

   public static boolean isSendingNoEvent() {
      return sendingNoEvent;
   }

   public ScriptManager(Configuration var1) {
      instance = this;
      this.configuration = var1;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            ScriptManager.this.onPacketReceived(var1);
         }
      });
   }

   public static ScriptManager get() {
      return instance;
   }

   public File folder() {
      return new File(Minecraft.m_20213497().f_25803373, S.d("huyHkypFOKwua5G7", 74700292) + File.separator + S.d("afbvYQigYRWImYbWGk0=", 1720446741));
   }

   public List<Script> scripts() {
      return new ArrayList<>(this.scripts.values());
   }

   List<String> names() {
      ArrayList var1 = new ArrayList();

      for (Script var3 : this.scripts.values()) {
         var1.add(var3.name);
      }

      return var1;
   }

   Script script(String var1) {
      if (var1 == null) {
         return null;
      }

      Script var2 = this.byExactName.get(var1);
      if (var2 == null) {
         var2 = this.scripts.get(var1.toLowerCase());
         if (var2 != null) {
            this.byExactName.put(var1, var2);
         }
      }

      return var2;
   }

   public int[] reload() {
      for (Script var2 : this.scripts.values()) {
         if (var2.isEnabled()) {
            this.call(var2, S.d("Gy/yj6O9NCUSEUrvDd+MQzt/", 1980941593));
         }
      }

      this.scripts.clear();
      this.byExactName.clear();
      File var10 = this.folder();
      if (!var10.isDirectory() && !var10.mkdirs()) {
         message(S.d("AVTuD5vmprp5nuON0iTsDQMu6PtJbnhbvudI0m9yDPkxPbgEdUF73DeGZklDrQfER9v7dTGIr7PB//PrQnLsi0JS2jh5qInwJOM=", -1993769598) + var10);
         return new int[2];
      }

      File[] var11 = var10.listFiles();
      if (var11 == null) {
         var11 = new File[0];
      }

      Arrays.sort(var11);
      int var3 = 0;

      for (File var7 : var11) {
         if (var7.isFile() && var7.getName().endsWith(S.d("ux+A4Q/BlZt+Xw==", 223614915))) {
            String var8 = var7.getName().substring(0, var7.getName().length() - 5);
            Script var9 = new Script(var8, var7, this.configuration);
            this.scripts.put(var8.toLowerCase(), var9);
            if (!this.load(var9)) {
               var3++;
            }
         }
      }

      this.configuration.save();
      return new int[]{this.scripts.size() - var3, var3};
   }

   private boolean load(Script var1) {
      String var2;
      try {
         var2 = new String(Files.readAllBytes(var1.file.toPath()), StandardCharsets.UTF_8);
      } catch (IOException var11) {
         var1.error = true;
         message(S.d("u1Eg4w==", -2138582693) + var1.name + S.d("pUzm7SsILZSZ6BxgwbfSoqiXuJcMZmvhy9ga01LIAQ9BDJovwcjgBCqD", 7172922) + var11.getMessage());
         return false;
      }

      var2 = var2.replace(
            S.d("oUTK+oh/WSg5SudHEmofu4m/6ndRkxyoegG4+XCtUhRf9mrc+SWGy7haGB8NENhdqJwwKgwAw1S03AvDr8eIB+CjgehslukDnwe3qlHES5s=", -134550202),
            S.d("6P15tDUES1c3xoiYN01HD/vFfnXOub4upHmJgJ5ZMpX6tw==", -1518687580)
         )
         .replace(
            S.d("OGugeuloX5kEzJ/raOQ2YikPPuvoqdDz0hBVR1HTYjebi2AmrATrND7BzxVmHepH79WfUhTI7fBCl1gRxhyfwp7O21XcHGZGH2ojAlrsmic=", 1824955681),
            S.d("1wxATkh0JxMCwjPxvqM7QWckG1lfdQf4x4oBYM2bNofGjg==", -1761782996)
         )
         .replace(
            S.d("iMUdfbYkhehAMeUZHCr4jVx6bivF67WoD/cjBnCakvlV4QJInE3WruwKfGqtO5+qu/UqKuDk", 1081595713),
            S.d("5/coHvbqrll8KClzDdXB2nBXHoEAuh92gq5TkCC0vMBGwQ==", -1827328135)
         );
      String var3 = S.d("U/lnun3P", 4598634) + Integer.toHexString(var1.name.hashCode() & 2147483647) + S.d("Slo=", -1001189573) + this.classCounter++;
      String var4 = var1.name.replace(S.d("hfQ=", 623633152), S.d("RX3Z3Q==", -573705296)).replace(S.d("Qnw=", -726059710), S.d("TlcIxg==", 1702377544));
      String var5 = S.d(
            "92kVWtjJwWCJ1zbxxucMZpnVqeXU28GxEqOl6JJ3e8WMm5+NLHwc1TLMEEEtkasTcGlZFAkZpSFSmT+NkVG2nCBaVn6hMZxcl4dMdzDZUYOrpNIdS5NttQNxRdL3TAqxe80WEtX1Q6+jH0CrsIiDiBRSspRtc3XUC7YUsib/V+6TobOhAgfl7TSDqLpJ1XK84VN7mWE7e1HqnCtqImoFbyf169B4tty1qmZRL3Wb80srjDfRMILYafaHK8nsWSq1YlJJrXPpOLN6PPJ1tBfuFumVJBlqHF4A0X3rlD486yuQ4UWOvNlTHEtILE2BPIQmxtuUbryqS5eVg1OLWNKpPiZQ90Vhdb1IGb5TNHKtR5+f48qNNyCebUZJuOy9O6iNzxwv4ikh2ct9YspRCE7TIwkRahOqBMd4mzoYYMWRRzTemRvSh9tf0Noq0CNo3pFwKauGdssiuCQ7vV8iZ5XW+4e8aUWk4tS3fJGOCX3ZDPCqpOnEctXJiI99qS5JUshOMwMgZ3Vb+GtQwcyjyhw2E4OmOWYbnzoiRHWAzslITmPQGHPhWxo96w==",
            1128981386
         )
         + var3
         + S.d(
            "KtxYOeLggT7N6ukc+j8mlOTZmLpxVGWwRA/8zIgPr+fL3ZKRRl7CwMB7E+/GCn4s9Wtg3OwTpnRPneZvR3b+UOXEFGxahhQ0v2yLyXMpydiWhsFDgkwvxXDJmQUQrWHRGOBZ6i5cez/Op00Tvqes8zKUhrAD4nFeVZmbRdxBvidhhahfcYMxf31JT7KvCMr5z3qzT2WnrUFhnFKyowIkBdGqDYOoJj6+qtMuJYt9Q39F81VfQrZZSG9C+lM=",
            926922455
         )
         + var4
         + S.d("TH7OuyqOVjoUcfPak3Tic4kCkq+XguOUzo77H9iAmaOnpmT2nubxaYYcwu7fiZ8HhozE5aFopkWQr529QUXfiI0Y/eRkLjmOqpDrYWRooEAY9vo5xDmVs110", 1391920366)
         + var4
         + S.d("y3kgpA2w", -392007439);
      int var6 = var5.split(S.d("oFs=", -1158902351), -1).length - 1;
      String var7 = var5 + var2 + S.d("TCmjoVf7", 799130722);

      try {
         var1.clazz = ScriptCompiler.compile(S.d("5qisZbXpavBM52uLnTI32nI4lLvbTjrDY14=", 2014873188) + var3, var7, var6, var1.name);
         var1.instance = var1.clazz.getDeclaredConstructor().newInstance();
      } catch (ScriptCompiler.CompileError var9) {
         var1.error = true;
         var1.lastError = S.d("g+RpL7TfeFLZcZs7rsZ8S8pYVOaWF6gH+/fTYo6G8Lkrgg==", 441165550) + var9.getMessage();
         message(S.d("GLxl2g==", -434323542) + var1.name + S.d("71YqtP+tK4exP2AgTos6174fzuk9it42wLZ2byiVYMgAl0lKUR+o5w==", 477455788) + var9.getMessage());
         return false;
      } catch (Throwable var10) {
         var1.error = true;
         var1.lastError = S.d("RY7cIKF8CHILf6aD1QqWrBzlOh90iK/6+YqrDXyaJ6A7QQ==", 1970367229) + describe(var10, var1, var6);
         message(
            S.d("YI7Jvg==", 441056957) + var1.name + S.d("RZx5MT6h2EfZQmrOfwum5N7On1Ww8uH2B33nTTo0ZGq1qihwrSzy1Q==", -1527763488) + describe(var10, var1, var6)
         );
         return false;
      }

      var1.headerLines = var6;
      this.call(var1, S.d("GOXU75yO+vkpzqJq", 1007284283));
      if (var1.isEnabled()) {
         this.call(var1, S.d("7cpoG+qjXIqU4PIOWFzqcw==", -1823779736));
      }

      return !var1.error;
   }

   public void setEnabled(Script var1, boolean var2) {
      if (!var1.isBroken() && var1.instance != null && var1.enabled.getBoolean() != var2) {
         var1.enabled.set(var2);
         this.call(var1, var2 ? S.d("rw6Q1+LRexAl/R79VBx/Dw==", 1057510785) : S.d("G747Mcswnv1Y0l+P9hj6C2iF", 1467386116));
      } else {
         var1.enabled.set(var2 && !var1.isBroken());
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Object call(Script var1, String var2, Object... var3) {
      Method var4 = var1.method(var2, var3.length);
      if (var4 == null) {
         return null;
      }

      boolean var5 = EventBus.PROFILE;
      long var6 = var5 ? System.nanoTime() : 0L;
      long var8 = var5 ? EventBus.threadAllocatedBytes() : 0L;
      boolean var27 = false /* VF: Semaphore variable */;

      long var32;
      label122: {
         label123: {
            try {
               var27 = true;
               var32 = (long)var4.invoke(var1.instance, var3);
               var27 = false;
               break label122;
            } catch (InvocationTargetException var28) {
               this.fail(var1, var2, var28.getCause());
               var27 = false;
            } catch (Throwable var29) {
               this.fail(var1, var2, var29);
               var27 = false;
               break label123;
            } finally {
               if (var27) {
                  if (var5) {
                     long var18 = EventBus.threadAllocatedBytes() - var8;
                     long var20 = System.nanoTime() - var6;
                     String var22 = S.d("c8u9NoPWuBKChHMngk4=", -50948406) + var1.name + S.d("mV8=", -1581200499) + var2;
                     long[] var23 = EventBus.BY_HANDLER.get(var22);
                     if (var23 == null) {
                        var23 = new long[3];
                        EventBus.BY_HANDLER.put(var22, var23);
                     }

                     var23[0] += var20;
                     var23[1] += var18;
                     var23[2]++;
                  }
               }
            }

            if (var5) {
               var32 = EventBus.threadAllocatedBytes() - var8;
               long var33 = System.nanoTime() - var6;
               String var34 = S.d("+Tm94w08hzp+iZvpIX0=", 1940552999) + var1.name + S.d("C30=", 710963560) + var2;
               long[] var35 = EventBus.BY_HANDLER.get(var34);
               if (var35 == null) {
                  var35 = new long[3];
                  EventBus.BY_HANDLER.put(var34, var35);
               }

               var35[0] += var33;
               var35[1] += var32;
               var35[2]++;
            }

            return null;
         }

         if (var5) {
            var32 = EventBus.threadAllocatedBytes() - var8;
            long var12 = System.nanoTime() - var6;
            String var14 = S.d("da8iFkKofKRYZQsgaLg=", -1657778307) + var1.name + S.d("lGo=", -1777302877) + var2;
            long[] var15 = EventBus.BY_HANDLER.get(var14);
            if (var15 == null) {
               var15 = new long[3];
               EventBus.BY_HANDLER.put(var14, var15);
            }

            var15[0] += var12;
            var15[1] += var32;
            var15[2]++;
         }

         return null;
      }

      if (var5) {
         long var11 = EventBus.threadAllocatedBytes() - var8;
         long var13 = System.nanoTime() - var6;
         String var36 = S.d("8sLzFBi5i5vvE2u9m0U=", 574420040) + var1.name + S.d("wk4=", -2110506271) + var2;
         long[] var16 = EventBus.BY_HANDLER.get(var36);
         if (var16 == null) {
            var16 = new long[3];
            EventBus.BY_HANDLER.put(var36, var16);
         }

         var16[0] += var13;
         var16[1] += var11;
         var16[2]++;
      }

      return var32;
   }

   private void fail(Script var1, String var2, Throwable var3) {
      var1.error = true;
      var1.lastError = S.d("Dh4JNtfnsigUHyM4J7NaHMe+wqu4QEZpwL8ypma3mqGoCgMKW/8=", -871880704)
         + var2
         + S.d("bVR0dQ==", 70546587)
         + describe(var3, var1, var1.headerLines);
      message(
         S.d("HuMeUg==", 714026840)
            + var1.name
            + S.d("vtiCyZMz2eHh/agDm3Z44539x6D7zv85+J4+ar6vIOvyEqLCUqwbKQ==", -474592774)
            + var2
            + S.d("0wY6NVRg1/4=", 576656304)
            + describe(var3, var1, var1.headerLines)
      );
      LogManager.getLogger(S.d("QqpESshemejvOcKhNv23CsTIEcD2br71IK8=", -506458531))
         .error(S.d("7aip0Wd0vARPWwBLT/E=", -727711115) + var1.name + S.d("eEzVusCc6NQQCBTdSdyGmaL5au7BaA==", -733790129) + var2, var3);
   }

   private static String describe(Throwable var0, Script var1, int var2) {
      String var3 = "";

      for (StackTraceElement var7 : var0.getStackTrace()) {
         if (var7.getClassName().startsWith(S.d("NGq1qIOG59MrTLFXILleojNUk5kirQ9wVY8=", 423554989)) && var7.getLineNumber() > var2) {
            var3 = S.d("aaddGHNVAYFct4Ws+a0=", 892558683) + (var7.getLineNumber() - var2) + S.d("TEQ=", 1272547231);
            break;
         }
      }

      return var0.getClass().getSimpleName() + (var0.getMessage() != null ? S.d("Vf1mCA==", -1721298023) + var0.getMessage() : "") + var3;
   }

   private void callAll(String var1, Object... var2) {
      for (Script var4 : this.scripts.values()) {
         if (var4.isEnabled()) {
            this.call(var4, var1, var2);
         }
      }
   }

   private boolean askAll(String var1, Object... var2) {
      boolean var3 = true;

      for (Script var5 : this.scripts.values()) {
         if (var5.isEnabled() && Boolean.FALSE.equals(this.call(var5, var1, var2))) {
            var3 = false;
         }
      }

      return var3;
   }

   private boolean anyEnabled() {
      for (Script var2 : this.scripts.values()) {
         if (var2.isEnabled()) {
            return true;
         }
      }

      return false;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.player == var2.f_28396371 && this.anyEnabled()) {
         if (var1.phase == TickEvent.Phase.START) {
            this.callAll(S.d("k7KNOZev54u1hgOLaw2L0hg3OoZVeg==", -1370412003));
            C_57778754 var3 = var2.f_28396371;
            PlayerState var4 = new PlayerState(
               var3.f_78826675,
               var3.m_41837471().f_80314167,
               var3.f_97691941,
               RotationManager.get().isActive() ? RotationManager.get().getYaw() : var3.f_80130373,
               RotationManager.get().isActive() ? RotationManager.get().getPitch() : var3.f_03549461,
               var3.f_47825615,
               var3.m_27780286(),
               var3.m_40164672()
            );
            float var5 = var4.yaw;
            float var6 = var4.pitch;
            this.callAll(S.d("iJ6eTl5hDeSGYUlWyNZ2Ovc9U68RgQ==", 1377884499), var4);
            if (var4.yaw != var5 || var4.pitch != var6) {
               ScriptDefaults.client.setRotations(var4.yaw, var4.pitch);
            }
         } else {
            this.callAll(S.d("tNind2kU2Qu8D6MexgUV+qRDM5+nEv90", -1598706286));
            ScriptDefaults.client.forward = null;
            ScriptDefaults.client.strafe = null;
            ScriptDefaults.client.jump = null;
            ScriptDefaults.client.sneak = null;
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && Minecraft.m_20213497().f_28396371 != null && this.anyEnabled()) {
         GlSave var2 = GlSave.capture();

         try {
            this.callAll(S.d("OgaXhDX1MSuvRhRhtVQtPwNCaCVN/UDd", 737008614), var1.renderTickTime);
         } finally {
            var2.restore();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (Minecraft.m_20213497().f_28396371 != null && this.anyEnabled()) {
         this.callAll(S.d("ceD1ltRJHV63Iq4FNob5gVZgnCxSh+Ougr8=", -471756755), var1.partialTicks);
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.anyEnabled() && var1.message != null && !this.askAll(S.d("Q5bNzZeCyjZwo3EH", 46559753), var1.message.m_42269114())) {
         var1.setCanceled(true);
      }
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.m_20213497().f_28396371 && !unseen.isEmpty()) {
         ArrayList var2 = new ArrayList<>(unseen);
         unseen.clear();

         for (String var4 : var2) {
            Conditions.message(S.d("BRvRFee6pyN48nHiNJw=", -1849530387), var4);
         }
      }

      if (var1.entity == Minecraft.m_20213497().f_28396371 && this.anyEnabled()) {
         this.callAll(S.d("joiO/cl1/uXp6r5ykN2PdRz4f34U9A==", -1818227940), Entity.of(var1.entity));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      if (this.anyEnabled()) {
         this.callAll(S.d("fLny6CPEyxqvK4IsEq0R0+xfvlMDMRq2", -730154410));
      }
   }

   public static boolean onPacketSent(C_03562565<?> var0) {
      ScriptManager var1 = instance;
      return var1 != null && !sendingNoEvent && var1.anyEnabled()
         ? !var1.askAll(S.d("Liu5iMInoA9TcI+gSTFXn6zc1xlBMZXL", -1286781898), Packets.sent(var0))
         : false;
   }

   private void onPacketReceived(C_03562565<?> var1) {
      if (this.anyEnabled()) {
         this.askAll(S.d("iHREcOQBB/nGtsi0Q7h9SnqGfUnvo+/t9ERvKezkqmc=", -1655377131), Packets.received(var1));
      }
   }

   public static void onPostMotion() {
      ScriptManager var0 = instance;
      if (var0 != null && var0.anyEnabled()) {
         var0.callAll(S.d("y4dZ9XpvEcMYuXgzmOtCjM/sq5n95blp", -842715898));
      }
   }

   public static void adjustInput(C_54206210 var0) {
      if (ScriptDefaults.client.forward != null) {
         var0.f_81168741 = ScriptDefaults.client.forward;
      }

      if (ScriptDefaults.client.strafe != null) {
         var0.f_54482307 = ScriptDefaults.client.strafe;
      }

      if (ScriptDefaults.client.jump != null) {
         var0.f_92317429 = ScriptDefaults.client.jump;
      }

      if (ScriptDefaults.client.sneak != null) {
         var0.f_28813338 = ScriptDefaults.client.sneak;
      }
   }

   String data(String var1) {
      return !this.configuration.getCategory(S.d("EcVf1zeJJVmo7TbzRLL/3Q76AOYmxg==", -1147936543)).containsKey(var1)
         ? null
         : this.configuration.get(S.d("gUsPLy9xbvgYNIjDsce7/YA6tWAWyg==", 813377984), var1, "").getString();
   }

   void setData(String var1, String var2) {
      this.configuration.get(S.d("7Dp+/W4w99d+ZIH4UY5cpNfpkd6BCw==", 1540551256), var1, "").set(var2 == null ? "" : var2);
      this.configuration.save();
   }

   static void message(String var0) {
      if (Minecraft.m_20213497().f_28396371 == null) {
         if (unseen.size() < 20) {
            unseen.add(ScriptDefaults.util.color(var0));
         }
      } else {
         Conditions.message(S.d("S49M9J4Xv4n2zdYAUvg=", -259386193), ScriptDefaults.util.color(var0));
      }

      LogManager.getLogger(S.d("qslDWHcZJZfM/xNEA9laeSegsUx5q6lftdE=", 1983616684)).info(ScriptDefaults.util.strip(ScriptDefaults.util.color(var0)));
   }
}
