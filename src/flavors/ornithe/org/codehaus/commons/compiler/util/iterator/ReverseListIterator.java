package org.codehaus.commons.compiler.util.iterator;

import java.util.ListIterator;

public class ReverseListIterator<T> extends FilterListIterator<T> {
   public ReverseListIterator(ListIterator<T> var1) {
      super(var1);
   }

   @Override
   public boolean hasNext() {
      return super.hasPrevious();
   }

   @Override
   public boolean hasPrevious() {
      return super.hasNext();
   }

   @Override
   public T next() {
      return super.previous();
   }

   @Override
   public T previous() {
      return super.next();
   }

   @Override
   public int nextIndex() {
      throw new UnsupportedOperationException();
   }

   @Override
   public int previousIndex() {
      throw new UnsupportedOperationException();
   }
}
