package com.snowy.auth;

import java.security.PublicKey;
import java.util.Base64;

public final class Keys {
   public static final String PUBLIC_KEY_B64 = S.d(
      "+cKKFXjl1cSQfShv14FlujQ6p15avyiwcbi1cUNXYT6EbVhnCMsl+ojWiXIVWK83p4FuzM68J4pmLbBCo27CZO+/PXDdwIu6Cyt9evuZb6EBfacvhNGAFmipT+EdX3mxZrfZALIhIZst+n7nia00ECzsch2FtJK2i2AY0B49iYaMVa89KqsLFykJUbLgc5B8QsLU8sGLdedRQxDMqZ6A/xmkkAoNoXDzFrJ1p1Q5+2NWhfEVevq3zjMJl+grqsoClPR4l0OLez1GPXvGCbz6ubHzdYbto3gx06GdnHqKO8uONV8DI2NTqJz6054KXEWsjTLQuqqrr38=",
      -1207714032
   );
   public static final String ACTIVATION_URL = System.getProperty(
      S.d("s6jRMc7zsiF67XUYsGwfI6Dhg60T07+qZ5jjlA==", 876855598), S.d("uQA+Ak/Ic0GF6CQ3yat5IBPt9wkafeqzNZ3Th/UKGileyPMo17YL/ojjijyJp7wpiQimwASe", -580526385)
   );
   private static PublicKey parsed;

   private Keys() {
   }

   public static PublicKey publicKey() {
      if (parsed == null) {
         parsed = Crypto.ecPublicKey(
            Base64.getDecoder()
               .decode(
                  S.d(
                     "LVMNaum3LSnZlThZ9gPcP1PoTvJGRTLLV6bzPlOvI6WmH3ipekHg6HgPpqhrlwuZWIlnu5lFdUtuPIk5s5kFYjnkLWRHkFDtILkXj25jocEm1xvf/9YTs0Jqgwf4qB5KtOgQvkyceTYRxZA9zWkmHpW0UakBm4QMsWsEfq1woJOxiAdcYzc8v59crVsrhXJxjClpxyEr/D/lIL1zOjobi+kxMcOOoyhZ6LztlXhc46vB2bzQYZaoJnspnzNwUEsicoY2GojyYaxlD9IIsKQ/IyQlWuk3+DynvG1uS2Yh/VE5EQNIhIFgwOlONU2X/3bc+6zrxncVs00=",
                     1353679283
                  )
               )
         );
      }

      return parsed;
   }
}
