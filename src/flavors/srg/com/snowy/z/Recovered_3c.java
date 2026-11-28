package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public final class Recovered_3c extends Mod {
   private static final int NONE = 0;
   private static final int GAPPLE = 1;
   private static final int POTION = 2;
   private static final int MILK = 3;
   private static final int SLACK = 1;
   private static final long COOLDOWN_MS = 1500L;
   private final Property gapple;
   private final Property potions;
   private final Property milk;
   private final Property sound;
   private final Map<String, Recovered_3c.State> seen = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private int tick;

   public Recovered_3c(Configuration var1) {
      super(
         var1,
         S.d("dDIOCiyDSe6VLw56Gaa0lJzE825SNMsMe3rARg==", 1043332041),
         S.d("2yFmJFCd34o63qjADUE=", -1505760331),
         S.d(
            "3WznScuk2EQZA1PZrLikqOfuk8iulsP5AbJZNur1hF1Agrevdo2zWtgFUTkewRstR1YIOtGcvceKrqg9Ejm3xSH4dI3b5OYtaIniVjd1oYwoz+Awq3KMHkVUKWBUM/wqiT4C8DS9Fih6+BfmIdiXEA==",
            2063322911
         )
      );
      this.partOf(Recovered_1i.master(var1));
      this.gapple = this.bool(
         S.d("1S8DWRWh8Bj3Zg==", 306219676),
         S.d("38fSKhJcSsgVf1RZUUplf/bClAJSZ2gF", -493468887),
         true,
         S.d("eQi+Gl72mMLEHwAHooDikxJwTNZr3pOLqjmLapFefIcztzHNd5hkqypy/i1qvm58pJLm1fTNIWfyJ87PAr8IYYfIBNEQE2Kdx7xadAS0wcEB6g==", -1724300237)
      );
      this.potions = this.bool(
         S.d("AnW71FCm1zAk0w==", -1021568135),
         S.d("4t993bc29Ib8Y6ZPo3Y=", -683012225),
         true,
         S.d("n3QThbtrLoY6KR7MtwNL1HgEvsZ/tE88gAwAMmSTDq9coCLUlv+zW+YVSkzN3o5/QvwgihL9/xWOJOoTeSmnPqTePX8eXSVUbRo=", 661206020)
      );
      this.milk = this.bool(
         S.d("BA5B4HfZ0adD8A==", 1238013973),
         S.d("IE+MgF/+imc=", -957886636),
         true,
         S.d("IsqINBq9hE/pJQYPK7Dzy8yurN5C27aOLNq3r2+7Z3OhnPEycCZfCwRVJO+2ZvYPgDBeaUHqn2riuWad9/5D3TMu", 729076264)
      );
      this.sound = this.bool(
         S.d("7PSzaC7r2vXahg==", 1224836174),
         S.d("mlBz1bIE1k3mQQ==", -254805845),
         true,
         S.d("1RLszyGQgMXioL9Q9SwJyvqXp3F8WsfVO+YlYAleW8rKGF/pj2bjXXZFcIhbx0oW0Wt1rid9", -1820943427)
      );
   }

   public Property gappleProp() {
      return this.gapple;
   }

   public Property potionsProp() {
      return this.potions;
   }

   public Property milkProp() {
      return this.milk;
   }

   public Property soundProp() {
      return this.sound;
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.seen.clear();
      this.toldAt.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            this.tick++;

            for (EntityPlayer var4 : var2.field_71441_e.field_73010_i) {
               if (var4 != var2.field_71439_g && !var4.field_70128_L && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  this.check(var2, var4);
               }
            }
         }
      }
   }

   private void check(Minecraft var1, EntityPlayer var2) {
      String var3 = var2.func_70005_c_();
      Recovered_3c.State var4 = this.seen.get(var3);
      if (var4 == null) {
         var4 = new Recovered_3c.State();
         this.seen.put(var3, var4);
      }

      ItemStack var5 = var2.func_70694_bm();
      int var6 = category(var5);
      boolean var7 = var2.func_70113_ah() && var6 != 0;
      if (var4.using && (!var7 || var6 != var4.cat)) {
         if (this.tick - var4.since >= var4.useTicks - 1) {
            this.consumed(var1, var2, var4);
         }

         var4.using = false;
      }

      if (var4.using && this.tick - var4.since >= var4.useTicks + 2) {
         this.consumed(var1, var2, var4);
         var4.since = var4.since + var4.useTicks;
      }

      if (!var4.using && var7) {
         var4.using = true;
         var4.since = this.tick;
         var4.cat = var6;
         var4.useTicks = Math.max(1, var5.func_77973_b().func_77626_a(var5));
         var4.stack = ItemStack.func_77944_b(var5);
      }
   }

   private void consumed(Minecraft var1, EntityPlayer var2, Recovered_3c.State var3) {
      String var4 = var3.cat == 2 ? potionName(var3.stack) : "";
      if (this.toggle(var3.cat) && this.cooldown(var2.func_70005_c_(), var3.cat + var4)) {
         this.tell(var1, var2, var3.cat, var4);
      }
   }

   private static int category(ItemStack var0) {
      if (var0 == null) {
         return 0;
      } else {
         Item var1 = var0.func_77973_b();
         if (var1 == Items.field_151153_ao) {
            return 1;
         } else if (var1 == Items.field_151117_aB) {
            return 3;
         } else {
            return var1 instanceof ItemPotion && !ItemPotion.func_77831_g(var0.func_77960_j()) ? 2 : 0;
         }
      }
   }

   private boolean toggle(int var1) {
      return var1 == 1 ? this.gapple.getBoolean() : (var1 == 2 ? this.potions.getBoolean() : this.milk.getBoolean());
   }

   private boolean cooldown(String var1, String var2) {
      String var3 = var1 + '\u0000' + var2;
      long var4 = System.currentTimeMillis();
      Long var6 = this.toldAt.get(var3);
      if (var6 != null && var4 - var6 < 1500L) {
         return false;
      }

      this.toldAt.put(var3, var4);
      return true;
   }

   static String potionName(ItemStack var0) {
      if (var0 != null && var0.func_77973_b() instanceof ItemPotion) {
         List var1 = ((ItemPotion)var0.func_77973_b()).func_77832_l(var0);
         StringBuilder var2 = new StringBuilder();
         if (var1 != null) {
            for (PotionEffect var4 : var1) {
               Potion var5 = var4.func_76456_a() >= 0 && var4.func_76456_a() < Potion.field_76425_a.length ? Potion.field_76425_a[var4.func_76456_a()] : null;
               if (var5 != null) {
                  if (var2.length() > 0) {
                     var2.append(S.d("tY6C2qXCsSx3hw==", 771149316));
                  }

                  var2.append(colour(var5)).append(StatCollector.func_74838_a(var5.func_76393_a()));
                  if (var4.func_76458_c() > 0) {
                     var2.append(' ').append(StatCollector.func_74838_a(S.d("QEhbe0U3liT8PSCLdorTkiSlHXbWFteiHUdFPdK+", 1676081224) + var4.func_76458_c()));
                  }

                  if (!var5.func_76403_b() && var4.func_76459_b() > 20) {
                     var2.append(S.d("4te3hjlR2zU=", -827585629)).append(Potion.func_76389_a(var4)).append(')');
                  }
               }
            }
         }

         if (var2.length() > 0) {
            return var2.toString();
         }

         String var6 = EnumChatFormatting.func_110646_a(var0.func_82833_r());
         return S.d("hdZw8w==", 519891996) + (var6 != null && !var6.isEmpty() ? var6 : S.d("ybggpW/DWCi2Ay+E", 685236081));
      } else {
         return S.d("zFnSO++rb3tNoow6tYknDg==", -720599371);
      }
   }

   private static String colour(Potion var0) {
      if (var0 == Potion.field_76424_c) {
         return S.d("pvN0mQ==", 532016948);
      } else if (var0 == Potion.field_76430_j) {
         return S.d("E/XWKw==", 1215502267);
      } else if (var0 == Potion.field_76441_p) {
         return S.d("Hmi1kg==", 1144953912);
      } else if (var0 == Potion.field_76420_g) {
         return S.d("mg3Vtg==", -1562293331);
      } else if (var0 == Potion.field_76426_n) {
         return S.d("uCe9Kw==", -1355932698);
      } else {
         return var0 == Potion.field_76428_l ? S.d("SBo1Gw==", 583308452) : S.d("lqKUfw==", 45631780);
      }
   }

   private void tell(Minecraft var1, EntityPlayer var2, int var3, String var4) {
      String var5 = var3 == 1
         ? S.d("w97IgEF0/yM7nsaahXTl8/uorvlGB2kunlgXeoxZushhQ6Uhrol7/HACj4Q=", 1684930406)
         : (var3 == 2 ? S.d("L0pBbYnsMAGAmwB4S6pq1Q==", -976022926) + var4 : S.d("gtyVMg+9GJ7jZPzHhxtAgl60ima4sWpiUPeyRQ==", -2027692212));
      int var6 = Math.round(var2.func_70032_d(var1.field_71439_g));
      String var7 = HudStyle.displayName(var2);
      var1.field_71439_g
         .func_145747_a(
            new ChatComponentText(
               S.d("Cwk+fNREG3Q50sZhavdbmA==", -2006582324)
                  + var7
                  + S.d("o+4=", -648684062)
                  + var5
                  + S.d("/sPs3ZMiCz+dMLZ2", -1799016640)
                  + var6
                  + S.d("KgUtiUpT8/c=", 353332113)
            )
         );
      if (this.sound.getBoolean()) {
         var1.func_147118_V().func_147682_a(PositionedSoundRecord.func_147674_a(new ResourceLocation(S.d("iJjERsdm4eAVa+a+bJgyKSiTYig=", 1352476608)), 1.0F));
      }
   }

   private static final class State {
      boolean using;
      int since;
      int cat;
      int useTicks;
      ItemStack stack;

      private State() {
      }
   }
}
