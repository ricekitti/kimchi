package com.snowy.inject;

import com.snowy.auth.S;
import java.util.HashMap;
import org.objectweb.asm.Type;

final class Hook {
   static final String HOOKS = S.d("dglPlij2mc42Ct74lwSZVxHKLG7qSbPf6pbcFijzwUKQxajDK9y6Qql/XHW8dStmeYUFKD+3", -1710855859);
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
      StringBuilder var2 = new StringBuilder(S.d("Df8=", 110250563));
      if (var0 != null) {
         for (int var6 : var0) {
            var2.append(S.d("JtTLw3DEiYgiAT/OVjcMea0z0SrHQLYzoLJuq7bQL2ESpomh", 418587987));
         }
      }

      return var2.append(')').append(var1).toString();
   }

   static Hook at(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      return new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, descOf(var4, S.d("Fso=", 132313721)));
   }

   static Hook atTyped(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("4wk=", 1958265506), false));
      var6.typed = true;
      return var6;
   }

   static Hook atTypedStatic(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("PKI=", 1109774571), true));
      var6.typed = true;
      return var6;
   }

   static Hook cancel(String var0, String var1, String var2, int[] var3, String var4) {
      return new Hook(
         var0, var1, var2, Hook.Kind.CANCEL_VOID_HEAD, var3, null, null, null, false, var4, typedDescOf(var2, var3, S.d("Ef0=", 1968135406), false)
      );
   }

   private static String typedDescOf(String var0, int[] var1, String var2, boolean var3) {
      HashMap var4 = new HashMap();
      int var5 = var3 ? 0 : 1;

      for (Type var9 : Type.getArgumentTypes(var0)) {
         var4.put(var5, var9.getSort() >= 9 ? S.d("QWXQXhmCNTo2i5r9wne0EPXvltM42OB5EsokfXD+sGuJlah3", -222857672) : var9.getDescriptor());
         var5 += var9.getSize();
      }

      StringBuilder var12 = new StringBuilder(S.d("RJQ=", 1913822360));
      if (var1 != null) {
         for (int var10 : var1) {
            String var11 = (String)var4.get(var10);
            var12.append(var11 != null ? var11 : S.d("ux1JQpjXg3qVF5+wpQqAvLCUISay0rKoY7LzeVKhhI+vxCKH", -1943575109));
         }
      }

      return var12.append(')').append(var2).toString();
   }

   static Hook around(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, false, var8, descOf(var4, S.d("co8=", -841905047)));
   }

   static Hook aroundOptional(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, true, var8, descOf(var4, S.d("/zk=", -837847075)));
   }

   static Hook fieldRedirect(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String var7 = var5.startsWith(S.d("2t0=", -374204182)) ? S.d("hHbgENswCeJ/d22THbpDmO904HJFm9WkRQr4Qle5QRm/BXVs", -1575062880) : var5;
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
         S.d("H6YRsUXOll3CJe2IPHsaGVuuSUvRaS0PqLRxvBmALpf2ypiS9sUC3w==", 2082855944) + var7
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
         S.d("3sY=", 1151474063) + var4 + S.d("7CA=", -1110318338) + var4
      );
   }

   static Hook returnModify(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("pPO3OtxYwZWJdwUzrwRRlPKGKhpPpIhqsTdGVZa3zPkSulikIjs=", 1466105460));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("+j0+G/f0kNRTb9zmWKZKnGT2rMUeKP14Sp7KFGXdURhuLU7l", -708436006));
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
         var6.append(S.d("X1oyqD9T5bZHHcpnwS8raciYysNwbajCvLE7d4abjhCSEiT9YR4=", -521126273)).toString()
      );
   }

   static Hook headReturnOverride(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("Qr8=", 1979059481));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("DqZmcmP7Mb+LGuY4+zWmKIGxkqXeJ+Ipagqw3quMUnd39aJ3", -1016093752));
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
         var6.append(S.d("j88q+05swYOe7bMZmXDw+NINd0gdQw1XZrROsw+r+clmtqIrxzM=", -45874898)).toString()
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
