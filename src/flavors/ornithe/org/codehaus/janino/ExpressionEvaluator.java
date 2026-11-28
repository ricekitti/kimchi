package org.codehaus.janino;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Map;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.IExpressionEvaluator;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.MultiCookable;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.AbstractTraverser;

public class ExpressionEvaluator extends MultiCookable implements IExpressionEvaluator {
   private int sourceVersion = -1;
   @Nullable
   private WarningHandler warningHandler;
   private final ScriptEvaluator se = new ScriptEvaluator();

   public ExpressionEvaluator(String var1, Class<?> var2, String[] var3, Class<?>[] var4) throws CompileException {
      this.se.setClassName("SC");
      this.se.setDefaultReturnType(IExpressionEvaluator.DEFAULT_EXPRESSION_TYPE);
      this.setExpressionType(var2);
      this.setParameters(var3, var4);
      this.cook(var1);
   }

   public ExpressionEvaluator(String var1, Class<?> var2, String[] var3, Class<?>[] var4, Class<?>[] var5, @Nullable ClassLoader var6) throws CompileException {
      this.se.setClassName("SC");
      this.se.setDefaultReturnType(IExpressionEvaluator.DEFAULT_EXPRESSION_TYPE);
      this.setExpressionType(var2);
      this.setParameters(var3, var4);
      this.setThrownExceptions(var5);
      this.setParentClassLoader(var6);
      this.cook(var1);
   }

   public ExpressionEvaluator(
      String var1, Class<?> var2, String[] var3, Class<?>[] var4, Class<?>[] var5, Class<?> var6, Class<?>[] var7, @Nullable ClassLoader var8
   ) throws CompileException {
      this.se.setClassName("SC");
      this.se.setDefaultReturnType(IExpressionEvaluator.DEFAULT_EXPRESSION_TYPE);
      this.setExpressionType(var2);
      this.setParameters(var3, var4);
      this.setThrownExceptions(var5);
      this.setExtendedClass(var6);
      this.setImplementedInterfaces(var7);
      this.setParentClassLoader(var8);
      this.cook(var1);
   }

   public ExpressionEvaluator(
      Scanner var1,
      String var2,
      @Nullable Class<?> var3,
      Class<?>[] var4,
      boolean var5,
      Class<?> var6,
      String var7,
      String[] var8,
      Class<?>[] var9,
      Class<?>[] var10,
      @Nullable ClassLoader var11
   ) throws CompileException, IOException {
      this.se.setClassName("SC");
      this.se.setDefaultReturnType(IExpressionEvaluator.DEFAULT_EXPRESSION_TYPE);
      this.setClassName(var2);
      this.setExtendedClass(var3);
      this.setImplementedInterfaces(var4);
      this.setStaticMethod(var5);
      this.setExpressionType(var6);
      this.setMethodName(var7);
      this.setParameters(var8, var9);
      this.setThrownExceptions(var10);
      this.setParentClassLoader(var11);
      this.cook(var1);
   }

   public ExpressionEvaluator() {
      this.se.setClassName("SC");
      this.se.setDefaultReturnType(IExpressionEvaluator.DEFAULT_EXPRESSION_TYPE);
   }

   @Override
   public void setParentClassLoader(@Nullable ClassLoader var1) {
      this.se.setParentClassLoader(var1);
   }

   @Override
   public void setDebuggingInformation(boolean var1, boolean var2, boolean var3) {
      this.se.setDebuggingInformation(var1, var2, var3);
   }

   @Override
   public void setSourceVersion(int var1) {
      this.se.setSourceVersion(var1);
      this.sourceVersion = var1;
   }

   @Override
   public void setTargetVersion(int var1) {
      this.se.setTargetVersion(var1);
   }

   @Override
   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.se.setCompileErrorHandler(var1);
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.se.setWarningHandler(var1);
      this.warningHandler = var1;
   }

   @Override
   public void setDefaultImports(String... var1) {
      this.se.setDefaultImports(var1);
   }

   @Override
   public String[] getDefaultImports() {
      return this.se.getDefaultImports();
   }

   public EnumSet<JaninoOption> options() {
      return this.se.options();
   }

   public ExpressionEvaluator options(EnumSet<JaninoOption> var1) {
      this.se.options(var1);
      return this;
   }

   @Override
   public void setDefaultExpressionType(Class<?> var1) {
      this.se.setDefaultReturnType(var1);
   }

   @Override
   public Class<?> getDefaultExpressionType() {
      return this.se.getDefaultReturnType();
   }

   @Override
   public void setImplementedInterfaces(Class<?>[] var1) {
      this.se.setImplementedInterfaces(var1);
   }

   @Override
   public void setReturnType(Class<?> var1) {
      this.se.setReturnType(var1);
   }

   @Override
   public void setExpressionType(Class<?> var1) {
      this.se.setReturnType(var1);
   }

   @Override
   public void setExpressionTypes(Class<?>[] var1) {
      this.se.setReturnTypes(var1);
   }

   @Override
   public void setOverrideMethod(boolean var1) {
      this.se.setOverrideMethod(var1);
   }

   @Override
   public void setOverrideMethod(boolean[] var1) {
      this.se.setOverrideMethod(var1);
   }

   @Override
   public void setParameters(String[] var1, Class<?>[] var2) {
      this.se.setParameters(var1, var2);
   }

   @Override
   public void setParameters(String[][] var1, Class<?>[][] var2) {
      this.se.setParameters(var1, var2);
   }

   @Override
   public void setClassName(String var1) {
      this.se.setClassName(var1);
   }

   @Override
   public void setExtendedClass(@Nullable Class<?> var1) {
      this.se.setExtendedClass(var1);
   }

   @Override
   public void setStaticMethod(boolean var1) {
      this.se.setStaticMethod(var1);
   }

   @Override
   public void setStaticMethod(boolean[] var1) {
      this.se.setStaticMethod(var1);
   }

   @Override
   public void setMethodName(String var1) {
      this.se.setMethodName(var1);
   }

   @Override
   public void setMethodNames(String[] var1) {
      this.se.setMethodNames(var1);
   }

   @Override
   public void setThrownExceptions(Class<?>[] var1) {
      this.se.setThrownExceptions(var1);
   }

   @Override
   public void setThrownExceptions(Class<?>[][] var1) {
      this.se.setThrownExceptions(var1);
   }

   @Override
   public Method getMethod() {
      return this.se.getMethod();
   }

   @Override
   public Method getMethod(int var1) {
      return this.se.getMethod(var1);
   }

   @Override
   public Method[] getResult() {
      return this.se.getResult();
   }

   @Override
   public void cook(@Nullable String var1, Reader var2) throws CompileException, IOException {
      this.cook(new Scanner(var1, var2));
   }

   @Override
   public void cook(String[] var1, Reader[] var2) throws CompileException, IOException {
      int var3 = var1.length;
      Scanner[] var4 = new Scanner[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = new Scanner(var1[var5], var2[var5]);
      }

      this.cook(var4);
   }

   public final void cook(Scanner var1) throws CompileException, IOException {
      this.cook(new Scanner[]{var1});
   }

   public final void cook(Scanner... var1) throws CompileException, IOException {
      Parser[] var2 = new Parser[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new Parser(var1[var3]);
         var2[var3].setSourceVersion(this.sourceVersion);
         var2[var3].setWarningHandler(this.warningHandler);
      }

      this.cook(var2);
   }

   public final void cook(Parser... var1) throws CompileException, IOException {
      try {
         this.cook2(var1);
      } catch (StackOverflowError var3) {
         throw new CompileException("Expression is nested too deeply", null, var3);
      }
   }

   private void cook2(Parser... var1) throws CompileException, IOException {
      int var2 = var1.length;
      this.se.setScriptCount(var2);
      String var3 = var1.length >= 1 ? var1[0].getScanner().getFileName() : null;
      Java.AbstractCompilationUnit.ImportDeclaration[] var4 = this.se.parseImports(var1.length == 1 ? var1[0] : null);
      Java.BlockStatement[][] var5 = new Java.BlockStatement[var2][];
      Java.MethodDeclarator[][] var6 = new Java.MethodDeclarator[var2][];

      for (int var7 = 0; var7 < var1.length; var7++) {
         Class var8 = this.se.getReturnType(var7);
         Parser var9 = var1[var7];
         Java.Rvalue var10 = var9.parseExpression();
         Java.Statement var11;
         if (var8 == void.class) {
            var11 = new Java.ExpressionStatement(var10);
         } else {
            var11 = new Java.ReturnStatement(var9.location(), var10);
         }

         if (!var9.peek(TokenType.END_OF_INPUT)) {
            throw new CompileException("Unexpected token \"" + var9.peek() + "\"", var9.location());
         }

         var5[var7] = new Java.BlockStatement[]{var11};
         var6[var7] = new Java.MethodDeclarator[0];
      }

      this.se.cook(var3, var4, var5, var6);
   }

   protected Java.Type[] classesToTypes(Location var1, @Nullable Class<?>... var2) {
      if (var2 == null) {
         return new Java.Type[0];
      }

      Java.Type[] var3 = new Java.Type[var2.length];

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3[var4] = this.classToType(var1, var2[var4]);
      }

      return var3;
   }

   @Nullable
   protected Java.Type optionalClassToType(Location var1, @Nullable Class<?> var2) {
      return this.se.optionalClassToType(var1, var2);
   }

   protected Java.Type classToType(Location var1, Class<?> var2) {
      return this.se.classToType(var1, var2);
   }

   @Nullable
   @Override
   public Object evaluate() throws InvocationTargetException {
      return this.evaluate(new Object[0]);
   }

   @Nullable
   @Override
   public Object evaluate(@Nullable Object[] var1) throws InvocationTargetException {
      return this.evaluate(0, var1);
   }

   @Nullable
   @Override
   public Object evaluate(int var1, @Nullable Object[] var2) throws InvocationTargetException {
      Method var3 = this.getMethod(var1);

      try {
         return var3.invoke(null, var2);
      } catch (IllegalAccessException var5) {
         throw new InternalCompilerException(var5.toString(), var5);
      }
   }

   @Override
   public Class<?> getClazz() {
      return this.se.getClazz();
   }

   @Override
   public Map<String, byte[]> getBytecodes() {
      return this.se.getBytecodes();
   }

   @Deprecated
   public static Object createFastExpressionEvaluator(String var0, Class<?> var1, String[] var2, @Nullable ClassLoader var3) throws CompileException {
      try {
         return createFastExpressionEvaluator(new Scanner(null, new StringReader(var0)), "SC", null, var1, var2, null);
      } catch (IOException var6) {
         AssertionError var5 = new AssertionError("IOException despite StringReader");
         var5.initCause(var6);
         throw var5;
      }
   }

   @Deprecated
   public static Object createFastExpressionEvaluator(
      Scanner var0, String var1, @Nullable Class<?> var2, Class<?> var3, String[] var4, @Nullable ClassLoader var5
   ) throws CompileException, IOException {
      return createFastExpressionEvaluator(var0, new String[0], var1, var2, var3, var4, var5);
   }

   @Deprecated
   public static Object createFastExpressionEvaluator(
      Scanner var0, String[] var1, String var2, @Nullable Class<?> var3, Class<?> var4, String[] var5, @Nullable ClassLoader var6
   ) throws CompileException, IOException {
      ExpressionEvaluator var7 = new ExpressionEvaluator();
      var7.setClassName(var2);
      var7.setExtendedClass(var3);
      var7.setDefaultImports(var1);
      var7.setParentClassLoader(var6);
      return var7.createFastEvaluator(var0, var4, var5);
   }

   @Override
   public <T> T createFastEvaluator(Reader var1, Class<? extends T> var2, String... var3) throws CompileException, IOException {
      return this.createFastEvaluator(new Scanner(null, var1), var2, var3);
   }

   @Override
   public <T> T createFastEvaluator(String var1, Class<? extends T> var2, String... var3) throws CompileException {
      try {
         return this.createFastEvaluator(new StringReader(var1), var2, var3);
      } catch (IOException var5) {
         throw new InternalCompilerException("IOException despite StringReader", var5);
      }
   }

   public <T> T createFastEvaluator(Scanner var1, Class<T> var2, String... var3) throws CompileException, IOException {
      if (!var2.isInterface()) {
         throw new InternalCompilerException("\"" + var2 + "\" is not an interface");
      }

      Method[] var5 = var2.getDeclaredMethods();
      if (var5.length != 1) {
         throw new InternalCompilerException("Interface \"" + var2 + "\" must declare exactly one method");
      }

      Method var4 = var5[0];
      this.setImplementedInterfaces(new Class[]{var2});
      this.setOverrideMethod(true);
      this.setStaticMethod(false);
      if (this instanceof IExpressionEvaluator) {
         this.setExpressionType(var4.getReturnType());
      } else {
         this.setExpressionType(var4.getReturnType());
      }

      this.setMethodName(var4.getName());
      this.setParameters(var3, var4.getParameterTypes());
      this.setThrownExceptions(var4.getExceptionTypes());
      this.cook(var1);
      Class var9 = this.getMethod().getDeclaringClass();

      try {
         return (T)var9.newInstance();
      } catch (InstantiationException var7) {
         throw new InternalCompilerException(var7.toString(), var7);
      } catch (IllegalAccessException var8) {
         throw new InternalCompilerException(var8.toString(), var8);
      }
   }

   public static String[] guessParameterNames(Scanner var0) throws CompileException, IOException {
      try {
         return guessParameterNames2(var0);
      } catch (StackOverflowError var2) {
         throw new CompileException("Expression is nested too deeply", null, var2);
      }
   }

   private static String[] guessParameterNames2(Scanner var0) throws CompileException, IOException {
      Parser var1 = new Parser(var0);

      while (var1.peek("import")) {
         var1.parseImportDeclaration();
      }

      Java.Rvalue var2 = var1.parseExpression();
      if (!var1.peek(TokenType.END_OF_INPUT)) {
         throw new CompileException("Unexpected token \"" + var1.peek() + "\"", var0.location());
      }

      final HashSet var3 = new HashSet();
      (new AbstractTraverser<RuntimeException>() {
         @Override
         public void traverseAmbiguousName(Java.AmbiguousName var1) {
            for (String var5 : var1.identifiers) {
               if (Character.isUpperCase(var5.charAt(0))) {
                  return;
               }
            }

            var3.add(var1.identifiers[0]);
         }
      }).visitAtom(var2);
      return var3.toArray(new String[var3.size()]);
   }
}
