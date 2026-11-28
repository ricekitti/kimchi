package com.snowy.z;

import com.snowy.auth.S;

public final class Recovered_18 {
   public static final int NONE = -536870912;
   public static final int LAND_WINDOW = 10;
   public static final int KNOCKBACK_POSTPONE = 3;
   private int startAt = -536870912;
   private int forLanding = -536870912;
   private int left;
   private int startedAt = -536870912;
   private boolean applied;
   private int length = 1;

   public static int deadline(int var0, int var1) {
      return var0 + 10 - 1 - var1;
   }

   public String hit(int var1, int var2, int var3, int var4) {
      if (this.startAt == -536870912 && this.left <= 0) {
         this.length = var4;
         int var5 = var1 + Math.max(1, var2);
         String var6 = "";
         if (this.startedAt != -536870912 && var5 < this.startedAt + var3) {
            var5 = this.startedAt + var3;
            var6 = S.d("+02nt/Ek2T7CpskHpTYxGWQdlC9uwhFPjopUR7CiPVs/JeDXRIuSpX8mcTnB+avtrQc0jWgPmjNSne6E", 520272853);
         }

         int var7 = deadline(var1, var4);
         if (var5 > var7) {
            var5 = Math.max(var1 + 1, var7);
            var6 = var6
               + S.d(
                  "/Gikyr05EqZ0i5yceDkEJzqs13vOjVOkSfMavW5R1ySRthhnSLRWHsfWFw6Pxporw1HoYCndjaf/tORTp6QA5uvrV1qL4TPk0Ax9+u9uj/EmTMUuSDurQhntNi8D9MsHwUUqY0Gah9YSggqZIU+hNtJfPgo=",
                  -2047698392
               );
         }

         this.startAt = var5;
         this.forLanding = var1;
         return S.d("6b6jiZxCGm4lvGN9R75QF3oxwg5Z4ZDBDDJc+7z2sUc=", 1833331374)
            + var5
            + S.d("xEjiIiA2nTvhol9r0WHdSsoC/sc=", -598170106)
            + (var5 + var4)
            + S.d("CzqgK1BA3aLpm/Hla/vhzJxDydDr/GbXQNYbJHFH3UU8I2SeghA409OW", 1676907441)
            + (var1 + 10)
            + var6;
      } else {
         return S.d("Zvrl5z4mTd0Lv/BCHPbj0g9PDXUXd1mQ26uiJ2DWJXidJQDZ", 1291992238)
            + (this.left > 0 ? S.d("zpbyf7x5tV5pXXAPfuA=", 1957618943) : S.d("+YW4Qyzaq5tTJC0z2/A=", -38413181));
      }
   }

   public String knockback(int var1) {
      if (this.left > 0 && this.applied) {
         this.left = 0;
         return S.d(
            "4PjQaW4CdXUPQ3LRIpzKJToh3+vqMYE4Ltb9OeVUgVDagUapQBf/h8N2EkbZGDDttOVu0QPV6JhmStRVyc90V/H15rQBAhrwghUlmZgofjH+j4IObDZdq0ttU/no+iofuK79WoNUW2Xd4+UxZoejn73YG35br2TeJ1yd4Q==",
            82305625
         );
      }

      if (this.left <= 0 && this.startAt == -536870912) {
         return null;
      }

      int var2 = this.forLanding == -536870912 ? Integer.MAX_VALUE : deadline(this.forLanding, this.length);
      int var3 = Math.min(var1 + 3, var2);
      if (this.left <= 0 && this.startAt > var3) {
         var3 = this.startAt;
      }

      var3 = Math.max(var3, var1);
      this.left = 0;
      this.startAt = var3;
      return var3 >= var1 + 3
         ? S.d("Ymw174fgEE4HYXQEoNnhLkR498pELngcT2esh4lk", -115054412)
            + var3
            + S.d("B+A7HGcU/tt43rmsXuXEZioEJpRKI0WGD2ppqOte/ASNLrgMeHbRPczki/I5uQ==", 107737421)
         : S.d("UVoDNLIoqNY+HFRwLcpLDxtM4XsEvpsl47/SxmNz", 1120298251)
            + var3
            + S.d("OqQ8VEY1VkLxBFowvbvnCAQTGNy6GEIZxI8LTqVNa0W77DIervqU34Em0WZ966IiGL/z1MKpQ/bsstYorSxFhcdwUWezdi4xw2f51h/T+HJSJdMUIE0=", -1313412889);
   }

   public String startOfTick(int var1, boolean var2) {
      if (this.startAt != -536870912 && var1 >= this.startAt) {
         this.startAt = -536870912;
         if (!var2) {
            this.forLanding = -536870912;
            return S.d(
               "7CwpHeVIlKY5kj/R0omxcTGteVy2I3c71+Xepttq9MBkMFb6Fz/W+m8Mjicn/sOCfZg+UY2HLXc+tsuOgViPdkl5lyH38uTPqHY2RBGQiXHKXiul3QiCB/25S7wEPfEjYN2sSDcXESYSgQei6DFDlzySKf5Cm4xsWYj6c0CFlElgz1bS5NWXXIXEjHx1gP9ED5HXLW/qMEu2Hv48ALF1b9URgnrid+YWAhDUeEQVGPl9zg==",
               -1261004098
            );
         } else {
            this.left = this.length;
            this.startedAt = var1;
            this.applied = false;
            String var3 = this.forLanding != -536870912 && var1 > deadline(this.forLanding, this.length)
               ? S.d("it8HCqFKTk7HItqq0CqbviPs3rhmZW2vejrSsO8WV2OqKzaHOD0FQxBQZpKjYq38Z+kiYQ==", 1316521726)
               : "";
            this.forLanding = -536870912;
            return S.d("ZZzQUzaSdag076OoHBE=", -1657969114)
               + this.length
               + S.d("LmRRUKurudRyTA==", 1185279888)
               + (this.length == 1 ? "" : S.d("yBk=", -2047121846))
               + S.d("spYvSVXrwGU6vdvmy9isjVEw7TE5p/eKDTcVGA==", -1678620111)
               + (var1 + this.length)
               + var3;
         }
      } else {
         return null;
      }
   }

   public void applied() {
      this.applied = true;
   }

   public void ran() {
      if (this.left > 0) {
         this.left--;
      }
   }

   public boolean running() {
      return this.left > 0;
   }

   public boolean waiting() {
      return this.startAt != -536870912;
   }

   public int ticksUntilStart(int var1) {
      if (this.left > 0) {
         return Math.max(0, this.startedAt + this.length - var1);
      } else {
         return this.startAt != -536870912 ? Math.max(0, this.startAt - var1) + this.length : -1;
      }
   }

   public void reset() {
      this.startAt = -536870912;
      this.forLanding = -536870912;
      this.left = 0;
      this.startedAt = -536870912;
      this.applied = false;
   }
}
