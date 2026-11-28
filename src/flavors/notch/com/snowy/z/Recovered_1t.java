package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.InboundPackets;
import com.snowy.util.Weapons;
import com.snowy.util.WorldDraw;
import org.lwjgl.input.Mouse;

public final class Recovered_1t extends Mod {
   public static final String TARGET = S.d("2WZkpHbRhRpCsObU", 1538827649);
   public static final String ALL = S.d("unAL87P6", -591667035);
   private final Property mode = this.mode(
      S.d("oJf6gDG2898=", 2132325907),
      S.d("GqADEuoxiSM=", 1168965952),
      S.d("Rbf50LrBhhYxxPPy", 485338780),
      new String[]{S.d("eIHlx4kfVAkVmG45", -1599407433), S.d("E+IagfY6", 888245793)},
      S.d(
         "bfPMh2sT/yVFdd84udGE3IrCjVLJ3CPXcjrsl61B01ZZb0jfDMJh5p2CYMKbV5CxiG8iMY4l0KQZIXYquqPety8Awn+LC7mnhqe3H5t2sWKAZjmP6dD7MhHBQxffDDSonCj2brmhGxkKs4nMXydew4wlr1KCOOhZ4czwfBnzVMHM1qDn2UBKHjuEzcsdhg==",
         -1921623226
      )
   );
   private final Property delay = this.num(
      S.d("iyhWKSWYPjU=", 1079608665),
      S.d("aoUqUrZI/jMfYg==", 1865548678),
      200,
      50,
      600,
      S.d("AwSw1w==", 246952104),
      S.d("ZdmD29aewUlmMu1yD8+b72+5nFmwOJClAPpOlQUXQx9tPIkvkuyHc2nY8UzWmVmoOAE+aXGLpq3WDiaI7R6TRwo6IEbtRAOI6cg9ZLeOgOE=", -577521704)
   );
   private final Property minDistance = this.dec(
      S.d("CUhWJKtDs4E=", 54753951),
      S.d("hOfhYLkR9rDaR3j4wQpsJbb8", 939919226),
      2.6,
      0.0,
      4.0,
      S.d("XyvmNLLKKA8qSCGNhOA=", -1940666501),
      S.d("Ejr6CBMLGL2AOk8+MxUFmFH143TeRKKJd6sgcddiWI6rV+7dS1wvLu1fT04g9xuYgqKFGXfZ8rtFTKNpRrm960jold3myw==", -1226651596)
   );
   private final Property maxDistance = this.dec(
      S.d("gQX/1W0BIco=", -2019854992),
      S.d("x/yQweVXnoJS0BXbZfoBTvCp", 1232119917),
      5.0,
      3.0,
      8.0,
      S.d("a6k3zk0hOJoxIl17sHk=", 1453958140),
      S.d("0FyrdiPsBd8qj/vdgq7mv/g5yjrZ4J/yxx6BojPcDttADKbICmP9fiiUVV56Wsl3858Erz04Y4og19p4/gMPbKdHFGmDowIO", 2024071850)
   );
   private final Property cooldown = this.num(
      S.d("pZnIE+A0GA0=", -2022497116),
      S.d("N/hA2t3ClP3m3fOE0+iiVQ==", 344254665),
      0,
      0,
      2000,
      S.d("wsr/EQ==", -866090562),
      S.d("ig3N5SytqRjPBOEZTo9NW7gzDEUZmPzVrkc2ie1JLtN8KTnnDpj/Rsp0GiHEmWP5t8EemhNTYxfGthYH/v+p55xS", 1689369199)
   );
   private final Property leftClick = this.bool(
      S.d("3OGqI6r/W0b9cK+SXsWSULKkMPc=", -13714380),
      S.d("1Qej6C1ygM52GN+4YBaMW7lGSPY6ce4GL+vrSyA3v/gRTRbK", -526722685),
      true,
      S.d("dN7TXdgjopOcS7tiq+QqGw3byVh8vk4FT87/q6aKofyboSiIZd84VRT8KaLZkLZ6XKYX/PQ7D5vTx4SEzGA=", -2134716565)
   );
   private final Property weapon = this.bool(
      S.d("M+X3O48IH5YjtZ5EHVY0jnjG1Ek=", -578993999),
      S.d("2LqzYPaXoJgerDRW8RcK/Lx99IUiNXztlHUpRG9+Dhs=", -1263680844),
      false,
      S.d("eO1NQ9rWeF3tzlLoPqm1r1ZOD7AONNA26hYKNhJULCfnKOV7uUaZHyJuwjzRbmhbGyjGRD30A57lFF/Ruw949t+A8w9SJYH99b2Jz5MT60qyO/694rpFSZfo8AM=", -301747385)
   );
   private final Property hittable = this.bool(
      S.d("aoXyOppJRywUmXUKjsdl4zrlhSs=", 620896744),
      S.d("FdBopARFFNqRt1H16Lz7AXn8h4YGKMJqWms=", -1368259861),
      true,
      S.d("DFiLehHIYA9dOEmVcbyvk+A4js8KsMm6slR3lSm6T3Yem0gVLica9S7Bxs/ZNm727AVWWQZ3cWNVoh5Msv3NqS+D9HGQSYMUZcpDee62ohmHGnANKbl+CIR3IsPVbQ==", 66368289)
   );
   private final Property realPosition = this.bool(
      S.d("6fm/fj9VGcSMrn2dalg=", 441044724),
      S.d("F4WzZYaAIyLuS9OSUdvllNukQINfeqM3/+g=", -1818479178),
      true,
      S.d("4Z/1wqjHYL1fO9TasHIwwaqCjXw6rPTXcIzcScGXp3Wu0J1sV6ZvEn31d4XwC6Iq9fenFnLch/btug==", -1520264582)
   );
   private final Property glow = this.bool(
      S.d("eUtqDihTSyoWd61AfOs=", 1395160797), S.d("A/MsJjHqdJU=", 630403403), true, S.d("buQwOo7q2olrpECNY/5prPGho8PSzlvUZTNXEA==", -960224613)
   );
   private volatile wn target;
   private volatile long targetAt;
   private volatile double realX;
   private volatile double realY;
   private volatile double realZ;
   private volatile InboundPackets.Hold hold;
   private volatile long releasedAt;
   private volatile boolean flushNow;
   private final InboundPackets.Watcher watcher;

   public Recovered_1t(Configuration var1) {
      super(
         var1,
         S.d("7J1BuZQyU4GUV/hPaxEumDKE", -376833275),
         S.d("svgOyPKyGMJ11aQc", 1790223930),
         S.d(
            "H2eIyWY7+y6UjMHYOu1tBxRmjjmj4OppduyZAf3J8IKfcRY23LoL2MnLdQ3sN1sDNpYkm0SNZM6DT4zcq2uHZhaR7EmA+a6hmtjy+oRfOpznTgRBd9sqpeUN4MOXyRnMhkjh935pRUlrODYICfSB4Orz7a/rRm1IxhJF4cA5UYHoupiY2aZs2k6PhxPQrnv3XtvVCO+Hidtmcw==",
            1978217748
         )
      );
      this.shownWhen(this.glow, this.whenOn(this.realPosition));
      this.watcher = new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            Recovered_1t.this.onPacket(var1);
         }
      };
      InboundPackets.watch(this.watcher);
   }

   @Override
   public String suffix() {
      return this.delay.getInt(200) + S.d("Ny8dRw==", -722861713);
   }

   @Override
   protected boolean onSend(ff<?> var1) {
      if (var1 instanceof in && ((in)var1).a() == in.a.b) {
         ave var2 = ave.A();
         pk var3 = ((in)var1).a(var2.f);
         if (var3 instanceof wn && var3 != var2.h && !Bots.isBot(var2, (wn)var3)) {
            if (this.target != var3) {
               this.letGo();
               this.target = (wn)var3;
            }

            this.targetAt = System.currentTimeMillis();
         }
      }

      return false;
   }

   private void onPacket(ff<?> var1) {
      if (this.on()) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         wn var4 = this.target;
         if (var3 != null && var4 != null) {
            if (!(var1 instanceof fi) && !(var1 instanceof gh) && !(var1 instanceof gk) && (!(var1 instanceof hm) || ((hm)var1).a() != var3.F())) {
               if (var1 instanceof hb) {
                  for (int var8 : ((hb)var1).a()) {
                     if (var8 == var4.F()) {
                        this.release();
                        return;
                     }
                  }
               } else {
                  double var5;
                  double var7;
                  double var9;
                  if (var1 instanceof gv) {
                     gv var11 = (gv)var1;
                     pk var12 = var11.a(var2.f);
                     if (var12 != var4 || var11.a() == 0 && var11.b() == 0 && var11.c() == 0) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = this.realX + var11.a() / 32.0;
                     var7 = this.realY + var11.b() / 32.0;
                     var9 = this.realZ + var11.c() / 32.0;
                  } else {
                     if (!(var1 instanceof hz)) {
                        return;
                     }

                     hz var18 = (hz)var1;
                     if (var18.a() != var4.F()) {
                        return;
                     }

                     if (this.hold == null) {
                        this.syncReal(var4);
                     }

                     var5 = var18.b() / 32.0;
                     var7 = var18.c() / 32.0;
                     var9 = var18.d() / 32.0;
                  }

                  double var19 = reach(var3, var4, this.realX, this.realY, this.realZ);
                  double var13 = reach(var3, var4, var5, var7, var9);
                  this.realX = var5;
                  this.realY = var7;
                  this.realZ = var9;
                  boolean var15 = var13 > var19
                     && var13 <= this.maxDistance.getDouble(5.0)
                     && var13 > this.minDistance.getDouble(2.6)
                     && this.conditions(var3, var4);
                  if (var15) {
                     if (this.hold == null && System.currentTimeMillis() - this.releasedAt >= this.cooldown.getInt(0)) {
                        this.start(var4);
                     }
                  } else if (this.hold != null) {
                     this.release();
                  }
               }
            } else {
               this.release();
            }
         }
      }
   }

   private void syncReal(wn var1) {
      this.realX = var1.bW / 32.0;
      this.realY = var1.bX / 32.0;
      this.realZ = var1.bY / 32.0;
   }

   private void start(final wn var1) {
      final boolean var2 = S.d("+WUz2YX9", -315032586).equals(this.mode.getString());
      this.hold = InboundPackets.hold(S.d("dXV9WLXRZ3urX6DEF7v5Xw6X", -1896571422), new InboundPackets.Rule() {
         @Override
         public boolean matches(ff<?> var1x) {
            if (var2) {
               return !Recovered_1t.passesThrough(var1x);
            } else {
               return var1x instanceof gv ? ((gv)var1x).a(ave.A().f) == var1 : var1x instanceof hz && ((hz)var1x).a() == var1.F();
            }
         }
      });
   }

   private static boolean passesThrough(ff<?> var0) {
      return var0 instanceof fy
         || var0 instanceof hp
         || var0 instanceof gv.c
         || var0 instanceof gi
         || var0 instanceof fz
         || var0 instanceof fv
         || var0 instanceof gs
         || var0 instanceof gr
         || var0 instanceof hq
         || var0 instanceof hs
         || var0 instanceof hj
         || var0 instanceof hr;
   }

   private boolean conditions(bew var1, wn var2) {
      if (!var2.I && var2.ax <= 0 && !var1.bA.c) {
         if (System.currentTimeMillis() - this.targetAt > 1500L) {
            return false;
         }

         if (this.leftClick.getBoolean() && !Mouse.isButtonDown(0)) {
            return false;
         }

         if (this.weapon.getBoolean()) {
            zx var3 = var1.bA();
            if (!Weapons.isWeapon(var3)) {
               return false;
            }
         }

         return !this.hittable.getBoolean() || var2.au <= 1;
      } else {
         return false;
      }
   }

   private static double reach(bew var0, wn var1, double var2, double var4, double var6) {
      double var8 = var1.J / 2.0;
      aui var10 = new aui(var0.s, var0.t + var0.aS(), var0.u);
      double var11 = Math.max(var2 - var8, Math.min(var10.a, var2 + var8));
      double var13 = Math.max(var4, Math.min(var10.b, var4 + var1.K));
      double var15 = Math.max(var6 - var8, Math.min(var10.c, var6 + var8));
      return var10.f(new aui(var11, var13, var15));
   }

   private void release() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      if (var1 != null) {
         var1.release();
         this.releasedAt = System.currentTimeMillis();
      }
   }

   private void letGo() {
      this.release();
      this.target = null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START) {
         InboundPackets.Hold var3 = this.hold;
         if (this.on() && var2.h != null && var2.f != null) {
            wn var4 = this.target;
            if (var4 == null || !var4.I && var2.f.a(var4.F()) == var4 && System.currentTimeMillis() - this.targetAt <= 3000L) {
               if (var3 != null) {
                  if (var3.isActive()) {
                     var3.flushOlderThan(this.delay.getInt(200));
                  } else {
                     this.hold = null;
                  }
               }
            } else {
               this.letGo();
            }
         } else {
            this.letGo();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      wn var2 = this.target;
      if (this.on() && this.realPosition.getBoolean() && this.hold != null && var2 != null) {
         double var3 = var2.J / 2.0 + 0.05;
         aug var5 = WorldDraw.relative(
            new aug(this.realX - var3, this.realY, this.realZ - var3, this.realX + var3, this.realY + var2.K + 0.1, this.realZ + var3)
         );
         int var6 = WorldDraw.themeTop();
         int var7 = WorldDraw.themeBottom();
         WorldDraw.begin(true);
         WorldDraw.fill(var5, WorldDraw.withAlpha(var6, 34), WorldDraw.withAlpha(var7, 16));
         WorldDraw.box(var5, var6, var7, 0.85F, this.glow.getBoolean());
         WorldDraw.end();
      }
   }

   @Override
   protected void onDisable() {
      this.letGo();
   }
}
