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

public final class Recovered_1o extends Mod {
   public static final String GHOST = S.d("ZiGucStDDeACyQ==", 1344346696);
   public static final String TEXTURED = S.d("/uX0nzbsCGsEDX9bQhm/WQ==", 865496761);
   public static final String THEME = S.d("+c10wYwgO7x0ZQ==", 1356036545);
   public static final String TEAM = S.d("tpvYjnZHORM=", -200331339);
   private static Recovered_1o instance;
   private final Property mode;
   private final Property colour;
   private final Property opacity;
   private final Property teammates;
   private final Map<EntityLivingBase, Boolean> applied = new HashMap<>();
   private final Map<Integer, Boolean> hidden = new HashMap<>();
   private long frame;
   private final FloatBuffer constant = BufferUtils.createFloatBuffer(16);

   public Recovered_1o(Configuration var1) {
      super(
         var1,
         S.d("1wrqTTZICIzpHA==", -1183393440),
         S.d("NoIRf3q1eFWQmavV", 1943531397),
         S.d("aVJsLQG+KLehaeT5t065RewOq515G0Hu60KCg84HGuGJ824IlPHOA0VTnVb5KeHVn/5TbE8g0927byJrTlJJzjLKbI9e93lv", -1607465616)
      );
      instance = this;
      this.mode = this.mode(
         S.d("qzix2nQ6ifg=", 1474445542),
         S.d("nqo2gzeJ37g=", -1806047680),
         S.d("PsvFDtq8crvSoQ==", 2112619661),
         new String[]{S.d("SFrEEbSxUJGiYw==", -1417268765), S.d("m8KsZWfDdm2mtMKs6h0SdQ==", 791247989)},
         S.d(
            "ahB14aFYD+ENW6kAhGNGD7fYrdtsZK++8e53ko4q9LqX2FfroVsRhHPK3pubdeHs+enmNo+7rRk+t8q02E+6ZZDJ5O2xeFuL71XkbxYrdoWSP1cwxZxWiI8+9f1/1V39h6J5qT4uJbT8K3Lg/CENZrWqG3ciWLyd5bBdzzaxJOmrEKb/7hMKwaYX+P+0hDc/bZwtR/9gbdnlEuSxT+WJcXu6xIVK4/HT6qhqeW00fPL2oFoGpLzgyYogXnd1Ma6s",
            -217558053
         )
      );
      this.colour = this.mode(
         S.d("PH1l0tgr+bQ=", -131223034),
         S.d("1l4vpCLj0dyhD5e5", -1949372941),
         S.d("s9K8rFmdBKMXIA==", -1884727162),
         new String[]{S.d("SrLwlHuX5uLVxw==", -339856960), S.d("VMHjVGXyi64=", -1048984212)},
         S.d(
            "e9swY7ynFBXgEFZlihgCYXQuR+l8X4nt5iVgVwtgKoBxGLskMt/L/uNnic/QfmLVw7k6ISYWFZ041L79UICIBxfhselg019A6xHm7BiheDwPnD/5xRJC/DgMlb3CwkuEuMsxezogQenVRAiYYwSTQOdSNyWLvfZ71U+eDwGqX//NUziFUuFV5qbPE88=",
            -1665552013
         )
      );
      this.shownWhen(this.colour, this.whenMode(this.mode, S.d("c286AHSI2dtWbw==", -1085506489)));
      this.opacity = this.num(
         S.d("uaQ/MOETy+Q=", 363809513),
         S.d("SV0EW9O8hFH7R5K9b+k=", 467016403),
         45,
         0,
         100,
         S.d("bHU=", 846990872),
         S.d("xHfmJjpXKqMjlQsUk+qaNCWjQ2FkeBIovf/tBL/wo/XH7u9syiJ9o75Xp3BMC/wqkkzOE1wlo6fR9xWTbyzGhyGtdMwWIw==", 471757679)
      );
      this.shownWhen(this.opacity, this.whenMode(this.mode, S.d("fP+mbldDR+P3NA==", -815069116)));
      this.teammates = this.bool(
         S.d("5YS+YVqohdq7qYVQLJE=", -1406425318),
         S.d("KAAV9L8ALYFpX111cUihpJKW", 555925413),
         false,
         S.d("2+7D/Z5/bxQob2iYhoc2z66vlwE8YLlut1WuhIEh0vW0IVAwm7r9ZE6NvywFW+z9", -1484790380)
      );
   }

   public static boolean ghostPass() {
      return false;
   }

   private boolean shown(Minecraft var1, EntityLivingBase var2) {
      if (var2 instanceof EntityPlayer && var2 != var1.thePlayer && !var2.isDead && var2.deathTime <= 0 && !var2.isInvisible()) {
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

      Boolean var5 = this.hidden.get(var2.getEntityId());
      if (var5 != null) {
         return var5;
      }

      Entity var6 = var1.getRenderViewEntity();
      float var7 = GameAccess.renderPartialTicks();
      Vec3 var8 = var6.getPositionEyes(var7);
      double var9 = var2.lastTickPosX + (var2.posX - var2.lastTickPosX) * var7;
      double var11 = var2.lastTickPosY + (var2.posY - var2.lastTickPosY) * var7;
      double var13 = var2.lastTickPosZ + (var2.posZ - var2.lastTickPosZ) * var7;
      double[] var15 = new double[]{var2.height - 0.1, var2.height * 0.5, 0.2};
      boolean var16 = true;

      for (double var20 : var15) {
         if (var1.theWorld.rayTraceBlocks(var8, new Vec3(var9, var11 + var20, var13), false, true, false) == null) {
            var16 = false;
            break;
         }
      }

      this.hidden.put(var2.getEntityId(), var16);
      return var16;
   }

   @Override
   protected void beforeRenderLiving(EntityLivingBase var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (!this.applied.containsKey(var1) && this.shown(var2, var1)) {
         boolean var3 = S.d("Oz6jm5CBi+fAAQ==", 1195210606).equals(this.mode.getString());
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
      if (S.d("IQ8oMZfshio=", 1817866592).equals(this.colour.getString()) && var2 instanceof EntityPlayer) {
         var3 = Recovered_1q.teamColour(var1, (EntityPlayer)var2);
      }

      if (var3 == 0) {
         var3 = WorldDraw.mix(WorldDraw.themeTop(), WorldDraw.themeBottom(), 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 700.0));
      }

      ((Buffer)this.constant).clear();
      this.constant.put((var3 >> 16 & 0xFF) / 255.0F).put((var3 >> 8 & 0xFF) / 255.0F).put((var3 & 0xFF) / 255.0F).put(this.opacity.getInt(45) / 100.0F);
      ((Buffer)this.constant).flip();
      GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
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
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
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
