package com.snowy.util;

import com.snowy.auth.S;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public final class Friends {
   private static final Map<String, String> NAMES = new TreeMap<>();
   private static boolean loaded;

   private Friends() {
   }

   public static boolean isFriend(wn var0) {
      return var0 != null && isFriend(var0.e_());
   }

   public static synchronized boolean isFriend(String var0) {
      load();
      return var0 != null && NAMES.containsKey(var0.toLowerCase(Locale.ROOT));
   }

   public static synchronized boolean add(String var0) {
      load();
      if (var0 != null
         && var0.matches(S.d("uUN5ZTDo05TF0KbEQatgnoA90XaejMaX3LKrH8iDw1PuWCdj", -1770137756))
         && !NAMES.containsKey(var0.toLowerCase(Locale.ROOT))) {
         NAMES.put(var0.toLowerCase(Locale.ROOT), var0);
         save();
         return true;
      } else {
         return false;
      }
   }

   public static synchronized boolean remove(String var0) {
      load();
      if (var0 != null && NAMES.remove(var0.toLowerCase(Locale.ROOT)) != null) {
         save();
         return true;
      } else {
         return false;
      }
   }

   public static synchronized List<String> all() {
      load();
      return Collections.unmodifiableList(new ArrayList<>(NAMES.values()));
   }

   private static File file() {
      File var0 = ave.A() != null ? ave.A().v : new File(S.d("XYQ=", 181571129));
      return new File(new File(var0, S.d("cz7OQLH0JwUnmg==", 151806378)), S.d("N3geSIOBC6y2smsVTn8oRQwevtFhaA==", 1684267635));
   }

   private static void load() {
      if (!loaded) {
         loaded = true;

         try {
            File var0 = file();
            if (var0.isFile()) {
               for (String var2 : Files.readAllLines(var0.toPath(), StandardCharsets.UTF_8)) {
                  String var3 = var2.trim();
                  if (!var3.isEmpty()) {
                     NAMES.put(var3.toLowerCase(Locale.ROOT), var3);
                  }
               }
            }
         } catch (Exception var4) {
         }
      }
   }

   private static void save() {
      try {
         File var0 = file();
         var0.getParentFile().mkdirs();
         Files.write(var0.toPath(), new ArrayList<>(NAMES.values()), StandardCharsets.UTF_8);
      } catch (Exception var1) {
      }
   }
}
