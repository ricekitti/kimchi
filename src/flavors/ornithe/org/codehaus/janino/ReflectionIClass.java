package org.codehaus.janino;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.nullanalysis.Nullable;

class ReflectionIClass extends IClass {
   private final Class<?> clazz;
   private final IClassLoader iClassLoader;

   ReflectionIClass(Class<?> var1, IClassLoader var2) {
      this.clazz = var1;
      var1.getTypeParameters();
      this.iClassLoader = var2;
   }

   @Override
   public ITypeVariable[] getITypeVariables2() {
      TypeVariable[] var1 = this.clazz.getTypeParameters();
      ITypeVariable[] var2 = new ITypeVariable[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.typeVariableToITypeVariable(var1[var3]);
      }

      return var2;
   }

   private ITypeVariable typeVariableToITypeVariable(final TypeVariable<?> var1) {
      return new ITypeVariable() {
         @Override
         public String getName() {
            return var1.getName();
         }

         @Override
         public ITypeVariableOrIClass[] getBounds() throws CompileException {
            IType[] var1x = ReflectionIClass.this.typesToITypes(var1.getBounds());
            return Arrays.copyOf(var1x, var1x.length, ITypeVariableOrIClass[].class);
         }
      };
   }

   private IType[] typesToITypes(Type[] var1) throws CompileException {
      IType[] var2 = new IType[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.typeToIType(var1[var3]);
      }

      return var2;
   }

   private IType typeToIType(Type var1) throws CompileException {
      if (var1 instanceof Class) {
         IClass var2;
         try {
            var2 = this.iClassLoader.loadIClass(Descriptor.fromClassName(((Class)var1).getName()));
         } catch (ClassNotFoundException var4) {
            throw new CompileException("Loading \"" + var1 + "\"", null, var4);
         }

         if (var2 == null) {
            throw new CompileException("Could not load \"" + var1 + "\"", null);
         } else {
            return var2;
         }
      } else if (var1 instanceof GenericArrayType) {
         throw new AssertionError("NYI");
      } else if (var1 instanceof ParameterizedType) {
         throw new AssertionError("NYI");
      } else if (var1 instanceof TypeVariable) {
         throw new AssertionError("NYI");
      } else if (var1 instanceof WildcardType) {
         throw new AssertionError("NYI");
      } else {
         throw new AssertionError(var1.getClass());
      }
   }

   @Override
   protected IClass.IConstructor[] getDeclaredIConstructors2() {
      Constructor[] var1 = this.clazz.getDeclaredConstructors();
      IClass.IConstructor[] var2 = new IClass.IConstructor[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new ReflectionIClass.ReflectionIConstructor(var1[var3]);
      }

      return var2;
   }

   @Override
   protected IClass.IMethod[] getDeclaredIMethods2() {
      Method[] var1 = this.clazz.getDeclaredMethods();
      return var1.length == 0 && this.clazz.isArray() ? new IClass.IMethod[]{new IClass.IMethod() {
         @Override
         public IClass.IAnnotation[] getAnnotations() {
            return new IClass.IAnnotation[0];
         }

         @Override
         public Access getAccess() {
            return Access.PUBLIC;
         }

         @Override
         public boolean isStatic() {
            return false;
         }

         @Override
         public boolean isAbstract() {
            return false;
         }

         @Override
         public String getName() {
            return "clone";
         }

         @Override
         public IClass[] getParameterTypes2() {
            return new IClass[0];
         }

         @Override
         public boolean isVarargs() {
            return false;
         }

         @Override
         public IClass[] getThrownExceptions2() {
            return new IClass[0];
         }

         @Override
         public IClass getReturnType() {
            return ReflectionIClass.this.iClassLoader.TYPE_java_lang_Object;
         }
      }} : this.methodsToIMethods(var1);
   }

   @Override
   protected IClass.IField[] getDeclaredIFields2() {
      return this.fieldsToIFields(this.clazz.getDeclaredFields());
   }

   @Override
   protected IClass[] getDeclaredIClasses2() {
      return this.classesToIClasses(this.clazz.getDeclaredClasses());
   }

   @Nullable
   @Override
   protected IClass getDeclaringIClass2() {
      Class var1 = this.clazz.getDeclaringClass();
      return var1 == null ? null : this.classToIClass(var1);
   }

   @Nullable
   @Override
   protected IClass getOuterIClass2() throws CompileException {
      return Modifier.isStatic(this.clazz.getModifiers()) ? null : this.getDeclaringIClass();
   }

   @Nullable
   @Override
   protected IClass getSuperclass2() {
      Class var1 = this.clazz.getSuperclass();
      return var1 == null ? null : this.classToIClass(var1);
   }

   @Nullable
   @Override
   protected IClass getComponentType2() {
      Class var1 = this.clazz.getComponentType();
      return var1 == null ? null : this.classToIClass(var1);
   }

   @Override
   protected IClass[] getInterfaces2() {
      return this.classesToIClasses(this.clazz.getInterfaces());
   }

   @Override
   protected String getDescriptor2() {
      return Descriptor.fromClassName(this.clazz.getName());
   }

   @Override
   public Access getAccess() {
      return modifiers2Access(this.clazz.getModifiers());
   }

   @Override
   public boolean isFinal() {
      return Modifier.isFinal(this.clazz.getModifiers());
   }

   @Override
   public boolean isEnum() {
      return this.clazz.isEnum();
   }

   @Override
   public boolean isInterface() {
      return this.clazz.isInterface();
   }

   @Override
   public boolean isAbstract() {
      return Modifier.isAbstract(this.clazz.getModifiers());
   }

   @Override
   public boolean isArray() {
      return this.clazz.isArray();
   }

   @Override
   public boolean isPrimitive() {
      return this.clazz.isPrimitive();
   }

   @Override
   public boolean isPrimitiveNumeric() {
      return this.clazz == byte.class
         || this.clazz == short.class
         || this.clazz == int.class
         || this.clazz == long.class
         || this.clazz == char.class
         || this.clazz == float.class
         || this.clazz == double.class;
   }

   @Override
   public IClass.IAnnotation[] getIAnnotations2() throws CompileException {
      Annotation[] var1 = this.clazz.getAnnotations();
      if (var1.length == 0) {
         return IClass.NO_ANNOTATIONS;
      }

      IClass.IAnnotation[] var2 = new IClass.IAnnotation[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         final Annotation var4 = var1[var3];
         final Class var5 = var4.annotationType();

         final IClass var6;
         try {
            var6 = this.iClassLoader.loadIClass(Descriptor.fromClassName(var5.getName()));
         } catch (ClassNotFoundException var8) {
            throw new CompileException("Loading annotation type", null, var8);
         }

         if (var6 == null) {
            throw new CompileException("Could not load \"" + var5.getName() + "\"", null);
         }

         var2[var3] = new IClass.IAnnotation() {
            public IClass getAnnotationType() {
               return var6;
            }

            @Override
            public Object getElementValue(String var1) throws CompileException {
               try {
                  Object var2x = var4.getClass().getMethod(var1).invoke(var4);
                  if (!Enum.class.isAssignableFrom(var2x.getClass())) {
                     return var2x;
                  } else {
                     Class var3x = var2x.getClass();
                     String var4x = (String)var3x.getMethod("name").invoke(var2x);
                     IClass var5x = ReflectionIClass.this.classToIClass(var3x);
                     IClass.IField var6x = var5x.getDeclaredIField(var4x);
                     if (var6x == null) {
                        throw new CompileException("Enum \"" + var5x + "\" has no constant \"" + var4x + "", null);
                     } else {
                        return var6x;
                     }
                  }
               } catch (NoSuchMethodException var7) {
                  throw new CompileException("Annotation \"" + var5.getName() + "\" has no element \"" + var1 + "\"", null);
               } catch (Exception var8) {
                  throw new AssertionError(var8);
               }
            }

            @Override
            public String toString() {
               return "@" + var6;
            }
         };
      }

      return var2;
   }

   public Class<?> getClazz() {
      return this.clazz;
   }

   @Override
   public String toString() {
      int var1 = 0;

      Class var2;
      for (var2 = this.clazz; var2.isArray(); var2 = var2.getComponentType()) {
         var1++;
      }

      String var3 = var2.getName();

      while (var1-- > 0) {
         var3 = var3 + "[]";
      }

      return var3;
   }

   private IClass classToIClass(Class<?> var1) {
      IClass var2;
      try {
         var2 = this.iClassLoader.loadIClass(Descriptor.fromClassName(var1.getName()));
      } catch (ClassNotFoundException var4) {
         throw new InternalCompilerException("Loading IClass \"" + var1.getName() + "\": " + var4);
      }

      if (var2 == null) {
         throw new InternalCompilerException("Cannot load class \"" + var1.getName() + "\" through the given ClassLoader");
      } else {
         return var2;
      }
   }

   private IClass[] classesToIClasses(Class<?>[] var1) {
      IClass[] var2 = new IClass[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.classToIClass(var1[var3]);
      }

      return var2;
   }

   private IClass.IMethod[] methodsToIMethods(Method[] var1) {
      IClass.IMethod[] var2 = new IClass.IMethod[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = new ReflectionIClass.ReflectionIMethod(var1[var3]);
      }

      return var2;
   }

   private IClass.IField[] fieldsToIFields(Field[] var1) {
      IClass.IField[] var2 = new IClass.IField[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new ReflectionIClass.ReflectionIField(var1[var3]);
      }

      return var2;
   }

   private static Access modifiers2Access(int var0) {
      return Modifier.isPrivate(var0)
         ? Access.PRIVATE
         : (Modifier.isProtected(var0) ? Access.PROTECTED : (Modifier.isPublic(var0) ? Access.PUBLIC : Access.DEFAULT));
   }

   private class ReflectionIConstructor extends IClass.IConstructor {
      final Constructor<?> constructor;

      ReflectionIConstructor(Constructor<?> var2) {
         this.constructor = var2;
      }

      @Override
      public Access getAccess() {
         return ReflectionIClass.modifiers2Access(this.constructor.getModifiers());
      }

      @Override
      public IClass.IAnnotation[] getAnnotations() {
         return new IClass.IAnnotation[0];
      }

      @Override
      public boolean isVarargs() {
         return Modifier.isTransient(this.constructor.getModifiers());
      }

      @Override
      public IClass[] getParameterTypes2() throws CompileException {
         IClass[] var1 = ReflectionIClass.this.classesToIClasses(this.constructor.getParameterTypes());
         IClass var2 = ReflectionIClass.this.getOuterIClass();
         if (var2 != null) {
            if (var1.length < 1) {
               throw new CompileException("Constructor \"" + this.constructor + "\" lacks synthetic enclosing instance parameter", null);
            }

            if (var1[0] != var2) {
               throw new CompileException(
                  "Enclosing instance parameter of constructor \"" + this.constructor + "\" has wrong type -- \"" + var1[0] + "\" vs. \"" + var2 + "\"", null
               );
            }

            IClass[] var3 = new IClass[var1.length - 1];
            System.arraycopy(var1, 1, var3, 0, var3.length);
            var1 = var3;
         }

         return var1;
      }

      @Override
      public MethodDescriptor getDescriptor2() {
         Class[] var1 = this.constructor.getParameterTypes();
         String[] var2 = new String[var1.length];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = Descriptor.fromClassName(var1[var3].getName());
         }

         return new MethodDescriptor("V", var2);
      }

      @Override
      public IClass[] getThrownExceptions2() {
         return ReflectionIClass.this.classesToIClasses(this.constructor.getExceptionTypes());
      }
   }

   private class ReflectionIField extends IClass.IField {
      final Field field;

      ReflectionIField(Field var2) {
         this.field = var2;
      }

      @Override
      public Access getAccess() {
         return ReflectionIClass.modifiers2Access(this.field.getModifiers());
      }

      @Override
      public IClass.IAnnotation[] getAnnotations() {
         return new IClass.IAnnotation[0];
      }

      @Override
      public String getName() {
         return this.field.getName();
      }

      @Override
      public boolean isStatic() {
         return Modifier.isStatic(this.field.getModifiers());
      }

      @Override
      public IClass getType() {
         return ReflectionIClass.this.classToIClass(this.field.getType());
      }

      @Override
      public String toString() {
         return Descriptor.toString(this.getDeclaringIClass().getDescriptor()) + "." + this.getName();
      }

      @Override
      public Object getConstantValue() throws CompileException {
         int var1 = this.field.getModifiers();
         Class var2 = this.field.getType();
         if (Modifier.isStatic(var1) && Modifier.isFinal(var1) && (var2.isPrimitive() || var2 == String.class)) {
            try {
               return this.field.get(null);
            } catch (IllegalAccessException var4) {
               throw new CompileException("Field \"" + this.field.getName() + "\" is not accessible", (Location)null);
            }
         } else {
            return IClass.NOT_CONSTANT;
         }
      }
   }

   public class ReflectionIMethod extends IClass.IMethod {
      private final Method method;

      ReflectionIMethod(Method var2) {
         this.method = var2;
      }

      @Override
      public Access getAccess() {
         return ReflectionIClass.modifiers2Access(this.method.getModifiers());
      }

      @Override
      public IClass.IAnnotation[] getAnnotations() {
         return new IClass.IAnnotation[0];
      }

      @Override
      public String getName() {
         return this.method.getName();
      }

      @Override
      public boolean isVarargs() {
         return Modifier.isTransient(this.method.getModifiers());
      }

      @Override
      public IClass[] getParameterTypes2() {
         return ReflectionIClass.this.classesToIClasses(this.method.getParameterTypes());
      }

      @Override
      public boolean isStatic() {
         return Modifier.isStatic(this.method.getModifiers());
      }

      @Override
      public boolean isAbstract() {
         return Modifier.isAbstract(this.method.getModifiers());
      }

      @Override
      public IClass getReturnType() {
         return ReflectionIClass.this.classToIClass(this.method.getReturnType());
      }

      @Override
      public IClass[] getThrownExceptions2() {
         return ReflectionIClass.this.classesToIClasses(this.method.getExceptionTypes());
      }
   }
}
