package org.codehaus.commons.compiler.util.iterator;

import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MultiDimensionalIterator<T> implements Iterator<T> {
   private final Iterator<?>[] nest;
   private static final Iterator<Object> EMPTY_ITERATOR = new Iterator<Object>() {
      @Override
      public boolean hasNext() {
         return false;
      }

      @Override
      public Object next() {
         throw new NoSuchElementException();
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException("remove");
      }
   };

   public MultiDimensionalIterator(Iterator<?> var1, int var2) {
      this.nest = new Iterator[var2];
      this.nest[0] = var1;

      for (int var3 = 1; var3 < var2; var3++) {
         this.nest[var3] = EMPTY_ITERATOR;
      }
   }

   @Override
   public boolean hasNext() {
      if (this.nest[this.nest.length - 1].hasNext()) {
         return true;
      }

      int var1 = this.nest.length - 2;
      if (var1 < 0) {
         return false;
      }

      while (true) {
         while (this.nest[var1].hasNext()) {
            if (var1 == this.nest.length - 1) {
               return true;
            }

            Object var2 = this.nest[var1].next();
            if (var2 instanceof Iterator) {
               this.nest[++var1] = (Iterator<?>)var2;
            } else if (var2 instanceof Object[]) {
               this.nest[++var1] = Arrays.asList((T[])((Object[])var2)).iterator();
            } else if (var2 instanceof Collection) {
               this.nest[++var1] = ((Collection)var2).iterator();
            } else {
               if (!(var2 instanceof Enumeration)) {
                  throw new UniterableElementException();
               }

               this.nest[++var1] = new EnumerationIterator((Enumeration<? extends T>)var2);
            }
         }

         if (var1 == 0) {
            return false;
         }

         var1--;
      }
   }

   @Override
   public T next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return (T)this.nest[this.nest.length - 1].next();
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("remove");
   }
}
