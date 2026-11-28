package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;

public final class Recovered_1m extends Mod {
   private static Recovered_1m instance;
   private final Property intensity;

   public Recovered_1m(Configuration var1) {
      super(
         var1,
         S.d("JFRVL0mh+oLBlF/ljoTULA==", 2012519931),
         S.d("L4kBVqvy3Gz3JtqY", -51646049),
         S.d("0PQw2EOkNskARkCFY4Ukb2AFldN5hmNQu4VDMBlUpJgrJy8mz+cjIX80xGT2treM/7Uaq52daK0P9J/XMkmDRElJh5W4qPiVztRjqReAo07/yvIM", 617207278)
      );
      instance = this;
      this.intensity = this.num(
         S.d("XmL8d6UAUyjZQw==", 1446065355),
         S.d("SDTJjwCq79+ejShw2qRRImMf", -622198860),
         0,
         0,
         100,
         S.d("jqM=", -1684186691),
         S.d("Rv5Fi8I/yexAFvYoLvqX5dgjWZsjbvWv5hWnltkJYNkkYjHKI0f7dtTbiU6Rg5t0tzpck4a7r9o2gCZdIOUSpFnPBnY+0gAn", -1208162960)
      );
   }

   @Override
   public String suffix() {
      return this.intensity.getInt(0) + S.d("+oc=", 289242429);
   }

   public static boolean replace(float var0) {
      Recovered_1m var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.on() && var2.ac() instanceof pr) {
         pr var3 = (pr)var2.ac();
         if (var3.bn() <= 0.0F) {
            float var4 = var3.ax + var0;
            bfl.b(40.0F - 8000.0F / (var4 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         float var7 = var1.intensity.getInt(0) / 100.0F;
         float var5 = var3.au - var0;
         if (!(var5 < 0.0F) && !(var7 <= 0.0F) && var3.av > 0) {
            var5 /= var3.av;
            var5 = ns.a(var5 * var5 * var5 * var5 * (float) Math.PI);
            float var6 = var3.aw;
            bfl.b(-var6, 0.0F, 1.0F, 0.0F);
            bfl.b(-var5 * 14.0F * var7, 0.0F, 0.0F, 1.0F);
            bfl.b(var6, 0.0F, 1.0F, 0.0F);
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
