package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.util.Conditions;
import com.snowy.util.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommandFriend extends i {
   public String c() {
      return S.d("gLEhaU2zz7fS7rWc", 2080436124);
   }

   public List<String> b() {
      ArrayList var1 = new ArrayList();
      var1.add(S.d("xunIijttaEk17VLnA3E=", 666568275));
      return var1;
   }

   public int a() {
      return 0;
   }

   public boolean a(m var1) {
      return true;
   }

   public String c(m var1) {
      return S.d(
         "cgVPwGrRJWbTY4PXXCX5hDi/ikt3njx3VgDzbp6lNRvqP9mzz43Oap55ku6MitZZSuG3I1Q5z6jB9673UmBgjwhxXyNQqm+CTQP6XC9Cwe3ytKpasi5C1WmzCemWFlyRR+zg/UoMHYLYmF9JxCLr+B7QAN5Pre+oFIkI4Xn3IZ9aAw==",
         873871046
      );
   }

   public void a(m var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
      if (!S.d("QwLr+gVH0fc=", -1900628105).equals(var3) && var2.length != 0) {
         if (var2.length >= 2
            && (S.d("adkdxODa", 2127509814).equals(var3) || S.d("FHFTcI+PKoVrkug7", 2023893873).equals(var3) || S.d("/bOldw25", 1394134455).equals(var3))) {
            String var5 = var2[1];
            if (S.d("1ZmvN8DT", -117064888).equals(var3)) {
               Conditions.message(
                  S.d("PRfgX1KkYwLMaKiACto=", -1989747427),
                  Friends.add(var5)
                     ? S.d("qL4zIw==", -283300144) + var5 + S.d("uJYk8fFzFbiQQjVeWXCvhStlr/8dsGnr/MyvtlWq2IweQHPJ3ehczhyna2Q=", 1871261791)
                     : (
                        Friends.isFriend(var5)
                           ? S.d("gxVcqA==", -906108797) + var5 + S.d("+5XjniWeBlmX154uzH/08a6yEcG0G0NGI5Ebd/HabM7hAuJMFqqdVeI2rZlvOwwDY9kkdw==", 115178505)
                           : S.d("avfucGN1lcp3dgF9pp9RNfFMpRgw5fmsyXwjW3y8ahK6yyLJBw4UG7BrQdvqDA==", -1559334602) + var5
                     )
               );
            } else {
               Conditions.message(
                  S.d("OxCW1guw3YYieUTwTOc=", -2099992959),
                  Friends.remove(var5)
                     ? S.d("Jm4GKw==", -473928156) + var5 + S.d("QqHzHC+59LOTpdaO0yMmJIVZYGPJRRMjXvwgizHe3s7kXyHeL6XaNAImRtoO1p+qFkeuqRUquTcS9g==", 1781434041)
                     : S.d("VIfnug==", 1243069403) + var5 + S.d("qJySWWSG38NDZAlvnrDwZqD67gF4peQBSiP7Rb35QwjQQw1COJhUjvmKIoWIsw==", -1058618680)
               );
            }
         } else {
            Conditions.message(S.d("zs/Ykb+83Vysr8eof/k=", -856761053), S.d("rdwHMA==", -772195144) + this.c(var1));
         }
      } else {
         List var4 = Friends.all();
         Conditions.message(
            S.d("2kZUpJjTNdQdAVbJ3W4=", -665152491),
            var4.isEmpty()
               ? S.d("MxAhBaTyr12UfZi4CI4PAwaFTaHN/FnFujAm1kRLS8g49fQ0+q8eBg==", -1160039190) + this.c(var1)
               : S.d("iMmO8g==", -217297080) + var4.size() + S.d("9eRVCHae5Ma4xUr+", -634864731) + joinNames(var4)
         );
      }
   }

   public List<String> a(m var1, String[] var2, cj var3) {
      if (var2.length == 1) {
         return a(var2, new String[]{S.d("0shtEDrS", 1250871693), S.d("BUDZ6CHx22WRDuHR", -1580613771), S.d("Qng14INPZHU=", -2034440234)});
      }

      if (var2.length == 2 && S.d("4t4so0IwVfrXhx8I", 1224905526).equalsIgnoreCase(var2[0])) {
         return a(var2, Friends.all().toArray(new String[0]));
      }

      if (var2.length == 2 && S.d("yMkN672O", 1239378223).equalsIgnoreCase(var2[0])) {
         ArrayList var4 = new ArrayList();
         ave var5 = ave.A();
         if (var5.u() != null) {
            for (bdc var7 : var5.u().d()) {
               var4.add(var7.a().getName());
            }
         }

         return a(var2, var4.toArray(new String[0]));
      } else {
         return null;
      }
   }

   private static String joinNames(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("UuxynIvo9ZEtfjvc", 1246591288)).append(var3);
      }

      return var1.toString();
   }
}
