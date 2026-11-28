package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_34 extends CommandBase {
   private final Recovered_3b overlay;

   public Recovered_34(Recovered_3b var1) {
      this.overlay = var1;
   }

   public String getCommandName() {
      return S.d("UGufXREQfgVj/+fRAzQHjg==", -2014303434);
   }

   public int getRequiredPermissionLevel() {
      return 0;
   }

   public boolean canCommandSenderUseCommand(ICommandSender var1) {
      return true;
   }

   public String getCommandUsage(ICommandSender var1) {
      return S.d("vbC/GM9XUCpKtMWyYxwzZ8MJy8L71dLpJci98gPBQ8Am2VEo", -580783967);
   }

   public void processCommand(ICommandSender var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("zHIHxoY+ppqwXFjzxMY=", -1319730333), S.d("C5IUng==", -1786642523) + this.getCommandUsage(var1));
      } else {
         String var3 = var2[0];
         if (this.overlay.addToSafelist(var3)) {
            Conditions.message(
               S.d("15zI5OK/0mvEu6aBNnI=", -2050030029), S.d("oXfcLQ==", 1968699406) + var3 + S.d("9YNT/YgQUkyok9IvOoBzofD52XEM3SKDfNivrkEjzLg=", 1974405288)
            );
         } else {
            Conditions.message(
               S.d("Z9yOK1rjmht0UdQBkkI=", 1560378545),
               S.d("JAvzKKovr6SisdElj+t9Y5MACtfgoGhbVZzq4e9Zb9cop7P54Pg=", 520704178)
                  + var3
                  + S.d("yElN2xUx21tjKG71atRHLcMAlN4ECfGsC/FlhV+Larss1JN+BjGqgtJ0REstdl8muywJ8mpvFbYesiz+bF8iXpQIDDU=", -607593922)
            );
         }
      }
   }
}
