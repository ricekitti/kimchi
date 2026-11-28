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
            var6 = S.d("ffRlBQd8BOH8JHwEGFnCyNX1QPhMh/HAWu+amf9PkXFJrRtVsIhqvwsC7UVTGLPX3WG9S1om7MHETIGh", -1523339533);
         }

         int var7 = deadline(var1, var4);
         if (var5 > var7) {
            var5 = Math.max(var1 + 1, var7);
            var6 = var6
               + S.d(
                  "DYKZFrjIxs3J4+EwH41xRIiB+HeyPfjOK4OG1/7S63gTKYeid5Ai9RWb3ODrktqJEKB5BfXVUp28UYKcieWewjEqEdBYXJUG2/ZzgJDHkJd4lASPjfU9BZaMRR9xR902ghYvQ+WUOT5nqYHsyFh6PGsK6mE=",
                  942569581
               );
         }

         this.startAt = var5;
         this.forLanding = var1;
         return S.d("h88eloy6LtHdb3XWHmrnzkwrGWQzrrQiEro0YFLou5g=", 627836811)
            + var5
            + S.d("Fm6sO3DaH9zuoWeuIZ1S+nj+bS0=", -2072547422)
            + (var5 + var4)
            + S.d("9nFRaCjEDoiIM9D+AchRM412pDhDbVeavtvMImft7QArgbotfcVR9TFv", 1590991339)
            + (var1 + 10)
            + var6;
      } else {
         return S.d("ztgz3Jk7cYw66zkwtb6k5t6iZ2GAFLb0SOjvuqO0oIFcYi+w", -53406456)
            + (this.left > 0 ? S.d("Sv8dh4vG7zSC9P9MFLw=", -160003286) : S.d("cuwjVh+yfLYbxZkCy/g=", 1030316053));
      }
   }

   public String knockback(int var1) {
      if (this.left > 0 && this.applied) {
         this.left = 0;
         return S.d(
            "vz7GcuvYHIAjNVfXXMV0cy/5NHFmB+x67ryMX5z6nepTqbhQ0O9VlK+9CiQVw538kxZbpdETuTBmqMEeP1QuRBPphjzGshXp8llZd+/p0h93t7kk6XssvooqC1XMLHcI4ywwXokdUHk/z1kPdHy0Dx5ujhx8uwx3ktMCJw==",
            -1556082844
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
         ? S.d("Ge0tU1L6nwI8/MoJln1B17q22Py8j6lU+pc5BUzi", -1655348143)
            + var3
            + S.d("BhokWOBI1FNt2t+kx/MAtGTIP4wJf07XuV4g/jBSvZ0d+Zh4KtKjnPCllcyq9g==", 1234072500)
         : S.d("s6+KX3aU3MZtSMPqXHNxJhmprBV/7sRbUfm2JFH9", -1681476469)
            + var3
            + S.d("+/8b8s3NMUzMZEzOQC4zJE6K5rxnvYvR8PkRPd1u3pgHnVNE87ryTN1cs5Dpt5c7n6YP6RIswY/Fz5PPcsPpgKfEXawyXLRcxS9e0St0/IKRXFSPNpU=", 1493236480);
   }

   public String startOfTick(int var1, boolean var2) {
      if (this.startAt != -536870912 && var1 >= this.startAt) {
         this.startAt = -536870912;
         if (!var2) {
            this.forLanding = -536870912;
            return S.d(
               "HRK/Qa6C8HmuaSlqLkrM5fB6bSVLOyE6D48aCUdRFy9tr3JcGxFb2XUl3mjTmgEM2SIb03b372TYTq3x9Z/d8FgLkRZ6vo9Jhmm96IplGQKi7sEcmaUq6xeVm9R2Nl2LfEEADBInqYYP5JLxgjdYI1O3VvQkz0f4BBidUDwnBVSzV9N3ffyxFf9S2bbeco3Lhq8VGl3Z20/b7/S30tdz5PT7GDAQtjgUzmC5Levm3PvNww==",
               581226330
            );
         } else {
            this.left = this.length;
            this.startedAt = var1;
            this.applied = false;
            String var3 = this.forLanding != -536870912 && var1 > deadline(this.forLanding, this.length)
               ? S.d("oZfzxFHinDQCuPGHZ/HogInsyDBWN1k7ybQ/7OlZOfz8fhCfDVugEQKHdeo+zv72/XLudQ==", 732115825)
               : "";
            this.forLanding = -536870912;
            return S.d("HWR+woxF7Lm7Ubs+nbM=", -606796595)
               + this.length
               + S.d("kmT6umFuZ1EXsA==", -299637582)
               + (this.length == 1 ? "" : S.d("wzM=", -1582104319))
               + S.d("EyaZ57NAAVuPxdG0QAqcfIT2u8VKTlP30ByJDg==", -1302517768)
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
