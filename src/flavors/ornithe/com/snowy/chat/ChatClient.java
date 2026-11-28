package com.snowy.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.snowy.auth.Hwid;
import com.snowy.auth.S;
import com.snowy.auth.SnowyName;
import com.snowy.util.Conditions;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import net.minecraft.client.Minecraft;

public final class ChatClient {
   private static final ChatClient INSTANCE = new ChatClient();
   private static final int KEEP = 300;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("YbJ5pozSAHxh2uvVMH7lGHfpuRbEYw==", -217749998));
         var2.setDaemon(true);
         return var2;
      }
   });
   private volatile String token;
   private volatile String myName = "";
   private volatile String status = "";
   private volatile boolean screenOpen;
   private volatile String viewing;
   private volatile boolean signInFailed;
   private volatile boolean needsName;
   private volatile String lastDmFrom = "";
   private long last;
   private int ver;
   private boolean loaded;
   private Thread poller;
   private final Map<String, List<ChatClient.Message>> convs = new LinkedHashMap<>();
   private final Map<String, Integer> unread = new HashMap<>();
   private List<ChatClient.Friend> friends = new ArrayList<>();
   private List<String> incoming = new ArrayList<>();
   private List<String> outgoing = new ArrayList<>();
   private List<ChatClient.Group> groups = new ArrayList<>();

   public static ChatClient get() {
      return INSTANCE;
   }

   private ChatClient() {
   }

   public String myName() {
      return this.myName;
   }

   public String status() {
      return this.status;
   }

   public boolean signedIn() {
      return this.token != null;
   }

   public boolean needsName() {
      return this.needsName;
   }

   public void chooseName(final String var1) {
      this.start();
      this.worker
         .execute(
            new Runnable() {
               @Override
               public void run() {
                  SnowyName.Result var1x = SnowyName.set(Minecraft.m_20213497().f_25803373, var1);
                  if (var1x.error != null) {
                     ChatClient.this.status = S.d("D29tW/fckf/Y1vaMjoQDl+JIDuc=", -1948014602).equals(var1x.error)
                        ? S.d("TNpB+zSCl39Wsis/TCeE0YOqwd+1Re9NHXvAzZJP80OKkbxxhnXnEm7HMOYhZ+8xGG2mtOx5sk8uZTBrjeqqjA==", -664319059)
                        : S.d("TL7thZUJRlfanVhhVCh9ep/30b+Tv3OgN7fbc4xG", -1102350821) + var1x.error;
                  } else {
                     ChatClient.this.needsName = false;
                     ChatClient.this.signInFailed = false;
                     ChatClient.this.status = "";
                     if (ChatClient.this.ensureSignedIn()) {
                        ChatClient.this.pollNow();
                     }
                  }
               }
            }
         );
   }

   public synchronized List<ChatClient.Message> messages(String var1) {
      List var2 = this.convs.get(var1);
      return var2 == null ? Collections.emptyList() : new ArrayList<>(var2);
   }

   public synchronized int unread(String var1) {
      Integer var2 = this.unread.get(var1);
      return var2 == null ? 0 : var2;
   }

   public synchronized List<ChatClient.Friend> friends() {
      return new ArrayList<>(this.friends);
   }

   public synchronized List<String> incoming() {
      return new ArrayList<>(this.incoming);
   }

   public synchronized List<String> outgoing() {
      return new ArrayList<>(this.outgoing);
   }

   public synchronized List<ChatClient.Group> groups() {
      return new ArrayList<>(this.groups);
   }

   public void screen(boolean var1, String var2) {
      this.screenOpen = var1;
      this.viewing = var1 ? var2 : null;
      if (var1 && var2 != null) {
         synchronized (this) {
            this.unread.remove(var2);
         }
      }

      if (var1) {
         this.signInFailed = false;
         this.start();
      }
   }

   public void send(String var1, String var2) {
      this.call(S.d("KqpqMltAaDWiBrFyoCXyQB3gZOk=", -498390290), obj(S.d("zxYeKnZVJ+w=", -1459739838), var1, S.d("aujLca2qDIw=", 92723724), var2), true);
   }

   public boolean handleChatInput(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(S.d("Vhwu9nOD", -1602509063))) {
         String var8 = var1.substring(3).trim();
         int var4 = var8.indexOf(32);
         if (var4 <= 0) {
            this.echo(S.d("wzBj5UXCA5DUcQIdY/0pUS3AKBbH5yC4fLwv+SFVR4WVmKW/lDPmdCOF1Xjyrtyo/8dkggQr74YfSX7y", -977750865));
            return true;
         }

         String var5 = var8.substring(0, var4);
         String var6 = var8.substring(var4 + 1).trim();
         if (!var6.isEmpty()) {
            this.send(S.d("DQuGcZso", -284294259) + var5, var6);
            this.echo(S.d("6KbyUUnrIsNa3j5LxGxFVA==", -1643673198) + var5 + S.d("iNdrYRzwMjyN9BLm", -969949974) + var6);
         }

         return true;
      } else if (var2.startsWith(S.d("+0CDzBLp", -1621527704))) {
         String var7 = var1.substring(3).trim();
         if (var7.isEmpty()) {
            return true;
         } else if (this.lastDmFrom.isEmpty()) {
            this.echo(S.d("MRUmG1SW4C0OrEFoUO0LUVQM1hUN1Kpatufhk6dGfR2t0YJimxfTL2UzVqOFiEafs29RnrqHpgoREg==", 329860681));
            return true;
         } else {
            this.send(S.d("wQynGax4", -727989265) + this.lastDmFrom, var7);
            this.echo(S.d("hx1Ce1Cs3huCFYiv/IAfAQ==", 669963522) + this.lastDmFrom + S.d("KTbCg458gUGuUTBt", -120759072) + var7);
            return true;
         }
      } else if (var1.startsWith(S.d("1y1ozg==", 1292103362))) {
         String var3 = var1.substring(2).trim();
         if (!var3.isEmpty()) {
            this.send(S.d("UxIw4uyLr6BMeoSW", 326275303), var3);
            this.echo(S.d("jyS3D61k6anpSQ45MDEuROURn5oSEDKCDlBzZDZZ3t2qDPMOCZVahg==", -2023045594) + var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private void echo(String var1) {
      Conditions.message(S.d("UnK7hSCSDmk=", 1778505461), var1);
   }

   public void friend(String var1, String var2) {
      this.call(
         S.d("0x6LfptHJSKsdkjwksEkPZHLNJ0crAh2", 417039384), obj(S.d("NyW0AD0s7QHCmjpP", -1091115853), var1, S.d("H2OEEdlVsoo=", 1427814750), var2), true
      );
   }

   public void createGroup(String var1, List<String> var2) {
      JsonObject var3 = obj(S.d("v27pbrK+474fcZ2u", -2071152415), S.d("s01kiXZr1ZekPFFw", 1477030707), S.d("h059XjPIo8c=", -1783640864), var1);
      JsonArray var4 = new JsonArray();

      for (String var6 : var2) {
         var4.add(new JsonPrimitive(var6));
      }

      var3.add(S.d("hl9jKm/AhxXifhlOpUc=", 87236332), var4);
      this.call(S.d("EB9Of729o0DLJE1gnDcWFTAoCgV9xw==", 232758462), var3, true);
   }

   public void leaveGroup(int var1) {
      JsonObject var2 = obj(S.d("u7b7IZbNBMuHKxq5", -817193997), S.d("GonKDgJ7VBkxqg==", -235141257));
      var2.addProperty(S.d("Acyjdg==", 595550367), var1);
      this.call(S.d("NIZD4Mhxv/2wphlFSp75hO58Gt4xlg==", 1184908619), var2, true);
   }

   public void addToGroup(int var1, String var2) {
      JsonObject var3 = obj(S.d("2BrqiWsj6UECtjIW", -1140965972), S.d("RcSZkB0R", 2060281949), S.d("sI24RvUCiLc=", 544466280), var2);
      var3.addProperty(S.d("/4C7gg==", 251337712), var1);
      this.call(S.d("690isqAYeahXePgx53rUM0MaCxPK6g==", 204453585), var3, true);
   }

   private void call(final String var1, final JsonObject var2, final boolean var3) {
      this.start();
      this.worker.execute(new Runnable() {
         @Override
         public void run() {
            if (ChatClient.this.ensureSignedIn()) {
               JsonObject var1x = ChatClient.post(var1, var2, ChatClient.this.token);
               if (var1x != null && var1x.has(S.d("APR0EArk7OhkZg==", -1474263955))) {
                  ChatClient.this.status = var1x.get(S.d("lE8Zo1OJmhvB2Q==", -223354462)).getAsString();
               } else if (var1x != null) {
                  ChatClient.this.status = "";
               }

               if (var3) {
                  ChatClient.this.pollNow();
               }
            }
         }
      });
   }

   public synchronized void start() {
      if (this.poller == null || !this.poller.isAlive()) {
         this.poller = new Thread(new Runnable() {
            @Override
            public void run() {
               while (true) {
                  try {
                     if (ChatClient.this.screenOpen || ChatSettings.popupsWanted()) {
                        ChatClient.this.worker.submit(new Runnable() {
                           @Override
                           public void run() {
                              if (ChatClient.this.ensureSignedIn()) {
                                 ChatClient.this.pollNow();
                              }
                           }
                        }).get();
                     }

                     Thread.sleep(ChatClient.this.screenOpen ? 2000L : 15000L);
                  } catch (InterruptedException var4) {
                     return;
                  } catch (Throwable var5) {
                     try {
                        Thread.sleep(8000L);
                     } catch (InterruptedException var3) {
                        return;
                     }
                  }
               }
            }
         }, S.d("011xoP9u3e+1MGGyWvjMax1To/NDXhsmtvc/ffS1suI=", 1407889660));
         this.poller.setDaemon(true);
         this.poller.start();
      }
   }

   private boolean ensureSignedIn() {
      if (this.token != null) {
         return true;
      } else if (this.signInFailed) {
         return false;
      } else {
         Minecraft var1 = Minecraft.m_20213497();
         String var2 = SnowyName.key(var1.f_25803373);
         if (var2 == null) {
            this.status = S.d("lqqgF7k+BiUVtrPtLO0LoKaxcX4eyP5vMfDC4qgQpJlBZnb3mYoWuQ==", 136591917);
            this.signInFailed = true;
            return false;
         } else {
            JsonObject var3 = post(
               S.d("/sycw9SAcKb/qSr/fa+EwiXmmNXGlw==", 1905330943), obj(S.d("xDR6eKfX", 1722043374), var2, S.d("9nuJB/YQzCg=", 226803235), Hwid.get()), null
            );
            if (var3 != null
               && var3.has(S.d("EtWwsQff5F4KPA==", -1842187299))
               && S.d("5eggHconvFMaKHL3obc=", 1089615932).equals(var3.get(S.d("R5XY4hq3mB4+hA==", -446731813)).getAsString())) {
               this.needsName = true;
               this.status = "";
               this.signInFailed = true;
               return false;
            } else if (var3 != null && var3.has(S.d("qfy9x6Il6VWFTA==", -933875670))) {
               this.token = var3.get(S.d("YgM2gJQFJZQlUg==", 1426738975)).getAsString();
               this.myName = var3.getAsJsonObject(S.d("nSlAZQ==", -419172777)).get(S.d("rYi1eP+jVTk=", 1013942513)).getAsString();
               this.status = "";
               return true;
            } else {
               this.status = var3 != null && var3.has(S.d("MJa11jNtChVVyQ==", 764026564))
                  ? S.d("cWiUu0hOR/3NRJP3S4qVPwjgMTWExi7e+np53LYE", -2102697057) + var3.get(S.d("+52G0HztbwLjvQ==", 36181806)).getAsString()
                  : S.d("h1a3vPEKepFWi4ZWCufYnuRTN3DJ4VlHYHVs+BwgiGErhqIzywDjYZ4ufgsLnH16TIPazxBT", -44895910);
               this.signInFailed = var3 != null;
               return false;
            }
         }
      }
   }

   private void pollNow() {
      JsonObject var1 = new JsonObject();
      long var2;
      int var4;
      synchronized (this) {
         var2 = this.last;
         var4 = this.ver;
      }

      var1.addProperty(S.d("vUGAesTrn20phg==", 2019507851), var2);
      var1.addProperty(S.d("lVVe7Kc7", -261642509), var4);
      JsonObject var5 = post(S.d("UMz3Yx4apH02FxHUI+Ky6G/chbU=", 1374080530), var1, this.token);
      if (var5 != null) {
         if (var5.has(S.d("1JzCqGaKoSJzuQ==", -373305708))) {
            if (S.d("L/LcYdG9BMRaH8f0psKZbOUvdtA=", -1562634739).equals(var5.get(S.d("+1Cpk8IHRYFpuQ==", 801662233)).getAsString())) {
               this.token = null;
            }
         } else {
            ArrayList var6 = new ArrayList();
            synchronized (this) {
               for (JsonElement var9 : var5.getAsJsonArray(S.d("gDu1Qma2xIjZFWKmDjzCvQ==", -800001925))) {
                  JsonObject var10 = var9.getAsJsonObject();
                  ChatClient.Message var11 = new ChatClient.Message(
                     var10.get(S.d("vmBHyQ==", 416598309)).getAsLong(),
                     var10.get(S.d("8pvwpzTOGoY=", -1622069045)).getAsString(),
                     var10.get(S.d("EPGPxOhmPcU=", -299249251)).getAsString(),
                     var10.get(S.d("Ot9LpfwCGkw=", 1380176644)).getAsString(),
                     var10.get(S.d("LhxpYw==", -1829707331)).getAsLong()
                  );
                  List var12 = this.convs.get(var11.conv);
                  if (var12 == null) {
                     var12 = new ArrayList();
                     this.convs.put(var11.conv, var12);
                  }

                  if (var12.isEmpty() || ((ChatClient.Message)var12.get(var12.size() - 1)).id < var11.id) {
                     var12.add(var11);

                     while (var12.size() > 300) {
                        var12.remove(0);
                     }

                     if (this.loaded && !var11.from.equalsIgnoreCase(this.myName)) {
                        var6.add(var11);
                        if (var11.conv.startsWith(S.d("XS3AnfmP", -1051006547))) {
                           this.lastDmFrom = var11.from;
                        }

                        if (!var11.conv.equals(this.viewing)) {
                           Integer var13 = this.unread.get(var11.conv);
                           this.unread.put(var11.conv, var13 == null ? 1 : var13 + 1);
                        }
                     }
                  }
               }

               this.last = Math.max(this.last, var5.get(S.d("xgwBqKiz424=", -2017486007)).getAsLong());
               this.ver = var5.get(S.d("W3EUsbTL", 1004753637)).getAsInt();
               if (var5.has(S.d("8kWuO+EqjMT3pw==", -1440599235))) {
                  this.readState(var5.getAsJsonObject(S.d("LGpOVCjQsZNrgA==", 243578686)));
               }

               this.loaded = true;
            }

            for (ChatClient.Message var17 : var6) {
               if (!var17.conv.equals(this.viewing)) {
                  ChatSettings.popUp(this, var17);
               }
            }
         }
      }
   }

   private void readState(JsonObject var1) {
      this.myName = var1.getAsJsonObject(S.d("t0PH2w==", 1534261884)).get(S.d("sdG3c9OQrSE=", -1252918941)).getAsString();
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray(S.d("ez2oHB6xxYEc8yy7ylM=", 1833179962))) {
         JsonObject var5 = var4.getAsJsonObject();
         var2.add(new ChatClient.Friend(var5.get(S.d("ki2XCLa20NE=", 69147535)).getAsString(), var5.get(S.d("Pu6bnf75K+5U1hZI", 447786303)).getAsBoolean()));
      }

      this.friends = var2;
      this.incoming = strings(var1.getAsJsonArray(S.d("BR0APG8yi+eQqrDC8ToCJA==", 1884244053)));
      this.outgoing = strings(var1.getAsJsonArray(S.d("pHrYKbgc6fXLhI07yCmcgA==", 114583093)));
      ArrayList var7 = new ArrayList();

      for (JsonElement var9 : var1.getAsJsonArray(S.d("5I4a1+4pjztJeC46", 1437216346))) {
         JsonObject var6 = var9.getAsJsonObject();
         var7.add(
            new ChatClient.Group(
               var6.get(S.d("QgzTyA==", 638722201)).getAsInt(),
               var6.get(S.d("845T3uoJ4ww=", 147835619)).getAsString(),
               var6.has(S.d("NjyhHzpqGsj8yA==", -378369265)) && !var6.get(S.d("TW+DEGkR6qYgfQ==", -1789123223)).isJsonNull()
                  ? var6.get(S.d("Qyis/wKP0pSamg==", -1587586270)).getAsString()
                  : "",
               strings(var6.getAsJsonArray(S.d("WMgZX1PDonjq/P51Jro=", -620826991)))
            )
         );
      }

      this.groups = var7;
   }

   public synchronized String title(String var1) {
      if (S.d("EltZ1Qi219eZfxEY", 525511099).equals(var1)) {
         return S.d("6ilBlL+VpZqOhdwp", 1054703416);
      }

      if (var1.startsWith(S.d("j2t/4y7z", -1691583275))) {
         return var1.substring(3);
      }

      if (var1.startsWith(S.d("zIzTvxZdnwYK9/7Q", 295102587))) {
         for (ChatClient.Group var3 : this.groups) {
            if (var1.equals(S.d("zxBY5l/8Lgw0TCLs", -1336590027) + var3.id)) {
               return var3.name;
            }
         }

         return S.d("WkUxOXxZkyVOfA==", -775244839);
      } else {
         return var1;
      }
   }

   private static String base() {
      return SnowyName.base();
   }

   private static JsonObject post(String var0, JsonObject var1, String var2) {
      try {
         HttpURLConnection var3 = (HttpURLConnection)new URL(base() + var0).openConnection();
         var3.setRequestMethod(S.d("v7NE7zWdZVM=", -1523652566));
         var3.setConnectTimeout(8000);
         var3.setReadTimeout(8000);
         var3.setDoOutput(true);
         var3.setRequestProperty(S.d("/XBqHBL4+/LM9jc2EdHxq5nYShufcQpM", 997927650), S.d("9yYOdxor7kF9A/SAQQBta5dAp5Si5195JsaUX5FlfD0=", -401616718));
         var3.setRequestProperty(S.d("TQ+8AXnYvGifVx4JD7YXPuxXFWs=", 405114903), S.d("C4RRs61qLgBkqtOJPDCbURXanHw=", -409769884));
         if (var2 != null) {
            var3.setRequestProperty(S.d("kKPDmtt/4ne/5oCqr5JWvKMw8ZbamhGD", 457584358), var2);
         }

         OutputStream var4 = var3.getOutputStream();

         try {
            var4.write(var1.toString().getBytes(StandardCharsets.UTF_8));
         } finally {
            var4.close();
         }

         int var5 = var3.getResponseCode();
         InputStream var6 = var5 >= 400 ? var3.getErrorStream() : var3.getInputStream();
         if (var6 == null) {
            return null;
         }

         ByteArrayOutputStream var7 = new ByteArrayOutputStream();
         byte[] var8 = new byte[4096];

         int var9;
         try {
            while ((var9 = var6.read(var8)) != -1) {
               var7.write(var8, 0, var9);
            }
         } finally {
            var6.close();
         }

         JsonElement var20 = new JsonParser().parse(new String(var7.toByteArray(), StandardCharsets.UTF_8));
         return var20.isJsonObject() ? var20.getAsJsonObject() : null;
      } catch (Exception var19) {
         return null;
      }
   }

   private static JsonObject obj(String... var0) {
      JsonObject var1 = new JsonObject();

      for (byte var2 = 0; var2 + 1 < var0.length; var2 += 2) {
         var1.addProperty(var0[var2], var0[var2 + 1]);
      }

      return var1;
   }

   private static List<String> strings(JsonArray var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (JsonElement var3 : var0) {
            var1.add(var3.getAsString());
         }
      }

      return var1;
   }

   public static final class Friend {
      public final String name;
      public final boolean online;

      Friend(String var1, boolean var2) {
         this.name = var1;
         this.online = var2;
      }
   }

   public static final class Group {
      public final int id;
      public final String name;
      public final String owner;
      public final List<String> members;

      Group(int var1, String var2, String var3, List<String> var4) {
         this.id = var1;
         this.name = var2;
         this.owner = var3;
         this.members = var4;
      }
   }

   public static final class Message {
      public final long id;
      public final String conv;
      public final String from;
      public final String text;
      public final long at;

      Message(long var1, String var3, String var4, String var5, long var6) {
         this.id = var1;
         this.conv = var3;
         this.from = var4;
         this.text = var5;
         this.at = var6;
      }
   }
}
