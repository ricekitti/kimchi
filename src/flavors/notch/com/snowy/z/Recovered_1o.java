package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.util.Conditions;

public final class Recovered_1o extends i {
   private final Recovered_3y overlay;

   public Recovered_1o(Recovered_3y var1) {
      this.overlay = var1;
   }

   public String c() {
      return S.d("y3emogtEygxeWVhg8t79rQ==", 1296645046);
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public String c(m var1) {
      return S.d("4pZrNJFjxYKym/ZK/K1Fgr3vrifJ6J6rguhZ9Gn614hzDfAS", 1410700620);
   }

   public void a(m var1, String[] var2) {
      if (var2.length == 0) {
         Conditions.message(S.d("ue7FVitC7imJrYwOtF0=", -283586935), S.d("Kx37aA==", 2010163719) + this.c(var1));
      } else {
         String var3 = var2[0];
         if (this.overlay.addToSafelist(var3)) {
            Conditions.message(
               S.d("I/w1o2gzoplZ2x7VeNs=", -1018424685), S.d("QBlkBA==", 1862149418) + var3 + S.d("pQLjDGNANTEOc+LwlpGqysAPVO60WOqN0HoO1VHmYZA=", -413541054)
            );
         } else {
            Conditions.message(
               S.d("ex/FaGeDMeYkSu++Zuc=", 1559742609),
               S.d("gWqksx99xhfYtp4sd2ca4jxP3cbRRvjYLKAdILvf5mMVLXRMCCY=", -998725250)
                  + var3
                  + S.d("CJZzro2Z/0keRjtNjLA+xLacsxhJAS3KG7AiaQlSbQGn51riuCcRglsuw1rBA1ruM9j0880leJYdSfFsG19k2viU8mQ=", 1057332305)
            );
         }
      }
   }
}
