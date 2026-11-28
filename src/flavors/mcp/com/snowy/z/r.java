package com.snowy.z;

import com.snowy.auth.S;

public final class r {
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
            var6 = S.d("+FFCb0Za6lVNbrMJLT1oTSxYRAlagR9EHVFYWyzHvBPzkO35+z5PZjww0sep44nn9XIZR9mGpiB9BcDS", 2004513452);
         }

         int var7 = deadline(var1, var4);
         if (var5 > var7) {
            var5 = Math.max(var1 + 1, var7);
            var6 = var6
               + S.d(
                  "HuYn3K7IsE7YKRe+ywluro0XWaKYwDoAHEzMqA0pIFAoLIcbz8NJPvkuE51wkcOGD8Veylmekse0SBq2KNPI01T82z1okCY2XucTZsYaStLgMRw0+e2x4MmqSJBrpBc3HDcqfJ+rvDtiCvbCuhUY56hVkY4=",
                  -386760062
               );
         }

         this.startAt = var5;
         this.forLanding = var1;
         return S.d("IRhFS1+IY64CGzLuTg+X+vhCWVR0Lr2eHKkNms9fmR0=", -1549695321)
            + var5
            + S.d("5/sNlkux6TxnzOFKWfR4GjZVcAM=", -1183213503)
            + (var5 + var4)
            + S.d("RtkStaXvTw1eB2LyYvwBAHwJVz3JdRF47S9l6roJm7EfdhNNopTOkafH", 2036074249)
            + (var1 + 10)
            + var6;
      } else {
         return S.d("QywA9OZRQ05IGN8khzwg8m5Ze79xb0g8DM8HFxGFJvRPUmQJ", 1750389625)
            + (this.left > 0 ? S.d("nnagJS9GEsgSgTH02uU=", -1717903294) : S.d("XG/BJ8nZhCHJX+k0pfc=", -787894853));
      }
   }

   public String knockback(int var1) {
      if (this.left > 0 && this.applied) {
         this.left = 0;
         return S.d(
            "s6n6zhKmhid8/3fZqECk9ZEUEl3KB591UCtF9ddblhFPtAlt+Un5PviRMnG48/blg/zHZDVv1Mc/uHXLI8nDEBqeKnuZJWeYBwBmwHA47dW1IuJCiepqJJIrien60PE/yMYXw74R4s0RlMogbXduefD7C+L7QuLwdMwU6w==",
            -55751847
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
         ? S.d("tj7rfvrqlXfn1sOI66ysE53Ddhp6D3Um3F/egmCy", -914500052)
            + var3
            + S.d("3rIavL7LM4bN5nbhdFhUv2fumdE5TBNnYrkzXQXqBqcdZvhsVkZzU/d7PxX4AA==", -1468680054)
         : S.d("DTHsBFPAZV4alU06kAQyEsizuTBgNDP1jpwHiABn", 551417357)
            + var3
            + S.d("jpJ6P/YTfN3YSPyZXwAEiPiCYN3D/zhWU9NhObAcw18UAKm7glX1nhDY4UEx9lGve046xWDGzXmf6OOgh3A5xnvTm93qyntbYBIWRvsWaYKHMACgu1A=", -279177780);
   }

   public String startOfTick(int var1, boolean var2) {
      if (this.startAt != -536870912 && var1 >= this.startAt) {
         this.startAt = -536870912;
         if (!var2) {
            this.forLanding = -536870912;
            return S.d(
               "NrNInYCOQXPN0ksM/nxMmnbOxwGVjiPTIRwunqTNaOt3l5oM4S5ILS7b4jJ9SKX1GdHjfrd7CTGN4pCTMK+8yX1N2DFDEDkyGe4JlhWinDQ2D108ZZKx87yyBCLBZRJjHnE3wYsyDdhVW+V0sJdWQ5pM9c7XXT12mWKx7Ruc6QqwmyYl7AvH4489r/RRRLfXYmTXQw85E3cXJACIAYMKVtqbR4tbzKtJc1ST0X12v+j8qw==",
               -682145502
            );
         } else {
            this.left = this.length;
            this.startedAt = var1;
            this.applied = false;
            String var3 = this.forLanding != -536870912 && var1 > deadline(this.forLanding, this.length)
               ? S.d("PgG58VkZE5Ak21Pw2Ex7VV75Fk/h6sYISKzDeZpIVdUWToV6foA9ABc1wJYPI9Eb/Pa9Kw==", 1715646013)
               : "";
            this.forLanding = -536870912;
            return S.d("9EnP+F9C1yRNS2f570c=", 493619055)
               + this.length
               + S.d("DG47leeYsslfBg==", -779195899)
               + (this.length == 1 ? "" : S.d("R2Q=", 1351582366))
               + S.d("ugYWl23d7uXVcbAviboz8FzM/KgbCXlansAdbg==", -1598391975)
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
