package org.codehaus.janino;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Map;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.Cookable;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.IClassBodyEvaluator;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.nullanalysis.Nullable;

public class ClassBodyEvaluator extends Cookable implements IClassBodyEvaluator {
   private static final Class<?>[] ZERO_CLASSES = new Class[0];
   @Nullable
   private WarningHandler warningHandler;
   private final SimpleCompiler sc = new SimpleCompiler();
   private String[] defaultImports = new String[0];
   private int sourceVersion = -1;
   private String className = "SC";
   @Nullable
   private Class<?> extendedType;
   private Class<?>[] implementedTypes = ZERO_CLASSES;
   @Nullable
   private Class<?> result;

   public ClassBodyEvaluator(String var1) throws CompileException {
      this.cook(var1);
   }

   public ClassBodyEvaluator(@Nullable String var1, InputStream var2) throws CompileException, IOException {
      this.cook(var1, var2);
   }

   public ClassBodyEvaluator(@Nullable String var1, Reader var2) throws CompileException, IOException {
      this.cook(var1, var2);
   }

   public ClassBodyEvaluator(Scanner var1, @Nullable ClassLoader var2) throws CompileException, IOException {
      this.setParentClassLoader(var2);
      this.cook(var1);
   }

   public ClassBodyEvaluator(Scanner var1, @Nullable Class<?> var2, Class<?>[] var3, @Nullable ClassLoader var4) throws CompileException, IOException {
      this.setExtendedClass(var2);
      this.setImplementedInterfaces(var3);
      this.setParentClassLoader(var4);
      this.cook(var1);
   }

   public ClassBodyEvaluator(Scanner var1, String var2, @Nullable Class<?> var3, Class<?>[] var4, @Nullable ClassLoader var5) throws CompileException, IOException {
      this.setClassName(var2);
      this.setExtendedClass(var3);
      this.setImplementedInterfaces(var4);
      this.setParentClassLoader(var5);
      this.cook(var1);
   }

   public ClassBodyEvaluator() {
   }

   @Override
   public void setDefaultImports(String... var1) {
      this.defaultImports = (String[])var1.clone();
   }

   @Override
   public String[] getDefaultImports() {
      return (String[])this.defaultImports.clone();
   }

   @Override
   public void setClassName(String var1) {
      this.className = var1;
   }

   @Override
   public void setExtendedClass(@Nullable Class<?> var1) {
      this.extendedType = var1;
   }

   @Override
   public void setExtendedType(@Nullable Class<?> var1) {
      this.setExtendedClass(var1);
   }

   @Override
   public void setImplementedInterfaces(Class<?>[] var1) {
      this.implementedTypes = var1;
   }

   @Override
   public void setImplementedTypes(Class<?>[] var1) {
      this.setImplementedInterfaces(var1);
   }

   @Override
   public void setParentClassLoader(@Nullable ClassLoader var1) {
      this.sc.setParentClassLoader(var1);
   }

   @Override
   public void setDebuggingInformation(boolean var1, boolean var2, boolean var3) {
      this.sc.setDebuggingInformation(var1, var2, var3);
   }

   @Override
   public void setSourceVersion(int var1) {
      this.sc.setSourceVersion(var1);
      this.sourceVersion = var1;
   }

   @Override
   public void setTargetVersion(int var1) {
      this.sc.setTargetVersion(var1);
   }

   @Override
   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.sc.setCompileErrorHandler(var1);
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.sc.setWarningHandler(var1);
      this.warningHandler = var1;
   }

   public EnumSet<JaninoOption> options() {
      return this.sc.options();
   }

   public ClassBodyEvaluator options(EnumSet<JaninoOption> var1) {
      this.sc.options(var1);
      return this;
   }

   @Override
   public final void cook(@Nullable String var1, Reader var2) throws CompileException, IOException {
      this.cook(new Scanner(var1, var2));
   }

   public void cook(Scanner var1) throws CompileException, IOException {
      try {
         this.cook2(var1);
      } catch (StackOverflowError var3) {
         throw new CompileException("Script is nested too deeply", null, var3);
      }
   }

   private void cook2(Scanner var1) throws CompileException, IOException {
      Parser var2 = new Parser(var1);
      var2.setSourceVersion(this.sourceVersion);
      Java.AbstractCompilationUnit.ImportDeclaration[] var3 = this.makeImportDeclarations(var2);
      Java.CompilationUnit var4 = new Java.CompilationUnit(var1.getFileName(), var3);
      Java.PackageMemberClassDeclaration var5 = this.addPackageMemberClassDeclaration(var1.location(), var4);

      while (!var2.peek(TokenType.END_OF_INPUT)) {
         var2.parseClassBodyDeclaration(var5);
      }

      this.cook(var4);
   }

   void cook(Java.CompilationUnit var1) throws CompileException {
      this.sc.cook(var1);

      Class var2;
      try {
         var2 = this.sc.getClassLoader().loadClass(this.className);
      } catch (ClassNotFoundException var4) {
         throw new InternalCompilerException("SNO: Generated compilation unit does not declare class '" + this.className + "'", var4);
      }

      this.result = var2;
   }

   @Override
   public Class<?> getClazz() {
      return this.assertCooked();
   }

   @Override
   public Map<String, byte[]> getBytecodes() {
      return this.sc.getBytecodes();
   }

   final Java.AbstractCompilationUnit.ImportDeclaration[] makeImportDeclarations(@Nullable Parser var1) throws CompileException, IOException {
      ArrayList var2 = new ArrayList();

      for (String var6 : this.defaultImports) {
         Parser var7 = new Parser(new Scanner(null, new StringReader(var6)));
         var7.setSourceVersion(this.sourceVersion);
         var7.setWarningHandler(this.warningHandler);
         var2.add(var7.parseImportDeclarationBody());
         var7.read(TokenType.END_OF_INPUT);
      }

      if (var1 != null) {
         while (var1.peek("import")) {
            var2.add(var1.parseImportDeclaration());
         }
      }

      return var2.toArray(new Java.AbstractCompilationUnit.ImportDeclaration[var2.size()]);
   }

   protected Java.PackageMemberClassDeclaration addPackageMemberClassDeclaration(Location var1, Java.CompilationUnit var2) {
      String var3 = this.className;
      int var4 = var3.lastIndexOf(46);
      if (var4 != -1) {
         var2.setPackageDeclaration(new Java.PackageDeclaration(var1, var3.substring(0, var4)));
         var3 = var3.substring(var4 + 1);
      }

      Java.PackageMemberClassDeclaration var5 = new Java.PackageMemberClassDeclaration(
         var1,
         null,
         new Java.Modifier[]{new Java.AccessModifier("public", var1)},
         var3,
         null,
         this.optionalClassToType(var1, this.extendedType),
         this.sc.classesToTypes(var1, this.implementedTypes)
      );
      var2.addPackageMemberTypeDeclaration(var5);
      return var5;
   }

   @Nullable
   protected Java.Type optionalClassToType(Location var1, @Nullable Class<?> var2) {
      return this.sc.optionalClassToType(var1, var2);
   }

   protected Java.Type classToType(Location var1, Class<?> var2) {
      return this.sc.classToType(var1, var2);
   }

   public Java.Type[] classesToTypes(Location var1, Class<?>[] var2) {
      return this.sc.classesToTypes(var1, var2);
   }

   private Class<?> assertCooked() {
      if (this.result != null) {
         return this.result;
      } else {
         throw new IllegalStateException("Must only be called after 'cook()'");
      }
   }

   @Override
   public Object createInstance(Reader var1) throws CompileException, IOException {
      this.cook(var1);

      try {
         return this.getClazz().newInstance();
      } catch (InstantiationException var4) {
         CompileException var6 = new CompileException(
            "Class is abstract, an interface, an array class, a primitive type, or void; or has no zero-parameter constructor", null
         );
         var6.initCause(var4);
         throw var6;
      } catch (IllegalAccessException var5) {
         CompileException var3 = new CompileException("The class or its zero-parameter constructor is not accessible", null);
         var3.initCause(var5);
         throw var3;
      }
   }

   @Deprecated
   public static Object createFastClassBodyEvaluator(Scanner var0, @Nullable Class<?> var1, @Nullable ClassLoader var2) throws CompileException, IOException {
      return createFastClassBodyEvaluator(
         var0, "SC", var1 != null && !var1.isInterface() ? var1 : null, var1 != null && var1.isInterface() ? new Class[]{var1} : new Class[0], var2
      );
   }

   @Deprecated
   public static Object createFastClassBodyEvaluator(Scanner var0, String var1, @Nullable Class<?> var2, Class<?>[] var3, @Nullable ClassLoader var4) throws CompileException, IOException {
      ClassBodyEvaluator var5 = new ClassBodyEvaluator();
      var5.setClassName(var1);
      var5.setExtendedClass(var2);
      var5.setImplementedInterfaces(var3);
      var5.setParentClassLoader(var4);
      var5.cook(var0);
      Class var6 = var5.getClazz();

      try {
         return var6.newInstance();
      } catch (InstantiationException var8) {
         throw new CompileException(var8.getMessage(), null);
      } catch (IllegalAccessException var9) {
         throw new InternalCompilerException(var9.toString(), var9);
      }
   }
}
