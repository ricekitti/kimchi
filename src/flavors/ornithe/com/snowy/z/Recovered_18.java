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
            var6 = S.d("bGHZG/HGnPEytVhOTQZ3/J238vWPAq2iOUmd3GnKRkazdU37GzaDw2SDbe+XdslReR0A88mnyZp3Fe26", -1310873891);
         }

         int var7 = deadline(var1, var4);
         if (var5 > var7) {
            var5 = Math.max(var1 + 1, var7);
            var6 = var6
               + S.d(
                  "7agypsf3H6pMPQ+7jKZxUs9lobss7eQeGh4nSrDy3KxldzS/c+F56xib/q81FFWpMGP5Hsp+xGkwJwdpHiuCvPJ3zPsglR7cdirE/Q0eERTAf19Kwk+4Vo67CKiYjdJodTaT3A7dw+zN8Pz1mqLBYOAkWqk=",
                  -981884859
               );
         }

         this.startAt = var5;
         this.forLanding = var1;
         return S.d("zirEqdiU7FaMQA6Tzs5gKghEH6Cs3DDTRGuwCXKNfRo=", 1387440371)
            + var5
            + S.d("PflGHRPNFWtnzObz0Hpeq2I9SRc=", 1732157051)
            + (var5 + var4)
            + S.d("HZmNAjFp+/oCDpuPwx1z5lNT7BUjywomVIY0xzXAuQtXnr9fLyqykC1F", 1183120921)
            + (var1 + 10)
            + var6;
      } else {
         return S.d("GZ5XbeA6JvJq1EG2CwORMqKKiUWroGLNaVvV4eMJ+s1ODmUr", -2036698354)
            + (this.left > 0 ? S.d("p84EmDVuYADc0HcWHUI=", 1934931112) : S.d("V1mHy4Dm3i9g9bqMCcQ=", 2028991696));
      }
   }

   public String knockback(int var1) {
      if (this.left > 0 && this.applied) {
         this.left = 0;
         return S.d(
            "DzG7fcvwzBgZN5m0xqCS/7fZNPVAKdTkrWXR3uZn3Iu+X0ok3r3wC6cluPBRSI/DmADCq9v3LiT4vSD6cUIk7ihfQcCytOZ1ndfa+QsePSRQymr5A5/RJrR7oC67ChhpeFCfy0j0V3iWTC9xC4kLL0BUUDS3SIJ6wzy6xg==",
            -444385562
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
         ? S.d("4RiyghZktKujjRer8NxHC8B/Fp1w/P3gJgVqRb+L", -462145283)
            + var3
            + S.d("jEOt5gkEjjT1vWlRYPaBrtFIEhLTBSyoUA2aHk0cTo0afC+hhKj/PB00YSPEvQ==", -424231833)
         : S.d("Y30vUgWvU1+iJFxhua5O/+nV4rx4ahPNBtbmFTH2", 6613008)
            + var3
            + S.d("p2RzgIvNB3sFStgZN5La2fHqyGtJVfY5WGwr9ZGQr71EDgN/dGTJFPaeA7KbMBmBpZN+XQdwPcIM/8cQxpsINVrHikYRNqUazQiyg+Bt1moBZkhsUqg=", 757590025);
   }

   public String startOfTick(int var1, boolean var2) {
      if (this.startAt != -536870912 && var1 >= this.startAt) {
         this.startAt = -536870912;
         if (!var2) {
            this.forLanding = -536870912;
            return S.d(
               "5JSYekUMO7w9on98Z7Gi6mccOWx8n4zAjubjd7d7FPmekltJEU5KKmrdUF8+bJeOAVfMbHDpxoFU4b1KsHANo7gG7iOsj4w8cxoqLjBF/HTESIDdvi/JwMV5VuUn+DQqpQ3RpQA5w0YLMFqvmSst3H13FZSup4W8UWi0Tlz/n0EPfA05e3r0HSXXqB8yuJcg79JtNB6mKtF1mgCvBGd/H8c6ZGyuPUHTEVcu5E4RGRzNAA==",
               -436981856
            );
         } else {
            this.left = this.length;
            this.startedAt = var1;
            this.applied = false;
            String var3 = this.forLanding != -536870912 && var1 > deadline(this.forLanding, this.length)
               ? S.d("KE4HYy3xQulczG6LEULp9qAuplYKgoMFvY1P1N1Lie5URzO3LUBORC3lPvsVZSzS7eT/tg==", -272273765)
               : "";
            this.forLanding = -536870912;
            return S.d("J7+HrjP5KbM9jtZxl8Q=", -420308051)
               + this.length
               + S.d("eVMa75tSe1qjyQ==", -1232107879)
               + (this.length == 1 ? "" : S.d("TrI=", -983378207))
               + S.d("hNeA8qR8GnaQtvCCOQLCqLRBdmNgLB+AyAL0NQ==", -1822501372)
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
