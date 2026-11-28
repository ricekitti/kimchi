package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class Recovered_22 {
   public static final String CAT = S.d("4Kj2J9sj+0/om1E9Nns0SUXc", -1522785548);
   private static final int SPEED_TICKS = 3;
   private static Recovered_22 instance;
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

   public Recovered_22(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("BQ9jvMBhTqgGkeY980xkNbwr", -1574207473),
         S.d("XjH9UlJZiMOmjiuW5Js=", -375830240),
         false,
         S.d(
            "QxYrKTtzPrgfJy3R8bL5iHUgVZyGD+tgsgsjJQmocE51s3pQB3Xif2Kv78fAgV7dwyOZcSKALN+a0aJsLrLiS4V9y3yQgXUHvNgVB45xoiB/FZ8TqGjspgP/YCzmxEWeHHxtsfkMJ7P++cor",
            -355207781
         )
      );
      var1.getCategory(S.d("jZaoLYYBclDrUPj/HcCD6HCI", 1295420613)).remove(S.d("lat6I7TFtFIfhcEVbkNRz33+jk+x4w==", -1376741910));
      var1.getCategory(S.d("iP5SgSvefPSgbY+XWJO8kG3w", 1398239791)).remove(S.d("4/VtulDtMCHcgnw4IB0sZqu251/bwVMA", 837316597));
      this.facingAway = var1.get(
         S.d("UjErfT3FNyVEkS+tXfcg1Alz", 1901513433),
         S.d("y1tUrGn2+XYBfy9IaXJbFKvvyhNGjUUzSh0u74ipJvsRVHvKHzWhgXKq", 42685418),
         false,
         S.d("CK8QRAz2x0mp8VWMwKsB8dVs/Se6OimPRTwmQvesqT0FQtap5JiaHvExeEglkczUmVIGFX1C2Y6p95LY5yeFEurnpuHLqQw3PSKTxg==", -510824292)
      );
      this.facingAngle = var1.get(
         S.d("L5yPCwvQS/coutBLv/A6Ekm4", -804394988),
         S.d("H71DJ9AhzoMrtJCZvDnyltXQHwEg0iFeR+3yGBLQZu/MNw==", -1814234821),
         120,
         S.d(
            "hSjDSOr62U4i9le43DmtDdEh8Qm7yQgMDC8P1UnPWglYmcDSPmKuLWv2nsXh6OxUuzySRfLB/UdPHg+GGyV8imbv1xW9E7FUEDchW74VeRdScZr4GKu8+3oziQwk1Zuw2vs9xm0bFlIvXWEtykvZrQzbvys=",
            131806021
         ),
         30,
         180
      );
      this.runningAway = var1.get(
         S.d("B3ZruZRcKX5DnnCJjt2slF+H", 771918647),
         S.d("MvLWXYIUOkOLfF338A33iUdiVeKUv7PFGwTHY5lEuMkuOA++Y60613//MOw=", 1676326524),
         false,
         S.d("fN6rFmxf9d7r4sGFg37ab9crlshLNMNLYMbZ481glGqxOwzB/R5DRZKV80PwKB+CktXbEUXmVMIlyehO6RGPuUG5py9/O3CN19w=", -1708347256)
      );
      this.runningSpeed = var1.get(
         S.d("lULx+C/zTdzFDVEkO/4+w5DX", -361944169),
         S.d("pBj6OxjXW96iX/MFIyx9u8Uiv5iO4Z2xNt0hwohkKdvnBJa7", 601221884),
         0.15,
         S.d(
            "62GHP1GB+OzT0snvJtOVjgYpl1j8xEZ5+1425fEoz+tYzxT+vzzSObgUWtIl5tiWxuODJoMznEaEL6HrxLwkouJfoZv6WZMBTOIFsiyxVsBqTTP1ocsDa4TO6MPXn94PdF225cMMkFkRJXdApyrLN1lY",
            -522848944
         ),
         0.05,
         0.6
      );
      this.ignoreTeammates = var1.get(
         S.d("B7SrvkuToyzfUMCKcuLEVcw2", 1078142780),
         S.d("nNc9Gs0LBkxP7p/XKQxAGz9qqX7yOB661i/WCF2OJ3E=", 1530252513),
         true,
         S.d("+wQdi4j35oo00SUzO8oudkxliDO/cNSQxd4d2NW3wzyqeIyyuYP6wxDo", 1221281485)
      );
      this.hasKnockback = var1.get(
         S.d("y3plXlmTM62RnenCKzCczclg", 145773556),
         S.d("x+860PnxuXyEo6arDsFctqWcDKNEnp0dJRU=", 459187848),
         false,
         S.d("oF5xp6JqDxDuHKLabeqcxsurSb2CcXuXxTXk5el/Mr4v5ZuPdLyhmYt1hQOcZoblWKkRcyLbXiPCtW+20pd3ipv5/ymMvh8R", -1354467885)
      );
      this.voidSwitch = var1.get(
         S.d("r/bpYDvxGwJ64qWITc+rR/Lp", 1040848480),
         S.d("MzZKPb1TYvQ=", -1778122509),
         false,
         S.d(
            "Tq3U4Egt4i8aG+StyMrB2Ix/lb3Yq+jNfYbhhxWbZqNqP67tCVN075o0gLIiAkGhRvKlGo/DZnm0V9cYVNTX8psfeUG5yFh6OiiqzU0sHGpORNGb/T3DmrRW4O5Pu2M50fFMQXVU0QlcIdNqfFG5QPAAeW0RdV5lUS0P3rRDOsexrxeY6aWIFAYpLAhBhHBS16CKZWJUGh/yKE4aVozliyhW696EuPyHNSj+z7hl50IYB2LovFEX9wgiFAQNuaE7eIdSCQ==",
            -1947731864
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

   static float pullYaw(ave var0, wn var1) {
      double var2 = var0.h.s - var1.s;
      double var4 = var0.h.u - var1.u;
      return (float)Math.toDegrees(Math.atan2(-var2, var4));
   }

   static String whyNot(ave var0, wn var1) {
      Recovered_22 var2 = instance;
      if (var2 == null) {
         return S.d("ROdTDRh0", 1803364941);
      }

      if (var2.facingAway.getBoolean()) {
         float var3 = var2.lookAway(var0, var1);
         if (var3 < var2.facingAngle.getInt(120)) {
            return String.format(
               S.d("51SRlm4Cc9IkUxG1c3m5mO6UXw2KsCc1aohQqKxR3TiYxBta8sOZ+GPNGrObCUt7OoSTa6d4pf9FDN3X3TnLNAawrkyddqbX/U4yo4TDU/I=", 1856536698), var3
            );
         }
      }

      if (var2.runningAway.getBoolean()) {
         double var5 = var2.speedAway(var0, var1);
         if (var5 < var2.runningSpeed.getDouble(0.15)) {
            return String.format(
               S.d("hNVWsYGLa9zbZfjWa+2mL4sx+zLmTm1oXFBG7+NOF+3hmqBsgZSSW5Rh7a3NyIUO99pMrEPaFZ1kZx+PPmoIQ2oPAubqADhzqUFYH/Fi", 253677091), var5
            );
         }
      }

      return null;
   }

   private float lookAway(ave var1, wn var2) {
      double var3 = var1.h.s - var2.s;
      double var5 = var1.h.u - var2.u;
      float var7 = (float)Math.toDegrees(Math.atan2(-var3, var5));
      return Math.abs(ns.g(var2.aK - var7));
   }

   private double speedAway(ave var1, wn var2) {
      double[][] var3 = this.history.get(var2.F());
      Integer var4 = this.historyCount.get(var2.F());
      double var5;
      double var7;
      if (var3 != null && var4 != null && var4 >= 2) {
         int var9 = Math.min(var4, 4);
         double[] var10 = var3[3];
         double[] var11 = var3[4 - var9];
         var5 = (var10[0] - var11[0]) / (var9 - 1);
         var7 = (var10[1] - var11[1]) / (var9 - 1);
      } else {
         var5 = var2.s - var2.p;
         var7 = var2.u - var2.r;
      }

      double var15 = var2.s - var1.h.s;
      double var16 = var2.u - var1.h.u;
      double var13 = Math.hypot(var15, var16);
      return var13 < 1.0E-4 ? 0.0 : (var5 * var15 + var7 * var16) / var13;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.END) {
         if (this.enabled.getBoolean() && var2.h != null && var2.f != null) {
            HashMap var3 = new HashMap();

            for (wn var5 : var2.f.j) {
               if (var5 != var2.h && !(var5.h(var2.h) > 144.0)) {
                  int var6 = var5.F();
                  var3.put(var6, Boolean.TRUE);
                  double[][] var7 = this.history.get(var6);
                  if (var7 == null) {
                     var7 = new double[4][];
                     this.history.put(var6, var7);
                  }

                  System.arraycopy(var7, 1, var7, 0, 3);
                  var7[3] = new double[]{var5.s, var5.u};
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
