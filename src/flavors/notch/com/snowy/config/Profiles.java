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
   public static final String CAT = S.d("lM5IrWBrGAl0pI8EUtc=", -1333849196);
   public static final String CAT_KEYS = S.d("X9gSF9OB1cpq7AANET0bNRji3Nc=", -1946126139);
   private static final Pattern NAME = Pattern.compile(S.d("rKJV0KoQn7A9KZUxlhCj7BaRHK2t7ArHU0PB1fPhkWCUwlJHw3o2s56y", -1317897536));
   private static final Set<String> SKIPPED = new HashSet<>(
      Arrays.asList(
         S.d("QrhB/wUq51qLpFfxkqKhZzzKcxiiVRt5", -1405792110), S.d("tFf01kaWqs+Z9nJzuRc=", -1241572578), S.d("WPmGwiBnE7D4XrYKtEiqt60kMds=", 1151960193)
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
      var1.getCategory(S.d("XGAqwCJdQG3kN/sKpbU=", -222510245)).remove(S.d("zwG4VD6tOiqRHEemxL3zTCDU7Hxs5aq8Brs=", 979160161));
      this.name = var1.get(
         S.d("JBHIgD9vj+qOWYSkjzY=", -1361466103),
         S.d("tZv+TgK2zLqoU7MOtaQQ3JxpXgTloA==", -450521027),
         "",
         S.d("ce3n+vLyGo9Md3io4w6Va6Q7ypoLDZbZvJziuJnBS/lJiMXV/TY2U8e+IK+7r6pLKXg=", 925518073)
      );
      this.defaultConfig = var1.get(
         S.d("eFpfSn1i6juhmjBJj0E=", -2006433988),
         S.d("VBTvlbz//Qgjhu8cGdWPVAxOGPgo4MXL6BYvIA==", 791757603),
         "",
         S.d("5bJWKMlJmNKFcLTRLp0/QRAjWR1B6LaeqWoC54pmXjt4L6G6U0hZADKTE0g9kUznyZMxTqoYjCVjfpTn72uJlBzW", 1446355314)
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
            if (var6.isFile() && var7.endsWith(S.d("oF4wa144mcs=", 1478283696))) {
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
            S.d("8lVP++9KyqTu968rjouX01WYN20=", -178676695),
            var1,
            0,
            S.d("Jx14smlbDokc0L+IhRuQcs4Q4UIHGhVkn/y0bh4AcDQK1g==", -546950956) + var1 + S.d("kLo=", 130127914)
         );
   }

   public Property renameProp(String var1) {
      Property var2 = this.renames.get(var1);
      if (var2 == null) {
         var2 = new Property(S.d("KY3RCh+Fofa8FaNG2mYUKw==", -1209138143), "", Property.Type.STRING);
         var2.comment = S.d("v0JR4S9euJ70lK0zkxF8f3OzQv5J0NzJ4HonShEh", -674790786)
            + var1
            + S.d("HBIaXlOqAD8fqq8StABB2FGRKoNCMbc7zwY+B1NfGixBvQ==", 1118408832);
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
      return new File(this.dir, var1 + S.d("QRSv2W6Whsk=", 1530243015));
   }

   public String create(String var1) {
      var1 = var1 == null ? null : var1.trim();
      if ("Default".equalsIgnoreCase(var1)) return "Default is built in and cannot be overwritten.";
      if (!usable(var1)) {
         return S.d(
            "DVm49JrWEx29S50S2ogEGF6zU7ClqZvWKiJj7j6CWf0horYdEQ4i/LTbCMCr7rswe1kqSFmZnug3iTGqBdTNJ5Q2aqp29JVpHN09angtvVrsMp9dynxa8tgxC/qKG3MvBuBixh74T2yIXMVWHSM=",
            -1299244501
         );
      }

      if (this.file(var1).exists()) {
         return S.d("pj/Nn0ic2N5IfvO5jj3OHDwByg3fkbCNu4nmSj24akGeOlYNxMgHrJqyGM7045wqF2c=", -1327956631)
            + var1
            + S.d("yeElIfUsyLcRTQ3RjGU1i+PdDXl7p8fq7MWJFJbDrpyvns6ou9sn8R2y/0s3N7+bzQVx/NRRKNTlWQJHOVGfkvcf+YVFh5VnbNePeJH4ahgH5w==", -1942985628);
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
         return S.d("06hbVi9bFqh2pRdfKVOP1PzRoQ/rMumlDPuopPtZFjYFMQh8", 1722337556);
      }

      this.configuration.save();
      this.dir.mkdirs();
      File var2 = this.file(var1);
      if (var2.exists() && !var2.delete()) {
         return S.d("KQuMQtE1QaZULsx1ODsvPuRfWIekFZtsjUoNA5aLVGU=", 1668410548) + var2;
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
         return S.d("D0A2u6rI7AKmnWzEz52Q5BbdWdoVYHo0m353GsWHFAsO3Q==", -1581146517) + var1 + S.d("Gsg=", 532615678);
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
            "ffinCfqsqxOcLEjJX4nKW8CNzvX0pbCiQaIzf8nH2+4GJ+bDx/oeq9b/DMfx8lIfPM6/AvKRid1CudJe6fkimhEtFG5HVyjB10kv+u/tAyurqrAn5F9V7zyRy5/duchBxMPcNEg2Yde7B+N3GVKpedBakILZTRAQU88=",
            2035033058
         );
      }

      if (var2.equals(var1)) {
         return S.d("Q3GqByPxPlXguvjzi9ViJSqzCk1rXOA7+ltpdzhkYwfUeGenlWIUlMORV+Ddl9VcCQ4=", 1729132457);
      }

      if (this.file(var2).exists()) {
         return S.d("cWmkCZN0ZpbPQAynCIIu0Wh7LdRyoUNtXLqCMSDwQyj/Ex25CqDvt0TqOHdBOSiBb/g=", -1094694137) + var2 + S.d("JIimJIsODWT+T4b71UUMRONr", -1897484373);
      }

      if (this.file(var1).isFile() && this.file(var1).renameTo(this.file(var2))) {
         this.listed = null;
         Property var3 = this.configuration.getCategory(S.d("pTDunHbXz9oRhc+uUkRqFS0Bxj0=", 659599798)).remove(var1);
         this.keyProp(var2).set(var3 == null ? 0 : var3.getInt(0));
         if (this.isDefault(var1)) {
            this.defaultConfig.set(var2);
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = var2;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("n9Wx4LaLDpEwEBK/za7SVmAWzZ0DGrIAP1CwxvjwB7ChVQ==", -847874605) + var1 + S.d("v+M=", -1952835006);
      }
   }

   public String delete(String var1) {
      if (this.file(var1).isFile() && this.file(var1).delete()) {
         this.listed = null;
         this.configuration.getCategory(S.d("4ybJHRYeGt36V8zCmjSsase/Dp4=", 2130581386)).remove(var1);
         if (this.isDefault(var1)) {
            this.defaultConfig.set("");
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = null;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("UbzIKHghBv+aM2MNFKNnbx+AW+f3l5ubjeCAATMriBLZGg==", -1105786734) + var1 + S.d("EG0=", -822177163);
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
         Property var4 = this.configuration.hasKey(S.d("Vqo2Qnxy0UfoswKCE2o3Hac/Kvc=", -2117428707), var3) ? this.keyProp(var3) : null;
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
