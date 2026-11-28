package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class i {
   public static final String CAT = S.d("NISbOs4IjH2HKz1OFGceBw==", 1652538922);
   private static i instance;
   private final Property enabled;
   private final Property star;
   private final Property fkdr;
   private final Property tags;

   public i(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("xWritX7Kk/0yHaxeWt29Iw==", 1150211188),
         S.d("W57mzNAWrTx5vgIUX7w=", 747641428),
         false,
         S.d("Jl/fYJXSB0sYiR7CALuFwcUEQPjp84c0Tbj48SxaT/OVQMWQiX82fC6Pqanao/WUfi562Qv8TwT4C1d9jDNT9OgSh+WrODBBoRY27LY4U3GyubrHJBZz8g==", -1939375661)
      );
      this.star = var1.get(
         S.d("VDK1mBCusmALnDIPReBrMg==", 718273264), S.d("UEy5RcG1xPk=", 596858530), true, S.d("dkR+KPNaBfzJerMvHYs78EDY0xj1wxAy0NrQf9L8", -1612462997)
      );
      this.fkdr = var1.get(
         S.d("AMoyxxEYfK7k6A9Hpx8qJQ==", 1812808033), S.d("dxgo+ll20E4=", 94448367), true, S.d("Go8REVLjcMKbB/Po79L78aFgSmU3pw==", -164829766)
      );
      this.tags = var1.get(
         S.d("8Wmws+UMZQs5jJwUBpM0eQ==", -1868068384), S.d("XXX3TNVGeEo=", -302484799), true, S.d("fRQ71m3RIPOYTEshjH3Afa+Fqz3wSQ==", 2034617253)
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
