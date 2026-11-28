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
   public static final String CAT = S.d("Y7svd/d+5Dx0tgh32Tc=", 1706326095);
   private static final String DATA_CAT = S.d("tnmAjfXdq7PZfd5Fdsr7eFe/T2FNxw==", -123413235);
   private static ScriptManager instance;
   private static final String IMPORTS = S.d(
      "7/LQJve3jUDoy6IY4UF3/2U/ZuPELokD6TRqA16Zq1XGxBk8WCD+gNxvL/8zzF6c8vZCHxprClPe7TuUVbkh1SfvnmDyKjvxaIaFwNvQiduWyNoAKol5aHQhYwb0Ec0T4P9gYyr17j8Pg0EDPrZH7TygxAOU+W8+1Xj4/kZHh6JflGGoFfy9BlgT+BHf9/4MAg4bxjvx6aglXtRD9SSt0Y7n/J+NmwoP37LaQMG1y6uCn/ucaRhrnOBU0dU7Q0dQptleYP0exVtVfWz9+ByLwqw14VarodfYsK4zNjDTx7VNbVIHx3W46sAayK7VTjC4RmwfJesc6SrpJxYobgsNri+nUty7SJiSeCdxyf9VC49VFtnHSqddOS65BJC4o3HeZPYff8MpLOUmo0WFJz/liHKY/z500OwXIDoo+yhrOqSbMH5Lhv07TtqOmO0hrY/a4eVBJWDLk98mQd+9HPiW4Wd8",
      336274092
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
      return new File(Minecraft.getMinecraft().mcDataDir, S.d("D/wEH/G4h1OaW45z", 805633979) + File.separator + S.d("P1FpXUAdvxwmP15ZqFk=", 1298490020));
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
            this.call(var2, S.d("B2kijDkWkf5bDm9VZgiJlkS+", -400478012));
         }
      }

      this.scripts.clear();
      this.byExactName.clear();
      File var10 = this.folder();
      if (!var10.isDirectory() && !var10.mkdirs()) {
         message(S.d("4a7RPlEInmquvn8xhKSeecc9l4pkhH5OOm7/Gb97IDGVQb9umZ3Pbf6H9t2EWGCSbntDxPcUfJ5F6pVG2DqacHEzdP1Io5T4qnI=", 1112695020) + var10);
         return new int[2];
      }

      File[] var11 = var10.listFiles();
      if (var11 == null) {
         var11 = new File[0];
      }

      Arrays.sort(var11);
      int var3 = 0;

      for (File var7 : var11) {
         if (var7.isFile() && var7.getName().endsWith(S.d("Ppzpe6fAwwdYAw==", 558050717))) {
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
         message(S.d("QgkLIQ==", -1896616520) + var1.name + S.d("kYbq8mfNUAT6/5aapn6CE/J5ZqY90tzbvC4RKjKK9I9mMAiv6PG3zqm9", 1862514403) + var11.getMessage());
         return false;
      }

      var2 = var2.replace(
            S.d("MlsmBAc99odUFL7lhon5A7Y+ucUBkywzBH4AZTI4RGb9eqTLCi4teerSBMsNAjKXpTPGKm18XdAcpvPHO0p/mHRcow54eKGrPwtg9byDg5Y=", -1777389436),
            S.d("0eaxv4GIzvwdF6iFkyqNtXnC0cw+WhFcdZQZ2YEBDSDgEQ==", -1776624519)
         )
         .replace(
            S.d("yvMovqpMZlxxORb3ZrimXbdJIahh0zo72vLrgbKzrFLDuz6yw3VoZB69C3K9zK4uVBbKPOXKZWuUtzgyKFlVHYfmzuWCBIXb8IOm+GlBgTM=", 1674868242),
            S.d("IHadxZvxVUoZVb5/Vhlwb55q/vSsNjFn6o5XUoSJ7i+70g==", -1744665864)
         )
         .replace(
            S.d("54Is8Wf1hFFG8ZKUOOMQpxaVlrtVjttglKec8XN1HXdyuO6SJc645WrQwJtuIAUNTXSUnC3P", 1544447003),
            S.d("ANkzdn4gbzCGK3gKItqLmHmlERGBFyEuddly7qCMngtz9A==", 502348857)
         );
      String var3 = S.d("tk+0c0aJ", 326069123) + Integer.toHexString(var1.name.hashCode() & 2147483647) + S.d("4Hg=", 1974392255) + this.classCounter++;
      String var4 = var1.name.replace(S.d("EMU=", -1231590783), S.d("JH7g6Q==", 70165457)).replace(S.d("aZs=", -1503338608), S.d("bu4XHw==", -1727828359));
      String var5 = S.d(
            "PrmbeK7XMcTkTs794ax7Kl9UI71GVIPCMjASHqVP4lnR8+jtR4DvyL5xC5+CkhOXNuNX5bTzcPaHXdUvrCDwBoxgmUolqMKP4+7JFnRgnbn/SM4o71C7hT8ReRQ4m8a5CpM9u3QnBGF0P+JmWXSEWYBIQS79iZ0wKuu1RARr5o9UwMYJnnYsxEPwdljD0adQ+yBVcilH9YyWCYzjIE+URPfZzOJmozpRImpuDyV+hc2JBJiGr12xDPv7hqBjnFi70SpX/GqrKtliNF5RAy20/59zB4uMmZGcaLP827SlLfEDJSR3MhhzSXMV73FGg6OoE75vgSsoDhagkaCh0kyIsYyfRVGZX3M4SuXq1Ksj94rK5IxN73mVMNxiMkdZ6GdWILC4/3kL5D4RXh8IymGmQCnYRd1vCf/zaul8z6grZglvtxOdrAzvt4LU0acqlvW6s3EaVF5+4UOXZKgHxzkl2gV3s9y0DyBLHMboFrMtENE8pNy6X9NkAGa1cTLq5ykshiecFBrQCWeMcDeYyeIXrBNZx5bX5oseekhzFispNibelHlrubZLuQ==",
            -1312018643
         )
         + var3
         + S.d(
            "0gaZiAgxcDCllmDWNC69ytftaVhnnSHvFC7/WZjMcGYvzdFaP2DbLGQZzlMc5WB+/LDlVpWRT41HzzLJaxBIgoij4/FRW1bm/iWbxudzepdwWbuVjBuRzuRcIupO8yFVqJETRyeAy+z+BH4SNzIV4OX3hyUQbhUcP9AFyVQRrIPMhvBUVsGvP4mPhdRj7xCyVvWXoiG4VP+pSDNb+/dYbAj1TbjZE/xQSDLz6GTiNFt1tq53X05JTqffbfg=",
            1674153415
         )
         + var4
         + S.d("n2VSZGZUwDXukSg5SPGzgss95Qm9Cbo3j30QEDWur+D359mjLQkAT3ahwjoInrpNelGuiiC1J4vfnAGhVFpX+AzvtV9X/zl0UkZDEXgrB1sExVjhwXgKdzZc", 1497932202)
         + var4
         + S.d("hJoUt16v", 79906064);
      int var6 = var5.split(S.d("xzk=", -815090792), -1).length - 1;
      String var7 = var5 + var2 + S.d("jDB9/8UQ", -907650826);

      try {
         var1.clazz = ScriptCompiler.compile(S.d("sr22k8igNlUrljjSQKQZ/frBvFG97pW3BBc=", 243755682) + var3, var7, var6, var1.name);
         var1.instance = var1.clazz.getDeclaredConstructor().newInstance();
      } catch (ScriptCompiler.CompileError var9) {
         var1.error = true;
         var1.lastError = S.d("XGHEIRedHv2QdEBqqkxaCFKFWOJUsW9FxH5RQrpv2ZJpTg==", 939999870) + var9.getMessage();
         message(S.d("klVtuw==", -1929483832) + var1.name + S.d("Pgr+0Wu5bHZyOUr4i/quea8YCmpBvRpxbKCmsAqrS12ZpCVr+/D9zw==", -2002005618) + var9.getMessage());
         return false;
      } catch (Throwable var10) {
         var1.error = true;
         var1.lastError = S.d("ThaD9sMIQY1k3Nwl1Q3qUAVpPi6cn9O2CjvhGW3w0tUgGw==", 1303300955) + describe(var10, var1, var6);
         message(
            S.d("vdFVJw==", -1505453200) + var1.name + S.d("PwUmgTPhvzGlOu3nHLwVNvvDBpchNKx/LA9K7TLk+hNaXZDiP38mQQ==", -80468950) + describe(var10, var1, var6)
         );
         return false;
      }

      var1.headerLines = var6;
      this.call(var1, S.d("SNKODoq3ZXVs5eyG", 2129184350));
      if (var1.isEnabled()) {
         this.call(var1, S.d("ZQgq5IXZ9QBlQUuOLTyjzg==", -1682386240));
      }

      return !var1.error;
   }

   public void setEnabled(Script var1, boolean var2) {
      if (!var1.isBroken() && var1.instance != null && var1.enabled.getBoolean() != var2) {
         var1.enabled.set(var2);
         this.call(var1, var2 ? S.d("LarbMB/jXufw+b0FR4MHoQ==", -611602138) : S.d("PuGs4v8fx/YcNmbIi7Tkhuwq", -1260605787));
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
                     String var22 = S.d("LcXj9YlL39xTn+M6LA0=", 22333422) + var1.name + S.d("AqY=", 132078097) + var2;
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
               String var34 = S.d("VfKvx1qelJFbMBmuAI8=", -581329764) + var1.name + S.d("IrM=", -665361173) + var2;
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
            String var14 = S.d("2vtx1NlsxbH2DEr8KSI=", -2020761019) + var1.name + S.d("jdk=", -1186181672) + var2;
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
         String var36 = S.d("E05c5XIbdDJyh6pn364=", 271003221) + var1.name + S.d("UF8=", 1553440504) + var2;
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
      var1.lastError = S.d("86Zklk1DNW/Dpnl4IrKLqSHVZTikGoeRbR/gdqgv3rcDd0fQgDE=", 1589128938)
         + var2
         + S.d("VU9nhQ==", -1432878951)
         + describe(var3, var1, var1.headerLines);
      message(
         S.d("BtJnZQ==", 99564024)
            + var1.name
            + S.d("JxS4jPTmHas6DDNeLEcgS2jJL2Zb4v/6lpZ/na4yUh4y+zk9a4/jYg==", -1446320799)
            + var2
            + S.d("ihRMQdYJpbo=", 1555940139)
            + describe(var3, var1, var1.headerLines)
      );
      LogManager.getLogger(S.d("oIu1j8bF5PpPQ1OSdMosgHGLxzFg3ufHd8E=", -1374886198))
         .error(S.d("VyYuumLoDQSm31uhWgQ=", 728725564) + var1.name + S.d("870+XoktQiON0jwyQpX7gbZwK0y4MA==", -2106152849) + var2, var3);
   }

   private static String describe(Throwable var0, Script var1, int var2) {
      String var3 = "";

      for (StackTraceElement var7 : var0.getStackTrace()) {
         if (var7.getClassName().startsWith(S.d("6/SgsTTzHWLTQ2S7mUtEocZgP+9Bo/31hv8=", 958906015)) && var7.getLineNumber() > var2) {
            var3 = S.d("vwwOb6NdHmXafMP/+qk=", 1831896199) + (var7.getLineNumber() - var2) + S.d("Esw=", -125099256);
            break;
         }
      }

      return var0.getClass().getSimpleName() + (var0.getMessage() != null ? S.d("Acec4Q==", 2073191017) + var0.getMessage() : "") + var3;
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.player == var2.thePlayer && this.anyEnabled()) {
         if (var1.phase == TickEvent.Phase.START) {
            this.callAll(S.d("d7ibNJLoMo853hht5n8loHTN95DREQ==", 653616210));
            EntityPlayerSP var3 = var2.thePlayer;
            PlayerState var4 = new PlayerState(
               var3.posX,
               var3.getEntityBoundingBox().minY,
               var3.posZ,
               RotationManager.get().isActive() ? RotationManager.get().getYaw() : var3.rotationYaw,
               RotationManager.get().isActive() ? RotationManager.get().getPitch() : var3.rotationPitch,
               var3.onGround,
               var3.isSprinting(),
               var3.isSneaking()
            );
            float var5 = var4.yaw;
            float var6 = var4.pitch;
            this.callAll(S.d("SKGIoER5cdLJLTUddfVw1qqV855ckA==", -876632085), var4);
            if (var4.yaw != var5 || var4.pitch != var6) {
               ScriptDefaults.client.setRotations(var4.yaw, var4.pitch);
            }
         } else {
            this.callAll(S.d("wBt7u3DgWpV/mgRe+JtB0jeSEtq2zPlY", 986492888));
            ScriptDefaults.client.forward = null;
            ScriptDefaults.client.strafe = null;
            ScriptDefaults.client.jump = null;
            ScriptDefaults.client.sneak = null;
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && Minecraft.getMinecraft().thePlayer != null && this.anyEnabled()) {
         GlSave var2 = GlSave.capture();

         try {
            this.callAll(S.d("HrPJzz9FDmGu0420Sr4EDvEfeYPSvVYm", -1055447885), var1.renderTickTime);
         } finally {
            var2.restore();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (Minecraft.getMinecraft().thePlayer != null && this.anyEnabled()) {
         this.callAll(S.d("cD4pU9HLO6F9TlSSStAIsPkGU6RB7HZoz18=", 756889032), var1.partialTicks);
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.anyEnabled() && var1.message != null && !this.askAll(S.d("McvnxW51SQKAGfSl", 775406018), var1.message.getFormattedText())) {
         var1.setCanceled(true);
      }
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.getMinecraft().thePlayer && !unseen.isEmpty()) {
         ArrayList var2 = new ArrayList<>(unseen);
         unseen.clear();

         for (String var4 : var2) {
            Conditions.message(S.d("wF1yP68T+i4l3vCBSZo=", 1387259384), var4);
         }
      }

      if (var1.entity == Minecraft.getMinecraft().thePlayer && this.anyEnabled()) {
         this.callAll(S.d("Ozquj1FVHgF9qsxaUu4VEWXgdHoeMw==", -527188813), Entity.of(var1.entity));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      if (this.anyEnabled()) {
         this.callAll(S.d("aSed5POzL4e1OS1po9JtKJpwNivr2hKH", -2003142079));
      }
   }

   public static boolean onPacketSent(Packet<?> var0) {
      ScriptManager var1 = instance;
      return var1 != null && !sendingNoEvent && var1.anyEnabled()
         ? !var1.askAll(S.d("3v4GIxPMHEdFQdFpndls9IL2i46IKq9J", 198219139), Packets.sent(var0))
         : false;
   }

   private void onPacketReceived(Packet<?> var1) {
      if (this.anyEnabled()) {
         this.askAll(S.d("+PW/L5Iz63n0hMfASv917tZpAgbFOuuhi2W++sn3PTU=", 2079785325), Packets.received(var1));
      }
   }

   public static void onPostMotion() {
      ScriptManager var0 = instance;
      if (var0 != null && var0.anyEnabled()) {
         var0.callAll(S.d("DW/dyOzYNuiffvmTClEtBb5y0K2vyjHI", -185243928));
      }
   }

   public static void adjustInput(MovementInput var0) {
      if (ScriptDefaults.client.forward != null) {
         var0.moveForward = ScriptDefaults.client.forward;
      }

      if (ScriptDefaults.client.strafe != null) {
         var0.moveStrafe = ScriptDefaults.client.strafe;
      }

      if (ScriptDefaults.client.jump != null) {
         var0.jump = ScriptDefaults.client.jump;
      }

      if (ScriptDefaults.client.sneak != null) {
         var0.sneak = ScriptDefaults.client.sneak;
      }
   }

   String data(String var1) {
      return !this.configuration.getCategory(S.d("/9xWhR8PzZTxIFQ7el44eyF9LdW0Aw==", 271939134)).containsKey(var1)
         ? null
         : this.configuration.get(S.d("qSbkFjkWeg46xoQfOnXGRU8ZoK4DNQ==", -229870468), var1, "").getString();
   }

   void setData(String var1, String var2) {
      this.configuration.get(S.d("SknZGpbtp6dF8uQIsVkWDrROY3GR2Q==", 779395093), var1, "").set(var2 == null ? "" : var2);
      this.configuration.save();
   }

   static void message(String var0) {
      if (Minecraft.getMinecraft().thePlayer == null) {
         if (unseen.size() < 20) {
            unseen.add(ScriptDefaults.util.color(var0));
         }
      } else {
         Conditions.message(S.d("9ntixK9rkgmIDaSEocU=", 482352961), ScriptDefaults.util.color(var0));
      }

      LogManager.getLogger(S.d("jdtNjOIh6DufoMPueS4+gvpt5OCa/ii+4hc=", 135862083)).info(ScriptDefaults.util.strip(ScriptDefaults.util.color(var0)));
   }
}
