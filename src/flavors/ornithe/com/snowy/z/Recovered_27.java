package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.module.Mod;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_94584382;

public final class Recovered_27 extends Mod {
   private static Recovered_27 instance;
   private static final C_94584382 FAR = new C_94584382(1.0E9, 1.0E9, 1.0E9);

   public Recovered_27(Configuration var1) {
      super(
         var1,
         S.d("SMLrghxu7L5QJDte7AXLFXjH", -1953048635),
         S.d("TPkawVT3+EY3Yx8F", -1055343705),
         S.d("MF0CSHEp9iYDjuMyCL3fK8jPbzvX2I/gk6cjjNptJeVg7IYE4RQZALJi7NHW7/CxouA0tqhExtUZDfLijR/n/+FSiJErge1wxPntC2vt", -761049898)
      );
      instance = this;
   }

   @Override
   protected void onEnable() {
      reloadChunks();
   }

   @Override
   protected void onDisable() {
      reloadChunks();
   }

   private static void reloadChunks() {
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_48619021 != null && var0.f_26407825 != null) {
         var0.f_48619021.m_12518137();
      }
   }

   private static boolean active() {
      Recovered_27 var0 = instance;
      return var0 != null && var0.on();
   }

   public static C_94584382 cameraHit(C_24654288 var0) {
      return active() ? FAR : var0.f_94083482;
   }

   public static boolean skipOpaque() {
      return active();
   }
}
