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
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class Recovered_2b extends Mod {
   public static final String GHOST = S.d("olr3lASolNWB4Q==", 533473829);
   public static final String TEXTURED = S.d("YXjV9ZajEeT3fdoG6Ze38g==", 2074657804);
   public static final String THEME = S.d("mgvtPXWyTxF1JA==", 1990130816);
   public static final String TEAM = S.d("gWwhgvrOmdo=", 1825981052);
   private static Recovered_2b instance;
   private final Property mode;
   private final Property colour;
   private final Property opacity;
   private final Property teammates;
   private final Map<EntityLivingBase, Boolean> applied = new HashMap<>();
   private final Map<Integer, Boolean> hidden = new HashMap<>();
   private long frame;
   private final FloatBuffer constant = BufferUtils.createFloatBuffer(16);

   public Recovered_2b(Configuration var1) {
      super(
         var1,
         S.d("nXzG05aHcfI0kA==", 313013285),
         S.d("OtwAjj35xGJ3ZzdM", -749910107),
         S.d("iHljAV2E+kiFZuCIgJfJs/dHaZQM3+Nx2c5M27PT+ampIjlQY+Ntzuj70BZwxekIqNeXPW97iazd6yDsyigHmCvrMqTQFUmf", 944502873)
      );
      instance = this;
      this.mode = this.mode(
         S.d("p0uQiJFQ09s=", 870865508),
         S.d("pDqZ/vxxQs8=", -971850926),
         S.d("tB6GBirU19/6NA==", -658684210),
         new String[]{S.d("a0YbPJAH4tc69A==", 1457201218), S.d("7vkiJ3k9DKfdCLt/4piU3Q==", -83427733)},
         S.d(
            "ERzHJrFVbrubaK0u28t3nTJ9KT/Lkci9g8JZlPuVC5lqWh0hGICz7ELHKwST+uky2tZxjWASTOlNruGZwr22N7dOCGGW921zuMSw+uNInnbDEwaJYR6tyHbeKxNV3qIdDZSVrSfd53X3fIb+DItcGtC2YayTsRKFFKlzAZPfNifsRwvoluGlJMdZC+KuoL86ei/eK7WCL42OqnZlnrcloGiMfMnBGPLlOe5lkuzRz7TixjylrIfdxo2LG4WHlpgo",
            1569109996
         )
      );
      this.colour = this.mode(
         S.d("fWWRJP3qsig=", -1824729928),
         S.d("deW4G6Hpgnwx8hDa", -166087790),
         S.d("eU2QF5ACTdRK1Q==", 868176495),
         new String[]{S.d("22dr7AuXCjGH9A==", 130318603), S.d("9XKrfznPAy4=", 2048376569)},
         S.d(
            "5l90F1AFn5t3z6WJXjH8Vjug/dUcsApSehs63tD5F2GlUPSKteJ+yPqnw0MKP+GdqdsapCMIXzdfUHUdOETarxEBlfqnRObYTiqYwB4JVIb1vI8+Fs1WvSn+zNS0m0Qc1J0iqDvEf5pt2PyRpYkh8QCoHo61y/+AyUQV+eZ88GYMV6r3EVCg33PaQVM=",
            -824587180
         )
      );
      this.shownWhen(this.colour, this.whenMode(this.mode, S.d("uSHzZssRppHgeA==", 551680692)));
      this.opacity = this.num(
         S.d("Hymy0xK8JpM=", -1836011494),
         S.d("nqmwbQPvfuONrYzVpcw=", -518412048),
         45,
         0,
         100,
         S.d("Vi8=", -834925046),
         S.d("58sVskY8YjtzG7nyvjKtK38Rvrrpdr4R9yfHRVxi1CBS40ywyojw8lA6uV8+QRHqUEbY6dyOrnPLSoCXz+Mcs2UYP92PsQ==", 1033914057)
      );
      this.shownWhen(this.opacity, this.whenMode(this.mode, S.d("mgxGs5nTaJnZiw==", -1224939282)));
      this.teammates = this.bool(
         S.d("JLGLNy162JbCQEJkQM8=", -1581435823),
         S.d("9pk5n5eIC9rA1VI6oWfBMTb+", 1322941920),
         false,
         S.d("9YhvwUL3rzASv0FdHEOi+sDyXQEF2//8FecwJCzoMQDvlcGK08rsqO5IQwugTV6P", 2063136677)
      );
   }

   public static boolean ghostPass() {
      return false;
   }

   private boolean shown(Minecraft var1, EntityLivingBase var2) {
      if (var2 instanceof EntityPlayer && var2 != var1.field_71439_g && !var2.field_70128_L && var2.field_70725_aQ <= 0 && !var2.func_82150_aj()) {
         EntityPlayer var3 = (EntityPlayer)var2;
         return Bots.isBot(var1, var3) ? false : this.teammates.getBoolean() || !Teams.isTeammate(var1, var3);
      } else {
         return false;
      }
   }

   private boolean behindWall(Minecraft var1, EntityLivingBase var2) {
      long var3 = System.nanoTime() / 16000000L;
      if (var3 != this.frame) {
         this.frame = var3;
         this.hidden.clear();
      }

      Boolean var5 = this.hidden.get(var2.func_145782_y());
      if (var5 != null) {
         return var5;
      }

      Entity var6 = var1.func_175606_aa();
      float var7 = GameAccess.renderPartialTicks();
      Vec3 var8 = var6.func_174824_e(var7);
      double var9 = var2.field_70142_S + (var2.field_70165_t - var2.field_70142_S) * var7;
      double var11 = var2.field_70137_T + (var2.field_70163_u - var2.field_70137_T) * var7;
      double var13 = var2.field_70136_U + (var2.field_70161_v - var2.field_70136_U) * var7;
      double[] var15 = new double[]{var2.field_70131_O - 0.1, var2.field_70131_O * 0.5, 0.2};
      boolean var16 = true;

      for (double var20 : var15) {
         if (var1.field_71441_e.func_147447_a(var8, new Vec3(var9, var11 + var20, var13), false, true, false) == null) {
            var16 = false;
            break;
         }
      }

      this.hidden.put(var2.func_145782_y(), var16);
      return var16;
   }

   @Override
   protected void beforeRenderLiving(EntityLivingBase var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (!this.applied.containsKey(var1) && this.shown(var2, var1)) {
         boolean var3 = S.d("Mb5L8N89JahY4w==", -605253862).equals(this.mode.getString());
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

   private void tint(Minecraft var1, EntityLivingBase var2) {
      int var3 = 0;
      if (S.d("Cepj6zJ0jCY=", 705080800).equals(this.colour.getString()) && var2 instanceof EntityPlayer) {
         var3 = Recovered_1v.teamColour(var1, (EntityPlayer)var2);
      }

      if (var3 == 0) {
         var3 = WorldDraw.mix(WorldDraw.themeTop(), WorldDraw.themeBottom(), 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 700.0));
      }

      ((Buffer)this.constant).clear();
      this.constant.put((var3 >> 16 & 0xFF) / 255.0F).put((var3 >> 8 & 0xFF) / 255.0F).put((var3 & 0xFF) / 255.0F).put(this.opacity.getInt(45) / 100.0F);
      ((Buffer)this.constant).flip();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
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

   private void undo(EntityLivingBase var1) {
      Boolean var2 = this.applied.remove(var1);
      if (var2 != null) {
         if (var2) {
            GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
            GL11.glTexEnvi(8960, 8704, 8448);
         }

         GL11.glPolygonOffset(0.0F, 0.0F);
         GL11.glDisable(32823);
      }
   }

   @Override
   protected boolean hidesName(EntityLivingBase var1) {
      this.undo(var1);
      return false;
   }

   @Override
   protected void afterRenderLiving(EntityLivingBase var1) {
      this.undo(var1);
   }

   @Override
   protected void onDisable() {
      for (EntityLivingBase var2 : new ArrayList<>(this.applied.keySet())) {
         this.undo(var2);
      }
   }
}
