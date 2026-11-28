package com.snowy.inject;

import com.snowy.auth.S;
import java.util.HashMap;
import org.objectweb.asm.Type;

final class Hook {
   static final String HOOKS = S.d("uLnU0+fd20akWpJOnMwt5lTqhhN96cum35DUFSvJVVHKA//7bihdEGP96VbipcMLRGMC/aur", 1424714484);
   private static final int[] NONE = new int[0];
   final String owner;
   final String method;
   final String desc;
   final Hook.Kind kind;
   final int[] args;
   final String refOwner;
   final String refName;
   final String refDesc;
   final boolean optional;
   boolean optionalTarget;
   boolean typed;
   boolean propagateToSubclasses;
   String ldcArg;
   final String hookMethod;
   final String hookDesc;

   Hook asOptionalTarget() {
      this.optionalTarget = true;
      return this;
   }

   Hook onSubclasses() {
      this.propagateToSubclasses = true;
      return this;
   }

   Hook withLdc(String var1) {
      this.ldcArg = var1;
      return this;
   }

   private Hook(
      String var1, String var2, String var3, Hook.Kind var4, int[] var5, String var6, String var7, String var8, boolean var9, String var10, String var11
   ) {
      this.owner = var1;
      this.method = var2;
      this.desc = var3;
      this.kind = var4;
      this.args = var5 == null ? NONE : var5;
      this.refOwner = var6;
      this.refName = var7;
      this.refDesc = var8;
      this.optional = var9;
      this.hookMethod = var10;
      this.hookDesc = var11;
   }

   private static String descOf(int[] var0, String var1) {
      StringBuilder var2 = new StringBuilder(S.d("+M8=", 2021450098));
      if (var0 != null) {
         for (int var6 : var0) {
            var2.append(S.d("ofzyE2+1uuulkkgmVgU/EANq0L/MC0seDx0s2lX/I0qJW0ef", 1341007834));
         }
      }

      return var2.append(')').append(var1).toString();
   }

   static Hook at(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      return new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, descOf(var4, S.d("t9Q=", 399048862)));
   }

   static Hook atTyped(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("H+0=", 1049765435), false));
      var6.typed = true;
      return var6;
   }

   static Hook atTypedStatic(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("WOg=", -1287528480), true));
      var6.typed = true;
      return var6;
   }

   static Hook cancel(String var0, String var1, String var2, int[] var3, String var4) {
      return new Hook(
         var0, var1, var2, Hook.Kind.CANCEL_VOID_HEAD, var3, null, null, null, false, var4, typedDescOf(var2, var3, S.d("fko=", 1806253245), false)
      );
   }

   private static String typedDescOf(String var0, int[] var1, String var2, boolean var3) {
      HashMap var4 = new HashMap();
      int var5 = var3 ? 0 : 1;

      for (Type var9 : Type.getArgumentTypes(var0)) {
         var4.put(var5, var9.getSort() >= 9 ? S.d("yATwXXB33wpxZSeF+K2WhLR96KQVDT5q2WdqUsvUq0S/UHUS", 2073791479) : var9.getDescriptor());
         var5 += var9.getSize();
      }

      StringBuilder var12 = new StringBuilder(S.d("lmA=", 1500455933));
      if (var1 != null) {
         for (int var10 : var1) {
            String var11 = (String)var4.get(var10);
            var12.append(var11 != null ? var11 : S.d("7SnfGIT7hDo/BKerGNpL+GG1PCv3zLnixUeszrgZT2wN/2Vq", -2129300800));
         }
      }

      return var12.append(')').append(var2).toString();
   }

   static Hook around(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, false, var8, descOf(var4, S.d("eIg=", 888248195)));
   }

   static Hook aroundOptional(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, true, var8, descOf(var4, S.d("ynM=", -1636012188)));
   }

   static Hook fieldRedirect(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String var7 = var5.startsWith(S.d("SfI=", 1426080513)) ? S.d("R+VcY7q2E4q8H878EzUNCQ4evJK7wv0nb+UpOeIqtAML1Lis", 1510452053) : var5;
      return new Hook(
         var0,
         var1,
         var2,
         Hook.Kind.FIELD_REDIRECT,
         NONE,
         var3,
         var4,
         var5,
         false,
         var6,
         S.d("EabnZ4rfr/AHGEqm//c2rO0hACfzngHe0DuRUheD6mEKmKMChYDN5w==", -176850727) + var7
      );
   }

   static Hook localWrap(String var0, String var1, String var2, int var3, String var4, String var5) {
      return new Hook(
         var0,
         var1,
         var2,
         Hook.Kind.LOCAL_WRAP_HEAD,
         new int[]{var3},
         null,
         null,
         var4,
         false,
         var5,
         S.d("9Xs=", 438749536) + var4 + S.d("k7c=", -98152040) + var4
      );
   }

   static Hook returnModify(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("yjLROaQ8VGy8GbKlpSyyPd5oAZU7Gzkt2HMtNsXJXd20n00Fbiw=", -1056160420));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("DF5FFBe/QmwwmiAHsWzyedvOdQ/9yuGMfzEyeOdJnXQ1gJ3Q", 771113026));
         }
      }

      return new Hook(
         var0,
         var1,
         var2,
         Hook.Kind.RETURN_MODIFY,
         var3,
         var4,
         null,
         null,
         false,
         var5,
         var6.append(S.d("e10OSqPi+VGTzdSGicEP+J5th9um6vLI3FuJubZvLKJuMEgeGwA=", -464025023)).toString()
      );
   }

   static Hook headReturnOverride(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("ymo=", 879103398));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("wTQzVKySBDA04f20Kag7XvMjR9h3S0De67HA3MNjlA+vdskM", -1262433883));
         }
      }

      return new Hook(
         var0,
         var1,
         var2,
         Hook.Kind.HEAD_RETURN_OVERRIDE,
         var3,
         var4,
         null,
         null,
         false,
         var5,
         var6.append(S.d("fxCSBHhVuDAA6LP8cpDerf0BWxlkiXu2kehm8cMIUWTGdR6atRk=", -702145257)).toString()
      );
   }

   enum Kind {
      VOID_HEAD,
      VOID_RETURN,
      CANCEL_VOID_HEAD,
      AFTER_INVOKE,
      BEFORE_INVOKE,
      FIELD_REDIRECT,
      LOCAL_WRAP_HEAD,
      RETURN_MODIFY,
      HEAD_RETURN_OVERRIDE;
   }
}
