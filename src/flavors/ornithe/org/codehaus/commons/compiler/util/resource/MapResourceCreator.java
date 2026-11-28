package org.codehaus.commons.compiler.util.resource;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class MapResourceCreator implements ResourceCreator {
   private final Map<String, byte[]> map;

   public MapResourceCreator() {
      this.map = new HashMap<>();
   }

   public MapResourceCreator(Map<String, byte[]> var1) {
      this.map = var1;
   }

   public final Map<String, byte[]> getMap() {
      return this.map;
   }

   @Override
   public final OutputStream createResource(final String var1) {
      return new ByteArrayOutputStream() {
         @Override
         public void close() throws IOException {
            super.close();
            MapResourceCreator.this.map.put(var1, this.toByteArray());
         }
      };
   }

   @Override
   public final boolean deleteResource(String var1) {
      return this.map.remove(var1) != null;
   }
}
