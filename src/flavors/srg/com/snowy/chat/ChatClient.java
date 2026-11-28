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
         Thread var2 = new Thread(var1, S.d("gWECpVMWRvXV9beR6eHwZJHCeECXmg==", 845022785));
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
                  SnowyName.Result var1x = SnowyName.set(Minecraft.func_71410_x().field_71412_D, var1);
                  if (var1x.error != null) {
                     ChatClient.this.status = S.d("NWnUy4bnRNbEA3JKUDlxOdO3vmw=", 1266444852).equals(var1x.error)
                        ? S.d("XLiYd5Q7SGu/0t3Z+uY3vAoL6uFHOWWgS4KVJy0xR+I0j5obAvd/9VMkjmhbyZH/k+hZclsyWOSrcliYhJ1Y9w==", -2042039551)
                        : S.d("yDcbw35zWMKDWKJX254bq4yrPD8bIKubkHbHqpls", 1546065524) + var1x.error;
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
      this.call(S.d("KrbKxtpux3fdv+5sg5pI9ZMKI6A=", 1651897780), obj(S.d("J5uGLXy/6kE=", -541285783), var1, S.d("zFB602Mtq6k=", -718303723), var2), true);
   }

   public boolean handleChatInput(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(S.d("Ohb1zRs+", 616619680))) {
         String var8 = var1.substring(3).trim();
         int var4 = var8.indexOf(32);
         if (var4 <= 0) {
            this.echo(S.d("ZcyzkgnhNFOnmxMC05UE3TJkkVk4Kt218Sh84lmrZpt+KaHDgV4juG3ZBl1lfpcFWuW0p9Tg38mATTsp", -1599556073));
            return true;
         }

         String var5 = var8.substring(0, var4);
         String var6 = var8.substring(var4 + 1).trim();
         if (!var6.isEmpty()) {
            this.send(S.d("7fDNcaGB", -739147356) + var5, var6);
            this.echo(S.d("JFmfuJsYDD7wrPYLc72HVg==", -2111335981) + var5 + S.d("EJa0bUVWqQYHMbH8", 1874313780) + var6);
         }

         return true;
      } else if (var2.startsWith(S.d("ddFDLk8/", -1812483969))) {
         String var7 = var1.substring(3).trim();
         if (var7.isEmpty()) {
            return true;
         } else if (this.lastDmFrom.isEmpty()) {
            this.echo(S.d("jq+bsRSL15NcxKYJdkfxzN5nF3Wvsfmeh0KX37s2qvX/O2OHMyJwhDTN8ToDBQOtRquAMVsmt6GsFw==", 690129088));
            return true;
         } else {
            this.send(S.d("hzBoyvCd", 2059146855) + this.lastDmFrom, var7);
            this.echo(S.d("nUTonJzBFGEM81Zlr2A6bg==", -1692342366) + this.lastDmFrom + S.d("XxVlK37NZThjc+ji", -859498050) + var7);
            return true;
         }
      } else if (var1.startsWith(S.d("VNJU8Q==", -1299453572))) {
         String var3 = var1.substring(2).trim();
         if (!var3.isEmpty()) {
            this.send(S.d("vPIBi8QuLXrFh7iw", -501981662), var3);
            this.echo(S.d("wqeVqo0W3jRt249ZPq1gsBQucth6vhU0el7i86rNoiEvRbnRPpcwbQ==", -302536240) + var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private void echo(String var1) {
      Conditions.message(S.d("UCHPK6aG66w=", -488778814), var1);
   }

   public void friend(String var1, String var2) {
      this.call(
         S.d("7AcIcvjhh8d+45KMLHXvsGPC3NXQwXWQ", -209163200), obj(S.d("4oczbJm3Th9EDicB", 1582561914), var1, S.d("tHPToLgxSPY=", -373440218), var2), true
      );
   }

   public void createGroup(String var1, List<String> var2) {
      JsonObject var3 = obj(S.d("ibQ3JwryV7AmmEkx", 2027591282), S.d("mFVxYi/Tut5KwsLR", 1443777118), S.d("onN3qMm0vRU=", -1500720390), var1);
      JsonArray var4 = new JsonArray();

      for (String var6 : var2) {
         var4.add(new JsonPrimitive(var6));
      }

      var3.add(S.d("abdu1v535V8xIWbsw48=", 766996852), var4);
      this.call(S.d("duUcRqABusLILNF55hjpKBi7wNheSA==", 338317756), var3, true);
   }

   public void leaveGroup(int var1) {
      JsonObject var2 = obj(S.d("b5LeTw05KpUhOP2B", 1034479770), S.d("9bYselU/aUPWBQ==", 1582704506));
      var2.addProperty(S.d("kuFlKw==", -1037946350), var1);
      this.call(S.d("8CfFHjoWb9yX0HXbh1zpUKG8NHDCCw==", 2006457582), var2, true);
   }

   public void addToGroup(int var1, String var2) {
      JsonObject var3 = obj(S.d("2o0gmBU54k8XYzdw", 1626682860), S.d("hgFe32Q9", 1100284304), S.d("ecJPc3Goprk=", 23802952), var2);
      var3.addProperty(S.d("5LcRhw==", -2005907643), var1);
      this.call(S.d("T4bNYHPbiQ8caSG21ecsj4C2fwI0FA==", 1203679875), var3, true);
   }

   private void call(final String var1, final JsonObject var2, final boolean var3) {
      this.start();
      this.worker.execute(new Runnable() {
         @Override
         public void run() {
            if (ChatClient.this.ensureSignedIn()) {
               JsonObject var1x = ChatClient.post(var1, var2, ChatClient.this.token);
               if (var1x != null && var1x.has(S.d("oIfCTNuifMyxqQ==", 513893286))) {
                  ChatClient.this.status = var1x.get(S.d("L/E4wRCAVpQdSQ==", 1802368759)).getAsString();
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
         }, S.d("qV/ebze1NiqZDjtk0A/cQC59ga/+SKk9DBjWvLsgLfY=", -623523514));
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
         Minecraft var1 = Minecraft.func_71410_x();
         String var2 = SnowyName.key(var1.field_71412_D);
         if (var2 == null) {
            this.status = S.d("NbBz72P261D9tK17oojycU7Sc0G/nOpMIPyG6ds4TOeht3CzmF5J+A==", -438473744);
            this.signInFailed = true;
            return false;
         } else {
            JsonObject var3 = post(
               S.d("wpmz0cv6vWaSoBRKIbxEfy5rCXtkkw==", -326279741), obj(S.d("yBF5dov3", -2127076595), var2, S.d("gnmsdwvQrK4=", 408809740), Hwid.get()), null
            );
            if (var3 != null
               && var3.has(S.d("+nbN77FU+voDiA==", 2140470874))
               && S.d("JzI+t+unupQ77iUA0SM=", -355517883).equals(var3.get(S.d("1tHjpm+9ujaktg==", 1822766133)).getAsString())) {
               this.needsName = true;
               this.status = "";
               this.signInFailed = true;
               return false;
            } else if (var3 != null && var3.has(S.d("xw6rPZCMOx3msQ==", -1156059920))) {
               this.token = var3.get(S.d("it5MjhDa/xogUQ==", -1709931240)).getAsString();
               this.myName = var3.getAsJsonObject(S.d("GHyaog==", 1403496506)).get(S.d("4uYhe1JfD7U=", 2126526957)).getAsString();
               this.status = "";
               return true;
            } else {
               this.status = var3 != null && var3.has(S.d("oGrzS9AQtt3bCg==", 721435503))
                  ? S.d("qfHs5AhsqjJBqV0yw17/b5rZmPPWtU9DFsZLJjYM", 1695248340) + var3.get(S.d("KAnaScTYxwRJIA==", 1535349357)).getAsString()
                  : S.d("LbL/7yVV0/PArJSO/N7I6o5Lsolj/rc+6HWSOfkR5UTzP45PhWPTgWCkMEVHliASdd5FxCkU", -303372020);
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

      var1.addProperty(S.d("f3kkECmIkCQIdw==", 657650494), var2);
      var1.addProperty(S.d("lQi/qIuL", 1407174880), var4);
      JsonObject var5 = post(S.d("Br18NmUw172iMXntzNZZfgokgLc=", 621004504), var1, this.token);
      if (var5 != null) {
         if (var5.has(S.d("pItoiVJPJlbz7w==", -710507782))) {
            if (S.d("S4DWnMZN8WlaGIvm3fMJ60q36g8=", -1876587490).equals(var5.get(S.d("u5wibDfyhE4AkQ==", 1300590551)).getAsString())) {
               this.token = null;
            }
         } else {
            ArrayList var6 = new ArrayList();
            synchronized (this) {
               for (JsonElement var9 : var5.getAsJsonArray(S.d("sJM6PJFc/gQXaAu/5fjTIQ==", -18684745))) {
                  JsonObject var10 = var9.getAsJsonObject();
                  ChatClient.Message var11 = new ChatClient.Message(
                     var10.get(S.d("C+/bpQ==", 343715435)).getAsLong(),
                     var10.get(S.d("OHGJKH47rwo=", -1975921876)).getAsString(),
                     var10.get(S.d("arvO0jFLBIU=", 658499769)).getAsString(),
                     var10.get(S.d("KJd274aub/8=", -1419806244)).getAsString(),
                     var10.get(S.d("t18sOQ==", -687147416)).getAsLong()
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
                        if (var11.conv.startsWith(S.d("Q6BsRaY2", -127221175))) {
                           this.lastDmFrom = var11.from;
                        }

                        if (!var11.conv.equals(this.viewing)) {
                           Integer var13 = this.unread.get(var11.conv);
                           this.unread.put(var11.conv, var13 == null ? 1 : var13 + 1);
                        }
                     }
                  }
               }

               this.last = Math.max(this.last, var5.get(S.d("OAW1oc9Mu8Y=", 1173237840)).getAsLong());
               this.ver = var5.get(S.d("RzjdRxA5", 384321503)).getAsInt();
               if (var5.has(S.d("GdADrzq0V3+/Ew==", 410806133))) {
                  this.readState(var5.getAsJsonObject(S.d("F9a8+SLV2mu/rg==", -727896984)));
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
      this.myName = var1.getAsJsonObject(S.d("Hf8i3Q==", -129565674)).get(S.d("Hf80qohGRVc=", -1500980802)).getAsString();
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray(S.d("xM7yPNv/hKZ/aOISqns=", -1031420498))) {
         JsonObject var5 = var4.getAsJsonObject();
         var2.add(new ChatClient.Friend(var5.get(S.d("l/emTZ9/uWY=", 1742369669)).getAsString(), var5.get(S.d("fIw2Qwu8ZL+p/D3c", 2084662045)).getAsBoolean()));
      }

      this.friends = var2;
      this.incoming = strings(var1.getAsJsonArray(S.d("Siv0luhqDdF3nmdpfBDY+w==", 1587129582)));
      this.outgoing = strings(var1.getAsJsonArray(S.d("8yGpo+70E04rpdWkg47XXg==", -1581317548)));
      ArrayList var7 = new ArrayList();

      for (JsonElement var9 : var1.getAsJsonArray(S.d("BvcGim6VUUsz+yXS", -2119423531))) {
         JsonObject var6 = var9.getAsJsonObject();
         var7.add(
            new ChatClient.Group(
               var6.get(S.d("cXje8g==", -1747099341)).getAsInt(),
               var6.get(S.d("iXbRmJcYud0=", 790714291)).getAsString(),
               var6.has(S.d("n91vhtxz2hQoww==", 1625294215)) && !var6.get(S.d("MbzS+OxVteMplw==", 116658750)).isJsonNull()
                  ? var6.get(S.d("O/DMjhF6s6/dAA==", 2121527360)).getAsString()
                  : "",
               strings(var6.getAsJsonArray(S.d("X23bDkCrIQoaHv+y39Y=", -1242480463)))
            )
         );
      }

      this.groups = var7;
   }

   public synchronized String title(String var1) {
      if (S.d("47E6OCvCjqkWnCry", -1873162156).equals(var1)) {
         return S.d("cO9B2dsbUJqX8DUN", -1772145655);
      }

      if (var1.startsWith(S.d("mXxEXPeE", 2069525491))) {
         return var1.substring(3);
      }

      if (var1.startsWith(S.d("s36wgV/YBbs/kPRo", 605928385))) {
         for (ChatClient.Group var3 : this.groups) {
            if (var1.equals(S.d("9DjaV7CHWZayzqav", -1345242382) + var3.id)) {
               return var3.name;
            }
         }

         return S.d("HGV6rTe0ThVJHg==", 927593941);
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
         var3.setRequestMethod(S.d("gRhgXDhk+7M=", -903265379));
         var3.setConnectTimeout(8000);
         var3.setReadTimeout(8000);
         var3.setDoOutput(true);
         var3.setRequestProperty(S.d("s1nEauUplFIE1BPf5GYN/bCz60ZjVll1", -1910857720), S.d("N4d87T2Lku2rtP81oG5jFJY5V2TQa2/fwW4z5MLqDfQ=", -1416572087));
         var3.setRequestProperty(S.d("OG21wCHKmdeIkRoWkRk+yHV0Dz0=", -1428786226), S.d("1vSjGzCXep571RxGoNm05gB9gNY=", -1096737188));
         if (var2 != null) {
            var3.setRequestProperty(S.d("8JOOdF41jhB4Ic7RAlZocZMR2jcP4hAw", -255677626), var2);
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
