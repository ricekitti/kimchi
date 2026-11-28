package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Weapons;
import java.util.Locale;
import org.lwjgl.input.Mouse;

public final class Recovered_44 extends Mod {
   private final Property holdDelay;
   private final Property hoverDelay;
   private final Property sneaking;
   private final Property notWithBlocks;
   private final Property notWhenTargeting;
   private final Property useWeapon;
   private final Property useTools;
   private final Property useBlocks;
   private final Property useOthers;
   private final Property[] kinds;
   private static final Object[][] KINDS = new Object[][]{
      {S.d("bdOSbOkl7xc=", -1401310234), afi.C},
      {S.d("hjvGVRYB4n4=", 1144692958), afi.L},
      {S.d("uO0O3zC/cs4=", -479088974), afi.cu, afi.cz},
      {S.d("Ttfq3kFe7C4=", 214671255), afi.f, afi.r, afi.s},
      {S.d("KFPUkGV4y9YOeQdR8cwEdLCu", 107340253), afi.bH},
      {S.d("B+S2QW7/LWDqCIt+RV+VxQ==", -1064678245), afi.Z},
      {S.d("SzF7pMy6wEv0UA==", -1268842739), afi.w, afi.cG, afi.bj, afi.cH},
      {S.d("lPe+t4Nda50PlX2GUnE=", -901713468), afi.au}
   };
   private final Property switchBack;
   private int previousSlot;
   private int toolSlot;
   private long heldSince;
   private cj hovered;
   private long hoveredSince;

   public Recovered_44(Configuration var1) {
      super(
         var1,
         S.d("UOzXw3jF728eTumK36SM1LcV", -82210611),
         S.d("7O5lxLRo6WQiCZUq", -1262081359),
         S.d(
            "4Xru8JW2HswejA+g89KahWgwLGqJ4c4PyM8b/06IZYhbLIOb9Fy4zjJEig14coipDoJFgCd0ajnOelzII5vONdK+3XiioXIs81vkCDiHkV+lkjdF3gTqWczV+DJ1JqJ6XmPpeA==",
            -358996307
         )
      );
      this.kinds = new Property[KINDS.length];
      this.previousSlot = -1;
      this.toolSlot = -1;
      this.holdDelay = this.num(
         S.d("rJyB1r2tOReFEVZD", -1315963610),
         S.d("9afa7LPi+N1D8zc45BCobp2w/X8=", -1643469831),
         0,
         0,
         1000,
         S.d("W6v5Mw==", 919599733),
         S.d("pS1EisS4uX4HCCVDCn3OqOQwblHTkBNioJSewTaaWzWRuGdl//1bVTW6HpRRXN3sTbNt3hlaSIgYnTrWmatOG0DerYbAPpsz7GMYirpJ+5p5UAUkxrrcKf6g", 139266741)
      );
      this.hoverDelay = this.num(
         S.d("R2wUR2H5FvN90Sic", -1259555122),
         S.d("aG6GS6OL7qj/h/gZxlxddW9syGtVLg==", 1710233504),
         0,
         0,
         1000,
         S.d("e4CMrg==", -639049951),
         S.d("Jdt4XYKZZA/J1pC3R6GnpzpngsJ1mErgJoldzR8lIqKK27xaim+P/aNsRkq80A7LeeYXyxH0n6ozA2iRnM+gqnWjT8Z+kBzIheeBIVplGBcNt2CkZ5JT2IrUcww=", -1331311835)
      );
      this.sneaking = this.bool(
         S.d("M8XFpmuVNvYhJYmuJTRtOkxcZjc=", -1936840026),
         S.d("hYvmR6a/NWGX7N1RwodoIsAeF6FQzL7UgH6/Y79+2xze3ZcLVQI=", 117912464),
         false,
         S.d("N0IS/Ke6QrnNpZJFBNkVqXVHim/OyMfqPNf3lxyLo/hcCpGH9wx6QQ==", 1599463779)
      );
      this.notWithBlocks = this.bool(
         S.d("5OFVYO/n18M+RmwDWX01SRpwnIw=", -1485546681),
         S.d("XGYQAzTl/vEAzG28IksMkkRJLbQi71qCa7rT3WRWxMa/itGu", 2034579153),
         false,
         S.d("SPofqrWPj2Wgn1Y6Q5i06+zHnkMPNfPIGTWkCXEP5TJvxZWKvO22XIO0WEA0QKbMIjA=", 1623666446)
      );
      this.notWhenTargeting = this.bool(
         S.d("/7Ftv93TScpTJSDfBvBi21dDLz0=", 645197834),
         S.d("PwMm59+f1sTdc6py/h/OUK8eqTuO9G1QwodWcFi8sMUmxDsO", -1122065503),
         false,
         S.d("SDHImZd/vUSbXW5FYcRPRXLU/pyihnBiDpf//TojWBobfDTi9eOc36AGU/3S3JDjCipHFwupzSF8a4Z+yofEQcn3ugI=", -2043781334)
      );
      this.useWeapon = this.bool(
         S.d("HxXvUVW1HMiLvX1eQbCEFUbQsx0BePwCZNIe1opyFRZ/xQ==", -151705811),
         S.d("BEEltpt6MwwMpDRW", -1761855032),
         true,
         S.d(
            "c7N3V7RG8CEJnzC9oYMy2/q4Ya+1tSzjXV8Teq9utuLMG85iNUXIfXqe6fYxrJxf2xpIkeNnQxutdmkI1YwWwfwtNn7jGec8kDfFkgbXJ5Q0PWUoYzKkcwn8q9TYEJzhfhg=", -1360014743
         )
      );
      this.useTools = this.bool(
         S.d("esxCsZlqJecfItJSlg5wgQ+wGmc8aZlGa5EQYFpe1B8Abg==", 263145133),
         S.d("D/agIACLWRXaqA==", -959404445),
         true,
         S.d("DysBa8K2LZ1Phxt3Pa4trXASl/W6c++vFl91tkCwc377fR0JHo4BuGSgLJsNE5wYYtKSHKFk0B/MN8SH8q1BQn9EnuSFrWQ31G0hjRd61nvc71jnmy9ld3TDhQ8=", 992927545)
      );
      this.useBlocks = this.bool(
         S.d("HkdnzKdk2A2VjTB0tgJFQQI7Kr8Iy8gMPZQHW6U+oRbCrg==", 992460600),
         S.d("T9zXZEfEhF7ff5JJ", 596106005),
         true,
         S.d("gXYKno3kqVnCI7FyRl2ALhJKtW4HpFyG+KZd97/2ikcrtZYCIVEwlxFkahg8QUdqqHUAmdCD2jk=", 248025432)
      );
      this.useOthers = this.bool(
         S.d("QL6WQ7pexZOXjgAF1SuiLI9tJI5gNC1gaIMnAQLGT36ryA==", -2145631965),
         S.d("GBhQruZPi/A6o1hq", -84912642),
         true,
         S.d(
            "KOzEmZCfumGuv/ukd0037Vgzu4D47+s3fix6d/SwDYqlUZtCZ2kCj2yM8CXRijjkzqFauDRVt+8fBaKSy9HjY5oLQP3zV5RGf5aLksQXYQNhhVgXjaQswZ/hG6jdaOVKnqaKkJTOsdvOTZ4E+skPDUUmEzgFH36M",
            -44558649
         )
      );
      var1.getCategory(this.cat).remove(S.d("zEXM/fXk6L7CJTn3", -170816255));

      for (int var2 = 0; var2 < KINDS.length; var2++) {
         String var3 = (String)KINDS[var2][0];
         this.kinds[var2] = this.bool(
            S.d("5Ux/QtD4igp9yzwg", 126840575),
            var3,
            false,
            S.d("ng0G5FEO6TXfdNdYIGzYPRUf", -1135985354)
               + var3.toLowerCase(Locale.ROOT)
               + S.d("6i806NhP9eOJmnSJugQhKc/tP7FO8poHOgomyGuw3bUgTnqCBAnewmCcEB5VYA==", 1034255598)
         );
      }

      this.switchBack = this.bool(
         S.d("2vuyIntjiiU=", -1888210451),
         S.d("WOzMvmwOJ0tr3OQx677z7W5DiUy1/w==", 1302886840),
         true,
         S.d("8oJv+JdS4kOqEP0ew5c7snRJwNZS8xe9+YYSoH50i5Le/9pllnNWG8hPVlrF52pvHmtGBL5eE62ea4U+MI7UOwV0viekWg==", 157363034)
      );
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && this.on()) {
         bew var3 = var2.h;
         if (var3 != null && var2.f != null && var2.m == null && var2.w && var3.bA.e && !Claims.blocked(this, Claims.Resource.SLOT)) {
            long var4 = System.currentTimeMillis();
            boolean var6 = Mouse.isButtonDown(0) || var2.t.ai.d();
            this.heldSince = var6 ? (this.heldSince == 0L ? var4 : this.heldSince) : 0L;
            auh var7 = var2.s;
            cj var8 = var7 != null && var7.a == auh.a.b ? var7.a() : null;
            if (var8 == null || !var8.equals(this.hovered)) {
               this.hovered = var8;
               this.hoveredSince = var4;
            }

            if (this.toolSlot >= 0 && var3.bi.c != this.toolSlot) {
               this.previousSlot = var3.bi.c;
               this.toolSlot = -1;
            }

            if (var8 != null
               && var6
               && !var3.bS()
               && (!this.sneaking.getBoolean() || var3.av())
               && var4 - this.heldSince >= this.holdDelay.getInt(0)
               && var4 - this.hoveredSince >= this.hoverDelay.getInt(0)
               && (!this.notWhenTargeting.getBoolean() || !Recovered_20.hasTarget())) {
               int var9 = this.previousSlot >= 0 ? this.previousSlot : var3.bi.c;
               zx var10 = var3.bi.a[var9];
               if (this.notWithBlocks.getBoolean() && var10 != null && var10.b() instanceof yo) {
                  this.restore(var2);
               } else if (!this.allowsHeld(var10)) {
                  this.restore(var2);
               } else {
                  afh var11 = var2.f.p(var8).c();
                  if (var11.t() != arm.a && !(var11.g(var2.f, var8) < 0.0F)) {
                     if (!this.listed(var11)) {
                        this.restore(var2);
                     } else {
                        int var12 = bestSlot(var3, var11, var9);
                        if (var12 >= 0) {
                           if (var12 != var3.bi.c) {
                              if (this.previousSlot < 0) {
                                 this.previousSlot = var3.bi.c;
                              }

                              setSlot(var2, var12);
                           }

                           this.toolSlot = var12;
                        }
                     }
                  }
               }
            } else {
               this.restore(var2);
            }
         } else {
            this.restore(var2);
         }
      }
   }

   private boolean allowsHeld(zx var1) {
      if (var1 == null) {
         return this.useOthers.getBoolean();
      }

      zw var2 = var1.b();
      if (!(var2 instanceof aay) && (!Weapons.isWeapon(var1) || var2 instanceof za)) {
         if (var2 instanceof za) {
            return this.useTools.getBoolean();
         } else {
            return var2 instanceof yo ? this.useBlocks.getBoolean() : this.useOthers.getBoolean();
         }
      } else {
         return this.useWeapon.getBoolean();
      }
   }

   private boolean listed(afh var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < KINDS.length; var3++) {
         if (this.kinds[var3].getBoolean()) {
            var2 = true;

            for (int var4 = 1; var4 < KINDS[var3].length; var4++) {
               if (KINDS[var3][var4] == var1) {
                  return true;
               }
            }
         }
      }

      return !var2;
   }

   private static int bestSlot(bew var0, afh var1, int var2) {
      float var3 = speed(var0.bi.a[var2], var1);
      boolean var4 = harvests(var0.bi.a[var2], var1);
      int var5 = var2;

      for (int var6 = 0; var6 < 9; var6++) {
         zx var7 = var0.bi.a[var6];
         float var8 = speed(var7, var1);
         boolean var9 = harvests(var7, var1);
         if (var9 && !var4 || var9 == var4 && var8 > var3 + 0.01F) {
            var5 = var6;
            var3 = var8;
            var4 = var9;
         }
      }

      return var5;
   }

   private static float speed(zx var0, afh var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = var0.a(var1);
      if (var2 > 1.0F) {
         int var3 = ack.a(aci.r.B, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private static boolean harvests(zx var0, afh var1) {
      return var1.t().l() || var0 != null && var0.b(var1);
   }

   private void restore(ave var1) {
      if (this.previousSlot >= 0 && var1.h != null && this.switchBack.getBoolean()) {
         setSlot(var1, this.previousSlot);
      }

      this.previousSlot = -1;
      this.toolSlot = -1;
   }

   private static void setSlot(ave var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var0.h.bi.c != var1) {
         var0.h.bi.c = var1;
         GameAccess.syncHeldItem(var0.c);
      }
   }

   @Override
   protected void onDisable() {
      this.restore(ave.A());
      this.heldSince = 0L;
      this.hovered = null;
   }
}
