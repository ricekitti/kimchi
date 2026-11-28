package com.snowy.z;

import com.google.gson.JsonObject;
import com.snowy.auth.S;

public final class Recovered_3u {
   private Recovered_3u() {
   }

   public static String[] convertPlayer(String var0) {
      boolean var1 = var0.length() == 32 && var0.charAt(12) == '4' || var0.length() == 36 && var0.charAt(14) == '4';
      String var2 = var1
         ? S.d(
               "fd0GfCDHblomrEAl62ExFIAaAPtnEo9lwsK6RGMoOrJTGiyY90vh+DmMf6pyN5z8GoX1xzPoSoS23sAb94EoSSwe1A9tmqx4iKr3WfRYJiojddmt3jNxBFZ4N/SRf6I5QtyP0ifoytCuVROHxOiAzmKEB3NVGA==",
               893788815
            )
            + var0
         : S.d("KVV82TIlvADOxG2R9H0dxJnEiryzkzEzOPWOu7Et1ULcSqLfeHNruvjrZ8hgpVK4eWNeQ6sybUsYlWQ+j0jjzkNjph9gNuUCjZw+vzq5s1wCxQgopSiGvZ9miTvhApjU", 1201090018)
            + var0;

      try {
         Recovered_5.HttpResult var3 = Recovered_5.get(var2, 3000);
         if (var3.code == 200) {
            JsonObject var4 = var3.json;
            String var5 = Recovered_2k.jsonGet(var4, S.d("EfIScA==", 256402016), "");
            String var6 = Recovered_2k.jsonGet(var4, S.d("xbCQqfGgWYo=", 2008916531), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2s.log(
               S.d("9L2N7RnceSZVwyF2vqAAbaYJzWZLMA==", 684490918) + var3.code + S.d("r4i6yE2Z72fBqdZNIrVnmN9Hyet3m4O6cI6o9U/gRtbs4A==", -1139247474) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2s.print(
            S.d(
               "iNxFiSlyOowGq2OmV5kyICu4CMhXSY6x332R7lsadMEwCVxSiN3C65o1qYF1FnoCTbWuCGUe5sTrRfskZm89+cOyG+6otJ4DBdrT8KIZwA4FnJvCyESWIj7SXaD9T5Cg5nTQXajloDiSVT5oLqeFnBT0ZirDCj/0iak=",
               -716334605
            )
         );
         Recovered_2s.log(
            S.d("66x265pqCIamvjTZFolL2wClui+/sm+kQF/N1wEC3BFRk+aW4EWbHag07mP2zAc+eDaVnCQdHs8vDYEQ", -441310661) + var0 + S.d("2Ejx+g==", -690347848) + var7
         );
         return new String[]{"", ""};
      }
   }

   public static String[] convertPlayerPlayerdb(String var0) {
      String var1 = S.d("Hx+VTVrshHHapzIk28iRq5wsTOdINW+eziwYdvMRrQeO4AHGL8OM4fvfGyLBJt9cMXuVWjLZuORcZg/nouUgewuFKIMLruKmjO7Uf3N/PK1ZHw==", -106859644) + var0;

      try {
         Recovered_5.HttpResult var2 = Recovered_5.get(var1, 3000);
         if (var2.code == 200) {
            JsonObject var3 = Recovered_2k.jsonObject(var2.json, S.d("33Oy3w2WNEw=", 888325263));
            JsonObject var4 = Recovered_2k.jsonObject(var3, S.d("GS4S/b73ScOs3fzQ", -677466088));
            String var5 = Recovered_2k.jsonGet(var4, S.d("6nV1G+kKsQ6+MadN", -1629710385), "");
            String var6 = Recovered_2k.jsonGet(var4, S.d("V3jlJYcjaAOG8TtkbkQPHQ==", -1793234520), "");
            return new String[]{var5, var6};
         } else {
            Recovered_2s.log(
               S.d("c9ajaYA0WsZfQhOZh3FCOhv5k7o7Kw==", -368708487) + var2.code + S.d("gquPGa8Y59nHgxON/qK2eATe7RIbh7XxOop/AURyhE1MIw==", 801043666) + var0
            );
            return new String[]{"", ""};
         }
      } catch (Exception var7) {
         Recovered_2s.print(
            S.d(
               "FmnrBWVO+4hDSomGiBhjQDsuB1ZCl6jMyq+EPd1jqQeud5ZYC/hicVdaS1RCySzJlOYGJ1KOP5YFzuD6EEh1Xablvjew+UGECtAbPKK59i/xTkFXcob4bjmf/c51rJ4WZhZ+/eUEcWVm1YB0/qSUCUQjnA3Y3/VGsiU=",
               -940201495
            )
         );
         Recovered_2s.log(
            S.d("Sth8ma8yHRwFmizVNgDZKAKFtr6s4PVZO1sC5HZJX4s4Nye8iTT0U9jGiKCkx+UZ1Z9wnxU9QeicEehf", -1974045784) + var0 + S.d("RHRWiw==", 1244258051) + var7
         );
         return new String[]{"", ""};
      }
   }
}
