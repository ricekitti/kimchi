package com.snowy.config;

import com.snowy.auth.S;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public final class Configuration {
   private static final String ALLOWED = S.d("QW4Phw24", 157628982);
   private static final String NEW_LINE = System.getProperty(S.d("jACt4lJI9URJDOrezoQs7vmFWqUte5EMYXbdgA==", 1130217311));
   private final File file;
   private final Map<String, ConfigCategory> categories = new TreeMap<>();
   private boolean changed;
   private static volatile boolean frozen;

   public Configuration(File var1) {
      this.file = var1;
      this.load();
   }

   public ConfigCategory getCategory(String var1) {
      String var2 = var1.toLowerCase(Locale.ENGLISH);
      ConfigCategory var3 = this.categories.get(var2);
      if (var3 == null) {
         var3 = new ConfigCategory(var2);
         this.categories.put(var2, var3);
         this.changed = true;
      }

      return var3;
   }

   public boolean hasCategory(String var1) {
      return this.categories.containsKey(var1.toLowerCase(Locale.ENGLISH));
   }

   public void removeCategory(ConfigCategory var1) {
      if (var1 != null && this.categories.remove(var1.getName()) != null) {
         this.changed = true;
      }
   }

   public Set<String> getCategoryNames() {
      return this.categories.keySet();
   }

   public boolean hasKey(String var1, String var2) {
      ConfigCategory var3 = this.categories.get(var1.toLowerCase(Locale.ENGLISH));
      return var3 != null && var3.containsKey(var2);
   }

   public Property get(String var1, String var2, boolean var3) {
      return this.get(var1, var2, var3, null);
   }

   public Property get(String var1, String var2, boolean var3, String var4) {
      Property var5 = this.single(var1, var2, Boolean.toString(var3), var4, Property.Type.BOOLEAN);
      if (!var5.isBooleanValue()) {
         var5.set(var3);
      }

      return var5;
   }

   public Property get(String var1, String var2, int var3) {
      return this.get(var1, var2, var3, null, Integer.MIN_VALUE, Integer.MAX_VALUE);
   }

   public Property get(String var1, String var2, int var3, String var4) {
      return this.get(var1, var2, var3, var4, Integer.MIN_VALUE, Integer.MAX_VALUE);
   }

   public Property get(String var1, String var2, int var3, String var4, int var5, int var6) {
      Property var7 = this.single(var1, var2, Integer.toString(var3), var4, Property.Type.INTEGER);
      var7.setMinValue(var5);
      var7.setMaxValue(var6);
      if (!var7.isIntValue()) {
         var7.set(var3);
      }

      return var7;
   }

   public Property get(String var1, String var2, double var3) {
      return this.get(var1, var2, var3, null, -Double.MAX_VALUE, Double.MAX_VALUE);
   }

   public Property get(String var1, String var2, double var3, String var5) {
      return this.get(var1, var2, var3, var5, -Double.MAX_VALUE, Double.MAX_VALUE);
   }

   public Property get(String var1, String var2, double var3, String var5, double var6, double var8) {
      Property var10 = this.single(var1, var2, Double.toString(var3), var5, Property.Type.DOUBLE);
      var10.setMinValue(var6);
      var10.setMaxValue(var8);
      if (!var10.isDoubleValue()) {
         var10.set(var3);
      }

      return var10;
   }

   public Property get(String var1, String var2, String var3) {
      return this.get(var1, var2, var3, null);
   }

   public Property get(String var1, String var2, String var3, String var4) {
      return this.single(var1, var2, var3, var4, Property.Type.STRING);
   }

   public Property get(String var1, String var2, String var3, String var4, String[] var5) {
      Property var6 = this.single(var1, var2, var3, var4, Property.Type.STRING);
      var6.setValidValues(var5);
      return var6;
   }

   public Property get(String var1, String var2, String[] var3) {
      return this.get(var1, var2, var3, null);
   }

   public Property get(String var1, String var2, String[] var3, String var4) {
      return this.list(var1, var2, var3, var4, Property.Type.STRING);
   }

   public Property get(String var1, String var2, double[] var3, String var4) {
      String[] var5 = new String[var3.length];

      for (int var6 = 0; var6 < var3.length; var6++) {
         var5[var6] = Double.toString(var3[var6]);
      }

      return this.list(var1, var2, var5, var4, Property.Type.DOUBLE);
   }

   public Property get(String var1, String var2, int[] var3, String var4) {
      String[] var5 = new String[var3.length];

      for (int var6 = 0; var6 < var3.length; var6++) {
         var5[var6] = Integer.toString(var3[var6]);
      }

      return this.list(var1, var2, var5, var4, Property.Type.INTEGER);
   }

   private Property single(String var1, String var2, String var3, String var4, Property.Type var5) {
      ConfigCategory var6 = this.getCategory(var1);
      Property var7 = var6.get(var2);
      if (var7 != null && !var7.isList()) {
         var7.setType(var5);
      } else {
         var7 = new Property(var2, var3, var5);
         var6.put(var2, var7);
      }

      var7.setDefaultValue(var3);
      var7.comment = var4;
      return var7;
   }

   private Property list(String var1, String var2, String[] var3, String var4, Property.Type var5) {
      ConfigCategory var6 = this.getCategory(var1);
      Property var7 = var6.get(var2);
      if (var7 != null && var7.isList()) {
         var7.setType(var5);
      } else {
         var7 = new Property(var2, var3, var5);
         var6.put(var2, var7);
      }

      var7.setDefaultValues(var3);
      var7.comment = var4;
      return var7;
   }

   public boolean hasChanged() {
      if (this.changed) {
         return true;
      }

      for (ConfigCategory var2 : this.categories.values()) {
         if (var2.hasChanged()) {
            return true;
         }
      }

      return false;
   }

   private void resetChangedState() {
      this.changed = false;

      for (ConfigCategory var2 : this.categories.values()) {
         var2.resetChangedState();
      }
   }

   public void load() {
      this.categories.clear();
      if (this.file.isFile()) {
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(new FileInputStream(this.file), StandardCharsets.UTF_8))) {
            ConfigCategory var3 = null;
            String var4 = null;
            Property.Type var5 = null;
            ArrayList var6 = null;

            String var7;
            while ((var7 = var1.readLine()) != null) {
               String var8 = var7.trim();
               if (var6 != null) {
                  if (var8.equals(S.d("R3w=", -951128256))) {
                     var3.put(var4, new Property(var4, var6.toArray(new String[0]), var5));
                     var6 = null;
                  } else if (!var8.isEmpty()) {
                     var6.add(var8);
                  }
               } else if (!var8.isEmpty() && !var8.startsWith(S.d("2kQ=", 2007967827)) && !var8.startsWith(S.d("Q1s=", -356361961))) {
                  if (var8.endsWith(S.d("/ZQ=", -2054203592))) {
                     String var9 = unquote(var8.substring(0, var8.length() - 1).trim());
                     var3 = this.categories.get(var9);
                     if (var3 == null) {
                        var3 = new ConfigCategory(var9);
                        this.categories.put(var9, var3);
                     }
                  } else if (var8.equals(S.d("id0=", -656994696))) {
                     var3 = null;
                  } else if (var3 != null && var8.length() >= 3 && var8.charAt(1) == ':') {
                     Property.Type var25 = Property.Type.of(var8.charAt(0));
                     String var10 = var8.substring(2);
                     if (var10.endsWith(S.d("mfI=", 1696780398)) && !var10.contains(S.d("8uQ=", 374733771))) {
                        var4 = unquote(var10.substring(0, var10.length() - 1).trim());
                        var5 = var25;
                        var6 = new ArrayList();
                     } else {
                        int var11 = nameEnd(var10);
                        if (var11 >= 0) {
                           String var12 = unquote(var10.substring(0, var11).trim());
                           String var13 = var7.substring(var7.indexOf(var10) + var11 + 1);
                           var3.put(var12, new Property(var12, var13, var25));
                        }
                     }
                  }
               }
            }
         } catch (IOException var24) {
            var24.printStackTrace();
         }

         this.resetChangedState();
      }
   }

   private static int nameEnd(String var0) {
      boolean var1 = false;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '"') {
            var1 = !var1;
         } else if (var3 == '=' && !var1) {
            return var2;
         }
      }

      return -1;
   }

   private static String unquote(String var0) {
      return var0.length() >= 2 && var0.startsWith(S.d("S9M=", 1945900561)) && var0.endsWith(S.d("9TE=", -683209368))
         ? var0.substring(1, var0.length() - 1)
         : var0;
   }

   private static String quote(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if (!Character.isLetterOrDigit(var2) && S.d("u20AWlsP", 772260832).indexOf(var2) < 0) {
            return '"' + var0 + '"';
         }
      }

      return var0;
   }

   public static void freeze(boolean var0) {
      frozen = var0;
   }

   public void save() {
      if (!frozen) {
         try {
            if (this.file.getParentFile() != null) {
               this.file.getParentFile().mkdirs();
            }

            try (BufferedWriter var1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.file), StandardCharsets.UTF_8))) {
               var1.write(S.d("hHKfHovNpU/XyBss8KRlJ1MARgglsfWHGEMPhe9qdZoxz/oOjBwcYg==", 1276780051) + NEW_LINE + NEW_LINE);

               for (ConfigCategory var4 : this.categories.values()) {
                  write(var1, var4);
               }
            }

            this.resetChangedState();
         } catch (IOException var15) {
            var15.printStackTrace();
         }
      }
   }

   private static void write(BufferedWriter var0, ConfigCategory var1) throws IOException {
      var0.write(quote(var1.getName()) + S.d("ttRcmw==", 1058725574) + NEW_LINE);
      List var2 = var1.getOrderedValues();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         Property var4 = (Property)var2.get(var3);
         if (var4.comment != null && !var4.comment.isEmpty()) {
            if (var3 != 0) {
               var0.write(NEW_LINE);
            }

            for (String var8 : var4.comment.split(S.d("IzlWgM20", -757233887))) {
               var0.write(S.d("T5drXfn9P0vIMszC", -2091331750) + var8 + NEW_LINE);
            }
         }

         String var11 = quote(var4.getName());
         char var12 = (var4.getType() == null ? Property.Type.STRING : var4.getType()).getID();
         if (!var4.isList()) {
            var0.write(
               S.d("XwSDYfCMdyA=", 1460097427)
                  + var12
                  + S.d("OtM=", -2103743458)
                  + var11
                  + S.d("RAM=", -2147244910)
                  + (var4.getString() == null ? "" : var4.getString())
                  + NEW_LINE
            );
         } else {
            var0.write(S.d("8Yp1rT0bHEE=", -1380149019) + var12 + S.d("egI=", -895742760) + var11 + S.d("hO8G1g==", 1164936803) + NEW_LINE);

            for (String var10 : var4.getStringList()) {
               var0.write(S.d("bBU0XJhBheDJ8eFUDL97zg==", -977400476) + var10 + NEW_LINE);
            }

            var0.write(S.d("/OI+QuL8havl8mS8", -1986802341) + NEW_LINE);
         }
      }

      var0.write(S.d("oWc=", -1644144422) + NEW_LINE + NEW_LINE + NEW_LINE);
   }
}
