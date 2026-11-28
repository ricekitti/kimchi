package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.ListCard;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_49122968;

public final class Recovered_3q extends Mod implements HudMovable {
   private final Property traps;
   private final Property sharpness;
   private final Property protection;
   private final Property background;
   private final Property showTitle;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final List<String> trapQueue = new ArrayList<>();
   private String sharp;
   private String prot;

   public Recovered_3q(Configuration var1) {
      super(
         var1,
         S.d("2negRyRM/uCbPPp6V6W2f0ZdmkGII+rc", 1682574734),
         S.d("7SS7CX1KegURifiCiG8=", -1270390408),
         S.d("4DLL0eO3K6oqoQbK2iAkoSZKfY0007bmo0EFen37hqOQr7nAm+pj5ojRm2nnLXxRT82SnmV7lIHy7qnfPBKS+T9HJLQz+H6MmX8=", 751153836)
      );
      this.partOf(Recovered_1i.master(var1));
      this.traps = this.bool(
         S.d("V9uiXM2MvpI=", -1107034324),
         S.d("2c1PrKB1/eDYUA==", 1020324328),
         true,
         S.d("k1xRTlniWWKckdpEUatafttxyN7nCnOXuu5n5gT3nM7MJ0J/6SMD17b41tbLR8ET0diq78vc", 324163989)
      );
      this.sharpness = this.bool(
         S.d("UPXkeuNhvfw=", -1828370685),
         S.d("W8l+f3QscgaJjYNz2iYVNezZ", 139493833),
         true,
         S.d("f3afgq2B03jkYDVByE+zZCAgiEHtObSLrfKffdBUCwxICDYGqhtHzQTmAHMGX+5J3/fAcPuer6w=", 1106442147)
      );
      this.protection = this.bool(
         S.d("lcbzGF8wXKU=", 1105235362),
         S.d("AdGeHb+957LHoyAN1NYk/9Hnapc=", -1963753155),
         true,
         S.d("LKvrUQYX6xhAvsUPX8nOOh7EQdb4TloiIfjznYZin5OIQvWzDBJshwVb", -1220696302)
      );
      this.background = this.bool(
         S.d("5cxmGlrKBrE=", 178340640),
         S.d("262Kboyphk7UT3JGe1+WxHDUf/U=", -987453106),
         true,
         S.d("CdFnh3Z5YKEImx9Vf01PwDTSnmAk2A0ryFNoGafua6fWQk1rJhBPxt4TEaH+eA==", 1760279064)
      );
      this.showTitle = this.bool(
         S.d("zSsJusNzsxc=", 770456661),
         S.d("PzumUARuJuPFkg==", 979902403),
         true,
         S.d("tUbOQsvgQf0pPL8wJo0KUXntdrTl5UHVsr3TEO3USgHBn5MtEIMWzi8SIkTcqK62xh/POY5eCdBxMbZr6ZdpdAOt/wzVY3QL4lYVrIYE/eo=", 1772578457)
      );
      this.scale = var1.get(this.cat, S.d("oTgG0wYUHyL426UY0feyaCsi", 1549243793), 100, S.d("zJ9WOANHlLlm8A6BN+b+D4s1ncEOMQ3Q/hk=", -2062547489), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("U3vD49cfXsAlJnrR4fBYwy65A41uJu3I5anOHw==", -654758918),
         0.0,
         S.d("TCWjxMJUSTZgX/UOCJjdW5yBZnwhPumDkMmtXyMEVpw94kTJE92pInGrdhtYymTHRCPLy/yTaaSnZd4iM/9khXbCjNjTmIQdZ6E8Tw==", -1269376123),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("ADlo+Kz+vCccevBvXgU0LRkDrn7ED/g2nDwsAw==", 217239685),
         0.5,
         S.d("AVXdnJF20LgT4HI4HAq+jItFe9mFkS1X7oNYnxdFXRHl5QQ2n9EmoG5i9gHabGxtytkhYfZ4ZdASLfxXAl+kNyMJXrHQLot+", 918529492),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("bxK09cnw6xFa7OtYy3jnxQ==", -427617922) : null;
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.trapQueue.clear();
      this.sharp = null;
      this.prot = null;
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.on() && !BedWarsGame.running()) {
         this.forget();
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.on() && var1.message != null && var1.type != 2 && BedWarsGame.running()) {
         String var2 = C_49122968.m_43649046(var1.message.m_30058393());
         if (!var2.contains(S.d("QIc=", 424701708))) {
            if (!var2.contains(S.d("E7XFuMOVDzcp2FIpzQep+h7os0scJMgYD/Z8ty5II50Tpw==", -909392742))
               && !var2.contains(S.d("ziLUI2X67cpEoYkB9sU9viQDHSKRCmG/S9VXPT18z/ueuO+HCXqrmQ==", -430203838))) {
               int var3 = var2.indexOf(S.d("cU0oWLv54gj8eU2H+P6oU5iZ", 1838056920));
               if (var3 >= 0) {
                  String var4 = var2.substring(var3 + S.d("8kqI0VglTc+4wlmpoGdcYKoh", 388016468).length()).trim();
                  if (var2.contains(S.d("EHu4RD/z5Kw=", -2140289441))) {
                     this.trapQueue.add(var4.replace(S.d("aD2NeqfGe0g=", -1352878988), "").trim());
                  } else if (var2.contains(S.d("X6TGe4HB7VyLxdUHPfGRQZ6WLuQKQ+WSSsuk1BZFQos=", 680283943))) {
                     String var5 = var4.replace(S.d("58h+c+SUG3Iz+8eaH+qMW0Up+1bXFnBM0biCpCfS16A=", -1456254175), "").trim();
                     this.prot = var5.isEmpty() ? S.d("mMQ=", -909065807) : var5;
                  } else if (var2.contains(S.d("bSk6x80YMdmcmlP0i6iJZB2OX2UZ5La9Qk9MwbYoi5k=", -771001468))) {
                     this.sharp = S.d("/I0=", 565727520);
                  }
               }
            } else {
               if (!this.trapQueue.isEmpty()) {
                  this.trapQueue.remove(0);
               }
            }
         }
      }
   }

   private List<String> lines(List<String> var1, String var2, String var3) {
      ArrayList var4 = new ArrayList();
      if (this.traps.getBoolean()) {
         var4.add(
            var1.isEmpty()
               ? S.d("HIUm40GNvd9/MA8fiKPdCMOP+8eKInqG", -790521718)
               : S.d("c9sqWCfRw4OzavFu7S7/LQ==", 242989153)
                  + (String)var1.get(0)
                  + (var1.size() > 1 ? S.d("YeEOrkB6I5s8nA==", 187128883) + (var1.size() - 1) + S.d("+Gc=", -1414404523) : "")
         );
      }

      if (this.sharpness.getBoolean()) {
         var4.add(S.d("cOyymdBWh5c+JAimyFo=", -1858919697) + (var2 == null ? S.d("HmoGNl5CDULSbhhB", -1174534381) : S.d("hsSLtw==", -1398924292) + var2));
      }

      if (this.protection.getBoolean()) {
         var4.add(S.d("NlsuDvWrFlIL8st+", 1617562041) + (var3 == null ? S.d("bFVZTqMnDi6TrDZC", 826433065) : S.d("scIqkQ==", 2042467432) + var3));
      }

      return var4;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on()
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !var2.f_58088711.f_06955029
         && !(var2.f_70816363 instanceof HudEditor)
         && BedWarsGame.running()) {
         List var3 = this.lines(this.trapQueue, this.sharp, this.prot);
         if (!var3.isEmpty()) {
            C_23014920 var4 = var2.f_21497584;
            int[] var5 = ListCard.size(var4, this.title(), var3);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            C_37925375.m_55305366();
            C_37925375.m_36201038(var7[0], var7[1], 0.0F);
            C_37925375.m_77345436(var6, var6, 1.0F);
            ListCard.draw(var4, 0, 0, this.title(), var3, this.background.getBoolean());
            C_37925375.m_23590488();
         }
      }
   }

   private List<String> sample() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("kspdgo4z99wqcKBKtMz59tWMaLTUoSYYmkI=", 1189082470));
      return this.lines(var1, S.d("dDU=", -284421022), S.d("u88u1g==", -343712509));
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.0);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.5);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(C_23014920 var1) {
      return ListCard.size(Minecraft.m_20213497().f_21497584, this.title(), this.sample());
   }

   @Override
   public void drawPreview(C_23014920 var1, int var2, int var3) {
      ListCard.draw(Minecraft.m_20213497().f_21497584, var2, var3, this.title(), this.sample(), this.background.getBoolean());
   }

   @Override
   public boolean scalable() {
      return true;
   }

   @Override
   public float hudScale() {
      return this.scale.getInt(100) / 100.0F;
   }

   @Override
   public void setHudScale(float var1) {
      this.scale.set(Math.max(50, Math.min(200, Math.round(var1 * 100.0F))));
   }
}
