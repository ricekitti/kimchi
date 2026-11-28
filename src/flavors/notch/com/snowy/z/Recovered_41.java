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
import org.lwjgl.input.Mouse;

public final class Recovered_41 {
   public static final String CAT = S.d("PB5QMM7Q0gBbjG4DeGEbYd5Bh6DzcA==", -1378273430);
   public static final String JITTER = S.d("863xbUl8sYMG1ced", 496285813);
   public static final String BUTTERFLY = S.d("9RAEx2oZfA8KJxsuCYz2mrfE", 1137336678);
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
         S.d("ZhmhbHRr8sOnDGPaJG/7JBNK6dYhbg==", -1837125006),
         S.d("aHuEKdOdXGq3CAqv4AE=", -100706000),
         false,
         S.d("1EqlHxtf9vEZZ4xf4o1u2c3DMMKii+Jek5MF7JEmk/xyyG3F1OY66MovuOkexYUNUXvjRhL8UgX7A9kN3dpcos0qgbfq22Tx0WVMvsOmcgWQ9w==", 736924386)
      );
      this.cps = var1.get(
         S.d("mjqA5jKfGwcHHnuJn1x8ND7ruof0Yg==", -1708378914),
         S.d("hUZh90yf", 440143142),
         10,
         S.d("vwn/+Rc5Xx05GXPg51ExT3m7uA3JmNA1uc0lUfuyGdhEIPLV", 949272639),
         1,
         20
      );
      this.pattern = var1.get(
         S.d("JJ4MFW8Nm0GjfkN5dVInnDVqwDbx0w==", 773608852),
         S.d("U/9a71rJLsWKwls2/k4=", -412835572),
         S.d("F/aW7wD/LpO4o+0w", 60834496),
         S.d(
            "5cXG2mbzSwy+p+KaD/vD/iEygpO3LkkFFDvAcofU4jOdBdrWx4IGVxAVDkGmlargd0QC563rGjYUAYURajFnfq7UZM3Jm0OIPZmBF9wZWimPlS5TFs9ZItiMqoqEhNepQmVOgCcYjI5ejHnM",
            899229099
         ),
         new String[]{S.d("pLPXieWn3XHhxKh9", -2064583021), S.d("WLikochLzcRPu7gorC4YpV6C", -394251925)}
      );
      this.randomize = var1.get(
         S.d("T/1pJW3Qsxr706oGIc6xwaGTIQgukA==", 505641098),
         S.d("0p9B+dUfpUDk9wNJRzm3y441", 1563248224),
         false,
         S.d("tgE7peFCiSKHR77xhG9+wuIrkqVBG5snYcqtcJjNTBm2ZZmGlh9bFYY6GDdifb+si0aRkLKQKZVa127Cyi3BhLGv", -40424144)
      );
      this.exhaust = var1.get(
         S.d("fmSpBQ5J/mBuPpFRN3bWqv9lsR7T6A==", -1930876439),
         S.d("yNOjKEMoczDslYAObCE=", 2105251641),
         false,
         S.d("mjA/Hac4TVHOSbEFCRBmpxXJX81i0YNPmB4e6byepUvxAlTch74nSZFl7pcERvK/pwhtSFd2cwsA4YfSahqQ/FkAnXmrrFrM++s+vPpI5tI5VQ==", 1498790959)
      );
      this.aimDelay = var1.get(
         S.d("wRTKLySmUo1aI7XPOQiXjfu7vNsLJw==", 1790175488),
         S.d("n68Gdxa+DRTKAAr9Z9DynHVs", -1420277723),
         50,
         S.d(
            "fjKoVt5CC4sHxQabZ2p7UYSWFriwSvdAuZ29HMpH2q2T2yGUVSuNmmxU3t02HZaJ6VJ0XNSukItTbSauE9B7a9YATo2ivPU/Y0o6ydrubo11LOD95CKqhjl6s7LyGyy6xqQ2SL1760eeevHXwirzu9zHQc5drKpdwBQ7X8rAwkLBnYR6VT6LpKLwknbTEGqQZEMgQTj8rqb/vGYvJHUFi96RFCRBkBWud7EWiDt/LVzK752JT2zlK62TJWNXCQ==",
            -742903509
         ),
         0,
         100
      );
      this.holdingLeft = var1.get(
         S.d("6xG4xsZ/gV+d4/xitEkC6kFP5hKzEg==", -654303039),
         S.d("99DRyw4ZfSLZIFOhvMcm3ZREafLqsRMe", -806655041),
         true,
         S.d("U9+s1k3Sqa3V8HU9Mi0JPMqpV2EWk8n37iX+dqnzbBjfrYL6VfizTQPLBQd8TmL6yRaYo1UTBeJhUa98PK4=", -2117230196)
      );
      this.whilstTargeting = var1.get(
         S.d("8PABFoUwx/A2X45pMi6LRMo+Ahj5cA==", -1741747984),
         S.d("RJ8e1AcbHoQPWh/BdDZjXa2s8ajMYDmZT4qGjjxKD1g=", 490925000),
         false,
         S.d("fJSGDu3xHr16KvCDgbMyKZFuaoaHgm7DIqP4IwoHkST2vop8Q1z1PZXGSXZp7U3TWP/FyH/7ZIpfL8w4Z8E56ttlJXwXsLORhgpGToo5LXUPm7ZF", -677012111)
      );
      this.notUsingItem = var1.get(
         S.d("meN+TGuTAptXGPhcVlZtW4aErBJm5A==", 116444839),
         S.d("mr/CGHOtcHTrgvEmX8Ar4mJiUyfe29DycsTx6g==", -573834228),
         true,
         S.d("G0jMyFBftLXo4hSFTmUjoKb2NKgbcYg3ciGPkoo9SeXbRuWZXGwpgOXokurkJZBNA0/aAlINyKwoHqk7oQBFpDv/9Q2Wi1pQpx4oRN/saB0dwlcf33LRYg==", 1795194998)
      );
      this.breakBlocks = var1.get(
         S.d("Shi2A4kekX2ifDlkGnHCTRjclcnkxA==", -1300169015),
         S.d("NMepgkcmwJO35JP5KifGt30OzgJPMw5v", 2146957229),
         false,
         S.d(
            "ygywdr88MBLyF/euSbdguiGxcMwh9RT8YU2tq8wGvC24DZEytGlsiDb74BjhcFJz1YMva9VKEVspWsyCZZ4S2VGEN5aaKGN5nw4ovWR1lmW9rdhIwTRDWtLnxI3AAZZ+PD5VqX14stZXxA==",
            -1406249478
         )
      );
      this.noHitDelay = var1.get(
         S.d("wW1q/CUdj54vbPvyr8WkEt5bGqoPoA==", 1420369458),
         S.d("YlMiDJ/mnalNKLYor/W/stM3r694O17/", -1156063793),
         true,
         S.d(
            "q9rdJzpXEow1j6Kh07yX4DndephWWP8aGMtdS8FElqlVlzK/yjGpFzNQfrJr7cFLshfFEjxC2G66UosoSrQ8Za+VJ6ZliobXNStGr6+kj6ibgzK1YvOf4NklLvABmJ2qfe6MdXTvTNM/SD3/",
            672831071
         )
      );
      this.clickInInventory = var1.get(
         S.d("WHbxXgCxky4xcVjW/egq7kAgI2vBIA==", -317075598),
         S.d("RSPPLjgG3z1dGglwUgcMjgSJh2LgAS1t/R6ySiaQ1U3GXUUo", -1554077559),
         false,
         S.d(
            "gjVxmFJxaNnWsw4WLPR+sHMkzkFzInRPJTIdp8VpKKzHu+upahmNk42Pvu3aTnXrog8CvjHQ7oH1E4iVMxolo3C+r1wZJRJjrVLPs3M8TrGXYGRjeOfWooq48RykjCH7lHo5zRoh5GhKx402/4hwskGfYanPe+g9p50BcymsUEHWMhVQPaNkP4JZNfAsgVjEN92ANvAJgI/d/ZhGkjUM9nXHJILNRT/otgYwn/X2mARl5qZWDlGYHrw0sljOQBovlTyFrKXIaVYjf2ZekWFOZK6/3NgfR13j3lLfcJItpvhTfwqVLRwu9G7XOdIXL1jZBfiC/ADcqeAFTjSvellf0uaPZ3k87DtOFVptdPHAKGfVaC99FBQAnrAieC8=",
            -858672964
         )
      );
      if (var1.hasCategory(S.d("BYcRfdWJx5VTyyfR7ZKOUt2Qf3hqpQmjmC4CANeyvwE=", -1047658219))) {
         ConfigCategory var2 = var1.getCategory(S.d("XYZPf9iJCB7D9OczIlNhbOxA82w+2gjk1f9jyT40PM8=", -1688093202));
         if (var2.containsKey(S.d("cQPbY2ajtYZdE/vfcsg=", -478643614)) && var2.get(S.d("SroC7Ix1kgjjH63mQOo=", 1404353320)).getBoolean()) {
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
      ave var2 = ave.A();
      if (!this.enabled.getBoolean() || var2.h == null || var2.f == null) {
         this.nextClickAt = 0L;
      } else if (var1.phase == TickEvent.Phase.END) {
         if (this.noHitDelay.getBoolean() && var2.w && var2.m == null) {
            GameAccess.setLeftClickCounter(var2, 0);
         }
      } else {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = var3 && !this.leftWasDown;
         this.leftWasDown = var3;
         if (!this.canClick(var2)) {
            this.nextClickAt = 0L;
         } else {
            int var5 = var2.t.ai.i();
            long var6 = System.currentTimeMillis();
            if (this.nextClickAt == 0L) {
               if (!var4) {
                  avb.a(var5);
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
                  avb.a(var5);
               }
            }
         }
      }
   }

   public static void beforeClick(ave var0) {
      Recovered_41 var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var1.noHitDelay.getBoolean()) {
         if (var0.s != null && var0.s.a != auh.a.a) {
            GameAccess.setLeftClickCounter(var0, 0);
         }
      }
   }

   public static void inventoryFrame(ayl var0, yg var1) {
      inventoryStep(var0, var1, Mouse.isButtonDown(0), axu.r());
   }

   public static void inventoryStep(ayl var0, yg var1, boolean var2, boolean var3) {
      Recovered_41 var4 = instance;
      ave var5 = ave.A();
      if (var4 != null && var4.enabled.getBoolean() && var4.clickInInventory.getBoolean() && var5.h != null && var5.m == var0) {
         if (!var2 || !var4.inventoryWasPressed) {
            var4.inventoryWasPressed = var2;
            var4.lastInventorySlot = var2 && var1 != null ? var1.e : -1;
            var4.shopHeldSince = System.currentTimeMillis();
         } else if (Recovered_1a.itemShopSlot(var0, var1)) {
            if (var3) {
               var4.shopStep(var5, var0, var1);
            }
         } else if (var3 && var1 != null && var1.e != var4.lastInventorySlot && var5.h.bi.p() == null) {
            long var6 = System.currentTimeMillis();
            int var8 = var5.h.W;
            if (var6 >= var4.nextInventoryClickAt && var8 != var4.inventoryClickTick) {
               var4.lastInventorySlot = var1.e;
               if (var1.e()) {
                  var5.c.a(var5.h.bk.d, var1.e, 0, 1, var5.h);
                  var4.nextInventoryClickAt = var6 + var4.inventoryDelayMs();
                  var4.inventoryClickTick = var8;
               }
            }
         }
      }
   }

   private void shopStep(ave var1, ayl var2, yg var3) {
      long var4 = System.currentTimeMillis();
      int var6 = var1.h.W;
      if (var4 - this.shopHeldSince >= 200L && var4 >= this.nextInventoryClickAt && var6 != this.inventoryClickTick && var3.e() && var1.h.bi.p() == null) {
         if (!Recovered_1a.onClick(var2, var3.e, 0, 0)) {
            var1.c.a(var1.h.bk.d, var3.e, 0, 0, var1.h);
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

   private boolean canClick(ave var1) {
      bew var2 = var1.h;
      if (var1.m == null && var1.w) {
         boolean var3 = Mouse.isButtonDown(0);
         boolean var4 = Recovered_20.hasTarget();
         if (this.whilstTargeting.getBoolean() && !var4) {
            return false;
         } else if (!this.holdingLeft.getBoolean() || var3 || this.whilstTargeting.getBoolean() && var4) {
            return this.notUsingItem.getBoolean() && var2.bS() ? false : !this.breakBlocks.getBoolean() || var1.s == null || var1.s.a != auh.a.b;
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
      if (S.d("OxNIXnZdiFRyP0U0rCDhexE9", 559354643).equals(this.pattern.getString())) {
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
         bew var5 = ave.A().h;
         if (var5 == null) {
            return 0.0;
         }

         var2 = var5.y;
         var3 = var5.z;
      }

      double var11 = 0.0;
      if (this.haveLast && var1 > 0) {
         float var7 = ns.g(var2 - this.lastYaw);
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
