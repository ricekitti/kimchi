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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_40996800;

public final class Friends {
   private static final Map<String, String> NAMES = new TreeMap<>();
   private static boolean loaded;

   private Friends() {
   }

   public static boolean isFriend(C_40996800 var0) {
      return var0 != null && isFriend(var0.m_98997855());
   }

   public static synchronized boolean isFriend(String var0) {
      load();
      return var0 != null && NAMES.containsKey(var0.toLowerCase(Locale.ROOT));
   }

   public static synchronized boolean add(String var0) {
      load();
      if (var0 != null
         && var0.matches(S.d("uH57GgdMzTfPt0OfjXwFLvjzQrrsOA0R8xiH1bHdgijhXdhT", 1500354407))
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
      File var0 = Minecraft.m_20213497() != null ? Minecraft.m_20213497().f_25803373 : new File(S.d("dF4=", -1545369116));
      return new File(new File(var0, S.d("hR1YBlA3b9mdjA==", 227832407)), S.d("we7bX71lPB7VOfY3eexQWO6xQ2GAQw==", 871264492));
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
