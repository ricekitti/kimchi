package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;

public class SimpleVerifier extends BasicVerifier {
   private final Type currentClass;
   private final Type currentSuperClass;
   private final List<Type> currentClassInterfaces;
   private final boolean isInterface;
   private ClassLoader loader = this.getClass().getClassLoader();

   public SimpleVerifier() {
      this(null, null, false);
   }

   public SimpleVerifier(Type var1, Type var2, boolean var3) {
      this(var1, var2, null, var3);
   }

   public SimpleVerifier(Type var1, Type var2, List<Type> var3, boolean var4) {
      this(327680, var1, var2, var3, var4);
   }

   protected SimpleVerifier(int var1, Type var2, Type var3, List<Type> var4, boolean var5) {
      super(var1);
      this.currentClass = var2;
      this.currentSuperClass = var3;
      this.currentClassInterfaces = var4;
      this.isInterface = var5;
   }

   public void setClassLoader(ClassLoader var1) {
      this.loader = var1;
   }

   @Override
   public BasicValue newValue(Type var1) {
      if (var1 == null) {
         return BasicValue.UNINITIALIZED_VALUE;
      }

      boolean var2 = var1.getSort() == 9;
      if (var2) {
         switch (var1.getElementType().getSort()) {
            case 1:
            case 2:
            case 3:
            case 4:
               return new BasicValue(var1);
         }
      }

      BasicValue var3 = super.newValue(var1);
      if (BasicValue.REFERENCE_VALUE.equals(var3)) {
         if (var2) {
            var3 = this.newValue(var1.getElementType());
            String var4 = var3.getType().getDescriptor();

            for (int var5 = 0; var5 < var1.getDimensions(); var5++) {
               var4 = '[' + var4;
            }

            var3 = new BasicValue(Type.getType(var4));
         } else {
            var3 = new BasicValue(var1);
         }
      }

      return var3;
   }

   @Override
   protected boolean isArrayValue(BasicValue var1) {
      Type var2 = var1.getType();
      return var2 != null && ("Lnull;".equals(var2.getDescriptor()) || var2.getSort() == 9);
   }

   @Override
   protected BasicValue getElementValue(BasicValue var1) throws AnalyzerException {
      Type var2 = var1.getType();
      if (var2 != null) {
         if (var2.getSort() == 9) {
            return this.newValue(Type.getType(var2.getDescriptor().substring(1)));
         }

         if ("Lnull;".equals(var2.getDescriptor())) {
            return var1;
         }
      }

      throw new Error("Internal error");
   }

   @Override
   protected boolean isSubTypeOf(BasicValue var1, BasicValue var2) {
      Type var3 = var2.getType();
      Type var4 = var1.getType();
      switch (var3.getSort()) {
         case 5:
         case 6:
         case 7:
         case 8:
            return var4.equals(var3);
         case 9:
         case 10:
            if ("Lnull;".equals(var4.getDescriptor())) {
               return true;
            } else {
               if (var4.getSort() != 10 && var4.getSort() != 9) {
                  return false;
               }

               return this.isAssignableFrom(var3, var4);
            }
         default:
            throw new Error("Internal error");
      }
   }

   @Override
   public BasicValue merge(BasicValue var1, BasicValue var2) {
      if (var1.equals(var2)) {
         return var1;
      }

      Type var3 = var1.getType();
      Type var4 = var2.getType();
      if (var3 != null && (var3.getSort() == 10 || var3.getSort() == 9) && var4 != null && (var4.getSort() == 10 || var4.getSort() == 9)) {
         if ("Lnull;".equals(var3.getDescriptor())) {
            return var2;
         }

         if ("Lnull;".equals(var4.getDescriptor())) {
            return var1;
         }

         if (this.isAssignableFrom(var3, var4)) {
            return var1;
         }

         if (this.isAssignableFrom(var4, var3)) {
            return var2;
         }

         while (var3 != null && !this.isInterface(var3)) {
            var3 = this.getSuperClass(var3);
            if (this.isAssignableFrom(var3, var4)) {
               return this.newValue(var3);
            }
         }

         return BasicValue.REFERENCE_VALUE;
      } else {
         return BasicValue.UNINITIALIZED_VALUE;
      }
   }

   protected boolean isInterface(Type var1) {
      return this.currentClass != null && var1.equals(this.currentClass) ? this.isInterface : this.getClass(var1).isInterface();
   }

   protected Type getSuperClass(Type var1) {
      if (this.currentClass != null && var1.equals(this.currentClass)) {
         return this.currentSuperClass;
      }

      Class var2 = this.getClass(var1).getSuperclass();
      return var2 == null ? null : Type.getType(var2);
   }

   protected boolean isAssignableFrom(Type var1, Type var2) {
      if (var1.equals(var2)) {
         return true;
      }

      if (this.currentClass != null && var1.equals(this.currentClass)) {
         if (this.getSuperClass(var2) == null) {
            return false;
         } else {
            return !this.isInterface ? this.isAssignableFrom(var1, this.getSuperClass(var2)) : var2.getSort() == 10 || var2.getSort() == 9;
         }
      } else if (this.currentClass == null || !var2.equals(this.currentClass)) {
         Class var5 = this.getClass(var1);
         if (var5.isInterface()) {
            var5 = Object.class;
         }

         return var5.isAssignableFrom(this.getClass(var2));
      } else {
         if (this.isAssignableFrom(var1, this.currentSuperClass)) {
            return true;
         }

         if (this.currentClassInterfaces != null) {
            for (int var3 = 0; var3 < this.currentClassInterfaces.size(); var3++) {
               Type var4 = this.currentClassInterfaces.get(var3);
               if (this.isAssignableFrom(var1, var4)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   protected Class<?> getClass(Type var1) {
      try {
         return var1.getSort() == 9
            ? Class.forName(var1.getDescriptor().replace('/', '.'), false, this.loader)
            : Class.forName(var1.getClassName(), false, this.loader);
      } catch (ClassNotFoundException var3) {
         throw new RuntimeException(var3.toString());
      }
   }
}
