package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.util.GlCache;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_72624737;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class Recovered_3j {
   public static final String CAT = S.d("XIdyi43UVjRUtO+x035GIvfo1dr3dsFYj7m1uWnn35g=", -1547729160);
   private static final C_22168528 BEAM = new C_22168528(
      S.d("eu5sQ1WvVQyrZwTebuhXxN3D+StlShUm7T6B1dPqiEHq0OkcDtM/qXg8/hn2ZwW7qTFhAPow4Uch6qYk+NY=", 2136889904)
   );
   private static final int HISTORY = 5;
   private static final double NOT_FALLING = -0.15;
   private final Property enabled;
   private final Property maxY;
   private final Property inVoidCheck;
   private final Property useBuildLimit;
   private final Map<Integer, double[]> history = new HashMap<>();
   private final Map<Integer, Integer> seen = new HashMap<>();
   private final List<Integer> lit = new ArrayList<>();
   private String teamColour;

   public Recovered_3j(Configuration var1) {
      this.enabled = var1.get(
         S.d("bbE1EkUl2raw2x7APoP3n5Gdth9oBYA+h5kZ+ACWl9U=", -1936944345),
         S.d("GoIp0UnleQG0ibymnTs=", 1643692961),
         true,
         S.d(
            "YuEf31IITDkJZfABnOoMovZ9dT2GtFLFKrLkxchn3rRpuE7DGs/gG0Hmae0v2BljD0CM5xJIZ/adVgBqY/J/ts0NEf6jG9E5PGsq25LqETj/URO4WwamWBYE46LHuZ5SHDJ0x26i",
            156405376
         )
      );
      this.maxY = var1.get(
         S.d("eIPLsWWvVKMFAYq4romgb4kcvGgaVjpixzgqT9/viTM=", 1416057231),
         S.d("+9MBwqIKjQcpJg==", 1154023874),
         50,
         S.d("Dby1RBXzvyXW6E/U8NKcLttZoyru21pBeRJocu+9OS0kHr7h80Op/cf3TRu85bVoInxkjEQlPUN0yN8KHrhUGwDnxv4um5cze5mmRXFrCLFGXg==", -1317377688),
         0,
         256
      );
      this.inVoidCheck = var1.get(
         S.d("9uL3Yyr1vlhcxq8w9oPPzmYamvULj5l3ql8UTKQWX8I=", -901392348),
         S.d("MzXG7lhS43oZwjHOH5FekZ9RJS02R0ublg4=", 818231911),
         true,
         S.d("ixoG98BcJU5lv355SFb8zAfKNAn2qaIWS0QLgcQf+33x/saWcd6jtR2yS3Vbdtj91KzkJVqNRLAMLg==", 196629102)
      );
      this.useBuildLimit = var1.get(
         S.d("XJ2H/R5XyzDXWBQPsJnHFlJiJ25MQBRXriY80Hc0/LA=", 148268065),
         S.d("/clQ0LFcJB4zO5g/1lAVRkRbeO505cGfe0JnR17W", -757401784),
         true,
         S.d("VzjxtPZNZLnsMwbWPWpOW6kVqqWU+SPHOA6cezl4ehJvV1q/zzsFYYfw0+ISkqw46mD+/kB0XAgClWQtR5+Y0lF8nr9PQyXncURxw30vcVkDA3P0nQLt4g==", 1658491450)
      );
   }

   public Property useBuildLimitProp() {
      return this.useBuildLimit;
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.history.clear();
      this.seen.clear();
      this.lit.clear();
      this.teamColour = null;
   }

   private static boolean spectating(C_40996800 var0) {
      return var0.m_13836848() || var0.f_77844715.f_77637162 && !var0.f_77844715.f_63336874;
   }

   private int lowY() {
      if (this.useBuildLimit.getBoolean()) {
         int[] var1 = Recovered_34.currentLimits();
         if (var1 != null) {
            return var1[0];
         }
      }

      return this.maxY.getInt();
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property maxYProp() {
      return this.maxY;
   }

   public Property inVoidCheckProp() {
      return this.inVoidCheck;
   }

   private static boolean overVoid(Minecraft var0, C_40996800 var1) {
      C_82690114 var2 = var1.m_41837471();
      int var3 = C_45510667.m_80489169(var2.f_87518512);
      int var4 = C_45510667.m_80489169(var2.f_89130367);
      int var5 = C_45510667.m_80489169(var2.f_85940458);
      int var6 = C_45510667.m_80489169(var2.f_24562106);
      int var7 = Math.min(C_45510667.m_80489169(var2.f_80314167) - 1, var0.f_26407825.m_98920689() - 1);

      for (int var8 = var3; var8 <= var4; var8++) {
         for (int var9 = var5; var9 <= var6; var9++) {
            int var10 = 0;

            for (int var11 = var7; var11 >= 0; var11--) {
               if (var0.f_26407825.m_77852500(new C_32594356(var8, var11, var9)).m_41958956().m_80029306() != C_89604096.f_74758574) {
                  if (++var10 > 1) {
                     return false;
                  }
               }
            }
         }
      }

      return true;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.lit.clear();
         Minecraft var2 = Minecraft.m_20213497();
         if (this.enabled.getBoolean() && var2.f_26407825 != null && var2.f_28396371 != null && Recovered_8.ownBedAlive() != null) {
            if (!spectating(var2.f_28396371)) {
               String var3 = Teams.ownColour(var2);
               if (var3 != null) {
                  this.teamColour = var3;
               }
            }

            int var17 = this.lowY();
            ArrayList var4 = new ArrayList();

            for (C_40996800 var6 : var2.f_26407825.f_51003174) {
               if (var6 != var2.f_28396371 && !var6.f_42219270 && this.onOurTeam(var2, var6) && !var6.m_13836848()) {
                  int var7 = var6.m_27036738();
                  var4.add(var7);
                  double[] var8 = this.history.get(var7);
                  if (var8 == null) {
                     var8 = new double[5];
                     this.history.put(var7, var8);
                  }

                  int var9 = this.seen.containsKey(var7) ? this.seen.get(var7) : 0;
                  var8[var9 % 5] = var6.f_31030949 - var6.f_90348373;
                  this.seen.put(var7, var9 + 1);
                  if (var9 + 1 >= 5 && !(var6.f_31030949 >= var17) && (!this.inVoidCheck.getBoolean() || overVoid(var2, var6))) {
                     double var10 = 0.0;

                     for (double var15 : var8) {
                        var10 += var15;
                     }

                     if (var10 / 5.0 > -0.15) {
                        this.lit.add(var7);
                     }
                  }
               }
            }

            Iterator var18 = this.history.keySet().iterator();

            while (var18.hasNext()) {
               Integer var19 = (Integer)var18.next();
               if (!var4.contains(var19)) {
                  var18.remove();
                  this.seen.remove(var19);
               }
            }
         } else {
            this.history.clear();
            this.seen.clear();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      if (!this.lit.isEmpty()) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_26407825 != null) {
            C_32232284 var3 = var2.m_64046137();
            float var4 = var1.partialTicks;

            for (Integer var6 : this.lit) {
               C_42232651 var7 = var2.f_26407825.m_99124674(var6);
               if (var7 instanceof C_40996800) {
                  double var8 = var7.f_09368719 + (var7.f_78826675 - var7.f_09368719) * var4;
                  double var10 = var7.f_93723721 + (var7.f_31030949 - var7.f_93723721) * var4;
                  double var12 = var7.f_84066837 + (var7.f_97691941 - var7.f_84066837) * var4;
                  int var14 = C_45510667.m_80489169(var8);
                  int var15 = C_45510667.m_80489169(var10);
                  int var16 = C_45510667.m_80489169(var12);
                  int var17 = teamColour(var2, (C_40996800)var7);
                  renderBeam(
                     var14 - var3.f_38088493, var15 - var3.f_85335818, var16 - var3.f_51446732, Math.max(1, var2.f_26407825.m_98920689() - var15), var4, var17
                  );
               }
            }
         }
      }
   }

   private boolean onOurTeam(Minecraft var1, C_40996800 var2) {
      if (this.teamColour == null) {
         return !spectating(var1.f_28396371) && Teams.isTeammate(var1, var2);
      }

      C_72624737 var3 = var2.m_00786958();
      return var3 != null && this.teamColour.equals(Teams.colourOf(var3));
   }

   private static int teamColour(Minecraft var0, C_40996800 var1) {
      try {
         C_72624737 var2 = var1.m_00786958();
         String var3 = var2 == null ? null : Teams.colourOf(var2);
         if (var3 != null) {
            return var0.f_21497584.m_66924653(var3.charAt(0));
         }
      } catch (Throwable var4) {
      }

      return 16777215;
   }

   private static void renderBeam(double var0, double var2, double var4, int var6, float var7, int var8) {
      Minecraft var9 = Minecraft.m_20213497();
      float var10 = (var8 >> 16 & 0xFF) / 255.0F;
      float var11 = (var8 >> 8 & 0xFF) / 255.0F;
      float var12 = (var8 & 0xFF) / 255.0F;
      boolean var13 = GlCache.lighting();
      boolean var14 = GlCache.cull();
      boolean var15 = GlCache.blend();
      boolean var16 = GL11.glIsEnabled(2912);
      C_96603444 var17 = C_96603444.m_23865043();
      C_93396801 var18 = var17.m_74061400();
      C_37925375.m_65380947(516, 0.1F);
      C_37925375.m_31619385();
      C_37925375.m_33736929();
      var9.m_65924382().m_69671809(BEAM);
      GL11.glTexParameterf(3553, 10242, 10497.0F);
      GL11.glTexParameterf(3553, 10243, 10497.0F);
      C_37925375.m_04437956();
      C_37925375.m_96682108();
      C_37925375.m_72824863();
      C_37925375.m_94091499(true);
      C_37925375.m_55656894(770, 1, 1, 0);
      double var19 = (float)var9.f_26407825.m_13949261() + var7;
      double var21 = -var19 * 0.2 - Math.floor(-var19 * 0.1);
      var21 -= Math.floor(var21);
      double var23 = var19 * 0.025 * -1.5;
      double var25 = 0.2;
      double var27 = 0.5 + Math.cos(var23 + (Math.PI * 3.0 / 4.0)) * var25;
      double var29 = 0.5 + Math.sin(var23 + (Math.PI * 3.0 / 4.0)) * var25;
      double var31 = 0.5 + Math.cos(var23 + (Math.PI / 4)) * var25;
      double var33 = 0.5 + Math.sin(var23 + (Math.PI / 4)) * var25;
      double var35 = 0.5 + Math.cos(var23 + (Math.PI * 5.0 / 4.0)) * var25;
      double var37 = 0.5 + Math.sin(var23 + (Math.PI * 5.0 / 4.0)) * var25;
      double var39 = 0.5 + Math.cos(var23 + (Math.PI * 7.0 / 4.0)) * var25;
      double var41 = 0.5 + Math.sin(var23 + (Math.PI * 7.0 / 4.0)) * var25;
      double var43 = -1.0 + var21;
      double var45 = var6 * (0.5 / var25) + var43;
      double var47 = var2 + var6;
      var18.m_90389466(7, C_90362304.f_70949019);
      quad(var18, var0 + var27, var4 + var29, var0 + var31, var4 + var33, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var39, var4 + var41, var0 + var35, var4 + var37, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var31, var4 + var33, var0 + var39, var4 + var41, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      quad(var18, var0 + var35, var4 + var37, var0 + var27, var4 + var29, var2, var47, var43, var45, var10, var11, var12, 1.0F);
      var17.m_70070273();
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_94091499(false);
      var45 = var6 + var43;
      var18.m_90389466(7, C_90362304.f_70949019);
      quad(var18, var0 + 0.2, var4 + 0.2, var0 + 0.8, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.8, var0 + 0.2, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.8, var4 + 0.2, var0 + 0.8, var4 + 0.8, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      quad(var18, var0 + 0.2, var4 + 0.8, var0 + 0.2, var4 + 0.2, var2, var47, var43, var45, var10, var11, var12, 0.125F);
      var17.m_70070273();
      C_37925375.m_94091499(true);
      C_37925375.m_55656894(770, 771, 1, 0);
      if (var13) {
         C_37925375.m_58735801();
      } else {
         C_37925375.m_04437956();
      }

      if (var14) {
         C_37925375.m_15324905();
      } else {
         C_37925375.m_96682108();
      }

      if (var15) {
         C_37925375.m_94088189();
      } else {
         C_37925375.m_72824863();
      }

      if (var16) {
         C_37925375.m_95177463();
      } else {
         C_37925375.m_31619385();
      }
   }

   private static void quad(
      C_93396801 var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      float var17,
      float var18,
      float var19,
      float var20
   ) {
      var0.m_07150154(var1, var11, var3).m_37170459(1.0, var15).m_01677209(var17, var18, var19, var20).m_27858740();
      var0.m_07150154(var1, var9, var3).m_37170459(1.0, var13).m_01677209(var17, var18, var19, var20).m_27858740();
      var0.m_07150154(var5, var9, var7).m_37170459(0.0, var13).m_01677209(var17, var18, var19, var20).m_27858740();
      var0.m_07150154(var5, var11, var7).m_37170459(0.0, var15).m_01677209(var17, var18, var19, var20).m_27858740();
   }
}
