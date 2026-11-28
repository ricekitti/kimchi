package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Recovered_1y {
   public static final String CAT = S.d("qTyK7WxKOQ32DuFDQ16piqEJ", -674597188);
   private static final String NAME = S.d("aZclc609qpojia1whSsGcysYW4k=", 197796918);
   private static final String REPORT = S.d("RCtSkByziibp0Krk1yLPIZ1A+Wm4AXsB+ds=", -436793355);
   private static Recovered_1y instance;
   private final Property enabled;
   private final Property repeats;
   private final Property delay;
   private Recovered_1y.Step step = Recovered_1y.Step.IDLE;
   private Entity target;
   private String targetName = "";
   private String reason = "";
   private int left;
   private int sent;
   private long nextAt;
   private long giveUpAt;
   private Object world;

   public Recovered_1y(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("NunkgUz5CVn1kETIyIgqzEd+", -184857747),
         S.d("m3Cdz3A+Xjb1fpKkzLc=", 1741348711),
         false,
         S.d(
            "OguJ7SgE4vh1cJlwZdvAQfaNqQMdC1XffzVB7CRMqQNhw8RAjKt8yUb7zM1E8uY9DK+Enadd+fMrjLjTD4+hcZHUFW+XtaachvwmiIZsbT6lLKnyXi0sDm08R4tNrnNYyS+WzRl4nz6xuM9+q2Z4q+Et75WshEWHLr4YSw==",
            369019708
         )
      );
      this.repeats = var1.get(
         S.d("rAJRKUJOIWBvDQNaLIPsTWw4", 1286427418),
         S.d("1wA+8xATs5HJNro8ZRc=", -606053869),
         50,
         S.d("p98zjvkXKHhl55IVLMlgrjgc6D8D1pYeKaz3QGwM1oL+XjmTlCOSn5QS4WSK4lo+6neOBw==", 1079507887),
         1,
         300
      );
      this.delay = var1.get(
         S.d("5nivXV+t+wgIE9WolJ0YGg2q", -1394118549),
         S.d("NvY4/OX1QpBmBQ==", 338306638),
         600,
         S.d("Uul25cyucj3gkuxU9TKLzMWdgYOKJjdW/05paSxbg4w/I7QOTjdJQ73lZ8BF0Fpvs+4=", 530766570),
         150,
         3000
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property repeatsProp() {
      return this.repeats;
   }

   public Property delayProp() {
      return this.delay;
   }

   public static void onClick(Slot var0) {
      Recovered_1y var1 = instance;
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1 != null && var1.enabled.getBoolean() && var0 != null && var0.func_75216_d() && var2.field_71439_g.field_71070_bA instanceof ContainerChest) {
         String var3 = clean(var0.func_75211_c().func_82833_r());
         if (var1.step == Recovered_1y.Step.IDLE && S.d("FeZ4S0GTBjyZeV6CsE6cn80QX1+tQuQLJCY=", -2013401668).equalsIgnoreCase(var3)) {
            String var4 = clean(((ContainerChest)var2.field_71439_g.field_71070_bA).func_85151_d().func_145748_c_().func_150260_c());
            Entity var5 = find(var2, var4);
            if (var5 == null) {
               Conditions.message(
                  S.d("P02QTz4ogmh3C2zNrTSWtBTixFc=", -1174649109),
                  S.d(
                     "Xf4f4t1tdip0VjAzp/ZiZoPcvT6Zct82oXWFATDRm9Tl0oVdIxjWQKipv6Rpgn3yzBsPjgsraFzWZeHGGf28QY32ghZlMcpVEnBGjgVNKoHT7Sr5caR/UJGTaRrgsw==",
                     896366214
                  )
               );
            } else {
               var1.target = var5;
               var1.targetName = var5.func_70005_c_();
               var1.world = var2.field_71441_e;
               var1.step = Recovered_1y.Step.PICK;
               var1.giveUpAt = System.currentTimeMillis() + 30000L;
            }
         } else {
            if (var1.step == Recovered_1y.Step.PICK && isReason(var0.func_75211_c())) {
               var1.reason = var3;
               var1.left = var1.repeats.getInt(50);
               var1.sent = 1;
               var1.step = Recovered_1y.Step.REOPEN;
               var1.nextAt = System.currentTimeMillis() + var1.delay.getInt(600);
               var1.giveUpAt = var1.nextAt + 5000L;
               Conditions.message(
                  S.d("UoxTsSiRUQonb9lqF1fY/MXb43c=", 1124464918),
                  S.d("8Au4Kppp8CnRCKvQ7c0xlrh/lu9b18NW", 787359615)
                     + var1.targetName
                     + S.d("x61YAXM0nFWWTgmZGTU=", -1213666326)
                     + var3
                     + S.d("m8cjCFyyf6IRfm8DFGXmh0bMFUKWN8RaWyOcl/l+qGZffH1ATs/2ZJqJP8WBK8YYNcvVh3XcZrzlRg==", -219423550)
               );
            }
         }
      }
   }

   private static boolean isReason(ItemStack var0) {
      NBTTagCompound var1 = var0.func_77978_p();
      if (var1 != null && var1.func_150297_b(S.d("cPwdIweF04YODCeb5Xg=", -884179668), 10)) {
         NBTTagList var2 = var1.func_74775_l(S.d("m7Y0AcIcmji8nGywonY=", 1997202335)).func_150295_c(S.d("9AqZ636U+GU=", -833684341), 8);

         for (int var3 = 0; var3 < var2.func_74745_c(); var3++) {
            if (clean(var2.func_150307_f(var3)).toLowerCase().contains(S.d("fvKQQCPRVg7Yzha5Ml4iuSygCUNL7nqlTwapgAQf", -896829420))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static Entity find(Minecraft var0, String var1) {
      for (EntityPlayer var3 : var0.field_71441_e.field_73010_i) {
         if (var3 != var0.field_71439_g
            && !var1.isEmpty()
            && (var1.equalsIgnoreCase(var3.func_70005_c_()) || var1.toLowerCase().contains(var3.func_70005_c_().toLowerCase()))) {
            return var3;
         }
      }

      return var0.field_147125_j;
   }

   private boolean lookingAt(Minecraft var1) {
      MovingObjectPosition var2 = var1.field_71476_x;
      return var2 != null && var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g == this.target || var1.field_147125_j == this.target;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.step != Recovered_1y.Step.IDLE) {
         Minecraft var2 = Minecraft.func_71410_x();
         long var3 = System.currentTimeMillis();
         if (!this.enabled.getBoolean() || var2.field_71439_g == null || var2.field_71441_e != this.world || this.target == null || this.target.field_70128_L) {
            this.stop(null);
         } else if (this.step == Recovered_1y.Step.PICK) {
            if (var3 > this.giveUpAt) {
               this.stop(null);
            }
         } else if (!this.lookingAt(var2)) {
            this.stop(
               S.d("B3nqvTqL1BJja8oVuzbmrx3thAEqKBTDhLDGX3IKbu32RoDYGpzLcPsXSlxs0jvB3chAE4DG8F+oM/bsqPY=", 936815367)
                  + this.targetName
                  + S.d("8+/CtA==", -1898245951)
                  + this.sent
                  + S.d("a5A4JIppjreNNq/bL4S0SnytHGGB/g==", -835692074)
            );
         } else if (var3 > this.giveUpAt) {
            this.stop(
               S.d("c1zA+VIr50lUaUbMCDUPoLMJut+jigbrFXqjjqngUx+/jn4W7iHliKrcjrWdGX23OumjkbVmKN+erKYZSuBNMs8Y2eilde4Q/DfFLhv8ZyB9zQwEotWSDnCe5Zc=", -1805642622)
                  + this.sent
                  + S.d("zxs=", -1252022053)
            );
         } else if (var3 >= this.nextAt) {
            if (this.step == Recovered_1y.Step.REOPEN) {
               if (var2.field_71462_r != null) {
                  var2.field_71439_g.func_71053_j();
               }

               MovingObjectPosition var10 = new MovingObjectPosition(
                  this.target, this.target.func_174791_d().func_72441_c(0.0, this.target.field_70131_O / 2.0, 0.0)
               );
               var2.field_71442_b.func_178894_a(var2.field_71439_g, this.target, var10);
               var2.field_71442_b.func_78768_b(var2.field_71439_g, this.target);
               this.next(Recovered_1y.Step.REPORT, var3);
            } else if (var2.field_71462_r instanceof GuiChest && var2.field_71439_g.field_71070_bA instanceof ContainerChest) {
               ContainerChest var5 = (ContainerChest)var2.field_71439_g.field_71070_bA;
               IInventory var6 = var5.func_85151_d();
               String var7 = this.step == Recovered_1y.Step.REPORT ? S.d("BWIqtEWFbWn7slAjJktO1Kw7q+UPIHmX9l0=", 1807428873) : this.reason;

               for (int var8 = 0; var8 < var6.func_70302_i_(); var8++) {
                  ItemStack var9 = var6.func_70301_a(var8);
                  if (var9 != null && var7.equalsIgnoreCase(clean(var9.func_82833_r())) && (this.step != Recovered_1y.Step.REASON || isReason(var9))) {
                     var2.field_71442_b.func_78753_a(var5.field_75152_c, var8, 0, 0, var2.field_71439_g);
                     if (this.step == Recovered_1y.Step.REPORT) {
                        this.next(Recovered_1y.Step.REASON, var3);
                        return;
                     } else {
                        this.sent++;
                        this.left--;
                        if (this.left <= 0) {
                           this.stop(
                              S.d("St9RKX5vzcnykPX2aMjDKa8d/T/kxA==", -786090000)
                                 + this.targetName
                                 + S.d("N9pPqE60ZqACSA==", 180902959)
                                 + this.reason
                                 + S.d("bRo=", -775830646)
                                 + this.sent
                                 + S.d("uuQlGCiQWEK7B0vcwVg=", 2135021023)
                           );
                           return;
                        } else {
                           this.next(Recovered_1y.Step.REOPEN, var3);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void next(Recovered_1y.Step var1, long var2) {
      this.step = var1;
      this.nextAt = var2 + this.delay.getInt(600);
      this.giveUpAt = this.nextAt + 5000L;
   }

   private void stop(String var1) {
      this.step = Recovered_1y.Step.IDLE;
      this.target = null;
      if (var1 != null) {
         Conditions.message(S.d("HSOHMtk9qm8OL3qwLiz2168nGS4=", 1346858123), var1);
      }
   }

   private static String clean(String var0) {
      String var1 = EnumChatFormatting.func_110646_a(var0);
      return var1 == null ? "" : var1.trim();
   }

   private enum Step {
      IDLE,
      PICK,
      REOPEN,
      REPORT,
      REASON;
   }
}
