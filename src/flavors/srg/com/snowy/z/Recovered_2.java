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

public final class Recovered_2 extends Mod implements HudMovable {
   private static final String VOID = S.d("e1I2nglycNKKnQfe", 577964413);
   private static final Pattern FINAL_KILL = Pattern.compile(
      S.d(
         "RCOkf4zoNS0i1R7o4x3jATHKlAkaXXmahpnPFEnINDDNnC18hDXylUWAHshXrSdty8UgaggA46Srzos14v04qUdEvBo8KAYkew9mPYO7zC/W3Qwn7K3+20BSm49Fq3CGycdIRJ912NA5kf6TwZw=",
         -549146612
      ),
      2
   );
   private static final Pattern NAME = Pattern.compile(
      S.d("AVjl8UGgLcW0U67q+df1lPpj3nrZUwqA0XWdrjcNfX8kB12ASsWJ8hs8o5zgWoiFKhf3/e2CfiuEg/U6I1G2go1Sx7EWkgyUcxOlYpJGiknPBZu9TsnRSeCduY7IiPlo/pg=", 1845970406),
      2
   );
   private static final String TEAM_CODES = S.d("wynAz68mT4q+to6pkSoXJQ==", 1420727050);
   private final Property voidKills;
   private final Property teammatesOnly;
   private final Property background;
   private final Property showTitle;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Map<String, Integer> kills = new LinkedHashMap<>();

   public Recovered_2(Configuration var1) {
      super(
         var1,
         S.d("iV1eRr1yt/rmUu2DYFJbCGqha4Qg0UoRwTfAsLP4", -1216034723),
         S.d("I4nvDiofB1hZI4SLI4I=", 537614807),
         S.d("ttjvvJD0QOtRf2d2FOmRX1SNyKQcRnnQ/tKA6OAQxQqv+Vwlci5DVKeGUdSXBZy1xCP/wJvaWzqKIQ==", -1533636887)
      );
      this.partOf(Recovered_1i.master(var1));
      this.voidKills = this.bool(
         S.d("QLQsJHBrOE4HlA==", 1320975751),
         S.d("hgtc4N9l+58DuH62UeT8PGGt5TQ=", 1978193294),
         true,
         S.d("u33JJpyVE50cF/VjiVLaGQ24LHas+7LHaCQ439Gfz2aA2BpcUsENmjlquYEOnMGzohI+o/4Izmcu73oz0y0=", 1257858717)
      );
      this.teammatesOnly = this.bool(
         S.d("j5mLHUViUYQPwQ==", -1494206906),
         S.d("Tj/XNoAdrfljbAlvEGShA430CyuYuIYFAZYfsg==", 454501783),
         false,
         S.d("nvYrfI4Fojgbsodi0QLrp1efm6UxTCIf6VdsEnXM0LAaOgnfOvZuP/u36VB3QofHU447r0BgvlgrxQ==", -1640723775)
      );
      this.background = this.bool(
         S.d("fMcOL2ACOE4=", -1097558463),
         S.d("q960s6/q5WtaFvM/6Ct1V6Q9doU=", -1495175244),
         true,
         S.d("lQws1HSHzhc/8AwqPBOABp5Aj0vgQ5nK6QG/PLtRcpCsKX86hQumeNthZBXFqg==", -1024883326)
      );
      this.showTitle = this.bool(
         S.d("ASiYoRbN6vA=", -1010227219),
         S.d("/kbYn0DnTPEeng==", -882690625),
         true,
         S.d("W2iM7UEXhB3LOoCZDjdg0RKSNkhi8RST5IjKnQPX2CtpqHU86o8tTD6yvDj4FLw1hoz24aW7jreNgXcwa3TN5Zp4lWukplCWdlk0oRUkDfq37mZ65io=", 1768858335)
      );
      this.scale = var1.get(this.cat, S.d("2ot3DZRL8FHZ/QsabiGlIq/Z", -1961983911), 100, S.d("rKqRsBFWqMvncxQQR8iojR4BbQiVMl6Z2Z0=", -4229506), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("94whQlPVBsLH0OAhMjWsmrSZ5UVJirkd9HPqBw==", 1564117521),
         0.0,
         S.d("l37iFzbxJZ07w3wKHF33r7E0wGA3422Beac8LYOLAx03v6aGaaAaibBb/Kw2svCEOPKI+fUCf1I1uWU1IzAYVIIz0RQzVSjIj1euOA==", -2481500),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("vrDdCLT9jZfB1MGJNLoky6Rqy51QSxdA90QEyg==", -97736355),
         0.3,
         S.d("vtqMFfc6aaoTZjg5nAbTtpykYdrEMFOsYqIewV2t/KXqSlUVoGm/l84sk+A7gCNNuK2baMAiKudHK5LS8cKZa10gN5qpN6AD", -769817511),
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
         String var2 = var1.message.func_150254_d();
         Matcher var3 = FINAL_KILL.matcher(var2);
         if (var3.find()) {
            ArrayList var4 = new ArrayList();
            Matcher var5 = NAME.matcher(var2.substring(0, var3.start()).trim());

            while (var5.find()) {
               char var6 = Character.toLowerCase(var5.group(1).charAt(0));
               if (S.d("LSVdR89gO+vz50/xy023Og==", 81070310).indexOf(var6) >= 0) {
                  var4.add(new String[]{String.valueOf(var6), var5.group(2)});
               }
            }

            if (!var4.isEmpty()) {
               String[] var8 = (String[])var4.get(var4.size() - 1);
               if (S.d("0GpugJRJhw0=", 830212528).equalsIgnoreCase(var8[1])) {
                  if (this.voidKills.getBoolean()) {
                     this.add(S.d("h6/RCVbJGb5ob+LC", 2030734804));
                  }
               } else {
                  if (this.teammatesOnly.getBoolean()) {
                     String var7 = Teams.ownColour(Minecraft.func_71410_x());
                     if (var7 == null || var7.isEmpty() || Character.toLowerCase(var7.charAt(var7.length() - 1)) != var8[0].charAt(0)) {
                        return;
                     }
                  }

                  this.add(S.d("q78=", 125733660) + var8[0] + var8[1]);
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
         if (!S.d("ZJx/NtpekryQc7Wu", -993597295).equals(var5.getKey()) || this.voidKills.getBoolean()) {
            var3.add((String)var5.getKey() + S.d("hjJ7lSxLpcPAGK4r", -970408602) + var5.getValue());
         }
      }

      return var3;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.on()
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && !var2.field_71474_y.field_74319_N
         && !(var2.field_71462_r instanceof HudEditor)
         && !this.kills.isEmpty()
         && BedWarsGame.running()) {
         FontRenderer var3 = var2.field_71466_p;
         List var4 = this.lines(this.kills);
         if (!var4.isEmpty()) {
            int[] var5 = ListCard.size(var3, this.title(), var4);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.func_78326_a(), var1.resolution.func_78328_b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(var7[0], var7[1], 0.0F);
            GlStateManager.func_179152_a(var6, var6, 1.0F);
            ListCard.draw(var3, 0, 0, this.title(), var4, this.background.getBoolean());
            GlStateManager.func_179121_F();
         }
      }
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("eGoGFwEPv73yVKCiBTVWyDnG7dKe9g==", 2080196640) : null;
   }

   private List<String> sample() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(S.d("komEpwUm5QceG/6fDx4i5ZOSiADA3g==", -1547991126), 2);
      var1.put(S.d("rKMF0o08MhL+ZvrniqeM6czj6zQxRoVH", -1726530748), 1);
      var1.put(S.d("rM+0Yp2GGqzFKqD3", -54379770), 1);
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
      return ListCard.size(Minecraft.func_71410_x().field_71466_p, this.title(), this.sample());
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      ListCard.draw(Minecraft.func_71410_x().field_71466_p, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
