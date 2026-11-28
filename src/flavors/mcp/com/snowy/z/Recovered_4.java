package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_4 {
   public static final String CAT_GENERAL = S.d("iYW0sT4icIqP7Wt0fVL7CNV/iG/ZajaJuWYiKfNpU141CQ==", 596255239);
   public static final String CAT_TIMING = S.d("t4xh0LeOP/hYafOiV1EjbQhcSIQK5DNDL7kTwA+iXLs=", -856253913);
   public static final String CAT_MEASURED = S.d("uZ/TjFNzMLjYiK3C8UJ297sAWht3cvNz6xOxGkpRUVvSO3Ge", -1252612061);
   private final Configuration configuration;
   private Property enabledProp;
   private Property ignoreTeammatesProp;
   private Property chatAlertsProp;
   private Property debugProp;
   private Property fireSameTickProp;
   private Property selfProp;
   private Property fireWindowProp;
   private Property rangeLeadProp;
   private Property measuredTableProp;
   private Property measuredDelayProp;
   private Property measuredSpawnOffsetProp;
   private Property measuredServerProp;

   public Recovered_4(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   public Configuration getConfiguration() {
      return this.configuration;
   }

   public void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("30WevG51bw+zx0DEQjU4G2SJHAp4KMMIbePCcLGCowMrYg==", -164970760),
            S.d("z14OL2ea+VvUvzdsR6A=", -2102595760),
            true,
            S.d("Ns0DJR/Ybb3/iPqG9HlJGp/GvHuPaKW0k7h3Co9gVSfNlt9HB2lrqKCinKQnsNnb0mF+XHKGTiM8QpTLCqDYcebSEMSVhvxLMw+iPHfg9uuzUO/cJSV+pg==", 1312761027)
         );
      this.ignoreTeammatesProp = this.configuration
         .get(
            S.d("TqYbw9mm/qyptyHYgCyCUAteCRqCDpYVB6zPZGXBRSg0bQ==", -79695449),
            S.d("egVpqkw2c0Hy2vTX/aT7S3GulWcKGouBrIXzcYVQhHI=", -1529229907),
            true,
            S.d("mTblW5xqJrOTmgCUf3DuzNj++zuXztWhY4iCl+9lXd+FU8GpjlXGwU43it9DWgabnQQjx29kZrP1cgbuqqfMCczf", -1578075771)
         );
      this.chatAlertsProp = this.configuration
         .get(
            S.d("XAi12OVlAhbRbrktfNqdo+q3Dv77A3uP0B6+zNUaUVfejw==", -1879933731),
            S.d("Z9TqutrDS6HwjOvqJ95Gf03vwje9yA==", -1532650490),
            true,
            S.d(
               "0PaKnUbEfT5oVBJRPaXTdlDj/aUcDlSp0Nshf9CcPTGA05exKQhP0hYm87DiXVsYJpL5WlFoeTActsQs9w0OuDNncesV01xn5v0U8HIanV79LxKFmxwMLMU+/OO2dcXxOq2DpwXbaiYgVL/LZdilFTkiS0FV7TKNg3A=",
               1485753383
            )
         );
      this.configuration
         .getCategory(S.d("FMsksib6/87YDgawjeGDUdw77OkNRZTpkYJMnMXNCqx2rg==", 1716411864))
         .remove(S.d("GK9s2BoIsBtqobnRTxxVBnkCxuaCHVDD2nU=", 418740951));
      this.debugProp = Property.alwaysOff(S.d("u95dnUOhIEZcGgfFqiWxJBNKmXoF5PNw2Ig=", 92936246));
      this.fireSameTickProp = this.configuration
         .get(
            S.d("cw2yNxcCMuzTmhQi5V9rZkOkICSmqUim8WvmdYR0I8fNHA==", 334098928),
            S.d("RAsvQqhfyMs9fvrSTEFTQWwIMa8M3+51jopUnA==", -694685277),
            true,
            S.d(
               "99YKfxpOV0nIpgJuTmCZcvawb3me7rD6wzqcL6qdENqRLbPqTUMYyGy8g0L9uZ//aCrhInd0QiQBtDi8e8v/Mql3PZ4WmcwdlMDafzMEbARs1Wbz5pjOSiXBfx+UxKGB5588kX1Lk0ccw7HnFmtAQYtFVukXnE92YkMM77YHF0k+OGFjCWEJwzIa+eB6MikOsIFf10MnbgN0JpeQXZap4qMn5AEY9Wv5MyL4nZ2x",
               -1648637323
            )
         );
      this.selfProp = this.configuration
         .get(
            S.d("jyk1XDa+Farszk957dRWPEqXi7j1ep6sQxOnZDYoaXaGag==", 336756187),
            S.d("UXeM6T5bnw4=", -675293521),
            false,
            S.d(
               "JVe1FvrSXIskTVrpn8Dj47fzbu25/bsAdmlQXzPAqIM6xZeutt1EDlVb1kU7rmqFU78n/PZyFUAWvXOyGcNkPe87sil9hvjL9biB4pINcvorHI95n5P3Yj4SCf7faW/QCxXPBSGhBv8uydIyxrJkeLFCNAiXXv/P50g6QZobVzysqRZ22DQc2Qd5ZSnFmKVZZ+R/CGAI2egnxg4FlVfcdBslf+kiXvupD6kal66vFD6lckLjyhHmKMBHapaI8o+DC4FisMJuSr3/YAVRZnuHqg==",
               -1647323189
            )
         );
      this.configuration
         .getCategory(S.d("VTLYU3MDiP9TMcr18mp4BDm07yeiMdVK0rgAkm0b0Rk=", 160275858))
         .remove(S.d("fVe1vLzxP2FBGHHSJF6e0fwRFJEnqqip1YhTSA==", 928774548));
      this.configuration.getCategory(S.d("EP+ckbBExAbozwpV59DlJ4jxJK1M2VVw2qLzuBCphsQ=", 1554313130)).remove(S.d("3vPnYAEtgtr/57sXmbGlgCC5/Mk=", -1945957908));
      this.fireWindowProp = this.prop(
         S.d("EV2fW02qNPzHMRULj3myLgtgc5p7a/9UEeIjxMZ2mLY=", -316321984),
         S.d("jW/8ycn+akq07gpUjaZIBgbbPMJeKw==", -1638098099),
         1.0,
         0.0,
         6.0,
         S.d(
            "2s/t20CjNHw3CcgYjX3SfGvohO8ArwdbrFh2ExJwvH04VqSBfQfLOfQ9sOjIfWlJxyllj0K4FTWR7rbXywKKBBjfa+2QKjh8aXPfiBNwfuX8+Cq5wRxmTP3toZ7ZgCf67nxItlt9sqnN1egGUFczqamXsyZonAWK7pYSJdxK0zb5OSaB8vjnywKZ",
            393535885
         )
      );
      this.rangeLeadProp = this.prop(
         S.d("VFMsnLWEY6LwuZx1pvd7prqs7Iy++Dx1wsVfvapj1sU=", 1879883989),
         S.d("nBVwt2NvK6jsQ2ceP/26Sugx3Am1whrB", 484545844),
         3.0,
         0.0,
         20.0,
         S.d(
            "IUzXr8Dcq7BfGWyT8NF0HRU0DEvHFKVEAYAPWJraVqbBbKugStoWrM6dGhjmdM4DrBVTpzOPgSd1tKfZRoNs3i6HA6/2t8GHg6vZSxXjQvxCmi55UY3j5YH8M68TuOxdYN1ctR7Vc6FPaIdJnB6O/w8EU1AJ5BEY9kB5I/ddYx6vS+nylozQsaH66cca/iDwCpHs+Lq3fo/ZDT/lOO/zfQ==",
            -204327471
         )
      );
      this.measuredTableProp = this.configuration
         .get(
            S.d("tOshlbKhLcg8k6tH9TGBvx6amPTBqkCjZdHyZInNBgpIt8/x", -413750679),
            S.d("v3HS16bIyBdfl5WffPlxx10Ai1/EE1B1", 550236214),
            new double[0],
            S.d(
               "JYUc6n85p2ZpLxCDhUxVoCsbp2AKXpL9banrnFtqGLGUquuy60ShMS3W82vnWW0wForZggxzKFSBCxCw7myZbLpW5EnuQzDlGzcrMsLjPVdhYAJjXCpi+woyalYEDKdvpGhfT52NMJHVNOQB",
               -878779551
            )
         );
      this.measuredDelayProp = this.configuration
         .get(
            S.d("xT7oBHJ+uYMtbs6Szk79/W6SoUmo4naTbNK8LVKeNYU6bV8u", 797385634),
            S.d("1GBoB6fSpAn7vnyKQRzXXI35EDcNKg==", 1145759742),
            0,
            S.d(
               "2ULc9NHNOr2k/h/25OZOg3EEMpB/Ukbysm3WS9FXtPE/8/TQEpzLUgqax+k4K+Cp2ZRU1wkulhg/iZU7h6PsJh2t4w1x4thlqsclbD3KxZ3vv8F9As1WJOX3Zhft38sa6ZA6TyFQ",
               -511161960
            )
         );
      this.measuredSpawnOffsetProp = this.configuration
         .get(
            S.d("IafegSB0EIWJVr/jGBKCpTv+GlJ0Poj+GdtU/w5aQRbWjUZh", 1532028386),
            S.d("mGERkbImZoVTz4rTv9zvPeby92GIGXCL", 1633551628),
            new double[0],
            S.d(
               "1jnVD6ynqkGBhOVtKkCfnw2hwwlAJTcgbnpjw6a42TxGMP6Rd1VBr7BnK2v/iW+xSi/01TV4oKUPgzRy9SF7AeQMBqP6FV8D60nHc2aopqfbbRpis5aEehg1P7TmaY0RqO0=",
               -765346243
            )
         );
      this.measuredServerProp = this.configuration
         .get(
            S.d("U6p4gmB6b/wS+j43LqeyBGrijoqKS00fETD6M5hE1MaaghAt", 1991244428),
            S.d("rKGp75Skq5xkughM", 446641436),
            "",
            S.d("ZGjOnQwouMFX+tfeMHjeoStuUxFPM8knwQWJ+xukBlOwJxD9oY4oX0DqIDH1q1dknzVkrbtUQYzTPWOdL2q93yqwD0NRJmHAv0BX8FOzSHxGBKMueYps/A==", -2146251913)
         );
      if (this.configuration.hasChanged()) {
         this.configuration.save();
      }
   }

   private Property prop(String var1, String var2, double var3, double var5, double var7, String var9) {
      return this.configuration.get(var1, var2, var3, var9, var5, var7);
   }

   public void save() {
      if (this.configuration.hasChanged()) {
         this.configuration.save();
      }
   }

   public boolean enabled() {
      return this.enabledProp.getBoolean();
   }

   public void setEnabled(boolean var1) {
      this.enabledProp.set(var1);
      this.save();
   }

   public boolean fireSameTick() {
      return this.fireSameTickProp.getBoolean();
   }

   public boolean self() {
      return this.selfProp.getBoolean();
   }

   public boolean throwFireball() {
      return true;
   }

   public boolean ignoreTeammates() {
      return this.ignoreTeammatesProp.getBoolean();
   }

   public boolean requireClearPath() {
      return true;
   }

   public boolean measureFireballs() {
      return true;
   }

   public boolean chatAlerts() {
      return this.chatAlertsProp.getBoolean();
   }

   public boolean statusHud() {
      return false;
   }

   public boolean landingMarker() {
      return true;
   }

   public boolean debug() {
      return this.debugProp.getBoolean();
   }

   public double fireWindow() {
      return this.fireWindowProp.getDouble();
   }

   public double leadScale() {
      return this.rangeLeadProp.getDouble() / 100.0;
   }

   public double fireballAccel() {
      return 0.1;
   }

   public double[] measuredTable() {
      return this.measuredTableProp.getDoubleList();
   }

   public int measuredDelay() {
      return this.measuredDelayProp.getInt();
   }

   public double[] measuredSpawnOffset() {
      return this.measuredSpawnOffsetProp.getDoubleList();
   }

   public String measuredServer() {
      return this.measuredServerProp.getString();
   }

   public void storeMeasurement(double[] var1, int var2, double[] var3, String var4) {
      this.measuredTableProp.set(var1);
      this.measuredDelayProp.set(var2);
      this.measuredSpawnOffsetProp.set(var3);
      this.measuredServerProp.set(var4);
      this.save();
   }

   public double fireballDrag() {
      return 0.95;
   }
}
