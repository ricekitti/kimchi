package org.codehaus.janino;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.Cookable;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.ISimpleCompiler;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.util.Disassembler;
import org.codehaus.commons.compiler.util.SystemProperties;
import org.codehaus.commons.compiler.util.reflect.ByteArrayClassLoader;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class SimpleCompiler extends Cookable implements ISimpleCompiler {
   private static final boolean disassembleClassFilesToStdout = SystemProperties.getBooleanClassProperty(SimpleCompiler.class, "disassembleClassFilesToStdout");
   private static final Logger LOGGER = Logger.getLogger(SimpleCompiler.class.getName());
   private ClassLoader parentClassLoader = Thread.currentThread().getContextClassLoader();
   @Nullable
   private ClassLoaderIClassLoader classLoaderIClassLoader;
   @Nullable
   private ErrorHandler compileErrorHandler;
   @Nullable
   private WarningHandler warningHandler;
   private boolean debugSource = Boolean.getBoolean("org.codehaus.janino.source_debugging.enable");
   private boolean debugLines = this.debugSource;
   private boolean debugVars = this.debugSource;
   private int sourceVersion = -1;
   private int targetVersion = -1;
   private EnumSet<JaninoOption> options = EnumSet.noneOf(JaninoOption.class);
   @Nullable
   private Collection<ClassFile> classFiles;
   @Nullable
   private Map<String, byte[]> getBytecodesCache;
   @Nullable
   private ClassLoader getClassLoaderCache;

   public static void main(String[] var0) throws Exception {
      if (var0.length >= 1 && "-help".equals(var0[0])) {
         System.out.println("Usage:");
         System.out.println("    java " + SimpleCompiler.class.getName() + " <source-file> <class-name> { <argument> }");
         System.out.println("Reads a compilation unit from the given <source-file> and invokes method");
         System.out.println("\"public static void main(String[])\" of class <class-name>, passing the");
         System.out.println("given <argument>s.");
         System.exit(1);
      }

      if (var0.length < 2) {
         System.err.println("Source file and/or class name missing; try \"-help\".");
         System.exit(1);
      }

      String var1 = var0[0];
      String var2 = var0[1];
      String[] var3 = new String[var0.length - 2];
      System.arraycopy(var0, 2, var3, 0, var3.length);
      ClassLoader var4 = new SimpleCompiler(var1, new FileInputStream(var1)).getClassLoader();
      Class var5 = var4.loadClass(var2);
      Method var6 = var5.getMethod("main", String[].class);
      var6.invoke(null, var3);
   }

   public SimpleCompiler(@Nullable String var1, Reader var2) throws IOException, CompileException {
      this.cook(var1, var2);
   }

   public SimpleCompiler(@Nullable String var1, InputStream var2) throws IOException, CompileException {
      this.cook(var1, var2);
   }

   public SimpleCompiler(String var1) throws IOException, CompileException {
      this.cookFile(var1);
   }

   public SimpleCompiler(Scanner var1, @Nullable ClassLoader var2) throws IOException, CompileException {
      this.setParentClassLoader(var2);
      this.cook(var1);
   }

   public SimpleCompiler() {
   }

   @Override
   public void setParentClassLoader(@Nullable ClassLoader var1) {
      this.parentClassLoader = var1 != null ? var1 : Thread.currentThread().getContextClassLoader();
   }

   @Override
   public void setDebuggingInformation(boolean var1, boolean var2, boolean var3) {
      this.debugSource = var1;
      this.debugLines = var2;
      this.debugVars = var3;
   }

   @Override
   public final void cook(@Nullable String var1, Reader var2) throws CompileException, IOException {
      this.cook(new Scanner(var1, var2));
   }

   public void cook(Scanner var1) throws CompileException, IOException {
      try {
         this.cook2(var1);
      } catch (StackOverflowError var3) {
         throw new CompileException("Compilation unit is nested too deeply", null, var3);
      }
   }

   private void cook2(Scanner var1) throws CompileException, IOException {
      Parser var2 = new Parser(var1);
      var2.setSourceVersion(this.sourceVersion);
      var2.setWarningHandler(this.warningHandler);

      Java.AbstractCompilationUnit var3;
      try {
         var3 = var2.parseAbstractCompilationUnit();
      } catch (CompileException var5) {
         this.classFiles = Collections.emptyList();
         throw var5;
      }

      this.compileToClassLoader(var3);
   }

   public void cook(Java.AbstractCompilationUnit var1) throws CompileException {
      LOGGER.entering(null, "cook", var1);
      this.assertUncooked();
      ClassLoaderIClassLoader var2 = this.classLoaderIClassLoader = new ClassLoaderIClassLoader(this.parentClassLoader);

      try {
         UnitCompiler var3 = new UnitCompiler(var1, var2).options(this.options);
         var3.setTargetVersion(this.targetVersion);
         var3.setCompileErrorHandler(this.compileErrorHandler);
         var3.setWarningHandler(this.warningHandler);
         final ArrayList var4 = new ArrayList();
         var3.compileUnit(this.debugSource, this.debugLines, this.debugVars, new UnitCompiler.ClassFileConsumer() {
            @Override
            public void consume(ClassFile var1) {
               if (SimpleCompiler.disassembleClassFilesToStdout) {
                  Disassembler.disassembleToStdout(var1.toByteArray());
               }

               var4.add(var1);
            }
         });
         this.classFiles = var4;
      } catch (CompileException var8) {
         this.classFiles = Collections.emptyList();
         throw var8;
      } finally {
         this.classLoaderIClassLoader = null;
      }
   }

   public ClassFile[] getClassFiles() {
      Collection var1 = this.assertCooked();
      return var1.toArray(new ClassFile[var1.size()]);
   }

   @Override
   public void setSourceVersion(int var1) {
      this.sourceVersion = var1;
   }

   @Override
   public void setTargetVersion(int var1) {
      this.targetVersion = var1;
   }

   @Override
   public Map<String, byte[]> getBytecodes() {
      return this.getBytecodesCache != null ? this.getBytecodesCache : (this.getBytecodesCache = this.getBytecodes2());
   }

   private Map<String, byte[]> getBytecodes2() {
      HashMap var1 = new HashMap();

      for (ClassFile var5 : this.getClassFiles()) {
         var1.put(var5.getThisClassName(), var5.toByteArray());
      }

      return var1;
   }

   @Override
   public ClassLoader getClassLoader() {
      return this.getClassLoaderCache != null ? this.getClassLoaderCache : (this.getClassLoaderCache = this.getClassLoader2());
   }

   private ClassLoader getClassLoader2() {
      final Map var1 = this.getBytecodes();
      return AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
         public ClassLoader run() {
            return new ByteArrayClassLoader(var1, SimpleCompiler.this.parentClassLoader);
         }
      });
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (!(var1 instanceof SimpleCompiler)) {
         return false;
      }

      SimpleCompiler var2 = (SimpleCompiler)var1;
      return this.getClass() != var2.getClass() ? false : this.assertCooked().equals(var2.assertCooked());
   }

   @Override
   public int hashCode() {
      return this.parentClassLoader.hashCode();
   }

   @Override
   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.compileErrorHandler = var1;
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
   }

   public EnumSet<JaninoOption> options() {
      return this.options;
   }

   public SimpleCompiler options(EnumSet<JaninoOption> var1) {
      this.options = var1;
      return this;
   }

   @Nullable
   protected Java.Type optionalClassToType(Location var1, @Nullable Class<?> var2) {
      return var2 == null ? null : this.classToType(var1, var2);
   }

   protected Java.Type classToType(final Location var1, final Class<?> var2) {
      return new Java.Type(var1) {
         @Nullable
         private Java.SimpleType delegate;

         @Nullable
         @Override
         public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1x) throws EX {
            return (R)var1x.visitType(this.getDelegate());
         }

         @Nullable
         @Override
         public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1x) throws EX {
            return this.getDelegate().accept(var1x);
         }

         @Override
         public String toString() {
            return this.getDelegate().toString();
         }

         private Java.Type getDelegate() {
            if (this.delegate != null) {
               return this.delegate;
            }

            ClassLoaderIClassLoader var1x = SimpleCompiler.this.classLoaderIClassLoader;
            assert var1x != null;

            IClass var2x;
            try {
               var2x = var1x.loadIClass(Descriptor.fromClassName(var2.getName()));
            } catch (ClassNotFoundException var6) {
               throw new InternalCompilerException("Loading IClass \"" + var2.getName() + "\": " + var6);
            }

            if (var2x == null) {
               throw new InternalCompilerException("Cannot load class '" + var2.getName() + "' through the parent loader");
            }

            IClass var3 = var2x;
            Class var4 = var2;

            do {
               IClass var5 = var3.getComponentType();
               if (var5 == null) {
                  if (var4.getComponentType() != null) {
                     throw new InternalCompilerException("Array type/class inconsistency");
                  }

                  if (var4.isPrimitive()) {
                     if (!var3.isPrimitive()) {
                        throw new InternalCompilerException("Primitive type/class inconsistency");
                     }
                  } else {
                     if (var3.isPrimitive()) {
                        throw new InternalCompilerException("Primitive type/class inconsistency");
                     }

                     if (((ReflectionIClass)var3).getClazz() != var4) {
                        throw new InternalCompilerException("Class '" + var4.getName() + "' was loaded through a different loader");
                     }
                  }

                  return this.delegate = new Java.SimpleType(var1, var2x);
               }

               var3 = var5;
               var4 = var4.getComponentType();
            } while (var4 != null);

            throw new InternalCompilerException("Array type/class inconsistency");
         }
      };
   }

   protected Java.Type[] classesToTypes(Location var1, @Nullable Class<?>[] var2) {
      if (var2 == null) {
         return new Java.Type[0];
      }

      Java.Type[] var3 = new Java.Type[var2.length];

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3[var4] = this.classToType(var1, var2[var4]);
      }

      return var3;
   }

   protected final ClassLoader compileToClassLoader(Java.AbstractCompilationUnit var1) throws CompileException {
      this.cook(var1);
      return this.getClassLoader();
   }

   private void assertUncooked() {
      if (this.classFiles != null) {
         throw new IllegalStateException("Must only be called before \"cook()\"");
      }
   }

   private Collection<ClassFile> assertCooked() {
      Collection var1 = this.classFiles;
      if (var1 == null) {
         throw new IllegalStateException("Must only be called after \"cook()\"");
      } else {
         return var1;
      }
   }
}
