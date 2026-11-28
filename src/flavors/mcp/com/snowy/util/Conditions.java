package com.snowy.util;

import com.snowy.auth.S;
import com.snowy.config.Property;
import com.snowy.z.Recovered_9;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MathHelper;

public final class Conditions {
   public static final String PREFIX_FULL = S.d("SAdhGwsUdaw=", -1665005882);
   public static final String PREFIX_SHORT = S.d("AFPnjI0QHe8pmw==", -1744948328);
   public static final String PREFIX_NONE = S.d("lZDt4iZwRdk=", 38171863);
   public static Property toggleChat;
   public static Property chatPrefix;

   private Conditions() {
   }

   public static boolean check(String var0, boolean var1, boolean var2) {
      Minecraft var3 = Minecraft.getMinecraft();
      if (var3.thePlayer != null && var3.theWorld != null) {
         if (var1) {
            Boolean var4 = Recovered_9.ownBedAlive();
            if (var4 == null) {
               message(
                  var0,
                  S.d(
                     "2ATVJLG5XPKje6CP+c5lHKbzVmLzmmSBuj3TSuDNvf016pUZZudVvoF807AKxFhVpv7IapcEwClL57oQlDA4ONTDJkJwr+3TKWj2KAWf9gUJbXdCQFLeC8LWe4TYWlub0oH8eEH2jX0=",
                     -268848857
                  )
               );
               return false;
            }

            if (!var4) {
               message(var0, S.d("IdiF5ufvOxv3McqC0MWitxgT6NqIUiqeOVCiCrrRe6SyGYjMm04IIUx9w8BEX2ce9n2fPlGSgvY=", -324401443));
               return false;
            }
         }

         if (var2 && !isAboveVoid(var3)) {
            message(var0, S.d("lVFH+CabEZJDa8TOZ1tXk2h76JILT7Tzupf1fn81YyMcgKvquB8zdj9GVcDGQoRZNJfjvB8/8jnBIgv4", 735307960));
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean isAboveVoid(Minecraft var0) {
      AxisAlignedBB var1 = var0.thePlayer.getEntityBoundingBox();
      int var2 = MathHelper.floor_double(var1.minX);
      int var3 = MathHelper.floor_double(var1.maxX);
      int var4 = MathHelper.floor_double(var1.minZ);
      int var5 = MathHelper.floor_double(var1.maxZ);
      int var6 = MathHelper.floor_double(var1.minY);

      for (int var7 = var2; var7 <= var3; var7++) {
         for (int var8 = var4; var8 <= var5; var8++) {
            for (int var9 = var6; var9 >= 0; var9--) {
               if (var0.theWorld.getBlockState(new BlockPos(var7, var9, var8)).getBlock().getMaterial() != Material.air) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static void message(String var0, String var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var2 != null) {
         var2.addChatMessage(new ChatComponentText(prefix(var0) + var1));
      }
   }

   public static void message(String var0, String var1, int var2) {
      Minecraft var3 = Minecraft.getMinecraft();
      if (var3.thePlayer != null && var3.ingameGUI != null) {
         var3.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(prefix(var0) + var1), var2);
      }
   }

   public static void toggled(String var0, boolean var1) {
      if (toggleChat == null || toggleChat.getBoolean()) {
         String var2 = var1 ? S.d("HtqTsgp9Oj+cJeClcct5gW+RdGs=", 1211569280) : S.d("6cCgh5Kry85/ixB1IdT/McIgMmOpew==", -1447146496);
         boolean var3 = chatPrefix == null || S.d("ba1eqUsuCI8=", -1644622058).equals(chatPrefix.getString());
         message(var0, var3 ? var2 : S.d("z5GXig==", -2042089657) + var0 + S.d("4ks=", 2039477646) + var2);
      }
   }

   public static String prefix(String var0) {
      String var1 = chatPrefix == null ? S.d("jgQczaLI+oY=", -476975215) : chatPrefix.getString();
      if (S.d("zIAUtMzMvIM=", -934944542).equals(var1)) {
         return S.d("BnAOEA==", -1563863920);
      } else {
         return S.d("yQZz+6ft0TuqqQ==", -928415522).equals(var1)
            ? S.d("rsE5+N+FwIDmWzIaaLsu5IO3tMBAvP1c", -1973610456)
            : S.d("lKzF46M6LFIJxpLr19qOxXHpQDQeqUs6", 653725962) + var0 + S.d("bgih504kq33fHYMBwzY=", -668544070);
      }
   }
}
