package com.snowy.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class ConfigCategory {
   private final String name;
   private final Map<String, Property> properties = new TreeMap<>();
   private boolean changed;

   ConfigCategory(String var1) {
      this.name = var1;
   }

   public String getName() {
      return this.name;
   }

   public Property get(String var1) {
      return this.properties.get(var1);
   }

   public boolean containsKey(String var1) {
      return this.properties.containsKey(var1);
   }

   public Property put(String var1, Property var2) {
      this.changed = true;
      return this.properties.put(var1, var2);
   }

   public Property remove(String var1) {
      Property var2 = this.properties.remove(var1);
      if (var2 != null) {
         this.changed = true;
      }

      return var2;
   }

   public boolean isEmpty() {
      return this.properties.isEmpty();
   }

   public Set<Entry<String, Property>> entrySet() {
      return this.properties.entrySet();
   }

   public Set<String> keySet() {
      return this.properties.keySet();
   }

   public List<Property> getOrderedValues() {
      return new ArrayList<>(this.properties.values());
   }

   boolean hasChanged() {
      if (this.changed) {
         return true;
      }

      for (Property var2 : this.properties.values()) {
         if (var2.hasChanged()) {
            return true;
         }
      }

      return false;
   }

   void resetChangedState() {
      this.changed = false;

      for (Property var2 : this.properties.values()) {
         var2.resetChangedState();
      }
   }
}
