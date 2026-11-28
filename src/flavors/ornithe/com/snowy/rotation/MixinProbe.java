package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Method;
import net.minecraft.unmapped.C_57778754;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class MixinProbe {
   private static final Logger LOGGER = LogManager.getLogger(S.d("chzvyVo3cgjgGEz3PZBSIbco", 1611352476));
   private static final String CONFIG = S.d("6ArgHdBY+FTNJT/SEFunl6RRCJPp4XbM8MNaKopnNj0DUg==", 2088538989);
   private static final String WALKING_SRG = S.d("KDyaRCZ95p/gGvNkFpH9AibHZXhs1cZnI0Q=", 348111177);

   private MixinProbe() {
   }

   public static void report() {
      LOGGER.info(
         S.d("TBVyGXa63bwloDD6IXZjOvyXWN63q3m9Eq5AkKHGYivlbi40gbu6l0+p5KI9aSCuQ9zJDSyv5CfwBIAbAZZJu+o46pc1A8bOj6MHRKg37D3zNOGJNvtfsMTj", 656426424),
         new Object[]{System.identityHashCode(RotationManager.get()), RotationManager.class.getClassLoader()}
      );
      if (injectedIntoPlayer()) {
         LOGGER.info(
            S.d(
               "zTL0dBffeu1DDQPqX/FNnIbC3YeTrtFp9IXCZ8A/VvOrWk8Sz4NiIJAS6Xn2t5RDn3p2RWAyPF61xDDEkIp4gfkmiMqUGy9vuhUOzgc79n2bCSBexEKLdJWIkrOqdtYBnyDRlew8s2xUm7yciJjoCRc918KV27N2xn2LeGfnkaHlojSF1R0P/w==",
               -1939629389
            )
         );
      } else {
         LOGGER.warn(
            S.d(
               "2FsIy/ysuW5iIjNvwfOWU34Q9YC5jmv2nQKhRWpPFB5VIrrMuvkSSkCl4H4+mcuEeQ955ArcH+nhUhtTSldW8PhIDJkT/iFy3TeE2NMY5fgXB96cQd0yRwwJJAR6bXuC81ndHyawKLO6wp/XvnFE9jxCzvv3QROrysn8D04YTJXvqecVlH+ubXy0CyWxoei3JjWy6156ej7zUl87h8HaO2TzuYeo6to4Kb/eIuhq1D10fjJGnsPXCfpGlHMdEQNu/OY6EFAnqRWBtYpfGnWdy8BqrvaMER+971LBIqhoBmk9kS/+VLYUnYjuLYGdkL3r4gVuZVfJ2ktL467E/limZGGvKMvSDQLHuqDb0aMszD0K55xzFLClgXUMj+WorcDAAFNuWpsdke0B1Lsv5ctpavNjf4BqVuQDMMTfDQFUPhuZucWzjOpyLpENcv0/bQGMGpFuMDK6VVkg0xed6P/KsAdvJfzSFGTisNej4XFSkbDu2IFv8ONr/aZPQCtHNJ2hInYtQpG/70ewNw3svL1OjO5yAehqWyq8Ct0Vv4Xd6aV36aglreTmHCn5pERA6uyL4KmrCLCjqmeyB0D3edo+v42lszoqI856tYaUPYEEzCNW64O0BZqqJQEoYClvpqeyJRT7elTfcCN2HzeXNCOLEbjqzngevApCV5/NuuJ64WgqOpE9tr9t83WkaqqzFp4fypz5Wwe/Ddie3Cyb+OQunt+Z1X/XwtTE/4QltLaAqatmXPOYMwU/hjyGk1WP6hNRqFmYyuYs6aDqHpiZH7pBGQ==",
               -1338299373
            )
         );
         listPendingConfigs();
      }
   }

   public static boolean injectedIntoPlayer() {
      try {
         for (Method var3 : C_57778754.class.getDeclaredMethods()) {
            if (var3.getName().contains(S.d("cOijr+y3/7nr0s61JJeDuC2I", 1477692494))) {
               return true;
            }
         }
      } catch (Throwable var4) {
      }

      return false;
   }

   public static void reportPlayer(Object var0) {
      if (var0 != null) {
         StringBuilder var1 = new StringBuilder();

         for (Class var2 = var0.getClass(); var2 != null && !Object.class.equals(var2); var2 = var2.getSuperclass()) {
            var1.append(var1.length() == 0 ? "" : S.d("3O4X6jA1cLU=", -540373558)).append(var2.getName());
         }

         boolean var10 = C_57778754.class.equals(var0.getClass());
         LOGGER.info(
            S.d("uPhOxXrr778o8+TP41j5mCL+14OQYhazNIqLWdD+PAXiZYkolxBw2eRW", 2015731112),
            new Object[]{var1, var10 ? "" : S.d("PTCYEvNjggX0pJ2fbaUopspnGCK0AtwLnSXtVY646awU5Kr/uf+n/KbC8gTsML3juZZ+VUFhTMYFNCs+Z05YZA==", -90587683)}
         );
         StringBuilder var3 = new StringBuilder();

         try {
            for (Method var7 : C_57778754.class.getDeclaredMethods()) {
               if (var7.getName().contains(S.d("49bgtNCzIOQm/DmnFmPqRYmG", 1553877709))) {
                  var3.append(var3.length() == 0 ? "" : S.d("/E9E1g==", -113461900)).append(var7.getName());
               }
            }
         } catch (Throwable var9) {
            var3.append(S.d("aGS2tlY5gUNS8dp492h1c2AsndrlPQ6f+BiwTVMDcJ3gZw==", 1831999687));
         }

         LOGGER.info(
            S.d("Be/I4rd1455pjVd0zj2YzjV9v3Cs3g14c1ZOph4fL0P6Bug/FHqYGfaxsM6PF5zrNNQwVDaK7hH3BFeqlKQZQq4B/fqRy5fn1lFrQ80tdvc=", 1263703208),
            new Object[]{var3.length() == 0 ? S.d("M50zEhnEEXw=", 446524139) : var3}
         );

         try {
            Method var11 = var0.getClass().getMethod(S.d("mwiaweT0g3sJ9uTshc61GFHf9p8crnU0vyM=", 1752203039));
            LOGGER.info(
               S.d("D+6pkx5QTHidfDAGXlvEdpRCHQPcHNMWFRk4brgMN4QuCsdlZVaD8Q==", -1368423749),
               new Object[]{S.d("IGHnByxlwCGdE6zL1/e6qB9AT4L0QgJEcAM=", 235927568), var11.getDeclaringClass().getName()}
            );
         } catch (Throwable var8) {
            LOGGER.info(
               S.d(
                  "vQhGRQGaqsTAwJkN8VN6G1upnWFpoG1DSx8iPAidxLk+lIBPkuzAH6D91jCrOH3fLeLUjeqxR9DgXvK90XU/WQgxVu+sLXqaT9J3LAiV2eAV1ED+cJ3wvulgrnjiyyBqnwdN2IinTXvFmPZkGNX/EJQL",
                  1677592807
               ),
               new Object[]{S.d("Lap9ke4kn2EX1QFGQ0h9qsvg19iFx/ojgok=", -716771930)}
            );
         }
      }
   }

   private static void listPendingConfigs() {
      try {
         ClassLoader var0 = launchClassLoader();
         Class var1 = Class.forName(S.d("U0JXSj6dj32Wb/+KXDKkXJbG1/C66aDYQvPJu3AMHjW8jRR6uljq7k1l37CgTRAEVPdLObll4wTGQ+piWyvvUfJkpdE=", -372361938), true, var0);
         LOGGER.info(S.d("y9um7ETqiQK86v22R9NrG/KNLr+oETLATfNky9NG6d4=", 7481824), new Object[]{sourceOf(var1)});
         Object var2 = var1.getMethod(S.d("mzpGKxBiZlZi4GkNqfHA4+cg87c=", -313453518)).invoke(null);
         StringBuilder var3 = new StringBuilder();

         for (Object var5 : (Iterable)var2) {
            var3.append(var3.length() == 0 ? "" : S.d("b+X+SA==", 2007134044))
               .append(var5.getClass().getMethod(S.d("cCk1CVxgJB4xRWvLgMg=", -20818562)).invoke(var5));
         }

         LOGGER.info(
            S.d("4fRw6fpmvtwvYwu4VtDWaKSshXWzWyoTtOIoPtYfUvGHkoUyhupz79gtyyWuDVbtSONUT+MHfD4wYTi7cjEk8mRVfgZT4s62", -654757195),
            new Object[]{var3.length() == 0 ? S.d("YixsB+znahA=", 1281558853) : var3}
         );
      } catch (Throwable var6) {
         LOGGER.warn(
            S.d("+KLgba22K0b+ILJUOOo8JSNUE3rQWq19ToNPkAS8Mp1DF8sM1De/bJ0gsZo1YuXIuAdmlK2FpIreOmdle0jS8taoM6sess0N5wM9CeWM5G11uzVM4D0=", -1127598765), var6
         );
      }
   }

   private static String sourceOf(Class<?> var0) {
      try {
         return var0.getProtectionDomain().getCodeSource().getLocation()
            + S.d("kTGG18BHIpMXG4larl9jfWJO", 346494128)
            + var0.getClassLoader()
            + S.d("It4=", -2018749211);
      } catch (Throwable var2) {
         return S.d("d07c2h3Ei4kAbxkljUdTEQgJTo3VFSWup6r+/881iDC1ARUmBE4=", -1829718865);
      }
   }

   private static ClassLoader launchClassLoader() {
      try {
         Object var0 = Class.forName(S.d("gSzsHPDMUdFG5UO0H4B2p4EaA1pFs60iMoUbSR0WTyxUt2dlor361EyGV/TGj3uVXRiPZ1z2PELDWb+/uQ3HZeaEkmA=", -1139459365))
            .getField(S.d("iAdyqizbFiHEjWIPqCBhi4J9ep7r3g==", 1442937508))
            .get(null);
         if (var0 instanceof ClassLoader) {
            return (ClassLoader)var0;
         }
      } catch (Throwable var1) {
      }

      return MixinProbe.class.getClassLoader();
   }
}
