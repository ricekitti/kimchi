package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import com.snowy.util.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;

public final class CommandFriend extends CommandBase {
   public String getCommandName() {
      return S.d("MKcCldDOxgixsUOo", 252754960);
   }

   public List<String> getCommandAliases() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("Vsux8qO2rPpNBOAftDY=", -1827709641));
      return var1;
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d(
         "rguPrF3UXE8taCE9kJy+KwK00jQCPxu+u68Wm7Hg8L7wp3RzrNuYHHMNxXeXT6G4Y92/g24M7NlB5ioIwpsh2+Rs5QWVizDKcVKRHDiPYlXWZwceWewxQw07KDopKqUsG1D3JUv0nxhpDF7/olrtd3dVJAZvFVpkPTGXV+ZMmYkXzw==",
         1010267923
      );
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
      if (!S.d("t+fRLnxJ7Ng=", -236906934).equals(var3) && var2.length != 0) {
         if (var2.length >= 2
            && (S.d("HhI7zkmc", -1984592266).equals(var3) || S.d("epxjYKFZvdFk/uvc", -319846969).equals(var3) || S.d("ZUscOVP8", -119663680).equals(var3))) {
            String var5 = var2[1];
            if (S.d("amFF3rsa", 1089814937).equals(var3)) {
               Conditions.message(
                  S.d("96TnrzL2wTvbFlCDNwc=", 1602851052),
                  Friends.add(var5)
                     ? S.d("muhi0A==", 1895801782) + var5 + S.d("QUe6BMaBZjdaSM3eaXHzvZVnpnuOLH7rfHEVVIwUGkPFY+Ycqvvr+BSaAcE=", 231561002)
                     : (
                        Friends.isFriend(var5)
                           ? S.d("ndIaoQ==", 1927695983) + var5 + S.d("zkkY20m3ogWwX3D6IlsLa7eUEWx6Kz984L/Bq6mtNwd7HIb3yIFylOoo1gFqEW1AcKkvag==", -114709516)
                           : S.d("wspOfNpLAPcfKjqokAm8H1XroxCUJH4VlhJggLWN6imoy8OtBmQjFo+4gO3RTA==", 536155830) + var5
                     )
               );
            } else {
               Conditions.message(
                  S.d("LiT3BJQ915PnQgilcc8=", -829398027),
                  Friends.remove(var5)
                     ? S.d("8V3Hiw==", 1172106016) + var5 + S.d("eY5HOXwNa9sUGC/kZzmCKPoppZ6dqSdtYxGzBEirtNntP3W/ZsOyT+xnhbV3MDGblfscTpis4JHvPg==", 1628814315)
                     : S.d("5IXNwQ==", 180502546) + var5 + S.d("Pjl1cWfaGZCDC202TWVprzEaD/ilRIAVOOYE3ibHfOkfl52Vw/n8743mg5oWLA==", 2064714774)
               );
            }
         } else {
            Conditions.message(S.d("v2P/n9KjTwixiMCzqco=", -1383704573), S.d("wAo9PA==", 812710364) + this.getCommandUsage(var1));
         }
      } else {
         List var4 = Friends.all();
         Conditions.message(
            S.d("dsye6QzeBImzELy4pEs=", -89170459),
            var4.isEmpty()
               ? S.d("NcMu720Jqg3u/sjWq+iwX4ikpoY5kO6j+FeIK0xiZouTbIU0XVL2Mg==", 233798210) + this.getCommandUsage(var1)
               : S.d("oc5SHA==", 2061675128) + var4.size() + S.d("z5cIDhglXMHKwkpM", 103255608) + joinNames(var4)
         );
      }
   }

   public List<String> addTabCompletionOptions(ICommandSender var1, String[] var2, BlockPos var3) {
      if (var2.length == 1) {
         return getListOfStringsMatchingLastWord(
            var2, new String[]{S.d("/UextFjx", -1735593203), S.d("Gwes37iROuWOUdGC", -1018923937), S.d("Hy7pMGKM0b4=", 1117355551)}
         );
      }

      if (var2.length == 2 && S.d("0RZXMh8VWL35ZwFw", 452467117).equalsIgnoreCase(var2[0])) {
         return getListOfStringsMatchingLastWord(var2, Friends.all().toArray(new String[0]));
      }

      if (var2.length == 2 && S.d("HAhJ3ixn", 1599459293).equalsIgnoreCase(var2[0])) {
         ArrayList var4 = new ArrayList();
         Minecraft var5 = Minecraft.getMinecraft();
         if (var5.getNetHandler() != null) {
            for (NetworkPlayerInfo var7 : var5.getNetHandler().getPlayerInfoMap()) {
               var4.add(var7.getGameProfile().getName());
            }
         }

         return getListOfStringsMatchingLastWord(var2, var4.toArray(new String[0]));
      } else {
         return null;
      }
   }

   private static String joinNames(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("uhiFWfEUi+rg/pSL", 1594328837)).append(var3);
      }

      return var1.toString();
   }
}
