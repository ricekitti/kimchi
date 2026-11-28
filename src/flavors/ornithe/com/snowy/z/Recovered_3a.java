package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_53672520;
import net.minecraft.unmapped.C_64104387;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_75759956;
import net.minecraft.unmapped.C_76154632;
import net.minecraft.unmapped.C_77418302;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82850287;
import net.minecraft.unmapped.C_85460302;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_85721786;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_92086655;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_97645581;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_3a {
   public static final String CAT = S.d("iHn3YFXx0W3RlD8j3UIyFmo0KUU=", 1488548892);
   private static Recovered_3a instance;
   public static final String[] KINDS = new String[]{
      S.d("LM1eEOaRn0w=", -1402888871),
      S.d("ONupXllERVNFrw==", -1695477074),
      S.d("tfRo529hnVwGy5ot", -1444850692),
      S.d("ozAb5PNhoWnEpL99Was=", 1537574208),
      S.d("Lr93r30A", 1147801343),
      S.d("NMBILpLhe31CPd0o", -1556537108),
      S.d("FmKNQKla/KbUMSk1", 403767612),
      S.d("qpVHYrmI", 1385440879),
      S.d("cQs1MaxtQRwJR+UG", -998075911),
      S.d("cadBHay9814=", -616587886),
      S.d("NIW6pOMPe6zAO5MFBYdRrGAGzWwrRw==", 218443642),
      S.d("3cfZANxo34KsPpLVDbjxvg==", -1509403852),
      S.d("pABmGRpHzPk8UNC+Ss2/jw1xtk75bUbS", 2092418335),
      S.d("MTYfcoPD6V/K5CIlPlxVS4rf0+Mey0R9", -42915892),
      S.d("brTPFBotjVSlcKsLcgWHwrCleuy4Uw==", -49743853),
      S.d("XEqLQa3NCrteJ2JVYJ/DFpeG1N2QrQ==", -684550522),
      S.d("+yD+00TV66TB+HW8u2u9Df5u4FayA/h1", -1382406644),
      S.d("tDvzwTJcStyAFRsAK+rYiQ==", -147066845),
      S.d("aXa9xiBX", -565619780),
      S.d("q9S029mPOlP7f5atQ5I=", 231582282),
      S.d("etS3AgFr4UTx8pCgfC92rYaGKFzgOtoXsxOf3g==", -420457254),
      S.d("rpuCSIA+9RL6z+0NV1mkBFqeUw2sORgi", -729240850),
      S.d("pa0l5DIrPz0oYSjhoTAJAoJ0NqOarA==", 806915561),
      S.d("+C1LqFlL6ODwDVt6uoG0abjVD+Q+91WUh498anAg", -508399384),
      S.d("GORs3Dx2L4k=", 979587119),
      S.d("1wseRLS30YYYa/f9Iv5YNOwLJ9p7iih6EFaz/Qyg", -592726520),
      S.d("UvX/TADMd+Wlyg==", -815068557)
   };
   public static final int BACKUPS = 2;
   private final Property enabled;
   private final Property openDelay;
   private final Property minDelay;
   private final Property maxDelay;
   private final Property closeWhenDone;
   private final Property allowManual;
   private final Property equipArmor;
   private final Property dropWorseArmor;
   private final Property sortHotbar;
   private final Property fallback;
   private final Property[] slots = new Property[9];
   private final Property[][] slotBackups = new Property[9][2];
   private final Property dropWorse;
   private final Property mergeStacks;
   private final Random random = new Random();
   private C_87711245 seen;
   private String lastClick = "";
   private int repeats;
   private long nextAt;
   private boolean done;
   private final C_98888256[] manual = new C_98888256[36];
   private Object manualWorld;
   private C_88708284[] beforeClick;

   public Recovered_3a(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("9W4oFVMDE8Cw+Pk0HXOjTKs2NU0=", -902298177),
         S.d("83htiFKupvfzlknBmag=", 1882661068),
         false,
         S.d("MDRPvJRjdP3pZ3/o7EmJfFdJPQN7syBv7GmeFFEyxU7xNvb09/BQQ4O0FhXCF3xxNR9FYMyBDDJVdkVrCwUYf5hF/2AofwsukXv3ccs5lwEKBvQXxTT2RbNE53E=", 756989412)
      );
      this.openDelay = var1.get(
         S.d("H+t9A0wzOGTs9O7jNqCiaIZrd3s=", -1612655557),
         S.d("XvEw49XvGsfYSSaH8sMhddv+xKA=", -169017300),
         150,
         S.d("xQoGW7f4vj/F5lSOSTDeSVoeaMly5HkgEqR1IBFbYwAXDdVwQ7rmgtfRGUPQTyyyKCUCaEOrU4q2FHKlpI1JWV8D1EnF4tH3srahi8A9", 1685188444),
         0,
         1000
      );
      this.minDelay = var1.get(
         S.d("QHVP2aOF3UnMaTb7X4E+lZL7kuo=", -1255212238),
         S.d("cAf/Lq/Ajv1s5BtLMw5Kzeab", 1257609779),
         80,
         S.d("XQiOt02nillJSY6SquzynCCnSUHihx4d8ZEjCpxoLlewRbyQMBqoJGn08COpnsjNCdF8UDXs6umTaw==", -231178413),
         0,
         500
      );
      this.maxDelay = var1.get(
         S.d("9ZGgdITtlI9kFqLkAxz1tRlkTww=", -1143710297),
         S.d("hJt5xk42gQhs/hiE8l51AGFx", -192419442),
         120,
         S.d("gH5fyWWjTwiusYMPg5q1xuIeRn0FBlCMg4xtLqA1UbzY+g5Nup4VJmPPmeyu9ETYHRcZN+sqDZp9UA==", 602787397),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("EGDy67ZgzUAniN5ADp2Epc+hf64=", 1108404063),
         S.d("C1zd4DXfO3dO7u46edB8z441UStXf7R1aaODum45", -815313008),
         false,
         S.d("dlmu3IZ+1eydrGVS8+ojjCfa8fQOgNlrloIQ26X796wZuMVb/WjvTAZAlyoYXd1tjiqgkN+YI/lrMlXWgug=", -403062014)
      );
      this.allowManual = var1.get(
         S.d("TRD8Su18Gg4yj0lslZTzzcCYEoE=", 1108820352),
         S.d("Cgf8aZA+lTCRHDsKB2jG1MnUObF1NY+B", 696642695),
         false,
         S.d("XZ+B+4+zIDTPDmgHr8vgRb9GEKHlyy8ywQBLU4Zr7KXk2myZLhCqC5Ja8vds5+GPF9t2GOTqLTNJSRQcmcENusaV9Rw=", 2006820381)
      );
      this.equipArmor = var1.get(
         S.d("md1I/K76t5P6jPBmZqz5lpsnlz4=", 315562890),
         S.d("DHhyF9fEar7OWdCEI4VFf1oBMkBQEA==", -1917582507),
         true,
         S.d("Ee5m1uETgI5YIAMzbCP6v/Tr+dnDBT252l4CVXCkzXhuC904sQYzAFjYl2YE6c9t", -820937053)
      );
      this.dropWorseArmor = var1.get(
         S.d("17kBxqUwdEqUq37V9wbWSLNT6Rw=", 1944028543),
         S.d("W3TT6hLWOsPYMUUbZja2gHwdwRRE7fMrSrF3Js8rwpQ=", -1179563840),
         false,
         S.d("ZuR8EGRz4O0EckI/t2wX4fTmoQ/luTazGfoPGhTQp8kaRfpiPoDX463uo6KStqVn+Rd0JEX2DNKenmcgXqM+eLAPFu4oet4HkMkek+mcbZwX7oSLp9oQjw==", -1168752334)
      );
      this.sortHotbar = var1.get(
         S.d("CPh88WwpT9RdsNcuUwVPVwgZeNA=", -1026336255),
         S.d("D/Eb/skLB+Xt6xTf00LVf1EzKitchA==", -562727089),
         true,
         S.d("Qtbeu8naCurCDBVHOMBy2gJpr45TZAotiwGAD14mCXim9F77kubwdLTkrEew5iAmbxuGAC1qSWbE8hljJgDmSQL9HAmMjKPAj+Rse8VNWJ4OLEHXRuY+/A==", 222236889)
      );
      this.fallback = var1.get(
         S.d("6maie6LMs6JyzU3BqsPdBN2lta4=", -1423442833),
         S.d("xlCMZLc0+lmNCyBYC2zC0w==", -2068557447),
         true,
         S.d("No1Nw1F1lt/l6Nco/jfbIE5h9vOyGUpgKwvvGwquRwpUdcrWGvc5HvqVrZikOeQlGPbslMemqwfLnZ21uIYY3eGof56IYYB+Yr5WnT7BUsxC8w+j7G9glgPhsuhiIiQ0", -1601376998)
      );

      for (int var2 = 0; var2 < 9; var2++) {
         this.slots[var2] = var1.get(
            S.d("FBtCsLpNNCJuD0LJTzQ5yhir0Ls=", 1726665940),
            S.d("wW/kkNBFftI5Aw==", -144852371) + (var2 + 1),
            S.d("BxvuqDmxyOo=", -1934907970),
            S.d("SwxyuHtnNEMbLZ0vHyeSe7MD7TUI5syY7Y4DdHKqwPWTOw==", -1650202849) + (var2 + 1) + S.d("KiAfF+1VoFVlmAfwSho=", 844409327),
            KINDS
         );

         for (int var3 = 0; var3 < 2; var3++) {
            this.slotBackups[var2][var3] = var1.get(
               S.d("ZlwYeTL7dXGX/SXSRu3DMsq3pzU=", 1197576956),
               S.d("hNmHX2QT3HR8SQ==", -1590559242)
                  + (var2 + 1)
                  + S.d("Z4QgWrwe4UWEJueVPA8=", 1312932694)
                  + (var3 == 0 ? "" : S.d("SfY=", 665327197) + (var3 + 1)),
               S.d("MWXabmowkc8=", 1949712637),
               S.d("wqd0KPJsNqUOw7OJuNdl6q5zArwGpu+bA2j/jk5i5EOvyFgFWqAfAg==", -997010035)
                  + (var2 + 1)
                  + S.d("+T1Fudf6lvB1Mk5/mp9LwP6jdQjA9OTCCFq7tXpnnr0Km1q5i0gv7HVhe5mKZAccKkNIxYHLjYw8p0iNo+NdZoOv36H4GA==", 197097652),
               KINDS
            );
         }
      }

      this.mergeStacks = var1.get(
         S.d("/Sf9ZpaJ9TzSL7JroLhGLPxr6qQ=", 265053494),
         S.d("5m3RJ3lblw0igo9SSc7Thjn43/0BjTmj", 2020088136),
         true,
         S.d("qPSLD9/v0/ueYLCbkSubFiQhvFjQfU1Bnxn+iWiafiXnXQXBBWf93ClDizM=", -1685687482)
      );
      this.dropWorse = var1.get(
         S.d("N/uGIIgaEgJeuvbb/dAIYqOzFaI=", 843170477),
         S.d("IF14qaKWus7xcwsCxGWHuYrNhdLbuVNCrPHlyey1lWY=", -1800288849),
         false,
         S.d("y16GnvUzIT7q2ZyWEBmGVIoYyXwdu9rruKblwRA+WTBwR9PCRjMbRoWqOwtMsEaR8DO9bHR1/sBPKRuKq2617lZn4jiHhgDJ2IQo2gHPbyhklG0PkFFVJNpm", 1188826063)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property openDelayProp() {
      return this.openDelay;
   }

   public Property minDelayProp() {
      return this.minDelay;
   }

   public Property maxDelayProp() {
      return this.maxDelay;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property allowManualProp() {
      return this.allowManual;
   }

   public Property equipArmorProp() {
      return this.equipArmor;
   }

   public Property dropWorseArmorProp() {
      return this.dropWorseArmor;
   }

   public Property sortHotbarProp() {
      return this.sortHotbar;
   }

   public Property fallbackProp() {
      return this.fallback;
   }

   public Property slotProp(int var1) {
      return this.slots[var1];
   }

   public Property slotBackupProp(int var1, int var2) {
      return this.slotBackups[var1][var2];
   }

   public Property dropWorseProp() {
      return this.dropWorse;
   }

   public Property mergeStacksProp() {
      return this.mergeStacks;
   }

   public static void onFrame(C_87711245 var0) {
      Recovered_3a var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      if (var1 != null && var2.f_28396371 != null && var2.f_70816363 == var0) {
         if (var1.enabled.getBoolean() && var0 instanceof C_85589673 && !var2.f_17639899.m_87073809()) {
            long var3 = System.currentTimeMillis();
            if (var0 != var1.seen) {
               var1.seen = var0;
               var1.done = false;
               var1.lastClick = "";
               var1.repeats = 0;
               var1.nextAt = var3 + Math.max(0, var1.openDelay.getInt(150));
            } else if (!var1.done && var3 >= var1.nextAt && var2.f_28396371.f_29439708.m_54140007() == null) {
               int[] var5 = var1.next(var2.f_28396371);
               String var6 = var5 == null ? "" : var5[0] + S.d("HDA=", 596360594) + var5[1] + S.d("Ar0=", 254542074) + var5[2];
               var1.repeats = var6.equals(var1.lastClick) ? var1.repeats + 1 : 0;
               var1.lastClick = var6;
               if (var1.repeats >= 3) {
                  var5 = null;
               }

               if (var5 == null) {
                  var1.done = true;
                  if (var1.closeWhenDone.getBoolean()) {
                     var2.f_28396371.m_13107648();
                  }
               } else {
                  var2.f_17639899.m_01117962(var2.f_28396371.f_67740326.f_66294390, var5[0], var5[1], var5[2], var2.f_28396371);
                  var1.nextAt = var3 + var1.delay();
               }
            }
         } else {
            var1.seen = null;
         }
      }
   }

   public static void beforeManualClick() {
      Recovered_3a var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var1.f_28396371 != null && var0.enabled.getBoolean() && var0.allowManual.getBoolean() && var1.f_70816363 instanceof C_85589673) {
         C_88708284[] var2 = var1.f_28396371.f_29439708.f_35249023;
         var0.beforeClick = new C_88708284[36];

         for (int var3 = 0; var3 < 36; var3++) {
            var0.beforeClick[var3] = var2[var3] == null ? null : var2[var3].m_73216943();
         }
      }
   }

   public static void afterManualClick() {
      Recovered_3a var0 = instance;
      Minecraft var1 = Minecraft.m_20213497();
      if (var0 != null && var0.beforeClick != null && var1.f_28396371 != null) {
         C_88708284[] var2 = var1.f_28396371.f_29439708.f_35249023;
         var0.forgetOtherWorld(var1);

         for (int var3 = 0; var3 < 36; var3++) {
            C_88708284 var4 = var0.beforeClick[var3];
            C_88708284 var5 = var2[var3];
            if (var5 != null && (var4 == null || !sameItem(var4, var5) || var4.f_60602012 != var5.f_60602012)) {
               var0.manual[var3] = var5.m_23235460();
            }
         }

         var0.beforeClick = null;
         var0.nextAt = Math.max(var0.nextAt, System.currentTimeMillis() + var0.delay());
      }
   }

   private void forgetOtherWorld(Minecraft var1) {
      if (this.manualWorld != var1.f_26407825) {
         this.manualWorld = var1.f_26407825;
         Arrays.fill(this.manual, null);
      }
   }

   private void manualLocks(C_88708284[] var1, boolean[] var2, boolean[] var3) {
      this.forgetOtherWorld(Minecraft.m_20213497());
      boolean var4 = this.allowManual.getBoolean();

      for (int var5 = 0; var5 < 36; var5++) {
         if (this.manual[var5] != null) {
            if (var4 && var1[var5] != null && var1[var5].m_23235460() == this.manual[var5]) {
               var2[var5] = true;
               if (var5 < 9) {
                  var3[var5] = true;
               }
            } else {
               this.manual[var5] = null;
            }
         }
      }
   }

   private long delay() {
      int var1 = Math.min(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      int var2 = Math.max(this.minDelay.getInt(80), this.maxDelay.getInt(120));
      return var1 + (var2 > var1 ? this.random.nextInt(var2 - var1 + 1) : 0);
   }

   private static int window(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private int[] next(C_40996800 var1) {
      C_88708284[] var2 = var1.f_29439708.f_35249023;
      boolean[] var3 = new boolean[36];
      boolean[] var4 = new boolean[9];
      this.manualLocks(var2, var3, var4);
      if (this.equipArmor.getBoolean()) {
         int[] var5 = this.armorStep(var1, var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      if (this.sortHotbar.getBoolean()) {
         int[] var6 = this.hotbarStep(var2, var3, var4);
         if (var6 != null) {
            return var6;
         }
      }

      if (this.mergeStacks.getBoolean()) {
         int[] var7 = this.mergeStep(var2, var3, var4);
         if (var7 != null) {
            return var7;
         }
      }

      return this.dropWorse.getBoolean() ? this.dropStep(var2, var3, var4) : null;
   }

   private int[] armorStep(C_40996800 var1, C_88708284[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = 5 + var4;
         C_88708284 var6 = var1.f_29439708.f_52412003[3 - var4];
         float var7 = armorScore(var6, var4);
         int var8 = -1;
         float var9 = var7;

         for (int var10 = 0; var10 < 36; var10++) {
            float var11 = var3[var10] ? 0.0F : armorScore(var2[var10], var4);
            if (var11 > var9 + 1.0E-4F) {
               var9 = var11;
               var8 = var10;
            }
         }

         if (var8 >= 0) {
            if (var6 == null) {
               return new int[]{window(var8), 0, 1};
            }

            if (this.dropWorseArmor.getBoolean()) {
               return new int[]{var5, 1, 4};
            }

            if (hasEmptySlot(var2, var3)) {
               return new int[]{var5, 0, 1};
            }
         }
      }

      return null;
   }

   private static boolean hasEmptySlot(C_88708284[] var0, boolean[] var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (var0[var2] == null && !var1[var2]) {
            return true;
         }
      }

      return false;
   }

   private int[] hotbarStep(C_88708284[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[9];

      for (int var5 = 0; var5 < 9; var5++) {
         var4[var5] = var3[var5] ? S.d("f4ci4mKgt74=", 1039444362) : this.slots[var5].getString();
      }

      for (int var17 = 0; var17 < 9; var17++) {
         String var6 = var4[var17];
         if (!S.d("LhBggPEAekY=", -836037885).equals(var6)) {
            float var7 = this.slotValue(var1[var17], var17);
            int var8 = -1;
            float var9 = var7;

            for (int var10 = 0; var10 < 36; var10++) {
               if (var10 != var17
                  && !var2[var10]
                  && var1[var10] != null
                  && (var10 >= 9 || !var3[var10])
                  && (var10 >= 9 || S.d("WFRhaxbuIHM=", -1357217755).equals(var4[var10]) || !(this.value(var1[var10], var4[var10]) > 0.0F))) {
                  float var11 = this.slotValue(var1[var10], var17);
                  if (var11 > var9 + 1.0E-4F) {
                     var9 = var11;
                     var8 = var10;
                  }
               }
            }

            if (var8 >= 0) {
               return new int[]{window(var8), var17, 2};
            }

            C_88708284 var18 = var1[var17];
            if (var18 != null && var7 > 0.0F && var18.m_72175305() && var18.f_60602012 < var18.m_02549920()) {
               int var19 = var18.m_02549920() - var18.f_60602012;
               int var12 = -1;
               boolean var13 = false;

               for (int var14 = 0; var14 < 36; var14++) {
                  if (var14 != var17
                     && !var2[var14]
                     && var1[var14] != null
                     && (var14 >= 9 || !var3[var14] && (S.d("cuKpKEznmtw=", -377827428).equals(var4[var14]) || !(this.value(var1[var14], var4[var14]) > 0.0F)))
                     && sameItem(var18, var1[var14])) {
                     boolean var15 = var1[var14].f_60602012 <= var19;
                     boolean var16 = var12 < 0
                        || var15 && !var13
                        || var15 == var13 && var14 >= 9 && var12 < 9
                        || var15 == var13 && var14 >= 9 == var12 >= 9 && var1[var14].f_60602012 > var1[var12].f_60602012;
                     if (var16) {
                        var12 = var14;
                        var13 = var15;
                     }
                  }
               }

               if (var12 >= 0) {
                  return new int[]{window(var12), 0, 1};
               }
            }
         }
      }

      return null;
   }

   private int[] mergeStep(C_88708284[] var1, boolean[] var2, boolean[] var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         C_88708284 var5 = var1[var4];
         if (var5 != null && !var3[var4] && var5.m_72175305() && var5.f_60602012 < var5.m_02549920()) {
            for (int var6 = var4 + 1; var6 < 9; var6++) {
               C_88708284 var7 = var1[var6];
               if (var7 != null && !var3[var6] && var7.f_60602012 < var7.m_02549920() && sameItem(var5, var7)) {
                  return new int[]{window(var6), 0, 1};
               }
            }
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         C_88708284 var9 = var1[var8];
         if (var9 != null && !var3[var8] && var9.m_72175305() && var9.f_60602012 < var9.m_02549920()) {
            for (int var10 = 9; var10 < 36; var10++) {
               if (var1[var10] != null && !var2[var10] && sameItem(var9, var1[var10]) && var1[var10].f_60602012 <= var9.m_02549920() - var9.f_60602012) {
                  return new int[]{var10, 0, 1};
               }
            }
         }
      }

      return null;
   }

   private static boolean sameItem(C_88708284 var0, C_88708284 var1) {
      return var0.m_23235460() == var1.m_23235460() && (!var0.m_80047640() || var0.m_21098843() == var1.m_21098843()) && C_88708284.m_25487894(var0, var1);
   }

   private int[] dropStep(C_88708284[] var1, boolean[] var2, boolean[] var3) {
      String[] var4 = new String[]{
         S.d("fu0b1RTlCcEmFA==", -4974897),
         S.d("43a14xLfCabbBlv4y7w=", -1053117066),
         S.d("P95Z9wqW", 238810821),
         S.d("bm5oq+UaE5fa5a7j", 719428384),
         S.d("fgc9YI2v", -166797124)
      };

      for (String var8 : var4) {
         int var9 = -1;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < 36; var11++) {
            float var12 = this.value(var1[var11], var8);
            if (var12 > var10) {
               var10 = var12;
               var9 = var11;
            }
         }

         if (var9 >= 0) {
            for (int var13 = 0; var13 < 36; var13++) {
               if (var13 != var9 && !var2[var13] && (var13 >= 9 || !var3[var13])) {
                  float var14 = this.value(var1[var13], var8);
                  if (var14 > 0.0F && var14 < var10) {
                     return new int[]{window(var13), 1, 4};
                  }
               }
            }
         }
      }

      return null;
   }

   private float slotValue(C_88708284 var1, int var2) {
      String var3 = this.slots[var2].getString();
      if (S.d("w06yGMzZjHI=", 94993857).equals(var3)) {
         return 0.0F;
      }

      float var4 = this.value(var1, var3);
      if (var4 > 0.0F) {
         return var4;
      }

      float var5 = 1.0E-4F;

      for (Property var9 : this.slotBackups[var2]) {
         String var10 = var9.getString();
         if (!S.d("+bO8FzPDmxY=", 1151381860).equals(var10)) {
            float var11 = score(var1, var10);
            if (var11 > 0.0F) {
               return var11 * var5;
            }
         }

         var5 *= 0.01F;
      }

      return 0.0F;
   }

   private float value(C_88708284 var1, String var2) {
      float var3 = score(var1, var2);
      if (!(var3 > 0.0F) && this.fallback.getBoolean() && var1 != null) {
         if (S.d("0CnP0Y3s7Y6xyw==", 745977123).equals(var2)) {
            return score(var1, S.d("WblMAmzbG7oRBlAn", -2037974023)) * 0.01F;
         } else if (S.d("KdwXmit03w2y4cHY/iflb9kToeqiew==", -525300569).equals(var2)) {
            return score(var1, S.d("eLbLB6GXRvjuAnNVcawfNHFbf6nPLiUI", 1076372849)) * 0.01F;
         } else {
            return S.d("u/SrjXZvAnw9nqSwUwsdHBHVMiAnUIt9", -1938969320).equals(var2)
               ? score(var1, S.d("MpzWuAiNde3bSYdNsegNsPLtyT4mUQ==", 415851023)) * 0.01F
               : 0.0F;
         }
      } else {
         return var3;
      }
   }

   private static float score(C_88708284 var0, String var1) {
      if (var0 != null && var0.m_23235460() != null) {
         C_98888256 var2 = var0.m_23235460();
         int var3 = var0.f_60602012;
         if (S.d("i0dnx74/Ni/udw==", -2121684614).equals(var1)) {
            return var2 instanceof C_64104387 ? damage(var0) : 0.0F;
         }

         if (S.d("VzbUESixn4dF0HDc", 1296007274).equals(var1)) {
            return !(var2 instanceof C_64104387) && !(var2 instanceof C_53672520) ? 0.0F : damage(var0);
         }

         if (S.d("HS9U3OWjHwOycGcaWrI=", 1679290696).equals(var1)) {
            return var2 instanceof C_50456764 ? tool(var0, C_53524147.f_55862445) : 0.0F;
         }

         if (S.d("SH3XsuQe", -1924384741).equals(var1)) {
            return var2 instanceof C_85721786 ? tool(var0, C_53524147.f_20454299) : 0.0F;
         }

         if (S.d("nYG09DjNrveU3uzc", 1601926333).equals(var1)) {
            return var2 instanceof C_75759956 ? tool(var0, C_53524147.f_61331968) : 0.0F;
         }

         if (S.d("RnW9VOL7nBqXjVf9", -20803659).equals(var1)) {
            return var2 == C_97448347.f_27794265 ? 1.0F + level(C_24720596.f_44471445, var0) + durability(var0) : 0.0F;
         }

         if (S.d("EhEduqct", -1570767846).equals(var1)) {
            return var2 instanceof C_76154632
               ? 1.0F
                  + level(C_24720596.f_08820866, var0)
                  + 0.5F * level(C_24720596.f_37018649, var0)
                  + 0.5F * level(C_24720596.f_06138247, var0)
                  + durability(var0)
               : 0.0F;
         }

         if (S.d("7m/oxHk++EUIYjzk", 555494590).equals(var1)) {
            return placeable(var0) ? var3 : 0.0F;
         }

         if (S.d("jdgGtvfMOa0=", -274489078).equals(var1)) {
            return block(var0) == C_53524147.f_06064716 ? var3 : 0.0F;
         }

         if (S.d("N2V7efC/u3XEmtqaSy2baiBNSc/FFA==", 1851969968).equals(var1)) {
            return var2 == C_97448347.f_77023302 ? var3 : 0.0F;
         }

         if (S.d("WQHsqM0cuZp/eqBCx2WYDg==", 661885332).equals(var1)) {
            return var2 == C_97448347.f_46810376 ? var3 : 0.0F;
         }

         if (S.d("0ERV7Ka5OuqzjWB0ZHS3rrkPTBp2uKVe", 1447903575).equals(var1)) {
            return var2 == C_97448347.f_75193511 ? var3 + (var0.m_21098843() == 1 ? 100.0F : 0.0F) : 0.0F;
         }

         if (S.d("IggJ02tEI4TwY3jGmjw+e40xRDbjMkY0", -2051975626).equals(var1)) {
            return var2 == C_97448347.f_13410684 ? 1.0F : 0.0F;
         }

         if (S.d("oRfxZdRZZ3HDjZmS3fqWXIMg9Lo/Bw==", -28965882).equals(var1)) {
            return var2 == C_97448347.f_22154089 ? 1.0F : 0.0F;
         }

         if (S.d("W6dnT4+vqqXEMeUv1Nuu6ompclDNfw==", -1231695583).equals(var1)) {
            return var2 == C_97448347.f_52156681 ? 1.0F + durability(var0) : 0.0F;
         }

         if (!S.d("m2g1h1gIXYjh/e05k+2cg6BF7ku1XvXc", -15568268).equals(var1)) {
            if (S.d("KGmMZkvaSpCo88cKij0ahA==", 826286770).equals(var1)) {
               return var2 == C_97448347.f_62555155 ? 1.0F + 10.0F * level(C_24720596.f_91803515, var0) : 0.0F;
            } else if (S.d("KZgIsAYT", -1915829436).equals(var1)) {
               return block(var0) == C_53524147.f_21795054 ? var3 : 0.0F;
            } else if (S.d("dzcZj6wJwB6HB/BMnZg=", 593108884).equals(var1)) {
               return block(var0) == C_53524147.f_29789050 ? var3 : 0.0F;
            } else if (S.d("nMcxHSoPwcAKOAoNfsgHDF836R7Dz6at0P+lRQ==", -1581059195).equals(var1)) {
               return potion(var0, C_26934808.f_54808059.f_00979005, C_26934808.f_20427533.f_00979005);
            } else if (S.d("j0qWoWL06V9tuU1suaeCTdQULRNO/XjZ", 698752819).equals(var1)) {
               return potion(var0, C_26934808.f_83121517.f_00979005, -1);
            } else if (S.d("RBZNFX/z4BEY0rTygVml+wJdyM8vEw==", -1483272277).equals(var1)) {
               return potion(var0, C_26934808.f_92758341.f_00979005, -1);
            } else if (S.d("9DMeRKEQ1PKnGjBXXw+nWEBqdoKYIRzaU3Q0RdWD", 1142238572).equals(var1)) {
               return potion(var0, C_26934808.f_98619931.f_00979005, -1);
            } else if (S.d("0cNRKyEojLQ=", -45420078).equals(var1)) {
               return var2 == C_97448347.f_92001576 ? 1.0F : 0.0F;
            } else if (S.d("Uhzm2cbNhg49Tc/LP5hX80EnJPb9xTvzu+IBJKy0", -770824043).equals(var1)) {
               return var2 == C_97448347.f_12482503 ? 1.0F + durability(var0) : 0.0F;
            } else if (S.d("hpxkZdWyYzW1Ng==", -422720697).equals(var1)) {
               return block(var0) == C_53524147.f_00206270 ? var3 : 0.0F;
            } else {
               return 0.0F;
            }
         } else {
            return var2 != C_97448347.f_82300519 && var2 != C_97448347.f_06239349 ? 0.0F : var3;
         }
      } else {
         return 0.0F;
      }
   }

   private static float damage(C_88708284 var0) {
      float var1 = 0.0F;

      for (C_85460302 var3 : var0.m_24733087().get(C_82850287.f_68007132.m_26539866())) {
         var1 += (float)var3.m_08005645();
      }

      return var1
         + 1.25F * level(C_24720596.f_73649798, var0)
         + 0.5F * level(C_24720596.f_92040376, var0)
         + 0.2F * level(C_24720596.f_91803515, var0)
         + durability(var0);
   }

   private static float tool(C_88708284 var0, C_81592558 var1) {
      float var2 = var0.m_37796960(var1);
      int var3 = level(C_24720596.f_44471445, var0);
      if (var2 > 1.0F && var3 > 0) {
         var2 += var3 * var3 + 1;
      }

      return var2 + durability(var0);
   }

   private static float armorScore(C_88708284 var0, int var1) {
      if (var0 != null && var0.m_23235460() instanceof C_97645581 && ((C_97645581)var0.m_23235460()).f_17168120 == var1) {
         C_97645581 var2 = (C_97645581)var0.m_23235460();
         return var2.f_40879031
            + 1.25F * level(C_24720596.f_88357557, var0)
            + 0.4F * (level(C_24720596.f_88792096, var0) + level(C_24720596.f_40568055, var0) + level(C_24720596.f_67989039, var0))
            + 0.25F * level(C_24720596.f_56779549, var0)
            + 0.1F * level(C_24720596.f_37266794, var0)
            + durability(var0);
      } else {
         return 0.0F;
      }
   }

   private static float durability(C_88708284 var0) {
      return !var0.m_47232453() ? 0.0F : 0.01F * (1.0F - (float)var0.m_30227787() / Math.max(1, var0.m_74550539()));
   }

   private static int level(C_24720596 var0, C_88708284 var1) {
      return var0 == null ? 0 : C_47465897.m_17657909(var0.f_24269289, var1);
   }

   private static C_81592558 block(C_88708284 var0) {
      return var0.m_23235460() instanceof C_71827890 ? ((C_71827890)var0.m_23235460()).m_96251309() : null;
   }

   private static boolean placeable(C_88708284 var0) {
      C_81592558 var1 = block(var0);
      return var1 != null
         && var1.m_76696200()
         && var1.m_80029306().m_16301600()
         && !(var1 instanceof C_77418302)
         && var1 != C_53524147.f_21795054
         && var1 != C_53524147.f_00206270
         && var1 != C_53524147.f_01692748
         && var1 != C_53524147.f_11987800
         && var1 != C_53524147.f_99351527
         && var1 != C_53524147.f_59963875
         && var1 != C_53524147.f_97410861
         && var1 != C_53524147.f_05029258
         && var1 != C_53524147.f_07130137
         && var1 != C_53524147.f_53963839;
   }

   private static float potion(C_88708284 var0, int var1, int var2) {
      if (!(var0.m_23235460() instanceof C_92086655)) {
         return 0.0F;
      }

      List var3 = ((C_92086655)var0.m_23235460()).m_91904504(var0);
      if (var3 == null) {
         return 0.0F;
      }

      float var4 = 0.0F;

      for (C_30281404 var6 : var3) {
         if (var6.m_18765928() == var1 || var2 >= 0 && var6.m_18765928() == var2) {
            float var7 = 10.0F * (var6.m_93377630() + 1) + var6.m_58936292() / 1200.0F - (C_92086655.m_30601251(var0.m_21098843()) ? 0.5F : 0.0F);
            var4 = Math.max(var4, var7);
         }
      }

      return var4;
   }
}
