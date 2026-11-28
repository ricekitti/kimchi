package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public final class Recovered_21 {
   public static final String CAT = S.d("JIlhnwmDdqEw6GlLaRckN3Jr", -897208833);
   private static final int SPEED_TICKS = 3;
   private static Recovered_21 instance;
   private final Property enabled;
   private final Property facingAway;
   private final Property facingAngle;
   private final Property runningAway;
   private final Property runningSpeed;
   private final Property ignoreTeammates;
   private final Property hasKnockback;
   private final Property voidSwitch;
   private final Map<Integer, double[][]> history = new HashMap<>();
   private final Map<Integer, Integer> historyCount = new HashMap<>();

   public Recovered_21(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("TbwPSKfi20GsEFiVOhZc7DAc", -1062694369),
         S.d("1Vyun7jSVuKPePgBkLA=", -2062768796),
         false,
         S.d(
            "T/QmVdONchGikZBjv3s7VJWoBr2VDuLAUYjpvR1SFczmOLMaiewxZVDUqYffdMKAZoio+WA/oWL4XJR7B4kJPsiVbxELb1wQ6h+pcf+GXDiW6zyivE9mDwtrOAMrzR6nEH/IVW3oLz4Ijllk",
            540189839
         )
      );
      var1.getCategory(S.d("vyiHaDeSj/1ZM3+/RB7cHlBh", 2045923260)).remove(S.d("sdoaP2qrSff0WtdIK05eQ68Ln1SnXA==", 204319575));
      var1.getCategory(S.d("GluwJawWvVfmVWlKXAKauJmX", -501168452)).remove(S.d("hHTgHcAqISpEjYShGkrG5VC1LExS6V2I", 145096116));
      this.facingAway = var1.get(
         S.d("+1iwsefE55JCeWXOx8Qp3ihL", -1492737447),
         S.d("GAynY9E7ZAKd9pFFLZd3Dn2brTMtLPhthCHEKamdKmg1AuB1jPmETt0T", 1106549192),
         false,
         S.d("4ToNoPiYvvyB4qWZ35ygGDVHcB9q/l/8NnS5LkA1Y8qIvF9J17nRkBQApTbDeY8ulMmHVmy6FeXZRa3HyTR7I/bCO6aVPPNl1MdmSg==", 190181113)
      );
      this.facingAngle = var1.get(
         S.d("MoaANPGoc4o/Ko0viYdBzL52", -416703214),
         S.d("TCOpY1y9OYAXLH6/529qaEXf1r3LJwbfHiiSS3Pmk/UfRw==", 140210658),
         120,
         S.d(
            "zkgaOJYwMB2e5lfOBbr9MDeCmUKhsbxrSAnqQCRmcX382Ta+zRRSARil1P2yAZvQQERIeDEsVqm5tQKa52I45dPh4dNRtEGEZEtxOKc0FI+Gu24R5+UjqLCdoNnZXrDQtlzH2vCXQojiml1T90lcIh9f5mk=",
            -1509428834
         ),
         30,
         180
      );
      this.runningAway = var1.get(
         S.d("EneuMwwMiFcqUbBbeXn2+r5y", 1658977594),
         S.d("6CA0JE4eI6/VdcqATewriBghHtszxr78sMskdz6yvEHmzhQjZUI1l0yuIAQ=", -1224770644),
         false,
         S.d("vHRRzQxZRDWbgoomaRj0zCQ9bPyvG3t3YJedQpCGqm+oePAHQFyIwWBsp+jJNflIWLJxFwPxh4z68L55F6rvhfQmsfl3sMlCn6Y=", 486799914)
      );
      this.runningSpeed = var1.get(
         S.d("uLcxGgVa3mYEiBSknIEZAsKe", -2014421064),
         S.d("o9GG3KwrBmscqdEJMwXTwP2y+SAnHbn/b2jPbF1ou5HBXu8j", 44975838),
         0.15,
         S.d(
            "Yu3NoxdlnQVW0z4YlxJVQ7EgFM0AqgerW62KeI/obgMUuHElkvekXxlFUBrILDO/TsJohLfukdQhoXoys+aClpi6QbS6hQUF4bpIEC39O0E1YL+Lk/kJPVzKWM4dUuzYAnA3JaNC90CkViOnjpKOJSyd",
            48152305
         ),
         0.05,
         0.6
      );
      this.ignoreTeammates = var1.get(
         S.d("4DhIsbLmg68Cq7pc/Y/PoBDF", -1878691976),
         S.d("KqaGk1dla59wXcn25g0K02q/97jiTvg844Vrjh2Jp48=", -799926098),
         true,
         S.d("/UVKoXiOynXdzeiPmzzHQRPJMLOmYklFc1x14uEfAIWl5lJf8QWOfnuN", 1242526774)
      );
      this.hasKnockback = var1.get(
         S.d("HL4cekYAy4WJDxDit9OWRFUo", -92903071),
         S.d("Kl8RQQqV/icduaKAOKimg76woUPOmbvBAps=", -622883754),
         false,
         S.d("b/oB0Mw5nCyo3ilqSM0zkU6qPudML4jb7FOxd5HKMe1VnzeItVfR15ReWf18jqFNb6Dzu+DEkERr9F7z083TmypF1+YrhD5F", 2080486420)
      );
      this.voidSwitch = var1.get(
         S.d("fkTQrpjiPJdthKIKjI/Cy7BT", 483521659),
         S.d("7HScxN+rci4=", -136842890),
         false,
         S.d(
            "YJ2JnJUk8E+4VujLNt9YVAn5L8Zr+7v9+3Ju136ruRhPCUOqZ3Ms8akOqswhsXsBVioVDPB2XFQw7Cv68rEmBHXsPOUYwHQOS6F8LfxHAIxQ963K3qzUwcbXAPL2cZwBHBZPjFaDQeqxzsFxmKal9WOkWnn/4/KHqpbq64olo0LbUrZZGCk8gLifwm7cwS/MZp/XFqNiZXa1j8JySp6wYhy6bHqGQPUerxk//dVwuVR8IbTfYRHVujs2WQxTe7CFjQgqgA==",
            -1448105816
         )
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property facingAwayProp() {
      return this.facingAway;
   }

   public Property facingAngleProp() {
      return this.facingAngle;
   }

   public Property runningAwayProp() {
      return this.runningAway;
   }

   public Property runningSpeedProp() {
      return this.runningSpeed;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property hasKnockbackProp() {
      return this.hasKnockback;
   }

   public Property voidProp() {
      return this.voidSwitch;
   }

   static boolean voidOn() {
      return instance != null && instance.voidSwitch.getBoolean();
   }

   static boolean isEnabled() {
      return instance != null && instance.enabled.getBoolean();
   }

   static boolean ignoresTeammates() {
      return instance == null || instance.ignoreTeammates.getBoolean();
   }

   static boolean needsKnockbackItem() {
      return instance != null && instance.hasKnockback.getBoolean();
   }

   static float pullYaw(Minecraft var0, EntityPlayer var1) {
      double var2 = var0.field_71439_g.field_70165_t - var1.field_70165_t;
      double var4 = var0.field_71439_g.field_70161_v - var1.field_70161_v;
      return (float)Math.toDegrees(Math.atan2(-var2, var4));
   }

   static String whyNot(Minecraft var0, EntityPlayer var1) {
      Recovered_21 var2 = instance;
      if (var2 == null) {
         return S.d("zgA3+Ahu", 1678571520);
      }

      if (var2.facingAway.getBoolean()) {
         float var3 = var2.lookAway(var0, var1);
         if (var3 < var2.facingAngle.getInt(120)) {
            return String.format(
               S.d("cbP7XYwf47dTnVnJpqA9iymavN0Y9qUTIsw2VoYT9vB3iSehNAYnqThOMBuU1qwm0foW1XfWGhMPzzeQ48kWJOptuwDU+Shs9uuk97hPgIU=", 201669890), var3
            );
         }
      }

      if (var2.runningAway.getBoolean()) {
         double var5 = var2.speedAway(var0, var1);
         if (var5 < var2.runningSpeed.getDouble(0.15)) {
            return String.format(
               S.d("TXv+SjWmwGgWE0Un7WQxYjIGxwz3joPv7fyB6spAD9JmwN5UsQ8SfVWUiLWcjmw4TkbxkKvM36wLySd5pImQJMUu7byRSY2s4Qq1eqjN", -726015295), var5
            );
         }
      }

      return null;
   }

   private float lookAway(Minecraft var1, EntityPlayer var2) {
      double var3 = var1.field_71439_g.field_70165_t - var2.field_70165_t;
      double var5 = var1.field_71439_g.field_70161_v - var2.field_70161_v;
      float var7 = (float)Math.toDegrees(Math.atan2(-var3, var5));
      return Math.abs(MathHelper.func_76142_g(var2.field_70759_as - var7));
   }

   private double speedAway(Minecraft var1, EntityPlayer var2) {
      double[][] var3 = this.history.get(var2.func_145782_y());
      Integer var4 = this.historyCount.get(var2.func_145782_y());
      double var5;
      double var7;
      if (var3 != null && var4 != null && var4 >= 2) {
         int var9 = Math.min(var4, 4);
         double[] var10 = var3[3];
         double[] var11 = var3[4 - var9];
         var5 = (var10[0] - var11[0]) / (var9 - 1);
         var7 = (var10[1] - var11[1]) / (var9 - 1);
      } else {
         var5 = var2.field_70165_t - var2.field_70169_q;
         var7 = var2.field_70161_v - var2.field_70166_s;
      }

      double var15 = var2.field_70165_t - var1.field_71439_g.field_70165_t;
      double var16 = var2.field_70161_v - var1.field_71439_g.field_70161_v;
      double var13 = Math.hypot(var15, var16);
      return var13 < 1.0E-4 ? 0.0 : (var5 * var15 + var7 * var16) / var13;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END) {
         if (this.enabled.getBoolean() && var2.field_71439_g != null && var2.field_71441_e != null) {
            HashMap var3 = new HashMap();

            for (EntityPlayer var5 : var2.field_71441_e.field_73010_i) {
               if (var5 != var2.field_71439_g && !(var5.func_70068_e(var2.field_71439_g) > 144.0)) {
                  int var6 = var5.func_145782_y();
                  var3.put(var6, Boolean.TRUE);
                  double[][] var7 = this.history.get(var6);
                  if (var7 == null) {
                     var7 = new double[4][];
                     this.history.put(var6, var7);
                  }

                  System.arraycopy(var7, 1, var7, 0, 3);
                  var7[3] = new double[]{var5.field_70165_t, var5.field_70161_v};
                  Integer var8 = this.historyCount.get(var6);
                  this.historyCount.put(var6, var8 == null ? 1 : var8 + 1);
               }
            }

            Iterator var9 = this.history.keySet().iterator();

            while (var9.hasNext()) {
               Integer var10 = (Integer)var9.next();
               if (!var3.containsKey(var10)) {
                  var9.remove();
                  this.historyCount.remove(var10);
               }
            }
         } else {
            this.history.clear();
            this.historyCount.clear();
         }
      }
   }
}
