package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class n {
   public static final String CAT = S.d("ThlfptlgSjNCXMg7zzb4R5ZR4T5CTztdLoEZkA==", 1042107501);
   public static volatile boolean enabled = true;
   public static volatile double renderDistance = 256.0;
   public static volatile boolean players = true;
   public static volatile boolean resources = true;
   public static volatile boolean fireballs = true;
   public static volatile boolean pearls = true;
   public static volatile boolean others = false;
   private final Configuration configuration;
   private Property enabledProp;
   private Property renderDistanceProp;
   private Property playersProp;
   private Property resourcesProp;
   private Property fireballsProp;
   private Property pearlsProp;
   private Property othersProp;

   public n(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   private void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("gHB//NybyF5njNf8wvT9zSCY57phuLd8nJHH6g==", 1304662340),
            S.d("Uu7BVzaaKmoySW5YtRY=", -731177360),
            true,
            S.d("t/1wIbACkWXq4PVfP3opMv+H9+lhM0zA3fLZrGs6wwQ8fzG96Broavy5teHftH9UxPlCDXKDsscSr9zx/o6EtNvmjCM3GLZV", 817301418)
         );
      this.renderDistanceProp = this.configuration
         .get(
            S.d("S1b1XnVYfxzClHCka1dgqx4nZtq76TFKgDAGpQ==", -531393118),
            S.d("DdIQolG1bMcdpJW6SLxmGv2Zmu3/V0d97wPM1tOP", 963990661),
            256.0,
            S.d("ZNFBrLPMz3ucRRt9t+dL88iWbq7nnZV/gJ88hqzz0m+gvstw9BbRveYpXSeVXKX3FmsgriAS0SHMj7FhqYAwGQ==", 570871381),
            1.0,
            1024.0
         );
      ConfigCategory var1 = this.configuration.getCategory(S.d("VkXBPTHBn1Y6eulgyWTHqA56GSTlTU9Y9MVcsg==", -1916162803));
      boolean var2 = var1.containsKey(S.d("cF8m72QS3CgqOscPd+emR2cDcJ9aTQ==", 938456061))
         && !var1.get(S.d("5VJCrAEcLLcPRWaGeW0K2Vu+pwrK5g==", -1708854250)).getBoolean(true);
      var1.remove(S.d("S2JYPofe0KRtiEw2T8F7rF3cWmtFXQ==", 1617464403));
      this.playersProp = this.configuration
         .get(
            S.d("P1fwZMB/N7J/ifEeXN2QMzg5cMT6jcKMH0xh5g==", -961680431),
            S.d("lA/bADcUGmP/Ms+6RPI=", 1203359657),
            true,
            S.d("Muv4z7dX77X4EZYcrZvPOmGvVFqI/lbgu5OCJaQlCxrcwJRzIgQ=", -1053615706)
         );
      this.resourcesProp = this.configuration
         .get(
            S.d("wWQf+iR9RgBeXurPZiUHvMFDTTa0UCfLV+XJ3A==", -582988821),
            S.d("wrDO7KakjSdIYQWRi3SGLmFn", 100905036),
            true,
            S.d("UIyEtK5B+y8fcxPeHr+S+UulMZmQMz6kJ/P7YDw9y7ITgmgrn1OqUQHHimRIYazRpR0h6lFMUymbsg==", -1568975034)
         );
      this.fireballsProp = this.configuration
         .get(
            S.d("ysRRqeL4HZBeIU9cEfCIg8XwJTJ4sc4vJDAw+w==", 1210619021),
            S.d("wOtbCurDTkH4hyUo/P0ul2oI", -1882836285),
            true,
            S.d("NCD2f9slAldHIZKGaQP/BFfhCFSMfn/vYzH5ecznK1oxPmNdNTzuvt8l", 208857943)
         );
      this.pearlsProp = this.configuration
         .get(
            S.d("YBnR7aIEw52ehFoGWtsQ0bE7Is88NxgeWh4uTg==", 1275570793),
            S.d("xFnKZ5vlRJK7JcGh", -404937715),
            true,
            S.d("eoahwSvqAqA7IYXKCJiWaxwgL99oTpHK5yb6wlQLAd4TlkciQLDj/1Zwy390fL8rJ8s=", -56111209)
         );
      this.othersProp = this.configuration
         .get(
            S.d("lD/YfdX+TEiTZ9sX97DIxs4m/k88WX4c51Xv7A==", -1661259728),
            S.d("nyCaE5LVEtPivwyD", -1523766349),
            var2,
            S.d("nYayv7APKoykneHyMMqP7/QEjieX6mnQtIhL1lvDRknl6BA91I88zGETXiHnPICzL9x2hJq+9tK3EYmK", -2033573414)
         );
      this.sync();
   }

   public Property getEnabledProp() {
      return this.enabledProp;
   }

   public Property getRenderDistanceProp() {
      return this.renderDistanceProp;
   }

   public Property getPlayersProp() {
      return this.playersProp;
   }

   public Property getResourcesProp() {
      return this.resourcesProp;
   }

   public Property getFireballsProp() {
      return this.fireballsProp;
   }

   public Property getPearlsProp() {
      return this.pearlsProp;
   }

   public Property getOthersProp() {
      return this.othersProp;
   }

   public void sync() {
      enabled = this.enabledProp.getBoolean(true);
      renderDistance = this.renderDistanceProp.getDouble(256.0);
      players = this.playersProp.getBoolean(true);
      resources = this.resourcesProp.getBoolean(true);
      fireballs = this.fireballsProp.getBoolean(true);
      pearls = this.pearlsProp.getBoolean(true);
      others = this.othersProp.getBoolean(false);
   }
}
