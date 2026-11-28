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
      String var1 = System.getProperty(S.d("fZVB9AEci8s8TT486Hxo1Kuyo/QZ5Gz/7sE=", -491837315));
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
            System.err.println(S.d("WEC+vWDVGR+5dSEc2fcetA==", -1209763560) + var4.getClass().getSimpleName() + S.d("vNUZmg==", -421513564) + var4.getMessage());
            System.exit(1);
         }
      }
   }

   static void run(String[] var0, Consumer<String> var1) throws Exception {
      Map var2 = parse(var0);
      if (var2.containsKey(S.d("PWPjiYyx6F17MLmc", 2048766847))) {
         var1.accept(
            S.d(
               "BT94oy2ECHVcKvp6OWaDmTIaps3Bfv5iENLMtBpL3njFM1zEG6ha6BbGOOCTzP289/QVkcxDK4HG+04Un62bbLJznXVY7oPHgzfKo8eSlcXDG7bsNj5zys5fU2mJLIBQn3WIu8Eq1KDpptbLs1c8OJocEyLf6mX6qEzcll9CR7EgM2b4V6T1CPKcjmDzSh/Qw8X52y7KsME1laowdqUvc5qbl2325NBR3PzSkchXYfKgVhUW8uzoSOlRupAroyoMD8FCArf6+cx98UfPknBWjOm/oHigrJN6VcUFG+POM286l5DKmwF6UBB89itSo68e9DArHPag8OeG09U2Kyr+EasA2DCFJfPH5PBYIOpCuteuCXbDjzf3cOcdXUH0/r6DpuMJfJHqaAYntf7KqxupcsgiIp1GNKMFX2OtxS7zr1Vh4GU3xp591Puxcf07bf3CuXh4JNJTWIabXoykPCeR1XgTorC7y+cAZr91C7jMIywgIyJ02ZSRdlluS1+i6Ryd3Lqq7n4/ZiKZFUkra9W2LZyd2EI7YelKC2Bc/oHwq6QTTSR/1DTN1xSRvNpE+Z06wYXoAHfIuCFrF2kqijhiTQowvYqDdtIrxYVoYeqMrnkuUEDQMj0ULWMGAwcM4/fKiaPqzOM6l0OCHy3rNCjtniyqbtNbOmU/Ga1T8dVOcL0oREZXyGI3MtDu6xYtJT6Np3GDMHdRi8BHB4NosEL/Q63ZRNSPgCIU1Lq5yr+4E+COx9aQx2pAHvKiM29p+hMx5cyZe3uRyY7pT3ksIW6r3n8PNq0aMvbIWnstOiC4clyHNLr5D0DAAD0xiPEaMymoc1Sus/DYBaGcppjQLMElizEa+GCwrWCKxe23VVtEjzTRmIwnXwXJ/kGG8V77uz82TZILiF0C0vg6IE7InRCxMm9zACx+aFvx5Yy8uzChYh4BjGCG7L1nDszQVOriDOxMQuYG54Rn68q+Yg==",
               -1837703054
            )
         );
      } else if (var2.containsKey(S.d("Vms1b2em94OLNK1c", 1102033657))) {
         String var10 = Attach.ownPid();

         for (Attach.Vm var13 : Attach.list()) {
            if (!var13.id.equals(var10)) {
               var1.accept(var13.id + S.d("3m7ThQ==", -849657459) + var13.display);
            }
         }
      } else {
         boolean var3 = var2.containsKey(S.d("gPkTgjveiQ6OIEkWHxlVCw==", -1587422455));
         String var4 = (String)var2.get(S.d("DoDM5UB6jJ5tlg==", 1798576446));
         if (var4 == null) {
            List var5 = MinecraftFinder.find(var1);
            if (var5.isEmpty()) {
               throw new IllegalStateException(
                  S.d(
                     "Edm6QdByIA07j9ArfKsBtBrokzZ2U4C2tOsVxgNmRqV0092Rmjdrwiez9zW0rBeTQsUdadt29OQGqe1F9bfQgaf3Ohyn3n2UC7jexIt2JqJyJ2TYwh6Twhadj7eYc9sxVlb2lhPZ7MjfZCLkNwEYI+J6TgYHc2I6NHbVyfB1cKJK6I9w6cc6vNOkmOD8NQzTLFBiCiZGPFYtoAgAa4axOeSkoQiOsq2MssbeTDKlkLNVBgGwNJhscjifHTzzcyA9Hvyag7XyjQGrJ4Wy6+det2wV19VcYQhS6djfb3rQwcWHOlveQtw0RV6lrrBKrrMnouqAJDIv",
                     518742328
                  )
               );
            }

            if (var5.size() > 1) {
               StringBuilder var6 = new StringBuilder(
                  S.d(
                     "RbpcPq7J59eKHjT+dAlkZTZkIqPyZYHLwLRVhMDYRMsfLCD9wabcNNaq20F6TzIH9oF+VtvZCz05RCE9UTu451hMKjo9cL/FwXbg/dVYcTJJK+IkXzOdC84uEioz4w==",
                     -550559022
                  )
               );

               for (String var8 : var5) {
                  var6.append(S.d("RWqNon6NNqJTVHkNH2X+ptgE", 23602267)).append(var8);
               }

               throw new IllegalStateException(var6.toString());
            }

            var4 = (String)var5.get(0);
            var1.accept(S.d("v7xdil9eMvOWpZcpaB/37b/ciajhggnLdodBBJHa88dzw6e6MBBSsbph", -1782766106) + var4);
         } else if (!var4.matches(S.d("65wmOND75hDjeS1cKxX4pj9Si+asbg==", 1486497827))) {
            throw new IllegalArgumentException(S.d("Bru10YHVCK0IgtOFzIJHf5Bx9wGyDkKAcGysQKhwMR+H8H9LxQ8miebwlb26j9HAor5Q88P/XGVfZMP5", -1345089728));
         }

         File var12 = Licensing.defaultGameDir();
         Licensing.enforce(var12);
         if (!Licensing.ok()) {
            throw new IllegalStateException(
               S.d("veOxP26lxBAieo7ZHRPxzwUczgjCo7+95cTj3hpT", 644119642)
                  + Licensing.status()
                  + S.d(
                     "K6BBMPk9g9ZALRev5OEGiLS0ay34e58MBWa75cuYjX67Q3qgRbE5vWFoHTuoyodDf0kxbT5BIDq8JYIUVETBA0YEgOmnBFIOZm/EE0v8UudEIwX3k11+7ytfMJMyYnMoJhuKund25lYQoTUN2mD9xUyso5Ba5TyJ",
                     531150632
                  )
                  + new File(var12, S.d("8NYoz1UXDnUEPuo4dA/yubMFbQhAodvnu+NjC+0KaCOBdw==", 451458734))
            );
         }

         var1.accept(S.d("LInh0zr7s33lIATYOSS66VkZ", -1394079653) + Licensing.status());
         File var14 = resolveSelfJar();
         var1.accept(S.d("qEIhC8ZsJzXY3rKrrYVGbm4x3Vf6WQ==", 1156298503) + var14);
         String var15 = var2.containsKey(S.d("oF+t+S9PKWoN5Ad/oL8=", 137859847)) ? (String)var2.get(S.d("pB21U0bqJU9MF0Sbu9o=", -717127252)) : newNonce();
         if (!var15.matches(S.d("TGrSwNFHEi7syuBdREgAhjYGZ2Q5hY+s", 750471552))) {
            throw new IllegalArgumentException(
               S.d("o4qHzkfDX2olQKbQCih9ZT11qj7JwMAlFyVvWPgk3t10v3Q+EOPu8EZ1QyN4iFPZo5/KYG/5TM6lR5LoKNnPc/UirNSttXCMFOnn8Mbo", -354721841)
            );
         }

         if (!var3 && isAttachable(var4)) {
            var1.accept(S.d("WEbPxhcBBDwuWoyhAQLqbQOYZM0seQZBybQ03F4nYxqizg==", 620356429) + var4 + S.d("fuxOX9nU", -1619150047));

            try {
               Attach.loadAgent(var4, var14, var15);
               var1.accept(
                  S.d(
                     "IM+rE4We/ayI8kF4otLtOK82WsZadOeT3Y7D6VPH/MtF0a3GHDnLbZZICTLm419lBrWh5YjpKW2RD5ql22bs4pXMqAM1X+3opT4mztBJB1CBW0GjmbJKW85tjLmfymPMvy9IvgElF8N63KEuJiJXpMO8R7sv13sp94bvASy2i0reyKrDB+g9v+69sbtptYthZwQoClluQWbb93QMBM1sLw==",
                     1917856691
                  )
               );
            } catch (RuntimeException var9) {
               if (!attachUnsupported(var9)) {
                  throw var9;
               }

               var1.accept(
                  S.d(
                     "3bT96gPJ0uenLRx+YH2ErS15eP4ToLUo00eZGir+e7gIAaBBSfF1PldVkiOufzXGXjr2OR75pQ6f4196o021IoxZv5lFH8yIdoXgl1MBcOqcUZ+8sPUNQAW8Ul0AN/4gHzfUvKvnFuBBgawv34qSyVgxkmcgQZ6czgYhkKonPg9pmZs2tb7GzXx1",
                     -35942533
                  )
               );
               NativeBridge.attach(var4, var14, var15, false, var1);
            }
         } else {
            var1.accept(
               S.d("8F0H8x+OGRjk4P6V1auQbLzpTocrSYIQlWW7w8Bl4Kt38g==", -1113341818)
                  + var4
                  + S.d("Ai9mc+wLextPRCUmjHdp8zfazBt2p/ZKCMwNWk5gJsbHIsFEY4Wv+hF+fcJXyGdtLMKZCuqozhQYdg==", 117734969)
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
         if (var1.getClass().getName().contains(S.d("9m7VjATMG1R+LF4XZr7X3yJ3Ng5xnn4pIRTaJgrfwOJrLHmmWH3ZkYVze+oY5yQK984u51uQ", 1226877248))) {
            return true;
         }

         String var2 = var1.getMessage();
         if (var2 != null
            && (
               var2.contains(S.d("LAdJypoVLi71pZ4GvNSsLWQY0chYj0JODjooo1+s8SFYedm6", -202126015))
                  || var2.contains(S.d("rH+yKqm8TqWWE/8PGSajGgshe6cxEFNBPJtJsv5QRnmJKH4G2vfDDqPbOc4=", 2139096550))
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
         var1.append(String.format(S.d("VyNlq9fMaRU=", 1425775497), var5 & 255));
      }

      return var1.toString();
   }

   private static Map<String, String> parse(String[] var0) {
      HashMap var1 = new HashMap();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (!var3.matches(S.d("xFP9LMB1yGuoQYpxqj13wwq26ziTeCNz/kq3jy5jJSH1rZBfihYmN0pIjGBSvjP00cvg93IMS/VeaKiI", -1695165026))) {
            throw new IllegalArgumentException(
               S.d("M82He1t7JgKx/6zzIX2fdvuwOArbBB0ECJH03Vz3n2E=", -1422362021) + var3 + S.d("zTNLWehS9hTJacqHURIlpWVw6xgCpYTglss=", 669869642)
            );
         }

         String var4 = S.d("eF1N9cWDJHU=", -1792181334);
         if (var3.equals(S.d("JiYtxgNSfLn1IA==", 504760213)) || var3.equals(S.d("dEla4VF3IGIQyd5Bq6Q=", 1521292251))) {
            var2++;
            if (var2 == var0.length || var0[var2].startsWith(S.d("vXcsfg==", 1544220316))) {
               throw new IllegalArgumentException(S.d("Fxuq+NQNSaXXCKQA+5XrNJWx/9uuYIPpt3VSEhv5xTf7bMZf", -1686553662) + var3);
            }

            var4 = var0[var2];
         }

         if (var1.put(var3, var4) != null) {
            throw new IllegalArgumentException(S.d("/swg972LGMTazvFUkOalimXW7rNeOcPPrdNUNMkChEe7qnBe", -2133819484) + var3);
         }
      }

      return var1;
   }

   static File resolveSelfJar() throws Exception {
      File var0 = new File(SnowyLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      if (!var0.isFile()) {
         throw new IllegalStateException(
            S.d(
                  "ttYWGM5Xy9kGzglT9wbTPChuBvgCjOmCCHURyASZ8w69wAO8stUKQJwClnNDN7gW9prHZiMzjGqcbLj28vO7ztsgCtI2djAo6tXO6kD3SZSLQIW/B/BhOcC00EP/+fBCg7iTFV2crNP3sivviBySJBUd6n0NO9F+oVEYFXnKsJod2IFQYneOWrvCl10X3g==",
                  -1840191749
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
