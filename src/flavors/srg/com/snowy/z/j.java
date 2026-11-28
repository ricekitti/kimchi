package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class j {
   public static final String CAT = S.d("X+Grv3c+aaVOcvZXX5Upqg==", -2009187066);
   private static j instance;
   private final Property enabled;
   private final Property star;
   private final Property fkdr;
   private final Property tags;

   public j(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("PGO+cC/vD5wuxqsWX/rFnw==", -1677916577),
         S.d("dZxIBZMlCMBkKSI7tug=", -1839367151),
         false,
         S.d("ZZ3iLOZSqFcJBW8K574nJizqg2YTnaHBRHzU1sIu6T6G6zk1ohpFEZepE29eiyOUuygDuSgjFpD9fzSwfRTbOFKAfbW+kzU/ixsCvdTe0TR7LqwgCd5X8w==", 1385602182)
      );
      this.star = var1.get(
         S.d("DvXhvDBTznB3+TBGVgxBlA==", 1953295791), S.d("bvruj5Q7/Bw=", -825448132), true, S.d("nXNiSBzaWlMQ0rxO7RtHMjh3/zSHYzEvj9fPt/dk", -874214124)
      );
      this.fkdr = var1.get(
         S.d("hqNdPPIPP6V7aI3yrAsBQQ==", 488632268), S.d("PdYmY6IFmpI=", -1081904488), true, S.d("vOmaOOpMd/sZ49AlrfeIf8QtqStfPg==", 464607266)
      );
      this.tags = var1.get(
         S.d("qjMnoMrs4jFeEhfDHciDjw==", 1478966264), S.d("H7f/azgwjdg=", -1818710891), true, S.d("PpkyMBE47q3R0ZHbUG8RG399u8jyqw==", 1778627606)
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
