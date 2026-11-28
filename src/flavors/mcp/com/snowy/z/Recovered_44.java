package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_44 {
   public static final String CAT = S.d("nvTjC08VIEpM+bkEJXh0WA==", 1310146084);
   private static Recovered_44 instance;
   private final Property enabled;
   private final Property star;
   private final Property fkdr;
   private final Property tags;

   public Recovered_44(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("GdnrOOfz7Uki1+MA1fAAaQ==", 138778871),
         S.d("G3dhG/zGVkueiItis8g=", 268648882),
         false,
         S.d("geKKjOPaZELOqRDG53/TgS1R/o9DpUdX+tCNnmo1cV8jjqZzN0+hMlHaS13bAKkamDBqQCw/ORKUmYDSTE7gvsy5rciLmKl9JX+V1P5VPDJJGrQ7tbpN1g==", -453329676)
      );
      this.star = var1.get(
         S.d("d2ruyudzQKGwsaCpvQmF8A==", -705153399), S.d("hb6NbDoJmsc=", -1605179878), true, S.d("+zE0pkfKK0t+VdX8CyAm++4/WUQVuAScwGaV+8Dq", -711014895)
      );
      this.fkdr = var1.get(
         S.d("ke65aGub6nuCPF2eePpCeA==", -895355556), S.d("NXg2BRZ+p2Y=", -1062094937), true, S.d("KIhbyiIbpug41Q8gccG3Asue7CdWEw==", 280669630)
      );
      this.tags = var1.get(
         S.d("9ik231iqFHyMHh7QHKy/Zw==", -2111204399), S.d("BEvocbWlNhA=", 293116101), true, S.d("Crje1bxrlyPzxbWjLKPJdQJ+N5nZew==", 210389819)
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property starProp() {
      return this.star;
   }

   public Property fkdrProp() {
      return this.fkdr;
   }

   public Property tagsProp() {
      return this.tags;
   }

   public static boolean active() {
      return instance != null && instance.enabled.getBoolean();
   }

   public static boolean showStar() {
      return instance != null && instance.star.getBoolean();
   }

   public static boolean showFkdr() {
      return instance != null && instance.fkdr.getBoolean();
   }

   public static boolean showTags() {
      return instance != null && instance.tags.getBoolean();
   }
}
