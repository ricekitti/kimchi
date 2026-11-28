package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_1p {
   public static final String CAT = S.d("bufTP7TItnjViusXx09KtdZGyHGmC3mrP0aB8Q==", -367307880);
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

   public Recovered_1p(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   private void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("QOmEHxmsMQ0i+ra4YMyr5vG7bD23u7LfTSX6Mw==", 452559507),
            S.d("dodrqawnjcuIkhfscz4=", 1669750555),
            true,
            S.d("dWzJxx1txIHvd0harBv1/4sqI3WIhoBpd2cseA/Eoaa4I3Fo+32Rifl+dRce6lrjUtJpt5TJcXMhNUdhuN0jOg5xx7FBicNH", 126969078)
         );
      this.renderDistanceProp = this.configuration
         .get(
            S.d("NzYFM8kdJdL/IHDogvGE0oHzTcpEudpGVeJC5A==", 1174593982),
            S.d("e4h2IqXJzqD90aLvHMiNXtYPuimaamtTD1Gsb6L/", 1234430153),
            256.0,
            S.d("XJGp9hQlQwWjqf/0dHCJqbAyh6To+WwJzaVeuPU3tAf4EmYD0Eh//9T4xsQEzWLaZt5aiGHYXIVJESgdzzKNFQ==", 2080408233),
            1.0,
            1024.0
         );
      ConfigCategory var1 = this.configuration.getCategory(S.d("knnl/u4KsJOYawCd4H38O7mYbpWnBDJER4atnQ==", -719079620));
      boolean var2 = var1.containsKey(S.d("em5EAHQSZmrsWqXyD4jAiIGZAp+8ZA==", 1662679379))
         && !var1.get(S.d("X4PQTEysVDa9zPCaokq4rNDbY4vRiw==", -1493780022)).getBoolean(true);
      var1.remove(S.d("G0WvQNDS8uH62JXuPLFjf1lQa17xeQ==", -842396167));
      this.playersProp = this.configuration
         .get(
            S.d("F1jUOkHlQFgzuHtWVah1dw6yYL7/WO34VCuIlg==", -811418539),
            S.d("Wdnm9bEklc0EvOwif28=", -1499018580),
            true,
            S.d("K/ByASnZ5LU05lRpmxyLbCoM9//o5oGZ3pTNhMSAHDr7M2L9r+w=", -739452343)
         );
      this.resourcesProp = this.configuration
         .get(
            S.d("BPxgdHyhFWFqryLAG24fT5MCi/I6v0roFOOlSA==", -1103049002),
            S.d("oqAomqyWE8M/DVgViKAJyB5z", 1343010324),
            true,
            S.d("DCANhlYl41CDEvrnxtyIekNuH2xgDKzvc+vZNlSvQR27K2eLBDcSknf7fV6+fVUavtkNoJ+ZUPnPUw==", 1592567554)
         );
      this.fireballsProp = this.configuration
         .get(
            S.d("jRg7hXQpfsKREuqhxJvone6djgEk3jp5lZAA8A==", 984940419),
            S.d("mfOfrksBKEUO5fCgxVu6utPY", -2044180818),
            true,
            S.d("jXIx5tePuUJnpVGf4Ri2SEy/gviPehaZfnBsX+xSMmZWFr1Tfv2+2BSO", 1543369914)
         );
      this.pearlsProp = this.configuration
         .get(
            S.d("g8pSbgrWI0RUhqFDonfgBrDR/oNny5cuUXGdGA==", 1652815979),
            S.d("ZL8TC+z8y0jN3QTh", -508943653),
            true,
            S.d("totQ20rqCMebeZSzsa5ICB3sfqLQb2/ioSU9Nu8FnKHBX8o39RUdkkciXMgW7d8l0bA=", 531224729)
         );
      this.othersProp = this.configuration
         .get(
            S.d("bPOYEOKqVoFRqXEe5upgRXdu5BwPKM1fWv/Fmw==", 147588778),
            S.d("A4Pd+CaTrdjr6pAW", -1044985473),
            var2,
            S.d("clitF/T9qXDYdm6yLOFjnQIU0QiZvT3QK1iTHn1wFrVoLq74kdE3y30Qo/nM3nGaKmk8fDGVfDaLibm9", -1798890843)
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
