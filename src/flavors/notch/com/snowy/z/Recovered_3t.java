package com.snowy.z;

import com.snowy.auth.S;

public final class Recovered_3t extends i {
   private final Recovered_3y overlayManager;
   private final boolean byNick;

   public Recovered_3t(Recovered_3y var1, boolean var2) {
      this.overlayManager = var1;
      this.byNick = var2;
   }

   public String c() {
      return this.byNick ? S.d("T6arwIe97PyRBjDl", -183304955) : S.d("wydSMRepAvS311Sqhl60Fg==", 727203852);
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public String c(m var1) {
      return this.byNick ? S.d("G8T0/CvHnxXFFyFRKpFBsWPClB3dIffpUyG9sw==", 1775754831) : S.d("LC6eM0hD3ddJzPuoTVqR+oLJ8nbT+IgH4wIDfWmNlvir4v2m", 327531446);
   }

   public void a(m var1, String[] var2) {
      if (var2.length < 1) {
         Recovered_2s.print(
            S.d("Awr6qGxwMvjJ+QMGAs12IhkiPyGU0RxNm6vepMY1QY1h+tOWNdz9r+TPozBx5Xvwt5uk9Szbrp0JYy6tSbh5s/vq6SY=", 751079929)
               + this.c(var1)
               + S.d("f44GqsE/aMlPZg==", 1762321712)
               + (
                  this.byNick
                     ? S.d("1xO6DIETN+9gFZzzXTEp8htdAq0iivkIYXGJxkS7t4YuKMf6hVQ=", -587653571)
                     : S.d("c8hxYcA5zlkfhFTe3P8hlWsiIR2Yd3isvuSZzdcDlQd7RGBhHczFlaxj/0uE0E0AH3BRgiz95O/dEQ==", -2011063226)
               )
               + S.d("v50DaULfGP7Lw9Ju98/8GveureSjDg==", 1461279188)
         );
      } else {
         Recovered_45.history(this.overlayManager.getConfig().getBedlifyKey(), this.byNick, var2[0]);
      }
   }
}
