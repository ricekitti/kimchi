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
import org.lwjgl.opengl.GL11;

public final class Recovered_33 implements HudElement {
   public static final String CAT = S.d("GYQCetDu9HKX2GCn5fW4nIcdyBY=", -756383770);
   private static final Map<String, int[]> LIMITS = load();
   private static final Map<String, int[]> CUSTOM = new HashMap<>();
   private static final Map<String, String> CUSTOM_NAMES = new HashMap<>();
   private static Recovered_33 instance;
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

   public Recovered_33(Configuration var1) {
      instance = this;
      loadCustom();
      this.enabled = var1.get(
         S.d("rThVoStP/ehu6Odbsgk9jwfK/Og=", -1392028731),
         S.d("Dq7U26BbyKnLDZokxQM=", -730477352),
         false,
         S.d(
            "p/0sqcvqFTnJgdSUtA4TmL5beutlLxOjdy49/cbo0y0Wa21d8SM/K4zC4CnSmelBfnlZffYFz4bW5XvigvbO0NKhJDEpRGYvxfmJJznI5GKOopUbdKcsXhXextmfrgZXbYRJXw==",
            -900873151
         )
      );
      this.effect = var1.get(
         S.d("y92+4G7gSAqCvvovGAo0Ln1xcos=", -1789576308),
         S.d("lejvutnj3kmqXojHcZl+l9XqpKHcf8yprR/1KIIjx+nVtDb3", -1766392143),
         true,
         S.d(
            "e35XYbFPXyCP2YMIPgormQe6kPewsajlaoS191ANjWZe79NFsGdpsm1HMwYwiitMXroAqpT6xdJ3fS+nHJfHRjoFxsoigWC2tV3YClwK7ahAlAG8yCmr3/soFOa5xvxAnIG5Mw==",
            -753195468
         )
      );
      var1.getCategory(S.d("/41Yvu/UN7p7Yu/knrcfz/orZtY=", -1678454895)).remove(S.d("+S66hr99QqlM/ZtHESbijYw3g51ZujvXD/c=", 286815088));
      this.hud = var1.get(
         S.d("w+6Jm5Al3mMC2aUUBmN6ufm8+Eg=", 1577243917),
         S.d("pYlhiTWybyBbRGoKeYUdG5GoQKPSDEkmx/WOeihV", -238998559),
         true,
         S.d("VsRvdZVe9bhAKmQe1qVBxbKDEHPPy+LBy9479d87u9x8VocE7M2ne/RKlhz5FAMq08WCK/AjNMaRU1iIDNoqLB5uCiOFBmWMzKLXpwWSCSkNNpsUlEUk+sJFzpE=", 1711154714)
      );
      this.hudX = var1.get(S.d("oXFqQV2U57AoEB0Fz6FKDy6lJwc=", -1083064514), S.d("fbqjMki7FnbcZQ==", -1795449411), 0.01, "", 0.0, 1.0);
      this.hudY = var1.get(S.d("EmCvZeT8MmnNhnI+yPhvGA+1hjM=", 917990332), S.d("Etbl75SaluCjWw==", -1709589572), 0.6, "", 0.0, 1.0);
      this.hudX.global = true;
      this.hudY.global = true;
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            if (var1 instanceof fy) {
               fy var2 = (fy)var1;
               if (var2.c() != 2 && var2.a() != null) {
                  final String var3 = var2.a().c().trim();
                  if (Recovered_33.isLocraw(var3)) {
                     ave.A().a(new Runnable() {
                        @Override
                        public void run() {
                           Recovered_33.this.locraw(var3);
                        }
                     });
                  }
               }
            }
         }
      });
   }

   private static boolean isLocraw(String var0) {
      return var0.startsWith(S.d("foI=", -1399298636))
         && var0.endsWith(S.d("3mI=", 1748538388))
         && var0.contains(S.d("MZG8tdCvX/QiMwMPewHLbg==", 790946027))
         && var0.contains(S.d("0i/dSghTA5xm+3jeJ1QnmBFHbIc=", -490624801));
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
      if (var1.entity == ave.A().h) {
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
         ave var2 = ave.A();
         this.faces.clear();
         if (this.enabled.getBoolean() && var2.h != null && var2.f != null) {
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
                     var2.h.e(S.d("PYMelalXypKCter61+M=", -2103676435));
                  }
               }
            }

            if (this.limits != null && this.effect.getBoolean() && inGame()) {
               this.collectFaces(var2);
            }
         }
      }
   }

   private static boolean bedWarsBoard(ave var0) {
      auk var1 = var0.f.Z().a(1);
      return var1 != null && a.a(var1.d()).toUpperCase(Locale.ROOT).contains(S.d("N6t52RMRS2BfNZLExxX5zw==", 494884505));
   }

   private static boolean inGame() {
      return b.ownBedAlive() != null;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      if (this.enabled.getBoolean() && var1.message != null && var1.type != 2) {
         String var2 = var1.message.c().trim();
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
            String var3 = var2.has(S.d("6h1ZnDHQSGilrcrhAFofJQ==", -776161963)) ? var2.get(S.d("/yu9jQ2fPq8rBHs9UzcuzA==", -17907492)).getAsString() : "";
            String var4 = var2.has(S.d("Mxxcd6rN", -1332177927)) ? var2.get(S.d("2b9cS1C9", -197820915)).getAsString() : "";
            if (S.d("6DyW4+EO+e4UcLudJKQ=", -864475564).equalsIgnoreCase(var3) && var4.trim().length() > 0) {
               this.map = normalise(var4);
               this.limits = limitsFor(var4);
            }

            if (var2.has(S.d("vnf9CSY3", -1307202917)) || !S.d("p4uwk7ilS6915Aoozh8=", -322373975).equalsIgnoreCase(var3)) {
               this.locrawAnswered = true;
            }
         } catch (Exception var5) {
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.hud.getBoolean()
         && inGame()
         && var2.h != null
         && !var2.t.aC
         && !(var2.m instanceof HudEditor)) {
         List var3 = this.hudLines(false);
         HudElement.draw(var2.k, var3, HudElement.box(var2.k, var1.resolution, this, var3));
      }
   }

   @Override
   public List<String> hudLines(boolean var1) {
      ave var2 = ave.A();
      if (this.limits == null && !var1) {
         return Collections.singletonList(S.d("7UVeikN0yO8=", 77996204) + (var2.h == null ? 0 : ns.c(var2.h.t)));
      }

      int var3 = this.limits != null ? this.limits[0] : 60;
      int var4 = this.limits != null ? this.limits[1] : 100;
      int var5 = !var1 && var2.h != null ? ns.c(var2.h.t) : var4 - 10;
      int var6 = Math.abs(var4 - var5);
      int var7 = Math.abs(var5 - var3);
      boolean var8 = var6 <= var7;
      int var9 = var8 ? var6 : var7;
      String var10 = var9 <= 0
         ? S.d("Ed+tTw==", 64192681)
         : (var9 == 1 ? S.d("vk8nEw==", 407527292) : (var9 == 2 ? S.d("UZTB2A==", -1646715222) : S.d("We2W0w==", 184927667)));
      return Collections.singletonList(
         S.d("aBkHuGg9+hs=", -2048170064)
            + var5
            + S.d("L4dmBXIfE6z6Wg==", 870462586)
            + var10
            + (var8 ? S.d("uqQ=", 1648895700) : S.d("rfQ=", -1866232542))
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

   private void collectFaces(ave var1) {
      double var2 = var1.h.t;
      float var4 = fade(var2, this.limits[0]);
      float var5 = fade(var2, this.limits[1]);
      int var6 = ns.c(var1.h.s);
      int var7 = ns.c(var1.h.u);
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

   private void layer(ave var1, int var2, int var3, int var4, int var5) {
      for (int var6 = -8; var6 <= 8; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            if (var6 * var6 + var7 * var7 <= 64) {
               cj var8 = new cj(var2 + var6, var4, var3 + var7);
               if (var1.f.e(var8) && placed(var1.f.p(var8).c())) {
                  for (cq var12 : cq.values()) {
                     cj var13 = var8.a(var12);
                     if (var1.f.p(var13).c().a(var1.f, var13)) {
                        this.faces.add(new int[]{var8.n(), var8.o(), var8.p(), var12.ordinal(), var5});
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean placed(afh var0) {
      return var0 == afi.L || var0 == afi.cu || var0 == afi.cz || var0 == afi.bH || var0 == afi.f || var0 == afi.Z || var0 == afi.w || var0 == afi.cG;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.enabled.getBoolean() && this.effect.getBoolean() && this.limits != null && inGame() && var2.h != null) {
         float var3 = var1.partialTicks;
         biu var4 = var2.af();
         double var5 = var2.h.P + (var2.h.s - var2.h.P) * var3;
         double var7 = var2.h.Q + (var2.h.t - var2.h.Q) * var3;
         double var9 = var2.h.R + (var2.h.u - var2.h.R) * var3;
         bfl.E();
         bfl.x();
         GL11.glDisable(3553);
         bfl.f();
         GL11.glDisable(2896);
         bfl.c();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.j();
         GL11.glEnable(2929);
         GL11.glDepthFunc(515);
         bfl.j(7425);

         try {
            if (!this.faces.isEmpty()) {
               bfl.o();
               bfl.a(true);
               bfl.a(false, false, false, false);
               this.drawFaces(var4, false);
               bfl.a(true, true, true, true);
               bfl.a(false);
               this.drawFaces(var4, true);
            }
         } finally {
            bfl.a(true, true, true, true);
            bfl.j(7424);
            bfl.a(true);
            bfl.o();
            bfl.d();
            bfl.w();
            bfl.k();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.F();
         }
      }
   }

   private void drawFaces(biu var1, boolean var2) {
      bfx var3 = bfx.a();
      bfd var4 = var3.c();
      var4.a(7, bms.f);

      for (int[] var6 : this.faces) {
         double var7 = var6[0] - 0.002 - var1.h;
         double var9 = var6[1] - 0.002 - var1.i;
         double var11 = var6[2] - 0.002 - var1.j;
         double var13 = var6[0] + 1.002 - var1.h;
         double var15 = var6[1] + 1.002 - var1.i;
         double var17 = var6[2] + 1.002 - var1.j;
         int var19 = var2 ? var6[4] : -1;
         float var20 = (var19 >>> 24) / 255.0F;
         float var21 = (var19 >> 16 & 0xFF) / 255.0F;
         float var22 = (var19 >> 8 & 0xFF) / 255.0F;
         float var23 = (var19 & 0xFF) / 255.0F;
         switch (cq.values()[var6[3]]) {
            case b:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case a:
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               break;
            case c:
               v(var4, var13, var15, var11, var21, var22, var23, var20);
               v(var4, var13, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var9, var11, var21, var22, var23, var20);
               v(var4, var7, var15, var11, var21, var22, var23, var20);
               break;
            case d:
               v(var4, var7, var15, var17, var21, var22, var23, var20);
               v(var4, var7, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var9, var17, var21, var22, var23, var20);
               v(var4, var13, var15, var17, var21, var22, var23, var20);
               break;
            case f:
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

      var3.b();
   }

   private static void v(bfd var0, double var1, double var3, double var5, float var7, float var8, float var9, float var10) {
      var0.b(var1, var3, var5).a(var7, var8, var9, var10).d();
   }

   private static float fade(double var0, double var2) {
      return (float)smoothStep(1.0 - Math.abs(var0 - var2) / 12.0);
   }

   private static double smoothStep(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static int argb(int var0, int var1, int var2, float var3) {
      return ns.a(Math.round(var3 * 255.0F), 0, 255) << 24 | var0 << 16 | var1 << 8 | var2;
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
      Recovered_33 var0 = instance;
      return var0 == null ? "" : var0.map;
   }

   public static int[] currentLimits() {
      Recovered_33 var0 = instance;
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
      Recovered_33 var1 = instance;
      if (var1 != null && key(var0).equals(key(var1.map))) {
         var1.limits = limitsFor(var1.map);
      }
   }

   private static File customFile() {
      return new File(new File(ave.A().v, S.d("xt2eXQaQZ7rHHQ==", -1400972332)), S.d("x4OD5DRQ+CBzwejA+4FJY8aWIfZ4DLhu4AuPNrX6J1A=", -993341042));
   }

   private static void loadCustom() {
      File var0 = customFile();
      if (var0.exists()) {
         String var3;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
            while ((var3 = var1.readLine()) != null) {
               String[] var4 = var3.split(S.d("gp4=", -1427903036));
               if (!var3.startsWith(S.d("3Ek=", -1168207933)) && var4.length >= 3) {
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
            "+x6kQs+lNePXlRXa9cigMzWLKor0IzMq4figjQjhKm1cMBZry/aNSOccdKKD3GBZJ2mZyTvxl35h3cK1VN8MakjCa3/BG/LRGN3WoQOgm07RsLsxLos/KzqP+wxDn0guFHsecjmnM5aDTfmhDUU9VrrZkkceP2IbYSGaGQ==",
            1891087428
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
      InputStream var1 = Recovered_33.class
         .getResourceAsStream(S.d("A1sJf6jM3hqLzbH2wGsHnELK1pDt21o8GrHUVmWwAbDttxvwQVHaLnKk48veUqPEEvu7m9QwEQWQIxenXwqPK9168J7r0ifQek29xg==", -598820016));
      if (var1 == null) {
         return var0;
      }

      String var4;
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
         while ((var4 = var2.readLine()) != null) {
            if (!var4.isEmpty() && var4.charAt(0) != '#') {
               String[] var5 = var4.split(S.d("aGI=", 1414596775));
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
      if (var1.regionMatches(true, 0, S.d("uVHKIfR6vCM=", 2112011114), 0, 4)) {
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
