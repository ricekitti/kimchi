package com.snowy.inject;

import com.snowy.auth.S;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Path;
import java.util.jar.JarFile;

public final class SnowyInjectAgent {
   private static volatile boolean started;

   private SnowyInjectAgent() {
   }

   public static synchronized void agentmain(String var0, Instrumentation var1) {
      start(var0, var1);
   }

   public static synchronized void premain(String var0, Instrumentation var1) {
      start(var0, var1);
   }

   private static void start(String var0, Instrumentation var1) {
      InjectLog.session(var0);
      if (started) {
         if (!injectAgain(var1, var0)) {
            InjectLog.out(
               S.d(
                  "U7pxWs3NfYBjgdFkfBKJkNByrqoPCJ9g5dJAUKS0JjDE2GSt5NaNKFsqLC66937y8I/HetqTcwmMTxBUVMGjoZ+rLNR2hk8nb3eaV/YFgUrx/xBoSCVDhqz1wMSkCxL2vV+zQGDIusE=",
                  -1799881721
               )
            );
            InjectLog.done(S.d("QSzNy6xuHvq4RDH/dJH6NVzkh3qOEwPWL4dURZoOU0I=", 679805093));
         }
      } else {
         started = true;

         try {
            InjectLog.out(
               S.d("vW+2A1CVjMZDqWi87LhPPv6Zaaux/RoCo5x3zLs1usbEyEQdOBAe2VKG32tDsXI9n+eImuRCltH8haWsQ9UD7e7Pz5Ap/Fj2ZHERrixQn6eaBjpA", -72463929)
                  + InjectLog.path()
            );
            InjectLog.progress(4, S.d("Ev3kRK9tJ3WktY1BRrCLbmRZMlLHTaHSqBTwvMNZJkMS96gel1I8ZkgA", -481748395));
            ClassLoader var2 = findGameLoader(var1);
            if (var2 == null) {
               InjectLog.err(
                  S.d(
                     "yM2bCRBtHQ/qP9eNFRcruNxixLoooCbGOPVY+cpvpDrYVeRYaNYV7ssZqpYvw5XBx4XYI8fQ3/+9Mle0suY3DSaU1RF0xNpkU2pB8b0ybdsQ6X7Q/z8oYNmbkS8FuWojsqmYyqjLGOyu/AMIsdcq2dBTJk+sVCDhFKfRQf/x6XRWDSSvybzxt55TyBifDsCjCbshwlRIGh9nGuG6NxEOkSI7XUlFfHNI1ff1LaaM1OFo2dcZpnWy/Au8TFyyA324xxYNKw6dF/3phvwyAzz661+q028IwgSEbunl8w==",
                     -1246578457
                  )
               );
               InjectLog.failed(
                  S.d(
                     "MyTlbaDpxz7X9D4JFbPeNTSejH8rI5i2kF4SgQZ4SNilrjtg4gKVnJrxkFMNlZNkC7h4yCCSaEQ3ovWDMYjyQkxzLfNEcNoAtG4uJ+nr73oLPCbyzOD8STSVAdS5XONL83kNaNGzIrZu/SDGFBDMkTq90k+97Q==",
                     -1097025306
                  )
               );
               started = false;
               return;
            }

            String var8 = detectFlavor(var1);
            InjectLog.out(S.d("vk7onargpsqimys/y4b7TeNbcRVWfsbau66jRJUPkmc0zpBwndrkhmswzzC9MpmD3DKhalVqRbF2JHysrQW6A+WIW+LWuw==", 1131068155) + var8);
            InjectLog.progress(6, S.d("Jll39Ytj3JYhslkoq3yT9AYMAMyegiNgtGkEGc+/ytQ=", -1221874916));
            File var4 = unpackFlavor(var8);
            addToLoader(var2, var4, var1);
            InjectLog.progress(9, S.d("u/VuJhRDSGhuqKnAvRFhiOpACv/aUv9ezRjyCQ==", -337394716));
            Class var5 = Class.forName(S.d("+IJU5SqSi3hxN9JkMpqb3wtAY68eFib63dV9xeoICqgJ4eSyu0Vk5CSBD3Ja7BvsvJyENRBvAts85HHI2vKLQw==", 297044156), true, var2);
            Method var6 = var5.getMethod(S.d("Mglx9BlyLsKPHw==", 689206520), Instrumentation.class, String.class);
            var6.invoke(null, var1, var0 == null ? "" : var0);
         } catch (Throwable var7) {
            started = false;
            Throwable var3 = var7.getCause() == null ? var7 : var7.getCause();
            InjectLog.err(S.d("IvFbux+7VdkiZlkPAtRSvP6shrqLrI6TPiuCLughYxqlx8eSLljtFsYLF54+RpgicE/dZyiJ", 1395652938) + var7, var3);
            InjectLog.failed(S.d("H5oA/3cimTDTw/PWQYqaVqdSW2A6zqQNv3w1Y7EneTc39Src", -1268557450) + var3);
         }
      }
   }

   private static boolean injectAgain(Instrumentation var0, String var1) {
      try {
         ClassLoader var2 = findGameLoader(var0);
         if (var2 == null) {
            return false;
         }

         Class var3 = Class.forName(S.d("RR/2ZZaXX3pOQfY8cam0+UNO5QP1bO2KdxCuNuw5R03NOisXHbFELrkntyzjIY7jYZdQ0vLRK9UQ36W0BTV2TA==", -1436809721), true, var2);
         Object var4 = var3.getMethod(S.d("+AfrWskLy8oSJz794EwSqg==", -159224495), Instrumentation.class, String.class)
            .invoke(null, var0, var1 == null ? "" : var1);
         return Boolean.TRUE.equals(var4);
      } catch (Throwable var5) {
         InjectLog.err(
            S.d("3qAIMMrXKHeTUoaY2owclUaaaqRtR1R6LdTPdH0NNIGfmZqf6RxzsuUPqwnuxRNrhxmReIEzfmh++SwSzp3H1Aot", -2120172222) + var5,
            var5.getCause() == null ? var5 : var5.getCause()
         );
         return false;
      }
   }

   private static String detectFlavor(Instrumentation var0) {
      for (Class var4 : var0.getAllLoadedClasses()) {
         if (var4.getName().startsWith(S.d("Fk//oxDgsOcBwfUhVq9xK4Yia7Va0XDmnlAPJiTRm7022mbtcyUzU0zpdgaadA==", -1655083067))) {
            return S.d("ngCPis1eqssxCuUkagE=", -1146867660);
         }
      }

      for (Class var12 : var0.getAllLoadedClasses()) {
         if (var12.getName().equals(S.d("ZSJbfMjWCAKVm6scGoa8n30PWEbnhkXIBsvcJ44SFMHsScIwXx+yfRxvxPCZbCofjUPsQRNsEjACagYh", 559392098))) {
            for (Method var8 : var12.getDeclaredMethods()) {
               if (var8.getName().equals(S.d("CDkZNVeYjXLR+0HEdNk=", -2026608123))) {
                  return S.d("KsxbsWuS", -991118997);
               }
            }

            return S.d("krc9VIEh", 1880077740);
         }
      }

      return S.d("sWK5dMjBfSrXEw==", -1968769865);
   }

   private static ClassLoader findGameLoader(Instrumentation var0) {
      ClassLoader var1 = null;

      for (Class var5 : var0.getAllLoadedClasses()) {
         String var6 = var5.getName();
         if (var6.startsWith(S.d("56i2BsRYKxK7mIMSHv0RFNvZCEIflqGIeE4xXg==", -1345310269)) && var5.getClassLoader() != null) {
            if (var6.equals(S.d("INo0jXlIi4SX6B0tGmyzNr0+K+MuPk/Til7UBBxB56VUPgYeskiQUFh0pgJFzZhLdQvOIEeJTD9CfvpP", -1898409858))) {
               return var5.getClassLoader();
            }

            var1 = var5.getClassLoader();
         }
      }

      return var1;
   }

   private static File unpackFlavor(String var0) throws Exception {
      String var1 = S.d("/y8otkHr+GE2JbPQXkL/cPpMpNxONjplIir2Z4vA", 188587149) + var0 + S.d("ZhR1mWbRD1k=", -971074129);
      InputStream var2 = SnowyInjectAgent.class.getResourceAsStream(var1);
      if (var2 == null) {
         throw new IllegalStateException(
            S.d("Z35TKdCxgRs4fESIzJe96YCFxA6hconhThekUHGeGoXsodPg6Z8TbkRcrH6eQayD+YrKTuE2GeBk9D8BhnsMSal7ozsckxIVYTPN0Q==", -1684127819) + var1
         );
      }

      File var3 = File.createTempFile(S.d("aRkNIGPKPsH1Iebd", -1773662772) + var0 + S.d("Ubc=", 633946779), S.d("fB8XLKjVzjQ=", 1699567708));
      var3.deleteOnExit();

      try {
         FileOutputStream var4 = new FileOutputStream(var3);

         try {
            byte[] var5 = new byte[8192];

            int var6;
            while ((var6 = var2.read(var5)) != -1) {
               var4.write(var5, 0, var6);
            }
         } finally {
            var4.close();
         }
      } finally {
         var2.close();
      }

      return var3;
   }

   private static void addToLoader(ClassLoader var0, File var1, Instrumentation var2) throws Exception {
      if (!addViaFabricLauncher(var1)) {
         Method var3 = findAddUrl(var0.getClass());
         if (var3 != null) {
            var3.setAccessible(true);
            var3.invoke(var0, var1.toURI().toURL());
         } else if (var0 == ClassLoader.getSystemClassLoader()) {
            var2.appendToSystemClassLoaderSearch(new JarFile(var1));
         } else {
            throw new IllegalStateException(
               S.d("ozqau4XNfNzoyfG9N+ZO6ChJh8J7UzkAfXb2SaA5Dv1ei2+xFqDCx2v+vzc3L/VtgqY=", 426588969)
                  + var0.getClass().getName()
                  + S.d(
                     "LJy9Iz1Qd6Rzu0kAUFWFiyGGnLBGoKfBWKMDNpTpyrR+Bwg/5iEKvbum1/DlxTv7DGR8ojofPh8dEAmf1gghzyTOUFrfkoM09r5d3d5ykx6BrST5LGHLaefePZtRAYw6ALGiKHvQt45e3yKyFNBVN28Ohu0u4hbMX94vNC6sLp32ilF1tbKFTXNPNIfTissUTfUM7zzMQXOtkv0vvRE=",
                     -1498099608
                  )
            );
         }
      }
   }

   private static boolean addViaFabricLauncher(File var0) {
      String[] var1 = new String[]{
         S.d(
            "M/tg7/4HtHep9Uin+8n1IyA2iJ2EDGNLqBL8wMsverLqUl2YYDacZNUwbnWw7nsNRUUjJxr3swUHnrr7TZrfacxdzfXs5VIFXeHsiaZRfk58RPWBaI6hvKWmF2x4pcG5+bhQsA==",
            823519352
         ),
         S.d(
            "njDNmv6SrShB+LAibFF7Bb1wLnxQSbvCFUHvfDLJSR1IRy5QClFvur3mktVsK5zMTvxBdv1jWbI/v6jjr6x78KhS13WSrRjeo1VC3JsUffK4xRJ2QCc4j4QhkW070+IO8UP5cKK0hzHZTpISNOU=",
            1615699885
         )
      };

      for (String var5 : var1) {
         Object var6;
         try {
            Class var7 = Class.forName(var5);
            var6 = var7.getMethod(S.d("q70z2HBUBlwx7kgeh4KQ3x0z0/zQ6g==", -333682722)).invoke(null);
         } catch (ClassNotFoundException var9) {
            continue;
         } catch (Throwable var10) {
            continue;
         }

         if (var6 != null) {
            try {
               Method var11 = var6.getClass().getMethod(S.d("ux3ayz8PDMmvA648AbpWYmFAB14pe2AEofXPmg==", -1788069531), Path.class, String[].class);
               var11.setAccessible(true);
               var11.invoke(var6, var0.toPath(), new String[0]);
               InjectLog.out(
                  S.d(
                        "QWUGQ1tmlpSOxXItTfi0HjIvth3eWgr6JjsOPN/Cq7qdn+JqrVcIQb6y76BqOraEb/tecZ6VPPd4wpXpgt24msV3LqBLLWh49XKbHApPVb1h6tOChN4O92kRSVquP2ulY8lhaDD3TaRfmikMJ7N1D3qRbyugZQ==",
                        -647283693
                     )
                     + var5
                     + S.d("JMGt8Q==", -1153397553)
               );
               return true;
            } catch (Throwable var8) {
               InjectLog.err(
                  S.d("JqyprRUF4VfoqFuCaBkVXMWfNJsEsKff0if2ZqLRnPaJDKGqxW0pE9wyBDLIEYBVvVrkFJlG1gk=", -1590102127)
                     + var5
                     + S.d("Ozfc1KLGSnUCMrctMizhjNuZ", -2042224671)
                     + var8,
                  var8.getCause() == null ? var8 : var8.getCause()
               );
               return false;
            }
         }
      }

      return false;
   }

   private static Method findAddUrl(Class<?> var0) {
      for (Class var1 = var0; var1 != null; var1 = var1.getSuperclass()) {
         try {
            return var1.getDeclaredMethod(S.d("8QfwIt6FeqUDwDd3", -651454882), URL.class);
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }
}
