package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;

public final class Recovered_14 {
   public static final String CAT = S.d("h7Xs/Imvn4SeAsE+mWdQEWi1G4Ow86zmIrI=", -1244833838);
   private static final String OLD_CAT = S.d("enyaxie7exyrzpQrk7/10t+MZubYzw==", 1474067026);
   private static final String NAME = S.d("W8ZbdmSHqWB3uh7ENUXTOQQ+nyipcFJrG0T9TQ==", -1864578329);
   public static final String OFF = S.d("1fhcN5F6", 1522017717);
   public static final String HOLD_PACKET = S.d("hYhYo8i5kRU=", -1297731577);
   public static final String INCREASE_FASTMINE = S.d("qwlBbIorVjoavG1ADcFK9w==", -1193063285);
   private static final String[] MODES = new String[]{
      S.d("Udar5xLr", 1790169155), S.d("ExafRPO/gfQ=", 2142482800), S.d("hZb7Cg11wu9yb6rmvrewRw==", -1334094674)
   };
   private static boolean wasOnItsOwn;
   private static final int FATIGUE = pe.f.H;
   private static final long GRACE_MS = 5000L;
   private static Recovered_14 instance;
   private final Property mode;
   private final Property speed;
   private final Property debug;
   private cj digPos;
   private int digStartTick;
   private float digSkippedTo;
   private volatile InboundPackets.Hold hold;
   private volatile long expectedEndAt;

   public Recovered_14(Configuration var1) {
      instance = this;
      boolean var2 = true;
      if (var1.hasCategory(S.d("/6CIMPy2RezW1k8gcBE0n7HTWis3aw==", -2067860466))) {
         ConfigCategory var3 = var1.getCategory(S.d("aMi2u4lekT+/A5ELy+g+3yggiROMQw==", 1227319318));
         if (var3.containsKey(S.d("8h9dVh23TyQM8lf51vM=", 1007754164))) {
            var2 = var3.get(S.d("ryethBL69xcbQjW7UzQ=", -550079269)).getBoolean(true);
         }

         var1.removeCategory(var3);
      }

      ConfigCategory var9 = var1.getCategory(S.d("kWGpJ50TKrtAkK7BxupdsVIQmJITAbclEFo=", 1503846718));
      Property var4 = var9.remove(S.d("5MkZZJnoTdTTvmNxpPw=", -739887726));
      Property var5 = var9.remove(S.d("M31bL3NXFwE=", -482927950));
      String var6 = var5 == null ? S.d("SVO0zQF9eKVicWWB79WxNQ==", -12192347) : var5.getString();
      if (S.d("aOOXpfh90lXs3L2A6wyQwvBl2qiFQA==", 1980464642).equals(var6)) {
         var6 = S.d("55NF8YKdRiM=", 824420445);
      } else if (S.d("5cWpcKDdtGZh2qvIdF9T6NxHep/Rq0+vriInuaR8OUDkpg==", -419279071).equals(var6)) {
         var6 = S.d("Wj7ur3nxDHOBky6Dww0Pdw==", 559442193);
      }

      boolean var7 = var4 == null ? var2 : var4.getBoolean(true);
      wasOnItsOwn = var4 != null && var7;
      this.mode = var1.get(
         S.d("Cf/4ZVaZm2HJ3sePyrjwBwOUrLSjMXXOUSg=", 1800643672),
         S.d("VLx0sR2CL96mKL0ExihUuM+/Kuk9J8ySxk9aLA==", -1190739640),
         var4 == null && !var2 ? S.d("mvSqpmis", 1201253279) : (var7 ? var6 : S.d("blo32uM9", -1709253629)),
         S.d(
            "h9EuSb57CO3l3umaYhc2g7ScG5m7zPQqC+NCsKDiYR9hdoyyShJnPranoruGesGci07m1Giv9HDRI2v+r2O88a10sNzTnlPMSwGGMuEDxz0c6WXlNErGhMmiUvFaOQ5JKyUA8Z/dherbsM/JuTkXPgrjB4XpapGy4G7Yqt3ISo/1qZSbADEEGI2ba6PFZjEDT2aWFiQxBT8Qd4g8YjGMtJXJQe0BMdhxXf/YuCVVGTToBF4V/HpoGgtxIvQYc0uaC9FOHs4MZlgdx1zIOo08Rk2f7c8CTJk6ZphQB97oprQr6qFL1qN0HACPUzDA/mIFUGYcg0oaBRW3yqwkIYwK7w==",
            236621053
         ),
         MODES
      );
      var1.getCategory(S.d("Y0TIoqSStGI1s8JawAxDva+yij8RWdzMeAE=", 221529479)).remove(S.d("E3HWob2rQNceqk7IqcdJFw==", 240793927));
      var1.getCategory(S.d("4HEtG2POMB90eGaiSvhYrTdBzg+lAg99Kxg=", 497264989))
         .remove(S.d("l9D7rXXYKNgEcBRWWbQiRkvlY33IOByXUvEk4j0LJ42NjA+SE0yVtg==", 776436150));
      Property var8 = var1.getCategory(S.d("O7m+EyxJktTFbWY/Il8ZfzbqXaZAH3T2BII=", -1697268625)).remove(S.d("OvqACAE6kFGkLA==", -612418526));
      this.speed = var1.get(
         S.d("/CyFTVgxPLwETH97NLQLRPV+wRYRjjrHQ8M=", 1402091356),
         S.d("qSs5Ox4TKQJUCviRVsIJ8xed", 2112696556),
         75,
         S.d("cev2nEUVCy8ozH52tmqhW3XS9E/MLkf1BDXEiACxK6Yz+GzTxJxXXk6Wu9AHul2lNB3H4w7S6NJ807gMS9jOZ+Hsy4WuoMXezkmQdJ6PKa0Xoph2", -1897134721),
         30,
         150
      );
      if (var8 != null) {
         this.speed.set((int)Math.round(var8.getDouble(2.5) * 30.0));
      }

      var1.getCategory(S.d("+Aa9bS7PFU8pvRLX+AXAQ3vkdCHRrGc7gLo=", -473716003))
         .remove(S.d("I9d+03KKPg/bBjmsnjIe80i4xObJqz9fYypu2M0whg1qNw7LstGYaN9a", 1483908929));
      var1.getCategory(S.d("hyblJoC0obCZn6GmSp5woln4i6OoVmJMUCE=", 1521557118)).remove(S.d("ENzJVWUEcmS3yw==", 1512491684));
      this.debug = Property.alwaysOff(S.d("oH5wO9gTxGvIPQ==", -227086916));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            Recovered_14.this.onPacket(var1);
         }
      });
   }

   public static boolean wasOnItsOwn() {
      return wasOnItsOwn;
   }

   private boolean on() {
      return Recovered_37.isOn() && !S.d("vhR/j2h9", -453092557).equals(this.mode.getString());
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property debugProp() {
      return this.debug;
   }

   public static void onDigStart(cj var0) {
      Recovered_14 var1 = instance;
      bew var2 = ave.A().h;
      if (var1 != null && var2 != null && var1.debug.getBoolean()) {
         var1.digPos = var0;
         var1.digStartTick = var2.W;
         var1.digSkippedTo = 0.0F;
      }
   }

   public static void onSkipped(float var0) {
      Recovered_14 var1 = instance;
      if (var1 != null) {
         var1.digSkippedTo = var0;
      }
   }

   public static void onDigEnd(cj var0) {
      Recovered_14 var1 = instance;
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var1 != null && var3 != null && var2.f != null && var1.debug.getBoolean() && var1.digPos != null && var1.digPos.equals(var0)) {
         var1.digPos = null;
         int var4 = var3.W - var1.digStartTick + 1;
         afh var5 = var2.f.p(var0).c();
         float var6 = var5.a(var3, var2.f, var0);
         pf var7 = var3.b(pe.f);
         StringBuilder var8 = new StringBuilder();
         var8.append(S.d("0DiOaw==", -1555878446)).append(var4).append(S.d("IPQRpD4UvOA=", -1521855816)).append(var5.f()).append(S.d("QnqyUiXK", 2108299470));
         if (var7 == null) {
            var8.append(S.d("uNLLEoMVDkxN9JcH/pdaen4uK/WVRo9Z3YHbNtKTU3VowW8G96J/hT9kifbEoMDVzzG7nSEN4ewcLID6itY/Kw==", 1201436259))
               .append(ticksFor(var6, 1.0F))
               .append('t');
         } else {
            float var9 = fatigueFactor(var7.c());
            var8.append(S.d("inm51DNZNIkmm4/dLOh3nQ==", 632336685))
               .append(var7.c() + 1)
               .append(S.d("L4BhrxjcGuh5b1/QL+4f9mZYKAjGeh/fwtiBxzXg", -540968884))
               .append(ticksFor(var6 / var9, 1.0F))
               .append(S.d("ZckCG1cgiBn7fV94jujEUZXT2IFtQu53VdkrjYTa", -222685854))
               .append(ticksFor(var6, 1.0F))
               .append(S.d("eICtbQ070yMui7zfCkz9+DpjICUQHJlZytDSj78ebPdMRSZAVFLKRKCgdUHepcIw1CCKOhylWus=", -345785487))
               .append(ticksFor(var6, Recovered_37.times(var3)))
               .append('t');
         }

         var8.append(
            var1.digSkippedTo > 0.0F
               ? String.format(S.d("zi6AeT8qaVEzWyYWmUmYjEx1ukG3N+i0/nawmf4o4uY8bNKQGJEbKQ==", -2060588476), var1.digSkippedTo)
               : S.d("s9M8FW/8Q/MLs7HdTvC/vMrrmzM4pBRP", 1737607334)
         );
         if (!var3.C) {
            var8.append(S.d("r5cT1Ks37wzfafQN7f+wVIMou2Oedq+OBtcNuM0W", 483290809));
         }

         Conditions.message(S.d("X4dWjUUMo5Ek/WCibnPZr/EL85DZs7OqOGrFPA==", -1242469106), var8.toString());
      }
   }

   private static int ticksFor(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 1;
      } else {
         return var0 <= 0.0F ? -1 : Math.max(1, ns.f(1.0F / Math.max(1.0F, var1) / var0));
      }
   }

   private boolean holdMode() {
      return S.d("tdWPPouSH24=", -1953036269).equals(this.mode.getString());
   }

   public static boolean decidesSpeed(wn var0) {
      Recovered_14 var1 = instance;
      return var1 != null && var1.on() && !var1.holdMode() && !var0.bA.d && var0.a(pe.f);
   }

   public static float fatigueSpeed(wn var0) {
      Recovered_14 var1 = instance;
      pf var2 = var0.b(pe.f);
      if (var1 != null && var1.on() && !var1.holdMode() && !var0.bA.d && var2 != null) {
         zx var3 = var0.bA();
         boolean var4 = var3 != null && (var3.b() == zy.o || var3.b() == zy.p);
         float var5 = var1.speed.getInt(75) / 100.0F * (var4 ? 0.71999997F : 1.0F);
         return Math.max(1.0F, var5 / fatigueFactor(var2.c()));
      } else {
         return 1.0F;
      }
   }

   private static float fatigueFactor(int var0) {
      switch (var0) {
         case 0:
            return 0.3F;
         case 1:
            return 0.09F;
         case 2:
            return 0.0027F;
         default:
            return 8.1E-4F;
      }
   }

   private void onPacket(ff<?> var1) {
      if (this.on()) {
         InboundPackets.Hold var2 = this.hold;
         if (var2 != null && !var2.isActive()) {
            this.hold = null;
            var2 = null;
         }

         if (var1 instanceof ib) {
            ib var3 = (ib)var1;
            if (var3.c() != FATIGUE || !isMe(var3.b())) {
               return;
            }

            int var4 = var3.e() / 20;
            if (!this.holdMode()) {
               if (var2 == null) {
                  say(
                     String.format(
                        S.d("kZFTzZzSV53AFWq20V6jzZ6L9PdxjRop7ugW1wMzgUw9vqjE3ywpWPP9XWgw+2gvAaxPXq8dALogdBXPfQrpYIRKPWyUwqiLP0VQAxVqgnapQRdd", -121368820),
                        var3.d() + 1,
                        this.speed.getInt(75),
                        var4
                     )
                  );
               }

               return;
            }

            long var5 = System.currentTimeMillis() + var3.e() * 50L;
            this.expectedEndAt = Math.max(this.expectedEndAt, var5);
            if (var2 == null) {
               this.hold = InboundPackets.hold(S.d("lKELM2vYcCkyd4E2zEUx2v7Q5rJ6D9ASiSQl/Q==", -601115140), new InboundPackets.Rule() {
                  @Override
                  public boolean matches(ff<?> var1) {
                     return var1 instanceof ib && ((ib)var1).c() == Recovered_14.FATIGUE && Recovered_14.isMe(((ib)var1).b());
                  }
               });
               say(S.d("gy8dUWzDACs18aYuN24te9FNh9GORuJnq3tSgcOWQVeZJ09mQqGPn5vcOCSA+CB3SVI=", -667216671) + var4 + S.d("78g3DA==", -1650283028));
            }
         } else if (var1 instanceof hc) {
            hc var7 = (hc)var1;
            if (var2 == null || var7.b() != FATIGUE || !isMe(var7.a())) {
               return;
            }

            this.release();
         }
      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.hold != null) {
         if (!this.hold.isActive()) {
            this.hold = null;
         } else if (this.on() && this.holdMode()) {
            if (System.currentTimeMillis() > this.expectedEndAt + 5000L) {
               this.release();
            }
         } else {
            this.release();
         }
      }
   }

   private synchronized void release() {
      InboundPackets.Hold var1 = this.hold;
      this.hold = null;
      this.expectedEndAt = 0L;
      if (var1 != null) {
         var1.release();
      }
   }

   private static boolean isMe(int var0) {
      ave var1 = ave.A();
      return var1.h != null && var1.h.F() == var0;
   }

   private static void say(final String var0) {
      ave.A().a(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("0jV1pFljMLuNANP0al2nMzDZdzQL+yrvqTdoIw==", -242932005), var0);
         }
      });
   }
}
