package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public final class Recovered_1q extends CommandBase {
   private final Recovered_3x overlay;

   public Recovered_1q(Recovered_3x var1) {
      this.overlay = var1;
   }

   public String func_71517_b() {
      return S.d("NEM448nYpjiwmiTImkT/VQ==", -1446406485);
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d("VujR9JchuksbMn9URZvbqmmQAEZWUOLKgqE740APsciXhx3k", -1931887589);
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("wEw832IbyBuWuVVfp+A=", 1243999797), S.d("GIHeiQ==", 1180443213) + this.func_71518_a(var1));
      } else {
         String var3 = var2[0];
         if (this.overlay.addToSafelist(var3)) {
            Conditions.message(
               S.d("UwGB5ZcDdN/xvr4q+jk=", -458531473), S.d("60eASw==", 607509539) + var3 + S.d("nj3GGWZOTw2HiRgTUAleJ2Mhw0L8uP2X8DMxJF4Evlo=", -2110751961)
            );
         } else {
            Conditions.message(
               S.d("N/RpR9PD+rI8EijN2JA=", -124304037),
               S.d("L+EAIPfUvsmKhPVFhPtKrpllYM8aTaiAINEH64USnnBJ6/n6X5A=", -202451896)
                  + var3
                  + S.d("/Ytm/Q5IqCX3pJ2OT7cwtNs0GVbjEoGGqZft4yyG/zQp26YcyGv5t3ROh8bRswfsXBFNp+bGrDnr/auRFCKT9MTc6m4=", -959230555)
            );
         }
      }
   }
}
