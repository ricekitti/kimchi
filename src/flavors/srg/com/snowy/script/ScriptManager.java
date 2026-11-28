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
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.util.MovementInput;
import org.apache.logging.log4j.LogManager;

public final class ScriptManager {
   public static final String CAT = S.d("Yt3qrtCPu9JHd+jKyiQ=", 1990502460);
   private static final String DATA_CAT = S.d("HmwXyYNg/0xyu3ffhareCkVRG7UcRQ==", 716437726);
   private static ScriptManager instance;
   private static final String IMPORTS = S.d(
      "Imytp1pxFgAbPIXkuVbULgWgBPvRCa0LwnL6Y3qFOyUzm0Y2IgOJoz9lGA7WgOHQfjDjI7B/xCh15eeadXn7Ga2vVrokzoKsqkkCigj2clC/PUHu5/mhdk5hEr7dsW6XtUmoLtFUXGTHWpXchy00ewouluZHDL1VEv1qhITaGHw4VC3U3Mm43efmKrODsD+SiZ7HPJS3MGZJ3q65C1cGdKV3GX9UpwDfCrdFXEVXaU0C5JVCuoGGnhkUtYWuCsNBVuZ7XClEjlZf7oRYNCK/BGo1JTi/hzj6ZFMYHjPKUoL2tnPK5pdRfwmYODwULp/83ruRBE7PfQrZQ3LBlZRlAu4kAoWOP/ZwWxdoVMAuQcf5Uygnlk6eBYPBvki5rTU51IrUvXzmGyF82QmJXopNlHS+5k/jicldHV9NwtbVeF5rEksBWGHFY+YDJSyiWCJX79mDAMRLHzjGIASJdD/F4roh",
      848354659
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
         public void seen(Packet<?> var1) {
            ScriptManager.this.onPacketReceived(var1);
         }
      });
   }

   public static ScriptManager get() {
      return instance;
   }

   public File folder() {
      return new File(Minecraft.func_71410_x().field_71412_D, S.d("rwOCCJLPft65zbTw", 1400970865) + File.separator + S.d("SBTUZO+999Uqk38yBmE=", 2012082437));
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
            this.call(var2, S.d("/6p3g05v+gvf7Jrhz3IhZuV1", -838659199));
         }
      }

      this.scripts.clear();
      this.byExactName.clear();
      File var10 = this.folder();
      if (!var10.isDirectory() && !var10.mkdirs()) {
         message(S.d("SpAQhby7mhDhHEvLdTRIvFUMwrvI/5fI0qFKQD0T1CELZon9ou8tpuLA5/Dz+57Z8Ep3yBxhRWCSyLHmzOvKKczd175zMjTXFmo=", 629809690) + var10);
         return new int[2];
      }

      File[] var11 = var10.listFiles();
      if (var11 == null) {
         var11 = new File[0];
      }

      Arrays.sort(var11);
      int var3 = 0;

      for (File var7 : var11) {
         if (var7.isFile() && var7.getName().endsWith(S.d("MNRTXinfrkuFiQ==", 2127752584))) {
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
         message(S.d("6zk4sw==", -252082658) + var1.name + S.d("hgZcxc/LDwWFzrJzBfZXF1u/ZHa1twYOnKPctGgROujx1pmmVt3FyZ//", -822591722) + var11.getMessage());
         return false;
      }

      var2 = var2.replace(
            S.d("RkCyeL3eFHCw4ggRHcJyj2fRkGJLKcZy8RHC7ysV5lIjTXxUrcx876dg679I2K1FEWNC2m8WaAz7j0T88xFABfk8pna0sbNUVKxj0NURPno=", 2079292835),
            S.d("SEM+RWqDcIEU6UfAlwj7BPWBh/Li6UTSOCkBup4iqZwADg==", -1519093507)
         )
         .replace(
            S.d("7kEDwD0Bdlo6J2INXdtXaEEcjo6hygX1MM5HMVL/dBafC17Ip59iX7hdPxeAp6JfglOkIJeXat3JYkPsaIYCbDNhLul+SoGaXsvbvZ+G+ns=", 250301582),
            S.d("ZZm8Q92mE0kYDlrz4YaK2yCcXqfdeXWm6tzOkgoFwjPluA==", 8081191)
         )
         .replace(
            S.d("HDzih4W2qZjptNX8uEhnFQJt27/6ZXVqyRBJnKHKQQKWfCNz2HYY2sCm3dDB8BX3aLax7o7d", 136256804),
            S.d("dmxwzNSywOVcjbt6d7/uRPYL9cz1jJGPsLquED8KLSDKWA==", -141533993)
         );
      String var3 = S.d("s+afKNCQ", -378867064) + Integer.toHexString(var1.name.hashCode() & 2147483647) + S.d("pwM=", 621153946) + this.classCounter++;
      String var4 = var1.name.replace(S.d("pRg=", 138340167), S.d("YeZThg==", -1426377341)).replace(S.d("az0=", 682903770), S.d("v+xTfA==", 1288201818));
      String var5 = S.d(
            "13uRcCxkWkUjHbt2HfXJK56QTDEfZCZyuYK8GRKrWzvb6e74Q8COxP2DLOUYWLZzSn62cefexrBLsOLAzZlWRZ38Pxi0PDYNkY6ioFtjcPf7ecL6DWp9Rdb76tNoTVBaJX3va1ac7YikodmLAzGkZcgDx/1Vp69mBRTl4VTIgXLCMwrp/Iee/1YBETj/DsDdgSxGhU3Ol4dP0ymbdV46LNuoxVVwNwlzVCBEVm4RibPZQk6GlYHDpPbpyrpm8aHDF52vof8J0yR+Jrc9nRZ7+u60qiQHt/4jIoq6UZcNGO7vq9iuOkKAC1nBrMl9fTmo8SF1j+Am/WqkYikkyzSnoMI0Yv+FS74T2ieKMjXQWJ7ty67uK5eRTpiNEtMVuT31gKtNg3k+TGuEFFxmSclOwdnBWnS+iYbgFiKizmI6cAj4puGqH0jMITFF/1VaYvutj4KBXtzYf6z2O3wFba5T8Jw3Ada/WwmSx/Z8O87PJBb7CoqbTmSlIFXzUN/QxeL85o/Na2zX1BSDti+fX+rcda7gHPatAjEGPMeiwK31ciB/ApwGaVUPEg==",
            -1473704113
         )
         + var3
         + S.d(
            "3+qF25SDNuoiF+wDOLRTWUeEEBm/wa8a/LTSFZVGngWmwsMfEUD7x1GpOB26vc4kdlOC33AWHRSYARv7Ww2cbdKwrsT7E4cip1Kdo9ERv7o4Hl6K4Yrx/GYKsxvo08qM/fq5KNhoJL9h/drW1PnemeO96UM9XNgRhLOE6Ij/A+7Q56CSyhiA3YgrqEtFh648LKKI1IT0v7jJz8rfxtHSv8qHjjhnhKmVhwAPbCgFSCma/bcMwWsME6OJaJo=",
            1310734567
         )
         + var4
         + S.d("24UTsRp6bAzzRmYc3knb3Ej6qH/vgeyzG/s5cI4hDkfUfaXMtfdrOG3/Qs09T6hAw6zEvVzvQtsM47QCDXV4naK+9qDMRTn10OehUg5bTyNOucnk1M7Q9PhN", 1548511347)
         + var4
         + S.d("3H+8udeD", -1909592436);
      int var6 = var5.split(S.d("oqM=", -2035310537), -1).length - 1;
      String var7 = var5 + var2 + S.d("XcfIyTDk", -1309291337);

      try {
         var1.clazz = ScriptCompiler.compile(S.d("JJJ6d5MwiNcptTNFGYqNzDqup9ANM2T2IkQ=", -995808218) + var3, var7, var6, var1.name);
         var1.instance = var1.clazz.getDeclaredConstructor().newInstance();
      } catch (ScriptCompiler.CompileError var9) {
         var1.error = true;
         var1.lastError = S.d("0dRM8BzHnO/wNPNwgy5Pka1Yqzo7zTdqPDibfmt1ndwKjQ==", -124854522) + var9.getMessage();
         message(S.d("ywZ0bQ==", 1173034523) + var1.name + S.d("ntnqN+7mSuheBIxjorZUb4TPQvACvmRSc8Z8V454iFDhYodSWALZJw==", 427077128) + var9.getMessage());
         return false;
      } catch (Throwable var10) {
         var1.error = true;
         var1.lastError = S.d("oz79TiiKhRbtJczzdm05jPWBOVzjVaU1D5W6MkrUeeRo3Q==", 1792541356) + describe(var10, var1, var6);
         message(
            S.d("g7sHSQ==", -1692724480) + var1.name + S.d("2Lo+rUyksKPcYt9TJcwDvR6CkrJ7b13O3bulNOh6H6katg0wX9YHzQ==", 613329367) + describe(var10, var1, var6)
         );
         return false;
      }

      var1.headerLines = var6;
      this.call(var1, S.d("7W80jhuJaCfiMq/X", 832667170));
      if (var1.isEnabled()) {
         this.call(var1, S.d("6QFvH9jz/RaB4Dby3w3UAg==", -55747345));
      }

      return !var1.error;
   }

   public void setEnabled(Script var1, boolean var2) {
      if (!var1.isBroken() && var1.instance != null && var1.enabled.getBoolean() != var2) {
         var1.enabled.set(var2);
         this.call(var1, var2 ? S.d("/LSa/5sJBz0Ke4+OGb3a6A==", 2143622156) : S.d("bHyqglqS5rVxpRtA1HGVR1rn", -1329384723));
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
                     String var22 = S.d("VfFEteOUZCWylwcsR0o=", -2055905344) + var1.name + S.d("nSs=", 1778738061) + var2;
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
               String var34 = S.d("PX0zlw5IVWFgpQus4JM=", -606183357) + var1.name + S.d("C3k=", -1313619028) + var2;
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
            String var14 = S.d("M1IVICrVoJlquFB9qbw=", -28125538) + var1.name + S.d("sjs=", -1634621830) + var2;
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
         String var36 = S.d("t6pdY8gmK5toHEl1ZJc=", -706623335) + var1.name + S.d("c5s=", -1162462075) + var2;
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
      var1.lastError = S.d("7HSSfiGYXrqgznLFEpRDUx8iQk9ES5r5YUYq+pg/jXhy6pG+uxU=", 711582610)
         + var2
         + S.d("Y9y0Rg==", -2133852590)
         + describe(var3, var1, var1.headerLines);
      message(
         S.d("hKCWew==", -1197949614)
            + var1.name
            + S.d("M+X1boAKwv1v5XpdRpyR00NPEIz7X02om4Dja8oHomTI5nHqCRqoDg==", -182088737)
            + var2
            + S.d("RE+8NC0isck=", -1098217765)
            + describe(var3, var1, var1.headerLines)
      );
      LogManager.getLogger(S.d("scBL4oqjkNVxFO2EXUlkiCCs+I/ZhWZsJEo=", 2088930637))
         .error(S.d("DFK3YIObO4M+BygEChk=", 430642796) + var1.name + S.d("dW8YUXwCOAG3aoG3fVphlR/M0Kw8lw==", 1106332327) + var2, var3);
   }

   private static String describe(Throwable var0, Script var1, int var2) {
      String var3 = "";

      for (StackTraceElement var7 : var0.getStackTrace()) {
         if (var7.getClassName().startsWith(S.d("QOIvjs6tmUiUkDmg/IG8PHvDBVYnkWCtQtg=", -927373573)) && var7.getLineNumber() > var2) {
            var3 = S.d("LVxmCfoGPX2TjQZ07Z4=", -1431979540) + (var7.getLineNumber() - var2) + S.d("+Ic=", -1792199072);
            break;
         }
      }

      return var0.getClass().getSimpleName() + (var0.getMessage() != null ? S.d("eBc7fg==", -1192153151) + var0.getMessage() : "") + var3;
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.player == var2.field_71439_g && this.anyEnabled()) {
         if (var1.phase == TickEvent.Phase.START) {
            this.callAll(S.d("CNX0K23+tpfOTSLJ/XYxdsTIfB8AFQ==", 1952352734));
            EntityPlayerSP var3 = var2.field_71439_g;
            PlayerState var4 = new PlayerState(
               var3.field_70165_t,
               var3.func_174813_aQ().field_72338_b,
               var3.field_70161_v,
               RotationManager.get().isActive() ? RotationManager.get().getYaw() : var3.field_70177_z,
               RotationManager.get().isActive() ? RotationManager.get().getPitch() : var3.field_70125_A,
               var3.field_70122_E,
               var3.func_70051_ag(),
               var3.func_70093_af()
            );
            float var5 = var4.yaw;
            float var6 = var4.pitch;
            this.callAll(S.d("VVDuoNzVyG5JOVWsswrPLKi/GblICQ==", -445074508), var4);
            if (var4.yaw != var5 || var4.pitch != var6) {
               ScriptDefaults.client.setRotations(var4.yaw, var4.pitch);
            }
         } else {
            this.callAll(S.d("2OjZa7F2asTI66PI5c8dar7T5mNWw8ch", -1592504116));
            ScriptDefaults.client.forward = null;
            ScriptDefaults.client.strafe = null;
            ScriptDefaults.client.jump = null;
            ScriptDefaults.client.sneak = null;
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && Minecraft.func_71410_x().field_71439_g != null && this.anyEnabled()) {
         GlSave var2 = GlSave.capture();

         try {
            this.callAll(S.d("kKy3kTK+hUKU2sToDUzGyLwO0unGxI6A", 25454666), var1.renderTickTime);
         } finally {
            var2.restore();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (Minecraft.func_71410_x().field_71439_g != null && this.anyEnabled()) {
         this.callAll(S.d("jQUwH0MwdQ4xLXtuIdhnN4Z5ID6L7YndWl4=", -1335110030), var1.partialTicks);
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.anyEnabled() && var1.message != null && !this.askAll(S.d("R9izpKJ/MaJi14Sh", -339896527), var1.message.func_150254_d())) {
         var1.setCanceled(true);
      }
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.func_71410_x().field_71439_g && !unseen.isEmpty()) {
         ArrayList var2 = new ArrayList<>(unseen);
         unseen.clear();

         for (String var4 : var2) {
            Conditions.message(S.d("4ezKpOobTLaGZvUlcIQ=", -1960513708), var4);
         }
      }

      if (var1.entity == Minecraft.func_71410_x().field_71439_g && this.anyEnabled()) {
         this.callAll(S.d("Cw8OlYPxXWHKO3jGSsBlt3va4GVzrQ==", 1243065409), Entity.of(var1.entity));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      if (this.anyEnabled()) {
         this.callAll(S.d("HPeTbM1616C+QeQjKEffS2NuvhB2Fc8E", -1821271171));
      }
   }

   public static boolean onPacketSent(Packet<?> var0) {
      ScriptManager var1 = instance;
      return var1 != null && !sendingNoEvent && var1.anyEnabled()
         ? !var1.askAll(S.d("UQWzZLN3Pv/jEMA+0LKTTlfhormwrKoH", -1844883907), Packets.sent(var0))
         : false;
   }

   private void onPacketReceived(Packet<?> var1) {
      if (this.anyEnabled()) {
         this.askAll(S.d("wJ0+3E7+albYAwmLTDB1hrTGZDMZbuRmg535zs29fTw=", -232618351), Packets.received(var1));
      }
   }

   public static void onPostMotion() {
      ScriptManager var0 = instance;
      if (var0 != null && var0.anyEnabled()) {
         var0.callAll(S.d("d8q4EcN7VXlBV/WQpwhxr+Lj5AJk4Erl", -1976901013));
      }
   }

   public static void adjustInput(MovementInput var0) {
      if (ScriptDefaults.client.forward != null) {
         var0.field_78900_b = ScriptDefaults.client.forward;
      }

      if (ScriptDefaults.client.strafe != null) {
         var0.field_78902_a = ScriptDefaults.client.strafe;
      }

      if (ScriptDefaults.client.jump != null) {
         var0.field_78901_c = ScriptDefaults.client.jump;
      }

      if (ScriptDefaults.client.sneak != null) {
         var0.field_78899_d = ScriptDefaults.client.sneak;
      }
   }

   String data(String var1) {
      return !this.configuration.getCategory(S.d("p40DtHJJTIphsS88beu9RAW3WVsXRA==", 1467232170)).containsKey(var1)
         ? null
         : this.configuration.get(S.d("Rv9f7W6pNw207bUrCJeWZ+MR4ZEGIA==", -721768319), var1, "").getString();
   }

   void setData(String var1, String var2) {
      this.configuration.get(S.d("lsUojn3ThoU1u2YtH7NpwtOEzSNo1w==", -2144410040), var1, "").set(var2 == null ? "" : var2);
      this.configuration.save();
   }

   static void message(String var0) {
      if (Minecraft.func_71410_x().field_71439_g == null) {
         if (unseen.size() < 20) {
            unseen.add(ScriptDefaults.util.color(var0));
         }
      } else {
         Conditions.message(S.d("Pcu08lG0KvX2BRZmdJQ=", 598908536), ScriptDefaults.util.color(var0));
      }

      LogManager.getLogger(S.d("NLtZ7Tnks4VkZu8VHuOFI9wB/A0oVF67nns=", 687013604)).info(ScriptDefaults.util.strip(ScriptDefaults.util.color(var0)));
   }
}
