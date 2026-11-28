package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class l {
   public static final String CAT = S.d("HFE0qa7gco7oYKzPXJwQ6lgQygoL2jTcOeBwnQ==", 1602861410);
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

   public l(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   private void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("7piGZNS8XfWHAU1JRVbHwVT+2apLaD3Bs2twvQ==", 1601656009),
            S.d("EZ+sqAgGYqkuLJ6QMWY=", 199006913),
            true,
            S.d("JaI83SCynEMjhU0kgukxHMwqh9gEr8/AnsVqngl8ATcQb0NIhMpB5pNG/y/GDg5+Bk3MS1LsiQtv2ug9vwqWPtVxpaEHxiHh", 2007509955)
         );
      this.renderDistanceProp = this.configuration
         .get(
            S.d("JgTJmivTx+spV8XUj6p6q1H7DykPZf0+FQ0srA==", -750567221),
            S.d("WCnjcus4gpnFhue0DTLz2Q5LQxr5rVN9d3SLc4Uv", -1284394655),
            256.0,
            S.d("gBhkla/k2wmZEUmoujZSXGsNQG6aayZmRel7abZNUDOGOAlV4Cy03J6ILW3d3+0rIdXMOD6myVlb2wlAZkRpzg==", 1986201503),
            1.0,
            1024.0
         );
      ConfigCategory var1 = this.configuration.getCategory(S.d("z79Xjc46i+YqQpVLGCqCpiOcsx6z8camdULHaQ==", 951817937));
      boolean var2 = var1.containsKey(S.d("AGFRmdPkjSyJXzNPREdHEx52zuDe+g==", 1746385522))
         && !var1.get(S.d("S0GQ3tOVndaNTqqYfWPXiQyhM/IZSg==", -1649919251)).getBoolean(true);
      var1.remove(S.d("jkjBFCkqkfLfeh8hVeU1KIfOOksVdw==", -1827404391));
      this.playersProp = this.configuration
         .get(
            S.d("CIlmIRLKkYMlD/oRtjItHe0qksBsvdKblzfkWQ==", 2074447748),
            S.d("0YD9dxmgSYqZxsWZHGY=", -2025092812),
            true,
            S.d("kUioEr2Lje4SxVRwUxMg91muu6evpuiUXG91pzv8NntDGICw8Jw=", -2022985347)
         );
      this.resourcesProp = this.configuration
         .get(
            S.d("uZxfIKBMBP+KTioWwe+8p9LvHgnHUrQj1CSY4g==", -870617319),
            S.d("qA8HU+ZqY+UNp+dA5DlTz86W", 1658256535),
            true,
            S.d("l4b0AxQfxme3AgdstoNcgwfByU4tnJ8NBKlFSJJ7+8rQ51uRbLpXOVThPZyQsDDVdsSmI+nTcWaWTA==", 764863348)
         );
      this.fireballsProp = this.configuration
         .get(
            S.d("g2A3WSgsTTswbNKc2Mq60kvxOn95McyE5rONIA==", -2030340196),
            S.d("+g09EkvXDpKjn5QkFcrcXFnq", 1564929776),
            true,
            S.d("QGgF3c55g56yaSOhb56pximFiQtoBmeQA92Xfpra4rsGUOVMr5Un0H4g", -1668135879)
         );
      this.pearlsProp = this.configuration
         .get(
            S.d("WXKe+dAItge2OjigoglzTSeGi4RZdhzKjmFfOw==", 1693221485),
            S.d("jn6nyOXNg5QTqU36", 735499736),
            true,
            S.d("VIT5f1K4AS8S6/7aSkJIQwWUFpF3fCgiPhYup+11NrFtk5AH4EsafqXNgBsZvv/ecCI=", 184047498)
         );
      this.othersProp = this.configuration
         .get(
            S.d("AdzmH/krIGj/JfH4fa6cIOAk7egEQFIY8wsacg==", 2120426805),
            S.d("petccnJ4O/H6jmo+", 147287690),
            var2,
            S.d("NLckMyUDeZmTP+/h3u6uGtu0VhANmdkGoY/5cyB6XdKaKmJEzNjCgSE++Yo1sDz4QKuDPg1HKY3JmBvo", 786461314)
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
