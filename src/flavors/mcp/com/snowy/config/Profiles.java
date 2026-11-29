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
   public static final String CAT = S.d("l9dM9n/cXTjlO/nUfKY=", -1441852675);
   public static final String CAT_KEYS = S.d("1xgRVMbpjiSxZoghwi6VFRVFGDo=", 874108788);
   private static final Pattern NAME = Pattern.compile(S.d("BI0Zw3O7scVVNfRWVybGxmqqrc5FpQCiFvJ67fSXGvxuE93B19TeU0SJ", 352961370));
   private static final Set<String> SKIPPED = new HashSet<>(
      Arrays.asList(
         S.d("lxpKxWDmEXSIxgqcUs1OtrmXqM2341uW", 458456735), S.d("h62QknwDEa/vnMnGkWo=", -632647355), S.d("h3FJ1kgIgGaip1x+jHT24hCXgMc=", 1687602711)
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
      var1.getCategory(S.d("VwyRe7IKXCeoyyjUXRg=", 2061573100)).remove(S.d("Zi5fTypR6LbnmgPc7dqpL8e7Sj61rgigPvM=", -1519187602));
      this.name = var1.get(
         S.d("Mv9PLgEImRvV+Uf1vog=", -219878922),
         S.d("uwbDk4DOuKcGaEL+ddPoHZDKfsG0EQ==", -2074173279),
         "",
         S.d("8pOaoL/t+kEqrSkoBgT3v8VI7idRtnyHEjOIj2pxZLwHwQ4FNfhynOM0I3AGsG9OZd4=", 884732819)
      );
      this.defaultConfig = var1.get(
         S.d("eUV3uUL1tNfXB0EsVEw=", -352241872),
         S.d("Ll9PwLwvBmv1NOmyhjn6B/fvQ4ulL2tuuSlVdg==", -569703226),
         "",
         S.d("OeaAMQjf1lhsWkswkEBRmS4zjlBxPjTdapnvdFASC6cbugTJMA9l6r9NfoXa5ZMdOKRQ3yS0MLEuYPH3fcfbzCp6", -741656214)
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
            if (var6.isFile() && var7.endsWith(S.d("ac2tfNspOPk=", 471126959))) {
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
            S.d("z3h4aGOkSIw9dKClZgKpbvBAiyk=", 786721281),
            var1,
            0,
            S.d("heZsDZwHRYQHdj7enuqnWvc9P7GmfJFuzIvJr6s1yLmrCg==", -1793603352) + var1 + S.d("Dls=", 209335789)
         );
   }

   public Property renameProp(String var1) {
      Property var2 = this.renames.get(var1);
      if (var2 == null) {
         var2 = new Property(S.d("PqNrjUfi9sNhR4cnO44B1A==", -273372031), "", Property.Type.STRING);
         var2.comment = S.d("jQbNhJbLCOjxM+AlOgKrjR1vbajPNtt7FalxODvZ", 1746090574) + var1 + S.d("DOLUfNKg4M5b/hKbSuCJuvOYgYUHEHzVUYj4vOFKyMf+SA==", 407483995);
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
      return new File(this.dir, var1 + S.d("3C2rejwpUBc=", 853006790));
   }

   public String create(String var1) {
      var1 = var1 == null ? null : var1.trim();
      if ("Default".equalsIgnoreCase(var1)) return "Default is built in and cannot be overwritten.";
      if (!usable(var1)) {
         return S.d(
            "xpic3CAQ+Yhbh7/biULPMOZj4tF8jXCz/7K8QRqyN/5b0A472MojfMxFlNJnU7sSu2b5wvPHc9JppPb2LOVnq2CIy0g0+0DqP3Rid40yiLqTbo/9Wi/jIrh3O7Pxku9iKvzlVqn6eIIEvyCQnRY=",
            768312498
         );
      }

      if (this.file(var1).exists()) {
         return S.d("6k10jyu9F6bmEx1wjHChS0zk2cumF23+BcDvO8uoI6lLEC0Xd1qqjtRkqtijkiJgafQ=", 1977159194)
            + var1
            + S.d("/RAPt0r4R80tt4G7ASflfKOAxCKd1uAybfklhi3fkLVdY/q7Bq8IxKGiv7/iS0FidMZMtdZGUMnzQj5evIUTizt68rjZ0nS4YGQZAdzX5snt5w==", 1973402120);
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
         return S.d("NLpxcz0684PYAnDmgbIuJ7PhxdPAfZo+GfrTb7gt+2cU0MWw", 1473815582);
      }

      this.configuration.save();
      this.dir.mkdirs();
      File var2 = this.file(var1);
      if (var2.exists() && !var2.delete()) {
         return S.d("KvGwvebwY3pAi+feQbXGOfgKFjl0FgcOiePTNrw36Tc=", 940510175) + var2;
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
         return S.d("HYgCb43qO80G6d9knutRGpgcniwwMs5c1dgZV/GWGRUGzQ==", -2110975178) + var1 + S.d("nBo=", -1935905313);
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
            "1eLVz+ZEmhDnHa30iUS5P5Q4HL+KSATKMr1niJnE3E8gsqbdBC7K299horfLDYiL5jg0GBWs2gL9Pk0sYss4AqCu/lkCPW1FGfw8/Y2Xml41EMXQ+Bo4pcR9xVRm7Xe1HCOTAVGDtvehFn40jOsNSlpOyl5n2rxg+Fo=",
            -1209272583
         );
      }

      if (var2.equals(var1)) {
         return S.d("RW3l+B17qzOzzg1Ym26ij6ygrgst1FiM5gJFhEO4kj8MpGNFUV2eqTtecIv2Mb57mOk=", -1664003753);
      }

      if (this.file(var2).exists()) {
         return S.d("BXWWsEzfeYB3NBWtQOnl7Yn2gmIfZc9RuZnHLzkoB57VSfkvrnDVqjHFSeIUeGvGoMs=", -45995856) + var2 + S.d("BxkBn7bsJpv29IvTFaELmXC8", 1161475903);
      }

      if (this.file(var1).isFile() && this.file(var1).renameTo(this.file(var2))) {
         this.listed = null;
         Property var3 = this.configuration.getCategory(S.d("NRJ/kVoFeYMfwPSFAUdJoT2vgSA=", -978883703)).remove(var1);
         this.keyProp(var2).set(var3 == null ? 0 : var3.getInt(0));
         if (this.isDefault(var1)) {
            this.defaultConfig.set(var2);
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = var2;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("wxgVvzq2Qer/urIcshFi80tcNX7LCf0OhmVIZDrzG0Db2Q==", -1549705268) + var1 + S.d("M9c=", -452615389);
      }
   }

   public String delete(String var1) {
      if (this.file(var1).isFile() && this.file(var1).delete()) {
         this.listed = null;
         this.configuration.getCategory(S.d("T4RvijSnBIUI0HJtx/ZR1+OIiNg=", 1107679558)).remove(var1);
         if (this.isDefault(var1)) {
            this.defaultConfig.set("");
         }

         if (var1.equals(this.lastLoaded)) this.lastLoaded = null;

         this.renames.remove(var1);
         this.configuration.save();
         return null;
      } else {
         return S.d("3MQsbG/wdeCqSw9Hn6Qt/7vzoitCJlZe8wQrJK7sHim4vg==", -1306302565) + var1 + S.d("4tE=", -1912515246);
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
         Property var4 = this.configuration.hasKey(S.d("Z2IErEjyOWBGtx9O/R0o5dufncw=", -1046979927), var3) ? this.keyProp(var3) : null;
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
