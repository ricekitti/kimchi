package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_2o {
   public static final String CAT_GENERAL = S.d("0xEGfNuyNYxS3y15XVviDJooF+BVmhbXyRW5YaiHWir4KA==", 958092249);
   public static final String CAT_TIMING = S.d("QMVGjWbK16WGHZq+j9ZjpvVrGjM/1tev5x3ZSXdJVDw=", 223461840);
   public static final String CAT_MEASURED = S.d("4wa8i71EdtvwfUUPSIORKkMwjWIF4jV5QhXkZ8uTgpRKOSu0", 558997500);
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

   public Recovered_2o(Configuration var1) {
      this.configuration = var1;
      this.load();
   }

   public Configuration getConfiguration() {
      return this.configuration;
   }

   public void load() {
      this.enabledProp = this.configuration
         .get(
            S.d("B8x+ybO5MFnvbJxLFjw/boWupAOmLNZNBMjsJxJksdPqFg==", 916387071),
            S.d("KrvxXaey+mXdvJTRVyY=", -1733134220),
            true,
            S.d("PLHkLD6l7SbPZDryDHgnzgSvHvWRcELdcn83UqG91WsV7MiUSblI+v/9nSwJ5ZvZxLRyf4ugbC2wtM0tWhuBb8PIQA/psIaO2DdKbFmfR5DaQlHMokZRFA==", 2091011397)
         );
      this.ignoreTeammatesProp = this.configuration
         .get(
            S.d("KnO2wfBVnHQEvvm5QWtJiNepF6d48aM9RjPPp39ekOJHOA==", -70164346),
            S.d("YyXc1Lh+r2fTOdkJfVlc1uBGMVSpd3JITuJWlXBl+Dk=", -1633920754),
            true,
            S.d("qyCnvHhG0IzCGx8HzJV0oqZU330WgDwBoow3ORd5NobwcBWQFzbXB50LwhEKQoIQahHPn1YwzA4v0XtttwCA31BI", -161583170)
         );
      this.chatAlertsProp = this.configuration
         .get(
            S.d("F5XQ/roUdjo8jkEi8q8BpscIcxEw2+mzjRYWSNb8BhD7Ow==", 222215999),
            S.d("QoMpGP4W4hLw3z3dzUQz3SOcTXy9RQ==", -1770658446),
            true,
            S.d(
               "F6k8usHkbmrDQMCzBjBS3yeL2vxmmytSWSQ8g9BT0fkGjQb/hOxJUP9pWe/rZIT8IhnbM4ZEd7ScSyBkmb2rQSM5Zst97wkGb4OjVRo0maHxNm0+lkIA96b4pln76lKvcAVZSH8YN593VKNLLsItjkPBuqpUPYR/Y14=",
               -510865737
            )
         );
      this.configuration
         .getCategory(S.d("hILUomeB/JvRZ3xGGw7tkntOXrY8OI42sVKx+tBhmuo1Bw==", -1622324934))
         .remove(S.d("GSViJ9jH4MZIb6xxRMXyyPgV90X+Pnug1rg=", 291046717));
      this.debugProp = Property.alwaysOff(S.d("HdNH12WuFq3JeTeZkDehYLLMUr42zvmDpTs=", 1034869726));
      this.fireSameTickProp = this.configuration
         .get(
            S.d("+i+WUIcDcAbh4tVa3xQr5olKxh+GJn/AuEPnCtFwoj2z1g==", -1952272587),
            S.d("Rd02a7TmUPbQMWyvUIdVoEMTjus/UPk1EYtJWg==", -193975337),
            true,
            S.d(
               "99c8wzcQZfli2RGOsccLPzTrJk84gHM4rUqp/ukzO4BP+GG55LlspPOTIrY55vvZ8MdsjaK55C0lQlSGvZGrHKa9wXlCwHxfLGTqLzwCLMnsl5sZUGmAxEAzbJJSGe6LfXrLdMBU8v+4kNN5RLnoSz0PbVYHPoHm+gc1504AfDBcnkJmS4VeTdUCRYaYUuwuzhM5N3aLJ1km7uoMquzHC9upj5ASThydTwtwbnRZ",
               -801797170
            )
         );
      this.selfProp = this.configuration
         .get(
            S.d("HV4i+MuQpZ64mS1eocaJhy9u17cHjt2TwuWb4yfmTK+PqA==", 1781404654),
            S.d("tRVdrhOo8vY=", -940987015),
            false,
            S.d(
               "m3aK0jNJT/d24kkVAAbSqAYmjuo6DAGVgwnwEA7+sGnlESCiNqU74x8qYifjBEI7lX+ZuBggiYOAKeavR2Zen09/QF0wvwC42aXYXsX1cC9oHl/330GqghTRFFme86aUOIEI7HwHgFWnJhdJixo5YSl82xMjiQ33zogrf2PpSHXJ/dNFjVgdH+7EvpUlZvNGGx+DmH370UcSdid0Ge17EV3rPMMxgcEVUWadKnOvht44kAal2O5qoN/jQxXdlgv9DPJbn8Z1bKyNd+6r+SeS9A==",
               -2121899581
            )
         );
      this.configuration
         .getCategory(S.d("sf33ssP7KXw5FRWtT8pNQDKBsOnuNGrDjhUZsgFnyV0=", -1772645133))
         .remove(S.d("P5SSHyFGCzp8f+q0j+wXEQ9oUcX9/+SVMIWmwQ==", -515224775));
      this.configuration.getCategory(S.d("gIOyVQEdbdmtIt7cRDwQTr4NL5zG3BR4VTKSfY7xJzw=", -354331350)).remove(S.d("s+Gb3aXyu1HNNiV9dSnqTjpnlxI=", 1588790561));
      this.fireWindowProp = this.prop(
         S.d("mu5fiCuZPXxATp4pE0oPT3ONdk5bwCWUHM91bdupU2Q=", 156596413),
         S.d("C+qeZ9kjJIgdJ+18dfVyD2g7E5IL2g==", -408810854),
         1.0,
         0.0,
         6.0,
         S.d(
            "xW6osB2mbVKyxPa+6xJwKU10tGu9ttplANnSe5vo2eyMuBUpijUTxAXgZXE+kLuyKdm1H/G7mpO6KO9+hBuQBmWMGyj2n9G3HhcxHyfkDStIdHwp2OM+De5VA1KOtGXFcf48iuoDx8NGsE/hZRTzcHT8LDTxznHAiR6p3xM3OqUJHc6iLpiExvs0",
            -1399720467
         )
      );
      this.rangeLeadProp = this.prop(
         S.d("hHa7zfAFfRmGqlLRd1+2ffC/OjywXT9OMh0YEy68GPM=", -1854651399),
         S.d("HI74m885E03ETScbu244uBED/R+rcYm/", -719467468),
         3.0,
         0.0,
         20.0,
         S.d(
            "iGWsoPQXxSKc9uHQ5Kob1LvvxIzKrif3bYlOqh/Em0BHoBQgXkS7d7eLBHpAfIdGq5OPoZ+fk1NiuVmwRFr0tSmyibhyQgBtCXg0U1u017dXbFDkSkfRvMuFLR09iQvzQOj70vf8TY70c+pUxOId/KnVNWtiaj22NBN/uS/ggd5dOdZcEKiH53OW1tpsgwf44Mq2RP8kn9//MQ4LuQMgYQ==",
            -1162998461
         )
      );
      this.measuredTableProp = this.configuration
         .get(
            S.d("GywHunVctnDJOfS/aocw6iQhuyzA3RaLWuHU3fcExFMerqMd", -756121882),
            S.d("Zb/RdluUjnCUrvTIJaA2cTUGRm7Os7Pm", 1496739696),
            new double[0],
            S.d(
               "x6Iv8020yd8wDW32/3xHccclxoE+9zIkBTheAsj68nXBBry5h8j8hVx/qzWZdvjitlmt7/RaSJ/HQypu1s5Y4r7NNkz6quw9tR07IjOM/Jj2ICAnQTTbChgMzZHLWkbyytzEFD0wNFI1eofk",
               -2110942597
            )
         );
      this.measuredDelayProp = this.configuration
         .get(
            S.d("iLcYG31UqOWd3kDaPsNV6joGxvrmXJrSweOKd7MYyGURIc0c", -81099497),
            S.d("/Qa1hfbXsQbA6+2iMW21qjWVJ3GRlQ==", -377876867),
            0,
            S.d(
               "DHZdYoFNY7bFvjaPcBdAWvMZZa9kpzCSzLq0ouFv030MixWI/BYRv74AoHhkX46W3aa3xhJzkQMOIXjfYczhRICeXXiBQ+f0ooWBM/1BiPVDp2mbzBC4nkLCv9zTgoLT3XvuYkvr",
               -1599321544
            )
         );
      this.measuredSpawnOffsetProp = this.configuration
         .get(
            S.d("UXKlTQ0KI3eNL69E8l43WP3U7m4MekUKU9I/JsNhz7c8BRW5", -107619279),
            S.d("DnT1BkTaIRe4eyA5+GMcrlrWftoY7/47", -1730162633),
            new double[0],
            S.d(
               "6unJyM7HSftwXlsVW9J4VLDpLK7blmQj9wpqTyrIOB8lltpLcGbsHQ6H8wFBPnykkFQ+PMXYiVUFRSoA/Uiy4dEJ6/Z1d4P4ydengGc8nTVQkpGcdBvk3TwaOyyzHSp4WpA=",
               -1253033372
            )
         );
      this.measuredServerProp = this.configuration
         .get(
            S.d("8B3NQ8Hxcm04jcYLp5wrn37xfDLAQEwaMTgIEiGbBQtLWU9w", -1313256887),
            S.d("d+nRQGUbOVnPONAU", 1085372697),
            "",
            S.d("VFl+rRapnjyR9TvR7fw1z3w7mV3Geem5dFx2WNfED9ph8EhSfVaLaPXWpcbv2h3ah+2yqJKDIzmaE942gqt9iRd3wj6wMZmpm2HNcyc64AkVrBhj7cocug==", -137858083)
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
