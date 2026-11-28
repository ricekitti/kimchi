package com.snowy.script;

import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_39385348;
import net.minecraft.unmapped.C_39385348.C_47412649;

public class C0B extends CPacket {
   public String action;
   public int horsePower;

   public C0B(String var1, int var2) {
      this.action = var1;
      this.horsePower = var2;
   }

   @Override
   C_03562565<?> toMinecraft() {
      return new C_39385348(Minecraft.m_20213497().f_28396371, C_47412649.valueOf(this.action), this.horsePower);
   }
}
