package org.codehaus.commons.compiler.util.resource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class ResourceFinder {
   public static final ListableResourceFinder EMPTY_RESOURCE_FINDER = new ListableResourceFinder() {
      @Nullable
      @Override
      public Resource findResource(String var1) {
         return null;
      }

      @Nullable
      @Override
      public Iterable<Resource> list(String var1, boolean var2) {
         return Collections.emptyList();
      }

      @Override
      public String toString() {
         return "EMPTY_RESOURCE_FINDER";
      }
   };

   @Nullable
   public final InputStream findResourceAsStream(String var1) throws IOException {
      Resource var2 = this.findResource(var1);
      return var2 == null ? null : var2.open();
   }

   @Nullable
   public abstract Resource findResource(String var1);
}
