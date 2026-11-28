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
import net.minecraft.entity.player.EntityPlayer;

public final class Friends {
   private static final Map<String, String> NAMES = new TreeMap<>();
   private static boolean loaded;

   private Friends() {
   }

   public static boolean isFriend(EntityPlayer var0) {
      return var0 != null && isFriend(var0.func_70005_c_());
   }

   public static synchronized boolean isFriend(String var0) {
      load();
      return var0 != null && NAMES.containsKey(var0.toLowerCase(Locale.ROOT));
   }

   public static synchronized boolean add(String var0) {
      load();
      if (var0 != null && var0.matches(S.d("2akWrjGewYu6Q7cxz1ap5TSqW7zU29EzGmGe0nZ0vF0hp1yf", -58813531)) && !NAMES.containsKey(var0.toLowerCase(Locale.ROOT))
         )
       {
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
      File var0 = Minecraft.func_71410_x() != null ? Minecraft.func_71410_x().field_71412_D : new File(S.d("bLk=", -1342084284));
      return new File(new File(var0, S.d("a0DrRN21nzcO/A==", -1994502504)), S.d("qZRIKPxRPsWzNL401hTyGldK9ocKxw==", 2066686225));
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
