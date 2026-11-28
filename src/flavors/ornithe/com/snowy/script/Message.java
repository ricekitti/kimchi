package com.snowy.script;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.unmapped.C_47749898;
import net.minecraft.unmapped.C_50927867;
import net.minecraft.unmapped.C_63482794;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_95231345;
import net.minecraft.unmapped.C_47749898.C_56863378;
import net.minecraft.unmapped.C_63482794.C_03200280;

public class Message {
   final C_69136080 component;

   public Message(String var1) {
      this.component = new C_69136080(ScriptDefaults.util.color(var1));
   }

   Message(C_69136080 var1) {
      this.component = var1;
   }

   public void append(String var1) {
      this.component.m_17670681(new C_69136080(ScriptDefaults.util.color(var1)));
   }

   public void appendStyle(String var1, String var2, String var3, String var4) {
      C_69136080 var5 = new C_69136080(ScriptDefaults.util.color(var1));
      C_50927867 var6 = new C_50927867();
      if (var2 != null) {
         var6.m_34059425(new C_47749898(C_56863378.f_02587035, new C_69136080(ScriptDefaults.util.color(var2))));
      }

      if (var3 != null && var4 != null) {
         C_03200280 var7 = C_03200280.m_53405271(var3.toLowerCase());
         if (var7 != null) {
            var6.m_77998104(new C_63482794(var7, var4));
         }
      }

      var5.m_37197707(var6);
      this.component.m_17670681(var5);
   }

   public List<Message> getSiblings() {
      ArrayList var1 = new ArrayList();

      for (C_95231345 var3 : this.component.m_45452323()) {
         if (var3 instanceof C_69136080) {
            var1.add(new Message((C_69136080)var3));
         }
      }

      return var1;
   }

   public String getStyle() {
      return this.component.m_07293437().m_14407900();
   }

   public String getText() {
      return this.component.m_88189027();
   }

   @Override
   public String toString() {
      return this.component.m_42269114();
   }
}
