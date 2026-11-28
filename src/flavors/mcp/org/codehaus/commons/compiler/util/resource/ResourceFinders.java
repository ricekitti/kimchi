package org.codehaus.commons.compiler.util.resource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.codehaus.commons.compiler.lang.ClassLoaders;
import org.codehaus.commons.nullanalysis.Nullable;

public final class ResourceFinders {
   private ResourceFinders() {
   }

   public static ListableResourceFinder fromClassLoader(final ClassLoader var0) {
      return new ListableResourceFinder() {
         @Nullable
         @Override
         public Resource findResource(String var1) {
            if (var1.startsWith("/")) {
               var1 = var1.substring(1);
            }

            URL var2 = var0.getResource(var1);
            if (var2 == null) {
               return null;
            }

            String var3 = var1;
            return ResourceFinders.resourceFromUrl(var2, var3);
         }

         @Nullable
         @Override
         public Iterable<Resource> list(String var1, boolean var2) throws IOException {
            Map var3 = ClassLoaders.getSubresources(var0, var1, false, var2);
            ArrayList var4 = new ArrayList(var3.size());

            for (Entry var6 : var3.entrySet()) {
               String var7 = (String)var6.getKey();
               URL var8 = (URL)var6.getValue();
               if (var7.endsWith(".class")) {
                  var4.add(ResourceFinders.resourceFromUrl(var8, var7));
               }
            }

            return var4;
         }
      };
   }

   public static ResourceFinder debugResourceFinder(final ResourceFinder var0) {
      return var0 instanceof ListableResourceFinder ? debugListableResourceFinder((ListableResourceFinder)var0) : new ResourceFinder() {
         @Nullable
         @Override
         public Resource findResource(String var1) {
            Resource var2 = var0.findResource(var1);
            System.err.println("findResource(\"" + var1 + "\") => " + var2);
            return var2;
         }
      };
   }

   private static ResourceFinder debugListableResourceFinder(final ListableResourceFinder var0) {
      return new ListableResourceFinder() {
         @Nullable
         @Override
         public Resource findResource(String var1) {
            Resource var2 = var0.findResource(var1);
            System.err.println("findResource(\"" + var1 + "\") => " + var2);
            return var2;
         }

         @Nullable
         @Override
         public Iterable<Resource> list(String var1, boolean var2) throws IOException {
            Iterable var3 = var0.list(var1, var2);
            System.err.println("list(\"" + var1 + "\", " + var2 + ") => " + ResourceFinders.toString(var3));
            return var3;
         }
      };
   }

   private static <T> String toString(Iterable<T> var0) {
      Iterator var1 = var0.iterator();
      if (!var1.hasNext()) {
         return "[]";
      }

      StringBuilder var2 = new StringBuilder("[ ").append(var1.next().toString());

      while (var1.hasNext()) {
         var2.append(", ").append(var1.next());
      }

      return var2.append(" ]").toString();
   }

   private static LocatableResource resourceFromUrl(final URL var0, final String var1) {
      return new LocatableResource() {
         @Override
         public URL getLocation() throws IOException {
            return var0;
         }

         @Override
         public InputStream open() throws IOException {
            return var0.openStream();
         }

         @Override
         public String getFileName() {
            return var1;
         }

         @Override
         public long lastModified() {
            return 0L;
         }
      };
   }
}
