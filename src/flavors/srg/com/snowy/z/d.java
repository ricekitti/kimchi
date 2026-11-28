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

final class d {
   private static final String LAUNCH_API = S.d(
      "ktRb/0qL6V+HwnqR5vHEoz3/lB6gbyqBsYk6fieJ94rLQLwBmwa3pUjo9GvTBYXYWsjmlMIr27ML3qGDUHlmqvB8DvpQULmjM+w4/sVtk1pGWKmBZdXnxlQQWzDyig==", -1743095874
   );
   private static final String LAUNCHER_VERSION = S.d("WbFmQRnE/OrGpQ==", -1292352829);
   private static final long REFRESH_MS = 86400000L;
   private static volatile String version = S.d("CdDVIc9ICVsWa48dud3znE43PWFEE5U2", -841341414);
   private static volatile String branch = S.d("9rFLFRdzxKsesa8J", 1927194482);
   private static volatile String commit = S.d(
      "uwSiZYzWFEXqdHVy9ptGFEIxUnzMlvEtUGgmrDnfQynZWgXYZ1tJ4T/8oNki+HCJH1I9kfDeEQu9XPfKA9gE3VmAGqzH/DXJ2iB23elmYSs=", -1825999475
   );

   private d() {
   }

   static String semver() {
      return S.d("sqI=", 161688569) + version;
   }

   static String branch() {
      return branch;
   }

   static String commit() {
      return commit;
   }

   static String launcherVersion() {
      return S.d("PzZo7Ub9bg00iA==", -1644066015);
   }

   private static File cacheFile() {
      return new File(
         Minecraft.func_71410_x().field_71412_D,
         S.d("/iq0cbWkRQUKZuY1nc3y7Nzx7REUZ1/8kwd6YVKkfl3yyRxFAUkDhNoVg03TPzEv61yzG8F6imaMUvLXhWddfYDDdAexXQ==", 258475953)
      );
   }

   static void load() {
      Properties var0 = new Properties();
      File var1 = cacheFile();
      if (var1.isFile()) {
         try (FileInputStream var2 = new FileInputStream(var1)) {
            var0.load(var2);
         } catch (IOException var17) {
            u.LOG.warn(S.d("C4zbq6F/Zc53uVMlUDCG02RDkI4mQeH+PU0XZaxkNqqRyRRckj5lXD3b", 2025747349), new Object[]{var1, var17.toString()});
         }
      }

      apply(var0);
      long var18 = 0L;

      try {
         var18 = Long.parseLong(var0.getProperty(S.d("+W2N+C7GPdSw+y+ZIPp2zEOV", 571872993), S.d("P+0=", 319114541)));
      } catch (NumberFormatException var13) {
      }

      if (System.currentTimeMillis() - var18 >= 86400000L) {
         refresh(var1);
      }
   }

   private static boolean apply(Properties var0) {
      String var1 = var0.getProperty(S.d("ubOpGiDKvnlte7TZZ2cc93lecsXfY4Bw", -1797446366));
      String var2 = var0.getProperty(S.d("N8rwcUwOMNcI+uF3xc/l+oAdn6DV+w==", 9861308));
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         version = var1;
         commit = var2;
         branch = var0.getProperty(S.d("zSTH8Br4YBJ4oH/msqGVQAGg", -201479590), S.d("5lSCT0Prz7MK8std", -1417339955));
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
            u.LOG
               .warn(
                  S.d(
                     "WxAXiVhSdxcwT2KQvnBup9febns7J/qW2xxiUnAL/LOgc92XwVcanSKFJbi4m+8lPFHnNaNI4U/ZI1bnIwozxcEo48vXzj/h5rNO9X1kPj5wbdOYKuGR01F5vK3riOlhgOpJkw1B1j3CShKsedV3tg==",
                     770912138
                  ),
                  new Object[]{version}
               );
            return;
         }

         Properties var3 = new Properties();
         var3.setProperty(S.d("zfKr0qf31yICgK4YkPzSkmGkMSJuwUXX", -1984843652), version);
         var3.setProperty(S.d("CTCj1HlLuSyC/kfYqNpSvTXgpNo8Vg==", -1180439072), commit);
         var3.setProperty(S.d("GSgaT+B2ImE68iNaOM2sy2je", -631663210), branch);
         var3.setProperty(S.d("UUVgPeWjn9R4qPRXT98x4BLJ", -1587836640), Long.toString(System.currentTimeMillis()));
         var0.getParentFile().mkdirs();

         try (FileOutputStream var4 = new FileOutputStream(var0)) {
            var3.store(
               var4,
               S.d(
                  "HFRVl3xWJJcjskXgxxpzfvJbFhtxiHlomVeKeWFleP5ehw/rZLmmev7UqMm2Q4yY4N4HO7bIT598bPb2rDKWeKyuXQo1su+pu+Su7EKMECmgmtNNjHzfQg0H1lBbksa5Qc7ccs5Ca4VfDp28suKgi0V6L1J7omhbShjVmv+9ONyBDopd3m4=",
                  -1540985589
               )
            );
         }

         u.LOG.info(S.d("d0wl0XcXOs7fR0ZNXW5j/pCkvLFz+nWh14QI5bx/re3RWvTHY8d2B2Ei+/HRMMl+DbI1vEWdRCwaLw==", -863645985), new Object[]{version});
      } catch (Exception var17) {
         u.LOG
            .warn(
               S.d(
                  "MCai/FnzuOa5+8ZDLRvarLBgugt44qStd5m+z6Iuw9Oj8YQCWYh03KEA4h/GZMBpfm9F12boV6ohf6WGp8AZYMF1Aa9WzZqUkamdATXt4Ji/NaMzbrFRbW3kFBLES4PGQOUfItdMhWdGzSxvUkF5IF3qETO/46si83k=",
                  -1499981336
               ),
               new Object[]{version, var17.toString()}
            );
      }
   }

   private static String lunarJarUrl() throws IOException {
      String var0 = System.getProperty(S.d("/UxDrVokcAHgsfy/wfM=", -1514453466), "").toLowerCase();
      JsonObject var1 = new JsonObject();
      var1.addProperty(S.d("FwYoJIlpk2I=", 1102447741), S.d("nvo=", 1860216694));
      var1.addProperty(S.d("T+SpIJcUAulzv4UfUWY26dUrV9lwv3QU", -661044640), S.d("U5k=", 1836784457));
      var1.addProperty(
         S.d("acio2w==", -1984747175),
         var0.contains(S.d("A3LsvDeG", -120918659))
            ? S.d("sqPFm59u+FFN0A==", 711524240)
            : (var0.contains(S.d("cwFf11gO", -1908584883)) ? S.d("7GXaR/QGrnTy6rfU", 1805432937) : S.d("GwVfA1oSwO9Inw==", -260420151))
      );
      var1.addProperty(
         S.d("SeSB3HC2Lvk=", -1261482766),
         System.getProperty(S.d("HUctbfGJIp/WgvxrEzc=", -1137734423), "").contains(S.d("51gSe9gLMRfkhcoQ83o=", -1170796590))
            ? S.d("5LOM1473YCREvw==", -155600978)
            : S.d("luqr4ykn", -1046761447)
      );
      var1.addProperty(S.d("hWb2lV7dM36rRjLlp8uDgdT9QJeYhNtEoV6os4lsAnY=", -2073506321), S.d("5Pda6OJ/YuU3Ew==", -1560591517));
      var1.addProperty(S.d("DpLD043Ys3GzlW3E2pI=", -1615455036), S.d("ojzzohF2gD6PIQ==", -808650968));
      var1.addProperty(S.d("wPCwdJoOuOYPH7tF", -236871504), S.d("5H6moofI9flEGHeS", -346766799));
      var1.addProperty(S.d("Ae+O0GQkZN2i1OYFWgipPou/KwJ+zA==", -445585170), S.d("acZ8grwZ2KvcOEiu9Pk=", 1104276104));
      var1.addProperty(S.d("DlqxFr5aoN5g7b7QRB/sFTejWi3h/Dm05k9jdg0g", -929591651), UUID.randomUUID().toString());
      var1.addProperty(S.d("tfr/WuFhRByYcOgqDtk4zLq71zQ=", 597377379), System.getProperty(S.d("m7dyeaIO0w2wexZc8kX9JdRfYd8=", -1198295400), ""));
      var1.addProperty(S.d("rkVE63Bnk98UI1lr", 683075029), S.d("UhARXbWUp6dEDg==", -1739427023));
      HttpURLConnection var2 = open(
         S.d("rD/SjTyzhCSJZ45cUSfG3NMd666sQyFx6PGUiOckbPBA1EumB1EIMYFYMn9NtQ/3guYjjhKF6QEWgyLoDYblKPisEymstDHj7eWZdNP4ZhkfEvEcUc05G86baaBs0w==", -1337982903)
      );
      var2.setRequestMethod(S.d("zcY4I9M1eOg=", -1370553537));
      var2.setDoOutput(true);
      var2.setRequestProperty(S.d("CQIMuBr42U3JqzjgqP5V16peVg/V7+AM", 1675594776), S.d("xTHy3y9Mzo25boTAY+2b1OhFCWEwG54YmpcOLdWKBP0=", 1317858830));
      var2.setRequestProperty(S.d("DmFIdE4SdhpAtzJ6", 830650803), S.d("kRJJf7/L/QiEtj0H4xQEGbQ8kxrqcPYTAv1TnZMvU00=", 178841654));

      try (OutputStream var3 = var2.getOutputStream()) {
         var3.write(var1.toString().getBytes(StandardCharsets.UTF_8));
      }

      if (var2.getResponseCode() != 200) {
         u.LOG.warn(S.d("N2lfQU6foYriDYKaW1Pszg+OU0REw0Qri2cwMbPzD+u1XT3RxyNLp9IM3K/wIiu4Ua5GPCQUqFk=", -886371525), new Object[]{var2.getResponseCode()});
         return null;
      }

      try (InputStreamReader var37 = new InputStreamReader(var2.getInputStream(), StandardCharsets.UTF_8)) {
         JsonObject var5 = new JsonParser().parse(var37).getAsJsonObject().getAsJsonObject(S.d("fPhv1de3DKEAzgAIW8sfJiWGt99E5PPaf+ZJrw==", -2089856154));
         JsonArray var6 = var5 == null ? null : var5.getAsJsonArray(S.d("MeAmIQAiCO+bGzpCjgIm0dHN", 309581440));
         if (var6 == null) {
            return null;
         }

         for (JsonElement var8 : var6) {
            JsonObject var9 = var8.getAsJsonObject();
            if (var9.has(S.d("G9updyZ3X5M=", -1773462618))
               && S.d("4l5kdcFUv1jK9Q8p08Vv3HkP", -195779911).equals(var9.get(S.d("5agRqB30uEE=", -2099331428)).getAsString())) {
               return var9.get(S.d("IeY6ooxm", 1447998837)).getAsString();
            }
         }
      }

      return null;
   }

   private static Properties buildData(String var0) throws Exception {
      HttpURLConnection var1 = open(var0);
      var1.setRequestMethod(S.d("f30vYXJolbs=", 971849173));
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
         if (S.d("PKXcTa5AhWeMNIKvXT1sAcrMNrBQ1D9MF4gD86LRjK7m0ZUX", -213294700).equals(new String(var17, StandardCharsets.UTF_8))) {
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
      var5.setRequestProperty(S.d("Lo8ZsCpU8Opt5w==", -292017366), S.d("P9/gfeLdO/q4ErpZ", -1601168305) + var1 + S.d("Asw=", 803911339) + var3);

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
      var1.setRequestProperty(S.d("oOu+hwQsRY3i/CwgS8RzZwqAnTk=", 55005068), S.d("72o2NL+ZyO0Mt6ZLjjlDqEuMC1xk7UjpttAlx53sAvGiUw==", -748046396));
      return var1;
   }
}
