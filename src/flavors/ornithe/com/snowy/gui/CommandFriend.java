package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import com.snowy.util.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04091279;
import net.minecraft.unmapped.C_23078083;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_97147141;

public final class CommandFriend extends C_04091279 {
   public String m_72533879() {
      return S.d("iYhcfx3Pl++waFPL", -1984664975);
   }

   public List<String> m_19041456() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("wkmD7WohmTHgqvFtpUo=", 942260405));
      return var1;
   }

   public int m_09735553() {
      return 0;
   }

   public boolean m_52842527(C_23078083 var1) {
      return true;
   }

   public String m_81771772(C_23078083 var1) {
      return S.d(
         "W2PtAPDW67tWsOBl6gTkAmpO0kHbUzkgvh27UvmrfGrOloYT5UcTnbF1j83lP/AyA9AeNBipvjUHnKs1SFcTDGh4aYGeykpkLJADGpWylFNxuID3BHn6Flj/dAabc/C7BR/bq3Vzc9oljfN1vxH1zucFCLU9VroTl/ayl5NqxfJnFQ==",
         1025356143
      );
   }

   public void m_57379810(C_23078083 var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
      if (!S.d("CA2Y8vnnqyU=", 924666903).equals(var3) && var2.length != 0) {
         if (var2.length >= 2
            && (S.d("s+S4X3O2", -1388787608).equals(var3) || S.d("1DFokrnB4g6dpNdw", 1429764480).equals(var3) || S.d("y+nh3id5", -194010601).equals(var3))) {
            String var5 = var2[1];
            if (S.d("AOQ5DRXq", 2069820807).equals(var3)) {
               Conditions.message(
                  S.d("FHztBz8ANhXah0+DP/E=", 1464201786),
                  Friends.add(var5)
                     ? S.d("yo46lg==", -1399478653) + var5 + S.d("A4jJ+g2hZ3pSfE3/C2MYyeE9azf2rXqLofnofj3jurbg8tPs/TefRTb05sc=", -1796940906)
                     : (
                        Friends.isFriend(var5)
                           ? S.d("A5hDTg==", 483911792) + var5 + S.d("BZmx/6df1EArTIL8HbB9ypln1u+4j0d5WH+gP4P593en+lz7vBc4k5Vvu34je7UfvW49/w==", -1137641416)
                           : S.d("Ue3IIosJeit/3VI3WMQ7lO9fBNxk+9Z4rmyH7JvuANPltmLr2WGCZw9xKOpJ0g==", -844054757) + var5
                     )
               );
            } else {
               Conditions.message(
                  S.d("OlvleaRLBX4DeV8V10E=", -269526873),
                  Friends.remove(var5)
                     ? S.d("n8MUHA==", -580868398) + var5 + S.d("frpTJB/2nMwUWbit0/t8Am1CSkKh/Aux0WfjBKTCNrU7I2ro8yscff1pYynZehCiP7my6CoCPYqcig==", 445656969)
                     : S.d("UpHacg==", -610986609) + var5 + S.d("BmvOhw+vIwDlpFru+kt4nd3q4RK6Ik8gKBxIusf/4/zUQTNIicIYigvRI/unqw==", -413826307)
               );
            }
         } else {
            Conditions.message(S.d("aJvV2W4wKiTODyfxqXU=", 926727702), S.d("3whJ4w==", -1379517781) + this.m_81771772(var1));
         }
      } else {
         List var4 = Friends.all();
         Conditions.message(
            S.d("2Yh3Dzdv8C/3AtHKJ6E=", 1683576612),
            var4.isEmpty()
               ? S.d("Ore70fHj83rA8BRyx7QFGeAFqiio+4F/5zTTEITOFDIA0oN1lavcrA==", 650480477) + this.m_81771772(var1)
               : S.d("jl889w==", 365438379) + var4.size() + S.d("0foacCi3zfFLQEBp", -278590441) + joinNames(var4)
         );
      }
   }

   public List<String> m_74370043(C_23078083 var1, String[] var2, C_32594356 var3) {
      if (var2.length == 1) {
         return m_19774958(var2, new String[]{S.d("emi2+sWh", -795596258), S.d("c564ScGs25upuLLx", 1741367019), S.d("kBJrQHPkq9E=", 1362817123)});
      }

      if (var2.length == 2 && S.d("ozd/dls3jfoualOK", 2035276914).equalsIgnoreCase(var2[0])) {
         return m_19774958(var2, Friends.all().toArray(new String[0]));
      }

      if (var2.length == 2 && S.d("BkwEJgXy", 797841959).equalsIgnoreCase(var2[0])) {
         ArrayList var4 = new ArrayList();
         Minecraft var5 = Minecraft.m_20213497();
         if (var5.m_55181026() != null) {
            for (C_97147141 var7 : var5.m_55181026().m_14477822()) {
               var4.add(var7.m_15269411().getName());
            }
         }

         return m_19774958(var2, var4.toArray(new String[0]));
      } else {
         return null;
      }
   }

   private static String joinNames(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("eKD21sNNuJkeBami", -1510398567)).append(var3);
      }

      return var1.toString();
   }
}
