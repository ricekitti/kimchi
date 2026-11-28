package org.codehaus.commons.compiler.util.resource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.codehaus.commons.nullanalysis.Nullable;

public class MultiResourceFinder extends ListableResourceFinder {
   private final Iterable<? extends ResourceFinder> resourceFinders;

   public MultiResourceFinder(Iterable<? extends ResourceFinder> var1) {
      this.resourceFinders = var1;
   }

   public MultiResourceFinder(ResourceFinder... var1) {
      this(Arrays.asList(var1));
   }

   @Nullable
   @Override
   public final Resource findResource(String var1) {
      for (ResourceFinder var3 : this.resourceFinders) {
         Resource var4 = var3.findResource(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   @Nullable
   @Override
   public Iterable<Resource> list(String var1, boolean var2) throws IOException {
      ArrayList var3 = new ArrayList();

      for (ResourceFinder var5 : this.resourceFinders) {
         Iterable var6 = ((ListableResourceFinder)var5).list(var1, var2);
         if (var6 != null) {
            for (Resource var8 : var6) {
               var3.add(var8);
            }
         }
      }

      return var3;
   }
}
