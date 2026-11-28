package org.codehaus.commons.compiler.util.iterator;

import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import org.codehaus.commons.nullanalysis.Nullable;

public class TraversingIterator implements Iterator<Object> {
   private final Stack<Iterator<?>> nest = new Stack<>();
   @Nullable
   private Object nextElement;
   private boolean nextElementRead;

   public TraversingIterator(Iterator<?> var1) {
      this.nest.push(var1);
   }

   @Override
   public boolean hasNext() {
      return this.nextElementRead || this.readNext();
   }

   @Override
   public Object next() {
      if (!this.nextElementRead && !this.readNext()) {
         throw new NoSuchElementException();
      }

      this.nextElementRead = false;
      assert this.nextElement != null;
      return this.nextElement;
   }

   private boolean readNext() {
      while (!this.nest.empty()) {
         Iterator var1 = this.nest.peek();
         if (!var1.hasNext()) {
            this.nest.pop();
         } else {
            Object var2 = var1.next();
            if (var2 instanceof Iterator) {
               this.nest.push((Iterator<?>)var2);
            } else if (var2 instanceof Object[]) {
               this.nest.push(Arrays.asList((Object[])var2).iterator());
            } else if (var2 instanceof Collection) {
               this.nest.push(((Collection)var2).iterator());
            } else {
               if (!(var2 instanceof Enumeration)) {
                  this.nextElement = var2;
                  this.nextElementRead = true;
                  return true;
               }

               this.nest.push(new EnumerationIterator((Enumeration)var2));
            }
         }
      }

      return false;
   }

   @Override
   public void remove() {
      this.nest.peek().remove();
   }
}
