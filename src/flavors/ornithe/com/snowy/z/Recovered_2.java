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
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;

public final class Recovered_2 extends Mod implements HudMovable {
   private static final String VOID = S.d("0ztlhNfNZxko6vnk", 745994498);
   private static final Pattern FINAL_KILL = Pattern.compile(
      S.d(
         "o1cnixhQ7Lb6sHnqkvcVs4yd/FgV4aX8kAjd4NgeZibVSu2FNzc7XgL59uVJ1+0ctgHyiSesSTFIwpSyZ8piXzlSnPHzRIBnzuPaGsyAsO68jVF9o8fOk7i2o4XiII2PgbXg00OU9GyvxYh8g24=",
         962306918
      ),
      2
   );
   private static final Pattern NAME = Pattern.compile(
      S.d("JzzsVx0BgV34AstB7sP9ujmHXXgO6TUqdmg+CAAkZp3ob0aeuDsv9SKiKx88dEdT/WwlBhTn41eD9qGGf0Qya5Y+BxZdTQX0JBp4UJQag+CbVQhduph+bPzY/XGZSpRGkbs=", -1945100399),
      2
   );
   private static final String TEAM_CODES = S.d("yKz/shgfkdj1+elwYO3Sag==", -1790149475);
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
         S.d("RRO4wAJRChvilvu+dOM7LJlEiJ66TsL3ph0YMkSa", 603067642),
         S.d("bSPXjVT+qZjBuSYuQ2A=", 2123991094),
         S.d("/rvPC5cAQpoMF2/w8ZQioR5mPRq4gMj1jEzeVTbcQoKO6X/p8ya4MGr7J4xilfeqdOj2sCFY/9wl0g==", -1251224301)
      );
      this.partOf(Recovered_1i.master(var1));
      this.voidKills = this.bool(
         S.d("45AjZpsU7mtFNA==", 1137213326),
         S.d("hmOqbYEHgqsLkcbdF9ZMaVN90oA=", 1225447156),
         true,
         S.d("Iv3LTVrhVXT0AQdiDVb4Ucdxe6obvQxUUfmmBiKaRsJpYIolrDooJPIttSATK8rFqkL5cOgDWnb82oBTdPs=", 1417274197)
      );
      this.teammatesOnly = this.bool(
         S.d("n684Bd4mD+1ycA==", -1814044050),
         S.d("C5SQblwUz546U332d/BekV80MXASNMpQrpqmvA==", -1968368401),
         false,
         S.d("fewxo1yCcHfEpDEjHXWlWUbqzx4rQZNay8nXXNNYBiSMMqNh3ddvGdIGp6ZbMHZH3ubvle/DMyDHHA==", -382930143)
      );
      this.background = this.bool(
         S.d("yI478+CEpWk=", -1062068384),
         S.d("z6qLsc6/+pRWVi9rRdg5izJ7qrM=", 823262356),
         true,
         S.d("KV7oPnA5GjFpWfhaBxZWhfFyzqUPjkMBe4XbQB40fGUiHWr2onJDxN+AJNzQ3w==", -138783388)
      );
      this.showTitle = this.bool(
         S.d("DxXS3aK1On0=", 686692994),
         S.d("/FT3iCQ1IdsORw==", 738343378),
         true,
         S.d("iy7NOQKkoiku2dKqmzPr+FWY9NpUj8GvXaHfG2rML0AjeMFEIlQRRlvhd7o83mDyoXeqvOwNPgsjxiAnJcw7AJwDhN6hsmeeaKvdcuY2Fv7XEfKg1hw=", -1805951355)
      );
      this.scale = var1.get(this.cat, S.d("WLAd2iwJo6l27ME+9ZZXlOTr", -1214148534), 100, S.d("ZUwsq1FpzBvNsTVzzBVjTrWWClVKFiyIQ9U=", 1612379277), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("B6D6I4Z1DyQwidHDxRbh5yJCrF0NSHWTSs1eqg==", -168495245),
         0.0,
         S.d("UHGM3ctM1XEmUieZoovwXM4u/YxWC7vSe1V8ELIMbgMMglIMG5+xasW546okFBOLOu1meM/FObHr9pUsOWPxI40/HCNGX8KsB/M4RA==", 1129888202),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("mklZtHJrpA61Hy+dRkekhZ7T659J87VD2sAb5g==", -1052720290),
         0.3,
         S.d("ljPEIVdwXdkDuyld8j0YH5SbLu3AeDJgNyM6/suHm6Uf2AA6vAlzQYe+0l+iDSScoXk3++VuDEGN7g+uCa5dOmT7nQbduSHj", -73060887),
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
         String var2 = var1.message.m_42269114();
         Matcher var3 = FINAL_KILL.matcher(var2);
         if (var3.find()) {
            ArrayList var4 = new ArrayList();
            Matcher var5 = NAME.matcher(var2.substring(0, var3.start()).trim());

            while (var5.find()) {
               char var6 = Character.toLowerCase(var5.group(1).charAt(0));
               if (S.d("hbEJdk4vvTT+gc8yM2+hOw==", 489702857).indexOf(var6) >= 0) {
                  var4.add(new String[]{String.valueOf(var6), var5.group(2)});
               }
            }

            if (!var4.isEmpty()) {
               String[] var8 = (String[])var4.get(var4.size() - 1);
               if (S.d("KXvbUyFGQ4s=", -1834881831).equalsIgnoreCase(var8[1])) {
                  if (this.voidKills.getBoolean()) {
                     this.add(S.d("cBCNdcur7v2QVtFv", 501816142));
                  }
               } else {
                  if (this.teammatesOnly.getBoolean()) {
                     String var7 = Teams.ownColour(Minecraft.m_20213497());
                     if (var7 == null || var7.isEmpty() || Character.toLowerCase(var7.charAt(var7.length() - 1)) != var8[0].charAt(0)) {
                        return;
                     }
                  }

                  this.add(S.d("tOA=", 2073898869) + var8[0] + var8[1]);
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
         if (!S.d("gfpHvSEtcTb432+A", -320487474).equals(var5.getKey()) || this.voidKills.getBoolean()) {
            var3.add((String)var5.getKey() + S.d("IGsqH6Ke9l4Rcubf", 64764861) + var5.getValue());
         }
      }

      return var3;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.on()
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !var2.f_58088711.f_06955029
         && !(var2.f_70816363 instanceof HudEditor)
         && !this.kills.isEmpty()
         && BedWarsGame.running()) {
         C_23014920 var3 = var2.f_21497584;
         List var4 = this.lines(this.kills);
         if (!var4.isEmpty()) {
            int[] var5 = ListCard.size(var3, this.title(), var4);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.m_39119333(), var1.resolution.m_16103615(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            C_37925375.m_55305366();
            C_37925375.m_36201038(var7[0], var7[1], 0.0F);
            C_37925375.m_77345436(var6, var6, 1.0F);
            ListCard.draw(var3, 0, 0, this.title(), var4, this.background.getBoolean());
            C_37925375.m_23590488();
         }
      }
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("QNJnaxG7G+oE420ctxKIVBOVaefLlQ==", -986420851) : null;
   }

   private List<String> sample() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(S.d("/W4ZDbJBW859mRA9N4IvBDN5X+64+A==", 1281474958), 2);
      var1.put(S.d("LQYsphIG0zMLo8yKFx9PFyyZCYkXxJFY", -1116059166), 1);
      var1.put(S.d("NxNBXvYEm/vux5A1", 1076162294), 1);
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
