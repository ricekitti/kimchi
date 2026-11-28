package org.codehaus.commons.compiler.util.iterator;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.codehaus.commons.compiler.InternalCompilerException;

public class MultiIterator<T> implements Iterator<T> {
   private final Iterator<?> outer;
   private Iterator<T> inner = Collections.<T>emptyList().iterator();

   public MultiIterator(Iterator<T>[] var1) {
      this.outer = Arrays.asList(var1).iterator();
   }

   public MultiIterator(Collection<T>[] var1) {
      this.outer = Arrays.asList(var1).iterator();
   }

   public MultiIterator(Object[][] var1) {
      this.outer = Arrays.asList(var1).iterator();
   }

   public MultiIterator(Collection<?> var1) {
      this.outer = var1.iterator();
   }

   public MultiIterator(Iterator<?> var1) {
      this.outer = var1;
   }

   public MultiIterator(Object[] var1) {
      this.outer = Arrays.asList(var1).iterator();
   }

   public MultiIterator(Object var1, Collection<T> var2) {
      this.outer = Arrays.asList(new Object[]{var1}, var2).iterator();
   }

   public MultiIterator(Collection<T> var1, Object var2) {
      this.outer = Arrays.asList(var1, new Object[]{var2}).iterator();
   }

   public MultiIterator(Object var1, Iterator<T> var2) {
      this.outer = Arrays.asList(new Object[]{var1}, var2).iterator();
   }

   public MultiIterator(Iterator<T> var1, Object var2) {
      this.outer = Arrays.asList(var1, new Object[]{var2}).iterator();
   }

   @Override
   public boolean hasNext() {
      while (!this.inner.hasNext()) {
         if (!this.outer.hasNext()) {
            return false;
         }

         Object var1 = this.outer.next();
         if (var1 instanceof Iterator) {
            Iterator var4 = (Iterator)var1;
            this.inner = var4;
         } else if (var1 instanceof Collection) {
            Collection var3 = (Collection)var1;
            this.inner = var3.iterator();
         } else {
            if (!(var1 instanceof Object[])) {
               throw new InternalCompilerException("Unexpected element type \"" + var1.getClass().getName() + "\"");
            }

            Object[] var2 = (Object[])var1;
            this.inner = (Iterator<T>)Arrays.asList(var2).iterator();
         }
      }

      return true;
   }

   @Override
   public T next() {
      if (this.hasNext()) {
         return this.inner.next();
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public void remove() {
      this.inner.remove();
   }
}
