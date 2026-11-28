package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.GameAccess;
import com.snowy.util.Teams;
import com.snowy.util.WorldDraw;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_2b extends Mod {
   public static final String GHOST = S.d("UNIMcAMB4FQDVA==", 1554598554);
   public static final String TEXTURED = S.d("gr+TJHsUSM3xOgbE5HV/qg==", 1415519141);
   public static final String THEME = S.d("0qu6wWUZ5ADcEw==", -1102257211);
   public static final String TEAM = S.d("O9EYVA2vDx0=", 1886222374);
   private static Recovered_2b instance;
   private final Property mode;
   private final Property colour;
   private final Property opacity;
   private final Property teammates;
   private final Map<pr, Boolean> applied = new HashMap<>();
   private final Map<Integer, Boolean> hidden = new HashMap<>();
   private long frame;
   private final FloatBuffer constant = BufferUtils.createFloatBuffer(16);

   public Recovered_2b(Configuration var1) {
      super(
         var1,
         S.d("I5g3n6NkU+EwUw==", -1431126629),
         S.d("iH61ITWNihiWkHqW", 1105394749),
         S.d("2Hmt9iM8g2twlUrSBziboFhCWn4i2Tbg2/GTyFFT8kJZXmPhZr/7s2KFJO//OkgGlvgHV6CwjQIDea7Ozcr9Q2B4omZGGkzU", 1556660994)
      );
      instance = this;
      this.mode = this.mode(
         S.d("08uan4D/z44=", -1577379188),
         S.d("3GxOv6xt71s=", -796027402),
         S.d("o2+H0oU7NiRMmQ==", -1323677525),
         new String[]{S.d("YCgelt922wINHw==", 166058323), S.d("tNMTPmyrJycTEv5DcTW6HA==", 1915090973)},
         S.d(
            "Jy9c3YdoHn+uqa7HU5WjG29V0hZ4vC49J7+EV3wHPwuwvq+Q/FuP+ZOPz0kefqfJCfvOASWrTaPG+VHzEHCj1ijLcV1wVYAF0JKFYbFjqQkYNMlLtjFszbkjOLTNiYuN8/orWZxsg7SxXo5aDuCTYV3vzwzfeay6/NBJVIsqaU/4Uq9j9sFZtqUwUSh8BgX2o5SIiHZhqiD0f1oWpEd35lk09jv3uF3WZYh6zhKJn6nlm1302Hkei1TKfln8Imke",
            -1472865720
         )
      );
      this.colour = this.mode(
         S.d("ZiWNI8eNfnE=", -152112613),
         S.d("7Y/zzo3JSsnrAYQk", 1923578625),
         S.d("uQeM1TOFs6hnJw==", -207765174),
         new String[]{S.d("L7Mv0jzRfPwhzA==", -1315029979), S.d("7ahl04fvidQ=", -843657996)},
         S.d(
            "sVxwEYPSBx0Fbj04rKU4TguyMkExNY0XGld6b38yjkJnEdpdcJI2TU9+0SVT8jo30P2QNmjTuwkozjJCO7nMFY1XlbZDicXRXoHQKUw0IKQ04YGTntfcms1egr2FP6ryjRm4w1vf3xlYsoavdP7fp+0lFKe5DwDjiPb04wCYlKPraZf5vrYTSpA9iSA=",
            1554628789
         )
      );
      this.shownWhen(this.colour, this.whenMode(this.mode, S.d("/aeS44gekwuHwQ==", -1524229009)));
      this.opacity = this.num(
         S.d("mUT9D8Dn8hA=", -1082067884),
         S.d("zic3rO6xc/W9ay4mWDo=", -1512034213),
         45,
         0,
         100,
         S.d("7eU=", -1119927803),
         S.d("Z4jQcGsxxZd3sappBRvyYvv/eLKJrabAOKezQgex5iyziP01iXdOddJmhhC5XMPRTVM1Ue0sQxSs4gJwAQzk3+JDCmoniA==", 727959769)
      );
      this.shownWhen(this.opacity, this.whenMode(this.mode, S.d("+RbvCRz8lNgYGg==", 1975491031)));
      this.teammates = this.bool(
         S.d("gDA2UMw7liWXWQaNReQ=", 1067326188),
         S.d("bIAvApCRebSPdiLrSvhVu+ha", -1096389091),
         false,
         S.d("rS3rnw3BGQ7NZhD7Nq2R41Oi01mj48JuxXHqXVsDQ5ny10H207Z2uFXKPBRcsXmS", 1701229725)
      );
   }

   public static boolean ghostPass() {
      return false;
   }

   private boolean shown(ave var1, pr var2) {
      if (var2 instanceof wn && var2 != var1.h && !var2.I && var2.ax <= 0 && !var2.ax()) {
         wn var3 = (wn)var2;
         return Bots.isBot(var1, var3) ? false : this.teammates.getBoolean() || !Teams.isTeammate(var1, var3);
      } else {
         return false;
      }
   }

   private boolean behindWall(ave var1, pr var2) {
      long var3 = System.nanoTime() / 16000000L;
      if (var3 != this.frame) {
         this.frame = var3;
         this.hidden.clear();
      }

      Boolean var5 = this.hidden.get(var2.F());
      if (var5 != null) {
         return var5;
      }

      pk var6 = var1.ac();
      float var7 = GameAccess.renderPartialTicks();
      aui var8 = var6.e(var7);
      double var9 = var2.P + (var2.s - var2.P) * var7;
      double var11 = var2.Q + (var2.t - var2.Q) * var7;
      double var13 = var2.R + (var2.u - var2.R) * var7;
      double[] var15 = new double[]{var2.K - 0.1, var2.K * 0.5, 0.2};
      boolean var16 = true;

      for (double var20 : var15) {
         if (var1.f.a(var8, new aui(var9, var11 + var20, var13), false, true, false) == null) {
            var16 = false;
            break;
         }
      }

      this.hidden.put(var2.F(), var16);
      return var16;
   }

   @Override
   protected void beforeRenderLiving(pr var1) {
      ave var2 = ave.A();
      if (!this.applied.containsKey(var1) && this.shown(var2, var1)) {
         boolean var3 = S.d("vHBZzssSbM/ZDQ==", 255517992).equals(this.mode.getString());
         if (!var3 || this.behindWall(var2, var1)) {
            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0F, -1100000.0F);
            boolean var4 = var3 && this.opacity.getInt(45) > 0;
            if (var4) {
               this.tint(var2, var1);
            }

            this.applied.put(var1, var4);
         }
      }
   }

   private void tint(ave var1, pr var2) {
      int var3 = 0;
      if (S.d("gWls4q+UtTg=", -1142591834).equals(this.colour.getString()) && var2 instanceof wn) {
         var3 = Recovered_1v.teamColour(var1, (wn)var2);
      }

      if (var3 == 0) {
         var3 = WorldDraw.mix(WorldDraw.themeTop(), WorldDraw.themeBottom(), 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 700.0));
      }

      ((Buffer)this.constant).clear();
      this.constant.put((var3 >> 16 & 0xFF) / 255.0F).put((var3 >> 8 & 0xFF) / 255.0F).put((var3 & 0xFF) / 255.0F).put(this.opacity.getInt(45) / 100.0F);
      ((Buffer)this.constant).flip();
      bfl.g(bqs.q);
      GL11.glTexEnvi(8960, 8704, 34160);
      GL11.glTexEnvi(8960, 34161, 34165);
      GL11.glTexEnvi(8960, 34176, 34166);
      GL11.glTexEnvi(8960, 34192, 768);
      GL11.glTexEnvi(8960, 34177, 5890);
      GL11.glTexEnvi(8960, 34193, 768);
      GL11.glTexEnvi(8960, 34178, 34166);
      GL11.glTexEnvi(8960, 34194, 770);
      GL11.glTexEnvi(8960, 34162, 7681);
      GL11.glTexEnvi(8960, 34184, 5890);
      GL11.glTexEnvi(8960, 34200, 770);
      GL11.glTexEnv(8960, 8705, this.constant);
   }

   private void undo(pr var1) {
      Boolean var2 = this.applied.remove(var1);
      if (var2 != null) {
         if (var2) {
            bfl.g(bqs.q);
            GL11.glTexEnvi(8960, 8704, 8448);
         }

         GL11.glPolygonOffset(0.0F, 0.0F);
         GL11.glDisable(32823);
      }
   }

   @Override
   protected boolean hidesName(pr var1) {
      this.undo(var1);
      return false;
   }

   @Override
   protected void afterRenderLiving(pr var1) {
      this.undo(var1);
   }

   @Override
   protected void onDisable() {
      for (pr var2 : new ArrayList<>(this.applied.keySet())) {
         this.undo(var2);
      }
   }
}
