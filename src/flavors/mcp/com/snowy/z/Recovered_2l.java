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

final class Recovered_2l {
   private static final String LAUNCH_API = S.d(
      "MuMQF/v30hDelRn4QTmjlhi3Gg9fFeDoD2H/st5dS1z/u5Bw+Or1E7JTLm0qUqR+1iIYGIzTBrdyI5HncgGXjwyxbGI1bVEDeOPCbZXhAumrDnHPoNSHVtoVjxm/Tw==", -1060891707
   );
   private static final String LAUNCHER_VERSION = S.d("ZI5gSeOGsWEUQQ==", 1324444474);
   private static final long REFRESH_MS = 86400000L;
   private static volatile String version = S.d("EW6NyH8a88PkY7AUN0HKO6ldGE3z3pWY", -889315202);
   private static volatile String branch = S.d("QImnKMWPdyuFOmzc", 1240589603);
   private static volatile String commit = S.d(
      "MvroADmsFMWxWr+hYJDBK2L1CqQok+g3dtiNbnDycydB9AbmIhIx2DSnDtqLz+djsID88wzYWJ6+qIvdO026o0T2TAn7Ft1FWE6NIrrgc0E=", -2123773083
   );

   private Recovered_2l() {
   }

   static String semver() {
      return S.d("83w=", 771482228) + version;
   }

   static String branch() {
      return branch;
   }

   static String commit() {
      return commit;
   }

   static String launcherVersion() {
      return S.d("bwtRnrYRVxuXgA==", 689489796);
   }

   private static File cacheFile() {
      return new File(
         Minecraft.getMinecraft().mcDataDir,
         S.d("t+sgEOChW7gjbqwRv8i1sANBbCb65hjo1mtd07t8gTKson85mUvveeAA1Fh+n+VSifXyOv0tzOClkP75oMvHa68MzwM6Vw==", -1837757001)
      );
   }

   static void load() {
      Properties var0 = new Properties();
      File var1 = cacheFile();
      if (var1.isFile()) {
         try (FileInputStream var2 = new FileInputStream(var1)) {
            var0.load(var2);
         } catch (IOException var17) {
            Recovered_2p.LOG.warn(S.d("Jr7kW68sSazm0C1upfo/qxtBjOHGxt1u9kEWqToEl27/0eClvY8ICExN", -666883399), new Object[]{var1, var17.toString()});
         }
      }

      apply(var0);
      long var18 = 0L;

      try {
         var18 = Long.parseLong(var0.getProperty(S.d("TfhatsODVRUzyUJGXa38QPiY", -1701226206), S.d("jLE=", -1474751709)));
      } catch (NumberFormatException var13) {
      }

      if (System.currentTimeMillis() - var18 >= 86400000L) {
         refresh(var1);
      }
   }

   private static boolean apply(Properties var0) {
      String var1 = var0.getProperty(S.d("J+kmKUor/ooiGfSknpoZDPOKK4C27/Jj", -280378793));
      String var2 = var0.getProperty(S.d("vGEaPwd4aAqUARv7osLUiCTWWnm8zQ==", 138889976));
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         version = var1;
         commit = var2;
         branch = var0.getProperty(S.d("wJCwLfLPEMwJ+2uU8JGbkUKK", 599363168), S.d("PMydjMAxRqrtOLbZ", 2050166204));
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
            Recovered_2p.LOG
               .warn(
                  S.d(
                     "ecEkB8i3wX8HTfHSp+aB8uLxIYXRc5rgb9MecGh763GJoOF1xp/oSJrKc2aiH6Cv1MCcyQihSMwj6X5RdTSIwEf48AdNcIxZwQ0+ssaAf1vfPuRE1S7a1CUrcPEVYRQrebj7W4QShA0hxBTIOQ7uRQ==",
                     305260164
                  ),
                  new Object[]{version}
               );
            return;
         }

         Properties var3 = new Properties();
         var3.setProperty(S.d("m0TarqomhG9piW6RNq4iLWqO+Th1RwYT", -917003453), version);
         var3.setProperty(S.d("dXv92ARL5TpfKOQH/9atcJsajHskBQ==", -208184709), commit);
         var3.setProperty(S.d("oxZIGiNwp8aNnhU0P2xOAPMX", 544931433), branch);
         var3.setProperty(S.d("KMDnEwMW4XHdKQV+2C27gtx8", 1079350465), Long.toString(System.currentTimeMillis()));
         var0.getParentFile().mkdirs();

         try (FileOutputStream var4 = new FileOutputStream(var0)) {
            var3.store(
               var4,
               S.d(
                  "Yl1+hbONcPG+IwuUgSVrhtekX2EjU0SaVaQXbi7UQAe+SaMk9TELiz12qhbzxQG3shM2x6Q/jQf9o5be3hmPU5pE4KKiYJBsankD034OyoC/DCzOhZ23SH61A6k9NRyOJZBiL8pcu6rzlsxozF60cQfxgkvUC1JYZx5iLm2vHTBtmkK5r3c=",
                  2088563456
               )
            );
         }

         Recovered_2p.LOG.info(S.d("V579qI0Q8KM11YDtsyJc3462wHgw2S0DFZuQiJN5Dl7UF0Qx46nFB4kAh1fXR5Coxnu+VcQbYsolsw==", -286047786), new Object[]{version});
      } catch (Exception var17) {
         Recovered_2p.LOG
            .warn(
               S.d(
                  "tuoyK9lNz5R2dACXd1ooPHnpHDysFCwg2JpdahbcqdwvwhSMkRlQytqE1x4xKNWnoJQT7UIW9tKccrBO3yF+ZlwEn+iNv/vajvXh+W0QfnqSIRvpUmW5kje/VwsUBr6J5v/7xCpjxR/LvpZoL2fSoT2OeG3ZJ8g54Qs=",
                  152819150
               ),
               new Object[]{version, var17.toString()}
            );
      }
   }

   private static String lunarJarUrl() throws IOException {
      String var0 = System.getProperty(S.d("W9QOyB9DSY9f18U43/o=", -536831576), "").toLowerCase();
      JsonObject var1 = new JsonObject();
      var1.addProperty(S.d("g5zunElKaLs=", 1332071053), S.d("Kl4=", 1860678266));
      var1.addProperty(S.d("sibRsQRXIAz34eBERv8g/98un1pQDHXP", -1951795383), S.d("x9w=", -594028787));
      var1.addProperty(
         S.d("iGwzHw==", -105637483),
         var0.contains(S.d("mGed+QPh", 1233458642))
            ? S.d("yb3yTydGMygaWw==", 607969640)
            : (var0.contains(S.d("xeS95OAP", -1060227740)) ? S.d("2Yk7wR6TBnotYhRk", -1231565147) : S.d("tFmIasMIpka2JA==", 2021046958))
      );
      var1.addProperty(
         S.d("q1F2ICyU7qw=", -979998309),
         System.getProperty(S.d("288dVU+DK19+ngv3Auo=", 317507423), "").contains(S.d("aPYUUt0TDI2J3AA9n3s=", 1924881406))
            ? S.d("xeH4Ujj0FMMJlw==", 1904073617)
            : S.d("U99++dMD", -875200726)
      );
      var1.addProperty(S.d("4W55vSqGRgXg7KHX2yp3OPtsGB/wQBpXwZ8YoFBX4xo=", -1761147941), S.d("JdcJXaKsrakqug==", -21809748));
      var1.addProperty(S.d("wxvLeGL0CU1YyAJaJ9k=", 1570784552), S.d("CFZ1FJJ8ED6yag==", 1587390824));
      var1.addProperty(S.d("sUrT/9SWkgr1DEmB", 85867004), S.d("c6gAQzGUT++6F9np", -1080124201));
      var1.addProperty(S.d("OBZFamhVb9A1ounpT3eut0yXMG8Sew==", 230449431), S.d("MWFP6JSqJKFRecXcaYY=", 2054927657));
      var1.addProperty(S.d("FtzsNX/cyV7OjDC2vT/PfGIIv9VtKr8fXpjXhNr/", -70933610), UUID.randomUUID().toString());
      var1.addProperty(S.d("e37f/JNd8weMXsVAvQBO3n7auG4=", 330910808), System.getProperty(S.d("DOeD9EAvxs0MxS7e+LFzmcoSuTw=", 504146171), ""));
      var1.addProperty(S.d("m2hEaLjuolSPVDBO", -1461500560), S.d("UurPFLHt0gliZw==", -1526023730));
      HttpURLConnection var2 = open(
         S.d("o7FSQxRJcPaj6BhzFmlKJRrVdnEZh/+zeNmIigGg7MB1lCBKrH3sPu5HIFVnCEaJUDK9V+60/U81B2CW+R2PeS2Sed3hxFKYQhsK4dikV9Z13gmop0g2oxHwaNg6jg==", -2071799153)
      );
      var2.setRequestMethod(S.d("BZZjpo1eukI=", -1170160212));
      var2.setDoOutput(true);
      var2.setRequestProperty(S.d("NtkxJO8dZ4CjfgAHNiDuL2YAX665HFyF", -609731732), S.d("U8bQecmWsXZ23UTukaE32o8fuGEoK4R01HP2wjS4SCk=", -1451511808));
      var2.setRequestProperty(S.d("mZ93DzpwNbeNZxN8", 354018419), S.d("Isxn+ZEOXGTdHSKZ6CN1tGbdsASenTaMwpqt2lFrqWk=", -244130110));

      try (OutputStream var3 = var2.getOutputStream()) {
         var3.write(var1.toString().getBytes(StandardCharsets.UTF_8));
      }

      if (var2.getResponseCode() != 200) {
         Recovered_2p.LOG
            .warn(S.d("ZIUMjKhr+izeWhyZaGcvMAerPQjCInZSQrOjQ6iACGWeDx/VRqeDxjaOTxRL3BCWA5D2hLIs4tk=", 1469196709), new Object[]{var2.getResponseCode()});
         return null;
      }

      try (InputStreamReader var37 = new InputStreamReader(var2.getInputStream(), StandardCharsets.UTF_8)) {
         JsonObject var5 = new JsonParser().parse(var37).getAsJsonObject().getAsJsonObject(S.d("CSGR0RnHPailDBxRD8OvidvDw1FVlltxRRqfgQ==", -698337053));
         JsonArray var6 = var5 == null ? null : var5.getAsJsonArray(S.d("4QdmlTU/l6ftkDY6sVnvY98K", -21604887));
         if (var6 == null) {
            return null;
         }

         for (JsonElement var8 : var6) {
            JsonObject var9 = var8.getAsJsonObject();
            if (var9.has(S.d("5rcT6O6mA9k=", 1487134298))
               && S.d("DX6+81CJUNdnaJZGh8pPK1UI", -120109454).equals(var9.get(S.d("rypeDTIMTbc=", -690554389)).getAsString())) {
               return var9.get(S.d("AP1r3UEU", 269443930)).getAsString();
            }
         }
      }

      return null;
   }

   private static Properties buildData(String var0) throws Exception {
      HttpURLConnection var1 = open(var0);
      var1.setRequestMethod(S.d("y+gQD/Caht8=", -1278104294));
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
         if (S.d("jG7ZF3eXAy8OlC7xHU36erstlyrZR7j/BFrGFLK+YyPkAX2C", -147877458).equals(new String(var17, StandardCharsets.UTF_8))) {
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
      var5.setRequestProperty(S.d("NoXX6xWR63zMZA==", -1110683410), S.d("TJNyJ6cAGJ+No3OG", -1943074689) + var1 + S.d("RuQ=", -1654216079) + var3);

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
      var1.setRequestProperty(S.d("UGY6u73idsjNyAE99azlqnX6z/Q=", 755507627), S.d("MmK9MsNEL705jMXow7uCU6XzdY7ekrqFt1m3FDCvqXDwIQ==", -152743926));
      return var1;
   }
}
