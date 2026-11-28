package org.codehaus.commons.compiler.util.iterator;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.codehaus.commons.nullanalysis.Nullable;

public class IteratorCollection<T> extends AbstractCollection<T> {
   private final Iterator<T> iterator;
   private final List<T> elements = new ArrayList<>();

   public IteratorCollection(Iterator<T> var1) {
      this.iterator = var1;
   }

   @Override
   public Iterator<T> iterator() {
      return new Iterator<T>() {
         @Nullable
         private Iterator<T> elementsIterator = IteratorCollection.this.elements.iterator();

         @Override
         public T next() {
            Iterator var1 = this.elementsIterator;
            if (var1 != null) {
               if (var1.hasNext()) {
                  return (T)var1.next();
               }

               this.elementsIterator = null;
            }

            Object var2 = IteratorCollection.this.iterator.next();
            IteratorCollection.this.elements.add((T)var2);
            return (T)var2;
         }

         @Override
         public boolean hasNext() {
            return this.elementsIterator != null && this.elementsIterator.hasNext() || IteratorCollection.this.iterator.hasNext();
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException();
         }
      };
   }

   @Override
   public int size() {
      int var1 = 0;

      for (Object var3 : this) {
         var1++;
      }

      return var1;
   }
}
