package com.snowy.inject;

import com.snowy.auth.S;
import java.util.HashMap;
import org.objectweb.asm.Type;

final class Hook {
   static final String HOOKS = S.d("/CZLnjlqFEPHI7vDjtu5Hl+iB4LYw//ZEv1GvN5ZpV2WX9ub2+z4OTANu6M0hoUMj8YJ1It8", 734273849);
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
      StringBuilder var2 = new StringBuilder(S.d("/2M=", -1911924368));
      if (var0 != null) {
         for (int var6 : var0) {
            var2.append(S.d("CA+GR24pclY9s6x7MN0mMQVIznDkmWGMVkSHUcDjcaYxGLuf", 1878331465));
         }
      }

      return var2.append(')').append(var1).toString();
   }

   static Hook at(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      return new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, descOf(var4, S.d("zyY=", 2101341732)));
   }

   static Hook atTyped(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("OdA=", 1372455359), false));
      var6.typed = true;
      return var6;
   }

   static Hook atTypedStatic(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("2MU=", 1016427796), true));
      var6.typed = true;
      return var6;
   }

   static Hook cancel(String var0, String var1, String var2, int[] var3, String var4) {
      return new Hook(
         var0, var1, var2, Hook.Kind.CANCEL_VOID_HEAD, var3, null, null, null, false, var4, typedDescOf(var2, var3, S.d("bro=", 1887671296), false)
      );
   }

   private static String typedDescOf(String var0, int[] var1, String var2, boolean var3) {
      HashMap var4 = new HashMap();
      int var5 = var3 ? 0 : 1;

      for (Type var9 : Type.getArgumentTypes(var0)) {
         var4.put(var5, var9.getSort() >= 9 ? S.d("G79Y60qSCnOrncxCWL3Iwf7vvJEw7UahnE5BHn7EhhxLpnjO", -1505481295) : var9.getDescriptor());
         var5 += var9.getSize();
      }

      StringBuilder var12 = new StringBuilder(S.d("lm0=", 435648680));
      if (var1 != null) {
         for (int var10 : var1) {
            String var11 = (String)var4.get(var10);
            var12.append(var11 != null ? var11 : S.d("6GmkLzDRzbQ8JS84oOj043Rj1Hocz30m6axkLwPc5Ufz3aid", 658983854));
         }
      }

      return var12.append(')').append(var2).toString();
   }

   static Hook around(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, false, var8, descOf(var4, S.d("sto=", -231236559)));
   }

   static Hook aroundOptional(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, true, var8, descOf(var4, S.d("F4E=", 1155609707)));
   }

   static Hook fieldRedirect(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String var7 = var5.startsWith(S.d("4jc=", -939776801)) ? S.d("niGhJru37RvxmTaBhadw3jfrE8niu8TBzps744IhhLWH+wnv", 989058229) : var5;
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
         S.d("WoFMvirN3NuyO8DVCWGOGby9C1MOTrrk/l0MMRHQH0+EBub7WlE4UA==", -1096392886) + var7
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
         S.d("v5A=", -1899915590) + var4 + S.d("Y3U=", 1086920872) + var4
      );
   }

   static Hook returnModify(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("YmiqRSDFi52OlDvLiZNUpZwAQGk+6BDTmokv/2uM657MpWepQKI=", 146372893));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("H6YkCbekZ/8L5VysIN7GrWrmMoU8TRKFeK9tFDof58N80WB+", 1840809791));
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
         var6.append(S.d("yMAUaD4p0Om7e1Ii59iM+/Hmx6lLddT+VsoojARV2B6UuL0dcPs=", 1979679624)).toString()
      );
   }

   static Hook headReturnOverride(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("b4Q=", 1814109097));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("iSwPDe4kdSZjtzw5OaIVR/mP09ZSrUAXbcXaWPHDdL9PMEKq", 29237812));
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
         var6.append(S.d("h0oe/Q2ok/PjtYEXNB+4AGAnOOLYUT+QQtKYVZODgUvyU+AfNXs=", 871102929)).toString()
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
