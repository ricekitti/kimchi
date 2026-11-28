package com.snowy.z;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import java.util.UUID;
import java.util.zip.Inflater;
import net.minecraft.client.Minecraft;

final class f {
   private static final String LAUNCH_API = S.d(
      "Q4VNHIgdMEGy65vViqb2DfN/RZVkd+oKpoXjyEJ69yBxwo+jGxh69EZ6WfvgJBmvc7/VBchyCpz3sx8+V3dwbi3qQzZrY82j3C9rDkzKOmH/WiIxAqH1mHwcjBSsig==", 921878877
   );
   private static final String LAUNCHER_VERSION = S.d("1X2IKzVwNvPY1A==", -1222237455);
   private static final long REFRESH_MS = 86400000L;
   private static volatile String version = S.d("j9Jt/2C+1+nGpwgv0GJ5vx/HpXIcWlnp", 1265769987);
   private static volatile String branch = S.d("b+5jMa07owBLVkQ9", -1648648899);
   private static volatile String commit = S.d(
      "2mhco1veuDk+8UK23z35x1NbO9gi0o82MWVpK5Oe0lNOJmrKROvVFKzTiDYheC3+ggDkM0fzbLOwIsqMDbVZvE3DRADkb1gIURYJaXuWBGg=", 328253399
   );

   private f() {
   }

   static String semver() {
      return S.d("JwM=", -386921857) + version;
   }

   static String branch() {
      return branch;
   }

   static String commit() {
      return commit;
   }

   static String launcherVersion() {
      return S.d("b12am6P2lp+7Vw==", 1143240085);
   }

   private static File cacheFile() {
      return new File(
         Minecraft.m_20213497().f_25803373, S.d("b2qaAYMyTAYJei7dj9fdI2b34TvPRm1rDYGT0A11ek2Q7VmleKVLoKKgkArCXfms5imiou3c/jsoYSxoyoNe5P6E/vVH1Q==", 910267193)
      );
   }

   static void load() {
      Properties var0 = new Properties();
      File var1 = cacheFile();
      if (var1.isFile()) {
         try (FileInputStream var2 = new FileInputStream(var1)) {
            var0.load(var2);
         } catch (IOException var17) {
            v.LOG.warn(S.d("2iyzJWzh2dKMlw1vUO9ixei37rdm7pitMbupmCNEe8wAS4CdzSQg7AwU", -1519599445), new Object[]{var1, var17.toString()});
         }
      }

      apply(var0);
      long var18 = 0L;

      try {
         var18 = Long.parseLong(var0.getProperty(S.d("mqgBZEy8Voq8h9M8n05IKdbd", -198893760), S.d("VBI=", -505229084)));
      } catch (NumberFormatException var13) {
      }

      if (System.currentTimeMillis() - var18 >= 86400000L) {
         refresh(var1);
      }
   }

   private static boolean apply(Properties var0) {
      String var1 = var0.getProperty(S.d("XjueHvt8mKIVboXJTxJthoXdgTYSuxD5", -1791731154));
      String var2 = var0.getProperty(S.d("QbfEteFhEUvQ2eynyUSZvE0WQBo+bA==", -992629585));
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         version = var1;
         commit = var2;
         branch = var0.getProperty(S.d("i7c/kQqEyR2MOOIqXvI142kK", 746693475), S.d("U8dlqz8Xk+jfnvhe", -2053925125));
         return true;
      } else {
         return false;
      }
   }

   private static void refresh(File var0) {
      try {
         String var1 = lunarJarUrl();
         Properties var2 = var1 == null ? null : buildData(var1);
         if (var2 == null || !apply(var2)) {
            v.LOG
               .warn(
                  S.d(
                     "NRIwMobyM3QV44LitEizIXXB3qwxyr1e7D9ieZ1ijZwJ/WbdkKAZqXbR+9NpJWkj8qEievhCIPEOePbtUyhuvLycctCbkT2TiC+U3shaY5EMVR1ywvDeO3GGfabrMkJ3Uoxzgpj2L1tp5KiaIBQ/vw==",
                     -967292873
                  ),
                  new Object[]{version}
               );
            return;
         }

         Properties var3 = new Properties();
         var3.setProperty(S.d("9synJxXSH2hA5cC2U5YNejp/1Em4tcoi", 336260109), version);
         var3.setProperty(S.d("drD4Fr1mEd9Q22fpyVnfiGz2FIgZlQ==", 141972112), commit);
         var3.setProperty(S.d("Owm+pL5GE7iTvncJqT48+157", -296647391), branch);
         var3.setProperty(S.d("7F2uJihqPv/evVTFRFn1RI5e", 1582321811), Long.toString(System.currentTimeMillis()));
         var0.getParentFile().mkdirs();

         try (FileOutputStream var4 = new FileOutputStream(var0)) {
            var3.store(
               var4,
               S.d(
                  "qR4nTSa6B0OebRC7CJvYZ6AnXmYfs7NJidLrn495OqDr+56K1XmoIG/YRd9H6R9NqLfEvkLQiFPEsHZpjc1Nzyfw+6Thly9MYeCvBdpGU0d5l2eqMUuFCNnBahhdOZphdApjEdlaGajKkVEHFnsY96ARmipg2lz5c76wRbYpCPA3m55M7DA=",
                  -438538699
               )
            );
         }

         v.LOG.info(S.d("ozObPu+qiWMSsgVeKc/7z9SGvSAUJyzW0su2ZAtU0uJQmV0VDqW+TxgYndJBmqhjUX5ezn3Yk+57vA==", 1401351752), new Object[]{version});
      } catch (Exception var17) {
         v.LOG
            .warn(
               S.d(
                  "x+f0JTKxAvwI56jWCEhymH5r0avFYZg+GYfKcf//dvAowNPXvcCHOLtAzK5tOH8JwEOU9WlV1Z3vNe/7tMxSRClqw4dfHZH/BzTIzLYLn7TMtxmwXdv5x+rr6iXVx2iQDDYE4qe3XztNJq+MdKpun+gvJaSu331tKJg=",
                  -769672986
               ),
               new Object[]{version, var17.toString()}
            );
      }
   }

   private static String lunarJarUrl() throws IOException {
      String var0 = System.getProperty(S.d("79BTJkPFiA6bAwx8icc=", -1537251238), "").toLowerCase();
      JsonObject var1 = new JsonObject();
      var1.addProperty(S.d("f3KcqbRZG2Q=", 434399314), S.d("MT0=", -1304275090));
      var1.addProperty(S.d("DHWDR9blGVH0gUzKDjkCpgYQziC6TWSS", -215407276), S.d("pSQ=", -978704997));
      var1.addProperty(
         S.d("zKexlA==", -777883749),
         var0.contains(S.d("nOWRZFGI", 904150024))
            ? S.d("svLfczPKXtwvsw==", 1717938020)
            : (var0.contains(S.d("bO02VaXg", -1395610428)) ? S.d("FHbQil2yAszgNzIE", 410871016) : S.d("kjrlBTINLgBfRA==", 591224135))
      );
      var1.addProperty(
         S.d("ElZ2vmW/JmI=", -149459533),
         System.getProperty(S.d("WHI/mRXGmFLDHzhyEJQ=", -1150316474), "").contains(S.d("rWi7aVEB8xg8m+M7nvY=", 197133703))
            ? S.d("+GVEY1y7XFutoA==", 1053536708)
            : S.d("mw965rXg", -896882827)
      );
      var1.addProperty(S.d("+k8YbzQvW6v8PMD0yPVi7IkOLfZ3wZYQKuuer4FAyck=", -1696823688), S.d("VHoeuWjU6SwxPg==", -1400031920));
      var1.addProperty(S.d("M78rDgUWz95CGwdiDAg=", 1320937484), S.d("aqbA8+CzKlVP6A==", -542331223));
      var1.addProperty(S.d("IOos94tcFhGYbPa8", 1600002492), S.d("Fj7mMcJlv7j+u7aN", -2147068426));
      var1.addProperty(S.d("JnboaQ1GKROW15apkKxbEvN4i578KQ==", 388107614), S.d("AHnvByIS6xTL1Gdhc/s=", 229581198));
      var1.addProperty(S.d("hQLaawNaSxDOZb6QfzPGOSNO+N14grXWCskPFuhl", -1955875104), UUID.randomUUID().toString());
      var1.addProperty(S.d("ZY48Ejf3pFRxymAJrnI9QlV9cBw=", 2058305439), System.getProperty(S.d("4rGNTXmgkEnZ1IYczWpJ/d6uTBE=", -447783758), ""));
      var1.addProperty(S.d("D+RpQG5WBGVBifM3", -1086415019), S.d("HzoTzY/c6nhtIg==", 24493510));
      HttpURLConnection var2 = open(
         S.d("PSA5gUD44ojp7duH0CDV7eOC7HBPNVr6ke26dnHCwAk0T7/H36vNyGyMD7DgeHiyKSAISFVF591kT0ob8TIRYVIxWVLHzyzqbWukNAiv/wdKkqO1SunZOxiNm0RHGQ==", 1086369463)
      );
      var2.setRequestMethod(S.d("bm149u+hJ2I=", 419920381));
      var2.setDoOutput(true);
      var2.setRequestProperty(S.d("iErheiSvr3wXy5WtPhI6vhoQKtigX6es", -870573033), S.d("A99/Ai33t+1fOuMfvKUZZkcr7P/165lc8+NiwCz1jlk=", 1753970758));
      var2.setRequestProperty(S.d("VnATc/RDi+zg2oEY", 1859336961), S.d("MU5LnHAhIyWh7EnApcNVYt4nlD1VJrlraqL13e2oa3Q=", -843604557));

      try (OutputStream var3 = var2.getOutputStream()) {
         var3.write(var1.toString().getBytes(StandardCharsets.UTF_8));
      }

      if (var2.getResponseCode() != 200) {
         v.LOG.warn(S.d("1Ko6nr9uQyt1lGDeZSaMDA/47cs2LV39dTtDUQTLZzHSj6ANoqxjoxObkNNp2M9TkQh7ICpnL3g=", -1402798072), new Object[]{var2.getResponseCode()});
         return null;
      }

      try (InputStreamReader var37 = new InputStreamReader(var2.getInputStream(), StandardCharsets.UTF_8)) {
         JsonObject var5 = new JsonParser().parse(var37).getAsJsonObject().getAsJsonObject(S.d("VJtdyMKZ4gZClGb06jSOnjvhy+mqoLshi6QQxA==", -584115374));
         JsonArray var6 = var5 == null ? null : var5.getAsJsonArray(S.d("rR8efVBezg80ACxqAVt1uyfC", -1571148818));
         if (var6 == null) {
            return null;
         }

         for (JsonElement var8 : var6) {
            JsonObject var9 = var8.getAsJsonObject();
            if (var9.has(S.d("t/bkR7/wHrE=", 1727427725))
               && S.d("CaK6IXr+2fYDDPd8hJeJkEjw", 1857390061).equals(var9.get(S.d("iXr2AuAWQTU=", 1241921114)).getAsString())) {
               return var9.get(S.d("9RQNSo7H", 688307762)).getAsString();
            }
         }
      }

      return null;
   }

   private static Properties buildData(String var0) throws Exception {
      HttpURLConnection var1 = open(var0);
      var1.setRequestMethod(S.d("UKgGWpetqRo=", -356796532));
      long var2 = var1.getContentLengthLong();
      if (var2 <= 0L) {
         return null;
      }

      byte[] var4 = range(var0, Math.max(0L, var2 - 65536L), var2 - 1L);
      int var5 = -1;

      for (int var6 = var4.length - 22; var6 >= 0; var6--) {
         if (var4[var6] == 80 && var4[var6 + 1] == 75 && var4[var6 + 2] == 5 && var4[var6 + 3] == 6) {
            var5 = var6;
            break;
         }
      }

      if (var5 < 0) {
         return null;
      }

      ByteBuffer var25 = ByteBuffer.wrap(var4).order(ByteOrder.LITTLE_ENDIAN);
      int var7 = var25.getInt(var5 + 12);
      int var8 = var25.getInt(var5 + 16);
      ByteBuffer var9 = ByteBuffer.wrap(range(var0, var8, (long)var8 + var7 - 1L)).order(ByteOrder.LITTLE_ENDIAN);

      while (var9.remaining() > 46 && var9.getInt(var9.position()) == 33639248) {
         int var10 = var9.position();
         int var11 = var9.getShort(var10 + 10) & '\uffff';
         int var12 = var9.getInt(var10 + 20);
         int var13 = var9.getShort(var10 + 28) & '\uffff';
         int var14 = var9.getShort(var10 + 30) & '\uffff';
         int var15 = var9.getShort(var10 + 32) & '\uffff';
         int var16 = var9.getInt(var10 + 42);
         byte[] var17 = new byte[var13];
         ((Buffer)var9).position(var10 + 46);
         var9.get(var17);
         ((Buffer)var9).position(var10 + 46 + var13 + var14 + var15);
         if (S.d("rK75pXpuJvkj0Y8v3ydaFWLmNh8/VabCzXoyal+Ear+TP+cZ", -1339290421).equals(new String(var17, StandardCharsets.UTF_8))) {
            byte[] var18 = range(var0, var16, var16 + 30L + 512L + var12);
            ByteBuffer var19 = ByteBuffer.wrap(var18).order(ByteOrder.LITTLE_ENDIAN);
            int var20 = 30 + (var19.getShort(26) & '\uffff') + (var19.getShort(28) & '\uffff');
            byte[] var21 = new byte[var12];
            System.arraycopy(var18, var20, var21, 0, var12);
            if (var11 == 8) {
               Inflater var22 = new Inflater(true);
               var22.setInput(var21);
               ByteArrayOutputStream var23 = new ByteArrayOutputStream();
               byte[] var24 = new byte[1024];

               while (!var22.finished() && !var22.needsInput()) {
                  var23.write(var24, 0, var22.inflate(var24));
               }

               var22.end();
               var21 = var23.toByteArray();
            }

            Properties var26 = new Properties();
            var26.load(new ByteArrayInputStream(var21));
            return var26;
         }
      }

      return null;
   }

   private static byte[] range(String var0, long var1, long var3) throws IOException {
      HttpURLConnection var5 = open(var0);
      var5.setRequestProperty(S.d("qBrNhC8JvqY8Tw==", 1712796914), S.d("lC1w4gjiOSGifDkz", 1050783379) + var1 + S.d("QXE=", -1658142660) + var3);

      try (InputStream var6 = var5.getInputStream()) {
         ByteArrayOutputStream var8 = new ByteArrayOutputStream();
         byte[] var9 = new byte[8192];

         int var10;
         while ((var10 = var6.read(var9)) != -1) {
            var8.write(var9, 0, var10);
         }

         return var8.toByteArray();
      }
   }

   private static HttpURLConnection open(String var0) throws IOException {
      HttpURLConnection var1 = (HttpURLConnection)new URL(var0).openConnection();
      var1.setConnectTimeout(10000);
      var1.setReadTimeout(10000);
      var1.setRequestProperty(S.d("qFyAYgG4fM7eZGOXovwNYgOxDls=", -1719971616), S.d("AeG46SBcqVEzR8g+GcKmUbEbGbv1JeU54Zu+pPKY1LW9Rg==", -299182414));
      return var1;
   }
}
