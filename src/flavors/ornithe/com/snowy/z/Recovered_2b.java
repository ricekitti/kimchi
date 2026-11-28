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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_16155876;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_94584382;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_2b extends Mod {
   public static final String GHOST = S.d("WkxDQlNwXdXfMg==", 472109213);
   public static final String TEXTURED = S.d("0asAZsxWBPgtJ5lOVCmBXA==", 691024096);
   public static final String THEME = S.d("0dPClybNrog+RA==", -843897773);
   public static final String TEAM = S.d("ey6QWN11CGA=", -1948244698);
   private static Recovered_2b instance;
   private final Property mode;
   private final Property colour;
   private final Property opacity;
   private final Property teammates;
   private final Map<C_74425583, Boolean> applied = new HashMap<>();
   private final Map<Integer, Boolean> hidden = new HashMap<>();
   private long frame;
   private final FloatBuffer constant = BufferUtils.createFloatBuffer(16);

   public Recovered_2b(Configuration var1) {
      super(
         var1,
         S.d("Y1L/3Gl+zAi3eQ==", 2024727774),
         S.d("maMF/gru2yBqt67m", 1957133053),
         S.d("876YwA6nMTyuU4INDnYWb0BOqgV+uKNlpQp1LgBIvHtCxHGa1s2bPPk+jE+/vSni8XHiMgI14kTGYgV4xhqzNQBWmmXSrXKy", -1946098278)
      );
      instance = this;
      this.mode = this.mode(
         S.d("hSWK7aLtICY=", 1018612936),
         S.d("SeYrVHwt4fo=", -825084500),
         S.d("RUKnHwwjYG+Ceg==", 1976200825),
         new String[]{S.d("tf/TLqIQ0IUZWA==", -1694093658), S.d("O46aK3ZJJgovPhKbBEL82g==", -556769221)},
         S.d(
            "g4+D3Ss2wNiJS6IJO5Yier/Lk5LRDo8NuEkRm16uG2ava74x5zon+TZ4VrZiZ17I8usTmASpQjq9CQw6V/gEfNpHTNmiMq0EfxUw5Ux/fcYxb6nE2xJA6ZOU8f8gEsuMQ8uUl3daCqAJMpepb2nG4RDNLOo5sN3Dm8vptKAkzHK6h2BtSB0NW6BuCS/4TW6ZMJu44Wuty96Fuuk09moieK0YiBTZnymwFOZ2JwWCszBreH51lECLBLPKWCvL/TW5",
            816454249
         )
      );
      this.colour = this.mode(
         S.d("YFmKG6mEjgE=", -97028927),
         S.d("YxYhUjHwiw1l+PoG", 90936745),
         S.d("11nG75OkftCN3g==", 1586090414),
         new String[]{S.d("cTChe1WOkpMEag==", -690239270), S.d("czzov6VdGTE=", -1501857923)},
         S.d(
            "uHszrz6CSPGtXsdduKLDQNSWIO/BnzslC1O0KY71yaAbtRqUsCoLhyUgEzcwQCwjjVmO7d9i5an5DTuAalVnCFnYtbKZdLAMZdjgBqioO10+p6sYAKAmSJop6ikK0j4Y/OvWJsLfPYDjEftFrnwpdZWTZ/IGqDllOcJi1PdU5Nzgr8wBEHFWO+4XIsc=",
            611799755
         )
      );
      this.shownWhen(this.colour, this.whenMode(this.mode, S.d("ihb55Nqx8WxIwQ==", -1514467084)));
      this.opacity = this.num(
         S.d("8+aMUKZFgYI=", -1196730301),
         S.d("7+qY+/bl+Ujy3rgqhn8=", 1629330801),
         45,
         0,
         100,
         S.d("oQQ=", 1921064527),
         S.d("FJ0wDOKKF5vLP5BHTyclumF+GGLnnyDQ6AdfDHv95vHURLRO7yNMTEaIij+6lBrzhxBr1biJPBY9CCmJJP6nE4TA5hOkRA==", -2022035826)
      );
      this.shownWhen(this.opacity, this.whenMode(this.mode, S.d("Sxovw2DffebTdQ==", -1956417235)));
      this.teammates = this.bool(
         S.d("h6um/vbY3UrmKEyaDaE=", 979319025),
         S.d("AZH4u1lBcNiPr/XYmy4hoaY4", 316076020),
         false,
         S.d("LSlGjj2gWyx0MiBm3SYdNDn3aXXjHycE8vAe442PZEfMM9y1em3CNK7kOJcaz+S1", 1218752832)
      );
   }

   public static boolean ghostPass() {
      return false;
   }

   private boolean shown(Minecraft var1, C_74425583 var2) {
      if (var2 instanceof C_40996800 && var2 != var1.f_28396371 && !var2.f_42219270 && var2.f_74213954 <= 0 && !var2.m_69151229()) {
         C_40996800 var3 = (C_40996800)var2;
         return Bots.isBot(var1, var3) ? false : this.teammates.getBoolean() || !Teams.isTeammate(var1, var3);
      } else {
         return false;
      }
   }

   private boolean behindWall(Minecraft var1, C_74425583 var2) {
      long var3 = System.nanoTime() / 16000000L;
      if (var3 != this.frame) {
         this.frame = var3;
         this.hidden.clear();
      }

      Boolean var5 = this.hidden.get(var2.m_27036738());
      if (var5 != null) {
         return var5;
      }

      C_42232651 var6 = var1.m_67314413();
      float var7 = GameAccess.renderPartialTicks();
      C_94584382 var8 = var6.m_53162711(var7);
      double var9 = var2.f_09368719 + (var2.f_78826675 - var2.f_09368719) * var7;
      double var11 = var2.f_93723721 + (var2.f_31030949 - var2.f_93723721) * var7;
      double var13 = var2.f_84066837 + (var2.f_97691941 - var2.f_84066837) * var7;
      double[] var15 = new double[]{var2.f_80245663 - 0.1, var2.f_80245663 * 0.5, 0.2};
      boolean var16 = true;

      for (double var20 : var15) {
         if (var1.f_26407825.m_39818017(var8, new C_94584382(var9, var11 + var20, var13), false, true, false) == null) {
            var16 = false;
            break;
         }
      }

      this.hidden.put(var2.m_27036738(), var16);
      return var16;
   }

   @Override
   protected void beforeRenderLiving(C_74425583 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (!this.applied.containsKey(var1) && this.shown(var2, var1)) {
         boolean var3 = S.d("sXTPrRtFOD/xAQ==", -2078165656).equals(this.mode.getString());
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

   private void tint(Minecraft var1, C_74425583 var2) {
      int var3 = 0;
      if (S.d("gSXQbIAm64o=", -244864621).equals(this.colour.getString()) && var2 instanceof C_40996800) {
         var3 = Recovered_1v.teamColour(var1, (C_40996800)var2);
      }

      if (var3 == 0) {
         var3 = WorldDraw.mix(WorldDraw.themeTop(), WorldDraw.themeBottom(), 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 700.0));
      }

      ((Buffer)this.constant).clear();
      this.constant.put((var3 >> 16 & 0xFF) / 255.0F).put((var3 >> 8 & 0xFF) / 255.0F).put((var3 & 0xFF) / 255.0F).put(this.opacity.getInt(45) / 100.0F);
      ((Buffer)this.constant).flip();
      C_37925375.m_79158255(C_16155876.f_46745136);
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

   private void undo(C_74425583 var1) {
      Boolean var2 = this.applied.remove(var1);
      if (var2 != null) {
         if (var2) {
            C_37925375.m_79158255(C_16155876.f_46745136);
            GL11.glTexEnvi(8960, 8704, 8448);
         }

         GL11.glPolygonOffset(0.0F, 0.0F);
         GL11.glDisable(32823);
      }
   }

   @Override
   protected boolean hidesName(C_74425583 var1) {
      this.undo(var1);
      return false;
   }

   @Override
   protected void afterRenderLiving(C_74425583 var1) {
      this.undo(var1);
   }

   @Override
   protected void onDisable() {
      for (C_74425583 var2 : new ArrayList<>(this.applied.keySet())) {
         this.undo(var2);
      }
   }
}
