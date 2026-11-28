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
      String var1 = System.getProperty(S.d("2z+Vn/+6vYraXo+X+5oz9buVTBzmIN0A5+I=", 673756948));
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
            System.err.println(S.d("mR1CfHLwGA5PVNjrgeD1/g==", -1761512695) + var4.getClass().getSimpleName() + S.d("ABJy+A==", 254350351) + var4.getMessage());
            System.exit(1);
         }
      }
   }

   static void run(String[] var0, Consumer<String> var1) throws Exception {
      Map var2 = parse(var0);
      if (var2.containsKey(S.d("8tYDvE6MbBeQhQjQ", -176622875))) {
         var1.accept(
            S.d(
               "Fzu0QTZ8FpmNtMq+TzakV8arcpczMYQjYv7V3kfhY6O+KVhpc5pR8T8A0kOShOLblyHZ4Tv4mRg2+Yqw8eoi2nJNb3Go/ioy0Bb+79P2XaCF2KMPRVE7iFswPsl7Q1o0PIcdMAaz2qU08JKpqgpG6zcS0cyr5dmkmyCRFfA9bTwKVlLyKh8i+khu6VKb87SDMHvitTqWzkYQK9xq0O+0cMgO+7XX+gcNgXR93knklLJetACIc3coP0pytVrr0E1SjKMef0kbIjmBIRW/qssaCCncdK8Vkh6+CkRlDEAIz7tJufdTf5xgFjjipGs/lFdNg3TQkZxOejIVN1Gn5hor8KGxoVn8YZcNzINNZTlOn1gBPduswOtaUtelyYVOLq6ndK1zvmvsyQjyh2qKrGZvJPFa2jN+fNSamDSVpZruey6n6qmJyvGEkfWnkIGiKSvk9bC43zm65pZ0wIvovyV0mqoJKTpuSEYiyZB5+/SdmszJrtDHcsmSji0j917xKBKym2NMhpzTWz6uUgbgtmPaoEnE+SXqN4KXSykYn9aH40MUBI55yoxmagOT00fuWmC68Sd5B0hDOd+EFxZDILv0HFjbxZSW1OPTUp/FIxFyy8SucvT7/FNJdKTdNJW3MD2Kzgg1aNrgdzexdJGpdLRSKq4b5dZk54sp+kSfUI1+bwjO7Ls4nzbjAWrGXQp7d9YWimSpCWKg7uHSV+c02S7veSNYuyB4YWHF4G620eBRYqCCCpg/pfUYEgq/i38LUvGobY/awzGxyZh373j67odzbBxfnSj505hN4QhwPswg6huEQarDxE1df6qt0hJAOXZCTA/C9ND2lpYVcR7+/WrS5JFDawMjHpVUbMWb0CQeCfHChC34wgbOvSgP4OJpOxWctOUVK/w1SgUDCa9gpQvreYysDQFwAUcJRaCZCtw1KlJUD+jUG7U8MLLls0rE6erSU+108eOz/+ZZ0Q==",
               -1632022707
            )
         );
      } else if (var2.containsKey(S.d("aQ8U2vkjfLqijTpP", 319010))) {
         String var10 = Attach.ownPid();

         for (Attach.Vm var13 : Attach.list()) {
            if (!var13.id.equals(var10)) {
               var1.accept(var13.id + S.d("voBvFA==", -1673935003) + var13.display);
            }
         }
      } else {
         boolean var3 = var2.containsKey(S.d("djrmdlieuxi4nnpDeGewBg==", -1909726078));
         String var4 = (String)var2.get(S.d("U2beBQ9gllGAuw==", 1950818805));
         if (var4 == null) {
            List var5 = MinecraftFinder.find(var1);
            if (var5.isEmpty()) {
               throw new IllegalStateException(
                  S.d(
                     "8FdQJ8kfMFnANr1AXBM90EM9McqswZU70POp2CmlOlM1SjxAPC4krQxCFFMwXAfP9av+7woeBuBkTnZPxUPHO40vTzF8W5Mh5zaWuFqVkZOt0o2abE03uyKN8W7EJ/8FAtg8mmpSoM5/3LMimXIxmG4ef/or23Qu+PJaVo8XIdhaidx6eDECDcj+WgTxw5F981J5ltG4TrsJo6UrWDSiSrI4VuDMna7qno7GeOpuTP1/n2/1mbEJjWldaCyxG/WpsUqJu3Pv9Gx1gZVzIKYVAR1CIFPC/hk6nSzYyRdIp1KzVlpurMI1IGO109e6ke6uCfqOZrTr",
                     557240657
                  )
               );
            }

            if (var5.size() > 1) {
               StringBuilder var6 = new StringBuilder(
                  S.d(
                     "b6Rw4dKtDBQWBokrkCzpYrguMO7o3sq5XS2TWjR760JFjXFFc/EssfwgLxDT5HTCt0nzsTEp8okRpX6GGJFOepAhWtdaYpYrjGmwF1a2B/l7d+oYU3nA8ylqWm6w7Q==",
                     -1242112098
                  )
               );

               for (String var8 : var5) {
                  var6.append(S.d("IH0nYvF5ODY85zGyC/NAPAuz", 106608896)).append(var8);
               }

               throw new IllegalStateException(var6.toString());
            }

            var4 = (String)var5.get(0);
            var1.accept(S.d("BBGZCaGwCx5OdwVfZAKHVbyrpwNdHSWsAwtbgCBNx9TALWrUOK8es9uU", 953420835) + var4);
         } else if (!var4.matches(S.d("7SmiGRLJG8KaTJQJ9SyUEhquOwYOzg==", 1526305631))) {
            throw new IllegalArgumentException(S.d("G9qXBgEhWJiGiaUBlB2OWISgZDz9nEf/+cKU94t1jPwtBAbDpVsRCl4vgsdfpvl9ML0pTHB0S0xGK3v8", -366973255));
         }

         File var12 = Licensing.defaultGameDir();
         Licensing.enforce(var12);
         if (!Licensing.ok()) {
            throw new IllegalStateException(
               S.d("lwqxSlwAbk4xgVmGLApurY7+jRS/6iVb0aWISZPD", 1848891271)
                  + Licensing.status()
                  + S.d(
                     "b68AlELd6XHV/DSkyQ0rz3VQodPMlhGKAWaSVFheX0h1TSQLfrojopg+De96AQoqp/N9/dkHIjBTryVpU5RSRaUm6MbgNZePgEhoLwUBZi141W0nnxkxIZRNYPABYlUF5IeVa7Sll+SkkjZaJY1NHzm3E+PXds91",
                     -1366237419
                  )
                  + new File(var12, S.d("2k2hDwasJTyl7NT3NsR8vi13zkkfnHXCv3AyQPLj85Ec1A==", -677082695))
            );
         }

         var1.accept(S.d("Pn6aH5WOaWvnFnyms2zSQTkP", 224017846) + Licensing.status());
         File var14 = resolveSelfJar();
         var1.accept(S.d("Jq8CoYgt9xnXTmmnawqbkGM2manHqg==", -2066114378) + var14);
         String var15 = var2.containsKey(S.d("/+4QOFuJUz1fx5dgRtc=", -971861385)) ? (String)var2.get(S.d("satlG1SLVQK3v5kkwS8=", 134461282)) : newNonce();
         if (!var15.matches(S.d("o6Yg3YL1R/53CPyYTSJOmeo6BwHntawv", 1785991804))) {
            throw new IllegalArgumentException(
               S.d("1YMWQQauDH2c1ip1tmf1C+FHbi01mBB1I+iKfVa76x1pJDHYWtxDV1n38ANBSlEhGztq7b15Z0aFxw6a0sdBa/3Ff+vLWXAZXJ3kMYX5", -282926926)
            );
         }

         if (!var3 && isAttachable(var4)) {
            var1.accept(S.d("3YnzeLkeCRCTUtxPI+Z4KedWv4qpiLKpJhhdmT0fiaBi0Q==", -1219104772) + var4 + S.d("G73tEscM", 453166722));

            try {
               Attach.loadAgent(var4, var14, var15);
               var1.accept(
                  S.d(
                     "q+mdN2wrSQRe4ikvCIqaRDxpwl3qhUIsmcwgkkW5tFwdq6hLe3ASPLvo9KQmO+ifKhGiUiXT7edm8DbyjHyq2Bp6fG/I5zjxlYHlqREaE2ATd3SzKEpXlBocx2lN35geCBmgpSYChQhiIcByyoAYO7KBrLyKiCPAu82peW+FnMY98heZs5gz/Yx5c3LcfAiU7fbgXLMOwJUsfnMJ6xWxIw==",
                     1106431150
                  )
               );
            } catch (RuntimeException var9) {
               if (!attachUnsupported(var9)) {
                  throw var9;
               }

               var1.accept(
                  S.d(
                     "mFeEJ4F3aIJjFv0UjsuQCK5XtY2pDUqpnWLviQ7rUQv9qX2bgXs0kKGv2Kv4uhydtxYFHDvv+hzERq0gUQazbWgJu9Fo5M1TWhO2slpDX0r/VchUY2933cOlEf/Jzfioti4ZITCnaJHJb1EkJNTjcuUKQ1B8Th7bQW2DIkogJr/sK5GbOWYrFud8",
                     -445209310
                  )
               );
               NativeBridge.attach(var4, var14, var15, false, var1);
            }
         } else {
            var1.accept(
               S.d("Z3PG/yWnN+8RBi4JxqSCuiW/2yB2fbG614W/DX75zflClw==", 1529992933)
                  + var4
                  + S.d("mjvRxtJEyCfZbQA5wvmHA9e6965TBLH0nSjbvmeLFcW6UYIlOXJdNtuX9rLegFIOlNqXS8f4E9lSJw==", 1977333547)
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
         if (var1.getClass().getName().contains(S.d("SCAb1BynN9S3FdxY+BxyqVoW6ljTtWL6LZ9qJyUpIeWXgYWmYSoRlxtd4K1w3xXhgCV9zokI", -961694571))) {
            return true;
         }

         String var2 = var1.getMessage();
         if (var2 != null
            && (
               var2.contains(S.d("X/xSlBWdrdFJYBE+Pllo5BWXFjLstZ7AXTXhX65ZwkW+jeyp", -1628250982))
                  || var2.contains(S.d("BtdnYjQI/CmltkDPF6qL0PzecmMZz8IHIDBbhM6Dt220YJ0KVbqqEYtTtXg=", -1536498981))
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
         var1.append(String.format(S.d("CInKg8oR1Ao=", -426661049), var5 & 255));
      }

      return var1.toString();
   }

   private static Map<String, String> parse(String[] var0) {
      HashMap var1 = new HashMap();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (!var3.matches(S.d("9RWqfbt/C9g6xkcEQ8xA4RnsjpNBml3UXO4PMOP/6jlAYuaFhum705d4U7+8SfiEXhwxbthU+MaOvh4h", 2003679930))) {
            throw new IllegalArgumentException(
               S.d("GfmcRc9NI6b79ivYg3RDPRLsl/hXVtH4Gi8oJAX45xo=", 1180757685) + var3 + S.d("pyqJjq4uSvpbTsen/q7TxPSRFL49lNLyZVI=", -1116265873)
            );
         }

         String var4 = S.d("tl1RdOooa6Y=", 1984570757);
         if (var3.equals(S.d("MKuPbrkm7sB7JA==", 1912758225)) || var3.equals(S.d("qZdUdz/YECnM1OSQBvo=", -891664153))) {
            var2++;
            if (var2 == var0.length || var0[var2].startsWith(S.d("bnDeEA==", 1886743023))) {
               throw new IllegalArgumentException(S.d("KcmclS6mTZmm42VrmWXxz/4v1qvk8vaYOkEZNq3RemutKnUQ", 1512345824) + var3);
            }

            var4 = var0[var2];
         }

         if (var1.put(var3, var4) != null) {
            throw new IllegalArgumentException(S.d("0CrivjPQFGlvWdpuZ+SlFTXftz3Sv7uy5d9qEDDINYtsUrK1", -1054960290) + var3);
         }
      }

      return var1;
   }

   static File resolveSelfJar() throws Exception {
      File var0 = new File(SnowyLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      if (!var0.isFile()) {
         throw new IllegalStateException(
            S.d(
                  "23k6vIH1eeGroUcBuBPXmcZ/3prn/8z740S/1X38fhSAVN60cnDrxyg0oP0gK/U7TRNmuT+c31YlvixoPm7FDQPOlR0Vd7bJThuGNzWCNeTXHjsS/lY/viBtjApIsvc7bB/DdPMQQI9L5V7+YKjmmAsMGQ94UjmtPexm+v5dvNkBH8txsU8CH37ylnIpCw==",
                  -1296311310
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
