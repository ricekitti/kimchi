package com.snowy.inject;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class SnowyLoader {
   public static void main(String[] var0) {
      String var1 = System.getProperty(S.d("pXvtMtlrCDuZf4YlKQ2N2GH58k4L56EbvSo=", -785614855));
      if (var1 != null) {
         try {
            LoaderWindow.shot(new File(var1));
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      } else if (var0.length == 0 && !GraphicsEnvironment.isHeadless()) {
         LoaderWindow.open();
      } else {
         try {
            run(var0, new Consumer<String>() {
               public void accept(String var1) {
                  System.out.println(var1);
               }
            });
         } catch (Exception var4) {
            System.err.println(S.d("STZCVvldIQ2QRmTaE3w=", 970652201) + var4.getClass().getSimpleName() + S.d("vERK3w==", 1077602122) + var4.getMessage());
            System.exit(1);
         }
      }
   }

   static void run(String[] var0, Consumer<String> var1) throws Exception {
      Map var2 = parse(var0);
      if (var2.containsKey(S.d("VUF4A9B5TIl/lDPj", 571922726))) {
         var1.accept(
            S.d(
               "1l1PKjbnYc/X18dqTJLJKd5CH2Wa5J89aiJtSB+eeblC8pvduv2diErxZJr/cDjWDIANsKEobAawADaRbOvAIFpOlwpHShjkymzgUuUk27TnCXTa6BjHgT+y5EV6hyaeMf0viemYgYBxr72FdeZGl56Pt+K769aDXUJa2mxJVzfUyre4SkUUD06m5Dkr8xqr0HYs9GhJKkNr3ODqjkxiVHZhWJ9B4PAHGCcEqo2VP5f83r72tW6VQy6mm9tXGB3GnZqsDlLt9ab1eFSmTobRMDr6Ksr6S/zL5zqEkhR0xS5+Jdb8C7taag2TeRBEYcIvXesmEU8SeAnuhtiQLBwCjuLSpg9lTJQxaCLtL0xNX+igNKnzg9PjP/c6USwjWPmqvu4mZDyCzd2w/zo+wDJXv0ke3nLvthrapBO3EPKnROROEt7mfirACAHAOD/wiGGMO8Jmgge3p80AoiS2CjDxFUUcXGefjDc2i6pv1X6eWADI7FWGzH5/PMtUXqEiUXgjob6S4gyfmW328cKrZMxZi9EXX4iq3QxbtnRbRMGq4u2Bq8K0gK1Tn6TndUTF8J7XKAN39llDL/ToVhzUfYxpWUrcxzCY6efbEhntYgV77gLTzzp9eTwBjIhNpquHD6mcvZsglD6gLCOH1CQjFUscLp4SQcf8pzKnWg5sc1gtsD86AHTIzwwQAkklYtKnc8cdzulr5+HAe8JkoTu+wR57+LNZOBSSAkH4Vsa8d5VmjGZ1cQNRtNSZSV19fF+bUP/bNZHlHR++TqdmtCUaoFx7oGxrEV3RYTynTCLhg77koy4wdti402yzuA3kGQm1bwXiYbSW0XzXOJ1NeCvn/QxuL35RrplfAqtuzhjxNDeXKiqHCzp72ALMWbgvBjJaXvduzjBngIhbrhK/ZZJq76gcN2v/n85PVBSrOf8nJOh5xQrgZYKO5VNKsrB4uT2DbOWlE5tw0Q==",
               -1788186454
            )
         );
      } else if (var2.containsKey(S.d("56VMDCVaw0d4AJn1", 1955927725))) {
         String var10 = Attach.ownPid();

         for (Attach.Vm var13 : Attach.list()) {
            if (!var13.id.equals(var10)) {
               var1.accept(var13.id + S.d("IwGfxA==", -1549429808) + var13.display);
            }
         }
      } else {
         boolean var3 = var2.containsKey(S.d("eajoZPTuFUGfbYj2Fk+OtA==", 1314723720));
         String var4 = (String)var2.get(S.d("XqCVBRl/kDu69g==", 374264323));
         if (var4 == null) {
            List var5 = MinecraftFinder.find(var1);
            if (var5.isEmpty()) {
               throw new IllegalStateException(
                  S.d(
                     "x5uIQacoF0W4E1XZ96AD99WWmZhMFGN74gfnj++xhpDIdCPgCdZ0M1oHFAc2EBNMSOtlSDHLMEgjv94BLjuAOgrrNfrajZfgRo63rGs8Gdq3KtFQIzMbWzL+JqkXC/kQgxXnV8k16rS1H29NUCLpKlk7IjEA4Ki0dj2CYTTI5nWV/1NA1Mg2Kqpk0TLy+kmojjGgxDWqSEzpZfr8B74iBAuXeu7yt0/EVIu0qcYrl+uFKMnwyPdJ48rH4UXO7jnBUTARNNM0ndYLbofeosdPwDL1QMK72FjPQCzZa4xtw5XCee1HOivi8nyPA3VlzWyM1ZrZVFFV",
                     -1804907741
                  )
               );
            }

            if (var5.size() > 1) {
               StringBuilder var6 = new StringBuilder(
                  S.d(
                     "iA0DLTfxzSsmFOZ1kv8ANH24SgUnK2DfaNfXcStYNo4FbMGrzE6MjuIzfwxHy5c7xN7v6rDmH3QLl7umD1Lv7imZsfADw5AXLcgyZZc1VIP/fOQMmiQjf9sRhBtttQ==",
                     1304580484
                  )
               );

               for (String var8 : var5) {
                  var6.append(S.d("ilyQZ/BMjU6Sw5V3ZHlfaqBR", -1522837327)).append(var8);
               }

               throw new IllegalStateException(var6.toString());
            }

            var4 = (String)var5.get(0);
            var1.accept(S.d("37mW5IUCY0d8+aZqcfBoFtK3C6B9eBtwf7Ge1Y7CrrpqXoOvI9PRhGvY", 268457841) + var4);
         } else if (!var4.matches(S.d("6cKUOeuaXgmCreCMJ9cqLDNVFsMX7w==", -953946884))) {
            throw new IllegalArgumentException(S.d("CiTmNxeVhWDYhZBp09Va+aOkjXylUr031HOG1tVpiMVXhSs/orVH8Yw3nbeBpZmbSmpT383wLKcpB3Yq", 299355308));
         }

         File var12 = Licensing.defaultGameDir();
         Licensing.enforce(var12);
         if (!Licensing.ok()) {
            throw new IllegalStateException(
               S.d("a7z1V1aotUIe0eWC/CVimMcalfFbsO0jLTKQ7kwp", -1059814276)
                  + Licensing.status()
                  + S.d(
                     "8i8iiHsXKSRFOupfORVllRE1bXaqjQGvaTWIs4MB0kfm/J5Uj9qppgx71/30k7b1QydWeCRnV9vL9B3fJR750/Pk2OGMGpCJrI7Mym56DGJxDrqjlTT1E9JHdHwbsUGmsufQDtyH/GHZF51RU8Wb+8FjzIlcbQ==",
                     1734604479
                  )
                  + new File(var12, S.d("Q+KfuJS3cqdVDZNyimYu+Ky8dgWX3MOMnESkbHB6FcT7bQ==", -2005005202))
            );
         }

         var1.accept(S.d("KRKhoGiBymUejkCzz/GtTZAP", -1491977242) + Licensing.status());
         File var14 = resolveSelfJar();
         var1.accept(S.d("oJLQLyAtQKB7awUixkltajjdQdIlCw==", 290711289) + var14);
         String var15 = var2.containsKey(S.d("5+wl+wx5KO9rQdQ6ai0=", -146554472)) ? (String)var2.get(S.d("QcuvnPlBX5zdS2oAzuo=", 1208750507)) : newNonce();
         if (!var15.matches(S.d("411YYAIL6blT1KA/PufVFmzFK3DRb8Sp", -1278933173))) {
            throw new IllegalArgumentException(
               S.d("jpxbbpHVOv6BIGJz1LOGtaWz6kYhCqKKpsomthSMWVyJweLgn7SG/I+HLGLjQArMr1RThBViVaNJNZejg74KBs5I9YtwVImyCVgkL+nl", -247745847)
            );
         }

         if (!var3 && isAttachable(var4)) {
            var1.accept(S.d("nKEW2jG/Gz8QJkjVZFmsBwFLgHYw2us/eJpWz/N4y306aw==", 1610431952) + var4 + S.d("yhOxmOGt", -1821846356));

            try {
               Attach.loadAgent(var4, var14, var15);
               var1.accept(
                  S.d(
                     "0DLgIFdwiQTkyAc5yFW+dteYGIoaYffj/QtiBGR2LJuYwio3HhY4kbgclmvEg/qb4qdAy8WieSX40pprRXU3fPbaNaUU7AFNPTeSfjnk/XZFn1+uBMpv//pJj+Rjr0B6Lnvoxz5bR+foN2A+iDnvcouU+P9XwbVzBja5VYt4VrJJqMCs1jDSILA/687Q41Fp+lBrvdh7ZGNPEMXt",
                     17467084
                  )
               );
            } catch (RuntimeException var9) {
               if (!attachUnsupported(var9)) {
                  throw var9;
               }

               var1.accept(
                  S.d(
                     "kSpigIgLBs+Vls6y2PhQDemjZvl20/uOmrm8p7i8tgVqNHHy9ZlXiaXjqbMehYWVcimphfbK7OPdTJShpK5gUxqcif/ZexygjuYAsNLIeeqAQgkYiXP9TsedTxWPPZM85ybHiRUXUNsDjPF1XI/IN7ESWmznUjP1IQu3QDenkmBFg/3opzz0oDDv",
                     410608688
                  )
               );
               NativeBridge.attach(var4, var14, var15, false, var1);
            }
         } else {
            var1.accept(
               S.d("gR6leHJxkdRQYEXWwjRHDHFRU2A0XOlPxk+3QOGeSFqr0Q==", -1136403638)
                  + var4
                  + S.d("TeBGa0elp/DANcYFD7Wd7Fs9nD87aksTRLix0x2kZ54K2fCfVf4H8Q6MGOOhqA/rDyHpLotq59pPxA==", -1107396267)
            );
            NativeBridge.attach(var4, var14, var15, false, var1);
         }
      }
   }

   private static boolean isAttachable(String var0) {
      try {
         for (Attach.Vm var2 : Attach.list()) {
            if (var2.id.equals(var0)) {
               return true;
            }
         }
      } catch (Throwable var3) {
      }

      return false;
   }

   private static boolean attachUnsupported(Throwable var0) {
      for (Throwable var1 = var0; var1 != null; var1 = var1.getCause()) {
         if (var1.getClass().getName().contains(S.d("TiZfogm229gp/ccKRpv3UdBTd7QyYTzz1qhYgZMi315Crf0iaQ7Ur8g3IsmTaPAuhLC8LwzH", 335248624))) {
            return true;
         }

         String var2 = var1.getMessage();
         if (var2 != null
            && (
               var2.contains(S.d("SohEDl0oV3kicwx62C7EY9ikNko3+1FQPJQMdb5YA/FQz83t", 1715989592))
                  || var2.contains(S.d("Kz0Y9WZFjqdPr5/Oa1FdpNc+VK5Ylv38g/UW1OrnXH0je56DPxloIH2/eZg=", 1858900225))
            )) {
            return true;
         }
      }

      return false;
   }

   static String newNonce() {
      byte[] var0 = new byte[16];
      new SecureRandom().nextBytes(var0);
      StringBuilder var1 = new StringBuilder();

      for (byte var5 : var0) {
         var1.append(String.format(S.d("qVERlIiRY9A=", 495382040), var5 & 255));
      }

      return var1.toString();
   }

   private static Map<String, String> parse(String[] var0) {
      HashMap var1 = new HashMap();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (!var3.matches(S.d("iYfwpQ7lDWeR7teWP82PUvt/cjdeHOBShO0wIqVu+cK91YhVHmp9wQELl3lZ+zMdxAC165bIdR8ap6Zg", 1735536263))) {
            throw new IllegalArgumentException(
               S.d("oU4gLVpfutiu3CdexrH38QVOowoz+bLatfQEDJ146x0=", -1558151540) + var3 + S.d("zkfQzn5Lsl2L9g0XCkt2uU0yT2xf/eoTsr8=", 566205246)
            );
         }

         String var4 = S.d("UsmMGUzS7HU=", -1201438666);
         if (var3.equals(S.d("cVzzHIkt5uFWbA==", -1127268095)) || var3.equals(S.d("G7+vsn5nVqlT0f1S26w=", -1592216477))) {
            var2++;
            if (var2 == var0.length || var0[var2].startsWith(S.d("+yUDqA==", -1727526391))) {
               throw new IllegalArgumentException(S.d("MbiWJSbXXdECJAgOhetE2pXBD1ytwefwE+C1kR6HJBhrZFPm", -83848594) + var3);
            }

            var4 = var0[var2];
         }

         if (var1.put(var3, var4) != null) {
            throw new IllegalArgumentException(S.d("7m5U7sPlzlnGm1bKkrBV+cvPI0ry3URk4bLLcTgFgcceXhxb", 1319550387) + var3);
         }
      }

      return var1;
   }

   static File resolveSelfJar() throws Exception {
      File var0 = new File(SnowyLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      if (!var0.isFile()) {
         throw new IllegalStateException(
            S.d(
                  "80HCn1blqP/apODkHW40HHCPTsDeOMjZuQjnot3S7V2I8fxgB64h+xIcMWSOfWo7JTFqwL7fwULIMLSey/CtDnRVyAaaI4uJX+MSeyNXjUv2yQUEyt0FBA5tCQKwUoMrhtEwQGIr725PReuzU2dWUBumJ/S3kcGc6WzK8WHvczfxfNHlYtpkUWMT1p4=",
                  -1427817491
               )
               + var0
         );
      } else {
         return var0.getCanonicalFile();
      }
   }

   private SnowyLoader() {
   }
}
