package com.snowy.config;

import com.snowy.auth.S;
import com.snowy.gui.ConfigPrompts;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public final class Profiles {
   public static final String CAT = S.d("TIkfh6SWLRRDRGmOPbA=", 787908468);
   public static final String CAT_KEYS = S.d("1HFadZb/7Nzy3BQEC9JGPL5+NDg=", 492994163);
   private static final Pattern NAME = Pattern.compile(S.d("1mg6yOCdJCmlbjBLf0YD/Wjbk4o5FdTM6rPy2oXArhooAteYWGPFOmi+", -50078973));
   private static final Set<String> SKIPPED = new HashSet<>(
      Arrays.asList(
         S.d("biYLTMFS8G/f67z2ORV3tv4XzVhZujst", -1219893561), S.d("pmVXq6nXuG8ATsDDC44=", -149291529), S.d("HyGZW1Fya9eqNNfMW70Sq84PoKg=", 947284574)
      )
   );
   private final Configuration configuration;
   private final File dir;
   private final Property name;
   private final Property defaultConfig;
   private final Map<String, Property> renames = new HashMap<>();
   private final List<Runnable> loaded = new ArrayList<>();
   private String lastLoaded;
   private List<String> listed;
   private long listedStamp;

   public Profiles(Configuration var1, File var2) {
      this.configuration = var1;
      this.dir = var2;
      this.installBundled("hvh");
      this.installBundled("closet");
      var1.getCategory(S.d("X9rTGItBVzN68fBFpl8=", -139912762)).remove(S.d("EJ0acRCkDelnB4a1UErHYEUDTqrfXytAjA8=", 1532578148));
      this.name = var1.get(
         S.d("AFkAhyaUX8agmBADijE=", -1352095700),
         S.d("D0z5GLwKWgIV3mf8dNigoGjT5IZcsg==", -580950928),
         "",
         S.d("1sMiTHlIu6PWc+QVtqmQbPVlZbz2bT5N2Fa28/Oj7fjhLwP+KLtkEniqNvSRQLL9+1M=", 1794095302)
      );
      this.defaultConfig = var1.get(
         S.d("+wXbflWmYXzSnSrblls=", -615221460),
         S.d("nK7MxwpVoi+bpsHxr0Za/jHO6dK6JomUwFPZrA==", -1736882048),
         "",
         S.d("DgbnLaPzaDTslikj6LFqAIizjDlFt5aBEwFVuwhAtIcg49XtCWmJaNdB1CAlZCXRDVdlriidAq1CBxh54X5LarAM", 201281321)
      );

      for (String var4 : this.list()) {
         this.keyProp(var4);
      }
   }

   public Property nameProp() {
      return this.name;
   }

   private void installBundled(String name) {
      File target = new File(this.dir, name + ".cfg");
      if (target.exists()) return;
      try (InputStream source = Profiles.class.getResourceAsStream("/assets/rice/configs/" + name + ".cfg")) {
         if (source != null && (this.dir.isDirectory() || this.dir.mkdirs())) {
            Files.copy(source, target.toPath());
            this.listed = null;
         }
      } catch (Exception ignored) {
      }
   }

   public File dir() {
      return this.dir;
   }

   public List<String> list() {
      long var1 = this.dir.lastModified();
      if (this.listed != null && var1 != 0L && var1 == this.listedStamp) {
         return new ArrayList<>(this.listed);
      }

      List var3 = this.read();
      this.listed = new ArrayList<>(var3);
      this.listedStamp = var1;
      return var3;
   }

   private List<String> read() {
      ArrayList var1 = new ArrayList();
      File[] var2 = this.dir.listFiles();
      if (var2 != null) {
         for (File var6 : var2) {
            String var7 = var6.getName();
            if (var6.isFile() && var7.endsWith(S.d("+so8WBqDgHY=", -2034414125))) {
               var1.add(var7.substring(0, var7.length() - 4));
            }
         }
      }

      Collections.sort(var1, String.CASE_INSENSITIVE_ORDER);
      return var1;
   }

   public Property keyProp(String var1) {
      return this.configuration
         .get(
            S.d("5rAdsipTkq/riYpl/Yb/H9nr/4g=", -489933277),
            var1,
            0,
            S.d("plIDEXF2gtDTkKePSsXipb5ja9Sn3jwbff+gwaRMc/Hx3g==", 1037498308) + var1 + S.d("YgA=", -530295525)
         );
   }

   public Property renameProp(String var1) {
      Property var2 = this.renames.get(var1);
      if (var2 == null) {
         var2 = new Property(S.d("ZeZ8WTUF/I5Cc3dHzo22PA==", 180797304), "", Property.Type.STRING);
         var2.comment = S.d("AkDRG+cJSXXSQxc5r3lqtGvwnJeQ+jes2Y1ccWdg", -753872421)
            + var1
            + S.d("Tt1zvX+C4/90RPRmAhWYCBXt+7KpHoKEkE64nDW1X+gB8w==", -1435030031);
         this.renames.put(var1, var2);
      }

      return var2;
   }

   public boolean isDefault(String var1) {
      return var1.equals(this.defaultConfig.getString());
   }

   public void setDefault(String var1, boolean var2) {
      if (var2) {
         this.defaultConfig.set(var1);
      } else if (this.isDefault(var1)) {
         this.defaultConfig.set("");
      }

      this.configuration.save();
   }

   private static boolean usable(String var0) {
      return var0 != null && NAME.matcher(var0).matches();
   }

   private File file(String var1) {
      return new File(this.dir, var1 + S.d("y7/Djn64cB4=", 181709638));
   }

   public String create(String var1) {
      var1 = var1 == null ? null : var1.trim();
      if ("Default".equalsIgnoreCase(var1)) return "Default is built in and cannot be overwritten.";
      if (!usable(var1)) {
         return S.d(
            "AGDH+rszUXfM08u0vvD4jq051QTuKi4kc3INCyvSEOA7HxKF0wdGxEHGtX/PS4iRvzpNjr/Gue4ve1IHCG2ULF2yaQAXIwdUJKJLh9a7anMuVtw+9ydFfQDGu/lkNC+xteuxbgWdHWBo5gel9lg=",
            46625765
         );
      }

      if (this.file(var1).exists()) {
         return S.d("6SHJLMhQKdLAPB2KKlzSj8Wbr6XQmdjAbXGUyX6EzjAHBtPlFOKkK6z7F/H2eCZ2S0I=", -1647345578)
            + var1
            + S.d("Srwa8C1nt35e7+BQr+8XNxLxAgdE2sCnnehG802jdKisZcP22MUrN166NmeAkGtmSv9E3SxoDlbhaCh8wDdXK0MYEpE5OdccXHavYmsWUZPQng==", -1282529316);
      }

      String var2 = this.save(var1);
      if (var2 == null) {
         this.name.set("");
         this.keyProp(var1);
         this.configuration.save();
      }

      return var2;
   }

   public String save(String var1) {
      if ("Default".equalsIgnoreCase(var1)) return "Default is built in and cannot be overwritten.";
      if (!usable(var1)) {
         return S.d("n3v4FBYbgME6710J5to0iNnOfcfwSaagAS50upL23scak1LX", 898827977);
      }

      this.configuration.save();
      this.dir.mkdirs();
      File var2 = this.file(var1);
      if (var2.exists() && !var2.delete()) {
         return S.d("h0QAFHU+CGjtT5VxidJJkFeCF8BA2iDvFDAfJsxsAXY=", -96321808) + var2;
      }

      Configuration var3 = new Configuration(var2);

      for (String var5 : this.configuration.getCategoryNames()) {
         if (!SKIPPED.contains(var5)) {
            ConfigCategory var6 = var3.getCategory(var5);

            for (Property var8 : this.configuration.getCategory(var5).getOrderedValues()) {
               if (!var8.global) {
                  var6.put(var8.getName(), copyOf(var8));
               }
            }
         }
      }

      var3.save();
      this.listed = null;
      return null;
   }

   public String load(String var1) {
      if ("Default".equalsIgnoreCase(var1)) {
         this.resetToDefaults();
         return null;
      }
      File var2 = this.file(var1);
      if (usable(var1) && var2.isFile()) {
         Configuration var3 = new Configuration(var2);

         for (String var5 : new ArrayList<>(this.configuration.getCategoryNames())) {
            if (!SKIPPED.contains(var5)) {
               ConfigCategory var6 = this.configuration.getCategory(var5);
               ConfigCategory var7 = var3.hasCategory(var5) ? var3.getCategory(var5) : null;

               for (Property var9 : var6.getOrderedValues()) {
                  if (!var9.global) {
                     Property var10 = var7 == null ? null : var7.get(var9.getName());
                     if (var10 != null && var9.isList() == var10.isList()) {
                        if (var10.isList()) {
                           var9.set(var10.getStringList());
                        } else {
                           var9.set(var10.getString());
                        }
                     } else if (var9.isList()) {
                        var9.set(var9.getDefaults());
                     } else if (var9.getDefault() != null) {
                        var9.set(var9.getDefault());
                     }
                  }
               }
            }
         }

         this.configuration.save();
         this.lastLoaded = var1;

         for (Runnable var12 : this.loaded) {
            var12.run();
         }

         return null;
      } else {
         return S.d("M4KNvKKZSWD1UaLNMe03n7uT2GybRSHH6QAjnOoZtKa3EA==", 129978809) + var1 + S.d("A8s=", -847466784);
      }
   }

   public String lastLoaded() {
      return this.lastLoaded;
   }

   public void onLoaded(Runnable var1) {
      this.loaded.add(var1);
   }

   public String rename(String var1, String var2) {
      var2 = var2 == null ? null : var2.trim();
      if (!usable(var2)) {
         return S.d(
            "CObIuGsusi3JywmiYesqUxSzLJzx+Jzi0ceywUHQ8t23TQhiPMBsQEc8C54eDnKymw4WqMp6afHGFFcRFDv22zn0uT5bzU8pgX5LrB4G4neSteIGqvRST8E96WE08AfHPDX2H+wyQGkOLZ8zXOL8GXGmjlUrQE8cv0E=",
            -1834355269
         );
      }

      if (var2.equals(var1)) {
         return S.d("w/dSWnYxO5wmFqMqtbMIG2aa+o/yKo2jB5GhE2axGAGlchxk4na24Tc/75Ud3d63oPA=", -917197731);
      }

      if (this.file(var2).exists()) {
         return S.d("CaLFY1zgmuc6KqxZMPvzK0DJD5CrDICa8o9URDY2WUhcVRZhKrAobeLx2fC6/Anvius=", 570484543) + var2 + S.d("j4+1iV6CgvK/+ngsrsuBY8EO", -119523655);
      }

      if (this.file(var1).isFile() && this.file(var1).renameTo(this.file(var2))) {
         this.listed = null;
         Property var3 = this.configuration.getCategory(S.d("sI25UoRuf9W7xyBPP15RCqt7xIw=", -1135729296)).remove(var1);
         this.keyProp(var2).set(var3 == null ? 0 : var3.getInt(0));
         if (this.isDefault(var1)) {
            this.defaultConfig.set(var2);
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = var2;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("A8hbM2SjqjLqW7l6ClBnpzw26kbGY9Ds94nXaUNux7ND+g==", -1932299973) + var1 + S.d("6es=", -151115170);
      }
   }

   public String delete(String var1) {
      if (this.file(var1).isFile() && this.file(var1).delete()) {
         this.listed = null;
         this.configuration.getCategory(S.d("4Biuak0bfY+5W2jZ+hOOxhZhKGE=", 1397807196)).remove(var1);
         if (this.isDefault(var1)) {
            this.defaultConfig.set("");
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = null;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("7za+8teT65lNsyr/dLt1AkbcR2qzRVL/Sw1sYYDolW2KeQ==", -1695779406) + var1 + S.d("WYY=", -578880315);
      }
   }

   public void loadDefault() {
      String var1 = this.defaultConfig.getString();
      if (var1 != null && !var1.isEmpty() && this.file(var1).isFile()) {
         this.load(var1);
      } else {
         this.resetToDefaults();
      }
   }

   public void resetToDefaults() {
      for (String category : new ArrayList<>(this.configuration.getCategoryNames())) {
         if (SKIPPED.contains(category)) continue;
         for (Property property : this.configuration.getCategory(category).getOrderedValues()) {
            if (property.global) continue;
            if ("Enabled".equalsIgnoreCase(property.getName()) && property.isBooleanValue()) {
               property.set(false);
            } else if (property.isList()) {
               property.set(property.getDefaults());
            } else if (property.getDefault() != null) {
               property.set(property.getDefault());
            }
         }
      }
      this.configuration.save();
      this.lastLoaded = "Default";
      for (Runnable callback : this.loaded) callback.run();
   }

   public String onKey(int var1) {
      if (var1 == 0) {
         return null;
      }

      for (String var3 : this.list()) {
         Property var4 = this.configuration.hasKey(S.d("A5C05G/HPurfpjZfIpAYeB3sAXM=", 2050381201), var3) ? this.keyProp(var3) : null;
         if (var4 != null && var4.getInt(0) == var1) {
            ConfigPrompts.load(var3);
            return null;
         }
      }

      return null;
   }

   private static Property copyOf(Property var0) {
      Property var1 = var0.isList()
         ? new Property(var0.getName(), var0.getStringList(), var0.getType())
         : new Property(var0.getName(), var0.getString(), var0.getType());
      var1.comment = var0.comment;
      return var1;
   }
}
