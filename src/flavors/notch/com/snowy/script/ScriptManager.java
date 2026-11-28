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
import org.apache.logging.log4j.LogManager;

public final class ScriptManager {
   public static final String CAT = S.d("ieDYwkFGIQGKLPcUfBY=", -200448119);
   private static final String DATA_CAT = S.d("+rVuqabXRp+UkSlC25q3kKzD9+qxuA==", -644058332);
   private static ScriptManager instance;
   private static final String IMPORTS = S.d(
      "Rt9qzOGx4efLZuNd47CxREzcUi2zEd/CllQciNwIdbY3uWqgjXE9BHUnK54YgRDFdhKafjHH5FrheDmLWm5wanms0yME58vHvYYwhCK54JPpFn3LX5SYFc7nLkF07EYCV7tSfb9mzOkxAtLNsGxS1D92Yo1c4qV61qBSyUXZo+BQDE+eALJAcTKOD9O7WS3qsytW7m8s9qgMUgV3deGgns3ek8sVl6Gvsj8YG0ggXPcPXtaIJoxMagVtEwwgWkC0CTl3YJHIrGFolG0qYTvdbgoFcDWwTq0HvV6mfFswf76dg1JuGZIjZ399lVsNTdEBYopW89vsBaP/jAAL7u0Toh2q9S2Vu9t/Ixzn/fqilSi5Er2wN077RaUCPpmk19v42xBamENVQgW+QtxWum8QO9vEvI5w8/XzEY8p0Y7/+XP4TD5mYDeG1fLJ/2BH89r208ErCD9iqhspCgIlJra8oZ7Y",
      -2059473490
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
         public void seen(ff<?> var1) {
            ScriptManager.this.onPacketReceived(var1);
         }
      });
   }

   public static ScriptManager get() {
      return instance;
   }

   public File folder() {
      return new File(ave.A().v, S.d("fkBiz89dHbyT3FDM", -1190118784) + File.separator + S.d("qOo00V4Cf2mziZejSVU=", -903981372));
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
            this.call(var2, S.d("Prl/4lkBjEK5ETo2Yz7O9NLX", 124655904));
         }
      }

      this.scripts.clear();
      this.byExactName.clear();
      File var10 = this.folder();
      if (!var10.isDirectory() && !var10.mkdirs()) {
         message(S.d("zMnymC1ZOvgIma70jJXwLIxKMoxy38McN/CKviasg7xBxbusZDRoE4nzUJl9zEAkY+KsLSp2/JquK3vSBujnUJX0KnJ+svem7LU=", 1793488347) + var10);
         return new int[2];
      }

      File[] var11 = var10.listFiles();
      if (var11 == null) {
         var11 = new File[0];
      }

      Arrays.sort(var11);
      int var3 = 0;

      for (File var7 : var11) {
         if (var7.isFile() && var7.getName().endsWith(S.d("BkUExQem/QqOwg==", 282483756))) {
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
         message(S.d("U5qHOQ==", -1849603692) + var1.name + S.d("ynB4QJBjpIF6+5ZvrlssOM7IvE7z0+q8YI3FZpX4ccjuKLntjPRrMq9h", -1607484792) + var11.getMessage());
         return false;
      }

      var2 = var2.replace(
            S.d("1cO37iAxH/VGJYBhqRTIZICfLARtC3UdaqaGrY/JN+bzoxjTfwV1J0YVEYnP7Cs8m2/5sdFyl6vmJIzVd1NaPa2RLY6IrD8Ufi50M/xoZp0=", 55903963),
            S.d("9av40FU5h2RSC0z8Zj+rMFGrsT3NQp8RFOOqveFeDvUL1A==", -2129785462)
         )
         .replace(
            S.d("08rMVCIDtL+YrWLJsEpZEkCWAwBhuiRXkbOHftCp7D9XT6LqmtNFeWVGsrn6tlQDqLqqYboJhUyJ4vfNlPs6zSzfrvvCHJYt8gu8GlouNKg=", 1714277577),
            S.d("+9q/lbyGwybxT+0zf5Q50QBHjC8AohNXeE/21MvCVDChuA==", 6967416)
         )
         .replace(
            S.d("9BJLIK4q8ChLi9RQccuYGDx0G0MivwrbBc0qUGYVGxAKZaxb+9CwLuoSL54+0+lE2dX0yh9q", 995491333),
            S.d("0hhuGWFuXO/dEZt0Pv3EVRT5jdf+Zo3SRZrr/7+xuSU97Q==", -1561248132)
         );
      String var3 = S.d("elpjg3FA", -210516) + Integer.toHexString(var1.name.hashCode() & 2147483647) + S.d("ed4=", 967420473) + this.classCounter++;
      String var4 = var1.name.replace(S.d("MCc=", 162096075), S.d("r8Cd6g==", -432651671)).replace(S.d("e9U=", 1574813858), S.d("4ypoJQ==", -1350997714));
      String var5 = S.d(
            "1shjordsWwHE097bC1sSuEh4zH+jobsZtUcb2LVcXpKpO4mpvzef+Jb3xGcIl7jqRhlQ7AcYvPAv10iG/TOGJ8e3go/RP+Fv3rgmJhKQV41wp/ovs18Sf8uDIpixbRLZHoSp/9eDccrckA3I6WevvgRNkB5XVbK3UShpGmlsbfSBV/U0UCU4XXVCpOOvkosybJMQhIhOFyrislCQb5oRTPNEj1jzunDaar7EAMyzJJxKEV1x7I6y18jkaVRyMjGdQ95amrYuOyNW15aCBBmVrNnVGau0DL86bxB2B2mwK9iq9FtFJQtFRB8jiD+WrEZc4XTjPut4bW+wpnGtL05q4VWnUCnFjpufsJ44/03PJb//ffIQGocacTpzNX/9uVS1DwQbQBhqeuH1lHgY3kD3Hv2ngv+KYAqpCTwlco8cF3E6VMuFhPXvagw1EHvooAzQJI0EWByrWMSXT+FaH7mQeVAPjVxwhKkzsWr5RsMy26gQDnz3xXKK6LiAfJkJuDPecssMnFfSQA81cdfxtCyfXxnOCLTWRLpBaV/cSA51Aa4NkBpXXpbKUQ==",
            -646821040
         )
         + var3
         + S.d(
            "/h6APmWYixNQxc39cd9VyXJQtKk+cV9A3rTftibFL1sUSKGTPFSbMP9LoGz4V2k0dPPl3z5Gm0kNRyvh+E3QW9JRBdPwc53tnk5zNXDIetJ0P8nWzKXWDUEtk19x5ZdYvdu9BeLuI2vDHgT9ZHvrFrU3P/zG3elXBu3lNKX14rg7mHXzZqU1tS73Bo7OTSd6X/yD0Le15+mxs8LohUsEtF30nu7DiKF4lP+zkeh6r4cPsDk4bxH3M7uo1gs=",
            -1718771719
         )
         + var4
         + S.d("007OxTFfLGRt2FGw3iXLnz6N2P1jZRqgFnYpKfF0dbQ46uVGA+UUMGChMOfFOZoTJvf5bYUXsR4fiCwze5L1g7N+xvbDHrVqMri/4HsAd5qHKnpJMatm3LqQ", -343779426)
         + var4
         + S.d("oSWFJ3pE", 916250678);
      int var6 = var5.split(S.d("LnU=", -1343961098), -1).length - 1;
      String var7 = var5 + var2 + S.d("iPStY1kp", -54093539);

      try {
         var1.clazz = ScriptCompiler.compile(S.d("jSQgHPgcKQUpjn/uTT2YOzckQt1j/StxBrY=", -384836650) + var3, var7, var6, var1.name);
         var1.instance = var1.clazz.getDeclaredConstructor().newInstance();
      } catch (ScriptCompiler.CompileError var9) {
         var1.error = true;
         var1.lastError = S.d("YMIg7pWafHG07DEAMHnSm8vq/fq6PwDGIb+SiWIKkE49Ag==", -992279211) + var9.getMessage();
         message(S.d("6JcgYg==", 1013262389) + var1.name + S.d("p2i7poRlSbs5MoA/0xHldkqPyYuPGCR5eoLj1AYAhssFTSirbwF3vg==", 1080405841) + var9.getMessage());
         return false;
      } catch (Throwable var10) {
         var1.error = true;
         var1.lastError = S.d("yUdqy5a1QvLOoXaxMSL21Q5B7wWQl18QNX53m7mFeChMIw==", 1606068921) + describe(var10, var1, var6);
         message(
            S.d("1lweYw==", -1872406126) + var1.name + S.d("bKtU0MKOZVbiTtCQYjB0L2iYIqIt87xxBLTgM0r5LJN5tMlM01AZDA==", 702515630) + describe(var10, var1, var6)
         );
         return false;
      }

      var1.headerLines = var6;
      this.call(var1, S.d("80+HaX7nEMbzBr5g", -1318541275));
      if (var1.isEnabled()) {
         this.call(var1, S.d("vyegj5H9CwVkocynBl9srA==", -2114275809));
      }

      return !var1.error;
   }

   public void setEnabled(Script var1, boolean var2) {
      if (!var1.isBroken() && var1.instance != null && var1.enabled.getBoolean() != var2) {
         var1.enabled.set(var2);
         this.call(var1, var2 ? S.d("uCw+Wf/cjoQnPMb5j8H9tw==", 753593122) : S.d("+lcXd24jq7wqFap6M7b/JeNN", -990111105));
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
                     String var22 = S.d("cgTrOZcY8GKcF719chg=", -1555307153) + var1.name + S.d("P+M=", 1654454734) + var2;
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
               String var34 = S.d("AiD1I33vD68VjTHvuyc=", -1579756091) + var1.name + S.d("hkI=", -1337615400) + var2;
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
            String var14 = S.d("kjRx20s75JFQLnAVDyw=", -839079673) + var1.name + S.d("l8g=", -1455560724) + var2;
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
         String var36 = S.d("z30IM7EIpXNx8lF90jQ=", -2119707143) + var1.name + S.d("dyY=", 1896323010) + var2;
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
      var1.lastError = S.d("vSaqN5zR7wRYXABEFVqiRIY6ltyhbSPTsbKVP/FUlzuE7KIzqzc=", 525454501)
         + var2
         + S.d("jXBCLg==", 1660341105)
         + describe(var3, var1, var1.headerLines);
      message(
         S.d("Briy9A==", -328909013)
            + var1.name
            + S.d("9P+i9u/LjOPNEDsWtCZDIGYSuMHqjJTTeukudEbvoEubCgaekJqbIg==", 380505199)
            + var2
            + S.d("LACupBD9XIk=", -1690217269)
            + describe(var3, var1, var1.headerLines)
      );
      LogManager.getLogger(S.d("lxvqM2AumQ0i9xV6hd8tzlVWjoSXQARG29I=", -797578016))
         .error(S.d("OA4yexEY6yQYskwpeEA=", 1063138364) + var1.name + S.d("Rx6wDf+QE0FM1CSTMHGj80Y1jNjFXQ==", -2134452714) + var2, var3);
   }

   private static String describe(Throwable var0, Script var1, int var2) {
      String var3 = "";

      for (StackTraceElement var7 : var0.getStackTrace()) {
         if (var7.getClassName().startsWith(S.d("K+159mhW7N1ion5JjdprsUjWdtgG2GmHNMM=", 539606995)) && var7.getLineNumber() > var2) {
            var3 = S.d("Bqnprp9MiCNP446A7sI=", -1960749835) + (var7.getLineNumber() - var2) + S.d("6os=", 901882757);
            break;
         }
      }

      return var0.getClass().getSimpleName() + (var0.getMessage() != null ? S.d("uroc4A==", -2068589825) + var0.getMessage() : "") + var3;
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
      ave var2 = ave.A();
      if (var1.player == var2.h && this.anyEnabled()) {
         if (var1.phase == TickEvent.Phase.START) {
            this.callAll(S.d("Vme0RoAuFolEjeDwd5Fy/KV9SXyi2A==", 1475006592));
            bew var3 = var2.h;
            PlayerState var4 = new PlayerState(
               var3.s,
               var3.aR().b,
               var3.u,
               RotationManager.get().isActive() ? RotationManager.get().getYaw() : var3.y,
               RotationManager.get().isActive() ? RotationManager.get().getPitch() : var3.z,
               var3.C,
               var3.aw(),
               var3.av()
            );
            float var5 = var4.yaw;
            float var6 = var4.pitch;
            this.callAll(S.d("imssFMPoaMrsiNnikZAeMYYQ8pJBZw==", -1384524207), var4);
            if (var4.yaw != var5 || var4.pitch != var6) {
               ScriptDefaults.client.setRotations(var4.yaw, var4.pitch);
            }
         } else {
            this.callAll(S.d("EFcd8RrBZpMF7ph3S1JZf0o2wAnc5aV4", -505180886));
            ScriptDefaults.client.forward = null;
            ScriptDefaults.client.strafe = null;
            ScriptDefaults.client.jump = null;
            ScriptDefaults.client.sneak = null;
         }
      }
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && ave.A().h != null && this.anyEnabled()) {
         GlSave var2 = GlSave.capture();

         try {
            this.callAll(S.d("JJ8AOQRKF5TfmoKKHuf/54SnDH8nDlZ0", -2074530275), var1.renderTickTime);
         } finally {
            var2.restore();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (ave.A().h != null && this.anyEnabled()) {
         this.callAll(S.d("GW+86PVB9uSbNjWOshCC8p6+wCNdfmEfwEo=", 1611105346), var1.partialTicks);
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.anyEnabled() && var1.message != null && !this.askAll(S.d("O59ddAiPYDUDYRix", -343801748), var1.message.d())) {
         var1.setCanceled(true);
      }
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == ave.A().h && !unseen.isEmpty()) {
         ArrayList var2 = new ArrayList<>(unseen);
         unseen.clear();

         for (String var4 : var2) {
            Conditions.message(S.d("qYcEfkYEbM0zncEOI7A=", 1106099318), var4);
         }
      }

      if (var1.entity == ave.A().h && this.anyEnabled()) {
         this.callAll(S.d("o2yCCb9NWNbzM/HSUJOPVIbvdquqtA==", 317321002), Entity.of(var1.entity));
      }
   }

   @SubscribeEvent
   public void onDisconnect(ClientDisconnectEvent var1) {
      if (this.anyEnabled()) {
         this.callAll(S.d("RYX5aURABnIE9qSikbFpE1e6FBv2CFzf", 2113579446));
      }
   }

   public static boolean onPacketSent(ff<?> var0) {
      ScriptManager var1 = instance;
      return var1 != null && !sendingNoEvent && var1.anyEnabled()
         ? !var1.askAll(S.d("eLpz8bToFpq/Gipj1dJDHJ2oz/4RgpZu", -1817391670), Packets.sent(var0))
         : false;
   }

   private void onPacketReceived(ff<?> var1) {
      if (this.anyEnabled()) {
         this.askAll(S.d("qA/6AqAW9fgrMAnmUISSJX91B6btgWXffuC4kiSlFDI=", -973952002), Packets.received(var1));
      }
   }

   public static void onPostMotion() {
      ScriptManager var0 = instance;
      if (var0 != null && var0.anyEnabled()) {
         var0.callAll(S.d("AOQ8+QViKJyrBDaGsdzcz4D1bmeVbFFb", -1927580160));
      }
   }

   public static void adjustInput(beu var0) {
      if (ScriptDefaults.client.forward != null) {
         var0.b = ScriptDefaults.client.forward;
      }

      if (ScriptDefaults.client.strafe != null) {
         var0.a = ScriptDefaults.client.strafe;
      }

      if (ScriptDefaults.client.jump != null) {
         var0.c = ScriptDefaults.client.jump;
      }

      if (ScriptDefaults.client.sneak != null) {
         var0.d = ScriptDefaults.client.sneak;
      }
   }

   String data(String var1) {
      return !this.configuration.getCategory(S.d("JDYFFSzMwkhr7lwP6VDcx1jAa9JTYg==", -1218454669)).containsKey(var1)
         ? null
         : this.configuration.get(S.d("vwun7ZNN0eKP6h+r6UlmBErw4CCREA==", 1313636716), var1, "").getString();
   }

   void setData(String var1, String var2) {
      this.configuration.get(S.d("uFtDWJdvzlfP5fOfQhpIB5oj9V5EyA==", 738723847), var1, "").set(var2 == null ? "" : var2);
      this.configuration.save();
   }

   static void message(String var0) {
      if (ave.A().h == null) {
         if (unseen.size() < 20) {
            unseen.add(ScriptDefaults.util.color(var0));
         }
      } else {
         Conditions.message(S.d("UhL5XmmrGBSUc9L8KrE=", -1916479705), ScriptDefaults.util.color(var0));
      }

      LogManager.getLogger(S.d("TM+TKsZ5zzDUCmzB4CLx8BDdMmBxegeqf+g=", 1466622723)).info(ScriptDefaults.util.strip(ScriptDefaults.util.color(var0)));
   }
}
