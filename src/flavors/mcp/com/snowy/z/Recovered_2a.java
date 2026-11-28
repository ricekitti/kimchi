package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public final class Recovered_2a {
   public static final String CAT = S.d("k9aYVp+wzDCC+3iKjwf/nijf", 104523777);
   private static final String NAME = S.d("nZdNLART86EEMospnrHHJ0KjUmA=", -1748704763);
   private static Recovered_2a instance;
   private final Property enabled;
   private final Property health;
   private final Property inVoid;
   private final Property voidFall;
   private final Property leaveKey;
   private World leftWorld;

   public Recovered_2a(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("Tm0d0FUdIP0Rhbj/ooXGiJPp", 1522643205),
         S.d("mTLFt2xUE2UpgHMg14Q=", 1572964044),
         false,
         S.d("SjhoLDhlS+dyJmE3AxcEoh+LQdKu+iiloaso3RI8DbqAF4NgS+MvcPw0bfqK/UJa2/u7EV1lOXrS03Vo", 466607025)
      );
      this.health = var1.get(
         S.d("42LJdJgiVY8vd6ylKid/f+bq", 400365339),
         S.d("QZkVnISohSfupM3k", 144183002),
         6.0,
         S.d("t+7lBS74WmvnGZ0ACyHJGEXE3hLZdFVr9zC5ju6cf31/O3kgA+fhYn8onOnN/ihh5UqSaZhxyCmT6hL7BW1/QrYsOq3qTIlW2oHzF07klLfb2Q==", 1021582539),
         0.0,
         20.0
      );
      this.inVoid = var1.get(
         S.d("GBE1ixyEA7ZgxQt5WdnHutb7", -1673690716),
         S.d("0pH1Y+4cj3MIId2HNF4=", -654353131),
         true,
         S.d("rXw/jIPSE2JJUNHkepaY6m7EB8gboA+3t054OARRRWGiTJpjCpqiDTOG4A1PsnhEJywowKwUpm4edQ8xwnVSQwqDxrs=", 362151220)
      );
      this.voidFall = var1.get(
         S.d("rtUj0/VRw2jPpqpYguxy6jBU", -107810928),
         S.d("TvnUIQ5dg4LxFwR70Ao+cfvT", 821075426),
         4,
         S.d("pCr/yC5qce/KwKrduvZg7E5+KADJG6hCvQOSKVtXspH6i34i5C8QZdBH2g07MtCJtSILJRNZgMNp7AkhOimC64IdAUgBnVhA2id4fPi0cctx5L5PnlI=", 1212208673),
         1,
         30
      );
      this.leaveKey = var1.get(
         S.d("3RCElkdv1D5VwRZwEE4uJaZt", 942873304),
         S.d("ZFpQSAF44UYvqPT/geEpF8sD", -1744519337),
         0,
         S.d("DCxHdfWOb3+NsvcsOtLVQU+x/AhzlHwZekl60zJF", -359370133)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property healthProp() {
      return this.health;
   }

   public Property inVoidProp() {
      return this.inVoid;
   }

   public Property voidFallProp() {
      return this.voidFall;
   }

   public Property leaveKeyProp() {
      return this.leaveKey;
   }

   public static void onKey(int var0) {
      Recovered_2a var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0 && var0 == var1.leaveKey.getInt()) {
         var1.leave(Minecraft.getMinecraft(), S.d("9U7HX5py", 1974093782));
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.enabled.getBoolean()) {
         Minecraft var2 = Minecraft.getMinecraft();
         EntityPlayerSP var3 = var2.thePlayer;
         if (var3 != null && var2.theWorld != null && var2.theWorld != this.leftWorld && !var3.isDead && !var3.capabilities.isFlying && inSkyWarsGame()) {
            double var4 = this.health.getDouble(6.0);
            if (var4 > 0.0 && var3.getHealth() > 0.0F && var3.getHealth() <= var4) {
               this.leave(var2, S.d("VPUnOceNxPCxGk7udwUdHjefkfk=", 28636846));
            } else if (this.inVoid.getBoolean() && var3.motionY < 0.0 && var3.fallDistance >= this.voidFall.getInt(4) && overVoid(var2, var3)) {
               this.leave(var2, S.d("vJvuXWvRoL1zf+QjSJ7ZylqzZfk5HC2Cc0UKbbcUklS0hsc6yxCg0ziO", 1001915323));
            }
         }
      }
   }

   private void leave(Minecraft var1, String var2) {
      if (var1.thePlayer != null && var1.theWorld != this.leftWorld) {
         this.leftWorld = var1.theWorld;
         var1.thePlayer.sendChatMessage(S.d("pPJltQ==", -492489466));
         Conditions.message(S.d("rrH6/UXHN2Ml6va7ZOIwLvMaGB8=", -1301264605), S.d("yt2TvnJJJ0JHCrN8d9Yz+g==", 1314055383) + var2 + S.d("lZIV1A==", -560685769));
      }
   }

   private static boolean overVoid(Minecraft var0, EntityPlayerSP var1) {
      int var2 = MathHelper.floor_double(var1.posX);
      int var3 = MathHelper.floor_double(var1.posZ);

      for (int var4 = MathHelper.floor_double(var1.posY); var4 >= 0; var4--) {
         if (var0.theWorld.getBlockState(new BlockPos(var2, var4, var3)).getBlock().getMaterial() != Material.air) {
            return false;
         }
      }

      return true;
   }

   private static boolean inSkyWarsGame() {
      List var0 = Recovered_3r.getScoreboardLines();
      if (var0 != null && !var0.isEmpty() && strip((String)var0.get(0)).toUpperCase(Locale.ROOT).contains(S.d("rviZgNLJrK+t92sX1I8=", -1745535882))) {
         boolean var1 = false;
         boolean var2 = false;

         for (int var3 = 1; var3 < var0.size(); var3++) {
            String var4 = strip((String)var0.get(var3)).toLowerCase(Locale.ROOT);
            if (var4.contains(S.d("K+hLZJqVA/BJYbgoKjNXNzWqeOa2oynj", 1614032751))) {
               return true;
            }

            var1 |= var4.contains(S.d("67mQT/P6Mn7jSMzA5jJPd/sunXA=", -283537148));
            var2 |= var4.contains(S.d("14L0DYYCfXA91Rd9", -642213144));
         }

         return var1 && var2;
      } else {
         return false;
      }
   }

   private static String strip(String var0) {
      return EnumChatFormatting.getTextWithoutFormattingCodes(var0).replaceAll(S.d("+eA+urHfzbu1fx7dcnB9+uqjyTYq4pqN", 1882934507), "");
   }
}
