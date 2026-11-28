package org.codehaus.commons.compiler.java9.java.lang.module;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.codehaus.commons.compiler.util.reflect.Classes;
import org.codehaus.commons.compiler.util.reflect.Methods;

public final class ModuleFinder {
   private static final Class<?> CLASS = Classes.load("java.lang.module.ModuleFinder");
   private static final Method METHOD_ofSystem = Classes.getDeclaredMethod(CLASS, "ofSystem");
   private static final Method METHOD_findAll = Classes.getDeclaredMethod(CLASS, "findAll");
   private final Object delegate;

   private ModuleFinder(Object var1) {
      this.delegate = var1;
   }

   public static ModuleFinder ofSystem() {
      return new ModuleFinder(Methods.invoke(METHOD_ofSystem, null));
   }

   public Set<ModuleReference> findAll() {
      return wrapModuleReferences(Methods.invoke(METHOD_findAll, this.delegate), new HashSet<>());
   }

   private static <C extends Collection<ModuleReference>> C wrapModuleReferences(Collection<?> var0, C var1) {
      for (Object var3 : var0) {
         var1.add(new ModuleReference(var3));
      }

      return (C)var1;
   }
}
