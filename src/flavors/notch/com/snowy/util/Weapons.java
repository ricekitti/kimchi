package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class Weapons {
   public static final String CAT = S.d("REl8jYwhASKfuGkdShA=", 1053661596);
   private static final long LIST_REFRESH_MS = 1000L;
   private static Property fist;
   private static Property swords;
   private static Property axes;
   private static Property sticks;
   private static Property knockback;
   private static Property pickaxes;
   private static Property shovels;
   private static Property rods;
   private static Property others;
   private static volatile Set<String> otherNames = new HashSet<>();
   private static volatile long otherReadAt;

   private Weapons() {
   }

   public static void init(Configuration var0) {
      fist = var0.get(
         S.d("okvAag6mgMFnIjuHI6M=", -776664743),
         S.d("pNJNCLmL6HY=", -259827411),
         true,
         S.d("NVj8dbhCDC4x6WbJXKWs04Y3ETRRUw5bHBRH4pXqPAFsQM4NUE1pNsxjeReUk1Bck+uJpZ/TI9FW9zQBHMzkLDia", -1490535972)
      );
      swords = var0.get(
         S.d("UKE3/teGHjyl5Qywf3E=", -1030885307),
         S.d("MFjj6/Ypqey0wAOc", 1391149851),
         true,
         S.d("JvGxjxkmhY/dW1AZSuAvtk4O8Bzu7AioJNGkHq45eUK0KXgTtDRpwk4EQEswi0cP", 1108549648)
      );
      axes = var0.get(
         S.d("7d2sXfUVkCEB4na8Gxs=", -1164985430),
         S.d("sltFPBiQivI=", 768925338),
         true,
         S.d("YRgKFk/77Y7tzhyZkudtaRh1sNWz+C0qnkSkhE7VE2zecLeoBQpd+SSlXSM=", -772793663)
      );
      sticks = var0.get(
         S.d("5rUfi7ClcWfnuiwxlcQ=", 1873861079),
         S.d("dY41VF6Vuqxc2zfz", -407176586),
         true,
         S.d(
            "qwkZJiO+THY8ONyn1y0fkGZp5YKrSMZ7FBGHhiK5edHQloQqFPx6Yxp5fsq89OWUM4wfGLs4DeZyFxP8doV0qFN7M/93JAve6B3BipGD9wnPjq6aiFyPDK8/Egbufguvr5MBF8CCDv4=",
            -1111652012
         )
      );
      knockback = var0.get(
         S.d("okEe1RnAprAB3aLRUbA=", -1694285022),
         S.d("boS3Xe5nUSP66t/p3KMp2NsVnPvpCkggVw43O5Il", 177455937),
         true,
         S.d("xUHmhpkk8GpIKAmTjcPDcej/lULxqFz92ulQml/xKdkIDUOIJCjPKRL8hFsMmZOzxV2908cwREOYKsqmBiCld8fjb4g0rfu4wXJks9tdEMfkWQK93xEuFSWGE1OfGx3k5pE=", -565167820)
      );
      pickaxes = var0.get(
         S.d("kCzaB7QdJ01Z2dieG6M=", 1775950518),
         S.d("2KHD/2FzNtHePRRCzdZRDQ==", -1688654139),
         false,
         S.d("TKjgl+3ga4lTr8KzciJSULiPH05awdi1TaO9tHZu8gQHaAsbYaKvuGH1yIKb5H+S1zxJ2A==", -564391782)
      );
      shovels = var0.get(
         S.d("F9blc51VsvjxgurYLvU=", -1326629728),
         S.d("MEFMnVH25h8qEbjlp1I=", -172968543),
         false,
         S.d("oAh6jEEjmAXm+KMoArsUrjFqCEDJLhpaECCmbbLF9KtDQV8+DDhfCwJZsySbiP4CPt4=", -476810587)
      );
      rods = var0.get(
         S.d("t0oAtG1f2KOG1uL9H70=", -1842474195),
         S.d("wtdCwHUlpT4pmjg7VTiwtrTK2ETY+bzM", -263424601),
         false,
         S.d("hDrE0tPNn+SmDU4CHJKY5fCSeZYKvT2O37Ku5i4ZZb4HOikgO6VyPo46dVYPPEjawfyBmuj7BER5M4iU", -1345529307)
      );
      others = var0.get(
         S.d("imkC8cwhfNDOfUChlJQ=", 1932267832),
         S.d("PIw4wNKxRVg66cQNw5E/tyimeHpZhQ==", -900349449),
         new String[0],
         S.d(
            "jibaWlIX1gFh8JTWzvLB0IAeke2bLNY3WzGIMF87VWEGbcF9EzrsMrv76S+un5czL0Fvd/FMFJ5nlyX0ZV73+Lm8DR3dAfGa+IKpq2CUfV61iWvPCD66YsPdhhtayibpDLIaI6WvdGe6v0LWuDMU5wg0WYnOW4viUT37e3zWPE0=",
            145223174
         )
      );
   }

   public static Property fistProp() {
      return fist;
   }

   public static Property swordsProp() {
      return swords;
   }

   public static Property axesProp() {
      return axes;
   }

   public static Property sticksProp() {
      return sticks;
   }

   public static Property knockbackProp() {
      return knockback;
   }

   public static Property pickaxesProp() {
      return pickaxes;
   }

   public static Property shovelsProp() {
      return shovels;
   }

   public static Property rodsProp() {
      return rods;
   }

   public static Property othersProp() {
      return others;
   }

   public static void listChanged() {
      otherReadAt = 0L;
   }

   public static boolean isWeapon(zx var0) {
      if (var0 == null) {
         return fist != null && fist.getBoolean();
      }

      zw var1 = var0.b();
      if (var1 == null) {
         return false;
      }

      if (swords == null) {
         return var1 instanceof aay || var1 instanceof yl || var1 == zy.y;
      }

      if (var1 instanceof aay && swords.getBoolean()) {
         return true;
      }

      if (var1 instanceof yl && axes.getBoolean()) {
         return true;
      }

      if (var1 == zy.y && sticks.getBoolean()) {
         return true;
      }

      if (var1 instanceof aag && pickaxes.getBoolean()) {
         return true;
      }

      if (var1 instanceof aaq && shovels.getBoolean()) {
         return true;
      }

      if (var1 instanceof zq && rods.getBoolean()) {
         return true;
      }

      if (knockback.getBoolean() && ack.a(aci.o.B, var0) > 0) {
         return true;
      }

      Set var2 = otherNames();
      if (var2.isEmpty()) {
         return false;
      }

      Object var3 = zw.e.c(var1);
      return var3 != null && var2.contains(bare(var3.toString()));
   }

   private static Set<String> otherNames() {
      long var0 = System.nanoTime() / 1000000L;
      if (otherReadAt != 0L && var0 - otherReadAt < 1000L) {
         return otherNames;
      }

      HashSet var2 = new HashSet();

      for (String var6 : others.getStringList()) {
         if (var6 != null && !var6.trim().isEmpty()) {
            var2.add(bare(var6));
         }
      }

      otherNames = var2;
      otherReadAt = var0;
      return var2;
   }

   private static String bare(String var0) {
      String var1 = var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      return var1.startsWith(S.d("LLe11sN3ADboLmGe4LpuPqGNG/o=", 1957756763)) ? var1.substring(S.d("iS9U0TTEwMqk5L7CK0uC344cwq4=", 1891430829).length()) : var1;
   }
}
