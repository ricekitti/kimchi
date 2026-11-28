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

public final class Recovered_2 extends Mod implements HudMovable {
   private static final String VOID = S.d("Lxv/NbCPyF4h6kLk", -1941586056);
   private static final Pattern FINAL_KILL = Pattern.compile(
      S.d(
         "c73CbxtLhU94KT7XMFjjGLQ+3qksIV+d/Z7ALaSeQIxca7hR692KXFFKyxHwIPdLnXK8Id8OvZHs/eYwcykBosKliPUyxCvMrbZrmkw0LVoq23Xl3TFR4W+gjiCBFeucUm831aXLQN67lusB9Sc=",
         494388960
      ),
      2
   );
   private static final Pattern NAME = Pattern.compile(
      S.d("Ji0gKtdyWfaLEKYpwGDPvI60+fZjBW0a180GsGHgjclAWQSwjTNsxW5gLPGeC0fOJWpjdlQzdlGcY712kbDaMtqn29cAmN8XYckGGauLpvUFoWGbbbd3MNwhuYh69vKe8ns=", 107809496), 2
   );
   private static final String TEAM_CODES = S.d("DH+uS0yUHoZz8PZx6PDUOQ==", -1282387074);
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
         S.d("w8jEnEJaYjm0sD/Z6EPg2Bv6mtEdcc4wG7MwGYBW", 1518634220),
         S.d("96O0iGzW5Vl6+eiKvdo=", -1849686300),
         S.d("+ikWcHyc3UzwVRmfrognU6Tz3FNrEYhX75/18sdTNaZwL540K7I5eCMyoGoLhsdvidQKC2EtizyCVA==", 834210103)
      );
      this.partOf(Recovered_1k.master(var1));
      this.voidKills = this.bool(
         S.d("t4QurQKp3Zh6EQ==", 1791633095),
         S.d("ed9iSh7MHuujM3yZHXHhE8XcE+U=", 655503539),
         true,
         S.d("tzMahkmXCar7fPSmdwJwzpYzJM/ym+7WFjnaXbMgXYUc4SGzfHXXFmYrTFI62OcSBvHBnqWkccSfTTdskeo=", 1157474640)
      );
      this.teammatesOnly = this.bool(
         S.d("9UIBGHmOaU+0XA==", -228928899),
         S.d("mS6l82UOeb4EmeZwwM3hmMz/dfjXZzksQZ1zIw==", -1309607716),
         false,
         S.d("ZdtOTuwXdds5jKMzTM6BiM8aKlhV9EqM1LaivxasChzXHMEkIAmLFmSekDiIswjUXdy3VqTKP1ZOig==", -1081791331)
      );
      this.background = this.bool(
         S.d("HCfJ2HYUvzk=", -1359249134),
         S.d("2KzPVY9/lUvtPdmYzv+IRT8xUf8=", 1311994181),
         true,
         S.d("cDgaVmjBxmiQOOEtW6mqZBE161bO+rT6WA1cDgQvYfxZPL4fL4ARXHrGBLBQ/A==", -2033274908)
      );
      this.showTitle = this.bool(
         S.d("uURaWZ0czM0=", -2116412072),
         S.d("BTyDg2WLTs6kdw==", -1397931871),
         true,
         S.d("Tawgq6YzQOZBt0WRT5eEpe43YytMuWI0d2rTlfjEU7/RyJ1bDokwYdlBOA9HwdwGruqULqlDF0CUETW0rJT4uUDLwpErL6uJixLGk/hitPXzmQ/PJMM=", -231557151)
      );
      this.scale = var1.get(this.cat, S.d("s/hipjw5BJfWyLZSPKcF4sWs", -1269580897), 100, S.d("qCMs7hioow7HuZDz6wu1BNeqZ5arAR0FfYA=", -1893530012), 50, 200);
      this.hudX = var1.get(
         this.cat,
         S.d("BIF4u/vwJoVvWMALfcH6IZuLNXWZwwx2OTTKFw==", 427666518),
         0.0,
         S.d("fSC5dq12CBSet7GZi6yQkp8hYL8Xi4wA6Pw5Zjx9haJzwfS+RgO7Lto80u+IvDwgvEzk5BIkqkpTgMgHrPEBKqY5h5NmeeLgYXbubw==", 827893810),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         this.cat,
         S.d("bGFUAiQnINYgR8nSIE1pZGSdatJZ18n2mBl26w==", -1213097764),
         0.3,
         S.d("SgGRLSSa7eWbDJcn2u4DkZo+80IAKGklYA3BXP1TBbDmy0CtfdhBtMaP7ECC6Mlo/FGw4dxo9zJX0JSRF52yl3i8wxnpgEXS", -1589052642),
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
         String var2 = var1.message.d();
         Matcher var3 = FINAL_KILL.matcher(var2);
         if (var3.find()) {
            ArrayList var4 = new ArrayList();
            Matcher var5 = NAME.matcher(var2.substring(0, var3.start()).trim());

            while (var5.find()) {
               char var6 = Character.toLowerCase(var5.group(1).charAt(0));
               if (S.d("8gS3ByDTgSnhX2cszQ9t8w==", 2139132189).indexOf(var6) >= 0) {
                  var4.add(new String[]{String.valueOf(var6), var5.group(2)});
               }
            }

            if (!var4.isEmpty()) {
               String[] var8 = (String[])var4.get(var4.size() - 1);
               if (S.d("Vzz0fe3rnU0=", 1938896461).equalsIgnoreCase(var8[1])) {
                  if (this.voidKills.getBoolean()) {
                     this.add(S.d("4YvIvlLXmBPhCOMv", 201066831));
                  }
               } else {
                  if (this.teammatesOnly.getBoolean()) {
                     String var7 = Teams.ownColour(ave.A());
                     if (var7 == null || var7.isEmpty() || Character.toLowerCase(var7.charAt(var7.length() - 1)) != var8[0].charAt(0)) {
                        return;
                     }
                  }

                  this.add(S.d("8aE=", 1716083706) + var8[0] + var8[1]);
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
         if (!S.d("88ZBkeGxiyWlPkVI", 1749086825).equals(var5.getKey()) || this.voidKills.getBoolean()) {
            var3.add((String)var5.getKey() + S.d("8NYWlMH7nr3rlbTk", -810086054) + var5.getValue());
         }
      }

      return var3;
   }

   @SubscribeEvent
   public void onOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (this.on() && var2.h != null && !var2.t.aC && !var2.t.aA && !(var2.m instanceof HudEditor) && !this.kills.isEmpty() && BedWarsGame.running()) {
         avn var3 = var2.k;
         List var4 = this.lines(this.kills);
         if (!var4.isEmpty()) {
            int[] var5 = ListCard.size(var3, this.title(), var4);
            float var6 = this.hudScale();
            int[] var7 = this.placeBox(var1.resolution.a(), var1.resolution.b(), Math.round(var5[0] * var6), Math.round(var5[1] * var6));
            bfl.E();
            bfl.b(var7[0], var7[1], 0.0F);
            bfl.a(var6, var6, 1.0F);
            ListCard.draw(var3, 0, 0, this.title(), var4, this.background.getBoolean());
            bfl.F();
         }
      }
   }

   private String title() {
      return this.showTitle.getBoolean() ? S.d("Dlh5ElhdiQxoCqRZHgjdiWinBPovJw==", 671446184) : null;
   }

   private List<String> sample() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(S.d("ccZmtOGcl3zJTXtY3nBsQR2iIAE7ZQ==", 1823679503), 2);
      var1.put(S.d("TRky+t28JqNB7B86lbuWdiUHHVAAl++r", -1888509080), 1);
      var1.put(S.d("cj58lBRxKDZpxP1r", -780167489), 1);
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
   public int[] previewSize(avn var1) {
      return ListCard.size(ave.A().k, this.title(), this.sample());
   }

   @Override
   public void drawPreview(avn var1, int var2, int var3) {
      ListCard.draw(ave.A().k, var2, var3, this.title(), this.sample(), this.background.getBoolean());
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
