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

final class e {
   private static final String LAUNCH_API = S.d(
      "W0cOWAXJbOV38Ego9Wfd5mUCMLI+VT7e4D3jdnbCNPejKso2Pu2PXrUigAznklDQGsfOC3JIp4/zCGyTxpWdbOrPEJ/vXelQmxDZLGP/L2vgDWYzdrrX1s5CDZc8cw==", 1253389898
   );
   private static final String LAUNCHER_VERSION = S.d("JPJiQ10Q597H/g==", 180439274);
   private static final long REFRESH_MS = 86400000L;
   private static volatile String version = S.d("Q3YWulsqpqRlKhklCPqPg0ri/xHvJCV9", 1093344800);
   private static volatile String branch = S.d("t+yCW6wh48YyUz5M", 986843525);
   private static volatile String commit = S.d(
      "6qBuerz5o+qs2JeHqvWgQUOpbm+wNm8K8sb+xwrPGmOO6qFp96eUEviV5Faw1eAvlysePPwDSvcXnUq4kP54LWbVyFjq7oRmV9Icuql/CVg=", -1106164206
   );

   private e() {
   }

   static String semver() {
      return S.d("aL4=", 84418123) + version;
   }

   static String branch() {
      return branch;
   }

   static String commit() {
      return commit;
   }

   static String launcherVersion() {
      return S.d("JnDOFdCZKiuPlA==", 747233007);
   }

   private static File cacheFile() {
      return new File(ave.A().v, S.d("a6cJEgUjCNAVlFwYTSk1a6IuE+YgB5LF2LXcclCDze3wddUsAU19sSNSS+Z84ro/L1BGq7Ft8ZDkGBM8Mfqyhj4YwXV1pw==", 2006030683));
   }

   static void load() {
      Properties var0 = new Properties();
      File var1 = cacheFile();
      if (var1.isFile()) {
         try (FileInputStream var2 = new FileInputStream(var1)) {
            var0.load(var2);
         } catch (IOException var17) {
            v.LOG.warn(S.d("trdbuy1+4Vd+vj1zGkQToeEmFaPFn7DPZEdTbBZySE1F9DJo9JjiB4wf", 1328190753), new Object[]{var1, var17.toString()});
         }
      }

      apply(var0);
      long var18 = 0L;

      try {
         var18 = Long.parseLong(var0.getProperty(S.d("EkpPvETLfdzY3yvna+PMvTWB", 1366768596), S.d("+/w=", 1634167575)));
      } catch (NumberFormatException var13) {
      }

      if (System.currentTimeMillis() - var18 >= 86400000L) {
         refresh(var1);
      }
   }

   private static boolean apply(Properties var0) {
      String var1 = var0.getProperty(S.d("Zvm/+eo2j06cnkYZrV75HSLw5TJrBIDt", 503617969));
      String var2 = var0.getProperty(S.d("Gy4rdGKESyFAkS/RJgk0srUg8VShsw==", -761384720));
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         version = var1;
         commit = var2;
         branch = var0.getProperty(S.d("yeZpeXYSpVXL1v8at/+/8b4V", -1565187745), S.d("N+7GwLcIluHT54pP", -1280860335));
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
                     "JnrCm/66I+vAsNWo7a3y8tAV1ZQCrHtc3LPhfCwewhUW+KhRgCJ7z/hVjZ7T0G9XqDFvZ0rfSSm0es5DT7zF2gef0R04uhAf5aWTgpjaFIe93vxwfevydrOqL5MSXSorf091Ictpa0BoNuUFnTQlfg==",
                     -911815781
                  ),
                  new Object[]{version}
               );
            return;
         }

         Properties var3 = new Properties();
         var3.setProperty(S.d("FPiiUSJMF9B0EXAQ124Ax5SV6QAxpr3g", -1030315167), version);
         var3.setProperty(S.d("DVHm3KtxyPNbpT6T4fN7sQxz233Xsw==", 1977547374), commit);
         var3.setProperty(S.d("QwnETn+eN4hh5HKpSHNKdH2N", -195940766), branch);
         var3.setProperty(S.d("y3eW5TpAQ0VlYIKwTjaHELO3", -1308908701), Long.toString(System.currentTimeMillis()));
         var0.getParentFile().mkdirs();

         try (FileOutputStream var4 = new FileOutputStream(var0)) {
            var3.store(
               var4,
               S.d(
                  "rppO4+UpbY174zxbqR1Ovet3tVFlwoqahItF6+dC/u1ZkcDBNtVX7/UDCa0d3p5laRV/39pUi36rGR6wNOLmu/EWZkCJPRoF8u/nTLGrKreIb7h+6lUNLk8027R6nVnwZ2sjkOT/JAfWyd7OwGnQir0/uTRCDavtvHJfdbzdhd65D9uzoEU=",
                  -2016184838
               )
            );
         }

         v.LOG.info(S.d("UxsDRlshsf8sBm3hhJ+q403QjHDvxCR3iSsEDLsO9r82Ph/60h8QHei9LIo8se4ySwwMuay3j8MHIQ==", 480239980), new Object[]{version});
      } catch (Exception var17) {
         v.LOG
            .warn(
               S.d(
                  "4UAjIR1oWdn+9b2r/tHFd/Y5X5cJm+1/p6ZVIExUX1X7XBLerpcuR3J/WWCdHZ45doYranIHoxuzHECUbrsx+0lDqysj46WokZMwEFewge0jfWceRvn9vN2LVqVNIo8oAKclrOJzUPG/yoZw2WhpAy2BOfryiCRPX18=",
                  -551735949
               ),
               new Object[]{version, var17.toString()}
            );
      }
   }

   private static String lunarJarUrl() throws IOException {
      String var0 = System.getProperty(S.d("SNThHh5wv/fq2xD0AN4=", -1406491370), "").toLowerCase();
      JsonObject var1 = new JsonObject();
      var1.addProperty(S.d("Z1EQqB3K7y0=", 1252683124), S.d("cts=", 2002976242));
      var1.addProperty(S.d("QqD228xh8+4l+C6/OUVDEyInyUmx7Gzr", 1201999619), S.d("Y+Q=", -1472432538));
      var1.addProperty(
         S.d("IBT75g==", 1514864593),
         var0.contains(S.d("XsWABCeo", -1148009659))
            ? S.d("EAV0amNS+11O8A==", 1848957214)
            : (var0.contains(S.d("RlqXVRNf", -1157846318)) ? S.d("aNk3OH1EVsk6dsCn", -1468360780) : S.d("TpWJPpLvrFsRTg==", 816780067))
      );
      var1.addProperty(
         S.d("dUBttyWJGhU=", 1780419278),
         System.getProperty(S.d("K0L7INRtniaOMXsyYeg=", 1659481603), "").contains(S.d("HF2bOa+vO8JrzAdWIJI=", 2088843500))
            ? S.d("BxSYVjcAZtsu6g==", 190597310)
            : S.d("R+8TtdP+", -1833245486)
      );
      var1.addProperty(S.d("XgVnq5Ny6KQi9LRXCFPW217xllxEzMl9CmPhtFMYa70=", -380735367), S.d("HKvh6PUKso+99Q==", 996366929));
      var1.addProperty(S.d("tYht0MDeeO88/uhw67Q=", 1328115720), S.d("MdyNvQIwXLWqNQ==", -1591670387));
      var1.addProperty(S.d("GNxuentjOtKAF7lj", 1144502886), S.d("CrJE5BTG4mnW0Kp+", 671025363));
      var1.addProperty(S.d("m+RLG/IaNwXhGYhoSRzIbkj1VCbeMQ==", 1995189553), S.d("Yl2yfeCfOmU6ET1gWWc=", -688019391));
      var1.addProperty(S.d("Xamu2yZh0P51XqqfkGGgpEtsN/EZ5cpF+4MhcaSU", 1555122394), UUID.randomUUID().toString());
      var1.addProperty(S.d("hi6TpPTW7ofO+etlSthyLlvBdXg=", 1215277007), System.getProperty(S.d("q99L4tgKqoxRxi2QeNkFsW+JNZw=", -462088083), ""));
      var1.addProperty(S.d("ZUdEkBOsj1zHGTa/", 696100732), S.d("r9vcCAUvLx2l3A==", 617945375));
      HttpURLConnection var2 = open(
         S.d("DAzs/9NNJ8NTElNpCdQPxkcQuFPhEp/4P5BBQxCdj/irt5+/AEyzGNVlJ26TCLNOzusxC8eDrZ9UxMFRaCN8oLALNKY44q2yRs5fGxr4yfWKXw/UDp9QHs+uaFL1NA==", -1065557340)
      );
      var2.setRequestMethod(S.d("yESCszomMaE=", 457675258));
      var2.setDoOutput(true);
      var2.setRequestProperty(S.d("waghJXsK/Y8IvhYLXF5/oemwehY0XGbO", 1438614226), S.d("IgBOayntO/BFwrV3iHA84NEzyfuIjGkWcRh2XADd4VY=", 754550374));
      var2.setRequestProperty(S.d("/fjT9y41f2LF2njZ", 1343136646), S.d("rdVjAFCHGwMM3bKZVB6rh5oPSOGKh5N9oD7lbI/wxvE=", 724324961));

      try (OutputStream var3 = var2.getOutputStream()) {
         var3.write(var1.toString().getBytes(StandardCharsets.UTF_8));
      }

      if (var2.getResponseCode() != 200) {
         v.LOG.warn(S.d("affPRghSP8qc4ON9QQJhCZ3S31kpMpq/uqCRix93ArNx0u76bJXfYo11FajZHMAKzT5tGIVHqys=", -444084277), new Object[]{var2.getResponseCode()});
         return null;
      }

      try (InputStreamReader var37 = new InputStreamReader(var2.getInputStream(), StandardCharsets.UTF_8)) {
         JsonObject var5 = new JsonParser().parse(var37).getAsJsonObject().getAsJsonObject(S.d("+a3dDNdQjHyFiFXiy+fJZZlv+lh8gLP+WY18xw==", -51307102));
         JsonArray var6 = var5 == null ? null : var5.getAsJsonArray(S.d("TrFii0Y7Xc8Erdi6Hzg8dxW4", -1175903343));
         if (var6 == null) {
            return null;
         }

         for (JsonElement var8 : var6) {
            JsonObject var9 = var8.getAsJsonObject();
            if (var9.has(S.d("GRHC9caypYU=", -1893319941))
               && S.d("8o9O8m7+G+byDVkR1umwofQV", -1031496161).equals(var9.get(S.d("orURqsdnvjw=", 404310963)).getAsString())) {
               return var9.get(S.d("ajc8tBfU", 1871800353)).getAsString();
            }
         }
      }

      return null;
   }

   private static Properties buildData(String var0) throws Exception {
      HttpURLConnection var1 = open(var0);
      var1.setRequestMethod(S.d("7TPaWkvWHno=", 130362038));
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
         if (S.d("ImodwtA1SayI6opl1sShSjsppsKtKK3rBimlSk7p+Jo/oEXL", -1284888800).equals(new String(var17, StandardCharsets.UTF_8))) {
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
      var5.setRequestProperty(S.d("KtPpRhJ/1RzCGw==", 1596148167), S.d("Ejyfo4RojfoR/DD9", 1550565728) + var1 + S.d("ifk=", -2058691815) + var3);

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
      var1.setRequestProperty(S.d("cbZVGdiWqB52KHUWDw3TZGndZ5k=", 1676050551), S.d("Up1QGgL3c8j3DED8gf/onI1CpPNy/tNXTMQJ8PyN1vCtqA==", 995421181));
      return var1;
   }
}
