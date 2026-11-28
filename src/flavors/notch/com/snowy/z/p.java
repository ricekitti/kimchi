package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class p {
   public static final String CAT = S.d("5tGn+AyAluGDwXbB/B5axtcYTow=", 1849131762);
   static final String[] MODES = new String[]{
      S.d("0rMBWjToRkk4Ew==", -910662521), S.d("8itViWrny/g/DUMDE8g=", 1956505037), S.d("JAi7cKkV8DqItRzt", -2121542388), S.d("n9D34jS3gc0bdw==", -1246969092)
   };
   private final Property enabled;
   private final Property threshold;
   private final Property twoParties;
   private final Property mode;
   private final Property emptyLobby;
   private final Property maps;
   private final Recovered_43 partyHandler;
   private final w requeueHandler;

   public p(Configuration var1) {
      this.enabled = var1.get(
         S.d("l+wOvL7lraeIY/8/ETJAmc7yyjo=", 715655827),
         S.d("iYXKbB9L2LnZz1Aj/JI=", -367010374),
         false,
         S.d("gwSVMqquAMphgQb+SvOFgTb4FBcNoXOni1eSwiLd87yfZYiRYFkiwpR1T/QlVircd63koNz/4okMhbwdpv1wn6e3fYScu8J9An5Cp7kD", -1647128623)
      );
      this.threshold = var1.get(
         S.d("MnlvMuwz7wGLskDl6c80+drtjP8=", 343743924),
         S.d("sohnpkpGjEqeoYumiryYEp2u192Y6xzk/FiShcJd", 1146513571),
         3,
         S.d("7PnxS2uEAaxIa0KvP7NfExJ+x2UJ1zmSX5xVQ4FOxKoAsMdL+x0Uh1JbuHScZvN4qaWJ8NUgw7lPpZIhkLNSzKmj", -208534900),
         2,
         8
      );
      this.twoParties = var1.get(
         S.d("PgPsfludbkXa7S0ZtHRjAIgABKY=", 288097928),
         S.d("eshkz+iaHeAxD4ZJb9XHW0ytQGpNAA==", -1269598004),
         false,
         S.d(
            "ZEeWnbJVmtwkqIcnrwQ330I7Aoyx24t9bCsKT+nFi3th4z1MfN+pPTrjjNMxfJH37z03+Zhohzkrqz1B5hTEgBdhO8JQvd2UkogK8pW6AwCmTlKNkROSmbQa9GaofXn/0wB3JCxgEmMExV9GuO8eQCBbWjJGx7UFbocqJiyZqn5fr43lR0jxvrK+4gCJn9x2l2GdtAh2XN1RQqOJJ4ldHL8lWcImp0WLbiMJmcDMDANYS2E0NlRh30DgwSTbDquhqTiICzOvmGGHZ1KWkeeBMXs/TdELQ4Txw+uGqdHrB6mOJKPKLeZXa5A4Zd0cvzBkM3ZazK2d+Blz2FxElWjzpQ7J2YslhWFVk+2FVS78xgnLgwUjKl+yba4UcbfqpCFBohVcV0sRLozzxHGIRjmUR/1P6UhZFvD8C/Q9Th4LKzhcmyT8KRT8xqsgG2kqCoL2t0jjlufQ9ExC3Q==",
            1406918725
         )
      );
      this.mode = var1.get(
         S.d("6zXx3TwnTEWcBInlqbEiIxTVzSs=", -1683945016),
         S.d("cMVWU4QSWDo=", 1891995621),
         S.d("xLcfAPad8rnZaA==", -168817863),
         S.d("awxJhuZV1SwuT2K7NE/kffYGHBHFUVmA0y/lmqRM+8VPKVAy1G/qjld8jONqgMCP0IJP/46H3cWYE51dZLEtWVsaQ7E=", 1188469969),
         MODES
      );
      this.emptyLobby = var1.get(
         S.d("gqYRVqHSwmBSMqSzBaywz8Mox5Y=", 797576055),
         S.d("PRWcD9ypZ8xWxcNVQ+mFccw2vJMrmA==", 579474984),
         true,
         S.d("rvgTqb62P0YEXE8VV0q1d+OoX9YxPtLQMHSiQpSNFngQIUGX38++WdMRKm/IggjUzfJAPBC8O6R/5k0e1PPYm6hrgesEQDYmFCwj9xC11R4LaNy+aI416a2l", 325947236)
      );
      this.maps = var1.get(
         S.d("HOimU4eISRiwk9qb6eSiq+W4X8Q=", 1256350150),
         S.d("aoBPtzCNmnU=", 2127761990),
         new String[0],
         S.d(
            "84zVVuD9ijqE595WCsJgasVwzLqIiAky5T7bb7Lqx5XNut4n8Aa2bfB/L/K4+JmVw+ztnk27qv/PUx4NcHiURZ0Ar2qZfvfn9pj4Q/GgGqYeRf7t5RIRiDzKD5WRpMPEHbqsKIWoBrl5ODHL3EQLTpKiyO/e9NNuGYtir4d7",
            259079825
         )
      );
      this.partyHandler = new Recovered_43(this);
      this.requeueHandler = new w(this);
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property thresholdProp() {
      return this.threshold;
   }

   public Property twoPartiesProp() {
      return this.twoParties;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property emptyLobbyProp() {
      return this.emptyLobby;
   }

   public Property mapsProp() {
      return this.maps;
   }

   List<String> maps() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.maps.getStringList()) {
         String var6 = var5 == null ? "" : var5.trim();
         boolean var7 = false;

         for (String var9 : var1) {
            var7 |= var9.equalsIgnoreCase(var6);
         }

         if (!var6.isEmpty() && !var7) {
            var1.add(var6);
         }
      }

      return var1;
   }

   boolean isEnabled() {
      return this.enabled.getBoolean();
   }

   int dodgeThreshold() {
      return this.threshold.getInt(3);
   }

   boolean requireTwoParties() {
      return this.twoParties.getBoolean();
   }

   int selectMode() {
      String var1 = this.mode.getString();

      for (int var2 = 0; var2 < MODES.length; var2++) {
         if (MODES[var2].equals(var1)) {
            return var2;
         }
      }

      return 3;
   }

   boolean goToEmptyLobby() {
      return this.emptyLobby.getBoolean();
   }

   public Object[] handlers() {
      return new Object[]{this.partyHandler, this.requeueHandler};
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         if (!this.isEnabled()) {
            if (this.requeueHandler.enabled) {
               this.requeueHandler.disable();
            }

            this.partyHandler.resetTrigger();
         } else {
            if (this.partyHandler.shouldTriggerRequeue()) {
               this.requeueHandler.enable();
               this.partyHandler.resetTrigger();
            }
         }
      }
   }

   public static int bedwarsStatus() {
      ave var0 = ave.A();
      auo var1 = var0.f != null ? var0.f.Z() : null;
      if (var1 == null) {
         return var0.f != null && S.d("7gMFvrMUB1PaAzDZMh4=", 1451533609).equals(var0.f.t.k()) ? 0 : -1;
      }

      ArrayList var2 = new ArrayList();

      try {
         auk var3 = var1.a(1);
         if (var3 != null) {
            Collection var4 = var1.i(var3);
            ArrayList var5 = new ArrayList(var4);

            for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
               String var7 = ((aum)var5.get(var6)).e();
               if (var7 != null && !var7.startsWith(S.d("9+0=", -2053898994))) {
                  var2.add(var7);
               }
            }
         }
      } catch (Exception var10) {
         return -1;
      }

      int var11 = var2.size();
      if (var11 < 7) {
         return -1;
      }

      String var12 = a.a((String)var2.get(0));
      if (var12 != null && var12.startsWith(S.d("O4KExFduj28mdXtpZ8Agag==", 1756617337))) {
         String var13 = a.a((String)var2.get(1));
         if (var13 == null) {
            return -1;
         }

         String[] var14 = var13.split(S.d("F3Uo+g==", -1785188537), -1);
         if (var14.length < 2) {
            return -1;
         }

         String var15 = var14[1];
         if (!var15.isEmpty() && var15.charAt(var15.length() - 1) == ']') {
            var15 = var15.split(S.d("ZbA=", 1534569458), -1)[0];
         }

         if (!var15.isEmpty() && var15.charAt(0) == 'L') {
            return 1;
         }

         String var8 = a.a((String)var2.get(5));
         String var9 = a.a((String)var2.get(6));
         if (var8 != null && var9 != null) {
            if (var8.startsWith(S.d("CBZ5hfwTY+92w44y", -616359546)) && var9.startsWith(S.d("t8hpRa/mee1BZeY0JaY=", 1557597216))) {
               return 3;
            }

            if (var9.equals(S.d("PxiIR2y7/25Ec1gahzv1E7e/r7o=", -1262350469)) || var9.startsWith(S.d("MCn8lU4xcyOCiO+fafKDn5klc8Uz3Q==", -803624447))) {
               return 2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static void sendAsPlayer(String var0) {
      ave var1 = ave.A();
      if (var1.h != null) {
         var1.h.e(var0);
      }
   }

   static void printMessage(String var0) {
      Conditions.message(S.d("JXDmQYiQoHbqs/6QuMLLEnlRC5hc2g==", -1841285698), var0);
   }
}
