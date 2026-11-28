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
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;

public final class Recovered_20 {
   public static final String CAT = S.d("IGotB8aPsg4Ox0tRRmxMdx9t", 538727751);
   private static final int SPEED_TICKS = 3;
   private static Recovered_20 instance;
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

   public Recovered_20(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("xdtLbAPbY/0/VqyPYhE3m6LG", -231659532),
         S.d("iN5FkipaOZFSphaeTxQ=", -433707074),
         false,
         S.d(
            "XxIi5YW/dw8VWTF+yIChSnB8xECiwcAbdEUKr2OFMc9N/QNl6hPEfkWRyJ6ZdUjFijAdXD/umsJWzvTElKLaT3owo+acG/vgt6l9gy5/zVcNK/hX4VYHcP+B8oaGovJ1SNHbMuOcCRLiOTiA",
            -1153769821
         )
      );
      var1.getCategory(S.d("PwAmoqWuOUFYH/EmLlQUjRsI", -1595601998)).remove(S.d("fVlrG0VgWzel3q8LVLHWo6giAm5Wmw==", 1043013211));
      var1.getCategory(S.d("0A0Q8mxNVGqrY+bTX+2EOs4y", 866871122)).remove(S.d("6BkdGEI2v+BW7bBtsXRCKizNqdUMlpka", 232709233));
      this.facingAway = var1.get(
         S.d("O8wNmVPYk3RKZbia24kYIYHj", 963465343),
         S.d("MlK96lo8kbNwnHJCPgDBWdYHgRsiyCitfb80CV5MFU3DaOdnPtMZ3qX/", -1491334616),
         false,
         S.d("JPzXlYxlHLeNrKOEDQxpDUTqoFPwfVrWLuxXI0SIC2nMjWuvDHLiW0jlbWT3bjFU/U9E4Skyxl8iEsTLZA0gzZRVHq8mji8Ksn3wwA==", -569656279)
      );
      this.facingAngle = var1.get(
         S.d("h5NRrEFACjE417OV76tyyX+Y", -1696032846),
         S.d("PQG/GrQlExWHa3iRXHMP5mF5uNXnUhhHdKWCIIO4c6p9ew==", -1713298871),
         120,
         S.d(
            "fTpmfmREBdxEr82ITY4JjizIi2zUGtFbuFBKWzWmIiqcZT5cwCWvxSlAgyszPJd6PjL3AzjP/f0R90xljvq2WtZ+c3LgdFMYc4CWy44vfFvwDMVJAYAYfX+S4os/HozvRG5uG/Px1A9tU8yUm1fdZBS0qgw=",
            -776667497
         ),
         30,
         180
      );
      this.runningAway = var1.get(
         S.d("8bKn5bJFfbEicVl6Nz1xY9pu", 2131015885),
         S.d("Oh8CY3czLw9U+Vz7fdunZ4dfVvN/LrjfuoGcHrhf8oKZjuewzUjFuzelNDo=", -1779250799),
         false,
         S.d("D6Z3kxpwym9BCFrQctLq3EMrKSVptnlRQlISVFDFD0yBSX1MzXgHftm0Z8pg12EpLBsUq8A7Z+aAnHTKJG8kfH//a6ebMmhY4+k=", 104236129)
      );
      this.runningSpeed = var1.get(
         S.d("qYvgaGr1JXFVD+qjRyor038Y", 1715282012),
         S.d("0wh2yDjanoE8678xZO7sf9GOlnU8NEhSUxRy/vMRbfPuMxv4", -1387894404),
         0.15,
         S.d(
            "AF4D82XQce9rIJQcLhx6j1XPe4ExQUwdraLDe89PUlo1rkZlbqXjnWhhoNMsgRAPsxVwv03B5KJOYjApN+DtKTGTr8/mshK2dAbx9PqQ4y6Ym+2lS6csmkkXfuvJ4LstWb3VusaMIjgV1svjjotLOZMw",
            -1578366964
         ),
         0.05,
         0.6
      );
      this.ignoreTeammates = var1.get(
         S.d("5afJ3KM+dA6+ujN4aEx6Ep1p", -1496292066),
         S.d("36NjDcZj/x3VdmXj9XBFqBpiTALQuTNYQDQFT0Li7Ok=", -1596367641),
         true,
         S.d("nC3jmgCoU1peX+KBpjz+c4Mz8ocTwjpPbdmTLpgbi9ZxTSzpvnlCDatq", -1001163749)
      );
      this.hasKnockback = var1.get(
         S.d("ADmPCv/Vx+PTV12O+fNyuBd/", 1428789463),
         S.d("eQ3jORij+gkn8q71gDH8YBhC2wVz7B9u02Q=", -802471697),
         false,
         S.d("6+QBAin5BSlD2oXFsyfC1BXDZjNiswy/Y7lklBPiGub0QK5NCdBwAqsNWFGrB7F1pWn6q7ueyivB/5hdG4kho1wO4Vbu8Bnt", -1627270678)
      );
      this.voidSwitch = var1.get(
         S.d("MAmzcFG5Iyz3Ws99WROqBLKR", 1076806506),
         S.d("vCNWAjzelKA=", 907677312),
         false,
         S.d(
            "Bx2x2xsuI89l1nQ2FRZcVpBGFtEKk1UY3hcnW0X6mbBdOOy2ZLFtkTVFrxp0EbpiK4xawUCeuUFgIw05hggoUHEXjU/rnBZjoz3Ou9VrpuQVPh0pv9spgnyKWAmgXXy4L95ICHzanJYWaDceAE3YxY/Psk80CCKav9YqFAAHH7wr3ZpqLNg8rfloiEe1ztsxX5crJ0uBPgS3wfri+Z7vOioDdESN1/LswnQjGNm8WOq1yR4UkCPwV+vaW6YF36uP/+hrjw==",
            692609715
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

   static float pullYaw(Minecraft var0, C_40996800 var1) {
      double var2 = var0.f_28396371.f_78826675 - var1.f_78826675;
      double var4 = var0.f_28396371.f_97691941 - var1.f_97691941;
      return (float)Math.toDegrees(Math.atan2(-var2, var4));
   }

   static String whyNot(Minecraft var0, C_40996800 var1) {
      Recovered_20 var2 = instance;
      if (var2 == null) {
         return S.d("gcAB09VV", 1013426455);
      }

      if (var2.facingAway.getBoolean()) {
         float var3 = var2.lookAway(var0, var1);
         if (var3 < var2.facingAngle.getInt(120)) {
            return String.format(
               S.d("upeHszta4dCduQoSHTWIKFUre4uoiYE+gvHe1H4ScUounC5QzKisgyox4SCv964TNblh1pi/EmkNbu9/3CmMk7pxlvAz1GyOYMBSnTamSHc=", -547606152), var3
            );
         }
      }

      if (var2.runningAway.getBoolean()) {
         double var5 = var2.speedAway(var0, var1);
         if (var5 < var2.runningSpeed.getDouble(0.15)) {
            return String.format(
               S.d("N5j3p5IMAM0pW4Q+KXtxORu7tuCeGh4ga8W1L535jrzlHUdbQN4rpwQwEmNjDqY0ryyRnguQC+nAzYXPYcs5BAAZnVwueKaUBJ64MXnr", -1985866797), var5
            );
         }
      }

      return null;
   }

   private float lookAway(Minecraft var1, C_40996800 var2) {
      double var3 = var1.f_28396371.f_78826675 - var2.f_78826675;
      double var5 = var1.f_28396371.f_97691941 - var2.f_97691941;
      float var7 = (float)Math.toDegrees(Math.atan2(-var3, var5));
      return Math.abs(C_45510667.m_83449261(var2.f_50412996 - var7));
   }

   private double speedAway(Minecraft var1, C_40996800 var2) {
      double[][] var3 = this.history.get(var2.m_27036738());
      Integer var4 = this.historyCount.get(var2.m_27036738());
      double var5;
      double var7;
      if (var3 != null && var4 != null && var4 >= 2) {
         int var9 = Math.min(var4, 4);
         double[] var10 = var3[3];
         double[] var11 = var3[4 - var9];
         var5 = (var10[0] - var11[0]) / (var9 - 1);
         var7 = (var10[1] - var11[1]) / (var9 - 1);
      } else {
         var5 = var2.f_78826675 - var2.f_59999765;
         var7 = var2.f_97691941 - var2.f_88346412;
      }

      double var15 = var2.f_78826675 - var1.f_28396371.f_78826675;
      double var16 = var2.f_97691941 - var1.f_28396371.f_97691941;
      double var13 = Math.hypot(var15, var16);
      return var13 < 1.0E-4 ? 0.0 : (var5 * var15 + var7 * var16) / var13;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END) {
         if (this.enabled.getBoolean() && var2.f_28396371 != null && var2.f_26407825 != null) {
            HashMap var3 = new HashMap();

            for (C_40996800 var5 : var2.f_26407825.f_51003174) {
               if (var5 != var2.f_28396371 && !(var5.m_10588239(var2.f_28396371) > 144.0)) {
                  int var6 = var5.m_27036738();
                  var3.put(var6, Boolean.TRUE);
                  double[][] var7 = this.history.get(var6);
                  if (var7 == null) {
                     var7 = new double[4][];
                     this.history.put(var6, var7);
                  }

                  System.arraycopy(var7, 1, var7, 0, 3);
                  var7[3] = new double[]{var5.f_78826675, var5.f_97691941};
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
