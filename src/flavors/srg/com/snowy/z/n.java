package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class n {
   public static final String CAT = S.d("0XAjkWuLCVI4sCbX/RK7EFpEK2DjSX7lft5T1A==", 1538163593);
   public static volatile boolean enabled = true;
   public static volatile double renderDistance = 256.0;
   public static volatile boolean players = true;
   public static volatile boolean resources = true;
   public static volatile boolean fireballs = true;
   public static volatile boolean pearls = true;
   public static volatile boolean others = false;
   private final Configuration configuration;
   private Property enabledProp;
   private Property renderDistanceProp;
   private Property playersProp;
   private Property resourcesProp;
   private Property fireballsProp;
   private Property pearlsProp;
   private Property othersProp;

   public n(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   private void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("22LomiE+RGT+h2NwrpZVG/YgPGGwDlxgHg0xYg==", 181539640),
            S.d("qvO6X35MgJXPnZ/juRA=", -1728479214),
            true,
            S.d("J+EHTFREfYdDteIgdUiiHmDw6h0mSP4j0RG/mcZdk/K8tgUzcE6o4+MakBK3dZ4RspumoCfne0IllSJFrrjf/+9PL1Lp7I/L", 744171908)
         );
      this.renderDistanceProp = this.configuration
         .get(
            S.d("HW/DGNju7CLYgmPl9czvausE1wfRm9yRqYMyew==", -855094908),
            S.d("iOwNd9bdZ/1K/FwqKjzV7D9RiLiXSmzcuWlv4bGt", 433605508),
            256.0,
            S.d("ZpUMPtg6oShKu8O4PmdEY1d8Q/+SecXWnRAAnbWguuxLSEck+qMBmoGgezO+uS3y/AaSBhYSBKDxrU3kIxxnlQ==", -331862306),
            1.0,
            1024.0
         );
      ConfigCategory var1 = this.configuration.getCategory(S.d("0BepJJpa9DMJaEadlM+FoxPT2pqNMsiTevwqaA==", 2005600547));
      boolean var2 = var1.containsKey(S.d("Fe7UtfKAHQ6UsxgSILpBD2nFHnR9ww==", -107329931))
         && !var1.get(S.d("KMaN6uIXNvSf4Z2gSE6trAFjcnus0w==", 1177441194)).getBoolean(true);
      var1.remove(S.d("ogNYr8Ypy7yz0r0FiQEOL/jN9pI45g==", -337245390));
      this.playersProp = this.configuration
         .get(
            S.d("jg/La/nFXDfuU7uCJjQHbameT/ICQZIOrbPb+A==", -980213422),
            S.d("RJNBNcEipdum/WZRX18=", -2092342214),
            true,
            S.d("T2lQbHb/s7ErCg91qzG7Ndy8rqDv6j/CWBnvyFGZdSxl1NCFX8M=", 1812947738)
         );
      this.resourcesProp = this.configuration
         .get(
            S.d("+FWu9lAqPfjv9EP1XEOVk89k1pLqMVv/Ugz1zg==", -1461420398),
            S.d("pnSzFY43IRXOVh7DV9Zl4ESL", 1514608543),
            true,
            S.d("oSUVB/91ixXHW6ZqyXO+6Ep5wjDb5As9eoTGhdABvIuxA95YOE7i706ocPNjubbFxpVYveV7bLtt9g==", -850231319)
         );
      this.fireballsProp = this.configuration
         .get(
            S.d("w6yArPz8Z6HjN6nEAIjDG63WnVyvGuInx6wo0w==", -1158842625),
            S.d("pNR6o+JXPYcTJtfY/YxyrgWa", 72520160),
            true,
            S.d("NcVBn9IWXuUjYL8ruQUngmNa7lM9TIp5U5QK9fJqseQwhYbFHI7syqOb", 623044373)
         );
      this.pearlsProp = this.configuration
         .get(
            S.d("HghePmsVfS/5/csUT0xs3eEVxFZpl20yIYLhpw==", 2106234769),
            S.d("eFeQieppk7xQ5z+e", 349465743),
            true,
            S.d("Q8X8DrglSrwMQvGgv9t6UoYdB+eKfgVgpK+0EuGPN68Y2zvbTMRbc/MYBGVyDQHSIqU=", 1943444259)
         );
      this.othersProp = this.configuration
         .get(
            S.d("ZWD60tiV0ujemDK/LM84OyyMB8H1Eref1qRLCQ==", -1351093075),
            S.d("wZfFEqq6Ao6nrDwQ", -656361566),
            var2,
            S.d("RsH81Suan0nju5/w5hUTxfR/15q9GoxIEGOlcravD/F52FHX5/MSKnjDqQhw8Wk86XtJHY87AHZ71K7L", -1120670556)
         );
      this.sync();
   }

   public Property getEnabledProp() {
      return this.enabledProp;
   }

   public Property getRenderDistanceProp() {
      return this.renderDistanceProp;
   }

   public Property getPlayersProp() {
      return this.playersProp;
   }

   public Property getResourcesProp() {
      return this.resourcesProp;
   }

   public Property getFireballsProp() {
      return this.fireballsProp;
   }

   public Property getPearlsProp() {
      return this.pearlsProp;
   }

   public Property getOthersProp() {
      return this.othersProp;
   }

   public void sync() {
      enabled = this.enabledProp.getBoolean(true);
      renderDistance = this.renderDistanceProp.getDouble(256.0);
      players = this.playersProp.getBoolean(true);
      resources = this.resourcesProp.getBoolean(true);
      fireballs = this.fireballsProp.getBoolean(true);
      pearls = this.pearlsProp.getBoolean(true);
      others = this.othersProp.getBoolean(false);
   }
}
