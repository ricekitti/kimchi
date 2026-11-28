package com.snowy.script;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent.Action;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

public class Message {
   final ChatComponentText component;

   public Message(String var1) {
      this.component = new ChatComponentText(ScriptDefaults.util.color(var1));
   }

   Message(ChatComponentText var1) {
      this.component = var1;
   }

   public void append(String var1) {
      this.component.func_150257_a(new ChatComponentText(ScriptDefaults.util.color(var1)));
   }

   public void appendStyle(String var1, String var2, String var3, String var4) {
      ChatComponentText var5 = new ChatComponentText(ScriptDefaults.util.color(var1));
      ChatStyle var6 = new ChatStyle();
      if (var2 != null) {
         var6.func_150209_a(new HoverEvent(Action.SHOW_TEXT, new ChatComponentText(ScriptDefaults.util.color(var2))));
      }

      if (var3 != null && var4 != null) {
         net.minecraft.event.ClickEvent.Action var7 = net.minecraft.event.ClickEvent.Action.func_150672_a(var3.toLowerCase());
         if (var7 != null) {
            var6.func_150241_a(new ClickEvent(var7, var4));
         }
      }

      var5.func_150255_a(var6);
      this.component.func_150257_a(var5);
   }

   public List<Message> getSiblings() {
      ArrayList var1 = new ArrayList();

      for (IChatComponent var3 : this.component.func_150253_a()) {
         if (var3 instanceof ChatComponentText) {
            var1.add(new Message((ChatComponentText)var3));
         }
      }

      return var1;
   }

   public String getStyle() {
      return this.component.func_150256_b().func_150218_j();
   }

   public String getText() {
      return this.component.func_150261_e();
   }

   @Override
   public String toString() {
      return this.component.func_150254_d();
   }
}
