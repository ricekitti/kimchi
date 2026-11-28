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
         Thread var2 = new Thread(var1, S.d("JZew9Q2u9zwYJLITumpfhVHThZ7/JA==", -1119025553));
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
                  SnowyName.Result var1x = SnowyName.set(Minecraft.getMinecraft().mcDataDir, var1);
                  if (var1x.error != null) {
                     ChatClient.this.status = S.d("FPmuBqukoRFD9jKVwr7dKLZdjMU=", 1768753968).equals(var1x.error)
                        ? S.d("HX9HbrxJqIujKqgu0v6jhugxNTu3MOb8nbvWn/suhn9b7H1ErVxn1jqRgvMBSPVM49whiaelYlMuZbBg4HC5jA==", -324445108)
                        : S.d("f1gPm//lKtLpceoLqif8Ncm6rjtWwcQ5OO1dQAi/", 501077400) + var1x.error;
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
      this.call(S.d("yScYiI/buckPXApaQHaJuPu0IJA=", 554457548), obj(S.d("nvwHsIZfzVA=", 611146557), var1, S.d("6mUZ7mT+HAc=", 1268132327), var2), true);
   }

   public boolean handleChatInput(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.startsWith(S.d("Uf6Tkr2B", -637596839))) {
         String var8 = var1.substring(3).trim();
         int var4 = var8.indexOf(32);
         if (var4 <= 0) {
            this.echo(S.d("zXonPeweGDX5KTDhOonR2zCUgwvqoUblLqlXTouipvKm2xqKGt/lcToHhCCR+mn+WIGh8baC7VD7gdvE", -541004040));
            return true;
         }

         String var5 = var8.substring(0, var4);
         String var6 = var8.substring(var4 + 1).trim();
         if (!var6.isEmpty()) {
            this.send(S.d("IlTzMadg", 446128418) + var5, var6);
            this.echo(S.d("e1MA8XzBywZLdYaT2LoZWQ==", 657855930) + var5 + S.d("Uo0kZy/NcdwcwNGj", -1687221637) + var6);
         }

         return true;
      } else if (var2.startsWith(S.d("R5x1E8dY", 2068937595))) {
         String var7 = var1.substring(3).trim();
         if (var7.isEmpty()) {
            return true;
         } else if (this.lastDmFrom.isEmpty()) {
            this.echo(S.d("fq007yEVsHdADRu85xqoxkSnqs2RqZh0wn47sbGJA7rmZCqMYTy42Epp3O+iCAcXqEifTS/5OXnHNQ==", 1792829816));
            return true;
         } else {
            this.send(S.d("z2dZYVoE", -1275697154) + this.lastDmFrom, var7);
            this.echo(S.d("4sv0r2DkCiG6QZaZ0NE7bg==", -1639829713) + this.lastDmFrom + S.d("sbupZsLSBjls5W8A", 1204345671) + var7);
            return true;
         }
      } else if (var1.startsWith(S.d("c1TepQ==", 333776574))) {
         String var3 = var1.substring(2).trim();
         if (!var3.isEmpty()) {
            this.send(S.d("h3vMuRzjPEH3rwm7", 1697931250), var3);
            this.echo(S.d("Vi9I1sJ01xOPtRaJvWdD9JaMDBzVa91u9RxwxcKBErLBcJ5aG//Fyw==", -1123485684) + var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private void echo(String var1) {
      Conditions.message(S.d("NVE9tQWOmt8=", -917772530), var1);
   }

   public void friend(String var1, String var2) {
      this.call(
         S.d("LgzpWgsWJrIpHIZFde2nkWhGCr1SYjel", 1703315735), obj(S.d("q090dPUrkH0sV/iG", -1871888246), var1, S.d("eZCfOZ1njXw=", -1798425150), var2), true
      );
   }

   public void createGroup(String var1, List<String> var2) {
      JsonObject var3 = obj(S.d("uNAt8OZsBzesh62i", 211688383), S.d("uE+DI7jEDB5aIf7Z", -982587004), S.d("+9w7xmSC8Zw=", -1951257196), var1);
      JsonArray var4 = new JsonArray();

      for (String var6 : var2) {
         var4.add(new JsonPrimitive(var6));
      }

      var3.add(S.d("Q4O2kNRCymVYm/PMwPk=", -1437955218), var4);
      this.call(S.d("n2xFsbtGWQ4GwxioZmaA//OgFzaEvw==", -389368240), var3, true);
   }

   public void leaveGroup(int var1) {
      JsonObject var2 = obj(S.d("oYxbcQgJYfPzaub8", 600290389), S.d("OJecnqLlUJ5MhQ==", 1889154845));
      var2.addProperty(S.d("WytfDA==", 425664559), var1);
      this.call(S.d("BX+Xs2TGr4KVxmFI8xyZlbxdZcRaEQ==", -27441218), var2, true);
   }

   public void addToGroup(int var1, String var2) {
      JsonObject var3 = obj(S.d("+1GtZ/4xBBFbjsHy", 1727571676), S.d("5GFgA+R7", 1371485970), S.d("F9xI4c/w1Y8=", 361846264), var2);
      var3.addProperty(S.d("WL8ZDQ==", -171899567), var1);
      this.call(S.d("FZCgtegmwYbn+i5OKa98h2ticVEGxg==", -1828064156), var3, true);
   }

   private void call(final String var1, final JsonObject var2, final boolean var3) {
      this.start();
      this.worker.execute(new Runnable() {
         @Override
         public void run() {
            if (ChatClient.this.ensureSignedIn()) {
               JsonObject var1x = ChatClient.post(var1, var2, ChatClient.this.token);
               if (var1x != null && var1x.has(S.d("iFrp0WFTeXEOqQ==", -1192470380))) {
                  ChatClient.this.status = var1x.get(S.d("DDTCoziF9cYipw==", 1145576241)).getAsString();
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
         }, S.d("6CdRaVhln1UuyY1iX3CAGPQhLUAHeSNv2G8ZODA4kBo=", 1920492841));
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
         Minecraft var1 = Minecraft.getMinecraft();
         String var2 = SnowyName.key(var1.mcDataDir);
         if (var2 == null) {
            this.status = S.d("AyemA0oZujrpqNw0XThbz7LvCykXckdKenebeG7uSngW1qJ+pDrN7A==", 1401592231);
            this.signInFailed = true;
            return false;
         } else {
            JsonObject var3 = post(
               S.d("8W3Ucg/fueuCkTbbA5Wcuyh/KSCnUA==", 1779325220), obj(S.d("RhlmLe8j", 615605857), var2, S.d("fnRkzkGRuTY=", -1638939391), Hwid.get()), null
            );
            if (var3 != null
               && var3.has(S.d("DEY2CHK9YRtLaA==", -2009292714))
               && S.d("8AyKVNWwhOrSvbb+ySI=", -66947356).equals(var3.get(S.d("6aQj2oknYw3eFA==", -1324037144)).getAsString())) {
               this.needsName = true;
               this.status = "";
               this.signInFailed = true;
               return false;
            } else if (var3 != null && var3.has(S.d("V0U4WjY/4JVcAg==", 903729800))) {
               this.token = var3.get(S.d("MQoUR7rB+PTl+A==", -18513655)).getAsString();
               this.myName = var3.getAsJsonObject(S.d("ttbgIA==", -1654929120)).get(S.d("d6dEmaSnOzc=", 1072656762)).getAsString();
               this.status = "";
               return true;
            } else {
               this.status = var3 != null && var3.has(S.d("jneafjphA69/NQ==", -478435855))
                  ? S.d("1bsWbVRYXbkJVmFwYmPbUucg/5pDN/NNJZZKrsE7", 575994071) + var3.get(S.d("m3KYrborBT9W4g==", -1124111264)).getAsString()
                  : S.d("0RgegITjZkuSHoyZKu0Tas/AS8cnMYwjGCe4N9ijLcLomUN4Q82LXgeLt+i5Pjb83mNyVsxa", -1417080676);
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

      var1.addProperty(S.d("XK9cjDBJvHGgMA==", -1570939404), var2);
      var1.addProperty(S.d("sQ/qxbqu", 1879416806), var4);
      JsonObject var5 = post(S.d("imm0Kq3nTa0obNC3jd9RNScF5HI=", -1406280896), var1, this.token);
      if (var5 != null) {
         if (var5.has(S.d("yn5LREOevutlEw==", -197428130))) {
            if (S.d("oggc43xSNlmrPIQzcGxtMdUTR/0=", 1980314689).equals(var5.get(S.d("NL6GieJjM8xxFA==", -1559018782)).getAsString())) {
               this.token = null;
            }
         } else {
            ArrayList var6 = new ArrayList();
            synchronized (this) {
               for (JsonElement var9 : var5.getAsJsonArray(S.d("TTUsz8lYM2+ynxDWyAGqzA==", -1250330144))) {
                  JsonObject var10 = var9.getAsJsonObject();
                  ChatClient.Message var11 = new ChatClient.Message(
                     var10.get(S.d("AzeOOw==", 1826609702)).getAsLong(),
                     var10.get(S.d("09Z4tP+yQJc=", -749914736)).getAsString(),
                     var10.get(S.d("8r0qHuKnu2g=", 195594228)).getAsString(),
                     var10.get(S.d("T3sgLoHYcGA=", 2118855885)).getAsString(),
                     var10.get(S.d("SOleyQ==", -1635382385)).getAsLong()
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
                        if (var11.conv.startsWith(S.d("3ALi3GXV", 101493745))) {
                           this.lastDmFrom = var11.from;
                        }

                        if (!var11.conv.equals(this.viewing)) {
                           Integer var13 = this.unread.get(var11.conv);
                           this.unread.put(var11.conv, var13 == null ? 1 : var13 + 1);
                        }
                     }
                  }
               }

               this.last = Math.max(this.last, var5.get(S.d("RdfI+AoDfk8=", 396761995)).getAsLong());
               this.ver = var5.get(S.d("LHyvYxbP", 21920579)).getAsInt();
               if (var5.has(S.d("LRDMLzjEfhxqFQ==", -1018129427))) {
                  this.readState(var5.getAsJsonObject(S.d("JIRIzp/6IkIMOw==", 1945362269)));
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
      this.myName = var1.getAsJsonObject(S.d("rwjVaw==", -1084185956)).get(S.d("E9TybNr1gIQ=", -1042149779)).getAsString();
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray(S.d("lgSjC+l6Aj0Ribv95w0=", 455099231))) {
         JsonObject var5 = var4.getAsJsonObject();
         var2.add(new ChatClient.Friend(var5.get(S.d("v4NHxaf8lmQ=", 982738388)).getAsString(), var5.get(S.d("Ug1X+SHTMRBpwdjD", 2054304254)).getAsBoolean()));
      }

      this.friends = var2;
      this.incoming = strings(var1.getAsJsonArray(S.d("HkZGKTJquIK4Qe6aLkplFg==", 334297132)));
      this.outgoing = strings(var1.getAsJsonArray(S.d("MHrlx9cJtQ/vmNLhNBms3g==", 1403482180)));
      ArrayList var7 = new ArrayList();

      for (JsonElement var9 : var1.getAsJsonArray(S.d("qke8HZSEY3054frQ", 1411240390))) {
         JsonObject var6 = var9.getAsJsonObject();
         var7.add(
            new ChatClient.Group(
               var6.get(S.d("CCbRpw==", -883202315)).getAsInt(),
               var6.get(S.d("sOJIgqnkJZ4=", 1274749463)).getAsString(),
               var6.has(S.d("XAnq1tBJkp86wg==", 1609749485)) && !var6.get(S.d("vclLXr9BoHqt4Q==", -521706829)).isJsonNull()
                  ? var6.get(S.d("DmCqG1mLC9g/ew==", 1388639499)).getAsString()
                  : "",
               strings(var6.getAsJsonArray(S.d("SIkRftaBojdIW+JIf5E=", 1862478018)))
            )
         );
      }

      this.groups = var7;
   }

   public synchronized String title(String var1) {
      if (S.d("wWKLAectzOu8lx72", 760675987).equals(var1)) {
         return S.d("2E/5WZ2EdUD61kw9", 60660757);
      }

      if (var1.startsWith(S.d("yTQUPkKQ", 1458289958))) {
         return var1.substring(3);
      }

      if (var1.startsWith(S.d("u3t7suFpIE/u8t/T", -1768413373))) {
         for (ChatClient.Group var3 : this.groups) {
            if (var1.equals(S.d("BNWCt8yV8LpGoRBX", 523015819) + var3.id)) {
               return var3.name;
            }
         }

         return S.d("DhKXtOMN+T7ExQ==", 220653181);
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
         var3.setRequestMethod(S.d("2/QUmFFMYw4=", 567198167));
         var3.setConnectTimeout(8000);
         var3.setReadTimeout(8000);
         var3.setDoOutput(true);
         var3.setRequestProperty(S.d("wO90kZg32rSYOM6SBWvANMpYC6C7Jznp", 1768830705), S.d("nfzrFf2SDXSO7CJ3NpmnKweGLMgKRcopomUqu6ZGMZU=", 716494520));
         var3.setRequestProperty(S.d("1eDGgc7zd3ErttK6NEg1ftlOeUY=", -780624133), S.d("S4TZFmBzqHNrZ7fT/YNvs2mqX5U=", 1515687151));
         if (var2 != null) {
            var3.setRequestProperty(S.d("8hakNZUkWdLuMW9gYWV0dd3FdAG1taHU", 1497409391), var2);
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
