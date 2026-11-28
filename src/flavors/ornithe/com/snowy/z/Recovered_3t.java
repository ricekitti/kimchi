package com.snowy.z;

import com.snowy.auth.S;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;

public final class Recovered_3t extends C_04091279 {
   private final Recovered_41 overlayManager;
   private final boolean byNick;

   public Recovered_3t(Recovered_41 var1, boolean var2) {
      this.overlayManager = var1;
      this.byNick = var2;
   }

   public String m_72533879() {
      return this.byNick ? S.d("bB7hedN9RqPPOQP9", -2031519146) : S.d("P0Vibkl3nzDR/bT6gR8Ndg==", -1954377355);
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return this.byNick ? S.d("bt7Gbe6hf/tBC6Z6AgBkV9eDwUTS1WUMZ8/hxw==", 484532726) : S.d("70X5rq6WFul0PweJecay7rTvShW+tEpWCBJu/PtPnb4KFlW7", -658225948);
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      if (var2.length < 1) {
         Recovered_2s.print(
            S.d("TTwGbN5ZTutf8VW7L7CcELYAOPlAC16d8NPuObIRkPV6kV/ufMmdaenPd1WrYMBlKE8Epk7jUnRZCb2444W/CDRCFSE=", 1658936491)
               + this.m_81771772(var1)
               + S.d("Bhdjr6lZTcrsIQ==", 1773278617)
               + (
                  this.byNick
                     ? S.d("Gj07WxApO3FvuNOUqHLqzNTdFQ3kCZJ6NeDIg+Hc8obr/yu3LPY=", 1247496397)
                     : S.d("Tpu7TTwzYau4M4hTGvwJSbSan/9Y/+39HmSSig0ap/CD4/QMDT3g1F+jduaYf01/2iX3e/R+ChtmNA==", -1286324392)
               )
               + S.d("iNaH/2a6Q4VwMX9GXQ59qGBpClOr0g==", -1297495020)
         );
      } else {
         Recovered_45.history(this.overlayManager.getConfig().getBedlifyKey(), this.byNick, var2[0]);
      }
   }
}
