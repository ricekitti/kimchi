package com.snowy.script;

import ew.a;
import java.util.ArrayList;
import java.util.List;

public class Message {
   final fa component;

   public Message(String var1) {
      this.component = new fa(ScriptDefaults.util.color(var1));
   }

   Message(fa var1) {
      this.component = var1;
   }

   public void append(String var1) {
      this.component.a(new fa(ScriptDefaults.util.color(var1)));
   }

   public void appendStyle(String var1, String var2, String var3, String var4) {
      fa var5 = new fa(ScriptDefaults.util.color(var1));
      ez var6 = new ez();
      if (var2 != null) {
         var6.a(new ew(a.a, new fa(ScriptDefaults.util.color(var2))));
      }

      if (var3 != null && var4 != null) {
         et.a var7 = et.a.a(var3.toLowerCase());
         if (var7 != null) {
            var6.a(new et(var7, var4));
         }
      }

      var5.a(var6);
      this.component.a(var5);
   }

   public List<Message> getSiblings() {
      ArrayList var1 = new ArrayList();

      for (eu var3 : this.component.a()) {
         if (var3 instanceof fa) {
            var1.add(new Message((fa)var3));
         }
      }

      return var1;
   }

   public String getStyle() {
      return this.component.b().k();
   }

   public String getText() {
      return this.component.e();
   }

   @Override
   public String toString() {
      return this.component.d();
   }
}
