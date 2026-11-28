package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.Draw;
import com.snowy.gui.HudEditor;
import com.snowy.gui.HudMovable;
import com.snowy.gui.Theme;
import com.snowy.util.Gradient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

public final class Recovered_21 extends Gui implements HudMovable {
   public static final String CAT = S.d("Vvqu8v8YSVApSWEr0C/sPV2j", -342758363);
   private static Recovered_21 instance;
   private final Property enabled;
   private final Property showIcon;
   private final Property showName;
   private final Property showLevel;
   private final Property showTime;
   private final Property background;
   private final Property nameInColour;
   private final Property scale;
   private final Property hudX;
   private final Property hudY;
   private final Property listSpeed;
   private final Property listJump;
   private final Property listRegen;
   private final Property listFatigue;
   private final Property listInvis;
   private final Property listMilk;
   private final Property listOther;
   private final Property crosshair;
   private final Property crBelow;
   private final Property crSpeed;
   private final Property crJump;
   private final Property crRegen;
   private final Property crFatigue;
   private final Property crInvis;
   private final Property crMilk;
   private final Property crColors;
   private static final long MILK_MS = 30000L;
   private long milkEndAt;
   private boolean wasDrinkingMilk;
   private int milkUseLeft;
   private static final int MILK_ICON = -1;
   private static final ResourceLocation INVENTORY = new ResourceLocation(
      S.d("qEGbWC8iLKJxH7c8WkGZtvzLbkhrmNQ2DgeYvuXXHEgUXEl2obH3Qn2dtWEUTyqJtPHDaFN5LJ+Bj7G04iMvDTj7cvC5o7eL", -1864596955)
   );
   private static final int ICON = 18;
   private static final int ROW = 20;
   private static final int PAD = 4;
   private static final int MILK_COLOUR = 16776691;

   public Recovered_21(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("S3lf/oMecMFOO2FvEYgzsc+f", 1027049830),
         S.d("mdQNIpqCpcTHvUKExgM=", -435405927),
         false,
         S.d("z2VWs3iI3hjSA9vQke1YAlhNE+3cQhxzmiK1DbkeKNRwrohjphyAlFzfFIG8M71jOIzK/0a4ME2Top8j5rBPQ272jtHEluqOcuvZ8A==", -1741613794)
      );
      this.showIcon = var1.get(
         S.d("Mmmqxcsf3xkoTcqXOPu1O4FM", -504524535),
         S.d("R0GE3FFvoi8paoHUSdazpTGY", 180251135),
         true,
         S.d("SKS65+9GshAPCU8hsAIeOlaQMs66o7ISYT6RSKvQvePY1hkHBF8=", -348010232)
      );
      this.showName = var1.get(
         S.d("HEvzRaAGT1/FaEKkHKbszfTL", -1101238218),
         S.d("kivF1tfuEV+yrNhmV1ecUkBB", 1789523238),
         true,
         S.d("FxNNHT9smWchHQSpIMyGffpRFrQs2QiF+4zCJ5Fuo209li5tNDA=", 427147654)
      );
      this.showLevel = var1.get(
         S.d("LM3YA69fnE0QJ8zuduOsOOwi", 2057952545),
         S.d("McI1Elhjvk2HbXg7tp9Gs1IY4oA=", 1708283724),
         true,
         S.d("pCAv5MV1BxKzFGP6uhPHDBQnJEazWjXthkTViI1GY6zXbIrzdrNjBQ==", 98126628)
      );
      this.showTime = var1.get(
         S.d("Tedl1TcRIwFnZtSdqh4Ef7OK", -1921143989),
         S.d("tCDRoVgNuB5ZCOtknD3sUloG", 1785908770),
         true,
         S.d("eFGYu0keem8339Fwa1+wsSP09O3hWrU7qT7jhzrcMdk=", 631150386)
      );
      this.background = var1.get(
         S.d("mgfBQjxbSORCXeiSD/rJ8+oL", 1429530218),
         S.d("R6doWypu821HEBaE9pPovDL8wOM=", 1690884030),
         true,
         S.d("wlIXt7DoEsqIoUWMdorqEiQSj99RSeMxpwkWnaNh86QIGw/xeH2KvYD4p1IZkd2vJCkR18VdkK+omenN", 295129330)
      );
      this.nameInColour = var1.get(
         S.d("F3ucoKQS6wZinzPgBiIKufCx", 1937208284),
         S.d("lJ+1oBs7Dp6l54CI+zTmbsQuc0ZFclaicLKExYnHAXAYjLATR+eMuEx/", -1777106975),
         false,
         S.d("kQFwA52ihbn2SkJYqxrjpqf4RJitfPA8ixQjd1OizWWRgom778uLNZ6vXlpopOxcpU59wTGRGw5xa28D04U=", 269759812)
      );
      this.scale = var1.get(
         S.d("fSW03Orzrw7XvP6ESEu0mLZ5", 1718604644),
         S.d("u6Xk5xjvwu+rcw==", 1835675479),
         100,
         S.d("wySzkAP5GDi3Lr4JpGJ+iXI6pSeWFPV9BjvCeQ==", -2113018921),
         50,
         200
      );
      this.hudX = var1.get(
         S.d("YUCav214YNYWmCQj5TnHxRXZ", 326095437),
         S.d("JiCXPJWRxle2roeCfiSM1/AmYT3zEPPwt8OQ/g==", 378058429),
         0.5,
         S.d("V5QsizQLjhovXyKuow5qH8DR3QRoj4hON4Wg7S+g3qHK3T05F8deps/WWN4Kgca2wV0ybHIz5A5TPoMMnEOkDHE3cIkebSrHeGkyaA==", -497775623),
         0.0,
         1.0
      );
      this.hudY = var1.get(
         S.d("Z1uCVqe/gDNAwMvUzgymFUuZ", 900078118),
         S.d("MyvmM+H0jNkHXKFP48aUl9xcXx2N4gbIPwM5ug==", -1565832026),
         0.08,
         S.d("2vU6pBdVrwbdkPt+FlxjiiOQyQ4r83uGZrcVQndvXZ7Py495zhLHxDTsEsZWn6bUIQL+kY+Y759Mt/OWZcHlS/Ez0STAgIsu", 105066099),
         0.0,
         1.0
      );
      this.hudX.global = true;
      this.hudY.global = true;
      this.listSpeed = var1.get(
         S.d("nllM16v6Fy4p/dwVAlz60bZD", -2043167270),
         S.d("L7s9NiLNuvL9u/N5TZjEqLbzGcU=", 729181333),
         true,
         S.d("lzK8BnobTxv3uh5/ZrS+rxp6HTL8nXpg", 1883857419)
      );
      this.listJump = var1.get(
         S.d("vGE5+0MmsHCUK4AJw9N3KoBz", -488716489),
         S.d("90ZaQqnLS9Cnf2P39eYs8vkPqvFuR0JaW11Y0S1N", -1622900862),
         true,
         S.d("YObFrXFO75ObrTBBEC0C4ARFcovKMLEkfOQ+of2jSMAHog==", -220205187)
      );
      this.listRegen = var1.get(
         S.d("UmyRRc9afH3OrxkBguN5PPLa", 1942189568),
         S.d("xgV+PX6nTDic3DK86YhXPfA5T06aHFnmIKIhp/u0KNIs+g==", 1860557365),
         true,
         S.d("z1PYe0vXQshVOUNV/6r7+I7/H9JOn+2+IazsxoMWV+GyRQ0TfV8=", 977747427)
      );
      this.listFatigue = var1.get(
         S.d("nAxvOaurKGAUBmRpyIGJ9GjB", -830050129),
         S.d("9doff4n23vwYxGfT5uK46y4qzpq2NJbJsZqH5PN7OWDClsBiXCY=", -1356914464),
         true,
         S.d("rYUwv2MGiZRrENHhvtEQdfuvSufent8YFIJh+/q5aYWEysKMnxAAHfKC", 1071083674)
      );
      this.listInvis = var1.get(
         S.d("v4E+VB3vdpTzaOEYnuKI2U8D", -1005154423),
         S.d("0L4XzIkY7pdHEQfmUniYnAbtVgJorFGzfQ/fhw3MApGj4w==", 1130492053),
         true,
         S.d("pUmEolSO4vlVFLT9Rka5f3mlbl6t0tUsO7k3HL+X7AVeFEZ9TDI=", -1318773707)
      );
      this.listMilk = var1.get(
         S.d("lUAeCuK9YSXwQ1PkTRIfXl20", -661824682),
         S.d("sjDQ/YPU6jB+iLiHnWGOyI4x", -518690033),
         true,
         S.d("nWvSFKYbr8rfwjfu9XaPujliHkcszquC0fkGJnhnS6c2H1eRfscaVQqk9xuTEybzgdIcgoefGxDUG76MOeatAUErnfxm4ALfh6URUpz9MSmB9zdDBBkXWw==", -1559492202)
      );
      this.listOther = var1.get(
         S.d("mYyp5BCZl/HYHFhqXvwmgo1O", 212475978),
         S.d("RuNL0yIDYF/nnB24Q8zURR5uCjv+EJYhJbeoRTgN8VdrvGFw", 2122679074),
         true,
         S.d("iJ3t78ye5H7kzEBgdJSjGAlAxe7ng8GAK9rvv/EHUC0YsSSkjOUWUQvFIC064xLPcUE=", 1459474644)
      );
      this.crosshair = var1.get(
         S.d("SM/3l3gcCKYQ/VmVQhY7UQh/", 896657855),
         S.d("kmZU0jKFK8TngM3DQo1kH0VnxR5291bpEfR7ky/THKQaMZsaHx8=", 1481606911),
         false,
         S.d("vasw9QcW8g90svkf0IIru6B+Qdzh/D80QfuSTHLiytmvOHn3USeAYPvXen7H+ebE2EpHN0Gj0X+cy5k4Ig4yoLv0ykwUZDJd", 891401412)
      );
      this.crBelow = var1.get(
         S.d("cAtxDQA6CbqNkQ3IR/M8rYn8", -1623204881),
         S.d("yqY0AwrN5NqBAF0ZhHA4UqQhEndCXgnanSg1PsJF/xk=", 762954399),
         8,
         S.d("F/J/nStobS4ULII47cdL+aAwRpTHx0s5N9vlZ4IQUN0HQs7VlODCpu7iWQepoSq+FJM1DYeQva5ZWOf/LEUBT0FrCGs=", -601176100),
         0,
         40
      );
      this.crSpeed = var1.get(
         S.d("fqKwH+aICBrCQo6fOwpuE7/F", -782144111),
         S.d("ocQTAIzgDu0ky5cFjQEILIfRrphm3UdLNEcyHPq7", 1015836255),
         true,
         S.d("ayyRMlAlUBasW8bcyVBLD3hrHM4EaYhGMlMeD6EffMkvIiUWlyZqaJAcwVV62Fi1ohBxbw==", -2085301391)
      );
      this.crJump = var1.get(
         S.d("ls1hNVIyMecEtDqErREqlsT+", 882909543),
         S.d("7mdTH4R21DMEyQYPY+VeVSz8aUnQFC0XEcSCng/EtrcePIC4wNASzg==", -1093833677),
         true,
         S.d("rHiiDllCzlqf3q3ctkOoP3n/T6rtxg8hSrcj7vqTG6bfqv7jhwT5cNix/x4F/QLwTEW1hjN2KWgCTWubCG0=", -1545474937)
      );
      this.crRegen = var1.get(
         S.d("4m3M/RSURviv/lueJO8t8pcN", 136671616),
         S.d("hRgQKKZGcn1gqE4QSZOqzQUX0/7e2ee3O+dhR7bIhMEvy36p47u7BQf8q/I=", 1135477689),
         true,
         S.d("TQ4HBTeNP2LuvaPV5erx2743f5ugpPoPV/JP1PZ6tf1I2XIapTjpARj5GEMP0E8WWRAcSsDr6EabhiRX+KVIV7il", 2072316332)
      );
      this.crFatigue = var1.get(
         S.d("Nl5wsZbHEI79WnEfV14kKaTK", -1813726248),
         S.d("PhLaD/p61DItULwcNE068bSWNBwpHYZokPCJBtIbdN7CmgUwi2vXsYGv0q4LlBUi", -88952121),
         true,
         S.d("jxNhE/ZuxBuk+3zr/k8JPgW50oSuLE35sXTtNW945KdDW4rZ1ZukpusTS46e2E11PyYhO5sjdWzxmQYSM8PZ23zIXLkf9w==", -1934880690)
      );
      this.crInvis = var1.get(
         S.d("5622/HccRbgSubzsab0ukNNZ", -237396325),
         S.d("4lu8FLK5TxYM8H+RYwWC9jY21XKQrlDqqLr7HuEy1mq+LsV1ykmr+lJzF7s=", 733247695),
         true,
         S.d("y3zQWPmPpIRQ8JPRV6LPT9jQ6be8cxjoyg3bQ7GYISjeaHHslDYnwtcgFDsdvozZ05sbNt+11qxjSIisTyItsQ1P", -1487298857)
      );
      this.crMilk = var1.get(
         S.d("cLoP1ImxCvmkIfQ0w0sUQ7Jf", -1319517411),
         S.d("ON2YX1CBZWCMHORBLTy4l3DAF8KYKG+LXAVDrA==", 434403516),
         true,
         S.d("2bhPzs/WC50REkPkrCwVSVW3yTmMHGHHfm5KEBQ/PYHZ4pRdCe/HbePgxj1gxxLfqMs=", 1074403362)
      );
      this.crColors = var1.get(
         S.d("qC4XCKgkXPAe7K/daTO4HLEe", 1774586365),
         S.d("iLH9llHgaIqZxrS/ogPi1VFWeIJum7+BxITTE/gJZYPkxA==", -1945757464),
         true,
         S.d("mT65UEhMkBI8WVYoJt4bU3jfIP/nDJgN/KTZIBY5LgvNSCYs2xk+ozrxOhXwbpDxEUEK4tg6rAwDtZbcOE5TsSxyQxx7urRTCGt2ziao1a8LAqeWgUU5lQ==", -381147979)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property showIconProp() {
      return this.showIcon;
   }

   public Property showNameProp() {
      return this.showName;
   }

   public Property showLevelProp() {
      return this.showLevel;
   }

   public Property showTimeProp() {
      return this.showTime;
   }

   public Property backgroundProp() {
      return this.background;
   }

   public Property nameInColourProp() {
      return this.nameInColour;
   }

   public Property scaleProp() {
      return this.scale;
   }

   public Property listSpeedProp() {
      return this.listSpeed;
   }

   public Property listJumpProp() {
      return this.listJump;
   }

   public Property listRegenProp() {
      return this.listRegen;
   }

   public Property listFatigueProp() {
      return this.listFatigue;
   }

   public Property listInvisProp() {
      return this.listInvis;
   }

   public Property listMilkProp() {
      return this.listMilk;
   }

   public Property listOtherProp() {
      return this.listOther;
   }

   public Property crosshairProp() {
      return this.crosshair;
   }

   public Property crColorsProp() {
      return this.crColors;
   }

   public Property crBelowProp() {
      return this.crBelow;
   }

   public Property crSpeedProp() {
      return this.crSpeed;
   }

   public Property crJumpProp() {
      return this.crJump;
   }

   public Property crRegenProp() {
      return this.crRegen;
   }

   public Property crFatigueProp() {
      return this.crFatigue;
   }

   public Property crInvisProp() {
      return this.crInvis;
   }

   public Property crMilkProp() {
      return this.crMilk;
   }

   private List<Recovered_21.Row> rows(boolean var1) {
      ArrayList var2 = new ArrayList();
      Minecraft var3 = Minecraft.getMinecraft();
      if (!var1 || var3.thePlayer != null && !var3.thePlayer.getActivePotionEffects().isEmpty()) {
         if (var3.thePlayer == null) {
            return var2;
         }

         for (PotionEffect var5 : Recovered_1i.withHidden(var3.thePlayer.getActivePotionEffects())) {
            Potion var6 = Potion.potionTypes[var5.getPotionID()];
            if (var6 != null && this.showInList(var6)) {
               String var7 = I18n.format(var6.getName(), new Object[0]);
               if (this.showLevel.getBoolean() && var5.getAmplifier() > 0) {
                  var7 = var7 + S.d("E/Y=", -1981098180) + roman(var5.getAmplifier() + 1);
               }

               var2.add(new Recovered_21.Row(var6.getStatusIconIndex(), var7, duration(var5), var6.getLiquidColor()));
            }
         }

         long var8 = this.milkLeft();
         if (var8 > 0L && this.listMilk.getBoolean()) {
            var2.add(new Recovered_21.Row(-1, S.d("J21ukyXDyM8=", -773994623), milkListTime(var8), 16776691));
         }

         this.sortByWidth(var2);
         return var2;
      } else {
         var2.add(
            new Recovered_21.Row(
               Potion.moveSpeed.getStatusIconIndex(),
               S.d("6WHDVQMaBU+dYMG73YBxZQ==", 293234485),
               S.d("9CPnCHjqyww=", 167476899),
               Potion.moveSpeed.getLiquidColor()
            )
         );
         var2.add(
            new Recovered_21.Row(
               Potion.jump.getStatusIconIndex(),
               S.d("HaX9+hA81SzRVuHYIWr+fJiHEDs=", 1163577044),
               S.d("ys3UI1Qd8tY=", -1021964274),
               Potion.jump.getLiquidColor()
            )
         );
         var2.add(
            new Recovered_21.Row(
               Potion.regeneration.getStatusIconIndex(),
               S.d("qS14ZyE9G0XgYDJ0XaECq6os2BqAibKX", 343646163),
               S.d("ZFo51l11GAA=", 727242998),
               Potion.regeneration.getLiquidColor()
            )
         );
         this.sortByWidth(var2);
         return var2;
      }
   }

   private void sortByWidth(List<Recovered_21.Row> var1) {
      final FontRenderer var2 = Minecraft.getMinecraft().fontRendererObj;
      Collections.sort(var1, new Comparator<Recovered_21.Row>() {
         public int compare(Recovered_21.Row var1, Recovered_21.Row var2x) {
            return Integer.compare(Recovered_21.this.rowWidth(var2, var2x), Recovered_21.this.rowWidth(var2, var1));
         }
      });
   }

   private int rowWidth(FontRenderer var1, Recovered_21.Row var2) {
      int var3 = 0;
      if (this.showName.getBoolean()) {
         var3 = Math.max(var3, var1.getStringWidth(var2.name));
      }

      if (this.showTime.getBoolean()) {
         var3 = Math.max(var3, var1.getStringWidth(var2.time));
      }

      return var3;
   }

   private static String roman(int var0) {
      switch (var0) {
         case 1:
            return S.d("NX4=", 1518600986);
         case 2:
            return S.d("QXHRWQ==", -20481847);
         case 3:
            return S.d("6lnvscKs", -2058502207);
         case 4:
            return S.d("uS/uOA==", -92580493);
         case 5:
            return S.d("tAM=", -159207499);
         default:
            return String.valueOf(var0);
      }
   }

   private boolean showInList(Potion var1) {
      if (var1 == Potion.moveSpeed) {
         return this.listSpeed.getBoolean();
      } else if (var1 == Potion.jump) {
         return this.listJump.getBoolean();
      } else if (var1 == Potion.regeneration) {
         return this.listRegen.getBoolean();
      } else if (var1 == Potion.digSlowdown) {
         return this.listFatigue.getBoolean();
      } else {
         return var1 == Potion.invisibility ? this.listInvis.getBoolean() : this.listOther.getBoolean();
      }
   }

   private long milkLeft() {
      long var1 = this.milkEndAt - System.currentTimeMillis();
      return var1 > 0L ? var1 : 0L;
   }

   private static String milkListTime(long var0) {
      int var2 = (int)((var0 + 999L) / 1000L);
      return var2 / 60 + S.d("Mjs=", 714157496) + (var2 % 60 < 10 ? S.d("3eQ=", -1282587483) : "") + var2 % 60;
   }

   private static String milkCrosshairTime(long var0) {
      double var2 = var0 / 1000.0;
      return var2 < 10.0 ? String.format(S.d("9j1apswrBmVMSA==", 730760386), var2) : (int)Math.ceil(var2) + S.d("hKQ=", 2102601552);
   }

   private static String duration(PotionEffect var0) {
      if (!var0.getIsPotionDurationMax() && var0.getDuration() < 32767) {
         int var1 = var0.getDuration() / 20;
         return var1 / 60 + S.d("2LU=", -1354908327) + (var1 % 60 < 10 ? S.d("GT0=", 2078084033) : "") + var1 % 60;
      } else {
         return S.d("i971jnQiuj5sqw==", -463060592);
      }
   }

   private float scaleFactor() {
      return Math.max(0.5F, Math.min(2.0F, this.scale.getInt(100) / 100.0F));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
         boolean var3 = var2 != null && var2.isUsingItem() && var2.getItemInUse() != null && var2.getItemInUse().getItem() == Items.milk_bucket;
         if (var3) {
            this.milkUseLeft = var2.getItemInUseCount();
         } else if (this.wasDrinkingMilk && this.milkUseLeft <= 1) {
            this.milkEndAt = System.currentTimeMillis() + 30000L;
         }

         this.wasDrinkingMilk = var3;
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && !(var2.currentScreen instanceof HudEditor)) {
         List var3 = this.rows(false);
         if (!var3.isEmpty()) {
            FontRenderer var4 = var2.fontRendererObj;
            int[] var5 = this.contentSize(var4, var3);
            float var6 = this.scaleFactor();
            int[] var7 = this.placeBox(
               var1.resolution.getScaledWidth(), var1.resolution.getScaledHeight(), Math.round(var5[0] * var6), Math.round(var5[1] * var6)
            );
            GlStateManager.pushMatrix();
            GlStateManager.translate(var7[0], var7[1], 0.0F);
            GlStateManager.scale(var6, var6, 1.0F);
            this.drawList(var4, var3, var5[0], var5[1]);
            GlStateManager.popMatrix();
         }

         if (this.crosshair.getBoolean()) {
            this.drawCrosshair(var2, var1.resolution);
         }
      }
   }

   private int[] contentSize(FontRenderer var1, List<Recovered_21.Row> var2) {
      int var3 = this.showIcon.getBoolean() ? 18 : 0;
      int var4 = 0;

      for (Recovered_21.Row var6 : var2) {
         int var7 = 0;
         if (this.showName.getBoolean()) {
            var7 = Math.max(var7, var1.getStringWidth(var6.name));
         }

         if (this.showTime.getBoolean()) {
            var7 = Math.max(var7, var1.getStringWidth(var6.time));
         }

         var4 = Math.max(var4, var7);
      }

      int var8 = var3 + (var3 > 0 && var4 > 0 ? 3 : 0) + var4 + 8;
      int var9 = var2.size() * 20 + 4;
      return new int[]{var8, var9};
   }

   private void drawList(FontRenderer var1, List<Recovered_21.Row> var2, int var3, int var4) {
      if (this.background.getBoolean()) {
         drawCard(0, 0, var3, var4);
      }

      int var5 = this.showIcon.getBoolean() ? 18 : 0;
      int var6 = 4 + var5 + (var5 > 0 ? 3 : 0);
      byte var7 = 4;

      for (Recovered_21.Row var9 : var2) {
         if (this.showIcon.getBoolean() && var9.iconIndex >= 0) {
            this.drawIcon(var9.iconIndex, 4, var7);
         }

         boolean var10 = this.showName.getBoolean() && this.showTime.getBoolean();
         if (this.showName.getBoolean()) {
            int var11 = this.nameInColour.getBoolean() ? 0xFF000000 | var9.colour & 16777215 : Theme.text();
            var1.drawStringWithShadow(var9.name, var6, var7 + (var10 ? 1 : (18 - var1.FONT_HEIGHT) / 2 + 1), var11);
         }

         if (this.showTime.getBoolean()) {
            int var12 = var10 ? var7 + 10 : var7 + (18 - var1.FONT_HEIGHT) / 2 + 1;
            var1.drawStringWithShadow(var9.time, var6, var12, Theme.textDim());
         }

         var7 += 20;
      }
   }

   private void drawIcon(int var1, int var2, int var3) {
      Minecraft.getMinecraft().getTextureManager().bindTexture(INVENTORY);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawTexturedModalRect(var2, var3, var1 % 8 * 18, 198 + var1 / 8 * 18, 18, 18);
   }

   private static void drawCard(int var0, int var1, int var2, int var3) {
      Theme.refresh();
      int[] var4 = Theme.stops();
      if (Snowy.instance.getGuiConfig().glow()) {
         Draw.glow(var0, var1, var2, var3, 4.0F, 6.0F, 1610612736, null);
         Draw.round(var0, var1, var2, var3, 4.0F, Theme.window() & 16777215 | -603979776);
         Draw.roundGradient(var0, var1, var2, var3, 4.0F, var4, 28);
         Draw.roundOutline(var0, var1, var2, var3, 4.0F, 1.0F, -1862270977, var4);
      } else {
         Gui.drawRect(var0, var1, var0 + var2, var1 + var3, Theme.window() & 16777215 | -939524096);
         Gradient.rect(var0, var1, var0 + var2, var1 + var3, var4, 32);
      }
   }

   private void drawCrosshair(Minecraft var1, ScaledResolution var2) {
      if (var1.currentScreen == null) {
         ArrayList var3 = new ArrayList();
         if (this.crSpeed.getBoolean()) {
            var3.add(Potion.moveSpeed);
         }

         if (this.crJump.getBoolean()) {
            var3.add(Potion.jump);
         }

         if (this.crRegen.getBoolean()) {
            var3.add(Potion.regeneration);
         }

         if (this.crFatigue.getBoolean()) {
            var3.add(Potion.digSlowdown);
         }

         if (this.crInvis.getBoolean()) {
            var3.add(Potion.invisibility);
         }

         long var4 = this.crMilk.getBoolean() ? this.milkLeft() : 0L;
         if (!var3.isEmpty() || var4 > 0L) {
            FontRenderer var6 = var1.fontRendererObj;
            int var7 = var2.getScaledWidth() / 2;
            int var8 = var2.getScaledHeight() / 2 + this.crBelow.getInt(8);

            for (Potion var10 : var3) {
               PotionEffect var11 = Recovered_1i.effect(var1.thePlayer, var10);
               if (var11 != null) {
                  String var12 = crosshairTime(var11);
                  int var13 = this.crColors.getBoolean() ? 0xFF000000 | crosshairColour(var10) & 16777215 : -1;
                  var6.drawStringWithShadow(var12, var7 - var6.getStringWidth(var12) / 2.0F, var8, var13);
                  var8 += var6.FONT_HEIGHT + 1;
               }
            }

            if (var4 > 0L) {
               String var14 = milkCrosshairTime(var4);
               int var15 = this.crColors.getBoolean() ? -525 : -1;
               var6.drawStringWithShadow(var14, var7 - var6.getStringWidth(var14) / 2.0F, var8, var15);
            }
         }
      }
   }

   private static int crosshairColour(Potion var0) {
      if (var0 == Potion.moveSpeed) {
         return 9425919;
      } else if (var0 == Potion.jump) {
         return 10217612;
      } else if (var0 == Potion.digSlowdown) {
         return 13619151;
      } else if (var0 == Potion.regeneration) {
         return 16756695;
      } else {
         return var0 == Potion.invisibility ? 13224416 : var0.getLiquidColor();
      }
   }

   private static String crosshairTime(PotionEffect var0) {
      if (!var0.getIsPotionDurationMax() && var0.getDuration() < 32767) {
         double var1 = var0.getDuration() / 20.0;
         if (var1 < 10.0) {
            return String.format(S.d("IzUAz0Wybc2f7g==", 785335534), var1);
         }

         if (var1 < 60.0) {
            return (int)Math.ceil(var1) + S.d("QhQ=", 2013105748);
         }

         int var3 = (int)Math.ceil(var1);
         return var3 / 60 + S.d("2no=", -578952320) + (var3 % 60 < 10 ? S.d("JFA=", 397031586) : "") + var3 % 60;
      } else {
         return S.d("1ss=", 1205811016);
      }
   }

   @Override
   public double hudX() {
      return this.hudX.getDouble(0.5);
   }

   @Override
   public double hudY() {
      return this.hudY.getDouble(0.08);
   }

   @Override
   public void setHud(double var1, double var3) {
      this.hudX.set(var1);
      this.hudY.set(var3);
   }

   @Override
   public int[] previewSize(FontRenderer var1) {
      int[] var2 = this.contentSize(var1, this.rows(true));
      float var3 = this.scaleFactor();
      return new int[]{Math.round(var2[0] * var3), Math.round(var2[1] * var3)};
   }

   @Override
   public void drawPreview(FontRenderer var1, int var2, int var3) {
      List var4 = this.rows(true);
      int[] var5 = this.contentSize(var1, var4);
      float var6 = this.scaleFactor();
      GlStateManager.pushMatrix();
      GlStateManager.translate(var2, var3, 0.0F);
      GlStateManager.scale(var6, var6, 1.0F);
      this.drawList(var1, var4, var5[0], var5[1]);
      GlStateManager.popMatrix();
   }

   private static final class Row {
      final int iconIndex;
      final String name;
      final String time;
      final int colour;

      Row(int var1, String var2, String var3, int var4) {
         this.iconIndex = var1;
         this.name = var2;
         this.time = var3;
         this.colour = var4;
      }
   }
}
