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
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;

public final class Recovered_1t extends Mod implements HudMovable {
   private static final String VOID = S.d("OSIg0+y7Kr2L9zMH", -1806888179);
   private static final Pattern FINAL_KILL = Pattern.compile(
      S.d(
         "g/D8uohguI4MV6onJ4wBL3C6QO/SqvSDXC4WSNwG8+iuRZatPRinf6m8GVJ5lpIpX2RAvx+4ZF92KzC8LK0lHbJdKodX0bgq8Vh5MMLnmGZTLjwocOafiXTw+WwXrhMc10GuwaBIE9f2LI2rI48=",
         -1981927947
      ),
      2
   );
   private static final Pattern NAME = Pattern.compile(
      S.d("I1INFUbURtHv3qMk0Hmh4lxHC1RCxcPKdNEuSXNoo918ozvPV2nZP6QhIzC60mmoQ7FfhFcRRa8E9GNNsuXgU91ADY6PDbRoiU2zOpye9NqFkCI1Jc9gLG4xs3HhqykCbc8=", 833509764), 2
   );
   private static final String TEAM_CODES = S.d("vgdPOoUrLlvrnQZimhY5wQ==", 1836542815);
   private final Property voidKills;
   private final Property teammatesOnly;
   private final Property background;
   private final Property showTitle;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Map<String, Integer> kills = new LinkedHashMap<>();

   public Recovered_1t(Configuration var1) {
      super(
         var1,
         S.d("saTfHas4eQJiITUrcs9plwhMBV325GxblyBQoWZH", 1806251132),
         S.d("t4A+bl5ckjMSB74md1o=", 71927423),
         S.d("JcklwywqtGOXqOTi4+w+ma4841+p9vnLLqzUNWWa/UnESJMuvcv5yAj4xG7ZlooEIoURh+bY5l/Wsg==", -723725003)
      );
      this.partOf(Recovered_2b.master(var1));
      this.voidKills = this.bool(
         S.d("J2rYBHxoyHmViw==", 1859065369),
         S.d("J/lqPTJF4fOlWCgas4lV81Ji/gM=", -1995236324),
         true,
         S.d("1NiLOKTWeUpHEB9wqQKhiVC9mGKf0HCwiDrMJdcmO8uYx6x9ZRz1iB5j/ufON6v4oAvZHGkO+2urDms2r+w=", -2139432706)
      );
      this.teammatesOnly = this.bool(
         S.d("YriX+3nuUmBDKw==", -262836433),
         S.d("hb5DH694Cu/B96PPVulXMujnWodATBdW9r4EWQ==", -628850087),
         false,
         S.d("D/nKRy4iOMul0iRyr/ujpJ614h1ljJJ6BJKs8bsmGRqadiJiAoydfVi+4tcm68vEIIa2dT8iT88/Zw==", 1439446536)
      );
      this.background = this.bool(
         S.d("Js6vuRQkQdo=", 1034698445),
         S.d("YFMVRxpVDj90WcPOXploWg/LfoE=", 477570834),
         true,
         S.d("8x2tY2+ncnOOg15GvkjU1m8NJ05DU0BaYEjHCy2PrGFj/6URUGzGtJX252sE0w==", -737928313)
      );
      this.showTitle = this.bool(
         S.d("WtbtzHJJz4g=", -1022040491),
         S.d("B2+SXB1DHkk2dQ==", -1745994958),
         true,
         S.d("LjBcdr6wHK0QIvM/kGKLmHRrtxoztnZ+5376ADiP3QWqug7M3BecWtpDY0pkp6yuWBwtdeD4QHXEWbHu7ki+tW6y3yzZxNkmeM2/kmSguRsQljCNkoA=", -1165803605)
      );
      this.scale = var1.get(this.cat, S.d("5GqPghaIKiWwCs9dI4BpdZZs", -1959922967), 100, S.d("g5OraLCxA+u8IPIiGgAAAAnuGwAwBPfFKis=", -1886843036), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("LbUOTNq5IE0qrBjvLvYcetJnauclFLIY+3uF4A==", -1221977716),
         0.0,
         S.d("Aq7WuBENyD12kZ1IUV/sOQ9eSzrW6Rof5GRSLh9UZ6Fll0u6hsIoxNGQ2ffxhQHZ7wjLduFVHd1h3eKRbWZoSrBynMavVdeMgQnzKw==", 2024339353),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("nee5fa/6Cv+rflXvef3iGpmrF8IJb/RhPxFqtQ==", 1505041974),
         0.3,
         S.d("BzuYr947fffL7HCcOEo0ur3QkLsdYyeYfN7dvvjtuMj/qm/9HRVvwQq3VedqsftX27sgquL+//LyNxvc2jk8NJm4YbR6AqWO", 1265573311),
         0.0,
         1.0
      );
      this.scale.global = true;
      this.hudX.global = true;
      this.hudY.global = true;
   }

   @Override
   protected void onEnable() {
      this.kills.clear();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.kills.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.on() && !this.kills.isEmpty() && !BedWarsGame.running()) {
         this.kills.clear();
      }
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.on() && var1.message != null && var1.type != 2 && BedWarsGame.running()) {
         String var2 = var1.message.getFormattedText();
         Matcher var3 = FINAL_KILL.matcher(var2);
         if (var3.find()) {
            ArrayList var4 = new ArrayList();
            Matcher var5 = NAME.matcher(var2.substring(0, var3.start()).trim());

            while (var5.find()) {
               char var6 = Character.toLowerCase(var5.group(1).charAt(0));
               if (S.d("u29QwsEEM3L6FV9XyI8OIg==", 685403798).indexOf(var6) >= 0) {
                  var4.add(new String[]{String.valueOf(var6), var5.group(2)});
               }
            }

            if (!var4.isEmpty()) {
               String[] var8 = (String[])var4.get(var4.size() - 1);
               if (S.d("x55/BMCjQ0Q=", -1402492093).equalsIgnoreCase(var8[1])) {
                  if (this.voidKills.getBoolean()) {
                     this.add(S.d("9diHmaN2RCXpRg/F", 1314481276));
                  }
               } else {
                  if (this.teammatesOnly.getBoolean()) {
                     String var7 = Teams.ownColour(Minecraft.getMinecraft());
                     if (var7 == null || var7.isEmpty() || Character.toLowerCase(var7.charAt(var7.length() - 1)) != var8[0].charAt(0)) {
                        return;
                     }
                  }

                  this.add(S.d("VT0=", -1949598423) + var8[0] + var8[1]);
               }
            }
         }
      }
   }

   private void add(String var1) {
      Integer var2 = this.kills.get(var1);
      this.kills.put(var1, var2 == null ? 1 : var2 + 1);
   }

   private List<String> lines(Map<String, Integer> var1) {
      ArrayList var2 = new ArrayList(var1.entrySet());
      Collections.sort(var2, new Comparator<Entry<String, Integer>>() {
         public int compare(Entry<String, Integer> var1, Entry<String, Integer> var2x) {
            return (Integer)var2x.getValue() - (Integer)var1.getValue();
         }
      });
      ArrayList var3 = new ArrayList();

      for (Entry var5 : var2) {
         if (!S.d("BsDf0p5aFtp3wPhJ", 1626597864).equals(var5.getKey()) || this.voidKills.getBoolean()) {
            var3.add((String)var5.getKey() + S.d("Rh4IKxkvxmkj/BUL", -6512117) + var5.getValue());
         }
      }

      return var3;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.on()
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !var2.gameSettings.hideGUI
         && !(var2.currentScreen instanceof HudEditor)
         && !this.kills.isEmpty()
         && BedWarsGame.running()) {
         FontRenderer var3 = var2.fontRendererObj;
         List var4 = this.lines(this.kills);
         if (!var4.isEmpty()) {
            int[] var5 = ListCard.size(var3, this.title(), var4);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var5[0] * var6), Math.round(var5[1] * var6)
            );
            GlStateManager.pushMatrix();
            GlStateManager.translate(var7[0], var7[1], 0.0F);
            GlStateManager.scale(var6, var6, 1.0F);
            ListCard.draw(var3, 0, 0, this.title(), var4, this.background.getBoolean());
            GlStateManager.popMatrix();
         }
      }
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("i3PTAqyj3jtOgVaQaJmBX4Ewnroz6Q==", -2045487803) : null;
   }

   private List<String> sample() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(S.d("Zw9oUceOvZh+jg62EEa0P8XZi5o2yg==", -225588497), 2);
      var1.put(S.d("sKtwB6MQ4syKon/VgtK1onDpUrJbgEMc", 231422915), 1);
      var1.put(S.d("lJLrmx62h8nFku2G", 2122578627), 1);
      return this.lines(var1);
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.0);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.3);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      return ListCard.size(Minecraft.getMinecraft().fontRendererObj, this.title(), this.sample());
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      ListCard.draw(Minecraft.getMinecraft().fontRendererObj, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
