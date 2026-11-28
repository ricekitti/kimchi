package com.snowy.z;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudElement;
import com.snowy.util.InboundPackets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_47185453;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.opengl.GL11;

public final class Recovered_34 implements HudElement {
   public static final String CAT = S.d("B8GiULYjiPa60pyimy6+v7NSBT4=", -1949008177);
   private static final Map<String, int[]> LIMITS = load();
   private static final Map<String, int[]> CUSTOM = new HashMap<>();
   private static final Map<String, String> CUSTOM_NAMES = new HashMap<>();
   private static Recovered_34 instance;
   private final Property enabled;
   private final Property effect;
   private final Property hud;
   private final Property hudX;
   private final Property hudY;
   private int[] limits;
   private String map = "";
   private int locrawDelay = -1;
   private boolean locrawPending;
   private boolean locrawAnswered;
   private long lastLocraw;
   private final List<int[]> faces = new ArrayList<>();

   public Recovered_34(Configuration var1) {
      instance = this;
      loadCustom();
      this.enabled = var1.get(
         S.d("rhoKPOj2AOV8uIMEtmJ7ml0xYgI=", -262364030),
         S.d("gJbEWuqlpnPmF3PaRQk=", 626894610),
         false,
         S.d(
            "mUWprS6dThKlyFeKJFG8ydoiaXwaUrw4acg/YbnoLJk+fp7FmVXC/vLvev41b1apMaJjkX9U/EPAwBCvVqhr4LLRFrSQL70vt2vM4r1fKZc9ZakyOmXo0M7nNXgq++UggSqgTQ==",
            -76698019
         )
      );
      this.effect = var1.get(
         S.d("AAhzjQFSTff11qhJf84OFGGrrec=", -307698631),
         S.d("TjgKoiP/wz9KFIHamWK65csJtOsNawDHf8y/3HLW763IZYLb", 1611678167),
         true,
         S.d(
            "h3seRLgouNspOJLyO+mHj4Qw/cSC3rQHIaOr0ARBWcSUdox07iWtif0g5f7T9gGQBFKwU/HNwgTYwefyEs6tkGk76bmR4mlNLZbpPT81xbCuD/9e8FKyymrDve8UdIUSEqDckw==",
            -952784025
         )
      );
      var1.getCategory(S.d("oGgmdF+HUSgzHj/z48ursDuGgMs=", -1852717545)).remove(S.d("E9hQGwKdQISsSz5sONjIPJj39DHS1lqMUZM=", 1052370360));
      this.hud = var1.get(
         S.d("/SCzc2kbGSzUScRZgIz0RaUvrYM=", 2038438129),
         S.d("m4N1/XkjIrU+ilXlA18bpUJccalzi1xwzfP8hJ71", 776047578),
         true,
         S.d("Ai/YVdhb1S5bnvLER9PUYrnbBFcnoQetTHBQMyA6+9uP7aNUNkqZ341svJgqUHMhbcZOy9+D7yWwvE6rOr533pdjw7GRuOHYzGgGFJdUUTBruP0Ttu4dO4hnRrE=", -592585295)
      );
      this.hudX = var1.get(S.d("dDWEJ4EuDnFBms++pmyf5XL3Y1w=", 819202824), S.d("wNGo6cIYpRBerQ==", -400096934), 0.01, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("05wy0nTkar8L1Y2/pZM9z/Mqo08=", 841530821), S.d("FFtpAtCbmUtsiQ==", 1562460399), 0.6, "", 0.0, 1.0);
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            if (var1 instanceof C_47185453) {
               C_47185453 var2 = (C_47185453)var1;
               if (var2.m_75486485() != 2 && var2.m_02570234() != null) {
                  final String var3 = var2.m_02570234().m_30058393().trim();
                  if (Recovered_34.isLocraw(var3)) {
                     Minecraft.m_20213497().m_78135006(new Runnable() {
                        @Override
                        public void run() {
                           Recovered_34.this.locraw(var3);
                        }
                     });
                  }
               }
            }
         }
      });
   }

   private static boolean isLocraw(String var0) {
      return var0.startsWith(S.d("8Mc=", -1087403059))
         && var0.endsWith(S.d("lzA=", -2067909959))
         && var0.contains(S.d("byW1phdIt4+GHsBj7KZObQ==", 1376125965))
         && var0.contains(S.d("yZNlalXbw+C8NU2LHr9on6oYNAU=", 2033828268));
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property effectProp() {
      return this.effect;
   }

   public Property hudProp() {
      return this.hud;
   }

   @SubscribeEvent
   public void onWorldJoin(EntityJoinWorldEvent var1) {
      if (var1.entity == Minecraft.m_20213497().f_28396371) {
         this.limits = null;
         this.map = "";
         this.locrawDelay = 20;
         this.locrawPending = false;
         this.locrawAnswered = false;
         this.lastLocraw = 0L;
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         this.faces.clear();
         if (this.enabled.getBoolean() && var2.f_28396371 != null && var2.f_26407825 != null) {
            if (!this.locrawAnswered && this.locrawDelay >= 0 && bedWarsBoard(var2)) {
               if (this.locrawDelay > 0) {
                  this.locrawDelay--;
               } else {
                  long var3 = System.currentTimeMillis();
                  if (this.locrawPending && var3 - this.lastLocraw > 5000L) {
                     this.locrawPending = false;
                  }

                  if (!this.locrawPending && var3 - this.lastLocraw >= 1500L) {
                     this.locrawPending = true;
                     this.lastLocraw = var3;
                     var2.f_28396371.m_83442988(S.d("NrqupMbFuonu7JLXsKI=", 1074705574));
                  }
               }
            }

            if (this.limits != null && this.effect.getBoolean() && inGame()) {
               this.collectFaces(var2);
            }
         }
      }
   }

   private static boolean bedWarsBoard(Minecraft var0) {
      C_30593188 var1 = var0.f_26407825.m_63054104().m_63794212(1);
      return var1 != null && C_49122968.m_43649046(var1.m_42112106()).toUpperCase(Locale.ROOT).contains(S.d("8PTMtYpCLv/VZqkqXdocYw==", -1251425708));
   }

   private static boolean inGame() {
      return Recovered_8.ownBedAlive() != null;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && var1.message != null && var1.type != 2) {
         String var2 = var1.message.m_30058393().trim();
         if (isLocraw(var2)) {
            if (this.locrawPending) {
               var1.setCanceled(true);
            }

            this.locrawPending = false;
         }
      }
   }

   private void locraw(String var1) {
      if (this.enabled.getBoolean()) {
         try {
            JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
            String var3 = var2.has(S.d("oOEhQvBE17z1kotj10o/jA==", -413108146)) ? var2.get(S.d("wfkK5ksC4cG1S1TlW8bRHg==", -2089723142)).getAsString() : "";
            String var4 = var2.has(S.d("X7OrkDeo", 180270463)) ? var2.get(S.d("3zA1Hpzu", -488966953)).getAsString() : "";
            if (S.d("kpomdfppqU92/2wEAN8=", -1274055849).equalsIgnoreCase(var3) && var4.trim().length() > 0) {
               this.map = normalise(var4);
               this.limits = limitsFor(var4);
            }

            if (var2.has(S.d("ckN5FwiZ", -901750130)) || !S.d("TvUnVPxbACI/U7fDrtc=", 1285980451).equalsIgnoreCase(var3)) {
               this.locrawAnswered = true;
            }
         } catch (Exception var5) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.hud.getBoolean()
         && inGame()
         && var2.f_28396371 != null
         && !var2.f_58088711.f_63869242
         && !(var2.f_70816363 instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.f_21497584, var3, HudElement.box(var2.f_21497584, var1.resolution, this, var3));
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.limits == null && !var1) {
         return Collections.singletonList(S.d("N0z7ijWQdK4=", 16672851) + (var2.f_28396371 == null ? 0 : C_45510667.m_80489169(var2.f_28396371.f_31030949)));
      }

      int var3 = this.limits != null ? this.limits[0] : 60;
      int var4 = this.limits != null ? this.limits[1] : 100;
      int var5 = !var1 && var2.f_28396371 != null ? C_45510667.m_80489169(var2.f_28396371.f_31030949) : var4 - 10;
      int var6 = Math.abs(var4 - var5);
      int var7 = Math.abs(var5 - var3);
      boolean var8 = var6 <= var7;
      int var9 = var8 ? var6 : var7;
      String var10 = var9 <= 0
         ? S.d("70qvNQ==", -1047525160)
         : (var9 == 1 ? S.d("Dvd/JA==", -1634276261) : (var9 == 2 ? S.d("IM+8xg==", -307523052) : S.d("qMggsA==", -1574937976)));
      return Collections.singletonList(
         S.d("rIcxKcYI16k=", -578155942)
            + var5
            + S.d("zw0VZNwGhj9qNw==", 706102396)
            + var10
            + (var8 ? S.d("0Gk=", -2141345634) : S.d("j2E=", 415731559))
            + var9
      );
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.01);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.6);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   private void collectFaces(Minecraft var1) {
      double var2 = var1.f_28396371.f_31030949;
      float var4 = fade(var2, this.limits[0]);
      float var5 = fade(var2, this.limits[1]);
      int var6 = C_45510667.m_80489169(var1.f_28396371.f_78826675);
      int var7 = C_45510667.m_80489169(var1.f_28396371.f_97691941);
      if (var4 > 0.0F) {
         this.layer(var1, var6, var7, this.limits[0] + 2, argb(0, 0, 0, 0.12F * var4));
         this.layer(var1, var6, var7, this.limits[0] + 1, argb(0, 0, 0, 0.25F * var4));
         this.layer(var1, var6, var7, this.limits[0], argb(0, 0, 0, 0.4F * var4));
      }

      if (var5 > 0.0F) {
         this.layer(var1, var6, var7, this.limits[1] - 3, argb(0, 0, 0, 0.12F * var5));
         this.layer(var1, var6, var7, this.limits[1] - 2, argb(0, 0, 0, 0.25F * var5));
         this.layer(var1, var6, var7, this.limits[1] - 1, argb(0, 0, 0, 0.4F * var5));
      }
   }

   private void layer(Minecraft var1, int var2, int var3, int var4, int var5) {
      for (int var6 = -8; var6 <= 8; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            if (var6 * var6 + var7 * var7 <= 64) {
               C_32594356 var8 = new C_32594356(var2 + var6, var4, var3 + var7);
               if (var1.f_26407825.m_09893682(var8) && placed(var1.f_26407825.m_77852500(var8).m_41958956())) {
                  for (C_28786548 var12 : C_28786548.values()) {
                     C_32594356 var13 = var8.m_39481470(var12);
                     if (var1.f_26407825.m_77852500(var13).m_41958956().m_46234029(var1.f_26407825, var13)) {
                        this.faces.add(new int[]{var8.m_32364273(), var8.m_62825721(), var8.m_23514936(), var12.ordinal(), var5});
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean placed(C_81592558 var0) {
      return var0 == C_53524147.f_06064716
         || var0 == C_53524147.f_61414588
         || var0 == C_53524147.f_23521663
         || var0 == C_53524147.f_97447241
         || var0 == C_53524147.f_63873065
         || var0 == C_53524147.f_17954586
         || var0 == C_53524147.f_75048302
         || var0 == C_53524147.f_21511884;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.enabled.getBoolean() && this.effect.getBoolean() && this.limits != null && inGame() && var2.f_28396371 != null) {
         float var3 = var1.partialTicks;
         C_32232284 var4 = var2.m_64046137();
         double var5 = var2.f_28396371.f_09368719 + (var2.f_28396371.f_78826675 - var2.f_28396371.f_09368719) * var3;
         double var7 = var2.f_28396371.f_93723721 + (var2.f_28396371.f_31030949 - var2.f_28396371.f_93723721) * var3;
         double var9 = var2.f_28396371.f_84066837 + (var2.f_28396371.f_97691941 - var2.f_28396371.f_84066837) * var3;
         C_37925375.m_55305366();
         C_37925375.m_52015173();
         GL11.glDisable(3553);
         C_37925375.m_04437956();
         GL11.glDisable(2896);
         C_37925375.m_34926523();
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_62426402();
         GL11.glEnable(2929);
         GL11.glDepthFunc(515);
         C_37925375.m_10475227(7425);

         try {
            if (!this.faces.isEmpty()) {
               C_37925375.m_15324905();
               C_37925375.m_94091499(true);
               C_37925375.m_61633217(false, false, false, false);
               this.drawFaces(var4, false);
               C_37925375.m_61633217(true, true, true, true);
               C_37925375.m_94091499(false);
               this.drawFaces(var4, true);
            }
         } finally {
            C_37925375.m_61633217(true, true, true, true);
            C_37925375.m_10475227(7424);
            C_37925375.m_94091499(true);
            C_37925375.m_15324905();
            C_37925375.m_65692258();
            C_37925375.m_33736929();
            C_37925375.m_72824863();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            C_37925375.m_23590488();
         }
      }
   }

   private void drawFaces(C_32232284 var1, boolean var2) {
      C_96603444 var3 = C_96603444.m_23865043();
      C_93396801 var4 = var3.m_74061400();
      var4.m_90389466(7, C_90362304.f_58409821);

      for (int[] var6 : this.faces) {
         double var7 = var6[0] - 0.002 - var1.f_38088493;
         double var9 = var6[1] - 0.002 - var1.f_85335818;
         double var11 = var6[2] - 0.002 - var1.f_51446732;
         double var13 = var6[0] + 1.002 - var1.f_38088493;
         double var15 = var6[1] + 1.002 - var1.f_85335818;
         double var17 = var6[2] + 1.002 - var1.f_51446732;
         int var19 = var2 ? var6[4] : -1;
         float var20 = (var19 >>> 24) / 255.0F;
         float var21 = (var19 >> 16 & 0xFF) / 255.0F;
         float var22 = (var19 >> 8 & 0xFF) / 255.0F;
         float var23 = (var19 & 0xFF) / 255.0F;
         switch (C_28786548.values()[var6[3]]) {
            case f_59813843:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case f_49145803:
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               break;
            case f_85894169:
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case f_69435489:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               break;
            case f_13837784:
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               break;
            default:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
         }
      }

      var3.m_70070273();
   }

   private static void v(C_93396801 var0, double var1, double var3, double var5, float var7, float var8, float var9, float var10) {
      var0.m_07150154(var1, var3, var5).m_01677209(var7, var8, var9, var10).m_27858740();
   }

   private static float fade(double var0, double var2) {
      return (float)smoothStep(1.0 - Math.abs(var0 - var2) / 12.0);
   }

   private static double smoothStep(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static int argb(int var0, int var1, int var2, float var3) {
      return C_45510667.m_42950628(Math.round(var3 * 255.0F), 0, 255) << 24 | var0 << 16 | var1 << 8 | var2;
   }

   public static int[] limitsFor(String var0) {
      if (var0 == null) {
         return null;
      }

      for (String var4 : new String[]{key(var0), key(normalise(var0))}) {
         if (CUSTOM.containsKey(var4)) {
            return CUSTOM.get(var4);
         }
      }

      int[] var5 = LIMITS.get(key(var0));
      return var5 != null ? var5 : LIMITS.get(key(normalise(var0)));
   }

   public static String currentMap() {
      Recovered_34 var0 = instance;
      return var0 == null ? "" : var0.map;
   }

   public static int[] currentLimits() {
      Recovered_34 var0 = instance;
      return var0 == null ? null : var0.limits;
   }

   public static boolean setLimits(String var0, int var1, int var2) {
      if (var0 != null && !var0.trim().isEmpty() && var1 < var2) {
         String var3 = normalise(var0);
         CUSTOM.put(key(var3), new int[]{var1, var2});
         CUSTOM_NAMES.put(key(var3), var3);
         saveCustom();
         refresh(var3);
         return true;
      } else {
         return false;
      }
   }

   public static boolean removeLimits(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = key(normalise(var0));
      boolean var2 = CUSTOM.remove(var1) != null;
      CUSTOM_NAMES.remove(var1);
      if (var2) {
         saveCustom();
         refresh(normalise(var0));
      }

      return var2;
   }

   private static void refresh(String var0) {
      Recovered_34 var1 = instance;
      if (var1 != null && key(var0).equals(key(var1.map))) {
         var1.limits = limitsFor(var1.map);
      }
   }

   private static File customFile() {
      return new File(
         new File(Minecraft.m_20213497().f_25803373, S.d("dz6Y8sVcFq+IAA==", 682476910)), S.d("Y7WSqBT4zYQKGtQLGL5NGk7h49gpESHwoOk7dBqIszs=", -330456234)
      );
   }

   private static void loadCustom() {
      File var0 = customFile();
      if (var0.exists()) {
         String var3;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
            while ((var3 = var1.readLine()) != null) {
               String[] var4 = var3.split(S.d("i50=", 1742198313));
               if (!var3.startsWith(S.d("DXA=", 304323537)) && var4.length >= 3) {
                  try {
                     int var5 = Integer.parseInt(var4[1].trim());
                     int var6 = Integer.parseInt(var4[2].trim());
                     if (var5 < var6) {
                        String var7 = normalise(var4[0]);
                        CUSTOM.put(key(var7), new int[]{var5, var6});
                        CUSTOM_NAMES.put(key(var7), var7);
                     }
                  } catch (NumberFormatException var17) {
                  }
               }
            }
         } catch (Exception var20) {
         }
      }
   }

   private static void saveCustom() {
      File var0 = customFile();
      var0.getParentFile().mkdirs();
      StringBuilder var1 = new StringBuilder(
         S.d(
            "ViuywHw0u0oRhFWwH3I4qIAk+yCsRrB/qpTaQXBZrMBjvqC5Zqxzoi9QtKzPG/gKfKpmep4w93HMSRqNyMReo1+M4d3vI7wFqQRSBDBRPlPW77QU7Fg21KaXvJnWJwrBknK/6lQHzFSxpMxBJVKySzOagk46Omat27xULw==",
            -1175260887
         )
      );

      for (Entry var3 : CUSTOM.entrySet()) {
         String var4 = CUSTOM_NAMES.containsKey(var3.getKey()) ? CUSTOM_NAMES.get(var3.getKey()) : (String)var3.getKey();
         var1.append(var4).append('\t').append(((int[])var3.getValue())[0]).append('\t').append(((int[])var3.getValue())[1]).append('\n');
      }

      try (OutputStreamWriter var16 = new OutputStreamWriter(new FileOutputStream(var0), StandardCharsets.UTF_8)) {
         var16.write(var1.toString());
      } catch (Exception var15) {
      }
   }

   private static Map<String, int[]> load() {
      HashMap var0 = new HashMap();
      InputStream var1 = Recovered_34.class
         .getResourceAsStream(S.d("MK8q3klfnQLyDul3Ja9z7m8QB/XDVOVgGVJveLwz3bJE/1fHkpwMB9CGiVQUWxvwmjLid+USymUTsH1lbF90I5QJRQ7b7jg8qCc4HA==", 1154187261));
      if (var1 == null) {
         return var0;
      }

      String var4;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
         while ((var4 = var2.readLine()) != null) {
            if (!var4.isEmpty() && var4.charAt(0) != '#') {
               String[] var5 = var4.split(S.d("Lic=", -581539377));
               if (var5.length >= 3) {
                  try {
                     int var6 = Integer.parseInt(var5[1].trim());
                     int var7 = Integer.parseInt(var5[2].trim());
                     if (var6 < var7) {
                        int[] var8 = new int[]{var6, var7};
                        var0.put(key(normalise(var5[0])), var8);
                        var0.put(key(var5[0]), var8);
                     }
                  } catch (NumberFormatException var18) {
                  }
               }
            }
         }
      } catch (Exception var21) {
      }

      return var0;
   }

   private static String normalise(String var0) {
      String var1 = var0.trim();
      if (var1.regionMatches(true, 0, S.d("UsM6pJkETTc=", 434084005), 0, 4)) {
         var1 = var1.substring(4).trim();
      }

      int var2 = var1.indexOf(40);
      return var2 > 0 ? var1.substring(0, var2).trim() : var1;
   }

   private static String key(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toLowerCase(Locale.ROOT).trim().toCharArray()) {
         if (Character.isLetterOrDigit(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }
}
