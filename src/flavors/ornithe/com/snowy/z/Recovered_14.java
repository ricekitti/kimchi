package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_26792765;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_30281404;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89634238;
import net.minecraft.unmapped.C_97448347;

public final class Recovered_14 {
   public static final String CAT = S.d("AMxZqidn5NNaTjudGn83uyGkG0lJ56j2zm0=", 287211521);
   private static final String OLD_CAT = S.d("wGCPp+Y8qUm1m5D9Y2R+eZ+UvflbdA==", -1115340358);
   private static final String NAME = S.d("XLU7BAjyxKQQKw3Baxh3yOSt2RySwk7hzpR0mQ==", -944028603);
   public static final String OFF = S.d("FxaEgloM", -467618693);
   public static final String HOLD_PACKET = S.d("2auxazloKp8=", -1605613121);
   public static final String INCREASE_FASTMINE = S.d("47LBnboxjloFTmbMc5OvrA==", 1437985764);
   private static final String[] MODES = new String[]{
      S.d("ui599rrY", -1822952984), S.d("8w7v7zJ/uUE=", -2144433755), S.d("jXWMYVQTmHnZn/x/xLO5Fw==", -651803766)
   };
   private static boolean wasOnItsOwn;
   private static final int FATIGUE = C_26934808.f_69062312.f_00979005;
   private static final long GRACE_MS = 5000L;
   private static Recovered_14 instance;
   private final Property mode;
   private final Property speed;
   private final Property debug;
   private C_32594356 digPos;
   private int digStartTick;
   private float digSkippedTo;
   private volatile InboundPackets.Hold hold;
   private volatile long expectedEndAt;

   public Recovered_14(Configuration var1) {
      instance = this;
      boolean var2 = true;
      if (var1.hasCategory(S.d("7Fe6vhigNYI1QzazYoGEvcbVy9rxtA==", -1159413059))) {
         ConfigCategory var3 = var1.getCategory(S.d("wgp/P51Sq4YOk3i0vrk7XgaBWk52YQ==", 1272028885));
         if (var3.containsKey(S.d("6V/HUfUEgyxgkv/5q1c=", -717533168))) {
            var2 = var3.get(S.d("vICzOkfYdnWaS+Sniww=", 1659853231)).getBoolean(true);
         }

         var1.removeCategory(var3);
      }

      ConfigCategory var9 = var1.getCategory(S.d("+VT7YnDFLNr4Mg/Vk6kMnTKwv7JqklF/Dpg=", 1683292139));
      Property var4 = var9.remove(S.d("6qjDWRIbwFdqFKAoTLM=", 1592664007));
      Property var5 = var9.remove(S.d("BpO+SXsMARI=", 1941600415));
      String var6 = var5 == null ? S.d("AGp42LDANFENY9s56JrJnA==", -1605856078) : var5.getString();
      if (S.d("p4sRoEepG7ev5Tt8Q0TaFbtGJK2d7A==", 824056273).equals(var6)) {
         var6 = S.d("QpCWtDvVoBg=", -1142702825);
      } else if (S.d("YVW/JD7ZJ/7jrRq95/y78X8qKVz36I8JwuIhhh3MZpnaAQ==", 1673392006).equals(var6)) {
         var6 = S.d("zilHSIJPZ/hvEP/l6b21bQ==", -853224710);
      }

      boolean var7 = var4 == null ? var2 : var4.getBoolean(true);
      wasOnItsOwn = var4 != null && var7;
      this.mode = var1.get(
         S.d("vHYluaI5NUDrAbVni5u5Gn8yyKqZX/6QIU0=", -1037364063),
         S.d("OMcNaACGaGjThRfi/V0o/+wdSmkA7t2Yw4mAkA==", 1578885032),
         var4 == null && !var2 ? S.d("H04R87Vb", 291889519) : (var7 ? var6 : S.d("Xf63bw4Z", 365723380)),
         S.d(
            "RkW297kAsh6FtNR+nqkUntAtoT60CB9WF9KIOlu0VLhaQASs6VPQJse3Lrgbuvg9wXvJj8vAzEOhji9bHXCcJxEIGnCS2SdssP+HUQYImlpWa07maTCZzooP9Y+Crbq+s5UWU487FvLlSe57ne1WFKN089xcClanDG5AW/61uMqQbF/P82D6ktPIPwvg/zJ6VR9v/O9RYhnuUTJYDi/f0rivTPwGEZ6dunwb//oETAwM5pfau44ZS+W15RcDQXi8zndKE2u4tMy+b+oMjYjOc0KapOvPWBw7cmNhhUr+WI29KXP1eGVFWt50j6f8ONrCo0wEVfPCB7Kjh+B+oIcKpA==",
            -1575323862
         ),
         MODES
      );
      var1.getCategory(S.d("kHgwV2zOZ/BLpExGL1+trW2SaPXcuyxv17A=", 827453030)).remove(S.d("QlT4LI+ilgwsnfE8W5k3Ng==", -1641732195));
      var1.getCategory(S.d("axW5ghI+Kd6XtafK9GGwsrV3mn53DBoe0fw=", -942834554))
         .remove(S.d("YwxkglmvQouptUZVtRTvgb1pUuNF7RAxyBwX7q/aJ14T34HT1YiF1w==", 1384738904));
      Property var8 = var1.getCategory(S.d("1Ed5qaw3Zgj/grGPJ6Mka+8Xn4FSyPuWdIc=", 1274470262)).remove(S.d("7KoIA1j3eE5Pig==", 629854988));
      this.speed = var1.get(
         S.d("nOg62QG/e4TZBsGhlCtndhyoP0Sq5Iw15Mc=", 738049892),
         S.d("sEWGllbTOgFcVyfjJniSk+8g", -542289663),
         75,
         S.d("Qlzxb9ueUf1N50NFX5srAXbQUzMMuB10fZ+FTK72mL5IddsPAf11LAAZWChVk3VYzwVYccf6SBsJZKktCuC7FT1sNooolz8D7/ZQa05GWlsKnif7", -476043090),
         30,
         150
      );
      if (var8 != null) {
         this.speed.set((int)Math.round(var8.getDouble(2.5) * 30.0));
      }

      var1.getCategory(S.d("RNqEOFLAXr/l3Ik5WjKABpHFbIrebqD0ZaE=", -1082735146))
         .remove(S.d("guRn0nSiSxF4HGQTaggMcN1NBkZT+xf5ibWpV4mrdh3htpS70ucO7A90", -656379230));
      var1.getCategory(S.d("P7B4yrnae5FSsfGL47IJ0RLe3lJTfDMqThs=", -1419485730)).remove(S.d("ghKzjT+mSlrHYg==", -208616634));
      this.debug = Property.alwaysOff(S.d("MgBcppo0bK9I+Q==", 62127831));
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            Recovered_14.this.onPacket(var1);
         }
      });
   }

   public static boolean wasOnItsOwn() {
      return wasOnItsOwn;
   }

   private boolean on() {
      return Recovered_37.isOn() && !S.d("dK/L2Xg+", 1316849035).equals(this.mode.getString());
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

   public static void onDigStart(C_32594356 var0) {
      Recovered_14 var1 = instance;
      C_57778754 var2 = Minecraft.m_20213497().f_28396371;
      if (var1 != null && var2 != null && var1.debug.getBoolean()) {
         var1.digPos = var0;
         var1.digStartTick = var2.f_41909716;
         var1.digSkippedTo = 0.0F;
      }
   }

   public static void onSkipped(float var0) {
      Recovered_14 var1 = instance;
      if (var1 != null) {
         var1.digSkippedTo = var0;
      }
   }

   public static void onDigEnd(C_32594356 var0) {
      Recovered_14 var1 = instance;
      Minecraft var2 = Minecraft.m_20213497();
      C_57778754 var3 = var2.f_28396371;
      if (var1 != null && var3 != null && var2.f_26407825 != null && var1.debug.getBoolean() && var1.digPos != null && var1.digPos.equals(var0)) {
         var1.digPos = null;
         int var4 = var3.f_41909716 - var1.digStartTick + 1;
         C_81592558 var5 = var2.f_26407825.m_77852500(var0).m_41958956();
         float var6 = var5.m_04780401(var3, var2.f_26407825, var0);
         C_30281404 var7 = var3.m_71815087(C_26934808.f_69062312);
         StringBuilder var8 = new StringBuilder();
         var8.append(S.d("6aNPjw==", 468925910))
            .append(var4)
            .append(S.d("jfv2pJBkaCM=", 1931622096))
            .append(var5.m_72526337())
            .append(S.d("ikMKBTyF", 1165589396));
         if (var7 == null) {
            var8.append(S.d("MGn3zT9iHKdddGpGqh0mh8cEuYEo8X6bBV7JesCLgRzNV7TBNg7fcvzl39LjHHxQYbP+Ylw+SqlgHjMLBt96bw==", 224702896))
               .append(ticksFor(var6, 1.0F))
               .append('t');
         } else {
            float var9 = fatigueFactor(var7.m_93377630());
            var8.append(S.d("eYTTTGS5lypUHQoE4KVmlQ==", 305432706))
               .append(var7.m_93377630() + 1)
               .append(S.d("4s2IBCVPd9MaS3o3CBnbvb9dQuKkSowNYzUF7oY9", 1002364773))
               .append(ticksFor(var6 / var9, 1.0F))
               .append(S.d("KaobmlaCHRQiRoxUCvGFuG4Z7aiVvy5+PgvR75j0", 704435288))
               .append(ticksFor(var6, 1.0F))
               .append(S.d("fE6Q7YC61cX0BEN3ehxF1C/s3OqCeS5/NW3DaJcRryhf6Mb8TuyC9NohknN59h4Hi89WxQDkHpI=", -1802351037))
               .append(ticksFor(var6, Recovered_37.times(var3)))
               .append('t');
         }

         var8.append(
            var1.digSkippedTo > 0.0F
               ? String.format(S.d("iODG7XAK7CtGdeT36p1lFS5AFA8QuqDw2YLmtbT5GVnjDAGYHCYEuQ==", 1129593069), var1.digSkippedTo)
               : S.d("Ol2FnyDeraDkp9r6LdeTxkd6cR8V4blQ", 1803412256)
         );
         if (!var3.f_47825615) {
            var8.append(S.d("U+59JkoH0xKmcVoOCS39XdTfu7/WRTGLcfQ9B2Wq", -1571817825));
         }

         Conditions.message(S.d("/3/zc2h5Uy5+K5Io45aaHLUgBRWw+Q8e3ffpZA==", -2038594395), var8.toString());
      }
   }

   private static int ticksFor(float var0, float var1) {
      if (var0 >= 1.0F) {
         return 1;
      } else {
         return var0 <= 0.0F ? -1 : Math.max(1, C_45510667.m_16134950(1.0F / Math.max(1.0F, var1) / var0));
      }
   }

   private boolean holdMode() {
      return S.d("BYef9h5tHUo=", -1819735909).equals(this.mode.getString());
   }

   public static boolean decidesSpeed(C_40996800 var0) {
      Recovered_14 var1 = instance;
      return var1 != null && var1.on() && !var1.holdMode() && !var0.f_77844715.f_63336874 && var0.m_27258118(C_26934808.f_69062312);
   }

   public static float fatigueSpeed(C_40996800 var0) {
      Recovered_14 var1 = instance;
      C_30281404 var2 = var0.m_71815087(C_26934808.f_69062312);
      if (var1 != null && var1.on() && !var1.holdMode() && !var0.f_77844715.f_63336874 && var2 != null) {
         C_88708284 var3 = var0.m_68650840();
         boolean var4 = var3 != null && (var3.m_23235460() == C_97448347.f_68344420 || var3.m_23235460() == C_97448347.f_71420813);
         float var5 = var1.speed.getInt(75) / 100.0F * (var4 ? 0.71999997F : 1.0F);
         return Math.max(1.0F, var5 / fatigueFactor(var2.m_93377630()));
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

   private void onPacket(C_03562565<?> var1) {
      if (this.on()) {
         InboundPackets.Hold var2 = this.hold;
         if (var2 != null && !var2.isActive()) {
            this.hold = null;
            var2 = null;
         }

         if (var1 instanceof C_26792765) {
            C_26792765 var3 = (C_26792765)var1;
            if (var3.m_99439807() != FATIGUE || !isMe(var3.m_99921793())) {
               return;
            }

            int var4 = var3.m_16297064() / 20;
            if (!this.holdMode()) {
               if (var2 == null) {
                  say(
                     String.format(
                        S.d("w29NbQL/HHBS2RmECRwLn7Q8ihfRfEXsrIbROtEZlqD9ii1gXVkXJHk/oTqhsVDjWuKSOr/uIn0JOCz8ayQF8o3tXyz+x2VZGqLkxycSbpskrC96", -310080816),
                        var3.m_16947014() + 1,
                        this.speed.getInt(75),
                        var4
                     )
                  );
               }

               return;
            }

            long var5 = System.currentTimeMillis() + var3.m_16297064() * 50L;
            this.expectedEndAt = Math.max(this.expectedEndAt, var5);
            if (var2 == null) {
               this.hold = InboundPackets.hold(
                  S.d("qw4wc2VQPqEN8jx65xuhQrxYxzVKHrr4oHSNOA==", 1349886392),
                  new InboundPackets.Rule() {
                     @Override
                     public boolean matches(C_03562565<?> var1) {
                        return var1 instanceof C_26792765
                           && ((C_26792765)var1).m_99439807() == Recovered_14.FATIGUE
                           && Recovered_14.isMe(((C_26792765)var1).m_99921793());
                     }
                  }
               );
               say(S.d("id5saCrZkdqV+zfI19ZVu2udMj+Z0WH9xNO4rWW9kYwpKuA9k667flEUeQICx2m2ZpA=", 972864060) + var4 + S.d("MQ+Jlg==", 1708783308));
            }
         } else if (var1 instanceof C_89634238) {
            C_89634238 var7 = (C_89634238)var1;
            if (var2 == null || var7.m_98740011() != FATIGUE || !isMe(var7.m_32199727())) {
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
      Minecraft var1 = Minecraft.m_20213497();
      return var1.f_28396371 != null && var1.f_28396371.m_27036738() == var0;
   }

   private static void say(final String var0) {
      Minecraft.m_20213497().m_78135006(new Runnable() {
         @Override
         public void run() {
            Conditions.message(S.d("VyL0m4+BePSeljBQGDvPo0uVmDXLBJU2WnIuGQ==", -1243036312), var0);
         }
      });
   }
}
