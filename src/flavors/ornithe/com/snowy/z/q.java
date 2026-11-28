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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_73166169;

public final class q {
   public static final String CAT = S.d("QPhqFMJltRdEOfmLh4I1pvmurU8=", -478257782);
   static final String[] MODES = new String[]{
      S.d("yT+6rf/AP5YnAg==", -1400541384), S.d("SUWGTS5csQy8UFnrMPs=", -1188380225), S.d("2Dq+9G0zew4IHfEd", 255881654), S.d("exm8j9FOIL8p9w==", -1861865669)
   };
   private final Property enabled;
   private final Property threshold;
   private final Property twoParties;
   private final Property mode;
   private final Property emptyLobby;
   private final Property maps;
   private final Recovered_43 partyHandler;
   private final w requeueHandler;

   public q(Configuration var1) {
      this.enabled = var1.get(
         S.d("qUVIf+JsIGhVoAlyOlX37ynn1sI=", -1829459234),
         S.d("tJCEmMHDl4oyIE/E93g=", -1067573357),
         false,
         S.d("s6EqVD18zw2s4RZ4YIF4BW2C6/nel3P1ShYzlymS93+3hB972oMhtAKbcVsXX/DyGT+u1GOk/Z2hRoCP6impudxY6qlpcPc2fs3AC+aZ", -1511457918)
      );
      this.threshold = var1.get(
         S.d("5FiQ62bxeFxUWZQKZZmbV3jL0CU=", -1041853678),
         S.d("2nJdvKeI+bNeBz9igT8UXSzsw4sCYytVXPXaxbMb", 971156755),
         3,
         S.d("nvgvkt+wzUJVCOtG2998aTC6WVeVI6Le6Z4OrYza9RczjOgs/RfuiLSRdvgTlj3OjyOhGLgwH6Hv9fGAstX1dXAI", 1495391143),
         2,
         8
      );
      this.twoParties = var1.get(
         S.d("HIyw7X167Ece096ov8ekPozb+m8=", -181449224),
         S.d("NQTi98grpKpR5Q1iSXGpcw1OdzPF6A==", -1157185937),
         false,
         S.d(
            "rqKZdBrP6vLjlezUYksFkgeFjV9nOVVZmYzbaSve0YntaCOGLh8QEUdo25CFZP9KO161ihkhy64sa8B0TTBGPqH6U/BX/gtxCWtwP/UUnPWXRpMoCIaJZXwUKGJhzCj//QsufO6rJwryvi4CSa4nBOzjLcc97YTpMCu5ZUpNTeMPwPfWyTsSQPQMdGwO+klF7hTFkn2KqMUj2tG4m+cHKNvJML72+lx4QREbsZEMbMLlNbJoCheKm5pNcl95VUlJe+UIcoAA1djR0aerJ8I41abZI+MkBIVv2NVFbGMxdSiV0ez/hMWNglPk/JFy9gFsJVgD1uOTmZIA9hOeCDrgopzjul1LH7ay5usEo2eX58hQ94mYxrmV0ROy+NM/Ah3frjRSWrm8FfigrTY6L80tWaQQ/R2qdKTNPDNhXwYJHS2aEuIN1rWlAUwubIJFkUegQw0QFPSS5nzQHg==",
            955973684
         )
      );
      this.mode = var1.get(
         S.d("dvjEKZZQ8gsragYEuR9fMhuj/9g=", -1463408046),
         S.d("YtDQFxqtqXc=", 1200093686),
         S.d("cnpnbMPHI6E2ag==", 792693712),
         S.d("cLbXqqp4hFTy5Wtna7vivIEaplEjQrqUfyJwVGkx1LAlD8J+9ELChKohCsCTFRgdQD2/AiaS+3upL5PFh4e6c3c6/Yw=", 2047085471),
         MODES
      );
      this.emptyLobby = var1.get(
         S.d("80k672E2N49k2YcbapiDASmycWs=", -1944494530),
         S.d("GSS3fma+KI79Ap9OvVvpq3BYS4gnJA==", -1220238986),
         true,
         S.d("nFNdataec53qQ5u2uYLPT/i9qZJUz7GYtGq8xoInilBuFuEMECncLYCrSaIFmcqRG8ELTo+a+g6o3FBICjkgxPoa710KjAuMAxo5KBhLWrpQqBCh9iqOWRc8", -922941674)
      );
      this.maps = var1.get(
         S.d("bWtqtw5/8rJGwvErbecOwuiY/JQ=", 834704538),
         S.d("lAFJn/l5pmY=", 647019571),
         new String[0],
         S.d(
            "kv/oemxWGh6D73qikqxNq+tx3rtn4CkJjJblvK1NkKTzGSLX3cr10yQ9NLuGEKGPqrOx3v1THUaEN8JqHg+lyQrCR3r5Nqr+Cj+rDzbGqe6vQOGlxjKBG4DW1UFaAbqZpNf4Hhln569avr58KuSLYYv7FocmiH0cOmBO4zQ4",
            1658609148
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
      Minecraft var0 = Minecraft.m_20213497();
      C_73166169 var1 = var0.f_26407825 != null ? var0.f_26407825.m_63054104() : null;
      if (var1 == null) {
         return var0.f_26407825 != null && S.d("RXIQVxEByegiTUIMq9c=", 1513202749).equals(var0.f_26407825.f_00524883.m_72284464()) ? 0 : -1;
      }

      ArrayList var2 = new ArrayList();

      try {
         C_30593188 var3 = var1.m_63794212(1);
         if (var3 != null) {
            Collection var4 = var1.m_58722273(var3);
            ArrayList var5 = new ArrayList(var4);

            for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
               String var7 = ((C_25287165)var5.get(var6)).m_94164059();
               if (var7 != null && !var7.startsWith(S.d("p38=", -1430999197))) {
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

      String var12 = C_49122968.m_43649046((String)var2.get(0));
      if (var12 != null && var12.startsWith(S.d("COagzH2klGmG1PuWej5tmQ==", -1087694699))) {
         String var13 = C_49122968.m_43649046((String)var2.get(1));
         if (var13 == null) {
            return -1;
         }

         String[] var14 = var13.split(S.d("HJ7w+g==", -1063425594), -1);
         if (var14.length < 2) {
            return -1;
         }

         String var15 = var14[1];
         if (!var15.isEmpty() && var15.charAt(var15.length() - 1) == ']') {
            var15 = var15.split(S.d("350=", 821035639), -1)[0];
         }

         if (!var15.isEmpty() && var15.charAt(0) == 'L') {
            return 1;
         }

         String var8 = C_49122968.m_43649046((String)var2.get(5));
         String var9 = C_49122968.m_43649046((String)var2.get(6));
         if (var8 != null && var9 != null) {
            if (var8.startsWith(S.d("BVxsS3pmsEA0n3wL", -1927271035)) && var9.startsWith(S.d("Nx7E3uKINKeUkebnCf4=", -224310991))) {
               return 3;
            }

            if (var9.equals(S.d("wPpZ2i2ugcvP18E7LH/9yHFl4tc=", 1546889282)) || var9.startsWith(S.d("XQVBetCgy5YpxPqJ2A3fRzJdF9VahA==", 188431769))) {
               return 2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static void sendAsPlayer(String var0) {
      Minecraft var1 = Minecraft.m_20213497();
      if (var1.f_28396371 != null) {
         var1.f_28396371.m_83442988(var0);
      }
   }

   static void printMessage(String var0) {
      Conditions.message(S.d("tR6qkGsL5MXOKJmjdXqZMAUzadV7/g==", -1744757396), var0);
   }
}
