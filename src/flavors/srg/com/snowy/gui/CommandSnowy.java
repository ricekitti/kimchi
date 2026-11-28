package com.snowy.gui;

import com.snowy.auth.S;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class CommandSnowy extends CommandBase {
   public String func_71517_b() {
      return S.d("g37R3oZAKD5R4Qez", -1755997506);
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d("4yHu2cHUhXu7tTcJmWc=", -307652137);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      GuiOpener.INSTANCE.open(ClickGui.create());
   }
}
