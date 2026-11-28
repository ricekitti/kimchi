package org.codehaus.janino;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.util.StringUtil;
import org.codehaus.commons.compiler.util.resource.JarDirectoriesResourceFinder;
import org.codehaus.commons.compiler.util.resource.PathResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class IClassLoader {
   private static final Logger LOGGER = Logger.getLogger(IClassLoader.class.getName());
   public IClass TYPE_java_lang_annotation_Retention;
   public IClass TYPE_java_lang_AssertionError;
   public IClass TYPE_java_lang_Boolean;
   public IClass TYPE_java_lang_Byte;
   public IClass TYPE_java_lang_Character;
   public IClass TYPE_java_lang_Class;
   public IClass TYPE_java_lang_Cloneable;
   public IClass TYPE_java_lang_Double;
   public IClass TYPE_java_lang_Enum;
   public IClass TYPE_java_lang_Error;
   public IClass TYPE_java_lang_Exception;
   public IClass TYPE_java_lang_Float;
   public IClass TYPE_java_lang_Integer;
   public IClass TYPE_java_lang_Iterable;
   public IClass TYPE_java_lang_Long;
   public IClass TYPE_java_lang_Object;
   public IClass TYPE_java_lang_Override;
   public IClass TYPE_java_lang_RuntimeException;
   public IClass TYPE_java_lang_Short;
   public IClass TYPE_java_lang_String;
   public IClass TYPE_java_lang_StringBuilder;
   public IClass TYPE_java_lang_System;
   public IClass TYPE_java_lang_Throwable;
   public IClass TYPE_java_lang_Void;
   public IClass TYPE_java_io_Serializable;
   public IClass TYPE_java_util_Iterator;
   public IClass.IMethod METH_java_lang_Enum__ordinal;
   public IClass.IMethod METH_java_lang_Iterable__iterator;
   public IClass.IMethod METH_java_lang_String__concat__java_lang_String;
   public IClass.IMethod METH_java_lang_String__equals__java_lang_Object;
   public IClass.IMethod METH_java_lang_String__hashCode;
   public IClass.IMethod METH_java_lang_String__valueOf__int;
   public IClass.IMethod METH_java_lang_String__valueOf__long;
   public IClass.IMethod METH_java_lang_String__valueOf__float;
   public IClass.IMethod METH_java_lang_String__valueOf__double;
   public IClass.IMethod METH_java_lang_String__valueOf__char;
   public IClass.IMethod METH_java_lang_String__valueOf__boolean;
   public IClass.IMethod METH_java_lang_String__valueOf__java_lang_Object;
   public IClass.IMethod METH_java_lang_StringBuilder__append__int;
   public IClass.IMethod METH_java_lang_StringBuilder__append__long;
   public IClass.IMethod METH_java_lang_StringBuilder__append__float;
   public IClass.IMethod METH_java_lang_StringBuilder__append__double;
   public IClass.IMethod METH_java_lang_StringBuilder__append__char;
   public IClass.IMethod METH_java_lang_StringBuilder__append__boolean;
   public IClass.IMethod METH_java_lang_StringBuilder__append__java_lang_Object;
   public IClass.IMethod METH_java_lang_StringBuilder__append__java_lang_String;
   public IClass.IMethod METH_java_lang_StringBuilder__toString;
   @Nullable
   public IClass.IMethod METH_java_lang_Throwable__addSuppressed;
   public IClass.IMethod METH_java_util_Iterator__hasNext;
   public IClass.IMethod METH_java_util_Iterator__next;
   public IClass.IConstructor CTOR_java_lang_StringBuilder__java_lang_String;
   private final Map<IClass, IClass> arrayIClasses = new HashMap<>();
   private final IClassLoader parentIClassLoader;
   private final Map<String, IClass> loadedIClasses = new HashMap<>();
   private final Set<String> unloadableIClasses = new HashSet<>();

   public IClassLoader(@Nullable IClassLoader var1) {
      this.parentIClassLoader = var1;
   }

   public IClassLoader getParentIClassLoader() {
      return this.parentIClassLoader;
   }

   protected final void postConstruct() {
      try {
         this.TYPE_java_lang_annotation_Retention = this.requireType("Ljava/lang/annotation/Retention;");
         this.TYPE_java_lang_AssertionError = this.requireType("Ljava/lang/AssertionError;");
         this.TYPE_java_lang_Boolean = this.requireType("Ljava/lang/Boolean;");
         this.TYPE_java_lang_Byte = this.requireType("Ljava/lang/Byte;");
         this.TYPE_java_lang_Character = this.requireType("Ljava/lang/Character;");
         this.TYPE_java_lang_Class = this.requireType("Ljava/lang/Class;");
         this.TYPE_java_lang_Cloneable = this.requireType("Ljava/lang/Cloneable;");
         this.TYPE_java_lang_Double = this.requireType("Ljava/lang/Double;");
         this.TYPE_java_lang_Enum = this.requireType("Ljava/lang/Enum;");
         this.TYPE_java_lang_Error = this.requireType("Ljava/lang/Error;");
         this.TYPE_java_lang_Exception = this.requireType("Ljava/lang/Exception;");
         this.TYPE_java_lang_Float = this.requireType("Ljava/lang/Float;");
         this.TYPE_java_lang_Integer = this.requireType("Ljava/lang/Integer;");
         this.TYPE_java_lang_Iterable = this.requireType("Ljava/lang/Iterable;");
         this.TYPE_java_lang_Long = this.requireType("Ljava/lang/Long;");
         this.TYPE_java_lang_Object = this.requireType("Ljava/lang/Object;");
         this.TYPE_java_lang_Override = this.requireType("Ljava/lang/Override;");
         this.TYPE_java_lang_RuntimeException = this.requireType("Ljava/lang/RuntimeException;");
         this.TYPE_java_lang_Short = this.requireType("Ljava/lang/Short;");
         this.TYPE_java_lang_String = this.requireType("Ljava/lang/String;");
         this.TYPE_java_lang_StringBuilder = this.requireType("Ljava/lang/StringBuilder;");
         this.TYPE_java_lang_System = this.requireType("Ljava/lang/System;");
         this.TYPE_java_lang_Throwable = this.requireType("Ljava/lang/Throwable;");
         this.TYPE_java_lang_Void = this.requireType("Ljava/lang/Void;");
         this.TYPE_java_io_Serializable = this.requireType("Ljava/io/Serializable;");
         this.TYPE_java_util_Iterator = this.requireType("Ljava/util/Iterator;");
         this.METH_java_lang_Enum__ordinal = requireMethod(this.TYPE_java_lang_Enum, "ordinal");
         this.METH_java_lang_Iterable__iterator = requireMethod(this.TYPE_java_lang_Iterable, "iterator");
         this.METH_java_lang_String__concat__java_lang_String = requireMethod(this.TYPE_java_lang_String, "concat", this.TYPE_java_lang_String);
         this.METH_java_lang_String__equals__java_lang_Object = requireMethod(this.TYPE_java_lang_String, "equals", this.TYPE_java_lang_Object);
         this.METH_java_lang_String__hashCode = requireMethod(this.TYPE_java_lang_String, "hashCode");
         this.METH_java_lang_String__valueOf__int = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.INT);
         this.METH_java_lang_String__valueOf__long = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.LONG);
         this.METH_java_lang_String__valueOf__float = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.FLOAT);
         this.METH_java_lang_String__valueOf__double = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.DOUBLE);
         this.METH_java_lang_String__valueOf__char = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.CHAR);
         this.METH_java_lang_String__valueOf__boolean = requireMethod(this.TYPE_java_lang_String, "valueOf", IClass.BOOLEAN);
         this.METH_java_lang_String__valueOf__java_lang_Object = requireMethod(this.TYPE_java_lang_String, "valueOf", this.TYPE_java_lang_Object);
         this.METH_java_lang_StringBuilder__append__int = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.INT);
         this.METH_java_lang_StringBuilder__append__long = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.LONG);
         this.METH_java_lang_StringBuilder__append__float = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.FLOAT);
         this.METH_java_lang_StringBuilder__append__double = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.DOUBLE);
         this.METH_java_lang_StringBuilder__append__char = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.CHAR);
         this.METH_java_lang_StringBuilder__append__boolean = requireMethod(this.TYPE_java_lang_StringBuilder, "append", IClass.BOOLEAN);
         this.METH_java_lang_StringBuilder__append__java_lang_Object = requireMethod(this.TYPE_java_lang_StringBuilder, "append", this.TYPE_java_lang_Object);
         this.METH_java_lang_StringBuilder__append__java_lang_String = requireMethod(this.TYPE_java_lang_StringBuilder, "append", this.TYPE_java_lang_String);
         this.METH_java_lang_StringBuilder__toString = requireMethod(this.TYPE_java_lang_StringBuilder, "toString");
         this.METH_java_lang_Throwable__addSuppressed = getMethod(this.TYPE_java_lang_Throwable, "addSuppressed", this.TYPE_java_lang_Throwable);
         this.METH_java_util_Iterator__hasNext = requireMethod(this.TYPE_java_util_Iterator, "hasNext");
         this.METH_java_util_Iterator__next = requireMethod(this.TYPE_java_util_Iterator, "next");
         this.CTOR_java_lang_StringBuilder__java_lang_String = requireConstructor(this.TYPE_java_lang_StringBuilder, this.TYPE_java_lang_String);
      } catch (Exception var2) {
         throw new InternalCompilerException("Cannot load simple types", var2);
      }
   }

   private IClass requireType(String var1) {
      IClass var2;
      try {
         var2 = this.loadIClass(var1);
      } catch (ClassNotFoundException var4) {
         throw new AssertionError(var4);
      }

      if (var2 != null) {
         return var2;
      } else {
         throw new AssertionError("Required type \"" + var1 + "\" not found");
      }
   }

   @Nullable
   private static IClass.IMethod getMethod(IClass var0, String var1, IClass... var2) {
      try {
         return var0.findIMethod(var1, var2);
      } catch (CompileException var4) {
         throw new AssertionError(var4);
      }
   }

   private static IClass.IMethod requireMethod(IClass var0, String var1, IClass... var2) {
      IClass.IMethod var3 = getMethod(var0, var1, var2);
      if (var3 == null) {
         throw new AssertionError("Required method \"" + var1 + "\" not found in \"" + var0 + "\"");
      } else {
         return var3;
      }
   }

   private static IClass.IConstructor requireConstructor(IClass var0, IClass... var1) {
      IClass.IConstructor var2;
      try {
         var2 = var0.findIConstructor(var1);
      } catch (CompileException var4) {
         throw new AssertionError(var4);
      }

      if (var2 != null) {
         return var2;
      } else {
         throw new AssertionError("Required constructor not found in \"" + var0 + "\"");
      }
   }

   @Nullable
   public final IClass loadIClass(String var1) throws ClassNotFoundException {
      LOGGER.entering(null, "loadIClass", var1);
      if (Descriptor.isPrimitive(var1)) {
         return var1.equals("V")
            ? IClass.VOID
            : (
               var1.equals("B")
                  ? IClass.BYTE
                  : (
                     var1.equals("C")
                        ? IClass.CHAR
                        : (
                           var1.equals("D")
                              ? IClass.DOUBLE
                              : (
                                 var1.equals("F")
                                    ? IClass.FLOAT
                                    : (
                                       var1.equals("I")
                                          ? IClass.INT
                                          : (var1.equals("J") ? IClass.LONG : (var1.equals("S") ? IClass.SHORT : (var1.equals("Z") ? IClass.BOOLEAN : null)))
                                    )
                              )
                        )
                  )
            );
      }

      boolean var2 = this.parentIClassLoader != null;
      if (var2) {
         IClass var3 = this.parentIClassLoader.loadIClass(var1);
         if (var3 != null) {
            return var3;
         }
      }

      IClass var10;
      synchronized (this) {
         if (this.unloadableIClasses.contains(var1)) {
            return null;
         }

         var10 = this.loadedIClasses.get(var1);
         if (var10 != null) {
            return var10;
         }

         if (Descriptor.isArrayReference(var1)) {
            IClass var5 = this.loadIClass(Descriptor.getComponentDescriptor(var1));
            if (var5 == null) {
               return null;
            }

            IClass var6 = this.getArrayIClass(var5);
            this.loadedIClasses.put(var1, var6);
            return var6;
         }

         LOGGER.log(Level.FINE, "About to call \"findIClass({0})\"", var1);
         var10 = this.findIClass(var1);
         if (var10 == null) {
            if (this.loadedIClasses.containsKey(var1)) {
               throw new InternalCompilerException("\"findIClass(\"" + var1 + "\")\" called \"defineIClass()\", but returned null!?");
            }

            this.unloadableIClasses.add(var1);
            return null;
         }

         if (!this.loadedIClasses.containsKey(var1)) {
            throw new InternalCompilerException("\"findIClass(\"" + var1 + "\")\" did not call \"defineIClass()\"!?");
         }
      }

      if (!var10.getDescriptor().equalsIgnoreCase(var1)) {
         throw new InternalCompilerException("\"findIClass()\" returned \"" + var10.getDescriptor() + "\" instead of \"" + var1 + "\"");
      }

      LOGGER.exiting(null, "loadIClass", var10);
      return var10;
   }

   @Nullable
   protected abstract IClass findIClass(String var1) throws ClassNotFoundException;

   protected final void defineIClass(IClass var1) {
      String var2 = var1.getDescriptor();
      LOGGER.log(Level.FINE, "{0}: Defined type \"{0}\"", var2);
      IClass var3 = this.loadedIClasses.put(var2, var1);
      if (var3 != null) {
         throw new InternalCompilerException("Non-identical definition of IClass \"" + var2 + "\"");
      }
   }

   public IClass getArrayIClass(IClass var1, int var2) {
      IClass var3 = var1;

      for (int var4 = 0; var4 < var2; var4++) {
         var3 = this.getArrayIClass(var3);
      }

      return var3;
   }

   public synchronized IClass getArrayIClass(IClass var1) {
      if (this.parentIClassLoader != null) {
         return this.parentIClassLoader.getArrayIClass(var1);
      }

      IClass var2 = this.arrayIClasses.get(var1);
      if (var2 != null) {
         return var2;
      }

      this.arrayIClasses.put(var1, var2 = this.getArrayIClass2(var1));
      return var2;
   }

   private IClass getArrayIClass2(final IClass var1) {
      return new IClass() {
         @Override
         protected ITypeVariable[] getITypeVariables2() {
            return new ITypeVariable[0];
         }

         @Override
         public IClass.IConstructor[] getDeclaredIConstructors2() {
            return new IClass.IConstructor[0];
         }

         @Override
         public IClass.IMethod[] getDeclaredIMethods2() {
            return new IClass.IMethod[]{new IClass.IMethod() {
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
               public IClass getReturnType() {
                  return IClassLoader.this.TYPE_java_lang_Object;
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
            }};
         }

         @Override
         public IClass.IField[] getDeclaredIFields2() {
            return new IClass.IField[0];
         }

         @Override
         public IClass[] getDeclaredIClasses2() {
            return new IClass[0];
         }

         @Nullable
         @Override
         public IClass getDeclaringIClass2() {
            return null;
         }

         @Nullable
         @Override
         public IClass getOuterIClass2() {
            return null;
         }

         @Override
         public IClass getSuperclass2() {
            return IClassLoader.this.TYPE_java_lang_Object;
         }

         @Override
         public IClass[] getInterfaces2() {
            return new IClass[0];
         }

         @Override
         public String getDescriptor2() {
            return '[' + var1.getDescriptor();
         }

         @Override
         public Access getAccess() {
            return var1.getAccess();
         }

         @Override
         public boolean isFinal() {
            return true;
         }

         @Override
         public boolean isEnum() {
            return false;
         }

         @Override
         public boolean isInterface() {
            return false;
         }

         @Override
         public boolean isAbstract() {
            return false;
         }

         @Override
         public boolean isArray() {
            return true;
         }

         @Override
         public boolean isPrimitive() {
            return false;
         }

         @Override
         public boolean isPrimitiveNumeric() {
            return false;
         }

         @Override
         public IClass getComponentType2() {
            return var1;
         }

         @Override
         public String toString() {
            return var1.toString() + "[]";
         }
      };
   }

   public static IClassLoader createJavacLikePathIClassLoader(@Nullable File[] var0, @Nullable File[] var1, File[] var2) {
      PathResourceFinder var3 = new PathResourceFinder(var0 == null ? StringUtil.parsePath(System.getProperty("sun.boot.class.path")) : var0);
      JarDirectoriesResourceFinder var4 = new JarDirectoriesResourceFinder(var1 == null ? StringUtil.parsePath(System.getProperty("java.ext.dirs")) : var1);
      PathResourceFinder var5 = new PathResourceFinder(var2);
      ResourceFinderIClassLoader var6 = new ResourceFinderIClassLoader(var3, null);
      var6 = new ResourceFinderIClassLoader(var4, var6);
      return new ResourceFinderIClassLoader(var5, var6);
   }
}
