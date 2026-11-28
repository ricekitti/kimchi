package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public final class Recovered_2k {
   public static final String CAT = S.d("r9q2Nt6+tMjleJDJY9U/f6un", 1895661827);
   private static Recovered_2k instance;
   private final Property enabled;
   private final Property speed;
   private final Property closeWhenDone;
   private final Property scrollWheel;
   private final Property depositKey;
   private final Property stealKey;
   private final Property blocks;
   private final Property fireballs;
   private final Property swords;
   private final Property emeralds;
   private final Property diamonds;
   private final Property iron;
   private final Property gold;
   private final Property other;
   private final Property depositAllKey;
   private final Property allWithShift;
   private Recovered_2k.Transfer transfer;
   private xo chest;
   private long nextClickAt;

   public Recovered_2k(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("cq2YOpqeIvUSyfUd5+AA850S", -773193877),
         S.d("6NphcTMlZuhxRQctU7w=", -164348447),
         false,
         S.d(
            "xzUd2PNTpvdJEuWorX2QICGWNk3EFDV38k28ks2BcD2OJucdIId0gl9iQ2+9eQm/9Bxk7YB3sreg6oUV8aiVFrO7DpYdLeuDmIW/w6gw/VAjH6uOCTMaRB84w0AEcouUhIJAmso7yb0K1nf3X6tvvw==",
            1815868771
         )
      );
      this.speed = var1.get(
         S.d("jSXTSR15HeeToHMLddhTG8GP", -1001076683),
         S.d("+fRNnpX+hgUr4g==", -1048873703),
         100,
         S.d("cEub3NV0KxQOiq7WxZtccJTuJZ6WMPKh9/y/61NNdt5vLxKQn1qJ5cmXuv85E6TKgHc=", 1645981845),
         0,
         500
      );
      this.closeWhenDone = var1.get(
         S.d("pBc0jhJwjqCXHpeB74MdS0/8", -18989144),
         S.d("pSWJ0O9wpIOgjXI3s5USmp6oTS5CI7IWfMos6l+C", 1653765224),
         false,
         S.d("a6L0nT8ZH40HpZbefLi9PXSzPPinQEI8CidkFttqkfEMJ16Wki0wNZSlt5D6je3dyZc21UcS", -7053049)
      );
      this.scrollWheel = var1.get(
         S.d("58w/3CqS4WcVGLbnvdlUUHzB", 547786204),
         S.d("lFANIyvfM+rcIvjdyZn95Or/YK7/kEul", -431324322),
         true,
         S.d("YyM49s6miuLyTsaiJBweJzIC/3Kq2ARDFdlJ0rUM7YWmGUOtsfeXvU+lR3fCwt0CvH3Z714Osc9iWlYYOvbcyTYKtKMiTIPQmlYgnVez", -1892075819)
      );
      this.depositKey = var1.get(
         S.d("9tihbUduC8pgezxsgewfiE7G", 871086354),
         S.d("jgaNtjWcxtPmrE9AYTLx0FXC5mj2FA==", -816832102),
         0,
         S.d("pJOfTAXqMFEtDStzEN5Cc11/oO5zfro3w2gRDDQFv+haXDgP3Mg3D32+evn9ShlilR5q3A==", -588401211)
      );
      this.stealKey = var1.get(
         S.d("RvxU1VLP93PhCqwLeVPzLedz", 1187220928),
         S.d("bm8pdsES2l0cPHK3L8OeRzaH", 228203468),
         0,
         S.d("b4f7aqPaKPtxJCGukAjyYTWV6Vecexc2+VVg1/tE8cRTttk6GegOr9actO0r8YFLamhLzgqO", -497916834)
      );
      this.blocks = var1.get(
         S.d("4eI48LI1N+O40DtaW5rcn7pX", 701633269), S.d("Wj+1LghturcngRTr", -365460332), true, S.d("r63s/Ro2jRqmjV6W8LSoTG9K1uKXi7Oh1Os=", -155804017)
      );
      this.fireballs = var1.get(
         S.d("ZYLEJHBa4GUM/OHj6wBvuwXw", 1375711720),
         S.d("MIY3ePvK5kCQ/gOWAYBF4IQ/", -1015256047),
         true,
         S.d("LRYrEqjs8rPq4KyMQnbk5JgOXoOrYwybvi/xjX7IZK0=", 462665735)
      );
      this.swords = var1.get(
         S.d("0pVyxjAsGwgJ861aDIaYTz/T", -374740780),
         S.d("75+Pzf34taUQ22sn", 589489132),
         true,
         S.d("q5xQ9oGijiWT31IntLakqGehk49D9oRCMZGZf9dRi7uAQBoXNu6cViFnLZvTIl/vggoHIEr2F7WSBAp8DD/KoBV/vt4=", 1569957052)
      );
      this.emeralds = var1.get(
         S.d("ab0Gs3gb5TSQeZ+YczRrenrR", 1204156540),
         S.d("uS614mcyUErpnrP7ywGyog==", 826749125),
         true,
         S.d("1W9UjTUDh6j5CBSekzIzetgGBYOeaEEAssiMQQ/m", -721431275)
      );
      this.diamonds = var1.get(
         S.d("u1RscchQGgIkiUJSBE6v2TJ0", -193063989),
         S.d("DropHGBehiBjNDubMLVMXw==", -1149292889),
         true,
         S.d("teiwVDWjZAIcyswr4oOKdHejl1tl399p9KljLkk9", -1516245744)
      );
      this.iron = var1.get(
         S.d("07XiU5zbN4YcsUcQRw+Al61B", 1084919884), S.d("SwU2H8CR6PU=", -995640516), true, S.d("gXcGvZhzsDh4F5IjyxEKTbss0yOx/w==", 793667190)
      );
      this.gold = var1.get(
         S.d("qGpkiZTHuwuFwBDeZmPWFZVU", 1635799037), S.d("t3g2zYp6XBU=", -2079608775), true, S.d("DCePw/Hbuv/SlA4tdOVivMd/Od7YDg==", -824210585)
      );
      this.other = var1.get(
         S.d("PdfCSiRI+YRHf5OG/1vrhe1V", -106486737),
         S.d("1+H7mLqJoV1nMw==", 1959780290),
         true,
         S.d("TSWD4sqbj7Nh/l5H1B/ufhGeOwf58fad+oGsCGESrHuWw3tURA4u3LLJXx4=", 55358217)
      );
      this.depositAllKey = var1.get(
         S.d("BXejDvSs8/E8K9s1suj+2Uih", -144104077),
         S.d("wMR3TCfd5YdD/jGPEGDwmLdBo4Q0gWM4AOGNkTCX", 420833237),
         0,
         S.d("ghTweZSqWYUvSiNnNNC8bR/ZGUvMNsUgemKNSYFcSwPKoUXftjxB5JNfLZQDo7cmmqJ365rPfOth/6Og3nb9yGrN5rxmZxej3cfyCA==", -806174699)
      );
      this.allWithShift = var1.get(
         S.d("s97hhQMSPKFAISnB+qEduFo5", 902776433),
         S.d("zoxFqUhgS30NmMOeNbdvb+6t5pD85XuOjiQI4w==", 88330506),
         true,
         S.d("G4n8AH/6HVtg87X5Yf/DfXED3J9bpOzc8ZispexYLHJtujamaasuJrvrO9rMDjTseeRuNuQ1qVADHcCnM77co5DMZlyPuXA5Vm6nKrVK/fjIwqxjHdU=", 1076101840)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property closeWhenDoneProp() {
      return this.closeWhenDone;
   }

   public Property scrollWheelProp() {
      return this.scrollWheel;
   }

   public Property depositKeyProp() {
      return this.depositKey;
   }

   public Property stealKeyProp() {
      return this.stealKey;
   }

   public Property depositAllKeyProp() {
      return this.depositAllKey;
   }

   public Property allWithShiftProp() {
      return this.allWithShift;
   }

   public Property blocksProp() {
      return this.blocks;
   }

   public Property fireballsProp() {
      return this.fireballs;
   }

   public Property swordsProp() {
      return this.swords;
   }

   public Property emeraldsProp() {
      return this.emeralds;
   }

   public Property diamondsProp() {
      return this.diamonds;
   }

   public Property ironProp() {
      return this.iron;
   }

   public Property goldProp() {
      return this.gold;
   }

   public Property otherProp() {
      return this.other;
   }

   public static void onScroll(int var0) {
      Recovered_2k var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.scrollWheel.getBoolean() && var0 != 0) {
         var1.begin(var0 > 0 ? Recovered_2k.Transfer.DEPOSIT : Recovered_2k.Transfer.STEAL);
      }
   }

   public static void onKey(int var0) {
      Recovered_2k var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0) {
         if (var0 == var1.depositAllKey.getInt()) {
            var1.begin(Recovered_2k.Transfer.DEPOSIT_ALL);
         } else if (var0 == var1.depositKey.getInt()) {
            var1.begin(Recovered_2k.Transfer.DEPOSIT);
         } else if (var0 == var1.stealKey.getInt()) {
            var1.begin(Recovered_2k.Transfer.STEAL);
         }
      }
   }

   private void begin(Recovered_2k.Transfer var1) {
      if (lootChestOpen()) {
         if (this.allWithShift.getBoolean() && axu.r()) {
            var1 = var1 == Recovered_2k.Transfer.DEPOSIT
               ? Recovered_2k.Transfer.DEPOSIT_ALL
               : (var1 == Recovered_2k.Transfer.STEAL ? Recovered_2k.Transfer.STEAL_ALL : var1);
         }

         ave var2 = ave.A();
         this.transfer = var1;
         this.chest = (xo)var2.h.bk;
         this.nextClickAt = 0L;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && this.transfer != null) {
         if (this.enabled.getBoolean() && lootChestOpen() && var2.h.bk == this.chest) {
            long var3 = System.currentTimeMillis();
            if (var3 >= this.nextClickAt) {
               int var5 = this.slotToMove(this.chest, this.transfer);
               if (var5 >= 0) {
                  var2.c.a(this.chest.d, var5, 0, 1, var2.h);
                  this.nextClickAt = var3 + Math.max(0, this.speed.getInt(100));
               } else {
                  boolean var6 = this.closeWhenDone.getBoolean() && this.done(this.chest, this.transfer);
                  this.reset();
                  if (var6) {
                     var2.h.n();
                  }
               }
            }
         } else {
            this.reset();
         }
      }
   }

   private void reset() {
      this.transfer = null;
      this.chest = null;
      this.nextClickAt = 0L;
   }

   private boolean done(xo var1, Recovered_2k.Transfer var2) {
      int var3 = var1.e().o_();
      int var4 = steals(var2) ? 0 : var3;
      int var5 = steals(var2) ? var3 : var1.c.size();

      for (int var6 = var4; var6 < var5; var6++) {
         yg var7 = var1.a(var6);
         if (var7 != null && var7.e() && this.chosen(var7.d(), var2)) {
            return false;
         }
      }

      return true;
   }

   private int slotToMove(final xo var1, Recovered_2k.Transfer var2) {
      og var3 = var1.e();
      int var4 = var3.o_();
      int var5 = steals(var2) ? 0 : var4;
      int var6 = steals(var2) ? var4 : var1.c.size();
      ArrayList var7 = new ArrayList();

      for (int var8 = var5; var8 < var6; var8++) {
         yg var9 = var1.a(var8);
         if (var9 != null && var9.e()) {
            zx var10 = var9.d();
            if (this.chosen(var10, var2) && (!steals(var2) || fitsInInventory(var10)) && (steals(var2) || fitsIn(var3, var10))) {
               var7.add(var8);
            }
         }
      }

      Collections.sort(var7, new Comparator<Integer>() {
         public int compare(Integer var1x, Integer var2x) {
            int var3x = Recovered_2k.priority(var1.a(var1x).d());
            int var4x = Recovered_2k.priority(var1.a(var2x).d());
            return var3x != var4x ? Integer.compare(var3x, var4x) : Integer.compare(var1x, var2x);
         }
      });
      return var7.isEmpty() ? -1 : (Integer)var7.get(0);
   }

   private static boolean steals(Recovered_2k.Transfer var0) {
      return var0 == Recovered_2k.Transfer.STEAL || var0 == Recovered_2k.Transfer.STEAL_ALL;
   }

   private boolean chosen(zx var1, Recovered_2k.Transfer var2) {
      if (var1 == null || kept(var1)) {
         return false;
      }

      if (var2 != Recovered_2k.Transfer.DEPOSIT_ALL && var2 != Recovered_2k.Transfer.STEAL_ALL) {
         zw var3 = var1.b();
         if (var3 == zy.bO) {
            return this.emeralds.getBoolean();
         } else if (var3 == zy.i) {
            return this.diamonds.getBoolean();
         } else if (var3 == zy.k) {
            return this.gold.getBoolean();
         } else if (var3 == zy.j) {
            return this.iron.getBoolean();
         } else if (var3 == zy.bL) {
            return this.fireballs.getBoolean();
         } else if (var3 instanceof aay) {
            return this.swords.getBoolean();
         } else {
            return var3 instanceof yo ? this.blocks.getBoolean() : this.other.getBoolean();
         }
      } else {
         return true;
      }
   }

   private static boolean kept(zx var0) {
      zw var1 = var0.b();
      return var1 == zy.m || var1 == zy.aQ || var1 instanceof aap || var1 instanceof aag || var1 instanceof yl;
   }

   private static int priority(zx var0) {
      if (var0 == null) {
         return 6;
      } else {
         zw var1 = var0.b();
         if (var1 == zy.bO) {
            return 0;
         } else if (var1 == zy.i) {
            return 1;
         } else if (var1 == zy.k) {
            return 3;
         } else if (var1 == zy.j) {
            return 4;
         } else {
            return var1 instanceof yo ? 5 : 2;
         }
      }
   }

   private static boolean fitsInInventory(zx var0) {
      ave var1 = ave.A();
      if (var1.h.bi.j() != -1) {
         return true;
      }

      for (zx var5 : var1.h.bi.a) {
         if (sameKind(var5, var0) && var5.b < var5.c()) {
            return true;
         }
      }

      return false;
   }

   private static boolean fitsIn(og var0, zx var1) {
      for (int var2 = 0; var2 < var0.o_(); var2++) {
         zx var3 = var0.a(var2);
         if (var3 == null || sameKind(var3, var1) && var3.b < var3.c()) {
            return true;
         }
      }

      return false;
   }

   private static boolean sameKind(zx var0, zx var1) {
      return var0 != null && var1 != null && var0.b() == var1.b() ? (!var0.f() || var0.i() == var1.i()) && zx.a(var0, var1) : false;
   }

   private static boolean lootChestOpen() {
      ave var0 = ave.A();
      if (var0.h != null && var0.f != null && b.ownBedAlive() != null && var0.m instanceof ayr && var0.h.bk instanceof xo) {
         og var1 = ((xo)var0.h.bk).e();
         if (var1 != null && var1.l_()) {
            String var2 = var1.f_() == null ? "" : var1.f_().c();
            return var2 == null || var2.trim().isEmpty();
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private enum Transfer {
      DEPOSIT,
      STEAL,
      DEPOSIT_ALL,
      STEAL_ALL;
   }
}
