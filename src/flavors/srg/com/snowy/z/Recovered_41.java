package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.inventory.Slot;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_41 {
   public static final String CAT = S.d("gngO1ClmCxJazO/BPuOfL6lRHhchXw==", -1159048138);
   public static final String JITTER = S.d("eZh6yBcGTcz3Crsf", -300808789);
   public static final String BUTTERFLY = S.d("c/4Fr57b6hknqvOXn6yspBMb", 205619328);
   private static Recovered_41 instance;
   private final Property enabled;
   private final Property cps;
   private final Property pattern;
   private final Property randomize;
   private final Property exhaust;
   private final Property aimDelay;
   private final Property holdingLeft;
   private final Property whilstTargeting;
   private final Property notUsingItem;
   private final Property breakBlocks;
   private final Property noHitDelay;
   private final Property clickInInventory;
   private float lastYaw;
   private float lastPitch;
   private boolean haveLast;
   private boolean butterflyQuick;
   private final Random random = new Random();
   private final double phaseSlow = Math.random() * Math.PI * 2.0;
   private final double phaseMed = Math.random() * Math.PI * 2.0;
   private final double phaseFast = Math.random() * Math.PI * 2.0;
   private long nextClickAt;
   private boolean leftWasDown;
   private long nextInventoryClickAt;
   private int lastInventorySlot = -1;
   private boolean inventoryWasPressed;
   private long shopHeldSince;
   private static final long SHOP_HOLD_MS = 200L;
   private int inventoryClickTick = -1;
   private static final int MAX_DUE = 3;

   public Recovered_41(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("Ip+lc7PaAu7GZc2r+lytbIJhFDsA3A==", 1560706422),
         S.d("BK1zRRUfHRz/1Ugi6TE=", -1693133708),
         false,
         S.d("kX8A/jZ9LWb689QN9fY/q0soc/0XdqqlovrTaME+c5wBRaKfDYYabezKVmrE4Nwcfkyv75g5pt8rL1KEVshzuoUf0MXVeTTEpUeh8+oBpG5/Xg==", 2088966897)
      );
      this.cps = var1.get(
         S.d("Cr3IYXssG2uuM12zVfgQuQUD53b9sA==", -848079898),
         S.d("FACdZJgy", 1516562067),
         10,
         S.d("4wT7H0X37zT0rJ4ynHWk0t0hCbDmQwDo0/QmiYIkOXJR6uVg", -1415210488),
         1,
         20
      );
      this.pattern = var1.get(
         S.d("LkdIdJpcckNlXcOlzVEu3TKYMsWxhA==", -468671062),
         S.d("Mb0nb/cgoj66qmzWibc=", 947484176),
         S.d("w472fvo6F2L6grcf", -1229181580),
         S.d(
            "ebs/0iiAcXwdnX8WiWfm2smAxxv7wI0Z5prR2+CSTo1hu7AuhS2EXRVgSVbr7NiZy1MzYx0jFhF7JqUWuWJA/Qv5Hubr1r2q/ItPI45ikR2Y+94aOH4s3FpFiK6T8q3p5Qx0GCCwwoEnwiSb",
            331756566
         ),
         new String[]{S.d("e1hNf7LWoAty0ofj", -1741298730), S.d("TstMQfsP91h/UoJ00Xd7vAST", 866365852)}
      );
      this.randomize = var1.get(
         S.d("UquP9jtGS3WOe0S0mVUHVac3Ph6AQg==", -1977916514),
         S.d("Lh7sjIKSZQzxuusoZRqKgSMm", -1208283076),
         false,
         S.d("mE9tE5BY0vw+H5OuTjGAyKA6Fv80xbgsu0RTUubL9TGmXv8Nsm9jmuoMEuZHmK7toa5s8pkhbOdRN90kwxfPP7Li", 2036970641)
      );
      this.exhaust = var1.get(
         S.d("6iZNpyn9//BhzqXuB+I6uO4AsdJWKw==", 1592178555),
         S.d("SeNuq/3l0bTRiMSnMNo=", -1427069027),
         false,
         S.d("Co91d7tuAW+zcAROHv9lP6VNPicB2PBWfiPc3gfjySl/7yeSLwKt3g2SeahY1xhFVGqyaC5BfFsGVUaFkpequAIcGonpfAQAHwNSjbqIxPgDAg==", 1544655390)
      );
      this.aimDelay = var1.get(
         S.d("OqYil0IJtbUElsQwKdfF8qOlQLwJZw==", -474373670),
         S.d("pHI+5okEGeKZTtpnFuixlLvt", 1392001135),
         50,
         S.d(
            "Cghef7+Rdhu3pgWgGQoGh+/Uo5J6vcdkPKFDBb6+T+MsPkghqT4PGWbNhB4O1vIEE6359qaFG2aJ9NY0J3tKFmkWomoxQE25hhjRftpYGZnqgXF3NPRC5kUNolg8bM12EnVcfMmZJB0uBPYZIbhm4PkPzp69sQbyxo6gSAbDPyX9Kxlj6MjZVJrxNNeoSkIgqHNu79dG6XjJzd9zk5RHGegHpf02NmfXvBzFnwAJyo13wPRRUBXkNiWZKdvfiA==",
            -1392835253
         ),
         0,
         100
      );
      this.holdingLeft = var1.get(
         S.d("iPl2K+vxsNnSqB1JC9JRuQS3NUfp6Q==", 910796884),
         S.d("LwHx2PFcknAeJAyAfsofQV9p2sa6ncRm", -1673427849),
         true,
         S.d("SHDuaW/Z4YmaoVxH9v/VjE8nfXxrxK+Tgy3vkgFTmKX7lwnBwrGxEU0JMCFKYO5hmialJidkcApCbcrqBLA=", 145665318)
      );
      this.whilstTargeting = var1.get(
         S.d("WgPJAijVUIhXLbh3agYEv6ljp5s7dA==", -1186752943),
         S.d("qffSxj++IqiyhFNhStQIkeufrBd6fjEPbPP3rnWIj/k=", 693058726),
         false,
         S.d("/JaXJ4zV9Whx/yaHqWI3bZtI9lmxznkmQSaj6yqorbjbFjcMsuZ2sVG5mYeoA+M4Ap2s/c6AnFFhcTKGn/Py1AvRbh6Nj/JQb9zgumXqL02O0LW/", 589234709)
      );
      this.notUsingItem = var1.get(
         S.d("IHgRz/HzHOqJkAxEP5Q1n6/xkwuS4g==", 36836234),
         S.d("eYG6Krvv8Uor5HjHDZUgvZfYiilzpjSutnhYsg==", 1265215214),
         true,
         S.d("+aS9eqPtO9/zWLV6xiNkTOh9Hejc9ncwA+njl38IL5v1XCE5gUt6s+/9g2XHBKyWSGCdyTIGZiyILkEZNaLZxMtinEWRD9r1x6Rg1UlJtD0ylsjR0LytlA==", -1554123914)
      );
      this.breakBlocks = var1.get(
         S.d("fGwl1a0QuX3Up0iq0XyJM/zgr4aQYg==", -358856270),
         S.d("fDt4z931YEAaLBvd1VpnenXayE0Y9tXu", -1851765417),
         false,
         S.d(
            "yBKVziryO9s7yTkvP6V5ym4Vo/clPflXFAlJxKEmfTXr4QmcX9FjQkHVMbUdKELDJAo7AaaUILCk5qWhQDB74Yz5asD4FZ+v9d2WTrSWvhC1Bt9gZkkZRGseFpyxgkGnuaN7Q4NQyAOxsA==",
            1929765623
         )
      );
      this.noHitDelay = var1.get(
         S.d("UBPYgo2FgWUH2qPwoouCwcs5GGjHnw==", -2019758467),
         S.d("8lw1yxBumBQG6yVVSRoplKfNAOYTcqQL", -1172327873),
         true,
         S.d(
            "n9cRN0nABv9awG/JreN8xq5hX2JFaIIcdK3J+ejKILA8duZ8UmAS0gJN0qwb4oRoeycM+Vd/WT6J0rrZzdh1CH3QO0xpJ6c6BBDXPxFZkX6DGd8mRfNGnkcMaIkpGb7dZ39XC/0a8FKXAAaI",
            -1194664979
         )
      );
      this.clickInInventory = var1.get(
         S.d("RNLpcd0OXVHhCGlbsUXDIfCWhNXxlA==", -1851470050),
         S.d("f1YrgIe9lreprJKusyjTqngEHoBYu2I1u0a1MA5mtbDWbEle", -580417863),
         false,
         S.d(
            "pjOieQzQjNbUyCsx8bsDS/nOs5UEXJZWIi/x0eO0bfIzn1ioGd0OBAvKMFPbYI2DngQacNy/7SEhjqkhFu8s4oYo+lWKtMbf3yr3xTS2nCuwIoo426VBg5HEBSoWd8TVTlEucnIrh/7p98bRsN05uhI0lXNbMQHoN4I3XtQMLV9IPikwlUDuhqxkYkgqgF37dgSlvTGyAQa5rASFTsxF3pOgk1toSsyhtJEjboKIdyKntVpMEMqGSmiUifnmqUFndVoHDoaR6LuuI0y3M8pF91d5gp83zprEIuX2nCKzT66NhIUkMwwNHoSSdeZERaTa89zyGD1kDhS0tD+LiZSOuh6cEIBYmzziqB2jC9Ke5ccP0yO71Vnus44zWkg=",
            -1406918784
         )
      );
      if (var1.hasCategory(S.d("xNEkVw5ieaYxv4yC3SWH3iOEF/eIGwt3Yj1PSZ6rtXY=", 818853223))) {
         ConfigCategory var2 = var1.getCategory(S.d("o08hjt/I2Zvg+1z9SozvuxRQEj9bK9uSgpx608L/Mg4=", 1595478646));
         if (var2.containsKey(S.d("JqHyusWnrTj0V9LnsJ0=", -753716826)) && var2.get(S.d("0dnKbcgtZ3rzZLoLwHs=", -1940369097)).getBoolean()) {
            this.clickInInventory.set(true);
         }

         var1.removeCategory(var2);
      }
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property cpsProp() {
      return this.cps;
   }

   public Property patternProp() {
      return this.pattern;
   }

   public Property exhaustProp() {
      return this.exhaust;
   }

   public Property aimDelayProp() {
      return this.aimDelay;
   }

   public Property randomizeProp() {
      return this.randomize;
   }

   public Property holdingLeftProp() {
      return this.holdingLeft;
   }

   public Property whilstTargetingProp() {
      return this.whilstTargeting;
   }

   public Property notUsingItemProp() {
      return this.notUsingItem;
   }

   public Property breakBlocksProp() {
      return this.breakBlocks;
   }

   public Property noHitDelayProp() {
      return this.noHitDelay;
   }

   public Property clickInInventoryProp() {
      return this.clickInInventory;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (!this.enabled.getBoolean() || var2.field_71439_g == null || var2.field_71441_e == null) {
         this.nextClickAt = 0L;
      } else if (var1.phase == TickEvent.Phase.END) {
         if (this.noHitDelay.getBoolean() && var2.field_71415_G && var2.field_71462_r == null) {
            GameAccess.setLeftClickCounter(var2, 0);
         }
      } else {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = var3 && !this.leftWasDown;
         this.leftWasDown = var3;
         if (!this.canClick(var2)) {
            this.nextClickAt = 0L;
         } else {
            int var5 = var2.field_71474_y.field_74312_F.func_151463_i();
            long var6 = System.currentTimeMillis();
            if (this.nextClickAt == 0L) {
               if (!var4) {
                  KeyBinding.func_74507_a(var5);
               }

               this.nextClickAt = var6 + this.intervalMs();
            } else {
               int var8;
               for (var8 = 0; this.nextClickAt <= var6 && var8 < 3; this.nextClickAt = this.nextClickAt + this.intervalMs()) {
                  var8++;
               }

               if (this.nextClickAt <= var6) {
                  this.nextClickAt = var6 + this.intervalMs();
               }

               for (int var9 = 0; var9 < var8; var9++) {
                  KeyBinding.func_74507_a(var5);
               }
            }
         }
      }
   }

   public static void beforeClick(Minecraft var0) {
      Recovered_41 var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.noHitDelay.getBoolean()) {
         if (var0.field_71476_x != null && var0.field_71476_x.field_72313_a != MovingObjectType.MISS) {
            GameAccess.setLeftClickCounter(var0, 0);
         }
      }
   }

   public static void inventoryFrame(GuiContainer var0, Slot var1) {
      inventoryStep(var0, var1, Mouse.isButtonDown(0), GuiScreen.func_146272_n());
   }

   public static void inventoryStep(GuiContainer var0, Slot var1, boolean var2, boolean var3) {
      Recovered_41 var4 = instance;
      Minecraft var5 = Minecraft.func_71410_x();
      if (var4 != null && var4.enabled.getBoolean() && var4.clickInInventory.getBoolean() && var5.field_71439_g != null && var5.field_71462_r == var0) {
         if (!var2 || !var4.inventoryWasPressed) {
            var4.inventoryWasPressed = var2;
            var4.lastInventorySlot = var2 && var1 != null ? var1.field_75222_d : -1;
            var4.shopHeldSince = System.currentTimeMillis();
         } else if (Recovered_19.itemShopSlot(var0, var1)) {
            if (var3) {
               var4.shopStep(var5, var0, var1);
            }
         } else if (var3 && var1 != null && var1.field_75222_d != var4.lastInventorySlot && var5.field_71439_g.field_71071_by.func_70445_o() == null) {
            long var6 = System.currentTimeMillis();
            int var8 = var5.field_71439_g.field_70173_aa;
            if (var6 >= var4.nextInventoryClickAt && var8 != var4.inventoryClickTick) {
               var4.lastInventorySlot = var1.field_75222_d;
               if (var1.func_75216_d()) {
                  var5.field_71442_b.func_78753_a(var5.field_71439_g.field_71070_bA.field_75152_c, var1.field_75222_d, 0, 1, var5.field_71439_g);
                  var4.nextInventoryClickAt = var6 + var4.inventoryDelayMs();
                  var4.inventoryClickTick = var8;
               }
            }
         }
      }
   }

   private void shopStep(Minecraft var1, GuiContainer var2, Slot var3) {
      long var4 = System.currentTimeMillis();
      int var6 = var1.field_71439_g.field_70173_aa;
      if (var4 - this.shopHeldSince >= 200L
         && var4 >= this.nextInventoryClickAt
         && var6 != this.inventoryClickTick
         && var3.func_75216_d()
         && var1.field_71439_g.field_71071_by.func_70445_o() == null) {
         if (!Recovered_19.onClick(var2, var3.field_75222_d, 0, 0)) {
            var1.field_71442_b.func_78753_a(var1.field_71439_g.field_71070_bA.field_75152_c, var3.field_75222_d, 0, 0, var1.field_71439_g);
         }

         double var7 = Math.max(1.0, this.cps.getInt(10));
         this.nextInventoryClickAt = var4 + (long)Math.max(30.0, 1000.0 / var7 + (this.random.nextInt(21) - 10));
         this.inventoryClickTick = var6;
      }
   }

   private long inventoryDelayMs() {
      if (!this.randomize.getBoolean()) {
         return 30L;
      } else {
         return this.random.nextFloat() < 0.12F ? 70L + this.random.nextInt(50) : 20L + this.random.nextInt(31);
      }
   }

   private boolean canClick(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (var1.field_71462_r == null && var1.field_71415_G) {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = Recovered_25.hasTarget();
         if (this.whilstTargeting.getBoolean() && !var4) {
            return false;
         } else if (!this.holdingLeft.getBoolean() || var3 || this.whilstTargeting.getBoolean() && var4) {
            return this.notUsingItem.getBoolean() && var2.func_71039_bw()
               ? false
               : !this.breakBlocks.getBoolean() || var1.field_71476_x == null || var1.field_71476_x.field_72313_a != MovingObjectType.BLOCK;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private long intervalMs() {
      double var1 = Math.max(1.0, this.cps.getInt(10));
      if (this.randomize.getBoolean()) {
         double var3 = System.nanoTime() / 1.0E9;
         double var5 = 0.12 * Math.sin(var3 * 0.6 + this.phaseSlow)
            + 0.07 * Math.sin(var3 * 2.1 + this.phaseMed)
            + 0.04 * Math.sin(var3 * 4.7 + this.phaseFast);
         var1 *= 1.0 + var5;
      }

      var1 = Math.max(1.0, var1);
      double var8;
      if (S.d("DV5rUWM/b1TmEwLP3SYPoaQB", -877441301).equals(this.pattern.getString())) {
         if (this.butterflyQuick) {
            var8 = 2.0 + this.random.nextInt(3);
         } else {
            var8 = 2000.0 / var1 - 3.0;
         }

         this.butterflyQuick = !this.butterflyQuick;
      } else if (this.randomize.getBoolean()) {
         var8 = 1000.0 / var1 + this.random.nextGaussian() * 10.0;
      } else {
         var8 = 1000.0 / var1 + (this.random.nextInt(21) - 10);
      }

      var8 += this.turnWait();
      if (this.exhaust.getBoolean() && this.random.nextFloat() < 0.06F) {
         var8 += 40.0 + this.random.nextInt(120);
      }

      return (long)Math.max(2.0, Math.min(400.0, var8));
   }

   private double turnWait() {
      int var1 = this.aimDelay.getInt(50);
      RotationManager var4 = RotationManager.get();
      float var2;
      float var3;
      if (var4.isActive()) {
         var2 = var4.getYaw();
         var3 = var4.getPitch();
      } else {
         EntityPlayerSP var5 = Minecraft.func_71410_x().field_71439_g;
         if (var5 == null) {
            return 0.0;
         }

         var2 = var5.field_70177_z;
         var3 = var5.field_70125_A;
      }

      double var11 = 0.0;
      if (this.haveLast && var1 > 0) {
         float var7 = MathHelper.func_76142_g(var2 - this.lastYaw);
         float var8 = var3 - this.lastPitch;
         double var9 = Math.sqrt(var7 * var7 + var8 * var8);
         var11 = Math.min(120.0, var9 * (var1 / 100.0) * 0.8);
      }

      this.lastYaw = var2;
      this.lastPitch = var3;
      this.haveLast = true;
      return var11;
   }
}
