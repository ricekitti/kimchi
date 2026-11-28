package com.snowy.z;

import com.snowy.auth.S;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.network.play.client.C01PacketChatMessage;

public final class Recovered_2q extends CommandBase {
   private static final String[][] MODES = new String[][]{
      {S.d("glFTBA==", -7737613), S.d("QpkFO2XTpasvf5Z/p8VO4gN9Srt23+36CZCgdYojE5xcpQ==", 93615037)},
      {S.d("4sGMHw==", 167995494), S.d("v3/j0W3YA+hzqolUYgITaobjqAYf8imgwcYW4hED4Tp7qw==", -161972373)},
      {S.d("LFknOA==", -1592018565), S.d("9cOJxGwJUknxWWb+PK2kuovlslWR4s/dimrURaUmut25uqhB", -1656467528)},
      {S.d("r9X+Jg==", 514916917), S.d("E7R4VJptDATy9TuFsumIPz5ufC5kZZFqNPrHIDd9G+j+XA==", -731185309)},
      {S.d("opiSy5SB", 1902147774), S.d("/OsvPIMsD5kZycR97Dghhm/FRFI5sX7GSeo3tNvPXaI=", 1734420623)}
   };
   private static String last;
   private final String name;
   private final String mode;

   private Recovered_2q(String var1, String var2) {
      this.name = var1;
      this.mode = var2;
   }

   public static List<ICommand> commands() {
      ArrayList var0 = new ArrayList();

      for (String[] var4 : MODES) {
         var0.add(new Recovered_2q(var4[0], var4[1]));
      }

      var0.add(new Recovered_2q(S.d("8U2BMg==", 1832413691), null));
      return var0;
   }

   public String func_71517_b() {
      return this.name;
   }

   public String func_71518_a(ICommandSender var1) {
      return S.d("hu8=", 1442621878) + this.name;
   }

   public int func_82362_a() {
      return 0;
   }

   public boolean func_71519_b(ICommandSender var1) {
      return true;
   }

   public void func_71515_b(ICommandSender var1, String[] var2) {
      Minecraft var3 = Minecraft.func_71410_x();
      if (var3.field_71439_g != null) {
         String var4;
         if (this.mode != null) {
            var4 = S.d("vaD488gBnfIZqYGx", -1454206111) + this.mode;
            last = var4;
         } else if (last != null) {
            var4 = last;
         } else {
            var4 = S.d("Wsvj6ASQ", 2037486102);
         }

         var3.field_71439_g.field_71174_a.func_147297_a(new C01PacketChatMessage(var4));
      }
   }
}
