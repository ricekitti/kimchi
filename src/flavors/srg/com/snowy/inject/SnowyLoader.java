package com.snowy.inject;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class SnowyLoader {
   public static void main(String[] var0) {
      String var1 = System.getProperty(S.d("tmI/IGdEPYW+dkQbnzWmoEi34bOH8xGOGvM=", -1892392888));
      if (var1 != null) {
         try {
            LoaderWindow.shot(new File(var1));
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      } else if (var0.length == 0 && !GraphicsEnvironment.isHeadless()) {
         LoaderWindow.open();
      } else {
         try {
            run(var0, new Consumer<String>() {
               public void accept(String var1) {
                  System.out.println(var1);
               }
            });
         } catch (Exception var4) {
            System.err.println(S.d("ca9TzN34qlfW1Muj", 521653260) + var4.getClass().getSimpleName() + S.d("5KbZrQ==", -741248399) + var4.getMessage());
            System.exit(1);
         }
      }
   }

   static void run(String[] var0, Consumer<String> var1) throws Exception {
      Map var2 = parse(var0);
      if (var2.containsKey(S.d("4B3HIgapbI0hc043", 1259206055))) {
         var1.accept(
            S.d(
               "XkZAqxLcqqYsMKqvw6KXcJWflOMEE5Ac8jg9soJawijxFiAOGbTlGZ/k5NVTn3Z8vqPLEOfnj9ca8aF+RKlt8XT/g2AVnbghVusBMnQwNGDhZF/jNNhYEBvgLOGi6oBUgubdUQTQJ1yv/QLXqUeEuvKuBIHcbbYOBoee/d0zd28aQkrMSKgn/lEh84stDvYmkbJTfc0Ex2u5WtqaSXxk7NrgJAzGP5mobfdyEUp37sXHHUiw9jxDq7HtjdUdsGQ5JXYfcBeGFcRUKKtjnwi7yLgV1vZYwoChVz3rAeqAGJI/f4jowJ/fvxOAYYwPIOk8e3g52w7TuamPchGVLRXCk5n506h7lK4+Ujbee6qkutvKgoT+/RYUm3EdmvS084oXS8QdtC5VD7edMI/sb56Wrs1AAtg6bqrxxGQAkAen+IpyyIILifhNxpYX4xZ/eTCTF9LdI+OJ3McZZYTdlPar8bfgZ2RCKOU+3mcGMfrXMJPmJENCo1VjnvhFlUJo6I8cb135TETVAXriPwn3P3tVnH4cHjEYQvxnUq8AQdxx46HFwk149pY3K/dZyBCFBNK3gof+u/TozjpfogrdnEqpwVsba2hId6tDSSKqJKqS46xjCJNa+eKTdhmQp+iX0fweDOkN/t8H3AFnySdPzgwozoSkRmZvTxvrqbX/+wvzJw4nkaZ9QBd+3Tcv/DrgjZKzoseMgqyMAX89s2gwQlstMqF5FZ6VfFO/Op9Pm68Nl9/rrWAXzmNqjU2SfVH0g6TpBmjkfm35eAxGippMa4Tvw+XPc5lXWHlMJIZp776+muIYTm3JdHXfQIyOVi2u7vOQZDADUvN8jspDqMPhu//d2xe4ubJPdke5/HyWSH+8Sw4Y0ITsDAuvL2Nu1uC8YJLZdnGjvz0aVzNNX40LIMt0UYK/km37lmpbq86i5RfYHxpCKXwxJNb6YJJDbpk9wA==",
               -21757819
            )
         );
      } else if (var2.containsKey(S.d("aAJ5HopLWds8CSQz", 1521398956))) {
         String var10 = Attach.ownPid();

         for (Attach.Vm var13 : Attach.list()) {
            if (!var13.id.equals(var10)) {
               var1.accept(var13.id + S.d("/+dS9A==", 637514307) + var13.display);
            }
         }
      } else {
         boolean var3 = var2.containsKey(S.d("iFBsRsDeHRHzgFZDTkW/LA==", 288255367));
         String var4 = (String)var2.get(S.d("6ibNXrNorC25zA==", 2014351447));
         if (var4 == null) {
            List var5 = MinecraftFinder.find(var1);
            if (var5.isEmpty()) {
               throw new IllegalStateException(
                  S.d(
                     "GgihkRF5ZfPWGe+5PjSrOxzQsg3Rqx0xtfGoQazTiWq3SC+lCdaBJO3qxljXJ+y0x6HmHt8bpnVIqPcsoTxjUtLecQyiw8lSfb+YhaiR9/nWZe5YwtdjRbxmuntOQSx0OsdBfeMxSbg6uN0+tXaA6UpzAMMk0ydpvRFEok+iBjW1BrWfShcYVNBT8RzxZFg2AHJBtyg1974MEQoAvXTyiEoKfqh2Nxs3Zz3ixlRb5uw4+2a4QV839VHO/s+JE0nRtDJpExW45N+CAT8H3i5cboVUhh9ZeQG1Kp9byYmFjMeIRqilo6VssGK6NLZlRZQ1q6rDnXlR",
                     -503871928
                  )
               );
            }

            if (var5.size() > 1) {
               StringBuilder var6 = new StringBuilder(
                  S.d(
                     "VVuBbwGHBWnOxem30M/wE66jRPOopv/FaTSX8/KuBfFR4lhBm8yMcbeXBkXSy2kKHLNEE64vVRfph/Mb962rRGxDxMfSggBGiskekBQOjaUur9ryRSCfc0XhZIB0ig==",
                     -1274869705
                  )
               );

               for (String var8 : var5) {
                  var6.append(S.d("lLgCAIhJVUsTVZH9f/9LGeok", 74246608)).append(var8);
               }

               throw new IllegalStateException(var6.toString());
            }

            var4 = (String)var5.get(0);
            var1.accept(S.d("ZQhvMZp/lfRFGeYbga/tnTS4JmIifwc8GYXQTrRQMSsVytW+9zthYBYv", -198163378) + var4);
         } else if (!var4.matches(S.d("z9QjjWoc6s7PKshxfbmphV1vHiN6Xg==", 1835900356))) {
            throw new IllegalArgumentException(S.d("y4yvr8kFmKsSa12T7k2JDOxYkC7kexlyFWEV6w5Jc+xsy6BgHfsckY01MIi9K5xsPStKyms1A2QhSKos", 1644960196));
         }

         File var12 = Licensing.defaultGameDir();
         Licensing.enforce(var12);
         if (!Licensing.ok()) {
            throw new IllegalStateException(
               S.d("LMKCLY0CSHLioLcYVxtaSHy+MxvDfYx/CLH9IkLt", -282794245)
                  + Licensing.status()
                  + S.d(
                     "3sOVHlbTJAsfPfgDarDw74QZMDMqys81fmbn6B3Z7/5MmfqtarV7PrCfaDZaTz1OcgX8qz9LBnOZbARZpCwKU235YL8hB3TH4HYVx6u8ILjq1xIXd+EeiuJioPLH3SKg4jcBlJd86hmsrHZbxtTMWMILp+U=",
                     1321280087
                  )
                  + new File(var12, S.d("3iXpX8NEbuRl8FmcTupjdTFM1+A+DWWnaEka4oqRBNI7FA==", -365870024))
            );
         }

         var1.accept(S.d("ZuiacEIGocgtnraHyRNxxnqd", -93974494) + Licensing.status());
         File var14 = resolveSelfJar();
         var1.accept(S.d("xC/bsJ6yBsx9AwNo4gsSvbtjaS4u2A==", -181875344) + var14);
         String var15 = var2.containsKey(S.d("45TyXgLOk55yVDAUxGo=", -1372671410)) ? (String)var2.get(S.d("GtpK+M7PXl1HGU5AAVk=", -1699162636)) : newNonce();
         if (!var15.matches(S.d("M6rp2/5sNJI4oFex11BHKy8qoeJKLxHM", -1314796295))) {
            throw new IllegalArgumentException(
               S.d("IKm2MoNMSWZVpkxsQfgd/Y7blb3L1/DrgvCZj6Vx+lYHgJmnM5OPcmRgLQ7vtpBFR0YnDnrh4XXAyOmGnZyzDgDBQaXi+wkrJn/6TTSt", 1500584489)
            );
         }

         if (!var3 && isAttachable(var4)) {
            var1.accept(S.d("ok3I5uUddsJcaA0RL5XyytOPyhhKM9prLTA+RpQKIjMoKw==", -1326238117) + var4 + S.d("nGCUNlOQ", -687673962));

            try {
               Attach.loadAgent(var4, var14, var15);
               var1.accept(
                  S.d(
                     "bUBIZb1jvA/UwAYFPyEBZxTaaZsSxbaH7vsXKpwhchKvIiUW2wP+o3e4yoidSsd2nOjOynjwTouF/OZD1MTvp/P7bf7ToeHquNEV8MtzBL6qotKBI/EB7sNw6cn+zh43UpnQa0uk+Ct8YRSWlhEIUmsn8CB9B/XP2g3Ay3aUrIiogH2dwZcE4w0kxnCXQ/sJW69kZRjdfGA=",
                     438533486
                  )
               );
            } catch (RuntimeException var9) {
               if (!attachUnsupported(var9)) {
                  throw var9;
               }

               var1.accept(
                  S.d(
                     "f7nEEJOYiIN8J6cFdXXNBkm+gNl472bf7VpD6IndDW7gUSpf14PyetSLKImw2TriHH84tEb1nROln9VmcSEbhvQMkgn6nnWQ3MX7B43Sfb126kSm+9ZAYRHjQMCj/RoW1GfMQh5ny45Y+eO0om3tqf393ecyIEOxx7KY5BW8Jr29Od9PH9DDV0OJ",
                     182939764
                  )
               );
               NativeBridge.attach(var4, var14, var15, false, var1);
            }
         } else {
            var1.accept(
               S.d("RrsmFYoYq/Bpv7PFG8uVuGXW0cihPPuYNVijbFhQ05LOIQ==", -1125538857)
                  + var4
                  + S.d("WimAni5hmU617+P3rDo3X1foHmb+DE/Fz5+n12xczjvcM+4lS8BPBIIT5LpUu/BX7dwbZ2jz9DiPyA==", -1866541628)
            );
            NativeBridge.attach(var4, var14, var15, false, var1);
         }
      }
   }

   private static boolean isAttachable(String var0) {
      try {
         for (Attach.Vm var2 : Attach.list()) {
            if (var2.id.equals(var0)) {
               return true;
            }
         }
      } catch (Throwable var3) {
      }

      return false;
   }

   private static boolean attachUnsupported(Throwable var0) {
      for (Throwable var1 = var0; var1 != null; var1 = var1.getCause()) {
         if (var1.getClass().getName().contains(S.d("K+9Eu/nslfZd+tDlUgbSDlBP+pLtSdfhFd41tE3ks1LLUoyzJyK9NjI/3ckFRHune2UcfvDX", 1602407924))) {
            return true;
         }

         String var2 = var1.getMessage();
         if (var2 != null
            && (
               var2.contains(S.d("ou/VzzGqDCLF+Sh7oidqtH1RGyQ0Elj/Prbky5zvZAc3y4Sx", -1569315648))
                  || var2.contains(S.d("GdH6DurjlUINwSqhOXg0Pz2KAGmavglNz+mEvfN2Rr5ny0R73x0RgjXeIno=", -542267205))
            )) {
            return true;
         }
      }

      return false;
   }

   static String newNonce() {
      byte[] var0 = new byte[16];
      new SecureRandom().nextBytes(var0);
      StringBuilder var1 = new StringBuilder();

      for (byte var5 : var0) {
         var1.append(String.format(S.d("ITNDtPwQrC8=", 255603862), var5 & 255));
      }

      return var1.toString();
   }

   private static Map<String, String> parse(String[] var0) {
      HashMap var1 = new HashMap();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (!var3.matches(S.d("PZhqxDQMEs9tnMsjX47zb6RCVlfSwyNtfSkEBLMKNnDpkUS+7lowrbF0+jiZFWPjemK9c8q0JDLKB6J4", -1327167616))) {
            throw new IllegalArgumentException(
               S.d("KgBpK11zmd/VLugEABpxg3Vg6TwTfGGGdmdHL9TitzU=", 1432445104) + var3 + S.d("Afqui2cgfbMXn/dgNmAxPkLB/CmymP3YVLo=", 1976332330)
            );
         }

         String var4 = S.d("2JT7YimlMk0=", 1212482178);
         if (var3.equals(S.d("19XxWtc2XC75bg==", 1812730492)) || var3.equals(S.d("SASB4HnMwdmRSO+ylek=", 1752473617))) {
            var2++;
            if (var2 == var0.length || var0[var2].startsWith(S.d("3/aryQ==", 1371783611))) {
               throw new IllegalArgumentException(S.d("oqxT2MrIxZOp6DsKsuGDfGFlBWodVpIlfZ4VEEiAdvLs5vtK", 292649117) + var3);
            }

            var4 = var0[var2];
         }

         if (var1.put(var3, var4) != null) {
            throw new IllegalArgumentException(S.d("Ns+xRo6itcGzjFTqdsKNM67iacBM1/WPtypx032Vj3XuWWMT", -232781024) + var3);
         }
      }

      return var1;
   }

   static File resolveSelfJar() throws Exception {
      File var0 = new File(SnowyLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      if (!var0.isFile()) {
         throw new IllegalStateException(
            S.d(
                  "/Uzha/lXFi2NjxJkci83mvpLnI+4pKpCiGvceEaEi9saYJKcU0227FVGpBVaJiMpRV2D4flFSiAAFKEkk1TUI07odZ/QXqyo9d43RbWw1o6/8HSfdu9XSXYvf2SH3nupo1hX5tS9jymYmwGSXz0Q4yIOJz2pE/XxtViH//RlAdt+4v9PHJ6r3Neq",
                  -764326124
               )
               + var0
         );
      } else {
         return var0.getCanonicalFile();
      }
   }

   private SnowyLoader() {
   }
}
