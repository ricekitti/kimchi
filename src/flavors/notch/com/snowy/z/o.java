package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.opengl.GL11;

public final class o {
   public static final String CAT = S.d("EBFojKV00oAFcGCI35vWtAUaw8g4Y3bB", 106906634);
   private static final int HIT_NONE = 0;
   private static final int HIT_ENTITY = 1;
   private static final int HIT_WALL = 2;
   private static final int HIT_GROUND = 3;
   private static final int FIREBALL = 0;
   private static final int PEARL = 1;
   private static final int ARROW = 2;
   private static final int EGG = 3;
   private static final int SNOWBALL = 4;
   private static final int POTION = 5;
   private static final int[] KIND_COLOURS = new int[]{-38339, -4956929, -1, -1, -1, -37930};
   private static final double ENTITY_EXPANSION = 0.3;
   private final Property enabled;
   private final Property fireballs;
   private final Property pearls;
   private final Property arrows;
   private final Property eggs;
   private final Property snowballs;
   private final Property thickness;
   private final Property entityLanding;
   private final Property wallLanding;
   private final Property groundLanding;
   private final Property landingPoint;
   private final Property collisionTimer;
   private final Property pathOpacity;
   private final Property explosion;
   private final Property explosionSize;
   private final Property explosionOpacity;
   private final Property heldItem;
   private final Map<pk, o.Path> paths = new IdentityHashMap<>();
   private o.Path heldPath;
   private boolean heldKnown;
   private long heldAt;
   private float heldYaw;
   private float heldPitch;
   private double heldX;
   private double heldY;
   private double heldZ;
   private zx heldStack;
   private int heldUse;

   public o(Configuration var1) {
      this.enabled = var1.get(
         S.d("Tgj7Kw0/yFfwABwtcbqC9iT43Wql5qQO", -1002846130),
         S.d("0NhTZ7HkBJqa7KVcymA=", 1027185031),
         false,
         S.d("4eYNGo/YkL91LgUdkJ8bnA65ldDqKlRZCoCJzFlRtS89aaSNq7yTB86xncH1Y+MHxTw4GMBDhK2ZXVOTeiYBNbN85/A2cydp7iDRQLVJIhjx/yzh9Zw36oAHijM68A==", -1990120477)
      );
      this.fireballs = var1.get(
         S.d("2E8NeEc8VViK2VjLyBv3gfqx5c4rXpJs", -1126438803),
         S.d("fdG1WZdzPatQw+SOchKJjmuWjpyesQwrQJt8wLQqACs=", -78205715),
         true,
         S.d("yOhWKarmxIkfBC6lGWFHBd+E00WDlSRnY8UL/5bCXN8=", 491857951)
      );
      this.pearls = var1.get(
         S.d("L63tAdyjRpiMwGUllOpUnBTscZ7gFork", 346584701),
         S.d("00//E5MrfzpWyLuVNlNJqug5AHfkuQ0mN5mglDqJ6FVKYql4HL0=", 1887833358),
         true,
         S.d("mIy/8CrnBqrzPVXUhvxyHe3HQrs0bEHqTVOotzZyezsUwhS75CQ=", -1998211618)
      );
      this.arrows = var1.get(
         S.d("OS5YDvDNFHIieU7W/hbzK9m03GPKmbcl", 1374886621),
         S.d("R8/fxx8yX8Ez1Z9Ux2iZ+SZ2b4VwqdW5DFI=", 1130329388),
         true,
         S.d("TP5CjYbq1BbbkrYd8U10e7iUQhutYU4MPzQ=", -1906020235)
      );
      this.eggs = var1.get(
         S.d("4AhV8X/FRQ3ilK6LjRI8vERN5/SwGl2I", 1986512801),
         S.d("iWAE8x3k8Jx0/Fl0JoYZ2bj2BhDeMQ==", -2108621661),
         true,
         S.d("yPtc6Q7wVnL2jwu33nEjSEhQ/M0edg==", -588096667)
      );
      this.snowballs = var1.get(
         S.d("R8xvabrBdy1PhiyLdPuoeRyFuTv9Tvtw", -285644326),
         S.d("Acy5H4jY6gnocpXp80Dklg9KJDRwF2fjq21d8BNQiXc=", -226619223),
         true,
         S.d("nhDfDqYmh8IjTlpVcT/wLsIYYzrrgLwgb7GtQ27NAj4=", 1668826836)
      );

      for (String var5 : new String[]{
         S.d("C87KQ/1sG04+RanEwfr55UQ7", -1635304372),
         S.d("pjuq7nYSbVqVzg==", -1710941402),
         S.d("BBF7ININ3YFdqIERjYvZmEYVazlF+R0Ee9vlYw==", -1642378141),
         S.d("gP3Hbugi2vwK+TULdaZB3Kk+pm1rNzeRgnobZQ==", 405897733),
         S.d("MZONN8VpASlhNQPxirHYA6Z72fD4kfdG", -1034899625),
         S.d("avGRO+wATx3UeBeGr8sPwTAxUdDS9LC6XPmgIA==", -1546591543),
         S.d("xjVA3ScHsmk+cmcoqrG8kxf9PY3WKLc0/U8=", 1431810679),
         S.d("O1lgx5GPQxmAXLJcpnXn+lVL5wtF4lw6YtJwBD+s", -1494991372),
         S.d("duy0vzBsY2kAZCkH9Bx1l7c3DKwKPQ==", 794008369),
         S.d("jiFZoo2/62J/IhhZx/A7OLv9zLoSIRc6VUQzLoXg2vjNSFaCrCrE3A==", -86010166),
         S.d("VsXEvgQLExO7xyd7QZlAJmYIJGZgH77WZrDGA22RVlB5fw==", -419555763),
         S.d("+zTpq0936mcIvmkytE/maBEtFYJa49CvrSRxzFpdVHtg0g==", 1890456760),
         S.d("kTIOLg9HWsRDg2Q8VUp4fky7vRFjIn6vtcYItu5n", -419149088),
         S.d("DGrsPGPvyACLmqz3gQruaPwFiQH9zV/caxb5sGdbitwhWleK2FtOzQ==", -369238754),
         S.d("UC3rf8AA8QtSmYtz419gbBpFQwmrTuPv6NINrTJ89OZdSjkX", 1783429842)
      }) {
         var1.getCategory(S.d("sLs3oXjZ+1TzdKZtXibGOpAZkKTpvyPO", 1560948026)).remove(var5);
      }

      this.thickness = var1.get(
         S.d("E4gn+OPU6P2QVOYmOt1ZD165KpYhXAc/", -172150487),
         S.d("Wf8Peum+SKVapkcpagaIWb1fXqI=", 110048574),
         2.0,
         S.d("f1hb6ih24mI7douhoYfE9YLwk4QVdMaLNjs87EMn", 416194171),
         1.0,
         5.0
      );
      this.entityLanding = var1.get(
         S.d("Xvugm4nYcGsAcXY+He87MzVHBhrNPVFa", 1095364835),
         S.d("Jdp6er9bhyYKzDSK28Jd+aUGuKefA9Ue+/Y=", -1907098062),
         S.d("CKeoylGCe+MR18gQLsc=", 195659507),
         S.d("YxUxjz19cDa+MBaDD41P9wQ2XBteHNuvvn0uoP3PT+6GHLW/VCdrEZ/MS07mG6DyDISBZR2Ea+DOSIje2/I9hA==", -556317815)
      );
      this.wallLanding = var1.get(
         S.d("5E4vGbsq9xXlhAmbIl2g2N+FzTu95Qyv", 1912006806),
         S.d("NgoAlua9QDFf2vkLgG0V4bRkBvPrLA==", 641198953),
         S.d("IY79nW5MRA5N2mi069I=", -1185265037),
         S.d("yePGuN/kdXK+wecff8P3zUU089OtLJR0tOfZeyyosFxCz1LbnfGWlGkw+ELAR8d7W2iGVNFnYzkAeqCW", -664192881)
      );
      this.groundLanding = var1.get(
         S.d("vwLze6MLUPwxtKEu5Wc5bRKMQA3VVzRi", 557905120),
         S.d("oEI99alYL13TRVYpvUYpf0gYVDexaUGUo51TBGSN", -1731305052),
         S.d("6aqGYD+hbJBA5ljsH+Q=", -2121425487),
         S.d("qlld6MugDQS3XF3yNWBhlWQc+BxKpbSilvEIWwe4QdKz8Ml+wBhaRrD+ZJ/5DV7kL5V1X59G6OW/PlHdVLdZ3oeHNoI=", 238183729)
      );
      this.landingPoint = var1.get(
         S.d("LjXng+IAl2Baa4aiZUYVLzehAFQib+dl", 1612404078),
         S.d("n6gaAoK/tft77GOKNxJFZYXR1zeuReWv", 745627017),
         true,
         S.d("DO4vIlwcH1fidBDDTJBuvFtzFXwqjx4TaC8G0PGwRVjts/1cHBuLF4Vu", 2059459313)
      );
      this.collisionTimer = var1.get(
         S.d("2nzBnyay41JDNBGVkWKmj5PTpuAeBShY", 1733254957),
         S.d("FEobha5u1nlX1Xike/zg4Jb28R0MXLyBqsl52Q==", 719205311),
         true,
         S.d("H8b9+CEORzlNx1kZsMJ4ZL8FXmqkGOWqTS2WLqCDj8sEIbQx2U3mwzmIbDmUvN26bUJ2sFuP", 197473840)
      );
      this.pathOpacity = var1.get(
         S.d("7cqL0UOYf3/zVtrkYjCCQekYZqBodbp5", 1898939546),
         S.d("kXmpWyi7WySTdmMX+lS593l8Z6yvCWFw", -1799599201),
         100,
         S.d("VFxuf0MOGZOTcX0pmLcPJ33bf0uxF4wnG0KvT+B67wc90w==", -1251367655),
         0,
         100
      );
      this.explosion = var1.get(
         S.d("ilc4DUKFj4+86e/7wNYSYXN5h12w6WNq", -1991136762),
         S.d("aT8KPiui8kfjvkhsbhLZKf6zcfCConaVGoJ1+fK05bk=", -893216177),
         true,
         S.d("4U6n/m5yvsp3aDzdlDppZ+k2eVH7/EGqVPWg8GB+PA086hgt3jJdEpjp9uxIVcZEOcmohbKX/YeEyS9oevs6KQsZ0eA2cFWM", -350482304)
      );
      this.explosionSize = var1.get(
         S.d("DzQiQ9HdyBp97prgxM/GIJYqZ9YX2MJs", 958552001),
         S.d("CVGkc8HJd+prdfbA6VL6+FY21BAqPu+4ohV8eQ==", -1683728908),
         3.0,
         S.d("dVcmMir100JfGil0/F5RXA/IfRYacOF1TKSXQrypkKlvgr3tPRptdkHH76I/EN002w5TE8iOOCMoADDXr32epw==", 1710730048),
         1.0,
         8.0
      );
      this.explosionOpacity = var1.get(
         S.d("iovyQhA6jP7ioCtFwmyA+x22EdK68fFM", -1560110481),
         S.d("+ag/vub2WSMOEQl+ygFyISPe7oCIOO66Wb2S1DyCv1w41w==", 1475305317),
         30,
         S.d("Eqjb51UPkiP2YOWwQ27Nsz22EYQCKfrju4ZbaxVQl1Fa3i/21b1GTt4ehAk=", 469826239),
         0,
         100
      );
      this.heldItem = var1.get(
         S.d("neTRJDF3TbwmleRLS15aBpbWPbMcQmVZ", 1500920252),
         S.d("CHW+TkTLXmMucCmQrMe5Fiuv", -948487500),
         true,
         S.d("IgXRa5LAlSCaD/D9mzKlsFbyLcDC8TYlQ49P9k5U5u1q2UGV8eaBhqGsh7R3YG+uIk09/ZiPIFIRKm+m+1/FVLVGbuq0s5tsyDFEfsR7yT/Z+m1nKaHxZIMIBhXCEkko", -303835939)
      );
   }

   public Property heldItemProp() {
      return this.heldItem;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property pearlsProp() {
      return this.pearls;
   }

   public Property arrowsProp() {
      return this.arrows;
   }

   public Property eggsProp() {
      return this.eggs;
   }

   public Property snowballsProp() {
      return this.snowballs;
   }

   public Property thicknessProp() {
      return this.thickness;
   }

   public Property entityLandingProp() {
      return this.entityLanding;
   }

   public Property wallLandingProp() {
      return this.wallLanding;
   }

   public Property groundLandingProp() {
      return this.groundLanding;
   }

   public Property landingPointProp() {
      return this.landingPoint;
   }

   public Property collisionTimerProp() {
      return this.collisionTimer;
   }

   public Property pathOpacityProp() {
      return this.pathOpacity;
   }

   public Property explosionProp() {
      return this.explosion;
   }

   public Property explosionSizeProp() {
      return this.explosionSize;
   }

   public Property explosionOpacityProp() {
      return this.explosionOpacity;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         this.paths.clear();
         ave var2 = ave.A();
         if (this.enabled.getBoolean() && var2.f != null && var2.h != null) {
            for (pk var4 : var2.f.f) {
               if (!var4.I) {
                  o.Path var5 = null;
                  if (var4 instanceof ws) {
                     if (this.fireballs.getBoolean()) {
                        var5 = this.fireball(var2, (ws)var4);
                     }
                  } else if (var4 instanceof wq) {
                     if (this.arrows.getBoolean() && flying(var4)) {
                        var5 = this.falling(var2, var4, ((wq)var4).c, 0.99, 0.6, 0.05, 200);
                     }
                  } else if (var4 instanceof xa
                     ? this.pearls.getBoolean()
                     : (var4 instanceof wz ? this.eggs.getBoolean() : var4 instanceof wx && this.snowballs.getBoolean())) {
                     var5 = this.falling(var2, var4, ((wy)var4).n(), 0.99, 0.8, 0.03, 200);
                     var5.kind = var4 instanceof xa ? 1 : (var4 instanceof wz ? 3 : 4);
                  }

                  if (var5 != null && var5.points.size() >= 2) {
                     this.paths.put(var4, var5);
                  }
               }
            }
         }
      }
   }

   private static boolean flying(pk var0) {
      return var0.W < 2 || var0.s != var0.p || var0.t != var0.q || var0.u != var0.r;
   }

   private o.Path falling(ave var1, pk var2, pk var3, double var4, double var6, double var8, int var10) {
      o.Path var11 = new o.Path();
      double var12 = var2.s;
      double var14 = var2.t;
      double var16 = var2.u;
      double var18 = var2.v;
      double var20 = var2.w;
      double var22 = var2.x;
      int var24 = var2.W;
      var11.points.add(new aui(var12, var14, var16));

      for (int var25 = 0; var25 < var10; var25++) {
         aui var26 = new aui(var12, var14, var16);
         aui var27 = new aui(var12 + var18, var14 + var20, var16 + var22);
         if (step(var1, var2, var3, var24, 5, var26, var27, 0.0, var11, var25)) {
            return var11;
         }

         var12 += var18;
         var14 += var20;
         var16 += var22;
         var11.points.add(new aui(var12, var14, var16));
         boolean var28 = var1.f.p(new cj(var12, var14, var16)).c().t() == arm.h;
         double var29 = var28 ? var6 : var4;
         var18 *= var29;
         var20 = var20 * var29 - var8;
         var22 *= var29;
         var24++;
         if (var14 < -64.0) {
            break;
         }
      }

      var11.ticks = var10;
      return var11;
   }

   private o.Path held(ave var1, float var2) {
      bew var3 = var1.h;
      zx var4 = var3.bA();
      if (var4 == null) {
         return null;
      }

      zw var5 = var4.b();
      float var6 = var3.A + (var3.y - var3.A) * var2;
      float var7 = var3.B + (var3.z - var3.B) * var2;
      double var12 = 0.8;
      float var14 = 0.0F;
      double var8;
      double var10;
      int var15;
      if (var5 instanceof yt) {
         if (!var3.bS()) {
            return null;
         }

         float var16 = (var4.l() - var3.bR()) / 20.0F;
         var16 = (var16 * var16 + var16 * 2.0F) / 3.0F;
         if (var16 < 0.1F) {
            return null;
         }

         var8 = Math.min(1.0F, var16) * 3.0;
         var10 = 0.05;
         var12 = 0.6;
         var15 = 2;
      } else if (!(var5 instanceof zk) && !(var5 instanceof aaw) && !(var5 instanceof zg)) {
         if (!(var5 instanceof aai) || !aai.f(var4.i())) {
            return null;
         }

         var8 = 0.5;
         var10 = 0.05;
         var14 = -20.0F;
         var15 = 5;
      } else {
         var8 = 1.5;
         var10 = 0.03;
         var15 = var5 instanceof zk ? 1 : (var5 instanceof zg ? 3 : 4);
      }

      double var39 = var3.P + (var3.s - var3.P) * var2 - ns.b(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var18 = var3.Q + (var3.t - var3.Q) * var2 + var3.aS() - 0.1;
      double var20 = var3.R + (var3.u - var3.R) * var2 - ns.a(var6 / 180.0F * (float) Math.PI) * 0.16F;
      double var22 = -ns.a(var6 / 180.0F * (float) Math.PI) * ns.b(var7 / 180.0F * (float) Math.PI);
      double var24 = ns.b(var6 / 180.0F * (float) Math.PI) * ns.b(var7 / 180.0F * (float) Math.PI);
      double var26 = -ns.a((var7 + var14) / 180.0F * (float) Math.PI);
      double var28 = Math.sqrt(var22 * var22 + var26 * var26 + var24 * var24);
      var22 = var22 / var28 * var8;
      var26 = var26 / var28 * var8;
      var24 = var24 / var28 * var8;
      o.Path var30 = new o.Path();
      var30.kind = var15;
      var30.points.add(new aui(var39, var18, var20));
      int var31 = 0;

      for (int var32 = 0; var32 < 200; var32++) {
         aui var33 = new aui(var39, var18, var20);
         aui var34 = new aui(var39 + var22, var18 + var26, var20 + var24);
         if (step(var1, null, var3, var31, 5, var33, var34, 0.0, var30, var32)) {
            return var30;
         }

         var39 += var22;
         var18 += var26;
         var20 += var24;
         var30.points.add(new aui(var39, var18, var20));
         boolean var35 = var1.f.p(new cj(var39, var18, var20)).c().t() == arm.h;
         double var36 = var35 ? var12 : 0.99;
         var22 *= var36;
         var26 = var26 * var36 - var10;
         var24 *= var36;
         var31++;
         if (var18 < -64.0) {
            break;
         }
      }

      var30.ticks = 200.0;
      return var30;
   }

   private o.Path fireball(ave var1, ws var2) {
      o.Path var3 = new o.Path();
      var3.kind = 0;
      double var4 = var2.v;
      double var6 = var2.w;
      double var8 = var2.x;
      if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
         var4 = var2.b;
         var6 = var2.c;
         var8 = var2.d;
         if (var4 * var4 + var6 * var6 + var8 * var8 <= 1.0E-7) {
            return null;
         }
      }

      double var10 = var2.s;
      double var12 = var2.t;
      double var14 = var2.u;
      int var16 = var2.W;
      var3.points.add(new aui(var10, var12, var14));

      for (int var17 = 0; var17 < 300; var17++) {
         aui var18 = new aui(var10, var12, var14);
         aui var19 = new aui(var10 + var4, var12 + var6, var14 + var8);
         if (step(var1, var2, var2.a, var16, 25, var18, var19, var2.J * 0.5, var3, var17)) {
            return var3;
         }

         var10 += var4;
         var12 += var6;
         var14 += var8;
         var3.points.add(new aui(var10, var12, var14));
         var16++;
         if (var12 < -64.0) {
            break;
         }
      }

      var3.ticks = 300.0;
      return var3;
   }

   private static boolean step(ave var0, pk var1, pk var2, int var3, int var4, aui var5, aui var6, double var7, o.Path var9, int var10) {
      auh var11 = var0.f.a(var5, var6, false, true, false);
      aui var12 = var11 != null && var11.c != null ? var11.c : var6;
      double var13 = var5.g(var12);
      pk var15 = null;
      aui var16 = null;
      aug var17 = new aug(var5.a, var5.b, var5.c, var5.a, var5.b, var5.c)
         .a(var6.a - var5.a, var6.b - var5.b, var6.c - var5.c)
         .b(1.0 + var7, 1.0 + var7, 1.0 + var7);

      for (pk var19 : var0.f.b(var1, var17)) {
         if (var19.ad() && !(var19 instanceof um) && var19 instanceof pr && (var19 != var2 || var3 >= var4)) {
            double var20 = 0.3 + var7;
            aug var22 = var19.aR().b(var20, var20, var20);
            auh var23 = var22.a(var5, var12);
            aui var24 = var23 != null ? var23.c : (var22.a(var5) ? var5 : null);
            if (var24 != null) {
               double var25 = var5.g(var24);
               if (var25 + 1.0E-7 < var13) {
                  var13 = var25;
                  var15 = var19;
                  var16 = var24;
               }
            }
         }
      }

      if (var15 != null) {
         var9.points.add(var16);
         var9.hitType = 1;
         var9.hitEntity = var15;
         var9.landing = var16;
         var9.ticks = var10 + fraction(var5, var6, var16);
         return true;
      } else if (var11 != null && var11.a == auh.a.b && var11.c != null) {
         var9.points.add(var11.c);
         var9.face = var11.b;
         var9.hitType = var11.b.k() == cq.a.b ? 3 : 2;
         var9.landing = var11.c;
         var9.ticks = var10 + fraction(var5, var6, var11.c);
         return true;
      } else {
         return false;
      }
   }

   private static double fraction(aui var0, aui var1, aui var2) {
      double var3 = var0.g(var1);
      return var3 <= 1.0E-7 ? 0.0 : Math.max(0.0, Math.min(1.0, Math.sqrt(var0.g(var2) / var3)));
   }

   private o.Path heldPath(ave var1, float var2) {
      bew var3 = var1.h;
      float var4 = var3.A + (var3.y - var3.A) * var2;
      float var5 = var3.B + (var3.z - var3.B) * var2;
      double var6 = var3.P + (var3.s - var3.P) * var2;
      double var8 = var3.Q + (var3.t - var3.Q) * var2;
      double var10 = var3.R + (var3.u - var3.R) * var2;
      zx var12 = var3.bA();
      int var13 = var3.bR();
      long var14 = System.nanoTime();
      long var16 = var14 - this.heldAt;
      boolean var18 = this.heldKnown
         && var4 == this.heldYaw
         && var5 == this.heldPitch
         && var6 == this.heldX
         && var8 == this.heldY
         && var10 == this.heldZ
         && var12 == this.heldStack
         && var13 == this.heldUse;
      if (!var18 || var16 >= 50000000L) {
         this.heldPath = this.held(var1, var2);
         this.heldKnown = true;
         this.heldAt = var14;
         this.heldYaw = var4;
         this.heldPitch = var5;
         this.heldX = var6;
         this.heldY = var8;
         this.heldZ = var10;
         this.heldStack = var12;
         this.heldUse = var13;
      }

      return this.heldPath;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.enabled.getBoolean() && var2.f != null && var2.h != null) {
         biu var3 = var2.af();
         float var4 = var1.partialTicks;
         o.Path var5 = this.heldItem.getBoolean() ? this.heldPath(var2, var4) : null;
         if (!this.paths.isEmpty() || var5 != null && var5.points.size() >= 2) {
            Map var6 = this.paths;
            if (var5 != null && var5.points.size() >= 2) {
               var6 = new IdentityHashMap<>(this.paths);
               var6.put(var2.h, var5);
            }

            float var7 = this.pathOpacity.getInt(100) / 100.0F;
            float var8 = this.explosionOpacity.getInt(30) / 100.0F;
            bfl.E();
            bfl.x();
            GL11.glDisable(3553);
            bfl.f();
            GL11.glDisable(2896);
            bfl.p();
            bfl.i();
            bfl.a(false);
            bfl.l();
            bfl.c();
            bfl.a(770, 771, 1, 0);
            GL11.glEnable(2848);
            bfx var9 = bfx.a();
            bfd var10 = var9.c();
            ArrayList var11 = new ArrayList();

            try {
               for (Entry var13 : var6.entrySet()) {
                  pk var14 = (pk)var13.getKey();
                  o.Path var15 = (o.Path)var13.getValue();
                  boolean var16 = var15 == var5;
                  double var17 = var16 ? var15.points.get(0).a : var14.P + (var14.s - var14.P) * var4;
                  double var19 = var16 ? var15.points.get(0).b : var14.Q + (var14.t - var14.Q) * var4;
                  double var21 = var16 ? var15.points.get(0).c : var14.R + (var14.u - var14.R) * var4;
                  int var23 = withAlpha(KIND_COLOURS[var15.kind], var7);
                  GL11.glLineWidth((float)this.thickness.getDouble(2.0));
                  int var24 = var15.points.size();
                  var10.a(3, bms.f);
                  vertex(var10, var17 - var3.h, var19 - var3.i, var21 - var3.j, var23);

                  for (int var25 = 1; var25 < var24; var25++) {
                     aui var26 = var15.points.get(var25);
                     float var27 = 1.0F - 0.7F * var25 / Math.max(1, var24 - 1);
                     vertex(var10, var26.a - var3.h, var26.b - var3.i, var26.c - var3.j, withAlpha(var23, var27));
                  }

                  var9.b();
                  if (this.landingPoint.getBoolean() && var15.landing != null) {
                     if (var15.hitType == 1 && var15.hitEntity != null) {
                        brackets(var10, var9, interpolatedBox(var15.hitEntity, var4).b(0.1, 0.1, 0.1), var3, colour(this.entityLanding, 16731501));
                     } else if (var15.hitType == 2 || var15.hitType == 3) {
                        mark(
                           var10,
                           var9,
                           var15.landing,
                           var15.face,
                           var3,
                           var15.hitType == 2 ? colour(this.wallLanding, 16765503) : colour(this.groundLanding, 8191851)
                        );
                     }
                  }

                  if (this.explosion.getBoolean() && var15.kind == 0 && var15.landing != null) {
                     blast(var10, var9, var15.landing, this.explosionSize.getDouble(3.0), var3, KIND_COLOURS[0], var8);
                  }

                  if (this.collisionTimer.getBoolean() && var15.landing != null) {
                     var11.add(new Object[]{var15.landing, Math.max(0.0, var15.ticks - (var16 ? 0.0F : var4)) / 20.0});
                  }
               }
            } finally {
               GL11.glLineWidth(1.0F);
               GL11.glDisable(2848);
               bfl.w();
               bfl.a(true);
               bfl.j();
               bfl.o();
               bfl.k();
               bfl.d();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            }

            for (Object[] var32 : var11) {
               label(var2, var3, (aui)var32[0], String.format(S.d("Fo8NPF3oL4B0XQ==", -1023003471), (Double)var32[1]));
            }
         }
      }
   }

   private static void vertex(bfd var0, double var1, double var3, double var5, int var7) {
      var0.b(var1, var3, var5).a((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, (var7 >>> 24) / 255.0F).d();
   }

   private static void blast(bfd var0, bfx var1, aui var2, double var3, biu var5, int var6, float var7) {
      double var8 = var2.a - var5.h;
      double var10 = var2.b - var5.i;
      double var12 = var2.c - var5.j;
      byte var14 = 10;
      byte var15 = 20;
      int var16 = withAlpha(var6, var7 * 0.6F);
      var0.a(7, bms.f);

      for (int var17 = 0; var17 < var14; var17++) {
         double var18 = Math.PI * var17 / var14 - (Math.PI / 2);
         double var20 = Math.PI * (var17 + 1) / var14 - (Math.PI / 2);

         for (int var22 = 0; var22 < var15; var22++) {
            double var23 = (Math.PI * 2) * var22 / var15;
            double var25 = (Math.PI * 2) * (var22 + 1) / var15;
            sphereVertex(var0, var8, var10, var12, var3, var18, var23, var16);
            sphereVertex(var0, var8, var10, var12, var3, var18, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var25, var16);
            sphereVertex(var0, var8, var10, var12, var3, var20, var23, var16);
         }
      }

      var1.b();
      int var27 = withAlpha(var6, Math.min(1.0F, var7 * 2.0F));
      var0.a(2, bms.f);

      for (int var28 = 0; var28 < 48; var28++) {
         double var19 = (Math.PI * 2) * var28 / 48.0;
         vertex(var0, var8 + Math.cos(var19) * var3, var10, var12 + Math.sin(var19) * var3, var27);
      }

      var1.b();
   }

   private static void sphereVertex(bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      double var14 = Math.cos(var9) * var7;
      vertex(var0, var1 + Math.cos(var11) * var14, var3 + Math.sin(var9) * var7, var5 + Math.sin(var11) * var14, var13);
   }

   private static int withAlpha(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private static void mark(bfd var0, bfx var1, aui var2, cq var3, biu var4, int var5) {
      double var6 = var2.a - var4.h + var3.g() * 0.004;
      double var8 = var2.b - var4.i + var3.h() * 0.004;
      double var10 = var2.c - var4.j + var3.i() * 0.004;
      double var12;
      double var14;
      double var16;
      double var18;
      double var20;
      double var22;
      if (var3.k() == cq.a.b) {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else if (var3.k() == cq.a.a) {
         var12 = 0.0;
         var14 = 1.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 0.0;
         var22 = 1.0;
      } else {
         var12 = 1.0;
         var14 = 0.0;
         var16 = 0.0;
         var18 = 0.0;
         var20 = 1.0;
         var22 = 0.0;
      }

      double var24 = 0.22;
      int var26 = withAlpha(var5, 0.3F);
      var0.a(7, bms.f);
      vertex(var0, var6 - var12 * var24 - var18 * var24, var8 - var14 * var24 - var20 * var24, var10 - var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 - var18 * var24, var8 + var14 * var24 - var20 * var24, var10 + var16 * var24 - var22 * var24, var26);
      vertex(var0, var6 + var12 * var24 + var18 * var24, var8 + var14 * var24 + var20 * var24, var10 + var16 * var24 + var22 * var24, var26);
      vertex(var0, var6 - var12 * var24 + var18 * var24, var8 - var14 * var24 + var20 * var24, var10 - var16 * var24 + var22 * var24, var26);
      var1.b();
      GL11.glLineWidth(2.0F);
      var0.a(1, bms.f);
      double var27 = var24 * 1.4;
      vertex(var0, var6 - var12 * var27, var8 - var14 * var27, var10 - var16 * var27, var5);
      vertex(var0, var6 + var12 * var27, var8 + var14 * var27, var10 + var16 * var27, var5);
      vertex(var0, var6 - var18 * var27, var8 - var20 * var27, var10 - var22 * var27, var5);
      vertex(var0, var6 + var18 * var27, var8 + var20 * var27, var10 + var22 * var27, var5);
      var1.b();
   }

   private static void brackets(bfd var0, bfx var1, aug var2, biu var3, int var4) {
      double[] var5 = new double[]{var2.a - var3.h, var2.d - var3.h};
      double[] var6 = new double[]{var2.b - var3.i, var2.e - var3.i};
      double[] var7 = new double[]{var2.c - var3.j, var2.f - var3.j};
      double var8 = Math.min(0.25, (var2.d - var2.a) * 0.35);
      GL11.glLineWidth(2.0F);
      var0.a(1, bms.f);

      for (int var10 = 0; var10 < 2; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            for (int var12 = 0; var12 < 2; var12++) {
               double var13 = var5[var10];
               double var15 = var6[var11];
               double var17 = var7[var12];
               double var19 = var10 == 0 ? var8 : -var8;
               double var21 = var11 == 0 ? var8 : -var8;
               double var23 = var12 == 0 ? var8 : -var8;
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13 + var19, var15, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15 + var21, var17, var4);
               vertex(var0, var13, var15, var17, var4);
               vertex(var0, var13, var15, var17 + var23, var4);
            }
         }
      }

      var1.b();
   }

   private static aug interpolatedBox(pk var0, float var1) {
      double var2 = var0.P + (var0.s - var0.P) * var1 - var0.s;
      double var4 = var0.Q + (var0.t - var0.Q) * var1 - var0.t;
      double var6 = var0.R + (var0.u - var0.R) * var1 - var0.u;
      return var0.aR().c(var2, var4, var6);
   }

   private static void label(ave var0, biu var1, aui var2, String var3) {
      avn var4 = var0.k;
      double var5 = var2.a - var1.h;
      double var7 = var2.b - var1.i + 0.35;
      double var9 = var2.c - var1.j;
      double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
      float var13 = (float)(0.016 * Math.max(1.0, var11 / 6.0));
      bfl.E();
      bfl.b(var5, var7, var9);
      bfl.b(-var1.e, 0.0F, 1.0F, 0.0F);
      bfl.b(var1.f, 1.0F, 0.0F, 0.0F);
      bfl.a(-var13, -var13, var13);
      bfl.f();
      bfl.i();
      bfl.a(false);
      bfl.l();
      int var14 = var4.a(var3) / 2;
      avp.a(-var14 - 3, -2, var14 + 3, var4.a, -1609560048);
      bfl.l();
      bfl.w();
      var4.a(var3, -var14, 0, -1);
      bfl.a(true);
      bfl.j();
      bfl.k();
      bfl.F();
   }

   private static int colour(Property var0, int var1) {
      Integer var2 = Recovered_3w.parseColour(var0.getString(), 255);
      return var2 == null ? 0xFF000000 | var1 : var2;
   }

   private static final class Path {
      final List<aui> points = new ArrayList<>();
      int hitType = 0;
      aui landing;
      cq face = cq.b;
      pk hitEntity;
      double ticks;
      int kind = 2;

      private Path() {
      }
   }
}
