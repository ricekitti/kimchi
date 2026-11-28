package org.codehaus.commons.compiler.util.resource;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.codehaus.commons.compiler.util.Predicate;
import org.codehaus.commons.compiler.util.iterator.Iterables;
import org.codehaus.commons.nullanalysis.Nullable;

public class MapResourceFinder extends ListableResourceFinder {
   private final Map<String, Resource> map = new HashMap<>();
   private long lastModified;

   public MapResourceFinder() {
   }

   public MapResourceFinder(Map<String, byte[]> var1) {
      for (Entry var3 : var1.entrySet()) {
         Resource var4 = this.addResource((String)var3.getKey(), (byte[])var3.getValue());
         assert var4 == null;
      }
   }

   @Nullable
   public Resource addResource(final String var1, final byte[] var2) {
      return this.map.put(var1, new Resource() {
         @Override
         public InputStream open() {
            return new ByteArrayInputStream(var2);
         }

         @Override
         public String getFileName() {
            return var1;
         }

         @Override
         public long lastModified() {
            return MapResourceFinder.this.lastModified;
         }
      });
   }

   @Nullable
   public Resource addResource(String var1, String var2) {
      return this.addResource(var1, var2.getBytes());
   }

   public Resource addResource(Resource var1) {
      return this.map.put(var1.getFileName(), var1);
   }

   public Collection<Resource> resources() {
      return Collections.unmodifiableCollection(this.map.values());
   }

   public final void setLastModified(long var1) {
      this.lastModified = var1;
   }

   @Nullable
   @Override
   public final Resource findResource(String var1) {
      return this.map.get(var1);
   }

   @Nullable
   @Override
   public Iterable<Resource> list(final String var1, final boolean var2) {
      return Iterables.filter(this.map.values(), new Predicate<Object>() {
         @Override
         public boolean evaluate(@Nullable Object var1x) {
            Resource var2x = (Resource)var1x;
            assert var2x != null;
            String var3 = var2x.getFileName();
            int var4 = var1.length();
            return var3.startsWith(var1) && (var2 || var3.indexOf(47, var4) == -1);
         }
      });
   }
}
