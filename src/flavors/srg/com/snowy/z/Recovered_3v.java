package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public final class Recovered_3v {
   public static final String CAT = S.d("04mrbzGfJMt7DdwfoxRO/kyb", -866153352);
   private static final String NAME = S.d("RWK3WmcUpXGMRfcwV5Wp89zuXRw=", 402759829);
   private static Recovered_3v instance;
   private final Property enabled;
   private final Property health;
   private final Property inVoid;
   private final Property voidFall;
   private final Property leaveKey;
   private World leftWorld;

   public Recovered_3v(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("p320pFFSbQOppkG7rrAKylTF", -1946904306),
         S.d("+ESBN/tXW2Lyg0Qw3+g=", 2077076082),
         false,
         S.d("VDqHO7dCXjI9KyXm2FFoBNaP79YfpTjgI6SD/Y/SkqRQeZ/FpmtiuTIvjxxS6hEEYzq+ToUL1wHAkkDQ", 1238719771)
      );
      this.health = var1.get(
         S.d("Raak6V3essQrvSwpqOSBo+Xm", -613002300),
         S.d("CVyxP8O048woQfUR", -1767173320),
         6.0,
         S.d("/Rg8g7IVT31gvXEPmqSNmKVpROy5e0AZbn7AHGTlzIgqNMvQVQ0tC0YPEnbUmE6pb532Z7m7NZcSqm9z3PefzduKs+O79MDQE42geIi/S5SjJw==", 455436276),
         0.0,
         20.0
      );
      this.inVoid = var1.get(
         S.d("UAPa5wf/OP0S2zQY+ccrgTK2", 1040197111),
         S.d("SW3m+yE7cAp3bR2N4Ng=", 779104929),
         true,
         S.d("9ocUC/ZDIa0BKfb3b+iQthS6wecAm8GnaDY3wYfNOE2XUD/JF67KwH5IldeLWqQhHoXC44dC4X1WPOaH7KiPhwNT3jE=", -767036695)
      );
      this.voidFall = var1.get(
         S.d("DwY85gdNC++bcho5qwxf6t/a", -363584626),
         S.d("onaoVTgl1D7v91vUezX2SKM0", -1577522342),
         4,
         S.d("Qw6ikLRdLcEb9dWWeLZEtiTp+PApgzwQWic6GAnTeC4uBjJ/KbudCHSheqMsdnseVEM6Q/J9zzdakajVyxmyaSICZYTWMIlc6Bs1s7l45Cd5XdpQPnc=", 1479174652),
         1,
         30
      );
      this.leaveKey = var1.get(
         S.d("9+ijvBBPmC6Mv78aCepZLrsz", 1223130926),
         S.d("2sVtLq5KvAmivT0e6EmyFO7f", -1026551135),
         0,
         S.d("LehCtbIJKM5KGbHDFAR9Px9YAWNoe1PjQ/qRZKC9", 1031333369)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property healthProp() {
      return this.health;
   }

   public Property inVoidProp() {
      return this.inVoid;
   }

   public Property voidFallProp() {
      return this.voidFall;
   }

   public Property leaveKeyProp() {
      return this.leaveKey;
   }

   public static void onKey(int var0) {
      Recovered_3v var1 = instance;
      if (var1 != null && var1.enabled.getBoolean() && var0 != 0 && var0 == var1.leaveKey.getInt()) {
         var1.leave(Minecraft.func_71410_x(), S.d("gbEFf5P4", 844246357));
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END && this.enabled.getBoolean()) {
         Minecraft var2 = Minecraft.func_71410_x();
         EntityPlayerSP var3 = var2.field_71439_g;
         if (var3 != null
            && var2.field_71441_e != null
            && var2.field_71441_e != this.leftWorld
            && !var3.field_70128_L
            && !var3.field_71075_bZ.field_75100_b
            && inSkyWarsGame()) {
            double var4 = this.health.getDouble(6.0);
            if (var4 > 0.0 && var3.func_110143_aJ() > 0.0F && var3.func_110143_aJ() <= var4) {
               this.leave(var2, S.d("Sd+gP5ut3ZlvwVEZz6ZbfLtvewk=", 611228352));
            } else if (this.inVoid.getBoolean() && var3.field_70181_x < 0.0 && var3.field_70143_R >= this.voidFall.getInt(4) && overVoid(var2, var3)) {
               this.leave(var2, S.d("7plYD9BKGkpiQQMuaVxoLBxJfEW0shP71+EfrSGsR035Vn+snKMwWzDz", -387065167));
            }
         }
      }
   }

   private void leave(Minecraft var1, String var2) {
      if (var1.field_71439_g != null && var1.field_71441_e != this.leftWorld) {
         this.leftWorld = var1.field_71441_e;
         var1.field_71439_g.func_71165_d(S.d("/ZOdeg==", 1672329486));
         Conditions.message(S.d("mQx+qR8PA52kcKXff85lkyHqNc8=", -227930332), S.d("w+JgU+nS2qBaPzn0nrO/Bw==", -746394046) + var2 + S.d("kypykg==", -1372346278));
      }
   }

   private static boolean overVoid(Minecraft var0, EntityPlayerSP var1) {
      int var2 = MathHelper.func_76128_c(var1.field_70165_t);
      int var3 = MathHelper.func_76128_c(var1.field_70161_v);

      for (int var4 = MathHelper.func_76128_c(var1.field_70163_u); var4 >= 0; var4--) {
         if (var0.field_71441_e.func_180495_p(new BlockPos(var2, var4, var3)).func_177230_c().func_149688_o() != Material.field_151579_a) {
            return false;
         }
      }

      return true;
   }

   private static boolean inSkyWarsGame() {
      List var0 = Recovered_36.getScoreboardLines();
      if (var0 != null && !var0.isEmpty() && strip((String)var0.get(0)).toUpperCase(Locale.ROOT).contains(S.d("suU+4lTXOTdJYa9IOmY=", 2015981624))) {
         boolean var1 = false;
         boolean var2 = false;

         for (int var3 = 1; var3 < var0.size(); var3++) {
            String var4 = strip((String)var0.get(var3)).toLowerCase(Locale.ROOT);
            if (var4.contains(S.d("h5MHMLpjq+zDesR660JJULF1uuUkiDbB", 675541734))) {
               return true;
            }

            var1 |= var4.contains(S.d("tLtMM+UCqrcEiooyBGDLr63TPcI=", 1969550022));
            var2 |= var4.contains(S.d("ub6zoMV7AbLtY3Lc", 1817330052));
         }

         return var1 && var2;
      } else {
         return false;
      }
   }

   private static String strip(String var0) {
      return EnumChatFormatting.func_110646_a(var0).replaceAll(S.d("F4p6vWFk3WTrOP9N56Lwn2JUsIu+O/jW", 1899624351), "");
   }
}
