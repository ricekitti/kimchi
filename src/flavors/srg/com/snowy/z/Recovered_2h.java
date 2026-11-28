package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;

public final class Recovered_2h extends CommandBase {
   private final Recovered_3x overlayManager;

   public Recovered_2h(Recovered_3x var1) {
      this.overlayManager = var1;
   }

   public String func_71517_b() {
      return S.d("Tx/g8Q==", 692777870);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d(
         "E9d9fJpmB+XcvIv4lCi/YfcyA37pMNz1i+Kv618sYxzefJfk+N1LUcDkeCoqMjD+Npbmer9NvJkYRay7OBll3IQE7CHc+MSVMUp7F80Ep8EJX5IAUiy4Rs2Z/dBze4kajS2mr5alnXM+ahlHOqBx9pZEz33gvemxDuhAbUpIHKzOW073j0cIWB7AGkwikeEwbL61k1QfE2y/U0eXLjCzQCh7ikGz1a+E/fSjqA==",
         621710
      );
   }

   public void func_71515_b(ICommandSender var1, String[] var2) throws CommandException {
      if (var2.length < 1) {
         this.printHelp();
      } else {
         String var3 = var2[0];
         if (var3.equalsIgnoreCase(S.d("6RaRsA==", -1847045722))) {
            if (var2.length < 2) {
               Recovered_2t.print(
                  S.d(
                     "NFPBDIg6SSzsMn29R8aRK7D046w9z0j50c4XegOrz2WFeN1/X0Hda1UighwBXD4CAv7bDsI64E9V8zl1FCk5EZ/0Lcx91a44qP6/7R7W328GuhpyUm/0FDPnXb8jlbpX/SiID0CXb5ZEGvefQesgZM3DK5zpr79xJkT5OoM9m6xeRSYenVmxhZf4xQg=",
                     -1093851897
                  )
               );
               return;
            }

            this.overlayManager.ovManualAdd(var2[1]);
         } else if (var3.equalsIgnoreCase(S.d("BdLdpaZv1r4=", -984360243))) {
            if (var2.length > 1) {
               this.overlayManager.ovHide(var2[1]);
            } else {
               Recovered_2t.print(
                  S.d(
                     "pwG1hZSZxEjqciKTxGA9Pf+3J6SdJ/d0oWk58f7VOTQkmPgVMMng3o02MUav/lb4MAbTIQPPOorsvkmxi3ANXJCstpiYLi9LkgwmfLdRBY5UnrjnhEskjNPVss42B3zDtfHX/FxHCESfx3qZZ3CT9t4Qf6yO2YwkfXM6NpbiNU29ROYILcMEEINO6T1t825z",
                     28888914
                  )
               );
            }
         } else if (var3.equalsIgnoreCase(S.d("wZXVizP6LoONBVxn68nhRvHuc0J6vg==", -143356191))) {
            this.overlayManager.ovClearHidden();
         } else if (var3.equalsIgnoreCase(S.d("4w04iqEjz9j3+JRa", 2127176611))) {
            this.overlayManager.ovReload();
         } else if (var3.equalsIgnoreCase(S.d("r6USu5rt1lywnw==", 1576536917))) {
            this.overlayManager.ovClear();
         } else if (!var3.equals(S.d("Mu9w6efG3N9NX/emS3nlGtFSaZY=", 2087087560))
            && !var3.equals(S.d("XPH4aIbzIqAk1/JlLcm7U0Bx", 1946405494))
            && !var3.equals(S.d("38CGiXRiprIw47ZH0Ff3uFvF", 1970563168))
            && !var3.equals(S.d("h7GWQSnmqvDD7dHO2wUEy6Jw", -1044585462))) {
            this.printHelp();
         } else {
            if (var2.length < 2 || var2[1].trim().isEmpty()) {
               Recovered_2t.print(
                  S.d(
                        "28qPiW3vnALFfhkZtfFBh7d7Wdw3LZ3VWj7TfQgwEkG9v0EoVIg/zGWn8PKjYXM/6RW6KWwrPkKO4/CF5gx7SsBH3qJ/Fu5peKMGRHKY9sUNAENnG8z91bBVHIUZuOOFJwlj1ttMISLyQwL5",
                        67965189
                     )
                     + var3
                     + S.d("eNMUsnHb2/rxzMOvHkHi+0th", 758666615)
               );
               return;
            }

            this.overlayManager.ovSetKey(var3, var2[1].trim());
         }
      }
   }

   private void printHelp() {
      FontRenderer var1 = Minecraft.func_71410_x().field_71466_p;
      String var2 = S.d("sBJ9TK804+6R7+ddluB3kToDy0qATwpaLA8=", 5772376);
      String var3 = S.d("yAqTd8xg73FUFzoiaq52kpiUep3CTtIT0mY3QwPHWu5LaA==", 1089857479);
      String[] var4 = new String[]{
         S.d(
            "xHu9Xx3Xtz74rtNDKMi5WnijyfzSh4h132RqYLcYHs30Tg+DeK0znxhsv5xPAXO83SRSS7rokzoDQga1QiH5u3cXxsoFyLE3HtMyVWI+gUw/SPKHpqZTju4JafzTvq2jsgytKTcU",
            1444465741
         ),
         S.d(
            "OFl6jBkXhz/ggMuS7CT7h21S1CC6n7bbD/sG/C5LrBvYUuiqOWA0ujBhghFQSgV5ZiwNBajc3mR8I0V5aW8Z4IzqrctYB8tU45r0z2PJYRzJD7N6w+FQK5aprnHK7Oh0xi2ucT1zPy/Cer/4Tjg=",
            -1648298934
         ),
         S.d(
            "/lEQ50nDnVS9SkD/oart/zqG+16TtsHss7cjPncebuTlKgMbhiesA4LLz2vQ8VA7sh0Z6TadPI9w87kZTiatXaIg4ctYCgSUjJ0XcXEkA11oml3JxGTvrB+gidHoI3/MtJ3EnX6yZ8fU3dzpWlw2r9CCwAwbxZQjIAM=",
            -969062359
         ),
         S.d(
            "04/IVY4NWuU8lSMlWjQWPaIELMgDpUPftKNjuISf4nxHxy7LvQqu7rgtycOeBuLVFQnRk/EOOa4YPZZUR+r0wiLa14JDGIcXsafSb4M9U8piHpMimVzTY0m0qUUdlsyFgasY9fq00PmsTJr5bf+Wmd3wopnlNFmF6Lg=",
            -1637147483
         ),
         S.d(
            "9ggsyzOCwjOCQ1LN2WGO2qQW0UDR5zX2u0iO8u9bzA32SNjVTDFg4Pct8FvWJ4tAVuoVG6jdcdY4EV9Nt9RQyEJBJ1MFve1seQRe75z8poY4ahlw4bscG1KKzICSmd61mBDCf+qwmgd/PU/S",
            344241421
         ),
         S.d(
            "Qm8FKHfKrJ5DmJ9DgmiIlYzQYshplQhN8+w3uf+44Em7BKEmz8F7h0cFnuUDD4UnWQ5GyonPrx6ofk36i8Q8nfHALyNs4972G18IhVOm6qACzSyWhLMgKS8gykylO2cvB2Q+8EjvSNQ=",
            1389271436
         )
      };
      int var5 = 0;
      String var6 = stripAmp(var2);
      String var7 = stripAmp(var3);

      for (String var11 : var4) {
         int var12 = var1.func_78256_a(stripAmp(var11));
         if (var12 > var5) {
            var5 = var12;
         }
      }

      int var24 = var1.func_78256_a(var6);
      int var25 = var1.func_78256_a(var7);
      if (var24 > var5) {
         var5 = var24;
      }

      if (var25 > var5) {
         var5 = var25;
      }

      int var26 = var5 + var1.func_78256_a(S.d("PiOllw==", 711036683));
      int var27 = var26 - var24;
      int var28 = var26 - var25;
      int var13 = var27 / 2;
      int var14 = var28 / 2;
      String var15 = S.d("cog6PA==", -1016095875) + generatePadding(var1, '-', var13) + var2 + generatePadding(var1, '-', var13);
      if (var27 % 2 != 0) {
         var15 = var15 + S.d("VCk=", 2115409422);
      }

      Recovered_2t.print(S.d("q1TXb0E3IBTIzOWlgMOchkCOcCldIbzXfYtRSazbMceZZxx6gABh18/iUG2OQYtf6LoSvg==", 1282435890) + var15);

      for (String var19 : var4) {
         int var20 = var1.func_78256_a(stripAmp(var19));
         int var21 = var5 - var20;
         int var22 = var21 / 2;
         String var23 = generatePadding(var1, ' ', var22) + var19;
         Recovered_2t.print(S.d("iZMdv3O6cQ0eOO+he2YdgGPiilSrISz2Z0iaNSvrKHnJpaesCfS3ioNJOG0qrb1+4bIUyw==", -176920796) + var23);
      }

      String var29 = S.d("LPZ1gQ==", 458429354) + generatePadding(var1, '-', var14) + var3 + generatePadding(var1, '-', var14);
      if (var28 % 2 != 0) {
         var29 = var29 + S.d("4GA=", -892984856);
      }

      Recovered_2t.print(S.d("Bj9KW/C+ziyflEkIro3Hd8TDql13qRAnIM3zavvQBE+fEGstCQAjlTSzGi+my5X1q8hs4A==", 667448817) + var29);
   }

   private static String stripAmp(String var0) {
      return var0.replaceAll(S.d("LAo5yleUi2xe+QDeWuNb/0d50kxxVWPNVy4=", -1083999462), "");
   }

   private static String generatePadding(FontRenderer var0, char var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      int var4 = var0.func_78256_a(String.valueOf(var1));
      int var5 = var2 / var4;

      for (int var6 = 0; var6 < var5; var6++) {
         var3.append(var1);
      }

      return var3.toString();
   }
}
