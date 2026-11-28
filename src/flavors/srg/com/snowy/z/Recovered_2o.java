package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_2o {
   public static final String CAT_GENERAL = S.d("E1wQBbH9ZQ+ZZOP1hZsWuWzo6eD+h4c2Y0vgqGBwGHZ0BA==", -2039334761);
   public static final String CAT_TIMING = S.d("5IXP8PO7ER6jCJdNo4srGwN+9CsS6kih3BwrmA6mnk4=", 1623564977);
   public static final String CAT_MEASURED = S.d("LCXkGazT1/L6CsSIpOdfXsvNm825pBT8lvXyD5iTKt5W5n8s", 1897260521);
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
            S.d("M7SeR1QAMlq/B7M0z8UeezD+iD5V9BkHtYCzVyuVvFdovg==", 345697682),
            S.d("XdS2FHNOH/Ay9gzoxik=", -1168182499),
            true,
            S.d("XBlyI1abbBDA6Y2nK4rlV2o7tmsB51V2/3LfNHc6N6TnvBUsOuFFFcoFw9cEFBdKKMEYEvVeyHQjHXB/zp+2Fxa/MtPd+DgyzAUVcJqzKf48uBj3OrR/LQ==", 648274908)
         );
      this.ignoreTeammatesProp = this.configuration
         .get(
            S.d("HGcpGmLh1E03T0Pftjg8ytYdZizRCeHP+smqimK4HYrKYw==", 646171230),
            S.d("4o8Nn+UyqMhKRqOpIEeUsbAtGJRldAY2BFwSeKpRqbw=", -155782906),
            true,
            S.d("tfuT7LT1g1mMnUYj1vWFMXFO7jhvp0KZgZwoO1W4r/gTTOE64yRolcFVBBgvl0O47FkbAJS5ofl0phlUqGb99bBZ", 1337863875)
         );
      this.chatAlertsProp = this.configuration
         .get(
            S.d("9qy5eVkhocCSg/muU9xdfnXFWnndS2hys0WW3AMycj/fMw==", -567084453),
            S.d("a9Tk73edlZtNuh6ZSzMASAw3nsBw2w==", 265420869),
            true,
            S.d(
               "CW3Ycxjer7PsIHQtrZYfDPJAQQjHb4MS++/QGeOTkD9PzOLiJ3PLvIr3VBQc38w5pHuR1gmxJXCMwx1QW0019CrBMRocQkZfpDg/U8Eua9lAolx8u5tUhz12/wUcckWyVlBm8kGyszROrj9RC0cnM6ZqoYoIC4WFDcw=",
               1772872836
            )
         );
      this.configuration
         .getCategory(S.d("3NFFi6y/lgKKbeDDqaCFwR6OI9bxKXuT46LLjDeoovsRuA==", -1314520708))
         .remove(S.d("fSOn6quurc8/szybP1pPV9+SfsBTopEEVlM=", -1770160672));
      this.debugProp = Property.alwaysOff(S.d("QVYsi2vUvcgylmpU5t4etFnzJDLeorxyxRc=", 180200841));
      this.fireSameTickProp = this.configuration
         .get(
            S.d("aJkMuwJ4BkPCDMDZ/YNjNZR3BNIGz1t9Omwcfrmlb/pU1w==", -1219420789),
            S.d("lB8mEFniJ7yLxxdOXVd+OPSCYV6099gNfs513A==", -769286155),
            true,
            S.d(
               "cSVRUEJwbKRZvvIo97uDGeUHIOn28UclV/PzHDalMKnTToRW1q7aCXrlc+aiS2QxU1WEJvfrOYFsck9TJVUYpfInYU3Da6StnsWJ8Q081WVcq6iebjJhCj9eOMZNi0kbAoMjG2az8Z8BhscBCrKNDc7vyySf+V2QCHdZdrQBIBRYAQKtnmRWj7PXrUrGGeThB6ngDQiLUXWDb6N6URvoQeg6Xb+T1QPifgbJf5kt",
               -526518869
            )
         );
      this.selfProp = this.configuration
         .get(
            S.d("IHqAPkEfPVSnaqGRS95F+1fVYuPu73vThRfkfpIHlFBfGA==", -1494903799),
            S.d("1i0YKrPxhAY=", 408820741),
            false,
            S.d(
               "Vdn3hR9xiZbSSWf3+liKZplZpcDjIraZ+/1EtZvywU0SdrVYFr6MY9wmgtPbOzP03850xBtaLHtNWEeBnfA2KOhA/jwBWzeWqrtyt+XCrNt76WNi4/GgsCE/gg4w/3Tm8mSO+tZEj9YQTi2/ROBJLB84VYRY55C62S972rD60kV4cI7FeYCADJ3C/ujq0c3jWyh0kwwrfRHINE2WB0fGT3K0mMG/7k9q8xoUp5xdfRBep78/GUUEpBrEvGrZ6Q9GZWrZ5dEW74blVWScQ2DbHg==",
               -98135950
            )
         );
      this.configuration
         .getCategory(S.d("dXMxyYyEU05vfuN03YCsYTIZ3bQegMsfVUUthYNclfQ=", 249596387))
         .remove(S.d("w2u64GCNwRZkqrPR5+A9LYOqA5rtcgd+DTYCcw==", -1940126421));
      this.configuration.getCategory(S.d("LC3yRmqMdiu4a2O5g6YYOZdfOmNlqRSfQMQ6JlLvuZ0=", 780557519)).remove(S.d("rpuLDGukaAXn2Antjws8hl8YuYc=", 1343743234));
      this.fireWindowProp = this.prop(
         S.d("kr+VIRKM2WTJ6ENSXKGSmEEIx0XnSOR9Cik6yUNjQhU=", 568689594),
         S.d("hwXZ7tQ6b6SQ2YRbixsBs+Svm9hVRw==", -878216908),
         1.0,
         0.0,
         6.0,
         S.d(
            "fVgCMdUiX5jh7vIv6aU3V9TFhTPyPolq6NidCTo9EWC7PTFmdz8MlVz43pGENg8chF6PrvolHXBVp1KkUrQrTzgkd9u864weCqYtDackO0N50fi0yrlYy+Ywhk0vRcLXdEuz5aYp9wp55l1M9QTNQukKOxYnBUiF457P9sCgirIRSPiRUWCjWIHp",
            -31371143
         )
      );
      this.rangeLeadProp = this.prop(
         S.d("++/zOka543HDR/0qGlR69et/QBuaw49rAGzQ6p3P73U=", -2133433100),
         S.d("PWjviZUeADz/eGeAYotsH4jjYtn9gQn/", 396962765),
         3.0,
         0.0,
         20.0,
         S.d(
            "EVuv5sZNIyHYG8UU472MFWN+yH+puYKSYb56woK1elRG1mSa3m8cBKEU2nHGJwW2UDoLJhY7cnp0OwjycVEUsIN6lPF6rBAyh/be8YkhhBJvV1Y/puV/vCST3sw8uCFPcEhoIiCcb43K4B4nYRN3be5xCZn8FQzfTPwjpUPmWAD6ENI04CYQbzmZIsfY7HRXE3e3+3GrXgVdntoEMbLUcw==",
            1377451993
         )
      );
      this.measuredTableProp = this.configuration
         .get(
            S.d("yxqLgHLELSv/iqnK7l2EB8/0B7gKy6l0Vumq1Snv0vrkpqXD", 1553234506),
            S.d("0FFcvdurlXFANlAf1Bm0QEWS3gLsabnl", 711547273),
            new double[0],
            S.d(
               "bqxMz5rGzYGyaWHR6yf/jFXBPmQ0QIEYGVNRzqh+wjrLqmq7q6yFI0JDveOgbZNtHJQUI7FBmzVIZ+ooJU2vriUdCZczBBiKGsgCIJEIOlak1aLzoBMyXtPy45dqeeIdsS1G5xkB28C6yhG6",
               -876565808
            )
         );
      this.measuredDelayProp = this.configuration
         .get(
            S.d("4m//alwsLTV7MKFqeAkOlkGCxyxeg1hZJDXiV4BpJu0VDjMy", 1690400278),
            S.d("m58Zmc20h08TuYqEincIOjHdvZ1S2A==", -678298746),
            0,
            S.d(
               "CyyKn/QF5EEtNF8hL3mBSC9kVFQbjz73RgCWkOatOzNG9Z3l5OpAAy8Tfsj8BdlfCkJwAammu0TMjNP1CMqm1uNn9kulNxF33ACBdU8+Ew5QQ4icanVzDr8QgjE0vA+4HeNnI8Yc",
               -579669526
            )
         );
      this.measuredSpawnOffsetProp = this.configuration
         .get(
            S.d("BPkrAFcc2Snmu4aTuxfSeEEAssyaRbGwgliXK/aLzPM74xfp", 1257361514),
            S.d("pGPiaqo+BzOJj8QUSeaB7hHKvsoHEphi", -1494905539),
            new double[0],
            S.d(
               "G3tSuPPvUtBJUN5yhgGF+xT7Izs5HZXZEGAe2jk64DQFEfYrX5/OvKptOKPFtyHaRaxC8zWKrdVvZ8rsQN6SqeJlPjvDlQWhefAYX95glnfOeE3uBjGzasMPZkGIShCq54E=",
               -778170638
            )
         );
      this.measuredServerProp = this.configuration
         .get(
            S.d("mztL8sGvBI6KHd66qFtD8KhD4dUd8dnBhe4tO6A13cV/q/do", -2068942244),
            S.d("iKKeAvX3RarA4FX+", -565844899),
            "",
            S.d("RPKirGBJzg/rJ6gR4hJ9gY/5vsNIDAa24gpmZVltZjqga1+xazyvcwB3Y+JFhHkoi2GhoyDf0WvDAoKcf++wqMJzKwtFmH94lsIwDnriYPAjoAaevCRFmg==", -1104957615)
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
