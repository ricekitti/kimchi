package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.z.Recovered_8;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MathHelper;

public final class Conditions {
   public static final String PREFIX_FULL = S.d("3TVnQf3tIyw=", -5693787);
   public static final String PREFIX_SHORT = S.d("cr9O46RbS4C6/w==", 510868307);
   public static final String PREFIX_NONE = S.d("9o71qJVGowk=", -1768182043);
   public static Property toggleChat;
   public static Property chatPrefix;

   private Conditions() {
   }

   public static boolean check(String var0, boolean var1, boolean var2) {
      Minecraft var3 = Minecraft.func_71410_x();
      if (var3.field_71439_g != null && var3.field_71441_e != null) {
         if (var1) {
            Boolean var4 = Recovered_8.ownBedAlive();
            if (var4 == null) {
               message(
                  var0,
                  S.d(
                     "dgX1LL2x5Mq2HyuXqy+JJrX4maYj5B7bB3UU12d58i10DRbF0PyUxvaq7yN4IhOWx3fimQvpj28aQbkGCtOs9bW2RPipoB5HQ9rrNYe6aH1iVZBnY5NirxR66kisRaVEQ/WzHtI16AI=",
                     -1621157424
                  )
               );
               return false;
            }

            if (!var4) {
               message(var0, S.d("z4U6DYDzHiMigQo0hvTz1jZeDP+xHISCJXA1vZ5tXWyzrGXjkePCwSyteX+6kEAApqcjYuiNDgA=", 354922963));
               return false;
            }
         }

         if (var2 && !isAboveVoid(var3)) {
            message(var0, S.d("Kas62T2ottvKevhi5p7o3H7f/o1h3RQU1X4r2GCdLnixDVlq7SSP4fJbOo4aqxLaKgLZa5i5F81SfOra", 1030540857));
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean isAboveVoid(Minecraft var0) {
      AxisAlignedBB var1 = var0.field_71439_g.func_174813_aQ();
      int var2 = MathHelper.func_76128_c(var1.field_72340_a);
      int var3 = MathHelper.func_76128_c(var1.field_72336_d);
      int var4 = MathHelper.func_76128_c(var1.field_72339_c);
      int var5 = MathHelper.func_76128_c(var1.field_72334_f);
      int var6 = MathHelper.func_76128_c(var1.field_72338_b);

      for (int var7 = var2; var7 <= var3; var7++) {
         for (int var8 = var4; var8 <= var5; var8++) {
            for (int var9 = var6; var9 >= 0; var9--) {
               if (var0.field_71441_e.func_180495_p(new BlockPos(var7, var9, var8)).func_177230_c().func_149688_o() != Material.field_151579_a) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static void message(String var0, String var1) {
      EntityPlayerSP var2 = Minecraft.func_71410_x().field_71439_g;
      if (var2 != null) {
         var2.func_145747_a(new ChatComponentText(prefix(var0) + var1));
      }
   }

   public static void message(String var0, String var1, int var2) {
      Minecraft var3 = Minecraft.func_71410_x();
      if (var3.field_71439_g != null && var3.field_71456_v != null) {
         var3.field_71456_v.func_146158_b().func_146234_a(new ChatComponentText(prefix(var0) + var1), var2);
      }
   }

   public static void toggled(String var0, boolean var1) {
      if (toggleChat == null || toggleChat.getBoolean()) {
         String var2 = var1 ? S.d("slyD6JZQLqsqiobqYDJ4Uh0P2ew=", -798317979) : S.d("90IiVmFrQvMLelIsOwztKgWZ5XU/xg==", -532261652);
         boolean var3 = chatPrefix == null || S.d("hO8UrDqbwZQ=", -517727508).equals(chatPrefix.getString());
         message(var0, var3 ? var2 : S.d("JnEEcQ==", 199360973) + var0 + S.d("vgE=", -93395967) + var2);
      }
   }

   public static String prefix(String var0) {
      String var1 = chatPrefix == null ? S.d("4PhfqFQSu34=", 644935742) : chatPrefix.getString();
      if (S.d("P+0n2KRRNMY=", -1336596899).equals(var1)) {
         return S.d("6QuF6A==", 1218070954);
      } else {
         return S.d("uThgzeAbnKp8+g==", -924172335).equals(var1)
            ? S.d("Y46piYHe0ehrF0GoY+MXg4OVmB0BK4zY", 735636662)
            : S.d("MdANboVod4y7zTBJ+Pl5nxRk0ReuI6hA", 2073086231) + var0 + S.d("EebrwhqvQydgaqK1adI=", 1805178584);
      }
   }
}
