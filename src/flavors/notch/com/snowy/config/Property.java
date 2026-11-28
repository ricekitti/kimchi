package com.snowy.config;

import com.snowy.auth.S;
import java.util.Arrays;

public final class Property {
   private final String name;
   private Property.Type type;
   private String value;
   private String[] values;
   private final boolean list;
   private String defaultValue;
   private String[] defaultValues;
   private String minValue;
   private String maxValue;
   private String[] validValues;
   private boolean changed;
   private volatile Property.Parsed parsed;
   public static volatile int edits;
   public String comment;
   public boolean global;

   private Property.Parsed parsed() {
      String var1 = this.value;
      Property.Parsed var2 = this.parsed;
      if (var2 == null || var2.from != var1) {
         var2 = var1 == null ? null : new Property.Parsed(var1);
         this.parsed = var2;
      }

      return var2;
   }

   public static Property alwaysOff(String var0) {
      return new Property(var0, S.d("PkwNFZu9e+0pKQ==", 1106449449), Property.Type.BOOLEAN);
   }

   Property(String var1, String var2, Property.Type var3) {
      this.name = var1;
      this.type = var3;
      this.value = var2;
      this.list = false;
   }

   Property(String var1, String[] var2, Property.Type var3) {
      this.name = var1;
      this.type = var3;
      this.values = var2 == null ? new String[0] : (String[])var2.clone();
      this.list = true;
   }

   public String getName() {
      return this.name;
   }

   public Property.Type getType() {
      return this.type;
   }

   void setType(Property.Type var1) {
      this.type = var1;
   }

   public boolean isList() {
      return this.list;
   }

   public boolean hasChanged() {
      return this.changed;
   }

   public void resetChangedState() {
      this.changed = false;
   }

   public String getMinValue() {
      return this.minValue;
   }

   public String getMaxValue() {
      return this.maxValue;
   }

   public Property setMinValue(int var1) {
      this.minValue = Integer.toString(var1);
      return this;
   }

   public Property setMaxValue(int var1) {
      this.maxValue = Integer.toString(var1);
      return this;
   }

   public Property setMinValue(double var1) {
      this.minValue = Double.toString(var1);
      return this;
   }

   public Property setMaxValue(double var1) {
      this.maxValue = Double.toString(var1);
      return this;
   }

   public String[] getValidValues() {
      return this.validValues;
   }

   public Property setValidValues(String[] var1) {
      this.validValues = var1;
      return this;
   }

   public String getDefault() {
      return this.defaultValue;
   }

   public String[] getDefaults() {
      return this.defaultValues == null ? new String[0] : (String[])this.defaultValues.clone();
   }

   Property setDefaultValue(String var1) {
      this.defaultValue = var1;
      return this;
   }

   Property setDefaultValues(String[] var1) {
      this.defaultValues = var1 == null ? null : (String[])var1.clone();
      return this;
   }

   public String getString() {
      return this.value;
   }

   public int getInt() {
      Property.Parsed var1 = this.parsed();
      return var1 != null && var1.whole != null ? var1.whole : parseInt(this.defaultValue, 0);
   }

   public int getInt(int var1) {
      Property.Parsed var2 = this.parsed();
      return var2 != null && var2.whole != null ? var2.whole : var1;
   }

   public double getDouble() {
      Property.Parsed var1 = this.parsed();
      return var1 != null && var1.number != null ? var1.number : parseDouble(this.defaultValue, 0.0);
   }

   public double getDouble(double var1) {
      Property.Parsed var3 = this.parsed();
      return var3 != null && var3.number != null ? var3.number : var1;
   }

   public boolean getBoolean() {
      Property.Parsed var1 = this.parsed();
      return var1 != null && var1.bool >= 0 ? var1.bool == 1 : Boolean.parseBoolean(this.defaultValue);
   }

   public boolean getBoolean(boolean var1) {
      Property.Parsed var2 = this.parsed();
      return var2 != null && var2.bool >= 0 ? var2.bool == 1 : var1;
   }

   public String[] getStringList() {
      return this.values == null ? new String[0] : (String[])this.values.clone();
   }

   public double[] getDoubleList() {
      String[] var1 = this.getStringList();
      double[] var2 = new double[var1.length];
      int var3 = 0;

      for (String var7 : var1) {
         try {
            var2[var3] = Double.parseDouble(var7.trim());
            var3++;
         } catch (NumberFormatException var9) {
         }
      }

      return Arrays.copyOf(var2, var3);
   }

   public int[] getIntList() {
      String[] var1 = this.getStringList();
      int[] var2 = new int[var1.length];
      int var3 = 0;

      for (String var7 : var1) {
         try {
            var2[var3] = Integer.parseInt(var7.trim());
            var3++;
         } catch (NumberFormatException var9) {
         }
      }

      return Arrays.copyOf(var2, var3);
   }

   public boolean isIntValue() {
      try {
         Integer.parseInt(this.value);
         return true;
      } catch (RuntimeException var2) {
         return false;
      }
   }

   public boolean isDoubleValue() {
      try {
         Double.parseDouble(this.value);
         return true;
      } catch (RuntimeException var2) {
         return false;
      }
   }

   public boolean isBooleanValue() {
      return S.d("oZClirTMZGY=", -1198037273).equalsIgnoreCase(this.value) || S.d("btS1A5ocuu2i3A==", 372816886).equalsIgnoreCase(this.value);
   }

   public void set(String var1) {
      if (var1 == null ? this.value != null : !var1.equals(this.value)) {
         this.changed = true;
      }

      this.value = var1;
      edits++;
   }

   public void set(boolean var1) {
      this.set(Boolean.toString(var1));
   }

   public void set(int var1) {
      this.set(Integer.toString(var1));
   }

   public void set(double var1) {
      this.set(Double.toString(var1));
   }

   public void set(String[] var1) {
      String[] var2 = var1 == null ? new String[0] : (String[])var1.clone();
      if (!Arrays.equals(this.values, var2)) {
         this.changed = true;
      }

      this.values = var2;
   }

   public void set(double[] var1) {
      String[] var2 = new String[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = Double.toString(var1[var3]);
      }

      this.set(var2);
   }

   public void set(int[] var1) {
      String[] var2 = new String[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = Integer.toString(var1[var3]);
      }

      this.set(var2);
   }

   public void setValue(String var1) {
      this.set(var1);
   }

   public void setValue(boolean var1) {
      this.set(var1);
   }

   public void setValue(int var1) {
      this.set(var1);
   }

   public void setValue(double var1) {
      this.set(var1);
   }

   public void setValues(String[] var1) {
      this.set(var1);
   }

   private static int parseInt(String var0, int var1) {
      try {
         return Integer.parseInt(var0.trim());
      } catch (RuntimeException var3) {
         return var1;
      }
   }

   private static double parseDouble(String var0, double var1) {
      try {
         return Double.parseDouble(var0.trim());
      } catch (RuntimeException var4) {
         return var1;
      }
   }

   private static final class Parsed {
      final String from;
      final Double number;
      final Integer whole;
      final int bool;

      Parsed(String var1) {
         this.from = var1;
         this.bool = S.d("S5zg1ANBlCk=", 1549833284).equalsIgnoreCase(var1) ? 1 : (S.d("5fxp1RVBGYJy0g==", -1651909757).equalsIgnoreCase(var1) ? 0 : -1);
         Double var2 = null;
         Integer var3 = null;

         try {
            var2 = Double.parseDouble(var1.trim());
         } catch (RuntimeException var6) {
         }

         try {
            var3 = Integer.parseInt(var1.trim());
         } catch (RuntimeException var5) {
         }

         this.number = var2;
         this.whole = var3;
      }
   }

   public enum Type {
      STRING('S'),
      INTEGER('I'),
      BOOLEAN('B'),
      DOUBLE('D');

      private final char id;

      Type(char var3) {
         this.id = var3;
      }

      public char getID() {
         return this.id;
      }

      static Property.Type of(char var0) {
         for (Property.Type var4 : values()) {
            if (var4.id == var0) {
               return var4;
            }
         }

         return STRING;
      }
   }
}
