package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;

public final class Recovered_33 extends CommandBase {
   private final Recovered_3b overlayManager;

   public Recovered_33(Recovered_3b var1) {
      this.overlayManager = var1;
   }

   public String getCommandName() {
      return S.d("m6mFTw==", 2015586777);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d(
         "7ADbq/3NNZPAkC1k0gAu+cuJXZNgm+hvjGEbaxUOL2IVQdjP82RfWS07toT7aGayYEDVXX2n0jJFb/Mj4Jy6lc1a62i3oiu4i7aF3Y4CdHs5xcqc+35ZM5r5J3Jk+7D79vD1CC0gsWSb/EbNWmavyqqsV5jgIMCqDJc5e3VH4b1kEub4UFqe+pKV7iq8xT7fDM5MC+81LcBODerBkRtd3IoRzoXAQlg59SIrkQ==",
         -178061486
      );
   }

   public void processCommand(ICommandSender var1, String[] var2) throws CommandException {
      if (var2.length < 1) {
         this.printHelp();
      } else {
         String var3 = var2[0];
         if (var3.equalsIgnoreCase(S.d("zvQyCg==", 892295113))) {
            if (var2.length < 2) {
               Recovered_36.print(
                  S.d(
                     "uyeCT0h0LSVHprFbce+iTdNuCgXv4SnsnXGzaIOfuqedknk35v1p/maxNWFXW+unmoKE1LDyq3UpjWyPfg7c+gQTqrvHI6xPKod/gFscI7zBDYunKxjtiOSD3TPbc2PqIc82H2CMIwHXT3BPiJkOLx3jjvOXPA6VZYoHPodsINYmNLMW9CwR7T4MgHI=",
                     607735024
                  )
               );
               return;
            }

            this.overlayManager.ovManualAdd(var2[1]);
         } else if (var3.equalsIgnoreCase(S.d("N9NXq1jNahE=", -1376526116))) {
            if (var2.length > 1) {
               this.overlayManager.ovHide(var2[1]);
            } else {
               Recovered_36.print(
                  S.d(
                     "OfBhvyw+BBenJMT9dEeGQsjtCJ5BJrKn4vFkThE+Ry4lcJ471LFNb5SI97/xCsF7BVPNMhRjIxp11sRxS8x9tiQ/Mnw0M0uO+q6FSaOMV9RDZc+3ILnnk+o5cXWE2xMnzutV80XZxUZg+bf5TblyhTgVmRQQ25y+VR7gcmsCBq0hIdkakkuETKcjFa2wBPyK",
                     242576364
                  )
               );
            }
         } else if (var3.equalsIgnoreCase(S.d("X6RUuWRwJZJWPcU1cpsDX76SO1+fyg==", 92385592))) {
            this.overlayManager.ovClearHidden();
         } else if (var3.equalsIgnoreCase(S.d("Zcbg4TSALw/1sPHC", 749817892))) {
            this.overlayManager.ovReload();
         } else if (var3.equalsIgnoreCase(S.d("kZ5WLVoXfQOhSg==", -1402691519))) {
            this.overlayManager.ovClear();
         } else if (!var3.equals(S.d("zLLdzkL/AIny3G50mgi1X0Cv4Iw=", -1612537859))
            && !var3.equals(S.d("hAOYt4VLU1M90pE1gpfByluc", -1115878207))
            && !var3.equals(S.d("KBagrRxdJdJRDGaFxhboj359", -1661082433))
            && !var3.equals(S.d("3hKsNfYCdQpG+1tAO4DLn71V", -1869842152))) {
            this.printHelp();
         } else {
            if (var2.length < 2 || var2[1].trim().isEmpty()) {
               Recovered_36.print(
                  S.d(
                        "dKrPKGtYGn9yDCK+6fBoYrSe2ZhmSSdROWRs2fBafHjvh4KCadAoqbio0SbUqvpJUcVpeaRXP7a4ltOtaQ6UbCzGn+UogaICyLZI36EuMe3omu9hMfurLb3+BgDH1/3mAjzQ8PF+DBAboo0I",
                        614811578
                     )
                     + var3
                     + S.d("wGYzplGWKGyRSB3fJMBjzTDP", 916932650)
               );
               return;
            }

            this.overlayManager.ovSetKey(var3, var2[1].trim());
         }
      }
   }

   private void printHelp() {
      FontRenderer var1 = Minecraft.getMinecraft().fontRendererObj;
      String var2 = S.d("YgYYUWzUVeqFMVVNh4M11MbfuwXcS6KsxbY=", 947077440);
      String var3 = S.d("GAN1YRTwJ99oW6fVPgaRBHeMQthgBNl4VbeJwpzXkvlnbw==", -1496802021);
      String[] var4 = new String[]{
         S.d(
            "1PBxs9wuKxUbuSRfJPw5VvZPFiGe+i/xYaOUYWk1tFASZcd5k405rB0+WBFLqgcVzM3D1E1ejswnuolvb298+K7B5eiTKx+pgo0KgEPYiAN7VlZeoh1NpfMzAkt4uGI42pktZdrf",
            -1794226454
         ),
         S.d(
            "S5DAmmlfeLS0s1Zc48ZH0/eRauDvO5uAjDPuosnQ8ZX+gUBeyMDSuw9vzSimW8ZeKnWGN9ykwrBrCiuH+FGhovIx/8dEJCxYuq2Nryguj2KA3x5WhIE1dnAsHhkiJqsMvFhXlj4MJpS9Q5dhZzI=",
            -1365081308
         ),
         S.d(
            "EhV6cc2E+VjMa2oB7uPas4Y99oA4yTM6KiT2w40fxuhn206iMtcXq4ldWbU63WK6eUVBPaTE4cgpt+OnqIuOL/j4rxpjVW1Ltkb4smuo6565cZjtVzc1w2xJzlPNGwiK+LAqJEWT+ak8ffTHTM1u8x+6d9OltbnGhLA=",
            -872019758
         ),
         S.d(
            "BjSc4xAQYokFgzD36LQnVansgucmZdAcFTC0AF0oREKmPZxU2ud5mYNL1G9Ja0YRQgZk7BW5UDmGeisFcUEeZPYZJBni+saA2FroBexRgl36SXHr622EcBpPTvV0Gwf9fuMt41KX+XKpBqfso1YrIbp0uMXwmmCNhk8=",
            -2032633856
         ),
         S.d(
            "+pgdml5z/OPmVLqFJCzGc+9Ps1n+Nylqa9NzDyTDSRgvQqP+SLkYS2jhSgooBgqlmbp3zAVqa8tiHfB8asbCLY9S9QjOVWBOW/hHQlY2EeKg7TlWeN0fhGdKZblfhBtYigJiKxFgMalJdmP4",
            -1789806171
         ),
         S.d(
            "OM/w4n5myRQhnwq3BjVooaF8QxbYi4DIUzkz2VJRXPexARIBGUW1jCGmGuix88+cOAKVYGWNfwwPwyczFnh18f9g0RgmVAOk6zRNy+eSoctn6YB9mpmA7Bs2Ct5Mh293h7KqY+A/gJs=",
            -191460672
         )
      };
      int var5 = 0;
      String var6 = stripAmp(var2);
      String var7 = stripAmp(var3);

      for (String var11 : var4) {
         int var12 = var1.getStringWidth(stripAmp(var11));
         if (var12 > var5) {
            var5 = var12;
         }
      }

      int var24 = var1.getStringWidth(var6);
      int var25 = var1.getStringWidth(var7);
      if (var24 > var5) {
         var5 = var24;
      }

      if (var25 > var5) {
         var5 = var25;
      }

      int var26 = var5 + var1.getStringWidth(S.d("Z0JPYg==", -509066320));
      int var27 = var26 - var24;
      int var28 = var26 - var25;
      int var13 = var27 / 2;
      int var14 = var28 / 2;
      String var15 = S.d("2NOOSw==", -1379055090) + generatePadding(var1, '-', var13) + var2 + generatePadding(var1, '-', var13);
      if (var27 % 2 != 0) {
         var15 = var15 + S.d("M3I=", 501005662);
      }

      Recovered_36.print(S.d("RNS6Go8MW5lxkfBtddE44bK6IIL7/pQr6KAx1okMW7E/dCazk90WYH4d9AvxPqC7k1wpGQ==", -268367838) + var15);

      for (String var19 : var4) {
         int var20 = var1.getStringWidth(stripAmp(var19));
         int var21 = var5 - var20;
         int var22 = var21 / 2;
         String var23 = generatePadding(var1, ' ', var22) + var19;
         Recovered_36.print(S.d("BRbSPfsrSBvxO5Rznasgh6aeZP3dpFvPAY5OalKPK0+KczkcDIVuQwMqrk0LL8Q5nIHCCQ==", 1456667076) + var23);
      }

      String var29 = S.d("Up0tvA==", -20949005) + generatePadding(var1, '-', var14) + var3 + generatePadding(var1, '-', var14);
      if (var28 % 2 != 0) {
         var29 = var29 + S.d("bQk=", -414169564);
      }

      Recovered_36.print(S.d("T/asWNZVhv9glDgsUq0EZ9PWUdk+tBYXtqJy+NdToZqjcCZP0IOd9u+R927Psjg92DEMmQ==", -1999804813) + var29);
   }

   private static String stripAmp(String var0) {
      return var0.replaceAll(S.d("Rjj9V0s080w3FkDwGVql0anZPHiDrKojtZE=", 1010586514), "");
   }

   private static String generatePadding(FontRenderer var0, char var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = var0.getStringWidth(String.valueOf(var1));
      int var5 = var2 / var4;

      for (int var6 = 0; var6 < var5; var6++) {
         var3.append(var1);
      }

      return var3.toString();
   }
}
