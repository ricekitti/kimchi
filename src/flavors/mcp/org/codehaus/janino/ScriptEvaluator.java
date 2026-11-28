package org.codehaus.janino;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.IScriptEvaluator;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.MultiCookable;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.AbstractTraverser;

public class ScriptEvaluator extends MultiCookable implements IScriptEvaluator {
   private int sourceVersion = -1;
   @Nullable
   private WarningHandler warningHandler;
   private final ClassBodyEvaluator cbe = new ClassBodyEvaluator();
   @Nullable
   private ScriptEvaluator.Script[] scripts;
   private Class<?> defaultReturnType = IScriptEvaluator.DEFAULT_RETURN_TYPE;
   @Nullable
   private Method[] getMethodsCache;

   @Override
   public void setParentClassLoader(@Nullable ClassLoader var1) {
      this.cbe.setParentClassLoader(var1);
   }

   @Override
   public void setDebuggingInformation(boolean var1, boolean var2, boolean var3) {
      this.cbe.setDebuggingInformation(var1, var2, var3);
   }

   @Override
   public void setSourceVersion(int var1) {
      this.cbe.setSourceVersion(var1);
      this.sourceVersion = var1;
   }

   @Override
   public void setTargetVersion(int var1) {
      this.cbe.setTargetVersion(var1);
   }

   @Override
   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.cbe.setCompileErrorHandler(var1);
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.cbe.setWarningHandler(var1);
      this.warningHandler = var1;
   }

   public EnumSet<JaninoOption> options() {
      return this.cbe.options();
   }

   public ScriptEvaluator options(EnumSet<JaninoOption> var1) {
      this.cbe.options(var1);
      return this;
   }

   public void setScriptCount(int var1) {
      ScriptEvaluator.Script[] var2 = this.scripts;
      if (var2 == null) {
         this.scripts = var2 = new ScriptEvaluator.Script[var1];

         for (int var3 = 0; var3 < var1; var3++) {
            var2[var3] = new ScriptEvaluator.Script("eval*".replace("*", Integer.toString(var3)));
         }
      } else if (var1 != var2.length) {
         throw new IllegalArgumentException("Inconsistent script count; previously " + var2.length + ", now " + var1);
      }
   }

   private ScriptEvaluator.Script getScript(int var1) {
      if (this.scripts != null) {
         return this.scripts[var1];
      } else {
         throw new IllegalStateException("\"getScript()\" invoked before \"setScriptCount()\"");
      }
   }

   public ScriptEvaluator(String var1) throws CompileException {
      this.cook(var1);
   }

   public ScriptEvaluator(String var1, Class<?> var2) throws CompileException {
      this.setReturnType(var2);
      this.cook(var1);
   }

   public ScriptEvaluator(String var1, Class<?> var2, String[] var3, Class<?>[] var4) throws CompileException {
      this.setReturnType(var2);
      this.setParameters(var3, var4);
      this.cook(var1);
   }

   public ScriptEvaluator(String var1, Class<?> var2, String[] var3, Class<?>[] var4, Class<?>[] var5) throws CompileException {
      this.setReturnType(var2);
      this.setParameters(var3, var4);
      this.setThrownExceptions(var5);
      this.cook(var1);
   }

   public ScriptEvaluator(@Nullable String var1, InputStream var2, Class<?> var3, String[] var4, Class<?>[] var5, Class<?>[] var6, @Nullable ClassLoader var7) throws CompileException, IOException {
      this.setReturnType(var3);
      this.setParameters(var4, var5);
      this.setThrownExceptions(var6);
      this.setParentClassLoader(var7);
      this.cook(var1, var2);
   }

   public ScriptEvaluator(@Nullable String var1, Reader var2, Class<?> var3, String[] var4, Class<?>[] var5, Class<?>[] var6, @Nullable ClassLoader var7) throws CompileException, IOException {
      this.setReturnType(var3);
      this.setParameters(var4, var5);
      this.setThrownExceptions(var6);
      this.setParentClassLoader(var7);
      this.cook(var1, var2);
   }

   public ScriptEvaluator(Scanner var1, Class<?> var2, String[] var3, Class<?>[] var4, Class<?>[] var5, @Nullable ClassLoader var6) throws CompileException, IOException {
      this.setReturnType(var2);
      this.setParameters(var3, var4);
      this.setThrownExceptions(var5);
      this.setParentClassLoader(var6);
      this.cook(var1);
   }

   public ScriptEvaluator(
      Scanner var1, @Nullable Class<?> var2, Class<?>[] var3, Class<?> var4, String[] var5, Class<?>[] var6, Class<?>[] var7, @Nullable ClassLoader var8
   ) throws CompileException, IOException {
      this.setExtendedClass(var2);
      this.setImplementedInterfaces(var3);
      this.setReturnType(var4);
      this.setParameters(var5, var6);
      this.setThrownExceptions(var7);
      this.setParentClassLoader(var8);
      this.cook(var1);
   }

   public ScriptEvaluator(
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
      this.setClassName(var2);
      this.setExtendedClass(var3);
      this.setImplementedInterfaces(var4);
      this.setStaticMethod(var5);
      this.setReturnType(var6);
      this.setMethodName(var7);
      this.setParameters(var8, var9);
      this.setThrownExceptions(var10);
      this.setParentClassLoader(var11);
      this.cook(var1);
   }

   public ScriptEvaluator() {
   }

   public ScriptEvaluator(int var1) {
      this.setScriptCount(var1);
   }

   @Override
   public void setClassName(String var1) {
      this.cbe.setClassName(var1);
   }

   @Override
   public void setImplementedInterfaces(Class<?>[] var1) {
      this.cbe.setImplementedInterfaces(var1);
   }

   @Override
   public void setExtendedClass(@Nullable Class<?> var1) {
      this.cbe.setExtendedClass(var1);
   }

   @Override
   public void setDefaultReturnType(Class<?> var1) {
      this.defaultReturnType = var1;
   }

   @Override
   public Class<?> getDefaultReturnType() {
      return this.defaultReturnType;
   }

   @Override
   public void setOverrideMethod(boolean var1) {
      this.setOverrideMethod(new boolean[]{var1});
   }

   @Override
   public void setStaticMethod(boolean var1) {
      this.setStaticMethod(new boolean[]{var1});
   }

   @Override
   public void setReturnType(@Nullable Class<?> var1) {
      this.setReturnTypes(new Class[]{var1});
   }

   @Override
   public void setMethodName(@Nullable String var1) {
      this.setMethodNames(new String[]{var1});
   }

   @Override
   public void setParameters(String[] var1, Class<?>[] var2) {
      this.setParameters(new String[][]{var1}, new Class[][]{var2});
   }

   @Override
   public void setThrownExceptions(Class<?>[] var1) {
      this.setThrownExceptions(new Class[][]{var1});
   }

   @Override
   public void setOverrideMethod(boolean[] var1) {
      this.setScriptCount(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.getScript(var2).overrideMethod = var1[var2];
      }
   }

   @Override
   public void setStaticMethod(boolean[] var1) {
      this.setScriptCount(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.getScript(var2).staticMethod = var1[var2];
      }
   }

   @Override
   public void setReturnTypes(Class<?>[] var1) {
      this.setScriptCount(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.getScript(var2).returnType = var1[var2];
      }
   }

   @Override
   public void setMethodNames(String[] var1) {
      this.setScriptCount(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.getScript(var2).methodName = var1[var2];
      }
   }

   @Override
   public void setParameters(String[][] var1, Class<?>[][] var2) {
      this.setScriptCount(var1.length);
      this.setScriptCount(var2.length);

      for (int var3 = 0; var3 < var1.length; var3++) {
         ScriptEvaluator.Script var4 = this.getScript(var3);
         var4.parameterNames = (String[])var1[var3].clone();
         var4.parameterTypes = (Class<?>[])var2[var3].clone();
      }
   }

   @Override
   public void setThrownExceptions(Class<?>[][] var1) {
      this.setScriptCount(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.getScript(var2).thrownExceptions = var1[var2];
      }
   }

   @Override
   public void cook(@Nullable String var1, Reader var2) throws CompileException, IOException {
      this.cook(new Scanner(var1, var2));
   }

   @Override
   public final void cook(String[] var1, Reader[] var2) throws CompileException, IOException {
      this.setScriptCount(var1.length);
      this.setScriptCount(var2.length);
      Scanner[] var3 = new Scanner[var2.length];

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3[var4] = new Scanner(var1[var4], var2[var4]);
      }

      this.cook(var3);
   }

   public final void cook(Scanner... var1) throws CompileException, IOException {
      this.setScriptCount(var1.length);
      Parser[] var2 = new Parser[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new Parser(var1[var3]);
         var2[var3].setSourceVersion(this.sourceVersion);
         var2[var3].setWarningHandler(this.warningHandler);
      }

      this.cook(var2);
   }

   public final void cook(Parser[] var1) throws CompileException, IOException {
      try {
         this.cook2(var1);
      } catch (StackOverflowError var3) {
         throw new CompileException("Script is nested too deeply", null, var3);
      }
   }

   private void cook2(Parser[] var1) throws CompileException, IOException {
      int var2 = var1.length;
      this.setScriptCount(var2);
      Parser var3 = var2 == 1 ? var1[0] : null;
      Java.AbstractCompilationUnit.ImportDeclaration[] var4 = this.parseImports(var3);
      Java.BlockStatement[][] var5 = new Java.BlockStatement[var2][];
      Java.MethodDeclarator[][] var6 = new Java.MethodDeclarator[var2][];

      for (int var7 = 0; var7 < var2; var7++) {
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();
         this.makeStatements(var7, var1[var7], var8, var9);
         var5[var7] = var8.toArray(new Java.BlockStatement[var8.size()]);
         var6[var7] = var9.toArray(new Java.MethodDeclarator[var9.size()]);
      }

      this.cook(var1.length >= 1 ? var1[0].getScanner().getFileName() : null, var4, var5, var6);
   }

   void cook(@Nullable String var1, Java.AbstractCompilationUnit.ImportDeclaration[] var2, Java.BlockStatement[][] var3, Java.MethodDeclarator[][] var4) throws CompileException {
      int var5 = var3.length;
      ArrayList var6 = new ArrayList();

      for (int var7 = 0; var7 < var5; var7++) {
         ScriptEvaluator.Script var8 = this.getScript(var7);
         Java.BlockStatement[] var9 = var3[var7];
         Java.MethodDeclarator[] var10 = var4[var7];
         Location var11 = var9.length == 0 ? Location.NOWHERE : var9[0].getLocation();
         Class var12 = var8.returnType;
         if (var12 == null) {
            var12 = this.getDefaultReturnType();
         }

         var6.add(
            this.makeMethodDeclaration(
               var11,
               var8.overrideMethod ? new Java.Annotation[]{new Java.MarkerAnnotation(this.classToType(var11, Override.class))} : new Java.Annotation[0],
               var8.staticMethod,
               var12,
               var8.methodName,
               var8.parameterTypes,
               var8.parameterNames,
               var8.thrownExceptions,
               var9
            )
         );

         for (Java.MethodDeclarator var16 : var10) {
            var6.add(var16);
         }
      }

      this.cook(new Java.CompilationUnit(var1, var2), var6);
   }

   public final void cook(Java.CompilationUnit var1, Collection<Java.MethodDeclarator> var2) throws CompileException {
      Java.PackageMemberClassDeclaration var3 = this.cbe.addPackageMemberClassDeclaration(((Java.MethodDeclarator)var2.iterator().next()).getLocation(), var1);

      for (Java.MethodDeclarator var5 : var2) {
         var3.addDeclaredMethod(var5);
      }

      this.cook(var1);
   }

   Java.AbstractCompilationUnit.ImportDeclaration[] parseImports(@Nullable Parser var1) throws CompileException, IOException {
      return this.cbe.makeImportDeclarations(var1);
   }

   @Override
   public Method[] getResult() {
      return this.getMethods();
   }

   Method[] getMethods() {
      Method[] var1 = this.getMethodsCache;
      if (var1 != null) {
         return var1;
      }

      Class var2 = this.getClazz();
      assert this.scripts != null;
      int var3 = this.scripts.length;
      var1 = new Method[var3];
      HashMap var4 = new HashMap(2 * var3);

      for (int var5 = 0; var5 < var3; var5++) {
         ScriptEvaluator.Script var6 = this.getScript(var5);
         Integer var7 = var4.put(methodKey(var6.methodName, var6.parameterTypes), var5);
         assert var7 == null;
      }

      for (Method var8 : var2.getDeclaredMethods()) {
         Integer var9 = (Integer)var4.get(methodKey(var8.getName(), var8.getParameterTypes()));
         if (var9 != null) {
            assert var1[var9] == null;
            var1[var9] = var8;
         }
      }

      for (int var12 = 0; var12 < var3; var12++) {
         if (var1[var12] == null) {
            throw new InternalCompilerException(
               "SNO: Generated class does not declare method \"" + this.getScript(var12).methodName + "\" (index " + var12 + ")"
            );
         }
      }

      return this.getMethodsCache = var1;
   }

   @Nullable
   protected Java.Type optionalClassToType(Location var1, @Nullable Class<?> var2) {
      return this.cbe.optionalClassToType(var1, var2);
   }

   protected Java.Type classToType(Location var1, Class<?> var2) {
      return this.cbe.classToType(var1, var2);
   }

   protected Java.Type[] classesToTypes(Location var1, Class<?>[] var2) {
      return this.cbe.classesToTypes(var1, var2);
   }

   protected void cook(Java.CompilationUnit var1) throws CompileException {
      this.cbe.cook(var1);
   }

   private static Object methodKey(String var0, Class<?>[] var1) {
      return Arrays.asList(cat(var0, var1, Object.class));
   }

   private static <T> T[] cat(T var0, T[] var1, Class<T> var2) {
      Object[] var3 = (Object[])Array.newInstance(var2, 1 + var1.length);
      var3[0] = var0;
      System.arraycopy(var1, 0, var3, 1, var1.length);
      return (T[])var3;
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
   public Method getMethod() {
      return this.getMethod(0);
   }

   @Override
   public Method getMethod(int var1) {
      return this.getMethods()[var1];
   }

   @Override
   public Class<?> getClazz() {
      return this.cbe.getClazz();
   }

   @Override
   public Map<String, byte[]> getBytecodes() {
      return this.cbe.getBytecodes();
   }

   @Nullable
   protected final Class<?> getReturnType(int var1) {
      return this.getScript(var1).returnType;
   }

   protected void makeStatements(int var1, Parser var2, List<Java.BlockStatement> var3, List<Java.MethodDeclarator> var4) throws CompileException, IOException {
      while (!var2.peek(TokenType.END_OF_INPUT)) {
         parseScriptStatement(var2, var3, var4);
      }
   }

   private static void parseScriptStatement(Parser var0, List<Java.BlockStatement> var1, List<Java.MethodDeclarator> var2) throws CompileException, IOException {
      if ((!var0.peek(TokenType.IDENTIFIER) || !var0.peekNextButOne(":"))
         && var0.peek("if", "for", "while", "do", "try", "switch", "synchronized", "return", "throw", "break", "continue", "assert", "{", ";") == -1) {
         if (var0.peekRead("class")) {
            Java.LocalClassDeclaration var6 = (Java.LocalClassDeclaration)var0.parseClassDeclarationRest(
               null, new Java.Modifier[0], Parser.ClassDeclarationContext.BLOCK
            );
            var1.add(new Java.LocalClassDeclarationStatement(var6));
         } else {
            Java.Modifier[] var3 = var0.parseModifiers();
            if (var0.peekRead("void")) {
               String var8 = var0.read(TokenType.IDENTIFIER);
               var2.add(
                  var0.parseMethodDeclarationRest(
                     null,
                     var3,
                     null,
                     new Java.PrimitiveType(var0.location(), Java.Primitive.VOID),
                     var8,
                     false,
                     Parser.MethodDeclarationContext.CLASS_DECLARATION
                  )
               );
            } else if (var3.length > 0) {
               Java.Type var7 = var0.parseType();
               if (var0.peek(TokenType.IDENTIFIER) && var0.peekNextButOne("(")) {
                  var2.add(
                     var0.parseMethodDeclarationRest(
                        null, var3, null, var7, var0.read(TokenType.IDENTIFIER), false, Parser.MethodDeclarationContext.CLASS_DECLARATION
                     )
                  );
               } else {
                  var1.add(new Java.LocalVariableDeclarationStatement(var0.location(), var3, var7, var0.parseVariableDeclarators()));
                  var0.read(";");
               }
            } else {
               Java.Atom var4 = var0.parseExpressionOrType();
               if (var0.peekRead(";")) {
                  var1.add(new Java.ExpressionStatement(var4.toRvalueOrCompileException()));
               } else {
                  Java.Type var5 = var4.toTypeOrCompileException();
                  if (var0.peek(TokenType.IDENTIFIER) && var0.peekNextButOne("(")) {
                     var2.add(
                        var0.parseMethodDeclarationRest(
                           null, var3, null, var5, var0.read(TokenType.IDENTIFIER), false, Parser.MethodDeclarationContext.CLASS_DECLARATION
                        )
                     );
                  } else {
                     var1.add(new Java.LocalVariableDeclarationStatement(var4.getLocation(), var3, var5, var0.parseVariableDeclarators()));
                     var0.read(";");
                  }
               }
            }
         }
      } else {
         var1.add(var0.parseStatement());
      }
   }

   private Java.MethodDeclarator makeMethodDeclaration(
      Location var1,
      Java.Annotation[] var2,
      boolean var3,
      Class<?> var4,
      String var5,
      Class<?>[] var6,
      String[] var7,
      Class<?>[] var8,
      Java.BlockStatement[] var9
   ) {
      if (var7.length != var6.length) {
         throw new InternalCompilerException("Lengths of \"parameterNames\" (" + var7.length + ") and \"parameterTypes\" (" + var6.length + ") do not match");
      }

      Java.FunctionDeclarator.FormalParameters var10 = new Java.FunctionDeclarator.FormalParameters(
         var1, new Java.FunctionDeclarator.FormalParameter[var7.length], false
      );

      for (int var11 = 0; var11 < var10.parameters.length; var11++) {
         var10.parameters[var11] = new Java.FunctionDeclarator.FormalParameter(
            var1, Java.accessModifiers(var1, "final"), this.classToType(var1, var6[var11]), var7[var11]
         );
      }

      ArrayList var12 = new ArrayList();
      var12.addAll(Arrays.asList(var2));
      var12.add(new Java.AccessModifier("public", var1));
      if (var3) {
         var12.add(new Java.AccessModifier("static", var1));
      }

      Java.Modifier[] var13 = var12.toArray(new Java.Modifier[var12.size()]);
      return new Java.MethodDeclarator(
         var1, null, var13, null, this.classToType(var1, var4), var5, var10, this.classesToTypes(var1, var8), null, Arrays.asList(var9)
      );
   }

   @Deprecated
   public static Object createFastScriptEvaluator(String var0, Class<?> var1, String[] var2) throws CompileException {
      ScriptEvaluator var3 = new ScriptEvaluator();
      return var3.createFastEvaluator(var0, var1, var2);
   }

   @Deprecated
   public static Object createFastScriptEvaluator(Scanner var0, Class<?> var1, String[] var2, @Nullable ClassLoader var3) throws CompileException, IOException {
      ScriptEvaluator var4 = new ScriptEvaluator();
      var4.setParentClassLoader(var3);
      return var4.createFastEvaluator(var0, var1, var2);
   }

   @Deprecated
   public static Object createFastScriptEvaluator(Scanner var0, String var1, @Nullable Class<?> var2, Class<?> var3, String[] var4, @Nullable ClassLoader var5) throws CompileException, IOException {
      ScriptEvaluator var6 = new ScriptEvaluator();
      var6.setClassName(var1);
      var6.setExtendedClass(var2);
      var6.setParentClassLoader(var5);
      return var6.createFastEvaluator(var0, var3, var4);
   }

   @Deprecated
   public static Object createFastScriptEvaluator(
      Scanner var0, String[] var1, String var2, @Nullable Class<?> var3, Class<?> var4, String[] var5, @Nullable ClassLoader var6
   ) throws CompileException, IOException {
      ScriptEvaluator var7 = new ScriptEvaluator();
      var7.setDefaultImports(var1);
      var7.setClassName(var2);
      var7.setExtendedClass(var3);
      var7.setParentClassLoader(var6);
      return var7.createFastEvaluator(var0, var4, var5);
   }

   @Override
   public void setDefaultImports(String... var1) {
      this.cbe.setDefaultImports(var1);
   }

   @Override
   public String[] getDefaultImports() {
      return this.cbe.getDefaultImports();
   }

   @Override
   public <T> T createFastEvaluator(Reader var1, Class<T> var2, String[] var3) throws CompileException, IOException {
      return this.createFastEvaluator(new Scanner(null, var1), var2, var3);
   }

   @Override
   public <T> T createFastEvaluator(String var1, Class<T> var2, String[] var3) throws CompileException {
      try {
         return this.createFastEvaluator(new StringReader(var1), var2, var3);
      } catch (IOException var5) {
         throw new InternalCompilerException("IOException despite StringReader", var5);
      }
   }

   public <T> T createFastEvaluator(Scanner var1, Class<?> var2, String[] var3) throws CompileException, IOException {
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
      this.setReturnType(var4.getReturnType());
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
         throw new CompileException("Script is nested too deeply", null, var2);
      }
   }

   private static String[] guessParameterNames2(Scanner var0) throws CompileException, IOException {
      Parser var1 = new Parser(var0);

      while (var1.peek("import")) {
         var1.parseImportDeclaration();
      }

      Java.Block var2 = new Java.Block(var0.location());

      while (!var1.peek(TokenType.END_OF_INPUT)) {
         var2.addStatement(var1.parseBlockStatement());
      }

      final HashSet var3 = new HashSet();
      final HashSet var4 = new HashSet();
      (new AbstractTraverser<RuntimeException>() {
         @Override
         public void traverseLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) {
            for (Java.VariableDeclarator var5 : var1.variableDeclarators) {
               var3.add(var5.name);
            }

            super.traverseLocalVariableDeclarationStatement(var1);
         }

         @Override
         public void traverseAmbiguousName(Java.AmbiguousName var1) {
            for (int var2x = 0; var2x < var1.identifiers.length; var2x++) {
               if (Character.isUpperCase(var1.identifiers[var2x].charAt(0))) {
                  return;
               }
            }

            if (!var3.contains(var1.identifiers[0])) {
               var4.add(var1.identifiers[0]);
            }
         }
      }).visitBlockStatement(var2);
      return var4.toArray(new String[var4.size()]);
   }

   class Script {
      protected boolean overrideMethod;
      protected boolean staticMethod = true;
      @Nullable
      protected Class<?> returnType;
      private String methodName;
      private String[] parameterNames = new String[0];
      private Class<?>[] parameterTypes = new Class[0];
      private Class<?>[] thrownExceptions = new Class[0];

      Script(String var2) {
         this.methodName = var2;
      }
   }
}
