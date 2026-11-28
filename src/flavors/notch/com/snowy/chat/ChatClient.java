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

public final class ChatClient {
   private static final ChatClient INSTANCE = new ChatClient();
   private static final int KEEP = 300;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, S.d("KyYFrUfknWnh6PKQV1pcWVSteGP5/Q==", 239415875));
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
                  SnowyName.Result var1x = SnowyName.set(ave.A().v, var1);
                  if (var1x.error != null) {
                     ChatClient.this.status = S.d("SvYXYn0gxhqSrf7fmy2ZDHkxxS0=", -2067065820).equals(var1x.error)
                        ? S.d("mIMWosGewkigMyETXOUU9Cq339/6cADCdk2u7WX/ZBUodt34a8iRIELuAqHZqWUPlxs7KgJ/sNvnX/TALVBBsQ==", -1810224188)
                        : S.d("YcNCEXlTqkuBi9MXbxSQb3RJEwmUTyhg/uUbFLsZ", -2123462200) + var1x.error;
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
      this.call(S.d("/yT4CtT0oBJli/0XGFK8+Md3LJ8=", -555462877), obj(S.d("w5hguIIBqJQ=", -1168922624), var1, S.d("xx/j02lU/u4=", -1190394877), var2), true);
   }

   public boolean handleChatInput(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(S.d("bVCVseQR", 2022233152))) {
         String var8 = var1.substring(3).trim();
         int var4 = var8.indexOf(32);
         if (var4 <= 0) {
            this.echo(S.d("UntYyi6LywHSTTZ+NEUfjCfhRgnhB8ByXwHYcxPkaxYVTTwB2kTPg3B1mPP2gkYFhrvXJxqZEsCwm973", 2138165752));
            return true;
         }

         String var5 = var8.substring(0, var4);
         String var6 = var8.substring(var4 + 1).trim();
         if (!var6.isEmpty()) {
            this.send(S.d("eZJdn/1l", 2119852342) + var5, var6);
            this.echo(S.d("QpnX1ag6UMZK2iX4bh82pg==", -741976098) + var5 + S.d("w+sYDFxVZZgVwE2f", -1552312019) + var6);
         }

         return true;
      } else if (var2.startsWith(S.d("vWhnh3eV", 734017966))) {
         String var7 = var1.substring(3).trim();
         if (var7.isEmpty()) {
            return true;
         } else if (this.lastDmFrom.isEmpty()) {
            this.echo(S.d("Sos7uEYt4QgbjR9/y3hSu7wNaoOPfrWDcZMosxA9pQWBBUVs8o0EMijp4zOmMNvpIFfQbR/9oKMRWg==", 828051207));
            return true;
         } else {
            this.send(S.d("4o20hec9", 268625421) + this.lastDmFrom, var7);
            this.echo(S.d("UXypGPghaONbxp3+0HMO9w==", 272988487) + this.lastDmFrom + S.d("lhBnHjx3IFx4i5jQ", -1776736860) + var7);
            return true;
         }
      } else if (var1.startsWith(S.d("9Y0FCg==", 912526774))) {
         String var3 = var1.substring(2).trim();
         if (!var3.isEmpty()) {
            this.send(S.d("HWDoIJhQZGSa7iv+", -623949851), var3);
            this.echo(S.d("Y8wY5XEZh742XZfZ6AyI6N/ExOwTJ1JVvx2L44w5oSSlpn52AYu58A==", 1227779108) + var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private void echo(String var1) {
      Conditions.message(S.d("CpI9NA/s5Rc=", -565490387), var1);
   }

   public void friend(String var1, String var2) {
      this.call(
         S.d("jdS9uR2jqC+KYL/vhKdxJzM23N2HU0uQ", 1247763974), obj(S.d("ujCOFhuQxpVTjLEY", 2018997352), var1, S.d("Uq66YVxZNHs=", 1890703887), var2), true
      );
   }

   public void createGroup(String var1, List<String> var2) {
      JsonObject var3 = obj(S.d("HN4gtGXsRMCM7JnI", 899326614), S.d("8YY6X35/Yq9iuRDM", -797497875), S.d("YIr//42b13Q=", -1807596308), var1);
      JsonArray var4 = new JsonArray();

      for (String var6 : var2) {
         var4.add(new JsonPrimitive(var6));
      }

      var3.add(S.d("Ta8d2p41bKwWLJeklmo=", 1464364502), var4);
      this.call(S.d("2bQQfu28PiCUBoDQZrfPcjWoAxDKCw==", -1084153242), var3, true);
   }

   public void leaveGroup(int var1) {
      JsonObject var2 = obj(S.d("j4+zDM9nJ/FBBQ5z", -76216185), S.d("h5QJ3/GJylistw==", 893329406));
      var2.addProperty(S.d("HpYTCQ==", -1200574495), var1);
      this.call(S.d("rKlA5HlKJcQ3mvovhP1m0/fAi9XkIQ==", 1683411687), var2, true);
   }

   public void addToGroup(int var1, String var2) {
      JsonObject var3 = obj(S.d("OE9dMk0wsE5VMXeY", 2024442189), S.d("vY6dFX1I", -687280509), S.d("3hoyEjT/Qe0=", 727694982), var2);
      var3.addProperty(S.d("byzDVw==", -656689179), var1);
      this.call(S.d("VB1nOxPKDyU2yjV13bAty4hc3NogFg==", 1059057286), var3, true);
   }

   private void call(final String var1, final JsonObject var2, final boolean var3) {
      this.start();
      this.worker.execute(new Runnable() {
         @Override
         public void run() {
            if (ChatClient.this.ensureSignedIn()) {
               JsonObject var1x = ChatClient.post(var1, var2, ChatClient.this.token);
               if (var1x != null && var1x.has(S.d("7UBiIOuvU8z5jw==", 1467749321))) {
                  ChatClient.this.status = var1x.get(S.d("FHKQdQIxSyJUig==", -396917693)).getAsString();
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
         }, S.d("xxEssP99Y/PzD1iT3Epxk2lC0nuzJ7EKpaPSITU240Y=", 465616672));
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
         ave var1 = ave.A();
         String var2 = SnowyName.key(var1.v);
         if (var2 == null) {
            this.status = S.d("k0IEOvUIuLJZ7sxdfNZE4PkW9IDB8oIhNGpmrAYrgqC/fNX59eseLg==", 1838462876);
            this.signInFailed = true;
            return false;
         } else {
            JsonObject var3 = post(
               S.d("J3cMrQKa4hho20BkpRwa1tqaVXyBHA==", 2064039605), obj(S.d("6Ll0wkCS", -1884662019), var2, S.d("MkgbrZ4d89E=", -960185381), Hwid.get()), null
            );
            if (var3 != null
               && var3.has(S.d("v9X8/BhtNby8VQ==", -62871731))
               && S.d("Noub2TJHZdxIbTyHkO0=", 132703864).equals(var3.get(S.d("NiPKp1WBl3J36w==", -1889470733)).getAsString())) {
               this.needsName = true;
               this.status = "";
               this.signInFailed = true;
               return false;
            } else if (var3 != null && var3.has(S.d("NokKH8G5uU0jHA==", -1639033342))) {
               this.token = var3.get(S.d("0MQmZ3QJW2nC6w==", -126852969)).getAsString();
               this.myName = var3.getAsJsonObject(S.d("m9bm1g==", 1139402164)).get(S.d("mhEHT0fJ4vw=", 166492724)).getAsString();
               this.status = "";
               return true;
            } else {
               this.status = var3 != null && var3.has(S.d("6S/PofizbZk2aQ==", 1849561136))
                  ? S.d("eFN8oF1/HJ2pgPkjvcoPnHkE/QUf9k2Hqk/aS/ew", 413411489) + var3.get(S.d("oLGyGyHW7JLlBQ==", -252399529)).getAsString()
                  : S.d("JYHZhQBLTofZsD7Fe2jM3BDg/iEt3XZ67HHMZEO4cqnVDlxKk7O+/XPBQJD3AhHrZ7kg6BOu", -1603482549);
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

      var1.addProperty(S.d("550w/WPwk0Ty1g==", 1235185468), var2);
      var1.addProperty(S.d("4QPMgNSy", -619386588), var4);
      JsonObject var5 = post(S.d("Qleq8GwPt3+ks5UciH1nyPt1yzM=", 258792015), var1, this.token);
      if (var5 != null) {
         if (var5.has(S.d("XL+dwjWgjn++4g==", 1509706602))) {
            if (S.d("j7U5u2Y+0qyI7vyKINh7JCqxStg=", -1046132788).equals(var5.get(S.d("VAqpGRSSOZDcrw==", -585881438)).getAsString())) {
               this.token = null;
            }
         } else {
            ArrayList var6 = new ArrayList();
            synchronized (this) {
               for (JsonElement var9 : var5.getAsJsonArray(S.d("P5/omJO8ImXYoD5FXDzgdA==", 990830701))) {
                  JsonObject var10 = var9.getAsJsonObject();
                  ChatClient.Message var11 = new ChatClient.Message(
                     var10.get(S.d("NczIyw==", -875332448)).getAsLong(),
                     var10.get(S.d("9OU7d9UejQQ=", -1001520054)).getAsString(),
                     var10.get(S.d("VMjxBZE5+cY=", 1006338321)).getAsString(),
                     var10.get(S.d("lHIr607WxXQ=", -1923940119)).getAsString(),
                     var10.get(S.d("C9qfAA==", -618998408)).getAsLong()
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
                        if (var11.conv.startsWith(S.d("s9U+HDCC", 1383223166))) {
                           this.lastDmFrom = var11.from;
                        }

                        if (!var11.conv.equals(this.viewing)) {
                           Integer var13 = this.unread.get(var11.conv);
                           this.unread.put(var11.conv, var13 == null ? 1 : var13 + 1);
                        }
                     }
                  }
               }

               this.last = Math.max(this.last, var5.get(S.d("2KCOQNiiV/c=", -1321948670)).getAsLong());
               this.ver = var5.get(S.d("ktsG1rmD", 438344001)).getAsInt();
               if (var5.has(S.d("tdj+xTUgCmxCEw==", -769017595))) {
                  this.readState(var5.getAsJsonObject(S.d("FrIhhYuYggii0A==", 1358427661)));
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
      this.myName = var1.getAsJsonObject(S.d("m8h5+g==", 277967909)).get(S.d("l2EVY3O7nZg=", -93546083)).getAsString();
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray(S.d("EvpFJQ8UunpQ/Wp/s+s=", -1367530119))) {
         JsonObject var5 = var4.getAsJsonObject();
         var2.add(new ChatClient.Friend(var5.get(S.d("3ESpQAV6p2c=", -1960280543)).getAsString(), var5.get(S.d("LlX66w+xtyeR2uCC", 379040288)).getAsBoolean()));
      }

      this.friends = var2;
      this.incoming = strings(var1.getAsJsonArray(S.d("lxmZMofU/c4niKxjdT3AHw==", -785768689)));
      this.outgoing = strings(var1.getAsJsonArray(S.d("4rG/U3mRbgFtCwSYgs105A==", 343046946)));
      ArrayList var7 = new ArrayList();

      for (JsonElement var9 : var1.getAsJsonArray(S.d("zhwCVfAWNvZCyq/t", 1223103817))) {
         JsonObject var6 = var9.getAsJsonObject();
         var7.add(
            new ChatClient.Group(
               var6.get(S.d("kIVSrQ==", -681420127)).getAsInt(),
               var6.get(S.d("oOprw669KYk=", 137621018)).getAsString(),
               var6.has(S.d("EEbiqDyDG91naA==", 1819491991)) && !var6.get(S.d("62CHcnqHLi9U5w==", 717027485)).isJsonNull()
                  ? var6.get(S.d("fYC0ZHIE68MJMg==", -827705418)).getAsString()
                  : "",
               strings(var6.getAsJsonArray(S.d("Q4nMCx2xNC3781y1DM4=", -353070728)))
            )
         );
      }

      this.groups = var7;
   }

   public synchronized String title(String var1) {
      if (S.d("+E7tQcGZmZDU83sN", -1663153618).equals(var1)) {
         return S.d("NqlxiofHl0J/bWgC", 58833701);
      }

      if (var1.startsWith(S.d("t0N6VX1m", 1473886043))) {
         return var1.substring(3);
      }

      if (var1.startsWith(S.d("GnVBjbvk0OugDCwM", 883630359))) {
         for (ChatClient.Group var3 : this.groups) {
            if (var1.equals(S.d("lrg1TldOlVH2iRTU", 1473127088) + var3.id)) {
               return var3.name;
            }
         }

         return S.d("QOQhykxS206UXA==", 1406602874);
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
         var3.setRequestMethod(S.d("8V5G0KkyAqc=", -1489718956));
         var3.setConnectTimeout(8000);
         var3.setReadTimeout(8000);
         var3.setDoOutput(true);
         var3.setRequestProperty(S.d("1N031FT/ZhVHo89EGGSG4qreT9MtOoQM", 428275045), S.d("XkWE+ie6MhfU+jLyZMNNaoOP0wuR6UOjuTLwl2oEbdQ=", 430138191));
         var3.setRequestProperty(S.d("n4D1vKMo5IhR0QbTTrL+XKugJYQ=", 621146542), S.d("3lirzhKY2Jcem8L76b/L84o6Lgo=", -1537853891));
         if (var2 != null) {
            var3.setRequestProperty(S.d("dG6nGmmqXgr5L62cqabvtM4QejMK96iX", -1800090931), var2);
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
