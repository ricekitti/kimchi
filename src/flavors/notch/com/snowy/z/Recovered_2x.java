package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class Recovered_2x {
   public static final String CAT = S.d("A1QC6+QHz5deo5evrHs=", -187484363);
   private static final double REACH = 4.5;
   private static final double CENTRE = 0.2;
   private static final int MAX_WAY = 8;
   private int wayPlaced;
   private static final cq[] AROUND = new cq[]{cq.d, cq.e, cq.c, cq.f};
   private static Recovered_2x instance;
   private final Property enabled;
   private final Property speed;
   private final Property requireGround;
   private final Property progressBar;
   private boolean wasOn;
   private cj feet;
   private int startSide;
   private int previousSlot = -1;
   private boolean centring;
   private Property strongest;
   private Property saveObsidian;
   private cj clickPos;
   private cq clickFace;
   private aui clickVec;

   public Recovered_2x(Configuration var1) {
      instance = this;
      Claims.register(this, 85, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_2x.this.enabled.getBoolean() && Recovered_2x.this.feet != null;
         }
      });
      this.enabled = var1.get(
         S.d("lzyIztBWlDQAD1XWN6Y=", 615475871),
         S.d("EbkcJ5bVa0FbyCvqUTM=", -256809702),
         false,
         S.d(
            "xHwyYqLuxRI/SBd9RJwHR0fc9UhHY5QRIdweHj2Ra5SkNbKjxyIEeQ39T+C1p0Nm4kj/Ltj3ozegxrkSmx9uY9YJvBQ//SzIwSA/ikmdUZdZ5kDhK2suD7dZxDzp4O907IY=", -2107736774
         )
      );
      this.speed = var1.get(
         S.d("XOxClqUqRJ7ktLCHDNg=", 1536634535),
         S.d("ug/YKcsrFbZUvA==", -62577952),
         1.0,
         S.d("XYsM9s+3Pd/jglqKl6YZ84foMvl4oZoBB82Q1YOe6a+9xAvz9FERCqznCIxvcv67StTEiPePsF1uy3W6kOYuGlO7", 850781045),
         0.1,
         1.0
      );
      this.requireGround = var1.get(
         S.d("sRnfaOdvddHkgDXkfYI=", 516825609),
         S.d("3h4ZeymnRQ6Vfjnq4GLFlpeJXfUUlCdS/LBrPg==", -1315340275),
         true,
         S.d("YIHpPmNuGelfTHWvpPhqPyZNcPnEHWOY8BGso8eJRBKqiBzo1qw=", -44139143)
      );
      this.progressBar = var1.get(
         S.d("Nuh1vDhMk+vdE7aNaKM=", -477619166),
         S.d("UT6p8Cf3tU6Fg24AFjVjisQmA8UWcth52IHRSS5Tao6y/g==", -1210421122),
         true,
         S.d("uRzsd9ZnIDikuKy1XnXbbwD5PqkZ55mxonBIFVhM/J49sU8dkxWBqZnDPdekaIIzpqwfjwWZkYEDjG5WY9IhQtZ+", 290467476)
      );
      this.strongest = var1.get(
         S.d("G5ck7Wfe+axFGE3k2nw=", 1537690745),
         S.d("NOPLLj8UabioKl2HGxrLsMBSAoerjH97gJCDaVIvyX0sHnr953T5IQrHvMA=", 1391874939),
         true,
         S.d("0G0vSncNkhgHCGYcM1S9IYE7wLHUf01sl13D/d+R2tPhWvDvBoNNaMyAtSdDt5xYQq5B4oMsPaJ2aeiEz7uttA==", -82667697)
      );
      this.saveObsidian = var1.get(
         S.d("UDYeadwRIi8wXhgUC3Q=", 520371932),
         S.d("q221a9eV91PAAK2HFbv+s+Tljj4SKxf5KAg=", -685099327),
         false,
         S.d("5kwAs7eekZtHUWZRB2HQnoo1melupUpQFEwZHJj9tj4nvs3fLk8Ofg==", 1267801528)
      );
   }

   public Property progressBarProp() {
      return this.progressBar;
   }

   public Property strongestProp() {
      return this.strongest;
   }

   public Property saveObsidianProp() {
      return this.saveObsidian;
   }

   private int[] progress(ave var1) {
      if (this.feet != null && var1.h != null && var1.f != null) {
         aug var2 = var1.h.aR();
         byte var3 = 0;
         int var4 = 0;
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 2; var6++) {
            for (cq var10 : AROUND) {
               var5.add(this.feet.a(var10).b(var6));
            }
         }

         var5.add(this.feet.b(2));

         for (cj var12 : var5) {
            boolean var13 = !open(var1, var12);
            if (var13 || !var2.b(new aug(var12, var12.a(1, 1, 1)))) {
               var4++;
               var3 += var13 ? 1 : 0;
            }
         }

         return new int[]{var3, var4};
      } else {
         return null;
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL && this.enabled.getBoolean() && this.progressBar.getBoolean() && !var2.t.aC) {
         int[] var3 = this.progress(var2);
         if (var3 != null && var3[1] != 0) {
            ProgressBar.draw(
               var1.resolution,
               S.d("lXnpZtJzHJsVgsSoGB1AevH4", -372024646)
                  + var3[0]
                  + S.d("GZo=", 1552429203)
                  + var3[1]
                  + (this.centring ? S.d("g0jbRX1vyjyppjZB6VTGYY9n", -1317811957) : ""),
               (float)var3[0] / var3[1]
            );
         }
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property requireGroundProp() {
      return this.requireGround;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && var2.f != null) {
         bew var3 = var2.h;
         boolean var4 = this.enabled.getBoolean();
         if (var4 != this.wasOn) {
            this.wasOn = var4;
            if (var4) {
               this.begin(var3);
            } else {
               this.end(var3);
            }
         }

         if (var4) {
            if (this.requireGround.getBoolean() && !var3.C && this.feet == null) {
               this.enabled.set(false);
            } else if (var2.m == null && !Claims.blocked(this, Claims.Resource.LOOK)) {
               int var5 = this.blockSlot(var3);
               if (var5 < 0) {
                  this.enabled.set(false);
               } else {
                  if (var3.bi.c != var5) {
                     var3.bi.c = var5;
                     GameAccess.syncHeldItem(var2.c);
                  }

                  if (var3.C || this.feet == null) {
                     this.feet = new cj(var3.s, var3.t + 0.01, var3.u);
                  }

                  this.centring = !centred(var3);
                  List var6 = this.plan(var2);
                  if (var6.isEmpty()) {
                     if (!this.centring) {
                        this.enabled.set(false);
                     }
                  } else {
                     for (cj[] var8 : var6) {
                        float[] var9 = this.aim(var2, var8[0]);
                        if (var9 != null) {
                           float var10 = RotationManager.get().getSentYaw();
                           float var11 = RotationManager.get().getSentPitch();
                           float var12 = (float)this.speed.getDouble(1.0);
                           float var13 = var10 + ns.g(var9[0] - var10) * var12;
                           float var14 = var11 + (var9[1] - var11) * var12;
                           if (!RotationManager.get().aim(this, 85, var13, var14, true)) {
                              return;
                           }

                           s.ensurePlaced();
                           auh var15 = trace(var2, var3.e(1.0F), var13, var14);
                           if (var15 != null && var15.a == auh.a.b && var15.a().equals(this.clickPos) && var15.b == this.clickFace && buildingBlock(var3.bA())) {
                              RotationManager.get().notePlacing();
                              if (var2.c.a(var3, var2.f, var3.bA(), this.clickPos, this.clickFace, var15.c)) {
                                 PlaceWatch.placed(S.d("CnsRr06dE8E/J3xwymaWHA==", 462632357), this.clickPos.a(this.clickFace));
                                 if (this.clickPos.a(this.clickFace).o() >= this.feet.o() + 2 && !this.clickPos.a(this.clickFace).equals(this.feet.b(2))) {
                                    this.wayPlaced++;
                                 }

                                 var3.bw();
                              }
                           }

                           return;
                        }
                     }

                     if (!this.centring && this.onlyTopLeft(var6) && !Snowy.instance.getBinds().heldDown(Snowy.instance.getBinds().blockIn())) {
                        this.enabled.set(false);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean onlyTopLeft(List<cj[]> var1) {
      for (cj[] var3 : var1) {
         if (var3[0].o() < this.feet.o() + 2) {
            return false;
         }
      }

      return true;
   }

   private void begin(bew var1) {
      this.wayPlaced = 0;
      this.previousSlot = var1.bi.c;
      this.startSide = ns.c(var1.y / 90.0F + 0.5) & 3;
      this.feet = null;
      this.clickPos = null;
   }

   private void end(bew var1) {
      this.feet = null;
      this.clickPos = null;
      this.centring = false;
      if (var1 != null && this.previousSlot >= 0 && this.previousSlot != var1.bi.c) {
         var1.bi.c = this.previousSlot;
      }

      this.previousSlot = -1;
   }

   private List<cj[]> plan(ave var1) {
      ArrayList var2 = new ArrayList();
      aug var3 = var1.h.aR();

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 4; var5++) {
            cj var6 = this.feet.a(AROUND[this.startSide + var5 & 3]).b(var4);
            if (open(var1, var6) && !var3.b(new aug(var6, var6.a(1, 1, 1)))) {
               var2.add(new cj[]{var6});
            }
         }
      }

      cj var10 = this.feet.b(2);
      if (open(var1, var10)) {
         var2.add(new cj[]{var10});
         boolean var11 = false;

         for (cq var9 : cq.values()) {
            if (var9 != cq.a && !open(var1, var10.a(var9))) {
               var11 = true;
            }
         }

         if (!var11) {
            for (cj var14 : this.wayToTop(var1, var10, var3)) {
               var2.add(new cj[]{var14});
            }
         }
      }

      return var2;
   }

   private List<cj> wayToTop(ave var1, cj var2, aug var3) {
      ArrayList var4 = new ArrayList();
      if (this.wayPlaced >= 8) {
         return var4;
      }

      aui var5 = var1.h.e(1.0F);
      HashSet var6 = new HashSet();
      ArrayDeque var7 = new ArrayDeque();
      var6.add(var2);
      var7.add(var2);

      while (!var7.isEmpty() && var4.size() < 300) {
         cj var8 = (cj)var7.poll();

         for (cq var12 : cq.values()) {
            cj var13 = var8.a(var12);
            if (!var6.contains(var13)
               && Math.abs(var13.n() - this.feet.n()) <= 4
               && Math.abs(var13.p() - this.feet.p()) <= 4
               && var13.o() >= var2.o()
               && var13.o() <= var2.o() + 2
               && !(var5.g(new aui(var13).b(0.5, 0.5, 0.5)) > 29.160000000000004)) {
               var6.add(var13);
               boolean var14 = var13.n() == this.feet.n() && var13.p() == this.feet.p() && var13.o() < var2.o();
               if (!var14 && open(var1, var13) && !var3.b(new aug(var13, var13.a(1, 1, 1)))) {
                  var4.add(var13);
                  var7.add(var13);
               }
            }
         }
      }

      return var4;
   }

   private float[] aim(ave var1, cj var2) {
      bew var3 = var1.h;
      aui var4 = var3.e(1.0F);
      float var5 = RotationManager.get().getSentYaw();
      float var6 = RotationManager.get().getSentPitch();
      float[] var7 = null;
      double var8 = Double.MAX_VALUE;
      auh var10 = null;

      for (cq var14 : cq.values()) {
         cj var15 = var2.a(var14.d());
         if (!open(var1, var15) && ((yo)var3.bA().b()).a(var1.f, var15, var14, var3, var3.bA())) {
            for (double var16 = 0.15; var16 <= 0.86; var16 += 0.175) {
               for (double var18 = 0.15; var18 <= 0.86; var18 += 0.175) {
                  aui var20 = facePoint(var15, var14, var16, var18);
                  if (!(var4.g(var20) > 20.25)) {
                     double var21 = var20.a - var4.a;
                     double var23 = var20.b - var4.b;
                     double var25 = var20.c - var4.c;
                     float var27 = var5 + ns.g((float)Math.toDegrees(Math.atan2(var25, var21)) - 90.0F - var5);
                     float var28 = (float)(-Math.toDegrees(Math.atan2(var23, Math.sqrt(var21 * var21 + var25 * var25))));
                     double var29 = Math.abs(var27 - var5) + Math.abs(var28 - var6);
                     if (!(var29 >= var8)) {
                        auh var31 = trace(var1, var4, var27, var28);
                        if (var31 != null && var31.a == auh.a.b && var31.a().equals(var15) && var31.b == var14) {
                           var7 = new float[]{var27, var28};
                           var8 = var29;
                           var10 = var31;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var7 != null) {
         this.clickPos = var10.a();
         this.clickFace = var10.b;
         this.clickVec = var10.c;
      }

      return var7;
   }

   public static void adjustInput(beu var0) {
      Recovered_2x var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.enabled.getBoolean() && var2.h != null) {
         if (var1.centring) {
            bew var3 = var2.h;
            double var4 = Math.floor(var3.s) + 0.5 - var3.s;
            double var6 = Math.floor(var3.u) + 0.5 - var3.u;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            if (!(var8 < 0.001)) {
               var0.c = false;
               var0.d = false;
               double var10 = Math.sqrt(var3.v * var3.v + var3.x * var3.x);
               if (var8 <= var10 * 0.546 / 0.454 + 0.02) {
                  var0.b = 0.0F;
                  var0.a = 0.0F;
               } else {
                  RotationManager var12 = RotationManager.get();
                  float var13 = var12.shouldFixMovement() ? var12.getYaw() : var3.y;
                  float var14 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float[] var15 = RotationManager.correctedInput(var14, var13, 1.0F, 0.0F, false);
                  if (var15 != null) {
                     var0.b = var15[0];
                     var0.a = var15[1];
                  }
               }
            }
         }
      }
   }

   private static boolean centred(bew var0) {
      double var1 = var0.s - Math.floor(var0.s);
      double var3 = var0.u - Math.floor(var0.u);
      return Math.abs(var1 - 0.5) <= 0.2 && Math.abs(var3 - 0.5) <= 0.2;
   }

   private static aui facePoint(cj var0, cq var1, double var2, double var4) {
      double var6 = var0.n() + 0.5 + var1.g() * 0.5;
      double var8 = var0.o() + 0.5 + var1.h() * 0.5;
      double var10 = var0.p() + 0.5 + var1.i() * 0.5;
      if (var1.k() == cq.a.b) {
         var6 = var0.n() + var2;
         var10 = var0.p() + var4;
      } else if (var1.k() == cq.a.a) {
         var8 = var0.o() + var2;
         var10 = var0.p() + var4;
      } else {
         var6 = var0.n() + var2;
         var8 = var0.o() + var4;
      }

      return new aui(var6, var8, var10);
   }

   private static auh trace(ave var0, aui var1, float var2, float var3) {
      float var4 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -ns.b(-var3 * (float) (Math.PI / 180.0));
      float var7 = ns.a(-var3 * (float) (Math.PI / 180.0));
      aui var8 = var1.b(var5 * var6 * 4.5, var7 * 4.5, var4 * var6 * 4.5);
      return var0.f.a(var1, var8, false, false, false);
   }

   private static boolean open(ave var0, cj var1) {
      return var0.f.p(var1).c().a(var0.f, var1);
   }

   private int blockSlot(bew var1) {
      boolean var2 = this.strongest.getBoolean();
      if (!var2 && this.usable(var1.bi.h())) {
         return var1.bi.c;
      }

      int var3 = -1;
      float var4 = -1.0F;

      for (int var5 = 0; var5 < 9; var5++) {
         zx var6 = var1.bi.a[var5];
         if (this.usable(var6)) {
            float var7 = var2 ? toughness(((yo)var6.b()).d()) : 0.0F;
            if (var3 < 0 || var7 > var4 + 0.01F || Math.abs(var7 - var4) <= 0.01F && var6.b > var1.bi.a[var3].b) {
               var3 = var5;
               var4 = var7;
            }
         }
      }

      return var3;
   }

   private boolean usable(zx var1) {
      return buildingBlock(var1) && (!this.saveObsidian.getBoolean() || ((yo)var1.b()).d() != afi.Z);
   }

   private static float toughness(afh var0) {
      float var1 = var0.g(ave.A().f, cj.a);
      return var0.a(null) * 10.0F + Math.max(0.0F, var1);
   }

   private static boolean buildingBlock(zx var0) {
      return var0 != null && var0.b > 0 && var0.b() instanceof yo ? allowedBlock(((yo)var0.b()).d()) : false;
   }

   private static boolean allowedBlock(afh var0) {
      return var0 == afi.L
         || var0 == afi.r
         || var0 == afi.s
         || var0 == afi.f
         || var0 == afi.cz
         || var0 == afi.cu
         || var0 == afi.bH
         || var0 == afi.v
         || var0 == afi.cB
         || var0 == afi.w
         || var0 == afi.cG;
   }
}
