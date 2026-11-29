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
   public static final String CAT = S.d("78CU4p6aMhiWzuJHwFE=", 459211218);
   public static final String CAT_KEYS = S.d("bHaPfmboVQe3va/WjMbL6MarSXQ=", 1382042112);
   private static final Pattern NAME = Pattern.compile(S.d("VgND2mWhMghduVK7Z8hNBGpDP+Sjladq5izlbAxVjJmVFRDZZALElrpP", -1513202582));
   private static final Set<String> SKIPPED = new HashSet<>(
      Arrays.asList(
         S.d("mJnjM/rCrrrYXQ4WuU+uhl8iBQiVDLX4", -1505524164), S.d("kGmbO6bxcF3Iv5Oc/lI=", 252051127), S.d("/d4otKOGeJ6G/HRJ6ElE94qNh0Q=", -1292529738)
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
      var1.getCategory(S.d("euFZMRGt8em8594f8cs=", -810013736)).remove(S.d("EaBeQxpsFBIfQy62NEO01FzP9OExYNtZRlE=", -1592775242));
      this.name = var1.get(
         S.d("IBMs4bvm3Tmzy/l7rws=", -1210780526),
         S.d("TTLzy8jGF1nYTn31yOHmMXzIOvqexQ==", 1778266994),
         "",
         S.d("YYeu9po/5uwIXVzOghtDfB4bDpcNVvqj3iAN400OBdMKFevb91TmLzsrRresj9BMF0I=", -1985992718)
      );
      this.defaultConfig = var1.get(
         S.d("Ql8cHhSBNnRxRgrUlS8=", -620963146),
         S.d("+TLaZ9EjOGHgMvvJEaqzKVeFImjOZta3gAslHQ==", 1667729911),
         "",
         S.d("HymGuGHRvtpJgSvFNEjv/xa5b4kWMK/j2pvIEo0+4oqx9/0LKfuWiQBUX7Ihj3X2Y3F+91CgMGxct9U6MTEqG+MV", -507194434)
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
            if (var6.isFile() && var7.endsWith(S.d("gf7actEwK0E=", -2121242983))) {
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
            S.d("rS9UR95gT8twtStXpa2LjxZqrbw=", 1200219079),
            var1,
            0,
            S.d("c0VGpzhOnMCYntQpLCu9Zt8uwwJfkcsIO0VIZ5BBi5C3fw==", -896530815) + var1 + S.d("iIQ=", 2024345858)
         );
   }

   public Property renameProp(String var1) {
      Property var2 = this.renames.get(var1);
      if (var2 == null) {
         var2 = new Property(S.d("sR/wbq14DguUP48LYccxuQ==", -843138408), "", Property.Type.STRING);
         var2.comment = S.d("pl73omMIde31Hs3gD1hn74P7y2784d0/JnGc8oiE", -721682712)
            + var1
            + S.d("K2+31ZyyqA5eSI+Mmtj0s9UmgrGaoDAxw56f7paJgyYEKw==", -1927855975);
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
      return new File(this.dir, var1 + S.d("CyBF4WFf3AU=", -1448012297));
   }

   public String create(String var1) {
      var1 = var1 == null ? null : var1.trim();
      if ("Default".equalsIgnoreCase(var1)) return "Default is built in and cannot be overwritten.";
      if (!usable(var1)) {
         return S.d(
            "5FjJ5CSyQjQru8DNL/piD620zdJcC8ww3J6uTTcNfICEOrerr04gV82HtuXqOAe9ILUWYvX4l9lV6OmiD6XCCLtcg9IiGrlGxUv4NVDeerfkmSFBl3mYFxp1aSpnpJb36mKxoepbuvbjuCo7z6s=",
            -775900401
         );
      }

      if (this.file(var1).exists()) {
         return S.d("Ji3r9Xtd06NDr/3nRwdp9Oiku7CJi7KE1WrRweBwQcEFOquRkvCua0t7dPoFMNyopxU=", -814916307)
            + var1
            + S.d("2tTbGfWvJh6jsFRKlDbrb+lgYh505o+A/hgg4+JDyeuiyYhnrrWvkKkj04U6DVqcAcAjFeqM7ckuFIz3MIhP7yjdsUogogj7yeWVPa9nf7nQ+A==", 1920844123);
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
         return S.d("ZS+58i+Q33b+F8YizIFLJmeXxpYRHn/XUY5yJ+zyeUFuuNOT", 1937328313);
      }

      this.configuration.save();
      this.dir.mkdirs();
      File var2 = this.file(var1);
      if (var2.exists() && !var2.delete()) {
         return S.d("X2jchuoJ4YUlNlVgG0csFKsojijnagCXP3VP/gT4Vm0=", -1068031811) + var2;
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
         return S.d("qPXYAufyQmqhZaJDP7ApYGOkdtnIyiSJJ3IeSTkgo8ZR7w==", -790593359) + var1 + S.d("+2M=", 1663702392);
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
            "r+A3p33P6tgYnoMbrDhy0nt5XaPUGD7088rf+XyZd1MnTZds6Csya8OQlrB2igGBEGx7YcT8bppouaf9w9d1LB1IyFwHbRBOZrFC9FoV0s+e9YxO/Fa/xcLcPDeTr3LiAGQEmSlP/3e7ypTYVHfgbdXE9TWX0yBn7kU=",
            1472828382
         );
      }

      if (var2.equals(var1)) {
         return S.d("ZQSG9yFzsvm7v8tj8P/vap8Iq8zyuWtTX3+uGNF9Eenl+KtNmt7g9FKYTgkDCOrzbLU=", 1142303617);
      }

      if (this.file(var2).exists()) {
         return S.d("w1IqMjT1XJjlR0pnytriQuf6S3gj6c9rKv6AyljkUBMP/BKvTqDEgShCgea0zrDDGeo=", -506069556) + var2 + S.d("pvsCAwN2IQAgv13Z4P3OUWH6", 129026141);
      }

      if (this.file(var1).isFile() && this.file(var1).renameTo(this.file(var2))) {
         this.listed = null;
         Property var3 = this.configuration.getCategory(S.d("da/VPmy2auYXRTXJ2bOLsV3qa4o=", -1763665023)).remove(var1);
         this.keyProp(var2).set(var3 == null ? 0 : var3.getInt(0));
         if (this.isDefault(var1)) {
            this.defaultConfig.set(var2);
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = var2;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("7HnMJ1icFDM15DvUblZ7gb6PYIeU3e0wrScH88aW6srqvg==", -1777488695) + var1 + S.d("x9M=", 557497373);
      }
   }

   public String delete(String var1) {
      if (this.file(var1).isFile() && this.file(var1).delete()) {
         this.listed = null;
         this.configuration.getCategory(S.d("nBN6PRxXiY3VMFItNBkzQm4iqt4=", 1892040253)).remove(var1);
         if (this.isDefault(var1)) {
            this.defaultConfig.set("");
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = null;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("m6lwRW/A9q+G9sPskzyogicB/BFPumGAdaP17F2dwP/3xA==", -117543532) + var1 + S.d("Fgw=", -774182080);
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
         Property var4 = this.configuration.hasKey(S.d("+YKo57v8Qc2t3kVN4zmigVS4oss=", 2138474298), var3) ? this.keyProp(var3) : null;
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
