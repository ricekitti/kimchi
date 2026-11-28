package org.codehaus.commons.compiler.util.resource;

import java.util.Iterator;
import org.codehaus.commons.compiler.util.iterator.IteratorCollection;

public class LazyMultiResourceFinder extends MultiResourceFinder {
   public LazyMultiResourceFinder(Iterator<ResourceFinder> var1) {
      super(new IteratorCollection<>(var1));
   }
}
