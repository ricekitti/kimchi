package com.snowy.z;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class Recovered_11 {
   public static final int WINDOW_TICKS = 10;
   public static final int FOLLOW_UPS = 2;
   private static final int NONE = -536870912;
   private final Map<Integer, Recovered_11.Target> targets = new HashMap<>();

   public Recovered_11.Decision decide(
      int var1, int var2, double var3, double var5, boolean var7, boolean var8, boolean var9, int var10, int var11, boolean var12, int var13
   ) {
      Recovered_11.Decision var14 = new Recovered_11.Decision();
      Recovered_11.Target var15 = this.targets.get(var1);
      if (var15 != null && var15.landedTick != -536870912) {
         var15.seenTick = var2;
         var14.ticksLeft = 10 - (var2 - var15.landedTick);
         if (var14.ticksLeft <= 0) {
            var14.reason = S.d("wKNk52PPOrIc+YW6TaB+bYvyfw1zH95VIlksBMiln0GS+Dycm8SH1jQP+QGI6w==", -658569427);
            return var14;
         } else if (var9) {
            var14.reason = S.d("0AfqAUT1HS7OgtOxWyYpFsqQRuD9bADZtue7skWxnAO0WRqkWvPrAv1/EWsVNCvoZbTYq01jyZofNusdslxCg6XkjrPLIE78chpBi+RObV+FzA==", -644462592);
            return var14;
         } else if (var12 && var2 - var15.landedTick <= 2) {
            var14.reason = S.d(
               "1t3BLgucDOli9wtfs6ycTOb75Gsss4tKLdBovg0AZFBYHIK0P5ksuAgjOSFCn7iEIfnlX5zObCFPCiCO6TQhQ1qvIkMmeRN6JqOLZSoMPC/CTrGJCFqyGWLKmIB+U+3Qz+2kGwB3",
               637829136
            );
            return var14;
         } else {
            boolean var16 = var15.flinchTick > var15.landedTick;
            if (!var16 && var2 - var15.landedTick >= var13) {
               var14.reason = var13 > 0
                  ? S.d(
                     "XUzk0RdSqW9iUPOZQKSB8JShjYCNKpm+RYH85v47cQ/y+T0MVIucUf0s4Dl1dUrKDYzbs+ZR/0KnIDDA2iMGprLkFMNrZh/LuUE3ScFHXVgPKC0MsDcVscx4vhL9f3a8KYoppNSi48dP0iJ6icwwdYbLZ40=",
                     768453548
                  )
                  : S.d(
                     "3X2cV+LkFl2n/CYtXjF0K/YySef1wUKGEXP5M9CECQtkAYpji8Wa55kdtU81FHSgtKH8imj4LQvMmFCE5wxLRWl/iaDT6XYUKsq2yp+6cOwoFbpREzFrOjaqhBgVRINmBF+Kdv/6",
                     -219120277
                  );
               return var14;
            } else if (var2 - var15.landedTick >= Math.min(var10, 10)) {
               var14.reason = S.d("B7C9ncAoIlk+ZpK9+XftMaCRxBYlxuof5O1T6A==", 1626461610);
               return var14;
            } else if (var8 && var7 && !var15.landedCrit) {
               var14.reason = S.d(
                  "squ/lMtj3BPeMZPwj3wdplfDmRDThG6vK+dJOOWisP25mOz/hbB6lj6x3qq2G595AhrZbMWUu4RvUj7Zpd4vYrU9QPUD5oPDEyPBSbQIf1Jz3GkJJObFrg3yrkPSK5/IdBM3ZIZI8s31iUKh",
                  -1692836476
               );
               return var14;
            } else if (var14.ticksLeft > var11) {
               var14.reason = S.d("VLuctrgGm7aawZMpmfgU6G8/9seAeaKpQjkNDN8gGfrOPHVzcstpmc4yWEE=", 1573657254)
                  + var14.ticksLeft
                  + S.d("yGSmxxhw/qMtG6xx5Pa+tMov7LRx9+vZgbDylz+1rK2TaGUI5OZ8PgJjbDKh+TCNviFkKGUBukTZXE4VpvscKA==", -182928642);
               return var14;
            } else {
               var14.hold = true;
               var14.reason = !var16
                  ? S.d(
                     "tb/L5z09trvT/bAEPVIOksb0JqZH9tnUyVNk8Z5uX6USt4P7M9wePjVioyYjEQQCCCbO7stgcrpt5siLwcolkKmU56idiMcThPkKxLbd07vAzQkZ6AlEtw9kg8LhNUmm9ayurg==",
                     -170309310
                  )
                  : S.d("SlNWJODkU0D4ncxdBJpT9ItWeTrVJFbCXVFCqNQI", 1666911317)
                     + var14.ticksLeft
                     + S.d("BqCvW8cFGpmrEQ==", -1139507931)
                     + (var14.ticksLeft == 1 ? "" : S.d("I1c=", -1628507792))
                     + S.d("62cQ1cZWB3xnClGbp9F9P24tWiuGmGzoofTwUKlOleZI8KzgidpGbxQT3zDb8Q==", 2036461292);
               return var14;
            }
         }
      } else {
         var14.reason = S.d("XtiaXYs8tMdfb+tOTsALndsD", 1658665530);
         return var14;
      }
   }

   public boolean attacked(int var1, int var2, boolean var3) {
      Recovered_11.Target var4 = this.targets.get(var1);
      if (var4 == null) {
         var4 = new Recovered_11.Target();
         this.targets.put(var1, var4);
      }

      var4.seenTick = var2;
      if (var4.landedTick != -536870912 && var2 - var4.landedTick < 10) {
         if (var3) {
            var4.landedCrit = true;
         }

         return false;
      } else {
         var4.landedTick = var2;
         var4.landedCrit = var3;
         return true;
      }
   }

   public int sinceCounted(int var1, int var2) {
      Recovered_11.Target var3 = this.targets.get(var1);
      return var3 != null && var3.landedTick != -536870912 ? var2 - var3.landedTick : -1;
   }

   public boolean confirmed(int var1) {
      Recovered_11.Target var2 = this.targets.get(var1);
      return var2 != null && var2.landedTick != -536870912 && var2.flinchTick > var2.landedTick;
   }

   public void flinched(int var1, int var2) {
      Recovered_11.Target var3 = this.targets.get(var1);
      if (var3 != null) {
         var3.flinchTick = var2;
      }
   }

   public void prune(int var1) {
      Iterator var2 = this.targets.values().iterator();

      while (var2.hasNext()) {
         if (var1 - ((Recovered_11.Target)var2.next()).seenTick > 200) {
            var2.remove();
         }
      }
   }

   public void reset() {
      this.targets.clear();
   }

   public static final class Decision {
      public boolean hold;
      public int ticksLeft;
      public String reason = "";
   }

   private static final class Target {
      int landedTick = -536870912;
      boolean landedCrit;
      int flinchTick = -536870912;
      int seenTick;

      private Target() {
      }
   }
}
