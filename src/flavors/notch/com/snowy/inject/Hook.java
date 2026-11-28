package com.snowy.inject;

import com.snowy.auth.S;
import java.util.HashMap;
import org.objectweb.asm.Type;

final class Hook {
   static final String HOOKS = S.d("yIX4JLe5jeZtuq0lSalqJeXBd5UHDv0CJSTFXsolg7QHsNS6lZd64S0/8+1nD70RyxPW4tYh", 1102760911);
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
      StringBuilder var2 = new StringBuilder(S.d("y+k=", 1315618));
      if (var0 != null) {
         for (int var6 : var0) {
            var2.append(S.d("ZoZja2TqtHHp51HX49Y+/rzExs5VrGjdpH5fnU5Bk4xxUc+Z", -1747852486));
         }
      }

      return var2.append(')').append(var1).toString();
   }

   static Hook at(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      return new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, descOf(var4, S.d("jJY=", -1571794474)));
   }

   static Hook atTyped(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("fSM=", -1044373558), false));
      var6.typed = true;
      return var6;
   }

   static Hook atTypedStatic(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5) {
      Hook var6 = new Hook(var0, var1, var2, var3, var4, null, null, null, false, var5, typedDescOf(var2, var4, S.d("FQw=", -769335418), true));
      var6.typed = true;
      return var6;
   }

   static Hook cancel(String var0, String var1, String var2, int[] var3, String var4) {
      return new Hook(
         var0, var1, var2, Hook.Kind.CANCEL_VOID_HEAD, var3, null, null, null, false, var4, typedDescOf(var2, var3, S.d("1VI=", -1781156757), false)
      );
   }

   private static String typedDescOf(String var0, int[] var1, String var2, boolean var3) {
      HashMap var4 = new HashMap();
      int var5 = var3 ? 0 : 1;

      for (Type var9 : Type.getArgumentTypes(var0)) {
         var4.put(var5, var9.getSort() >= 9 ? S.d("eJHm+DsoU9NVAVqfEHwDY2uGmVZPGcDELS97KwrjFHpwH1W3", 1012712565) : var9.getDescriptor());
         var5 += var9.getSize();
      }

      StringBuilder var12 = new StringBuilder(S.d("Zd0=", -1996659131));
      if (var1 != null) {
         for (int var10 : var1) {
            String var11 = (String)var4.get(var10);
            var12.append(var11 != null ? var11 : S.d("odtvRYn49QUOTt7xEdxk3VsMYQWo2LQGo9V8Csb9DRFbe580", 1342041181));
         }
      }

      return var12.append(')').append(var2).toString();
   }

   static Hook around(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, false, var8, descOf(var4, S.d("nOg=", -1774721794)));
   }

   static Hook aroundOptional(String var0, String var1, String var2, Hook.Kind var3, int[] var4, String var5, String var6, String var7, String var8) {
      return new Hook(var0, var1, var2, var3, var4, var5, var6, var7, true, var8, descOf(var4, S.d("I0Q=", 1220131365)));
   }

   static Hook fieldRedirect(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String var7 = var5.startsWith(S.d("I4g=", -1586537269)) ? S.d("TclRLUMQ1zajRrz3JPoektew6gQjYZ0Ctsk75ZZ9H5IdE/74", -176507488) : var5;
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
         S.d("Asz5PQO5ONHYAx3qCyBWqPQdLOKJS+ZwnuT6VAcuW8vcCBYYRigheQ==", -429968293) + var7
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
         S.d("VBg=", -515489541) + var4 + S.d("5C8=", 1498945313) + var4
      );
   }

   static Hook returnModify(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("UNRtTyNjynJNGDEpZE2C5m7E1qVKLi0fMYxsft8kglKZmzD+EJs=", 1866620874));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("9t9ftWL/V9XU3XxLlhMxSCYJgsQa/bUqcc0w7ikFzv+CrE1W", -583339077));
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
         var6.append(S.d("K0Dbs4G1vyJhzfnGhmx5pw2na1wAlMIdpt4TpVjT3bdWkbqpTx0=", 1184280524)).toString()
      );
   }

   static Hook headReturnOverride(String var0, String var1, String var2, int[] var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder(S.d("B8Y=", -1536716913));
      if (var3 != null) {
         for (int var10 : var3) {
            var6.append(S.d("hVlYqQd1SnbLfduVIOZnPGZetxRp9sx+tr+BVSMdXkqphuTi", 1803965410));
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
         var6.append(S.d("jA2s7OnbRULOK1FO90FY7prMJa17rftxMppKPdE+0YdS0zLM9hk=", 1212615640)).toString()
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
