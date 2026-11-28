package org.codehaus.commons.compiler.util.iterator;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.codehaus.commons.compiler.util.Predicate;
import org.codehaus.commons.nullanalysis.Nullable;

public final class Iterables {
   private Iterables() {
   }

   public static <T> Iterable<T> filterByClass(Object[] var0, Class<T> var1) {
      return filterByClass(Arrays.asList(var0), var1);
   }

   public static <T> Iterable<T> filterByClass(final Iterable<?> var0, final Class<T> var1) {
      return new Iterable<T>() {
         @Override
         public Iterator<T> iterator() {
            return Iterables.filterByClass(var0.iterator(), var1);
         }
      };
   }

   public static <T> Iterator<T> filterByClass(Iterator<?> var0, final Class<T> var1) {
      return filter(var0, new Predicate<Object>() {
         @Override
         public boolean evaluate(@Nullable Object var1x) {
            return var1x != null && var1.isAssignableFrom(var1x.getClass());
         }
      });
   }

   public static <T> Iterable<T> filter(T[] var0, Predicate<? super T> var1) {
      return filter(Arrays.asList((T[])var0), var1);
   }

   public static <T> Iterable<T> filter(final Iterable<? extends T> var0, final Predicate<? super T> var1) {
      return new Iterable<T>() {
         @Override
         public Iterator<T> iterator() {
            return Iterables.filter(var0.iterator(), var1);
         }
      };
   }

   public static <T> Iterator<T> filter(final Iterator<? extends T> var0, final Predicate<? super T> var1) {
      return new Iterator<T>() {
         Iterables.State state = Iterables.State.DEFAULT;
         @Nullable
         Object nextElement;

         @Override
         public boolean hasNext() {
            switch (this.state) {
               case DEFAULT:
                  while (var0.hasNext()) {
                     Object var1x = var0.next();
                     if (var1.evaluate(var1x)) {
                        this.nextElement = var1x;
                        this.state = Iterables.State.READ_AHEAD;
                        return true;
                     }
                  }

                  this.state = Iterables.State.AT_END;
                  return false;
               case READ_AHEAD:
                  return true;
               case AT_END:
                  return false;
               default:
                  throw new AssertionError(this.state);
            }
         }

         @Nullable
         @Override
         public T next() {
            if (!this.hasNext()) {
               throw new NoSuchElementException();
            }

            this.state = Iterables.State.DEFAULT;
            Object var1x = this.nextElement;
            this.nextElement = null;
            return (T)var1x;
         }

         @Override
         public void remove() {
            var0.remove();
         }
      };
   }

   public static <T> T[] toArray(Iterable<T> var0, Class<T> var1) {
      return (T[])toArray(var0.iterator(), var1);
   }

   public static <T> T[] toArray(Iterator<T> var0, Class<T> var1) {
      ArrayList var2 = new ArrayList();

      while (var0.hasNext()) {
         var2.add(var0.next());
      }

      Object[] var3 = (Object[])Array.newInstance(var1, var2.size());
      return (T[])var2.toArray(var3);
   }

   private enum State {
      DEFAULT,
      READ_AHEAD,
      AT_END;
   }
}
