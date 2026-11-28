package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_23078083;
import net.minecraft.unmapped.C_33664827;

public final class Recovered_2h extends C_04091279 {
   private final Recovered_41 overlayManager;

   public Recovered_2h(Recovered_41 var1) {
      this.overlayManager = var1;
   }

   public String m_72533879() {
      return S.d("lMbyNw==", 1857667606);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d(
         "e81WSfA+issTjPUDUMdJpc3ptJ7Bpi3JueDSRohtMDto5qoGPiD6Z82L1dzNQ0NaJXOSEBVbu5LJa0jZFqdYZaqjIUKXee0lTthp7Elcx0p5DaE73+GPhbrughhw5afXmofTyrV5Kdz0Lwl694vxy1z3cd/RgYysVeqkg9gblBgpqLJwWcePbaCmmi07oOwOMosSm1i9Aa/J4QE1e3Y7qDeGQ7jlvSFD4oePFQ==",
         1143463582
      );
   }

   public void m_57379810(C_23078083 var1, String[] var2) throws C_33664827 {
      if (var2.length < 1) {
         this.printHelp();
      } else {
         String var3 = var2[0];
         if (var3.equalsIgnoreCase(S.d("3EoTFw==", 1222333063))) {
            if (var2.length < 2) {
               Recovered_2s.print(
                  S.d(
                     "X1hatj9jROaYHqemqpO0yjuTt6VPwDCTF/eRHkC6svcZSVOtk+0Ib4QXEFfabsS8SttvsyLMTps5l36+tHPW5JU1L5/EiKutlQS9EUVwxOs2Q5BgiuD982iEECgQ5qeKVWq86oCygsUkKa3l/jcW8dTtH4z7+KzBIo8qGpt6nInFLoybH8634v8uou0=",
                     1267384606
                  )
               );
               return;
            }

            this.overlayManager.ovManualAdd(var2[1]);
         } else if (var3.equalsIgnoreCase(S.d("1VD3hjaOoCM=", 1815766875))) {
            if (var2.length > 1) {
               this.overlayManager.ovHide(var2[1]);
            } else {
               Recovered_2s.print(
                  S.d(
                     "1Zfk0Ev6BnTMHCZ4dr++N36r4hcG9NJInXUJGjSkhTQitXVEMl8VaXzRy4F1jFQQkbfp8d/AbpwOUZFabsERjtDEOuggxBVECw4ogNU1CxGipzdZIz6Mx0rEFEiwN077fDioe6o32wZCowjfqOqHf4gUgNCZ91c5mkr231YkrQaOt5AxcdIx+ubHEj2MXLvy",
                     2123593665
                  )
               );
            }
         } else if (var3.equalsIgnoreCase(S.d("fgTzP86b0i3EIEk1fNR+4iq8othMLw==", -983804353))) {
            this.overlayManager.ovClearHidden();
         } else if (var3.equalsIgnoreCase(S.d("mD8MGHy1TOFU/AOQ", 1950787080))) {
            this.overlayManager.ovReload();
         } else if (var3.equalsIgnoreCase(S.d("JANuOVWLAmJAUA==", 643084738))) {
            this.overlayManager.ovClear();
         } else if (!var3.equals(S.d("DAkdxw++wcgBAJwIbzV8I1Ca038=", -1130672101))
            && !var3.equals(S.d("lBGwZeRv6/+DDLhql9iRrmDY", 371614816))
            && !var3.equals(S.d("rnRqWMoBgAXRCXP3B+SFM9Px", 39463422))
            && !var3.equals(S.d("1JB81bluLkM58EvqA0luCwMu", -2077091820))) {
            this.printHelp();
         } else {
            if (var2.length < 2 || var2[1].trim().isEmpty()) {
               Recovered_2s.print(
                  S.d(
                        "7jHFsJY2J9RR6w294xz/+5ualOw4dp1GW6X7wVMo3EI5f/S7PiYtFU1Lgj01hmAysfgRLzCuHU+NqwUbF4BEBTa1BiJLKURkGxQVyg+F3GXUFuGlTLO99DQ6i3+1Ezgjb1GbrA6DIkbftT54",
                        292105426
                     )
                     + var3
                     + S.d("vPqmKIcKNE2saM+HgkWoU/8/", 1660323268)
               );
               return;
            }

            this.overlayManager.ovSetKey(var3, var2[1].trim());
         }
      }
   }

   private void printHelp() {
      C_23014920 var1 = Minecraft.m_20213497().f_21497584;
      String var2 = S.d("4/DK4WOD2doMsRAgpe6RxvKHtAfOpBXbz60=", 1604075461);
      String var3 = S.d("hl+sv6BLjkeSWEABDUcXhY7vZBOHCzcBeB3Q+U1zU4PRzQ==", 173485318);
      String[] var4 = new String[]{
         S.d(
            "bigwupuM9Og/3V7zhE2tCFEYfkkXJazOLXPKM56uwzaORj3s8CBXaA5C2sALoKOgtZktDDb0TDpXZ5mkxn8pJoUnSrhl/9dd/Nkz7izbA/zmyvkww7V+deCKR76OdZ9VFL8vkd2D",
            658497173
         ),
         S.d(
            "2KFDRM6cTlfMIVZpsoMxgIBCDzO69WSEuBFP40pnv0o7pUg9gcUfeD7SMA/3mqUehmG8LGUMUcv6Tgfh3U0nAKX3Tna8EArIAF5RsG86yh0wbi/lEM3jOX0vD9RwTVPLPcUMoUE7Fsw5+2RJXng=",
            922188816
         ),
         S.d(
            "vTU7DVLC/+sgV/dvY5AJhhhjWbSzKVKSgXCY5DiGKrNnW9EkX8GsoIPc3eyxb67FQ/4VNaAIudkCxRyz8KpCgJCCWgp5UpHD2NbulG8lN2zj5LbVlkozoi0xI3pFJfAmndRT+381BzzB24Ynht8ObVzpiKvgAZncb44=",
            942980577
         ),
         S.d(
            "klXQG/TpWGN/P/60Y5vS/cbDCWQLPaCeYFRMxub0Wka4Bgao6VjybPTUVD6BjclZuwMIFhFird8Sj4e9Qn+VnX4bz1qqD5qZXL21T5UuES8RZcw53zkjazh7AEFivxcE9Q5ovjswfmqFU3LJgHAGzKPs9Qpb/ayfVCk=",
            1429825742
         ),
         S.d(
            "MxdxaD1UPIv8tehwjnoQXyuqor/S66rMwgj4LynbHL3RktfDlO92UoyDGWCcYaQ4iq4Phq3cUgZG+eOXbxzip0qqyagHqmhxYRBsJUnbw7TByaTZDsZLqFmp3Vprmevp6t/PGUhLlcetXAqy",
            818744728
         ),
         S.d(
            "P60rW62RuyPqRWuYCpXJb7rI831RDz01JqUg4cmw9nE0DBe8WgCMcgGdx//vZ4RKs+SRZQj6FLfBkA4SoOkKt0vNw0rHiqcfU+uArGsc2ZCEk3jhWhdK7PWd30Wm2jnlUUO+funIpDg=",
            1234253680
         )
      };
      int var5 = 0;
      String var6 = stripAmp(var2);
      String var7 = stripAmp(var3);

      for (String var11 : var4) {
         int var12 = var1.m_09235706(stripAmp(var11));
         if (var12 > var5) {
            var5 = var12;
         }
      }

      int var24 = var1.m_09235706(var6);
      int var25 = var1.m_09235706(var7);
      if (var24 > var5) {
         var5 = var24;
      }

      if (var25 > var5) {
         var5 = var25;
      }

      int var26 = var5 + var1.m_09235706(S.d("I1521w==", -123653061));
      int var27 = var26 - var24;
      int var28 = var26 - var25;
      int var13 = var27 / 2;
      int var14 = var28 / 2;
      String var15 = S.d("KPxe/w==", 1148155896) + generatePadding(var1, '-', var13) + var2 + generatePadding(var1, '-', var13);
      if (var27 % 2 != 0) {
         var15 = var15 + S.d("NTY=", 922567132);
      }

      Recovered_2s.print(S.d("fF5VmjQGLyYYHCRvpsYHTPb6nxCN0YBg5kBTQQg5rrL/CLT2lcUBdIHEfXE0AlwD/8IddQ==", -1211272314) + var15);

      for (String var19 : var4) {
         int var20 = var1.m_09235706(stripAmp(var19));
         int var21 = var5 - var20;
         int var22 = var21 / 2;
         String var23 = generatePadding(var1, ' ', var22) + var19;
         Recovered_2s.print(S.d("U843FF7VmJ5+y1ulbiQ/UEM5fF3N6ANSI+hO6EV7pfHL8Fa++mkIukA3Mni1xIsswpwONw==", -344000515) + var23);
      }

      String var29 = S.d("HHtNww==", -560520327) + generatePadding(var1, '-', var14) + var3 + generatePadding(var1, '-', var14);
      if (var28 % 2 != 0) {
         var29 = var29 + S.d("r2M=", -86922317);
      }

      Recovered_2s.print(S.d("qHemd1BCTuSpF6oujhfZgE6aeoO1fupbTSdGHWkXqN65NYIJEKcg57bws59Ka26OeUFROA==", -1875595361) + var29);
   }

   private static String stripAmp(String var0) {
      return var0.replaceAll(S.d("m3ODKRdZcT/HrK8otCB8CaGY5NOhtb2mcsk=", 898599360), "");
   }

   private static String generatePadding(C_23014920 var0, char var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = var0.m_09235706(String.valueOf(var1));
      int var5 = var2 / var4;

      for (int var6 = 0; var6 < var5; var6++) {
         var3.append(var1);
      }

      return var3.toString();
   }
}
