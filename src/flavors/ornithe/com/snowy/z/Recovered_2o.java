package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;

public final class Recovered_2o {
   public static final String CAT_GENERAL = S.d("Hzbdx5ivi5YnBmOHlfhImLpJ6sED+nW++9zmT7uZZWRoFg==", -1436165226);
   public static final String CAT_TIMING = S.d("xkL3vEh3WbFPB6vaZeN9LFWRWP9SNdwb7mxJN4xptpw=", -90809807);
   public static final String CAT_MEASURED = S.d("D7IhmgQtMHIyB9lgUG3SxJ9n+uFTq9qg0W589onXuFRfazta", -726556669);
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
            S.d("4MzkotSBkNfEuajNSdLhyw2PrQ7FLa9jpFlI1vZwrYKFgw==", 915941008),
            S.d("+6AzM/CAFDnO2SQgfVg=", 155627098),
            true,
            S.d("EYBDTBW+ApjJbBpfGQ6LxmWtlTea1if0ci1zzjsTXr/usptU+TbVRvKzkmFUBcxssLnikVslc/HCDi09A6zGYHf6090svCzOM2zKQ2ujFByaNqaC/b2x+g==", -1009668150)
         );
      this.ignoreTeammatesProp = this.configuration
         .get(
            S.d("zOYj0FoJhmn+1WpVAuYRLaFa2lAtuim0R1JNmLNjU0XYlw==", -603473470),
            S.d("rs9OOXxL6FlRWyNT/7a9UwgJ51MY3PdHUJsP1xM1XVc=", -992559442),
            true,
            S.d("7VwiZn6r0b3Nh2jxFjs+VMicFY/FPfK+n6KShclDAtwX/JG/xQI+6sW+bdh6vHfb21Coq1TJ0DADFEJBiEWVhfSI", -1697368476)
         );
      this.chatAlertsProp = this.configuration
         .get(
            S.d("SB31B3HVpMnnq3XdUsZyXcrmXuWozfLxzy4yQGNQ980eGg==", 149714226),
            S.d("OxgeiJiuNFGU4wl5cOS3STn0E9k9RA==", 778003830),
            true,
            S.d(
               "bLMmIOCEVfXJPeaZrYji2HW8tNZRY/pXTNBdNtiO9CypSx4LSkRc5ZkrbuI3g6hCaqRzlXP91hoO+Jp2S9TrClaLnLyQ5tMt+oNyLB2dg8fd08+Qxq6MUy4AQ8YLDP6I8i8jjBasJdt1Aa5mizhVgO4OpEmkKojUbEE=",
               1126388779
            )
         );
      this.configuration
         .getCategory(S.d("C3Ad6eFFCkEOz++BkPjgCEv6hdZM3vdfBQyYpF7lO2iF4w==", -1139913241))
         .remove(S.d("D3YkR2faQJRQMB9q6eXSYE2MaUnQ19vycsI=", -506203073));
      this.debugProp = Property.alwaysOff(S.d("DTv6nP219T8Df3NYu6P+mcPsESJCf5Vx9Zo=", 1502928352));
      this.fireSameTickProp = this.configuration
         .get(
            S.d("nHGQIAI+sMyhRpJ6B/gdDbFfBsq3/a0svjbB0Smsbbfawg==", -136550891),
            S.d("PisZ941w4zd7dKncUtadhKzUtC2ARG2D0L6Kgw==", -60590724),
            true,
            S.d(
               "fX7dWA2Qr/7GI9YsADH7pK0vIoYBink7taG5blarWfkSMxASOKLVlI4FZz3IXr2pkPyAjXj4M0ajJAxbg8pd3mLMkfk5ML6zh4gqrepLUlFDvKOmQTPBaixNTRj8AWDhzSODDWsVnMalDG7h3vwo7Yk1t622Mjpt5HLWqrm3ju5YKOBOJO+y8YohUZuTGDvmX0lhLOMdDiN9uX1TYnT4gmrM4B84eeq6LajIVQty",
               -1110809890
            )
         );
      this.selfProp = this.configuration
         .get(
            S.d("anLXhbwxof3FydCZswpi5mUOoOPXN5RUTmgZwRf7Hp9WSw==", 327962844),
            S.d("pn78u1XT8yU=", -72696146),
            false,
            S.d(
               "LpYCZPai2hHvCMfHa7T8BIZUZHuOmn1cdQ9ZIgHj1BZLtWM/SzaF8xzZI7rB/37NRPxcw30za3TqZenDBPrthV11BSRJliN9rAOgdvtvwwfS8gyqjo6CR7Yote9/Wru95qGIBJ6WdKt1H82Gh9CrhApSOr2gAD71zkdfNnyzQksjab9xoUt1IOocRyz43taM8NR7iin6NCXMWOgiUhMmCcmFQQ/GHmj8wZseSlI9V7h0yk+vD8XPxKnHYSYEuk65Omg6d4Ytz36RX/4e8q/R5Q==",
               -1670608187
            )
         );
      this.configuration
         .getCategory(S.d("c8fRg6HBJouyb+PRGlvA0Qic1kWvXbGccikXOTHnkTI=", 1385345091))
         .remove(S.d("4fkG/UuMhEvPVFnmdLTOs8Kc5A74Uu4DHrcXjg==", 828671585));
      this.configuration.getCategory(S.d("Kxx6IglccN2OxrhkOIJW9qUVIcePOWxlr1qQoqQ6z/w=", 169348648)).remove(S.d("ruOXnB0kfdqUflIcH8n3JJ3nF14=", 1372112356));
      this.fireWindowProp = this.prop(
         S.d("w07kBKsWaZ7rK0IrIsUENLycBI0WO9Q/6POOVciRD+E=", -440293550),
         S.d("QgvELpEY+UwjLel4MPbgrDuHIsGDwQ==", 806903066),
         1.0,
         0.0,
         6.0,
         S.d(
            "FTg88lu0dRZb/vJBIHnJCssm5Kmpa4/A6/s54mDlzNW6RVHXuUUmB1u6zXjg1Pmfw3n4WcyRb2OcRCmL/v+P0CWVVJDIiuqYJXsXvCjs4hziHE/KAn7RvdOK+7ewF6S9bD8jBpVy0hgSyP5B+94zDDfN55d1tXkyHRpuHdvlimcfk0kh9ocKf5xz",
            -189928016
         )
      );
      this.rangeLeadProp = this.prop(
         S.d("LaahPBb1eRjYO+03y9KvBzbcrb2WrAAQalG4WRpgUH0=", 1740085808),
         S.d("B8td9J7sPDtUR4BmU5wnUqYUODxFLMBz", -1407954112),
         3.0,
         0.0,
         20.0,
         S.d(
            "B1Cb6pp8/wH+iE5JNH8IR/tzaLGsnWGYWQQs1o/71/xhZcjfdXiPj/oK5Npy3c8j3ESSW4xxUk1HACKImaBGIG1MYeJD1bpoQmCHMDXvUMT5eD5KOEaeMmURnRJTOC77dTSBM2yG3Viq3wFyI0j3SZ9FOPceBC4wjT6TFSWaLDpQWmoO+c6HwdX0ODgKOE/o+lss7dWGgw4nFBsgh1ypSQ==",
            1776483382
         )
      );
      this.measuredTableProp = this.configuration
         .get(
            S.d("N+f97t6DJPCpup+GRWhzT5oBXGdC3gKGxQMTdhmGq5GsUDgN", 718507693),
            S.d("gG4iDcoVn4WrdTcP3j8fyFG9rEdBZH5Y", 1319333414),
            new double[0],
            S.d(
               "jBJHOagn9QYSyFBdJ3NeJrV8XOPcelb4YLBI3rffoWzhxu0Q7lPEX2X5V3+PexTATeI9tK5aGP2DgGDc1ivYPy4CoZgohVjr+laenFUSRFWWZT6vVU4F6lO/tThiKGvXV+Nu+M59TWGBdYPC",
               -1246393734
            )
         );
      this.measuredDelayProp = this.configuration
         .get(
            S.d("R7nD6fhSehYDWGCApKwREwl3O2zLIo9X22JcJeuPmGXEJ/Qg", -321597829),
            S.d("R1EyM2JrHLXxXSjnbDSHTtlPGA+Ztw==", -1086285239),
            0,
            S.d(
               "AsoOWUT1rYGboEfZF8FBlKO+AK1TZTkRkoNJgLHFXtWsaBJydry3AyLmON5m1sB5sbQ2mss67tRN5z0SNqj7Rme5+KXWzqJQHTZ4YRyvRo0CUQA/uFnKxIOzxsZy7O4JyASfJzX+",
               -1467261283
            )
         );
      this.measuredSpawnOffsetProp = this.configuration
         .get(
            S.d("o5Se8Idt3KW7uZA6VQqi4oOjAslQls6u/1o9IoxCSwLVeX/8", 1217840069),
            S.d("8MEbaX6k4sE3hxPjSRF/T6aoa2CUY1LE", 2002033313),
            new double[0],
            S.d(
               "8VtcDvy+7EdNjT6zP/h07DuEpckKe7hLj53m0rRlbdqC+gl0oQMfMyCEOm7l89hlzxQR0ckKW+NoD2MAupV8kVuaZmsa36SxHSXRC8ynfcLszi0q+vCzkJVQBpBa10vjM38=",
               742393135
            )
         );
      this.measuredServerProp = this.configuration
         .get(
            S.d("ZW4A4mYf4V5qVfgOsvgW3BsG8tW/36ZDrFRFEbWKUAXTptOs", 342458685),
            S.d("4LgoHTcuOPSrhGVr", 899586470),
            "",
            S.d("3OH4o5CDBEJArah8EZETPcG4H4eIr8tTWU5jR/QLsdqXlvApHsfSHQ4at5qOCnhTUkJ2gbhSSHbUIiVmIBcEUFfzf5NBqXT4jEzrucGvsFtEmk0d4laRIw==", 1596542173)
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
