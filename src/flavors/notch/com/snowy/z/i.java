package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class i {
   public static final String CAT = S.d("M87mBSguJzk79IBzheDfCw==", 687717275);
   private static i instance;
   private final Property enabled;
   private final Property star;
   private final Property fkdr;
   private final Property tags;

   public i(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("W1n2xIgFrN6+0KCYHALqNQ==", 840151479),
         S.d("5MRPgVlWPzxXdo3es7c=", -1920579689),
         false,
         S.d("G73GJg7xcY5x/WfHRpIc3OYV12PYBZQGD4q/MJbNgRFgVzQwYltbpxzuhCb6O/MPlGlT0rXK/JwZ/qbxKHBMpA8kjQAgc+hnNma3qQdDXsl6uL9mIzwFwA==", 165254943)
      );
      this.star = var1.get(
         S.d("QjQsGi10yKvyOINKYhNTVg==", -266025067), S.d("NcvBouTB07I=", 1696958735), true, S.d("HQnjaP6dq0xKsQzKKvpFhCPPZhCMnIszXAGfNPw7", -398764581)
      );
      this.fkdr = var1.get(
         S.d("98UFyePebgNQzzBagE2owA==", -732492987), S.d("GZquHWNIVoA=", -665524603), true, S.d("7JlxkVrUnG4ddNgSfUximlb4rHA2sg==", 15561347)
      );
      this.tags = var1.get(
         S.d("Jl9Tx+VfuQIcp5FMg6JaqQ==", 918216312), S.d("ic1n+k9W2SE=", 1279302348), true, S.d("XSnb22sqd2GQEtADI13L8LqcSxFx+Q==", -1342286340)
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
