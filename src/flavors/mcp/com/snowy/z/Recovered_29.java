package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_29 extends CommandBase {
   public String getCommandName() {
      return S.d("H9pLBQfXZR5DlrFBO3sxrlUX", 904961387);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d(
         "8nXqC9C8KszouZdGrNGP6ghH1RjOc+5fKx2LgbJKWrxLyZiZNPwtuIhYhRtY0Uj8RRNVBeauSO8ZZAkSVYszH5dddl+UcT5FNTb+dyANIVMy1LkQfGNCZDCeGwogPssiEp7VMjiKPUXDyGyMd9irPNYvKjaNzw==",
         -698536599
      );
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("3vNEHXbeIXumnVr2GrGP0J1g", 826593408), S.d("eXK23A==", 1833264249) + this.getCommandUsage(var1));
      } else if ((
            S.d("5F7whpbLidKku6+E", -1632904058).equalsIgnoreCase(var2[0]) || S.d("jxzgbKWtgdzLEUFAr4aOSNVNLn5ujA==", -20178331).equalsIgnoreCase(var2[0])
         )
         && var2.length >= 2) {
         String var5 = var2[1];
         if (Recovered_27.unblacklist(var5)) {
            Conditions.message(
               S.d("uvVGzMYLMQEDXE0bAfbKu78D", -1786020110),
               S.d("lg0U6w==", 14183487) + var5 + S.d("k9tVnvto3aBbpF5D1OSA+6upqC0NZt1L+krMM6VciKUww09ZRlZnz22ukHA+3qWT/Ef2WXDO0QMdIAme", -438898565)
            );
         } else {
            Conditions.message(
               S.d("dVf4GcdhM7uSlSBGnk6mFn0o", 106638184),
               S.d("EUagwQ==", -385675601) + var5 + S.d("DZOYoQgZjmqKJkG9zo+zu/IWPjwcLIOtSQzJtHwg0mUGZhMYUxgrI75Z", -1921600725)
            );
         }
      } else {
         String var3 = var2[0];
         String var4 = var2.length > 1 ? join(var2, 1) : S.d("F5NEjIg936h2XCFaq7od0w==", 598158780);
         if (Recovered_27.blacklist(var3, var4)) {
            Conditions.message(
               S.d("V2h6w+mvKSmSCGs7ZC8oHRLk", 1222218909),
               S.d("KIdxnQ==", 1709253540)
                  + var3
                  + S.d("xP+6bKty+Hu/ZBWB+N2KU0286riei/Xsfhz06e0EHxB2SxKhUGHN1w==", -885926197)
                  + var4
                  + S.d("cIokKvwEgjg=", 1114220077)
            );
         } else {
            Conditions.message(
               S.d("U4lL3y2LBJbr0qxKJU774aZi", 627051643),
               S.d("2s9vaHpi6EBx113oQjhiBiAYnffNnb+yugdcbX1BjbUoyVWuxspU8Nt2sl1Q+4S1", 1452701517) + var3 + S.d("Z+rp7XzV", 1871762957)
            );
         }
      }
   }

   private static String join(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = var1; var3 < var0.length; var3++) {
         if (var3 > var1) {
            var2.append(' ');
         }

         var2.append(var0[var3]);
      }

      return var2.toString();
   }
}
